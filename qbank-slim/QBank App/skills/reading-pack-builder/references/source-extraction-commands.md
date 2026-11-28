# Source extraction: poppler and tesseract commands

Moved out of SKILL.md 2026-11-24 (Wave B, S4). poppler is not installed on John's PC; PyMuPDF is. Use these only on a machine that has them.

Text and scans (poppler and tesseract, where installed):

```bash
for p in $(seq 1 $N); do pdftotext -f $p -l $p -layout deck.pdf extract/deck/p$(printf %02d $p).txt; done
pdftoppm -r 110 -png deck.pdf extract/deck/pg
pdftoppm -r 200 -gray -png -f A -l B chapter.pdf scan/ch4
for p in scan/ch4*.png; do tesseract "$p" "ocr/$(basename "$p" .png)" --psm 4; done
pdfimages -list deck.pdf ; pdfimages -png -p deck.pdf imgs/deck/i
```

- If a PDF command times out, do not guess its output: rerun it page by page or
  in chunks of at most 5 pages.
- Drop images that repeat on more than two pages (backgrounds, logos) and
  anything under about 120 px; triage the rest on a contact sheet.
- Read page renders for what the text layer loses (tables, equations drawn as
  images, figure labels). OCR of formulas is unreliable: check every formula
  against the scan.
