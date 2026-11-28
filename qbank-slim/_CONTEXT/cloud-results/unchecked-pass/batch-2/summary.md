# Job 6, batch 2: settle UNCHECKED cards (cloud, 2026-11-25)

Files: `verdicts.txt` (1 block), `ids.txt`, `examined.txt` (147 ids looked at; later batches skip them), `calc.py`, `cand.py`, `list.txt` (the 227-card Power Plant, Refrigeration and Air-conditioning pool, in order; the first 147 were read). Nothing in the bank was changed.

## Counts (147 cards examined, all UNCHECKED)

| Result | Cards |
|---|---|
| Now confirmed (key kept) | 0 |
| Key changed | 1 (PIPE Bank 2081, D to B) |
| Text corrected | 0 |
| Stays UNCHECKED | 146 |

## Why 146 stay UNCHECKED

About 40 are problem cards that earlier passes already worked: the stem is cut off, the figure or data is missing, or the key rests on the book's own method (PIPE 2HVAC 1 and 2, Capote Mandawe Plant, Ref Prob). About 80 are theory cards whose answer is a reviewer value, a code provision (Philippine Mechanical Code, PSME Code), a rule of thumb (foundations, stacks, thermostat settings) or an interval with no source online. A few have an option set that cannot separate the answer (PIPE Bank 2230, 2455, 3026).

Web searches for R-12 table values and console air conditioner maintenance returned only link lists, so nothing was settled by a source.

## The one change

PIPE Bank 2081 (weekly maintenance of a console air conditioner): keyed D "cooling towers". A console unit is a self-contained air-cooled room unit with no cooling tower, so D is wrong. B "filters" is the usual routine item. I could not read a maintenance page to cite, so this rests on the equipment definition. A humidifier (A) is possible on units that have one. Drop the block if you want a source first.

## Looked at and left alone

- PSE Module 22.1 #27: hg(-20 C) - hf(30 C) is about 114 kJ/kg, so 115 fits, but the reading comes from the printed solution and the stem is garbled. UNCHECKED.
- PIPE Bank 62 (coil in series with the evaporator): the key "Drier loop" is wrong, but accumulator (A) and liquid-suction heat exchanger (D) both fit. No block.
- PIPE Bank 27 (feed water not less than 197 deg C): every option is physically impossible for an open tank, probably 197 deg F. Needs the source page.
- PIPE Bank 738 and others: all options start at a low-speed figure; no block.

## John decides

Whether PIPE Bank 2081 should change to B. Yield is now 1 in 147, so the remaining pool (Machine Design 2, Materials, Machine Shop, Fluid Machineries theory cards) is unlikely to do much better.
