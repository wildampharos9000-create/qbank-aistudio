# Corrections 1: fixes after the owner tested Phases 2 to 4

The owner tested Phases 2 to 4 on the phone and found the problems below. Do **one fix per request**, in order. Before writing code, say in a few lines what you will change and in which files. When the fix is done, stop and give a short summary, including what to check on the phone. The rules in [AGENTS.md](../AGENTS.md) apply.

These already work and must keep working: resuming a set ("5/N done", Continue at the right card), Edit that keeps progress, Redeal the rest, Restart, and "Go over the N I missed". Fixes 2 and 3 move some of these, but must not change how they behave.

**On the look:** keep to the app's existing visual style. The owner found a segmented "Browse / Sets" switch at the top of Cards ugly, so don't use one. Prefer something that reads as part of the screen, such as a section, a row or a sheet.

---

## Already fixed in the data (nothing to do)

- **MDSP showed nothing.** The card files said `MD` while the app looked for `MDSP`.
- **About 2,000 cards were under the wrong board group.** They carried the group of the workbook sheet they came from instead of their subject's group.
- Every card's `group` now comes from its subject's `> Group:` line in `topic_outline.md`. The sheet group is kept as `sourceGroup`, which is only for showing where a card came from: never filter on it. Don't add any `MD` to `MDSP` mapping in code.

## Background: how cards are filed

There are five levels, and the UI uses these exact names: **Board group** (MESL, PIPE, MDSP) › **Subject** › **Topic** › **Subtopic** › **Sub-subtopic**.

| Level | JSON field | Note |
|---|---|---|
| Board group | `group` | |
| Subject | `subjectArea` | This is only the old field name. Always show it as **Subject**, never "subject area" or "area". |
| Topic | `topic` | |
| Subtopic | `subtopic` | |
| Sub-subtopic | `subsubtopic` | Up to 5 values, split on `; `. |

`app/src/main/assets/topic_outline.md` gives the order:
- `## 1st Year - 1st Semester` headings give the semester.
- `### Subject  (count)` starts a subject, and the order of these lines is the curriculum order.
- `> Group: MESL` gives the subject's board group.
- `- **Topic** (n)` is a topic, and an indented `- Subtopic (n)` is a subtopic.

List subjects, topics and subtopics in outline order, not alphabetically.

---

## Fix 1: One filing tree, and a cascading multi-select filter on Cards

**Owner's words:** "Filter doesn't work properly. Make it possible to select further filters down its taxonomy line (topic, subtopic, sub-subtopic). For all hierarchy levels, make it possible to select more than one filter. If I only select one subject at the top hierarchy, only items under that subject should show up, and then so on."

**Approach:**
1. Add `domain/Taxonomy.kt`, a pure Kotlin object with no Android code:
   - `parseOutline(text)`: from the outline lines above, return subject → board group, outline position, topic order and subtopic order.
   - `buildTree(cards, outline)`: return `TopicNode`s with the path `[group, subject, topic, subtopic, subsub]`. The roots are MESL, PIPE and MDSP in that order. A card with a blank level stops at the level above it.
   - `cascadeCardIds(tree, chosen: Set<String>)`: node keys are the path joined with `|`, for example `MDSP|Machine Design 1|Springs`. Under each node, if any of its children is chosen, only the chosen children count; otherwise the whole node counts. Nothing chosen means no filter.
   - `levelOptions(tree, chosen)`: the choices for each level. Board group and subject always show, and subjects are limited to the chosen groups. Each deeper level shows the children of what is chosen one level up, once something is chosen there.
   - `toggle(chosen, node)`: unticking a node also drops everything chosen under it.
   - `upgradeKeys(tree, raw)`: sets saved before this change have keys without the group in front. Map each one to the single live key `"<group>|<old key>"`.
2. In `QBankViewModel`, replace `buildTopicTree` with `Taxonomy.buildTree`. Load the outline once through a new `loadTopicOutline()` in `AssetBankLoader` and `QBankRepository`, and build the tree on `Dispatchers.Default`.
3. Add `taxSel: Set<String>` to `BrowserFilterState`. Keep `boardGroup` and `subjectArea` so old saved searches still load. Apply `cascadeCardIds` in `filteredBrowserCards`. Save `taxSel` with saved searches as well.
4. In `CardsScreen`, rebuild the "Filter by subject" sheet with one row of chips per level, any number on, and the card count on each chip. The chip on the list shows a short summary, such as "Machine Design 1 › Springs".
5. In `ReviewSetEngine.normalizeSelection`, run keys through `upgradeKeys` first, so saved sets keep their topics.
6. Wording:
   - Rename "Subject area" to "Subject" everywhere in the UI.
   - In `CardQuery`, `subject:` is the main key. Keep `area:` working, but remove it from Search tips.
   - Add a `group:mdsp` tip.
   - The Today screen's group tiles open Cards with `taxSel = setOf(group)`.
7. Add `TaxonomyTest`. It should check that:
   - MDSP gives only MDSP cards;
   - two groups give both;
   - picking a topic under subject A leaves an unpicked subject B whole;
   - sub-subtopics split on `;`;
   - unticking a parent drops its children;
   - old keys are upgraded.

**Phone check:**
- Tap MDSP and MDSP cards show.
- Pick MDSP › Machine Design 1 › two topics, and only those topics' cards show.
- Search tips no longer say "area".

## Fix 2: Card sets go back to the Cards screen

**Owner's words:** "I'd rather have the saved set remain in the card screen." "The entire review screen is now centered around cards. This is a no-no."

**Approach:**
1. Move these from the Review tab to the Cards tab:
   - Your Custom Sets, with their progress bar, Continue and the three-dot menu;
   - + New set;
   - the quick decks (MESL / PIPE / MDSP Sprint, Bookmarked, Recent Mistakes);
   - Browse by subject (Fix 3);
   - the due-review "Study" card.
2. Choose a layout that fits the app's style, with no segmented switch at the top. For example, put a "Your sets" section above the card list that can be folded away, or add a "Sets" button next to Select that opens them.
3. After "Make a review set from these N cards", say where the set went, for example "Saved to Your sets".
4. In the UI, call them **card sets**, not review sets.
5. The Today screen shortcut that opened Review should now open the sets on Cards.
6. No database change is needed.

**Phone check:**
- Every set made before the update is on Cards, with the same progress.
- Continue still resumes at the right card.
- Review no longer shows any card sets or decks.

## Fix 3: "Browse by topic" lists subjects, so rename it and use the full tree

**Owner's words:** "Those are all subjects and not topics. Topics go under the subject level."

**Approach:**
1. Rename it to **Browse by subject**. It now lives on Cards (Fix 2).
2. Feed `TopicBrowserScreen` with the Fix 1 tree, so the first screen lists MESL, PIPE and MDSP, then subjects, topics, subtopics and sub-subtopics.
3. The header names the level being shown.
4. "Study these" and "Make a card set" work at every level.
5. `openRecent` for a topic entry walks the new path. Old paths without a group fall back to the browser.

**Phone check:**
- The first screen lists MESL, PIPE and MDSP.
- MDSP › Machine Design 1 lists topics such as Springs.

## Fix 4: The set editor follows the board group and opens without a delay

**Owner's words:** "It still gives the full subject list when only one board group is selected. There's also a delay when clicking the + New set button."

**Approach:**
1. The picker uses the Fix 1 tree. With a board group chosen, it starts at that group's subjects. With none chosen, it starts at the three groups.
2. Changing the board group drops any picks outside it.
3. The delay comes from `SetEditorScreen`. Inside `remember` on the main thread, during the first frame, it runs:
   - `ReviewSetEngine.matchingCards` over all 24,537 cards, twice;
   - `countEligibleByNode`.
   Instead, work these out once in `produceState` with `withContext(Dispatchers.Default)`, keyed on the filter fields only (not the name or session limits). Show "Counting…" until they arrive.

**Phone check:**
- + New set opens at once.
- With PIPE ticked, only PIPE subjects are listed.
- Counts fill in after a moment.

## Fix 5: The Review screen is about lessons, not cards

**Owner's words:** "Cards screen is for cards, memorization and spaced repetition. Review screen is for reading packs (out of semester, no class) and class lectures/lessons (start of semester). Drill screen is for math and problem solving. Library screen for studying and reading."

**Approach:**
1. Build the Review screen from `notes` entries with `type == "pack"`. They are already in curriculum order (board group, course, lesson).
   - At the top, show a **Continue** card: the pack last opened, or else the first pack not yet done. Show progress as "N of 102 reading packs done".
   - Below it, list packs by board group and then subject. Each subject folds open to its packs, and each pack has a done mark that can be tapped.
2. Add a **Class lectures** section for entries with `type == "lecture"`. There are none yet, so show the empty state: "Lectures and lessons for the new semester will show up here when classes start."
3. Store progress in DataStore with no Room change:
   - a string set `packs_done`;
   - a string `last_pack`, set in `openNote` when the note is a pack.
4. At the end of a pack in the reader, add a "Mark as done" button that toggles.
5. Leave Library and Drill as they are.

**Phone check:**
- Review shows Continue with the last pack, then the packs with done marks.
- Review shows no card sets or decks.
- Library still opens everything it did before.

---

After Fix 5, update the "Where the work stands" section of [AGENTS.md](../AGENTS.md) and go on to Phase 5 of [BRIDGE-PLAN.md](BRIDGE-PLAN.md).
