---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Limits, fits and tolerances"
subtopic:
  - Terminology of limits and tolerance
  - Allowance and types of fit
  - Hole-basis and shaft-basis systems
  - ISO 286 designation and IT grades
  - Tolerance stack-up
  - Geometric dimensioning and tolerancing
concepts:
  - basic size, deviation, limits, tolerance
  - unilateral and bilateral tolerance
  - allowance and maximum material condition
  - clearance, transition and interference fits
  - fundamental deviation and IT grade
  - selective assembly
  - GD&T form, orientation, location and runout
sources:
  - "Mallare, Chapter 2 Tolerance and Manufacturing Allowance, slides 1-29"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
---
# Tolerances and Manufacturing Allowances

> [!abstract] Overview
> - **Section 1** fixes the vocabulary: nominal, basic and actual size, deviation, limits, tolerance, and unilateral against bilateral tolerance.
> - **Section 2** defines allowance and maximum material condition, and the three types of fit.
> - **Section 3** gives the four fit formulas (maximum and minimum clearance, maximum and minimum interference).
> - **Section 4** covers the hole-basis and shaft-basis systems and why hole-basis is the standard.
> - **Section 5** explains the ISO 286 code (for example 50 H7/g6): fundamental deviation letters, IT grades, and the common fits.
> - **Section 6** treats three practical matters: tolerance stack-up, the effect of temperature on a fit, and cost against tolerance, with selective assembly.
> - **Section 7** introduces geometric dimensioning and tolerancing (GD&T).
> - **Section 8** works the three exam examples (60 H7/e7, 40 H7/p6, 50 H7/k6) and the stack-up problem.

**Sources.** Mallare, *Chapter 2: Tolerance and Manufacturing Allowance*, 29 slides, cited as *(Mallare L02, slide n)*.

**How to read this pack.** Sections 1, 2, 4, 5 and 7 are definitions, tested as terms. Sections 3 and 8 are the calculation, which is subtraction of limits once the right pair of limits is chosen. Section 6 is reasoning about fits in service.

**Assumed background.** None beyond reading a dimensioned drawing. The stresses that an interference fit produces belong to [[D5A.1 Introduction to Machine Design]] and to the shaft and hub lessons that follow.

## 1. Why tolerances exist, and the basic terms

**No machine tool produces an exact dimension every time.** Since exact sizes cannot be made, the designer states a range of sizes within which the part still works. The purpose is **interchangeability**: a replacement part taken from stock fits without filing or re-machining. *(Mallare L02, slide 2)*

> [!info] Nominal size
> **Nominal size** is the size used for general identification, such as a "1/2 inch" pipe. It is often a name only, not the exact dimension.
>
> *(Mallare L02, slide 3)*

> [!info] Basic size
> **Basic size** is the exact theoretical size from which the limits of variation are derived. On a diagram it is the **zero line**.
>
> Example: for $\varnothing 50 \pm 0.05$ the basic size is exactly 50.000 mm.
>
> *(Mallare L02, slide 3)*

> [!info] Actual size
> **Actual size** is the measured dimension of the finished part.
>
> *(Mallare L02, slide 3)*

> [!info] Deviation
> **Deviation** is the algebraic difference between a size (actual, maximum or minimum) and the basic size. The **upper deviation** belongs to the maximum limit and the **lower deviation** to the minimum limit. A deviation has a sign.
>
> Example: a shaft with limits 59.940 and 59.910 on a 60 mm basic size has an upper deviation of $-0.060$ mm and a lower deviation of $-0.090$ mm.
>
> *(Mallare L02, slide 3)*

![[14.2-02-tolerance-zone-terms.png|480]]
*Hole and shaft against the zero line (basic size): upper and lower deviations, tolerance zone, maximum and minimum sizes. Slide 3.*

> [!info] Limits of size
> **Limits of size** are the two extreme permissible sizes between which the actual size must lie: the **upper (maximum) limit** and the **lower (minimum) limit**.
>
> *(Mallare L02, slide 4)*

> [!info] Tolerance
> **Tolerance** is the total permissible variation in size.
>
> Formula: $\text{Tolerance} = \text{Upper limit} - \text{Lower limit}$
>
> **Tolerance is an absolute value:** always positive, with no sign.
>
> Example: limits 60.030 and 60.000 give a tolerance of 0.030 mm.
>
> *(Mallare L02, slide 4)*

![[14.2-03-limits-of-size.png|440]]
*Limits of size: upper and lower limits of the hole and the shaft, the tolerance of each, and the allowance between them. Slide 4.*

Deviation and tolerance are easily confused. **A deviation locates one limit relative to the basic size and carries a sign; the tolerance is the distance between the two limits and never does.** Tolerance also equals upper deviation minus lower deviation.

> [!tip] Quick fact
> Tolerance is an absolute value, always positive. Deviations carry a sign.

### 1.1 Unilateral and bilateral tolerance

| | **Unilateral** | **Bilateral** |
|---|---|---|
| Variation allowed | In one direction only from the basic size | In both directions from the basic size |
| Examples | $50^{+0.05}_{-0.00}$ or $50^{+0.00}_{-0.05}$ | $50 \pm 0.05$ or $50^{+0.02}_{-0.03}$ |
| Typical use | Drilled holes: a drill tends to cut slightly oversize, never undersize | Parts cut on lathes or mills, where the tool can drift either way |

*(Mallare L02, slide 5)*

![[14.2-04-unilateral-tolerance.png|220]]
*Unilateral tolerance: the size may vary in one direction only from the basic size. Slide 5.*

![[14.2-05-bilateral-tolerance.png|220]]
*Bilateral tolerance: the size may vary both ways from the basic size. Slide 5.*

A bilateral tolerance need not be symmetric: $50^{+0.02}_{-0.03}$ is bilateral with a tolerance of 0.05 mm.

> [!tip] Quick fact
> Unilateral means one direction only; an unequal plus and minus is still bilateral.

## 2. Allowance, maximum material condition and fits

> [!info] Allowance
> **Allowance** is the **intentional** difference between the maximum material limits of two mating parts: the largest shaft and the smallest hole.
>
> Formula: $\text{Allowance} = \text{Lower limit of hole} - \text{Upper limit of shaft}$
>
> Positive allowance is the minimum clearance; negative allowance is the maximum interference.
>
> *(Mallare L02, slide 6)*

![[14.2-06-maximum-and-minimum-allowance.png|360]]
*Maximum and minimum allowance between a shaft and its hole. Slide 6.*

**Allowance sets the kind of fit; tolerance only bounds manufacturing inaccuracy.** Allowance is a design decision about how tight or loose two parts should be. Tolerance is the concession made to the workshop. *(Mallare L02, slide 6)*

> [!info] Maximum material condition (MMC)
> **Maximum material condition** is the condition in which a part contains the most material its limits permit.
>
> For a **shaft**, MMC is the **upper limit** (largest shaft). For a **hole**, MMC is the **lower limit** (smallest hole).
>
> *(Mallare L02, slide 6)*

Both parts at MMC is the tightest assembly that can occur, which is why the allowance is taken there.

> [!info] Fit
> **Fit** is the relationship that results from the difference in size between two mating parts before assembly.
>
> *(Mallare L02, slide 7)*

![[14.2-08-piston-clearance-fit.png|280]]
*Clearance fit: the piston (d) is always smaller than the cylinder bore (D). Slide 8.*

| Fit | Condition | Allowance | Assembly | Examples |
|---|---|---|---|---|
| **Clearance** | Shaft always smaller than hole | Always positive | Free movement | Door hinge, sliding bearings, chain pins in rollers |
| **Interference** | Shaft always larger than hole | Always negative | Needs force, or heating the hole part or cooling the shaft | Bearing pressed onto an axle, cylinder sleeve fitted after freezing |
| **Transition** | Tolerance zones overlap | Either sign | May come out as slight clearance or slight interference, depending on the actual parts | Locating pins, piston pin in its bushing |

*(Mallare L02, slides 7 to 10)*

![[14.2-09-piston-pin-assembly.png|300]]
*Piston, piston pin, connecting rod and bushing: fits of different kinds in one assembly. Slide 10.*

![[14.2-01-tolerance-zones-three-fits.png|600]]
*Tolerance zones of the three worked examples of Section 8, drawn from the limits given on slides 19 to 21. The hole zone sits on the zero line in all three (H hole). The fit is decided by where the shaft zone lies relative to it.*

**Reading the figure gives the type of fit without calculation.** Shaft zone wholly below the hole zone: clearance. Wholly above: interference. Overlapping: transition.

> [!tip] Quick fact
> Allowance is intentional and lies between two parts; tolerance is on one part.
> Allowance is taken at maximum material condition: smallest hole, largest shaft. The MMC of a hole is its smallest size.

## 3. Fit calculations

Each quantity is one subtraction; the care goes into choosing which two limits to subtract.

### 3.1 Clearance fit

| Quantity | Occurs when | Formula |
|---|---|---|
| **Maximum clearance** (loosest) | Largest hole, smallest shaft | $\text{Upper limit of hole} - \text{Lower limit of shaft}$ |
| **Minimum clearance** (tightest), the allowance | Both at MMC: smallest hole, largest shaft | $\text{Lower limit of hole} - \text{Upper limit of shaft}$ |

*(Mallare L02, slide 11)*

![[14.2-10-bolt-in-clearance-hole.png|300]]
*A bolt in a clearance hole. Slide 11.*

![[14.2-11-hole-and-shaft-limits.png|300]]
*Hole and shaft limits: maximum clearance is the largest hole with the smallest shaft; minimum clearance the reverse. Slide 11.*

> [!tip] Quick fact
> Maximum clearance pairs the largest hole with the smallest shaft. Pairing largest with largest is the commonest slip.

### 3.2 Interference fit

| Quantity | Occurs when | Formula |
|---|---|---|
| **Maximum interference** (tightest; most force to assemble) | Largest shaft, smallest hole | $\text{Upper limit of shaft} - \text{Lower limit of hole}$ |
| **Minimum interference** (loosest that is still a press fit) | Smallest shaft, largest hole | $\text{Lower limit of shaft} - \text{Upper limit of hole}$ |

*(Mallare L02, slide 12)*

### 3.3 Transition fit

A transition fit has **both a maximum clearance and a maximum interference**, from the same two formulas:

- Maximum clearance $= \text{Upper limit of hole} - \text{Lower limit of shaft}$
- Maximum interference $= \text{Upper limit of shaft} - \text{Lower limit of hole}$

*(Mallare L02, slide 21)*

![[14.2-17-floating-locating-pin.png|360]]
*Locating pin in a fixture: the workpiece may move along one axis only. Slide 21.*

![[14.2-18-locating-pins.png|300]]
*Locating pins and their seating in the fixture plate. Slide 21.*

> [!note] One rule for all three
> Clearance is always **hole minus shaft**; interference is always **shaft minus hole**. "Maximum" pairs the limits that are farthest apart in the sense being measured. If a "minimum clearance" comes out negative, the fit is not a clearance fit: the negative value is an interference.

> [!tip] Quick fact
> Clearance is always hole minus shaft; interference is always shaft minus hole. A transition fit is asked for maximum clearance and maximum interference.

## 4. Basis of fit systems

To obtain a required fit, one part is held to a fixed baseline and the other is varied. *(Mallare L02, slide 13)*

| | **Hole-basis system** | **Shaft-basis system** |
|---|---|---|
| Kept constant | The hole | The shaft |
| Baseline | **Lower limit of hole = basic size** (hole letter H) | **Upper limit of shaft = basic size** (shaft letter h) |
| Varied to get the fit | Shaft size | Hole size |

*(Mallare L02, slide 13)*

![[14.2-12-hole-basis-and-shaft-basis.png|440]]
*Hole-basis system (hole fixed, shaft varied) and shaft-basis system (shaft fixed, hole varied), each giving clearance, transition and interference. Slide 13.*

**The hole-basis system is the standard in general mechanical engineering.** The reason is tooling cost. **Holes are produced by fixed-size tools** (drills, reamers, broaches), so each hole size needs its own tool. **Shafts are turned on a lathe**, where the diameter can be set to any value. It is cheaper to hold the hole to one standard size and adjust the shaft. *(Mallare L02, slide 14)*

![[14.2-13-fixed-size-hole-tools.png|360]]
*Holes are made with fixed-size tools: drilling, boring, reaming, tapping, spot facing, countersinking, counterboring. Slide 14.*

The shaft-basis system is chosen where the shaft cannot reasonably be varied, for example when several different fits are needed along one length of bought-in ground bar.

> [!tip] Quick fact
> Hole-basis is the standard system, because holes are made with fixed-size tools (drills, reamers, broaches).

## 5. The ISO system of limits and fits

**ISO 286** governs tolerances and fits internationally, so that a bearing made in one country fits a shaft made in another. *(Mallare L02, slide 15)*

### 5.1 Reading a fit designation

A fit is written as the basic size followed by a hole symbol and a shaft symbol, for example **50 H7/g6**. *(Mallare L02, slide 15)*

| Part of the code | In 50 H7/g6 | Meaning |
|---|---|---|
| Basic size | 50 | 50 mm |
| **Capital letter** | H | Fundamental deviation of the **hole** |
| Number after it | 7 | IT grade of the hole |
| **Lowercase letter** | g | Fundamental deviation of the **shaft** |
| Number after it | 6 | IT grade of the shaft |

- **The letter (fundamental deviation)** gives the **position** of the tolerance zone relative to the zero line.
- **The number (IT grade)** gives the **size** of the tolerance zone.

> [!tip] Quick fact
> Capital letter is the hole, lowercase is the shaft. The letter gives the position of the tolerance zone; the number (IT grade) gives its size.

### 5.2 Fundamental deviation letters

The letters run from A to ZC for holes and a to zc for shafts. *(Mallare L02, slide 17)*

![[14.2-14-fundamental-deviation-letters.png|340]]
*Position of the tolerance zone for each fundamental deviation letter: holes A to ZC above, shafts a to zc below the basic size. Slide 17.*

| | Clearance side | Baseline | Interference side |
|---|---|---|---|
| **Holes** (capital) | **A to H**: zone above the zero line | **H**: lower deviation exactly zero | **P to ZC**: zone below the zero line |
| **Shafts** (lowercase) | **a to h**: zone below the zero line | **h**: upper deviation exactly zero | **p to zc**: zone above the zero line |

The letters between (J, K, M, N for holes; j, k, m, n for shafts) lie close to the zero line and give transition fits with the baseline part.

**H and h are the two baselines.** An H hole has its lower limit at the basic size, which is the hole-basis system. An h shaft has its upper limit at the basic size, which is the shaft-basis system. A code containing H is hole-basis; a code containing h with a different hole letter is shaft-basis.

> [!tip] Quick fact
> H hole: lower limit equals the basic size. h shaft: upper limit equals the basic size.
> Holes A to H and shafts a to h are on the clearance side; P to ZC and p to zc on the interference side.

### 5.3 IT grades

> [!info] International Tolerance (IT) grade
> An **IT grade** is one of a standard series of numbers, IT01, IT0, IT1 up to IT18, that fixes the magnitude of the tolerance for a given size range.
>
> **The lower the IT number, the smaller the tolerance.**
>
> *(Mallare L02, slide 16)*

| Grades | Class of work | Examples |
|---|---|---|
| **IT01 to IT4** | Ultra-precision | Gauges, measuring instruments |
| **IT5 to IT7** | Precision fits | Bearings, engine components, machine tools |
| **IT8 to IT11** | General manufacturing | Standard turning and milling |
| **IT12 to IT18** | Coarse manufacturing | Casting, forging, rough fabrication |

*(Mallare L02, slide 16)*

For one IT grade the tolerance grows with the basic size. IT7 is 0.025 mm for sizes over 30 up to 50 mm and 0.030 mm for sizes over 50 up to 80 mm, which is why the H7 holes of Section 8 have tolerances of 0.025 mm at 40 and 50 mm and 0.030 mm at 60 mm.

> [!tip] Quick fact
> The lower the IT number, the smaller the tolerance: IT6 is finer than IT7.

### 5.4 Common fits

| Type of fit | Description | Hole basis | Shaft basis |
|---|---|---|---|
| **Clearance** | Loose running | H11/c11 | C11/h11 |
| | Free running | H9/d9 | D9/h9 |
| | Close running | H8/f8 | F8/h8 |
| | Sliding | H7/g6 | G7/h6 |
| | Locational clearance | H7/h6 | |
| **Transition** | Similar | H7/k6 | K7/h6 |
| | Fixed | H7/n6 | N7/h6 |
| **Interference** | Press | H7/p6 | P7/h6 |
| | Driving | H7/s6 | S7/h6 |
| | Forced | H7/u6 | U7/h6 |

*(Mallare L02, slide 15)*[^close-running]

Three of these are singled out for their applications. *(Mallare L02, slide 18)*

| Fit | Character | Application |
|---|---|---|
| **H7/g6**, sliding | Very small clearance; parts slide or rotate smoothly with no noticeable play | Clutch plates, a gear sliding on a shaft |
| **H7/h6**, locating | Zero to slight clearance; assembled by hand | Precise location, such as locating dowels |
| **H7/p6**, medium press | Definite interference; parts must be pressed together | Permanent assemblies that transmit torque, such as a pressed-on hub |

The same slide ranks the shaft letters against an H7 hole: **g6 clearance, k6 near zero, p6 light interference, s6 heavy interference**.

> [!tip] Quick fact
> Sliding fit H7/g6; locational clearance H7/h6; press fit H7/p6.

## 6. Tolerances in practice

### 6.1 Tolerance stack-up

**When parts are assembled in a row, their individual tolerances add.** *(Mallare L02, slide 22)*

![[14.2-19-tolerance-stack-up.png|340]]
*Four plates A, B, C, D stacked into width X: their tolerances add. Slide 22.*

For $n$ dimensions in a chain, the worst-case result is

$$\text{Assembly} = \sum \text{basic sizes} \pm \sum \text{tolerances}$$

Worked Example 4 applies this to three plates of $20 \pm 0.1$ mm that must enter a 60.2 mm slot. The stack is $60 \pm 0.3$ mm, so the largest stack, 60.3 mm, does not fit.

> [!tip] Quick fact
> Tolerances of parts assembled in a row add; they do not average out in a worst-case check.

### 6.2 Temperature and fits

**Tolerances are specified at 20 °C.** At other temperatures the parts change size, and if the two materials expand at different rates the fit changes with them. *(Mallare L02, slide 23)*

The case on slide 23 is a **steel bearing with a p6 interference fit pressed into an aluminium gearbox housing (H7)**, with the gearbox running at 120 °C. Aluminium expands about twice as much as steel for the same temperature rise, so **the bore grows more than the bearing and the interference is reduced**. If the loss exceeds the interference the fit was assembled with, the bearing outer ring comes loose and can turn in the housing.

The size of the effect, with typical coefficients $\alpha_{\text{Al}} = 23 \times 10^{-6}$/°C and $\alpha_{\text{steel}} = 12 \times 10^{-6}$/°C, a 40 mm fit diameter and the 100 °C rise from 20 °C to 120 °C:

$\Delta = (\alpha_{\text{Al}} - \alpha_{\text{steel}})\,d\,\Delta T$

$\Delta = (23 - 12) \times 10^{-6}\ /^\circ\text{C} \times 40\ \text{mm} \times 100\ ^\circ\text{C} = 0.044\ \text{mm}$

The largest interference of a 40 H7/p6 fit is 0.042 mm (Worked Example 2). **The whole interference is lost at operating temperature.**[^thermal-illustration]

The same property is used deliberately in assembly: a housing is heated, or a sleeve is chilled in liquid nitrogen, so that an interference fit can be assembled without force. *(Mallare L02, slides 9 and 23)*

![[14.2-20-sleeve-frozen-in-nitrogen.png|240]]
*An engine sleeve chilled in liquid nitrogen shrinks enough to slide into its bore. Slide 23.*

> [!tip] Quick fact
> Tolerances are specified at 20 °C. A warmer aluminium housing loosens a press fit on a steel part.

### 6.3 Cost against tolerance

**As the tolerance tightens, manufacturing cost rises steeply.** *(Mallare L02, slide 24)*

| Process | Tolerance, inch | Approximate relative cost, % |
|---|---|---|
| Rough machining | ±0.030 | 100 |
| Standard machining | ±0.005 | 200 |
| Fine machining | ±0.001 | 440 |
| Very fine machining | ±0.0005 | 720 |
| Fine grinding | ±0.0002 | 1400 |
| Very fine grinding | ±0.0001 | 2400 |
| Lapping, polishing | ±0.00005 | 4500 |

*(Mallare L02, slide 24; chart after N. E. Woldman)*

![[14.2-21-relative-cost-of-tolerance.png|420]]
*Approximate relative cost of progressively tighter tolerances, from rough machining to lapping (after Woldman). Slide 24.*

The lecture's example is a door-hinge pin. **10 H4/g3** and **10 H9/d9** both work as a hinge. The first needs precision grinding in a temperature-controlled room; the second is turned on an ordinary lathe in minutes. **The correct tolerance is the widest one that still lets the part do its job.** *(Mallare L02, slide 24)*

> [!tip] Quick fact
> As the tolerance tightens, manufacturing cost rises steeply.

### 6.4 Selective assembly

> [!info] Selective assembly
> **Selective assembly** is the practice of making parts to wide, inexpensive tolerances, measuring every part, sorting the parts into groups by actual size, and assembling each part with a mate from the matching group.
>
> A slightly oversize hole is paired with a slightly oversize shaft, so the fit is close although neither part was made to a close tolerance.
>
> Application: matching pistons to cylinder bores in engine manufacture.
>
> *(Mallare L02, slide 25)*

![[14.2-22-selective-assembly-bins.png|400]]
*Selective assembly: parts measured and sorted into size bins, then matched bin to bin. Slide 25.*

The price is that **parts are no longer fully interchangeable**: a replacement has to come from the right size group.

## 7. Geometric dimensioning and tolerancing (GD&T)

**Size tolerance controls how big a part is. It does not control the part's shape or orientation.** A shaft can be within its diameter limits everywhere and still be bent, in which case it will not enter its bearings. *(Mallare L02, slide 26)*

> [!info] GD&T
> **Geometric dimensioning and tolerancing** is a system of symbols and rules that describes the nominal geometry of a part and its allowable geometric variation.
>
> Standards: **ASME Y14.5** and **ISO 1101**.
>
> *(Mallare L02, slide 26)*

A geometric tolerance is stated in a **feature control frame**, read from left to right: the **geometric characteristic symbol**, the **tolerance value** (preceded by a diameter symbol when the tolerance zone is cylindrical, and followed by any modifier), then the **primary, secondary and tertiary datums**. *(Mallare L02, slide 26)*

![[14.2-23-feature-control-frame.png|400]]
*Feature control frame: symbol, diameter sign, tolerance, modifier, then primary, secondary and tertiary datums. Slide 26.*

| Group | Characteristic | What it ensures | Datum needed |
|---|---|---|---|
| **Form** (shape of one feature by itself) | **Flatness** | A surface does not depart from a flat plane | No |
| | **Straightness** | An axis or a line on a surface is straight | No |
| | **Circularity** | Each cross-section is round | No |
| | **Cylindricity** | A cylinder is round and straight along its whole length | No |
| **Orientation** (one feature relative to another) | **Perpendicularity** | A surface is at 90° to a datum plane | Yes |
| | **Parallelism** | A surface is parallel to a datum plane | Yes |
| | **Angularity** | A surface is at a stated angle to a datum | Yes |
| **Location** | **True position** | A feature such as a bolt hole lies within a tolerance zone centred on its exact theoretical location | Yes |
| **Runout** | **Runout, total runout** | The surface of a rotating part does not wobble by more than the stated amount | Yes |

*(Mallare L02, slides 27 and 28)*

![[14.2-24-form-tolerance-symbols.png|260]]
*Form tolerance symbols: circularity, straightness, flatness, cylindricity. Slide 27.*

![[14.2-25-orientation-tolerance-symbols.png|320]]
*Orientation tolerance symbols: perpendicularity, parallelism, angularity (need a datum). Slide 27.*

![[14.2-26-true-position-callout.png|300]]
*True position callout, read left to right. Slide 28.*

![[14.2-27-position-tolerance-zone.png|260]]
*Position tolerance on a drawing and what it means: the true hole centre and the round tolerance zone around it. Slide 28.*

> [!info] Datum
> A **datum** is a reference plane, axis or point from which a geometric tolerance is measured. Form tolerances need none; orientation, location and runout tolerances do.
>
> *(Mallare L02, slide 27)*

**Runout is checked with a dial indicator** held against the surface while the part is turned through 360°. The total movement of the needle must not exceed the runout tolerance. It matters most for high-speed rotating parts such as turbine rotors and crankshafts, where wobble becomes vibration. *(Mallare L02, slide 28)*

![[14.2-28-runout-check.png|320]]
*Runout: a dial indicator on the surface while the part turns about datum A; the reading must stay within 0.03 mm. Slide 28.*

> [!tip] Quick fact
> Size tolerance does not control shape or orientation. Form tolerances need no datum; orientation, location and runout tolerances do.
> Standards: ASME Y14.5 and ISO 1101 for GD&T; ISO 286 for limits and fits.

## 8. Worked examples

![[14.2-15-journal-bearing-assembly.png|340]]
*Journal bearing assembly, for Worked Example 1. Slide 19.*

> [!example] Worked Example 1. Clearance fit, 60 H7/e7 (Exam Example)
> A journal bearing assembly is specified as 60 H7/e7. From ISO tables: hole 60 H7, upper limit 60.030 mm, lower limit 60.000 mm; shaft 60 e7, upper limit 59.940 mm, lower limit 59.910 mm. Find the maximum clearance and the minimum clearance (allowance). *(Mallare L02, slide 19)*
>
> **Basis.** Clearance is hole minus shaft.
>
> **Maximum clearance** (largest hole, smallest shaft)
>
> $C_{max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$
>
> $C_{max} = 60.030 - 59.910 = 0.120\ \text{mm}$
>
> **Minimum clearance** (smallest hole, largest shaft)
>
> $C_{min} = \text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$
>
> $C_{min} = 60.000 - 59.940 = 0.060\ \text{mm}$
>
> > [!success] Answer
> > Maximum clearance **0.120 mm**; minimum clearance (allowance) **0.060 mm**.

![[14.2-16-gear-for-press-fit.png|260]]
*Steel gear pressed onto a motor shaft, for Worked Example 2. Slide 20.*

Check with tolerances: hole 0.030 mm, shaft 0.030 mm; $C_{max} - C_{min} = 0.060\ \text{mm}$, the sum of the two tolerances. This holds for every fit and is a quick test of the arithmetic.

> [!example] Worked Example 2. Interference fit, 40 H7/p6
> A steel gear is pressed onto a motor shaft, specified as 40 H7/p6. From ISO tables: hole 40 H7, upper limit 40.025 mm, lower limit 40.000 mm; shaft 40 p6, upper limit 40.042 mm, lower limit 40.026 mm. Find the maximum and minimum interference. *(Mallare L02, slide 20)*
>
> **Basis.** Interference is shaft minus hole.
>
> **Maximum interference** (largest shaft, smallest hole)
>
> $I_{max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$
>
> $I_{max} = 40.042 - 40.000 = 0.042\ \text{mm}$
>
> **Minimum interference** (smallest shaft, largest hole)
>
> $I_{min} = \text{LL}_{\text{shaft}} - \text{UL}_{\text{hole}}$
>
> $I_{min} = 40.026 - 40.025 = 0.001\ \text{mm}$
>
> > [!success] Answer
> > Maximum interference **0.042 mm**; minimum interference **0.001 mm**.

The minimum is positive, so every pair of parts within limits is a press fit, but at 0.001 mm the loosest pair transmits very little torque. Check: $0.042 - 0.001 = 0.041 = 0.025 + 0.016$, the two tolerances.

> [!example] Worked Example 3. Transition fit, 50 H7/k6 (Exam Example)
> A locating pin is inserted into a fixture, specified as 50 H7/k6. Hole 50 H7: upper limit 50.025 mm, lower limit 50.000 mm. Shaft 50 k6: upper limit 50.018 mm, lower limit 50.002 mm. Find the maximum clearance and the maximum interference. *(Mallare L02, slide 21)*
>
> **Basis.** The zones overlap, so both a clearance and an interference are possible.
>
> **Maximum clearance** (largest hole, smallest shaft)
>
> $C_{max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$
>
> $C_{max} = 50.025 - 50.002 = 0.023\ \text{mm}$
>
> **Maximum interference** (largest shaft, smallest hole)
>
> $I_{max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$
>
> $I_{max} = 50.018 - 50.000 = 0.018\ \text{mm}$
>
> > [!success] Answer
> > Maximum clearance **0.023 mm**; maximum interference **0.018 mm**.

Check: $0.023 + 0.018 = 0.041 = 0.025 + 0.016$. For a transition fit the two maxima add to the sum of the tolerances.

> [!example] Worked Example 4. Tolerance stack-up of three plates
> Three steel plates are bolted together as a spacer block. Each plate is specified as $20 \pm 0.1$ mm thick. The block must fit inside a bracket exactly 60.2 mm wide. Will it always fit? *(Mallare L02, slide 22)*
>
> **Basis.** Worst case: every plate at the same limit.
>
> **Largest block**
>
> $t_{max} = 3 \times (20 + 0.1) = 60.3\ \text{mm}$
>
> **Smallest block**
>
> $t_{min} = 3 \times (20 - 0.1) = 59.7\ \text{mm}$
>
> **Comparison with the bracket**
>
> $60.3\ \text{mm} > 60.2\ \text{mm}$
>
> > [!success] Answer
> > **No.** The block is $60 \pm 0.3$ mm. Any block thicker than 60.2 mm does not enter the bracket; the largest overshoots by 0.1 mm.

To guarantee assembly with a 60.2 mm opening, the stack must not exceed $60 + 0.2$, so each plate may be at most $20 + 0.0667$ mm; a specification of $20 \pm 0.06$ mm would do. Alternatively the bracket is opened to at least 60.3 mm.

## 9. Self-checks

> [!question]- 1. A hole is dimensioned 25.000 to 25.021 mm and its shaft 24.980 to 24.993 mm. Find the tolerance on each, the allowance, and the type of fit.
> > [!success]- Answer
> > Hole tolerance $25.021 - 25.000 = 0.021$ mm. Shaft tolerance $24.993 - 24.980 = 0.013$ mm. Allowance $=$ smallest hole $-$ largest shaft $= 25.000 - 24.993 = 0.007$ mm, positive, so a clearance fit. Maximum clearance $25.021 - 24.980 = 0.041$ mm.

> [!question]- 2. Is $30^{+0.02}_{-0.01}$ a unilateral or a bilateral tolerance, and what is its tolerance?
> > [!success]- Answer
> > Bilateral: variation is allowed on both sides of the basic size, although not equally. Tolerance $= 0.02 - (-0.01) = 0.03$ mm.

> [!question]- 3. For a shaft, is the maximum material condition the upper or the lower limit? For a hole?
> > [!success]- Answer
> > Shaft: upper limit, because the largest shaft has the most material. Hole: lower limit, because the smallest hole leaves the most material in the part.

> [!question]- 4. In 80 G7/h6, which system is used, which part has the closer tolerance, and what kind of fit results?
> > [!success]- Answer
> > Shaft-basis, because the shaft is h (upper limit at the basic size) and the hole letter is not H. The shaft has the closer tolerance, IT6 against IT7. G is on the clearance side, so it is a clearance (sliding) fit, the shaft-basis counterpart of H7/g6.

> [!question]- 5. Why is the hole-basis system preferred?
> > [!success]- Answer
> > Holes are made with fixed-size tools (drills, reamers, broaches), while a shaft diameter is freely adjustable on a lathe. Holding the hole to one standard size and varying the shaft needs fewer special tools.

> [!question]- 6. A calculation for a supposed clearance fit gives a minimum clearance of −0.004 mm and a maximum clearance of +0.030 mm. What kind of fit is it?
> > [!success]- Answer
> > A transition fit. The negative value is a maximum interference of 0.004 mm; the fit can come out either way.

> [!question]- 7. A shaft is within its diameter limits at every cross-section but will not pass through two aligned bearings. Which kind of tolerance was missing from the drawing?
> > [!success]- Answer
> > A geometric (form) tolerance, here straightness of the axis. Size limits control diameter only, not shape.

> [!question]- 8. Four spacers of $12.5 \pm 0.05$ mm are stacked. What are the limits of the stack?
> > [!success]- Answer
> > $4 \times 12.5 = 50$ mm, with tolerances adding: $50 \pm 0.20$ mm, that is 49.80 to 50.20 mm.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Tolerance | Upper limit − Lower limit (always positive) |
| Upper deviation | Upper limit − Basic size |
| Lower deviation | Lower limit − Basic size |
| Allowance | Lower limit of hole − Upper limit of shaft |
| Maximum clearance | Upper limit of hole − Lower limit of shaft |
| Minimum clearance | Lower limit of hole − Upper limit of shaft |
| Maximum interference | Upper limit of shaft − Lower limit of hole |
| Minimum interference | Lower limit of shaft − Upper limit of hole |
| Check | (Max − min clearance) or (max − min interference) or (max clearance + max interference, transition) = hole tolerance + shaft tolerance |
| Worst-case stack-up | Sum of basic sizes ± sum of tolerances |
| Change of fit with temperature | $(\alpha_{\text{hole part}} - \alpha_{\text{shaft part}})\,d\,\Delta T$ added to the clearance |

| Symbol in an ISO code | Meaning |
|---|---|
| Capital letter | Hole fundamental deviation (position of zone) |
| Lowercase letter | Shaft fundamental deviation |
| Number | IT grade (size of zone); lower is tighter |
| H | Hole with lower deviation zero (hole-basis) |
| h | Shaft with upper deviation zero (shaft-basis) |

## Appendix B. Board traps

1. **Tolerance has no sign.** Deviations do.
2. **Allowance is not tolerance.** Allowance is between two parts and is intentional; tolerance is on one part.
3. **Allowance is taken at maximum material condition:** smallest hole and largest shaft.
4. **MMC of a hole is its smallest size**, not its largest.
5. **Maximum clearance pairs the largest hole with the smallest shaft.** Pairing largest with largest is the commonest slip.
6. **A transition fit is asked for maximum clearance and maximum interference**, not maximum and minimum of one kind.
7. **Capital letter is the hole, lowercase is the shaft.**
8. **Lower IT number means tighter tolerance.** IT6 is finer than IT7.
9. **H hole: lower limit equals basic size. h shaft: upper limit equals basic size.**
10. **Holes A to H and shafts a to h are on the clearance side; P to ZC and p to zc on the interference side.**
11. **Hole-basis is the usual system** because holes are cut with fixed-size tools.
12. **Tolerances in a stack add;** they do not average out in a worst-case check.
13. **Unilateral means one direction only;** an unequal plus and minus is still bilateral.
14. **A warmer aluminium housing loosens a press fit on a steel part;** it does not tighten it.
15. **Form tolerances need no datum;** orientation, location and runout tolerances do.
16. **GD&T standards are ASME Y14.5 and ISO 1101; limits and fits are ISO 286.**

## Appendix C. Source index

**Mallare, Chapter 2 Tolerance and Manufacturing Allowance**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Introduction to limits, fits and tolerances | 1 |
| 3 | Nominal size, basic size, actual size, deviation | 1 |
| 4 | Limits of size, tolerance | 1 |
| 5 | Unilateral and bilateral tolerance | 1.1 |
| 6 | Allowance, maximum material condition | 2 |
| 7 to 10 | The three types of fits | 2 |
| 11 | Clearance fit calculations | 3.1 |
| 12 | Interference fit calculations | 3.2 |
| 13 | Basis of fit systems | 4 |
| 14 | Hole-basis system as the industry standard | 4 |
| 15 | ISO system of limits and fits; table of fits | 5.1, 5.4 |
| 16 | IT grades | 5.3 |
| 17 | Fundamental deviations | 5.2 |
| 18 | Common ISO fits and applications | 5.4 |
| 19 | Exam example, clearance, 60 H7/e7 | Worked Example 1 |
| 20 | Example, interference, 40 H7/p6 | Worked Example 2 |
| 21 | Exam example, transition, 50 H7/k6 | 3.3, Worked Example 3 |
| 22 | Tolerance stack-up | 6.1, Worked Example 4 |
| 23 | Temperature and fits | 6.2 |
| 24 | Cost against specification | 6.3 |
| 25 | Selective assembly | 6.4 |
| 26 | GD&T, feature control frame | 7 |
| 27 | Form and orientation symbols | 7 |
| 28 | Location and runout | 7 |
| 29 | End slide | not used (title) |

[^close-running]: The table on slide 15 lists the close running fit as H8/f8 and F8/h8, and it is reproduced here as shown. The preferred fits of ISO 286 and ANSI B4.2 give this fit as H8/f7 and F8/h7, with the shaft one grade finer than the hole. *(Mallare L02, slide 15)*

[^thermal-illustration]: Slide 23 poses the question without numbers. The coefficients and the 40 mm diameter used here are typical values chosen to show the size of the effect; the conclusion, that the housing expands more than the bearing and the fit loosens, does not depend on them. *(Mallare L02, slide 23)*
