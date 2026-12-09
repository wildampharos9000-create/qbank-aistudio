---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Belts, chains & wire ropes"
subtopic:
  - Flat & V-belts
  - Belt drives
concepts:
  - light, medium and heavy belt drives
  - belt materials, density, coefficient of friction
  - standard belt thicknesses and widths, belt joints
  - open, crossed and quarter turn drives
  - velocity ratio, slip and creep
  - length of open and crossed belts
  - power transmitted, ratio of tensions
  - centrifugal tension, maximum tension
  - condition for maximum power
  - initial tension
  - cast iron, steel, wooden and paper pulleys
  - fast and loose pulleys, crowning
  - design of cast iron pulley rim, arms and hub
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 18 Flat Belt Drives, pp. 677-714"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 19 Flat Belt Pulleys, pp. 715-726"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - belts
  - pulleys
semester: 4th Year - 2nd Semester
needs:
  - "[[Dry Friction and Applications]]"
  - "[[Shaft Design]]"
---
# Flat Belt Drives and Pulleys

> [!abstract] Overview
> - **Section 1** introduces flat belt construction, speed classes, materials, densities, friction coefficients, standard sizes and belt joints.
> - **Section 2** covers drive layouts: open, crossed, quarter turn, idler, compound, cone and fast and loose drives.
> - **Section 3** develops velocity ratio, belt thickness correction, slip and creep (Worked Example 1, Khurmi Example 18.1).
> - **Section 4** derives the belt length for open and crossed drives and explains stepped-pulley geometry.
> - **Section 5** builds on capstan friction to relate power, tension ratio $T_1/T_2 = e^{\mu\theta}$ and angle of contact (Worked Example 2, Khurmi Example 18.2).
> - **Section 6** adds centrifugal tension $T_C = mv^2$, maximum belt tension and the maximum-power speed condition (Worked Examples 3 to 6, Khurmi Examples 18.3 to 18.5 and 18.8).
> - **Section 7** covers initial tension at rest and under load, including Barth's empirical relation (Worked Examples 7 and 8, Khurmi Examples 18.9 and 18.11).
> - **Section 8** describes pulley types, crowning and the design of cast iron pulley rims, elliptical arms and hubs (Worked Examples 9 and 10, Khurmi Examples 19.1 and 19.3).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapters 18 and 19, cited as *(Khurmi Ch. N, p. n)* using the book's printed page numbers. Example numbers match the book.

**How to read this pack.** Almost every flat belt problem reduces to three linked relations: $P = (T_1 - T_2)v$, $T_1/T_2 = e^{\mu\theta}$ and $T = \sigma bt = T_1 + T_C$. Sections 5 and 6 establish those three lines; Sections 1 to 4 supply the materials and geometry around them, Section 7 connects running tensions back to static assembly tension, and Section 8 sizes the pulley that carries the belt. For grooved belts, ropes and chains, continue to [[V-belt, Rope and Chain Drives]].

**Assumed background.** The exponential belt-friction law comes from [[Dry Friction and Applications]], which follows Hibbeler's statics notation $T_2 = T_1 e^{\mu\beta}$ (where $T_2 > T_1$ is the tight side and $\beta$ is the wrap angle). In this Machine Design pack, Khurmi's convention reverses the tension subscripts to **$T_1 > T_2$** and writes the wrap angle as **$\theta$** in radians, giving $T_1/T_2 = e^{\mu\theta}$ (Philippine board reviewers following Faires also write $F_1/F_2 = e^{f\theta}$ with center distance $C$ and diameters $D, d$). Shaft torsional sizing ($d = [16T/(\pi\tau)]^{1/3}$) and power-torque conversion ($P = 2\pi NT/60$) come from [[Shaft Design]], and hub-to-shaft keying comes from [[Keys and Couplings]].

## 1. Flat belt construction and materials

Picture a wide, thin flexible band of tanned leather or rubberized fabric stretched taut between two smooth-rimmed iron wheels mounted on parallel shafts across a factory bay. The driver pulley pulls on one span of the band and drags the driven pulley around purely through dry friction at the rim contact, spanning center distances up to about **8 m** without needing expensive gear trains or precise shaft alignment. A flat belt fails in service when friction breaks down so the belt slips and burns, when tensile and bending stresses tear the belt across a weakened splice, or when permanent stretch drops the tension below what the load demands. *(Khurmi Ch. 18, pp. 677-678)*

The power a belt transmits depends on four physical variables: the **belt velocity**, the **tension** under which it is placed on the pulleys, the **arc of contact on the smaller pulley** and the **service conditions** under which the belt runs *(Khurmi Ch. 18, p. 677)*.

> [!info] Types of belt drive by speed
> Belt drives are classified by linear belt speed $v$:
> - **Light drives**: belt speed up to about **10 m/s**, used for small power transmission in agricultural machines and small machine tools.
> - **Medium drives**: belt speed over **10 m/s** up to **22 m/s**, used for medium power in machine tools.
> - **Heavy drives**: belt speed above **22 m/s**, used for large power in compressors and generators.
>
> *(Khurmi Ch. 18, p. 678)*

> [!tip] Quick fact
> Flat belts suit moderate shaft center distances up to about **8 m**. In Philippine board exams, flat leather belts are generally not recommended beyond **4,000 to 4,500 fpm** (about **20 to 23 m/s**) because centrifugal tension rapidly erodes usable capacity at higher speeds.

Because a belt must bend tightly around pulleys millions of times while carrying tension, its material needs high tensile strength, flexibility, high friction against cast iron or steel and resistance to moisture or oil. Leather remains the benchmark material in classic machine design, while fabric, rubber and balata handle wet, corrosive or outdoor service.

> [!info] Belt materials
> - **Leather** (oak-tanned or mineral-salt tanned, also called chrome-tanned): made from strips 1.2 to 1.5 m long cut from either side of the backbone of top-grade steer hides. Single-ply belts use one layer; double-ply belts cement two layers flesh-to-flesh. In a leather belt the **hair side** (the smoother, denser outer grain) is placed **against the pulley** because it makes more intimate contact and transmits more power while the softer flesh side takes the outer tensile stretch around the rim.
> - **Cotton or fabric**: layers of canvas or cotton duck folded and stitched together, then impregnated with linseed oil to make them waterproof; suited to warm climates, damp atmospheres and exposed outdoor drives.
> - **Rubber**: layers of fabric impregnated with rubber composition and coated with a thin rubber surface; very flexible and suited to saw mills and paper mills exposed to moisture, though rapidly destroyed by heat, oil or grease.
> - **Balata**: similar to rubber but cemented with balata gum instead of rubber; about 25 % stronger than rubber, acid-proof, waterproof and unaffected by animal oils or alkalies, but softens and cannot be used above **40 °C**.
>
> *(Khurmi Ch. 18, pp. 678-679)*

![[15.5-01-leather-belt-layers.webp|420]]
*Fig. 18.2. Leather belts in cross-section: (a) single layer and (b) double layer, with the smoother hair side placed toward the pulley rim (Khurmi Ch. 18, p. 679).*

Organic leather fibers vary in thickness and strength across a hide and lose life under repeated flexing over small pulleys, so working stresses use a large factor of safety of **8 to 10** *(Khurmi Ch. 18, p. 680)*.

> [!tip] Quick fact
> Leather has an ultimate tensile strength of **21 to 35 MPa** and a typical factor of safety of **8 to 10**. An allowable stress of **2.8 MPa** gives a reasonable belt life, while **1.75 MPa** gives roughly **15 years** of service *(Khurmi Ch. 18, p. 680)*.

**Table 18.1. Density of belt materials** *(Khurmi Ch. 18, p. 680)*

| Belt material | Density ($\text{kg/m}^3$) |
|---|---|
| Leather | 1000 |
| Canvas | 1220 |
| Rubber | 1140 |
| Balata | 1110 |
| Single woven belt | 1170 |
| Double woven belt | 1250 |

The coefficient of friction between belt and pulley is not a single constant; it changes with the belt and pulley materials, slip rate and **belt speed** because trapped air and micro-slip alter surface contact *(Khurmi Ch. 18, p. 680)*. For leather belts on cast iron pulleys, C.G. Barth gives the empirical speed-dependent relation:

$$\mu = 0.54 - \frac{42.6}{152.6 + v} \qquad (v \text{ in m/min})$$

Selected static and running design values from Table 18.2 *(Khurmi Ch. 18, p. 681)* are listed below.

| Belt on cast iron or steel | Dry | Wet | Greasy |
|---|---|---|---|
| Leather, oak tanned | 0.25 | 0.20 | 0.15 |
| Leather, chrome tanned | 0.35 | 0.32 | 0.22 |
| Rubber | 0.30 | 0.18 | n/a |
| Balata | 0.32 | 0.20 | n/a |

> [!tip] Quick fact
> In C.G. Barth's friction formula $\mu = 0.54 - 42.6/(152.6 + v)$, velocity $v$ must be entered in **m/min** rather than m/s. Chrome-tanned leather grips better than oak-tanned leather in dry, wet and greasy service.

Because belts are manufactured in stock widths and thicknesses, any calculated belt width $b$ is rounded up to the next standard size before sizing the pulley face.

> [!info] Standard flat belt sizes
> Standard **thicknesses** (mm): **5, 6.5, 8, 10 and 12 mm**.
>
> Standard **widths** (mm): 25, 32, 40, 50, 63, 71, 80, 90, 100, 112, 125, 140, 160, 180, 200, 224, 250, 280, 315, 355, 400, 450, 500, 560 and 600.
>
> *(Khurmi Ch. 18, p. 681)*

Unless a belt is manufactured as a continuous endless loop, its two ends must be spliced together. Every mechanical splice punches holes or clamps metal across the belt, cutting tensile fibers and adding stiff mass that thumps as it rounds each pulley; that is why a factory cemented scarf joint keeps nearly full belt strength while metal hooks cut capacity by more than half.

> [!info] Belt joints and their efficiencies
> When endless belts are not available, the ends are joined by a **cemented joint** (preferred, scarfed and glued by the maker), a **laced joint** (raw-hide strip or wire lacing) or a **hinged joint** (metal hinge plates and a pin).
>
> | Joint type | Efficiency (%) |
> |---|---|
> | Cemented, endless, at factory | 90 to 100 |
> | Cemented in shop | 80 to 90 |
> | Wire laced by machine | 75 to 85 |
> | Wire laced by hand | 70 to 80 |
> | Raw-hide laced | 60 to 70 |
> | Metal belt hooks | 35 to 40 |
>
> *(Khurmi Ch. 18, pp. 681-682)*

![[15.5-02-belt-joints.webp|460]]
*Fig. 18.3. Flat belt joints: (a) cemented scarf joint, (b) straight-stitch raw-hide laced joint, (c) metal laced joint and (d) hinged joint (Khurmi Ch. 18, p. 682).*

## 2. Drive layouts and belt routing

Before computing tensions or pulley sizes, the layout of the two shafts dictates how the belt is routed. Shafts can be parallel or perpendicular, turn in the same or opposite sense, sit far apart or close together, or require speed changes without stopping the motor. Each geometric layout trades off wrap angle, belt wear and mechanical simplicity.

> [!info] Types of flat belt drives
> 1. **Open belt drive**: connects parallel shafts turning in the **same direction**. With horizontal or inclined shafts, the **tight side should be the lower side** so the weight of the upper slack side makes it sag inward onto both pulleys and increases the arc of contact. Putting the tight side on top pulls the lower slack side away from the rims and shrinks the wrap angle.
> 2. **Crossed (twist) belt drive**: connects parallel shafts turning in **opposite directions**. Crossing the belt wraps more than $180^\circ$ around both pulleys and raises torque capacity, but the two belt runs rub against each other at the crossing point. To limit rubbing wear, the shafts should be at least **$20b$** apart ($b$ = belt width) and belt speed kept under **15 m/s**.
> 3. **Quarter turn (right-angle) belt drive**: connects shafts at right angles turning in one definite direction. To stop the belt from walking off the rim as it approaches at an angle, the pulley face width must be at least **$1.4b$**. When reversal or better tracking is needed, a **guide pulley** is added.
> 4. **Belt drive with idler pulleys**: places a free-spinning idler (jockey) pulley on the slack side near the smaller pulley to increase the arc of contact when the center distance is short or the speed ratio is high.
> 5. **Compound belt drive**: passes power from one shaft to another through intermediate countershafts when a large overall speed reduction or step-up is needed in a compact space.
> 6. **Stepped or cone pulley drive**: pairs matching stepped pulleys on the driver and driven shafts so shifting the belt between steps changes the driven speed while the driver runs at constant speed.
> 7. **Fast and loose pulley drive**: mounts one keyed (**fast**) pulley and one free-spinning (**loose**) pulley side by side on the machine shaft so an operator can start or stop one machine off a continuously running overhead line shaft by shifting the belt laterally.
>
> *(Khurmi Ch. 18, pp. 682-685)*

> [!tip] Quick fact
> Three board-exam layout rules: horizontal open drives put the **tight side on the bottom**; crossed drives require center distance **$\ge 20b$** and speed **$< 15\text{ m/s}$**; quarter-turn drives require pulley face width **$\ge 1.4b$**.

![[15.5-03-open-belt-drive.webp|420]]
*Fig. 18.4. Open belt drive connecting parallel shafts rotating in the same direction, with the tight side on the bottom so upper slack sag increases wrap (Khurmi Ch. 18, p. 683).*

![[15.5-04-crossed-belt-drive.webp|420]]
*Fig. 18.5. Crossed or twist belt drive connecting parallel shafts rotating in opposite directions (Khurmi Ch. 18, p. 683).*

![[15.5-05-quarter-turn-drive.webp|420]]
*Fig. 18.6. Quarter-turn belt drive for perpendicular shafts: (a) plain layout and (b) layout with a guide pulley (Khurmi Ch. 18, p. 684).*

## 3. Velocity ratio and speed losses

In an ideal drive with a thin, inextensible belt and zero slipping, every meter of belt that leaves the driver pulley must arrive on the driven pulley in the same second. Equating surface speeds $\pi d_1 N_1 = \pi d_2 N_2$ gives the ideal velocity ratio directly. When the belt has noticeable thickness $t$, its unstretched neutral axis runs half a thickness outside each pulley rim, so the effective pitch diameter of each pulley becomes $d + t$ *(Khurmi Ch. 18, p. 686)*.

$$\frac{N_2}{N_1} = \frac{d_1}{d_2} \qquad \text{with belt thickness } t: \quad \frac{N_2}{N_1} = \frac{d_1 + t}{d_2 + t}$$

In a compound belt drive passing through an intermediate shaft (pulleys 2 and 3 keyed to the same shaft so $N_2 = N_3$), multiplying the two stage ratios gives the overall speed ratio as the product of the driver diameters divided by the product of the driven diameters:

$$\frac{N_4}{N_1} = \frac{d_1 \times d_3}{d_2 \times d_4}$$

In real drives, the driven pulley always turns slightly slower than the geometric ratio predicts because of two distinct physical mechanisms: **slip** and **creep**.

> [!info] Slip
> **Slip** is gross relative motion between belt and pulley when frictional grip is insufficient for the transmitted torque, so the driver moves forward without carrying the belt fully with it (percentage slip $s_1$) and the belt moves forward without carrying the follower fully with it (percentage slip $s_2$). Because the two percentages are small, the product $s_1 s_2 / 10\,000$ is neglected and total slip is $s = s_1 + s_2$. Slip **always reduces the driven speed**:
>
> $$\frac{N_2}{N_1} = \frac{d_1}{d_2}\left(1 - \frac{s}{100}\right) \qquad \text{or with thickness } t: \quad \frac{N_2}{N_1} = \frac{d_1 + t}{d_2 + t}\left(1 - \frac{s}{100}\right)$$
>
> *(Khurmi Ch. 18, pp. 686-687)*

> [!info] Creep
> **Creep** is unavoidable micro-motion caused by belt elasticity: as belt material travels from the slack side (stress $\sigma_2$) onto the tight side (stress $\sigma_1$), it stretches; as it moves from the tight side back onto the slack side, it contracts. Because the belt enters the driver slightly stretched and leaves slightly contracted, it creeps backward relative to the pulley rim even when total friction has not failed. Creep slightly reduces the velocity ratio and is normally neglected in basic sizing:
>
> $$\frac{N_2}{N_1} = \frac{d_1}{d_2} \times \frac{E + \sqrt{\sigma_2}}{E + \sqrt{\sigma_1}}$$
>
> where $E$ is Young's modulus for the belt material and $\sigma_1, \sigma_2$ are the stresses on the tight and slack sides.
>
> *(Khurmi Ch. 18, p. 687)*

> [!tip] Quick fact
> Slip is a **friction failure** that can be reduced by raising tension or wrap angle; creep is an **elastic stretching effect** present in every loaded belt drive. In a multi-stage compound drive, apply the slip factor $(1 - s/100)$ once per belt stage.

![[15.5-13-compound-drive-ex181.webp|420]]
*Fig. 18.12. Compound belt drive for Worked Example 1: engine pulley 1 driving line-shaft pulley 2, and line-shaft pulley 3 driving dynamo pulley 4 (Khurmi Ch. 18, p. 688).*

> [!example] Worked Example 1. Compound drive with slip (Khurmi Example 18.1)
> An engine running at 150 r.p.m. drives a line shaft by means of a belt. The engine pulley is 750 mm diameter and the pulley on the line shaft is 450 mm. A 900 mm diameter pulley on the same shaft drives a 150 mm diameter pulley keyed to a dynamo shaft. Find the speed of the dynamo shaft when (1) there is no slip and (2) there is a slip of 2 % at each drive. *(Khurmi Ch. 18, pp. 687-688)*
>
> **Basis:** Belt thickness neglected; pulleys 2 and 3 share the line shaft ($N_2 = N_3$); slip applies independently to each of the two belt stages.
>
> **1. Speed with no slip**
>
> $$\frac{N_4}{N_1} = \frac{d_1 \times d_3}{d_2 \times d_4}$$
>
> $$N_4 = 150\ \text{r.p.m.} \times \frac{750\ \text{mm}}{450\ \text{mm}} \times \frac{900\ \text{mm}}{150\ \text{mm}} = 1500\ \text{r.p.m.}$$
>
> **2. Speed with 2 % slip at each drive**
>
> $$\frac{N_4}{N_1} = \frac{d_1 \times d_3}{d_2 \times d_4}\left(1 - \frac{s_1}{100}\right)\left(1 - \frac{s_2}{100}\right)$$
>
> $$N_4 = 150\ \text{r.p.m.} \times \frac{750\ \text{mm}}{450\ \text{mm}}(1 - 0.02) \times \frac{900\ \text{mm}}{150\ \text{mm}}(1 - 0.02)$$
>
> $$N_4 = 1500 \times (0.98)^2 = 1440.6\ \text{r.p.m.}$$
>
> > [!success] Answer
> > **1500 r.p.m.** with no slip; **1440.6 r.p.m.** (about **1440 r.p.m.**) with 2 % slip at each drive.

## 4. Length of open and crossed belts

Ordering or cutting a flat belt requires its total pitch length $L$ around both pulleys at center distance $x$. Geometrically, any two-pulley belt loop consists of two circular contact arcs plus two equal straight tangent spans. In an open drive, the straight runs tilt inward toward the smaller pulley by angle $\alpha$ where $\sin\alpha = (r_1 - r_2)/x$; in a crossed drive, the straight runs cross between the shafts at a steeper angle $\alpha$ where $\sin\alpha = (r_1 + r_2)/x$. Expanding $\cos\alpha = \sqrt{1 - \sin^2\alpha} \approx 1 - \frac{1}{2}\sin^2\alpha$ via the binomial theorem turns the exact trigonometric sum into a compact quadratic formula. *(Khurmi Ch. 18, pp. 688-692)*

![[15.5-06-open-belt-length.webp|420]]
*Fig. 18.13. Open belt drive geometry showing tangent points E, G, F and H, center distance $x$ and inclination angle $\sin\alpha = (r_1 - r_2)/x$ (Khurmi Ch. 18, p. 688).*

> [!info] Open belt length
> $$L = \pi(r_1 + r_2) + 2x + \frac{(r_1 - r_2)^2}{x} = \frac{\pi}{2}(d_1 + d_2) + 2x + \frac{(d_1 - d_2)^2}{4x}$$
>
> In US customary and Philippine board notation (center distance $C$, diameters $D$ and $d$):
>
> $$L \approx 2C + 1.57(D + d) + \frac{(D - d)^2}{4C}$$
>
> *(Khurmi Ch. 18, pp. 688-690)*

![[15.5-07-crossed-belt-length.webp|420]]
*Fig. 18.14. Crossed belt drive geometry where $\sin\alpha = (r_1 + r_2)/x$ (Khurmi Ch. 18, p. 690).*

> [!info] Crossed belt length
> $$L = \pi(r_1 + r_2) + 2x + \frac{(r_1 + r_2)^2}{x} = \frac{\pi}{2}(d_1 + d_2) + 2x + \frac{(d_1 + d_2)^2}{4x}$$
>
> Because every term depends only on the sum $(r_1 + r_2)$ and the fixed center distance $x$, if the **sum of the pulley radii stays constant** across every pair of steps on a stepped cone pulley, the **same crossed belt fits every step** at constant tension. An open belt does not share this property because its last term depends on $(r_1 - r_2)^2$.
>
> *(Khurmi Ch. 18, pp. 690-692)*

> [!tip] Quick fact
> Watch radii versus diameters in the last term: use **$(r_1 \mp r_2)^2 / x$** with radii, or **$(d_1 \mp d_2)^2 / (4x)$** with diameters. Missing the factor of 4 in the denominator is a classic exam slip.

## 5. Power transmitted and ratio of driving tensions

To transmit torque from the driver shaft to the driven shaft, the driver pulley must pull harder on the incoming span than it releases on the outgoing span. That tension imbalance creates the net tangential driving force $(T_1 - T_2)$ at the rim, where $T_1$ is the **tight-side tension** and $T_2$ is the **slack-side tension**. Multiplying that net force by the belt velocity $v = \pi d N / 60$ gives the transmitted power *(Khurmi Ch. 18, pp. 692-693)*:

$$P = (T_1 - T_2)\,v \quad \text{(W, with } T_1, T_2 \text{ in N and } v \text{ in m/s)}$$

$$\text{Torque on driver} = (T_1 - T_2)\,r_1 \qquad \text{Torque on driven} = (T_1 - T_2)\,r_2$$

What limits how large $T_1$ can grow relative to $T_2$ before the belt slips? As derived from radial and tangential equilibrium of a differential belt element in [[Dry Friction and Applications]], friction integrates exponentially around the arc of contact $\theta$ (in radians) so that every additional radian of wrap multiplies the allowable tension ratio.

![[15.5-08-tension-ratio.webp|440]]
*Fig. 18.16. Equilibrium of belt element PQ under tensions $T$ and $T + \delta T$, normal reaction $R_N$ and friction force $\mu R_N$ (Khurmi Ch. 18, p. 693).*

> [!info] Ratio of driving tensions
> $$\frac{T_1}{T_2} = e^{\mu\theta} \qquad \text{or} \qquad 2.3\log_{10}\!\left(\frac{T_1}{T_2}\right) = \mu\theta$$
>
> where $\theta$ is the **angle of contact in radians on the smaller pulley** when both pulleys have the same material:
> - **Open belt**: $\theta = (180^\circ - 2\alpha)\dfrac{\pi}{180^\circ}$, with $\sin\alpha = \dfrac{r_1 - r_2}{x} = \dfrac{d_1 - d_2}{2x}$
> - **Crossed belt**: $\theta = (180^\circ + 2\alpha)\dfrac{\pi}{180^\circ}$, with $\sin\alpha = \dfrac{r_1 + r_2}{x} = \dfrac{d_1 + d_2}{2x}$ (identical on both pulleys)
>
> When the two pulleys have different friction coefficients $\mu$ or contact arcs $\theta$, slip occurs first on whichever pulley has the **smaller product $\mu\theta$**, so that pulley sets the slip limit for the design.
>
> *(Khurmi Ch. 18, pp. 693-694)*

> [!tip] Quick fact
> Always convert $\theta$ to **radians** before evaluating $e^{\mu\theta}$. In Philippine board problems using Faires's small-angle approximation for open belts, $\theta \approx 180^\circ - 60\dfrac{D - d}{C}$ (in degrees), which agrees closely with $180^\circ - 2\arcsin\left(\frac{D-d}{2C}\right)$ when $(D-d)/C$ is small.

> [!example] Worked Example 2. Crossed belt length, contact and power (Khurmi Example 18.2)
> Two pulleys, one 450 mm diameter and the other 200 mm diameter, on parallel shafts 1.95 m apart are connected by a crossed belt. Find the length of the belt required and the angle of contact between the belt and each pulley. What power can be transmitted by the belt when the larger pulley rotates at 200 r.p.m., if the maximum permissible tension in the belt is 1 kN and the coefficient of friction between the belt and pulley is 0.25? *(Khurmi Ch. 18, pp. 694-695)*
>
> **Basis:** Crossed belt ($r_1 = 0.225\ \text{m}$, $r_2 = 0.100\ \text{m}$, $x = 1.95\ \text{m}$); belt speed is below 10 m/s so centrifugal tension is neglected ($T_1 = T = 1000\ \text{N}$).
>
> **1. Belt length**
>
> $$L = \pi(r_1 + r_2) + 2x + \frac{(r_1 + r_2)^2}{x}$$
>
> $$L = \pi(0.225\ \text{m} + 0.100\ \text{m}) + 2(1.95\ \text{m}) + \frac{(0.225\ \text{m} + 0.100\ \text{m})^2}{1.95\ \text{m}}$$
>
> $$L = 1.021\ \text{m} + 3.900\ \text{m} + 0.054\ \text{m} = 4.975\ \text{m}$$
>
> **2. Angle of contact on each pulley**
>
> $$\sin\alpha = \frac{r_1 + r_2}{x} = \frac{0.225\ \text{m} + 0.100\ \text{m}}{1.95\ \text{m}} = 0.1667 \implies \alpha = 9.59^\circ \approx 9.6^\circ$$
>
> $$\theta = 180^\circ + 2(9.6^\circ) = 199.2^\circ = 199.2^\circ \times \frac{\pi}{180^\circ} = 3.477\ \text{rad}$$
>
> **3. Power transmitted**
>
> $$\frac{T_1}{T_2} = e^{\mu\theta} = e^{0.25 \times 3.477} = 2.385$$
>
> $$T_2 = \frac{T_1}{2.385} = \frac{1000\ \text{N}}{2.385} = 419.3\ \text{N} \approx 419\ \text{N}$$
>
> $$v = \frac{\pi d_1 N_1}{60} = \frac{\pi(0.45\ \text{m})(200\ \text{r.p.m.})}{60\ \text{s/min}} = 4.712\ \text{m/s}$$
>
> $$P = (T_1 - T_2)v = (1000\ \text{N} - 419.3\ \text{N})(4.712\ \text{m/s}) = 2736\ \text{W} \approx 2.74\ \text{kW}$$
>
> > [!success] Answer
> > Belt length **$L = 4.975\ \text{m}$**; angle of contact **$\theta = 199.2^\circ$** ($3.477\ \text{rad}$) on each pulley; power transmitted **$P \approx 2.74\ \text{kW}$**.

## 6. Centrifugal tension and maximum power

As a belt whips around a curved pulley at speed $v$, every short segment of belt mass $dm = m\,r\,d\theta$ must accelerate inward at $v^2/r$ to stay on the circular path. By the same hoop-equilibrium physics that acts on a spinning flywheel rim, that outward inertia pulls evenly on both ends of the curved belt segment and generates an extra **centrifugal tension** $T_C = mv^2$ throughout the belt. Because $T_C$ pulls outward equally on the tight and slack sides, it lifts the belt away from the rim and consumes part of the belt's allowable tensile stress without adding a single newton to the net driving force $(T_1 - T_2)$. *(Khurmi Ch. 18, pp. 695-697)*

![[15.5-09-centrifugal-tension.webp|300]]
*Fig. 18.18. Centrifugal tension $T_C$ acting tangentially at both ends of a curved belt element PQ to balance the radial centrifugal force $F_C$ (Khurmi Ch. 18, p. 695).*

> [!info] Centrifugal tension
> With $m$ the mass of belt per meter of length ($\text{kg/m}$) and $v$ the linear velocity ($\text{m/s}$):
>
> $$T_C = m\,v^2 \qquad \text{where} \quad m = b\,t\,\rho \times 1\ \text{m}$$
>
> Total tight-side tension becomes $T_{t1} = T_1 + T_C$ and total slack-side tension becomes $T_{t2} = T_2 + T_C$. Because $T_{t1} - T_{t2} = T_1 - T_2$, centrifugal tension **has no direct effect on the power formula** $P = (T_1 - T_2)v$ for fixed $T_1$ and $T_2$. It is small at low speeds (below **10 m/s**) and must be included at speeds above **10 m/s**.
>
> *(Khurmi Ch. 18, pp. 695-697)*

> [!info] Maximum tension in the belt
> The safe tensile capacity of the belt cross-section $b \times t$ under allowable stress $\sigma$ must carry both the tight-side driving tension $T_1$ and the centrifugal tension $T_C$:
>
> $$T = \sigma\,b\,t = T_1 + T_C \qquad (T = T_1 \text{ when } T_C \text{ is neglected})$$
>
> *(Khurmi Ch. 18, p. 697)*

Now notice the competition as belt speed rises for a fixed belt cross-section (fixed maximum tension $T = \sigma bt$). Increasing $v$ raises $P = (T_1 - T_2)v$ linearly, yet $T_C = mv^2$ grows with the square of speed and steadily steals tension away from $T_1 = T - mv^2$. At $v = 0$, power is zero because the belt is stationary; at $v = \sqrt{T/m}$, $T_C$ equals the entire safe tension $T$ so $T_1 = 0$ and transmitted power drops to zero. Setting $dP/dv = 0$ locates the exact speed where power peaks.

> [!info] Condition for maximum power
> Substituting $T_1 = T - mv^2$ and $T_2 = T_1 / e^{\mu\theta}$ into $P = (T_1 - T_2)v$ gives:
>
> $$P = (T - mv^2)\,v\left(1 - \frac{1}{e^{\mu\theta}}\right)$$
>
> Differentiating with respect to $v$ and setting $dP/dv = 0$ yields $T - 3mv^2 = 0$, so:
>
> $$T = 3T_C \qquad v_{\max P} = \sqrt{\frac{T}{3m}} \qquad T_1 = \frac{2T}{3}$$
>
> At maximum power, exactly **one third** ($33.3\ \%$) of the maximum allowable belt tension is absorbed as centrifugal tension and **two thirds** remains for $T_1$.
>
> *(Khurmi Ch. 18, pp. 697-698)*

![[15.5-14-max-power-speed-curve.webp|580]]
*Tension split and power transmitted versus belt speed for the belt of Worked Example 6 ($T = 1600\text{ N}$, $m = 1.0\text{ kg/m}$): power peaks at $v = \sqrt{T/(3m)} = 23.1\text{ m/s}$ where $T_C = T/3$ and $T_1 = 2T/3$, and drops to zero when $T_C = T$.*

> [!tip] Quick fact
> Include centrifugal tension whenever **$v > 10\text{ m/s}$**. At maximum power, **$T_C = T/3$** (one third of safe tension), **$T_1 = 2T/3$**, and **$v = \sqrt{T/(3m)} = \sqrt{\sigma/(3\rho)}$** (notice $b$ and $t$ cancel out of $v_{\max P}$).

> [!example] Worked Example 3. Power capacity with centrifugal tension (Khurmi Example 18.3)
> Find the power transmitted by a belt running over a pulley of 900 mm diameter at 336 r.p.m. The belt is 9 mm thick and 250 mm wide, the angle of contact is $120^\circ$, the maximum stress in the belt is 2 MPa, the density of leather is $980\ \text{kg/m}^3$ and $\mu = 0.35$. *(Khurmi Ch. 18, pp. 698-699)*
>
> **Basis:** $d = 0.9\ \text{m}$, $b = 0.25\ \text{m}$, $t = 0.009\ \text{m}$, $\theta = 120^\circ = 2.094\ \text{rad}$; belt speed exceeds 10 m/s so $T_C$ is included.
>
> **1. Belt velocity and maximum allowable tension**
>
> $$v = \frac{\pi d N}{60} = \frac{\pi(0.9\ \text{m})(336\ \text{r.p.m.})}{60\ \text{s/min}} = 15.83\ \text{m/s}$$
>
> $$T = \sigma b t = (2\ \text{N/mm}^2)(250\ \text{mm})(9\ \text{mm}) = 4500\ \text{N}$$
>
> **2. Centrifugal tension and tight-side tension**
>
> $$m = b\,t\,\rho = (0.25\ \text{m})(0.009\ \text{m})(980\ \text{kg/m}^3) = 2.205\ \text{kg/m}$$
>
> $$T_C = m v^2 = (2.205\ \text{kg/m})(15.83\ \text{m/s})^2 = 552.8\ \text{N} \approx 553\ \text{N}$$
>
> $$T_1 = T - T_C = 4500\ \text{N} - 553\ \text{N} = 3947\ \text{N}$$
>
> **3. Slack-side tension and power transmitted**
>
> $$\frac{T_1}{T_2} = e^{\mu\theta} = e^{0.35 \times 2.094} = 2.081$$
>
> $$T_2 = \frac{3947\ \text{N}}{2.081} = 1897\ \text{N}$$
>
> $$P = (T_1 - T_2)v = (3947\ \text{N} - 1897\ \text{N})(15.83\ \text{m/s}) = 32\,450\ \text{W} \approx 32.5\ \text{kW}$$
>
> > [!success] Answer
> > About **32.5 kW**.

> [!example] Worked Example 4. Belt width for given power (Khurmi Example 18.4)
> A casting pulley 1.5 m in diameter rotates at 300 r.p.m. and transmits 30 kW by a flat belt. The belt embraces $11/24$ of the circumference, $\mu = 0.3$, belt thickness $t = 9.5\ \text{mm}$, density $\rho = 1100\ \text{kg/m}^3$ and allowable stress $\sigma = 2.5\ \text{MPa}$. Find the required width of the belt. *(Khurmi Ch. 18, pp. 699-700)*
>
> **Basis:** Belt width $b$ is unknown, so both $T = \sigma bt$ and $T_C = (bt\rho)v^2$ are kept linear in $b$; $v > 10\ \text{m/s}$ so $T_C$ is included.
>
> **1. Velocity, wrap angle and tight-side tension**
>
> $$v = \frac{\pi(1.5\ \text{m})(300\ \text{r.p.m.})}{60\ \text{s/min}} = 23.56\ \text{m/s}$$
>
> $$T_1 - T_2 = \frac{P}{v} = \frac{30\,000\ \text{W}}{23.56\ \text{m/s}} = 1273\ \text{N}$$
>
> $$\theta = \frac{11}{24} \times 360^\circ = 165^\circ = 2.880\ \text{rad} \implies \frac{T_1}{T_2} = e^{0.3 \times 2.880} = 2.372$$
>
> $$T_1 = (T_1 - T_2)\frac{e^{\mu\theta}}{e^{\mu\theta} - 1} = (1273\ \text{N})\frac{2.372}{2.372 - 1} = 2201\ \text{N}$$
>
> **2. Required belt width**
>
> $$T_C = (b \times 0.0095\ \text{m} \times 1100\ \text{kg/m}^3)(23.56\ \text{m/s})^2 = 5801\,b\ \text{N}$$
>
> $$T = \sigma b t = (2.5 \times 10^6\ \text{N/m}^2)(b)(0.0095\ \text{m}) = 23\,750\,b\ \text{N}$$
>
> $$T_1 + T_C = T \implies 2201 + 5801\,b = 23\,750\,b \implies b = \frac{2201}{17\,949} = 0.1226\ \text{m} = 122.6\ \text{mm}$$
>
> > [!success] Answer
> > Required width $b = 122.6\ \text{mm}$; adopt the next standard width of **125 mm**.

> [!example] Worked Example 5. Pulleys with different $\mu\theta$ (Khurmi Example 18.5)
> A leather belt drives a fan from an electric motor running at 700 r.p.m. and transmits 22.5 kW. The motor pulley is 400 mm diameter with wrap angle 2.5 rad and $\mu = 0.3$; the fan pulley is 1600 mm diameter with wrap angle 3.78 rad and $\mu = 0.25$. Belt thickness is 5 mm, safe stress $\sigma = 2.3\ \text{MPa}$ and leather density is $1000\ \text{kg/m}^3$. Find the width of the belt. *(Khurmi Ch. 18, pp. 700-701)*
>
> **Basis:** Because $\mu$ and $\theta$ differ between the two pulleys, check $\mu\theta$ on both and design on the smaller product; $v > 10\ \text{m/s}$ so $T_C$ is included.
>
> **1. Governing pulley**
>
> $$\text{Motor pulley: } \mu_1\theta_1 = 0.3 \times 2.5 = 0.750$$
>
> $$\text{Fan pulley: } \mu_2\theta_2 = 0.25 \times 3.78 = 0.945$$
>
> Since $0.750 < 0.945$, the **motor pulley governs** (it will slip first).
>
> **2. Velocity and tight-side tension**
>
> $$v = \frac{\pi(0.4\ \text{m})(700\ \text{r.p.m.})}{60\ \text{s/min}} = 14.66\ \text{m/s}$$
>
> $$T_1 - T_2 = \frac{22\,500\ \text{W}}{14.66\ \text{m/s}} = 1535\ \text{N}$$
>
> $$\frac{T_1}{T_2} = e^{0.750} = 2.117 \implies T_1 = (1535\ \text{N})\frac{2.117}{2.117 - 1} = 2909\ \text{N}$$
>
> **3. Belt width**
>
> $$T_C = (b \times 0.005\ \text{m} \times 1000\ \text{kg/m}^3)(14.66\ \text{m/s})^2 = 1075\,b\ \text{N}$$
>
> $$T = \sigma b t = (2.3 \times 10^6\ \text{N/m}^2)(b)(0.005\ \text{m}) = 11\,500\,b\ \text{N}$$
>
> $$2909 + 1075\,b = 11\,500\,b \implies b = \frac{2909}{10\,425} = 0.279\ \text{m} = 279\ \text{mm}$$
>
> > [!success] Answer
> > Required width $b = 279\ \text{mm}$; adopt the standard width of **280 mm**.

> [!example] Worked Example 6. Maximum power of a given belt (Khurmi Example 18.8)
> A leather belt 100 mm wide and 10 mm thick runs at 1000 m/min. The net driving tension is 1.8 times the tension on the slack side. If the safe permissible stress is 1.6 MPa and leather density is $1000\ \text{kg/m}^3$, find the power transmitted at this speed. Also calculate the absolute maximum power that can be transmitted by this belt and the speed at which it occurs. *(Khurmi Ch. 18, pp. 704-705)*
>
> **Basis:** Net driving tension means $T_1 - T_2 = 1.8 T_2$, so $T_1 = 2.8 T_2$ (a fixed ratio independent of speed); $v = 1000/60 = 16.67\ \text{m/s} > 10\ \text{m/s}$.
>
> **1. Power at 1000 m/min (16.67 m/s)**
>
> $$T = \sigma b t = (1.6\ \text{N/mm}^2)(100\ \text{mm})(10\ \text{mm}) = 1600\ \text{N}$$
>
> $$m = b\,t\,\rho = (0.10\ \text{m})(0.010\ \text{m})(1000\ \text{kg/m}^3) = 1.00\ \text{kg/m}$$
>
> $$T_C = m v^2 = (1.00\ \text{kg/m})(16.67\ \text{m/s})^2 = 277.8\ \text{N} \approx 278\ \text{N}$$
>
> $$T_1 = T - T_C = 1600\ \text{N} - 278\ \text{N} = 1322\ \text{N}$$
>
> $$T_2 = \frac{T_1}{2.8} = \frac{1322\ \text{N}}{2.8} = 472.2\ \text{N}$$
>
> $$P = (T_1 - T_2)v = (1322\ \text{N} - 472.2\ \text{N})(16.67\ \text{m/s}) = 14\,170\ \text{W} = 14.17\ \text{kW}$$
>
> **2. Absolute maximum power and its speed**
>
> $$v_{\max P} = \sqrt{\frac{T}{3m}} = \sqrt{\frac{1600\ \text{N}}{3(1.00\ \text{kg/m})}} = 23.09\ \text{m/s} \approx 23.1\ \text{m/s}$$
>
> $$T_1 = \frac{2T}{3} = \frac{2(1600\ \text{N})}{3} = 1066.7\ \text{N} \qquad T_2 = \frac{1066.7\ \text{N}}{2.8} = 381.0\ \text{N}$$
>
> $$P_{\max} = (T_1 - T_2)v_{\max P} = (1066.7\ \text{N} - 381.0\ \text{N})(23.09\ \text{m/s}) = 15\,836\ \text{W} \approx 15.84\ \text{kW}$$
>
> > [!success] Answer
> > **14.17 kW** at 1000 m/min; absolute maximum power **15.84 kW** (book rounds $v$ to 23.1 m/s and gives 15.85 kW) at **$v = 23.1\ \text{m/s}$**.

## 7. Initial tension

If a flat belt is draped loosely over two pulleys, there is almost no normal force pressing the belt against the rim, so friction is zero and the driver spins inside a stationary belt. To build normal grip before the drive starts, the belt is cut slightly shorter than the geometric length and stretched over the pulleys to a static **initial tension** $T_0$ equal on both runs. Once the driver turns under load, the tight side pulls harder and stretches by an amount $\Delta T$ while the slack side relaxes by the same $\Delta T$ so the total belt length stays unchanged. *(Khurmi Ch. 18, pp. 705-706)*

![[15.5-15-initial-tension-balance.webp|580]]
*Initial tension balance: (a) stationary belt under uniform static tension $T_0$ on both spans, and (b) running belt under load where the tight side gains $\Delta T$ while the slack side loses $\Delta T$ so that $T_1 + T_2 + 2T_C = 2T_0$.*

> [!info] Initial tension relations
> For a perfectly elastic belt of constant total length (Hooke's law):
>
> $$T_0 = \frac{T_1 + T_2}{2} \quad \text{(neglecting } T_C\text{)} \qquad T_0 = \frac{T_1 + T_2 + 2T_C}{2} \quad \text{(including } T_C\text{)}$$
>
> Because real leather has a nonlinear stress-strain curve that stiffens under higher tension, C.G. Barth proposed the empirical relation (neglecting $T_C$):
>
> $$\sqrt{T_1} + \sqrt{T_2} = 2\sqrt{T_0}$$
>
> *(Khurmi Ch. 18, pp. 705-706)*

> [!tip] Quick fact
> Rearranging the running relation gives **$T_1 + T_2 = 2T_0 - 2T_C$**, which pairs directly with **$T_1/T_2 = e^{\mu\theta}$** to solve for $T_1$ and $T_2$ in two lines. Always check $T_2 < T_0 < T_1$ when $T_C$ is negligible.

> [!example] Worked Example 7. Power from initial tension (Khurmi Example 18.9)
> An open belt running over two pulleys 1.5 m and 1.0 m diameter connects two parallel shafts 4.8 m apart. The initial tension in the belt when stationary is 3000 N. If the smaller pulley rotates at 400 r.p.m., $\mu = 0.3$ and the mass of the belt is 1.5 kg/m, find the power transmitted taking centrifugal tension into account. *(Khurmi Ch. 18, p. 706)*
>
> **Basis:** Open belt ($d_1 = 1.5\ \text{m}$, $d_2 = 1.0\ \text{m}$, $x = 4.8\ \text{m}$); smaller pulley governs ($\theta = 180^\circ - 2\alpha$); $v \approx 21\ \text{m/s} > 10\ \text{m/s}$ so $T_C$ is included.
>
> **1. Velocity and centrifugal tension**
>
> $$v = \frac{\pi d_2 N_2}{60} = \frac{\pi(1.0\ \text{m})(400\ \text{r.p.m.})}{60\ \text{s/min}} = 20.94\ \text{m/s} \quad (\text{book rounds to } 21\ \text{m/s})$$
>
> $$T_C = m v^2 = (1.5\ \text{kg/m})(21\ \text{m/s})^2 = 661.5\ \text{N} \quad (658.0\ \text{N unrounded})$$
>
> **2. Sum and ratio of tensions**
>
> $$T_1 + T_2 = 2T_0 - 2T_C = 2(3000\ \text{N}) - 2(661.5\ \text{N}) = 4677\ \text{N}$$
>
> $$\sin\alpha = \frac{r_1 - r_2}{x} = \frac{0.75\ \text{m} - 0.50\ \text{m}}{4.8\ \text{m}} = 0.0521 \implies \alpha = 2.99^\circ \approx 3^\circ$$
>
> $$\theta = 180^\circ - 2(3^\circ) = 174^\circ = 3.037\ \text{rad} \implies \frac{T_1}{T_2} = e^{0.3 \times 3.037} = 2.487$$
>
> $$T_2 = \frac{4677\ \text{N}}{1 + 2.487} = 1341\ \text{N} \qquad T_1 = 4677\ \text{N} - 1341\ \text{N} = 3336\ \text{N}$$
>
> **3. Power transmitted**
>
> $$P = (T_1 - T_2)v = (3336\ \text{N} - 1341\ \text{N})(21\ \text{m/s}) = 41\,890\ \text{W} \approx 41.9\ \text{kW}$$
>
> > [!success] Answer
> > **41.8 kW** (unrounded $v = 20.94\ \text{m/s}$); Khurmi rounds intermediate values to $v = 21\ \text{m/s}$ and $e^{\mu\theta} = 2.49$ and reports **42.1 kW**.

> [!example] Worked Example 8. Raise initial tension or friction? (Khurmi Example 18.11)
> An open belt connects two pulleys 300 mm and 450 mm diameter with angles of lap $160^\circ$ and $210^\circ$. The smaller pulley runs at 200 r.p.m., $\mu = 0.25$ and the belt is on the point of slipping when transmitting 3 kW. Which is more effective to increase power: (i) increasing initial tension by 10 % or (ii) increasing $\mu$ by 10 % with belt dressing? *(Khurmi Ch. 18, pp. 709-711)*
>
> **Basis:** $v = 3.142\ \text{m/s} < 10\ \text{m/s}$, so centrifugal tension is neglected; small pulley governs because $\mu\theta_1 = 0.698 < \mu\theta_2 = 0.916$.
>
> **1. Present tensions and initial tension**
>
> $$v = \frac{\pi(0.30\ \text{m})(200\ \text{r.p.m.})}{60\ \text{s/min}} = 3.142\ \text{m/s}$$
>
> $$T_1 - T_2 = \frac{P}{v} = \frac{3000\ \text{W}}{3.142\ \text{m/s}} = 954.9\ \text{N}$$
>
> $$\theta_1 = 160^\circ \times \frac{\pi}{180^\circ} = 2.793\ \text{rad} \implies \frac{T_1}{T_2} = e^{0.25 \times 2.793} = 2.010 \quad (\text{book rounds } \mu\theta = 0.7 \to 2.014)$$
>
> Using the book's rounded ratio $2.014$: $T_1 = 1896\ \text{N}$, $T_2 = 941\ \text{N}$, $T_0 = (1896 + 941)/2 = 1418.5\ \text{N}$ (exact unrounded: $T_1 = 1900\ \text{N}$, $T_2 = 945\ \text{N}$, $T_0 = 1423\ \text{N}$).
>
> **2. Case (i): Initial tension raised by 10 %**
>
> $$T_0' = 1.10(1418.5\ \text{N}) = 1560.35\ \text{N} \implies T_1 + T_2 = 2T_0' = 3120.7\ \text{N}$$
>
> With $T_1/T_2 = 2.014$: $T_2 = 1035\ \text{N}$, $T_1 = 2086\ \text{N}$
>
> $$P_1 = (2086\ \text{N} - 1035\ \text{N})(3.142\ \text{m/s}) = 3302\ \text{W} = 3.30\ \text{kW} \quad (+10.0\ \%)$$
>
> **3. Case (ii): Coefficient of friction raised by 10 %**
>
> $$\mu' = 1.10(0.25) = 0.275 \implies \frac{T_1}{T_2} = e^{0.275 \times 2.793} = 2.156 \quad (\text{book uses } e^{0.77} = 2.16)$$
>
> With $T_1 + T_2 = 2T_0 = 2837\ \text{N}$: $T_2 = 898\ \text{N}$, $T_1 = 1939\ \text{N}$
>
> $$P_2 = (1939\ \text{N} - 898\ \text{N})(3.142\ \text{m/s}) = 3271\ \text{W} = 3.27\ \text{kW} \quad (+9.0\ \%)\text{[^ex1811]}$$
>
> > [!success] Answer
> > **Increasing the initial tension by 10 % is more effective**: it raises power by **10.0 %** (to 3.30 kW), compared with about **9.0 to 9.1 %** (to 3.27 kW) for increasing $\mu$ by 10 %.

## 8. Flat belt pulleys

Picture a cast iron wheel keyed onto a rotating steel line shaft (sized via [[Shaft Design]] and locked by a sunk key from [[Keys and Couplings]]). Three structural zones make up the pulley: a thin outer **rim** whose slightly convex face supports the flat belt, four or six slender **arms** (or a solid web on small sizes) transmitting torque from the rim inward, and a thick central **hub** bored and keyseated for the shaft. Each zone has its own failure mode: the rim can burst from centrifugal hoop stress at high speed, the arms can crack during foundry cooling or fracture in cantilever bending near the hub under overload, and the belt will walk off the edge if the rim is not crowned. *(Khurmi Ch. 19, pp. 715-720)*

> [!info] Pulley types and materials
> - **Cast iron pulleys**: the standard choice because of low cost and easy casting. Arms are straight or **curved** (curved arms yield slightly as the casting cools and contracts in the mold, preventing shrinkage cracks at the rim junction) and usually **elliptical** in cross-section. The rim is machined slightly convex (**crowning**) so the belt stays centered on the face; crown height is about **9 mm per 300 mm of face width**. Pulleys are cast **solid** for shaft ends or **split** in two bolted halves for mounting between existing bearings or pulleys without dismantling the shaft.
> - **Steel pulleys**: pressed steel plates, **40 to 60 % lighter** than cast iron of the same capacity and safe at higher speeds; normally built in two bolted halves with a uniform **5 mm** rim thickness across sizes.
> - **Wooden pulleys**: glued maple segments under pressure; about **2/3 the weight** of cast iron and offer a **higher coefficient of friction** against leather belts.
> - **Paper pulleys**: compressed paper fiber with metal hubs; used on electric motor shafts with short center distances because of their high grip.
> - **Fast and loose pulleys**: the **fast** pulley is keyed to the machine shaft while the **loose** pulley spins freely on a brass or gunmetal bush with a longer hub to reduce bearing wear. The fast pulley rim is made slightly larger in diameter so the belt runs slack when shifted onto the loose pulley.
>
> *(Khurmi Ch. 19, pp. 715-719)*

![[15.5-10-cast-iron-pulleys.webp|440]]
*Fig. 19.1. Solid cast iron pulleys with (a) straight arms and (b) curved arms to resist casting shrinkage stresses (Khurmi Ch. 19, p. 716).*

![[15.5-11-fast-loose-pulley.webp|360]]
*Fig. 19.3. Fast and loose pulley assembly showing the keyed fast pulley and bushed loose pulley (Khurmi Ch. 19, p. 718).*

> [!tip] Quick fact
> **Crowning** is about **9 mm per 300 mm face width**; a flat belt naturally climbs toward the largest rim diameter and centers itself. **Steel pulleys** are **40 to 60 % lighter** than cast iron; **wooden pulleys** are about **2/3 the weight** with higher friction.

Why does a crowned rim keep a belt centered? When a flat belt drifts slightly off center onto the tapered slope of a crown, the edge nearer the peak experiences a slightly larger circumference and pulls ahead, tilting the approaching belt span back toward the center until equilibrium is restored at the crown peak. And why are pulley arms elliptical with the major axis $a_1 = 2b_1$ aligned in the plane of rotation? Torque bends each arm in the plane of rotation like a cantilever fixed at the hub, so placing the deeper axis $a_1$ in that plane maximizes section modulus $Z = \frac{\pi}{32}b_1 a_1^2$ while the streamlined profile cuts air drag.

![[15.5-16-pulley-crown-and-arm-section.webp|580]]
*Pulley mechanics: (a) crowned rim self-centering geometry and face-width allowance, and (b) elliptical arm cross-section oriented with major axis $a_1 = 2b_1$ in the plane of rotation.*

> [!info] Design of a cast iron pulley
> **Rim.** Diameter $D$ is fixed by the velocity ratio or limited by centrifugal hoop stress $\sigma_t = \rho v^2$ with cast iron density $\rho = 7200\ \text{kg/m}^3$. Face width is $B = 1.25b$, or by IS 2122: add **13 mm** for belt width up to 125 mm, **25 mm** for 125 to 250 mm, **38 mm** for 250 to 375 mm and **50 mm** up to 500 mm. Rim thickness is $\dfrac{D}{300} + 2$ to $\dfrac{D}{200} + 3\ \text{mm}$ for a single belt, or $\dfrac{D}{200} + 6\ \text{mm}$ for a double belt.
>
> **Arms.** Use a solid web below $D = 200\ \text{mm}$, **4 arms** for $D = 200$ to $600\ \text{mm}$, and **6 arms** for $D = 600$ to $1500\ \text{mm}$. Each arm is elliptical ($a_1 = 2b_1$) and designed as a **cantilever fixed at the hub** assuming only **half the arms ($n/2$)** carry the transmitted torque $T$ at any instant:
>
> $$M = \frac{T}{R\,(n/2)} \times R = \frac{2T}{n} \qquad Z = \frac{\pi}{32}\,b_1\,a_1^2 = \frac{\pi}{8}b_1^3 \qquad \sigma_b = \frac{M}{Z}$$
>
> Arms taper from hub to rim at **1/48 to 1/32** (so the rim-end dimensions are roughly two thirds of the hub-end dimensions). When face width $B$ exceeds diameter $D$, use **two rows of arms**.
>
> **Hub.** Outside diameter $d_1 = 1.5d + 25\ \text{mm}$, capped at **$2d$** (where $d$ is shaft diameter). Hub length $L = \dfrac{\pi}{2}d$, subject to the bounds **$\dfrac{2}{3}B \le L \le B$**.
>
> *(Khurmi Ch. 19, pp. 719-720)*

![[15.5-12-two-row-arms.webp|240]]
*Fig. 19.4. Cast iron pulley with two rows of arms, used when the pulley face width exceeds its diameter (Khurmi Ch. 19, p. 720).*

> [!tip] Quick fact
> Cast iron pulley arm count: **web** for $D < 200\ \text{mm}$, **4 arms** for $200\text{ to }600\ \text{mm}$, **6 arms** for $600\text{ to }1500\ \text{mm}$. Always assume only **$n/2$ arms** carry torque ($M = 2T/n$) and check the hub limits $d_1 \le 2d$ and $\frac{2}{3}B \le L \le B$.

> [!example] Worked Example 9. Pulley arms (Khurmi Example 19.1)
> A cast iron pulley transmits 20 kW at 300 r.p.m. The diameter of the pulley is 550 mm and it has four straight arms of elliptical cross-section in which the major axis is twice the minor axis. Find the dimensions of the arm if the maximum bending stress is not to exceed 15 MPa. *(Khurmi Ch. 19, pp. 720-721)*
>
> **Basis:** $n = 4$ arms; half the arms carry the torque ($M = 2T/n$); $a_1 = 2b_1$; $\sigma_b = 15\ \text{MPa}$. Notice that the pulley diameter $D = 550\ \text{mm}$ cancels out of $M = [T / (R \cdot n/2)] \times R$.
>
> **1. Transmitted torque and bending moment per arm**
>
> $$T = \frac{60 P}{2\pi N} = \frac{60(20\,000\ \text{W})}{2\pi(300\ \text{r.p.m.})} = 636.6\ \text{N}\cdot\text{m} = 636\,620\ \text{N}\cdot\text{mm}$$
>
> $$M = \frac{2T}{n} = \frac{2(636\,620\ \text{N}\cdot\text{mm})}{4} = 318\,310\ \text{N}\cdot\text{mm}$$
>
> **2. Elliptical cross-section dimensions**
>
> $$Z = \frac{\pi}{32} b_1 a_1^2 = \frac{\pi}{32} b_1 (2b_1)^2 = \frac{\pi}{8} b_1^3$$
>
> $$\sigma_b = \frac{M}{Z} \implies 15\ \text{N/mm}^2 = \frac{318\,310\ \text{N}\cdot\text{mm}}{(\pi/8) b_1^3}$$
>
> $$b_1^3 = \frac{8(318\,310)}{\pi(15)} = 54\,038\ \text{mm}^3 \implies b_1 = 37.8\ \text{mm}$$
>
> $$a_1 = 2b_1 = 2(37.8\ \text{mm}) = 75.6\ \text{mm}$$
>
> > [!success] Answer
> > Minor axis **$b_1 = 37.8\ \text{mm}$** and major axis **$a_1 = 75.6\ \text{mm}$**, with the major axis aligned in the plane of rotation.

> [!example] Worked Example 10. Belt, shaft and pulley parts (Khurmi Example 19.3)
> A cast iron pulley of 0.9 m diameter transmits 7.5 kW at 200 r.p.m. using a leather belt whose maximum allowable tension is 145 N per 10 mm width. Take $T_1 = 2T_2$, six elliptical arms ($a_1 = 2b_1$, $\sigma_b = 15\ \text{MPa}$) and allowable shaft shear stress $\tau = 63\ \text{MPa}$. Find the belt width, shaft diameter and main pulley dimensions. *(Khurmi Ch. 19, pp. 723-725)*
>
> **Basis:** $v = 9.425\ \text{m/s} < 10\ \text{m/s}$, so $T_C$ is neglected; shaft sized in pure torsion per [[Shaft Design]]; IS 2122 face allowance used.
>
> **1. Belt width**
>
> $$v = \frac{\pi D N}{60} = \frac{\pi(0.9\ \text{m})(200\ \text{r.p.m.})}{60\ \text{s/min}} = 9.425\ \text{m/s}$$
>
> $$T_1 - T_2 = \frac{P}{v} = \frac{7500\ \text{W}}{9.425\ \text{m/s}} = 795.8\ \text{N}$$
>
> Since $T_1 = 2T_2$, $T_2 = 795.8\ \text{N}$ and $T_1 = 1591.6\ \text{N}$.
>
> $$b = \frac{1591.6\ \text{N}}{14.5\ \text{N/mm}} = 109.8\ \text{mm} \implies \text{adopt standard width } b = 112\ \text{mm}$$
>
> **2. Shaft diameter**
>
> $$T = \frac{60 P}{2\pi N} = \frac{60(7500\ \text{W})}{2\pi(200\ \text{r.p.m.})} = 358.1\ \text{N}\cdot\text{m} = 358\,100\ \text{N}\cdot\text{mm}$$
>
> $$d = \left(\frac{16 T}{\pi \tau}\right)^{1/3} = \left(\frac{16 \times 358\,100\ \text{N}\cdot\text{mm}}{\pi \times 63\ \text{N/mm}^2}\right)^{1/3} = 30.7\ \text{mm} \implies \text{adopt standard } d = 35\ \text{mm}$$
>
> **3. Pulley rim, arms and hub**
>
> Face width (IS 2122, $b \le 125\ \text{mm}$): $B = b + 13\ \text{mm} = 112 + 13 = 125\ \text{mm}$.
>
> Rim thickness (single belt): $t_r = \dfrac{D}{300} + 2 = \dfrac{900}{300} + 2 = 5\ \text{mm}$.
>
> Arms ($n = 6$): $M = \dfrac{2T}{n} = \dfrac{2(358\,100\ \text{N}\cdot\text{mm})}{6} = 119\,367\ \text{N}\cdot\text{mm}$.
>
> $$b_1 = \left(\frac{8 M}{\pi \sigma_b}\right)^{1/3} = \left(\frac{8 \times 119\,367}{\pi \times 15}\right)^{1/3} = 27.3\ \text{mm} \implies \text{adopt } b_1 = 30\ \text{mm},\ a_1 = 60\ \text{mm}$$
>
> Hub outside diameter: $d_1 = 1.5(35) + 25 = 77.5\ \text{mm} > 2d = 70\ \text{mm}$, so cap at $d_1 = 70\ \text{mm}$.
>
> Hub length: $L = \dfrac{\pi}{2}(35) = 55.0\ \text{mm}$, which is below the minimum $\dfrac{2}{3}B = \dfrac{2}{3}(125) = 83.3\ \text{mm}$, so adopt $L = 85\ \text{mm}$.
>
> > [!success] Answer
> > Belt width **112 mm**; shaft diameter **35 mm**; pulley face width **125 mm**, rim thickness **5 mm**, six arms **30 mm × 60 mm**, hub **70 mm** outer diameter and **85 mm** long.

## 9. Self-checks

> [!question]- 1. On which pulley is the angle of contact taken, and when does the other pulley govern?
> > [!success]- Answer
> > On the smaller pulley when both pulleys have the same material and friction coefficient. When $\mu$ or $\theta$ differ between the two pulleys, the pulley with the **smaller product $\mu\theta$** slips first and sets the slip limit.

> [!question]- 2. Why does centrifugal tension not change the power equation $P = (T_1 - T_2)v$, yet still cap the maximum power a belt can transmit?
> > [!success]- Answer
> > Centrifugal tension $T_C = mv^2$ adds equally to both runs, so $(T_1 + T_C) - (T_2 + T_C) = T_1 - T_2$. However, the belt cross-section has a fixed safe tension $T = \sigma bt = T_1 + T_C$, so rising $T_C$ reduces the usable tight-side tension $T_1 = T - T_C$ available for driving torque.

> [!question]- 3. What share of the maximum allowable belt tension is absorbed by centrifugal tension at maximum power?
> > [!success]- Answer
> > Exactly one third: $T = 3T_C$, leaving $T_1 = 2T/3$ and giving optimum speed $v = \sqrt{T/(3m)} = \sqrt{\sigma/(3\rho)}$.

> [!question]- 4. Why should the tight side of a horizontal open belt drive be placed on the bottom?
> > [!success]- Answer
> > Placing the slack side on top allows its weight to sag inward toward both pulleys, increasing the angle of contact $\theta$ and raising the tension ratio $e^{\mu\theta}$.

> [!question]- 5. What is the physical difference between belt slip and belt creep?
> > [!success]- Answer
> > Slip is gross loss of frictional grip where the pulley moves relative to the belt because torque exceeds friction capacity. Creep is the unavoidable elastic relative motion caused by the belt stretching on the tight side and contracting on the slack side as it rounds each pulley. Both reduce the driven speed.

> [!question]- 6. Why is a flat belt pulley rim crowned, and what is the standard crown height?
> > [!success]- Answer
> > Crowning makes the rim slightly convex so a displaced belt climbs back toward the largest diameter at the center of the face instead of running off the edge. Standard crowning is about **9 mm per 300 mm** of face width.

> [!question]- 7. Why does a crossed flat belt fit every step of a stepped cone pulley at constant center distance when $r_1 + r_2$ is constant, whereas an open belt does not?
> > [!success]- Answer
> > In the crossed belt length formula $L = \pi(r_1 + r_2) + 2x + (r_1 + r_2)^2/x$, every term depends only on $(r_1 + r_2)$ and $x$. The open belt length formula contains $(r_1 - r_2)^2/x$, which changes when the step ratio changes even if $r_1 + r_2$ stays fixed.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Velocity ratio with slip and belt thickness

**Spot it.** The problem asks for the driven pulley speed $N_2$ (or $N_4$ in a compound drive) and specifies belt thickness $t$ or percentage slip $s$.

**3-Minute Steps.**
1. Compute the ideal ratio using $N_2 = N_1\dfrac{d_1 + t}{d_2 + t}$ (drop $t$ if not given).
2. Multiply by $(1 - s/100)$ once for each belt stage.

**Traps and conventions.** In a compound drive with slip $s$ at each drive, multiply by $(1 - s/100)^2$, not $(1 - s/100)$.

**Sanity check.** Slip always lowers the driven speed below the ideal geometric value.

### Pattern 2: Arc of contact and belt length

**Spot it.** The prompt names an "open belt" or "crossed belt" with two pulley diameters and a center distance $x$ (or $C$).

**3-Minute Steps.**
1. For an open belt, compute $\sin\alpha = (r_1 - r_2)/x$ and small-pulley arc $\theta = 180^\circ - 2\alpha$.
2. For a crossed belt, compute $\sin\alpha = (r_1 + r_2)/x$ and arc $\theta = 180^\circ + 2\alpha$.
3. Substitute into the length formula from Section 4 with radii ($/x$) or diameters ($/4x$).

**Traps and conventions.** Confusing radii with diameters in $(d_1 \mp d_2)^2/(4x)$, or using the large pulley arc on an open drive.

**Sanity check.** An open small-pulley arc is always below $180^\circ$; a crossed arc is always above $180^\circ$.

### Pattern 3: Power capacity and belt width

**Spot it.** The prompt gives or asks for power $P$, belt width $b$, allowable stress $\sigma$, friction coefficient $\mu$ and arc of contact $\theta$.

**3-Minute Steps.**
1. Compute belt velocity $v = \pi DN/60$ and convert $\theta$ to radians.
2. Evaluate $R = e^{\mu\theta}$ on the pulley with the smaller $\mu\theta$.
3. If finding power: compute $T = \sigma bt$, $T_C = mv^2$ (for $v > 10\ \text{m/s}$), $T_1 = T - T_C$, $T_2 = T_1/R$ and $P = (T_1 - T_2)v$.
4. If finding width $b$: find $T_1 - T_2 = P/v$, solve $T_1 = (T_1 - T_2)\dfrac{R}{R - 1}$, then solve $T_1 + (\rho t v^2)b = (\sigma t)b$ for $b$ and round up to a standard width.

**Traps and conventions.** Plugging degrees into $e^{\mu\theta}$; omitting $T_C$ above 10 m/s; forgetting that "net driving tension" means $T_1 - T_2$.

**Sanity check.** Leather allowable stresses sit around 1.5 to 3 MPa, and $T_1/T_2$ typically falls between 2 and 4.

### Pattern 4: Maximum power and optimum belt speed

**Spot it.** The prompt asks for "maximum power", "speed for maximum power" or states that centrifugal tension takes one third of the maximum tension.

**3-Minute Steps.**
1. Set $T_C = T/3$ and $T_1 = 2T/3$.
2. Compute $v_{\max P} = \sqrt{T/(3m)}$ (or $\sqrt{\sigma/(3\rho)}$).
3. Find $T_2 = T_1/e^{\mu\theta}$ and $P_{\max} = (T_1 - T_2)v_{\max P}$.

**Traps and conventions.** "33 % of maximum tension as centrifugal tension" is the exact maximum-power condition.

**Sanity check.** Optimum speeds for standard leather belts usually land between 20 and 30 m/s.

### Pattern 5: Initial tension and pulley arm sizing

**Spot it.** The prompt mentions "initial tension $T_0$", "when stationary", or asks to size cast iron pulley arms and hub.

**3-Minute Steps.**
1. For initial tension, write $T_1 + T_2 = 2T_0 - 2T_C$, pair with $T_1/T_2 = e^{\mu\theta}$, solve $T_2 = (2T_0 - 2T_C)/(1 + e^{\mu\theta})$, then compute $P = (T_1 - T_2)v$.
2. For pulley arms, compute $T = 60P/(2\pi N)$, arm bending moment $M = 2T/n$, and $b_1 = [8M/(\pi\sigma_b)]^{1/3}$ with $a_1 = 2b_1$.

**Traps and conventions.** Subtract $2T_C$ from $2T_0$ only when centrifugal tension is included; convert torque $T$ to $\text{N}\cdot\text{mm}$ before dividing by $\sigma_b$ in MPa.

**Sanity check.** Without $T_C$, $T_0$ sits midway between $T_2$ and $T_1$ ($T_2 < T_0 < T_1$).

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Belt velocity | $v = \dfrac{\pi d N}{60}$ | $d$ in m, $N$ in r.p.m., $v$ in m/s |
| Velocity ratio (thickness and slip) | $\dfrac{N_2}{N_1} = \dfrac{d_1 + t}{d_2 + t}\left(1 - \dfrac{s}{100}\right)$ | $t$ in mm, $s = s_1 + s_2$ in % |
| Velocity ratio with creep | $\dfrac{N_2}{N_1} = \dfrac{d_1}{d_2}\cdot\dfrac{E + \sqrt{\sigma_2}}{E + \sqrt{\sigma_1}}$ | $E, \sigma_1, \sigma_2$ in consistent stress units |
| Open belt length | $L = \dfrac{\pi}{2}(d_1 + d_2) + 2x + \dfrac{(d_1 - d_2)^2}{4x}$ | $d_1, d_2, x, L$ in m (or mm) |
| Crossed belt length | $L = \dfrac{\pi}{2}(d_1 + d_2) + 2x + \dfrac{(d_1 + d_2)^2}{4x}$ | $d_1, d_2, x, L$ in m (or mm) |
| Angle of contact | Open: $\theta = (180^\circ - 2\alpha)\dfrac{\pi}{180^\circ}$, $\sin\alpha = \dfrac{r_1 - r_2}{x}$<br>Crossed: $\theta = (180^\circ + 2\alpha)\dfrac{\pi}{180^\circ}$, $\sin\alpha = \dfrac{r_1 + r_2}{x}$ | $\theta$ in rad for $e^{\mu\theta}$ |
| Power transmitted | $P = (T_1 - T_2)v$ | $T_1, T_2$ in N, $v$ in m/s, $P$ in W |
| Ratio of driving tensions | $\dfrac{T_1}{T_2} = e^{\mu\theta}$ | $\mu$ dimensionless, $\theta$ in rad |
| Centrifugal tension | $T_C = mv^2$, $m = bt\rho$ | $b, t$ in m, $\rho$ in $\text{kg/m}^3$, $m$ in kg/m |
| Maximum belt tension | $T = \sigma bt = T_1 + T_C$ | $\sigma$ in Pa (or MPa with mm), $T$ in N |
| Condition for maximum power | $T = 3T_C$, $T_1 = \dfrac{2T}{3}$, $v_{\max P} = \sqrt{\dfrac{T}{3m}} = \sqrt{\dfrac{\sigma}{3\rho}}$ | $T$ in N, $m$ in kg/m, $v$ in m/s |
| Initial tension (elastic) | $T_0 = \dfrac{T_1 + T_2 + 2T_C}{2}$ | $T_0, T_1, T_2, T_C$ in N |
| Initial tension (Barth) | $\sqrt{T_1} + \sqrt{T_2} = 2\sqrt{T_0}$ | Neglecting $T_C$ |
| Barth friction (leather on CI) | $\mu = 0.54 - \dfrac{42.6}{152.6 + v}$ | $v$ in **m/min** |
| Pulley rim hoop stress | $\sigma_t = \rho v^2$ | Cast iron $\rho = 7200\ \text{kg/m}^3$ |
| Pulley arm bending | $M = \dfrac{2T}{n}$, $Z = \dfrac{\pi}{32}b_1 a_1^2 = \dfrac{\pi}{8}b_1^3$, $\sigma_b = \dfrac{M}{Z}$ | $T, M$ in $\text{N}\cdot\text{mm}$, $b_1, a_1$ in mm |
| Pulley hub proportions | $d_1 = 1.5d + 25 \le 2d$; $L = \dfrac{\pi}{2}d$ with $\dfrac{2}{3}B \le L \le B$ | $d, d_1, B, L$ in mm |

## Appendix B. Board traps

1. **Radians inside $e^{\mu\theta}$:** always convert $\theta$ from degrees to radians before taking the exponential; plugging $160^\circ$ directly gives an absurd tension ratio.
2. **Subscript swap from Statics:** [[Dry Friction and Applications]] writes $T_2 = T_1 e^{\mu\beta}$ ($T_2 > T_1$), whereas Machine Design writes $T_1/T_2 = e^{\mu\theta}$ ($T_1 > T_2$). Always identify which side is tight from the physics.
3. **Speed classes and ceiling:** light drives run up to 10 m/s, medium 10 to 22 m/s, and heavy above 22 m/s; Philippine board questions also note that flat leather belts are not recommended beyond **4,000 to 4,500 fpm** (about 20 to 23 m/s).
4. **Hair side against the pulley:** the smoother hair side of a leather belt always contacts the pulley rim for higher grip and power capacity.
5. **Crossed belt limits:** keep shaft center distance at least **$20b$** and belt speed below **15 m/s** to control rubbing wear at the cross.
6. **Quarter-turn face width:** pulley face width must be at least **$1.4b$** so the belt does not walk off the rim.
7. **Centrifugal tension role:** $T_C = mv^2$ cancels out of $T_{t1} - T_{t2}$, so it does not change $P = (T_1 - T_2)v$ for fixed $T_1$ and $T_2$, yet it steals usable stress from $T = \sigma bt = T_1 + T_C$. Include it whenever $v > 10\ \text{m/s}$.
8. **Maximum power split:** at maximum power, one third of $T$ goes to centrifugal tension ($T_C = T/3$) and two thirds remain for $T_1$.
9. **Barth friction velocity unit:** $v$ in $\mu = 0.54 - 42.6/(152.6 + v)$ must be entered in **m/min** rather than m/s.
10. **Radii versus diameters in belt length:** the quadratic term is $(r_1 \mp r_2)^2/x$ with radii, or $(d_1 \mp d_2)^2/(4x)$ with diameters.
11. **Pulley crowning:** typical crown height is **9 mm per 300 mm** of face width to keep the belt self-centered.
12. **Pulley materials:** steel pulleys are **40 to 60 % lighter** than cast iron for high speeds; wooden pulleys are about **2/3 the weight** with higher friction.
13. **Fast and loose pulleys:** the loose pulley has a longer hub running on a bush, and the fast pulley rim has a slightly larger diameter so the belt relaxes on the loose pulley.
14. **Pulley face and hub bounds:** face width is wider than the belt ($1.25b$ or IS 2122 allowance), hub outer diameter is capped at $2d$, and hub length must satisfy $\frac{2}{3}B \le L \le B$.

## Appendix C. Source index

Khurmi and Gupta, *A Textbook of Machine Design*, Chapters 18 and 19. Printed pages are the book's own; the PDF page is 21 higher.

| Printed page | Book content | Pack section |
|---|---|---|
| 677-682 | 18.1 to 18.11 selection, types, materials, friction, sizes, joints; Figs. 18.2, 18.3; Tables 18.1 to 18.4 | 1 |
| 682-685 | 18.12 types of drives; Figs. 18.4 to 18.11 | 2 |
| 686-688 | 18.13 to 18.15 velocity ratio, slip, creep; Fig. 18.12; Example 18.1 | 3 |
| 688-692 | 18.16, 18.17 belt lengths; Figs. 18.13, 18.14 | 4 |
| 692-695 | 18.18, 18.19 power and tension ratio; Fig. 18.16; Example 18.2 | 5 |
| 695-699 | 18.20 to 18.22 centrifugal tension, maximum tension, maximum power; Fig. 18.18; Example 18.3 | 6 |
| 699-705 | Examples 18.4 to 18.8 | 6 (18.6, 18.7 not worked; same method) |
| 705-711 | 18.23 initial tension; Examples 18.9 to 18.11 | 7 (18.10 not worked) |
| 711-714 | Exercises, questions, objective questions | not used |
| 715-719 | 19.1 to 19.7 pulley types; Figs. 19.1 to 19.3; Table 19.1 | 8 |
| 719-721 | 19.8 design of cast iron pulleys; Fig. 19.4; Example 19.1 | 8 |
| 721-725 | Examples 19.2, 19.3 | 8 (19.2 not worked) |

**Figure inventory (`.webp` in `Images/`):**

| File | Section | Origin |
|---|---|---|
| `15.5-01-leather-belt-layers.webp` | 1 | Khurmi Fig. 18.2 (p. 679), converted from PNG |
| `15.5-02-belt-joints.webp` | 1 | Khurmi Fig. 18.3 (p. 682), converted from PNG |
| `15.5-03-open-belt-drive.webp` | 2 | Khurmi Fig. 18.4 (p. 683), converted from PNG |
| `15.5-04-crossed-belt-drive.webp` | 2 | Khurmi Fig. 18.5 (p. 683), converted from PNG |
| `15.5-05-quarter-turn-drive.webp` | 2 | Khurmi Fig. 18.6 (p. 684), converted from PNG |
| `15.5-13-compound-drive-ex181.webp` | 3 | Khurmi Fig. 18.12 (p. 688), converted from PNG |
| `15.5-06-open-belt-length.webp` | 4 | Khurmi Fig. 18.13 (p. 688), converted from PNG |
| `15.5-07-crossed-belt-length.webp` | 4 | Khurmi Fig. 18.14 (p. 690), converted from PNG |
| `15.5-08-tension-ratio.webp` | 5 | Khurmi Fig. 18.16 (p. 693), converted from PNG |
| `15.5-09-centrifugal-tension.webp` | 6 | Khurmi Fig. 18.18 (p. 695), converted from PNG |
| `15.5-14-max-power-speed-curve.webp` | 6 | Plotted from Khurmi Example 18.8 data ($T = 1600\text{ N}$, $m = 1.0\text{ kg/m}$) |
| `15.5-15-initial-tension-balance.webp` | 7 | Schematic of static vs. running initial tension balance |
| `15.5-10-cast-iron-pulleys.webp` | 8 | Khurmi Fig. 19.1 (p. 716), converted from PNG |
| `15.5-11-fast-loose-pulley.webp` | 8 | Khurmi Fig. 19.3 (p. 718), converted from PNG |
| `15.5-16-pulley-crown-and-arm-section.webp` | 8 | Schematic of pulley rim crowning and elliptical arm section |
| `15.5-12-two-row-arms.webp` | 8 | Khurmi Fig. 19.4 (p. 720), converted from PNG |

[^ex1811]: In Example 18.11 the book prints the second power as "3.217 kW", but its own tensions give $(1939 - 898)(3.142) = 3271$ W, and the percentage it then quotes (9.03 %) uses 3.271 kW. The digits are transposed; 3.27 kW is the value that fits.
