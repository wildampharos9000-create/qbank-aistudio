# QBank bridge plan: original web app → native Android app

This plan is written for Google AI Studio (or any coding agent) to carry out **one phase at a time** in this repository. Each phase is small, builds on the previous one, and ends with checks the owner can do on his phone.

- **Original app** = the HTML/JS phone app from the `qbank` repository. A read-only copy of its code lives here in `qbank-slim/QBank App/web/` (`js/views.js`, `js/cards.js`, `js/drill.js`, `js/store.js`, `css/reskin.css`, `css/app.css`). Use it as the reference for **behaviour and visual design**. Do not run it or ship it.
- **Native app** = this Kotlin + Jetpack Compose app in `app/`. It is the app being built. Keep its architecture: `data/` (Room, DataStore, asset loaders) → `QBankRepository` → `QBankViewModel` (StateFlows, one `ActiveOverlay` at a time) → `ui/screens/*` with shared pieces in `ui/components/`.

---

## Ground rules (apply to every phase)

0. **Read [AGENTS.md](../AGENTS.md) and [CORRECTIONS-1.md](CORRECTIONS-1.md) first.** It says what each tab is for (Cards, Review, Drill, Library) and how cards are filed (board group › subject › topic › subtopic › sub-subtopic). Every phase keeps to it.

1. **Do only the phase you were asked for.** When it is done, stop and give a short summary: what changed, which files changed, and how to check it on the phone.
2. **Never remove or hide an existing feature, screen, button or setting.** This applies even if it looks redundant or unused. If something has to move, keep it reachable and say where it went.
3. **Never touch** the `signingConfigs` blocks in `app/build.gradle.kts`, `debug.keystore`, `.env` files, or anything named `*token*` or `*key*`.
4. **Room database changes need a real migration.** Bump `version` in `QBankDatabase` and add a `Migration(n, n+1)`. Never use `fallbackToDestructiveMigration()`, because it would wipe the owner's study progress.
5. **Do not edit the study content in `app/src/main/assets/` by hand.** The bank, notes and drills there are produced by `tools/sync_from_qbank.py` from the main repository. Code that reads them may change. The JSON files may not.
6. **Keep the app offline-first.** Network is only used for the GitHub sync the user asks for, and for opening links in the browser.
7. **Keep plain-language UI text.** The owner is a mechanical engineering board-exam reviewee, not a developer. Labels should say what happens ("Make a review set from these 120 cards"), not use jargon.
8. **Run the unit tests and build after each phase:** `./gradlew testDebugUnitTest assembleDebug`. Add a unit test when a phase adds logic that has no UI, such as parsing, filtering or scheduling.

---

## 1. Feature parity checklist

Status: ✅ present in the native app · 🟡 partly there · ❌ missing.

### Study and review
| Feature (original) | Native | Notes |
|---|---|---|
| Spaced repetition (SM-2), due review, new-cards-per-day limit | ✅ | `SpacedRepetitionEngine` |
| Quick decks (board-group sprints, bookmarks, mistakes) | ✅ | Belongs on Cards (CORRECTIONS-1 Fix 2) |
| Browse by subject (board group → subject → topic → subtopic → sub-subtopic) and study a node | ✅ | `TopicBrowserScreen` (CORRECTIONS-1 Fix 3 + Phase 5 topic rename) |
| **Look-up button on cards** ("Look up why this is the answer", Google search of question + answer) | ✅ | Shown after answering in `StudySessionScreen` and `QuestionDetailScreen` (Phase 1). |
| Verification note (Flag column) shown folded and demoted; correction block; printed hint | ✅ | Folded verification note, correction block, and printed hint (Phase 1). |
| Saved review sets with filters | ✅ | `ReviewSetEngine` + `SetEditorScreen` (Phase 2). |
| **Set made from a fixed list of cards** (from the card browser, a topic, a search) | ✅ | "Make a card set" from filtered list or Browse by subject (Phase 2). |
| **Resume a set where you left off** (queue and position saved), redeal the rest, restart | ✅ | Persisted queue/index/results with Continue, Redeal rest, Restart (Phase 2). |
| Set editor with a tree picker (subject/topic/subtopic checkboxes, counts) and quality boxes (verified, source only, warned) | ✅ | `SetEditorScreen` backed by `Taxonomy` tree (Phase 2 + Fix 1). |
| Quiz builder (n random from a filter) | ✅ | Set editor limit/shuffle + quick decks (Phase 2). |
| "Go over the ones I missed" at the end of a session | ✅ | Retry-missed summary button in `StudySessionScreen` (Phase 1). |

### Card browser
| Feature | Native | Notes |
|---|---|---|
| Text search, presets (due, bookmarks, mistakes, flagged, edited), sort | ✅ | |
| **Make a review set from the filtered list** / study these | ✅ | "Study these" and "Make a card set from these N cards" (Phase 2). |
| Search language: `is:due is:new is:suspended is:buried flag:1-7 area: topic: type: prop:ivl>3 prop:lapses>=2 "exact phrase" -exclude` | ✅ | `domain/CardQuery.kt` (Phase 3). |
| Saved searches (search line + every filter) | ✅ | Persisted in `SettingsDataStore` (Phase 3). |
| Multi-select with bulk actions: flag, suspend, bury, set due, forget, move to topic, change type, find and replace | ✅ | `CardBrowserSheets.kt` + `CardsBrowserScreen` bulk bar (Phase 4). |
| Duplicate finder | ✅ | `CardQuery.duplicateIds` (Phase 4). |
| Card info sheet (added, reviews, interval, ease, lapses, filed path) | ✅ | Full card info modal in action sheet (Phase 4). |

### Card editing
| Feature | Native | Notes |
|---|---|---|
| Edit stem, choices, key, answer text, my notes | ✅ | `CardEditorBottomSheet` |
| **Filed-under pickers** (subject → topic → subtopic → sub-subtopic, from the outline, with "add new") | ✅ | `ui/components/FiledUnderPicker.kt` (Phase 5). |
| Change card type (MCQ / problem / identification) | ✅ | Single-choice Theory / Problem / Direct selector (Phase 5). |
| Rename a topic across all its cards | ✅ | Batch Room edit transaction from Browse by subject (Phase 5). |

### Library and reader
| Feature | Native | Notes |
|---|---|---|
| Course overviews and 102 reading packs, grouped by year/semester and course in lesson order | ✅ | Semester › course accordions with pack progress bars (Phase 7e). |
| Math (TeX) rendering, tables, callouts | ✅ | `TexText` + `MathText.kt` |
| Contents (heading list) | ✅ | |
| **Tappable `[[wiki links]]`** between notes | ✅ | `domain/WikiLinks.kt` + `LinkAnnotation.Clickable` (Phase 6). |
| Remember reading position per note; "Continue reading" card on Today/Library | ✅ | Scroll-fraction persistence + `ContinueReadingCard` on Today, Review, Library (Phase 6). |
| Save a section (bookmark inside a note) and a list of saved sections | ✅ | Reader star button + Library › Saved sections list (Phase 6). |
| Reading progress bar in the top bar | ✅ | `LinearProgressIndicator` under reader top bar (Phase 6). |
| Figures inside packs | ✅ | On-demand GitHub fetch, disk cache (`cacheDir/figures/`), downsampled `BitmapFactory`, fullscreen pinch-zoom viewer (Phase 9). |

### Drills
| Feature | Native | Notes |
|---|---|---|
| Lesson drills and topic drill bank, recall cards, levels, formula sheet, solving guide | ✅ | `AssetDrillLoader`, `DrillScreen` |
| Scientific keypad, scratch pads, unit-slip warning | ✅ | |
| Custom drill sets mixing topics and levels, timer, per-item stats | ✅ | `DrillSetEngine`, `DrillSetEditorScreen`, Room v4 `drill_sets` & `drill_stats` with mid-run resume, timer, repeats, and missed formulas (Phase 10c). |
| "Read more" link from a drill item to its reading pack section | ✅ | `ReadMore` + overlay back-stack returning to exact in-progress drill (Phase 10b). |
| Problem-solving bank cards used as drill items | ✅ | `BankDrillItem` keypad-graded bank drills with board-group chips and hub subject filter (Phase 10a). |

### Sync and settings
| Feature | Native | Notes |
|---|---|---|
| Upload edits and progress to GitHub (`sync/phone-edits.json`, `sync/phone-progress.json`) | ✅ | |
| Download newer bank and notes from GitHub (over-the-air content update with an "update ready" banner) | ✅ | `ContentUpdateEngine`, `ContentUpdater`, `ContentSource`, Today banner + Settings controls (Phase 8). |
| Theme, palette, option shuffle, reader text size and serif | ✅ | |
| Import cards from a spreadsheet | ✅ | `LocalContentImport`, `LocalContentImporter`, `LoadFromFilesSheet` in Settings › Content Updates: loads `.json` card files, `.md` notes, and `.xlsx` workbooks offline into the Phase 8 content folder with atomic staging and outline regrouping (Phase 10d). |

---

## 2. Design direction

The owner's verdict on the native app: **navigation and menus feel more cohesive and connected, but the look is not his taste. He prefers the original app's design and elements.**

So keep the native **structure**: tabs, overlays, bottom sheets, how screens connect. Restyle the **surface** to match the original. The source of truth is `qbank-slim/QBank App/web/css/reskin.css`, which is loaded after `app.css`. When the two disagree, `reskin.css` wins.

The colour palettes (Cobalt, Sage, Coral, Iris, light and dark) are already ported in `ui/theme/Color.kt`. Check them against `reskin.css` and keep them.

What still has to come across, as concrete tokens:

| Element | Original (reskin.css) | Native change |
|---|---|---|
| Fonts | Display **Plus Jakarta Sans** (titles, buttons, nav labels, letters), body **DM Sans** | Fonts are bundled. Make sure every title, button and nav label uses the display family, not only headlines. |
| Shape scale | 8 / 14 / 20 / 26 / 32 dp, pills = 999 | Map to `QBankShapes`: cards **28 dp**, hero **30 dp**, choice rows **20 dp**, sheets 28 dp top. |
| Bottom navigation | **Floating glass pill** 12 dp above the bottom edge, max width 440 dp, translucent `--bar` colour with blur, 1 dp glass border, large soft shadow. A **sliding pill indicator** (`--accent-container`) springs behind the active tab. The active icon scales 1.1 and switches to its filled version. Labels 11 sp, display font, weight 600. Hidden in drill runners. | Replace the flat `NavigationBar` with a custom floating pill bar that has an animated indicator (spring). Keep the same five tabs and test tags. |
| Hero card (Today) | 30 dp radius, radial accent glow in the top-right corner over `--bg2`, kicker 12.5 sp uppercase accent, **big number 62 sp, weight 800, gradient text** from `--accent` to `--accent-2` | Restyle `HeroCardContainer` and the Today hero number with a gradient `Brush` text. |
| Tiles (Today shortcuts) | 2×2 bento, each tile's icon badge tinted in turn with tile-1…tile-4 colours (blue, teal, amber, rose). The icon nudges on press. | Apply `tile1Bg…tile4Bg / Fg` (already in the extras) in order to `TonalShortcutTile`. |
| Primary button | Pill, min height 50 dp, `--accent` fill, **coloured shadow** (accent 28 %). Press: scale 0.96 **and corners morph to 18 dp**. | A shared `QBankButton` with an animated corner radius and scale on press. |
| Secondary button | `--accent-container` fill, accent text, no shadow | `QBankButton(variant = Secondary)` |
| Answer choices | 20 dp radius on `--bg3`, a **letter in a 28 dp circle** (display font, accent). Correct: good-tinted background, 2 dp good border, filled letter circle, **pop** animation. Wrong: bad tint, **sideways nudge**. | Restyle the choice rows in `StudySessionScreen` and `QuestionDetailScreen`. |
| Flashcard grade bar | Floating rounded bar (28 dp) at the bottom with glass background, Again / Hard / Good / Easy with next-interval labels | Restyle the grade buttons as a floating bar. |
| Filter chips | Pill, `--bg2` with glass border. When on: solid `--accent`, `--accent-on` text, press scale 0.93. | Update `QBankDefaults.filterChipColors()`. |
| Library | Accordions per year/semester and course, a "Continue reading" card with a progress bar, section bars under each pack | Phase 6 adds the data. Match the accordion look then. |
| Motion | Spring curves (`--ease-spring` with overshoot), 160 / 320 / 420 ms | Use `spring(dampingRatio ≈ 0.6–0.8)` for presses and the indicator. Respect the system reduce-motion setting. |

Do the design work **in Phase 7, after the core features**, one screen at a time, and do not move features while restyling.

---

## 3. Phases (in priority order)

Each phase lists the files to touch and what the owner should see on the phone when it is done. **For Phases 5 to 9, the detailed how-to (and what to avoid) is in [PHASE-GUIDE.md](PHASE-GUIDE.md); where the two differ, the guide wins.**

### Phase 0: Baseline (no code changes)
- Build and run. Note the app's current tabs and overlays in the summary.
- **Phone check:** the app opens on Today. The Drill tab lists lesson drills and topic bank packs. The Library shows reading packs.

### Phase 1: Look-up button and card notes
- Add `lookupUrl(card)` (question + answer text, URL-encoded Google search). Open it with an `ACTION_VIEW` intent.
- Show **"Look up why this is the answer"** in `QuestionDetailScreen`, and in `StudySessionScreen` after the answer is revealed. Use a compact "Look up" text button inside the session tools.
- Show the Flag text inside a folded "Verification note". Show the printed hint when the card has one (original: `printedHint`, `flagNote` in `views.js`).
- Files: `ui/screens/CardsScreen.kt`, `ui/screens/ReviewScreen.kt`, a small helper in `ui/components/`.
- **Phone check:** answer any card, then tap Look up. The browser opens a Google search for that question and answer.

### Phase 2: Review sets from the card browser
- Add an optional fixed card list to sets: `SavedSetEntity.cardIdsJson: String?`, with a Room **migration 1→2**. `cardsMatchingSet()` uses the list when it is present.
- In `CardsBrowserScreen`, add **"Make a review set from these N cards"**. It asks for a name, defaults to the current filter description, and saves. Keep "Practice filtered".
- In `TopicBrowserScreen`, add the same button for a node.
- Files: `data/local/QBankEntities.kt`, `QBankDatabase.kt`, `QBankDao.kt`, `QBankRepository.kt`, `domain/Models.kt`, `viewmodel/QBankViewModel.kt`, `ui/screens/CardsScreen.kt`, `ui/screens/TopicBrowserScreen.kt`.
- **Phone check:** filter the card list, tap "Make a review set", and the set appears with the card sets on Cards with the same card count. Existing progress is still there after the update.

### Phase 3: Sets you can resume, edit and finish properly
- Persist each set's run: the queue of card ids, the position, and right/wrong per card. "Continue" resumes the run, "Restart" redeals it, and "Redeal the rest" keeps what was answered.
- Add a set editor screen: name, a tree picker (board group → subject → topic → subtopic checkboxes with counts, built from `topicTree`), quality boxes (verified / source only / warned), MCQ / open toggles, and bookmarks only. Editing keeps the run's progress.
- At the end of a session, show "Go over the N I missed".
- Files: entities and DAO (migration 2→3), repository, view model, `ui/screens/ReviewScreen.kt`, and a new `ui/screens/SetEditorScreen.kt`.
- **Phone check:** start a set, answer 5 cards, leave, come back. The set shows 5/N and Continue starts at card 6.

### Phase 4: Card browser power tools
- Add a search language parser in `domain/CardQuery.kt` with unit tests. Port the rules of `parseQuery` / `isState` / `propOf` from `cards.js`.
- Add saved searches (DataStore or Room), opened from an Options sheet.
- Add multi-select mode (long-press a row) with bulk actions: flag, suspend, bury, set due, forget, change type, move to topic, and find and replace in question/choices. Every bulk edit goes through the existing card-edit overlay, so it syncs and can be reverted.
- Add a duplicate finder (same normalised question text).
- **Phone check:** type `is:due subject:"Machine Design 1"` and only due cards from that subject show. Long-press, select 3 cards, flag them red, and the red flag filter shows those 3.

### Phase 5: Filed-under editing
- Use the outline parsed by `Taxonomy.parseOutline` in `domain/Taxonomy.kt` (added in CORRECTIONS-1 Fix 1). Don't write a second parser.
- In `CardEditorBottomSheet`, replace the free-text topic fields with pickers: subject → topic → subtopic → sub-subtopic, using `domain/Taxonomy.kt`. Each level has search and an "add new" option. Card type becomes a segmented control (Multiple choice / Problem / Identification).
- Add "Rename topic" (applies to every card with that topic, as card edits).
- **Phone check:** move a card to another topic. It shows up there in Browse by topic, and the change is included in the next GitHub upload.

### Phase 6: Reader features
- Make `[[Note]]`, `[[Note|Label]]` and `[[Note#Heading]]` tappable. Resolve them by file name against `notes_index.json` (original: `resolveWikilink`). Unknown links stay plain text.
- Remember the scroll position per note and add a "Continue reading" card on Today and the Library.
- Add "Save section" (bookmark the heading in view) and a saved-sections list in the Library.
- Add a thin reading-progress bar under the reader's top bar.
- Files: `ui/components/MathText.kt` (link annotations), `QBankComponents.kt` (`MarkdownArticleView` click handling), `LibraryScreen.kt`, view model, and DataStore or Room for positions and marks.
- **Phone check:** tap a link inside a reading pack and the linked pack opens. Leave halfway, reopen, and it returns to the same place.

### Phase 7: Bring back the original look (one screen per step)
Follow section 2. Each step is one PR-sized change, in this order:
- 7a: shared components (`QBankButton`, choice row, chip colours, shapes, fonts)
- 7b: floating pill bottom navigation with sliding indicator
- 7c: Today (hero gradient number, bento tiles)
- 7d: flashcard session (choice rows, floating grade bar)
- 7e: Library accordions and continue card
- 7f: Drill tab and drill runner
- 7g: Cards browser rows

Rules: no feature moves, and the same test tags. Put screenshots of before and after in the summary.
- **Phone check after each step:** the screen looks like the original web app's version of it, and every button that was there is still there.

### Phase 8: Content updates from GitHub
- In Settings › Sync, add "Check for new cards and notes". Download `bank/*.json`, `notes/**/*.md` (only paths listed in `notes_index.json`) and `drills/drill_packs.json` from the configured repository into app storage, and prefer those copies over the bundled assets. Show "Update ready, restart to load", as the original's banner did.
- Use the GitHub token already stored in settings. Never log it.
- **Phone check:** after an update on GitHub, tap Check, and the card count on Today changes after a restart.

### Phase 9 (optional): Figures in reading packs
- Load a figure on demand when the reader reaches `![[file.png]]`. Fetch it from the GitHub repository with the stored token, cache it on disk, and show it in place of the placeholder. Do not bundle images in the APK.

### Phase 10: Close the last Drill gaps
Details in [PHASE-GUIDE.md](PHASE-GUIDE.md), one lettered step per request:
- 10a: problem-solving bank cards become keypad drill items (`domain/BankDrillItem.kt`).
- 10b: "Read more" from a drill item to its reading pack section (`domain/ReadMore.kt`).
- 10c: custom drill sets with a level, a timer, stats per item and a summary (Room version 4, `domain/DrillSetEngine.kt`).
- 10d (optional): load card files, notes or a workbook from the phone into the Phase 8 content folder.
- **Phone check:** see each step in the guide.

---

## 4. Leave out
- The PC-only tools: workbook editing, extraction, Gemini scripts, sync `.bat` files. They belong to the main repository.
- Editing the bank from the phone's import. Phase 10d only loads files for the app to read; the bank is still managed on the PC.
- Rebuilding the app as a web view or porting the HTML. The native app stays native.
- Firebase, sign-in, analytics, or anything that sends study data anywhere other than the owner's own GitHub repository.
- Desktop/PWA patterns from Section A of the AI Studio system prompt. This project is Section B (native Android) only.
