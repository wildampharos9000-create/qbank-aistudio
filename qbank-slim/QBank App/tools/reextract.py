"""Propose a verbatim re-extraction for a card whose stem or options were lost.

Reads the card's own source page COLUMN-AWARE (see coltext.py), splits the page into the
items the reviewer actually printed, and finds the item whose text best matches what the
card still holds. Emits a proposal for review. It never writes to the workbook and it never
composes text: every character it proposes comes from the source page.

Item boundaries: these reviewers mark each item with a bullet glyph (U+F0B7 in the IBONG
TIRIRIT set). Where no bullet exists the numbered-item pattern is used instead.
"""
import re
import sys
import difflib

sys.path.insert(0, __file__.rsplit('/', 1)[0])
from coltext import page_columns  # noqa: E402

BULLET = ''


def norm(s):
    s = re.sub(r'[^a-z0-9 ]+', ' ', (s or '').lower())
    return re.sub(r'\s+', ' ', s).strip()


ANSWER_LINE = re.compile(r'(?im)^\s*(answer|ans|sagot)\s*[:.\-]\s*.*$')


def split_items(col):
    """Split one column into the items the reviewer actually printed.

    Three layouts appear in this set and the page tells you which it is:
      1. bulleted  - each item opens with U+F0B7 (the IBONG TIRIRIT PIPE 8 style)
      2. keyed     - each item CLOSES with an 'Answer: X' line (the MDSP style)
      3. numbered  - each item opens with '12.' or '12)'
    Trying them in that order matters: a keyed page may also carry stray numbers.
    """
    if BULLET in col:
        return [p.strip() for p in col.split(BULLET) if p.strip()]
    # A densely numbered page is numbered first and keyed second: several items share one
    # 'Ans.' line, so splitting on answers there would glue five questions together.
    numbered = re.findall(r'(?m)^\s*\d{1,4}\s*[.)]\s*\S', col)
    if len(numbered) >= 3 and len(numbered) > len(ANSWER_LINE.findall(col)):
        parts = re.split(r'\n(?=\s*\d{1,4}\s*[.)]\s*\S)', col)
        return [p.strip() for p in parts if p.strip()]
    if len(ANSWER_LINE.findall(col)) >= 2:
        out, buf = [], []
        for line in col.split('\n'):
            buf.append(line)
            if ANSWER_LINE.match(line):
                out.append('\n'.join(buf).strip())
                buf = []
        if buf and ''.join(buf).strip():
            out.append('\n'.join(buf).strip())
        return [p for p in out if p]
    parts = re.split(r'\n(?=\d{1,4}[.)]\s)', col)
    return [p.strip() for p in parts if p.strip()]


_TAIL = re.compile(r'(?i)^\s*(?:[a-d][.)]\s|ans(?:wer)?\s*[:.]|\d+(?:\.\d+)?\s*[a-zA-Z/°⁰]*\s*$)')


def page_items(path, page):
    """Printed items of a page, columns kept apart and column-break fragments rejoined.

    An item whose options start at the foot of the left column and whose answer sits at the
    head of the right column would otherwise arrive as two pieces. A piece that opens with
    an option letter, an 'Ans.' line or a bare value is not a stem, so it belongs to the
    item before it.
    """
    left, right = page_columns(path, page)
    out = []
    for col in (left, right):
        for it in split_items(col):
            if not it.strip() or not FOOTER.sub('', it).strip():
                continue
            if out and _TAIL.match(it.split('\n', 1)[0]):
                out[-1] = out[-1] + '\n' + it
            else:
                out.append(it)
    return out


FOOTER = re.compile(r'(?m)^\s*\d+\s*\|\s*P\s*age\s*$')


def doc_items(path, pages=None):
    """Every printed item in the document, with page-break splits rejoined.

    These reviewers stamp a 'n|P age' footer at the foot of every page. An item that runs
    over the break therefore ENDS with that footer, and its remainder opens the next page.
    The footer is the signal - not a guess about the wording - so the merge is exact.

    Returns [(page, text)] with footers removed.
    """
    import pdfplumber
    with pdfplumber.open(path) as pdf:
        n = len(pdf.pages)
    flat = []
    for p in (pages or range(1, n + 1)):
        for it in page_items(path, p):
            flat.append((p, it))
    # The footer sits at the foot of the LEFT column, so the item carrying it is not
    # necessarily the page's last. Merge on the footer itself, wherever it falls.
    out, carry = [], None
    for p, it in flat:
        if carry is not None:
            out.append((carry[0], FOOTER.sub('', carry[1] + '\n' + it).strip()))
            carry = None
            continue
        if FOOTER.search(it) and FOOTER.sub('', it).strip():
            carry = (p, it)
        else:
            out.append((p, FOOTER.sub('', it).strip()))
    if carry is not None:
        out.append((carry[0], FOOTER.sub('', carry[1]).strip()))
    return [(p, t) for p, t in out if t]


def best_item(path, page, stem, window=1):
    """Best-matching printed item for `stem`, searching page and its neighbours."""
    target = norm(stem)
    best = (0.0, None, None)
    for p in range(max(1, page - window), page + window + 1):
        try:
            items = page_items(path, p)
        except (IndexError, Exception):
            continue
        for it in items:
            score = difflib.SequenceMatcher(None, target, norm(it)[:max(60, len(target))]).ratio()
            # also try matching against the item's opening only
            score = max(score, difflib.SequenceMatcher(
                None, target[:80], norm(it)[:80]).ratio())
            if score > best[0]:
                best = (score, it, p)
    return best


def parse_item(item):
    """Split a printed item into (stem, answer) for the direct-answer reviewers.

    The reviewers print the stem over several wrapped lines and the answer on the line(s)
    after it. There is no marker, so the split is a judgement — this returns the raw lines
    and lets the caller decide. Nothing is invented.
    """
    lines = [l.strip() for l in item.split('\n') if l.strip()]
    return lines


if __name__ == '__main__':
    path, page, stem = sys.argv[1], int(sys.argv[2]), sys.argv[3]
    score, item, p = best_item(path, page, stem)
    print('score %.2f  page %s' % (score, p))
    print(item)
