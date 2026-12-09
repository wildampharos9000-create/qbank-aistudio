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
needs:
  - "[[Introduction to Machine Design]]"
---
# Variable Stresses and Fatigue

> [!abstract] Overview
> - **Section 1** names the four kinds of time-varying stress and splits any cycle into a steady mean part and a reversing variable part.
> - **Section 2** explains the physical mechanism of fatigue fracture and defines the endurance limit from the rotating-beam test.
> - **Section 3** corrects the laboratory endurance limit for load type, surface finish, and part size, and links it to ultimate tensile strength (Worked Example 1).
> - **Section 4** develops stress concentration from holes and fillets through $K_t$ tables, notch sensitivity $q$, and fatigue factor $K_f$ (Worked Example 2).
> - **Section 5** combines steady and variable stresses using the Gerber, Goodman, and Soderberg criteria for axial, bending, and torsional loads (Worked Examples 3 to 8).
> - **Section 6** combines simultaneous variable normal and variable shear stresses into equivalent steady stresses for shaft and cantilever design (Worked Examples 9 and 10).
> - **Section 7** tests the mechanisms with eight folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 6 (*Variable Stresses in Machine Parts*, pp. 181-223), cited as *(Khurmi Ch. 6, p. n)* with the book's printed page numbers. Example numbers are the book's own.

**How to read this pack.** Sections 1 to 4 build the physical picture and supply every modifying factor a problem needs. Sections 5 and 6 carry the design math: one governing interaction equation, written in three forms, with the fatigue stress concentration factor placed on the variable stress only for ductile parts.

**Assumed background.** Direct, bending, and torsional stress formulas, the basic S-N curve, and the distinction between ferrous and non-ferrous steels come from [[Introduction to Machine Design]]. Principal stresses, maximum shear stress, and static failure theories come from [[Stress and Strain Transformation]] (via [[Introduction to Machine Design]]). This pack feeds directly into [[Shaft Design]], [[Mechanical Springs]], [[Spur Gears]], and [[Rolling Contact Bearings]]. The related question-bank topic is [[Design stress, factor of safety & fatigue]].

## 1. Kinds of variable stress

Picture a horizontal steel axle carrying a loaded railway wheel or a power-transmission shaft supporting a heavy belt pulley between two bearings. The downward load $W$ never changes direction, yet the shaft rotates at hundreds of revolutions per minute. A fibre on the top surface is pushed into compression as the shaft sags downward; half a turn later that same fibre has rotated to the bottom and is pulled into tension. **Most machine parts (axles, shafts, crankshafts, connecting rods, springs, and gear teeth) carry loads that vary with time**, called variable, alternating, fluctuating, or fatigue loads. *(Khurmi Ch. 6, pp. 181-182)*

![[14.8-01-rotating-beam-reversed-stress.webp|420]]
*Rotating beam: fibres A and B exchange compression and tension every half turn. Khurmi Fig. 6.1, p. 182.*

Static design checks only whether the peak stress stays below yield or ultimate strength. Under cyclic loading, a part can snap cleanly even when its highest stress is half its yield strength, because the repeated reversal of stress drives microscopic damage every cycle. Four named stress cycles appear in design problems:

| Name | How the stress varies | Example of $\sigma_{\min}$ and $\sigma_{\max}$ |
|---|---|---|
| **Completely reversed (cyclic)** | From a compressive value to the **same** tensile value | $-100$ to $+100\text{ MPa}$ |
| **Fluctuating** | Between two values **of the same sign** | $+40$ to $+120\text{ MPa}$ |
| **Repeated** | From **zero** to a maximum | $0$ to $+120\text{ MPa}$ |
| **Alternating** | Between two values **of opposite sign**, unequal | $-50$ to $+150\text{ MPa}$ |

*(Khurmi Ch. 6, p. 182)*

### 1.1 Mean stress, variable stress and stress ratio

A real stress cycle rarely sits symmetrically around zero. Rather than inventing a separate test for every possible combination of $\sigma_{\min}$ and $\sigma_{\max}$, engineers decompose any cycle into two simpler pieces: **a steady (mean) stress $\sigma_m$ with a completely reversed (variable) stress $\sigma_v$ laid on top of it**. The mean part behaves like a static load, while the variable part drives the cyclic reversal. *(Khurmi Ch. 6, p. 183)*

$$\sigma_m = \frac{\sigma_{\max} + \sigma_{\min}}{2} \qquad \sigma_v = \frac{\sigma_{\max} - \sigma_{\min}}{2}$$

> [!note] Notation link to [[Introduction to Machine Design]]
> [[Introduction to Machine Design]] (Section 8) uses Mallare and Shigley notation: $\sigma_a$ for alternating stress and $S_e$ for endurance limit. Khurmi uses $\sigma_v$ (variable stress) and $\sigma_e$ (endurance limit). They denote the exact same physical quantities: $\sigma_v \equiv \sigma_a$ and $\sigma_e \equiv S_e$.

> [!info] Variable stress
> The **variable stress** $\sigma_v$, also called the alternating stress, stress amplitude, or reversed stress component, is half the total range of the stress cycle.
>
> Formula: $\sigma_v = (\sigma_{\max} - \sigma_{\min})/2$
>
> Units: $\text{MPa}$ ($\text{ksi}$)
>
> Example: $\sigma_{\max} = +300\text{ MPa}$, $\sigma_{\min} = -150\text{ MPa}$ gives $\sigma_m = 75\text{ MPa}$ and $\sigma_v = 225\text{ MPa}$.
>
> *(Khurmi Ch. 6, p. 183)*

The **stress ratio** is $R = \sigma_{\min}/\sigma_{\max}$, with tension positive and compression negative. Completely reversed stress has $R = -1$; repeated stress has $R = 0$, for which $\sigma_m = \sigma_v = \sigma_{\max}/2$. Because $\sigma_{\min} \le \sigma_{\max}$, $R$ cannot exceed $1$ (a static load has $R = 1$). Khurmi also quotes an approximate endurance limit for any stress ratio $R$: *(Khurmi Ch. 6, p. 183)*

$$\sigma'_e = \frac{3\sigma_e}{2 - R}$$

> [!tip] Quick fact
> - Tension is positive and compression is negative: always keep the minus sign on $\sigma_{\min}$ when computing $\sigma_m$ and $\sigma_v$.
> - **Completely reversed** ($R = -1$): $\sigma_m = 0$, $\sigma_v = \sigma_{\max}$.
> - **Repeated** ($R = 0$): $\sigma_m = \sigma_v = \sigma_{\max}/2$.
> - Quick check: $\sigma_m + \sigma_v = \sigma_{\max}$ and $\sigma_m - \sigma_v = \sigma_{\min}$.

## 2. Fatigue and the endurance limit

Examine the broken end of a failed automotive axle or pump shaft and you see two distinct textures on the fracture face. One region is smooth and velvety, often marked with faint curved "beach marks" radiating from a scratch, fillet, or keyway corner: that is where a microscopic crack opened and advanced a fraction of a micron on each load cycle. The remaining region is coarse and granular: once the crack shrank the intact cross-section until it could no longer carry a single working load, the shaft snapped abruptly without necking or warning.

> [!info] Fatigue
> **Fatigue** is the progressive failure of a material under repeated or fluctuating stresses **at stress levels below the yield point**. It starts as a microscopic crack at a surface or internal defect, grows slightly with every load cycle, and ends in sudden brittle-looking fracture.
>
> Fatigue life depends on the size of the part, the relative magnitudes of the steady and variable loads, surface condition, and the number of stress reversals.
>
> *(Khurmi Ch. 6, p. 182)*

**The rotating-beam test.** To measure a material's clean baseline resistance to cyclic stress, a standard round specimen ($7.657\text{ mm}$ diameter at the reduced waist) is mirror-polished to eliminate surface scratches and spun in a rotating-beam machine under constant bending moment. Every surface fibre experiences completely reversed bending stress ($R = -1$). Several identical specimens are tested at progressively lower stress levels, recording the cycles to failure $N$ at each level to plot the **stress against number of cycles (S-N) curve**. *(Khurmi Ch. 6, p. 183)*

![[14.8-02-time-stress-diagrams.webp|560]]
*Standard rotating-beam specimen, completely reversed stress, S-N curve with the endurance limit, repeated stress, and fluctuating stress. Khurmi Fig. 6.2, p. 182.*

For steels, the S-N curve slopes downward as stress falls and then turns horizontal at a distinct knee. Below that horizontal stress level, microscopic cracks do not propagate and the specimen survives indefinitely.

> [!info] Endurance limit
> The **endurance limit** (or fatigue limit) $\sigma_e$ is the **maximum completely reversed bending stress that a mirror-polished standard specimen can withstand for an infinite number of cycles**, taken in practice as $10^7$ cycles.
>
> Khurmi reserves *endurance limit* for standard reversed bending; for other load types or real machine parts under service conditions, the corrected value is called the **endurance strength**.
>
> *(Khurmi Ch. 6, p. 183)*

> [!note] Ferrous against non-ferrous metals
> As introduced in [[Introduction to Machine Design]] (Section 8.1), the horizontal knee of the S-N curve is characteristic of steels and titanium. Aluminium and copper alloys have no true endurance limit: their S-N curve keeps sloping downward, so design uses a finite-life **fatigue strength** quoted at a stated cycle count (typically $5 \times 10^8$ cycles). This distinction is standard engineering practice added alongside the chapter.

> [!tip] Quick fact
> - Standard endurance limit $\sigma_e$ is defined for **$10^7$ cycles** of **completely reversed bending** ($R = -1$) on a **mirror-polished $7.657\text{ mm}$** specimen.
> - Fatigue failure occurs **below the yield strength** and gives little or no visible plastic deformation before fracture.

## 3. Correcting the endurance limit

A real crankshaft, connecting rod, or gearbox shaft is larger than $7.657\text{ mm}$, has a machined or forged surface instead of a mirror polish, and may carry axial pull or torsion instead of pure bending. Every departure from the ideal laboratory specimen lowers the stress at which a crack starts. Designers account for these real-world penalties by multiplying the laboratory endurance limit $\sigma_e$ by a chain of modifying factors, each $\le 1$.

### 3.1 Load factor

The rotating-beam test loads the specimen in pure bending, where only the thin outer skin sees the peak stress while the core stays lightly stressed and helps restrain crack initiation. Under **reversed axial load**, 100% of the cross-section experiences the full peak stress simultaneously, and even tiny load eccentricity adds bending, so fatigue strength drops by 20%. Under **reversed torsion**, failure is governed by shear rather than normal stress, cutting the endurance limit nearly in half for ductile steels. *(Khurmi Ch. 6, p. 184)*

| Loading | Load factor | Endurance limit |
|---|---|---|
| Reversed (rotating) bending | $K_b = 1$ | $\sigma_{eb} = \sigma_e$ |
| Reversed axial | $K_a = 0.8$ | $\sigma_{ea} = 0.8\,\sigma_e$ |
| Reversed torsion or shear | $K_s = 0.55$ (ductile), $0.8$ (brittle) | $\tau_e = K_s\,\sigma_e$ |

*(Khurmi Ch. 6, p. 184)*

### 3.2 Surface finish factor and size factor

**Surface finish factor ($K_{sur}$).** Fatigue cracks almost always start at the free surface, where bending and torsional stresses peak and microscopic tool marks act as built-in notches. A mirror-polished surface has $K_{sur} = 1$. Rougher finishes (ground, machined, hot-rolled, as-forged) lower $K_{sur}$ progressively, and the drop is steeper for higher-strength steels because harder steels are more notch-sensitive. For non-ferrous metals, Khurmi takes $K_{sur} = 1$. *(Khurmi Ch. 6, pp. 184-185)*

![[14.8-02b-surface-finish-factor.webp|480]]
*Surface finish factor $K_{sur}$ against tensile strength for mirror-polished, ground, machined, hot-rolled, and as-forged steel surfaces. Khurmi Fig. 6.3, p. 184.*

**Size factor ($K_{sz}$).** A larger shaft exposes a bigger volume of highly stressed metal near the outer skin and has a gentler stress gradient across its radius. Statistically, more stressed volume means a higher probability of encountering a microscopic inclusion or grain-boundary flaw that nucleates a crack. *(Khurmi Ch. 6, p. 185)*

| Diameter $d$ | Size factor $K_{sz}$ |
|---|---|
| $d = 7.657\text{ mm}$ (standard specimen) | $1.0$ |
| $7.657 < d \le 50\text{ mm}$ | $0.85$ |
| $d > 50\text{ mm}$ | $0.75$ |

*(Khurmi Ch. 6, p. 185)*

**Other modifying factors.** Reliability ($K_r$), operating temperature ($K_t$), and impact ($K_i$) further reduce the limit when severe service conditions apply. Any modifying factor not stated in a problem is taken as $1$. Combining all factors gives the corrected endurance limit for reversed bending: *(Khurmi Ch. 6, p. 185)*

$$\sigma'_e = \sigma_{eb}\,K_{sur}\,K_{sz}\,K_r\,K_t\,K_i$$

Replace $\sigma_{eb}$ with $\sigma_{ea}$ for axial loading or $\tau_e$ for torsional loading.

### 3.3 Endurance limit from the ultimate strength

Running a full S-N test takes weeks and destroys multiple specimens. When fatigue test data are unavailable, the laboratory endurance limit is estimated directly from the static ultimate tensile strength $\sigma_u$: *(Khurmi Ch. 6, p. 186)*

| Material | Estimated $\sigma_e$ |
|---|---|
| Steel | $0.5\,\sigma_u$ |
| Cast steel | $0.4\,\sigma_u$ |
| Cast iron | $0.35\,\sigma_u$ |
| Non-ferrous metals and alloys | $0.3\,\sigma_u$ |

*(Khurmi Ch. 6, p. 186)*

For steel, Khurmi also notes the rough band $\sigma_e \approx 0.8\text{ to }0.9\,\sigma_y$.

![[14.8-03-endurance-limit-vs-uts.webp|480]]
*Endurance limit of steel against ultimate tensile strength for ground, machined, hot-rolled, and as-forged surfaces. Khurmi Fig. 6.4, p. 186.*

Look closely at the slope of the four curves above $700\text{ MPa}$: **the ground curve keeps climbing with $\sigma_u$, while the as-forged curve flattens almost completely**. Paying for a $1200\text{ MPa}$ alloy steel buys almost no extra fatigue resistance if you leave the surface as-forged or hot-rolled, because surface decarburization and forging scale initiate cracks at nearly the same stress as in a $600\text{ MPa}$ steel. High-strength steels only pay off in fatigue when paired with a ground or polished finish.

### 3.4 Factor of safety for fatigue

Under static loading, design stress is based on yield or ultimate strength. Under completely reversed fatigue loading, **the corrected endurance limit is the failure criterion**: *(Khurmi Ch. 6, p. 186)*

$$F.S. = \frac{\sigma'_e}{\sigma_d} \qquad \text{or} \qquad \sigma_d = \frac{\sigma'_e}{F.S.}$$

> [!tip] Quick fact
> - **Steel endurance estimate:** $\sigma_e = 0.5\,\sigma_u$ (cast steel $0.4\,\sigma_u$, cast iron $0.35\,\sigma_u$, non-ferrous $0.3\,\sigma_u$).
> - **Khurmi load factors:** bending $K_b = 1$, axial $K_a = 0.8$, torsion $K_s = 0.55$ (ductile) or $0.8$ (brittle).
> - **Khurmi size factor steps:** $1.0$ at $7.657\text{ mm}$, $0.85$ for $d \le 50\text{ mm}$, $0.75$ for $d > 50\text{ mm}$.
> - **Surface finish:** $K_{sur} = 1$ for mirror-polished steel and for non-ferrous metals; high-strength steels lose the most fatigue strength from rough surfaces.

> [!example] Worked Example 1. Design stress for a piston rod (Khurmi Example 6.1)
> Determine the design stress for a piston rod where the load is completely reversed. The surface of the rod is ground and the surface finish factor is $0.9$. There is no stress concentration. The load is predictable and the factor of safety is $2$. *(Khurmi Ch. 6, pp. 186-187)*
>
> **Basis.** A piston rod carries reversed axial tension and compression: $K_a = 0.8$. Unstated factors ($K_{sz}$, $K_r$, $K_t$, $K_i$) are taken as $1$.
>
> **Endurance limit for reversed axial load**
>
> $\sigma_{ea} = \sigma_e\,K_a\,K_{sur}$
>
> $\sigma_{ea} = \sigma_e (0.8)(0.9) = 0.72\,\sigma_e$
>
> **Design stress**
>
> $\sigma_d = \dfrac{\sigma_{ea}}{F.S.} = \dfrac{0.72\,\sigma_e}{2} = 0.36\,\sigma_e$
>
> > [!success] Answer
> > $\sigma_d = 0.36\,\sigma_e$

## 4. Stress concentration

### 4.1 Physical mechanism

Real machine shafts and plates cannot be smooth uniform cylinders. They need stepped shoulders to locate ball bearings, oil holes for lubrication, keyways to lock pulleys, and threaded ends for retaining nuts. Wherever the cross-section changes abruptly, internal force paths that previously ran straight and parallel must bend sharply around the cutout or step. Just as water accelerates around a sharp bridge pier, stress crowds tightly against the root of a fillet, hole edge, or notch, reaching two to three times the average stress calculated by $P/A$ or $Mc/I$.

> [!info] Stress concentration
> **Stress concentration** is the localized spike of stress immediately adjacent to an **abrupt change of cross-section** such as a fillet, notch, hole, keyway, spline, or surface scratch. The peak stress occurs right on the boundary of the discontinuity and acts parallel to that boundary.
>
> *(Khurmi Ch. 6, p. 187)*

> [!info] Theoretical (form) stress concentration factor
> $$K_t = \frac{\text{maximum stress}}{\text{nominal stress}} = \frac{\sigma_{\max}}{\sigma_{\text{nom}}}$$
>
> The nominal stress $\sigma_{\text{nom}}$ is always computed on the **net** cross-sectional area at the discontinuity. $K_t$ depends strictly on part geometry and loading mode, not on the material.
>
> *(Khurmi Ch. 6, p. 187)*

**Why static load and cyclic load behave differently at a notch** *(Khurmi Ch. 6, p. 187)*:

- **Static load, ductile material:** When the tiny zone at the notch root reaches $\sigma_y$, it yields plastically and flows slightly without cracking. That local yielding blunts the spike and shifts excess load onto neighboring fibres, so static stress concentration in ductile metals is rarely dangerous.
- **Static load, brittle material:** Cast iron and hardened glass-like alloys cannot yield plastically. As soon as $K_t\,\sigma_{\text{nom}}$ reaches $\sigma_u$ at the corner, a crack snaps through the section, so generous fillets are mandatory even under static loads.
- **Cyclic load, all materials (including ductile):** Local yielding does not save a ductile shaft from fatigue. Repeated micro-plastic straining at the notch root initiates a fatigue crack wherever the local alternating stress exceeds the endurance limit, so stress concentration is **always critical under cyclic loading**.

### 4.2 Holes and notches

Elasticity theory gives a closed-form result for an elliptical hole in a wide plate under uniform tension, with half-width $a$ perpendicular to the load and half-height $b$ parallel to the load: *(Khurmi Ch. 6, pp. 187-188)*

$$\sigma_{\max} = \sigma\left(1 + \frac{2a}{b}\right) \qquad K_t = 1 + \frac{2a}{b}$$

- **Circular hole ($a = b$):** $K_t = 1 + 2(1) = 3$. A small round oil hole triples the local tensile stress at its edges.
- **Ellipse perpendicular to the load ($a/b$ large):** Approaches a transverse crack; $K_t$ grows without bound.
- **Slit parallel to the load ($a/b$ small):** Force lines barely detour, so $K_t$ stays close to $1$.

For a surface notch of depth $a$ and root radius $r$, the same geometry yields $\sigma_{\max} = \sigma(1 + 2\sqrt{a/r})$. *(Khurmi Ch. 6, p. 188)*

![[14.8-04-elliptical-hole-stress.webp|520]]
*Stress at holes in a plate under tension: $a/b = 2$ gives $5\sigma$, $a/b = 1/2$ gives $2\sigma$, and a circular hole gives $3\sigma$. Khurmi Fig. 6.6, p. 188.*

> [!tip] Quick fact
> - Small circular hole in a wide plate under tension: **$K_t = 3$**.
> - Always compute $\sigma_{\text{nom}}$ on the **net area** (for a plate with a hole, $A = (b - d)t$, never $bt$).

### 4.3 Reducing stress concentration

Viewing internal forces as smooth **stress flow lines** explains every practical geometric remedy. At a sharp $90^\circ$ shaft step, the flow lines make a sudden right-angle turn and crowd at the inner corner. Adding a generous fillet lets the lines curve smoothly. When a ball bearing must seat flush against a square shoulder so an external fillet is impossible, machining a small **undercut (relief groove)** into the shoulder or adjacent shaft wall guides the flow lines gently into the smaller diameter without crowding. *(Khurmi Ch. 6, p. 189)*

![[14.8-10-stress-flow-lines.webp|520]]
*Stress flow lines: (a) sharp step, poor; (b) fillet, good; (c) and (d) preferred forms with relief notches. Khurmi Fig. 6.8, p. 189.*

![[14.8-05-shoulder-fillet-remedies.webp|520]]
*Shaft shoulders in bending: (a) sharp corner, poor; (b) fillet, good; (c) preferred relief groove for bearing seating. Khurmi Fig. 6.9, p. 189.*

**Design rules to prevent fatigue failure and why each works** *(Khurmi Ch. 6, p. 190)*:

1. **Change cross-sections as gradually as possible** so stress flow lines never crowd.
2. **Avoid holes, notches, and keyways** in high-bending zones whenever possible.
3. **Add fillets or relief grooves** where a geometric step or mating shoulder is unavoidable.
4. **Protect the part from corrosion**, because microscopic corrosion pits act as sharp notches while chemical attack accelerates crack growth (corrosion fatigue).
5. **Specify a smooth surface finish** (grinding or polishing) in critical sections to remove machining tool marks.
6. **Choose a material with high fatigue strength** suited to the required surface finish.
7. **Induce residual compressive stress in the surface** (shot peening, cold rolling, nitriding, or carburizing). Because fatigue cracks only open and grow under **tension**, a pre-compressed skin forces the applied tensile stress to overcome the residual compression before the surface experiences net tension.

### 4.4 Tables of $K_t$

Khurmi tabulates $K_t$ for eight standard geometries in Tables 6.1 to 6.8. The two tables used in Worked Example 2 are reproduced below; the remaining tables (shoulder fillets in bending and torsion, grooved shafts) are read the same way from $D/d$ and $r/d$. *(Khurmi Ch. 6, pp. 190-193)*

**Table 6.1. Plate with a central hole of diameter $d$ and width $b$, in tension**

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

*Columns $0.18$, $0.22$, and $0.28$ and rows $1.02$ and $1.15$ are omitted here; they appear in Khurmi Table 6.3, p. 191.*

> [!example] Worked Example 2. Plate with a hole and a stepped shaft (Khurmi Example 6.2)
> Find the maximum stress, taking stress concentration into account: (1) a rectangular plate $60\text{ mm} \times 10\text{ mm}$ with a $12\text{ mm}$ hole, under a tensile load of $12\text{ kN}$; (2) a stepped shaft with $D = 50\text{ mm}$, $d = 25\text{ mm}$, and fillet radius $r = 5\text{ mm}$, under a tensile load of $12\text{ kN}$. *(Khurmi Ch. 6, p. 194)*
>
> ![[14.8-08-example-plate-and-stepped-shaft.webp|480]]
> *Plate with central hole and stepped shaft in tension. Khurmi Fig. 6.13, p. 194.*
>
> **Case 1. Net area and nominal stress**
>
> $A = (b - d)\,t = (60 - 12)(10) = 480\text{ mm}^2$
>
> $\sigma_{\text{nom}} = \dfrac{W}{A} = \dfrac{12\,000\text{ N}}{480\text{ mm}^2} = 25\text{ MPa}$
>
> **Factor from Table 6.1**
>
> $d/b = 12/60 = 0.20 \implies K_t = 2.50$
>
> **Maximum stress**
>
> $\sigma_{\max} = K_t\,\sigma_{\text{nom}} = 2.50 \times 25\text{ MPa} = 62.5\text{ MPa}$
>
> **Case 2. Nominal stress on the smaller diameter**
>
> $A = \dfrac{\pi}{4}(25\text{ mm})^2 = 490.9\text{ mm}^2$
>
> $\sigma_{\text{nom}} = \dfrac{12\,000\text{ N}}{490.9\text{ mm}^2} = 24.45\text{ MPa}$
>
> **Factor from Table 6.3**
>
> $D/d = 50/25 = 2.00$; $r/d = 5/25 = 0.20 \implies K_t = 1.64$
>
> **Maximum stress**
>
> $\sigma_{\max} = 1.64 \times 24.45\text{ MPa} = 40.1\text{ MPa}$
>
> > [!success] Answer
> > Plate: $\sigma_{\max} = 62.5\text{ MPa}$. Stepped shaft: $\sigma_{\max} = 40.1\text{ MPa}$ (Khurmi rounds to $40\text{ MPa}$).

### 4.5 Fatigue stress concentration factor and notch sensitivity

Fatigue tests on notched bars reveal that a real notch usually hurts less than elastic theory ($K_t$) predicts. Because the peak stress decays rapidly moving inward from a sharp notch root, only a tiny volume of grains experiences the full spike, and ductile grains slightly redistribute the peak. The actual measured drop in endurance limit defines the **fatigue stress concentration factor**: *(Khurmi Ch. 6, p. 195)*

$$K_f = \frac{\text{endurance limit without stress concentration}}{\text{endurance limit with stress concentration}}$$

> [!info] Notch sensitivity
> **Notch sensitivity** $q$ measures the fraction of the theoretical stress increase $(K_t - 1)$ that actually takes effect in fatigue. It depends on the notch root radius (which sets the stress gradient) and on the material's hardness and grain structure. When $q = 0$, the material is completely insensitive to the notch ($K_f = 1$). When $q = 1$, the full theoretical concentration applies ($K_f = K_t$).
>
> Formula: $q = \dfrac{K_f - 1}{K_t - 1}$, rearranged to $K_f = 1 + q(K_t - 1)$ and in shear $K_{fs} = 1 + q(K_{ts} - 1)$
>
> Example: $K_t = 1.44$, $q = 0.9$ gives $K_f = 1 + 0.9(1.44 - 1) = 1.396$.
>
> *(Khurmi Ch. 6, pp. 195-196)*

![[14.8-06-notch-sensitivity.webp|480]]
*Notch sensitivity $q$ against notch radius $r$: quenched-and-tempered steel approaches $q = 1$ at small radii, whereas annealed steel and aluminium alloys require larger radii. Khurmi Fig. 6.14, p. 195.*

> [!tip] Quick fact
> - Always $1 \le K_f \le K_t$. If $K_t = 1$, then $K_f = 1$ regardless of $q$.
> - Hard, fine-grained **quenched-and-tempered steels** have the highest notch sensitivity ($q \to 1$); soft annealed steels and cast iron have lower $q$.
> - Shot peening and cold rolling raise fatigue life by putting the surface in **residual compression**.

## 5. Combined steady and variable stress

### 5.1 The three failure criteria

Most real machine elements do not see purely reversed loading ($\sigma_m = 0$). A suspension coil spring, a preloaded cylinder-head bolt, or a conveyor drive shaft carries a **steady tensile mean stress $\sigma_m$** plus an **oscillating variable stress $\sigma_v$**. Fatigue tests across different $(\sigma_m, \sigma_v)$ combinations show an important physical asymmetry: **a tensile mean stress lowers the allowable variable stress because it pulls microscopic cracks open, while a compressive mean stress presses crack faces closed and hardly reduces fatigue life**. Design therefore focuses on the first quadrant ($\sigma_m \ge 0$, $\sigma_v \ge 0$). *(Khurmi Ch. 6, p. 196)*

Plot $\sigma_v$ on the vertical axis and $\sigma_m$ on the horizontal axis. Two anchor points are already known from basic testing:
- On the vertical axis ($\sigma_m = 0$, pure reversed loading), failure occurs at the endurance limit $\sigma_e$.
- On the horizontal axis ($\sigma_v = 0$, pure static loading), failure occurs at the yield strength $\sigma_y$ (yielding) or ultimate strength $\sigma_u$ (fracture).

Three standard curves connect those anchor points to define the failure boundary: *(Khurmi Ch. 6, pp. 197-200)*

| Criterion | Connects $\sigma_e$ to | Curve shape | Engineering role |
|---|---|---|---|
| **Gerber** (1874) | $\sigma_u$ | Parabola | Fits ductile test data closely, but experimental scatter falls below it, making it less safe for routine design |
| **Goodman** | $\sigma_u$ | Straight line | Conservative design based on ultimate strength; used for ductile or brittle materials |
| **Soderberg** | $\sigma_y$ | Straight line | Conservative design based on yield strength; guarantees no yielding or fatigue in ductile materials (most conservative) |

*(Khurmi Ch. 6, pp. 197-200)*

![[14.8-07-gerber-goodman-soderberg.webp|500]]
*Failure lines on the $\sigma_m$-$\sigma_v$ plane, drawn to scale for $\sigma_e = 250\text{ MPa}$, $\sigma_y = 350\text{ MPa}$, and $\sigma_u = 500\text{ MPa}$, with the Soderberg safe design line at $F.S. = 2$. Redrawn after Khurmi Figs. 6.15 to 6.17.*

Dividing both axis intercepts by the factor of safety $F.S.$ creates a parallel **safe design line** inside the failure boundary. By similar triangles on that safe line, any safe design point $(\sigma_m, \sigma_v)$ satisfies: *(Khurmi Ch. 6, pp. 198, 200)*

$$\textbf{Gerber:}\quad \frac{1}{F.S.} = \left(\frac{\sigma_m}{\sigma_u}\right)^2 F.S. + \frac{\sigma_v}{\sigma_e}$$

$$\textbf{Goodman:}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_u} + \frac{\sigma_v}{\sigma_e}$$

$$\textbf{Soderberg:}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_y} + \frac{\sigma_v}{\sigma_e}$$

When a problem assigns two separate factors of safety, $(F.S.)_u$ on ultimate strength and $(F.S.)_e$ on endurance limit, the Goodman safe line becomes: *(Khurmi Ch. 6, p. 198)*

$$\frac{\sigma_m}{\sigma_u / (F.S.)_u} + \frac{\sigma_v}{\sigma_e / (F.S.)_e} = 1$$

### 5.2 Where the modifying factors go

Each modifying factor enters the equation exactly where its physical mechanism acts *(Khurmi Ch. 6, pp. 198-200)*:

- **Ductile materials:** The fatigue stress concentration factor $K_f$ multiplies the **variable stress $\sigma_v$ only**, because local yielding relaxes static concentration on the mean stress $\sigma_m$. The load, surface finish, and size factors reduce $\sigma_e$ in the denominator.

$$\textbf{Goodman (ductile):}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_u} + \frac{\sigma_v K_f}{\sigma_{e}\,K_{sur}\,K_{sz}}$$

$$\textbf{Soderberg (ductile):}\quad \frac{1}{F.S.} = \frac{\sigma_m}{\sigma_y} + \frac{\sigma_v K_f}{\sigma_{e}\,K_{sur}\,K_{sz}}$$

| Loading or material case | Adjustment to the Goodman or Soderberg equation |
|---|---|
| Reversed axial load | Replace $\sigma_e$ with $\sigma_{ea} = K_a\,\sigma_e$ |
| Reversed torsion | Use $\tau_m$, $\tau_v$, $K_{fs}$, $\tau_e$; Goodman uses $\tau_u = 0.8\,\sigma_u$ and $\tau_e = 0.8\,\sigma_e$; Soderberg uses $\tau_y = 0.5\,\sigma_y$ |
| **Brittle** material | Apply $K_t$ to the **mean** stress too: $\sigma_m K_t / \sigma_u$ (brittle metals cannot yield to relieve static notches) |

*(Khurmi Ch. 6, pp. 199-200)*

> [!warning] Two values of $\tau_e$ in Khurmi Ch. 6 (plus Faires board convention)
> Section 6.4 of Khurmi gives the torsional load factor $K_s = 0.55$ (so $\tau_e = 0.55\,\sigma_e$, used in Examples 6.9 and 6.13), whereas Section 6.20 prints $\tau_e = 0.8\,\sigma_e$ in the Goodman shear form. Meanwhile, Philippine board problems rooted in Faires (*Design of Machine Elements*) often use $\tau_e \approx 0.6\,\sigma_e$ and $\tau_y \approx 0.6\,\sigma_y$. Always use the value stated in the problem; when none is stated in a Khurmi problem, use $\tau_e = 0.55\,\sigma_e$ and $\tau_y = 0.5\,\sigma_y$.[^shear-ratios]

> [!tip] Quick fact
> - **Conservatism order (largest required section or strength):** **Soderberg > Goodman > Gerber**.
> - **Goodman** uses **$\sigma_u$**; **Soderberg** uses **$\sigma_y$**.
> - For **ductile** parts, $K_f$ multiplies **$\sigma_v$ only**; for **brittle** parts, $K_t$ also multiplies $\sigma_m$.

### 5.3 Worked examples

> [!example] Worked Example 3. Minimum ultimate strength by the three criteria (Khurmi Example 6.3)
> A machine component carries a flexural stress that fluctuates between $+300$ and $-150\text{ MN/m}^2$. Find the minimum ultimate strength by (1) Gerber, (2) modified Goodman, and (3) Soderberg. Take $\sigma_y = 0.55\,\sigma_u$, $\sigma_e = 0.5\,\sigma_u$, and $F.S. = 2$. *(Khurmi Ch. 6, p. 201)*
>
> **Basis.** $1\text{ MN/m}^2 = 1\text{ MPa}$; no stress concentration or modifying factors stated ($K_f = K_{sur} = K_{sz} = 1$).
>
> **Mean and variable stress**
>
> $\sigma_m = \dfrac{300 + (-150)}{2} = 75\text{ MPa}$
>
> $\sigma_v = \dfrac{300 - (-150)}{2} = 225\text{ MPa}$
>
> **1. Gerber**
>
> $\dfrac{1}{2} = \left(\dfrac{75}{\sigma_u}\right)^2 (2) + \dfrac{225}{0.5\,\sigma_u}$
>
> $\sigma_u^2 = 22\,500 + 900\,\sigma_u \implies \sigma_u^2 - 900\,\sigma_u - 22\,500 = 0$
>
> $\sigma_u = \dfrac{900 + \sqrt{900^2 + 4(22\,500)}}{2} = 924.3\text{ MPa}$
>
> **2. Goodman**
>
> $\dfrac{1}{2} = \dfrac{75}{\sigma_u} + \dfrac{225}{0.5\,\sigma_u} = \dfrac{525}{\sigma_u}$
>
> $\sigma_u = 1050\text{ MPa}$
>
> **3. Soderberg**
>
> $\dfrac{1}{2} = \dfrac{75}{0.55\,\sigma_u} + \dfrac{225}{0.5\,\sigma_u} = \dfrac{586.36}{\sigma_u}$
>
> $\sigma_u = 1172.7\text{ MPa}$
>
> > [!success] Answer
> > Gerber: $924.3\text{ MPa}$; Goodman: $1050\text{ MPa}$; Soderberg: $1172.7\text{ MPa}$. Soderberg is the most conservative and requires the strongest material.

> [!example] Worked Example 4. Bar under fluctuating axial load, Goodman with two factors of safety (Khurmi Example 6.4)
> A circular bar carries a tensile force varying from $200\text{ kN}$ to $500\text{ kN}$. $\sigma_u = 900\text{ MPa}$, $\sigma_e = 700\text{ MPa}$. Factors of safety are $3.5$ on ultimate strength and $4$ on endurance limit; fatigue stress concentration factor is $1.65$. Find the diameter by the Goodman line. *(Khurmi Ch. 6, pp. 202-203)*
>
> **Basis.** $A = \frac{\pi}{4}d^2 = 0.7854\,d^2$; $K_f$ applies to $\sigma_v$ only.
>
> **Mean and variable force and stress**
>
> $W_m = \dfrac{500 + 200}{2} = 350\text{ kN} \implies \sigma_m = \dfrac{350\,000\text{ N}}{0.7854\,d^2} = \dfrac{445\,634}{d^2}\text{ MPa}$
>
> $W_v = \dfrac{500 - 200}{2} = 150\text{ kN} \implies \sigma_v = \dfrac{150\,000\text{ N}}{0.7854\,d^2} = \dfrac{190\,986}{d^2}\text{ MPa}$
>
> **Goodman with separate factors of safety**
>
> $\dfrac{\sigma_v K_f}{\sigma_e / (F.S.)_e} + \dfrac{\sigma_m}{\sigma_u / (F.S.)_u} = 1$
>
> $\dfrac{190\,986 (1.65)}{(700/4)\,d^2} + \dfrac{445\,634}{(900/3.5)\,d^2} = 1$
>
> $\dfrac{1800.7}{d^2} + \dfrac{1733.0}{d^2} = 1$
>
> $d^2 = 3533.7\text{ mm}^2 \implies d = 59.4\text{ mm}$
>
> > [!success] Answer
> > $d = 59.4\text{ mm}$; use $60\text{ mm}$.[^ex64]

> [!example] Worked Example 5. Plate under fluctuating tension, Soderberg (Khurmi Example 6.5)
> A uniform plate $120\text{ mm}$ wide carries a tensile load between $100\text{ kN}$ and $250\text{ kN}$. $\sigma_e = 225\text{ MPa}$, $\sigma_y = 300\text{ MPa}$, and $F.S. = 1.5$ on yield. Find the thickness. *(Khurmi Ch. 6, p. 203)*
>
> **Basis.** Uniform plate ($K_f = 1$), cross-sectional area $A = 120\,t\text{ mm}^2$.
>
> **Mean and variable load**
>
> $W_m = \dfrac{250 + 100}{2} = 175\text{ kN}$; $W_v = \dfrac{250 - 100}{2} = 75\text{ kN}$
>
> **Soderberg**
>
> $\dfrac{1}{1.5} = \dfrac{175\,000\text{ N}}{120\,t\,(300\text{ MPa})} + \dfrac{75\,000\text{ N}}{120\,t\,(225\text{ MPa})}$
>
> $\dfrac{1}{1.5} = \dfrac{4.861}{t} + \dfrac{2.778}{t} = \dfrac{7.639}{t}$
>
> $t = 7.639 \times 1.5 = 11.46\text{ mm}$
>
> > [!success] Answer
> > $t = 11.46\text{ mm}$; use $11.5\text{ mm}$ (or standard $12\text{ mm}$ plate).

> [!example] Worked Example 6. Rod under tension-compression load with stress concentration (Khurmi Example 6.6)
> A ductile rod has $\sigma_e = 265\text{ MPa}$ and $\sigma_y = 350\text{ MPa}$. The axial load varies from $-300\text{ kN}$ to $+700\text{ kN}$; $K_f = 1.8$; $F.S. = 2$. Find the diameter. *(Khurmi Ch. 6, pp. 203-204)*
>
> **Basis.** Ductile rod: $K_f$ multiplies $\sigma_v$ only; $A = 0.7854\,d^2$.
>
> **Mean and variable load and stress**
>
> $W_m = \dfrac{700 + (-300)}{2} = 200\text{ kN} \implies \sigma_m = \dfrac{200\,000\text{ N}}{0.7854\,d^2} = \dfrac{254\,648}{d^2}\text{ MPa}$
>
> $W_v = \dfrac{700 - (-300)}{2} = 500\text{ kN} \implies \sigma_v = \dfrac{500\,000\text{ N}}{0.7854\,d^2} = \dfrac{636\,620}{d^2}\text{ MPa}$
>
> **Soderberg**
>
> $\dfrac{1}{2} = \dfrac{254\,648}{350\,d^2} + \dfrac{636\,620 (1.8)}{265\,d^2} = \dfrac{727.6 + 4324.2}{d^2} = \dfrac{5051.8}{d^2}$
>
> $d^2 = 10\,103.6\text{ mm}^2 \implies d = 100.5\text{ mm}$
>
> > [!success] Answer
> > $d = 100.5\text{ mm}$

> [!example] Worked Example 7. Rod under reversed axial load with all correction factors (Khurmi Example 6.7)
> A steel rod carries a completely reversed axial load of $180\text{ kN}$. $F.S. = 2$, $\sigma_u = 1070\text{ MPa}$, $\sigma_y = 910\text{ MPa}$, $\sigma_e = 0.5\,\sigma_u$. Factors: axial loading $0.7$, machined surface $0.8$, size $0.85$, stress concentration $1.0$. Neglect column action. *(Khurmi Ch. 6, p. 204)*
>
> **Basis.** Completely reversed load means $\sigma_m = 0$. The problem's stated axial load factor ($0.7$) overrides the chapter's default $0.8$.
>
> **Variable stress**
>
> $\sigma_v = \dfrac{180\,000\text{ N}}{0.7854\,d^2} = \dfrac{229\,183}{d^2}\text{ MPa}$
>
> **Endurance limit for reversed axial load**
>
> $\sigma_{ea} = 0.5 (1070\text{ MPa})(0.7) = 374.5\text{ MPa}$
>
> **Soderberg with $\sigma_m = 0$**
>
> $\dfrac{1}{2} = \dfrac{229\,183 (1.0)}{374.5 (0.8)(0.85)\,d^2} = \dfrac{900.0}{d^2}$
>
> $d^2 = 1800\text{ mm}^2 \implies d = 42.4\text{ mm}$
>
> > [!success] Answer
> > $d = 42.4\text{ mm}$

> [!example] Worked Example 8. Factor of safety of a shaft under fluctuating torque (Khurmi Example 6.9)
> A $50\text{ mm}$ shaft of carbon steel ($\sigma_u = 630\text{ MPa}$) carries a torque that fluctuates between $2000\text{ N}\cdot\text{m}$ and $-800\text{ N}\cdot\text{m}$. Find the factor of safety by Soderberg. *(Khurmi Ch. 6, pp. 206-207)*
>
> **Basis (assumed in Khurmi).** $\sigma_e = 0.5\,\sigma_u$; $\tau_e = 0.55\,\sigma_e$; $\sigma_y = 510\text{ MPa}$; $\tau_y = 0.5\,\sigma_y$; $K_{sur} = 0.87$; $K_{sz} = 0.85$; $K_{fs} = 1$.
>
> **Mean and variable torque and shear stress**
>
> $T_m = \dfrac{2000 + (-800)}{2} = 600\text{ N}\cdot\text{m} \implies \tau_m = \dfrac{16 (600 \times 10^3\text{ N}\cdot\text{mm})}{\pi (50\text{ mm})^3} = 24.45\text{ MPa}$
>
> $T_v = \dfrac{2000 - (-800)}{2} = 1400\text{ N}\cdot\text{m} \implies \tau_v = \dfrac{16 (1400 \times 10^3\text{ N}\cdot\text{mm})}{\pi (50\text{ mm})^3} = 57.04\text{ MPa}$
>
> **Shear strengths**
>
> $\tau_e = 0.55 (0.5)(630\text{ MPa}) = 173.25\text{ MPa}$; $\tau_y = 0.5 (510\text{ MPa}) = 255\text{ MPa}$
>
> **Soderberg**
>
> $\dfrac{1}{F.S.} = \dfrac{24.45}{255} + \dfrac{57.04 (1)}{173.25 (0.87)(0.85)} = 0.0959 + 0.4452 = 0.5411$
>
> $F.S. = \dfrac{1}{0.5411} = 1.85$
>
> > [!success] Answer
> > $F.S. = 1.85$

## 6. Combined variable normal and shear stress

A real power-transmission shaft rarely carries pure bending or pure torque alone. A belt pulley keyed midway between two bearings bends the shaft (producing a reversing normal stress $\sigma$ at the outer fibres) while simultaneously twisting it (producing a fluctuating torsional shear stress $\tau$). At the critical fillet or keyway, the material must survive both cyclic stresses acting together.

To combine them cleanly without inventing a new four-dimensional failure surface, Khurmi converts each Soderberg equation into an **equivalent steady stress** by multiplying both sides by the yield strength ($\sigma_y$ for normal stress, $\tau_y$ for shear stress). The factor $\sigma_y K_f / (\sigma'_e)$ translates the damaging effect of the variable stress into the extra steady stress that would bring the material equally close to failure: *(Khurmi Ch. 6, pp. 209-210)*

$$\sigma_{ne} = \sigma_m + \sigma_v\,\frac{\sigma_y\,K_f}{\sigma_{e}\,K_{sur}\,K_{sz}} \qquad \tau_{es} = \tau_m + \tau_v\,\frac{\tau_y\,K_{fs}}{\tau_e\,K_{sur}\,K_{sz}}$$

If a reversed axial load acts alongside bending, add the two equivalent normal stresses at the critical point before combining with shear: $\sigma_{ne} = \sigma_{neb} + \sigma_{nea}$, each using its own load factor and $K_f$. Once the cyclic loads have been converted into equivalent static stresses $\sigma_{ne}$ and $\tau_{es}$, apply the static failure theory from [[Introduction to Machine Design]] and [[Stress and Strain Transformation]]:

| Material | Static failure theory | Design equation |
|---|---|---|
| Ductile | Maximum shear stress (Tresca) | $\tau_{es(\max)} = \dfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \dfrac{\tau_y}{F.S.}$ |
| Brittle | Maximum normal stress (Rankine) | $\sigma_{ne(\max)} = \dfrac{\sigma_{ne}}{2} + \dfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \dfrac{\sigma_y}{F.S.}$ |

*(Khurmi Ch. 6, p. 210)*

> [!tip] Quick fact
> - Equivalent steady stresses let you reuse Tresca ($\tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \tau_y/F.S.$) for ductile shafts under combined fluctuating bending and torsion.
> - When bending and axial loads act together at a fillet, sum their equivalent normal stresses first: $\sigma_{ne} = \sigma_{neb} + \sigma_{nea}$.

> [!example] Worked Example 9. Shaft under fluctuating bending and torsion (Khurmi Example 6.13)
> A hot-rolled steel shaft carries a torque from $330\text{ N}\cdot\text{m}$ clockwise to $110\text{ N}\cdot\text{m}$ counterclockwise, and a bending moment at the critical section from $440\text{ N}\cdot\text{m}$ to $-220\text{ N}\cdot\text{m}$. No keyway. $\sigma_u = 550\text{ MPa}$, $\sigma_y = 410\text{ MPa}$, $\sigma_e = 0.5\,\sigma_u$, $F.S. = 2$, $K_{sz} = 0.85$, $K_{sur} = 0.62$. Find the shaft diameter. *(Khurmi Ch. 6, pp. 213-214)*
>
> **Basis.** $\sigma_e = 275\text{ MPa}$; $\tau_e = 0.55\,\sigma_e = 151.25\text{ MPa}$; $\tau_y = 0.5\,\sigma_y = 205\text{ MPa}$; $K_f = K_{fs} = 1$. Base SI units ($\text{N}$, $\text{m}$, $\text{Pa}$), $d$ in metres.
>
> **Torque and equivalent shear stress**
>
> $T_m = \dfrac{330 + (-110)}{2} = 110\text{ N}\cdot\text{m}$; $T_v = \dfrac{330 - (-110)}{2} = 220\text{ N}\cdot\text{m}$
>
> $\tau_m = \dfrac{16 (110)}{\pi d^3} = \dfrac{560.2}{d^3}\text{ Pa}$; $\tau_v = \dfrac{16 (220)}{\pi d^3} = \dfrac{1120.5}{d^3}\text{ Pa}$
>
> $\tau_{es} = \dfrac{560.2}{d^3} + \dfrac{1120.5}{d^3} \cdot \dfrac{205}{151.25 (0.62)(0.85)} = \dfrac{560.2 + 2881.6}{d^3} = \dfrac{3442}{d^3}\text{ Pa}$
>
> **Bending moment and equivalent normal stress**
>
> $M_m = \dfrac{440 + (-220)}{2} = 110\text{ N}\cdot\text{m}$; $M_v = \dfrac{440 - (-220)}{2} = 330\text{ N}\cdot\text{m}$
>
> $\sigma_m = \dfrac{32 (110)}{\pi d^3} = \dfrac{1120.5}{d^3}\text{ Pa}$; $\sigma_v = \dfrac{32 (330)}{\pi d^3} = \dfrac{3361.4}{d^3}\text{ Pa}$
>
> $\sigma_{ne} = \dfrac{1120.5}{d^3} + \dfrac{3361.4}{d^3} \cdot \dfrac{410}{275 (0.62)(0.85)} = \dfrac{1120.5 + 9509.4}{d^3} = \dfrac{10\,630}{d^3}\text{ Pa}$
>
> **Maximum shear stress theory**
>
> $\dfrac{205 \times 10^6\text{ Pa}}{2} = \dfrac{1}{2}\sqrt{\left(\dfrac{10\,630}{d^3}\right)^2 + 4\left(\dfrac{3442}{d^3}\right)^2}$
>
> $205 \times 10^6\,d^3 = 12\,664 \implies d^3 = 6.178 \times 10^{-5}\text{ m}^3$
>
> $d = 0.0395\text{ m} = 39.5\text{ mm}$
>
> > [!success] Answer
> > $d = 39.5\text{ mm}$; use $40\text{ mm}$.

> [!example] Worked Example 10. Keyed shaft under fluctuating bending and torque (Khurmi Example 6.14)
> A pulley is keyed to a shaft midway between two bearings. Cold-drawn steel, $\sigma_u = 550\text{ MPa}$, $\sigma_y = 400\text{ MPa}$. Bending moment at the pulley varies from $-150$ to $+400\text{ N}\cdot\text{m}$; torque varies from $-50$ to $+150\text{ N}\cdot\text{m}$. Keyway stress concentration factors are $1.6$ in bending and $1.3$ in torsion. $F.S. = 1.5$; load factors are $1.0$ in bending and $0.6$ in torsion; $K_{sz} = 0.85$; $K_{sur} = 0.88$. Find $d$ for indefinite life. *(Khurmi Ch. 6, pp. 214-216)*
>
> **Basis.** $\sigma_e = 0.5\,\sigma_u = 275\text{ MPa}$; $\tau_e = 0.6 (275) = 165\text{ MPa}$; $\tau_y = 0.5\,\sigma_y = 200\text{ MPa}$. Working units: $\text{N}$, $\text{mm}$, $\text{MPa}$.
>
> **Bending and equivalent normal stress**
>
> $M_m = \dfrac{400 + (-150)}{2} = 125\text{ N}\cdot\text{m}$; $M_v = \dfrac{400 - (-150)}{2} = 275\text{ N}\cdot\text{m}$
>
> $\sigma_m = \dfrac{32 (125 \times 10^3)}{\pi d^3} = \dfrac{1.273 \times 10^6}{d^3}\text{ MPa}$; $\sigma_v = \dfrac{32 (275 \times 10^3)}{\pi d^3} = \dfrac{2.801 \times 10^6}{d^3}\text{ MPa}$
>
> $\sigma_{ne} = \dfrac{1.273 \times 10^6}{d^3} + \dfrac{2.801 \times 10^6}{d^3} \cdot \dfrac{400 (1.6)}{275 (0.88)(0.85)} = \dfrac{9.988 \times 10^6}{d^3}\text{ MPa}$
>
> **Torsion and equivalent shear stress**
>
> $T_m = \dfrac{150 + (-50)}{2} = 50\text{ N}\cdot\text{m}$; $T_v = \dfrac{150 - (-50)}{2} = 100\text{ N}\cdot\text{m}$
>
> $\tau_m = \dfrac{16 (50 \times 10^3)}{\pi d^3} = \dfrac{0.2546 \times 10^6}{d^3}\text{ MPa}$; $\tau_v = \dfrac{16 (100 \times 10^3)}{\pi d^3} = \dfrac{0.5093 \times 10^6}{d^3}\text{ MPa}$
>
> $\tau_{es} = \dfrac{0.2546 \times 10^6}{d^3} + \dfrac{0.5093 \times 10^6}{d^3} \cdot \dfrac{200 (1.3)}{165 (0.88)(0.85)} = \dfrac{1.328 \times 10^6}{d^3}\text{ MPa}$
>
> **Maximum shear stress theory**
>
> $\dfrac{200\text{ MPa}}{1.5} = \dfrac{1}{2}\sqrt{(9.988 \times 10^6)^2 + 4(1.328 \times 10^6)^2}\,\dfrac{1}{d^3} = \dfrac{5.168 \times 10^6}{d^3}\text{ MPa}$
>
> $d^3 = \dfrac{5.168 \times 10^6}{133.33} = 38\,758\text{ mm}^3 \implies d = 33.8\text{ mm}$
>
> > [!success] Answer
> > $d = 33.8\text{ mm}$; use $35\text{ mm}$.

When a stepped cantilever carries both a fluctuating axial load and a fluctuating transverse end load (Khurmi Example 6.12), compute the bending moment arm **to the shoulder fillet** (not to the fixed wall), evaluate $\sigma_{neb}$ and $\sigma_{nea}$ separately with their respective $K_f$ and load factors, and add them directly at the fillet before checking against $\sigma_y / F.S.$ *(Khurmi Ch. 6, pp. 210-213)*

![[14.8-09-example-stepped-cantilever.webp|420]]
*Stepped cantilever of Example 6.12: axial load $-150$ to $+450\text{ N}$ and end load $80\text{ N}$ upward to $120\text{ N}$ downward; the fillet at A is the critical section. Khurmi Fig. 6.19, p. 211.*

## 7. Self-checks

> [!question]- 1. A shaft has a tensile mean stress of $80\text{ MPa}$ and a variable stress of $60\text{ MPa}$. If the mean stress became compressive ($-80\text{ MPa}$), what would the Soderberg equation predict literally, and what do actual fatigue tests show?
> > [!success]- Answer
> > Taken literally, a negative $\sigma_m/\sigma_y$ raises the calculated factor of safety. Tests show that a compressive mean stress has little effect on fatigue failure because compression closes cracks rather than opening them, so designers drop the negative mean term (use the variable stress alone) rather than taking credit for it.

> [!question]- 2. Why is $K_f$ applied to the variable stress only, and not to the mean stress, for a ductile machine part?
> > [!success]- Answer
> > Under steady load, a ductile material yields locally at the notch root and the stress peak relaxes, so the mean stress acts like a static load. The fatigue crack is driven by the alternating stress component, which local yielding cannot relieve. For a brittle part, $K_t$ multiplies the mean stress as well.

> [!question]- 3. A part has $K_t = 2.2$ and notch sensitivity $q = 0$. What fatigue stress concentration factor applies?
> > [!success]- Answer
> > $K_f = 1 + 0(2.2 - 1) = 1$: the notch has no effect on the fatigue strength.

> [!question]- 4. Two steels have ultimate tensile strengths of $600\text{ MPa}$ and $1200\text{ MPa}$. Both will be used as-forged. Will the stronger steel double the endurance limit?
> > [!success]- Answer
> > No. Khurmi Fig. 6.4 shows that the as-forged curve flattens above about $700\text{ MPa}$ because forging scale and rough surface defects dominate crack initiation. Only a ground or polished surface lets the endurance limit track $0.5\,\sigma_u$.

> [!question]- 5. Which of the three criteria (Gerber, Goodman, Soderberg) gives the largest shaft diameter for the same load, and why?
> > [!success]- Answer
> > Soderberg. Its straight boundary ends at $\sigma_y$, which is lower than $\sigma_u$, giving the smallest safe region and demanding the largest section. Gerber (the parabola to $\sigma_u$) gives the smallest diameter.

> [!question]- 6. A $60\text{ mm}$ shaft and a $30\text{ mm}$ shaft are made of the same steel. What size factor goes with each under Khurmi's rule, and why is the larger shaft penalized more?
> > [!success]- Answer
> > $30\text{ mm}$: $K_{sz} = 0.85$ (above $7.657\text{ mm}$ up to $50\text{ mm}$). $60\text{ mm}$: $K_{sz} = 0.75$ (above $50\text{ mm}$). A larger shaft has a larger highly stressed surface volume and therefore a higher statistical probability of containing a crack-starting defect.

> [!question]- 7. For a repeated load from $0$ to $40\text{ kN}$, what are the mean and variable loads and the stress ratio $R$?
> > [!success]- Answer
> > $W_m = W_v = 20\text{ kN}$, and $R = 0/40 = 0$. For any repeated load, the mean and variable components are equal, each half the maximum load.

> [!question]- 8. Why does shot peening or cold rolling a shaft surface improve its fatigue life?
> > [!success]- Answer
> > Both processes put the outer skin into residual compressive stress. Because fatigue cracks only open and grow under tension, the applied tensile stress must first overcome that surface compression before the outer fibres experience net tension.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Mean and variable stress from a load range**
- **Spot it:** "varies from ... to ...", "fluctuates between", "reversed", "repeated".
- **3-Minute Steps:** 1) Assign signs ($+$ tension or clockwise, $-$ compression or counterclockwise). 2) Compute $W_m = (W_{\max} + W_{\min})/2$ and $W_v = (W_{\max} - W_{\min})/2$. 3) Divide by $A$, $Z$, or $J/c$.
- **Traps & conventions:** A "reversed" load of $180\text{ kN}$ means $\pm 180\text{ kN}$ ($W_m = 0$, $W_v = 180\text{ kN}$); dropping the minus sign on $W_{\min}$ swaps $W_m$ and $W_v$.
- **Sanity check:** $W_m + W_v = W_{\max}$ and $W_m - W_v = W_{\min}$.

**Pattern 2. Size a part by Soderberg or Goodman**
- **Spot it:** "indefinite life", "endurance limit", "yield strength" (Soderberg) or "ultimate strength" (Goodman).
- **3-Minute Steps:** 1) Write $\sigma_m$ and $\sigma_v$ in terms of $d$ or $t$. 2) Compute $\sigma'_e = \sigma_e K_{\text{load}} K_{sur} K_{sz}$. 3) Write $1/F.S. = \sigma_m/\sigma_y + K_f\sigma_v/\sigma'_e$ (or $\sigma_u$ for Goodman). 4) Factor out $1/d^2$ or $1/d^3$, sum the coefficients, and solve.
- **Traps & conventions:** Apply $K_f$ to $\sigma_v$ only for ductile materials. Axial load factor is $0.8$ in Khurmi text, $0.7$ in Khurmi Ex. 6.7, and $0.7$ to $0.9$ in Faires/Shigley references: always use the value given in the problem.
- **Sanity check:** Soderberg diameter > Goodman diameter > Gerber diameter.

**Pattern 3. Factor of safety of a given part**
- **Spot it:** Diameter and fluctuating loads given, "find the factor of safety".
- **3-Minute Steps:** 1) Compute $\sigma_m$ and $\sigma_v$ (or $\tau_m$ and $\tau_v$) as numbers in MPa. 2) Sum the two ratios to get $1/F.S.$ 3) Invert to get $F.S.$
- **Traps & conventions:** Shear endurance limit $\tau_e = 0.55\,\sigma_e$ (Khurmi) vs. $0.6\,\sigma_e$ (Faires-based Philippine reviewers); shear yield $\tau_y = 0.5\,\sigma_y$ (Tresca) vs. $0.577\,\sigma_y$ (von Mises).
- **Sanity check:** A fatigue factor of safety below $1.2$ on a standard textbook shaft usually indicates a unit slip (such as N·m instead of N·mm).

**Pattern 4. Maximum stress with stress concentration**
- **Spot it:** Hole, fillet, groove, "taking stress concentration into account", "notch sensitivity".
- **3-Minute Steps:** 1) Compute $\sigma_{\text{nom}}$ on the **net** area. 2) Compute ratios $d/b$ or $D/d$ and $r/d$. 3) Read $K_t$ from the table (interpolate if needed). 4) Static peak: $\sigma_{\max} = K_t\,\sigma_{\text{nom}}$; fatigue factor: $K_f = 1 + q(K_t - 1)$.
- **Traps & conventions:** Using gross area $bt$ instead of net area $(b - d)t$; plugging $K_t$ directly into a fatigue formula when $q$ is given.
- **Sanity check:** Small circular hole gives $K_t$ near $3$; shoulder fillets give $1.1$ to $2.5$; always $1 \le K_f \le K_t$.

**Pattern 5. Shaft under fluctuating bending and torque**
- **Spot it:** Both $M$ and $T$ fluctuate on the same shaft.
- **3-Minute Steps:** 1) Compute $\sigma_{ne} = \sigma_m + \sigma_v\,\sigma_y K_f/\sigma'_e$ as $C_1/d^3$. 2) Compute $\tau_{es} = \tau_m + \tau_v\,\tau_y K_{fs}/\tau'_e$ as $C_2/d^3$. 3) Combine by Tresca: $\tfrac{1}{2}\sqrt{C_1^2 + 4C_2^2}/d^3 = \tau_y/F.S.$ 4) Solve for $d^3$ and take the cube root.
- **Traps & conventions:** For a stepped cantilever, measure the bending moment arm to the shoulder fillet, not to the fixed support; keep $M$ and $T$ in consistent units ($\text{N}\cdot\text{mm}$ with $d$ in mm, or $\text{N}\cdot\text{m}$ with $d$ in m).
- **Sanity check:** Bending usually dominates; the diameter should be slightly larger than a pure-bending fatigue design.

## Appendix A. Formula sheet

Working units: forces in $\text{N}$, lengths in $\text{mm}$, stresses in $\text{MPa} = \text{N/mm}^2$, moments and torques in $\text{N}\cdot\text{mm}$.

| Group | Quantity | Formula | Symbols and notes |
|---|---|---|---|
| **Stress cycles** | Mean stress | $\sigma_m = (\sigma_{\max} + \sigma_{\min})/2$ | MPa; keep sign of $\sigma_{\min}$ |
| | Variable stress | $\sigma_v = (\sigma_{\max} - \sigma_{\min})/2$ | MPa ($\equiv \sigma_a$) |
| | Stress ratio | $R = \sigma_{\min}/\sigma_{\max}$ | $-1$ reversed, $0$ repeated, $1$ static |
| | Endurance limit at any $R$ | $\sigma'_e = 3\sigma_e/(2 - R)$ | Khurmi relation |
| **Endurance limit** | Estimates from $\sigma_u$ | Steel $0.5\sigma_u$; cast steel $0.4\sigma_u$; cast iron $0.35\sigma_u$; non-ferrous $0.3\sigma_u$ | Standard reversed bending |
| | Load factors | $K_b = 1$; $K_a = 0.8$; $K_s = 0.55$ (ductile), $0.8$ (brittle) | Khurmi defaults |
| | Size factor $K_{sz}$ | $1.0$ ($7.657\text{ mm}$); $0.85$ ($\le 50\text{ mm}$); $0.75$ ($> 50\text{ mm}$) | Khurmi stepped rule |
| | Corrected endurance limit | $\sigma'_e = \sigma_e K_{\text{load}} K_{sur} K_{sz} K_r K_t K_i$ | Unstated factors $= 1$ |
| | Fatigue factor of safety | $F.S. = \sigma'_e/\sigma_d$ | Purely reversed loading |
| **Stress concentration** | Theoretical SCF | $K_t = \sigma_{\max}/\sigma_{\text{nom}}$ | $\sigma_{\text{nom}}$ on net area |
| | Elliptical hole | $K_t = 1 + 2a/b$; circle $K_t = 3$ | $a$ across load, $b$ along load |
| | Surface notch | $\sigma_{\max} = \sigma(1 + 2\sqrt{a/r})$ | $a$ depth, $r$ root radius |
| | Fatigue SCF | $K_f = 1 + q(K_t - 1)$; $K_{fs} = 1 + q(K_{ts} - 1)$ | $0 \le q \le 1$ |
| **Combined steady & variable** | Gerber | $1/F.S. = (\sigma_m/\sigma_u)^2 F.S. + \sigma_v/\sigma_e$ | Parabola to $\sigma_u$ |
| | Goodman | $1/F.S. = \sigma_m/\sigma_u + K_f\sigma_v/\sigma'_e$ | Straight line to $\sigma_u$ |
| | Goodman (two $F.S.$) | $\sigma_m/[\sigma_u/(F.S.)_u] + K_f\sigma_v/[\sigma_e/(F.S.)_e] = 1$ | Separate safety factors |
| | Soderberg | $1/F.S. = \sigma_m/\sigma_y + K_f\sigma_v/\sigma'_e$ | Straight line to $\sigma_y$ |
| | Brittle material | Add $K_t$ to mean term: $K_t\sigma_m/\sigma_u$ | No local plastic relief |
| | Shear strengths | $\tau_u = 0.8\sigma_u$; $\tau_e = 0.55\sigma_e$ (or $0.8\sigma_e$); $\tau_y = 0.5\sigma_y$ | See Section 5.2 warning |
| **Combined normal & shear** | Equivalent normal stress | $\sigma_{ne} = \sigma_m + \sigma_v\,\sigma_y K_f/\sigma'_e$ | Add $\sigma_{neb} + \sigma_{nea}$ if axial present |
| | Equivalent shear stress | $\tau_{es} = \tau_m + \tau_v\,\tau_y K_{fs}/\tau'_e$ | |
| | Ductile shaft (Tresca) | $\tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \tau_y/F.S.$ | Maximum shear stress theory |
| | Brittle shaft (Rankine) | $\sigma_{ne}/2 + \tfrac{1}{2}\sqrt{\sigma_{ne}^2 + 4\tau_{es}^2} = \sigma_y/F.S.$ | Maximum normal stress theory |

## Appendix B. Board traps

1. **Sign of $\sigma_{\min}$:** "From $-150$ to $+300$" gives $\sigma_m = 75\text{ MPa}$ and $\sigma_v = 225\text{ MPa}$; dropping the minus sign swaps them to $225$ and $75$.
2. **Reversed load means $\sigma_m = 0$:** Only the variable stress term remains in Goodman or Soderberg.
3. **$K_f$ goes on the variable stress only** for ductile materials; $K_t$ also multiplies the mean stress for brittle materials.
4. **$K_t$ against $K_f$:** When notch sensitivity $q$ is given, always convert via $K_f = 1 + q(K_t - 1)$ instead of plugging $K_t$ directly into fatigue equations.
5. **Net area for nominal stress:** For a plate with a central hole, use $(b - d)t$, never gross area $bt$.
6. **Two values of $\tau_e$ in Khurmi and the Faires split:** Khurmi prints $0.55\,\sigma_e$ in Section 6.4 (used in Examples 6.9 and 6.13) and $0.8\,\sigma_e$ in Section 6.20; Faires-based Philippine reviewers use about $0.6\,\sigma_e$. Follow what the problem states.[^shear-ratios]
7. **Shear yield strength split:** Khurmi uses $\tau_y = 0.5\,\sigma_y$ (maximum shear stress theory); distortion-energy sources use $0.577\,\sigma_y$, and Faires uses about $0.6\,\sigma_y$.
8. **Axial load factor split:** Khurmi text states $K_a = 0.8$, while Khurmi Example 6.7 uses $0.7$; Faires and Shigley sources span $0.7$ to $0.9$.
9. **Size factor steps vs. continuous Marin formula:** Khurmi uses $0.85$ up to $50\text{ mm}$ and $0.75$ above $50\text{ mm}$; Shigley uses a continuous diameter power law that gives slightly different numbers.
10. **Endurance limit basis:** Defined for $10^7$ cycles of completely reversed bending ($R = -1$) on a mirror-polished $7.657\text{ mm}$ specimen.
11. **Goodman vs. Soderberg strength:** Goodman uses $\sigma_u$; Soderberg uses $\sigma_y$. Swapping them is the most frequent exam slip.
12. **Conservatism order:** Gerber < Goodman < Soderberg in required material strength or cross-section size.
13. **Surface finish factor for non-ferrous metals:** Taken as $K_{sur} = 1$ in Khurmi (same as mirror-polished steel).
14. **Notch sensitivity and hardness:** Quenched-and-tempered steels are the most notch-sensitive ($q$ nearest $1$); annealed steels and cast iron are less sensitive.

## Appendix C. Source index

### Source page mapping

Khurmi and Gupta, *A Textbook of Machine Design* (`Ch06_Variable_Stresses_in_Machine_Parts.pdf`), Chapter 6. Printed pages are the book's own; the PDF page in `Ch06_Variable_Stresses_in_Machine_Parts.pdf` is 13 higher (in the combined `MACHINE DESIGN BOOK.pdf`, 20 higher).

| Printed page | Ch. 6 PDF page | Book content | Pack section |
|---|---|---|---|
| 181 | 194 (p. 1 of Ch. 6 PDF) | 6.1 Introduction; 6.2 Reversed stresses; Fig. 6.1 | 1 |
| 182 | 2 | Notes on fluctuating, repeated, alternating stress; 6.3 Fatigue; Fig. 6.2 | 1, 2 |
| 183 | 3 | Rotating-beam test; endurance limit; mean, variable stress, $R$ | 1.1, 2 |
| 184 | 4 | 6.4 Load factor; 6.5 Surface finish factor; Fig. 6.3 | 3.1, 3.2 |
| 185 | 5 | 6.6 Size factor; 6.7 Other factors | 3.2 |
| 186 | 6 | 6.8 Endurance limit against $\sigma_u$; Fig. 6.4; 6.9 Factor of safety; Example 6.1 | 3.3, 3.4 |
| 187 | 7 | Example 6.1 end; 6.10 to 6.12 Stress concentration; Fig. 6.5 | 3.4, 4.1, 4.2 |
| 188 | 8 | Holes and notches; Figs. 6.6, 6.7; 6.13 begins | 4.2 |
| 189 | 9 | Figs. 6.8 to 6.11, ways of reducing stress concentration | 4.3 |
| 190 | 10 | 6.14 Design rules; Fig. 6.12; Tables 6.1, 6.2 | 4.3, 4.4 |
| 191 | 11 | Tables 6.3, 6.4 | 4.4 |
| 192-193 | 12-13 | Tables 6.5 to 6.8 | 4.4 (read the same way; not reproduced) |
| 194 | 14 | Example 6.2; Fig. 6.13 | 4.4 |
| 195 | 15 | 6.16 Fatigue SCF; 6.17 Notch sensitivity; Fig. 6.14 | 4.5 |
| 196 | 16 | 6.18 Combined steady and variable stress; Fig. 6.15 | 5.1 |
| 197-198 | 17-18 | 6.19 Gerber; 6.20 Goodman; Fig. 6.16 | 5.1, 5.2 |
| 199 | 19 | Brittle materials, axial and torsional forms | 5.2 |
| 200 | 20 | 6.21 Soderberg; Fig. 6.17 | 5.1, 5.2 |
| 201 | 21 | Example 6.3 | 5.3 |
| 202-203 | 22-23 | Examples 6.4, 6.5, 6.6 | 5.3 |
| 204 | 24 | Example 6.7 | 5.3 |
| 205-206 | 25-26 | Example 6.8 (rotating beam, Goodman and Soderberg) | Not used (same method as Examples 6.5 to 6.7) |
| 206-207 | 26-27 | Example 6.9 | 5.3 |
| 207-209 | 27-29 | Examples 6.10, 6.11 (beams, maximum load) | Not used (same method) |
| 209-210 | 29-30 | 6.22 Combined variable normal and shear stress | 6 |
| 210-213 | 30-33 | Example 6.12; Fig. 6.19 | 6 (figure and summary) |
| 213-214 | 33-34 | Example 6.13 | 6 |
| 214-216 | 34-36 | Example 6.14 | 6 |
| 216-219 | 36-39 | 6.23 Soderberg in factor-of-safety form; Example 6.15 (blower shaft) | Not used (rearrangement of Section 5.1) |
| 220-223 | 40-43 | Exercises, questions, objective questions | Not used (chapter-end questions) |

### Figure manifest (`.webp` assets)

All figures are embedded in `.webp` format. Ten figures already exist as `.png` crops in `Machine Design 1/Images/` for direct WebP conversion; one new figure (`14.8-02b-surface-finish-factor.webp`) is specified below for cropping from `Ch06_Variable_Stresses_in_Machine_Parts.pdf`.

| `.webp` filename | Section | Source PDF & page | Khurmi fig. | Preparation note |
|---|---|---|---|---|
| `14.8-01-rotating-beam-reversed-stress.webp` | 1 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 2 (printed p. 182) | Fig. 6.1 | Convert existing `14.8-01-rotating-beam-reversed-stress.png` to `.webp` |
| `14.8-02-time-stress-diagrams.webp` | 2 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 2 (printed p. 182) | Fig. 6.2 | Convert existing `14.8-02-time-stress-diagrams.png` to `.webp` |
| `14.8-02b-surface-finish-factor.webp` | 3.2 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 4 (printed p. 184) | Fig. 6.3 | New crop/redraw: surface finish factor $K_{sur}$ vs. tensile strength for mirror-polished, ground, machined, hot-rolled, and as-forged surfaces |
| `14.8-03-endurance-limit-vs-uts.webp` | 3.3 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 6 (printed p. 186) | Fig. 6.4 | Convert existing `14.8-03-endurance-limit-vs-uts.png` to `.webp` |
| `14.8-04-elliptical-hole-stress.webp` | 4.2 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 8 (printed p. 188) | Fig. 6.6 | Convert existing `14.8-04-elliptical-hole-stress.png` to `.webp` |
| `14.8-10-stress-flow-lines.webp` | 4.3 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 9 (printed p. 189) | Fig. 6.8 | Convert existing `14.8-10-stress-flow-lines.png` to `.webp` |
| `14.8-05-shoulder-fillet-remedies.webp` | 4.3 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 9 (printed p. 189) | Fig. 6.9 | Convert existing `14.8-05-shoulder-fillet-remedies.png` to `.webp` |
| `14.8-08-example-plate-and-stepped-shaft.webp` | 4.4 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 14 (printed p. 194) | Fig. 6.13 | Convert existing `14.8-08-example-plate-and-stepped-shaft.png` to `.webp` |
| `14.8-06-notch-sensitivity.webp` | 4.5 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 15 (printed p. 195) | Fig. 6.14 | Convert existing `14.8-06-notch-sensitivity.png` to `.webp` |
| `14.8-07-gerber-goodman-soderberg.webp` | 5.1 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, pp. 16-20 (printed pp. 196-200) | Figs. 6.15-6.17 | Convert existing `14.8-07-gerber-goodman-soderberg.png` to `.webp` |
| `14.8-09-example-stepped-cantilever.webp` | 6 | `Ch06_Variable_Stresses_in_Machine_Parts.pdf`, p. 31 (printed p. 211) | Fig. 6.19 | Convert existing `14.8-09-example-stepped-cantilever.png` to `.webp` |

[^ex64]: Khurmi prints $1100/d^2 = 1 - 2860/d^2$ and $d = 62.9\text{ mm}$. Recomputing his own mean and variable stresses ($445.6 \times 10^3/d^2$ and $191.0 \times 10^3/d^2$) with his factors gives $1733.0/d^2$ and $1800.7/d^2$, so $d^2 = 3533.7\text{ mm}^2$ and $d = 59.4\text{ mm}$. The printed coefficients do not follow from the stated data. *(Khurmi Ch. 6, pp. 202-203)*

[^shear-ratios]: Faires, *Design of Machine Elements*, the reference behind many Philippine board problems, takes the shear endurance limit as about $0.6$ of the reversed-bending endurance limit and the shear yield strength as about $0.6$ of the tensile yield strength. Khurmi's $0.55$ and $0.5$ are close but not equal; a board answer computed with one set differs from the other in the second or third digit.
