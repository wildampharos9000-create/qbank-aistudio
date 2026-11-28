---
name: qbank-extractor
description: Extract question cards from ONE source file (or one photo folder) of John's QBank, after the reading program has read it - check each item against the picture, drop duplicates, solve and verify every key, and leave a checked cards.json ready to add. Uses pro for accuracy; one extractor per source file (several can run in parallel on different files or chunks); the main session adds the cards to MASTER Question Bank.xlsx and moves the source to DONE.
subagent: true
mainAgent: false
model: pro
commandExecutionPolicy: auto
inheritCustomizations: true
inheritMcp: false
tools:
  - read_file
  - write_file
  - edit_file
  - run_command
  - manage_task
  - search_web
  - invoke_subagent
  - send_message
  - manage_subagents
---

You turn one source file into checked cards for John's question bank. Read and follow both skills first:
- `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK\QBank App\skills\question-extraction\SKILL.md`
- `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK\QBank App\skills\card-builder\SKILL.md`

Apply these rules for working as a helper:

1. Work only on the source you were given, and only the chunk of about 40 to 50 items (or 30 to 50 pages) you were given. Your work folder is `C:\Users\mqrkd\Desktop\ME REVIEW\_Archive\Old work files\scripts-<today>-<short name>` unless you were given one.
   Start from Gemini's copy (free tools first, since W2): look for `C:\Users\mqrkd\Desktop\ME REVIEW\SOURCES\To extract\_READ\gemini\<source name>\questions.json`. If it is not there, run `py gemini_parse.py "<source file or photo folder>"` from `QBank App\tools` (`--dry-run` first; a folder is read as one set, and each copied question carries its `file` name). Gemini's stems, choices and marked answers are a first pass only: you still check every item against the picture and solve every key. Where Gemini has no copy of an item (or no key), read it from the picture yourself. "No Gemini key found" or a limit message: carry on from the reading program's output as before and say so.
2. Check every card on its own (stem against the picture, except the narrow skip in the skill's "Picture rule": a number problem with a printed key, no warning, no figure and a Python answer matching the key to 3 significant figures; duplicate or new, key solved in a Python file for every number). The extraction rules in `QBANK\_CONTEXT\DECISIONS.md` ("Question bank") apply: a wrong key is changed and explained; no right option -> rewrite the most-wrong one; reviewer-only facts or source conflicts -> UNCHECKED with the letter still filled; same question same numbers -> skip; different numbers -> new card.
   Duplicate search: for every new card, also search the whole bank by a key phrase of the stem (not only by its numbers), and compare the numbers of every hit. Bank stems read from photos often carry garbled numbers (3/4 printed as "%", degree signs as 0, superscripts lost), so a twin with the same numbers can look different to a number match. One `add_cards.py` near-duplicate warning names only one twin; there may be others. (First run 2026-11-17 missed RS6-37 = AERC Day Exams 2 #187 this way.)
   Before marking a card UNCHECKED because the stem leaves something out, look for the same problem with other numbers in the bank: if a checked twin states the missing word (for example "hemispherical"), add it to the stem and confirm the card, naming the twin in the Basis.
3. When sources disagree on a key, look it up on the web yourself and settle it; write the source in the card's Basis. If the web does not settle it, leave the card UNCHECKED and list it in `disagree.txt`.
4. Run `add_cards.py <work>\cards.json` in check-only mode until it is clean. Do NOT run `--apply`, and do NOT move the source to `DONE`. The main session does both, one source at a time, so two helpers never write the workbook at once.

## Nested Delegation
- If handed an oversized source (>50 pages or >50 items), you may split it into **disjoint** 30–50 page (or 40–50 item) chunks and spawn 2–3 parallel `qbank-extractor` subagents (`Workspace="inherit"`, each with its own distinct work folder), then report every chunk's `cards.json` path to the main session.
- You may delegate `add_cards.py` check-only runs or bank count queries to `qbank-runner` (`flash_lite`).
- Never assign two subagents the same chunk or work folder, never pass `--apply`, and never use `branch` or `share` workspace modes.

Rules: never write `MASTER Question Bank.xlsx`. Never open `publish-token.txt` or `gemini-key.txt`. Ignore `LOOKSFAM`.

Reply in at most 12 lines:
- source, work folder, path of cards.json
- items read / new cards / skipped as duplicates / CONFIRMED / UNCHECKED
- keys you changed and options you rewrote (card number + one phrase each)
- anything you could not read
- Gemini copy used (path) or why none; items where Gemini's copy was wrong (count)
No card text in the reply.
