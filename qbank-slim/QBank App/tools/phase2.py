"""Phase 2 of John's workflow: organize what Phase 1 listed, and confirm every source from its
real content before any extractor or writer job (John, 2026-11-19: no guesses carried forward).

Run phase1_inventory.py first; this reads To extract\\_READ\\phase1.json.

  py phase2.py tidy            list the moves (nothing moves)
  py phase2.py tidy --go       move duplicates, copies of DONE files, project records, own June
                               files and LOOKSFAM to Desktop\\ME REVIEW\\_Archive\\Phase 2 tidy <date>,
                               and the used Machine Design 1 files to DONE (log: _READ\\phase2-moves.tsv)
  py phase2.py ppt [--go]      old .ppt decks -> PDF with PowerPoint (originals to the archive)
  py phase2.py gemini [--go]   Gemini map-only jobs for scans and picture-only files (free key,
                               Flash-Lite, stops before the daily safety cap; same command carries on)
  py phase2.py confirm         confirm each source from its content, reroute wrong guesses, and
                               write _READ\\PHASE2.md (+ phase2.json) with the job list for Phase 3

Evidence used by confirm (never the file name alone):
  text PDFs, slides, Word files  every page read by this program and sorted into question,
                                 solution, lesson, formula or picture-only pages
  scans, picture-only files      Gemini's page map (map.json): kind of every page
  photo sets                     the reading program's question counts (state.json), or a Gemini map
A source is CONFIRMED when the evidence is clear, BORDERLINE when it is not (gets a Gemini map or a
two-page look), PENDING when no evidence exists yet (waiting for Gemini or the reading program).
"""
import argparse, json, math, os, re, shutil, subprocess, sys, time
from collections import Counter, defaultdict

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
CLAUDE = os.path.abspath(os.path.join(HERE, '..', '..', '..'))
SRC = os.path.join(CLAUDE, 'SOURCES')
TODO = os.path.join(SRC, 'To extract')
DONE = os.path.join(SRC, 'DONE')
READ = os.path.join(TODO, '_READ')
ARCH = os.path.join(CLAUDE, '_Archive', 'Phase 2 tidy ' + time.strftime('%Y-%m-%d'))
JOBS = os.path.join(READ, 'phase2_gemini_jobs.json')
# Borderline sources settled by looking at real pages: {path: {"kind": REVIEW|LESSON|BOTH, "note": "..."}}
LOOKS = os.path.join(HERE, '..', 'phase2-looks.json')
PHOTO_EXT = {'.jpg', '.jpeg', '.png', '.webp', '.heic', '.bmp', '.gif', '.tif', '.tiff'}
PAGES_PER_CALL = 20

# shares of pages that decide a kind
REVIEW_MIN = 0.60      # question/solution pages at least this share, lesson pages under BOTH_MIN -> REVIEW
BOTH_MIN = 0.15        # both shares at least this -> BOTH (extract questions and lessons)
LESSON_MAX_Q = 0.10    # question share under this -> LESSON
TEXTBOOK_CARDS_MIN = 0.50  # a textbook gives cards only when question/solution pages are the majority
PICTURE_MAX = 0.40     # more picture-only pages than this -> text cannot confirm; needs Gemini


def load_phase1():
    p = os.path.join(READ, 'phase1.json')
    if not os.path.exists(p):
        sys.exit('Run phase1_inventory.py first.')
    with open(p, encoding='utf-8') as f:
        return json.load(f)


def is_skip(r):
    rt = r['route']
    return rt.startswith('skip') or rt.endswith(': skip') or rt.startswith('duplicate of') or 'no new job' in rt


def is_parked(r):
    return 'low priority' in r['route']


def safe_move(src, dst, log):
    os.makedirs(os.path.dirname(dst), exist_ok=True)
    base, ext = os.path.splitext(dst)
    n = 2
    while os.path.exists(dst):
        dst = '%s (%d)%s' % (base, n, ext)
        n += 1
    shutil.move(src, dst)
    log.append((time.strftime('%Y-%m-%d %H:%M'), src, dst))
    return dst


def write_log(log):
    if not log:
        return
    p = os.path.join(READ, 'phase2-moves.tsv')
    new = not os.path.exists(p)
    with open(p, 'a', encoding='utf-8') as f:
        if new:
            f.write('when\tfrom\tto\n')
        for row in log:
            f.write('\t'.join(row) + '\n')


# ---------------------------------------------------------------- tidy
def cmd_tidy(a):
    recs = load_phase1()
    moves = []
    for r in recs:
        rt = r['route']
        if r['type'] == 'photos':
            continue
        src = os.path.join(TODO, r['path'])
        if rt.startswith('duplicate of') or rt.startswith('already in DONE'):
            moves.append((src, os.path.join(ARCH, 'Duplicates', r['path']), rt[:70]))
        elif rt.startswith('skip: the project') or rt.startswith('skip: project record'):
            moves.append((src, os.path.join(ARCH, 'Project files', r['path']), rt[:70]))
        elif 'no new job' in rt:
            moves.append((src, os.path.join(DONE, r['path']), 'used for the MD1 packs -> DONE'))
    for d, dirs, files in os.walk(TODO):
        for x in list(dirs):
            if x == 'LOOKSFAM':
                p = os.path.join(d, x)
                moves.append((p, os.path.join(CLAUDE, '_Archive', 'LOOKSFAM', os.path.relpath(p, TODO)), 'LOOKSFAM: ignored by John'))
                dirs.remove(x)
    moves = [m for m in moves if os.path.exists(m[0])]
    print('%d moves%s.' % (len(moves), '' if a.go else ' planned (nothing moved; add --go)'))
    for s, d, why in moves[:200]:
        print('  %s  ->  %s   [%s]' % (os.path.relpath(s, SRC), os.path.relpath(d, CLAUDE), why))
    if a.go:
        log = []
        for s, d, why in moves:
            safe_move(s, d, log)
        write_log(log)
        print('Moved %d. Log: %s. Rerun phase1_inventory.py.' % (len(log), os.path.join(READ, 'phase2-moves.tsv')))


# ---------------------------------------------------------------- old .ppt
PS_CONVERT = r'''
$ErrorActionPreference = 'Stop'
$pp = New-Object -ComObject PowerPoint.Application
try {
  $p = $pp.Presentations.Open('{src}', $true, $false, $false)
  $p.SaveAs('{dst}', 32)
  $p.Close()
} finally { $pp.Quit() }
'''


PS_WORD = r'''
$ErrorActionPreference = 'Stop'
$w = New-Object -ComObject Word.Application
try {
  $d = $w.Documents.Open('{src}', $false, $true)
  $d.SaveAs2('{dst}', 17)
  $d.Close($false)
} finally { $w.Quit() }
'''
CONVERTED = os.path.join(READ, 'converted')


def converted_pdf(rel):
    return os.path.join(CONVERTED, rel + '.pdf')


def cmd_ppt(a):
    recs = load_phase1()
    # slides and Word files the reading program found few questions in: a PDF copy for Gemini (originals stay)
    p2 = os.path.join(READ, 'phase2.json')
    look = set()
    if os.path.exists(p2):
        look = {c['path'] for c in json.load(open(p2, encoding='utf-8')) if 'a look' in c['route']}
    copies = [r for r in recs if r['path'] in look and r['type'] in ('pptx', 'docx')]
    print('%d slide / Word files to copy as PDF for Gemini%s.' % (len(copies), '' if a.go else ' (nothing done; add --go)'))
    for r in copies:
        dst = converted_pdf(r['path'])
        print('  ' + r['path'], end=' ... ' if a.go else '\n', flush=True)
        if not a.go:
            continue
        if os.path.exists(dst):
            print('already there')
            continue
        os.makedirs(os.path.dirname(dst), exist_ok=True)
        tpl = PS_CONVERT if r['type'] == 'pptx' else PS_WORD
        script = tpl.replace('{src}', os.path.join(TODO, r['path']).replace("'", "''")).replace('{dst}', dst.replace("'", "''"))
        res = subprocess.run(['powershell', '-NoProfile', '-Command', script], capture_output=True, text=True, timeout=1800)
        print('done' if res.returncode == 0 and os.path.exists(dst) else 'failed: ' + (res.stderr or res.stdout).strip()[:160])
    todo = [r for r in recs if r['type'] == 'ppt' and not is_skip(r)]
    print('%d old .ppt decks%s.' % (len(todo), '' if a.go else ' to convert (nothing done; add --go)'))
    log = []
    for r in todo:
        src = os.path.join(TODO, r['path'])
        dst = os.path.splitext(src)[0] + '.pdf'
        print('  ' + r['path'], end=' ... ' if a.go else '\n', flush=True)
        if not a.go:
            continue
        if os.path.exists(dst):
            print('PDF already there')
            continue
        script = PS_CONVERT.replace('{src}', src.replace("'", "''")).replace('{dst}', dst.replace("'", "''"))
        res = subprocess.run(['powershell', '-NoProfile', '-Command', script], capture_output=True, text=True, timeout=600)
        if res.returncode == 0 and os.path.exists(dst):
            safe_move(src, os.path.join(ARCH, 'Converted originals', r['path']), log)
            print('done')
        else:
            print('failed: ' + (res.stderr or res.stdout).strip()[:160])
    write_log(log)


# ---------------------------------------------------------------- Gemini jobs
def gp():
    import gemini_parse
    return gemini_parse


SAMPLE_PAGES = 40     # big text books: Gemini maps this many pages spread over the whole book (2 calls)
SAMPLES = os.path.join(READ, 'samples')


def sample_pages(n):
    lo, hi = max(1, int(n * 0.03)), max(1, int(n * 0.97))
    k = min(SAMPLE_PAGES, hi - lo + 1)
    return sorted({lo + round(i * (hi - lo) / max(1, k - 1)) for i in range(k)})


def make_sample(path, pages, out):
    """Copy the chosen pages (1-based) of a PDF into a new PDF, as pictures (robust and like a scan)."""
    fitz = quiet_fitz()
    os.makedirs(os.path.dirname(out), exist_ok=True)
    doc = fitz.open()
    with fitz.open(path) as d:
        for p in pages:
            pg = d[p - 1]
            pix = pg.get_pixmap(dpi=110, colorspace=fitz.csRGB)
            new = doc.new_page(width=pg.rect.width, height=pg.rect.height)
            new.insert_image(new.rect, stream=pix.tobytes('jpeg', jpg_quality=75))
    doc.save(out)


def plan_gemini(recs):
    """Every PDF source still to be confirmed gets Gemini evidence: a full page map when it is under
    100 pages or a scan, a 40-page sample when it is a big text book. Slides and Word files are
    confirmed by the reading program's question counts instead (Gemini takes PDFs and pictures)."""
    by_path = {r['path']: r for r in recs}
    need = [r for r in recs if r['type'] == 'pdf' and not is_skip(r) and not is_parked(r)]
    big_text = [r for r in need if r['size_class'] == 'BIG' and not r.get('gemini_calls')]
    need = [r for r in need if r not in big_text]
    folders = defaultdict(list)
    for r in need:
        if r['size_class'] == 'SMALL':
            folders[os.path.dirname(r['path'])].append(r)
    jobs, solo = [], [r for r in need if r['size_class'] == 'BIG']
    G = gp()
    for folder, rs in sorted(folders.items()):
        listed = G.list_sources(os.path.join(TODO, folder))
        rel = [os.path.relpath(f, TODO) for f in listed]
        units = [by_path.get(p) for p in rel]
        ok = all(u is not None and u['size_class'] == 'SMALL' and not is_skip(u) for u in units)
        set_pages = sum(max(u['pages'], 1) for u in units) if ok else 0
        each_calls = sum(math.ceil(max(r['pages'], 1) / PAGES_PER_CALL) for r in rs)
        if ok and len(rs) > 1 and math.ceil(set_pages / PAGES_PER_CALL) <= each_calls:
            jobs.append(dict(target=folder, mode='set', units=rel, pages=set_pages,
                             calls=math.ceil(set_pages / PAGES_PER_CALL)))
        else:
            solo += rs
    for r in solo:
        jobs.append(dict(target=r['path'], mode='file', units=[r['path']], pages=max(r['pages'], 1),
                         calls=math.ceil(max(r['pages'], 1) / PAGES_PER_CALL)))
    for r in recs:                            # PDF copies of slides / Word files (phase2.py ppt)
        cp = converted_pdf(r['path'])
        if r['type'] in ('pptx', 'docx') and os.path.exists(cp):
            if r['pages'] >= 100:
                big_text.append(dict(r, _src=cp))
            else:
                jobs.append(dict(target=r['path'], src=cp, mode='file', units=[r['path']], pages=max(r['pages'], 1),
                                 calls=math.ceil(max(r['pages'], 1) / PAGES_PER_CALL)))
    try:                                      # photo sets the reading program finished but found few questions in
        state = json.load(open(os.path.join(READ, 'state.json'), encoding='utf-8'))
    except (OSError, ValueError):
        state = {}
    for r in recs:
        if r['type'] != 'photos' or is_skip(r) or is_parked(r) or r['path'] == '(top)':
            continue
        rc = reader_counts(r, state)
        if rc and rc['read'] >= int(0.9 * r['pages']) and rc['found'] / max(1, rc['read']) < 0.5:
            jobs.append(dict(target=r['path'], mode='file', units=[r['path']], pages=max(r['pages'], 1),
                             calls=math.ceil(max(r['pages'], 1) / PAGES_PER_CALL)))
    for r in big_text:
        sp = sample_pages(r['pages'])
        jobs.append(dict(target=r['path'], mode='sample', units=[r['path']], pages=len(sp), sample=sp,
                         calls=math.ceil(len(sp) / PAGES_PER_CALL), **({'src': r['_src']} if r.get('_src') else {})))
    for j in jobs:
        parent = os.path.dirname(j['target'])
        j['tag'] = re.sub(r'[^\w]+', '-', parent).strip('-')[:40] if parent else ''
        book = os.path.splitext(os.path.basename(j.get('src') or j['target']))[0] if j['mode'] != 'set' else os.path.basename(j['target'])
        if j['mode'] == 'sample':
            j['sample_pdf'] = os.path.join(SAMPLES, G.slug(book)[:60] + '.pdf')
            book = os.path.splitext(os.path.basename(j['sample_pdf']))[0]
            j['tag'] = 'sample'
        j['outdir'] = os.path.join(G.OUT_ROOT, G.slug(book) + (('-' + G.slug(j['tag'])) if j['tag'] else ''))
        j['done'] = os.path.exists(os.path.join(j['outdir'], 'map.json')) and not any(
            p.get('kind') == 'NOT_READ' for p in json.load(open(os.path.join(j['outdir'], 'map.json'), encoding='utf-8'))['pages'])
    return jobs


def cmd_gemini(a):
    recs = load_phase1()
    jobs = plan_gemini(recs)
    with open(JOBS, 'w', encoding='utf-8') as f:
        json.dump(jobs, f, indent=1, ensure_ascii=False)
    left = [j for j in jobs if not j['done']]
    G = gp()
    used = G.calls_today(G.DEFAULT_MODEL)
    cap = G.default_cap(G.DEFAULT_MODEL)
    print('%d Gemini map jobs, %d calls in all; %d jobs (%d calls) still to do. Today on %s: %d of %d safety cap used.'
          % (len(jobs), sum(j['calls'] for j in jobs), len(left), sum(j['calls'] for j in left), G.DEFAULT_MODEL, used, cap))
    if not a.go:
        for j in left:
            print('  %-4s %3d calls  %s' % (j['mode'], j['calls'], j['target']))
        print('(nothing sent; add --go)')
        return
    for j in left:
        if G.calls_today(G.DEFAULT_MODEL) + j['calls'] > cap:
            print('Stopping: the next job would pass today\'s safety cap. Run the same command tomorrow.')
            break
        target = j.get('src') or os.path.join(TODO, j['target'])
        if j['mode'] == 'sample':
            if not os.path.exists(j['sample_pdf']):
                make_sample(target, j['sample'], j['sample_pdf'])
            target = j['sample_pdf']
        cmd = [sys.executable, os.path.join(HERE, 'gemini_parse.py'), target, '--map-only']
        if j['tag']:
            cmd += ['--tag', j['tag']]
        print('== %s (%d calls)' % (j['target'], j['calls']), flush=True)
        res = subprocess.run(cmd, capture_output=True, text=True)
        if 'piece too big' in (res.stdout or ''):   # heavy scans: smaller pieces (pieces already read are kept)
            print('   pieces too big for one call; reading 10 pages a call', flush=True)
            res = subprocess.run(cmd + ['--pages-per-call', '10'], capture_output=True, text=True)
        tail = (res.stdout or '').strip().splitlines()[-3:]
        print('   ' + ' | '.join(tail) + ((' ERR ' + res.stderr.strip()[-200:]) if res.returncode else ''), flush=True)
        if 'daily limit' in (res.stdout or '') or 'safety limit' in (res.stdout or ''):
            print('Stopping: limit reached. Run the same command tomorrow.')
            break


# ---------------------------------------------------------------- confirm
# A numbered line counts as a question only when it reads like one: "12. Determine ...", "3-25 A tank ...?",
# "Problem 4: Find ...". Section headings ("3.2 Conduction"), equation numbers and plain numbered lists do not.
NUM_START = re.compile(r'^\s*\*?(?:\(?\d{1,4}[.)]|\d{1,2}\s*[–—-]\s*\d{1,4}[CE]?|[Qq]\d{1,4}[.:)]|Problem\s+\d+[.:]?|PROBLEM\s+\d+[.:]?)\s+(?=[A-Za-z(“"])')
CUE = re.compile(r'\?|\b(determine|find|calculate|compute|what|which|how (much|many|long|far)|estimate|obtain|show that|'
                 r'evaluate|solve|is equal to|most nearly|approximately|required|if the|a .{3,40} (has|is|of))\b', re.I)
OPT_LINE = re.compile(r'^\s*\(?([a-dA-D])[.)]\s+\S')
SOL = re.compile(r'\b(solution|given\s*:|required\s*:|ans(?:wer)?\s*[:=.]|answer\s*:)', re.I)
EQ = re.compile(r'=')


def classify_page(t):
    lines = [l for l in t.splitlines() if l.strip()]
    chars = len(t.strip())
    if chars < 80:
        return 'P'                          # picture-only or blank: text cannot tell
    q = 0
    for i, l in enumerate(lines):
        if NUM_START.match(l) and CUE.search(' '.join(lines[i:i + 3])):
            q += 1
    letters = Counter(m.group(1).lower() for l in lines for m in [OPT_LINE.match(l)] if m)
    option_sets = min(letters.get(x, 0) for x in 'abc') if letters else 0   # a, b and c all present = a choice set
    s = len(SOL.findall(t))
    eq_lines = sum(1 for l in lines if EQ.search(l))
    words = len(t.split())
    if q >= 2 or option_sets >= 1 and q >= 1 or option_sets >= 2:
        return 'Q'
    if s >= 1 and eq_lines >= 3 and q <= 1:
        return 'S'
    if eq_lines >= max(4, len(lines) * 0.5) and words < 250:
        return 'F'
    return 'L'


def quiet_fitz():
    import fitz
    try:
        fitz.TOOLS.mupdf_display_errors(False)
        fitz.TOOLS.mupdf_display_warnings(False)
    except Exception:
        pass
    return fitz


def text_pages(path, typ):
    try:
        if typ == 'pdf':
            fitz = quiet_fitz()
            with fitz.open(path) as d:
                return [p.get_text() for p in d]
        if typ == 'pptx':
            from pptx import Presentation
            out = []
            for s in Presentation(path).slides:
                out.append('\n'.join(sh.text_frame.text for sh in s.shapes if getattr(sh, 'has_text_frame', False) and sh.has_text_frame))
            return out
        if typ == 'docx':
            import docx
            text = '\n'.join(p.text for p in docx.Document(path).paragraphs)
            words = text.split('\n')
            pages, cur = [], []
            for l in words:                   # about 400 words a page
                cur.append(l)
                if sum(len(x.split()) for x in cur) >= 400:
                    pages.append('\n'.join(cur)); cur = []
            if cur:
                pages.append('\n'.join(cur))
            return pages
    except Exception:
        return None
    return None


def gemini_rows(rec, jobs):
    for j in jobs:
        if rec['path'] in j['units'] and os.path.exists(os.path.join(j['outdir'], 'map.json')):
            with open(os.path.join(j['outdir'], 'map.json'), encoding='utf-8') as f:
                rows = json.load(f)['pages']
            if j['mode'] == 'set':
                base = os.path.basename(rec['path'])
                rows = [r for r in rows if str(r.get('file', '')).startswith(base)]
            return rows
    return None


def reader_counts(rec, state):
    if rec['type'] == 'photos':
        folder = os.path.join(TODO, rec['path']) if rec['path'] != '(top)' else TODO
        # pictures only: slide decks and PDFs in the same folder are sources of their own
        keys = [k for k in state if os.path.dirname(k).lower() == folder.lower()
                and os.path.splitext(k)[1].lower() in PHOTO_EXT]
    else:
        keys = [k for k in state if k.lower() == os.path.join(TODO, rec['path']).lower()]
    done = [state[k] for k in keys if state[k].get('done')]
    if not done:
        return None
    return dict(read=len(done), found=sum(s.get('found', 0) for s in done), new=sum(s.get('new', 0) for s in done))


def decide(qs, ls, book):
    if book == 'TEXTBOOK':
        if qs >= TEXTBOOK_CARDS_MIN:
            return 'BOTH' if ls >= BOTH_MIN else 'REVIEW'
        return 'LESSON'
    if qs >= REVIEW_MIN and ls < BOTH_MIN:
        return 'REVIEW'
    if qs >= BOTH_MIN and ls >= BOTH_MIN:
        return 'BOTH'
    if qs < LESSON_MAX_Q:
        return 'LESSON'
    return 'BORDERLINE'


ROUTES = {
    'REVIEW': 'questions: extractor batch',
    'LESSON': 'lessons: writer (and topic map)',
    'BOTH': 'questions (extractor) + lessons (writer)',
}


def cmd_confirm(a):
    recs = load_phase1()
    jobs = json.load(open(JOBS, encoding='utf-8')) if os.path.exists(JOBS) else plan_gemini(recs)
    try:
        state = json.load(open(os.path.join(READ, 'state.json'), encoding='utf-8'))
    except (OSError, ValueError):
        state = {}
    try:
        looks = {k: v for k, v in json.load(open(LOOKS, encoding='utf-8')).items() if not k.startswith('_')}
    except (OSError, ValueError):
        looks = {}
    out = []
    for r in recs:
        if is_skip(r):
            continue
        c = dict(path=r['path'], type=r['type'], pages=r['pages'], book=r['book'], guess_kind=r['kind'],
                 guess_route=r['route'], status='PENDING', kind='', evidence='', q_share=None, l_share=None,
                 reader=None, route='', rerouted=False, folder=os.path.dirname(r['path']))
        if is_parked(r):
            c.update(status='PARKED', route=r['route'])
            out.append(c)
            continue
        # 0. the program's own page sorter: a HINT only (65% agreement with Gemini on a 60-page test,
        #    2026-11-19, _READ\calibrate\RESULT.md), never enough to confirm
        if a.hints and r['type'] in ('pdf', 'pptx', 'docx'):
            pages = text_pages(os.path.join(TODO, r['path']), r['type'])
            if pages:
                cnt = Counter(classify_page(t) for t in pages)
                readable = len(pages) - cnt['P']
                if readable:
                    c['hint'] = 'program hint: questions about %d%%' % round(100 * (cnt['Q'] + cnt['S']) / readable)
        # 1. Gemini page map: full for small files and scans, a 40-page sample for big text books
        rows = gemini_rows(r, jobs)
        if rows:
            k = Counter(x.get('kind') for x in rows)
            read = [x for x in rows if x.get('kind') not in ('NOT_READ', 'FRONT_MATTER', 'BLANK_OR_OTHER')]
            if read and k['NOT_READ'] == 0:
                q = k['REVIEW'] + k['ANSWER_KEY'] + k['SOLUTIONS'] + 0.5 * k['MIXED']
                l = k['LESSON'] + k['FORMULAS'] + 0.5 * k['MIXED']
                c['q_share'], c['l_share'] = round(q / len(read), 2), round(l / len(read), 2)
                c['evidence'] = 'Gemini %s of %d pages: ' % ('sample' if len(rows) < r['pages'] else 'map', len(rows)) + \
                    ', '.join('%s %d' % kv for kv in k.most_common())
            elif k['NOT_READ']:
                c['evidence'] = 'Gemini map unfinished (%d pages not read yet)' % k['NOT_READ']
        # 2. reading program: photo sets, slides and Word files (it parses the questions it counts)
        rc = reader_counts(r, state)
        c['reader'] = rc
        if c['q_share'] is None and r['type'] in ('photos', 'pptx', 'docx') and rc and rc['read'] >= 1:
            pages = r['pages'] if r['type'] != 'photos' else rc['read']
            per = rc['found'] / max(1, pages)
            if r['type'] == 'photos' and rc['read'] < max(1, int(0.9 * r['pages'])):
                pass                                   # not finished reading the set
            elif per >= 0.5:
                c['q_share'], c['l_share'] = 1.0, 0.0
                c['evidence'] = 'reading program: %d questions on %d %s (%d new)' % (
                    rc['found'], pages, 'photos' if r['type'] == 'photos' else 'pages', rc['new'])
        if c['q_share'] is not None:
            kind = decide(c['q_share'], c['l_share'], r['book'])
            c['kind'] = kind
            c['status'] = 'BORDERLINE' if kind == 'BORDERLINE' else 'CONFIRMED'
            c['route'] = ROUTES.get(kind, 'needs a look (Gemini map or two pages)')
            if r['book'] == 'TEXTBOOK' and kind == 'LESSON' and c['q_share'] >= BOTH_MIN:
                c['route'] += '; end-of-chapter problems not carded (textbook rule)'
        else:
            if r['type'] == 'photos':
                w = 'reading program (%s)' % ('%d of %d photos read' % (rc['read'], r['pages']) if rc else 'not read yet')
                if rc and rc['read'] >= int(0.9 * r['pages']) and rc['found'] / max(1, rc['read']) < 0.5:
                    w = 'a Gemini map (the reading program found few questions)'
            elif r['type'] in ('pptx', 'docx'):
                w = 'reading program' if not rc else 'a look: the reading program found few questions (convert to PDF for a Gemini map)'
            elif r['type'] == 'ppt':
                w = 'conversion to PDF (phase2.py ppt), then a Gemini map'
            else:
                w = 'Gemini %s' % ('sample (40 pages)' if r['size_class'] == 'BIG' and not r.get('gemini_calls') else 'map')
            c['route'] = 'waiting for ' + w
        lk = looks.get(r['path'])
        if lk and lk.get('kind') in ROUTES:            # settled by a look at real pages (phase2-looks.json)
            c.update(kind=lk['kind'], status='CONFIRMED', route=ROUTES[lk['kind']],
                     evidence=(c['evidence'] + '; ' if c['evidence'] else '') + 'settled by a look: ' + lk.get('note', ''))
        g = {'REVIEW': 'REVIEW', 'LESSON': 'LESSON', 'MIXED': 'BOTH'}.get(r['kind'], 'UNKNOWN')
        c['rerouted'] = c['status'] == 'CONFIRMED' and g != c['kind']
        out.append(c)

    with open(os.path.join(READ, 'phase2.json'), 'w', encoding='utf-8') as f:
        json.dump(out, f, indent=1, ensure_ascii=False)
    st = Counter(c['status'] for c in out)
    kinds = Counter(c['kind'] for c in out if c['status'] == 'CONFIRMED')
    rer = [c for c in out if c['rerouted']]
    L = ['# Phase 2: confirmed kind of every source', '',
         'Written by `QBank App\\tools\\phase2.py confirm` on %s. Rewritten on every run. Kinds come from content only '
         '(all pages of text files read by program, Gemini page maps, the reading program\'s counts); Phase 1\'s guesses are shown '
         'only to list what was rerouted.' % time.strftime('%Y-%m-%d %H:%M'), '',
         '## Summary', '',
         '- Sources: %d. ' % len(out) + ', '.join('%s %d' % kv for kv in sorted(st.items())),
         '- Confirmed kinds: ' + ', '.join('%s %d' % kv for kv in sorted(kinds.items())),
         '- Rerouted (Phase 1 guess was wrong): %d' % len(rer),
         '- Rules: REVIEW = question/solution pages %d%%+ and lesson pages under %d%%; BOTH = each %d%%+; LESSON = questions under %d%%; '
         'a textbook gives cards only when question/solution pages are the majority (%d%%+).' % (
             REVIEW_MIN * 100, BOTH_MIN * 100, BOTH_MIN * 100, LESSON_MAX_Q * 100, TEXTBOOK_CARDS_MIN * 100), '']
    L += ['## Rerouted', '', '| Source | Phase 1 guess | Confirmed | Evidence | New route |', '|---|---|---|---|---|']
    L += ['| %s | %s | %s | %s | %s |' % (c['path'], c['guess_kind'], c['kind'], c['evidence'], c['route']) for c in rer]
    for status in ('BORDERLINE', 'PENDING', 'PARKED'):
        rows = [c for c in out if c['status'] == status]
        L += ['', '## %s (%d)' % (status.capitalize(), len(rows)), '', '| Source | Pages | Evidence so far | Next |', '|---|---|---|---|']
        L += ['| %s | %d | %s | %s |' % (c['path'], c['pages'], c['evidence'] or '-', c['route']) for c in rows]
    L += ['', '## Phase 3 jobs (confirmed sources only)', '']
    groups = defaultdict(list)
    for c in out:
        if c['status'] == 'CONFIRMED':
            if c['kind'] in ('REVIEW', 'BOTH'):
                groups[('Extractor', c['folder'])].append(c)
            if c['kind'] in ('LESSON', 'BOTH'):
                groups[('Writer / topic map', c['folder'])].append(c)
    for (who, folder), cs in sorted(groups.items()):
        new = sum((c['reader'] or {}).get('new', 0) for c in cs)
        L.append('- %s, `%s`: %d sources, %d pages%s' % (who, folder or '(top)', len(cs), sum(c['pages'] for c in cs),
                                                         (', %d new questions by the reading program' % new) if new else ''))
    L += ['', '## All sources', '', '| Source | Book | Status | Kind | Q share | L share | Evidence | Route |', '|---|---|---|---|---|---|---|---|']
    L += ['| %s | %s | %s | %s | %s | %s | %s | %s |' % (c['path'], c['book'], c['status'], c['kind'], c['q_share'], c['l_share'], c['evidence'], c['route'])
          for c in sorted(out, key=lambda c: c['path'].lower())]
    with open(os.path.join(READ, 'PHASE2.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(L) + '\n')
    print('\n'.join(L[6:10]))
    print('PENDING by what they wait for: ' + ', '.join('%s %d' % kv for kv in Counter(
        c['route'].split(' (')[0] for c in out if c['status'] == 'PENDING').most_common()))


# ---------------------------------------------------------------- calibrate
CAL = os.path.join(READ, 'calibrate')


def cmd_calibrate(a):
    """Test the page sorter against Gemini on a fixed random sample of text pages (half sorted as
    question/solution pages, half as lesson/formula pages). Without --go: build the sample only.
    With --go: send it to Gemini (map-only, 20 pages a call) and report how often they agree."""
    import random
    fitz = quiet_fitz()
    rnd = random.Random(20261119)
    recs = [r for r in load_phase1() if r['type'] == 'pdf' and not is_skip(r) and not is_parked(r) and r['text'] == 'text']
    picks = {'QS': [], 'LF': []}
    for r in rnd.sample(recs, len(recs)):
        pages = text_pages(os.path.join(TODO, r['path']), 'pdf') or []
        idx = list(range(len(pages)))
        rnd.shuffle(idx)
        took = {'QS': 0, 'LF': 0}
        for i in idx:
            k = classify_page(pages[i])
            grp = 'QS' if k in 'QS' else 'LF' if k in 'LF' else None
            if grp and took[grp] < 2 and len(picks[grp]) < a.n // 2:
                picks[grp].append((r['path'], i, k))
                took[grp] += 1
        if all(len(v) >= a.n // 2 for v in picks.values()):
            break
    sample = picks['QS'] + picks['LF']
    rnd.shuffle(sample)
    os.makedirs(CAL, exist_ok=True)
    out = fitz.open()
    for path, i, k in sample:
        with fitz.open(os.path.join(TODO, path)) as d:
            pg = d[i]                         # copied as a picture: robust against form fields and odd fonts
            pix = pg.get_pixmap(dpi=110, colorspace=fitz.csRGB)
            new = out.new_page(width=pg.rect.width, height=pg.rect.height)
            new.insert_image(new.rect, stream=pix.tobytes('jpeg', jpg_quality=75))
    pdf = os.path.join(CAL, 'sample.pdf')
    out.save(pdf)
    with open(os.path.join(CAL, 'sample.json'), 'w', encoding='utf-8') as f:
        json.dump([dict(source=p, page=i + 1, program=k) for p, i, k in sample], f, indent=1, ensure_ascii=False)
    print('Sample: %d pages from %d sources (%d sorted as question/solution, %d as lesson/formula): %s'
          % (len(sample), len({s[0] for s in sample}), len(picks['QS']), len(picks['LF']), pdf))
    if not a.go:
        print('(nothing sent; add --go to compare with Gemini, %d calls)' % math.ceil(len(sample) / PAGES_PER_CALL))
        return
    res = subprocess.run([sys.executable, os.path.join(HERE, 'gemini_parse.py'), pdf, '--map-only', '--tag', 'calibrate', '--redo'],
                         capture_output=True, text=True)
    G = gp()
    mp = os.path.join(G.OUT_ROOT, 'sample-calibrate', 'map.json')
    if not os.path.exists(mp):
        sys.exit('Gemini gave no map: ' + (res.stdout + res.stderr)[-300:])
    rows = json.load(open(mp, encoding='utf-8'))['pages']
    gq = {'REVIEW', 'ANSWER_KEY', 'SOLUTIONS'}
    gl = {'LESSON', 'FORMULAS'}
    agree = disagree = unclear = 0
    lines = []
    for s, row in zip(sample, rows):
        g = row.get('kind')
        prog_q = s[2] in 'QS'
        if g in gq | gl:
            ok = (g in gq) == prog_q
            agree += ok
            disagree += not ok
            if not ok:
                lines.append('| %s | %d | %s | %s |' % (s[0], s[1] + 1, s[2], g))
        else:
            unclear += 1      # MIXED, FRONT_MATTER, BLANK: not counted
    rate = agree / max(1, agree + disagree)
    with open(os.path.join(CAL, 'RESULT.md'), 'w', encoding='utf-8') as f:
        f.write('# Page sorter against Gemini (%s)\n\nAgree %d, disagree %d, not counted (MIXED / front matter) %d. '
                'Agreement %.0f%%.\n\n| Source | Page | Program | Gemini |\n|---|---|---|---|\n%s\n'
                % (time.strftime('%Y-%m-%d %H:%M'), agree, disagree, unclear, rate * 100, '\n'.join(lines)))
    print('Agree %d, disagree %d, not counted %d: agreement %.0f%%. Details: %s'
          % (agree, disagree, unclear, rate * 100, os.path.join(CAL, 'RESULT.md')))


DONE_FLAG = os.path.join(READ, 'PHASE2-DONE.txt')


def cmd_status(a):
    """One line on where Phase 2 stands (after a confirm). Writes _READ\\PHASE2-DONE.txt when nothing is
    pending any more; borderline sources then still need a two-page look (phase2-looks.json)."""
    out = json.load(open(os.path.join(READ, 'phase2.json'), encoding='utf-8'))
    st = Counter(c['status'] for c in out)
    left = [j for j in plan_gemini(load_phase1()) if not j['done']]     # fresh: maps written since the last plan
    waits = Counter(c['route'].replace('waiting for ', '').split(' (')[0] for c in out if c['status'] == 'PENDING')
    line = '%s  confirmed %d, borderline %d, pending %d (%s); Gemini jobs left %d; Gemini calls today %d' % (
        time.strftime('%Y-%m-%d %H:%M'), st['CONFIRMED'], st['BORDERLINE'], st['PENDING'],
        ', '.join('%s %d' % kv for kv in waits.most_common()) or 'none', len(left), gp().calls_today(gp().DEFAULT_MODEL))
    print(line)
    if st['PENDING'] == 0 and not left:
        with open(DONE_FLAG, 'w', encoding='utf-8') as f:
            f.write('Phase 2 evidence complete.\n' + line + '\n'
                    + ('Borderline sources still need a two-page look (phase2-looks.json), then confirm again.\n'
                       if st['BORDERLINE'] else 'No borderline sources.\n'))
        print('Phase 2 evidence complete: ' + DONE_FLAG)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('step', choices=['tidy', 'ppt', 'gemini', 'confirm', 'calibrate', 'status'])
    ap.add_argument('--go', action='store_true')
    ap.add_argument('--n', type=int, default=60, help='calibrate: pages in the sample')
    ap.add_argument('--hints', action='store_true', help='confirm: also show the program\'s own page-sorter hint (slow)')
    a = ap.parse_args()
    {'tidy': cmd_tidy, 'ppt': cmd_ppt, 'gemini': cmd_gemini, 'confirm': cmd_confirm, 'calibrate': cmd_calibrate,
     'status': cmd_status}[a.step](a)


if __name__ == '__main__':
    main()
