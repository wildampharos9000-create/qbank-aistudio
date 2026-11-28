---
name: question-extraction
description: Turn reviewer files (PDFs, decks, phone photos and screenshots) into cards in John's MASTER Question Bank.xlsx, as the second filter after the free reading program on the PC (intake.py). The program reads the file and drops questions already in the bank; this skill checks what is left one item at a time - stem against the picture, duplicate or new, key solved - and adds the new cards through card-builder's add_cards.py with a backup, then moves the source to DONE. Use when the user says extract, add this set to the bank, continue extraction, or names a folder under To extract. New cards written from scratch belong to card-builder; checking existing cards belongs to verification.
---

# Question extraction (second filter after the reading program)

Two passes, in this order:

1. **The reading program** (`QBank App\tools\intake.py`, free, runs on the PC and in the
   background sync) reads every file under `SOURCES\To extract`, splits it into questions,
   and compares each with the bank. What it leaves, per file, in `SOURCES\To extract\_READ`:
   `text\<file>.txt` (all the text), `new\<file>.new.json` (only questions not in the
   bank, each with the printed key, and `like` / `near` pointing at the closest bank
   card) and `STATUS.md` (counts per file). It catches most duplicates at no cost.
2. **This skill** is the judgement the program cannot make: is the text right, is it
   really new, what is the answer, where is it filed. Every item is still checked on its
   own; the program only decides what to show.

Do not re-read a whole source that the program has read. Work from the worksheet, and
open the source only for items flagged on it.

## Which skill does what

| Job | Skill |
|---|---|
| Cards read out of a source file | **this skill** |
| New cards written from a lesson or topic | `card-builder` (its `add_cards.py` also writes this skill's cards) |
| Checking cards already in the bank, and the disagreements this skill finds | `verification` |
| Fixing filing after the classifier | `topic-tagging` |

## Rules (John's, from `_CONTEXT\DECISIONS.md`, "Question bank")

- Check every card on its own. A shared pattern says where to look, never the answer.
- Same question, same numbers as a bank card: skip it (`dup`). Different numbers: a new card.
- Wrong printed key: change it and say why in Basis. No printed option right: rewrite
  the most-wrong option to the right value and key it.
- Several options right: accept all (`key: B,D`). Misprint: fix the text and say so.
- The answer rests on a reviewer-only value, an assumption, or sources that disagree:
  `UNCHECKED`, with the letter still filled.
- `Status` and `Basis` carry trust; nothing else does. Basis starts with a bracket grade:
  `[checked]`, `[solved; no key printed]`, `[checked; key changed B -> C]`,
  `[checked; printed text corrected]`, `[checked; no printed option was correct, option C rewritten]`,
  `[settled; more than one option accepted]`.

## Workflow

Work folder: `_Archive\Old work files\scripts-<yyyymmdd>-<name>\`
(queue.py makes it). Scripts are in `QBank App\skills\question-extraction\scripts\`.
Python is `py`; the workbook must be closed in Excel.

**Job size (S6, John 2026-11-24).** Cap one extractor job at about 40 to 50 new items,
or 30 to 50 pages of a dense solution book (Faires, Cengel); cut bigger sources into
equal chunks. Run 2 or 3 helpers at a time, not 5 to 7: the 5-hour limit is a budget,
and big chunks still running when it hit lost the most work. Add each finished chunk
at once (`finish_batch.py`) so the next chunk checks against a current bank.

1. **Start.** Read `_CONTEXT\STATE.md` (top), `OPEN.md` and the last entries of
   `_CONTEXT\logs\extraction.md`. Check the source has been read:
   `py queue.py --list`. If it is not there, run the reading program on it
   (`py "QBank App\tools\intake.py" --file "<part of the name>"`). If the program
   could not read it (animated keys, old `.ppt`), see "Files the program cannot read".
2. **Worksheet.** `py queue.py "<part of the path>"` writes `worksheet.txt`,
   `items.json` and `disagree.txt` in the work folder and prints the counts. Each
   worksheet block shows the text as read, options, printed key, warnings, and the
   closest bank card (`like` = same wording, other numbers; `near` = similar).
3. **Decide each item**, in batches of about 40, into `decisions.txt` (format in
   `to_cards.py`'s header):
   - Compare with the `like` / `near` card: same numbers means `dup`; check the
     numbers one by one, since OCR changes digits.
   - Items with a warning ("read from a picture", "words run together", "two options
     the same", "stem may be cut") get the picture read: photos directly, PDF pages
     with `py look.py <file> <page> --work <folder>`. Fix the text with `set`.
   - **Picture rule (S1, John 2026-11-24, narrow):** the picture may be skipped only
     for a number problem that has a printed key, no queue warning and no figure,
     when your Python answer matches the printed key to 3 significant figures. Theory
     items, items with no printed key, and everything flagged still get the picture.
     On a solution book of mostly number problems this saves most of the image cost.
   - **Solve every problem in one Python file per batch** (`calc.py` in the work
     folder), printing one line per item: the value and the option it matches. Never
     solve in prose. A computed value must match an option within rounding; if none
     does, find the misprint or rewrite an option.
   - Theory items: decide from the definition or the governing rule; the `like` card's
     Basis often already carries it.
   - Filing: leave `file:` out to copy the `like` / `near` card's place; give
     `Area > Topic > Subtopic > Sub-subtopic` (or 3-part `Area > Topic > Subtopic`, names exactly as in `QBANK\TOPIC OUTLINE.md`) when that
     card is filed for a different idea.
   - Basis: one or two plain sentences, the rule or the computation in short. Run the
     `declauding` skill on the Basis lines, then check no number changed.
4. **Cards.** `py to_cards.py <work folder>` refuses until every item is decided once
   and each new card has a key, a basis and a filing; it writes `cards.json` and
   `skipped.json`. Then from `QBank App\skills`:
   `py card-builder\scripts\add_cards.py <work>\cards.json` (check only; read its
   near-duplicate warnings and drop any real duplicate), then the same with
   `--apply --tag <name>` (backup in `QBank App\backups`, refuses if the workbook
   changed meanwhile).
5. **Disagreements.** `disagree.txt` lists bank cards whose answer this source
   disagrees with. Do not change them in this pass: add them to `OPEN.md` for the
   `verification` skill (or check them now with it if there are few).
6. **Move the source** to `SOURCES\DONE\` under the same sub-path (create folders; move,
   never delete). John is not asked to do it.
7. **Close.** Closing sequence: `py "QBank App\tools\qbank_lint.py" "<QBANK>"`, then in
   `QBank App`: `buildtools\node\node.exe tools\build-data.js` and
   `buildtools\node\node.exe tools\test-logic.js` (two old failures are known; see
   `OPEN.md`). Ask before `SYNC.bat`; otherwise the background sync
   carries the cards to the phone.
8. **Record.** Entry in `_CONTEXT\logs\extraction.md`: source, counts (new / CONFIRMED /
   UNCHECKED with the list / duplicates / skipped, adding up to the items found), fixes
   and rewritten options, bank cards found wrong, backup name, work folder, checks run.
   Update `OPEN.md`. Report to John in a few plain lines; one source per thread.

## What OCR and extraction get wrong (check on flagged items)

- Words run together or split; `l`/`1`, `O`/`0`, `5`/`S` swapped in numbers.
- Lost marks: superscripts (`m3` read as `m`), minus signs, degree signs (`59°` read as
  `590`), `x 10^-3` losing the caret, subscripts (`CO2` as `CO`). Two identical options
  usually mean one of these, not a duplicate.
- Percents divided by 100 (`2%` as `0.02`); ratios turned into clock times (`1:200`
  as `04:20:00`) by a spreadsheet.
- Stems cut at the start (begins lowercase or mid-sentence), or two questions joined;
  options bled into the stem; an answer line bled into option D.
- Answer marked by a line *after* the item in some layouts (IBONG PDFs: the answer
  line belongs to the item above it). Check the direction on one item you can solve.
- Photo sets (refreshers, weekly exams, AERC day exams) print no key: every key there
  is solved, grade `[solved; no key printed]`.

## Files the program cannot read

MD Elements 01/05/07/09 (keys are slide animations) and old `.ppt` decks (Elements
06/08, Hard Terms 1-3) are listed in `OPEN.md`. For these, read the pages or slides as
pictures (`look.py` for PDFs; save a `.ppt` as `.pptx` or PDF first if Office is
available), write the items into `items.json` yourself in the same shape
(`id, file, n, p, q, A-D, key`), and carry on from step 3. Keep the scripts for such a
deck in its work folder so the next part continues from them.
