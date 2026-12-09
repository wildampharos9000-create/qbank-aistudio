---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Machine Elements
topic: "Mechanisms & kinematics of machinery"
subtopic:
  - Gears and gear trains
concepts:
  - Fundamental law of gearing and conjugate action
  - Involute profile, base circle, pressure angle, involute function
  - Module, diametral pitch, circular pitch, addendum, dedendum, clearance, backlash
  - Line of action, path of contact, arc of contact, contact ratio
  - Change of center distance and operating pressure angle
  - Interference, undercutting and minimum number of teeth
  - Helical, bevel and worm gear geometry at the kinematic level
  - Simple, compound, reverted and epicyclic gear trains
  - Automotive differential
sources:
  - "Norton, Design of Machinery, gear train chapter (Ch. 9)"
  - "Uicker, Pennock and Shigley, Theory of Machines and Mechanisms, gear chapters"
  - "Myszka, Machines and Mechanisms, gears and gear trains chapters"
  - "Khurmi and Gupta, Theory of Machines, toothed gearing and gear trains (Ch. 12, 13)"
  - "Francis, MDSP Practice Problems 1, Nos. 36 to 47"
  - "Faires, Solutions to Problems on Design of Machine Elements, 4th ed., PDF pp. 679-680, 689-690, 704-705, 717, 740-741"
status: unread
board-subject: MD
tags:
  - gears
  - involute
  - gear-trains
  - epicyclic
  - differential
semester: 3rd Year - 2nd Semester
needs:
  - "[[Position, Velocity and Acceleration Analysis]]"
  - "[[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]"
---

# Gears and Gear Trains

> [!abstract] Overview
> - **Sections 1 to 3:** the fundamental law of gearing, the involute profile and the standard tooth nomenclature (module, diametral pitch, circular pitch, addendum, dedendum, clearance, backlash).
> - **Sections 4 to 6:** line of action, contact ratio, the effect of changing the center distance, interference and the minimum number of teeth.
> - **Sections 7 to 9:** helical, bevel and worm gears at the kinematic level (pitch relations, pitch cone angles, lead angle, velocity ratio, worm efficiency).
> - **Sections 10 to 12:** simple, compound and reverted trains, epicyclic trains by the tabular and the formula method, and the automotive differential.
> - **Worked examples:** sixteen, every number recomputed in Python, among them Francis Nos. 36 to 44 and 47 and Faires Nos. 655, 666, 710, 712 and 804. Tooth **strength** (Lewis, AGMA, wear) is in [[Spur Gears]] and [[Helical, Bevel and Worm Gears]].

**Sources.** Standard kinematics-of-machinery texts, cited by chapter only: Norton, *Design of Machinery*, gear train chapter *(Norton, Ch. 9)*; Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*, gear chapters *(Uicker et al., gear chapters)*; Myszka, *Machines and Mechanisms* *(Myszka, gear chapters)*; Khurmi and Gupta, *Theory of Machines* *(Khurmi and Gupta, Ch. 12, 13)*, which supplies the board vocabulary. Board items are from Engr. Jose R. Francisco's review problems *(Francis, MDSP Practice Problems 1, No. N)*, and the element-design solutions from Faires *(Faires, Solutions, PDF p. N)*. Appendix C maps each source to its use.

**How to read this pack.** Sections 1 to 3 are vocabulary; 4 to 6 are geometry calculations; 7 to 9 repeat the spur relations for the other gear families; 10 to 12 are the train calculations. Linkage and cam kinematics are in [[Mechanisms, Linkages and Mobility]], [[Position, Velocity and Acceleration Analysis]] and [[Cams and Followers]]; flywheels are in [[Force Analysis, Balancing and Flywheels]].

**Assumed background.** Angular velocity and instantaneous centres ([[Dynamics of Rigid Bodies Overview]]); right-triangle trigonometry.

**Notation.** $N$ teeth; $d$ pitch diameter; $r_b$ base radius; $m$ module (mm); $P_d$ diametral pitch (teeth/in); $p$ circular pitch; $p_b$ base pitch; $\phi$ pressure angle; $C$ center distance; $e$ train value; $\psi$ helix angle (subscripts $t$, $n$, $x$: transverse, normal, axial); $\gamma$, $\Gamma$ pinion and gear pitch angles, $\Sigma$ shaft angle; $\lambda$ worm lead angle, $L$ lead. Subscript 1 is the pinion (smaller), 2 the gear.

> [!tip] Quick fact
> Two statements generate the whole subject: the **common normal at the contact point must cut the line of centers at a fixed pitch point**, and the **involute** is the profile that does this with the simplest manufacture. Speed ratio, line of action, contact ratio and center-distance error all follow.

---

## 1. Gearing fundamentals

### 1.1 Purpose and classification

A **gear pair** transmits rotation by the successive engagement of teeth and gives a **constant, positive** velocity ratio (no slip, unlike belts and friction wheels). Gears are classified by shaft geometry *(Norton, Ch. 9; Khurmi and Gupta, Ch. 12)*:

| Shaft axes | Gear types |
|---|---|
| Parallel | Spur, helical, herringbone, rack and pinion, internal |
| Intersecting | Straight, spiral and Zerol bevel (pitch surfaces are cones) |
| Skew | Worm, crossed helical, hypoid |

![[8.4-01-gear-axis-types.png|640]]
*Gear families by shaft geometry. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

A gear pair is a **higher pair** (line contact with rolling and sliding; [[Mechanisms, Linkages and Mobility]]). The **pinion** is the smaller gear, the **rack** a gear of infinite radius, and an **internal gear** turns the same way as its pinion. The **train value** $e=\omega_{\text{out}}/\omega_{\text{in}}$ is defined in Section 10.

> [!note] What the board tests
> "The circle on a gear that corresponds to the contact surface of a friction wheel" is the **pitch circle**. The gear pitch point is the tangency of the pitch circles, not the cam "pitch point" of [[Cams and Followers]].

### 1.2 The fundamental law of gearing

Take two bodies turning about fixed centers $O_1$ and $O_2$ with profiles touching at $K$. The two velocities of $K$ must have **equal components along the common normal** $n$-$n$, or the profiles would separate or interpenetrate; the tangential components differ, which is the sliding.

![[8.4-02-fundamental-law.png|640]]
*Profiles touching at K, the common normal n-n crossing the line of centers at P, and the perpendiculars O1N1 and O2N2. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

The normal component of the velocity of $K$ on body 1 is $\omega_1\overline{O_1N_1}$, where $N_1$ is the foot of the perpendicular from $O_1$ on the normal; likewise for body 2. Equating them and using the similar triangles $O_1N_1P$ and $O_2N_2P$:

$$\frac{\omega_1}{\omega_2}=\frac{\overline{O_2N_2}}{\overline{O_1N_1}}=\frac{\overline{O_2P}}{\overline{O_1P}}$$

> [!important] Fundamental law of gearing
> For a constant angular velocity ratio the **common normal at every point of contact must pass through a fixed point $P$ on the line of centers.** $P$ is the **pitch point**; it divides the center distance in the inverse ratio of the angular velocities.

$P$ is the instantaneous center of the relative motion ([[Position, Velocity and Acceleration Analysis]]), so it has **zero relative velocity**: the **pitch circles** (centers $O_1$, $O_2$, through $P$) roll without slipping, and

$$\frac{\omega_1}{\omega_2}=\frac{r_2}{r_1}=\frac{N_2}{N_1},\qquad C=r_1+r_2\ \text{(external)}$$

The tooth-number form holds because meshing gears share one circular pitch.

> [!tip] Quick fact
> Profiles satisfying the law give **conjugate action**; others still mesh, but the output speed fluctuates and the pair vibrates and is noisy. Gear profiles in use are **involute** (almost all) and **cycloidal** (clocks, instruments). *(Khurmi and Gupta, Ch. 12)*

---

## 2. The involute profile

### 2.1 Generation

An **involute** is the curve traced by a point on a taut string as the string is unwrapped from a cylinder, the **base cylinder**. Its cross-section is the **base circle**, radius $r_b$.

![[8.4-03-involute-generation.png|560]]
*Involute generated from the base circle. T is the tangent point of the string, Y the tracing point, TY = r_b tan(phi), the angle TOY = phi, and inv(phi) is the polar angle swept from the start of the involute. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

From the right triangle $OTY$:

$$r=\frac{r_b}{\cos\phi},\qquad \overline{TY}=r_b\tan\phi,\qquad \operatorname{inv}\phi=\tan\phi-\phi\ \ (\phi\text{ in radians})$$

Here $r$ is the radius of the point $Y$ and $\phi$ is the **pressure angle at that radius**, the angle between the profile normal (the string $TY$) and the tangent to the circle through $Y$. The pressure angle is therefore not a constant of the tooth: it grows from $0$ at the base circle as the radius increases. When "the pressure angle of a gear" is quoted, it means the value at the **pitch circle**, $\phi$ with $\cos\phi=r_b/r$.

### 2.2 Why the involute satisfies the fundamental law

Two involutes on different base circles touch where their normals coincide. The normal to an involute at any point is the **tangent to its base circle** (the string). Two base circles have exactly two common tangents, so for external gears the common normal at **every** point of contact is the same straight line, the line tangent to both base circles. That line cuts the line of centers at one fixed point, which is the pitch point. The fundamental law is therefore satisfied at every instant, from the first contact to the last.

> [!tip] Quick fact
> - The **line of action** (pressure line) is the common internal tangent of the two base circles; all contact points lie on it.
> - The angle between the line of action and the common tangent to the pitch circles is the **pressure angle** $\phi$.
> - $r_b=r\cos\phi$ for each gear. Since the pressure angle at the pitch circle is the same for both gears, the **base circle radii are in the ratio of the pitch radii**, so the velocity ratio $\omega_1/\omega_2=r_{b2}/r_{b1}$ as well.
> - Standard pressure angles: **14.5 degrees** (older, composite system), **20 degrees** (current standard), **25 degrees** (heavy loads, fewer teeth). *(Khurmi and Gupta, Ch. 12)*

### 2.3 Two properties that matter in practice

The velocity ratio depends on the base circles only, so a small center-distance error changes the pressure angle (Section 5) but not the ratio. And an involute rack has straight-sided teeth, so one rack-shaped cutter generates every tooth number of a given module and pressure angle.

---

## 3. Tooth nomenclature and standard proportions

### 3.1 Pitches

> [!info] Module, diametral pitch, circular pitch
> **Module** $m=d/N$ in millimetres per tooth (SI). **Diametral pitch** $P_d=N/d$ in teeth per inch of pitch diameter (English). **Circular pitch** $p$ is the arc length on the pitch circle from a point on one tooth to the same point on the next.
>
> $$p=\frac{\pi d}{N}=\pi m=\frac{\pi}{P_d},\qquad m=\frac{25.4}{P_d}\ \text{mm},\qquad P_dp=\pi$$
>
> Two gears mesh only if they have the **same module (or $P_d$) and the same pressure angle**.
>
> *(Khurmi and Gupta, Ch. 12; Norton, Ch. 9)*

The **base pitch** $p_b=p\cos\phi=\pi m\cos\phi$ is the spacing of corresponding profiles measured **along the line of action**. Mating involute gears must have equal base pitches, which is the real condition for correct meshing.

### 3.2 Tooth proportions

![[8.4-04-tooth-nomenclature.png|700]]
*Two mating racks, the limiting case of two gears, with m = 10 mm and 20 degree full-depth teeth. The flanks of a rack tooth are straight, inclined at the pressure angle. Backlash drawn exaggerated. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

> [!info] Tooth terms
> - **Addendum** $a$: radial distance from the pitch circle to the tooth top. **Dedendum** $b$: from the pitch circle to the root.
> - **Clearance** $c=b-a$: radial gap between the tip of one gear and the root of the other (whole depth less working depth).
> - **Whole depth** $a+b$; **working depth** $2a$.
> - **Tooth thickness** $t$: arc across the tooth on the pitch circle ($t=p/2$ at zero backlash); **space width** is the gap.
> - **Backlash** $B$: excess of the tooth space over the mating tooth thickness on the pitch circle; it prevents jamming and leaves room for lubricant and thermal growth.
> - **Face** (surface above the pitch circle), **flank** (below), **top land**, **bottom land**, **fillet**; **chordal thickness** is the caliper measurement along the chord.
>
> *(Khurmi and Gupta, Ch. 12)*

| System | $a$ | $b$ | Clearance $c$ | Whole depth |
|---|---|---|---|---|
| 20 degree full depth | $1.00\,m$ | $1.25\,m$ | $0.25\,m$ | $2.25\,m$ |
| 14.5 degree full depth (composite) | $1/P_d$ | $1.157/P_d$ | $0.157/P_d$ | $2.157/P_d$ |
| 20 degree stub | $0.8/P_d$ | $1.0/P_d$ | $0.2/P_d$ | $1.8/P_d$ |

*(Khurmi and Gupta, Ch. 12; the 14.5 degree and stub rows are the older American standard used in the Philippine reviewers. In $P_d$ terms the 20 degree full-depth values are $1/P_d$, $1.25/P_d$, $0.25/P_d$.)*

Outside diameter $d_a=d+2a=m(N+2)$, root diameter $d_f=d-2b$, base diameter $d_b=d\cos\phi$.

> [!tip] Quick fact
> - **Backlash from a center-distance error:** $B\approx 2\,\Delta C\tan\phi$ (0.073 mm for $\Delta C=0.1$ mm at 20 degrees).
> - **Rack:** straight pitch line and straight-sided teeth; its circular pitch is the **linear pitch**.
> - **Hunting tooth:** tooth numbers with no common divisor, so every tooth meets every tooth and wear equalises. *(Khurmi and Gupta, Ch. 12)*

> [!example] Worked Example 1. Geometry of a standard spur pair
> A 20 degree full-depth pair has $m=5$ mm, $N_1=18$, $N_2=30$. Find the pitch, base, outside and root diameters, $p$, $p_b$, $P_d$ and $C$.
>
> **Basis.** Full-depth system: $a=m$, $b=1.25m$, $c=0.25m$.
>
> **Step 1. Pitch diameters and center distance.**
> $d_1=mN_1=5(18)=90\ \text{mm}$
> $d_2=mN_2=5(30)=150\ \text{mm}$
> $C=(d_1+d_2)/2=(90+150)/2=120\ \text{mm}$
>
> **Step 2. Pitches.**
> $p=\pi m=\pi(5)=15.708\ \text{mm}$
> $p_b=p\cos20^\circ=15.708(0.93969)=14.761\ \text{mm}$
> $P_d=25.4/m=25.4/5=5.08\ \text{teeth/in}$
>
> **Step 3. Diameters.**
> $d_{b1}=d_1\cos20^\circ=90(0.93969)=84.57\ \text{mm}$, $d_{b2}=150(0.93969)=140.95\ \text{mm}$
> $d_{a1}=90+2(5)=100\ \text{mm}$, $d_{a2}=150+10=160\ \text{mm}$
> $d_{f1}=90-2(1.25)(5)=77.5\ \text{mm}$, $d_{f2}=150-12.5=137.5\ \text{mm}$
>
> > [!success] Answer
> > $d$ = 90 and 150 mm; $C=120$ mm; $p=15.708$ mm; $p_b=14.761$ mm; $P_d=5.08$; $d_b$ = 84.57 and 140.95 mm; $d_a$ = 100 and 160 mm; $d_f$ = 77.5 and 137.5 mm. These gears recur in Examples 4 and 6.

> [!example] Worked Example 2. Francis No. 37, circular pitch from a diametral pitch
> A 20 degree involute spur gear has whole depth 16.95 mm, tooth thickness 13.2 mm and "a pitch of 3". Circular pitch? (a) 26.6 mm, (b) 16.6, (c) 25.6, (d) 24.6; key (a). *(Francis, MDSP Practice Problems 1, No. 37)*
>
> **Basis.** The "pitch of 3" is read as a diametral pitch of 3 teeth/in.[^francis-37]
>
> **Step 1. Circular pitch in inches.**
> $p=\pi/P_d=\pi/3=1.0472\ \text{in}$
>
> **Step 2. In millimetres.**
> $p=1.0472(25.4)=26.60\ \text{mm}$
>
> > [!success] Answer
> > $p=26.6$ mm, **(a)**, as keyed.

> [!example] Worked Example 3. Teeth and pitch from a center distance
> A speed ratio of 3 at $C=8$ in with a 54-tooth gear; and an internal pair with a 4 in pinion at $C=14$ in. Find $N_1$, $P_d$, $p$, and the internal gear diameter. *(Own numbers; $N_1+N_2=2CP_d$ external, $C=(d_g-d_p)/2$ internal.)*
>
> **Step 1.** $N_1=54/3=18$; $P_d=(18+54)/(2\cdot8)=4.5$ teeth/in; $p=\pi/4.5=0.698$ in; $d_1=4.00$ in, $d_2=12.00$ in.
>
> **Step 2.** Internal: $d_g=d_p+2C=4+2(14)=32$ in.
>
> > [!success] Answer
> > $N_1=18$, $P_d=4.5$, $p=0.698$ in; internal gear 32 in.

---

## 4. Path of contact and contact ratio

### 4.1 Line of action, approach and recess

![[8.4-05-line-of-action.png|760]]
*Line of action for the pair of Example 1 (m = 5 mm, N1 = 18 driver, N2 = 30). Left: the whole pair. Right: detail near the pitch point, with the tooth profiles of both gears touching at P and the contact path AB. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

With gear 1 driving counterclockwise the contact point travels along the line of action from $A$ to $B$:

- **A**, where contact **begins**: the addendum circle of the **driven** gear 2 crosses the line of action.
- **B**, where contact **ends**: the addendum circle of the **driver** gear 1 crosses the line of action.
- **Path of contact** (length of action) $AB$, divided at the pitch point $P$ into the **path of approach** $AP$ and the **path of recess** $PB$.

> [!info] Arcs of contact
> The **arc of contact** is the arc of the pitch circle through which a tooth moves from first to last contact, split at the pitch point into the **arc of approach** and the **arc of recess**; each equals the matching path on the line of action divided by $\cos\phi$. *(Khurmi and Gupta, Ch. 12)*

With $T_1$ and $T_2$ the tangent points on the base circles, the distances along the line of action from $P$ are

$$\overline{AP}=\sqrt{r_{a2}^2-r_{b2}^2}-r_{b2}\tan\phi,\qquad \overline{PB}=\sqrt{r_{a1}^2-r_{b1}^2}-r_{b1}\tan\phi$$

so that

$$\overline{AB}=\sqrt{r_{a1}^2-r_{b1}^2}+\sqrt{r_{a2}^2-r_{b2}^2}-C\sin\phi$$

### 4.2 Contact ratio

> [!info] Contact ratio
> The **contact ratio** $m_c$ is the average number of tooth pairs in contact:
>
> $$m_c=\frac{\text{length of action}}{p_b}=\frac{\overline{AB}}{\pi m\cos\phi}$$
>
> Continuous transmission needs $m_c>1$; between 1 and 2, two pairs share the load for the fraction $m_c-1$ of the mesh. Good design practice is $m_c\ge1.2$; the Philippine reviewers state **not less than 1.4**;[^contact-limit] standard 20 degree gears have about 1.5 to 1.8.
>
> *(Khurmi and Gupta, Ch. 12; Norton, Ch. 9)*

Contact ratio rises with more teeth (a 30-tooth 20 degree pinion on a rack: 1.82), a smaller pressure angle and a longer addendum; it falls with stub teeth and with a center distance larger than standard (Section 5).

> [!example] Worked Example 4. Contact ratio of the pair of Example 1
> For the gears of Example 1 ($N_1=18$ driver, $N_2=30$), find the paths of approach and recess, the length of action, the arcs and the contact ratio.
>
> **Basis.** $r_{b1}=42.286$ mm, $r_{b2}=70.477$ mm, $r_{a1}=50$ mm, $r_{a2}=80$ mm, $C=120$ mm, $p_b=14.761$ mm.
>
> **Step 1. Path of approach (gear 2 tip).**
> $\sqrt{r_{a2}^2-r_{b2}^2}=\sqrt{80^2-70.477^2}=37.855\ \text{mm}$
> $r_{b2}\tan\phi=70.477(0.36397)=25.652\ \text{mm}$
> $\overline{AP}=37.855-25.652=12.203\ \text{mm}$
>
> **Step 2. Path of recess (gear 1 tip).**
> $\sqrt{r_{a1}^2-r_{b1}^2}=\sqrt{50^2-42.286^2}=26.681\ \text{mm}$
> $r_{b1}\tan\phi=42.286(0.36397)=15.391\ \text{mm}$
> $\overline{PB}=26.681-15.391=11.290\ \text{mm}$
>
> **Step 3. Length of action and contact ratio.**
> $\overline{AB}=12.203+11.290=23.494\ \text{mm}$
> Check: $26.681+37.855-120\sin20^\circ=64.536-41.042=23.494$ mm.
> $m_c=23.494/14.761=1.592$
>
> > [!success] Answer
> > $\overline{AP}=12.20$ mm, $\overline{PB}=11.29$ mm, $\overline{AB}=23.49$ mm, $m_c=1.59$. Arc of contact $23.494/\cos20^\circ=25.00$ mm (approach 12.99 mm, recess 12.01 mm). Two pairs share the load for 59 percent of the mesh.

---

## 5. Change of center distance and operating pressure angle

Once cut, a gear has fixed base circles. At a center distance $C'\ne C=r_1+r_2$ the **operating pitch radii** satisfy $r_1'+r_2'=C'$ and $r_1'/r_2'=r_{b1}/r_{b2}$, and the line of action, tangent to both base circles, tilts to the **operating pressure angle** $\phi'$:

$$\cos\phi'=\frac{r_{b1}+r_{b2}}{C'}=\frac{C\cos\phi}{C'}$$

![[8.4-06-center-distance-pressure-angle.png|520]]
*Operating pressure angle against center distance for base-circle radii summing to 360 mm (Francis No. 36). Norton, Ch. 9; Uicker et al., gear chapters.*

Consequences of $C'>C$:

1. The **velocity ratio is unchanged** (base circles only).
2. The **pressure angle rises**, which raises the normal tooth load and the bearing loads.
3. **Backlash increases** by about $2\,\Delta C\tan\phi$.
4. The **contact ratio falls**, and reaches 1 if $C'$ grows far enough. A $C'$ below $C$ removes the backlash and then jams the pair.

> [!tip] Quick fact
> The stated pressure angle (14.5 or 20 degrees) applies **only at the standard center distance**; the ratio stays constant at any other.

> [!example] Worked Example 5. Francis No. 36, new pressure angle after a center-distance change
> Base circle diameters 200 mm and 520 mm, module 8 mm, 20 degrees; mounting changes the center distance by 5 mm. New pressure angle? (a) 21.37, (b) 27.91, (c) 23.97, (d) 21.78 degrees; key (c). *(Francis, MDSP Practice Problems 1, No. 36)*
>
> **Basis.** Increase of 5 mm over the standard distance; the base diameters are taken as printed.[^francis-36]
>
> **Step 1. Base-circle radii and their sum.**
> $r_{b1}=100\ \text{mm}$, $r_{b2}=260\ \text{mm}$, $r_{b1}+r_{b2}=360\ \text{mm}$
>
> **Step 2. Standard center distance.**
> $C=(r_{b1}+r_{b2})/\cos20^\circ=360/0.93969=383.10\ \text{mm}$
>
> **Step 3. New center distance and pressure angle.**
> $C'=383.10+5=388.10\ \text{mm}$
> $\cos\phi'=360/388.10=0.92760$
> $\phi'=\arccos(0.92760)=21.94^\circ$
>
> > [!success] Answer
> > $\phi'=21.94^\circ$, nearest to option **(d) 21.78**; the printed key (c) 23.97 is not reproduced (footnote).

---

## 6. Interference and minimum number of teeth

### 6.1 Interference and undercutting

The involute exists only **outside the base circle**, so usable contact lies between the tangent points $T_1$ and $T_2$ on the line of action. If the addendum circle of one gear crosses the line of action **beyond** the tangent point of the other, the tip reaches the part of the mating flank under the base circle, where no involute exists, and digs into it.

![[8.4-07-interference.png|520]]
*A 12-tooth pinion with a 40-tooth gear (m = 5 mm, 20 degrees): the tip circle of gear 2 meets the line of action at A', PA' = 12.65 mm from P, beyond T1 at PT1 = 10.26 mm. Computed from the geometry of Section 4.*

No interference at the pinion requires the approach path to end before $T_1$:

$$\sqrt{r_{a2}^2-r_{b2}^2}\ \le\ C\sin\phi\qquad\text{i.e.}\qquad r_{a2}^2\le r_{b2}^2+C^2\sin^2\phi$$

and likewise with subscripts exchanged. A generating cutter (rack or hob) removes the interfering material from the pinion flank; this **undercutting** weakens the root, where bending stress is highest, and shortens the active profile. *(Khurmi and Gupta, Ch. 12)*

### 6.2 Minimum number of teeth

Interference is worst against a **rack** (the largest mating gear). The smallest pinion free of undercut is

$$N_{\min}=\frac{2k}{\sin^2\phi}\qquad(k=a/m;\ k=1\ \text{for full depth},\ k=0.8\ \text{stub})$$

Against a gear of ratio $m_G=N_g/N_p$ the minimum is smaller:

$$N_{p,\min}=\frac{2k}{(1+2m_G)\sin^2\phi}\left[m_G+\sqrt{m_G^2+(1+2m_G)\sin^2\phi}\right]$$

and a pinion with $N_p<N_{\min}$ can drive at most

$$N_{g,\max}=\frac{N_p^2\sin^2\phi-4k^2}{4k-2N_p\sin^2\phi}$$

![[8.4-08-minimum-teeth.png|700]]
*Left: minimum pinion teeth against pressure angle. Right: largest gear a short pinion can drive. Computed from Section 6.2.*

| Pressure angle | Full depth ($k=1$) | Stub ($k=0.8$) |
|---|---|---|
| 14.5 degrees | 31.9, so **32** | 25.5, so 26 |
| 20 degrees | 17.1, so **18** (17 with slight undercut)[^teeth-18] | 13.7, so 14 |
| 25 degrees | 11.2, so 12 | 9.0, so 9 |

> [!tip] Quick fact
> - Pinion on a rack, full depth: **32 teeth at 14.5 degrees, 18 at 20 degrees, 12 at 25 degrees** (exact 31.9, 17.1, 11.2, rounded up).
> - A larger pressure angle, a shorter addendum or a **profile shift** $x=(17-N)/17$ (20 degrees; $x=0.176$ for $N=14$) lowers the minimum.
> - Reviewers: 20 degree full-depth teeth give greater capacity and **less interference trouble** than 14.5 degrees. *(Khurmi and Gupta, Ch. 12)*

> [!example] Worked Example 6. Interference checks
> (a) Smallest 20 degree full-depth pinion against a rack, and against a gear of ratio 3. (b) Largest gear for a 13-tooth pinion. (c) Does the pair of Example 1 interfere? (d) A 16-tooth, 20 degree pinion drives an 80-tooth gear (Faires No. 655, limit $N<18$): interference? *(Faires, Solutions, No. 655, PDF pp. 679-680)*
>
> **Basis.** $\sin^220^\circ=0.116978$, $k=1$.
>
> **Step 1. (a)** Rack: $N_{\min}=2/0.116978=17.10$, so 18 teeth. Ratio 3:
> $N_{p,\min}=\dfrac{2}{(1+6)(0.116978)}\left[3+\sqrt{9+7(0.116978)}\right]=2.4425(6.1334)=14.98$, so 15 teeth
>
> **Step 2. (b) Largest gear for $N_p=13$.**
> $N_{g,\max}=\dfrac{13^2(0.116978)-4}{4-2(13)(0.116978)}=\dfrac{19.769-4}{4-3.0414}=16.45$, so **16 teeth**
>
> **Step 3. (c) Example 1 pair.**
> $r_{b2}^2+C^2\sin^2\phi=70.477^2+(120\sin20^\circ)^2=4967.0+1684.5=6651.5\Rightarrow\sqrt{\ }=81.56\ \text{mm}\ \ge r_{a2}=80$ mm
> $r_{b1}^2+C^2\sin^2\phi=42.286^2+1684.5=3472.6\Rightarrow\sqrt{\ }=58.93\ \text{mm}\ \ge r_{a1}=50$ mm
> No interference at either gear.
>
> **Step 4. (d)** $16<17.10$ and $16<18$: the pinion is undercut, slightly. A profile shift $x=(17-16)/17=0.059$ would cure it.
>
> > [!success] Answer
> > (a) 18 teeth on a rack, 15 teeth with a gear of ratio 3. (b) 16 teeth. (c) No interference. (d) Yes: interference at the pinion, as Faires states.

> [!note] What the board tests
> A "minimum teeth" question gives the pressure angle and wants the rack limit (**17 or 18** at 20 degrees, **32** at 14.5). With a gear ratio use the ratio formula: 12.3 at $m_G=1$, 15.0 at 3, 16.4 at 10; the value approaches the rack limit.

---

## 7. Helical gears

### 7.1 Geometry

A **helical gear** has teeth cut along a helix on the pitch cylinder, so contact is a slanted line that builds gradually: quieter, smoother, higher contact ratio, with an axial thrust *(forces: [[Helical, Bevel and Worm Gears]])*. Parallel shafts need the **same helix angle $\psi$ and opposite hands**.

![[8.4-09-helical-geometry.png|700]]
*Left: pitch cylinder rolled flat, with transverse pitch p_t, normal pitch p_n and axial pitch p_x. Right: crossed helical gears. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

> [!info] Transverse, normal and axial quantities
> A helical gear has **transverse** (plane of rotation, $t$) and **normal** (perpendicular to the tooth, the cutter plane, $n$) pitches and pressure angles; cutters are specified in the normal system.
>
> $$p_n=p_t\cos\psi,\qquad P_t=P_n\cos\psi,\qquad m_t=\frac{m_n}{\cos\psi},\qquad \tan\phi_t=\frac{\tan\phi_n}{\cos\psi}$$
> $$d=\frac{N}{P_t}=\frac{N}{P_n\cos\psi}=\frac{N\,m_n}{\cos\psi},\qquad p_x=\frac{p_t}{\tan\psi}=\frac{p_n}{\sin\psi}$$
> $$C=\frac{d_1+d_2}{2}=\frac{N_1+N_2}{2P_n\cos\psi}$$
>
> *(Khurmi and Gupta, Ch. 12; Norton, Ch. 9)*

The **center distance of a helical pair can be changed through $\psi$** with the same cutter and tooth numbers; the velocity ratio stays $N_2/N_1$. The **formative number of teeth** $N'=N/\cos^3\psi$ governs undercutting and the Lewis form factor ([[Helical, Bevel and Worm Gears]]): at $\psi=30^\circ$, 14 teeth act as $N'=21.6$. The **contact ratio** adds an **axial part** from the face width $F$ to the transverse part of Section 4:

$$m_F=\frac{F}{p_x}=\frac{F\sin\psi}{\pi m_n},\qquad m_{c,\text{total}}=m_t+m_F$$

For $F=40$ mm, $m_n=3$ mm and $\psi=20^\circ$, $m_F=40\sin20^\circ/(3\pi)=1.45$.

> [!tip] Quick fact
> Helix angle: **15 to 25 degrees** for single helical gears, **30 to 45 degrees** for herringbone gears (opposite hands cancel the thrust $W_t\tan\psi$). *(Khurmi and Gupta, Ch. 12)*

### 7.2 Crossed helical gears

Two helical gears of the **same hand** drive skew shafts with $\Sigma=\psi_1+\psi_2$; contact is a point, so capacity and efficiency are low. With a common normal pitch, $d_i=N_i/(P_n\cos\psi_i)$, $C=\tfrac12(d_1+d_2)$, and the **velocity ratio is still $N_2/N_1$** (not $d_2/d_1$).

> [!example] Worked Example 7. Francis Nos. 38 and 39, helical pair
> A 19-tooth pinion drives a 57-tooth parallel helical gear; $\psi=20^\circ$ LH, $\phi_n=14.5^\circ$, $P_{dn}=10$; 50 hp at 1750 rpm. No. 38: center distance, (a) 2.02 in, (b) 6.06, (c) 4.04, (d) 2.06; key (c). No. 39: separating force, (a) 648.66 lb, (b) 490.56, (c) 486.66, (d) 590.46; printed key (c). *(Francis, MDSP Practice Problems 1, Nos. 38, 39)*
>
> **Basis.** Normal system given; the separating force is the radial component $W_r=W_t\tan\phi_t$. Strength is not asked.[^francis-39]
>
> **Step 1. Transverse diametral pitch and diameters.**
> $P_t=P_n\cos\psi=10\cos20^\circ=9.3969\ \text{teeth/in}$
> $d_1=N_1/P_t=19/9.3969=2.0219\ \text{in}$
> $d_2=57/9.3969=6.0658\ \text{in}$
>
> **Step 2. Center distance (No. 38).**
> $C=(d_1+d_2)/2=(2.0219+6.0658)/2=4.0439\ \text{in}$
>
> **Step 3. Pitch-line speed and tangential load.**
> $v=\pi d_1n/12=\pi(2.0219)(1750)/12=926.35\ \text{fpm}$
> $W_t=33{,}000\,\text{hp}/v=33{,}000(50)/926.35=1781.2\ \text{lb}$
>
> **Step 4. Transverse pressure angle and separating force (No. 39).**
> $\tan\phi_t=\tan14.5^\circ/\cos20^\circ=0.25862/0.93969=0.27522\Rightarrow\phi_t=15.39^\circ$
> $W_r=W_t\tan\phi_t=1781.2(0.27522)=490.2\ \text{lb}$
>
> **Step 5.** Axial thrust $W_t\tan\psi=648.3$ lb (the 648.66 lb option); $p_x=\pi/(9.3969\tan20^\circ)=0.9185$ in; $N_1'=19/\cos^320^\circ=22.9$.
>
> > [!success] Answer
> > $C=4.04$ in, **(c)**. $W_r=490$ lb, which matches **(b)** 490.56; the printed key (c) 486.66 is not reproduced (footnote).

> [!example] Worked Example 8. Faires Nos. 710 and 712, crossed helical gears
> No. 710: right-angle shafts, $N_1=20$, $N_2=40$, $P_{dn}=10$, $\psi_1=\psi_2=45^\circ$; center distance? No. 712: $N_1=20$, $N_2=60$, $P_{dn}=10$, $C=6$ in; helix angles? *(Faires, Solutions, Nos. 710, 712, PDF pp. 704-705)*
>
> **Basis.** $d_i=N_i/(P_{dn}\cos\psi_i)$, $\psi_1+\psi_2=90^\circ$.
>
> **Step 1. (No. 710)** $d_1=2.828$ in, $d_2=5.657$ in, $C=4.243$ in.
>
> **Step 2. (No. 712) Condition on the angles.** With $\psi_2=90^\circ-\psi_1$, $\cos\psi_2=\sin\psi_1$:
> $2C=\dfrac{N_1}{P_{dn}\cos\psi_1}+\dfrac{N_2}{P_{dn}\sin\psi_1}\Rightarrow 12=\dfrac{2}{\cos\psi_1}+\dfrac{6}{\sin\psi_1}$
>
> **Step 3.** Bisection on $2/\cos\psi_1+6/\sin\psi_1-12=0$ gives two roots: $\psi_1=39.65^\circ$, $\psi_2=50.35^\circ$, and $\psi_1=68.96^\circ$, $\psi_2=21.04^\circ$; both give $C=6.000$ in.
>
> > [!success] Answer
> > No. 710: $C=4.24$ in. No. 712: $39.65^\circ$ and $50.35^\circ$ (Faires' trial solution), or $68.96^\circ$ and $21.04^\circ$.[^faires-710]

---

## 8. Bevel gears

### 8.1 Pitch cones and pitch angles

**Bevel gears** connect **intersecting** shafts; the pitch surfaces are **cones** with a common apex. The pitch angles $\gamma$ (pinion) and $\Gamma$ (gear) add to the shaft angle, $\Sigma=\gamma+\Gamma$, and equal speed at the common element gives $r_1\omega_1=r_2\omega_2$ with $r_1=A_0\sin\gamma$, $r_2=A_0\sin\Gamma$ ($A_0$ is the **cone distance**).

![[8.4-10-bevel-pitch-cones.png|640]]
*Pitch cones of a 90 degree bevel pair, Np = 16, Ng = 40, Pd = 5 (A0 = 4.31 in); tooth depth drawn tripled. Norton, Ch. 9; Khurmi and Gupta, Ch. 12.*

$$\frac{\omega_1}{\omega_2}=\frac{N_2}{N_1}=\frac{\sin\Gamma}{\sin\gamma},\qquad \tan\gamma=\frac{\sin\Sigma}{N_2/N_1+\cos\Sigma},\qquad \tan\Gamma=\frac{\sin\Sigma}{N_1/N_2+\cos\Sigma}$$

At $\Sigma=90^\circ$: $\tan\gamma=N_1/N_2$, $\Gamma=90^\circ-\gamma$, and $A_0=d_2/(2\sin\Gamma)=d_1/(2\sin\gamma)$. **Miter gears** are equal bevel gears ($45^\circ$ each at 90 degrees).

> [!info] Bevel gear terms
> - **Face angle** $\gamma_o=\gamma+\delta_a$; **root angle** $\gamma_R=\gamma-\delta_f$; **addendum angle** $\delta_a=\arctan(a/A_0)$, the angle between an element of the **pitch cone** and an element of the **face cone**; **dedendum angle** $\delta_f=\arctan(b/A_0)$ between the pitch cone and the root cone.
> - **Back cone:** perpendicular to the pitch cone at the large end; the tooth form is that of a spur gear of the back-cone radius (**Tredgold**), so the **formative teeth** are $N'=N/\cos\gamma$. **Face width** $F$ is limited to about $A_0/3$.
> - **Spiral bevel** (curved oblique teeth, spiral angle about 35 degrees, above about 1000 fpm), **Zerol** (curved, zero spiral), **hypoid** (offset pinion axis).
>
> *(Khurmi and Gupta, Ch. 12; Norton, Ch. 9)*

> [!tip] Quick fact
> At 90 degrees the **pinion pitch angle** is $\arctan(N_1/N_2)$, not $\arctan(N_2/N_1)$. Francis No. 46: the angle between a pitch-cone element and a face-cone element is the **addendum angle**.

> [!example] Worked Example 9. Bevel pitch angles and cone geometry
> (a) Francis No. 44: a 14-tooth, $P_d=6$ straight bevel pinion drives a 42-tooth gear at right angles; pinion pitch angle? (a) 18.4, (b) 20, (c) 14.5, (d) 20.5 degrees; printed key (c). (b) A 20-tooth pinion drives a 50-tooth gear at $\Sigma=60^\circ$: both pitch angles. (c) For the figure pair ($N_p=16$, $N_g=40$, $P_d=5$): $A_0$, $\delta_a$, $\delta_f$, pinion face and root angles. *(Francis, MDSP Practice Problems 1, No. 44, 46)*
>
> **Basis.** Full-depth teeth, $a=1/P_d$, $b=1.25/P_d$.[^francis-44]
>
> **Step 1. (a) Pinion pitch angle.**
> $\gamma=\arctan(N_1/N_2)=\arctan(14/42)=\arctan(0.33333)=18.43^\circ$
>
> **Step 2. (b) Shaft angle 60 degrees.**
> $\tan\gamma=\dfrac{\sin60^\circ}{50/20+\cos60^\circ}=\dfrac{0.86603}{3.0}=0.28868\Rightarrow\gamma=16.10^\circ$
> $\Gamma=\Sigma-\gamma=60^\circ-16.10^\circ=43.90^\circ$
>
> **Step 3. (c) Cone geometry.**
> $\gamma=\arctan(16/40)=21.80^\circ$, $\Gamma=68.20^\circ$, $d_1=3.200$ in, $d_2=8.000$ in
> $A_0=d_2/(2\sin\Gamma)=8/(2\cdot0.92848)=4.308\ \text{in}$
> $\delta_a=\arctan(0.2/4.308)=2.66^\circ$, $\delta_f=\arctan(0.25/4.308)=3.32^\circ$
> Pinion face angle $=21.80+2.66=24.46^\circ$; root angle $=21.80-3.32=18.48^\circ$
>
> > [!success] Answer
> > (a) $18.43^\circ$, option **(a)**; the printed key (c) is wrong. (b) $16.10^\circ$ and $43.90^\circ$. (c) $A_0=4.31$ in, $\delta_a=2.66^\circ$, $\delta_f=3.32^\circ$, face angle $24.46^\circ$, root angle $18.48^\circ$.

---

## 9. Worm gearing

### 9.1 Geometry and velocity ratio

A **worm** is a screw of one or more threads (starts) meshing with a **worm gear** on a perpendicular skew shaft; an axial section of the worm is a rack.

![[8.4-11-worm-geometry.png|760]]
*Left: axial section, axial pitch 25 mm, gear of 48 teeth (Francis No. 40). Right: the lead triangle that defines the lead angle. Norton, Ch. 9; Khurmi and Gupta, Ch. 13.*

> [!info] Worm terms
> - **Axial pitch** $p_x$: thread spacing along the axis; it equals the **circular pitch of the gear**.
> - **Lead** $L=N_tp_x$: advance per revolution ($N_t$ threads).
> - **Lead angle** $\lambda$: $\tan\lambda=L/(\pi d_w)$, measured from a plane perpendicular to the axis; on 90-degree shafts the **gear helix angle equals $\lambda$**.
> - **Normal pitch** $p_n=p_x\cos\lambda$, measured perpendicular to the teeth.
> - **Velocity ratio** $=N_g/N_t$, **not** $d_g/d_w$.
>
> *(Khurmi and Gupta, Ch. 13)*

$$d_g=\frac{N_gp_x}{\pi},\qquad C=\frac{d_w+d_g}{2},\qquad \frac{n_w}{n_g}=\frac{N_g}{N_t}$$

> [!tip] Quick fact
> A single-thread worm gives the **largest ratio in the least space** (ratio $=N_g$) at low efficiency; more threads raise $\lambda$ and the efficiency.

### 9.2 Efficiency and self-locking

With coefficient of friction $f$ and normal pressure angle $\phi_n$, the worm and gear tangential loads satisfy $W_{wt}=W_{gt}\dfrac{\cos\phi_n\sin\lambda+f\cos\lambda}{\cos\phi_n\cos\lambda-f\sin\lambda}$, and the efficiency is

$$e=\frac{\tan\lambda\,(\cos\phi_n-f\tan\lambda)}{\cos\phi_n\tan\lambda+f}$$

![[8.4-12-worm-efficiency.png|560]]
*Worm efficiency against lead angle at 20 degrees normal pressure angle, with the Francis and Faires examples marked. Computed from the relation above.*

Efficiency rises steeply with $\lambda$ and flattens above about 20 to 25 degrees; it falls as $f$ rises. If $\tan\lambda\le f/\cos\phi_n$ (static $f$) the gear **cannot drive the worm backward**: the pair is **self-locking**, which suits hoists but caps the efficiency near 50 percent. The heat $(1-e)\times$ input frequently sets the rating *([[Helical, Bevel and Worm Gears]])*.

> [!example] Worked Example 10. Francis Nos. 40 to 43, single-thread worm
> A single-thread worm, 2.25 kW at 650 rpm, drives a 48-tooth gear; $p_x=25$ mm, $\phi_n=14.5^\circ$, $d_w=100$ mm, $f=0.085$. No. 40: center distance (a) 241 mm, key (a). No. 41: worm tangential load, key (c) 662 N. No. 42: gear tangential load (a) 3927.5 N, key (a). No. 43: efficiency (a) 74.12 %, (b) 72.14, (c) 47.12, (d) 42.71; key (c). *(Francis, MDSP Practice Problems 1, Nos. 40 to 43)*
>
> **Basis.** $N_t=1$; the worm drives the gear; loads from the relation of Section 9.2.[^francis-42]
>
> **Step 1. Gear diameter and center distance (No. 40).**
> $d_g=N_gp_x/\pi=48(25)/\pi=381.97\ \text{mm}$
> $C=(100+381.97)/2=240.99\ \text{mm}$
>
> **Step 2. Lead angle.**
> $L=N_tp_x=25\ \text{mm}$
> $\lambda=\arctan[25/(\pi\cdot100)]=\arctan(0.07958)=4.55^\circ$
>
> **Step 3. Worm tangential load (No. 41).**
> $v_w=\pi d_wn/60=\pi(0.100)(650)/60=3.4034\ \text{m/s}$
> $W_{wt}=P/v_w=2250/3.4034=661.1\ \text{N}\approx662\ \text{N}$
>
> **Step 4. Gear tangential load (No. 42).**
> $W_{gt}=W_{wt}\dfrac{\cos\phi_n\cos\lambda-f\sin\lambda}{\cos\phi_n\sin\lambda+f\cos\lambda}=662\dfrac{0.96815(0.99685)-0.085(0.07932)}{0.96815(0.07932)+0.085(0.99685)}$
> $W_{gt}=662\dfrac{0.96510-0.00674}{0.07679+0.08473}=662(5.9327)=3927.6\ \text{N}$
>
> **Step 5. Efficiency (No. 43).**
> $e=\tan\lambda\dfrac{\cos\phi_n-f\tan\lambda}{\cos\phi_n\tan\lambda+f}=0.07958\dfrac{0.96815-0.00676}{0.07705+0.085}=0.4721$
> Self-locking limit $\arctan(f/\cos\phi_n)=5.02^\circ>\lambda$: self-locking if this $f$ holds at rest.
>
> > [!success] Answer
> > $C=241$ mm (a). $W_{wt}=662$ N (c). $W_{gt}=3927.6$ N (a). $e=47.2\%$, option (c) 47.12 %. Velocity ratio 48:1; output speed $650/48=13.54$ rpm.

> [!example] Worked Example 11. Faires No. 804, four-thread worm
> A 4-thread worm takes 21 hp at 1750 rpm, $e=90\%$, $D_w=2\tfrac14$ in, $D_g=14$ in, $N_g=44$, $\phi_n=25^\circ$. Find $\lambda$, the implied $f$, the tangential forces, the separating force and the thrusts. *(Faires, Solutions, No. 804, PDF pp. 740-741)*
>
> **Step 1. Lead angle from the velocity ratio.**
> $\tan\lambda=\dfrac{N_t\,D_g}{N_g\,D_w}=\dfrac{4(14)}{44(2.25)}=0.56566\Rightarrow\lambda=29.49^\circ$
>
> **Step 2. Friction coefficient from the efficiency.** Solving $0.90=\tan\lambda\dfrac{\cos25^\circ-f\tan\lambda}{\cos25^\circ\tan\lambda+f}$ gives $f=0.0420$.
>
> **Step 3. Gear speed, power out and loads.**
> $n_g=n_wN_t/N_g=1750(4)/44=159.09\ \text{rpm}$; $v_g=\pi(14)(159.09)/12=583.1$ fpm
> $\text{hp}_{\text{out}}=0.90(21)=18.9$ hp
> $W_{gt}=33{,}000(18.9)/583.1=1069.6\ \text{lb}$
> $v_w=\pi(2.25)(1750)/12=1030.8$ fpm; $W_{wt}=33{,}000(21)/1030.8=672.3\ \text{lb}$
>
> **Step 4. Load relation and separating force.** The relation of Section 9.2 returns $W_{wt}=672.3$ lb (agrees), and
> $S=\dfrac{W_{gt}\sin\phi_n}{\cos\phi_n\cos\lambda-f\sin\lambda}=588.5\ \text{lb}$
>
> > [!success] Answer
> > $\lambda=29.5^\circ$, $f=0.042$, $W_{gt}=1070$ lb, $W_{wt}=672$ lb, $S=589$ lb; end thrust 1070 lb on the worm shaft and 672 lb on the gear shaft.

---

## 10. Simple, compound and reverted gear trains

### 10.1 Train value

In a train with fixed axes the **train value** is

$$e=\frac{\omega_{\text{out}}}{\omega_{\text{in}}}=\frac{n_{\text{out}}}{n_{\text{in}}}=\pm\frac{\text{product of driving tooth numbers}}{\text{product of driven tooth numbers}}$$

Tooth numbers are used because every mesh has equal circular pitch. The sign is $(-1)^k$ for $k$ **external** meshes; an **internal** mesh does not reverse the sense. The **speed ratio** is $1/|e|$. *(Khurmi and Gupta, Ch. 13; Norton, Ch. 9)*

> [!tip] Quick fact
> - An **idler** leaves the ratio unchanged (its teeth cancel) and only reverses the direction or bridges a center distance.
> - A **simple train** has one gear per shaft; a **compound train** has two or more gears fixed on an intermediate shaft; a **reverted train** is compound with **coaxial first and last shafts**.
> - Limit on one pair: a ratio of about **6 to 8** for spur gears; larger overall ratios use compound stages. In an automotive gear box in **top gear** the primary and main shafts are coupled directly (ratio 1:1); lower gears multiply torque in proportion to the speed reduction.

![[8.4-13-simple-train-idler.png|520]]
*Simple train with an idler; its tooth number does not enter the ratio. Khurmi and Gupta, Ch. 13.*

![[8.4-14-compound-and-reverted-trains.png|760]]
*Left: compound train of Example 12, e = 1/9. Right: reverted train, gears 1 and 4 on one axis. Heights are proportional to pitch diameters. Khurmi and Gupta, Ch. 13; Norton, Ch. 9.*

### 10.2 The reverted train condition

Coaxial input and output need equal stage center distances:

$$m_{12}\,(N_1+N_2)=m_{34}\,(N_3+N_4)\qquad\left(\text{equal modules: }N_1+N_2=N_3+N_4\right)$$

> [!example] Worked Example 12. Simple, compound and reverted trains
> (a) A 16T pinion at 1440 rpm drives a 64T gear through a 24T idler: speed and sense. (b) Gear 1 (20T) drives gear 2 (60T); gear 3 (24T) on the same shaft drives gear 4 (72T); input 1200 rpm: $e$ and the output. (c) A reverted train with stage 12 at $m=4$ mm (20T, 60T) and stage 34 at $m=5$ mm, ratio 1:3: $N_3$, $N_4$, $C$. *(Own numbers on the relations of Section 10; compare Francis Nos. 45 and 47.)*[^francis-45]
>
> **Basis.** External meshes; $e=\pm\prod N_{\text{driver}}/\prod N_{\text{driven}}$.
>
> **Step 1. (a)** $e=(-16/24)(-24/64)=+0.2500$; $n_3=1440(0.25)=360$ rpm, same sense as the pinion (the idler turns 960 rpm the other way).
>
> **Step 2. (b)** $e=+\dfrac{N_1N_3}{N_2N_4}=\dfrac{20(24)}{60(72)}=\dfrac19$ (two external meshes, same sense); $n_2=n_3=400$ rpm; $n_4=400(24/72)=133.33$ rpm.
>
> **Step 3. (c)** $C=4(20+60)/2=160$ mm; $N_3+N_4=2(160)/5=64$, $N_4=3N_3$, so $N_3=16$, $N_4=48$; $e=\dfrac{20(16)}{60(48)}=\dfrac19$.
>
> > [!success] Answer
> > (a) 360 rpm, same sense. (b) $e=1/9$, 133.3 rpm, same sense. (c) $N_3=16$, $N_4=48$, $C=160$ mm.

---

## 11. Epicyclic gear trains

### 11.1 Description

In an **epicyclic** (planetary) train the planet gears are carried on an **arm** (carrier) that turns about the axis of the **sun** and **ring** (annulus) gears, so the planets spin while they orbit. The result is a **large ratio in a small coaxial package** with several planets sharing the load.

![[8.4-15-epicyclic-train.png|760]]
*Simple epicyclic train (sun 30T, planets 20T, ring 70T) and its tabular solution, sun input and ring fixed. Norton, Ch. 9; Khurmi and Gupta, Ch. 13.*

> [!info] Epicyclic terms
> - **Sun:** central external gear. **Ring (annulus):** internal gear. **Planets:** gears carried by the **arm** (carrier) that mesh with the sun and/or ring.
> - A simple epicyclic train has **two degrees of freedom** ([[Mechanisms, Linkages and Mobility]]); **fixing one member** makes it single-input, single-output. With none fixed (the differential) it sums two inputs.
> - **Coaxial condition** for sun, planet and ring: $N_R=N_S+2N_P$ (equal modules).
> - **Assembly condition** for $k$ equally spaced planets: $(N_S+N_R)/k$ must be an integer.
>
> *(Khurmi and Gupta, Ch. 13; Norton, Ch. 9)*

### 11.2 Tabular method

The method superposes two motions that together give the actual motion.

1. **Lock the arm** and turn the input gear $+1$; fill the other gears by the tooth ratios, and flip the sign at each external mesh.
2. **Add $x$** to every entry (the whole train turns with the arm, which now has $x$).
3. Set the fixed gear's total to zero, solve for $x$, and scale to the given input speed.

### 11.3 Formula (Willis, relative-velocity) method

Seen from the arm the train has fixed axes. For first gear $F$ and last gear $L$:

$$\frac{n_L-n_a}{n_F-n_a}=e_{\text{arm locked}}=\pm\frac{\prod N_{\text{driver}}}{\prod N_{\text{driven}}}$$

where $e_{\text{arm locked}}$ is the train value with the arm held still. With $L$ fixed, $n_a=n_F/(1-e_{\text{arm locked}})$.

> [!tip] Quick fact
> For the simple planetary train (sun $S$, ring $R$, planets $P$, arm $A$), with $e=-N_S/N_R$ when the arm is locked:
>
> | Fixed | Input | Output | Ratio |
> |---|---|---|---|
> | Ring | Sun | Arm | $n_A/n_S=N_S/(N_S+N_R)$ |
> | Sun | Ring | Arm | $n_A/n_R=N_R/(N_S+N_R)$ |
> | Arm | Sun | Ring | $n_R/n_S=-N_S/N_R$ (reverses) |

> The planet's speed relative to the arm follows the gear ratio; its absolute speed adds the arm speed.

> [!example] Worked Example 13. Planetary train, tabular and formula methods
> Sun 30T, planets 20T, ring 70T. (a) Ring fixed, sun at 1000 rpm: arm and planet speeds by the tabular method. (b) Sun fixed, ring at 600 rpm: arm and planet speeds by the formula method. *(Own numbers; the method is that of Khurmi and Gupta, Ch. 13.)*
>
> **Basis.** $N_R=N_S+2N_P=70$ (coaxial). Counterclockwise taken as positive.
>
> **Step 1. (a) Arm locked, sun +1.**
> Planet: $-N_S/N_P=-30/20=-1.5$
> Ring (internal mesh with the planet): $(-1.5)(N_P/N_R)=-1.5(20/70)=-0.42857$
>
> **Step 2. (a)** Ring total zero: $-0.42857+x=0$, $x=0.42857$ (arm). Sun $=1.42857$, planet $=-1.07143$. Scale by $1000/1.42857=700$: arm $300$ rpm, planet $-750$ rpm. Check: $N_S/(N_S+N_R)=0.30$.
>
> **Step 3. (b)** $e_{\text{arm locked}}=-30/70=-0.42857$; $\dfrac{n_R-n_a}{0-n_a}=-0.42857$ gives $n_a=600/1.42857=420$ rpm (check $0.70\times600$).
>
> **Step 4. (b) Planet.** Relative to the arm the ring turns $600-420=180$ rpm, and an internal mesh keeps the sense: $n_P=420+180(70/20)=1050$ rpm. From the sun side: $420+(0-420)(-30/20)=1050$ rpm.
>
> > [!success] Answer
> > (a) Arm 300 rpm, planet $-750$ rpm. (b) Arm 420 rpm, planet 1050 rpm.

![[8.4-16-compound-epicyclic.png|640]]
*Compound epicyclic train of Example 14: sun A (fixed) meshes with planet B, planet C on the same shaft meshes with sun D. Module 1, radius = N/2, so r_A + r_B = r_D + r_C = 30. Norton, Ch. 9; Khurmi and Gupta, Ch. 13.*

> [!example] Worked Example 14. Compound epicyclic train
> In the figure, A (40T) is fixed, B (20T) and C (24T) form a compound planet, D (36T) is the output; the arm turns at 100 rpm. Speed of D? *(Own numbers; the form is the standard compound train of Khurmi and Gupta, Ch. 13.)*
>
> **Basis.** Coaxial: $40+20=36+24$ (equal modules).
>
> **Step 1.** Arm locked: A to B external, B and C on one shaft, C to D external: $e=+\dfrac{40(24)}{20(36)}=+1.3333$.
>
> **Step 2.** Formula method, A fixed: $\dfrac{n_D-n_a}{0-n_a}=1.3333$, so $n_D=n_a(1-1.3333)=-33.33$ rpm.
>
> **Step 3. Tabular check.** A $+1$: B $=-2$, C $=-2$, D $=+1.3333$; A total zero gives $x=-1$, D total $0.3333$, D/arm $=-0.3333$.
>
> > [!success] Answer
> > $n_D=-33.3$ rpm: D turns **opposite** to the arm at one third of the arm speed.

> [!example] Worked Example 15. Faires No. 666, planetary train and assembly
> Sun B and two planets C (20 teeth each), ring D (60 teeth, $P_d=10$), $n_B=1750$ rpm, D fixed. (a) Arm speed. (b) Pitch-line speed of tooth engagement in both meshes. (c) Tooth numbers for three planets 120 degrees apart. *(Faires, Solutions, No. 666, PDF pp. 689-690)*
>
> **Basis.** The speed of tooth engagement is the pitch-line speed **relative to the arm**.
>
> **Step 1. (a) Arm speed.**
> $e=-\dfrac{N_BN_C}{N_CN_D}=-\dfrac{20(20)}{20(60)}=-\dfrac13$
> $0=-\dfrac13(1750)+n_a\left(1+\dfrac13\right)\Rightarrow n_a=437.5$ rpm (check $0.25\times1750$).
>
> **Step 2. (b) Speed of tooth engagement.**
> B to C: $v=\pi d_B(n_B-n_a)/12=\pi(20/10)(1750-437.5)/12=687.2\ \text{fpm}$
> C to D: $v=\pi(60/10)(437.5)/12=687.2$ fpm. Both meshes engage at 687 fpm, against $\pi(2)(1750)/12=916$ fpm absolute at B.
>
> **Step 3. (c) Three planets.** Assembly needs $(N_B+N_D)/k$ to be an integer.
> $k=2$: $(20+60)/2=40$ (works). $k=3$: $80/3=26.67$ (does not).
> Keep $e=-1/3$ and $N_D=N_B+2N_C$ with $N_B=N_C=21$, $N_D=63$: $(21+63)/3=28$ works.[^faires-666]
>
> > [!success] Answer
> > (a) 437.5 rpm. (b) 687 fpm in both meshes. (c) $N_B+N_D$ divisible by 3, for example 21, 21, 63.

---

## 12. The automotive differential

In a turn the outer wheel travels farther and must turn faster; a solid axle would force slip. The **differential** is a bevel-gear epicyclic train in the carrier (cage) that carries the **ring gear** driven by the propeller-shaft pinion; **spider pinions** on the carrier mesh with two equal **side gears** on the axle shafts.

![[8.4-17-differential.png|760]]
*Left: bevel differential. Right: wheel speeds in a turn of radius R, track T. Norton, Ch. 9; Khurmi and Gupta, Ch. 13.*

With the carrier as arm and the side gears as first and last, $e_{\text{arm locked}}=-1$ (equal side gears), and Willis gives

$$\frac{n_R-n_c}{n_L-n_c}=-1\ \Rightarrow\ n_L+n_R=2n_c$$

so the **carrier speed is the mean of the axle speeds**; in a straight line the spider pinions do not spin. In a turn of radius $R$ (to the axle center), track $T$, speeds follow the path radii:

$$n_o=n_c\left(1+\frac{T}{2R}\right),\qquad n_i=n_c\left(1-\frac{T}{2R}\right),\qquad \frac{n_o}{n_i}=\frac{R+T/2}{R-T/2}$$

> [!tip] Quick fact
> - The ordinary differential **divides torque equally**, $T_c/2$ each; a wheel on ice limits both and spins at **twice the carrier speed** while the other stands still. A **limited-slip** unit adds friction clutches.
> - The **final drive** ratio is ring-gear teeth over drive-pinion teeth.

> [!example] Worked Example 16. Differential in a turn
> Final drive 41:11, propeller shaft 3000 rpm, track 1.5 m, tire diameter 0.65 m, turn radius 10 m to the axle center. Find the carrier speed, the wheel speeds in the turn, and the speeds with one wheel held stationary. *(Own numbers; relations of Section 12.)*
>
> **Step 1. Carrier speed and straight-line road speed.**
> $n_c=3000/(41/11)=804.88\ \text{rpm}$
> $v=\pi(0.65)(804.88)/60=27.39\ \text{m/s}=98.6\ \text{km/h}$
>
> **Step 2. Wheel speeds in the turn.**
> $n_o=804.88\left(1+\dfrac{0.75}{10}\right)=865.24\ \text{rpm}$
> $n_i=804.88\left(1-\dfrac{0.75}{10}\right)=744.51\ \text{rpm}$
> Check: $n_o+n_i=1609.76=2n_c$.
>
> **Step 3. One wheel stationary.** $n_{\text{free}}=2n_c-0=1609.76$ rpm
>
> > [!success] Answer
> > Carrier 804.9 rpm (98.6 km/h straight). Turn: outer 865.2 rpm, inner 744.5 rpm. One wheel stationary: the other turns at 1609.8 rpm.

---

## 13. Self-checks

> [!question]- 1. A 20 degree gear pair is mounted 1 mm farther apart than standard. What stays the same and what changes?
> > [!success]- Answer
> > The velocity ratio, which equals the base-radius ratio. The pressure angle rises ($\cos\phi'=C\cos\phi/C'$), backlash grows by about $2\Delta C\tan\phi=0.73$ mm, and the contact ratio falls.

> [!question]- 2. Why does the involute satisfy the fundamental law at every contact point?
> > [!success]- Answer
> > The normal to an involute is tangent to its base circle, so the common normal is always the fixed common tangent of the two base circles, which cuts the line of centers at one point.

> [!question]- 3. A 15-tooth 20 degree full-depth pinion drives a 60-tooth gear. Does it interfere? And with a 12-tooth pinion?
> > [!success]- Answer
> > For ratio 4 the minimum is about 15.4 teeth, so 15 teeth is marginal (slight undercut) and 12 interferes seriously. A 15-tooth pinion can drive at most 45 teeth, so 60 is beyond it.

> [!question]- 4. Does the velocity ratio of a worm drive follow $N_g/N_t$ or $d_g/d_w$?
> > [!success]- Answer
> > $N_g/N_t$; the worm diameter is free of the thread count. In Francis No. 40, $N_g/N_t=48$ while $d_g/d_w=3.82$.

> [!question]- 5. A 15-tooth bevel pinion drives a 30-tooth gear at 90 degrees. Pitch angles and pinion formative teeth?
> > [!success]- Answer
> > $\gamma=\arctan(15/30)=26.57^\circ$, $\Gamma=63.43^\circ$, $N_p'=15/\cos26.57^\circ=16.8$.

> [!question]- 6. Ring held, sun driving: what is the arm's sense, and why is the ratio always above 1?
> > [!success]- Answer
> > The arm turns with the sun at $N_S/(N_S+N_R)<1$ of its speed (planets turn the other way), so the ratio $1+N_R/N_S$ exceeds 1. A differential with carrier at 500 rpm and one axle stopped drives the other at $2n_c=1000$ rpm.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Gear items in the Machine Design 2 bank are mostly **definitions** (addendum, clearance, backlash, base circle, arc of approach, pitch cone, back cone, face angle, normal pitch), **one-line geometry** (diameters, center distance, circular pitch) and **ratio problems** (idlers, compound and planetary trains, bevel pitch angles, worm ratio). Load problems with horsepower belong to [[Spur Gears]] and [[Helical, Bevel and Worm Gears]]. The Machine Elements bank touches gears only through the higher pair, the gear box and the differential. English units ($P_d$, inches, hp) and SI (module, mm, kW) are mixed.

### Pattern 1. Spur geometry, center distance and simple-pair speed

**Spot it.** "N teeth, module (or $P_d$) ...; find pitch or outside diameter, circular pitch, center distance, teeth or output speed."

**3-Minute Steps.**
1. $d=mN$ (or $N/P_d$); $d_a=d+2m$; $p=\pi m=\pi/P_d$; $m=25.4/P_d$.
2. $C=(d_1+d_2)/2$ (internal: $(d_g-d_p)/2$); $N_1+N_2=2C/m$.
3. $n_2=n_1N_1/N_2$; full depth: $a=m$, $b=1.25m$, $c=0.25m$.

**Traps and conventions.** $P_d$ is teeth per inch of diameter; a bare "pitch of 3" in English units is $P_d=3$ and circular pitch is the arc $\pi/3$ in. The 14.5 degree composite system has whole depth $2.157/P_d$. Ratios use teeth, never diameters.

**Sanity check.** $m=6$, $N=28$: $d=168$, $d_a=180$, $d_f=153$ mm; $m=3$, 20/55 teeth: $C=112.5$ mm and 1750 rpm in gives 636.4 rpm out.

### Pattern 2. Contact ratio and center-distance change

**Spot it.** "Length of the path of contact, arc of approach, contact ratio" or "gears mounted ... mm farther apart; new pressure angle".

**3-Minute Steps.**
1. $r=mN/2$, $r_b=r\cos\phi$, $r_a=r+m$; $\overline{AB}=\sqrt{r_{a1}^2-r_{b1}^2}+\sqrt{r_{a2}^2-r_{b2}^2}-C\sin\phi$.
2. $m_c=\overline{AB}/(\pi m\cos\phi)$; arc of contact $=\overline{AB}/\cos\phi$.
3. New angle: $C'=C\pm\Delta C$, $\cos\phi'=(r_{b1}+r_{b2})/C'$.

**Traps and conventions.** $m_c$ is over the **base** pitch. Base **diameters** are halved before summing. Reviewers want $m_c\ge1.4$.[^contact-limit] A larger $C'$ raises $\phi'$ and lowers $m_c$; the ratio does not change.

**Sanity check.** 18/30 teeth, $m=5$: $m_c=1.59$ (typical range 1.4 to 1.8); +5 mm on 383 mm moves 20 degrees to 21.9 degrees.

### Pattern 3. Interference and minimum teeth

**Spot it.** "Least teeth to avoid undercutting"; "largest gear a 13-tooth pinion can drive".

**3-Minute Steps.**
1. Rack: $N_{\min}=2/\sin^2\phi$: **18 at 20 degrees (17.1 exact), 32 at 14.5 degrees**.
2. Gear ratio $m_G$: use the ratio formula of Section 6.2; largest gear $N_{g,\max}=(N_p^2\sin^2\phi-4)/(4-2N_p\sin^2\phi)$.

**Traps and conventions.** Round up. Stub teeth ($a=0.8m$) lower the 20 degree limit to 14.[^teeth-18]

**Sanity check.** 13, 14, 15, 16 teeth mesh with at most 16, 26, 45, 101 teeth.

### Pattern 4. Helical, crossed-helical and bevel angles

**Spot it.** "Helical gear N teeth, $\psi$, normal $P_d$; find diameter, center distance, transverse angle" or "bevel pinion N1 drives N2 at shaft angle $\Sigma$; find pitch angles".

**3-Minute Steps.**
1. Helical: $P_t=P_n\cos\psi$, $d=N/P_t$, $\tan\phi_t=\tan\phi_n/\cos\psi$, $p_x=p_t/\tan\psi$. Crossed: $\psi_1+\psi_2=\Sigma$.
2. Bevel: $\Sigma=90^\circ$, $\gamma=\arctan(N_1/N_2)$; any $\Sigma$: $\gamma=\arctan[\sin\Sigma/(N_2/N_1+\cos\Sigma)]$, $\Gamma=\Sigma-\gamma$.

**Traps and conventions.** Cutter data are normal, diameters use the transverse pitch. Parallel helical gears: equal $\psi$, opposite hands. The pinion cone angle is the **small** one. Face, root, addendum and back angles are different quantities.

**Sanity check.** $P_n=8$, $N=24$, $\psi=25^\circ$: $d=3.310$ in, $\phi_t=21.88^\circ$. Bevel 20/48 at 90 and 75 degrees: 22.62/67.38 and 19.97/55.03 degrees (they add to $\Sigma$).

### Pattern 5. Worm gearing

**Spot it.** "A worm of N threads, pitch (lead), diameter D drives a gear of Ng teeth; find ratio, lead angle, center distance, efficiency."

**3-Minute Steps.**
1. Ratio $N_g/N_t$; $d_g=N_gp_x/\pi$; $C=(d_w+d_g)/2$; $L=N_tp_x$; $\tan\lambda=L/(\pi d_w)$.
2. $e=\tan\lambda(\cos\phi_n-f\tan\lambda)/(\cos\phi_n\tan\lambda+f)$; self-locking if $\tan\lambda\le f/\cos\phi_n$.

**Traps and conventions.** "Pitch of the worm" may be axial pitch or lead (a double-threaded worm of pitch 0.75 in has lead 1.5 in). The ratio uses threads, not diameters.

**Sanity check.** 2 threads, $p_x=0.5$ in, $d_w=2$ in, $N_g=40$: ratio 20, $\lambda=9.04^\circ$, $d_g=6.366$ in, $C=4.183$ in, $e=74.3\%$ at $f=0.05$ and 20 degrees; not self-locking (limit 3.05 degrees).

### Pattern 6. Simple, compound and reverted trains

**Spot it.** "A drives B; C is on B's shaft and drives D; speed (and sense) of D"; "design a reverted train".

**3-Minute Steps.**
1. $e=(-1)^k\prod N_{\text{driver}}/\prod N_{\text{driven}}$, $k$ external meshes; $n_{\text{out}}=en_{\text{in}}$.
2. Reverted: $m_{12}(N_1+N_2)=m_{34}(N_3+N_4)$.

**Traps and conventions.** Gears on one shaft share one speed; internal meshes do not change the sign; an idler's teeth never enter $e$.

**Sanity check.** 18/54 then 20/60 at 1200 rpm: $e=1/9$, 133.3 rpm, same sense.

### Pattern 7. Epicyclic trains and the differential

**Spot it.** "The ring (or sun) is fixed ...; speed of the arm, planet or output gear"; "one wheel turns at ...; the other".

**3-Minute Steps.**
1. Arm locked, input $+1$: fill the row with the sign of each mesh; add $x$ to all; set the fixed gear's total to zero; scale to the input. Or Willis: $(n_L-n_a)/(n_F-n_a)=e_{\text{arm locked}}$.
2. Differential: $n_L+n_R=2n_c$; turn: $n_o/n_i=(R+T/2)/(R-T/2)$.

**Traps and conventions.** The ring mesh is internal (no reversal). The planet's absolute speed is its relative speed plus the arm speed. One wheel stopped means the other turns at twice the carrier speed.

**Sanity check.** Sun 24, planet 18, ring 60, sun 900 rpm, ring fixed: arm 257.1 rpm, planet $-600$ rpm, ratio $1+60/24=3.5$. Carrier 600 rpm with a left wheel at 450 rpm: right wheel 750 rpm.

---

## Appendix A. Formula sheet

**Law of gearing and spur geometry**

| Quantity | Relation | Notes |
|---|---|---|
| Velocity ratio | $\omega_1/\omega_2=N_2/N_1=r_2/r_1=r_{b2}/r_{b1}$ | $\omega$ in rad/s or rpm |
| Center distance | $C=r_1+r_2$ (external), $C=r_2-r_1$ (internal) | |
| Module, diametral, circular pitch | $m=d/N$, $P_d=N/d$, $p=\pi m=\pi/P_d$, $m=25.4/P_d$ | mm, teeth/in |
| Base circle, base pitch | $r_b=r\cos\phi$, $p_b=p\cos\phi$ | |
| Involute | $r=r_b/\cos\phi$, $\operatorname{inv}\phi=\tan\phi-\phi$ | radians |
| Outside, root diameter | $d_a=d+2a$, $d_f=d-2b$ | |
| Full-depth proportions | $a=m$, $b=1.25m$, $c=0.25m$, whole depth $2.25m$ | 20 degrees |
| Backlash from $\Delta C$ | $B\approx2\Delta C\tan\phi$ | |

**Contact and center distance**

| Quantity | Relation |
|---|---|
| Path of approach | $\overline{AP}=\sqrt{r_{a2}^2-r_{b2}^2}-r_{b2}\tan\phi$ |
| Path of recess | $\overline{PB}=\sqrt{r_{a1}^2-r_{b1}^2}-r_{b1}\tan\phi$ |
| Length of action | $\overline{AB}=\sqrt{r_{a1}^2-r_{b1}^2}+\sqrt{r_{a2}^2-r_{b2}^2}-C\sin\phi$ |
| Contact ratio | $m_c=\overline{AB}/(\pi m\cos\phi)$ |
| New pressure angle | $\cos\phi'=(r_{b1}+r_{b2})/C'$ |

**Interference**

| Quantity | Relation |
|---|---|
| Pinion on rack | $N_{\min}=2k/\sin^2\phi$ |
| Pinion with gear of ratio $m_G$ | $N_{p,\min}=\dfrac{2k}{(1+2m_G)\sin^2\phi}\left[m_G+\sqrt{m_G^2+(1+2m_G)\sin^2\phi}\right]$ |
| Largest gear | $N_{g,\max}=\dfrac{N_p^2\sin^2\phi-4k^2}{4k-2N_p\sin^2\phi}$ |
| No-interference condition | $r_{a2}^2\le r_{b2}^2+C^2\sin^2\phi$ |

**Helical, bevel, worm**

| Quantity | Relation |
|---|---|
| Helical pitches | $p_n=p_t\cos\psi$, $P_t=P_n\cos\psi$, $m_t=m_n/\cos\psi$ |
| Transverse pressure angle | $\tan\phi_t=\tan\phi_n/\cos\psi$ |
| Pitch diameter, center distance | $d=N/(P_n\cos\psi)$, $C=(N_1+N_2)/(2P_n\cos\psi)$ |
| Axial pitch, face contact ratio | $p_x=p_t/\tan\psi$, $m_F=F/p_x=F\sin\psi/(\pi m_n)$ |
| Formative teeth | helical $N'=N/\cos^3\psi$; bevel $N'=N/\cos\gamma$ |
| Crossed helical | $\Sigma=\psi_1+\psi_2$, $d_i=N_i/(P_n\cos\psi_i)$ |
| Bevel pitch angles | $\tan\gamma=\sin\Sigma/(N_2/N_1+\cos\Sigma)$, $\Gamma=\Sigma-\gamma$ |
| Cone distance, face, root angles | $A_0=d/(2\sin\gamma)$, $\gamma_o=\gamma+\arctan(a/A_0)$, $\gamma_R=\gamma-\arctan(b/A_0)$ |
| Worm lead, lead angle | $L=N_tp_x$, $\tan\lambda=L/(\pi d_w)$ |
| Worm gear diameter, ratio | $d_g=N_gp_x/\pi$, $N_g/N_t$ |
| Worm efficiency | $e=\tan\lambda(\cos\phi_n-f\tan\lambda)/(\cos\phi_n\tan\lambda+f)$ |
| Self-locking | $\tan\lambda\le f/\cos\phi_n$ |

**Trains**

| Quantity | Relation |
|---|---|
| Train value | $e=n_{\text{out}}/n_{\text{in}}=(-1)^k\prod N_{\text{driver}}/\prod N_{\text{driven}}$ |
| Reverted condition | $m_{12}(N_1+N_2)=m_{34}(N_3+N_4)$ |
| Willis | $(n_L-n_a)/(n_F-n_a)=e_{\text{arm locked}}$ |
| Planetary coaxial / assembly | $N_R=N_S+2N_P$; $(N_S+N_R)/k$ integer |
| Ring fixed / sun fixed | $n_a=n_SN_S/(N_S+N_R)$ / $n_a=n_RN_R/(N_S+N_R)$ |
| Differential | $n_L+n_R=2n_c$; $n_o/n_i=(R+T/2)/(R-T/2)$ |

## Appendix B. Board traps

1. **Module against diametral pitch.** $m=25.4/P_d$; a bare "3" is $P_d$ in English problems. Circular pitch is an arc, $\pi/P_d$.
2. **Pressure angle is the pitch-circle value** at the standard center distance only.
3. **Equal base pitch**, not just equal pitch, is the meshing condition.
4. **Base circle diameters to radii** before summing (Francis No. 36).
5. **Interference limits are rounded up** (17.1 to 18, 31.9 to 32); some texts quote 17.[^teeth-18]
6. **Contact ratio is over the base pitch**; reviewers want at least 1.4.[^contact-limit]
7. **Worm ratio is $N_g/N_t$**, and "pitch" may mean axial pitch or lead.
8. **Bevel pinion angle uses $N_1/N_2$**; for $\Sigma\ne90^\circ$ use the sine-cosine formula.
9. **Printed Francis keys** No. 36 (23.97), No. 39 (486.66) and No. 44 (14.5) are not reproduced.[^francis-36][^francis-39][^francis-44]
10. **Fixed gear in a planetary train:** its total is zero, not its arm-locked entry; the planet's absolute speed adds the arm.
11. **Internal mesh keeps the sense**, and an idler's teeth never enter the train value.
12. **Differential, one wheel stopped:** the other turns at twice the carrier speed.

## Appendix C. Source index

No kinematics-of-machinery textbook text was available in this work, so the theory is written from standard texts cited by chapter. Chapter numbers are those of the editions in common use and **page numbers were not checked**; no page citation is given for the textbooks. The Francis items are cited by problem number (the source file has no page numbers). The Faires solutions are cited by PDF page of the staged copy.

| Source | Used for | Section |
|---|---|---|
| Norton, *Design of Machinery*, gear train chapter (Ch. 9) | Fundamental law, involute, nomenclature, contact ratio, trains, epicyclic, differential | 1 to 6, 10 to 12 |
| Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*, gear chapters | Operating pressure angle, interference, helical, bevel and worm geometry | 5 to 9 |
| Myszka, *Machines and Mechanisms*, gears and gear trains | Gear types, train value, planetary trains | 1, 10, 11 |
| Khurmi and Gupta, *Theory of Machines*, toothed gearing and gear trains (Ch. 12, 13) | Board vocabulary (arcs of contact, pitch cone terms, worm terms), tabular and formula methods | 1 to 12 |
| Francis, MDSP Practice Problems 1, Nos. 36 to 47 | Worked Examples 2, 5, 7, 9, 10; Nos. 45 and 47 (figures missing) used for the train-value convention only | 3, 5, 7, 9, 10 |
| Faires, Solutions, PDF p. 679-680 (No. 655) | Interference check | 6 |
| Faires, Solutions, PDF p. 689-690 (No. 666) | Planetary train, speed of engagement, assembly | 11 |
| Faires, Solutions, PDF p. 704-705 (Nos. 710, 712) | Crossed helical gears | 7 |
| Faires, Solutions, PDF p. 717 (No. 757) | Bevel geometry, pitch angle of an 18/72 pair | 8 |
| Faires, Solutions, PDF p. 740-741 (No. 804) | Worm drive efficiency and forces | 9 |

Francis items not worked: Nos. 34 and 35 (flywheel) are in [[Force Analysis, Balancing and Flywheels]]; Nos. 48 to 52 (four-bar terms) are in [[Mechanisms, Linkages and Mobility]]; Nos. 57 to 59 are definitions of design and machine.

[^francis-36]: The key (c) 23.97 degrees is not reproduced. Base diameters 200 and 520 mm at 20 degrees give a standard center distance of 383.10 mm; adding 5 mm gives $\phi'=21.94^\circ$, nearest to option (d) 21.78. Subtracting 5 mm gives 17.80 degrees; reading the diameters as radii gives 21.00 or 18.94 degrees. Option (c) would need an increase of 10.87 mm. *(Francis, No. 36; recomputed)*

[^francis-37]: The data fit $P_d=3$: $t=p/2=13.30$ mm (13.2 given) and $2/P_d=16.93$ mm (16.95 given). The whole depth is not the modern $2.25/P_d=19.05$ mm, so the data follow an older tooth form; $p=\pi/3$ in $=26.60$ mm is unaffected. *(Francis, No. 37)*

[^francis-39]: $W_t\tan\phi_t=490.2$ lb; option (b) 490.56 lb agrees within 0.1 percent (the Machine Design 2 bank also gives 490.56). Option (a) 648.66 lb is the axial thrust $W_t\tan\psi=648.3$ lb. The printed key (c) 486.66 lb does not follow from the data. *(Francis, Nos. 38, 39)*

[^francis-44]: $\arctan(14/42)=18.43^\circ$, so option (a) 18.4 is correct and the printed key (c) 14.5 is wrong (14.5 degrees is a common pressure angle, not a pitch angle). *(Francis, No. 44)*

[^francis-42]: The printed 3927.5 N follows from the rounded worm load 662 N; unrounded 661.1 N gives 3922 N. No. 43: 47.2 percent against the printed 47.12. In No. 41 options (c) and (d) both read 662; the key is (c). *(Francis, Nos. 40 to 43)*

[^francis-45]: Nos. 45 and 47 refer to figures missing from the source file (keys 3/8; $-2/3$ and 40 rpm), so they cannot be re-solved. The No. 47 key is consistent with train value: $60(-2/3)=-40$ rpm. Example 12 uses its own numbers. *(Francis, Nos. 45, 47)*

[^faires-710]: Faires gives 4.25 in for No. 710 from rounded diameters; the unrounded value is 4.243 in. For No. 712 the transcribed text shows $39.5^\circ$ and $50.5^\circ$ by trial; solving $6=1/\cos\psi_1+3/\sin\psi_1$ exactly gives 39.65 and 50.35 degrees (at 39.5 degrees $C=6.012$ in), plus a second root at 68.96 degrees. *(Faires, Solutions, PDF pp. 704-705)*

[^faires-666]: The staged solution text ends before the tooth numbers of part (c), so 21, 21 and 63 are derived from the assembly condition and are not Faires' answer. *(Faires, Solutions, PDF p. 690)*

[^contact-limit]: Textbooks quote a minimum contact ratio of about 1.2 for smooth operation; the Philippine reviewers quote 1.4. Both are design rules, not physical laws; any contact ratio above 1 transmits motion continuously.

[^teeth-18]: The exact value for a 20 degree full-depth pinion on a rack is 17.10 teeth. Many texts say 17 (accepting a trace of undercut), Faires uses "$N<18$" for interference, and the Philippine reviewers and the bank accept 18. Use 18 unless the problem asks for the theoretical value.
