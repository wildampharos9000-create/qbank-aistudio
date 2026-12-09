---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Bolts, screws & power screws"
subtopic:
  - Power screw threads
  - Pitch, lead and lead angle
  - Torque to raise and lower a load
  - Self-locking and overhauling
  - Collar friction
  - Power and efficiency
  - Stresses in power screws and screw jack design
  - Differential and compound screws
concepts:
  - translation screw
  - square, Acme, buttress and ball screws
  - lead angle and friction angle
  - effective coefficient of friction
  - self-locking condition
  - thrust collar torque
  - uniform wear and uniform pressure
  - screw efficiency
  - combined core stress
  - thread shear and bearing pressure
  - differential and compound screws
sources:
  - "Mallare, Lesson 06 Power Screws, slides 1-29"
  - "Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 17 Power Screws, pp. 624-676"
  - "Llovido, Machine Design Reviewer (2012), Section G Power Screws, pp. 28-30"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Screws and Fasteners]]"
  - "[[Dry Friction and Applications]]"
---
# Power Screws

> [!abstract] Overview
> - **Section 1** introduces the hardware of a power screw, separates it from a clamping fastener, and compares square, Acme, metric trapezoidal, buttress, and ball-screw thread profiles.
> - **Section 2** defines the screw geometry and kinematics: mean diameter, pitch, lead, lead angle, and nut speed.
> - **Section 3** derives the torque to raise and lower a load on a square thread from the equilibrium of a block on an unwrapped inclined plane.
> - **Section 4** extends those torque relations to Acme, metric trapezoidal, and V threads through the effective coefficient of friction $\mu' = \mu\sec\beta$, and works Khurmi Example 17.6 (lathe lead screw).
> - **Section 5** establishes the self-locking and overhauling criteria and shows why jacks must self-lock.
> - **Section 6** adds thrust collar friction under uniform wear and uniform pressure assumptions, with typical friction values from Khurmi Tables 17.5 and 17.6.
> - **Section 7** develops input power, output power, efficiency, the 50 % efficiency ceiling for self-locking screws, and maximum efficiency.
> - **Section 8** covers stresses in power screws (core compression and torsion, thread shear, nut bearing pressure, and column buckling), summarizes screw jack design, and works Mallare/Khurmi Examples 17.1 to 17.3 and Khurmi Example 17.7.
> - **Section 9** covers differential and compound screws for ultra-fine or rapid axial motion.
> - **Section 10** provides ten folded self-checks, followed by the Board-Exam Solving Guide (Under 3 Minutes) and Appendices A to C.

**Sources.** Mallare, *Power Screws*, 29 slides, cited as *(Mallare L06, slide n)*; R. S. Khurmi and J. K. Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 17 (*Power Screws*, pp. 624–676), cited as *(Khurmi Ch. 17, p. n)*; and A. U. Llovido, *Machine Design Reviewer* (2012), Section G (*Power Screws*, pp. 28–30), cited as *(Llovido Sec. G, p. n)*. Example numbers follow Khurmi and Mallare directly.

**How to read this pack.** One equilibrium result carries the mechanics of the entire lesson: the tangential effort at the mean radius is $P = W\tan(\alpha + \phi')$ to raise a load and $P = W\tan(\phi' - \alpha)$ to lower it. Thread torque, collar friction, power, efficiency, and core stresses all build directly on that relation. Read Sections 1 to 7 for the mechanics and Sections 8 to 9 for stress checks, full worked examples, and multi-screw mechanisms.

**Assumed background.** Thread anatomy (major, minor, and pitch diameter, pitch, lead, and hand of thread) comes from [[Screws and Fasteners]]. Unraveled-thread statics, Coulomb friction angle, and collar-bearing integration come from [[Dry Friction and Applications]] (note the symbol shift: Hibbeler writes lead angle as $\theta$, lead as $l$, mean radius as $r$, and torque as $M$, whereas Mallare and Khurmi write $\alpha$, $L$, $d_m/2$, and $T$). Combined axial and torsional stress checks via maximum shear stress theory come from [[Introduction to Machine Design]]. The related question-bank topic is [[Bolts, screws & power screws]].

## 1. Power screws and thread forms

Look beneath the frame of a car raised on a scissor jack or along the front apron of an engine lathe. A long steel rod with deep, coarse helical grooves turns inside a heavy bronze or cast-iron nut; as the rod spins, the nut travels straight along the rod and pushes tons of load with modest hand or motor torque. Unlike a clamping bolt that stretches slightly and then sits still, a power screw slides under full axial load on every revolution. If its thread flanks are poorly shaped or poorly lubricated, sliding friction eats up most of the input power as heat and wears the nut threads thin until they strip.

> [!info] Power screw
> A **power screw**, also called a **translation screw**, converts **rotary motion into translatory (linear) motion** and transmits power while moving a load against an axial resistance.
>
> *(Mallare L06, slide 2; Khurmi Ch. 17, p. 624)*

![[14.6-02-lead-screw-and-nut.webp|360]]
*Lead screw with its bronze nuts: turning the steel screw drives the bronze nut along the axis. (Mallare L06, slide 2.)*

**Why the screw is steel and the nut is bronze or cast iron.** Because the threads rub continuously under high contact pressure, one mating part will inevitably wear. Making the long, expensive screw from hardened or medium-carbon steel and the shorter, cheaper nut from cast iron, gunmetal, or phosphor bronze lowers the friction coefficient, prevents seizing (galling) between identical metals, and concentrates wear in the easily replaceable nut *(Khurmi Ch. 17, p. 642)*.

| Feature | **Fasteners** (bolts, machine screws) | **Power screws** (lead screws, jack screws) |
|---|---|---|
| Primary job | Clamp parts together rigidly | Transmit power and convert rotary to linear motion |
| Operating load | Static or nearly static after tightening | Moving continuously under axial load |
| Governing design concern | Clamping force, preload retention, resistance to loosening | Efficiency, wear life, heat dissipation, load capacity |
| Typical thread profile | 60° V-thread (high friction helps prevent loosening) | Square, Acme, metric trapezoidal, buttress, or ball groove |

*(Mallare L06, slide 3)*

Common industrial applications include screw jacks and car scissor jacks, hand and mechanical presses, lathe and milling-machine lead screws, rising-stem gate valves, linear actuators in automation, and precision height or belt-tension adjusters *(Mallare L06, slide 4)*.

![[14.6-03-screw-press.webp|300]]
*Hand screw press: turning the top lever rotates the vertical screw and drives the pressing platen down against the workpiece. (Mallare L06, slide 4.)*

### 1.1 Thread forms

Choosing a power-screw profile balances three competing demands: low sliding friction (for efficiency), thick root cross-section (for bending and shear strength), and ease of machining or split-nut engagement.

| Thread profile | Geometry and key angle | Engineering behavior and typical use |
|---|---|---|
| **Square** | Vertical flanks ($\beta = 0^\circ$), depth $h = 0.5p$, thickness $t = 0.5p$ | **Highest efficiency** among sliding threads and **zero radial bursting pressure** on the nut. Weakest at the root under bending, hard to machine cleanly on a lathe, and cannot engage a split nut to take up wear. Used in screw jacks, presses, and clamps. |
| **Acme** (inch) | **29° included angle** ($\beta = 14.5^\circ$), depth $h = 0.5p$ | Stronger root than a square thread, much easier to cut with a tap or single-point tool, and allows a **split nut** to close around the screw to compensate for wear. Slightly higher friction than square. Most common inch power thread (lathe lead screws, valve stems). |
| **Metric trapezoidal** (ISO / DIN 103) | **30° included angle** ($\beta = 15^\circ$), depth $h = 0.5p$ | Metric counterpart of Acme with nearly identical strength, machinability, and friction factor ($\sec 15^\circ = 1.035$ vs. $\sec 14.5^\circ = 1.033$). |
| **Buttress** | One vertical (or near-vertical, 7°) load flank and one 45° sloped flank; depth $h \approx 0.663p$ (Faires) or $0.75p$ (Khurmi) | Combines the low friction of a square thread with the root shear strength of a V-thread, **for axial load in one direction only**. Used in heavy jacks, hydraulic presses, and artillery breech blocks. |
| **Ball screw** | Semicircular helical raceway filled with recirculating steel balls | Replaces sliding friction with rolling friction ($\mu_{\text{eff}} \approx 0.005$ to $0.01$). **Efficiency exceeds 90 %**, minimal backlash, and long life, but **not self-locking** and expensive. Used in CNC machine tools and robotics. |

*(Mallare L06, slide 5; Khurmi Ch. 17, pp. 625–626; Llovido Sec. G, p. 28)*

![[14.6-04-power-thread-forms.webp|480]]
*Power thread profiles: (a) square, depth $0.5p$; (b) Acme, 29° included angle; (c) buttress for one-way axial load. (Mallare L06, slide 5.)*

> [!tip] Quick fact
> - **Acme** included angle = **29°** ($\beta = 14.5^\circ$); **ISO metric trapezoidal** included angle = **30°** ($\beta = 15^\circ$).
> - Square threads give the highest sliding efficiency and zero radial force on the nut; Acme threads allow a split nut to take up wear.
> - Ball screws exceed **90 % efficiency** by substituting rolling contact for sliding contact, so they are **never self-locking** and require an external brake on vertical axes.

## 2. Geometry and speed

When you turn a screw shaft one full revolution inside a stationary nut, the nut advances axially by one **lead** $L$. If a designer cuts only a single continuous helical groove around the rod, the nut advances by one pitch $p$ per turn. To make the nut move faster without making the thread groove deeper (which would shrink the core diameter $d_c$ and weaken the shaft), a machinist cuts two, three, or four parallel helices side by side around the same rod. Each full turn then advances the nut by $n$ pitches while keeping the core intact.

![[14.6-06-single-double-four-start.webp|380]]
*Single-, double-, and four-start threads with identical pitch $p$: the lead $L$ equals $p$, $2p$, and $4p$ respectively. (Mallare L06, slide 6.)*

| Quantity | Symbol and formula | Physical meaning and units |
|---|---|---|
| **Major (nominal) diameter** | $d$ (or $d_o$) | Crest-to-crest outside diameter (mm or m) |
| **Core (minor, root) diameter** | $d_c = d_o - p$ (square thread) | Root-to-root diameter governing core strength and thread shear |
| **Mean (pitch) diameter** | $d_m = d_o - \dfrac{p}{2} = \dfrac{d_o + d_c}{2}$ | Average diameter where the tangential effort $P$ acts |
| **Pitch** | $p$ | Axial distance between corresponding points on adjacent thread crests (mm or m) |
| **Lead** | $L = n\,p$ | Axial advance of the nut in one full $360^\circ$ turn, where $n$ is the number of thread starts |
| **Lead (helix) angle** | $\tan\alpha = \dfrac{L}{\pi d_m}$ | Slope angle of the thread helix measured at the mean diameter |
| **Linear velocity of nut** | $V_L = \dfrac{L\,N}{60} = \dfrac{n\,p\,N}{60}$ | Axial travel speed (m/s when $L$ is in m and $N$ in rpm; or $V_L = L\,N$ in mm/min) |
| **Angular velocity of screw** | $\omega = \dfrac{2\pi N}{60}$ | Shaft rotational speed in rad/s, with $N$ in rpm |

*(Mallare L06, slide 6; Khurmi Ch. 17, pp. 626–632)*

Why does $d_m = d_o - p/2$ hold for a standard square thread? Because the thread depth is $h = 0.5p$ on each side of the shaft. Moving inward by half a thread depth ($0.25p$) on both top and bottom subtracts $2(0.25p) = p/2$ from the major diameter $d_o$. That puts the mean diameter halfway between $d_o$ and $d_c$.

> [!tip] Quick fact
> - Always use the **lead** $L = n\,p$ in $\tan\alpha = L/(\pi d_m)$ and in speed $N = V_L / L$. For a single-start thread $L = p$; for double-start $L = 2p$.
> - Always use the **mean diameter** $d_m = d_o - p/2$ for lead angle and torque; use the **core diameter** $d_c = d_o - p$ for shaft stress.

## 3. Torque on a square thread

### 3.1 The unwrapped inclined-plane model

Picture unwrapping one complete turn of the square thread at its mean diameter $d_m$ and laying it flat on a workbench. The helix becomes a straight ramp (an inclined plane) with horizontal base $\pi d_m$ (one circumference), vertical rise $L$ (one lead), and inclination angle $\alpha = \arctan(L / \pi d_m)$. The entire nut and axial load $W$ behave as a single block sliding along that ramp, driven by a horizontal tangential effort $P$ acting at the mean radius $d_m / 2$ *(Mallare L06, slide 7; Khurmi Ch. 17, p. 632)*.

![[14.6-07-development-of-a-screw.webp|380]]
*One complete turn of a screw thread unwrapped at the mean diameter: base $\pi d_m$, vertical rise $L$ (equal to $p$ for single-start), and lead angle $\alpha$. (Mallare L06, slide 7.)*

Four forces act on the unwrapped block (see [[Dry Friction and Applications]] Section 3 for the statics background):

| Force | Symbol | Line of action |
|---|---|---|
| Axial load | $W$ | Parallel to the screw axis (vertical on the unwrapped plane) |
| Tangential effort | $P$ | Horizontal on the plane, equivalent to thread torque $T = P(d_m/2)$ |
| Normal reaction | $N$ (or $R_N$) | Perpendicular to the inclined thread flank |
| Friction force | $F = \mu N$ | Parallel to the inclined flank, always opposing relative sliding |

> [!tip] Quick fact
> Thread torque is always the horizontal effort at the mean circumference multiplied by the **mean radius**: $T_{\text{thread}} = P \cdot \dfrac{d_m}{2}$.

### 3.2 Raising the load

To raise the load, the effort $P_r$ pushes the block up the inclined plane. Sliding is directed up the ramp, so the friction force $\mu N$ acts **down the ramp** to resist motion *(Mallare L06, slides 8–9)*.

![[14.6-08-forces-raising-load.webp|420]]
*Free-body diagram for raising the load: horizontal effort $P$ pushes the block up the ramp while friction $F = \mu R_N$ acts down the ramp. (Mallare L06, slide 8.)*

Resolving forces horizontally and vertically in equilibrium:

$$P_r - N\sin\alpha - \mu N\cos\alpha = 0$$

$$N\cos\alpha - \mu N\sin\alpha - W = 0$$

From the vertical equation, $N = \dfrac{W}{\cos\alpha - \mu\sin\alpha}$. Substituting $N$ into the horizontal equation and dividing numerator and denominator by $\cos\alpha$ gives

$$P_r = W\,\frac{\tan\alpha + \mu}{1 - \mu\tan\alpha}$$

Defining the **friction angle** $\phi$ by $\tan\phi = \mu$, the tangent addition identity simplifies the fraction to a single angle:

$$P_r = W\tan(\alpha + \phi)$$

Multiplying by the mean radius $d_m / 2$ yields the **raising torque at the threads**:

$$T_{\text{raise}} = \frac{W d_m}{2}\cdot\frac{\tan\alpha + \mu}{1 - \mu\tan\alpha} = \frac{W d_m}{2}\tan(\alpha + \phi)$$

*(Mallare L06, slides 8–9; Khurmi Ch. 17, pp. 632–633)*

### 3.3 Lowering the load

To lower the load, the block slides down the inclined plane. Friction reverses direction and now points **up the ramp** to oppose gravity *(Mallare L06, slides 10–11)*.

![[14.6-09-forces-lowering-load.webp|420]]
*Free-body diagram for lowering the load: friction $F$ reverses and acts up the ramp to oppose downward sliding. (Mallare L06, slide 10.)*

Reversing the sign of the friction terms and solving for the effort $P_l$ needed to drive the load downward gives

$$P_l = W\,\frac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = W\tan(\phi - \alpha)$$

$$T_{\text{lower}} = \frac{W d_m}{2}\cdot\frac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = \frac{W d_m}{2}\tan(\phi - \alpha)$$

*(Mallare L06, slides 10–11; Khurmi Ch. 17, pp. 634–635)*

Physically, the difference between raising and lowering is a single sign: when raising, friction works against you alongside the slope ($\alpha + \phi$); when lowering, gravity assists you down the slope so you only overcome the excess of friction over slope ($\phi - \alpha$).

> [!tip] Quick fact
> - **Raising:** $\tan(\alpha + \phi)$ (friction and slope add).
> - **Lowering:** $\tan(\phi - \alpha)$ (slope assists against friction).

## 4. Other thread profiles

On a square thread, the load flank sits perpendicular to the screw axis, so the normal contact force aligns with the axial load $W$. On an Acme, metric trapezoidal, or V-thread, the flank is tilted by the **flank half-angle** $\beta$ (half the included angle $2\beta$). Imagine wedging a block into a V-shaped trough: to hold up the same vertical weight $W$, the tilted walls must press harder against the block by a factor of $1/\cos\beta = \sec\beta$. Because Coulomb friction scales with normal force, sloping flanks directly amplify thread friction.

> [!info] Effective (virtual) coefficient of friction
> For any thread with flank half-angle $\beta$, the **effective coefficient of friction** is
>
> $$\mu' = \mu\sec\beta = \frac{\mu}{\cos\beta}$$
>
> and the **effective friction angle** is $\phi' = \arctan(\mu') = \arctan(\mu\sec\beta)$.
>
> *(Mallare L06, slide 12; Khurmi Ch. 17, pp. 642–643)*

![[14.6-10-flank-angle-normal-reaction.webp|340]]
*On a sloping flank tilted by half-angle $\beta$, the axial component of $R_N$ must balance $W$, increasing the normal contact force to $R_N = W/\cos\beta$ and the friction coefficient to $\mu' = \mu\sec\beta$. (Mallare L06, slide 12.)*

Once $\mu$ is replaced by $\mu' = \mu\sec\beta$ (and $\phi$ by $\phi'$), every square-thread equation applies without change *(Mallare L06, slides 13–14; Khurmi Ch. 17, p. 643)*:

$$T_{\text{raise}} = \frac{W d_m}{2}\cdot\frac{\tan\alpha + \mu\sec\beta}{1 - \mu\sec\beta\tan\alpha} = \frac{W d_m}{2}\tan(\alpha + \phi')$$

$$T_{\text{lower}} = \frac{W d_m}{2}\cdot\frac{\mu\sec\beta - \tan\alpha}{1 + \mu\sec\beta\tan\alpha} = \frac{W d_m}{2}\tan(\phi' - \alpha)$$

| Thread profile | Included angle $2\beta$ | Half-angle $\beta$ | Friction multiplier $\sec\beta$ |
|---|---|---|---|
| **Square** | $0^\circ$ | $0^\circ$ | $1.000$ |
| **Acme** (inch) | $29^\circ$ | $14.5^\circ$ | $1.033$ |
| **ISO metric trapezoidal** (DIN 103) | $30^\circ$ | $15^\circ$ | $1.035$ |
| **American Standard / Unified V** | $60^\circ$ | $30^\circ$ | $1.155$ |

*(Mallare L06, slide 15)*

This table explains the practical division between fasteners and power screws: a $60^\circ$ V-thread adds **15.5 % more friction** than a square thread of the same material, which helps bolts resist vibration loosening, whereas an Acme thread adds only **3.3 % more friction** while giving much higher root strength and split-nut machinability.

| Parameter | Square | Acme | Metric trapezoidal | V-thread | Ball screw |
|---|---|---|---|---|---|
| Primary use | High-efficiency jacks | Inch lead screws | Metric power drives | Fasteners | High-precision CNC |
| Relative friction | Lowest ($1.000\mu$) | $1.033\mu$ | $1.035\mu$ | High ($1.155\mu$) | $\approx 0.005\text{ to }0.01$ |
| Manufacturing cost | High | Low | Low | Very low | Very high |
| Self-locking | Yes | Yes | Yes | Yes | **No** |
| Typical efficiency | 35 to 50 % | 30 to 45 % | 30 to 45 % | 15 to 25 % | 90 to 98 % |

*(Mallare L06, slide 19)*

> [!note] Textbook symbol conventions on the Philippine ME board
> Three notation systems appear in local review materials. Keep them straight when switching references:
> - **Mallare & Khurmi (used in this pack):** lead angle $\alpha$, friction $\mu = \tan\phi$, flank half-angle $\beta$ ($14.5^\circ$ for Acme).
> - **Hibbeler ([[Dry Friction and Applications]]):** lead angle $\theta$, friction $\mu_s = \tan\phi_s$, mean radius $r$, torque $M$.
> - **Faires & Llovido *(Llovido Sec. G, pp. 29–30)*:** lead angle $\lambda$, friction $f = \tan\beta$, Acme pressure angle $\phi = 14.5^\circ$, written as $T = \dfrac{W D_m}{2}\dfrac{\cos\phi\tan\lambda + f}{\cos\phi - f\tan\lambda}$ (algebraically identical after dividing top and bottom by $\cos\phi$).

> [!tip] Quick fact
> For Acme and V-threads, multiply $\mu$ by $\sec\beta$ using **half** the included angle: $\beta = 14.5^\circ$ for Acme ($\sec 14.5^\circ = 1.033$), never $29^\circ$.

## 5. Self-locking and overhauling

When a mechanic stops turning the handle of a car scissor jack, the vehicle weight pushes downward on the screw threads. If thread friction is large enough to hold the unwrapped block stationary on the inclined plane, the car stays suspended safely. If the thread helix is too steep or the friction is too low (as in a greased multi-start screw or a ball screw), the load forces the screw to spin backward and drop unless a brake holds it.

> [!info] Self-locking screw
> A power screw is **self-locking** when the axial load cannot unwind the screw by itself once the driving effort is removed; a positive torque must be applied to lower the load.
>
> Condition: $\phi' \ge \alpha$, equivalently $\mu\sec\beta \ge \tan\alpha$ ($T_{\text{lower}} \ge 0$).
>
> *(Mallare L06, slide 14; Khurmi Ch. 17, p. 641)*

> [!info] Overhauling screw
> A power screw is **overhauling** when the axial load drives the screw backward on its own unless a restraining torque holds it back.
>
> Condition: $\phi' < \alpha$, equivalently $\mu\sec\beta < \tan\alpha$ ($T_{\text{lower}} < 0$).
>
> *(Mallare L06, slide 14; Khurmi Ch. 17, p. 641)*

![[14.6-11-car-scissor-jack.webp|380]]
*Car scissor jack: the horizontal power screw must be self-locking ($\mu' \ge \tan\alpha$) so the raised vehicle remains supported when the handle is released. (Mallare L06, slide 14.)*

On the unwrapped inclined plane, this is the exact statics condition for a block staying at rest on a ramp without sliding: the ramp slope angle $\alpha$ cannot exceed the angle of static friction $\phi'$. Notice that collar friction also resists backward rotation, so a screw that is barely overhauling on its threads alone can sometimes be held stationary by collar friction, though safety standards for jacks require the **threads alone** to be self-locking in case vibration reduces friction.

> [!tip] Quick fact
> - Self-locking condition: $\mu' \ge \tan\alpha$ (or $\phi' \ge \alpha$).
> - A negative $T_{\text{lower}}$ means the screw is **overhauling** and needs a holding brake.

## 6. Thrust collar friction

A power screw cannot float in mid-air while pushing an axial load $W$. Somewhere along the assembly, either the rotating screw head presses against a stationary load cap or the rotating nut presses against the machine frame. That flat circular ring of contact is the **thrust collar** (or thrust bearing). As the screw turns under full axial load $W$, the collar slides continuously and creates a second friction torque that the operator or motor must overcome alongside thread friction *(Mallare L06, slide 16; Khurmi Ch. 17, p. 642)*.

![[14.6-12-thrust-bearing-rotating-nut.webp|300]]
*Rotating nut bearing on a stationary thrust collar of mean diameter $d_c$: collar friction torque adds to thread torque during both raising and lowering. (Mallare L06, slide 16.)*

From [[Dry Friction and Applications]] Section 5 (collar bearings), two contact models exist for an annular collar of outside diameter $D_o$ (radius $R_o$) and inside diameter $D_i$ (radius $R_i$):

| Collar friction model | Effective friction radius $R_c$ | Collar torque $T_{\text{collar}}$ | When to use |
|---|---|---|---|
| **Uniform wear** (standard default) | $R_c = \dfrac{R_o + R_i}{2} = \dfrac{D_o + D_i}{4}$ | $T_c = \mu_c\,W\,R_c = \dfrac{\mu_c\,W\,D_c}{2}$ | Standard for run-in collars and all default board problems (Mallare Examples 17.1 and 17.3; Khurmi Examples 17.6 and 17.7) |
| **Uniform pressure** (brand-new rigid flat faces) | $R_c = \dfrac{2}{3}\dfrac{R_o^3 - R_i^3}{R_o^2 - R_i^2} = \dfrac{1}{3}\dfrac{D_o^3 - D_i^3}{D_o^2 - D_i^2}$ | $T_c = \dfrac{2}{3}\mu_c W \dfrac{R_o^3 - R_i^3}{R_o^2 - R_i^2}$ | Use only when the problem explicitly specifies "uniform pressure" |

*(Mallare L06, slide 16; Khurmi Ch. 17, pp. 633, 660)*

**Total torque in both directions:**

$$T_{\text{total,raise}} = T_{\text{raise}} + T_{\text{collar}}$$

$$T_{\text{total,lower}} = T_{\text{lower}} + T_{\text{collar}}$$

Why is $T_{\text{collar}}$ **added** in both raising and lowering? Because the collar lies in a plane perpendicular to the screw axis. It has no helix angle to help gravity; its friction opposes rotation whichever direction the screw turns. Replacing a sliding flat thrust collar with a **ball thrust bearing** drops $\mu_c$ from roughly $0.12\text{--}0.18$ down to $\approx 0.005\text{--}0.01$, nearly eliminating collar loss and doubling the overall efficiency of a screw jack.

### 6.1 Typical friction coefficients (Khurmi Tables 17.5 and 17.6)

Starting (static) friction is consistently higher than running (kinetic) friction because lubricant films are squeezed out at rest.

| Screw and nut condition (steel screw, CI or bronze nut) | Starting $\mu$ | Running $\mu$ |
|---|---|---|
| High-grade materials, fine workmanship, best lubrication | 0.14 | 0.10 |
| Average materials, workmanship, and running conditions | 0.18 | 0.13 |
| Poor workmanship, slow/infrequent motion, or newly machined | 0.21 | 0.15 |

*(Khurmi Ch. 17, Table 17.5, p. 642)*

| Thrust collar material pair | Starting $\mu_c$ | Running $\mu_c$ |
|---|---|---|
| Soft steel on cast iron | 0.17 | 0.12 |
| Hardened steel on cast iron | 0.15 | 0.09 |
| Soft steel on bronze | 0.10 | 0.08 |
| Hardened steel on bronze | 0.08 | 0.06 |

*(Khurmi Ch. 17, Table 17.6, p. 642)*

> [!tip] Quick fact
> - Collar torque $T_c = \mu_c W R_c$ is **always added** to thread torque for both raising and lowering.
> - Watch the denominator: mean collar **diameter** is $D_c = (D_o + D_i)/2$, whereas mean collar **radius** is $R_c = (D_o + D_i)/4$.

## 7. Power and efficiency

In a motor-driven lead screw or press, the electric motor delivers rotary shaft power $P_{\text{in}} = T_{\text{total}}\,\omega$, while the nut performs useful linear work at rate $P_{\text{out}} = W\,V_L$. Everything lost between input and output becomes heat at the rubbing thread flanks and the thrust collar.

![[14.6-13-collar-and-nut-forces.webp|320]]
*Power screw assembly showing axial load $W$ passing through both the nut threads and the thrust collar of diameter $d_c$. (Mallare L06, slide 17.)*

| Quantity | Formula | Units and notes |
|---|---|---|
| **Useful output power** | $P_{\text{out}} = W\,V_L = W\,\dfrac{L\,N}{60}$ | W, with $W$ in N, $L$ in m, $N$ in rpm |
| **Rotary input power** | $P_{\text{in}} = T_{\text{total}}\,\omega = T_{\text{total}}\,\dfrac{2\pi N}{60}$ | W, with $T_{\text{total}}$ in $\text{N}\cdot\text{m}$, $N$ in rpm |
| **Ideal (frictionless) torque** | $T_0 = \dfrac{W d_m}{2}\tan\alpha = \dfrac{W\,L}{2\pi}$ | Torque needed if $\mu = \mu_c = 0$ |
| **Overall efficiency** | $\eta = \dfrac{P_{\text{out}}}{P_{\text{in}}} = \dfrac{T_0}{T_{\text{total}}} = \dfrac{W\,L}{2\pi\,T_{\text{total}}}$ | Always includes collar friction when a collar is present |
| **Thread-only efficiency** (square thread, $\mu_c = 0$) | $\eta_{\text{thread}} = \dfrac{\tan\alpha}{\tan(\alpha + \phi)}$ | Replace $\phi$ by $\phi'$ for Acme or V-threads |

*(Mallare L06, slides 17–18; Khurmi Ch. 17, pp. 635–636)*

![[14.6-01-screw-efficiency-versus-lead-angle.webp|520]]
*Efficiency of a square thread (no collar friction) plotted against lead angle $\alpha$ for four friction coefficients, from $\eta = \tan\alpha/\tan(\alpha + \phi)$. The dot on each curve marks the self-locking limit $\alpha = \phi$. (Redrawn from Mallare L06, slide 18; Khurmi Fig. 17.5, p. 640.)*

### 7.1 The 50 % efficiency ceiling for self-locking screws

Why can a self-locking power screw **never** exceed 50 % efficiency? At the exact boundary of self-locking, $\alpha = \phi$ (with zero collar friction). Substituting $\alpha = \phi$ into the square-thread efficiency formula gives

$$\eta_{\text{limit}} = \frac{\tan\phi}{\tan(2\phi)} = \frac{\tan\phi}{\dfrac{2\tan\phi}{1 - \tan^2\phi}} = \frac{1 - \tan^2\phi}{2} = \frac{1 - \mu^2}{2} < 0.50$$

Any smaller lead angle $\alpha < \phi$ lowers efficiency further, and adding collar friction lowers it even more *(Mallare L06, slide 18; Khurmi Ch. 17, p. 641)*. The physical reason is direct: for friction to hold a load against gravity on its own, friction work must exceed the gravity work done during lowering, so friction consumes more than half the input work during lifting.

### 7.2 Maximum efficiency

Differentiating $\eta = \tan\alpha/\tan(\alpha + \phi)$ with respect to $\alpha$ and setting $d\eta/d\alpha = 0$ locates the peak efficiency *(Khurmi Ch. 17, p. 636)*:

$$\alpha_{\text{opt}} = 45^\circ - \frac{\phi}{2}, \qquad \eta_{\max} = \frac{1 - \sin\phi}{1 + \sin\phi}$$

Standard single-start power screws have lead angles of $2^\circ$ to $6^\circ$, well to the left of $\alpha_{\text{opt}} \approx 40^\circ$. Multi-start threads raise $\alpha$ into a higher-efficiency region when fast travel and low power loss matter more than self-locking.

> [!tip] Quick fact
> - A **self-locking screw** is always **less than 50 % efficient** ($\eta < 50\ \%$).
> - Maximum thread efficiency occurs at $\alpha = 45^\circ - \phi/2$ with $\eta_{\max} = \dfrac{1 - \sin\phi}{1 + \sin\phi}$.
> - Always use $\eta = \dfrac{WL}{2\pi T_{\text{total}}}$ (or $T_0/T_{\text{total}}$) whenever collar friction is present; $\dfrac{\tan\alpha}{\tan(\alpha + \phi)}$ is strictly for threads alone.

## 8. Stresses and worked examples

Torque and efficiency tell you how big a motor or hand lever you need, but they do not tell you whether the steel shaft will twist off, buckle like a slender column, strip its threads, or grind the bronze nut down in a week. Before releasing a power screw drawing to the shop, the designer checks four physical failure zones: the solid **core** at the minor diameter $d_c$, the **thread roots** in shear, the **contacting flanks** in bearing pressure (wear), and **column buckling** on long compression screws *(Khurmi Ch. 17, pp. 644–646)*.

![[14.6-14-power-screw-stresses-and-nut-bearing.webp|520]]
*(a) Thread shear planes at the screw root ($d_c$) and nut root ($d_o$) plus the thread bearing annulus; (b) combined axial compression and torsional shear on the screw core at minor diameter $d_c$. (Schematic after Khurmi Ch. 17, pp. 644–646.)*

### 8.1 Core and thread stresses

1. **Direct axial stress in the core** (at minor diameter $d_c$, area $A_c = \dfrac{\pi}{4}d_c^2$):
   $$\sigma_c = \frac{W}{A_c} = \frac{4W}{\pi d_c^2}$$

2. **Torsional shear stress in the core** (transmitting torque $T$):
   $$\tau = \frac{16 T}{\pi d_c^3}$$
   *Which torque $T$?* Use $T_{\text{thread}}$ when the thrust collar sits between the load cup and the screw head (above the applied handle torque, as in a bottle screw jack); use $T_{\text{total}} = T_{\text{thread}} + T_{\text{collar}}$ when the full input torque passes down the threaded shaft to overcome both thread and collar friction *(Khurmi Ch. 17, pp. 646, 658–659)*.

3. **Combined core stress** (maximum shear stress theory and maximum principal stress theory, from [[Introduction to Machine Design]]):
   $$\tau_{\max} = \frac{1}{2}\sqrt{\sigma_c^2 + 4\tau^2}, \qquad \sigma_{\max} = \frac{1}{2}\left(\sigma_c + \sqrt{\sigma_c^2 + 4\tau^2}\right)$$

4. **Thread shear stress** (assuming uniform load sharing over $n$ engaged threads of thickness $t = p/2$ for square threads):
   $$\tau_{\text{screw}} = \frac{W}{\pi\,n\,d_c\,t}, \qquad \tau_{\text{nut}} = \frac{W}{\pi\,n\,d_o\,t}$$
   Because $d_c < d_o$, the screw threads have a smaller shear area than the nut threads, which is another reason the screw is made of stronger steel and the nut of softer bronze or cast iron.

5. **Thread bearing pressure and nut height** (governs wear life; sets the required number of engaged threads $n$):
   $$p_b = \frac{W}{\dfrac{\pi}{4}(d_o^2 - d_c^2)\,n} = \frac{W}{\pi\,d_m\,t\,n}, \qquad h_{\text{nut}} = n\,p$$

   | Application | Screw / nut materials | Safe bearing pressure $p_b$ ($\text{N/mm}^2$) | Rubbing speed at $d_m$ |
   |---|---|---|---|
   | Hand press | Steel / bronze | 17.5 to 24.5 | Low speed, well lubricated |
   | Screw jack | Steel / cast iron | 12.6 to 17.5 | Low speed ($< 2.4\ \text{m/min}$) |
   | Screw jack | Steel / bronze | 11.2 to 17.5 | Low speed ($< 3\ \text{m/min}$) |
   | Hoisting screw | Steel / cast iron | 4.2 to 7.0 | Medium speed ($6\text{ to }12\ \text{m/min}$) |
   | Hoisting screw | Steel / bronze | 5.6 to 9.8 | Medium speed ($6\text{ to }12\ \text{m/min}$) |
   | Lathe lead screw | Steel / bronze | 1.05 to 1.7 | High speed ($> 15\ \text{m/min}$) |

   *(Khurmi Ch. 17, Table 17.7, p. 646)*

6. **Column buckling check for long compression screws** (J. B. Johnson / Rankine-Gordon formula, with radius of gyration $k = d_c/4$ and end-fixity $C = 0.25$ for a screw jack fixed in its nut and free at the load cup) *(Khurmi Ch. 17, pp. 644, 660)*:
   $$W_{\text{cr}} = A_c\,\sigma_y\left[1 - \frac{\sigma_y}{4\,C\,\pi^2 E}\left(\frac{L_{\text{eff}}}{k}\right)^2\right], \qquad L_{\text{eff}} = \text{lift} + \frac{1}{2}h_{\text{nut}}$$

### 8.2 Summary of bottle screw jack design (Khurmi Section 17.14)

Designing a complete bottle screw jack follows a clean sequence *(Khurmi Ch. 17, pp. 658–660)*:
1. Size the core diameter $d_c$ from pure compression $W = (\pi/4)d_c^2\sigma_c$, then pick the next standard square thread ($d_o, p, d_m, d_c$).
2. Compute thread torque $T_1 = (W d_m/2)\tan(\alpha + \phi)$, check combined core stresses $\sigma_{\max}$ and $\tau_{\max}$.
3. Size the number of engaged nut threads $n$ from allowable bearing pressure $p_b$ (giving nut height $h = n p$), then verify thread shear in the screw and nut.
4. Size the nut collar diameters and thickness (tearing, crushing, and shear) and the top head/cup ($D_3 = 1.75 d_o$, pin $D_4 = D_3/4$).
5. Compute cup collar friction torque $T_2 = \mu_c W R_c$, total handle torque $T = T_1 + T_2$, lever length $l = T / F_{\text{hand}}$ (typical hand pull $300\text{ to }400\ \text{N}$), and lever diameter from bending $M = T = (\pi/32)D^3\sigma_b$.
6. Check the extended screw spindle for buckling ($W_{\text{cr}} > W$) and compute overall efficiency $\eta = T_0 / T$.

> [!tip] Quick fact
> - Nut height $h = n\,p$ is normally governed by **bearing pressure** (wear), not thread shear: $p_b = W / (\pi d_m t n)$ with $t = p/2$ for square threads.
> - Core diameter $d_c = d_o - p$ carries both direct stress $\sigma_c = 4W/(\pi d_c^2)$ and torsional shear $\tau = 16T/(\pi d_c^3)$.

### 8.3 Worked examples

![[14.6-05-screw-jack-and-thrust-collar.webp|480]]
*Screw jack assembly: load $W$ on the head, lever turning the square-threaded spindle in its nut, and (b) annular thrust collar with radii $R_1$ and $R_2$. (Mallare L06, slide 5.)*

> [!example] Worked Example 1. Screw jack with hand wheel and thrust collar (Example 17.1)
> A vertical screw with single-start square threads of $50\ \text{mm}$ mean diameter and $12.5\ \text{mm}$ pitch is raised against a load of $10\ \text{kN}$ by a hand wheel whose boss is threaded as a nut. The axial load is taken by a thrust collar of $60\ \text{mm}$ mean diameter supporting the wheel boss. The coefficient of friction is $0.15$ for the screw and $0.18$ for the collar. The tangential force applied by each hand to the wheel is $100\ \text{N}$. Find a suitable diameter for the hand wheel. *(Mallare L06, slides 20–22; Khurmi Ch. 17, p. 636)*
>
> **Basis.** Single-start square thread ($L = p$, $\beta = 0^\circ$); mean diameter $d_m = 50\ \text{mm}$ and mean collar diameter $D_c = 60\ \text{mm}$ are given directly.
>
> **Step 1. Lead angle $\alpha$**
> $$\tan\alpha = \frac{p}{\pi d_m} = \frac{12.5\ \text{mm}}{\pi(50\ \text{mm})} = 0.07958 \implies \alpha = 4.55^\circ$$
>
> **Step 2. Tangential effort at the threads**
> $$P = W\,\frac{\tan\alpha + \mu}{1 - \mu\tan\alpha} = (10\,000\ \text{N})\frac{0.07958 + 0.15}{1 - (0.15)(0.07958)} = 2323.5\ \text{N}$$
>
> **Step 3. Thread torque**
> $$T_{\text{thread}} = P\,\frac{d_m}{2} = (2323.5\ \text{N})(0.025\ \text{m}) = 58.09\ \text{N}\cdot\text{m}$$
>
> **Step 4. Collar torque** ($R_c = D_c / 2 = 30\ \text{mm} = 0.030\ \text{m}$)
> $$T_{\text{collar}} = \mu_c\,W\,R_c = (0.18)(10\,000\ \text{N})(0.030\ \text{m}) = 54.00\ \text{N}\cdot\text{m}$$
>
> **Step 5. Total torque**
> $$T_{\text{total}} = T_{\text{thread}} + T_{\text{collar}} = 58.09 + 54.00 = 112.09\ \text{N}\cdot\text{m}$$
>
> **Step 6. Hand wheel diameter.** Two hands pushing in opposite directions on opposite sides of the rim form a couple $T_{\text{total}} = F_{\text{hand}}\,D_{\text{wheel}}$:
> $$D_{\text{wheel}} = \frac{T_{\text{total}}}{F_{\text{hand}}} = \frac{112.09\ \text{N}\cdot\text{m}}{100\ \text{N}} = 1.121\ \text{m}$$
>
> > [!success] Answer
> > $D_{\text{wheel}} = 1.121\ \text{m}$ ($1121\ \text{mm}$)

Notice that the thrust collar consumes $54.00 / 112.09 = 48.2\ \%$ of the total torque. The screw is self-locking because $\mu = 0.15 > \tan\alpha = 0.07958$, and its overall efficiency is $\eta = WL/(2\pi T_{\text{total}}) = (10\,000)(0.0125)/[2\pi(112.09)] = 17.75\ \%$.

> [!example] Worked Example 2. Motor-driven horizontal screw (Example 17.2)
> An electric-motor-driven power screw moves a nut in a horizontal plane against a force of $75\ \text{kN}$ at a speed of $300\ \text{mm/min}$. The screw has a single square thread of $6\ \text{mm}$ pitch on a major diameter of $40\ \text{mm}$. The coefficient of friction at the threads is $0.1$. Estimate the power of the motor. *(Mallare L06, slides 23–25; Khurmi Ch. 17, p. 636)*
>
> **Basis.** Single-start square thread; collar friction is not specified and is neglected. The axial resistance $W = 75\,000\ \text{N}$ acts horizontally, which leaves the thread equations unchanged.
>
> **Step 1. Mean diameter and lead angle**
> $$d_m = d_o - \frac{p}{2} = 40 - \frac{6}{2} = 37\ \text{mm}$$
> $$\tan\alpha = \frac{p}{\pi d_m} = \frac{6\ \text{mm}}{\pi(37\ \text{mm})} = 0.05162$$
>
> **Step 2. Tangential effort and thread torque**
> $$P = (75\,000\ \text{N})\frac{0.05162 + 0.10}{1 - (0.10)(0.05162)} = 11\,430\ \text{N}$$
> $$T = P\,\frac{d_m}{2} = (11\,430\ \text{N})\left(\frac{0.037\ \text{m}}{2}\right) = 211.46\ \text{N}\cdot\text{m}$$
>
> **Step 3. Screw speed and motor power**
> $$N = \frac{V_L}{L} = \frac{300\ \text{mm/min}}{6\ \text{mm/rev}} = 50\ \text{rpm}$$
> $$\omega = \frac{2\pi(50)}{60} = 5.236\ \text{rad/s}$$
> $$P_{\text{motor}} = T\,\omega = (211.46\ \text{N}\cdot\text{m})(5.236\ \text{rad/s}) = 1107.2\ \text{W}$$
>
> > [!success] Answer
> > $P_{\text{motor}} = 1.11\ \text{kW}$

Check by power: useful output is $W V_L = (75\,000\ \text{N})(0.005\ \text{m/s}) = 375\ \text{W}$, so the thread efficiency is $375 / 1107.2 = 33.87\ \%$.

> [!example] Worked Example 3. Broaching machine operating nut (Example 17.3)
> The cutter of a broaching machine is pulled by a square-threaded screw of $55\ \text{mm}$ external diameter and $10\ \text{mm}$ pitch. The operating nut takes the axial load of $400\ \text{N}$ on a flat surface of $60\ \text{mm}$ internal and $90\ \text{mm}$ external diameter. The coefficient of friction is $0.15$ for all contact surfaces on the nut. Find the power required to rotate the operating nut when the cutting speed is $6\ \text{m/min}$, and the efficiency of the screw. *(Mallare L06, slides 26–28; Khurmi Ch. 17, p. 637)*
>
> **Basis.** Single-start square thread; uniform wear on the flat thrust face of the nut ($\mu = \mu_c = 0.15$).
>
> **Step 1. Mean diameter and lead angle**
> $$d_m = d_o - \frac{p}{2} = 55 - \frac{10}{2} = 50\ \text{mm}$$
> $$\tan\alpha = \frac{10\ \text{mm}}{\pi(50\ \text{mm})} = 0.06366$$
>
> **Step 2. Thread torque**
> $$P = (400\ \text{N})\frac{0.06366 + 0.15}{1 - (0.15)(0.06366)} = 86.29\ \text{N}$$
> $$T_{\text{thread}} = (86.29\ \text{N})(0.025\ \text{m}) = 2.157\ \text{N}\cdot\text{m}$$
>
> **Step 3. Collar torque on the nut face**
> $$R_c = \frac{D_i + D_o}{4} = \frac{60 + 90}{4} = 37.5\ \text{mm} = 0.0375\ \text{m}$$
> $$T_{\text{collar}} = \mu_c\,W\,R_c = (0.15)(400\ \text{N})(0.0375\ \text{m}) = 2.250\ \text{N}\cdot\text{m}$$
> $$T_{\text{total}} = 2.157 + 2.250 = 4.407\ \text{N}\cdot\text{m}$$
>
> **Step 4. Speed, input power, and efficiency**
> $$N = \frac{V_L}{p} = \frac{6000\ \text{mm/min}}{10\ \text{mm/rev}} = 600\ \text{rpm}, \qquad \omega = \frac{2\pi(600)}{60} = 62.83\ \text{rad/s}$$
> $$P_{\text{input}} = T_{\text{total}}\,\omega = (4.407\ \text{N}\cdot\text{m})(62.83\ \text{rad/s}) = 276.9\ \text{W}$$
> $$T_0 = W\,\frac{d_m}{2}\tan\alpha = (400\ \text{N})(0.025\ \text{m})(0.06366) = 0.6366\ \text{N}\cdot\text{m}$$
> $$\eta = \frac{T_0}{T_{\text{total}}} = \frac{0.6366}{4.407} = 0.1444$$
>
> > [!success] Answer
> > $P_{\text{input}} = 0.277\ \text{kW}$; $\eta = 14.44\ \%$

Check by power: useful output $= W V_L = (400\ \text{N})(0.1\ \text{m/s}) = 40\ \text{W}$, and $40 / 276.9 = 14.44\ \%$.

> [!example] Worked Example 4. Lathe lead screw with Acme threads (Example 17.6)
> The lead screw of a lathe has Acme threads of $50\ \text{mm}$ outside diameter and $8\ \text{mm}$ pitch. The screw exerts an axial force of $2500\ \text{N}$ to drive the tool carriage. Thrust is carried on a collar of $110\ \text{mm}$ outside diameter and $55\ \text{mm}$ inside diameter while the lead screw rotates at $30\ \text{rpm}$. Determine (a) the power required to drive the screw and (b) the efficiency of the lead screw. Use $\mu = 0.15$ for the screw threads and $\mu_c = 0.12$ for the collar. *(Khurmi Ch. 17, pp. 643–644)*
>
> **Basis.** Single-start Acme thread ($2\beta = 29^\circ$, $\beta = 14.5^\circ$); uniform wear on the thrust collar.
>
> **Step 1. Mean diameter, lead angle, and effective friction**
> $$d_m = d_o - \frac{p}{2} = 50 - \frac{8}{2} = 46\ \text{mm}$$
> $$\tan\alpha = \frac{8\ \text{mm}}{\pi(46\ \text{mm})} = 0.05536$$
> $$\mu' = \frac{\mu}{\cos 14.5^\circ} = \frac{0.15}{0.96815} = 0.15494$$
>
> **Step 2. Thread torque and collar torque**
> $$P = (2500\ \text{N})\frac{0.05536 + 0.15494}{1 - (0.15494)(0.05536)} = 530.28\ \text{N}$$
> $$T_{\text{thread}} = (530.28\ \text{N})(0.023\ \text{m}) = 12.196\ \text{N}\cdot\text{m}$$
> $$R_c = \frac{D_o + D_i}{4} = \frac{110 + 55}{4} = 41.25\ \text{mm} = 0.04125\ \text{m}$$
> $$T_{\text{collar}} = (0.12)(2500\ \text{N})(0.04125\ \text{m}) = 12.375\ \text{N}\cdot\text{m}$$
> $$T_{\text{total}} = 12.196 + 12.375 = 24.571\ \text{N}\cdot\text{m}$$
>
> **Step 3. Drive power and overall efficiency**[^ex17-6-round]
> $$P_{\text{in}} = T_{\text{total}}\frac{2\pi N}{60} = (24.571\ \text{N}\cdot\text{m})\frac{2\pi(30)}{60} = 77.19\ \text{W}$$
> $$T_0 = W\,\frac{d_m}{2}\tan\alpha = (2500\ \text{N})(0.023\ \text{m})(0.05536) = 3.183\ \text{N}\cdot\text{m}$$
> $$\eta = \frac{T_0}{T_{\text{total}}} = \frac{3.183}{24.571} = 0.1295$$
>
> > [!success] Answer
> > (a) $P_{\text{in}} = 77.2\ \text{W}$ ($0.0772\ \text{kW}$); (b) $\eta = 12.95\ \%$

> [!example] Worked Example 5. Double-start power screw: torque, core stress, and nut engagement (Example 17.7)
> A power screw with double-start square threads of $25\ \text{mm}$ nominal diameter and $5\ \text{mm}$ pitch carries an axial load of $10\ \text{kN}$. The outer and inner diameters of the screw collar are $50\ \text{mm}$ and $20\ \text{mm}$. Thread friction is $\mu = 0.20$ and collar friction is $\mu_c = 0.15$. The screw rotates at $12\ \text{rpm}$. Assuming uniform wear at the collar and an allowable thread bearing pressure of $5.8\ \text{N/mm}^2$, find (1) the total torque required to rotate the screw, (2) the maximum shear stress in the screw core, and (3) the required number of engaged nut threads. *(Khurmi Ch. 17, pp. 646–647)*
>
> **Basis.** Double-start square thread ($n_{\text{starts}} = 2$, $L = 2p = 10\ \text{mm}$, $t = p/2 = 2.5\ \text{mm}$); full torque $T_{\text{total}}$ acts on the core cross-section at minor diameter $d_c = d_o - p$.
>
> **Step 1. Mean diameter, lead angle, and total torque**
> $$d_m = d_o - \frac{p}{2} = 25 - \frac{5}{2} = 22.5\ \text{mm}$$
> $$\tan\alpha = \frac{L}{\pi d_m} = \frac{10\ \text{mm}}{\pi(22.5\ \text{mm})} = 0.14147$$
> $$P = (10\,000\ \text{N})\frac{0.14147 + 0.20}{1 - (0.20)(0.14147)} = 3514.1\ \text{N}$$
> $$T_{\text{thread}} = (3514.1\ \text{N})\left(\frac{0.0225\ \text{m}}{2}\right) = 39.534\ \text{N}\cdot\text{m}$$
> $$R_c = \frac{50 + 20}{4} = 17.5\ \text{mm} = 0.0175\ \text{m}$$
> $$T_{\text{collar}} = (0.15)(10\,000\ \text{N})(0.0175\ \text{m}) = 26.250\ \text{N}\cdot\text{m}$$
> $$T_{\text{total}} = 39.534 + 26.250 = 65.784\ \text{N}\cdot\text{m}$$
>
> **Step 2. Combined stress at the core diameter** ($d_c = 25 - 5 = 20\ \text{mm}$)
> $$A_c = \frac{\pi}{4}(20\ \text{mm})^2 = 314.16\ \text{mm}^2$$
> $$\sigma_c = \frac{10\,000\ \text{N}}{314.16\ \text{mm}^2} = 31.83\ \text{MPa}$$
> $$\tau = \frac{16(65\,784\ \text{N}\cdot\text{mm})}{\pi(20\ \text{mm})^3} = 41.88\ \text{MPa}$$
> $$\tau_{\max} = \frac{1}{2}\sqrt{(31.83)^2 + 4(41.88)^2} = 44.80\ \text{MPa}$$
>
> **Step 3. Number of engaged nut threads from bearing pressure**
> $$n = \frac{W}{\pi\,d_m\,t\,p_b} = \frac{10\,000\ \text{N}}{\pi(22.5\ \text{mm})(2.5\ \text{mm})(5.8\ \text{N/mm}^2)} = 9.76 \implies 10\ \text{threads}$$
>
> > [!success] Answer
> > (1) $T_{\text{total}} = 65.78\ \text{N}\cdot\text{m}$; (2) $\tau_{\max} = 44.8\ \text{MPa}$; (3) $n = 10\ \text{threads}$ ($h_{\text{nut}} = 50\ \text{mm}$)

With $n = 10$ threads, the resulting thread shear stresses are $\tau_{\text{screw}} = 10\,000 / [\pi(10)(20)(2.5)] = 6.37\ \text{MPa}$ and $\tau_{\text{nut}} = 10\,000 / [\pi(10)(25)(2.5)] = 5.09\ \text{MPa}$, confirming that bearing wear controls nut height long before thread stripping occurs.

> [!tip] Quick fact
> Two hands on a hand wheel form a couple: $T = F_{\text{hand}} \times D_{\text{wheel}}$. One hand pushing at the end of a lever arm of length $l$: $T = F_{\text{hand}} \times l$.

## 9. Differential and compound screws

Suppose a precision optical mount or a heavy jack requires an advance of only $0.5\ \text{mm}$ per turn under a large axial load. Cutting a single thread of $0.5\ \text{mm}$ pitch produces paper-thin threads that shear off immediately. Conversely, suppose a clamp needs rapid closing without spending extra money on a multi-start thread that loses self-locking. Placing two threaded sections on the same spindle solves both problems cleanly *(Khurmi Ch. 17, pp. 669–672)*.

![[14.6-15-differential-and-compound-screws.webp|520]]
*(a) Differential screw with two same-hand threads ($p_1 > p_2$) giving fine net advance $p_1 - p_2$; (b) compound screw with opposite-hand threads (RH + LH) giving rapid relative travel $p_1 + p_2$. (Schematic after Khurmi Ch. 17, Figs. 17.14 and 17.15, pp. 670–671.)*

| Mechanism | Thread arrangement | Net advance per turn | Ideal torque $T_0$ | Total thread torque $T$ | Engineering purpose |
|---|---|---|---|---|---|
| **Differential screw** | Two threads of the **same hand** (both RH or both LH) with different pitches $p_1 > p_2$ | $L_{\text{net}} = p_1 - p_2$ | $\dfrac{W(p_1 - p_2)}{2\pi}$ | $T_1 - T_2$ (or $T_1 + T_2$ if both resist the same turn; verify by FBD) | Very slow, fine adjustment and high mechanical advantage using coarse, strong threads |
| **Compound screw** | Two threads of **opposite hands** (one RH, one LH), pitches $p_1$ and $p_2$ (often equal) | $L_{\text{net}} = p_1 + p_2$ | $\dfrac{W(p_1 + p_2)}{2\pi}$ | $T_1 + T_2$ | Fast movement (such as turnbuckles and rapid vises) while keeping small self-locking pitches |

*(Khurmi Ch. 17, pp. 669–672)*

In both cases, overall efficiency remains $\eta = T_0 / T$. Because a differential screw subtracts two sturdy pitches to get a tiny net lift while friction losses act at both threads, its mechanical advantage is high and its efficiency is quite low.

> [!tip] Quick fact
> - **Differential screw** (same hand, $p_1 \ne p_2$): net advance per revolution $= p_1 - p_2$ (fine motion, strong coarse threads).
> - **Compound screw** (opposite hands, RH + LH): net relative travel per revolution $= p_1 + p_2$ (fast motion, remains self-locking).

## 10. Self-checks

> [!question]- 1. For the screw of Worked Example 1, find the thread torque needed to lower the $10\ \text{kN}$ load when collar friction is neglected.
> > [!success]- Answer
> > $T_{\text{lower}} = \dfrac{W d_m}{2}\cdot\dfrac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = (10\,000)(0.025)\dfrac{0.15 - 0.07958}{1 + (0.15)(0.07958)} = 17.40\ \text{N}\cdot\text{m}$. Because $T_{\text{lower}} > 0$, the screw is self-locking and must be driven downward.

> [!question]- 2. A square-threaded screw has a mean diameter of $40\ \text{mm}$, a lead of $16\ \text{mm}$, and $\mu = 0.10$. Is it self-locking?
> > [!success]- Answer
> > $\tan\alpha = 16 / (\pi \times 40) = 0.1273$, which exceeds $\mu = 0.10$. Because $\tan\alpha > \mu$, the screw overhauls and the load will spin it backward unless held.

> [!question]- 3. An Acme screw ($29^\circ$) has $d_m = 30\ \text{mm}$, $L = 6\ \text{mm}$, and $\mu = 0.12$. Find the thread torque to raise $20\ \text{kN}$ (no collar) and the thread efficiency.
> > [!success]- Answer
> > $\tan\alpha = 6 / (\pi \times 30) = 0.06366$; $\mu' = 0.12 / \cos 14.5^\circ = 0.12395$. $T = (20\,000)(0.015)\dfrac{0.06366 + 0.12395}{1 - (0.12395)(0.06366)} = 56.73\ \text{N}\cdot\text{m}$. $\eta = \dfrac{WL}{2\pi T} = \dfrac{(20\,000)(0.006)}{2\pi(56.73)} = 33.67\ \%$.

> [!question]- 4. Why does collar friction add to the required torque both when raising and when lowering a load?
> > [!success]- Answer
> > The thrust collar sits perpendicular to the screw axis, so collar friction opposes rotation in whichever direction the shaft turns regardless of whether the load moves up or down.

> [!question]- 5. A triple-start screw of $5\ \text{mm}$ pitch turns at $120\ \text{rpm}$. Find the linear speed of the nut.
> > [!success]- Answer
> > $L = 3 \times 5 = 15\ \text{mm}$; $V_L = L N / 60 = (15)(120)/60 = 30\ \text{mm/s}$ ($1.8\ \text{m/min}$).

> [!question]- 6. Prove in two lines why a self-locking square-threaded screw stays below 50 % efficiency.
> > [!success]- Answer
> > Self-locking requires $\alpha \le \phi$. At the upper limit $\alpha = \phi$, $\eta = \tan\phi / \tan 2\phi = (1 - \tan^2\phi)/2 < 0.50$, and efficiency drops further for any $\alpha < \phi$.

> [!question]- 7. Rank square, Acme, and V-threads from lowest to highest raising torque for the same $W$, $d_m$, $L$, and $\mu$.
> > [!success]- Answer
> > Square ($\sec 0^\circ = 1.000$) lowest, Acme ($\sec 14.5^\circ = 1.033$) slightly higher, and V-thread ($\sec 30^\circ = 1.155$) highest.

> [!question]- 8. In Worked Example 2, the thread is changed to double-start with the same $6\ \text{mm}$ pitch while keeping nut speed at $300\ \text{mm/min}$. What happens to screw speed $N$, torque, and efficiency?
> > [!success]- Answer
> > The lead doubles to $12\ \text{mm}$, so $N = 300/12 = 25\ \text{rpm}$ (half as fast). Doubling $\tan\alpha$ raises the required torque per turn, reduces shaft speed, and raises overall efficiency.

> [!question]- 9. Why are power-screw nuts normally made of bronze or cast iron while the screw spindle is steel?
> > [!success]- Answer
> > Dissimilar metals lower friction and prevent galling under continuous sliding, and the softer nut wears preferentially so the smaller, cheaper nut is replaced instead of the long steel screw.

> [!question]- 10. A differential screw has right-hand threads of $10\ \text{mm}$ pitch and $8\ \text{mm}$ pitch. What is the net advance per revolution, and how does it compare with a compound screw using the same two pitches?
> > [!success]- Answer
> > Differential screw (same hand): $L_{\text{net}} = 10 - 8 = 2\ \text{mm/rev}$. Compound screw (opposite hands): $L_{\text{net}} = 10 + 8 = 18\ \text{mm/rev}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Raising or lowering torque with collar friction (square or Acme)
- **Spot it:** Givens include axial load $W$, major or mean diameter, pitch $p$ (and number of starts $n$), thread friction $\mu$, collar diameters $D_o, D_i$ (or $D_c$), collar friction $\mu_c$, and a hand-wheel or lever force.
- **3-Minute Steps:**
  1. Compute $d_m = d_o - p/2$ (skip if mean diameter is already given) and $L = n\,p$.
  2. Compute $\tan\alpha = L / (\pi d_m)$.
  3. Set $\mu' = \mu$ for square, $\mu' = \mu / \cos 14.5^\circ = 1.033\mu$ for Acme, or $\mu' = \mu / \cos 15^\circ = 1.035\mu$ for metric trapezoidal.
  4. Compute thread torque:
     - Raising: $T_t = \dfrac{W d_m}{2}\dfrac{\tan\alpha + \mu'}{1 - \mu'\tan\alpha}$
     - Lowering: $T_t = \dfrac{W d_m}{2}\dfrac{\mu' - \tan\alpha}{1 + \mu'\tan\alpha}$
  5. Compute collar torque $T_c = \mu_c W R_c$ with $R_c = (D_o + D_i)/4$ (uniform wear), then add: $T_{\text{total}} = T_t + T_c$.
  6. For a lever arm, $l = T_{\text{total}}/F$; for a two-hand wheel, $D_{\text{wheel}} = T_{\text{total}}/F_{\text{each hand}}$.
- **Traps & conventions:** Never plug $d_o$ into $\tan\alpha$ or $T_t$. Never use $29^\circ$ instead of $14.5^\circ$ for Acme. Always **add** $T_c$ even when lowering.
- **Sanity check:** For typical jacks ($\mu \approx 0.15$), $T_c$ is often 40 to 55 % of $T_{\text{total}}$, and overall efficiency falls in 12 to 25 %.

### Pattern 2: Self-locking vs. overhauling check
- **Spot it:** Question asks "Is the screw self-locking?", "Will the load descend on its own?", or "Find the minimum $\mu$ (or maximum lead) to prevent overhauling."
- **3-Minute Steps:**
  1. Compute $\tan\alpha = L / (\pi d_m)$.
  2. Compute $\mu' = \mu\sec\beta$.
  3. Compare directly: if $\mu' \ge \tan\alpha$, it is **self-locking**; if $\mu' < \tan\alpha$, it **overhauls**.
- **Traps & conventions:** Check self-locking on the threads alone unless the problem explicitly asks whether collar friction holds the load.
- **Sanity check:** If $\eta_{\text{thread}} \ge 50\ \%$, the screw cannot be self-locking.

### Pattern 3: Motor power and overall efficiency
- **Spot it:** Givens include linear nut speed $V_L$ (in mm/min or m/min) or screw speed $N$ (in rpm) and ask for kW (or hp) and $\eta$.
- **3-Minute Steps:**
  1. Find $T_{\text{total}}$ via Pattern 1.
  2. Convert speed: $N = V_L / L$ (match mm/min with mm/rev), then $\omega = 2\pi N / 60$.
  3. Input power $P_{\text{in}} = T_{\text{total}}\,\omega$ (W); output power $P_{\text{out}} = W\,V_L$ (with $V_L$ in m/s).
  4. Efficiency $\eta = P_{\text{out}} / P_{\text{in}} = W L / (2\pi T_{\text{total}})$.
- **Traps & conventions:** Keep $T_{\text{total}}$ in $\text{N}\cdot\text{m}$ when multiplying by $\omega$ in rad/s so power comes out in watts.
- **Sanity check:** Always cross-check $\eta = T_0/T_{\text{total}}$ against $P_{\text{out}}/P_{\text{in}}$; both must match identically.

### Pattern 4: Core combined stress and nut height (thread bearing / shear)
- **Spot it:** Givens include allowable bearing pressure $p_b$, core stresses $\sigma_c$ and $\tau$, or a request for nut height $h$ and number of engaged threads $n$.
- **3-Minute Steps:**
  1. Find core diameter $d_c = d_o - p$ and area $A_c = (\pi/4)d_c^2$.
  2. Compute $\sigma_c = W / A_c$, $\tau = 16 T / (\pi d_c^3)$, and $\tau_{\max} = \frac{1}{2}\sqrt{\sigma_c^2 + 4\tau^2}$.
  3. Find engaged threads from bearing pressure: $n = W / (\pi d_m t p_b)$ with $t = p/2$; round **up** to an integer, then $h_{\text{nut}} = n\,p$.
  4. Verify thread shear if asked: $\tau_{\text{screw}} = W / (\pi n d_c t)$.
- **Traps & conventions:** Bearing area uses $d_m$ ($\pi d_m t n$), screw shear uses $d_c$ ($\pi d_c t n$), and nut shear uses $d_o$ ($\pi d_o t n$).
- **Sanity check:** Nut height $h_{\text{nut}}$ is typically $1.0 d_o$ to $2.0 d_o$, and thread shear stress is much lower than core shear stress.

### Pattern 5: Differential and compound screw travel
- **Spot it:** Two thread pitches $p_1$ and $p_2$ on one spindle; the question asks for net advance per turn or mechanical advantage.
- **3-Minute Steps:**
  1. Same hand (differential): $L_{\text{net}} = |p_1 - p_2|$.
  2. Opposite hands (compound / turnbuckle): $L_{\text{net}} = p_1 + p_2$.
  3. Ideal torque $T_0 = W L_{\text{net}} / (2\pi)$; ideal mechanical advantage $\text{IMA} = 2\pi R_{\text{handle}} / L_{\text{net}}$.
- **Traps & conventions:** Never confuse "same hand" (subtracts pitches) with "opposite hands" (adds pitches).
- **Sanity check:** A differential screw moves far less than either pitch alone; a compound screw moves faster than either pitch alone.

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Core diameter (square thread) | $d_c = d_o - p$ | $d_o$ major dia., $p$ pitch (mm or m) |
| Mean diameter (square / Acme) | $d_m = d_o - p/2 = (d_o + d_c)/2$ | mm or m |
| Lead | $L = n\,p$ | $n$ = number of thread starts |
| Lead (helix) angle | $\tan\alpha = L / (\pi d_m)$ | $\alpha$ in degrees or radians |
| Friction angle | $\tan\phi = \mu$ | $\mu$ = thread friction coefficient |
| Effective friction (sloping flanks) | $\mu' = \mu\sec\beta = \mu / \cos\beta$; $\phi' = \arctan\mu'$ | $\beta$ = half included angle |
| Effort to raise | $P_r = W\,\dfrac{\tan\alpha + \mu'}{1 - \mu'\tan\alpha} = W\tan(\alpha + \phi')$ | N |
| Effort to lower | $P_l = W\,\dfrac{\mu' - \tan\alpha}{1 + \mu'\tan\alpha} = W\tan(\phi' - \alpha)$ | N |
| Thread torque | $T_{\text{thread}} = P\,d_m / 2$ | $\text{N}\cdot\text{m}$ (with $d_m$ in m) |
| Collar torque (uniform wear) | $T_c = \mu_c W R_c$, $R_c = (D_o + D_i)/4$ | $\text{N}\cdot\text{m}$ |
| Collar torque (uniform pressure) | $T_c = \dfrac{2}{3}\mu_c W \dfrac{R_o^3 - R_i^3}{R_o^2 - R_i^2}$ | $\text{N}\cdot\text{m}$ |
| Total torque | $T_{\text{total}} = T_{\text{thread}} + T_{\text{collar}}$ | Added in both raising and lowering |
| Self-locking condition | $\mu' \ge \tan\alpha$ (or $\phi' \ge \alpha$) | Dimensionless |
| Nut linear speed and screw rpm | $V_L = L N / 60$; $N = V_L / L$ | $V_L$ in m/s (with $L$ in m, $N$ in rpm) |
| Input and output power | $P_{\text{in}} = T_{\text{total}}(2\pi N / 60)$; $P_{\text{out}} = W V_L$ | W |
| Overall efficiency | $\eta = \dfrac{W L}{2\pi T_{\text{total}}} = \dfrac{T_0}{T_{\text{total}}}$, $T_0 = \dfrac{W d_m}{2}\tan\alpha$ | Ratio or % |
| Square-thread efficiency (no collar) | $\eta = \dfrac{\tan\alpha}{\tan(\alpha + \phi)}$; $\eta_{\max} = \dfrac{1 - \sin\phi}{1 + \sin\phi}$ | At $\alpha_{\text{opt}} = 45^\circ - \phi/2$ |
| Core direct and torsional stress | $\sigma_c = \dfrac{4W}{\pi d_c^2}$; $\tau = \dfrac{16 T}{\pi d_c^3}$ | MPa (with N and mm) |
| Combined core shear stress | $\tau_{\max} = \dfrac{1}{2}\sqrt{\sigma_c^2 + 4\tau^2}$ | MPa |
| Thread shear (screw and nut) | $\tau_s = \dfrac{W}{\pi n d_c t}$; $\tau_n = \dfrac{W}{\pi n d_o t}$ | $n$ = engaged threads, $t = p/2$ |
| Thread bearing pressure and nut height | $p_b = \dfrac{W}{\pi d_m t n}$; $h_{\text{nut}} = n\,p$ | MPa (N/mm²) |
| Differential and compound lead | Differential: $L_{\text{net}} = p_1 - p_2$; Compound: $L_{\text{net}} = p_1 + p_2$ | mm or m per rev |

| Thread profile | $\beta$ | $\sec\beta$ |
|---|---|---|
| Square | $0^\circ$ | $1.000$ |
| Acme | $14.5^\circ$ | $1.033$ |
| Metric trapezoidal | $15^\circ$ | $1.035$ |
| Unified / American V | $30^\circ$ | $1.155$ |

## Appendix B. Board traps

1. **Mean diameter vs. major diameter.** Always use $d_m = d_o - p/2$ for $\tan\alpha$ and thread torque; using $d_o$ directly understates $\tan\alpha$ and overstates torque.
2. **Core diameter for shaft stress.** Core axial and torsional stresses act on $d_c = d_o - p$, never on $d_m$ or $d_o$.
3. **Lead vs. pitch on multi-start screws.** Always put $L = n\,p$ into $\tan\alpha = L/(\pi d_m)$ and $N = V_L/L$.
4. **Sign flip between raising and lowering.** Raising uses $\tan(\alpha + \phi')$; lowering uses $\tan(\phi' - \alpha)$.
5. **Collar torque is always added.** Even when lowering a load, collar friction opposes shaft rotation, so $T_{\text{total,lower}} = T_{\text{lower}} + T_{\text{collar}}$.
6. **Collar mean radius vs. mean diameter.** For $D_o$ and $D_i$, the mean collar **radius** is $R_c = (D_o + D_i)/4$; dividing by $2$ gives the mean diameter $D_c$ and doubles $T_c$.
7. **Half-angle $\beta$ on Acme and V-threads.** Use $\beta = 14.5^\circ$ for Acme ($\sec 14.5^\circ = 1.033$) and $\beta = 30^\circ$ for V-threads ($\sec 30^\circ = 1.155$), never the full included angle.
8. **Symbol swaps across textbooks.** Faires and Llovido use $\lambda$ for lead angle, $\beta$ for friction angle, and $\phi = 14.5^\circ$ for Acme flank half-angle; verify which symbol means what before plugging into a formula.
9. **Self-locking condition.** A screw self-locks only when $\mu' \ge \tan\alpha$; a negative $T_{\text{lower}}$ signals an overhauling screw that needs a brake.
10. **Overall vs. thread-only efficiency.** Never apply $\tan\alpha/\tan(\alpha + \phi)$ when a thrust collar is present; use $\eta = WL/(2\pi T_{\text{total}})$.
11. **Two-hand wheel vs. one-hand lever.** Two hands on opposite sides of a wheel create a couple $T = F\,D_{\text{wheel}}$; one hand on a lever arm creates $T = F\,l$.
12. **50 % efficiency ceiling.** Any self-locking screw must have $\eta < 50\ \%$; if your calculation gives $55\ \%$ for a self-locking jack, recheck your arithmetic.
13. **Ball screws are never self-locking.** Rolling friction gives $\eta > 90\ %$, which guarantees $\mu' < \tan\alpha$.
14. **Acme vs. metric trapezoidal angle.** Inch Acme is $29^\circ$; ISO metric trapezoidal is $30^\circ$.
15. **Horizontal axial loads.** $W$ represents any force parallel to the screw axis (such as a lathe carriage or horizontal press), whether vertical or horizontal.
16. **Nut height rounding.** Always round the required number of engaged threads $n$ **up** to the next whole number before computing $h_{\text{nut}} = n\,p$.

## Appendix C. Source index

**Mallare, Lesson 06 Power Screws (29 slides)**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Definition and lead screw photo | 1 |
| 3 | Fasteners vs. power screws | 1 |
| 4 | Applications and hand screw press | 1 |
| 5 | Thread forms and screw jack schematic | 1.1, 8.3 |
| 6 | Pitch, lead, lead angle, speed, multi-start diagram | 2 |
| 7 | Unwrapped thread development and forces | 3.1 |
| 8 to 9 | Torque to raise a load | 3.2 |
| 10 to 11 | Torque to lower a load | 3.3 |
| 12 | Effective coefficient of friction on sloping flank | 4 |
| 13 | Raising torque across thread profiles | 4 |
| 14 | Lowering torque, self-locking, car scissor jack | 4, 5 |
| 15 | Thread profile friction multipliers | 4 |
| 16 | Thrust collar friction and total torque | 6 |
| 17 | Input and output power, collar-and-nut diagram | 7 |
| 18 | Efficiency, 50 % self-locking ceiling, efficiency plot | 7 |
| 19 | Thread profile comparison matrix | 4 |
| 20 to 22 | Example 17.1 (hand-wheel screw jack) | 8.3 (Worked Example 1) |
| 23 to 25 | Example 17.2 (motor-driven horizontal screw) | 8.3 (Worked Example 2) |
| 26 to 28 | Example 17.3 (broaching machine nut) | 8.3 (Worked Example 3) |
| 29 | End slide | not used (title) |

**Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 17 Power Screws (pp. 624–676)**

| Pages | Content | Section |
|---|---|---|
| 624–626 | Introduction, materials, square/Acme/buttress profiles | 1, 1.1 |
| 632–637 | Multiple threads, raising/lowering torque, efficiency, maximum efficiency, Examples 17.1–17.3 | 2, 3, 7, 8.3 |
| 640–643 | Efficiency vs. helix angle, self-locking limit, Tables 17.5–17.6 (friction), Acme threads | 4, 5, 6.1, 7 |
| 643–644 | Example 17.6 (Acme lathe lead screw) | 8.3 (Worked Example 4) |
| 644–647 | Stresses in power screws, Table 17.7 (bearing pressures), Example 17.7 (double-start stress & nut) | 8.1, 8.3 (Worked Example 5) |
| 658–660 | Design of screw jack (step-by-step procedure, uniform pressure vs. wear, buckling) | 6, 8.2 |
| 669–672 | Differential and compound screws | 9 |

**Llovido, Machine Design Reviewer (2012), Section G Power Screws (pp. 28–30)**

| Page | Content | Section |
|---|---|---|
| 28 | Definition, thread proportions (Faires $h = 0.5p$ Acme, $0.663p$ buttress) | 1.1 |
| 29–30 | Faires symbol convention ($\lambda, f, \beta, \phi$), torque, collar friction, efficiency, self-locking | 4 (note), Appendix B |

**Figures embedded (`.webp` in `Images/`)**

| File | Source / basis | Section |
|---|---|---|
| `14.6-01-screw-efficiency-versus-lead-angle.webp` | Redrawn efficiency curves (Mallare L06 slide 18 / Khurmi Fig. 17.5) | 7 |
| `14.6-02-lead-screw-and-nut.webp` | Mallare L06, slide 2 | 1 |
| `14.6-03-screw-press.webp` | Mallare L06, slide 4 | 1 |
| `14.6-04-power-thread-forms.webp` | Mallare L06, slide 5 | 1.1 |
| `14.6-05-screw-jack-and-thrust-collar.webp` | Mallare L06, slide 5 | 8.3 |
| `14.6-06-single-double-four-start.webp` | Mallare L06, slide 6 | 2 |
| `14.6-07-development-of-a-screw.webp` | Mallare L06, slide 7 | 3.1 |
| `14.6-08-forces-raising-load.webp` | Mallare L06, slide 8 | 3.2 |
| `14.6-09-forces-lowering-load.webp` | Mallare L06, slide 10 | 3.3 |
| `14.6-10-flank-angle-normal-reaction.webp` | Mallare L06, slide 12 | 4 |
| `14.6-11-car-scissor-jack.webp` | Mallare L06, slide 14 | 5 |
| `14.6-12-thrust-bearing-rotating-nut.webp` | Mallare L06, slide 16 | 6 |
| `14.6-13-collar-and-nut-forces.webp` | Mallare L06, slide 17 | 7 |
| `14.6-14-power-screw-stresses-and-nut-bearing.webp` | Schematic after Khurmi Ch. 17, pp. 644–646 | 8 |
| `14.6-15-differential-and-compound-screws.webp` | Schematic after Khurmi Ch. 17, Figs. 17.14–17.15 | 9 |

[^ex17-6-round]: Khurmi rounds $\tan\alpha$ to $0.055$ and $\mu'$ to $0.155$ in intermediate steps; this gives $T = 24.565\ \text{N}\cdot\text{m}$, $P_{\text{in}} = 77\ \text{W}$, and $\eta = 13\ \%$. Carrying full precision gives $T = 24.571\ \text{N}\cdot\text{m}$, $P_{\text{in}} = 77.19\ \text{W}$, and $\eta = 12.95\ \%$. *(Khurmi Ch. 17, pp. 643–644)*
