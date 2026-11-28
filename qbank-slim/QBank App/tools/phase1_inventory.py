"""Phase 1 of John's workflow: identify every source waiting in SOURCES\\To extract.

Free and local (no Gemini, no Claude reading). For each source unit - a document
file, or a folder of photos/screenshots counted as one set - it records:
  pages (PDF pages, slides, photos, estimated Word pages), size, BIG (100+ pages)
  or SMALL, whether a PDF has a text layer or is a scan, the PDF's own bookmarks
  (chapter list, free taxonomy), how question-like the sampled pages are, whether
  the same file is already in DONE, and a first guess of
    content kind: REVIEW / LESSON / MIXED / UNKNOWN
    book kind:    TEXTBOOK / BOARD-REVIEW / HANDOUT / PHOTO-SET / OTHER
    route:        what Phase 2 does with it
Unclear items (scans with no text, UNKNOWN kind) are listed for a Gemini
map-only pass, with the number of free Gemini calls it would cost.

Writes  To extract\\_READ\\PHASE1.md   (summary + table)
        To extract\\_READ\\phase1.json (one record per unit)
Run:    py phase1_inventory.py            (whole To extract)
        py phase1_inventory.py --only "PDF_BOOKS"
"""
import argparse, hashlib, json, math, os, re, sys, time
from collections import Counter, defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
CLAUDE = os.path.abspath(os.path.join(HERE, '..', '..', '..'))
SRC = os.path.join(CLAUDE, 'SOURCES')
TODO = os.path.join(SRC, 'To extract')
DONE = os.path.join(SRC, 'DONE')
OUT = os.path.join(TODO, '_READ')

SKIP_DIRS = {'_READ', 'LOOKSFAM', '_DUPLICATES', '_work_tmp'}
IMG = {'.jpg', '.jpeg', '.png', '.webp', '.heic', '.bmp', '.gif'}
DOC = {'.pdf', '.pptx', '.ppt', '.docx', '.doc', '.xlsx', '.xls', '.tsv', '.csv', '.md', '.txt', '.mp4', '.mov'}
BIG_PAGES = 100
GEMINI_PAGES_PER_CALL = 20
GEMINI_DAILY_CAP = 200          # same safety number gemini_parse.py uses for Flash-Lite

TEXTBOOK_WORDS = ['cengel', 'boles', 'engineering approach', 'shigley', 'hibbeler', 'beer', 'johnston',
    'incropera', 'holman', 'kreith', 'callister', 'kalpakjian', 'arora', 'electrical technology', 'theraja',
    'khurmi', 'spotts', 'faires', 'stoecker', 'el-wakil', 'el wakil', 'potter', 'streeter', 'munson',
    'nag ', 'black & veatch', 'black and veatch', 'rajput', 'bhandari', 'norton', 'juvinall', 'hamrock',
    'mcgraw', 'wiley', 'pearson', 'elsevier', 'springer', 'prentice', 'textbook', 'text book', 'edition', ' ed ',
    'agulan', 'mallare', 'morse', 'dossat', 'stoker', 'jones', 'van wylen', 'sonntag', 'moran', 'shapiro']
REVIEW_WORDS = ['capote', 'mandawe', 'besavilla', 'gillesania', 'tiong', 'ibong', 'alco', 'aerc', 'refresher',
    'reviewer', 'review', 'past board', 'board exam', 'board problem', 'elements', 'pse ', 'pse module',
    '1001', 'solved problem', 'mcq', 'quiz', 'exam', 'problem set', 'drill', 'weekly', 'day exam', 'terms']
HANDOUT_WORDS = ['handout', 'lecture', 'lesson', 'module', 'slides', 'presentation', 'tips', 'formula',
    'summar', 'calculator', 'notes', 'ptpx']

Q_LINE = re.compile(r'^\s*(?:\(?\d{1,4}[.)]|[Qq]\d{1,4}[.:)])\s+\S')
OPT = re.compile(r'(?:^|\s)(?:\(?[a-dA-D][.)])\s+\S')
KEYWORDS_LESSON = re.compile(r'\b(chapter|section|definition|introduction|example|figure|fig\.|theory|derivation)\b', re.I)
ANSWER = re.compile(r'\b(answer key|answers?\s*:|ans\.?\s*[:=])', re.I)


def md5(path, block=1 << 20):
    h = hashlib.md5()
    with open(path, 'rb') as f:
        while True:
            b = f.read(block)
            if not b:
                break
            h.update(b)
    return h.hexdigest()


def walk_units(root, only=None):
    """Yield (relpath, kind, files): documents one by one, photo folders as one set."""
    for d, dirs, files in os.walk(root):
        rel_d = os.path.relpath(d, root)
        parts = [] if rel_d == '.' else rel_d.split(os.sep)
        dirs[:] = sorted(x for x in dirs if x not in SKIP_DIRS)
        if any(p in SKIP_DIRS for p in parts):
            continue
        if only and not rel_d.lower().startswith(only.lower()) and not (only.lower().startswith(rel_d.lower()) or rel_d == '.'):
            continue
        imgs = sorted(f for f in files if os.path.splitext(f)[1].lower() in IMG)
        if imgs:
            yield (rel_d if rel_d != '.' else '(top)', 'photos', [os.path.join(d, f) for f in imgs])
        for f in sorted(files):
            ext = os.path.splitext(f)[1].lower()
            if ext in DOC:
                rel = os.path.join(rel_d, f) if rel_d != '.' else f
                if only and not rel.lower().startswith(only.lower()):
                    continue
                yield (rel, ext[1:], [os.path.join(d, f)])


def text_stats(texts):
    lines = [l for t in texts for l in t.splitlines() if l.strip()]
    chars = sum(len(t) for t in texts)
    q = sum(1 for l in lines if Q_LINE.match(l))
    o = sum(len(OPT.findall(l)) for l in lines)
    les = sum(len(KEYWORDS_LESSON.findall(t)) for t in texts)
    ans = sum(len(ANSWER.findall(t)) for t in texts)
    return chars, q, o, les, ans


def pdf_info(path):
    import fitz
    try:
        fitz.TOOLS.mupdf_display_errors(False)
    except Exception:
        pass
    doc = fitz.open(path)
    n = doc.page_count
    idx = sorted(set([0, 1, 2] + [int(i * (n - 1) / 9) for i in range(10)])) if n else []
    texts = []
    for i in idx:
        if 0 <= i < n:
            try:
                texts.append(doc[i].get_text())
            except Exception:
                texts.append('')
    toc = doc.get_toc(simple=True) or []
    meta = doc.metadata or {}
    title = ' '.join(x for x in [meta.get('title') or '', meta.get('author') or ''] if x).strip()
    doc.close()
    return n, texts, len(idx), toc, title


def pptx_info(path):
    from pptx import Presentation
    p = Presentation(path)
    texts = []
    for s in p.slides:
        t = []
        for sh in s.shapes:
            if getattr(sh, 'has_text_frame', False) and sh.has_text_frame:
                t.append(sh.text_frame.text)
        texts.append('\n'.join(t))
    return len(p.slides), texts


def docx_info(path):
    import docx
    d = docx.Document(path)
    text = '\n'.join(p.text for p in d.paragraphs)
    words = len(text.split())
    return max(1, round(words / 400)), [text]


def guess_book(name_blob, unit_kind, folder):
    b = ' ' + name_blob.lower() + ' '
    if unit_kind == 'photos':
        return 'PHOTO-SET'
    if any(w in b for w in REVIEW_WORDS):
        return 'BOARD-REVIEW'
    if any(w in b for w in TEXTBOOK_WORDS) or 'textbooks' in folder.lower() or 'pdf_books' in folder.lower():
        return 'TEXTBOOK'
    if any(w in b for w in HANDOUT_WORDS) or unit_kind in ('pptx', 'ppt'):
        return 'HANDOUT'
    return 'OTHER'


def guess_kind(sampled, chars, q, o, les):
    if sampled == 0 or chars < 80 * max(1, sampled):
        return 'UNKNOWN'
    qpp = q / sampled
    opp = o / sampled
    lpp = les / sampled
    if (qpp >= 1.5 or opp >= 3) and lpp < 1.5:
        return 'REVIEW'
    if (qpp >= 1.0 or opp >= 2) and lpp >= 1.5:
        return 'MIXED'
    if qpp < 0.5 and opp < 1:
        return 'LESSON'
    return 'MIXED'


def route(book, kind, big):
    if book == 'TEXTBOOK':
        return 'lessons + taxonomy only (mapper, study-writer)' + ('; Gemini book map (qbank-textbook)' if big else '')
    if book == 'BOARD-REVIEW':
        if big:
            return 'equations + questions; Gemini book map (qbank-textbook), then extractor + writer'
        return 'questions (extractor batch) + equations (writer)'
    if book == 'PHOTO-SET':
        return 'questions: reading program, then extractor batch' if kind != 'LESSON' else 'lessons (writer)'
    if kind == 'REVIEW':
        return 'questions (extractor batch)'
    if kind == 'LESSON':
        return 'lessons (writer)' + ('; Gemini book map' if big else '')
    if kind == 'MIXED':
        return 'questions + lessons' + ('; Gemini book map' if big else '')
    return 'Gemini map-only to decide'


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--only', help='limit to a sub-path of To extract')
    a = ap.parse_args()
    t0 = time.time()

    done_hash = {}
    for d, dirs, files in os.walk(DONE):
        for f in files:
            p = os.path.join(d, f)
            try:
                done_hash.setdefault(md5(p), os.path.relpath(p, DONE))
            except OSError:
                pass

    recs, seen = [], {}
    for rel, kind, files in walk_units(TODO, a.only):
        size = sum(os.path.getsize(f) for f in files)
        r = dict(path=rel, type=kind, files=len(files), mb=round(size / 2**20, 1), pages=0, text='', toc=0,
                 toc_top=[], q=0, opts=0, lesson_words=0, answers=0, sampled=0, title='', in_done='', dup_of='',
                 kind='UNKNOWN', book='OTHER', size_class='SMALL', route='', note='')
        try:
            if kind == 'photos':
                r['pages'] = len(files)
                hs = [md5(f) for f in files]
                hit = sum(1 for h in hs if h in done_hash)
                if hit:
                    r['in_done'] = '%d of %d photos' % (hit, len(files))
                r['text'] = 'pictures'
            else:
                f = files[0]
                h = md5(f)
                if h in done_hash:
                    r['in_done'] = done_hash[h]
                if h in seen:
                    r['dup_of'] = seen[h]
                seen.setdefault(h, rel)
                if kind == 'pdf':
                    n, texts, s, toc, title = pdf_info(f)
                    r['pages'], r['sampled'], r['toc'], r['title'] = n, s, len(toc), title
                    r['toc_top'] = [t[1][:60] for t in toc if t[0] == 1][:12]
                    chars, q, o, les, ans = text_stats(texts)
                    r.update(q=q, opts=o, lesson_words=les, answers=ans)
                    r['text'] = 'text' if chars >= 200 * max(1, s) else ('little text' if chars > 0 else 'scan')
                    r['kind'] = guess_kind(s, chars, q, o, les)
                    r['_first'] = (texts[0] if texts else '')[:300]
                elif kind == 'pptx':
                    n, texts = pptx_info(f)
                    r['pages'], r['sampled'] = n, n
                    chars, q, o, les, ans = text_stats(texts)
                    r.update(q=q, opts=o, lesson_words=les, answers=ans)
                    r['text'] = 'text' if chars > 50 * max(1, n) else 'mostly pictures'
                    r['kind'] = guess_kind(n, chars, q, o, les)
                    r['_first'] = (texts[0] if texts else '')[:300]
                elif kind == 'docx':
                    n, texts = docx_info(f)
                    r['pages'], r['sampled'] = n, n
                    chars, q, o, les, ans = text_stats(texts)
                    r.update(q=q, opts=o, lesson_words=les, answers=ans)
                    r['text'] = 'text'
                    r['kind'] = guess_kind(n, chars, q, o, les)
                    r['_first'] = texts[0][:300]
                elif kind in ('ppt', 'doc'):
                    r['note'] = 'old Office format: the reading program cannot open it; convert or let Gemini read a PDF print'
                elif kind in ('mp4', 'mov'):
                    r['note'] = 'video: not read'
                else:
                    r['pages'] = 1
                    r['note'] = 'data or text file'
        except Exception as e:
            r['note'] = 'could not open: %s' % str(e)[:80]

        folder = os.path.dirname(rel)
        blob = ' '.join([rel, r['title'], r.get('_first', '')[:120]])
        r['book'] = guess_book(blob, kind, folder)
        r['size_class'] = 'BIG' if r['pages'] >= BIG_PAGES else 'SMALL'
        if kind == 'photos':
            r['kind'] = 'UNKNOWN'   # the reading program / Gemini decides from the pictures
        if r['book'] == 'TEXTBOOK' and r['kind'] == 'REVIEW':
            r['note'] = (r['note'] + '; ' if r['note'] else '') + 'named like a textbook but reads like questions: check'
        r['route'] = route(r['book'], r['kind'], r['size_class'] == 'BIG')
        if r['in_done'] and kind != 'photos':
            r['route'] = 'already in DONE: skip'
        if r['dup_of']:
            r['route'] = 'duplicate of ' + r['dup_of'] + ': skip'
        recs.append(r)

    # John's corrections (QBank App\phase1-overrides.json), longest prefix first
    ov_path = os.path.join(HERE, '..', 'phase1-overrides.json')
    rules = []
    if os.path.exists(ov_path):
        with open(ov_path, encoding='utf-8') as f:
            rules = sorted(json.load(f).get('rules', []), key=lambda x: -len(x['prefix']))
    for r in recs:
        if r['route'].endswith(': skip') and r['route'].startswith(('already', 'duplicate')):
            continue
        for ru in rules:
            if r['path'].lower().startswith(ru['prefix'].lower()):
                for k in ('book', 'kind', 'note'):
                    if k in ru:
                        r[k] = ru[k]
                r['route'] = ru.get('route') or route(r['book'], r['kind'], r['size_class'] == 'BIG')
                r['override'] = ru['prefix']
                break
        if r['type'] in ('mp4', 'mov'):
            r['route'] = 'skip: video (not read)'

    # Gemini need (map-only): only where the free programs cannot read - scans, picture-only
    # slides and print-outs, old Office files. Text PDFs need no Gemini: bookmarks or contents
    # pages give the chapter map for free. Photo sets go to the reading program first.
    for r in recs:
        skip = r['route'].startswith('skip') or r['route'].endswith(': skip') or 'no new job' in r['route']
        need = (not skip and r['type'] not in ('photos', 'mp4', 'mov', 'tsv', 'csv', 'md', 'txt', 'xlsx', 'xls')
                and (r['text'] in ('scan', 'little text', 'mostly pictures') or r['type'] in ('ppt', 'doc')))
        r['gemini_calls'] = math.ceil(max(r['pages'], 1) / GEMINI_PAGES_PER_CALL) if need else 0
        r['_gfolder'] = os.path.dirname(r['path']) if need and r['size_class'] == 'SMALL' else None
    # small files in one folder are sent together (gemini_parse.py reads a folder of small PDFs as one set)
    folder_pages = defaultdict(int)
    for r in recs:
        if r['_gfolder'] is not None:
            folder_pages[r['_gfolder']] += max(r['pages'], 1)
    batched_calls = sum(r['gemini_calls'] for r in recs if r['gemini_calls'] and r['_gfolder'] is None) + \
        sum(math.ceil(p / GEMINI_PAGES_PER_CALL) for p in folder_pages.values())
    for r in recs:
        r.pop('_gfolder', None)
        if not r['gemini_calls']:
            r['route'] = r['route'].replace('Gemini book map (qbank-textbook)', 'free chapter map (bookmarks or contents pages)').replace('Gemini book map', 'free chapter map')

    # Free chapter lists for the topic-map step: one small file per PDF that has bookmarks
    tocdir = os.path.join(OUT, 'toc')
    os.makedirs(tocdir, exist_ok=True)
    import fitz
    for r in recs:
        if r['type'] == 'pdf' and r['toc'] and not (r['route'].startswith('skip') or r['route'].endswith(': skip') or 'no new job' in r['route']):
            try:
                with fitz.open(os.path.join(TODO, r['path'])) as d:
                    toc = [t for t in d.get_toc(simple=True) if t[0] <= 2]
            except Exception:
                continue
            if len(toc) < 3:
                continue
            name = re.sub(r'[^\w\- ]+', '_', os.path.splitext(os.path.basename(r['path']))[0])[:80]
            with open(os.path.join(tocdir, name + '.md'), 'w', encoding='utf-8') as f:
                f.write('# %s\n\nSource: `%s` (%d pages). Bookmarks, levels 1-2, with page numbers.\n\n' % (name, r['path'], r['pages']))
                f.write('\n'.join(('  ' * (lv - 1)) + '- %s (p. %d)' % (title.strip(), pg) for lv, title, pg in toc[:600]) + '\n')
            r['toc_file'] = 'toc\\' + name + '.md'

    for r in recs:
        r.pop('_first', None)
    os.makedirs(OUT, exist_ok=True)
    with open(os.path.join(OUT, 'phase1.json'), 'w', encoding='utf-8') as f:
        json.dump(recs, f, indent=1, ensure_ascii=False)

    live = [r for r in recs if not (r['route'].endswith(': skip') or r['route'].startswith('skip'))]
    pages = sum(r['pages'] for r in live)
    calls = batched_calls
    by = lambda k: Counter(r[k] for r in live)
    L = ['# Phase 1: what is waiting in To extract', '',
         'Written by `QBank App\\tools\\phase1_inventory.py` on %s (%.0f s). Free and local: no Gemini, no Claude reading. Rewritten on every run.' % (time.strftime('%Y-%m-%d %H:%M'), time.time() - t0), '',
         '**Book kind, content kind and route here are GUESSES** from file names and a few sample pages. They are never used to send work to an extractor or writer: `phase2.py confirm` checks every source against its real content (Gemini page maps, the reading program\'s counts) and lists what it rerouted (`PHASE2.md`).', '',
         '## Summary', '',
         '- Units: %d (documents, and photo folders counted as one set each); %d skipped (already in DONE or duplicates).' % (len(recs), len(recs) - len(live)),
         '- Pages to handle: %d (photos count one page each).' % pages,
         '- Size: ' + ', '.join('%s %d' % kv for kv in sorted(by('size_class').items())),
         '- Book kind: ' + ', '.join('%s %d' % kv for kv in sorted(by('book').items())),
         '- Content kind (first guess): ' + ', '.join('%s %d' % kv for kv in sorted(by('kind').items())),
         '- Text: ' + ', '.join('%s %d' % kv for kv in sorted(by('text').items()) if kv[0]),
         '- PDFs with their own chapter bookmarks (free topic map): %d' % sum(1 for r in live if r['toc']),
         '- Gemini map-only needed: %d units, about %d free calls with small files of one folder sent together (about %d days at the %d-a-day safety cap).' % (
             sum(1 for r in live if r['gemini_calls']), calls, math.ceil(calls / GEMINI_DAILY_CAP) if calls else 0, GEMINI_DAILY_CAP),
         '- Not readable as is: %d (old .ppt/.doc, video, errors).' % sum(1 for r in live if r['note'] and ('cannot' in r['note'] or 'video' in r['note'] or 'could not' in r['note'])),
         '', '## Routes', '']
    for k, v in by('route').most_common():
        L.append('- %s: %d' % (k, v))
    L += ['', '## Table', '',
          '| Path | Type | Pages | MB | Size | Text | Bookmarks | Q / options / lesson words in sample | Book | Kind | In DONE | Gemini calls | Route | Note |',
          '|---|---|---|---|---|---|---|---|---|---|---|---|---|---|']
    for r in sorted(recs, key=lambda r: r['path'].lower()):
        L.append('| %s | %s | %d | %s | %s | %s | %s | %d / %d / %d | %s | %s | %s | %d | %s | %s |' % (
            r['path'], r['type'], r['pages'], r['mb'], r['size_class'], r['text'], r['toc'] or '',
            r['q'], r['opts'], r['lesson_words'], r['book'], r['kind'], r['in_done'], r['gemini_calls'], r['route'], r['note']))
    with open(os.path.join(OUT, 'PHASE1.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(L) + '\n')
    print('\n'.join(L[6:L.index('## Table') - 1]))


if __name__ == '__main__':
    main()
