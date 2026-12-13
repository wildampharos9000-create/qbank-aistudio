# Live Audit of `wildampharos9000-create/qbank` (Read-Only Snapshot: 2026-12-12)

This document records the live structure, verified discrepancies, and completed remediations from a strictly read-only inspection of `wildampharos9000-create/qbank` (`main` branch, commit `51dde40` on `2026-12-12`) against `qbank-aistudio`.

---

## 1. Repository Structure & Live Counts (2026-12-12)

- `TOPIC OUTLINE.md` — 4-level card taxonomy (`Board Group` › `Subject` › `Topic` › `Subtopic` › `Sub-subtopic`), 42 board-exam subjects across MESL, PIPE, and MDSP.
- `bank/` — 39 subject JSON files (~24,537 cards total, one card per line).
- `notes/` — 210 written reading packs, `<Course> Overview.md` files, `Topic Web Roadmap.md`, `<GROUP> Topic Web.md`, diagram `Images/` folders, plus `_Archive/`, `Excalidraw/`, and `Reference/` (all skipped on mobile).
- `QBank App/topic-web/` — `order.json` & `renames.json`, covering **376** total Topic Web topics (`210` written, `79` planned, `87` optional).
- `QBank App/wiki/` — **42** Subject Wiki articles (`_articles/*.md`) and companion `*.map.json` topic maps. Note: `Differential Equations` has no separate wiki article in `qbank`; its encyclopedia material lives in `Numerical Methods.md` (`MESL`).
- `QBank App/study/` — **52** active `.drill.json` lesson drills, `* - Reviewer.md` exam reviewers, plus PC-only `* - Drill.md` and `* - Formula Drill Set.md` (`type: drill-set`, skipped on mobile).
- `QBank App/drillbank/` — **18** topic drill bank JSON files (including `"neg": true` sign flags on signed answers).
- `sync/` — Phone sync handoff files for PC tools (`apply_card_edits.py` -> `MASTER Question Bank.xlsx`).

---

## 2. Remediations Completed in `qbank-aistudio` (2026-12-13)

1. **Canonical Subject Aliasing & Zero-Duplicate Library (`domain/SubjectAliases.kt`):**
   - Unified the 4 confirmed subject naming pairs (`Computer Fundamentals & Programming` → `Computer Fundamentals and Programming`, `Engineering Mechanics (Statics & Dynamics)` → `Engineering Mechanics`, `ME Laws, Ethics, Codes & Standards` → `ME Laws, Ethics, Codes and Standards`, `Air Conditioning and Ventilation` → `Air Conditioning and Ventilation Systems`) across Library grouping, Topic Web Roadmap, Study Loop, ReadMore, and GitHub sync indexing — keeping `Renewable Energy and Energy Management` distinct.
   - Surfaced standalone `MESL` wiki subjects (`Numerical Methods`) under `MESL` and wired `Differential Equations` → `Numerical Methods` as a Subject Wiki `Reference` fallback whenever no direct `Differential Equations.md` article exists.
   - Added `.index_schema_version` (`INDEX_SCHEMA_VERSION = 3`) so downloaded native indexes auto-rebuild on launch/sync even when GitHub SHAs are unchanged.
2. **Masterbank Edits vs. Card Study State Split (Room v6 + `MIGRATION_5_6`):**
   - Added persistent `tag_changes` table (`TagChangeEntity`) recording global tag/topic renames and deletes alongside per-card `card_edits`.
   - Split sync exports into **`qbank-masterbank-edits/1`** (`edits` + `tagChanges`, ready for PC `MASTER Question Bank.xlsx` via `apply_card_edits.py` without personal suspensions) and **`qbank-study-state/1`** (`srs` including `suspended`, `flag`, `buriedUntil`, plus `attempts`, `bookmarks`, `reviewSets`, `drillProgress`, `packsDone`, `notesPos`), while keeping backwards compatibility with legacy `qbank-phone-edits/1` and `qbank-phone-progress/1`.
   - Kept the read-only `qbank` upload safety lock ON by default and blocking pushes to `wildampharos9000-create/qbank`.
3. **1-Tap `Confirmed only` Filter, Card Editor Polish & Drill Hygiene:**
   - Added `QuestionCard.isConfirmed`, persistent `AppSettings.confirmedOnlyStudy`, and 1-tap `Confirmed only` chips on Today, Cards, and Set Editor (`ANSWER QUALITY`).
   - Fixed `QuestionCard.isMcq` so switching a card with leftover choices A–D to `Problem solving` or `Direct answer` hides MCQ mode immediately, and added `Answer text (problem / direct)` + `Clear choices` to `CardEditorBottomSheet`.
   - Skipped `* - Formula Drill Set.md` during native `qbank` sync and preserved drill `"neg": true` end-to-end into `ScientificKeypad` (highlighting the `−` key on signed drills).
4. **Safe Modularization:**
   - Extracted `CardEditorSheet.kt`, `LibraryTopicWebComponents.kt`, `DrillSyncNormalizer.kt`, and `SyncRepositoryDelegate.kt` with zero behavior or API changes.
