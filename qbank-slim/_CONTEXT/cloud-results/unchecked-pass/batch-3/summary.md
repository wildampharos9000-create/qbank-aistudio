# Job 6, batch 3: settle UNCHECKED cards (cloud, 2026-11-25)

Files: `verdicts.txt` (1 block), `ids.txt`, `examined.txt` (all 80 ids; later batches skip them), `notes.md` (one reason per card), `cards-1.json` and `cards-2.json` (the cards as read), `calc-*.py`. Nothing in the bank was changed.

This closes the Power Plant, Refrigeration and Air-conditioning pool: the 80 UNCHECKED cards left after batch 2 (30 Power Plant, 45 Refrigeration, 5 Air-conditioning).

| Result | Cards |
|---|---|
| Now confirmed (key kept) | 1 (PIPE Elements 12 #121, surface blowdown, D) |
| Key changed | 0 |
| Text corrected | 0 |
| Stays UNCHECKED | 79 |

Why so few settled: these are wording, marine-practice, rule-of-thumb and PSME Code items with no number to recompute and no source that could be reached online, plus about 12 cards with missing options or a cut-off stem (PIPE Elements 101).

Worth a look on the PC with the source page (no block written):
- PIPE 995 (pressure switch cut-in, cut-out, differential): two valid readings depending on boiler or refrigeration use, and the printed C looks like a misprint either way.
- Elements 5 #76 (liquid-line pressure drop): key B "Decreases" is arguable.
- Elements 5 #142: key B (wet bulb) looks doubtful; relative humidity may fit better.
- Elements 5 #154, #174, #175 and Elements 12 #16: garbled or inverted stems or options.
- Elements 101 #42, #43 need AHRI 730 Table 4.
