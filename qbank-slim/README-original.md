# QBANK folder

## What is here

| Item | What it is |
|---|---|
| `MASTER Question Bank.xlsx` | The question bank. This file is the master copy. |
| `TOPIC OUTLINE.md`, `TOPIC RULES.json` | The subject and topic outline the bank is filed under, and its keyword rules (the one taxonomy pair since W4, 2026-11-19; the older `TAXONOMY*.md` and `taxonomy.json` copies are in `..\_Archive\Taxonomy files 2026-11-19`). |
| (outside this folder) `..\SOURCES\` | All source files: `INBOX\` (new), `To extract\` (waiting), `DONE\` (extracted), `Reference\` (kept for reading, with the old `_References` formula sheet and solutions PDFs). Since 2026-11-19. |
| `TUTORS\` | Tutor notes and tutor context files. |
| `Reports\` | Past reports: merges, repairs, fact-checks, topic list, and the running logs `ANSWER CONFLICTS.md` and `UNEXTRACTABLE ITEMS.md` (moved here 2026-11-19). |
| `QBank App\` | The phone app: its code, build scripts and backups. |
| (outside this folder) `..\_Archive\` | Old copies kept for safety (moved here 2026-11-19): the original workbooks, older merges, old backups, LOOKSFAM, old work files. John clears it by hand. |

The Obsidian vault is the separate `READINGS` folder next to this one.

## What is on GitHub and what stays on this PC

This folder is linked to the private GitHub repository `qbank` with Git (since 2026-11-14).

| On GitHub (saved with full history) | On this PC only |
|---|---|
| `QBank App\` code: `web`, `tools`, `android-src`, `android` (without build output), `drillbank`, `skills`, `editor`, the `.bat` files | `QBank App\publish-token.txt` (the secret key) |
| `_CONTEXT\` (the work record) | `MASTER Question Bank.xlsx` and `QBank App\backups` |
| The outline files and logs listed above, `Reports\`, `TUTORS\` | `..\SOURCES\` and `..\_Archive\` (outside the checkout) |
| | Anything that can be rebuilt: `buildtools`, `node_modules`, `web\data`, `QBank.apk` |

The list of what stays on the PC is the file `.gitignore` in this folder. GitHub also holds four folders that
are not kept here: `app` (what the phone downloads), `bank` (a readable copy of every card), `notes` (the vault)
and `sync` (what the phone uploads). The sync writes the first three; the phone writes the last.

Project files are saved to GitHub at the end of every sync (`QBank App\tools\git-save.ps1`).

## How the phone, this PC and GitHub stay in step

Windows runs a task called **QBank Sync** every 30 minutes in the background. Each run:

1. downloads the card edits made on the phone,
2. writes them into `MASTER Question Bank.xlsx` (a backup goes to `QBank App\backups` first),
3. rebuilds the app from the workbook and the vault,
4. uploads anything that changed to GitHub, where the phone picks it up.

Nothing needs to be run by hand. To sync right away, double-click `QBank App\SYNC.bat`.
The log of the last automatic run is `QBank App\sync\last-sync.log`.
If the workbook is open in Excel during a run, the edits wait for the next run.

## New reviewer files: the reading program

Put a reviewer file (PDF, picture, .pptx or .docx) anywhere inside `SOURCES\To extract\`. Nothing else is needed.
After its usual four steps, every QBank Sync run also reads the files in `SOURCES\To extract\` for up to 12 minutes,
on this PC, with free open-source software (the first run downloads it, about 150 MB). A long file is
read over several runs.

What it leaves in `SOURCES\To extract\_READ\`:

| Item | What it is |
|---|---|
| `STATUS.md` | One line per file: pages read, questions found, how many the bank already has, how many are new. |
| `new\` | For each file, only the questions the bank does not have yet. These are not cards yet: each one still has to be checked. |
| `text\` | The full text of every file, page by page. Lessons and handouts end up here too, ready for reading packs. |
| `cache\`, `state.json` | The program's own memory of what it has read. Safe to delete; it then reads everything again. |

The program never changes `MASTER Question Bank.xlsx`. Which folders it reads, and which it skips, is in
`QBank App\intake-config.json`.
