---
name: verification
description: Verify cards already in John's MASTER Question Bank.xlsx in two steps - first the question (complete, readable one way, consistent, still current), then the answer (does the key agree with the question as settled) - and record the verdict in Status and Basis, repairing stem, options or key when needed. The check is built per card from what governs its answer, not from fixed card types. pick.py picks 40-card pages, arithmetic runs in Python, apply_verdicts.py writes with a backup. Use to verify or check cards, questions, answers or keys, fix wrong keys or broken stems, work UNCHECKED cards, or settle disputed cards. Replaces answer-verification.
---

# Verification (question and answer)

**The goal.** Every card should end as a question with one factual answer (or an
openly accepted set of answers). When sources, conventions or readings conflict, that
goal decides: keep or make the question answerable and the key factual. Faithfulness
to the source matters only as long as it serves this goal; a printed key is evidence,
never the authority.

A card's trust lives in two columns of `QBANK\MASTER Question Bank.xlsx`, sheet
`Questions`: **Status** and **Basis**. This skill changes them, and the stem, options
and key when they are wrong. (It replaces `answer-verification`, 2026-11-25: a wrong
card is often a wrong or loose question, not only a wrong key.)

## Two jobs, in this order

### 1. Verify the question

Read the card the way a board examinee reads it and settle what it actually asks
before looking at the key. Ask:

- **Complete?** Every number, condition and given the answer needs is in the stem, or
  follows from a standard default that the wording clearly implies.
- **One reading?** Find the words that decide the answer: NOT / EXCEPT, most / least,
  approximately / most nearly, gauge or absolute, per unit of what, ideal or actual,
  rated or actual, initial or final, gross or net, HHV or LHV, which code, law or
  edition, standard conditions, sign and direction conventions, which ton or which
  horsepower. If the wording admits two readings that give different answers, the
  question is loose even when the key matches one of them.
- **Consistent?** The numbers are physically possible; stem and options belong to the
  same question; the options answer what is asked (unit, quantity, form) and differ
  from each other; nothing in the stem contradicts another part.
- **Hidden assumptions?** Name any assumption the intended answer depends on (constant
  specific heat, standard gravity, a particular textbook's convention, a figure that
  is not on the card).
- **Still true?** Codes, laws and standards change. A question built on a superseded
  rule is answered by the current rule, or reworded to name the edition it means.

Outcomes of the question check:

| Finding | What to do |
|---|---|
| Sound | Go to the answer check. |
| Sound, but the answer rests on a convention or assumption | Keep the stem; name the reading in Basis (`Reads "pressure" as gauge, as the stem says "gage"`). |
| Repairable defect (lost number, misprint, cut-off stem, mismatched unit) | Restore or correct it from the source page, a twin, or by back-solving, and say so (`grade: checked; printed text corrected` / `stem restored`). |
| Two valid readings | If the intended reading is clear from the source or the options, make the minimal wording change that leaves one reading (`grade: checked; stem reworded to one reading`). If both readings stay valid and both answers are printed, accept both (`key: B,D`). |
| Not answerable as written and not repairable | `UNKNOWN` with `[question defect]` or `[stem incomplete]`; stem and options from two different questions: `quarantine: <why>`. |

Rewording keeps the source's intent, its numbers and its difficulty; change only what
makes the question answerable. Never reword just to match the printed key.

### 2. Verify the answer

Check the key against the question **as settled in step 1**, not against the source's
habit. The key must agree with what the stem now asks.

- Wrong key: change it and say why. No printed option right: rewrite the most-wrong
  option to the right value and key it. Several right: accept all (`key: B,D`).
  Misprint in an option: fix the text and say so.
- Direct answer cards: fix the printed answer (`set Answer text`).

## Building the check (open-ended)

There is no fixed list of card types with a fixed method each. For every card, decide
**what governs its answer** and check that. One card can need several kinds of check (a
code question with a computation; a definition that depends on a convention).

1. Name what decides the answer: a computation, a definition, a code or law, a
   property table or chart, a convention, a typical value or rule of thumb, a figure, a
   historical or named fact, or something else.
2. Name the evidence that would settle it, and the best authority for that kind of
   claim (see the authority rule below).
3. Get that evidence, and record the result in Basis.

`references\check-kinds.md` lists the kinds met so far, with the evidence that settled
each. It is a starting point, not a boundary. When a card fits none of them, work out
from first principles what would prove its answer right or wrong, use that, and add the
new kind to `check-kinds.md` (one entry: what it looks like, how it was settled, an
example CardID).

## Rules that apply to every card (John's, `_CONTEXT\DECISIONS.md`)

- **Every card gets its own check.** A shared reason tag says where to look, never the
  answer. Same problem and same numbers as a checked twin: cite the twin.
- **All arithmetic in Python**, one `calc.py` per page, one printed line per card (value
  and the option it matches). Never work a solution out in prose.
- **Look it up online.** When sources disagree, or the card rests on a fact you cannot
  recompute, search the web, decide what is factual, and settle it yourself; cite the
  source in Basis. Do not park disputes as "John's call" (John, 2026-11-15).
- **Authority rule** (John, 2026-11-24): textbooks and modern standards win on physics,
  mathematics and property tables; Philippine laws and PRC board definitions win on
  Philippine codes; a genuine convention split is named in Basis, never hidden.
- **Theory keys** change only on a clear rule or definition, or two agreeing sources.
- **UNCHECKED** only when no source settles it; then say in Basis what was searched.
  `UNCHECKED` means "could not verify", never "checked and wrong".
- **Never CONFIRMED on a guess.** If the key rests on a table, rule or figure you could
  not find, leave it UNCHECKED and name what is missing.
- Steam and refrigerant properties: use the values the stem gives; if none, standard
  tables, and say which (a twin's or the reviewer's own table values are acceptable
  when the stem was built on them, and say so).
- LOOKSFAM is ignored completely.

## Statuses and grades

| Status | Means |
|---|---|
| `CONFIRMED` | Question sound (or repaired) and the answer checked: recomputed, settled by a definition, rule or cited source, or agrees with a checked twin. |
| `UNCHECKED` | Answer letter filled, but only the source stands behind it: no source settles it, or the reading cannot be decided. |
| `UNKNOWN` | No answer, or a defect in the question or key that cannot be repaired yet. Not dealt by default. |

Basis grades (the bracket at the start): `[checked]`, `[checked; key changed B -> C]`,
`[checked; printed text corrected]`, `[checked; stem restored]`,
`[checked; stem reworded to one reading]`, `[checked; no printed option was correct, option C rewritten]`,
`[settled; more than one option accepted]`, `[reviewer answer]`, `[source conflict]`,
`[stem incomplete]`, `[question defect]`. The script builds `[checked; key changed X -> Y]`
by itself. Any change to stem or options needs `corrected`, `rewritten`, `restored`,
`completed`, `reworded` or `clarified` in the grade.

**Basis**: one or two plain sentences, about 250 characters; up to about 400 when the
question check found something. Say the reading when it decided the answer, then the
rule or computation in short and its source when it is not arithmetic
(`Stem says gage; P_abs = 101.3 + 250 = 351.3 kPa. W = ... = 42.1 kJ, C.`).

## Workflow

Scripts: `QBank App\skills\verification\scripts\`. Python is `py`; Excel closed.

1. Read `_CONTEXT\STATE.md` (top), `OPEN.md` and the last entries of
   `logs\extraction.md`. Agree the scope with John.
2. **Pick** (never print the bank or a whole sheet):
   - a list of cards in OPEN.md or a file: `py pick.py --ids-file list.txt`
   - the disagreements question-extraction found: `py pick.py --ids-file <work>\disagree.txt`
   - a sheet's UNCHECKED cards: `py pick.py --status UNCHECKED --sheet "MD Problems 3"`
   - audit findings: `py pick.py --audit KEY_TEXT_MISMATCH,MCQ_NO_KEY`
   It prints the work folder (`_Archive\Old work files\scripts-<date>-verify-<name>`)
   and writes 40-card worksheet pages with up to three twins per card.
3. **Verdicts**, one page at a time: question check, answer check, `calc.py`, web
   lookups where needed, then the page's blocks in `verdicts.txt` (format in
   `apply_verdicts.py`'s header):
   ```
   @ MD|MDSP IBONG|356
   grade: checked; printed text corrected
   set Question: A 75 mm diameter shaft ... allowable shearing stress is 200 MPa ...
   basis: REFRESHER SET 1 #99 prints 200 MPa. T = 3,581 N-m; F = 95,504 N; L = 31.83 mm, option B.
   ```
   A picked card without a block is not changed. Restore cut-off stems from a twin or
   the source page (`Source` and `Orig Q#`; render a PDF page with question-extraction's
   `look.py`). Run the `declauding` skill on the basis lines; check no number changed.
4. **Check, then write**: `py apply_verdicts.py <work>` lists every change and problem;
   fix and repeat until clean. Then `py apply_verdicts.py <work> --apply --tag verify-<name>`
   (backup in `QBank App\backups`). Read the `changes-<time>.txt` it leaves: each reason
   must sit on its own card.
5. **Close**: `py "QBank App\tools\qbank_lint.py" "<QBANK>"` must pass. Then in
   `QBank App`: `buildtools\node\node.exe tools\build-data.js` and
   `buildtools\node\node.exe tools\test-logic.js`. Ask before `SYNC.bat`.
6. **Record**: entry in `_CONTEXT\logs\extraction.md` (questions repaired, keys changed,
   set UNCHECKED, quarantined, backup, work folder, checks; new kinds added to
   `check-kinds.md`). Remove settled cards from `OPEN.md`.

Keep the chat short: counts, and only the cards that truly need John.

## Where defects hide (look here first, still check each card)

- Runs of bad keys in one stretch of a source; option sets whose values are the same
  digits in another order (the key points at a scramble).
- Unit traps: kW and hp, psia and psig, kW and TR, degC labelled K, short and metric ton.
- Straight-line interpolation where the property is not linear; keyed values that are
  the source's rounding of a different formula.
- Psychrometric, steam-trap and refrigerant-control definitions swapped between twins.
- The same question on two sheets with different keys: settle both together.
- Stems that lost a number or a qualifier (the key only works with a value or a word
  the stem no longer gives): back-solve it, restore it from a twin, or `[stem incomplete]`.
- Negations and extremes dropped or added in copying ("not", "maximum", "except").
- Questions whose answer changed with a newer code, edition or table.
