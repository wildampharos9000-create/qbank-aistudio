# Job 7: error-rate sample of CONFIRMED cards (cloud, 2026-11-25)

This is a sample of 200 cards, not a full check of the bank.

Files: `sample.py` (seed 20261125, draws 200 from the 23,593 CONFIRMED cards not used by Jobs 1 to 6), `sample-ids.txt` (the 200 ids, in draw order), `calc.py` (one line per problem card, 0 to 199), `classes.txt` (class per card position), `verdicts.txt` and `ids.txt` (3 blocks). Nothing in the bank was changed. I solved each problem fresh and read the stored basis only for the three cards flagged.

## Counts

| Class | Cards |
|---|---|
| right | 182 |
| key wrong | 0 |
| option or stem text wrong | 3 |
| cannot verify | 15 |

Checkable cards: 185. Wrong: 3, so about 1.6%, likely between 0.6% and 4.7% (95% interval). No key was wrong in 185 checkable cards, so a wrong key looks rare, probably under 2%.

The 98 problem cards were all recomputed in Python. Theory cards marked right agree with the standard definition or rule as I know it; I did not source each one on the web (searches here return link lists only), so a few of those could still be off.

## The three text defects

- PIPE Bank 3279: option B reads "two A . three" (probably "two or three").
- MD Elements and MCQ 824: stem says "correction" and the key option says "spitting"; both are corrosion and pitting. Key unchanged.
- PIPE Problems 3 #75: option B is missing from the card. The key (144.44 kW) is right; B is written as an inferred distractor.

None changed a key. All three come from the PDF and OCR import, so text damage looks like the bigger risk than wrong keys.

## Cannot verify (15)

Rest on a reviewer rule, a code figure or an assumption: the cards are the Peltier-Thomson card (key describes the Seebeck effect, PIPE Bank 518), ME Laws capacity and qualification cards, the PME seal, a relay definition, shaper stroke ratio, petrol cranking speed (60 to 80 rpm), foundation centre of gravity, compressor oil-level timing, the investment with inflation (key 2.3 y rests on 1.10 × 1.06), MACRS class (10-year gives 18,430, key 18,500), the arc versus gas welding card, the culvert and siphon card, and PIPE More Practice Solving #14 (data give k = 1.42, key uses k = 1.4: -615.5 against -584.1 kJ).

## Where the wrong ones sit

PIPE Bank 1-2399 (1), MD Elements and MCQ (1), PIPE Problems 3 (1). Too few to say a sheet is worse than the others.

## What I would do next

1. Apply the three blocks.
2. Run a text scan over the whole bank for the same kinds of damage (garbled options, missing options, stems with "correction" for corrosion), since that is where the sample found the defects.
3. If you want a tighter error rate, a second sample of 200 from the PIPE Bank sheet alone would help; it is the largest sheet and had one defect.
