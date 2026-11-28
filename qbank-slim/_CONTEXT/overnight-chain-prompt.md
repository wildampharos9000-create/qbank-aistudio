# Overnight chain of edit-list batches (set up 2026-11-15)

John asked on 2026-11-15 (about 03:00) for batches B, C, D and F of his edit list to run one after another while he sleeps: finish a batch, wait at least 2 hours, then start the next batch in a new session. Batch B was done in the session that set this up. Each later batch is started by a one-time scheduled task, all three created in that session (a scheduled run cannot create the next task by itself while nobody watches it): C at 05:40, D at 10:00, F at 15:00 on 2026-11-15. If a run finds the batch before it unfinished, it finishes that first; if that batch's session still seems busy, it waits.

Chain: B -> C -> D -> F. Nothing is scheduled after F.

The prompt below is what every scheduled run gets. `{BATCH}` is the letter for that run.

---

This is an unattended overnight run. John is asleep and said on 2026-11-15 that he gives full permission for this work. Do not stop to ask him questions. Where a choice is his to make, take the sensible default, carry on, and list the choice in `_CONTEXT\OPEN.md` under "Waiting on John".

Project: `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK` (QBank question bank and phone app). Follow `C:\Users\mqrkd\Desktop\ME REVIEW\CLAUDE.md` and the routine in `_CONTEXT\README.md`.

Your job: batch {BATCH} of John's edit list in `_CONTEXT\EDITS-2026-11-14.md`.

1. Read `_CONTEXT\STATE.md` (top part), `_CONTEXT\OPEN.md`, `_CONTEXT\EDITS-2026-11-14.md`, this file, and the last two entries of `_CONTEXT\logs\app.md` (or `logs\study-material.md` for batch F).
2. Check the batch before this one in the chain is ticked `[x]` in `EDITS-2026-11-14.md`. If it is not: look at when files in `QBank App\web`, `READINGS` and `_CONTEXT\logs` last changed. If anything changed in the last 20 minutes, that batch's session is probably still working: wait (a background PowerShell loop that checks every 5 minutes) until nothing has changed for 20 minutes or the batch is ticked, for at most 3 hours. Then, if it is still not ticked, finish it first (its log entry says how far it got), then do batch {BATCH}.
3. Do batch {BATCH} as the edit list describes it, following John's design rules (uncluttered, Apple-like without copying it, little scrolling, sorting on every list).
   - App batches (C, D): the app code is in `QBank App\web` (`js\views.js`, `js\drill.js`, `js\cards.js`, `js\ui.js`, `css\app.css`). Run the tests from `QBank App`: `buildtools\node\node.exe tools\test-logic.js` and `buildtools\node\node.exe --experimental-require-module tools\test-ui.js`. Known old failures: test-ui 3 (axis header live total, drill answers well-formed, editor "Filed under"), test-logic 2 (question twice in outline, taxonomy counts). Add checks for the new behaviour; leave no new failures. The background job "QBank Sync" publishes changed web files to the phone every 30 minutes, so do not run SYNC.bat; just check `QBank App\sync\last-sync.log` after the next :00 or :30 run says "Sync finished OK".
   - Batch F (reading packs): only the Machine Design 1 and Power Plant Engineering packs. F1: run the declauding skill on their prose. F2: check them against the new content standard (quick-fact callouts in the manner of Capote and Mandawe, in-depth discussion and worked examples, a diagram wherever one is possible) and write a short report of what is missing to `_CONTEXT\F2-pack-check-2026-11-15.md`. Do not rewrite the packs wholesale. Keep Obsidian links and file names intact.
4. Close the batch: tick it in `EDITS-2026-11-14.md`, append an entry to the matching log in `_CONTEXT\logs\`, update `OPEN.md`, save scripts to `Set aside (not for extraction)\Old work files\scripts-<date>-batch{BATCH}`. Never edit `STATE.md`. Never open or print `QBank App\publish-token.txt`. Back up the master workbook before changing it (these batches should not need to).
5. The next batch is already scheduled; do not create or change scheduled tasks.
6. If you could not finish the batch (something truly needs John), say in `OPEN.md` and in the log entry what is left and why; the next run finishes it first (step 2).

---
