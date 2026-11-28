# Job 6, batch 4: settle UNCHECKED cards (cloud, 2026-11-25)

Files: `verdicts.txt` (56 blocks, the three page files joined), `ids.txt` (the 56 ids with a block), `examined.txt` (all 100 ids; later batches skip them), `notes.md` (one reason per card left alone), `page-N/` (cards as read, `calc.py` per page, needs `pip install iapws`). Checked with `../vcheck.py batch-4` (the cloud stand-in for `apply_verdicts.py` check mode): clean. Nothing in the bank was changed.

Pool: the first 100 of the 409 UNCHECKED cards left after batches 1 to 3, problem cards first (77 problem cards, 23 theory).

| Result | Cards |
|---|---|
| Now confirmed | 39 (7 of them with the key moved, about 12 with stem or option text repaired) |
| Text repaired, still UNCHECKED | 2 |
| UNKNOWN (stem incomplete or physically impossible) | 15 |
| No block, stays UNCHECKED | 44 |

Keys moved (the PC session should look at these first):
- Capote Mandawe Plant 120: C to A (2.94 m); the book took Pv at 240 F instead of 115 C.
- PIPE ALCO Book 165: B to C (779.42); the key ignored the stated 60% pump efficiency. Twin PIPE Problems 4 #26 needs the same fix (not in this batch).
- PIPE ALCO Book 177: C to B (7.403 kW); water specific volume at the stated 110 C.
- ALCO Day Samples 5: to B (1700 R); the stem asks for variable specific heats.
- MD Problems 2 #13: A to B (57.5 min); the given 3/4 in drill point is added to the 5 in plate.
- ALCO Day Samples 29 and ALCO PIPE Refresher 174: rigid vessel, so the volume stays fixed; the printed keys used 2 MPa saturated data.

Stems changed to leave one reading (check against the source page if it is at hand): Capote Mandawe Plant 149 (729 to 720 mm Hg, as the book solution uses), AERC Day Exams 67 (n = 1.4 and "volume ratio" added), AERC Day Exams 71 (asks for boundary work, which the options show), AERC Handouts MESL 76 (cyclic quadrilateral), MESL Elements 1730 and Machine Elements Past Board 126 (name the Philippine Mechanical Code: 12 m3 per person; OSHS says 11.5 m3), PIPE ALCO Book 41, Capote Mandawe Plant 15 and PIPE ALCO Book 87 (option values from the stem's own temperatures). PtPx 2 #17 becomes a direct-answer card at 598.0 kW (steady-flow compressor).

New check kinds for `check-kinds.md`: fixing a steam state with IAPWS-IF97 to test physical possibility (constant-volume cards); rechecking a printed machining-time key against the textbook formula (Groover).
