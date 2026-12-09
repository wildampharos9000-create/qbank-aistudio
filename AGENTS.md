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
