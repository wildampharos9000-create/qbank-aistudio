# Job 1: key check of the flagged cards (cloud, 2026-11-25)

Scope: the two OPEN.md bullets ("Bank text/display repairs still open" and "Bank cards flagged as possibly wrong during Phase 3b"). 62 cards found, plus twins pulled in where a twin pair had to end consistent. Nothing was applied; the PC applies `verdicts.txt` with `pick.py --ids-file ids.txt` and `apply_verdicts.py`.

## Counts (36 verdict blocks)

| Result | Cards |
|---|---|
| Key changed | 10 (6 of them with an option rewritten) |
| Stem or option text corrected | 16 |
| Printed answer corrected (two steps, see below) | 3 |
| Set or kept UNCHECKED | 8 (6 newly downgraded from CONFIRMED) |
| Quarantined | 1 |
| Confirmed, key unchanged, basis rewritten | 14 |
| Checked, agree, no block needed | 24, plus 9 former hole cards |

Key changed: IBONG PIPE 464 (C to B, lost minus sign), IBONG PIPE 349 (option D rewritten 136 Btu), ALCO PIPE Refresher 46 (C to D), ALCO Problem Sets 22 (C rewritten 1.11 m), ALCO Problem Sets 68 (D rewritten 46.9), MDSP IBONG 1030 (C to A, 3550 kPa restored from twin MD Exam 1 #34), MDSP IBONG 1072, 1218, 1329 (C to D, option D rewritten 382.3 lb), MESL AERC Problem Sets 305 (B,D to D).

Newly UNCHECKED: PIPE Bank 1980, IBONG PIPE 101, MDSP IBONG 308, 1139, 1394, 1240.

Quarantined: PIPE Bank 3274 (options from an overvoltage question).

No change needed (my check agrees, basis already clean): PIPE Bank 2058, 842, 1158, 399, 1370; AERC Day Exams 2 #107; IBONG PIPE 264, 932, 8; MDSL ATM Bank 207, 14; PIPE 2HVAC 1 #16, 17, 18; MESL Day Problems 834; MD Problems 3 #322, 371-374; AERC Handouts PIPE 10; MD Elements 07 #20 (nut height, stays UNCHECKED); MD Elements 07 #15 and MD Hard Terms 3 #36 (short-column limit 80 vs 32: each key fits its own book, kept).

## Two-step cards

`PIPE|Ref Prob|99`, `MD|MDSP IBONG|860` and `861` have no options but Type "Problem solving", and `apply_verdicts.py` sets the answer text only on Direct answer cards. Step 1 (`verdicts.txt`) changes their Type to Direct answer and marks them UNKNOWN. Step 2 (`verdicts-step2.txt`, renamed to verdicts.txt in a fresh pick) sets the corrected answer and CONFIRMED.

## Not found / needs source

- "card 1656" (next to PIPE 2HVAC 1 in OPEN.md): the label names no sheet. Likely `PIPE|PIPE Bank 1-2399|1656` (crankcase sweating), not checked.
- "+~15 more IBONG cards" (batch 26): the list is only in `disagree.txt` on the PC. Only twin MDSP IBONG 1240 was added.
- "IBONG 1030 ... 1329": matched both MDSP IBONG and IBONG PIPE; pinned to MDSP IBONG because batch 26 was MD and the IBONG PIPE cards with those numbers are psychrometric/refrigeration theory.
- Feb 2022 Board Exam 51: pinned to the PIPE sheet by its "stem incomplete" note. Needs the Capote page for the missing branch flow; left as it is.
- Lost degree signs: no card list in OPEN.md; covered by Job 2.
- Hole cards MESL Day Problems 462, 463, 474, 485, 486, 489, 115, 68, 69: already repaired as direct-answer cards since OPEN.md was written. My recompute agrees with all nine.

## For John to decide

1. 150-ton condenser-water family (ALCO Book 258, IBONG PIPE 284, 308, Ref Prob 132, ALCO PIPE Refresher 46). Two readings: the source counts the whole compressor work as condenser heat (14.75 kg/s, matches every printed key and the motor card 257 = 92.3 kW); the other lets 35% skip the condenser (14.00 kg/s). I followed the source, which reverses an earlier rewrite on ALCO PIPE Refresher 46. Say if you want the other reading.
2. MDSP IBONG 1030: I restored 3550 kPa from twin MD Exam 1 #34 (same options, same source key A), undoing the earlier "3350 kPa, option C rewritten" fix.
3. PIPE Bank 1980 (superheat raises COP?): set UNCHECKED because the answer depends on the refrigerant. Its twins 2056 and 3098 are still CONFIRMED with the same key; they should probably follow.
4. MESL AERC Problem Sets 305: I dropped B, since the stem says clockwise. If you prefer accepting both senses, keep `B,D`.
5. MDSP IBONG 1072/1218/1329: answer rests on the density of 416 stainless (7.7 to 7.8 g/cm3, 377 to 382 lb).
6. Outside this list but found while checking: Refresher Set 9 #5 uses total power for specific speed while IBONG PIPE 264 uses power per wheel; MD Problems 3 #155 keys 318 s for the oxy-cut problem that MDSP IBONG keys 360 s.
7. AERC Day Exams 2 #107 is still misfiled (topic should be Sheet-metal & press work); a verdict cannot change the topic, so this is a PC edit.

## Files

`verdicts.txt`, `verdicts-step2.txt`, `ids.txt`, `calc.py` (needs CoolProp for the R-12 and ammonia lines), helpers `find.py`, `dump.py`, `twins.py`.
