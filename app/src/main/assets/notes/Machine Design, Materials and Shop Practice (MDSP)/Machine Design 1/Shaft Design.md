---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Shafts & keys"
subtopic:
  - Shaft types, materials and manufacture
  - Power, torque and empirical sizing
  - Pure torsion, solid and hollow shafts
  - Two-plane bending and combined loading
  - Equivalent twisting and bending moments
  - Combined axial thrust, bending and torsion
  - ASME shock and fatigue factors
  - Torsional and lateral rigidity
concepts:
  - transmission shaft, machine shaft, axle and spindle
  - P = 2 pi N T / 60
  - PSME and Machinery's Handbook empirical shafting formulas
  - polar section modulus and equal-strength hollow replacement
  - two-plane load resolution
  - maximum shear stress (Tresca) theory
  - maximum normal stress (Rankine) theory
  - ASME allowable stresses and keyway reduction
  - column factor for axial compressive thrust
  - km and kt shock and fatigue factors
  - stress concentration at fillets and keyways
  - angle of twist and lateral deflection limits
sources:
  - "Mallare, Lesson 03 Shaft Loading and Combined Stress Design (with solution), slides 1-96"
  - "Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 14 Shafts, pp. 509-546"
  - "Llovido, Machine Design Reviewer (2012), Section B Shafts, pp. 7-12"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
  - shafts
semester: 4th Year - 1st Semester
needs:
  - "[[Variable Stresses and Fatigue]]"
  - "[[Torsion]]"
  - "[[Bending]]"
---
# Shaft Design

> [!abstract] Overview
> - **Section 1** defines shafts, axles, and spindles, compares transmission and machine shafts, and covers shaft steels, ASME allowable stresses, manufacturing processes, and standard commercial sizes.
> - **Section 2** connects power, torque, and speed, then derives and applies the PSME / Machinery's Handbook empirical sizing formulas in both IP and SI units.
> - **Section 3** sizes solid and hollow shafts in pure torsion and establishes equal-strength and equal-diameter hollow comparisons. Worked Examples 1 to 3 and 16.
> - **Section 4** resolves belt and gear loads into vertical and horizontal planes to find the resultant bending moment and sizes shafts in pure bending. Worked Example 4.
> - **Section 5** combines bending, torsion, and axial thrust through the equivalent twisting moment (Tresca), the equivalent bending moment (Rankine), and the column-factored bending moment. Worked Examples 5 to 9.
> - **Section 6** applies the ASME shock and fatigue factors $k_m$ and $k_t$ to rotating shafts and explains stress concentration at shoulders and keyways. Worked Examples 10 to 14.
> - **Section 7** sizes shafts for torsional rigidity (angle of twist) and checks lateral deflection and bearing spacing. Worked Example 15.
> - **Section 8** summarizes the complete shaft design sequence, followed by Worked Examples 1 to 16 (Sections 9 to 12), folded self-checks (Section 13), the 3-Minute Solving Guide, and Appendices A to C.

**Sources.** Mallare, *Shaft Loading and Combined Stress Design* (96-slide version with solutions), cited as *(Mallare L03, slide n)*. Khurmi and Gupta, *A Textbook of Machine Design* (14th ed.), Chapter 14 (*Shafts*), cited as *(Khurmi Ch. 14, p. n)*. Agerico U. Llovido, *Machine Design Reviewer* (2012), Section B (*Shafts*), cited as *(Llovido Sec. B, p. n)*. Example numbers (14.1, 14.2, and so on) follow Mallare's deck and Khurmi's numbering.

**How to read this pack.** Almost every shaft sizing problem follows four steps: compute the torque from power and speed, find the maximum resultant bending moment across two perpendicular planes, combine $M$ and $T$ (with $k_m$ and $k_t$) into an equivalent moment, and solve a single cube-root formula for the diameter (or a fourth-root formula when a twist limit controls). Sections 3 to 7 add one layer at a time to that chain, and Sections 9 to 12 work all 16 examples in full.

**Assumed background.** Elastic torsion ($\tau = Tr/J$, $\theta = TL/(JG)$) and solid-versus-hollow ratios come from [[Torsion]]. Shear and bending moment diagrams and the flexure formula ($\sigma = Mc/I$) come from [[Bending]]. Completely reversed rotating bending ($R = -1$), notch sensitivity, and stress concentration come from [[Variable Stresses and Fatigue]]. Basic stresses, elastic constants, and factors of safety come from [[Introduction to Machine Design]]. Notation follows the course deck: $S_s$ or $\tau$ for shear stress, $S_t$ or $\sigma_b$ for bending stress, $G$ for shear modulus, and $\theta$ for angle of twist in radians (written $\phi$ in [[Torsion]]). The related question-bank topic is [[Shafts & keys]].

## 1. Shaft types and materials

Picture an electric motor bolted to a steel baseplate driving a centrifugal pump or an overhead belt-driven line across a factory bay. Connecting the motor to the driven wheels is a machined round steel bar resting inside two rolling bearings, stepped at shoulders so the bearings cannot slide sideways, and slotted with rectangular keyways so pulleys and gears lock onto it. Every turn of that bar carries twisting torque down its length while the belts and gear teeth pull sideways on it and bend it like a beam. A shaft fails in service by yielding under an overload, cracking in fatigue at a sharp shoulder fillet or keyway corner, or twisting so far that gears lose mesh and cutting tools chatter.

> [!info] Shaft
> A **shaft** is a rotating machine element, usually circular in cross-section, used to transmit power from one part to another, or from a machine that produces power to a machine that absorbs it.
>
> *(Mallare L03, slide 3; Khurmi Ch. 14, p. 509)*

> [!info] Axle and spindle
> An **axle** is a stationary machine element similar in shape to a shaft that supports rotating wheels, drums, or rope sheaves and carries **bending moment only** (no torque). A **spindle** is a short rotating shaft on a machine tool that imparts motion directly to a cutting tool (drill press spindle) or workpiece (lathe spindle).
>
> *(Khurmi Ch. 14, p. 510; Llovido Sec. B, p. 7)*

| Feature | **Transmission shaft** | **Machine shaft** |
|---|---|---|
| Function | Transmits power between the source (prime mover) and the machines absorbing it | Forms an integral part of the machine itself |
| Examples | Line shafts, main shafts, countershafts, jackshafts, headshafts | Engine crankshafts, gearbox main shafts |

*(Mallare L03, slides 4 and 5; Llovido Sec. B, p. 7)*

![[14.3-03-types-of-shafts.webp|480]]
*Kinds of shaft: transmission, input, line, machine, spindle, crank, counter and output shafts. Slide 3.*

![[14.3-04-ship-propeller-shaft-line.webp|380]]
*Transmission shafting on a ship: line shaft, bearings, stern tube and tail shaft to the propeller. Slide 6.*

![[14.3-05-crankshaft-machine-shaft.webp|360]]
*A crankshaft: a machine shaft forming part of the machine itself. Slide 7.*

**Transmission shafts always carry bending as well as torque**, because the pulleys, sprockets, and gears mounted on them apply transverse forces. That combined loading is why most of shaft design deals with bending and torsion together. *(Mallare L03, slide 5)*

Common shaft duties show how the environment sets the geometry *(Mallare L03, slides 6, 7, 14 and 15)*:

- Automotive driveshafts (propeller shafts) connect the transmission output to the rear differential. They are built as **thin-walled hollow tubes** to lower rotational inertia and raise the critical whirling speed, which prevents whipping at highway rpm.
- Marine propulsion shafts link the reduction gear to the propeller over a long hull span. They endure continuous torsion combined with a steady **axial compressive thrust** from the propeller.
- Cooling tower fan shafts run from an external motor to a right-angle gearbox in wet, corrosive air, so they use long composite or stainless steel floating tubes.
- Engine camshafts convert rotary motion into linear actuation to open and close cylinder valves. Driven internally by a timing belt or chain, they carry cyclic transverse bending at the journals along with driving torque.[^camshaft]
- Centrifugal pump shafts support the rotating impeller inside the volute and carry continuous torque alongside unbalanced hydraulic radial forces and corrosive fluid contact.
- High-torque, low-speed shafts such as sugar mill roller drives turn at **3 to 10 rpm** under enormous torque; they use solid forged shafts often 300 to 500 mm in diameter. Clarifier and thickener centre shafts are sized on peak stall torque so a jammed rake does not yield the shaft.
- Concentric hollow shafts save weight or provide internal routing, as in turbofan engines (where the low-pressure shaft runs inside the high-pressure shaft) and wind turbine main shafts (which route hydraulic and electrical lines through the bore).

**Mounted elements are modelled as concentrated loads.** A belt pulley transmits torque through the difference of its tight and slack tensions and pulls sideways on the shaft with their sum. A gear or sprocket transmits torque at its pitch radius and applies tangential and radial tooth forces. For shaft sizing, tooth kinematics are not required; each mounted element reduces to a known force vector and torque at its axial station. *(Mallare L03, slide 8)*

> [!tip] Quick fact
> An **axle** is stationary and carries **bending only**; a **shaft** rotates and transmits **torque** (usually with bending); a **spindle** is a short machine-tool shaft. For a belt pulley, the sum of tensions bends the shaft and the difference twists it.

### 1.1 Materials and ASME allowable stresses

A shaft steel needs five properties: **high strength**, **good machinability** (for cutting shoulders, threads, and keyways), **low notch sensitivity** (so fillets and keyways do not trigger brittle fatigue cracks), **good heat-treatment response**, and **high wear resistance** at bearing journals. *(Khurmi Ch. 14, p. 510)*

Ordinary transmission shafts use plain carbon steels (grades 40C8, 45C8, 50C4, and 50C12 in IS notation, or SAE 1020 to 1045 in American practice). High-strength or heavy-shock shafts use alloy steels such as nickel, nickel-chromium, or chrome-vanadium steel. *(Khurmi Ch. 14, p. 510)*

| Steel grade (IS) | Ultimate tensile strength, MPa | Yield strength, MPa |
|---|---|---|
| 40C8 | 560 to 670 | 320 |
| 45C8 | 610 to 700 | 350 |
| 50C4 | 640 to 760 | 370 |
| 50C12 | 700 min | 390 |

*(Khurmi Ch. 14, Table 14.1, p. 510)*

When no specific factor of safety is given, the **ASME code for transmission shafting** sets maximum permissible working stresses for commercial steel shafting *(Khurmi Ch. 14, Art. 14.7, p. 511)*:

| Stress type | Without keyway allowance | With keyway allowance (25% reduction) | Under definite physical specifications |
|---|---|---|---|
| **Shear stress** ($S_s$ or $\tau$) | 56 MPa (8000 psi) | **42 MPa** (6000 psi) | $\min(0.30\,\sigma_{el},\; 0.18\,\sigma_u)$ |
| **Tensile / bending stress** ($S_t$ or $\sigma_t$) | 112 MPa (16 000 psi) | **84 MPa** (12 000 psi) | $\min(0.60\,\sigma_{el},\; 0.36\,\sigma_u)$ |

If a keyway is cut into a shaft purchased under definite physical specifications, both permissible stresses from the right-hand column are **reduced by 25 %**. That 25 % penalty accounts for two physical losses at once: the slot removes cross-sectional material at the outer radius (where torsional and bending stresses peak), and its sharp internal corners concentrate stress. Notice that 42 MPa in Worked Examples 1 and 7 is this exact ASME commercial-shafting shear limit with a keyway. *(Khurmi Ch. 14, p. 511)*

> [!tip] Quick fact
> ASME commercial steel shafting limits: **56 MPa shear / 112 MPa tension** without keyways; **42 MPa shear / 84 MPa tension** with keyways (a **25 %** reduction). For specified steels, $\tau_{\text{all}} = \min(0.30\,\sigma_{el},\, 0.18\,\sigma_u)$, reduced 25 % if keyed.

### 1.2 Manufacture

| Process | Physical effect and shop use |
|---|---|
| **Hot rolling** | Bulk forming of round bar stock; produces sound grain structure, rough surface scale, and loose dimensional tolerances |
| **Cold drawing or cold rolling** | Pulls or rolls the bar at room temperature; strain hardening raises yield and tensile strength and leaves a smooth, accurate surface |
| **Turning and grinding** | Precision finishing of bearing seats, shoulders, and retaining-ring grooves |
| **Forging** | Large power shafts (turbines, marine propulsion); preserves continuous longitudinal grain flow along the shaft before final lathe turning |

*(Mallare L03, slide 9; Khurmi Ch. 14, p. 510)*

**Why cold-rolled shafts can warp during machining:** cold drawing leaves higher internal **residual stresses** in the outer skin than hot rolling does. When a machinist mills a long keyway or slot through that stressed skin, the unbalanced internal forces relax and bow the shaft out of straightness. *(Khurmi Ch. 14, p. 510)*

![[14.3-08-cold-drawing-die.webp|420]]
*Cold drawing: the hot-rolled bar is pulled through a carbide die for a smooth, accurate, stronger surface. Slide 9.*

### 1.3 Standard sizes

Sizing shafts to commercial bar stock avoids custom turning down from an oversize blank and matches off-the-shelf rolling bearings and bushings. Commercial transmission shafts are supplied in standard lengths of **5 m, 6 m, and 7 m** *(Khurmi Ch. 14, p. 510)*, which is why longer runs are joined with couplings ([[Keys and Couplings]]).

Two standard metric diameter series appear in the sources:

| Diameter range | Mallare slide 10 increment | Khurmi Art. 14.5 series |
|---|---|---|
| Up to 25 mm | 0.5 mm | |
| 25 to 50 mm | 1 mm | 25 to 60 mm in 5 mm steps |
| 50 to 100 mm | 2 mm | 60 to 110 mm in 10 mm steps |
| 100 to 200 mm | 5 mm | 110 to 140 mm in 15 mm steps; 140 to 500 mm in 20 mm steps |

*(Mallare L03, slide 10; Khurmi Ch. 14, p. 510)*

Any computed diameter is a **minimum required value**; the selected diameter is the **next standard size above it**.[^standard-sizes]

> [!tip] Quick fact
> Round the computed diameter up, never down, to the next standard size. Standard commercial shaft lengths are **5 m, 6 m, and 7 m**.

## 2. Power and empirical sizing

### 2.1 Power and torque

Power is the rate of doing rotational work: torque multiplied by angular velocity. Because $T = P/\omega$, a low-speed shaft carries far more torque than a high-speed shaft at the same power. That inverse relation explains why a 50 kW electric motor turning at 1800 rpm needs a slender shaft, whereas a 50 kW sugar-mill roller turning at 5 rpm needs a massive forged steel shaft.

$$P = T\omega = \frac{2\pi N T}{60}$$

*(Mallare L03, slide 13)*

| Unit system | Formula | Torque solved directly |
|---|---|---|
| SI: $P$ in W, $T$ in N·m, $N$ in rpm | $P = \dfrac{2\pi N T}{60}$ | $T = \dfrac{60\,P}{2\pi N}$ (N·m) |
| SI shortcut: $P$ in kW, $T$ in N·m, $N$ in rpm | $P = \dfrac{NT}{9550}$ | $T = \dfrac{9550\,P}{N}$ (N·m) |
| English (IP): $P$ in hp, $T$ in lb·in, $N$ in rpm | $P = \dfrac{TN}{63\,025}$ | $T = \dfrac{63\,025\,P}{N}$ (lb·in) |

Multiply torque in N·m by **1000** to get N·mm before substituting alongside stresses in MPa ($\text{N/mm}^2$).

> [!tip] Quick fact
> Put $P$ in **watts** inside $T = 60P/(2\pi N)$: 20 kW is 20 000 W. Convert $T$ from N·m to **N·mm** ($\times 1000$) before dividing by a stress in MPa.

### 2.2 Empirical PSME and Machinery's Handbook formulas

In plant design, engineers often need a fast preliminary shaft diameter before belt angles, pulley weights, and bearing spans are known. The **PSME Code** and **Machinery's Handbook** absorb typical bending and shock into three conservative allowable shear stresses, then plug those stresses straight into $D^3 = 16T/(\pi S_s)$ with $T = 63\,025\,P/N$:

- Main power-transmitting shaft: $S_s = 4000\text{ psi}\ (27.6\text{ MPa}) \implies \dfrac{16 \times 63\,025}{\pi \times 4000} = 80.25 \approx 80$
- Line shaft carrying pulleys: $S_s = 6000\text{ psi}\ (41.5\text{ MPa}) \implies \dfrac{16 \times 63\,025}{\pi \times 6000} = 53.50$
- Small, short shaft or countershaft: $S_s = 8500\text{ psi}\ (58.7\text{ MPa}) \implies \dfrac{16 \times 63\,025}{\pi \times 8500} = 37.76 \approx 38$

| Shaft service | Assumed $S_s$ | IP formula ($P$ in hp, $D$ in in, $N$ in rpm) | SI formula ($P$ in kW, $D$ in mm, $N$ in rpm) |
|---|---|---|---|
| **Main power-transmitting shafts** | 4000 psi (27.6 MPa) | $P = \dfrac{D^3 N}{80}$ | $P = \dfrac{D^3 N}{1.755 \times 10^6}$ |
| **Line shafts carrying pulleys** | 6000 psi (41.5 MPa) | $P = \dfrac{D^3 N}{53.5}$ | $P = \dfrac{D^3 N}{1.1738 \times 10^6}$ |
| **Small, short shafts and countershafts** | 8500 psi (58.7 MPa) | $P = \dfrac{D^3 N}{38}$ | $P = \dfrac{D^3 N}{0.837 \times 10^6}$ |

*(Mallare L03, slide 12; Llovido Sec. B, pp. 11 and 12)*

![[14.3-41-empirical-power-curves.webp|520]]
*Rated power against shaft diameter at 300 rpm for the three PSME / Machinery's Handbook empirical shaft classes. Plotted from the formulas on Mallare L03, slide 12 and Llovido Sec. B, p. 11.*

**The larger the divisor constant, the lower the assumed allowable stress and the less power the same shaft may carry.** At $D = 2\text{ in}$ and $N = 300\text{ rpm}$, the same bar is rated 30.0 hp as a main shaft, 44.9 hp as a line shaft, and 63.2 hp as a short shaft.

> [!tip] Quick fact
> The IP empirical divisors **80, 53.5, and 38** come from allowable shear stresses of **4000, 6000, and 8500 psi** (27.6, 41.5, and 58.7 MPa). Larger constant means more conservative rating (less power for the same diameter).

## 3. Pure torsion

### 3.1 Section properties and stress

When you grip one end of a circular steel bar in a vise and twist the other end with a wrench, every circular cross-section rotates relative to its neighbor without warping. Fibres near the centerline barely move and carry almost zero shear stress, while fibres on the outer surface stretch the most and carry the peak shear stress. Because torque resistance depends on each small ring's area multiplied by its lever arm squared, material near the outer skin does almost all the work.

> [!info] Polar moment of inertia
> **Polar moment of inertia** $J$ is the geometric measure of a cross-section's resistance to twisting. It sets the angular stiffness of the shaft and appears directly in the angle-of-twist equation.
>
> Formula, solid shaft: $J = \dfrac{\pi D^4}{32}$
>
> Units: $\text{mm}^4$ ($\text{in}^4$).
>
> *(Mallare L03, slide 22)*

![[14.3-10-polar-moment-of-inertia-shapes.webp|300]]
*Polar moment of inertia J for a solid circle, a hollow circle, a rectangle and a square. Slide 22.*

> [!info] Polar section modulus
> **Polar section modulus** $Z_p$ is the geometric measure of a cross-section's torsional strength. It links the applied torque directly to the peak shear stress at the outer surface: $T = S_s Z_p$.
>
> Formula, solid shaft: $Z_p = \dfrac{J}{r_{\max}} = \dfrac{\pi D^3}{16}$
>
> Units: $\text{mm}^3$ ($\text{in}^3$).
>
> *(Mallare L03, slide 22)*

The elastic torsion equation (derived in [[Torsion]]) links applied torque, peak shear stress, and twist angle:

$$\frac{T}{J} = \frac{\tau}{r} = \frac{G\theta}{L}$$

*(Mallare L03, slide 22)*

| Quantity | Solid shaft | Hollow shaft ($k = D_i / D_o$) |
|---|---|---|
| Polar moment of inertia $J$ | $\dfrac{\pi D^4}{32}$ | $\dfrac{\pi D_o^4}{32}(1 - k^4)$ |
| Maximum shear stress $S_s$ | $\dfrac{16T}{\pi D^3}$ | $\dfrac{16T}{\pi D_o^3(1 - k^4)}$ |
| Required diameter | $D = \sqrt[3]{\dfrac{16T}{\pi S_s}}$ | $D_o = \sqrt[3]{\dfrac{16T}{\pi S_s(1 - k^4)}}$ |

*(Mallare L03, slide 23; Khurmi Ch. 14, p. 512)*

![[14.3-11-torsion-stress-solid-hollow.webp|350]]
*Torsional shear stress grows linearly from the centre: solid shaft and hollow shaft. Slide 23.*

Since $16/\pi = 5.093$, board reviewers also write the solid-shaft sizing equation as $D = \sqrt[3]{5.1\,T/S_s}$, or directly in power form as $D = \sqrt[3]{321\,000\,P/(N S_s)}$ in IP units and $D = \sqrt[3]{48.7 \times 10^6\,P/(N S_s)}$ in SI units ($P$ in kW, $S_s$ in MPa, $D$ in mm). *(Llovido Sec. B, p. 11)*

> [!tip] Quick fact
> **16** goes with torque and shear stress ($S_s = 16T/\pi D^3$); **32** goes with bending moment and tensile stress ($S_t = 32M/\pi D^3$). For a hollow shaft, replace $D^3$ with $D_o^3(1 - k^4)$.

### 3.2 Hollow against solid

Because torsional shear stress is zero at the centerline, boring out the middle of a shaft removes dead weight while barely reducing $J$ or $Z_p$. Hollow shafts are also forged over a mandrel in marine work, which gives a more uniform grain structure than a thick solid forging. *(Khurmi Ch. 14, p. 513)*

![[14.3-02-hollow-versus-solid-shaft.webp|500]]
*Weight, strength and stiffness of a hollow shaft as fractions of a solid shaft of the same outside diameter, material and length. Plotted from the ratios of Example 14.22.*

![[14.3-09-jet-engine-hollow-shafts.webp|420]]
*Jet engine: the low-pressure shaft runs inside the hollow high-pressure shaft. Slide 15.*

Two distinct comparisons appear on exams:

1. **Same outside diameter ($D_o = D$), same material and length:** weight scales with cross-sectional area ($1 - k^2$), while both torsional strength and torsional stiffness scale with $1 - k^4$. At $k = 0.5$, the hollow shaft has **75 % of the weight** and **93.75 % of the strength and stiffness** of the solid shaft (Worked Example 16). *(Mallare L03, slides 23 and 92 to 94)*
2. **Equal torsional strength ($T_h = T_s$), same material:** equating the polar section moduli gives the replacement condition *(Khurmi Ch. 14, p. 513)*:

$$D_o^3(1 - k^4) = D^3 \implies D_o = \frac{D}{\sqrt[3]{1 - k^4}}$$

> [!tip] Quick fact
> Same outside diameter, $k = 0.5$: hollow shaft has **75 %** of the weight and **93.75 %** of the strength and stiffness. Equal strength: $D_o^3(1 - k^4) = D^3$, so the hollow shaft is slightly larger outside but still much lighter.

## 4. Two-plane loading and bending

### 4.1 Shear and bending moment diagrams

A rotating shaft spanning two bearings behaves as a simply supported beam under transverse belt pulls, gear tooth forces, and pulley weights. Using the beam rules from [[Bending]]:

| Rule | Statement |
|---|---|
| 1. Equilibrium | Solve bearing reactions with $\Sigma F = 0$ and $\Sigma M = 0$ |
| 2. Step jumps | Each concentrated load causes a jump equal to that load on the shear diagram |
| 3. Area method | The change in bending moment between two stations equals the area under the shear diagram: $\Delta M = \int V\,dx$ |
| 4. Peak moment | Bending moment reaches a local maximum where shear force crosses zero |

*(Mallare L03, slide 29)*

![[14.3-12-sfd-bmd-simply-supported.webp|380]]
*Simply supported span with a central load P: shear force diagram (±P/2) and bending moment diagram (peak PL/4). Slide 29.*

Because shaft loads from pulleys and gears are concentrated point forces, the bending moment diagram consists of straight line segments. Therefore **the maximum bending moment always occurs at a load point or at a bearing**, and only those stations need to be evaluated.

| Loading case | Maximum bending moment | Location |
|---|---|---|
| Simply supported, central load $F$, span $L$ | $M = \dfrac{FL}{4}$ | Midspan |
| Simply supported, off-centre load $F$ at $a$ and $b$ ($a + b = L$) | $M = \dfrac{Fab}{L}$ | Under the load |
| Overhung (cantilever) load $F$ at distance $a$ outside a bearing | $M = Fa$ | At the bearing |

> [!tip] Quick fact
> Overhung load: peak bending moment is $Fa$ at the bearing. Central load: peak moment is $FL/4$ at midspan, never $FL/2$.

### 4.2 Resolving loads into two planes

Mounted elements rarely pull in the same direction: pulley weights act downward, horizontal belts pull sideways, and meshing gears push both tangentially and radially. **Never try to draw one 3D bending moment diagram; split the shaft into two perpendicular 2D beam problems.** *(Mallare L03, slides 30 and 31)*

1. **Vertical plane:** include component weights and all vertical components of belt pulls and gear forces. Find the vertical bearing reactions and vertical bending moment $M_v$ at every load point and bearing.
2. **Horizontal plane:** include all horizontal belt pulls and gear forces. Find the horizontal bearing reactions and horizontal bending moment $M_h$ at every station.
3. **Resultant bending moment** at each station: $M = \sqrt{M_v^2 + M_h^2}$.
4. **Torque diagram:** torque exists only between the power-input element and the power-output element (zero in unloaded end overhangs).

![[14.3-06-belt-drive-tensions.webp|400]]
*Belt drive: the tight and slack side tensions T1 and T2 load the shaft sideways as well as turning it. Slide 8.*

![[14.3-07-gear-tooth-force-components.webp|320]]
*Force between meshing gears: a tangential component (torque) and a radial component (bending). Slide 8.*

For a belt pulley of radius $R$ with tight tension $T_1$ and slack tension $T_2$ acting in the same direction, the torque is $T = (T_1 - T_2)R$ and the net belt bending pull is $F_b = T_1 + T_2$. For a spur gear of pitch radius $R$ and pressure angle $\phi$, the tangential force is $F_t = T/R$ and the radial separating force is $F_r = F_t \tan\phi$.

Always combine $M_v$ and $M_h$ at the **same axial station**. Combining the maximum vertical moment from one station with the maximum horizontal moment from another station invents a fictitious moment that occurs nowhere on the shaft.

> [!tip] Quick fact
> Combine $M_v$ and $M_h$ at the **same station**: $M = \sqrt{M_v^2 + M_h^2}$. For a spur gear, $F_t = T/R$ and $F_r = F_t \tan\phi$.

### 4.3 Bending stress and transverse shear

| Quantity | Solid shaft | Hollow shaft ($k = D_i / D_o$) |
|---|---|---|
| Bending stress $S_t$ | $\dfrac{32M}{\pi D^3}$ | $\dfrac{32M}{\pi D_o^3(1 - k^4)}$ |
| Required diameter (pure bending) | $D = \sqrt[3]{\dfrac{32M}{\pi S_t}}$ | $D_o = \sqrt[3]{\dfrac{32M}{\pi S_t(1 - k^4)}}$ |
| Transverse shear at neutral axis (solid) | $S_s = \dfrac{4V}{3A} = \dfrac{16V}{3\pi D^2}$ | |

*(Mallare L03, slide 33; Khurmi Ch. 14, p. 516)*

![[14.3-13-shaft-bending-critical-points.webp|420]]
*Shaft in bending: the critical points are the section of maximum moment and any section of concentrated stress. Slide 33.*

![[14.3-14-transverse-and-longitudinal-shear.webp|380]]
*Transverse shear in a beam comes with an equal longitudinal shear. Slide 33.*

Transverse shear stress peaks at the neutral axis where bending stress is zero, and it is small compared with bending and torsional stresses for shafts of ordinary span-to-diameter ratios. It is therefore omitted from the standard shaft-sizing formulas unless the shaft is exceptionally short and stubby.

## 5. Combined bending and torsion

### 5.1 The stress state on the outer surface

At the outer surface of a shaft carrying both bending moment $M$ and torque $T$, a tiny material element feels axial bending stress $\sigma_x$ and torsional shear stress $\tau_{xy}$ simultaneously *(Mallare L03, slide 37)*:

$$\sigma_x = \frac{32M}{\pi D^3}, \qquad \sigma_y = 0, \qquad \tau_{xy} = \frac{16T}{\pi D^3}$$

![[14.3-16-bending-and-axial-stress-elements.webp|420]]
*Bending stress σ = Mc/I across a section, and a uniform axial stress σ = P/A. Slide 37.*

![[14.3-17-axial-and-torsional-stress.webp|420]]
*Axial load gives σ = P/A; torque gives τ = Tρ/J, which increases linearly to the outer surface. Slide 37.*

Checking $\sigma_x$ and $\tau_{xy}$ separately misses the real danger. On oblique planes cut through that same point, the normal and shear stresses combine into larger peak values given by Mohr's circle *(Mallare L03, slide 42)*:

| Extreme stress | Formula | Governing failure theory |
|---|---|---|
| **Maximum principal (normal) stress** | $\sigma_1 = \dfrac{\sigma_x}{2} + \sqrt{\left(\dfrac{\sigma_x}{2}\right)^2 + \tau_{xy}^2}$ | Maximum normal stress theory (Rankine) |
| **Maximum shear stress** | $\tau_{\max} = \sqrt{\left(\dfrac{\sigma_x}{2}\right)^2 + \tau_{xy}^2}$ | Maximum shear stress theory (Tresca / Guest) |

The planes of maximum shear sit at $45^\circ$ to the principal planes.

![[14.3-18-stress-element-rotated.webp|360]]
*The same state of stress on an element, and on the element turned through 45°. Slide 37.*

![[14.3-19-principal-stresses.webp|400]]
*Stresses on the given element, and the principal stresses σ1, σ2 on the element turned through θp. Slide 42.*

![[14.3-20-mohrs-circle.webp|420]]
*Mohr's circle: centre at the average stress, radius τ_max, principal stresses σ1 and σ2 where it crosses the axis. Slide 42.*

### 5.2 Equivalent twisting and bending moments

Substituting $\sigma_x = 32M/(\pi D^3)$ and $\tau_{xy} = 16T/(\pi D^3)$ into the two Mohr's-circle formulas factors out $16/(\pi D^3)$ and $32/(\pi D^3)$ cleanly, turning a 2D combined-stress problem into a single equivalent moment *(Mallare L03, slide 43; Khurmi Ch. 14, pp. 518 to 519)*:

> [!info] Equivalent twisting moment
> The **equivalent twisting moment** $T_e$ is the single pure torque that would produce the same maximum shear stress as $M$ and $T$ acting together.
>
> Formula: $T_e = \sqrt{M^2 + T^2}$
>
> Sizing equation (solid): $S_{s,\max} = \dfrac{16\,T_e}{\pi D^3} \implies D = \sqrt[3]{\dfrac{16\,T_e}{\pi S_s}}$
>
> Theory: **maximum shear stress theory** (Tresca / Guest), used for **ductile** materials such as mild steel.
>
> *(Mallare L03, slide 43)*

> [!info] Equivalent bending moment
> The **equivalent bending moment** $M_e$ is the single pure bending moment that would produce the same maximum normal stress as $M$ and $T$ acting together.
>
> Formula: $M_e = \tfrac{1}{2}\left(M + \sqrt{M^2 + T^2}\right) = \tfrac{1}{2}(M + T_e)$
>
> Sizing equation (solid): $S_{t,\max} = \dfrac{32\,M_e}{\pi D^3} \implies D = \sqrt[3]{\dfrac{32\,M_e}{\pi S_t}}$
>
> Theory: **maximum normal stress theory** (Rankine), used for **brittle** materials such as cast iron.
>
> *(Mallare L03, slide 43)*

**Which theory to use:** if only an allowable shear stress is stated, size with $T_e$. If both allowable shear stress $S_s$ and allowable tensile stress $S_t$ are stated, compute the diameter by both theories and **keep the larger diameter**. *(Mallare L03, slide 41)*

The pairing of constant and allowable stress never changes: **$T_e$ pairs with 16 and $S_s$; $M_e$ pairs with 32 and $S_t$.** For a hollow shaft, replace $D^3$ with $D_o^3(1 - k^4)$ in both formulas.

> [!tip] Quick fact
> $M_e = \tfrac{1}{2}(M + T_e)$; the factor of $\tfrac{1}{2}$ is the term most often dropped on exams. When both $S_s$ and $S_t$ are given, compute both diameters and take the larger.

### 5.3 Combined loading with axial thrust

Marine propeller shafts and worm-gear shafts carry a steady axial load $F$ alongside $M$ and $T$. The direct axial stress $\sigma_a = 4F/[\pi D_o^2(1 - k^2)]$ adds directly to the outer-fibre bending stress on the compression (or tension) side. Factoring out $32/[\pi D_o^3(1 - k^4)]$ folds the axial load into an augmented bending moment $M_1$ *(Khurmi Ch. 14, pp. 545 to 546; Llovido Sec. B, p. 10)*:

$$M_1 = M + \frac{\alpha\,F\,D_o(1 + k^2)}{8}$$

For a solid shaft ($k = 0$), this simplifies to $M_1 = M + \dfrac{\alpha F D}{8}$. Substituting $M_1$ into the ASME factored equations gives:

$$T_e = \sqrt{\left(k_m M + \frac{\alpha F D_o(1 + k^2)}{8}\right)^2 + (k_t T)^2}$$

Here $\alpha$ is the **column factor** that accounts for buckling amplification when $F$ is compressive:

- For **axial tension**, $\alpha = 1$.
- For **axial compression** with slenderness ratio $L/K < 115$: $\alpha = \dfrac{1}{1 - 0.0044(L/K)}$.
- For **axial compression** with $L/K > 115$: $\alpha = \dfrac{\sigma_y (L/K)^2}{C \pi^2 E}$, where $L$ is the bearing span, $K$ is the least radius of gyration ($D/4$ for a solid circle, $\tfrac{1}{4}\sqrt{D_o^2 + D_i^2}$ for a hollow circle), and $C = 1$ (hinged), $1.6$ (partly restrained in bearings), or $2.25$ (fixed). *(Khurmi Ch. 14, p. 546)*

> [!tip] Quick fact
> Axial load $F$ adds $\alpha F D_o(1 + k^2)/8$ to the bending term $k_m M$ inside $T_e$ and $M_e$. Use $\alpha = 1$ for tension, or the column factor $\alpha = 1/[1 - 0.0044(L/K)]$ for short compressive shafts ($L/K < 115$).

## 6. Shock factors and stress concentration

### 6.1 Fatigue under rotating bending and shock

**A rotating shaft under a steady transverse load experiences completely reversed bending.** While the belt pull keeps pointing downward, each fibre on the shaft's outer skin rotates from maximum tension to maximum compression once per revolution (stress ratio $R = -1$, covered in [[Variable Stresses and Fatigue]]). Meanwhile, motor starts, clutch engagement, and gear impacts send torque spikes well above the steady mean value. *(Mallare L03, slide 64)*

![[14.3-31-rotating-beam-fatigue-test.webp|440]]
*Rotating-beam fatigue test: as the loaded specimen turns, each fibre passes from maximum tension to maximum compression once per turn. Slide 64.*

The ASME code accounts for cyclic bending and service shock through two multipliers: **$k_m$ on the bending moment and $k_t$ on the torque**.

### 6.2 ASME factored equations

$$T_e = \sqrt{(k_m M)^2 + (k_t T)^2} \qquad M_e = \tfrac{1}{2}\left(k_m M + \sqrt{(k_m M)^2 + (k_t T)^2}\right)$$

with $S_{s,\max} = \dfrac{16\,T_e}{\pi D^3}$ and $S_{t,\max} = \dfrac{32\,M_e}{\pi D^3}$ (or $D_o^3(1 - k^4)$ for hollow shafts). *(Mallare L03, slide 65; Khurmi Ch. 14, p. 532)*

| Nature of loading | $k_m$ (bending) | $k_t$ (torsion) |
|---|---|---|
| **Stationary shafts** | | |
| Gradually applied load | 1.0 | 1.0 |
| Suddenly applied load | 1.5 to 2.0 | 1.5 to 2.0 |
| **Rotating shafts** | | |
| Gradually applied or steady load | **1.5** | **1.0** |
| Suddenly applied load, minor shocks | 1.5 to 2.0 | 1.5 to 2.0 |
| Suddenly applied load, heavy shocks | 2.0 to 3.0 | 1.5 to 3.0 |

*(Mallare L03, slides 65 and 67)*

**A rotating shaft takes $k_m = 1.5$ even when the external load is completely steady**, because rotation alone turns a steady lateral force into reversed cyclic bending. Steady torque does not reverse sign as the shaft turns, so $k_t$ remains 1.0.

> [!tip] Quick fact
> Rotating shaft under steady load: **$k_m = 1.5$, $k_t = 1.0$**. Always multiply $M$ by $k_m$ and $T$ by $k_t$ **before** squaring.

### 6.3 Stress concentration

Simple sizing formulas assume a smooth, uniform cylinder. Real shafts require **stepped shoulders** to locate bearings, **grooves** for retaining rings, **keyways** to lock hubs, and **cross-drilled holes** for pins. At every abrupt change of cross-section, internal force lines crowd together and raise the local stress well above the nominal value. *(Mallare L03, slide 66)*

> [!info] Stress concentration factor
> The **theoretical stress concentration factor** is the ratio of the peak local stress at a geometric discontinuity to the nominal stress computed from the elementary formula.
>
> Formulas: $\sigma_{\max} = K_t\,\sigma_{\text{nom}}$ for normal stress; $\tau_{\max} = K_{ts}\,\tau_{\text{nom}}$ for shear stress.
>
> *(Mallare L03, slide 66)*

![[14.3-32-stress-flow-at-shoulder.webp|400]]
*Stress flow lines crowd together at a change of section: stress concentration. Slide 66.*

![[14.3-33-stress-plot-at-shoulder.webp|400]]
*Stress plot of a stepped bar in tension: highest at the fillet. Slide 66.*

- A **sharp shoulder fillet** at a bearing seat can push $K_t$ above 2.0 and cut fatigue life sharply.
- A **profile (end-milled) keyway** creates severe torsional stress concentration at its square bottom corners.
- To reduce local stress spikes, use the largest fillet radius that the mating bearing's corner chamfer permits, and specify a **sled-runner keyway** (milled with a circular cutter that tapers gently out of the shaft) rather than a profile keyway.

Keep the two symbols separate: uppercase $K_t$ is the geometric stress concentration factor, whereas lowercase $k_t$ is the ASME torsional shock and fatigue factor.

> [!tip] Quick fact
> Lowercase $k_t$ (ASME torsion factor) is not uppercase $K_t$ (geometric stress concentration factor). Use the largest fillet radius the bearing chamfer allows, and prefer a sled-runner keyway over a profile keyway.

## 7. Torsional and lateral rigidity

A shaft that passes every stress check can still deform too much in service. Excess torsional twist causes chatter on machine tools and timing error or backlash in geared drives, while excess lateral bending deflection makes gears misalign and bearings bind. *(Mallare L03, slide 88; Llovido Sec. B, p. 12)*

### 7.1 Torsional rigidity

$$\theta = \frac{TL}{JG}\ \text{radians}, \qquad \theta^\circ = \theta \times \frac{180}{\pi}$$

![[14.3-39-angle-of-twist-on-shaft-length.webp|520]]
*Angle of twist: with one end fixed, the torque $T$ turns the line A-B drawn along the surface of a length $L$ to A-B', and the free end rotates through $\theta = TL/(JG)$, in radians. Drawn from the formula on slide 88.*

For steel, the shear modulus is $G \approx 80\text{ to }84\text{ GPa}$ ($11.5 \times 10^6\text{ psi}$).

| Service | Allowable twist limit |
|---|---|
| **General transmission shafts** | $1^\circ$ in a length of $20D$ (or $0.08^\circ/\text{ft}$, $0.26^\circ/\text{m}$) |
| **Machine tool spindles** | $0.25^\circ\text{ to }0.3^\circ$ per metre |

*(Mallare L03, slide 88; Llovido Sec. B, p. 12)*

Solving $\theta = TL/(JG)$ with $J = \pi D^4/32$ for a solid shaft gives a **fourth-root** formula:

$$D = \sqrt[4]{\frac{32\,T\,L}{\pi\,G\,\theta}}$$

**Rigidity scales with $D^4$, whereas strength scales with $D^3$.** When a problem specifies a twist limit, size the shaft for rigidity first and check the resulting shear stress afterward; as Worked Example 15 demonstrates, the induced stress is usually far below the allowable limit.

Machinery's Handbook also provides direct steel-shafting rigidity shortcuts *(Llovido Sec. B, p. 12)*:

| Twist rule | Diameter from torque | Diameter from power and speed |
|---|---|---|
| $0.08^\circ/\text{ft}$ (IP: $D$ in, $T$ lb·in, $P$ hp) | $D = 0.29\sqrt[4]{T}$ | $D = 4.6\sqrt[4]{P/N}$ |
| $0.26^\circ/\text{m}$ (SI: $D$ mm, $T$ N·m, $P$ kW) | $D = 2.26\sqrt[4]{T}$ | $D = 125.7\sqrt[4]{P/N}$ |
| $1^\circ$ in $20D$ (IP: $D$ in, $T$ lb·in, $P$ hp) | $D = 0.31\sqrt[3]{T}$ | $D = 4.0\sqrt[3]{P/N}$ |

Notice why the "$1^\circ$ in $20D$" shortcut uses a **cube root** instead of a fourth root: substituting $L = 20D$ into $\theta = 32TL/(\pi G D^4)$ cancels one power of $D$ and leaves $D^3$.

### 7.2 Lateral rigidity and bearing spacing

To keep gears meshing cleanly and avoid bearing edge-loading, steel line shafting is limited to a linear deflection of **0.010 in per foot of length** (about 0.83 mm/m). Good practice limits the maximum bearing spacing $L$ (in feet) for a shaft of diameter $D$ (in inches) to *(Llovido Sec. B, p. 12)*:

- $L = 8.95\,D^{2/3}$ ft for shafting carrying its own weight only (no pulleys).
- $L = 5.2\,D^{2/3}$ ft for shafting carrying pulleys and transverse belt loads (mount pulleys as close to the bearings as possible).

> [!tip] Quick fact
> Twist limits: **$1^\circ$ in $20D$** (or $0.08^\circ/\text{ft}$, $0.26^\circ/\text{m}$) for transmission shafts; **$0.25^\circ\text{ to }0.3^\circ/\text{m}$** for machine-tool spindles. Put $\theta$ in **radians** inside $D = \sqrt[4]{32TL/(\pi G\theta)}$. Lateral deflection limit: **0.010 in/ft**; max bearing span $L = 5.2\,D^{2/3}$ ft with pulleys ($D$ in in).

## 8. Design procedure

1. **Resolve the loads** of every mounted pulley, gear, or sprocket into vertical and horizontal components.
2. **Solve equilibrium** in each plane separately to get the bearing reactions, then compute $M_v$ and $M_h$ at every load station and bearing.
3. **Find the peak resultant moment and torque:** compute $M = \sqrt{M_v^2 + M_h^2}$ at each station and take the largest; compute $T$ from power and speed (using $T_{\max}$ if a peak-to-mean ratio is given).
4. **Size for strength:** select $k_m$ and $k_t$; evaluate $T_e$ (with $S_s$) and, when a tensile limit is also given, $M_e$ (with $S_t$); compute the required diameter from each and keep the larger.
5. **Check rigidity and standardize:** verify the angle of twist against the service limit, then round $D$ **up** to the next standard commercial diameter.

![[14.3-40-shaft-design-procedure-flow-chart.webp|380]]
*The design procedure of slide 95 as a flow chart; step 4 (red) is where the shaft is sized.*

*(Mallare L03, slide 95)*

> [!tip] Quick fact
> Size for $T_{\max}$ whenever the problem states that peak torque exceeds mean torque. Always finish by checking the twist limit (if given) and rounding up to a standard stock size.

## 9. Worked examples: pure torsion

![[14.3-42-pure-torsion-sizing-ex1-to-3.webp|560]]
*Pure torsion sizing cases: Example 14.1 solid line shaft, Example 14.2 peak-torque envelope $T_{\max} = 1.2 T_{\text{mean}}$, and Example 14.3 solid versus hollow cross-sections for equal duty.*

> [!example] Worked Example 1. Solid shaft in pure torsion (Example 14.1)
> A line shaft rotating at 200 rpm transmits 20 kW. The allowable shear stress is 42 MPa. Find the diameter, with bending neglected. *(Mallare L03, slides 16 to 18)*
>
> **Torque**
>
> $T = \dfrac{60P}{2\pi N}$
>
> $T = \dfrac{60(20 \times 10^3\ \text{W})}{2\pi(200\ \text{rpm})} = 954.93\ \text{N·m} = 954\,930\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16T}{\pi S_s}}$
>
> $D = \sqrt[3]{\dfrac{16(954\,930\ \text{N·mm})}{\pi(42\ \text{N/mm}^2)}} = 48.7\ \text{mm}$
>
> > [!success] Answer
> > $D = 48.7\ \text{mm}$; use **50 mm**.

> [!example] Worked Example 2. Sizing for peak torque (Example 14.2)
> A solid shaft transmits 1 MW at 240 rpm. The maximum torque exceeds the mean torque by 20 %. The allowable shear stress is 60 MPa. Find the diameter. *(Mallare L03, slides 19 to 21)*
>
> **Basis.** Power and speed give the mean torque; the shaft must be sized for the peak torque it experiences.
>
> **Mean torque**
>
> $T_{\text{mean}} = \dfrac{60P}{2\pi N} = \dfrac{60(1 \times 10^6\ \text{W})}{2\pi(240\ \text{rpm})} = 39\,788.7\ \text{N·m}$
>
> **Maximum torque**
>
> $T_{\max} = 1.2\,T_{\text{mean}} = 1.2(39\,788.7\ \text{N·m}) = 47\,746.5\ \text{N·m} = 47.75 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16\,T_{\max}}{\pi S_s}} = \sqrt[3]{\dfrac{16(47.75 \times 10^6\ \text{N·mm})}{\pi(60\ \text{N/mm}^2)}} = 159.4\ \text{mm}$
>
> > [!success] Answer
> > $D = 159.4\ \text{mm}$; use **160 mm**.

> [!example] Worked Example 3. Solid and hollow shaft for the same duty (Example 14.3)
> A shaft transmits 20 kW at 200 rpm. The ultimate shear strength of the steel is 360 MPa and the factor of safety is 8. Find (a) the diameter of a solid shaft, (b) the outside and inside diameters of a hollow shaft with $k = D_i/D_o = 0.5$. *(Mallare L03, slides 24 to 27)*
>
> **Allowable stress**
>
> $S_s = \dfrac{S_{su}}{FS} = \dfrac{360\ \text{MPa}}{8} = 45\ \text{MPa}$
>
> **Torque**
>
> $T = \dfrac{60(20 \times 10^3\ \text{W})}{2\pi(200\ \text{rpm})} = 954.93\ \text{N·m} = 954\,930\ \text{N·mm}$
>
> **(a) Solid shaft**
>
> $D = \sqrt[3]{\dfrac{16T}{\pi S_s}} = \sqrt[3]{\dfrac{16(954\,930\ \text{N·mm})}{\pi(45\ \text{N/mm}^2)}} = 47.6\ \text{mm}$
>
> **(b) Hollow shaft**
>
> $D_o = \sqrt[3]{\dfrac{16T}{\pi S_s(1 - k^4)}}$
>
> $D_o = \sqrt[3]{\dfrac{16(954\,930\ \text{N·mm})}{\pi(45\ \text{N/mm}^2)(1 - 0.5^4)}} = \sqrt[3]{\dfrac{15\,278\,880}{132.54}} = 48.67\ \text{mm}$
>
> Rounding $D_o$ up to 50 mm: $D_i = 0.5\,D_o = 0.5(50\ \text{mm}) = 25\ \text{mm}$
>
> > [!success] Answer
> > Solid: $D = 47.6\ \text{mm}$, use **48 mm**. Hollow: $D_o = 48.67\ \text{mm}$, use **50 mm** outside and **25 mm** inside.

The hollow shaft needs an outside diameter only 2 mm larger. Its cross-sectional area is $(50^2 - 25^2)/48^2 = 81.4\ \%$ of the 48 mm solid shaft's, a mass saving of 18.6 %.[^hollow-saving]

## 10. Worked examples: bending and combined loading

![[14.3-15-wagon-axle-example-14.4.webp|420]]
*Railway wagon axle for Worked Example 4: 50 kN at each wheel, 100 mm outside the bearings, which are 1.4 m apart. Slide 34.*

> [!example] Worked Example 4. Railway wagon axle in pure bending (Example 14.4)
> A pair of railway wheels carries 50 kN on each axle box, 100 mm outside the wheel base. The gauge is 1.4 m. The allowable bending stress is 100 MPa. Find the axle diameter between the wheels. *(Mallare L03, slides 34 to 36)*
>
> **Basis.** Equal loads at equal overhangs produce equal reactions at the wheels. Between the wheels the shear force is zero and the bending moment is constant, so the 1.4 m gauge does not enter the stress calculation.
>
> **Bending moment between the wheels**
>
> $M = F \times \text{overhang}$
>
> $M = (50\,000\ \text{N})(100\ \text{mm}) = 5 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{32M}{\pi S_t}}$
>
> $D = \sqrt[3]{\dfrac{32(5 \times 10^6\ \text{N·mm})}{\pi(100\ \text{N/mm}^2)}} = 79.86\ \text{mm}$
>
> > [!success] Answer
> > $D = 79.86\ \text{mm}$; use **80 mm**.

> [!example] Worked Example 5. Both theories with a factor of safety (Example 14.5)
> A solid shaft carries a bending moment of 3000 N·m and a torque of 10 000 N·m. It is SAE 1045 steel with ultimate tensile strength 700 MPa and ultimate shear strength 500 MPa. The factor of safety is 6. Find the diameter. *(Mallare L03, slides 38 to 41)*
>
> **Allowable stresses**
>
> $S_t = \dfrac{700\ \text{MPa}}{6} = 116.7\ \text{MPa}$
>
> $S_s = \dfrac{500\ \text{MPa}}{6} = 83.3\ \text{MPa}$
>
> **Equivalent twisting moment** (maximum shear stress theory)
>
> $T_e = \sqrt{M^2 + T^2} = \sqrt{3000^2 + 10\,000^2} = 10\,440.3\ \text{N·m} = 10.44 \times 10^6\ \text{N·mm}$
>
> $D = \sqrt[3]{\dfrac{16\,T_e}{\pi S_s}} = \sqrt[3]{\dfrac{16(10.44 \times 10^6\ \text{N·mm})}{\pi(83.3\ \text{N/mm}^2)}} = 86.1\ \text{mm}$
>
> **Equivalent bending moment** (maximum normal stress theory)
>
> $M_e = \tfrac{1}{2}(M + T_e) = \tfrac{1}{2}(3000 + 10\,440.3) = 6720.15\ \text{N·m} = 6.72 \times 10^6\ \text{N·mm}$
>
> $D = \sqrt[3]{\dfrac{32\,M_e}{\pi S_t}} = \sqrt[3]{\dfrac{32(6.72 \times 10^6\ \text{N·mm})}{\pi(116.7\ \text{N/mm}^2)}} = 83.7\ \text{mm}$
>
> > [!success] Answer
> > The larger value controls: $D = 86.1\ \text{mm}$ (shear theory); use **90 mm**.

![[14.3-21-gear-at-midspan-example-14.6.webp|420]]
*Gear of 150 mm diameter at midspan between bearings 200 mm apart, for Worked Example 6. Slide 44.*

> [!example] Worked Example 6. Gear at midspan, loads in two planes (Example 14.6)
> A shaft on bearings 200 mm apart carries a spur gear at midspan. The gear delivers 7.5 kW at 300 rpm. The tooth contact applies a horizontal tangential force of 3183 N and a vertical separating force of 1158 N. The allowable shear stress is 45 MPa. Find the diameter. *(Mallare L03, slides 44 to 47)*
>
> **Torque**
>
> $T = \dfrac{60(7500\ \text{W})}{2\pi(300\ \text{rpm})} = 238.73\ \text{N·m} = 238\,730\ \text{N·mm}$
>
> **Bending moments at midspan** (central load, $M = FL/4$)
>
> $M_h = \dfrac{F_t L}{4} = \dfrac{(3183\ \text{N})(200\ \text{mm})}{4} = 159\,150\ \text{N·mm}$
>
> $M_v = \dfrac{F_r L}{4} = \dfrac{(1158\ \text{N})(200\ \text{mm})}{4} = 57\,900\ \text{N·mm}$
>
> **Resultant bending moment**
>
> $M = \sqrt{M_h^2 + M_v^2} = \sqrt{159\,150^2 + 57\,900^2} = 169\,355\ \text{N·mm}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{M^2 + T^2} = \sqrt{169\,355^2 + 238\,730^2} = 292\,702\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(292\,702\ \text{N·mm})}{\pi(45\ \text{N/mm}^2)}} = 32.1\ \text{mm}$
>
> > [!success] Answer
> > $D = 32.1\ \text{mm}$; use **35 mm**.

These forces match a 150 mm pitch-diameter gear with a $20^\circ$ pressure angle: $F_t = 2T/D = 2(238\,730)/150 = 3183\ \text{N}$ and $F_r = F_t \tan 20^\circ = 1158\ \text{N}$. When a problem states the pitch diameter and pressure angle instead of the forces, compute $F_t$ and $F_r$ this way first.

![[14.3-22-overhung-pulley-example-14.8.webp|480]]
*Pulley of 1.5 m diameter overhung 400 mm from the bearing, belt tensions T1 and T2, for Worked Example 7. Slide 48.*

> [!example] Worked Example 7. Overhung belt pulley (Example 14.8)
> A line shaft carries a pulley overhung 400 mm from the bearing. The belt tensions are 5.4 kN and 1.8 kN, both acting vertically downward. The pulley diameter is 1.5 m. The allowable shear stress is 42 MPa. Find the diameter. *(Mallare L03, slides 48 to 50)*
>
> **Basis.** The sum of the belt tensions bends the shaft; their difference twists it.
>
> **Bending moment at the bearing**
>
> $F_v = T_1 + T_2 = 5400 + 1800 = 7200\ \text{N}$
>
> $M = F_v \times \text{overhang} = (7200\ \text{N})(400\ \text{mm}) = 2.88 \times 10^6\ \text{N·mm}$
>
> **Torque**
>
> $T = (T_1 - T_2)R = (5400 - 1800\ \text{N})(0.75\ \text{m}) = 2700\ \text{N·m} = 2.70 \times 10^6\ \text{N·mm}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.88 \times 10^6)^2 + (2.70 \times 10^6)^2} = 3.948 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(3.948 \times 10^6\ \text{N·mm})}{\pi(42\ \text{N/mm}^2)}} = 78.2\ \text{mm}$
>
> > [!success] Answer
> > $D = 78.2\ \text{mm}$; use **80 mm**.

![[14.3-23-gear-and-pulley-example-14.10.webp|480]]
*Gear C and pulley D between bearings A and B, with the torque diagram, for Worked Example 8. Slide 51.*

> [!example] Worked Example 8. Gear and pulley, loads in two planes (Example 14.10)
> A shaft is supported on bearings A and B, 800 mm apart. At 200 mm from A a gear applies a downward vertical force of 2333 N and a horizontal force of 849 N, and delivers a torque of 700 N·m. At 550 mm from A (250 mm from B) a pulley applies a horizontal belt pull of 4000 N and has a weight of 2000 N. The allowable shear stress is 40 MPa. Find the maximum resultant bending moment and the diameter. *(Mallare L03, slides 51 to 56)*
>
> **Vertical plane** (2333 N at 200 mm, 2000 N at 550 mm)
>
> $\Sigma M_A = 0$: $R_{By}(800\ \text{mm}) = 2333(200) + 2000(550)$
>
> $R_{By} = 1958\ \text{N}$
>
> $R_{Ay} = 2333 + 2000 - 1958 = 2375\ \text{N}$
>
> $M_{v,\text{gear}} = R_{Ay}(0.2\ \text{m}) = 2375(0.2) = 475\ \text{N·m}$
>
> $M_{v,\text{pulley}} = R_{By}(0.25\ \text{m}) = 1958(0.25) = 489.5\ \text{N·m}$
>
> **Horizontal plane** (849 N at 200 mm, 4000 N at 550 mm)
>
> $\Sigma M_A = 0$: $R_{Bz}(800\ \text{mm}) = 849(200) + 4000(550)$
>
> $R_{Bz} = 2962\ \text{N}$
>
> $R_{Az} = 849 + 4000 - 2962 = 1887\ \text{N}$
>
> $M_{h,\text{gear}} = R_{Az}(0.2\ \text{m}) = 1887(0.2) = 377.4\ \text{N·m}$
>
> $M_{h,\text{pulley}} = R_{Bz}(0.25\ \text{m}) = 2962(0.25) = 740.5\ \text{N·m}$
>
> **Resultant bending moments**
>
> $M_{\text{gear}} = \sqrt{475^2 + 377.4^2} = 606.6\ \text{N·m}$
>
> $M_{\text{pulley}} = \sqrt{489.5^2 + 740.5^2} = 887.7\ \text{N·m} = M_{\max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{M_{\max}^2 + T^2} = \sqrt{887.7^2 + 700^2} = 1130.5\ \text{N·m} = 1.1305 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(1.1305 \times 10^6\ \text{N·mm})}{\pi(40\ \text{N/mm}^2)}} = 52.4\ \text{mm}$
>
> > [!success] Answer
> > $M_{\max} = 887.7\ \text{N·m}$ at the pulley; $D = 52.4\ \text{mm}$; use **55 mm**.

![[14.3-24-vertical-loads-bmd-example-14.10.webp|420]]
*Example 14.10: vertical load diagram and vertical bending moment diagram. Slide 53.*

![[14.3-25-horizontal-loads-bmd-example-14.10.webp|420]]
*Example 14.10: horizontal load diagram and horizontal bending moment diagram. Slide 54.*

![[14.3-01-bending-moment-diagrams-example-14.10.webp|520]]
*Bending moment diagrams for Example 14.10, from the values computed above. The resultant is exact at the two load points; between them it lies slightly below the straight line drawn, so the maximum is at the pulley.*

![[14.3-27-two-gears-example-14.11.webp|480]]
*Gear C and pinion D with forces in perpendicular planes, for Worked Example 9. Slide 57.*

> [!example] Worked Example 9. Two gears in perpendicular planes (Example 14.11)
> A solid shaft transmitting 15 kW at 200 rpm is supported on bearings 750 mm apart. At 150 mm from the left bearing, Gear 1 (500 mm diameter) receives power, with a vertical downward tooth force of 2865 N. At 650 mm from the left bearing (100 mm from the right), Gear 2 (150 mm diameter) delivers power, with a horizontal tooth force of 9550 N. The allowable shear stress is 54 MPa. Find the diameter. *(Mallare L03, slides 57 to 62)*
>
> **Torque**
>
> $T = \dfrac{60(15\,000\ \text{W})}{2\pi(200\ \text{rpm})} = 716.2\ \text{N·m}$
>
> **Vertical plane** (2865 N at 0.15 m)
>
> $R_{Bv}(0.75\ \text{m}) = 2865(0.15\ \text{m}) \implies R_{Bv} = 573\ \text{N}$
>
> $R_{Av} = 2865 - 573 = 2292\ \text{N}$
>
> $M_{v1} = 2292(0.15\ \text{m}) = 343.8\ \text{N·m}$ at Gear 1
>
> $M_{v2} = 573(0.10\ \text{m}) = 57.3\ \text{N·m}$ at Gear 2
>
> **Horizontal plane** (9550 N at 0.65 m)
>
> $R_{Bh}(0.75\ \text{m}) = 9550(0.65\ \text{m}) \implies R_{Bh} = 8277\ \text{N}$
>
> $R_{Ah} = 9550 - 8277 = 1273\ \text{N}$
>
> $M_{h1} = 1273(0.15\ \text{m}) = 191.0\ \text{N·m}$ at Gear 1
>
> $M_{h2} = 8277(0.10\ \text{m}) = 827.7\ \text{N·m}$ at Gear 2
>
> **Resultant bending moments**
>
> $M_1 = \sqrt{343.8^2 + 191.0^2} = 393.3\ \text{N·m}$
>
> $M_2 = \sqrt{57.3^2 + 827.7^2} = 829.7\ \text{N·m} = M_{\max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{829.7^2 + 716.2^2} = 1096.0\ \text{N·m} = 1.096 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(1.096 \times 10^6\ \text{N·mm})}{\pi(54\ \text{N/mm}^2)}} = 46.9\ \text{mm}$
>
> > [!success] Answer
> > $D = 46.9\ \text{mm}$; use **50 mm**.

![[14.3-28-vertical-bmd-example-14.11.webp|400]]
*Example 14.11: torque diagram, vertical load diagram and vertical bending moment diagram. Slide 60.*

![[14.3-29-horizontal-bmd-example-14.11.webp|400]]
*Example 14.11: horizontal load diagram and horizontal bending moment diagram. Slide 61.*

![[14.3-30-resultant-bmd-example-14.11.webp|400]]
*Example 14.11: resultant bending moment diagram, largest at D. Slide 62.*

The tooth forces follow directly from torque and gear radii: $F_1 = T/R_1 = 716.2/0.25 = 2865\ \text{N}$ and $F_2 = T/R_2 = 716.2/0.075 = 9550\ \text{N}$. For the same torque, the smaller gear exerts a larger transverse tooth force on the shaft.

## 11. Worked examples: ASME factors

> [!example] Worked Example 10. Rotating shaft, gradually applied load (Example 14.12)
> A mild steel shaft transmits 20 kW at 200 rpm ($T = 955\ \text{N·m}$). It carries a central load of 900 N between bearings 2.5 m apart. Allowable stresses: 42 MPa in shear, 56 MPa in tension. The loads are gradually applied: $k_m = 1.5$, $k_t = 1.0$. Find the diameter. *(Mallare L03, slides 67 to 70)*
>
> **Bending moment at midspan**
>
> $M = \dfrac{FL}{4} = \dfrac{(900\ \text{N})(2.5\ \text{m})}{4} = 562.5\ \text{N·m}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(k_m M)^2 + (k_t T)^2}$
>
> $T_e = \sqrt{(1.5 \times 562.5)^2 + (1.0 \times 955)^2} = \sqrt{843.75^2 + 955^2} = 1274.3\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(1.2743 \times 10^6\ \text{N·mm})}{\pi(42\ \text{N/mm}^2)}} = 53.7\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(k_m M + T_e) = \tfrac{1}{2}(843.75 + 1274.3) = 1059.0\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(1.0590 \times 10^6\ \text{N·mm})}{\pi(56\ \text{N/mm}^2)}} = 57.8\ \text{mm}$
>
> > [!success] Answer
> > Normal stress theory controls: $D = 57.8\ \text{mm}$; use **60 mm**.

![[14.3-34-overhung-pulley-example-14.13.webp|480]]
*Overhung pulley for Worked Example 11 (Fig. 14.9): pulley 300 mm from the bearing, belt tensions and pulley weight. Slide 71.*

> [!example] Worked Example 11. Overhung pulley with shock factors (Example 14.13)
> A lathe headstock drive shaft has a 200 mm pulley overhung 300 mm from the bearing. It transmits 1 kW at 120 rpm ($T = 79.6\ \text{N·m}$). The pulley weighs 200 N and the total downward belt pull is 296 N, so the total downward force is 496 N. Take $k_m = 1.5$ and $k_t = 2.0$. The allowable shear stress is 35 MPa. Find the diameter. *(Mallare L03, slides 71 to 74)*
>
> **Bending moment at the bearing**
>
> $M = F_v \times \text{overhang} = (496\ \text{N})(0.3\ \text{m}) = 148.8\ \text{N·m}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(1.5 \times 148.8)^2 + (2.0 \times 79.6)^2} = \sqrt{223.2^2 + 159.2^2} = 274.2\ \text{N·m} = 274\,200\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(274\,200\ \text{N·mm})}{\pi(35\ \text{N/mm}^2)}} = 34.2\ \text{mm}$
>
> > [!success] Answer
> > $D = 34.2\ \text{mm}$; use **35 mm**.

![[14.3-35-pulley-and-gear-example-14.14.webp|440]]
*Pulley A and gear B overhung at opposite ends, bearings C and D, for Worked Example 12 (Fig. 14.10). Slide 75.*

![[14.3-36-loads-example-14.14.webp|320]]
*Example 14.14: the loads at A and B and the bearing reactions. Slide 77.*

> [!example] Worked Example 12. Pulley and gear overhung at opposite ends (Example 14.14)
> A shaft transmitting 20 kW at 150 rpm ($T = 1273\ \text{N·m}$) runs in bearings C and D, 1000 mm apart. Pulley A is overhung 250 mm to the left of C with a net downward force of 7453 N. Gear B is overhung 350 mm to the right of D with a net upward force of 2495 N. Take $k_m = 2.0$ and $k_t = 1.5$. The allowable shear stress is 63 MPa. Find the diameter. *(Mallare L03, slides 75 to 78)*
>
> **Basis.** With both loads outside the bearings, the bending moment peaks at one of the two bearings.
>
> **Bending moments at the bearings**
>
> $M_C = F_A(0.25\ \text{m}) = (7453\ \text{N})(0.25\ \text{m}) = 1863.25\ \text{N·m}$
>
> $M_D = F_B(0.35\ \text{m}) = (2495\ \text{N})(0.35\ \text{m}) = 873.25\ \text{N·m}$
>
> $M_{\max} = 1863.25\ \text{N·m}$ at C
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.0 \times 1863.25)^2 + (1.5 \times 1273)^2} = \sqrt{3726.5^2 + 1909.5^2} = 4187.2\ \text{N·m} = 4.1872 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(4.1872 \times 10^6\ \text{N·mm})}{\pi(63\ \text{N/mm}^2)}} = 69.7\ \text{mm}$
>
> > [!success] Answer
> > $D = 69.7\ \text{mm}$; use **70 mm**.

![[14.3-37-loads-example-14.15.webp|345]]
*Example 14.15: loads of 6250 N and 16 250 N on a 2400 mm span, for Worked Example 13. Slide 81.*

> [!example] Worked Example 13. Two gears on a long shaft, both theories (Example 14.15)
> A nickel steel shaft spans 2400 mm between bearings A and B. Gear C, 250 mm from A, applies a net downward force of 6250 N. Gear D, 400 mm from B (2.0 m from A), applies a net downward force of 16 250 N. The shaft transmits 20 kW at 120 rpm ($T = 1591.5\ \text{N·m}$). Take $k_m = 1.5$ and $k_t = 1.2$. Allowable stresses: 56 MPa in shear, 100 MPa in tension. Find the diameter. *(Mallare L03, slides 79 to 83)*
>
> **Reactions**
>
> $\Sigma M_A = 0$: $R_B(2.4\ \text{m}) = 6250(0.25) + 16\,250(2.0)$
>
> $R_B = 14\,192.7\ \text{N}$
>
> $R_A = 6250 + 16\,250 - 14\,192.7 = 8307.3\ \text{N}$
>
> **Bending moments**
>
> $M_C = R_A(0.25\ \text{m}) = 8307.3(0.25) = 2076.8\ \text{N·m}$
>
> $M_D = R_B(0.4\ \text{m}) = 14\,192.7(0.4) = 5677.1\ \text{N·m} = M_{\max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(1.5 \times 5677.1)^2 + (1.2 \times 1591.5)^2} = \sqrt{8515.65^2 + 1909.8^2} = 8727.2\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(8.7272 \times 10^6\ \text{N·mm})}{\pi(56\ \text{N/mm}^2)}} = 92.6\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(k_m M_{\max} + T_e) = \tfrac{1}{2}(8515.65 + 8727.2) = 8621.4\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(8.6214 \times 10^6\ \text{N·mm})}{\pi(100\ \text{N/mm}^2)}} = 95.8\ \text{mm}$
>
> > [!success] Answer
> > Normal stress theory controls: $D = 95.8\ \text{mm}$; use **100 mm**.

![[14.3-38-hoisting-winch-fbd-example-14.16.webp|480]]
*Free body diagram of the winch shaft for Worked Example 14: gear force at G, drum torque, bearings B1 and B2, load at D. Slide 84.*

> [!example] Worked Example 14. Hoisting winch drive (Example 14.16)
> A hoist lifts 8 kN at 50 m/min on a 0.5 m diameter drum keyed to a shaft. It is driven by a motor through a 12:1 reducer with an overall efficiency of 80 %. A 450 mm drive gear overhangs the nearest bearing by 150 mm and delivers the drive torque. Allowable stresses: 115 MPa in tension, 50 MPa in shear. Take $k_m = 2.0$ and $k_t = 1.5$. Find (1) the motor power, (2) the drum torque, (3) the shaft diameter. *(Mallare L03, slides 84 to 87)*
>
> **Drum speed**
>
> $\omega = \dfrac{v}{R_{\text{drum}}} = \dfrac{(50/60)\ \text{m/s}}{0.25\ \text{m}} = 3.333\ \text{rad/s}$
>
> $N_{\text{drum}} = \dfrac{3.333 \times 60}{2\pi} = 31.83\ \text{rpm}$; $N_{\text{motor}} = 12(31.83) = 382\ \text{rpm}$
>
> **(1) Power**
>
> $P_{\text{out}} = F v = (8000\ \text{N})(50/60\ \text{m/s}) = 6667\ \text{W} = 6.67\ \text{kW}$
>
> $P_{\text{motor}} = \dfrac{P_{\text{out}}}{\eta} = \dfrac{6.67\ \text{kW}}{0.80} = 8.33\ \text{kW}$
>
> **(2) Drum torque**
>
> $T = F R_{\text{drum}} = (8000\ \text{N})(0.25\ \text{m}) = 2000\ \text{N·m}$
>
> **Gear tooth force and bending moment**
>
> $F_t = \dfrac{T}{R_{\text{gear}}} = \dfrac{2000\ \text{N·m}}{0.225\ \text{m}} = 8889\ \text{N}$
>
> $M = F_t \times \text{overhang} = (8889\ \text{N})(0.15\ \text{m}) = 1333.3\ \text{N·m}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.0 \times 1333.3)^2 + (1.5 \times 2000)^2} = \sqrt{2666.7^2 + 3000^2} = 4013.9\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(4.0139 \times 10^6\ \text{N·mm})}{\pi(50\ \text{N/mm}^2)}} = 74.2\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(2666.7 + 4013.9) = 3340.3\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(3.3403 \times 10^6\ \text{N·mm})}{\pi(115\ \text{N/mm}^2)}} = 66.6\ \text{mm}$
>
> > [!success] Answer
> > (1) $P_{\text{motor}} = 8.33\ \text{kW}$. (2) $T = 2000\ \text{N·m}$. (3) Shear theory controls: $D = 74.2\ \text{mm}$; use **75 mm**.

## 12. Worked examples: rigidity and the hollow shaft

![[14.3-43-rigidity-spindle-and-hollow-ex15-16.webp|540]]
*Rigidity-governed spindle twist of Example 14.21 (left) and same-outside-diameter solid versus hollow comparison of Example 14.22 (right).*

> [!example] Worked Example 15. Spindle sized for rigidity (Example 14.21)
> A steel machine tool spindle transmits 4 kW at 800 rpm. The twist must not exceed $0.25^\circ$ per metre, with $G = 84\ \text{GPa}$. Find (1) the diameter for rigidity and (2) the induced shear stress. *(Mallare L03, slides 89 to 91)*
>
> **Torque**
>
> $T = \dfrac{60(4000\ \text{W})}{2\pi(800\ \text{rpm})} = 47.75\ \text{N·m} = 47\,746.5\ \text{N·mm}$
>
> **Allowable twist in radians** over $L = 1000\ \text{mm}$
>
> $\theta = 0.25^\circ \times \dfrac{\pi}{180^\circ} = 0.004\,363\,3\ \text{rad}$
>
> **(1) Diameter** from $\theta = TL/(JG)$ with $J = \pi D^4/32$
>
> $D^4 = \dfrac{32\,T\,L}{\pi\,G\,\theta}$
>
> $D^4 = \dfrac{32(47\,746.5\ \text{N·mm})(1000\ \text{mm})}{\pi(84 \times 10^3\ \text{N/mm}^2)(0.004\,363\,3\ \text{rad})} = \dfrac{1.527\,89 \times 10^9}{1151.45} = 1\,326\,920\ \text{mm}^4$
>
> $D = \sqrt[4]{1\,326\,920} = 33.94\ \text{mm}$
>
> **(2) Shear stress**
>
> At $D = 33.94\ \text{mm}$: $\tau = \dfrac{16T}{\pi D^3} = \dfrac{16(47\,746.5)}{\pi(33.94)^3} = 6.22\ \text{MPa}$
>
> At the standard 35 mm: $\tau = \dfrac{16(47\,746.5)}{\pi(35)^3} = 5.67\ \text{MPa}$
>
> > [!success] Answer
> > (1) $D = 33.94\ \text{mm}$; use **35 mm**. (2) $\tau = 6.22\ \text{MPa}$ at the computed diameter, 5.67 MPa at 35 mm.

At 5.67 MPa, the induced stress is a small fraction of any allowable shear limit for steel. The twist limit fixed this diameter.

> [!example] Worked Example 16. Hollow against solid, same outside diameter (Example 14.22)
> Compare the weight, strength, and stiffness of a hollow shaft with those of a solid shaft of the same outside diameter, material, and length. The inside diameter of the hollow shaft is half its outside diameter ($k = 0.5$). *(Mallare L03, slides 92 to 94)*
>
> **Weight** (same density and length, so weight follows cross-sectional area)
>
> $A_s = \dfrac{\pi}{4}D^2$; $A_h = \dfrac{\pi}{4}(D^2 - d^2) = \dfrac{\pi}{4}D^2(1 - k^2)$
>
> $\dfrac{W_h}{W_s} = 1 - k^2 = 1 - 0.5^2 = 0.75$
>
> **Strength** (torque capacity at the same allowable shear stress)
>
> $T_s = \dfrac{\pi}{16}\tau D^3$; $T_h = \dfrac{\pi}{16}\tau D^3(1 - k^4)$
>
> $\dfrac{T_h}{T_s} = 1 - k^4 = 1 - 0.5^4 = 0.9375$
>
> **Stiffness** (torsional stiffness $GJ/L$, so it follows $J$)
>
> $J_s = \dfrac{\pi}{32}D^4$; $J_h = \dfrac{\pi}{32}D^4(1 - k^4)$
>
> $\dfrac{J_h}{J_s} = 1 - k^4 = 1 - 0.5^4 = 0.9375$
>
> > [!success] Answer
> > The hollow shaft has **75 %** of the weight and **93.75 %** of both the strength and the stiffness of the solid shaft.

## 13. Self-checks

> [!question]- 1. A shaft transmits 30 kW at 500 rpm in pure torsion with an allowable shear stress of 40 MPa. Find the diameter.
> > [!success]- Answer
> > $T = 60(30\,000)/(2\pi \times 500) = 573.0\ \text{N·m} = 572\,960\ \text{N·mm}$. $D = \sqrt[3]{16(572\,960)/(\pi \times 40)} = 41.8\ \text{mm}$; use 42 mm.

> [!question]- 2. A problem gives $M$, $T$ and only an allowable shear stress. Which equivalent moment is used, and with which constant?
> > [!success]- Answer
> > Use the equivalent twisting moment $T_e = \sqrt{M^2 + T^2}$ with $D = \sqrt[3]{16T_e/(\pi S_s)}$. The constant 32 belongs to $M_e$ and the tensile stress.

> [!question]- 3. A rotating shaft carries a perfectly steady belt pull. Why is $k_m = 1.5$ and not 1.0?
> > [!success]- Answer
> > Rotation under a load of fixed direction makes the bending stress in every surface fibre completely reversed once per revolution. The external load is steady, but the bending stress is cyclic, so a fatigue factor is needed even with no shock. The steady torque does not reverse, so $k_t = 1.0$.

> [!question]- 4. In a two-plane problem the vertical moment peaks at station 1 and the horizontal moment peaks at station 2. A student combines those two maxima. What is wrong?
> > [!success]- Answer
> > The resultant moment must be formed at one station from the two moments acting there. Combining maxima from different stations produces a moment that exists nowhere on the shaft and oversizes it. Compute $M = \sqrt{M_v^2 + M_h^2}$ at each station and take the largest.

> [!question]- 5. A belt pulley has tensions of 3000 N and 1000 N on a 400 mm diameter pulley. What force bends the shaft and what torque twists it?
> > [!success]- Answer
> > Bending force: the sum, 4000 N (when both tensions act in the same direction). Torque: the difference times the radius, $(3000 - 1000)(0.2\ \text{m}) = 400\ \text{N·m}$.

> [!question]- 6. A hollow shaft has $k = 0.6$. For the same outside diameter as a solid shaft, what fractions of the weight and of the torsional strength does it have?
> > [!success]- Answer
> > Weight: $1 - 0.6^2 = 0.64$. Strength: $1 - 0.6^4 = 0.870$. It keeps 87 % of the strength with 64 % of the weight.

> [!question]- 7. A general transmission shaft is 50 mm in diameter. Over what length may it twist $1^\circ$, and what torque produces that twist if $G = 80\ \text{GPa}$?
> > [!success]- Answer
> > Length: 20 diameters, or 1000 mm. $J = \pi(50)^4/32 = 613\,592\ \text{mm}^4$. $T = \theta JG/L = (0.017\,453)(613\,592)(80\,000)/1000 = 856\,700\ \text{N·mm} = 857\ \text{N·m}$.

> [!question]- 8. Rank the three empirical formulas by the power they allow for the same shaft and speed.
> > [!success]- Answer
> > Short shafts and countershafts ($D^3N/38$) allow the most, line shafts carrying pulleys ($D^3N/53.5$) less, and main power-transmitting shafts ($D^3N/80$) the least.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Pure torsion sizing

**Spot it.** Power $P$ (kW or hp), speed $N$ (rpm), allowable shear stress $S_s$, and "neglect bending" (or a peak-to-mean torque percentage / hollow ratio $k = D_i/D_o$).
**3-Minute Steps.**
1. Compute mean torque: $T = 60P/(2\pi N)$ (with $P$ in W) or $T = 9550 P_{\text{kW}}/N$ in N·m. Multiply by $1000$ for N·mm.
2. If peak torque exceeds mean by $p\%$, multiply $T$ by $(1 + p/100)$.
3. Solve $D = \sqrt[3]{16T/(\pi S_s)}$ for solid, or $D_o = \sqrt[3]{16T/[\pi S_s(1 - k^4)]}$ and $D_i = kD_o$ for hollow. Round up to the next standard size.
**Traps and conventions.** Forgetting $\times 1000$ on N·m makes $D$ ten times too small. If $S_s$ is not given and the problem specifies commercial shafting with a keyway, use ASME $S_s = 42\text{ MPa}$ (56 MPa without keyway).
**Sanity check.** A 20 kW shaft at 200 rpm is roughly 50 mm in diameter; doubling torque increases $D$ by only $\sqrt[3]{2} = 1.26$.

### Pattern 2: PSME / Machinery's Handbook empirical shaft sizing

**Spot it.** Keywords "main power-transmitting shaft", "line shaft carrying pulleys", or "short shaft / countershaft" with no allowable stress given.
**3-Minute Steps.**
1. Pick the divisor $C$: 80 (main), 53.5 (line), or 38 (short) in IP units ($D$ in in, $P$ in hp, $N$ in rpm).
2. Solve $D = \sqrt[3]{C P / N}$ directly (or convert kW to hp by dividing by 0.746 first, then convert inches to mm by multiplying by 25.4).
**Traps and conventions.** Never plug kW or mm into the 80 / 53.5 / 38 formulas; either convert to hp and inches or use the SI divisors ($1.755 \times 10^6$, $1.1738 \times 10^6$, $0.837 \times 10^6$).
**Sanity check.** For the same $P$ and $N$, $D_{\text{main}} > D_{\text{line}} > D_{\text{short}}$.

### Pattern 3: Combined bending and torsion (both theories)

**Spot it.** Both $M$ and $T$ given (or computable), with $S_s$ alone or both $S_s$ and $S_t$ given.
**3-Minute Steps.**
1. Apply ASME factors first if stated: $M' = k_m M$, $T' = k_t T$ (default $k_m = k_t = 1$ when shock/fatigue factors are not mentioned).
2. Compute $T_e = \sqrt{(M')^2 + (T')^2}$ and $D_{\text{shear}} = \sqrt[3]{16T_e/(\pi S_s)}$.
3. If $S_t$ is also given, compute $M_e = \tfrac{1}{2}(M' + T_e)$ and $D_{\text{normal}} = \sqrt[3]{32M_e/(\pi S_t)}$.
4. Report the larger of $D_{\text{shear}}$ and $D_{\text{normal}}$.
**Traps and conventions.** Watch for a dropped $\tfrac{1}{2}$ in $M_e$, swapped 16 and 32 constants, or $k_m$ applied outside the square root.
**Sanity check.** $T_e$ must be larger than both $k_m M$ and $k_t T$; $M_e$ always lies between $k_m M$ and $T_e$.

### Pattern 4: Two-plane loading with pulleys and gears

**Spot it.** Bearings A and B carrying a pulley and/or gear with vertical and horizontal forces (or belt tensions $T_1, T_2$ and gear pressure angle $\phi$).
**3-Minute Steps.**
1. Convert each element to forces: belt $F_b = T_1 + T_2$ and $T = (T_1 - T_2)R$; gear $F_t = T/R$ and $F_r = F_t \tan\phi$.
2. Solve vertical bearing reactions and $M_v$ at every load point (or bearing for overhangs).
3. Solve horizontal bearing reactions and $M_h$ at those same stations.
4. Combine at each station: $M_i = \sqrt{M_{v,i}^2 + M_{h,i}^2}$, pick $M_{\max}$, then run Pattern 3.
**Traps and conventions.** Combining $M_{v,\max}$ and $M_{h,\max}$ from different stations; forgetting pulley weight in the vertical plane; using $FL/2$ instead of $FL/4$ for a central load.
**Sanity check.** For an overhung load $a$ outside a bearing, $M$ at that bearing is simply $Fa$, so you do not need to solve bearing reactions.

### Pattern 5: Torsional rigidity and solid-to-hollow replacement

**Spot it.** Maximum twist angle ($\theta$ in degrees per metre, degrees per foot, or $1^\circ$ in $20D$), shear modulus $G$, or "replace a solid shaft with a hollow shaft of equal strength / same weight".
**3-Minute Steps.**
1. Convert $\theta$ to radians: $\theta_{\text{rad}} = \theta^\circ \times \pi/180$. Match length units ($L$ in mm, $T$ in N·mm, $G$ in MPa).
2. Solve $D = \sqrt[4]{32TL/(\pi G \theta)}$ (fourth root). For a hollow shaft, divide inside the fourth root by $(1 - k^4)$.
3. For equal-strength replacement, $D_o = D/\sqrt[3]{1 - k^4}$; weight ratio to the replaced solid shaft is $(D_o^2 - D_i^2)/D^2 = (1 - k^2)/(1 - k^4)^{2/3}$.
**Traps and conventions.** Leaving $\theta$ in degrees or taking a cube root instead of a fourth root.
**Sanity check.** A rigidity-sized spindle almost always has an induced shear stress below 15 MPa.

## Appendix A. Formula sheet

**Power, torque and empirical sizing**

| Quantity | Formula |
|---|---|
| Power (SI base) | $P = 2\pi NT/60$ (W, N·m, rpm) |
| Power (SI shortcut) | $P_{\text{kW}} = NT/9550$ |
| Power (IP) | $P_{\text{hp}} = TN/63\,025$ (lb·in, rpm) |
| Belt pulley | bending force $T_1 + T_2$; torque $(T_1 - T_2)R$ |
| Spur gear | $F_t = T/R$; $F_r = F_t \tan\phi$ |
| PSME empirical (IP: hp, in, rpm) | main $D^3N/80$; line $D^3N/53.5$; short $D^3N/38$ |
| PSME empirical (SI: kW, mm, rpm) | main $D^3N/(1.755 \times 10^6)$; line $D^3N/(1.1738 \times 10^6)$; short $D^3N/(0.837 \times 10^6)$ |

**ASME allowable stresses (commercial steel shafting)**

| Condition | Shear $S_s$ | Tension / bending $S_t$ |
|---|---|---|
| Without keyway allowance | 56 MPa (8000 psi) | 112 MPa (16 000 psi) |
| With keyway allowance (25% less) | 42 MPa (6000 psi) | 84 MPa (12 000 psi) |
| Definite physical specifications | $\min(0.30\,\sigma_{el},\, 0.18\,\sigma_u)$ | $\min(0.60\,\sigma_{el},\, 0.36\,\sigma_u)$ |

**Stress and sizing, solid shaft** (for hollow, replace $D^3$ by $D_o^3(1 - k^4)$)

| Loading | Stress | Sizing relation |
|---|---|---|
| Pure torsion | $S_s = 16T/(\pi D^3)$ | $D = \sqrt[3]{16T/(\pi S_s)}$ |
| Pure bending | $S_t = 32M/(\pi D^3)$ | $D = \sqrt[3]{32M/(\pi S_t)}$ |
| Combined, shear theory (Tresca) | $S_s = 16T_e/(\pi D^3)$ | $T_e = \sqrt{(k_m M)^2 + (k_t T)^2}$ |
| Combined, normal stress theory (Rankine) | $S_t = 32M_e/(\pi D^3)$ | $M_e = \tfrac{1}{2}(k_m M + T_e)$ |
| Combined with axial thrust $F$ | replace $k_m M$ by $k_m M + \dfrac{\alpha F D_o(1 + k^2)}{8}$ | $\alpha = 1$ (tension); $\alpha = \dfrac{1}{1 - 0.0044(L/K)}$ ($L/K < 115$, compression) |
| Transverse shear (solid) | $S_s = 4V/(3A) = 16V/(3\pi D^2)$ | |

**Bending moments**

| Case | $M_{\max}$ |
|---|---|
| Central load on span $L$ | $FL/4$ |
| Off-centre load ($a + b = L$) | $Fab/L$ |
| Overhung load at distance $a$ | $Fa$ |
| Two perpendicular planes | $M = \sqrt{M_v^2 + M_h^2}$ at each station |

**Rigidity, bearing spacing, hollow shafts and stress concentration**

| Quantity | Formula |
|---|---|
| Angle of twist | $\theta = TL/(JG)$ rad |
| Diameter for twist limit | $D = \sqrt[4]{32TL/(\pi G\theta)}$ |
| Machinery's Handbook twist shortcuts | $0.08^\circ/\text{ft}$: $D = 0.29\sqrt[4]{T} = 4.6\sqrt[4]{P/N}$; $1^\circ$ in $20D$: $D = 0.31\sqrt[3]{T} = 4.0\sqrt[3]{P/N}$ (IP) |
| Max bearing spacing (ft, $D$ in in) | $L = 8.95\,D^{2/3}$ (no pulleys); $L = 5.2\,D^{2/3}$ (with pulleys) |
| Hollow to solid, same $D_o$ | weight $1 - k^2$; strength and stiffness $1 - k^4$ |
| Hollow to solid, equal strength | $D_o^3(1 - k^4) = D^3$ |
| Stress concentration | $\sigma_{\max} = K_t\sigma_{\text{nom}}$; $\tau_{\max} = K_{ts}\tau_{\text{nom}}$ |

## Appendix B. Board traps

1. **Convert torque to N·mm** before dividing by a stress in MPa. Mixing N·m with MPa produces a diameter 10 times too small.
2. **Put power in watts** inside $T = 60P/(2\pi N)$: 20 kW is 20 000 W.
3. **Pair 16 with torque and shear stress; pair 32 with bending moment and tensile stress.**
4. **Include the factor of $\tfrac{1}{2}$ in $M_e = \tfrac{1}{2}(k_m M + T_e)$.** Omitting the half is the single most common combined-stress mistake.
5. **Apply $k_m$ to $M$ and $k_t$ to $T$ inside the radical before squaring.** Multiplying $T_e$ afterwards gives the wrong result whenever $k_m \ne k_t$.
6. **Size for the maximum torque** whenever a problem states that peak torque exceeds mean torque.
7. **For a belt pulley, the sum of tensions bends the shaft and the difference twists it.**
8. **Combine $M_v$ and $M_h$ at the same axial station**, never the peak vertical moment from one station with the peak horizontal moment from another.
9. **An overhung load peaks at the bearing ($Fa$); a central load peaks at midspan ($FL/4$, never $FL/2$).**
10. **When both $S_s$ and $S_t$ are given, compute both diameters and keep the larger.**
11. **Convert twist limits to radians** before plugging into $\theta = TL/(JG)$; $1^\circ = 0.017\,453\text{ rad}$.
12. **Rigidity uses a fourth root; strength uses a cube root** (except the $1^\circ$ in $20D$ shortcut, where $L = 20D$ cancels one power of $D$ and leaves a cube root).
13. **Check units on empirical and bearing-spacing formulas:** $D^3N/80$, $D^3N/53.5$, $D^3N/38$ take hp, inches, and rpm; $L = 5.2\,D^{2/3}$ takes $D$ in inches and outputs $L$ in feet.
14. **Distinguish same-$D_o$ from equal-strength hollow comparisons.** Same outside diameter: weight $1 - k^2$, strength $1 - k^4$. Equal strength: $D_o^3(1 - k^4) = D^3$.
15. **Separate $k_t$ from $K_t$:** lowercase $k_t$ is the ASME torsional shock factor; uppercase $K_t$ is the geometric stress concentration factor.
16. **Apply the 25 % ASME keyway reduction** whenever a problem specifies commercial shafting with a keyway (56 MPa drops to 42 MPa in shear; 112 MPa drops to 84 MPa in tension).
17. **Distinguish an axle from a shaft:** an axle is stationary and carries bending moment only, so $T = 0$.
18. **Round the computed diameter up, never down, to the next standard commercial size.**

## Appendix C. Source index

**Mallare, Lesson 03 Shaft Loading and Combined Stress Design (with solution)**

| Slide | Content | Section |
|---|---|---|
| 1 to 2 | Title; Module 1 divider | not used (title) |
| 3 | Definition of a shaft | 1 |
| 4 to 5 | Transmission and machine shafts | 1 |
| 6 to 7 | Shafts in real systems | 1 |
| 8 | Mounted elements as known loads | 1 |
| 9 | Manufacturing and materials | 1.2 |
| 10 | Standard commercial sizes | 1.3 |
| 11 | Module 2 divider | not used (title) |
| 12 | Empirical power equations | 2.2 |
| 13 | Power, torque and speed | 2.1 |
| 14 to 15 | High-torque and hollow shaft applications | 1 |
| 16 to 18 | Example 14.1 | Worked Example 1 |
| 19 to 21 | Example 14.2 | Worked Example 2 |
| 22 | Polar moment and polar section modulus | 3.1 |
| 23 | Solid and hollow shafts in torsion | 3.1, 3.2 |
| 24 to 27 | Example 14.3 | Worked Example 3 |
| 28 | Module 3 divider | not used (title) |
| 29 | Shear and bending moment diagram rules | 4.1 |
| 30 | Resolving loads into two planes | 4.2 |
| 31 | Resultant moment and torque distribution | 4.2 |
| 32 | Module 4 divider | not used (title) |
| 33 | Bending stress and transverse shear | 4.3 |
| 34 to 36 | Example 14.4 | Worked Example 4 |
| 37 | Combined stress on a surface element | 5.1 |
| 38 to 41 | Example 14.5 | Worked Example 5 |
| 42 | Principal stresses and Mohr's circle | 5.1 |
| 43 | Failure theories and equivalent moments | 5.2 |
| 44 to 47 | Example 14.6 | Worked Example 6 |
| 48 to 50 | Example 14.8 | Worked Example 7 |
| 51 to 56 | Example 14.10 | Worked Example 8 |
| 57 to 62 | Example 14.11 | Worked Example 9 |
| 63 | Module 5 divider | not used (title) |
| 64 | Fatigue in rotating shafts | 6.1 |
| 65 | ASME factored equations and factors | 6.2 |
| 66 | Stress concentrations | 6.3 |
| 67 to 70 | Example 14.12 | Worked Example 10 |
| 71 to 74 | Example 14.13 | Worked Example 11 |
| 75 to 78 | Example 14.14 | Worked Example 12 |
| 79 to 83 | Example 14.15 | Worked Example 13 |
| 84 to 87 | Example 14.16 | Worked Example 14 |
| 88 | Torsional rigidity and limits | 7.1 |
| 89 to 91 | Example 14.21 | Worked Example 15 |
| 92 to 94 | Example 14.22 | Worked Example 16, 3.2 |
| 95 | Design flowchart | 8 |
| 96 | End slide | not used (title) |

**Khurmi and Gupta, *A Textbook of Machine Design* (14th ed.), Chapter 14**

| Pages | Content | Section |
|---|---|---|
| 509 to 510 | Shaft, axle, spindle definitions; steel properties and Table 14.1; cold-rolling residual stresses; standard lengths and diameter series | 1, 1.1, 1.2, 1.3 |
| 511 | ASME code permissible tensile and shear stresses with and without keyway allowance | 1.1, Appendix A |
| 512 to 513 | Hollow shaft torsion and equal-strength replacement $D_o^3(1 - k^4) = D^3$ | 3.1, 3.2 |
| 516 to 519 | Bending and combined bending-torsion equivalent moments | 4.3, 5.2 |
| 545 to 546 | Combined bending, torsion, and axial load with column factor $\alpha$ | 5.3, Appendix A |

**Llovido, *Machine Design Reviewer* (2012), Section B: Shafts**

| Pages | Content | Section |
|---|---|---|
| 7 | Shaft, axle, spindle, line shaft, and countershaft definitions | 1 |
| 10 to 12 | PSME Code allowable stresses (27.6, 41.5, 58.7 MPa), SI empirical formulas, Machinery's Handbook torsional twist shortcuts, lateral deflection limit (0.010 in/ft), and bearing spacing formulas | 2.2, 3.1, 7.1, 7.2, Appendix A |

**New figures added in this retrofit (`Images/`)**

| File | Description | Section |
|---|---|---|
| `14.3-41-empirical-power-curves.webp` | Rated power vs. diameter at 300 rpm for Main, Line, and Short empirical shaft classes | 2.2 |
| `14.3-42-pure-torsion-sizing-ex1-to-3.webp` | Three-panel schematic of Worked Examples 14.1, 14.2, and 14.3 | 9 |
| `14.3-43-rigidity-spindle-and-hollow-ex15-16.webp` | Spindle twist limit (Ex. 14.21) and hollow vs. solid comparison (Ex. 14.22) | 12 |

[^camshaft]: Slide 7 heads this item "Internal Combustion Engine Crankshafts" but describes a shaft that "converts rotational motion into precise linear actuation to open and close engine cylinder valves", is "strictly internal" and is driven by the timing belt. That is the camshaft. The crankshaft converts the reciprocating motion of the pistons into rotation and does deliver power out of the engine. *(Mallare L03, slide 7)*

[^standard-sizes]: The deck's own answers do not always follow the increments of slide 10. They are rounded to the nearest 5 or 10 mm (86.1 to 90, 95.8 to 100, 32.1 to 35, 74.2 to 75), where the slide-10 series would allow 88, 96, 33 and 76 mm. In an examination, state the computed diameter first and then the standard size, using the size series the question specifies. *(Mallare L03, slides 10, 41, 47, 83 and 87)*

[^hollow-saving]: Slide 27 states that coring the 25 mm hole sheds "25 % of the total steel mass". The 25 % figure is the saving against a solid shaft of the same 50 mm outside diameter ($1 - k^2 = 0.75$). Against the 48 mm solid shaft that the hollow one replaces in this example, the area ratio is $(50^2 - 25^2)/48^2 = 0.814$, a saving of 18.6 %. *(Mallare L03, slide 27)*
