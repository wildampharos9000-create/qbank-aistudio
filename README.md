# QBank (native Android)

> **Working on this app? Start with [docs/BRIDGE-PLAN.md](docs/BRIDGE-PLAN.md).** It lists what is still missing compared with the original web app, the design direction, and the phases to carry out in order. Do one phase at a time.

This is an offline-first review app for the Philippine Mechanical Engineering board exam. It has question cards with spaced repetition, reading packs, and drills with fresh numbers. The code is Kotlin and Jetpack Compose (`app/`).

- Study content in `app/src/main/assets/` is refreshed from the main `qbank` repository with `python3 tools/sync_from_qbank.py /path/to/qbank`.
- `qbank-slim/` is a read-only reference copy of the main repository, including the original web app (`qbank-slim/QBank App/web/`).
- `docs/AI-STUDIO-SYSTEM-PROMPT.md` holds the suggested system instructions for Google AI Studio.
