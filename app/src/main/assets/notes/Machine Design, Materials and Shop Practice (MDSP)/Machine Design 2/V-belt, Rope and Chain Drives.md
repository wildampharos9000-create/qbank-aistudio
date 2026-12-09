---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Belts, chains & wire ropes"
subtopic:
  - Flat & V-belts
  - Wire ropes
  - Chains & sprockets
  - Chain drives
concepts:
  - V-belt types A to E, groove angle, pitch length and designation
  - ratio of tensions for V-belts and fibre ropes, cosec β
  - V-flat drive and center distance from belt length
  - fibre ropes and rope sheaves
  - wire rope construction, lay, preformed ropes, designation and properties
  - factor of safety and sheave diameter for wire ropes (Khurmi and Faires conventions)
  - stresses in wire ropes, bending, acceleration and starting loads
  - chain pitch, pitch circle diameter, velocity ratio
  - number of chain links and centre distance
  - roller and silent chains, ANSI chain numbering, lubrication types, breaking load and factor of safety
  - chordal action and minimum sprocket teeth
  - chain drive design with service factor
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 20 V-belt and Rope Drives, pp. 727-758"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 21 Chain Drives, pp. 759-775"
  - "Llovido, Machine Design Reviewer (Lecture), Sec. I Belts pp. 42-43, Sec. J Chains pp. 44-49, Sec. K Wire Ropes pp. 50-53"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - v-belts
  - wire-ropes
  - chains
semester: 4th Year - 2nd Semester
needs:
  - "[[Flat Belt Drives and Pulleys]]"
---
# V-belt, Rope and Chain Drives

> [!abstract] Overview
> - **Section 1** covers V-belt construction, groove wedging, standard sections A to E (IS 2494 and US/inch board specs), pitch lengths, designation codes and center distance formulas.
> - **Section 2** derives the V-belt tension ratio with $\operatorname{cosec}\beta$, explains V-flat drives and works belt count and maximum-power speed (Worked Examples 1 and 2; Khurmi Examples 20.1 and 20.2).
> - **Section 3** treats fibre rope drives and grooved sheaves using the same wedged tension ratio (Worked Examples 3 and 4; Khurmi Examples 20.6 and 20.7).
> - **Section 4** describes wire rope construction, lay, preformed vs. non-preformed ropes, designations, material grades, sheaves, traction friction and end fasteners.
> - **Section 5** develops wire rope stresses (direct, Reuleaux bending, acceleration and starting), flags the Khurmi vs. Faires/Llovido factor-of-safety conventions and works a mine-hoist design (Worked Example 5; Khurmi Example 20.10).
> - **Section 6** covers chain geometry: pitch as a chord, pitch circle diameter, velocity ratio, number of links and centre distance.
> - **Section 7** covers chain classes, ANSI roller chain numbering, lubrication types, breaking load, service factor, chordal action and full chain-drive sizing (Worked Example 6; Khurmi Example 21.1).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapters 20 and 21, cited as *(Khurmi Ch. N, p. n)* using the book's printed page numbers. Philippine board-exam specifications and Faires/PSME Code conventions come from Agerico U. Llovido, *Machine Design Reviewer (Lecture)*, Sections I, J and K, cited as *(Llovido MD Reviewer, p. n)*. Example numbers match Khurmi.

**How to read this pack.** Sections 1 to 3 reuse every flat-belt tension and power equation from [[Flat Belt Drives and Pulleys]]; only the friction exponent changes from $\mu\theta$ to $\mu\theta\operatorname{cosec}\beta$. Sections 4 and 5 treat hoisting wire ropes as a load-sum problem checked against breaking strength. Sections 6 and 7 treat chains as polygon geometry paired with a breaking-load and power-rating check.

**Assumed background.** Belt velocity ratio, open-belt wrap angle $\theta = \pi - 2\alpha$ (in radians on the smaller pulley), capstan friction $T_1/T_2 = e^{\mu\theta}$, centrifugal tension $T_C = mv^2$, maximum tension $T = \sigma A = T_1 + T_C$ and maximum-power speed $v = \sqrt{T/(3m)}$ come directly from [[Flat Belt Drives and Pulleys]]. Khurmi writes tight and slack driving tensions as $T_1 > T_2$, center distance as $x$ and diameters as $d_1, d_2$; Philippine board reviewers following Faires write $F_1 > F_2$, friction coefficient $f$, center distance $C$ and diameters $D_1, D_2$. The related question-bank notes are [[Flat & V-belts]], [[Wire ropes]] and [[Chains & sprockets]].

## 1. V-belts and grooved pulleys

Picture a set of endless trapezoidal rubber-and-cord loops seated side by side inside V-shaped grooves machined into two cast-iron sheaves, connecting an electric motor to an air compressor or fan whose shafts sit less than a metre apart. Because each belt wedges between the angled sidewalls of the groove instead of resting flat on a cylindrical rim, the normal force against the pulley climbs sharply and lets a compact drive carry high torque without slipping. In service, a V-belt fails when rubber cracks from repeated bending over an undersized sheave, when sidewall wear drops the belt until it bottoms out in the groove and loses wedging grip, or when uneven stretch in a multi-belt set overloads the tightest belt first *(Khurmi Ch. 20, pp. 727-728)*.

> [!info] What a V-belt is
> V-belts are made of **fabric and load-carrying cords moulded in rubber**, wrapped in a fabric-and-rubber cover, moulded to a **trapezoidal** cross-section and built **endless** (no joint). They suit **short centre distances** where large power must be transmitted cleanly. The belt's included angle is usually **30° to 40°**, while pulley groove angles are cut to **32° to 38°**. Power is transmitted solely by **wedging action** between the belt flanks and the groove walls, so a **clearance** is always left at the groove bottom so the belt never touches it even after wear.
>
> In a multiple V-belt drive, all belts must stretch at the same rate to share the load equally; if one belt breaks, the **entire set is replaced** with a matched set.
>
> *(Khurmi Ch. 20, pp. 727-728; Llovido MD Reviewer, p. 42)*

The groove angle is a mechanical compromise. A smaller groove angle wedges tighter and transmits more torque for a given radial pull, but it also takes more force to pull the belt back out of the groove as it leaves the sheave, which wastes power as heat and accelerates sidewall wear *(Khurmi Ch. 20, p. 727)*. Leaving bottom clearance matters for the same reason: once a worn belt touches the flat floor of the groove, the floor carries part of the radial load and kills the wedging normal force on the flanks.

![[15.6-01-v-belt-and-groove.webp|480]]
*Fig. 20.1. (a) Cross-section of a V-belt showing cords, fabric and rubber cover; (b) cross-section of a V-grooved pulley with groove angle $2\beta$, pitch line and face width $B$ (Khurmi Ch. 20, p. 728).*

> [!tip] Quick fact
> Standard V-belt included angle is **30° to 40°** and pulley groove angle is **32° to 38°**. A V-belt must **ride the groove flanks and never touch the groove bottom**; if one belt in a matched set fails, replace the whole set *(Khurmi Ch. 20, pp. 727-728)*.

Standard V-belts are grouped into five cross-section sizes from A (lightest) to E (heaviest). Every section carries a minimum recommended pitch diameter because bending a thick belt around too tight a radius generates severe cyclic flexural stress in the tensile cords and overheats the rubber core.

**Table 20.1. Standard V-belts, IS 2494 (SI) and US/inch board dimensions** *(Khurmi Ch. 20, p. 728; Llovido MD Reviewer, p. 42)*

| Type | Power range (kW) | Min. pitch dia. IS (mm) | Top width $b$ × thickness $t$ IS (mm) | Weight (N/m) | US $b \times t$ (in) | US $D_{\min}$ (in) |
|---|---|---|---|---|---|---|
| A | 0.7 to 3.5 | 75 | 13 × 8 | 1.06 | 1/2 × 5/16 | 3.0 |
| B | 2 to 15 | 125 | 17 × 11 | 1.89 | 21/32 × 13/32 | 5.4 |
| C | 7.5 to 75 | 200 | 22 × 14 | 3.43 | 7/8 × 17/32 | 9.0 |
| D | 20 to 150 | 355 | 32 × 19 | 5.96 | 1¼ × ¾ | 13.0 |
| E | 30 to 350 | 500 | 38 × 23 | n/a | 1½ × 29/32 | 21.6 |

For a grooved pulley carrying $n$ belts, the total pulley face width is

$$B = (n - 1)e + 2f$$

where $e$ is the groove-to-groove centre spacing and $f$ is the edge distance from the outer groove centreline to the rim edge (from Khurmi Table 20.2; for type A, $e = 15\text{ mm}$ and $f = 10\text{ mm}$) *(Khurmi Ch. 20, p. 728)*.

> [!info] Pitch length and V-belt designation
> A V-belt is designated by its **cross-section letter and nominal inside length**, for example **A 914 - IS 2494** (or **A-60** in inch units, meaning a section A belt with 60 in inside length). Because the outer fibres stretch and the inner fibres compress when the belt bends around a sheave, speed ratio and length calculations use the **pitch length** measured along the neutral axis (pitch width).
>
> Pitch length equals nominal inside length plus:
> - **A:** $+36\text{ mm}$
> - **B:** $+43\text{ mm}$
> - **C:** $+56\text{ mm}$
> - **D:** $+79\text{ mm}$
> - **E:** $+92\text{ mm}$
>
> A matching grade number follows the inside length for multi-belt sets: **50** denotes standard length, and each grade unit above or below 50 shifts the pitch length by **2.5 mm**. Thus **A-914-50** has pitch length $914 + 36 = 950\text{ mm}$, **A-914-52** is oversize ($955\text{ mm}$) and **A-914-48** is undersize ($945\text{ mm}$).
>
> *(Khurmi Ch. 20, pp. 729-730)*

When a standard stock belt pitch length $L$ is chosen first, the exact shaft centre distance $C$ is found by inverting the open-belt length equation *(Llovido MD Reviewer, p. 43)*:

$$B_{\text{len}} = 4L - 6.28(D_2 + D_1) \qquad C = \frac{B_{\text{len}} + \sqrt{B_{\text{len}}^2 - 32(D_2 - D_1)^2}}{16}$$

For layout sizing when $C$ is not fixed, Philippine board practice takes the minimum centre distance as the larger of $C = \frac{D_1 + D_2}{2} + D_1$ or $C = D_2$ *(Llovido MD Reviewer, p. 43)*.

> [!info] V-belt compared with flat belt
> **Advantages:** compact layout with short centre distances; **negligible slip**; endless construction gives smooth running; typical service life **3 to 5 years**; quiet operation; absorbs starting shock; single-stage velocity ratio up to **10**; higher limiting tension ratio, so more power for the same $\mu$, $\theta$ and allowable tension; runs equally well with the tight side on top or on the bottom.
>
> **Disadvantages:** unsuitable for large centre distances because V-belts weigh more per metre; shorter life than heavy leather flat belts; grooved pulleys cost more to machine; slight elastic **creep** prevents exact timing; centrifugal tension and flexing restrict belt speeds to roughly **5 m/s to 50 m/s**.
>
> *(Khurmi Ch. 20, p. 730)*

> [!tip] Quick fact
> V-belts operate between **5 m/s and 50 m/s**, handle velocity ratios up to **10**, and have a typical service life of **3 to 5 years**. Grade **50** is standard pitch length; each grade unit changes pitch length by **2.5 mm** *(Khurmi Ch. 20, pp. 729-730)*.

## 2. Ratio of tensions for a V-belt

Picture a single short slice of a V-belt sitting in a grooved sheave while tension pulls it radially inward toward the shaft centre. On a flat pulley, that radial pull $R$ simply presses the belt straight onto the cylindrical face and produces a friction force $\mu R$. Inside a V-groove of included angle $2\beta$, the two inclined walls must support $R$ with symmetric normal reactions $R_1$ tilted at angle $\beta$ from the radial line, so each wall pushes back harder than half the radial load. That geometric amplification is the entire mathematical reason a V-belt grips harder than a flat belt *(Khurmi Ch. 20, pp. 730-731)*.

![[15.6-02-v-belt-reactions.webp|260]]
*Fig. 20.2. Free-body cross-section of a V-belt in a groove of included angle $2\beta$: two side normal reactions $R_1$ balance the radial load $R$ (Khurmi Ch. 20, p. 730).*

Resolving forces radially gives $R = 2R_1\sin\beta$, so $R_1 = \frac{R}{2\sin\beta}$. Because friction acts along both sidewalls, the total tangential friction force on the belt element is

$$F_f = 2\mu R_1 = 2\mu\left(\frac{R}{2\sin\beta}\right) = \mu R\operatorname{cosec}\beta$$

Comparing this with the flat-belt friction force $\mu R$ from [[Flat Belt Drives and Pulleys]], wedging simply replaces the apparent coefficient of friction $\mu$ with $\mu_{\text{eff}} = \mu\operatorname{cosec}\beta$. Substituting $\mu\operatorname{cosec}\beta$ directly into the capstan derivation yields the V-belt tension ratio.

> [!info] V-belt tension ratio
> For a V-belt or grooved rope running in a groove of included angle $2\beta$ (so $\beta$ is **half the groove angle**), the ratio of tight-side to slack-side driving tensions is
>
> $$\frac{T_1}{T_2} = e^{\mu\theta\operatorname{cosec}\beta} \qquad \text{or} \qquad 2.3\log_{10}\frac{T_1}{T_2} = \mu\,\theta\,\operatorname{cosec}\beta$$
>
> where $\theta$ is the angle of contact on the **smaller pulley in radians**. Raising the flat-belt ratio to the power $\operatorname{cosec}\beta$ multiplies grip sharply: for a 36° groove ($\beta = 18°$), $\operatorname{cosec}18° = 3.24$, so the effective friction more than triples.
>
> All other flat-belt relations from [[Flat Belt Drives and Pulleys]] carry over unchanged per belt: $P_{\text{belt}} = (T_1 - T_2)v$, $T_C = mv^2$, $T = \sigma A = T_1 + T_C$, and maximum power at $T_C = T/3$ with $v = \sqrt{T/(3m)}$.
>
> *(Khurmi Ch. 20, pp. 730-731)*

In catalog-based Philippine board problems (Faires and PSME Code 2008), V-belt sizing uses service and correction factors rather than a direct $\sigma A$ calculation: $\text{Design hp} = N_{sf} \times (\text{transmitted hp})$, $\text{Adjusted rated hp} = K_\theta K_L \times (\text{rated hp})$, and the number of belts is $\text{Design hp} / \text{Adjusted rated hp}$, rounded up to the next integer *(Llovido MD Reviewer, p. 43)*.

> [!tip] Quick fact
> A **V-flat drive** runs V-belts on a small grooved sheave and a large **flat-faced pulley** to avoid the cost of machining grooves into the large wheel. It is commonly used when converting an existing flat-belt drive to V-belts, and works because the large pulley already has a much larger arc of contact *(Khurmi Ch. 20, p. 731; Llovido MD Reviewer, p. 43)*.

> [!example] Worked Example 1. Number of V-belts and belt length (Khurmi Example 20.1)
> A compressor requiring 90 kW runs at about 250 r.p.m. and is driven by V-belts from a 750 r.p.m. electric motor. The compressor pulley diameter must not exceed 1 m, shaft centres are 1.75 m apart and belt speed must not exceed 1600 m/min. Each belt has cross-sectional area $A = 375\text{ mm}^2$, density $\rho = 1000\text{ kg/m}^3$ and allowable tensile stress $\sigma = 2.5\text{ MPa}$. The pulley groove angle is 35° and $\mu = 0.25$. Find the number of belts required and the length of each belt. *(Khurmi Ch. 20, pp. 731-733)*
>
> **Basis.** Open V-belt drive; governing wrap angle $\theta$ is on the smaller (motor) pulley; $2\beta = 35°$ so $\beta = 17.5°$.
>
> **1. Motor pulley diameter and angle of lap**
>
> $$d_1 = d_2\frac{N_2}{N_1} = (1.0\text{ m})\left(\frac{250\text{ r.p.m.}}{750\text{ r.p.m.}}\right) = 0.3333\text{ m}$$
>
> $$\sin\alpha = \frac{d_2 - d_1}{2x} = \frac{1.0 - 0.3333}{2(1.75)} = 0.1905 \implies \alpha = 10.98°$$
>
> $$\theta = 180° - 2(10.98°) = 158.04° = 2.758\text{ rad}$$
>
> **2. Belt speed, centrifugal tension and tight-side tension**
>
> $$v = \frac{1600\text{ m/min}}{60\text{ s/min}} = 26.67\text{ m/s}$$
>
> $$m = A\rho = (375 \times 10^{-6}\text{ m}^2)(1000\text{ kg/m}^3) = 0.375\text{ kg/m}$$
>
> $$T_C = mv^2 = (0.375\text{ kg/m})(26.67\text{ m/s})^2 = 266.7\text{ N}$$
>
> $$T = \sigma A = (2.5\text{ N/mm}^2)(375\text{ mm}^2) = 937.5\text{ N}$$
>
> $$T_1 = T - T_C = 937.5 - 266.7 = 670.8\text{ N}$$
>
> **3. Slack-side tension and power per belt**
>
> $$\mu\theta\operatorname{cosec}\beta = (0.25)(2.758)\left(\frac{1}{\sin 17.5°}\right) = (0.25)(2.758)(3.326) = 2.293$$
>
> $$\frac{T_1}{T_2} = e^{2.293} = 9.906 \implies T_2 = \frac{670.8\text{ N}}{9.906} = 67.7\text{ N}$$
>
> $$P_{\text{belt}} = (T_1 - T_2)v = (670.8 - 67.7\text{ N})(26.67\text{ m/s}) = 16\,083\text{ W} = 16.08\text{ kW}$$
>
> **4. Number of belts and pitch length**
>
> $$n = \frac{P}{P_{\text{belt}}} = \frac{90\text{ kW}}{16.08\text{ kW}} = 5.60 \implies \text{use } 6\text{ belts}$$
>
> $$L = \frac{\pi}{2}(d_2 + d_1) + 2x + \frac{(d_2 - d_1)^2}{4x} = \frac{\pi}{2}(1.0 + 0.3333) + 2(1.75) + \frac{(1.0 - 0.3333)^2}{4(1.75)}$$
>
> $$L = 2.094 + 3.500 + 0.0635 = 5.658\text{ m}$$
>
> > [!success] Answer
> > **6 belts**, each **5.66 m** long.

> [!example] Worked Example 2. Power of two V-belts and speed for maximum power (Khurmi Example 20.2)
> Power is transmitted between two shafts by a V-belt drive consisting of two belts running on equal pulleys of 300 mm pitch diameter at 1500 r.p.m. Groove angle is 30°; each belt has area $A = 750\text{ mm}^2$, density $\rho = 1200\text{ kg/m}^3$ and safe working stress $\sigma = 7\text{ MPa}$; $\mu = 0.12$. Find the power transmitted and the shaft speed at which power transmitted is a maximum. *(Khurmi Ch. 20, pp. 733-734)*
>
> **Basis.** Equal pulleys give $\theta = \pi\text{ rad}$; $2\beta = 30°$ so $\beta = 15°$.
>
> **1. Mass per metre, belt speed and tensions**
>
> $$m = A\rho = (750 \times 10^{-6}\text{ m}^2)(1200\text{ kg/m}^3) = 0.900\text{ kg/m}$$
>
> $$v = \frac{\pi d N}{60} = \frac{\pi(0.300\text{ m})(1500\text{ r.p.m.})}{60\text{ s/min}} = 23.56\text{ m/s}$$
>
> $$T_C = mv^2 = (0.900\text{ kg/m})(23.56\text{ m/s})^2 = 499.7\text{ N}$$
>
> $$T = \sigma A = (7\text{ N/mm}^2)(750\text{ mm}^2) = 5250\text{ N} \implies T_1 = 5250 - 499.7 = 4750.3\text{ N}$$
>
> $$\mu\theta\operatorname{cosec}\beta = (0.12)(\pi)\left(\frac{1}{\sin 15°}\right) = (0.12)(3.1416)(3.864) = 1.457$$
>
> $$\frac{T_1}{T_2} = e^{1.457} = 4.291 \implies T_2 = \frac{4750.3\text{ N}}{4.291} = 1107.0\text{ N}$$
>
> **2. Power transmitted by two belts**
>
> $$P = n(T_1 - T_2)v = 2(4750.3 - 1107.0\text{ N})(23.56\text{ m/s}) = 171\,690\text{ W} = 171.7\text{ kW}$$
>
> **3. Shaft speed for maximum power**
>
> $$T_C = \frac{T}{3} \implies mv_{\max}^2 = \frac{5250\text{ N}}{3} = 1750\text{ N}$$
>
> $$v_{\max} = \sqrt{\frac{1750\text{ N}}{0.900\text{ kg/m}}} = 44.10\text{ m/s}$$
>
> $$N_{\max} = \frac{60\,v_{\max}}{\pi d} = \frac{60(44.10\text{ m/s})}{\pi(0.300\text{ m})} = 2807\text{ r.p.m.}$$
>
> > [!success] Answer
> > Power transmitted is **171.7 kW**; maximum power occurs at **2807 r.p.m.**

## 3. Fibre rope drives

Picture a multi-grooved cast-iron flywheel several metres across in an older textile mill or heavy workshop, carrying a dozen thick braided manila or cotton ropes across a 30 m bay to overhead line shafts. Flat belts become too heavy and sag excessively beyond 8 m, whereas fibre ropes span up to 60 m while wedging into 45° sheave grooves to carry large power smoothly. A fibre rope fails in service when internal friction between twisted yarns grinds the fibres to dust during repeated bending over small sheaves, or when moisture rots unlubricated strands *(Khurmi Ch. 20, pp. 739-741)*.

> [!info] Rope drives and fibre ropes
> Rope drives transmit **large power over long centre distances**: **fibre ropes** operate up to about **60 m** between pulleys, and **wire ropes** up to **150 m** (compared with about **8 m** for flat belts).
>
> Fibre ropes are woven from **hemp, manila or cotton**. Because hemp and manila fibres are coarse and rough, they are dressed with **tar, tallow or graphite** to cut internal yarn-on-yarn abrasion and seal out moisture. Hemp suits hand-operated hoists and tie ropes. **Manila** ropes are stronger and more durable than cotton, whereas cotton ropes are softer, smoother and easier to bend over smaller sheaves at higher cost.
>
> Power-transmission rope diameters are usually **38 to 50 mm**, and commercial size is specified by **girth** (circumference). Khurmi quotes breaking loads of roughly $500\,d^2$ for manila and $350\,d^2$ for cotton with $d$ in mm.[^fibre]
>
> *(Khurmi Ch. 20, pp. 739-740)*

> [!info] Fibre rope sheave
> Fibre rope sheaves are cut with a standard groove angle of **45°** (so $\beta = 22.5°$). Like a V-belt, the fibre rope is **pinched between the groove walls** and must not touch the groove bottom, giving the exact same wedged tension ratio:
>
> $$\frac{T_1}{T_2} = e^{\mu\theta\operatorname{cosec}\beta} \qquad \text{or} \qquad 2.3\log_{10}\frac{T_1}{T_2} = \mu\,\theta\,\operatorname{cosec}\beta$$
>
> To keep internal bending wear low, sheave pitch diameter is taken as **$40d$** proper (**$36d$** minimum, where $d$ is rope diameter), with **at most 24 grooves** on one sheave.
>
> *(Khurmi Ch. 20, pp. 740-741)*

![[15.6-03-rope-sheave.webp|460]]
*Fig. 20.6. (a) Fibre rope wedged in a 45° groove with bottom clearance; (b) multi-groove cast-iron sheave for fibre ropes (Khurmi Ch. 20, p. 740).*

> [!tip] Quick fact
> Maximum centre distances: **flat belts 8 m**, **fibre ropes 60 m**, **wire ropes 150 m**. Fibre rope sheaves use a **45° groove** ($\beta = 22.5°$), diameter **$40d$ proper ($36d$ min.)** and **$\le 24$ grooves** *(Khurmi Ch. 20, pp. 739-741)*.

> [!example] Worked Example 3. Rope pulley at maximum power (Khurmi Example 20.6)
> A 3.6 m diameter rope pulley has 15 grooves of 45° angle, angle of contact 170°, $\mu = 0.28$, maximum rope tension $T = 960\text{ N}$ and rope mass $m = 1.5\text{ kg/m}$. Find the pulley speed and power transmitted under maximum-power conditions. *(Khurmi Ch. 20, p. 741)*
>
> **Basis.** Maximum power occurs when $T_C = T/3$ and $T_1 = 2T/3$; $2\beta = 45°$ so $\beta = 22.5°$; $\theta = 170° = 2.967\text{ rad}$.
>
> **1. Belt velocity and pulley speed**
>
> $$v = \sqrt{\frac{T}{3m}} = \sqrt{\frac{960\text{ N}}{3(1.5\text{ kg/m})}} = 14.61\text{ m/s}$$
>
> $$N = \frac{60\,v}{\pi D} = \frac{60(14.61\text{ m/s})}{\pi(3.6\text{ m})} = 77.5\text{ r.p.m.}$$
>
> *(Khurmi rounds $v$ early and prints 76.8 r.p.m.)*
>
> **2. Driving tensions and total power**
>
> $$T_1 = \frac{2}{3}T = \frac{2}{3}(960\text{ N}) = 640\text{ N}$$
>
> $$\mu\theta\operatorname{cosec}\beta = (0.28)(2.967)\left(\frac{1}{\sin 22.5°}\right) = (0.28)(2.967)(2.613) = 2.171$$
>
> $$\frac{T_1}{T_2} = e^{2.171} = 8.766 \implies T_2 = \frac{640\text{ N}}{8.766} = 73.0\text{ N}$$
>
> $$P = n(T_1 - T_2)v = 15(640 - 73.0\text{ N})(14.61\text{ m/s}) = 124\,220\text{ W} = 124.2\text{ kW}$$
>
> > [!success] Answer
> > Pulley speed **77.5 r.p.m.** and maximum power **124.2 kW**.

> [!example] Worked Example 4. Rope tensions on the point of slipping (Khurmi Example 20.7)
> A rope pulley carrying 10 ropes runs at 1500 m/min and transmits 115 kW. Angle of lap is 180°, groove angle is 45°, $\mu = 0.2$ and each rope has mass $m = 0.6\text{ kg/m}$. Assuming the ropes are on the point of slipping, find the total tensions on the tight and slack sides of each rope. *(Khurmi Ch. 20, pp. 741-742)*
>
> **Basis.** $v = 1500/60 = 25\text{ m/s}$; $\theta = \pi\text{ rad}$; $\beta = 22.5°$. Total tension equals driving tension plus centrifugal tension ($T_{t1} = T_1 + T_C$, $T_{t2} = T_2 + T_C$).
>
> **1. Driving tensions $T_1$ and $T_2$ per rope**
>
> $$T_1 - T_2 = \frac{P}{n\,v} = \frac{115\,000\text{ W}}{10(25\text{ m/s})} = 460\text{ N}$$
>
> $$\frac{T_1}{T_2} = e^{\mu\theta\operatorname{cosec}\beta} = e^{0.2\pi\operatorname{cosec}22.5°} = e^{1.642} = 5.165$$
>
> $$T_2(5.165 - 1) = 460\text{ N} \implies T_2 = \frac{460\text{ N}}{4.165} = 110.4\text{ N}$$
>
> $$T_1 = 460 + 110.4 = 570.4\text{ N}$$
>
> **2. Centrifugal tension and total tensions**
>
> $$T_C = mv^2 = (0.6\text{ kg/m})(25\text{ m/s})^2 = 375.0\text{ N}$$
>
> $$T_{t1} = T_1 + T_C = 570.4 + 375.0 = 945.4\text{ N}$$
>
> $$T_{t2} = T_2 + T_C = 110.4 + 375.0 = 485.4\text{ N}$$
>
> > [!success] Answer
> > Total tight-side tension **945.4 N** and total slack-side tension **485.4 N** per rope.

## 4. Wire ropes

Picture a bundled steel cable composed of six helical strands wound around a lubricated fibre core, lifting a loaded mine cage up a 300 m vertical shaft over a large overhead head-sheave. Unlike V-belts or fibre ropes, a wire rope **rests on the rounded bottom of the sheave groove** rather than wedging between the sidewalls, because pinching steel wires in a narrow V-groove would crush the strands and ruin the rope within hours. A wire rope fails gradually rather than snapping without warning: outer wires fatigue and break one by one from cyclic bending over sheaves and abrasion against drums, giving inspectors visible broken-wire warnings before sudden rupture *(Khurmi Ch. 20, p. 744)*.

> [!info] Wire rope construction and materials
> Wire ropes are used in **elevators, mine hoists, cranes, conveyors, hauling devices and suspension bridges**. Individual wires are **cold drawn** from steel; because cold drawing aligns and refines the metal grain structure, a wire's **tensile strength increases as its diameter decreases**. Standard grades (120 to 200 in Khurmi) reach **1200 to 2400 MPa**.
>
> Wires (commonly **7, 19 or 37**) are twisted into a **strand**, and strands (usually **6 or 8**) are helically laid around a central **core** of hemp, jute, asbestos or soft steel wire (independent wire rope core, IWRC). Hemp or jute cores hold lubricant and cushion the strands; **asbestos or wire cores** are used near radiant heat (furnace and hot-ladle cranes) or where heavy multilayer drum winding would crush a fibre core.
>
> Materials in order of rising strength: wrought iron ($\sigma_u < 100\text{ ksi}$), traction steel (180–190 ksi), mild plow steel MPS (180–210 ksi), plow steel PS (210–280 ksi), **improved plow steel IPS** (240–280 ksi), and very-high-strength steel VHS (280–340 ksi, about 15% stronger than IPS).
>
> *(Khurmi Ch. 20, p. 744; Llovido MD Reviewer, p. 50)*

Compared with fibre ropes, wire ropes are lighter for the same load, run silently, absorb shock loads, last longer, **do not fail suddenly**, and operate at higher mechanical efficiency and lower lifecycle cost *(Khurmi Ch. 20, p. 744)*.

![[15.6-04-wire-rope-sections.webp|440]]
*Fig. 20.7. Cross-sections of standard 6-strand wire ropes around a central core: (a) $6 \times 7$, (b) $6 \times 19$ and (c) $6 \times 37$ (Khurmi Ch. 20, p. 745).*

> [!info] Lay and preforming of wire ropes
> 1. **Cross or regular lay:** wires in each strand are twisted **opposite** to the direction the strands are twisted around the core. Opposing twists balance internal torque so the rope resists kinking and untwisting; regular lay is therefore the **most popular** general-purpose choice.
> 2. **Parallel or Lang's lay:** wires and strands are twisted in the **same direction**. This exposes a longer arc of each outer wire to the sheave, giving better bearing surface, greater flexibility and superior abrasion resistance, but it is harder to splice and tends to **spin or untwist** under free hanging loads. Lang's lay is therefore restricted to lifts and hoists **running in guide ways** and to haulage ropes.
> 3. **Composite or reverse laid:** wires in adjacent strands are twisted in opposite directions.
>
> **Preformed vs. non-preformed:** in a **preformed** wire rope, each strand is mechanically shaped into its final helix before assembly so the wires carry little residual bending stress when unloaded and do not fly apart if cut; **non-preformed** strands are forced into place and retain high internal stress. Right-hand lay is standard.
>
> *(Khurmi Ch. 20, p. 745; Llovido MD Reviewer, p. 50)*

![[15.6-05-wire-rope-lays.webp|460]]
*Fig. 20.8. Wire rope lays: (a) cross or regular lay, (b) parallel or Lang's lay and (c) composite or reverse laid (Khurmi Ch. 20, p. 745).*

> [!info] Designation and applications (Khurmi Table 20.5)
> A wire rope is designated by **(number of strands) × (wires per strand)**:
> - **$6 \times 7$** (coarse laid): thick outer wires resist severe abrasion and corrosion, but stiffness demands huge sheaves; used for mine haulage, tramways, rigging and guard rails.
> - **$6 \times 19$** (standard hoisting): the balanced compromise between wear resistance and bending flexibility; used for mines, quarries, cranes, dredges, draglines and elevators.
> - **$6 \times 37$** (extra flexible): many fine wires tolerate sharp bends over compact sheaves where abrasion is mild; used for steel-mill ladle cranes, winches and high-speed elevators.
> - **$8 \times 19$** (extra flexible): eight smaller strands around a larger core for high-speed elevator and crane service.
>
> *(Khurmi Ch. 20, p. 745; Llovido MD Reviewer, p. 50)*

**Table 20.2. Wire rope properties, factors of safety and sheave ratios** *(Khurmi Ch. 20, pp. 746-748; Llovido MD Reviewer, pp. 51-52)*

| Property | Khurmi SI ($d$ in mm) | Faires / Llovido US ($D_r$ in inches) |
|---|---|---|
| $6 \times 7$ rope | $W_u = 600\,d^2\text{ N}$, $w = 0.0347\,d^2\text{ N/m}$, $d_w = 0.106\,d$, $A = 0.38\,d^2$ | $w = 1.52\,D_r^2\text{ lb/ft}$, $D_w = 0.111\,D_r$, $A_m = 0.38\,D_r^2$, $E_r = 13 \times 10^6\text{ psi}$ |
| $6 \times 19$ rope | $W_u = 595\,d^2\text{ N}$, $w = 0.0363\,d^2\text{ N/m}$, $d_w = 0.063\,d$, $A = 0.38\,d^2$ | $w = 1.60\,D_r^2\text{ lb/ft}$ ($1.76\,D_r^2$ IWRC), $D_w = 0.067\,D_r$, $A_m = 0.40\,D_r^2$, $E_r = 12 \times 10^6\text{ psi}$ |
| $6 \times 37$ rope | $d_w = 0.045\,d$, $A = 0.38\,d^2$ | $w = 1.55\,D_r^2\text{ lb/ft}$ ($1.71\,D_r^2$ IWRC), $D_w = 0.048\,D_r$, $A_m = 0.40\,D_r^2$, $E_r = 12 \times 10^6\text{ psi}$ |
| $8 \times 19$ rope | $d_w = 0.050\,d$, $A = 0.35\,d^2$ | n/a |
| $6 \times 19$ breaking strength | $1800\text{ MPa}$ wire: $595\,d^2\text{ N}$ | VHS $48\,D_r^2$, IPS $42\,D_r^2$, PS $36\,D_r^2$, MPS $32\,D_r^2$ tons (IWRC $\times 1.075$) |
| Min. / preferred sheave $D$ | $6\times 7$: $42d / 72d$; $6\times 19$: $30d / 45d$ (hoists $60d / 100d$); $6\times 37$: $18d / 27d$; $8\times 19$: $21d / 31d$ | Same ratios ($42/72$, $30/45$, $18/27$) |
| Static factor of safety | Mine hoists: $\le 150\text{ m}$ depth 8; 300–600 m 7; 600–900 m 6; $>900\text{ m}$ 5; cranes 6; hot ladle 8; slings 8; guys 3.5 | Guys 3.5; misc. hoists 5; haulage/cranes/derricks 6; small hoists 7; hot ladle cranes 8 |

For elevator **traction drives** (where a wire rope wraps over a grooved drive sheave without a winding drum), the limiting tension ratio is $F_1/F_2 = e^{f\theta}$, with typical friction coefficients $f$ of **0.12** dry (**0.085** wet, **0.07** greasy) on iron or steel sheaves, **0.235** dry on wood-lined sheaves, and **0.495** dry on rubber- or leather-lined sheaves *(Llovido MD Reviewer, p. 53)*.

> [!tip] Quick fact
> Splicing a wire rope cuts its strength by **25 to 30%**, so splices are avoided on hoists. End-fastener efficiencies: **zinc-filled socket 100%**, thimble with tucks **90%**, offset thimble with clips **90%**, regular thimble with clips **85%**, three-bolt clamps **75%**. Helical drum grooves have a **pitch slightly larger than the rope diameter** so adjacent coils do not rub *(Khurmi Ch. 20, pp. 748-749)*.

## 5. Stresses in wire ropes and design

Picture a mine cage hanging at the bottom of a 300 m shaft just as the hoist drum engages: the top section of rope passing over the head sheave feels four distinct mechanical demands at once. It carries the hanging payload $W$, the dead weight $w$ of 300 m of steel cable dangling below it, the sharp bending stress $\sigma_b$ of curving around the head sheave of diameter $D$, and the dynamic jerk of accelerating the whole mass upward (or absorbing a sudden start). Sizing a hoisting rope means converting each of those physical demands into an equivalent axial load and verifying that the rope's breaking load stays safely above every operating condition *(Khurmi Ch. 20, pp. 749-752)*.

![[15.6-12-wire-rope-hoist-loads.webp|520]]
*Fig. 20.11. Hoisting wire rope geometry over a head sheave of diameter $D$ and comparison of the three effective load cases (normal working, accelerating and starting with no slack) against the breaking load $W_u$.*

> [!info] Loads and stresses in a hoisting wire rope
> For a payload $W$ (N), total weight of hanging rope $w = (\text{unit weight}) \times L$ (N) and net metallic cross-sectional area $A$ ($\text{mm}^2$):
>
> 1. **Direct tensile stress:** $\sigma_d = \dfrac{W + w}{A}$
> 2. **Bending stress over a sheave or drum of diameter $D$ (Reuleaux):** when a single wire of diameter $d_w$ bends to radius $D/2$, elementary beam curvature ($\sigma = E y / R$) gives
>
>    $$\sigma_b = \frac{E_r\,d_w}{D} \qquad W_b = \sigma_b A = \frac{E_r\,d_w\,A}{D}$$
>
>    where $E_r \approx \mathbf{84\text{ GPa}} = 84\text{ kN/mm}^2$ is the effective modulus of the twisted steel rope (about $\frac{3}{8}E$ of solid steel wire, because helical strands elongate by tightening as well as stretching; $77\text{ GPa}$ for wrought iron).
> 3. **Acceleration load:** reaching rope speed $v$ (m/min) in $t$ seconds gives upward acceleration $a = \dfrac{v}{60t}$ ($\text{m/s}^2$) and inertia load
>
>    $$W_a = \frac{W + w}{g}\,a$$
>
> 4. **Starting load (no slack):** suddenly taking up the full static load doubles the static force (impact factor 2):
>
>    $$W_{st} = 2(W + w)$$
>
>    If there is initial slack $h$ before the rope goes taut, the impact-stress relation from [[Introduction to Machine Design]] applies.
> 5. **Effective loads to check:**
>    - Normal working: $W_{\text{work}} = W + w + W_b$
>    - Accelerating: $W_{\text{acc}} = W + w + W_b + W_a$
>    - Starting (no slack): $W_{\text{start}} = W_{st} + W_b = 2(W + w) + W_b$
>
> Elastic stretch of a rope under load $F$ over length $L$ is $\delta = \dfrac{FL}{A_m E_r}$ *(Llovido MD Reviewer, p. 51)*.
>
> *(Khurmi Ch. 20, pp. 749-752)*

> [!warning] Convention split: Khurmi vs. Faires / Llovido on wire-rope bending and factor of safety
> Two conventions appear on Philippine ME board problems:
> - **Khurmi (SI):** uses rope modulus $E_r = 84\text{ GPa}$ in $\sigma_b = E_r d_w / D$ and computes static factor of safety as $\text{FS} = \dfrac{W_u}{W + w + W_b}$.
> - **Faires / Llovido (US units):** uses solid-wire modulus $E = 30 \times 10^6\text{ psi}$ in $\sigma_b = E D_w / D_s$ (while keeping $E_r = 12 \times 10^6\text{ psi}$ for axial stretch $\delta$) and defines static factor of safety by subtracting the bending load from the breaking load first:
>
> $$N = \frac{F_u - F_b}{F_t}$$
>
> Always check which formula matches the unit system and given modulus in the problem statement *(Khurmi Ch. 20, pp. 750-752; Llovido MD Reviewer, p. 51)*.

> [!info] Wire rope design procedure (Khurmi)
> 1. Select the rope construction ($6 \times 7$, $6 \times 19$, $6 \times 37$, $8 \times 19$) for the application.
> 2. Multiply the payload $W$ by a **design factor of safety equal to 2 to 2.5 times** the Table 20.2 working value to allow up front for rope weight, bending and acceleration.
> 3. Equate the rope's breaking-load formula (e.g. $595\,d^2$ for $6 \times 19$) to the design load and round $d$ up to a standard rope diameter.
> 4. Compute $d_w$ and metallic area $A$ from Table 20.2.
> 5. Compute $w$, $W_b$, $W_a$ and $W_{st}$, then form the three effective loads.
> 6. Verify that the actual factors of safety ($W_u / W_{\text{eff}}$) meet or exceed the Table 20.2 minimum.
>
> *(Khurmi Ch. 20, p. 752)*

> [!tip] Quick fact
> Because $W_{st} = 2(W + w)$ doubles the entire static weight at start-up with no slack, the **starting factor of safety is always the lowest** of the three checks. Using a larger sheave $D$ directly cuts bending load $W_b = E_r d_w A / D$ *(Khurmi Ch. 20, pp. 751-752)*.

> [!example] Worked Example 5. Wire rope for a mine hoist (Khurmi Example 20.10)
> Select a suitable wire rope for a vertical mine hoist lifting a load $W = 55\text{ kN}$ from a depth of $300\text{ m}$. A rope speed of $500\text{ m/min}$ is reached in $10\text{ s}$. *(Khurmi Ch. 20, pp. 753-754)*
>
> **Basis.** $6 \times 19$ hoisting rope ($1800\text{ MPa}$ wire: $W_u = 595\,d^2\text{ N}$, $w_{\text{unit}} = 0.0363\,d^2\text{ N/m}$, $d_w = 0.063\,d$, $A = 0.38\,d^2$); preferred mine-hoist sheave $D = 100d$; $E_r = 84\,000\text{ N/mm}^2$.
>
> **1. Preliminary rope diameter**
>
> Table 20.2 gives a working factor of safety of 7 for 300 to 600 m depth. Using a design factor of $15$ (about $2.1 \times 7$):
>
> $$\text{Design load} = 15 \times 55\text{ kN} = 825\text{ kN} = 825\,000\text{ N}$$
>
> $$595\,d^2 = 825\,000 \implies d = \sqrt{\frac{825\,000}{595}} = 37.24\text{ mm} \implies \text{use } d = 38\text{ mm}$$
>
> $$d_w = 0.063(38\text{ mm}) = 2.394\text{ mm} \qquad A = 0.38(38\text{ mm})^2 = 548.7\text{ mm}^2$$
>
> **2. Rope weight, bending load, acceleration load and starting load**
>
> $$w = 0.0363(38)^2\text{ N/m} \times 300\text{ m} = 15\,725\text{ N}$$
>
> $$D = 100d = 3800\text{ mm} \implies \sigma_b = \frac{E_r d_w}{D} = \frac{(84\,000\text{ N/mm}^2)(2.394\text{ mm})}{3800\text{ mm}} = 52.92\text{ MPa}$$
>
> $$W_b = \sigma_b A = (52.92\text{ N/mm}^2)(548.7\text{ mm}^2) = 29\,038\text{ N}$$
>
> $$a = \frac{v}{60t} = \frac{500\text{ m/min}}{(60\text{ s/min})(10\text{ s})} = 0.8333\text{ m/s}^2$$
>
> $$W_a = \frac{W + w}{g}\,a = \frac{55\,000 + 15\,725\text{ N}}{9.81\text{ m/s}^2}(0.8333\text{ m/s}^2) = 6008\text{ N}$$
>
> $$W_{st} = 2(W + w) = 2(55\,000 + 15\,725\text{ N}) = 141\,450\text{ N}$$
>
> **3. Effective loads and actual factors of safety**
>
> $$W_{\text{work}} = 55\,000 + 15\,725 + 29\,038 = 99\,763\text{ N}$$
>
> $$W_{\text{acc}} = 99\,763 + 6008 = 105\,771\text{ N}$$
>
> $$W_{\text{start}} = 141\,450 + 29\,038 = 170\,488\text{ N}$$
>
> Using the design breaking load of $825\,000\text{ N}$ as Khurmi does:[^ex2010]
>
> $$\text{FS}_{\text{work}} = \frac{825\,000}{99\,763} = 8.27 \qquad \text{FS}_{\text{acc}} = \frac{825\,000}{105\,771} = 7.80 \qquad \text{FS}_{\text{start}} = \frac{825\,000}{170\,488} = 4.84$$
>
> > [!success] Answer
> > Select a **38 mm $6 \times 19$ wire rope** on a **3800 mm** sheave; working factor of safety is **8.27** (accelerating **7.80**, starting **4.84**; using the full 38 mm breaking load $595(38)^2 = 859.2\text{ kN}$ raises these to 8.61, 8.12 and 5.04).

## 6. Chain geometry

Picture a steel bicycle or motorcycle drive: a loop of hinged metal links wrapping around two toothed steel wheels called sprockets. Because each link pin drops positively into a tooth pocket rather than relying on friction, the drive **cannot slip**, locking the speed ratio to the exact tooth count regardless of load or oil mist. Because the links themselves are rigid straight bars, however, a chain wrapped around a sprocket forms a **regular polygon** rather than a smooth circle, which sets every geometric equation in chain design *(Khurmi Ch. 21, pp. 759-761)*.

> [!info] Why chains are used
> Chains provide a **positive, zero-slip drive** for short to moderate centre distances (up to about **8 m**), belt speeds up to **25 m/s** and powers up to **110 kW** in bicycles, motorcycles, agricultural machinery, conveyors and rolling mills.
>
> **Advantages:** no slip (exact velocity ratio); compact and narrower than belts; works at short or moderate centres; mechanical efficiency **up to 98%**; imposes **less radial load on shafts and bearings** than belts because no high initial tension is needed; can drive several shafts from one chain; single-stage speed ratio **8 to 10**; operates reliably in damp, dusty or oily conditions.
>
> **Disadvantages:** higher manufacturing cost; requires accurate shaft alignment, proper lubrication and periodic slack adjustment; suffers **chordal velocity fluctuation** that worsens as pin wear stretches the pitch.
>
> *(Khurmi Ch. 21, pp. 759-760)*

![[15.6-06-chain-terms.webp|360]]
*Fig. 21.2. Chain drive geometry: pitch $p$ forms a chord of the pitch circle of diameter $D$, subtending pitch angle $\theta = 360°/T$ per tooth (Khurmi Ch. 21, p. 761).*

> [!info] Pitch and pitch circle diameter
> The **pitch** $p$ is the distance between the hinge centres of two adjacent links. When the chain wraps a sprocket of $T$ teeth, the hinge centres lie on the **pitch circle** of diameter $D$, and each rigid link forms a **chord** subtending the pitch angle $\theta = 360°/T$. Splitting the isosceles triangle in half gives $\sin(\theta/2) = (p/2)/(D/2)$, so
>
> $$p = D\sin\left(\frac{180°}{T}\right) \qquad D = p\operatorname{cosec}\left(\frac{180°}{T}\right) \qquad D_o = D + 0.8\,d_1$$
>
> where $d_1$ is the roller diameter and $D_o$ is the sprocket outside diameter. The angle $\theta/2$ through which each link pivots as it seats onto or leaves a sprocket tooth is the **angle of articulation**; smaller articulation angles (more teeth) mean less pin wear.
>
> *(Khurmi Ch. 21, p. 761; Llovido MD Reviewer, p. 46)*

> [!info] Velocity ratio, chain speed, number of links and centre distance
> $$\text{V.R.} = \frac{N_1}{N_2} = \frac{T_2}{T_1} \qquad v = \frac{\pi D N}{60} \approx \frac{T\,p\,N}{60}$$
>
> Treating the chain path like an open belt measured in pitches gives the **number of chain links (pitches)** $K$ and total chain length $L = K p$:
>
> $$K = \frac{T_1 + T_2}{2} + \frac{2x}{p} + \left(\frac{T_2 - T_1}{2\pi}\right)^2\frac{p}{x}$$
>
> *(Llovido and Faires write the last term with $40C$ in the denominator since $4\pi^2 = 39.48 \approx 40$: $L_{\text{pitches}} \approx 2C + \frac{N_2 + N_1}{2} + \frac{(N_2 - N_1)^2}{40C}$, with $C$ in pitches.)*
>
> Always round $K$ **up to an even integer** so alternating inner (roller) links and outer (pin) links close cleanly without needing a weaker cranked offset link. Once even $K$ is chosen, the exact centre distance is
>
> $$x = \frac{p}{4}\left[K - \frac{T_1 + T_2}{2} + \sqrt{\left(K - \frac{T_1 + T_2}{2}\right)^2 - 8\left(\frac{T_2 - T_1}{2\pi}\right)^2}\right]$$
>
> Subtract **2 to 5 mm** from the theoretical $x$ to allow slight initial sag on the slack strand. Recommended centre distance is **30 to 50 pitches** (or roughly $D_2 + D_1/2$) so the arc of contact on the small sprocket stays at least **120°**.
>
> *(Khurmi Ch. 21, pp. 762-763; Llovido MD Reviewer, p. 48)*

![[15.6-07-chain-length.webp|420]]
*Fig. 21.3. Open chain drive between sprockets centred at $O_1$ and $O_2$ showing pitch $p$ and centre distance $x$ (Khurmi Ch. 21, p. 762).*

> [!tip] Quick fact
> Always use the exact chord relation **$D = p\operatorname{cosec}(180°/T)$** rather than the circular arc approximation $Tp/\pi$. Round chain links $K$ to an **even number** and give the small sprocket an **odd number of teeth** so each tooth contacts every roller equally and wears evenly *(Khurmi Ch. 21, pp. 761-762; Llovido MD Reviewer, p. 48)*.

## 7. Chain types, strength and drive design

Picture a bush roller chain running inside an enclosed steel oil-bath guard between an industrial motor and a reciprocating compressor. Inside every link, a hardened alloy-steel pin rotates inside a hardened steel bush while a free-turning outer roller cushions the impact as the link drops into each sprocket tooth valley. In service, a chain fails when lubricant starves the pin-bush joint so wear elongates the pitch until the rollers ride up the tooth tips, when fatigue cracks the link plates under shock loads, or when excessive speed causes roller-tooth impact and galling *(Khurmi Ch. 21, pp. 763-766; Llovido MD Reviewer, pp. 44-45)*.

> [!info] Classes of chains
> 1. **Hoisting and hauling chains** (speeds up to **0.25 m/s**): welded oval-link chains for hoists and anchors, or square-link chains for cranes and dredges (cheaper, but prone to kinking on overload).
> 2. **Conveyor chains** (up to about **2 m/s**): detachable (hook-joint) or closed-joint links cast in **malleable cast iron**; low cost but not smooth running.
> 3. **Power-transmitting chains:**
>    - **Block or bush chain:** early design; noisy from sliding contact on sprocket teeth.
>    - **Bush roller chain:** built from alloy-steel pins, bushes, free-turning rollers, inner (roller link) plates and outer (pin link) plates. The rotating roller protects sprocket teeth from sliding wear; built in **simplex (1-strand), duplex (2-strand) and triplex (3-strand)** widths.
>    - **Silent (inverted-tooth) chain:** flat toothed link plates engage sprocket teeth like a flexible rack. As pin wear lengthens the pitch, the angled link flanks ride slightly farther out on the sprocket teeth to a larger pitch radius, **automatically compensating for stretch** and running quietly at high speed.
>
> *(Khurmi Ch. 21, pp. 763-766; Llovido MD Reviewer, pp. 44-45)*

![[15.6-08-bush-roller-chain.webp|440]]
*Fig. 21.7. Bush roller chain assembly: pin, bush, free-turning roller, inner (roller link) plates and outer (pin link) plates (Khurmi Ch. 21, p. 764).*

![[15.6-09-roller-chain-strands.webp|440]]
*Fig. 21.8. Simplex, duplex and triplex roller chains with transverse pitch $p_t$ (Khurmi Ch. 21, p. 765).*

![[15.6-10-silent-chain.webp|400]]
*Fig. 21.9. Silent (inverted-tooth) chain showing angled link flanks that ride out as pitch stretches (Khurmi Ch. 21, p. 765).*

**Table 21.1. ANSI roller chain numbering and lubrication classes** *(Llovido MD Reviewer, pp. 46-49)*

| ANSI Chain No. | 25 | 35 | 40 / 41 | 50 | 60 | 80 | 100 | 120 | 140 | 160 | 180 | 200 | 240 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Pitch $p$ (in) | 1/4 | 3/8 | 1/2 | 5/8 | 3/4 | 1 | 1¼ | 1½ | 1¾ | 2 | 2¼ | 2½ | 3 |

In ANSI numbering, drop the last digit (which marks construction: 0 = standard roller, 1 = lightweight, 5 = rollerless bushing) and divide the remaining number by **8** to get the pitch in inches (e.g., No. 60 $\to 6/8 = 3/4\text{ in}$; No. 120 $\to 12/8 = 1.5\text{ in}$). The maximum allowable pitch for a sprocket turning at $n$ r.p.m. is $p \le (900/n)^{2/3}$ with $p$ in inches *(Llovido MD Reviewer, p. 48)*.

Lubrication scales with chain speed $v_{\max}$: **Type I (manual)** brush/can up to **300 fpm** (1.5 m/s), **Type II (drip)** up to **1300 fpm** (6.6 m/s), **Type III (oil bath or disc)** up to **2300 fpm** (11.7 m/s), and **Type IV (oil stream)** via circulating pump above 2300 fpm. Recommended oil viscosity rises with ambient temperature: SAE 20 (20–40 °F), SAE 30 (40–100 °F), SAE 40 (100–120 °F) and SAE 50 (120–140 °F) *(Llovido MD Reviewer, pp. 47, 49)*.

> [!info] Strength, loads and service factor
> Factor of safety is $\text{FS} = W_B / W$, where breaking load $W_B$ comes from standard tables (Khurmi Table 21.1) or the quick estimate **$W_B \approx 106\,p^2\text{ N}$** for roller chains ($p$ in mm) and **$106\,p\text{ N}$ per mm of width** for silent chains. The total driving-side load sums tangential pull, centrifugal tension and catenary sag:
>
> $$W = F_T + F_C + F_S = \frac{P}{v} + m v^2 + k\,m\,g\,x$$
>
> where $k = 2$ to $6$ for drives inclined under 40° to the horizontal, or $1$ to $1.5$ above 40°. Rated power based on breaking load is $P = \dfrac{W_B\,v}{n\,K_S}$.
>
> **Service factor** $K_S = K_1 K_2 K_3$:
> - Load factor $K_1$: **1.0** constant, **1.25** mild shock, **1.5** heavy shock.
> - Lubrication factor $K_2$: **0.8** continuous, **1.0** drop, **1.5** periodic.
> - Rating factor $K_3$: **1.0** (8 h/day), **1.25** (16 h/day), **1.5** (continuous 24 h/day).
>
> *(Khurmi Ch. 21, pp. 767-769)*

> [!info] Chordal action and minimum sprocket teeth
> Because a chain wraps a sprocket as a polygon rather than a circle, the perpendicular distance from the sprocket centre to the incoming link rises and falls between $d/2$ and $\frac{d}{2}\cos(\theta/2)$ once per tooth. The linear chain speed therefore pulses between
>
> $$v_{\max} = \frac{\pi d N}{60} \qquad \text{and} \qquad v_{\min} = v_{\max}\cos\left(\frac{\theta}{2}\right)$$
>
> This **chordal (polygonal) action** drops rapidly as tooth count increases: speed variation is about **4% at 11 teeth**, **1.6% at 17 teeth** and **1% at 24 teeth**. Use at least **17 teeth** on the driving sprocket for moderate speeds and **21 teeth** for high speeds (Llovido recommends $N_{\min} = 12$ very low, $17$ low, $21$ moderate, $25$ high and $23$ speed-increasing). Khurmi Table 21.5 recommends roller-chain pinion teeth of **31, 27, 25, 23, 21 and 17** for velocity ratios 1 through 6.
>
> *(Khurmi Ch. 21, pp. 769-770; Llovido MD Reviewer, p. 48)*

![[15.6-11-chordal-action.webp|420]]
*Fig. 21.11. Chordal action: link AB rides at radius $d/2$ in (a) and drops to $(d/2)\cos(\theta/2)$ in (b), causing cyclic chain-speed fluctuation (Khurmi Ch. 21, p. 769).*

> [!tip] Quick fact
> Enclosed, lubricated roller chains run up to about **20 m/s** and silent chains up to **40 m/s**. Minimum pinion teeth: **17** (moderate speed) and **21** (high speed); speed variation drops from **4%** (11 teeth) to **1.6%** (17 teeth) to **1%** (24 teeth) *(Khurmi Ch. 21, pp. 768-770)*.

> [!info] Chain drive design procedure
> 1. Compute velocity ratio $\text{V.R.} = N_1/N_2$.
> 2. Pick pinion teeth $T_1$ from Table 21.5 and compute wheel teeth $T_2 = T_1 \times \text{V.R.}$
> 3. Compute design power $P_{\text{design}} = P \times K_S$ using $K_S = K_1 K_2 K_3$.
> 4. Select chain number and number of strands from the power-rating table (Khurmi Table 21.4).
> 5. Read pitch $p$, roller diameter $d_1$ and breaking load $W_B$ from Table 21.1.
> 6. Compute pitch circle diameters $d_1, d_2$ and pitch-line velocity $v = \pi d_1 N_1 / 60$.
> 7. Compute chain load $W = P/v$ and check $\text{FS} = W_B/W$ against Table 21.2.
> 8. Select centre distance $x$ (30 to 50 pitches, minus 2 to 5 mm for sag), compute even link count $K$ and chain length $L = Kp$.
>
> *(Khurmi Ch. 21, p. 772)*

> [!example] Worked Example 6. Roller chain for a compressor (Khurmi Example 21.1)
> Design a roller chain drive for a 15 kW electric motor at 1000 r.p.m. driving a compressor at 350 r.p.m. Minimum centre distance is 500 mm, and the compressor operates 16 hours per day under heavy shock load with drop lubrication. *(Khurmi Ch. 21, pp. 772-774)*
>
> **Basis.** $K_1 = 1.5$ (heavy shock), $K_2 = 1.0$ (drop lubrication), $K_3 = 1.25$ (16 h/day); Khurmi Tables 21.1, 21.4 and 21.5.
>
> **1. Sprocket teeth**
>
> $$\text{V.R.} = \frac{1000\text{ r.p.m.}}{350\text{ r.p.m.}} = 2.86 \approx 3$$
>
> From Table 21.5 for $\text{V.R.} = 3$, take $T_1 = 25$ teeth:
>
> $$T_2 = 25 \times \frac{1000}{350} = 71.4 \implies \text{use } T_2 = 72\text{ teeth}$$
>
> **2. Design power and chain selection**
>
> $$K_S = K_1 K_2 K_3 = (1.5)(1.0)(1.25) = 1.875$$
>
> $$P_{\text{design}} = 15\text{ kW} \times 1.875 = 28.13\text{ kW}$$
>
> At 1000 r.p.m., chain **12B** transmits $15.65\text{ kW}$ per strand, so a **duplex 12B** chain is selected: pitch $p = 19.05\text{ mm}$, roller diameter $d_1 = 12.07\text{ mm}$, duplex breaking load $W_B = 57.8\text{ kN}$.
>
> **3. Pitch circle diameters, velocity and factor of safety**
>
> $$d_1 = p\operatorname{cosec}\left(\frac{180°}{25}\right) = \frac{19.05\text{ mm}}{\sin 7.2°} = 152.0\text{ mm}$$
>
> $$d_2 = p\operatorname{cosec}\left(\frac{180°}{72}\right) = \frac{19.05\text{ mm}}{\sin 2.5°} = 436.7\text{ mm}$$
>
> $$v = \frac{\pi d_1 N_1}{60} = \frac{\pi(0.1520\text{ m})(1000\text{ r.p.m.})}{60\text{ s/min}} = 7.958\text{ m/s}$$
>
> $$W = \frac{P}{v} = \frac{15\,000\text{ W}}{7.958\text{ m/s}} = 1885\text{ N}$$
>
> $$\text{FS} = \frac{W_B}{W} = \frac{57\,800\text{ N}}{1885\text{ N}} = 30.7$$
>
> This is well above the Table 21.2 minimum.[^ex211]
>
> **4. Centre distance and chain length**
>
> Taking $30p = 30(19.05\text{ mm}) = 571.5\text{ mm}$ (exceeds the 500 mm minimum) and deducting 4 mm for initial sag:
>
> $$x = 571.5 - 4 = 567.5\text{ mm}$$
>
> $$K = \frac{25 + 72}{2} + \frac{2(567.5)}{19.05} + \left(\frac{72 - 25}{2\pi}\right)^2\left(\frac{19.05}{567.5}\right) = 48.50 + 59.58 + 1.88 = 109.96 \implies 110\text{ links}$$
>
> $$L = K p = 110(19.05\text{ mm}) = 2096\text{ mm} = 2.096\text{ m}$$
>
> > [!success] Answer
> > **Duplex 12B** roller chain ($p = 19.05\text{ mm}$), sprockets of **25 and 72 teeth** ($d_1 = 152.0\text{ mm}$, $d_2 = 436.7\text{ mm}$), centre distance **567.5 mm**, **110 links** (**2.096 m**).

## 8. Self-checks

> [!question]- 1. Why does a V-belt transmit more power than a flat belt with the same $\mu$, $\theta$ and allowable tension?
> > [!success]- Answer
> > Wedging between the groove sidewalls multiplies the normal reaction by $\operatorname{cosec}\beta$, raising the tension ratio to $T_1/T_2 = e^{\mu\theta\operatorname{cosec}\beta}$ so the slack-side tension drops and the net pull $T_1 - T_2$ increases.

> [!question]- 2. What does the belt marking A-914-52 mean?
> > [!success]- Answer
> > Section A V-belt with 914 mm nominal inside length and grade 52 (2 units above standard 50, at 2.5 mm per unit), giving pitch length $914 + 36 + 2(2.5) = 955\text{ mm}$.

> [!question]- 3. Why must a V-belt have clearance at the groove bottom while a wire rope must rest on the groove bottom?
> > [!success]- Answer
> > A V-belt relies on sidewall wedging; touching the bottom removes flank normal force and causes slip. A wire rope carries tensile load directly over a head sheave without wedging; pinching steel wires between V-walls would crush the strands.

> [!question]- 4. Which wire rope lay resists wear better, and what operating restriction does it require?
> > [!success]- Answer
> > Lang's (parallel) lay resists abrasion better because a longer wire arc contacts the sheave, but it tends to spin and untwist under free load, so it is used only where guide ways prevent spinning (or in haulage).

> [!question]- 5. How do Khurmi and Faires/Llovido differ in computing the static factor of safety of a hoisting wire rope?
> > [!success]- Answer
> > Khurmi uses rope modulus $E_r = 84\text{ GPa}$ and defines $\text{FS} = W_u / (W + w + W_b)$. Faires and Llovido use wire modulus $E = 30 \times 10^6\text{ psi}$ and subtract bending load from breaking strength first: $N = (F_u - F_b)/F_t$.

> [!question]- 6. What is the pitch of an ANSI No. 80 roller chain, and why is an even number of links paired with an odd number of pinion teeth?
> > [!success]- Answer
> > Drop the 0 and divide by 8: $8/8 = 1\text{ in}$ ($25.4\text{ mm}$). Even links avoid a weak cranked offset link, and an odd pinion tooth count minimizes repeated contact between the same tooth and roller so wear distributes evenly.

> [!question]- 7. How does increasing sprocket teeth from 11 to 24 affect chordal speed fluctuation?
> > [!success]- Answer
> > More teeth reduce pitch angle $\theta = 360°/T$, bringing $\cos(\theta/2)$ closer to 1 and cutting speed fluctuation from about 4% (11 teeth) to 1.6% (17 teeth) to 1% (24 teeth).

> [!question]- 8. Why does a silent (inverted-tooth) chain stay quiet even after pin wear stretches its pitch?
> > [!success]- Answer
> > Its angled link flanks automatically ride slightly farther out on the sprocket teeth to a larger pitch radius and compensate for the pitch growth.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. V-belt or fibre-rope power and number of belts

- **Spot it:** givens include "V-belt", "groove angle", "number of belts" or "rope pulley with $n$ grooves".
- **3-Minute Steps:** 1) Compute $v$, $m = A\rho$, $T = \sigma A$, $T_C = mv^2$ and $T_1 = T - T_C$. 2) Find small-pulley wrap $\theta = \pi - 2\arcsin[(d_2 - d_1)/(2x)]$ in radians. 3) Compute $T_2 = T_1 / e^{\mu\theta\operatorname{cosec}\beta}$ with $\beta = \text{groove angle}/2$. 4) Compute $P_{\text{belt}} = (T_1 - T_2)v$ and round $n = P / P_{\text{belt}}$ up to the next integer.
- **Traps & conventions:** always halve the groove angle to get $\beta$; convert $\theta$ to radians; round belt count up, never down.
- **Sanity check:** V-belt $T_1/T_2$ normally falls between 4 and 10.

### Pattern 2. V-belt pitch length, designation and center distance

- **Spot it:** belt code like "A-914-52" or "B-60", or a stock belt length $L$ asking for centre distance $C$.
- **3-Minute Steps:** 1) Add 36 (A), 43 (B), 56 (C), 79 (D) or 92 (E) mm to inside length, plus $2.5(\text{grade} - 50)\text{ mm}$. 2) Given $L$, compute $B_{\text{len}} = 4L - 6.28(D_2 + D_1)$ and $C = [B_{\text{len}} + \sqrt{B_{\text{len}}^2 - 32(D_2 - D_1)^2}]/16$.
- **Traps & conventions:** US-style codes like A-60 give inside length in inches; minimum centre distance is $\max[(D_1+D_2)/2 + D_1,\; D_2]$.
- **Sanity check:** pitch length is slightly longer than inside length, and $C > (D_1 + D_2)/2$.

### Pattern 3. Wire rope hoisting factor of safety

- **Spot it:** "mine hoist", "depth", "$6 \times 19$", "sheave diameter" and "factor of safety".
- **3-Minute Steps:** 1) Rope weight $w = (\text{unit weight}) \times \text{depth}$. 2) Bending load $W_b = E_r d_w A / D$ (Khurmi SI: $E_r = 84\text{ GPa}$) or $F_b = E D_w A_m / D_s$ (Faires US: $E = 30 \times 10^6\text{ psi}$). 3) Acceleration $a = v/(60t)$ and $W_a = (W + w)a/g$; starting $W_{st} = 2(W + w)$. 4) Check $\text{FS} = W_u / W_{\text{eff}}$ (Khurmi) or $N = (F_u - F_b)/F_t$ (Faires).
- **Traps & conventions:** convert $v$ from m/min to m/s before dividing by $t$; include the full hanging rope length in $w$; starting with no slack doubles $(W + w)$.
- **Sanity check:** starting FS is always the lowest of the three load cases.

### Pattern 4. Chain pitch diameter, speed, links and ANSI numbering

- **Spot it:** "sprocket", "ANSI No. 60", "pitch", "number of links" or "chordal variation".
- **3-Minute Steps:** 1) For ANSI chain number, drop the last digit and divide by 8 to get pitch in inches. 2) Pitch diameter $D = p/\sin(180°/T)$ and speed $v = \pi D N/60 \approx TpN/60$. 3) Compute $K$ from Section 6, round up to an even integer, and set $L = Kp$.
- **Traps & conventions:** do not use $D = Tp/\pi$ when exact pitch diameter is asked; never leave $K$ as an odd number.
- **Sanity check:** $\pi D$ is always slightly larger than $Tp$ because the chord is shorter than the arc.

## Appendix A. Formula sheet

### V-belts and fibre ropes

| Quantity | Formula | Symbols & units |
|---|---|---|
| Wedged tension ratio | $\dfrac{T_1}{T_2} = e^{\mu\theta\operatorname{cosec}\beta}$ | $\theta$ in rad on small pulley; $\beta$ = half groove angle |
| Power per belt or rope | $P_{\text{belt}} = (T_1 - T_2)v$ | $T_1, T_2$ in N; $v$ in m/s; total $P = n P_{\text{belt}}$ |
| Centrifugal and max tension | $T_C = mv^2$; $T = \sigma A = T_1 + T_C$ | $m$ in kg/m; $A$ in $\text{mm}^2$; $\sigma$ in MPa |
| Maximum power condition | $T_C = T/3$; $v = \sqrt{T/(3m)}$ | $T_1 = 2T/3$ |
| V-pulley face width | $B = (n - 1)e + 2f$ | $n$ grooves; $e, f$ from groove table (mm) |
| Pitch length addition | $+36 / 43 / 56 / 79 / 92\text{ mm}$ (A to E) | Grade 50 standard; $\pm 2.5\text{ mm}$ per grade unit |
| Exact centre distance from $L$ | $C = \dfrac{B_{\text{len}} + \sqrt{B_{\text{len}}^2 - 32(D_2 - D_1)^2}}{16}$ | $B_{\text{len}} = 4L - 6.28(D_2 + D_1)$ |
| Fibre rope sheave diameter | $D = 40d$ proper, $36d$ minimum | $d$ = rope diameter; groove angle $45°$ ($\beta = 22.5°$) |

### Wire ropes

| Quantity | Formula | Symbols & units |
|---|---|---|
| Direct tensile stress | $\sigma_d = (W + w)/A$ | $W$ payload, $w$ hanging rope weight (N) |
| Bending stress & load (Khurmi) | $\sigma_b = E_r d_w / D$; $W_b = \sigma_b A$ | $E_r \approx 84\text{ GPa}$ (steel rope); $D$ sheave dia. |
| Bending stress (Faires / Llovido) | $\sigma_b = E D_w / D_s$; $F_b = \sigma_b A_m$ | $E = 30 \times 10^6\text{ psi}$; static $N = (F_u - F_b)/F_t$ |
| Elastic stretch | $\delta = FL / (A_m E_r)$ | $E_r = 12 \times 10^6\text{ psi}$ ($6\times 19$, $6\times 37$) |
| Acceleration load | $W_a = \dfrac{W + w}{g}a$, $a = \dfrac{v}{60t}$ | $v$ in m/min reached in $t$ s |
| Starting load (no slack) | $W_{st} = 2(W + w)$ | Effective starting load $= W_{st} + W_b$ |

### Chain drives

| Quantity | Formula | Symbols & units |
|---|---|---|
| Pitch circle and outside diameter | $D = p\operatorname{cosec}(180°/T)$; $D_o = D + 0.8d_1$ | $p$ pitch; $T$ teeth; $d_1$ roller diameter |
| Velocity ratio and speed | $\text{V.R.} = N_1/N_2 = T_2/T_1$; $v = \pi DN/60 \approx TpN/60$ | $N$ in r.p.m.; $v$ in m/s |
| Number of links (even) | $K = \dfrac{T_1 + T_2}{2} + \dfrac{2x}{p} + \left(\dfrac{T_2 - T_1}{2\pi}\right)^2\dfrac{p}{x}$ | Chain length $L = Kp$ |
| Centre distance from $K$ | $x = \dfrac{p}{4}\left[K - \dfrac{T_1+T_2}{2} + \sqrt{\left(K - \dfrac{T_1+T_2}{2}\right)^2 - 8\left(\dfrac{T_2-T_1}{2\pi}\right)^2}\right]$ | Subtract 2 to 5 mm for initial sag |
| Total driving load | $W = \dfrac{P}{v} + mv^2 + kmgx$ | $k = 2\text{--}6$ ($<40°$), $1\text{--}1.5$ ($>40°$) |
| Roller chain breaking load | $W_B \approx 106\,p^2\text{ N}$ | $p$ in mm; silent chain $106\,p\text{ N/mm}$ width |
| Service factor | $K_S = K_1 K_2 K_3$ | Load $\times$ lubrication $\times$ daily rating |
| Chordal speed fluctuation | $v_{\min} = v_{\max}\cos(\theta/2)$ | $\theta = 360°/T$ |
| Maximum chain pitch (Faires) | $p \le (900/n)^{2/3}$ | $p$ in inches; $n$ small-sprocket r.p.m. |

## Appendix B. Board traps

1. **Half groove angle $\beta$:** groove angles of 32° to 38° (V-belt) and 45° (fibre rope) are included angles $2\beta$; forgetting to divide by 2 cuts $\operatorname{cosec}\beta$ nearly in half.
2. **Wrap angle units:** $\theta$ inside $e^{\mu\theta\operatorname{cosec}\beta}$ must be in **radians** on the **smaller** pulley.
3. **V-belt operating limits:** belt speed 5 to 50 m/s, velocity ratio up to 10, typical life 3 to 5 years, and grade 50 standard with 2.5 mm per grade unit.
4. **Centre distance ceilings:** flat belts up to 8 m, fibre ropes up to 60 m and wire ropes up to 150 m.
5. **Groove-bottom contact:** V-belts and fibre ropes **wedge on the flanks** with bottom clearance; **wire ropes rest on the groove bottom**.
6. **Wire rope designations:** $6 \times 7$ coarse haulage, $6 \times 19$ standard hoisting, $6 \times 37$ and $8 \times 19$ extra flexible.
7. **Regular vs. Lang's lay:** regular lay resists twisting and is most common; Lang's lay resists wear better but spins without guide ways.
8. **Wire rope splicing and fasteners:** splicing destroys 25 to 30% of rope strength; a zinc-filled socket is 100% efficient.
9. **Khurmi vs. Faires wire-rope FS:** Khurmi puts $W_b$ in the denominator ($W_u/(W + w + W_b)$ with $E_r = 84\text{ GPa}$), whereas Faires/Llovido puts $F_b$ in the numerator ($(F_u - F_b)/F_t$ with $E = 30 \times 10^6\text{ psi}$).
10. **ANSI roller chain pitch:** drop the last digit of the ANSI chain number and divide by 8 to get pitch in inches (No. 60 = 3/4 in, No. 80 = 1 in).
11. **Chain link parity:** always round link count $K$ up to an **even** integer to avoid a weak cranked offset link, and use an **odd** tooth count on the small sprocket for even wear.
12. **Chord vs. arc pitch diameter:** chain pitch $p$ is a chord ($D = p\operatorname{cosec}(180°/T)$) rather than a circular arc ($Tp/\pi$).
13. **Chordal action and minimum teeth:** minimum pinion teeth are 17 (moderate speed) and 21 (high speed); speed fluctuation is 4% at 11 teeth, 1.6% at 17 and 1% at 24.
14. **Silent vs. roller chains:** bush roller chains are the standard power chain (up to 20 m/s enclosed); silent (inverted-tooth) chains self-compensate for pitch stretch and run up to 40 m/s.

## Appendix C. Source index

### 1. Khurmi and Gupta, *A Textbook of Machine Design* (Chapters 20 and 21)

Printed page numbers are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 727-730 | 20.1 to 20.4 V-belts, Tables 20.1 to 20.3, Fig. 20.1 | 1 |
| 730-734 | 20.5, 20.6 tension ratio, V-flat drive; Fig. 20.2; Examples 20.1, 20.2 | 2 |
| 734-739 | Examples 20.3 to 20.5 | not worked (same method) |
| 739-742 | 20.7 to 20.11 rope drives, fibre ropes, sheave; Fig. 20.6; Examples 20.6, 20.7 | 3 |
| 742-744 | Examples 20.8, 20.9 | not worked (same method) |
| 744-749 | 20.12 to 20.21 wire ropes, Tables 20.4 to 20.13; Figs. 20.7 to 20.10 | 4 |
| 749-754 | 20.22, 20.23 stresses, design procedure; Example 20.10 | 5 |
| 754-758 | Examples 20.11, 20.12; exercises | not worked |
| 759-763 | 21.1 to 21.6 chain basics, pitch, velocity ratio, length; Figs. 21.2, 21.3 | 6 |
| 763-768 | 21.7 to 21.13 chain types, Table 21.1, factor of safety, speeds; Figs. 21.4 to 21.10 | 7 |
| 768-772 | 21.14 to 21.18 power, teeth, tooth profile, design procedure; Fig. 21.11 | 7 |
| 772-774 | Example 21.1 | 7 |

### 2. Agerico U. Llovido, *Machine Design Reviewer (Lecture)*

| PDF page | Reviewer content | Pack section |
|---|---|---|
| 42-43 | Sec. I.15–I.21 V-belt US dimensions, rated hp, V-flat, design hp, min. & exact centre distance | 1, 2 |
| 44-49 | Sec. J.1–J.14 Roller/silent chains, ANSI numbering, lubrication Types I–IV, pitch, links, max pitch | 6, 7 |
| 50-53 | Sec. K.1–K.11 Preformed ropes, steel grades, Faires bending & static/fatigue FS, Table AT 28, traction drives | 4, 5 |

### 3. Figures embedded (`.webp` in `Images/`)

| File | Section | Source |
|---|---|---|
| `15.6-01-v-belt-and-groove.webp` | 1 | Khurmi Ch. 20, Fig. 20.1, p. 728 |
| `15.6-02-v-belt-reactions.webp` | 2 | Khurmi Ch. 20, Fig. 20.2, p. 730 |
| `15.6-03-rope-sheave.webp` | 3 | Khurmi Ch. 20, Fig. 20.6, p. 740 |
| `15.6-04-wire-rope-sections.webp` | 4 | Khurmi Ch. 20, Fig. 20.7, p. 745 |
| `15.6-05-wire-rope-lays.webp` | 4 | Khurmi Ch. 20, Fig. 20.8, p. 745 |
| `15.6-12-wire-rope-hoist-loads.webp` | 5 | Generated schematic for Khurmi Ch. 20, pp. 749-752 |
| `15.6-06-chain-terms.webp` | 6 | Khurmi Ch. 21, Fig. 21.2, p. 761 |
| `15.6-07-chain-length.webp` | 6 | Khurmi Ch. 21, Fig. 21.3, p. 762 |
| `15.6-08-bush-roller-chain.webp` | 7 | Khurmi Ch. 21, Fig. 21.7, p. 764 |
| `15.6-09-roller-chain-strands.webp` | 7 | Khurmi Ch. 21, Fig. 21.8, p. 765 |
| `15.6-10-silent-chain.webp` | 7 | Khurmi Ch. 21, Fig. 21.9, p. 765 |
| `15.6-11-chordal-action.webp` | 7 | Khurmi Ch. 21, Fig. 21.11, p. 769 |

[^ex2010]: In Example 20.10, Khurmi computes the actual factors of safety by dividing the preliminary design load ($825\,000\text{ N}$) by each effective load, giving 8.27, 7.80 and 4.84. Using the actual breaking load of the selected 38 mm rope ($595 \times 38^2 = 859\,180\text{ N}$) gives slightly higher values (8.61, 8.12 and 5.04). Both confirm the 38 mm rope is acceptable.

[^ex211]: In Example 21.1, Khurmi prints the chain load as "1.844 kN", but $15\,000 / 7.958 = 1885\text{ N}$ (digits transposed), and takes a breaking load of $59\text{ kN}$ where its own Table 21.1 lists $57.8\text{ kN}$ for a duplex 12B chain. Using $1885\text{ N}$ and $57.8\text{ kN}$ gives a factor of safety of 30.7 rather than 32; the chain remains ample.

[^fibre]: Khurmi prints these breaking loads as "$500\,d^2\text{ kN}$" and "$350\,d^2\text{ kN}$" with $d$ in mm. Read literally in kN, a 40 mm manila rope would hold 800 MN; read in newtons it would hold 800 kN. Both exceed real manila rope strengths (roughly 100 kN for 40 mm diameter), so quote the coefficient only as the book's stated rule and do not rely on it for a real design load.
