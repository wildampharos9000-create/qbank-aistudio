# QBank (native Android)

> **Working on this app? Read [AGENTS.md](AGENTS.md) first (one page: what the app is, what each tab is for, where things are, where the work stands). Then [docs/BRIDGE-PLAN.md](docs/BRIDGE-PLAN.md) and, for Phases 5 to 10, [docs/PHASE-GUIDE.md](docs/PHASE-GUIDE.md).** It lists what is still missing compared with the original web app, the design direction, and the phases to carry out in order. Do one phase at a time.

This is an offline-first review app for the Philippine Mechanical Engineering board exam. It has question cards with spaced repetition, reading packs, and drills with fresh numbers. The code is Kotlin and Jetpack Compose (`app/`).

- Study content in `app/src/main/assets/` is refreshed from the main `qbank` repository with `python3 tools/sync_from_qbank.py /path/to/qbank`. This is a manual step (it does not run by itself). Once the refreshed files are on this repository's `main` branch, installed apps pick them up through Settings › Sync › "Check for new cards and notes".
- `qbank-slim/` is a read-only reference copy of the main repository, including the original web app (`qbank-slim/QBank App/web/`).
- `docs/AI-STUDIO-SYSTEM-PROMPT.md` explains why project rules live in the bridge plan rather than in the AI Studio system instructions.
