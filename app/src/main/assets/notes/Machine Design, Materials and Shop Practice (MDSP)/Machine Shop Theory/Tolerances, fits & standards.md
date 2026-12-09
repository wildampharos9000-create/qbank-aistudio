---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Shop Theory
semester: 3rd Year - 1st Semester
topic: "Tolerances, fits & standards"
subtopic:
  - "Interchangeability, Limits, Tolerance, and Allowance"
  - "Classification of Fits and Thermal Shrink Assemblies"
  - "Hole-Basis and Shaft-Basis Systems"
  - "ISO 286 System of Limits and Fits"
  - "ANSI/ASME B4.1 Fits, Thread Classes, and Preferred Numbers"
  - "Tolerance Stack-Up and Manufacturing Economics"
  - "Shop-Floor Geometric Dimensioning and Tolerancing (GD&T)"
concepts:
  - nominal size, basic size, actual size, limits of size and deviations
  - unilateral and bilateral tolerance, tolerance vs. allowance
  - maximum material condition (MMC) and least material condition (LMC)
  - clearance, transition and interference fits and fit-spread check
  - shrink-fit thermal expansion assembly and differential clearance change
  - hole-basis system (H) vs. shaft-basis system (h)
  - ISO 286 standard tolerance unit i, IT grades and fundamental deviation letters
  - ANSI/ASME B4.1 fit classes (RC, LC, LT, LN, FN)
  - Unified (1A/1B, 2A/2B, 3A/3B) and ISO Metric (6g/6H) screw thread tolerance classes
  - Renard preferred numbers (R5, R10, R20, R40)
  - worst-case and root-sum-square (RSS) tolerance stack-up and cost-tolerance curve
  - GD&T feature control frame, datums, Rule #1, runout and MMC bonus tolerance
sources:
  - "Krar, Gill & Smid, Technology of Machine Tools, 8th ed., Sec. 3 (Measurement and Layout) & Sec. 5 (Tolerances and Fits)"
  - "Oberg et al., Machinery's Handbook, 31st ed. (Allowances and Tolerances for Fits, ISO 286, ANSI B4.1, Threads, Preferred Numbers)"
  - "Jain, Engineering Metrology, 20th ed., Ch. 3 (Limits, Fits and Tolerances)"
  - "Galyer & Shotbolt, Metrology for Engineers, 5th ed., Ch. 5 (Limits and Fits)"
  - "Chapman, Workshop Technology, Part 2 (Interchangeability, Limits and Fits)"
  - "ISO 286-1 (Geometrical Product Specifications: Code System for Tolerances on Linear Sizes) and ISO 3 (Preferred Numbers)"
  - "ASME B4.1 (Preferred Limits and Fits for Cylindrical Parts), ASME B1.1 (Unified Screw Threads), and ASME Y14.5 (Dimensioning and Tolerancing)"
  - "Machine Design with Machine Shop Practice References, Screw Fastenings & Thread Classes (pp. 57-58)"
status: unread
board-subject: MD
tags:
  - machine-shop-theory
  - tolerances
  - fits-and-standards
  - reading-pack
needs:
  - "[[Measuring tools & metrology]]"
---

# Tolerances, fits and standards

> [!abstract] Overview
> - **Section 1** establishes interchangeable manufacture and fixes the core vocabulary: nominal size, basic size (zero line), actual size, upper and lower limits, signed deviations, unilateral and bilateral tolerance, maximum and least material conditions (MMC/LMC), and allowance (Worked Example 1).
> - **Section 2** classifies clearance, transition, and interference fits, develops the four fit-extreme formulas with the fit-spread check, and solves thermal shrink-fit assembly temperatures (Worked Examples 2 and 3).
> - **Section 3** compares the hole-basis system (`H`) and shaft-basis system (`h`) through machine-shop tooling economics.
> - **Section 4** develops the ISO 286 code system from first principles, including the standard tolerance unit $i$, IT grade multipliers, fundamental deviation letters, preferred hole-basis fits, and machining process capabilities (Worked Example 4).
> - **Section 5** covers ANSI/ASME B4.1 inch fit classes (`RC`, `LC`, `LT`, `LN`, `FN`), Unified (`1A/1B`, `2A/2B`, `3A/3B`) and ISO metric (`6g/6H`) screw thread tolerance classes, and Renard preferred numbers (`R5`, `R10`, `R20`, `R40`) (Worked Example 5).
> - **Section 6** contrasts worst-case arithmetic and root-sum-square (RSS) linear tolerance stack-up alongside selective assembly and the cost-tolerance curve (Worked Example 6).
> - **Section 7** introduces shop-floor geometric dimensioning and tolerancing (GD&T): Rule #1 (envelope principle), feature control frames, the 14 ASME Y14.5 characteristic symbols, dial-indicator runout inspection, and MMC bonus tolerance (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Krar, Gill & Smid, *Technology of Machine Tools* (8th ed., Sections 3 and 5), cited as *(Krar Sec. n)*; Oberg et al., *Machinery's Handbook* (31st ed.), cited as *(Machinery's Handbook)*; Jain, *Engineering Metrology* (20th ed., Chapter 3), cited as *(Jain Ch. 3)*; Galyer & Shotbolt, *Metrology for Engineers* (5th ed., Chapter 5), cited as *(Galyer & Shotbolt Ch. 5)*; Chapman, *Workshop Technology* (Part 2), cited as *(Chapman Pt. 2)*; ISO 286-1, ISO 3, ASME B4.1, ASME B1.1, and ASME Y14.5; and *Machine Design with Machine Shop Practice References* (pp. 57 to 58), cited as *(MDSP Ref. p. n)*.

**How to read this pack.** Sections 1, 3, 5, and 7 establish standard terminology, fit classes, thread designations, and GD&T rules tested heavily as conceptual items. Sections 2, 4, and 6 carry the main calculation methods: fit extremes, thermal shrink-fit temperature, ISO 286 standard tolerance unit $i$, Renard step ratios, and linear stack-up. Work every example with a calculator before opening the answer block.

**Assumed background.** This pack builds directly on [[Measuring tools & metrology]], specifically instrument resolution, differential thermal expansion at $20\ {}^{\circ}\text{C}$, limit gauges, Taylor's principle, and surface roughness ($R_a$). It supplies the shop-floor foundation for [[Tolerances and Manufacturing Allowances]] in Machine Design 1, [[Specialized CAD & GD&T]] in Computer-Aided Drafting, and [[Machine tools & operations]] in Machine Shop Theory.

## 1. Interchangeability, limits, tolerance, and allowance

Consider a centrifugal pump shaft turning inside a bronze sleeve bearing pressed into a cast-iron housing. On the shop floor, the machinist turns the shaft on a lathe and bores the bearing housing on a vertical mill. Because tool wear, spindle deflection, thermal drift, and material springback vary slightly from one cut to the next, **no machine tool can produce an exact dimension repeatedly**. If a drawing simply called for a $40\ \text{mm}$ shaft and a $40\ \text{mm}$ bore with no stated limits, one shaft might finish at $40.01\ \text{mm}$ and seize inside a $39.99\ \text{mm}$ bore, while another might finish at $39.95\ \text{mm}$ and rattle under load. *(Jain Ch. 3; Chapman Pt. 2)*

To build machines in quantity without hand-filing every mating pair, engineers specify an allowable size window for every feature. This practice enables **interchangeability**: any finished shaft pulled randomly from a bin will assemble cleanly with any finished housing pulled from another bin and meet service requirements without rework. *(Krar Sec. 5; Jain Ch. 3)*

### 1.1 Core vocabulary of limits and deviations

Every limit-and-fit calculation uses the same seven terms. Keep their definitions sharp because board exams frequently swap them in multiple-choice stems.

> [!info] Nominal size
> **Nominal size** is the convenient name or rounded designation used for general identification of a part or stock item, such as a "2-inch pipe" or a "$40\ \text{mm}$ shaft." It does not necessarily equal the exact finished dimension.
>
> Example: a nominal $1/2\ \text{in}$ Schedule 40 steel pipe has an actual outside diameter of $0.840\ \text{in}$, not $0.500\ \text{in}$.
>
> *(Machinery's Handbook; Jain Ch. 3)*

> [!info] Basic size (zero line)
> **Basic size** ($B$ or $D$) is the exact theoretical size from which the limits of variation are derived by applying upper and lower deviations. On a limit-and-fit diagram, the basic size is drawn as a horizontal reference called the **zero line**.
>
> Example: for a hole specified as $\varnothing 40.000^{+0.025}_{-0.000}\ \text{mm}$, the basic size is exactly $40.000\ \text{mm}$.
>
> *(ISO 286-1; Jain Ch. 3)*

> [!info] Actual size
> **Actual size** is the measured dimension of a finished part taken with a calibrated instrument at the ISO 1 reference temperature of $20\ {}^{\circ}\text{C}$ (see [[Measuring tools & metrology]]).
>
> *(ISO 286-1; Galyer & Shotbolt Ch. 5)*

> [!info] Limits of size
> **Limits of size** are the two extreme permissible sizes between which the actual size of a feature must lie. The larger value is the **upper (maximum) limit** ($H_{\max}$ for a hole, $S_{\max}$ for a shaft), and the smaller value is the **lower (minimum) limit** ($H_{\min}$ for a hole, $S_{\min}$ for a shaft).
>
> *(Jain Ch. 3; Krar Sec. 5)*

> [!info] Deviation and fundamental deviation
> **Deviation** is the algebraic difference between a size (maximum, minimum, or actual) and the corresponding basic size. Deviations always carry a **plus or minus sign** (or zero).
> - **Upper deviation:** $ES = H_{\max} - B$ (hole), $es = S_{\max} - B$ (shaft).
> - **Lower deviation:** $EI = H_{\min} - B$ (hole), $ei = S_{\min} - B$ (shaft).
> - **Fundamental deviation:** whichever of the two deviations (upper or lower) lies **closest to the zero line**; it sets the position of the tolerance zone relative to the basic size.
>
> *(ISO 286-1; Jain Ch. 3)*

Capital letters (`ES`, `EI`) come from the French *Écart Supérieur* and *Écart Inférieur* and always denote **holes** (internal features). Lowercase letters (`es`, `ei`) always denote **shafts** (external features). *(ISO 286-1)*

> [!info] Tolerance
> **Tolerance** ($T$) is the total permissible variation in size of a **single part**, equal to the difference between its upper limit and lower limit (or equivalently, upper deviation minus lower deviation).
>
> Formula: $T_H = H_{\max} - H_{\min} = ES - EI$ and $T_S = S_{\max} - S_{\min} = es - ei$
>
> Units: $\text{mm}$, $\mu\text{m}$, or $\text{in}$
>
> **Tolerance is an absolute magnitude with no sign** (always positive).
>
> *(Jain Ch. 3; Machinery's Handbook)*

> [!info] Maximum material condition (MMC) and least material condition (LMC)
> **Maximum Material Condition (MMC)** is the size limit at which a feature contains the **greatest amount of material** permitted by its tolerance.
> - For an external feature (shaft): $\text{MMC} = S_{\max}$ (largest shaft).
> - For an internal feature (hole): $\text{MMC} = H_{\min}$ (smallest hole, since less material was removed).
>
> **Least Material Condition (LMC)** is the size limit at which a feature contains the **least amount of material** ($S_{\min}$ for a shaft; $H_{\max}$ for a hole).
>
> *(ASME Y14.5; Jain Ch. 3)*

> [!info] Allowance
> **Allowance** is the **intentional** difference between the maximum material limits (MMC) of two mating parts. It represents the **tightest permissible fit** (minimum clearance in a clearance fit, or maximum interference in an interference fit).
>
> Formula: $\text{Allowance} = H_{\min} - S_{\max}$
>
> A positive allowance indicates minimum clearance; a negative allowance indicates maximum interference.
>
> *(Machinery's Handbook; Jain Ch. 3)*

![[tf-01-limits-deviations-and-allowance.webp|480]]
*Limits, signed deviations ($ES, EI, es, ei$), tolerance zones ($T_H, T_S$), MMC/LMC, and allowance relative to the zero line (basic size $40.000\ \text{mm}$), paired with unilateral and bilateral tolerance formats of equal width $25\ \mu\text{m}$. (ISO 286-1; Jain Ch. 3).*

> [!tip] Quick fact
> - **Tolerance vs. allowance** is the most tested distinction in this topic: **tolerance** is the permissible variation on **one part** (always positive, unsigned), whereas **allowance** is the intentional difference between **two mating parts** at MMC ($\text{Allowance} = H_{\min} - S_{\max}$, signed).
> - For a **hole**, $\text{MMC} = H_{\min}$ (smallest hole). For a **shaft**, $\text{MMC} = S_{\max}$ (largest shaft). As established in [[Measuring tools & metrology]], the GO limit gauge always checks MMC.
> *(Jain Ch. 3; Machinery's Handbook)*

### 1.2 Unilateral vs. bilateral tolerances and selective assembly

Designers express size limits on a drawing in three formats:
1. **Unilateral tolerance:** variation is permitted in **one direction only** from the basic size, so one deviation is zero (e.g., $40.000^{+0.025}_{-0.000}\ \text{mm}$ or $40.000^{+0.000}_{-0.025}\ \text{mm}$). Unilateral tolerancing is preferred for interchangeable fits because a shop can widen or tighten the tolerance on a part **without shifting its MMC limit**, which preserves the mating allowance and avoids scrapping existing GO gauges. *(Jain Ch. 3; Chapman Pt. 2)*
2. **Bilateral tolerance:** variation is permitted in **both directions** from the basic size, either equally ($40.000 \pm 0.0125\ \text{mm}$) or unequally ($40.000^{+0.007}_{-0.018}\ \text{mm}$). Bilateral tolerances are common for non-mating lengths, hole center distances, and cast or forged dimensions where nominal centering matters. *(Krar Sec. 5; Jain Ch. 3)*
3. **Limit dimensioning:** both extreme sizes are printed directly ($40.025 / 40.000\ \text{mm}$) to eliminate shop-floor arithmetic errors. *(Krar Sec. 5)*

When a mechanism requires an assembly clearance tighter than a production machine can economically hold (for example, $5\ \mu\text{m}$ clearance on a diesel fuel-injector plunger or rolling-element bearing race), shops use **selective assembly** instead of full interchangeability. Parts are machined to a wider, lower-cost tolerance, inspected, sorted into graded size bins (e.g., Grade A small, Grade B medium, Grade C large), and mated bin-for-bin (small shafts with small holes, large shafts with large holes). Selective assembly achieves precision fits at moderate machining cost, at the trade-off of losing field interchangeability across bins. *(Jain Ch. 3; Galyer & Shotbolt Ch. 5)*

> [!example] Worked Example 1. Limits, Deviations, Tolerance, and Allowance
> A mating hole and shaft have a basic size of $40.000\ \text{mm}$. The hole is specified unilaterally as $40.000^{+0.025}_{-0.000}\ \text{mm}$, and the shaft is specified bilaterally as $39.960 \pm 0.012\ \text{mm}$. Determine: (a) the upper and lower limits of both parts, (b) the upper and lower deviations relative to the $40.000\ \text{mm}$ basic size, (c) the tolerance of each part, and (d) the allowance of the assembly.
>
> **Basis:** Basic size $B = 40.000\ \text{mm}$; deviations referenced to $B$; allowance defined at MMC ($H_{\min} - S_{\max}$).
>
> **Step 1. Upper and lower limits of hole and shaft**
> $$H_{\max} = 40.000\ \text{mm} + 0.025\ \text{mm} = 40.025\ \text{mm}$$
> $$H_{\min} = 40.000\ \text{mm} - 0.000\ \text{mm} = 40.000\ \text{mm}$$
> $$S_{\max} = 39.960\ \text{mm} + 0.012\ \text{mm} = 39.972\ \text{mm}$$
> $$S_{\min} = 39.960\ \text{mm} - 0.012\ \text{mm} = 39.948\ \text{mm}$$
>
> **Step 2. Signed deviations relative to the basic size ($B = 40.000\ \text{mm}$)**
> $$ES = H_{\max} - B = 40.025\ \text{mm} - 40.000\ \text{mm} = +0.025\ \text{mm}$$
> $$EI = H_{\min} - B = 40.000\ \text{mm} - 40.000\ \text{mm} = 0.000\ \text{mm}$$
> $$es = S_{\max} - B = 39.972\ \text{mm} - 40.000\ \text{mm} = -0.028\ \text{mm}$$
> $$ei = S_{\min} - B = 39.948\ \text{mm} - 40.000\ \text{mm} = -0.052\ \text{mm}$$
>
> **Step 3. Part tolerances (unsigned)**
> $$T_H = H_{\max} - H_{\min} = 40.025\ \text{mm} - 40.000\ \text{mm} = 0.025\ \text{mm} \ (25\ \mu\text{m})$$
> $$T_S = S_{\max} - S_{\min} = 39.972\ \text{mm} - 39.948\ \text{mm} = 0.024\ \text{mm} \ (24\ \mu\text{m})$$
>
> **Step 4. Assembly allowance (tightest fit at MMC)**
> $$\text{Allowance} = H_{\min} - S_{\max} = 40.000\ \text{mm} - 39.972\ \text{mm} = +0.028\ \text{mm} \ (+28\ \mu\text{m})$$
>
> > [!success] Answer
> > (a) Hole: $40.000\ \text{mm}$ to $40.025\ \text{mm}$; Shaft: $39.948\ \text{mm}$ to $39.972\ \text{mm}$.
> > (b) Hole deviations: $ES = +0.025\ \text{mm}$, $EI = 0.000\ \text{mm}$; Shaft deviations: $es = -0.028\ \text{mm}$, $ei = -0.052\ \text{mm}$.
> > (c) $T_H = 0.025\ \text{mm}$; $T_S = 0.024\ \text{mm}$.
> > (d) $\text{Allowance} = +0.028\ \text{mm}$ (minimum clearance).

## 2. Classification of fits and thermal shrink assemblies

A **fit** is the degree of tightness or looseness resulting from the dimensional relationship between two mating parts before assembly. Depending on where the shaft tolerance zone sits relative to the hole tolerance zone, every cylindrical assembly falls into one of three classes. *(ISO 286-1; Jain Ch. 3)*

### 2.1 The three classes of fit and governing formulas

| Fit Class | Tolerance Zone Position | Physical Behavior at Assembly | Typical Machine Applications |
|---|---|---|---|
| **Clearance fit** | Hole zone lies completely **above** shaft zone ($H_{\min} \ge S_{\max}$) | Shaft is always smaller than hole; free relative motion or sliding | Journal bearings, pistons in cylinders, sliding gears, shafts in bushings |
| **Transition fit** | Hole and shaft zones **overlap** ($H_{\max} > S_{\min}$ and $S_{\max} > H_{\min}$) | Random pair may give slight clearance or slight interference; hand push or light mallet tap | Dowel pins, locating spigots, coupling hubs, precision gear mounts |
| **Interference fit** | Shaft zone lies completely **above** hole zone ($S_{\min} > H_{\max}$) | Shaft is always larger than hole; requires hydraulic press or thermal expansion to assemble | Press-fit gears, shrink-fitted cylinder liners, railway wheels on axles, bearing rings |

*(ISO 286-1; Jain Ch. 3; Krar Sec. 5)*

> [!info] Clearance and interference formulas
> For any hole ($H_{\min}$ to $H_{\max}$) mating with a shaft ($S_{\min}$ to $S_{\max}$):
> - **Maximum clearance:** $C_{\max} = H_{\max} - S_{\min}$ (largest hole minus smallest shaft)
> - **Minimum clearance:** $C_{\min} = H_{\min} - S_{\max}$ (smallest hole minus largest shaft; equals allowance in a clearance fit)
> - **Maximum interference:** $I_{\max} = S_{\max} - H_{\min}$ (largest shaft minus smallest hole; equals negative allowance)
> - **Minimum interference:** $I_{\min} = S_{\min} - H_{\max}$ (smallest shaft minus largest hole)
>
> *(Jain Ch. 3; Galyer & Shotbolt Ch. 5)*

Notice the sign relationship: **interference is simply negative clearance** ($I = -C$). In a **transition fit**, $C_{\max} > 0$ and $I_{\max} > 0$; there is no positive minimum clearance and no positive minimum interference because zero clearance lies inside the overlap.

**Universal Fit-Spread Verification Check:**
Across all three fit classes, the total span of possible assembly fits always equals the sum of the two part tolerances ($T_H + T_S$):
- **Clearance fit:** $C_{\max} - C_{\min} = T_H + T_S$
- **Interference fit:** $I_{\max} - I_{\min} = T_H + T_S$
- **Transition fit:** $C_{\max} + I_{\max} = T_H + T_S$

Checking this identity takes five seconds on a calculator and catches any arithmetic slip or swapped limit immediately. *(Galyer & Shotbolt Ch. 5)*

![[tf-02-clearance-transition-interference-fits.webp|480]]
*Tolerance zones drawn to micron scale for a $50\ \text{mm}$ basic size across three standard ISO 286 fits: clearance (`50 H7/f7`), transition (`50 H7/k6`), and interference (`50 H7/s6`), showing $C_{\max}$, $C_{\min}$, $I_{\max}$, and $I_{\min}$. (ISO 286-1; Jain Ch. 3).*

> [!tip] Quick fact
> - A **transition fit** is **not** a manufacturing defect; it is intentionally specified for accurate radial centering where parts must still be disassembled with a light press or mallet without galling.
> - **Interference fit** is also called a **force fit** (assembled cold under a hydraulic press) or a **shrink fit** (assembled by heating the outer hub or chilling the inner shaft with liquid nitrogen or dry ice).
> *(Jain Ch. 3; Krar Sec. 5)*

> [!example] Worked Example 2. Classification and Fit Extremes for Three $50\ \text{mm}$ Assemblies
> Classify each $50.000\ \text{mm}$ hole-shaft assembly below, compute its two governing fit extremes, and verify each result with the fit-spread check. All assemblies share the same `50 H7` hole ($50.000\ \text{mm}$ to $50.025\ \text{mm}$, $T_H = 0.025\ \text{mm}$):
> (a) `50 H7/f7`: shaft $49.950\ \text{mm}$ to $49.975\ \text{mm}$.
> (b) `50 H7/k6`: shaft $50.002\ \text{mm}$ to $50.018\ \text{mm}$.
> (c) `50 H7/s6`: shaft $50.043\ \text{mm}$ to $50.059\ \text{mm}$.
>
> **Basis:** Standard limit definitions; clearance positive when $H > S$, interference positive when $S > H$.
>
> **Step 1. Assembly (a): `50 H7/f7`**
> Compare $H_{\min} = 50.000\ \text{mm}$ against $S_{\max} = 49.975\ \text{mm}$. Since $H_{\min} > S_{\max}$, this is a **clearance fit**.
> $$T_S = 49.975\ \text{mm} - 49.950\ \text{mm} = 0.025\ \text{mm}$$
> $$C_{\max} = H_{\max} - S_{\min} = 50.025\ \text{mm} - 49.950\ \text{mm} = 0.075\ \text{mm}$$
> $$C_{\min} = H_{\min} - S_{\max} = 50.000\ \text{mm} - 49.975\ \text{mm} = 0.025\ \text{mm}$$
> Check: $C_{\max} - C_{\min} = 0.075 - 0.025 = 0.050\ \text{mm} = T_H + T_S = 0.025 + 0.025\ \text{mm}$.
>
> **Step 2. Assembly (b): `50 H7/k6`**
> Here $S_{\min} = 50.002\ \text{mm} < H_{\max} = 50.025\ \text{mm}$ and $S_{\max} = 50.018\ \text{mm} > H_{\min} = 50.000\ \text{mm}$. The zones overlap, so this is a **transition fit**.
> $$T_S = 50.018\ \text{mm} - 50.002\ \text{mm} = 0.016\ \text{mm}$$
> $$C_{\max} = H_{\max} - S_{\min} = 50.025\ \text{mm} - 50.002\ \text{mm} = 0.023\ \text{mm}$$
> $$I_{\max} = S_{\max} - H_{\min} = 50.018\ \text{mm} - 50.000\ \text{mm} = 0.018\ \text{mm}$$
> Check: $C_{\max} + I_{\max} = 0.023 + 0.018 = 0.041\ \text{mm} = T_H + T_S = 0.025 + 0.016\ \text{mm}$.
>
> **Step 3. Assembly (c): `50 H7/s6`**
> Compare $S_{\min} = 50.043\ \text{mm}$ against $H_{\max} = 50.025\ \text{mm}$. Since $S_{\min} > H_{\max}$, this is an **interference fit**.
> $$T_S = 50.059\ \text{mm} - 50.043\ \text{mm} = 0.016\ \text{mm}$$
> $$I_{\max} = S_{\max} - H_{\min} = 50.059\ \text{mm} - 50.000\ \text{mm} = 0.059\ \text{mm}$$
> $$I_{\min} = S_{\min} - H_{\max} = 50.043\ \text{mm} - 50.025\ \text{mm} = 0.018\ \text{mm}$$
> Check: $I_{\max} - I_{\min} = 0.059 - 0.018 = 0.041\ \text{mm} = T_H + T_S = 0.025 + 0.016\ \text{mm}$.
>
> > [!success] Answer
> > (a) **Clearance fit:** $C_{\max} = 0.075\ \text{mm}$, $C_{\min} = 0.025\ \text{mm}$.
> > (b) **Transition fit:** $C_{\max} = 0.023\ \text{mm}$, $I_{\max} = 0.018\ \text{mm}$.
> > (c) **Interference fit:** $I_{\max} = 0.059\ \text{mm}$, $I_{\min} = 0.018\ \text{mm}$.

### 2.2 Thermal expansion in shrink-fit assembly and service

Pressing a heavy interference fit cold can score the bore surface and require huge hydraulic presses. Instead, shops heat the outer hub (gear, flywheel, or coupling) in an induction heater or oil bath so its bore expands by $\Delta d = \alpha d \Delta T$ until it drops freely onto the room-temperature shaft. When the hub cools back to ambient temperature, it contracts tightly around the shaft and generates radial contact pressure. (The resulting hoop and radial stresses are developed via Lamé's equations in Machine Design 1; see [[Tolerances and Manufacturing Allowances]].) *(Machinery's Handbook; Krar Sec. 5)*

To guarantee clean drop-on assembly even for the worst-case tight pair ($I_{\max}$), the required diametral expansion must overcome both $I_{\max}$ and a small shop **assembly clearance** $c_{\text{assy}}$ (typically $0.02\ \text{mm}$ to $0.05\ \text{mm}$ so the hub does not seize halfway down the shaft):

$$\Delta d_{\text{req}} = I_{\max} + c_{\text{assy}} = \alpha_{\text{hub}}\,d\,\Delta T \implies \Delta T = \frac{I_{\max} + c_{\text{assy}}}{\alpha_{\text{hub}}\,d}$$

When two mating parts made of **different metals** operate above or below the $20\ {}^{\circ}\text{C}$ assembly temperature (for example, a steel bearing outer race pressed into an aluminum gearbox housing), their clearance changes by the differential thermal expansion formula introduced in [[Measuring tools & metrology]]:

$$\Delta C = (\alpha_{\text{hole}} - \alpha_{\text{shaft}})\,d\,\Delta T$$

Because aluminum ($\alpha \approx 23 \times 10^{-6}\ /{}^{\circ}\text{C}$) expands nearly twice as fast as steel ($\alpha \approx 11.7 \times 10^{-6}\ /{}^{\circ}\text{C}$), warming an aluminum housing around a steel bearing **increases clearance** (or reduces interference) and can loosen a press fit in service unless accounted for during fit selection. *(Machinery's Handbook; MDSP Ref. p. 1)*

> [!example] Worked Example 3. Shrink-Fit Heating Temperature for a Steel Gear Hub
> A steel gear hub ($\alpha = 11.7 \times 10^{-6}\ /{}^{\circ}\text{C}$) is to be shrink-fitted onto a $50\ \text{mm}$ steel shaft using the `50 H7/s6` interference fit from Worked Example 2 ($I_{\max} = 0.059\ \text{mm}$). Shop ambient temperature is $20\ {}^{\circ}\text{C}$, and the hub bore must clear the shaft by $0.040\ \text{mm}$ at the moment of assembly. Find the minimum required temperature of the heated hub.
>
> **Basis:** Uniform linear thermal expansion $\Delta d = \alpha d \Delta T$ using basic diameter $d = 50.0\ \text{mm}$; shaft remains at $T_0 = 20\ {}^{\circ}\text{C}$.
>
> **Step 1. Required diametral expansion of the hub bore**
> $$\Delta d_{\text{req}} = I_{\max} + c_{\text{assy}} = 0.059\ \text{mm} + 0.040\ \text{mm} = 0.099\ \text{mm}$$
>
> **Step 2. Required temperature rise $\Delta T$**
> $$\Delta T = \frac{\Delta d_{\text{req}}}{\alpha\,d} = \frac{0.099\ \text{mm}}{(11.7 \times 10^{-6}\ /{}^{\circ}\text{C})(50.0\ \text{mm})} = 169.23\ {}^{\circ}\text{C}$$
>
> **Step 3. Minimum hub temperature**
> $$T_{\text{hub}} = T_0 + \Delta T = 20.0\ {}^{\circ}\text{C} + 169.23\ {}^{\circ}\text{C} = 189.23\ {}^{\circ}\text{C} \approx 190\ {}^{\circ}\text{C}$$
>
> *(Note: $190\ {}^{\circ}\text{C}$ stays safely below the tempering threshold of most hardened gear steels, typically $200\ {}^{\circ}\text{C}$ to $250\ {}^{\circ}\text{C}$.)*
>
> > [!success] Answer
> > Minimum hub heating temperature: **$189.2\ {}^{\circ}\text{C}$** (shop target $\approx 190\ {}^{\circ}\text{C}$).

## 3. Hole-basis and shaft-basis systems

To obtain a range of fits (loose running, sliding, transition, press) on a $50\ \text{mm}$ nominal diameter, a shop must hold one mating member at a standard reference size and vary the other. That choice defines the two basis systems. *(ISO 286-1; Jain Ch. 3)*

> [!info] Hole-basis system
> In the **hole-basis system**, the size of the hole is kept constant with its **lower deviation equal to zero** ($EI = 0$, ISO letter `H`, so $H_{\min} = B$), and the required fit is obtained by varying the upper and lower limits of the mating shaft.
>
> *(ISO 286-1; Chapman Pt. 2)*

> [!info] Shaft-basis system
> In the **shaft-basis system**, the size of the shaft is kept constant with its **upper deviation equal to zero** ($es = 0$, ISO letter `h`, so $S_{\max} = B$), and the required fit is obtained by varying the upper and lower limits of the mating hole.
>
> *(ISO 286-1; Chapman Pt. 2)*

**Why the hole-basis system dominates machine shops:**
Machining an internal hole to a tight tolerance relies on **fixed-size cutting tools**: twist drills, standard machine reamers, broaches, and fixed-size GO/NOT-GO plug gauges. Changing the hole size for every fit class would force a shop to stock dozens of expensive non-standard reamers and plug gauges for every single nominal diameter. Machining an external shaft, by contrast, is done on a lathe or cylindrical grinder where the operator simply dials the cross-slide infeed to any target diameter within microns using the same single-point tool or grinding wheel. Keeping all holes at basic size `H` minimizes tooling inventory and inspection gauge cost. *(Krar Sec. 5; Jain Ch. 3; Chapman Pt. 2)*

**When the shaft-basis system is preferred:**
The shaft-basis system (`h`) makes economic sense when **commercial cold-drawn (bright) steel bar stock** is used directly as a line shaft without turning its outer diameter, and multiple components (pulleys, collars, bearings, couplings) needing different fits are mounted along the same uniform shaft. It is also used for standard bought-out dowel pins and piston pins whose outer diameters are already ground to an `h` tolerance. *(Jain Ch. 3; Galyer & Shotbolt Ch. 5)*

![[tf-03-hole-basis-vs-shaft-basis.webp|480]]
*Comparison of the hole-basis system (constant `H7` hole with $EI = 0$, varying shafts `f7` to `s6`) and the shaft-basis system (constant `h6` shaft with $es = 0$, varying holes `F8` to `S7`) at $50\ \text{mm}$ basic size. (ISO 286-1; Jain Ch. 3).*

> [!tip] Quick fact
> - **Hole-basis system** (`H` hole, $EI = 0$) is the universal shop standard because standard **drills, reamers, and broaches** produce fixed hole sizes while shafts are easily turned or ground to any size.
> - **Shaft-basis system** (`h` shaft, $es = 0$) is used for **cold-drawn commercial shafting** carrying multiple hubs with different fits on one shaft diameter.
> *(Jain Ch. 3; Chapman Pt. 2)*

## 4. ISO 286 system of limits and fits

The **ISO 286** metric system encodes the complete limit specification of a mating pair in a compact alphanumeric callout, such as $\varnothing 50\ \text{H7/g6}$:
- **$50$**: basic size in millimeters ($50.000\ \text{mm}$).
- **`H`** (uppercase letter): **hole fundamental deviation** (fixes the position of the hole tolerance zone relative to the zero line; `H` means $EI = 0$).
- **`7`** (first number): **hole IT grade** (fixes the width of the hole tolerance zone).
- **`g`** (lowercase letter): **shaft fundamental deviation** (fixes the position of the shaft tolerance zone; `g` sits slightly below the zero line for a close running fit).
- **`6`** (second number): **shaft IT grade** (fixes the width of the shaft tolerance zone).

Notice that in typical hole-basis fits (`H7/g6`, `H7/k6`, `H7/p6`), **the shaft is specified one IT grade tighter than the hole** (grade 6 vs. grade 7). External cylindrical grinding or finish turning achieves a tighter tolerance more cheaply than internal boring or reaming of the same diameter. *(ISO 286-1; Machinery's Handbook)*

### 4.1 Standard tolerance unit $i$ and IT grades

Why does an IT7 tolerance widen from $18\ \mu\text{m}$ on a $15\ \text{mm}$ shaft to $30\ \mu\text{m}$ on a $75\ \text{mm}$ shaft? Because manufacturing and measurement errors grow with part size: cutting forces, tool deflection, and chuck runout scale roughly with the **cube root of diameter** ($D^{1/3}$), while thermal and metrological uncertainties scale **linearly with diameter** ($D$). ISO 286 captures both physical effects in the **standard tolerance unit** $i$ (for basic sizes $1\ \text{mm} < D \le 500\ \text{mm}$):

$$i = 0.45\sqrt[3]{D} + 0.001\,D \qquad (\text{in }\mu\text{m}, \text{ with } D \text{ in mm})$$

To avoid computing a different tolerance for every single millimeter of diameter, ISO 286 groups diameters into standard **diameter steps** (such as $18\text{–}30\ \text{mm}$, $30\text{–}50\ \text{mm}$, $50\text{–}80\ \text{mm}$, $80\text{–}120\ \text{mm}$) and evaluates $D$ at the **geometric mean** of the step endpoints:

$$D = \sqrt{D_{\min}\,D_{\max}}$$

Each **International Tolerance (IT) grade** from **IT5 through IT16** is then a fixed geometric multiple of $i$ (rounded to standard ISO table values), progressing by a factor of $10$ every five grades (a Renard R5 geometric ratio of $10^{1/5} \approx 1.585$ per grade): *(ISO 286-1; Jain Ch. 3)*

| IT Grade | Formula (in $i$) | Width for $30\text{–}50\ \text{mm}$ ($\mu\text{m}$) | Typical Shop Application & Process Capability |
|---|---|---|---|
| **IT01, IT0, IT1–IT4** | Special sub-$i$ formulas | $0.6$ to $7$ | Slip gauges (gauge blocks), master reference gauges, lapping |
| **IT5** | $7\,i$ | $11$ | Precision cylindrical grinding, honing, high-speed precision bearings |
| **IT6** | $10\,i$ | $16$ | Fine grinding, precision reaming; standard **shaft** grade for fits |
| **IT7** | $16\,i$ | $25$ | Internal grinding, broaching, precision boring/reaming; standard **hole** grade |
| **IT8** | $25\,i$ | $39$ | Finish turning, turret lathe boring, standard reaming |
| **IT9** | $40\,i$ | $62$ | Semi-finish turning, milling, boring |
| **IT10** | $64\,i$ | $100$ | General milling, drilling, rough turning |
| **IT11** | $100\,i$ | $160$ | Rough machining, stamping, general clearance holes |
| **IT12–IT16** | $160\,i$ to $1000\,i$ | $250$ to $1600$ | Sheet-metal work, hot forging, sand casting, flame cutting |

*(ISO 286-1; Jain Ch. 3; Machinery's Handbook)*

### 4.2 Fundamental deviation letters and preferred ISO fits

ISO 286 uses **28 letter codes** (`a` to `zc` for shafts, `A` to `ZC` for holes) to position the tolerance zone relative to the zero line. The five letters **`I`, `L`, `O`, `Q`, and `W`** (and their lowercase counterparts) are **omitted** to prevent misreading them as digits (`1`, `0`) or symbols on shop blueprints. *(ISO 286-1; Jain Ch. 3)*

When paired with a basic hole `H`:
- **Shafts `a` through `h`:** upper deviation $es \le 0$ (entire shaft zone lies at or below zero line $\to$ **clearance fits**). `a` gives the largest clearance; `h` touches the zero line ($es = 0$).
- **Shafts `js` through `n`:** shaft zone straddles or overlaps the `H` hole zone $\to$ **transition fits** (`js` is symmetrically split $\pm \text{IT}/2$ about the zero line).
- **Shafts `p` through `zc`:** lower deviation $ei > 0$ and above the `H` upper limit $\to$ **interference fits** (`p` light press up to `zc` heavy shrink).

| Preferred ISO Hole-Basis Fit | Fit Class | Description & Typical Shop Use |
|---|---|---|
| **H11/c11** | Clearance | Loose running fit: wide commercial tolerances, agricultural/dirty machinery |
| **H9/d9** | Clearance | Free running fit: wide temperature variations, high running speeds, heavy journal bearings |
| **H8/f7** | Clearance | Close running fit: accurate machine-tool spindles, lubricated sliding bearings |
| **H7/g6** | Clearance | Sliding fit: spigot location, precision sliding gears, piston-cylinder guides |
| **H7/h6** | Clearance | Locational clearance fit: snug hand assembly, stationary parts freely assembled/disassembled |
| **H7/k6** | Transition | Locational transition fit: accurate centering with light mallet tap (couplings, pulleys) |
| **H7/n6** | Transition | Tighter transition fit: more frequent light interference for rigid alignment |
| **H7/p6** | Interference | Locational interference fit: light press fit for steel/cast-iron hubs requiring rigidity |
| **H7/s6** | Interference | Medium drive fit: permanent assembly of gears, collars, and sleeves on steel shafts |
| **H7/u6** | Interference | Force / heavy shrink fit: maximum torque transmission in steel hubs |

*(ISO 286-1; Machinery's Handbook)*

![[tf-04-iso286-fundamental-deviations-and-it-grades.webp|480]]
*(a) ISO 286 shaft fundamental deviation zones `a` to `zc` relative to the zero line (showing clearance, transition, and interference zones with an `H` hole), and (b) IT5 through IT12 tolerance widths for the $30\text{–}50\ \text{mm}$ diameter step paired with typical machining processes. (ISO 286-1; Jain Ch. 3).*

> [!tip] Quick fact
> - **18 standard IT grades** exist in ISO 286: `IT01`, `IT0`, and `IT1` through `IT16` (extended to `IT18` in newer editions for coarse blanks). Lower IT number = tighter tolerance and higher machining cost.
> - **Uppercase letter = hole** (`H7`); **lowercase letter = shaft** (`g6`). Letters `I, L, O, Q, W` are skipped to avoid blueprint confusion.
> - Remember the IT6/IT7/IT8 multipliers: **$10i$, $16i$, $25i$**.
> *(ISO 286-1; Jain Ch. 3)*

> [!example] Worked Example 4. Computing ISO 286 Standard Tolerance Unit $i$ and IT Grades
> A machine shaft and bore have a basic size of $50\ \text{mm}$, which falls in the ISO 286 diameter step **over $30\ \text{mm}$ up to and including $50\ \text{mm}$**. Calculate: (a) the geometric mean diameter $D$, (b) the standard tolerance unit $i$ in $\mu\text{m}$, and (c) the computed IT6, IT7, and IT8 tolerance widths and compare them with standard ISO 286 table values.
>
> **Basis:** ISO 286-1 formulas $D = \sqrt{D_{\min} D_{\max}}$, $i = 0.45\sqrt[3]{D} + 0.001\,D$, with $\text{IT6} = 10i$, $\text{IT7} = 16i$, $\text{IT8} = 25i$.
>
> **Step 1. Geometric mean diameter $D$ of the $30\text{–}50\ \text{mm}$ step**
> $$D = \sqrt{(30\ \text{mm})(50\ \text{mm})} = \sqrt{1500}\ \text{mm} = 38.7298\ \text{mm}$$
>
> **Step 2. Standard tolerance unit $i$**
> $$i = 0.45\sqrt[3]{38.7298} + 0.001(38.7298)$$
> $$i = 0.45(3.3834) + 0.0387 = 1.5225 + 0.0387 = 1.5612\ \mu\text{m}$$
>
> **Step 3. IT6, IT7, and IT8 tolerance widths**
> $$\text{IT6} = 10\,i = 10(1.5612\ \mu\text{m}) = 15.61\ \mu\text{m} \approx 16\ \mu\text{m} \ (0.016\ \text{mm})$$
> $$\text{IT7} = 16\,i = 16(1.5612\ \mu\text{m}) = 24.98\ \mu\text{m} \approx 25\ \mu\text{m} \ (0.025\ \text{mm})$$
> $$\text{IT8} = 25\,i = 25(1.5612\ \mu\text{m}) = 39.03\ \mu\text{m} \approx 39\ \mu\text{m} \ (0.039\ \text{mm})$$
>
> *(Comparison: ISO 286-1 publishes $16\ \mu\text{m}$, $25\ \mu\text{m}$, and $39\ \mu\text{m}$ for IT6, IT7, and IT8 in the $30\text{–}50\ \text{mm}$ step, which matches the rounded calculations.)*
>
> > [!success] Answer
> > (a) $D = 38.73\ \text{mm}$. (b) $i = 1.561\ \mu\text{m}$. (c) $\text{IT6} = 16\ \mu\text{m}$, $\text{IT7} = 25\ \mu\text{m}$, $\text{IT8} = 39\ \mu\text{m}$.

## 5. ANSI/ASME B4.1 fits, screw thread classes, and preferred numbers

Philippine mechanical engineering practice and board exams draw from both ISO metric standards and American inch standards. Three standards appear repeatedly in shop theory: **ANSI/ASME B4.1** cylindrical fits, **Unified and Metric screw thread tolerance classes**, and **Renard preferred numbers**. *(Machinery's Handbook; MDSP Ref. pp. 57-58)*

### 5.1 ANSI/ASME B4.1 standard inch fit classes

ASME B4.1 organizes inch-system cylindrical fits (based on the unilateral hole-basis system, where hole limits start at basic size) into five lettered categories ordered from loosest clearance to heaviest interference: *(ASME B4.1; Machinery's Handbook; Krar Sec. 5)*

| ANSI Class | Full Name | Fit Type | Sub-Classes & Typical Shop Application |
|---|---|---|---|
| **RC** | Running and Sliding Fits | Clearance | **RC1** (close sliding, accurate location with no perceptible play) to **RC9** (loose running for wide commercial tolerances). **RC4–RC6** cover most lubricated machine bearings. |
| **LC** | Locational Clearance Fits | Clearance | **LC1** to **LC11**: intended for stationary parts that must assemble and disassemble freely (brackets, covers, locating spigots). |
| **LT** | Locational Transition Fits | Transition | **LT1** to **LT6**: compromise between clearance and interference where accurate radial location is primary (dowel pins, gear hubs with keys). |
| **LN** | Locational Interference Fits | Interference | **LN1** to **LN3**: used where accuracy of location is of prime importance and parts require rigidity and alignment without transmitting heavy torque purely by friction. |
| **FN** | Force and Shrink Fits | Interference | **FN1** (light drive fit, thin sections), **FN2** (medium drive fit, ordinary steel parts), **FN3** (heavy drive fit, heavy steel sections), **FN4 & FN5** (force/shrink fits for high-stress steel assemblies). |

*(ASME B4.1; Machinery's Handbook)*

### 5.2 Screw thread tolerance classes (Unified UN and ISO Metric)

Fasteners and threaded bores require their own tolerance system because thread assembly depends on **pitch diameter**, flank angle, and lead error simultaneously (verified on the shop floor with GO/NOT-GO thread plug and thread ring gauges from [[Measuring tools & metrology]]). *(ASME B1.1; MDSP Ref. pp. 57-58)*

**Unified National Thread Series (ASME B1.1):**
A standard callout reads **`1/2 - 13 UNC - 2A - LH`**:
- **`1/2`**: nominal major diameter ($0.500\ \text{in}$).
- **`13`**: threads per inch (TPI), so pitch $P = 1/13\ \text{in}$.
- **`UNC`**: thread series (`UNC` = Unified National Coarse for general use; `UNF` = Unified National Fine for automotive/aircraft and vibration resistance; `UNEF` = Extra Fine for thin-walled tubes and aeronautical instruments; `8UN` = constant 8-TPI series for high-pressure pipe flanges and cylinder-head studs). *(MDSP Ref. p. 57)*
- **`2A`**: tolerance class and thread type (**`A` = external thread** such as a bolt; **`B` = internal thread** such as a nut or tapped hole).
- **`LH`**: left-hand thread (omitted for standard right-hand `RH` threads).

| Unified Thread Class | External / Internal | Allowance | Application & Shop Characteristics |
|---|---|---|---|
| **Class 1A / 1B** | 1A external / 1B internal | Largest positive allowance (on 1A) | Widest tolerances; quick, easy assembly even with dirty or slightly bruised threads |
| **Class 2A / 2B** | 2A external / 2B internal | Moderate positive allowance (on 2A) | Standard commercial production (most widely used); allowance accommodates zinc/cadmium plating and prevents galling |
| **Class 3A / 3B** | 3A external / 3B internal | **Zero allowance** | Closest fit and tightest tolerance; precision instruments, aerospace, high-stress socket head cap screws |

*(ASME B1.1; MDSP Ref. pp. 57-58; Machinery's Handbook)*

**ISO Metric Thread Series (ISO 965):**
A standard metric callout reads **`M20 x 2.5 - 6g`** (external) or **`M20 x 2.5 - 6H`** (internal), or **`M20 x 2.5 - 6H/6g`** for a mating pair:
- **`M20`**: ISO metric $60^{\circ}$ V-thread with $20\ \text{mm}$ nominal major diameter.
- **`x 2.5`**: thread pitch $P = 2.5\ \text{mm}$ (often omitted for the standard coarse pitch, printed explicitly for fine pitches like `M20 x 1.5`).
- **`6g / 6H`**: tolerance grade (`6` = medium commercial quality, analogous to Unified Class 2) plus tolerance position (**lowercase `g` or `h`** = external thread; **uppercase `H` or `G`** = internal thread). Position `g` provides a small clearance allowance (like `2A`), whereas `h` and `H` have zero fundamental deviation. *(ISO 965; MDSP Ref. p. 57)*

### 5.3 Preferred numbers (Renard series, ISO 3)

Why do standard electric motor ratings, drill diameters, bar stock sizes, and ISO IT grades follow values like $10, 16, 25, 40, 63, 100$ rather than $10, 20, 30, 40, 50$? If sizes were spaced arithmetically by $+10\ \text{mm}$, the jump from $10$ to $20\ \text{mm}$ would be a $100\%$ increase (too coarse), while the jump from $90$ to $100\ \text{mm}$ would be only $11\%$ (wastefully fine). French engineer Charles Renard solved this in 1877 by spacing standard sizes in a **geometric progression** so every consecutive step has the same **constant percentage increase**. *(ISO 3; Jain Ch. 3; Machinery's Handbook)*

> [!info] Preferred numbers (Renard series)
> **Preferred numbers** are standardized geometric progressions spanning each power of 10 (decade) in $n$ equal ratio steps, designated **`R5`**, **`R10`**, **`R20`**, and **`R40`**, with constant step ratio:
>
> Formula: $q = 10^{1/n}$
>
> | Series | Steps per Decade ($n$) | Exact Ratio $q = 10^{1/n}$ | Approx. Step Increase | Rounded Values ($10$ to $100$) |
> |---|---|---|---|---|
> | **R5** | $5$ | $10^{1/5} = 1.5849$ | $\approx 58\%$ | $10, 16, 25, 40, 63, 100$ |
> | **R10** | $10$ | $10^{1/10} = 1.2589$ | $\approx 26\%$ | $10, 12.5, 16, 20, 25, 31.5, 40, 50, 63, 80, 100$ |
> | **R20** | $20$ | $10^{1/20} = 1.1220$ | $\approx 12\%$ | $10, 11.2, 12.5, 14, 16, 18, 20, \dots, 100$ |
> | **R40** | $40$ | $10^{1/40} = 1.0593$ | $\approx 6\%$ | $40$ steps per decade |
>
> *(ISO 3; Machinery's Handbook)*

![[tf-05-ansi-fits-and-renard-series.webp|480]]
*(a) ANSI/ASME B4.1 standard inch fit classes (`RC`, `LC`, `LT`, `LN`, `FN`) mapped across the interference-to-clearance spectrum, and (b) ISO 3 Renard preferred number progressions (`R5` and `R10`) from $10$ to $100$. (ASME B4.1; ISO 3; Machinery's Handbook).*

> [!tip] Quick fact
> - **ANSI B4.1 codes:** `RC` = Running/Sliding (clearance); `LC` = Locational Clearance; `LT` = Locational Transition; `LN` = Locational Interference; `FN` = Force and Shrink (interference).
> - **Unified threads:** `A` = external (bolt), `B` = internal (nut). **Class 2A/2B** is the standard commercial fit; **Class 3A/3B** has **zero allowance**.
> - **Renard R5 series:** $10, 16, 25, 40, 63, 100$ (ratio $10^{1/5} \approx 1.585$). Notice that ISO IT6 through IT11 multipliers ($10i, 16i, 25i, 40i, 64i, 100i$) follow the R5 series!
> *(ASME B4.1; ASME B1.1; ISO 3)*

> [!example] Worked Example 5. Renard Series Sizing and Screw Thread Decoding
> (a) Compute the exact geometric step ratio and theoretical values of the **R5** preferred number series from $10\ \text{mm}$ to $100\ \text{mm}$, and compare them to the ISO 3 rounded values.
> (b) Decode the two fastener specifications **`3/4 - 10 UNC - 2A`** and **`M16 x 2 - 6H`**, stating nominal diameter, pitch, internal/external feature, and allowance status.
>
> **Basis:** ISO 3 formula $a_k = a_0 \cdot (10^{1/n})^k$; ASME B1.1 and ISO 965 thread designation conventions.
>
> **Step 1. R5 geometric ratio $q$ and theoretical terms ($n = 5$, $a_0 = 10\ \text{mm}$)**
> $$q = 10^{1/5} = 1.5849$$
> $$a_0 = 10.00\ \text{mm} \quad (\text{ISO 3: } 10)$$
> $$a_1 = 10(1.5849)^1 = 15.85\ \text{mm} \quad (\text{ISO 3: } 16)$$
> $$a_2 = 10(1.5849)^2 = 25.12\ \text{mm} \quad (\text{ISO 3: } 25)$$
> $$a_3 = 10(1.5849)^3 = 39.81\ \text{mm} \quad (\text{ISO 3: } 40)$$
> $$a_4 = 10(1.5849)^4 = 63.10\ \text{mm} \quad (\text{ISO 3: } 63)$$
> $$a_5 = 10(1.5849)^5 = 100.00\ \text{mm} \quad (\text{ISO 3: } 100)$$
>
> **Step 2. Decode `3/4 - 10 UNC - 2A`**
> - Nominal major diameter: $3/4\ \text{in} = 0.750\ \text{in}$.
> - Thread pitch: $10\ \text{TPI} \implies P = 1/10 = 0.100\ \text{in}$.
> - Series: Unified National Coarse (`UNC`).
> - Class `2A`: **external thread** (`A`), standard commercial production fit with positive clearance allowance; right-hand (`RH` assumed when omitted).
>
> **Step 3. Decode `M16 x 2 - 6H`**
> - Nominal major diameter: $16\ \text{mm}$ ISO metric thread (`M`).
> - Pitch: $P = 2.0\ \text{mm}$ (coarse pitch for M16).
> - Tolerance class `6H`: **internal thread** (uppercase `H`), medium commercial grade (`6`), zero fundamental deviation ($EI = 0$).
>
> > [!success] Answer
> > (a) $q = 1.5849$; theoretical values $10.00, 15.85, 25.12, 39.81, 63.10, 100.00\ \text{mm}$ (ISO 3 rounded: $10, 16, 25, 40, 63, 100$).
> > (b) `3/4-10 UNC-2A`: $0.750\ \text{in}$ external coarse thread, $10\ \text{TPI}$, commercial fit with allowance. `M16 x 2 - 6H`: $16\ \text{mm}$ internal metric thread, $2.0\ \text{mm}$ pitch, medium grade, zero fundamental deviation.

## 6. Tolerance stack-up and manufacturing economics

In a real assembly (such as a gear stack inside a transmission housing or three spacers clamped inside a clevis slot), individual part variations accumulate into a closing gap or overall length. Designers evaluate this accumulation using two methods: **worst-case (arithmetic)** and **statistical (root-sum-square, RSS)**. *(Machinery's Handbook; Krar Sec. 5)*

### 6.1 Worst-case vs. statistical (RSS) stack-up

Consider a one-dimensional loop of $k$ independent dimensions $X_1, X_2, \dots, X_k$ with bilateral tolerances $\pm t_1, \pm t_2, \dots, \pm t_k$ that determine a closing gap $G$:
- **Nominal gap:** $G_{\text{nom}} = \sum (\text{positive-loop dimensions}) - \sum (\text{negative-loop dimensions})$.
- **Worst-case (arithmetic) stack-up tolerance:** assumes every part simultaneously lands at its worst extreme limit (all spacers at maximum thickness while the clevis slot is at minimum width). Tolerances **always add**, regardless of whether a dimension adds to or subtracts from the nominal gap:
  $$t_{\text{WC}} = \sum_{j=1}^{k} t_j, \qquad G_{\text{WC}} = G_{\text{nom}} \pm t_{\text{WC}}$$
  Worst-case guarantees **$100\%$ interchangeable assembly** even under process drift, so it is mandatory for small batch runs and safety-critical joints. *(Machinery's Handbook)*
- **Statistical (Root-Sum-Square, RSS) stack-up tolerance:** in high-volume production where each part's actual size follows a centered, independent normal distribution ($\pm t_j = \pm 3\sigma_j$), the probability that all four parts simultaneously hit their worst extremes is vanishingly small. Variances add rather than linear tolerances:
  $$t_{\text{RSS}} = \sqrt{\sum_{j=1}^{k} t_j^2}, \qquad G_{\text{RSS}} = G_{\text{nom}} \pm t_{\text{RSS}}$$
  RSS yields a narrower predicted gap spread (typically $99.73\%$ assembly acceptance at $\pm 3\sigma$), letting engineers assign wider, cheaper tolerances to individual parts in mass production. *(Machinery's Handbook)*

### 6.2 Surface finish, machining process, and cost escalation

Tightening a dimensional tolerance never scales linearly in price: **machining cost rises sharply (roughly hyperbolically) as tolerance approaches zero**. Holding $\pm 0.15\ \text{mm}$ requires a single milling or turning pass; tightening to $\pm 0.025\ \text{mm}$ adds a finish reaming or semi-finish grinding step; tightening to $\pm 0.005\ \text{mm}$ requires precision cylindrical grinding, climate-controlled metrology at $20\ {}^{\circ}\text{C}$, and slow spark-out passes; this raises part cost by $5\times$ to $15\times$. *(Jain Ch. 3; Krar Sec. 5)*

Dimensional tolerance must also stay consistent with **surface roughness ($R_a$)** from [[Measuring tools & metrology]]. Specifying a $10\ \mu\text{m}$ diameter tolerance on a rough-turned surface with $R_a = 6.3\ \mu\text{m}$ (peak-to-valley roughness $R_t \approx 25\ \mu\text{m}$) is physically meaningless because the surface valleys alone exceed the entire diameter tolerance zone. As a shop rule of thumb, peak-to-valley roughness should stay well below the dimensional tolerance, and $R_a$ typically sits near $5\%$ to $10\%$ of the total IT tolerance width. *(Galyer & Shotbolt Ch. 5; Machinery's Handbook)*

![[tf-06-tolerance-stackup-and-cost-curve.webp|480]]
*(a) One-dimensional assembly stack-up of three spacers ($A, B, C$) inside a machined clevis slot ($D$) from Worked Example 6, comparing worst-case and RSS closing gap bounds, and (b) hyperbolic escalation of relative machining cost as tolerance tightens across process bands. (Machinery's Handbook; Jain Ch. 3).*

> [!tip] Quick fact
> - **Tolerances always add** in a stack-up loop, even when one dimension is subtracted from another to find a closing gap ($G = D - A - B - C \implies t_{\text{WC}} = t_D + t_A + t_B + t_C$).
> - **Chain (point-to-point) dimensioning** accumulates tolerances across every step; **baseline (datum) dimensioning** references every feature to one common datum edge to prevent stack-up.
> *(Krar Sec. 5; Machinery's Handbook)*

> [!example] Worked Example 6. Worst-Case vs. RSS Linear Tolerance Stack-Up
> Three precision ground spacers with thicknesses $A = 15.00 \pm 0.05\ \text{mm}$, $B = 20.00 \pm 0.08\ \text{mm}$, and $C = 10.00 \pm 0.04\ \text{mm}$ are assembled side-by-side inside a machined clevis slot of width $D = 45.30 \pm 0.06\ \text{mm}$.
> (a) Find the nominal closing gap $G_{\text{nom}}$.
> (b) Compute the minimum and maximum gap using **worst-case** stack-up, and determine whether interference can ever occur.
> (c) Compute the minimum and maximum gap using **statistical (RSS)** stack-up.
>
> **Basis:** 1D linear loop $G = D - (A + B + C)$; independent, centered bilateral tolerances for RSS.
>
> **Step 1. Nominal closing gap**
> $$G_{\text{nom}} = D_{\text{nom}} - (A_{\text{nom}} + B_{\text{nom}} + C_{\text{nom}})$$
> $$G_{\text{nom}} = 45.30\ \text{mm} - (15.00 + 20.00 + 10.00)\ \text{mm} = 0.300\ \text{mm}$$
>
> **Step 2. Worst-case stack-up tolerance and gap limits**
> $$t_{\text{WC}} = t_D + t_A + t_B + t_C = 0.06 + 0.05 + 0.08 + 0.04 = 0.230\ \text{mm}$$
> $$G_{\text{WC,min}} = 0.300\ \text{mm} - 0.230\ \text{mm} = +0.070\ \text{mm}$$
> $$G_{\text{WC,max}} = 0.300\ \text{mm} + 0.230\ \text{mm} = +0.530\ \text{mm}$$
> Because $G_{\text{WC,min}} = +0.070\ \text{mm} > 0$, interference **cannot occur** even in the worst possible combination.
>
> **Step 3. Statistical (RSS) tolerance and gap limits**
> $$t_{\text{RSS}} = \sqrt{(0.06)^2 + (0.05)^2 + (0.08)^2 + (0.04)^2}\ \text{mm}$$
> $$t_{\text{RSS}} = \sqrt{0.0036 + 0.0025 + 0.0064 + 0.0016}\ \text{mm} = \sqrt{0.0141}\ \text{mm} = 0.1187\ \text{mm}$$
> $$G_{\text{RSS,min}} = 0.300\ \text{mm} - 0.119\ \text{mm} = +0.181\ \text{mm}$$
> $$G_{\text{RSS,max}} = 0.300\ \text{mm} + 0.119\ \text{mm} = +0.419\ \text{mm}$$
>
> > [!success] Answer
> > (a) $G_{\text{nom}} = 0.300\ \text{mm}$.
> > (b) Worst-case gap: **$0.070\ \text{mm}$ to $0.530\ \text{mm}$** (always positive clearance; no interference possible).
> > (c) RSS gap: **$0.181\ \text{mm}$ to $0.419\ \text{mm}$**.

## 7. Geometric dimensioning and tolerancing (GD&T) on the shop floor

Even if every cross-section of a shaft measures inside its size limits with a micrometer, the shaft can still be bent like a banana, lobbed into a three-cornered triangle, or tilted relative to its mounting flange so the parts cannot assemble. **Geometric Dimensioning and Tolerancing (GD&T)** (standardized in **ASME Y14.5** and **ISO 1101**) controls the **form, orientation, location, and runout** of part features independently or alongside size limits. *(ASME Y14.5; Krar Sec. 5; Jain Ch. 3)*

### 7.1 Rule #1 (envelope principle) and the feature control frame

Under ASME Y14.5 **Rule #1 (Envelope Principle)**, where only a size tolerance is specified on a regular feature of size (such as a shaft or bore), **perfect form is required at Maximum Material Condition (MMC)**. A shaft at its largest limit ($S_{\max}$) must be perfectly straight and round so it passes through a full-form GO ring gauge of size $S_{\max}$. As the actual shaft shrinks toward LMC, it gains allowable form error up to its remaining size tolerance. This directly mirrors **Taylor's Principle** for GO/NOT-GO limit gauges covered in [[Measuring tools & metrology]]. *(ASME Y14.5; Galyer & Shotbolt Ch. 5)*

When a part requires tighter geometric control than size limits alone provide, the blueprint attaches a **Feature Control Frame (FCF)**, read left to right:
1. **Geometric characteristic symbol** (e.g., flatness, perpendicularity, position, runout).
2. **Tolerance zone shape and value** (e.g., $\varnothing 0.10$ for a cylindrical zone of diameter $0.10\ \text{mm}$), followed by an optional **material condition modifier**: `(M)` for MMC, `(L)` for LMC, or none for Regardless of Feature Size (RFS, the default under ASME Y14.5).
3. **Datum reference letters** (Primary `A`, Secondary `B`, Tertiary `C`), which establish the 3-2-1 coordinate reference frame on the inspection surface plate (primary datum contacts 3 points, secondary contacts 2 points, tertiary contacts 1 point). *(ASME Y14.5)*

### 7.2 The 14 GD&T geometric characteristics

| Category | Datum Required? | Characteristic | Physical Meaning & Shop Inspection Method |
|---|---|---|---|
| **Form** | **No** | **Straightness** | Line elements or axis stay within two parallel lines or a cylinder; checked with straightedge or feeler gauge |
| **Form** | **No** | **Flatness** | Entire surface lies between two parallel planes; checked with dial indicator on a granite surface plate (or optical flat) |
| **Form** | **No** | **Circularity (Roundness)** | Every single cross-section lies between two concentric circles; checked on a roundness tester or V-block |
| **Form** | **No** | **Cylindricity** | Entire cylindrical surface lies between two coaxial cylinders (controls roundness, straightness, and taper together) |
| **Profile** | Optional | **Profile of a line / surface** | 2D cross-section or 3D surface stays within a uniform boundary around its true CAD profile |
| **Orientation** | **Yes** | **Parallelism** | Surface or axis stays parallel to a datum plane/axis within $t$; checked with dial indicator on a surface plate |
| **Orientation** | **Yes** | **Perpendicularity** | Surface or axis sits at $90^{\circ}$ to a datum within $t$; checked with precision square or dial indicator |
| **Orientation** | **Yes** | **Angularity** | Surface or axis sits at a specified basic angle (other than $90^{\circ}$) to a datum; checked with sine bar + dial indicator |
| **Location** | **Yes** | **Position** | Axis or center plane of a feature of size stays within a zone centered on its exact basic location |
| **Location** | **Yes** | **Concentricity** | Median points of diametrically opposite elements align with a datum axis (note: removed in ASME Y14.5-2018 in favor of runout/position) |
| **Location** | **Yes** | **Symmetry** | Median points of opposed flat surfaces align with a datum center plane |
| **Runout** | **Yes (datum axis)** | **Circular runout** | Full Indicator Movement (**FIM**) of a dial indicator at each **individual** circular cross-section during one $360^{\circ}$ rotation between centers |
| **Runout** | **Yes (datum axis)** | **Total runout** | Simultaneous FIM across the **entire length** of the rotating surface as the dial indicator traverses axially along the shaft |

*(ASME Y14.5; Krar Sec. 5; Jain Ch. 3)*

![[tf-07-gdt-feature-control-frame-and-symbols.webp|480]]
*Anatomy of an ASME Y14.5 / ISO 1101 Feature Control Frame (Worked Example 7) alongside shop-floor geometric zones for Form (flatness, no datum), Orientation (perpendicularity to Datum A), and Runout (dial indicator Full Indicator Movement between centers). (ASME Y14.5; Krar Sec. 5).*

### 7.3 Bonus tolerance and virtual condition at MMC

When a positional or orientation tolerance carries the **MMC modifier `(M)`**, the stated tolerance applies strictly when the feature is manufactured at its Maximum Material Condition. As the machined feature departs from MMC toward LMC (a clearance hole drilled slightly larger than $H_{\min}$, or a pin turned slightly smaller than $S_{\max}$), extra assembly clearance opens up and is credited as **bonus tolerance**:

$$t_{\text{bonus}} = |\text{Actual Size} - \text{MMC}|$$

$$t_{\text{total}} = t_{\text{stated at MMC}} + t_{\text{bonus}}$$

Because the worst-case mating boundary never changes as bonus tolerance grows, the feature can be inspected quickly with a fixed **functional gauge** machined to the feature's **Virtual Condition (VC)**:
- **Internal feature (hole) at MMC:** $\text{VC}_{\text{hole}} = H_{\min} - t_{\text{stated at MMC}}$ (largest mating pin guaranteed to pass through).
- **External feature (shaft/pin) at MMC:** $\text{VC}_{\text{shaft}} = S_{\max} + t_{\text{stated at MMC}}$ (smallest mating hole guaranteed to accept the pin). *(ASME Y14.5)*

> [!tip] Quick fact
> - **Form tolerances** (straightness, flatness, circularity, cylindricity) **never use a datum** because they describe a feature relative to itself. **Orientation, location, and runout** always require a datum.
> - **Concentricity and runout** of a shaft are verified in the machine shop by mounting the shaft **between centers** (or on V-blocks) and rotating it $360^{\circ}$ under a **dial indicator** (see [[Measuring tools & metrology]]).
> *(ASME Y14.5; Krar Sec. 5)*

> [!example] Worked Example 7. GD&T Positional Bonus Tolerance and Virtual Condition
> A mounting plate contains a clearance bolt hole specified as $\varnothing 12.00^{+0.16}_{-0.04}\ \text{mm}$ with a Feature Control Frame calling for **Position $\varnothing 0.10\ \text{(M)}$ relative to datums `A | B | C`**.
> (a) Find the hole's MMC, LMC, and Virtual Condition (the largest fixed pin that can pass through the hole at worst-case position).
> (b) If an inspected hole measures $12.10\ \text{mm}$ in diameter, calculate the bonus tolerance and the total allowable positional tolerance.
> (c) Find the maximum possible positional tolerance if the hole is machined at LMC.
>
> **Basis:** ASME Y14.5 internal feature at MMC ($\text{MMC} = H_{\min}$; $\text{VC} = \text{MMC} - t_{\text{MMC}}$; bonus $= \text{Actual} - \text{MMC}$).
>
> **Step 1. Hole MMC, LMC, and Virtual Condition**
> $$\text{MMC} = H_{\min} = 12.00\ \text{mm} - 0.04\ \text{mm} = 11.96\ \text{mm}$$
> $$\text{LMC} = H_{\max} = 12.00\ \text{mm} + 0.16\ \text{mm} = 12.16\ \text{mm}$$
> $$\text{VC}_{\text{hole}} = \text{MMC} - t_{\text{MMC}} = 11.96\ \text{mm} - 0.10\ \text{mm} = 11.86\ \text{mm}$$
>
> **Step 2. Bonus tolerance and total positional tolerance at actual size $12.10\ \text{mm}$**
> $$t_{\text{bonus}} = 12.10\ \text{mm} - 11.96\ \text{mm} = 0.14\ \text{mm}$$
> $$t_{\text{total}} = t_{\text{MMC}} + t_{\text{bonus}} = 0.10\ \text{mm} + 0.14\ \text{mm} = 0.24\ \text{mm}$$
>
> **Step 3. Maximum positional tolerance at LMC ($12.16\ \text{mm}$)**
> $$t_{\text{max}} = 0.10\ \text{mm} + (12.16\ \text{mm} - 11.96\ \text{mm}) = 0.10\ \text{mm} + 0.20\ \text{mm} = 0.30\ \text{mm}$$
>
> > [!success] Answer
> > (a) $\text{MMC} = 11.96\ \text{mm}$, $\text{LMC} = 12.16\ \text{mm}$, $\text{VC} = 11.86\ \text{mm}$.
> > (b) Bonus tolerance $= 0.14\ \text{mm}$; total allowable position tolerance $= \varnothing 0.24\ \text{mm}$.
> > (c) Maximum positional tolerance at LMC $= \varnothing 0.30\ \text{mm}$.

## 8. Self-checks

> [!question]- 1. A blueprint changes a hole from $25.000^{+0.021}_{-0.000}\ \text{mm}$ to $25.000^{+0.033}_{-0.000}\ \text{mm}$ while leaving the mating shaft unchanged. Did the tolerance change? Did the allowance change?
> > [!success]- Answer
> > The **hole tolerance increased** from $0.021\ \text{mm}$ to $0.033\ \text{mm}$ (widening the upper limit $H_{\max}$). The **allowance did not change** because unilateral tolerancing kept $H_{\min} = 25.000\ \text{mm}$ fixed, so $H_{\min} - S_{\max}$ stays identical.

> [!question]- 2. A mating pair has hole limits $30.000\ \text{mm}$ to $30.021\ \text{mm}$ and shaft limits $30.002\ \text{mm}$ to $30.015\ \text{mm}$. Is the assembly defective, or what fit class is it? Compute its two fit extremes.
> > [!success]- Answer
> > It is a **transition fit** (the shaft tolerance zone lies completely inside the hole tolerance zone). Maximum clearance $C_{\max} = 30.021 - 30.002 = 0.019\ \text{mm}$; maximum interference $I_{\max} = 30.015 - 30.000 = 0.015\ \text{mm}$. Check: $0.019 + 0.015 = 0.034\ \text{mm} = T_H (0.021) + T_S (0.013)$.

> [!question]- 3. Why do machine shops default to the hole-basis system (`H`) instead of the shaft-basis system (`h`), and when is shaft-basis the better choice?
> > [!success]- Answer
> > Internal holes are produced by fixed-size tools (drills, reamers, broaches) and checked with fixed plug gauges, so keeping all holes at basic size `H` avoids stocking multiple non-standard reamers for every diameter. Shafts are easily turned or ground to any target limit. Shaft-basis (`h`) is preferred when mounting several hubs with different fits onto a single length of commercial cold-drawn bar stock.

> [!question]- 4. In the ISO 286 callout $\varnothing 60\ \text{H8/f7}$, which part is the hole, which part has the tighter tolerance, and what class of fit is produced?
> > [!success]- Answer
> > **`H8`** (uppercase) is the **hole** with lower deviation $EI = 0$. **`f7`** (lowercase) is the **shaft** and has the **tighter tolerance** (IT7 is narrower than IT8). Because shaft letter `f` lies in the `a` to `h` group below the zero line, `H8/f7` is a **clearance fit** (close running fit).

> [!question]- 5. A steel ball bearing outer ring ($\alpha_{\text{steel}} = 11.7 \times 10^{-6}\ /{}^{\circ}\text{C}$) is press-fitted into an aluminum housing ($\alpha_{\text{Al}} = 23.0 \times 10^{-6}\ /{}^{\circ}\text{C}$) at $20\ {}^{\circ}\text{C}$. What happens to the interference when the gearbox warms to $90\ {}^{\circ}\text{C}$?
> > [!success]- Answer
> > Because $\alpha_{\text{hole}} > \alpha_{\text{shaft}}$, the aluminum bore expands faster than the steel bearing ring, so **interference decreases** (clearance increases by $\Delta C = (\alpha_{\text{Al}} - \alpha_{\text{steel}})\,d\,\Delta T$). If the initial cold interference is too small, the outer ring will spin in the housing at operating temperature.

> [!question]- 6. Compare Unified thread classes `2A/2B` and `3A/3B`. Which letter denotes the bolt, and which class has zero allowance?
> > [!success]- Answer
> > **`A`** denotes the **external thread (bolt)** and `B` denotes the internal thread (nut). **Class `2A/2B`** is the standard commercial production fit with a positive allowance on `2A` (leaving room for plating and preventing galling). **Class `3A/3B`** is the closest-fit precision class and has **zero allowance**.

> [!question]- 7. Why does a flatness callout in GD&T never include a datum reference letter, whereas perpendicularity and circular runout always do?
> > [!success]- Answer
> > Flatness is a **form** control that constrains a surface only relative to its own ideal parallel boundary planes. Perpendicularity (orientation) and runout (location plus form around an axis) constrain a feature relative to another reference feature, so they require an explicit datum plane or datum axis.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Fit Classification, Extremes, and Allowance

- **Spot it:** Given hole limits ($H_{\min}, H_{\max}$) and shaft limits ($S_{\min}, S_{\max}$) or deviations ($ES, EI, es, ei$), asked for tolerance, allowance, fit class, or max/min clearance or interference.
- **3-Minute Steps:**
  1. Convert any basic size + deviations into explicit four limits: $H_{\max}, H_{\min}, S_{\max}, S_{\min}$.
  2. Compute $T_H = H_{\max} - H_{\min}$ and $T_S = S_{\max} - S_{\min}$ (always positive).
  3. Compute the two opposite-corner differences: $A = H_{\max} - S_{\min}$ (loosest state) and $B = H_{\min} - S_{\max}$ (tightest state = **Allowance**).
  4. Classify immediately from the signs of $A$ and $B$:
     - Both $\ge 0$: **Clearance fit** ($C_{\max} = A$, $C_{\min} = B$).
     - $A > 0$ and $B < 0$: **Transition fit** ($C_{\max} = A$, $I_{\max} = -B$).
     - Both $< 0$: **Interference fit** ($I_{\max} = -B$, $I_{\min} = -A$).
- **Traps & conventions:** Never attach a $\pm$ sign to tolerance; never confuse allowance (two parts) with tolerance (one part); watch unit mixing ($\mu\text{m}$ vs. $\text{mm}$: divide $\mu\text{m}$ by $1000$).
- **Sanity check:** Verify $A - B = T_H + T_S$ (always true for every fit class).

### Pattern 2: ISO 286 Standard Tolerance Unit $i$ and IT Grades

- **Spot it:** Given a basic diameter $d$ (or diameter step $D_{\min}\text{–}D_{\max}$) and asked for tolerance unit $i$ or IT6/IT7/IT8 width.
- **3-Minute Steps:**
  1. Compute geometric mean $D = \sqrt{D_{\min} D_{\max}}$ (if only a single diameter is given without a step table, use $D = d$ and note the approximation).
  2. Evaluate $i = 0.45\sqrt[3]{D} + 0.001\,D$ (result is in $\mu\text{m}$).
  3. Multiply by the IT factor: $\text{IT5} = 7i$, $\text{IT6} = 10i$, $\text{IT7} = 16i$, $\text{IT8} = 25i$, $\text{IT9} = 40i$, $\text{IT10} = 64i$, $\text{IT11} = 100i$.
- **Traps & conventions:** $D$ is entered in **mm**, and $i$ comes out in **$\mu\text{m}$** (not mm). Remember uppercase = hole, lowercase = shaft.
- **Sanity check:** For $D \approx 20\text{–}80\ \text{mm}$, $i$ sits between $1.3$ and $2.0\ \mu\text{m}$, and IT7 sits near $20\text{–}30\ \mu\text{m}$ ($0.02\text{–}0.03\ \text{mm}$).

### Pattern 3: Shrink-Fit Thermal Assembly & Differential Clearance

- **Spot it:** Hub heated (or shaft chilled) to assemble an interference fit, or dissimilar-metal housing/shaft operating at elevated temperature.
- **3-Minute Steps:**
  1. Find required diametral expansion $\Delta d = I_{\max} + c_{\text{assy}}$ (set $c_{\text{assy}} = 0$ if only "just slips on" is stated).
  2. Compute $\Delta T = \Delta d / (\alpha\,d)$ with $\Delta d$ and $d$ in the same length unit ($\text{mm}$ or $\text{in}$).
  3. Add $\Delta T$ to ambient temperature $T_0$ (for hub heating) or subtract from $T_0$ (for shaft chilling).
  4. For two dissimilar metals warming together, compute $\Delta C = (\alpha_{\text{hole}} - \alpha_{\text{shaft}})\,d\,\Delta T$.
- **Traps & conventions:** Use consistent temperature units for $\alpha$ ($/{}^{\circ}\text{C}$ vs. $/{}^{\circ}\text{F}$: $\alpha_{/{}^{\circ}\text{C}} = 1.8\,\alpha_{/{}^{\circ}\text{F}}$). Never forget to add $T_0$ when asked for final temperature rather than temperature rise.
- **Sanity check:** Steel shrink fits of $0.05\text{–}0.10\ \text{mm}$ on a $50\ \text{mm}$ bore typically require $\Delta T \approx 90\text{–}180\ {}^{\circ}\text{C}$.

### Pattern 4: Stack-Up, Renard Series & GD&T Bonus Tolerance

- **Spot it:** Stacked plates/spacers in a slot, Renard `R5/R10/R20` preferred numbers, or GD&T hole position with `(M)`.
- **3-Minute Steps:**
  1. **Stack-up:** Nominal gap $G_{\text{nom}} = \sum L_+ - \sum L_-$. Worst-case $t_{\text{WC}} = \sum t_j$; RSS $t_{\text{RSS}} = \sqrt{\sum t_j^2}$.
  2. **Renard series:** Step ratio $q = 10^{1/n}$ ($n = 5, 10, 20, 40$).
  3. **GD&T `(M)`:** Find $\text{MMC}$ ($H_{\min}$ for hole, $S_{\max}$ for shaft). Bonus $= |\text{Actual} - \text{MMC}|$; Total $= t_{\text{MMC}} + \text{Bonus}$. Virtual Condition $= H_{\min} - t_{\text{MMC}}$ (hole) or $S_{\max} + t_{\text{MMC}}$ (shaft).
- **Traps & conventions:** In stack-up, tolerances **never subtract**. In GD&T, bonus tolerance applies **only** when `(M)` or `(L)` appears in the Feature Control Frame.
- **Sanity check:** Always verify $t_{\text{RSS}} < t_{\text{WC}}$, and for a hole at MMC, verify $\text{VC} < H_{\min}$.

## Appendix A. Formula sheet

| Group | Quantity | Formula | Units / Notes |
|---|---|---|---|
| **Limits & Deviations** | Upper & lower deviation (hole) | $ES = H_{\max} - B$, $\quad EI = H_{\min} - B$ | $\text{mm}$ or $\mu\text{m}$ (signed) |
| | Upper & lower deviation (shaft) | $es = S_{\max} - B$, $\quad ei = S_{\min} - B$ | $\text{mm}$ or $\mu\text{m}$ (signed) |
| | Part tolerance | $T_H = H_{\max} - H_{\min} = ES - EI$ | Always positive (unsigned) |
| | Allowance (tightest fit at MMC) | $\text{Allowance} = H_{\min} - S_{\max}$ | Signed ($+$ clearance, $-$ interference) |
| **Fit Extremes** | Maximum clearance | $C_{\max} = H_{\max} - S_{\min}$ | $\text{mm}$ or $\mu\text{m}$ |
| | Minimum clearance | $C_{\min} = H_{\min} - S_{\max}$ | Clearance fit only |
| | Maximum interference | $I_{\max} = S_{\max} - H_{\min}$ | Interference & transition fits |
| | Minimum interference | $I_{\min} = S_{\min} - H_{\max}$ | Interference fit only |
| | Universal fit-spread check | $(H_{\max} - S_{\min}) - (H_{\min} - S_{\max}) = T_H + T_S$ | Holds for all three fit classes |
| **Thermal Shrink Fits** | Required hub temperature rise | $\Delta T = \dfrac{I_{\max} + c_{\text{assy}}}{\alpha_{\text{hub}}\,d}$ | ${}^{\circ}\text{C}$ ($\alpha$ in $/{}^{\circ}\text{C}$) |
| | Differential clearance change | $\Delta C = (\alpha_{\text{hole}} - \alpha_{\text{shaft}})\,d\,\Delta T$ | Positive = looser fit |
| **ISO 286 & Renard** | Geometric mean diameter | $D = \sqrt{D_{\min}\,D_{\max}}$ | $\text{mm}$ |
| | Standard tolerance unit ($1\text{–}500\ \text{mm}$) | $i = 0.45\sqrt[3]{D} + 0.001\,D$ | $\mu\text{m}$ ($D$ in $\text{mm}$) |
| | IT grade widths (IT5 to IT11) | $7i, 10i, 16i, 25i, 40i, 64i, 100i$ | $\mu\text{m}$ |
| | Renard preferred number ratio | $q = 10^{1/n}$ ($n = 5, 10, 20, 40$) | Dimensionless |
| **Stack-Up & GD&T** | Worst-case stack-up tolerance | $t_{\text{WC}} = \sum t_j$ | Always positive sum |
| | Statistical (RSS) stack-up tolerance | $t_{\text{RSS}} = \sqrt{\sum t_j^2}$ | Independent normal parts |
| | GD&T bonus tolerance at MMC | $t_{\text{bonus}} = |\text{Actual Size} - \text{MMC}|$ | Valid only with `(M)` modifier |
| | Virtual condition (hole / shaft at MMC) | $\text{VC}_{\text{hole}} = H_{\min} - t_{\text{MMC}}$; $\quad \text{VC}_{\text{shaft}} = S_{\max} + t_{\text{MMC}}$ | Functional gauge size |

## Appendix B. Board traps

1. **Swapping tolerance and allowance.** Tolerance belongs to a **single part** (upper limit minus lower limit, always positive). Allowance belongs to **two mating parts** (minimum hole minus maximum shaft, signed).
2. **Putting a sign on tolerance.** Deviations ($ES, EI, es, ei$) carry $+$ or $-$ signs; tolerances ($T_H, T_S$) are unsigned magnitudes.
3. **Inverting MMC for a hole.** A hole's Maximum Material Condition is its **smallest diameter** ($H_{\min}$), because less metal has been removed. Only for an external shaft is MMC the largest diameter ($S_{\max}$).
4. **Calling a transition fit defective or assuming it has a positive $C_{\min}$.** Transition fits are intentional precision locating fits. Their two governing limits are $C_{\max}$ and $I_{\max}$, because zero clearance sits inside the overlap.
5. **Sign errors on interference.** Interference is negative clearance ($I = S - H = -C$). Stating "minimum clearance $= -0.059\ \text{mm}$" represents **maximum** interference ($I_{\max} = 0.059\ \text{mm}$) rather than minimum interference.
6. **Mixing millimeters and micrometers in ISO 286.** The standard tolerance unit formula $i = 0.45\sqrt[3]{D} + 0.001\,D$ takes $D$ in **mm** and returns $i$ in **$\mu\text{m}$**. Divide by $1000$ before adding to a diameter in millimeters.
7. **Swapping uppercase and lowercase ISO letters.** Uppercase (`H`, `G`, `P`) always identifies the **hole**; lowercase (`h`, `g`, `p`) always identifies the **shaft**.
8. **Confusing ANSI `LN` and `FN` or `RC` and `LC`.** `RC` = running/sliding (moving clearance), `LC` = locational clearance (stationary), `LT` = transition, `LN` = locational interference (alignment), `FN` = force/shrink (heavy interference).
9. **Assuming Unified Class 3A/3B has an allowance.** Class `1A` and `2A` carry a positive clearance allowance; **Class `3A/3B` has zero allowance** (tightest fit). Also remember `A` = external (bolt), `B` = internal (nut).
10. **Subtracting tolerances in a gap stack-up.** Even when a closing gap is $G = D - A - B - C$, the tolerances of all four dimensions **add** ($t_{\text{WC}} = t_D + t_A + t_B + t_C$).
11. **Forgetting ambient temperature $T_0$ in shrink-fit problems.** $\Delta d / (\alpha d)$ yields the temperature **rise** $\Delta T$; add $T_0$ ($20\ {}^{\circ}\text{C}$) when the question asks for the required heating temperature.
12. **Assigning a datum to a form tolerance.** Straightness, flatness, circularity, and cylindricity never reference a datum. Orientation, location, and runout always require at least one datum.

## Appendix C. Source index and figure specifications

### Source Index

| Source | Sections / Pages Used | Where Used in This Pack |
|---|---|---|
| Krar, Gill & Smid, *Technology of Machine Tools*, 8th ed. | Sec. 3 & Sec. 5 (Tolerances, Fits, GD&T) | Sections 1, 2, 3, 5, 6, 7 |
| Oberg et al., *Machinery's Handbook*, 31st ed. | Limits & Fits, ISO 286, ASME B4.1, Threads, Preferred Numbers | Sections 1, 2, 4, 5, 6 |
| Jain, *Engineering Metrology*, 20th ed. | Ch. 3 (Limits, Fits and Tolerances) | Sections 1, 2, 3, 4, 6, 7 |
| Galyer & Shotbolt, *Metrology for Engineers*, 5th ed. | Ch. 5 (Limits and Fits) | Sections 1, 2, 3, 6, 7 |
| Chapman, *Workshop Technology*, Part 2 | Interchangeability, Limits and Fits | Sections 1, 3 |
| ISO 286-1 & ISO 3 | Tolerance unit $i$, IT grades, fundamental deviations, Renard series | Sections 1, 2, 3, 4, 5 |
| ASME B4.1, ASME B1.1, ASME Y14.5 | Inch fits (`RC–FN`), Unified threads (`1A–3B`), GD&T symbols & MMC bonus | Sections 5, 7 |
| *Machine Design with Machine Shop Practice References* | pp. 57–58 (Unified & Metric screw thread classes) | Section 5 |

### Figure Specifications (`Images/`)

| Figure File | Section | Description & Data Basis |
|---|---|---|
| `tf-01-limits-deviations-and-allowance.webp` | Section 1 | Limits, signed deviations ($ES, EI, es, ei$), tolerance zones, MMC/LMC, and allowance for a $40\ \text{mm}$ pair (Worked Example 1), plus unilateral vs. bilateral comparison |
| `tf-02-clearance-transition-interference-fits.webp` | Section 2 | Micron-scale tolerance zone comparison of `50 H7/f7` (clearance), `50 H7/k6` (transition), and `50 H7/s6` (interference) from Worked Example 2 |
| `tf-03-hole-basis-vs-shaft-basis.webp` | Section 3 | Side-by-side comparison of hole-basis (`H7` fixed, shafts `f7` to `s6`) and shaft-basis (`h6` fixed, holes `F8` to `S7`) at $50\ \text{mm}$ basic size |
| `tf-04-iso286-fundamental-deviations-and-it-grades.webp` | Section 4 | ISO 286 shaft fundamental deviation zones `a` to `zc` relative to the zero line, and IT5–IT12 tolerance widths for $30\text{–}50\ \text{mm}$ with shop process bands |
| `tf-05-ansi-fits-and-renard-series.webp` | Section 5 | ANSI/ASME B4.1 fit classes (`RC`, `LC`, `LT`, `LN`, `FN`) on an interference-to-clearance spectrum, and ISO 3 Renard `R5`/`R10` geometric series from $10$ to $100$ |
| `tf-06-tolerance-stackup-and-cost-curve.webp` | Section 6 | 3-spacer clevis slot stack-up loop (Worked Example 6, worst-case vs. RSS) and relative machining cost vs. specified tolerance curve |
| `tf-07-gdt-feature-control-frame-and-symbols.webp` | Section 7 | Annotated ASME Y14.5 Feature Control Frame (Worked Example 7) with schematics for Form (flatness), Orientation (perpendicularity), and Runout (dial indicator between centers) |
