# Check kinds met so far (open list)

Examples of what can govern a card's answer and the evidence that settled it. This is
a starting point, never a boundary: a card may need several kinds at once, or one not
listed. When a new kind turns up, add an entry at the end: what it looks like, how it
was settled, and an example CardID.

| What governs the answer | Question check (what to look for) | Evidence that settles the answer |
|---|---|---|
| Computation from given numbers | All givens present; units of options match what is asked; the reading of each quantity (gauge or absolute, gross or net) | Recompute in `calc.py`; back-solve a lost number when the key only works with it |
| Property values (steam, refrigerant, air, materials) | Does the stem give the values? Which table or edition is implied? | Stem values first; otherwise standard tables (name them); check interpolation is valid for that property |
| Definition or term | Is the term used in its standard sense? Do two options both fit the definition? | Standard textbooks and handbooks; two agreeing sources to change a key |
| Philippine code or law (PSME Code, PEC, RA, PD, DOLE OSHS) | Which edition? Has the provision changed? | The statute or code text itself; PRC board usage for definitions |
| Foreign standard (ASME, ASHRAE, AGMA, ISO) | Which edition and which clause? | The standard or a textbook quoting it; name the edition |
| Convention split (sign, basis, rounding, textbook habit) | Does the answer flip with the convention? Is the convention stated? | Name the split in Basis; key the convention the stem implies, or reword the stem to state it |
| Typical value or rule of thumb | Is "typical", "usually" or "approximately" in the stem? Is the range wide enough that two options fit? | Handbook ranges from two sources; accept all options inside the range or reword |
| Chart or diagram reading (psychrometric chart, Moody diagram) | Is the chart named and are all needed inputs given? | Read the chart or use the equation behind it (Colebrook, psychrometric relations) |
| Figure on the source page | Does the card need a figure it does not carry? | Look at the source page (`look.py`); add the missing givens to the stem, or `[stem incomplete]` |
| Named or historical fact (who, when, which device) | One clear fact asked? | Encyclopedic or textbook sources; two agreeing |
| Multi-step or multi-part | Which part does the key answer? | Check each link separately in `calc.py` |
| Negation or selection (NOT, EXCEPT, which of the following) | Each option judged on its own; exactly one (or the accepted set) satisfies the stem | Settle every option, not only the keyed one |
