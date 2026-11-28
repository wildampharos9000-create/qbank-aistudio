# Job 8: question-first recheck of the Job 1 cards (cloud, 2026-11-25)

Branch: `claude/project-thread-wpo9ji`, which contains `claude/project-thread-fpp47y` (and so xsbmlg, Jobs 1 to 7). Nothing applied. `verdicts.txt` is a full replacement for `key-check/verdicts.txt` (41 blocks: the 36 old ids plus twins 2056, 3098, MD Problems 3 #155, Refresher Set 9 #5, IBONG PIPE 264). `verdicts-step2.txt` is carried over unchanged. Numbers are in `calc.py`.

## Counts (41 blocks)

| Result | Cards |
|---|---|
| Key changed | 11 (464, 349, ALCO Refresher 46, ALCO PS 22, ALCO PS 68, MDSP 1030, MDSP 1072, 1218, 1329, AERC PS 305, Refresher Set 9 #5) |
| Stem reworded or clarified | 8 (ALCO Book 258, IBONG 284, 308, Ref Prob 132, ALCO Refresher 46, ALCO PS 22, Refresher Set 9 #5, IBONG PIPE 264) |
| Stem or option text corrected (Job 1, kept) | 17 |
| Set UNCHECKED | 11 (PIPE Bank 778, 1980, 2056, 3098; IBONG PIPE 73, 101; MDSP 308, 1139, 1240, 1394; MD Problems 3 #155) |
| Quarantined | 1 (PIPE Bank 3274) |
| Confirmed, key unchanged | the rest |

## What changed from `key-check/`

| Card | Change and why |
|---|---|
| ALCO Book 258, IBONG PIPE 284, 308, Ref Prob 132 | Stem now says the whole compressor work goes to the condenser water (14.75 kg/s; 9.83 for 100 tons). Keys as the source prints. |
| ALCO PIPE Refresher 46 | Key D (12.29) with the same stem sentence. Option C 11.66 stays as the other reading (35% skips the condenser, 14.00 kg/s at 10°C); I could not recover its original C text here. |
| MDSP IBONG 1030 | 3550 kPa kept: Soderberg with it gives 21.2 mm, and back-solving key A gives 3549 kPa, so it does not rest on the twin only. CONFIRMED. |
| PIPE Bank 1980, 2056, 3098 | No refrigerant and no "useful or not" in the stem or options (siblings 203 to 206 name only the useful/not condition, not the refrigerant). Could not repair: all three UNCHECKED, `question defect`, citing each other. |
| AERC PS 305 | Key D only; basis names the clockwise convention. |
| MDSP IBONG 1072, 1218, 1329 | Key D accepted: option D 382.3 lb is nearest across 7.70 to 7.80 g/cm3 (377.4 to 382.3 lb); C is 29 lb away. Density assumption in basis. |
| Refresher Set 9 #5 and IBONG PIPE 264 | Pelton specific speed is per jet or wheel (Erlach & Erlach). Both stems now say "per wheel": 264 keeps A 4.34 (1,100 ft); Set 9 #5 (900 ft) key C 7.89 (total power) becomes B 5.58 (rewritten). Note the two heads differ, so they are not exact twins. |
| MD Problems 3 #155 and MDSP 1139, 1240, 1394 | #155 states 9 in/min (320 s, nearest 318); the MDSP cards omit the speed and key 360 s (8 in/min). Nothing found settles the speed: all four UNCHECKED. |
| PIPE Bank 778 | Added `question defect`: no era in the stem, options A, C, D overlap. Still UNCHECKED. |
| ALCO PS 22 | Stem now says "alcohol SG = 0.80, by volume" (one reading); key C 1.11 m. |
| MDSP 308 | Added `question defect` (factor-of-safety clause inert). Still UNCHECKED. |
| PIPE Bank 1429, 391, IBONG 24, ALCO PS 68 | Reading or assumption named in basis (series flow, negligible KE/PE, no Betz limit, Otto k = 1.4). |
| AERC Day Exams 2 #107 | No verdict (see below). |

Other Job 1 cards: the question check changed nothing.

## For the card editor

AERC Day Exams 2 #107 (punch size) is filed under the wrong topic; it belongs under Sheet-metal & press work. A verdict cannot change a topic.

## Carried over

Not found / needs source: "card 1656" (no sheet named, likely PIPE Bank 1656); "+~15 more IBONG cards" (list only on the PC); Feb 2022 Board Exam 51 (needs the Capote page); lost degree signs (Job 2).

## John still decides

1. Oxy-cutting speed, 8 or 9 in/min (four cards UNCHECKED until a source settles it).
2. Whether 1980/2056/3098 should name a refrigerant (R-134a, useful superheat) if you know the intended one.
3. The original text of ALCO PIPE Refresher 46 option C, if you want it back.
