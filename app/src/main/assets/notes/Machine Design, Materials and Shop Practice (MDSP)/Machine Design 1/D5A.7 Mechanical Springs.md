---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Springs"
subtopic:
  - Functions and types of springs
  - Helical spring terminology
  - Stress and the Wahl factor
  - Deflection and stiffness
  - End types, lengths and buckling
  - Spring materials and design procedure
  - Springs in series and parallel; concentric springs
  - Extension and torsion springs
  - Leaf springs and nipping
concepts:
  - spring index
  - Wahl stress factor
  - spring rate
  - active and total coils
  - solid length and free length
  - clash allowance
  - full-length and graduated leaves
  - nipping
sources:
  - "Mallare, Lesson 07 Design of Mechanical Springs, slides 1-34"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
---
# Mechanical Springs

> [!abstract] Overview
> - **Section 1** covers what springs do, the families of springs, and four applications.
> - **Section 2** gives the geometry of a helical spring and the choice of spring index.
> - **Section 3** derives the stress in the wire and the Wahl factor.
> - **Section 4** gives deflection and stiffness.
> - **Section 5** covers end types, the four lengths, clash allowance and buckling.
> - **Section 6** covers materials, design stresses and the design procedure.
> - **Section 7** covers springs in series and parallel, concentric springs, and extension and torsion springs.
> - **Section 8** covers leaf springs: stress, deflection and nipping.
> - **Section 9** works the three classroom design problems, which the lecture states without solutions.

**Sources.** Mallare, *Design of Mechanical Springs*, 34 slides, cited as *(Mallare L07, slide n)*. The lecture follows Khurmi Chapter 23 and Mott Chapter 19.

**How to read this pack.** For helical springs two formulas do nearly all the work: the stress $\tau = K_W\,8WC/(\pi d^2)$ fixes the wire diameter, and the deflection $\delta = 8WC^3n/(Gd)$ fixes the number of coils. Everything in Section 5 then follows by counting coils. For leaf springs the two corresponding formulas are in Section 8.

**Assumed background.** Torsion of a round bar and strain energy from [[D5A.1 Introduction to Machine Design]]. The question-bank note is [[Springs]].

## 1. Functions and types

### 1.1 What springs are for

**A spring stores elastic strain energy to control force and motion.** *(Mallare L07, slide 3)*

| Function | Examples |
|---|---|
| **Cushion impact and shock** | Vehicle suspension springs, railway buffers |
| **Store and release energy** | Clocks, circuit breakers, recoil mechanisms; $U = \tfrac{1}{2}W\delta$ |
| **Apply a controlled force** | Cam followers, clutches, brakes, relief valves |
| **Measure force** | Spring balances, dynamometers; $k = W/\delta$ |

### 1.2 Families of springs

| Spring | Load | Primary stress | Typical application |
|---|---|---|---|
| **Helical compression** | Axial push | Torsional shear + direct shear | Coil struts, engine valves, relief valves |
| **Helical extension** | Axial pull | Torsional shear; bending at the hooks | Garage doors, trampolines, brake return |
| **Helical torsion** | Torque about the coil axis | **Bending** | Door hinges, mouse traps |
| **Conical and volute** | Axial push | Torsional shear, variable rate | Rail buffers; coils telescope into one another |
| **Laminated leaf** | Transverse | **Bending** | Trucks, trailers, railway bogies |
| **Disc (Belleville)** | High axial load | Compression + bending | Clutches, bolted joints; high load in small space |

*(Mallare L07, slides 4 and 5)*

![[14.7-02-helical-compression-spring.png|340]]
*Helical compression spring: round wire coiled into a helix with ground ends. Slide 5.*

**The wire of a helical compression or extension spring is in torsion; the wire of a helical torsion spring is in bending.** The name of the spring describes the load on the spring, not the stress in the wire.

### 1.3 Four applications

| Case | Duty | Design focus | Material and finish |
|---|---|---|---|
| **Engine valve spring** | Over 3000 cycles per minute, hot oil to 180 °C; keeps the valve on the cam | Torsional overstress at the inner coil; valve float at high speed | Shot-peened chrome-vanadium (ASTM A231) or chrome-silicon (A401); squared and ground ends |
| **MacPherson strut spring** | Carries the corner weight; absorbs road shock | Ride comfort against coil clearance; corrosion | Hot-wound oil-tempered alloy steel, coated; $C = 6$ to 8 |
| **Boiler safety relief valve spring** | Holds steam up to 540 °C until blow-off | **Thermal relaxation** (loss of preload) and lateral buckling | High-temperature alloy steel; squared and ground ends |
| **Truck leaf spring** | 50 to 150 kN axle loads; acts as spring **and** as the beam locating the axle | Equal stress in full-length and graduated leaves | Silico-manganese spring steel, pre-stressed by nipping |

*(Mallare L07, slides 6 to 9)*

![[14.7-03-engine-valve-spring.png|300]]
*Valve springs on an engine cylinder head (case 1). Slide 6.*

![[14.7-04-suspension-strut.png|300]]
*MacPherson strut: the coil spring carries the corner weight of the car (case 2). Slide 7.*

![[14.7-05-spring-loaded-safety-valve.png|300]]
*Spring-loaded safety valve: the spring preload sets the opening pressure (case 3). Slide 8.*

![[14.7-06-truck-leaf-spring.png|360]]
*Multi-leaf truck spring (case 4). Slide 9.*

## 2. Geometry of a helical spring

| Term | Symbol | Definition |
|---|---|---|
| **Wire diameter** | $d$ | Diameter of the wire |
| **Mean coil diameter** | $D$ | $D = \dfrac{D_o + D_i}{2} = D_o - d = D_i + d$ |
| **Spring index** | $C$ | $C = D/d$; measures how tightly the wire is coiled |
| **Free length** | $L_F$ | Length with no load |
| **Solid length (height)** | $L_S$ | Length when all coils touch |
| **Pitch** | $p$ | Centre-to-centre distance of adjacent coils, unloaded |
| **Coil (helix) angle** | $\alpha$ | $\tan\alpha = p/(\pi D)$ |
| **Active coils** | $n$ | Coils that deflect |
| **Total coils** | $n_t$ | Active coils plus the inactive end coils |

*(Mallare L07, slide 10)*

![[14.7-07-helical-spring-dimensions.png|360]]
*Helical spring dimensions: wire diameter d, mean diameter D, pitch p, free length L_F and coil angle α. Slide 10.*

> [!tip] Quick fact
> $D$ is the mean coil diameter, not the outside diameter: $D = D_o - d$.

### 2.1 Choosing the spring index

| Spring index | Consequence |
|---|---|
| **Below 4** | Too tight to wind; the wire cracks on the arbor; severe stress at the inner curvature |
| **4 to 12** | Usual range. 4 to 5 for compact clutch and valve springs; 6 to 12 for general machinery and suspension |
| **Above 12** | Too loose; coils tangle, diameter tolerance is poor, the spring buckles easily |

**Design rule: aim for $C$ between 6 and 10** when space allows. *(Mallare L07, slide 11)*

![[14.7-08-spring-index-ranges.png|400]]
*Wire bent to spring indexes of 4-5, 6-12, 13-15 and 16-25: below 4 the wire is hard to coil. Slide 11.*

> [!tip] Quick fact
> Aim for a spring index $C$ between 6 and 10. Below 4 the spring cannot be wound; above 12 it buckles and tangles.

## 3. Stress in the wire

### 3.1 Torsion and direct shear

![[14.7-09-spring-free-body.png|480]]
*Cutting the coil: the axial load W acts at radius D/2, giving a twisting moment T = W·D/2 and a direct shear force W on the wire section. Slide 12.*

The axial load $W$ acts along the centre line of the coil, at a distance $D/2$ from the centre of the wire. Cutting the wire shows two actions on the cross-section. *(Mallare L07, slides 12 and 13)*

| Action | Stress |
|---|---|
| **Twisting moment** $T = W D/2$ | $\tau_1 = \dfrac{16T}{\pi d^3} = \dfrac{8WD}{\pi d^3}$, zero at the wire centre, maximum at its surface |
| **Direct shear force** $W$ | $\tau_2 = \dfrac{4W}{\pi d^2}$, uniform over the section |

**At the inner side of the coil the two stresses act in the same direction and add.** At the outer side they oppose.

![[14.7-10-stress-superposition-across-wire.png|420]]
*Torsional shear (linear across the wire) plus direct shear (uniform) gives the peak at the inner fibre. Slide 13.*

$$\tau_{max} = \tau_1 + \tau_2 = \frac{8WD}{\pi d^3}\left(1 + \frac{1}{2C}\right) = K_S\,\frac{8WD}{\pi d^3}$$

> [!info] Shear stress factor
> $K_S = 1 + \dfrac{1}{2C}$ accounts for the direct shear only.
>
> *(Mallare L07, slide 13)*

> [!tip] Quick fact
> At the inner side of the coil the torsional and direct shear stresses add. $8WC/(\pi d^2)$ and $8WD/(\pi d^3)$ are the same quantity.

### 3.2 The Wahl factor

Coiling the wire makes the inner fibre shorter than the outer one. For the same angle of twist the shear strain, and so the stress, is concentrated at the inside of the coil. *(Mallare L07, slide 14)*

> [!info] Wahl stress factor
> The **Wahl factor** $K_W$ accounts for both the direct shear and the curvature of the wire.
>
> Formula: $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C}$
>
> It is the product of the direct shear factor and a curvature factor: $K_W = K_S \times K_C$.
>
> *(Mallare L07, slide 14)*

> [!info] Maximum shear stress in a helical spring
> $\tau_{max} = K_W\,\dfrac{8WD}{\pi d^3} = K_W\,\dfrac{8WC}{\pi d^2}$
>
> *(Mallare L07, slide 14)*

![[14.7-01-wahl-factor-versus-spring-index.png|500]]
*Wahl factor and direct shear factor against spring index, computed from the two formulas above.*

| $C$ | $K_W$ | $K_S$ | Comment |
|---|---|---|---|
| 3 | 1.580 | 1.167 | 58 % above the pure torsion stress; hard to wind without cracking |
| 6 | 1.253 | 1.083 | Curvature adds about 16 % beyond direct shear |
| 10 | 1.145 | 1.050 | Mild stress concentration, but the spring is more prone to buckling |

*(Mallare L07, slide 15)*

**Yielding and permanent set begin at the inner surface of the active coils.** *(Mallare L07, slide 14)*

> [!tip] Quick fact
> The Wahl factor multiplies the torsional stress $8WD/(\pi d^3)$, not the direct shear. Yielding begins at the inner surface of the active coils.

## 4. Deflection and stiffness

The $n$ active coils, unwrapped, are a torsion bar of length $l = \pi D n$ carrying the torque $WD/2$. Its angle of twist is $\theta = Tl/(JG)$, and the axial deflection is that angle times the coil radius. *(Mallare L07, slide 16)*

$$\delta = \theta\,\frac{D}{2} = \frac{(WD/2)(\pi Dn)}{(\pi d^4/32)\,G}\cdot\frac{D}{2} = \frac{8WD^3n}{Gd^4} = \frac{8WC^3n}{Gd}$$

> [!info] Spring rate (stiffness)
> The **spring rate** is the load per unit deflection.
>
> Formula: $k = \dfrac{W}{\delta} = \dfrac{Gd^4}{8D^3n} = \dfrac{Gd}{8C^3n}$
>
> Units: N/mm.
>
> *(Mallare L07, slide 16)*

![[14.7-22-load-against-deflection.png|440]]
*Load against deflection for a helical spring: a straight line through the origin whose slope is the spring rate $k = Gd^4/(8D^3n)$. Drawn from the formula on slide 16.*

- **Stiffness varies with $d^4$.** A 10 % larger wire makes the spring 46 % stiffer ($1.10^4 = 1.464$).
- **Stiffness varies inversely with $D^3$ and with $n$.** A larger coil or more coils gives a softer spring.
- **$G$ is about 79.3 to 84 GPa for carbon steels and 69 GPa for stainless steel. Heat treatment does not change $G$**, so it changes the strength of a spring but not its rate.

> [!tip] Quick fact
> Rate goes with $d^4$ and with $1/D^3$: a 10 % larger wire makes the spring 46 % stiffer.
> Heat treatment does not change $G$ or the rate.

## 5. Ends, lengths and buckling

### 5.1 End types

| Type of end | Total coils $n_t$ | Solid length $L_S$ | Free length $L_F$ | Pitch $p$ |
|---|---|---|---|---|
| **Plain** | $n$ | $(n + 1)d$ | $pn + d$ | $(L_F - d)/n$ |
| **Plain and ground** | $n + 1$ (or $n$) | $nd$ (or $(n + 1)d$) | $p(n + 1)$ | $L_F/(n + 1)$ |
| **Squared (closed)** | $n + 2$ | $(n + 3)d$ | $pn + 3d$ | $(L_F - 3d)/n$ |
| **Squared and ground** | $n + 2$ | $(n + 2)d = n_t d$ | $pn + 2d$ | $(L_F - 2d)/n$ |

*(Mallare L07, slides 17 and 18)*[^plain-ground]

![[14.7-12-compression-spring-end-types.png|400]]
*Compression spring ends: plain, plain and ground, squared, squared and ground. Slide 17.*

- **Plain ends:** the helix runs to the wire tip; cheapest; the spring tilts under load.
- **Plain and ground:** ends ground flat; seats better.
- **Squared:** the end turn is closed to zero pitch; not ground.
- **Squared and ground:** the end turn is closed and ground flat; the best alignment. **Recommended for all important springs.** Each squared end is one inactive coil, so $n_t = n + 2$.

> [!tip] Quick fact
> Squared and ground ends add two inactive coils: $n_t = n + 2$.

### 5.2 The four lengths

| Length | Meaning |
|---|---|
| **Free length $L_F$** | Unloaded |
| **Installed length $L_i$** | After the assembly preload $F_i$ is applied |
| **Operating length $L_o$** | Shortest working length, under the maximum service force $F_o$; working stroke $\Delta L = L_i - L_o$ |
| **Solid length $L_S$** | All coils touching |

*(Mallare L07, slide 19)*

![[14.7-13-spring-lengths.png|400]]
*The four lengths: free length, pre-load (installed) length L1, loaded height L2 and solid height. Slide 19.*

> [!info] Clash allowance
> The **clash allowance** is the gap kept between the operating length and the solid length so that the coils never strike one another: **10 to 15 % of the maximum deflection**.
>
> Formula, with 15 %: $L_F = L_S + \delta_{max} + 0.15\,\delta_{max} = L_S + 1.15\,\delta_{max}$
>
> *(Mallare L07, slide 19)*

> [!tip] Quick fact
> Deflection uses the active coils $n$; solid length uses the total coils $n_t$.
> Clash allowance is 10 to 15 % of the maximum deflection, added to the free length.

### 5.3 Buckling

**A compression spring whose free length exceeds about four times its mean diameter buckles sideways**, in the manner of a slender column. *(Mallare L07, slide 20)*

![[14.7-14-buckling-end-conditions.png|400]]
*End conditions for buckling: fixed-fixed (squared and ground ends) and guided (hinged) ends. Slide 20.*

![[14.7-15-buckling-chart.png|420]]
*Buckling limit against slenderness L_F/D for fixed-fixed (squared and ground) and hinged (plain) ends; the slide leaves the vertical axis unlabelled (in the usual form of this chart it is the critical deflection over the free length). The fixed-fixed spring tolerates more. Slide 20.*

- **Rule:** $L_F \le 4D$.
- **Critical load:** $W_{cr} = k\,K_B\,L_F$, where the buckling factor $K_B$ depends on $L_F/D$ and on how the ends are held.
- **Remedies:** increase $D$; guide the spring on a rod or inside a bore; or use nested springs.

> [!tip] Quick fact
> A compression spring buckles when its free length exceeds about four times its mean diameter.

## 6. Materials and design procedure

### 6.1 Materials

| Material | $G$, GPa | $E$, GPa | Maximum temperature | Use |
|---|---|---|---|---|
| **Hard-drawn wire** (ASTM A227) | 79.3 | 196 | 120 °C | Low cost; general static duty |
| **Music wire** (ASTM A228) | 81.7 | 200 | 120 °C | **Highest tensile strength**, small wire ($d < 6$ mm) |
| **Oil-tempered** (ASTM A229) | 79.3 | 196 | 180 °C | General purpose, medium and large coils |
| **Chrome-vanadium** (ASTM A231) | 79.3 | 203 | 220 °C | Shock and impact: engine valves, aircraft |
| **Chrome-silicon** (ASTM A401) | 79.3 | 203 | 245 °C | High stress, impact, elevated temperature |
| **Stainless 302** (ASTM A313) | 69.0 | 193 | 260 °C | Corrosion resistance |

*(Mallare L07, slide 21)*

**Fine wire is stronger than thick bar of the same material.** Cold drawing refines the grain, so the ultimate strength rises as the wire diameter falls. *(Mallare L07, slide 22)*

![[14.7-16-tensile-strength-versus-wire-size.png|420]]
*Ultimate tensile strength falls as the wire diameter grows (music wire, chrome-vanadium, hard-drawn). Slide 22.*

| Service | Design shear stress |
|---|---|
| Light | $0.50\,S_{ut}$ |
| Average | $0.42\,S_{ut}$ |
| Severe | $0.35\,S_{ut}$ |
| Static yield limit in shear | 0.60 to 0.70 $S_{ut}$ |

*(Mallare L07, slide 22)*

> [!tip] Quick fact
> Fine wire is stronger than thick bar of the same material.

### 6.2 Procedure

Because the allowable stress depends on the wire size, the general method tries a wire size and checks it. *(Mallare L07, slide 23)*

1. **Define** the loads $F_i$ and $F_o$, the stroke, and the space available.
2. **Select a material and a trial wire diameter**; find the design stress $\tau_d$.
3. **Compute $C$ and $K_W$.**
4. **Check the operating stress** $\tau_o = K_W\,8F_oC/(\pi d^2) \le \tau_d$; otherwise return to step 2.
5. **Compute the active coils** from the rate $k = (F_o - F_i)/\delta$: $n = Gd/(8C^3k)$.
6. **Lengths and solid stress:** find $n_t$, $L_S$, $L_o$, $L_i$, $L_F$; check that the stress at solid length does not exceed the yield stress in shear.
7. **Check buckling:** $L_F/D \le 4$.

**When the permissible stress and the spring index are given outright, the wire diameter is solved directly in one pass**, as in Worked Example 1.

> [!tip] Quick fact
> Round the number of coils up, then recompute the rate.

## 7. Compound and special springs

### 7.1 Series and parallel

| | **Parallel** | **Series** |
|---|---|---|
| Shared quantity | Deflection: $\delta = \delta_1 = \delta_2$ | Load: $W = W_1 = W_2$ |
| Added quantity | Load: $W = W_1 + W_2$ | Deflection: $\delta = \delta_1 + \delta_2$ |
| Equivalent rate | $k_{eq} = k_1 + k_2$ | $\dfrac{1}{k_{eq}} = \dfrac{1}{k_1} + \dfrac{1}{k_2}$ |
| Example | Railway bolster nests, concentric valve springs | Dual-rate coilover: soft spring stacked on a stiff one |

*(Mallare L07, slide 26)*

**Parallel springs are stiffer than either one; series springs are softer than either one.**

![[14.7-23-springs-in-series-and-parallel.png|480]]
*Springs in parallel share the deflection and add their loads, so $k_{eq} = k_1 + k_2$; springs in series share the load and add their deflections, so $1/k_{eq} = 1/k_1 + 1/k_2$. Drawn from the table of slide 26.*

> [!tip] Quick fact
> Parallel adds rates; series adds reciprocals. Parallel springs are stiffer than either one, series springs softer.

### 7.2 Concentric springs

One spring is placed inside another to carry more load in the same outside diameter and to give redundancy if one breaks. *(Mallare L07, slide 27)*

- **The two are wound in opposite hands**, one right-hand and one left-hand, so that the coils cannot lock together.
- For the **same material, free length, stress and spring index** ($D_1/d_1 = D_2/d_2$), the load is shared in proportion to the squares of the wire diameters: $\dfrac{W_1}{W_2} = \dfrac{d_1^2}{d_2^2}$

![[14.7-17-nested-concentric-springs.png|420]]
*Nested (concentric) springs, wound in opposite hands. Slide 27.*

This follows from $\tau = K_W\,8WC/(\pi d^2)$: with $\tau$, $C$ and $K_W$ equal for both, $W$ is proportional to $d^2$.

> [!tip] Quick fact
> Concentric springs are wound in opposite hands so the coils cannot lock together.

### 7.3 Helical extension springs

- **Initial tension $W_i$:** the coils are wound tight against one another, so the spring does not begin to extend until the pull exceeds $W_i$. Then $W = W_i + k\delta$.
- **The hooks are the weak points**, at two sections *(Mallare L07, slide 28)*:

| Section | Where | Stress |
|---|---|---|
| **A** | Where the end loop bends up from the body, radius $r_1$ | Bending plus axial tension: $\sigma_A = K_A\,\dfrac{16WD}{\pi d^3} + \dfrac{4W}{\pi d^2}$, $K_A = \dfrac{4C_1^2 - C_1 - 1}{4C_1(C_1 - 1)}$, $C_1 = \dfrac{2r_1}{d}$ |
| **B** | Where the hook turns out of the plane of the coil, radius $r_2$ | Torsion: $\tau_B = K_B\,\dfrac{8WD}{\pi d^3}$, $K_B = \dfrac{4C_2 - 1}{4C_2 - 4}$, $C_2 = \dfrac{2r_2}{d}$ |

![[14.7-18-extension-spring-hook-sections.png|420]]
*Extension spring with end hooks: section A (bending, where the loop bends up) and section B (torsion, where the hook leaves the coil). Slide 28.*

> [!tip] Quick fact
> An extension spring does not extend until the pull exceeds its initial tension: $W = W_i + k\delta$. The hooks are the weak points.

### 7.4 Helical torsion springs

A torque $M = P\,r$ about the coil axis bends the wire. *(Mallare L07, slide 29)*

![[14.7-19-helical-torsion-spring.png|360]]
*Helical torsion spring: the load P at arm r gives the moment M about the coil axis. Slide 29.*

| Quantity | Formula |
|---|---|
| Bending stress | $\sigma_b = K_i\,\dfrac{32M}{\pi d^3}$ |
| Inner curvature factor | $K_i = \dfrac{4C^2 - C - 1}{4C(C - 1)}$ |
| Angular deflection | $\theta = \dfrac{64\,M\,D\,n}{E\,d^4}$ radians |

- The load should **wind the coil up** (close it), not unwind it.
- The coil diameter shrinks as it winds, so the arbor inside needs clearance.
- **The modulus is $E$, not $G$**, because the wire is in bending.

> [!tip] Quick fact
> A compression spring is in torsion and uses $G$; a torsion spring is in bending and uses $E$.

## 8. Leaf springs

### 8.1 Construction

A semi-elliptic leaf spring is a stack of plates that acts as a beam of nearly uniform strength. *(Mallare L07, slide 30)*

| Part | Description |
|---|---|
| **Master leaf** | The top, longest leaf, with an **eye** rolled at each end; eye-to-eye span $2L_1$ |
| **Camber** | The initial arch of the spring |
| **Full-length leaves** | Extra leaves as long as the master leaf; number $n_F$ (including the master leaf) |
| **Graduated leaves** | Progressively shorter leaves below; number $n_G$ |
| **Central clamp (U-bolts)** | Clamps the pack to the axle seat over a band of width $l$ |
| **Rebound clips** | Keep the leaves in line and share the rebound load |
| **Shackle** | A swinging link at one eye that lets the spring lengthen as it flattens |

![[14.7-20-leaf-spring-parts.png|480]]
*Semi-elliptic leaf spring: eyes, master leaf, camber, central clamp, graduated leaves, rebound clip, span 2L. Slide 30.*

**Effective length.** The clamped band does not bend, so

$$2L = 2L_1 - l$$

and the spring is treated as **two cantilevers of length $L$**, each carrying $W$ at its end, where $2W$ is the central load. The total number of leaves is $n = n_F + n_G$, and the maximum bending moment is $M = WL$.

> [!tip] Quick fact
> $n_F$, the number of full-length leaves, includes the master leaf.

### 8.2 Stress and deflection without nipping

The full-length leaves act as a rectangular cantilever, deflecting $\delta = \dfrac{4W_FL^3}{n_FEbt^3}$. The graduated leaves act as a triangular plate of uniform strength, deflecting $\delta = \dfrac{6W_GL^3}{n_GEbt^3}$. **Both groups are clamped together and deflect equally**, which fixes how the load divides. *(Mallare L07, slide 31)*

| Quantity | Formula |
|---|---|
| Load on full-length leaves | $W_F = \dfrac{3n_F}{2n_G + 3n_F}\,W$ |
| Load on graduated leaves | $W_G = \dfrac{2n_G}{2n_G + 3n_F}\,W$ |
| **Stress in full-length leaves** | $\sigma_F = \dfrac{18\,WL}{bt^2(2n_G + 3n_F)}$ |
| **Stress in graduated leaves** | $\sigma_G = \dfrac{12\,WL}{bt^2(2n_G + 3n_F)}$ |
| **Deflection** | $\delta = \dfrac{12\,WL^3}{Ebt^3(2n_G + 3n_F)}$ |

$b$ is the leaf width and $t$ the leaf thickness.

**The full-length leaves carry 50 % more stress than the graduated leaves:** $\sigma_F = 1.5\,\sigma_G$. They are the stiffer group, so for the same deflection they take more than their share. When $\sigma_F$ is at the permissible stress, the graduated leaves work at only two thirds of it.

> [!tip] Quick fact
> The full-length leaves carry 50 % more stress than the graduated leaves: $\sigma_F = 1.5\,\sigma_G$.
> $W$ is half the central load, and $L$ is half the effective span.

### 8.3 Nipping

> [!info] Nipping
> **Nipping** is the pre-stressing of a leaf spring by giving the full-length leaves a **larger radius of curvature** than the graduated leaves, so that a gap, the **nip**, exists between them before the centre bolt is tightened. Tightening the bolt closes the gap and stresses the full-length leaves opposite to the service load, so that **under load all leaves reach the same stress**.
>
> *(Mallare L07, slide 32)*

![[14.7-21-leaf-spring-nip.png|360]]
*Nipping: the full-length leaf has a larger radius R1 than the graduated leaf R2, leaving a gap C at the end before clamping. Slide 32.*

| Quantity | Formula |
|---|---|
| Initial gap (nip) | $C = \dfrac{2WL^3}{nEbt^3}$ |
| Load on the centre bolt to close the nip | $W_b = \dfrac{2n_Fn_GW}{n(2n_G + 3n_F)}$ |
| Equalized stress in all leaves | $\sigma = \dfrac{6WL}{nbt^2}$ |

*(Mallare L07, slide 32)*

## 9. Worked examples

> [!example] Worked Example 1. Helical compression spring, direct method (Classroom Problem 1)
> Design a helical compression spring for a maximum axial load of 1000 N and a deflection of 25 mm, with a spring index of 5. The maximum permissible shear stress is 420 MPa and $G = 84\ \text{kN/mm}^2$. Assume squared and ground ends with 15 % clash allowance. Find the Wahl factor and wire size; the coil diameters; the active and total coils; the solid length, free length and pitch; and the buckling ratio. *(Mallare L07, slide 24)*
>
> **Wahl factor**
>
> $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C} = \dfrac{4(5) - 1}{4(5) - 4} + \dfrac{0.615}{5} = 1.1875 + 0.123 = 1.3105$
>
> **Wire diameter**, from $\tau = K_W\,\dfrac{8WC}{\pi d^2}$
>
> $d^2 = \dfrac{K_W\,8WC}{\pi\tau} = \dfrac{(1.3105)(8)(1000)(5)}{\pi(420)} = 39.73\ \text{mm}^2$
>
> $d = 6.30\ \text{mm}$; adopt $d = 6.5\ \text{mm}$
>
> **Coil diameters**
>
> $D = Cd = 5(6.5) = 32.5\ \text{mm}$
>
> $D_o = D + d = 39\ \text{mm}$; $D_i = D - d = 26\ \text{mm}$
>
> **Active coils**, from $\delta = \dfrac{8WC^3n}{Gd}$
>
> $n = \dfrac{Gd\,\delta}{8WC^3} = \dfrac{(84\,000)(6.5)(25)}{8(1000)(5)^3} = 13.65$; adopt $n = 14$
>
> **Total coils**, squared and ground ends
>
> $n_t = n + 2 = 16$
>
> **Rate and actual deflection** with 14 coils
>
> $k = \dfrac{Gd}{8C^3n} = \dfrac{(84\,000)(6.5)}{8(125)(14)} = 39.0\ \text{N/mm}$
>
> $\delta_{max} = \dfrac{W}{k} = \dfrac{1000}{39.0} = 25.64\ \text{mm}$
>
> **Solid length**
>
> $L_S = n_t\,d = 16(6.5) = 104\ \text{mm}$
>
> **Free length**
>
> $L_F = L_S + 1.15\,\delta_{max} = 104 + 1.15(25.64) = 133.5\ \text{mm}$
>
> **Pitch**
>
> $p = \dfrac{L_F - 2d}{n} = \dfrac{133.5 - 13}{14} = 8.61\ \text{mm}$
>
> **Buckling ratio**
>
> $\dfrac{L_F}{D} = \dfrac{133.5}{32.5} = 4.11$
>
> > [!success] Answer
> > $K_W = 1.3105$; $d = 6.30\ \text{mm}$, use 6.5 mm; $D = 32.5$, $D_o = 39$, $D_i = 26\ \text{mm}$; $n = 14$, $n_t = 16$; $L_S = 104\ \text{mm}$, $L_F = 133.5\ \text{mm}$, $p = 8.61\ \text{mm}$; $L_F/D = 4.11$, just over 4, so the spring should be guided.[^p1-rounding]

With the 6.5 mm wire the actual stress at 1000 N is $1.3105(8)(1000)(5)/[\pi(6.5)^2] = 395\ \text{MPa}$, inside the 420 MPa limit.

> [!example] Worked Example 2. Plunger spring by the design procedure (Classroom Problem 2)
> An indexing plunger needs a helical compression spring exerting 150 N installed and 400 N in operation over a working stroke of 25 mm. The spring must fit in a 34 mm bore, with squared and ground ends. Use ASTM A228 music wire, average service, $G = 79.3\ \text{GPa}$. Trial: $d = 4.0\ \text{mm}$, $D = 28\ \text{mm}$, for which $S_{ut} = 1740\ \text{MPa}$, $\tau_d = 730\ \text{MPa}$, $\tau_y = 1040\ \text{MPa}$. Find the rate and index; the operating stress; the active coils; the lengths and solid stress; and the buckling ratio. *(Mallare L07, slide 25)*
>
> **Rate**
>
> $k = \dfrac{F_o - F_i}{\Delta L} = \dfrac{400 - 150}{25} = 10\ \text{N/mm}$
>
> **Spring index and Wahl factor**
>
> $C = \dfrac{D}{d} = \dfrac{28}{4} = 7$
>
> $K_W = \dfrac{4(7) - 1}{4(7) - 4} + \dfrac{0.615}{7} = 1.125 + 0.0879 = 1.2129$
>
> **Fit in the bore**
>
> $D_o = D + d = 32\ \text{mm} < 34\ \text{mm}$: fits, with 1 mm radial clearance.
>
> **Operating stress**
>
> $\tau_o = K_W\,\dfrac{8F_oC}{\pi d^2} = (1.2129)\dfrac{8(400)(7)}{\pi(4)^2} = 540.5\ \text{MPa}$
>
> $540.5\ \text{MPa} < \tau_d = 730\ \text{MPa}$: acceptable.
>
> **Active coils**
>
> $n = \dfrac{Gd}{8C^3k} = \dfrac{(79\,300)(4)}{8(7)^3(10)} = 11.56$
>
> **Total coils and solid length**
>
> $n_t = n + 2 = 13.56$
>
> $L_S = n_t\,d = 13.56(4) = 54.2\ \text{mm}$
>
> **Deflections from free length**
>
> $\delta_i = \dfrac{F_i}{k} = \dfrac{150}{10} = 15\ \text{mm}$; $\delta_o = \dfrac{F_o}{k} = \dfrac{400}{10} = 40\ \text{mm}$
>
> **Lengths**, with 15 % clash allowance on $\delta_o$
>
> $L_F = L_S + 1.15\,\delta_o = 54.2 + 1.15(40) = 100.2\ \text{mm}$
>
> $L_i = L_F - \delta_i = 100.2 - 15 = 85.2\ \text{mm}$
>
> $L_o = L_F - \delta_o = 100.2 - 40 = 60.2\ \text{mm}$
>
> **Stress at solid length**
>
> $F_{solid} = k(L_F - L_S) = 10(100.2 - 54.2) = 460\ \text{N}$
>
> $\tau_s = \tau_o\,\dfrac{F_{solid}}{F_o} = 540.5\left(\dfrac{460}{400}\right) = 621.6\ \text{MPa}$
>
> $621.6\ \text{MPa} < \tau_y = 1040\ \text{MPa}$: the spring can be closed solid without yielding.
>
> **Buckling ratio**
>
> $\dfrac{L_F}{D} = \dfrac{100.2}{28} = 3.58 < 4$: stable.
>
> > [!success] Answer
> > $k = 10\ \text{N/mm}$, $C = 7$; $\tau_o = 540.5\ \text{MPa}$ against 730 MPa; $n = 11.56$, $n_t = 13.56$; $L_S = 54.2$, $L_F = 100.2$, $L_i = 85.2$, $L_o = 60.2\ \text{mm}$; $\tau_s = 621.6\ \text{MPa}$ against 1040 MPa; $L_F/D = 3.58$. The trial wire is satisfactory.

> [!example] Worked Example 3. Ten-leaf truck spring (Classroom Problem 3)
> A semi-elliptic truck leaf spring carries a central axle load $2W = 50\ \text{kN}$ over an eye-to-eye span $2L_1 = 1000\ \text{mm}$, with a U-bolt band $l = 100\ \text{mm}$. The pack has 10 leaves, 2 full-length and 8 graduated, 90 mm wide. The permissible stress is 350 MPa and $E = 200\ \text{GPa}$. Find the leaf thickness (without nipping), the deflection, the nip, and the centre-bolt load. *(Mallare L07, slide 33)*
>
> **Load and effective length**
>
> $W = \dfrac{50\,000}{2} = 25\,000\ \text{N}$
>
> $2L = 2L_1 - l = 1000 - 100 = 900\ \text{mm}$, so $L = 450\ \text{mm}$
>
> $2n_G + 3n_F = 2(8) + 3(2) = 22$
>
> **Thickness**, from the stress in the full-length leaves
>
> $\sigma_F = \dfrac{18\,WL}{bt^2(2n_G + 3n_F)}$
>
> $t^2 = \dfrac{18(25\,000)(450)}{(90)(350)(22)} = 292.2\ \text{mm}^2$
>
> $t = 17.09\ \text{mm}$
>
> **Deflection**
>
> $\delta = \dfrac{12\,WL^3}{Ebt^3(2n_G + 3n_F)} = \dfrac{12(25\,000)(450)^3}{(200\,000)(90)(17.09)^3(22)} = 13.82\ \text{mm}$
>
> **Nip**
>
> $C = \dfrac{2WL^3}{nEbt^3} = \dfrac{2(25\,000)(450)^3}{(10)(200\,000)(90)(17.09)^3} = 5.07\ \text{mm}$
>
> **Centre-bolt load**
>
> $W_b = \dfrac{2n_Fn_GW}{n(2n_G + 3n_F)} = \dfrac{2(2)(8)(25\,000)}{(10)(22)} = 3636\ \text{N}$
>
> > [!success] Answer
> > $t = 17.09\ \text{mm}$ (18 mm as a standard plate); $\delta = 13.82\ \text{mm}$; nip $= 5.07\ \text{mm}$; $W_b = 3636\ \text{N}$.

Without nipping, the graduated leaves of this spring work at $\tfrac{2}{3}(350) = 233\ \text{MPa}$. With the nip, all ten leaves carry $6WL/(nbt^2) = 6(25\,000)(450)/[(10)(90)(292.2)] = 257\ \text{MPa}$, so the same pack has margin, or could be made thinner. If the 18 mm plate is used, the values become $\delta = 11.84\ \text{mm}$, nip $= 4.34\ \text{mm}$ and $\sigma_F = 316\ \text{MPa}$; the bolt load is unchanged.

## 10. Self-checks

> [!question]- 1. A spring has $d = 5\ \text{mm}$, $D = 40\ \text{mm}$, 10 active coils and $G = 80\ \text{GPa}$. Find its rate, and the maximum shear stress under 300 N.
> > [!success]- Answer
> > $k = Gd^4/(8D^3n) = (80\,000)(625)/[8(64\,000)(10)] = 9.77\ \text{N/mm}$. $C = 8$; $K_W = 31/28 + 0.615/8 = 1.184$. $\tau = (1.184)(8)(300)(40)/[\pi(125)] = 289\ \text{MPa}$.

> [!question]- 2. Two springs of 20 N/mm and 30 N/mm are used first side by side and then end to end. Find the equivalent rate in each case.
> > [!success]- Answer
> > Parallel: $20 + 30 = 50\ \text{N/mm}$. Series: $1/k = 1/20 + 1/30$, so $k = 12\ \text{N/mm}$.

> [!question]- 3. Where in a helical compression spring is the stress highest, and why?
> > [!success]- Answer
> > At the inner surface of the coil. The torsional and direct shear stresses act in the same direction there, and the curvature of the wire concentrates the shear strain on the shorter inner fibre.

> [!question]- 4. A spring with squared and ground ends has 12 active coils of 4 mm wire. Find the total coils and the solid length.
> > [!success]- Answer
> > $n_t = 12 + 2 = 14$; $L_S = n_t d = 14(4) = 56\ \text{mm}$.

> [!question]- 5. The wire diameter of a spring is increased by 10 % with everything else unchanged. What happens to the rate, and to the stress under the same load?
> > [!success]- Answer
> > Rate: up by $1.1^4 = 1.464$, 46 % stiffer. The torsional stress $8WD/(\pi d^3)$ falls by $1.1^3 = 1.331$, to about 75 % of its former value, with a small further change because $C$ and $K_W$ change.

> [!question]- 6. Which modulus appears in the deflection of a helical compression spring, and which in a helical torsion spring?
> > [!success]- Answer
> > $G$ for the compression spring, whose wire is twisted. $E$ for the torsion spring, whose wire is bent.

> [!question]- 7. A leaf spring has 3 full-length and 9 graduated leaves. What fraction of the load do the full-length leaves carry, and how do the stresses compare without nipping?
> > [!success]- Answer
> > $W_F/W = 3n_F/(2n_G + 3n_F) = 9/(18 + 9) = 1/3$. The full-length leaves are a quarter of the pack but carry a third of the load; their stress is 1.5 times that of the graduated leaves.

> [!question]- 8. Why are concentric springs wound in opposite hands?
> > [!success]- Answer
> > So that the coils of one cannot slip between and lock with the coils of the other when the springs deflect or shift sideways.

## Appendix A. Formula sheet

**Helical compression springs**

| Quantity | Formula |
|---|---|
| Spring index | $C = D/d$ |
| Direct shear factor | $K_S = 1 + 1/(2C)$ |
| Wahl factor | $K_W = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C}$ |
| Maximum shear stress | $\tau = K_W\,\dfrac{8WD}{\pi d^3} = K_W\,\dfrac{8WC}{\pi d^2}$ |
| Deflection | $\delta = \dfrac{8WD^3n}{Gd^4} = \dfrac{8WC^3n}{Gd}$ |
| Rate | $k = \dfrac{Gd^4}{8D^3n} = \dfrac{Gd}{8C^3n}$ |
| Energy stored | $U = \tfrac{1}{2}W\delta$ |
| Squared and ground ends | $n_t = n + 2$; $L_S = n_td$; $p = (L_F - 2d)/n$ |
| Free length, 15 % clash | $L_F = L_S + 1.15\,\delta_{max}$ |
| Buckling | $L_F \le 4D$; $W_{cr} = kK_BL_F$ |
| Parallel | $k_{eq} = k_1 + k_2$ |
| Series | $1/k_{eq} = 1/k_1 + 1/k_2$ |
| Concentric, equal stress and index | $W_1/W_2 = d_1^2/d_2^2$ |

**Extension and torsion springs**

| Quantity | Formula |
|---|---|
| Extension spring load | $W = W_i + k\delta$ |
| Torsion spring stress | $\sigma_b = K_i\,\dfrac{32M}{\pi d^3}$, $K_i = \dfrac{4C^2 - C - 1}{4C(C - 1)}$ |
| Torsion spring deflection | $\theta = \dfrac{64MDn}{Ed^4}$ rad |

**Leaf springs** ($W$ = load at each end, half the central load)

| Quantity | Formula |
|---|---|
| Effective length | $2L = 2L_1 - l$ |
| Full-length leaf stress | $\sigma_F = \dfrac{18WL}{bt^2(2n_G + 3n_F)}$ |
| Graduated leaf stress | $\sigma_G = \dfrac{12WL}{bt^2(2n_G + 3n_F)}$ |
| Deflection | $\delta = \dfrac{12WL^3}{Ebt^3(2n_G + 3n_F)}$ |
| Nip | $C = \dfrac{2WL^3}{nEbt^3}$ |
| Bolt load | $W_b = \dfrac{2n_Fn_GW}{n(2n_G + 3n_F)}$ |
| Stress with nipping | $\sigma = \dfrac{6WL}{nbt^2}$ |

## Appendix B. Board traps

1. **$D$ is the mean coil diameter**, not the outside diameter: $D = D_o - d$.
2. **The Wahl factor multiplies the torsional stress $8WD/(\pi d^3)$**, not the direct shear.
3. **$8WC/(\pi d^2)$ and $8WD/(\pi d^3)$ are the same quantity.** Use whichever matches the data.
4. **Deflection uses the active coils $n$; solid length uses the total coils $n_t$.**
5. **Squared and ground ends add two coils.**
6. **Round the number of coils up, then recompute the rate.**
7. **Clash allowance is 15 % of the deflection, added to the free length.**
8. **A compression spring is in torsion; a torsion spring is in bending** and uses $E$.
9. **Rate goes with $d^4$ and with $1/D^3$.**
10. **Heat treatment does not change $G$ or the rate.**
11. **Parallel adds rates; series adds reciprocals.**
12. **In a leaf spring $W$ is half the central load** and $L$ is half the effective span, after deducting the clamped band.
13. **$\sigma_F$ has 18, $\sigma_G$ has 12, the deflection has 12.**
14. **The full-length leaves are the more highly stressed**, by 50 %, unless the spring is nipped.
15. **$n_F$ includes the master leaf.**
16. **Spring index below 4 cannot be wound; above 12 buckles and tangles.**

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
| 23 | Design procedure | 6.2 |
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

[^plain-ground]: The two slides do not agree on plain and ground ends. Slide 17 gives $n_t = n + 1$; the table on slide 18 gives "$n + 1$ (or $n$)" with solid length "$nd$ (or $(n + 1)d$)". The two textbooks the lecture follows use different conventions for this end type. The table here reproduces slide 18. For squared and ground ends, the type used in all three problems, both agree. *(Mallare L07, slides 17 and 18)*

[^p1-rounding]: The lecture gives this problem without a solution or a wire-size table. The values after the wire diameter depend on the standard size adopted. With the exact $d = 6.303\ \text{mm}$: $D = 31.5\ \text{mm}$, $n = 13.24$. With a 6.5 mm wire and $n = 14$, as here, the rate is 39.0 N/mm instead of the 40 N/mm that 1000 N over 25 mm implies. If the free length is computed with the specified 25 mm instead of the actual 25.64 mm, $L_F = 104 + 28.75 = 132.75\ \text{mm}$ and $p = 8.55\ \text{mm}$. *(Mallare L07, slide 24)*
