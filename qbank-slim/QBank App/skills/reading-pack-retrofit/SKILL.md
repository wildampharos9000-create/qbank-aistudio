---
name: reading-pack-retrofit
description: "Upgrade existing reading packs in READINGS to match the current Topic Web (needs front matter, plain titles, prerequisite coherence) and the current reading-pack-builder standard (Axler + Physical-First prose, Quick fact callouts, .webp figures, Solving Guide, Appendices A-C, declauding pass, and priority-subject drills)."
---

# Reading Pack Retrofit

Use this skill to bring older reading packs in `READINGS\` up to the current Topic Web and `reading-pack-builder` standard without losing verified work.

## 1. Audit the existing pack first

Before editing:
1. Run `pack_lint.py` and `declaude_lint.py` on the pack to see current errors, missing-figure warnings, and style issues.
2. Check the pack's `needs:` list in YAML front matter against `QBANK\TOPIC WEB.md` and `READINGS\Topic Web Roadmap.md`.
3. Read every prerequisite pack listed in `needs:` (whether in `READINGS\` or `05-DRAFTS\`) so you keep exact notation, symbols, and definitions consistent.

## 2. Preserve verified content

- Keep all accurate worked examples, Python-checked numbers, source page/slide citations, correction footnotes, and existing `.webp` diagrams.
- Never delete an old pack or image; if replacing a file wholesale, archive the previous copy under `_Archive\`.

## 3. Upgrade checklist

Apply each missing layer from `reading-pack-builder/SKILL.md`:

1. **Topic Web & prerequisite coherence:**
   - Ensure `needs:` in YAML front matter lists all direct prerequisites using `[[Plain Title]]` format.
   - Replace any legacy `M`/`P`/`D` pack codes in `[[wikilinks]]` with plain topic titles.
   - Add or update `Assumed background` and cross-links so the pack builds directly on its `needs:` packs instead of re-teaching them from scratch.

2. **Two-layer teaching standard (Axler + Physical-First):**
   - **Hardware / applied subjects** (Machine Design 1 & 2, Power Plant, Industrial Plant, Workshop, Machine Shop, Manufacturing): open each component or system section with a tight 2 to 4 sentence physical picture (what it looks like and touches, where it lives in a real machine/plant, what job it does, and how it physically fails) before giving the textbook definition or formula.
   - **Attach the "why" to practical details:** Explain *why* standard materials, proportions, tolerances, or safety conventions are used.
   - **Meaning before mechanics:** Present each formula as the math translation of the physical behavior just explained.

3. **Quick fact callout boxes:**
   - Add `> [!tip] Quick fact` boxes in each section for exam-ready definitions, board-fixed conventions, typical value ranges, and one-line rules. Never let callouts replace the teaching prose.

4. **Diagrams (`.webp`):**
   - Check every section and worked example for a helpful diagram. Add cropped source diagrams or generated schematic `.webp` figures in `Images\` for any section flagged as missing a figure.
   - Embed using `![[filename.webp|width]]` with an italic source/description caption.

5. **Ending sections & formula consolidation:**
   - Ensure folded self-checks (`> [!question]-` / `> [!success]-`), `Board-Exam Solving Guide (Under 3 Minutes)`, `Appendix A. Formula sheet`, `Appendix B. Board traps`, and `Appendix C. Source index` are all present and complete.
   - Fold any stray standalone formula sheets into `Appendix A` (no standalone formula sheets).

6. **Declauding pass:**
   - Run `declaude_lint.py` and rewrite em dashes, forced 3-item triads, staged reveals, and AI filler into plain technical prose while keeping every fact and number intact.

7. **Lesson drills (4 priority subjects only):**
   - For `Machine Design 1`, `Machine Design 2`, `Power Plant Design with Renewable Energy`, and `Industrial Plant Engineering`, verify or update the companion `.drill.json` and `- Drill.md` in `QBANK\QBank App\study\<Course>\` and run `drill_check.js` (300 draws per numeric item).

## 4. Verify after upgrading

Run the full check suite from `c:\Users\mqrkd\Desktop\ME REVIEW`:
```powershell
py "QBANK\QBank App\skills\reading-pack-builder\scripts\pack_lint.py" "<pack.md>"
py "QBANK\QBank App\skills\declauding\scripts\declaude_lint.py" "<pack.md>"
py "QBANK\QBank App\tools\topic_web.py"
& "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\build-data.js"
& "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\test-logic.js"
& "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\test-ui.js"
```
