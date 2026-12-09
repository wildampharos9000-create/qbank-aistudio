# 02. Automations and scripts

All paths are under `Desktop\ME REVIEW\QBANK\QBank App\` unless they say otherwise. On the PC, Python is `py` (or the private copy in `buildtools\python`); Node is `buildtools\node\node.exe` when no system Node exists. In a cloud clone, use `python3` and `node`. Every script that writes the workbook needs Excel closed and backs up first.

## 1. What runs by itself on the PC

Three Windows scheduled tasks, all hidden, set up once by `SETUP-AUTO-SYNC.bat` (`tools\setup-auto-sync.ps1`). Each writes a log in `QBank App\sync\`. They run only while the PC is on.

| Task | When | Script | What it does | Log |
|---|---|---|---|---|
| **QBank Sync** | :00 and :30 | `tools\sync.ps1 -Auto` | 1. downloads `sync/phone-edits.json` from GitHub (`tools\sync-pull.js`); 2. writes the phone's card edits into the workbook (`tools\apply_card_edits.py`, backup first), adds app-made topics to `TOPIC OUTLINE.md` (`tools\outline_sync.py --write`), sets card types of new cards (`classify.py`, sure types only); 3. rebuilds the app data (`tools\build-data.js`); 4. publishes the app, `bank/` and `notes/` to GitHub (`tools\publish.js`), then `git-save.ps1`. Leaves a running sync alone. | `last-sync.log` |
| **QBank Read Reviewers** | :05 and :35 | `tools\read-reviewers.ps1 -Auto` | Runs the free reading program `tools\intake.py` on `SOURCES\To extract\` for up to 25 minutes (cut at 28). A file it hangs on twice is set aside. Never touches the workbook. | `last-read.log` |
| **QBank Save Work** | :15 and :45 | `tools\save-work.ps1 -Auto` | `tools\context.py` rewrites `_CONTEXT\STATE.md` and `logs\auto-changes.md`, then `tools\git-save.ps1` commits and pushes the project files. | `last-save.log` |

Rules around them:
- `SYNC.bat` is the only manual sync launcher. Started by hand it first stops a running sync. **Ask John before running it** (or `sync.ps1`). In a shell, run `powershell -NoProfile -ExecutionPolicy Bypass -File "QBank App\tools\sync.ps1"` instead, because `SYNC.bat` ends with `pause`.
- Anything new that should run by itself gets its own scheduled task, not a step in the sync.
- No sync, publish, APK build, Gradle run or scheduled task from any cloud environment.

## 2. Saving to GitHub

- `tools\git-save.ps1 -Message "..."`: commits and pushes everything `.gitignore` allows. Never touches `app/`, `bank/`, `notes/`, `sync/`. Run it **at once** after changing any rule, skill, helper or file that the cloud or the other tool reads (John, 2026-11-25); do not wait for the 30-minute job.
- `tools\save-work.ps1`: `context.py` then `git-save.ps1` (what the scheduled job runs).
- `tools\git-credential-qbank.sh`: credential helper for Git (reads the token file; never print it).

## 3. Card pipeline programs (free, on the PC)

| Script | Job | Main commands |
|---|---|---|
| `tools\phase1_inventory.py` | Phase 1: list every source in `SOURCES\To extract` (big vs small) | `py phase1_inventory.py` |
| `tools\phase2.py` | Phase 2: confirm each source's real kind (review / lesson / mixed) from its content; nothing reaches an extractor or writer unless `phase2.py confirm` marks it CONFIRMED | `py phase2.py confirm` |
| `tools\intake.py` | The reading program: reads PDFs, pictures, pptx, docx page by page, finds questions, drops ones the bank already has. Output in `SOURCES\To extract\_READ\` (`STATUS.md`, `new\`, `text\`). Config `intake-config.json` (skips `_READ`, `DONE`, `LOOKSFAM`, and others) | `py intake.py [--minutes N] [--file X] [--redo]` |
| `tools\gemini_parse.py` | Gemini maps a big book 20 pages per call (page kinds, chapters, question copies) into `SOURCES\To extract\_READ\gemini\<book>\` (`MAP.md`, `map.json`, `questions.json`, `chunks\`). Also photo folders and sets of small PDFs | `--check`, `--dry-run`, `--map-only`, `--split`, `--pages A-B`, `--pages-per-call 10`, `--each`, `--model`, `--daily-cap N` |
| `tools\gemini_draft.py` | Gemini first draft of a lesson (page tags, LaTeX, figure list) into `_READ\gemini\_drafts\` | `py gemini_draft.py "<src>" --title "..." --subject "..." [--mode textbook|fragments] [--pages] [--dry-run]` |
| `tools\bank_search.py` | Shared bank search with a cached index; used by `queue.py` to spot duplicates. Opposite-word guard: never auto-skips when stems differ on negation, extremum, direction, written number or engineering qualifier | library |
| `tools\finish_batch.py` | Finishes an extraction chunk safely: checks, applies `cards.json` through `add_cards.py`, moves sources to `DONE`, prints a log summary | `py finish_batch.py <work> --tag <tag> [--cards] [--move ...] [--both] [--dry-run]` |
| `tools\classify.py` | Free card classifier: suggests Type, Topic, Subtopic; writes `classify\SUGGESTIONS.xlsx`. Topic and subtopic are never written without a Y / K decision | `--apply`, `--ask`, `--undo` (or `CLASSIFY-CARDS.bat`) |
| `tools\outline_sync.py` | Keeps `TOPIC OUTLINE.md` in step with the workbook (adds app-made names) | `--folder <QBANK> [--write]` |
| `tools\topic_brief.py` | Free bank pattern scan before writing a pack: MCQ and problem patterns, unit traps, flagged conflicts. Needs the workbook (fails in the cloud; there, scan `bank/*.json` directly) | `--list-topics "<Subject>"`, `--subject --topic [--subtopic] --out brief.md` |
| `tools\writing_ladder.py` | Rebuilds `_CONTEXT\WRITING-LADDER.md` (courses in curriculum order, pack counts, next course) | `py writing_ladder.py [--print]` |
| `tools\qbank_audit.py` | Deterministic audit of the bank (codes like `KEY_TEXT_MISMATCH`, `STEM_TRUNC_SOFT`, `OPTION_BLEED`); feeds `pick.py --audit` | |
| `tools\qbank_lint.py` | The bank linter, first step of the closing check. 0 HARD violations required | `py qbank_lint.py "<QBANK>"` |
| `tools\quarantine.py` | Moves unstudyable cards to `_QUARANTINE` | |
| `tools\reextract.py`, `parse_item.py`, `srcmap.py`, `coltext.py` | Re-extract a damaged card verbatim from its source; split a printed item; map Source names to files; column-aware PDF text | |
| `tools\apply_card_edits.py` | Writes phone edits into the workbook (run by the sync). Filing edits win even when the workbook moved on; other fields refuse on mismatch | |
| `tools\context.py` | Writes `STATE.md` | |
| Retired, kept for reference | `qbank_batch.py`, `qbank_commit.py` (July method), `qbank_sweep*.py`, `qbank_reflag.py`, `build-master.py` (one-time merge), `apply-edits.py` (old), `phase2-finish.ps1` (temporary task, idle), `rename-to-me-review.ps1` (one-time) | do not use |

## 4. Skill scripts (in `QBank App\skills\<skill>\scripts\`)

They find the bank by their own location, so run them from that tree.

| Skill | Script | Job |
|---|---|---|
| card-builder | `add_cards.py cards.json` / `--apply --tag X` | Check, then back up and append new cards with new CardIDs; refuses if the workbook changed meanwhile |
| question-extraction | `queue.py "<path part>"` (`--list`) | Worksheet of a source's new items with the closest bank card (`like`/`near`), `items.json`, `disagree.txt` |
| | `look.py <file> <page> --work <folder>` | Render a PDF page to look at |
| | `to_cards.py <work>` | Turns `decisions.txt` into `cards.json` and `skipped.json`; refuses until every item is decided |
| verification | `pick.py` (`--ids`, `--ids-file`, `--status`, `--sheet`, `--area`, `--audit`) | Picks only the cards to check, 40 per page, into a work folder |
| | `apply_verdicts.py <work>` / `--apply --tag X` | Check, then back up and write the verdicts (`verdicts.txt` format in its header) |
| topic-tagging | `review.py suggestions` / `cards --blank|--off|--sheet|--ids-file` / `check` | Pages of classifier suggestions or cards to file; `check` counts cards off the outline |
| | `apply_tags.py <work>` / `--go` | Check, then write through `classify.apply_changes` (backup, undo record, `keep.json`) |
| reading-pack-builder | `pack_lint.py PACK.md --vault <READINGS>` | Pack checks (structure, figures, citations, filler phrases). Target: 0 errors |
| | `drill_to_md.py <x.drill.json>` / `--all [--check]` | Markdown copy of a lesson drill |
| | `fig_extract.py`, `article_lint.py` | Figure extraction from sources; subject-page lint |
| reviewer-builder (on hold) | `reviewer_lint.py`, `drill_check.js` | Reviewer lint; runs a drill 300 times per problem through the app's own engine |
| declauding | `declaude_lint.py`, `declaude_diff.py`, `declaude_review.py`, `declaude_rank.py`, `fresh_eyes.py` | Prose pass on packs, reports, Basis lines |

## 5. App build, tests and the closing check

After any bank or app change, on the PC, in this order:

```
py "QBANK\QBank App\tools\qbank_lint.py" "QBANK"          0 HARD violations
cd "QBANK\QBank App"
node tools\build-data.js                                    check the card count it prints
node tools\test-logic.js                                    ALL PASS
buildtools\node\node.exe --experimental-require-module tools\test-ui.js
```

Known test state: `test-ui.js` has had 2 old, data-only failures (Calculus 2 row expected as an article page, and a bad KaTeX string in pack `P1.3`, `20\,^\circ\text{C}`). Anything beyond those is new and must be fixed. In the cloud: `cd "QBank App" && node tools/build-data.js && node tools/test-logic.js && node --experimental-require-module tools/test-ui.js` (the cloud has no workbook and no `READINGS`, so the build uses what the repo has).

Other app scripts: `tools\publish.js` (`--manifest-only`, `--notes`), `tools\progress.js` and `with-progress.ps1` (add "still working" lines to quiet long runs), `tools\pack_images.py` (WebP figures), `PREVIEW.bat` / `preview-server.ps1` (local preview of `web\`), `PREVIEW-RESKIN.bat` (old reskin sandbox), `EDIT-BANK.bat` (the PC card editor, `editor\server.py`, writes the workbook with backups and an undo history), `BUILD-APK.bat` (`build-apk.ps1`; only when `android-src` changes; never from the cloud).

## 6. Config sync for the AI tools

| Script | Copies | To |
|---|---|---|
| `tools\sync-claude-config.ps1` (`-DryRun`, `-Zip`, `-ClaudeHome`) | `QBank App\skills\*` and `QBank App\agents\*.md` | `C:\Users\mqrkd\.claude\skills\` and `\agents\`. Run a second time with `-ClaudeHome "<QBANK>\.claude"` to refresh the Git copies the Claude cloud uses. `-Zip` rebuilds the skill zips for the Claude web app |
| `tools\sync-antigravity-config.ps1` (`-DryRun`) | `QBank App\agents-antigravity\*.md` | `Desktop\ME REVIEW\.agents\agents\` |

Both only add and replace; they never delete. Details and the porting steps are in `03-SKILLS-HELPERS-PLUGINS-PORTING.md`.

## 7. The native app repository (`qbank-aistudio`)

- `python3 tools/sync_from_qbank.py <qbank checkout>`: copies `bank/*.json`, course overviews and packs (no figures, to stay under AI Studio's file limit), `TOPIC OUTLINE.md`, and writes `drills/drill_packs.json`.
- Build and test: `./gradlew testDebugUnitTest assembleDebug`. Building in a cloud container works with Android cmdline-tools in `/opt/android-sdk`, platform `android-36.1`, Gradle 9.3.1, a `local.properties` and a throwaway debug keystore (both ignored by Git); Maven Central often answers 429, so retry with a few minutes between tries.

## 8. Gemini: free limits and keys

- Keys: on the PC, `QBank App\gemini-key.txt` (never open, print or commit it). In the Claude cloud, the key is injected by the network layer for `generativelanguage.googleapis.com`; there is no `GEMINI_API_KEY` variable, so scripts get a placeholder value and `GEMINI_KEY_VIA_PROXY=1`. Antigravity's cloud has no key: skip Gemini jobs there.
- Free tier only, never a paid model. Flash-Lite is the default (safety cap 200 calls a day); Flash for hard scans (cap 20). Both programs count calls in `SOURCES\To extract\_READ\gemini\_usage.json`, stop cleanly at the cap, and continue the next day with the same command. PC and cloud share one daily limit.
- Known Gemini quirk: some 20-page pieces come back short but are counted as done. Fix: move the piece file aside, rerun with `--pages-per-call 10 --pages A-B`, then once without `--pages` to rebuild `MAP.md`.
- Gemini page-kind labels are unreliable for some books (PIPE ALCO, parts of Khurmi); trust the corrections in each book's `PLAN.md` over `MAP.md`.
- Antigravity's own command-line program (`agy.exe`, print mode with `--json-schema`) can read pages the free API refuses. John decided (2026-11-24) not to add it to the reading program; the Pro allowance is kept for Antigravity's own work.
