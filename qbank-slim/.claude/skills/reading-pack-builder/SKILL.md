---
name: reading-pack-builder
description: "Write reading packs for John's ME board vault - long teaching notes that let a reader skip the lecture and still answer the problem set. Three shapes - a lesson pack built from named decks, lesson PDFs or reviewer chapters (continuous, or split into days when a day count is given); a subject-area page in the manner of an encyclopedia article; and a numbered note tree that digests a book or standard. Use when the user asks for a reading pack, lecture material, a primer, study notes on a named source, an article page for a subject, or to make a book or chapter digestible. Replaces the old article-page-creator and primer-builder skills. Short exam-focused reviewers belong to reviewer-builder (on hold until next semester); bank cards belong to card-builder. Since 2026-11-19 this is the one writing skill in use: every pack also gets a lesson drill (the app's Drill tab) and a Markdown copy of it, and packs are written in curriculum order (QBANK\\_CONTEXT\\WRITING-LADDER.md)."
---

# Reading Pack Builder

A reading pack is a **study runway**. A reader with the prerequisites who has
not attended the lecture reads it front to back and can then answer the problem
set without opening the slides. It is not a summary, an outline, or a formula
sheet with commentary.

This skill merges three older ones (2026-11-15). Shape 1 (lesson pack) is the active core below.
Shape 2 (subject page), Shape 3 (note tree) and day mode now live in `references\` and are read only
when asked for. The old primer, article-page and Wikipedia-lead prose is retired (see `DECISIONS.md`).


## Which skill does what

| Deliverable | Skill |
|---|---|
| Long teaching note (pack, subject page, note tree) + 3-Minute Solving Guide | **this skill** |
| Lesson drill for a pack (`.drill.json`, app Drill tab) and its Markdown copy | **this skill** ("The drill that goes with a pack" below); active now for the 4 priority subjects |
| Short exam-focused reviewer (terms, formulas, worked answers, traps) | `reviewer-builder`, **on hold until next semester** |
| New cards in the master workbook, review sets, Anki export | `card-builder` |
| Cards read out of a source file | `question-extraction` |

## Writing rule until next semester (John, 2026-11-19; updated 2026-11-24)

- **Reading packs only**, for every lesson. Do not write reviewers or standalone
  formula sheets now; formula sheets stay inside each reading pack (`Appendix A`),
  and reviewers start again next semester for that semester's current lessons
  (pulling from each pack and its Solving Guide). A request for a reviewer in
  this period: say it is on hold, offer the pack instead, and write the reviewer
  only if John says so in that same message.
- **Lesson drills (`.drill.json` + Markdown copy):** priority NOW **only** for
  the four priority subjects: `Machine Design 1`, `Machine Design 2`,
  `Power Plant Engineering` (`Power Plant Design with Renewable Energy`), and
  `Industrial Plant Engineering`. Paused until next semester for all other
  subjects.
- **Order**: the topic web order (John, 2026-12-06). `READINGS\Topic Web Roadmap.md`
  lists every topic across all subjects by prerequisite level and names the
  next topics to write under `## Next to write`; `py QBank App\tools\topic_web.py`
  rebuilds it (and `QBank App\topic-web\order.json`) from each pack's `needs:`
  and `QBANK\TOPIC WEB.md`. Take lessons from `## Next to write` unless John
  names a lesson. Lesson sources come from `SOURCES\` and the topic map.
- **Each pack feeds** its `Board-Exam Solving Guide (Under 3 Minutes)`, Appendix A
  formula sheet, and—for the 4 priority subjects—its lesson drill and Markdown
  copy (`drill_to_md.py`).

## Pick the shape first

| The request | Shape |
|---|---|
| Named decks, lesson PDFs or reviewer chapters, often with a problem set | **1. Lesson pack** (continuous by default) |
| ...and the user names days or nights ("3-day pack", "1 night") | **1. Lesson pack, day mode** |
| One page for a whole subject area or topic outline branch | **2. Subject page** |
| A book, standard or long reviewer with no lesson deck behind it | **3. Note tree** |

If it is genuinely ambiguous and expensive, ask once; otherwise pick and say
which. Compressing N days into fewer is reorganizing, never deleting.

## The content standard (John, 2026-11-14; updated 2026-12-06)

Two layers in every section:

1. **Quick facts in callout boxes, in the manner of Capote and Mandawe.** Short,
   exam-ready statements a reader can scan in seconds: a definition, a typical
   value range, a board-fixed convention, a one-line rule. Use `> [!tip] Quick
   fact` (one fact per box, or a short list of related facts). They come on top
   of the callouts already in use; they never replace the teaching prose.
2. **In-depth discussion and worked examples, using the Axler + Physical-First
   approach** (with the engineering depth of Agulan, Mallare, Cengel and Boles,
   Khurmi and Gupta):
   - **Meaning before mechanics (Axler style):** Explain what an object, law, or
     idea *does* and *why* it must be true from basic definitions or physics
     before introducing plug-and-chug formulas. Avoid "magic rabbit" equations
     that appear without motivation.
   - **Physical-first opener for applied / hardware subjects (Machine Design,
     PIPE, Power Plant, HVAC, Manufacturing, Shop Practice):** Never assume the
     reader has seen or handled the part in person. Before the textbook
     definition or formula, give a tight 2 to 4 sentence physical picture:
     (a) what the part looks like and what it touches, (b) where it lives in a
     real machine, and (c) what job it does and what happens without it (or how
     it physically breaks).
   - **Attach the "why" to practical engineering details:** Keep every concrete
     detail from the sources (materials used, standard proportions, tolerances,
     maintenance features, typical values, applications), and tie each detail to
     its engineering reason (e.g., why a key is mild steel: so it shears first
     like a mechanical fuse and protects the shaft; why a Woodruff key fits
     tapered shafts: it tilts in its curved seat).
   - **Formulas as translations:** Present each working equation as the direct
     math translation of the physical behavior or failure mode just explained,
     followed by board-exam traps, units, and full worked examples.
   - **Keep the buildup tight:** Clarify the concept or part in a few crisp
     paragraphs (plus a diagram), then move cleanly into the equations and
     problems so board-review speed is never lost.

**Diagrams are required, not optional** (John, 2026-11-15, after the Machine
Design packs came out with almost none). Every diagram in the lesson that
teaches something (part pictures, cross-sections, free bodies, nomenclature
drawings, schematics, T-s or P-v plots, flow paths, the figures of the worked
examples) is carried into the pack, extracted from the source or redrawn. On
top of that, draw one wherever a section has none and a picture would help.
The figure list (see Figures) records the decision for every source diagram,
and the linter blocks delivery when one is missing. Words alone are the last
resort, for a diagram that can be neither cropped cleanly nor redrawn.

When checking an existing pack against this standard (batch F), report what is
missing (quick-fact callouts, diagrams; `pack_lint.py` lists every section
without a figure) before changing anything. Do not rework
a pack wholesale unless John asks.

## Rule zero: never self-aware about production

The text may help the reader **navigate** ("Section 7 is the performance
calculation", "this builds on Day 2's control volume"). It never mentions
**production**: extraction, OCR, tools, token budgets, what was hard to read,
what was skipped, the question bank, the taxonomy, tagging or coverage
decisions. Coverage gaps go in the source index as facts ("the deck is
image-only; cited by slide title"). Source attribution is a citation, never a
framing sentence like "The official course description reads:". Test each
paragraph: would it appear in a printed textbook chapter? If not, cut it.

## Voice (professor register)

John, 2026-07: "very AI - too shallow. I need to read it like an actual professor."

1. Plain, descriptive headings. No gimmick titles.
2. No consumer-life metaphors, no personification. A comparison stays only when
   it carries real explanatory weight (a standard textbook example, actual
   engineering practice, the principle restated in numbers).
3. Explain the mechanism through physics, then give the number.
4. Define every term of art at first use (`[!info]` definition block).
5. Explain, do not name-drop: if the source cites a case, tell what it showed.
6. Honest status: exact result vs idealization, physical law vs board-fixed
   definition ("1 boiler hp = 35,322 kJ/h is a definition"). A contested claim
   gets a `> [!question] Theory check` saying who disputes it.
7. Bold the load-bearing phrases, so the bold alone recovers the argument.
8. One idea per paragraph; three or more parallel items become a list.
9. Tight prose around the math. John has asked for less commentary, not more.
10. Nothing invented. Outside context is labelled as such.

## Inputs (gather all before drafting)

1. The source decks and handouts; note slide and page counts.
2. Reviewer chapters, often scanned (Capote and Mandawe, Mallare, Agulan,
   reviewer PDFs under `SOURCES\DONE\ALL REVIEWERS`); note the pages used.
3. The problem set, if one exists. It drives depth and order.
4. Property tables the problems need. Parse them into Python once and compute
   from them.
5. Prior packs on the topic: carry their worked examples and figures forward.
   Published textbooks (Sta. Maria, Khurmi, Cengel and Boles and the like) are
   theory sources; their worked examples belong in the pack as worked examples
   (and in its drill), never as bank cards (John, 2026-11-20). Pick the ones
   that teach the lesson's methods and note the book and page.
6. The target subject's existing notes and its `N.0 Course Overview.md`.
7. `QBANK\TOPIC OUTLINE.md`: the authoritative subject / topic / subtopic list.
   The pack's `topic` and `subtopic` properties use these names exactly.
8. Bank cards on the topic (read their stems, never cite them): they show which
   concepts the board asks and how deep.
9. Day budget, only if the user gave one.

## Source extraction

Extract once into a work folder and read from the extracts afterwards.

**Figures first.** On this PC the poppler tools (`pdftoppm`, `pdfimages`) are
not installed; PyMuPDF is. Run the survey on every source PDF:

```bash
python scripts/fig_extract.py survey "deck.pdf" <scratch folder outside the vault>/figs/deck
```

Keep the survey pictures outside the vault (a scratch or temp folder, since W4,
2026-11-19: the vault holds notes and the pictures they show, nothing else).
Copy into `Images\` only the figures a note embeds.

It renders each page (`pg-NN.png`), saves every embedded picture that is not
a logo or background (`img-pNN-K.png`), and writes `figures-draft.md`, one row
per slide holding a picture or a drawing. Open the renders, then copy the rows
that matter into the figure list (see Figures). `fig_extract.py crop` cuts a
box out of a page at 200 dpi (for vector drawings, or a picture together with
its labels); `fig_extract.py image` saves one embedded picture.

The poppler and tesseract commands (not installed on this PC) are in `references\source-extraction-commands.md`.

- If a PDF command times out, do not guess its output: rerun it page by page or
  in chunks of at most 5 pages.
- Drop images that repeat on more than two pages (backgrounds, logos) and
  anything under about 120 px; triage the rest on a contact sheet.
- Read page renders for what the text layer loses (tables, equations drawn as
  images, figure labels). OCR of formulas is unreliable: check every formula
  against the scan.

## Phase 3c-1: Source-Aware Planning & Board Pattern Scan

Before drafting any reading pack:

1. **Read `QBANK\_CONTEXT\CONTENT-TYPES.md`** (the living content-type guide). If
   the lesson introduces a type of material not yet listed there, decide the
   cleanest presentation, use it, and append that type to `CONTENT-TYPES.md`.
2. **Pick the writing mode from the sources:**
   - **Mode A — Textbook-Anchored (`--mode textbook`):** When a published
     textbook chapter or complete lecture deck already gives a coherent teaching
     spine, keep its order intact; clean prose, preserve/redraw diagrams, and
     layer board-review quick facts, local conventions, and traps on top.
   - **Mode B — Fragment-Assembled (`--mode fragments`):** When working from
     scattered handouts, compressed slides, or codes, group and sequence the
     pieces using `CONTENT-TYPES.md`.
3. **Run the free bank-pattern scan** before outlining:
   `py "QBank App\tools\topic_brief.py" --subject "<Course>" --topic "<Topic>" --out "<work-folder>\topic-brief.md"`
   Use it to see real MCQ/problem patterns, common unit traps, and flagged card
   conflicts.
4. **Apply the Authority & Conflict-Flagging Rule** (`CONTENT-TYPES.md`):
   textbooks/modern standards prevail for physics, math, and modern property
   tables (footnote slide/reviewer errors); Philippine statutes and PRC
   board-fixed definitions prevail for local codes; genuine convention splits
   stay clearly flagged beside the physics, in the 3-Minute Solving Guide, and
   in Appendix B.

## Planning and filing

Write the plan and confirm it with the user before writing prose:

- **File map**: note title, target folder, sources feeding it (deck + slide
  range, handout pages, reviewer pages, prior pack sections).
- **Figure list** (`_work/figures.md`, from the survey): every source diagram
  with its decision, and the count shown in the plan ("Keys: 31 figures to
  extract, 4 to redraw, 9 skipped as photos of the same part").
- **Split rule** for multi-subject sources: ideal-cycle theory to the
  thermodynamics subject; plant hardware and plant problems to the plant
  subject; fuels and combustion to combustion; fans and pumps to fluid
  machinery. Cross-link both ways. **File by topic outline, not by which course
  the deck came from.**
- **Vault convention** (READINGS layout, 2026-11-24): vault root
  `C:\Users\mqrkd\Desktop\ME REVIEW\READINGS\`, four group folders:
  `Power and Industrial Plant Engineering`, `Machine Design, Materials and Shop Practice`,
  `Mathematics, Engineering Economics and Basic Engineering Sciences`, `Other Subjects`
  (curriculum courses outside the board groups). Each course folder holds
  `<Course> Overview.md` first (description, reading-pack list, topic list),
  then the packs **straight in the course folder** with plain topic titles
  (`<Title>.md`, no `M`/`P`/`D` ladder codes) and a `needs:` list in YAML front
  matter pointing to prerequisite packs (`[[...]]`, or `needs: []`). Each pack's
  formulas sit in its own `Appendix A`, never in a separate formula-sheet note.
  No `Reading Packs\` or `Notes\` subfolder. `Images\` (every picture) and
  `Reference\` (book notes, corrections registers) only where a course still has them.
  **Reviewers, lesson drills (`.drill.json`) and their Markdown copies are app
  material and never go in the vault**: they live in `QBANK\QBank App\study\<course folder name>\`.
  Every note carries `area`, `subject`, `semester` and `type` properties (for
  Obsidian views and a later Notion import). No colons in file names.
- **Primers are retired** (John, 2026-11-24): the old weekly primers are in
  `_Archive\Vault reorganization 2026-11-24\Primers`; their useful content is
  folded into the reading pack of the same lesson when that pack is written.
- **Superseded packs** move out of the vault to `Desktop\ME REVIEW\_Archive\` (same
  sub-path; since W4, 2026-11-19 the vault keeps no `_Superseded` folders)
  with a manifest table mapping every old section to its new home. Nothing is
  deleted.

### How the app picks packs up (`QBank App\tools\build-data.js`)

- A note with `type: reading-pack` anywhere under `READINGS` (outside
  `_` folders) becomes a **Library pack**,
  listed under its frontmatter `subject`, which must match a course name. The
  leading number in the file name (`9.8`, `14.4`) orders it.
- File names containing `Day` or `Night` are **left out of the Library**.
  Day-mode packs are for Obsidian reading.
- Any `type: formula-sheet` or `type: reviewer` note (vault or `QBank App\study`)
  is listed as a **reviewer** on the Review tab. So is every note in
  `TUTORS\PIPE TUTOR`. Drill copies (`type: drill-set`) are skipped.
- Drills (`.drill.json`) are read from `QBank App\study` (and anywhere in the vault).
- Figures are found by file name anywhere in the vault (`![[name.png]]`) and
  shrunk to WebP. A name that does not resolve is reported as "pack image not
  found" in the sync log.

## Shape 1. Lesson pack

### Continuous mode (default)

```
---
frontmatter (see project profile)
---
# <Topic>
> [!abstract] Overview
> - bold-led bullets: what the pack covers, section by section
> - which PS problems are worked here, and which live in another note

**Sources.** decks, handouts, reviewer pages, with the short citation form of each
**How to read this pack.** which sections are description, which are calculation
**Assumed background.** with [[links]] to the notes that supply it

## 1. <Section>          numbered H2 sections, H3 subsections (7.1, 7.2 ...)
> [!tip] Quick fact       short exam-ready facts (content standard, layer 1)
> [!info] Term            definition blocks
> [!example] Worked Example N. <title> (Sample Problem k)
> > [!success] Answer
> [!note]                 where an assumption lives, what the board tests

## N. Self-checks         5 to 8 folded questions
## Board-Exam Solving Guide (Under 3 Minutes)   [required for quantitative packs]
## Appendix A. Formula sheet
## Appendix B. Board traps
## Appendix C. Source index
## Appendix D. ...        optional (course context, PS readiness map)

[^footnote-id]: corrections, after the appendices
```

Worked examples sit inside the section that teaches their method, labelled with
their problem-set number.

### Board-Exam Solving Guide (Under 3 Minutes)

For any quantitative or calculation topic, place this section right before
`Appendix A. Formula sheet` (keep it brief for purely descriptive topics).
Synthesize the topic's governing formulas with the real board problem patterns
from `topic_brief.py` and the worked examples:
- Group by recurring board problem type (e.g., *Pattern 1: Key sizing in shear vs. crushing*).
- Under each pattern give four tight parts: **Spot it** (10-second trigger: givens/keywords),
  **3-Minute Steps** (numbered calculator-ready sequence), **Traps & conventions**
  (unit slips, gauge vs. absolute, local vs. textbook convention flags), and
  **Sanity check** (quick magnitude or ratio check).
- Mirror those patterns into `QBank App\drillbank\<id>.json` under `"solvingGuide"`
  whenever a drillbank file exists for that topic, so the phone app shows them
  on the Drill screen.

### Day mode

Only when the user gives a day count: read `references\day-mode.md` (layout and sizing).

### Sequencing (both modes)

Foundational, then applied, then computational: concepts and the system-level
picture; component description; performance metrics and definitions by
convention; full energy balances and multi-step computation last. With a
problem set, work backwards from what each question needs.

## Shape 2. Subject page

Only when asked for one page per subject area: read `references\subject-page.md`.

## Shape 3. Note tree

Only for a book, standard or long reviewer with no lesson deck: read `references\note-tree.md`.

## Definition blocks

```markdown
> [!info] Degrees of superheat
> **Degrees of superheat** is the difference between the actual temperature of a
> superheated vapor and the saturation temperature at its pressure.
>
> One or two sentences of explanation: mechanism, where it shows up in a plant.
>
> Formula: $^\circ\text{SH} = t_{\text{actual}} - t_{\text{sat}}$
>
> Units:  deg C ( deg F)
>
> Example: steam at 300  deg C and 5 MPa, $t_{\text{sat}} = 263.94\ ^\circ\text{C}$: 36.06  deg C.
>
> *(Agulan L1.0, slide 24)*
```

Omit a line only when it has no content. Lists of advantages, types and
components are tables or bullet lists, not one block per item.

## Citations are non-negotiable

Every block of source-derived content carries its source:
`*(Agulan L2.1, slide 23)*`, `*(Capote & Mandawe p. 421)*`,
`*(Mallare Deck 2, slide 41)*`. Ranges are fine; silence is not. Appendix C is
built from these. Never cite the question bank.

## Worked examples

Reproduce every worked example and every problem-set problem in full, filling
in the steps the source skipped.

- **Compute before writing.** Solve each note's examples in a Python script
  (`solve/sNN.py`) reading the parsed tables; copy numbers from its output.
  Cross-check steam states with IAPWS-IF97 (`pip install iapws`).
- Problem statement with citation, then a one-line **Basis** (assumptions,
  tables).
- Bold step headers; under each, the equation, the substitution line, the
  result, each on its own line. **Units carried through every substitution.**
- Table lookups show the bracketing rows as a small table with the
  interpolated row in bold, then the factor $f$ and the result.
- Final answer in a nested `> > [!success] Answer`.
- **Never leave self-correcting narration** ("too large, recheck",
  "recompute:"). Fix the numbers offstage. Teaching the reader to sanity-check
  an answer is welcome.
- Ambiguous problems: state the assumption in Basis and footnote it. Wrong
  source answers: give the correct one, footnote the printed one and where it
  went wrong. A source formula that disagrees with its own example: use the
  correct form and footnote both.
- When the source has theory only, build board-format examples on its own
  relations and say so in the header.

## Corrections: footnotes

The text states the **corrected** information. Each correction gets a marker at
the corrected statement and a definition after the appendices:

```markdown
[^isolated]: The lecture states that "the entropy of any isolated system always
increases." The law also covers the reversible limit, in which the entropy stays
constant; the correct statement is that it **never decreases**. *(Agulan L1.0, slide 27)*
```

Short kebab-case ids. Never a callout per correction, never a footnote
definition inside a callout. Also footnote table-edition differences
(Keenan-Keyes vs Cengel/IAPWS), misprints and impossible data. Recompute before
calling something an error.

## Self-checks

Folded, testing reasoning and traps rather than a number three lines up:

```markdown
> [!question]- 2. An engine has an IMEP of 1050 kPa and a BMEP of 900 kPa. What
> happens to its mechanical efficiency at half load?
> > [!success]- Answer
> > $e_m = 900/1050 = 85.7\ \%$; friction MEP stays near 150 kPa, so at half load ...
```

## Appendices

- **A. Formula sheet**: every relation used, grouped, symbols and units defined.
- **B. Board traps**: sign conventions, gauge vs absolute, per-unit-mass vs
  rate, board-fixed definitions, formula forms that differ between sources.
  Ten to fifteen entries.
- **C. Source index**: one table per source, every slide or page mapped to its
  section or to "not used (title / duplicate / decorative)".
- **D.** Only when useful: PS readiness map, course context.

## Math and Obsidian conventions

- Inline `$...$`, display `$$...$$`; never `\(...\)` or `\[...\]`. A literal
  dollar is `\$`.
- Word subscripts in `\text{}`: `$\eta_{\text{th}}$`.
- KaTeX hazards that broke real pages: a superscript needs a base
  (`{}^\circ\text{API}`, not `^\circ API`); no middle dot inside `\text{}`
  (write `\text{kJ/kmol}\cdot\text{K}`); the peso sign has no glyph inside math
  (write PHP in math, keep the sign in prose); keep display math on one line
  inside callouts. KaTeX soft-fails print the bad token in red with no error
  class, so check renders visually.
- Writing TeX from Python: raw strings only (`\f` and `\b` otherwise turn into
  control characters and destroy `\frac` and `\bar`). Scan for `\x0c` / `\x08`
  after any scripted patch.
- Callouts: `[!abstract]` overview or day framing, `[!tip] Quick fact`,
  `[!info]` definition, `[!example]` worked example, `[!success]` answer,
  `[!note]` teaching note, `[!warning]` trap, `[!important]` the why behind a
  key move, `[!question] Theory check`, `[!question]-` folded self-check,
  `[!quote]` source wording, `[!summary]` core idea (note trees). Leave a blank
  line between consecutive callouts or they merge. Tables inside callouts use
  `> |` rows.
- Embeds `![[name.png|480]]`, wikilinks `[[note title]]`,
  `[[note#heading|text]]`. Never relative markdown image links.

## Tables

Redo every readable source table in markdown, units in the header row. A table
that truly cannot be rebuilt is embedded as a cropped image with a caption.

## Figures

The pack carries the lesson's diagrams. Embed each figure **at the point of
discussion**, never in a gallery.

**The figure list** (`_work/figures.md`) is a table with one row per source
diagram:

```markdown
| Slide | Title on the slide | Found | Decision | File | Reason / note |
|---|---|---|---|---|---|
| 9 | Types of Keys (Sunk Keys) | img-p09-1.png 770x690 | extract | 14.4-02-sunk-key-types.png | |
| 15 | Mechanics of a Sunk Key | vector drawing | redraw | 14.4-05-key-forces.png | labels too small to crop |
| 5 | Real-World Applications | img-p05-1.png | skip | | stock photo, repeats slide 7 |
```

- Decision is `extract`, `redraw` or `skip`. Skip only for decoration, stock
  photos with no teaching content, a repeat of a figure already kept, or a
  table of numbers (tables are redone in markdown, see Tables). Every skip
  says why.
- `pack_lint.py --figures _work/figures.md` fails when an extract or redraw
  row is not embedded in the pack, or a skip has no reason.

**Kinds of figure**

- **Extracted** (the default): the embedded picture from the deck, or a 200
  dpi crop of the page when the figure is vector art or its labels sit in
  separate text boxes (`fig_extract.py crop`). Trim the slide title and
  background out of the crop. Screenshotted equations are re-typeset in LaTeX,
  never embedded.
- **Redrawn**: when the source figure is missing, blurry, or crowded with
  slide clutter, or an example deserves its own diagram, draw it with
  matplotlib from computed data, one script per note (`solve/figsNN.py`).
- Each worked example with a drawing in the source keeps that drawing next to
  its Given.
- **Open every PNG before embedding** and fix clipped labels, overlaps and
  wrong arrows.
- Name `<note#>-NN-description.png` (unique across the vault) in the subject's
  `Images\`; embed with a width (`![[14.4-02-sunk-key-types.png|480]]`) and
  follow each embed, on the next line, with an italic caption citing the slide
  or the data basis (`*Sunk keys: rectangular, square, taper. Slide 9.*`).
- The linter errors on a pack with no figures (unless the frontmatter says
  `figures: none` because the source truly has none), and warns on every
  numbered section without one and every figure without a caption.

## Adding to existing notes

- Never rewrite the user's text. Add a headed section
  (`## Lecture additions: <course> <lesson> <topic>`) with only what is
  missing, filed in the note it belongs to.
- Edit by exact-string replacement that matches once; append footnote
  definitions at the end of the file.
- Re-read the note just before editing; John may have changed it in Obsidian.

## Index maintenance

After filing, update every map that points at the notes: the subject's
`N.0 Course Overview.md` (it replaced the old topic lists and the `PPE Index` /
`MD Index` notes on 2026-11-24), `ME BOARDS - Master Topic Index.md`, and source-index
rows in sibling notes. Fix broken links met on the way.

## Savepoints and resume

Keep `PLAN.md` in the work folder: request, confirmed decisions, file map,
status log appended after every deliverable, ending with a `NEXT` line. Write
long notes in parts and assemble. On resume, read `PLAN.md` first and continue
at `NEXT`; do not re-extract what exists.

Work folder: `_Archive\Old work files\scripts-<date>-<name>`
(the project's rule for batch scripts), or a subject `_work\` folder for a
multi-session pack.

## The drill that goes with a pack

**Priority scope (John, 2026-11-24):** Build lesson drills (`.drill.json` and
their Markdown copies) NOW **only** for the four priority subjects:
`Machine Design 1`, `Machine Design 2`, `Power Plant Engineering` (`Power Plant
Design with Renewable Energy`), and `Industrial Plant Engineering`. For all other
subjects, skip the lesson drill until next semester (still populate
`solvingGuide` in `QBank App\drillbank\<id>.json` if a Drill topic exists).

For those four priority subjects, a pack with worked examples or a problem set
gets a lesson drill written in the same sitting (a pack with no numbers in it,
such as a pure description lesson, gets recall items only).

1. File: `<id>.drill.json` in `QBANK\QBank App\study\<course folder name>\` (never
   in the vault); ids use the course prefix
   (`thermo2-gas-cycles`). The format (recall items, numeric items with fresh
   numbers, `vars` / `calc` / `ensure`, sizes) is the one in
   `references\drill-format.md`. Differences while reviewers
   are on hold: `"reviewer"` holds the **pack's file name** (it is the "Read more"
   link; the app finds any note by its title), and there is no `drill:` key to add
   to a reviewer. Never change an existing item id.
2. Content from the pack: formulas from memory (its formula appendix), problems
   with fresh numbers (its worked examples and the problem set), terms (its
   definition blocks), theory check (its self-checks). Every numeric item must
   reproduce the pack's own example with the example's numbers; solve every
   item in Python first.
3. Check with the app's own engine:
   `"QBank App\buildtools\node\node.exe" "QBank App\skills\reviewer-builder\scripts\drill_check.js" "<id>.drill.json"`.
4. **Markdown copy for Obsidian**:
   `py "QBank App\skills\reading-pack-builder\scripts\drill_to_md.py" "<id>.drill.json"`
   writes `<Title> - Drill.md` beside it (`type: drill-set`; recall items and
   problem parts in folded callouts, one fixed draw of the numbers). Run it
   again whenever the drill changes (`--all --check` lists copies that are
   missing or out of date). Never edit the copy by hand: it carries
   `generated: drill_to_md` and is rewritten from the JSON. The app does not
   list this note on the Review tab; the interactive drill is already there.
5. The declauding pass covers the drill's prose (asks, reveals, hints); math,
   JSON keys and numbers stay as they are.

Practice problems beyond the drill (more problems with fresh numbers for one
topic) go into the same drill as another section, not into a new file.

## Verification and the declauding pass

1. **Declauding pass** (required, John's rule 2026-11-14; targeted edits 2026-11-24):
   run `py "QBank App\skills\declauding\scripts\declaude_lint.py" "<pack>.md"`
   and make targeted edits to flagged model-sounding phrases rather than full
   rewrites; check afterwards that every number, formula, citation and footnote
   survived unchanged. It does not touch math, tables, code or quoted source text.
2. **Lint** every note with `scripts/pack_lint.py` (add `--days` for day mode,
   `--slides` for source coverage, `--vault` for link checks, `--figures
   _work/figures.md` for the figure list; the figure check is required). Errors block
   delivery. Subject pages also pass `scripts/article_lint.py`.
3. **Link check** across the vault: every `[[link]]` and `![[embed]]` resolves.
4. **Independent arithmetic check** for packs with worked examples: separate
   read-only agents (only if the user agrees to the cost), split by file, each
   recomputing every substitution line in Python, reporting only errors above
   about 0.3 % or a wrong unit, sign or formula. Fix with corrected text and a
   footnote where the source was at fault.
5. The app picks the pack up at the next background sync. To see it sooner,
   run the closing sequence in the project instructions (build, tests); ask
   before running `SYNC.bat`.

## Delivery and record

- Write Markdown and figures straight into the vault folder on the PC.
- Do not write a file when a chat answer would do; do not create duplicate
  variants of an existing pack; never delete (retire to `Desktop\ME REVIEW\_Archive`, outside the vault).
- Close with the project routine: entry in `QBANK\_CONTEXT\logs\study-material.md`
  (what was filed where, corrections that matter, checks run and not run),
  open items in `OPEN.md`.
- Report to John in a few plain lines.

## Scripts

- `scripts/fig_extract.py survey|crop|image`: finds the diagrams in a lesson
  PDF and pulls them out (PyMuPDF; run with no arguments for usage).
- `scripts/pack_lint.py PACK.md [--vault DIR] [--days] [--slides SPEC,...] [--figures LIST]`:
  frontmatter keys, one H1, `[!abstract]`, math delimiters, figures (none at
  all, sections without one, captions, the figure list), embeds and links,
  footnotes, callout merging, production phrasing, self-checks, appendices,
  citations, day sections, source-index coverage.
- `scripts/article_lint.py`: subject-page checks (coverage against a topic
  slice JSON and `map.json`, word floor, self-awareness phrases, example
  fumbles). Run with `-h` for usage.
- `scripts/drill_to_md.py DRILL.json | --all [--check]`: the Markdown copy of a
  lesson drill (see "The drill that goes with a pack"). Uses the app's formula
  rules; exit code 1 when a problem cannot draw numbers.
- `QBank App\tools\topic_web.py`: rebuilds `READINGS\Topic Web Roadmap.md` and
  `QBank App\topic-web\order.json` from pack `needs:` and `QBANK\TOPIC WEB.md`.

---

## Project profile - John's ME board vault

- John: BS ME at NEUST, preparing for the Philippine ME board. Groups: I
  Mathematics (MESL in the bank), II Power and Industrial Plant Engineering
  (PIPE), III Machine Design (MD).
- Naming: plain topic titles (`<Title>.md`) and `<Course> Overview.md` (no
  `M`/`P`/`D` or `N.x` codes, per 2026-12-06 topic-web decision). Check the
  course's `<Course> Overview.md` and `READINGS\Topic Web Roadmap.md` for
  existing packs and prerequisites (`needs:`).
- Sources: Agulan ME 414 Lesson decks and Problem Solving handouts; Mallare
  decks; Capote and Mandawe *Power Plant Engineering Reviewer*; Cengel 7e SI
  appendix; Khurmi and Gupta *Machine Design*. Philippine sources use older
  Keenan-Keyes steam values: compute with Cengel 7e / IAPWS-IF97 and footnote
  differences.
- Frontmatter (Shape 1 and 2):
  ```yaml
  type: reading-pack
  area: Power and Industrial Plant Engineering   # or Machine Design, Mathematics
  subject: Power Plant Engineering               # must match the course name the app lists
  topic: "Diesel power plants"                   # TOPIC OUTLINE.md name, quoted
  subtopic: [ ... ]                              # outline subtopic names
  concepts: [ ... ]
  sources: [ "Agulan L4.0, slides 1-31", ... ]
  status: unread                                 # only John moves it on
  board-subject: PIPE                            # PIPE | MD | MESL
  tags: [ ... ]
  ```
  Add `days: N` in day mode and `supersedes:` when a pack replaces another.
  Note trees use `type: primer` on leaves and `type: index` on index notes.
- Exemplars: continuous `9.8 Diesel Power Plants`, `5.2 Combustion and Flue Gas
  Analysis`, `2.3 Vapor and Combined Power Cycles`, `14.1` to `14.7` (Machine
  Design 1); day mode, the Steam Power Plant 3-Day pack in
  `_Archive\Vault tidy 2026-11-19\PROJECT\Subjects\...\Power Plant Engineering\Reading Packs\_Superseded\`; note tree, the
  10 Rules of Casting vault (Campbell's *Castings Practice*).
- Binding preferences: every calculation step on its own line, inline math,
  boxed answers, lookups with bracketing rows and interpolation factor,
  minimal prose around the math, plain headers, no metaphors, corrections in
  the text with footnotes, diagrams included, tables redone in markdown, no
  colons in file names. He reads in Obsidian and in the phone app, so math,
  embeds and links must be right the first time.
- Declauding scope for EXISTING packs (John, 2026-11-14): only Machine Design 1
  and Power Plant Engineering for now; report against the content standard
  before rewriting. New packs always get the pass.
