#!/usr/bin/env python3
"""Render source pages as pictures, to read a doubtful item by eye.

usage:
  python look.py <file.pdf> 12            page 12  -> <work>\\look\\<name>-p12.png
  python look.py <file.pdf> 12-14 --dpi 110
  python look.py <file.pdf> 12 --work <folder>

Pictures (png/jpg) need no rendering: open them directly. Uses PyMuPDF, which the
reading program installs. 100-120 dpi is enough to read a letter-size page; use a
higher dpi only for small print.
"""
import argparse, os, sys


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('file')
    ap.add_argument('pages')
    ap.add_argument('--dpi', type=int, default=110)
    ap.add_argument('--work', default='.')
    a = ap.parse_args()
    try:
        import fitz
    except ImportError:
        sys.exit('PyMuPDF missing: py -m pip install --user pymupdf')
    lo, _, hi = a.pages.partition('-')
    lo, hi = int(lo), int(hi or lo)
    out = os.path.join(a.work, 'look')
    os.makedirs(out, exist_ok=True)
    doc = fitz.open(a.file)
    base = os.path.splitext(os.path.basename(a.file))[0][:40]
    for p in range(lo, min(hi, doc.page_count) + 1):
        path = os.path.join(out, '%s-p%d.png' % (base, p))
        doc[p - 1].get_pixmap(dpi=a.dpi).save(path)
        print(path)


if __name__ == '__main__':
    main()
