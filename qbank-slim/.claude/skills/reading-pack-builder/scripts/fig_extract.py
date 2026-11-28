#!/usr/bin/env python3
"""Find and pull diagrams out of a lesson PDF (slide deck or handout). Needs PyMuPDF (fitz).

usage:
  fig_extract.py survey DECK.pdf OUTDIR
      Renders every page at 110 dpi (OUTDIR/pg-NN.png), saves every embedded picture
      that is not a logo or background (OUTDIR/img-pNN-K.png), and writes
      OUTDIR/figures-draft.md: one row per page that has a picture or a drawing,
      ready to be checked and copied into _work/figures.md.
  fig_extract.py crop DECK.pdf PAGE X0 Y0 X1 Y1 OUT.png [--dpi 200]
      Crops a box from one page (corners as fractions of the page, 0..1, from the
      top left). Use it for diagrams drawn as vector art, or a picture with its labels.
  fig_extract.py image DECK.pdf PAGE K OUT.png
      Saves embedded picture number K of PAGE (numbering as in the survey) as PNG.

Pages are numbered from 1, the same as the slide numbers cited in the packs.
"""
import os, sys
from collections import Counter

try:
    import pymupdf as fitz
except ImportError:
    import fitz  # older PyMuPDF

MIN_PX = 120          # smaller pictures are icons and bullets
REPEAT_LIMIT = 2      # a picture on more than this many pages is a logo or background


def page_images(doc):
    """[(page_no, k, xref, w, h)] for every embedded picture, k counted per page from 1."""
    out = []
    for i, page in enumerate(doc, 1):
        for k, info in enumerate(page.get_images(full=True), 1):
            xref, w, h = info[0], info[2], info[3]
            out.append((i, k, xref, w, h))
    return out


def save_xref(doc, xref, path):
    pix = fitz.Pixmap(doc, xref)
    if pix.n - pix.alpha >= 4:          # CMYK -> RGB
        pix = fitz.Pixmap(fitz.csRGB, pix)
    pix.save(path)


def survey(pdf, outdir):
    os.makedirs(outdir, exist_ok=True)
    doc = fitz.open(pdf)
    imgs = page_images(doc)
    pages_per_xref = Counter()
    for p, k, x, w, h in imgs:
        pages_per_xref[x] += 1
    kept = {}
    for p, k, x, w, h in imgs:
        if pages_per_xref[x] > REPEAT_LIMIT or min(w, h) < MIN_PX:
            continue
        name = f'img-p{p:02d}-{k}.png'
        try:
            save_xref(doc, x, os.path.join(outdir, name))
        except Exception as e:  # odd colour spaces: crop the page render instead
            name = f'(not saved: {e.__class__.__name__}; use crop)'
        kept.setdefault(p, []).append(f'{name} {w}x{h}')
    rows = []
    for i, page in enumerate(doc, 1):
        page.get_pixmap(dpi=110).save(os.path.join(outdir, f'pg-{i:02d}.png'))
        n_draw = len(page.get_drawings())
        title = next((l.strip() for l in page.get_text().split('\n') if l.strip()), '')[:60]
        if i in kept or n_draw >= 15:
            what = '; '.join(kept.get(i, [])) or f'vector drawing ({n_draw} paths)'
            rows.append(f'| {i} | {title} | {what} | ? | | |')
    with open(os.path.join(outdir, 'figures-draft.md'), 'w', encoding='utf-8') as f:
        f.write(f'Figure survey of {os.path.basename(pdf)} ({len(doc)} pages). Look at each '
                'pg-NN.png before deciding; tables of numbers go to markdown, not here.\n\n')
        f.write('| Slide | Title on the slide | Found | Decision | File | Reason / note |\n')
        f.write('|---|---|---|---|---|---|\n')
        f.write('\n'.join(rows) + '\n')
    print(f'{len(doc)} pages rendered; {sum(len(v) for v in kept.values())} pictures kept; '
          f'{len(rows)} candidate slides listed in {os.path.join(outdir, "figures-draft.md")}')


def crop(pdf, page_no, x0, y0, x1, y1, out, dpi=200):
    doc = fitz.open(pdf)
    page = doc[page_no - 1]
    r = page.rect
    clip = fitz.Rect(r.x0 + x0 * r.width, r.y0 + y0 * r.height,
                     r.x0 + x1 * r.width, r.y0 + y1 * r.height)
    pix = page.get_pixmap(dpi=dpi, clip=clip)
    pix.save(out)
    print(f'saved {out} ({pix.width}x{pix.height} px)')


def image(pdf, page_no, k, out):
    doc = fitz.open(pdf)
    infos = doc[page_no - 1].get_images(full=True)
    if not 1 <= k <= len(infos):
        sys.exit(f'page {page_no} has {len(infos)} pictures')
    save_xref(doc, infos[k - 1][0], out)
    print(f'saved {out}')


if __name__ == '__main__':
    a = sys.argv[1:]
    if not a:
        sys.exit(__doc__)
    cmd = a.pop(0)
    dpi = 200
    if '--dpi' in a:
        i = a.index('--dpi'); dpi = int(a[i + 1]); del a[i:i + 2]
    if cmd == 'survey' and len(a) == 2:
        survey(*a)
    elif cmd == 'crop' and len(a) == 7:
        crop(a[0], int(a[1]), *map(float, a[2:6]), a[6], dpi)
    elif cmd == 'image' and len(a) == 4:
        image(a[0], int(a[1]), int(a[2]), a[3])
    else:
        sys.exit(__doc__)
