# QBank skills: what is here and how they are installed

This folder holds the master copies of the project's skills (saved to GitHub with
the rest of `QBANK`). Updated 2026-11-15, edit list batches E1 and E2.

## The skills

| Skill | Job | State |
|---|---|---|
| `reading-pack-builder` | Long teaching notes: lesson packs (continuous or by days), subject pages, note trees for a book | W6 (2026-11-19): the one writing skill in use; also makes each pack's lesson drill and Markdown copy (`scripts\drill_to_md.py`), in curriculum order. Rewritten 2026-11-15 (E1). Merges the old reading-pack-builder, article-page-creator and primer-builder. |
| `reviewer-builder` | Short reviewer notes, formula sheets and lesson drill files for the Review tab | New 2026-11-15 (E1). Replaces study-material-builder. **On hold until next semester** (W6, 2026-11-19): only reading packs are written now; its drill format is still the reference. |
| `card-builder` | New cards written into the master workbook | New 2026-11-15 (E1). Replaces anki-deck-builder (the app replaced Anki). |
| `question-extraction` | Cards read out of source files | Rewritten 2026-11-15 (E2): second filter after the reading program (`tools\intake.py`); writes through card-builder's `add_cards.py`. |
| `verification` | Verifying cards in the bank: the question first, then the key | Renamed and widened 2026-11-25 from `answer-verification` (old copy in `_Archive\skills-before-2026-11-25`): checks that each question is sound and readable one way, then the key against it; the check is built per card from what governs its answer (`references\check-kinds.md`, an open list). Same scripts: picks only the cards to check, 40 per page, short Basis. |
| `topic-tagging` | Subject Area / Topic / Subtopic and card type | Rewritten 2026-11-15 (E2): second filter after the classifier (`tools\classify.py`); writes through its apply step. |

The document-writing skills run the `declauding` skill on their prose before delivery;
the three bank skills run it on the Basis lines they write.
A copy of `declauding` (from the Claude Code add-on, version 0.13.0) sits in `skills\declauding` since
2026-11-24, so helpers and Antigravity can read it; its plugin-only hook was left out. Its scripts run with `py`.

Retired versions (anki-deck-builder, article-page-creator, primer-builder, and the July
question-extraction, answer-verification and topic-tagging, with their old scripts) are
in `_Archive\skills-before-2026-11-15`.

## Where Claude finds them

- **Claude Code on this PC**: copies of all six are in `C:\Users\mqrkd\.claude\skills\`.
  After changing a skill here, copy its folder there again (or ask Claude to). The
  scripts are always run from this folder (`QBank App\skills\...`): they find the bank
  and the app tools by their own location.
- **Claude account (app, Cowork, chat)**: upload the zip files in this folder. The E1
  zips were uploaded on 2026-11-15. The E2 zips (`question-extraction.zip`,
  `answer-verification.zip`, `topic-tagging.zip`) replace the July skills of the same
  names: remove the old ones from the account first, then upload. On 2026-11-25
  `answer-verification` became `verification` (`verification.zip`): remove
  `answer-verification` from the account and upload the new zip. After changing a
  skill, rebuild its zip (forward-slash paths) and upload it again. The description in
  the SKILL.md header must be one plain line with no < or > (a folded `>-` block is
  refused as invalid characters). The bank skills' scripts need the PC; in a chat
  without the PC they serve as instructions only.

## Scripts

- `reading-pack-builder\scripts\pack_lint.py`, `article_lint.py`: pack and subject-page checks.
- `reviewer-builder\scripts\reviewer_lint.py`: reviewer note checks.
- `reviewer-builder\scripts\drill_check.js`: runs a `.drill.json` through the app's own
  drill engine (`web\js\drill.js`) 300 times per problem. Run it from this folder tree
  (it finds the engine by its own location) with `QBank App\buildtools\node\node.exe`.
- `card-builder\scripts\add_cards.py`: checks new cards and appends them to the master
  workbook with a backup.
- `question-extraction\scripts\queue.py` (worksheet from the reading program's output,
  each question beside its closest bank card), `to_cards.py` (decisions to `cards.json`
  for `add_cards.py`), `look.py` (renders a PDF page to read by eye).
- `verification\scripts\pick.py` (cards to check, by ID list, status, sheet or
  audit finding), `apply_verdicts.py` (checks and writes verdicts with a backup).
- `topic-tagging\scripts\review.py` (pages of classifier suggestions or cards to file,
  and a whole-bank outline check), `apply_tags.py` (checks and writes through
  `tools\classify.py`; refuses cards filed in the app).
- The closing tools stay in `QBank App\tools`: `qbank_audit.py`, `qbank_lint.py`.

Python needs `openpyxl` (`pip install openpyxl`); `look.py` needs PyMuPDF, which the
reading program installs.
