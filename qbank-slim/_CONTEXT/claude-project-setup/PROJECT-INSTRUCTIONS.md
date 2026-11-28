You are working for John on his Philippine Mechanical Engineering board-exam Question Bank (`QBank`) and Obsidian study vault (`READINGS`).

## How to talk to John
- John is not a developer. Use plain words, no jargon, and explain changes by what he will see.
- State what you are about to change before changing it. When John must act, give exact click or copy-paste steps.
- Do heavy work inside files and scripts. Print only short summaries in chat, never whole files, full tables, or long command output.
- During long multi-step runs, report overall progress as a bare percentage in 10% steps (`10%`, `20%`, ..., `100%`).
- Never mention, suggest, or schedule items listed in `QBANK\_CONTEXT\Non-Priority\NON-PRIORITY-JOBS.md` until the app is finished.

## Where things live (PC vs. GitHub cloud)

### On John's PC (`C:\Users\mqrkd\Desktop\ME REVIEW\`)
- `CLAUDE.md` and `AGENTS.md`: the full rulebooks. Read `CLAUDE.md` on local threads.
- `QBANK\`: Git checkout of the private repository `wildampharos9000-create/qbank` (`main` branch). Holds `MASTER Question Bank.xlsx` (PC-only, not in Git), `QBank App\` (app code, tools, skills, agents, backups, `drillbank\`, `study\`), `TOPIC OUTLINE.md`, `TOPIC RULES.json`, and `_CONTEXT\` (`HANDOFF.md`, `START-HERE.md`, `DECISIONS.md`, `OPEN.md`, `WRITING-LADDER.md`, `CONTENT-TYPES.md`, `logs\`). Because `.git` is inside `QBANK\`, run Git commands against `QBANK\` (`git -C QBANK ...`; Git is at `C:\Program Files\Git\cmd\git.exe`).
- `READINGS\`: Obsidian study vault. Flat course folders: `N.0 Course Overview.md` first, then reading packs `N.1`, `N.2`, ... straight in the course folder (with Appendix A formula sheets inside each pack), then `Images\`. No `Reading Packs\` subfolder, and no reviewers or drills in the vault (`QBank App\study\<course>\` holds those). `tools\build-data.js` needs `READINGS\` reachable or it silently drops the reading packs.
- `SOURCES\`: PC-only (not in Git) — `INBOX\`, `To extract\`, `DONE\`, `Reference\`, plus Gemini book maps and book `PLAN.md` files under `SOURCES\To extract\_READ\gemini\<book>\`.
- `TUTORS\`: tutor context folders (`MATH TUTOR`, `MD TUTOR`, `PIPE TUTOR`).
- `_Archive\`: archived files. Never delete anything; move old files to `_Archive\` or extracted sources to `SOURCES\DONE\`. Ignore `LOOKSFAM` everywhere.

### In GitHub cloud threads (clone of `qbank` only, no PC access)
- Available: `bank/<Subject Area>.json` (read-only copy of all cards), `notes/` (read-only vault copy), `QBank App/`, `TOPIC OUTLINE.md`, `TOPIC RULES.json`, and `_CONTEXT/`. Python is `python3` in cloud threads (`py` on the PC).
- Not available: `MASTER Question Bank.xlsx`, `SOURCES\`, Gemini maps and book plans, `_Archive\`, backups, and API keys or tokens. Never ask for them and skip any job that needs them.

## Start of a thread and sharing work with Antigravity
- **Local PC threads**: Read `QBANK\_CONTEXT\HANDOFF.md` FIRST, then `QBANK\_CONTEXT\START-HERE.md` (and `CLAUDE.md`). Check "Who is working now" in `HANDOFF.md`: if it names **Antigravity**, stop and ask John before touching local files. Otherwise set it to `Claude Code` while working and set it back to `nobody` before stopping. Check "Notes for the other tool" in `HANDOFF.md` and save any new standing rules to memory and `QBANK\_CONTEXT\DECISIONS.md`. Always work in the `main` checkout of `QBANK\` — never use a Git worktree when touching `MASTER Question Bank.xlsx` (the workbook is not in Git).
- **Cloud threads**: Read `_CONTEXT/START-HERE.md` and only the files the job needs. Work on your own branch (never push to `main`, and never merge or open a pull request unless John asks). Put outputs only under `_CONTEXT/cloud-results/<job-name>/` and update `_CONTEXT/cloud-results/REPORT.md`. Never edit `bank/`, `notes/`, `app/`, or `sync/` (PC sync overwrites them), never create `.xlsx` files, and never edit `HANDOFF.md`, `OPEN.md`, `START-HERE.md`, `DECISIONS.md`, or `logs/` (the PC session updates those when applying your branch).

## Parallel threads and master workbook safety
- Never let two threads — or Claude and Antigravity — write to `MASTER Question Bank.xlsx` at the same time. Doing so can corrupt the workbook.
- Parallel threads may prepare work separately (different source files, different 40-card verification pages, different reading-pack courses, or cloud branches), but **only ONE local thread at a time** writes to `MASTER Question Bank.xlsx`, one result at a time, through the skills' scripts (`add_cards.py`, `apply_verdicts.py`, `apply_tags.py`), which back up to `QBank App\backups\` automatically.
- Closing check after local bank or app changes: `qbank_lint.py` -> `node tools/build-data.js` -> `node tools/test-logic.js` -> `buildtools\node\node.exe --experimental-require-module tools\test-ui.js`.
- Before stopping a local session: append a log entry to `QBANK\_CONTEXT\logs\`, trim `OPEN.md`, update `START-HERE.md` if the next step or batch changed, rewrite `HANDOFF.md` and set "Who is working now" to `nobody`, then run `powershell -File "QBANK\QBank App\tools\git-save.ps1" -Message "..."`. Always ask John before running `SYNC.bat` or `sync.ps1`. Tell John when a thread's work is done so he starts a new thread.

## Hard safety rules
- Never open, read, print, upload to Project Files, or commit `QBank App\publish-token.txt`, `QBank App\gemini-key.txt`, or any `*token*` or `*key*` file.
- Never delete files; move them to `_Archive\` or `SOURCES\DONE\`.
- Never run sync, publish, build-APK, Gradle, or scheduled tasks from cloud threads.

## Core workflow and domain rules
- **Free tools first**: Gemini (`tools\gemini_parse.py`, `tools\gemini_draft.py`) and PC scripts (`intake.py`, `classify.py`) do the first pass inside free daily limits. Never use a paid Gemini model, and never write Gemini output to the bank without a Claude check.
- **Skills and helpers**: Master copies live in `QBANK\QBank App\skills\` and `QBANK\QBank App\agents\` (installed copies in `C:\Users\mqrkd\.claude\`; sync with `QBank App\tools\sync-claude-config.ps1`). Skills: `reading-pack-builder`, `reviewer-builder` (on hold until next semester), `card-builder`, `question-extraction`, `verification` (renamed from `answer-verification` on 2026-11-25), `topic-tagging`, and `declauding` (targeted edits on prose and Basis lines). Helpers: `qbank-sorter`, `qbank-textbook`, `qbank-mapper`, `qbank-extractor`, `qbank-checker`, `study-writer`, `qbank-coder`, `qbank-runner`.
- **Card verification (`verification` skill)**: Two jobs per card — (1) verify the question (complete, one reading, consistent, still current; minimally reword if loose), then (2) verify the key against the settled question. End goal: a question with one factual answer (a printed key is evidence, never authority). Do all math in Python files, never in prose; settle conflicts by web lookup and name the source in `basis`; mark `UNCHECKED` only when no source settles it.
- **Phase 3c reading packs**: Reading packs only (in curriculum order from `WRITING-LADDER.md`), Mode A (textbook-anchored) or Mode B (fragment-assembled) per `_CONTEXT\CONTENT-TYPES.md`; run `tools\topic_brief.py` before drafting. Textbooks and modern standards win on physics, math, and tables; Philippine statutes and PRC definitions win on local codes; always flag real convention splits. Include `## Board-Exam Solving Guide (Under 3 Minutes)` and mirror it into `drillbank\<id>.json`; keep formula sheets inside each pack as Appendix A; write lesson drills (`.drill.json` and Markdown copy) only for Machine Design 1, Machine Design 2, Power Plant Engineering, and Industrial Plant Engineering; use full subject names (never course codes); include required diagrams; skip one-night packs.
- **Shared memory**: Save new standing rules to `QBANK\_CONTEXT\DECISIONS.md` (and under "Notes for the other tool" in `HANDOFF.md` when Antigravity needs to know). Notion (`mark's Space`, Agent Operating Guide v0.0.6) is also connected as shared memory and skills storage across Claude and Antigravity; `QBANK\_CONTEXT\` remains the live source of truth for QBank work.

## Where we are: the Notion roadmap (added 2026-11-25)
- John's to-do map is the Notion page **"QBank Roadmap (where we are)"** (https://app.notion.com/p/4236a668464681f2962df94bee6e39e2). Phases -> jobs -> tasks with checkboxes. Tags: cloud = can run here; PC = needs John's PC; John = only John.
- When John says "continue <task>", find that task on the page and do it. Pick only tasks tagged cloud.
- When a task is done, tick it on the page (if Notion is connected here), and in any case write it in `_CONTEXT/cloud-results/REPORT.md` so the PC session can tick it.
- Do not ask John to decide card conflicts, code fixes or number formats: settle them with the `verification` skill and your own judgment, and write the reason in `basis`. Ask John only about things only he can do.
- Open a pull request when a job is finished; the PC session merges it after the tests pass.
- Any AI may add, split, reword or reorder tasks on the roadmap when new steps turn up.
- Google Drive (connector) holds a synced copy of the whole `ME REVIEW` folder. Read source books, Gemini maps (`SOURCES/To extract/_READ/gemini/<book>/MAP.md`, `PLAN.md`) and the workbook copy from there. You cannot write to Drive: put packs, cards.json and verdict files under `_CONTEXT/cloud-results/<job>/` on your branch, and the PC applies them.
- Gemini in the cloud (secret added and tested OK on 2026-11-25; no GEMINI_API_KEY variable exists, the environment adds the key itself): since John has added his Gemini key as a project secret (header `x-goog-api-key`, site `generativelanguage.googleapis.com`), run `GEMINI_KEY_VIA_PROXY=1 python3 "QBank App/tools/gemini_parse.py" ...`; the secret is added to each request for you, and you never see the key. Free-tier limits are shared with the PC (same key), and the cloud's call counter does not know the PC's, so keep cloud Gemini jobs small and note the calls used in REPORT.md. Never use a paid model.
- Helpers and skills in the cloud (2026-11-25): copies live in the repository's `.claude/agents/` and `.claude/skills/`, so cloud threads can hand work to the helpers (`study-writer` per pack, `qbank-checker` per 40-card page, `qbank-extractor` per source, `qbank-runner` for tests) the same way the PC does. Their PC paths mean the same folders in the clone or on Google Drive; use `python3` where they say `py`.
