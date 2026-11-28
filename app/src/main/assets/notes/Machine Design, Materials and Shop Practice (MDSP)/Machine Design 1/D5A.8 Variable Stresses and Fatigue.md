---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Design stress, factor of safety & fatigue"
subtopic:
  - Fatigue & endurance
  - Stress concentration
  - Factor of safety & design stress
  - Failure theories
concepts:
  - completely reversed, repeated, fluctuating and alternating stress
  - mean and variable stress, stress ratio
  - endurance limit and the S-N curve
  - load, surface finish and size factors
  - theoretical and fatigue stress concentration factors
  - notch sensitivity
  - Gerber, Goodman and Soderberg criteria
  - equivalent normal and shear stress for combined variable loading
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 6 Variable Stresses in Machine Parts, pp. 181-223"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
  - fatigue
semester: 4th Year - 1st Semester
---
# Variable Stresses and Fatigue

> [!abstract] Overview
> - **Section 1** names the four kinds of time-varying stress and splits any cycle into a mean and a variable part.
> - **Section 2** defines fatigue and the endurance limit from the rotating-beam test.
> - **Section 3** corrects the endurance limit for the kind of load, the surface and the size, and gives its link to the ultimate strength.
> - **Section 4** treats stress concentration: the theoretical factor, the tables, the fatigue factor and notch sensitivity.
> - **Section 5** combines a steady and a variable stress by the Gerber, Goodman and Soderberg criteria.
> - **Section 6** handles a part that carries variable normal and variable shear stress at once.
> - **Worked examples** 6.1 to 6.7, 6.9, 6.13 and 6.14 of the book sit in the sections that teach their method.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 6, cited as *(Khurmi Ch. 6, p. n)* with the book's printed page numbers. Example numbers are the book's own.

**How to read this pack.** Sections 1 to 4 are description and definitions; every number in a problem comes from them. Sections 5 and 6 are the calculation: one design equation, written three ways, with the stress concentration factor applied to the variable part only.

**Assumed background.** Simple, torsional and bending stress and the theories of failure from [[D5A.1 Introduction to Machine Design]]; shaft stresses from [[D5A.3 Shaft Design]]. The question-bank note is [[Design stress, factor of safety & fatigue]].

## 1. Kinds of variable stress

Most machine parts do not carry a static load. **Axles, shafts, crankshafts, connecting rods, springs and gear teeth carry loads that change with time**, called variable, alternating, fluctuating or fatigue loads. *(Khurmi Ch. 6, p. 181)*

A shaft that rotates under a fixed transverse load $W$ shows the mechanism. The top fibre $A$ is in compression and the bottom fibre $B$ in tension. Half a turn later they have swapped places, so **every fibre passes from compression to tension and back once per revolution**. *(Khurmi Ch. 6, pp. 181-182)*

![[14.8-01-rotating-beam-reversed-stress.png|420]]
*Rotating beam: fibres A and B exchange compression and tension every half turn. Khurmi Fig. 6.1, p. 182.*

| Name | The stress varies | Example of $\sigma_{\min}$ and $\sigma_{\max}$ |
|---|---|---|
| **Completely reversed (cyclic)** | from a compressive value to the **same** tensile value | $-100$ to $+100$ MPa |
| **Fluctuating** | between two values **of the same sign** | $+40$ to $+120$ MPa |
| **Repeated** | from **zero** to a maximum | $0$ to $+120$ MPa |
| **Alternating** | between two values **of opposite sign**, unequal | $-50$ to $+150$ MPa |

*(Khurmi Ch. 6, p. 182)*

### 1.1 Mean stress, variable stress and stress ratio

Any cycle between $\sigma_{\min}$ and $\sigma_{\max}$ is treated as **a steady (mean) stress with a completely reversed stress laid on top of it**. *(Khurmi Ch. 6, p. 183)*

$$\sigma_m = \frac{\sigma_{\max} + \sigma_{\min}}{2} \qquad \sigma_v = \frac{\sigma_{\max} - \sigma_{\min}}{2}$$

> [!info] Variable stress
> The **variable stress** $\sigma_v$, also called the alternating stress, stress amplitude or reversed stress component, is half the range of the stress cycle.
>
> Formula: $\sigma_v = (\sigma_{\max} - \sigma_{\min})/2$
>
> Units: MPa (ksi)
>
> Example: $\sigma_{\max} = +300$ MPa, $\sigma_{\min} = -150$ MPa: $\sigma_m = 75$ MPa, $\sigma_v = 225$ MPa.
>
> *(Khurmi Ch. 6, p. 183)*

The **stress ratio** is $R = \sigma_{\min}/\sigma_{\max}$. Completely reversed stress has $R = -1$; repeated stress has $R = 0$, and then $\sigma_m = \sigma_v = \sigma_{\max}/2$. $R$ cannot exceed 1. Khurmi also quotes an endurance limit for any stress ratio, $\sigma'_e = 3\sigma_e/(2 - R)$. *(Khurmi Ch. 6, p. 183)*

> [!tip] Quick fact
> Repeated load ($\sigma_{\min} = 0$): $\sigma_m = \sigma_v = \sigma_{\max}/2$. Completely reversed load: $\sigma_m = 0$, $\sigma_v = \sigma_{\max}$.

## 2. Fatigue and the endurance limit

> [!info] Fatigue
> **Fatigue** is the failure of a material under repeated stresses **at stress levels below the yield point**. It starts as a fine, microscopic crack that grows a little with every cycle, and the part may break with no warning.
>
> It depends on the size of the part, the relative size of the steady and fluctuating loads, and the number of load reversals.
>
> *(Khurmi Ch. 6, p. 182)*

**The rotating-beam test.** A mirror-polished standard specimen (7.657 mm at the waist) turns in a fatigue machine while loaded in bending, so every surface fibre sees a completely reversed stress. The number of cycles to failure is recorded at each stress level, and the points are plotted as a **stress against number of cycles (S-N) curve**. *(Khurmi Ch. 6, p. 183)*

Below a certain stress the specimen does not fail however many cycles it runs. That stress is the endurance limit.

![[14.8-02-time-stress-diagrams.png|560]]
*Standard specimen, completely reversed stress, S-N curve with the endurance limit, repeated stress and fluctuating stress. Khurmi Fig. 6.2, p. 182.*

> [!info] Endurance limit
> The **endurance limit** (fatigue limit) $\sigma_e$ is the **maximum completely reversed bending stress that a polished standard specimen can withstand for an infinite number of cycles**, usually taken as $10^7$ cycles.
>
> Khurmi keeps the term *endurance limit* for reversed bending; for other loadings, and for a real part under real conditions, the term **endurance strength** is used.
>
> *(Khurmi Ch. 6, p. 183)*

> [!tip] Quick fact
> Endurance limit is defined for **$10^7$ cycles** of **completely reversed bending** on a **mirror-polished** specimen.

> [!note] Steels against non-ferrous metals
> The flat "knee" of the S-N curve is a property of steels and titanium. Aluminium and copper alloys show no true endurance limit; their curve keeps falling, so a fatigue strength is quoted at a stated number of cycles (often $5 \times 10^8$). This is outside context from standard practice, not from the chapter.

## 3. Correcting the endurance limit

### 3.1 Load factor

The test gives the limit for reversed **bending**. Other loadings are weaker in fatigue, so the limit is multiplied by a **load correction factor**. *(Khurmi Ch. 6, p. 184)*

| Loading | Factor | Endurance limit |
|---|---|---|
| Reversed (rotating) bending | $K_b = 1$ | $\sigma_{eb} = \sigma_e$ |
| Reversed axial | $K_a = 0.8$ | $\sigma_{ea} = 0.8\,\sigma_e$ |
| Reversed torsion or shear | $K_s = 0.55$ ductile, $0.8$ brittle | $\tau_e = K_s\,\sigma_e$ |

### 3.2 Surface finish factor and size factor

**Surface finish factor** $K_{sur}$: a rougher surface has more crack starters, so the endurance limit drops. It is 1 for a mirror-polished surface and for non-ferrous metals, and falls with roughness and with strength (Khurmi Fig. 6.3). *(Khurmi Ch. 6, pp. 184-185)*

**Size factor** $K_{sz}$: a bigger specimen holds more defects, so its endurance limit is lower. *(Khurmi Ch. 6, p. 185)*

| Diameter $d$ | $K_{sz}$ |
|---|---|
| $d = 7.657$ mm (standard specimen) | 1.0 |
| $7.657 < d \le 50$ mm | 0.85 |
| $d > 50$ mm | 0.75 |

**Other factors**: reliability $K_r$, temperature $K_t$ and impact $K_i$. Any factor not given in a problem is taken as 1. The corrected endurance limit for reversed bending is *(Khurmi Ch. 6, p. 185)*

$$\sigma'_e = \sigma_{eb}\,K_{sur}\,K_{sz}\,K_r\,K_t\,K_i$$

with $\sigma_{ea}$ or $\tau_e$ in place of $\sigma_{eb}$ for axial or torsional loading.

### 3.3 Endurance limit from the ultimate strength

When no fatigue data exist, the endurance limit is estimated from the ultimate tensile strength. *(Khurmi Ch. 6, p. 186)*

| Material | $\sigma_e$ |
|---|---|
| Steel | $0.5\,\sigma_u$ |
| Cast steel | $0.4\,\sigma_u$ |
| Cast iron | $0.35\,\sigma_u$ |
| Non-ferrous metals and alloys | $0.3\,\sigma_u$ |

For steel, Khurmi also gives $\sigma_e \approx 0.8$ to $0.9\,\sigma_y$.

![[14.8-03-endurance-limit-vs-uts.png|480]]
*Endurance limit of steel against ultimate tensile strength for ground, machined, hot-rolled and as-forged surfaces. Khurmi Fig. 6.4, p. 186.*

The figure shows why the surface matters most for **strong** steels: the ground curve keeps rising with $\sigma_u$, while the as-forged curve is almost flat. Buying a stronger steel buys little fatigue strength unless the surface is finished.

### 3.4 Factor of safety for fatigue

Under fatigue loading **the endurance limit, not the yield or ultimate strength, is the failure criterion**: *(Khurmi Ch. 6, p. 186)*

$$F.S. = \frac{\sigma_e}{\sigma_d}$$

> [!example] Worked Example 1. Design stress for a piston rod (Khurmi Example 6.1)
> Determine the design stress for a piston rod where the load is completely reversed. The surface of the rod is ground and the surface finish factor is 0.9. There is no stress concentration. The load is predictable and the factor of safety is 2. *(Khurmi Ch. 6, pp. 186-187)*
>
> **Basis.** A piston rod carries reversed axial load: $K_a = 0.8$.
>
> **Endurance limit for reversed axial load**
>
> $\sigma_{ea} = \sigma_e\,K_a\,K_{sur}$
>
> $\sigma_{ea} = \sigma_e (0.8)(0.9) = 0.72\,\sigma_e$
>
> **Design stress**
>
> $\sigma_d = \sigma_{ea}/F.S. = 0.72\,\sigma_e/2$
>
> > [!success] Answer
> > $\sigma_d = 0.36\,\sigma_e$

## 4. Stress concentration

### 4.1 What it is

> [!info] Stress concentration
> **Stress concentration** is the local rise of stress near an **abrupt change of cross-section**: fillets, notches, holes, keyways, splines, surface roughness or scratches. Near the change the force has to redistribute, so the material at the edge carries much more than the average stress. The peak sits on the fillet or hole edge and acts parallel to the boundary.
>
> *(Khurmi Ch. 6, p. 187)*

> [!info] Theoretical (form) stress concentration factor
> $$K_t = \frac{\text{maximum stress}}{\text{nominal stress}}$$
>
> The nominal stress is computed on the **net** area at the same section. $K_t$ depends only on geometry and the kind of load.
>
> *(Khurmi Ch. 6, p. 187)*

**Static load against cyclic load.** *(Khurmi Ch. 6, p. 187)*

- Under **static load**, a **ductile** material yields locally at the peak and the concentration relaxes, so it is seldom serious. A **brittle** material (castings) cracks at the peak, so fillets are needed there.
- Under **cyclic load**, stress concentration is **always serious, even in ductile materials**: local yielding does not protect against a fatigue crack, which starts wherever the local stress exceeds the endurance limit.

### 4.2 Holes and notches

For an elliptical hole of half-width $a$ across the load and half-height $b$ along it, in a wide plate: *(Khurmi Ch. 6, pp. 187-188)*

$$\sigma_{\max} = \sigma\left(1 + \frac{2a}{b}\right) \qquad K_t = 1 + \frac{2a}{b}$$

- A circular hole has $a = b$, so **$K_t = 3$**.
- A long ellipse across the load ($a/b$ large) approaches a crack, and $K_t$ grows without bound.
- A slit along the load ($a/b$ small) raises the stress very little.

For a notch of depth $a$ and root radius $r$: $\sigma_{\max} = \sigma(1 + 2\sqrt{a/r})$. *(Khurmi Ch. 6, p. 188)*

![[14.8-04-elliptical-hole-stress.png|520]]
*Stress at holes in a plate under tension: a/b = 2 gives 5σ, a/b = 1/2 gives 2σ, a circle gives 3σ. Khurmi Fig. 6.6, p. 188.*

> [!tip] Quick fact
> A small circular hole in a wide plate under tension: $K_t = 3$.

### 4.3 Reducing stress concentration

Stress flow lines picture the problem: at a sharp re-entrant corner the lines crowd together; a fillet, or a relief groove cut beside a shoulder that cannot take a large fillet (a bearing seat), keeps them evenly spaced. *(Khurmi Ch. 6, p. 189)*

![[14.8-10-stress-flow-lines.png|520]]
*Stress flow lines: (a) sharp step, poor; (b) fillet, good; (c), (d) preferred forms with relief. Khurmi Fig. 6.8, p. 189.*

![[14.8-05-shoulder-fillet-remedies.png|520]]
*Shaft shoulders in bending: (a) poor, (b) good, (c) preferred, with a relief groove. Khurmi Fig. 6.9, p. 189.*

**Design rules to avoid fatigue failure** *(Khurmi Ch. 6, p. 190)*:

1. Change the size of a part **as gradually as possible**.
2. Avoid holes, notches and other stress raisers.
3. Use fillets and relief notches where a change cannot be avoided.
4. Protect the part from **corrosion**.
5. Give the surface a **smooth finish**.
6. Choose a material of high fatigue strength.
7. Put the surface in **residual compression** (shot peening, rolling, surface hardening).

### 4.4 Tables of $K_t$

Khurmi gives $K_t$ for eight cases in Tables 6.1 to 6.8. The two used in Example 6.2 are reproduced; the others (shoulder fillet in bending and torsion, grooved shafts) are read the same way, from $D/d$ and $r/d$. *(Khurmi Ch. 6, pp. 190-193)*

**Table 6.1. Plate with a central hole of diameter $d$, width $b$, in tension**

| $d/b$ | 0.05 | 0.10 | 0.15 | 0.20 | 0.25 | 0.30 | 0.35 | 0.40 | 0.45 | 0.50 | 0.55 |
|---|---|---|---|---|---|---|---|---|---|---|---|
| $K_t$ | 2.83 | 2.69 | 2.59 | 2.50 | 2.43 | 2.37 | 2.32 | 2.26 | 2.22 | 2.17 | 2.13 |

**Table 6.3. Stepped shaft with shoulder fillet $r$, in tension ($K_t$)**

| $D/d$ \ $r/d$ | 0.08 | 0.10 | 0.12 | 0.16 | 0.20 | 0.24 | 0.30 |
|---|---|---|---|---|---|---|---|
| 1.01 | 1.27 | 1.24 | 1.21 | 1.17 | 1.15 | 1.14 | 1.13 |
| 1.05 | 1.53 | 1.46 | 1.42 | 1.36 | 1.32 | 1.28 | 1.25 |
| 1.10 | 1.65 | 1.56 | 1.50 | 1.43 | 1.37 | 1.33 | 1.28 |
| 1.20 | 1.82 | 1.68 | 1.62 | 1.51 | 1.44 | 1.38 | 1.34 |
| 1.50 | 2.03 | 1.84 | 1.80 | 1.66 | 1.56 | 1.50 | 1.44 |
| 2.00 | 2.14 | 1.94 | 1.89 | 1.74 | 1.64 | 1.56 | 1.47 |

*Columns 0.18, 0.22 and 0.28 and the row 1.02 and 1.15 are left out here; they are in Khurmi Table 6.3, p. 191.*

> [!example] Worked Example 2. Plate with a hole and a stepped shaft (Khurmi Example 6.2)
> Find the maximum stress, taking stress concentration into account: (1) a rectangular plate 60 mm × 10 mm with a 12 mm hole, under a tensile load of 12 kN; (2) a stepped shaft, $D = 50$ mm, $d = 25$ mm, fillet $r = 5$ mm, under a tensile load of 12 kN. *(Khurmi Ch. 6, p. 194)*
>
> ![[14.8-08-example-plate-and-stepped-shaft.png|480]]
> *Khurmi Fig. 6.13, p. 194.*
>
> **Case 1. Net area and nominal stress**
>
> $A = (b - d)\,t = (60 - 12)(10) = 480\ \text{mm}^2$
>
> $\sigma_{\text{nom}} = W/A = 12\,000/480 = 25\ \text{MPa}$
>
> **Factor from Table 6.1**
>
> $d/b = 12/60 = 0.2$, so $K_t = 2.50$
>
> **Maximum stress**
>
> $\sigma_{\max} = K_t\,\sigma_{\text{nom}} = 2.5 \times 25 = 62.5\ \text{MPa}$
>
> **Case 2. Nominal stress on the small diameter**
>
> $A = (\pi/4)(25)^2 = 490.9\ \text{mm}^2$
>
> $\sigma_{\text{nom}} = 12\,000/490.9 = 24.4\ \text{MPa}$
>
> **Factor from Table 6.3**
>
> $D/d = 50/25 = 2$; $r/d = 5/25 = 0.2$; $K_t = 1.64$
>
> **Maximum stress**
>
> $\sigma_{\max} = 1.64 \times 24.4 = 40.1\ \text{MPa}$
>
> > [!success] Answer
> > Plate: $\sigma_{\max} = 62.5$ MPa. Stepped shaft: $\sigma_{\max} = 40.1$ MPa (the book rounds to 40 MPa).

### 4.5 Fatigue stress concentration factor and notch sensitivity

Under cyclic load the notch does less harm than $K_t$ predicts. The effect actually measured is the **fatigue stress concentration factor**: *(Khurmi Ch. 6, p. 195)*

$$K_f = \frac{\text{endurance limit without stress concentration}}{\text{endurance limit with stress concentration}}$$

> [!info] Notch sensitivity
> **Notch sensitivity** $q$ is the degree to which the theoretical effect of stress concentration is actually reached. It depends on the notch radius (through the stress gradient) and on the grain size and hardness of the material. $q = 0$: the notch has no effect ($K_f = 1$). $q = 1$: full effect ($K_f = K_t$).
>
> Formula: $q = \dfrac{K_f - 1}{K_t - 1}$, so $K_f = 1 + q(K_t - 1)$ and, in shear, $K_{fs} = 1 + q(K_{ts} - 1)$
>
> Example: $K_t = 1.44$, $q = 0.9$: $K_f = 1 + 0.9(0.44) = 1.396$.
>
> *(Khurmi Ch. 6, pp. 195-196)*

![[14.8-06-notch-sensitivity.png|480]]
*Notch sensitivity against notch radius: quenched and tempered steel approaches q = 1 at the smallest radius; annealed steel and aluminium alloys need larger radii. Khurmi Fig. 6.14, p. 195.*

> [!tip] Quick fact
> $1 \le K_f \le K_t$. If $K_t = 1$, then $K_f = 1$ whatever $q$ is. Hard, high-strength steels are the most notch-sensitive.

## 5. Combined steady and variable stress

### 5.1 The three criteria

Fatigue tests at different combinations of $\sigma_m$ and $\sigma_v$ show that **a compressive mean stress hardly affects failure, but a tensile mean stress lowers the variable stress the part can take**. Fatigue failures under compressive mean stress are rare, so design attention goes to a variable stress on top of a tensile mean stress. *(Khurmi Ch. 6, p. 196)*

On a plot of $\sigma_v$ against $\sigma_m$, the failure boundary starts at $\sigma_e$ on the $\sigma_v$ axis ($\sigma_m = 0$, complete reversal). Three lines are used to close it on the $\sigma_m$ axis. *(Khurmi Ch. 6, pp. 197-200)*

| Criterion | Line from $\sigma_e$ to | Shape | Use |
|---|---|---|---|
| **Gerber** (1874) | $\sigma_u$ | parabola | closest to the test data for ductile metals, but the scatter makes it unsafe for design |
| **Goodman** | $\sigma_u$ | straight line | design based on ultimate strength; ductile or brittle |
| **Soderberg** | $\sigma_y$ | straight line | design based on yield strength; ductile materials; the most conservative |

![[14.8-07-gerber-goodman-soderberg.png|500]]
*Failure lines on the mean stress and variable stress plane, drawn to scale for σe = 250, σy = 350 and σu = 500 MPa, with the Soderberg safe line at F.S. = 2. Redrawn after Khurmi Figs. 6.15 to 6.17.*

Dividing $\sigma_e$ and $\sigma_u$ (or $\sigma_y$) by the factor of safety gives a **safe stress line** parallel to the failure line. From similar triangles on that line, every design point $P(\sigma_m, \sigma_v)$ satisfies: *(Khurmi Ch. 6, pp. 198, 200)*

$$\textbf{Gerber:}\quad \frac{1}{F.S.} = \left(\frac{\sigma_m}{\sigma_u}\right)^2 F.S. + \frac{\sigma_v}{\sigma_e}$$

$$\textbf{Goodman:}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_u} + \frac{\sigma_v}{\sigma_e}$$

$$\textbf{Soderberg:}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_y} + \frac{\sigma_v}{\sigma_e}$$

When the factors of safety on the two strengths differ: $\dfrac{\sigma_v}{\sigma_e/(F.S.)_e} = 1 - \dfrac{\sigma_m}{\sigma_u/(F.S.)_u}$. *(Khurmi Ch. 6, p. 198)*

### 5.2 Where the factors go

**The fatigue stress concentration factor multiplies the variable stress only.** For a ductile material under a steady load, stress concentration is ignored, so $\sigma_m$ is left alone. The load, surface and size factors reduce $\sigma_e$. The full Goodman and Soderberg forms for reversed bending are: *(Khurmi Ch. 6, pp. 198, 200)*

$$\frac{1}{F.S.} = \frac{\sigma_m}{\sigma_u} + \frac{\sigma_v K_f}{\sigma_{e}\,K_{sur}\,K_{sz}} \qquad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_y} + \frac{\sigma_v K_f}{\sigma_{e}\,K_{sur}\,K_{sz}}$$

| Case | Change |
|---|---|
| Reversed axial load | $\sigma_{ea} = K_a\,\sigma_e$ in place of $\sigma_e$ |
| Reversed torsion | $\tau_m$, $\tau_v$, $K_{fs}$, $\tau_e$; Goodman uses $\tau_u = 0.8\,\sigma_u$ and $\tau_e = 0.8\,\sigma_e$; Soderberg uses $\tau_y = 0.5\,\sigma_y$ |
| **Brittle** material | $K_t$ also multiplies the **mean** stress: $\sigma_m K_t/\sigma_u$ |

*(Khurmi Ch. 6, pp. 199-200)*

> [!warning] Two values of $\tau_e$ in the same chapter
> Section 6.4 of the book gives the torsion load factor $K_s = 0.55$ (so $\tau_e = 0.55\,\sigma_e$, used in Examples 6.9 and 6.13), and Section 6.20 gives $\tau_e = 0.8\,\sigma_e$ for the Goodman shear form. Use the one a problem states; when it states neither, Khurmi's worked examples use $0.55\,\sigma_e$.

### 5.3 Worked examples

> [!example] Worked Example 3. Minimum ultimate strength by the three criteria (Khurmi Example 6.3)
> A machine component carries a flexural stress that fluctuates between $+300$ and $-150$ MN/m². Find the minimum ultimate strength by (1) Gerber, (2) modified Goodman, (3) Soderberg. Take $\sigma_y = 0.55\,\sigma_u$, $\sigma_e = 0.5\,\sigma_u$, $F.S. = 2$. *(Khurmi Ch. 6, p. 201)*
>
> **Mean and variable stress**
>
> $\sigma_m = (300 + (-150))/2 = 75\ \text{MPa}$
>
> $\sigma_v = (300 - (-150))/2 = 225\ \text{MPa}$
>
> **1. Gerber**
>
> $1/2 = (75/\sigma_u)^2 (2) + 225/(0.5\,\sigma_u)$
>
> $\sigma_u^2 = 22\,500 + 900\,\sigma_u$
>
> $\sigma_u^2 - 900\,\sigma_u - 22\,500 = 0$
>
> $\sigma_u = [900 + \sqrt{900^2 + 4(22\,500)}]/2 = 924.3\ \text{MPa}$
>
> **2. Goodman**
>
> $1/2 = 75/\sigma_u + 225/(0.5\,\sigma_u) = 525/\sigma_u$
>
> $\sigma_u = 1050\ \text{MPa}$
>
> **3. Soderberg**
>
> $1/2 = 75/(0.55\,\sigma_u) + 225/(0.5\,\sigma_u) = 586.36/\sigma_u$
>
> $\sigma_u = 1172.7\ \text{MPa}$
>
> > [!success] Answer
> > Gerber 924.3 MPa; Goodman 1050 MPa; Soderberg 1172.7 MPa. The order shows how conservative each line is: Soderberg asks for the strongest material.

> [!example] Worked Example 4. Bar under fluctuating axial load, Goodman with two factors of safety (Khurmi Example 6.4)
> A circular bar carries a tensile force varying from 200 kN to 500 kN. $\sigma_u = 900$ MPa, $\sigma_e = 700$ MPa. Factors of safety 3.5 on the ultimate strength and 4 on the endurance limit; fatigue stress concentration factor 1.65. Find the diameter by the Goodman line. *(Khurmi Ch. 6, pp. 202-203)*
>
> **Basis.** $A = 0.7854\,d^2$; the stress concentration factor is applied to the variable stress only.
>
> **Mean and variable force and stress**
>
> $W_m = (500 + 200)/2 = 350\ \text{kN}$; $\sigma_m = 350\,000/(0.7854\,d^2) = 445\,633/d^2$
>
> $W_v = (500 - 200)/2 = 150\ \text{kN}$; $\sigma_v = 150\,000/(0.7854\,d^2) = 190\,985/d^2$
>
> **Goodman with separate factors of safety**
>
> $\dfrac{\sigma_v K_f}{\sigma_e/(F.S.)_e} + \dfrac{\sigma_m}{\sigma_u/(F.S.)_u} = 1$
>
> $\dfrac{190\,985 (1.65)}{(700/4)\,d^2} + \dfrac{445\,633}{(900/3.5)\,d^2} = 1$
>
> $\dfrac{1801}{d^2} + \dfrac{1733}{d^2} = 1$
>
> $d^2 = 3534\ \text{mm}^2$
>
> $d = 59.4\ \text{mm}$
>
> > [!success] Answer
> > $d = 59.4$ mm; use 60 mm.[^ex64]

> [!example] Worked Example 5. Plate under fluctuating tension, Soderberg (Khurmi Example 6.5)
> A uniform plate 120 mm wide carries a tensile load between 100 kN and 250 kN. $\sigma_e = 225$ MPa, $\sigma_y = 300$ MPa, $F.S. = 1.5$ on yield. Find the thickness. *(Khurmi Ch. 6, p. 203)*
>
> **Mean and variable load**
>
> $W_m = (250 + 100)/2 = 175\ \text{kN}$; $W_v = (250 - 100)/2 = 75\ \text{kN}$
>
> **Soderberg**
>
> $\dfrac{1}{1.5} = \dfrac{175\,000}{120\,t\,(300)} + \dfrac{75\,000}{120\,t\,(225)}$
>
> $\dfrac{1}{1.5} = \dfrac{4.861}{t} + \dfrac{2.778}{t} = \dfrac{7.639}{t}$
>
> $t = 7.639 \times 1.5 = 11.46\ \text{mm}$
>
> > [!success] Answer
> > $t = 11.46$ mm; use 11.5 mm (or the next standard plate, 12 mm).

> [!example] Worked Example 6. Rod under tension-compression load with stress concentration (Khurmi Example 6.6)
> A ductile rod has $\sigma_e = 265$ MPa and $\sigma_y = 350$ MPa. The axial load varies from $-300$ kN to $+700$ kN; $K_f = 1.8$; $F.S. = 2$. Find the diameter. *(Khurmi Ch. 6, pp. 203-204)*
>
> **Mean and variable load**
>
> $W_m = (700 + (-300))/2 = 200\ \text{kN}$; $\sigma_m = 200\,000/(0.7854\,d^2) = 254\,648/d^2$
>
> $W_v = (700 - (-300))/2 = 500\ \text{kN}$; $\sigma_v = 500\,000/(0.7854\,d^2) = 636\,620/d^2$
>
> **Soderberg**
>
> $\dfrac{1}{2} = \dfrac{254\,648}{350\,d^2} + \dfrac{636\,620 (1.8)}{265\,d^2} = \dfrac{727.6 + 4324.2}{d^2} = \dfrac{5051.8}{d^2}$
>
> $d^2 = 10\,104\ \text{mm}^2$
>
> > [!success] Answer
> > $d = 100.5$ mm

> [!example] Worked Example 7. Rod under reversed axial load with all correction factors (Khurmi Example 6.7)
> A steel rod carries a reversed axial load of 180 kN. $F.S. = 2$, $\sigma_u = 1070$ MPa, $\sigma_y = 910$ MPa, $\sigma_e = 0.5\,\sigma_u$. Factors: axial loading 0.7, machined surface 0.8, size 0.85, stress concentration 1.0. Neglect column action. *(Khurmi Ch. 6, p. 204)*
>
> **Basis.** Completely reversed: $\sigma_m = 0$. The problem's own axial load factor, 0.7, replaces the chapter's 0.8.
>
> **Variable stress**
>
> $\sigma_v = 180\,000/(0.7854\,d^2) = 229\,183/d^2$
>
> **Endurance limit for reversed axial load**
>
> $\sigma_{ea} = 0.5 (1070)(0.7) = 374.5\ \text{MPa}$
>
> **Soderberg with $\sigma_m = 0$**
>
> $\dfrac{1}{2} = \dfrac{229\,183 (1.0)}{374.5 (0.8)(0.85)\,d^2} = \dfrac{900}{d^2}$
>
> $d^2 = 1800\ \text{mm}^2$
>
> > [!success] Answer
> > $d = 42.4$ mm

> [!example] Worked Example 8. Factor of safety of a shaft under fluctuating torque (Khurmi Example 6.9)
> A 50 mm shaft of carbon steel, $\sigma_u = 630$ MPa, carries a torque that fluctuates between $2000$ N·m and $-800$ N·m. Find the factor of safety by Soderberg. *(Khurmi Ch. 6, pp. 206-207)*
>
> **Basis (assumed in the book).** $\sigma_e = 0.5\,\sigma_u$; $\tau_e = 0.55\,\sigma_e$; $\sigma_y = 510$ MPa; $\tau_y = 0.5\,\sigma_y$; $K_{sur} = 0.87$; $K_{sz} = 0.85$; $K_{fs} = 1$.
>
> **Mean and variable torque and stress**
>
> $T_m = (2000 + (-800))/2 = 600\ \text{N·m}$; $\tau_m = 16 (600 \times 10^3)/[\pi (50)^3] = 24.4\ \text{MPa}$
>
> $T_v = (2000 - (-800))/2 = 1400\ \text{N·m}$; $\tau_v = 16 (1400 \times 10^3)/[\pi (50)^3] = 57.0\ \text{MPa}$
>
> **Shear strengths**
>
> $\tau_e = 0.55 (0.5)(630) = 173.25\ \text{MPa}$; $\tau_y = 0.5 (510) = 255\ \text{MPa}$
>
> **Soderberg**
>
> $\dfrac{1}{F.S.} = \dfrac{24.4}{255} + \dfrac{57.0 (1)}{173.25 (0.87)(0.85)} = 0.096 + 0.445 = 0.541$
>
> > [!success] Answer
> > $F.S. = 1/0.541 = 1.85$

## 6. Combined variable normal and shear stress

A shaft under fluctuating bending and fluctuating torque needs both effects in one check. Khurmi turns each Soderberg relation into an **equivalent steady stress** by multiplying through by the yield strength: *(Khurmi Ch. 6, pp. 209-210)*

$$\sigma_{ne} = \sigma_m + \sigma_v\,\frac{\sigma_y\,K_f}{\sigma_{e}\,K_{sur}\,K_{sz}} \qquad \tau_{es} = \tau_m + \tau_v\,\frac{\tau_y\,K_{fs}}{\tau_e\,K_{sur}\,K_{sz}}$$

With reversed axial load as well, $\sigma_{ne} = \sigma_{neb} + \sigma_{nea}$, each with its own endurance limit and $K_f$. The two equivalent stresses are then combined by a static theory of failure:

| Material | Theory | Design equation |
|---|---|---|
| Ductile | Maximum shear stress | $\tau_{es(\max)} = \dfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \dfrac{\tau_y}{F.S.}$ |
| Brittle | Maximum normal stress | $\sigma_{ne(\max)} = \dfrac{\sigma_{ne}}{2} + \dfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \dfrac{\sigma_y}{F.S.}$ |

> [!example] Worked Example 9. Shaft under fluctuating bending and torsion (Khurmi Example 6.13)
> A hot-rolled steel shaft carries a torque from 330 N·m clockwise to 110 N·m counterclockwise, and a bending moment at the critical section from 440 N·m to $-220$ N·m. No keyway. $\sigma_u = 550$ MPa, $\sigma_y = 410$ MPa, $\sigma_e = 0.5\,\sigma_u$, $F.S. = 2$, $K_{sz} = 0.85$, $K_{sur} = 0.62$. Find the diameter. *(Khurmi Ch. 6, pp. 213-214)*
>
> **Basis.** $\tau_e = 0.55\,\sigma_e = 151.25$ MPa; $\tau_y = 0.5\,\sigma_y = 205$ MPa; $K_f = K_{fs} = 1$. SI units, $d$ in metres.
>
> **Torque**
>
> $T_m = (330 - 110)/2 = 110\ \text{N·m}$; $T_v = (330 + 110)/2 = 220\ \text{N·m}$
>
> $\tau_m = 16 (110)/(\pi d^3) = 560.2/d^3$; $\tau_v = 16 (220)/(\pi d^3) = 1120.5/d^3$
>
> **Equivalent shear stress**
>
> $\tau_{es} = \dfrac{560.2}{d^3} + \dfrac{1120.5}{d^3} \cdot \dfrac{205}{151.25 (0.62)(0.85)} = \dfrac{560.2 + 2881.8}{d^3} = \dfrac{3442}{d^3}$
>
> **Bending moment**
>
> $M_m = (440 - 220)/2 = 110\ \text{N·m}$; $M_v = (440 + 220)/2 = 330\ \text{N·m}$
>
> $\sigma_m = 32 (110)/(\pi d^3) = 1120.5/d^3$; $\sigma_v = 32 (330)/(\pi d^3) = 3361.4/d^3$
>
> **Equivalent normal stress**
>
> $\sigma_{ne} = \dfrac{1120.5}{d^3} + \dfrac{3361.4}{d^3} \cdot \dfrac{410}{275 (0.62)(0.85)} = \dfrac{1120.5 + 9509.6}{d^3} = \dfrac{10\,630}{d^3}$
>
> **Maximum shear stress theory**
>
> $\dfrac{205 \times 10^6}{2} = \dfrac{1}{2}\sqrt{\left(\dfrac{10\,630}{d^3}\right)^2 + 4\left(\dfrac{3442}{d^3}\right)^2}$
>
> $205 \times 10^6\,d^3 = 12\,664$
>
> $d^3 = 6.178 \times 10^{-5}\ \text{m}^3$
>
> > [!success] Answer
> > $d = 0.0395$ m = 39.5 mm; use 40 mm.

> [!example] Worked Example 10. Keyed shaft, fluctuating bending and torque (Khurmi Example 6.14)
> A pulley is keyed to a shaft midway between two bearings. Cold-drawn steel, $\sigma_u = 550$ MPa, $\sigma_y = 400$ MPa. Bending moment at the pulley varies from $-150$ to $+400$ N·m; torque from $-50$ to $+150$ N·m. Keyway factors 1.6 in bending, 1.3 in torsion. $F.S. = 1.5$; load factors 1.0 in bending, 0.6 in torsion; $K_{sz} = 0.85$; $K_{sur} = 0.88$. Find $d$ for indefinite life. *(Khurmi Ch. 6, pp. 214-216)*
>
> **Basis.** $\sigma_e = 0.5\,\sigma_u = 275$ MPa; $\tau_e = 0.6 (275) = 165$ MPa; $\tau_y = 0.5\,\sigma_y = 200$ MPa. $d$ in mm.
>
> **Bending**
>
> $M_m = 125\ \text{N·m}$; $M_v = 275\ \text{N·m}$
>
> $\sigma_m = 1.273 \times 10^6/d^3$; $\sigma_v = 2.801 \times 10^6/d^3$
>
> $\sigma_{ne} = \dfrac{1.273 \times 10^6}{d^3} + \dfrac{2.801 \times 10^6}{d^3} \cdot \dfrac{400 (1.6)}{275 (0.88)(0.85)} = \dfrac{9.987 \times 10^6}{d^3}$
>
> **Torsion**
>
> $T_m = 50\ \text{N·m}$; $T_v = 100\ \text{N·m}$
>
> $\tau_m = 0.2546 \times 10^6/d^3$; $\tau_v = 0.5093 \times 10^6/d^3$
>
> $\tau_{es} = \dfrac{0.2546 \times 10^6}{d^3} + \dfrac{0.5093 \times 10^6}{d^3} \cdot \dfrac{200 (1.3)}{165 (0.88)(0.85)} = \dfrac{1.328 \times 10^6}{d^3}$
>
> **Maximum shear stress theory**
>
> $\dfrac{200}{1.5} = \dfrac{1}{2}\sqrt{(9.987 \times 10^6)^2 + 4(1.328 \times 10^6)^2}\,\dfrac{1}{d^3} = \dfrac{5.167 \times 10^6}{d^3}$
>
> $d^3 = 38\,752\ \text{mm}^3$
>
> > [!success] Answer
> > $d = 33.8$ mm; use 35 mm.

The stepped cantilever of Example 6.12 adds a reversed axial load to the bending: its two equivalent normal stresses are added at the fillet before the theory of failure is applied. *(Khurmi Ch. 6, pp. 210-213)*

![[14.8-09-example-stepped-cantilever.png|420]]
*Stepped cantilever of Example 6.12: axial load −150 to +450 N and end load 80 N up to 120 N down; the fillet at A is the critical point. Khurmi Fig. 6.19, p. 211.*

## 7. Self-checks

> [!question]- 1. A shaft has a tensile mean stress of 80 MPa and a variable stress of 60 MPa. If the mean stress became compressive, −80 MPa, would the Soderberg equation predict a higher or lower factor of safety, and is that what tests show?
> > [!success]- Answer
> > Taken literally, a negative $\sigma_m/\sigma_y$ raises the factor of safety. Tests show that a compressive mean stress has little effect on fatigue failure, so designers usually just drop the mean term (use the variable stress alone) rather than take credit for it.

> [!question]- 2. Why is $K_f$ applied to the variable stress but not to the mean stress for a ductile part?
> > [!success]- Answer
> > Under steady load, a ductile material yields locally at the notch root and the peak relaxes; the mean stress behaves like a static stress. The fatigue crack is driven by the alternating part, which local yielding cannot relieve. For a brittle part, $K_t$ goes on the mean stress as well.

> [!question]- 3. A part has $K_t = 2.2$ and a notch sensitivity of 0. What fatigue factor applies?
> > [!success]- Answer
> > $K_f = 1 + 0 (2.2 - 1) = 1$: the notch does not reduce the fatigue strength at all.

> [!question]- 4. Two steels have ultimate strengths of 600 and 1200 MPa. Both will be used as forged. Will the stronger steel double the endurance limit?
> > [!success]- Answer
> > No. Khurmi Fig. 6.4 shows the as-forged curve nearly flat above about 700 MPa: the forged surface controls the endurance limit. Only a ground or polished surface lets the endurance limit follow $0.5\,\sigma_u$.

> [!question]- 5. Which of the three criteria gives the largest diameter for the same load, and why?
> > [!success]- Answer
> > Soderberg. Its line ends at $\sigma_y$, which is smaller than $\sigma_u$, so its safe region is the smallest and it calls for the most material. Gerber, the parabola to $\sigma_u$, gives the smallest.

> [!question]- 6. A 60 mm shaft and a 30 mm shaft are made of the same steel. Which size factor goes with each by Khurmi's rule?
> > [!success]- Answer
> > 30 mm: 0.85 (above 7.657 mm, up to 50 mm). 60 mm: 0.75 (above 50 mm).

> [!question]- 7. For a repeated load from 0 to 40 kN, what are the mean and variable loads?
> > [!success]- Answer
> > $W_m = W_v = 20$ kN. For repeated loading the mean and variable parts are equal, each half the maximum.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Mean and variable stress from a load range**
- **Spot it:** "varies from ... to ...", "fluctuates between", "reversed".
- **3-Minute Steps:** 1) Keep the signs ($-$ for compression or counterclockwise). 2) $W_m = (W_{\max} + W_{\min})/2$, $W_v = (W_{\max} - W_{\min})/2$. 3) Divide by $A$, $Z$ or $J/c$.
- **Traps & conventions:** a "reversed" load of 180 kN means $\pm 180$ kN, so $W_m = 0$ and $W_v = 180$ kN; forgetting the minus sign on $W_{\min}$ swaps $W_m$ and $W_v$.
- **Sanity check:** $W_m + W_v = W_{\max}$.

**Pattern 2. Size a part by Soderberg or Goodman**
- **Spot it:** "indefinite life", "endurance limit", "yield strength" (Soderberg) or "ultimate strength" (Goodman).
- **3-Minute Steps:** 1) $\sigma_m$, $\sigma_v$ in terms of $d$ (or $t$). 2) Corrected endurance limit $\sigma_e K_{load} K_{sur} K_{sz}$. 3) $1/F.S. = \sigma_m/\sigma_y + K_f\sigma_v/\sigma'_e$. 4) Every term has the same $1/d^2$ or $1/d^3$; add the coefficients and solve.
- **Traps & conventions:** $K_f$ on $\sigma_v$ only (ductile). Axial load factor 0.8 in Khurmi, 0.7 in some problems, and about 0.7 to 0.9 in board references in the Faires and Shigley tradition: use what the problem gives.
- **Sanity check:** Soderberg diameter > Goodman diameter > Gerber diameter.

**Pattern 3. Factor of safety of a given part**
- **Spot it:** diameter and loads given, "find the factor of safety".
- **3-Minute Steps:** 1) Stresses as numbers. 2) $1/F.S.$ = sum of the two ratios. 3) Invert.
- **Traps & conventions:** shear endurance limit $0.55\,\sigma_e$ (Khurmi) against about $0.6\,\sigma_e$ (Faires, used by many Philippine reviewers); shear yield $0.5\,\sigma_y$ (maximum shear theory) against $0.577\,\sigma_y$ (distortion energy).
- **Sanity check:** a factor of safety below 1.2 under fatigue load usually means a step was missed.

**Pattern 4. Maximum stress with stress concentration**
- **Spot it:** hole, fillet, groove, "taking stress concentration into account".
- **3-Minute Steps:** 1) Nominal stress on the **net** area. 2) Ratio $d/b$ or $D/d$ and $r/d$. 3) $K_t$ from the table (interpolate). 4) $\sigma_{\max} = K_t\,\sigma_{\text{nom}}$; under fatigue $K_f = 1 + q(K_t - 1)$.
- **Traps & conventions:** gross area instead of net area; using $K_t$ where $q$ is given.
- **Sanity check:** a small round hole gives $K_t$ close to 3; shoulder fillets give 1.1 to 2.5.

**Pattern 5. Shaft under fluctuating bending and torque**
- **Spot it:** both $M$ and $T$ fluctuate.
- **3-Minute Steps:** 1) $\sigma_{ne} = \sigma_m + \sigma_v\,\sigma_y K_f/\sigma'_e$. 2) $\tau_{es} = \tau_m + \tau_v\,\tau_y K_{fs}/\tau'_e$. 3) $\tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \tau_y/F.S.$ 4) Solve for $d^3$.
- **Traps & conventions:** the moment arm for a stepped cantilever is to the fillet, not to the fixed end.
- **Sanity check:** the bending term usually dominates; the answer is a little larger than a pure-bending design.

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Mean stress | $\sigma_m = (\sigma_{\max} + \sigma_{\min})/2$ | MPa |
| Variable stress | $\sigma_v = (\sigma_{\max} - \sigma_{\min})/2$ | MPa |
| Stress ratio | $R = \sigma_{\min}/\sigma_{\max}$ | $-1$ reversed, $0$ repeated |
| Endurance limit for any $R$ | $\sigma'_e = 3\sigma_e/(2 - R)$ | Khurmi's relation |
| Endurance limit estimates | steel $0.5\sigma_u$; cast steel $0.4\sigma_u$; cast iron $0.35\sigma_u$; non-ferrous $0.3\sigma_u$ | |
| Load factors | $K_b = 1$; $K_a = 0.8$; $K_s = 0.55$ (ductile), $0.8$ (brittle) | |
| Size factor | 1 at 7.657 mm; 0.85 to 50 mm; 0.75 above 50 mm | |
| Corrected endurance limit | $\sigma'_e = \sigma_e K_{load} K_{sur} K_{sz} K_r K_t K_i$ | |
| Fatigue factor of safety | $F.S. = \sigma_e/\sigma_d$ | |
| Theoretical SCF | $K_t = \sigma_{\max}/\sigma_{\text{nom}}$ | net area |
| Elliptical hole | $K_t = 1 + 2a/b$; circle $K_t = 3$ | $a$ across the load |
| Notch | $\sigma_{\max} = \sigma(1 + 2\sqrt{a/r})$ | $a$ depth, $r$ root radius |
| Fatigue SCF | $K_f = 1 + q(K_t - 1)$; $K_{fs} = 1 + q(K_{ts} - 1)$ | $0 \le q \le 1$ |
| Gerber | $1/F.S. = (\sigma_m/\sigma_u)^2 F.S. + \sigma_v/\sigma_e$ | |
| Goodman | $1/F.S. = \sigma_m/\sigma_u + K_f\sigma_v/\sigma'_e$ | |
| Goodman, two factors of safety | $K_f\sigma_v/[\sigma_e/(F.S.)_e] + \sigma_m/[\sigma_u/(F.S.)_u] = 1$ | |
| Soderberg | $1/F.S. = \sigma_m/\sigma_y + K_f\sigma_v/\sigma'_e$ | |
| Brittle material | add $K_t$ to the mean term: $K_t\sigma_m/\sigma_u$ | |
| Shear strengths | $\tau_u = 0.8\sigma_u$; $\tau_e = 0.55\sigma_e$ or $0.8\sigma_e$; $\tau_y = 0.5\sigma_y$ | see Section 5.2 |
| Equivalent normal stress | $\sigma_{ne} = \sigma_m + \sigma_v\,\sigma_y K_f/\sigma'_e$ | |
| Equivalent shear stress | $\tau_{es} = \tau_m + \tau_v\,\tau_y K_{fs}/\tau'_e$ | |
| Ductile, combined | $\tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \tau_y/F.S.$ | |
| Brittle, combined | $\sigma_{ne}/2 + \tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \sigma_y/F.S.$ | |

## Appendix B. Board traps

1. **Sign of $\sigma_{\min}$.** "From $-150$ to $+300$" gives $\sigma_m = 75$, $\sigma_v = 225$; dropping the sign gives 225 and 75.
2. **Reversed load means $\sigma_m = 0$.** Only the variable term remains.
3. **$K_f$ goes on the variable stress only** for ductile materials; $K_t$ also goes on the mean stress for brittle ones.
4. **$K_t$ or $K_f$.** If the notch sensitivity is given, convert: $K_f = 1 + q(K_t - 1)$.
5. **Net area.** A plate with a hole: $(b - d)t$, not $bt$.
6. **Two values of the shear endurance limit** in Khurmi (0.55 and 0.8 of $\sigma_e$); Faires-based reviewers use about $0.6\,s_n$. Use what the problem gives.[^shear-ratios]
7. **Shear yield strength.** Khurmi uses $0.5\,\sigma_y$ (maximum shear stress theory); distortion-energy sources use $0.577\,\sigma_y$.
8. **Axial load factor.** Khurmi text 0.8; his Example 6.7 uses 0.7.
9. **Size factor steps.** 0.85 up to 50 mm, 0.75 above; Shigley-type Marin size factors are a continuous formula and give different values.
10. **Endurance limit is for $10^7$ cycles** of reversed bending on a polished specimen.
11. **Goodman needs $\sigma_u$; Soderberg needs $\sigma_y$.** Mixing them is the most common slip.
12. **Order of results:** Gerber < Goodman < Soderberg in required strength or size.
13. **Surface factor is 1** for a polished specimen and for non-ferrous metals.
14. **Notch sensitivity rises with hardness**; quenched-and-tempered steel is the most sensitive.

## Appendix C. Source index

Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 6. Printed pages are the book's own; the PDF page is 13 higher.

| Printed page | Book content | Pack section |
|---|---|---|
| 181 | 6.1 Introduction; 6.2 reversed stresses; Fig. 6.1 | 1 |
| 182 | Notes on fluctuating, repeated, alternating stress; 6.3 fatigue; Fig. 6.2 | 1, 2 |
| 183 | Rotating-beam test; endurance limit; mean, variable stress, $R$ | 1.1, 2 |
| 184 | 6.4 load factor; 6.5 surface finish factor; Fig. 6.3 | 3.1, 3.2 |
| 185 | 6.6 size factor; 6.7 other factors | 3.2 |
| 186 | 6.8 endurance limit against $\sigma_u$; Fig. 6.4; 6.9 factor of safety; Example 6.1 | 3.3, 3.4 |
| 187 | Example 6.1 end; 6.10 to 6.12 stress concentration; Fig. 6.5 | 3.4, 4.1, 4.2 |
| 188 | Holes and notches; Figs. 6.6, 6.7; 6.13 begins | 4.2 |
| 189 | Figs. 6.8 to 6.11, ways of reducing stress concentration | 4.3 |
| 190 | 6.14 design rules; Fig. 6.12; Tables 6.1, 6.2 | 4.3, 4.4 |
| 191 | Tables 6.3, 6.4 | 4.4 |
| 192-193 | Tables 6.5 to 6.8 | 4.4 (read the same way; not reproduced) |
| 194 | Example 6.2; Fig. 6.13 | 4.4 |
| 195 | 6.16 fatigue SCF; 6.17 notch sensitivity; Fig. 6.14 | 4.5 |
| 196 | 6.18 combined steady and variable stress; Fig. 6.15 | 5.1 |
| 197-198 | 6.19 Gerber; 6.20 Goodman; Fig. 6.16 | 5.1, 5.2 |
| 199 | Brittle materials, axial and torsional forms | 5.2 |
| 200 | 6.21 Soderberg; Fig. 6.17 | 5.1, 5.2 |
| 201 | Example 6.3 | 5.3 |
| 202-203 | Examples 6.4, 6.5, 6.6 | 5.3 |
| 204 | Example 6.7 | 5.3 |
| 205-206 | Example 6.8 (rotating beam, Goodman and Soderberg) | not used (same method as Examples 6.5 to 6.7) |
| 206-207 | Example 6.9 | 5.3 |
| 207-209 | Examples 6.10, 6.11 (beams, maximum load) | not used (same method) |
| 209-210 | 6.22 combined variable normal and shear stress | 6 |
| 210-213 | Example 6.12; Fig. 6.19 | 6 (figure and summary) |
| 213-214 | Example 6.13 | 6 |
| 214-216 | Example 6.14 | 6 |
| 216-219 | 6.23 Soderberg in factor-of-safety form; Example 6.15 (blower shaft) | not used (rearrangement of Section 5.1) |
| 220-223 | Exercises, questions, objective questions | not used (chapter-end questions) |

[^ex64]: Khurmi prints $1100/d^2 = 1 - 2860/d^2$ and $d = 62.9$ mm. Recomputing his own mean and variable stresses ($446 \times 10^3/d^2$ and $191 \times 10^3/d^2$) with his factors gives $1733/d^2$ and $1801/d^2$, so $d^2 = 3534$ mm² and $d = 59.4$ mm. The printed coefficients do not follow from the stated data. *(Khurmi Ch. 6, pp. 202-203)*

[^shear-ratios]: Faires, *Design of Machine Elements*, the reference behind many Philippine board problems, takes the shear endurance limit as about 0.6 of the reversed-bending endurance limit and the shear yield strength as about 0.6 of the tensile yield strength. Khurmi's 0.55 and 0.5 are close but not equal; a board answer computed with one set differs from the other in the second or third digit.
