# Cloud results report

## Job 1: key check of flagged cards (2026-11-25)

Branch: `claude/project-thread-i1hjb0`. Folder: `_CONTEXT/cloud-results/key-check/`.

Checked 62 flagged cards plus twins: 36 verdict blocks. Keys changed 10, text corrected 16, answers corrected 3 (two-step), UNCHECKED 8 (6 new), quarantined 1, confirmed with a cleaner basis 14. Another 24 cards and the 9 repaired hole cards needed no change.

Not found: "card 1656", "+~15 more IBONG cards". Needs source: Feb 2022 Board Exam 51 (PIPE).

John to decide: the condenser-water reading (5 cards), the MDSP IBONG 1030 reversal, the superheat twins, AERC Problem Sets 305 (D only), and the misfiled AERC Day Exams 2 #107. Details in `key-check/summary.md`.

To apply on the PC: `pick.py --ids-file ids.txt`, copy `verdicts.txt` into the work folder, `apply_verdicts.py` (check), then `--apply`. Then repeat with `verdicts-step2.txt` for the three two-step cards.

## Job 2: read-only audit of the whole bank (2026-11-25)

Branch: `claude/project-thread-i1hjb0`. Folder: `_CONTEXT/cloud-results/bank-audit/` (`audit.py`, `findings.csv`, `sheet_status.csv`, `summary.md`, `make_summary.py`). Nothing in the bank was changed.

24,539 cards: 23,789 confirmed, 750 UNCHECKED, 0 UNKNOWN. 654 findings in all. Clear defects: 140 cards with two identical options, 11 cards with lost exponents ("x 106"), 14 cards with "%" for a fraction or a letter O in a number. Noisy lists (75 to 90% false positives in 20-card samples): lost degree signs 18 cards, stems ending mid-sentence 38, twins with different answers and different option sets 107. No exact twin conflicts, no missing keys, no CONFIRMED card with an empty basis. 205 cards write "oC" for °C (style only).

John to decide: whether the clear text defects go to `answer-verification` as one text-fix batch, and whether to bulk-replace "oC" with "°C".

## Job 3: two small code fixes (branch `claude/project-thread-xsbmlg`)

**3a. `QBank App/tools/gemini_parse.py`.** A piece file now counts only for the pages it really contains. When Gemini returns fewer pages than asked (for example 7 of 20), the run says so, the missing pages show as NOT_READ, and the next run asks for just those pages in pieces half the normal size. An unreadable piece file is handled the same way. `merge` is now always called for the whole book, so a `--pages A-B` run no longer leaves `MAP.md` describing only that range; the map says which range the run asked for and lists the rest as not read. As a consequence, `--split` waits until the whole book is read, even with `--pages`. Daily-limit logic, key handling and output file names are untouched. Test: `code-fixes/test_gemini_parse.py` (fake Gemini, no key, fake PDF library; 13 checks pass).

**3b. `QBank App/skills/reading-pack-builder/scripts/pack_lint.py`.** New warning for filler and self-aware wording, using the compiled rules of `declaude_lint.py` (categories filler, chatbot, self-grading, throat-clearing, humility). It skips frontmatter and code blocks, never adds an error, and does nothing if the declauding script is missing. I left out the "slop" category on purpose: it flags "leverage", which is a real mechanics word (14 of 19 hits in the first try were that). Test: `code-fixes/test_pack_lint.py`. Over all 324 notes: errors identical to the old script on every note; 5 warnings in 5 notes (4 "in order to", 1 "let me know if you'd" in `Untitled 1.md`).

**John decides:** whether `--split` should still wait for the whole book when `--pages` is used (current behaviour), and whether "slop" words should be added back for non-engineering notes.

## Job 4: why the app tests fail (diagnosis only)

File: `_CONTEXT/cloud-results/test-failures.md`. I could reproduce all four failures here by running the tests on the app code plus `app/www/data`. Three are stale tests (the 25 double-subtopic cards; 224 drill answers that are formulas, not numbers; the Subtopics picker that is now a button). One is a real app bug: `countSelection` in `store.js` counts a card filed under two subtopics twice, so the Topics axis header shows 24564 instead of 24539. Proposed fixes are in the file; no code changed.

**John decides:** whether the test fixes and the four-line `countSelection` fix go in on the PC.

## Job 5: text-fix batch from the audit findings (2026-11-25)

Folder: `_CONTEXT/cloud-results/text-fix/` (`verdicts.txt`, `ids.txt`, `calc.py`, `summary.md`, helper scripts). Nothing in the bank was changed.

328 audit cards read: 174 verdict blocks (166 CONFIRMED with fixed text, 8 UNCHECKED), 153 with no defect found, 1 skipped (IBONG PIPE 101, done in Job 1). No key changed, no card quarantined. Identical options: 139 of 140 fixed (the 140th differs only in the case of `d` and `D`); about 115 of those replace a duplicate distractor with an inferred typical wrong value, the rest are restored from twins or from the stem. Lost exponents (11) are written `10^n`, the most common form in `bank/` (235 cards against 98 with superscript digits). The `%` for a fraction cards (6) are restored from the keyed answers. Of the 18 degree-sign cards only 3 were real; the mid-word and twin lists produced 8 more real fixes (three direct-answer cards that store `50 C` for 5 °C, and so on).

John decides: whether inferred distractors are acceptable, the `10^n` form, the AERC Day Exams 2 fractions (taken from the keys), the copper-annealing twins (MD Elements 937 against 266), and the sign on ALCO Problem Sets 49. Details in `text-fix/summary.md`.

Suggested apply order on the PC: Job 1 `key-check/verdicts.txt`, then `key-check/verdicts-step2.txt`, then `text-fix/verdicts.txt` (the id sets do not overlap).

## Job 11: PIPE ALCO packs (cloud, 2026-11-25, done)

Branch `claude/project-thread-sbli5x`. Folder `packs-alco/`, laid out like the PC: `<Course>/<pack>.md`, `<Course>/Images/`, `study/<Course>/<id>.drill.json` plus the drill's Markdown copy. Source: the ALCO PIPE problem-and-solution book (no teaching text), so every job is Mode B: verified ALCO problems as worked examples, teaching spine from Capote and Mandawe where it covers the topic, otherwise standard theory marked as such. Book errors are footnoted in each file.

New packs (no number given; the PC numbers them):
- Thermodynamics 1: Thermodynamic Properties and Processes of Gases and Vapors (W1, W2). Note: Thermodynamics 1 already has packs 1.1 to 1.8, so this one is best filed as a board-problem companion (for example 1.9) or split into those packs.
- Heat Transfer: Conduction, Convection, Radiation and Heat Exchangers (W14).
- Industrial Plant Engineering: Air Compressors (W15), with drill `ipe-air-compressors-alco`.
- Fluid Machineries: Pumps (W16; the course overview lists it as 6.1).
- Fluid Mechanics: Fluid Statics, Flow and Pipe Losses (W17).
- Refrigeration Systems: Vapor Compression Refrigeration (W19).
- Air-conditioning and Ventilation Systems: Psychrometrics and Air Conditioning Processes (W20).

ALCO additions to existing packs (a note of where each block goes, then examples, quick facts, traps and convention flags; merge by hand into the vault pack):
- Combustion Engineering 5.1 and 5.2 (W3).
- Power Plant 9.2, 9.3, 9.4, 9.6, 9.7, 9.8, 9.9, 9.10, 9.11, 9.15 (W4 to W13), each with a drill `ppe-*-alco`.
- Fluid Machineries 6.2 Fans and Blowers (W16).

Not covered: W18 Elements (quick-fact source only, used inside the packs above). Two-stage, cascade and absorption refrigeration items were left for a later pack.

Open points for the PC:
- Vault pack 6.2's Capote page cites (pp. 197 to 199) do not match the Capote PDF's printed numbering (chapter pages like III-n); worth a look.
- Bank card on coil bypass ("0.8 per row, 8 rows", keyed 0.80) looks wrong: 0.8^8 = 0.168. Flagged in the air-conditioning pack's Appendix B.
- `work` scripts that checked every number are not in the repo (cloud scratch only).

## Job 6, batch 1: settle UNCHECKED cards (2026-11-25)

Folder: `_CONTEXT/cloud-results/unchecked-pass/batch-1/`. 100 UNCHECKED cards examined (the twin pairs, all problem cards of the Machine Design, Power Plant and Industrial Plant sheets and Phase 3b sheets, 8 physics theory cards). 9 now confirmed with a recompute (`verdicts.txt`), no key changed, no text corrected, 91 stay UNCHECKED (8 of them skipped because the basis names a table or assumption). The twin pairs (PIPE Bank 1611/3194, MD Terms Refresher 79 / Past Board 145) are not settleable online. Two of the nine rest on standard steel constants (Refresher Set 7 #6 and Set 9 #45). Details in `unchecked-pass/batch-1/summary.md`.

Suggested apply order: Job 1 files, `text-fix/verdicts.txt`, then `unchecked-pass/batch-1/verdicts.txt` (ids do not overlap).

## Job 6, batch 2: settle UNCHECKED cards (2026-11-25)

Folder: `_CONTEXT/cloud-results/unchecked-pass/batch-2/`. 147 UNCHECKED cards examined (Power Plant, Refrigeration, Air-conditioning pool, first 147 of 227). One block: PIPE Bank 2081, key D to B (a console air conditioner has no cooling tower). The other 146 stay UNCHECKED: stems cut off, figures missing, reviewer-only values, code provisions and rules of thumb with no source online. Details in `unchecked-pass/batch-2/summary.md`.

Suggested apply order: Job 1 files, `text-fix/verdicts.txt`, `unchecked-pass/batch-1/verdicts.txt`, then `unchecked-pass/batch-2/verdicts.txt` (ids do not overlap).

## Job 6, batch 3: settle UNCHECKED cards (cloud, 2026-11-25)

Folder: `_CONTEXT/cloud-results/unchecked-pass/batch-3/`. The last 80 UNCHECKED cards of the Power Plant, Refrigeration and Air-conditioning pool. One confirmed (PIPE Elements 12 #121, key D kept), no key changed, 79 stay UNCHECKED (wording, code and marine-practice items with no reachable source, or cut-off stems). Cards worth a look with the source page are listed in `summary.md`.

Suggested apply order: after `unchecked-pass/batch-2/verdicts.txt`, apply `unchecked-pass/batch-3/verdicts.txt` (ids do not overlap).

## Job 7: error-rate sample of CONFIRMED cards (2026-11-25)

Folder: `_CONTEXT/cloud-results/sample-check/`. Seed 20261125, 200 cards. This is a sample, not a full check. 182 right, 0 key wrong, 3 text wrong, 15 cannot verify. Error rate 3 of 185 checkable, about 1.6%, likely between 0.6% and 4.7%. The three text defects (a garbled option, a stem and option with a lost letter, a missing option B) have verdict blocks in `sample-check/verdicts.txt`. Details in `sample-check/summary.md`.

Final suggested apply order on the PC: Job 1 `key-check/verdicts.txt`, `key-check/verdicts-step2.txt`, then `text-fix/verdicts.txt`, `unchecked-pass/batch-1/verdicts.txt`, `unchecked-pass/batch-2/verdicts.txt`, and last `sample-check/verdicts.txt`. Each folder has its own `ids.txt` for `pick.py --ids-file`. No id appears in two files.

## Job 8: question-first recheck of Job 1 (cloud, 2026-11-25)

Folder `key-check-v2/`. Branch `claude/project-thread-wpo9ji` (contains fpp47y and xsbmlg). 41 verdict blocks, 11 keys changed, 8 stems reworded, 11 UNCHECKED, 1 quarantined. Details in `key-check-v2/summary.md`.

Order for John's PC: (1) `pick.py --ids-file key-check-v2/ids.txt`, then `apply_verdicts.py` with `key-check-v2/verdicts.txt` (it replaces `key-check/`; apply nothing from `key-check/`). The three "problem solving" cards (Ref Prob 99, MDSP IBONG 860, 861) become direct-answer cards in that pass; a second pick and apply with `verdicts-step2.txt` finishes them. (2) Then the Job 9 code change, then build and tests.

## Job 9: card counting fix and three out-of-date tests (cloud, 2026-11-25)

Files changed (only those `test-failures.md` names): `QBank App/web/js/store.js`, `QBank App/tools/test-logic.js`, `QBank App/tools/test-ui.js`.

- `store.js`, `countSelection` (about line 322, 5 lines changed): each node now builds a Set of its eligible card ids (own plus its children's sets) and stores `set.size`, so a card filed under two subtopics counts once. The Topics header should show 24,539, not 24,564.
- `test-logic.js` (4 lines added, 2 removed in the tree walk): "no question appears twice" now counts a card once per topic (own ids plus subtopic ids in a Set).
- `test-ui.js` (3 lines): drill answers accept a finite number or a non-empty string, label still required; the editor test expects 2 selects and one `.fu-multi` row.

Tests run in a scratch copy of `QBank App/web` with the published data in `app/www/data` and jsdom installed (no `build-data.js`, no sync, no workbook): `test-logic.js` ALL TESTS PASSED (0 failures), `test-ui.js` ALL UI TESTS PASSED, including "axis header shows the live total". Not run: lint, build, `node` tests that need a rebuild of app data from the workbook, and the Python tests; John's PC runs the closing sequence.

## Job 6, batches 4 to 7: the last 409 UNCHECKED cards (cloud, 2026-11-25, branch `claude/project-thread-1mgz2s`, PR #7)

Folders: `unchecked-pass/batch-4/` to `batch-7/`, each with `verdicts.txt`, `ids.txt`, `examined.txt`, `notes.md`, `summary.md` and the per-page `calc.py` files. `unchecked-pass/pages.py` made the batches (it skips every earlier `ids.txt` and `examined.txt`, plus batch 3 from PR #6, copied here as `batch3-examined.txt`). `unchecked-pass/vcheck.py` stands in for `apply_verdicts.py` check mode in the cloud; all four files pass it. Each page was checked by a qbank-checker helper following the verification skill (question first, then key, numbers in Python) and reviewed here.

| Batch | Examined | Blocks | Confirmed | Keys moved | UNKNOWN |
|---|---|---|---|---|---|
| 4 (77 problem cards first) | 100 | 56 | 39 | 7 | 15 |
| 5 | 100 | 16 | 8 | 3 | 7 |
| 6 | 100 | 10 | 10 | 2 | 0 |
| 7 | 109 | 26 | 19 | 5 | 6 |
| Total | 409 | 108 | 76 | 17 | 28 |

The other 301 cards stay UNCHECKED: reviewer tables, Philippine Mechanical Code or PSME text, and maker terms that could not be found online. This closes the UNCHECKED pool: every UNCHECKED card in the bank has now been examined once by a cloud batch.

Apply on the PC after batch 3 (PR #6): `batch-4/verdicts.txt`, `batch-5`, `batch-6`, `batch-7`, one at a time with `pick.py --ids-file <batch>/ids.txt` then `apply_verdicts.py`. Ids do not overlap with earlier files. If check mode refuses a block, settle it on the PC; known edge: PtPx 2 #17 (batch 4) also sets Type to Direct answer, because it has no options. Cards to look at first are listed in each batch's `summary.md` ("Keys moved" and "Worth a look"). Follow-up not in any batch: twin PIPE Problems 4 #26 needs the same pump-efficiency fix as PIPE ALCO Book 165.

## Second check of the 178 generated drill problems: DONE (Antigravity, 2026-11-26)

All 219 items in `drill-recheck/items.json` (208 generated + 11 fixed across `units-*` and `md1-*`) were independently solved in Python (`page-1` to `page-4`, `calc.py` + `findings.md`, compiled in `drill-recheck/summary.md`): **0 arithmetic mismatches** (all 219 match within tolerance). **16 range/variety fixes** proposed (8 range/physics/geometry guards in `units-gc|d4`, `units-machine-design|e4, x1`, `md1-fasteners|e4, FA5`, `md1-power-screws|x1`, `md1-springs|e6`, `md1-tolerances|d2`; 8 low-variety `distinct300 < 10` items). `drillbank/*.json` not edited yet.

## Job 10: Khurmi reading packs, Machine Design 1 and 2 (cloud, 2026-11-25, done)

Branch `claude/project-thread-sbli5x`. Folder `packs-khurmi/`, laid out like the PC: `Machine Design N/<pack>.md`, `Machine Design N/Images/`, `study/Machine Design N/<id>.drill.json` plus the drill's Markdown copy, `_work/figures-<n>.md`.

Scope: Khurmi chapters that already have an MD1 pack (14.3 shafts, 14.4 keys, 14.5 screws, 14.6 power screws, 14.7 springs) were not rewritten. New MD1 packs: 14.8 Variable Stresses and Fatigue (Ch 6), 14.9 Cotter and Knuckle Joints (Ch 12). Machine Design 2 packs are numbered 15.x (PC may renumber): 15.1 Pressure Vessels (Ch 7, 8), 15.2 Riveted, 15.3 Welded, 15.4 Levers, 15.5 Flat Belts, 15.6 V-belt, Rope and Chain, 15.7 Flywheels, 15.8 Clutches, 15.9 Brakes, 15.10 Sliding Bearings, 15.11 Rolling Bearings, 15.12 Spur Gears, 15.13 Helical, Bevel and Worm Gears, 15.14 IC Engine Parts.

Done: 14.8, 14.9 and 15.1 to 15.14, each with drill, drill .md and figure list; lint clean apart from expected unresolved-link and section-without-figure warnings. Book errors found are footnoted in each pack (for example Ex 18.11, 21.1, 22.10, 27.3, 27.6, 28.4, 30.3, 32.3, 32.5, 32.7, 32.8).

New tasks found (not done):
- Khurmi Ch 8 flanged pipe joints is not covered by 15.1.
- Khurmi Ch 16 Columns has no pack.
- Possible Khurmi additions to the existing MD1 packs 14.3 to 14.7 (examples and board traps they lack).
- Khurmi chapters that belong to other courses were skipped.
- PC to decide the final numbering of the Machine Design 2 packs (15.x used here).

To file on the PC: copy each pack and its Images into READINGS\<course>\, and the study files into QBank App\study\<course>\. No drillbank file exists for these topics, so no solvingGuide mirror was made.

## Job 12: Thermodynamics 2 packs P2A.4, P2A.6, P2A.7 (cloud, 2026-11-29, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-thermo2/Thermodynamics 2/` (packs and `Images/`), plus `packs-thermo2/OVERVIEW-ROWS.md` (rows for `P2A.0 Course Overview.md`).

- P2A.4 Refrigeration and Heat Pump Cycles: about 12,900 words, 16 figures. Mode B; Cengel 8e Ch. 11 cited by section with start pages from the book's contents (the chapter body was not readable in the cloud), so the worked examples are original numbers. R-134a values from CoolProp (third-digit differences from Cengel tables A-11 to A-13).
- P2A.6 Introductory Compressible Flow: about 13,200 words, 15 figures. Mode A on Cengel Ch. 17 text (Drive). All 13 Cengel examples reproduced in Python; steam nozzle critical ratio flagged (Cengel 0.576 vs board 0.577).
- P2A.7 Thermodynamic Property Relations: about 7,600 words, 8 figures. Mode A on Cengel Ch. 12 (pp. 655-681).
- Lint: 0 errors on all three (one "section without figure" warning on P2A.6). No em dashes. Links resolve against the vault copy.

The PC also holds partial drafts of P2A.4 and P2A.6 from 2026-11-28 (`_Archive\Old work files\scripts-2026-11-28-thermo2-partial\`); they were not reachable from the cloud. Compare and keep the better parts when filing.

To file on the PC: copy the three packs and their Images into `READINGS\Power and Industrial Plant Engineering (PIPE)\Thermodynamics 2\`, apply `OVERVIEW-ROWS.md`, run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).

## Job 13: Fluid Mechanics packs P2B.2 to P2B.8 (cloud, 2026-11-29, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-fluid-mechanics/Fluid Mechanics/` (seven packs, 95 figures in `Images/`), plus `OVERVIEW-ROWS.md` for `P2B.0 Course Overview.md`. P2B.2 to P2B.5 were already merged in PR 8; P2B.6 to P2B.8 come in the next PR.

Packs, one per PIPE ROADMAP section 3.1 to 3.7: P2B.2 Fluid Properties and Fundamentals, P2B.3 Fluid Statics, P2B.4 Fluid Kinematics, Bernoulli, Energy and Momentum, P2B.5 Dimensional Analysis and Similitude, P2B.6 Pipe Flow, Losses and Networks (Colebrook iterated for every turbulent example), P2B.7 External Flow, Boundary Layers, Drag and Lift, P2B.8 Open Channel Flow and Flow Measurement. About 8,800 to 12,600 words each.

Sources: Mode B. Hibbeler, Fluid Mechanics in SI Units 2e is a 189 MB PDF that the cloud could not open, so Hibbeler and Cengel & Cimbala are cited by chapter only (Appendix C says so). The PIPE Reviewer Day 5 lesson text (Drive) is cited by page; its misprints are footnoted. Typical values (roughness, K, n, Cd) are textbook-typical and not looked up page by page.

Checks: pack_lint 0 errors on all seven (remaining warnings: P2B.5 "the model" phrasing false positives for scale models, two P2B.8 sections without a figure); no em or en dashes; all 95 images present; every wikilink resolves against notes/ or the new packs. Worked numbers checked in Python by the writers.

To file on the PC: copy the packs and Images into `READINGS\Power and Industrial Plant Engineering (PIPE)\Fluid Mechanics\`, apply `OVERVIEW-ROWS.md`, add Hibbeler page numbers if wanted, run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).

## Job 14: Fluid Machineries packs P3C.3 to P3C.6 (cloud, 2026-11-29, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-fluid-machineries/Fluid Machineries/` (four packs, 43 new figures in `Images/`), plus `OVERVIEW-ROWS.md` for `P3C.0 Course Overview.md`.

Packs: P3C.3 Turbomachinery Fundamentals, P3C.4 Positive Displacement Pumps, P3C.5 Hydraulic Turbines, P3C.6 Compressors. About 9,800 to 11,200 prose words each (the linter counts 13,000 to 16,000 with math).

Sources: Capote IPE and ALCO (text layers from the Drive copy) cited by page; worked ALCO and Capote items re-solved in Python. Turbomachinery theory (Euler, slip, Thoma, specific-speed ranges) comes from standard texts (Cengel & Cimbala Ch. 14, Hibbeler Ch. 14) cited by chapter only, which Appendix C says.

Source conflicts flagged in the packs: ALCO Hydro No. 13 multiplies by hydraulic efficiency for "effective head" while IBONG PIPE divides (34.72 m against 43.10 m); ALCO jet-count key ignores wheel efficiency; Capote Problem 31 rounds a factor (780.39 against 781.9); P3C.1 prints 2733 for the US-to-dimensionless specific-speed factor where 2734 is computed.

Checks: pack_lint 0 errors on all four (warnings: "the model" false positives in P3C.3, three P3C.4 sections without a figure); no em dashes; all images present except `pump-06-affinity-laws.png`, which P3C.3 reuses from the vault.

To file on the PC: copy the packs and Images into `READINGS\Power and Industrial Plant Engineering (PIPE)\Fluid Machineries\`, apply `OVERVIEW-ROWS.md`, run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).

## Job 15: Mechanics of Deformable Bodies packs D3B.2 to D3B.9 (cloud, 2026-11-29, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-deformable-bodies/Mechanics of Deformable Bodies/` (eight packs, 111 figures in `Images/`), plus `OVERVIEW-ROWS.md` for `D3B.0 Course Overview.md`.

Packs, one per MDSP ROADMAP section 3.1 to 3.8: D3B.2 Stress, Strain and Mechanical Properties; D3B.3 Axial Loading; D3B.4 Torsion; D3B.5 Bending; D3B.6 Transverse Shear; D3B.7 Combined Loadings and Thin-Walled Pressure Vessels; D3B.8 Stress and Strain Transformation; D3B.9 Deflection of Beams. About 9,300 to 13,800 words each by the lint count (math included).

Sources: Khurmi & Gupta, Machine Design, Ch. 4 Simple Stresses and Ch. 5 Torsional and Bending Stresses (text layer from the Drive copy), cited by printed page; every Khurmi example used was re-solved in Python and the book errors are footnoted (for example Ex. 4.10 percent elongation, Ex. 5.2 twist, Ex. 5.27 I-section moment of inertia, and Art. 5.14 distortion-energy formula printed with the Tresca factor). Topics Khurmi does not cover (transverse shear distribution, shear center, Mohr's circle, rosettes, deflection methods, thin vessels, composite and curved beams) come from Hibbeler, Pytel & Singer, Gere and Timoshenko, cited by chapter only (Appendix C says page numbers were not checked).

Checks: pack_lint 0 errors and 0 warnings on all eight; no em dashes; all 111 images present; wikilinks to D5A.* and M3B.* resolve against notes/. Worked numbers checked in Python by the writers.

To file on the PC: copy the packs and Images into `READINGS\Machine Design, Materials and Shop Practice (MDSP)\Mechanics of Deformable Bodies\`, apply `OVERVIEW-ROWS.md`, run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).

## Job 16: Machine Elements packs D4A.1 to D4A.5 (cloud, 2026-11-30, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-machine-elements/Machine Elements/` (five packs, 75 figures in `Images/`), plus `OVERVIEW-ROWS.md` for `D4A.0 Course Overview.md`.

Packs, one per MDSP ROADMAP section 8.1 to 8.5: D4A.1 Mechanisms, Linkages and Mobility; D4A.2 Position, Velocity and Acceleration Analysis; D4A.3 Cams and Followers; D4A.4 Gears and Gear Trains; D4A.5 Force Analysis, Balancing and Flywheels. About 11,700 to 12,000 words each by the lint count.

Sources: Mode B. John's Drive copy holds no kinematics-of-machinery textbook, so Norton, Uicker et al., Myszka and Khurmi & Gupta (Theory of Machines) are cited by chapter only (Appendix C says so). Paged sources used: Faires, Solution to Problems on Design of Machine Elements (text layer, PDF pages) in D4A.4 and D4A.5, and the Francis "MDSP Practice Problems 1" review set (numbered items, no pages).

Key checks against Francis (footnoted in the packs): No. 36 key 23.97 deg does not reproduce (data give 21.94 deg); No. 39 key 486.66 lb against a computed 490.2 lb (option b); No. 44 key (c) is wrong, arctan(14/42) = 18.43 deg (option a); Nos. 34 and 35 reproduce only when the rim is taken as W/1.1.

Checks: pack_lint 0 errors on D4A.4 and D4A.5. D4A.1 to D4A.3 each show one error, "no slide/page citations found", because their only sources are chapter-cited textbooks; no page was invented. Remaining warnings are sections without a figure. No em dashes; all 75 images present; wikilinks resolve against notes/ and the new packs.

To file on the PC: copy the packs and Images into `READINGS\Machine Design, Materials and Shop Practice (MDSP)\Machine Elements\`, apply `OVERVIEW-ROWS.md`, add textbook page numbers if a kinematics book is at hand (this clears the three lint errors), run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).

## Job 17: Engineering Economics packs M5B.1 to M5B.5 (cloud, 2026-11-30, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-engineering-economics/Engineering Economics/` (five packs, 79 figures in `Images/`), plus `OVERVIEW-ROWS.md` for `M5B.0 Course Overview.md`.

Packs, one per MESL ROADMAP section 15.1 to 15.5: M5B.1 Time Value of Money, Interest and Cash Flow Equivalence; M5B.2 Evaluating Engineering Alternatives; M5B.3 Depreciation, Depletion and Taxes; M5B.4 Replacement, Breakeven and Risk; M5B.5 Financial Accounting and Capital Financing. About 11,900 words each by the lint count.

Sources: Mandawe & Capote, Engineering Mathematics and Sciences reviewer, Engineering Economy chapter (text layer from the Drive copy, printed pp. about 325 to 336, PDF pp. 169 to 179), cited by page; its printed PW inflow P506,370 is P507,440 when recomputed (footnoted). Topics it does not cover come from Blank & Tarquin, Sullivan et al. and Sta. Maria, cited by chapter only. The 25 % Philippine corporate tax rate (CREATE Act) is stated from memory and web summaries, not a staged statute.

Checks: pack_lint 0 errors and 0 warnings on all five (with notes/ as vault); no em dashes; all 79 images present. Every worked number checked in Python by the writers. No drill (Engineering Economics is not a drill subject).

Bank keys to look at (found by the writers while scanning; bank not edited; the first and the bond YTM item were re-checked in Python by the main thread):

- AERC Problem Sets|504 (5.5% compounded daily, P7,000 due in 5 yr): key B P5,356 is the annual-compounding value; daily gives P5,317 (checked in Python). Card basis line already notes it. Not changed.
- From M5B.4 writer (not independently re-checked): inflation-adjusted rate convention split. Multiply (1+i)(1+f): AERC Problem Sets 490, 508, 509, 536; AERC Day Exams 332; Prime Coaching 93, 96, 97; Weekly Exam 5|52; Refresher Set 11|29. Divide: Day Problems 1764, AERC Problem Sets 553.
- Break-even rounding: Problem 1|207 key 222,223 vs exact 221,311; Day Problems 1873 key 2368 (2369 if rounded up); Prime Coaching 30 key 6400 vs 6,429 (nearest option).
- Day Problems 1827: answer text unit label "Php 2,200.00/unit" on a fixed cost (value right, label wrong).
- From M5B.3 writer: Prime Coaching 73 / Day Problems 532 (MACRS, 50,000 over 10 years) computes 18,432 against option 18,500; the card basis says P18,430. Day Problems 1862: basis 183,897 against option 183,892. Mandawe p. 332 prints PW inflow P506,370; recomputed P507,440 (footnoted in pack).
- From M5B.2 writer: MESL|AERC Handouts MESL|133 keyed 1.83 (modified B/C per Mandawe) while conventional B/C gives 1.45 (option C); siblings 36, 98, 612 use conventional, so this is a convention split. MESL|MESL 5|40 keyed P7,164.37 vs exact P7,157.44. MESL|Day Problems|1823 keyed 2.16 yr vs 2.17 (table) / 2.15 (closed form).
- From M5B.5 writer: Day Problems 1849 (P1,000,000 bond, 3.5%, 15 yr, sold at 80%) keyed 4.375% (coupon over price); yield to maturity is 5.49% (checked in Python). Day Problems 1874 (3%, sold at 95%) keyed 3%; current yield 3.16%, YTM 3.43%. Problem 3|80 stem wording inconsistent (12 dividends, final at year 10) though key P1,129.69 reproduces the literal reading. Day Problems 1843 sinking-fund stem cut off in the bank.

To file on the PC: copy the packs and Images into `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)\Engineering Economics\`, apply `OVERVIEW-ROWS.md`, run `writing_ladder.py`, then lint, build and tests. The bank items above can go to a `verification` pass.

## Job 18: Engineering Management packs M6.1 to M6.5 (cloud, 2026-11-30, done)

Branch `claude/project-thread-snoq7y`. Folder `packs-engineering-management/Engineering Management/` (five packs, 94 figures in `Images/`), plus `OVERVIEW-ROWS.md` for `M6.0 Course Overview.md`.

Packs, one per MESL ROADMAP section 16.1 to 16.5: M6.1 Foundations of Engineering Management; M6.2 Decision Making and Planning; M6.3 Organizing, Staffing and Leading; M6.4 Controlling and Project Management; M6.5 Managing Engineering Operations and Innovation. About 10,900 to 12,000 words each by the lint count.

Sources: no engineering management textbook text is on the Drive copy, so these are Mode B packs, cited by chapter only (Morse & Babcock; Robbins & Coulter; PMI PMBOK Guide; Heizer & Render; Stevenson; Taha). Appendix C of each pack says page numbers were not checked. RA 8293 terms for patent, utility model, industrial design and trademark were checked against the statute text; copyright terms came from a secondary source.

Checks: pack_lint shows only the accepted "no slide/page citations found" error on each pack (one extra warning on M6.1: a short dates list has no figure). No em dashes. Every worked number checked in Python by the writers. No drill (not a drill subject).

Bank notes (bank not edited):

- The bank holds almost no management-theory, project-scheduling or quality cards, so the Solving Guides rest on standard board treatment for those parts. The real management cards are labor terms and business forms.
- MESL Elements 1268 (minimum incorporators, keyed 5): follows the old Corporation Code; RA 11232 (2019) allows as few as 2. Dated, not wrong for the old law.
- MESL Elements 1227 ("highest position in the corporation", keyed Chairman of the Board): arguable.
- PIPE Bank 2746: stem fused from two questions (fire prevention plus another).
- Engineering Management.json index 30 (speed of sound): stem says "all of the following properties" with no "except", though key D only fits an except item.
- MESL ECON Elements 3 ("accounting term that represents an inventory account adjustment", keyed Cost of goods sold): not confirmed either way.
- Misfiled under Management & organization / Network Scheduling (thermo, fluid or maintenance cards): PIPE Bank 1-2399 ids 20, 445, 476, 563, 570, 573, 643, 696, 1238, 1270, 1323, 1567, 2094, 2362, 2367, 2745, 2746, 3288, 3429. These can go to a `topic-tagging` pass.
- A writer reported MESL Elements 1183 (non-union plant) as keyed Closed shop; the main thread checked the bank and it is keyed B Open shop, so no change is needed.

To file on the PC: copy the packs and Images into `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)\Engineering Management\`, apply `OVERVIEW-ROWS.md`, run `writing_ladder.py`, then lint, build and tests.

## Handover to Antigravity (cloud, 2026-12-01, done)

John asked for a complete handover of the project to Antigravity. Written to `_CONTEXT/ANTIGRAVITY-HANDOVER/` (index in its `README.md`), with a copy on Google Drive in `ME REVIEW/ANTIGRAVITY-HANDOVER (copy of GitHub, 2026-12-01)`. Also updated at John's request: `HANDOFF.md` (new entries, note for the other tool, stale skill-swap note removed), `START-HERE.md` (one row), `AGENTS.md` (read-first pointer). PC step: paste `ANTIGRAVITY-HANDOVER/PC-RULEBOOK-UPDATES.md` into `Desktop\ME REVIEW\AGENTS.md`.

## Antigravity cloud handover setup (cloud, 2026-12-02, done)

Branch: `antigravity/handover-setup-2026-12-02`.

- Installed all 7 QBank skills (`card-builder`, `declauding`, `question-extraction`, `reading-pack-builder`, `reviewer-builder`, `topic-tagging`, `verification`) into Antigravity.
- Fixed a YAML frontmatter syntax error on line 3 of `QBank App/skills/reading-pack-builder/SKILL.md` (quoted `description` because of an unquoted colon in `in use: every pack`), which had prevented Antigravity from loading that skill.
- Verified cloud toolchain (`python3`, `matplotlib`, `scipy`, `CoolProp`, `pymupdf`, `openpyxl`, `PIL`, `node` v22.23.5), Google Drive read-only access to `ME REVIEW`, `bank/*.json` (39 files, 24,537 cards), and `node tools/test-logic.js` against published `app/www/data` (ALL TESTS PASSED).
- Cloud note on helpers: `QBank App/agents-antigravity/*.md` files list PC tool names (`read_file`, `write_file`, `edit_file`, `search_web`), which Antigravity Cloud rejects (`no tool converter registered for read_file`). Left untouched so PC Antigravity is not affected; cloud sessions can define runtime helpers with `define_subagent` when needed.

## Thermodynamics 2 reading packs: missing items finished (cloud, 2026-12-02, done)

Branch `antigravity/thermo2-finish`. Folder `packs-thermo2-finish/Thermodynamics 2/` (updated `P2A.2`, `P2A.3`, `P2A.6` and 5 new PNG figures in `Images/`).

All 6 Thermodynamics 2 packs (`P2A.2` to `P2A.7`) were already written (`P2A.1` Exergy is covered in `P1.8 Entropy`). What was missing on the existing packs:

- `P2A.2 Gas Power Cycles.md`: added `Board-Exam Solving Guide (Under 3 Minutes)` (5 patterns grounded in the 298 bank cards), 5 `> [!tip] Quick fact` callouts, 2 missing figures (`2.2-11-reciprocating-geometry.png` in Section 1.1, `2.2-12-octane-cetane-scales.png` in Section 7), and cleaned the Section 1 comma-clause header.
- `P2A.3 Vapor and Combined Power Cycles.md`: added `Board-Exam Solving Guide (Under 3 Minutes)` (4 patterns grounded in the 101 bank cards), 4 `> [!tip] Quick fact` callouts, 2 missing figures (`2.3-37-carnot-vs-rankine-ts.png` in Section 2, `2.3-38-combined-brayton-rankine.png` in Section 9.3), and tightened Trap 1 cadence.
- `P2A.6 Introductory Compressible Flow.md`: added the missing Section 10 figure (`2.6-16-plant-compressible-map.png`).

Checks: `pack_lint.py --vault` passes with **0 errors, 0 warnings** on `P2A.2`, `P2A.3`, and `P2A.6` (matching `P2A.4`, `P2A.5`, and `P2A.7`). No drill (Thermodynamics 2 is not a drill subject).

To file on the PC: copy the 3 updated packs and 5 new figures from `_CONTEXT/cloud-results/packs-thermo2-finish/Thermodynamics 2/` into `READINGS\Power and Industrial Plant Engineering (PIPE)\Thermodynamics 2\`, then run `writing_ladder.py`, lint, build, and tests.

## Job 19: Materials Science packs D3D.3 to D3D.5 (cloud, 2026-12-02, done)

Branch `antigravity/materials-science-packs`. Folder `packs-materials-science/Materials Science and Engineering/` (completing the set alongside D3D.1 and D3D.2 from PR 17; 57 new figures for D3D.3 to D3D.5 in `Images/`, 87 total in the folder), plus `OVERVIEW-ROWS.md` for `D3D.0 Course Overview.md`.

Packs finished (MDSP ROADMAP 4.3 to 4.5, Mode B):
- `D3D.3 Mechanical Properties, Dislocations and Strengthening.md` (10,245 words, 21 figures `4.3-01` to `4.3-21`, 14 Python-verified worked examples in `_work/d3d3/solve.py`).
- `D3D.4 Phase Diagrams, Phase Transformations and Heat Treatment.md` (11,935 words, 16 figures `4.4-01` to `4.4-16`, 13 Python-verified worked examples in `_work/d3d4/solve/s01.py`).
- `D3D.5 Engineering Materials and Corrosion.md` (11,947 words, 20 figures `4.5-01` to `4.5-20`, 11 Python-verified worked examples in `_work/d3d5/solve.py`).

Sources: Mode B (no materials science textbook text on Drive). Standard texts (Callister & Rethwisch, Askeland, Smith & Hashemi, Faires, ASM Handbook) are cited by chapter title only; Appendix C of each pack notes that page numbers were not checked in the cloud.

Checks: `pack_lint.py` shows only the accepted `no slide/page citations found` error on each of D3D.3 to D3D.5 (0 image, math, or footnote warnings; only the 2 cross-course links to `M1C.0` and `D3B.2` when linted against `packs-materials-science`, which exist in `notes/`). `declaude_lint.py` targeted edits applied; 0 em dashes in all three packs.

Bank notes recorded in `packs-materials-science/_work/card-findings.md` (not edited in `bank/`):
- `MD|MD Terms Refresher|54` (mild steel UTS > UCS), `MD|MD Elements & MCQ|922` (Curie temperature 723 deg C vs 768-770 deg C), `MD|MD Elements & MCQ|969, 970, 808, 912` (decimal vs percent transcription), `MD|Pang Malakasang MD Elements 08|4` (white cast iron tensile/compressive strength swapped) and `3` (cementite iron keyed as malleable instead of white cast iron), `MD|MD Elements & MCQ|1007` (graphite keyed as best conductor), `MD|MDSP IBONG|887` (`Ax7XXX` typo).

To file on the PC: copy D3D.3 to D3D.5 and `Images/4.3-*`, `4.4-*`, `4.5-*` into `READINGS\Machine Design, Materials and Shop Practice (MDSP)\Materials Science and Engineering\`, apply `OVERVIEW-ROWS.md` to `D3D.0 Course Overview.md`, run `writing_ladder.py`, then lint, build and tests. No drill (not a drill subject).
>>>>>>> origin/antigravity/materials-science-packs
