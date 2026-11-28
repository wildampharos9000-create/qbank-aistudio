# Job 5: text-fix batch from the audit findings (cloud, 2026-11-25)

Source: `bank-audit/findings.csv`. Output here: `verdicts.txt` (174 blocks, `apply_verdicts.py` format), `ids.txt`, `calc.py` (one printed line per card or per twin set; run `python3 calc.py`, needs numpy), and the scripts that made them: `groups.py` (id lists, skips Job 1 ids), `show.py`, `find.py`, `build.py` (builds `verdicts.txt` and `ids.txt` from the `fix_*.py` tables). No id here appears in `key-check/ids.txt`, and none of the twin cards that wait for John (condenser water, MDSP IBONG 1030, superheat twins, AERC Problem Sets 305, AERC Day Exams 2 #107) is touched. No `10 -> 10^` or `oC -> °C` bulk replace was done.

## Counts

| Group | Cards | Fixed (CONFIRMED) | Set UNCHECKED | Quarantined | No defect found | Skipped |
|---|---|---|---|---|---|---|
| 1 identical options | 140 | 134 | 5 | 0 | 1 | 0 |
| 2 lost exponent | 11 | 11 | 0 | 0 | 0 | 0 |
| 3 `%` for a fraction | 7 | 6 | 0 | 0 | 0 | 1 (IBONG PIPE 101, done in Job 1) |
| 3 letter O or l in a number | 7 | 7 | 0 | 0 | 0 | 0 |
| 4 lost degree signs | 18 | 2 | 1 | 0 | 15 | 0 |
| 5 stem ends mid-word | 38 | 6 | 2 | 0 | 30 | 0 |
| 5 twin answers differ | 107 | 0 | 0 | 0 | 107 | 0 |
| Total | 328 | 166 | 8 | 0 | 153 | 1 |

174 blocks in all. No key changed: every key was recomputed and matched (or stays as the source printed it).

## What was done

**1. Identical options (140).** One card (MD Hard Terms 2 #8) is not a defect: the two options differ only in the case of `d` and `D`, and the key `(D^2 + d^2)/(8D)` is right. For the other 139 I solved each problem in `calc.py` and kept the key. The damaged option was rewritten in three ways:
- Restored from a twin or from the stem (19 cards, for example PIPE Bank 3200, 3203, 2599, 2812, Pinoybix REFRI 13, MESL Elements 437 and 1241). These are source text.
- Lost sign or symbol where the stem shows the pattern (for example PIPE Bank 461 `-197.82°C`, 455 `273.15 degree C`).
- All other cards (about 115): both duplicates were wrong or both right, and the source value of the second copy is not recoverable. I replaced one duplicate with a typical wrong value (sign flip, half, wrong formula, digits swapped). The key letter and its option were never touched. The basis of each card says "rewritten as ... typical wrong value" or "source value unknown". These distractors are inferred, not source text.
- Cards with the key among the duplicates: I rewrote the other copy, never the keyed letter (checked by script against `bank/`).
- Private-use degree characters (`\uf0b0`) turned up in one card, PRIME Supplementary Enhancers 138; all four options now carry a real `°`.

UNCHECKED (5): MESL Problem 4 #145 (stem had no equation; I inferred `y² = 8x`, which fits (2, 4) and the key 0.088), MESL Elements 02 #7 ("every positive number has two nth roots" holds only for even n), MDSP IBONG 173 (26.67 tons needs a shear strength the stem lacks), PRIME Supplementary Enhancers 138 and Machine Elements Past Board 151 (handbook ranges no source settles).

**2. Lost exponent (11).** Form chosen: `10^n`. Count in `bank/`: 235 cards use `10^n`, 98 use superscript digits. Stems and options were written with `^` (for example `1x10^6`, `3.8x10^-7`). Two cards had a second defect: IBONG PIPE 657 had `x 109` in one option only, and Bluebook 52's option C `89.5 x 10^3 J-m/s` has the wrong unit by design.

**3. `%` for a fraction (6) and letter O or l (7).** The six AERC Day Exams 2 stems lost a fraction each. I restored each from the keyed answer by scanning fractions in eighths, and each restored value reproduces the printed key to its digits and is the only fit: #141 3 3/4 in, #163 4 1/2 in (4 in gives option A), #165 3/4 and 2 1/2, #167 2 1/4 and 1 3/4, #168 4 1/4 and 1 1/2, #192 options 3/4, 5/8, 1, 1 1/4 (the key `lin` is 1 in). Because the fractions come from the key, John may want a glance at the book for these. The O and l cards: degree signs, `1.o t/sec`, `83 MMa`, `-lO°C`, `G = 77 x 10^6 kPa` (twin MDSP IBONG 69 has kPa, which gives 222.34 mm).

**4. Lost degree signs (18).** Real: PIPE Problems 4 #62 (`250C` is 25°C; I also changed the option unit `w/m2` to `W/m`, since the answer is per metre), ALCO Problem Sets 228 (`1040C`, `9540C`, `3430C`), PIPE Problems 4 #89 (stem repaired, answer 0.95 m still UNCHECKED). The other 15 are true temperatures written without a space; each was recomputed and its key matches.

**5. Stem ends mid-word (38) and twins (107).**
- Real defects found among the mid-word cards: Bluebook 37 (stem cut at `kg-`, options A and D had `7.08` and `12.08` for 7.68 and 12.03), IBONG PIPE 990, 991 and 1412 (direct-answer cards that store `50 C`, `170 C`, `-120C` for 5 °C, 17 °C, -12 °C; the degree sign was read as a zero), typos in MD Elements 365 (`hoes`), 407 (`White soldering`), 937 (`healing`), and MESL Elements 1669 (stem stops after "externally and", set UNCHECKED, same as its twin 1670).
- The other 30 mid-word cards are fill-in stems that end on purpose.
- The 107 twin cards fall into 44 clusters. All are either different questions with a generic stem or the same answer worded differently. Pairs that really are the same question (MD Terms Refresher 42 and Machine Elements Past Board 13, PIPE Bank 546 and 2357) are already settled with "more than one option accepted" notes.

## John must decide

1. Whether the rewritten distractors in group 1 (about 115 cards) are acceptable as inferred text. The keys are not affected. If not, apply only the ones whose basis says "restored from twin" or "restored".
2. The `10^n` form for lost exponents (most common in the bank) and the six AERC Day Exams 2 fractions, which come from the keys.
3. MD Elements 937 versus 266 (copper annealing): the keys disagree (`cooling slowly in water` against `cooling slowly in air`). Copper softens whether it is quenched or air-cooled, so no source settles it. I set 937 UNCHECKED and left 266 as it is.
4. ALCO Problem Sets 49: all options carry a minus sign (`-3.89 KJ`), but expansion at constant temperature gives +3.89 kJ of work by the gas. I kept the source sign and only fixed the duplicate option.
5. Not touched, as agreed: the 301 `oC` style cards.

## Apply order (for the PC)

`ids.txt` and `verdicts.txt` in this folder go through `pick.py --ids-file` and `apply_verdicts.py` as one batch. Apply after Job 1 (`key-check/verdicts.txt`, then `verdicts-step2.txt`); the id sets do not overlap.
