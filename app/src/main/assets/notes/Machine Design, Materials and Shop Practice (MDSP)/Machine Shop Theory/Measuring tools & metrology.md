---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Shop Theory
semester: 3rd Year - 1st Semester
topic: "Measuring tools & metrology"
subtopic:
  - "Metrology Fundamentals & Error Sources"
  - "Linear & Vernier Instruments"
  - "Micrometers & Precision Comparators"
  - "Gauge Blocks & Angular Metrology"
  - "Limit Gauges & Inspection Standards"
  - "Surface Texture & Form Metrology"
  - "Shop & Plant Instrumentation Reference"
concepts:
  - accuracy, precision, repeatability, resolution and calibration traceability
  - Abbe's principle, parallax, cosine error and thermal expansion at 20 deg C
  - steel rules, spring calipers, vernier calipers and vernier least count
  - outside, inside, depth and screw-thread micrometers, ratchet stop and zero error
  - dial indicators, dial test indicators, runout and concentricity checks
  - gauge blocks (Johansson), wringing, block selection and chamois cleaning
  - sine bars, vernier bevel protractors, try squares and taper measurement
  - Taylor's principle, GO/NOT-GO plug, ring, snap, thread and feeler gauges
  - surface roughness (Ra, Rq/rms), waviness, lay, profilometers and optical flats
  - shop and plant instruments (tachometer, viscometer, anemometer, rotameter, dynamometer)
sources:
  - "Krar, Gill & Smid, Technology of Machine Tools, 8th ed., Sec. 3-4 (Measurement and Layout)"
  - "Jain, Engineering Metrology, 20th ed., Ch. 1-5, 7-9, 11-12"
  - "Galyer & Shotbolt, Metrology for Engineers, 5th ed., Ch. 1-4, 6-9"
  - "Chapman, Workshop Technology, Part 1 & Part 2 (Measuring Instruments and Gauging)"
  - "Oberg et al., Machinery's Handbook, 31st ed. (Metrology, Gauge Blocks, Surface Texture, Tapers)"
  - "ASME B46.1 (Surface Texture) and ISO 1 (Standard Reference Temperature 20 deg C)"
  - "Machine Design with Machine Shop Practice References, Lec 24 (p. 62)"
status: unread
board-subject: MD
tags:
  - machine-shop-theory
  - measuring-tools
  - metrology
  - reading-pack
needs:
  - "[[Hand tools & bench work]]"
  - "[[Units, Dimensions, Conversions, and Measurement]]"
---

# Measuring tools and metrology

> [!abstract] Overview
> - **Section 1** defines engineering metrology, instrument performance characteristics (accuracy, precision, repeatability, resolution), line vs. end standards, ISO 1 reference temperature ($20\ {}^\circ\text{C}$), Abbe's alignment principle, cosine error, and differential thermal expansion (Worked Example 1).
> - **Section 2** covers non-precision transfer tools (steel rules, spring calipers, try squares, pipe/tubing and wire-gauge conventions) and develops the Vernier scale principle for Vernier calipers, height/depth gauges, and gear-tooth Verniers (Worked Example 2).
> - **Section 3** examines outside, inside, depth, and screw-thread micrometers (ratchet stop, anvil finish, zero error, reverse-reading depth scales), dial calipers, dial test indicators (DTIs) for concentricity and runout, and optical projectors (Worked Example 3).
> - **Section 4** develops gauge blocks (Johansson slip gauges, wringing, chamois cleaning, stack selection), Vernier bevel protractors, sine bars ($\sin\theta = h/L$ and the $45^\circ$ sensitivity limit), and taper measurements including taper per foot and internal dovetail tapers (Worked Example 4).
> - **Section 5** separates measuring instruments from fixed limit gauges, establishes Taylor's principle for GO and NOT-GO plug, ring, snap, thread, and feeler gauges, and applies the $10\%$ gauge tolerance and wear allowance rules (Worked Example 5).
> - **Section 6** covers surface texture (roughness $R_a$ and $R_q$, waviness, lay, profilometers, process finish ranges) and form metrology (granite and grey cast-iron surface plates, V-blocks, optical flat interference fringes in Worked Example 6).
> - **Section 7** consolidates auxiliary shop and plant instruments (tachometers, dynamometers, rotameters, hot-wire anemometers, Saybolt viscometers, piezoelectric transducers) alongside an instrument resolution hierarchy.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Krar, Gill & Smid, *Technology of Machine Tools* (8th ed., Sections 3 and 4), cited as *(Krar Sec. n)*; Jain, *Engineering Metrology* (20th ed., Chapters 1 to 5, 7 to 9, 11, 12), cited as *(Jain Ch. n)*; Galyer & Shotbolt, *Metrology for Engineers* (5th ed., Chapters 1 to 4, 6 to 9), cited as *(Galyer & Shotbolt Ch. n)*; Chapman, *Workshop Technology* (Parts 1 and 2), cited as *(Chapman Pt. n)*; Oberg et al., *Machinery's Handbook* (31st ed.), cited as *(Machinery's Handbook)*; ASME B46.1 (*Surface Texture*) and ISO 1 (*Standard Reference Temperature for Geometrical Product Specification*).

**How to read this pack.** Sections 1, 5, 6, and 7 establish metrological definitions, physical inspection rules, and board-tested instrument classifications. Sections 1.3, 2.2, 3.2, 4.1 to 4.3, 5.3, and 6.2 pair those mechanisms with direct calculations (differential thermal expansion, Vernier and micrometer least counts and zero-error adjustments, gauge-block stacking, sine-bar height, taper per foot, limit-gauge sizing, and optical-flat fringe flatness).

**Assumed background.** SI base units, the micron ($1\ \mu\text{m} = 10^{-6}\ \text{m} = 0.001\ \text{mm}$), the mil ($0.001\ \text{in.}$), significant figures, and the base distinction between accuracy and precision from [[Units, Dimensions, Conversions, and Measurement]]. Surface-plate layout, scribers, punches, and basic bench transfer tools from [[Hand tools & bench work]]. This pack feeds directly into ISO/ANSI limits, allowances, and fits in [[Tolerances, fits & standards]] and setup/inspection on powered machine tools in [[Machine tools & operations]] under [[Machine Shop Theory Overview|Machine Shop Theory]].

---

## 1. Metrology fundamentals, standards, and sources of error

When a piston manufactured in one factory must slide inside a cylinder bored in another factory with a radial clearance of $0.03\ \text{mm}$, both plants must agree on what $1\ \text{mm}$ physically means. **Engineering metrology** is the science of dimensional and geometric measurement that makes interchangeable manufacturing possible. In a machine shop, every machined feature passes through two gates: the machinist controls size during cutting with direct-reading instruments, and the inspector verifies conformance to the drawing using standards or limit gauges. *(Jain Ch. 1; Krar Sec. 3; MDSP Ref. p. 62)*

### 1.1 Instrument performance characteristics

[[Units, Dimensions, Conversions, and Measurement]] introduced **accuracy** (closeness to the true value) and **precision** (closeness of repeated readings to one another). Shop metrology adds four operational metrics that determine whether an instrument is trustworthy on the production floor.

> [!info] Metrological performance terms
> **Accuracy** is the closeness of a measured value to the true size of the workpiece. It is limited by systematic error (calibration bias).
>
> **Repeatability (precision)** is the capability of an instrument to indicate the same reading repeatedly when measuring the same feature under identical conditions. In shop inspection, **repeatability** is the most critical characteristic of a measuring instrument because a repeatable bias can be calibrated out, whereas erratic scatter cannot.
>
> **Resolution (least count, LC)** is the smallest increment of the measured quantity that the instrument scale or readout can distinguish.
>
> **Sensitivity** is the ratio of the change in instrument output (pointer travel or scale movement) to the corresponding change in the measured input dimension.
>
> **Calibration traceability** is an unbroken chain of comparisons linking a shop instrument back to national and international length standards (ultimately the SI meter defined by the speed of light).
>
> *(Jain Ch. 1; Galyer & Shotbolt Ch. 1)*

> [!tip] Quick fact
> - **Value of one micron:** $1\ \mu\text{m} = 0.001\ \text{mm} = 10^{-6}\ \text{m} \approx 39.37\ \mu\text{in.}$
> - **Accuracy** = closeness of a reading to the true size; **Repeatability** = capability to give the same reading again and again (most important characteristic of a measuring instrument); **Least count** = smallest value readable on the instrument.
> - **Rule of 10 (Gauge Maker's / 10:1 Rule):** Select a measuring instrument whose resolution is at least **10 times finer** than the workpiece tolerance (for a $\pm 0.05\ \text{mm}$ tolerance, use an instrument reading to $0.01\ \text{mm}$ or finer).
> *(Jain Ch. 1; Krar Sec. 3; MDSP Ref. p. 62)*

### 1.2 Line standards, end standards, and reference temperature

Physical length references fall into two mechanical classes based on how the length is defined.

| Feature | Line Standard | End Standard |
|---|---|---|
| Definition of length | Distance between two engraved lines (e.g., steel rule, Vernier scale) | Distance between two flat, parallel end faces (e.g., gauge blocks, length bars) |
| Typical accuracy | Lower ($\pm 0.02\ \text{mm}$ to $\pm 0.5\ \text{mm}$); limited by line width and eye alignment | Highest ($\pm 0.0001\ \text{mm}$ to $\pm 0.001\ \text{mm}$); wringable to build exact lengths |
| Parallax error | Present if viewed off-normal | Absent (contacting faces) |
| Wear at reference | Engraved lines do not wear during contact | End faces wear with repeated contact; requires wear blocks |
| Shop examples | Steel rule, Vernier caliper beam, optical glass scale | Johansson gauge blocks, micrometer anvil/spindle standards, pin gauges |

*(Jain Ch. 2; Galyer & Shotbolt Ch. 2)*

Metals expand when heated and contract when cooled. A $100\ \text{mm}$ steel gauge block grows by roughly $1.1\ \mu\text{m}$ for every $1\ {}^\circ\text{C}$ rise in temperature, which is larger than the entire tolerance of a precision bearing bore. To eliminate temperature disputes worldwide, **ISO 1** fixes the **standard reference temperature** for industrial length measurements at **$20\ {}^\circ\text{C}$ ($68\ {}^\circ\text{F}$)**. Every calibrated drawing dimension and every gauge block is specified at $20\ {}^\circ\text{C}$. *(ISO 1; Machinery's Handbook)*

### 1.3 Systematic error mechanisms: Abbe, cosine, parallax, and thermal expansion

A skilled machinist reduces measurement error by controlling four physical mechanisms rather than taking extra readings.

![[mt-01-metrology-errors-and-abbe-principle.webp|480]]
*Three primary geometric and thermal error mechanisms in shop metrology: Abbe offset tilt in calipers versus in-line micrometer geometry, cosine misalignment error, and differential thermal expansion relative to the $20\ {}^\circ\text{C}$ ISO 1 reference. (Jain Ch. 1–2; ISO 1).*

1. **Abbe's Alignment Principle:** The scale (measuring axis) should lie **collinear** with the dimension being measured. A micrometer obeys Abbe's principle because the screw axis and the workpiece centerline are identical (offset $d = 0$). A Vernier caliper violates it: the workpiece sits at a perpendicular distance $d$ down the jaws from the main beam. Any tiny jaw play or tilt angle $\theta$ introduces a first-order **Abbe error**:
$$e_{\text{Abbe}} = d \tan\theta \approx d\,\theta \quad (\theta \text{ in radians})$$
This geometric offset is the physical reason a micrometer is inherently more accurate than a Vernier caliper of the same nominal resolution. *(Jain Ch. 1; Galyer & Shotbolt Ch. 1)*

2. **Cosine Error:** If a two-contact instrument (caliper or micrometer) is tilted by angle $\phi$ relative to the true perpendicular across a flat block of thickness $L$, the jaws span a longer diagonal:
$$L_{\text{measured}} = \frac{L}{\cos\phi} \quad \text{(caliper or micrometer reads high)}$$
Conversely, if a plunger dial indicator or lever probe is inclined at angle $\phi$ to the direction of surface displacement $\Delta y$, the plunger senses only the projected component:
$$\Delta y_{\text{indicated}} = \Delta y \cos\phi \quad \text{(plunger indicator reads low)}$$
*(Jain Ch. 1; Machinery's Handbook)*

3. **Parallax Error:** On any line-standard instrument where the index mark sits slightly above the main scale, an oblique line of sight shifts the apparent coincidence. Always look **perpendicular** to the graduated face.

4. **Differential Thermal Expansion:** When a part of coefficient of linear thermal expansion $\alpha_p$ is measured at room temperature $T$ (different from $T_{\text{ref}} = 20\ {}^\circ\text{C}$) using a gauge of coefficient $\alpha_g$, both the part and the gauge expand:
$$L_p(T) = L_0 \left[1 + \alpha_p (T - T_{\text{ref}})\right]$$
$$L_{\text{apparent}} = L_0 \left[1 + (\alpha_p - \alpha_g)(T - T_{\text{ref}})\right]$$
If the part and gauge are made of the **same material** ($\alpha_p = \alpha_g$) and are at the same uniform temperature, the differential error cancels out. When an aluminum workpiece ($\alpha \approx 24.7\times 10^{-6}\ /^\circ\text{C}$) is checked with a steel gauge ($\alpha \approx 10.8\times 10^{-6}\ /^\circ\text{C}$) in a warm $30\ {}^\circ\text{C}$ shop, the aluminum grows more than twice as much as the steel and reads artificially oversize. *(Jain Ch. 2; ISO 1)*

> [!example] Worked Example 1. Differential Thermal Expansion in Shop Inspection
> An aluminum part has a specified length of $20.021\ \text{mm}$ at the standard reference temperature ($20\ {}^\circ\text{C}$). It is inspected with a steel gauge in a room at $30\ {}^\circ\text{C}$. The linear thermal expansion coefficients are $\alpha_{\text{Al}} = 24.7\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C})$ and $\alpha_{\text{steel}} = 10.8\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C})$. Find (a) the actual physical length of the aluminum part at $30\ {}^\circ\text{C}$, and (b) the apparent reading indicated by the steel gauge at $30\ {}^\circ\text{C}$.
>
> **Basis:** ISO 1 reference temperature $T_{\text{ref}} = 20\ {}^\circ\text{C}$; uniform room temperature $T = 30\ {}^\circ\text{C}$ for both part and gauge.
>
> **Step 1. Temperature difference above reference**
> $$\Delta T = T - T_{\text{ref}} = 30\ {}^\circ\text{C} - 20\ {}^\circ\text{C} = 10\ {}^\circ\text{C}$$
>
> **Step 2. Actual length of the aluminum part at $30\ {}^\circ\text{C}$**
> $$L_{\text{Al}}(30\ {}^\circ\text{C}) = L_0 \left[1 + \alpha_{\text{Al}} \Delta T\right]$$
> $$L_{\text{Al}}(30\ {}^\circ\text{C}) = (20.021\ \text{mm})\left[1 + (24.7 \times 10^{-6}\ /^\circ\text{C})(10\ {}^\circ\text{C})\right] = (20.021\ \text{mm})(1.000247) = 20.02595\ \text{mm} \approx 20.026\ \text{mm}$$
>
> **Step 3. Apparent length read by the steel gauge at $30\ {}^\circ\text{C}$**
> Because the steel gauge also expands by $\alpha_{\text{steel}} \Delta T$, its scale stretches and masks part of the aluminum growth:
> $$L_{\text{apparent}} = L_0 \left[1 + (\alpha_{\text{Al}} - \alpha_{\text{steel}})\Delta T\right]$$
> $$L_{\text{apparent}} = (20.021\ \text{mm})\left[1 + (24.7 - 10.8)\times 10^{-6}\ /^\circ\text{C} \times 10\ {}^\circ\text{C}\right] = (20.021\ \text{mm})(1.000139) = 20.02378\ \text{mm} \approx 20.024\ \text{mm}$$
>
> > [!success] Answer
> > (a) Actual length of the aluminum part at $30\ {}^\circ\text{C}$: **$20.026\ \text{mm}$**.
> > (b) Apparent reading indicated by the steel gauge at $30\ {}^\circ\text{C}$: **$20.024\ \text{mm}$** (a differential error of $+2.78\ \mu\text{m}$ above the $20\ {}^\circ\text{C}$ nominal size).

---

## 2. Non-precision transfer tools and Vernier instruments

Before reaching for a micrometer or gauge block, machinists use direct-reading rules and transfer calipers for rough stock checks and layout verification (bridging directly from Section 2.3 of [[Hand tools & bench work]]). When tolerances tighten below $\pm 0.25\ \text{mm}$, the **Vernier scale** resolves subdivisions down to $0.02\ \text{mm}$ or $0.001\ \text{in.}$ without requiring a magnifying lens. *(Krar Sec. 3; Chapman Pt. 1)*

### 2.1 Steel rules, transfer calipers, try squares, and sizing conventions

A **steel rule (machinist's scale)** is the most common graduated instrument for approximate linear measurement. Standard metric rules are graduated in $1\ \text{mm}$ and $0.5\ \text{mm}$ increments; standard imperial rules (12-inch foot rules) carry $1/8\ \text{in.}$, $1/16\ \text{in.}$, $1/32\ \text{in.}$, and $1/64\ \text{in.}$ graduations. On a $12\ \text{in.}$ foot rule, there are $12 \times 4 = 48$ quarter-inch ($1/4\ \text{in.}$) divisions and $12 \times 8 = 96$ eighth-inch ($1/8\ \text{in.}$) divisions. *(Krar Sec. 3)*

**Spring calipers** (outside, inside, and hermaphrodite) have no scale of their own; they are **transfer instruments** that capture a diameter or step and transfer it to a steel rule for reading.
- **Outside caliper:** bowed legs bent inward at the tips to straddle external diameters and thicknesses.
- **Inside caliper:** straight legs with outward-turned tips to span internal bores and slot widths.
- **Hermaphrodite (odd-leg / jenny) caliper:** one bent caliper leg and one straight scriber point, used to scribe lines parallel to a finished edge and to locate the center of round bar stock (also covered in [[Hand tools & bench work]]). *(Krar Sec. 3; Chapman Pt. 1)*

A **try square** consists of a thick hardened steel **stock** riveted at $90^\circ$ to a thinner **blade**, used to check squareness ($90^\circ$) and flatness of machined edges. By shop convention, the **size of a try square** is measured from the **inner edge of the stock to the end of the blade** (not the overall outer length). *(Chapman Pt. 1; Krar Sec. 3)*

> [!tip] Quick fact
> - **Pipe vs. tubing sizing:** **Pipe** is specified by its **nominal inside diameter (ID)** (e.g., NPS / schedule sizes), whereas **tubing** is specified by its exact **outside diameter (OD)** and wall thickness.
> - **Standard wire gauge (SWG / AWG / BWG):** Higher gauge numbers denote **smaller** diameters or thicknesses (for example, **#25 is smaller than #20**, and #10 is larger than #20).
> - **Try square size:** Measured from the **inner edge of the stock to the end of the blade**.
> - **Foot rule divisions:** $1\ \text{ft} = 12\ \text{in.}$ holds **$48$ quarter-inch** ($1/4\ \text{in.}$) divisions and **$96$ eighth-inch** ($1/8\ \text{in.}$) divisions.
> *(Krar Sec. 3; Machinery's Handbook)*

### 2.2 The Vernier scale principle and Vernier caliper family

Why can the human eye read $0.02\ \text{mm}$ on a Vernier caliper when two marks $0.02\ \text{mm}$ apart would blur into a single smudge? Pierre Vernier solved this in 1631 by replacing *estimating a gap* with *detecting alignment* (Vernier acuity, which is roughly 10 times sharper than line-gap resolution).

A **Vernier scale** slides alongside a fixed **main scale**. Its $n$ divisions are spaced slightly shorter than $n$ main-scale divisions (typically $n$ Vernier divisions span $n - 1$ main-scale divisions). Each Vernier step falls behind the main scale by a fixed fraction called the **least count ($\text{LC}$)**:
$$\text{LC} = 1\ \text{MSD} - 1\ \text{VSD} = \frac{1\ \text{MSD}}{n}$$
where $\text{MSD}$ is the value of one smallest main-scale division and $n$ is the total number of divisions on the Vernier scale (valid whenever $n\ \text{VSD} = (n - 1)\ \text{MSD}$). More generally, if $n\ \text{VSD}$ span $m\ \text{MSD}$ (for example, $50$ Vernier divisions spanning $49\ \text{mm}$, or $25$ imperial Vernier divisions spanning $24$ subdivisions of $0.025\ \text{in.}$):
$$\text{LC} = \text{MSD} - \frac{m}{n}\,\text{MSD} = \text{MSD}\left(\frac{n - m}{n}\right)$$

![[mt-02-vernier-caliper-and-scale-reading.webp|480]]
*Vernier caliper anatomy showing all four measurement modes (outside, inside, depth, and step) and a magnified $0.02\ \text{mm}$ metric Vernier reading of $28.68\ \text{mm}$. (Krar Sec. 3; Jain Ch. 3).*

| Instrument | Main Scale Division (MSD) | Vernier Span ($n$ VSD = $m$ MSD) | Least Count (LC) | Primary Shop Application |
|---|---|---|---|---|
| Metric Vernier caliper (50-div) | $1.0\ \text{mm}$ | $50\ \text{VSD} = 49\ \text{mm}$ | $0.02\ \text{mm}$ | External/internal diameters, blind-hole depth, steps |
| Metric Vernier caliper (20-div) | $1.0\ \text{mm}$ | $20\ \text{VSD} = 19\ \text{mm}$ | $0.05\ \text{mm}$ | General shop dimensional checks |
| Imperial Vernier caliper (25-div) | $0.025\ \text{in.}$ ($1/40\ \text{in.}$) | $25\ \text{VSD} = 24\ \text{MSD}$ ($0.600\ \text{in.}$) | $0.001\ \text{in.}$ | English-unit shop measurement |
| Vernier height gauge | $1.0\ \text{mm}$ (or $0.025\ \text{in.}$) | $50\ \text{VSD} = 49\ \text{mm}$ | $0.02\ \text{mm}$ ($0.001\ \text{in.}$) | Vertical heights and scribing from a surface plate |
| Vernier depth gauge | $1.0\ \text{mm}$ | $50\ \text{VSD} = 49\ \text{mm}$ | $0.02\ \text{mm}$ | Blind holes, slots, counterbores, keyway depths |
| Gear tooth Vernier caliper | $1.0\ \text{mm}$ (two perpendicular beams) | $50\ \text{VSD} = 49\ \text{mm}$ | $0.02\ \text{mm}$ | **Pitch-line chordal thickness** of a gear tooth |

*(Jain Ch. 3; Krar Sec. 3)*

**Reading a Vernier instrument and correcting zero error:**
$$\text{Observed Reading} = \text{MSR} + (\text{VSR} \times \text{LC})$$
$$\text{True Reading} = \text{Observed Reading} - \text{Zero Error}$$
- **MSR (Main Scale Reading):** the last main-scale mark strictly to the **left** of the Vernier zero mark.
- **VSR (Vernier Scale Reading):** the Vernier division number that aligns directly with any main-scale line.
- **Zero Error (ZE):** close the jaws gently. If the Vernier zero sits to the **right** of the main-scale zero, the zero error is **positive** ($+\text{ZE}$) and must be **subtracted**. If it sits to the **left**, the zero error is **negative** ($-\text{ZE}$) and subtracting a negative **adds** its magnitude.

> [!tip] Quick fact
> - A **Vernier caliper** measures four geometry types: external diameters (outside jaws), internal bores such as a $14.46\ \text{mm}$ hole (inside jaws), **blind-hole depth** (sliding depth rod), and step heights.
> - A **gear tooth Vernier caliper** has two perpendicular Vernier scales: the vertical blade sets the chordal addendum depth, and the horizontal jaws measure the **pitch-line thickness of the gear tooth**.
> *(Jain Ch. 3, Ch. 11; Krar Sec. 3)*

> [!example] Worked Example 2. Vernier Caliper Least Count, Reading, and Zero-Error Correction
> (a) A metric Vernier caliper has $1\ \text{mm}$ main-scale divisions and $50$ Vernier divisions spanning $49\ \text{mm}$. With the jaws closed, the Vernier zero sits to the right of main zero and the 2nd Vernier division aligns (positive zero error). When measuring a shaft, the Vernier zero lies just past $28\ \text{mm}$ and the 34th Vernier division aligns with a main-scale mark. Determine the least count and the true shaft diameter.
> (b) An imperial Vernier caliper has each inch divided into $10$ tenths ($0.100\ \text{in.}$) and each tenth into $4$ subdivisions ($0.025\ \text{in.}$), with $25$ Vernier divisions spanning $24$ main subdivisions. Find its reading when the Vernier zero lies past $1\ \text{in.} + 3\ \text{tenths} + 3\ \text{subdivisions}$ and the 14th Vernier mark coincides (zero error $= 0$).
>
> **Basis:** Standard direct-reading Vernier scales; positive zero error is subtracted from the observed reading.
>
> **Step 1. Metric least count and zero error**
> $$\text{LC}_{\text{metric}} = \frac{1\ \text{MSD}}{n} = \frac{1.0\ \text{mm}}{50} = 0.02\ \text{mm}$$
> $$\text{ZE} = +2 \times 0.02\ \text{mm} = +0.04\ \text{mm}$$
>
> **Step 2. Metric observed and true reading**
> $$\text{Observed} = 28.0\ \text{mm} + (34 \times 0.02\ \text{mm}) = 28.0\ \text{mm} + 0.68\ \text{mm} = 28.68\ \text{mm}$$
> $$\text{True Diameter} = \text{Observed} - \text{ZE} = 28.68\ \text{mm} - (+0.04\ \text{mm}) = 28.64\ \text{mm}$$
>
> **Step 3. Imperial least count and reading**
> $$\text{LC}_{\text{imperial}} = \frac{0.025\ \text{in.}}{25} = 0.001\ \text{in.}$$
> $$\text{MSR} = 1.000\ \text{in.} + 3(0.100\ \text{in.}) + 3(0.025\ \text{in.}) = 1.375\ \text{in.}$$
> $$\text{Reading} = 1.375\ \text{in.} + (14 \times 0.001\ \text{in.}) = 1.389\ \text{in.}$$
>
> > [!success] Answer
> > (a) $\text{LC} = 0.02\ \text{mm}$; true shaft diameter = **$28.64\ \text{mm}$**.
> > (b) $\text{LC} = 0.001\ \text{in.}$; imperial reading = **$1.389\ \text{in.}$**.

---

## 3. Micrometers, dial indicators, and precision comparators

When a drawing requires tolerances of $\pm 0.01\ \text{mm}$ or $\pm 0.001\ \text{in.}$ (one thousandth of an inch), the Abbe offset of a Vernier caliper becomes unacceptable. The **micrometer screw gauge** puts the precision screw directly in line with the workpiece and amplifies axial spindle travel by turning it into a large circumferential rotation on a thimble. *(Krar Sec. 3; Jain Ch. 3)*

### 3.1 Outside micrometer anatomy and screw-amplification mechanics

Hold an outside micrometer in one hand: a rigid **C-frame** (often fitted with heat-insulating grip plates so hand warmth does not expand the frame) holds a fixed **anvil** opposite a movable **spindle**. Both measuring faces are carbide-tipped and lapped flat and parallel to a mirror finish of **$1\ \mu\text{in.}$ rms** so surface roughness does not corrupt the contact plane. Turning the **thimble** rotates a precision internal screw inside the graduated **sleeve (barrel)** and drives the spindle axially. A **lock nut** clamps the spindle to hold a reading, and a **ratchet stop** (or friction thimble) at the rear end slips at a fixed torque to apply **uniform measuring pressure** regardless of the operator's grip strength. *(Krar Sec. 3; Jain Ch. 3)*

![[mt-03-micrometer-anatomy-and-reading.webp|480]]
*Outside micrometer screw gauge nomenclature and a magnified $0.01\ \text{mm}$ metric sleeve-and-thimble reading ($11.82\ \text{mm}$). (Krar Sec. 3; Jain Ch. 3).*

> [!tip] Quick fact
> - **Best instrument for measuring thousandths of an inch ($0.001\ \text{in.}$) or thin sheet thickness:** the **outside micrometer**.
> - **Barrel/sleeve markings (imperial):** **$0.025\ \text{in.}$ apart** (from a $40\ \text{TPI}$ precision screw: $1/40\ \text{in.} = 0.025\ \text{in.}$ per revolution).
> - **Surface finish of micrometer anvils:** lapped to **$1\ \mu\text{in.}$ rms**.
> - **Purpose of the ratchet stop:** produces **constant, uniform measuring pressure** independent of operator skill or hand strength.
> - **Parts trap:** A micrometer caliper consists of the frame, anvil, spindle, lock nut, sleeve (barrel), thimble, and ratchet stop; a **"head screw"** is NOT a part of a micrometer caliper.
> *(Krar Sec. 3; Jain Ch. 3)*

Because one full turn of the thimble advances the spindle by one **screw pitch ($p$)**, dividing the thimble circumference into $N_{\text{thimble}}$ equal divisions yields the **least count**:
$$\text{LC}_{\text{mic}} = \frac{p}{N_{\text{thimble}}}$$
- **Standard metric micrometer:** $p = 0.50\ \text{mm}$ per revolution, $N_{\text{thimble}} = 50$ divisions $\implies \text{LC} = 0.50 / 50 = 0.01\ \text{mm}$. The sleeve carries $1\ \text{mm}$ marks on one side of the datum line and $0.5\ \text{mm}$ marks on the opposite side.
- **Standard imperial micrometer:** $40\ \text{TPI}$ screw ($p = 0.025\ \text{in.}$), $N_{\text{thimble}} = 25$ divisions $\implies \text{LC} = 0.025 / 25 = 0.001\ \text{in.}$
- **Vernier micrometer:** adds $10$ longitudinal Vernier lines along the sleeve that subdivide each thimble division into tenths to reach **$0.001\ \text{mm}$** (metric) or **$0.0001\ \text{in.}$** (imperial). *(Krar Sec. 3; Jain Ch. 3)*

### 3.2 Micrometer family variants

Different part geometries require specialized micrometer frames built around the same precision screw head:

| Micrometer Type | Defining Mechanical Feature | Primary Application | Board-Exam Trap |
|---|---|---|---|
| **Outside micrometer** | C-frame with fixed anvil and movable spindle | External diameters, sheet thickness, parallel flats | Check $0.5\ \text{mm}$ half-marks on metric sleeve |
| **Inside micrometer** | Tubular screw head with **interchangeable extension rods** | **Accurate measurement of bores** and internal diameters | Must rock slightly across bore diameter to find the true maximum |
| **Depth micrometer** | Flat base bridges the hole; **has NO anvil** | Depth of blind holes, slots, recesses, shoulders | **Sleeve reads in reverse** (numbers increase toward the base; read the last *covered* mark) |
| **Screw-thread micrometer** | Conical $60^\circ$ spindle and V-shaped anvil | **Pitch diameter** of external screw threads | Matches specific pitch ranges; does not measure major diameter |
| **Blade / tube micrometer** | Thin non-rotating blade or cylindrical anvil | Narrow grooves, O-ring seats, pipe/tube wall thickness | Cylindrical anvil avoids chordal error inside curved walls |

*(Krar Sec. 3; Galyer & Shotbolt Ch. 3)*

> [!example] Worked Example 3. Metric, Imperial, and Depth Micrometer Readings
> (a) A metric outside micrometer ($0.50\ \text{mm}$ pitch, $50$ thimble divisions) has a negative zero error of $-0.02\ \text{mm}$. Measuring a steel pin exposes the $11\ \text{mm}$ mark plus the $0.5\ \text{mm}$ half-mark past $11$, and the $32$nd thimble division aligns with the datum line. Find the true pin diameter.
> (b) An imperial outside micrometer ($40\ \text{TPI}$, $25$ thimble divisions, zero error $= 0$) shows $4$ numbered tenths plus $2$ additional $0.025\ \text{in.}$ barrel marks, with thimble mark $18$ on the datum line. Find the reading.
> (c) On a metric depth micrometer (reverse scale), the thimble edge covers the $18.5\ \text{mm}$ mark (lying between $18.5\ \text{mm}$ and $19.0\ \text{mm}$) and thimble mark $27$ aligns with the datum line. Find the hole depth.
>
> **Basis:** Standard metric ($0.01\ \text{mm}$ LC) and imperial ($0.001\ \text{in.}$ LC) screw heads; $\text{True} = \text{Observed} - \text{ZE}$.
>
> **Step 1. Metric outside micrometer**
> $$\text{LC} = \frac{0.50\ \text{mm}}{50} = 0.01\ \text{mm}$$
> $$\text{Observed} = 11.50\ \text{mm} + (32 \times 0.01\ \text{mm}) = 11.50\ \text{mm} + 0.32\ \text{mm} = 11.82\ \text{mm}$$
> $$\text{True Diameter} = 11.82\ \text{mm} - (-0.02\ \text{mm}) = 11.84\ \text{mm}$$
>
> **Step 2. Imperial outside micrometer**
> $$\text{LC} = \frac{1/40\ \text{in.}}{25} = \frac{0.025\ \text{in.}}{25} = 0.001\ \text{in.}$$
> $$\text{Sleeve Reading} = 0.400\ \text{in.} + 2(0.025\ \text{in.}) = 0.450\ \text{in.}$$
> $$\text{Total Reading} = 0.450\ \text{in.} + (18 \times 0.001\ \text{in.}) = 0.468\ \text{in.}$$
>
> **Step 3. Metric depth micrometer (reverse scale)**
> Because the thimble covers the graduations as the rod extends deeper, read the last mark covered ($18.5\ \text{mm}$) and add the thimble reading:
> $$\text{Depth} = 18.50\ \text{mm} + (27 \times 0.01\ \text{mm}) = 18.77\ \text{mm}$$
>
> > [!success] Answer
> > (a) **$11.84\ \text{mm}$**; (b) **$0.468\ \text{in.}$**; (c) **$18.77\ \text{mm}$**.

### 3.3 Dial calipers, dial indicators, and optical comparators

A **dial caliper** replaces the Vernier scale with a rack-and-pinion gear train driving a circular dial needle that reads directly to **$0.001\ \text{in.}$** or **$0.01\ \text{mm}$** (one thousandth of a centimeter). It reads faster than a Vernier caliper, though chips or grit in the rack teeth can jump a tooth and introduce a gross error. *(Krar Sec. 3)*

A **dial indicator** (plunger type) or **dial test indicator (DTI)** (pivoting lever type) is a **mechanical comparator**, not an absolute length measurer. A tiny displacement of the contact tip is magnified through a gear train or lever-and-scroll mechanism to sweep a needle over a dial graduated in $0.01\ \text{mm}$ or $0.001\ \text{mm}$ ($0.001\ \text{in.}$ or $0.0001\ \text{in.}$). In the machine shop, dial test indicators serve three essential jobs:
1. **Concentricity and Total Indicator Reading (TIR):** Mount a shaft between centers or in a V-block, rest the DTI tip on the outside diameter, and rotate the shaft one full turn. The full needle swing (max minus min) is the **TIR (runout)**; radial eccentricity is $\text{TIR}/2$.
2. **Machine setup alignment:** Sweeping a milling vise jaw parallel to table travel or dialing a part concentric in a 4-jaw independent lathe chuck.
3. **Comparative height transfer:** Zeroing the indicator on a known gauge-block stack and moving it over the workpiece to read the height deviation directly. *(Krar Sec. 3; Jain Ch. 6)*

An **optical projector (profile projector / optical comparator)** projects a magnified silhouette (typically $10\times$ to $100\times$) of a small, intricate part (such as a gear tooth, screw thread, or form tool) onto a frosted glass screen fitted with crosshairs and precision micrometer stages. Among standard shop instruments (steel scale, Vernier caliper, dial gauge, optical projector), the **optical projector** delivers the **maximum accuracy** (resolving down to $0.001\ \text{mm}$ without any contact force that could deflect delicate parts). *(Jain Ch. 8; Galyer & Shotbolt Ch. 7)*

---

## 4. Gauge blocks and angular metrology

Every micrometer, dial indicator, and sine bar in a machine shop needs a physical master standard to verify its zero and check its scale. **Gauge blocks** supply the shop's linear end standard, and pairing them with a **sine bar** turns linear precision into sub-arc-minute angular precision. *(Jain Ch. 2, Ch. 5; Krar Sec. 4)*

### 4.1 Gauge blocks (slip gauges / Johansson blocks)

A **gauge block (slip gauge)** is a hardened rectangular block of stabilized alloy steel, tungsten carbide, or ceramic whose two opposite measuring faces are ground and lapped flat, parallel, and smooth to within fractions of a micrometer. When two clean gauge blocks are pressed together and slid with a slight twisting motion, atmospheric pressure plus molecular attraction across a nanometer-thin oil film locks them together tightly enough to support their own weight. This joining process is called **wringing**, and the wrung interface adds virtually zero measurable thickness (under $0.005\ \mu\text{m}$ per joint). *(Jain Ch. 2; Galyer & Shotbolt Ch. 2)*

> [!tip] Quick fact
> - **Wringing:** The process of joining two slip gauges (gauge blocks) by sliding and twisting their lapped faces together for precision length build-up.
> - **Cleaning gauge blocks:** Clean before and after use with **chamois leather or a lint-free linen cloth** (never use a brush or cotton waste, which leave fibers or scratch the lapped faces). Apply a thin rust-preventive oil film before storage.
> - **Accuracy grades (ISO 3650):** **Grade K / 00** (calibration / reference standards in metrology labs), **Grade 0** (inspection), **Grade 1** (toolroom / workshop precision), **Grade 2** (general shop floor).
> *(Jain Ch. 2; Krar Sec. 4)*

**Rules for building a gauge-block stack (e.g., standard M87 metric set):**
1. **Minimize the number of blocks** to minimize cumulative tolerance error and wringing film buildup.
2. **Eliminate the rightmost decimal digit first** and work right to left.
3. If two protective **wear blocks** (e.g., $1.0\ \text{mm}$ or $2.0\ \text{mm}$ carbide blocks) are used at the ends of the stack, subtract their combined thickness from the target length *before* selecting the remaining blocks.

A standard **M87 metric set** contains: one $1.005\ \text{mm}$ block; $49$ blocks from $1.01$ to $1.49\ \text{mm}$ (in $0.01\ \text{mm}$ steps); $19$ blocks from $0.50$ to $9.50\ \text{mm}$ (in $0.50\ \text{mm}$ steps); and $9$ blocks from $10$ to $90\ \text{mm}$ (in $10\ \text{mm}$ steps). *(Jain Ch. 2)*

### 4.2 Protractors and the Vernier bevel protractor

For general angular layout and inspection, machinists use the **bevel protractor** head of a combination set (reads to $1^\circ$ and slides/locks anywhere along the steel rule with a flat reference base) or the **universal Vernier bevel protractor** (reads to **$5'$**, i.e., $5\ \text{arc-minutes}$).

How does the universal Vernier bevel protractor reach $5'$? Its main dial is graduated in $1^\circ$ steps. Its Vernier scale has **$12$ divisions** spanning **$23^\circ$** on the main scale (each Vernier division equals $23^\circ / 12 = 1^\circ 55'$). Compared against $2^\circ$ on the main scale, each step shifts by:
$$\text{LC}_{\text{protractor}} = 2^\circ - \frac{23^\circ}{12} = \frac{1^\circ}{12} = 5' \text{ (arc-minutes)}$$
Remember one frequent board-exam classification trap: a **bevel protractor**, a **combination set protractor**, and a **sine bar** are all angle-measuring devices, whereas an **angle iron (angle plate)** is a $90^\circ$ cast-iron workholding fixture, NOT an angle-measuring instrument. *(Jain Ch. 5; Krar Sec. 4)*

### 4.3 Sine bar geometry, $45^\circ$ sensitivity limit, and taper measurement

A **sine bar** is a hardened, stabilized, precision-ground steel bar fitted with two hardened steel **rollers (plugs) of identical diameter** seated in stepped recesses at its ends. A sine bar is always specified by the **center-to-center distance $L$ between the two rollers** (standard sizes: $100\ \text{mm}$, $200\ \text{mm}$, $250\ \text{mm}$, or $5\ \text{in.}$, $10\ \text{in.}$). *(Jain Ch. 5; Krar Sec. 4)*

Because the sine bar has no graduated scale of its own, **it cannot be used without slip gauges (gauge blocks)** and a precision surface plate. Resting one roller on the surface plate and the second roller on a gauge-block stack of height $h$ forms a right triangle in which **the length $L$ of the sine bar is the hypotenuse** and the stack height $h$ is the opposite side:
$$\sin\theta = \frac{h}{L} \implies h = L\sin\theta$$

![[mt-04-sine-bar-and-gauge-block-stack.webp|480]]
*Sine bar right-triangle geometry on a surface plate ($L$ as hypotenuse, gauge-block stack $h = L\sin\theta$) and angular error sensitivity showing why sine bars are restricted to $\theta \le 45^\circ$. (Jain Ch. 5; Galyer & Shotbolt Ch. 4).*

**Why is a sine bar never used directly for angles above $45^\circ$?** Differentiating $h = L\sin\theta$ gives $\Delta h = L\cos\theta\,\Delta\theta$, so any small stack height error $\Delta h$ produces an angular error:
$$\Delta\theta = \frac{\Delta h}{L\cos\theta} \quad (\text{radians})$$
As $\theta$ climbs past $45^\circ$, $\cos\theta$ shrinks toward zero and $\Delta\theta$ grows rapidly (at $60^\circ$, the angular error for the same $\Delta h$ is nearly double the error at $25^\circ$, and at $75^\circ$ it is almost four times larger). For angles above $45^\circ$, set up the **complement angle** ($90^\circ - \theta$) against a vertical angle plate. *(Jain Ch. 5; Galyer & Shotbolt Ch. 4)*

**Taper measurements:**
- **External taper:** Checked accurately using a **sine bar and slip gauges** (tilt the sine bar until a dial indicator swept along the top of the tapered workpiece reads zero from end to end), or by measuring across two precision rollers/balls seated at two known gauge-block heights.
- **Internal dovetail taper:** Checked using **balls (or rollers) of standard size and slip gauges** (or inside micrometer across the balls).
- **Taper per foot ($\text{TPF}$)** and **half-taper angle ($\alpha/2$):** For a conical taper of large diameter $D$, small diameter $d$, and axial length $L$ (all in inches for TPF):
$$\text{TPF} = \frac{D - d}{L} \times 12\ \text{in./ft}, \qquad \tan\left(\frac{\alpha}{2}\right) = \frac{D - d}{2L}$$
*(Krar Sec. 4; Machinery's Handbook)*

> [!tip] Quick fact
> - A sine bar **cannot be used without slip gauges (gauge blocks)**.
> - A sine bar is specified by the **center-to-center distance between its rollers**, and under the sine principle its length takes the place of the **hypotenuse**.
> - **External taper** $\to$ sine bar and slip gauges. **Internal dovetail taper** $\to$ **balls of standard size and slip gauges**.
> *(Jain Ch. 5; Krar Sec. 4)*

> [!example] Worked Example 4. Gauge Block Stack, Sine Bar Setup, and Taper per Foot
> (a) Select the minimum number of gauge blocks from a standard M87 metric set (without wear blocks) to build a stack height of $47.385\ \text{mm}$.
> (b) Compute the gauge-block stack height $h$ needed to set an angle of $25^\circ 30'$ using a $200\ \text{mm}$ sine bar, and compare the angular error caused by a $5\ \mu\text{m}$ height error at $25.5^\circ$ versus $60^\circ$.
> (c) A tapered steel shaft is $2\ \text{in.}$ long, with a large-end diameter of $1\tfrac{1}{8}\ \text{in.}$ and a small-end diameter of $\tfrac{3}{4}\ \text{in.}$ Compute its taper per foot (TPF) and half-taper angle.
>
> **Basis:** Standard M87 metric gauge block set; $\sin\theta = h/L$; $\text{TPF} = 12(D-d)/L$.
>
> **Step 1. Gauge-block selection for $47.385\ \text{mm}$ (rightmost digit first)**
> - Target: $47.385\ \text{mm}$. Eliminate $0.005$ using the $1.005\ \text{mm}$ block $\to$ remainder $= 47.385 - 1.005 = 46.38\ \text{mm}$.
> - Eliminate $0.38$ using the $1.38\ \text{mm}$ block $\to$ remainder $= 46.38 - 1.38 = 45.00\ \text{mm}$.
> - Eliminate $5.00$ using the $5.00\ \text{mm}$ block $\to$ remainder $= 45.00 - 5.00 = 40.00\ \text{mm}$.
> - Final block: $40.00\ \text{mm}$ $\to$ remainder $= 0.00\ \text{mm}$.
> - Check sum: $1.005 + 1.38 + 5.00 + 40.00 = 47.385\ \text{mm}$ ($4$ blocks).
>
> **Step 2. Sine bar stack height and angular sensitivity**
> $$h = L\sin\theta = (200\ \text{mm})\sin(25.5^\circ) = (200\ \text{mm})(0.430511) = 86.102\ \text{mm}$$
> For $\Delta h = 0.005\ \text{mm}$ ($5\ \mu\text{m}$):
> $$\Delta\theta_{25.5^\circ} = \frac{0.005\ \text{mm}}{(200\ \text{mm})\cos(25.5^\circ)} = 2.770 \times 10^{-5}\ \text{rad} = 5.71''\text{ (arc-seconds)}$$
> $$\Delta\theta_{60^\circ} = \frac{0.005\ \text{mm}}{(200\ \text{mm})\cos(60^\circ)} = 5.000 \times 10^{-5}\ \text{rad} = 10.31''\text{ (arc-seconds)}$$
>
> **Step 3. Taper per foot and half-taper angle**
> $$D = 1\tfrac{1}{8}\ \text{in.} = 1.125\ \text{in.}, \qquad d = \tfrac{3}{4}\ \text{in.} = 0.750\ \text{in.}, \qquad L = 2.0\ \text{in.}$$
> $$\text{TPF} = \frac{1.125\ \text{in.} - 0.750\ \text{in.}}{2.0\ \text{in.}} \times 12\ \text{in./ft} = \frac{0.375}{2.0} \times 12 = 2.25\ \text{in./ft} = 2\tfrac{1}{4}\ \text{in./ft}$$
> $$\frac{\alpha}{2} = \arctan\left(\frac{1.125 - 0.750}{2 \times 2.0}\right) = \arctan(0.09375) = 5.356^\circ$$
>
> > [!success] Answer
> > (a) Four blocks: **$1.005\ \text{mm} + 1.38\ \text{mm} + 5.00\ \text{mm} + 40.00\ \text{mm}$**.
> > (b) Stack height $h =$ **$86.102\ \text{mm}$**; angular error nearly doubles from $5.71''$ at $25.5^\circ$ to $10.31''$ at $60^\circ$.
> > (c) $\text{TPF} =$ **$2\tfrac{1}{4}\ \text{in./ft}$** ($2.25\ \text{in./ft}$); half-taper angle $= 5.36^\circ$.

---

## 5. Limit gauges, Taylor's principle, and inspection standards

Measuring every shaft or bore with a micrometer on a mass-production line producing 500 parts per hour is slow and prone to reading mistakes. Instead, inspectors use **fixed limit gauges**: hardened steel or carbide inspection tools machined directly to the upper and lower permissible dimensions of the feature. A gauge does not tell you *how big* a part is; it answers in one second whether the part is **within tolerance**. *(Jain Ch. 4; Chapman Pt. 2)*

### 5.1 Measuring instruments vs. gauges, tolerance, and allowance

> [!info] Gauge, tolerance, and allowance
> **Gauge (Gage):** A fixed-limit inspection device used to determine whether a part has been manufactured within the required tolerance, without indicating a specific numerical dimension.
>
> **Tolerance:** The total permissible variation allowed in a given dimension (the difference between the maximum limit and the minimum limit of a single part).
>
> **Allowance:** The intentional minimum clearance (or maximum interference) between two mating parts, representing the condition of the **tightest possible fit** ($\text{Allowance} = H_{\min} - S_{\max}$).
>
> *(Jain Ch. 4; Machinery's Handbook)*

Full ISO 286 and ANSI limit-and-fit calculations (hole-basis vs. shaft-basis systems, clearance, transition, and interference fits) are developed in [[Tolerances, fits & standards]]. Here we focus on the physical gauges that enforce those limits on the shop floor.

### 5.2 Limit gauges and Taylor's Principle of Gauge Design

Every **limit gauge** is made to the **maximum and minimum permissible sizes** of the workpiece:
- The **GO gauge** enters an acceptable hole (or passes over an acceptable shaft) freely under its own weight or light hand pressure.
- The **NOT-GO (NO-GO) gauge** is rejected by an acceptable feature; it stops at the entrance. If the NOT-GO plug enters a hole, the hole is **oversize** and must be scrapped.

Why is the GO end of a plug gauge noticeably longer than the NOT-GO end? William Taylor formulated the geometric rule that governs every modern limit gauge (**Taylor's Principle**):
1. **The GO gauge checks Maximum Material Condition (MMC) over the full length of engagement.** For a hole, MMC is the **minimum hole diameter** ($H_{\min}$); for a shaft, MMC is the **maximum shaft diameter** ($S_{\max}$). Making the GO plug a full-form cylinder equal in length to the mating engagement ensures it simultaneously checks size, roundness, straightness, and coaxiality. If the GO gauge passes, the part is guaranteed to assemble with its mate.
2. **The NOT-GO gauge checks Least Material Condition (LMC) at a single cross-section (short length or two-point contact).** For a hole, LMC is the **maximum hole diameter** ($H_{\max}$); for a shaft, LMC is the **minimum shaft diameter** ($S_{\min}$). A full-length NOT-GO plug could get jammed by a slight bend or ovality and falsely accept an oversize hole; keeping the NOT-GO gauge short ensures it checks local size independently of form error. *(Jain Ch. 4; Galyer & Shotbolt Ch. 6)*

![[mt-05-limit-gauges-and-taylors-principle.webp|480]]
*Double-ended limit plug gauge illustrating Taylor's principle (long full-form GO at MMC vs. short NOT-GO at LMC) and unilateral gauge tolerance and wear allowance allocation inside a $25.000^{+0.050}_{-0.000}\ \text{mm}$ hole tolerance zone. (Jain Ch. 4; Galyer & Shotbolt Ch. 6).*

### 5.3 Common shop gauges and gauge tolerance allocation

| Gauge Type | Feature Checked | Physical Form & Shop Use |
|---|---|---|
| **Plug gauge** (plain cylindrical) | **Cylindrical bores / holes** | Double-ended (GO long, NOT-GO short) or progressive; tests hole accuracy |
| **Ring gauge** (plain cylindrical) | External cylindrical shafts | Separate GO (longer) and NOT-GO (shorter, grooved exterior) rings |
| **Snap (gap) gauge** | External shafts, widths, thicknesses | Rigid C-frame with fixed or adjustable GO/NOT-GO anvils; fastest shaft check |
| **Thread plug gauge** | **Internal threads** (and internal pipe threads) | GO checks full thread form (pitch, flank angle, minor dia.); NOT-GO has truncated crests to check pitch diameter only |
| **Thread ring gauge** | **External threads** (and external pipe threads) | Split adjustable threaded rings; GO checks full form, NOT-GO checks pitch diameter |
| **Feeler (thickness) gauge** | **Narrow gaps and clearances** | Fan of thin hardened steel blades ($0.03\ \text{mm}$ to $1.00\ \text{mm}$); checks valve clearances, piston-cylinder gaps, and **coupling face alignment** |
| **Radius / fillet gauge** | Internal fillets and external corner radii | Stamped steel leaves with calibrated concave and convex arcs |
| **Screw pitch gauge** | Thread pitch ($P$ in mm or TPI) | Folding set of toothed blades matched against thread crests against light |

*(Krar Sec. 4; Jain Ch. 4; Chapman Pt. 2)*

> [!tip] Quick fact
> - **Limit gauges** are made to the **maximum and minimum sizes** of the work to be measured. In a limit plug gauge, the **NOT-GO size** must NOT enter a good hole.
> - **Internal threads / internal pipe threads** $\to$ **thread plug gauge**. **External threads / external pipe threads** $\to$ **thread ring gauge**.
> - **Feeler gauge:** A set of thin steel strips of calibrated thickness used to measure gaps between mating parts, set machine alignment, check **coupling face alignment** around the circumference, and measure automotive valve or piston-cylinder clearances.
> *(Krar Sec. 4; Jain Ch. 4)*

**Gauge Maker's Tolerance and Wear Allowance (Unilateral System):**
Gauges themselves cannot be manufactured to an exact zero-tolerance dimension. Under the standard **unilateral workshop system**, the gauge tolerance sits entirely **inside** the workpiece tolerance zone so that no bad part is ever accepted:
- **Gauge tolerance ($T_g$):** typically **$10\%$ of the workpiece tolerance** ($T_g = 0.10\,T_w$).
- **Wear allowance ($W$):** applied **only to the GO gauge** (because the GO gauge rubs every good part, whereas the NOT-GO gauge rarely enters). Typically $W = 5\%$ to $10\%$ of $T_w$, shifting the GO plug *upward* into the work tolerance (or shifting a GO ring/snap *downward* into the shaft tolerance) so it wears toward the rejection limit over its service life. *(Jain Ch. 4; Galyer & Shotbolt Ch. 6)*

> [!example] Worked Example 5. Limit Plug Gauge Sizing with Gauge Tolerance and Wear Allowance
> Design unilateral workshop GO and NOT-GO plain plug gauges to inspect a hole specified as $25.000^{+0.050}_{-0.000}\ \text{mm}$. Use a gauge tolerance equal to $10\%$ of the workpiece tolerance and a wear allowance equal to $10\%$ of the workpiece tolerance on the GO end.
>
> **Basis:** Unilateral system (gauge tolerances placed inside work tolerance); GO plug checks $H_{\min}$ (MMC) with wear allowance added; NOT-GO plug checks $H_{\max}$ (LMC) with no wear allowance.
>
> **Step 1. Workpiece limits and tolerance**
> $$H_{\min} = 25.000\ \text{mm}, \qquad H_{\max} = 25.050\ \text{mm}$$
> $$T_w = H_{\max} - H_{\min} = 25.050\ \text{mm} - 25.000\ \text{mm} = 0.050\ \text{mm}$$
>
> **Step 2. Gauge tolerance and wear allowance**
> $$T_g = 0.10\,T_w = 0.10(0.050\ \text{mm}) = 0.005\ \text{mm}$$
> $$W = 0.10\,T_w = 0.10(0.050\ \text{mm}) = 0.005\ \text{mm}$$
>
> **Step 3. GO plug gauge limits (shifted upward by wear allowance $W$, plus $T_g$)**
> $$\text{GO}_{\min} = H_{\min} + W = 25.000\ \text{mm} + 0.005\ \text{mm} = 25.005\ \text{mm}$$
> $$\text{GO}_{\max} = \text{GO}_{\min} + T_g = 25.005\ \text{mm} + 0.005\ \text{mm} = 25.010\ \text{mm}$$
>
> **Step 4. NOT-GO plug gauge limits (placed inside $H_{\max}$, no wear allowance)**
> $$\text{NOT-GO}_{\max} = H_{\max} = 25.050\ \text{mm}$$
> $$\text{NOT-GO}_{\min} = H_{\max} - T_g = 25.050\ \text{mm} - 0.005\ \text{mm} = 25.045\ \text{mm}$$
>
> > [!success] Answer
> > **GO plug gauge:** $25.005\ \text{mm}$ to $25.010\ \text{mm}$ (wears down toward $25.000\ \text{mm}$).
> > **NOT-GO plug gauge:** $25.045\ \text{mm}$ to $25.050\ \text{mm}$.

---

## 6. Surface texture, flatness, and form metrology

Two shafts can both measure exactly $25.00\ \text{mm}$ on a micrometer and still behave completely differently in service: one with deep feed grooves will tear through an oil film and seize a bearing, while a ground and lapped shaft runs smoothly for years. **Surface metrology** quantifies the microscopic peaks and valleys left by cutting and abrasive processes, while **form metrology** verifies macroscopic flatness, straightness, and roundness. *(ASME B46.1; Jain Ch. 9)*

### 6.1 Surface texture components and roughness parameters ($R_a$ vs. $R_q$)

Under **ASME B46.1**, a real machined surface combines four distinct geometric features:

> [!info] Surface texture terminology
> **Roughness:** The relatively **finely spaced irregularities** of a surface resulting directly from the cutting action of the tool edge or abrasive grains.
>
> **Waviness:** Surface irregularities or departures from the nominal surface of **greater spacing than roughness**, caused by machine-tool vibration, workpiece deflection, spindle runout, or heat-treatment warping.
>
> **Lay:** The predominant **direction** of the surface pattern (circular, radial, parallel, cross-hatched, or multi-directional), determined by the machining method.
>
> **Flaws:** Random, unintentional interruptions in the surface texture such as scratches, cracks, blowholes, or inclusions.
>
> *(ASME B46.1; Jain Ch. 9)*

Two quantitative height parameters dominate engineering drawings and board exams:
- **Arithmetic average roughness ($R_a$, formerly CLA or AA):** The arithmetic mean of the absolute vertical deviations $|y_i|$ measured from the mean line over a sampling length $L$:
$$R_a = \frac{1}{L}\int_0^L |y(x)|\,dx \approx \frac{1}{n}\sum_{i=1}^{n} |y_i|$$
- **Root-mean-square roughness ($R_q$ or $\text{rms}$):** The square root of the mean of the squared deviations from the mean line:
$$R_q = \text{rms} = \sqrt{\frac{1}{L}\int_0^L y(x)^2\,dx} \approx \sqrt{\frac{1}{n}\sum_{i=1}^{n} y_i^2}$$
Because squaring weights high peaks more heavily than low ones, **$R_q$ is always greater than or equal to $R_a$**. For a pure sinusoidal profile, $R_q / R_a = \pi / (2\sqrt{2}) \approx 1.11$. Both are expressed in **micrometers ($\mu\text{m}$)** or **micro-inches ($\mu\text{in.}$)**, where $1\ \mu\text{m} \approx 39.37\ \mu\text{in.}$ (roughly $40\ \mu\text{in.}$). *(ASME B46.1; Machinery's Handbook)*

A **profilometer (surface roughness tester)** measures surface roughness by dragging a fine diamond stylus across the workpiece and converting vertical stylus deflection into an electrical readout in $\mu\text{in.}$ rms or $\mu\text{m}$ $R_a$. *(Jain Ch. 9; Krar Sec. 4)*

| Machining / Finishing Process | Typical Roughness ($\mu\text{in.}$ rms / $R_a$) | Metric Equivalent ($\mu\text{m}$ $R_a$) | Typical Shop Application |
|---|---|---|---|
| **Heavy cuts / coarse feed** (rough turning, shaping, sand casting) | **$\ge 500\ \mu\text{in.}$** | $\ge 12.5\ \mu\text{m}$ | Unmachined or rough-cut clearance faces |
| **Ordinary machining** (turning, milling, drilling) | **$63$ to $125\ \mu\text{in.}$** | $1.6$ to $3.2\ \mu\text{m}$ | General structural fits, non-sliding mating faces |
| **Precision grinding** (cylindrical, surface) | **$8$ to $32\ \mu\text{in.}$** | $0.2$ to $0.8\ \mu\text{m}$ | Bearing journals, hydraulic rods, precision slides |
| **Honing / lapping / superfinishing** | **$2$ to $8\ \mu\text{in.}$** | $0.05$ to $0.2\ \mu\text{m}$ | Cylinder bores, valve spools, precision seals |
| **Mirror finish / micrometer anvils / gauge blocks** | **$\approx 1\ \mu\text{in.}$ rms** | $\approx 0.025\ \mu\text{m}$ | Optical/metrological reference faces, micrometer anvils |

*(Machinery's Handbook; ASME B46.1; Jain Ch. 9)*

### 6.2 Flatness, surface plates, V-blocks, and optical flats

**Surface plates** provide the master horizontal datum plane in the machine shop (used to check the flatness of pump slide valves, gasket faces, and scraped ways by rubbing with Prussian blue and inspecting contact spots). Two materials dominate:
- **Granite:** Hard, non-magnetic, rust-proof, thermally stable, and **does not raise a burr** when nicked (a dent simply chips out below the datum plane).
- **Grey cast iron:** Chosen historically and in scraping shops because **free graphite flakes make the surface self-lubricating**, allowing heavy gauges and workpieces to slide smoothly without galling, while damping vibration and retaining dimensional stability after stress-relieving. *(Jain Ch. 7; Chapman Pt. 1)*

**V-blocks** cradle **cylindrical jobs** (shafts, pins, mandrels) during layout, drilling, and concentricity checks with a dial indicator. One subtle geometric caution: rotating a shaft in a V-block catches ovality (2-lobed error), but a 3-lobed "constant-diameter" shaft can appear round on a micrometer while showing runout in a $60^\circ$ or $90^\circ$ V-block; precision roundness testing therefore requires a high-accuracy spindle (roundness tester). *(Jain Ch. 7)*

An **optical flat** is a thick circular disc of fused quartz or borosilicate glass whose faces are optically polished flat to within $0.05\ \mu\text{m}$ (tenths of thousandths of a centimeter). When placed on a lapped metallic surface (such as a gauge block or micrometer anvil) under **monochromatic light** (commonly helium light, $\lambda = 0.5876\ \mu\text{m}$, giving $\lambda/2 = 0.2938\ \mu\text{m} \approx 11.6\ \mu\text{in.}$), light reflecting from the bottom of the optical flat interferes with light reflecting from the workpiece surface to create alternating bright and dark **interference fringes (bands)**:
- **Straight, parallel, equally spaced fringes:** The surface is **flat** (the uniform air wedge reflects a slight tilt of the flat).
- **Curved or concentric circular fringes:** The surface is **convex or concave** (out of flat). Each fringe band of curvature represents a height change of exactly **one-half wavelength ($\lambda / 2$)**:
$$\Delta h = N \left(\frac{\lambda}{2}\right)$$
where $N$ is the number of fringe widths by which a band curves away from a straight tangent line across the face. *(Jain Ch. 8; Galyer & Shotbolt Ch. 7)*

![[mt-06-surface-texture-and-optical-flat.webp|480]]
*Surface profile separating short-wavelength roughness ($R_a$, $R_q$) from longer-wavelength waviness (left) and monochromatic optical-flat interference fringes comparing a flat plane against a curved surface error (right). (ASME B46.1; Jain Ch. 8–9).*

> [!tip] Quick fact
> - **Profilometer:** Instrument used to measure the degree of surface roughness in micro-inches ($\mu\text{in.}$ rms) or micrometers ($\mu\text{m}$ $R_a$).
> - **Surface finish benchmarks:** Heavy cuts / coarse feed $\ge 500\ \mu\text{in.}$ rms; **mirror finish** and **micrometer anvils** $\approx 1\ \mu\text{in.}$ rms.
> - **Optical flat:** Checks the **flatness of plane surfaces** to tenths of thousandths of a centimeter ($\sim 0.05$ to $0.3\ \mu\text{m}$) using light-wave interference fringes ($\Delta h = N\lambda/2$).
> - **Grey cast-iron surface plate:** Selected because **graphite flakes make it self-lubricating** (plus high damping and wear resistance). **Granite** is the modern rust-free, burr-free alternative.
> *(Jain Ch. 7–9; Machinery's Handbook)*

> [!example] Worked Example 6. Surface Roughness ($R_a$, $R_q$) and Optical Flat Flatness Error
> (a) A stylus profilometer records 10 equally spaced height deviations from the mean line (in $\mu\text{m}$): $+0.8,\ +1.4,\ +0.9,\ -0.7,\ -1.5,\ -1.0,\ +0.6,\ +1.3,\ -0.8,\ -1.0$. Compute the arithmetic average roughness $R_a$ and the root-mean-square roughness $R_q$ in both $\mu\text{m}$ and $\mu\text{in.}$
> (b) A lapped seal face is inspected under an optical flat using monochromatic helium light ($\lambda = 0.5876\ \mu\text{m}$). The interference bands curve by $N = 3.5$ fringe widths across the face. Calculate the flatness error in $\mu\text{m}$ and $\mu\text{in.}$
>
> **Basis:** Discrete approximations of $R_a$ and $R_q$ over $n = 10$ points; $1\ \mu\text{in.} = 0.0254\ \mu\text{m}$; optical flat fringe step $= \lambda/2$.
>
> **Step 1. Verify mean line and compute $R_a$**
> $$\sum y_i = (0.8 + 1.4 + 0.9 + 0.6 + 1.3) - (0.7 + 1.5 + 1.0 + 0.8 + 1.0) = 5.0 - 5.0 = 0\ \mu\text{m}$$
> $$\sum |y_i| = 5.0 + 5.0 = 10.0\ \mu\text{m}$$
> $$R_a = \frac{10.0\ \mu\text{m}}{10} = 1.000\ \mu\text{m} = \frac{1.000\ \mu\text{m}}{0.0254\ \mu\text{m}/\mu\text{in.}} = 39.4\ \mu\text{in.}$$
>
> **Step 2. Compute $R_q$ (rms)**
> $$\sum y_i^2 = 0.8^2 + 1.4^2 + 0.9^2 + (-0.7)^2 + (-1.5)^2 + (-1.0)^2 + 0.6^2 + 1.3^2 + (-0.8)^2 + (-1.0)^2$$
> $$\sum y_i^2 = 0.64 + 1.96 + 0.81 + 0.49 + 2.25 + 1.00 + 0.36 + 1.69 + 0.64 + 1.00 = 10.84\ \mu\text{m}^2$$
> $$R_q = \sqrt{\frac{10.84\ \mu\text{m}^2}{10}} = \sqrt{1.084\ \mu\text{m}^2} = 1.041\ \mu\text{m} = \frac{1.041\ \mu\text{m}}{0.0254\ \mu\text{m}/\mu\text{in.}} = 41.0\ \mu\text{in.}$$
> (Sanity check: $R_q > R_a$, with $R_q / R_a = 1.041$.)
>
> **Step 3. Optical flat flatness error**
> $$\Delta h = N\left(\frac{\lambda}{2}\right) = (3.5)\left(\frac{0.5876\ \mu\text{m}}{2}\right) = (3.5)(0.2938\ \mu\text{m}) = 1.028\ \mu\text{m}$$
> $$\Delta h = \frac{1.028\ \mu\text{m}}{0.0254\ \mu\text{m}/\mu\text{in.}} = 40.5\ \mu\text{in.}$$
>
> > [!success] Answer
> > (a) $R_a =$ **$1.00\ \mu\text{m}$** ($39.4\ \mu\text{in.}$); $R_q =$ **$1.04\ \mu\text{m}$** ($41.0\ \mu\text{in.}$).
> > (b) Flatness error $\Delta h =$ **$1.03\ \mu\text{m}$** ($40.5\ \mu\text{in.}$).

---

## 7. Auxiliary shop and plant measurement instruments

Beyond length, angle, and surface finish, machine shop and mechanical engineering board exams regularly test instrument-to-quantity identification across speed, power, flow, viscosity, and sensing transducers. Selecting the right instrument starts with matching the physical quantity and the required resolution.

![[mt-07-metrology-instrument-resolution-hierarchy.webp|480]]
*Logarithmic resolution hierarchy of shop dimensional metrology instruments from steel rules ($500\ \mu\text{m}$) down to optical flats ($0.05\ \mu\text{m}$). (Jain Ch. 1–8; Krar Sec. 3–4).*

| Instrument | Quantity Measured | Operating Principle & Key Board Detail |
|---|---|---|
| **Tachometer** | Rotational speed (rpm) | Mechanical centrifugal, eddy-current, or optical/magnetic pickup for accurate shaft speed |
| **Tesla fluid-friction dynamometer** | Shaft power at **high speed and small viscous force** | Parallel smooth discs shearing a fluid film; suited to high-rpm turbines where Prony brakes overheat |
| **Rotameter** | **Flow rate of liquids and gases** | Variable-area vertical tapered glass tube with a free-floating bob (height $\propto$ flow rate) |
| **Hot-wire anemometer** | **Velocity of an air or gas stream** | Electrically heated fine wire cooled by forced convection; resistance change maps to air velocity |
| **Saybolt Universal Viscometer (SUV)** | **Fluid viscosity (ASTM standard)** | Measures efflux time in seconds (SSU) for $60\ \text{mL}$ of oil to drain through a calibrated orifice at fixed temperature |
| **Pyrometer** | High temperatures (furnaces, molten metal) | Radiation or optical brightness comparison without contacting the hot body |
| **Piezoelectric crystal transducer** | Dynamic force, pressure, acceleration | Generates electric charge under strain; exhibits **very high output impedance** (requires a high-impedance charge amplifier) |

*(Jain Ch. 1; Machinery's Handbook; Krar Sec. 3)*

> [!tip] Quick fact
> - **Instrument-to-quantity quick map:** **Tachometer** $\to$ rpm; **Rotameter** $\to$ flow of liquids and gases; **Hot-wire anemometer** $\to$ air-stream velocity; **Saybolt Universal Viscometer** $\to$ ASTM viscosity; **Tesla fluid-friction dynamometer** $\to$ power at high speed with small viscous force; **Piezoelectric crystal** $\to$ **high** impedance.
> *(Jain Ch. 1; Machinery's Handbook)*

---

## 8. Self-checks

> [!question]- 1. Why is a standard outside micrometer inherently more accurate than a Vernier caliper, even if both are read to $0.01\ \text{mm}$?
> > [!success]- Answer
> > A micrometer satisfies **Abbe's alignment principle** because its measuring screw axis is collinear with the dimension being measured (offset $d = 0$). A Vernier caliper places the workpiece at a perpendicular offset $d$ down the jaws from the main beam, so any microscopic jaw play or tilt $\theta$ creates a first-order error $e = d\tan\theta$. In addition, the micrometer's ratchet stop controls measuring force consistently.

> [!question]- 2. An aluminum workpiece ($\alpha_{\text{Al}} = 24.7\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C})$) and a steel workpiece ($\alpha_{\text{steel}} = 10.8\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C})$) are both checked with a steel micrometer in a $30\ {}^\circ\text{C}$ shop. Which measurement has a larger thermal error relative to the $20\ {}^\circ\text{C}$ drawing specification, and why?
> > [!success]- Answer
> > The **aluminum workpiece** has the larger thermal error. Both the steel workpiece and the steel micrometer expand by the same fractional amount ($10.8\times 10^{-6}\times 10$), so their thermal expansions cancel and the steel part reads its true $20\ {}^\circ\text{C}$ size. The aluminum expands by $(24.7 - 10.8) = 13.9\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C})$ more than the steel micrometer, so the gauge reads oversize.

> [!question]- 3. Which micrometer has no anvil, and what reading mistake do students commonly make on its sleeve?
> > [!success]- Answer
> > The **depth micrometer** has no anvil (its flat base bridges the hole while the measuring rod extends downward). Because the thimble moves *over* the sleeve graduations as the rod extends deeper, the **sleeve numbers run in reverse**; students mistakenly read the highest *visible* mark instead of the last mark *covered* by the thimble edge.

> [!question]- 4. A machinist needs to set a workpiece at $65^\circ$ on a surface plate using a $200\ \text{mm}$ sine bar. Why should the machinist NOT set $h = 200\sin 65^\circ$ directly, and what is the correct procedure?
> > [!success]- Answer
> > Angular sensitivity error is $\Delta\theta = \Delta h / (L\cos\theta)$. Above $45^\circ$, $\cos\theta$ drops rapidly and magnifies any small gauge-block or roller error into a large angular error. The correct procedure is to clamp the workpiece to a $90^\circ$ angle plate and set the **complement angle** ($90^\circ - 65^\circ = 25^\circ$) with $h = 200\sin 25^\circ = 84.524\ \text{mm}$.

> [!question]- 5. Under Taylor's principle, why must the GO plug gauge be long (full engagement length) while the NOT-GO plug gauge is short?
> > [!success]- Answer
> > The **GO plug** checks Maximum Material Condition ($H_{\min}$) together with geometric form (straightness, roundness, coaxiality) so that passing guarantees assembly with a mating shaft. The **NOT-GO plug** checks Least Material Condition ($H_{\max}$) locally; if it were long, a slight bend or taper in an oversize hole could bind the plug and falsely pass a rejected part.

> [!question]- 6. What distinguishes surface roughness from waviness, and why is $R_q$ (rms) always numerically larger than $R_a$?
> > [!success]- Answer
> > **Roughness** consists of finely spaced tool or abrasive marks, whereas **waviness** consists of wider-spaced undulations caused by machine vibration, deflection, or warping. Because $R_q = \sqrt{\frac{1}{n}\sum y_i^2}$ squares each deviation before averaging, taller peaks contribute disproportionately more than in the linear average $R_a = \frac{1}{n}\sum |y_i|$ (for a sine wave, $R_q \approx 1.11\,R_a$).

> [!question]- 7. A foot rule is graduated in eighths of an inch. How many $1/8\ \text{in.}$ divisions does it contain, and how do you size a try square and a pipe vs. a tube?
> > [!success]- Answer
> > A $12\ \text{in.}$ foot rule has $12 \times 8 = 96$ eighth-inch divisions ($48$ quarter-inch divisions). A **try square** is sized from the **inner edge of the stock to the end of the blade**. **Pipe** is sized by nominal **inside diameter**, whereas **tubing** is sized by exact **outside diameter**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Vernier & Micrometer Least Count, Reading, and Zero Error
- **Spot it:** Given main-scale division (MSD) and Vernier count $n$, or screw pitch $p$ and thimble divisions $N$, plus an observed scale position and optional zero error.
- **3-Minute Steps:**
  1. Compute least count: $\text{LC}_{\text{vernier}} = \text{MSD}/n$ (typically $0.02\ \text{mm}$ or $0.001\ \text{in.}$); $\text{LC}_{\text{mic}} = p/N$ ($0.01\ \text{mm}$ or $0.001\ \text{in.}$).
  2. Read $\text{MSR}$ (check whether a $0.5\ \text{mm}$ half-mark is exposed on a metric micrometer, or $0.025\ \text{in.}$ subdivisions on an imperial barrel).
  3. Add $\text{VSR} \times \text{LC}$ (or $\text{Thimble} \times \text{LC}$).
  4. Apply zero error algebraically: $\text{True} = \text{Observed} - \text{ZE}$ (subtract positive ZE; add magnitude of negative ZE).
- **Traps & conventions:** Imperial micrometer barrel marks are **$0.025\ \text{in.}$** apart ($40\ \text{TPI}$), not $0.05\ \text{in.}$; depth micrometers have **no anvil** and read **covered** sleeve marks in reverse.
- **Sanity check:** A standard metric micrometer thimble advances $0.50\ \text{mm}$ per turn, so the fractional part after the decimal must match whether the $0.5\ \text{mm}$ mark is visible ($0.50$ to $0.99$) or hidden ($0.00$ to $0.49$).

### Pattern 2: Differential Thermal Expansion in Metrology
- **Spot it:** Given a nominal dimension $L_0$ at reference temperature, room temperature $T$ (often $30\ {}^\circ\text{C}$), and two expansion coefficients ($\alpha_{\text{part}}$ and $\alpha_{\text{gauge}}$).
- **3-Minute Steps:**
  1. Set $T_{\text{ref}} = 20\ {}^\circ\text{C}$ ($68\ {}^\circ\text{F}$) per ISO 1 unless another reference temperature is stated, so $\Delta T = T - 20\ {}^\circ\text{C}$.
  2. Read the question stem carefully:
     - **"Length of the part at measuring (room) temperature"** $\implies L_p = L_0[1 + \alpha_p \Delta T]$.
     - **"Apparent reading on the steel gauge"** $\implies L_{\text{app}} = L_0[1 + (\alpha_p - \alpha_g)\Delta T]$.
  3. Watch micro-units: $24.7\ \mu\text{m}/(\text{m}\cdot{}^\circ\text{C}) = 24.7 \times 10^{-6}\ /^\circ\text{C}$.
- **Traps & conventions:** Board problems frequently list **both** $L_p$ (e.g., $20.026\ \text{mm}$) and $L_{\text{app}}$ (e.g., $20.024\ \text{mm}$) as multiple-choice distractors. Check whether the question asks for the *part's actual length* or the *gauge reading*.
- **Sanity check:** For $L_0 \approx 20\ \text{mm}$ and $\Delta T = 10\ {}^\circ\text{C}$, $\Delta L$ is a few micrometers ($0.002$ to $0.005\ \text{mm}$), never millimeters.

### Pattern 3: Sine Bar, Taper per Foot (TPF), and Gauge Block Stacking
- **Spot it:** Given sine-bar center distance $L$ and angle $\theta$ (or height $h$), or tapered shaft diameters $D$, $d$, and length $L$, or a target stack height to assemble from an M87 set.
- **3-Minute Steps:**
  1. Sine bar: $h = L\sin\theta$ or $\theta = \arcsin(h/L)$ ($L$ is always the **hypotenuse**, never the adjacent base).
  2. Taper per foot: $\text{TPF} = \frac{D - d}{L}\times 12$ (keep $D, d, L$ in inches). Half-taper angle: $\tan(\alpha/2) = \frac{D - d}{2L}$.
  3. Gauge blocks: subtract wear blocks first (if any), then strip the **rightmost nonzero decimal digit** step by step using the fewest blocks.
- **Traps & conventions:** Never use $\tan\theta = h/L$ for a sine bar; never use a sine bar directly above $45^\circ$.
- **Sanity check:** For a sine bar, $h$ must always be strictly less than $L$ (and $h \le 0.707\,L$ for $\theta \le 45^\circ$).

### Pattern 4: Limit Gauge Sizing & Optical Flat / Roughness Calculations
- **Spot it:** Hole or shaft limits given with a request for GO / NOT-GO gauge dimensions, or optical flat fringes $N$ with wavelength $\lambda$, or profile deviations $y_i$ for $R_a / R_q$.
- **3-Minute Steps:**
  1. Plug gauge (hole): $\text{GO}$ sits at $H_{\min}$ (MMC) shifted upward by wear allowance $W$ plus $T_g = 0.10\,T_w$; $\text{NOT-GO}$ sits at $H_{\max}$ (LMC) shifted downward by $T_g$.
  2. Snap/ring gauge (shaft): reverse directions ($\text{GO}$ at $S_{\max}$ shifted downward by $W$ and $T_g$; $\text{NOT-GO}$ at $S_{\min}$ shifted upward by $T_g$).
  3. Optical flat: $\Delta h = N(\lambda / 2)$ (for helium light, $\lambda/2 \approx 0.294\ \mu\text{m} \approx 11.6\ \mu\text{in.}$).
- **Traps & conventions:** Never apply wear allowance to a NOT-GO gauge; remember $1\ \mu\text{m} = 0.001\ \text{mm} \approx 39.37\ \mu\text{in.}$
- **Sanity check:** Both GO and NOT-GO workshop gauge dimensions must lie strictly inside $[H_{\min}, H_{\max}]$ (or $[S_{\min}, S_{\max}]$); $R_q$ must always exceed $R_a$.

---

## Appendix A. Formula Sheet

| Quantity / Relation | Formula | Symbols & Units |
|---|---|---|
| Micron & mil conversions | $1\ \mu\text{m} = 0.001\ \text{mm} = 10^{-6}\ \text{m} \approx 39.37\ \mu\text{in.}$; $1\ \text{mil} = 0.001\ \text{in.} = 25.4\ \mu\text{m}$ | $\mu\text{m}$ (micrometer), $\mu\text{in.}$ (micro-inch) |
| Abbe error | $e_{\text{Abbe}} = d\tan\theta \approx d\,\theta$ | $d$ = Abbe offset ($\text{mm}$), $\theta$ = jaw tilt ($\text{rad}$) |
| Cosine error (caliper / mic) | $L_m = L / \cos\phi$ | $L$ = true thickness, $\phi$ = misalignment angle |
| Cosine error (plunger probe) | $\Delta y_m = \Delta y\cos\phi$ | $\Delta y$ = true displacement, $\phi$ = probe inclination |
| Thermal expansion (true part) | $L_p(T) = L_0\left[1 + \alpha_p(T - T_{\text{ref}})\right]$ | $T_{\text{ref}} = 20\ {}^\circ\text{C}$ ($68\ {}^\circ\text{F}$), $\alpha$ in $/{}^\circ\text{C}$ |
| Apparent reading (differential) | $L_{\text{app}} = L_0\left[1 + (\alpha_p - \alpha_g)(T - T_{\text{ref}})\right]$ | $\alpha_p$ = part CTE, $\alpha_g$ = gauge CTE |
| Vernier least count (general) | $\text{LC} = \text{MSD} - \text{VSD} = \text{MSD}\left(\frac{n - m}{n}\right)$ | $n$ VSD $= m$ MSD; when $m = n-1$, $\text{LC} = \text{MSD}/n$ |
| Vernier / mic true reading | $R_{\text{true}} = \text{MSR} + (\text{VSR} \times \text{LC}) - \text{ZE}$ | Subtract $+\text{ZE}$; add magnitude of $-\text{ZE}$ |
| Micrometer least count | $\text{LC}_{\text{mic}} = \frac{p}{N_{\text{thimble}}}$ | $p$ = screw pitch ($0.5\ \text{mm}$ or $0.025\ \text{in.}$), $N$ = thimble divisions |
| Vernier bevel protractor LC | $\text{LC} = 2^\circ - \frac{23^\circ}{12} = 5'$ | $12$ Vernier divisions span $23^\circ$ on main dial |
| Sine bar relation | $\sin\theta = \frac{h}{L} \implies h = L\sin\theta$ | $L$ = roller center distance (hypotenuse), $\theta \le 45^\circ$ |
| Sine bar angular sensitivity | $\Delta\theta = \frac{\Delta h}{L\cos\theta}$ | $\Delta\theta$ in radians; blows up as $\theta \to 90^\circ$ |
| Taper per foot & half-angle | $\text{TPF} = \frac{D - d}{L}\times 12$; $\tan\left(\frac{\alpha}{2}\right) = \frac{D - d}{2L}$ | $D, d, L$ in inches for TPF ($\text{in./ft}$) |
| Workshop gauge tolerance & wear | $T_g = 0.10\,T_w$; $W \approx 0.05\text{ to }0.10\,T_w$ (GO only) | $T_w$ = workpiece tolerance; unilateral inside $T_w$ |
| Arithmetic average roughness | $R_a = \frac{1}{n}\sum_{i=1}^{n} |y_i|$ | $y_i$ = vertical deviations from mean line ($\mu\text{m}$ or $\mu\text{in.}$) |
| RMS roughness | $R_q = \text{rms} = \sqrt{\frac{1}{n}\sum_{i=1}^{n} y_i^2}$ | $R_q \approx 1.11\,R_a$ (sinusoidal profile) |
| Optical flat flatness error | $\Delta h = N\left(\frac{\lambda}{2}\right)$ | $N$ = fringe curvature count; $\lambda_{\text{He}} = 0.5876\ \mu\text{m}$ |

---

## Appendix B. Board Traps

1. **Swapping accuracy, precision (repeatability), and least count:** Accuracy is closeness to the true size; repeatability (precision) is giving the same reading again and again (the most important characteristic of a measuring instrument); least count is the smallest readable increment.
2. **Sine bar hypotenuse vs. adjacent base:** Under the sine principle, the center-to-center length $L$ of the sine bar is the **hypotenuse** ($\sin\theta = h/L$), never the adjacent horizontal leg ($\tan\theta$).
3. **Using a sine bar without slip gauges or above $45^\circ$:** A sine bar cannot function without slip gauges (gauge blocks) and loses angular accuracy rapidly above $45^\circ$.
4. **Micrometer parts and barrel spacing:** Imperial micrometer barrel marks are **$0.025\ \text{in.}$** apart ($40\ \text{TPI}$); a **"head screw"** is NOT a part of a micrometer caliper; the **ratchet stop** provides uniform measuring pressure.
5. **Depth micrometer traps:** The **depth micrometer** is the micrometer with **no anvil**, and its sleeve graduations run in **reverse** (read the last mark covered by the thimble).
6. **Inside micrometer vs. Vernier caliper for bores:** For the most accurate bore measurement, use an **inside micrometer** (available with extension rods), which aligns directly with the bore diameter.
7. **Thermal expansion stem reading:** Check carefully whether the problem asks for the **actual part length at room temperature** ($L_0[1+\alpha_p\Delta T]$) or the **apparent gauge reading** ($L_0[1+(\alpha_p-\alpha_g)\Delta T]$). Both values often appear in the choices.
8. **Gauge block cleaning:** Clean gauge blocks before and after use with **chamois leather or linen cloth**, never with a brush or cotton waste.
9. **GO vs. NOT-GO acceptance logic:** A limit gauge is made to the maximum and minimum work sizes; on a good part, **GO enters/passes** and **NOT-GO must NOT enter/pass**. Accepting a part when NOT-GO enters is a classic sign-flip trap.
10. **Internal vs. external thread gauges:** Internal threads (including internal pipe threads) are checked with a **thread plug gauge**; external threads are checked with a **thread ring gauge**.
11. **Angle iron vs. angle-measuring tools:** An **angle iron** is a workholding/structural member, NOT an angle-measuring instrument (unlike bevel protractors, combination protractors, and sine bars).
12. **Roughness vs. waviness and $R_a$ vs. $R_q$:** Roughness is fine tool-mark spacing; waviness is wider-spaced undulation. $R_q$ (rms) is always larger than $R_a$ ($\approx 1.11\,R_a$ for a sine wave); micrometer anvils and mirror finishes sit at **$1\ \mu\text{in.}$ rms**, while heavy cuts sit at **$\ge 500\ \mu\text{in.}$ rms**.
13. **Pipe vs. tubing and wire gauge direction:** **Pipe** is measured by nominal **inside diameter**, **tubing** by **outside diameter**. On standard wire gauges, **higher gauge numbers mean smaller diameters** (#25 is smaller than #20).
14. **Try square sizing:** Measured from the **inner edge of the stock to the end of the blade** (exclude the stock thickness).

---

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Sections / Chapters Used | Mapped Reading-Pack Sections |
|---|---|---|
| Krar, Gill & Smid, *Technology of Machine Tools* (8th ed.) | Sec. 3 (Measurement), Sec. 4 (Layout & Inspection) | Sections 1–5, 7 |
| Jain, *Engineering Metrology* (20th ed.) | Ch. 1–5 (Standards, Linear/Angular, Gauges), Ch. 6–9 (Comparators, Flatness, Interferometry, Surface Finish), Ch. 11 (Gear Metrology) | Sections 1–7 |
| Galyer & Shotbolt, *Metrology for Engineers* (5th ed.) | Ch. 1–4 (Principles, Standards, Linear & Angular), Ch. 6–7 (Limit Gauging, Optical Metrology) | Sections 1, 3–6 |
| Chapman, *Workshop Technology* (Parts 1 & 2) | Part 1 (Rules, Calipers, Squares, Surface Plates), Part 2 (Micrometers, Limit Gauges) | Sections 2, 3, 5, 6 |
| Oberg et al., *Machinery's Handbook* (31st ed.) | Metrology, Gauge Blocks, Tapers, Surface Texture, Pipe/Tubing & Wire Gauges | Sections 1–4, 6, 7 |
| ASME B46.1 & ISO 1 | Surface Texture definitions ($R_a$, $R_q$, waviness, lay); $20\ {}^\circ\text{C}$ reference temperature | Sections 1, 6 |
| *Machine Design with Machine Shop Practice References* | Lec 24, p. 62 (Machine Shop Practice summary) | Sections 1–7 |

### Figure Specifications (`Images/`)

| # | Filename | Section | Description |
|---|---|---|---|
| 1 | `mt-01-metrology-errors-and-abbe-principle.webp` | Section 1.3 | Three-panel diagram: Abbe alignment (micrometer in-line vs. caliper offset $d\tan\theta$), cosine misalignment error, and differential thermal expansion of aluminum vs. steel relative to ISO 1 ($20\ {}^\circ\text{C}$). |
| 2 | `mt-02-vernier-caliper-and-scale-reading.webp` | Section 2.2 | Labeled Vernier caliper showing all four measurement modes (outside, inside, depth rod, step face) plus magnified $0.02\ \text{mm}$ metric Vernier reading ($28.68\ \text{mm}$). |
| 3 | `mt-03-micrometer-anatomy-and-reading.webp` | Section 3.1 | Labeled outside micrometer screw gauge (anvil, spindle, lock nut, sleeve, thimble, ratchet stop, insulated C-frame) plus magnified $11.82\ \text{mm}$ metric reading. |
| 4 | `mt-04-sine-bar-and-gauge-block-stack.webp` | Section 4.3 | Sine bar right-triangle geometry on a surface plate ($L$ as hypotenuse, gauge-block stack $h = L\sin\theta$) paired with angular sensitivity curve showing the $45^\circ$ limit. |
| 5 | `mt-05-limit-gauges-and-taylors-principle.webp` | Section 5.2 | Double-ended GO/NOT-GO plug gauge illustrating Taylor's principle (full-form GO at MMC vs. short NOT-GO at LMC) plus unilateral tolerance and wear-allowance chart for a $25.000^{+0.050}_{-0.000}\ \text{mm}$ hole. |
| 6 | `mt-06-surface-texture-and-optical-flat.webp` | Section 6.2 | Surface profile separating roughness ($R_a$, $R_q$) from waviness, paired with optical-flat interference fringes comparing a flat plane against convex/concave curvature ($\Delta h = N\lambda/2$). |
| 7 | `mt-07-metrology-instrument-resolution-hierarchy.webp` | Section 7 | Logarithmic resolution hierarchy comparing shop instruments from steel rules ($500\ \mu\text{m}$) down to optical flats ($0.05\ \mu\text{m}$). |
