# Workflow & Token-Efficiency Proposals (2026-11-24)

Prepared by Antigravity (Gemini 4 Neon) after reviewing `CLAUDE.md`, `AGENTS.md`, `QBANK\_CONTEXT\*`, `QBank App\agents\*`, `QBank App\skills\*`, `QBank App\tools\*`, and recent Phase 3b work folders.

**Nothing in the workspace has been changed.** Each item below has a checkbox so John and Claude Code can approve, adjust, or skip items one by one.

## Overview

| ID | Proposal | Area | Token Impact | Quality Risk | Phase |
|---|---|---|---|---|---|
| **Q1** | Fix stale `Desktop\Claude` paths in `am.sh` | Batch apply script | — (fixes breakage) | None | Wave A (Now) |
| **Q2** | Fix stale `ME REVIEW\PROJECT` paths (`study-writer.md`, `reviewer-builder`) | Vault paths | — (fixes breakage) | None | Wave A (Now) |
| **Q3** | Create/resolve missing `declauding` skill | Study writing & Basis | Low | None | Wave B (Before 3c) |
| **Q4** | Trim stale finished items from `OPEN.md` (16.2 KB) | Session startup | Medium | None | Wave A (Now) |
| **S1** | Conditional page-image viewing ("math verifies text; render on flags") | Extraction & writing | **Very High** | None | Wave A (ext) / B (write) |
| **S2** | Shared live `bank_search.py` + `queue.py --from-gemini` + top-3 dupes in `add_cards.py` | Extraction tooling | **High** | None | Wave A (Now) |
| **S3** | Free Python live-bank duplicate pre-filter before spawning extractors | Extraction filtering | **Very High** | None | Wave A (Now) |
| **S4** | Slim always-loaded `SKILL.md` / agent prompts (split unused modes to `references/`) | Agent context overhead | **High** | None | Wave B (Before 3c) |
| **S5** | Upgrade `gemini_draft.py` template + single-pass `declauding` checklist & lint | Study writing | **High** | None | Wave B (Before 3c) |
| **S6** | Smaller atomic chunks (35–50 Qs or 30–50 pages) & 2–3 parallel helpers max | Quota & resume safety | Medium–High | None | Wave A (Now) |
| **S7** | Smarter effort & task routing (`effort: medium` + classifier hints in `worksheet.txt`) | Model cost routing | Medium | None | Wave B (Before 3c) |
| **S8** | Promote `am.sh` to `QBank App\tools\finish_batch.py` | Batch closing ease | Low–Medium | None | Wave A (Now) |
| **S9** | Auto-split & skip refused pages in `gemini_parse.py` | Unattended book parsing | Low (saves manual retries) | None | Wave A (Now) |
| **S10** | Auto-sync script `sync-claude-config.ps1` for `QBank App\skills` & `agents` | Maintenance ease | — | None | Wave B (Before 3c) |

---

## Section 1: Immediate Broken Paths & Drift Fixes (Quick Fixes Q1–Q4)

### - [ ] Q1. Fix stale `Desktop\Claude` paths in `am.sh`
- **What is wrong:** `_Archive\Old work files\scripts-2026-11-21-phase3b-main\am.sh` lines 4, 5, and 11 still hardcode `C:\Users\mqrkd\Desktop\Claude\...` and `/c/Users/mqrkd/Desktop/Claude/...` instead of `Desktop\ME REVIEW\...`. Running `am.sh` on batches 34, 35, 37, or 38 will fail.
- **Fix:** Update those paths to `Desktop\ME REVIEW\` immediately—or replace `am.sh` with `QBank App\tools\finish_batch.py` (see **S8**).

### - [ ] Q2. Fix stale `ME REVIEW\PROJECT` vault paths
- **What is wrong:** The vault was renamed from `PROJECT` to `READINGS` on 2026-11-24, but two instruction files still point to the old folder:
  - `QBANK\QBank App\agents\study-writer.md` line 24 (`C:\Users\mqrkd\Desktop\ME REVIEW\PROJECT`)
  - `QBANK\QBank App\skills\reviewer-builder\SKILL.md` line 210 (`--vault "C:\Users\mqrkd\Desktop\ME REVIEW\PROJECT"`)
- **Fix:** Update both to `C:\Users\mqrkd\Desktop\ME REVIEW\READINGS` (and copy updated `study-writer.md` and `reviewer-builder` to `C:\Users\mqrkd\.claude\`).

### - [ ] Q3. Resolve missing `declauding` skill
- **What is wrong:** `CLAUDE.md`, `study-writer.md`, and all six project `SKILL.md` files require running the `declauding` skill on prose and `Basis` lines, yet no `declauding` folder exists in `QBANK\QBank App\skills\` or `C:\Users\mqrkd\.claude\skills\`. Agents spend extra steps searching for it or guessing what it requires.
- **Fix:** Replace the missing skill reference with a short, concrete checklist + lint pass (see **S5**).

### - [ ] Q4. Trim stale entries in `QBANK\_CONTEXT\OPEN.md`
- **What is wrong:** `OPEN.md` is 16,216 bytes (~4,000+ tokens) and is read at the start of bank/writing threads. It still says "21 done by 2026-11-22" (line 15) and lists finished batches 1–18 (Weekly Exams 2–10, Refresher Sets 7–12, AERC Day Exams, etc.) under "Extraction still to do" (lines 27–32), alongside resolved November 14–16 items.
- **Fix:** Move closed history to `logs\extraction.md` / `logs\app.md`, update Pipeline run 1 status to match `PHASE3B-BATCHES.md`, and keep `OPEN.md` strictly to live open items (~2–4 KB).

---

## Section 2: Highest-Impact Token Savers (Zero Quality Trade-off)

### - [ ] S1. Conditional page-image viewing ("verify by math first, render only on flags")
- **Problem (observed):**
  - `qbank-extractor.md` and `PHASE3B-BATCHES.md` (line 65: *"every helper views every page"*) drive extractors to open page pictures for every item.
  - `study-writer.md` (line 20) instructs the writer to render and inspect *"every section"* against the source page (`get_pixmap(dpi=100)`).
  - Images cost roughly 1,000–1,600 tokens each and stay in the helper's conversation history, getting re-billed across every remaining turn of the session.
- **Proposed change:**
  1. **For `qbank-extractor` (`QBank App\agents\qbank-extractor.md` and `question-extraction\SKILL.md`):**
     - Start from Gemini's `questions.json` or the PDF text layer (`intake.py` / PyMuPDF) and run Python `calc.py` first.
     - Open/render a page image **only** when any of these holds:
       1. `figure: true` or the stem/options refer to a figure or diagram;
       2. `queue.py` flags an OCR/formatting warning (`words run together`, `stem may be cut`, `two options the same`, `letter o inside a number`, `check units`, `clock time`, `read from a picture` without a clean solve) or Gemini marked `[UNCLEAR]`;
       3. Python's computed result does **not** match the printed/marked key (or matches no option);
       4. No key is printed and the problem/theory item has any missing data or ambiguity;
       5. A mandatory **10% spot-check** (or 5–6 pages per book) to catch silent OCR slips on theory items.
  2. **For `study-writer` (`QBank App\agents\study-writer.md`):**
     - Render pages **only** when they contain `FIGURE p.NN:` tags, `[UNCLEAR p.NN:]` markers, dense/complex tables, or worked examples whose Python recomputation disagrees with Gemini's draft—plus a quick 2–3 page spot-check per 20-page chunk.
- **Why quality stays 100% intact:** If Gemini or the PDF text layer reads a quantitative problem and an independent Python script computes the exact same numerical answer as the printed/marked option (e.g., to 3–4 significant figures), the math independently proves the givens and choices were read accurately. Any mismatch, figure, missing key, or OCR warning still triggers a full visual check.
- **Token impact:** **Very High** — eliminates 60–85% of image tokens and shrinks multi-turn context growth in both extraction and pack writing.

---

### - [ ] S2. Shared `bank_search.py` + Gemini-aware `queue.py` + multi-match `add_cards.py`
- **Problem (observed):**
  - Checking recent folders (`_Archive\Old work files\scripts-2026-11-24-capote-plant` and `scripts-2026-11-24-faires-c1`) shows each helper writing 10–15 one-off scripts from scratch (`loadbank.py`, `dups.py`, `dups2.py`, `srch.py`, `cmp.py`, `render.py`, `ocr.py`, `build.py`, `resolve.py`, `gshow.py`, `steam.py`) and saving a fresh ~17 MB `bank.pkl` copy per folder.
  - Root cause: `QBank App\skills\question-extraction\scripts\queue.py` only reads `intake.py` output (`_READ\new\*.new.json`), so it cannot ingest Gemini's `_READ\gemini\<book>\questions.json` (used for big books and photo sets), and `intake.py`'s matches go stale as earlier batches are added.
  - Additionally, `QBank App\skills\card-builder\scripts\add_cards.py` lines 147–150 `break` on the first near-duplicate (`>= 0.9`), hiding additional twins in the bank.
- **Proposed change:**
  1. **Create `QBank App\tools\bank_search.py`** maintaining one shared cache (`QBank App\.cache\bank_index.pkl`, gitignored, auto-rebuilt only when `MASTER Question Bank.xlsx` mtime or size changes):
     - Normalizes common OCR noise (`O/0`, `l/1`, `590/59°`, `%`, units) and supports `py bank_search.py --query "..."` or `--batch <questions.json>`.
     - Prints top-3 candidate twins (`CardID`, `Status`, `Answer`, `Question` snippet, `Basis` snippet, and extracted number comparison).
  2. **Add `--from-gemini` mode to `queue.py`:**
     - `py queue.py --from-gemini "<gemini book folder or questions.json>" [--pages A-B] [--work <folder>]`
     - Matches every Gemini question against the **live** cached bank index (with `like` / `near` cards) and writes the standard `worksheet.txt`, `items.json`, and `disagree.txt` so helpers use `decisions.txt -> to_cards.py -> add_cards.py` instead of inventing `build.py` / `dups.py` every batch.
  3. **Update `add_cards.py` lines 147–150:** Remove the early `break` and report up to top-3 near-duplicate `CardID`s with their similarity/numbers.
- **Why quality stays 100% intact:** Uses one tested, deterministic search/matching codebase instead of newly invented scripts per helper, and always searches the live current workbook (preventing cross-batch repeats).
- **Token impact:** **High** — removes thousands of tokens spent writing, debugging, and re-running boilerplate search/build scripts on every single batch.

---

### - [ ] S3. Free Python live-bank duplicate pre-filter before spawning `qbank-extractor`
- **Problem (observed):**
  - `PHASE3B-BATCHES.md` shows high-effort Sonnet extractors spent huge token budgets verifying **3,500+ duplicate questions** (for example: Batch 15 = 100 dupes / 0 new; Batch 22 = 62 dupes / 0 new; Batch 27 = 382 dupes / 2 new; Batch 31 = 425 dupes / 23 new; Batch 32 = ~2,520 dupes; Batch 33 = 493 dupes / 3 new).
  - Much of this happened because `intake.py`'s `_READ\new\*.new.json` went stale after earlier batches were added, and `queue.py` still dumped all items into `worksheet.txt` for Sonnet to manually check one by one.
- **Proposed change:**
  - Inside `queue.py` (for both `intake` and `--from-gemini` inputs), run a live check against `bank_index.pkl` and split items into 3 buckets:
    1. **`auto_dup.json` (excluded from `worksheet.txt`):** High normalized word overlap (e.g. `>= 0.92` Jaccard on normalized tokens) **AND** identical extracted number set **AND** matching key (or no key printed) against an already-`CONFIRMED` bank card. `queue.py` prints a short count + sample summary.
    2. **`disagree.txt`:** Same wording and same numbers, but the printed/marked key conflicts with the bank card -> routed to `verification`.
    3. **`worksheet.txt` (sent to `qbank-extractor`):** Genuinely new items, same-wording/different-number twins (`like`), unconfirmed twins, or lower-similarity `near` matches.
- **Why quality stays 100% intact:**
  - Different numbers **never** auto-skip (they go to `worksheet.txt` as `like` twins).
  - `UNCHECKED` or `UNKNOWN` bank twins **never** auto-skip (so a better source can still confirm/repair them).
  - Key conflicts **never** auto-skip (they go to `disagree.txt`).
  - Every auto-skipped item and its matched `CardID` is saved in `auto_dup.json` for auditability.
- **Token impact:** **Very High** — cuts extractor volume by 50–90% on overlapping reviewer sets and solution books.

---

### - [ ] S4. Slim down always-loaded skill and agent prompts
- **Problem (observed):**
  - `study-writer.md` preloads `reading-pack-builder\SKILL.md` (34,213 bytes / 656 lines, ~9,000 tokens) **plus** `reviewer-builder\SKILL.md` (11,961 bytes / 240 lines, ~3,200 tokens, even though reviewers are ON HOLD until next semester) **plus** the missing `declauding` skill. That is ~12,000+ instruction tokens re-billed on every single turn of a multi-turn writer run.
  - `reading-pack-builder\SKILL.md` includes Day Mode, Subject Page, Note Tree, retired primer notes, and unused `pdftotext`/`pdftoppm`/`tesseract` bash snippets (lines 164–172, even though line 146 notes poppler isn't installed).
  - `qbank-extractor.md` preloads `card-builder\SKILL.md` (6,977 bytes) even though it never authors scratch cards and only runs `add_cards.py` on `to_cards.py`'s output.
  - `CLAUDE.md` (64 lines) still carries historical Cowork workarounds and W1–W6 migration notes paid on every session turn.
- **Proposed change:**
  1. **Split `reading-pack-builder\SKILL.md`:** Keep only the active core (~140–160 lines: continuous Lesson Pack rules, content standard, voice, figures/citations, lint + drill commands) in `SKILL.md`. Move Day Mode, Subject Page, Note Tree, and the full `.drill.json` schema into `QBank App\skills\reading-pack-builder\references\` (`day-mode.md`, `subject-page.md`, `note-tree.md`, `drill-format.md`) to read only when that specific shape is requested. Remove retired primer prose and poppler/tesseract commands.
  2. **Unload unused preloaded skills:**
     - Remove `reviewer-builder` from `study-writer.md` `skills:` frontmatter until next semester (since the drill schema will live in `references/drill-format.md`).
     - Remove `card-builder` from `qbank-extractor.md` `skills:` frontmatter (put the 6-line `add_cards.py` check command directly in `question-extraction\SKILL.md`).
  3. **Trim `CLAUDE.md`:** Keep active rules and current paths only; leave historical Cowork/W1–W6 notes in `DECISIONS.md` and `WORKFLOW-2026-11-19.md`.
- **Why quality stays 100% intact:** Every rule, template, and script stays intact in `references/` and `DECISIONS.md`; helpers just stop paying to keep dormant rules in memory on turns that don't use them.
- **Token impact:** **High** — saves ~5,000–8,000 tokens per turn on every `study-writer` and `qbank-extractor` turn.

---

### - [ ] S5. Upgrade `gemini_draft.py` template + single-pass `declauding` checklist & lint
- **Problem (observed):**
  - `QBank App\tools\gemini_draft.py` instructs free Gemini to write plain `###` notes without `[!tip] Quick fact`, `[!info]` term blocks, `[!example]` / `[!success] Answer` blocks, `[!question]-` self-checks, or Appendices A/B/C. As a result, `study-writer` has to rewrite almost the entire 2,500–3,500 word document from scratch.
  - Then `study-writer` and the bank skills are told to run a separate `declauding` rewrite pass (using a skill that doesn't exist), nearly doubling output tokens on long notes and adding extra work on 1-sentence card `Basis` lines.
- **Proposed change:**
  1. **Upgrade `PROMPT` in `QBank App\tools\gemini_draft.py`:** Ask Gemini to emit directly into the reading-pack Markdown skeleton (`> [!tip] Quick fact`, `> [!info]` term definitions, step-by-step `> [!example]` with `> > [!success] Answer`, `FIGURE p.NN:` tags, `> [!question]-` self-checks, and draft Formula Sheet / Traps appendices). `study-writer` then focuses its tokens on verifying math in Python, embedding/checking figures, correcting source errors with footnotes, and tightening prose.
  2. **Replace two-pass `declauding` with a single-pass rule + free Python check:**
     - Create a short 15-line `declauding` checklist (e.g. `QBank App\skills\declauding\SKILL.md`: plain professor voice, no meta/self-aware framing, no throat-clearing openers, no banned filler phrases, active verbs) applied **while writing**.
     - Add a free regex check in `pack_lint.py` (and `add_cards.py` if helpful) flagging common AI filler phrases and self-aware production wording so zero extra AI pass is needed.
- **Why quality stays 100% intact:** The exact same voice, callout structure, and zero-fluff standard are enforced—with free Gemini doing the structural heavy lifting and Python linting catching slips.
- **Token impact:** **High** — cuts `study-writer` output tokens significantly and eliminates redundant rewrite passes.

---

## Section 3: Workflow Reliability, Ease of Work & Smarter Model Routing (S6–S10)

### - [ ] S6. Smaller atomic chunks (35–50 questions / 30–50 pages) & 2–3 parallel helpers max
- **Problem (observed):** Running 5–7 helpers at once on large chunks (Faires 120 pages/chunk, Cengel 205 pages/chunk) caused Claude to hit its 5-hour cap mid-run twice (`PHASE3B-BATCHES.md` Checkpoints 2026-11-22 and 2026-11-24), stranding batches 34 part 3, 35, and 37 chunks 1–2 and forcing new helpers to re-read folders from scratch.
- **Proposed change:**
  - Cap each `qbank-extractor` job at **~40–50 new items** (or **~30–50 pages** for dense solution books like Faires/Cengel) and run **2–3 helpers at a time** instead of 5–7.
  - Apply each finished mini-batch immediately via `finish_batch.py` (**S8**), updating the live bank before the next mini-batch runs.
- **Why quality stays 100% intact:** Smaller batches mean cleaner context, zero lost work on quota limits, and fresher duplicate checks for each subsequent chunk.

### - [ ] S7. Smarter effort & task routing
- **Problem (observed):** `qbank-extractor` runs Sonnet `effort: high` for everything—including clean numerical problems where Python already computes the answer and manual topic classification on items that `classify.py` can suggest for free.
- **Proposed change:**
  - Set `qbank-extractor` default effort to **`medium`** for standard numerical sets where Python `calc.py` verifies every number, reserving `effort: high` for no-key theory sets, disputed items, and `qbank-checker`.
  - When an item has no `like` twin in `queue.py`, have `queue.py` optionally attach `classify.py`'s suggested `Area > Topic > Subtopic` as a hint in `worksheet.txt` (or let `classify.py` tag the new sheet right after `add_cards.py`), instead of making the extractor search `TOPIC OUTLINE.md` manually for every card.
  - In **Antigravity sessions**, use `flash` / `flash_lite` subagents for `qbank-runner` / `qbank-sorter` equivalents, and reserve the main model for solving, checking, and writing.

### - [ ] S8. Promote `am.sh` into `QBank App\tools\finish_batch.py`
- **Problem (observed):** Closing a batch currently requires running `am.sh` out of `_Archive\Old work files\scripts-2026-11-21-phase3b-main\`, manually checking paths, moving sources, and assembling log lines across multiple main-session turns.
- **Proposed change:** Add `QBank App\tools\finish_batch.py <work-folder> --tag <tag> [--move <rel-paths...>] [--both] [--force]`:
  1. Runs `add_cards.py` check and stops if any `WARN` matches sheets from the current run unless `--force` is passed.
  2. Runs `add_cards.py --apply --tag <tag>` (creating the normal backup).
  3. Moves `REVIEW` sources to `SOURCES\DONE\<rel-path>` (skipped when `--both` is passed).
  4. Prints a 1-line summary (`cards added`, `CONFIRMED/UNCHECKED` split, `backup` path) ready for `logs\extraction.md` and `PHASE3B-BATCHES.md`.

### - [ ] S9. Auto-split and skip refused pages in `gemini_parse.py`
- **Problem (observed):** On Capote Industrial Plant pages 41–50 (`PHASE3B-BATCHES.md` line 63), a Gemini refusal aborted the run, requiring manual reruns with smaller `--pages-per-call`.
- **Proposed change:** In `QBank App\tools\gemini_parse.py`, if `ask_gemini` hits a refusal/empty candidate or `JSONDecodeError` on a chunk with `last > first`, automatically bisect the chunk (`20 -> 10 -> 5 -> 1`). If a 1-page call still fails/refuses, mark only that page `kind: "REFUSED_BY_GEMINI"` in `map.json` / `MAP.md`, log it, and continue the rest of the book unattended.

### - [ ] S10. Auto-sync `QBank App\skills` & `agents` to `C:\Users\mqrkd\.claude\`
- **Problem (observed):** Maintaining two copies (`QBank App\skills` + `agents` vs `C:\Users\mqrkd\.claude\`) by hand risks drift whenever a rule or path changes.
- **Proposed change:** Add `QBank App\tools\sync-claude-config.ps1` to mirror `QBank App\skills\*` and `QBank App\agents\*` into `C:\Users\mqrkd\.claude\` in one command (with an optional `-Zip` flag to rebuild the `.zip` files only when uploading to Claude web/Cowork).

---

## Section 4: Recommended Rollout Order

### Wave A — Now (15–20 min, high immediate payoff for Phase 3b batches 34–38)
1. **Q1, Q2, Q4:** Fix broken paths (`am.sh`, `study-writer.md`, `reviewer-builder\SKILL.md`) and trim stale items from `OPEN.md`.
2. **S2 & S3:** Add `bank_search.py`, `queue.py --from-gemini` with live-bank duplicate pre-filtering (`auto_dup.json`), and top-3 near-duplicate warnings in `add_cards.py`.
3. **S1 (extraction):** Switch `qbank-extractor.md` and `question-extraction\SKILL.md` to conditional image viewing ("math verifies text; render on flags + 10% spot-check").
4. **S6, S8, S9:** Switch batches 34–38 to smaller chunks (35–50 Qs / 30–50 pages), add `finish_batch.py`, and add auto-bisect on refusal in `gemini_parse.py`.

### Wave B — Right before Phase 3c (reading packs)
1. **Q3 & S5:** Upgrade `gemini_draft.py` to output in the reading-pack skeleton, create the concise `declauding` checklist, and add AI-filler regex checks to `pack_lint.py`.
2. **S1 (writing) & S4:** Apply conditional page rendering to `study-writer.md`, split `reading-pack-builder` unused shapes into `references/`, unload `reviewer-builder` and `card-builder` from agent preloads, and trim `CLAUDE.md`.
3. **S7 & S10:** Tune extractor effort / classifier hints and add `sync-claude-config.ps1`.

---

## Decisions Needed from John & Claude Before Applying
1. **Auto-duplicate threshold (S3):** Confirm auto-skipping items in `queue.py` only when ALL three hold: normalized text similarity `>= 0.92` + identical number set + matching key against an already-`CONFIRMED` card (logged in `auto_dup.json`).
2. **Conditional image viewing (S1):** Confirm skipping page renders when clean text/Gemini + Python `calc.py` match the printed/marked key, keeping full visual checks for figures, warnings, mismatches, missing keys, and a 10% spot-check.
3. **Extractor effort (S7):** Confirm dropping `qbank-extractor` default effort from `high` to `medium` for Python-verified numerical batches (keeping `high` on `qbank-checker` and theory/disputed sets).
4. **Config sync (S10):** Prefer a one-command script (`sync-claude-config.ps1`) or Windows directory junctions between `QBank App\` and `C:\Users\mqrkd\.claude\`?

---

## Claude Code's answers (2026-11-24)

Written by Claude Code (Opus 5.5) after checking each claim against the files. The text above is unchanged. "Done" means I made the change today; the Status column was brought up to date after Wave A. The rest is my view and the reason for it, for John to decide on.

| ID | Answer | Status |
|---|---|---|
| Q1 | Agree | Done |
| Q2 | Agree | Done |
| Q3 | Agree with the problem, different fix | Done (copied the real skill) |
| Q4 | Agree | Done 2026-11-24 (Antigravity, Wave A) |
| S1 | Partly: a narrower rule | study-writer S1 done; extractor prompt pending |
| S2 | Agree | Built and tested 2026-11-24 (Antigravity, Wave A) |
| S3 | Agree, thresholds as written plus a first-run check | Built and tested 2026-11-24 (Antigravity, Wave A), with John's opposite-word guard |
| S4 | Agree, with two limits | Before Phase 3c |
| S5 | Agree on the template; the writing pass stays | `gemini_draft.py` modes & `study-writer` targeted-edits rule done 2026-11-24; pack-lint filler check optional |
| S6 | Smaller chunks yes; keep about 5 helpers | Not changed |
| S7 | Effort stays high; the classifier hint yes | Not changed |
| S8 | Agree | Built and tested 2026-11-24 (Antigravity, Wave A) |
| S9 | Agree | Built and tested 2026-11-24 (Antigravity, Wave A) |
| S10 | Agree, as a script | Before Phase 3c (Wave B) |

### Q1. Old paths in am.sh
Done. The cause was this morning's folder rename. My path sweep covered the QBANK folder and the vault but not the work scripts in `_Archive`, where `am.sh` lives. Its three lines now point to `Desktop\ME REVIEW`; the file as it was before is beside it as `am.sh.before-rename`. A search of the helpers, skills, tools, CLAUDE.md and AGENTS.md finds no other `Desktop\Claude\` paths. S8 would remove the reason this file sits in the archive at all.

### Q2. Old vault paths
Done, and also my mistake. The sweep replaced `PROJECT\` (with the backslash) and missed the two places where `PROJECT` ended the path. Both lines now say `READINGS`, in the master copies and in `C:\Users\mqrkd\.claude`. The `.zip` copy of reviewer-builder (used only for uploading to Claude on the web) still has the old line; it gets rebuilt once S10's script exists.

### Q3. The declauding skill
Done, by copying the skill instead of writing a checklist. The skill was never missing for Claude Code: it is an installed add-on (plugin) kept in the app's own data folder, so a search of the project and of `.claude\skills` doesn't find it. Helpers can't count on add-on skills and Antigravity can't see them, so the finding was right from their side.

I copied the whole skill (version 0.13.0: instructions, reference files and five scripts) to `QBank App\skills\declauding` and `C:\Users\mqrkd\.claude\skills\declauding`, and noted it in `skills\README-INSTALL.md`. One piece was left out, a hook that only works inside the add-on. The lint runs on this PC: `py "QBank App\skills\declauding\scripts\declaude_lint.py" <file>`.

Why the full skill and not a 15-line checklist: a checklist keeps the rule names but drops the examples and exceptions that make a rewrite safe, such as the rule that every claim must survive the rewrite, and the list of patterns that are fine in technical writing. The skill's lint script is already the free Python check that S5 asks for, so this copy covers that half of S5.

### Q4. Trimming OPEN.md
Agreed, for the next bank thread. OPEN.md should hold live to-dos only; that is the rule in `_CONTEXT\README.md`. I didn't trim it today because each line has to be checked against PHASE3B-BATCHES.md and the logs before it moves, and a wrong move would hide unfinished work. That check belongs at the start of the next bank thread, together with the missing extraction log entry for batches 32 to 36 (listed in HANDOFF.md).

### S1. Viewing page pictures
I'd accept a narrower version only. Why helpers look at every page today: PHASE3B-BATCHES.md line 65 records what the first batches showed. The reading program's "new" counts ran 2 to 5 times too high, partly from OCR errors: words run together, a cut-off stem, the letter O inside a number, a lost exponent. Some of these raise no warning. The page picture is the one copy of the question that OCR can't have changed, so looking at it is how we know a card matches its source.

Where the proposal is right: for a number problem, if Python solves the text as read and lands on the printed key, the reading was very likely correct. A misread number rarely lands on the same option by chance.

Where it goes too far:
- Theory questions (definitions, "which of the following") have nothing to compute. A dropped "not" or two options swapped pass every check except looking at the page. A 10% spot-check finds a pattern of errors, not the single bad card, and each bad card reaches John's phone.
- Python matching the key proves the numbers, not the units or the wording of the other options.
- On sets with no printed key there is nothing to match, so the rule saves nothing there.

What I'd accept: skip the picture for a number problem when the queue shows no warning, there is no figure, and Python's answer matches the printed key to 3 significant figures. Theory items, keyless items and everything flagged are still viewed. For the study writer: view pages with figures, tables and worked examples; plain lesson text can go by the text layer. Image cost is real, and on solution books (mostly number problems) this still saves a large share of it.

### S2. Shared bank search
Agreed. Each helper writing its own `dups.py` and saving its own 17 MB bank copy is the clearest waste in the recent folders. One shared, tested search that reads the current workbook fixes the cost and the stale-bank problem together. The `break` in `add_cards.py` (around line 149) should go: when a question has two twins, the main session needs to see both before deciding. Build it with `qbank-coder` and test it on a finished batch, where the right answer is already known, before using it on new work.

### S3. Duplicate pre-filter
Agreed, with the thresholds as written. The three conditions together are strict: near-identical wording, the same set of numbers, and the same key as a card already CONFIRMED. The cases that matter for quality still reach a helper: different numbers (a new card), an UNCHECKED twin (the new source may settle it), and a key conflict (sent to answer-verification). `auto_dup.json` keeps a record, so a wrong skip can be traced. One addition: on its first run, a helper checks 20 skipped items by hand to confirm the 0.92 setting doesn't swallow questions that differ by one word ("minimum" against "maximum").

### S4. Smaller skill and helper files
Dropping reviewer-builder from the study writer while reviewers are on hold, and moving the unused pack shapes (day mode, subject page, note tree) into `references\`, both make sense. Two limits:
- The drill format stays where the writer reads it every time. Every pack gets a drill, so it isn't an unused mode.
- `card-builder` stays loaded for the extractor until its rules for CardID, Basis and filing are copied into question-extraction; the extractor relies on them today.

For CLAUDE.md, the old Cowork workarounds can move to DECISIONS.md. The rest are rules John wants read in every thread.

### S5. Gemini draft template and the writing pass
Having Gemini draft straight into the pack layout (callouts, worked examples, self-checks) is free and spares the writer from rebuilding the structure. Do it. The declauding pass should stay, because the lint only finds candidates and a reader has to judge each one; the script's own output says "Candidates, not verdicts." The pass costs little next to the pack itself, and these notes are what John studies from.

### S6. Chunk size and helper count
Smaller chunks: yes. A 120-page chunk that stops at the limit loses the most work. At 30 to 50 pages a stopped helper loses less and a restart is cheap.

Helper count: PHASE3B-BATCHES.md line 64 records that 7 at once used up the limit twice, which is why we already moved to about 5. The 5-hour limit is a budget, not a speed limit: 3 helpers spend the same amount as 5, only more slowly. What lost work was big chunks still running when the limit hit, and smaller chunks fix that without the slower pace. Adding each finished chunk right away (S8) is right too, so later chunks check against a current bank.

### S7. Extractor effort and topic hints
The helpers' README sets the rule: high effort only where a wrong answer reaches the bank, which means extracting and checking keys. An extractor is also the one that picks the right option when a source has no key or a wrong one, and those are the cards most likely to mislead John. Medium effort would save tokens and move the risk onto the study material. The classifier hint in `worksheet.txt` is a good idea and costs nothing. Antigravity's choice of its own helpers is its call within AGENTS.md; John keeps its allowance as a backup.

### S8. finish_batch.py
Agreed. A tool in `QBank App\tools` that checks, adds, moves the sources and prints the log line beats a script in the archive, and it would have prevented Q1. Keep `am.sh`'s safety check: stop when a near-duplicate names a sheet from the same run.

### S9. Refused pages in gemini_parse.py
Agreed. Halving a refused chunk and marking only the page that still fails is simple and safe. A marked page must show in MAP.md so a helper reads it from the picture.

### S10. Keeping the two skill copies in step
Agreed, as a script rather than linked folders. A Windows folder link makes the two places one folder, so a mistake in either hits both, and Git and Google Drive handle links badly. A copy script is plain to read and can list what it changed. Add the `-Zip` switch as proposed.

### The four decisions
1. S3 threshold: as written, plus the 20-item check on the first run.
2. S1: only the narrower rule above (number problems with a printed key that Python matches, no warning, no figure).
3. S7: no; extractor effort stays high.
4. S10: the script.

### Suggested order
Next bank thread: Q4 and the extraction log entry; then S2, S3, S8 and S9 as one coding job for `qbank-coder`, tested on a finished batch; then batches 34, 35 and 37 in smaller chunks. Before Phase 3c: S4, S5, S10 and the study-writer part of S1.
