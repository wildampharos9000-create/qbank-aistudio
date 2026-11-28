# Antigravity Custom Subagents (Helpers)

These are the Antigravity custom subagent definitions (`agents-antigravity/*.md`). They mirror Claude Code's 8 helpers in `QBank App\agents\` (which stay untouched for `tools\sync-claude-config.ps1`) and adapt their YAML frontmatter, model tiers, tool allowlists, and nested delegation rules for Antigravity.

They are synced into `Desktop\ME REVIEW\.agents\agents\` via `QBank App\tools\sync-antigravity-config.ps1` (just like `sync-claude-config.ps1` does for Claude Code), while all 7 skills in `QBank App\skills\` are auto-discovered directly via `.agents\skills.json`.

The main session plans, decides disputed points, writes `MASTER Question Bank.xlsx` one helper result at a time, and updates `_CONTEXT` and Notion. Helpers work in their own fresh context (`Workspace="inherit"`) and send back short reports.

| Helper | Model tier | Can delegate further? | Pipeline step | Writes |
|---|---|---|---|---|
| `qbank-runner` | `flash_lite` | No (leaf worker) | lint, build, tests, audits, counts, log reading | nothing |
| `qbank-sorter` | `flash_lite` | Yes (`qbank-runner`, parallel `qbank-sorter`) | 1. sort waiting files (`intake.py`, Gemini `--map-only` <100 pp) | `SOURCES\To extract\_READ\SORT.md` only |
| `qbank-textbook` | `flash` | Yes (`qbank-textbook`, `research`, `qbank-runner`) | 1b. big mixed books (100–500+ pp): Gemini map, spot-check, `PLAN.md` | `SOURCES\To extract\_READ\gemini\<book>\` only |
| `qbank-mapper` | `flash` | Yes (parallel `qbank-mapper`, `qbank-runner`) | 2. map topics (`TOPIC OUTLINE.md`), topic-tagging decisions (check-only) | `MAP.md`, tag work folder (check only) |
| `qbank-coder` | `flash` | Yes (`qbank-runner`, `research`, parallel `qbank-coder`) | app and tool code changes + closing checks | app code, tests |
| `study-writer` | `flash` | Yes (`qbank-runner`, `qbank-checker`, parallel `study-writer`) | 3b. reading packs + lesson drills (4 priority courses), `declauding` | vault notes (`READINGS\`), `study\` drills |
| `qbank-extractor` | `pro` | Yes (parallel `qbank-extractor`, `qbank-runner`) | 3a. extract cards from one source chunk, solve keys (check-only) | `cards.json` in a work folder (check only) |
| `qbank-checker` | `pro` | Yes (parallel `qbank-checker`, `qbank-runner`) | card verification (question first, then key), one 40-card page | `verdicts.txt` in a work folder (check only) |

## Why these model tiers
- **`flash_lite`** (`qbank-runner`, `qbank-sorter`): cheap and fast for running scripts, counting, sorting, and boiling down long command output.
- **`flash`** (`qbank-textbook`, `qbank-mapper`, `qbank-coder`, `study-writer`): balanced workhorse for reading maps, tagging topics, writing code/tests, and drafting long reading packs with Python checks.
- **`pro`** (`qbank-extractor`, `qbank-checker`): highest reasoning accuracy reserved for work where a mistake could put a wrong answer into `MASTER Question Bank.xlsx`.

## Safety & delegation rules
- **Never write the master workbook from a subagent.** Subagents leave checked `cards.json`, `verdicts.txt`, or tag decision files; the main session runs `--apply` / `--go` one helper result at a time.
- **Always use `Workspace="inherit"`.** Never use `branch` or `share` worktrees because `MASTER Question Bank.xlsx` and `SOURCES\` are outside Git.
- **Never give two helpers the same file or work folder.**
- **Free tools first:** `gemini_parse.py` and `gemini_draft.py` still run their own free-tier Gemini API calls with daily safety caps.
- **Never touch `QBank App\agents\*.md`** from Antigravity edits — those are Claude Code's master copies.
