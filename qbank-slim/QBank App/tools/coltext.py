"""Column-aware page text for the two-column reviewer PDFs.

The 7 August failure came from flattening a two-column page: pdfplumber emits words in
y-order, so the left and right columns interleave line by line and a restored stem ends up
with a sentence from the neighbouring column buried in it.

The fix is mechanical, not clever: find the vertical gutter from the distribution of word
left-edges, crop the page into two halves, and extract each half on its own. Reading order
is then guaranteed by construction.

    from coltext import page_text, find_gutter
    page_text(pdf_path, page_number_1_based)   -> "<left column>\n<right column>"
    page_text(path, n, single=True)            -> flat text, for genuinely single-column pages

`find_gutter` returns None when no clean gutter exists, which is how a single-column page
identifies itself. Never assume; always let the page answer.
"""
import collections
import pdfplumber

_CACHE = {}


def _pdf(path):
    if path not in _CACHE:
        _CACHE[path] = pdfplumber.open(path)
    return _CACHE[path]


def find_gutter(page, min_share=0.18, band=12):
    """x of the empty vertical band separating two text columns, or None.

    A real gutter is a run of x values in the middle third of the page that no word
    starts in or crosses, with a decent share of the words on each side of it.
    """
    words = page.extract_words()
    if len(words) < 40:
        return None
    w = page.width
    lo, hi = int(w * 0.33), int(w * 0.67)
    occupied = [False] * (int(w) + 1)
    for word in words:
        for x in range(max(0, int(word['x0'])), min(int(w), int(word['x1'])) + 1):
            occupied[x] = True
    best = None
    x = lo
    while x < hi:
        if not occupied[x]:
            run = x
            while run < hi and not occupied[run]:
                run += 1
            if run - x >= band:
                mid = (x + run) // 2
                left = sum(1 for word in words if word['x1'] <= mid)
                right = len(words) - left
                share = min(left, right) / len(words)
                if share >= min_share and (best is None or run - x > best[1]):
                    best = (mid, run - x)
            x = run
        x += 1
    return best[0] if best else None


def page_text(path, n, single=False, keep_blank_lines=False):
    """Text of page n (1-based), column-aware unless single=True."""
    page = _pdf(path).pages[n - 1]
    if single:
        return page.extract_text() or ''
    g = find_gutter(page)
    if g is None:
        return page.extract_text() or ''
    h = page.height
    left = page.crop((0, 0, g, h)).extract_text() or ''
    right = page.crop((g, 0, page.width, h)).extract_text() or ''
    joiner = '\n' if keep_blank_lines else '\n'
    return left.rstrip() + joiner + right.lstrip()


def page_columns(path, n):
    """(left, right) or (whole, '') when the page is single-column."""
    page = _pdf(path).pages[n - 1]
    g = find_gutter(page)
    if g is None:
        return (page.extract_text() or '', '')
    h = page.height
    return (page.crop((0, 0, g, h)).extract_text() or '',
            page.crop((g, 0, page.width, h)).extract_text() or '')


def render(path, n, scale=2.2, out=None):
    """Rasterise page n for visual reading when the text layer is unusable."""
    import pypdfium2
    doc = pypdfium2.PdfDocument(path)
    img = doc[n - 1].render(scale=scale).to_pil()
    out = out or '/tmp/pg.png'
    img.save(out)
    return out


if __name__ == '__main__':
    import sys
    print(page_text(sys.argv[1], int(sys.argv[2])))
