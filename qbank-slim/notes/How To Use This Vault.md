---
type: index
topic: Vault Guide
status: reference
---

# How To Use This Vault

Read this once. After that, `Home.md` is the page you actually live on.

---

## 1. First-time setup (do this once)

### Enable the Homepage plugin

Obsidian has no built-in "open this note on startup" setting. The community plugin **Homepage** (by mirnovov) adds one, and it can open a saved two-tab layout rather than a single note.

1. Settings → Community plugins → Browse → search `Homepage` → Install → Enable.
2. Settings → Community plugins → make sure **Workspaces** is on under *Core plugins*. It should already be enabled.

### Save the two-tab layout

1. Open `Home.md` in one tab.
2. Open `Scratchpad.md` in a second tab beside it (Ctrl+click the file, or drag the tab to the right half of the window for a split view).
3. Close every other tab, so the layout is exactly what you want to see each morning.
4. Command palette (Ctrl+P) → `Manage workspace layouts` → type `Startup` → Save.

### Point Homepage at it

Settings → Homepage:
- **Homepage type:** Workspace
- **Workspace:** Startup
- **Open on startup:** on
- **Opening method:** Replace all open notes

Restart Obsidian. You should land on Home + Scratchpad every time.

> [!note] If the layout drifts
> A saved workspace is a snapshot, not a live link. If you rearrange tabs and want the new arrangement to be the startup state, re-save it over `Startup` using the same command. Otherwise your changes are forgotten at close, which is usually what you want.

> [!warning] Why Scratchpad and not a daily note
> A daily note would be the tidier second tab, but a saved workspace stores a *literal file path*. It would reopen whichever day's note was current when you saved the layout, not today's. If you want a fresh page per day, set Homepage to open the daily note directly instead of a workspace — you lose the two-tab layout but gain the date rollover. Pick one; they don't combine cleanly.

---

## 2. The layout, and why it's shaped this way

```
Home.md                  <- the map. Start here.
Study Tracker.base       <- the filterable database view
Scratchpad.md            <- working space, disposable
ME BOARDS - Master Topic Index.md
(topic ladder: QBANK\TOPIC OUTLINE.md, outside the vault; course folder names follow it)

Power and Industrial Plant Engineering (PIPE)/                             <- board group (board-subject: PIPE)
Machine Design, Materials and Shop Practice (MDSP)/                        <- board group (board-subject: MD)
Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/  <- board group (board-subject: MESL)
Other Subjects/          <- curriculum courses outside the board groups: labs, OJT, Project Study, Research
  <Course>/              <- the same layout in every course
    N.0 Course Overview.md   <- first file: description, reading-pack list, topic list
    N.1 ..., N.2 ...         <- the reading packs, in study order (formulas in each pack's Appendix A)
    Notes/               <- topic, concept and cross-reference notes, where a course still has them
    Images/              <- every picture
    Reference/           <- book notes, corrections registers

(reviewers and lesson drills for the phone app are not in the vault:
 they live in QBANK\QBank App\study\<course>\)

_templates/              <- skeletons for new notes
(old versions and the retired primers go to Desktop\ME REVIEW\_Archive, not into the vault;
 the tutor projects are in Desktop\ME REVIEW\TUTORS)
```

The group folders are named in full. Year and semester are not folders: every note has a `semester` property, so the Study Tracker (and Notion later) can sort by either.

---

## 3. Frontmatter is the filing system

Folders are for browsing. **Properties are what actually organise this vault**, because they're what `Study Tracker.base` filters on.

Every note carries:

| Field | What it holds |
|---|---|
| `type` | `reading-pack`, `element`, `reference`, `index`, `formula-sheet`, `concept-notes` |
| `area` | Group folder name, in full (`Power and Industrial Plant Engineering`, `Machine Design, Materials and Shop Practice`, `Mathematics, Engineering Economics and Basic Engineering Sciences`, `Other Subjects`). The course name goes in `subject`. |
| `semester` | Year and semester in the curriculum, e.g. `3rd Year - 2nd Semester` |
| `topic` | The chapter-level subject |
| `subtopic` | A list. What's actually inside. |
| `source` | Which deck, book, or reviewer it came from |
| `status` | `unread` → `reviewing` → `solid`, or `reference` for lookups |
| `board-subject` | Which board group it sits under: `MESL`, `PIPE` or `MD` |
| `days` | Reading packs only: how many sittings it's built for |

The tracker reads `board-subject` first and only falls back to the folder name, so a correctly tagged note is grouped right wherever it sits.

The practical consequence: **if you add a note without frontmatter, it becomes invisible to the tracker.** It'll still be in the folder, still turn up in search, but it won't appear in any view. That's the one failure mode of this setup.

So use a template. Ctrl+P → `Insert template` → pick `Reading Pack` or `Plant Element`. The fields come pre-stubbed and you fill them in.

---

## 4. Using the Study Tracker

Open `Study Tracker.base`. Six views along the top:

| View | What it answers |
|---|---|
| All material | What exists, grouped by subject area |
| Not yet read | What to pick up next |
| In progress | What you've started and abandoned |
| Reading packs only | Sorted by days, so you can match a pack to the time you have |
| Plant elements | The component notes on their own |
| By subject area | Card view, for browsing rather than filtering |

The tracker is only as honest as the `status` fields. **Update `status` as you go** — change `unread` to `reviewing` when you start something, `solid` when you could answer board questions on it cold. If you don't, "Not yet read" stops meaning anything within a week.

---

## 5. Daily navigation

| I want to... | Do this |
|---|---|
| Jump to any note by name | Ctrl+O, type part of the title |
| Search the full text | Ctrl+Shift+F |
| Get back to the map | Click Home in bookmarks, or Ctrl+O → `Home` |
| See what links to this note | Open the Backlinks pane (right sidebar) |
| Find what to study next | Study Tracker → *Not yet read* |
| Write a formula fast | Latex Suite snippets — `ffr` → fraction, `->` → arrow, `sr` → square root |
| Make a new note in the right place | Right-click the target folder → New note, then insert a template |

Bookmark `Home.md`, `Study Tracker.base`, and the course overviews you use most (Ctrl+P → `Bookmark current file`). Those four cover most navigation.

---

## 6. Adding new material

1. **Pick the group and course.** Board courses go in their group; other curriculum courses in `Other Subjects`.
2. **Put it in the right part of the course folder:** reading packs straight in the course folder (numbered `N.x Title`), other notes in `Notes/`, pictures in `Images/`, book notes in `Reference/`.
3. **Insert the template** and fill the frontmatter. Don't skip this.
4. **Link it from the course's `N.0 Course Overview`** so it's reachable by hand, not just by search.

On images: attachments now land beside the note that uses them. Embeds are wikilinks (`![[name.png]]`), which Obsidian resolves by filename across the whole vault, so moving a note doesn't break its pictures. **The exception is the 3-Day Steam pack**, which uses relative `images/` links — that note and its folder must move together or the figures break.

---

## 7. Known issues, deliberately left in place

- **`Steam Power Plant Components - 3 Day/` uses relative `images/` links**, unlike every other note, which uses wikilink embeds. That note and its folder must move together or the figures break. Its `README_DELIVERY_NOTE.md` is also stale: it instructs you to extract a zip you already extracted, and the 49 images are present.
- **A source-deck contradiction is flagged in the 3-Day pack, section 2.5.2.** The deck's condenser vacuum-efficiency formula doesn't match how its own worked example computes the same quantity two slides later. The pack gives both and argues for one. Worth settling before the exam rather than during it.
- **Old versions live in `Desktop\ME REVIEW\_Archive`** (since 2026-11-19), not in the vault. Nothing has been deleted. Clear `_Archive` yourself once you've confirmed you don't want anything back.
- **The Week 1 primer notes are outdated and carry no frontmatter.** All nineteen are therefore invisible to the tracker. Left as-is deliberately; they are not a current entry point.
