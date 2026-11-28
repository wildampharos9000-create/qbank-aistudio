---
name: card-builder
description: Write new study cards for John's QBank phone app straight into MASTER Question Bank.xlsx - board-style multiple-choice, problem and direct-answer cards made from a lesson, reading pack, reviewer or a topic the bank covers thinly, each checked, graded (CONFIRMED / UNCHECKED with a written Basis), filed under TOPIC OUTLINE.md and added with a backup. Use when the user asks to make cards, flashcards, questions on a topic, "fill the gaps in the bank", or a deck to review. Replaces anki-deck-builder - the app's own spaced review replaced Anki. Cards read out of a source file belong to question-extraction.
---

# Card Builder

The phone app is John's card reviewer (its own spaced review, `web\js\sr.js`,
AnkiDroid-style counters). Every card lives in one place:
`QBANK\MASTER Question Bank.xlsx`, sheet `Questions`. This skill writes new
cards there; the background sync carries them to the phone.

This skill replaces `anki-deck-builder` (2026-11-15, edit list batch E1). What
carried over: one card format per kind of question, never contradicting the
checked answer, stable IDs so progress survives, tags from the topic tree.
What changed: no Anki models, GUIDs or `.apkg` files. The app reads the
workbook; the CardID is the stable ID; Subject Area / Topic / Subtopic are the
tags. The old export script is kept in `_Archive\skills-before-2026-11-15`
and reads the July 15-column layout, so it would need rewriting before use.

## Which skill does what

| Job | Skill |
|---|---|
| Write new cards (from a lesson, pack, reviewer, or a thin topic) | **this skill** |
| Read cards out of a reviewer PDF, deck or photo set | `question-extraction` |
| Check existing cards' keys | `verification` |
| Fix Subject Area / Topic / Subtopic | `topic-tagging` |
| Long notes and reviewers | `reading-pack-builder`, `reviewer-builder` |

## The bank (22 columns, sheet `Questions`)

`CardID, No., Question, A, B, C, D, Answer, Answer text, Type, Subject Area,
Topic, Subtopic, Group, Sheet, Source, Orig Q#, Flag, MY NOTES, Status, Basis,
Correction`

- **CardID** = `Group|Sheet|No.`, frozen once written (the phone's review
  progress hangs on it). Never renumber, never reuse.
- **Group**: `PIPE`, `MD` or `MESL` (Mathematics; old cards keep `MATH|MATH|n`
  IDs).
- **Sheet**: the batch's own name, e.g. `Card Builder - Keys and Couplings`
  or one running sheet per subject (`Card Builder MD`). New cards never go
  onto an existing extraction sheet.
- **Type**: `Theory`, `Problem solving` or `Direct answer`. The app shows a
  `Problem solving` card as a problem (options folded away, solve first); a
  card with options and another type as multiple choice; no options as an
  open card.
- **Subject Area / Topic / Subtopic / Sub-subtopic**: names exactly as in
  `QBANK\TOPIC OUTLINE.md`; up to 5 sub-subtopics joined with `"; "`.
- **Source**: where the content comes from (`Khurmi & Gupta 13.4`,
  `Agulan L4.0 slide 23`, `14.4 Keys and Couplings`). **Orig Q#**: the
  batch's own running label (`CB-KEYS-7`).
- **Status** and **Basis** carry trust; nothing else does.
  - `CONFIRMED`: answer checked by a written reason.
  - `UNCHECKED`: the answer rests on a reviewer-only value, an assumption, or
    sources that disagree. The answer letter is still filled.
  - Basis starts with a bracket grade, then the reason:
    `[checked] ...`, `[solved] ...`, `[checked; source misprint corrected] ...`.
    MY NOTES is the same text without the bracket (the script fills it).
- **Flag** stays empty on new cards.

## What makes a good card

1. **Board style.** Four options A to D, one right, three distractors that a
   real student would pick: the common unit slip, the wrong diameter, the
   gauge-for-absolute mix-up, a near-synonym term. Never joke options, never
   "all of the above" unless the board uses it on that kind of item.
2. **One idea per card.** A definition, one relation, one computation.
3. **Every number solved in Python first.** The key comes from the script,
   and the distractors are computed from the named mistakes. Keep the script
   in the work folder.
4. **Realistic givens**: standard sizes, allowable stresses, real steam
   states, plant ratings that exist.
5. **Self-contained stem.** All data in the stem; units stated; no "the
   figure above".
6. **Not a duplicate.** Search the bank for the topic's cards first (by
   Subject Area and Topic, then by key words). Same question with the same
   numbers: do not add it. Same question with different numbers: allowed, and
   useful for problem cards. The script lists near-duplicates.
7. **Coverage first**: aim at outline subtopics with few cards (counts are in
   `TOPIC OUTLINE.md`) and at what the lesson's quiz asks.
8. **Plain wording.** Stems and options read like a board exam, not like an
   explanation. The Basis is one or two plain sentences: the governing rule
   or the computation in short, with its source.

## Workflow

1. Read `QBANK\_CONTEXT\STATE.md` (top) and `OPEN.md`; agree the scope with
   John (topic, how many cards, which source).
2. Read the source (reading pack, reviewer, lesson, textbook section) and the
   bank's existing cards on that topic.
3. Write the cards and a solving script in the work folder
   `_Archive\Old work files\scripts-<date>-cards-<name>\`.
   Output a `cards.json` (a list of objects with the bank's column names; see
   the script's header).
4. **Declauding pass** on the Basis text (the `declauding` skill), then check
   that no number or formula changed. Stems and options stay in exam wording.
5. Check, then write:
   ```
   python "QBank App\skills\card-builder\scripts\add_cards.py" cards.json
   python "QBank App\skills\card-builder\scripts\add_cards.py" cards.json --apply --tag cards-<name>
   ```
   The first run writes nothing and lists errors and near-duplicates. The
   second backs up the workbook to `QBank App\backups\master-pre-<tag>-<time>.xlsx`,
   appends the cards with new CardIDs, and refuses if the workbook changed on
   disk meanwhile. Excel must be closed.
6. Closing sequence (from the project instructions):
   `python "QBank App\tools\qbank_lint.py" <QBANK>`, then
   `node tools\build-data.js` and `node tools\test-logic.js` in `QBank App`
   (Node is `QBank App\buildtools\node\node.exe`). Ask before `SYNC.bat` or
   `SYNC.bat`; otherwise the background sync carries the cards to the phone.
7. Record: entry in `QBANK\_CONTEXT\logs\extraction.md` (sheet name, card
   count, CONFIRMED / UNCHECKED split with the UNCHECKED list, backup name),
   open items in `OPEN.md`. Report to John in a few plain lines.

## Review sets on the phone

The app builds review sets from filters (subject area, topic, subtopic and the
other filters on the set editor); a card joins a set while it matches. New cards therefore show up in any
set whose filters they match, with no extra step. To suggest a set for a new
batch, tell John the filter to use (for example Topic = "Shafts & keys").
