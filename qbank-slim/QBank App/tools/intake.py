#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""QBank intake - the free reading program.

Reads every reviewer file in the folders listed in intake-config.json (default: QBANK\\To extract),
on this PC, with free open-source libraries, and leaves three things in "<first folder>\\_READ":

  text\\<file>.txt       the whole file as plain text, page by page, columns in reading order
  new\\<file>.new.json   only the questions that are NOT already in MASTER Question Bank.xlsx
  STATUS.md             one plain-language line per file: pages read, questions found, already in
                        the bank, new, and bank cards whose answer this file disagrees with

Nothing here writes to the workbook. New questions still have to be checked one by one before
they become cards.

  py intake.py                 read everything that is waiting (no time limit)
  py intake.py --minutes 10    stop after about 10 minutes; the next run carries on
  py intake.py --file X.pdf    one file only (path, or part of its name)
  py intake.py --redo          forget what was read before and start over

Libraries (installed for this Windows user on first use): PyMuPDF (PDF text and page pictures),
RapidOCR + ONNX Runtime (reads scanned pages and screenshots), python-pptx, python-docx, openpyxl.
"""
import argparse, hashlib, json, os, re, subprocess, sys, time

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)
QBANK = os.path.dirname(APP)
SOURCES = os.path.join(os.path.dirname(QBANK), 'SOURCES')      # Desktop\ME REVIEW\SOURCES (moved out of QBANK in W3)
CONFIG = os.path.join(APP, 'intake-config.json')
DEFAULT_CONFIG = {
    "folders": [os.path.join(SOURCES, 'To extract')],
    "skip_folders": ["_READ", "DONE", "_DUPLICATES", "LOOKSFAM", "_work_tmp", "_SET ASIDE - TEXTBOOKS",
                     "Reference Books & Reviewers"],
    "max_pages_per_file": 3000,
}
READ_EXT = {'.pdf', '.png', '.jpg', '.jpeg', '.webp', '.bmp', '.pptx', '.docx'}
IMG_EXT = {'.png', '.jpg', '.jpeg', '.webp', '.bmp'}
IMG_VERSION = 2          # raise when image reading changes: images that gave no question are read again
NEEDS = [('pymupdf', 'pymupdf'), ('rapidocr_onnxruntime', 'rapidocr-onnxruntime'), ('pptx', 'python-pptx'),
         ('docx', 'python-docx'), ('openpyxl', 'openpyxl')]


_PROGRESS = {'file': None, 'last': time.time(), 'doing': '', 'start': time.time(), 'show': False}


def log(*a):
    msg = ' '.join(str(x) for x in a)
    _PROGRESS['last'] = time.time()
    try:
        print(msg, flush=True)
    except Exception:
        pass
    if _PROGRESS['file']:
        try:
            with open(_PROGRESS['file'], 'a', encoding='utf-8') as f:
                f.write(msg + '\n')
        except Exception:
            pass


def bar(done, total, width=24):
    total = max(1, total)
    n = int(width * min(done, total) / total)
    return '[' + '#' * n + '-' * (width - n) + '] %d of %d' % (done, total)


def _mins(sec):
    sec = int(sec)
    return '%d min %02d s' % (sec // 60, sec % 60) if sec >= 60 else '%d s' % sec


def start_heartbeat(every=15):
    """While a slow file is being read, say so every few seconds, so the window is never silent."""
    import threading

    def run():
        while True:
            time.sleep(3)
            if time.time() - _PROGRESS['last'] >= every and _PROGRESS['doing']:
                log('      ... still working on %s (running for %s)' % (_PROGRESS['doing'], _mins(time.time() - _PROGRESS['start'])))
    threading.Thread(target=run, daemon=True).start()


def take_turn(out, follow):
    """Only one reading run at a time. If another one is busy (the background sync), show what it
    prints until it finishes (follow=True) or give up (follow=False). -> open lock file, or None."""
    path = os.path.join(out, 'reading.lock')
    seen = 0
    told = False
    while True:
        try:
            f = open(path, 'a+')
            if os.name == 'nt':
                import msvcrt
                f.seek(0)
                msvcrt.locking(f.fileno(), msvcrt.LK_NBLCK, 1)
            else:
                import fcntl
                fcntl.flock(f.fileno(), fcntl.LOCK_EX | fcntl.LOCK_NB)
            return f
        except Exception:
            try:
                f.close()
            except Exception:
                pass
        if not follow:
            print('The reading program is already running in another window; this one stops here.', flush=True)
            return None
        prog = os.path.join(out, 'progress.log')
        if not told:
            print('The background sync is reading files right now. Its progress is shown here;', flush=True)
            print('when it finishes, this window carries on with whatever is left.', flush=True)
            told = True
            try:
                seen = max(0, os.path.getsize(prog) - 600)
            except Exception:
                seen = 0
        try:
            with open(prog, encoding='utf-8', errors='replace') as pf:
                pf.seek(seen)
                new = pf.read()
                seen = pf.tell()
            if new.strip():
                print(new.rstrip('\n'), flush=True)
        except Exception:
            pass
        time.sleep(4)


def ensure_libs():
    missing = []
    for mod, pkg in NEEDS:
        try:
            __import__(mod)
        except Exception:
            missing.append(pkg)
    if not missing:
        return True
    log('Installing the free reading libraries (first time only): ' + ', '.join(missing))
    r = subprocess.run([sys.executable, '-m', 'pip', 'install', '--user', '--quiet',
                        '--disable-pip-version-check'] + missing)
    if r.returncode != 0:
        log('Could not install them (no internet?). The next run tries again.')
        return False
    import importlib, site
    importlib.invalidate_caches()
    try:
        sp = site.getusersitepackages()
        if sp not in sys.path:
            sys.path.append(sp)
    except Exception:
        pass
    for mod, _ in NEEDS:
        try:
            __import__(mod)
        except Exception as e:
            log('Still missing %s (%s). The next run tries again.' % (mod, e))
            return False
    return True


def low_priority():
    """Run in the background without slowing the PC down (Windows: idle priority)."""
    try:
        if os.name == 'nt':
            import ctypes
            ctypes.windll.kernel32.SetPriorityClass(ctypes.windll.kernel32.GetCurrentProcess(), 0x40)
        else:
            os.nice(15)
    except Exception:
        pass


# ---------------------------------------------------------------- page text ----------

def order_boxes(boxes, width):
    """boxes: [(x0, y0, x1, y1, text)] -> lines of text in reading order, column-aware."""
    boxes = [b for b in boxes if b[4].strip()]
    if not boxes:
        return []
    width = max(width, max(b[2] for b in boxes), 1)
    narrow = [b for b in boxes if (b[2] - b[0]) < 0.6 * width]
    gutter = None
    if len(narrow) >= 12:
        N = 1000
        occ = [0] * (N + 1)
        for bx in narrow:
            a, z = int(bx[0] / width * N), int(bx[2] / width * N)
            for x in range(max(0, a), min(N, z) + 1):
                occ[x] += 1
        allow = max(0, int(0.08 * len(narrow)))          # a few lines may run across both columns (headings)
        best = None
        x = 300
        while x < 700:
            if occ[x] <= allow:
                run = x
                while run < 700 and occ[run] <= allow:
                    run += 1
                if run - x >= 12:
                    mid = (x + run) / 2 / N * width
                    left = sum(1 for bx in narrow if bx[2] <= mid)
                    right = sum(1 for bx in narrow if bx[0] >= mid)
                    share = min(left, right) / len(narrow)
                    if share >= 0.18 and (best is None or run - x > best[1]):
                        best = (mid, run - x)
                x = run
            x += 1
        if best:
            gutter = best[0]
    if gutter is None:
        cols = [boxes]
    else:
        right = [bx for bx in boxes if bx[0] >= gutter - 0.01 * width]
        left = [bx for bx in boxes if bx not in right]
        cols = [left, right]
    out = []
    for col in cols:
        col = sorted(col, key=lambda b: ((b[1] + b[3]) / 2, b[0]))
        line, yc, h = [], None, None
        for b in col:
            c, bh = (b[1] + b[3]) / 2, max(1.0, b[3] - b[1])
            if line and abs(c - yc) < 0.5 * min(h, bh):
                line.append(b)
            else:
                if line:
                    out.append('  '.join(t[4].strip() for t in sorted(line, key=lambda t: t[0])))
                line, yc, h = [b], c, bh
        if line:
            out.append('  '.join(t[4].strip() for t in sorted(line, key=lambda t: t[0])))
    return out


_OCR = None


def ocr_boxes(img_bytes_or_path):
    global _OCR
    if _OCR is None:
        from rapidocr_onnxruntime import RapidOCR
        _OCR = RapidOCR()
    res, _ = _OCR(img_bytes_or_path)
    out = []
    for box, txt, conf in (res or []):
        xs = [p[0] for p in box]
        ys = [p[1] for p in box]
        out.append((min(xs), min(ys), max(xs), max(ys), txt))
    return out


def pdf_page_lines(doc, i):
    """-> (lines, how) for page i; how is 'text' or 'ocr'."""
    import pymupdf
    page = doc[i]
    words = page.get_text('words')
    if len(words) >= 25:
        marks = []                                   # coloured highlight rectangles (a common way to mark the key)
        try:
            for an in (page.annots() or []):
                if an.type[0] in (8, 9, 10, 11):
                    marks.append(tuple(an.rect))
            for d in page.get_drawings():
                f, r = d.get('fill'), d.get('rect')
                if f and r is not None and max(f) - min(f) > 0.25 and 4 < r.height < 45 and r.width > 8:
                    marks.append(tuple(r))
        except Exception:
            pass
        boxes, optn, flagged = [], 0, []
        for blk in page.get_text('dict').get('blocks', []):
            for ln in blk.get('lines', []):
                spans = [sp for sp in ln.get('spans', []) if sp.get('text', '').strip()]
                if not spans:
                    continue
                x0, y0, x1, y1 = ln['bbox']
                txt = ''.join(sp['text'] for sp in ln['spans']).strip()
                bold = all((sp.get('flags', 0) & 16) or 'bold' in sp.get('font', '').lower() for sp in spans)
                hit = False
                for (a, b, c, d2) in marks:
                    oy = min(y1, d2) - max(y0, b)
                    ox = min(x1, c) - max(x0, a)
                    if oy > 0.5 * (y1 - y0) and ox > 0.3 * min(x1 - x0, c - a):
                        hit = True
                        break
                boxes.append([x0, y0, x1, y1, txt])
                if OPT_START.match(txt):
                    optn += 1
                    if bold or hit:
                        flagged.append(len(boxes) - 1)
        if optn and 0 < len(flagged) <= 0.4 * optn:
            for k in flagged:
                boxes[k][4] += ' *'
        return order_boxes([tuple(b) for b in boxes], page.rect.width), 'text'
    longest = max(page.rect.width, page.rect.height, 1)
    zoom = min(2.6, 2000.0 / longest)
    pix = page.get_pixmap(matrix=pymupdf.Matrix(zoom, zoom), alpha=False)
    boxes = ocr_boxes(pix.tobytes('png'))
    return order_boxes(boxes, pix.width), 'ocr'


APP_COUNTER = re.compile(r'^\s*(\d{1,4})\s*out\s*of\s*(\d{1,4})\s*$', re.I)
APP_NOISE = re.compile(r'^(prev|next|explanation|related\s*notes|respond\s*statistic)$', re.I)


def _marker(pix, x0, y0, x1, y1):
    """colour of the round mark left of an option: 'green' (the right answer), 'red' (a wrong pick) or ''."""
    x0, x1 = max(0, int(x0)), min(pix.width, int(x1))
    y0, y1 = max(0, int(y0)), min(pix.height, int(y1))
    if x1 - x0 < 4 or y1 - y0 < 4:
        return ''
    n, data, stride = pix.n, pix.samples, pix.stride
    green = red = 0
    for y in range(y0, y1, 2):
        row = y * stride
        for x in range(x0, x1, 2):
            r, g, b = data[row + x * n], data[row + x * n + 1], data[row + x * n + 2]
            if g > 105 and r < 90 and b < 90 and g - r > 50:
                green += 1
            elif r > 190 and g < 95 and b < 95:
                red += 1
    need = max(6, (x1 - x0) * (y1 - y0) // 4 // 25)
    if green >= need and green > red:
        return 'green'
    if red >= need:
        return 'red'
    return ''


def quiz_app_lines(pix, boxes):
    """A phone screenshot of a quiz app: one question, options without letters, the right one marked
    with a green tick. -> lines written the usual way ("7. question", "A. ...", "Answer: B"), or None."""
    w = pix.width
    counter = None
    for b in boxes:
        m = APP_COUNTER.match(b[4])
        if m:
            counter = (b, int(m.group(1)))
    if not counter:
        return None
    bottom = counter[0][1]
    top = 0
    for b in boxes:
        t = b[4].strip()
        if b[1] < bottom and (re.match(r'^\d{1,2}/\d{1,2}/\d{4}$', t) or set(t) <= set('\u2605\u2606*') and len(t) >= 3):
            top = max(top, b[3])
        if b[1] < bottom and re.match(r'^(explanation|related\s*notes)$', t, re.I):
            bottom = min(bottom, b[1])
    if not top:
        return None
    body = sorted((b for b in boxes if b[1] >= top - 2 and b[3] <= bottom + 2 and not APP_NOISE.match(b[4].strip())),
                  key=lambda b: (b[1], b[0]))
    stem, opts = [], []
    for b in body:
        if b[0] > 0.055 * w and b[2] - b[0] < 0.92 * w:
            opts.append(b)
        elif not opts:
            stem.append(b)
    if not stem or len(opts) < 2:
        return None
    lines = ['%d. %s' % (counter[1], ' '.join(b[4].strip() for b in stem))]
    key = ''
    for letter, b in zip('ABCDE', opts):
        lines.append('%s. %s' % (letter, b[4].strip()))
        pad = (b[3] - b[1]) * 0.25
        if _marker(pix, 0.02 * w, b[1] - pad, b[0] - 2, b[3] + pad) == 'green':
            key = key or letter
    if key:
        lines.append('Answer: ' + key)
    if len(opts) < 4:
        lines.append('[the screenshot shows only %d of the options]' % len(opts))
    return lines


def image_lines(path):
    import pymupdf
    pix = pymupdf.Pixmap(path)
    if pix.alpha or pix.n > 3:
        pix = pymupdf.Pixmap(pymupdf.csRGB, pix)
    longest = max(pix.width, pix.height)
    s = 1.0
    if longest > 2400:                       # big phone photos: shrink, reading stays accurate and is much faster
        s = 2400.0 / longest
    elif longest < 1000:                     # small screenshots: enlarge, or the reader runs words together
        s = 2.0
    if s != 1.0:
        doc = pymupdf.open()
        pg = doc.new_page(width=pix.width, height=pix.height)
        pg.insert_image(pg.rect, pixmap=pix)
        pix = pg.get_pixmap(matrix=pymupdf.Matrix(s, s), alpha=False)
    boxes = ocr_boxes(pix.tobytes('png'))
    try:
        app = quiz_app_lines(pix, boxes)
    except Exception:
        app = None
    return app or order_boxes(boxes, pix.width)


def pptx_pages(path):
    from pptx import Presentation
    from pptx.util import Emu
    prs = Presentation(path)
    pages = []

    def walk(shapes, acc):
        for sh in shapes:
            if sh.shape_type == 6 and hasattr(sh, 'shapes'):
                walk(sh.shapes, acc)
                continue
            if getattr(sh, 'has_table', False) and sh.has_table:
                for row in sh.table.rows:
                    acc.append((sh.top or 0, sh.left or 0, '  '.join(c.text.strip() for c in row.cells)))
                continue
            if not getattr(sh, 'has_text_frame', False) or not sh.has_text_frame:
                continue
            k = 0
            for para in sh.text_frame.paragraphs:
                t = ''.join(r.text for r in para.runs).strip()
                if t:
                    acc.append(((sh.top or 0) + k, sh.left or 0, t))
                    k += 1
    for slide in prs.slides:
        acc = []
        walk(slide.shapes, acc)
        acc.sort(key=lambda a: (a[0], a[1]))
        lines = [a[2] for a in acc]
        if sum(len(l) for l in lines) < 60:             # a slide that is a picture of the question
            pics = [sh for sh in slide.shapes if sh.shape_type == 13 and (sh.width or 0) > 1500000]
            pics.sort(key=lambda sh: -(sh.width or 0) * (sh.height or 0))
            for sh in pics[:2]:
                try:
                    lines += blob_lines(sh.image.blob)
                except Exception:
                    pass
        pages.append(lines)
    return pages


def blob_lines(blob):
    import pymupdf
    pix = pymupdf.Pixmap(blob)
    if pix.width < 250 or pix.height < 80:
        return []
    if pix.alpha or pix.n > 3:
        pix = pymupdf.Pixmap(pymupdf.csRGB, pix)
    return order_boxes(ocr_boxes(pix.tobytes('png')), pix.width)


def docx_pages(path):
    """One 'page' per ~60 paragraphs. A fully bold option paragraph gets a trailing * (bold = key
    in several reviewers); switched off for documents where most options are bold."""
    import docx
    d = docx.Document(path)
    paras = []
    for p in d.paragraphs:
        t = p.text.strip()
        if not t:
            continue
        runs = [r for r in p.runs if r.text.strip()]
        bold = bool(runs) and all(bool(r.bold) for r in runs)
        paras.append((t, bold))
    for tb in d.tables:
        for row in tb.rows:
            t = '  '.join(c.text.strip() for c in row.cells if c.text.strip())
            if t:
                paras.append((t, False))
    opt = [b for t, b in paras if re.match(r'^[A-Da-d]\s*[.)]', t)]
    use_bold = bool(opt) and 0 < sum(opt) <= 0.4 * len(opt)
    lines = [(t + ' *') if (use_bold and b and re.match(r'^[A-Da-d]\s*[.)]', t)) else t for t, b in paras]
    pages = [lines[i:i + 60] for i in range(0, len(lines), 60)]
    if sum(len(l) for l in lines) < 400:                # the document is mostly pictures of pages
        ids = []
        for el in d.element.iter():
            if el.tag.endswith('}blip'):
                for k, v in el.attrib.items():
                    if k.endswith('}embed') and v not in ids:
                        ids.append(v)
        for rid in ids:                                 # in the order the pictures appear in the document
            try:
                got = blob_lines(d.part.related_parts[rid].blob)
            except Exception:
                got = []
            if got:
                pages.append(got)
    return pages or [[]]


# ---------------------------------------------------------------- questions ----------

ITEM = re.compile(r'^\s*\(?([\dlIOo]{1,4})\s*[.)]\s*(?=[A-Za-z(\["\'$])(.*)$')
ITEM2 = re.compile(r'^\s*(?:PROBLEM|Problem|Prob\.|QUESTION|Question|Item|ITEM|No\.)\s*#?\s*(\d{1,4})\s*[.:)\-]?\s*(.*)$')
OPT = re.compile(r'(?<![A-Za-z0-9])(?:([A-D])\s*[.)]|([a-d])\s*\))\s*(?=\S)')
STOP = re.compile(r'^\s*(?:(solution|soln|sol\'n|answer|ans)\b\s*[:.\-]?|\[the screenshot shows)', re.I)
OPT_START = re.compile(r'^\s*(?:[A-D]\s*[.)]|[a-d]\s*\))\s*\S')
CUE = re.compile(r'\?|\b(find|determine|calculate|compute|what|which|how|solve|evaluate|estimate|is called|known as|refers to|is the)\b', re.I)
ANS = re.compile(r'\b(?:answer|ans)\s*[:.\-]?\s*\(?([A-Da-d])\)?(?![A-Za-z])', re.I)


def _num(tok):
    if not re.search(r'\d', tok):
        return None
    t = tok.translate(str.maketrans('lIOo', '1100'))
    return int(t) if t.isdigit() else None


def parse_body(text):
    """question text + options + key out of one item's text."""
    sol = ''
    lines = text.split('\n')
    for k, l in enumerate(lines):
        if k and STOP.match(l):
            sol = ' '.join(lines[k:]).strip()
            lines = lines[:k]
            break
    body = '\n'.join(lines)
    marks = [(m.start(), m.end(), (m.group(1) or m.group(2)).upper()) for m in OPT.finditer(body)]
    start = None
    for j in range(len(marks) - 1, -1, -1):
        if marks[j][2] == 'A' and {'B', 'C'} <= {m[2] for m in marks[j + 1:]}:
            start = j
            break
    if start is None and marks and marks[0][2] == 'B' and 'C' in {m[2] for m in marks[1:]}:
        # the reader dropped the dot after "A": "A 42.21%  B. 23.34%  C. ..."
        am = None
        for am in re.finditer(r'(?<![A-Za-z0-9])A[\s,.:;]*(?=[\d\-(])|(?<![A-Za-z0-9])A\s+(?=\S)', body[:marks[0][0]]):
            pass
        if am and marks[0][0] - am.end() <= 160:
            marks.insert(0, (am.start(), am.end(), 'A'))
            start = 0
    opts, key = {}, ''
    q = body
    if start is not None:
        q = body[:marks[start][0]]
        seq = marks[start:]
        for j, (s, e, L) in enumerate(seq):
            t = body[e:(seq[j + 1][0] if j + 1 < len(seq) else len(body))]
            t = re.sub(r'\s+', ' ', t).strip()
            if t.endswith('*') or t.startswith('*'):
                key = key or L
                t = t.strip('* ').strip()
            if L not in opts:
                opts[L] = t
    m = ANS.search(sol) or ANS.search(body[marks[start][0]:] if start is not None else '')
    if m:
        key = m.group(1).upper()
    q = re.sub(r'\s+', ' ', q).strip()
    return q, opts, key, re.sub(r'\s+', ' ', sol)[:500]


def split_items(pages):
    """pages: list of line lists -> [{n, p, q, A..D, key, sol}]"""
    items, cur, last = [], None, None

    def close():
        if cur:
            q, opts, key, sol = parse_body('\n'.join(cur['lines']))
            it = {'n': cur['n'], 'p': cur['p'], 'q': q}
            it.update({k: opts.get(k, '') for k in 'ABCD'} if opts else {})
            it['key'] = key
            if sol:
                it['sol'] = sol
            items.append(it)

    numbered_pages = 0
    for pi, lines in enumerate(pages, 1):
        found_here = False
        for l in lines:
            m = ITEM.match(l) or ITEM2.match(l)
            n = _num(m.group(1)) if m else None
            ok = n is not None and (last is None or n == 1 or 1 <= n - last <= 5)
            if ok and last is None and n > 400:
                ok = False
            if ok:
                close()
                cur = {'n': n, 'p': pi, 'lines': [m.group(2)]}
                last = n
                found_here = True
            elif cur:
                cur['lines'].append(l)
        numbered_pages += found_here
    close()
    cur = None
    # no numbering at all (slide decks with one question per slide): one item per page that has options
    if len(items) < max(3, 0.15 * len(pages)):
        alt = []
        for pi, lines in enumerate(pages, 1):
            q, opts, key, sol = parse_body('\n'.join(lines))
            if len(opts) >= 3 and len(q) >= 12:
                it = {'n': pi, 'p': pi, 'q': q}
                it.update({k: opts.get(k, '') for k in 'ABCD'})
                it['key'] = key
                if sol:
                    it['sol'] = sol
                alt.append(it)
        if len(alt) > len(items):
            items = alt
    good = []
    for it in items:
        if len(it['q']) < 12 or not re.search(r'[A-Za-z]{3}', it['q']):
            continue
        opts = [it.get(k, '') for k in 'ABCD']
        has_opts = sum(1 for o in opts if o) >= 3
        if has_opts and max(len(o) for o in opts) > 260:      # "options" that are paragraphs: not a question
            if not CUE.search(it['q']):
                continue
            for k in 'ABCD':
                it.pop(k, None)
            has_opts = False
        if has_opts or CUE.search(it['q']):
            good.append(it)
    if len(good) < 0.3 * len(items):                          # a numbered formula sheet or lesson, not a question set
        good = [it for it in good if sum(1 for k in 'ABCD' if it.get(k)) >= 3]
    return good


# ---------------------------------------------------------------- already in the bank? ----------

STOPW = set('the and for with that this what which from are was were has have had its not but into than then when '
            'where will shall would should can could may must been being their there these those such each per '
            'following find determine calculate compute given using used use one two is of in to a an at by on or '
            'as be it if'.split())


def words_of(s):
    return {w for w in re.findall(r'[a-z]{3,}', (s or '').lower()) if w not in STOPW}


def nums_of(s):
    out = set()
    for t in re.findall(r'\d[\d,]*\.?\d*', s or ''):
        t = t.replace(',', '').rstrip('.')
        try:
            out.add(('%.6g' % float(t)))
        except ValueError:
            pass
    return out


def norm_ans(s):
    return re.sub(r'[^a-z0-9.]+', '', (s or '').lower())


def same_answer(a, b):
    na, nb = norm_ans(a), norm_ans(b)
    if not na or not nb:
        return None
    if na == nb or (len(na) > 3 and na in nb) or (len(nb) > 3 and nb in na):
        return True
    fa, fb = re.findall(r'-?\d+\.?\d*', a.replace(',', '')), re.findall(r'-?\d+\.?\d*', b.replace(',', ''))
    if fa and fb:
        try:
            x, y = float(fa[0]), float(fb[0])
            return abs(x - y) <= 0.005 * max(abs(x), abs(y), 1e-9)
        except ValueError:
            return False
    return False


class Bank:
    def __init__(self, path):
        import openpyxl
        wb = openpyxl.load_workbook(path, read_only=True, data_only=True)
        ws = wb['Questions'] if 'Questions' in wb.sheetnames else wb[wb.sheetnames[0]]
        rows = ws.iter_rows(values_only=True)
        hdr = [str(h or '').strip() for h in next(rows)]
        ix = {h: i for i, h in enumerate(hdr)}
        self.cards, self.index, self.sources = [], {}, []
        for r in rows:
            q = r[ix['Question']] if 'Question' in ix else None
            if not q:
                continue
            ans = str(r[ix['Answer text']] or '') if 'Answer text' in ix else ''
            letters = str(r[ix['Answer']] or '') if 'Answer' in ix else ''
            alts = [ans] + [str(r[ix[L]] or '') for L in re.findall(r'[A-D]', letters) if L in ix]
            self.add(str(r[ix['CardID']]), str(q), [a for a in alts if a])
            self.sources.append(str(r[ix['Source']] or '').lower() if 'Source' in ix else '')
        wb.close()

    def add(self, cid, q, answers):
        w = words_of(q)
        i = len(self.cards)
        self.cards.append((cid, w, nums_of(q), answers))
        for t in w:
            self.index.setdefault(t, []).append(i)

    def match(self, q):
        """-> (card index, jaccard) of the closest bank question, or (None, 0)."""
        w = words_of(q)
        if len(w) < 2:
            return None, 0.0
        cap = max(50, len(self.cards) // 8)
        hits = {}
        for t in w:
            post = self.index.get(t)
            if post and len(post) <= cap:
                for i in post:
                    hits[i] = hits.get(i, 0) + 1
        best, bj = None, 0.0
        for i, c in sorted(hits.items(), key=lambda kv: -kv[1])[:40]:
            cw = self.cards[i][1]
            j = len(w & cw) / len(w | cw)
            if j > bj:
                best, bj = i, j
        return best, bj


def classify(items, bank):
    """-> (new_items, n_in_bank, disagreements, n_repeats_inside_file)"""
    new, in_bank, disagree, repeats = [], 0, [], 0
    seen = {}
    for it in items:
        sig = (frozenset(words_of(it['q'])), frozenset(nums_of(it['q'])))
        if sig in seen:
            repeats += 1
            continue
        seen[sig] = 1
        i, j = bank.match(it['q'])
        mine = it.get(it.get('key') or '', '') if it.get('key') else ''
        if i is not None and j >= 0.45:
            cid, _, cn, answers = bank.cards[i]
            qn = nums_of(it['q'])
            # identical numbers; or the reader ran the options into the question (bank numbers all present);
            # or a single digit misread on an otherwise near-identical question
            same_nums = cn == qn or (j >= 0.6 and bool(cn) and cn <= qn) or (j >= 0.7 and len(cn) >= 4 and len(cn ^ qn) <= 1)
            if same_nums:
                agree = None
                if mine:
                    res = [same_answer(mine, a) for a in answers]
                    agree = True if any(r for r in res) else (False if any(r is False for r in res) else None)
                if agree is False and j >= 0.6:
                    disagree.append({'card': cid, 'bank': answers[0] if answers else '', 'file': mine,
                                     'n': it['n'], 'p': it['p']})
                in_bank += 1
                continue
            it['like'] = cid          # same wording, different numbers: a new card, solved the same way
        elif i is not None and j >= 0.3:
            it['near'] = bank.cards[i][0]
        new.append(it)
    return new, in_bank, disagree, repeats


# ---------------------------------------------------------------- driver ----------

def load_config():
    cfg = dict(DEFAULT_CONFIG)
    if os.path.exists(CONFIG):
        try:
            with open(CONFIG, encoding='utf-8') as f:
                cfg.update(json.load(f))
        except Exception as e:
            log('intake-config.json could not be read (%s); using the defaults.' % e)
    else:
        with open(CONFIG, 'w', encoding='utf-8') as f:
            json.dump(DEFAULT_CONFIG, f, indent=2)
    return cfg


def find_files(cfg):
    skip = {s.lower() for s in cfg['skip_folders']}
    out = []
    for root in cfg['folders']:
        if not os.path.isdir(root):
            log('Folder not found, skipped: ' + root)
            continue
        for dp, dn, fn in os.walk(root):
            dn[:] = sorted(d for d in dn if d.lower() not in skip and not d.startswith('~'))
            for f in sorted(fn):
                if f.startswith('~$'):
                    continue
                out.append((root, os.path.join(dp, f)))
    return out


def safe_name(root, path):
    rel = os.path.relpath(path, root)
    s = re.sub(r'[\\/]+', ' -- ', rel)
    s = re.sub(r'[^A-Za-z0-9 ._()\-&,+]', '_', s)
    return s[-150:]


def file_id(path):
    st = os.stat(path)
    return hashlib.md5(('%s|%d|%d' % (path.lower(), st.st_size, int(st.st_mtime))).encode('utf-8')).hexdigest()[:16]


def read_file(path, cache_path, deadline, max_pages):
    """Read pages into the cache until done or out of time. -> (cache dict, finished?)"""
    ext = os.path.splitext(path)[1].lower()
    cache = {'pages': {}, 'total': None, 'ocr': 0}
    if os.path.exists(cache_path):
        try:
            with open(cache_path, encoding='utf-8') as f:
                cache = json.load(f)
        except Exception:
            pass

    def save():
        tmp = cache_path + '.tmp'
        with open(tmp, 'w', encoding='utf-8') as f:
            json.dump(cache, f, ensure_ascii=False)
        os.replace(tmp, cache_path)

    if ext == '.pdf':
        import pymupdf
        doc = pymupdf.open(path)
        cache['total'] = min(len(doc), max_pages)
        fresh = 0
        for i in range(cache['total']):
            if str(i) in cache['pages']:
                continue
            if time.time() > deadline:
                save()
                return cache, False
            try:
                lines, how = pdf_page_lines(doc, i)
            except Exception as e:
                lines, how = ['[page could not be read: %s]' % e], 'text'
            cache['pages'][str(i)] = lines
            cache['ocr'] += (how == 'ocr')
            fresh += 1
            if fresh % 10 == 0:
                save()
                log('      %s  pages of this file' % bar(len(cache['pages']), cache['total']))
        doc.close()
    elif ext in IMG_EXT:
        cache['total'] = 1
        if cache.get('v') != IMG_VERSION:
            cache['pages'] = {}
        cache['v'] = IMG_VERSION
        if '0' not in cache['pages']:
            if time.time() > deadline:
                return cache, False
            cache['pages']['0'] = image_lines(path)
            cache['ocr'] = 1
    elif ext == '.pptx':
        pages = pptx_pages(path)
        cache['total'] = len(pages)
        cache['pages'] = {str(i): p for i, p in enumerate(pages)}
    elif ext == '.docx':
        pages = docx_pages(path)
        cache['total'] = len(pages)
        cache['pages'] = {str(i): p for i, p in enumerate(pages)}
    save()
    return cache, True


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--minutes', type=float, default=0)
    ap.add_argument('--file', default='')
    ap.add_argument('--redo', action='store_true')
    ap.add_argument('--window', action='store_true', help='started by hand: keep saying what is happening')
    ap.add_argument('--bank', default=os.path.join(QBANK, 'MASTER Question Bank.xlsx'))
    ap.add_argument('--folder', action='append', default=[])
    a = ap.parse_args()
    try:
        sys.stdout.reconfigure(encoding='utf-8', errors='replace')
    except Exception:
        pass

    cfg = load_config()
    if a.folder:
        cfg['folders'] = a.folder
    files = find_files(cfg)
    if a.file:
        files = [f for f in files if a.file.lower() in f[1].lower()]
    if not cfg['folders']:
        return 0
    out = os.path.join(cfg['folders'][0], '_READ')
    for d in ('cache', 'text', 'new'):
        os.makedirs(os.path.join(out, d), exist_ok=True)
    state_path = os.path.join(out, 'state.json')
    state = {}
    if os.path.exists(state_path) and not a.redo:
        try:
            with open(state_path, encoding='utf-8') as f:
                state = json.load(f)
        except Exception:
            state = {}

    # files that were moved out of the folder or deleted: forget them, and drop their "new questions" lists
    here = set(p for r, p in files)
    for p in [p for p in state if p not in here]:
        s = state.pop(p)
        try:
            if isinstance(s, dict) and s.get('name'):
                os.remove(os.path.join(out, 'new', s['name'] + '.new.json'))
        except OSError:
            pass

    readable = [(r, p) for r, p in files if os.path.splitext(p)[1].lower() in READ_EXT]
    bank_stamp = '%d' % int(os.stat(a.bank).st_mtime) if os.path.exists(a.bank) else ''
    todo = [(r, p) for r, p in readable
            if state.get(p, {}).get('id') != file_id(p) or not state[p].get('done')
            or (os.path.splitext(p)[1].lower() in IMG_EXT and not state[p].get('found')
                and state[p].get('v') != IMG_VERSION and not state[p].get('error'))]
    stale = [(r, p) for r, p in readable if (r, p) not in todo and state[p].get('bank') != bank_stamp]
    if not todo and not stale:
        log('Reading program: nothing new to read (%d files already read).' % len(readable))
        with open(state_path, 'w', encoding='utf-8') as f:
            json.dump(state, f, ensure_ascii=False, indent=0)
        write_status(out, state, files)
        return 0
    turn = take_turn(out, a.window)
    if turn is None:
        return 0
    if a.window and os.path.exists(state_path) and not a.redo:        # another run may have read more meanwhile
        try:
            with open(state_path, encoding='utf-8') as f:
                state = json.load(f)
        except Exception:
            pass
        todo = [(r, p) for r, p in readable
                if state.get(p, {}).get('id') != file_id(p) or not state[p].get('done')
                or (os.path.splitext(p)[1].lower() in IMG_EXT and not state[p].get('found')
                    and state[p].get('v') != IMG_VERSION and not state[p].get('error'))]
        stale = [(r, p) for r, p in readable if (r, p) not in todo and state[p].get('bank') != bank_stamp]
    _PROGRESS['file'] = os.path.join(out, 'progress.log')
    try:
        open(_PROGRESS['file'], 'w').close()
    except Exception:
        pass
    work = todo + stale
    log('Reading program: %d files in the folder, %d already read.' % (len(readable), len(readable) - len(todo)))
    log('  to read now: %d.  to compare again with the bank (it changed): %d.' % (len(todo), len(stale)))
    if a.minutes:
        log('  this run stops after %d minutes and carries on next time.' % a.minutes)
    if a.window:
        start_heartbeat()
    _PROGRESS['doing'] = 'getting the reading libraries ready'
    if not ensure_libs():
        return 0
    if not a.window:
        low_priority()
    deadline = time.time() + a.minutes * 60 if a.minutes else float('inf')
    bank = Bank(a.bank) if os.path.exists(a.bank) else None
    if bank is None:
        log('MASTER Question Bank.xlsx not found at ' + a.bank)
        return 0

    _PROGRESS['doing'] = 'opening the question bank'
    for k, (root, path) in enumerate(work, 1):
        if time.time() > deadline:
            log('Time is up for this run: %s files done. The rest waits for the next run.' % bar(k - 1, len(work)))
            break
        fid = file_id(path)
        name = safe_name(root, path)
        _PROGRESS['doing'] = os.path.basename(path)
        _PROGRESS['start'] = time.time()
        log('%s  %s' % (bar(k, len(work)), os.path.relpath(path, root)))
        # A file that hangs the reader would stop every later run at the same place. Each start on a
        # file is counted in state.json before reading; a run that ends normally clears the count.
        # A file whose earlier runs were all cut off (stopped from outside) twice is set aside.
        prev = state.get(path, {}) if state.get(path, {}).get('id') == fid else {}
        tries = prev.get('started', 0) + 1
        if tries > 2 and not prev.get('done'):
            state[path] = {'id': fid, 'done': True, 'name': name, 'bank': bank_stamp,
                           'error': 'set aside: the reader hung on this file twice; read it by hand if needed'}
            log('      set aside: the reader hung on this file in two earlier runs.')
            with open(state_path, 'w', encoding='utf-8') as f:
                json.dump(state, f, ensure_ascii=False, indent=0)
            continue
        state[path] = dict(prev, id=fid, done=False, name=name, started=tries)
        with open(state_path, 'w', encoding='utf-8') as f:
            json.dump(state, f, ensure_ascii=False, indent=0)
        cache_path = os.path.join(out, 'cache', fid + '.json')
        try:
            cache, finished = read_file(path, cache_path, deadline, cfg['max_pages_per_file'])
        except Exception as e:
            state[path] = {'id': fid, 'done': True, 'name': name, 'error': str(e)[:200], 'bank': bank_stamp}
            log('Could not read %s: %s' % (name, e))
            continue
        got = len(cache['pages'])
        if not finished:
            state[path] = {'id': fid, 'done': False, 'name': name, 'pages': cache.get('total') or 0, 'read': got}
            log('      %d of %s pages read so far; carries on next run.' % (got, cache.get('total')))
            break
        pages = [cache['pages'][str(i)] for i in range(cache['total'] or 0) if str(i) in cache['pages']]
        with open(os.path.join(out, 'text', name + '.txt'), 'w', encoding='utf-8') as f:
            for i, lines in enumerate(pages, 1):
                f.write('\n===== page %d =====\n' % i + '\n'.join(lines) + '\n')
        items = split_items(pages)
        new, in_bank, disagree, repeats = classify(items, bank)
        base = os.path.basename(path).lower()
        cited = sum(1 for src in bank.sources if base in src) if len(base) >= 8 else 0
        if cited >= 5:                                  # this very file was extracted before: nothing in it is new
            in_bank, new = len(items), []
        new_path = os.path.join(out, 'new', name + '.new.json')
        if new or disagree:
            with open(new_path, 'w', encoding='utf-8') as f:
                json.dump({'file': os.path.relpath(path, root), 'questions_found': len(items),
                           'already_in_bank': in_bank, 'new': new, 'bank_disagreements': disagree},
                          f, ensure_ascii=False, indent=0)
        elif os.path.exists(new_path):
            os.remove(new_path)
        nokey = sum(1 for it in new if not it.get('key'))
        state[path] = {'id': fid, 'done': True, 'name': name, 'pages': len(pages), 'ocr': cache.get('ocr', 0),
                       'found': len(items), 'in_bank': in_bank, 'new': len(new), 'repeats': repeats,
                       'nokey': nokey, 'disagree': len(disagree), 'bank': bank_stamp, 'cited': cited,
                       'chars': sum(len(l) for p in pages for l in p), 'v': IMG_VERSION}
        log('      %d pages, %d questions, %d already in the bank, %d new.' % (len(pages), len(items), in_bank, len(new)))
        with open(state_path, 'w', encoding='utf-8') as f:
            json.dump(state, f, ensure_ascii=False, indent=0)

    with open(state_path, 'w', encoding='utf-8') as f:
        json.dump(state, f, ensure_ascii=False, indent=0)
    write_status(out, state, files)
    _PROGRESS['doing'] = ''
    left = sum(1 for r, p in readable if not state.get(p, {}).get('done'))
    tot_new = sum(s.get('new', 0) for s in state.values() if isinstance(s, dict))
    log('Reading finished for now. Files still waiting: %d. New questions found so far: %d.' % (left, tot_new))
    log('The full list is in ' + os.path.join(out, 'STATUS.md'))
    return 0


def write_status(out, state, files):
    rows, waiting, other, lessons = [], [], [], []
    tot = {'found': 0, 'in_bank': 0, 'new': 0}
    for root, p in files:
        ext = os.path.splitext(p)[1].lower()
        rel = os.path.relpath(p, root)
        if ext not in READ_EXT:
            other.append(rel)
            continue
        s = state.get(p)
        if not s or not s.get('done'):
            waiting.append(rel + (' (%d of %d pages read)' % (s['read'], s['pages']) if s and s.get('pages') else ''))
        elif s.get('error'):
            other.append(rel + ' (could not be opened: %s)' % s['error'])
        elif not s.get('found'):
            lessons.append('%s (%d pages%s)' % (rel, s.get('pages', 0),
                           '; almost no text could be read' if s.get('chars', 0) < 40 * max(1, s.get('pages', 1)) else ''))
        else:
            for k in tot:
                tot[k] += s.get(k, 0)
            rows.append('| %s | %d | %d | %d | %d | %d | %d |' % (
                rel.replace('|', '/') + (' (extracted before: %d bank cards come from it)' % s['cited'] if s.get('cited', 0) >= 5 else ''), s.get('pages', 0), s.get('found', 0), s.get('in_bank', 0), s.get('new', 0),
                s.get('nokey', 0), s.get('disagree', 0)))
    L = ['# What the reading program has read', '',
         'Updated %s. This file is rewritten on every run.' % time.strftime('%Y-%m-%d %H:%M'), '',
         'Questions found: %d. Already in the bank: %d. New, waiting to be checked: %d.' % (tot['found'], tot['in_bank'], tot['new']), '',
         '## Files with questions', '',
         '| File | Pages | Questions found | Already in the bank | New | New ones with no answer marked | Bank cards this file disagrees with |',
         '|---|---|---|---|---|---|---|'] + (rows or ['| (none yet) | | | | | | |'])
    if waiting:
        L += ['', '## Still to be read (the program carries on by itself)', ''] + ['- ' + w for w in waiting]
    if lessons:
        L += ['', '## Read, but no questions found (lessons, handouts, solutions)', '',
              'Their text is in the `text` folder, ready for reading packs.', ''] + ['- ' + w for w in lessons]
    if other:
        L += ['', '## Not read (videos, old .doc/.ppt files, spreadsheets, or files that would not open)', ''] + ['- ' + w for w in other]
    with open(os.path.join(out, 'STATUS.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(L) + '\n')


if __name__ == '__main__':
    try:
        sys.exit(main())
    except Exception as e:           # never break the sync that started this
        import traceback
        traceback.print_exc()
        sys.exit(0)
