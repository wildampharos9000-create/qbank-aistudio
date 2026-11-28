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
