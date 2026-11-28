# QBank — ME Board-Exam Question Bank App

An offline Android app built from the Q-BANK project: all 8,500+ questions from the MATH / MD / PIPE workbooks, browsable by course outline (semester → course → topic → subtopic) or by source sheet, with worked solutions and verification flags, spaced-repetition flashcards, a primer hub rendered from the Obsidian vault notes, full-text search, and in-app re-import of updated workbooks.

## Building the APK

Double-click **`BUILD-APK.bat`**. The first run downloads the build toolchain (~1 GB: JDK 17, Android SDK, Gradle) into the local `buildtools\` folder — nothing is installed system-wide. Later runs reuse it and take a couple of minutes. The finished **`QBank.apk`** appears next to the .bat file; copy it to the phone and open it to install.

If the script fails (network hiccup, antivirus quarantine), just run it again — every step is resumable. As a fallback, the `android\` folder is a standard Gradle project that opens directly in Android Studio (Open → select the `android` folder → Build → Build APK).

## Editing the bank on the PC

Double-click **`EDIT-BANK.bat`** (after the first run there is also a **QBank Editor** shortcut on the desktop). The editor opens in its own window: filters on the left, the card list in the middle, the card itself on the right. Every save goes straight into `MASTER Question Bank.xlsx`, a second or two later; the pill at the top says when it is in.

- Subject area, topic and subtopic are picked from lists, with "New topic..." / "New subtopic..." for anything the outline does not have yet.
- Format (multiple choice or open-ended) and Type (theory, problem solving, direct answer) are separate settings.
- Click a letter to mark the correct option; two may be marked.
- Warnings (key disputed, key wrong as printed, source defective...) are chosen from a list; a warned card is left out of phone review sessions unless you tick "Cards with a warning".
- Tick several cards in the list (Shift-click for a range) to change their classification or status together.
- **History** lists every change with an Undo button. Each change is also kept in `editor\edit-journal.jsonl`, and the workbook is backed up to `backups\` the first time the editor writes it in a session.
- If Excel has the workbook open, edits wait and are written once it is closed. If another program writes the workbook while the editor is open, the editor reloads it and keeps your edits.
- **Import from phone** brings in the notes and card edits exported from the app's Settings screen.
- **Update phone app** registers new topics in `TOPIC OUTLINE.md`, rebuilds `web/data`, and can start `BUILD-APK.bat`.

The first run needs Python with openpyxl. If the computer has none, the launcher sets up a private copy in `buildtools\python` (about 25 MB, once). Rebuilding the app data needs Node.js; if none is installed, a private copy goes into `buildtools\node` the first time.

## Updating the app's data

The spreadsheets remain the single source of truth. Two ways to refresh the app after the workbooks change:

1. **On the phone (no rebuild):** Home → Import data → pick the updated `.xlsx` workbook(s). Study progress is preserved — card history is keyed to stable question IDs (`group|sheet|No.`). Primer notes can be re-imported the same way (select the vault's `.md` files).
2. **Rebuild the bundle:** ask Claude to rerun `tools/build-data.js` (regenerates `web/data/*.json` from the workbooks and vault), then double-click `BUILD-APK.bat` again.

## Layout

`web/` — the entire app (HTML/JS, runs in a WebView; also previewable in a desktop browser via any static server). `web/data/` — the compiled question bank, taxonomy, and primers. `android/` — minimal WebView shell (one activity, no third-party UI deps). `tools/` — data pipeline (`build-data.js`), logic tests (`test-logic.js`), build script (`build-apk.ps1`).

## v1 features

Question browser with answer reveal, worked solutions and flag/verification notes; per-question bookmarks and personal notes (stored on-device); SM-2 spaced-repetition flashcards scoped to any tree node, with due/new limits and relearn steps; mistakes pile and random quick quiz; primer hub with Obsidian wiki-link navigation and folder tree; combined question + primer search; progress export to Downloads; light/dark theme. The schema already carries everything needed for the planned v2 timed exam mode.

## Primers are reading packs (from 2026-10-07)

The Primers tab lists the continuous reading packs from the Obsidian subject
folders (`Desktop\ME REVIEW\READINGS`). `tools/build-data.js` picks up every
note whose frontmatter has `type: reading-pack`, skipping day-split packs
(file names containing "Day" or "Night") and anything in a folder whose name
starts with `_` (such as `_Superseded`). Each pack is listed under the subject
area named in its `subject:` field, in note-number order (9.1, 9.2 ... 9.10).
A subject area with no reading pack yet still shows its older subject-area
article until a pack is written for it.

To add a new pack to the app: file it in the vault as usual, then rebuild
(`node tools/build-data.js`) and build the APK. Figures embedded in the packs
are shrunk to WebP by `tools/pack_images.py` (needs Python with Pillow) and
cached in `wiki\_packimg`, so only new or edited figures are converted.

## Updates without reinstalling (added 2026-11-06)

The phone app downloads new content from the private GitHub repository `qbank`
(owner and repository are in `update-config.json`). Only files that changed are sent.

- **Publish an update:** double-click `SYNC.bat` (it first stops a sync that is already
  running). It brings in the phone edits, rebuilds `web/data` from the master workbook and
  the vault, then uploads what changed. It needs `publish-token.txt` in this folder: one
  line, a fine-grained GitHub token with *Contents: Read and write* on `qbank`.
  Add a short note with `SYNC.bat --notes "geothermal drill fixes"` if you like.
- **What runs by itself** (three Windows scheduled tasks, all hidden, set up by
  `SETUP-AUTO-SYNC.bat`; each writes its own log in `sync\`):
  - "QBank Sync", every 30 minutes at :00 and :30: the same sync as `SYNC.bat` (`last-sync.log`).
  - "QBank Read Reviewers", at :05 and :35: reads new files in To extract for up to
    25 minutes; a file the reader hangs on twice is set aside (`last-read.log`).
  - "QBank Save Work", at :15 and :45: updates `_CONTEXT\STATE.md` and saves the project
    files to GitHub with Git (`last-save.log`).
  - Temporary, added 2026-11-20: "QBank Phase 2 Finish", at :20 and :50 for up to 3 days
    (`tools\phase2-finish.ps1`): finishes Phase 2 of pipeline run 1 (Gemini maps, confirm;
    `last-phase2.log`, `phase2-rounds.log`). Idle once Phase 2 is complete; the closing
    check-up disables it.
- **On the phone:** QBank checks when it opens (Settings > Updates shows the state). When a
  download finishes, a banner offers Restart. Progress, bookmarks and notes are untouched.
  The phone needs its own token (read-only is enough), entered once under Settings > Updates.
- **When a new APK is still needed:** only if the Android shell changes (files in
  `android-src`). `BUILD-APK.bat` copies `android-src` into the Android project, rebuilds the
  data, writes `web/manifest.json` and builds as before.
- **Safety:** an update that fails to start twice is removed automatically and the built-in
  version is used. Settings > Updates > Update source > "Go back to the built-in version"
  does the same by hand.

## Reviewer section and drills (added 2026-11-06)

- Notes with frontmatter `type: reviewer` or `type: formula-sheet` appear at the top of the
  Library under **Reviewer**, grouped by subject. Since 2026-11-24 reviewers live in
  `QBank App\study\<course>\`, outside the vault. Formulas live in each reading pack's Appendix A.
- A reviewer can name a drill with `drill: <id>`. Drills are `<name>.drill.json` files in
  `QBank App\study\<course>\`, with their Markdown copies (`<Title> - Drill.md`, `type: drill-set`,
  for reading on the PC; the app skips them). Format: see the header of `web/js/drill.js`.
  Every numeric answer is checked within 1 % by default (`tol` changes it, `int: true` for
  counts such as wells).
- **Fresh numbers (added 2026-11-11).** A numeric drill item can draw new numbers every time it is
  shown, so there is nothing to memorise. Give it `vars` (`{ "rp": { "min": 6, "max": 14, "step": 2 },
  "Pr1": { "pick": [1.386, 1.2311] } }`), `calc` (`{ "Pr2": "rp*Pr1" }`, worked out in order) and,
  if needed, `ensure` (`[ "Pr2 > 9" ]`). In the stem, given, ask, hint and work text write `{{rp}}` or
  `{{Pr2:2}}` (two decimal places); an answer's `value` is then a name or a formula (`"value": "Pr2"`).
  Items without `vars` work exactly as before. The full list of functions is in the header of
  `web/js/drill.js`.
