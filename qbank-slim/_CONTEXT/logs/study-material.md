# Study material log

Newest at the bottom. Older history (primers, 23 reading packs up to 2026-10) is in memory files and the vault itself.

## 2026-11-12 - Machine Design 1 (exam 18 or 19 Nov 2026, all 7 lessons)
What: in `PROJECT\Subjects\Machine design\Machine Design 1\`:
- `Lesson\01_...` to `07_...`: original lesson files (moved from Downloads).
- `14.1` to `14.7 <title>.md`: seven reading packs (type reading-pack); figures in `Images\14.n-NN-*.png`; `MD Index.md` lists them.
- `Reading Packs\<Lesson> - Reviewer.md`: seven reviewers (type reviewer, `drill: md1-*`): terms, formula sheet, worked answers, traps.
- `Reading Packs\md1-intro|tolerances|shafts|keys|fasteners|power-screws|springs.drill.json`: seven drills (Formulas from memory, Problems with fresh numbers (41 in total), Terms, Theory check).
- `_work\PLAN.md`: decisions and status.
Source corrections footnoted: 14.1 carbon ranges; 14.2 H8/f8; 14.3 camshaft slide, 25 % hollow saving; 14.4 Example 13.10; 14.5 thread crushing area, safety-valve fulcrum M56 vs M20; 14.7 plain-and-ground ends.
Published: reviewers and drills in app version 20261112-081101.
Checks: packs format-checked and every slide mapped; each fresh-number problem reproduces the lecture answer within 0.3 % and was drawn 300 times through `QBDrill.instantiate` with no failures.
Left open: no independent second check of the pack arithmetic; figures are generated. Generator scripts (`md1/gen/build.py`, `numeric.py`) lived in the cloud work folder only.

## 2026-11-15 - Machine Design 1: lesson diagrams added to packs and reviewers
What: every Machine Design 1 reading pack and reviewer now carries the diagrams from Mallare's lesson slides (rule of 2026-11-15).
- Survey: `fig_extract.py survey` on the 7 lesson PDFs in `Downloads\drive-download-20261115T020431Z-1-001`; renders and pictures in `Machine Design 1\_work\figs\01` to `07` (03 used the "with solution" PDF).
- Figure lists (one row per slide picture: extract, redraw or skip with reason): `_work\figures-14.1.md` to `figures-14.7.md`.
- Packs, figures from the slides now embedded (plus the 7 redrawn ones kept): 14.1 36, 14.2 26, 14.3 35, 14.4 26, 14.5 33, 14.6 12, 14.7 19 = 187 new images in `Images\14.n-NN-*.png`. Each sits at the point of discussion with an italic caption naming the slide. Worked examples carry their slide drawing just before the example.
- Reviewers: 5 or 6 key diagrams each (39 in all), reused from the packs, width 420, placed after the formula table they explain.
- Skipped on purpose: stock photos, title pictures, transparent background panels saved as pictures, typeset formula strips (re-typeset already), tables (already in markdown), repeats.
- Caption notes: 14.4 slide 16 labels the crushing stress S_s (caption says it is S_c); 14.7 slide 20 buckling chart has no vertical-axis label (caption says so).
Checks: `pack_lint.py --vault --figures` 0 errors on all 7 packs (warnings: 14.3 five sections and 14.7 two sections still without a figure: power and torque, rigidity, design procedure, pure-torsion examples, deflection, worked examples); `reviewer_lint.py` 0 errors, 0 warnings on all 7 reviewers. Every crop was opened and checked; the four spring crops were redone once.
Not done: no separate declauding pass on the captions (short factual lines); not yet seen in Obsidian or in the app (the next sync shrinks the images to WebP).
Scripts and spec files: `QBANK\Set aside (not for extraction)\Old work files\scripts-2026-11-15-md1-diagrams` (`figtool.py`, `spec_14_N.py`, `reviewer_figs.py`; copies of the notes before the change in `before\`).

## 2026-11-15 - Edit list batch F: declauding and content check of the MD1 and PPE packs
Why: batch F of John's edit list of 2026-11-14 (`EDITS-2026-11-14.md`), done in the unattended run of 15:00. Scope as John narrowed it: the Machine Design 1 packs (14.1 to 14.7 and the MD One Night Reading Pack) and the Power Plant Engineering packs (9.1 to 9.15). Other packs left alone.
F1 (declauding):
- Ran the declauding scan on all 23 packs, plus a scan of short paragraph closers, the opening paragraphs, and a word count of filler words. The packs were already plain: no em dashes in the lesson prose, no stock phrases, and the flagged headers and "X, not Y" lines are labels and board traps that carry content.
- Changed 6 sentences in 5 packs: 9.1 (two: "It is worth keeping them apart" and "actually computes with"), 9.11 ("What is new is the bookkeeping"), 9.2 ("this is what lets it reach"), 14.2 ("The work is in choosing"), MD One Night ("really a stress limit in disguise"). No facts, numbers, formulas, links, callouts or file names were touched; the declauding diff check found every claim kept and nothing added.
- The other 18 packs are unchanged (byte-identical to the copies in `before\`). Line endings briefly changed during the edit and were put back (LF, as before).
F2 (content standard): report in `_CONTEXT\F2-pack-check-2026-11-15.md`. In short: no pack has `[!tip] Quick fact` boxes yet (the facts exist as bold rule lines, tables and traps, ready to lift); discussion and worked examples meet the standard everywhere; diagrams are mostly in place, with the sections without a figure listed and the ones worth drawing marked. The MD One Night pack has no figures at all. Three PPE figures (9.5, 9.8 twice, 9.9) have no italic caption.
Checks: `pack_lint.py` on the 22 lesson packs, 0 errors before and after (warnings only for sections without a figure and the 3 missing captions).
Published: 20261115-153023 by the background QBank Sync at 15:30 (the 5 changed packs uploaded; "Sync finished OK").
Not done (needs John): adding the quick-fact boxes and the missing figures; John asked for a report first.
Scripts: `Set aside (not for extraction)\Old work files\scripts-2026-11-15-batchF` (`f1_edits.py`, `f2_survey.py`, `closers.py`, `lf_fix.py`, scan results in `lint\`, copies of the 23 packs before the change in `before\`).

## 2026-11-15 - Machine Design 1 packs: quick-fact boxes and missing figures (F2 follow-up)
Why: John approved adding what the F2 report found missing (content standard), for the 8 Machine Design 1 packs. The Power Plant packs are a separate batch.
- Quick facts: 131 `> [!tip] Quick fact` boxes, one or two lines each, at the end of the section they belong to: 14.1 21, 14.2 14, 14.3 13, 14.4 10, 14.5 8, 14.6 9, 14.7 16, MD One Night 40. Each restates a bold rule, table row, Appendix B trap or formula-sheet line already in the same pack; no new facts.
- New figures (matplotlib, same style as the earlier drawn ones), each with an italic caption: 14.3-39 angle of twist on a shaft length (section 7), 14.3-40 design procedure flow chart (section 8), 14.7-22 load against deflection (section 4), 14.7-23 springs in series and parallel (section 7.1). Rows added to `_work\figures-14.3.md` and `figures-14.7.md`.
- MD One Night: 44 figures reused from the 14.1, 14.3 and 14.4 packs (and the two new 14.3 drawings), each captioned with its Mallare lesson and slide; a "Figures" line added under the opening paragraphs. Captions note where the slide's letters or symbols differ from the pack's (stress-strain points, G against C, the S_s label on the key slide).
- Nothing else changed: a line-by-line comparison with the copies in `before\` shows only added lines in all 8 packs.
- Declauding: lint run on the box text; one box reworded. The "X, not Y" boxes were kept (they are board traps).
Checks: `pack_lint.py --vault --figures` 0 errors on 14.1 to 14.7 (warnings: 14.3 sections 2, 9, 12 and 14.7 section 9 have no figure). MD One Night: 5 errors, down from 7 (the "no figures" and "no citations" errors are gone); the 5 left come from its older layout (no `[!abstract]`, no folded self-checks, Part F instead of Appendices A to C) and are listed in OPEN.md for John. All four new figures were opened and checked; the load-deflection label was moved once.
Not done: 16 One Night sections still have no figure (no matching lesson slide); not yet seen in Obsidian or the app (the background QBank Sync publishes it).
Scripts: `Set aside (not for extraction)\Old work files\scripts-2026-11-15-md1-quickfacts` (`qf_specs.py` + `add_quickfacts.py`, `figs.py`, `add_figs.py`, `survey.py`; copies of the 8 packs before the change in `before\`).

## 2026-11-15 - Power Plant packs 9.1 to 9.15: quick-fact boxes, new figures, captions
Why: follow-up to batch F (F2 report); John approved adding the missing content-standard pieces on 2026-11-15. Power Plant only; the Machine Design 1 packs were done in a separate batch.
What was added:
- 123 `> [!tip] Quick fact` boxes, 5 to 14 per pack, each at the end of the section or after the paragraph it belongs to. Every box restates a board trap (Appendix B), bold rule or table entry already in the same pack; no new facts. 9.1, 9.2, 9.12 and 9.14 (no Capote and Mandawe pages) were lifted from the pack only.
- 9 figures drawn with matplotlib and captioned: 9.1-13 (input, plant, output), 9.6-09 (forced, induced, balanced draft fan arrangements, Section 5), 9.6-10 (gas loop path, Section 6), 9.7-10 (daily load curve with peak and average, Section 1), 9.8-15 (pressure against crank angle with the ignition delay, Section 5.2), 9.12-12 (gas turbine, HRSG and steam turbine, Section 1), 9.14-07 (cost per kWh against load factor, Section 5), 9.14-08 (P, U, F cash-flow diagram, Section 6), 9.15-05 (foundation block with L, a, b, h, Section 4). Curves are schematic, without numbers. Each PNG was opened and fixed before embedding.
- Captions: the four figures whose caption ended in a footnote marker after the closing asterisk (9.5 feedwater loop, 9.8 four-stroke cycle and plant layout, 9.9 closed cycle) now carry the marker inside the italics; the footnotes are unchanged.
- Nothing else changed: a line-by-line comparison with the copies in `before\` shows only added lines, apart from the 4 caption lines. Line endings kept (LF).
- Declauding: lint run on the new box and caption text; 3 boxes reworded. The "X, not Y" boxes were kept (they are board traps).
Checks: `pack_lint.py --vault` 0 errors on all 15 packs; no caption warnings left. Warnings left: sections with no figure that the report did not mark (lists of advantages, definitions), plus 9.14 Sections 3, 4, 7, 8 and 9.15 Sections 3, 5, 7.
Not done: not yet seen in Obsidian or the app (the background QBank Sync publishes it).
Scripts: `Set aside (not for extraction)\Old work files\scripts-2026-11-15-ppe-quickfacts` (`apply_qf.py` with the box and figure list, `figs_ppe.py`, `extract.py`, `figs\`, copies of the 15 packs before the change in `before\`).

## 2026-11-15 - One-night packs dropped
John said he does not need the one-night pack files. The open item for the MD One Night Reading Pack (16 sections with no figure, 5 old-layout lint errors) was closed without doing it. The files stay in the vault; DECISIONS.md (Writing) now says to skip them.

## 2026-11-17 - Gas turbine and hydroelectric reviewers and drills (PPE); MD1 and geothermal/combined cycle checked
Asked for reviewers and drills on gas turbine, hydroelectric, geothermal, combined cycle (PPE) and screws and fasteners, power screws, springs (MD1), for exams on 2026-11-18.
- Already existing, left as they are: MD1 reviewers and drills for fasteners, power screws and springs (lint 0 errors, drill_check all good); geothermal and combined cycle reviewers and drills (drills pass drill_check; the two reviewers use older section names and have no figures, so `reviewer_lint` reports 4 errors each, not reworked).
- New, in `PROJECT\Subjects\Power and Industrial Plant Engineering\Power Plant Engineering\Reading Packs\`: `Gas Turbine Power Plants - Reviewer.md` + `ppe-gas-turbine.drill.json` (16 formulas, 7 fresh-number problems, 12 terms, 10 theory); `Hydroelectric Power Plants - Reviewer.md` + `ppe-hydroelectric.drill.json` (19 formulas, 9 problems, 15 terms, 12 theory). Built from lessons 9.9 and 9.10 and the PIPE TUTOR formula sheet; 3 to 4 figures each, reused from the lesson's Images.
- Checks run: `reviewer_lint.py` 0 errors, 0 warnings on both; `drill_check.js` all good (300 draws per problem). Worked answers recomputed in Python; the ideal Brayton case matches the PIPE TUTOR drill MG1 answers.
- Not run: declauding skill pass (prose is terse lists taken from the lesson); not seen in the app. SYNC.bat not run (needs John's yes); the background QBank Sync publishes it.
- Script: `Set aside (not for extraction)\Old work files\scripts-2026-11-17-gt-hydro\drills.py`.

## 2026-11-17 (later) - Drill fixes after John's feedback (hydro, gas turbine)
John: answers stopped being accepted at 2 decimals; Formula button showed only the last formula; Working showed only "x = number"; not all lesson problems were in the drill.
- App (`QBank App\web\js\drill.js`): an answer's stored value is no longer cut to its `dp` when that leaves under 4 significant figures (0.0916 had shrunk to 0.09); typing the answer to 2 or 3 decimals is accepted as well as the 1 % tolerance.
- `ppe-hydroelectric` and `ppe-gas-turbine` drills rebuilt: each part's Formula button lists every formula from part 1 to that part; Working lists every step (formula, substitution, result) from part 1 to that part. New section "Lesson worked problems (lesson numbers)": hydro HE1 to HE6 (lesson sample problems 1 to 6), gas turbine GE1 to GE4 (sample problems 1 to 4, air-table rows given in the stem). Item ids of the old problems are unchanged.
- Checked: `drill_check.js` all good; every lesson problem's answers recomputed in Python and equal the lesson's printed answers. Not checked in a browser. Other drills (MD1, geothermal, combined cycle) still use one-line hint and work; the app fix applies to them too.
- Scripts: `drills2.py`, `verify.py` in `scripts-2026-11-17-gt-hydro`.

## 2026-11-24 - Vault reorganized: PROJECT -> READINGS
What: John's layout for Obsidian now and Notion later. Full backup first: `_Archive\PROJECT backup 2026-11-24` (179 MB). Scripts and plan: `_Archive\Old work files\scripts-2026-11-24-readings` (`reorg.py` with `plan.csv`, `props.py`, `sweep.py`).
- `Subjects` removed as a level: four group folders at the vault top, `Power and Industrial Plant Engineering`, `Machine Design, Materials and Shop Practice` (was `Machine design`), `Mathematics, Engineering Economics and Basic Engineering Sciences` (was `Mathematics`), `Other Subjects` (was `Coursework`; the empty `ME 414 Power Plant Engineering` folder dropped).
- Each course: `Course Overview.md` and topic list (plus MD Index / PPE Index) at the root, `Reading Packs\` (28 packs, 11 reviewers, 1 formula sheet, 12 drills and their copies), `Notes\` (old `Topics`, `QBANK data`, `Elements`, `Lesson and Theory` flattened in; project folders, Excalidraw and the two 10 Rules of Casting copies kept whole), `Images\` (536 pictures), `Reference\`. 975 files moved, no name clashes; wikilinks resolve by name so they still work (the casting copies' folder-path links were already broken before).
- Primers retired: `Subjects\...\Primers` (PIPE Week 1), `Primers - Home.md`, the three Primers sections of the Master Topic Index and the MD Index link moved to `_Archive\Vault reorganization 2026-11-24`. The nested `Subjects\.obsidian` settings and an empty `Untitled.md` went there too.
- Properties: `area`, `subject`, `semester` (from TOPIC OUTLINE; OJT has none), `type` (`note` where none) added where missing on 398 notes (214 had no properties). Excalidraw drawings and templates untouched. Rerun is a no-op.
- Home, How To Use This Vault and Study Tracker.base rewritten for the layout (tracker now filters on `area`, has a By semester view).
- Tutor folders moved to `Desktop\...\TUTORS` (MATH / MD / PIPE TUTOR).
Checks: app data built from old and new vault compared note by note: 81 notes, same titles, same text (28 packs, 12 reviewers). Tests: test-logic 1 old failure, test-ui 395 pass and the 3 old failures (both in OPEN.md). `drill_to_md --check` all 12 current. Writing ladder rebuilt.

## 2026-11-24 (Claude Code): vault course folders flattened (John's request)
- Every course folder: packs moved out of `Reading Packs\` to the course folder itself (28 packs; the empty `Reading Packs` folders removed); `N. Course Overview` renamed `N.0 Course Overview` (Thermo 1, Thermo 2, Combustion, Fluid Machineries, Power Plant, Industrial Plant 10.0, Machine Design 1 14.0); every `<Course> - Topic List` merged into the overview as a "Topic list" section and archived. Thermodynamics 1 notes 1.1-1.8 moved from `Notes\` to the front.
- Power Plant Engineering: `9.0 Course Overview` rewritten by hand from the old overview and `PPE Index` (pack table, formula sheets, packs filed under other subjects). Kept: 9.1-9.15, `Formula Sheet`, `Geothermal and Combined Cycle - Formula Sheet`, `Images`. Archived (John: semester over): `Notes\` (midterm drills, Case 4/8 project, element notes, chimney set, bank topic notes), `Reference\`, `PPE Index`. Machine Design 1: `MD Index` archived, its pack table merged into `14.0 Course Overview`.
- App material out of the vault: 11 reviewers, 7 drill copies, 1 formula drill set and 12 `.drill.json` moved to `QBANK\QBank App\study\<course>\`. `build-data.js` reads `study` (formula sheets anywhere are reviewers; drill copies skipped); `context.py`, `writing_ladder.py`, `drill_to_md.py`, `reviewer_lint.py` read it too. Skills reading-pack-builder, reviewer-builder and helper study-writer updated and copied to `.claude`.
- Links rewritten vault-wide (100 notes); links to archived notes became plain text. Home and How To Use This Vault describe the new layout.
- Archive: `_Archive\Vault flatten 2026-11-24` (with `moves.json`), full copy of the vault before the change in `_Archive\READINGS backup before flatten 2026-11-24`. Scripts in `_Archive\Old work files\scripts-2026-11-24-vault-flatten`.
Checks: build-data 28 packs, 13 reviewers (the whole-course Formula Sheet is new on the Review tab), 12 drills (646 items); `drill_to_md --check` 12 current; test-logic 1 and test-ui 3 failures, the known ones in OPEN.md. Reviewer lint: Combined Cycle and Geothermal reviewers miss the Terms section (old, not from this change).

## 2026-11-25 (Claude Code): Power Plant formula sheets folded into the packs
- John's standing rule (formulas live in each pack's Appendix A, no standalone sheets) had been broken by the flatten of 2026-11-24, which left two sheets loose in the course folder. Fixed:
  - `Geothermal and Combined Cycle - Formula Sheet`: sections 1-5 (steam tables, device efficiencies, single-flash, condensers and wells, double-flash and binary) added to Appendix A of `9.11 Geothermal Power Plants` as A.1-A.6; sections 6-10 (Brayton, Rankine, combined-cycle link, mercury-steam, cogeneration) to Appendix A of `9.12 Combined Cycle Power Plants` as A.1-A.6; the plant-numbers table split between them.
  - `Formula Sheet` (course sheet): only the rows the packs lacked were added (9.4: general displacement with k and cylinders, BHP/IHP = BMEP/IMEP, combined thermal efficiency; 9.5: clean U, fouling, tube ID and tubes per pass). The rest was already in 9.4, 9.5 and 9.6.
  - Both sheets moved to `_Archive\Vault flatten 2026-11-24\READINGS\...\Power Plant Engineering`; pre-edit copies of the four packs in `_Archive\Vault flatten 2026-11-24\pack backups 2026-11-25`.
- `formula-sheet.drill.json` "Read more" now opens 9.11; 9.0 Course Overview, Home, How To Use, CLAUDE.md, DECISIONS, memory, QBank App README and both writing skills corrected; `test-ui.js` checks 9.11 instead of the old sheet.
Checks: build 28 packs, 11 reviewers, 12 drills; drill copies 12 current; test-logic 1 and test-ui 3 failures (the known ones in OPEN.md).

## 2026-11-25: plans for the four sampled books (Claude Code, qbank-textbook helpers, one at a time)
- Machine Design Reviewer (104 pp): 6 pages spot-checked, no label errors; 16 writer jobs, all Mode B; 0 extractor jobs.
- MD Elements 09 (329 pp, flashcard glossary): 8 pages checked, topic labels right (lesson/review labels meaningless); 5 writer jobs, Mode B; 0 extractor jobs; overlaps the Reviewer's gears and materials jobs.
- MACHINE DESIGN BOOK, Khurmi (1,251 pp): 28 pages checked; 3 clusters mislabelled (169-180, 428-440, 199-200) and chapter name at 1121; 29 writer jobs, all Mode A (the spine the other two layer onto); 2 optional extractor jobs (E1 p45, about 320 items; E2 p50, about 330 items).
- PIPE ALCO BOOK (225 pp): 8 pages checked, 5 with wrong kind (it is a problem-and-solution book, no teaching text); 20 writer jobs (17 stand-alone packs), all Mode B; 0 extractor jobs (batch 34 did it).

## 2026-11-26 (Antigravity): PIPE ALCO reading packs, additions, and drills filed
What: filed the cloud ALCO work from `QBANK\_CONTEXT\cloud-results\packs-alco\` into `READINGS\` and `QBANK\QBank App\study\` (`packs-alco\` kept intact, not deleted).
- **7 new numbered packs filed** in `READINGS\Power and Industrial Plant Engineering\` with **37 PNG images** copied into each course's `Images\` folder (0 name collisions):
  - `Thermodynamics 1\1.9 Thermodynamic Properties and Processes of Gases and Vapors.md` (fixed 3 subtopic wikilinks to existing `Notes\` titles and added `[[1.0 Course Overview]]` link).
  - `Fluid Mechanics\3.1 Fluid Statics, Flow and Pipe Losses.md`
  - `Heat Transfer\4.1 Conduction, Convection, Radiation and Heat Exchangers.md` (updated `[[Course Overview]]` to `[[4.0 Course Overview]]`).
  - `Fluid Machineries\6.1 Pumps.md`
  - `Refrigeration Systems\7.1 Vapor Compression Refrigeration.md`
  - `Air Conditioning and Ventilation\8.1 Psychrometrics and Air Conditioning Processes.md` (updated course links to `1.0`, `7.1`, `8.0`, and removed `alco_w20.py` script path references).
  - `Industrial Plant Engineering\10.2 Air Compressors.md`
- **Course overviews and Master Topic Index updated:** renamed `Course Overview.md` to `3.0`, `4.0`, `7.0`, `8.0 Course Overview.md` in those four PIPE courses, added a `Reading packs` table to each, updated `1.0`, `6.0`, `10.0 Course Overview.md`, updated the 4 overview links in `READINGS\ME BOARDS - Master Topic Index.md`, and updated 17 `Notes\*.md` backlinks across those 4 courses.
- **13 additions files hand-merged** into `5.1`, `5.2`, `6.2`, `9.2`–`9.4`, `9.6`–`9.11`, and `9.15` (examples, quick facts, short-check tables, convention flags, board traps, `sources:` frontmatter, `Appendix C` source index rows, and non-colliding footnotes).
- **11 ALCO drills filed and regenerated:** copied all 11 `.drill.json` files to `QBANK\QBank App\study\Power Plant Engineering\` (10) and `Industrial Plant Engineering\` (1); fixed stale `"reviewer"` targets in 6 files (`ipe-air-compressors-alco`, `ppe-diesel-alco`, `ppe-gas-turbine-alco`, `ppe-hydro-alco`, `ppe-geothermal-alco`, `ppe-foundations-alco`). Ran `drill_check.js` (11/11 pass, 300 draws each) and `drill_to_md.py --all` (written 27, same 12) so all `- Drill.md` copies carry full `area`, `semester`, `board-subject`, and `companion` links.
- **Writing ladder rebuilt** via `writing_ladder.py`: `QBANK\_CONTEXT\WRITING-LADDER.md` now shows 51 written packs across 12 of 40 courses (including Khurmi MD1/MD2 and PIPE ALCO), 39 lesson drills, 11 reviewers; next course is General Mathematics.
- **Checks:** `pack_lint.py --vault READINGS` on all 20 packs: 0 errors. `build-data.js`: 51 reading packs, 710 figures (37 converted, 673 up to date, 0 failed), 11 reviewers, 39 drills (1521 items), 24538 questions. `test-logic.js`: ALL TESTS PASSED. `test-ui.js`: 423 pass, 0 fail (ALL UI TESTS PASSED; an earlier chained run hit two transient async timing failures on `history.back()`, which passed standalone without code edits).




## 2026-11-26 (Antigravity): Khurmi follow-ups (MD2 numbering, Ch 8 flanged pipe joints, Ch 16 Columns)
- **Final MD2 numbering:** Renamed `Machine Design 2\Course Overview.md` to `15.0 Course Overview.md`, added the 14-pack `Reading packs` table (`15.1`–`15.14`), updated `ME BOARDS - Master Topic Index.md`, and updated the 7 `Notes\*.md` backlinks in `Machine Design 2`.
- **Ch 8 flanged pipe joints (`15.1 Pressure Vessels.md`):** Added Section 8.4 covering circular, IBR steam classes I–V, and hydraulic oval & square flanged pipe joints, Khurmi Examples 8.3–8.6 (verified in Python; flagged Khurmi's $\sqrt{d_1}$ print typo in Example 8.3), 4 cropped figures (`15.1-12` to `15.1-15`), Appendix A/C updates, and `sources:` pp. 261-280.
- **Ch 16 Columns pack (`Mechanics of Deformable Bodies\13.1 Columns and Struts.md`):** Renamed `Course Overview.md` to `13.0 Course Overview.md` (updated `ME BOARDS - Master Topic Index.md`), wrote Mode A pack from Khurmi Ch. 16 (pp. 600-620) + `topic_brief.py` board conventions (Euler, Rankine, J.B. Johnson, secant formula, piston/push/connecting rods, 5 cropped figures `13.1-01` to `13.1-05`, 5 verified worked examples, Solving Guide, Appendix A/B/C). Rebuilt `WRITING-LADDER.md` (52 packs across 13/40 courses).
- **MD1 `14.3`–`14.7`:** Checked all 5 packs; fixed 1 filler warning (`in order to` -> `to`) in `14.7 Mechanical Springs.md`; left larger Khurmi additions / Solving Guides for John's go-ahead.
- **Checks:** `pack_lint.py` 0 errors on `15.1`, `13.1`, `14.7`; `qbank_lint.py` 0 HARD violations (24,538 cards); `build-data.js` (52 packs, 719 WebP figures, 39 drills / 1521 items) and `test-logic.js` pass.


## 2026-11-26 (Antigravity): ALCO follow-ups closed (`7.2`, `6.2` Capote cites, coil bypass card)
- **New pack `7.2 Multi-Stage, Cascade, and Absorption Refrigeration.md`:** Written in `READINGS\Power and Industrial Plant Engineering\Refrigeration Systems\` from Capote & Mandawe Ch. 5 (pp. V-14 to V-25, verified from page renders) and Cengel & Boles Ch. 11, covering two-stage flash intercooling (1 and 2 evaporators), cascade & direct-contact cascade systems, air-cycle (reversed Brayton), steam-jet vacuum refrigeration, and vapor-absorption cycles ($\text{NH}_3$–$\text{H}_2\text{O}$ and $\text{H}_2\text{O}$–$\text{LiBr}$), with 6 new diagrams (`ref-06` to `ref-11`), 5 Python-verified worked examples, 6 folded self-checks, 3-Minute Solving Guide, and Appendices A–C (including Capote print-typo flags on V-16 and V-23). Updated `7.0 Course Overview.md` and rebuilt `WRITING-LADDER.md` (53 packs across 13/40 courses; next: General Mathematics).
- **Vault `6.2 Fans and Blowers.md` Capote page cites:** Verified against `Capote & Mandawe - Industrial Plant Engineering` Ch. 4 PDF text; updated `pp. 197-199` / `p. 197` / `p. 199` to `pp. IV-1 to IV-3` / `p. IV-1` / `p. IV-3`.
- **Coil bypass card (`PIPE|AERC Problem Sets|132`):** Verified in `MASTER Question Bank.xlsx`; the card asks for 8 coils in *one* row (side by side, not 8 rows in series) and is already `CONFIRMED` with key `C` (`0.80`) and a full explanation in `Basis`.
- **Checks:** `pack_lint.py` 0 errors, 0 warnings on `7.2`; 0 errors on `6.2`; `build-data.js`, `test-logic.js`, and `test-ui.js` pass.

## 2026-11-26 (Antigravity): General Mathematics reading packs (5 packs, 16 figures)
- **Written in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\General Mathematics\`:**
  - `1. Algebra and Equations.md` (12,877 words, 27 Python-verified examples, 7 self-checks, 5-pattern Solving Guide, 11 correction footnotes; 3 diagrams `1-01` to `1-03`).
  - `2. Sequences, Series, and Progressions.md` (6,661 words, Python-verified examples, 7 self-checks, 6-pattern Solving Guide, 3 footnotes; 4 diagrams `2-01` to `2-04`).
  - `3. Plane and Spherical Trigonometry.md` (11 Python-verified examples, 7 self-checks, 6-pattern Solving Guide, 7 correction footnotes; 3 diagrams `3-01` to `3-03`).
  - `4. Plane and Solid Geometry (Mensuration).md` (10,817 words, 9 Python-verified examples, 6 self-checks, Solving Guide, 5 textbook-typo footnotes; 3 diagrams `4-01` to `4-03`).
  - `5. Analytic Geometry.md` (9,142 words, Python-verified examples, 6 self-checks, Solving Guide, 10 correction footnotes; 3 diagrams `5-01` to `5-03`).
- **Sources & scripts:** Drafted from Capote & Mandawe *Complete Engineering Mathematics & Sciences* (pp. 12–92, using `gemini_draft.py` + direct PyMuPDF page renders where Gemini skipped/refused chunks) and the 5 `topic_brief.py` scans (3,042 bank cards). Helper scripts, `figures-1.md`..`figures-5.md`, and `brief-*.md` saved in `_Archive\Old work files\scripts-2026-11-26-general-math\`.
- **Vault & ladder:** Added `Reading packs` list to `General Mathematics\Course Overview.md` and rebuilt `WRITING-LADDER.md` (58 packs across 14/40 courses; next: Calculus 1).
- **Lints:** `pack_lint.py --vault READINGS --figures ...` passed with 0 errors on all 5 packs (0 warnings on packs 1–4; 3 advisory `section without a figure` warnings on pack 5); `declaude_lint.py` targeted edits applied to all 5.

## 2026-11-26 (Antigravity): Calculus 1 pack 1, Limits and Continuity
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\1. Limits and Continuity.md` (about 6,700 words, 22 worked examples all checked with sympy/Python, 7 folded self-checks, 6-pattern Solving Guide, Appendices A-C, 2 correction footnotes; 6 redrawn figures `c1-1-01` to `c1-1-06` in `Calculus 1\Images`). Spine is the roadmap section 5.1 (`_CONTEXT\ROADMAP-ENGINEERING-MATH.md`); Capote and Mandawe Ch. 7 is only a formula sheet (limits on book p. 177), so theory follows the standard first-course treatment and the board depth comes from DAY 10 lecture and take-home problems.
- **Corrections flagged:** DAY 10 Take-Home #34 prints n to 0 for (1+1/n)^n (intended infinity, e); the reviewer shorthand c/u = infinity as u to 0 has no sides. sympy returned oo for the left limit of 4^(1/x) at 0 (wrong); the pack uses 0 (checked by hand).
- **Checks:** `pack_lint.py` 0 errors, 3 warnings (links to packs 2 and 5, not written yet); `declaude_lint.py` candidates are structural (Solving Guide labels). `writing_ladder.py`, `build-data.js` run (59 packs, 747 figures); `Calculus 1\Course Overview.md` has the pack list. Scripts: `_Archive\Old work files\scripts-2026-11-26-calculus1\`.
- **Not done:** Calculus 1 packs 2 to 6. The ladder now shows Chemistry as next because Calculus 1 has one pack; John's order is still Calculus 1 first.

## 2026-11-26 (Antigravity): Calculus 1 pack 2, Differentiation Fundamentals and Techniques
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\2. Differentiation Fundamentals and Techniques.md` (10,758 words; 15 SymPy-verified worked examples across 40+ sub-parts; 7 folded self-checks; 5-pattern `Board-Exam Solving Guide (Under 3 Minutes)`; Appendices A–C; 5 footnotes; 6 Python-generated figures `c1-2-01` to `c1-2-06` in `Calculus 1\Images`).
- **Sources & scripts:** Roadmap section 5.2, `topic_brief.py` (`Calculus 1`: 860 cards), `gemini_draft.py` on Capote & Mandawe Ch. 7 (PDF pp. 93–108, 1 call, 3,629 words), and DAY 10 / DAY 11 Lecture and Take-Home problem sets. Verification script (`verify_calc1_p2.py`) and temp extracts moved to `_Archive\Old work files\scripts-2026-11-26-calculus1-p2\`.
- **Discrepancies flagged:** Capote & Mandawe p. 171 typo $f'(x)/g'(x)$ instead of $f'(t)/g'(t)$, omitted $|u|$ in $\operatorname{arcsec}/\operatorname{arccsc}$ (p. 167) and $\operatorname{csch}^{-1}$ (p. 170), DAY 10 Take-Home #58 exponent typo, and #83 denominator mismatch.
- **Checks:** `pack_lint.py --vault` 0 errors, 0 warnings; `declaude_lint.py` targeted edits (0 slop/filler/flat-certainty); `Calculus 1\Course Overview.md` updated; `writing_ladder.py` (60 packs across 15/40 courses), `build-data.js` (60 packs, 753 WebP figures, 6 converted, 0 failed), and `test-logic.js` (ALL TESTS PASSED) all pass.
- **Not done:** Calculus 1 packs 3 to 6.


## 2026-11-26 (Antigravity): Calculus 1 pack 3, Differential Geometry of Plane Curves and Foundational Theorems
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\3. Differential Geometry of Plane Curves and Foundational Theorems.md` (5 Python-generated figures `c1-3-01` to `c1-3-05` in `Calculus 1\Images`; 8 SymPy/NumPy-verified worked examples; 6 folded self-checks; 5-pattern `Board-Exam Solving Guide (Under 3 Minutes)`; Appendices A–C; 4 source-correction footnotes).
- **Sources:** Roadmap section 5.3a, `topic_brief.py` (`Differential calculus`), Capote & Mandawe Ch. 7 (pp. 173–184 rendered via PyMuPDF), and DAY 10 / DAY 11 Lecture and Take-Home PDFs (0 Gemini calls).
- **Discrepancies flagged:** DAY 11 Take-Home #68 (`y - 7` misprint for `y - 17`), DAY 11 Lecture #2 vs Take-Home #33 (`(1, 1)` not on `y^2 = 2x`; `k = 7` vs `k = 9`), DAY 11 Lecture #28 vs Take-Home #83 (`-96` vs `-92`), and Capote & Mandawe pp. 175–176 omitting `|...|` in polar/parametric curvature numerators.
- **Checks:** `pack_lint.py --vault` 0 errors, 0 warnings; `declaude_lint.py` targeted edits applied; `Calculus 1\Course Overview.md` updated; `writing_ladder.py` (61 packs across 15/40 courses) and `build-data.js` (61 packs, 758 WebP figures, 5 converted, 0 failed) pass.
- **Not done:** Calculus 1 packs 4 to 6.


## 2026-11-26 (Antigravity): Calculus 1 pack 4, Curve Sketching, Rates and Optimization
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\4. Curve Sketching, Rates and Optimization.md` (14,083 words; 7 Python-generated figures `c1-4-01` to `c1-4-07` in `Calculus 1\Images`; 10 multi-part SymPy/NumPy-verified worked examples; 7 folded self-checks; 6-pattern `Board-Exam Solving Guide (Under 3 Minutes)`; Appendices A–C; 11 source-discrepancy footnotes).
- **Sources & scripts:** Roadmap section 5.3b, `topic_brief.py` (`Calculus 1 > Differential calculus`: 860 cards), Capote & Mandawe Ch. 7 (book pp. 179–194 / PDF pp. 101–108 rendered via PyMuPDF), and DAY 10 / DAY 11 Lecture and Take-Home PDFs/extracts (0 Gemini calls). Verification (`solve_c1p4.py`), figure generator (`figs_c1p4.py`), `figures-4.md`, and `topic-brief.md` saved in `_Archive\Old work files\scripts-2026-11-26-calculus1-p4\`.
- **Discrepancies flagged:** DAY 10 Lecture #23 / DAY 11 Take-Home #7 (`(-2, 2)` open notation vs. closed `[-2, 2]`), Capote & Mandawe p. 181 (`x^3 - 3x + 6` vs. `x^3 - 3x^2 + 6`), DAY 11 Lecture #13 / Take-Home #80 (`ft3/sec` vs. `ft2/sec`), Capote & Mandawe pp. 187–194 (`#15` max vs. min fence, `#24` missing open-top, `#34` min vs. max inscribed cylinder, `#37b` half-base vs. full-base label, `#37a` cone lateral area `5R/4` vs. exact `4R/3`), DAY 11 Lecture #6 (`71.457` vs. `71.4500`), DAY 11 Take-Home #79 (`C'' = -0.04 < 0` downward cost parabola), and DAY 11 Lecture #31 (`g mi/hr` misprint and `30 deg` local-max trap vs. `90 deg` endpoint minimum).
- **Checks:** `pack_lint.py --vault READINGS --figures ...\figures-4.md` (0 errors, 0 warnings); `declaude_lint.py` targeted edits applied (83 structural/template candidates only; 0 slop/filler/chatbot/negation-first); `Calculus 1\Course Overview.md` updated; `writing_ladder.py` (62 packs across 15/40 courses), `build-data.js` (62 packs, 765 WebP figures, 7 converted, 0 failed), and `test-logic.js` (ALL TESTS PASSED) all pass.
- **Not done:** Calculus 1 packs 5 and 6.

## 2026-11-26 (Antigravity): Calculus 1 pack 5, Differentials, Newton-Raphson and Indeterminate Forms
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\5. Differentials, Newton-Raphson and Indeterminate Forms.md` (~12,095 words per `pack_lint.py`; 5 Python-generated figures `c1-5-01` to `c1-5-05` in `Calculus 1\Images`; 11 multi-part Python-verified worked examples; 7 folded self-checks; `Board-Exam Solving Guide (Under 3 Minutes)`; Appendices A–C; 4 source-discrepancy footnotes) via `study-writer`.
- **Sources & scripts:** Roadmap section 5.3c, `topic-brief.md` (`Calculus 1 > Differential calculus`), Capote & Mandawe Ch. 7 (pp. 173, 176–177), and DAY 10 / DAY 11 Lecture and Take-Home extracts. Verification (`verify_p5.py`) and figure generator (`make_figs_p5.py`) saved in `_Archive\Old work files\scripts-2026-11-26-calculus1-p5\`.
- **Discrepancies flagged:** DAY 11 Take-Home #41 prints relative error `0.0032` as "percentage error" (`0.32%`), DAY 10 Take-Home #34 prints $n \to 0$ on $(1+1/n)^n$, DAY 11 Take-Home #71 labels $(1+x)^3$ rate in `cfs`, and Capote & Mandawe p. 177 prints $\lim_{u\to 0} c/u = \infty$ without one-sided split.
- **Checks:** `pack_lint.py --vault READINGS` (0 errors, 0 warnings); `declaude_lint.py` targeted edits applied (0 slop/staging/agency/negation-first/em-dash hits); `Calculus 1\Course Overview.md` updated; `writing_ladder.py` (63 packs across 15/40 courses), `build-data.js` (63 packs, 770 WebP figures, 5 converted, 0 failed), and `test-logic.js` (ALL TESTS PASSED) all pass.
- **Not done:** Calculus 1 pack 6 (`6. Partial Differentiation`).


## 2026-11-26 (Antigravity): Calculus 1 pack 6, Partial Differentiation
- **Written:** `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Calculus 1\6. Partial Differentiation.md` (11,505 words / 12,593 tokens per `pack_lint.py`; 5 Python-generated figures `c1-6-01` to `c1-6-05` in `Calculus 1\Images`; 11 multi-part Python-verified worked examples; 6 folded self-checks; `Board-Exam Solving Guide (Under 3 Minutes)`; Appendices A–C; 1 footnote) via `study-writer`.
- **Sources & scripts:** Roadmap section 5.4, `topic-brief.md` (`Calculus 1 > Differential calculus`), Capote & Mandawe Ch. 7 (pp. 178–179 / PDF pp. 93–104; 1 `gemini_draft.py` call + PyMuPDF page renders), and DAY 10 Lecture/Take-Home extracts. Verification (`verify_calc1_p6.py`) and figure generator (`make_figs_p6.py`) saved in `_Archive\Old work files\scripts-2026-11-26-calculus1-p6\`.
- **Checks:** `pack_lint.py --vault READINGS` (0 errors, 0 warnings); `declaude_lint.py` targeted edits applied (0 filler/chatbot/em-dash/juridical/exhaustive hits); `Calculus 1\Course Overview.md` updated; `writing_ladder.py` (64 packs across 15/40 courses; next: Chemistry for Engineers), `build-data.js` (64 packs, 775 WebP figures, 0 failed), and `test-logic.js` (ALL TESTS PASSED) all pass. `test-ui.js` had 1 expected failure (`Calculus 1 row is marked as an article`) because Calculus 1 now has 6 packs instead of 0.
- **Next:** Chemistry for Engineers (Year 1, semester 1) per `WRITING-LADDER.md`.


## 2026-11-26 (Antigravity): Chemistry for Engineers reading packs (8 packs, 37 figures)
- **Written in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Chemistry for Engineers\` via parallel `study-writer` helpers:**
  - `1. Matter, Atomic Structure, Periodicity, and Chemical Bonding.md` (10,158 words; 5 figures `chem-1-01`..`chem-1-05`; 7 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `2. Chemical Equations, Stoichiometry, Gases, and Solutions.md` (10,704 words; 5 figures `chem-2-01`..`chem-2-05`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `3. Energy, Thermochemistry, and Chemical Thermodynamics.md` (8,766 words; 5 figures `chem-3-01`..`chem-3-05`; 8 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; includes IUPAC vs. ME Thermo work sign-convention flag).
  - `4. Chemical Kinetics, Equilibrium, and Acid-Base Chemistry.md` (10,753 words; 5 figures `chem-4-01`..`chem-4-05`; 8 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `5. Electrochemistry and Corrosion.md` (11,971 words; 5 figures `chem-5-01`..`chem-5-05`; 8 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; includes galvanic vs. electrolytic anode/cathode sign flag).
  - `6. Nuclear Chemistry and Radiochemistry.md` (10,405 words; 4 figures `chem-6-01`..`chem-6-04`; 7 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C; cross-linked to `[[9.13 Non-conventional and Nuclear Power Plants]]`).
  - `7. Hydrocarbons, Engineering Materials, and Fuels.md` (9,681 words; 4 figures `chem-7-01`..`chem-7-04`; 7 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C; cross-linked to `[[5.1 Fuels and Their Properties]]` and `[[5.2 Combustion and Flue Gas Analysis]]`).
  - `8. Water and Environmental Chemistry.md` (11,966 words; 4 figures `chem-8-01`..`chem-8-04`; 7 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C; cross-linked to `[[9.3 Steam Generators (Boilers)]]`).
- **Sources & errata flagged:** Built on `MESL ROADMAP.md` Section 10 (`10.1`–`10.7`), *Capote & Mandawe* Ch. 17 (book pp. 477–509, verified directly from PDF pp. 250–266 renders after Gemini returned 503), *Capote & Mandawe IPE* Ch. 11 (pp. 203–219 RA 8749 context), and the 198 bank cards' topic/trap scan (`topic_brief.py`). Flagged Capote errata including p. 486 wrong boxed molarity formulas, p. 496 omitted `Fe` in activity diagram, p. 500 "calcium nitrite" prompt vs. `Ca(NO3)2`, p. 484 `35 x 10^23`, p. 485 `27 gal`, p. 502 `4.45 mol H`, p. 504 `17 g CuO`, `0.00055 arnu`, `106` vs. `118` elements, and `Phosphorous`/`Flourine`/`Rodium`/`Indium Tn`/`Genera`/`Enthene`/`Enthyne` typos. Scripts archived in `_Archive\Old work files\scripts-2026-11-26-chemistry\`.
- **Vault, ladder & checks:** Updated `Chemistry for Engineers\Course Overview.md` and rebuilt `WRITING-LADDER.md` (72 packs across 16/40 courses; next: `Physics for Engineers 1`). `pack_lint.py --vault READINGS` passed with **0 errors, 0 warnings** on all 8 packs; `declaude_lint.py` targeted edits applied to all 8; `build-data.js` (72 packs, 812 WebP figures, 0 failed) and `test-logic.js` (ALL TESTS PASSED) pass; `test-ui.js` passed all 8 Chemistry packs (0 math/red/missing-figure errors; 2 pre-existing failures: `Calculus 1 row is marked as an article` and transient `Back from a Recents entry returns to Today`).
- **Next:** Physics for Engineers 1 (Year 1, semester 1) on a new thread.


## 2026-11-26 (Antigravity): Physics for Engineers 1 reading packs (8 packs, 40 figures)
- **Written in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences\Physics 1\` via parallel `study-writer` helpers:**
  - `1. Units, Dimensions, Conversions, and Measurement.md` (11,763 words; 5 figures `phys1-1-01`..`phys1-1-05`; 9 Python-verified examples, 7 self-checks, 4-pattern Solving Guide, Appendices A–C, 10 footnotes; covers all 122 bank cards under `Units, dimensions & conversions` + `Conversions.pdf` + `ES CONSTANTS & CONVERSIONS.pdf`).
  - `2. Vectors and Kinematics.md` (12,099 words; 5 figures `phys1-2-01`..`phys1-2-05`; 9 Python-verified examples, 7 self-checks, 6-pattern Solving Guide, Appendices A–C, 10 footnotes).
  - `3. Newton's Laws of Motion and Particle Dynamics.md` (9,891 words; 5 figures `phys1-3-01`..`phys1-3-05`; 9 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 5 footnotes; reconciles inertial centripetal force vs. D'Alembert's reversed effective force).
  - `4. Work, Energy, Power, and Linear Momentum.md` (11,537 words; 5 figures `phys1-4-01`..`phys1-4-05`; 9 Python-verified examples, 7 self-checks, 5-pattern Solving Guide, Appendices A–C, 8 footnotes).
  - `5. Rotational Motion, Static Equilibrium, Elasticity, and Gravitation.md` (12,938 words; 5 figures `phys1-5-01`..`phys1-5-05`; 9 Python-verified examples, 7 self-checks, 6-pattern Solving Guide, Appendices A–C, 7 footnotes).
  - `6. Fluid Mechanics (Physics Level).md` (12,868 words; 5 figures `phys1-6-01`..`phys1-6-05`; 8 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 14 footnotes; cross-linked to `[[3.0 Course Overview|Fluid Mechanics]]` and `[[3.1 Fluid Statics, Flow and Pipe Losses]]`).
  - `7. Oscillations, Mechanical Waves, and Sound.md` (12,971 words; 5 figures `phys1-7-01`..`phys1-7-05`; 10 Python-verified examples, 7 self-checks, 6-pattern Solving Guide, Appendices A–C, 3 footnotes).
  - `8. Heat, Kinetic Theory, and Thermodynamics (Physics Level).md` (13,532 words; 5 figures `phys1-8-01`..`phys1-8-05`; 9 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 10 footnotes; cross-linked to `[[1.0 Course Overview|Thermodynamics 1]]`, `[[4.1 Conduction, Convection, Radiation and Heat Exchangers]]`, and `[[3. Energy, Thermochemistry, and Chemical Thermodynamics]]`).
- **Sources, errata flagged & drillbank guides:** Built on `MESL ROADMAP.md` Section 11 (`11.1`–`11.7`), *Capote & Mandawe* Ch. 13/15/16 (verified directly from page renders), `Conversions.pdf`, `ES CONSTANTS & CONVERSIONS.pdf`, `LESSON-13_MECHANICS.pdf`, `LESSON-14_PHYSICS.pdf`, and the 122 bank cards (`topic_brief.py`). Flagged printed errata in `Conversions.pdf` (`1 lb = 0.138255 N`, `1 acre = 43,560 sq. yd`, `1 Pa = 1 N/mm^2`), `ES Constants` (`1 lbm = lbf`, `1 hyl = 1.055 slug`, `G` missing `kg^2`, `375°C` critical temp, `alpha` mislabeled thermal conductivity, `hf` unit `BTU/lbm-°R`), *Capote & Mandawe* (pp. 338, 340–342, 358–360, 362, 364, 370–371, 383, 404–418, 456–473), and `Lesson 14` slides. Mirrored Solving Guides into all 8 `QBank App\drillbank\units-*.json` files. Scripts/briefs/figure lists archived in `_Archive\Old work files\scripts-2026-11-26-physics1\`.
- **Vault & ladder:** Updated `Physics 1\Course Overview.md` (`subject: Physics for Engineers 1`, `Reading packs` list, and `Roadmap scope` mapping `11.1`–`11.7`) and rebuilt `WRITING-LADDER.md` (80 packs across 17/40 courses — all Year 1 Semester 1 courses complete; next: `Calculus 2`). `pack_lint.py --vault READINGS` passed with **0 errors, 0 warnings** across all 8 packs; `declaude_lint.py` targeted edits applied to all 8.
- **Next:** Calculus 2 (Year 1, semester 2) on a new thread.

## 2026-11-26 - Curated ME Board Taxonomy (MESL / PIPE / MDSP) & Vault Reorganization
What:
- Curated `MESL ROADMAP.md` (18 subjects), `PIPE ROADMAP.md` (12 subjects), and `MDSP ROADMAP.md` (12 subjects) with zero coverage regression, aligned with CHED CMO 97 s. 2017 and Philippine PRC ME Board pipelines.
- Reorganized `READINGS\`: unified `Physics 1` + `Physics 2` → `Physics for Engineers` (archived `Physics 2\` to `_Archive\Taxonomy reorg 2026-11-26\`); moved `ME Laws, Ethics, Codes and Standards` & `Basic Occupational Safety and Health` (PIPE → MESL); moved `Statics of Rigid Bodies` & `Dynamics of Rigid Bodies` (MDSP → MESL); moved `Manufacturing and Industrial Processes` (PIPE → MDSP, while absorbing continuous process-industry unit operations into `PIPE ROADMAP.md` §11.7–§11.8); promoted `Renewable Energy and Energy Management` (PIPE) and `Mechatronics Engineering` (MDSP) from `Other Subjects`.
- Updated frontmatter (`area`, `board-subject`, `subject`, `semester`) on 88 files, wikilinks on 20 files, `ME BOARDS - Master Topic Index.md`, `Home.md`, `How To Use This Vault.md`, and `WRITING-LADDER.md` (42 courses, 80 packs, next: Calculus 2).
- Updated `wiki\_articles\` (merged `Physics for Engineers.md`, renamed `Mechatronics Engineering.md`, added `Renewable Energy and Energy Management.md` & `Computer-Aided Drafting.md`; old files archived).
Checks: `pack_lint.py` 0 errors on all 8 Physics packs; `writing_ladder.py` 42 courses / 0 unplaced notes.


## 2026-11-27 (Antigravity): Calculus 2 reading packs (6 packs, 31 figures, 80,264 words)
- **Written in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)\Calculus 2\` via 6 parallel `study-writer` helpers (`ROADMAP-ENGINEERING-MATH.md` §6.1–6.6, `topic_brief.py` 318 bank cards, Capote & Mandawe Ch. 8 pp. 109–121, DAY 12 & DAY 13 Lecture/Take-Home PDFs, AERC Day 18–19, `Math_3.pdf`):**
  - `1. Foundations of Integration.md` (12,397 words; 5 figures `c2-1-01`..`c2-1-05`; 10 SymPy-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 7 footnotes).
  - `2. Techniques of Integration.md` (13,834 words; 5 figures `c2-2-01`..`c2-2-05`; 12 SymPy-verified examples, 7 self-checks, 6-pattern Solving Guide, Appendices A–C, 8 footnotes).
  - `3. Applications of Integration.md` (15,950 words; 6 figures `c2-3-01`..`c2-3-06`; 12 SymPy-verified examples, 7 self-checks, 6-pattern Solving Guide, Appendices A–C, 17 errata footnotes).
  - `4. Parametric and Polar Calculus.md` (12,104 words; 5 figures `c2-4-01`..`c2-4-05`; 9 SymPy/SciPy-verified examples, 6 self-checks, Solving Guide, Appendices A–C, 6 footnotes).
  - `5. Sequences and Infinite Series.md` (13,306 words; 5 figures `c2-5-01`..`c2-5-05`; 10 SymPy-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 4 footnotes).
  - `6. Multiple Integrals.md` (12,673 words; 5 figures `c2-6-01`..`c2-6-05`; 10 SymPy-verified examples, 6 folded self-checks, 5-pattern Solving Guide, Appendices A–C, 3 footnotes).
- **Vault, ladder & checks:** Updated `Calculus 2\Course Overview.md` (topic counts 318 + `Reading packs` table) and rebuilt `WRITING-LADDER.md` (86 packs across 18/42 courses). `pack_lint.py --vault READINGS --figures ...` passed with **0 errors, 0 warnings** across all 6 packs; `declaude_lint.py` targeted edits applied to all 6; `build-data.js` (86 packs, 883 WebP figures, 0 failed) and `test-logic.js` (ALL PASS) pass; all 6 Calculus 2 packs render cleanly in `test-ui.js` (0 math/red/missing-figure errors). Scripts/briefs/figure lists archived in `_Archive\Old work files\scripts-2026-11-27-calc2-and-card-polish\`.


## 2026-11-27 (Antigravity): Statics of Rigid Bodies reading packs (8 packs, 39 figures, 89,470 words)
- **Written in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)\Statics of Rigid Bodies\` via 8 parallel `study-writer` helpers (Mode A, Hibbeler *Engineering Mechanics: Statics* 14e Ch. 1–11 spine, layered with `MESL ROADMAP.md` §9.1–9.8, Capote & Mandawe Ch. 13 pp. 337–355, DAY 19 Lecture/Take-Home PDFs, and `topic_brief.py` 276 bank cards):**
  - `1. Force Vectors and Particle Equilibrium.md` (11,643 words; 5 figures `stat-1-01`..`stat-1-05`; 18 Python-verified examples, Solving Guide, Appendices A–C, 5 footnotes).
  - `2. Force System Resultants.md` (12,444 words; 5 figures `stat-2-01`..`stat-2-05`; 18 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C, 4 footnotes).
  - `3. Equilibrium of Rigid Bodies.md` (9,967 words; 5 figures `stat-3-01`..`stat-3-05`; 10 Python-verified examples, 7 self-checks, 5-pattern Solving Guide, Appendices A–C).
  - `4. Structural Analysis (Trusses, Frames, and Machines).md` (8,692 words; 5 figures `stat-4-01`..`stat-4-05`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `5. Internal Forces, Beams, and Cables.md` (10,928 words; 5 figures `stat-5-01`..`stat-5-05`; 12 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C, 5 footnotes).
  - `6. Dry Friction and Applications.md` (11,921 words; 5 figures `stat-6-01`..`stat-6-05`; 13 Python-verified examples, 6 self-checks, 5-pattern Solving Guide, Appendices A–C, 4 footnotes).
  - `7. Centroids, Center of Gravity, and Moments of Inertia.md` (13,983 words; 5 figures `stat-7-01`..`stat-7-05`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `8. Principle of Virtual Work and Stability.md` (9,892 words; 4 figures `stat-8-01`..`stat-8-04`; 11 Python-verified examples, 7 self-checks, 4-pattern Solving Guide, Appendices A–C).
- **Vault, ladder & checks:** Updated `Statics of Rigid Bodies\Course Overview.md` (`Reading packs` table + `Roadmap scope`) and rebuilt `WRITING-LADDER.md` (94 packs across 19/42 courses). `pack_lint.py --vault READINGS` passed with **0 errors, 0 warnings** on all 8 packs; `declaude_lint.py` targeted edits applied to all 8; `build-data.js` (94 packs, 922 WebP figures, 0 failed) and `test-logic.js` (ALL PASS) pass.
- **Next:** `Thermodynamics 1` (`1.1`–`1.8` concept notes upgrade) on a new thread.


## 2026-11-27 (Antigravity): Thermodynamics 1 reading packs (8 concept notes upgraded to full packs; 102,994 words)
- **Upgraded `1.1`–`1.8` in `READINGS\Power and Industrial Plant Engineering (PIPE)\Thermodynamics 1\` via 8 `study-writer` helpers (Mode A, Çengel & Boles *Thermodynamics: An Engineering Approach* 8e Ch. 1–8 spine, layered with `PIPE ROADMAP.md` §1.1–§1.6, Capote & Mandawe, Agulan L1.0, and `topic_brief.py` 1,718 bank cards; `1.9` ALCO board-problem pack already existed):**
  - `1.1 Introduction, Systems, and Basic Concepts.md` (11,897 words; 17 embedded figures including 11 new diagrams `1.1-01`..`1.1-11`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 4 footnotes).
  - `1.2 Temperature and the Zeroth Law.md` (8,014 words; 5 figures `1.2-01`..`1.2-05`; 5 Python-verified examples, 6 self-checks, Solving Guide, Appendices A–C, 5 footnotes).
  - `1.3 Properties of Pure Compressible Substances.md` (12,552 words; 9 figures including `1.3-03`..`1.3-06` and restored `ppe-ch01a-thermo-fig-12`/`13`; 11 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 7 footnotes).
  - `1.4 Equations of State; Ideal and Real Gases.md` (13,009 words; 5 figures `1.4-01`..`1.4-05`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `1.5 Energy, Work, Heat, and the First Law for Closed Systems.md` (15,165 words; 23 embedded figures including 6 new diagrams `1.5-01`..`1.5-06`; 19 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `1.6 First Law for Open Systems (Control Volumes).md` (12,690 words; 7 embedded figures including `1.6-01`..`1.6-06`; 13 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `1.7 The Second Law of Thermodynamics.md` (12,243 words; 7 embedded figures including `1.7-01`..`1.7-06`; 10 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C).
  - `1.8 Entropy.md` (17,424 words; 8 figures `1.8-01`..`1.8-08`; 26 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C, 4 footnotes).
- **Vault, ladder & checks:** Updated `Thermodynamics 1\1.0 Course Overview.md` (`Reading packs` table + `Roadmap scope`) and rebuilt `WRITING-LADDER.md` (102 packs across 19/42 courses). `pack_lint.py --vault READINGS` passed with **0 errors, 0 warnings** on all 8 upgraded packs (`1.1`–`1.8`); `declaude_lint.py` targeted edits applied to all 8. No `.drill.json` created (drills paused for Thermo 1).
- **Next:** `Thermodynamics 2` (`2.4`–`2.6` packs; prereq for `Power Plant Design with Renewable Energy`) on a new thread.

## 2026-11-27 (Antigravity): Prerequisite Ladder Numbering (`M` / `P` / `D`) Across All 42 Subjects
- **Renumbered all 42 `Course Overview.md` files and all 102 reading packs in `READINGS\`** into three per-board-group prerequisite ladders starting from each group's base subject upward, with letter suffixes (`A, B, C...`) for branching successors and standalone/cross-group subjects placed at their curriculum level at the end of each ladder:
  - **MESL (`M`):** `M1A` General Math, `M1B` Calc 1, `M1C` Chemistry -> `M2A` Calc 2, `M2B` Physics, `M2C` Engg Data Analysis -> `M3A` Diff Eq, `M3B` Statics, `M3C` Basic EE -> `M4A` Adv Math, `M4B` Dynamics, `M4C` Basic Electronics, `M4D` DC & AC Machinery -> `M5A` Comp Fund, `M5B` Engg Econ, `M5C` BOSH, `M5D` ME Laws -> `M6` Engg Mgmt.
  - **PIPE (`P`):** `P1` Thermo 1 -> `P2A` Thermo 2, `P2B` Fluid Mech -> `P3A` Heat Transfer, `P3B` Combustion, `P3C` Fluid Machineries, `P3D` Refrigeration -> `P4A` Renewable Energy, `P4B` Air Conditioning, `P4C` Power Plant -> `P5A` Control Engg, `P5B` Industrial Plant Engg.
  - **MDSP (`D`):** `D1` Engg Drawing -> `D2A` CAD, `D2B` Workshop -> `D3A` Machine Shop, `D3B` Mechanics of Deformable Bodies, `D3C` Vibration, `D3D` Materials Science -> `D4A` Machine Elements, `D4B` Mfg & Industrial Processes -> `D5A` Machine Design 1, `D5B` Mechatronics -> `D6` Machine Design 2.
- **Updated all references:** 144 files renamed (`42` overviews, `102` packs); `942` wikilinks updated across `244` files in `READINGS\` and `QBANK\QBank App\study\`, plus `28` `.drill.json` `"reviewer"` fields; updated `ME BOARDS - Master Topic Index.md`, `Home.md`, `MESL ROADMAP.md`, `PIPE ROADMAP.md`, `MDSP ROADMAP.md`; updated `QBank App\tools\build-data.js` and `QBank App\web\js\views.js` (`numKey`) to parse and sort `M/P/D` ladder codes.
- **Checks:** `build-data.js` (`24,537` questions, `102` reading packs, `1,001` WebP figures, `0` failed) and `test-logic.js` (`ALL TESTS PASSED`). Zero broken pack/overview wikilinks in `READINGS\`.

## 2026-11-28 Course Overview rewrite (Claude Code, cloud thread on the PC folder)
- John asked to rewrite the Course Overviews as true overviews, move non-overview content into the packs, and number them `X.X.0`. Survey found the numbering already done (`<Code>.0`, since 2026-11-27) and no lesson content in any overview, so nothing moved into packs. The non-overview parts were housekeeping ("Moved out of this folder", "Formulas folded in", "Generated 2026-07-11"), a doubled table (Thermo 1), stale question counts, and an incomplete pack list (MD1 listed 7 of 9 packs).
- Rewrote all 42 coded overviews to one layout (rule in `DECISIONS.md`, 2026-11-28), with card counts by topic from `TOPIC OUTLINE.md` and the pack that teaches each topic. Frontmatter kept as it was. No files renamed, so no links changed; all wikilinks in the new overviews resolve.
- Originals: `Desktop\ME REVIEW\_Archive\Course Overviews before rewrite 2026-11-28\<course>\`. Working copies and the generator: Project Files `overview-rewrite/`.
- Not touched: the 9 `Other Subjects` overviews (no ladder code yet). Closing check not run: overviews are `type: note/index`, which `build-data.js` skips, and the workbook and app are unchanged.

## 2026-11-29 Thermodynamics 2: pack P2A.5 (Claude Code; paused on John's request)
- Wrote `READINGS\...\Thermodynamics 2\P2A.5 Non-Reacting Gas Mixtures and Psychrometrics.md` (study-writer helper, Mode A on Cengel & Boles 8e Ch. 13-14, layered with Capote & Mandawe IPE Ch. 6; 12,557 words, 11 figures `p2a5-01`..`p2a5-11`, 20 worked examples recomputed with CoolProp; Cengel Ex. 13-3 misprint footnoted). pack_lint 0 errors 0 warnings; declauding targeted edits done. Work files: `_Archive\Old work files\scripts-2026-11-29-thermo2-P2A.5\`.
- John asked to stop after one pack. The P2A.4 (refrigeration) and P2A.6 (compressible flow) writers were stopped. Their partial work was moved out of the vault to `_Archive\Old work files\scripts-2026-11-28-thermo2-partial\` (P2A.6: an unchecked full draft, 14,570 words, plus 13 figures; P2A.4: 11 figures). Their work folders `scripts-2026-11-29-thermo2-P2A.4` and `-P2A.6` hold the extracted text and solver scripts. P2A.7 was not started.
- Updated `P2A.0 Course Overview.md` (pack table, organization, exergy pointer to P1.8) and rebuilt `WRITING-LADDER.md`. Added "Chart-reading workflow" to `CONTENT-TYPES.md`.
- Checks: qbank_lint PASS, build-data (103 packs, 1,012 figures), test-logic ALL PASS, test-ui: P2A.5 clean; 2 old known failures remain (Calculus 2 row marked as article; P1.3 KaTeX string).


## 2026-12-06 (Antigravity): Applied `PC-PENDING` and merged remote PRs #21, #23, #24
- **Applied `PC-PENDING`:** Staged 39 Claude cloud reading packs (+ 566 figures and 8 Course Overviews) applied to `READINGS\` via `APPLY-CLOUD-FILES.bat` (`605` files added, old copies archived).
- **Merged & filed PRs #21, #23, #24:**
  - PR #21: `QBank App\skills\reading-pack-builder\SKILL.md` YAML frontmatter fix.
  - PR #23 (Thermodynamics 2): Filed updated `P2A.2`, `P2A.3`, `P2A.6` and 5 PNG figures (`2.2-11`, `2.2-12`, `2.3-37`, `2.3-38`, `2.6-16`) into `READINGS\Power and Industrial Plant Engineering (PIPE)\Thermodynamics 2\` (archived replaced files to `_Archive\Replaced-by-PR23-24-2026-12-06\`). Checked `_Archive\Old work files\`; `2026-11-27` folders only held topic briefs, no partial pack drafts to merge back.
  - PR #24 (Materials Science): Filed `D3D.3`, `D3D.4`, `D3D.5` and 57 PNG figures (`4.3-*`..`4.5-*`) into `READINGS\Machine Design, Materials and Shop Practice (MDSP)\Materials Science and Engineering\`, and updated `D3D.0 Course Overview.md`.
  - PR #15 (`STUDY-ROADMAP.md`) abandoned per John; PR #22 superseded by #24.
- **Closing checks:** `writing_ladder.py` (42 courses, 23 with packs), `qbank_lint.py` (0 HARD violations, 185 tracked warnings), `build-data.js` (24,537 questions, 144 packs, 1,629 WebP figures, 39 drills, 11 reviewer notes), `test-logic.js` (ALL PASS), `test-ui.js` (only the 2 known data-only failures: `Calculus 2` row and `P1.3` KaTeX). John will run `SYNC.bat` himself.


## 2026-12-06 (Antigravity): Manufacturing and Industrial Processes (`D4B.1`–`D4B.8`)
- Wrote all 8 reading packs for `Manufacturing and Industrial Processes` (`D4B.1` through `D4B.8`) in `READINGS\Machine Design, Materials and Shop Practice (MDSP)\Manufacturing and Industrial Processes\` per `MDSP ROADMAP.md` §7.1–7.8 and `topic-brief-mfg.md` (321 bank cards), with 49 Python-generated PNG figures (`d4b-1-*` to `d4b-8-*` in `Images/`), Python-verified worked examples (`solve_d4b_1.py` to `solve_d4b_8.py` in scratch), 3-Minute Solving Guides, folded Self-checks, and Appendices A–C.
- Updated `D4B.0 Course Overview.md` and rebuilt `WRITING-LADDER.md` (`42` courses, `24` with packs).
- Fixed a footnote colon placement in `D4B.5` (`:[^plastic-formula]`) caught by `test-ui.js`.
- **Closing checks:** `qbank_lint.py` (0 HARD violations, 185 tracked warnings), `build-data.js` (24,537 questions, 152 reading packs, 1,678 WebP figures, 39 drills, 11 reviewer notes), `test-logic.js` (ALL PASS), `test-ui.js` (all 8 `D4B` packs clean with 0 math errors, 0 red, 0 missing figures, 0 raw markers; only the 2 known pre-existing failures remain).


## 2026-12-06 (Antigravity): Topic Web trial (Calculus 1 -> Calculus 2 -> Differential Equations -> Thermodynamics 1 -> Fluid Mechanics -> Heat Transfer)
- Built `QBank App\tools\rename_packs.py` (dry-run + `--apply` with `_Archive\topic-web-rename-*` backups and `QBank App\topic-web\renames.json`) and `QBank App\tools\topic_web.py` (reads pack `needs:` frontmatter and `QBANK\TOPIC WEB.md`, writes `READINGS\Topic Web Roadmap.md` and `QBank App\topic-web\order.json`).
- Ran the trial on 6 courses: renamed 36 coded files (`M1B`, `M2A`, `M3A`, `P1`, `P2B`, `P3A`) to plain topic names / `<Course> Overview.md`, updated links across 90 files, added `needs:` to all 30 trial packs, and added 9 planned `Differential Equations` topics to `QBANK\TOPIC WEB.md`.
- Generated `READINGS\Topic Web Roadmap.md`: 39 topics placed across 9 levels, 0 missing needs, 0 loops.
- Updated `build-data.js`, `store.js`, `views.js`, `ui.js`, and `reskin.js` to sort packs by `topic-web/order.json` and migrate saved reading places, recents, and pins via `renames.json`.
- **Closing checks:** `build-data.js` (exit 0: 24,537 questions, 205 primers), `qbank_lint.py` (0 HARD violations), `test-logic.js` (ALL PASS), `test-ui.js` (only the 2 known pre-existing failures).


## 2026-12-06 (Antigravity): Topic Web full rollout across `READINGS`
- Archived all 40 legacy `Notes\` topic-index folders (210 files) from `READINGS\` to `_Archive\Notes-topic-indexes-2026-12-06`.
- Ran `rename_packs.py --all --apply`: renamed the remaining 158 coded packs/overviews to plain topic titles / `<Course> Overview.md`, updated links across 237 files, backed up touched files to `_Archive\topic-web-rename-20261206-221311`, and appended all mappings to `QBank App\topic-web\renames.json`.
- Added `needs:` front matter to all remaining 122 packs and expanded `QBANK\TOPIC WEB.md` with 51 planned topics across all 18 unwritten courses.
- Rebuilt `READINGS\Topic Web Roadmap.md` and `QBank App\topic-web\order.json` via `topic_web.py`: 203 topics placed across 20 levels, 0 unplaced packs, 0 missing needs, 0 loops.
- Updated `MDSP ROADMAP.md`, `MESL ROADMAP.md`, `PIPE ROADMAP.md`, `reading-pack-builder\SKILL.md`, `study-writer.md` (synced via `sync-antigravity-config.ps1`), `test-ui.js`, and `DECISIONS.md`.
- **Closing checks:** `build-data.js` (24,537 questions, 205 primers, 152 reading packs), `qbank_lint.py` (0 HARD violations), `test-logic.js` (ALL PASS), `test-ui.js` (updated pack-order/pin/geothermal tests pass; only the 2 known pre-existing failures remain).



## 2026-12-07 (Antigravity): Industrial Plant Engineering reading packs (§11.1, §11.3–§11.8) & lesson drills
- Written in `READINGS\Power and Industrial Plant Engineering (PIPE)\Industrial Plant Engineering\` via 7 parallel `study-writer` subagents (Axler + Physical-First + Capote & Mandawe Quick Facts):
  - `Plant Site Selection, Layout, and Building Utilities.md` (8,943 words; 5 figures `ipe-layout-01`..`05`; 5 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-plant-layout.drill.json`, 34 items).
  - `Compressed Air and Industrial Gas Systems.md` (9,673 words; 6 figures `ipe-air-01`..`06`; 4 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-plant-air.drill.json`, 35 items).
  - `Industrial Water Supply, Fire Protection, and Wastewater.md` (12,495 words; 4 figures `ipe-water-01`..`04`; 6 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-water-fire.drill.json`, 34 items).
  - `Material Handling Systems.md` (8,441 words; 4 figures `ipe-mh-01`..`04`; 6 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-material-handling.drill.json`, 35 items).
  - `Industrial Energy Management and Maintenance Engineering.md` (10,509 words; 5 figures `ipe-energy-01`..`05`; 6 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-energy-maintenance.drill.json`, 34 items).
  - `Unit Operations and Industrial Process Equipment.md` (12,400 words; 7 figures `ipe-unitops-01`..`07`; 8 Python-verified examples including Capote & Mandawe dryers, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-unit-operations.drill.json`, 37 items).
  - `Major Process Industries and Industrial Plants.md` (15,583 words; 7 figures `ipe-plants-01`..`07`; 7 Python-verified examples, 7 self-checks, Solving Guide, Appendices A–C; drill `ipe-process-industries.drill.json`, 39 items).
- Updated `Industrial Plant Engineering Overview.md` and rebuilt `READINGS\Topic Web Roadmap.md` (`210` topics across `20` levels, `0` missing needs, `0` loops) and `QBANK\_CONTEXT\WRITING-LADDER.md`.
- **Closing checks:** `pack_lint.py` (0 errors, 0 warnings on all 7 packs), `declaude_lint.py` (targeted edits applied to all 7), `drill_check.js` (all 7 drills x 300 draws pass), `drill_to_md.py --all --check` (all up to date), `qbank_lint.py` (0 HARD violations, 185 tracked warnings), `build-data.js` (PASS), `test-logic.js` (PASS), `test-ui.js` (PASS).


## 2026-12-07 (Antigravity): Gemini Spark (`Task` mode) Google Drive bundle, Skills sync, and Cloud Schedule (Waves 0–3)
- **Google Drive bundle created:** `H:\My Drive\GEMINI-READING-PACKS-BUNDLE` (with `01-READING-PACKS`, `02-SKILLS`, `03-CONTEXT-AND-RULES`, `04-SOURCES`, `05-DRAFTS`, `README-START-HERE.md`, and `QUEUE.md`; initial non-source copy also at `Desktop\ME REVIEW\GEMINI-READING-PACKS-BUNDLE`). `README-START-HERE.md` directs Gemini to adopt `study-writer.md`, read every `needs:` prerequisite from `01-READING-PACKS/` or `05-DRAFTS/`, output raw Obsidian Markdown + `.webp` figures into `05-DRAFTS/`, and run a `declauding` pass.
- **Gemini Skills updated (`https://gemini.google.com/customize/skills`):** Replaced outdated PIPE-only `reading-pack-builder` with the 2026-12-06 master (`35,753` chars), and installed `declauding` (`23,701` chars) and `study-writer` (`6,966` chars).
- **Drafts checked in `05-DRAFTS\`:** 10 folders already contain drafted `.md` packs and `.webp` figures (`Machine Design 1\Introduction to Machine Design (raw).md`: `13,140` words, `pack_lint.py` 0 errors / 0 warnings; `md1-intro.drill.json`: `drill_check.js` 89 items / 300 draws all good). `Computer fundamentals` only had `.gdoc` output (mangled Obsidian callouts/YAML on `gdocs readonly pull`) and is queued for clean raw `.md` rewrite.
- **Wave 0 & Gemini Cloud Schedule:** Launched Wave 0 in Gemini `Task` mode (`Hand tools & bench work` at `/app/f48db26f53997de0`, `First-Order ODEs` at `/app/830c9fc6ec6f08b1`). Scheduled 23 `Once` tasks inside `https://gemini.google.com/scheduled` (`Wave 1` Dec 7 8:00 AM x7, `Wave 2` Dec 7 2:00 PM x7, `Wave 3` Dec 7 8:00 PM x7 finishing all priority-4 prerequisites, `Wave 4` Dec 8 2:00 AM x2), then paused per John with 17 tasks (`Wave 4` x5, `Wave 5` x7, `Wave 6` x5) remaining `PENDING` in `QUEUE.md`.

## 2026-12-07 (Antigravity): Reviewed and filed 46 Gemini reading-pack drafts from `05-DRAFTS`
- **Action:** Ran a 6-worker sharded `reading-pack-review` swarm + `finalizer` on all 46 draft folders in `h:\My Drive\GEMINI-READING-PACKS-BUNDLE\05-DRAFTS\`.
- **Fixes & Checks:** Ran `pack_lint.py` and `declaude_lint.py` on all 46 packs (fixed page-citation errors, embedded unused `.webp` figures, removed 1 em dash in YAML), ran `drill_check.js` on `cfp-computer-fundamentals.drill.json` (34 items, 300 draws PASS) and `md1-intro.drill.json` (89 items, 300 draws PASS), and filed all 46 packs + `.webp` figures into `READINGS\` and drills into `QBANK\QBank App\study\`.
- **Closing Suite:**
  - `topic_web.py`: PASS (211 topics placed on 20 levels; 0 unplaced packs, 0 missing needs, 0 loops).
  - `qbank_lint.py`: PASS (24,537 rows scanned; 0 HARD violations; 185 tracked warnings).
  - `build-data.js`: PASS (204 reading packs, 2,020 WebP figures, 47 drills / 1,824 items, 24,537 questions, 257 primers written to `web/data/`).

## 2026-12-08 (Antigravity): Reviewed and filed remaining 6 new packs + 39 retrofit packs from `05-DRAFTS`
- **6 new packs:** `Energy storage & grid integration`, `Modeling, stability & PID controllers`, `Nuclear energy & advanced reactors`, `OSH legislation, HIRAC & industrial hygiene`, `Micro-hydro, geothermal, biomass & ocean energy`, `Robotics kinematics, dynamics & control` — all passed `pack_lint.py` (0 errors, 0 warnings) and `declaude_lint.py`, filed into `READINGS\`.
- **39 retrofit packs (`- Retrofits` folders):** All 8 MD1, 14 MD2, 15 PPE, and 2 IPE retrofit packs + `.drill.json` files reviewed, fixed, and filed into `READINGS\` (old versions archived to `_Archive\`) and `QBANK\QBank App\study\`. Every `.drill.json` passed `drill_check.js`.
- **Closing Suite:**
  - `topic_web.py`: PASS (211 topics on 21 levels; 0 unplaced packs, 0 missing needs, 0 loops).
  - `qbank_lint.py`: PASS (24,537 rows scanned; 0 HARD violations; 185 tracked warnings).
  - `build-data.js`: PASS (210 reading packs, 2,029 WebP figures, 52 drills / 2,195 items, 24,537 questions, 263 primers written to `web/data/`).
