# Prompt for the cloud session: Job 1 decisions, question-first recheck, Job 4 fix

Paste everything below the line into the cloud session. Written 2026-11-25 by Claude Code.

---

John has settled the open decisions from your Jobs 1 and 4. The `verification` skill changed on 2026-11-25: every card now gets a **question check before the key check**. Your Job 1 ran under the old key-only rules, so this prompt wraps the decisions and a question-first recheck of those cards. Two jobs, in order. Stop after each and wait for John to say "next".

## Start

1. Work on top of the branch `claude/project-thread-xsbmlg`. Say which branch you are on.
2. Rules from the earlier prompts still apply: no access to John's PC, the workbook, `SOURCES\` or any Gemini key. `bank/`, `notes/`, `app/`, `sync/` are read only. No `.xlsx`. Delete and rename nothing. No sync, publish or build scripts, no scheduled tasks, no pull request or merge. Do not edit `HANDOFF.md`, `OPEN.md`, `START-HERE.md`, `DECISIONS.md` or the logs. Calculate in Python files, never in prose. Plain, short writing, no filler. Report in at most 10 lines.
3. Read first: `QBank App/skills/verification/SKILL.md` (new, read it fully; its two jobs are "verify the question" then "verify the answer"), the header of `QBank App/skills/verification/scripts/apply_verdicts.py`, and your own `_CONTEXT/cloud-results/key-check/summary.md`.
4. Remember `bank/` still shows the state before your Job 1 verdicts: John's PC has not applied them yet. Where a card's verdict already exists in `key-check/verdicts.txt`, your new block for that id **replaces** the old one. Write the new file `key-check-v2/verdicts.txt` in full (old blocks that stay unchanged are copied in), so John applies one file, not two.

## Job 8: question-first recheck of the Job 1 cards, with John's decisions

Folder: `_CONTEXT/cloud-results/key-check-v2/`. Scope: every card in `key-check/ids.txt`, plus the twins named below. For each card, run the skill's order: (1) is the question complete, one reading, consistent, free of hidden assumptions, still current; settle what it asks; (2) check the key against the question as settled. Solve numbers in `calc.py` (one printed line per card). Look up disputed facts on the web and name the source in `basis`. Never reword just to match a key; change only what makes the question answerable, keeping the source's numbers and difficulty. Any change to stem or options needs `corrected`, `rewritten`, `restored`, `completed`, `reworded` or `clarified` in `grade:`.

John's decisions, which apply the skill:

1. **Condenser-water family (5 cards):** keep the source reading (all compressor work counts as heat to the condenser, 14.75 kg/s). Reword each stem minimally so it states that reading, grade `checked; stem reworded to one reading`, and keep the keys the source prints. Reverse your earlier rewrite on ALCO PIPE Refresher 46 as you proposed. Name the other reading (35% skipping the condenser, 14.00 kg/s) in `basis` of one card as the reason for the rewording.
2. **MDSP IBONG 1030:** accept 3550 kPa only if you recompute it from the complete stem (back-solve if needed). If it only matches the twin's printed key, say so and set `UNCHECKED`.
3. **Superheat and COP (PIPE Bank 1980 with twins 2056 and 3098):** the stem names no refrigerant, so it is loose, a question defect. Try to repair it: if the source or the options show the intended refrigerant or condition, reword the stem to name it and settle all three cards to the same key. If you cannot, set all three `UNCHECKED` with `[question defect]` in `grade:` and the missing condition in `basis`. The three cards must end consistent and cite each other.
4. **AERC Problem Sets 305:** key `D` only (the stem says clockwise, one reading). Basis names the convention.
5. **MDSP IBONG 1072, 1218, 1329 (stainless-steel density, 7.7 to 7.8 g/cm³):** accept the new keys only if every option stays distinguishable across that whole range; write the density assumption into `basis`. If two options overlap inside the range, set `UNCHECKED` with the assumption named.
6. **The two clashes:** Refresher Set 9 #5 against IBONG PIPE 264 (total power versus power per wheel), and MD Problems 3 #155 against MDSP IBONG (318 s versus 360 s). First settle what each stem asks; the pairs may be two readings of a loose question. Settle both cards of each pair together, with the same rule as above, citing each other. If the web or computation cannot settle one, set both `UNCHECKED` and name the reading that differs.
7. **AERC Day Exams 2 #107:** write no verdict for the filing; a verdict cannot change a topic. List it in `summary.md` under "for the card editor".

For every other card in `key-check/ids.txt`: do the question check you skipped before. Most will stay as in Job 1. Report only where the question check changed the outcome (loose question reworded or named, stem restored, key now different).

Output in `key-check-v2/`: `verdicts.txt` (full replacement file, `apply_verdicts.py` format), `ids.txt`, `calc.py`, and `summary.md` with: counts (confirmed unchanged, key changed, stem reworded, text corrected, set UNCHECKED, quarantined), a table of what changed from `key-check/` and why (one line per card), the "not found" and "needs source" lists carried over, and what John must still decide. Add a section to `REPORT.md`. Write `basis` lines in plain prose, about 250 characters, 400 at most when the question check found something.

## Job 9: Job 4 fix (card counting and three out-of-date tests)

John says yes to the fix you proposed in `test-failures.md`. Make exactly that and nothing else:
- The four-line fix in the app's counting code so the Topics header counts each card once (25 Power Plant cards are filed under two subtopics and were counted twice; the header should show 24,539, not 24,564).
- The updated versions of the three out-of-date tests.
Work only in the files `test-failures.md` names. Run the test files you can run from repository data alone (the drill-answers check, for example) and say which tests you could not run because they need the workbook or a rebuild of app data. Do not run `build-data.js` or any sync. Commit separately from Job 8 and add a section to `REPORT.md`: the files changed, the lines changed, which tests were run and their results. John's PC will run the closing sequence (lint, build, tests) before anything reaches the phone.

## After the jobs

Do not apply anything yourself. In `REPORT.md` give the order John's PC should use: first `key-check-v2/` (replaces `key-check/`; `pick.py --ids-file` on its `ids.txt`, then `apply_verdicts.py`, which makes a backup; the three "problem solving" cards that become direct-answer cards need two apply passes, as you noted), then the Job 9 code change followed by build and tests.
