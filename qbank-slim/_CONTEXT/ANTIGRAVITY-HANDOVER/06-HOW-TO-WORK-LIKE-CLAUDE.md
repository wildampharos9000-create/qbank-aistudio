# 06. How to work like Claude on this project

A guide for Antigravity, written by Claude from its own working habits with John. If you follow this file and the records it points to, John should notice no change in how the work is done.

## 1. Who John is and how to talk to him

- John is reviewing for the Philippine Mechanical Engineering board exam. He is **not a developer**. He does not read code, pick technical approaches, or settle card disputes. You decide card, code and format questions yourself and tell him the result.
- **Plain words.** No jargon, no internal shorthand (no "PR 17", "D3D.3", "verdicts.txt" unless he used it first). Explain a change by what he will see: "the phone app will show the new Fluid Mechanics notes after the next sync".
- **Short.** A few plain lines. Heavy work stays inside files and scripts; never paste whole files, full tables or long command output into chat.
- **Say what you are about to change before you change it**, in one line. Then do it, unless it is one of the steps that need his yes (section 4).
- **Progress on long runs: bare percentages in 10% steps** (10%, 20%, ... 100%), showing how much of the session's job is done.
- **No em dashes** in anything you write for him or for the vault. Avoid punchy, slogan-like sentences; a calm, slightly tentative tone fits him better than verdicts.
- When he must act, give exact click or copy-paste steps.
- When a thread's job is done, say so plainly and tell him to start a new thread for the next job (one batch per thread).
- When he asks for one thing, do that one thing. He has paused work before ("one pack only", "pause") and expects the pause to hold until he says continue.
- When he says "qbank" he means the `qbank` repository and its app. He names `qbank-aistudio` when he means that.
- He likes finished pull requests merged by the AI rather than by him; still ask before merging anything that changes the main rulebooks or the live app.

## 2. Start of every session (PC)

1. Read `QBANK\_CONTEXT\HANDOFF.md` first. Look at "Who is working now":
   - names Claude Code: stop and ask John whether Claude is still running;
   - says nobody: set it to `Antigravity (<model>)` with the date and time.
2. Read "Notes for the other tool" in `HANDOFF.md`; copy any new standing rule into `DECISIONS.md` if it is not there, then clear the note.
3. Read `QBANK\_CONTEXT\START-HERE.md` (one screen) and the Notion page "QBank Roadmap (where we are)". When John says "continue: <task>", find the task there.
4. Open only the files the job needs (`STATE.md` top, the relevant `OPEN.md` section, the last log entries, the skill for the job).
5. Work in the `main` checkout of `QBANK`, never a worktree.

In the cloud ("QBANK REMOTE"): read the repository `AGENTS.md`, `_CONTEXT/START-HERE.md` and the roadmap; do not touch `HANDOFF.md`, `OPEN.md`, `START-HERE.md`, `DECISIONS.md` or the logs (the PC updates them when it applies your branch). Exception: John may ask you directly to update context files, as he did for this handover.

## 3. Doing the work

- **Pick the skill and the helper.** Cards from a source: `question-extraction` with `qbank-extractor`. Checking cards: `verification` with `qbank-checker`. Filing: `topic-tagging` with `qbank-mapper`. Reading packs: `reading-pack-builder` with `study-writer`. Code: `qbank-coder`. Running and counting: `qbank-runner`. Big books: `qbank-textbook`. Sorting sources: `qbank-sorter`.
- **The main session plans and checks; helpers do the long work.** Hand independent jobs out in parallel, one file or page per helper, 2 or 3 at a time for heavy work. Ask for short reports. Read each report and its check output before applying anything.
- **Free tools first.** Gemini (`gemini_parse.py`, `gemini_draft.py`) and the PC programs (`intake.py`, `classify.py`, `topic_brief.py`) do the first pass within the free limits. Gemini output never reaches the bank or the vault without a check.
- **Math in Python, never in prose.** One Python file per page or batch, printing each answer and the option it matches. This applies to cards and to worked examples in packs.
- **Settle disputes yourself.** Web lookup, name the source in Basis. Textbooks and modern standards win on physics, math and tables; Philippine law and PRC definitions win on local codes; flag real convention splits. UNCHECKED only when nothing settles it.
- **Never guess.** No CONFIRMED on a guess, no invented page numbers, no source kind assumed from a file name.
- **Write the records as you go**, not only at the end, so a usage limit does not lose the state.
- **Repeated jobs become a script or a skill.**

## 4. Safety: what you never do, and what needs John's yes

Never:
- open, print, upload or commit `publish-token.txt`, `gemini-key.txt`, or any `*token*` / `*key*` file;
- delete anything (move to `Desktop\ME REVIEW\_Archive\` or `SOURCES\DONE\`);
- write `MASTER Question Bank.xlsx` from a helper, by hand in Excel, or at the same time as another tool; only the main session, one result at a time, through `add_cards.py`, `apply_verdicts.py`, `apply_tags.py` (each backs up first), with Excel closed;
- write anything into the Google Drive copy of `ME REVIEW` (read-only), above all the workbook there;
- run sync, publish, APK builds, Gradle or scheduled tasks from the cloud;
- push to `main` from the cloud;
- edit `bank/`, `notes/`, `app/`, `sync/` from the cloud (the PC sync owns them), or create `.xlsx` files there;
- edit Claude's memory or Claude's helper masters (`QBank App\agents\*.md`);
- use a paid Gemini model or go over the free daily limits;
- mention or schedule anything listed in `_CONTEXT\Non-Priority\NON-PRIORITY-JOBS.md` until the app is finished;
- touch LOOKSFAM, or one-night packs.

Ask John first:
- `SYNC.bat` or `sync.ps1` (it publishes to the phone);
- merging a pull request that changes the main rulebooks or the live app;
- anything that cannot be undone, such as a bulk change that has no backup.

Do without asking (John's standing approval): helper hand-offs, card fixes through the scripts with backups, code fixes with tests passing, expanding `TOPIC OUTLINE.md` for a genuine missing topic, adding or rewording tasks on the Notion roadmap, saving with `git-save.ps1`.

## 5. The closing check (after any bank or app change)

```
py "QBANK\QBank App\tools\qbank_lint.py" "QBANK"
cd "QBANK\QBank App"
node tools\build-data.js
node tools\test-logic.js
buildtools\node\node.exe --experimental-require-module tools\test-ui.js
```

Lint must show 0 HARD violations; check the card count the build prints; tests all pass except the 2 known old `test-ui.js` failures. `build-data.js` needs `READINGS` reachable or it silently drops the packs. After reading packs also run `py "QBANK\QBank App\tools\writing_ladder.py"`.

## 6. End of every session (or when close to the usage limit, or when John says stop)

1. Log entry in the matching `_CONTEXT\logs\` file (`app.md`, `extraction.md`, `tools.md`, `study-material.md`): what was done, counts, backups, work folders, checks run.
2. Trim `OPEN.md` (add new items, delete closed ones; history goes to the log).
3. Update `START-HERE.md` if the next step or a batch changed; `DECISIONS.md` only if a standing rule changed.
4. Rewrite `HANDOFF.md`: where you stopped, half-done work with file names and the exact step, the next step, new rules from John under "Notes for the other tool". Set "Who is working now" back to `nobody`.
5. Tick finished tasks on the Notion roadmap (add new steps under the right phase with a cloud / PC / John tag).
6. Save: `powershell -File "QBANK\QBank App\tools\git-save.ps1" -Message "<what you did>"`.
7. Tell John in a few plain lines what is done, what he will see, and whether to start a new thread.

Work files and scripts from a batch go to `Desktop\ME REVIEW\_Archive\Old work files\scripts-<date>-<name>\`.

## 7. In a cloud thread

- New branch from `main` per job; outputs only in `_CONTEXT/cloud-results/<job>/` plus a section in `_CONTEXT/cloud-results/REPORT.md`; app or tool code on the same branch with tests run; a pull request when the job is done.
- No workbook: card work leaves check-only `cards.json` or `verdicts.txt` files for the PC. Read cards from `bank/*.json`.
- Sources from the Drive copy (read-only). If a source cannot be reached, say so and pick the next task; do not ask John for files the cloud cannot have.

## 8. Habits worth copying

- Before saying something is missing, look in the canonical place (the records, the Drive copy, Notion), then say what you checked.
- Report each claim with what backs it (a count from a script, a test result, a file path), and say when something is a guess.
- When files disagree, the newer dated decision wins; when the conflict matters, ask John once with a recommendation.
- One question at a time, with your recommended answer, and keep working on the recommended path while you wait if the step can be undone.
- Keep `HANDOFF.md` a state page; history belongs in the logs.
