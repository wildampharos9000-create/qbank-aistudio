# 03. Skills, helpers, plugins and connectors: what they do and how to port them

The project's way of working is packed into **7 skills** (method files with scripts) and **8 helpers** (subagents that do long work in a fresh context and report back briefly). Claude also leaned on a few **connectors and plugins**. This file lists each one, its logic, and how Antigravity gets the same thing on the PC and in its cloud project.

## 1. Master copies and installed copies

| What | Master copy (edit here only) | Claude Code reads | Antigravity reads |
|---|---|---|---|
| Skills | `QBANK\QBank App\skills\<name>\` (`SKILL.md`, `scripts\`, `references\`) | `C:\Users\mqrkd\.claude\skills\` (PC); `QBANK\.claude\skills\` (cloud, in Git) | the master folder directly, through `.agents\skills.json` |
| Helpers | Claude: `QBank App\agents\*.md`; Antigravity: `QBank App\agents-antigravity\*.md` | `C:\Users\mqrkd\.claude\agents\` (PC); `QBANK\.claude\agents\` (cloud) | `Desktop\ME REVIEW\.agents\agents\` (PC); `QBANK\.agents\agents.json` points at `QBank App/agents-antigravity` (cloud) |
| Discovery files | | | PC: `Desktop\ME REVIEW\.agents\skills.json`; cloud: `QBANK\.agents\skills.json` = `{"entries":[{"path":"QBank App/skills"}]}` and `QBANK\.agents\agents.json` = `{"entries":[{"path":"QBank App/agents-antigravity","exclude":["README.md"]}]}` |

Rule: change a skill or helper only in its master copy, then run the sync scripts, then `git-save.ps1` at once.
- `tools\sync-claude-config.ps1` (and again with `-ClaudeHome "<QBANK>\.claude"`) for Claude's copies.
- `tools\sync-antigravity-config.ps1` for Antigravity's PC copies.
- When a Claude helper (`agents\`) changes, make the same change in its Antigravity twin (`agents-antigravity\`), keeping the Antigravity frontmatter. The two sets were last aligned on 2026-11-27. Antigravity edits never touch `QBank App\agents\*.md` (Claude's masters), and the other way round.

## 2. Porting checklist for Antigravity

### On the PC (`Desktop\ME REVIEW` workspace)
1. Open `Desktop\ME REVIEW` as the workspace (not `QBANK` alone), so `AGENTS.md`, `CLAUDE.md`, `.agents\`, `READINGS`, `SOURCES` are all reachable.
2. Check `.agents\skills.json` lists `QBANK\QBank App\skills` so all 7 skills are found. Check `.agents\agents\` holds the 8 helper files; if not, run `powershell -ExecutionPolicy Bypass -File "QBANK\QBank App\tools\sync-antigravity-config.ps1"`.
3. Smoke test, as on 2026-11-26: ask `qbank-runner` for a card count (direct) and ask `qbank-coder` to have `qbank-runner` run `test-logic.js` (nested). Both passed then.
4. Paste the updated text in `PC-RULEBOOK-UPDATES.md` into `Desktop\ME REVIEW\AGENTS.md` (PC-only file).
5. Keep `commandExecutionPolicy: auto` on the helpers (John runs with permission prompts off; anything that fixes a problem is done without asking, within the safety rules).

### In Antigravity's cloud project ("QBANK REMOTE")
1. Clone `wildampharos9000-create/qbank`. `QBANK/.agents/skills.json` and `agents.json` already point at the skills and the Antigravity helpers.
2. The helper files name PC paths (`C:\Users\mqrkd\Desktop\ME REVIEW\QBANK\...`). In the cloud, read them as the same folders inside the clone, and use `python3` for `py`.
3. Follow the repository `AGENTS.md` (cloud rules): own branch, outputs only under `_CONTEXT/cloud-results/<job>/`, pull request when done, never edit `bank/`, `notes/`, `app/`, `sync/`, never create `.xlsx`, Drive read-only, no sync or builds.
4. No workbook, no `SOURCES`, no `READINGS`, no Gemini key in the cloud. Scripts that need the workbook (`topic_brief.py`, `add_cards.py --apply`, `apply_verdicts.py --apply`) do not run there; read `bank/*.json` instead and leave check-only outputs for the PC.
5. Sources: read them from the Google Drive copy of `ME REVIEW` (Computers > My Laptop > Desktop > ME REVIEW). Very large PDFs cannot be pulled (Hibbeler Fluid Mechanics is 189 MB); look first for `.pdf.txt` text layers under `SOURCES/To extract/_READ/` on Drive.

### Model tiers (Claude to Antigravity)

| Role | Claude | Antigravity |
|---|---|---|
| Main session: plans, settles disputes, writes the workbook, updates records | Opus | your strongest model (`pro`) |
| Accuracy work where a mistake reaches the bank: `qbank-extractor`, `qbank-checker` | Sonnet, effort high | `pro` |
| Writing and judging: `study-writer`, `qbank-coder`, `qbank-mapper`, `qbank-textbook` | Sonnet, effort medium | `flash` |
| Running and counting: `qbank-runner`, `qbank-sorter` | Haiku, effort low | `flash_lite` |

Antigravity helpers may delegate further (`invoke_subagent`, always `Workspace="inherit"`, never `branch` or `share`, never two helpers on the same file or work folder). Claude's helpers did not nest. Preloaded skills differ: Claude's frontmatter preloads skills (`skills:`); Antigravity helpers are told in their body to read the skill's `SKILL.md` first. Keep that line when editing them.

## 3. The 8 helpers

| Helper | Step | Loads | Writes | Reply limit |
|---|---|---|---|---|
| `qbank-sorter` | 1. Sort what waits in `SOURCES\To extract` (runs `intake.py`, Gemini `--map-only` for files under 100 pages); label review / lesson / mixed with subject and counts | | `SOURCES\To extract\_READ\SORT.md` only | short |
| `qbank-textbook` | 1b. Big books (100 to 500+ pages): Gemini maps every page, helper spot-checks against page pictures, writes `PLAN.md` (which page ranges go to extractors, which to writers, mode A or B, drill-subject flag) | | `_READ\gemini\<book>\` only | short |
| `qbank-mapper` | 2. Topic maps (`MAP.md`), missing topics; topic-tagging decisions (Y / K / C) | topic-tagging | map file, tag work folder; check only | short |
| `qbank-extractor` | 3a. Cards from one source chunk (30 to 50 pages or 40 to 50 items); every key solved in Python | question-extraction, card-builder | `cards.json` in a work folder; check only | short |
| `qbank-checker` | Verification of one 40-card page: question first, then key | verification | `verdicts.txt` in a work folder; check only | 12 lines, no card text |
| `study-writer` | 3b. One reading pack (plus lesson drill and Markdown copy for the 4 drill courses); starts from a Gemini draft; runs declauding | reading-pack-builder, declauding | vault notes, `study\` drills | short |
| `qbank-coder` | App and tool code from a clear spec; runs lint, build, tests | | app code, tests | short |
| `qbank-runner` | Lint, build, tests, audits, counts, git status, log tails | | nothing | a few lines |

How the main session uses them (from `CLAUDE.md`): plan, hand out independent jobs in parallel (one message, several calls), give each helper its own file or page, ask for short reports (never full tables or card text), read each report and its check output, then apply results to the workbook **one at a time** with the scripts. Small jobs of a few tool calls stay in the main session; a helper starts with an empty memory, so it only pays off for long or parallel work. 2 or 3 extractors or writers at a time, not more (a usage limit hitting big running jobs lost the most work).

John insists on these project helpers (2026-11-29): reading packs go to `study-writer`, checks to `qbank-checker`, code to `qbank-coder`, runs and counts to `qbank-runner`, never to generic agents. In the cloud, `study-writer` cannot read Drive itself, so the main session stages the source text into a local work folder first.

## 4. The 7 skills, and the logic inside each

Full method is in each `SKILL.md`; this is the logic in short. Domain rules they share are in `04-DOMAIN-RULES.md`.

1. **`verification`** (renamed from `answer-verification` on 2026-11-25; the rename is finished everywhere, never ask John to remove or upload anything for it). Two jobs per card, in order: (1) verify the question: complete, one reading, consistent, hidden assumptions named, still current under today's codes; repair or minimally reword a loose stem, or mark `UNKNOWN [question defect]` / `[stem incomplete]`, or quarantine a stem fused from two questions; (2) verify the key against the question as settled. The check is built per card from what governs its answer (computation, definition, code or law, table, convention, typical value, figure, named fact), with `references\check-kinds.md` as an open list. All arithmetic in one Python file per 40-card page. Disputes settled by web lookup with the source named in Basis. UNCHECKED only when no source settles it. Flow: `pick.py` -> `verdicts.txt` -> `apply_verdicts.py` check -> main session applies.
2. **`question-extraction`**: second filter after `intake.py`. `queue.py` worksheet -> decide each item in `decisions.txt` (dup / new; picture check unless a number problem with printed key, no warning, no figure, and Python matching the key to 3 significant figures) -> solve all in `calc.py` -> `to_cards.py` -> `add_cards.py` check, then `--apply` -> disagreements to `OPEN.md` for verification -> move source to `SOURCES\DONE\` -> closing check -> log in `extraction.md`.
3. **`card-builder`**: new cards written from a lesson or to fill thin topics. Board style, graded CONFIRMED / UNCHECKED with Basis, filed under `TOPIC OUTLINE.md`, written with `add_cards.py`. Textbook worked examples go into packs, never cards; only exercises with printed answers become cards.
4. **`topic-tagging`**: second filter after `classify.py`. Decide every suggestion line Y (take), K (keep as is, stop asking), C (both wrong, file here); hand-file blank or off-outline cards; `apply_tags.py` check, then `--go`; `review.py check` count must not go up. App edits are authoritative and never moved. Note: the skill text says outline additions need John's yes, but the newer rule (DECISIONS 2026-11-26) is to expand `TOPIC OUTLINE.md` automatically for a genuine missing topic and report it. Follow the newer rule.
5. **`reading-pack-builder`**: the one writing skill in use. Lesson pack shape (continuous) by default; day mode, subject page and note tree only on request (in `references\`). Mode A textbook-anchored or Mode B fragment-assembled (`_CONTEXT\CONTENT-TYPES.md`). Required parts: numbered sections, definition blocks, worked examples checked in Python, figures (every teaching diagram extracted or redrawn; lint fails a pack with none), self-checks, `## Board-Exam Solving Guide (Under 3 Minutes)` (Spot it, 3-Minute Steps, Traps and conventions, Sanity check; mirrored into `drillbank\<id>.json` `solvingGuide`), Appendix A formula sheet, Appendix B board traps, Appendix C source index. Citations by page are required (Mode B packs with no paged source carry one accepted lint error, "no slide/page citations found", and cite chapters only, never invented pages). Then lint, declauding, file, update the Course Overview, `writing_ladder.py`.
6. **`reviewer-builder`**: on hold until next semester. Its drill format is still the reference (`reading-pack-builder\references\drill-format.md` now holds it).
7. **`declauding`**: run on every piece of prose another person reads (packs, reports, Basis lines, PR text). Targeted edits, not full rewrites (John, 2026-11-24). Removes model-sounding habits: em dashes, staged reveals, verdict headers, "not X, but Y", forced triples, aphoristic closers. After the pass, check that no number or formula changed. This came from a Claude Code plugin (version 0.13.0); the copy in `QBank App\skills\declauding` is complete without the plugin (its plugin-only hook was left out), so Antigravity loses nothing.

## 5. Plugins, connectors and accounts the project uses

| Thing | Used for | Antigravity equivalent |
|---|---|---|
| **Notion** connector | Roadmap page (read at start, tick at end), cloud Handoff page, John's Agent Operating Guide (v0.0.6), John's skills store | Connect Notion to Antigravity (MCP) or ask John to tick boxes; the roadmap is the shared task list for every AI |
| **Google Drive** connector | Reading the synced `ME REVIEW` copy from the cloud: source books, Gemini maps, `PLAN.md` files, a workbook copy | Antigravity cloud mounts Drive; same read-only rule |
| **GitHub** | `qbank` and `qbank-aistudio`; cloud work arrives as pull requests | Antigravity cloud clones the repo; on the PC, Git through `git-save.ps1` |
| **Gemini API (free key)** | `gemini_parse.py`, `gemini_draft.py` | Same scripts, same key file on the PC |
| **Claude Project (cloud)** | Cloud threads with `_CONTEXT/claude-project-setup/PROJECT-INSTRUCTIONS.md` as instructions | Antigravity's "QBANK REMOTE" project with the repository `AGENTS.md` |
| **Figma** | Old screen designs ("QBank app screens", light mode) | Optional; no current work needs it |
| **Google AI Studio** | Writes UI code for `qbank-aistudio` | Unchanged; Antigravity writes the approach docs |
| Claude account skill zips | `QBank App\skills\*.zip` for the Claude web app | Not needed by Antigravity |
| Claude-only plugins (study-desk, humanizer, design and so on in John's account) | Not part of this project | Nothing to port |

## 6. What does not port, and how to cover it

- **Claude's memory store.** Exported in full to `07-CLAUDE-MEMORY-EXPORT.md`. From now on, standing rules go to `DECISIONS.md` and, for the other tool, under "Notes for the other tool" in `HANDOFF.md`. Claude's PC memory folder is `C:\Users\mqrkd\.claude\projects\C--Users-mqrkd-Desktop-ME-REVIEW-QBANK\memory\`: read it if useful, never edit it.
- **Claude's helper `effort` setting.** Antigravity has model tiers instead; the table above maps them.
- **Claude's progress checklist and decision cards.** Antigravity reports progress as bare percentages in 10% steps (John's rule) and asks decisions in plain words, one question at a time, with a recommendation.
