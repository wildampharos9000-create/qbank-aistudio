# AGENTS.md (repository copy): rules for Antigravity and other agents in the cloud

**On John's PC** (the repository sits at `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK`): stop reading here and follow `..\AGENTS.md`, the PC rulebook.

**In a cloud environment** (Antigravity's "QBANK REMOTE" project, or any clone of `qbank` that is not on the PC), follow this file. It matches the Claude cloud rules in `_CONTEXT/claude-project-setup/PROJECT-INSTRUCTIONS.md`; read that file's "In GitHub cloud threads" and "Hard safety rules" sections too.

## Read first
0. Once: `_CONTEXT/ANTIGRAVITY-HANDOVER/README.md` (Claude's full handover of 2026-12-01: how to work like Claude, architecture, scripts, skills and helpers with porting steps, current state).
1. `_CONTEXT/HANDOFF.md`, then only the files your job needs.
2. The Notion page "QBank Roadmap (where we are)" (link in `_CONTEXT/HANDOFF.md`). Pick only tasks tagged **cloud**.
3. John is not a developer. Decide card, code and format questions yourself, and report in a few plain lines.

## Google Drive is read-only
The mounted Drive folder `ME REVIEW` is John's live PC backup, and Google Drive syncs changes from it back to the PC. Read source books, Gemini maps and the workbook copy from it, but **never edit, create, move or delete anything inside it**. Above all, never touch `MASTER Question Bank.xlsx` there. The PC copy is the master; a change on Drive would overwrite or clash with it.

## Where your work goes
- Start a new branch of your own from `main` for every job. Never push to `main`.
- Put packs, `cards.json` files, verdict files and reports under `_CONTEXT/cloud-results/<job-name>/`, and add a line to `_CONTEXT/cloud-results/REPORT.md`.
- App or tool code changes go on the same branch, with the tests run: `cd "QBank App" && node tools/build-data.js && node tools/test-logic.js && node --experimental-require-module tools/test-ui.js`.
- Open a pull request when the job is done. The PC session merges it and writes any cards into the workbook.
- Do not edit `bank/`, `notes/`, `app/` or `sync/` (the PC sync overwrites them), and do not create `.xlsx` files.
- Do not edit `_CONTEXT/HANDOFF.md`, `DECISIONS.md` or `_CONTEXT/logs/`. The PC session updates them.

## Skills and helpers
Skills are in `QBank App/skills/<name>/` (read each `SKILL.md`). Antigravity helper definitions are in `QBank App/agents-antigravity/`. Use `python3` where the files say `py`; PC paths mean the same folders in this clone or on the Drive mount.

## Safety
- Never open, print or commit `*token*` or `*key*` files.
- Never delete anything. Move it to `_Archive` or `SOURCES/DONE` (on the PC only).
- No sync, publish, APK builds or scheduled tasks from the cloud.
- Gemini scripts (`gemini_parse.py`) need a key the cloud doesn't have. Skip jobs that need them.
