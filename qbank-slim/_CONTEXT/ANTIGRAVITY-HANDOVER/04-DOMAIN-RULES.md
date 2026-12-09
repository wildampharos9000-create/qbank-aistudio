# 04. Domain rules: how the work itself is done

These are John's rules for cards, checks, filing and writing, gathered from `DECISIONS.md`, the skills and Claude's memory. The dated source in `DECISIONS.md` wins if this file and it differ.

## The end goal for every card

A question with **one factual answer** (or an openly accepted set of answers). A printed key is evidence, never authority. Faithfulness to the source matters only while it serves that goal.

## Cards: Status and Basis

- Status: `CONFIRMED` (checked and settled), `UNCHECKED` (no source settles it; the answer letter is still filled), `UNKNOWN` (not answerable as written: `[question defect]` or `[stem incomplete]`).
- Basis wording, short, in plain words:
  - `[checked] ...`
  - `[checked; key changed X -> Y] ...`
  - `[checked; printed text corrected] ...`
  - `[checked; no printed option was correct, option X rewritten] ...`
  - `[settled; more than one option accepted] ...`
  - `MY NOTES` holds the same text without the bracket.
- Never mark CONFIRMED on a guess. If the key rests on a table, rule or figure that could not be found, leave UNCHECKED and say what is missing.
- John does not review card disputes or code. The AI settles them (verification skill, web lookup, own judgment) and reports in 1 to 3 plain lines (2026-11-25).
- LOOKSFAM is disregarded completely, everywhere.

## Extraction rules (every card on its own)

- Check every item against its own source page. Batching never lowers the checks; every card keeps its own source and number, reports give counts per file, and a file that fails is taken out and redone alone.
- Wrong key: change it and explain. No right option: rewrite the most-wrong option to the right value and key it. Several right: accept all (`key: B,D`). Misprint: fix the text and say so.
- Reviewer-only facts or source conflicts: UNCHECKED with the letter filled.
- Same question with the same numbers: skip (duplicate). Different numbers: new card. Check numbers one by one; OCR changes digits.
- Opposite-word guard: never treat two stems as duplicates when they differ on negation (NOT, EXCEPT), extremum (most, least), direction, a written number, or an engineering qualifier (gauge or absolute, HHV or LHV, and so on).
- Solve every problem in one Python file per batch. Never solve in prose.
- Picture check may be skipped only for a number problem with a printed key, no warning, no figure, and a Python answer matching the key to 3 significant figures.
- Published textbooks (Cengel and Boles, Khurmi, Hibbeler and the like) give lesson material only, no cards; their worked examples go into reading packs. Only textbook exercises with printed answers may become cards. Board review books (Capote, Mandawe and the like) give both cards and lesson material. Content decides, not the label: a source is extracted for what it actually holds.
- No guesses carried forward: a source's kind is confirmed from its real content (`phase2.py confirm`) before any extractor or writer job.
- Job size: 30 to 50 pages or 40 to 50 items per extractor, 2 or 3 at a time, each chunk added at once with `finish_batch.py`.
- After extraction, move the source to `SOURCES\DONE\` (same sub-path). Never delete.

## Verification (question first, then key)

See `03-SKILLS-HELPERS-PLUGINS-PORTING.md` section 4.1 for the method. The authority rule when sources disagree:
- Textbooks and modern standards win on physics, math and property tables.
- Philippine statutes and PRC board-fixed definitions win on local codes and laws.
- Codes and laws change: a question built on a superseded rule is answered by the current rule or reworded to name the edition (example: minimum incorporators is 2 under RA 11232 of 2019, not 5).
- Real convention splits are named, never hidden.

Settled open questions (2026-11-25): inferred distractors for identical options are fine; `10^n` is the exponent form; three weakly sourced cards (PIPE Bank 1-2399 #2081, Refresher Set 7 #6, Refresher Set 9 #45) were later put back to UNCHECKED on 2026-11-26 for John to confirm or leave (see `05-CURRENT-STATE.md`).

## Filing (taxonomy)

- One outline: `QBANK\TOPIC OUTLINE.md`, 4 levels: Subject Area > Topic > Subtopic > Sub-subtopic (42 subject areas: 18 MESL, 12 PIPE, 12 MDSP; about 144 topics, 476 subtopics, 1,331 sub-subtopics as of 2026-11-26).
- In the native app and in talk with John, level 2 is "Subject" (never "area"); the board group is MESL, PIPE or MDSP (card field `group`).
- Two filing modes on one outline: board-exam mode (the Group column) and undergrad mode (the outline is arranged by year and semester; NEUST course names are labels, CHED CMO 97 s. 2017).
- App edits are authoritative: a topic or subtopic John makes in the app is added to the outline by the sync; never move a card out of it.
- Topic and subtopic are never written by the classifier without a Y / K decision; card type may be written when the classifier is sure.
- Auto-expand (2026-11-26): when tagging or extraction meets a genuine missing topic, subtopic or sub-subtopic, add it to `TOPIC OUTLINE.md` (and the matching roadmap) without waiting, and report it.
- Card kind in the app: Type matching problem / solv / comput -> problem card (options folded away); otherwise options -> multiple choice. John calls the types "problem solving" and "MCQ"; the workbook label for MCQ is `Theory`.

## Reading packs (Phase 3c, the current writing phase)

- Reading packs only until next semester; reviewers and standalone formula sheets are on hold. One-night packs are skipped entirely (not written, checked, linted or listed).
- Order: unified Topic Web order from `READINGS\Topic Web Roadmap.md` (`## Next to write`, rebuilt by `tools\topic_web.py`), using plain topic titles and `needs:` in YAML front matter (no `M`/`P`/`D` codes, per 2026-12-06 decision). John's **Priority Prerequisite Track** (2026-11-27) still gets drills/priority: Power Plant, Industrial Plant, Machine Design 1 and 2.
- A pack is a study runway: a reader who missed the lecture reads it and can answer the problem set. Professor register, no gimmick headers, never self-aware about how it was made or about the project.
- Before drafting: `tools\topic_brief.py` (bank patterns, unit traps, flagged cards), and a Gemini first draft (`gemini_draft.py`) where a source can be read.
- Mode A (textbook-anchored: keep the book's chapter spine, layer board quick facts, conventions and traps on top) or Mode B (fragment-assembled from handouts, slides, codes, review problems). New content types get added to `_CONTEXT\CONTENT-TYPES.md`.
- Content standard: quick-fact callouts (Capote and Mandawe manner), in-depth discussion and worked examples (Agulan, Mallare, Cengel and Boles, Khurmi and Gupta style), a diagram wherever possible, every teaching diagram from the source extracted or redrawn.
- Required sections: numbered sections, definition blocks, worked examples (numbers checked in Python), self-checks, `## Board-Exam Solving Guide (Under 3 Minutes)` for quantitative packs (mirrored into `drillbank\<id>.json` `solvingGuide`), Appendix A formula sheet, Appendix B board traps (convention splits flagged here too), Appendix C source index.
- Citations by page or slide. If no paged source exists, cite chapters only and accept the one lint error; never invent page numbers. Book errors go in footnotes.
- Lesson drills (`.drill.json` + Markdown copy via `drill_to_md.py`) only for Machine Design 1, Machine Design 2, Power Plant Engineering (Power Plant Design with Renewable Energy) and Industrial Plant Engineering. Drill items never change an existing id; numbers are fresh each time (`vars`, `calc`, `ensure`).
- Use full subject names, never course codes, in the prose.
- After writing: `pack_lint.py` (0 errors), declauding pass (targeted edits), check numbers unchanged, file in the course folder with figures in `Images\`, update the `<Code>.0 Course Overview.md` pack table (overviews hold no lesson content), run `writing_ladder.py`, build and tests, tick Notion.
- Retired: primers (content salvaged into packs), article pages, anki decks, study-material-builder.

## App rules (web app)

- Any app change made from a chat is pushed to GitHub and the same files written into `QBank App\web\` on the PC, or the next sync undoes it.
- Manifest version `YYYYMMDD-HHMMSS` Philippine time. Never touch `sync/` in the repo (the phone writes it).
- Screen roles: Today (summary and shortcuts); Cards (card list, sets, quick decks, browse by subject); Review (reading packs in order, later lectures; no card features); Drill (math with fresh numbers); Library (free reading). A review set is defined by its filters only.
- Drill levels: Easy (one formula), Average (two or three chained), Difficult (board problems, 2 to 3 minutes, timed), Exam (long, several parts, timed).
- Never remove or hide a feature, button or setting without John's say.
