# Phase guide: how to build Phases 5 to 9

This guide covers the rest of [BRIDGE-PLAN.md](BRIDGE-PLAN.md), from Phase 5 to the end. For each phase it gives what to build, how to build it in this codebase, what to avoid, and what the owner checks on the phone. Do the [CORRECTIONS-1.md](CORRECTIONS-1.md) fixes first, because Phases 5 and 7 build on Fix 1 (`domain/Taxonomy.kt`) and Fix 2 (card sets on Cards).

Before each phase, read [AGENTS.md](../AGENTS.md). Do one phase, or one lettered step of Phase 7, per request. Start by saying your plan in a few lines. Paths are under `app/src/main/java/com/example/` unless they say otherwise.

---

## Lessons so far (avoid these)

- **No segmented switches or tab strips added at the top of a screen.** The owner found a "Browse / Sets" switch ugly. Fit new things into the existing look as sections, rows, sheets or menu items.
- **Features stay on their tab.** Cards is for cards and spaced repetition, Review for reading packs and lectures, Drill for math, and Library for reading. Don't put card sets on Review or reading on Cards.
- **The words "subject area" and "area" never appear in the UI.** Say "Subject". Board group, Subject, Topic, Subtopic and Sub-subtopic are the only level names.
- **Never do heavy work in composition.** Anything that loops over all 24,537 cards runs in the view model or in `produceState` with `withContext(Dispatchers.Default)`. Otherwise a button feels slow, which is what happened with "+ New set".
- **The assets are generated.** Never edit `app/src/main/assets/` by hand, and never add an `MD` to `MDSP` mapping in code, because the data is already right.
- **Key order in `org.json`.** `JSONObject` does not keep key order. When order matters, store an array of pairs.
- **No new libraries unless a phase says so.** Use what is in `app/build.gradle.kts`.
- **Keep every `testTag` that exists.** Tests and the owner's checks rely on them.
- **Saved data must survive.** Any Room change needs a version bump and a `Migration`, with a test in `data/local/QBankDatabaseMigrationTest.kt`. The database is at version 3 now. DataStore keys are only ever added, never renamed.

---

## Phase 5: Filed-under editing

**Goal:** the owner can move a card to another subject, topic, subtopic or sub-subtopic by picking from the outline instead of typing, and can rename a topic everywhere at once. These are the original's `filedUnder`, `pickSheet` and `tagRow` in `qbank-slim/QBank App/web/js/cards.js`, lines 303 to 560.

**How:**
1. Add a reusable sheet, `ui/components/FiledUnderPicker.kt`, with four rows: Subject, Topic, Subtopic and Sub-subtopics. Each row opens a list sheet with a search box at the top.
   - **Subject:** the subjects grouped under MESL, PIPE and MDSP headings, in outline order.
   - **Topic:** the topics of the chosen subject.
   - **Subtopic:** the subtopics of the chosen topic.
   - **Sub-subtopics:** multi-select, up to 5. Save them joined with `"; "`.
   - Choices come from the Fix 1 tree, which merges `Taxonomy.parseOutline` with what the cards already use, so a topic that only exists on cards still shows.
   - Every list ends with **"Add new…"**. It asks for a name and keeps it on this card only. It must not change the outline file.
   - Changing a level clears the levels below it, unless the old value also exists under the new parent.
2. In `CardEditorBottomSheet` (`ui/screens/CardsScreen.kt`), replace the free-text `topic` field with this picker, and pass it all four current values.
   - Make card type a single-choice row with three options: Multiple choice, Problem and Identification. They map to `type` values the bank already uses (`Theory`, `Problem`, `Direct`). `CardQuery.typeKey` shows how they are read.
   - Use the same picker for the bulk "Move" action (`BulkMoveTopicSheet` in `ui/components/CardBrowserSheets.kt`). It should then stop being free text.
3. Add **Rename topic**, reached from Browse by subject. Long-press a topic, subtopic or sub-subtopic row, or use its three-dot menu.
   - It writes a card edit for every card filed there, so each change goes through `CardEditEntity` and the existing GitHub upload (`sync/phone-edits.json`). Each one can be reverted per card.
   - Ask for confirmation, showing the card count: "Rename 'Springs' on 214 cards?"
   - Run it in the view model on `Dispatchers.Default`, and save the edits in one Room transaction (add a DAO `@Transaction` insert-many if there isn't one).
4. Use the same field names as the card JSON: `subjectArea`, `topic`, `subtopic`, `subsubtopic`. The PC tools read `phone-edits.json` with these names.

**Avoid:**
- Don't write to `topic_outline.md` or the asset JSON.
- Don't add a new table for renames, because card edits already carry them.
- Don't let "Add new" create a new board group.

**Tests:** add a unit test for the picker's "clear the lower levels" rule, and one for the rename that builds the edits.

**Phone check:**
- Edit a card and move it to another topic with the pickers. It now appears under that topic in Browse by subject.
- Rename a small topic. All its cards show the new name.
- Settings › Upload to GitHub includes the changes.

---

## Phase 6: Reader features

**Goal:** reading packs read like the original app. Links between notes work, the reader remembers where you stopped, and sections can be saved.

**How:**
1. **Wiki links.** `markdownInline` in `ui/components/MathText.kt` currently strips `[[…]]` down to plain text. Change it as follows:
   - Keep the label (or the target name if there is no label), and attach a `LinkAnnotation.Clickable` (Compose `buildAnnotatedString { withLink(...) }`). Its tag holds the target, such as `"Note name#Heading"`.
   - Resolve the target the way the original `resolveWikilink` does (`qbank-slim/QBank App/web/js/store.js`, line 222). In order:
     1. take the part before `|` and `#`, in lower case;
     2. try it as is, then with `\/:*?"<>|` replaced by `-`, then only the part after the last `/`;
     3. match it against note titles, also with a leading number such as "2.3 " stripped;
     4. as a last resort, match `<target>.md` against the end of a note path.
   - Put the resolver in `domain/` as a pure function and unit-test it with five real titles from `notes/notes_index.json`.
   - If the target has a `#Heading`, open the note and scroll to that heading. `parseNoteHeadings` already gives line positions.
   - A link that doesn't resolve stays plain text, with no underline.
   - Embedded figures `![[file.png]]` are Phase 9, so leave them alone.
2. **Reading position.** Save the reader's scroll position per note path in DataStore. Save it a moment after scrolling stops and when the reader closes, as a fraction from 0 to 1 so a font-size change doesn't break it. Restore it when the note opens.
3. **Continue reading.**
   - Add a card on the Library tab: the most recently read note, with its progress bar and "Continue".
   - Today gets a small version of it.
   - If CORRECTIONS-1 Fix 5 already added a Continue card on Review, reuse the same composable. Don't make a second one.
4. **Saved sections.**
   - In the reader's top bar, add a star that saves the heading currently on screen. Store `path#heading` with its title and time in DataStore as a JSON array.
   - Library gets a "Saved sections" row that opens a list. Tapping a saved section opens the note at that heading. Long-press removes it.
   - The original is `toggleSectionMark` in `views.js`, line 501.
5. **Progress bar.** The reader already has a `LinearProgressIndicator` under its top bar. Keep it.

**Avoid:**
- Don't make every `[[…]]` blue. Only links that resolve look like links.
- Don't scan all 150 notes on every tap. Build the title index once when the notes load.

**Phone check:**
- Tap a link inside a reading pack and the linked pack opens, at the heading if the link names one.
- Leave a pack halfway, open it again, and it returns to the same place.
- Save a section, find it under Library › Saved sections, and tap it to jump back.

---

## Phase 7: Bring back the original look (one lettered step per request)

**Goal:** the owner likes the native app's navigation but prefers the original's look. Keep the structure and restyle the surface. The design source of truth is `qbank-slim/QBank App/web/css/reskin.css` (it overrides `app.css`). The token table is in [BRIDGE-PLAN.md §2](BRIDGE-PLAN.md#2-design-direction).

**What is already there:**
- The fonts are bundled: `res/font/plus_jakarta_sans.ttf` and `dm_sans.ttf`, used by `ui/theme/Type.kt`.
- The palettes are in `ui/theme/Color.kt`.
- `QBankShapes` and the extra shapes are in `ui/theme/Shape.kt`.
- The tile colours `tile1Bg…tile4Fg` and the glows are in `QBankExtras` (`Color.kt`).

So Phase 7 is mostly about using these consistently. It shouldn't need new tokens.

**Rules for every step:**
- Restyle only. Every button, menu item and screen stays where it is, with the same `testTag`.
- Look at the matching CSS in `reskin.css` and say which rules you followed.
- Respect the system's "remove animations" setting. Check `Settings.Global.ANIMATOR_DURATION_SCALE`, or read it once into the theme extras, and skip springs when it is 0.
- Check light and dark, and the Cobalt, Sage, Coral and Iris palettes.

**7a. Shared pieces.**
- Add `QBankButton` in `ui/components/` with a primary and a secondary variant:
  - pill shape, height 50 dp, display font at weight 600;
  - the primary has a soft accent-coloured shadow (accent at 28%, about 12 dp of blur);
  - on press it scales to 0.96 and its corners animate from pill to 18 dp, with `animateDpAsState` and a spring with damping about 0.7.
- Add `ChoiceRow`:
  - 20 dp corners on the third background colour, with the letter in a 28 dp circle (display font, accent colour);
  - when correct: a tint of the "good" colour, a 2 dp border and a filled letter circle, and the row pops (scale 1 → 1.03 → 1);
  - when wrong: the "bad" tint, and the row nudges sideways (±6 dp, three times).
- Update `QBankDefaults.filterChipColors()`: pill shape, glass border, solid accent when selected, press scale 0.93.
- Make every title, button and navigation label use the display family, not only headlines.
- Don't apply these to screens yet. 7b to 7g do that.

**7b. Floating pill bottom bar.** Replace the flat `NavigationBar` in `ui/QBankApp.kt` (about line 232) with a custom bar:
- it floats 12 dp above the bottom inset, at most 440 dp wide, centred;
- it has a translucent background colour, a 1 dp glass border and a large soft shadow;
- the same five tabs keep the same `nav_<route>` test tags;
- a pill indicator in the accent container colour slides behind the active tab with `animateDpAsState` and a spring;
- the active icon switches to its filled version and scales to 1.1;
- labels are 11 sp, display font, weight 600;
- the bar is hidden while a drill or study session is open. It already is, because those are overlays.
- Add bottom padding to the content so the last list item isn't covered.
- Keep the `NavigationRail` for wide screens, and only restyle its colours.

**7c. Today.**
- The hero card: 30 dp corners, a radial accent glow in the top right over the second background colour, and a kicker in 12.5 sp uppercase accent.
- The big number: 62 sp, weight 800, drawn with a gradient brush from accent to accent-2. Use `TextStyle(brush = Brush.linearGradient(...))`.
- The shortcut tiles become a 2 × 2 grid, each tinted with `tile1…tile4` in order. The icon nudges when the tile is pressed.

**7d. Flashcard session.**
- Use `ChoiceRow` in `StudySessionScreen` and in `QuestionDetailScreen`.
- Again / Hard / Good / Easy become a floating bar with 28 dp corners and a glass background, docked above the bottom inset. Each button shows its next interval underneath, as now.
- The look-up button, the notes and the verification note keep their places.

**7e. Library.**
- Fold the notes by year and semester, then by course, like the original. The semester comes from each note's `semester` field.
- Put the Phase 6 "Continue reading" card at the top.
- Show thin section bars under each pack, filled for the sections read so far. If Phase 6 data isn't there yet, skip the bars.

**7f. Drill.** Restyle the Drill tab and the drill runner with the shared pieces:
- pack rows look like the Library rows;
- the check and next buttons use `QBankButton`;
- the keypad keeps its layout.

**7g. Cards browser rows.**
- Each row is a card with 20 dp corners: the question in two lines, then small pills for board group, subject and status. Flag colours show as a left edge stripe.
- Selection mode shows a check circle instead of changing the background.

**Phone check after each step:** the screen looks like the original's version of it, every button that was there is still there, and light, dark and all four palettes look right.

---

## Phase 8: Content updates from GitHub

**Goal:** new cards, notes and drills reach the phone without installing a new app. The original did this with an update banner and a Restart button (`qbank-slim/QBank App/web/js/update.js`).

**How content flows:** the PC pushes to the main `qbank` repository. `tools/sync_from_qbank.py` copies the content into this repository's `app/src/main/assets/`. So the phone should download from **this repository's `main` branch, under `app/src/main/assets/`**, where the layout is exactly what the app already reads.

**How:**
1. **Settings.** Add a content source (owner `wildampharos9000-create`, repository `qbank-aistudio`, branch `main`) as new DataStore keys. It is separate from the existing upload target (`qbank`, `sync/…`), which stays as it is.
2. **Check.** Call `GET https://api.github.com/repos/{owner}/{repo}/git/trees/{branch}?recursive=1`.
   - Send the stored token as `Authorization: Bearer …` when one is set, because the repository may be private.
   - Keep only blobs under `app/src/main/assets/` in `bank/`, `notes/`, `drills/` and `topic_outline.md`.
   - Compare each blob's `sha` with the shas saved after the last download (one JSON map in app storage). The ones that differ are the files to fetch.
3. **Download.**
   - Fetch each changed file with `GET /repos/{owner}/{repo}/contents/{path}?ref={branch}` and the header `Accept: application/vnd.github.raw`. The default JSON form fails for files over 1 MB, and bank files are larger.
   - Write into `filesDir/content/<same relative path>`, first to a `.part` file, then rename it.
   - When everything has arrived, write the new sha map. Until then the old content stays in use.
   - Use the existing `GitHubSyncClient` and its HTTP setup in `data/remote/GitHubSyncApi.kt`. Don't add a new HTTP library.
4. **Load.** `AssetBankLoader`, `AssetDrillLoader` and `loadNoteBody` first look in `filesDir/content/…` and fall back to the bundled asset. Put the "downloaded or bundled" choice in one small helper, not in every loader.
5. **Banner.** When an update is ready, show a small banner on Today: "New cards and notes are ready" with a **Restart** button that recreates the activity.
   - Settings › Sync gets "Check for new cards and notes", the time of the last check, and "Use the built-in content" to delete `filesDir/content`.
   - Study progress is never touched.
6. **When.** Check when the owner taps the button, and at most once a day on app start. Use plain coroutines, with no WorkManager and no background service.

**Avoid:**
- Never log or show the token.
- Don't download images; that is Phase 9.
- Don't delete progress or card edits on "Use the built-in content".
- If a download fails halfway, keep the old content and say "Update failed, try again".

**Tests:** unit-test the sha comparison (which files to fetch) and the "downloaded first, else bundled" path choice.

**Phone check:**
- After a content change is pushed to `qbank-aistudio`, tap Check. The banner appears, and after Restart the card count on Today changes.
- "Use the built-in content" brings the old count back.
- Progress is unchanged in both cases.

---

## Phase 9 (optional): Figures in reading packs

**Goal:** reading packs show their diagrams without making the APK bigger. Over 1,000 images live in the main `qbank` repository, under `notes/<group folder>/<course>/Images/<file>`. The `folder` field of each note in `notes_index.json` is the `<group folder>/<course>` part.

**How:**
1. In `MarkdownArticleView` (`ui/components/QBankComponents.kt`), `MdBlock.Figure` currently shows "Figure (not bundled in the app)". Keep the file name in `MdBlock.Figure` (add a `file` field next to `caption`) and show a placeholder that loads the image when it scrolls into view.
2. Fetch from the main repository:
   - `GET /repos/wildampharos9000-create/qbank/contents/notes/<folder>/Images/<file>` with `Accept: application/vnd.github.raw` and the stored token;
   - URL-encode each path segment, because folder names have spaces and brackets;
   - if that returns 404, try `notes/<folder>/<file>`.
3. Cache the file in `cacheDir/figures/<sha1 of path>`. Decode it with `BitmapFactory`, down-sampled to the screen width, on `Dispatchers.IO`, and show it with `Image(bitmap.asImageBitmap())`. Tap to open it full screen with pinch zoom (`Modifier.transformable`).
4. Without a token, or when offline, keep the placeholder text and add "Connect GitHub in Settings to see figures".

**Avoid:**
- Don't bundle images in assets.
- Don't add Coil or Glide for this. Plain `BitmapFactory` and a file cache are enough here.
- Don't load every figure of a pack at once, only the ones near the screen.

**Phone check:** open a Power Plant Engineering reading pack while online. Its diagrams appear, and they still appear later in airplane mode.

---

## When everything is done

Update the "Where the work stands" section of [AGENTS.md](../AGENTS.md), and tick the parity table in [BRIDGE-PLAN.md](BRIDGE-PLAN.md) §1.
