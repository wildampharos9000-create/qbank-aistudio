# Phase 3b: card extraction batches (pipeline run 1)

One `qbank-extractor` per line. A line is one source, or one folder of small files of the same kind (counts and checks stay per file). No file is in two lines. The main session adds each result with `add_cards.py --apply` (it makes its own backup), one at a time, then moves the source to `SOURCES\DONE` (same sub-path). "New" = the reading program's count of questions not yet in the bank.

BOTH sources (handouts, day lessons, PtPx, Capote and Mandawe) stay in `To extract` after their cards are added, because the writers (3c) still need their lesson pages; they move to DONE when their pack is written. REVIEW sources move to DONE right after their cards are added.

Status marks: `[ ]` waiting, `[~]` helper running, `[c]` cards ready, `[x]` added and moved to DONE.

## Wave 1: photo sets and small problem sets (reading program output ready)
- [x] 1. Weekly Exam 2 (77 new): 81 cards added (1 UNCHECKED), 7 duplicates
- [x] 2. Weekly Exam 3 (65): 52 cards, 29 duplicates
- [x] 3. Weekly Exam 4 (60): 42 cards, 16 duplicates; item 13 cut off in the photo
- [x] 4. Weekly Exam 5 (79): 68 cards (2 UNCHECKED), 23 duplicates or repeats
- [x] 5. Weekly Exam 6 (71): 67 cards (2 UNCHECKED), 13 duplicates
- [x] 6. Weekly Exam 7 (48): 20 cards, 29 duplicates; Q41-42 not in the photos
- [x] 7. Weekly Exam 8 (59): 57 cards (1 UNCHECKED), 13 duplicates
- [x] 8. Weekly Exam 9 (60): 60 cards (3 UNCHECKED), 6 duplicates
- [x] 9. Weekly Exam 10 (30): 16 cards, 38 duplicates
- [x] 10. Refresher Set 7 (79): 76 cards (2 UNCHECKED), 24 duplicates
- [x] 11. Refresher Set 8 (87): 74 cards (1 UNCHECKED), 26 duplicates
- [x] 12. Refresher Set 9 (77): 64 cards (3 UNCHECKED), 36 duplicates
- [x] 13. Refresher Set 10 (81): 78 cards (2 UNCHECKED), 23 duplicates or repeats
- [x] 14. Refresher Set 11 (70): 50 cards, 50 duplicates; the 5 loose answer-key photos (Refresher Sets 1-5) moved to DONE
- [x] 15. Refresher Set 12 (92): 0 cards; all 100 photos repeat Weekly Exams 8-10 and older cards; the 5 loose answer-key photos in `MIXED\REFRESHERS` are read-only references for 10 to 15 (they key Refresher Sets 1 to 5, already in DONE; move them to DONE with the last set)
- [x] 16. Refrigeration problem set Module 22.1 and its solutions (105): 32 cards (2 UNCHECKED), 66 duplicates; problem 59 left out (no option fits, solution photo missing)
- [x] 17. MDSP screenshots, `ALL REVIEWERS\MDSP` photos (24): 10 cards (1 UNCHECKED), 90 duplicates; the 100 photos moved to DONE
- [x] 18. AERC Problem Sets 26 to 35 (7 files, 156): 39 cards (11 UNCHECKED), 117 duplicates; PS26-6 key changed B to D; files moved to DONE

## Wave 2: handouts, day lessons, decks (problem and example pages only for BOTH sources)
- [x] 19. AERC handouts, MESL (17 files, 296 items): 152 cards (4 UNCHECKED), 144 duplicates; 13 near-duplicate warnings checked, all differ; files stay for the writers; bank 22,091. Bank hole: MESL Day Problems 486 has no options or key (helper's note)
- [x] 20. AERC handouts, PIPE (11 files, about 54): 11 cards, 78 duplicates; files stay for the writers
- [x] 21. AERC handouts, MDSP (7 files, about 31) and MD-INHOUSE REF: 13 cards, 41 duplicates; files stay in To extract for the writers (BOTH sources)
- [x] 22. ALCO handouts, PIPE (8 files, 62 problems): 0 cards, 62 duplicates (keys re-solved, all twins agree); files stay for the writers
- [x] 23. PIPE Reviewer day lessons 1 to 9 and the Refrigeration lecture notes: 55 cards (5 UNCHECKED, 3 of them need steam tables), 101 duplicates; day 5 p23 key changed D to C; day 4 p18-19, p22 not extracted (steam tables, no printed answers); files stay for the writers; bank 21,914
- [x] 24. PtPx 1 to 5 and the loose PtPx pages: 114 cards (1 UNCHECKED, open problem cards, no options), 85 duplicates; files stay for the writers; bank 21,859
- [x] 25. MD-ppt-for-review-1 and MD1MasteryPresentation: 25 cards (2 UNCHECKED), 47 duplicates; moved to DONE
- [x] 26. MD Exam 1 and MD Problems 2: 52 cards (10 UNCHECKED), 348 duplicates, 8 skipped; moved to DONE; bank 22,425. Bank cards that may be wrong (IBONG 1030, 1073, 1219, 1330, 1139, 1394, 1072, 1218, 1329 and about 15 more) are in scripts-2026-11-22-mdexam1-prob2\disagree.txt for answer-verification
- [x] 27. MD Elements 06 (384 slides; reading program's 303 "new" was wrong): 2 cards (1 UNCHECKED), 382 duplicates; moved to DONE; bank 21,916
- [x] 28. MD Elements 08 (204 slides): 188 cards (16 UNCHECKED), 16 duplicates; moved to DONE
- [x] 29. MD Hard Terms 1 (135 items): 94 cards (9 UNCHECKED), 12 duplicates plus 29 repeats of MD Elements 08 dropped at the add step; moved to DONE; bank 22,373 before batch 26
- [x] 30. MD Hard Terms 2 (194 cards) and 3 (146 cards): 340 cards (26 UNCHECKED), 23 keys changed from the slides; moved to DONE; bank 22,765
- [x] 31. MD Foundation 1 (352 slides) and MD Elements 14 (99): 23 cards (9 UNCHECKED), 425 duplicates, 3 slides skipped; moved to DONE; bank 21,939. Check MD Problems 3 #322 (helper solved B, bank key A); more in the helper's disagree.txt in scripts-2026-11-22-mdfound1-el14
- [x] 32. MD Elements 01, 02, 05, 07, 09, 11: 300 cards (31 UNCHECKED; 190 of them are open glossary cards from Elements 09), about 2,520 duplicates; moved to DONE; bank 23,205. Bank key conflicts (nut height 0.8d vs 0.7d, short-column limit 80 vs 32) in scripts-2026-11-22-mdel-multi\disagree.txt
- [x] 33. Bluebook Problems (496 items): 3 cards, 493 duplicates; moved to DONE; bank 22,821. Bank cards that may be wrong: IBONG PIPE 464, 349, 66, 76, 73, 101, 8 (disagree.txt in scripts-2026-11-23-bluebook)
- [x] 34. PIPE ALCO Book (225 pages): part a (53 cards), part b (84 cards), and part c (223 cards: 211 CONFIRMED, 12 UNCHECKED, incl. 58 cards from the 35 missed two-page spreads p101-120 & p161-175; 156 dupes + 6 unsound skipped) added 2026-11-24, total 360 cards on sheet `PIPE ALCO Book`; bank 23,730. BOTH source: stays in To extract for writers. Disagreements in `_Archive\Old work files\scripts-2026-11-23-alco-book\disagree.txt`.

## Wave 3: books (two book pages per scan for Capote and Mandawe; equal chunks for the solution books)
- [x] 35. Capote and Mandawe, Industrial Plant Engineering: 252 cards (241 CONFIRMED, 11 UNCHECKED, 159 bank dupes + 1 internal dup skipped; 32 keys changed, 13 options rewritten) added 2026-11-24 19:08 on sheet `Capote Mandawe Plant`, bank 24,158. BOTH source: stays in To extract for writers. Disagreements in `_Archive\Old work files\scripts-2026-11-24-capote-plant\disagree.txt`.
- [x] 36. Capote and Mandawe, Engineering Mathematics: 119 cards (all CONFIRMED, 30 duplicates skipped, 7 keys changed vs the book) added 2026-11-24 01:35, bank 23,324 after the 02:01 classify. BOTH source: stays in To extract for the writers. Bank cards that may be wrong: MESL Day Problems 834, AERC Problem Sets 305; hole cards MESL Day Problems 462, 463, 474, 485, 489, 115, 68, 69 (`disagree.txt` in `_Archive\Old work files\scripts-2026-11-24-capote-math`).
- [x] 37. Faires, Solution to Problems on Design of Machine Elements (962 pages, 8 chunks of about 120 pages): all 8 chunks added 2026-11-24 on sheet `Faires Machine Design Solutions` (**740 cards total**: 736 CONFIRMED, 4 UNCHECKED, 23 dupes skipped): c1 (p1-120, +103, bank 23,427), c2 (p120-240, +80, bank 23,507), c3 (p241-360, +105, bank 23,835), c4 (p361-480, +71, bank 23,906), c5 (p484-602, +101, bank 24,345), c6 (p601-720, +86, bank 24,244), c7 (p721-840, +104, bank 24,539), c8 (p841-962, +90, bank 24,435). REVIEW source: moved to `SOURCES\DONE\Textbooks\Textbooks\MDSP`. Folders `_Archive\Old work files\scripts-2026-11-24-faires-c1`..`-c8`.
- [-] 38. Deferred (see `_CONTEXT\Non-Priority\NON-PRIORITY-JOBS.md`; do not mention until the app is finished)

## Checkpoint 2026-11-22 21:40 (session paused by John; helpers stopped at the 5-hour limit)
- Done and in the bank: 21 of 38 batches (1-18, 20, 21, 25). Bank 20,810 -> 21,745 cards (935 new). REVIEW sources of those batches are in `SOURCES\DONE`; the BOTH handouts stay in `To extract` for the writers.
- Stopped mid-way, `[~]` above. Their helpers no longer exist; the next thread starts a NEW `qbank-extractor` per batch and points it at the old work folder to reuse what is there (transcriptions, calc files):
  - 19 AERC handouts MESL: `_Archive\Old work files\scripts-2026-11-21-aerc-mesl` (no cards.json yet)
  - 22 ALCO handouts: `scripts-2026-11-22-alco` (a cards.json exists, but the helper stopped before its report: have a helper finish and check it before adding)
  - 23 PIPE Reviewer day lessons: `scripts-2026-11-22-pipe-days` (no cards.json)
  - 24 PtPx: `scripts-2026-11-22-ptpx` (no cards.json)
  - 26 MD Exam 1 and MD Problems 2: `scripts-2026-11-22-mdexam1-prob2` (just started)
  - 31 MD Foundation 1 and MD Elements 14: `scripts-2026-11-22-mdfound1-el14` (just started)
- How each result is added (main session only, one at a time): `bash "_Archive\Old work files\scripts-2026-11-21-phase3b-main\am.sh" <work-folder suffix> <tag> [source paths to move]`. It runs the check, stops if a near-duplicate names a sheet from this run (compare with `cmp.py` there; `FORCE=1` after checking), applies with a backup, and moves the given sources to DONE. Give no source paths for BOTH sources.
- Gemini question copies (free first pass for the books), 2026-11-22: PIPE ALCO Book 723 questions (`_READ\gemini\PIPE ALCO BOOK\questions.json`); Capote and Mandawe Industrial Plant: first run stopped on a Gemini refusal after 2 of 11 pieces (100 questions so far), rerun with `--pages-per-call 10` at 21:40 got pages 1-40 then Gemini refused pages 41-50 again (18 ten-page pieces left; try `--pages-per-call 5`, or let the extractor read those scans itself) (`_READ\gemini\Capote & Mandawe - Industrial Plant Engineering (Industrial-Power-Plant)`; if pieces are still missing, run the same command again); Capote and Mandawe Engineering Mathematics: 0 questions (its worked examples sit inside lesson pages, so its helper reads them from the scans). Older Gemini folders for handouts and decks were map-only (empty questions.json).
- Order for the next thread: finish 19, 22, 23, 24, 26, 31; then 27-30, 32-34; then wave 3 (35-38). Keep about 5 helpers at a time: 7 at once used up the 5-hour limit twice.
- Things learned: the reading program's "new" counts run 2 to 5 times too high (stale bank check, OCR misses), so every helper views every page and searches the whole current bank; helpers that started before another batch was added can miss a twin from it, so the add step's near-duplicate warnings are checked against this run's sheets (one true repeat caught: MD1 Mastery p22-9 = AERC Problem Sets MD 20, dropped).

## Checkpoint 2026-11-24 02:10 (session "Phase 3 continuation" stopped at the 5-hour limit)
- Added overnight (from the bank backups, cards per batch): 34a +53, 33 +3, 34b +84, 32 +300, 36 +119. Bank 23,324 cards.
- Stopped mid-way, nothing of theirs added: 34 part 3, 35, 37 chunks 1 and 2 (folders named on their lines above). Their helpers cannot be resumed from a new session; start a new `qbank-extractor` per batch and point it at the old work folder.
- Order for the next thread: finish 34, then 35, then 37 (keep about 5 helpers at a time), then 38. The extraction log has no entry yet for the overnight batches 32 to 36; write it from this checkpoint and each folder's report.
