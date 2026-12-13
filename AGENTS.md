# Read this before every change

This is a short brief for any coding agent (Google AI Studio included). Read it in full before you start a phase. Then read only the files the phase names.

## The app
- QBank is an offline review app for the Philippine Mechanical Engineering board exam. It is used by one person, the owner, who is a reviewee and not a developer.
- It is a native Android app in Kotlin with Jetpack Compose and Material 3, plus Room and DataStore. It is already in daily use: you are extending it, not starting over.
- Study progress lives in the Room database on the phone. Never risk it.

## What each tab is for (owner's rule, don't move features against it)
| Tab | For |
|---|---|
| Today | Daily summary and shortcuts. |
| Cards | Question cards, memorization and spaced repetition: the card list, filter and search, plus card sets, quick decks, Browse by subject and the set editor. |
| Review | Lessons in order. Now that means reading packs (Continue, done marks). In semester it will also hold class lectures. No card features. |
| Drill | Math and problem solving with fresh numbers. |
| Library | Free reading of every note and pack. |

## How cards are filed
Cards are filed in five levels: **Board group** (MESL, PIPE, MDSP) › **Subject** › **Topic** › **Subtopic** › **Sub-subtopic**.
- In the UI, say "Subject", never "subject area" or "area". The card JSON field is `subjectArea`.
- The board group is the card's `group` field. Never use `sourceGroup` for filtering.
- The order of everything comes from `app/src/main/assets/topic_outline.md`.
- One filing tree serves the filter, Browse by subject and the set editor. Fix 1 of `docs/CORRECTIONS-1.md` adds it as `domain/Taxonomy.kt`. Don't write a second one.

## Where things are
| Area | Files |
|---|---|
| One view model for the whole app, plus UI state and overlays | `viewmodel/QBankViewModel.kt`, `viewmodel/QBankUiState.kt` |
| Tabs and overlay routing | `ui/QBankApp.kt` |
| Screens | `ui/screens/` (Cards, Review, Drill, Library and reader, set editor, topic browser) |
| Shared UI, theme | `ui/components/`, `ui/theme/` (palettes already ported from the original) |
| Logic without UI (unit-tested) | `domain/`: search language `CardQuery`, sets `ReviewSetEngine`, SRS, drills |
| Database and settings | `data/local/` (Room entities and migrations, DataStore) |
| Bundled content (generated, don't edit) | `app/src/main/assets/` (`bank/`, `notes/`, `drills/`, `topic_outline.md`) |
| The original web app (look and behaviour reference, read only) | `qbank-slim/QBank App/web/` (`css/reskin.css`, `js/views.js`, `js/cards.js`) |

All paths are under `app/src/main/java/com/example/` unless they start with `app/` or `qbank-slim/`. Everything you need is in this repository.

## Where the work stands (update this line when you finish a phase)
- Done: Phases 1 to 4 of [docs/BRIDGE-PLAN.md](docs/BRIDGE-PLAN.md), the board-group data fix, [docs/CORRECTIONS-1.md](docs/CORRECTIONS-1.md) Fix 1 to Fix 5, and Phases 5, 6, 7 (7a–7g), 8, 9, and 10 (10a, 10b, 10c, 10d) of [docs/PHASE-GUIDE.md](docs/PHASE-GUIDE.md).
- Content merge of 2026-12-09: bank, drills, topic outline and all 210 reading packs refreshed from `qbank` with `tools/sync_from_qbank.py` (packs now found by front matter, ordered by `needs:`, stale files pruned); `qbank-slim/` refreshed to match.
- Direct GitHub read-only sync (2026-12-09): app can now pull cards, notes/packs, drills, topic outline, and reading-pack diagrams directly (read-only) from the live `qbank` repo (with on-device indexing/regrouping resilient to folder reorganizations, plus backwards support for `app/src/main/assets/`), unified GitHub Content & Diagrams settings, and a dev-mode upload safety lock (OFF by default and blocking pushes to `qbank`).
- Offline KaTeX reader + live `qbank` Topic Web sync upgrade (2026-12-09): bundled offline KaTeX 0.16.11 (`assets/katex/`) for full reading-pack & drill equation rendering, nested/foldable Obsidian callouts, footnotes, tables, numbered lists, and native tap-to-zoom figures; updated direct `qbank` sync to skip `_Archive/`/`Excalidraw/`/Day-Night/`* - Drill.md`, pull and honor `QBank App/topic-web/{order,renames}.json` (including automatic progress migration across renamed packs), pull exam-focused `* - Reviewer.md` notes into Review & Library, and resolve `.webp`↔`.png` diagram mismatches by filename stem.
- UI de-clutter, Topic-Web Library, KaTeX hazard fix, visual Drill math editor & Gemini Lecture Drill Studio (2026-12-10): refined typography hierarchy, hoisted persistent per-tab scroll positions across tab switches/overlays, removed duplicate Today mode selector & verbose hero banners, clarified `Card review progress`, moved Library Saved Sections to a top-right star icon, replaced Year/`Other` accordions with connected Subject Topic-Web paths excluding Obsidian `Course Overview` files, fixed KaTeX `25\,^\circ\text{C}` / bare `%` errors, narrowed Review to Exam Reviewers & Class Lectures, made Card Sets the default Cards tab with `Browse all cards` overlay, upgraded Drill input to stacked/nested visual fractions with tap-anywhere cursor placement and `2nd`-shift scientific keypad, and added Firebase AI Logic Gemini Lecture Drill modification, multi-file upload, version history with 3-branch source toggles, and editable-title Custom Lecture Drills (Room v5 with real `MIGRATION_4_5`).
- Library Visual Topic Web Roadmap & legacy ROADMAP.md cleanup (2026-12-10): excluded legacy `<GROUP> ROADMAP.md` and `Topic Web Roadmap.md` files from Library Subject cards, enriched notes on load/sync with cross-course Topic Web levels (`needs:`) and `QBank App/topic-web/order.json` ranks, pinned an interactive board-group Topic Web Roadmap summary card (with horizontal level mini-map and "Up next" shortcut) at the top of Library, and added a full visual level-by-level Topic Web Roadmap view with filter chips, clickable cross-group prerequisite badges, and optional raw Markdown access.
- Unified Anki-style card experience, real-time inline tag editing & concise UI copy (2026-12-10): redesigned `StudySessionScreen` and `QuestionDetailScreen` to match the real web app's single-card layout with top flag stripe, blue New / red Relearn / green Review counters, `Again` re-queueing (+5 cards), full session Undo (reversing SRS/attempt log/queue) & Undo-reveal, hidden choices with collapsible `Options as printed` on problem cards, floating bottom-right Google lookup button, and live inline tag pills (`Card type`, `Subject`, `Topic`, `Subtopic`, `Sub-subtopic`) with instant-save pickers (`Outline` / `A–Z` / `Most cards` sort, inline `+ Add`, `Edit names` global rename & two-tap armed global delete across all cards, and live set-session pruning); tightened verbose copy and bloated rows across Cards, Card Sets, Today, Review, and card action sheets.
- Topic Web sync alignment, cut-bar layout fix & Refrigeration Systems cleanup (2026-12-10): synced with `qbank` main's updated Topic Web (`MESL/PIPE/MDSP Topic Web.md` + `Topic Web Roadmap.md` with 210 written, 79 planned, and 87 optional topics), classifying `<GROUP> Topic Web.md` as roadmap and surfacing planned/optional topics under a `Planned` filter without inflating written pack counts; excluded Obsidian `Reference/` book-scratch folders (such as the 21 `Sta Maria Book` / `Stoecker Book` notes cluttering Refrigeration Systems) both at Library filter time and during GitHub sync/indexing; replaced `IntrinsicSize.Min` + `Box(fillMaxHeight)` spines in `TopicWebLevelTierSection` and `TopicWebPathRow` with `Modifier.drawBehind` directly on the outer `Row` and zero inter-tier `LazyColumn` gap so level connecting bars never cut off abruptly.
- App-wide copy verbosity reduction (2026-12-10): tightened verbose headers, subtitles, empty states, dialogs, action sheet rows, setup/tour popups, settings copy, and snackbar toasts across all tabs, editors, browsers, and overlays without removing or hiding any feature, button, or setting.
- 360° Study Loop, Subject Wiki Reference sync, KaTeX polish & collapsible Drill stems (2026-12-10): extended read-only `qbank` sync to pull the 42 Subject Wiki articles (`QBank App/wiki/_articles/*.md`) and `*.map.json` topic maps plus pre-compressed `.webp` attachments from `app/manifest.json` (ranked ahead of `.png`); surfaced each subject's encyclopedia via a `Reference` chip inside Library subject cards (without inflating Topic Web pack counts) and added wiki articles as a `ReadMore` fallback; built `StudyLoopResolver` + a frosted Reader Study Loop bar (`Cards (N)`, `Drill`, `Formulas (N)` with an offline KaTeX Formula Sheet drawer), 1-tap `Drill` pills on Review tab Exam Reviewers, and `Read pack` links on revealed `StudySessionScreen` and `QuestionDetailScreen` cards; added offline KaTeX `beautifyTex` + `fitWideMath` auto-scaling and collapsible long Drill problem stems (>160 chars).
- Updated Topic Web planned/optional topics in Library & Roadmap (2026-12-10): merged unwritten `Planned` and `Optional` Topic Web entries into each Library Subject card's connected path (ordered by level and `needs:`) and surfaced subjects with 0 written packs (planned-only or Subject Wiki Reference-only) without inflating written pack counts or progress bars; updated the Topic Web Roadmap `All` view to show written + planned/optional topics together with interactive tap-to-inspect `PlannedTopicBottomSheet` (clickable written prerequisites, `Open Reference` jump into Subject Wiki, and `Cards (N)` study launcher); added resilient `QBank App/topic-web/*.json` sync and fallback parsing.
- Live `qbank` audit remediation — canonical subjects, masterbank edit split, Confirmed filter & modularization (2026-12-13): added `SubjectAliases` to eliminate the 4 duplicate Library subject pairs, surface `Numerical Methods` under `MESL`, and link `Differential Equations` to `Numerical Methods` Reference fallback with automatic local index schema rebuild (`v3`); upgraded Room to v6 (`MIGRATION_5_6`) with `tag_changes` persistence and split permanent Masterbank Edits (`qbank-masterbank-edits/1` with `edits` + `tagChanges`) from personal Card Study State (`qbank-study-state/1` with suspensions/SRS/progress) in Settings while preserving legacy sync import/export and the read-only `qbank` upload safety lock; added 1-tap `Confirmed only` filter on Today, Cards, and Set Editor, fixed `Problem`/`Direct` cards with leftover choices + `Clear choices`/`Answer text` in the card editor, skipped `* - Formula Drill Set.md` during sync, preserved drill `"neg": true` sign highlighting on `ScientificKeypad`, and extracted `CardEditorSheet.kt`, `LibraryTopicWebComponents.kt`, `DrillSyncNormalizer.kt`, and `SyncRepositoryDelegate.kt`.
- Daily-driver `qbank` repo & PC tool parity fixes (2026-12-13): unblocked live `qbank` uploads when the user explicitly toggles `Allow uploads` ON (still OFF by default) and pre-filled default content/upload repo settings to `wildampharos9000-create/qbank`; updated `CardTypeOption` stored values to `"Problem solving"` and `"Direct answer"` (while still reading legacy `"Problem"`/`"Direct"`) and added an optional `"Not set"` (`""`) choice in `CardEditorBottomSheet`; added collapsible `Verification & source` workbook fields (`status` strictly normalized to `CONFIRMED`/`UNCHECKED`/`UNKNOWN`, `basis`, `correction`, `flag` as "Problem note", and `source`) to `CardEditorBottomSheet` with case-insensitive status filtering across the app; extended `qbank-study-state/1` export and non-destructive import to include `attempts`, `reviewSets`, `drillProgress`, `packsDone`, and `notesPos` with full backwards compatibility; aligned `docs/QBANK-LIVE-AUDIT.md` section 2 item 1 with `SubjectAliases.kt`.
- **Next: All planned phases in [docs/BRIDGE-PLAN.md](docs/BRIDGE-PLAN.md) and [docs/PHASE-GUIDE.md](docs/PHASE-GUIDE.md) are complete.**

## How to do a phase
1. Read this file, then the phase in `docs/PHASE-GUIDE.md` (for Phases 5 to 10, including its "Lessons so far" list) or the fix in `docs/CORRECTIONS-1.md`, then the files it names. Check how the feature works now before you change it.
2. Before writing code, say in a few lines what you will change and in which files.
3. Do only that phase. **Never remove or hide a feature, button or setting.** If something seems to need that, stop and ask.
4. Rules that always apply:
   - A Room change needs a version bump and a real `Migration`. Never use `fallbackToDestructiveMigration`.
   - Don't touch signing configs, keystores, `.env` files, or anything named `*token*` or `*key*`.
   - Don't hand-edit `assets/`.
   - Keep the app offline.
5. Run `./gradlew testDebugUnitTest assembleDebug`, and add a unit test for any new logic.
6. Finish with a short summary: what changed, which files changed, and what to check on the phone. Then update the "Where the work stands" lines above.
