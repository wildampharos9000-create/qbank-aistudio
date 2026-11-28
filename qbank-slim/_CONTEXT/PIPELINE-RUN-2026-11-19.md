# Pipeline run 1 (started 2026-11-19): everything in SOURCES\To extract

John's canvas workflow, run from Phase 1 on all sources (including what was wrongly filed under `Reference` and the books added on 2026-11-19). One phase step per thread. Tick each step when done.

Book rule (John, 2026-11-19): published study textbooks (Cengel and Boles, Holman and the like) give lesson material and the topic structure only, no cards. Board review books (Capote, Mandawe and the like) give lesson material (mostly summarized equations) and questions.

## Phase 1: identification (done 2026-11-19, no Gemini, no Claude reading; kinds and routes below are GUESSES from names and sample pages, confirmed or corrected in Phase 2)
Program: `QBank App\tools\phase1_inventory.py` (corrections in `QBank App\phase1-overrides.json`, kept for every later run). Output: `SOURCES\To extract\_READ\PHASE1.md` (summary and one row per source), `phase1.json`, and free chapter lists in `_READ\toc\` (24 books and handouts with their own bookmarks).

What is waiting (218 units; a photo folder counts as one unit):

| Group | Units | Pages | Gemini calls | Next |
|---|---|---|---|---|
| Textbooks (Cengel and Boles x2, Cengel intro, Holman, Venkateshan, Schobeiri, Qiu, Kohler, Arora, Theraja, Faires, Sta. Maria) | 13 | 13,543 | 0 | chapter lists (free) -> topic map; pages read only when a pack needs them |
| Board review, text (MD Elements decks, MD Foundation 1, PIPE ALCO Book, ALCO and AERC text handouts, Bluebook, MD Exam 1, Machine Design Reviewer...) | about 30 | about 3,700 | 0 | reading program, then extractor batches; equations to the writer |
| Board review and handouts, scans or picture-only (AERC handouts and problem sets, LABRA PIPE and Industrial Plant, Capote and Mandawe Math and Industrial Plant, PIPE Reviewer day lessons, ME Laws, formula summaries, old .ppt once converted) | 61 | 1,414 | 78 | Gemini map-only, then the same as above |
| Photo sets (Refreshers 7-12, Weekly Exams 2-10, MDSP screenshots, REFRI Module 22.1 and solutions) | 21 | 1,318 | 0 | reading program (free), then extractor batches |
| Calculator techniques (29 files, several authors) | 29 | 1,677 | 63 | parked: one calculator-techniques pack later, low priority |
| Prime's Pocket Reference (scan) | 1 | 712 | 36 | parked: formula sheets only, low priority |
| Machine Design 1 lesson PDFs and textbook chapters (from the vault) | 14 | 619 | 0 | already used for the MD1 packs; no new job |
| Old .ppt decks (MD Elements 06, 08, Hard Terms 1-3; counted in the scans row) | 5 | ? | | convert to PDF with PowerPoint (installed) first; Gemini only if the slides are pictures |
| Duplicates inside To extract, copies already in DONE, project records, own June solution files, 5 videos | 35 | | 0 | skip; duplicates and copies move to `_Archive` in Phase 2 |

## Token plan (why this costs little)
1. Free programs do every step they can: listing, page counts, duplicate check against DONE (Phase 1), chapter lists from bookmarks, reading text PDFs and photos (`intake.py`, which also drops questions already in the bank), converting old .ppt with PowerPoint.
2. Gemini (free key, within the limits) reads only what the programs cannot: scans and picture-only slides. Map-only first (page kinds, chapters, topics): 78 calls for the 61 sources that matter, well inside one day's 200-call safety cap. Small scans in one folder are sent together.
3. The main session runs those programs itself (a command and a short summary); no helper is started just to run a program.
4. Claude reads text, not pages: helpers start from the reading program's or Gemini's text and open a page picture only to check an item or a figure.
5. Textbooks are never read whole. The mapper reads only the chapter lists (`_READ\toc`, about 90 KB in all). A writer opens only the page ranges of the lesson it is writing.
6. Batches are folders: one extractor per folder of small files (for example the 11 PIPE AERC handouts), with counts per file and the same check on every item (John's precision rule).
7. Cards already in the bank never reach Claude (the reading program's bank check), and same-numbers repeats are skipped.
8. Low-value piles are parked, not processed: calculator techniques, the pocket reference, videos.

## Phase 2: organization and confirmation (prepared 2026-11-19; run in the next thread)
Rules for this phase (John, 2026-11-19): Phase 1's kinds are guesses. Nothing goes to an extractor or writer until its kind is CONFIRMED from real content, and every source whose confirmed kind differs from the guess is listed as rerouted. Content decides: a source with a substantial share of both questions and lessons gives both. The calculator-technique files were moved out by John.

Program: `QBank App\tools\phase2.py` (every step shows its plan first; `--go` does it). Run from `QBank App\tools`:
1. `py phase2.py tidy --go`: 45 moves. Duplicates and copies of DONE files to `Desktop\Claude\_Archive\Phase 2 tidy <date>\Duplicates`, project records and the June solution files to `...\Project files`, LOOKSFAM (found again under ALL REVIEWERS) to `_Archive\LOOKSFAM`, the used Machine Design 1 files to `DONE`. Log: `_READ\phase2-moves.tsv`. Then `py phase1_inventory.py`.
2. `py phase2.py ppt --go`: PowerPoint turns the 5 old .ppt decks into PDFs (originals to the archive) and makes PDF copies of the 7 decks the reading program found few questions in (MD Elements 01, 02, 05, 07, 09, 11, MD Problems 2; originals stay). Then `py phase1_inventory.py` again.
3. `py phase2.py gemini --go` (in the background; about 20 to 40 minutes at 4 calls a minute): Gemini page maps. Full maps for files under 100 pages and for scans; a 40-page sample spread over each big text book (2 calls each, enough to tell a teaching textbook from a problem book). About 128 calls before step 2's PDFs, roughly 150 after; inside one day's 200-call safety cap (the count resets at 16:00 Philippine time). It stops before the cap and the same command carries on the next day.
4. Reading program: the background job "QBank Read Reviewers" reads photo sets, slides and Word files every 30 minutes (state in `_READ\state.json`). The 21 photo sets (1,318 photos) take several runs.
5. `py phase2.py confirm`: writes `_READ\PHASE2.md` and `phase2.json`. For each source: CONFIRMED (with its evidence), BORDERLINE (needs a look), PENDING (still waiting), PARKED; the Rerouted table (guess vs confirmed); and the Phase 3 job list, built from confirmed sources only. Run it again after the reading program finishes the photo sets.

Evidence the confirm step accepts: Gemini page maps (full or 40-page sample) and the reading program's parsed question counts. The program's own page sorter is shown only as a hint (`--hints`). It was tested against Gemini on 60 pages on 2026-11-19 and agreed on only 65% (`_READ\calibrate\RESULT.md`). Thresholds: REVIEW = question/solution pages 60%+ with lesson pages under 15%; BOTH = each 15%+; LESSON = questions under 10%; a teaching textbook gives cards only when question/solution pages are the majority (so end-of-chapter exercises stay lesson material, and a problem book like Faires' solutions gives cards).

State at the end of preparation: 140 sources to confirm (after duplicates and skips); 3 confirmed already (photo sets the reading program finished); 1 parked (Prime's pocket reference); the rest wait for Gemini (100), the reading program (24), the PDF copies (7) or the .ppt conversion (5). Gemini calls used today: 5 (3 for the 60-page test).

- [x] 2a. Tidy (step 1), 2026-11-19: 45 moves, all checked against `_READ\phase2-moves.tsv` (every file arrived). Inventory rerun.
- [x] 2b. Conversions (step 2), 2026-11-19: all 12 worked (5 old .ppt -> PDF, originals archived; PDF copies of 7 .pptx in `_READ\converted`). Inventory rerun.
- [x] 2c. Gemini maps (step 3): all 49 jobs done by 2026-11-20 (170 of the 200 daily calls used in Google's day of 2026-11-19/20).
- [x] 2d. Reading program: all photo sets and slide decks needed for Phase 2 read by 2026-11-20 11:20 (it keeps reading the big PDFs for Phase 3, 17 files waiting).
- [x] 2e. Confirm (step 5): final round 2026-11-20 12:01, nothing pending.

### Phase 2 result (final confirm 2026-11-20 12:01; full table in `_READ\PHASE2.md`)
- 140 sources: **139 CONFIRMED** (63 both, 30 lesson, 46 review), 0 borderline, 0 pending, 1 parked (Prime's pocket reference, equations only). **118 rerouted** (the Phase 1 guess was wrong or "unknown"). Counts updated 2026-11-20 afternoon after John's correction on the Capote and Mandawe maths book and the scanner audit (both below).
- Notable reroutes: Faires' "Solution to Problems" and the Cengel and Boles solution manual are problem books: REVIEW, cards only. The eleven textbooks (Cengel and Boles, Cengel intro, Holman, Kohler, Arora, Sta. Maria, Qiu, Venkateshan, Schobeiri, Khurmi's Machine Design, Electrical Technology) are LESSON; end-of-chapter problems and worked examples are not carded (book rule). Machine Design Reviewer.pdf is all lecture notes: LESSON. MD Elements 01, 02, 05, 11 and MD Hard Terms 1-3 are one-question-per-slide decks: REVIEW. ALCO and AERC day handouts, PIPE ALCO Book, PtPx and the PIPE Reviewer day lessons (days 1-9) are BOTH.
- Capote and Mandawe (board review books, John 2026-11-20): both are BOTH. Their page counts are scan counts, and each scan holds two book pages: the Industrial Plant book's 219 scans are two-page spreads (scan 60 = book pp. II-38 and II-39), so about 438 book pages, and Gemini's 81 "solutions" and 28 "review" are scans, not pages. The Engineering Mathematics book's 266 scans each hold two pocket-book pages one above the other (scan 40 = pp. 57-58), about 530 book pages. Gemini filed that book as formulas and lessons only, because its worked "Example" items (problem and full solution, e.g. log 1.2 in terms of log 2 and log 3) sit inside the lesson pages; John pointed out they can be extracted as problem-solving cards, scans 40 and 120 confirm it, so it was settled BOTH by a look (`phase2-looks.json`). Extractors for these two books work by scan but must take both pages of each scan; the maths book's cards come from its worked examples.
- Borderline settled by a look (in `QBank App\phase2-looks.json`): AERC Days 32-35 and Faires (earlier), and PIPE Reviewer day 6 - Industrial Plant (pages 3, 9, 12 opened: lesson list, a page of 5 numbered pump problems with answers, a formula page): BOTH.
- Spot-checks, 12:00 on 2026-11-20: day 7 lesson p. 32 (variable load formulas: LESSON/FORMULAS holds); Capote and Mandawe plant book p. 150 (air conditioning lesson: LESSON holds); Weekly Exam 5 (91 photos, 90 questions read: REVIEW holds).

- Scanner audit (John, 2026-11-20 afternoon: "make sure the scanner did its job before we proceed"):
  - Completeness: all 118 Gemini maps cover every page of their source (no unread pages, row counts match), and the 21 sources confirmed by the reading program were read to the last photo.
  - Two book pages per scan: one middle page of each of the 71 scanned or picture sources viewed on contact sheets, plus PIPE ALCO Book, Sta. Maria, Bluebook and Faires: only the two Capote and Mandawe books hold two pages per scan.
  - Worked examples hidden in lesson-only sources: text search of every non-textbook lesson source, contact sheets of 12 pages each for the five scanned ones (LABRA Power Plant and Industrial Plant, Machine Shop Practice, PIPE Reviewer Summarized, Machine Design Formula Summary): formula and lesson sheets only. Machine Design Reviewer's "example" hits are ordinary words in lecture text. Found one: PIPE Reviewer day 8 has "Example" slides with answers (pages 22-25, 35-36, 70-72), now BOTH by a look like days 1-7 and 9.
  - Reading program counts: about one question per photo for every set; the three that differ were opened and are right (Refrigeration Module 22.1 sheets carry about 20 problems each; Weekly Exams 4 and 7 have two questions per screenshot).
  - Textbooks with many worked examples, Sta. Maria's Thermodynamics (29 of 79 pages mixed lesson and solved problems) and Khurmi's Machine Design (436 of 1,251 pages with "Example" or "Solution"): John, 2026-11-20: they stay LESSON, and their worked examples are kept for the lesson materials (reading packs and drills), not carded. Recorded in DECISIONS, reading-pack-builder and study-writer.

### Phase 2: done 2026-11-20 (closed by the 12:00 check-up; Windows task "QBank Phase 2 Finish" disabled)

### Phase 3 job list (CONFIRMED sources only; per-folder counts in `_READ\PHASE2.md`, "Phase 3 jobs")
- 3a mapper (first): chapter lists of the 10 LESSON textbooks (`_READ\toc`) and the Gemini maps of all BOTH and LESSON sources.
- 3b extractor batches, one per folder (rebuilt 2026-11-20 from the final confirm; counts of new questions are the reading program's): MDSP screenshots (`ALL REVIEWERS\MDSP` photos, 24 new); MD Elements and Hard Terms decks (`ALL REVIEWERS\MDSP`); AERC Problem Sets 26-35 (156 new); Refreshers 7-12 (486 new) and the 5 loose refresher photos; Weekly Exams 2-10 (549 new); AERC handouts MDSP, MESL and PIPE (problem pages only); ALCO handouts; PIPE Reviewer day lessons 1-9 (example and problem pages) and the REFRI notes; REFRI problem set Module 22.1 and its solutions (105 new); PtPx 1-5; PIPE ALCO Book; MD-ppt-for-review-1 and MD1MasteryPresentation; Bluebook Problems; Capote and Mandawe Industrial Plant (problem and solution scans, two book pages per scan); Capote and Mandawe Engineering Mathematics (worked examples, two book pages per scan); Faires' solutions (962 pages: cut into equal chunks); Cengel and Boles solution manual (2,041 pages: cut into chunks; the textbook rule does not apply, it is a problem book).
- 3c writer (after the mapper): lesson pages of the BOTH sources and the LESSON sources (Machine Design Reviewer, summaries and formula sheets in `Tips, formulas and summaries`, ME Laws and Ethics, PIPE Reviewer Summarized, the textbooks as theory sources), down `WRITING-LADDER.md`.

## Phase 3 (after Phase 2)
- [x] 3a. Pre-phase: one `qbank-mapper` job over the chapter lists and Gemini maps: which subject / topic / subtopic each source covers, and what `TOPIC OUTLINE.md` is missing. The main session adds the missing topics.
    Done 2026-11-20: all 93 BOTH and LESSON sources mapped (`_READ\MAP.md`, `MAP-new-topics.json`); 1 topic and 17 subtopics added to the outline (log: extraction.md). Still to map in full before writers use them: MD Elements 09, Machine Design Reviewer, Khurmi's Machine Design book, PIPE ALCO Book (sampled only).
- [ ] 3b. Extraction: extractor batches by folder, review sources only.
    Batch list and progress: `_CONTEXT\PHASE3B-BATCHES.md` (38 batches in three waves). Progress 2026-11-22: 21 batches done (all Weekly Exams 2-10, Refresher Sets 7-12, Refrigeration 22.1, MDSP screenshots, AERC Problem Sets 26-35, AERC handouts PIPE and MDSP, MD review decks), bank 20,810 -> 21,745; resume list in that file.
- [ ] 3c. Writing: reading packs down `WRITING-LADDER.md`, now with textbook chapters as the theory source for each lesson.

## Answered by John (2026-11-19)
- Faires' "Solution to Problems": extract what it contains; if it holds a substantial amount of both, extract both (John saw only problem-solving items). The confirm step decides it from the Gemini sample.
- Calculator techniques: moved out of To extract by John; not part of this run.
- Guessing: Phase 1's labels stay guesses; Phase 2 confirms and reroutes (above).
