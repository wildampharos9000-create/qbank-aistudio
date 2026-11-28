---
name: topic-tagging
description: File the cards of John's MASTER Question Bank.xlsx under Subject Area, Topic and Subtopic from TOPIC OUTLINE.md, and settle card types, as the second filter after the free classifier on the PC (classify.py). The classifier suggests; this skill reads each suggestion with its question and decides Y (take it), K (keep, and stop asking) or C (both wrong, file it here), files cards with no topic or off the outline by hand, and writes everything through the classifier's own apply step with a backup and undo record. App edits are authoritative and are never moved. Use when the user says tag, re-tag, fix the topics, decide the classifier suggestions, why is this card under the wrong subject, or after new cards land with no filing.
---

# Topic tagging (second filter after the classifier)

Two passes, in this order:

1. **The classifier** (`QBank App\tools\classify.py`, free, runs on the PC; full run
   with `CLASSIFY-CARDS.bat`, card types also checked by every sync) compares every
   card with the cards most like it and suggests a different place or card type where
   both of its checks agree. It is right about four times in five, so it never moves a
   card's filing by itself. It writes `classify\last-proposals.json` and
   `classify\SUGGESTIONS.xlsx`.
2. **This skill** decides each suggestion with the question in front of it, and files
   what the classifier cannot (cards with no topic, cards off the outline, a new sheet).

## Fixed points

- **The outline is the list of places.** `QBANK\TOPIC OUTLINE.md`: `### Subject Area`,
  `- **Topic**`, `    - Subtopic`, `        - Sub-subtopic`. Every place written must be on it,
  spelled exactly. `Sub-subtopic` may hold up to 5 values per card, joined with `"; "`.
- **Auto-expand when a branch is missing (John, 2026-11-26).** If tagging encounters a genuine
  missing topic, subtopic, or sub-subtopic, expand `TOPIC OUTLINE.md` (and matching `ROADMAP.md`
  / `TOPIC RULES.json`) automatically without waiting for John's approval, and note it in the
  session summary.
- **App edits are authoritative** (John, 2026-11-15). Topics and subtopics John makes
  or sets in the app stay; the sync adds new names to the outline
  (`outline_sync.py --write`). A name missing from the outline means the outline is
  behind: never move cards out of it. Cards whose filing was set on the phone are
  listed in `classify\locked.json` with a time; `apply_tags.py` refuses to move them.
- **Card type**: `Problem solving` when a value is computed from given data; `Theory`
  (John says "MCQ") for recall, a law or code value, a formula to recognise, or a
  question that needs its options; `Direct answer` for open recall cards.
- Filing never touches the question, options, key, Status or Basis.

## How to decide

- File by what the card tests, not a word in it ("bacteria in sewage" tests wastewater,
  not biology).
- Keep similar cards together. Choices made on 2026-11-15 (log `logs\tools.md`): pure
  torsion goes to Mechanics of Deformable Bodies > Torsion, shaft design to Machine
  Design 1 > Shafts & keys, punching force to Sheet-metal & press work.
- Where the outline has two near-identical subtopics ("Foundation design" and
  "Foundation design & materials"), keep the card where it is (K).
- Names the classifier makes up and the outline lacks ("Solving", "Metrics and
  performance") are never used: C with an outline place, or K.
- A family of cards filed wrong together is not caught by the classifier. When a
  decision exposes one, run `review.py cards --ids-file` on that family.

## Workflow

Scripts: `QBank App\skills\topic-tagging\scripts\` (they use `QBank App\tools\classify.py`).
Python is `py`; Excel closed. Work folder: `_Archive\Old work files\scripts-<date>-tags-<name>`.

1. Read `_CONTEXT\STATE.md` (top), `OPEN.md` and the last entries of `logs\tools.md`.
2. **Classifier suggestions.** Run the classifier if its output is old
   (`py "QBank App\tools\classify.py"`, a few minutes), then `py review.py suggestions`.
   Pages `Topic-NN.txt`, `Subtopic-NN.txt`, `Type-NN.txt`, 150 lines each:
   ```
   7| TD1>Ideal gas>Processes ==> TD2>Gas cycles>Otto cycle [s]
     Q: An Otto engine has a compression ratio of 8 ... || A: 56.5%
   ```
   Write one line per item in `dec-T00.txt` (for Topic-00), `dec-S00.txt`, `dec-Y00.txt`:
   `7 Y`, `8 K`, `9 C TD2>Gas cycles>Diesel cycle` (subtopic pages: `C <Subtopic>`;
   type pages: `C Theory`). Every line of a page gets a decision.
3. **Hand filing.** `py review.py cards --blank` (no topic), `--off` (off the outline),
   `--sheet "<sheet>"` (a new batch) or `--ids-file <file>`. It writes `Cards-NN.txt`
   and `outline.txt` (the places of only the areas involved). Write `tags.txt`:
   `MD|MD Elements & MCQ|1 => ME > Bearings > Rolling bearings`.
4. **Check, then write**: `py apply_tags.py <work>` checks every place against the
   outline, the phone locks and the card's current filing, and prints the problems;
   fix until clean. Then `py apply_tags.py <work> --go`: written through
   `classify.apply_changes` (backup `QBank App\backups\master-pre-classify-<time>.xlsx`,
   undo with CLASSIFY-CARDS.bat, U), and K cards added to `classify\keep.json`
   (backed up first) so the classifier stops suggesting them.
5. **Check the whole bank**: `py review.py check` counts cards off the outline; it must
   not go up. Then in `QBank App`: `buildtools\node\node.exe tools\build-data.js` and
   `buildtools\node\node.exe tools\test-logic.js`. Ask before `SYNC.bat`.
6. **Record** in `_CONTEXT\logs\tools.md`: counts of Y / K / C / hand-filed, cards
   written, backup and undo record, off-outline count before and after, work folder.
   Update `OPEN.md`.

## Outline changes

New topics are rare and are John's call (he makes them in the app; the sync carries
them to the outline). If no place fits, file at the closest place, list the cards in
`OPEN.md` and propose the new topic or subtopic to John. Do not edit `TOPIC OUTLINE.md`
by hand without his yes; if he agrees, add it under the right parent, then file.
