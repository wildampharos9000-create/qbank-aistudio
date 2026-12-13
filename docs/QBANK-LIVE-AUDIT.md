# Live Audit of `wildampharos9000-create/qbank` (Read-Only Snapshot: 2026-12-09)

This document records the live structure, recent changes, rules, and concrete differences found during a strictly read-only inspection of `wildampharos9000-create/qbank` (`main` branch, latest commit `d0e0610` on `2026-12-09T10:47Z`, published app manifest `20261208-190040`).

---

## 1. Repository Structure & File Counts

### Root layout (`main`)
- `TOPIC OUTLINE.md` — 4-level card taxonomy (`Board Group` via `> Group:` › `Subject` › `Topic` › `Subtopic` › `Sub-subtopic`), 42 board-exam subjects across 8 undergrad semesters (`18 MESL`, `12 PIPE`, `12 MDSP`).
- `TOPIC WEB.md` — Planned topics with `needs:` prerequisites (currently 0 planned left; all 210 topics have written reading packs).
- `bank/` — 40 files (`39` subject JSON files, one card per line, ~24,537 cards total + `README.md`).
- `notes/` — 2,632 files total:
  - **291** active `.md` files (root pages: `Home.md`, `How To Use This Vault.md`, `ME BOARDS - Master Topic Index.md`, `Scratchpad.md`, **`Topic Web Roadmap.md`**; 4 group folders: `Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)`, `Power and Industrial Plant Engineering (PIPE)`, `Machine Design, Materials and Shop Practice (MDSP)`, `Other Subjects`; flat course folders with `<Course> Overview.md` + plain-title `<Title>.md` reading packs).
  - **40** archived `.md` files inside `_Archive/` (must be skipped!).
  - **1** `Excalidraw/` `.md` file (drawing scratch file, not a reading pack).
  - **2,190** diagram images (`Images/` folders across courses — PNG/JPG/WebP).
- `QBank App/`:
  - `topic-web/`:
    - **`order.json`** — Authoritative Topic Web reading order (`210` written pack titles sorted by `(level, group, course, num, title)`).
    - **`renames.json`** — `194` rename mappings (`{old, new, course, date}`) from the 2026-12-06 drop of `M`/`P`/`D` ladder codes so bookmarks, done marks, and recents survive renames.
  - `study/` (133 files across 5 courses + `_Archive/`):
    - **51** active `.drill.json` lesson drills (`Computer Fundamentals and Programming`, `Industrial Plant Engineering`, `Machine Design 1`, `Machine Design 2`, `Power Plant Engineering`).
    - **11** `* - Reviewer.md` exam-focused reviewer notes (`type: reviewer`, linked to a `drill:` ID, currently in `Machine Design 1` and `Power Plant Engineering`).
    - `* - Drill.md` (`type: drill-set`) — PC-only Markdown copies of `.drill.json` (intentionally skipped on phones).
    - `_Archive/` — 4 retired `.drill.json` + 1 `.md` (must be skipped!).
  - `drillbank/` — **18** topic drill bank JSON files (`md1-*`, `ppe-*`, `units-*`).
  - `web/`, `tools/`, `skills/`, `agents/`, `android-src/` — Web-wrapped app & PC scripts.
- `app/`:
  - `manifest.json` (`2,266` files in `app/www/`: **2,182** diagram attachments, **40** bank JSONs, **39** web UI/CSS/JS/KaTeX font files, **5** data JSONs).
- `_CONTEXT/`:
  - `HANDOFF.md`, `STATE.md`, `DECISIONS.md`, `CONTENT-TYPES.md`, `ROADMAP-ENGINEERING-MATH.md`, `WRITING-LADDER.md` (superseded by Topic Web), `PC-PENDING/`, `cloud-results/`, `logs/`.
- `sync/` — Written by the phone (`phone-edits.json`, `phone-progress.json`).

---

## 2. Major Structural & Direction Changes in `qbank` (Dec 6–9, 2026)

1. **Topic Web replaced `M`/`P`/`D` ladder codes & semester writing order (2026-12-06):**
   - All 210 reading packs and 42 Course Overviews were renamed to plain titles (`<Title>.md` and `<Course> Overview.md`, no `M1B.1` / `P2A.3` prefixes).
   - Every pack declares cross-subject prerequisites in YAML frontmatter `needs:` (e.g. `needs: ["[[Limits and Continuity]]"]` or `needs: []`).
   - `QBank App/tools/topic_web.py` computes the universal 21-level prerequisite graph across **all courses** (currently **210/210 topics placed across 21 levels, 0 planned, 0 unplaced, 0 missing needs, 0 loops**), writing:
     - `notes/Topic Web Roadmap.md` (human-readable level-by-level roadmap table).
     - `QBank App/topic-web/order.json` (authoritative global pack reading order).
     - `QBank App/topic-web/renames.json` (194 old-to-new pack renames).
   - Duplicate MESL folders were merged (`Advanced Engineering Mathematics` -> `Advanced Mathematics for ME`; `ME Laws, Contracts, and Ethics` -> `ME Laws, Ethics, Codes and Standards`).
2. **Flat course folders & `QBank App/study/` split:**
   - Vault (`notes/`) holds only reading material (`<Course> Overview.md`, reading packs, `Images/`). Folders starting with `_` (like `_Archive/`) are excluded.
   - Reviewers (`type: reviewer`, `* - Reviewer.md`) and lesson drills (`*.drill.json`) live in `QBank App/study/<course>/`, never in `notes/`.
   - Day/Night packs (`\b(Day|Night)\b` in filename) and `type: drill-set` Markdown copies are excluded from phone apps.
3. **Axler + Physical-First reading pack standard & Under-3-Minute Solving Guides:**
   - 52 new Gemini packs + 39 priority retrofits (`MD1`, `MD2`, `PPE`, `IPE`) are live, all with `## Board-Exam Solving Guide (Under 3 Minutes)`, `> [!tip] Quick fact` callouts, and companion `.drill.json` files.
   - Known minor upstream note: 5 MD1 packs and 2 PPE packs have a few `.webp` links where `Images/` holds `.png` (so diagram lookup benefits from matching by filename stem if exact extension misses!).

---

## 3. Exact Gaps Found Between Live `qbank` and Native Android App (`qbank-aistudio`)

These are the specific places where our native Android app can now be brought 100% up to date with `qbank`'s new structure:

1. **Skip `_`-prefixed folders & `Excalidraw/` when pulling from `qbank`:**
   - Currently `QBankRepoSyncEngine` skips only `.`-prefixed hidden folders, so it pulls **40 archived notes** in `notes/_Archive/`, **4 archived drills** in `QBank App/study/_Archive/`, and `notes/Excalidraw/`. It should skip any path segment starting with `_` (matching `build-data.js` and `topic_web.py`), skip `Excalidraw/`, and skip Day/Night packs.
2. **Pull & honor `QBank App/topic-web/order.json` and `QBank App/topic-web/renames.json`:**
   - Currently the app only computes a **per-course** local topological order from `needs:` (ignoring cross-course Topic Web levels!). Pulling `QBank App/topic-web/order.json` gives the **exact 21-level cross-course Topic Web order** (and we can even compute full cross-course levels on-device as fallback if `order.json` is absent!).
   - Pulling `QBank App/topic-web/renames.json` lets the app migrate saved reading progress/bookmarks/done marks when a pack is renamed from `M1B.1 Limits and Continuity` to `Limits and Continuity`.
   - We can also surface the **Topic Web Roadmap / Prerequisite Levels** (e.g., showing each pack's Topic Web level, `needs:` prerequisites, and a Topic Web study order view in Review / Library).
3. **Pull exam-focused Reviewers (`QBank App/study/**/* - Reviewer.md`):**
   - Currently our app pulls `*.drill.json` from `QBank App/study/`, but skips the **11 `* - Reviewer.md` notes** (`type: reviewer`, each linked to its companion `drill:` ID) in `Machine Design 1` and `Power Plant Engineering`.
4. **Diagram stem fallback (`.webp` ↔ `.png`/`.jpg`):**
   - Because some retrofitted MD1/PPE packs reference `.webp` while `notes/.../Images/` has `.png`, `FigureRepository` + `figures_index.json` can fall back to matching by filename stem when the exact extension isn't found, eliminating broken diagram placeholders!
5. **Diff check result:**
   - All core web/tool files in `qbank-slim/` (`TOPIC OUTLINE.md`, `TOPIC WEB.md`, `build-data.js`, `publish.js`, `topic_web.py`, `views.js`, `cards.js`, `drill.js`, `store.js`, `HANDOFF.md`, `DECISIONS.md`) are already current as of 2026-12-08/09 — only the live `notes/`, `QBank App/study/`, `QBank App/drillbank/`, `QBank App/topic-web/`, and `app/manifest.json` data were absent from `qbank-slim/`.
