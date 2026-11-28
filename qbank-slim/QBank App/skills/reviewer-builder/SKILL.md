---
name: reviewer-builder
description: Write a reviewer for one lesson or topic of John's ME board study - a short, exam-focused note (terms, formulas, worked answers, traps) plus its lesson drill file (formulas from memory, problems with fresh numbers, terms, theory check) that the QBank phone app lists on the Review tab. Also covers formula sheets and the drill sets the PIPE TUTOR project writes. Use when the user asks for a reviewer, a formula sheet, a lesson drill, "something to review before the quiz", or exam prep for a lesson. Replaces study-material-builder. Long teaching notes go to reading-pack-builder; bank cards go to card-builder.
---

# Reviewer Builder

> **On hold until next semester (John, 2026-11-19; updated 2026-11-24).** The semester has ended, so
> only reading packs are written now (`reading-pack-builder`, in the order of
> `QBANK\_CONTEXT\WRITING-LADDER.md`). Do not write a reviewer or a standalone
> formula sheet unless John asks for one in that same message; formula sheets stay
> inside each reading pack (`Appendix A`). Lesson drills (`.drill.json` + Markdown
> copy) are active now **only** for the four priority subjects: `Machine Design 1`,
> `Machine Design 2`, `Power Plant Engineering` (`Power Plant Design with Renewable Energy`),
> and `Industrial Plant Engineering` (paused until next semester for all other subjects).
> When reviewers resume next semester, they will draw directly from each reading pack
> and its `Board-Exam Solving Guide (Under 3 Minutes)`. The lesson drill format
> below is still the reference for pack drills; `reading-pack-builder` says how a
> pack's drill and its Markdown copy are made.

A reviewer is what John reads the night before a quiz or exam: the lesson
boiled down to what gets asked, with every formula and the traps. It sits
beside a full reading pack and links to it. The drill that comes with it lets
him practise on the phone with fresh numbers each time.

This skill replaces `study-material-builder` (2026-11-15, edit list batch E1).
That skill's reading-pack and primer-tree modes now live in
`reading-pack-builder`; what is left here is the reviewer and its drill, the
shape the Machine Design 1 lessons established in November 2026.

## Which skill does what

| Deliverable | Skill |
|---|---|
| Reviewer note, formula sheet, lesson drill (`.drill.json`) | **this skill** |
| Long teaching note (reading pack, subject page, note tree) | `reading-pack-builder` |
| New cards in the master workbook, review sets, Anki export | `card-builder` |

A reviewer is built **after** its reading pack, or from one. If no pack exists,
say so and offer to build the pack first, or build the reviewer straight from
the source and note that the full treatment is missing.

## What the app does with it (`QBank App\tools\build-data.js`)

- A note with `type: reviewer` or `type: formula-sheet` (in `QBank App\study` or
  the vault), or any note in `TUTORS\PIPE TUTOR`, is listed on the **Review tab**
  under its `subject`.
- `drill: <id>` in the frontmatter links the reviewer to `<id>.drill.json`;
  the drill shows under **Lesson drills** on the Review tab and as a Drill
  button on the reviewer.
- A drill file is found in `QBank App\study` (or anywhere in the vault) by its `.drill.json` ending.
- The app picks both up at the next background sync.

## The reviewer note

File: `QBANK\QBank App\study\<course folder name>\<Lesson title> - Reviewer.md`.
Reviewers and drills are app material and stay out of the vault (John, 2026-11-24).

```markdown
---
type: reviewer
area: Machine Design                 # Power and Industrial Plant Engineering | Machine Design | Mathematics
subject: Machine Design 1            # course name exactly as the app lists it
topic: "Shafts & keys"               # TOPIC OUTLINE.md topic, quoted
lesson: "Lesson 04 Keys and Couplings"
drill: md1-keys                      # id of the drill file
board-subject: MD                    # PIPE | MD | MESL
tags:
  - machine-design-1
  - reviewer
---
# Keys and Couplings - Reviewer

> [!abstract] What this lesson asks for
> - one bullet per thing the quiz can ask

Full treatment, derivations and every worked step: [[14.4 Keys and Couplings]].

## 1. Terms
## 2. Formulas
## 3. Worked answers
## 4. Traps
```

### 1. Terms
One bullet per term the board or the quiz can ask: the term in bold, a
one-sentence definition, one more sentence only if the mechanism is needed.
Types and classifications as short lists or a table.

### 2. Formulas
Every formula the lesson uses, grouped by topic, each with its symbols and
units defined once. Display math for the main relations, inline for the
variants. Board-fixed constants and conventions stated as such
("$P_i = 2840\,d$ N is an empirical rule, $d$ in mm").

### 3. Worked answers
The lesson's sample problems and problem-set problems, short form: given,
the governing equation, the substitution with units, the boxed answer. One
line per step. No narration. Every number computed in Python before it is
written (`solve/` script in the work folder), never typed from memory.

### 4. Traps
The mistakes that cost marks: unit slips, which diameter to use, gauge vs
absolute, a formula that differs between sources (say which one the board
uses), a misprint in the lecture (state the correct value; footnote the
printed one).

### Rules for the note
- Short: about 500 to 1,700 words. If it grows past that, the material belongs
  in the reading pack.
- The content standard from `reading-pack-builder` applies in small: quick
  facts may sit in `> [!tip] Quick fact` boxes.
- **Figures are required** (John, 2026-11-15). The reviewer carries the
  lesson's key diagrams, usually 3 to 6: the ones a reader needs to read the
  formulas (dimension letters, force directions, part names, the shape of a
  curve). Put each beside the formula or term it explains, at width 420, with
  an italic caption on the next line citing the slide:
  `![[14.4-03-flange-coupling.png|420]]` then `*Flange coupling, bolt circle
  D_b. Slide 30.*`. Reuse the reading pack's figures by file name. If the pack
  has none, pull them from the lesson the same way the reading pack does
  (`reading-pack-builder\scripts\fig_extract.py survey`, then `crop` or
  `image`) and save them in the subject's `Images\` under the pack's numbering,
  so the pack can use them too. `reviewer_lint.py` fails a reviewer with no
  figure unless the frontmatter says `figures: none` (lesson with no
  diagrams at all).
- Same voice as the reading packs: professor register, plain headings, no
  metaphors, never self-aware about production (no mention of extraction,
  tools, the question bank or what was skipped).
- Math: inline `$...$`, display `$$...$$`, never `\(...\)`; word subscripts in
  `\text{}`; no middle dot inside `\text{}`; TeX written from Python only with
  raw strings.
- Corrections to the source: corrected value in the text, footnote with the
  printed value and slide, as in the reading packs.
- Link to the full reading pack near the top.

## Formula sheets

`type: formula-sheet`, file `<Topic> - Formula Sheet.md`, only when John asks for one
in that message; it goes in `QBank App\study\<course>\` (or `PIPE TUTOR` when the tutor
project writes it), never in the vault. The vault keeps formulas only in each reading
pack's `Appendix A` (John, 2026-11-25).
Same frontmatter keys as a reviewer, plus `companion: "[[<reading pack>]]"`.
Body: an `[!abstract]` saying how to read the sheet, then formulas grouped by
topic with symbols and units, then a short traps list.

## The lesson drill (`<id>.drill.json`)

The format now lives in `reading-pack-builder
eferences\drill-format.md` (one copy, moved 2026-11-24). Read it there. The checker `scripts\drill_check.js` stays in this skill.

## Workflow

1. Read the lesson source and its reading pack (or note that there is none).
   Read `QBANK\TOPIC OUTLINE.md` for the topic name.
2. List what the lesson can ask; that list becomes the `[!abstract]`. List
   the key diagrams too (from the pack's figures, or the survey of the lesson).
3. Solve every worked answer and every numeric drill item in a Python script
   (work folder `_Archive\Old work files\scripts-<date>-<name>`).
4. Write the reviewer note and the drill file.
5. **Declauding pass** (required): run the `declauding` skill on the prose of
   the reviewer (terms, traps, notes). Leave math, tables, JSON and quoted
   source text alone. Check afterwards that every number and formula is
   unchanged.
6. Check:
   - `python "QBank App\skills\reviewer-builder\scripts\reviewer_lint.py" "<note>.md" --vault "C:\Users\mqrkd\Desktop\ME REVIEW\READINGS"`
   - `"QBank App\buildtools\node\node.exe" "QBank App\skills\reviewer-builder\scripts\drill_check.js" "<id>.drill.json"`
     (draws fresh numbers 300 times per problem with the app's own engine;
     fails on a missing value, an impossible `ensure` or a leftover `{{...}}`).
   Errors block delivery.
7. Record: entry in `QBANK\_CONTEXT\logs\study-material.md` (files, checks run,
   checks not run), open items in `OPEN.md`. The next background sync publishes
   it; ask before running `SYNC.bat`.

## PIPE TUTOR output

The tutor project writes into `TUTORS\PIPE TUTOR` (its delivery inbox; its
own instructions are `Tutor Context - Vault and Output Addendum.md`). Notes
there appear on the Review tab as they are. When a tutor note is worth
keeping, file it into `QBank App\study\<course>\` with the frontmatter
above, and leave the inbox copy for John to clear (the app lists the vault copy
once). Do not move or delete tutor files without asking.

## Project profile

- Group names in the bank: MESL (Mathematics), PIPE, MD. Vault group folders
  (READINGS, 2026-11-24): `Power and Industrial Plant Engineering`,
  `Machine Design, Materials and Shop Practice`,
  `Mathematics, Engineering Economics and Basic Engineering Sciences`, `Other Subjects`.
  Reviewers go in `QBANK\QBank App\study\<course folder name>\` with `type: reviewer`.
- Exemplars: the seven Machine Design 1 reviewers and `md1-*.drill.json` in
  `QBank App\study\Machine Design 1\`; for formula
  sheets, `PIPE TUTOR\Geothermal and Combined Cycle - Formula Sheet.md`.
- John's preferences that bind here: every calculation step on its own line,
  units carried, boxed answers, minimal prose, plain headings, corrections in
  the text with footnotes, no colons in file names.
