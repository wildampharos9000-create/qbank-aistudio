#!/usr/bin/env python3
"""
qbank_sweep_pdf.py - source sweep for the IBONG TIRIRIT PDFs.

These pages are TWO-COLUMN INTERLEAVED. Plain pdftotext interleaves the columns and
destroys the pairing, so we run `pdftotext -layout` and split each physical line at the
column gutter, reading the left column of the whole page before the right.

Within a column an item is a bulleted stem followed, after a blank line, by its ANSWER.
The answer belongs to the item ABOVE it, never below.

  --pdf <path> --name "<Source-column name>" [--apply] [--pages 2-30]
"""
import subprocess, re, sys, os, argparse, collections, unicodedata, statistics

BULLET = ''   # the private-use bullet these decks use

def norm(s):
    s = unicodedata.normalize('NFKD', '' if s is None else str(s))
    return re.sub(r'\s+', ' ', re.sub(r'[^a-z0-9]+', ' ', s.lower())).strip()

def page_text(pdf, page):
    return subprocess.run(['pdftotext','-layout','-f',str(page),'-l',str(page),pdf,'-'],
                          capture_output=True, text=True).stdout

def find_gutter(lines):
    """The gutter is the column offset that is blank on nearly every non-empty line."""
    width = max((len(l) for l in lines), default=0)
    if width < 60: return None
    blank = []
    for c in range(35, min(width, 120)):
        n = sum(1 for l in lines if len(l) <= c or l[c] == ' ')
        blank.append((n, c))
    full = [c for n, c in blank if n == len([l for l in lines])]
    if not full: return None
    # take the middle of the widest run of always-blank columns
    runs, cur = [], [full[0]]
    for c in full[1:]:
        if c == cur[-1] + 1: cur.append(c)
        else: runs.append(cur); cur = [c]
    runs.append(cur)
    best = max(runs, key=len)
    return best[len(best)//2] if len(best) >= 2 else None

def column_blocks(col_lines):
    """One column -> ordered [(is_stem, text)] blocks."""
    text = '\n'.join(col_lines)
    out = []
    for b in re.split(r'\n\s*\n', text):
        if not b.strip(): continue
        one = re.sub(r'\s+', ' ', b.replace(BULLET, ' ')).strip()
        # drop running heads / page footers like "7|Page"
        # footers appear as "7|Page" and as spaced-out "11 | P a g e"
        if re.fullmatch(r'\d+\s*\|\s*P\s*a\s*g\s*e', one, re.I): continue
        if one: out.append((BULLET in b, one))
    return out

def page_blocks(pdf, page):
    lines = page_text(pdf, page).split('\n')
    g = find_gutter(lines)
    if g is None:
        return column_blocks(lines)
    # left column of the WHOLE page is read before the right column
    return column_blocks([l[:g] for l in lines]) + column_blocks([l[g:] for l in lines])

def parse_pdf(pdf, pages):
    """Pair stems with answers across the whole run, so an answer that lands at the top
    of the next column or the next page still attaches to the stem it belongs to."""
    out = {p: [] for p in pages}
    pending = None          # (page, stem) awaiting its answer
    for p in pages:
        try: blocks = page_blocks(pdf, p)
        except Exception: blocks = []
        for is_stem, text in blocks:
            if is_stem:
                if pending: out[pending[0]].append((pending[1], None))
                pending = (p, text)
            elif pending:
                out[pending[0]].append((pending[1], text)); pending = None
    if pending: out[pending[0]].append((pending[1], None))
    return out

if __name__ == '__main__':
    ap = argparse.ArgumentParser()
    ap.add_argument('--pdf', required=True); ap.add_argument('--pages', default='1-40')
    a = ap.parse_args()
    lo, hi = (int(x) for x in a.pages.split('-'))
    d = parse_pdf(a.pdf, range(lo, hi+1))
    tot = sum(len(v) for v in d.values())
    paired = sum(1 for v in d.values() for s, ans in v if ans)
    print(f'pages {lo}-{hi}: {tot} items, {paired} with an answer attached\n')
    for p in list(d)[:2]:
        print(f'--- page {p} ({len(d[p])} items)')
        for s, ans in d[p][:6]:
            print(f'   Q: {s[:78]}')
            print(f'   A: {ans}')
