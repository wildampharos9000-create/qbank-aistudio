---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Fluid statics & pressure"
subtopic:
  - Manometers & pressure measurement
  - Pressure-depth relations
  - Buoyancy & flotation
  - Continuity & Bernoulli
  - Jets, momentum & forces
  - Differential-pressure meters
  - Friction & head losses
  - Reynolds number & flow regimes
concepts:
  - density, specific weight, specific gravity, viscosity
  - absolute and gage pressure, P = wh
  - U-tube manometers with one or two liquids
  - Boyle's law with hydrostatic pressure
  - buoyancy, apparent weight, floating bodies
  - continuity and the energy (Bernoulli) equation with head loss
  - venturi meter, orifice coefficients, pitot tube
  - jet power and jet force
  - Darcy-Weisbach head loss, Reynolds number, laminar and turbulent flow
sources:
  - "ALCO, Philippine ME board problems with solutions, Fluid Mechanics (Fluid 1 to 29), PDF pp. 161-170, printed pp. 314-330"
  - "Standard textbook theory (Cengel and Cimbala; Sta. Maria; Streeter), marked in the text"
status: unread
board-subject: PIPE
tags:
  - fluid-mechanics
  - reading-pack
  - hydrostatics
  - bernoulli
  - pipe-flow
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Statics]]"
  - "[[Pipe Flow, Losses and Networks]]"
---
# Fluid Statics, Flow and Pipe Losses

> [!abstract] Overview
> - **Section 1** fixes the fluid properties and the unit conventions the board problems use (lb versus lbf, 62.4 lb/ft³, 7.481 gal/ft³).
> - **Section 2** covers pressure, gage and absolute, and manometers (Examples 1 and 2).
> - **Section 3** covers buoyancy and floating bodies (Example 3).
> - **Section 4** gives continuity and the energy equation with elevation and head loss (Example 4).
> - **Section 5** treats the venturi meter, orifice and pitot tube (Example 5).
> - **Section 6** treats jet power and jet force (Example 6).
> - **Section 7** treats pipe friction and the Reynolds number (Examples 7 and 8).

**Sources.** The teaching text is standard theory, marked *(standard textbook result)*. The worked examples are the Philippine board problems of the ALCO review book, chapter Fluid Mechanics (Fluid 1 to 29, ME board exams 1995 to 1999), cited as *(ALCO, Fluid Mechanics No. n, p. n)* with the book's printed page numbers. The book has no teaching text of its own.

**How to read this pack.** Nearly every board item is one of four lines: $P = wh$ (pressure from depth), $A_1V_1 = A_2V_2$ (continuity), $\dfrac{P_1}{w} + \dfrac{V_1^2}{2g} + z_1 = \dfrac{P_2}{w} + \dfrac{V_2^2}{2g} + z_2 + h_L$ (energy), and $h_f = f\dfrac{L}{D}\dfrac{V^2}{2g}$ (friction). The sections below show where each one applies. Unit handling is the other half of the work, so Section 1 comes first.

**Assumed background.** Statics and the work-energy idea from physics; gas laws from Thermodynamics 1. Question-bank notes: [[Fluid properties]], [[Fluid statics & pressure]], [[Fluid flow & energy equations]], [[Pipe flow & losses]], [[Flow measurement]].

## 1. Fluid properties and units

*(standard textbook result)*

A **fluid** deforms continuously under any shear stress. A **liquid** is nearly incompressible; a **gas** is not.

> [!info] Density, specific weight, specific gravity
> - **Density** $\rho$ (kg/m³): mass per unit volume. Water: **1000 kg/m³**.
> - **Specific weight** $w = \rho g$ (N/m³ or lbf/ft³). Water: **9.81 kN/m³** or **62.4 lbf/ft³**.
> - **Specific gravity** $SG$: ratio of the density (or specific weight) of the fluid to that of water at 4 °C. Dimensionless. Mercury: **13.6**.
> - **Specific volume** $v = 1/\rho$.

> [!tip] Quick fact
> In English units the pound has two meanings. **lb** is mass and **lbf** is force, and at sea level 1 lb of mass weighs 1 lbf. The board books write "62.4 lb/ft³" for water and treat it as a **weight** density, so $P = wh$ with $w = 62.4$ gives lbf/ft². Convert to psi by dividing by **144**.

> [!info] Viscosity
> **Dynamic viscosity** $\mu$ is the ratio of shear stress to velocity gradient, $\tau = \mu\,dV/dy$ (Newton's law of viscosity). Units: Pa·s; 1 poise = 0.1 Pa·s. **Kinematic viscosity** $\nu = \mu/\rho$ (m²/s); 1 stokes = $10^{-4}$ m²/s. Water at 20 °C: $\nu \approx 1.0 \times 10^{-6}$ m²/s.
>
> Liquid viscosity **falls** as temperature rises; gas viscosity **rises**. Viscosity is almost independent of pressure.

> [!tip] Quick fact
> A **Newtonian fluid** has a constant $\mu$ (water, air, light oils). Viscosity is the property that measures **resistance to flow**; surface tension is the property that makes a liquid surface act as a stretched membrane.

> [!tip] Conversions used on the board
> 1 ft³ = **7.481 gal**; 1 hp = **33,000 ft·lbf/min** = 0.746 kW; 1 atm = 14.7 psia = 101.325 kPa; 1 mile = 5280 ft; 1 mi/h = 1.467 ft/s.

## 2. Pressure and manometers

![[fm-01-manometer.png|420]]
*Fig. 1. U-tube manometer, where the liquid column $h$ balances the pressure difference between the two arms.*

*(standard textbook result)*

In a fluid at rest, pressure increases with depth at the rate of the specific weight: $\Delta P = w\,\Delta h$. At the same level in one connected fluid, the pressure is the same. The pressure at depth $h$ below an open surface is

$$P_{gage} = wh,\qquad P_{abs} = P_{gage} + P_{atm}.$$

> [!info] Head
> The **head** $h = P/w$ is the pressure expressed as a height of the fluid. The same pressure is a different head in a different fluid: head in mercury = head in water divided by 13.6.

**Reading a manometer.** Start at one end with the known pressure, add $wh$ when moving **down** through a liquid, subtract $wh$ when moving **up**, and finish at the other end. For a simple U-tube with gas above the liquid (the gas weight is negligible), $P_1 - P_2 = w_{liquid}\,h$. When the manometer liquid is a **mixture**, its specific weight is the mass-weighted or volume-weighted average, and the volume basis must be stated.

> [!example] Worked Example 1. Manometer with a mixed liquid (ALCO Fluid 9)
> The fluid in a manometer tube is 60% water and 40% alcohol (SG = 0.8). What is the height difference if a pressure of 6.2 psi is applied across the two ends? *(ALCO, Fluid Mechanics No. 9, p. 319)*
>
> **1. Specific gravity of the mixture** (volume fractions, as the board answer implies)
>
> $SG = 0.60(1) + 0.40(0.8) = 0.92$, so $w = 0.92(62.4) = 57.41$ lbf/ft³.
>
> **2. Height**
>
> $h = \dfrac{\Delta P}{w} = \dfrac{6.2(144)}{57.41} = 15.55$ ft $= 186.6$ in.
>
> > [!success] Answer
> > About **186 in** (choice B).[^ex1]

[^ex1]: The book's solution uses $w = 62.4(0.8)$ only, ignoring the water share, and gets 214.6 in (choice D). The mixture value, 186.6 in, is the keyed choice B and matches the question bank.

> [!example] Worked Example 2. Trapped air plus hydrostatic pressure (ALCO Fluid 11, Fluid 10, Fluid 3)
> **(a) Fluid 11.** An empty open can 30 cm high and 10 cm in diameter is pushed, open end down, into water until its top is 50 cm below the surface. Find the water level inside the can. *(ALCO, Fluid Mechanics No. 11, p. 320)*
>
> The open end is at $0.5 + 0.3 = 0.8$ m depth. Let $x$ be the rise of water inside the can. The air, initially 30 cm long at 101.325 kPa, is compressed at constant temperature (Boyle). The air pressure equals the water pressure at the inner surface, at depth $(0.8 - x)$ m:
>
> $101.325 + 9.81(0.8 - x) = \dfrac{101.325(0.3)}{0.3 - x}$
>
> Solving the quadratic gives $x = 0.02104$ m $= 2.10$ cm.[^ex2]
>
> **(b) Fluid 10.** An air bubble rises from 5 m depth in a well at 25 °C to the surface at 27 °C. Atmospheric pressure is 101.528 kPa. Find the percent increase in volume. *(ALCO, Fluid Mechanics No. 10, p. 319)*
>
> $P_1 = 9.81(5) + 101.528 = 150.578$ kPa. From $\dfrac{P_1V_1}{T_1} = \dfrac{P_2V_2}{T_2}$:
>
> $\dfrac{V_2}{V_1} = \dfrac{150.578}{101.528}\cdot\dfrac{300}{298} = 1.4931$, an increase of **49.3%** (choice A).[^ex2b]
>
> **(c) Fluid 3.** A closed container (8 in by 12 in) held upright is lowered until the air inside is at 15.5 psia. Depth of the inner water surface below the free surface: $P_{gage} = 15.5 - 14.7 = 0.8$ psi, $h = 0.8(144)/62.4 = 1.846$ ft $= 22.15$ in. *(ALCO, Fluid Mechanics No. 3, p. 315)*
>
> > [!success] Answer
> > (a) 2.10 cm, (b) 49.3%, (c) 22.15 in (choice A, 22 in).

[^ex2]: The book's quadratic carries the constant 30.3795 (a digit swap of $101.325 \times 0.3 = 30.3975$) and prints 2.12 cm. The correct constant gives 2.10 cm; the keyed choice is B, 2.12 cm, and the difference is below the choice spacing.
[^ex2b]: The book writes $P_1 = 150.378$ kPa (it should be 150.578) and prints 49.10%. The correct arithmetic gives 49.31%, which is the keyed choice A, 49.3.

> [!tip] Quick fact
> The weight of a gas column is neglected in a manometer. Pressure at the **bottom of a layered column** is the sum of $w_ih_i$ for each layer: 3 m of oil (SG 0.82) over 6 m of water gives $0.82(9.81)(3) + 9.81(6) = 83$ kPa *(ALCO, Fluid Mechanics No. 25, p. 327)*.

## 3. Buoyancy and floating bodies

![[fm-02-buoyancy.png|420]]
*Fig. 2. Buoyant force on a floating body and on a body weighed in water.*

*(standard textbook result)*

**Archimedes' principle.** A body wholly or partly immersed in a fluid is pushed up by a force equal to the weight of the fluid it displaces: $B = w_{fluid}V_{displaced}$. The force acts at the centre of gravity of the displaced volume, the **centre of buoyancy**.

- **Floating at rest:** $W = B$, so $w_{body}V_{body} = w_{fluid}V_{submerged}$ and the submerged fraction is $SG_{body}/SG_{fluid}$.
- **Held under water, or weighed in water:** apparent weight $= W - B$.
- **Just sinking (loaded to rest at the bottom):** total weight $=$ buoyant force at full draft.

> [!info] Stability of a floating body
> A floating body is stable when the **metacentre** M lies **above** the centre of gravity G. The metacentric height $GM = I/V_{displaced} - BG$ with $I$ the second moment of the waterline area.

> [!example] Worked Example 3. Apparent weight and floating loads (ALCO Fluid 28, 6, 21, 29, 12)
> **(a) Fluid 28.** An object weighs 90 N in air and 50 N in water. Find its specific gravity. *(ALCO, Fluid Mechanics No. 28, p. 329)*
>
> $B = 90 - 50 = 40$ N, so $V = 40/9810 = 0.004077$ m³ and $SG = W/B = 90/40 = 2.25$ (choice C).[^ex3a]
>
> **(b) Fluid 6.** A stone weighs 19.9 lb in air and 12.4 lb in water. Density? *(ALCO, Fluid Mechanics No. 6, p. 317)*
>
> $B = 7.5$ lb, $V = 7.5/62.4 = 0.1202$ ft³, density $= 19.9/0.1202 = 165.6$ lb/ft³ $= 2653$ kg/m³ (the book keeps 62.4 lb/ft³ = 1000 kg/m³). This is nearest to choice A.[^ex3b]
>
> **(c) Fluid 29.** An open box 7.6 m by 3 m by 3.7 m, weighing 350 kN, floats in fresh water. Load of stone that makes it rest on the bottom (box full depth under water): $350 + W_s = 9.81(7.6)(3)(3.7)$, so $W_s = 477.57$ kN (choice D). *(ALCO, Fluid Mechanics No. 29, p. 330)*
>
> **(d) Fluid 12.** A 24 in rod of 1 in² section and SG 0.6 floats upright: $0.6(24) = L$, so $L = 14.4$ in (choice A). *(ALCO, Fluid Mechanics No. 12, p. 321)*
>
> **(e) Fluid 21.** A 64 kg man just submerges a flat raft 30 cm thick in sea water (SG 1.03). Neglecting raft weight, $64 = 1030(0.3)A$, so $A = 0.207$ m².[^ex3c] *(ALCO, Fluid Mechanics No. 21, p. 325)*
>
> > [!success] Answer
> > (a) 2.25, (b) about 2653 kg/m³, (c) 477.6 kN, (d) 14.4 in, (e) 0.207 m².

[^ex3a]: The book's working line reads "BF = 90 - 40 = 50 N". The weight in water is 50 N, so BF is 40 N. The book's volume 0.00408 m³ and SG 2.249 already use 40 N, so only the printed line is wrong.
[^ex3b]: The book prints 2,653.2 kg/m³ (1000/62.4 conversion gives 2653.3; the exact 16.0185 kg/m³ per lb/ft³ gives 2652.2). The printed choices, led by 2,651.2, are slightly off from all three; choice A is the intended one.
[^ex3c]: The book writes $64 = 1.03(1000)(0.3A)$ and then prints $A = 0.062$ m² (choice D). That equation gives 0.207 m²; the book multiplied by 0.3 a second time. The printed choice C, 0.173 m², is also not 0.207, so the item as printed has no matching choice. The answer 0.207 m² is the one the physics gives.

## 4. Continuity and the energy equation

![[fm-03-energy-line.png|440]]
*Fig. 3. Energy line and hydraulic grade line of a uniform pipe. The gap between them is the velocity head; their common drop is the friction head loss.*

*(standard textbook result)*

For steady flow of an incompressible fluid, **continuity** gives

$$Q = A_1V_1 = A_2V_2,\qquad \dot m = \rho Q.$$

The **energy equation** between sections 1 and 2 is

$$\frac{P_1}{w} + \frac{V_1^2}{2g} + z_1 = \frac{P_2}{w} + \frac{V_2^2}{2g} + z_2 + h_L.$$

With $h_L = 0$ it is **Bernoulli's equation**. Each term is a head in metres or feet: **pressure head**, **velocity head** and **elevation head**. A pump between 1 and 2 adds $h_p$ on the left; a turbine removes $h_t$ on the left side of the equation (adds it to the right).

> [!tip] Quick fact
> The **velocity head** is $V^2/2g$. For $V = 10$ m/s it is 5.10 m; for 18 m/s it is 16.51 m *(ALCO, Fluid Mechanics No. 13 and 17, p. 321 and p. 323)*. The **energy** at any section of a pipeline depends on height above the datum, pressure, velocity and density *(ALCO, Elements No. 9, p. 333)*.

> [!example] Worked Example 4. Pressure change and head loss between two points (ALCO Fluid 16, 27, 26)
> **(a) Fluid 16.** Water flows downward at 0.02 m³/s in a vertical tapered pipe, 0.08 m at the top and 0.04 m at the bottom, 1.5 m high. Find $P_1 - P_2$. *(ALCO, Fluid Mechanics No. 16, p. 322)*
>
> $V_1 = \dfrac{0.02}{(\pi/4)(0.08)^2} = 3.979$ m/s, $V_2 = \dfrac{0.02}{(\pi/4)(0.04)^2} = 15.915$ m/s, and $z_2 - z_1 = -1.5$ m.
>
> $\dfrac{P_1 - P_2}{w} = \dfrac{15.915^2 - 3.979^2}{2(9.81)} - 1.5 = 12.105 - 1.5 = 10.605$ m, so $P_1 - P_2 = 9.81(10.605) = 104.0$ kPa (choice A).
>
> **(b) Fluid 27.** A 300 mm pipe carries 200 L/s. Point 1 has 280 kPa; point 2, 3.4 m below point 1, has 300 kPa. Same diameter, so the velocity heads cancel:
>
> $h_L = \dfrac{P_1 - P_2}{w} + (z_1 - z_2) = \dfrac{280 - 300}{9.81} + 3.4 = 1.36$ m (choice D, 1.4 m). *(ALCO, Fluid Mechanics No. 27, p. 329)*
>
> **(c) Fluid 26.** A 200 mm pipe reduces to 100 mm, horizontal, 0.04 m³/s, $P_1 = 600$ kPa. $V_1 = 1.273$, $V_2 = 5.093$ m/s, so $P_2 = 600 - \dfrac{1000(5.093^2 - 1.273^2)}{2\,(1000)} = 587.8$ kPa (choice A, 588 kPa). *(ALCO, Fluid Mechanics No. 26, p. 328)*
>
> > [!success] Answer
> > (a) 104 kPa, (b) 1.36 m, (c) 587.8 kPa.

## 5. Flow measurement: venturi, orifice, pitot tube

![[fm-04-venturi.png|440]]
*Fig. 4. Venturi meter: the throat speeds the flow up and the static pressure falls by $\frac{w}{2g}(V_2^2 - V_1^2)$.*

*(standard textbook result)*

**Venturi meter.** A gradual contraction (the throat) in a pipe. From continuity and Bernoulli between the pipe and the throat, with horizontal flow and no loss,

$$P_1 - P_2 = \frac{w}{2g}\left(V_2^2 - V_1^2\right),\qquad Q_{ideal} = A_2\sqrt{\frac{2g\,\Delta h}{1 - (A_2/A_1)^2}}.$$

The actual flow is $Q = C_v\,Q_{ideal}$ with the venturi coefficient close to 0.98.

> [!info] Orifice coefficients
> - **Coefficient of velocity** $C_v = V_{actual}/V_{ideal}$ (friction loss in the jet).
> - **Coefficient of contraction** $C_c = A_{jet}/A_{orifice}$ (area at the vena contracta over the orifice area).
> - **Coefficient of discharge** $C_d = C_cC_v$, and $Q = C_dA_o\sqrt{2gH}$.

> [!info] Pitot tube
> A pitot tube measures the stagnation pressure; with the static pressure it gives the local velocity $V = \sqrt{2(P_0 - P)/\rho}$. With a manometer of heavier liquid, $P_0 - P = (w_m - w)h$.

> [!example] Worked Example 5. Venturi and the car-speed manometer (ALCO Fluid 1, 23, 5)
> **(a) Fluid 1.** A perfect venturi, 1.8 in throat in a 5 in horizontal pipe, passes 80 lb/s of water. Find the pressure difference between pipe and throat. *(ALCO, Fluid Mechanics No. 1, p. 314)*
>
> $Q = 80/62.4 = 1.282$ ft³/s. $V_1 = \dfrac{1.282}{(\pi/4)(5/12)^2} = 9.40$ ft/s and $V_2 = \dfrac{1.282}{(\pi/4)(1.8/12)^2} = 72.55$ ft/s.
>
> $P_1 - P_2 = \dfrac{62.4}{2(32.2)}(72.55^2 - 9.40^2) = 5014$ lbf/ft² $= 34.8$ psi (choice B).
>
> **(b) Fluid 23.** A 300 mm by 75 mm venturi carries 55 L/s. $V_1 = 0.778$ m/s, $V_2 = 12.45$ m/s, and the drop in pressure head is $\dfrac{12.45^2 - 0.778^2}{2(9.81)} = 7.87$ m (choice A, 8 m). *(ALCO, Fluid Mechanics No. 23, p. 326)*
>
> **(c) Fluid 5.** Two tubes on a car roof, one facing front and one facing rear, join a manometer of SG 0.6; the levels differ by 2 in. The pressure difference is $0.6(62.4)(2/12) = 6.24$ lbf/ft² and the air is $0.075$ lb/ft³ (standard), so $V = \sqrt{2(6.24)(32.2)/0.075} = 73.2$ ft/s $= 49.9$ mph (choice C, 50 mph). *(ALCO, Fluid Mechanics No. 5, p. 316)*
>
> > [!success] Answer
> > (a) 34.8 psi, (b) 7.87 m (book: 7.9 m), (c) 49.9 mph.

> [!tip] Quick fact
> The venturi tube is the most accurate of the common flowmeters and has the lowest permanent pressure loss; the orifice is cheapest but loses the most.

## 6. Jets: power and force

![[fm-06-jet.png|420]]
*Fig. 5. Jet stopped by a flat wall, where the force equals the momentum flux $\rho QV$.*

*(standard textbook result)*

A free jet of area $A$ and speed $V$ carries volume flow $Q = AV$, kinetic power $\tfrac{1}{2}\rho QV^2 = wQ\,\dfrac{V^2}{2g}$ and momentum flux $\rho QV$. A jet **stopped** by a flat wall (no rebound, wall at right angles) exerts $F = \rho QV$. A deflecting vane or bucket that turns the jet through angle $\theta$ gives $F = \rho QV(1 - \cos\theta)$ in the original direction. The same $F = \rho QV$ is the force needed to hold a nozzle that discharges a jet to atmosphere.

> [!tip] Quick fact
> Power from a pressure drop: $P = \Delta P\cdot Q = wQh$. In English units, $\Delta P$ in lbf/ft² and $Q$ in ft³/min, divided by 33,000, gives hp.

> [!example] Worked Example 6. Jet power, jet force, turbine power (ALCO Fluid 19, 22, 24, 4, 15)
> **(a) Fluid 19.** Jet of area 0.005 m² at 25.8 m/s. $Q = 0.129$ m³/s, $h = 25.8^2/2(9.81) = 33.93$ m. $P = 9.81(0.129)(33.93) = 42.9$ kW (choice C). *(ALCO, Fluid Mechanics No. 19, p. 324)*
>
> **(b) Fluid 22.** A 50 mm water jet at 15 m/s strikes a wall. $Q = (\pi/4)(0.05)^2(15) = 0.02945$ m³/s; $F = 1000(0.02945)(15) = 441.8$ N (choice B, 442 N). *(ALCO, Fluid Mechanics No. 22, p. 326)*
>
> **(c) Fluid 24.** A 50 mm jet at 35 m/s from a fire truck nozzle: $Q = 0.06872$ m³/s, $F = 1000(0.06872)(35) = 2405$ N, about 2.40 kN (choice B). *(ALCO, Fluid Mechanics No. 24, p. 327)*
>
> **(d) Fluid 4.** Turbine pressure drop 25 psi at 55 gpm: $Q = 55/7.481 = 7.352$ ft³/min and $P = 25(144)(7.352)/33{,}000 = 0.802$ hp (choice A). *(ALCO, Fluid Mechanics No. 4, p. 316)*
>
> **(e) Fluid 15.** Hydraulic efficiency 85%, 10,500 kW under a 320 m head: water power $= 10{,}500/0.85 = 12{,}353$ kW $= 9.81\,Q\,(320)$, so $Q = 3.935$ m³/s $= 3935$ L/s (choice A). *(ALCO, Fluid Mechanics No. 15, p. 322)*
>
> > [!success] Answer
> > (a) 42.9 kW, (b) 442 N, (c) 2.40 kN, (d) 0.802 hp, (e) 3935 L/s.[^ex6]

[^ex6]: The book rounds $Q$ before multiplying: 441.75 N for item 22 and 2404.5 N for item 24. Full precision gives 441.8 N and 2405 N; the choices are unaffected. In item 15 the efficiency divides the shaft power to give water power, because the turbine takes power from the water.

## 7. Pipe flow: Reynolds number and friction loss

![[fm-05-flow-regimes.png|440]]
*Fig. 6. Laminar and turbulent velocity profiles in a circular pipe.*

*(standard textbook result)*

The **Reynolds number** $Re = \dfrac{VD}{\nu} = \dfrac{\rho VD}{\mu}$ is the ratio of inertia to viscous forces.

> [!info] Flow regimes in a circular pipe
> - $Re < 2000$: **laminar**. The velocity profile is a parabola, $V_{max} = 2V_{avg}$, and the friction factor is $f = 64/Re$.
> - $2000 < Re < 4000$: transition (critical zone).
> - $Re > 4000$: **turbulent**. The friction factor depends on $Re$ and the relative roughness $\varepsilon/D$ (Moody chart, Colebrook equation).

**Darcy-Weisbach equation.** The head lost to friction in a pipe of length $L$ and diameter $D$ is

$$h_f = f\,\frac{L}{D}\,\frac{V^2}{2g},\qquad \Delta P = w\,h_f.$$

**Minor losses** (valves, bends, entrances, sudden enlargements) are $h_m = K\,V^2/2g$. For a non-circular section use $D = 4R_h$ with the **hydraulic radius** $R_h = A/P_{wetted}$; a rectangular flume 8 cm by 12 cm filled to three quarters has $R_h = 3.0$ cm.

> [!tip] Quick fact
> Darcy $f$ is **four times** the Fanning friction factor. Board problems that give "$f = 0.03$" or "$f = 0.0173$" mean the Darcy factor, used in $h_f = fLV^2/2gD$.

> [!example] Worked Example 7. Friction head loss and pressure drop (ALCO Fluid 2, 7, 14)
> **(a) Fluid 2.** Head loss per mile of a 17 in pipe, $f = 0.03$, 3300 gal/min of water. *(ALCO, Fluid Mechanics No. 2, p. 315)*
>
> $Q = \dfrac{3300}{7.481(60)} = 7.352$ ft³/s; $V = \dfrac{7.352}{(\pi/4)(17/12)^2} = 4.664$ ft/s.
>
> $h_f = 0.03\,\dfrac{5280}{17/12}\,\dfrac{4.664^2}{2(32.2)} = 37.8$ ft (choice A, 38 ft; the book rounds the velocity and prints 37.7 ft).
>
> **(b) Fluid 7.** Cast iron pipe 1 ft in diameter, 5000 gal/min, $f = 0.0173$, 100 ft long. $Q = 11.139$ ft³/s, $V = 14.18$ ft/s.
>
> $h_f = 0.0173\,\dfrac{100}{1}\,\dfrac{14.18^2}{2(32.2)} = 5.404$ ft of water, so $\Delta P = 62.4(5.404) = 337.2$ lbf/ft² $= 2.34$ psi (choice A, 337.26 lbf/ft²; B, 21.078 lbf/in², is the wrong-unit trap). *(ALCO, Fluid Mechanics No. 7, p. 317)*
>
> **(c) Fluid 14.** The pressure drop in a pipe is proportional to its length when everything else is fixed: $50\ \text{kPa}\times 168/30 = 280$ kPa. *(ALCO, Fluid Mechanics No. 14, p. 321)*
>
> > [!success] Answer
> > (a) 37.8 ft, (b) 5.40 ft of water or 337 lbf/ft², (c) 280 kPa.

> [!example] Worked Example 8. Laminar limit and flow regime (ALCO Fluid 18, 20)
> **(a) Fluid 18.** Size of pipe that delivers 5 L (taken per second) of medium oil, $\nu = 6.10\times10^{-6}$ m²/s, in laminar flow. *(ALCO, Fluid Mechanics No. 18, p. 323)*
>
> $V = \dfrac{4Q}{\pi d^2}$ and $Re = \dfrac{Vd}{\nu} = \dfrac{4Q}{\pi d\nu} = 2000$, so $d = \dfrac{4(0.005)}{\pi(2000)(6.10\times10^{-6})} = 0.522$ m $= 522$ mm (choice A). Any larger pipe gives a lower $Re$ and stays laminar.
>
> **(b) Fluid 20.** Water at 2.10 m/s in a 30 cm pipe, $\nu = 1.13\times10^{-6}$ m²/s: $Re = \dfrac{0.30(2.10)}{1.13\times10^{-6}} = 5.58\times10^{5}$, far above 4000, so the flow is **turbulent**.[^ex8] *(ALCO, Fluid Mechanics No. 20, p. 325)*
>
> > [!success] Answer
> > (a) 522 mm, (b) turbulent, $Re = 557{,}500$.

[^ex8]: The book prints $Re = 577{,}522$; the product is 557,522. The conclusion is unchanged.

## 8. Self-checks

> [!question]- 1. Why does the pressure at the bottom of a tank depend on the depth and not on the tank's shape?
> > [!success]- Answer
> > In a fluid at rest, $\Delta P = w\,\Delta h$ along any path; the horizontal extent adds no weight above a point at a given depth.

> [!question]- 2. How is the specific gravity of a body found from its weights in air and in water?
> > [!success]- Answer
> > $SG = W_{air}/(W_{air} - W_{water})$. Example: 90 N and 50 N give 90/40 = 2.25.

> [!question]- 3. A 10 m column of water is how many kPa, and how many millimetres of mercury?
> > [!success]- Answer
> > $9.81(10) = 98.1$ kPa. Mercury: $98.1/(13.6 \times 9.81) = 0.735$ m $= 735$ mm.

> [!question]- 4. In a venturi, why does the static pressure fall at the throat?
> > [!success]- Answer
> > Continuity raises the speed there, and by Bernoulli the extra velocity head comes from the pressure head (horizontal pipe).

> [!question]- 5. A pipe's diameter is doubled at the same flow. What happens to the friction head loss, with $f$ unchanged?
> > [!success]- Answer
> > $V$ drops to a quarter and $V^2$ to 1/16, and $D$ doubles, so $h_f \propto V^2/D$ falls to 1/32.

> [!question]- 6. What force holds a nozzle that discharges a 25 mm jet at 20 m/s?
> > [!success]- Answer
> > $Q = (\pi/4)(0.025)^2(20) = 0.00982$ m³/s, $F = \rho QV = 1000(0.00982)(20) = 196$ N.

> [!question]- 7. Why does a lower-viscosity liquid reach turbulent flow in a smaller pipe or at a lower speed?
> > [!success]- Answer
> > $Re = VD/\nu$ rises as $\nu$ falls, so the same $V$ and $D$ give a larger $Re$.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Pressure and manometer**
- **Spot it:** "pressure at the bottom", "manometer", "gage reading", "height of column".
- **3-Minute Steps:** 1) $\Delta P = w\,\Delta h$ per layer (convert SG with 62.4 lbf/ft³ or 9.81 kN/m³). 2) Add atmosphere for absolute. 3) Convert lbf/ft² to psi with 144.
- **Traps & conventions:** a liquid mixture needs the mixture SG; gas weight is neglected.
- **Sanity check:** 1 ft of water is 0.433 psi; 10 m of water is about 98 kPa.

**Pattern 2. Buoyancy**
- **Spot it:** "weighs in air and in water", "floats", "just submerged", "rests at the bottom".
- **3-Minute Steps:** 1) $B = W_{air} - W_{water}$ or $B = W$. 2) $V = B/w_{fluid}$. 3) Body density or SG from $W/V$.
- **Traps & conventions:** a body that rests at the bottom has its full volume displaced.
- **Sanity check:** an SG below the fluid's must float.

**Pattern 3. Bernoulli or energy equation**
- **Spot it:** "pipe narrows", "difference in pressure", "head loss between 1 and 2".
- **3-Minute Steps:** 1) Continuity for both velocities. 2) Energy equation with $z_2 - z_1$ signed from the datum. 3) Solve for $P$ or $h_L$.
- **Traps & conventions:** sign of the elevation term; same diameter means the velocity heads cancel.
- **Sanity check:** with no loss, the smaller pipe has lower pressure.

**Pattern 4. Venturi, orifice, pitot**
- **Spot it:** "venturi", "throat", "coefficient of velocity", "pitot".
- **3-Minute Steps:** 1) Velocities from $Q/A$. 2) $\Delta P = \frac{w}{2g}(V_2^2 - V_1^2)$. 3) Multiply by the coefficient if given.
- **Traps & conventions:** "perfect" venturi means $C = 1$; $C_d = C_cC_v$.
- **Sanity check:** throat velocity is $(D_1/D_2)^2$ times the pipe velocity.

**Pattern 5. Jets and power**
- **Spot it:** "jet", "strikes a wall", "power developed", "hydraulic efficiency".
- **3-Minute Steps:** 1) $Q = AV$. 2) Force $\rho QV$. 3) Power $wQh$ with $h = V^2/2g$ or $\Delta P\cdot Q$.
- **Traps & conventions:** hp from ft·lbf/min needs 33,000; gal/min needs 7.481.
- **Sanity check:** jet power is $\tfrac12 F V$ for a jet stopped by a wall.

**Pattern 6. Pipe friction and regime**
- **Spot it:** "friction factor", "head loss per", "laminar", "Reynolds".
- **3-Minute Steps:** 1) $V = Q/A$. 2) $Re = VD/\nu$. 3) $h_f = fLV^2/2gD$; $f = 64/Re$ if laminar.
- **Traps & conventions:** diameter in feet when $L$ is in feet; kinematic, not dynamic, viscosity in $Re = VD/\nu$.
- **Sanity check:** $\Delta P$ doubles when $L$ doubles.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Specific weight | $w = \rho g$; water 9.81 kN/m³ = 62.4 lbf/ft³ |
| Pressure at depth | $P = wh$; $P_{abs} = P_{gage} + P_{atm}$ |
| Manometer | $\Delta P = w_m h$ (gas above); mixture SG by volume fractions |
| Buoyant force | $B = w_{fluid}V_{displaced}$; floating $W = B$ |
| Apparent weight | $W - B$; $SG = W_{air}/(W_{air} - W_{water})$ |
| Continuity | $Q = AV$; $\dot m = \rho Q$ |
| Energy equation | $\frac{P_1}{w} + \frac{V_1^2}{2g} + z_1 = \frac{P_2}{w} + \frac{V_2^2}{2g} + z_2 + h_L$ |
| Venturi | $P_1 - P_2 = \frac{w}{2g}(V_2^2 - V_1^2)$; $Q = C_vA_2\sqrt{\frac{2g\Delta h}{1 - (A_2/A_1)^2}}$ |
| Orifice | $Q = C_cC_vA_o\sqrt{2gH}$ |
| Pitot | $V = \sqrt{2\Delta P/\rho}$ |
| Jet | $F = \rho QV$; power $\frac{1}{2}\rho QV^2$ |
| Hydraulic power | $P = wQh = \Delta P\cdot Q$; efficiency $= P_{out}/P_{in}$ |
| Reynolds number | $Re = VD/\nu$; laminar below 2000, turbulent above 4000 |
| Darcy-Weisbach | $h_f = f\frac{L}{D}\frac{V^2}{2g}$; laminar $f = 64/Re$ |
| Minor loss | $h_m = KV^2/2g$ |
| Hydraulic radius | $R_h = A/P_{wetted}$; circle $D/4$ |
| Units | 1 ft³ = 7.481 gal; 1 hp = 33,000 ft·lbf/min; 144 in²/ft² |

## Appendix B. Board traps

1. **lb versus lbf:** in English-unit items, 62.4 is a weight density in lbf/ft³, and head is in feet; mixing it with slug density gives errors of 32.2.
2. **Manometer mixtures:** a liquid made of 60% water and 40% alcohol is not alcohol; use the mixture SG (Example 1).
3. **Floating loads:** "rests on the bottom" means the whole box is submerged to its full depth, not just to the waterline.
4. **Elevation sign** in the energy equation: a pipe running downward has $z_2 - z_1 < 0$, which lowers the pressure difference.
5. **Same diameter at both points** means the velocity heads cancel and the loss is the drop in $P/w + z$.
6. **Darcy versus Fanning:** board "friction factor" is Darcy unless stated.
7. **Reynolds number** uses **kinematic** viscosity, in m²/s; poise and stokes need converting.
8. **Laminar limit** is $Re = 2000$ in these problems; textbooks give 2000 to 2300 for the start of transition.
9. **Pump or turbine power** is wQh in consistent units; hp conversion in English units uses 33,000 ft·lbf/min.
10. **Convention split.** Water at 62.4 lb/ft³ = 1000 kg/m³ is the book's pair; the exact conversion is 16.0185, which changes the fourth digit (Example 3b). Foreign textbooks use $g = 9.807$ and $\rho = 998$ kg/m³ at 20 °C; choices differ in the third digit.

## Appendix C. Source index

ALCO book, Fluid Mechanics chapter. Printed pages are the book's own; the PDF page is two printed pages per page (PDF page 161 holds printed pp. 314 and 315).

| Printed page | ALCO content | Pack section |
|---|---|---|
| 314 | Fluid 1 (venturi) | 5 |
| 315 | Fluid 2 (friction head loss), Fluid 3 (closed container) | 7, 2 |
| 316 | Fluid 4 (turbine power), Fluid 5 (car manometer) | 6, 5 |
| 317 | Fluid 6 (stone density), Fluid 7 stem | 3, 7 |
| 318 | Fluid 7 solution, Fluid 8 (turbine power, same method as Fluid 4) | 7, 6 |
| 319 | Fluid 9 (manometer), Fluid 10 (bubble) | 2 |
| 320 | Fluid 10 solution, Fluid 11 (can under water) | 2 |
| 321 | Fluid 12 (floating rod), Fluid 13 (velocity head), Fluid 14 (pipe pressure drop) | 3, 4, 7 |
| 322 | Fluid 15 (hydraulic efficiency), Fluid 16 (tapered pipe) | 6, 4 |
| 323 | Fluid 17 (velocity head), Fluid 18 (laminar pipe size) | 4, 8 |
| 324 | Fluid 18 solution, Fluid 19 (jet power) | 8, 6 |
| 325 | Fluid 20 (flow regime), Fluid 21 (man on raft) | 8, 3 |
| 326 | Fluid 22 (jet force), Fluid 23 (venturi meter) | 6, 5 |
| 327 | Fluid 24 (nozzle force), Fluid 25 (layered pressure) | 6, 2 |
| 328 | Fluid 26 (reducer) | 4 |
| 329 | Fluid 27 (head loss), Fluid 28 stem | 4, 3 |
| 330 | Fluid 28 solution, Fluid 29 (loaded box) | 3 |
| 331 to 333 | Elements 1 to 13, Past Board Elements; Elements 9 used | 4 (quick fact) |

Not worked as separate examples: Fluid 8 (same method as Fluid 4), Fluid 13 and 17 (velocity head, in the Section 4 quick fact). Capote and Mandawe was checked and has no fluid mechanics chapter, so the theory text is standard.
