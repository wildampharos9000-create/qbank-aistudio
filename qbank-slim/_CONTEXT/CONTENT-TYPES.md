# Content-Type Guide for Study Material (Self-Updating)

> Read by every Phase 3c writer (`study-writer` in Claude Code, and Antigravity) before drafting a reading pack. This file is **open-ended**: never force material into a category that distorts it. When a lesson brings a kind of content not listed here, decide the cleanest way to present it and append that type below.

---

## 1. Two Writing Modes (Pick from the Actual Sources)

Choose the mode before calling `gemini_draft.py` or outlining the pack:

- **Mode A — Textbook-Anchored ("layer on top"):** Use when a published textbook chapter (Cengel & Boles, Khurmi & Gupta, Holman, Sta. Maria, Arora, etc.) or a complete, well-ordered lecture deck already provides a strong teaching spine.
  - Preserve the chapter's natural teaching flow and section structure.
  - Clean and tighten prose into professor register, keep/redraw the teaching diagrams, and verify all worked examples in Python.
  - Layer Philippine board-review material (Capote & Mandawe quick facts, extra board formulas, local conventions, traps, and recurring board problem patterns from `topic_brief.py`) directly into the matching sections.
  - **Do NOT shred a textbook chapter into buckets** just to reassemble it.
- **Mode B — Fragment-Assembled ("build the spine"):** Use when the sources are scattered handouts, compressed slide decks, formula sheets, problem sets, or statutory codes with no single teaching narrative.
  - Tag extracted material naturally by content type (`gemini_draft.py --mode fragments`), deduplicate overlaps, and sequence from foundations -> components/definitions -> governing relations -> multi-step problem solving.

---

## 2. Starting Content Types (Open-Ended)

| Content type | What belongs here | Format in the Reading Pack | Where else it feeds |
|---|---|---|---|
| **Concepts & physical mechanisms** | How a machine, cycle, or physical law works and why | Numbered prose sections + diagrams (`![[...\|480]]`) | Self-checks (`[!question]-`) |
| **Terminologies & definitions** | Technical terms, classifications, property meanings | `> [!info] <Term>` definition blocks (or compact comparison table for 3+ related types) | Lesson drill `Terms` (when active) |
| **Quick facts & general truths** | Board-ready one-liners, typical value ranges, thumb rules | `> [!tip] Quick fact` callout boxes | Lesson drill `Theory check` |
| **Standards, codes, conventions & empirical rules** | Sign rules, ASME/PSME/RA rules, board-fixed definitions (`1 boiler hp = 35,322 kJ/h`), empirical proportions | Prose + `> [!note]` or `> [!warning]` flag; note exact scope/origin | Appendix B (Board traps) + Solving Guide |
| **Formulas & derivations** | Governing equations, rearranged forms, symbol units, derivation steps needed by the board | Display math `$$...$$` in section with symbols/units defined once | Appendix A (Formula sheet) + `drillbank/<id>.json` formulas |
| **Worked examples & multi-step calculations** | Textbook examples, sample problems, problem-set items | `> [!example]` with Python-verified steps (one line per step, units carried) + `> > [!success] Answer` | Lesson drill numeric items (4 priority subjects) |
| **Tables, charts & diagrams** | Property tables, curves, schematics, T-s / P-v plots, free bodies | Markdown tables (units in headers); cropped/redrawn PNGs embedded at point of discussion | Visual inspection during review |
| **Board question patterns (MCQ & Problem Solving)** | Recurring board setups, givens -> unknown chains, unit/key traps (from `topic_brief.py`) | Dedicated `## Board-Exam Solving Guide (Under 3 Minutes)` before Appendix A | `drillbank/<id>.json` (`solvingGuide`) |

---

## 3. Authority & Conflict-Flagging Rule (Textbooks vs. Philippine Board Sources)

When a foreign textbook and a Philippine board reviewer or lecture deck disagree, **always flag the disagreement explicitly—never silently hide either side**:

1. **Physics, math, derivations, and modern property tables -> Published Textbook / Modern Standard prevails.**
   - State the scientifically accurate law, derivation, or property value (e.g., Cengel / IAPWS-IF97 steam properties, correct thermodynamic limits) in the main text.
   - Footnote (`[^id]`) any error or outdated number printed in a slide or reviewer.
2. **Philippine laws, local codes, and PRC board-fixed definitions -> Philippine Board / Local Standard prevails.**
   - Follow local statutes and board definitions (e.g., RA 8495, PSME Code, `1 boiler hp = 35,322 kJ/h`) as the primary rule for exam answers, citing the code/convention explicitly.
3. **Genuine convention splits** (e.g., ASME vs. Khurmi empirical proportions, Keenan-Keyes vs. IAPWS-IF97 steam tables, SI vs. English/mixed-unit shortcuts):
   - Teach the clean textbook physics in the main body.
   - Flag the Philippine board convention prominently right beside it **and** in the `Board-Exam Solving Guide (Under 3 Minutes)` + `Appendix B. Board traps`, with a footnote citing both sources.

---

## 4. Self-Updating Rule

Whenever a lesson contains material that does not fit cleanly into Section 2 (for example: *iterative design-selection loops*, *equipment troubleshooting & failure symptoms*, *chart-reading workflows* like psychrometric/Mollier/Moody charts, *statutory clauses & penalties* in ME Laws, or *shop procedures & tool geometry*):
1. Choose the cleanest Markdown/callout structure that serves the reader.
2. Use it in the pack.
3. Append the new type and its formatting rule under **Types added during Phase 3c** below, and mention the addition in `QBANK\_CONTEXT\logs\study-material.md`.

## Types added during Phase 3c
*(Append new content types here as encountered during Phase 3c.)*
- **Chart-reading workflow** (2026-11-29, P2A.5 psychrometrics): when a lesson relies on reading a chart (psychrometric, Mollier, Moody), give a `> [!note]` block with a table "to read X, move along line Y", then numbered steps, and an accuracy caveat comparing the chart reading with the equation value. Feeds the Solving Guide (chart vs equation trap).
