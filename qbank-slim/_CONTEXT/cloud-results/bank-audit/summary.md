# Job 2: read-only audit of the bank (cloud, 2026-11-25)

Script: `audit.py` reads all 45 `bank/*.json` files (24,539 cards) and fixes nothing. It imports text folding, stem normalising and the twin logic from `QBank App/tools/qbank_audit.py`, so it agrees with the PC audit. Full list: `findings.csv` (id, check, evidence). Status per sheet: `sheet_status.csv`.

## Counts

| Check | Kind | Findings | Cards | False positives in sample |
|---|---|---|---|---|
| 1 degree/minus sign | heuristic | 22 | 18 | 75% (15 of 20) |
| 2 garbled: % for fraction | heuristic | 7 | 7 | 0% (all 7 read) |
| 2 garbled: letter O/l in number | heuristic | 7 | 7 | 0% (all 7 read) |
| 2 garbled: lost exponent | heuristic | 29 | 11 | 0% (20 of 20 real) |
| 2 garbled: o as degree | style | 301 | 205 | n/a |
| 3 identical options | exact | 142 | 140 | - |
| 3 stem ends mid-word | heuristic | 38 | 38 | 90% (18 of 20) |
| 4 twin answers differ, option sets differ | heuristic | 107 | 107 | 80% (16 of 20) |
| 4 twin conflict | exact | 0 | 0 | - |
| 5 confirmed, basis says key wrong | heuristic | 1 | 1 | 100% (1 of 1) |

Checks with no findings: answer letter missing, key pointing at an empty option, empty or very short stem, CONFIRMED with empty basis.

## Each check, with up to 10 example ids

### 1 degree/minus sign

75% (15 of 20). Real hits look like "1600C" for 160°C or "1040C" for 104°C; most others are true temperatures written without a space ("450C", "1100F"). A lost minus sign cannot be found by pattern; Job 1 found one by recomputing (IBONG PIPE 464).

`MESL|MESL Day Problems|437`, `MESL|MESL Day Problems|1078`, `PIPE|PIPE Problems 4|62`, `PIPE|PIPE Bank 1-2399|650`, `PIPE|IBONG PIPE|339`, `MD|MD Elements & MCQ|871`, `MD|MD Elements & MCQ|872`, `PIPE|IBONG PIPE|492`, `PIPE|ALCO Problem Sets|228`, `MESL|MESL Elements|1660`

### 2 garbled: % for fraction

0% (all 7 read). Mostly AERC Day Exams 2 gear stems ("4 % in" for a mixed fraction) and "m%3" for m³.

`MD|AERC Day Exams 2|141`, `MD|AERC Day Exams 2|163`, `MD|AERC Day Exams 2|165`, `MD|AERC Day Exams 2|167`, `MD|AERC Day Exams 2|168`, `MD|AERC Day Exams 2|192`, `PIPE|IBONG PIPE|101`

### 2 garbled: letter O/l in number

0% (all 7 read). Letter o used for a degree sign ("1o", "37o11'") or "-lO" for -10.

`PIPE|IBONG PIPE|393`, `MESL|MESL Elements|287`, `MESL|MESL Problem 1|51`, `PIPE|ALCO PIPE Refresher|149`, `MD|MDSL Problems|7`, `MD|MDSP IBONG|69`, `PIPE|PIPE Problems 4|59`

### 2 garbled: lost exponent

0% (20 of 20 real). "x 106" means x 10^6; the superscript was lost. Readable to a person who knows, but wrong as printed.

`MESL|MESL Problem 4|172`, `PIPE|Bluebook|55`, `MESL|MESL Prime Coaching Compiled|149`, `PIPE|PIPE Problems 3|55`, `MD|Machine Elements Past Board|90`, `PIPE|IBONG PIPE|657`, `PIPE|Bluebook|52`, `PIPE|ALCO Problem Sets|168`, `PIPE|ALCO PIPE Refresher|202`, `PIPE|ALCO Problem Sets|116`

### 2 garbled: o as degree

Not counted as an error: "27oC" is an old typing habit for 27°C and reads correctly. Listed only so a bulk replace can be planned.

`PIPE|IBONG PIPE|534`, `PIPE|IBONG PIPE|556`, `PIPE|IBONG PIPE|594`, `PIPE|IBONG PIPE|817`, `PIPE|IBONG PIPE|819`, `PIPE|IBONG PIPE|835`, `PIPE|IBONG PIPE|847`, `PIPE|IBONG PIPE|848`, `PIPE|ALCO Problem Sets|157`, `PIPE|Ref Prob|103`

### 3 identical options

Two options with the same text (case and spacing ignored); 20 of 20 samples were real repeats, usually a lost sign, symbol or subscript. Some show private-use font characters (\uf0b0 for °).

`MESL|MESL Day Problems|1722`, `MESL|MESL Day Problems|1746`, `MESL|AERC Day Exams|33`, `PIPE|PIPE 2HVAC 1|87`, `MESL|MESL Elements|676`, `MESL|MESL Problem 4|7`, `MESL|MESL Problem 4|81`, `MESL|MESL Problem 4|113`, `MESL|MESL Problem 4|133`, `MESL|MESL Problem 4|203`

### 3 stem ends mid-word

90% (18 of 20). The check looks for a stem ending in a hyphen or a conjunction; most are fill-in stems that end in "than" or "because" on purpose. Real cuts seen: "kJ/kg-" (Bluebook 37), "straight and" (PIPE Bank 3413).

`MD|MD Elements & MCQ|330`, `PIPE|PIPE Bank 1-2399|1412`, `PIPE|PIPE Bank 1-2399|2430`, `PIPE|PIPE Bank 1-2399|2431`, `PIPE|IBONG PIPE|990`, `PIPE|IBONG PIPE|991`, `MESL|MESL Elements|64`, `MESL|MESL Elements|561`, `PIPE|PIPE Bank 1-2399|2559`, `MESL|ME LAWS 101 (KTC)|1`

### 4 twin answers differ, option sets differ

80% (16 of 20). Most share a generic stem ("Which of the following is true?") but are different questions, or differ only in wording ("1/3" vs "0.3333"). Real number conflicts seen: MESL Day Problems 643 vs MESL App Screenshots 38 (100 vs 97), MESL Problem 1 118 vs MESL Day Problems 670 (101 vs 313), MESL Problem 1 182 vs MESL Elements 01 38 (speed vs mass).

`MESL|MESL Problem 1|182`, `MESL|MESL Elements 01|38`, `PIPE|PIPE Bank 1-2399|2004`, `PIPE|PIPE Bank 1-2399|3213`, `PIPE|PIPE Bank 1-2399|546`, `PIPE|PIPE Bank 1-2399|2357`, `MESL|MESL Elements|254`, `MD|MD Terms Refresher|437`, `MD|Machine Elements Past Board|107`, `PIPE|PIPE Bank 1-2399|2547`

### 4 twin conflict

Same stem, both copies print the other's answer, different keys. None found.

### 5 confirmed, basis says key wrong

100% (1 of 1). The basis talks about a different card (2667). No CONFIRMED card has an empty basis.

`PIPE|PIPE Bank 1-2399|2668`

## Status per sheet (check 6)

Totals: 24539 cards, 23789 confirmed, 750 UNCHECKED, 0 UNKNOWN. UNCHECKED matches the 750 in the brief. Sheets with 10 or more UNCHECKED cards are below; every sheet is in `sheet_status.csv`.

| Sheet | UNCHECKED | Total |
|---|---|---|
| PIPE PIPE Bank 1-2399 | 121 | 3429 |
| MD MD Terms Refresher | 72 | 588 |
| MD Machine Elements Past Board | 47 | 319 |
| MD MDSP IBONG | 44 | 1426 |
| MESL MESL Elements | 35 | 1735 |
| PIPE PIPE 2HVAC 1 | 32 | 98 |
| PIPE PIPE Elements 5 | 31 | 198 |
| PIPE PIPE Elements 12 | 28 | 174 |
| PIPE IBONG PIPE | 25 | 1406 |
| PIPE PIPE ALCO Book | 21 | 360 |
| PIPE PIPE Elements 101 | 21 | 60 |
| MD MD Hard Terms 3 | 17 | 146 |
| MD MD Elements & MCQ | 16 | 1080 |
| MD Pang Malakasang MD Elements 08 | 16 | 188 |
| MD AERC Problem Sets | 11 | 39 |
| MD MD Elements 09 | 11 | 190 |
| PIPE Capote Mandawe Plant | 11 | 252 |
| PIPE PME Code MD | 10 | 76 |

## What John might decide

1. The 11 lost-exponent cards and the 14 "% for fraction" or letter-O cards are clear text defects; they could go to `answer-verification` as one text-fix batch (no key changes expected).
2. The 140 identical-option cards are the largest real group. Many need the source page to restore the lost sign, so they suit the PC.
3. The 301 "oC" cards could be changed to "°C" in one bulk replace if you want uniform text. That is a style choice, not an error.
4. The degree and twin heuristics are noisy (75-80% false positives); treat their lists as places to look, not as errors.
