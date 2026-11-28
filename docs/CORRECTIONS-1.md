# Corrections 1: after the owner tested Phases 2 to 4

These fixes are **already done in the code**. This page is here so later work keeps to them. Read it before touching the Cards, Review or Library screens, the card filter, or anything that groups cards by subject.

## What each tab is for

This is the owner's definition. Don't move features against it.

| Tab | What it is for |
|---|---|
| **Cards** | Question cards: browsing, filtering, memorization and spaced repetition. It has two parts. **Browse** is the card list with its filter and search. **Sets** has the custom card sets, quick decks (board-group sprints, bookmarked, mistakes), Browse by subject and the set editor. |
| **Review** | Lessons to go through in order. Out of semester (now) that means the reading packs, with Continue, done marks and progress. In semester it also means class lectures (the `lecture` note type, still empty). Nothing about cards belongs here. |
| **Drill** | Math and problem solving, built from the reading packs and problem cards. It will get lecture material when classes start. |
| **Library** | Study and read: every note, overview and reading pack, opened in any order. |

Review and Library both show reading packs. Review is the guided path, and Library is the open shelf.

## How cards are filed

There are five levels, and the UI uses exactly these names:

1. **Board group**: `MESL`, `PIPE` or `MDSP`.
2. **Subject**: one course, for example "Machine Design 1".
3. **Topic**
4. **Subtopic**
5. **Sub-subtopic**. A card can hold up to five of these, separated by `; `.

- The order and the board group of each subject come from `app/src/main/assets/topic_outline.md` (`### Subject`, `> Group:`, `- **Topic**`, then indented subtopics).
- In the card JSON, the subject is stored as `subjectArea`. That is only the field name: show it as **Subject**.
- `group` is the board group. `sourceGroup` is the workbook sheet a card came from. Never filter on `sourceGroup`.
- Use `domain/Taxonomy.kt` for the filing tree. Don't build another one. It covers:
  - the tree itself (`buildTree`);
  - the cascading filter (`cascadeCardIds`);
  - which choices each level offers (`levelOptions`);
  - upgrading old saved keys (`upgradeKeys`).
- Tree keys are paths such as `MDSP|Machine Design 1|Springs`.

## What was fixed

| Problem the owner found | Fix |
|---|---|
| Picking MDSP showed nothing. | The card files said `MD`. Cards now carry the board group from the outline, which also fixed about 2,000 cards that sat under the wrong group (`tools/sync_from_qbank.py`, and `--regroup` reruns it on the bundled bank). |
| The filter only had one level and one choice. | Cards › Browse › filter: board group, subject, topic, subtopic and sub-subtopic, with several choices at each level. Each level only offers what sits under the picks above it. |
| Search said `area:`. | `subject:` is the key. `area:` still works quietly for old saved searches. |
| Saved sets were on Review. | They are in Cards › Sets now, together with the quick decks and Browse by subject. Resume, Edit, Redeal and Restart are unchanged. |
| "Browse by topic" listed subjects. | It is now "Browse by subject": board group › subject › topic › subtopic › sub-subtopic. |
| The set editor listed every subject with one board group picked, and "+ New set" lagged. | The picker starts at the chosen group's subjects. Counting runs off the main thread, so the screen opens at once. |
| The Review screen was built around cards. | Review now shows reading packs in curriculum order with Continue and done marks, plus an empty Class lectures section. A "Mark as done" button sits at the end of each pack in the reader. |

`app/src/test/java/com/example/ui/ScreensSmokeTest.kt` drives the real app through the MDSP filter, the Sets pane and the Review screen. Keep it passing.
