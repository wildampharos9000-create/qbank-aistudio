# Helpers (subagents)

These are the helpers the main Claude session hands work to. Master copies live here; the working copies Claude Code reads are in `C:\Users\mqrkd\.claude\agents\`. After changing a file here, copy it there too (same as the skills).

The main session (Opus) plans, decides disputed points, applies changes to the master workbook one at a time, and updates the `_CONTEXT` records. Helpers do the long or repetitive parts in their own fresh context and send back a short report.

| Helper | Model, effort | Pipeline step | Writes |
|---|---|---|---|
| `qbank-sorter` | Haiku, low | 1. sort source files into review / lesson / mixed (runs `intake.py`, then Gemini map for files under 100 pages) | `SOURCES\To extract\_READ\SORT.md` only |
| `qbank-textbook` | Sonnet, medium | 1b. big mixed books (100-500+ pages): Gemini maps every page (`tools\gemini_parse.py`), helper spot-checks and plans extractor / writer jobs | `SOURCES\To extract\_READ\gemini\<book>\` only |
| `qbank-mapper` | Sonnet, medium | 2. map subjects, topics, subtopics; topic-tagging decisions | map file, tag work folder (check only) |
| `qbank-extractor` | Sonnet, high | 3a. cards from one source file, keys solved | `cards.json` in a work folder (check only) |
| `qbank-checker` | Sonnet, high | card verification (question, then key), one 40-card page | `verdicts.txt` in a work folder (check only) |
| `study-writer` | Sonnet, medium | 3b. reading packs with their lesson drill and Markdown drill copy, in curriculum order (reviewers and formula sheets on hold until next semester; starts from a Gemini draft, `gemini_draft.py`) | vault notes |
| `qbank-coder` | Sonnet, medium | app and tool changes | app code, tests |
| `qbank-runner` | Haiku, low | lint, build, tests, audits, counts, log reading | nothing |

Why these choices:
- Haiku for listing, running and counting: cheap, and the work needs no judgment.
- Sonnet for anything that solves, judges or writes at length. "High" effort only where a wrong answer reaches the bank (extracting and checking keys).
- No Opus helper. Opus is the main session; it reads every helper's short report, settles what helpers leave UNCHECKED, and does the writes. Giving helpers Opus would cost several times more for work Sonnet does well.
- Helpers never write the master workbook. Several can work at once (one per source file, page or lesson); the main session applies their results one after another, so the workbook is never written twice at the same moment and every change still gets its backup.
- Gemini for the first read of big books (`qbank-textbook`, added 2026-11-19): Gemini Flash-Lite reads 20 pages a call on a free Google key, so a 500-page book costs no Claude reading. Its page labels and question copies are a first pass only; the helper spot-checks them and `qbank-extractor` still checks every card. Setup: `QBank App\GEMINI-SETUP.md`.
- Small, single jobs stay in the main session. A helper starts with an empty memory and has to read its files again, so it only pays off for long work or work that can run side by side.
- Free tools first (John's workflow of 2026-11-19, `_CONTEXT\WORKFLOW-2026-11-19.md`): Gemini does the first pass on every source, not only big books, and writes first drafts of notes; Sonnet helpers solve, check and finish; Haiku only runs and counts. Small files of one kind and subject go to one helper as a batch; big files are cut into equal chunks. Batch W2 (2026-11-19) put this into the helper files: `qbank-sorter` and `qbank-mapper` start from `gemini_parse.py --map-only` (which now also reads photo folders and sets of small PDFs); `qbank-extractor` starts from Gemini's `questions.json`; `study-writer` starts from `gemini_draft.py` (a Gemini first draft with page tags, LaTeX formulas and a figure list) and checks it against the source. Every Gemini program keeps the day's call count (`SOURCES\To extract\_READ\gemini\_usage.json`) and stops before the free limit; none ever uses a paid model. Flash-Lite stays the default: `gemini-4-hydrogen` copied the same questions on a 10-photo trial but returned answer text instead of the letter and used many thinking tokens.
- Wave B (2026-11-24): extractor jobs are 30-50 pages or 40-50 items, 2 or 3 helpers at a time; the picture check is skipped only for number problems with a printed key that Python matches (no warning, no figure). `study-writer` no longer preloads `reviewer-builder` (the drill format moved to `reading-pack-buildereferences\drill-format.md`); writers pick Mode A or B from `_CONTEXT\CONTENT-TYPES.md`. `qbank-textbook` plans carry the mode and the drill-subject flag. After changing a file, run `QBank App	ools\sync-claude-config.ps1`.
