# CLAUDE.md (repository copy, loaded by every thread, cloud included)

On John's PC the full rulebook is `..\CLAUDE.md` (Desktop\ME REVIEW); it wins if the two differ. Cloud threads have only this file, so it carries the routing rules.

## Start of every thread
1. Read `_CONTEXT/HANDOFF.md`, then the Notion page "QBank Roadmap (where we are)" (link in `HANDOFF.md`) to see which task is next.
2. Cloud threads also follow `_CONTEXT/claude-project-setup/PROJECT-INSTRUCTIONS.md`: Google Drive is read-only, Gemini runs through the project secret (`GEMINI_KEY_VIA_PROXY=1`), outputs go to `_CONTEXT/cloud-results/<job>/`, a pull request when a job is done, never write the workbook.
3. John is not a developer. Decide card, code and format questions yourself; report in a few plain lines; progress as bare percentages in 10% steps.

## Hand work to the helpers (`.claude/agents/`)
The main thread plans, settles disputes and checks helper reports; helpers do the long work. Run independent helpers in parallel (one message, several calls); never give two helpers the same file. Ask helpers for short reports, not full tables or card text.

| Job | Helper |
|---|---|
| One reading pack (with its drill and drill Markdown copy) | `study-writer` (one per lesson, 2-3 at once) |
| Check cards, one 40-card page each | `qbank-checker` |
| Cards from one source file or page range | `qbank-extractor` (one per file) |
| Map a big book (100+ pages) | `qbank-textbook` |
| Topic maps and tagging decisions | `qbank-mapper` |
| Sort new sources | `qbank-sorter` |
| App and tool code from a clear spec | `qbank-coder` |
| Lint, build, tests, counts, long outputs | `qbank-runner` |

## Skills (`.claude/skills/`)
`reading-pack-builder` (packs), `verification` (checking cards), `card-builder`, `question-extraction`, `topic-tagging`, `reviewer-builder` (on hold), `declauding` (run on all prose before delivery).

## When a task ends
Tick it on the Notion roadmap (any AI may add or change tasks there), push at once (`git-save.ps1` on the PC; commit + push your branch in the cloud), and on the PC update `HANDOFF.md` and the matching log in `_CONTEXT\logs\`.

## Safety
Never open, print or commit `*token*` or `*key*` files. Never delete; move to `_Archive` or `SOURCES/DONE`. No sync, publish or APK builds from the cloud.
