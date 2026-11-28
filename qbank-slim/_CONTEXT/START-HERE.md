# START HERE

Every thread reads this first (one screen). Open other files only when the work needs them. Counts and versions are in `STATE.md`, which the sync rewrites; this file holds no numbers so it never goes stale.

**Where we are (read first):** the Notion page "QBank Roadmap (where we are)" https://app.notion.com/p/4236a668464681f2962df94bee6e39e2 lists every phase and task with checkboxes and cloud / PC / John tags. Any AI may add or change tasks there and ticks a task when it is done. Cloud threads also follow `_CONTEXT/claude-project-setup/PROJECT-INSTRUCTIONS.md` (Google Drive read-only, Gemini via project secret, outputs to `_CONTEXT/cloud-results/`, open a PR when a job is done).

## The two projects
- **Question Bank** (`QBANK`): the master workbook `MASTER Question Bank.xlsx`, the phone app (`QBank App`), the PC programs and the GitHub sync.
- **Study vault** (`READINGS`, reorganized 2026-11-24): Obsidian notes, later Notion; four group folders; each course folder opens with `N.0 Course Overview` and the packs `N.1`, `N.2` ... (no Reading Packs folder, flattened 2026-11-24). Reviewers and drills: `QBank App\study`. Tutor projects in `TUTORS`.

## How work flows (since 2026-11-19)
1. Identify: big files (100+ pages) vs small ones.
2. Organize: review / mixed / lesson. Big files are cut into equal chunks; small files of one kind and subject are batched together.
3. Map topics first (board exam mode PIPE / MESL / MDSP, plus undergrad year-and-semester mode), then extract cards and write notes.
4. Deliver: cards and drills in the app, notes in the vault, everything synced through GitHub.

Free tools first: Gemini (`tools\gemini_parse.py` for maps and question copies of books, photo folders and small PDFs; `tools\gemini_draft.py` for first drafts of notes) and the PC programs do the first pass (always within Gemini's free limits; the programs count the day's calls themselves), Sonnet helpers solve, check and finish, Haiku only runs and counts, the main session plans and writes the workbook. Batched jobs keep per-item checks. Writing: reading packs only until next semester.

## Where to look
| Need | File |
|---|---|
| Where the last session stopped (Claude or Antigravity) | `HANDOFF.md`: read it first |
| Standing rules | `DECISIONS.md` |
| Open to-dos (live items only) | `OPEN.md` |
| Which course gets packs next | `WRITING-LADDER.md` (rebuilt by `tools\writing_ladder.py`) |
| Plan for the current batches | `WORKFLOW-2026-11-19.md` (W1 to W6), `EDITS-2026-11-14.md` (A to G) |
| What was done and why | `logs\app.md`, `extraction.md`, `tools.md`, `study-material.md` |
| Helpers and skills | `QBank App\agents\README.md`, `QBank App\skills\README-INSTALL.md` |

## Current batches
- Phase 3b card extraction: **finished** (batches 1-37; batch 38 not started and not needed now). Wave B done (2026-11-25). The four sampled books have plans (`SOURCES\To extract\_READ\gemini\<book>\PLAN.md`). Next: Phase 3c, reading packs in curriculum order (`WRITING-LADDER.md`), with `study-writer` helpers. Details in `HANDOFF.md`. Saved to GitHub and synced to the phone app on 2026-11-25. All cloud verdicts applied 2026-11-26 (3 weak cards held back, see OPEN.md); Khurmi MD1/MD2 packs, PIPE ALCO packs/merges/drills, General Mathematics (5), Calculus 1 (6), Chemistry for Engineers (8), Physics for Engineers (8), Calculus 2 (6), Statics of Rigid Bodies (8), and **Thermodynamics 1 (8 upgraded packs `1.1`–`1.8` alongside `1.9`)** filed in the vault and app (102 packs across 19/42 courses, 39 drills); **taxonomy curated 2026-11-26** (4 levels across 42 subjects); **20-subject card polish pass (2026-11-27)** resolved audit warnings `277 -> 72`, cleaned 259 `°C`/`°F` cards, recovered 7 `UNKNOWN` cards, and filled 1,009 `Sub-subtopic` cells (`24,537` cards). Next on John's **Priority Prerequisite Track**: **Thermodynamics 2** (`2.4`–`2.6` packs).
- Workflow update: W1 (records), W2 (Gemini first), W3 (folder move: `Desktop\ME REVIEW\SOURCES`, `_Archive`) W4 (vault tidy: notes and their pictures only; one taxonomy pair) W5 (NEUST course names as labels in the outline, all four years) and W6 (writing ladder: reading packs only, in curriculum order, `WRITING-LADDER.md`; Markdown copy of each lesson drill) done 2026-11-19.
- Pipeline run 1 on everything in `SOURCES\To extract` (John, 2026-11-19: start again at Phase 1): `PIPELINE-RUN-2026-11-19.md`. Phase 1 and Phase 2 done (Phase 2 closed 2026-11-20 12:00: 139 CONFIRMED, 1 parked; results in `To extract\_READ\PHASE2.md`, looks in `QBank App\phase2-looks.json`). Phase 3a (topic map) done 2026-11-20: `To extract\_READ\MAP.md`, missing topics added to the outline. Phase 3b (card extraction, `PHASE3B-BATCHES.md`) **done** 2026-11-24 (batches 1–37 added). Next: Wave B workflow updates + full map for 4 sampled books, then Phase 3c writers. Nothing reaches an extractor or writer unless `phase2.py confirm` marks it CONFIRMED.
- Edit list of 2026-11-14: A to F done; waiting for John's feedback from the phone on B, C and D.

## Waiting on John
- Reminder for any new session: the Gemini maps and the four book `PLAN.md` files (`SOURCES\To extract\_READ\gemini\`) and everything else under `SOURCES\` are on this PC only, not in Git. See `HANDOFF.md`, "Files that exist only on this PC".
- Whether to run the 2 optional Khurmi exercise extractions (about 650 items with printed answers). See `HANDOFF.md`.
- Workspace renamed to `Desktop\ME REVIEW` (2026-11-24): repoint Antigravity's project and open `READINGS` as the Obsidian vault.
- `TUTORS\PIPE TUTOR` now holds only the tutor project's context file; its outputs are in `_Archive`. Obsidian may need a restart to drop its cached file list.
- Link `Desktop\ME REVIEW\SOURCES` to Google Drive yourself (your choice); new phone files should land in `SOURCES\INBOX`.
- Phone feedback on the Library, Drill and card browser screens.

## Keep this file current
At the end of each batch: update "Current batches" and "Waiting on John" here, trim `OPEN.md`, write the log entry.
