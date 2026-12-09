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
  - fundamental deviation, IT grade and standard tolerance unit i
  - thermal fit loss and shrink-fit assembly
  - selective assembly and tolerance stack-up
  - GD&T form, orientation, location and runout
sources:
  - "Mallare, Chapter 2 Tolerance and Manufacturing Allowance, slides 1-29"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 3 Manufacturing Considerations in Machine Design (Limits, Fits and Tolerances)"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Tolerances, fits & standards]]"
  - "[[Production Systems and Process Selection]]"
---
# Tolerances and Manufacturing Allowances

> [!abstract] Overview
> - **Section 1** establishes the design vocabulary of limits, signed deviations, absolute tolerances, and unilateral against bilateral tolerancing.
> - **Section 2** separates intentional allowance from manufacturing tolerance through maximum material condition (MMC) and classifies clearance, interference, and transition fits.
> - **Section 3** derives the four fit-extreme subtraction formulas and the fit-spread check across all three fit classes.
> - **Section 4** compares hole-basis and shaft-basis systems through shop tooling economics.
> - **Section 5** decodes ISO 286 fit designations (such as 50 H7/g6), fundamental deviation letters, IT grades, standard tolerance unit $i$, and preferred machine-design pairings.
> - **Section 6** applies tolerances to real assemblies: worst-case against RSS stack-up, differential thermal expansion in service and shrink-fitting, cost escalation, and selective assembly.
> - **Section 7** introduces geometric dimensioning and tolerancing (GD&T) feature control frames, datums, form, orientation, location, and dial-indicator runout inspection.
> - **Section 8** works five complete problems (60 H7/e7, 40 H7/p6, 50 H7/k6, three-plate stack-up, and thermal fit loss with shrink-fit heating), followed by self-checks, the 3-Minute Solving Guide, and Appendices A through C.

**Sources.** Mallare, *Chapter 2: Tolerance and Manufacturing Allowance*, 29 slides, cited as *(Mallare L02, slide n)*; Khurmi and Gupta, *A Textbook of Machine Design* (14th ed.), Chapter 3 (*Manufacturing Considerations in Machine Design*, tolerance zone nomenclature and ISO 286 tolerance unit), cited as *(Khurmi Ch. 3)*.

**How to read this pack.** Sections 1, 2, 4, 5, and 7 establish design terminology, ISO coding, and GD&T conventions tested in conceptual board items. Sections 3, 6, and 8 carry the quantitative methods: limit subtractions, fit-spread checks, stack-up bounds, and thermal clearance changes.

**Assumed background.** Shop-floor limits, ANSI/ASME B4.1 inch fits, screw thread classes, and Renard preferred numbers are covered in [[Tolerances, fits & standards]]. Process capability indices ($C_p$, $C_{pk}$), machining surface roughness, and DFMA datum selection come from [[Production Systems and Process Selection]]. This pack narrows those standards to Machine Design 1 component specification (bearings, gears, hubs, and locating pins). The hoop and radial stresses inside a press-fit hub belong to [[Introduction to Machine Design]], [[Shaft Design]], and [[Keys and Couplings]].

## 1. Basic terms of limits and tolerances

Picture a maintenance technician pulling a replacement bronze bushing and steel shaft out of a storeroom to rebuild a centrifugal pump. If the shop had to file the shaft or hand-scrape the bore every time a bearing wore out, mass-produced machinery could not be serviced in the field. Because spindle runout, tool wear, and thermal drift prevent any lathe or mill from cutting the exact same micron twice, the machine designer specifies a permissible size band on the drawing so that any in-spec shaft drops into any in-spec bore and performs as intended. *(Mallare L02, slide 2)*

**The engineering goal is interchangeability:** a replacement component taken from stock assembles and runs without custom fitting or re-machining. *(Mallare L02, slide 2)*

> [!info] Nominal size
> **Nominal size** is the size used for general identification, such as a "1/2 inch" pipe. It is a trade name rather than the exact measured dimension.
>
> *(Mallare L02, slide 3)*

> [!info] Basic size
> **Basic size** is the exact theoretical size from which the limits of variation are derived. On a tolerance diagram it is drawn as the **zero line**.
>
> Example: for $\varnothing 50 \pm 0.05$ mm, the basic size is exactly 50.000 mm.
>
> *(Mallare L02, slide 3)*

> [!info] Actual size
> **Actual size** is the physical dimension measured on the finished part after machining.
>
> *(Mallare L02, slide 3)*

> [!info] Deviation
> **Deviation** is the algebraic difference between a size (actual, maximum, or minimum) and the basic size. The **upper deviation** corresponds to the maximum limit and the **lower deviation** corresponds to the minimum limit. Every deviation carries an explicit plus or minus sign.
>
> Formula: $\text{Upper deviation} = \text{Upper limit} - \text{Basic size}$; $\text{Lower deviation} = \text{Lower limit} - \text{Basic size}$
>
> Example: a shaft with limits 59.940 mm and 59.910 mm on a 60.000 mm basic size has an upper deviation of $-0.060$ mm and a lower deviation of $-0.090$ mm.
>
> *(Mallare L02, slide 3)*

![[14.2-02-tolerance-zone-terms.webp|480]]
*Hole and shaft against the zero line (basic size): upper and lower deviations, tolerance zone, and maximum and minimum sizes. Slide 3; Khurmi Fig. 3.3.*

> [!info] Limits of size
> **Limits of size** are the two extreme permissible sizes between which the actual size must lie: the **upper (maximum) limit** and the **lower (minimum) limit**.
>
> *(Mallare L02, slide 4)*

> [!info] Tolerance
> **Tolerance** is the total permissible variation in size of a single part.
>
> Formula: $\text{Tolerance} = \text{Upper limit} - \text{Lower limit} = \text{Upper deviation} - \text{Lower deviation}$
>
> **Tolerance is an absolute value:** it is always positive and has no sign.
>
> Example: hole limits 60.030 mm and 60.000 mm give a tolerance of 0.030 mm.
>
> *(Mallare L02, slide 4)*

![[14.2-03-limits-of-size.webp|440]]
*Limits of size: upper and lower limits of the hole and the shaft, the tolerance of each part, and the allowance between them. Slide 4.*

Deviation and tolerance serve distinct roles on a drawing. **A deviation locates one boundary relative to the basic size and carries a sign; the tolerance measures the width between the two boundaries and is always positive.**

> [!tip] Quick fact
> Tolerance is always positive and unsigned; deviations always carry a $+$ or $-$ sign relative to the basic size (zero line).

### 1.1 Unilateral and bilateral tolerance

When a designer allocates the permissible band around the basic size, the choice depends on how the cutting tool physically behaves in the shop. A twist drill deflects and runs out slightly, so it tends to cut a hole oversize rather than undersize; allowing variation only upward matches the tool's natural bias. Turning a shaft on a lathe or cutting a slot on a mill can drift either side of target as the insert wears or the operator adjusts the handwheel, so variation is permitted in both directions. *(Mallare L02, slide 5)*

| Feature | **Unilateral tolerance** | **Bilateral tolerance** |
|---|---|---|
| Direction from basic size | One direction only (wholly above or wholly below) | Both directions (above and below) |
| Drawing examples | $50^{+0.05}_{-0.00}$ mm or $50^{+0.00}_{-0.05}$ mm | $50 \pm 0.05$ mm or $50^{+0.02}_{-0.03}$ mm |
| Why used in practice | Standard for drilled and reamed holes (and ISO H/h baselines), where one limit sits squarely on the basic size so changing the tolerance grade does not shift the minimum clearance | Common for lathe-turned and milled features where tool wear and setup drift occur in either direction |

*(Mallare L02, slide 5)*

![[14.2-04-unilateral-tolerance.webp|220]]
*Unilateral tolerance: the size varies in one direction only from the basic size. Slide 5.*

![[14.2-05-bilateral-tolerance.webp|220]]
*Bilateral tolerance: the size varies in both directions from the basic size. Slide 5.*

A bilateral tolerance does not have to be symmetric. A callout of $50^{+0.02}_{-0.03}$ mm allows variation on both sides of 50.000 mm, so it is bilateral with a total tolerance of $0.02 - (-0.03) = 0.05$ mm.

> [!tip] Quick fact
> Unilateral means one direction only from the basic size (one deviation is zero). An unequal plus and minus such as $50^{+0.02}_{-0.03}$ mm is still bilateral.

## 2. Allowance and types of fit

Picture a bronze journal bearing supporting a rotating motor shaft beside a steel gear pressed onto the same shaft. Both joints sit on the same nominal diameter, yet they must behave in opposite ways: the bearing needs a controlled oil film so the shaft spins freely without seizing, while the gear hub must grip the shaft tightly enough to transmit torque without slipping. Controlling that intentional tightness or looseness between two mating parts is the job of **allowance**, which is completely separate from each part's individual machining tolerance. *(Mallare L02, slides 6 and 7)*

> [!info] Allowance
> **Allowance** is the **intentional, designed** difference between the maximum material limits of two mating parts: the smallest hole and the largest shaft.
>
> Formula: $\text{Allowance} = \text{Lower limit of hole} - \text{Upper limit of shaft}$
>
> A positive allowance equals the **minimum clearance**; a negative allowance equals the **maximum interference** (with sign reversed).
>
> *(Mallare L02, slide 6)*

![[14.2-06-maximum-and-minimum-allowance.webp|360]]
*Maximum and minimum clearance/allowance geometry between a mating shaft and hole. Slide 6.*

**Allowance dictates the functional fit between two parts; tolerance only bounds manufacturing inaccuracy on a single part.** Allowance is a functional design decision about how loose or tight the joint must be, whereas tolerance is the workshop concession that keeps machining affordable. *(Mallare L02, slide 6)*

> [!info] Maximum material condition (MMC)
> **Maximum material condition (MMC)** is the limit at which a part contains the greatest amount of solid material permitted by its size tolerance.
>
> For a **shaft** (external feature), MMC is the **upper limit** (largest shaft). For a **hole** (internal feature), MMC is the **lower limit** (smallest hole, which leaves the thickest surrounding wall).
>
> *(Mallare L02, slide 6)*

Why is allowance always defined at MMC? Pairing the smallest permissible hole with the largest permissible shaft produces the **tightest assembly** that can ever come off the production line. If a clearance fit still has room for an oil film at MMC, every looser pair will also clear; if an interference fit does not burst the hub at MMC, every looser pair will also survive assembly.

> [!info] Fit
> **Fit** is the mechanical relationship resulting from the difference in size between two mating parts before assembly.
>
> *(Mallare L02, slide 7)*

![[14.2-08-piston-clearance-fit.webp|280]]
*Clearance fit: the piston diameter ($d$) is always smaller than the cylinder bore ($D$) so reciprocating motion stays free. Slide 8.*

| Fit class | Zone relationship | Sign of allowance | Assembly method | Machine design examples |
|---|---|---|---|---|
| **Clearance fit** | Shaft zone lies wholly below hole zone | Always positive | Drops or slides together by hand | Door hinges, hydrodynamic journal bearings, pistons in cylinders, chain pins in rollers |
| **Interference fit** | Shaft zone lies wholly above hole zone | Always negative | Hydraulic press, heating the hub, or chilling the shaft | Rolling bearing pressed onto an axle, steel gear hub on a motor shaft, cylinder liner shrunk into an engine block |
| **Transition fit** | Hole and shaft tolerance zones overlap | Either sign (positive or negative) | Light hand press or soft mallet; actual pair yields slight clearance or slight interference | Precision locating dowels, piston pin in its bushing, coupling spigots |

*(Mallare L02, slides 7 to 10)*

![[14.2-09-piston-pin-assembly.webp|300]]
*Piston, piston pin, connecting rod, and bushing showing how clearance, transition, and interference fits coexist inside one engine assembly. Slide 10.*

![[14.2-01-tolerance-zones-three-fits.webp|600]]
*Tolerance zones of the three worked examples in Section 8, drawn from the ISO limits on slides 19 to 21. In all three, the H7 hole zone sits on the zero line while the shaft zone shifts to set the fit.*

**Inspecting the zone diagram identifies the fit class before any arithmetic.** When the shaft zone sits completely below the hole zone, every pair has clearance. When it sits completely above, every pair has interference. When the two zones overlap, the fit is a transition fit.

> [!tip] Quick fact
> Allowance is intentional and acts between two mating parts; tolerance acts on one part alone.
> MMC of a hole is its **smallest** size (lower limit); MMC of a shaft is its **largest** size (upper limit).

## 3. Fit calculations

In practice, a designer checks the two physical extremes of any mating pair: the loosest possible assembly (which governs play, leakage, vibration, or loss of press-fit grip) and the tightest possible assembly (which governs seizure, oil-film starvation, or hub bursting stress). Every fit quantity is a direct subtraction of one hole limit and one shaft limit; the entire skill lies in pairing the correct extremes.

### 3.1 Clearance fit

In a clearance fit, the hole is always larger than the shaft, so we calculate the loosest gap (maximum clearance) and the tightest gap (minimum clearance, which equals the allowance). *(Mallare L02, slide 11)*

| Quantity | Physical condition | Formula |
|---|---|---|
| **Maximum clearance** ($C_{\max}$) | Loosest pair: largest hole with smallest shaft (LMC) | $C_{\max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$ |
| **Minimum clearance** ($C_{\min}$ = allowance) | Tightest pair: smallest hole with largest shaft (MMC) | $C_{\min} = \text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$ |

*(Mallare L02, slide 11)*

![[14.2-10-bolt-in-clearance-hole.webp|300]]
*A bolt seated in a clearance hole where the bore always exceeds the shank diameter. Slide 11.*

![[14.2-11-hole-and-shaft-limits.webp|300]]
*Hole and shaft limits for a clearance fit: maximum clearance pairs the largest hole with the smallest shaft, and minimum clearance pairs the smallest hole with the largest shaft. Slide 11.*

> [!tip] Quick fact
> Maximum clearance pairs the largest hole with the smallest shaft. Subtracting upper limit minus upper limit is the most common exam error.

### 3.2 Interference fit

In an interference fit, the shaft diameter always exceeds the bore diameter, so metal must elastically compress (shaft) and expand (hub) during assembly. The math is the reverse subtraction (shaft minus hole): maximum interference dictates the peak pressing force and hub hoop stress, while minimum interference verifies that even the loosest pair still grips tightly enough to transmit torque. *(Mallare L02, slide 12)*

| Quantity | Physical condition | Formula |
|---|---|---|
| **Maximum interference** ($I_{\max}$) | Tightest pair (MMC): largest shaft with smallest hole; peak assembly force and hub stress | $I_{\max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$ |
| **Minimum interference** ($I_{\min}$) | Loosest pair (LMC): smallest shaft with largest hole; must stay positive to guarantee grip | $I_{\min} = \text{LL}_{\text{shaft}} - \text{UL}_{\text{hole}}$ |

*(Mallare L02, slide 12)*

![[14.2-29-interference-fit-limits.webp|520]]
*Interference fit limits for 40 H7/p6: the shaft tolerance zone lies wholly above the hole zone ($I_{\max} = 0.042$ mm, $I_{\min} = 0.001$ mm, and $I_{\max} - I_{\min} = T_h + T_s = 0.041$ mm). Schematic from Mallare L02, slides 12 and 20.*

### 3.3 Transition fit

In a fixture locating pin or precision coupling spigot, the tolerance zones of hole and shaft overlap so that random pairs assemble with either a tiny clearance or a tiny interference. A transition fit therefore has **both a maximum clearance and a maximum interference**, computed from the exact same two maximum formulas *(Mallare L02, slide 21)*:

$$C_{\max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}} \qquad I_{\max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$$

![[14.2-17-floating-locating-pin.webp|360]]
*Locating pin in a fixture restricting workpiece motion along one axis while keeping alignment accurate. Slide 21.*

![[14.2-18-locating-pins.webp|300]]
*Locating pins seated in a fixture plate using a transition fit to eliminate play without requiring heavy press tonnage. Slide 21.*

> [!note] One rule and one arithmetic check for all three fits
> **Clearance is always hole minus shaft; interference is always shaft minus hole.** If a trial calculation of minimum clearance ($\text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$) turns out negative, the fit is not a clearance fit: that negative number is actually a maximum interference of the same magnitude.
>
> **Fit-spread identity (built-in check):** the total span between the two fit extremes always equals the sum of the two part tolerances ($T_h + T_s$):
> - Clearance fit: $C_{\max} - C_{\min} = T_h + T_s$
> - Interference fit: $I_{\max} - I_{\min} = T_h + T_s$
> - Transition fit: $C_{\max} + I_{\max} = T_h + T_s$

> [!tip] Quick fact
> Clearance = hole $-$ shaft; interference = shaft $-$ hole. For a transition fit, always report both maximum clearance and maximum interference, and verify that their sum equals $T_h + T_s$.

## 4. Basis of fit systems

Consider a factory producing 20 different gearboxes that all use 40 mm shafts. Some gears need a sliding fit, some bearings need a transition fit, and some hubs need a heavy press fit. If the shop varied both hole sizes and shaft sizes freely, it would need dozens of custom reamers, plug gauges, and broaches for every single nominal diameter. To keep tooling inventory small, engineers lock one mating member to a fixed baseline at the basic size and vary only the other member. *(Mallare L02, slide 13)*

| Feature | **Hole-basis system** | **Shaft-basis system** |
|---|---|---|
| Held constant | The hole | The shaft |
| Baseline rule | **Lower limit of hole = basic size** (ISO letter `H`, $EI = 0$) | **Upper limit of shaft = basic size** (ISO letter `h`, $es = 0$) |
| Varied to obtain fits | Shaft size (`a` to `zc`) | Hole size (`A` to `ZC`) |

*(Mallare L02, slide 13)*

![[14.2-12-hole-basis-and-shaft-basis.webp|440]]
*Hole-basis system (hole fixed at the zero line, shaft varied) compared with shaft-basis system (shaft fixed at the zero line, hole varied) across clearance, transition, and interference fits. Slide 13.*

**The hole-basis system is the universal standard in general mechanical engineering because of tooling economics.** Holes are cut and finished by **fixed-size tools** such as twist drills, reamers, broaches, and plug gauges, so every distinct hole diameter requires buying and stocking a separate precision tool. External shafts are turned on a lathe or ground on a cylindrical grinder, where the operator can dial in any outside diameter to the micron using the same cutting insert or grinding wheel. Holding the hole to one standard `H` size and adjusting the shaft is much cheaper. *(Mallare L02, slide 14)*

![[14.2-13-fixed-size-hole-tools.webp|360]]
*Internal hole-making operations rely on fixed-size tools: drilling, boring, reaming, tapping, spot facing, countersinking, and counterboring. Slide 14.*

**When shaft-basis is used instead:** when several parts with different fits must mount along a single continuous length of bought-in cold-drawn or precision-ground bar stock (such as a long line shaft carrying pulleys, collars, and bearings without stepped shoulders). Machining a different bore size into each hub is cheaper than turning stepped diameters along the entire shaft.

> [!tip] Quick fact
> Hole-basis (`H`) is the industry standard because holes require expensive fixed-size tools (drills, reamers, broaches), whereas shafts can be turned or ground to any diameter on a lathe or cylindrical grinder.

## 5. The ISO system of limits and fits

Global supply chains rely on a rolling-element bearing manufactured in Japan fitting directly onto a pump shaft turned in the Philippines. **ISO 286** provides a compact alphanumeric code that specifies both the position and width of the tolerance zones for any cylindrical fit without writing four decimal limits on every assembly drawing. *(Mallare L02, slide 15)*

### 5.1 Reading a fit designation

A complete ISO fit designation writes the basic size (in millimetres) followed by the hole tolerance class and the shaft tolerance class separated by a slash, such as **50 H7/g6**. *(Mallare L02, slide 15)*

| Code element | Example (`50 H7/g6`) | Meaning |
|---|---|---|
| Basic size | `50` | 50.000 mm nominal/basic diameter |
| **Capital letter** | `H` | Fundamental deviation of the **hole** (position of hole zone) |
| First number | `7` | IT grade of the **hole** (width of hole zone) |
| **Lowercase letter** | `g` | Fundamental deviation of the **shaft** (position of shaft zone) |
| Second number | `6` | IT grade of the **shaft** (width of shaft zone) |

- **The letter (fundamental deviation)** sets the **position** of the tolerance zone relative to the zero line.
- **The number (IT grade)** sets the **size (width)** of the tolerance zone.

**Why standard fits pair an IT7 hole with an IT6 shaft (such as H7/g6 or H7/p6):** finishing an external shaft diameter on a lathe or cylindrical grinder to IT6 costs roughly the same as boring or reaming an internal hole to IT7. Giving the hole one coarser grade saves shop cost without widening the total fit spread more than necessary.

> [!tip] Quick fact
> Capital letter = **hole**, lowercase letter = **shaft**. The letter fixes zone **position**; the IT number fixes zone **width**.

### 5.2 Fundamental deviation letters

ISO 286 assigns letters from `A` to `ZC` for holes and `a` to `zc` for shafts (omitting `I`, `L`, `O`, `Q`, `W` and their lowercase counterparts to avoid confusion with numerals and symbols). *(Mallare L02, slide 17)*

![[14.2-14-fundamental-deviation-letters.webp|340]]
*Position of the tolerance zone for each ISO fundamental deviation letter relative to the basic size (zero line): capital letters A to ZC for holes, lowercase a to zc for shafts. Slide 17.*

| Member | Clearance side | Baseline (zero line) | Transition region | Interference side |
|---|---|---|---|---|
| **Holes** (capital) | **A to H**: zone lies above the zero line | **H**: lower deviation $EI = 0$ (hole-basis) | **J, JS, K, M, N**: zone straddles or hugs zero line | **P to ZC**: zone lies below the zero line |
| **Shafts** (lowercase) | **a to h**: zone lies below the zero line | **h**: upper deviation $es = 0$ (shaft-basis) | **j, js, k, m, n**: zone straddles or hugs zero line | **p to zc**: zone lies above the zero line |

*(Mallare L02, slide 17)*

**`H` and `h` anchor the two fit systems.** Any fit written with `H` (such as `60 H7/e7`) is hole-basis because the hole's lower limit sits on the basic size. Any fit written with `h` paired against another hole letter (such as `80 G7/h6`) is shaft-basis because the shaft's upper limit sits on the basic size.

> [!tip] Quick fact
> `H` hole has lower limit = basic size ($EI = 0$). `h` shaft has upper limit = basic size ($es = 0$).
> Holes `A`–`H` and shafts `a`–`h` give clearance; `J`–`N` / `j`–`n` give transition; `P`–`ZC` / `p`–`zc` give interference.

### 5.3 IT grades and the standard tolerance unit

> [!info] International Tolerance (IT) grade
> An **IT grade** is one of 20 standardized precision grades (`IT01`, `IT0`, `IT1` through `IT18`) that fixes the magnitude of the tolerance zone for a given diameter step.
>
> **A lower IT number means a tighter, smaller tolerance:** IT6 is finer than IT7.
>
> *(Mallare L02, slide 16)*

| IT grade range | Class of work | Typical applications |
|---|---|---|
| **IT01 to IT4** | Ultra-precision | Master gauges, slip blocks, precision measuring instruments |
| **IT5 to IT7** | Precision fits | Rolling bearings, engine shafts and bores, machine-tool spindles |
| **IT8 to IT11** | General manufacturing | Standard lathe turning, milling, drilling, general machinery |
| **IT12 to IT18** | Coarse manufacturing | Sand casting, hot forging, sheet rolling, rough fabrication |

*(Mallare L02, slide 16)*

As established in [[Tolerances, fits & standards]], for grades `IT5` to `IT16` across diameters up to 500 mm, ISO 286 scales the tolerance width with basic size using the **standard tolerance unit** $i$ (in micrometres, $\mu\text{m}$), where $D = \sqrt{D_1 D_2}$ is the geometric mean of the diameter step boundaries in millimetres *(Khurmi Ch. 3)*:

$$i = 0.45\sqrt[3]{D} + 0.001\,D \quad (\mu\text{m})$$

For `IT6` the tolerance is $10i$, and for `IT7` it is $16i$. That physical scaling explains why the same `H7` grade widens as parts grow larger: in the 30 to 50 mm step ($D = \sqrt{30 \times 50} = 38.73$ mm, $i = 1.561\ \mu\text{m}$), `IT7` rounds to $25\ \mu\text{m}$ ($0.025$ mm) and `IT6` rounds to $16\ \mu\text{m}$ ($0.016$ mm); in the 50 to 80 mm step ($D = \sqrt{50 \times 80} = 63.25$ mm, $i = 1.856\ \mu\text{m}$), `IT7` rounds to $30\ \mu\text{m}$ ($0.030$ mm). Those are the exact tolerances appearing in Worked Examples 1, 2, and 3 below.

> [!tip] Quick fact
> Lower IT number = tighter tolerance (`IT6` < `IT7`). Within the same IT grade, larger nominal diameters receive wider tolerances because $i = 0.45\sqrt[3]{D} + 0.001D$.

### 5.4 Common preferred fits

| Fit class | Description | Hole-basis | Shaft-basis |
|---|---|---|---|
| **Clearance** | Loose running | H11/c11 | C11/h11 |
| | Free running | H9/d9 | D9/h9 |
| | Close running | H8/f8 | F8/h8 |
| | Sliding | H7/g6 | G7/h6 |
| | Locational clearance | H7/h6 | |
| **Transition** | Similar (locational) | H7/k6 | K7/h6 |
| | Fixed | H7/n6 | N7/h6 |
| **Interference** | Medium press | H7/p6 | P7/h6 |
| | Driving | H7/s6 | S7/h6 |
| | Forced | H7/u6 | U7/h6 |

*(Mallare L02, slide 15)*[^close-running]

Three hole-basis pairings cover a wide share of Machine Design 1 hardware *(Mallare L02, slide 18)*:

| Pairing | Fit character | Typical machine application |
|---|---|---|
| **H7/g6** (sliding) | Very small clearance; slides or rotates smoothly with no noticeable play | Clutch plates, sliding gear on a splined or plain shaft |
| **H7/h6** (locating) | Zero to slight clearance; assembles smoothly by hand | Precision locating dowels and removable guide bushings |
| **H7/p6** (medium press) | Definite interference; requires hydraulic pressing or thermal assembly | Permanent hubs, pressed-on gears, bearing rings carrying torque |

Against a standard `H7` hole, shaft tightness progresses monotonically as **`g6` (sliding clearance) < `k6` (transition, near zero) < `p6` (light/medium interference) < `s6` (heavy interference)**. *(Mallare L02, slide 18)*

> [!tip] Quick fact
> Memorize the three benchmark hole-basis fits: sliding **H7/g6**, locational clearance **H7/h6**, and medium press **H7/p6** (with **H7/k6** for transition and **H7/s6** for heavy drive).

## 6. Tolerances in practice

A fit that looks clean on a 20 °C drawing can still fail on the assembly floor or inside a hot gearbox. Four practical constraints govern real machine design: stack-up of chained dimensions, differential thermal expansion, exponential machining cost, and selective assembly.

### 6.1 Tolerance stack-up

Picture three machined steel spacer plates bolted side by side inside a rigid C-shaped bracket. Even if every single plate passes inspection at $20 \pm 0.1$ mm, an assembly built from three plates that all happen to sit near their upper limit will be $0.3$ mm thicker than nominal and jam at the bracket mouth. **When parts are stacked in a linear chain, their individual tolerances accumulate.** *(Mallare L02, slide 22)*

![[14.2-19-tolerance-stack-up.webp|340]]
*Four plates A, B, C, and D stacked into overall width X: their individual tolerances add directly in a worst-case check. Slide 22.*

For $n$ dimensions in a chain, the **worst-case** assembly range assumes every part hits its extreme limit simultaneously:

$$\text{Assembly}_{\text{worst-case}} = \sum_{k=1}^{n} B_k \pm \sum_{k=1}^{n} t_k$$

When parts come from stable, centered manufacturing processes ($C_{pk} \ge 1.33$, covered in [[Production Systems and Process Selection]]), the probability that all $n$ parts hit their upper limit together is tiny. High-volume designers therefore also evaluate the **statistical root-sum-square (RSS)** stack-up (derived in [[Tolerances, fits & standards]]):

$$t_{\text{RSS}} = \sqrt{\sum_{k=1}^{n} t_k^2}$$

On board exams, always compute the **worst-case** arithmetic sum unless the problem explicitly asks for statistical or RSS stack-up. Worked Example 4 applies both to three $20 \pm 0.1$ mm plates entering a 60.2 mm bracket.

> [!tip] Quick fact
> In a worst-case tolerance stack-up, tolerances always **add** ($\sum t_k$); they never cancel or average out.

### 6.2 Temperature and fits

**Standard ISO tolerances are defined at a reference temperature of 20 °C (ISO 1).** When a machine warms up in service, every metal part expands linearly according to $\Delta d = \alpha\,d\,\Delta T$. If the hole and shaft are made of different metals with different coefficients of thermal expansion $\alpha$, the fit itself changes with temperature. *(Mallare L02, slide 23)*

Consider a **steel rolling bearing outer ring pressed with a `p6` interference fit into an aluminum gearbox housing (`H7`)** at 20 °C, which then runs at 120 °C under full load. Because aluminum expands nearly twice as fast as steel ($\alpha_{\text{Al}} \approx 23 \times 10^{-6}\ /^\circ\text{C}$ vs. $\alpha_{\text{steel}} \approx 12 \times 10^{-6}\ /^\circ\text{C}$), the aluminum bore opens up faster than the steel bearing grows. The net change added to the clearance (equivalently, the reduction in interference) is:

$$\Delta = (\alpha_{\text{hole part}} - \alpha_{\text{shaft part}})\,d\,\Delta T$$

For a 40 mm diameter warming by $\Delta T = 120 - 20 = 100\ ^\circ\text{C}$, the interference drops by:

$$\Delta = (23 - 12) \times 10^{-6}\ /^\circ\text{C} \times 40\ \text{mm} \times 100\ ^\circ\text{C} = 0.044\ \text{mm}$$

Comparing this loss against a `40 H7/p6` fit (whose maximum interference at 20 °C is only $0.042$ mm from Worked Example 2), **even the tightest assembled pair loses 100% of its interference at 115.5 °C and turns into a loose clearance fit at 120 °C.** Once interference vanishes, the outer bearing ring creeps and spins inside the soft aluminum housing, rapidly destroying the bore.[^thermal-illustration]

![[14.2-30-thermal-fit-loss-al-steel.webp|540]]
*Differential thermal expansion of a 40 H7/p6 steel bearing in an aluminum housing from 20 °C to 120 °C: the bore grows 92 µm while the bearing grows 48 µm, so the joint loses 44 µm of interference and the tightest fit opens at 115.5 °C. Schematic after Mallare L02, slide 23.*

The same thermal expansion physics makes heavy interference assembly practical without scoring the mating surfaces: a technician heats the hub in an oil bath or induction heater so the bore expands past the shaft, or chills an engine cylinder sleeve in liquid nitrogen so it shrinks and drops straight into the block. *(Mallare L02, slides 9 and 23)*

![[14.2-20-sleeve-frozen-in-nitrogen.webp|240]]
*An engine cylinder sleeve chilled in liquid nitrogen shrinks enough to drop cleanly into its bore without press scoring. Slide 23.*

> [!tip] Quick fact
> Reference inspection temperature is **20 °C**. Heating an aluminum housing around a steel shaft or bearing **reduces** interference (adds clearance) because $\alpha_{\text{Al}} > \alpha_{\text{steel}}$.

### 6.3 Cost against tolerance

Tightening a tolerance does not raise cost linearly. Moving from standard turning to fine grinding or lapping adds extra machine setups, slower feed rates, temperature-controlled inspection, and higher scrap rates, so **manufacturing cost climbs exponentially as the tolerance band narrows.** *(Mallare L02, slide 24)*

| Process | Tolerance, inch | Approximate relative cost, % |
|---|---|---|
| Rough machining | $\pm 0.030$ | 100 |
| Standard machining | $\pm 0.005$ | 200 |
| Fine machining | $\pm 0.001$ | 440 |
| Very fine machining | $\pm 0.0005$ | 720 |
| Fine grinding | $\pm 0.0002$ | 1400 |
| Very fine grinding | $\pm 0.0001$ | 2400 |
| Lapping and polishing | $\pm 0.00005$ | 4500 |

*(Mallare L02, slide 24; chart after N. E. Woldman)*

![[14.2-21-relative-cost-of-tolerance.webp|420]]
*Approximate relative cost of progressively tighter dimensional tolerances from rough machining to lapping (after N. E. Woldman). Slide 24.*

Consider specifying a pin for a simple cabinet door hinge. Both `10 H4/g3` and `10 H9/d9` let the hinge swing, yet `10 H4/g3` demands precision grinding in a climate-controlled room while `10 H9/d9` comes off an ordinary lathe in minutes. **The right engineering tolerance is always the widest tolerance that still lets the machine perform its function.** *(Mallare L02, slide 24)*

> [!tip] Quick fact
> Manufacturing cost increases exponentially as tolerance narrows. Always specify the widest tolerance that satisfies function (detailed process-cost curves live in [[Production Systems and Process Selection]]).

### 6.4 Selective assembly

Sometimes a high-volume assembly, such as an automotive piston running inside an engine cylinder bore, requires an ultra-tight clearance that would be ruinously expensive to hold across every part by direct grinding (`IT4`). The shop solves this economic trap with **selective assembly**. *(Mallare L02, slide 25)*

> [!info] Selective assembly
> **Selective assembly** is the manufacturing practice of machining mating parts to wider, inexpensive tolerances, measuring 100% of finished parts, sorting them into narrow size bins (groups), and assembling each part exclusively with a mate from the matching bin.
>
> Example: a slightly oversize cylinder bore from Bin A is paired with a slightly oversize piston from Bin A, which yields a tight running clearance at standard machining cost.
>
> *(Mallare L02, slide 25)*

![[14.2-22-selective-assembly-bins.webp|400]]
*Selective assembly: parts machined to wide tolerances are measured, sorted into size bins, and matched bin-to-bin to achieve tight clearances cheaply. Slide 25.*

**The trade-off is loss of full interchangeability:** a field mechanic replacing a worn piston cannot grab any random stock piston; the replacement must match the cylinder's stamped size grade.

> [!tip] Quick fact
> Selective assembly achieves tight fits from wide, cheap part tolerances by 100% sorting into matched bins, at the cost of sacrificing full interchangeability.

## 7. Geometric dimensioning and tolerancing (GD&T)

Suppose a machinist turns a 40 mm pump shaft and checks it with a micrometer at ten stations along its length. Every reading sits cleanly inside 39.975 to 39.991 mm, yet when the technician slides the shaft through two aligned housing bearings, it binds solid because the shaft bowed slightly during heat treatment. **Linear size tolerances control only how big a feature is; they do not control whether the part is straight, flat, round, square, or running true.** *(Mallare L02, slide 26)*

> [!info] Geometric dimensioning and tolerancing (GD&T)
> **Geometric dimensioning and tolerancing (GD&T)** is a standardized symbolic language that defines the nominal geometry of a part and the allowable variation in form, orientation, location, and runout.
>
> Governing standards: **ASME Y14.5** and **ISO 1101**.
>
> *(Mallare L02, slide 26)*

A geometric tolerance is written inside a **feature control frame**, read strictly from left to right: (1) the **geometric characteristic symbol**, (2) the **tolerance value** (preceded by $\varnothing$ when the zone is cylindrical, and followed by any material modifier such as $\textcircled{M}$ for MMC), and (3) the **primary, secondary, and tertiary datum references** in order of precedence. *(Mallare L02, slide 26)*

![[14.2-23-feature-control-frame.webp|400]]
*Feature control frame read left to right: geometric symbol, cylindrical diameter symbol, tolerance value, modifier, and primary, secondary, and tertiary datums. Slide 26.*

| Control group | Characteristic | What it controls physically | Datum required? |
|---|---|---|---|
| **Form** (shape of a single feature by itself) | **Flatness** | Surface stays between two parallel planes (gasket faces, baseplates) | No |
| | **Straightness** | Axis or surface line does not bow (shafts, guide rods) | No |
| | **Circularity (roundness)** | Each 2D cross-section stays circular (bearing journals) | No |
| | **Cylindricity** | Entire 3D cylinder is simultaneously round, straight, and free of taper | No |
| **Orientation** (angle between features) | **Perpendicularity** | Surface or axis sits at $90^\circ$ to a datum (bearing shoulder to shaft axis) | Yes |
| | **Parallelism** | Surface or axis stays parallel to a datum (gearbox mating faces) | Yes |
| | **Angularity** | Surface or axis sits at a specified non-$90^\circ$ angle to a datum | Yes |
| **Location** | **True position** | Feature axis (such as a bolt-circle hole) lies inside a tolerance zone centered on its exact theoretical location | Yes |
| **Runout** | **Circular / total runout** | Surface wobble of a rotating part relative to its datum axis stays within limits | Yes |

*(Mallare L02, slides 27 and 28)*

![[14.2-24-form-tolerance-symbols.webp|260]]
*Form tolerance symbols: circularity, straightness, flatness, and cylindricity (no datum required). Slide 27.*

![[14.2-25-orientation-tolerance-symbols.webp|320]]
*Orientation tolerance symbols: perpendicularity, parallelism, and angularity (datum required). Slide 27.*

![[14.2-26-true-position-callout.webp|300]]
*True position callout read left to right from symbol and cylindrical tolerance zone through datum references. Slide 28.*

![[14.2-27-position-tolerance-zone.webp|260]]
*True position meaning on a drawing: the actual hole center must fall inside the circular tolerance zone centered on the exact theoretical coordinates. Slide 28.*

> [!info] Datum
> A **datum** is a theoretically exact reference plane, axis, or point from which geometric tolerances are measured. **Form tolerances never reference a datum** because they describe a feature's own shape; orientation, location, and runout tolerances always require a datum.
>
> *(Mallare L02, slide 27)*

**How runout is checked in the shop:** the shaft is mounted on its datum axis (between centers or on V-blocks), a **dial indicator** tip rests against the controlled surface, and the shaft is rotated through a full $360^\circ$. The total indicator reading (TIR) must stay within the callout value. Tight runout control is vital on high-speed turbine rotors, pump shafts, and crankshafts where eccentricity drives destructive centrifugal vibration. *(Mallare L02, slide 28)*

![[14.2-28-runout-check.webp|320]]
*Runout inspection: a dial indicator measures surface wobble while the shaft turns 360° about datum axis A; total needle movement must stay within 0.03 mm. Slide 28.*

> [!tip] Quick fact
> Form tolerances (flatness, straightness, circularity, cylindricity) need **no datum**. Orientation, location, and runout tolerances **require a datum**.
> Standards: **ISO 286** for limits and fits; **ASME Y14.5** and **ISO 1101** for GD&T.

## 8. Worked examples

![[14.2-15-journal-bearing-assembly.webp|340]]
*Journal bearing assembly illustrating the 60 H7/e7 clearance fit of Worked Example 1. Slide 19.*

> [!example] Worked Example 1. Clearance fit, 60 H7/e7 (Exam Example)
> A journal bearing assembly is specified as 60 H7/e7. From ISO tables: hole 60 H7 has upper limit 60.030 mm and lower limit 60.000 mm; shaft 60 e7 has upper limit 59.940 mm and lower limit 59.910 mm. Find the maximum clearance and the minimum clearance (allowance). *(Mallare L02, slide 19)*
>
> **Basis.** Both shaft limits sit below the smallest hole, so this is a clearance fit. Clearance is hole minus shaft.
>
> **Maximum clearance** (largest hole, smallest shaft)
>
> $C_{\max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$
>
> $C_{\max} = 60.030\ \text{mm} - 59.910\ \text{mm} = 0.120\ \text{mm}$
>
> **Minimum clearance (allowance)** (smallest hole, largest shaft, both at MMC)
>
> $C_{\min} = \text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$
>
> $C_{\min} = 60.000\ \text{mm} - 59.940\ \text{mm} = 0.060\ \text{mm}$
>
> **Fit-spread check**
>
> $T_h + T_s = (60.030 - 60.000) + (59.940 - 59.910) = 0.030 + 0.030 = 0.060\ \text{mm}$
>
> $C_{\max} - C_{\min} = 0.120 - 0.060 = 0.060\ \text{mm}$ (verified)
>
> > [!success] Answer
> > Maximum clearance **$0.120\ \text{mm}$**; minimum clearance (allowance) **$0.060\ \text{mm}$**.

![[14.2-16-gear-for-press-fit.webp|260]]
*Steel gear pressed onto a motor shaft illustrating the 40 H7/p6 interference fit of Worked Example 2. Slide 20.*

> [!example] Worked Example 2. Interference fit, 40 H7/p6
> A steel gear is pressed onto a motor shaft, specified as 40 H7/p6. From ISO tables: hole 40 H7 has upper limit 40.025 mm and lower limit 40.000 mm; shaft 40 p6 has upper limit 40.042 mm and lower limit 40.026 mm. Find the maximum and minimum interference. *(Mallare L02, slide 20)*
>
> **Basis.** Even the smallest shaft (40.026 mm) exceeds the largest hole (40.025 mm), so this is a pure interference fit. Interference is shaft minus hole.
>
> **Maximum interference** (largest shaft, smallest hole, both at MMC)
>
> $I_{\max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$
>
> $I_{\max} = 40.042\ \text{mm} - 40.000\ \text{mm} = 0.042\ \text{mm}$
>
> **Minimum interference** (smallest shaft, largest hole, both at LMC)
>
> $I_{\min} = \text{LL}_{\text{shaft}} - \text{UL}_{\text{hole}}$
>
> $I_{\min} = 40.026\ \text{mm} - 40.025\ \text{mm} = 0.001\ \text{mm}$
>
> **Fit-spread check**
>
> $T_h + T_s = (40.025 - 40.000) + (40.042 - 40.026) = 0.025 + 0.016 = 0.041\ \text{mm}$
>
> $I_{\max} - I_{\min} = 0.042 - 0.001 = 0.041\ \text{mm}$ (verified)
>
> > [!success] Answer
> > Maximum interference **$0.042\ \text{mm}$**; minimum interference **$0.001\ \text{mm}$**.

Because $I_{\min} = 0.001$ mm is positive, every pair within limits is a press fit, though a 1-micron interference transmits very little torque by friction alone (a key or heavier `s6` fit is needed if full shaft torque must pass through the hub).

> [!example] Worked Example 3. Transition fit, 50 H7/k6 (Exam Example)
> A locating pin is inserted into a fixture, specified as 50 H7/k6. Hole 50 H7 has upper limit 50.025 mm and lower limit 50.000 mm; shaft 50 k6 has upper limit 50.018 mm and lower limit 50.002 mm. Find the maximum clearance and the maximum interference. *(Mallare L02, slide 21)*
>
> **Basis.** The shaft zone (50.002 to 50.018 mm) sits inside the hole zone (50.000 to 50.025 mm), so the zones overlap and both clearance and interference can occur.
>
> **Maximum clearance** (largest hole, smallest shaft)
>
> $C_{\max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$
>
> $C_{\max} = 50.025\ \text{mm} - 50.002\ \text{mm} = 0.023\ \text{mm}$
>
> **Maximum interference** (largest shaft, smallest hole)
>
> $I_{\max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$
>
> $I_{\max} = 50.018\ \text{mm} - 50.000\ \text{mm} = 0.018\ \text{mm}$
>
> **Fit-spread check**
>
> $T_h + T_s = 0.025 + 0.016 = 0.041\ \text{mm}$
>
> $C_{\max} + I_{\max} = 0.023 + 0.018 = 0.041\ \text{mm}$ (verified)
>
> > [!success] Answer
> > Maximum clearance **$0.023\ \text{mm}$**; maximum interference **$0.018\ \text{mm}$**.

> [!example] Worked Example 4. Tolerance stack-up of three plates
> Three steel plates are bolted together as a spacer block. Each plate is specified as $20 \pm 0.1$ mm thick. The block must fit inside a bracket exactly 60.2 mm wide. Will it always fit under worst-case conditions, and what is the statistical RSS upper bound? *(Mallare L02, slide 22)*
>
> **Basis.** Worst-case stack-up assumes all three plates simultaneously sit at the same limit; RSS assumes independent, centered normal distributions.
>
> **Worst-case largest block**
>
> $t_{\max} = 3 \times (20 + 0.1)\ \text{mm} = 60.30\ \text{mm}$
>
> **Worst-case smallest block**
>
> $t_{\min} = 3 \times (20 - 0.1)\ \text{mm} = 59.70\ \text{mm}$
>
> **Comparison with bracket opening**
>
> $60.30\ \text{mm} > 60.20\ \text{mm}$ (overshoots by $0.10\ \text{mm}$)
>
> **Statistical RSS bound (reference check)**
>
> $t_{\text{RSS}} = \sqrt{3 \times (0.1\ \text{mm})^2} = 0.173\ \text{mm} \implies t_{\max,\text{RSS}} = 60.000 + 0.173 = 60.173\ \text{mm} < 60.20\ \text{mm}$
>
> > [!success] Answer
> > **No** under worst-case conditions: the stack is $60 \pm 0.3$ mm, and the largest block (60.30 mm) overshoots the 60.20 mm bracket by **0.10 mm**. (Under statistical RSS, the $3\sigma$ upper bound is 60.173 mm, which clears, so a small scrap fraction still occurs without tightening.)

To guarantee 100% worst-case assembly inside a 60.20 mm opening, each plate's upper deviation must not exceed $0.20 / 3 = 0.0667$ mm (for example, $20 \pm 0.06$ mm), or the bracket slot must be opened to at least 60.30 mm.

> [!example] Worked Example 5. Thermal fit loss in service and shrink-fit assembly temperature
> (a) A steel bearing outer ring ($\alpha_{\text{steel}} = 12 \times 10^{-6}\ /^\circ\text{C}$) is pressed into an aluminum gearbox housing ($\alpha_{\text{Al}} = 23 \times 10^{-6}\ /^\circ\text{C}$) at a 40 H7/p6 fit ($I_{\max} = 0.042$ mm at 20 °C). Find the interference lost when the gearbox heats to 120 °C, and the temperature at which even the tightest pair reaches zero interference.
> (b) If instead a 40 H7 steel gear hub is shrink-fitted onto a 40 p6 steel shaft ($I_{\max} = 0.042$ mm at 20 °C), to what temperature must the steel hub be heated to provide a 0.020 mm diametral assembly clearance? *(Board-format example built on Mallare L02, slides 20 and 23)*
>
> **Basis.** Linear diametral expansion $\Delta d = \alpha\,d\,\Delta T$ referenced to 20 °C.
>
> **Part (a): Interference lost at 120 °C**
>
> $\Delta = (\alpha_{\text{Al}} - \alpha_{\text{steel}})\,d\,\Delta T$
>
> $\Delta = (23 - 12) \times 10^{-6}\ /^\circ\text{C} \times 40\ \text{mm} \times (120 - 20)\ ^\circ\text{C} = 0.0440\ \text{mm}$
>
> **Temperature for zero interference on the tightest pair** ($I_{\max} = 0.042\ \text{mm}$)
>
> $\Delta T_0 = \dfrac{I_{\max}}{(\alpha_{\text{Al}} - \alpha_{\text{steel}})\,d} = \dfrac{0.042\ \text{mm}}{11 \times 10^{-6}\ /^\circ\text{C} \times 40\ \text{mm}} = 95.5\ ^\circ\text{C}$
>
> $T_0 = 20\ ^\circ\text{C} + 95.5\ ^\circ\text{C} = 115.5\ ^\circ\text{C}$
>
> **Part (b): Required bore expansion and heating temperature for the steel gear hub**
>
> $\Delta d_{\text{req}} = I_{\max} + c_{\text{asm}} = 0.042\ \text{mm} + 0.020\ \text{mm} = 0.062\ \text{mm}$
>
> $\Delta T_{\text{heat}} = \dfrac{\Delta d_{\text{req}}}{\alpha_{\text{steel}}\,d} = \dfrac{0.062\ \text{mm}}{12 \times 10^{-6}\ /^\circ\text{C} \times 40\ \text{mm}} = 129.2\ ^\circ\text{C}$
>
> $T_{\text{heat}} = 20\ ^\circ\text{C} + 129.2\ ^\circ\text{C} = 149.2\ ^\circ\text{C}$
>
> > [!success] Answer
> > (a) Interference reduced by **$0.044\ \text{mm}$**; tightest pair loses all interference at **$115.5\ ^\circ\text{C}$**.
> > (b) Heat the steel hub to **$149.2\ ^\circ\text{C}$** (about 150 °C in an oil bath or induction heater).

## 9. Self-checks

> [!question]- 1. A hole is dimensioned 25.000 to 25.021 mm and its shaft 24.980 to 24.993 mm. Find the tolerance on each part, the allowance, and the fit class.
> > [!success]- Answer
> > Hole tolerance $= 25.021 - 25.000 = 0.021$ mm. Shaft tolerance $= 24.993 - 24.980 = 0.013$ mm. Allowance $= \text{smallest hole} - \text{largest shaft} = 25.000 - 24.993 = +0.007$ mm (positive, so a clearance fit). Maximum clearance $= 25.021 - 24.980 = 0.041$ mm. Check: $0.041 - 0.007 = 0.034 = 0.021 + 0.013$.

> [!question]- 2. Is $30^{+0.02}_{-0.01}$ mm a unilateral or a bilateral tolerance, and what is its total tolerance?
> > [!success]- Answer
> > Bilateral, because variation is allowed on both sides of the 30.000 mm basic size even though the deviations are unequal. Total tolerance $= 0.02 - (-0.01) = 0.03$ mm.

> [!question]- 3. For a shaft, is the maximum material condition the upper or the lower limit? What about for a hole?
> > [!success]- Answer
> > Shaft: upper limit, because the largest shaft holds the most metal. Hole: lower limit, because the smallest hole removes the least metal and leaves the most material in the surrounding part.

> [!question]- 4. In 80 G7/h6, which fit system is used, which part has the closer tolerance, and what fit class results?
> > [!success]- Answer
> > Shaft-basis, because the shaft is `h` (upper limit at basic size) and the hole letter is not `H`. The shaft has the closer tolerance (`IT6` is tighter than `IT7`). Capital `G` sits on the clearance side, so this is a sliding clearance fit (the shaft-basis counterpart of `H7/g6`).

> [!question]- 5. Why is the hole-basis system preferred over the shaft-basis system?
> > [!success]- Answer
> > Internal holes are cut with fixed-size tools (drills, reamers, broaches), whereas an external shaft diameter is infinitely adjustable on a lathe or cylindrical grinder. Holding the hole to one standard `H` size and varying the shaft avoids buying custom hole tools for every fit.

> [!question]- 6. A fit calculation gives $\text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}} = -0.004$ mm and $\text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}} = +0.030$ mm. What kind of fit is this?
> > [!success]- Answer
> > A transition fit. The negative minimum clearance means a maximum interference of 0.004 mm, while the positive value gives a maximum clearance of 0.030 mm.

> [!question]- 7. A shaft measures inside its diameter limits at every cross-section, yet it jams when inserted through two aligned bearings. Which category of tolerance was missing from the drawing?
> > [!success]- Answer
> > A geometric form tolerance, specifically **straightness** of the shaft axis. Linear size limits control local diameter only and leave axis curvature unchecked.

> [!question]- 8. Four spacers of $12.5 \pm 0.05$ mm are stacked end to end. What are the worst-case limits of the stack?
> > [!success]- Answer
> > Basic stack $= 4 \times 12.5 = 50.00$ mm; tolerances add directly to $\pm 4(0.05) = \pm 0.20$ mm, so the limits are 49.80 mm and 50.20 mm.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Fit classification and extreme limits
- **Spot it:** Given hole limits ($\text{LL}_h, \text{UL}_h$) and shaft limits ($\text{LL}_s, \text{UL}_s$), or deviations from a basic size; asked for allowance, fit type, max/min clearance, or max/min interference.
- **3-Minute Steps:**
  1. Write the four absolute limits cleanly: $\text{LL}_h, \text{UL}_h$ and $\text{LL}_s, \text{UL}_s$.
  2. Compute the two cross-subtractions: $A = \text{UL}_h - \text{LL}_s$ (loosest pair) and $B = \text{LL}_h - \text{UL}_s$ (tightest pair = allowance).
  3. Classify immediately from the signs of $A$ and $B$:
     - Both $A > 0$ and $B \ge 0$: **clearance fit** ($C_{\max} = A$, $C_{\min} = B$).
     - Both $A \le 0$ and $B < 0$: **interference fit** ($I_{\max} = -B$, $I_{\min} = -A$).
     - $A > 0$ and $B < 0$: **transition fit** ($C_{\max} = A$, $I_{\max} = -B$).
- **Traps & conventions:** Never subtract $\text{UL}_h - \text{UL}_s$. Report interference as a positive magnitude unless the question explicitly asks for signed allowance.
- **Sanity check:** Verify the fit-spread identity: $(C_{\max} - C_{\min})$, $(I_{\max} - I_{\min})$, or $(C_{\max} + I_{\max})$ must equal $T_h + T_s$ to the last decimal place.

### Pattern 2: Decoding ISO 286 codes and reverse-sizing limits
- **Spot it:** Given a code like `50 H7/g6` or `80 G7/h6`, or given basic size, hole/shaft tolerances, and a required allowance (or min interference), asked for the shaft/hole limits.
- **3-Minute Steps:**
  1. Identify the baseline: `H` fixes $\text{LL}_h = B$ and $\text{UL}_h = B + T_h$; `h` fixes $\text{UL}_s = B$ and $\text{LL}_s = B - T_s$.
  2. For a clearance fit with given allowance $a$: $\text{UL}_s = \text{LL}_h - a$, then $\text{LL}_s = \text{UL}_s - T_s$.
  3. For an interference fit with given minimum interference $I_{\min}$: $\text{LL}_s = \text{UL}_h + I_{\min}$, then $\text{UL}_s = \text{LL}_s + T_s$.
  4. If asked for IT grade width from first principles: compute $D = \sqrt{D_1 D_2}$, $i = 0.45\sqrt[3]{D} + 0.001D$ ($\mu\text{m}$), and multiply by the grade factor ($10i$ for IT6, $16i$ for IT7).
- **Traps & conventions:** Capital letter is always the hole; lowercase is always the shaft. Lower IT number means tighter tolerance.
- **Sanity check:** Re-check the final shaft/hole limits by plugging them back into $C_{\min}$ or $I_{\min}$.

### Pattern 3: Linear tolerance stack-up (worst-case vs. RSS)
- **Spot it:** $n$ plates, shims, or shaft shoulders assembled in a row inside a fixed housing or bracket gap.
- **3-Minute Steps:**
  1. Sum the basic dimensions: $B_{\text{total}} = \sum B_k$.
  2. For **worst-case** (board default): sum the absolute tolerances directly ($t_{\text{total}} = \sum t_k$) to obtain $B_{\text{total}} \pm t_{\text{total}}$.
  3. For **statistical RSS** (only when explicitly stated): $t_{\text{RSS}} = \sqrt{\sum t_k^2}$.
  4. Compare $B_{\text{total}} + t_{\text{total}}$ against the mating slot minimum width to decide if assembly is guaranteed.
- **Traps & conventions:** Tolerances add even when dimensions subtract in a loop (gap = housing length $-$ sum of part lengths still adds all tolerances).
- **Sanity check:** $t_{\text{RSS}}$ is always smaller than worst-case $\sum t_k$ (by $1/\sqrt{n}$ for $n$ identical parts).

### Pattern 4: Differential thermal expansion and shrink-fit assembly
- **Spot it:** Steel bearing or shaft mated with an aluminum or bronze housing warming to $T_{\text{op}}$, or heating a hub / chilling a shaft to assemble an interference fit.
- **3-Minute Steps:**
  1. Reference temperature is $20\ ^\circ\text{C}$ unless stated otherwise, so $\Delta T = T_{\text{op}} - 20\ ^\circ\text{C}$.
  2. Service fit shift: $\Delta = (\alpha_{\text{hole}} - \alpha_{\text{shaft}})\,d\,\Delta T$. Positive $\Delta$ increases clearance (reduces interference).
  3. Shrink-fit heating temperature: total required bore growth is $\Delta d_{\text{req}} = I_{\max} + c_{\text{asm}}$, then $T_{\text{heat}} = T_{\text{room}} + \Delta d_{\text{req}} / (\alpha_{\text{hub}}\,d)$.
- **Traps & conventions:** Keep $\Delta d$ and $d$ in the same length unit (both mm) and $\alpha$ in $^\circ\text{C}^{-1}$. Do not forget to add $T_{\text{room}}$ (20 °C) to $\Delta T$ when asked for the final temperature.
- **Sanity check:** For a 40 to 100 mm steel hub, heating by 100 to 150 °C produces roughly $0.05$ to $0.18$ mm of diametral growth.

### Pattern 5: GD&T feature control frames and datums
- **Spot it:** Conceptual item asking which GD&T control requires a datum, what a symbol controls, or how runout is inspected.
- **3-Minute Steps:**
  1. Read left to right: symbol $\rightarrow$ zone shape ($\varnothing$) and tolerance $\rightarrow$ modifier $\rightarrow$ primary, secondary, tertiary datums.
  2. Apply the datum split: **Form** (flatness, straightness, circularity, cylindricity) = **no datum**; **Orientation, Location, Runout** = **datum required**.
  3. Match the inspection method: runout = dial indicator over $360^\circ$ rotation about datum axis.
- **Traps & conventions:** Circularity checks one 2D cross-section; cylindricity controls roundness, straightness, and taper along the entire 3D surface simultaneously.
- **Sanity check:** Confirm standard pairing: ISO 286 = limits and fits; ASME Y14.5 / ISO 1101 = GD&T.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Tolerance | $\text{UL} - \text{LL} = \text{Upper deviation} - \text{Lower deviation}$ (always positive) |
| Upper deviation | $\text{Upper limit} - \text{Basic size}$ |
| Lower deviation | $\text{Lower limit} - \text{Basic size}$ |
| Allowance | $\text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$ (at MMC) |
| Maximum clearance | $C_{\max} = \text{UL}_{\text{hole}} - \text{LL}_{\text{shaft}}$ |
| Minimum clearance | $C_{\min} = \text{LL}_{\text{hole}} - \text{UL}_{\text{shaft}}$ |
| Maximum interference | $I_{\max} = \text{UL}_{\text{shaft}} - \text{LL}_{\text{hole}}$ |
| Minimum interference | $I_{\min} = \text{LL}_{\text{shaft}} - \text{UL}_{\text{hole}}$ |
| Fit-spread check | $(C_{\max} - C_{\min})$ or $(I_{\max} - I_{\min})$ or $(C_{\max} + I_{\max}) = T_h + T_s$ |
| ISO 286 tolerance unit ($D \le 500$ mm) | $i = 0.45\sqrt[3]{D} + 0.001\,D\ (\mu\text{m})$, where $D = \sqrt{D_1 D_2}$ in mm |
| Worst-case stack-up | $\sum B_k \pm \sum t_k$ |
| Statistical RSS stack-up | $\sum B_k \pm \sqrt{\sum t_k^2}$ |
| Change of fit with temperature | $\Delta = (\alpha_{\text{hole part}} - \alpha_{\text{shaft part}})\,d\,\Delta T$ added to clearance |
| Shrink-fit heating temperature | $T_{\text{heat}} = T_{\text{room}} + \dfrac{I_{\max} + c_{\text{asm}}}{\alpha_{\text{hub}}\,d}$ |

| Symbol in an ISO code | Meaning |
|---|---|
| Capital letter (`A`–`ZC`) | Hole fundamental deviation (position of hole zone) |
| Lowercase letter (`a`–`zc`) | Shaft fundamental deviation (position of shaft zone) |
| Number (`IT01`–`IT18`) | IT grade (width of zone; lower number is tighter) |
| `H` | Hole with lower deviation zero (hole-basis system) |
| `h` | Shaft with upper deviation zero (shaft-basis system) |

## Appendix B. Board traps

1. **Unsigned tolerance vs. signed deviation:** Tolerance is always an unsigned positive width, whereas every upper or lower deviation carries an explicit plus or minus sign.
2. **Allowance vs. tolerance:** Allowance is the intentional functional gap or overlap between two mating parts, while tolerance is the manufacturing band permitted on one individual part.
3. **Allowance sits at MMC:** Always calculate allowance using the smallest hole minus the largest shaft.
4. **MMC of an internal feature:** The maximum material condition of a hole is its **smallest** permissible diameter (lower limit), because a smaller hole leaves more solid material in the housing.
5. **Cross-pairing extreme limits:** Maximum clearance pairs the largest hole with the smallest shaft; subtracting upper limit from upper limit is a frequent slip.
6. **Transition fit reporting:** A transition fit is specified by its **maximum clearance and maximum interference**, rather than a max and min of a single fit type.
7. **Letter case in ISO 286:** Capital letters always designate the hole and lowercase letters always designate the shaft.
8. **IT grade direction:** A smaller IT number indicates a tighter tolerance (`IT6` is finer than `IT7`).
9. **Zero-line anchors:** An `H` hole sets its lower limit equal to the basic size, while an `h` shaft sets its upper limit equal to the basic size.
10. **Clearance vs. interference letter ranges:** Holes `A` to `H` and shafts `a` to `h` fall on the clearance side, whereas holes `P` to `ZC` and shafts `p` to `zc` fall on the interference side.
11. **Why hole-basis dominates:** Industry defaults to hole-basis because holes require fixed-size drills, reamers, and broaches, while shaft diameters are freely adjusted on a lathe or grinder.
12. **Stack-up accumulation:** Individual tolerances in a worst-case stack always add directly and never cancel out.
13. **Asymmetric bilateral tolerances:** Unilateral variation runs strictly one way from basic size; an unequal plus and minus (such as $+0.02 / -0.03$) is still bilateral.
14. **Thermal loosening of dissimilar metals:** Because aluminum expands nearly twice as fast as steel, warming an aluminum housing around a steel bearing **loosens** a press fit instead of tightening it.
15. **GD&T datum rule:** Form tolerances (flatness, straightness, circularity, cylindricity) require no datum, while orientation, location, and runout tolerances always require a datum reference.
16. **Governing standards:** ISO 286 governs cylindrical limits and fits; ASME Y14.5 and ISO 1101 govern GD&T.

## Appendix C. Source index

### Mallare Chapter 2 source mapping

| Slide | Content | Pack section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Introduction to limits, fits, and interchangeability | 1 |
| 3 | Nominal size, basic size, actual size, deviation | 1 |
| 4 | Limits of size, tolerance | 1 |
| 5 | Unilateral and bilateral tolerance | 1.1 |
| 6 | Allowance, maximum material condition | 2 |
| 7 to 10 | The three types of fits | 2 |
| 11 | Clearance fit calculations | 3.1 |
| 12 | Interference fit calculations | 3.2 |
| 13 | Basis of fit systems | 4 |
| 14 | Hole-basis system as the industry standard | 4 |
| 15 | ISO 286 system of limits and fits; table of fits | 5.1, 5.4 |
| 16 | IT grades | 5.3 |
| 17 | Fundamental deviations | 5.2 |
| 18 | Common ISO fits and applications | 5.4 |
| 19 | Exam example, clearance, 60 H7/e7 | Worked Example 1 |
| 20 | Example, interference, 40 H7/p6 | Worked Example 2 |
| 21 | Exam example, transition, 50 H7/k6 | 3.3, Worked Example 3 |
| 22 | Tolerance stack-up | 6.1, Worked Example 4 |
| 23 | Temperature and fits | 6.2, Worked Example 5 |
| 24 | Cost against specification (Woldman chart) | 6.3 |
| 25 | Selective assembly | 6.4 |
| 26 | GD&T, feature control frame | 7 |
| 27 | Form and orientation symbols | 7 |
| 28 | Location and runout | 7 |
| 29 | End slide | not used (title) |

### Khurmi and Gupta supplementary source

| Chapter / Figure | Content | Pack section |
|---|---|---|
| Ch. 3, Fig. 3.3 | Tolerance zone, zero line, upper and lower deviations | 1 |
| Ch. 3, ISO 286 | Standard tolerance unit $i = 0.45\sqrt[3]{D} + 0.001D$ and IT grade scaling | 5.3 |

### Figure inventory

| File | Section | Origin |
|---|---|---|
| `14.2-01-tolerance-zones-three-fits.webp` | 2 | Redrawn from Mallare L02, slides 19–21 |
| `14.2-02-tolerance-zone-terms.webp` | 1 | Mallare L02, slide 3 / Khurmi Fig. 3.3 |
| `14.2-03-limits-of-size.webp` | 1 | Mallare L02, slide 4 |
| `14.2-04-unilateral-tolerance.webp` | 1.1 | Mallare L02, slide 5 |
| `14.2-05-bilateral-tolerance.webp` | 1.1 | Mallare L02, slide 5 |
| `14.2-06-maximum-and-minimum-allowance.webp` | 2 | Mallare L02, slide 6 |
| `14.2-08-piston-clearance-fit.webp` | 2 | Mallare L02, slide 8 |
| `14.2-09-piston-pin-assembly.webp` | 2 | Mallare L02, slide 10 |
| `14.2-10-bolt-in-clearance-hole.webp` | 3.1 | Mallare L02, slide 11 |
| `14.2-11-hole-and-shaft-limits.webp` | 3.1 | Mallare L02, slide 11 |
| `14.2-12-hole-basis-and-shaft-basis.webp` | 4 | Mallare L02, slide 13 |
| `14.2-13-fixed-size-hole-tools.webp` | 4 | Mallare L02, slide 14 |
| `14.2-14-fundamental-deviation-letters.webp` | 5.2 | Mallare L02, slide 17 |
| `14.2-15-journal-bearing-assembly.webp` | 8 (WE1) | Mallare L02, slide 19 |
| `14.2-16-gear-for-press-fit.webp` | 8 (WE2) | Mallare L02, slide 20 |
| `14.2-17-floating-locating-pin.webp` | 3.3 | Mallare L02, slide 21 |
| `14.2-18-locating-pins.webp` | 3.3 | Mallare L02, slide 21 |
| `14.2-19-tolerance-stack-up.webp` | 6.1 | Mallare L02, slide 22 |
| `14.2-20-sleeve-frozen-in-nitrogen.webp` | 6.2 | Mallare L02, slide 23 |
| `14.2-21-relative-cost-of-tolerance.webp` | 6.3 | Mallare L02, slide 24 |
| `14.2-22-selective-assembly-bins.webp` | 6.4 | Mallare L02, slide 25 |
| `14.2-23-feature-control-frame.webp` | 7 | Mallare L02, slide 26 |
| `14.2-24-form-tolerance-symbols.webp` | 7 | Mallare L02, slide 27 |
| `14.2-25-orientation-tolerance-symbols.webp` | 7 | Mallare L02, slide 27 |
| `14.2-26-true-position-callout.webp` | 7 | Mallare L02, slide 28 |
| `14.2-27-position-tolerance-zone.webp` | 7 | Mallare L02, slide 28 |
| `14.2-28-runout-check.webp` | 7 | Mallare L02, slide 28 |
| `14.2-29-interference-fit-limits.webp` | 3.2 | Generated schematic for 40 H7/p6 interference limits |
| `14.2-30-thermal-fit-loss-al-steel.webp` | 6.2 | Generated schematic for 40 H7/p6 thermal fit loss (20–120 °C) |

[^close-running]: The table on slide 15 lists the close running fit as H8/f8 and F8/h8, and it is reproduced here as shown. The preferred fits of ISO 286 and ANSI B4.2 give this fit as H8/f7 and F8/h7, with the shaft one grade finer than the hole. *(Mallare L02, slide 15)*

[^thermal-illustration]: Slide 23 poses the aluminum-housing and steel-bearing question without numbers. The coefficients ($\alpha_{\text{Al}} = 23 \times 10^{-6}\ /^\circ\text{C}$, $\alpha_{\text{steel}} = 12 \times 10^{-6}\ /^\circ\text{C}$) and 40 mm diameter used here are typical values chosen to show the magnitude of the effect; the physical conclusion that the housing expands faster than the bearing and loosens the press fit holds for any steel-in-aluminum assembly. *(Mallare L02, slide 23)*
