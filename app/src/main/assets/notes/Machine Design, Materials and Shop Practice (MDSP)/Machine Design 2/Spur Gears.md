---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Gears"
subtopic:
  - Gear geometry & tooth proportions
  - Gear strength & dynamics
  - Gear types & terminology
concepts:
  - classification of gears
  - pitch circle, module, circular and diametral pitch, base pitch
  - addendum, dedendum, clearance, backlash
  - law of gearing
  - cycloidal and involute teeth
  - pressure angle, 14.5 and 20 degree systems, standard proportions
  - interference and minimum number of teeth
  - gear materials, allowable static stress
  - Lewis beam strength, form factor, Barth velocity factor
  - Buckingham dynamic load, static load, wear load
  - English-unit PRC board gear equations
  - causes of gear tooth failure
  - design procedure for spur gears
  - gear construction, shaft, arms, hub and rim
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 28 Spur Gears, pp. 1021-1065"
  - "Llovido, Machine Design Reviewer (Lecture), Section L: Spur Gears, pp. 54-60"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - gears
  - spur-gears
semester: 4th Year - 2nd Semester
needs:
  - "[[Gears and Gear Trains]]"
  - "[[Variable Stresses and Fatigue]]"
  - "[[Shaft Design]]"
---
# Spur Gears

> [!abstract] Overview
> - **Section 1** explains why toothed wheels replace friction wheels in positive drives and states their advantages and limits.
> - **Section 2** classifies gears by shaft axes, pitch-line velocity, gearing arrangement and tooth shape.
> - **Section 3** defines spur gear circles, pitches, depths, backlash and contact terms.
> - **Section 4** states the law of gearing, and **Section 5** compares cycloidal and involute profiles alongside the standard tooth systems (Table 28.1) and English diametral-pitch proportions.
> - **Section 6** covers interference and the minimum number of pinion teeth (Worked Example 1, Khurmi Example 28.1); **Section 7** consolidates the geometry and tooth-force formulas (Worked Example 2).
> - **Section 8** summarizes gear materials and allowable static stresses (Table 28.4).
> - **Sections 9 and 10** develop beam strength through the Lewis equation and Barth velocity factor (Worked Examples 3 and 4, Khurmi Examples 28.2 and 28.3), then Buckingham dynamic, static and wear loads plus US-unit PRC board forms (Worked Examples 5 and 6, Khurmi Examples 28.4 and 28.5).
> - **Section 11** identifies the five tooth failure modes and their design remedies; **Section 12** lays out the five-step design sequence (Worked Example 7, Khurmi Example 28.6).
> - **Section 13** sizes the gear body, shaft, hub, arms and rim (Worked Example 8, Khurmi Example 28.7).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 28, cited as *(Khurmi Ch. 28, p. n)* with printed page numbers; and Agerico U. Llovido, *Machine Design Reviewer*, Section L, cited as *(Llovido, p. n)* for English-unit PRC board conventions. Worked Example numbers follow Khurmi except Worked Example 2 (supplementary).

**How to read this pack.** A board spur gear problem falls into one of three groups: geometry (module, tooth count, diameters, centre distance), beam strength (Lewis equation $W_T = \sigma_o C_v\, b\,\pi m\, y$ against $W_T = P/v$), or load checks (Buckingham dynamic, static endurance and wear loads). Sections 3, 7, 9 and 10 hold those calculations; the remaining sections supply the physical context, materials, failure modes and body sizing. Helical, bevel and worm gear design builds directly on this pack in [[Helical, Bevel and Worm Gears]].

**Assumed background.** Involute kinematics, contact ratio and gear-train ratios from [[Gears and Gear Trains]] (note that [[Gears and Gear Trains]] uses $N$, $d$ and $C$ for teeth, pitch diameter and centre distance, whereas Khurmi Ch. 28 uses $T$, $D$ and $L$; this pack follows Khurmi's $T$, $D$ and $L$ in SI problems and notes Llovido's $N_g$, $P_d$, $C$ and $F_t$ for US-unit problems). Repeated-load fatigue and endurance limits from [[Variable Stresses and Fatigue]]. Combined bending and torsion shaft sizing from [[Shaft Design]].

## 1. Gear drives

Open the casing of an industrial speed reducer or a lathe headstock and you see pairs of machined steel wheels locked onto parallel shafts, their outer rims cut into evenly spaced teeth that mesh in an oil bath. A motor drives the smaller wheel (the **pinion**), whose teeth push directly against the teeth of the larger wheel (the **gear**) to step speed down and torque up in a tight housing. Unlike a flat or V-belt drive, which relies on friction and slips slightly whenever torque spikes, mating teeth lock mechanically so the output shaft cannot fall behind the input shaft.

Belts slip, so the velocity ratio of a belt drive varies slightly with load. Where an exact speed ratio is required, as in a clock train or a screw-cutting lathe, a gear train provides a positive drive. Gears also fit into short centre distances where belts cannot maintain adequate arc of contact *(Khurmi Ch. 28, p. 1021)*.

Two smooth cylinders pressed together transmit motion only while the tangential force stays below the limiting friction force $F = \mu R_N$. Cutting interlocking projections and spaces along their rims removes slip altogether. Kinematically, a pair of gears behaves like two smooth friction cylinders rolling on each other without slip along their **pitch circles** *(Khurmi Ch. 28, p. 1022)*.

![[15.12-01-friction-wheels-gear.webp|520]]
*Friction wheels and the equivalent toothed gear pair rolling on their pitch circles (Khurmi Ch. 28, Fig. 28.1 and 28.2, p. 1022).*

> [!tip] Quick fact
> **Advantages of gear drives:** exact velocity ratio, high power capacity, compact centre distances, high efficiency, reliable service and compact layout.
> **Disadvantages:** higher manufacturing cost (special cutters and hobbing machines), sensitivity to cutting errors (causing vibration and noise) and mandatory lubrication *(Khurmi Ch. 28, pp. 1022-1023)*.

## 2. Classification of gears

Different machine layouts place driving and driven shafts parallel, intersecting at an angle, or offset in space without meeting. A gearbox designer chooses the gear family first from the shaft geometry, then from the pitch-line speed and whether the shafts must turn in opposite directions or the same direction.

> [!info] Classes of gear
> 1. **By position of shaft axes.** Parallel shafts use **spur gears** (teeth straight and parallel to the shaft axis) or **helical gears** (teeth inclined to the axis; a double helical or **herringbone** gear cancels axial end thrust). Intersecting shafts use **bevel gears**; equal bevel gears on perpendicular shafts are **mitre gears**. Non-parallel, non-intersecting shafts use **skew bevel (spiral)** gears; a **worm drive** is a spiral gear pair with shafts usually at $90^\circ$.
> 2. **By peripheral velocity.** **Low velocity**: below $3\ \text{m/s}$. **Medium velocity**: $3$ to $15\ \text{m/s}$. **High velocity**: above $15\ \text{m/s}$.
> 3. **By type of gearing.** **External gearing**: teeth sit on the outside of both wheels and the shafts turn in opposite directions; the larger wheel is the **gear** and the smaller is the **pinion**. **Internal gearing**: teeth on the larger wheel (**annular wheel**) face inward, so both shafts turn in the same direction. **Rack and pinion**: a pinion meshes with a straight toothed bar (a wheel of infinite radius) to convert rotary motion to linear motion.
> 4. **By position of teeth on the gear surface.** Straight, inclined or curved.
>
> *(Khurmi Ch. 28, pp. 1023-1024)*

![[15.12-02-helical-bevel-spiral.webp|520]]
*Single helical, double helical, bevel and spiral gears classified by shaft arrangement (Khurmi Ch. 28, Fig. 28.3, p. 1023).*

![[15.12-03-external-internal-gearing.webp|480]]
*External gearing with opposite shaft rotation and internal gearing with same-direction rotation (Khurmi Ch. 28, Fig. 28.4, p. 1024).*

![[15.12-04-rack-pinion.webp|400]]
*Rack and pinion converting rotary shaft motion into straight-line travel (Khurmi Ch. 28, Fig. 28.5, p. 1024).*

> [!tip] Quick fact
> Spur gears produce **zero axial thrust** because their teeth are parallel to the shaft axis, so they need only radial bearings. Helical gears run with less noise at high speed because tooth contact builds gradually across the face width, but single helical gears require thrust bearings to absorb the axial force component.

## 3. Terms used in gears

Look closely at the profile of a single spur tooth on a real wheel. The tooth rises from a curved root fillet at the bottom of the space, crosses an imaginary rolling line (**pitch circle**) halfway up its flank, and ends in a flat tip (**top land**). Every strength and clearance calculation depends on naming those circles and distances consistently; a 0.2 mm error in root clearance or tooth thickness can cause the tip of one gear to bottom out in the mating root and lock the drive.

![[15.12-05-gear-terms.webp|560]]
*Standard spur gear tooth circles, depths, pitches and flank regions (Khurmi Ch. 28, Fig. 28.6, p. 1025).*

> [!info] Circles and pitches
> - **Pitch circle:** the imaginary circle that by pure rolling gives the same motion as the actual gear. Its diameter $D$ (**pitch diameter**) specifies the size of the gear. The **pitch point** $P$ is the common point of tangency of two meshing pitch circles.
> - **Pressure angle** $\phi$ (**angle of obliquity**): the angle between the common normal at the point of tooth contact and the common tangent at the pitch point. Standard values are **$14\tfrac{1}{2}^\circ$** and **$20^\circ$** (plus **$25^\circ$** in some US full-depth standards).
> - **Addendum circle** (outside circle): circle passing through the tops of the teeth. **Dedendum circle** (root circle): circle passing through the bottoms of the tooth spaces. **Base circle**: circle from which the involute profile is generated, with diameter $D_b = D\cos\phi$.
> - **Circular pitch** $p_c = \pi D / T$: distance measured along the pitch circle from a point on one tooth to the corresponding point on the next tooth. Two gears mesh properly only if they share the **same circular pitch** (and therefore the same module or diametral pitch).
> - **Diametral pitch** $p_d = T / D$ (number of teeth per unit pitch diameter, usually teeth per inch in US practice), related to circular pitch by $p_c\,p_d = \pi$.
> - **Base pitch** $p_b = p_c\cos\phi = \pi m\cos\phi$: distance along the base circle (or along the line of action) between adjacent parallel involute flanks *(Llovido, p. 57)*.
> - **Module** $m = D / T$ (in mm), so $p_c = \pi m$ and $m = 25.4 / p_d$ when converting from inches. Preferred IS standard modules (first choice): $1, 1.25, 1.5, 2, 2.5, 3, 4, 5, 6, 8, 10, 12, 16, 20, 25, 32, 40, 50\ \text{mm}$. Second choice: $1.125, 1.375, 1.75, 2.25, 2.75, 3.5, 4.5, 5.5, 7, 9, 11, 14, 18, 22, 28, 36, 45\ \text{mm}$.
>
> *(Khurmi Ch. 28, pp. 1025-1026)*

> [!info] Depths, thickness and contact terms
> - **Addendum** $a$: radial distance from the pitch circle to the top of the tooth. **Dedendum** $d$: radial distance from the pitch circle to the root circle.
> - **Clearance** $c$: radial gap between the top circle of one gear and the root circle of the mating gear, $c = d - a$. Clearance keeps the tooth tip from scraping the mating root and provides space for lubricant.
> - **Total (whole) depth**: addendum plus dedendum ($a + d$). **Working depth**: sum of the two mating addenda ($2a$ for standard equal-addendum gears), measured from the addendum circle to the clearance circle.
> - **Tooth thickness** and **tooth space**: arc widths measured along the pitch circle. **Backlash** is tooth space minus tooth thickness on the pitch circle.
> - **Face**: tooth surface above the pitch circle. **Flank**: tooth surface below the pitch circle. **Top land**: outer tip surface. **Fillet radius**: curve joining the tooth flank to the root circle (larger fillets lower root bending stress concentration). **Face width** $b$: axial length of the tooth.
> - **Path of contact**: segment of the common normal intercepted by the two addendum circles. **Arc of contact**: arc traced by a point on the pitch circle during engagement, split into **arc of approach** (before the pitch point) and **arc of recess** (after it).
> - **Contact ratio** $m_c$: arc of contact divided by circular pitch, equal to the average number of tooth pairs in mesh at once (see [[Gears and Gear Trains]] for full derivation).
>
> *(Khurmi Ch. 28, pp. 1026-1027)*

> [!tip] Quick fact
> **Backlash** is the difference between tooth space and tooth thickness measured along the pitch circle. It scales with the **module** and prevents jamming from thermal expansion, machining tolerance stack-up and oil-film buildup; without backlash, gears overheat and seize *(Khurmi Ch. 28, p. 1026)*.

## 4. Law of gearing

If two arbitrary curved teeth push against each other, the driven gear speeds up and slows down during every tooth pass and hammers the shafts with torsional vibration. To hold the output speed strictly steady while the input shaft turns at constant $\omega_1$, the tooth shapes must obey one kinematic condition derived in [[Gears and Gear Trains]] and restated here in Khurmi's notation.

Let two teeth touch at $Q$ with common normal $MN$. Because rigid teeth cannot separate or penetrate each other, the velocity components of $Q$ along the common normal $MN$ must be equal on both gears. Dropping perpendiculars $O_1M$ and $O_2N$ from the shaft centres onto $MN$ gives similar right triangles *(Khurmi Ch. 28, p. 1027)*:

$$\frac{\omega_1}{\omega_2} = \frac{O_2N}{O_1M} = \frac{O_2P}{O_1P}$$

The angular velocity ratio is inversely proportional to the distances from the two centres to point $P$, where the common normal intersects the line of centres $O_1O_2$.

![[15.12-06-law-of-gearing.webp|420]]
*Common normal MN at contact point Q intersecting the line of centres at pitch point P (Khurmi Ch. 28, Fig. 28.7, p. 1027).*

> [!info] Law of gearing
> For a **constant angular velocity ratio**, the common normal at the point of tooth contact must always pass through the **fixed pitch point** $P$ on the line of centres. Then:
>
> $$\frac{\omega_1}{\omega_2} = \frac{O_2P}{O_1P} = \frac{D_2}{D_1} = \frac{T_2}{T_1}$$
>
> Curves shaped to satisfy this condition are **conjugate profiles**. Making arbitrary conjugate pairs is expensive, so engineering practice standardizes on two curves: **cycloidal** and **involute** *(Khurmi Ch. 28, pp. 1028-1029)*.

> [!tip] Quick fact
> Sliding velocity between two meshing teeth is proportional to the distance from the pitch point $P$: it is **zero at the pitch point** (pure rolling) and reaches its maximum at the start of approach and the end of recess.

## 5. Tooth forms and systems

In a real gearbox, mounting tolerances and housing thermal expansion shift the shaft centre distance slightly by a few hundredths of a millimetre. The choice between cycloidal and involute tooth profiles determines whether that small shift ruins the speed ratio and also dictates how cheaply a shop can cut the teeth.

### Cycloidal teeth

A **cycloid** is traced by a point on a generating circle rolling along a straight line; an **epicycloid** is traced when the circle rolls outside a fixed pitch circle, and a **hypocycloid** when it rolls inside. A cycloidal tooth combines an **epicycloid face** above the pitch circle with a **hypocycloid flank** below it. For interchangeable gears, the generating rolling circles must have the same diameter *(Khurmi Ch. 28, p. 1029)*.

![[15.12-07-cycloidal-construction.webp|480]]
*Construction of cycloidal teeth for a rack and a gear wheel using rolling generating circles (Khurmi Ch. 28, Fig. 28.8, p. 1029).*

### Involute teeth

An **involute** is the curve traced by the end of a taut string unwound from a fixed cylinder called the **base circle** (or by a point on a straight line rolling without slip on the base circle). At every point on the involute, the normal to the tooth surface is tangent to the base circle. Because two meshing involute gears share the **common tangent to their two base circles** as their common normal, that line always cuts the line of centres at the same fixed pitch point $P$ and satisfies the law of gearing automatically.

The base circle radii are $O_1M = O_1P\cos\phi$ and $O_2N = O_2P\cos\phi$ so the centre distance is $L = (O_1M + O_2N)/\cos\phi$. If the shafts are mounted slightly farther apart, the base circles do not change, so the ratio of pitch radii (and therefore the **velocity ratio**) stays exact while the **operating pressure angle increases** *(Khurmi Ch. 28, pp. 1030-1031)*.

![[15.12-08-involute-construction.webp|480]]
*Involute tooth profile generated by unwrapping a taut line from the base circle (Khurmi Ch. 28, Fig. 28.10, p. 1031).*

> [!info] Involute compared with cycloidal teeth
> **Involute advantages:**
> - Centre distance can vary within small manufacturing limits without altering the velocity ratio.
> - The **pressure angle stays constant** from start to end of engagement for smooth running and lower wear.
> - Face and flank form a single continuous curve, and the basic involute rack has **straight sides**, so hobs and rack cutters are cheap and accurate to grind.
> - **Main drawback:** risk of **interference** on pinions with small tooth counts.
>
> **Cycloidal advantages:**
> - Wider flanks make the tooth **stronger for the same pitch** (historically used for cast teeth).
> - Contact occurs between convex and concave surfaces for slightly lower contact stress and wear.
> - **No interference** occurs.
> - **Main drawbacks:** pressure angle varies from maximum at entry to zero at the pitch point and back to maximum at exit (noisier running), and exact centre distance must be held.
>
> *(Khurmi Ch. 28, pp. 1031-1032)*

### Systems of gear teeth

Standardizing tooth proportions allows any two gears of the same module and system to mesh cleanly. Moving from $14\tfrac{1}{2}^\circ$ to $20^\circ$ tilts the line of action steeper, widening the tooth base where bending stress peaks and reducing the minimum pinion tooth count needed to avoid undercutting.

> [!info] The four standard systems
> 1. **14½° composite:** general-purpose cast or form-milled teeth; cycloidal at tip and root with an involute middle; stronger than $14\tfrac{1}{2}^\circ$ full depth but cannot be hobbed interchangeably.
> 2. **14½° full depth involute:** cut with straight-sided hobs; older standard for spur and helical gears and requires large minimum tooth counts.
> 3. **20° full depth involute:** standard modern hobbed form; the larger pressure angle creates a **wider root base and stronger tooth** than $14\tfrac{1}{2}^\circ$ while lowering the interference limit to 18 teeth.
> 4. **20° stub involute:** shorter addendum ($0.8m$) and dedendum ($1.0m$) shorten the cantilever moment arm, producing a stiff, heavy-duty tooth for shock loads at the cost of a slightly lower contact ratio.
>
> *(Khurmi Ch. 28, p. 1032)*

**Table 28.1. Standard tooth proportions in metric module $m$ and English diametral pitch $P_d$** *(Khurmi Ch. 28, p. 1032; Llovido, p. 58)*

| Particular | 14½° composite or full depth | 20° full depth | 20° stub | English full depth ($P_d$) | English stub ($P_d$) |
|---|---|---|---|---|---|
| Addendum $a$ | $1m$ | $1m$ | $0.8m$ | $1/P_d$ | $0.8/P_d$ |
| Dedendum $d$ | $1.25m$ | $1.25m$ | $1m$ | $1.25/P_d$ (min $1.157/P_d$) | $1/P_d$ |
| Working depth | $2m$ | $2m$ | $1.60m$ | $2/P_d$ | $1.6/P_d$ |
| Minimum total depth | $2.25m$ | $2.25m$ | $1.80m$ | $2.25/P_d$ (min $2.157/P_d$) | $1.8/P_d$ |
| Tooth thickness $t$ | $1.5708m$ | $1.5708m$ | $1.5708m$ | $\pi/(2P_d)$ | $\pi/(2P_d)$ |
| Minimum clearance $c$ | $0.25m$ | $0.25m$ | $0.2m$ | $0.25/P_d$ (min $0.157/P_d$) | $0.2/P_d$ |
| Fillet radius at root | $0.4m$ | $0.4m$ | $0.4m$ | $0.4/P_d$ | $0.4/P_d$ |

> [!tip] Quick fact
> Tooth thickness at the pitch circle is $p_c/2 = \pi m/2 = 1.5708m$ in every standard system. Clearance is dedendum minus addendum: $0.25m$ for full depth and $0.2m$ for $20^\circ$ stub. In US-unit board problems using $14\tfrac{1}{2}^\circ$ full depth, older standards occasionally use dedendum $= 1.157/P_d$ and clearance $= 0.157/P_d$ *(Llovido, p. 58)*.

## 6. Interference and minimum number of teeth

When a designer tries to pack a high speed reduction into a tiny gearbox by giving the pinion very few teeth (say 10 or 12 teeth), the hob or mating gear tip reaches below the pinion's base circle. Because no involute curve exists inside the base circle, the mating tip digs into the non-involute root flank and scoops metal away (**undercutting**) and thins the tooth root right where bending stress is highest.

![[15.12-09-interference.webp|520]]
*Interference points M and N marking the maximum allowable addendum circles along the common base tangent (Khurmi Ch. 28, Fig. 28.11, p. 1033).*

In Fig. 28.11, $MN$ is the common tangent to the base circles and $KL$ is the actual path of contact. If the addendum circle of the pinion extends beyond tangent point $N$ (or the wheel's addendum circle extends beyond $M$), the tooth tip contacts the mating gear inside its base circle and produces **interference** *(Khurmi Ch. 28, pp. 1033-1034)*.

> [!info] Condition to avoid interference
> Both addendum circles must cut the line of action **between the interference points $M$ and $N$**. The limiting addendum radii are:
>
> $$O_1N = \sqrt{r_b^2 + \left[(R+r)\sin\phi\right]^2} \qquad O_2M = \sqrt{R_b^2 + \left[(R+r)\sin\phi\right]^2}$$
>
> where $r_b = r\cos\phi$ and $R_b = R\cos\phi$. Practical remedies are increasing the number of pinion teeth, shortening the addendum (stub teeth), or increasing the pressure angle $\phi$ *(Khurmi Ch. 28, pp. 1033-1034)*.

**Table 28.2. Minimum pinion teeth to mesh with any gear or rack without interference** *(Khurmi Ch. 28, p. 1034)*

| Tooth system | Minimum pinion teeth |
|---|---|
| 14½° composite | 12 |
| 14½° full depth involute | 32 |
| 20° full depth involute | 18 |
| 20° stub involute | 14 |

For a specific gear ratio $G = T_G/T_P = D_G/D_P$ and wheel addendum fraction $A_W$ (equal to $1.0$ for standard full depth, $0.8$ for stub):

$$T_P = \frac{2A_W}{G\left[\sqrt{1 + \dfrac{1}{G}\left(\dfrac{1}{G} + 2\right)\sin^2\phi} - 1\right]}$$

> [!tip] Quick fact
> Letting $G \to \infty$ (a pinion meshing with a rack) gives $T_P = 2A_W/\sin^2\phi$, which evaluates to $17.1$ for $20^\circ$ full depth ($A_W = 1$). Rounding up gives **18 teeth**, the standard PRC board answer for $20^\circ$ full depth. Memorize the four limits: **12** ($14\tfrac{1}{2}^\circ$ composite), **32** ($14\tfrac{1}{2}^\circ$ full depth), **18** ($20^\circ$ full depth) and **14** ($20^\circ$ stub).

> [!example] Worked Example 1. Spur drive, interference and load (Khurmi Example 28.1)
> A single-reduction spur gear drive has a gear ratio of $10:1$, centre distance about $660\ \text{mm}$, and a pinion transmitting $500\ \text{kW}$ at $1800\ \text{r.p.m.}$ The involute teeth have standard addendum $m$, pressure angle $22.5^\circ$, and permissible normal pressure between teeth of $175\ \text{N}$ per mm of face width. Find (1) the nearest standard module without interference, (2) the number of teeth on each wheel, (3) the pinion face width, and (4) the radial load on the bearings due to the power transmitted. *(Khurmi Ch. 28, pp. 1046-1047)*
>
> **Basis.** External spur pair with $A_W = 1$, $G = 10$, $\phi = 22.5^\circ$, $L \approx 660\ \text{mm}$.
>
> **1. Minimum pinion teeth and module.**
> $$T_P = \frac{2A_W}{G\left[\sqrt{1 + \frac{1}{G}\left(\frac{1}{G} + 2\right)\sin^2\phi} - 1\right]}$$
> $$T_P = \frac{2(1)}{10\left[\sqrt{1 + 0.1(0.1 + 2)\sin^2 22.5^\circ} - 1\right]} = 13.11 \implies \text{at least } 14\ \text{teeth}$$
>
> From centre distance $L = (D_P + D_G)/2 = (D_P + 10D_P)/2 = 5.5 D_P = 660\ \text{mm}$:
> $$D_P = \frac{660\ \text{mm}}{5.5} = 120\ \text{mm}$$
> $$m = \frac{D_P}{T_P} = \frac{120\ \text{mm}}{14} = 8.57\ \text{mm}$$
> The nearest standard module that keeps $T_P \ge 14$ is **$m = 8\ \text{mm}$**.[^ex281]
>
> **2. Number of teeth.**
> $$T_P = \frac{D_P}{m} = \frac{120\ \text{mm}}{8\ \text{mm}} = 15\ \text{teeth}$$
> $$T_G = G\,T_P = 10 \times 15 = 150\ \text{teeth}$$
>
> **3. Pinion face width.**
> $$T = \frac{60P}{2\pi N} = \frac{60 \times 500 \times 10^3\ \text{W}}{2\pi \times 1800\ \text{r.p.m.}} = 2652.6\ \text{N}\cdot\text{m}$$
> $$W_T = \frac{T}{D_P/2} = \frac{2652.6\ \text{N}\cdot\text{m}}{0.060\ \text{m}} = 44\,210\ \text{N}$$
> $$W_N = \frac{W_T}{\cos\phi} = \frac{44\,210\ \text{N}}{\cos 22.5^\circ} = 47\,852\ \text{N}$$
> $$b = \frac{W_N}{175\ \text{N/mm}} = \frac{47\,852\ \text{N}}{175\ \text{N/mm}} = 273.4\ \text{mm}$$
>
> **4. Radial bearing load.**
> $$W_R = W_N\sin\phi = 47\,852\ \text{N} \times \sin 22.5^\circ = 18\,312\ \text{N} = 18.31\ \text{kN}$$
>
> > [!success] Answer
> > $m = 8\ \text{mm}$; $T_P = 15$, $T_G = 150$; $b \approx 273.4\ \text{mm}$; radial bearing load $W_R \approx 18.3\ \text{kN}$.

## 7. Gear geometry formulas

Most quick-calculation board questions combine pitch-circle geometry with the tooth force triangle at the pitch point. When two teeth press together along the line of action with total normal force $W_N$, only the tangential component $W_T = W_N\cos\phi$ creates useful shaft torque; the radial component $W_R = W_T\tan\phi$ tries to push the two shafts apart and must be carried by the shaft bearings.

![[15.12-14-gear-geometry-forces.webp|560]]
*Meshing pitch, base and addendum circles with centre distance L, and the tooth force triangle at pitch point P (Khurmi Ch. 28, pp. 1025-1031).*

> [!info] Geometry and force relations (full depth, module $m$)
> - **Pitch diameter:** $D = mT$ (SI) or $D = N_g / P_d$ (English, in).
> - **Centre distance (external):** $L = \dfrac{D_P + D_G}{2} = \dfrac{m(T_P + T_G)}{2}$. **Internal gear:** $L = \dfrac{D_G - D_P}{2} = \dfrac{m(T_G - T_P)}{2}$ *(Llovido, p. 60)*.
> - **Outside (addendum) diameter:** $D_o = D + 2a = m(T + 2)$. **Root diameter:** $D_r = D - 2d = m(T - 2.5)$.
> - **Tooth thickness:** $t = \pi m/2$ (equals tooth space at zero backlash).
> - **Base circle radius:** $r_b = (D/2)\cos\phi$.
> - **Pitch-line velocity:** $v = \dfrac{\pi D N}{60} = \dfrac{\pi m T N}{60}$ ($D, m$ in m; $v$ in m/s), or $v_m = \dfrac{\pi D N}{12}$ ($D$ in inches; $v_m$ in fpm) *(Llovido, p. 57)*.
> - **Tooth forces:** tangential $W_T = \dfrac{P}{v} = \dfrac{2T}{D}$ (or $F_t = \dfrac{33\,000\,\text{hp}}{v_m}$ in lb), normal $W_N = \dfrac{W_T}{\cos\phi}$, radial (separating) $W_R = W_T\tan\phi = W_N\sin\phi$.

> [!tip] Quick fact
> Raising the pressure angle from $14\tfrac{1}{2}^\circ$ to $20^\circ$ increases the separating force $W_R = W_T\tan\phi$ by roughly $41\%$ ($\tan 20^\circ = 0.364$ against $\tan 14.5^\circ = 0.259$), so bearings carry higher radial load in exchange for stronger teeth.

> [!example] Worked Example 2. Geometry of a 2.5 module pair (supplementary)
> Two $20^\circ$ full-depth spur gears of module $2.5\ \text{mm}$ sit on parallel shafts $90\ \text{mm}$ apart at a velocity ratio of $3:1$. The pinion runs at $600\ \text{r.p.m.}$ and transmits $25\ \text{kW}$. Find the tooth counts, pinion outside diameter, dedendum, tooth thickness, pinion base radius and tangential load.
>
> **Basis.** External standard $20^\circ$ full-depth pair ($a = m$, $d = 1.25m$), zero backlash.
>
> **1. Tooth counts and pitch diameters.**
> $$T_P + T_G = \frac{2L}{m} = \frac{2(90\ \text{mm})}{2.5\ \text{mm}} = 72$$
> With $T_G = 3T_P$:
> $$4T_P = 72 \implies T_P = 18\ \text{teeth}, \qquad T_G = 54\ \text{teeth}$$
> $$D_P = mT_P = 2.5 \times 18 = 45\ \text{mm}, \qquad D_G = mT_G = 2.5 \times 54 = 135\ \text{mm}$$
>
> **2. Tooth dimensions and base radius.**
> $$D_{oP} = m(T_P + 2) = 2.5(18 + 2) = 50\ \text{mm}$$
> $$d = 1.25m = 1.25(2.5\ \text{mm}) = 3.125\ \text{mm}$$
> $$t = \frac{\pi m}{2} = \frac{\pi(2.5\ \text{mm})}{2} = 3.927\ \text{mm}$$
> $$r_{bP} = \frac{D_P}{2}\cos\phi = 22.5\ \text{mm} \times \cos 20^\circ = 21.14\ \text{mm}$$
>
> **3. Pitch-line velocity and tangential load.**
> $$v = \frac{\pi D_P N_P}{60} = \frac{\pi(0.045\ \text{m})(600\ \text{r.p.m.})}{60} = 1.414\ \text{m/s}$$
> $$W_T = \frac{P}{v} = \frac{25\,000\ \text{W}}{1.414\ \text{m/s}} = 17\,684\ \text{N}$$
>
> > [!success] Answer
> > $T_P = 18$, $T_G = 54$; $D_{oP} = 50\ \text{mm}$; dedendum $3.125\ \text{mm}$; tooth thickness $3.927\ \text{mm}$; $r_{bP} = 21.14\ \text{mm}$; $W_T \approx 17.7\ \text{kN}$.

## 8. Gear materials

A gear tooth must survive two opposite physical demands at the same time: its **surface** must be hard enough to resist millions of Hertzian contact cycles without pitting, while its **core and root** must stay tough enough to absorb shock bending without snapping off. Engineers select gear materials by matching those demands to the load, speed and cost of the drive.

**Cast iron** is widely used for moderate loads because graphite flakes improve wear resistance, damp vibration and make complex spoked wheels easy to cast and machine; cut cast iron gears suit drives where quiet high-speed running is not required. **Steel** (plain carbon or alloy steel, typically heat treated or case hardened to combine a hard wear-resistant case with a tough core) handles high-power, compact drives. **Phosphor bronze** pairs cleanly with hardened steel worms and pinions because dissimilar metals lower friction and wear. **Non-metallic** gears (rawhide, compressed fabric, Bakelite, nylon and synthetic resins) run with low noise at high speed as pinions mating with metallic gears *(Khurmi Ch. 28, pp. 1034-1035)*.

![[15.12-15-gear-material-strengths.webp|540]]
*Allowable static bending stress across common spur gear materials from non-metallics to heat-treated alloy steel (Khurmi Ch. 28, Table 28.4, p. 1039).*

> [!info] Allowable static stress $\sigma_o$ (Table 28.4)
> | Material | $\sigma_o$ (MPa) |
> |---|---|
> | Cast iron, ordinary / medium / highest grade | 56 / 70 / 105 |
> | Cast steel, untreated / heat treated | 140 / 196 |
> | Forged carbon steel, case hardened | 126 |
> | Forged carbon steel, untreated | 140 to 210 |
> | Forged carbon steel, heat treated | 210 to 245 |
> | Alloy steel, case hardened | 350 |
> | Alloy steel, heat treated | 455 to 472 |
> | Phosphor bronze | 84 |
> | Rawhide, fabroil | 42 |
> | Bakelite, micarta, celoron | 56 |
>
> *(Khurmi Ch. 28, p. 1039)*

> [!tip] Quick fact
> For steels, the allowable static bending stress is approximated by $\sigma_o \approx \sigma_u / 3$ (one-third of ultimate tensile strength). Khurmi Table 28.3 (p. 1035) lists reference tensile strengths and Brinell hardnesses: grade 25 cast iron $\sigma_u = 250\ \text{MPa}$, normalized $0.4\%$ carbon steel $\sigma_u = 580\ \text{MPa}$, and sand-cast phosphor bronze $\sigma_u = 160\ \text{MPa}$.

A complete gear design starts from transmitted power, pinion speed, driven speed (or gear ratio) and centre distance. The teeth must resist static and dynamic bending breakage, resist surface wear over the design life, use material and space economically, and run with stiff shafts and reliable lubrication *(Khurmi Ch. 28, p. 1036)*.

## 9. Beam strength of gear teeth: the Lewis equation

Watch a single tooth enter mesh and push its partner: the mating tooth pushes near the tip with a force $W_T$, trying to bend the tooth backward and snap it off across its root, exactly like a tiny cantilever beam protruding from the rim. Wilfred Lewis (1892) turned that physical picture into the foundational gear-sizing equation by assuming the **entire tangential load $W_T$ acts on one tooth at its tip** (the worst-case moment arm $h$) while neglecting the small compressive stress from the radial component $W_R$ *(Khurmi Ch. 28, p. 1037)*.

![[15.12-10-lewis-tooth.webp|400]]
*Cantilever beam model of a gear tooth with the inscribed parabola of uniform strength tangent at critical section BC (Khurmi Ch. 28, Fig. 28.12, p. 1037).*

A cantilever beam of uniform bending strength has a parabolic profile with its vertex at the load point $A$. Inscribed inside the gear tooth, that parabola touches the tooth flanks at $B$ and $C$; everywhere else the real tooth is thicker than the parabola, so **section $BC$ is the weakest (critical) section**. With bending moment $M = W_T h$, half-thickness $c = t/2$ and area moment of inertia $I = bt^3/12$:

$$\sigma_w = \frac{M\,c}{I} = \frac{6W_T h}{b t^2} \quad\Rightarrow\quad W_T = \sigma_w\, b\,\frac{t^2}{6h}$$

Because gear teeth of the same system are geometrically similar, thickness $t = x\,p_c$ and height $h = k\,p_c$ scale directly with circular pitch $p_c$. Substituting $t$ and $h$ and defining the dimensionless **Lewis form factor** $y = x^2/(6k)$ yields the Lewis equation.

> [!info] Lewis equation
> $$W_T = \sigma_w\, b\, p_c\, y = \sigma_w\, b\,\pi m\, y$$
>
> Here $W_T$ is the permissible tangential tooth load (**beam strength**, N), $\sigma_w$ is the allowable working bending stress (MPa), $b$ is face width (mm), $m$ is module (mm), and $y$ is the **Lewis form factor**. Because $t$, $h$ and $p_c$ scale together, $y$ is **independent of gear size** and depends only on the **number of teeth $T$ and the tooth system** *(Khurmi Ch. 28, pp. 1037-1038)*.

> [!info] Lewis form factor $y$
> - $14\tfrac{1}{2}^\circ$ composite or full depth: $y = 0.124 - \dfrac{0.684}{T}$
> - $20^\circ$ full depth: $y = 0.154 - \dfrac{0.912}{T}$
> - $20^\circ$ stub: $y = 0.175 - \dfrac{0.841}{T}$
>
> *(Khurmi Ch. 28, p. 1038)*[^yform]

> [!warning] Convention split: Khurmi $y$ against Faires / Llovido $Y$
> Khurmi writes the Lewis equation with circular pitch $p_c = \pi m$ and form factor $y$: $W_T = \sigma_w b \pi m y$. US textbooks and Philippine board reviewers (Faires, Shigley, Llovido) write it with diametral pitch $P_d$ and **$Y = \pi y$**:
>
> $$F_s = \frac{\sigma\, b\, Y}{K_f P_d}$$
>
> Check whether a given table lists $y \approx 0.08\text{--}0.15$ (multiply by $\pi m$) or $Y \approx 0.25\text{--}0.48$ (already includes $\pi$; divide by $P_d$ or multiply by $m$) *(Llovido, p. 59)*.

### Working stress and the velocity factor

Real gears never have zero spacing error. As pitch-line velocity $v$ rises, tiny pitch errors slam mating teeth together harder and raise the dynamic peak stress. The **Barth formula** accounts for this during preliminary sizing by scaling down the static allowable stress: $\sigma_w = \sigma_o C_v$ *(Khurmi Ch. 28, p. 1039)*.

> [!info] Barth velocity factor $C_v$ ($v$ in m/s)
> | Gear quality | $C_v$ | Velocity range |
> |---|---|---|
> | Ordinary cut | $3/(3+v)$ | up to $12.5\ \text{m/s}$ |
> | Carefully cut | $4.5/(4.5+v)$ | up to $12.5\ \text{m/s}$ |
> | Very accurately cut and ground metallic | $6/(6+v)$ | up to $20\ \text{m/s}$ |
> | Precision, high accuracy | $0.75/(0.75+\sqrt{v})$ | up to $20\ \text{m/s}$ |
> | Non-metallic | $\dfrac{0.75}{1+v} + 0.25$ | general |
>
> *(Khurmi Ch. 28, p. 1039)*

### Weaker wheel selection

In a meshing pair, both wheels share the same tangential load $W_T$, face width $b$, module $m$ and velocity factor $C_v$. Only the **strength factor** $\sigma_o y$ differs between pinion and gear. Always design on the wheel with the **smaller $\sigma_o y$**. When both wheels are made of the same material, the pinion has fewer teeth, a smaller form factor $y_P < y_G$, and therefore always governs. When a strong steel pinion drives a weaker cast iron gear, compute both $\sigma_{oP} y_P$ and $\sigma_{oG} y_G$: the gear often governs *(Khurmi Ch. 28, pp. 1045-1046)*.

> [!tip] Quick fact
> Standard face width is **$9.5m$ to $12.5m$** ($3$ to $4$ circular pitches) for cut teeth and **$6.5m$ to $9.5m$** ($2$ to $3\,p_c$) for cast teeth; in English units, $2.5 p_c < b < 4 p_c$ or $8/P_d < b < 12.5/P_d$ *(Khurmi Ch. 28, p. 1038; Llovido, p. 59)*. Wider faces risk uneven load distribution across the tooth due to shaft deflection. On board theory questions, the Lewis equation gives **bending stress** at the tooth root.

> [!example] Worked Example 3. Power from the Lewis equation (Khurmi Example 28.2)
> A bronze pinion rotating at $600\ \text{r.p.m.}$ drives a cast iron gear at a transmission ratio of $4:1$. Allowable static stresses are $84\ \text{MPa}$ for bronze and $105\ \text{MPa}$ for cast iron. The pinion has $16$ standard $20^\circ$ full-depth teeth of module $8\ \text{mm}$, and the face width of both gears is $90\ \text{mm}$. Find the power that can be transmitted from the standpoint of strength. *(Khurmi Ch. 28, pp. 1047-1048)*
>
> **Basis.** Ordinary cut teeth, $C_v = 3/(3+v)$, $y = 0.154 - 0.912/T$.
>
> **1. Pitch-line velocity and velocity factor.**
> $$D_P = mT_P = 8\ \text{mm} \times 16 = 128\ \text{mm} = 0.128\ \text{m}$$
> $$v = \frac{\pi D_P N_P}{60} = \frac{\pi(0.128\ \text{m})(600\ \text{r.p.m.})}{60} = 4.021\ \text{m/s}$$
> $$C_v = \frac{3}{3 + v} = \frac{3}{3 + 4.021} = 0.4273$$
>
> **2. Identify the weaker wheel.** With $T_G = 4 \times 16 = 64$:
> $$y_P = 0.154 - \frac{0.912}{16} = 0.0970, \qquad \sigma_{oP} y_P = 84 \times 0.0970 = 8.15\ \text{MPa}$$
> $$y_G = 0.154 - \frac{0.912}{64} = 0.1397, \qquad \sigma_{oG} y_G = 105 \times 0.1397 = 14.67\ \text{MPa}$$
> Because $8.15 < 14.67$, the **pinion** is weaker and governs.
>
> **3. Beam strength and transmissible power.**
> $$W_T = \sigma_{oP} C_v\, b\, \pi m\, y_P = (84\ \text{N/mm}^2)(0.4273)(90\ \text{mm})(\pi \times 8\ \text{mm})(0.0970) = 7875\ \text{N}$$
> $$P = W_T v = 7875\ \text{N} \times 4.021\ \text{m/s} = 31\,665\ \text{W} \approx 31.7\ \text{kW}$$
>
> > [!success] Answer
> > About **$31.6\text{ to }31.7\ \text{kW}$** (Khurmi rounds intermediate values to get $31.64\ \text{kW}$; the pinion governs).

> [!example] Worked Example 4. Module from strength with velocity factor (Khurmi Example 28.3)
> A straight spur gear pair transmits $20\ \text{kW}$ with the pinion turning at $300\ \text{r.p.m.}$ and a velocity ratio of $3:1$. Allowable static stresses are $120\ \text{MPa}$ for the pinion and $100\ \text{MPa}$ for the gear. The pinion has $15$ teeth and the face width is $14m$. Determine the module, face width and pitch diameters from strength including dynamic effects, using $y = 0.154 - 0.912/T$ and $C_v = 3/(3+v)$. *(Khurmi Ch. 28, pp. 1048-1050)*
>
> **Basis.** Steady load for $8\text{ to }10\ \text{h/day}$ ($C_S = 1$), module $m$ in mm.
>
> **1. Identify the weaker wheel.** With $T_G = 3 \times 15 = 45$:
> $$y_P = 0.154 - \frac{0.912}{15} = 0.0932, \qquad \sigma_{oP} y_P = 120 \times 0.0932 = 11.18\ \text{MPa}$$
> $$y_G = 0.154 - \frac{0.912}{45} = 0.1337, \qquad \sigma_{oG} y_G = 100 \times 0.1337 = 13.37\ \text{MPa}$$
> The **pinion** is weaker and governs.
>
> **2. Express velocity and tangential load in terms of $m$ (mm).**
> $$v = \frac{\pi m T_P N_P}{60 \times 1000} = \frac{\pi m(15)(300)}{60\,000} = 0.2356\,m\ \text{m/s}$$
> $$W_T = \frac{C_S P}{v} = \frac{1 \times 20\,000\ \text{W}}{0.2356\,m\ \text{m/s}} = \frac{84\,883}{m}\ \text{N}$$
> $$C_v = \frac{3}{3 + 0.2356\,m}$$
>
> **3. Solve the Lewis equation for $m$.**
> $$\frac{84\,883}{m} = 120\left(\frac{3}{3 + 0.2356\,m}\right)(14m)(\pi m)(0.0932)$$
> $$3 + 0.2356\,m = 0.0174\,m^3 \implies m = 6.37\ \text{mm}$$
> Rounding up to the next preferred standard module gives **$m = 8\ \text{mm}$**.
>
> **4. Final dimensions.**
> $$b = 14m = 14 \times 8 = 112\ \text{mm}$$
> $$D_P = mT_P = 8 \times 15 = 120\ \text{mm}, \qquad D_G = mT_G = 8 \times 45 = 360\ \text{mm}$$
>
> > [!success] Answer
> > $m = 8\ \text{mm}$; $b = 112\ \text{mm}$; $D_P = 120\ \text{mm}$; $D_G = 360\ \text{mm}$.

## 10. Dynamic and wear tooth loads

Sizing a gear by the Lewis equation with Barth's $C_v$ gives a starting module, but it treats speed effects with a single empirical fraction and ignores surface contact fatigue completely. After picking a standard module, a designer runs three verification checks built on [[Variable Stresses and Fatigue]]: how big the real impact spike is (**Buckingham dynamic load** $W_D$), whether the tooth root survives repeated bending (**static endurance load** $W_S$), and whether the tooth surface resists Hertzian pitting (**wear load** $W_w$).

![[15.12-16-buckingham-dynamic-wear.webp|560]]
*Barth velocity factor curves across speed classes and the Buckingham dynamic, static and wear load safety hierarchy from Example 28.4 (Khurmi Ch. 28, pp. 1039-1052).*

### Dynamic tooth load (Buckingham)

Dynamic tooth loads come from **spacing errors, involute profile deviations and elastic deflection of teeth under load**. Earle Buckingham modelled the colliding teeth as elastic masses and added an **incremental dynamic load** $W_I$ to the steady transmitted load *(Khurmi Ch. 28, p. 1040)*.

> [!info] Buckingham dynamic load equation
> $$W_D = W_T + W_I = W_T + \frac{21v\,(bC + W_T)}{21v + \sqrt{bC + W_T}}$$
>
> Here $W_D$ is the total dynamic load (N), $W_T = P/v$ is the steady tangential load (N) **without the service factor $C_S$**, $v$ is pitch-line velocity (m/s), $b$ is face width (mm), and $C$ is the **deformation (dynamic) factor** (N/mm) *(Khurmi Ch. 28, p. 1040)*.

The deformation factor $C$ combines tooth elasticity, tooth form and effective profile error $e$ (mm) *(Khurmi Ch. 28, pp. 1040-1041)*:

$$C = \frac{K\,e}{\dfrac{1}{E_P} + \dfrac{1}{E_G}}$$

with $K = 0.107$ ($14\tfrac{1}{2}^\circ$ full depth), $0.111$ ($20^\circ$ full depth), or $0.115$ ($20^\circ$ stub). Khurmi Table 28.5 tabulates $C$ directly: for steel on steel ($20^\circ$ full depth, $e = 0.04\ \text{mm}$), $C = 456\ \text{N/mm}$; for cast iron on cast iron in the same system, $C = 228\ \text{N/mm}$. Permissible error $e$ tightens as speed rises: for well-cut commercial gears, $e = 0.0925\ \text{mm}$ at $1.25\ \text{m/s}$, $0.0600\ \text{mm}$ at $5\ \text{m/s}$, $0.0375\ \text{mm}$ at $10\ \text{m/s}$, and $0.0125\ \text{mm}$ at $25\ \text{m/s}$ and above (Table 28.6, p. 1041). Against module up to $m = 4\ \text{mm}$, Table 28.7 gives $e = 0.051\ \text{mm}$ (first-class commercial), $0.025\ \text{mm}$ (carefully cut), and $0.0125\ \text{mm}$ (precision).

> [!tip] Quick fact
> **English-unit PRC board dynamic load rules** *(Llovido, pp. 59-60)*:
> - For drives **under 20 hp**, velocity-only Barth forms are often used ($v_m$ in fpm): commercially cut ($v_m \le 2000\ \text{fpm}$) $F_d = \dfrac{600 + v_m}{600}F_t$; carefully cut ($1000 < v_m < 4000\ \text{fpm}$) $F_d = \dfrac{1200 + v_m}{1200}F_t$; precision cut ($v_m > 4000\ \text{fpm}$) $F_d = \dfrac{78 + \sqrt{v_m}}{78}F_t$.
> - For drives **over 20 hp**, Buckingham's US-unit formula applies ($b$ in in, $C$ in lb/in, $F_t$ in lb):
>   $$F_d = F_t + \frac{0.05\,v_m(bC + F_t)}{0.05\,v_m + \sqrt{bC + F_t}}$$

### Static (endurance) tooth load

Because each gear tooth sees a repeated bending pulse once per revolution, breakage resistance under dynamic load is governed by the material's **flexural endurance limit** $\sigma_e$ (from [[Variable Stresses and Fatigue]]) rather than static working stress $\sigma_w$ *(Khurmi Ch. 28, p. 1042)*:

$$W_S = \sigma_e\, b\, \pi m\, y$$

> [!info] Safety rule against bending breakage
> To avoid fatigue fracture at the root fillet, $W_S$ must exceed $W_D$ by a load-dependent margin:
> - **Steady loads:** $W_S \ge 1.25\,W_D$
> - **Pulsating loads:** $W_S \ge 1.35\,W_D$
> - **Shock loads:** $W_S \ge 1.5\,W_D$
>
> Reference flexural endurance limits (Khurmi Table 28.8, p. 1042): grey cast iron ($160\ \text{BHN}$) $84\ \text{MPa}$; semi-steel ($200\ \text{BHN}$) $126\ \text{MPa}$; phosphor bronze ($100\ \text{BHN}$) $168\ \text{MPa}$; steel at $150 / 200 / 240 / 300 / 400+\ \text{BHN}$ gives $252 / 350 / 420 / 525 / 700\ \text{MPa}$. For steel, $\sigma_e = 1.75\,\text{BHN}$ (MPa).

### Wear tooth load

Even when a tooth is thick enough not to snap off at the root, concentrated Hertzian contact pressure along the narrow line of contact can flake metal out of the pitch line (pitting). Buckingham adapted Hertz contact stress for two curved cylinders into a limiting **wear load** $W_w$ *(Khurmi Ch. 28, pp. 1042-1044)*.

> [!info] Buckingham wear load equation
> $$W_w = D_P\, b\, Q\, K$$
>
> - **Ratio factor** $Q = \dfrac{2\,V.R.}{V.R. + 1}$ for **external gears** and $Q = \dfrac{2\,V.R.}{V.R. - 1}$ for **internal gears**, where $V.R. = T_G/T_P = D_G/D_P$.
> - **Load-stress (material combination) factor** (N/mm²):
>   $$K = \frac{\sigma_{es}^2 \sin\phi}{1.4}\left(\frac{1}{E_P} + \frac{1}{E_G}\right)$$
> - **Surface endurance limit** $\sigma_{es}$ (Khurmi Table 28.9, p. 1043): grey cast iron, semi-steel and phosphor bronze $630\ \text{MPa}$; steel at $150 / 200 / 300 / 400\ \text{BHN}$ gives $350 / 490 / 770 / 1050\ \text{MPa}$. For steel, $\sigma_{es} = 2.8\,\text{BHN} - 70$ (MPa).
>
> To prevent premature pitting in continuous service, **$W_w \ge W_D$** *(Khurmi Ch. 28, p. 1044; Llovido, p. 60)*.

> [!example] Worked Example 5. Design with dynamic, static and wear checks (Khurmi Example 28.4)
> A spur gear drive transmits a maximum power of $22.5\ \text{kW}$ at a velocity ratio of $1:2$, pinion speed $200\ \text{r.p.m.}$, centre distance approximately $600\ \text{mm}$, with $20^\circ$ stub involute teeth. Both gears are cast iron with allowable static stress $60\ \text{MPa}$ and face width $10m$. Find the module, face width and tooth counts, and check the dynamic, static and wear loads using $C = 80\ \text{N/mm}$ and $K = 1.4\ \text{N/mm}^2$. *(Khurmi Ch. 28, pp. 1050-1052)*
>
> **Basis.** Same material for both gears so pinion governs; ordinary cut $C_v = 3/(3+v)$; cast iron $\sigma_e = 84\ \text{MPa}$.
>
> **1. Pitch diameters.**
> $$L = \frac{D_P + D_G}{2} = \frac{D_P + 2D_P}{2} = 1.5D_P = 600\ \text{mm} \implies D_P = 400\ \text{mm}, \quad D_G = 800\ \text{mm}$$
>
> **2. Pitch-line velocity, $C_v$ and tangential load.**
> $$v = \frac{\pi D_P N_P}{60} = \frac{\pi(0.400\ \text{m})(200\ \text{r.p.m.})}{60} = 4.189\ \text{m/s}$$
> $$C_v = \frac{3}{3 + 4.189} = 0.4173$$
> $$W_T = \frac{P}{v} = \frac{22\,500\ \text{W}}{4.189\ \text{m/s}} = 5372\ \text{N}$$
> (Khurmi rounds $v$ to $4.2\ \text{m/s}$ and obtains $W_T = 5357\ \text{N}$.)
>
> **3. Module from Lewis equation.** With $T_P = 400/m$, $y_P = 0.175 - 0.841/T_P = 0.175 - 0.002103\,m$:
> $$5372 = (60 \times 0.4173)(10m)(\pi m)(0.175 - 0.002103\,m) = 137.7\,m^2 - 1.654\,m^3$$
> Solving gives $m = 6.51\ \text{mm}$; round up to standard module **$m = 8\ \text{mm}$**.[^ex284] Then $b = 10m = 80\ \text{mm}$, $T_P = 400/8 = 50$ teeth, and $T_G = 800/8 = 100$ teeth.
>
> **4. Dynamic load check.**
> $$W_D = 5372 + \frac{21(4.189)(80 \times 80 + 5372)}{21(4.189) + \sqrt{80 \times 80 + 5372}} = 5372 + \frac{1.036 \times 10^6}{196.5} = 10\,642\ \text{N}$$
> (Using $v = 4.2$ and $W_T = 5357$ gives $10\,630\ \text{N}$.)
>
> **5. Static endurance load check.** With $y_P = 0.175 - 0.841/50 = 0.1582$:
> $$W_S = \sigma_e b \pi m y_P = 84 \times 80 \times \pi \times 8 \times 0.1582 = 26\,715\ \text{N}$$
> Because $W_S = 26.7\ \text{kN} \ge 1.25\,W_D = 13.3\ \text{kN}$, the tooth is safe in bending.
>
> **6. Wear load check.**
> $$Q = \frac{2(V.R.)}{V.R. + 1} = \frac{2(2)}{2 + 1} = 1.333$$
> $$W_w = D_P b Q K = (400\ \text{mm})(80\ \text{mm})(1.333)(1.4\ \text{N/mm}^2) = 59\,733\ \text{N}$$
> Because $W_w = 59.7\ \text{kN} > W_D = 10.6\ \text{kN}$, the design is safe against wear.
>
> > [!success] Answer
> > $m = 8\ \text{mm}$; $b = 80\ \text{mm}$; $T_P = 50$, $T_G = 100$; $W_D \approx 10.6\ \text{kN}$, $W_S \approx 26.7\ \text{kN}$, $W_w \approx 59.7\ \text{kN}$ (safe in both bending and wear).

> [!example] Worked Example 6. Gear weaker than pinion with wear check (Khurmi Example 28.5)
> Straight $20^\circ$ full-depth spur gears transmit $12\ \text{kW}$ at $300\ \text{r.p.m.}$ of the pinion with a $3:1$ ratio. Allowable static stress is $60\ \text{MPa}$ for the cast iron gear and $105\ \text{MPa}$ for the steel pinion. Take $T_P = 16$, $b = 14m$, $C_v = 4.5/(4.5 + v)$, and $y = 0.154 - 0.912/T$. Find $m$, $b$ and the pitch diameters, and check wear with $\sigma_{es} = 600\ \text{MPa}$, $E_P = 200\ \text{kN/mm}^2$, and $E_G = 100\ \text{kN/mm}^2$. *(Khurmi Ch. 28, pp. 1052-1054)*
>
> **Basis.** $C_S = 1$, carefully cut $C_v = 4.5/(4.5 + v)$.
>
> **1. Identify the weaker wheel.** With $T_G = 3 \times 16 = 48$:
> $$y_P = 0.154 - \frac{0.912}{16} = 0.0970, \qquad \sigma_{oP} y_P = 105 \times 0.0970 = 10.19\ \text{MPa}$$
> $$y_G = 0.154 - \frac{0.912}{48} = 0.1350, \qquad \sigma_{oG} y_G = 60 \times 0.1350 = 8.10\ \text{MPa}$$
> Even though the gear has more teeth, its cast iron material is weaker, so the **gear** governs.
>
> **2. Module from Lewis equation on the gear.**
> $$v = \frac{\pi m(16)(300)}{60\,000} = 0.2513\,m\ \text{m/s}, \qquad W_T = \frac{12\,000}{0.2513\,m} = \frac{47\,746}{m}\ \text{N}$$
> $$\frac{47\,746}{m} = 60\left(\frac{4.5}{4.5 + 0.2513\,m}\right)(14m)(\pi m)(0.1350)$$
> $$4.5 + 0.2513\,m = 0.03356\,m^3 \implies m = 5.60\ \text{mm} \implies \text{take } m = 6\ \text{mm}$$
>
> **3. Gear dimensions.**
> $$b = 14 \times 6 = 84\ \text{mm}, \qquad D_P = 6 \times 16 = 96\ \text{mm}, \qquad D_G = 6 \times 48 = 288\ \text{mm}$$
>
> **4. Wear load check.**
> $$Q = \frac{2(3)}{3 + 1} = 1.50$$
> $$K = \frac{(600)^2\sin 20^\circ}{1.4}\left(\frac{1}{200 \times 10^3} + \frac{1}{100 \times 10^3}\right) = 1.319\ \text{N/mm}^2$$
> $$W_w = D_P b Q K = 96 \times 84 \times 1.50 \times 1.319 = 15\,957\ \text{N}$$
> (Khurmi rounds $K = 1.32$ and gets $15\,967\ \text{N}$.) Against $W_T = 47\,746 / 6 = 7958\ \text{N}$, $W_w$ is roughly double $W_T$.
>
> > [!success] Answer
> > $m = 6\ \text{mm}$; $b = 84\ \text{mm}$; $D_P = 96\ \text{mm}$; $D_G = 288\ \text{mm}$; $W_w \approx 15.96\ \text{kN}$ against $W_T \approx 7.96\ \text{kN}$ (satisfactory in wear).

## 11. Causes of gear tooth failure

When a gearbox comes off a machine for teardown, the damage pattern on the teeth tells an engineer which physical limit was crossed. A snapped tooth root points to excessive bending load, tiny craters clustered along the pitch line signal Hertzian surface fatigue, and torn streaks near the tip reveal oil-film breakdown.

![[15.12-17-gear-tooth-failure-modes.webp|560]]
*Five spur gear tooth failure zones mapped onto the tooth profile with their design remedies (Khurmi Ch. 28, Section 28.22, p. 1044).*

> [!info] Failure modes and design remedies
> 1. **Bending failure:** each tooth is a cantilever; a crack initiates at the tension root fillet and snaps the tooth off when repeated dynamic load exceeds beam strength. **Remedy:** increase **module $m$ and face width $b$** (or material strength) until beam strength $W_S$ clears $W_D$ with the required margin.
> 2. **Pitting:** **surface fatigue** caused by repeated Hertzian contact stress exceeding the surface endurance limit $\sigma_{es}$; tiny subsurface cracks flake out into pits near the pitch line. **Remedy:** keep dynamic load below **wear strength** ($W_w \ge W_D$) by raising tooth hardness (BHN) or face width.
> 3. **Scoring:** excessive frictional heating at high sliding speed and contact pressure breaks down the oil film and causes microscopic welding and tearing (stick-slip) between mating flanks. **Remedy:** limit pitch-line speed and contact pressure, improve surface finish and maintain adequate cooled lubricant flow.
> 4. **Abrasive wear:** hard foreign particles (dirt, rust, machining burrs) suspended in the oil scratch and grind away the involute profile. **Remedy:** **filter the lubricant** properly or raise oil viscosity to thicken the separating film.
> 5. **Corrosive wear:** chemical attack on tooth surfaces by moisture or aggressive oil additives. **Remedy:** select lubricants with proper **anti-corrosive additives** and seal the gearbox housing.
>
> *(Khurmi Ch. 28, p. 1044)*

> [!tip] Quick fact
> Pitting is a **fatigue** failure (driven by cyclic Hertzian stress, fixed by raising BHN so $W_w \ge W_D$), whereas scoring is a **thermal lubrication** failure (oil-film breakdown that causes metal-to-metal welding).

## 12. Design procedure for spur gears

Designing a spur gear pair from scratch is an iterative loop rather than a single plug-and-chug step: you size the module from beam strength first, round up to a standard cutter size, and then check whether the chosen gear survives dynamic impact and surface wear.

![[15.12-18-spur-gear-design-flowchart.webp|580]]
*Five-step spur gear design and verification sequence with feedback loop when static or wear checks fail (Khurmi Ch. 28, Section 28.23, pp. 1044-1046).*

> [!info] The five-step design sequence
> 1. **Design tangential load:** compute $W_T = \dfrac{P}{v}\,C_S$ using pitch-line velocity $v = \pi DN/60$ ($D$ in m) and service factor $C_S$ from Table 28.10.
> 2. **Lewis beam sizing:** apply $W_T = (\sigma_o C_v)\,b\,\pi m\,y$ to the **weaker wheel** (smaller $\sigma_o y$). Take $b = 9.5m$ to $12.5m$ for cut teeth, solve for $m$, and round up to a standard module.
> 3. **Buckingham dynamic load:** compute $W_D$ using steady transmitted load $W_T = P/v$ **without $C_S$**.
> 4. **Static endurance check:** compute $W_S = \sigma_e b \pi m y$ and verify $W_S \ge 1.25\,W_D$ (steady), $1.35\,W_D$ (pulsating), or $1.5\,W_D$ (shock).
> 5. **Wear load check:** compute $W_w = D_P b Q K$ and verify $W_w \ge W_D$ (continuous service). If either Step 4 or Step 5 fails, raise $m$, $b$, or surface hardness (BHN) and re-check.
>
> *(Khurmi Ch. 28, pp. 1044-1046)*

> [!info] Service factor $C_S$ (Table 28.10), enclosed well-lubricated gears
> | Type of load | Intermittent or 3 h/day | 8 to 10 h/day | Continuous 24 h/day |
> |---|---|---|---|
> | Steady | 0.80 | 1.00 | 1.25 |
> | Light shock | 1.00 | 1.25 | 1.54 |
> | Medium shock | 1.25 | 1.54 | 1.80 |
> | Heavy shock | 1.54 | 1.80 | 2.00 |
>
> For **non-enclosed or grease-lubricated** gears, **divide** these table values by **$0.65$** *(Khurmi Ch. 28, p. 1045)*.

> [!tip] Quick fact
> When a problem specifies a **starting torque** higher than normal running torque (for example, $25\%$ higher on a reciprocating compressor), use the **maximum (starting) torque** to compute the design tangential load $W_T$ before entering the Lewis equation *(Khurmi Ch. 28, pp. 1054, 1059)*.

> [!example] Worked Example 7. Starting torque and module by trial (Khurmi Example 28.6)
> A motor running at $900\ \text{r.p.m.}$ drives a reciprocating compressor at $200\ \text{r.p.m.}$ through spur gears on shafts $500\ \text{mm}$ apart. The normal torque on the compressor shaft is $5000\ \text{N}\cdot\text{m}$ and starting torque is $25\%$ higher. Using $20^\circ$ stub teeth, $C_v = 3/(3+v)$, and a forged steel pinion driving a cast steel gear ($\sigma_{oG} = 140\ \text{MPa}$), find the module, face width, tooth counts and pitch diameters. *(Khurmi Ch. 28, pp. 1054-1056)*
>
> **Basis.** Cast steel gear governs because its static stress is lower than forged steel; take $b = 10m$; $y = 0.175 - 0.841/T$.
>
> **1. Maximum torque and pitch diameters.**
> $$T_{\max} = 1.25 \times 5000\ \text{N}\cdot\text{m} = 6250\ \text{N}\cdot\text{m}$$
> $$V.R. = \frac{N_P}{N_G} = \frac{900}{200} = 4.5$$
> With $D_P + D_G = 2L = 1000\ \text{mm}$ and $D_G = 4.5 D_P$:
> $$5.5 D_P = 1000\ \text{mm} \implies D_P = 181.8\ \text{mm} \approx 182\ \text{mm}, \qquad D_G = 818.2\ \text{mm} \approx 820\ \text{mm}$$
>
> **2. Pitch-line velocity and $C_v$.**
> $$v = \frac{\pi D_G N_G}{60} = \frac{\pi(0.8182\ \text{m})(200\ \text{r.p.m.})}{60} = 8.57\ \text{m/s}$$
> $$C_v = \frac{3}{3 + 8.57} = 0.259$$
>
> **3. Module from Lewis equation on the gear.**
> $$W_T = \frac{2T_{\max}}{D_G} = \frac{2 \times 6250 \times 10^3\ \text{N}\cdot\text{mm}}{818.2\ \text{mm}} = 15\,278\ \text{N}$$
> With $T_G = D_G/m$ and $y_G = 0.175 - 0.841m/818.2 = 0.175 - 0.001028\,m$:
> $$15\,278 = (140 \times 0.259)(10m)(\pi m)(0.175 - 0.001028\,m) = 199.4\,m^2 - 1.171\,m^3$$
> Solving gives $m = 8.99\ \text{mm}$; take standard module **$m = 10\ \text{mm}$** and face width **$b = 10m = 100\ \text{mm}$**.
>
> **4. Exact tooth counts and adjusted diameters.**
> $$T_P = \frac{182}{10} = 18.2 \implies 18\ \text{teeth}, \qquad T_G = 4.5 \times 18 = 81\ \text{teeth}$$
> $$D_P = 10 \times 18 = 180\ \text{mm}, \qquad D_G = 10 \times 81 = 810\ \text{mm}$$
>
> > [!success] Answer
> > $m = 10\ \text{mm}$; $b = 100\ \text{mm}$; $T_P = 18$, $T_G = 81$; $D_P = 180\ \text{mm}$, $D_G = 810\ \text{mm}$.

## 13. Gear body and shaft design

Once the tooth module and face width are settled, you still have to connect those teeth to the rotating shaft. A tiny pinion is often machined straight out of the steel shaft itself so a keyway does not cut through the tooth roots; a medium gear uses a solid disc or recessed **web** to save weight; a large gear (over $250\ \text{mm}$ diameter) uses cast or forged **arms** (spokes) joining a central **hub** to an outer **rim**. Each structural part carries the tooth load down into the shaft and bearings using the combined shaft loading method from [[Shaft Design]].

### Gear body construction

> [!info] Forms of spur gear blank
> - **Integral with shaft:** when the dedendum circle is only slightly larger than the shaft diameter, cutting a separate bore and keyway would weaken the root, so the pinion teeth are machined directly on the shaft.
> - **Solid blank:** used when pitch diameter $D_P \le 14.75m + 60\ \text{mm}$, with uniform thickness equal to face width $b$.
> - **Webbed gear:** small to medium gears up to **$250\ \text{mm}$** pitch diameter use a flat or recessed web joining hub and rim; web thickness is half the circular pitch, or **$1.6m$ to $1.9m$**.
> - **Armed (spoked) gear:** large gears above $250\ \text{mm}$ use arms between hub and rim to cut weight and casting shrinkage stresses.
>
> *(Khurmi Ch. 28, p. 1056)*

![[15.12-11-gear-construction.webp|520]]
*Solid, webbed and spoked spur gear blanks showing hub, keyway, arms and rim bead (Khurmi Ch. 28, Fig. 28.13 and 28.14, pp. 1056-1057).*

> [!info] Arms, hub and rim proportions (Table 28.11)
> | Pitch diameter | Number of arms $n$ |
> |---|---|
> | Up to $0.5\ \text{m}$ | 4 or 5 |
> | $0.5$ to $1.5\ \text{m}$ | 6 |
> | $1.5$ to $2.0\ \text{m}$ | 8 |
> | Above $2.0\ \text{m}$ | 10 |
>
> - **Arm cross-section:** commonly **elliptical** with major axis $a_1 = 2b_1$ (minor axis), tapering toward the rim at **$1/16$ per unit length** because bending moment drops linearly from hub to rim. Heavy gears use I, cross, or H-section arms.
> - **Hub diameter:** $1.8d$ for steel gears, **$2d$** for cast iron (thicker to compensate for lower tensile strength), and $1.65d$ for forged steel in light service ($d$ is shaft diameter). **Hub length:** $1.25d$ for light service and **not less than face width $b$** so the gear does not rock on the shaft.
> - **Rim thickness:** at least half the circular pitch (**$1.6m$ to $1.9m$**), or $t_R = m\sqrt{T/n}$ ($n$ = number of arms), stiffened by a central circumferential rib of thickness $t_R$.
>
> *(Khurmi Ch. 28, p. 1057)*

![[15.12-12-arm-sections.webp|480]]
*Cross-sections of heavy spur gear arms including I, cross and H profiles (Khurmi Ch. 28, Fig. 28.15, p. 1057).*

### Shaft sizing for a gear

![[15.12-13-gear-loads.webp|360]]
*Normal tooth load and gear weight combining to produce the resultant radial force on an overhung gear shaft (Khurmi Ch. 28, Fig. 28.16, p. 1058).*

> [!info] Gear shaft equations (linking [[Shaft Design]])
> 1. Normal tooth load: $W_N = W_T / \cos\phi$.
> 2. Gear self-weight: $W_G = 0.00118\,T_G\,b\,m^2$ (N, with $b$ and $m$ in mm).
> 3. Resultant transverse load: $W_R = \sqrt{W_N^2 + W_G^2 + 2W_N W_G \cos\phi}$ ($W_G$ is usually small compared with $W_N$ and may be neglected when unstated).
> 4. Overhung gear bending moment: $M = W_R x$ ($x$ = overhang distance to bearing centre).
> 5. Torque $T = W_T D / 2$ and equivalent twisting moment (Tresca maximum shear theory from [[Shaft Design]]):
>    $$T_e = \sqrt{M^2 + T^2} = \frac{\pi}{16}\,\tau\,d^3$$
>
> *(Khurmi Ch. 28, p. 1058)*

### Arm sizing

Each arm is a **cantilever beam fixed at the hub and loaded tangentially at the pitch circle**; the $n$ arms share the load equally. Because teeth carry their highest static torque at zero speed (when $C_v = 1$), arms are designed for the **stalling load** $W_S = W_T / C_v$. The bending moment at the hub end of each arm is $M = \dfrac{W_S}{n}\cdot\dfrac{D_G}{2}$, resisted by elliptical section modulus $Z = \dfrac{\pi}{32}a_1^2 b_1$ with $\sigma_b = M/Z$. With the standard $1/16$ taper, the major axis at the rim end is $a_2 = a_1 - D_G/32$ *(Khurmi Ch. 28, pp. 1058-1059)*.

> [!tip] Quick fact
> Notice that Khurmi uses $W_S$ in two places with different meanings: in Section 10 it denotes the **static (endurance) tooth load** $\sigma_e b \pi m y$, whereas in Section 13 (arm design) it denotes the **stalling load** $W_T / C_v$. Check the context before substituting.

> [!example] Worked Example 8. Complete spur drive: gears, shafts, arms and rim (Khurmi Example 28.7)
> A motor shaft running at $1500\ \text{r.p.m.}$ transmits $15\ \text{kW}$ to a low-speed shaft with a $3:1$ speed reduction. The teeth are $14\tfrac{1}{2}^\circ$ involute with $25$ teeth on the pinion. Both pinion and gear are steel with maximum allowable static stress $200\ \text{MPa}$, and safe shear stress for shafts and keys is $40\ \text{MPa}$. Starting torque is $25\%$ higher than running torque. Design the complete drive (overhang $x = 100\ \text{mm}$, arm allowable bending stress $\sigma_b = 42\ \text{MPa}$). *(Khurmi Ch. 28, pp. 1059-1062)*
>
> **Basis.** Same steel for both wheels so pinion governs; $C_S = 1$, $C_v = 3/(3+v)$, $y = 0.124 - 0.684/T$, trial module $m = 6\ \text{mm}$.
>
> **1. Gear tooth sizing.**
> $$P_1 = 1.25 \times 15\ \text{kW} = 18.75\ \text{kW}, \qquad T_G = 3 \times 25 = 75\ \text{teeth}$$
> Taking $m = 6\ \text{mm}$: $D_P = 6 \times 25 = 150\ \text{mm}$, $D_G = 6 \times 75 = 450\ \text{mm}$.
> $$v = \frac{\pi(0.150\ \text{m})(1500\ \text{r.p.m.})}{60} = 11.78\ \text{m/s} \approx 11.8\ \text{m/s}$$
> $$W_T = \frac{18\,750\ \text{W}}{11.78\ \text{m/s}} = 1592\ \text{N} \approx 1590\ \text{N}$$
> $$C_v = \frac{3}{3 + 11.78} = 0.203, \qquad y_P = 0.124 - \frac{0.684}{25} = 0.0966$$
> $$1592 = (200 \times 0.203)\,b\,\pi(6)(0.0966) = 73.9\,b \implies b = 21.5\ \text{mm}$$
> For compact space Khurmi takes $b = 6m = \mathbf{36\ \text{mm}}$. Table 28.1 proportions: addendum $6\ \text{mm}$, dedendum $7.5\ \text{mm}$, working depth $12\ \text{mm}$, total depth $13.5\ \text{mm}$, tooth thickness $9.42\ \text{mm}$, clearance $1.5\ \text{mm}$.
>
> **2. Pinion shaft, hub and web.**
> $$W_N = \frac{1592}{\cos 14.5^\circ} = 1644\ \text{N}, \qquad W_P = 0.00118(25)(36)(6^2) = 38.2\ \text{N}$$
> $$W_{RP} = \sqrt{1644^2 + 38.2^2 + 2(1644)(38.2)\cos 14.5^\circ} = 1681\ \text{N}$$
> $$M_P = 1681 \times 100 = 168\,100\ \text{N}\cdot\text{mm}, \qquad T_P = 1592 \times \frac{150}{2} = 119\,400\ \text{N}\cdot\text{mm}$$
> $$T_{eP} = \sqrt{168\,100^2 + 119\,400^2} = 206.2 \times 10^3\ \text{N}\cdot\text{mm}$$
> $$d_P = \left(\frac{16 \times 206.2 \times 10^3}{\pi \times 40}\right)^{1/3} = 29.7\ \text{mm} \implies \mathbf{30\ \text{mm}}$$
> Hub diameter $= 1.8 \times 30 = 54\ \text{mm}$; hub length $= 1.25 \times 30 = 37.5\ \text{mm}$ (Khurmi adopts $36\ \text{mm} = b$). Because $D_P = 150\ \text{mm} < 250\ \text{mm}$, the pinion uses a **web** of thickness $1.8m = 10.8\ \text{mm}$.
>
> **3. Gear shaft and hub.**
> $$W_G = 0.00118(75)(36)(6^2) = 114.7\ \text{N}, \qquad W_{RG} = 1756\ \text{N}$$
> $$M_G = 175\,600\ \text{N}\cdot\text{mm}, \qquad T_G = 1592 \times \frac{450}{2} = 358\,200\ \text{N}\cdot\text{mm}$$
> $$T_{eG} = \sqrt{175\,600^2 + 358\,200^2} = 398.9 \times 10^3\ \text{N}\cdot\text{mm}$$
> $$d_G = \left(\frac{16 \times 398.9 \times 10^3}{\pi \times 40}\right)^{1/3} = 37.0\ \text{mm} \implies \mathbf{40\ \text{mm}}$$
> Hub diameter $= 1.8 \times 40 = 72\ \text{mm}$; hub length $= 1.25 \times 40 = 50\ \text{mm}$ (exceeds $b = 36\ \text{mm}$).
>
> **4. Gear arms.** For $D_G = 450\ \text{mm}$, Table 28.11 gives **$n = 4$ arms**. Elliptical section with $a_1 = 2b_1$ has $Z = \dfrac{\pi}{32}a_1^2\dfrac{a_1}{2} = \dfrac{\pi}{64}a_1^3 \approx 0.0491\,a_1^3$.
> $$W_S = \frac{W_T}{C_v} = \frac{1592}{0.203} = 7842\ \text{N}$$
> $$M_{\text{arm}} = \frac{W_S}{n}\cdot\frac{D_G}{2} = \frac{7842}{4}\times\frac{450}{2} = 441\,100\ \text{N}\cdot\text{mm}$$
> $$a_1 = \left(\frac{441\,100}{0.0491 \times 42}\right)^{1/3} = 59.8\ \text{mm} \implies \mathbf{60\ \text{mm}}, \qquad b_1 = \mathbf{30\ \text{mm}}$$
> At the rim end: $a_2 = 60 - 450/32 = 45.9 \approx \mathbf{46\ \text{mm}}$, $b_2 = \mathbf{23\ \text{mm}}$.
>
> **5. Rim thickness.**
> $$t_{RP} = 1.6m = 9.6 \approx \mathbf{10\ \text{mm}}$$
> $$t_{RG} = m\sqrt{\frac{T_G}{n}} = 6\sqrt{\frac{75}{4}} = \mathbf{26.0\ \text{mm}}$$[^ex287]
>
> > [!success] Answer
> > $m = 6\ \text{mm}$, $b = 36\ \text{mm}$, $T_P = 25$, $T_G = 75$. Pinion: shaft $30\ \text{mm}$, hub $54 \times 36\ \text{mm}$, web $10.8\ \text{mm}$, rim $10\ \text{mm}$. Gear: shaft $40\ \text{mm}$, hub $72 \times 50\ \text{mm}$, four elliptical arms $60 \times 30\ \text{mm}$ at the hub tapering to $46 \times 23\ \text{mm}$ at the rim, rim thickness $26\ \text{mm}$.

## 14. Self-checks

> [!question]- 1. What does the law of gearing require, and which two tooth curves satisfy it in practice?
> > [!success]- Answer
> > The common normal at the point of tooth contact must always pass through the fixed pitch point on the line of centres. Both cycloidal and involute profiles satisfy this condition.

> [!question]- 2. Why does a small change in centre distance leave the velocity ratio of involute gears unchanged?
> > [!success]- Answer
> > The velocity ratio equals the ratio of base circle radii, which are fixed by the gear geometry. Shifting the centre distance scales both pitch radii in the same ratio and raises only the operating pressure angle.

> [!question]- 3. What causes interference in involute gears, and how do you eliminate it?
> > [!success]- Answer
> > Interference happens when a tooth tip contacts the mating gear inside its base circle (beyond the tangent point of the base circles) and undercuts the non-involute root flank. Remedies are using enough pinion teeth (18 for $20^\circ$ full depth, 32 for $14\tfrac{1}{2}^\circ$ full depth, 14 for $20^\circ$ stub), shortening the addendum, or increasing the pressure angle.

> [!question]- 4. How do you decide whether the pinion or the gear controls the Lewis equation?
> > [!success]- Answer
> > Compare the strength factor $\sigma_o y$ for both wheels and design on the smaller product. For identical materials the pinion always has smaller $y$ and governs; for dissimilar materials a cast iron gear can be weaker than a steel pinion.

> [!question]- 5. Why is the Lewis form factor $y$ independent of the module?
> > [!success]- Answer
> > In any standard tooth system, tooth thickness $t$, height $h$ and circular pitch $p_c$ all scale proportionally with module $m$, so $y = t^2/(6h p_c)$ cancels $m$ and depends only on tooth count $T$ and pressure angle system.

> [!question]- 6. Why is the service factor $C_S$ omitted from $W_T$ inside Buckingham's dynamic load equation?
> > [!success]- Answer
> > Buckingham's equation already computes the dynamic increment $W_I$ explicitly from pitch-line velocity, face width and tooth error, so $W_T$ inside $W_D$ is taken as the steady transmitted load $P/v$ alone.

> [!question]- 7. Why are spoked gear arms sized using the stalling load $W_T / C_v$ instead of the running tangential load?
> > [!success]- Answer
> > At zero speed (starting or stalling) the velocity factor $C_v$ equals $1$, so the full unreduced torque load acts statically across the arms: $W_S = W_T / C_v$.

> [!question]- 8. What design parameter fixes bending breakage compared with surface pitting?
> > [!success]- Answer
> > Bending breakage at the root fillet is fixed by increasing module $m$ or face width $b$ so static endurance load $W_S \ge 1.25\,W_D$. Surface pitting near the pitch line is fixed by raising surface hardness (BHN) or face width so wear load $W_w \ge W_D$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Gear geometry and centre distance
**Trigger:** Look for module $m$ (or diametral pitch $P_d$), centre distance $L$, outside diameter $D_o$, dedendum, tooth thickness, or base circle radius.
**Steps:**
1. Compute pitch diameter $D = mT$ (or $D = N_g/P_d$ in inches).
2. Use $L = m(T_P + T_G)/2$ for external pairs or $L = m(T_G - T_P)/2$ for internal pairs, substituting $T_G = (V.R.)T_P$.
3. Apply Table 28.1 proportions: addendum $m$, dedendum $1.25m$, $D_o = m(T + 2)$, tooth thickness $\pi m/2$, base radius $r_b = (D/2)\cos\phi$.
**Traps and sanity check:** Stub teeth use $0.8m$ and $1m$; convert diametral pitch via $m = 25.4/P_d$ before mixing units. Verify $D_o > D > D_r$ and check that tooth space equals thickness only at zero backlash.

### Pattern 2. Minimum pinion teeth and interference
**Trigger:** Look for "avoid interference", "undercutting", or "smallest pinion".
**Steps:**
1. For a rack or general gear, recall the table values: $12$ ($14\tfrac{1}{2}^\circ$ composite), $32$ ($14\tfrac{1}{2}^\circ$ full depth), $18$ ($20^\circ$ full depth), $14$ ($20^\circ$ stub).
2. For a specified ratio $G$ and non-standard angle $\phi$, evaluate $T_P = \dfrac{2A_W}{G[\sqrt{1 + \frac{1}{G}(\frac{1}{G}+2)\sin^2\phi} - 1]}$ and round **up** to the next integer.
3. Check maximum module $m \le D_P / T_P$ and round **down** to a standard module so actual teeth stay at or above $T_{P,\min}$.
**Traps and sanity check:** The PRC board answer for $20^\circ$ full depth is **18** (not 17). A larger ratio $G$ always requires more pinion teeth, with the rack ($G \to \infty$) giving the largest minimum.

### Pattern 3. Power capacity from the Lewis equation
**Trigger:** Look for "power that can be transmitted", "beam strength", or "allowable static stress".
**Steps:**
1. Find $D_P = mT_P$ (convert to metres), pitch-line velocity $v = \pi D_P N_P / 60$, and Barth factor $C_v$.
2. Compute $y$ for both pinion and gear, compare $\sigma_{oP} y_P$ against $\sigma_{oG} y_G$, and pick the smaller product.
3. Compute $W_T = \sigma_o C_v b \pi m y$ (or $F_s = \sigma b Y / (K_f P_d)$ in English units) and $P = W_T v$.
**Traps and sanity check:** Keep $D$ in metres for $v$, but $b$ and $m$ in mm with $\sigma_o$ in MPa so $W_T$ comes out in N. Watch for the $Y = \pi y$ factor difference between US and Khurmi tables. Expect $C_v \in [0.2, 0.7]$ at $4\text{ to }12\ \text{m/s}$ and $y \in [0.08, 0.15]$.

### Pattern 4. Solving for module from power
**Trigger:** Look for "determine the module" or "face width is $k$ times the module".
**Steps:**
1. Write $v$ and $W_T = C_S P / v$ as functions of $m$ (apply any starting torque multiplier first).
2. Equate $W_T$ to $\sigma_o C_v (km)\pi m y$ on the weaker wheel.
3. Solve the resulting cubic/polynomial in $m$ by trial or calculator solver, then round **up** to the next preferred standard module.
4. Compute final $b = km$ and pitch diameters $D = mT$.
**Traps and sanity check:** Never round the trial module down; rounding up guarantees beam strength exceeds design load.

### Pattern 5. Buckingham dynamic and wear checks
**Trigger:** Look for "check the design", "deformation factor $C$", "dynamic load", or "wear load".
**Steps:**
1. Compute $W_D = W_T + \dfrac{21v(bC + W_T)}{21v + \sqrt{bC + W_T}}$ using $W_T = P/v$ (no $C_S$).
2. Compute static endurance load $W_S = \sigma_e b \pi m y$ and check $W_S \ge 1.25\,W_D$ (steady), $1.35\,W_D$ (pulsating), or $1.5\,W_D$ (shock).
3. Compute $Q = 2V.R./(V.R. \pm 1)$ and $W_w = D_P b Q K$; check $W_w \ge W_D$.
**Traps and sanity check:** Use endurance limit $\sigma_e$ (not $\sigma_o$) in $W_S$, and keep $b$ in mm with $C$ in N/mm. If $W_w < W_D$, increase Brinell hardness (BHN) or face width $b$.

### Pattern 6. Gear shaft and arm sizing
**Trigger:** Look for "shaft diameter", "overhang", "number of arms", "elliptical arm", or "rim thickness".
**Steps:**
1. Compute $W_N = W_T / \cos\phi$ (include $W_G = 0.00118\,T_G b m^2$ if weight is requested).
2. Find $M = W_R x$, $T = W_T D/2$, $T_e = \sqrt{M^2 + T^2}$, and $d = (16T_e / (\pi\tau))^{1/3}$.
3. Size hub ($1.8d$ steel or $2d$ cast iron; length $1.25d \ge b$), arms from stalling load $W_S = W_T / C_v$ with $M = W_S D_G / (2n)$, and rim $t_R = m\sqrt{T/n} \ge p_c/2$.
**Traps and sanity check:** Arm count follows Table 28.11 ($4\text{ or }5$ up to $0.5\ \text{m}$, $6$ for $0.5\text{ to }1.5\ \text{m}$); rim thickness must never fall below half the circular pitch.

## Appendix A. Formula sheet

| Quantity | Formula | Units / notes |
|---|---|---|
| Module and pitches | $m = D/T$; $p_c = \pi m = \pi D/T$; $p_d = T/D$; $p_c p_d = \pi$; $p_b = p_c\cos\phi$ | $m$ in mm, $p_d$ in teeth/in ($m = 25.4/p_d$) |
| Centre distance and ratio | $L = m(T_P + T_G)/2$ (ext), $m(T_G - T_P)/2$ (int); $V.R. = T_G/T_P = D_G/D_P = N_P/N_G$ | $L, D$ in mm or in |
| Law of gearing | $\omega_1/\omega_2 = O_2P/O_1P = T_2/T_1$ | Common normal passes through fixed $P$ |
| Base circle | $r_b = r\cos\phi$; $D_b = D\cos\phi$ | $\phi = 14\tfrac{1}{2}^\circ$ or $20^\circ$ |
| Standard $20^\circ$ full depth | $a = m$, $d = 1.25m$, working depth $2m$, whole depth $2.25m$, $c = 0.25m$, $t = 1.5708m$ | Replace $m$ by $1/P_d$ in US units |
| Standard $20^\circ$ stub | $a = 0.8m$, $d = m$, working depth $1.6m$, whole depth $1.8m$, $c = 0.2m$ | Replace $m$ by $1/P_d$ in US units |
| Minimum pinion teeth | $T_P = \dfrac{2A_W}{G\left[\sqrt{1 + \frac{1}{G}\left(\frac{1}{G} + 2\right)\sin^2\phi} - 1\right]}$ | Table limits: 12, 32, 18, 14 |
| Pitch-line velocity | $v = \pi D N / 60$ (SI, m/s); $v_m = \pi D N / 12$ (US, fpm) | $D$ in m (SI) or in (US); $N$ in r.p.m. |
| Design tangential load | $W_T = (P/v)\,C_S$ (SI, N); $F_t = 33\,000\,\text{hp}/v_m$ (US, lb) | $W_N = W_T/\cos\phi$; $W_R = W_T\tan\phi$ |
| Lewis beam strength | $W_T = \sigma_w b \pi m y = \sigma_o C_v b \pi m y$ (SI); $F_s = \sigma b Y / (K_f P_d)$ (US) | $Y = \pi y$; apply to weaker wheel ($\min \sigma_o y$) |
| Lewis form factor $y$ | $0.124 - 0.684/T$ ($14\tfrac{1}{2}^\circ$); $0.154 - 0.912/T$ ($20^\circ$); $0.175 - 0.841/T$ (stub) | Dimensionless |
| Barth velocity factor $C_v$ | $3/(3+v)$; $4.5/(4.5+v)$; $6/(6+v)$; $0.75/(0.75+\sqrt{v})$; non-metal $0.75/(1+v)+0.25$ | $v$ in m/s |
| US velocity-only $F_d$ ($<20\ \text{hp}$) | $\frac{600+v_m}{600}F_t$; $\frac{1200+v_m}{1200}F_t$; $\frac{78+\sqrt{v_m}}{78}F_t$ | $v_m$ in fpm (Llovido) |
| Buckingham dynamic load | $W_D = W_T + \dfrac{21v(bC + W_T)}{21v + \sqrt{bC + W_T}}$ (SI); $F_d = F_t + \dfrac{0.05v_m(bC + F_t)}{0.05v_m + \sqrt{bC + F_t}}$ (US) | $C = \dfrac{Ke}{1/E_P + 1/E_G}$; $W_T = P/v$ (no $C_S$) |
| Static endurance load | $W_S = \sigma_e b \pi m y$; $W_S \ge 1.25$ (steady), $1.35$ (pulsating), $1.5\,W_D$ (shock) | $\sigma_e$ in MPa |
| Wear load | $W_w = D_P b Q K$; $Q = \dfrac{2V.R.}{V.R. \pm 1}$; $K = \dfrac{\sigma_{es}^2 \sin\phi}{1.4}\left(\dfrac{1}{E_P} + \dfrac{1}{E_G}\right)$ | Require $W_w \ge W_D$ |
| Steel strength rules | $\sigma_o = \sigma_u/3$; $\sigma_e = 1.75\,\text{BHN}$; $\sigma_{es} = 2.8\,\text{BHN} - 70$ | Stresses in MPa |
| Face width | $9.5m$ to $12.5m$ (cut); $6.5m$ to $9.5m$ (cast); $8/P_d < b < 12.5/P_d$ (US) | $b$ in mm or in |
| Gear weight and shaft | $W_G = 0.00118\,T_G b m^2$; $W_R = \sqrt{W_N^2 + W_G^2 + 2W_N W_G\cos\phi}$; $T_e = \sqrt{M^2+T^2} = \frac{\pi}{16}\tau d^3$ | $W_G$ in N ($b, m$ in mm) |
| Arms, hub and rim | $W_S = W_T/C_v$; $M = W_S D_G/(2n)$; $Z = \frac{\pi}{32}a_1^2 b_1$; $d_{\text{hub}} = 1.8d$ (steel), $2d$ (CI); $t_R = m\sqrt{T/n} \ge p_c/2$ | Arm taper $1/16$ per unit length |

## Appendix B. Board traps

1. **Velocity classes:** low is below $3\ \text{m/s}$, medium is $3$ to $15\ \text{m/s}$, and high is above $15\ \text{m/s}$.
2. **Pressure angle trade-off:** standard angles are $14\tfrac{1}{2}^\circ$ and $20^\circ$. Raising $\phi$ gives a stronger tooth and fewer minimum teeth against interference, but raises radial bearing load $W_R = W_T\tan\phi$.
3. **Minimum pinion teeth:** memorize $12$ ($14\tfrac{1}{2}^\circ$ composite), $32$ ($14\tfrac{1}{2}^\circ$ full depth), **$18$ ($20^\circ$ full depth)**, and $14$ ($20^\circ$ stub).
4. **Module and pitch conversion:** $p_c = \pi m$, $p_c p_d = \pi$, and $m = 25.4/p_d$ (mm from teeth/in).
5. **Backlash definition:** tooth space minus tooth thickness on the pitch circle, governed by module.
6. **Clearance vs. working depth:** clearance is dedendum minus addendum ($0.25m$ full depth, $0.2m$ stub); working depth is $2m$ (stub $1.6m$).
7. **Involute vs. cycloidal:** involute pressure angle stays constant through the mesh and increases if centre distance increases; cycloidal teeth never interfere.
8. **Khurmi $y$ vs. Faires $Y$:** $Y = \pi y$. Never multiply $Y$ by $\pi$ a second time, and never omit $\pi$ when using Khurmi's $y$.
9. **Weaker wheel:** always compare $\sigma_o y$ for both wheels; a cast iron gear can govern over a steel pinion (Worked Example 6).
10. **Unit split in Lewis:** use $D$ in **metres** for $v = \pi DN/60$, then $b$ and $m$ in **mm** with $\sigma_o$ in MPa so $W_T$ is in N.
11. **Omit $C_S$ in Buckingham:** $W_T$ inside $W_D$ is the steady load $P/v$ without the service factor.
12. **Static and wear margins:** $W_S$ uses endurance limit $\sigma_e$ (not $\sigma_o$) and must meet $1.25 / 1.35 / 1.5\,W_D$; continuous service also requires $W_w \ge W_D$.
13. **Open or grease-lubricated service factor:** divide enclosed Table 28.10 values of $C_S$ by $0.65$.
14. **Stalling load for arms:** design spoked arms for the stalling load $W_S = W_T/C_v$ rather than the running tangential load $W_T$.

## Appendix C. Source index

### 1. Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 28
Printed page numbers are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 1021-1023 | 28.1 to 28.3 introduction, friction wheels, advantages; Figs. 28.1, 28.2 | 1 |
| 1023-1024 | 28.4 classification; Figs. 28.3 to 28.5 | 2 |
| 1024-1027 | 28.5 terms; Fig. 28.6 | 3 |
| 1027-1028 | 28.6 law of gearing; Fig. 28.7 | 4 |
| 1029-1032 | 28.7 to 28.10 forms of teeth, cycloidal, involute, comparison; Figs. 28.8, 28.10 | 5 |
| 1032 | 28.11, 28.12 systems and standard proportions; Table 28.1 | 5 |
| 1033-1034 | 28.13, 28.14 interference, minimum teeth; Fig. 28.11, Table 28.2 | 6 |
| 1034-1036 | 28.15, 28.16 materials, design considerations; Table 28.3 | 8 |
| 1037-1039 | 28.17, 28.18 Lewis equation and working stress; Fig. 28.12, Table 28.4 | 9 |
| 1040-1041 | 28.19 dynamic load; Tables 28.5 to 28.7 | 10 |
| 1042-1044 | 28.20, 28.21 static and wear load; Tables 28.8, 28.9 | 10 |
| 1044 | 28.22 causes of gear tooth failure | 11 |
| 1044-1046 | 28.23 design procedure; Table 28.10 | 12 |
| 1046-1056 | Examples 28.1 to 28.6 | 6, 9, 10, 12 |
| 1056-1059 | 28.24 to 28.26 construction, shaft, arms; Figs. 28.13 to 28.16, Table 28.11 | 13 |
| 1059-1062 | Example 28.7 | 13 |
| 1062-1065 | Exercises, questions, objective questions | not used |

### 2. Agerico U. Llovido, *Machine Design Reviewer (Lecture)*, Section L: Spur Gears

| PDF page | Reviewer content | Pack section |
|---|---|---|
| 54-56 | Definitions, path/arc of contact, contact ratio, pressure angle | 3 |
| 56-58 | Base pitch $p_b$, US pitch-line speed $v_m$, English $P_d$ tooth proportions | 3, 5, 7 |
| 58-60 | US transmitted load $F_t$, face width $8/P_d$ to $12.5/P_d$, Lewis $Y = \pi y$, velocity-only $F_d$ ($<20\ \text{hp}$), US Buckingham $F_d$ ($>20\ \text{hp}$), wear $F_w$, internal gear $C$ and $Q$ | 7, 9, 10, Appendix A |

### 3. Figure inventory (`.webp` in `Images/`)

| File | Source / basis | Section |
|---|---|---|
| `15.12-01-friction-wheels-gear.webp` | Khurmi Ch. 28, Figs. 28.1 & 28.2, p. 1022 | 1 |
| `15.12-02-helical-bevel-spiral.webp` | Khurmi Ch. 28, Fig. 28.3, p. 1023 | 2 |
| `15.12-03-external-internal-gearing.webp` | Khurmi Ch. 28, Fig. 28.4, p. 1024 | 2 |
| `15.12-04-rack-pinion.webp` | Khurmi Ch. 28, Fig. 28.5, p. 1024 | 2 |
| `15.12-05-gear-terms.webp` | Khurmi Ch. 28, Fig. 28.6, p. 1025 | 3 |
| `15.12-06-law-of-gearing.webp` | Khurmi Ch. 28, Fig. 28.7, p. 1027 | 4 |
| `15.12-07-cycloidal-construction.webp` | Khurmi Ch. 28, Fig. 28.8, p. 1029 | 5 |
| `15.12-08-involute-construction.webp` | Khurmi Ch. 28, Fig. 28.10, p. 1031 | 5 |
| `15.12-09-interference.webp` | Khurmi Ch. 28, Fig. 28.11, p. 1033 | 6 |
| `15.12-10-lewis-tooth.webp` | Khurmi Ch. 28, Fig. 28.12, p. 1037 | 9 |
| `15.12-11-gear-construction.webp` | Khurmi Ch. 28, Figs. 28.13 & 28.14, pp. 1056-1057 | 13 |
| `15.12-12-arm-sections.webp` | Khurmi Ch. 28, Fig. 28.15, p. 1057 | 13 |
| `15.12-13-gear-loads.webp` | Khurmi Ch. 28, Fig. 28.16, p. 1058 | 13 |
| `15.12-14-gear-geometry-forces.webp` | Generated schematic from Khurmi Ch. 28, pp. 1025-1031 | 7 |
| `15.12-15-gear-material-strengths.webp` | Generated bar chart from Khurmi Table 28.4, p. 1039 | 8 |
| `15.12-16-buckingham-dynamic-wear.webp` | Generated plots from Khurmi pp. 1039-1052 (Barth $C_v$ and Example 28.4) | 10 |
| `15.12-17-gear-tooth-failure-modes.webp` | Generated schematic from Khurmi Section 28.22, p. 1044 | 11 |
| `15.12-18-spur-gear-design-flowchart.webp` | Generated flowchart from Khurmi Section 28.23, pp. 1044-1046 | 12 |

[^ex281]: In Example 28.1 Khurmi prints the interference limit as "13.3, say 14" after rounding the denominator to 0.15. The unrounded formula gives $T_P = 2/(10 \times 0.01526) = 13.11$. Both round up to 14, so the standard module $m = 8\ \text{mm}$ is unchanged.

[^yform]: Khurmi prints the form factor coefficients after the constant without clearly showing the minus sign in some printings; the standard expression that reproduces the book's worked numbers ($y = 0.097$ for 16 teeth at $20^\circ$ full depth) is the constant minus the coefficient divided by $T$, such as $y = 0.154 - 0.912/T$.

[^ex284]: In Example 28.4 Khurmi prints the root of the cubic as "$m = 0.65$ say 8 mm". Solving $5357 = 137.6m^2 - 1.65m^3$ yields $m = 6.5\ \text{mm}$, and the next standard module is $8\ \text{mm}$, which the book uses in the rest of the solution. The printed "0.65" is a misplaced decimal point.

[^ex287]: In Example 28.7 Khurmi computes the gear rim thickness as $t_{RG} = 6\sqrt{45/4} = 20\ \text{mm}$ with 45 teeth in place of the gear's 75 teeth. Using $T_G = 75$ gives $t_{RG} = 6\sqrt{75/4} = 26.0\ \text{mm}$. The 45 is carried over by mistake from Example 28.3.
