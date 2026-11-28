# Open items

Delete an item when it is closed, and say in the matching log how it was closed. Newest items at the bottom of each section.

## Waiting on John
- Khurmi exercises: run the 2 optional extractor jobs (about 650 items with printed answers, `MACHINE DESIGN BOOK\PLAN.md`)? Yes or skip.
- After the rename to `Desktop\ME REVIEW` (2026-11-24): open `READINGS` as the Obsidian vault (and remove the old `Desktop\Claude` vault from Obsidian's list), and relink `SOURCES` in Google Drive if it was linked.
- Phone feedback on batches B, C and D (published; not yet reviewed on the phone):
  - Library (batch B): year groups, bar icons, Pin, Edit names.
  - Drill (batch C): choices made without asking — Units and Dimensions under Physics for Engineers 1, Power Plant topics under Power Plant Design with Renewable Energy, degrees for trig, 1 to 500 problems, max 4 scratch pads, empty topics hidden.
  - Card browser (batch D): Options button + filter pills, single row column (due by default), Theory labelled MCQ in the app, Find and replace on selected cards only, no bulk Status edit.

## Pipeline run 1 (2026-11-19) & Workflow improvements
- Phase 3b card extraction (`_CONTEXT\PHASE3B-BATCHES.md`): **complete** (batches 1–37 done, bank 24,539). Ready for Wave B and Phase 3c.
- Before Phase 3c (writing packs):
  - The four sampled books are mapped, spot-checked and planned (2026-11-25; `PLAN.md` in each `_READ\gemini\<book>\`). Open: John decides on the 2 optional Khurmi extractor jobs (about 650 exercises with printed answers); ALCO pages 161-198 need a later look by whoever writes those packs. The maps and plans are not in Git (they sit under `SOURCES\`); they are on this PC only (and Google Drive if John linked `SOURCES`).
  - Wave B is done (2026-11-24, `DECISIONS.md` "Wave B"). Left over: the `queue.py` classifier hint in `worksheet.txt` (S7, optional); the pack-lint filler-phrase check (S5, optional).

## Cards still UNCHECKED & bank repairs
- Remaining open bank items (bank is 24,537 cards: 23,874 CONFIRMED, 642 UNCHECKED, 21 UNKNOWN; 20-subject polish pass 2026-11-27 resolved all `STEM_TRUNC_SOFT`, `BASIS_NO_GRADE`, `OPTION_BLEED`, `FEW_OPTIONS`, `STEM_TAIL_IN_ANSWER`, recovered 7 `UNKNOWN` cards, quarantined `PIPE|PIPE Bank 1-2399|3062`, cleaned 259 `°C`/`°F` cards, and filled 1,009 `Sub-subtopic` cells):
  - Misfiled: `AERC Day Exams 2 #107` is under Thread forms, belongs under Sheet-metal & press work.
  - Needs source: `Feb 2022 Board Exam 51` (Capote page), `"card 1656"` (likely `PIPE Bank 1656`), `"+~15 more IBONG cards"`, `PIPE Problems 4 #26` (needs same pump-efficiency fix as `PIPE ALCO Book 165`).
  - Bulk style (optional, deferred, outside the 20 polished subjects): remaining `oC` cards in Refrigeration/Air-con/non-closure subjects.
  - Held back for John (weak source, put back to UNCHECKED 2026-11-26): `PIPE Bank 1-2399 #2081` (key D to B, console AC has no cooling tower), `Refresher Set 7 #6` and `Refresher Set 9 #45` (answers rest on assumed standard steel constants). Confirm or leave.
  - 642 UNCHECKED cards remain (every UNCHECKED card was examined once across `unchecked-pass` batches 1–7; remaining cards need reviewer tables, Philippine Mechanical Code / PSME text, or maker terms not online).
  - 21 UNKNOWN cards (`[stem incomplete]` / `[question defect]`, not dealt by default).

## App & tests
- `test-logic.js` and `test-ui.js` all pass (2026-11-26).
- Drill:
  - 13 remaining power plant lessons (9.1-9.10, 9.13-9.15) and other subjects still need formula lists + Easy/Average/Exam problems (ALCO board-problem drills are now filed for 9.2-9.4, 9.6-9.11, 9.15 and 10.2, while lesson-text drills and formula lists are still open).

## PC programs & housekeeping
- 8 cards have a subject area but no topic (`logs\tools.md` 2026-11-15): all 8 were edited on the phone on 2026-11-12 (PIPE Bank 1-2399 #285, 544, 823, 1487, 1503, 1527, 2639, 2937 — leave unless John says so). The other 5 were tagged 2026-11-26 (`logs\tools.md`).
- Loose notes in `QBank App` (`CURRICULUM CROSS-REFERENCE.md`, `PHASE-2-DATA-MODEL-PLAN.md`, `GEMINI-SETUP.md`, `topic-check.json`) not grouped yet; `TOPIC RULES.json` is unused (archive when John agrees).
- Archived unique PIPE TUTOR study notes live in `_Archive\Vault tidy 2026-11-19\PROJECT\PIPE TUTOR` (restore any John wants back on the phone).
- Test repo `QBank-clone` is a frozen copy of 2026-11-18; decide whether to refresh or retire it.
- Hand-started `SYNC.bat` stopping an already-running background sync has not been exercised live yet.

## Study material
- Khurmi packs filed 2026-11-26 (MD1 14.8, 14.9; MD2 15.1-15.14 with Images and drills in `QBank App\study\Machine Design 2`). Follow-ups done 2026-11-26: MD2 `15.0 Course Overview.md` numbered and linked (`ME BOARDS - Master Topic Index.md` + 7 `Notes\*.md`), Ch 8 flanged pipe joints added to `15.1 Pressure Vessels.md` (with 4 figures), and Ch 16 Columns pack (`13.1 Columns and Struts.md` + `13.0 Course Overview.md`, 5 figures) added to `Mechanics of Deformable Bodies`. Remaining optional decision for John: whether to add Khurmi sections and `Board-Exam Solving Guide (Under 3 Minutes)` to MD1 `14.3`–`14.7`.
- ALCO packs filed 2026-11-26 (`cloud-results\packs-alco\` kept intact): 7 new packs (`1.9`, `3.1`, `4.1`, `6.1`, `7.1`, `8.1`, `10.2` with 37 PNGs; `3.0`/`4.0`/`7.0`/`8.0` Course Overviews numbered), 13 additions hand-merged (`5.1`-`5.2`, `6.2`, `9.2`-`9.4`, `9.6`-`9.11`, `9.15`), and 11 drills in `study\` (`Power Plant Engineering`, `Industrial Plant Engineering`). ALCO follow-ups closed 2026-11-26 (`7.2 Multi-Stage, Cascade, and Absorption Refrigeration.md`, `6.2` Capote cites, coil bypass card `PIPE|AERC Problem Sets|132`).
- Retired PIPE Week 1 primers (1.1-1.6) are in `_Archive\Vault reorganization 2026-11-24\Primers`; salvage their content into Thermodynamics 1 reading packs when written.
- `OJT` in `READINGS\Other Subjects` has no `semester` property; add one if John specifies the term.
- Machine Design 1 packs: arithmetic not independently second-checked yet; 2026-11-15 lesson diagrams not yet viewed in Obsidian or on the phone; 4 sections still lack a figure (14.3 sections 2, 9, 12; 14.7 section 9 — lint warnings only).
