---
name: reading-pack-review
description: "Verify and finalize drafted reading packs (from Gemini 05-DRAFTS or READINGS) before filing them into the vault: runs pack_lint.py, declaude_lint.py, drill_check.js, Python math checks, figure checks, and Topic Web alignment, then files into READINGS and runs the closing build and test suite."
---

# Reading Pack Review

Use this skill to inspect, **fix and fill every gap found**, test, and file reading-pack drafts (for example from `H:\My Drive\GEMINI-READING-PACKS-BUNDLE\05-DRAFTS\`) into `READINGS\`. Never stop at a literal check or report: implement every fix directly before finishing.

## 1. Pre-check the draft folder

1. Ignore `.gdoc` files; always work on the raw `.md` pack, its `Images\` folder, and any `.drill.json` / `- Drill.md`.
2. Confirm the filename uses plain topic-title naming (`<Topic>.md`), not legacy `M`/`P`/`D` codes.
3. Confirm all figures in `Images\` are `.webp` (convert any `.png` during `build-data.js` or beforehand) and that every `![[...|...]]` embed in the `.md` matches an actual file in `Images\`.

## 2. Run automated checks on the PC

Run these from `c:\Users\mqrkd\Desktop\ME REVIEW`:

1. **Pack structure and Obsidian syntax lint:**
   ```powershell
   py "QBANK\QBank App\skills\reading-pack-builder\scripts\pack_lint.py" "<path-to-pack.md>"
   ```
   Target: **0 errors, 0 warnings**. Common fixes:
   - Unescaped callouts (`> [!abstract]`, `> [!tip] Quick fact`, `> [!example]`, `> [!question]-`, `> [!success]-`).
   - Clean YAML front matter (`needs:` as a YAML list, valid `area`, `subject`, `topic`, `board-subject`).
   - Section-level figures and slide/chapter/standard citations.

2. **Declauding lint:**
   ```powershell
   py "QBANK\QBank App\skills\declauding\scripts\declaude_lint.py" "<path-to-pack.md>"
   ```
   Fix genuine AI-style prose (em dashes, forced 3-item triads, staged reveals, agency/chatbot/filler phrases). Keep deliberate board-trap `X, not Y` contrasts and Solving Guide labels (`Spot it:`, `3-Minute Steps:`, `Traps & conventions:`, `Sanity check:`).

3. **Lesson drill check (for the 4 priority subjects: MD1, MD2, PPE, IPE):**
   ```powershell
   & "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\skills\reviewer-builder\scripts\drill_check.js" "<path-to-drill.json>"
   py "QBANK\QBank App\skills\reviewer-builder\scripts\drill_to_md.py" --check
   ```
   Target: 300 draws per numeric item pass with 0 errors.

## 3. Content, math, and Topic Web verification

Check each item by reading the pack:

1. **Topic Web & prerequisite coherence:**
   - Compare `needs:` in YAML front matter against `QBANK\TOPIC WEB.md` and `READINGS\Topic Web Roadmap.md`.
   - Confirm `[[wikilinks]]` use plain topic titles (no `M`/`P`/`D` codes) and match the terminology/notation of prerequisite packs.
2. **Two-layer teaching standard:**
   - Every section has `> [!tip] Quick fact` callout boxes AND full teaching prose.
   - Hardware/applied topics open with a tight 2 to 4 sentence physical picture (what it looks like, where it lives, what job it does, how it breaks) before formulas, and tie practical details (materials, proportions, tolerances) to *why*.
   - Abstract/math topics explain meaning and behavior before mechanics.
3. **Worked examples & arithmetic:**
   - Recompute numerical worked examples in Python to confirm units, formulas, and final rounded answers match.
   - Check that any textbook/source typos are footnoted cleanly.
4. **Required ending sections:**
   - Folded self-checks (`> [!question]-` / `> [!success]-`).
   - `Board-Exam Solving Guide (Under 3 Minutes)`.
   - `Appendix A. Formula sheet` (no standalone formula sheets outside the pack), `Appendix B. Board traps`, `Appendix C. Source index`.
5. **Rule zero:** No mentions of OCR, token budgets, scripts, or production workflow in the pack prose.

## 4. File into `READINGS\` and run closing checks

1. Copy the verified `.md` pack and `Images\*.webp` into `READINGS\<Group>\<Course>\` (move any replaced old version to `_Archive\`, never delete).
2. Copy any `.drill.json` and `- Drill.md` into `QBANK\QBank App\study\<Course>\`.
3. Update `<Course> Overview.md` pack list/table.
4. Rebuild the Topic Web and run the closing suite:
   ```powershell
   py "QBANK\QBank App\tools\topic_web.py"
   py "QBANK\QBank App\tools\qbank_lint.py"
   & "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\build-data.js"
   & "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\test-logic.js"
   & "QBANK\QBank App\buildtools\node\node.exe" "QBANK\QBank App\tools\test-ui.js"
   ```
   Verify `topic_web.py` reports 0 missing needs and 0 loops, and all tests pass.
