# App development log

Newest at the bottom. Entries before 2026-11-12 were copied from the old project docs (app-changes-2026-11-11, machine-design-1-and-tag-dropdowns, tag-name-editing, direct-publish-and-progress, review-sets-back-fix). Earlier history (v1 build, update-without-reinstall, reviewer section) is in `QBank App\README.md` and memory file `qbank-android-app.md`.

## 2026-11-11 - Drills with fresh numbers
What: a numeric drill item may carry `vars` ({min,max,step} or {pick:[...]}), `calc` (name -> formula, in order) and `ensure` (conditions; numbers are redrawn until they hold). Text fields use `{{name}}` or `{{name:2}}`; an answer's `value` may be a name or formula. `QBDrill.instantiate(item)` draws the numbers each time; `QBDrill.calc(formula, env)` is the evaluator (no eval; unknown names give NaN). Items without `vars` unchanged.
Files: web/js/drill.js md5 e619cbe1311929751dc6720ab30e33f2 (published 13:34).
Checks: 300 draws of a sample item in Node; all 229 existing drill items unchanged.

## 2026-11-11 - Answered-card screen in a review session
What: answer line shows only the app's letter ("Answer: B - Flywheel"); the old "(printed as C)" is gone. A hint line "The notes use the letters as printed: B here is C in print." appears only when MY NOTES, the correction or the flag names an option letter (`printedHint(q)`, also on the question view). "Undo answer", "Look up" and "Verification note" in one quiet row (`.ak-tools`; classes `.flip-btn`, `.why-btn`, `.flagnote` kept for test-ui.js). Counter strip (`.ak-top`) sticky under the title bar; `--topbar-h` set from the header height.
Kept on purpose: the three counters plus "N left" (AnkiDroid layout) and "Show answer" on multiple-choice cards.
Files: views.js 9c1ffd0cc64be9c8686aac74294d2f64, app.css 3660090d3ba58d5b1321b70b4a9aa8e2.
Checks: test-ui.js on a reduced 3-area copy, identical before and after up to line 290; not run on the full bank.

## 2026-11-12 - Tag dropdowns on the review card, several subtopics
What: three chips above the question (area, topic, subtopic(s)); tapping opens a bottom list; a choice saves at once (`QBStore.saveEdit`); a new name can be typed. Changing the area clears a topic it does not own; changing the topic clears subtopics. Up to 5 subtopics joined with `"; "` in the Subtopic field (`QBStore.subtopicsOf(q)`); Browse lists a card under each subtopic, topic counts do not double-count. Card editor's Subtopic row uses the same multi-pick list.
Files: views.js bfd247f6e236e47d76dcb1d4c63823ac, cards.js d81d04ea3d12b0d6da0260e834723c66, store.js 243663cc3e065205ba10163a2da20022, app.css 5850f081c83aa748dce9f4a26b2a6e80.
Checks: phone-sized window; test-ui.js identical to baseline on the reduced copy.

## 2026-11-12 - Direct publishing to GitHub from a chat
Why: John's standing instruction: every app change goes to the phone at once, without waiting for the PC's 30-minute sync.
How: attach `wildampharos9000-create/qbank` with push access and clone. Layout: `app/manifest.json` + `app/www/...` (what the phone downloads), `bank/`, `notes/` (vault copy), `sync/` (written by the phone; never touch). Fetch and reset to `origin/main`; copy changed web files into `app/www/`; rebuild `app/manifest.json` as `tools/publish.js` does (version `YYYYMMDD-HHMMSS` Philippine time, `built` ISO, `minShell`, `notes`, plain SHA-1 and size of every file under `app/www`); commit; push. Write the same files to `QBANK\QBank App\web\...` too.
New reviewers and drills without the PC: append the reviewer to `app/www/data/primers.json` (`notes[]` entry: path `_reviewer/<subject>/<file>.md`, title, body without frontmatter, kind `reviewer`, subject, topic, lesson, drill, mtime) and the drill to `app/www/data/drills.json`, update counts in `data/meta.json`, copy the files into `notes/`.
Published: 20261112-081101 (the seven Machine Design 1 reviewers and drills).

## 2026-11-12 - Tag name editing and review header fix
What: each tag list has "Edit names": rename or delete (second tap confirms with the card count). `QBStore.renameTag(level, area, topic, from, to)` edits every card carrying the name through `saveEdits` (syncs to the workbook); empty `to` deletes (a deleted topic clears subtopics; a deleted area clears topic and subtopic); renaming onto an existing name merges. Each rename also stored in kv `tagOverrides`, replayed on the outline at load (`applyTagOverride`), uploaded in `sync/phone-edits.json` as `tagChanges`. `QBStore.tagCards(...)` lists the cards. Review header: counter line no longer repeats the set name; "N left" shrinks instead of running under "Save & leave".
Files: css/app.css 9e66f950..., js/cards.js a7641bdc..., js/db.js 1b73cfd7..., js/store.js 0ecd5162..., js/sync.js 628c8af3..., js/views.js ea5200f8... (PC copies checked by md5).
Published: 20261112-090137 (commit 3578e94).
Left open: the PC does not apply `tagChanges` to TOPIC OUTLINE.md yet.

## 2026-11-12 - Review sets, Back fix, card type, practice runs, sorting
What:
- Back: ui.js keeps a stack of screens (`QBUI.go` opens on top, `swap` replaces, `up(hash)` steps back to a screen already in the history, `leave` one step back, `tab` switches tab with Today underneath; `startHistory` puts Today under the start screen). Sideways moves (Prev/Next, outline/source switch, next card, editor Save/Cancel, session start from the set editor) add no Back steps.
- Review = sets: `#/cards` lists sets (All cards first) with due/new counts, Sort, New set, and a menu per set (Edit, Start over, See its cards, Delete). `#/cards/set?new=1` / `?id=` is the editor (name, Topics and Sources pickers, card types, bookmarked, mistakes, per-session limits, card quality). Membership by filters only (`setMembers`, cached on `QBStore.version()`); a running session drops cards that stop matching (`pruneSession`) with a toast. Browse lists have "Practise these" and "Make a review set".
- Card type: `QBStore.kindOf(q)`; problem cards hide options, show the value, "Options as printed" folded under the answer; card menu "Card type"; card browser chip "Problem solving".
- Practice runs (`#/practice`): Quick 10, Build a quiz, saved quiz sets, "Practise these"; review-card layout, score with "Go over the N I missed" and "New draw"; logs attempts to the mistakes pile, no scheduling.
- Sorting: `QBUI.sortControl`, remembered in kv `listSorts`, on question lists, sets, card browser, search, Browse, tag lists, Library reviewers.
- Figma file "QBank app screens" built: page Components (colour variables, 14 icons, Button, Choice, Tab item/bar, Title bar, List row, Tag chip, Sort pill, Grade bar; font Roboto) and page Screens (Today, Review sets, New set, Review card answered, Practice problem card).
Files: js/app.js 21427407..., js/cards.js f1be9c89..., js/db.js e165b10e..., js/parser.js db513085..., js/store.js 8b00d768..., js/ui.js 27bc7769..., js/views.js 45dcd015..., css/app.css 5a73453c..., tools/test-ui.js 0c2b94db....
Published: 20261112-150150 (commit fe5070d).
Checks: full bank (18,854 cards): test-ui 283 passes; remaining failures were already failing before (listed in OPEN.md). test-logic: same 2 old failures.

## 2026-11-13 - Drill tab: topics, four levels, drill sets
Why: John asked for the drill to be a feature of its own like card review: sets that draw problems for chosen topics, a formula list per topic that can grow with new lessons, and four levels (Easy, Average, Difficult, Exam).
What:
- Bottom bar is now Today, Browse, Review, Drill, Library. Search is a magnifier in the title bar of every tab screen (`#searchBtn`, opens `#/search` with Back).
- Drill data: one file per topic in `QBank App\drillbank\<id>.json` = { id, subject, title, lesson, order, bank: [{area, topic, match, not}], formulas: [{id, name, tex or md, note}], items: [...] }. An item is a numeric drill item (same format as before: vars / calc / ensure / parts) plus `tier` (easy, average, difficult, exam) and `f` (formula ids). A one-answer item may use ask / ans / work instead of parts. `tools\build-data.js` bundles the folder into `web\data\drillbank.json` (a missing folder leaves the old file alone).
- To add a lesson to a topic: add formulas and items to that topic's file (keep the ids already there, since the practice record is keyed by topic id + item id). Sets store topic ids and a level only, so they pick the additions up.
- Levels: Easy and Average repeat a problem (fresh numbers) up to two more times in the round when the Formula button or the answer was used; Difficult and Exam show a clock and do not repeat. Difficult also draws the bank's problem-solving cards (CONFIRMED only) for the topic's `bank` entries: one typed number when the answer text is one number with a unit (1.5 % tolerance), otherwise show the answer and judge. Bank-only topics (every Subject Area > Topic with such cards) can be picked at the Difficult level.
- Screens (all in `web\js\drill.js`, object `QBDrill`): `#/driller` (sets with Sort, New set, Topics with Sort, Lesson drills = the old per-lesson drills, still at `#/drill?id=`), `#/driller/set?new=1|id=` (name, level, 5/10/15/20 a round, topic picker by subject), `#/driller/topic?id=` (round of 10 at any level, formula list), `#/driller/run?set=`. Saved in kv `drillSets` and `drillStats`. The old runner got hooks (`_run.custom`: top, record, summary, partWord).
- First topics (18 files, 387 problems): Units and Dimensions x8 (mass and g_c; length, volume, mass, flow; pressure and head; energy, power, heat; temperature; gas constants and thermal properties; machine design in English units; dimensions), 116 new problems; Machine Design 1 x7 (the 41 fresh-number problems from the lesson drills as Average/Exam plus 62 new Easy, Difficult and Exam problems; formula lists taken from the lesson drills); Power Plant x3 (steam tables and power chain, geothermal, combined cycle: the numeric items of the three lesson drills, levelled by section).
Files: web/js/drill.js 438fe40a5ce981cd68db87122326ea09, js/ui.js 9a47d5d48b8499bb6936b1a99e7c736f, js/app.js 30fd821f07000a8122e5dda6a2e63b6a, js/db.js 2fbd38a271374857b89ee754768c7dac, index.html dcf5c9c6bdb631aaeecbb2514289acc3, css/app.css 37687b62ed50fe0c64a057c7a5d633f9, data/drillbank.json e1796a16f7c3d50e9462bc84d9103983, tools/build-data.js 91e990a24213e3450cb6b08b34c529e6 (PC copies checked by md5).
Published: 20261113-195632 (commit c3f417c).
Checks: every problem drawn 300 times in Node (no failed formula, no unfilled name; `sweep.js`); every formula and problem text rendered with KaTeX, 0 errors; a jsdom walk through the new screens on a 5-area copy of the bank (tabs, search button, new set, a full Average round with repeats, score, Difficult round with clock, old lesson drill) all passed (`smoke.js`). Not run: test-ui.js and test-logic.js on the full bank; not seen on the phone.
Not checked by a second person or program: the arithmetic of the 178 new problems (answers are formulas worked out by the app; the formulas were reviewed once while writing).
Scripts: `Set aside (not for extraction)\Old work files\scripts-20261113-driller` (the .py files generated the topic files once; the JSON files in `drillbank` are now the master copies and are edited directly).

## 2026-11-14 - Edit list batch A: bottom bar and what lives on each screen
Why: batch A of John's edit list of 2026-11-14 (`EDITS-2026-11-14.md`).
What:
- Bottom bar is now Today, Library, Review, Drill, Cards (`index.html`). Library and Browse swapped places and Browse became Cards.
- Cards tab (`#/cards`, title "Cards"): section "Review sets" (the old Review screen, unchanged) and section "Card browser" with rows All cards (`#/cardbrowser?filter=all`), By subject and topic (`#/browse?mode=outline`), By source (`#/browse?mode=source`) and, when there are any, Edited cards. The old Browse outline is no longer a tab: it opens from the Cards tab with a Back button. The stack icon in the title bar is gone (the card browser has its own row now).
- Review tab (new route `#/review`): only two sections, Reviewers and Lesson drills. Both are grouped by subject in blocks that fold (`foldGroup`, classes `pick-subject fold-subject`); the subject with the newest file starts open, the rest closed; each section has a Sort control (keys `reviewers`, `lessonDrills`). Lesson drills were removed from the Drill tab (`drill.js` renderTab); the drill screens themselves (`#/drill?id=`) are unchanged.
- Reviewers from PIPE TUTOR: `tools/build-data.js` now also reads every note in `Desktop\Claude\PROJECT\PIPE TUTOR` (constant `TUTOR_ROOT`, env `QB_TUTOR`; folders starting with `_` are skipped) and lists it as a reviewer under the subject in its `subject:` or `area:` line. Notes named "Tutor Context..." or typed `index` are left out. A note with the same file name as a reviewer already in the vault is listed once (the vault copy). Figures are found by file name in the vault or in the tutor folder. The vault reviewers (Machine Design 1 and the others) stay listed.
- Today: the short reviewer list was replaced by Recents, the last five things opened anywhere: reading packs and reviewers (article screen), review sets (`openSet`), drill sets (`startSet`), lesson drills. Kept in kv `recents` (12 entries, newest first, one per screen; `QBUI.recent`, `QBUI.loadRecents`, `QBUI.forgetRecent`; added to the fallback list in `db.js`). A review set tapped in Recents starts from Today, so Back from the session returns to Today. Progress rows on Today open with Back instead of switching tab.
- Settings: four sections. "Updates and uploads" holds the update block and the upload block under one heading with one footnote (`QBSync.settingsSection(true)` drops its own heading and footnote). Appearance and Cards unchanged. "Files and backups" is one folded row ("Import, export and reset") holding Import, Export card edits, Export progress, Export my notes, Reset. The "Manage cards" section is gone (card browser and edited cards are on the Cards tab).
- `ui.js`: top-level screens are home, primers, review, driller, cards; `TAB_OF` lights the Cards tab on `browse` and `cardbrowser` and the Review tab on `drill`; new icon `review`.
Files (PC, `QBank App`):
- web/index.html c43a614014e3680a423a2cb8bbb67805
- web/css/app.css bf1ccee7eb05b7ceba428e35338075a2
- web/js/ui.js f543ba0ea74ad3482f5fa70676910cc9
- web/js/db.js a3f147494777b78d2bfd13b543a317bc
- web/js/sync.js 21d3d8ddf02dfd7abfaab2748529e144
- web/js/drill.js a8faf71a094d72201b3ae20d69bd94ab
- web/js/views.js d42db73329009d6316b1c537882da250
- tools/build-data.js cd3691c9b0f88386e301e8cc1183cee4
- tools/test-ui.js 5dac888e5c2ffbd4e73381e63e17b5af
Published: NOT pushed to GitHub from the chat (attaching the repo was refused in this chat). The files are on the PC, so the background sync publishes them; the PIPE TUTOR reviewers appear after that sync rebuilds the data.
Checks: test-ui.js on the full bank (20,796 cards), before: 292 passes and the 3 old failures; after: 320 passes and the same 3 old failures (28 new checks for the bottom bar, Cards tab, Review tab, Recents, Settings). build-data.js run on a small test bank with the real PIPE TUTOR notes: 10 tutor notes listed, the duplicate listed once, "Tutor Context" left out. Not run: the full build on the PC, test-logic.js. Not seen on the phone.
Left open: Pin (batch B) will add pinned reading packs to Recents. Scripts: `Set aside (not for extraction)\Old work files\scripts-20261114-batchA`.

## 2026-11-15 - Edit list batch B: Library screen
Why: batch B of John's edit list of 2026-11-14 (`EDITS-2026-11-14.md`).
What:
- Reviewers block on the Library is now one folded block ("Reviewers", with its count), closed by default; its Sort control sits inside it.
- Subjects are grouped by year level (1st to 4th Year, from the semester names in the outline), each year a folded block, closed by default. A Sort control over Subjects: Program order, Name A-Z, Last read (kv `listSorts.librarySubjects`).
- Every subject, topic and subtopic bar is a `.lib-bar` with icons at the right end: Open (full page), Pin, Edit (names of the items under it). Tapping the bar opens or folds it; a bar with nothing under it opens its page. The blue "Open the full page" / "Open the reading pack" buttons are gone. Subject with packs: packs (topics) with their sections; plus "Subject overview page". Subject with an article only: its H2 sections as topics, H3 as subtopics.
- Pin (kv `libPins`; `QBUI.loadPins`, `isPinned`, `togglePin`): pinned items show in a "Pinned" list at the top of Subjects, pinned packs go first inside their subject, and Today's Recents lists pinned items first ("Pinned · Reading pack"), then the last 5 things opened.
- Edit renames only how items are listed in the Library (kv `libNames`, keys `pk|path`, `s|path#section-id`, `a|path`); the pages themselves are not changed. An empty box brings back the original name.
- Numerical Methods now sits inside Advanced Mathematics for ME (as a supplementary article). Mechatronics stays its own subject after Control Engineering, labelled "elective article".
- `libPins` and `libNames` added to the kv keys kept by the fallback store (`db.js`).
- Tests now run on the PC: `node --experimental-require-module tools/test-ui.js` gets past the jsdom ERR_REQUIRE_ESM error on Node 22.11 (`npm test` uses it now).
Files (PC, `QBank App`): web/js/views.js 106cee2e90d5e26f5527b6d40743053d, web/js/ui.js 76f1f8c4bb5e2b042c78739936e2071c, web/js/db.js ba8caed78771641074fc4be666c52ed2, web/css/app.css 07e74ad2076cb630016b08851816ceef, tools/test-ui.js 1acc52422a6308e4912fae598ca8b556, package.json.
Checks: test-ui.js on the full bank: 339 passes, 3 old failures (axis header live total, drill answers well-formed, editor "Filed under"); about 20 new checks for year groups, folded reviewers, icons, expand/fold, Numerical Methods placement, Pin, Edit, Recents. test-logic.js: same 2 old failures before and after (question twice in outline; taxonomy counts 20,820 vs 20,795). Not seen on the phone.
Published: 20261115-033020 by the background QBank Sync at 03:30 (6 files uploaded, "Sync finished OK").
Scripts: `Set aside (not for extraction)\Old work files\scripts-20261115-batchB`.

## 2026-11-15 - Edit list batch C: Drill screen
Why: batch C of John's edit list of 2026-11-14 (`EDITS-2026-11-14.md`), done in the unattended overnight run.
What (all in `web/js/drill.js` and `web/css/app.css`):
- Drill tab: "+ New set" and Sort sit in the Sets heading (no button trailing below the list). "Practise a topic" lists subjects as folded blocks, closed by default, with Sort (Subject, Name, Most problems).
- One subject list: the separate Machine Design / Power Plant Engineering / Units and Dimensions blocks are gone. A written topic now sits under the bank subject its problems belong to (its first `bank` entry's area, or that of a topic with the same `subject` line): Machine Design 1, Power Plant Design with Renewable Energy, Physics for Engineers 1 (Units and Dimensions). A bank topic that a written topic already covers is not listed twice (still shown if an old set picked it).
- Set editor: Name, Level (one segmented control with a one-line description) and "Problems a round" (typed, with − and + buttons; 1 to 500, no cap at 20) in one short block. Topics: a Find box (topic, subtopic or subject), Sort, subjects folded (open only where something is picked). Only topics with problems at the chosen level are listed; a note says how many were left out. Bank topics can be opened to pick single subtopics (id `bank:<area>><topic>>><subtopic>`; a topic and its own subtopic never deal a card twice). Save and "Save and start" sit in a bar fixed at the bottom of the screen with the running count.
- More varied numbers: a range with fewer than 12 values gets a finer step that divides the old one, inside the author's range and never with more decimals than the range was written with (whole-number ranges stay whole). `{ exact: true }` on a range keeps it as written. The same numbers are never drawn twice in a row for a problem. Fixed lists of standard sizes (`pick`) are unchanged. On all 208 generated problems: 0 failures, 0 unfilled names; on average 176 different number sets in 300 draws (was 159).
- Solving screen: answer boxes show maths properly (powers raised, √( … ) under a bar without its brackets, E shown as ×10 with a raised exponent; each character is still its own span, so the caret works as before). Keypad laid out like a scientific calculator: a short function row (sin°, cos°, tan° in degrees, log, ln), then ( ) x² xʸ √, digits with ÷ × − + on the right, ⌫ AC Ans π ×10ⁿ; the strip holds + Scratch, ‹ ›, Next box, Adjust, Hide. Up to four scratch pads (Pad 1 to 4, each with ×), kept for every step of a problem. A "Read more" button in the problem's top line opens the topic's reviewer, else its reading pack, else the matching section of the subject page (bank cards use their own subject and topic; lesson drills their reviewer). Back returns to the same problem with the same numbers. The topic page has a "Read more on this topic" row too.
Files (PC, `QBank App`): web/js/drill.js e18899300a88b27810cdd00b6b24745e, web/css/app.css 83cb42e4f57618627d244e2d83da83d9, tools/test-ui.js 8eb02bd12220dccfbc93648665fe3534.
Checks: test-ui.js on the full bank: 367 passes (was 339; 28 new checks for the Drill tab, set editor, typed count, level filter, subtopics, Find, Save bar, keypad rows, maths display, scratch pads, Read more and Back, variety), the same 3 old failures. test-logic.js: the same 2 old failures. Not seen in a browser or on the phone (the preview server needed an approval nobody was there to give).
Published: 20261115-060023 by the background QBank Sync at 06:00 (4 files: app.css, drill.js, meta.json, manifest.json; "Sync finished OK").
Scripts: `Set aside (not for extraction)\Old work files\scripts-20261115-batchC`.

## 2026-11-15 - Edit list batch D: card browser like Anki's
Why: batch D of John's edit list of 2026-11-14 (`EDITS-2026-11-14.md`), done in the unattended run of 10:00.
What (mostly `web/js/cards.js`):
- Search line understands Anki-style terms: plain words, "a phrase", -word (leave out), area:, topic:, sub:, source: (file or sheet), id:, type:mcq / problem / direct / none, status:, is:due / new / review / suspended / buried / flagged / edited / starred / missed, flag:1-7 or a colour, prop:ivl / reps / lapses / ease / due with > < = (for example prop:ivl>10), has:notes / correction / basis / problem, area:none. Terms it does not understand are named in a line under the search box.
- An Options button (sliders icon) beside the search box opens "Browse options": Saved searches, Subject area, Topic, Card type, Answer status, Flag colour, Source file, Find duplicates, Row shows, Search tips, Clear all filters. Long lists have Find, Sort (list order, name, most cards) and card counts. The subject and topic boxes that sat on the screen are gone; filters in use show as pills under the state chips, each with × to remove it, plus "Clear all". The button shows how many filters are in use.
- Sort: added Bank order, Source, Card type, Interval, Ease, Reviews, Lapses; a ↑/↓ button turns the order round (kv `cbPrefs.desc`).
- Row shows (Anki's columns, one at a time): Due, Interval, Ease, Reviews, Lapses, Answered right, Card type, Answer status (kv `cbPrefs.col`).
- Saved searches (kv `cbSaved`) keep the search line and every filter; saved, opened and deleted from Options, and listed under "Card browser" on the Cards screen (`#/cardbrowser?saved=<n>`).
- Find duplicates: cards whose question text is the same once reduced to letters and digits, listed side by side.
- Selection "More" sheet gained Card type… (bulk), Find and replace… (selected cards only; All text, Question, Options, Answer text or My notes; Match capitals; says how many cards it will change), Remove star.
- Card menu in the browser starts with "Preview card".
- Card front: the tag row on every card (question page, review session, practice) now starts with the card type as a dropdown (MCQ, Problem solving, Direct answer, Not set); a choice is saved at once. "Theory" is shown as MCQ in the card menu and editor (the workbook value stays Theory).
- All card changes still go through `QBStore.saveEdit` / `saveEdits`, so they reach `sync/phone-edits.json` and the workbook as before. `cbPrefs` and `cbSaved` added to the kv keys kept by the fallback store (`db.js`); `sliders` icon added (`ui.js`); saved-search rows on Cards (`views.js`); styles at the end of `app.css`.
Files (PC, `QBank App`): web/js/cards.js ae9452bed043eba8e800d36f29ffb300, web/js/ui.js 849d9b5026a1724e8bb6b7371c568ff2, web/js/db.js b19aaf897ce02123d6b26561f1cccac5, web/js/views.js 30bfd26cf3f847b590ae9e1d9f7ad5d5, web/css/app.css 4858d9a779a37c52359940233052626d, tools/test-ui.js 0c83d58d74692b3d26053c63b13d2b21.
Checks: test-ui.js on the full bank: 395 passes (28 new checks: search terms, Options items, type / area filters with pills and badge, Find in lists, sort direction, extra sorts, row column, saved search saved, listed on Cards and reopened, duplicates, bulk card type, find and replace plan and apply, Preview in the card menu, card-front type dropdown), the same 3 old failures. test-logic.js: the same 2 old failures. Not seen in a browser or on the phone (unattended run; the preview server needs an approval).
Published: 20261115-103022 by the background QBank Sync at 10:30 (7 files: app.css, meta.json, cards.js, db.js, ui.js, views.js, manifest.json; "Sync finished OK").
Scripts: `Set aside (not for extraction)\Old work files\scripts-20261115-batchD` (the new browser section and copies of the five files from before).


## 2026-11-19 - History moved out of OPEN.md (workflow batch W1)
What: OPEN.md now holds live to-dos only. These lines were finished work or judgement-call records; copied here word for word so nothing is lost.
- E2 skills: question-extraction and card-builder (add_cards.py) used on a real batch on 2026-11-17 (REFRESHER SET 6, through the qbank-extractor helper); they worked. answer-verification and topic-tagging have been used on real cards since 2026-11-15/16.
- Batch F done 2026-11-15 (overnight run): 6 sentences reworded in 5 Machine Design 1 and Power Plant packs; F2 report written. Batch G (self-updating project) stays open; it is done a little in every batch.

## 2026-11-26 - Isolated 2027 Material 3 Expressive reskin preview sandbox
Why: John asked to try a Google/Pinterest-inspired, fluid 2027 interface reskin without pushing it onto the live phone app (`web/`).
What:
- Created `QBank App\reskin-preview\` (`index.html`, `css\reskin.css`, `js\reskin.js`) plus `QBank App\tools\preview-reskin.ps1` and `QBank App\PREVIEW-RESKIN.bat`.
- The preview server overlays `reskin-preview\` onto `web\` on `http://localhost:8082/` so the live data, cards, drills, and reading packs work untouched, and `SYNC.bat` / `QBank Sync` never push it to the phone.
- Design & motion: Material 3 Expressive segmented cards, floating liquid-glass bottom dock with gliding indicator pill, scroll-driven condensing header, 4 dynamic color seed palettes (Cobalt, Sage, Coral, Iris) with dark/light modes, directional View Transitions, staggered spring entry cascades, tactile ink ripples, and a live "2027" studio popover (plus desktop phone-frame toggle).
Checks: `node --check reskin-preview/js/reskin.js` passed; HTTP 200 verified on `/`, `/css/reskin.css`, `/js/reskin.js`, `/css/app.css`, and `/data/meta.json`; `git status` confirmed zero changes in `QBank App/web/`.


## 2026-11-26 - Second check of generated drill problems (`drill-recheck`)
Why: Picked up the cloud `drill-recheck` task (`QBANK\_CONTEXT\cloud-results\drill-recheck\`) to independently verify all Units & Dimensions and Machine Design 1 drill problems.
What:
- Checked all 219 items across `page-1` through `page-4` (`208` generated, `11` fixed) with independent first-principles Python scripts (`page-*/calc.py`) and per-problem audits (`page-*/findings.md`).
- Compiled `QBANK\_CONTEXT\cloud-results\drill-recheck\summary.md` and updated `cloud-results\REPORT.md` and `OPEN.md`.
- Result: **0 arithmetic mismatches** (all 219 items match within tolerance, and worked lines match). **16 range/variety fixes** proposed (8 range/physics/geometry guards in `units-gc|d4`, `units-machine-design|e4, x1`, `md1-fasteners|e4, FA5`, `md1-power-screws|x1`, `md1-springs|e6`, `md1-tolerances|d2`; 8 low-variety `distinct300 < 10` items). `drillbank\*.json` left untouched pending John's go-ahead.

## 2026-11-26 - Applied drillbank range/variety fixes & ran tests
Why: John approved applying the fixes from `drill-recheck/summary.md` and running the test suite.
What:
- Updated 7 `QBank App\drillbank\*.json` files covering 12 items (`md1-fasteners` e4/FA2/FA5, `md1-keys` KE6, `md1-shafts` e6, `units-dimensions` d2, `units-machine-design` e4/x1, `units-temperature` e4/e5, `units-thermal` e2/e5); the other 4 flagged items (`units-gc|d4`, `md1-power-screws|x1`, `md1-springs|e6`, `md1-tolerances|d2`) already had `ensure` guards in place.
- Checks: `node QBANK\_CONTEXT\cloud-results\drill-recheck\render.js` (`219 problems; 0 failed draws`, 0 items with `distinct300 < 10`), `node QBANK\QBank App\tools\test-logic.js` (`ALL TESTS PASSED`), and `node QBANK\QBank App\tools\test-ui.js` (`ALL TESTS PASSED`).

## 2026-11-26 - 4-Level Taxonomy in the App (Browse, Pickers, Editor, Search, Tags)
What:
- Updated `web/js/parser.js` (`sub-subtopic` alias), `web/js/store.js` (`EDITABLE`, `subsubtopicsOf`, `subsubtopicsFor`, 4-level `buildTrees` & `selectionTrees` with deduplicated unique-card counts, `renameTag`/`tagCards`/`applyTagOverride` for `subsubtopic`), `web/js/cards.js` (4-row `filedUnder`, 4 filing chips + `MAX_SUBSUBTOPICS = 5` multi-picker on `Sub-subtopic` and single-select `Subtopic`, `ss:`/`subsub:`/`subsubtopic:` browser search, `moveSheet`), `web/js/views.js` (4-level nested accordion in Browse Outline + `&ss=` handling in `qlist`), `web/js/drill.js`, and `web/css/app.css` (`.pick-node.d3`).
- Updated `tools/test-logic.js` and `tools/test-ui.js` with 4-level tree, multi-sub-subtopic, `ss:` search, and `renameTag` checks.
Checks: `build-data.js` (24,538 questions, 1,331 sub-subtopics); `test-logic.js` (`ALL TESTS PASSED`); `test-ui.js` (`ALL UI TESTS PASSED`).


## 2026-11-27 - 2027 Reskin Preview v2 polish (18 UI/UX fixes across all screens)
Why: John reviewed `http://localhost:8082/` and left 18 specific comments on layout, math rendering, drill interaction, back scroll, Library vs Review distinction, and archiving.
What (all inside `QBank App\reskin-preview\`, `web\` untouched):
- Moved the 2027 Studio controls out of the top bar into `#/settings`, fixed `.hero-num`/`.big-score` gradient clipping, hid `#bottomNav` on `#/driller/run` as well as `#/drill/run`, and tightened/inset nested collapsible rows uniformly.
- Added global top-down KaTeX math beautifier (stacked `\frac`, vertical multi-clause equations, zero horizontal scrolling via auto-fit) + live KaTeX expression rendering inside drill answer boxes, collapsible long stems, and smart auto-shift when the keypad opens.
- Added universal Back scroll-position restoration across all routes.
- Distinguished Library `Lesson Reviewers` (sourced from library reading packs with `Formulas` shortcut pills) from Review `Current Semester Lessons` (out-of-semester empty state + collapsed past reviewers with `Review` buttons + `Lesson Practice Sets`), and added uniform `Archive`/`Restore` controls across Review, Cards, and Drill.
Checks: `node --check reskin-preview/js/reskin.js` passed; `oklch matches: 0`; HTTP 200 on `/`, `/css/reskin.css`, `/js/reskin.js`; `git status` confirmed zero changes in `QBank App/web/`.

## 2026-11-28 - Promote 2027 Material 3 Expressive reskin into live web app
Why: John reviewed all 10 final UI/UX polish items and asked to prepare to push the edits into live.
What:
- Finalized `reskin-preview\css\reskin.css`, `reskin-preview\js\reskin.js`, and `web\index.html` (consistent inherited font family, borderless translucent scroll header, sticky `.ak-top` overlap fix, bottom `.tagrow`, floating Google Look-up FAB `.why-fab`, Library `Lesson Reviewers` collapsed subject dropdowns matching `Subjects`, distinct `Jumpy Spring` vs `Smooth Fluid` motion modes, responsive phone layout, and Settings-embedded 2027 Studio inside `Appearance`).
- Promoted `reskin.css` and `reskin.js` into `QBank App\web\css\reskin.css` and `QBank App\web\js\reskin.js`, and wired them in `QBank App\web\index.html`.
- Fixed a `MutationObserver` re-entrancy loop in `syncFieldKatex` / `runPostRender` caught by `test-ui.js`, and updated `tools\test-ui.js` for the renumbered `P4C.x` packs and new Library/Review UI.
Checks: `node --check web/js/reskin.js` passed; `test-logic.js` ALL TESTS PASSED; `test-ui.js` passed all UI/interaction tests (2 pre-existing data-only failures: `Calculus 2` now has packs instead of `article`, and `P1.3` has pre-existing `20\,^\circ\text{C}` KaTeX syntax). Not synced to phone yet (awaiting John's go-ahead).

## 2026-11-28 - Fix 7 reskin & app UX bugs before phone sync
Why: John tested `http://localhost:8082/` and reported 7 issues (missing drill problem text, blank `#/cards` screen on tab switch, unscrollable card-session tags, separate fraction vs division key, oversized formula rows, and Library `Lesson Reviewers` layout).
What (applied identically to `reskin-preview/` and `web/`):
- Fixed `QBUI.renderMarkdown` wrapper in `reskin.js` so prose paragraphs containing inline `$...$` are never deleted (only standalone math-only paragraphs become `.math-block-eq`).
- Fixed `QBUI.tab` same-tab unwind in `web/js/ui.js` (`p.then !== hash`) and View Transition cancellation/redirect guards in `reskin.js` so switching back to `#/cards` from a deep `#/q` screen renders cleanly instead of blank.
- Added a dedicated `a/b` (`/`) fraction key to Row 1 (`.fn-row`) in `web/js/drill.js`, keeping `÷` in the operator column; updated `exprToTex` so `/` renders stacked `\frac{}{}` and `÷` renders inline `\div`.
- Removed `.ak-back::after` 96px spacer in `reskin.css` and added bottom scroll clearance on `body[data-route="cards/session"] #app` and `practice` so `.tagrow` scrolls cleanly above `.ak-bar`.
- Compacted `.formula-row` and `.math-block-eq` spacing on `#/driller/topic`.
- Rebuilt Library `Lesson Reviewers` in `reskin.js` with a big heading + Sort pill and Year-level collapsible cards (`1st Year`–`4th Year`) containing subject dropdowns, matching `Subjects` below; fixed `#screen` repeat-visit guard.
Checks: `node --check` passed on all edited JS files; `in oklch` count = 0; preview HTTP 200; `test-logic.js` ALL TESTS PASSED; `test-ui.js` passed all UI/regression tests (same 2 pre-existing data-only failures: `Calculus 2` and `P1.3`).
