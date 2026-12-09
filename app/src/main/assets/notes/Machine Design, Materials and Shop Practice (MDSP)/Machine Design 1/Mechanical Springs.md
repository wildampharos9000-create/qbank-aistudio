---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Springs"
subtopic:
  - Functions and types of springs
  - Helical spring terminology
  - Stress and the Wahl factor
  - Deflection, stiffness, and impact energy absorption
  - End types, lengths, and buckling
  - Spring materials, fatigue, and design procedure
  - Springs in series and parallel; concentric springs
  - Extension and torsion springs
  - Leaf springs and nipping
concepts:
  - spring index
  - Wahl stress factor
  - spring rate
  - impact loading and energy absorption
  - active and total coils
  - solid length and free length
  - clash allowance
  - fluctuating loads and fatigue in springs
  - surge frequency
  - full-length and graduated leaves
  - nipping
sources:
  - "Mallare, Lesson 07 Design of Mechanical Springs, slides 1-34"
  - "Agerico U. Llovido, Machine Design Reviewer, Section H: Spring, pp. 31-37"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Variable Stresses and Fatigue]]"
  - "[[Torsion]]"
---
# Mechanical Springs

> [!abstract] Overview
> - **Section 1** covers mechanical spring functions, the six spring families, and four industrial applications.
> - **Section 2** defines helical spring geometry, closely coiled versus open-coiled coils, and spring index selection.
> - **Section 3** builds on [[Torsion]] to derive wire shear stress, direct shear superposition, and the Wahl stress factor.
> - **Section 4** covers axial deflection, spring rate, elastic strain energy, and impact loading from dropped weights or moving masses.
> - **Section 5** covers end finishes, the four operating lengths, clash allowance, and column buckling.
> - **Section 6** covers spring metallurgy, cold-drawn wire size effects, service classes, fluctuating-load fatigue using [[Variable Stresses and Fatigue]], surge frequency, and the seven-step design loop.
> - **Section 7** covers series and parallel spring clusters, concentric nested springs, extension springs, and helical torsion springs.
> - **Section 8** covers semi-elliptic laminated leaf springs: construction, stress and deflection sharing, and pre-stressing by nipping.
> - **Section 9** works all three classroom design problems plus two board-style problems on impact loading and fluctuating-load fatigue.
> - **Section 10** tests the concepts with ten folded self-checks, followed by the Board-Exam Solving Guide (Under 3 Minutes) and Appendices A to C.

**Sources.** Mallare, *Design of Mechanical Springs*, 34 slides, cited as *(Mallare L07, slide n)* (following Khurmi Chapter 23 and Mott Chapter 19); Agerico U. Llovido, PME, *Machine Design Reviewer*, Section H: Spring, pp. 31 to 37, cited as *(Llovido, p. n)*.

**How to read this pack.** For helical compression springs, two equations anchor almost every calculation: the shear stress $\tau = K_W\,8WC/(\pi d^2)$ sets the wire diameter, and the deflection $\delta = 8WC^3n/(Gd)$ sets the number of active coils. Everything in Section 5 follows by counting active and dead coils. Impact energy problems in Section 4.1 equate kinetic or potential energy to $\tfrac{1}{2}k\delta^2$, fluctuating-load problems in Section 6.2 split the load into mean and variable components for Soderberg's criterion, and leaf spring calculations live in Section 8.

**Assumed background.** Torsion of a circular bar ($\tau = 16T/(\pi d^3)$, $\phi = TL/(GJ)$, shear modulus $G$) and the close-coiled helical spring model from [[Torsion]] (Section 11); mean and variable stress components ($\tau_m, \tau_v$), endurance limit, and the Soderberg failure line from [[Variable Stresses and Fatigue]]; simple stresses and strain energy from [[Introduction to Machine Design]].

## 1. Functions and spring families

### 1.1 Functions of mechanical springs

Look inside an internal combustion engine cylinder head or under a heavy truck axle, and you will see coiled steel wire or arched stacks of steel plates wedged between moving parts and fixed frames. Unlike rigid links or shafts that must stay stiff to hold alignment, a spring is shaped to deflect by a large, predictable distance under load and snap back to its original shape once the load is removed. Without it, cam followers would bounce off spinning cams, boiler relief valves would stay shut until the shell burst, and road shock would crack axles and frames. When a spring fails in service, it either yields permanently (taking a "set" so it loses preload), develops a fatigue crack on the inner face of a coil, or snaps sideways in buckling.

> [!info] Spring
> A **spring** is an elastic machine element whose primary function is to distort under an applied load, store elastic strain energy, and recover its original shape when the load is removed.
>
> Stored elastic strain energy (linear spring): $U = \dfrac{1}{2}W\delta = \dfrac{1}{2}k\delta^2$
>
> *(Mallare L07, slide 3; Llovido, p. 31)*

| Function | Engineering examples |
|---|---|
| **Cushion impact and shock** | Automotive suspension springs, railway buffers, aircraft landing gears |
| **Store and release energy** | Mechanical clocks, circuit breakers, recoil mechanisms; $U = \tfrac{1}{2}W\delta$ |
| **Apply a controlled force** | Engine valve trains, clutches, brakes, boiler safety relief valves |
| **Measure force and load** | Spring balances, dynamometers, engine indicators; $k = W/\delta$ |

*(Mallare L07, slide 3; Llovido, p. 31)*

> [!tip] Quick fact
> A spring stores **elastic strain energy** ($U = \tfrac{1}{2}W\delta$) to absorb shock, maintain contact force, or measure load. It never creates energy.

### 1.2 Families of springs

Engineers choose a spring's geometry based on whether the machine pushes, pulls, twists, or bends it, and how much space is available in the housing.

| Spring family | External load | Primary stress in wire or plate | Typical application |
|---|---|---|---|
| **Helical compression** | Axial push ($W$) | Torsional shear + direct shear | Coil struts, engine valves, relief valves |
| **Helical extension** | Axial pull ($W$) | Torsional shear in coils; bending at hooks | Garage doors, trampolines, drum brake return |
| **Helical torsion** | Torque ($M$) about coil axis | **Flexural bending** ($\sigma_b$) | Door hinges, mouse traps, starter return |
| **Conical and volute** | Axial push ($W$) | Torsional shear, rising (variable) rate | Heavy rail buffers; coils telescope inside one another |
| **Laminated leaf** | Transverse load ($2W$) | **Flexural bending** ($\sigma_b$) | Heavy trucks, trailers, railway bogies |
| **Disc (Belleville)** | High axial load | Compression + radial bending | Clutches, bolted joints; very high load in compact axial space |

*(Mallare L07, slides 4 and 5; Llovido, pp. 31 to 33)*

![[14.7-02-helical-compression-spring.webp|340]]
*Helical compression spring: round wire coiled into a helix with ground ends. Slide 5.*

**The wire of a helical compression or extension spring carries torsion; the wire of a helical torsion spring carries bending.** The name of a spring describes the external load applied to the assembly rather than the internal stress inside the wire. A conical spring is wound with uniform pitch so smaller coils telescope inside larger ones; a volute spring is wound from flat strip in a paraboloid profile for heavy buffers *(Llovido, p. 31)*.

> [!tip] Quick fact
> **Stress state by spring type:** helical compression and extension springs load the wire in **torsion** (use $G$); helical torsion springs and leaf springs load the wire or plates in **bending** (use $E$).

### 1.3 Four industrial applications

Every practical spring design balances force, space, temperature, and fatigue life. The four cases below show how operating conditions dictate material, end finish, and geometry.

| Application | Operating duty | Primary design hazard | Material and finish |
|---|---|---|---|
| **Engine valve spring** | Over 3000 cycles/min in hot oil up to 180 °C; holds valve on cam | Inner-coil torsional fatigue and high-RPM valve float (surge) | Shot-peened chrome-vanadium (ASTM A231) or chrome-silicon (A401); squared and ground ends |
| **MacPherson strut spring** | Carries vehicle corner weight and absorbs road shock | Ride compliance versus coil clash; road-salt corrosion | Hot-wound oil-tempered alloy steel, coated; $C = 6$ to 8 |
| **Boiler safety relief valve spring** | Holds valve disc shut against steam up to 540 °C until set pressure | **Thermal relaxation** (loss of preload) and lateral buckling | High-temperature alloy steel; squared and ground ends |
| **Truck leaf spring** | 50 to 150 kN axle loads; locates axle while cushioning bumps | Overstressing full-length leaves relative to graduated leaves | Silico-manganese spring steel, pre-stressed by nipping |

*(Mallare L07, slides 6 to 9)*

Why these details matter in hardware: engine valve springs are **shot-peened** (bombarded with fine steel shot) to put the wire surface into residual compressive stress, which delays fatigue crack opening at the inner coil; boiler relief valves isolate or alloy-harden the spring so high steam temperature does not cause creep relaxation that lowers the blow-off pressure.

![[14.7-03-engine-valve-spring.webp|300]]
*Valve springs on an engine cylinder head (case 1). Slide 6.*

![[14.7-04-suspension-strut.webp|300]]
*MacPherson strut: the coil spring carries the corner weight of the car (case 2). Slide 7.*

![[14.7-05-spring-loaded-safety-valve.webp|300]]
*Spring-loaded safety valve: the spring preload sets the opening pressure (case 3). Slide 8.*

![[14.7-06-truck-leaf-spring.webp|360]]
*Multi-leaf truck spring (case 4). Slide 9.*

> [!tip] Quick fact
> Shot-peening a valve spring induces residual compressive stress on the wire surface and raises fatigue resistance against inner-coil cracking.

## 2. Geometry of a helical spring

Picture a length of round steel wire wrapped tightly around a cylindrical steel mandrel (arbor) on a coiling lathe. The wire's own thickness is $d$, the centerline of the coil forms a cylinder of mean diameter $D$, and the gap between adjacent turns lets the spring compress when pushed. Because the spring must often slide inside a machined bore (which limits the outside diameter $D_o$) or over a guide rod (which limits the inside diameter $D_i$), every clearance check starts from the three diameters $D_i$, $D$, and $D_o$.

| Term | Symbol | Definition |
|---|---|---|
| **Wire diameter** | $d$ | Cross-sectional diameter of the round wire |
| **Mean coil diameter** | $D$ | $D = \dfrac{D_o + D_i}{2} = D_o - d = D_i + d$ |
| **Spring index** | $C$ | $C = D/d$; ratio measuring how tightly the wire is coiled |
| **Free length** | $L_F$ | Overall unloaded length |
| **Solid length (height)** | $L_S$ | Overall length when all adjacent coils touch |
| **Pitch** | $p$ | Center-to-center axial distance between adjacent coils, unloaded |
| **Helix (coil) angle** | $\alpha$ | $\tan\alpha = p/(\pi D)$ |
| **Active coils** | $n$ | Number of coils free to twist and deflect |
| **Total coils** | $n_t$ | Active coils plus inactive end coils resting on the seats |

*(Mallare L07, slide 10; Llovido, pp. 33 and 34)*

![[14.7-07-helical-spring-dimensions.webp|360]]
*Helical spring dimensions: wire diameter d, mean diameter D, pitch p, free length L_F, and coil angle α. Slide 10.*

A helical spring is classified as **closely coiled** when its helix angle is small ($\alpha < 10^\circ$), so each turn lies nearly perpendicular to the spring axis and the wire resists axial load almost purely in torsion *(Llovido, p. 31)*. When the helix angle is large ($\alpha > 10^\circ$), the spring is **open coiled**, and the axial load produces significant bending in addition to torsion. Standard machine-design compression springs are closely coiled.

> [!tip] Quick fact
> $D$ is always the **mean** coil diameter ($D = D_o - d = D_i + d$). A closely coiled spring has helix angle $\alpha < 10^\circ$, so torsion carries the axial load.

### 2.1 Choosing the spring index

The spring index $C = D/d$ controls both manufacturability on the coiling machine and stress concentration in service. Wrapping thick wire around a tiny mandrel forces extreme plastic bending during coiling and severe curvature stress under load; wrapping thin wire into a wide hoop creates a floppy coil that tangles in parts bins and buckles under compression.

| Spring index $C$ | Practical consequence |
|---|---|
| **Below 4** | Too tight to wind; wire cracks on the arbor and inner-coil curvature stress spikes |
| **4 to 12** | Standard working range; 4 to 5 for compact clutch and valve springs; 6 to 12 for general machinery and suspension |
| **Above 12** | Too loose; coils tangle during handling, coil diameter tolerance degrades, and buckling risk rises |

**Design rule: target $C$ between 6 and 10** whenever space permits *(Mallare L07, slide 11)*.

![[14.7-08-spring-index-ranges.webp|400]]
*Wire bent to spring indexes of 4 to 5, 6 to 12, 13 to 15, and 16 to 25: below 4 the wire is hard to coil. Slide 11.*

> [!tip] Quick fact
> Target a spring index $C = D/d$ between **6 and 10** (practical limits **4 to 12**). Below 4 the wire cracks during coiling; above 12 the spring tangles and buckles easily.

## 3. Stress in the wire and the Wahl factor

### 3.1 Torsion and direct shear

In [[Torsion]] (Section 11), cutting a close-coiled helical spring and drawing the free body of the lower half showed why an axial push $W$ along the spring centerline twists the wire. Because the line of action of $W$ sits at a lever arm $R = D/2$ from the wire cross-section, equilibrium requires two internal reactions on the cut face *(Mallare L07, slides 12 and 13)*:

![[14.7-09-spring-free-body.webp|480]]
*Cutting the coil: the axial load W acts at radius D/2, giving a twisting moment T = W·D/2 and a direct shear force W on the wire section. Slide 12.*

| Internal action on wire section | Shear stress expression | Distribution across wire |
|---|---|---|
| **Twisting moment** $T = W D/2$ | $\tau_1 = \dfrac{16T}{\pi d^3} = \dfrac{8WD}{\pi d^3}$ | Zero at wire center; maximum at outer skin |
| **Direct shear force** $W$ | $\tau_2 = \dfrac{4W}{\pi d^2}$ | Uniform across the cross-section (average) |

**At the inner surface of the coil, torsional shear and direct shear point in the same direction and add.** On the outer surface of the coil they point in opposite directions and partly cancel.

![[14.7-10-stress-superposition-across-wire.webp|420]]
*Torsional shear (linear across the wire) plus direct shear (uniform) gives the peak at the inner fiber. Slide 13.*

Factoring out the pure torsional shear stress $\tau_1 = 8WD/(\pi d^3)$ and substituting $C = D/d$ yields:

$$\tau_{\max} = \tau_1 + \tau_2 = \frac{8WD}{\pi d^3}\left(1 + \frac{d}{2D}\right) = \frac{8WD}{\pi d^3}\left(1 + \frac{1}{2C}\right) = K_S\,\frac{8WD}{\pi d^3}$$

> [!info] Shear stress factor
> The **direct shear stress factor** $K_S$ accounts for direct transverse shear added to pure torsional shear without accounting for wire curvature.
>
> Formula: $K_S = 1 + \dfrac{1}{2C}$
>
> *(Mallare L07, slide 13)*

> [!tip] Quick fact
> Peak shear stress always occurs on the **inner face** of the coil where torsional shear and direct shear add. Notice that $\dfrac{8WD}{\pi d^3}$ and $\dfrac{8WC}{\pi d^2}$ are algebraically identical (since $D = Cd$).

### 3.2 The Wahl stress factor

The superposition above still treats the wire as a straight bar. In a real coil, the wire is curved: **the fiber along the inside diameter of the coil is physically shorter than the fiber along the outside diameter.** When a turn twists through a given angle, that shorter inner fiber must absorb the same angular shear displacement over a shorter length, which concentrates shear strain and shear stress at the inner coil surface *(Mallare L07, slide 14)*.

A. M. Wahl solved the curved-bar elasticity problem and combined both direct shear ($K_S$) and wire curvature ($K_C$) into a single multiplier $K_W = K_S \times K_C$.

> [!info] Wahl stress factor
> The **Wahl factor** $K_W$ multiplies the pure torsional shear stress to account for both **direct shear** and **wire curvature** at the inner fiber of a helical spring.
>
> Formula: $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C}$
>
> Relation: $K_W = K_S \times K_C$
>
> *(Mallare L07, slide 14; Llovido, p. 36)*

> [!info] Maximum shear stress in a helical spring
> $\tau_{\max} = K_W\,\dfrac{8WD}{\pi d^3} = K_W\,\dfrac{8WC}{\pi d^2}$
>
> Units: MPa when $W$ is in N and $D, d$ are in mm.
>
> *(Mallare L07, slide 14; Llovido, p. 36)*

![[14.7-01-wahl-factor-versus-spring-index.webp|500]]
*Wahl factor and direct shear factor against spring index, computed from the two formulas above.*

| $C$ | $K_W$ | $K_S$ | Physical meaning |
|---|---|---|---|
| 3 | 1.580 | 1.167 | 58 % above pure torsion; tight coil risks cracking during winding |
| 6 | 1.253 | 1.083 | Curvature adds about 16 % on top of direct shear |
| 10 | 1.145 | 1.050 | Mild stress concentration, though slenderness and buckling need checking |

*(Mallare L07, slide 15)*

**Yielding, permanent set, and fatigue cracks all initiate at the inner surface of the active coils** *(Mallare L07, slide 14)*. Notice also how the two terms in $K_W$ behave as $C$ changes: $\dfrac{4C-1}{4C-4}$ captures the curvature effect (approaching 1 for very large coils), while $\dfrac{0.615}{C}$ captures the direct shear effect (slightly larger than $0.5/C$ because shear distribution across a circular section is parabolic rather than uniform).

> [!tip] Quick fact
> Multiply $K_W$ by the pure torsional stress $8WD/(\pi d^3)$, never by the direct shear term. Use the $8WC/(\pi d^2)$ form whenever $C$ is given and $d$ is unknown.

## 4. Deflection and impact energy absorption

When you compress a helical spring, the coils do not bend like miniature beams; instead, the wire twists along its entire active length $l = \pi D n$. From [[Torsion]] (Section 2 and Section 11), a circular wire of length $l = \pi D n$ under torque $T = WD/2$ twists through $\theta = Tl/(JG)$, where $J = \pi d^4/32$. Rotating the lever arm $R = D/2$ through $\theta$ moves the spring end axially by $\delta = \theta (D/2)$ *(Mallare L07, slide 16; Llovido, p. 37)*:

$$\delta = \theta\,\frac{D}{2} = \frac{(WD/2)(\pi Dn)}{(\pi d^4/32)\,G}\cdot\frac{D}{2} = \frac{8WD^3n}{Gd^4} = \frac{8WC^3n}{Gd}$$

> [!info] Spring rate (stiffness)
> The **spring rate** (also called stiffness, spring constant, or spring scale) is the axial load required to produce one unit of deflection.
>
> Formula: $k = \dfrac{W}{\delta} = \dfrac{Gd^4}{8D^3n} = \dfrac{Gd}{8C^3n}$
>
> Units: N/mm (or lbf/in).
>
> *(Mallare L07, slide 16; Llovido, p. 34)*

![[14.7-22-load-against-deflection.webp|440]]
*Load against deflection for a helical spring: a straight line through the origin whose slope is the spring rate $k = Gd^4/(8D^3n)$. Drawn from the formula on slide 16.*

Three scaling laws govern every spring redesign:
- **Wire diameter $d^4$ dominates stiffness.** Increasing $d$ by 10 % raises the spring rate by $1.10^4 = 1.464$ (46 % stiffer) while lowering torsional shear stress by roughly $1/1.10^3$ (about 25 %).
- **Mean diameter $D^3$ and active coils $n$ soften the spring.** Widening the coil or adding active turns lowers $k$ and lets the spring deflect farther under the same load.
- **Heat treatment does not change $G$ or $k$.** Carbon spring steels have $G \approx 79.3$ to $84\ \text{GPa}$ and stainless 302 has $G \approx 69\ \text{GPa}$. Quenching and tempering raises yield and ultimate strength, allowing higher working stress, while leaving the elastic modulus $G$ and spring rate unchanged *(Mallare L07, slide 16)*.

> [!tip] Quick fact
> Spring rate scales as $d^4 / (D^3 n)$: a 10 % larger wire makes the spring **46 % stiffer**. Heat treatment raises allowable stress, never $G$ or $k$.

### 4.1 Energy storage and impact loading

Many board problems place a helical spring at the bottom of an elevator shaft, railway buffer, or drop-hammer stop where a falling weight or moving cart strikes the spring. Because a linear spring obeys $F = k\delta$, the area under its load-deflection line from $0$ to $\delta$ is the elastic strain energy stored at peak compression *(Llovido, p. 37)*:

$$U = \frac{1}{2} F \delta = \frac{1}{2} k \delta^2$$

Here $F = k\delta$ is the **equivalent static load** (peak dynamic force exerted by the spring at maximum compression), which is the force substituted into the Wahl stress formula $\tau_{\max} = K_W\,8FD/(\pi d^3)$.

| Impact scenario | Energy balance equation | Solving sequence |
|---|---|---|
| **Free-fall weight $W$** dropped from height $h$ onto the spring | $W(h + \delta) = \dfrac{1}{2}F\delta = \dfrac{1}{2}k\delta^2$ | Solve the quadratic $\tfrac{1}{2}k\delta^2 - W\delta - Wh = 0$ for $\delta > 0$, then $F = k\delta$ |
| **Moving mass $m$** (weight $W = mg$) at speed $v$ striking a horizontal buffer spring | $\dfrac{1}{2}mv^2 = \dfrac{W v^2}{2g} = \dfrac{1}{2}F\delta = \dfrac{1}{2}k\delta^2$ | Solve directly: $\delta = v\sqrt{m/k}$, then $F = k\delta$ |

*(Llovido, p. 37)*

Notice why $(h + \delta)$ appears in the free-fall equation: as the spring compresses by $\delta$, the weight $W$ drops an *additional* vertical distance $\delta$ beyond the initial clearance $h$. That extra drop releases additional gravitational potential energy $W\delta$. Dropping $\delta$ from $(h + \delta)$ underestimates both deflection and peak stress.

> [!tip] Quick fact
> For a dropped weight $W$ from height $h$, always include the spring's own compression in the drop height: $W(h + \delta) = \tfrac{1}{2}k\delta^2$, and compute peak stress from the equivalent static force $F = k\delta$.

## 5. End finishes and buckling

### 5.1 End configurations

If you slice a helical spring straight off the coiling mandrel and stand it on a flat steel plate, the inclined end turn contacts the plate at a single point. Pushing down on that point tilts the spring sideways and adds eccentric bending to the wire. To seat the spring squarely on valve retainers or housing pockets, manufacturers close (square) the end turns to zero pitch and grind them flat. Those closed end turns rest directly against the seats and do not twist, which turns them into **inactive (dead) coils**.

| Type of end | Total coils $n_t$ | Solid length $L_S$ | Free length $L_F$ | Pitch $p$ |
|---|---|---|---|---|
| **Plain** | $n$ | $(n + 1)d$ | $pn + d$ | $(L_F - d)/n$ |
| **Plain and ground** | $n + 1$ (or $n$) | $nd$ (or $(n + 1)d$) | $p(n + 1)$ | $L_F/(n + 1)$ |
| **Squared (closed)** | $n + 2$ | $(n + 3)d$ | $pn + 3d$ | $(L_F - 3d)/n$ |
| **Squared and ground** | $n + 2$ | $(n + 2)d = n_t d$ | $pn + 2d$ | $(L_F - 2d)/n$ |

*(Mallare L07, slides 17 and 18; Llovido, p. 35)*[^plain-ground]

![[14.7-12-compression-spring-end-types.webp|400]]
*Compression spring ends: plain, plain and ground, squared, squared and ground. Slide 17.*

In practice, plain ends are the cheapest option and suit non-critical lightly loaded parts that can tolerate tilting; plain and ground ends seat flatter without closing the end turn; squared ends close the last coil at each end to zero pitch so the spring stands straighter; **squared and ground ends** combine zero-pitch closed turns with flat ground bearing faces for the best axial alignment and are standard for valve, plunger, and safety-valve springs. Each squared end consumes one inactive coil so $n_t = n + 2$ *(Mallare L07, slide 17)*.

> [!tip] Quick fact
> Squared and ground ends add **2 inactive coils**: $n_t = n + 2$, $L_S = n_t d$, and $p = (L_F - 2d)/n$. Deflection uses active coils $n$; solid height uses total coils $n_t$.

### 5.2 Spring lengths and clash allowance

A compression spring installed in a machine passes through four distinct lengths between assembly and full compression. Tracking all four prevents two common failures: losing preload at the installed position, or slamming adjacent coils together ("bottoming out") at peak stroke.

| Length | Symbol | Physical state |
|---|---|---|
| **Free length** | $L_F$ | Unloaded spring sitting on the bench |
| **Installed length** | $L_i$ | Compressed by initial preload $F_i$ during assembly |
| **Operating length** | $L_o$ | Shortest normal working length under peak service force $F_o$; working stroke $\Delta L = L_i - L_o$ |
| **Solid length** | $L_S$ | All coils pressed tightly together with zero gap |

*(Mallare L07, slide 19)*

![[14.7-13-spring-lengths.webp|400]]
*The four lengths: free length, preload (installed) length L1, loaded height L2, and solid height. Slide 19.*

> [!info] Clash allowance
> The **clash allowance** is the safety clearance kept between the operating length $L_o$ and the solid length $L_S$ so that coils never strike one another under dynamic overshoot or tolerance stack-up: typically **10 to 15 % of the maximum deflection**.
>
> Formula (15 % clash allowance): $L_F = L_S + \delta_{\max} + 0.15\,\delta_{\max} = L_S + 1.15\,\delta_{\max}$
>
> *(Mallare L07, slide 19)*

Even when a clash allowance is provided, a technician can accidentally compress the spring completely solid during assembly or over-travel. Good practice therefore checks that the **solid stress** $\tau_s = \tau_o (F_{\text{solid}}/F_o)$ stays below the shear yield strength $\tau_y$ so the spring can be closed solid without taking a permanent set *(Mallare L07, slide 23)*.

> [!tip] Quick fact
> Add **10 to 15 %** of maximum working deflection as clash allowance ($L_F = L_S + 1.15\,\delta_{\max}$), and verify that solid stress $\tau_s < \tau_y$ so bottoming out does not permanently deform the spring.

### 5.3 Column buckling

A tall, slender compression spring behaves like an Euler column: once compressed past a critical deflection, it snaps sideways out of alignment instead of shortening axially. Lateral buckling rubs the coils against surrounding housings, adds severe bending stress, and causes rapid fatigue failure *(Mallare L07, slide 20)*.

![[14.7-14-buckling-end-conditions.webp|400]]
*End conditions for buckling: fixed-fixed (squared and ground ends) and guided (hinged) ends. Slide 20.*

![[14.7-15-buckling-chart.webp|420]]
*Buckling limit against slenderness L_F/D for fixed-fixed (squared and ground) and hinged (plain) ends; the slide leaves the vertical axis unlabelled (in the standard chart it is critical deflection over free length). Fixed-fixed ends resist buckling over a wider range. Slide 20.*

To prevent lateral buckling in compression springs:
- Keep the slenderness ratio within **$L_F \le 4D$** for unguided springs with squared and ground ends.
- When $L_F/D$ exceeds 4, evaluate the critical buckling load $W_{cr} = k\,K_B\,L_F$, where $K_B$ depends on $L_F/D$ and end restraint (fixed-fixed versus hinged).
- If the spring is unstable, increase the mean coil diameter $D$, guide the spring internally over a rod or externally inside a bore (leaving radial clearance for coil expansion under compression), or replace it with nested concentric springs *(Mallare L07, slide 20)*.

> [!tip] Quick fact
> An unguided compression spring is prone to lateral buckling whenever **$L_F > 4D$**. Guide it on a rod or inside a bore if space forces a slender ratio.

## 6. Spring materials and fatigue design

### 6.1 Metallurgy and service classes

Because a spring must absorb large elastic strains without yielding, spring steels are high-carbon or alloy steels (typically 0.60 to 0.70 % carbon and 0.60 to 1.0 % manganese) heat-treated or heavily cold-drawn to very high yield strength *(Llovido, p. 33)*. Wire below about **10 mm** diameter is normally **cold-formed** (wound cold), while wire of **10 mm and larger** is **hot-formed** and then heat-treated *(Llovido, p. 33)*.

| Material | $G$ (GPa) | $E$ (GPa) | Max temp | Typical duty |
|---|---|---|---|---|
| **Hard-drawn wire** (ASTM A227) | 79.3 | 196 | 120 °C | Low cost; general static or light duty |
| **Music wire** (ASTM A228) | 81.7 | 200 | 120 °C | **Highest tensile strength**; small wire ($d < 6$ mm), high fatigue |
| **Oil-tempered** (ASTM A229) | 79.3 | 196 | 180 °C | General purpose, medium and large coils |
| **Chrome-vanadium** (ASTM A231) | 79.3 | 203 | 220 °C | Shock, impact, and fatigue: engine valves, aircraft |
| **Chrome-silicon** (ASTM A401) | 79.3 | 203 | 245 °C | High stress, severe impact, elevated temperature |
| **Stainless 302** (ASTM A313) | 69.0 | 193 | 260 °C | Corrosive environments; non-magnetic option |

*(Mallare L07, slide 21)*

**Fine wire is significantly stronger than thick bar of the same alloy.** Pulling steel wire through progressively smaller dies cold-works the metal and refines its grain structure, raising $S_{ut}$ as $d$ decreases (at the cost of lower ductility) *(Mallare L07, slide 22; Llovido, p. 33)*. Non-ferrous alloys such as phosphor bronze, beryllium copper, Monel, and brass are selected when corrosion resistance, electrical conductivity, or non-magnetic behavior is required *(Llovido, p. 33)*.

![[14.7-16-tensile-strength-versus-wire-size.webp|420]]
*Ultimate tensile strength falls as the wire diameter grows (music wire, chrome-vanadium, hard-drawn). Slide 22.*

Allowable design shear stress depends on how rapidly and continuously the load cycles *(Mallare L07, slide 22; Llovido, p. 33)*:

| Service class | Operating condition | Design shear stress $\tau_d$ |
|---|---|---|
| **Light service** | Static loads or very infrequent cycling (safety valves) | $0.50\,S_{ut}$ |
| **Average service** | Intermittent cycling across a wide stress range (governors, auto suspension) | $0.42\,S_{ut}$ |
| **Severe service** | Rapid continuous cycling with $W_{\min}/W_{\max} \le 0.5$ (engine valve springs) | $0.35\,S_{ut}$ |
| **Static shear yield limit** | Upper bound against permanent set when closed solid ($\tau_y$) | $0.60\text{ to }0.70\,S_{ut}$ |

*(Mallare L07, slide 22; Llovido, p. 33)*

> [!tip] Quick fact
> Smaller wire diameter means **higher** ultimate strength because of heavier cold drawing. Wires under **10 mm** are usually cold-wound; larger sizes are hot-wound.

### 6.2 Fluctuating loads and surge

An engine valve spring or cam-follower spring rarely sits at one constant load; it cycles millions of times between an installed preload $W_{\min}$ and a peak operating load $W_{\max}$. Applying the framework from [[Variable Stresses and Fatigue]] (Sections 1 and 5), split the load cycle into a steady mean load $W_m$ and an alternating variable load $W_v$:

$$W_m = \frac{W_{\max} + W_{\min}}{2} \qquad W_v = \frac{W_{\max} - W_{\min}}{2}$$

Because spring wire is ductile, localized curvature stress concentration redistributes under steady mean load but drives fatigue crack growth under alternating load. In standard textbook practice (Khurmi Chapter 23), **the direct shear factor $K_S$ multiplies the mean stress, while the full Wahl factor $K_W$ multiplies the variable stress**:

$$\tau_m = K_S\,\frac{8W_m D}{\pi d^3} \qquad \tau_v = K_W\,\frac{8W_v D}{\pi d^3}$$

Combining $\tau_m$ and $\tau_v$ with the shear yield strength $\tau_y$ and reversed shear endurance limit $\tau_e$ via **Soderberg's criterion in shear** (matching [[Variable Stresses and Fatigue]], Section 5.1) gives the fatigue factor of safety:

$$\frac{1}{F.S.} = \frac{\tau_m}{\tau_y} + \frac{\tau_v}{\tau_e}$$

![[14.7-24-impact-and-fatigue-spring-loading.webp|520]]
*(a) Free-fall impact energy balance on a helical spring; (b) fluctuating shear stress point $(\tau_m, \tau_v)$ plotted against the Soderberg failure line in shear (Worked Example 5).*

**Surge (resonance) in high-speed springs.** When a cam pushes one end of a valve spring rapidly, a compression wave travels down the coils and reflects off the fixed seat. If the cam excitation frequency matches the spring's own fundamental natural frequency $f_n$, the coils oscillate violently ("surge"). Surge leads to valve float and rapid coil fracture. For a helical steel spring fixed between two flat plates, the fundamental natural frequency is:

$$f_n = \frac{d}{2\pi D^2 n}\sqrt{\frac{G}{2\rho}} \quad \text{(Hz)}$$

where $\rho$ is the wire mass density (about $7850\ \text{kg/m}^3$ for steel) and $d, D, G$ are in consistent SI units (m and Pa). In engine design, keep **$f_n \ge 15\text{ to }20$ times** the highest operating cam frequency so harmonics cannot excite surge.

> [!tip] Quick fact
> Under fluctuating loads, apply $K_S$ to mean shear stress $\tau_m$ and $K_W$ to variable shear stress $\tau_v$, then check Soderberg: $\dfrac{1}{F.S.} = \dfrac{\tau_m}{\tau_y} + \dfrac{\tau_v}{\tau_e}$. Keep natural frequency $f_n \ge 15\text{–}20 \times$ operating frequency to avoid surge.

### 6.3 Seven-step design procedure

Because allowable shear stress $\tau_d$ depends on wire diameter $d$, general spring design uses an iterative trial-and-check loop *(Mallare L07, slide 23)*:

1. **Define** the installed load $F_i$, operating load $F_o$, working stroke $\Delta L$, and bore/rod space limits.
2. **Select** a spring material and trial wire diameter $d$ (plus mean diameter $D$), then read $S_{ut}$, $\tau_d$, and $\tau_y$ for that wire size.
3. **Compute** spring index $C = D/d$ and Wahl factor $K_W$.
4. **Check operating stress:** verify $\tau_o = K_W\,8F_o C/(\pi d^2) \le \tau_d$; if it exceeds $\tau_d$, choose a larger wire or stronger alloy and repeat from Step 2.
5. **Compute active coils** from the required rate $k = (F_o - F_i)/\Delta L$: $n = Gd/(8C^3 k)$.
6. **Find lengths and check solid stress:** compute $n_t$, $L_S$, $L_F$, $L_i$, $L_o$, and verify $\tau_s = \tau_o (F_{\text{solid}}/F_o) \le \tau_y$.
7. **Check buckling:** verify $L_F/D \le 4$ (or specify a guide rod/bore).

**Direct one-pass case:** when a board problem gives the permissible shear stress $\tau$ and spring index $C$ outright, solve directly for $d = \sqrt{K_W\,8WC/(\pi\tau)}$ in one pass, as in Worked Example 1.

> [!tip] Quick fact
> After finding the theoretical active coils $n$, round $n$ up to a practical value and recompute the actual spring rate $k$ and deflection $\delta_{\max}$.

## 7. Compound and special springs

### 7.1 Springs in series and parallel

When a single coil cannot meet both the load and space constraints, engineers stack springs end to end (series) or place them side by side / nested (parallel). Picture two springs clamped between the same upper and lower plates (parallel): pushing the top plate down compresses both springs by the exact same distance $\delta$, while the total force splits between them. Now stack one spring on top of the other (series): the same force $W$ passes straight through both springs, while their compressions add together.

| Property | **Parallel** | **Series** |
|---|---|---|
| Shared quantity | Deflection: $\delta = \delta_1 = \delta_2$ | Load: $W = W_1 = W_2$ |
| Added quantity | Load: $W = W_1 + W_2$ | Deflection: $\delta = \delta_1 + \delta_2$ |
| Equivalent rate | $k_{eq} = k_1 + k_2$ | $\dfrac{1}{k_{eq}} = \dfrac{1}{k_1} + \dfrac{1}{k_2}$ |
| Engineering example | Railway bolster nests, concentric valve springs | Dual-rate coilover (soft spring stacked on stiff spring) |

*(Mallare L07, slide 26; Llovido, p. 37)*

**Parallel springs are stiffer than either individual spring; series springs are softer than either individual spring.**

![[14.7-23-springs-in-series-and-parallel.webp|480]]
*Springs in parallel share deflection and add loads ($k_{eq} = k_1 + k_2$); springs in series share load and add deflections ($1/k_{eq} = 1/k_1 + 1/k_2$). Drawn from slide 26.*

> [!tip] Quick fact
> **Parallel** adds rates ($k_{eq} = k_1 + k_2$, stiffer); **series** adds reciprocals ($1/k_{eq} = 1/k_1 + 1/k_2$, softer).

### 7.2 Concentric (nested) springs

In heavy railway suspensions and high-RPM racing valve trains, one coil spring is tucked inside another to pack more load capacity into the same outside diameter and provide fail-safe redundancy if one spring breaks *(Mallare L07, slide 27)*.

- One spring is wound right-hand and the other left-hand so that the coils cross at an angle and cannot slip between one another and lock solid under side shift.
- When both springs share the same material, free length, working stress $\tau$, and spring index ($D_1/d_1 = D_2/d_2$), the load divides in proportion to the squares of their wire diameters:

$$\frac{W_1}{W_2} = \frac{d_1^2}{d_2^2}$$

This follows directly from $\tau = K_W\,8WC/(\pi d^2)$: with $\tau$, $C$, and $K_W$ identical for both coils, $W \propto d^2$.

![[14.7-17-nested-concentric-springs.webp|420]]
*Nested (concentric) springs, wound in opposite hands. Slide 27.*

> [!tip] Quick fact
> Concentric springs are wound in **opposite hands** to prevent coil interlocking. For equal stress and equal spring index, load shares as $W_1/W_2 = d_1^2/d_2^2$.

### 7.3 Helical extension springs

A helical extension spring (such as a drum-brake return spring or garage-door spring) resists an axial pull through hooks or loops formed at both ends. Because the coils are wound tightly touching one another during cold coiling, the wire carries a built-in **initial tension $W_i$** before any external pull is applied. The coils stay shut until the external pull exceeds $W_i$, after which the spring stretches linearly:

$$W = W_i + k\delta$$

**Extension springs almost always fail at the end hooks rather than in the body coils**, because bending a wire sharply into a hook concentrates stress at two critical sections *(Mallare L07, slide 28)*:

| Critical hook section | Location | Governing stress |
|---|---|---|
| **Section A** | Where the end loop bends upward from the coil body (bend radius $r_1$) | Bending + axial tension: $\sigma_A = K_A\,\dfrac{16WD}{\pi d^3} + \dfrac{4W}{\pi d^2}$, with $K_A = \dfrac{4C_1^2 - C_1 - 1}{4C_1(C_1 - 1)}$ and $C_1 = \dfrac{2r_1}{d}$ |
| **Section B** | Where the hook turns out of the plane of the body coil (bend radius $r_2$) | Torsion: $\tau_B = K_B\,\dfrac{8WD}{\pi d^3}$, with $K_B = \dfrac{4C_2 - 1}{4C_2 - 4}$ and $C_2 = \dfrac{2r_2}{d}$ |

![[14.7-18-extension-spring-hook-sections.webp|420]]
*Extension spring with end hooks: section A (bending, where the loop bends up) and section B (torsion, where the hook leaves the coil). Slide 28.*

> [!tip] Quick fact
> An extension spring does not begin to stretch until the pull exceeds its initial tension ($W = W_i + k\delta$). Check bending at hook Section A and torsion at hook Section B, because hooks fail before the body coils.

### 7.4 Helical torsion springs

Picture a spring-loaded door hinge, clothespin, or mouse trap: two straight wire legs extend from a helical coil, and a force $P$ pushing on one leg at lever arm $r$ applies a bending moment $M = P r$ about the coil axis. That moment winds the coil tighter and loads the wire in **pure flexural bending** rather than torsion *(Mallare L07, slide 29)*.

![[14.7-19-helical-torsion-spring.webp|360]]
*Helical torsion spring: the load P at arm r gives the moment M about the coil axis. Slide 29.*

| Quantity | Formula |
|---|---|
| Peak bending stress (inner fiber) | $\sigma_b = K_i\,\dfrac{32M}{\pi d^3}$ |
| Inner curvature factor | $K_i = \dfrac{4C^2 - C - 1}{4C(C - 1)}$ |
| Angular deflection (radians) | $\theta = \dfrac{64\,M\,D\,n}{E\,d^4}$ |

*(Mallare L07, slide 29)*

Two practical installation rules govern helical torsion springs:
- **Wind the coil tighter under load.** Cold coiling leaves beneficial residual bending stress that opposes the service stress when the load closes the coil; loading in the unwinding direction adds to the residual stress and causes early yielding.
- **Leave radial clearance on the arbor.** As the spring winds up, the number of coils increases slightly and the inside diameter shrinks, so a tight arbor will bind the coils.
- **Use Young's modulus $E$**, because the wire deforms in bending rather than shear *(Mallare L07, slide 29)*.

> [!tip] Quick fact
> A helical torsion spring carries **bending stress** ($\sigma_b = K_i\,32M/(\pi d^3)$) and uses **Young's modulus $E$** in its angular deflection $\theta = 64MDn/(Ed^4)$ rad. Always load it to wind the coil tighter.

## 8. Laminated leaf springs

### 8.1 Construction and effective length

Look under the rear axle of a heavy truck or jeepney and you will see an arched bundle of flat steel plates bolted to the axle housing with U-bolts and pinned to the chassis frame at both ends. A laminated semi-elliptic leaf spring performs two jobs at once: it cushions 50 to 150 kN axle loads by flexing like a beam, and it locates the axle fore-and-aft against braking and driving thrust. Because a single flat bar of uniform width is over-designed near its ends where bending moment drops to zero, slicing a triangular plate of uniform strength into strips and stacking them into graduated leaves saves weight and space while keeping bending stress nearly uniform along the span *(Mallare L07, slide 30)*.

| Component | Physical role |
|---|---|
| **Master leaf** | Top, longest leaf with a rolled **eye** at each end; eye-to-eye span $2L_1$ |
| **Camber** | Initial upward arch of the unloaded spring |
| **Full-length leaves** | Extra leaves matching the master leaf length to carry shear and twisting at the eyes; count $n_F$ (includes the master leaf) |
| **Graduated leaves** | Progressively shorter leaves stacked underneath; count $n_G$ |
| **Central clamp (U-bolts)** | Clamps the leaf stack rigidly to the axle seat over band width $l$ |
| **Rebound clips** | Straps around the stack that prevent leaves from separating during rebound and align them laterally |
| **Shackle** | Swinging link at one eye that allows the eye-to-eye span to lengthen as the arch flattens under load |

*(Mallare L07, slide 30)*

![[14.7-20-leaf-spring-parts.webp|480]]
*Semi-elliptic leaf spring: eyes, master leaf, camber, central clamp, graduated leaves, rebound clip, and span 2L. Slide 30.*

**Effective length.** The central U-bolt band of width $l$ clamps the leaves rigidly so that segment cannot bend. Deducting the clamped band leaves the effective span:

$$2L = 2L_1 - l \qquad \Longrightarrow \qquad L = \frac{2L_1 - l}{2}$$

By symmetry, the semi-elliptic spring is modeled as **two cantilevers of length $L$** clamped at the axle, each carrying an end reaction $W$ equal to **half the central axle load $2W$**. The total leaf count is $n = n_F + n_G$, and the peak bending moment at the clamp edge is $M = WL$.

> [!tip] Quick fact
> Always take $W$ as **half** the central axle load ($2W$) and $L = (2L_1 - l)/2$ as **half** the effective span after subtracting the U-bolt clamp width $l$. Remember that $n_F$ includes the master leaf.

### 8.2 Stress and deflection without nipping

The $n_F$ full-length leaves behave as a rectangular-planform cantilever beam with tip deflection $\delta = \dfrac{4W_F L^3}{n_F E b t^3}$. The $n_G$ graduated leaves behave as a triangular-planform beam of uniform strength with tip deflection $\delta = \dfrac{6W_G L^3}{n_G E b t^3}$. Because the central bolt and rebound clips force both leaf groups to deflect by the exact same distance $\delta$, equating the two deflections fixes how the end load $W = W_F + W_G$ splits between them *(Mallare L07, slide 31)*:

| Quantity | Formula |
|---|---|
| Load carried by full-length leaves | $W_F = \dfrac{3n_F}{2n_G + 3n_F}\,W$ |
| Load carried by graduated leaves | $W_G = \dfrac{2n_G}{2n_G + 3n_F}\,W$ |
| **Bending stress in full-length leaves** | $\sigma_F = \dfrac{18\,WL}{bt^2(2n_G + 3n_F)}$ |
| **Bending stress in graduated leaves** | $\sigma_G = \dfrac{12\,WL}{bt^2(2n_G + 3n_F)}$ |
| **Deflection of the spring** | $\delta = \dfrac{12\,WL^3}{Ebt^3(2n_G + 3n_F)}$ |

where $b$ is leaf width and $t$ is leaf thickness *(Mallare L07, slide 31)*.

**Without nipping, the full-length leaves carry 50 % more stress than the graduated leaves ($\sigma_F = 1.5\,\sigma_G$).** A rectangular plate is stiffer than a triangular plate of the same root width, so forcing equal deflection makes the full-length leaves absorb a larger share of the load. When the master leaf hits the permissible stress, the graduated leaves are working at only two thirds of their capacity.

> [!tip] Quick fact
> Without nipping, $\sigma_F = 1.5\,\sigma_G$ (numerator **18** for full-length leaves, **12** for graduated leaves, and **12** for deflection $\delta$).

### 8.3 Equalizing stress by nipping

> [!info] Nipping
> **Nipping** is the pre-stressing of a laminated leaf spring by forming the full-length leaves with a **larger radius of curvature** ($R_1 > R_2$, flatter arch) than the graduated leaves so an initial gap $C$ (the **nip**) sits between them before assembly. Tightening the center bolt pulls the leaves together, pre-stressing the full-length leaves opposite to the service load so that **under full design load all $n$ leaves reach the same bending stress**.
>
> *(Mallare L07, slide 32)*

![[14.7-21-leaf-spring-nip.webp|360]]
*Nipping: the full-length leaf has a larger radius R1 than the graduated leaf R2. Before clamping, a gap C exists at the end. Slide 32.*

| Quantity | Formula |
|---|---|
| Initial gap (nip) | $C = \dfrac{2WL^3}{nEbt^3}$ |
| Center-bolt clamping load to close the nip | $W_b = \dfrac{2n_F n_G W}{n(2n_G + 3n_F)}$ |
| Equalized bending stress in all $n$ leaves | $\sigma = \dfrac{6WL}{nbt^2}$ |

*(Mallare L07, slide 32)*

Notice that nipping leaves the spring's overall deflection $\delta$ unchanged under full load, while dropping the peak stress in the full-length leaves from $18WL/[bt^2(2n_G + 3n_F)]$ down to $6WL/(nbt^2)$ so the entire leaf stack shares the work evenly.

> [!tip] Quick fact
> With nipping, every leaf reaches the same bending stress $\sigma = \dfrac{6WL}{nbt^2}$. Tightening the center bolt applies an initial load $W_b = \dfrac{2n_F n_G W}{n(2n_G + 3n_F)}$ to close the nip $C = \dfrac{2WL^3}{nEbt^3}$.

## 9. Worked examples

![[14.7-25-worked-examples-schematics.webp|540]]
*Schematics for Worked Examples 2 and 3: (a) four operating lengths of the plunger spring inside its 34 mm bore; (b) 10-leaf semi-elliptic truck spring showing eye-to-eye span, U-bolt band, and effective cantilever length L = 450 mm.*

> [!example] Worked Example 1. Helical compression spring, direct method (Classroom Problem 1)
> Design a helical compression spring for a maximum axial load of 1000 N and a deflection of 25 mm, with a spring index of 5. The maximum permissible shear stress is 420 MPa and $G = 84\ \text{kN/mm}^2$. Assume squared and ground ends with 15 % clash allowance. Find the Wahl factor and wire size, coil diameters, active and total coils, solid length, free length, pitch, and buckling ratio. *(Mallare L07, slide 24)*
>
> **Basis.** $W = 1000\ \text{N}$, $\delta = 25\ \text{mm}$, $C = 5$, $\tau = 420\ \text{MPa}$, $G = 84\,000\ \text{MPa}$, squared and ground ends ($n_t = n + 2$).
>
> **1. Wahl factor**
>
> $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C} = \dfrac{4(5) - 1}{4(5) - 4} + \dfrac{0.615}{5} = 1.1875 + 0.123 = 1.3105$
>
> **2. Wire diameter**, from $\tau = K_W\,\dfrac{8WC}{\pi d^2}$
>
> $d^2 = \dfrac{K_W\,8WC}{\pi\tau} = \dfrac{(1.3105)(8)(1000\ \text{N})(5)}{\pi(420\ \text{N/mm}^2)} = 39.73\ \text{mm}^2$
>
> $d = 6.30\ \text{mm}$; adopt $d = 6.5\ \text{mm}$
>
> **3. Coil diameters**
>
> $D = Cd = 5(6.5\ \text{mm}) = 32.5\ \text{mm}$
>
> $D_o = D + d = 39\ \text{mm}$; $D_i = D - d = 26\ \text{mm}$
>
> **4. Active coils**, from $\delta = \dfrac{8WC^3n}{Gd}$
>
> $n = \dfrac{Gd\,\delta}{8WC^3} = \dfrac{(84\,000\ \text{N/mm}^2)(6.5\ \text{mm})(25\ \text{mm})}{8(1000\ \text{N})(5)^3} = 13.65$; adopt $n = 14$
>
> **5. Total coils**, squared and ground ends
>
> $n_t = n + 2 = 16$
>
> **6. Rate and actual deflection** with 14 active coils
>
> $k = \dfrac{Gd}{8C^3n} = \dfrac{(84\,000\ \text{N/mm}^2)(6.5\ \text{mm})}{8(125)(14)} = 39.0\ \text{N/mm}$
>
> $\delta_{\max} = \dfrac{W}{k} = \dfrac{1000\ \text{N}}{39.0\ \text{N/mm}} = 25.64\ \text{mm}$
>
> **7. Solid length, free length, and pitch**
>
> $L_S = n_t\,d = 16(6.5\ \text{mm}) = 104\ \text{mm}$
>
> $L_F = L_S + 1.15\,\delta_{\max} = 104 + 1.15(25.64) = 133.5\ \text{mm}$
>
> $p = \dfrac{L_F - 2d}{n} = \dfrac{133.5 - 13}{14} = 8.61\ \text{mm}$
>
> **8. Buckling ratio**
>
> $\dfrac{L_F}{D} = \dfrac{133.5\ \text{mm}}{32.5\ \text{mm}} = 4.11$
>
> > [!success] Answer
> > $K_W = 1.3105$; $d = 6.30\ \text{mm}$, use 6.5 mm; $D = 32.5$, $D_o = 39$, $D_i = 26\ \text{mm}$; $n = 14$, $n_t = 16$; $L_S = 104\ \text{mm}$, $L_F = 133.5\ \text{mm}$, $p = 8.61\ \text{mm}$; $L_F/D = 4.11$, just over 4, so the spring should be guided.[^p1-rounding]

With the 6.5 mm wire, the actual operating stress at 1000 N drops to $1.3105(8)(1000)(5)/[\pi(6.5)^2] = 395\ \text{MPa}$, safely within the 420 MPa limit.

> [!example] Worked Example 2. Plunger spring by the design procedure (Classroom Problem 2)
> An indexing plunger needs a helical compression spring exerting 150 N installed and 400 N in operation over a working stroke of 25 mm. The spring must fit in a 34 mm bore, with squared and ground ends. Use ASTM A228 music wire, average service, $G = 79.3\ \text{GPa}$. Trial: $d = 4.0\ \text{mm}$, $D = 28\ \text{mm}$, for which $S_{ut} = 1740\ \text{MPa}$, $\tau_d = 730\ \text{MPa}$, $\tau_y = 1040\ \text{MPa}$. Find the rate and index, operating stress, active coils, lengths and solid stress, and buckling ratio. *(Mallare L07, slide 25)*
>
> **Basis.** $F_i = 150\ \text{N}$, $F_o = 400\ \text{N}$, $\Delta L = 25\ \text{mm}$, bore $= 34\ \text{mm}$, $d = 4.0\ \text{mm}$, $D = 28\ \text{mm}$, $G = 79\,300\ \text{MPa}$, 15 % clash allowance.
>
> **1. Spring rate**
>
> $k = \dfrac{F_o - F_i}{\Delta L} = \dfrac{400\ \text{N} - 150\ \text{N}}{25\ \text{mm}} = 10\ \text{N/mm}$
>
> **2. Spring index and Wahl factor**
>
> $C = \dfrac{D}{d} = \dfrac{28\ \text{mm}}{4\ \text{mm}} = 7$
>
> $K_W = \dfrac{4(7) - 1}{4(7) - 4} + \dfrac{0.615}{7} = 1.125 + 0.0879 = 1.2129$
>
> **3. Bore clearance check**
>
> $D_o = D + d = 32\ \text{mm} < 34\ \text{mm}$: fits with 1 mm radial clearance.
>
> **4. Operating stress**
>
> $\tau_o = K_W\,\dfrac{8F_oC}{\pi d^2} = (1.2129)\dfrac{8(400\ \text{N})(7)}{\pi(4\ \text{mm})^2} = 540.5\ \text{MPa}$
>
> $540.5\ \text{MPa} < \tau_d = 730\ \text{MPa}$: acceptable.
>
> **5. Active coils, total coils, and solid length**
>
> $n = \dfrac{Gd}{8C^3k} = \dfrac{(79\,300\ \text{N/mm}^2)(4\ \text{mm})}{8(7)^3(10\ \text{N/mm})} = 11.56$
>
> $n_t = n + 2 = 13.56$
>
> $L_S = n_t\,d = 13.56(4\ \text{mm}) = 54.2\ \text{mm}$
>
> **6. Deflections and lengths** (15 % clash allowance on $\delta_o$)
>
> $\delta_i = \dfrac{F_i}{k} = \dfrac{150\ \text{N}}{10\ \text{N/mm}} = 15\ \text{mm}$; $\delta_o = \dfrac{F_o}{k} = \dfrac{400\ \text{N}}{10\ \text{N/mm}} = 40\ \text{mm}$
>
> $L_F = L_S + 1.15\,\delta_o = 54.2 + 1.15(40) = 100.2\ \text{mm}$
>
> $L_i = L_F - \delta_i = 100.2 - 15 = 85.2\ \text{mm}$
>
> $L_o = L_F - \delta_o = 100.2 - 40 = 60.2\ \text{mm}$
>
> **7. Solid stress**
>
> $F_{\text{solid}} = k(L_F - L_S) = (10\ \text{N/mm})(100.2 - 54.2\ \text{mm}) = 460\ \text{N}$
>
> $\tau_s = \tau_o\,\dfrac{F_{\text{solid}}}{F_o} = 540.5\left(\dfrac{460}{400}\right) = 621.6\ \text{MPa} < \tau_y = 1040\ \text{MPa}$: can be closed solid without yielding.
>
> **8. Buckling ratio**
>
> $\dfrac{L_F}{D} = \dfrac{100.2\ \text{mm}}{28\ \text{mm}} = 3.58 < 4$: stable.
>
> > [!success] Answer
> > $k = 10\ \text{N/mm}$, $C = 7$; $\tau_o = 540.5\ \text{MPa}$ against 730 MPa; $n = 11.56$, $n_t = 13.56$; $L_S = 54.2$, $L_F = 100.2$, $L_i = 85.2$, $L_o = 60.2\ \text{mm}$; $\tau_s = 621.6\ \text{MPa}$ against 1040 MPa; $L_F/D = 3.58$. The trial wire is satisfactory.

> [!example] Worked Example 3. Ten-leaf truck spring (Classroom Problem 3)
> A semi-elliptic truck leaf spring carries a central axle load $2W = 50\ \text{kN}$ over an eye-to-eye span $2L_1 = 1000\ \text{mm}$, with a U-bolt band $l = 100\ \text{mm}$. The pack has 10 leaves: 2 full-length and 8 graduated, 90 mm wide. The permissible stress is 350 MPa and $E = 200\ \text{GPa}$. Find the leaf thickness without nipping, the deflection, the nip, and the center-bolt load. *(Mallare L07, slide 33)*
>
> **Basis.** $2W = 50\,000\ \text{N}$, $2L_1 = 1000\ \text{mm}$, $l = 100\ \text{mm}$, $n_F = 2$, $n_G = 8$, $n = 10$, $b = 90\ \text{mm}$, $\sigma_F = 350\ \text{MPa}$, $E = 200\,000\ \text{MPa}$.
>
> **1. End load, effective half-span, and leaf factor**
>
> $W = \dfrac{50\,000\ \text{N}}{2} = 25\,000\ \text{N}$
>
> $2L = 2L_1 - l = 1000 - 100 = 900\ \text{mm} \implies L = 450\ \text{mm}$
>
> $2n_G + 3n_F = 2(8) + 3(2) = 22$
>
> **2. Thickness**, from the full-length leaf stress
>
> $\sigma_F = \dfrac{18\,WL}{bt^2(2n_G + 3n_F)}$
>
> $t^2 = \dfrac{18(25\,000\ \text{N})(450\ \text{mm})}{(90\ \text{mm})(350\ \text{N/mm}^2)(22)} = 292.2\ \text{mm}^2$
>
> $t = 17.09\ \text{mm}$
>
> **3. Deflection**
>
> $\delta = \dfrac{12\,WL^3}{Ebt^3(2n_G + 3n_F)} = \dfrac{12(25\,000\ \text{N})(450\ \text{mm})^3}{(200\,000\ \text{N/mm}^2)(90\ \text{mm})(17.09\ \text{mm})^3(22)} = 13.82\ \text{mm}$
>
> **4. Nip**
>
> $C = \dfrac{2WL^3}{nEbt^3} = \dfrac{2(25\,000\ \text{N})(450\ \text{mm})^3}{(10)(200\,000\ \text{N/mm}^2)(90\ \text{mm})(17.09\ \text{mm})^3} = 5.07\ \text{mm}$
>
> **5. Center-bolt load**
>
> $W_b = \dfrac{2n_Fn_GW}{n(2n_G + 3n_F)} = \dfrac{2(2)(8)(25\,000\ \text{N})}{(10)(22)} = 3636\ \text{N}$
>
> > [!success] Answer
> > $t = 17.09\ \text{mm}$ (18 mm standard plate); $\delta = 13.82\ \text{mm}$; nip $= 5.07\ \text{mm}$; $W_b = 3636\ \text{N}$.

Without nipping, the graduated leaves work at $\tfrac{2}{3}(350) = 233\ \text{MPa}$. With nipping, all ten leaves carry $6WL/(nbt^2) = 6(25\,000)(450)/[(10)(90)(292.2)] = 257\ \text{MPa}$. That lower stress provides extra margin or allows thinner plates. Adopting a standard 18 mm plate lowers deflection to $11.84\ \text{mm}$, nip to $4.34\ \text{mm}$, and un-nipped full-length stress to $316\ \text{MPa}$, while the center-bolt load stays $3636\ \text{N}$.

> [!example] Worked Example 4. Impact loading on a helical compression spring (board-style, Llovido Section H.10)
> A 20 kg mass drops freely from a height $h = 150\ \text{mm}$ onto a vertical helical compression spring with $d = 12\ \text{mm}$, $D = 72\ \text{mm}$, $n = 10$ active coils, and $G = 80\ \text{GPa}$. Find the spring rate, maximum compression $\delta$, equivalent static force $F$, and maximum shear stress in the wire. *(Board-style example on Llovido, p. 37)*
>
> **Basis.** $W = mg = (20\ \text{kg})(9.81\ \text{m/s}^2) = 196.2\ \text{N}$, $h = 150\ \text{mm}$, $d = 12\ \text{mm}$, $D = 72\ \text{mm}$, $n = 10$, $G = 80\,000\ \text{MPa}$. Negligible spring mass and energy loss.
>
> **1. Spring rate**
>
> $k = \dfrac{Gd^4}{8D^3n} = \dfrac{(80\,000\ \text{N/mm}^2)(12\ \text{mm})^4}{8(72\ \text{mm})^3(10)} = 55.56\ \text{N/mm}$
>
> **2. Maximum compression from free-fall energy balance**
>
> $W(h + \delta) = \dfrac{1}{2}k\delta^2 \implies \dfrac{1}{2}(55.56)\delta^2 - 196.2\,\delta - 196.2(150) = 0$
>
> $27.78\,\delta^2 - 196.2\,\delta - 29\,430 = 0$
>
> $\delta = \dfrac{196.2 + \sqrt{(196.2)^2 + 4(27.78)(29\,430)}}{2(27.78)} = \dfrac{196.2 + 1819.0}{55.56} = 36.27\ \text{mm}$
>
> **3. Equivalent static force**
>
> $F = k\delta = (55.56\ \text{N/mm})(36.27\ \text{mm}) = 2015\ \text{N}$
>
> **4. Peak shear stress with Wahl factor**
>
> $C = \dfrac{D}{d} = \dfrac{72\ \text{mm}}{12\ \text{mm}} = 6$
>
> $K_W = \dfrac{4(6) - 1}{4(6) - 4} + \dfrac{0.615}{6} = 1.1500 + 0.1025 = 1.2525$
>
> $\tau_{\max} = K_W\,\dfrac{8FD}{\pi d^3} = (1.2525)\dfrac{8(2015\ \text{N})(72\ \text{mm})}{\pi(12\ \text{mm})^3} = 267.8\ \text{MPa}$
>
> > [!success] Answer
> > $k = 55.56\ \text{N/mm}$; $\delta = 36.27\ \text{mm}$; $F = 2015\ \text{N}$; $\tau_{\max} = 267.8\ \text{MPa}$.

Notice the dynamic amplification: a 196.2 N weight dropped from 150 mm produces a peak spring force of 2015 N, more than ten times its static weight.

> [!example] Worked Example 5. Helical spring under fluctuating load, Soderberg check (board-style)
> A helical valve spring with $d = 4\ \text{mm}$ and $D = 24\ \text{mm}$ carries an axial load fluctuating between $W_{\min} = 120\ \text{N}$ and $W_{\max} = 320\ \text{N}$. The wire has shear yield strength $\tau_y = 680\ \text{MPa}$ and reversed shear endurance limit $\tau_e = 360\ \text{MPa}$. Using Soderberg's criterion in shear ($K_S$ on mean stress, $K_W$ on variable stress), find the factor of safety. *(Board-style example bridging [[Variable Stresses and Fatigue]], Section 5.1)*
>
> **Basis.** $d = 4\ \text{mm}$, $D = 24\ \text{mm}$, $W_{\min} = 120\ \text{N}$, $W_{\max} = 320\ \text{N}$, $\tau_y = 680\ \text{MPa}$, $\tau_e = 360\ \text{MPa}$.
>
> **1. Spring index and stress factors**
>
> $C = \dfrac{D}{d} = \dfrac{24\ \text{mm}}{4\ \text{mm}} = 6$
>
> $K_S = 1 + \dfrac{1}{2(6)} = 1.0833$
>
> $K_W = \dfrac{4(6) - 1}{4(6) - 4} + \dfrac{0.615}{6} = 1.2525$
>
> **2. Mean and variable loads**
>
> $W_m = \dfrac{320 + 120}{2} = 220\ \text{N} \qquad W_v = \dfrac{320 - 120}{2} = 100\ \text{N}$
>
> **3. Mean and variable shear stresses**
>
> $\tau_m = K_S\,\dfrac{8W_m D}{\pi d^3} = (1.0833)\dfrac{8(220\ \text{N})(24\ \text{mm})}{\pi(4\ \text{mm})^3} = 227.6\ \text{MPa}$
>
> $\tau_v = K_W\,\dfrac{8W_v D}{\pi d^3} = (1.2525)\dfrac{8(100\ \text{N})(24\ \text{mm})}{\pi(4\ \text{mm})^3} = 119.6\ \text{MPa}$
>
> **4. Factor of safety by Soderberg's criterion**
>
> $\dfrac{1}{F.S.} = \dfrac{\tau_m}{\tau_y} + \dfrac{\tau_v}{\tau_e} = \dfrac{227.6\ \text{MPa}}{680\ \text{MPa}} + \dfrac{119.6\ \text{MPa}}{360\ \text{MPa}} = 0.3347 + 0.3322 = 0.6669$
>
> $F.S. = \dfrac{1}{0.6669} = 1.50$
>
> > [!success] Answer
> > $\tau_m = 227.6\ \text{MPa}$; $\tau_v = 119.6\ \text{MPa}$; $F.S. = 1.50$.

## 10. Self-checks

> [!question]- 1. A spring has $d = 5\ \text{mm}$, $D = 40\ \text{mm}$, 10 active coils, and $G = 80\ \text{GPa}$. Find its rate and the maximum shear stress under 300 N.
> > [!success]- Answer
> > $k = Gd^4/(8D^3n) = (80\,000)(625)/[8(64\,000)(10)] = 9.77\ \text{N/mm}$. $C = 8$; $K_W = 31/28 + 0.615/8 = 1.184$. $\tau = (1.184)(8)(300)(40)/[\pi(125)] = 289\ \text{MPa}$.

> [!question]- 2. Two springs of 20 N/mm and 30 N/mm are used first side by side and then end to end. Find the equivalent rate in each case.
> > [!success]- Answer
> > Parallel: $20 + 30 = 50\ \text{N/mm}$. Series: $1/k = 1/20 + 1/30$, so $k = 12\ \text{N/mm}$.

> [!question]- 3. Where in a helical compression spring is the stress highest, and why?
> > [!success]- Answer
> > At the inner surface of the coil. Torsional and direct shear stresses act in the same direction there, and wire curvature concentrates shear strain along the shorter inner fiber.

> [!question]- 4. A spring with squared and ground ends has 12 active coils of 4 mm wire. Find the total coils and solid length.
> > [!success]- Answer
> > $n_t = 12 + 2 = 14$; $L_S = n_t d = 14(4) = 56\ \text{mm}$.

> [!question]- 5. The wire diameter of a spring is increased by 10 % with everything else unchanged. What happens to the rate and to the stress under the same load?
> > [!success]- Answer
> > Rate increases by $1.1^4 = 1.464$ (46 % stiffer). Pure torsional stress $8WD/(\pi d^3)$ falls by $1/1.1^3$ to about 75 % of its original value, with a small additional change as $C$ and $K_W$ shift.

> [!question]- 6. Which elastic modulus appears in the deflection of a helical compression spring, and which in a helical torsion spring?
> > [!success]- Answer
> > Shear modulus $G$ for the helical compression spring (wire in torsion); Young's modulus $E$ for the helical torsion spring (wire in bending).

> [!question]- 7. A leaf spring has 3 full-length and 9 graduated leaves. What fraction of the load do the full-length leaves carry, and how do the stresses compare without nipping?
> > [!success]- Answer
> > $W_F/W = 3n_F/(2n_G + 3n_F) = 9/(18 + 9) = 1/3$. The full-length leaves are one quarter of the pack yet carry one third of the load; their stress is 1.5 times the graduated-leaf stress.

> [!question]- 8. Why are concentric springs wound in opposite hands?
> > [!success]- Answer
> > Winding one right-hand and the other left-hand prevents the coils of one spring from slipping between and locking with the coils of the other under deflection or side shift.

> [!question]- 9. A 10 kg cart moving at 2 m/s hits a horizontal buffer spring of rate $k = 25\ \text{N/mm}$. Find the maximum spring compression and peak impact force.
> > [!success]- Answer
> > Kinetic energy $E_k = \tfrac{1}{2}(10)(2)^2 = 20\ \text{J} = 20\,000\ \text{N}\cdot\text{mm}$. Equating to $\tfrac{1}{2}k\delta^2$: $20\,000 = \tfrac{1}{2}(25)\delta^2 \implies \delta = \sqrt{1600} = 40\ \text{mm}$. Peak force $F = k\delta = 25(40) = 1000\ \text{N}$.

> [!question]- 10. Why does Soderberg fatigue analysis of a helical spring apply $K_S$ to the mean shear stress and $K_W$ to the variable shear stress?
> > [!success]- Answer
> > Ductile spring wire yields locally to relieve steady curvature stress concentration, so only direct shear ($K_S$) multiplies $\tau_m$; cyclic crack growth responds to the full local peak, so both curvature and direct shear ($K_W$) multiply $\tau_v$.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Direct sizing of a helical compression spring**
- **Spot it:** Given axial load $W$, spring index $C$, permissible shear stress $\tau$, deflection $\delta$, and $G$.
- **3-Minute Steps:**
  1. Compute $K_W = (4C - 1)/(4C - 4) + 0.615/C$.
  2. Solve $d = \sqrt{K_W\,8WC/(\pi\tau)}$, round up to a standard wire size, and set $D = Cd$.
  3. Solve $n = Gd\delta/(8WC^3)$ (round up if asked for integer coils), add dead coils for $n_t$, then compute $L_S = n_t d$ and $L_F = L_S + 1.15\delta$.
- **Traps & conventions:** Keep $W$ in N, dimensions in mm, and $G, \tau$ in MPa ($1\ \text{GPa} = 1000\ \text{MPa}$). Use $n$ for deflection and $n_t$ for solid length.
- **Sanity check:** $K_W$ lies between 1.10 and 1.40 for $C = 5$ to 12; $L_F/D \le 4$ for unguided stability.

**Pattern 2. Plunger or valve spring check (two loads + stroke)**
- **Spot it:** Given installed force $F_i$, operating force $F_o$, stroke $\Delta L$, and trial $d, D$ (plus bore diameter).
- **3-Minute Steps:**
  1. Rate $k = (F_o - F_i)/\Delta L$.
  2. Check fit ($D_o = D + d < D_{\text{bore}}$) and operating stress $\tau_o = K_W\,8F_o C/(\pi d^2) \le \tau_d$.
  3. Active coils $n = Gd/(8C^3 k)$, then $L_S = (n + 2)d$, $\delta_o = F_o/k$, $L_F = L_S + 1.15\delta_o$.
  4. Solid force $F_{\text{solid}} = k(L_F - L_S)$ and solid stress $\tau_s = \tau_o(F_{\text{solid}}/F_o) \le \tau_y$.
- **Traps & conventions:** Use the *change* in load $(F_o - F_i)$ divided by the *working stroke* $\Delta L$ for $k$, while $\delta_o = F_o/k$ is measured from free length $L_F$.
- **Sanity check:** $L_F > L_i > L_o > L_S$ strictly, and $\tau_s > \tau_o$.

**Pattern 3. Impact or energy absorption on a helical spring**
- **Spot it:** Keywords "dropped from height $h$", "buffer spring", "stops a moving mass $m$ at speed $v$".
- **3-Minute Steps:**
  1. Compute $k = Gd^4/(8D^3n)$ in N/mm.
  2. Convert energy to $\text{N}\cdot\text{mm}$ ($1\ \text{J} = 1000\ \text{N}\cdot\text{mm}$). For free fall, solve $\tfrac{1}{2}k\delta^2 - W\delta - Wh = 0$; for horizontal impact, solve $\delta = \sqrt{mv^2\times 1000/k}$ (with $m$ in kg, $v$ in m/s, $k$ in N/mm).
  3. Equivalent static force $F = k\delta$, then $\tau_{\max} = K_W\,8FD/(\pi d^3)$.
- **Traps & conventions:** Never omit $\delta$ in $W(h+\delta)$, and watch the factor of 1000 between J ($\text{N}\cdot\text{m}$) and $\text{N}\cdot\text{mm}$.
- **Sanity check:** Equivalent static force $F$ for a drop height $h > 0$ is always greater than $2W$.

**Pattern 4. Series, parallel, and concentric nested springs**
- **Spot it:** Two springs side by side, stacked end to end, or one nested inside another.
- **3-Minute Steps:**
  1. Parallel: $k_{eq} = k_1 + k_2$, loads split as $W_1/W_2 = k_1/k_2$.
  2. Series: $k_{eq} = k_1 k_2/(k_1 + k_2)$, deflections split as $\delta_1/\delta_2 = k_2/k_1$.
  3. Concentric (equal $\tau, C, L_F, G$): $W_1/W_2 = d_1^2/d_2^2$ with $W_1 + W_2 = W_{\text{total}}$.
- **Traps & conventions:** Do not invert the electrical resistor rule: parallel springs add directly, series springs add reciprocally.
- **Sanity check:** $k_{\text{parallel}} > \max(k_1, k_2)$ and $k_{\text{series}} < \min(k_1, k_2)$.

**Pattern 5. Fluctuating load fatigue check (Soderberg in shear)**
- **Spot it:** Load cycles from $W_{\min}$ to $W_{\max}$; given $\tau_y$ and $\tau_e$, asking for $F.S.$ or wire diameter.
- **3-Minute Steps:**
  1. $W_m = (W_{\max} + W_{\min})/2$ and $W_v = (W_{\max} - W_{\min})/2$.
  2. Compute $K_S = 1 + 1/(2C)$ and $K_W = (4C-1)/(4C-4) + 0.615/C$.
  3. $\tau_m = K_S\,8W_m D/(\pi d^3)$ and $\tau_v = K_W\,8W_v D/(\pi d^3)$.
  4. $1/F.S. = \tau_m/\tau_y + \tau_v/\tau_e$.
- **Traps & conventions:** Check whether the problem gives $\tau_e$ directly (reversed shear endurance limit) or gives $\sigma_e$ and expects a shear conversion from [[Variable Stresses and Fatigue]].
- **Sanity check:** Since $W_{\min} \ge 0$ for compression springs, $W_m \ge W_v$ always.

**Pattern 6. Semi-elliptic leaf spring and nipping**
- **Spot it:** Central axle load $2W$, eye-to-eye span $2L_1$, U-bolt width $l$, full-length leaves $n_F$, graduated leaves $n_G$.
- **3-Minute Steps:**
  1. Halve the central load ($W = W_{\text{total}}/2$) and compute half effective span $L = (2L_1 - l)/2$.
  2. Compute $q = 2n_G + 3n_F$ and total leaves $n = n_F + n_G$.
  3. Thickness without nipping: $t = \sqrt{18WL/(b\,\sigma_F\,q)}$; deflection $\delta = 12WL^3/(Ebt^3 q)$.
  4. If nipping is asked: $C = 2WL^3/(nEbt^3)$, $W_b = 2n_F n_G W/(nq)$, equalized stress $\sigma = 6WL/(nbt^2)$.
- **Traps & conventions:** Forgetting to halve the central load or forgetting to subtract $l$ before halving $2L_1$ doubles the stress error.
- **Sanity check:** Equalized stress with nipping $\sigma$ is always smaller than un-nipped $\sigma_F$ and larger than un-nipped $\sigma_G$.

## Appendix A. Formula sheet

**Helical compression springs** ($d$ = wire diameter, $D$ = mean coil diameter, $n$ = active coils, $n_t$ = total coils, $G$ = shear modulus, $W$ = axial load)

| Quantity | Formula | Units |
|---|---|---|
| Mean coil diameter | $D = (D_o + D_i)/2 = D_o - d = D_i + d$ | mm |
| Spring index | $C = D/d$ | dimensionless |
| Direct shear factor | $K_S = 1 + 1/(2C)$ | dimensionless |
| Wahl stress factor | $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C}$ | dimensionless |
| Maximum shear stress | $\tau = K_W\,\dfrac{8WD}{\pi d^3} = K_W\,\dfrac{8WC}{\pi d^2}$ | MPa |
| Axial deflection | $\delta = \dfrac{8WD^3n}{Gd^4} = \dfrac{8WC^3n}{Gd}$ | mm |
| Spring rate | $k = \dfrac{W}{\delta} = \dfrac{Gd^4}{8D^3n} = \dfrac{Gd}{8C^3n}$ | N/mm |
| Elastic strain energy | $U = \tfrac{1}{2}W\delta = \tfrac{1}{2}k\delta^2$ | $\text{N}\cdot\text{mm}$ |
| Free-fall impact balance | $W(h + \delta) = \tfrac{1}{2}F\delta = \tfrac{1}{2}k\delta^2$ | $\text{N}\cdot\text{mm}$ |
| Moving-mass buffer impact | $\tfrac{1}{2}mv^2 = \tfrac{1}{2}F\delta = \tfrac{1}{2}k\delta^2$ | J |
| Squared and ground ends | $n_t = n + 2$; $L_S = n_td$; $p = (L_F - 2d)/n$ | mm |
| Free length (15 % clash) | $L_F = L_S + 1.15\,\delta_{\max}$ | mm |
| Buckling criterion | $L_F \le 4D$; $W_{cr} = kK_BL_F$ | N |
| Fluctuating load (Soderberg) | $\dfrac{1}{F.S.} = \dfrac{\tau_m}{\tau_y} + \dfrac{\tau_v}{\tau_e}$, with $\tau_m = K_S\dfrac{8W_m D}{\pi d^3}$, $\tau_v = K_W\dfrac{8W_v D}{\pi d^3}$ | dimensionless |
| Surge natural frequency | $f_n = \dfrac{d}{2\pi D^2 n}\sqrt{\dfrac{G}{2\rho}}$ | Hz |
| Parallel rate | $k_{eq} = k_1 + k_2$ | N/mm |
| Series rate | $1/k_{eq} = 1/k_1 + 1/k_2$ | N/mm |
| Concentric load sharing | $W_1/W_2 = d_1^2/d_2^2$ (equal $\tau, C, L_F, G$) | dimensionless |

**Extension and helical torsion springs**

| Quantity | Formula | Units |
|---|---|---|
| Extension spring load | $W = W_i + k\delta$ | N |
| Extension hook Section A | $\sigma_A = K_A\dfrac{16WD}{\pi d^3} + \dfrac{4W}{\pi d^2}$, $K_A = \dfrac{4C_1^2 - C_1 - 1}{4C_1(C_1 - 1)}$ | MPa |
| Extension hook Section B | $\tau_B = K_B\dfrac{8WD}{\pi d^3}$, $K_B = \dfrac{4C_2 - 1}{4C_2 - 4}$ | MPa |
| Torsion spring bending stress | $\sigma_b = K_i\,\dfrac{32M}{\pi d^3}$, $K_i = \dfrac{4C^2 - C - 1}{4C(C - 1)}$ | MPa |
| Torsion spring deflection | $\theta = \dfrac{64MDn}{Ed^4}$ | rad |

**Laminated leaf springs** ($W$ = end load, half the central load $2W$; $L$ = effective half-span; $n = n_F + n_G$)

| Quantity | Formula | Units |
|---|---|---|
| Effective span | $2L = 2L_1 - l$ | mm |
| Full-length leaf stress | $\sigma_F = \dfrac{18WL}{bt^2(2n_G + 3n_F)}$ | MPa |
| Graduated leaf stress | $\sigma_G = \dfrac{12WL}{bt^2(2n_G + 3n_F)}$ | MPa |
| Deflection | $\delta = \dfrac{12WL^3}{Ebt^3(2n_G + 3n_F)}$ | mm |
| Nip (initial gap) | $C = \dfrac{2WL^3}{nEbt^3}$ | mm |
| Center-bolt clamping load | $W_b = \dfrac{2n_Fn_GW}{n(2n_G + 3n_F)}$ | N |
| Equalized stress with nipping | $\sigma = \dfrac{6WL}{nbt^2}$ | MPa |

## Appendix B. Board traps

1. **Mean versus outside diameter.** $D$ in every helical formula is the mean coil diameter ($D = D_o - d = D_i + d$), never the outside diameter.
2. **What $K_W$ multiplies.** Multiply $K_W$ by the pure torsional stress $8WD/(\pi d^3)$ rather than adding direct shear a second time.
3. **Two forms of torsional stress.** $8WC/(\pi d^2)$ and $8WD/(\pi d^3)$ are identical; use the $C$ form when solving for $d$.
4. **Active versus total coils.** Deflection and rate use active coils $n$; solid length uses total coils $n_t$.
5. **Squared and ground ends.** This standard finish adds 2 dead coils: $n_t = n + 2$ and $L_S = n_t d$.
6. **Rounding coils.** Round the calculated active coils $n$ up, then recompute the actual rate $k$ and deflection $\delta_{\max}$.
7. **Clash allowance.** Add 10 to 15 % of maximum deflection to the free length ($L_F = L_S + 1.15\,\delta_{\max}$).
8. **Stress state and modulus.** Compression springs are in torsion (use $G$); helical torsion springs are in bending (use $E$).
9. **Wire diameter sensitivity.** Rate scales as $d^4$ and $1/D^3$, so a small wire change strongly alters stiffness.
10. **Heat treatment and rate.** Heat treatment raises allowable stress without changing $G$ or spring rate $k$.
11. **Series versus parallel.** Parallel adds rates directly; series adds reciprocals.
12. **Impact drop height.** Include the spring deflection $\delta$ in the vertical drop: $W(h + \delta) = \tfrac{1}{2}k\delta^2$.
13. **Fluctuating stress factors.** In ductile spring fatigue (Khurmi), $K_S$ multiplies mean shear stress $\tau_m$ and $K_W$ multiplies variable shear stress $\tau_v$.
14. **Closely coiled limit.** Standard torsion-only helical formulas assume a closely coiled helix angle $\alpha < 10^\circ$.
15. **Leaf spring half-load and half-span.** $W$ is half the central axle load ($2W$), and $L$ is half the effective span after subtracting the U-bolt clamp width $l$.
16. **Leaf stress constants.** Remember **18** for $\sigma_F$, **12** for $\sigma_G$, and **12** for deflection $\delta$; full-length leaves carry 50 % higher stress without nipping.
17. **Master leaf count.** $n_F$ includes the master leaf.
18. **Spring index limits.** Below $C = 4$ the wire cracks during winding; above $C = 12$ the coils tangle and buckle.

## Appendix C. Source index

**Mallare, Lesson 07 Design of Mechanical Springs**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Lecture overview | not used (outline) |
| 3 | Functions of springs | 1.1 |
| 4 to 5 | Classification and types | 1.2 |
| 6 to 9 | Four applications | 1.3 |
| 10 | Terminology and geometry | 2 |
| 11 | Spring index selection | 2.1 |
| 12 to 13 | Torsion and direct shear; shear stress factor | 3.1 |
| 14 to 15 | Wahl factor | 3.2 |
| 16 | Deflection and stiffness | 4 |
| 17 to 18 | End configurations and formulas | 5.1 |
| 19 | Lengths and clash allowance | 5.2 |
| 20 | Buckling | 5.3 |
| 21 | Spring materials | 6.1 |
| 22 | Wire size effect and design stress | 6.1 |
| 23 | Design procedure | 6.3 |
| 24 | Classroom Problem 1 | Worked Example 1 |
| 25 | Classroom Problem 2 | Worked Example 2 |
| 26 | Series and parallel springs | 7.1 |
| 27 | Concentric springs | 7.2 |
| 28 | Extension springs | 7.3 |
| 29 | Torsion springs | 7.4 |
| 30 | Leaf spring construction | 8.1 |
| 31 | Leaf spring stress and deflection | 8.2 |
| 32 | Nipping | 8.3 |
| 33 | Classroom Problem 3 | Worked Example 3 |
| 34 | End slide | not used (title) |

**Agerico U. Llovido, PME, Machine Design Reviewer, Section H: Spring**

| Page | Content | Section |
|---|---|---|
| 31 | Definition, applications, closely coiled ($\alpha < 10^\circ$) vs. open-coiled, conical & volute | 1.1, 1.2, 2 |
| 32 | Torsion springs (helical vs. spiral), leaf springs | 1.2 |
| 33 | Disc springs, cold-formed ($d < 10$ mm) vs. hot-formed, service classes | 1.2, 6.1 |
| 34 | Spring terms, spring index, spring rate, inactive vs. active coils | 2, 4, 5.1 |
| 35 | End connections table | 5.1 |
| 36 | Wahl equation and stress factors | 3.2 |
| 37 | Deflection, impact load (free fall), moving-body impact, energy, series and parallel | 4, 4.1, 7.1 |

**Added schematic figures (`.webp` in `Images/`)**

| File | Description | Data / source basis |
|---|---|---|
| `14.7-24-impact-and-fatigue-spring-loading.webp` | Free-fall impact energy schematic and Soderberg shear diagram | Llovido p. 37; Worked Example 5 |
| `14.7-25-worked-examples-schematics.webp` | Plunger spring operating lengths (WE 2) and 10-leaf truck spring span (WE 3) | Mallare L07, slides 25 and 33 |

[^plain-ground]: The two slides do not agree on plain and ground ends. Slide 17 gives $n_t = n + 1$; the table on slide 18 gives "$n + 1$ (or $n$)" with solid length "$nd$ (or $(n + 1)d$)". The two textbooks the lecture follows use different conventions for this end type. The table here reproduces slide 18. For squared and ground ends, the type used in all three classroom problems, both agree. *(Mallare L07, slides 17 and 18)*

[^p1-rounding]: The lecture gives this problem without a solution or a wire-size table. The values after the wire diameter depend on the standard size adopted. With the exact $d = 6.303\ \text{mm}$: $D = 31.5\ \text{mm}$, $n = 13.24$. With a 6.5 mm wire and $n = 14$, as here, the rate is 39.0 N/mm instead of the 40 N/mm that 1000 N over 25 mm implies. If the free length is computed with the specified 25 mm instead of the actual 25.64 mm, $L_F = 104 + 28.75 = 132.75\ \text{mm}$ and $p = 8.55\ \text{mm}$. *(Mallare L07, slide 24)*
