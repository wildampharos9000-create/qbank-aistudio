# QBank (slim copy for Google AI Studio)

This is a trimmed, read-only copy of the private `qbank` repository, made on 2026-11-28 and refreshed from `qbank` on 2026-12-09, so it fits under Google AI Studio's 1000-file limit. It holds about 400 files. Nothing here is synced back; make real changes in the full `qbank` repository.

## What is included

- `bank/`: every card, one JSON file per subject area
- `TOPIC OUTLINE.md`, `TOPIC RULES.json`, `CLAUDE.md`, `AGENTS.md`, and the original README (`README-original.md`)
- `_CONTEXT/`: start-here, decisions, handoff, roadmap and log files, plus the `summary.md` of each cloud job and `cloud-results/REPORT.md`
- `QBank App/`: app screens (`web/`), PC tools (`tools/`), skills, agents, the card editor, Android source files and the small config files
- `.claude/` and `.agents/`: the skill and helper definitions
- `notes/`: the root pages (Home, Master Topic Index, Topic Web Roadmap) and each course's Overview page. The reading packs themselves are bundled in the app: `app/src/main/assets/notes/`

## What was left out

- The full Obsidian notes copy (about 1,350 more reading packs and images)
- `app/`: the built phone app (about 1,100 generated files)
- Cloud job working files (verdict lists, id lists, calculation scripts); only the summaries are kept
- `QBank App/` bulk folders: `verification/`, `wiki/`, `study/`, `drillbank/`, `tmp/`, `audit/`, `android/`, `reskin-preview/`, `drafts/`, vendored libraries in `web/lib/`, and `package-lock.json`
- `Reports/`, `sync/`, `audit/` at the top level
- All images, fonts and binary files
- Any file with "token" or "key" in its name (secret files were never in the repository anyway; this also drops a few study files about machine keys)
