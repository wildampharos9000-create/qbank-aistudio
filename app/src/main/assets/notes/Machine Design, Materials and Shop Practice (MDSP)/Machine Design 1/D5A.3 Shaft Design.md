---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Shafts & keys"
subtopic:
  - Shaft types and manufacture
  - Power, torque and empirical sizing
  - Pure torsion, solid and hollow shafts
  - Bending and combined loading
  - Equivalent twisting and bending moments
  - ASME shock and fatigue factors
  - Torsional rigidity
concepts:
  - transmission and machine shafts
  - P = 2 pi N T / 60
  - polar section modulus
  - two-plane load resolution
  - maximum shear stress (Tresca) theory
  - maximum normal stress (Rankine) theory
  - km and kt factors
  - stress concentration
  - angle of twist limits
sources:
  - "Mallare, Lesson 03 Shaft Loading and Combined Stress Design (with solution), slides 1-96"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
---
# Shaft Design

> [!abstract] Overview
> - **Section 1** defines a shaft, separates transmission shafts from machine shafts, and covers manufacture and standard sizes.
> - **Section 2** gives the power-torque relation and the empirical (PSME) sizing formulas.
> - **Section 3** sizes shafts in pure torsion, solid and hollow. Worked Examples 1 to 3 and 16.
> - **Section 4** sets up loads in two planes and the resultant bending moment, then sizes a shaft in pure bending. Worked Example 4.
> - **Section 5** combines bending and torsion through the equivalent twisting moment (maximum shear stress theory) and the equivalent bending moment (maximum normal stress theory). Worked Examples 5 to 9.
> - **Section 6** adds the ASME shock and fatigue factors $k_m$ and $k_t$, and stress concentration. Worked Examples 10 to 14.
> - **Section 7** sizes a shaft for torsional rigidity. Worked Example 15.
> - **Section 8** is the design procedure in order.

**Sources.** Mallare, *Shaft Loading and Combined Stress Design*, the 96-slide version with solutions, cited as *(Mallare L03, slide n)*. The 64-slide version without solutions has the same content. Example numbers (14.1, 14.2 and so on) are the deck's own and are kept in each worked example's title.

**How to read this pack.** Almost every problem in this lesson is the same four steps: find the torque, find the maximum bending moment, combine them into one equivalent moment, and solve one cube-root formula for the diameter. Sections 3 to 6 add one element at a time to that chain.

**Assumed background.** Torsion ($\tau = Tr/J$), bending ($\sigma = Mc/I$) and the factor of safety from [[D5A.1 Introduction to Machine Design]]; beam reactions and bending moments from statics. The question-bank note is [[Shafts & keys]].

## 1. Shafts: definition, types and manufacture

> [!info] Shaft
> A **shaft** is a rotating machine element, usually circular in cross-section, used to transmit power from one part to another, or from a machine that produces power to a machine that absorbs it.
>
> *(Mallare L03, slide 3)*

| | **Transmission shaft** | **Machine shaft** |
|---|---|---|
| Function | Transmits power between the source (prime mover) and the machines absorbing it | Forms an integral part of the machine itself |
| Examples | Line shafts, countershafts, jackshafts | Engine crankshafts, gearbox main shafts |

*(Mallare L03, slides 4 and 5)*

![[14.3-03-types-of-shafts.png|480]]
*Kinds of shaft: transmission, input, line, machine, spindle, crank, counter and output shafts. Slide 3.*

![[14.3-04-ship-propeller-shaft-line.png|380]]
*Transmission shafting on a ship: line shaft, bearings, stern tube and tail shaft to the propeller. Slide 6.*

![[14.3-05-crankshaft-machine-shaft.png|360]]
*A crankshaft: a machine shaft forming part of the machine itself. Slide 7.*

**Transmission shafts always carry bending as well as torque**, because the pulleys, sprockets and gears mounted on them apply transverse forces. This is the reason most of the lesson concerns combined loading. *(Mallare L03, slide 5)*

Shafts in service *(Mallare L03, slides 6, 7, 14 and 15)*:

- **Automotive driveshaft (propeller shaft):** connects the transmission output to the rear differential; made as a **thin-walled hollow tube** to lower rotational inertia and raise the critical speed, which avoids whipping at high speed.
- **Marine propulsion shaft:** connects the reduction gear to the propeller over a long span; carries torsion together with a steady **axial compressive thrust** from the propeller.
- **Cooling tower fan shaft:** long composite or stainless steel shaft from an external motor to a right-angle gearbox, in a humid environment.
- **Engine camshaft:** converts rotation into linear motion to open and close the valves; internal to the engine, driven by the timing belt, loaded in bending at the journals and in torsion.[^camshaft]
- **Centrifugal pump shaft:** supports the impeller; carries continuous torque with unbalanced hydraulic radial forces and corrosive fluid.
- **High-torque, low-speed shafts:** sugar mill rollers and crushing drives turn at **3 to 10 rpm** under very large torque, on solid forged shafts often over 300 to 500 mm in diameter; clarifier and thickener centre shafts are sized by torque so that a stalled rake does not yield the shaft.
- **Hollow shafts where mass or routing matters:** concentric spools of turbofan engines; wind turbine main shafts, which pass hydraulic and electrical lines through the bore.

**Mounted elements are treated as known loads.** A belt pulley transmits torque through the difference of the belt tensions and pulls on the shaft with their sum. A gear or sprocket transmits torque at its pitch radius and applies tangential and radial forces. For shaft design the gear tooth geometry is not needed; each element is a concentrated force and a torque at its position. *(Mallare L03, slide 8)*

> [!tip] Quick fact
> Transmission shafts always carry bending as well as torque. Belt pulley: the sum of the tensions bends the shaft, the difference twists it.

### 1.1 Manufacture

| Process | Result |
|---|---|
| **Hot rolling** | Bulk forming of round bar; good grain structure, **rough surface and loose tolerances** |
| **Cold drawing or cold rolling** | **Higher yield and tensile strength** by strain hardening; smooth finish and close dimensional control |
| **Turning and grinding** | Precision bearing seats, shoulders and snap-ring grooves |
| **Forging** | Large shafts (turbines, marine propeller shafts); keeps the grain flow continuous along the shaft, then turned on a lathe |

*(Mallare L03, slide 9)*

![[14.3-08-cold-drawing-die.png|420]]
*Cold drawing: the hot-rolled bar is pulled through a carbide die, giving a smooth, accurate, stronger bar. Slide 9.*

### 1.2 Standard sizes

Sizing to standard stock avoids custom machining and matches off-the-shelf bearings and bushings. *(Mallare L03, slide 10)*

| Diameter range | Increment |
|---|---|
| Up to 25 mm | 0.5 mm |
| 25 to 50 mm | 1 mm |
| 50 to 100 mm | 2 mm |
| 100 to 200 mm | 5 mm |

The computed diameter is a minimum; the answer is the **next standard size above it**.[^standard-sizes]

> [!tip] Quick fact
> Round the computed diameter up, never down, to the standard size.

## 2. Power, torque and empirical sizing

### 2.1 Power and torque

$$P = T\omega = \frac{2\pi N T}{60}$$

*(Mallare L03, slide 13)*

| Units | Formula |
|---|---|
| SI: $P$ in kW, $T$ in N·m, $N$ in rpm | $P = \dfrac{2\pi N T}{60 \times 10^3} = \dfrac{NT}{9550}$ |
| English: $P$ in hp, $T$ in lb·in, $N$ in rpm | $P = \dfrac{TN}{63\,025}$ |

Solved for torque, with $P$ in watts: $T = \dfrac{60\,P}{2\pi N}$ in N·m. Multiply by 1000 for N·mm before using a stress in MPa.

> [!tip] Quick fact
> Power goes into $T = 60P/(2\pi N)$ in watts: 20 kW is 20 000. Convert the torque to N·mm before dividing by a stress in MPa.

### 2.2 Empirical formulas

For quick preliminary sizing in plant work, before any stress analysis. $P$ in hp, $D$ in inches, $N$ in rpm. *(Mallare L03, slide 12)*

| Service | Formula |
|---|---|
| **Main power-transmitting shafts** | $P = \dfrac{D^3 N}{80}$ |
| **Line shafts carrying pulleys** | $P = \dfrac{D^3 N}{53.5}$ |
| **Small, short shafts and countershafts** | $P = \dfrac{D^3 N}{38}$ |

**The larger the constant, the less power the same shaft is allowed to carry.** A main shaft is rated most conservatively. A 2 in shaft at 300 rpm is rated 30 hp as a main shaft, 44.9 hp as a line shaft and 63.2 hp as a short shaft.

> [!tip] Quick fact
> The empirical formulas are in hp, inches and rpm. The larger the constant, the less power the shaft may carry.
> A 2 in shaft at 300 rpm is rated 30 hp as a main shaft, 44.9 hp as a line shaft and 63.2 hp as a short shaft.

## 3. Pure torsion

### 3.1 Section properties and stress

> [!info] Polar moment of inertia
> **Polar moment of inertia** $J$ is the geometric measure of a section's resistance to twisting. It governs the angle of twist.
>
> Formula, solid shaft: $J = \dfrac{\pi D^4}{32}$
>
> Units: mm⁴.
>
> *(Mallare L03, slide 22)*

![[14.3-10-polar-moment-of-inertia-shapes.png|300]]
*Polar moment of inertia J for a solid circle, a hollow circle, a rectangle and a square. Slide 22.*

> [!info] Polar section modulus
> **Polar section modulus** $Z_p$ is the geometric measure of a section's strength in torsion. It links torque directly to the peak shear stress at the surface: $T = S_s Z_p$.
>
> Formula, solid shaft: $Z_p = \dfrac{J}{r_{max}} = \dfrac{\pi D^3}{16}$
>
> *(Mallare L03, slide 22)*

The elastic torsion formula ties the three ways of looking at a twisted shaft together:

$$\frac{T}{J} = \frac{\tau}{r} = \frac{G\theta}{L}$$

*(Mallare L03, slide 22)*

| | Solid | Hollow, $k = D_i/D_o$ |
|---|---|---|
| $J$ | $\dfrac{\pi D^4}{32}$ | $\dfrac{\pi D_o^4}{32}(1 - k^4)$ |
| Shear stress | $S_s = \dfrac{16T}{\pi D^3}$ | $S_s = \dfrac{16T}{\pi D_o^3 (1 - k^4)}$ |
| Diameter | $D = \sqrt[3]{\dfrac{16T}{\pi S_s}}$ | $D_o = \sqrt[3]{\dfrac{16T}{\pi S_s (1 - k^4)}}$ |

*(Mallare L03, slide 23)*

![[14.3-11-torsion-stress-solid-hollow.png|350]]
*Torsional shear stress grows linearly from the centre: solid shaft and hollow shaft. Slide 23.*

Since $16/\pi = 5.09$, the solid-shaft formula is also written $D \approx \sqrt[3]{5.1\,T/S_s}$.

> [!tip] Quick fact
> 16 goes with torque and shear stress; 32 goes with bending moment and tensile stress.

### 3.2 Hollow against solid

![[14.3-02-hollow-versus-solid-shaft.png|500]]
*Weight, strength and stiffness of a hollow shaft as fractions of a solid shaft of the same outside diameter, material and length. Plotted from the ratios of Example 14.22.*

![[14.3-09-jet-engine-hollow-shafts.png|420]]
*Jet engine: the low-pressure shaft runs inside the hollow high-pressure shaft. Slide 15.*

**Material near the centre carries almost no stress.** For the same outside diameter, with $k = 0.5$, the hollow shaft has **75 % of the weight** and **93.75 % of the torsional strength and stiffness** of the solid shaft. *(Mallare L03, slides 23, 92 to 94)* The derivation is Worked Example 16.

> [!tip] Quick fact
> Same outside diameter, $k = 0.5$: the hollow shaft has 75 % of the weight and 93.75 % of the torsional strength and stiffness of the solid one.

## 4. Loads in two planes, and bending

### 4.1 Shear and bending moment diagrams

| Rule | Statement |
|---|---|
| 1. Equilibrium | Solve the support reactions with $\Sigma F = 0$ and $\Sigma M = 0$ |
| 2. Step jumps | A point load makes the shear diagram jump by the load |
| 3. Area method | The change in bending moment between two points equals the area under the shear diagram: $\Delta M = \int V\,dx$ |
| 4. Peak moment | The bending moment peaks where the shear force crosses zero |

*(Mallare L03, slide 29)*

![[14.3-12-sfd-bmd-simply-supported.png|380]]
*Simply supported span with a central load P: shear force diagram (±P/2) and bending moment diagram (peak PL/4). Slide 29.*

For a shaft carrying only point loads the bending moment diagram is made of straight lines, so **the maximum is always at a load point or at a support**. Only those stations need to be computed.

Three cases cover most problems:

| Loading | Maximum bending moment |
|---|---|
| Simply supported, central load $F$, span $L$ | $M = FL/4$, at the centre |
| Simply supported, load $F$ at $a$ from one bearing and $b$ from the other | $M = Fab/L$, under the load |
| Overhung (cantilever) load $F$ at distance $a$ outside the bearing | $M = Fa$, at the bearing |

> [!tip] Quick fact
> Overhung load: maximum moment at the bearing. Central load: maximum at the centre, $FL/4$, not $FL/2$.

### 4.2 Resolving loads into two planes

Real loads act at various angles: weights act downward, belt pulls and gear forces in other directions. **Never draw one three-dimensional diagram. Solve two plane problems.** *(Mallare L03, slide 30)*

1. **Vertical plane:** weights and the vertical components of belt pulls and gear forces. Solve the vertical reactions and $M_v$ at each station.
2. **Horizontal plane:** horizontal belt pulls and gear forces. Solve the horizontal reactions and $M_h$ at each station.
3. **Resultant moment** at each station: $M = \sqrt{M_v^2 + M_h^2}$
4. **Torque diagram:** torque exists only between the element where power enters and the element where it leaves.

*(Mallare L03, slide 31)*

![[14.3-06-belt-drive-tensions.png|400]]
*Belt drive: the tight and slack side tensions T1 and T2 load the shaft sideways as well as turning it. Slide 8.*

![[14.3-07-gear-tooth-force-components.png|320]]
*Force between meshing gears: a tangential component (torque) and a radial component (bending). Slide 8.*

The two plane moments are combined at the same station, never the maximum of one plane with the maximum of the other at a different station.

> [!tip] Quick fact
> Combine $M_v$ and $M_h$ at the same station: $M = \sqrt{M_v^2 + M_h^2}$.

### 4.3 Bending stress and transverse shear

| | Solid | Hollow |
|---|---|---|
| Bending stress | $S_t = \dfrac{32M}{\pi D^3}$ | $S_t = \dfrac{32M}{\pi D_o^3(1 - k^4)}$ |
| Diameter | $D = \sqrt[3]{\dfrac{32M}{\pi S_t}}$ | |
| Transverse shear at the neutral axis, solid | $S_s = \dfrac{4V}{3A} = \dfrac{16V}{3\pi D^2}$ | |

*(Mallare L03, slide 33)*

![[14.3-13-shaft-bending-critical-points.png|420]]
*Shaft in bending: the critical points are the section of maximum moment and any section of concentrated stress. Slide 33.*

![[14.3-14-transverse-and-longitudinal-shear.png|380]]
*Transverse shear in a beam comes with an equal longitudinal shear. Slide 33.*

The transverse shear stress is largest at the neutral axis, where the bending stress is zero, and is small for shafts of ordinary proportions. It is neglected in the sizing formulas.

## 5. Combined bending and torsion

### 5.1 The stress state

![[14.3-16-bending-and-axial-stress-elements.png|420]]
*Bending stress σ = Mc/I across a section, and a uniform axial stress σ = P/A. Slide 37.*

![[14.3-17-axial-and-torsional-stress.png|420]]
*Axial load gives σ = P/A; torque gives τ = Tρ/J, growing towards the surface. Slide 37.*

At the outer surface of a shaft carrying both $M$ and $T$, an element has a bending stress and a torsional shear stress at the same point. *(Mallare L03, slide 37)*

$\sigma_x = \dfrac{32M}{\pi D^3}$, $\sigma_y = 0$, $\tau_{xy} = \dfrac{16T}{\pi D^3}$

Neither stress alone describes how hard the material is worked. On planes at other angles through the same point, the normal and shear stresses are different, and they reach these extremes *(Mallare L03, slide 42)*:

| Quantity | Formula | Leads to |
|---|---|---|
| **Maximum principal (normal) stress** | $\sigma_1 = \dfrac{\sigma_x}{2} + \sqrt{\left(\dfrac{\sigma_x}{2}\right)^2 + \tau_{xy}^2}$ | Maximum normal stress theory |
| **Maximum shear stress** | $\tau_{max} = \sqrt{\left(\dfrac{\sigma_x}{2}\right)^2 + \tau_{xy}^2}$ | Maximum shear stress theory |

The planes of maximum shear are at 45° to the principal planes.

![[14.3-18-stress-element-rotated.png|360]]
*The same state of stress on an element, and on the element turned through 45°. Slide 37.*

![[14.3-19-principal-stresses.png|400]]
*Stresses on the given element, and the principal stresses σ1, σ2 on the element turned through θp. Slide 42.*

![[14.3-20-mohrs-circle.png|420]]
*Mohr's circle: centre at the average stress, radius τ_max, principal stresses σ1 and σ2 where it crosses the axis. Slide 42.*

### 5.2 The two failure theories and their equivalent moments

Substituting the surface stresses into the two formulas above and collecting terms gives one fictitious moment for each theory. *(Mallare L03, slide 43)*

> [!info] Equivalent twisting moment
> The **equivalent twisting moment** $T_e$ is the single torque that, acting alone, would produce the same maximum shear stress as $M$ and $T$ acting together.
>
> Formula: $T_e = \sqrt{M^2 + T^2}$
>
> Used with the allowable **shear** stress: $S_{s,max} = \dfrac{16\,T_e}{\pi D^3}$, so $D = \sqrt[3]{\dfrac{16\,T_e}{\pi S_s}}$
>
> Theory: **maximum shear stress theory** (Tresca, Guest), for **ductile** materials such as steel.
>
> *(Mallare L03, slide 43)*

> [!info] Equivalent bending moment
> The **equivalent bending moment** $M_e$ is the single bending moment that, acting alone, would produce the same maximum normal stress as $M$ and $T$ acting together.
>
> Formula: $M_e = \tfrac{1}{2}\left(M + \sqrt{M^2 + T^2}\right) = \tfrac{1}{2}(M + T_e)$
>
> Used with the allowable **tensile (bending)** stress: $S_{t,max} = \dfrac{32\,M_e}{\pi D^3}$, so $D = \sqrt[3]{\dfrac{32\,M_e}{\pi S_t}}$
>
> Theory: **maximum normal stress theory** (Rankine), for **brittle** materials.
>
> *(Mallare L03, slide 43)*

**Which to use.** If only an allowable shear stress is given, use $T_e$. If both allowable stresses are given, compute the diameter both ways and **take the larger**. *(Mallare L03, slide 41)*

The pairing of formula and constant is fixed: **$T_e$ goes with 16 and the shear stress; $M_e$ goes with 32 and the tensile stress.**

> [!tip] Quick fact
> $M_e$ is half of $(M + T_e)$; the half is the term most often dropped.
> With both allowable stresses given, compute both diameters and take the larger.

## 6. Shock, fatigue and stress concentration

### 6.1 Why steady-load formulas are not enough

**A rotating shaft under a steady transverse load is in completely reversed bending.** The load keeps its direction while the shaft turns, so each surface fibre goes from peak tension to peak compression once per revolution (stress ratio $R = -1$). In addition, motor starts, clutch engagement and gear impacts produce torque peaks above the steady value. *(Mallare L03, slide 64)*

![[14.3-31-rotating-beam-fatigue-test.png|440]]
*Rotating-beam fatigue test: as the loaded specimen turns, each fibre passes from maximum tension to maximum compression once per turn. Slide 64.*

The ASME code method allows for both with two multipliers: **$k_m$ on the bending moment and $k_t$ on the torque**.

### 6.2 ASME factored equations

$$T_e = \sqrt{(k_m M)^2 + (k_t T)^2} \qquad M_e = \tfrac{1}{2}\left(k_m M + \sqrt{(k_m M)^2 + (k_t T)^2}\right)$$

with $S_{s,max} = \dfrac{16\,T_e}{\pi D^3}$ and $S_{t,max} = \dfrac{32\,M_e}{\pi D^3}$ as before. *(Mallare L03, slide 65)*

| Nature of loading | $k_m$ (bending) | $k_t$ (torsion) |
|---|---|---|
| **Stationary shafts** | | |
| Gradually applied load | 1.0 | 1.0 |
| Suddenly applied load | 1.5 to 2.0 | 1.5 to 2.0 |
| **Rotating shafts** | | |
| Gradually applied or steady load | 1.5 | 1.0 |
| Suddenly applied load, minor shocks | 1.5 to 2.0 | 1.5 to 2.0 |
| Suddenly applied load, heavy shocks | 2.0 to 3.0 | 1.5 to 3.0 |

*(Mallare L03, slides 65 and 67)*

**A rotating shaft has $k_m = 1.5$ even when the load is perfectly steady**, because rotation alone makes the bending stress cyclic. The torque under a steady load does not reverse, so $k_t$ stays at 1.0.

> [!tip] Quick fact
> A rotating shaft has $k_m = 1.5$ even under a perfectly steady load; the steady torque does not reverse, so $k_t = 1.0$.
> Apply $k_m$ to $M$ and $k_t$ to $T$ before squaring.

### 6.3 Stress concentration

The sizing formulas assume a smooth, uniform cylinder. Real shafts have **shoulders** for bearings, **grooves** for retaining rings, **keyways** for gears and **cross-drilled holes** for pins. *(Mallare L03, slide 66)*

> [!info] Stress concentration factor
> The **theoretical stress concentration factor** is the ratio of the peak local stress at a change of section to the nominal stress computed from the simple formula.
>
> Formulas: $\sigma_{max} = K_t\,\sigma_{nom}$ for normal stress; $\tau_{max} = K_{ts}\,\tau_{nom}$ for shear stress.
>
> *(Mallare L03, slide 66)*

![[14.3-32-stress-flow-at-shoulder.png|400]]
*Stress flow lines crowd together at a change of section: stress concentration. Slide 66.*

![[14.3-33-stress-plot-at-shoulder.png|400]]
*Stress plot of a stepped bar in tension: highest at the fillet. Slide 66.*

- A **sharp shoulder fillet** at a bearing seat can have $K_t$ above 2.0.
- A **square (profile) keyway** has a severe torsional stress concentration at its bottom corners.
- **Mitigation:** use the largest fillet radius the mating part allows, and prefer a **sled-runner keyway** to a profile keyway.

Note that this $K_t$ (a geometric factor on stress) is a different quantity from the ASME $k_t$ (a service factor on torque).

> [!tip] Quick fact
> $k_t$ (ASME torsion factor) is not $K_t$ (stress concentration factor). Use the largest fillet radius the mating part allows.

## 7. Torsional rigidity

A shaft that is strong enough may still twist too much. Excess twist causes chatter in machine tools and backlash and timing errors in drives. *(Mallare L03, slide 88)*

$$\theta = \frac{TL}{JG}\ \text{radians}, \qquad \theta^\circ = \theta \times \frac{180}{\pi}$$

![[14.3-39-angle-of-twist-on-shaft-length.png|520]]
*Angle of twist: with one end fixed, the torque $T$ turns the line A-B drawn along the surface of a length $L$ to A-B', and the free end rotates through $\theta = TL/(JG)$, in radians. Drawn from the formula on slide 88.*

$G \approx 80\ \text{GPa}$ for steel ($11.5 \times 10^6$ psi).

| Service | Limit on twist |
|---|---|
| **General transmission shafts** | 1° in a length of 20 diameters |
| **Machine tool spindles** | 0.3° per metre |

*(Mallare L03, slide 88)*

Solving the twist formula for a solid shaft:

$$D = \sqrt[4]{\frac{32\,T\,L}{\pi\,G\,\theta}}$$

**Rigidity varies with $D^4$, strength with $D^3$.** When a twist limit is given, the shaft is sized for rigidity and the stress is then checked; it is usually far below the allowable value, as in Worked Example 15.

> [!tip] Quick fact
> Twist limits: 1° in a length of 20 diameters for transmission shafts; 0.3° per metre for machine tool spindles.
> Rigidity varies with $D^4$ (fourth root), strength with $D^3$ (cube root). Twist goes into the formula in radians.

## 8. Design procedure

1. **Resolve the loads** of each mounted element into the vertical and horizontal planes.
2. **Equilibrium:** solve the bearing reactions in each plane and find $M_v$ and $M_h$ at each load point and bearing.
3. **Resultant moment** $M = \sqrt{M_v^2 + M_h^2}$ at each station; take the largest. Find the torque from the power and speed.
4. **Sizing:** select $k_m$ and $k_t$; compute $T_e$ (with $S_s$) and, if a tensile stress is given, $M_e$ (with $S_t$); solve for $D$ and take the larger.
5. **Checks:** verify the angle of twist, then round $D$ up to a standard size.

![[14.3-40-shaft-design-procedure-flow-chart.png|380]]
*The design procedure of slide 95 as a flow chart; step 4 (red) is where the shaft is sized.*

*(Mallare L03, slide 95)*

> [!tip] Quick fact
> Size for the maximum torque when the problem states that it exceeds the mean. The last steps are the twist check and rounding up to a standard size.

## 9. Worked examples: pure torsion

> [!example] Worked Example 1. Solid shaft in pure torsion (Example 14.1)
> A line shaft rotating at 200 rpm transmits 20 kW. The allowable shear stress is 42 MPa. Find the diameter, neglecting bending. *(Mallare L03, slides 16 to 18)*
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
> **Basis.** The power and speed give the mean torque. The shaft must be sized for the largest torque it sees.
>
> **Mean torque**
>
> $T_{mean} = \dfrac{60P}{2\pi N} = \dfrac{60(1 \times 10^6)}{2\pi(240)} = 39\,788.7\ \text{N·m}$
>
> **Maximum torque**
>
> $T_{max} = 1.2\,T_{mean} = 1.2(39\,788.7) = 47\,746.5\ \text{N·m} = 47.75 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16\,T_{max}}{\pi S_s}} = \sqrt[3]{\dfrac{16(47.75 \times 10^6)}{\pi(60)}} = 159.4\ \text{mm}$
>
> > [!success] Answer
> > $D = 159.4\ \text{mm}$; use **160 mm**.

> [!example] Worked Example 3. Solid and hollow shaft for the same duty (Example 14.3)
> A shaft transmits 20 kW at 200 rpm. The ultimate shear strength of the steel is 360 MPa and the factor of safety is 8. Find (a) the diameter of a solid shaft, (b) the outside and inside diameters of a hollow shaft with $k = D_i/D_o = 0.5$. *(Mallare L03, slides 24 to 27)*
>
> **Allowable stress**
>
> $S_s = \dfrac{S_{su}}{FS} = \dfrac{360}{8} = 45\ \text{MPa}$
>
> **Torque**
>
> $T = \dfrac{60(20 \times 10^3)}{2\pi(200)} = 954.93\ \text{N·m} = 954\,930\ \text{N·mm}$
>
> **(a) Solid shaft**
>
> $D = \sqrt[3]{\dfrac{16T}{\pi S_s}} = \sqrt[3]{\dfrac{16(954\,930)}{\pi(45)}} = 47.6\ \text{mm}$
>
> **(b) Hollow shaft**
>
> $D_o = \sqrt[3]{\dfrac{16T}{\pi S_s(1 - k^4)}}$
>
> $D_o = \sqrt[3]{\dfrac{16(954\,930)}{\pi(45)(1 - 0.5^4)}} = \sqrt[3]{\dfrac{15\,278\,880}{132.54}} = 48.67\ \text{mm}$
>
> Rounding $D_o$ up to 50 mm: $D_i = 0.5\,D_o = 0.5(50) = 25\ \text{mm}$
>
> > [!success] Answer
> > Solid: $D = 47.6\ \text{mm}$, use **48 mm**. Hollow: $D_o = 48.67\ \text{mm}$, use **50 mm** outside and **25 mm** inside.

The hollow shaft needs an outside diameter only 2 mm larger. Its cross-section is $(50^2 - 25^2)/48^2 = 81\ \%$ of the 48 mm solid shaft's, a saving of about 19 % in mass.[^hollow-saving]

## 10. Worked examples: bending, and bending with torsion

![[14.3-15-wagon-axle-example-14.4.png|420]]
*Railway wagon axle for Worked Example 4: 50 kN at each wheel, 100 mm outside the bearings, which are 1.4 m apart. Slide 34.*

> [!example] Worked Example 4. Railway wagon axle in pure bending (Example 14.4)
> A pair of railway wheels carries 50 kN on each axle box, 100 mm outside the wheel base. The gauge is 1.4 m. The allowable bending stress is 100 MPa. Find the axle diameter between the wheels. *(Mallare L03, slides 34 to 36)*
>
> **Basis.** The loading is symmetrical: equal loads at equal overhangs, equal reactions at the wheels. Between the wheels the shear force is zero and the bending moment is constant. The gauge does not enter the calculation.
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
> $D = \sqrt[3]{\dfrac{32(5 \times 10^6)}{\pi(100)}} = 79.86\ \text{mm}$
>
> > [!success] Answer
> > $D = 79.86\ \text{mm}$; use **80 mm**.

> [!example] Worked Example 5. Both theories with a factor of safety (Example 14.5)
> A solid shaft carries a bending moment of 3000 N·m and a torque of 10 000 N·m. It is SAE 1045 steel with ultimate tensile strength 700 MPa and ultimate shear strength 500 MPa. The factor of safety is 6. Find the diameter. *(Mallare L03, slides 38 to 41)*
>
> **Allowable stresses**
>
> $S_t = \dfrac{700}{6} = 116.7\ \text{MPa}$
>
> $S_s = \dfrac{500}{6} = 83.3\ \text{MPa}$
>
> **Equivalent twisting moment** (maximum shear stress theory)
>
> $T_e = \sqrt{M^2 + T^2} = \sqrt{3000^2 + 10\,000^2} = 10\,440.3\ \text{N·m} = 10.44 \times 10^6\ \text{N·mm}$
>
> $D = \sqrt[3]{\dfrac{16\,T_e}{\pi S_s}} = \sqrt[3]{\dfrac{16(10.44 \times 10^6)}{\pi(83.3)}} = 86.1\ \text{mm}$
>
> **Equivalent bending moment** (maximum normal stress theory)
>
> $M_e = \tfrac{1}{2}(M + T_e) = \tfrac{1}{2}(3000 + 10\,440.3) = 6720.15\ \text{N·m} = 6.72 \times 10^6\ \text{N·mm}$
>
> $D = \sqrt[3]{\dfrac{32\,M_e}{\pi S_t}} = \sqrt[3]{\dfrac{32(6.72 \times 10^6)}{\pi(116.7)}} = 83.7\ \text{mm}$
>
> > [!success] Answer
> > The larger value governs: $D = 86.1\ \text{mm}$ (shear theory); use **90 mm**.

![[14.3-21-gear-at-midspan-example-14.6.png|420]]
*Gear of 150 mm diameter at midspan between bearings 200 mm apart, for Worked Example 6. Slide 44.*

> [!example] Worked Example 6. Gear at midspan, loads in two planes (Example 14.6)
> A shaft on bearings 200 mm apart carries a spur gear at midspan. The gear delivers 7.5 kW at 300 rpm. The tooth contact applies a horizontal tangential force of 3183 N and a vertical separating force of 1158 N. The allowable shear stress is 45 MPa. Find the diameter. *(Mallare L03, slides 44 to 47)*
>
> **Torque**
>
> $T = \dfrac{60(7500)}{2\pi(300)} = 238.73\ \text{N·m} = 238\,730\ \text{N·mm}$
>
> **Bending moments at midspan** (central load, $M = FL/4$)
>
> $M_h = \dfrac{F_t L}{4} = \dfrac{(3183)(200)}{4} = 159\,150\ \text{N·mm}$
>
> $M_v = \dfrac{F_r L}{4} = \dfrac{(1158)(200)}{4} = 57\,900\ \text{N·mm}$
>
> **Resultant bending moment**
>
> $M = \sqrt{M_h^2 + M_v^2} = \sqrt{159\,150^2 + 57\,900^2} = 169\,355\ \text{N·mm}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{M^2 + T^2} = \sqrt{169\,355^2 + 238\,730^2} = 292\,700\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(292\,700)}{\pi(45)}} = 32.1\ \text{mm}$
>
> > [!success] Answer
> > $D = 32.1\ \text{mm}$; use **35 mm**.

![[14.3-22-overhung-pulley-example-14.8.png|480]]
*Pulley of 1.5 m diameter overhung 400 mm from the bearing, belt tensions T1 and T2, for Worked Example 7. Slide 48.*

The given forces are consistent with a 150 mm pitch diameter gear with a 20° pressure angle: $F_t = 2T/D = 2(238\,730)/150 = 3183\ \text{N}$ and $F_r = F_t \tan 20^\circ = 1158\ \text{N}$. When a problem gives the gear diameter instead of the forces, this is how they are found.

> [!example] Worked Example 7. Overhung belt pulley (Example 14.8)
> A line shaft carries a pulley overhung 400 mm from the bearing. The belt tensions are 5.4 kN and 1.8 kN, both acting vertically downward. The pulley diameter is 1.5 m. The allowable shear stress is 42 MPa. Find the diameter. *(Mallare L03, slides 48 to 50)*
>
> **Basis.** The shaft is loaded by the sum of the tensions and twisted by their difference.
>
> **Bending moment at the bearing**
>
> $F_v = T_1 + T_2 = 5400 + 1800 = 7200\ \text{N}$
>
> $M = F_v \times \text{overhang} = (7200\ \text{N})(400\ \text{mm}) = 2.88 \times 10^6\ \text{N·mm}$
>
> **Torque**
>
> $T = (T_1 - T_2)R = (5400 - 1800)(0.75\ \text{m}) = 2700\ \text{N·m} = 2.70 \times 10^6\ \text{N·mm}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.88 \times 10^6)^2 + (2.70 \times 10^6)^2} = 3.948 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(3.948 \times 10^6)}{\pi(42)}} = 78.2\ \text{mm}$
>
> > [!success] Answer
> > $D = 78.2\ \text{mm}$; use **80 mm**.

![[14.3-23-gear-and-pulley-example-14.10.png|480]]
*Gear C and pulley D between bearings A and B, with the torque diagram, for Worked Example 8. Slide 51.*

> [!example] Worked Example 8. Gear and pulley, loads in two planes (Example 14.10)
> A shaft is supported on bearings A and B, 800 mm apart. At 200 mm from A a gear applies a downward vertical force of 2333 N and a horizontal force of 849 N, and delivers a torque of 700 N·m. At 550 mm from A (250 mm from B) a pulley applies a horizontal belt pull of 4000 N and has a weight of 2000 N. The allowable shear stress is 40 MPa. Find the maximum resultant bending moment and the diameter. *(Mallare L03, slides 51 to 56)*
>
> **Vertical plane** (2333 N at 200 mm, 2000 N at 550 mm)
>
> $\Sigma M_A = 0$: $R_{By}(800) = 2333(200) + 2000(550)$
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
> $\Sigma M_A = 0$: $R_{Bz}(800) = 849(200) + 4000(550)$
>
> $R_{Bz} = 2962\ \text{N}$
>
> $R_{Az} = 849 + 4000 - 2962 = 1887\ \text{N}$
>
> $M_{h,\text{gear}} = R_{Az}(0.2) = 1887(0.2) = 377.4\ \text{N·m}$
>
> $M_{h,\text{pulley}} = R_{Bz}(0.25) = 2962(0.25) = 740.5\ \text{N·m}$
>
> **Resultant bending moments**
>
> $M_{\text{gear}} = \sqrt{475^2 + 377.4^2} = 606.6\ \text{N·m}$
>
> $M_{\text{pulley}} = \sqrt{489.5^2 + 740.5^2} = 887.7\ \text{N·m} = M_{max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{M_{max}^2 + T^2} = \sqrt{887.7^2 + 700^2} = 1130.5\ \text{N·m} = 1.1305 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(1.1305 \times 10^6)}{\pi(40)}} = 52.4\ \text{mm}$
>
> > [!success] Answer
> > $M_{max} = 887.7\ \text{N·m}$ at the pulley; $D = 52.4\ \text{mm}$; use **55 mm**.

![[14.3-24-vertical-loads-bmd-example-14.10.png|420]]
*Example 14.10: vertical load diagram and vertical bending moment diagram. Slide 53.*

![[14.3-25-horizontal-loads-bmd-example-14.10.png|420]]
*Example 14.10: horizontal load diagram and horizontal bending moment diagram. Slide 54.*

![[14.3-01-bending-moment-diagrams-example-14.10.png|520]]
*Bending moment diagrams for Example 14.10, from the values computed above. The resultant is exact at the two load points; between them it lies slightly below the straight line drawn, so the maximum is at the pulley.*

![[14.3-27-two-gears-example-14.11.png|480]]
*Gear C and pinion D with forces in perpendicular planes, for Worked Example 9. Slide 57.*

> [!example] Worked Example 9. Two gears in perpendicular planes (Example 14.11)
> A solid shaft transmitting 15 kW at 200 rpm is supported on bearings 750 mm apart. At 150 mm from the left bearing, Gear 1 (500 mm diameter) receives power, with a vertical downward tooth force of 2865 N. At 650 mm from the left bearing (100 mm from the right), Gear 2 (150 mm diameter) delivers power, with a horizontal tooth force of 9550 N. The allowable shear stress is 54 MPa. Find the diameter. *(Mallare L03, slides 57 to 62)*
>
> **Torque**
>
> $T = \dfrac{60(15\,000)}{2\pi(200)} = 716.2\ \text{N·m}$
>
> **Vertical plane** (2865 N at 0.15 m)
>
> $R_{Bv}(0.75) = 2865(0.15)$, so $R_{Bv} = 573\ \text{N}$
>
> $R_{Av} = 2865 - 573 = 2292\ \text{N}$
>
> $M_{v1} = 2292(0.15) = 343.8\ \text{N·m}$ at Gear 1
>
> $M_{v2} = 573(0.10) = 57.3\ \text{N·m}$ at Gear 2
>
> **Horizontal plane** (9550 N at 0.65 m)
>
> $R_{Bh}(0.75) = 9550(0.65)$, so $R_{Bh} = 8277\ \text{N}$
>
> $R_{Ah} = 9550 - 8277 = 1273\ \text{N}$
>
> $M_{h1} = 1273(0.15) = 191\ \text{N·m}$ at Gear 1
>
> $M_{h2} = 8277(0.10) = 827.7\ \text{N·m}$ at Gear 2
>
> **Resultant bending moments**
>
> $M_1 = \sqrt{343.8^2 + 191^2} = 393.3\ \text{N·m}$
>
> $M_2 = \sqrt{57.3^2 + 827.7^2} = 829.7\ \text{N·m} = M_{max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{829.7^2 + 716.2^2} = 1096\ \text{N·m} = 1.096 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(1.096 \times 10^6)}{\pi(54)}} = 46.9\ \text{mm}$
>
> > [!success] Answer
> > $D = 46.9\ \text{mm}$; use **50 mm**.

![[14.3-28-vertical-bmd-example-14.11.png|400]]
*Example 14.11: torque diagram, vertical load diagram and vertical bending moment diagram. Slide 60.*

![[14.3-29-horizontal-bmd-example-14.11.png|400]]
*Example 14.11: horizontal load diagram and horizontal bending moment diagram. Slide 61.*

![[14.3-30-resultant-bmd-example-14.11.png|400]]
*Example 14.11: resultant bending moment diagram, largest at D. Slide 62.*

The tooth forces follow from the torque and the gear radii: $F_1 = T/R_1 = 716.2/0.25 = 2865\ \text{N}$ and $F_2 = T/R_2 = 716.2/0.075 = 9550\ \text{N}$. The smaller gear carries the larger force for the same torque.

## 11. Worked examples: ASME factors

> [!example] Worked Example 10. Rotating shaft, gradually applied load (Example 14.12)
> A mild steel shaft transmits 20 kW at 200 rpm ($T = 955\ \text{N·m}$). It carries a central load of 900 N between bearings 2.5 m apart. Allowable stresses: 42 MPa in shear, 56 MPa in tension. The loads are gradually applied: $k_m = 1.5$, $k_t = 1.0$. Find the diameter. *(Mallare L03, slides 67 to 70)*
>
> **Bending moment at the centre**
>
> $M = \dfrac{FL}{4} = \dfrac{(900\ \text{N})(2.5\ \text{m})}{4} = 562.5\ \text{N·m}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(k_m M)^2 + (k_t T)^2}$
>
> $T_e = \sqrt{(1.5 \times 562.5)^2 + (1.0 \times 955)^2} = \sqrt{843.75^2 + 955^2} = 1274.4\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(1.2744 \times 10^6)}{\pi(42)}} = 53.7\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(k_m M + T_e) = \tfrac{1}{2}(843.75 + 1274.4) = 1059.1\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(1.0591 \times 10^6)}{\pi(56)}} = 57.8\ \text{mm}$
>
> > [!success] Answer
> > The normal stress theory governs: $D = 57.8\ \text{mm}$; use **60 mm**.

![[14.3-34-overhung-pulley-example-14.13.png|480]]
*Overhung pulley for Worked Example 11 (Fig. 14.9): pulley 300 mm from the bearing, belt tensions and pulley weight. Slide 71.*

> [!example] Worked Example 11. Overhung pulley with shock factors (Example 14.13)
> A lathe headstock drive shaft has a 200 mm pulley overhung 300 mm from the bearing. It transmits 1 kW at 120 rpm ($T = 79.6\ \text{N·m}$). The pulley weighs 200 N and the total downward belt pull is 296 N, a total downward force of 496 N. $k_m = 1.5$, $k_t = 2.0$. The allowable shear stress is 35 MPa. Find the diameter. *(Mallare L03, slides 71 to 74)*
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
> $D = \sqrt[3]{\dfrac{16(274\,200)}{\pi(35)}} = 34.2\ \text{mm}$
>
> > [!success] Answer
> > $D = 34.2\ \text{mm}$; use **35 mm**.

![[14.3-35-pulley-and-gear-example-14.14.png|440]]
*Pulley A and gear B overhung at opposite ends, bearings C and D, for Worked Example 12 (Fig. 14.10). Slide 75.*

![[14.3-36-loads-example-14.14.png|320]]
*Example 14.14: the loads at A and B and the bearing reactions. Slide 77.*

> [!example] Worked Example 12. Pulley and gear overhung at opposite ends (Example 14.14)
> A shaft transmitting 20 kW at 150 rpm ($T = 1273\ \text{N·m}$) runs in bearings C and D, 1000 mm apart. Pulley A is overhung 250 mm to the left of C with a net downward force of 7453 N. Gear B is overhung 350 mm to the right of D with a net upward force of 2495 N. $k_m = 2.0$, $k_t = 1.5$. The allowable shear stress is 63 MPa. Find the diameter. *(Mallare L03, slides 75 to 78)*
>
> **Basis.** With both loads outside the bearings, the bending moment is largest at one of the two bearings.
>
> **Bending moments at the bearings**
>
> $M_C = F_A(0.25\ \text{m}) = 7453(0.25) = 1863.25\ \text{N·m}$
>
> $M_D = F_B(0.35\ \text{m}) = 2495(0.35) = 873.25\ \text{N·m}$
>
> $M_{max} = 1863.25\ \text{N·m}$ at C
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.0 \times 1863.25)^2 + (1.5 \times 1273)^2} = \sqrt{3726.5^2 + 1909.5^2} = 4187\ \text{N·m} = 4.187 \times 10^6\ \text{N·mm}$
>
> **Diameter**
>
> $D = \sqrt[3]{\dfrac{16(4.187 \times 10^6)}{\pi(63)}} = 69.7\ \text{mm}$
>
> > [!success] Answer
> > $D = 69.7\ \text{mm}$; use **70 mm**.

![[14.3-37-loads-example-14.15.png|345]]
*Example 14.15: loads of 6250 N and 16250 N on a 2400 mm span, for Worked Example 13. Slide 81.*

> [!example] Worked Example 13. Two gears on a long shaft, both theories (Example 14.15)
> A nickel steel shaft spans 2400 mm between bearings A and B. Gear C, 250 mm from A, applies a net downward force of 6250 N. Gear D, 400 mm from B (2.0 m from A), applies a net downward force of 16 250 N. The shaft transmits 20 kW at 120 rpm ($T = 1591.5\ \text{N·m}$). $k_m = 1.5$, $k_t = 1.2$. Allowable stresses: 56 MPa in shear, 100 MPa in tension. Find the diameter. *(Mallare L03, slides 79 to 83)*
>
> **Reactions**
>
> $\Sigma M_A = 0$: $R_B(2.4) = 6250(0.25) + 16\,250(2.0)$
>
> $R_B = 14\,192.7\ \text{N}$
>
> $R_A = 6250 + 16\,250 - 14\,192.7 = 8307.3\ \text{N}$
>
> **Bending moments**
>
> $M_C = R_A(0.25) = 8307.3(0.25) = 2076.8\ \text{N·m}$
>
> $M_D = R_B(0.4) = 14\,192.7(0.4) = 5677.1\ \text{N·m} = M_{max}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(1.5 \times 5677.1)^2 + (1.2 \times 1591.5)^2} = \sqrt{8515.65^2 + 1909.8^2} = 8727.2\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(8.7272 \times 10^6)}{\pi(56)}} = 92.6\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(k_m M_{max} + T_e) = \tfrac{1}{2}(8515.65 + 8727.2) = 8621.4\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(8.6214 \times 10^6)}{\pi(100)}} = 95.8\ \text{mm}$
>
> > [!success] Answer
> > The normal stress theory governs: $D = 95.8\ \text{mm}$; use **100 mm**.

![[14.3-38-hoisting-winch-fbd-example-14.16.png|480]]
*Free body diagram of the winch shaft for Worked Example 14: gear force at G, drum torque, bearings B1 and B2, load at D. Slide 84.*

> [!example] Worked Example 14. Hoisting winch drive (Example 14.16)
> A hoist lifts 8 kN at 50 m/min on a 0.5 m diameter drum keyed to a shaft. It is driven by a motor through a 12:1 reducer with an overall efficiency of 80 %. A 450 mm drive gear overhangs the nearest bearing by 150 mm and delivers the drive torque. Allowable stresses: 115 MPa in tension, 50 MPa in shear. $k_m = 2.0$, $k_t = 1.5$. Find (1) the motor power, (2) the drum torque, (3) the shaft diameter. *(Mallare L03, slides 84 to 87)*
>
> **Drum speed**
>
> $\omega = \dfrac{v}{R_{drum}} = \dfrac{(50/60)\ \text{m/s}}{0.25\ \text{m}} = 3.333\ \text{rad/s}$
>
> $N_{drum} = \dfrac{3.333 \times 60}{2\pi} = 31.83\ \text{rpm}$; $N_{motor} = 12(31.83) = 382\ \text{rpm}$
>
> **(1) Power**
>
> $P_{out} = F v = (8000\ \text{N})(50/60\ \text{m/s}) = 6667\ \text{W} = 6.67\ \text{kW}$
>
> $P_{motor} = \dfrac{P_{out}}{\eta} = \dfrac{6.67}{0.80} = 8.33\ \text{kW}$
>
> **(2) Drum torque**
>
> $T = F R_{drum} = (8000\ \text{N})(0.25\ \text{m}) = 2000\ \text{N·m}$
>
> **Gear tooth force and bending moment**
>
> $F_t = \dfrac{T}{R_{gear}} = \dfrac{2000\ \text{N·m}}{0.225\ \text{m}} = 8889\ \text{N}$
>
> $M = F_t \times \text{overhang} = 8889(0.15\ \text{m}) = 1333.3\ \text{N·m}$
>
> **Equivalent twisting moment**
>
> $T_e = \sqrt{(2.0 \times 1333.3)^2 + (1.5 \times 2000)^2} = \sqrt{2666.7^2 + 3000^2} = 4013.9\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{16(4.0139 \times 10^6)}{\pi(50)}} = 74.2\ \text{mm}$
>
> **Equivalent bending moment**
>
> $M_e = \tfrac{1}{2}(2666.7 + 4013.9) = 3340.3\ \text{N·m}$
>
> $D = \sqrt[3]{\dfrac{32(3.3403 \times 10^6)}{\pi(115)}} = 66.6\ \text{mm}$
>
> > [!success] Answer
> > (1) $P_{motor} = 8.33\ \text{kW}$. (2) $T = 2000\ \text{N·m}$. (3) The shear theory governs: $D = 74.2\ \text{mm}$; use **75 mm**.

## 12. Worked examples: rigidity and the hollow shaft

> [!example] Worked Example 15. Spindle sized for rigidity (Example 14.21)
> A steel machine tool spindle transmits 4 kW at 800 rpm. The twist must not exceed 0.25° per metre. $G = 84\ \text{GPa}$. Find (1) the diameter for rigidity, (2) the shear stress induced. *(Mallare L03, slides 89 to 91)*
>
> **Torque**
>
> $T = \dfrac{60(4000)}{2\pi(800)} = 47.75\ \text{N·m} = 47\,746.5\ \text{N·mm}$
>
> **Allowable twist in radians**, over $L = 1000\ \text{mm}$
>
> $\theta = 0.25^\circ \times \dfrac{\pi}{180^\circ} = 0.004\,363\,3\ \text{rad}$
>
> **(1) Diameter**, from $\theta = TL/(JG)$ with $J = \pi D^4/32$
>
> $D^4 = \dfrac{32\,T\,L}{\pi\,G\,\theta}$
>
> $D^4 = \dfrac{32(47\,746.5)(1000)}{\pi(84 \times 10^3)(0.004\,363\,3)} = \dfrac{1.527\,89 \times 10^9}{1151.45} = 1\,326\,920\ \text{mm}^4$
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

The stress is a small fraction of any allowable value for steel. **The twist limit, not strength, fixed this diameter.**

> [!example] Worked Example 16. Hollow against solid, same outside diameter (Example 14.22)
> Compare the weight, strength and stiffness of a hollow shaft with those of a solid shaft of the same outside diameter, material and length. The inside diameter of the hollow shaft is half its outside diameter. *(Mallare L03, slides 92 to 94)*
>
> **Weight** (same density and length, so weight follows area)
>
> $A_s = \dfrac{\pi}{4}D^2$; $A_h = \dfrac{\pi}{4}(D^2 - d^2) = \dfrac{\pi}{4}D^2(1 - k^2)$
>
> $\dfrac{W_h}{W_s} = 1 - k^2 = 1 - 0.5^2 = 0.75$
>
> **Strength** (torque carried at the same allowable shear stress)
>
> $T_s = \dfrac{\pi}{16}\tau D^3$; $T_h = \dfrac{\pi}{16}\tau D^3(1 - k^4)$
>
> $\dfrac{T_h}{T_s} = 1 - k^4 = 1 - 0.5^4 = 0.9375$
>
> **Stiffness** (torsional stiffness $GJ/L$, so it follows $J$)
>
> $J_s = \dfrac{\pi}{32}D^4$; $J_h = \dfrac{\pi}{32}D^4(1 - k^4)$
>
> $\dfrac{J_h}{J_s} = 1 - k^4 = 0.9375$
>
> > [!success] Answer
> > The hollow shaft has **75 %** of the weight and **93.75 %** of both the strength and the stiffness of the solid shaft.

## 13. Self-checks

> [!question]- 1. A shaft transmits 30 kW at 500 rpm in pure torsion with an allowable shear stress of 40 MPa. Find the diameter.
> > [!success]- Answer
> > $T = 60(30\,000)/(2\pi \times 500) = 573.0\ \text{N·m} = 572\,960\ \text{N·mm}$. $D = \sqrt[3]{16(572\,960)/(\pi \times 40)} = 41.8\ \text{mm}$; use 42 mm.

> [!question]- 2. A problem gives $M$, $T$ and only an allowable shear stress. Which equivalent moment is used, and with which constant?
> > [!success]- Answer
> > The equivalent twisting moment $T_e = \sqrt{M^2 + T^2}$, with $D = \sqrt[3]{16T_e/(\pi S_s)}$. The constant 32 belongs to $M_e$ and the tensile stress.

> [!question]- 3. A rotating shaft carries a perfectly steady belt pull. Why is $k_m = 1.5$ and not 1.0?
> > [!success]- Answer
> > Rotation under a load of fixed direction makes the bending stress in every fibre completely reversed, once per revolution. The load is steady but the stress is cyclic, so a fatigue allowance is needed even with no shock. The torque does not reverse, so $k_t = 1.0$.

> [!question]- 4. In a two-plane problem the vertical moment is largest at station 1 and the horizontal moment is largest at station 2. A student combines those two maxima. What is wrong?
> > [!success]- Answer
> > The resultant must be formed at one station from the two moments acting there. Combining maxima from different stations gives a moment that exists nowhere on the shaft and oversizes it. Compute $M = \sqrt{M_v^2 + M_h^2}$ at each station and take the largest.

> [!question]- 5. A belt pulley has tensions of 3000 N and 1000 N on a 400 mm diameter pulley. What force bends the shaft and what torque twists it?
> > [!success]- Answer
> > Bending force: the sum, 4000 N (when both tensions act in the same direction). Torque: the difference times the radius, $(3000 - 1000)(0.2) = 400\ \text{N·m}$.

> [!question]- 6. A hollow shaft has $k = 0.6$. For the same outside diameter as a solid shaft, what fractions of the weight and of the torsional strength does it have?
> > [!success]- Answer
> > Weight: $1 - 0.6^2 = 0.64$. Strength: $1 - 0.6^4 = 0.870$. It keeps 87 % of the strength with 64 % of the weight.

> [!question]- 7. A general transmission shaft is 50 mm in diameter. Over what length may it twist 1°, and what torque produces that twist if $G = 80\ \text{GPa}$?
> > [!success]- Answer
> > Length: 20 diameters, 1000 mm. $J = \pi(50)^4/32 = 613\,592\ \text{mm}^4$. $T = \theta JG/L = (0.017\,453)(613\,592)(80\,000)/1000 = 856\,700\ \text{N·mm} = 857\ \text{N·m}$.

> [!question]- 8. Rank the three empirical formulas by the power they allow for the same shaft and speed.
> > [!success]- Answer
> > Short shafts and countershafts ($D^3N/38$) allow the most, line shafts carrying pulleys ($D^3N/53.5$) less, main power-transmitting shafts ($D^3N/80$) the least.

## Appendix A. Formula sheet

**Power and torque**

| Quantity | Formula |
|---|---|
| Power | $P = 2\pi NT/60$ (W, N·m, rpm) |
| SI shortcut | $P_{\text{kW}} = NT/9550$ |
| English | $P_{\text{hp}} = TN/63\,025$ (lb·in, rpm) |
| Belt pulley | bending force $T_1 + T_2$; torque $(T_1 - T_2)R$ |
| Gear | $F_t = T/R$; $F_r = F_t \tan\phi$ |
| Empirical, hp, in, rpm | main $D^3N/80$; line $D^3N/53.5$; short $D^3N/38$ |

**Stress and sizing, solid shaft** (for hollow, replace $D^3$ by $D_o^3(1 - k^4)$)

| Loading | Stress | Diameter |
|---|---|---|
| Torsion | $S_s = 16T/(\pi D^3)$ | $D = \sqrt[3]{16T/(\pi S_s)}$ |
| Bending | $S_t = 32M/(\pi D^3)$ | $D = \sqrt[3]{32M/(\pi S_t)}$ |
| Combined, shear theory | $S_s = 16T_e/(\pi D^3)$ | $T_e = \sqrt{(k_mM)^2 + (k_tT)^2}$ |
| Combined, normal stress theory | $S_t = 32M_e/(\pi D^3)$ | $M_e = \tfrac{1}{2}(k_mM + T_e)$ |
| Transverse shear | $S_s = 4V/(3A)$ | |

**Bending moments**

| Case | $M_{max}$ |
|---|---|
| Central load | $FL/4$ |
| Off-centre load | $Fab/L$ |
| Overhung load | $Fa$ |
| Two planes | $M = \sqrt{M_v^2 + M_h^2}$ at each station |

**Rigidity and hollow shafts**

| Quantity | Formula |
|---|---|
| Angle of twist | $\theta = TL/(JG)$ rad |
| Diameter for a twist limit | $D = \sqrt[4]{32TL/(\pi G\theta)}$ |
| Hollow to solid, same $D_o$ | weight $1 - k^2$; strength and stiffness $1 - k^4$ |
| Stress concentration | $\sigma_{max} = K_t\sigma_{nom}$; $\tau_{max} = K_{ts}\tau_{nom}$ |

## Appendix B. Board traps

1. **Convert torque to N·mm** before dividing by a stress in MPa. N·m with MPa gives a diameter 10 times too small.
2. **Power in watts** in $T = 60P/(2\pi N)$; 20 kW is 20 000.
3. **16 with torque and shear stress; 32 with bending moment and tensile stress.**
4. **$M_e$ is half of $(M + T_e)$.** The half is the term most often dropped.
5. **Apply $k_m$ to $M$ and $k_t$ to $T$ before squaring**, not to $T_e$ afterwards.
6. **Size for the maximum torque** when the problem states that it exceeds the mean.
7. **Belt pulley: sum of tensions bends, difference twists.**
8. **Combine $M_v$ and $M_h$ at the same station.**
9. **Overhung load: maximum moment at the bearing.** Central load: at the centre, $FL/4$, not $FL/2$.
10. **With two allowable stresses given, compute both diameters and take the larger.**
11. **Twist limits need radians** in the formula; 1° is 0.017 45 rad.
12. **Rigidity uses a fourth root, strength a cube root.**
13. **Empirical formulas are in hp, inches and rpm.**
14. **Hollow shaft comparisons depend on what is held equal.** Same outside diameter: weight $1 - k^2$, strength $1 - k^4$. Same strength: the hollow shaft is slightly larger outside.
15. **$k_t$ (ASME torsion factor) is not $K_t$ (stress concentration factor).**
16. **Round up, never down, to the standard size.**

## Appendix C. Source index

**Mallare, Lesson 03 Shaft Loading and Combined Stress Design (with solution)**

| Slide | Content | Section |
|---|---|---|
| 1 to 2 | Title; Module 1 divider | not used (title) |
| 3 | Definition of a shaft | 1 |
| 4 to 5 | Transmission and machine shafts | 1 |
| 6 to 7 | Shafts in real systems | 1 |
| 8 | Mounted elements as known loads | 1 |
| 9 | Manufacturing and materials | 1.1 |
| 10 | Standard commercial sizes | 1.2 |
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
| 88 | Torsional rigidity and limits | 7 |
| 89 to 91 | Example 14.21 | Worked Example 15 |
| 92 to 94 | Example 14.22 | Worked Example 16, 3.2 |
| 95 | Design flowchart | 8 |
| 96 | End slide | not used (title) |

[^camshaft]: Slide 7 heads this item "Internal Combustion Engine Crankshafts" but describes a shaft that "converts rotational motion into precise linear actuation to open and close engine cylinder valves", is "strictly internal" and is driven by the timing belt. That is the camshaft. The crankshaft converts the reciprocating motion of the pistons into rotation and does deliver power out of the engine. *(Mallare L03, slide 7)*

[^standard-sizes]: The deck's own answers do not always follow the increments of slide 10. They are rounded to the nearest 5 or 10 mm (86.1 to 90, 95.8 to 100, 32.1 to 35, 74.2 to 75), where the slide-10 series would allow 88, 96, 33 and 76 mm. In an examination, state the computed diameter first and then the standard size, using the size series the question specifies. *(Mallare L03, slides 10, 41, 47, 83 and 87)*

[^hollow-saving]: Slide 27 states that coring the 25 mm hole sheds "25 % of the total steel mass". The 25 % figure is the saving against a solid shaft of the same 50 mm outside diameter ($1 - k^2 = 0.75$). Against the 48 mm solid shaft that the hollow one replaces in this example, the area ratio is $(50^2 - 25^2)/48^2 = 0.814$, a saving of 18.6 %. *(Mallare L03, slide 27)*
