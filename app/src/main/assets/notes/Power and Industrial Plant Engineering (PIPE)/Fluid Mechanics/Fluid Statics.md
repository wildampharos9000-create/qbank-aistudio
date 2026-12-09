---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Fluid statics & pressure"
subtopic:
  - Manometers & pressure measurement
  - Pressure-depth relations
  - Hydrostatic force & buoyancy
  - Hydrostatic pressure
  - Rigid-Body Motion of Fluids
concepts:
  - Pascal's law, hydraulic press
  - Pressure variation with depth, dp/dz = -gamma, layered fluids
  - Atmosphere, barometer, altitude from pressure
  - Absolute, gauge and vacuum pressure
  - Piezometer, U-tube, differential and inclined manometers
  - Force and center of pressure on horizontal, vertical and inclined plane surfaces
  - Gates, hinges, dams, pressure prism
  - Horizontal and vertical force on curved surfaces
  - Archimedes' principle, apparent weight, floating bodies
  - Center of buoyancy, metacenter, metacentric height, stability
  - Rigid-body translation, tilted free surface
  - Forced vortex, paraboloid, rotating containers
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), Ch. 2 Fluid Statics (chapter-level citation; page numbers not checked)"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 3 Pressure and Fluid Statics (chapter-level citation; page numbers not checked)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics, pp. 17-31 and 65-68 (Philippine reviewer deck)"
status: unread
board-subject: PIPE
tags:
  - fluid-mechanics
  - reading-pack
  - hydrostatics
  - manometers
  - buoyancy
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Properties and Fundamentals]]"
  - "[[Foundations of Integration]]"
---

# Fluid Statics

> [!abstract] Overview
> - **Sections 1 and 2:** Pascal's law and the hydraulic press; the hydrostatic equation $dp/dz=-\gamma$, pressure in layered liquids, the atmosphere and the trapped-air problems.
> - **Section 3:** absolute, gauge and vacuum pressure, the barometer, and the unit conversions the board mixes in one problem (kPa, psi, mm Hg, m of water, kg/cm$^2$).
> - **Section 4:** manometers: piezometer, U-tube, differential, inclined, with a single walking rule that settles every one of them.
> - **Section 5:** force and center of pressure on plane surfaces (horizontal, vertical, inclined), pressure prisms, gates with hinges and latches, layered liquids on a wall, dams.
> - **Section 6:** horizontal and vertical components of force on curved surfaces.
> - **Sections 7 and 8:** buoyancy, floating and submerged bodies, apparent weight, and stability by the metacentric height.
> - **Section 9:** rigid-body motion: linear acceleration with a tilted free surface, and rotation as a forced vortex.
> - **Worked examples:** 24 examples with every number recomputed in Python; the Solving Guide gives 11 board patterns.

**Sources.** Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021), Chapter 2, and Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*, Chapter 3, as the standard textbook theory, cited by chapter. Philippine board practice and the local choice of problems come from the *PIPE Reviewer, Day 5 lesson* (cited *(PIPE Reviewer p. n)* with the page of the deck). Worked examples are built on these relations with fresh numbers; the reviewer's own problems are cited for the method they test.

**How to read this pack.** Sections 1 to 4 deal with pressure at a point and are short calculations. Sections 5 and 6 deal with the force that pressure produces on a surface and are the longest part of the pack. Sections 7 and 8 treat the force on a body. Section 9 changes the assumption that the fluid is at rest in an inertial frame. Every problem in the topic reduces to one of three steps: **find the pressure at a depth**, **integrate the pressure over an area**, or **apply a rigid-body acceleration to the same two steps**.

**Assumed background.** Density, specific weight and specific gravity ([[Fluid Properties and Fundamentals]]); equilibrium of forces and moments, centroids and area moments of inertia ([[Equilibrium of Rigid Bodies]], [[Centroids, Center of Gravity, and Moments of Inertia]]). The physics-level treatment is in [[Fluid Mechanics (Physics Level)]]; the short whole-course version built on ALCO problems is [[Fluid Statics, Flow and Pipe Losses]]. Fluid in motion starts with [[Fluid Kinematics, Bernoulli, Energy and Momentum]]; dimensional analysis follows in [[Dimensional Analysis and Similitude]]; the use of hydrostatic head in pumps and pipes continues in [[Pipe Flow, Losses and Networks]].

**Constants.** $g=9.81$ m/s$^2$, water $\rho=1000$ kg/m$^3$, $\gamma_w=9.81$ kN/m$^3$, and standard atmosphere $101.325$ kPa unless a problem says otherwise. Boards also use 9.807 and 9.8; the difference is 0.03 % and 0.1 %, below the spacing of most choices, but see Appendix B on closely spaced choices.

---

## 1. Pressure at a point and Pascal's law

A **fluid at rest** cannot carry a shear stress, because any shear would make it deform continuously, which is the definition of a fluid. The only stress that can act on a surface in a static fluid is therefore **normal**, and compressive. Its magnitude per unit area is the **pressure**,

$$p=\frac{F_n}{A}\qquad[\text{N/m}^2=\text{Pa}]$$

> [!info] Pressure
> **Pressure** is the compressive normal force per unit area exerted by a fluid on a surface, or on an imaginary surface inside the fluid. It is a scalar: the same number acts on a surface of any orientation through the point.
>
> Formula: $p=dF_n/dA$
>
> Units: Pa (N/m$^2$); 1 kPa = 1 kN/m$^2$; 1 bar = 100 kPa; psi = lbf/in$^2$ (1 psi = 6.895 kPa).
>
> *(Hibbeler Ch. 2; Cengel and Cimbala Ch. 3)*

### 1.1 Why pressure has no direction

Isolate a small wedge of fluid with two faces at right angles and a third inclined at angle $\theta$, of unit width. The inclined face has area $A$; its horizontal and vertical projections are $A\sin\theta$ and $A\cos\theta$. With pressures $p_x$, $p_z$ and $p_\theta$ on the three faces, balance of forces gives

$$p_xA\sin\theta=p_\theta A\sin\theta,\qquad p_zA\cos\theta=p_\theta A\cos\theta+\rho g\,(\text{wedge volume})$$

The wedge volume is of the order of $\Delta x\,\Delta z$, which shrinks faster than the face areas as the wedge shrinks to a point. In the limit $p_x=p_z=p_\theta$. The result is **Pascal's law**: at any point in a fluid at rest the pressure is the same in all directions. The same argument holds in an accelerating fluid with no shear, which is why Section 9 can reuse it.

> [!tip] Quick fact
> - **Pascal's law:** the pressure at a point in a static fluid is the same in every direction. *(PIPE Reviewer p. 17)*
> - A pressure applied to a confined static fluid is transmitted undiminished to every point of the fluid and to the walls. The hydrostatic variation with depth (Section 2) is added on top of it.
> - Pressure acts **normal** to a surface. Force from pressure on a surface is therefore perpendicular to that surface, which is why curved surfaces (Section 6) are resolved by components.

### 1.2 The hydraulic press and jack

Two pistons of areas $A_1$ (small) and $A_2$ (large) on one confined fluid carry the same pressure when they are at the same level, so

$$p=\frac{F_1}{A_1}=\frac{F_2}{A_2}\quad\Rightarrow\quad F_2=F_1\frac{A_2}{A_1}=F_1\left(\frac{D_2}{D_1}\right)^2$$

The ratio $A_2/A_1$ is the **ideal mechanical advantage** *(PIPE Reviewer p. 17)*. No energy is created: the fluid volume that leaves the small cylinder enters the large one, so $A_1s_1=A_2s_2$ and the work $F_1s_1=F_2s_2$. The large piston moves by the small stroke divided by the area ratio.

![[3.2-01-pascal-hydraulic-press.png|520]]
*Fig. 1. Hydraulic press. One pressure acts on both pistons; the force is multiplied by $A_2/A_1$ and the stroke is divided by the same ratio.*

> [!example] Worked Example 1. Hydraulic jack and press (board-style, built on Section 1.2)
> (a) A garage jack lifts a 14.7 kN load on a 250 mm piston. The pump piston is 30 mm in diameter. What force must the handle mechanism put on the pump piston? (b) A press has pistons of 50 mm and 400 mm diameter. A force of 300 N acts on the small piston through a stroke of 320 mm. Find the force on the large piston and its movement.
>
> **Basis:** pistons at the same level; no friction; incompressible fluid.
>
> **(a)** $F_1=F_2\left(\dfrac{D_1}{D_2}\right)^2=14\,700\left(\dfrac{30}{250}\right)^2=14\,700(0.0144)=211.7\ \text{N}$
>
> **(b)** $\dfrac{A_2}{A_1}=\left(\dfrac{400}{50}\right)^2=64$
>
> $F_2=300(64)=19\,200\ \text{N}$
>
> $s_2=\dfrac{s_1}{64}=\dfrac{320}{64}=5.0\ \text{mm}$
>
> Check on work: $300(0.320)=96$ J and $19\,200(0.005)=96$ J.
>
> > [!success] Answer
> > (a) 211.7 N. (b) 19.2 kN on the large piston, which moves 5 mm.

---

## 2. Pressure variation with depth

### 2.1 The hydrostatic equation

Take a vertical fluid column of cross-section $dA$ and height $dz$, $z$ measured upward. The vertical forces are the pressure below, $p\,dA$ upward, the pressure above, $(p+dp)\,dA$ downward, and the weight $\rho g\,dA\,dz$ downward. Equilibrium gives

$$\frac{dp}{dz}=-\rho g=-\gamma$$

Pressure falls as $z$ rises and, in a static fluid, **does not vary horizontally**: every point at the same level in the same connected fluid has the same pressure. For a liquid of constant density, integrate from the free surface down a depth $h$:

$$\boxed{p=p_0+\gamma h=p_0+\rho g h}$$

where $p_0$ is the pressure at the free surface (zero gauge if open to the atmosphere). The quantity $h=p/\gamma$ is the **pressure head**, the height of a column of the liquid that would give the same pressure.

> [!tip] Quick fact
> - **Pressure depends on depth and fluid only**, not on the shape of the vessel or the amount of liquid (the hydrostatic paradox). *(Cengel and Cimbala Ch. 3)*
> - Water: 9.81 kPa per metre of depth, so about **1 atm per 10.33 m**. Seawater (SG 1.03): 10.1 kPa/m.
> - In English units fresh water gives 0.433 psi per foot of depth (62.4 lbf/ft$^3$ over 144 in$^2$/ft$^2$).
> - Force on a **flat horizontal bottom** is $pA$, whatever the vessel shape above it.

### 2.2 Layered liquids

When several immiscible liquids lie one over another, the pressure at a point is the pressure at the free surface plus the sum of $\gamma_ih_i$ over every layer above it *(PIPE Reviewer p. 18)*:

$$p=p_0+\sum_i\gamma_ih_i=p_0+\gamma_w\sum_i \mathrm{SG}_ih_i$$

The last form is the working one: with $\gamma_w=9.81$ kN/m$^3$ and specific gravities, add $\mathrm{SG}_ih_i$ and multiply once. The pressure line is straight in each layer and changes slope at each interface, with the larger pressure gradient in the denser liquid; it is continuous across an interface.

![[3.2-02-layered-pressure-profile.png|520]]
*Fig. 2. Pressure diagram in a tank of oil on water (Example 2). The slope of the pressure line is $\gamma$ of the layer.*

> [!example] Worked Example 2. Gauge pressure under layered liquids (board-style; method of PIPE Reviewer pp. 19-20)
> An open tank holds 3.0 m of water covered by 2.0 m of oil of specific gravity 0.85. Find the gauge and absolute pressure at the bottom.
>
> **Basis:** open to atmosphere, $p_0=0$ gauge, $p_{atm}=101.325$ kPa.
>
> $p_{gauge}=9.81\,[0.85(2.0)+1.00(3.0)]=9.81(4.70)=46.11\ \text{kPa}$
>
> Pressure at the oil-water interface: $9.81(0.85)(2.0)=16.68$ kPa.
>
> $p_{abs}=46.11+101.325=147.43\ \text{kPa}$
>
> > [!success] Answer
> > 46.1 kPa gauge, 147.4 kPa absolute.

> [!example] Worked Example 3. Pressure difference across a tank of two liquids (board-style)
> A closed vertical tank 8.0 m high is filled, the lower half with water and the upper half with oil of SG 0.80. Find the pressure difference between the bottom and the top.
>
> **Basis:** the difference does not depend on the pressure at the top, closed or open.
>
> $p_{bot}-p_{top}=9.81\,[1.00(4.0)+0.80(4.0)]=9.81(7.2)=70.63\ \text{kPa}$
>
> > [!success] Answer
> > 70.6 kPa.

### 2.3 Compressible fluids: the atmosphere

A gas is not of constant density, so $dp/dz=-\rho g$ must be integrated with $\rho=p/RT$. For an **isothermal** atmosphere at temperature $T$:

$$p=p_0\exp\left(-\frac{g(z-z_0)}{RT}\right)\qquad\Leftrightarrow\qquad z-z_0=\frac{RT}{g}\ln\frac{p_0}{p}$$

For the **standard troposphere**, temperature falling linearly at $B=6.5$ K/km from 288.15 K at sea level:

$$p=p_0\left(1-\frac{Bz}{T_0}\right)^{g/RB},\qquad \frac{g}{RB}=5.26$$

> [!tip] Quick fact
> - Board problems treat air as **incompressible** with a given or standard density (1.2 kg/m$^3$ or $\gamma=0.0763$ lbf/ft$^3$ at 60 deg F) when the height change is a few hundred metres or a few thousand feet, and use $\Delta p=\rho g\,\Delta z$. Over 3000 m the three models differ by 7 %, as the next example shows.
> - Water is treated as incompressible. At the bottom of a 4000 m ocean the pressure is about 40 MPa and the density rises only about 1.8 % ($\Delta\rho/\rho\approx p/E$, $E\approx2.2$ GPa; bulk modulus in [[Fluid Properties and Fundamentals]]).

> [!example] Worked Example 4. Altitude from barometer readings, and three atmosphere models (board-style)
> (a) A hiker's barometer reads 1005 mbar at the trailhead and 850 mbar at the summit. Taking the air density as constant at 1.18 kg/m$^3$, find the climb. (b) Repeat with the isothermal atmosphere at 288.15 K ($R=287$ J/kg$\cdot$K). (c) Find the pressure at 3000 m in the standard atmosphere, the isothermal atmosphere and the constant-density atmosphere ($\rho=1.225$ kg/m$^3$) with $p_0=101.325$ kPa.
>
> **Basis:** $1\ \text{mbar}=0.1$ kPa; local $g$ is the same at both stations.
>
> **(a)** $\Delta p=(1005-850)(0.1)=15.5$ kPa $=15\,500$ Pa
>
> $\Delta z=\dfrac{\Delta p}{\rho g}=\dfrac{15\,500}{1.18(9.81)}=1339\ \text{m}$
>
> **(b)** $z=\dfrac{RT}{g}\ln\dfrac{p_1}{p_2}=\dfrac{287(288.15)}{9.81}\ln\dfrac{1005}{850}=8430\,(0.16750)=1412\ \text{m}$
>
> **(c)** Standard: $p=101.325\left(1-\dfrac{0.0065(3000)}{288.15}\right)^{5.26}=101.325(0.9324)^{5.26}=70.10$ kPa
>
> Isothermal: $p=101.325\exp\left(-\dfrac{9.81(3000)}{287(288.15)}\right)=101.325\,e^{-0.3559}=70.99$ kPa
>
> Constant density: $p=101.325-1.225(9.81)(3000)/1000=65.27$ kPa
>
> > [!success] Answer
> > (a) 1339 m. (b) 1412 m. (c) 70.1, 71.0 and 65.3 kPa. The constant-density model is 7 % low at 3 km because it cannot let the density fall with height; use it only when the problem gives a density and a modest height.

### 2.4 Trapped air under water: Boyle's law with hydrostatic pressure

Several board problems put a gas pocket under a liquid: an inverted can or diving bell pushed under water, a container lowered until the pressure doubles, a bubble rising from the bottom. The method is always the same: **Boyle's law for the gas** (isothermal, $pV=$ const, absolute pressures) combined with **hydrostatic pressure at the gas-liquid interface**, which gives the gas pressure.

![[3.2-03-diving-bell-trapped-air.png|520]]
*Fig. 3. A bell of height $L$ lowered until its rim is at depth $d$. Water enters by $x$; the air pressure is the hydrostatic pressure at the inner water level.*

> [!example] Worked Example 5. Diving bell and rising bubble (board-style, built on Section 2.4)
> (a) An open-bottomed bell 2.0 m high is lowered, mouth down, until its rim is 10.0 m below the free surface of fresh water. The air was initially at atmospheric pressure 101.325 kPa. Find the height $x$ by which water rises inside, and the air pressure. (b) A bubble leaves the bottom of a lake 30 m deep at constant temperature. By what factor does its volume change on reaching the surface?
>
> **Basis:** isothermal, absolute pressures, constant cross-section.
>
> **(a)** Air pressure at the inner water level, which is $x$ above the rim and so $d-x$ below the surface: $p=p_{atm}+\gamma(d-x)$. Boyle's law: $p\,(L-x)=p_{atm}L$.
>
> $[101.325+9.81(10-x)](2-x)=101.325(2)$
>
> $9.81x^2-(101.325+98.1+19.62)x+196.2=0\ \Rightarrow\ 9.81x^2-219.045x+196.2=0$
>
> $x=\dfrac{219.045-\sqrt{219.045^2-4(9.81)(196.2)}}{2(9.81)}=0.9349\ \text{m}$ (the other root exceeds $L$)
>
> $p=101.325+9.81(10-0.9349)=190.25\ \text{kPa}$
>
> Check: $190.25(2-0.9349)=202.6=101.325(2)$.
>
> **(b)** $\dfrac{V_2}{V_1}=\dfrac{p_1}{p_2}=\dfrac{101.325+9.81(30)}{101.325}=\dfrac{395.6}{101.325}=3.90$
>
> > [!success] Answer
> > (a) Water rises 0.935 m; air pressure 190.3 kPa absolute. (b) The volume grows 3.90 times.
>
> Taking the air pressure as the rim pressure $p_{atm}+\gamma d$ gives $x=0.984$ m, 5 % high; the correction for the water level inside matters when $x$ is a sizeable fraction of $L$.

> [!example] Worked Example 6. Depth from a seabed gauge reading, with a units trap (board-style)
> The gauge pressure at the seabed is 3000 kPa. Seawater has SG 1.03. Find the depth in metres and in furlongs (1 furlong = 201.168 m).
>
> $h=\dfrac{p}{\gamma}=\dfrac{3000}{1.03(9.81)}=296.9\ \text{m}$
>
> $\dfrac{296.9}{201.168}=1.476$ furlong
>
> > [!success] Answer
> > 296.9 m, which is 1.48 furlong. Board problems do use furlongs, fathoms (1.8288 m) and kg/cm$^2$ (1 kg/cm$^2$ = 98.07 kPa); convert the units before the physics.

---

## 3. Absolute, gauge and vacuum pressure; the barometer

**Absolute pressure** is measured from perfect vacuum. **Gauge pressure** is measured from the local atmospheric pressure, which is what a Bourdon gauge or an open manometer reads. A pressure below atmospheric is read as a **vacuum** (or negative gauge) pressure:

$$p_{abs}=p_{atm}+p_{gauge},\qquad p_{abs}=p_{atm}-p_{vac}$$

![[3.2-04-absolute-gauge-vacuum.png|520]]
*Fig. 4. The two scales. Gauge pressure is positive above the local atmosphere and negative (vacuum) below it; absolute pressure is never negative.*

The atmosphere itself is measured by a **barometer**: a tube closed at the top and inverted in a pool of liquid. At the closed top the pressure is the vapor pressure of the liquid, essentially zero for mercury, so $p_{atm}=\gamma_{Hg}h_{Hg}$ *(PIPE Reviewer p. 23, vacuum pump limit)*[^vp-label]. With a liquid of high vapor pressure (alcohol, water) the vapor pressure at the top must be added: $p_{atm}=\gamma h+p_v$.

> [!tip] Quick fact
> - **Standard atmosphere:** 101.325 kPa = 760 mm Hg = 29.92 in Hg = 14.696 psi = 1.01325 bar = 1.0332 kg/cm$^2$ = 10.33 m of water = 33.9 ft of water. Boards round to 101.3 kPa, 14.7 psi, 10.33 m.
> - Mercury: SG 13.6 (13.595 in the tables). 1 mm Hg = 0.1334 kPa with SG 13.6 and $g=9.81$ (0.13332 exact).
> - **Local barometer** is used when a problem gives it. A problem that gives only "atmospheric" intends 101.325 kPa or 14.7 psi.
> - **Vacuum** is expressed as mm Hg, in. Hg, kPa or percent. A vacuum of 600 mm Hg with a barometer of 760 mm Hg gives 160 mm Hg absolute.
> - The relation between depth of water for a given pressure is the same as the height of a column: $h=p/\gamma$ in any consistent unit.

> [!example] Worked Example 7. Absolute pressure from vacuum and gauge readings (board-style)
> (a) A condenser vacuum gauge reads 62 kPa while the barometer stands at 752 mm Hg. Find the absolute pressure. (b) A tire gauge reads 35 psig when the barometer reads 29.4 in. Hg. Find the absolute pressure in psia and kPa.
>
> **Basis:** SG of mercury 13.6; 1 in. Hg = 0.4912 psi (13.595, 9.80665).
>
> **(a)** $p_{atm}=13.6(9.81)(0.752)=100.33$ kPa
>
> $p_{abs}=100.33-62=38.33$ kPa
>
> **(b)** $p_{atm}=29.4(0.4912)=14.44$ psia
>
> $p_{abs}=35+14.44=49.44$ psia $=49.44(6.895)=340.9$ kPa
>
> > [!success] Answer
> > (a) 38.3 kPa absolute. (b) 49.4 psia, which is 340.9 kPa.
>
> With $\rho_{Hg}=13\,595$ and $g=9.80665$ the answer to (a) is 38.26 kPa; the choices of a board item are normally far enough apart that either convention picks the same one.[^g-habit]

---

## 4. Manometers

A **manometer** measures pressure from the height of a liquid column. Every manometer is Section 2 applied several times, and one rule covers all of them.

> [!info] The walking rule
> Start at a point of known pressure (an open surface, $p=0$ gauge, or the point being measured). Move through the liquid to the other end, one liquid at a time:
> - going **down** through a liquid of specific weight $\gamma$ by a vertical distance $h$: **add** $\gamma h$;
> - going **up**: **subtract** $\gamma h$;
> - horizontal moves in the same liquid change nothing;
> - only the **vertical** distances between interfaces count, never lengths along the tube.
>
> End at the second known pressure and solve. Pressures at the same level in the same continuous liquid are equal, which is what lets the walk cross an interface. *(PIPE Reviewer pp. 21-22, signs up negative and down positive)*

| Device | What it measures | Notes |
|---|---|---|
| **Piezometer** | gauge pressure of a liquid, $p=\gamma h$ | open vertical tube; only for liquids at moderate pressure, never for gases or large pressures |
| **U-tube (open)** | gauge pressure of a liquid or gas | gauge liquid heavier than the fluid (mercury, SG 13.6) |
| **Differential** | $p_A-p_B$ between two points | both legs connected; open end absent |
| **Inclined** | small $\Delta p$ | tube at angle $\theta$ magnifies the reading by $1/\sin\theta$ |
| **Micromanometer** | very small $\Delta p$ | two gauge liquids of nearly equal density |

The heavier the gauge liquid, the smaller the deflection for a given pressure; mercury suits large pressures and water, alcohol or light oil suit small ones. For **gas** in the measured line the gas column weight $\gamma_{gas}h$ is negligible against the liquid columns and is dropped.

> [!tip] Quick fact
> - **Gauge liquid** is always the one in the bottom of the U. Fluids in the pipes are on top of it. Heights are vertical.
> - The result of an open-ended manometer is a **gauge** pressure. Add the barometer for absolute pressure.
> - Piezometer: $p=\gamma h$ with $h$ measured from the point to the free surface of the rise (the pressure head).
> - An inclined manometer with a reservoir of area $A$ and a tube of area $a$: the reservoir level also drops, so $h=L(\sin\theta+a/A)$; with $A\gg a$ the term vanishes.

![[3.2-05-u-tube-manometer.png|480]]
*Fig. 5. Open U-tube manometer on a water pipe, Example 8. The walk starts at A and ends at the open mercury surface.*

> [!example] Worked Example 8. Piezometer and open mercury U-tube (board-style; method of PIPE Reviewer p. 21)
> (a) A piezometer on a water pipe shows the water standing 2.4 m above the pipe centre. Find the gauge pressure. (b) A mercury U-tube is connected to the pipe: from the pipe centre the water column in the left leg extends 0.30 m down to the mercury interface, and the mercury in the open right leg stands 0.50 m above that interface. Find the gauge pressure at the pipe centre.
>
> **Basis:** SG of mercury 13.6; gauge pressure.
>
> **(a)** $p=\gamma h=9.81(2.4)=23.54\ \text{kPa}$
>
> **(b)** Walk from the pipe centre: down 0.30 m of water, then up 0.50 m of mercury to the open surface ($p=0$):
>
> $p_A+9.81(0.30)-13.6(9.81)(0.50)=0$
>
> $p_A=66.71-2.94=63.77\ \text{kPa}$
>
> > [!success] Answer
> > (a) 23.5 kPa gauge. (b) 63.8 kPa gauge.

![[3.2-06-differential-manometer.png|520]]
*Fig. 6. Differential manometer between a water pipe A and an oil pipe B, Example 9.*

> [!example] Worked Example 9. Differential manometer with two pipe fluids (board-style; method of PIPE Reviewer p. 22)
> Pipe A carries water and pipe B carries oil of SG 0.86. A mercury differential manometer connects them. Measured from pipe A, the left mercury interface is 0.40 m below A's centre. The right mercury interface is 0.25 m higher than the left one. Pipe B's centre is 0.35 m above the right mercury interface. Find $p_A-p_B$.
>
> **Basis:** SG 13.6; all distances vertical.
>
> Walk from A to B: down 0.40 m of water, up 0.25 m of mercury, up 0.35 m of oil.
>
> $p_A+9.81(0.40)-13.6(9.81)(0.25)-0.86(9.81)(0.35)=p_B$
>
> $p_A-p_B=-3.924+33.354+2.953=32.38\ \text{kPa}$
>
> > [!success] Answer
> > $p_A-p_B=32.4$ kPa, A higher.
>
> With one fluid $\gamma$ in both pipes the walk reduces to the reviewer's form $p_A-p_B=\gamma_my-\gamma(z_A-z_B)$ *(PIPE Reviewer p. 22)*, with $y$ the mercury difference and $z$ the pipe elevations; the walk gives it without memorising signs.

![[3.2-07-inclined-manometer.png|520]]
*Fig. 7. Inclined-tube manometer, Example 10. The vertical rise is $L\sin\theta$; a small angle stretches the scale.*

> [!example] Worked Example 10. Inclined manometer and a closed tank with oil and mercury (board-style; method of PIPE Reviewer pp. 24-25)
> (a) An inclined manometer uses a liquid of SG 0.83 in a tube inclined at 15 deg. The meniscus moves 0.18 m along the tube from the zero position. Find the pressure difference, ignoring the reservoir drop, and the sensitivity compared with a vertical tube. (b) A closed tank has air above oil of SG 0.90. A mercury U-tube connects to the tank at a point 0.90 m of oil below the air-oil surface; the open mercury surface stands 0.25 m above the left mercury interface. Find the air gauge pressure.
>
> **(a)** $\Delta p=\gamma_mL\sin\theta=0.83(9.81)(0.18)\sin15^\circ=0.379\ \text{kPa}$
>
> Magnification $1/\sin15^\circ=3.86$. A reservoir-to-tube area ratio of $a/A=0.01$ would raise the head by 4 %: $0.83(9.81)(0.18)(\sin15^\circ+0.01)=0.394$ kPa.
>
> **(b)** Walk from the air surface down 0.90 m of oil, then up 0.25 m of mercury to the open surface:
>
> $p_{air}+0.90(9.81)(0.90)-13.6(9.81)(0.25)=0$
>
> $p_{air}=33.35-7.95=25.41\ \text{kPa gauge}$
>
> > [!success] Answer
> > (a) 0.379 kPa (0.394 kPa with the reservoir correction); the reading is 3.86 times the vertical rise. (b) 25.4 kPa gauge.

---

## 5. Hydrostatic force on plane surfaces

### 5.1 Resultant force and center of pressure

On a plane surface of area $A$ under a liquid, the pressure varies linearly with depth. Integrating over the area gives the **resultant force**, which equals the pressure at the **centroid** times the area:

$$F=\int p\,dA=\gamma\int h\,dA=\gamma\bar hA=p_cA$$

Here $\bar h$ is the vertical depth of the centroid below the free surface. The force is normal to the surface. It does **not** act at the centroid, because the pressure is larger lower down. It acts at the **center of pressure**, found by equating the moment of the resultant to the moment of the pressure distribution. With $y$ measured **along the plane** from the line where its extension meets the free surface, and $\bar y=\bar h/\sin\theta$ for a plane inclined at $\theta$ to the horizontal:

$$\boxed{y_p=\bar y+\frac{\bar I}{A\bar y}}\qquad\text{equivalently}\qquad y_p=\frac{I_O}{A\bar y},\quad I_O=\bar I+A\bar y^2$$

where $\bar I$ is the second moment of area about the horizontal centroidal axis in the plane of the surface *(PIPE Reviewer p. 29; Hibbeler Ch. 2)*. The eccentricity $e=y_p-\bar y=\bar I/(A\bar y)$ is always positive: **the center of pressure lies below the centroid**, closer to it the deeper the surface lies. In vertical depth, $h_p=\bar h+\dfrac{\bar I\sin^2\theta}{A\bar h}$.

![[3.2-08-plane-surface-center-of-pressure.png|520]]
*Fig. 8. Plane surface inclined at $\theta$. Pressure rises linearly with depth, so the resultant (CP) acts below the centroid (CG).*

> [!tip] Quick fact
> - **$F=\gamma\bar hA$**, with $\bar h$ the **vertical** depth of the centroid. Atmospheric pressure at the free surface acts on both sides of a gate and cancels; use gauge pressure.
> - **Horizontal surface:** pressure uniform, $F=\gamma hA$ at the centroid. **Vertical rectangle** with top at the surface: $F=\tfrac12\gamma bh^2$ at $\tfrac23h$ below the surface.
> - $y_p$ is measured **along the slope**; it is not the vertical depth unless $\theta=90^\circ$.
> - $e=\bar I/(A\bar y)$ does not depend on the liquid's density or on the width $b$ of a rectangle at the same depth.

![[3.2-09-centroid-and-inertia-shapes.png|520]]
*Fig. 9. Centroids and second moments of area of the shapes the board uses. The tabulated $\bar I$ is about the horizontal axis through the centroid.*

| Shape | $A$ | $\bar y$ from base or diameter | $\bar I$ |
|---|---|---|---|
| Rectangle $b\times h$ | $bh$ | $h/2$ | $bh^3/12$ |
| Triangle (base $b$, height $h$) | $bh/2$ | $h/3$ from base | $bh^3/36$ |
| Circle (radius $R$) | $\pi R^2$ | $R$ | $\pi R^4/4=\pi D^4/64$ |
| Semicircle | $\pi R^2/2$ | $4R/3\pi=0.4244R$ | $0.1098R^4$ |
| Ellipse (semi-axes $a$ horizontal, $b$ vertical) | $\pi ab$ | $b$ | $\pi ab^3/4$ |

The triangle with its **apex at the surface** has its centroid at $\tfrac23h$ depth and its center of pressure at $\tfrac34h$. With its **base at the surface** the centroid is at $\tfrac13h$ and the center of pressure at $\tfrac12h$.

> [!example] Worked Example 11. Vertical rectangular, circular and triangular plates (board-style; method of PIPE Reviewer pp. 26-29)
> Water on one side of each vertical plate. (a) Rectangle 2.4 m wide, 1.5 m tall, top edge 2.0 m below the surface. (b) A circular hatch of diameter 1.0 m with its centre 5.0 m below the surface. (c) A triangle of base 2.4 m and altitude 1.8 m with its apex at the surface and its horizontal base below. Find the force and the depth of the center of pressure.
>
> **Basis:** vertical plates, so $y=h$ and $\theta=90^\circ$; $\gamma=9.81$ kN/m$^3$.
>
> **(a)** $\bar h=2.0+0.75=2.75$ m, $A=3.6$ m$^2$
>
> $F=9.81(2.75)(3.6)=97.12\ \text{kN}$
>
> $\bar I=\dfrac{2.4(1.5)^3}{12}=0.675\ \text{m}^4$, $e=\dfrac{0.675}{3.6(2.75)}=0.0682\ \text{m}$
>
> $h_p=2.75+0.0682=2.818\ \text{m}$
>
> **(b)** $A=\pi(1.0)^2/4=0.7854$ m$^2$
>
> $F=9.81(5)(0.7854)=38.52\ \text{kN}$
>
> $e=\dfrac{\pi D^4/64}{A\bar h}=\dfrac{D^2}{16\bar h}=\dfrac{1.0}{16(5)}=0.0125$ m, so $h_p=5.0125$ m
>
> **(c)** $\bar h=\tfrac23(1.8)=1.2$ m, $A=\tfrac12(2.4)(1.8)=2.16$ m$^2$
>
> $F=9.81(1.2)(2.16)=25.43\ \text{kN}$
>
> $\bar I=\dfrac{2.4(1.8)^3}{36}=0.3888\ \text{m}^4$, $e=\dfrac{0.3888}{2.16(1.2)}=0.150$ m, so $h_p=1.35$ m $=\tfrac34(1.8)$
>
> > [!success] Answer
> > (a) 97.1 kN at 2.818 m. (b) 38.5 kN at 5.013 m. (c) 25.4 kN at 1.35 m depth.
>
> The deeper the plate lies, the closer the center of pressure comes to the centroid: 1.25 cm below it in (b), 6.8 cm in (a).

### 5.2 Gates, hinges and latches

A gate problem has three steps: **force** $F=\gamma\bar hA$; **line of action** $y_p$ along the plane; **moment about the hinge** against the holding force. Always measure the arm from the **hinge to the center of pressure** along the gate, and a holding force acting normal to the gate has an arm equal to its distance from the hinge.

![[3.2-10-inclined-gate-hinge.png|520]]
*Fig. 10. Inclined rectangular gate hinged at its lower edge, Example 12. The force $P$ at the top edge balances the moment of $F$ about the hinge.*

> [!example] Worked Example 12. Inclined gate hinged at the bottom (board-style; method of PIPE Reviewer pp. 30-31)
> A rectangular gate 1.8 m long (down the slope) and 1.2 m wide is inclined at 60 deg to the horizontal. Its top edge is 2.4 m below the water surface (vertical). The gate is hinged along its lower edge. Find the force $P$, normal to the gate at its top edge, needed to open it.
>
> **Basis:** water one side, atmosphere both sides; slope distance $s$ measured from the surface line along the gate.
>
> $\bar h=2.4+0.9\sin60^\circ=3.179$ m, $A=1.2(1.8)=2.16$ m$^2$
>
> $F=9.81(3.179)(2.16)=67.37\ \text{kN}$
>
> $\bar y=\bar h/\sin60^\circ=3.671$ m (slope), $\bar I=\dfrac{1.2(1.8)^3}{12}=0.5832$ m$^4$
>
> $e=\dfrac{0.5832}{2.16(3.671)}=0.0735$ m, $y_p=3.745$ m
>
> Top edge at $s=2.4/\sin60^\circ=2.771$ m, bottom edge at $s=4.571$ m. Arm of $F$ from the hinge: $4.571-3.745=0.826$ m.
>
> Moments about the hinge: $P(1.8)=F(0.826)$, $P=\dfrac{67.37(0.826)}{1.8}=30.93\ \text{kN}$
>
> > [!success] Answer
> > $P=30.9$ kN, with $F=67.4$ kN acting 0.826 m above the hinge along the gate.

> [!example] Worked Example 13. Vertical sluice gate hinged at the top (board-style; method of PIPE Reviewer p. 30)
> A vertical sluice gate 3.5 m high is hinged at the water surface at its top edge; the water depth equals the gate height. A latch at the bottom edge holds it shut. Find the latch force per metre of gate width.
>
> $F=\gamma\bar hA=9.81(1.75)(3.5)=60.09\ \text{kN/m}$
>
> $h_p=\tfrac23(3.5)=2.333$ m below the hinge
>
> $P(3.5)=F(2.333)$, so $P=\tfrac23F=40.06\ \text{kN/m}$
>
> > [!success] Answer
> > 40.1 kN per metre of width. For any such gate the latch carries two thirds of the force, whatever the height.

### 5.3 Layered liquids and the pressure prism

When two liquids lie against a wall, or when one wall separates two tanks, break the pressure diagram into **rectangles and triangles**. Each has its resultant at its own centroid (rectangle at mid-height, triangle at one third from its base); then take moments about one reference line (the bottom or the hinge) for the combined line of action. This **pressure-prism method** avoids $\bar I$ altogether and is faster for rectangles *(Hibbeler Ch. 2)*.

> [!example] Worked Example 14. Two liquids on a rectangular wall (board-style)
> A vertical rectangular wall 4.0 m wide holds 1.5 m of oil of SG 0.80 floating on 2.0 m of water. Find the resultant force on the whole wall and its height above the bottom.
>
> **Basis:** three parts of the pressure diagram; pressure at the oil-water interface $=0.80(9.81)(1.5)=11.77$ kPa; at the bottom $11.77+9.81(2.0)=31.39$ kPa.
>
> | Part | Force, kN | Arm above bottom, m |
> |---|---|---|
> | Oil triangle: $\tfrac12(11.77)(1.5)(4)$ | 35.32 | $2.0+1.5/3=2.500$ |
> | Water rectangle: $11.77(2.0)(4)$ | 94.18 | $2.0/2=1.000$ |
> | Water triangle: $\tfrac12(9.81)(2.0)(2.0)(4)$ | 78.48 | $2.0/3=0.667$ |
>
> $F=35.32+94.18+78.48=207.97\ \text{kN}$
>
> $\sum M_{bottom}=35.32(2.500)+94.18(1.000)+78.48(0.667)=234.79\ \text{kN}\cdot\text{m}$
>
> $\bar z=\dfrac{234.79}{207.97}=1.129\ \text{m above the bottom}$
>
> > [!success] Answer
> > 208.0 kN, at 1.129 m above the bottom of the wall.

> [!example] Worked Example 15. Bulkhead between two tanks (board-style)
> A vertical bulkhead 4.0 m wide separates a tank of water 3.0 m deep from a tank of oil of SG 0.80 and depth 2.4 m. Find the net force on the bulkhead and its height above the bottom.
>
> Water: $F_w=\tfrac12(9.81)(3.0)^2(4)=176.58$ kN at $3.0/3=1.000$ m.
>
> Oil: $F_o=\tfrac12(0.80)(9.81)(2.4)^2(4)=90.41$ kN at $2.4/3=0.800$ m.
>
> Net: $F=176.58-90.41=86.17$ kN toward the oil side.
>
> Moments about the bottom: $\bar z=\dfrac{176.58(1.000)-90.41(0.800)}{86.17}=1.210$ m
>
> > [!success] Answer
> > 86.2 kN toward the oil side, at 1.21 m above the bottom.

### 5.4 Dams

A gravity dam retaining water of depth $H$ sees $F=\tfrac12\gamma H^2$ per metre of width, acting at $H/3$ above the base, and an overturning moment about the toe of $\gamma H^3/6$ per metre. Stability needs the dam's weight (and the water weight on a sloping face) to give a **righting moment** larger than the overturning moment, and a **sliding** resistance $\mu W$ larger than $F$. Uplift under the base reduces both margins and is added when a problem gives it.

> [!example] Worked Example 16. Water force, moment and sliding check on a dam (board-style)
> Water stands 12 m deep behind a vertical-faced dam. Find the force and overturning moment per metre about the base, and the factor of safety against sliding if the dam weighs 1500 kN per metre and the base friction coefficient is 0.50.
>
> $F=\tfrac12(9.81)(12)^2=706.3\ \text{kN/m}$ at $12/3=4.00$ m above the base
>
> $M=706.3(4.00)=2825\ \text{kN}\cdot\text{m/m}$ (check: $\gamma H^3/6=9.81(1728)/6=2825$)
>
> $\mathrm{FS}_{slide}=\dfrac{\mu W}{F}=\dfrac{0.50(1500)}{706.3}=1.06$
>
> > [!success] Answer
> > 706.3 kN/m, 2825 kN$\cdot$m/m; the dam slides with a factor of safety of only 1.06, below the usual 1.5.

---

## 6. Hydrostatic force on curved surfaces

On a curved surface the pressure force differs in direction from point to point, so the surface is resolved into components, each computed from a **plane** geometry *(Hibbeler Ch. 2; Cengel and Cimbala Ch. 3)*:

- **Horizontal component $F_H$** equals the force on the **vertical projection** of the surface: $F_H=\gamma\bar h_{proj}A_{proj}$, and acts at the center of pressure of that projection (Section 5). The projection is taken on a vertical plane perpendicular to the direction considered.
- **Vertical component $F_V$** equals the **weight of the liquid volume above the surface**, up to the free surface (or its extension, at the pressure head level). It acts through the **centroid of that volume**. When the liquid lies **below** the surface, $F_V$ is the weight of the imaginary volume that would lie above it, and acts upward.

The resultant is $F=\sqrt{F_H^2+F_V^2}$ at $\tan\alpha=F_V/F_H$. For a **circular arc**, every elemental pressure force passes through the centre of the circle, so the resultant passes through it too; locate the line of action by drawing the resultant from the centre at angle $\alpha$.

![[3.2-11-curved-surface-components.png|520]]
*Fig. 11. Quarter-circle gate, Example 17. $F_H$ acts at two thirds of the depth; $F_V$ is the weight of the water in the quadrant and acts $4R/3\pi$ from the vertical through the centre. The resultant passes through O.*

> [!tip] Quick fact
> - $F_V$ is the weight of the volume **between the curved surface and the free surface** (real, or imaginary when the liquid is on the other side).
> - $F_H$ is the force on the **projected vertical area**; the curved area is never used.
> - Atmospheric pressure acts equally on both sides of a gate and is left out; measure depths to the free surface when the vessel is open.
> - A **closed** vessel with gas pressure $p_0$: raise the free surface by $p_0/\gamma$ and use the equivalent liquid depth.

> [!example] Worked Example 17. Quarter-circle gate (board-style, built on Section 6)
> A quarter-circle gate of radius 2.0 m and width 3.0 m holds water whose surface is level with the top of the gate; the water lies above the curved face, which bulges away from the water. Find $F_H$, $F_V$, the resultant and its direction.
>
> **Basis:** centre O at the surface level over the vertical edge; $\gamma=9.81$ kN/m$^3$.
>
> **Horizontal.** Projected area $2.0(3.0)=6.0$ m$^2$, centroid at depth 1.0 m:
>
> $F_H=9.81(1.0)(6.0)=58.86\ \text{kN}$ at $\tfrac23(2.0)=1.333$ m below the surface.
>
> **Vertical.** Volume of water above the arc is a quadrant: $\tfrac14\pi R^2b=\tfrac14\pi(4.0)(3.0)=9.425$ m$^3$
>
> $F_V=9.81(9.425)=92.46\ \text{kN}$ downward, through the quadrant centroid $4R/3\pi=0.849$ m from the vertical through O.
>
> **Resultant.** $F=\sqrt{58.86^2+92.46^2}=109.6$ kN, $\alpha=\tan^{-1}(92.46/58.86)=57.5^\circ$ below the horizontal, through O.
>
> > [!success] Answer
> > $F_H=58.9$ kN, $F_V=92.5$ kN, $F=109.6$ kN at 57.5 deg through the centre of the arc.

> [!example] Worked Example 18. Hemispherical dome on a flange (board-style)
> A hemispherical cover of radius 0.50 m is bolted to a horizontal flange in the floor of a tank. The flange plane is 3.0 m below the water surface and the dome bulges downward, filled with water. Find the vertical load on the bolts.
>
> **Basis:** the liquid above the dome extends to the free surface; the horizontal components cancel by symmetry.
>
> Volume above the surface $=$ cylinder of height 3.0 m on the flange circle $+$ the hemisphere:
>
> $V=\pi(0.5)^2(3.0)+\tfrac23\pi(0.5)^3=2.356+0.262=2.618\ \text{m}^3$
>
> $F_V=9.81(2.618)=25.68\ \text{kN}$ downward
>
> > [!success] Answer
> > 25.7 kN; the plane-disc part alone is $\gamma\bar hA=23.1$ kN, and the dome volume adds 2.57 kN.

---

## 7. Buoyancy

### 7.1 Archimedes' principle

A body fully or partly immersed in a fluid at rest experiences an upward force equal to the weight of the fluid it displaces:

$$F_B=\rho_{fluid}\,g\,V_{displaced}$$

The proof follows from Section 6: the vertical force on the body's surface is the weight of the volume between the surface and the free surface, minus the same volume above it, which leaves the weight of the displaced volume. The force acts through the **centroid of the displaced volume**, the **center of buoyancy B**, which is not the center of gravity of the body unless the body is homogeneous and fully submerged *(PIPE Reviewer p. 65)*.

> [!tip] Quick fact
> - **Floating** equilibrium: $F_B=W$, so $\gamma_f V_{disp}=\gamma_bV$ and the submerged fraction is $V_{disp}/V=\mathrm{SG}_b/\mathrm{SG}_f$.
> - $\rho_{body}>\rho_{fluid}$ sinks; $<$ floats; $=$ neutrally buoyant. *(PIPE Reviewer p. 65)*
> - **Weight in the fluid** (apparent weight): $W_{app}=W-F_B$. Weight in air is taken as the true weight unless buoyancy of air is asked for (balloon problems).
> - Body in **two liquids**: $F_B=\gamma_1V_1+\gamma_2V_2$, each volume acting through its own centroid. *(PIPE Reviewer p. 66)*
> - A **floating** object displaces its own **weight** of fluid, so a ship floats at the same weight in fresh or salt water, but sinks deeper in the fresh.

![[3.2-12-buoyancy-floating-and-weighed.png|520]]
*Fig. 12. Left: a floating body, $F_B=W$, B at the centroid of the displaced volume. Right: a submerged body weighed on a scale reads $W-F_B$.*

> [!example] Worked Example 19. Weighing in water, hollow casting and floating rod (board-style; method of PIPE Reviewer pp. 67-68)
> (a) A solid weighs 85 N in air and 52 N suspended in water. Find its volume and specific gravity. (b) A brass casting (SG 8.5) has a mass of 4.20 kg in air and an apparent mass of 3.50 kg in water. Is there a cavity, and how large is it? (c) A uniform rod 2.4 m long, SG 0.55, floats vertically in oil of SG 0.88. Find the length submerged.
>
> **(a)** $F_B=85-52=33\ \text{N}$
>
> $V=\dfrac{F_B}{\gamma_w}=\dfrac{33}{9810}=3.364\times10^{-3}\ \text{m}^3$ (3.36 L)
>
> $\mathrm{SG}=\dfrac{W}{F_B}=\dfrac{85}{33}=2.58$
>
> **(b)** Displaced water mass $=4.20-3.50=0.70$ kg, so the casting's volume is $0.700$ L. Solid brass of 4.20 kg would occupy $4.20/8500=0.494$ L. Cavity $=0.700-0.494=0.206$ L.
>
> **(c)** $W=F_B$: $0.55\,\gamma_wA(2.4)=0.88\,\gamma_wAL_s$
>
> $L_s=2.4\dfrac{0.55}{0.88}=1.50\ \text{m}$
>
> > [!success] Answer
> > (a) 3.36 L, SG 2.58. (b) A cavity of 0.206 L. (c) 1.50 m submerged, 0.90 m out.
>
> A vertical rod is a statics answer; whether it stays vertical is a question for Section 8, and a thin rod of this kind would topple.

> [!example] Worked Example 20. Iceberg, interface float and loaded barge (board-style)
> (a) Ice of SG 0.917 floats in seawater of SG 1.025 and in fresh water. What fraction of its volume shows? (b) A cube of edge 0.50 m and SG 1.50 floats at the interface of water (above) and mercury (below, SG 13.6), the cube fully immersed. How deep is it in mercury? (c) A barge 20 m by 6 m, weight 450 kN, is loaded with 900 kN of stone in fresh water. Find the draft, and in seawater.
>
> **(a)** Submerged fraction in seawater $=0.917/1.025=0.8946$, showing $10.5\%$. In fresh water $=0.917$ submerged, showing $8.3\%$.
>
> **(b)** Let $x$ be the fraction of the cube in mercury: $1.50=13.6x+1.0(1-x)$
>
> $x=\dfrac{0.50}{12.6}=0.03968$, so depth in mercury $=0.03968(0.50)=0.0198$ m, about 20 mm.
>
> **(c)** $W=450+900=1350$ kN; plan area $=120$ m$^2$.
>
> Fresh: $d=\dfrac{W}{\gamma A}=\dfrac{1350}{9.81(120)}=1.147\ \text{m}$. Seawater: $d=\dfrac{1350}{9.81(1.025)(120)}=1.119\ \text{m}$.
>
> > [!success] Answer
> > (a) 10.5 % (8.3 % in fresh water). (b) 19.8 mm in the mercury. (c) 1.147 m fresh, 1.119 m seawater.

> [!example] Worked Example 21. Lifting force of a helium balloon (board-style)
> A spherical balloon of diameter 6.0 m holds helium at 101.325 kPa and 20 deg C; the surrounding air is at the same pressure and temperature. Find the gross lift and the payload if the envelope and gear weigh 0.60 kN.
>
> **Basis:** $R_{air}=0.287$, $R_{He}=2.0769$ kJ/kg$\cdot$K; $T=293.15$ K.
>
> $V=\tfrac16\pi(6)^3=113.1\ \text{m}^3$; $\rho_{air}=\dfrac{101.325}{0.287(293.15)}=1.204$ kg/m$^3$; $\rho_{He}=\dfrac{101.325}{2.0769(293.15)}=0.1664$ kg/m$^3$
>
> Gross lift $=(\rho_{air}-\rho_{He})gV=(1.204-0.1664)(9.81)(113.1)=1151\ \text{N}$ $(1.15\ \text{kN})$
>
> Payload $=1.151-0.60=0.55$ kN
>
> > [!success] Answer
> > Gross lift 1.15 kN; payload 0.55 kN (about 56 kg).

---

## 8. Stability of submerged and floating bodies

A body in equilibrium is **stable** if a small tilt produces a moment that restores it. Two forces act: weight $W$ at the center of gravity **G**, and buoyancy $F_B=W$ at the center of buoyancy **B**. When the body tilts, G stays fixed in the body but B shifts to the centroid of the new displaced volume.

**Submerged body.** The displaced volume does not change shape, so B stays fixed in the body. The body is **stable if G lies below B**, neutral if they coincide, unstable if G is above B (a submarine ballasted low, a balloon with its payload hanging below).

**Floating body.** Tilting changes the shape of the waterline wedge, and B moves **sideways** toward the lowered side. The vertical through the new B cuts the body's axis at the **metacenter M**. The body is stable if **M lies above G**. The distance $\overline{GM}$ is the **metacentric height**:

$$\overline{GM}=\overline{BM}-\overline{BG},\qquad \overline{BM}=\frac{I_{wl}}{V_{disp}}$$

with $I_{wl}$ the second moment of the **waterline area** about the longitudinal axis of tilt, and $V_{disp}$ the displaced volume. The **righting moment** at a small angle $\theta$ is

$$M_R=W\,\overline{GM}\sin\theta$$

![[3.2-13-metacentric-height-stability.png|520]]
*Fig. 13. A floating rectangular body. When it heels, B moves to B' under the lowered side; the vertical through B' meets the axis at M. With M above G the couple of $W$ and $F_B$ restores the body.*

> [!tip] Quick fact
> - Stable if $\overline{GM}>0$ (M above G); unstable if $\overline{GM}<0$. A ship needs $\overline{GM}$ of about 0.3 to 1.5 m; a large $\overline{GM}$ gives a stiff, quick roll.
> - Rectangular barge of beam $b$ and draft $d$: $\overline{BM}=b^2/12d$, independent of length. A wide, shallow-draft hull has a large $\overline{BM}$; a tall, narrow one has a small one and may heel over.
> - Circular cylinder floating upright: $I_{wl}=\pi D^4/64$ and $V=\tfrac{\pi}{4}D^2d$ give $\overline{BM}=D^2/16d$.
> - Load shifted sideways by $x$: $\tan\theta=wx/(W\,\overline{GM})$ for small angles.
> - Metacentric height is measured from the **fixed G**; keel heights are written $KB$, $KG$, $KM$: $\overline{GM}=KB+\overline{BM}-KG$.

> [!example] Worked Example 22. Stability of a barge, shifted load, and a cylinder that rolls over (board-style, built on Section 8)
> (a) A barge 20 m long, 6 m wide and 1.2 m draft has its centre of gravity 2.0 m above the keel. Find $\overline{GM}$, the righting moment at 8 deg, the maximum KG for stability, and the heel when an 80 kN load is moved 3.0 m sideways. (b) A homogeneous cylinder of diameter 1.0 m, length 1.2 m and SG 0.70 floats upright with its axis vertical. Is it stable? What is the minimum SG that makes a cylinder of this length stable?
>
> **(a)** $V=20(6)(1.2)=144$ m$^3$, $W=9.81(144)=1412.6$ kN
>
> $KB=0.6$ m; $\overline{BM}=\dfrac{b^2}{12d}=\dfrac{36}{14.4}=2.50$ m; $KM=3.10$ m
>
> $\overline{GM}=3.10-2.00=1.10\ \text{m}$ (stable)
>
> $M_R=1412.6(1.10)\sin8^\circ=216.3\ \text{kN}\cdot\text{m}$
>
> Maximum KG $=KM=3.10$ m.
>
> Shifting load: $\tan\theta=\dfrac{80(3.0)}{1412.6(1.10)}=0.1544$, $\theta=8.78^\circ$
>
> **(b)** Draft $d=0.70(1.2)=0.84$ m; $KB=0.42$ m; $KG=0.60$ m.
>
> $I_{wl}=\dfrac{\pi(1.0)^4}{64}=0.04909$ m$^4$; $V=\tfrac{\pi}{4}(1.0)^2(0.84)=0.6597$ m$^3$; $\overline{BM}=0.0744$ m
>
> $KM=0.42+0.0744=0.4944$ m; $\overline{GM}=0.4944-0.60=-0.106$ m: **unstable**.
>
> For equilibrium with $\overline{GM}=0$: $\dfrac{sH}{2}+\dfrac{D^2}{16sH}-\dfrac{H}{2}=0$, i.e. $s^2-s+\dfrac{(D/H)^2}{8}=0$. With $D/H=0.8333$ the roots are $s=0.096$ and $s=0.904$; the cylinder is stable for $s\le0.096$ or $s\ge0.904$ and unstable in between, so SG 0.70 rolls over to float on its side. A shorter cylinder ($H=0.60$ m, same $s=0.70$) gives $\overline{GM}=+0.059$ m and is stable.
>
> > [!success] Answer
> > (a) $\overline{GM}=1.10$ m; $M_R=216$ kN$\cdot$m at 8 deg; KG must stay below 3.10 m; the heel is 8.8 deg. (b) Unstable ($\overline{GM}=-0.106$ m); stable only for SG $\le0.096$ or $\ge0.904$ at $H=1.2$ m.

---

## 9. Rigid-body motion of fluids

When a container accelerates, the liquid soon moves with it as a **rigid body**: no relative motion, no shear, so Pascal's law and pressure normal to surfaces still hold. Newton's second law for a fluid element of density $\rho$ under body acceleration gives

$$\nabla p=\rho(\vec g-\vec a)$$

so the pressure gradient is the **effective gravity** $\vec g-\vec a$ times $\rho$. Two results follow for any rigid-body motion: **lines of constant pressure, including the free surface, are perpendicular to $\vec g-\vec a$**, and the pressure increases in the direction of $\vec g-\vec a$ *(Cengel and Cimbala Ch. 3; Hibbeler Ch. 2)*.

### 9.1 Constant linear acceleration

With horizontal acceleration $a_x$ and vertical acceleration $a_z$ (upward positive), the free surface is a plane tilted at

$$\tan\theta=\frac{a_x}{g+a_z}$$

and the pressure at depth $h$ below the free surface measured **vertically** is $p=\rho(g+a_z)h$. For purely horizontal acceleration, $\tan\theta=a/g$ and the surface **rises at the rear** (opposite the acceleration). In a completely **closed full** tank the pressure rises toward the rear by $\rho a$ per metre along the direction of motion: $p_{rear}-p_{front}=\rho aL$.

![[3.2-14-linear-acceleration-tank.png|520]]
*Fig. 14. Open tank accelerating to the right. The free surface tilts up at the rear by $\tfrac12L\tan\theta$ and falls at the front by the same amount (Example 23).*

> [!tip] Quick fact
> - Horizontal $a$: $\tan\theta=a/g$. Upward acceleration $a_z$: pressure $\rho(g+a_z)h$, an apparent increase of weight. Free fall ($a_z=-g$): pressure becomes uniform, zero gauge.
> - The surface passes through the **level of the rest surface at the mid-length** of the tank (volume conserved in a rectangular tank, provided the bottom stays wet and nothing spills).
> - Closed tank full of liquid: no free surface, so use $\Delta p=\rho aL$ along the acceleration; a **gas bubble** or **helium balloon** moves toward the lower pressure, the front of an accelerating car.

> [!example] Worked Example 23. Accelerating tank: spill and pressure (board-style, built on Section 9.1)
> An open rectangular tank 4.0 m long, 2.0 m wide and 1.6 m high holds water to a depth of 1.2 m. It accelerates horizontally along its length at 2.5 m/s$^2$. (a) Find the tilt, the rise at the rear, and whether water spills. (b) Find the volume spilled and the pressure at the bottom rear corner. (c) An elevator accelerates upward at 3.0 m/s$^2$: find the pressure at 2.0 m depth in a tank on it. (d) A closed tank of oil (SG 0.80) 5.0 m long accelerates at 4.0 m/s$^2$: find the pressure difference between rear and front.
>
> **(a)** $\tan\theta=\dfrac{2.5}{9.81}=0.2548$, $\theta=14.3^\circ$
>
> Rise at each end from mid-surface $=\tfrac12(4.0)(0.2548)=0.5097$ m, so the rear surface reaches $1.2+0.5097=1.7097$ m. The rim is at 1.6 m: water **spills** (the freeboard of 0.40 m is less than 0.51 m).
>
> **(b)** Excess above the rim at the rear $=1.7097-1.6=0.1097$ m. The surface cuts the rim at $0.1097/0.2548=0.4304$ m from the rear wall.
>
> Spilled volume $=\tfrac12(0.4304)(0.1097)(2.0)=0.0472$ m$^3$ $(47\ \text{L})$
>
> After the spill the surface just meets the rear rim, so the pressure at the bottom rear corner is $p=9.81(1.6)=15.70$ kPa (the pre-spill figure $9.81(1.7097)=16.77$ kPa is not reached).
>
> **(c)** $p=\rho(g+a_z)h=1000(9.81+3.0)(2.0)=25.62$ kPa, against 19.62 kPa at rest: a factor $1+a_z/g=1.306$.
>
> **(d)** $p_{rear}-p_{front}=\rho aL=800(4.0)(5.0)=16.0\ \text{kPa}$
>
> > [!success] Answer
> > (a) 14.3 deg tilt, 0.51 m rise at the rear; water spills. (b) About 47 L spills; bottom rear pressure 15.7 kPa. (c) 25.6 kPa. (d) 16.0 kPa, higher at the rear.

### 9.2 Rotation about a vertical axis: the forced vortex

A container spun at constant angular velocity $\omega$ about a vertical axis brings the liquid to rotate as a solid body, $v=\omega r$. In the rotating frame the fluid sees gravity downward and the centripetal term $\omega^2r$ outward, so

$$\frac{\partial p}{\partial r}=\rho\omega^2r,\qquad\frac{\partial p}{\partial z}=-\rho g\ \Rightarrow\ p=p_0+\rho\left(\frac{\omega^2r^2}{2}-gz\right)$$

The free surface, a surface of constant pressure, is a **paraboloid of revolution**:

$$z_s=z_0+\frac{\omega^2r^2}{2g}$$

with $z_0$ the height of the surface at the axis. The rise from axis to a wall of radius $R$ is $z=\omega^2R^2/2g$. The pressure at any point is $\gamma$ times the vertical depth below the free surface **directly above it**, plus $p_0$ at the surface.

**Volume.** The volume of liquid in an open cylinder is conserved. The paraboloid volume above the vertex up to the rim height $z$ is **half** of the circumscribed cylinder, so the surface at the wall rises by $z/2$ and at the axis falls by $z/2$ from the rest level $h_0$ (if no liquid spills and the bottom stays covered):

$$h_{axis}=h_0-\frac{\omega^2R^2}{4g},\qquad h_{wall}=h_0+\frac{\omega^2R^2}{4g}$$

![[3.2-15-forced-vortex-paraboloid.png|480]]
*Fig. 15. Open cylinder spun about its axis. The paraboloid vertex falls $z/2$ below the rest level $h_0$ and the wall surface rises $z/2$ above it.*

> [!tip] Quick fact
> - $z=\dfrac{\omega^2R^2}{2g}=\dfrac{v_{wall}^2}{2g}$, with $\omega=2\pi N/60$ for $N$ in rpm.
> - **Spills at the rim** when $h_0+z/2=H$; the **bottom is exposed** at the axis when $z/2=h_0$ (provided the liquid has not spilled first).
> - **Closed full cylinder:** the free surface is imaginary; $p=p_{axis}+\tfrac12\rho\omega^2r^2$, the pressure at the wall is $\tfrac12\rho\omega^2R^2$ above that at the axis. Force on the end disc $=p_{axis}\pi R^2+\tfrac14\rho\omega^2\pi R^4$.
> - **U-tube rotated** about one leg at distance $L$: $\Delta h=\omega^2L^2/2g$ between the two surfaces.

> [!example] Worked Example 24. Spin an open cylinder to the rim; closed cylinder and U-tube (board-style, built on Section 9.2)
> (a) An open cylinder of diameter 0.60 m and height 0.90 m contains water to a depth of 0.55 m. What angular speed brings the water to the rim, and at what speed would the bottom just be exposed if the cylinder were taller? (b) A closed cylinder of radius 0.40 m, completely full of water, turns at 180 rpm; find the pressure at the wall relative to the axis and the extra force on the end cover. (c) A U-tube with legs 0.40 m apart is rotated about one leg at 80 rpm; find the difference of level.
>
> **(a)** Water reaches the rim when $h_0+z/2=H$: $0.55+z/2=0.90$, $z=0.70$ m.
>
> $\omega=\dfrac{\sqrt{2gz}}{R}=\dfrac{\sqrt{2(9.81)(0.70)}}{0.30}=12.35\ \text{rad/s}$, $N=12.35(60)/2\pi=117.9\ \text{rpm}$
>
> Bottom exposed when $z=2h_0=1.10$ m: $\omega=\sqrt{2(9.81)(1.10)}/0.30=15.49$ rad/s (147.9 rpm), which needs a cylinder at least 1.10 m high; at 0.90 m the water would have spilled first.
>
> **(b)** $\omega=180(2\pi)/60=18.85$ rad/s
>
> $p_{wall}-p_{axis}=\tfrac12\rho\omega^2R^2=\tfrac12(1000)(18.85)^2(0.40)^2=28.42\ \text{kPa}$
>
> Extra force on the end disc $=\tfrac14\rho\omega^2\pi R^4=\tfrac14(1000)(355.3)\pi(0.40)^4=7.14\ \text{kN}$
>
> **(c)** $\omega=80(2\pi)/60=8.378$ rad/s; $\Delta h=\dfrac{\omega^2L^2}{2g}=\dfrac{(8.378)^2(0.40)^2}{2(9.81)}=0.572\ \text{m}$
>
> > [!success] Answer
> > (a) 12.35 rad/s (118 rpm) to reach the rim; 15.49 rad/s to expose the bottom if height allows. (b) 28.4 kPa and 7.14 kN. (c) 0.572 m.

---

## 10. Self-checks

> [!question]- 1. Two vessels of different shape, one wide and one narrow, are filled with the same liquid to the same depth over equal base areas. Compare the pressure and the force on the base, and the weight of each vessel's contents.
> > [!success]- Answer
> > Pressure at the base is $\gamma h$ in both, and the force on the base $\gamma hA$ is equal. The weights of the contents differ; the difference is carried by the sloping walls (the hydrostatic paradox). A vessel that widens upward has a base force smaller than the weight of its contents; one that narrows upward has a base force larger.

> [!question]- 2. A vacuum gauge on a tank reads 40 kPa. The barometer reads 98 kPa. Which of 138, 58 and 40 kPa is the absolute pressure, and why is a negative gauge reading possible while a negative absolute reading is not?
> > [!success]- Answer
> > 58 kPa: $98-40$. Gauge pressure is relative to the atmosphere and falls below zero in a partial vacuum, but absolute pressure is relative to perfect vacuum, the lowest possible. A liquid cannot sustain a negative absolute pressure; it cavitates near its vapor pressure.

> [!question]- 3. In a mercury U-tube connected to a pipe of water, a student reads the vertical height of mercury as 0.40 m, but measures 0.46 m along a tube tilted at 30 deg. Which enters $p=\gamma_mh$, and what is the pressure change?
> > [!success]- Answer
> > Only the vertical height enters: $0.46\sin30^\circ=0.23$ m, not 0.46 m. Using the slant length doubles the pressure. For a tube whose legs are vertical the 0.40 m is the vertical difference and $\Delta p=13.6(9.81)(0.40)=53.4$ kPa.

> [!question]- 4. A vertical rectangular gate and a vertical circular gate of the same area lie with their centroids at the same depth. Which has the larger force, and which has the center of pressure closer to its centroid?
> > [!success]- Answer
> > The force $\gamma\bar hA$ is equal. The eccentricity $e=\bar I/(A\bar y)$ is smaller for the shape with the smaller $\bar I$ about the horizontal axis. With the same area and centroid, the circle has the smaller $\bar I$ than a square of the same area ($0.785R^4$ against $0.823R^4$), so its center of pressure is closer to the centroid.

> [!question]- 5. The water surface behind a vertical dam rises from 6 m to 12 m. By what factors do the total force and the overturning moment about the base change?
> > [!success]- Answer
> > $F=\tfrac12\gamma H^2$ grows as $H^2$: factor 4. The moment $\gamma H^3/6$ grows as $H^3$: factor 8. The depth doubling is far more severe for moment than for force.

> [!question]- 6. Why does the horizontal force on a curved surface use the projected area, and why is the vertical force the weight of liquid above it even when the surface is deep in a tank?
> > [!success]- Answer
> > The horizontal component of the force on each element is the pressure times that element's vertical projection, so the sum is the force on the projected vertical plane area, $F_H=\gamma\bar hA_{proj}$. The vertical component of each element is the pressure times its horizontal projection, and the pressure is $\gamma$ times the depth below the free surface, so the sum is the weight of the column between the surface and the free surface, however deep the tank.

> [!question]- 7. A ship moves from seawater into a river. Does it float higher or lower, and does the buoyant force change?
> > [!success]- Answer
> > It floats lower. $F_B=W$ is unchanged, so the displaced volume must rise in the less dense fresh water, by the ratio of the densities (about 2.5 % for seawater of SG 1.025).

> [!question]- 8. A sealed bottle full of water, with one small air bubble, rides on a trolley that accelerates forward. Which way does the bubble move relative to the bottle?
> > [!success]- Answer
> > Forward. The pressure rises toward the rear of the bottle, since $\nabla p=\rho(\vec g-\vec a)$, and a body less dense than the water goes toward the lower pressure, the front. A helium balloon in an accelerating car does the same.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Pressure at a depth, gauge to absolute, layered liquids**

- **Spot it:** "pressure at the bottom", "absolute pressure at a depth", a tank with oil over water, a depth in furlongs, ft or m of liquid, units in psi, kPa, kg/cm$^2$ or psf.
- **3-Minute Steps:**
  1. Convert depths and pressures to **one system** first (m and kPa, or ft and psf).
  2. $p_{gauge}=\gamma_w\sum\mathrm{SG}_ih_i$ with $\gamma_w=9.81$ kN/m$^3$ (62.4 lbf/ft$^3$).
  3. Add the atmosphere only if the problem asks for **absolute**: 101.325 kPa or 14.7 psi.
  4. For a column of liquid giving a pressure: $h=p/\gamma$.
- **Traps & conventions:** a second liquid layer contributes $\mathrm{SG}\,h$ for **its own height only**; gauge pressure at the bottom of an open tank has no atmosphere; "furlong" is 201.168 m; 1 kg/cm$^2$ is 98.07 kPa.
- **Sanity check:** water gives about 10 kPa per metre and about 0.43 psi per foot.

**Pattern 2. Barometer, vacuum and altitude**

- **Spot it:** "barometer reads", "vacuum gauge", "altitude", "height of mercury column".
- **3-Minute Steps:**
  1. $p_{atm}=\rho_{Hg}gh$ (13.6 or 13.595); convert to kPa.
  2. Absolute $=p_{atm}-p_{vac}$, or $p_{atm}+p_{gauge}$.
  3. Altitude: $\Delta z=\Delta p/(\rho_{air}g)$ when a constant air density is given; $\Delta z=(RT/g)\ln(p_1/p_2)$ when the atmosphere is isothermal.
- **Traps & conventions:** a vacuum **in mm Hg** is subtracted from the barometer in mm Hg before converting; with a non-standard $g$ (such as 9.7 m/s$^2$) the mercury column no longer reads 101.325 kPa at 760 mm; mercury density depends on temperature if a problem gives it.
- **Sanity check:** 1 mm Hg is 0.1333 kPa, 760 mm is 101.3 kPa; about 12 m of air per millibar near sea level.

**Pattern 3. Manometers: U-tube, differential, inclined**

- **Spot it:** a sketch with mercury and several liquids, heights in cm, in. or m; "pressure difference between A and B".
- **3-Minute Steps:**
  1. Mark every interface and its **elevation**.
  2. Walk from the known end: **down adds $\gamma h$, up subtracts $\gamma h$**.
  3. Use $\gamma=\mathrm{SG}\times9.81$ for each liquid; end at the second known pressure.
  4. Inclined tube: replace $h$ by $L\sin\theta$ (and add the reservoir drop if it is given).
- **Traps & conventions:** using the length along an inclined tube; including the gas column; forgetting that the open end is **gauge**; mixing mm and m.
- **Sanity check:** every term in the walk is of the order of 10 to 100 kPa for mercury, 1 to 10 kPa for water; a result larger than the mercury column can give is wrong.

**Pattern 4. Hydraulic press and pistons**

- **Spot it:** two pistons, areas or diameters, a force on one.
- **3-Minute Steps:** $F_2=F_1(D_2/D_1)^2$; stroke $s_2=s_1(D_1/D_2)^2$; if the pistons are at different levels add $\gamma\Delta h$ to the pressure.
- **Traps & conventions:** diameters squared, not the ratio of diameters; weights of the pistons if given.
- **Sanity check:** work in equals work out.

**Pattern 5. Force and center of pressure on a plane surface**

- **Spot it:** "force on a gate, plate, wall", "depth of center of pressure", a gate on a slope.
- **3-Minute Steps:**
  1. Find $A$ and the **centroid depth** $\bar h$ (vertical, to the free surface).
  2. $F=\gamma\bar hA$.
  3. $y_p=\bar y+\bar I/(A\bar y)$ with $\bar y=\bar h/\sin\theta$ along the slope; vertical plate: $y_p=\bar h+\bar I/(A\bar h)$.
  4. Rectangles with the top at the surface: $F=\tfrac12\gamma bh^2$ at $2h/3$.
- **Traps & conventions:** $\bar I$ about the **centroidal horizontal axis**, in the plane of the plate; slope distances for $y_p$; subtract the atmosphere (it cancels, so use gauge).
- **Sanity check:** the center of pressure lies below the centroid, usually by 5 to 15 % of the depth for a deep plate.

**Pattern 6. Gates, hinges, latches and dams**

- **Spot it:** "hinged at", "force P to open", "latch", "overturning", "per metre of width".
- **3-Minute Steps:** (1) $F$ and $y_p$ from Pattern 5; (2) arm of $F$ **from the hinge to the CP along the gate**; (3) $\sum M_{hinge}=0$; (4) for a dam, $F=\tfrac12\gamma H^2$ at $H/3$, moment $\gamma H^3/6$.
- **Traps & conventions:** per metre of width means $b=1$ m; a gate with the latch at the **top** and a hinge at the bottom has the arm to the CP **from the bottom**.
- **Sanity check:** the latch force on a vertical gate hinged at the surface is $\tfrac23F$.

**Pattern 7. Force on a curved surface**

- **Spot it:** arc, quadrant, semicircle, cylinder, dome, gate with curved face.
- **3-Minute Steps:** (1) $F_H=\gamma\bar h_{proj}A_{proj}$ on the vertical projection; (2) $F_V=\gamma\times$ volume above the surface up to the free surface; (3) $F=\sqrt{F_H^2+F_V^2}$, direction through the centre for an arc.
- **Traps & conventions:** projected area, not the curved area; imaginary volume if the water is on the other side; extend to the free surface even if the liquid is not there.
- **Sanity check:** for a quadrant of radius $R$ with the surface at the top, $F_V/F_H=\pi/2$.

**Pattern 8. Buoyancy: floating, weighing, composite**

- **Spot it:** "floats", "weighs in water", "iceberg", "cube in mercury", "balloon", "loaded barge".
- **3-Minute Steps:**
  1. Float: $W=F_B$; submerged fraction $=\mathrm{SG}_b/\mathrm{SG}_f$.
  2. Weighed: $F_B=W_{air}-W_{water}$; $\mathrm{SG}=W_{air}/F_B$; $V=F_B/\gamma$.
  3. Two liquids: $\mathrm{SG}_b=x\,\mathrm{SG}_2+(1-x)\mathrm{SG}_1$.
  4. Balloon: $(\rho_{air}-\rho_{gas})gV-W_{envelope}$.
- **Traps & conventions:** a rod "length submerged" for a **vertical** float uses length ratios; grams vs newtons in "weight" questions; tension in the supporting cord $T=W-F_B$.
- **Sanity check:** a body with SG above 1 cannot float in water alone; the submerged fraction is never above 1.

**Pattern 9. Stability of floating bodies**

- **Spot it:** "metacentric height", "stable?", "maximum height of the center of gravity".
- **3-Minute Steps:** (1) draft $d=W/(\gamma A_{wl})$; (2) $KB=d/2$ (rectangular); (3) $\overline{BM}=I/V$; (4) $\overline{GM}=KB+\overline{BM}-KG$; (5) stable if $>0$.
- **Traps & conventions:** $I$ about the axis of **tilt**; $\overline{GM}$ is measured from G, not from the keel; a submerged body needs B above G.
- **Sanity check:** $\overline{BM}=b^2/12d$ for a barge; a wide beam and a shallow draft help.

**Pattern 10. Trapped air under water (Boyle's law)**

- **Spot it:** "can", "bell", "inverted", "open end down", "bubble", "container lowered until the pressure doubles".
- **3-Minute Steps:** (1) absolute pressures; (2) $p_1V_1=p_2V_2$; (3) $p_2=p_{atm}+\gamma\,(\text{depth of the inner water level})$; (4) solve the (often quadratic) equation for the water rise.
- **Traps & conventions:** gauge pressure in Boyle's law; using the rim depth instead of the inner water level.
- **Sanity check:** water rises less than the depth ratio $p_{atm}/p_2$ would suggest.

**Pattern 11. Rigid-body motion**

- **Spot it:** "accelerates", "decelerates", "spills", "rpm", "rotating", "paraboloid".
- **3-Minute Steps:** (1) horizontal $a$: $\tan\theta=a/g$, tilt about mid-length; (2) vertical $a_z$: $p=\rho(g+a_z)h$; (3) rotation: $z=\omega^2R^2/2g$, surface rises $z/2$ at the wall and falls $z/2$ at the axis; (4) pressure $=\gamma\times$ depth below the surface above the point.
- **Traps & conventions:** rpm to rad/s ($\times2\pi/60$); the surface rises at the **rear** when the vehicle speeds up; a closed vessel has no free surface, use $\Delta p=\rho aL$ or $\tfrac12\rho\omega^2r^2$.
- **Sanity check:** $a=g$ gives 45 deg; the paraboloid volume above its vertex is half the circumscribed cylinder.

---

## Appendix A. Formula sheet

**Pressure and Pascal's law**

| Quantity | Relation |
|---|---|
| Pressure | $p=F/A$; 1 Pa = 1 N/m$^2$ |
| Hydraulic press | $F_2=F_1A_2/A_1$; $s_2=s_1A_1/A_2$ |
| Hydrostatic equation | $dp/dz=-\gamma$; $p=p_0+\gamma h$; $h=p/\gamma$ |
| Layered liquids | $p=p_0+\gamma_w\sum\mathrm{SG}_ih_i$ |
| Absolute, gauge, vacuum | $p_{abs}=p_{atm}+p_g=p_{atm}-p_{vac}$ |
| Barometer | $p_{atm}=\gamma_{Hg}h$; with vapor pressure $p_{atm}=\gamma h+p_v$ |
| Isothermal atmosphere | $p=p_0e^{-g\Delta z/RT}$; $\Delta z=(RT/g)\ln(p_0/p)$ |
| Standard atmosphere | $p=p_0(1-Bz/T_0)^{g/RB}$, $B=6.5$ K/km, exponent 5.26 |
| Unit identities | 1 atm = 101.325 kPa = 760 mm Hg = 29.92 in Hg = 14.696 psi = 10.33 m H$_2$O |

**Manometers**

| Quantity | Relation |
|---|---|
| Walking rule | down: $+\gamma h$; up: $-\gamma h$; vertical distances only |
| Open U-tube | $p=\gamma_mh_m-\gamma_fh_f$ |
| Inclined | $\Delta p=\gamma_mL(\sin\theta+a/A)$ |

**Plane surfaces**

| Quantity | Relation |
|---|---|
| Resultant force | $F=\gamma\bar hA=p_cA$ |
| Center of pressure | $y_p=\bar y+\bar I/(A\bar y)$; $h_p=\bar h+\bar I\sin^2\theta/(A\bar h)$ |
| Vertical rectangle, top at surface | $F=\tfrac12\gamma bh^2$ at $\tfrac23h$ |
| Centroid and $\bar I$ | rectangle $bh^3/12$; triangle $bh^3/36$; circle $\pi D^4/64$; semicircle $0.1098R^4$, $\bar y=4R/3\pi$ |
| Dam | $F=\tfrac12\gamma H^2$ at $H/3$; $M=\gamma H^3/6$ |

**Curved surfaces, buoyancy, stability**

| Quantity | Relation |
|---|---|
| Horizontal component | $F_H=\gamma\bar h_{proj}A_{proj}$ |
| Vertical component | $F_V=\gamma V_{above}$ through the volume's centroid |
| Resultant | $F=\sqrt{F_H^2+F_V^2}$, $\tan\alpha=F_V/F_H$ |
| Buoyancy | $F_B=\gamma_fV_{disp}$ through B |
| Float | $\mathrm{SG}_b/\mathrm{SG}_f=V_{disp}/V$ |
| Apparent weight | $W_{app}=W-F_B$ |
| Metacentric height | $\overline{GM}=\overline{BM}-\overline{BG}=KB+I/V-KG$ |
| Righting moment | $M_R=W\overline{GM}\sin\theta$; load shift $\tan\theta=wx/(W\overline{GM})$ |

**Rigid-body motion**

| Quantity | Relation |
|---|---|
| General | $\nabla p=\rho(\vec g-\vec a)$ |
| Linear | $\tan\theta=a_x/(g+a_z)$; $p=\rho(g+a_z)h$; closed tank $\Delta p=\rho aL$ |
| Forced vortex | $\omega=2\pi N/60$; $z_s=\omega^2r^2/2g$; $p=p_0+\rho(\omega^2r^2/2-gz)$ |
| Vortex in an open cylinder | rim rise $z=\omega^2R^2/2g$; wall $+z/2$, axis $-z/2$ |

---

## Appendix B. Board traps

1. **Gauge against absolute.** Gauge for the force on a gate, a wall or a dam (the atmosphere cancels); absolute for Boyle's law and any gas equation.
2. **Vertical, not slant, heights.** In a manometer, a layer or a depth to the centroid, only the vertical distance counts.
3. **Specific gravity layer by layer.** Pressure under layers is $\gamma_w\sum\mathrm{SG}_ih_i$; using the top layer's SG for the whole depth is the commonest slip.
4. **9.81 against 9.807 against 9.8.** Results differ by 0.03 % and 0.1 %; only close choices expose it. Use the value the problem or its key implies; use 9.81 when nothing says otherwise.
5. **Atmospheric values.** 101.325, 101.3, 101 kPa; 14.7 and 14.696 psi; 760 mm Hg; 29.92 in Hg. A key may use any; compute with the value the problem gives.
6. **Mercury density.** SG 13.6 and 13.595 differ by 0.04 %; a temperature-dependent density (about 13 546 at 20 deg C) will only be used if a problem states it.
7. **Center of pressure along the slope.** $y_p$ is measured along the plane; the vertical depth is $y_p\sin\theta$.
8. **$\bar I$ about the centroidal axis**, not about the surface line or the base. Parallel-axis transfer is built into the formula.
9. **Moment arm to the hinge.** Arm of $F$ is hinge-to-CP, not hinge-to-centroid; for a gate with the hinge at the bottom the arm is shorter than half the length.
10. **Triangle orientation.** Apex at the surface: CP at $3h/4$; base at the surface: CP at $h/2$. The centroid is at $2h/3$ and $h/3$ respectively.
11. **Projected area on curved surfaces.** $F_H$ uses the vertical projection; $F_V$ uses the volume to the free surface, which may be imaginary.
12. **Per metre of width.** Use $b=1$; and when the full width is given, multiply once.
13. **Floating body in a stability question.** $\overline{GM}$ uses the waterline inertia about the tilt axis, $\overline{BM}=I/V$; for roll about the long axis $I=Lb^3/12$, with the **beam** cubed.
14. **Vertical rod in a floating problem.** A statics answer; stability is not guaranteed (Example 22).
15. **Rotation units.** rpm to rad/s before $\omega^2R^2/2g$; the surface at the wall rises **half** of $z$ above the rest level.
16. **Rest-level reference.** In accelerated and rotating tanks, volume conservation fixes the surface height at mid-length or by the half-cylinder rule; do not measure from the bottom corner.

---

## Appendix C. Source index

**Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed. (2021)**, and **Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*.** The source textbook was not readable in this environment, so the sections below are cited at chapter level only and page numbers have not been checked against the printed books.

| Chapter | Content | Section |
|---|---|---|
| Hibbeler Ch. 2, Cengel and Cimbala Ch. 3 | Pressure, Pascal's law, variation with depth, atmosphere | 1, 2 |
| Hibbeler Ch. 2, Cengel and Cimbala Ch. 3 | Absolute and gauge pressure, barometer, manometers | 3, 4 |
| Hibbeler Ch. 2, Cengel and Cimbala Ch. 3 | Hydrostatic force on plane and curved surfaces | 5, 6 |
| Hibbeler Ch. 2, Cengel and Cimbala Ch. 3 | Buoyancy and stability | 7, 8 |
| Hibbeler Ch. 2, Cengel and Cimbala Ch. 3 | Fluids in rigid-body motion | 9 |

**PIPE Reviewer, Day 5 lesson, Fluid Mechanics (deck pages)**

| Pages | Content | Section |
|---|---|---|
| 17 | Pressure, Pascal's law, mechanical advantage | 1 |
| 18 | Variation of pressure with depth, layered fluids | 2.2 |
| 19-20 | Examples 5 and 6: pressure at a point, oil and water layers | Example 2 |
| 21-22 | Manometer sign convention, differential manometer | 4 |
| 23 | Example 7: vacuum pump limit and barometric pressure | 3 |
| 24-25 | Examples 8 and 9: closed tank with U-tube, inclined manometer | Example 10 |
| 26-29 | Hydrostatic force, shape properties, center of pressure | 5.1 |
| 30-31 | Examples 10 and 11: sluice gate latch, inclined gate | Examples 12, 13 |
| 65-66 | Buoyancy, body in two fluids | 7.1 |
| 67-68 | Examples 22 and 23: crown, floating block | Example 19 |
| 1-16, 32-64, 69-end | Properties, continuity, Bernoulli, orifice, drag, fuels | not used (other topics; see [[Fluid Properties and Fundamentals]], [[Fluid Kinematics, Bernoulli, Energy and Momentum]]) |

[^g-habit]: Board keys use 9.81, 9.807 and 9.8 interchangeably, and mercury as 13.6 or 13.595. The difference is below 0.1 % in each case. Solve with the constants the problem gives; when none are given use 9.81 and 13.6.
[^vp-label]: The reviewer's Example 7 (p. 23) calls the vapor pressure of water at 20 deg C "pump pressure"; the quantity in the problem is the vapor pressure, 2.34 kPa, which is the pressure at the closed top of the water column when the pump lifts water to its limit.
