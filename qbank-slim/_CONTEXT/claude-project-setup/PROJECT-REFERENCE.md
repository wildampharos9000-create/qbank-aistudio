# QBank Project Reference (Static Map)

Use this as a quick reference when working in the `Qbank` Project (especially in cloud or mobile threads when John's PC is offline). Live status, card counts, and open to-dos are NOT stored here — read `_CONTEXT/HANDOFF.md`, `_CONTEXT/START-HERE.md`, and `_CONTEXT/OPEN.md` for current state.

## Folder map

| Location | Contents | On GitHub? |
|---|---|---|
| `C:\Users\mqrkd\Desktop\ME REVIEW\CLAUDE.md` | Full rulebook for Claude sessions | No (PC parent folder) |
| `C:\Users\mqrkd\Desktop\ME REVIEW\AGENTS.md` | Rules for Antigravity (shared turn-taking) | No (PC parent folder) |
| `QBANK\` | Private Git repo `wildampharos9000-create/qbank` (`main`) | Yes (except ignored files) |
| `QBANK\MASTER Question Bank.xlsx` | Master workbook (22 columns on `Questions`, plus `_QUARANTINE`) | No (PC-only; `bank/*.json` mirrors it) |
| `QBANK\TOPIC OUTLINE.md` + `TOPIC RULES.json` | Single subject/topic/subtopic outline and keyword rules | Yes |
| `QBANK\_CONTEXT\` | `HANDOFF.md`, `START-HERE.md`, `DECISIONS.md`, `OPEN.md`, `WRITING-LADDER.md`, `CONTENT-TYPES.md`, `logs/` | Yes |
| `QBANK\QBank App\` | Phone app (`web/`, `android/`, `android-src/`), `tools/`, `skills/`, `agents/`, `drillbank/`, `study/`, `backups/` | Code/skills/agents/drills yes; `backups/` and tokens no |
| `READINGS\` | Obsidian vault: four group folders, flat course folders (`N.0 Course Overview.md` + `N.1`..`N.x` packs + `Images\`) | Copied to `notes/` on sync |
| `SOURCES\` | `INBOX\`, `To extract\`, `DONE\`, `Reference\`, plus Gemini maps and book `PLAN.md` files in `To extract\_READ\gemini\` | No (PC-only) |
| `TUTORS\` | Tutor context folders (`MATH TUTOR`, `MD TUTOR`, `PIPE TUTOR`) | `QBANK\TUTORS\` if present; tutor outputs archived |
| `_Archive\` | Archived notes, old work scripts, old backups, `LOOKSFAM` | No (PC-only) |

### Cloud-only generated folders in GitHub (`qbank` repo)
- `bank/<Subject Area>.json`: read-only copy of all cards (`id`, `q`, `choices`, `answer`, `answers`, `answerText`, `type`, `status`, `basis`, `subjectArea`, `topic`, `subtopic`).
- `notes/`: read-only copy of the study vault.
- `app/` and `sync/`: phone app bundle and phone sync uploads. Never edit `bank/`, `notes/`, `app/`, or `sync/` in cloud threads.

## Skills (`QBANK\QBank App\skills\`)

| Skill | Job | Key scripts | Current state |
|---|---|---|---|
| `reading-pack-builder` | Lesson reading packs, course overviews, lesson drills (with Appendix A formula sheets) | `pack_lint.py`, `article_lint.py`, `drill_to_md.py` | Active (Phase 3c) |
| `reviewer-builder` | Short reviewer notes, standalone formula sheets, drill format reference | `reviewer_lint.py`, `drill_check.js` | **On hold until next semester** (drill format still used) |
| `card-builder` | Writing new cards to the master workbook | `add_cards.py` | Active |
| `question-extraction` | Turning `intake.py` / Gemini question output into verified cards | `queue.py`, `to_cards.py`, `look.py` | Active |
| `verification` | Verifying cards: question first, then answer key (renamed from `answer-verification` 2026-11-25) | `pick.py`, `apply_verdicts.py` | Active |
| `topic-tagging` | Subject Area / Topic / Subtopic and card type review | `review.py`, `apply_tags.py` | Active |
| `declauding` | Trimming AI filler and boilerplate (targeted edits on prose and `Basis`) | `declaude_lint.py` | Required pass for writers and bank skills |

## Helpers (`QBANK\QBank App\agents\`)

| Helper | Model & effort | Role | Writes |
|---|---|---|---|
| `qbank-sorter` | Haiku, low | Sort new sources (`intake.py`, Gemini map <100 pp) | `SOURCES\To extract\_READ\SORT.md` only |
| `qbank-textbook` | Sonnet, medium | Map big books (100+ pp) with `gemini_parse.py`, spot-check, plan jobs | `SOURCES\To extract\_READ\gemini\<book>\` only |
| `qbank-mapper` | Sonnet, medium | Topic maps and topic-tagging review | Map file / tag work folder (check only) |
| `qbank-extractor` | Sonnet, high | Extract and solve cards from one source chunk (30–50 pp) | `cards.json` in work folder (check only) |
| `qbank-checker` | Sonnet, high | Verify cards (question first, then key), 40 cards per page | `verdicts.txt` in work folder (check only) |
| `study-writer` | Sonnet, medium | Write reading packs (+ drills for 4 courses) from `gemini_draft.py` | Vault notes (`READINGS\`) and `QBank App\study\` |
| `qbank-coder` | Sonnet, medium | App and tool code changes | App code and tests |
| `qbank-runner` | Haiku, low | Lint, build, tests, audits, counts, log reading | Nothing |

Note: Only the main local session writes to `MASTER Question Bank.xlsx` (one helper result at a time).

## Key PC scripts and closing check

- **Sync skills/agents to Claude Code**: `powershell -ExecutionPolicy Bypass -File "QBANK\QBank App\tools\sync-claude-config.ps1"`
- **Before drafting a reading pack**: `py "QBANK\QBank App\tools\topic_brief.py"`
- **Rebuild writing ladder**: `py "QBANK\QBank App\tools\writing_ladder.py"`
- **Save project files to GitHub**: `powershell -File "QBANK\QBank App\tools\git-save.ps1" -Message "<summary>"`
- **Closing check after local bank/app edits** (run from `QBANK\QBank App\` or with paths to it):
  1. `py tools\qbank_lint.py ..`
  2. `node tools/build-data.js` (requires `READINGS\` reachable)
  3. `node tools/test-logic.js`
  4. `buildtools\node\node.exe --experimental-require-module tools\test-ui.js`
- **Phone sync**: `QBANK\QBank App\SYNC.bat` (or `tools\sync.ps1`) — **always ask John first**.

## Cloud threads vs. PC threads

| Task type | Where it can run |
|---|---|
| Checking/verifying existing `bank/*.json` cards, read-only bank audits, diagnosing app test failures, editing `QBank App/` code (outputs in `_CONTEXT/cloud-results/` on a new branch) | **Cloud thread** or **PC thread** |
| Reading `SOURCES\` PDFs/images, running `gemini_parse.py` / `gemini_draft.py`, writing `READINGS\` packs, writing `MASTER Question Bank.xlsx`, running `build-data.js` or `SYNC.bat` | **PC thread only** |
