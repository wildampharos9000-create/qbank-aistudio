# Job 6, batch 1: settle UNCHECKED cards (cloud, 2026-11-25)

Files: `verdicts.txt` (9 blocks), `ids.txt` (the 9 ids), `examined.txt` (all 100 cards looked at; later batches skip them), `calc.py` (one printed line per settled card), `cand.py` (candidate list; skips Job 1, Job 5 and examined ids), `make.py` (builds the files above from the table in it). Nothing in the bank was changed.

## Counts (100 cards examined, 100 UNCHECKED cards in this batch)

| Result | Cards |
|---|---|
| Now confirmed (key kept) | 9 |
| Key changed | 0 |
| Text corrected | 0 |
| Stays UNCHECKED | 91 |
| Skipped because the basis names the reviewer's table or an assumption that cannot be confirmed online | 8 of the 91 (a further 26 mention a convention or table in other words) |

The 100: the four twin cards, then all 84 Problem-solving and Direct-answer cards of Machine Design 1, Machine Design 2, Power Plant and Industrial Plant Engineering and the Phase 3b sheets (Weekly Exams, Refresher Sets, AERC Problem Sets and the like), then 8 theory cards that physics can decide (MD Hard Terms 2 and 3, two Pang Malakasang cards).

## Settled (9)

Faires Machine Design Solutions 125, 126 and 163 (Soderberg beam, both sections checked as the stems ask; bolt and tube share the 1/4 turn), MD Hard Terms 2 #127 (Sommerfeld number, radial clearance is in the stem), MD Exam 1 #39 (spring coils, wire gauge No. 5 = 0.207 in, G = 11.5e6 psi), Weekly Exam 8 #10 (fan law, power goes as flow cubed), MD Hard Terms 2 #5 (maximum shear at the surface of a thin cylinder is σ0, since the radial stress is 0), Refresher Set 7 #6 (G = 79.3 GPa gives 41.9 mm) and Refresher Set 9 #45 (E = 207 GPa, α = 11.7e-6 gives 242,000 kPa). The last two rest on standard steel constants that the stems do not state; if you would rather keep them UNCHECKED, drop their blocks.

## Twin pairs and the other named cards

- PIPE Bank 1611 against 3194 (crossover in an ammonia system): stays UNCHECKED. 3194's note says hot-gas defrost and air purging are both true uses, and a search found no source that picks one. Options differ, so the keys A and B cannot be reconciled.
- MD Terms Refresher 79 against Machine Elements Past Board 145 (Cazaud endurance ratio): stays UNCHECKED. The Cazaud figures are not online; fatigue texts give 0.35 to 0.60 as the usual ratio for steel.
- MDSL ATM Bank 202 and 210 (wire rope, reviewer's wire diameter 0.063 Dr): UNCHECKED, key depends on that convention. MDSL ATM Bank 191 is already CONFIRMED, so it is not in the UNCHECKED pool.

## Why the other 91 stay UNCHECKED

- Source-only or reviewer values with no online source (about 17 cards, for example gear and chain tables).
- Stem incomplete or garbled: no worm diameter, no G, no shaft size, a blank enthalpy (9 cards).
- Source conflict where the stem picks no side (10 cards, for example the worm centre-distance cards and the compressor cards whose data fit no option).
- Needs a table or an assumption the stem does not give (26 cards: strand counts from rating tables, spring G, interest compounding, cooling-water share, pulling force).
- The rest are ambiguous readings (for example MD Hard Terms 3 #15 spring arrangement, ALCO Book 114 pressure against temperature effect).

## John decides

1. Whether Refresher Set 7 #6 and Refresher Set 9 #45 may be confirmed on standard steel constants.
2. Whether to continue: only about 9 in 100 can be settled this way. The next 100 would be mostly the 237 theory cards, which are reviewer-only values with no online source (for example gear speeds, flywheel limits, contact ratios). I suggest batch 2 takes only Power Plant and Refrigeration cards where a standard value exists, and then stopping Job 6 there.
