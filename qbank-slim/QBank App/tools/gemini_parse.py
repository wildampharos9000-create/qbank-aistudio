#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""QBank textbook reader - sends a big book to Gemini in pieces and maps it.

Made for textbooks and reviewer books (100 to 500+ pages) that mix lessons and review questions.
The book is cut into pieces of about 20 pages. Each piece goes to Google Gemini (free API key),
which says for every page what it is (lesson, review questions, answer key, solutions, ...),
which chapter and topic it belongs to, and copies out the questions it finds.

Output goes to  QBANK\\To extract\\_READ\\gemini\\<book name>\\
  chunks\\p0001-0020.json   Gemini's answer for each piece (kept, so a stopped run carries on)
  map.json                  every page with its kind, chapter and topic
  questions.json            questions Gemini copied out (FIRST PASS ONLY - Claude checks them)
  MAP.md                    short plain-language map: page ranges by kind and chapter
  <book> - REVIEW pages.pdf / - LESSON pages.pdf   (with --split) the pages sorted into two files

Nothing here writes the master workbook or moves the source file.

  py gemini_parse.py --check                       test that the key works and list the models
  py gemini_parse.py "<book.pdf>" --dry-run        show the pieces and number of calls, no Gemini
  py gemini_parse.py "<book.pdf>"                  map the book and copy out questions
  py gemini_parse.py "<book.pdf>" --map-only       map only (faster, fewer words back)
  py gemini_parse.py "<book.pdf>" --split          also write the REVIEW and LESSON page files
  py gemini_parse.py "<book.pdf>" --pages 120-260  only part of the book
  py gemini_parse.py "<folder>"                    a folder of photos / screenshots / small PDFs, read together as
                                                   one set (pages numbered in file-name order; MAP.md names the files)
  py gemini_parse.py "<folder>" --each             the same folder, every file as its own source
  py gemini_parse.py "<photo.jpg>"                 one picture
  --daily-cap N                                    stop after N calls today on the model (careful default; the
                                                   day's count is kept in To extract\\_READ\\gemini\\_usage.json)

The key: put it in the environment variable GEMINI_API_KEY, or in the file
QBank App\\gemini-key.txt (one line). That file is kept off GitHub. This program never prints it.
Free keys have small daily limits; when the day's limit is used up the program stops and says so.
Run the same command the next day and it carries on where it stopped.
"""
import argparse, base64, collections, datetime, glob, io, json, os, re, sys, time, urllib.error, urllib.request

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)
QBANK = os.path.dirname(APP)
SOURCES = os.path.join(os.path.dirname(QBANK), 'SOURCES')      # moved out of QBANK in W3
OUT_ROOT = os.path.join(SOURCES, 'To extract', '_READ', 'gemini')
KEY_FILE = os.path.join(APP, 'gemini-key.txt')
API = 'https://generativelanguage.googleapis.com/v1beta'
DEFAULT_MODEL = 'gemini-flash-lite-latest'     # largest free daily allowance; use --model gemini-flash-latest for harder books
KINDS = ['LESSON', 'REVIEW', 'ANSWER_KEY', 'SOLUTIONS', 'MIXED', 'FORMULAS', 'FRONT_MATTER', 'BLANK_OR_OTHER']
REVIEW_KINDS = {'REVIEW', 'ANSWER_KEY', 'SOLUTIONS', 'MIXED'}
LESSON_KINDS = {'LESSON', 'FORMULAS', 'MIXED'}

PROMPT = """You are reading pages {first}-{last} of a {total}-page Mechanical Engineering board-exam {what}
("{book}"). The attached PDF holds only these pages; its page 1 is page {first} of the whole. A page may be
a phone photo or a screenshot of a printed page; read what is on it.

For EVERY page in the attachment, in order, give:
- page: the page number inside the attachment (1, 2, 3 ...), not the printed page number
- printed_page: the page number printed on the page, or "" if none
- kind: one of LESSON (teaching text, derivations, worked examples that teach), REVIEW (numbered
  practice or exam questions), ANSWER_KEY (a list of answers only), SOLUTIONS (worked solutions to
  numbered questions), MIXED (both lesson text and questions on the same page), FORMULAS (formula
  list or table without teaching), FRONT_MATTER (cover, contents, preface, index), BLANK_OR_OTHER
- chapter: the chapter or part title in force on this page (carry it over from earlier pages if the
  page has no heading; use "" if unknown)
- topic: the specific topic or section heading (short)
- figure: true if the page has a diagram, chart or table needed to understand it
- note: anything odd in a few words (scanned badly, handwritten marks, cut off), else ""
{qtext}
Copy text exactly as printed. Do not solve, correct or invent anything. Do not skip pages."""

QTEXT = """
Also copy out EVERY numbered question on these pages into "questions":
- page: page number inside the attachment
- number: the printed question number
- stem: the full question text, exactly as printed (write formulas in plain text, e.g. P = 2*pi*N*T/60)
- choices: the answer options as printed with their letters ("a. 12 kW"), or [] if none
- answer: the letter of the answer IF THE PAGE SHOWS ONE. Look closely: many of these scans mark the
  answer by a coloured highlight over one choice, a circle, a check mark, a tick, bold or underline,
  or a handwritten letter beside the number. Answers can also be printed ("Ans: B") or listed on an
  answer-key page within these pages. If no choice is marked, give "".
- answer_source: PRINTED, MARKED (highlight, circle, tick, handwriting), KEY_PAGE (from an answer-key
  page), or NONE when answer is ""
- figure: true if the question needs a figure
"""

PAGE_SCHEMA = {
    'type': 'OBJECT',
    'properties': {
        'page': {'type': 'INTEGER'}, 'printed_page': {'type': 'STRING'},
        'kind': {'type': 'STRING', 'enum': KINDS},
        'chapter': {'type': 'STRING'}, 'topic': {'type': 'STRING'},
        'figure': {'type': 'BOOLEAN'}, 'note': {'type': 'STRING'},
    },
    'required': ['page', 'kind', 'chapter', 'topic'],
}
Q_SCHEMA = {
    'type': 'OBJECT',
    'properties': {
        'page': {'type': 'INTEGER'}, 'number': {'type': 'STRING'}, 'stem': {'type': 'STRING'},
        'choices': {'type': 'ARRAY', 'items': {'type': 'STRING'}},
        'answer': {'type': 'STRING'},
        'answer_source': {'type': 'STRING', 'enum': ['PRINTED', 'MARKED', 'KEY_PAGE', 'NONE']},
        'figure': {'type': 'BOOLEAN'},
    },
    'required': ['page', 'number', 'stem', 'choices', 'answer', 'answer_source', 'figure'],
}


def schema(map_only):
    props = {'pages': {'type': 'ARRAY', 'items': PAGE_SCHEMA}}
    if not map_only:
        props['questions'] = {'type': 'ARRAY', 'items': Q_SCHEMA}
    return {'type': 'OBJECT', 'properties': props, 'required': list(props)}


def need_fitz():
    try:
        import pymupdf as fitz  # PyMuPDF
        return fitz
    except ImportError:
        sys.exit('PyMuPDF is missing. Run:  py -m pip install --user pymupdf')


def get_key():
    k = os.environ.get('GEMINI_API_KEY', '').strip()
    if not k and os.path.exists(KEY_FILE):
        with open(KEY_FILE, encoding='utf-8-sig') as f:
            k = f.read().strip()
    if not k and os.environ.get('GEMINI_KEY_VIA_PROXY'):
        return ''  # cloud session: Claude's project secret adds the key header itself
    if not k:
        sys.exit('No Gemini key found. Make a free key at aistudio.google.com (Get API key), then save it\n'
                 'as one line in:  ' + KEY_FILE)
    return k


def call(path, key, body=None, timeout=600):
    hdr = {'Content-Type': 'application/json'}
    if key:
        hdr['x-goog-api-key'] = key
    req = urllib.request.Request(API + path, data=json.dumps(body).encode() if body is not None else None,
                                 headers=hdr,
                                 method='POST' if body is not None else 'GET')
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return json.loads(r.read().decode('utf-8'))


def http_error_text(e):
    try:
        return e.read().decode('utf-8', 'replace')[:2000]
    except Exception:
        return str(e)


def check(key):
    try:
        data = call('/models?pageSize=200', key)
    except urllib.error.HTTPError as e:
        sys.exit('The key did not work (HTTP %s): %s' % (e.code, http_error_text(e)[:300]))
    names = [m['name'].replace('models/', '') for m in data.get('models', [])
             if 'generateContent' in m.get('supportedGenerationMethods', [])]
    print('Key works. %d models can read files. Gemini text models:' % len(names))
    for n in sorted(n for n in names if n.startswith('gemini')):
        print('  ' + n)


IMG_EXT = {'.png', '.jpg', '.jpeg', '.webp', '.bmp', '.tif', '.tiff'}


def natural(s):
    return [int(t) if t.isdigit() else t.lower() for t in re.split(r'(\d+)', s)]


def list_sources(path):
    """A PDF, one picture, or a folder -> the list of PDF and picture files to read, in name order
    (top level of the folder only)."""
    if os.path.isdir(path):
        names = sorted((n for n in os.listdir(path)
                        if os.path.splitext(n)[1].lower() in IMG_EXT | {'.pdf'}), key=natural)
        return [os.path.join(path, n) for n in names]
    return [path]


def picture_bytes(path):
    """Upright JPEG bytes of a photo or screenshot (phone rotation applied, size limited) and its pixel size."""
    try:
        from PIL import Image, ImageOps
    except ImportError:
        sys.exit('Pillow is missing. Run:  py -m pip install --user pillow')
    im = ImageOps.exif_transpose(Image.open(path))
    im.thumbnail((2400, 2400))
    if im.mode != 'RGB':
        im = im.convert('RGB')
    buf = io.BytesIO()
    im.save(buf, 'JPEG', quality=88)
    return buf.getvalue(), im.size


def build_doc(fitz, files):
    """Put the files into one PDF, a page per PDF page or per picture. Returns it and the file name of every page."""
    doc, names = fitz.open(), []
    for f in files:
        base = os.path.basename(f)
        if f.lower().endswith('.pdf'):
            src = fitz.open(f)
            doc.insert_pdf(src)
            names += [base] * src.page_count
            src.close()
        else:
            data, (w, h) = picture_bytes(f)
            s = 842.0 / max(w, h)
            pg = doc.new_page(width=w * s, height=h * s)
            pg.insert_image(pg.rect, stream=data)
            names.append(base)
    return doc, names


def parse_range(s, total):
    if not s:
        return 1, total
    m = re.fullmatch(r'\s*(\d+)\s*-\s*(\d+)\s*', s)
    if not m:
        sys.exit('--pages must look like 120-260')
    a, b = int(m.group(1)), int(m.group(2))
    return max(1, a), min(total, b)


def piece_pdf(fitz, doc, first, last, dpi=150):
    out = fitz.open()
    out.insert_pdf(doc, from_page=first - 1, to_page=last - 1)
    data = out.tobytes(garbage=3, deflate=True)
    out.close()
    if len(data) <= 15e6:
        return data
    # scanned books: big page pictures. Redraw each page as a smaller JPEG picture (still easy to read).
    while True:
        out = fitz.open()
        for n in range(first - 1, last):
            pg = doc[n]
            pix = pg.get_pixmap(dpi=dpi, colorspace=fitz.csRGB)
            img = pix.tobytes('jpeg', jpg_quality=70)
            new = out.new_page(width=pg.rect.width, height=pg.rect.height)
            new.insert_image(new.rect, stream=img)
        data = out.tobytes(garbage=3, deflate=True)
        out.close()
        if len(data) <= 15e6 or dpi <= 90:
            return data
        dpi -= 30


LEDGER = os.path.join(OUT_ROOT, '_usage.json')


def today():
    # Google's free-limit day turns over at midnight Pacific time (about UTC-8)
    return (datetime.datetime.now(datetime.timezone.utc) - datetime.timedelta(hours=8)).strftime('%Y-%m-%d')


def default_cap(model):
    """Careful stop-before-the-limit numbers for free keys (the live numbers are on the AI Studio rate-limit page).
    Flash-Lite models have the biggest free allowance; every other model is held to a small number."""
    return 200 if 'lite' in model.lower() else 20


def calls_today(model):
    try:
        with open(LEDGER, encoding='utf-8') as f:
            return json.load(f).get(today(), {}).get(model, 0)
    except (OSError, ValueError):
        return 0


def ledger_add(model):
    try:
        with open(LEDGER, encoding='utf-8') as f:
            led = json.load(f)
    except (OSError, ValueError):
        led = {}
    day = today()
    led = {day: led.get(day, {})}          # keep only today
    led[day][model] = led[day].get(model, 0) + 1
    os.makedirs(os.path.dirname(LEDGER), exist_ok=True)
    with open(LEDGER, 'w', encoding='utf-8') as f:
        json.dump(led, f, indent=1)


def generate(key, model, body, rpm_wait):
    """One call to Gemini with the waiting and retrying rules. Returns the raw answer."""
    tries = 0
    while True:
        tries += 1
        try:
            data = call('/models/%s:generateContent' % model, key, body)
            break
        except urllib.error.HTTPError as e:
            txt = http_error_text(e)
            if e.code == 429:
                if re.search(r'PerDay|per day|daily', txt, re.I) or tries >= 4:
                    raise QuotaUsedUp(txt)
                m = re.search(r'"retryDelay":\s*"(\d+)', txt)
                wait = int(m.group(1)) + 2 if m else max(30, rpm_wait)
                print('    busy limit reached, waiting %d s ...' % wait, flush=True)
                time.sleep(wait)
                continue
            if e.code in (500, 502, 503, 504) and tries < 4:
                print('    Gemini server busy (%s), trying again in 30 s ...' % e.code, flush=True)
                time.sleep(30)
                continue
            raise RuntimeError('HTTP %s: %s' % (e.code, txt[:500]))
        except (urllib.error.URLError, TimeoutError) as e:
            if tries < 3:
                print('    network problem (%s), trying again in 30 s ...' % e, flush=True)
                time.sleep(30)
                continue
            raise
    ledger_add(model)
    return data


def pdf_part(pdf_bytes):
    return {'inline_data': {'mime_type': 'application/pdf', 'data': base64.b64encode(pdf_bytes).decode()}}


REFUSAL_REASONS = {'SAFETY', 'RECITATION', 'PROHIBITED_CONTENT', 'BLOCKLIST', 'SPII', 'OTHER'}


class RefusedOrTruncatedError(RuntimeError):
    """Raised when Gemini refuses a chunk or returns truncated/non-JSON output (triggers bisect)."""
    pass


def answer_text(data):
    cands = data.get('candidates') or []
    if not cands:
        raise RefusedOrTruncatedError('Gemini gave no answer: %s' % json.dumps(data.get('promptFeedback', data))[:400])
    finish = cands[0].get('finishReason', '')
    text = ''.join(p.get('text', '') for p in cands[0].get('content', {}).get('parts', []))
    if not text.strip() and finish in REFUSAL_REASONS:
        raise RefusedOrTruncatedError('Gemini refused chunk (finish: %s)' % finish)
    return finish, text


def ask_text(key, model, pdf_bytes, prompt, rpm_wait, temperature=0.3):
    """Plain-text answer (used for note drafts)."""
    body = {'contents': [{'role': 'user', 'parts': [pdf_part(pdf_bytes), {'text': prompt}]}],
            'generationConfig': {'temperature': temperature, 'maxOutputTokens': 65536}}
    data = generate(key, model, body, rpm_wait)
    finish, text = answer_text(data)
    return {'text': text, '_usage': data.get('usageMetadata', {}), '_finish': finish}


def ask_gemini(key, model, pdf_bytes, prompt, map_only, rpm_wait):
    body = {
        'contents': [{'role': 'user', 'parts': [pdf_part(pdf_bytes), {'text': prompt}]}],
        'generationConfig': {'responseMimeType': 'application/json', 'responseSchema': schema(map_only),
                             'temperature': 0, 'maxOutputTokens': 65536},
    }
    data = generate(key, model, body, rpm_wait)
    finish, text = answer_text(data)
    try:
        out = json.loads(text)
    except json.JSONDecodeError:
        raise RefusedOrTruncatedError('answer was cut off or not JSON (finish: %s)' % finish)
    if not isinstance(out, dict) or not out.get('pages'):
        if finish in REFUSAL_REASONS or finish == 'MAX_TOKENS':
            raise RefusedOrTruncatedError('empty pages returned (finish: %s)' % finish)
    out['_usage'] = data.get('usageMetadata', {})
    out['_finish'] = finish
    return out


class QuotaUsedUp(Exception):
    pass


def slug(s):
    return re.sub(r'[<>:"/\\|?*]+', '_', s).strip()[:80]


def list_chunk_files(outdir):
    """Return existing chunk files as [(a, b, mtime, path)] sorted oldest-first so newer/refined chunks win."""
    cdir = os.path.join(outdir, 'chunks')
    found = []
    for fn in glob.glob(os.path.join(cdir, 'p*-*.json')):
        m = re.fullmatch(r'p(\d+)-(\d+)\.json', os.path.basename(fn))
        if m:
            a, b = int(m.group(1)), int(m.group(2))
            if a <= b:
                found.append((a, b, os.path.getmtime(fn), fn))
    # Wider chunks first, then newer chunks override older ones
    found.sort(key=lambda x: (-(x[1] - x[0]), x[2], x[0]))
    return found


def contiguous_ranges(nums):
    """Turn a sorted iterable of ints into [(start, end), ...]."""
    nums = sorted(set(nums))
    if not nums:
        return []
    out = [[nums[0], nums[0]]]
    for n in nums[1:]:
        if n == out[-1][1] + 1:
            out[-1][1] = n
        else:
            out.append([n, n])
    return [(a, b) for a, b in out]


def chunk_pages_read(a, b, fn):
    """Pages (whole-book numbers) that the chunk file really holds. A file that is unreadable, or that
    Gemini answered with fewer pages than asked, covers only the pages it contains."""
    try:
        with open(fn, encoding='utf-8') as f:
            res = json.load(f)
    except (OSError, ValueError):
        return set()
    got = set()
    for p in (res.get('pages') or []) if isinstance(res, dict) else []:
        try:
            n = a + int(p.get('page', 0)) - 1
        except (TypeError, ValueError, AttributeError):
            continue
        if a <= n <= b:
            got.add(n)
    return got


def build_todo_pieces(outdir, first, last, step, redo=False):
    """Find pages in [first, last] with no answer yet and pack them into step-sized pieces.
    A piece file only counts for the pages it really returned. Where an earlier answer was short
    (some pages missing), the missing pages are asked again in pieces half the size."""
    if redo:
        return [(p, min(p + step - 1, last)) for p in range(first, last + 1, step)]
    covered, short = set(), set()
    for a, b, _, fn in list_chunk_files(outdir):
        lo, hi = max(a, first), min(b, last)
        if lo > hi:
            continue
        got = chunk_pages_read(a, b, fn)
        covered.update(n for n in got if lo <= n <= hi)
        if len(got) < b - a + 1:
            short.update(range(lo, hi + 1))
    uncovered = [p for p in range(first, last + 1) if p not in covered]
    pieces = []
    for ra, rb in contiguous_ranges(uncovered):
        # pages whose earlier piece came back short are re-asked in smaller pieces
        sub = [(x, y) for x, y in contiguous_ranges(p for p in range(ra, rb + 1) if p in short)] if short else []
        small = max(1, step // 2)
        done_short = set()
        for x, y in sub:
            for p in range(x, y + 1, small):
                pieces.append((p, min(p + small - 1, y)))
            done_short.update(range(x, y + 1))
        rest = [p for p in range(ra, rb + 1) if p not in done_short]
        for x, y in contiguous_ranges(rest):
            for p in range(x, y + 1, step):
                pieces.append((p, min(p + step - 1, y)))
    return sorted(pieces)


def merge(outdir, book, total, first, last, pieces, fitz, doc, split, names=None, asked=None):
    """Merge all chunk files overlapping [first, last], supporting bisected sub-chunks and refused pages."""
    pages, q_by_page = {}, {}
    chunks = list_chunk_files(outdir)
    used_chunks = 0
    for (a, b, _, fn) in chunks:
        if b < first or a > last:
            continue
        try:
            with open(fn, encoding='utf-8') as f:
                res = json.load(f)
        except (OSError, ValueError):
            continue
        used_chunks += 1
        chunk_qs = collections.defaultdict(list)
        for q in res.get('questions', []):
            pg = a + int(q.get('page', 0)) - 1
            if a <= pg <= b and first <= pg <= last:
                q = dict(q, page=pg)
                if names and 1 <= pg <= len(names):
                    q['file'] = names[pg - 1]
                chunk_qs[pg].append(q)
        for p in res.get('pages', []):
            n = a + int(p.get('page', 0)) - 1
            if a <= n <= b and first <= n <= last:
                p = dict(p, page=n)
                if names:
                    p['file'] = names[n - 1]
                pages[n] = p
                q_by_page[n] = chunk_qs.get(n, [])
        # Also keep questions on pages in [a, b] even if Gemini omitted that page from res['pages']
        for pg, qs in chunk_qs.items():
            if pg not in q_by_page:
                q_by_page[pg] = qs

    questions = []
    for n in range(first, last + 1):
        questions.extend(q_by_page.get(n, []))

    rows = [pages.get(n, {'page': n, 'kind': 'NOT_READ', 'chapter': '', 'topic': '',
                          **({'file': names[n - 1]} if names else {})}) for n in range(first, last + 1)]
    missing = contiguous_ranges([r['page'] for r in rows if r.get('kind') == 'NOT_READ'])
    refused = contiguous_ranges([r['page'] for r in rows if r.get('kind') == 'REFUSED_BY_GEMINI'])

    with open(os.path.join(outdir, 'map.json'), 'w', encoding='utf-8') as f:
        json.dump({'book': book, 'total_pages': total, 'pages': rows}, f, ensure_ascii=False, indent=1)
    with open(os.path.join(outdir, 'questions.json'), 'w', encoding='utf-8') as f:
        json.dump({'book': book, 'note': 'Gemini first pass. Not checked. Keys are as printed, not solved.',
                   'questions': questions}, f, ensure_ascii=False, indent=1)

    # page ranges: consecutive pages with the same kind and chapter
    ranges = []
    for r in rows:
        key = (r.get('kind'), (r.get('chapter') or '').strip())
        if ranges and ranges[-1]['key'] == key and ranges[-1]['last'] == r['page'] - 1:
            ranges[-1]['last'] = r['page']
            ranges[-1]['file_last'] = r.get('file', '')
            t = (r.get('topic') or '').strip()
            if t and t not in ranges[-1]['topics']:
                ranges[-1]['topics'].append(t)
        else:
            ranges.append({'key': key, 'first': r['page'], 'last': r['page'],
                           'file_first': r.get('file', ''), 'file_last': r.get('file', ''),
                           'topics': [t for t in [(r.get('topic') or '').strip()] if t]})
    counts = {}
    for r in rows:
        counts[r.get('kind')] = counts.get(r.get('kind'), 0) + 1
    keyed = sum(1 for q in questions if (q.get('answer') or '').strip())
    figs = sum(1 for q in questions if q.get('figure'))
    read_pages = sum(1 for r in rows if r.get('kind') != 'NOT_READ')
    L = ['# Gemini map: %s' % book, '',
         'Pages %d-%d of %d. Pages read: %d of %d (%d chunk files).' % (first, last, total, read_pages, len(rows), used_chunks),
         'Page kinds: ' + ', '.join('%s %d' % (k, v) for k, v in sorted(counts.items(), key=lambda x: -x[1])),
         'Questions copied out: %d (with a printed or marked answer: %d, needing a figure: %d).'
         % (len(questions), keyed, figs),
         '', 'This is a first pass by Gemini. Kinds and questions still get checked by Claude helpers.', '']
    if asked and asked != (first, last):
        L[2:2] = ['This run asked for pages %d-%d only; this map still covers the whole book, so pages outside that '
                  'range show as not read until they are asked for.' % asked]
    if names:
        L += ['Pages are numbered across all the files in name order (a photo is one page).', '',
              '| Pages | File | Kind | Chapter | Topics |', '|---|---|---|---|---|']
    else:
        L += ['| Pages | Kind | Chapter | Topics |', '|---|---|---|---|']
    for g in ranges:
        tp = '; '.join(g['topics'][:6]) + (' ...' if len(g['topics']) > 6 else '')
        lead = '| %d-%d | ' % (g['first'], g['last'])
        if names:
            ff, fl = g['file_first'], g['file_last']
            lead += '%s | ' % ((ff if ff == fl else '%s ... %s' % (ff, fl)).replace('|', '/'))
        L.append(lead + '%s | %s | %s |' % (g['key'][0], g['key'][1].replace('|', '/'), tp.replace('|', '/')))
    if refused:
        fmt_ref = ', '.join(('%d' % a if a == b else '%d-%d' % (a, b)) for a, b in refused)
        L += ['', 'Refused by Gemini (read from page pictures): ' + fmt_ref]
    if missing:
        fmt_mis = ', '.join(('%d' % a if a == b else '%d-%d' % (a, b)) for a, b in missing)
        L += ['', 'Not read yet (run the same command again): ' + fmt_mis]
    with open(os.path.join(outdir, 'MAP.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(L) + '\n')

    if split and not missing:
        stem = slug(os.path.splitext(book)[0])
        for name, kinds in (('REVIEW', REVIEW_KINDS), ('LESSON', LESSON_KINDS)):
            sel = [r['page'] for r in rows if r.get('kind') in kinds]
            if not sel:
                continue
            out = fitz.open()
            for n in sel:
                out.insert_pdf(doc, from_page=n - 1, to_page=n - 1)
            out.save(os.path.join(outdir, '%s - %s pages.pdf' % (stem, name)), garbage=3, deflate=True)
            out.close()
    return counts, len(questions), missing


def main():
    ap = argparse.ArgumentParser(description='Map a big book with Gemini (see the top of this file).')
    ap.add_argument('pdf', nargs='?')
    ap.add_argument('--check', action='store_true', help='test the key and list models')
    ap.add_argument('--dry-run', action='store_true', help='show the pieces only, no Gemini calls')
    ap.add_argument('--map-only', action='store_true', help='page map only, do not copy questions')
    ap.add_argument('--split', action='store_true', help='write REVIEW and LESSON page files at the end')
    ap.add_argument('--pages', help='only these pages, e.g. 120-260')
    ap.add_argument('--pages-per-call', type=int, default=20)
    ap.add_argument('--model', default=DEFAULT_MODEL)
    ap.add_argument('--rpm', type=float, default=4, help='calls per minute at most (free keys: keep 4 or less)')
    ap.add_argument('--max-calls', type=int, default=0, help='stop after this many calls (0 = no limit)')
    ap.add_argument('--redo', action='store_true', help='read pieces again even if already done')
    ap.add_argument('--tag', default='', help='add a word to the output folder name (to keep a trial run apart)')
    ap.add_argument('--each', action='store_true', help='a folder: read every file as its own source (default: all together as one set)')
    ap.add_argument('--daily-cap', type=int, default=0, help='stop after this many calls today on this model (0 = careful default)')
    a = ap.parse_args()

    if a.check:
        check(get_key())
        return
    if not a.pdf:
        ap.error('give a PDF file, a picture, a folder, or --check')
    src = os.path.abspath(a.pdf)
    if not os.path.exists(src):
        sys.exit('File not found: ' + src)
    files = list_sources(src)
    if not files:
        sys.exit('No PDF or picture files (png, jpg, jpeg, webp, bmp, tif) in that folder.')
    if a.each and os.path.isdir(src):
        for f in files:                      # every file as its own source
            print('=== ' + os.path.basename(f))
            run(a, [f], os.path.basename(f))
        return
    run(a, files, os.path.basename(src.rstrip('\\/')))


def run(a, files, book):
    fitz = need_fitz()
    if len(files) == 1 and files[0].lower().endswith('.pdf'):
        doc, names = fitz.open(files[0]), None
    else:                                    # photos, or several files read together as one set
        doc, names = build_doc(fitz, files)
    total = doc.page_count
    first, last = parse_range(a.pages, total)
    outdir = os.path.join(OUT_ROOT, slug(os.path.splitext(book)[0]) + (('-' + slug(a.tag)) if a.tag else ''))
    os.makedirs(os.path.join(outdir, 'chunks'), exist_ok=True)
    if names:
        sfile = os.path.join(outdir, 'source.json')
        listing = {'files': [os.path.basename(f) for f in files], 'pages': total}
        if os.path.exists(sfile):
            with open(sfile, encoding='utf-8') as f:
                if json.load(f) != listing and not a.redo:
                    sys.exit('The files in this folder changed since the earlier run, so the saved pieces no longer '
                             'match. Add --redo to read everything again (or move the old output folder away).')
        with open(sfile, 'w', encoding='utf-8') as f:
            json.dump(listing, f, indent=1)
    step = max(1, a.pages_per_call)
    pieces = [(p, min(p + step - 1, last)) for p in range(first, last + 1, step)]
    todo = build_todo_pieces(outdir, first, last, step, redo=a.redo)

    print('%s: %d pages, reading %d-%d in pieces of up to %d pages; %d piece(s) still to read.'
          % (book, total, first, last, step, len(todo)))
    if a.dry_run:
        sizes = [len(piece_pdf(fitz, doc, x, y)) for (x, y) in todo[:3]]
        if sizes:
            print('First pieces are about %.1f MB each (Gemini takes up to about 20 MB per call).'
                  % (sum(sizes) / len(sizes) / 1e6))
        print('Output folder: ' + outdir)
        print('Calls needed: %d. At %.0f a minute that is about %d minutes.'
              % (len(todo), a.rpm, round(len(todo) * 60 / a.rpm / 60 + 0.5)))
        return

    key = get_key()
    cap = a.daily_cap or default_cap(a.model)
    wait = 60.0 / a.rpm if a.rpm > 0 else 0
    used, tok_in, tok_out, refused_pages, stopped, short_pieces = 0, 0, 0, [], '', []
    queue = collections.deque(todo)
    while queue:
        if a.max_calls and used >= a.max_calls:
            stopped = 'stopped at --max-calls %d' % a.max_calls
            break
        if calls_today(a.model) >= cap:
            print('  %d calls already used today on %s (own safety limit %d, set with --daily-cap).'
                  % (calls_today(a.model), a.model, cap))
            stopped = 'own daily safety limit reached - run the same command tomorrow and it carries on'
            break
        x, y = queue.popleft()
        t0 = time.time()
        data = piece_pdf(fitz, doc, x, y)
        if len(data) > 19e6:
            if y > x:
                mid = (x + y) // 2
                print('  pages %d-%d are %.0f MB (too big); bisecting -> %d-%d, %d-%d'
                      % (x, y, len(data) / 1e6, x, mid, mid + 1, y), flush=True)
                queue.appendleft((mid + 1, y))
                queue.appendleft((x, mid))
                continue
            print('  page %d is %.0f MB (still too big for one call); marking REFUSED_BY_GEMINI' % (x, len(data) / 1e6), flush=True)
            res = {
                'pages': [{'page': 1, 'printed_page': '', 'kind': 'REFUSED_BY_GEMINI', 'chapter': '', 'topic': '',
                           'figure': False, 'note': 'single page too large (%.1f MB)' % (len(data) / 1e6)}],
                'questions': [], '_refused': True, '_error': 'single page too large',
            }
            with open(os.path.join(outdir, 'chunks', 'p%04d-%04d.json' % (x, y)), 'w', encoding='utf-8') as f:
                json.dump(res, f, ensure_ascii=False, indent=1)
            refused_pages.append(x)
            continue
        prompt = PROMPT.format(first=x, last=y, total=total, book=book,
                               what='set of files' if names else 'book',
                               qtext='' if a.map_only else QTEXT)
        print('  pages %d-%d ...' % (x, y), end=' ', flush=True)
        try:
            res = ask_gemini(key, a.model, data, prompt, a.map_only, wait)
        except QuotaUsedUp:
            print('the free daily limit is used up.')
            stopped = 'daily limit used up - run the same command tomorrow and it carries on'
            break
        except RefusedOrTruncatedError as e:
            used += 1
            if y > x:
                mid = (x + y) // 2
                print('refused/cut off (%s); bisecting -> %d-%d, %d-%d' % (e, x, mid, mid + 1, y), flush=True)
                queue.appendleft((mid + 1, y))
                queue.appendleft((x, mid))
            else:
                print('refused on single page (%s); marked REFUSED_BY_GEMINI, continuing.' % e, flush=True)
                res = {
                    'pages': [{'page': 1, 'printed_page': '', 'kind': 'REFUSED_BY_GEMINI', 'chapter': '', 'topic': '',
                               'figure': False, 'note': str(e)[:180]}],
                    'questions': [], '_refused': True, '_error': str(e)[:300],
                }
                with open(os.path.join(outdir, 'chunks', 'p%04d-%04d.json' % (x, y)), 'w', encoding='utf-8') as f:
                    json.dump(res, f, ensure_ascii=False, indent=1)
                refused_pages.append(x)
            rest = wait - (time.time() - t0)
            if rest > 0 and queue:
                time.sleep(rest)
            continue
        except RuntimeError as e:
            print('failed: %s' % e)
            stopped = 'error on pages %d-%d' % (x, y)
            break
        used += 1
        u = res.get('_usage', {})
        tok_in += u.get('promptTokenCount', 0)
        tok_out += u.get('candidatesTokenCount', 0)
        with open(os.path.join(outdir, 'chunks', 'p%04d-%04d.json' % (x, y)), 'w', encoding='utf-8') as f:
            json.dump(res, f, ensure_ascii=False, indent=1)
        print('%d pages, %d questions' % (len(res.get('pages', [])), len(res.get('questions', []))), flush=True)
        got = chunk_pages_read(x, y, os.path.join(outdir, 'chunks', 'p%04d-%04d.json' % (x, y)))
        if len(got) < y - x + 1:
            gone = contiguous_ranges(n for n in range(x, y + 1) if n not in got)
            short_pieces.append(', '.join(('%d' % u if u == v else '%d-%d' % (u, v)) for u, v in gone))
            print('    only %d of %d pages came back; the missing ones count as not read and are asked again '
                  'in smaller pieces on the next run.' % (len(got), y - x + 1), flush=True)
        rest = wait - (time.time() - t0)
        if rest > 0 and queue:
            time.sleep(rest)

    # outputs always describe the whole book, so a run with --pages never leaves MAP.md describing only that range
    counts, nq, missing = merge(outdir, book, total, 1, total, pieces, fitz, doc, a.split, names, asked=(first, last))
    print('Calls this run: %d (words sent about %dk, received about %dk tokens).' % (used, tok_in // 1000, tok_out // 1000))
    if refused_pages:
        print('Refused pages marked REFUSED_BY_GEMINI (read from pictures): %s' % ', '.join(map(str, refused_pages)))
    if short_pieces:
        print('Gemini returned fewer pages than asked for: %s. Run the same command again to read them.'
              % '; '.join(short_pieces))
    print('Uncovered ranges still to read: %d.%s' % (len(missing), (' ' + stopped) if stopped else ''))
    print('Map written: ' + os.path.join(outdir, 'MAP.md'))
    if a.split and missing:
        print('The REVIEW and LESSON page files are written once every piece is read.')


if __name__ == '__main__':
    main()
