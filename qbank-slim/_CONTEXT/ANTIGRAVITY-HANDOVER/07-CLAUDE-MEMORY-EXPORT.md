# 07. Claude's memory, exported

Claude kept notes in two memory stores that Antigravity cannot read: the PC memory folder (`C:\Users\mqrkd\.claude\projects\C--Users-mqrkd-Desktop-ME-REVIEW-QBANK\memory\`, readable but not to be edited) and the cloud project memory. Everything still true from the cloud project memory is written out below, as of 2026-12-01. Most PC memory items were already mirrored into `DECISIONS.md`; anything that was not is included here. Items that turned out to be out of date are marked so.

## About John and how he wants the work done

- Not a developer: plain words, short summaries, progress in 10% steps on long runs, no em dashes. (2026-11-25)
- Decide technical, card and format questions yourself; report the result in 1 to 3 plain lines. Permission prompts are off; anything that fixes a problem is done without asking, inside the safety rules. (2026-11-25)
- Wants finished pull requests merged by the AI rather than by him. (2026-11-25, repeated 2026-11-28)
- "qbank" means the `qbank` repository and its app, never `qbank-aistudio` unless named. He was annoyed when a thread guessed the other one. "Push to GitHub" means upload the files to GitHub. (2026-11-30)
- Insists on the project's own helpers (`study-writer`, `qbank-checker`, `qbank-coder`, `qbank-runner`) rather than generic agents, and on reading sources from the Drive copy of `ME REVIEW` instead of calling them unreachable. (2026-11-29)
- If PC files need changing while the PC is away, the route is the Google Drive copy (John syncs Drive to the PC himself). In practice the Drive connector reports `canEdit=false` on existing files, so only new files can be added. (2026-11-30)
- Uses Notion as shared memory across AIs: the roadmap is his visual task list; his Agent Operating Guide (v0.0.6) is at https://app.notion.com/p/4226a668464681fda99df70bc3fd1e2e.
- Pauses mean pause: on 2026-11-28 he asked for one Thermodynamics 2 pack only; on 2026-11-30 at 11:00 UTC he paused the cloud run (no helpers, no scheduled windows) until he says continue.

## Rules Claude was following that came from memory

- Only one thread at a time writes the workbook, through `add_cards.py`, `apply_verdicts.py`, `apply_tags.py`.
- Never mention items in `NON-PRIORITY-JOBS.md` until the app is finished.
- The `verification` skill rename (from `answer-verification`, 2026-11-25) is finished in John's Claude account and on the PC. Never tell John to remove or upload it, even if an old note says so.
- `verification`: question check first, then key check; math in Python only.
- READINGS is flat per course; reviewers and drills live in `QBank App\study\<course>\`, never in READINGS. Primers are retired.
- Course Overviews (`<Code>.0`) hold no lesson content and follow one fixed layout (2026-11-28). When a writer adds a pack, update that course's pack table and topic-to-pack column. The 9 Other Subjects overviews were left unnumbered (offered to John, no answer).
- Gemini in the Claude cloud: the key is injected by the network layer as an `x-goog-api-key` header on `generativelanguage.googleapis.com`; there is no `GEMINI_API_KEY` variable, so scripts get a placeholder. Never ask John for the key. Free models only.
- Cloud threads that build a reading pack: `topic_brief.py` needs the workbook and fails in the cloud, so writers scan `bank/*.json` directly. A fresh cloud container needs `pip install matplotlib pymupdf`.
- Courses with no textbook on Drive are written in Mode B with chapter-only citations and one accepted lint error ("no slide/page citations found").
- Do not assume a course has no packs: list `notes/` (or `READINGS`) first. Thermodynamics 1 already had packs when a cloud thread thought it had none.

## Project facts from memory

- Native app: `qbank-aistudio` is a Kotlin/Compose rewrite (since 2026-11-28). Claude writes the approach in its docs (`AGENTS.md`, `docs/CORRECTIONS-*.md`, `docs/PHASE-GUIDE.md`); Google AI Studio writes UI code. A Claude-coded UI change (a segmented Browse/Sets switch) was reverted because John found it ugly next to AI Studio's style. John's screen roles: Cards = cards, SRS and sets; Review = reading packs then lectures (no cards); Drill = math; Library = open reading. Board group = outline group (MESL / PIPE / MDSP, card field `group`; the sheet's group is kept as `sourceGroup`). Level 2 is called "Subject", never "area". John's AI Studio system instructions are system-wide, so QBank rules live in the repository, never in the AI Studio prompt.
- A trimmed 374-file copy of `qbank` was made for AI Studio on 2026-11-28 (branch `claude/project-thread-e1bg5w`, never merged, and `/mnt/project-files/slim-copy/qbank-slim.zip`); AI Studio would not take the zip, so John made the `qbank-aistudio` repository, whose first commit was that copy.
- Drive layout: the whole PC folder is on Drive at Computers > My Laptop > Desktop > `ME REVIEW` (folder id `1ixjaKACE4MHtNl3_RRb_RAhYVV1t7YB2`). Useful text layers there: Cengel chapter 17 text (id `1MZvtgIhawUxSbESSJRLlOl3Y24kCR_7-`), chapter 12 text (id `1BkpvHNWLHIrEvXUY2PWaGCqHQie76pN6`), the ALCO `PLAN.md` (id `1cG-XEPbFFvnGzrrgWCrDFPsCGVbHcy4q`). Big PDFs over about 100 MB cannot be pulled through the connector.
- Notion cloud Handoff page: https://app.notion.com/p/4276a668464681af8123ea99f74b4776, with a work log data source `collection://4266a668-4646-812c-ba2c-000bc956a50e`.
- Cloud branches used: `claude/project-thread-snoq7y` (cloud run 2026-11-29 to 30, PRs 8 to 17, all merged), `claude/project-thread-sbli5x` (Khurmi and ALCO packs, PR 6), `claude/project-thread-fpp47y` and `-xsbmlg` and `-1mgz2s` (card jobs, merged). No card may appear in two verdict files: build the used-id set from every `ids.txt` under `_CONTEXT/cloud-results/` before a new card job.
- Khurmi scope decision (2026-11-25): Khurmi chapters with an MD1 pack already (14.3 to 14.7) were not rewritten; new packs 14.8 Fatigue, 14.9 Cotter and knuckle, and Machine Design 2 as 15.1 to 15.14.

## Out of date (kept so nobody acts on them)

- "Cloud credit expires 2026-11-26 5:23 PM" and the roadmap's matching tag text: expired; cloud runs since then used John's subscription (which, per the cloud handoff page, ends 2026-12-02).
- "PC still to do: apply key-check-v2, text-fix, unchecked-pass batches 1 to 7": done on 2026-11-26.
- "Not done: second check of the 178 drill problems": done by Antigravity on 2026-11-26 (219 problems, 0 arithmetic mismatches).
- "HANDOFF.md carries a stale skill-swap to-do": removed in this handover.
- Thermodynamics 2 "2.4, 2.6, 2.7 left": written in the cloud (P2A.4, P2A.6, P2A.7), merged; the PC still compares them with its partial drafts.
