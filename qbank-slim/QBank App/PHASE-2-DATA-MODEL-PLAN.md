# Phase 2 — Merged master workbook + dual-axis (taxonomy / source) filtering

Status: **SHIPPED 2026-07-23** (see "Phase 2 — SHIPPED" at the bottom). The design
below is what was built. Phase 1 (app UX polish + note write-back) shipped first —
see "Phase 1 — SHIPPED" further down.

## Decisions locked with John
- **One master workbook**, with the three originals kept **untouched as backups**.
- **Two filter axes**: *taxonomy* (where a question belongs) and *source* (where it
  physically came from). A question can be sourced from the MATH file yet belong to a
  PIPE subject area — both facts are kept.
- Answer "why" stays as a Google-search button for now (no generated explanations).
- Notes/edits flow app → patch file → `apply-edits.py` on the PC (already built).

## The core problem this solves
Card IDs are `GROUP|Sheet|No.` where GROUP is the *source workbook* (MATH/MD/PIPE).
Today the question view mashed that source group in front of the taxonomy path, so a
spring question living in the MD file but showing a stale "Probability & statistics"
breadcrumb read as if it "belonged to PIPE". Phase 1 already split the display into a
labelled **Taxonomy:** line and a **Source:** line. Phase 2 puts that split into the
data itself so both axes are real, filterable columns.

## Target column layout (master workbook)
One row per question. Proposed headers, left to right:

| Column | Axis | Notes |
|---|---|---|
| **CardID** | key | Frozen `GROUP\|Sheet\|No.` string. NEW — see "ID stability" below. |
| No. | key | Original number within its source sheet. |
| Question | content | |
| A / B / C / D | content | |
| Answer | content | |
| Answer text | content | |
| Type | content | |
| **Subject Area** | taxonomy | e.g. "Machine Elements" — the course/area. NEW column. |
| **Topic** | taxonomy | "Item" level (already exists). |
| **Subtopic** | taxonomy | "Subitem" level (already exists). |
| **Source Group** | source | MATH / MD / PIPE — the workbook it came from. NEW explicit column. |
| **Source File** | source | Original file name (currently folded into "Source"). |
| **Source Sheet** | source | The sheet it came from. |
| Orig Q# | source | |
| Flag | meta | Verification/audit breadcrumbs (demoted in the app in Phase 1). |
| MY NOTES | user | Target of the app's note write-back. |

Every taxonomy and source column is a single value per row, so Excel's dropdown
(Data → Filter) gives John the "filter by taxonomy OR by source" he asked for, and the
app reads the same columns for its two filter trees.

## ID stability (important)
Flattening three workbooks into one sheet would change the `Sheet` part of the ID and
**break all SRS progress**. Fix: add a **CardID** column holding the frozen
`GROUP|Sheet|No.` string, and change `parser.js` to key off CardID when present
(falling back to the old reconstruction). Then the physical layout can change freely —
one flat sheet, re-ordered rows, whatever — and progress/bookmarks/notes survive.
This also makes `apply-edits.py` match by CardID directly instead of by group+sheet+No.

## Build steps
1. **Backups**: copy MATH/MD/PIPE `Question Bank.xlsx` into `_References/` (or the
   existing archive) with a timestamp. Never edit the originals in place.
2. **Merge script** (`tools/build-master.py`, openpyxl): read the 3 workbooks, write
   `MASTER Question Bank.xlsx` — either one flat "Questions" sheet (recommended, needs
   CardID) or all sheets preserved. Fill Source Group/File/Sheet from provenance.
3. **Subject Area column**: derive each row's area from the topic→area mapping in
   `TOPIC OUTLINE.md` / `taxonomy.json`; write it into the new column. Rows whose topic
   maps to an area under a *different* group than their source group are exactly the
   "sourced X, belongs to Y" cases — flag a report of them for John to eyeball.
4. **parser.js**: add `subjectArea`, `sourceGroup`, `sourceFile`, `sourceSheet`, and
   `cardId` handling; keep it the single shared parser (Node pipeline + in-app import).
5. **build-data.js**: bundle from the master; taxonomy JSON gains the area as a first
   class field so the app can offer a Source tree and a Taxonomy tree side by side.
6. **App**: Browse already has outline + source trees — point the source tree at
   Source Group/File and the outline tree at Subject Area → Topic → Subtopic.
7. **Tests**: extend test-logic (CardID uniqueness, every row has a source + an area)
   and test-ui (both filter trees resolve). Run from a /tmp copy with node_modules.
8. **apply-edits.py**: switch matching to CardID.

## Risks / gotchas
- openpyxl preserves formatting; SheetJS (free) drops it — do all workbook writes in
  Python, as `apply-edits.py` already does.
- Writing into the ME FILES V2 mount via the Write/Edit tool truncates file tails —
  patch these files via bash/python + `node --check`, per project rule.
- The "belongs to PIPE"-style confusion is a *display + data* issue, not a mis-tag:
  card MD|MD Elements & MCQ|3 is correctly tagged "Springs"; the stale label lived in
  the Flag text. Re-tagging genuinely wrong rows is a separate `topic-tagging` pass.

---

## Phase 1 — SHIPPED 2026-07-23 (this session)
Front-end (`web/js/views.js`, `web/js/db.js`, `web/css/app.css`; android assets synced):
- Full-screen **green flash on correct / red on wrong**; flashcard-session MCQ cards
  are now **answerable** (tap a choice → flash → reveal) instead of flip-only.
- The **Flag** text is no longer shown as the answer's "reason" — it's a small
  collapsible **"Verification note"** at the bottom. Added a **"Search why this is the
  answer"** button that opens Google (system browser on device).
- **Bookmark** button on the session card (bookmark mid-review, not only from Browse).
- **Card filters** (MCQ/open/exclude/bookmarked/mistakes + caps) and **search history +
  last query/results** now persist across screen switches and restarts (kv store).
- Question view splits **Taxonomy:** (topic › subtopic) from **Source:** (group · sheet
  · file), killing the mashed-together crumb.
- Note field relabelled — it now **exports to the workbook's MY NOTES cell**.

Write-back (`tools/apply-edits.py`, `APPLY-EDITS.bat`):
- Settings → **"Export my notes for the spreadsheet"** writes `qbank-edits-<date>.json`
  (keyed by CardID) to Downloads.
- `apply-edits.py` merges that patch into the correct MY NOTES cells on the PC:
  **dry-run by default**, `--apply` to write, auto-backup to `_edit-backups/`,
  openpyxl so all other cells/formatting are untouched. Smoke-tested on a copy of the
  MD workbook.

---

## Phase 2 — SHIPPED 2026-07-23
- **Backups**: `MATH/MD/PIPE Question Bank.xlsx` copied byte-identical to
  `QBank App/backups/source-xlsx-<timestamp>/` before any work.
- **`MASTER Question Bank.xlsx`** (in ME FILES V2) built by `tools/build-master.py`
  (openpyxl): one flat **Questions** sheet, 8,563 rows, columns
  `CardID | No. | Question | A–D | Answer | Answer text | Type | Subject Area | Topic |
  Subtopic | Group | Sheet | Source | Orig Q# | Flag | MY NOTES`, with **AutoFilter**
  (dropdown filtering on every column) + frozen header. Subject Area derived from the
  outline topic→course map (first-match, mirrors store.js). `#VALUE!` stems dropped to
  match the app's 8,563.
- **CardID** = frozen `Group|Sheet|No.`; **parser.js** now reads CardID/Group/Sheet/
  Subject Area columns and prefers CardID for the id — so flattening did **not** change
  any id (verified: new vs old id set identical → SRS/bookmarks/notes intact).
- **build-data.js** now reads the master if present (else the 3 originals), fills any
  Subject Area gaps from the outline, and recomputes the sheet list. bank.json rebuilt:
  8,563 Qs, every one with a Subject Area.
- **App**: question crumb shows `Subject Area › Topic › Subtopic` (taxonomy) separate
  from the `Source:` line (group · sheet · file). Browse already had the two trees
  (outline = taxonomy, source = group→sheet), so both filter axes are live.
- **apply-edits.py**: master mode — matches by **CardID** and writes into the master
  (dry-run default, auto-backup, openpyxl-safe). Falls back to the 3-file mode if no
  master. Smoke-tested on a copy.
- Tests extended (Subject-Area coverage + dual-axis sanity) — logic + full UI green.
  Android assets synced.

**Operational note:** the master is now the source of truth. The 3 originals are frozen
backups — don't edit them. `build-master.py` is a one-time consolidation; re-running it
rebuilds from the frozen originals and would drop notes added later via the app →
`apply-edits.py`, so only re-run it for a from-scratch rebuild.