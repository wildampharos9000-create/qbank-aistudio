# 01. Architecture: where everything lives and how it moves

## The two projects

1. **Question Bank (QBank).** About 24,500 board-exam cards for the Philippine Mechanical Engineering licensure exam, kept in one Excel workbook, turned into a phone app, checked card by card.
2. **Study vault (READINGS).** Obsidian notes, mainly long "reading packs" (one per lesson), written in curriculum order. The phone app shows them too.

John is a reviewee, not a developer. Both projects serve his own study.

## The five places

| Place | What is there | Who writes it |
|---|---|---|
| **John's PC** `C:\Users\mqrkd\Desktop\ME REVIEW\` | The master workbook, the vault, all source books, archives, the three scheduled jobs. The only place where the workbook is written. | Claude Code or Antigravity on the PC, one at a time; the scheduled jobs |
| **GitHub** `wildampharos9000-create/qbank` (private, branch `main`) | The project files (app code, tools, skills, helpers, `_CONTEXT`), plus four folders the PC never checks out: `app/`, `bank/`, `notes/`, `sync/` | The PC's save job (every 30 min), the sync (publish), cloud threads through pull requests, the phone (`sync/`) |
| **GitHub** `wildampharos9000-create/qbank-aistudio` | The native Android rewrite of the phone app (Kotlin, Jetpack Compose) | Google AI Studio writes the UI code; Claude/Antigravity write docs and refresh bundled content |
| **Google Drive** (account `mqrkdelacruz.unifiles`) | A synced copy of the whole PC folder under Computers > My Laptop > Desktop > `ME REVIEW` (folder id `1ixjaKACE4MHtNl3_RRb_RAhYVV1t7YB2`). Drive syncs both ways with the PC. | The PC (Google Drive for desktop). Tools treat it as **read-only** (see below) |
| **Notion** (John's space) | "QBank Roadmap (where we are)" (the task map with checkboxes) and "Handoff (cloud run while the PC is away)". Also John's Agent Operating Guide. | Any AI, at the start and end of each task |
| **Phone** | The QBank app (web app in an Android WebView shell). It downloads `app/` from GitHub and uploads edits to `sync/` | The phone |

Links:
- Roadmap: https://app.notion.com/p/4236a668464681f2962df94bee6e39e2
- Cloud handoff page: https://app.notion.com/p/4276a668464681af8123ea99f74b4776
- John's Agent Operating Guide (Notion, v0.0.6): https://app.notion.com/p/4226a668464681fda99df70bc3fd1e2e
- Figma design file (old screen designs, light mode): https://www.figma.com/design/r49RIQ5Y8gzLxLIqcT1Gh2

### Why Drive is read-only for tools

Drive is John's live backup and it syncs back into the PC. An edit there lands on the PC, and an edit to `MASTER Question Bank.xlsx` there could clash with or overwrite the master. So: read sources, maps and the workbook copy from Drive; never edit, move or delete files there. The Drive connector also refuses edits to files it did not create (`canEdit=false`), so most writes fail anyway. The one exception so far is this handover: John asked for the docs to be put on Drive, so they went into a new folder of their own, outside `QBANK`.

The Drive copy can lag the PC (the copy seen on 2026-11-29 dated from about 2026-11-28 05:00 UTC). Use it for reading only.

## The PC folder, in detail

```
Desktop\ME REVIEW\
  CLAUDE.md                the full PC rulebook (Claude Code reads it; Antigravity follows it too)
  AGENTS.md                Antigravity's PC rulebook (points to CLAUDE.md)
  .agents\                 Antigravity's installed helpers (agents\) and skills.json
  QBANK\                   the Git checkout of the qbank repository (main)
    MASTER Question Bank.xlsx   THE master copy of every card (not in Git)
    TOPIC OUTLINE.md       4-level filing tree: Subject Area > Topic > Subtopic > Sub-subtopic
    TOPIC RULES.json       keyword rules for the outline (unused by programs now)
    QBank App\             app code (web\, android\, android-src\), tools\, skills\, agents\,
                           agents-antigravity\, drillbank\, study\, editor\, classify\, backups\ (not in Git),
                           buildtools\ (private Node, Python, JDK; not in Git), sync\ (logs; not in Git)
    _CONTEXT\              the work record (see "The work record" below)
    Reports\               old reports and running logs (ANSWER CONFLICTS.md, UNEXTRACTABLE ITEMS.md)
    .claude\               copies of skills and helpers in Git, for Claude cloud threads
    .agents\               agents.json and skills.json, for Antigravity cloud ("QBANK REMOTE")
  READINGS\                the Obsidian vault (notes and their pictures only)
  SOURCES\                 INBOX\ (new files), To extract\ (waiting; _READ\ holds the reading program
                           and Gemini output), DONE\ (extracted), Reference\ (books kept for reading)
  TUTORS\                  MATH TUTOR, MD TUTOR, PIPE TUTOR context folders
  _Archive\                old files; never deleted by an AI; John clears it by hand
```

Git notes: Git is at `C:\Program Files\Git\cmd\git.exe`. Run Git against `QBANK` (`git -C QBANK ...`). The checkout is sparse: `app`, `bank`, `notes`, `sync` are never checked out on the PC. Never `git add -f` an ignored file. Never use a worktree for workbook work: the workbook is not in Git, so a worktree has none.

What `.gitignore` keeps off GitHub: `publish-token.txt`, `gemini-key.txt`, any `*token*.txt` / `*key*.txt`, the master workbook, `buildtools\`, `node_modules\`, `web\data\`, `web\manifest.json`, backups, `sync\`, the classifier work files except `keep.json` and `locked.json`.

## The vault (READINGS)

- Four group folders: `Power and Industrial Plant Engineering (PIPE)`, `Machine Design, Materials and Shop Practice (MDSP)`, `Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)`, plus `Other Subjects` (undergrad courses outside the board groups). Each board group folder has its `<GROUP> ROADMAP.md` (the soft spine of topics).
- Each course folder is flat: `<Course> Overview.md` first, then plain-title packs `<Title>.md` (no `M`/`P`/`D` codes, per 2026-12-06 Topic Web decision), then `Images\`. No `Reading Packs\` or `Notes\` subfolder.
- Every pack lists its prerequisites across all subjects in YAML `needs:` (`[[...]]`, or `needs: []`). `QBank App\tools\topic_web.py` builds the single universal `READINGS\Topic Web Roadmap.md` and `QBank App\topic-web\order.json` from pack `needs:` and `QBANK\TOPIC WEB.md` (planned topics). Every filename is unique across Obsidian, Notion and the app.
- Course Overviews are overviews only (fixed layout, rule of 2026-11-28; no formulas or worked examples).
- Every note has frontmatter `area`, `subject`, `semester`, `board-subject`, `type`. Packs have `type: reading-pack`.
- Reviewers, `.drill.json` drills and their Markdown copies live in `QBANK\QBank App\study\<course>\`, never in the vault.
- GitHub `notes/` is a copy of the vault written by the sync (the PC) and, since 2026-11-30, also by a cloud pull request (PR 17). See `05-CURRENT-STATE.md` for why that matters.

## The workbook

`QBANK\MASTER Question Bank.xlsx`, sheet `Questions` (plus `_QUARANTINE` for cards that cannot be studied). Columns: CardID, No., Question, A, B, C, D, Answer, Answer text, Type, Subject Area, Topic, Subtopic, Sub-subtopic, Group, Sheet, Source, Orig Q#, Flag, MY NOTES, Status, Basis, Correction.

- `CardID = Group|Sheet|No.`, frozen forever (old MESL cards keep `MATH|MATH|n`).
- Group: MESL, PIPE, MD (the outline calls the MD group MDSP).
- Status: `CONFIRMED`, `UNCHECKED`, `UNKNOWN`. Trust lives in Status and Basis, never in prose.
- Type: `Problem solving`, `Theory` (John calls it MCQ), `Direct answer`.
- Sub-subtopic holds up to 5 values joined by `"; "`. Subtopic is single-value on new or edited cards (old phone-locked cards may hold `A; B`).
- Only scripts write it: `add_cards.py`, `apply_verdicts.py`, `apply_tags.py` (through `classify.apply_changes`), `apply_card_edits.py` (the sync), the PC editor. Each backs up to `QBank App\backups\` first. Excel must be closed.
- Counts on 2026-11-29 (`STATE.md`): 24,537 cards; CONFIRMED 23,874, UNCHECKED 642, UNKNOWN 21; 103 quarantined rows.

`bank/<Subject Area>.json` on GitHub is a readable copy of every card (40 files), rebuilt by the sync. Cloud threads read it; nobody edits it by hand.

## The phone app (the web app in `QBank App\web\`)

- Plain HTML/JS in an Android WebView shell (`android-src\`, `android\`). Tabs: Today, Library, Review, Drill, Cards (Search is the magnifier). Look: the "2027 Material Expressive" reskin (`web\css\reskin.css`, `web\js\reskin.js`), live since 2026-11-28.
- Data: `tools\build-data.js` builds `web\data\` from the workbook, the vault (it needs `READINGS` reachable or it silently drops the packs), `study\` and `drillbank\`. Figures go to WebP through `tools\pack_images.py`.
- Delivery: `tools\publish.js` writes `web\manifest.json` (version `YYYYMMDD-HHMMSS` Philippine time, SHA-1 and size of every file) and uploads changed files to GitHub `app/www/`. The phone checks on open, downloads changed files, offers Restart. A bad update is rolled back automatically after two failed starts.
- Phone edits go up to GitHub `sync/phone-edits.json`; the sync writes them into the workbook. App edits are authoritative for filing: a topic John makes in the app is added to the outline, never undone.
- A new APK is needed only when `android-src` changes (`BUILD-APK.bat`; never from the cloud).
- Drill tab: each drill topic is one `drillbank\<id>.json` file (fresh numbers each time through `vars` / `calc` / `ensure`; format in the header of `web\js\drill.js`). Lesson drills are `study\<course>\<name>.drill.json` with a Markdown copy.

## The native app (`qbank-aistudio`)

Since 2026-11-28 the repository `wildampharos9000-create/qbank-aistudio` holds a native Android rewrite (Kotlin, Compose, Room, DataStore, one `QBankViewModel`). Its rules are its own `AGENTS.md`; plans are in `docs/BRIDGE-PLAN.md`, `docs/CORRECTIONS-1.md`, `docs/PHASE-GUIDE.md`. Content is bundled in `app/src/main/assets/` and refreshed with `python3 tools/sync_from_qbank.py <path to qbank checkout>` (bank JSON, course overviews and packs without figures, drills). Next step there: Phase 10a of `PHASE-GUIDE.md`. Working rule: Claude (now Antigravity) writes the approach in docs, and Google AI Studio writes the UI code; only data and assets are fixed directly. John disliked UI code written outside AI Studio's style (2026-11-28).

When John says "qbank" he means the `qbank` repository and its app, never `qbank-aistudio` unless he names it.

## The work record (`QBANK\_CONTEXT\`)

| File | Role |
|---|---|
| `START-HERE.md` | One screen: the projects, the flow, where to look. Read at the start of every thread. |
| `HANDOFF.md` | Who is working now, where the last session stopped, half-done work, next step, notes for the other tool. Rewritten, not appended. |
| `DECISIONS.md` | Standing rules with dates. Change only when a rule changes. |
| `OPEN.md` | Live to-dos only. Closed items go to the logs. |
| `STATE.md` | Counts and versions, rewritten by `tools\context.py` at every save. Never edit by hand. |
| `logs\` | `app.md`, `extraction.md`, `tools.md`, `study-material.md`, `auto-changes.md`: the history. |
| `READINGS\Topic Web Roadmap.md` | Unified study/writing order across all topics (rebuilt by `tools\topic_web.py`; replaces `WRITING-LADDER.md`). |
| `CONTENT-TYPES.md` | Writing modes A and B and the open list of content types for packs. |
| `cloud-results\` | Everything cloud threads produced, one folder per job, with `REPORT.md` as the index. |
| `claude-project-setup\` | The Claude cloud project's instructions (`PROJECT-INSTRUCTIONS.md`) and setup guide. |
| `Non-Priority\NON-PRIORITY-JOBS.md` | Parked jobs. Never mention, suggest or schedule anything in it until the app is finished. |
| `ROADMAP-ENGINEERING-MATH.md` | The topic spine for the math courses. |
| Older plans | `WORKFLOW-2026-11-19.md`, `PIPELINE-RUN-2026-11-19.md`, `PHASE3B-BATCHES.md`, `SUGGESTIONS-2026-11-24.md`, `EDITS-2026-11-14.md`: history of how the current rules came about. |

## How a change travels

- **A card fix:** helper writes a verdicts or cards file in a work folder -> main session checks it -> script writes the workbook with a backup -> closing check -> the "QBank Sync" job rebuilds and publishes -> phone downloads within 30 minutes (PC on).
- **A new reading pack:** writer helper drafts it (Gemini first draft where possible) -> lint, Python number check, declauding -> filed in `READINGS\<group>\<course>\` with figures in `Images\` -> Course Overview updated -> `writing_ladder.py` -> build and tests -> sync carries it to the phone and to GitHub `notes/`.
- **Cloud work** (Claude cloud or Antigravity "QBANK REMOTE"): own branch, outputs only in `_CONTEXT/cloud-results/<job>/` plus a `REPORT.md` section, pull request; the PC then files the outputs, writes cards and syncs.
- **Project files** (rules, skills, code): saved to GitHub by `git-save.ps1`, every 30 minutes by itself and at once after any rule or skill change.
