---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Machineries
topic: "Pumps"
subtopic:
  - Reciprocating pumps
  - Rotary pumps
  - Pump types & selection
  - NPSH, cavitation & suction
concepts:
  - positive displacement principle, constant-flow characteristic, relief valve
  - piston, plunger and diaphragm pumps, simplex, duplex, triplex, single and double acting
  - steam pump size designation
  - piston displacement with and without the piston rod
  - actual discharge, slip, percent slip, coefficient of discharge, volumetric efficiency
  - positive and negative slip
  - hydraulic, indicated and brake power, indicator diagram
  - piston motion, flow variation and peak-to-mean flow ratio
  - acceleration head and friction head in suction and delivery pipes
  - air vessels, pulsation dampeners, pressure tank
  - NPSH available for reciprocating and rotary pumps
  - gear, lobe, sliding vane, screw, progressive cavity and peristaltic pumps
  - displacement per revolution of rotary pumps, relief valves, viscous liquids
  - comparison of positive displacement and centrifugal pumps
sources:
  - "Capote and Mandawe, Industrial Plant Engineering Reviewer, Ch. 3 Pumps, pp. III-1, III-4 to III-5, III-14 to III-15, III-29, III-38"
  - "Standard textbook theory (Khurmi, Hydraulics and Hydraulic Machines, reciprocating pumps chapter; Cengel and Cimbala, Fluid Mechanics, Ch. 14): cited by chapter only"
status: unread
board-subject: PIPE
tags:
  - positive-displacement-pumps
  - reciprocating-pumps
  - rotary-pumps
  - air-vessel
  - slip
semester: 3rd Year - 2nd Semester
needs:
  - "[[Pumps]]"
---

# Positive Displacement Pumps

> [!abstract] Overview
> - **Section 1:** the positive displacement principle, why the flow is set by the machine and the pressure by the system, and the classification of reciprocating and rotary types.
> - **Sections 2 and 3:** reciprocating pump construction (piston, plunger, diaphragm; simplex, duplex, triplex; single and double acting), piston displacement with and without the rod, slip, coefficient of discharge and volumetric efficiency.
> - **Sections 4 to 6:** power and the indicator diagram, the sinusoidal piston motion and the pulsating flow it causes, and the acceleration head that limits speed on the suction side.
> - **Section 7:** air vessels and pressure tanks, sized from the excess volume in each stroke and Boyle's law.
> - **Section 8:** net positive suction head for positive displacement pumps, with the acceleration head included.
> - **Section 9:** rotary pumps (gear, lobe, sliding vane, screw, progressive cavity, peristaltic), displacement per revolution, relief valves and viscous service.
> - **Section 10:** comparison with centrifugal pumps, a selection table.
> - **Worked examples:** ten examples, one from the Capote reviewer (a rotary pump) and the rest built on the relations of the section they sit in; every number was computed in Python.

**Sources.** Capote and Mandawe, *Industrial Plant Engineering Reviewer* (Prime Review Center), Chapter 3, *Pumps*, cited *(Capote p. III-n)* with the printed page. The reviewer gives only the displacement, slip and volumetric-efficiency relations and the pump classification; the kinematics, acceleration head, air vessels and rotary-pump displacement formulas are standard textbook results (Khurmi, *Hydraulics*, reciprocating pumps; Cengel and Cimbala, *Fluid Mechanics*, Ch. 14) and are marked *(standard textbook result)*.

**How to read this pack.** Sections 1 to 3 and 9 to 10 are definitions and the formulas the board asks most (displacement, slip, volumetric efficiency, power). Sections 4 to 8 are the physics of a reciprocating pump on the suction side, which the board touches only through short conceptual questions (air chamber, jerky operation, negative slip), but which explain every one of those answers. The multi-step problem types are collected in the Board-Exam Solving Guide before Appendix A.

**Assumed background.** Heads, power and efficiencies of pumps and the first look at NPSH and at a reciprocating pump ([[Pumps]]), the steady-flow energy equation, and Boyle's law for a gas. The turbomachine view of the same machines is in [[Turbomachinery Fundamentals]]; compressors, which share the piston displacement and volumetric-efficiency vocabulary of Section 3, are in [[Compressors]] and [[Air Compressors]]; the feed pumps of a steam plant are in [[Condensers, Cooling Towers and Feedwater Pumps]].

---

## 1. The positive displacement principle

A **positive displacement pump** traps a fixed volume of liquid in a closed space and forces it into the discharge by reducing that space. The energy is added as pressure acting on a moving boundary (a piston, a gear tooth, a vane, a screw thread), so the pump delivers nearly the same volume each stroke or revolution **whatever pressure the discharge requires**. A centrifugal pump adds kinetic energy to the liquid first and converts it to pressure afterwards; its head is set by the impeller tip speed, and its flow shifts with the system. *(standard textbook result)*

> [!info] Positive displacement pump
> A pump in which the liquid is moved by the **displacement** of a boundary that alternately fills and empties a working space, so that the discharge per cycle is fixed by the geometry. The two families:
> - **Reciprocating pump:** "a positive displacement unit wherein the pumping action is accomplished by the forward and backward movement of a piston or plunger inside a cylinder usually provided with valves." *(Capote p. III-1)*
> - **Rotary pump:** "a positive displacement pump consisting of a fixed casing containing gears, cams, screws, vanes, plungers or similar elements actuated by rotation of the drive shaft." *(Capote p. III-1)*

![[5.3-07-characteristics.png|680]]
*Left: a positive displacement pump gives almost constant flow over a wide pressure range and rises to the relief-valve setting; a centrifugal pump gives a falling head-flow curve. Right: the small loss of delivery (slip) grows with pressure and falls as viscosity rises. Schematic curves for constant speed.*

> [!tip] Quick facts
> - **Flow** of a positive displacement pump is set by **displacement and speed**; **pressure** is set by the **system** (pipe, valves, elevation). Shutting the discharge raises pressure until something fails or the **relief valve** opens.
> - A positive displacement pump is **never started against a closed discharge valve**; a **pressure relief valve** is part of every installation, and it returns liquid to the suction or to the tank.
> - The reciprocating pump is classed as positive displacement because the displacement of the liquid is produced by the displacement of the piston.
> - **Self-priming:** positive displacement pumps can lift liquid from a dry suction by pumping air, within the limit set by the clearance volume; a centrifugal pump cannot.

**Classification.**

| Family | Type | Working member | Flow pattern |
|---|---|---|---|
| Reciprocating | Piston, plunger, diaphragm | Piston or plunger, flexing membrane | Pulsating; needs air vessels |
| Reciprocating | Direct-acting steam pump (simplex, duplex) | Steam piston on the same rod as the liquid piston | Pulsating, speed set by steam |
| Reciprocating | Power (crank) pump (simplex, duplex, triplex, multiplex) | Crank and connecting rod | Pulsating; smoother with more cylinders |
| Rotary | External gear, internal gear | Meshing teeth | Nearly steady, small ripple |
| Rotary | Lobe | Two or three lobes, not touching | Steady, gentle on solids |
| Rotary | Sliding vane | Vanes in a rotor set off-centre | Steady |
| Rotary | Screw: single (progressive cavity), twin, triple | Screw rotors in a casing | Steady, axial, quiet |
| Rotary | Peristaltic | Rollers squeezing a flexible tube | Pulsating, no seal contact with the liquid |
| Rotary | Cam and piston | Eccentric cam and a follower | Steady |

*(Capote p. III-1 for the two families; the sub-types are standard textbook results, and the cam-and-piston and gear definitions are those used in board questions.)*

---

## 2. Reciprocating pumps: construction and types

### 2.1 Parts and the action

![[5.3-01-single-acting-pump.png|680]]
*A single-acting piston pump with suction and delivery check valves and an air vessel on each side. On the suction stroke the piston moves away from the valves, the suction valve lifts and the delivery valve seats. (standard textbook result)*

The **liquid end** is a cylinder with a piston (or plunger), a **suction valve** and a **delivery valve**, which are check valves that open by pressure difference. On the suction stroke the cylinder pressure falls below the suction-line pressure and liquid enters; on the delivery stroke the pressure rises above the delivery-line pressure and liquid leaves. Between strokes the valves seat. The **stroke** $L$ is the piston travel; the **bore** is the cylinder diameter $D$. *(standard textbook result)*

| Type | Description |
|---|---|
| **Piston pump** | Piston with rings moving inside a liner; for moderate pressures and clean liquids |
| **Plunger pump** | A solid plunger passes through a packing and does not touch the cylinder wall; for **high pressure**; deep-well plunger pumps are the old hand pump refined for wells *(standard textbook result)* |
| **Diaphragm pump** | A flexing membrane replaces the piston; the liquid touches no moving seal, so it handles thick pulps, sewage sludge, acids, alkalis and gritty mixtures |

### 2.2 Single and double acting, simplex, duplex, triplex

![[5.3-02-double-acting-pump.png|640]]
*A double-acting pump uses both faces of the piston; four valves are needed. The rod occupies part of the rod end. (standard textbook result)*

- **Single-acting:** liquid is delivered by one face of the piston only, once per revolution.
- **Double-acting:** both faces work, so there are **two deliveries per revolution**, and the rod reduces the swept volume of the rod end.
- **Simplex, duplex, triplex:** one, two or three cylinders (liquid ends) in the pump; more than three are called multiplex. More cylinders, offset in crank angle, make the combined flow smoother (Section 5).

> [!tip] Quick facts
> - A **steam-driven duplex double-acting** pump delivers more per minute than a **power-driven triplex single-acting** pump of the same size and speed, because it has four delivery strokes per revolution against three.
> - **Direct-acting steam pump:** a steam cylinder with no lap on its valves, a liquid cylinder and a common piston rod. In a **duplex** direct-acting pump the steam valve of one side is moved by the piston rod of the **other** side, so one side always has steam admitted and the pump cannot stall at a dead centre.
> - **Crank-and-flywheel pump:** the piston is driven from a crank, as with compound, cross-compound or triple-expansion steam engines, or from an electric motor through a crank and connecting rod (**power pump**).
> - **Tandem pump:** one steam cylinder with two liquid cylinders on the same rod.
> - **Size designation on the builder's plate.** A steam reciprocating pump is marked, for example, $3 \times 4 \times 6$: **steam cylinder diameter (in) $\times$ liquid cylinder diameter (in) $\times$ stroke (in)**. So the liquid cylinder is 4 in, the steam cylinder 3 in and the stroke 6 in. A three-digit size such as 646 is read the same way: the first digit is the steam cylinder diameter in inches.

> [!warning] Jerky operation
> A pump that runs jerkily may have **small leaks in the suction line, a suction valve only partly open, or a dirty suction valve**. Any of them lets air in or starves the cylinder, so the liquid column does not follow the piston. *(standard textbook result)*

---

## 3. Displacement, discharge, slip and volumetric efficiency

### 3.1 Piston displacement

> [!info] Piston displacement
> **Piston displacement** $V_D$ is the volume the piston sweeps in a stroke, equal to the distance the piston travels times the internal cross section of the cylinder; as a rate it is the volume swept per unit time. *(Capote p. III-4)*
>
> Single-acting, rod neglected: $V_D = \dfrac{\pi D^2}{4}\,L\,N$
>
> Double-acting, rod neglected: $V_D = \dfrac{\pi D^2}{2}\,L\,N$
>
> Double-acting, rod considered: $V_D = \dfrac{\pi}{4}\,L\,N\,(2D^2 - d^2)$
>
> $D$ piston diameter, $d$ rod diameter, $L$ stroke, $N$ revolutions per minute (one delivery per revolution for each working face). Units: $\text{m}^3/\text{min}$ when $D$, $L$ in metres. *(Capote p. III-4)*

For a pump with $n$ cylinders, multiply by $n$. The rod is on one face only, so the rod end sweeps $\frac{\pi}{4}(D^2 - d^2)L$ per stroke, and the double-acting total is $\frac{\pi}{4}D^2 L + \frac{\pi}{4}(D^2 - d^2)L$ per revolution, which is the third form above.[^rod]

> [!example] Worked Example 1. Delivery of a single-acting piston pump (board pattern)
> A single-acting piston pump has a 6 in bore and a 2.5 in stroke and turns at 300 rpm. Its volumetric efficiency is 94 %. Find the delivery in ft³/min and L/s.
>
> **Basis.** One delivery per revolution, rod irrelevant (single-acting, working face is the full piston).
>
> **Displacement.**
>
> $A = \dfrac{\pi}{4}(0.5\ \text{ft})^2 = 0.19635\ \text{ft}^2$
>
> $L = \dfrac{2.5}{12} = 0.20833\ \text{ft}$
>
> $V_D = A L N = (0.19635)(0.20833)(300) = 12.272\ \text{ft}^3/\text{min}$
>
> **Delivery.**
>
> $Q = e_v V_D = (0.94)(12.272) = 11.54\ \text{ft}^3/\text{min}$
>
> $Q = 11.54 \times 28.3168 / 60 = 5.44\ \text{L/s}$
>
> > [!success] Answer
> > $V_D = 12.27$ ft³/min; delivery $Q = 11.5$ ft³/min (5.44 L/s).

### 3.2 Discharge, slip, coefficient of discharge, volumetric efficiency

> [!info] Slip and volumetric efficiency
> - **Actual discharge** $Q = AV$, the measured delivery (Capote p. III-5).
> - **Slip** $S = V_D - Q$, the difference between piston displacement and actual discharge (Capote p. III-5).
> - **Percent slip** $\%S = \dfrac{V_D - Q}{V_D}\times 100$ (Capote p. III-5).
> - **Volumetric efficiency** $e_v = \dfrac{Q}{V_D}$, the ratio of actual discharge to piston displacement (Capote p. III-5). Hence $e_v = 1 - \dfrac{\%S}{100}$, and slip as a fraction is $1 - e_v$.
> - **Coefficient of discharge** $C_d = \dfrac{Q_{\text{actual}}}{Q_{\text{theoretical}}}$, with the theoretical discharge equal to the piston displacement (Capote p. III-38).[^cd]

Slip is the loss of capacity: leakage past the piston and the valves, the delay in closing of the valves, and (in a poorly primed pump) air or vapour taken in with the liquid. It rises with pressure and with a worn piston, and it falls with the viscosity of the liquid (right panel of the first figure). *(standard textbook result)*

> [!tip] Quick facts: slip and $C_d$
> - **Positive slip:** actual discharge **less than** displacement, $C_d < 1$, $e_v < 1$. This is the normal case, and a larger positive slip **decreases** $C_d$.
> - **Negative slip:** actual discharge **greater than** displacement, $C_d > 1$. It happens when the **suction pipe is long, the delivery pipe is short and the pump runs fast**: the inertia of the moving suction column opens the delivery valve before the delivery stroke starts, so some liquid is delivered during the suction stroke. Negative slip **increases** $C_d$. *(standard textbook result)*
> - $C_d = e_v = 1 - S/V_D$, so $C_d$ and volumetric efficiency are the **same number** for a pump.

> [!example] Worked Example 2. Slip from measured delivery
> A pump with a displacement of 0.0200 m³/s delivers 0.0204 m³/s. Find the coefficient of discharge and the slip.
>
> $C_d = \dfrac{Q}{V_D} = \dfrac{0.0204}{0.0200} = 1.02$
>
> $\%S = \dfrac{V_D - Q}{V_D}\times 100 = \dfrac{0.0200 - 0.0204}{0.0200}\times 100 = -2.0\ \%$
>
> > [!success] Answer
> > $C_d = 1.02$; slip is $-2\ \%$ (**negative slip**), which points to a long suction pipe, a short delivery pipe and high speed.

> [!tip] Quick fact: conversions the board uses
> A percent slip of 10 % means $e_v = 90\ \%$; 12 % means 88 %. A reciprocating pump of $350\ \text{mm} \times 400\ \text{mm}$ at 360 rpm (single-acting) has $V_D = \frac{\pi}{4}(0.35)^2(0.40)(360) = 13.85\ \text{m}^3/\text{min}$, so it delivers 12.47 m³/min at 10 % slip.

### 3.3 Work of a positive displacement pump on a load

A pump that fills a hydraulic jack or hoist must displace a volume $V = W_{\text{load}}/p$ for the work $W_{\text{load}} = F\,h$ done at constant pressure $p$, because work is $p\,\Delta V$.

> [!example] Worked Example 3. Displacement for a hydraulic hoist
> A hydraulic pump holds a constant pressure of 700 kPa on its piston while a 1200 kg load is raised 1.5 m. What volume must the pump displace, and how much if the pump and ram together are 85 % efficient?
>
> $W = mgh = (1200)(9.81)(1.5) = 17\,658\ \text{J} = 17.658\ \text{kJ}$
>
> $V = \dfrac{W}{p} = \dfrac{17.658\ \text{kJ}}{700\ \text{kPa}} = 0.02523\ \text{m}^3 = 25.2\ \text{L}$
>
> $V_{\text{actual}} = \dfrac{25.23}{0.85} = 29.7\ \text{L}$
>
> > [!success] Answer
> > 25.2 L displaced for an ideal transfer; 29.7 L at 85 % efficiency.

---

## 4. Power, efficiency and the indicator diagram

### 4.1 Power

The hydraulic (water) power of any pump uses the **actual** discharge and the total head, or the pressure rise directly:

$$P_w = \gamma Q H = Q\,(p_d - p_s)$$

where $\gamma$ is the specific weight, $H$ the total head including the suction lift, and $p_d - p_s$ the pressure rise across the pump in kPa (power in kW with $Q$ in m³/s). The brake power is $P_b = P_w/e_p$, the input power $P_i = P_b/e_m$ for a motor of efficiency $e_m$, and the overall efficiency is $e = P_w/P_i$. *(Capote pp. III-2 to III-4)*

> [!tip] Quick fact
> Pressure rise and head are the same quantity in two units, so the specific gravity **cancels** in $P_w = Q\,\Delta p$. Use whichever the problem gives: $\Delta p$ directly avoids converting to a head in metres of the liquid.

> [!example] Worked Example 4. Double-acting pump with a rod
> A double-acting piston pump has a bore of 200 mm, a rod of 40 mm diameter and a stroke of 300 mm, and runs at 90 rpm. The slip is 3 %. The total head is 40 m of water and the pump efficiency 82 %. Find the displacement, the delivery, and the brake power.
>
> **Displacement** (rod considered).
>
> $V_D = \dfrac{\pi}{4}LN\left(2D^2 - d^2\right) = \dfrac{\pi}{4}(0.300)(90)\left[2(0.200)^2 - (0.040)^2\right]$
>
> $V_D = (21.206)(0.0784) = 1.6625\ \text{m}^3/\text{min} = 27.71\ \text{L/s}$
>
> Rod neglected: $\frac{\pi}{2}(0.200)^2(0.300)(90) = 1.696$ m³/min, 2.0 % higher.
>
> **Delivery.**
>
> $Q = V_D(1 - 0.03) = 1.6125\ \text{m}^3/\text{min} = 26.88\ \text{L/s}$
>
> **Powers.**
>
> $P_w = \gamma Q H = (9.81)(0.02688)(40) = 10.55\ \text{kW}$
>
> $P_b = \dfrac{P_w}{e_p} = \dfrac{10.55}{0.82} = 12.86\ \text{kW}$
>
> > [!success] Answer
> > $V_D = 1.663$ m³/min; $Q = 26.9$ L/s; brake power 12.9 kW.

### 4.2 The indicator diagram

An **indicator** records cylinder pressure against piston position. The area of the diagram is the work done on the liquid per cycle, and the **mean effective pressure** on the diagram times piston area times stroke times speed gives the indicated power, $P_i = p_{m}\,A L N$ for each working face. *(standard textbook result)*

![[5.3-04-indicator-diagram.png|680]]
*Left: ideal diagram, a rectangle between the suction pressure and the delivery pressure. Right: with the acceleration of the liquid columns, the pressure is lowest at the start of the suction stroke and highest at the start of the delivery stroke; if the suction minimum reaches the vapour pressure the liquid separates and the pump knocks. Schematic, numbers illustrative.*

For an ideal pump the diagram is a rectangle: constant suction pressure $p_s$ on the suction stroke, constant delivery pressure $p_d$ on the delivery stroke, instantaneous valve action. The work per stroke is $(p_d - p_s)\,A L$. In a real pump the cylinder pressure follows the acceleration of the columns in the suction and delivery pipes (Section 6): the pressure is **lowest at the start of the suction stroke and highest at the start of the delivery stroke**, and the humps shrink toward the end of the stroke because the piston decelerates. Valve flutter, leaking valves and air in the cylinder distort the diagram further and show as rounded corners and a diagram that does not close.

---

## 5. Piston motion and the flow variation

For a crank of radius $r = L/2$ turning at angular speed $\omega = 2\pi N/60$, with a connecting rod long compared with $r$, the piston moves in approximately **simple harmonic motion**: *(standard textbook result)*

$$x = r(1 - \cos\theta),\qquad v = r\omega\sin\theta,\qquad a = r\omega^2\cos\theta$$

where $\theta$ is the crank angle from the start of the stroke. The flow out of a single-acting cylinder is therefore $q = A r\omega \sin\theta$ for $0 < \theta < \pi$ and zero on the suction stroke. Its **mean** is the displacement, $Q_{\text{mean}} = ALN/60$, while its peak is $A r\omega = \pi A L N/60 = \pi\,Q_{\text{mean}}$.

![[5.3-03-flow-variation.png|680]]
*Delivery flow against crank angle, in units of $A r\omega$, for four pump arrangements. The dashed line is the mean. Cylinders are offset by equal crank angles (180 degrees for the two ends of a double-acting piston, 90 degrees for duplex, 120 degrees for triplex). Computed from half-sine waves.*

| Pump | Peak flow $\div$ mean | Minimum flow $\div$ mean | Pulsation |
|---|---|---|---|
| Simplex single-acting | 3.14 | 0 | worst, flow stops half the time |
| Simplex double-acting | 1.57 | 0 | flow stops twice per revolution for an instant |
| Duplex single-acting | 2.22 | 0 | flow stops |
| Duplex double-acting | 1.11 | 0.79 | flow never stops |
| Triplex single-acting | 1.05 | 0.91 | flow never stops, mild ripple |
| Triplex double-acting | 1.05 | 0.91 | same shape, twice the mean |

The peak-to-mean ratio fixes the size of the **inertia loads** and of the air vessels (Section 7): an odd number of cylinders with equal crank offsets, three or more, gives the smoothest flow, which is why triplex power pumps are standard for high pressure. *(standard textbook result)*

> [!tip] Quick facts
> - The **peak flow** of a simplex single-acting pump is $\pi$ times its mean; of a simplex double-acting pump, $\pi/2$ times.
> - The delivery of a **simplex double-acting** pump is exactly twice that of the single-acting pump with the same bore, stroke and speed (rod neglected), but its peak is $\pi/2$ times its mean, half the pulsation ratio of the single-acting pump.
> - Only the **mean** flow is the displacement; the pipe, valves and air vessel must handle the peak.

---

## 6. Acceleration head and friction head

### 6.1 Acceleration head

The liquid in the suction pipe moves with the piston: it is accelerated at the start of the suction stroke, decelerated at the end, and stopped between strokes. Newton's law on a column of pipe length $\ell$ and area $a$, moved by a piston of area $A$, gives the pressure that accelerates it. The fluid speed in the pipe is $v_p = (A/a)\,r\omega\sin\theta$ and its acceleration $(A/a)\,r\omega^2\cos\theta$. The pressure head needed is the **acceleration head**: *(standard textbook result)*

$$h_a = \frac{\ell}{g}\,\frac{A}{a}\,\omega^2 r\cos\theta,\qquad h_{a,\max} = \frac{\ell}{g}\,\frac{A}{a}\,\omega^2 r \quad(\theta = 0)$$

> [!info] Acceleration head
> The **acceleration head** $h_a$ is the head, in metres of liquid, needed to accelerate (or the head recovered on decelerating) the liquid column of length $\ell$ in the suction or the delivery pipe. It is largest at the **start** of each stroke, where the acceleration is largest and the pipe velocity is zero, and it changes sign near the middle of the stroke. It rises with the **square of the speed**, with the pipe length and with the ratio $A/a$, and it falls to zero for a very short pipe.
>
> Using the stroke instead of the crank radius, $r = L/2$ and $\omega = 2\pi N/60$.

On the suction side the cylinder pressure at the **start of the suction stroke** is the lowest of the cycle, since the atmosphere has to supply both the lift and the acceleration head (friction head is still zero at that instant because the liquid has no speed):

$$\frac{p_{\text{cyl}}}{\gamma} = \frac{p_{\text{atm}}}{\gamma} - h_s - h_{a,s}$$

where $h_s$ is the static suction lift. At the **end of the suction stroke** the column decelerates and gives back its momentum, so the cylinder pressure rises to $\frac{p_{\text{atm}}}{\gamma} - h_s + h_{a,s}$. On the delivery side the sign is the opposite: the cylinder pressure is greatest at the start of delivery, $\frac{p_d}{\gamma} + H_d + h_{a,d}$, and lowest at the end, $\frac{p_d}{\gamma} + H_d - h_{a,d}$. If $h_{a,d}$ exceeds the delivery head at the end of the stroke, the pressure there can fall below the line pressure and the delivery valve may open early.

![[5.3-08-acceleration-head.png|620]]
*Suction side of Worked Example 5 over one suction stroke, no vessel. The head left above the vapour pressure is lowest at the start of the stroke, where the acceleration head is largest; friction head is small and peaks mid-stroke. Computed.*

### 6.2 Friction head

With $f$ the Darcy friction factor, the loss in a pipe of length $\ell$ and diameter $d$ is $h_f = \dfrac{f\ell}{d}\dfrac{v_p^2}{2g}$ with $v_p = (A/a)r\omega\sin\theta$. It is **zero at the ends and greatest at the middle** of the stroke, $\theta = 90^\circ$, so the acceleration head and the friction head peak at different instants and are **not added** at the same point. *(standard textbook result)*

> [!example] Worked Example 5. Acceleration head and the speed limit of a simplex pump (standard textbook illustration)
> A single-acting simplex pump has a 100 mm bore and 150 mm stroke and runs at 60 rpm. It lifts water at 20 °C from a sump 2.5 m below the cylinder through a 6 m suction pipe of 60 mm diameter. Take $p_{\text{atm}} = 101.325$ kPa, $p_v = 2.34$ kPa and $\rho = 998.2\ \text{kg/m}^3$.
> (a) Find the maximum acceleration head and the NPSH available at the cylinder at the start of the suction stroke.
> (b) Find the largest speed if the pump needs 3.0 m of NPSH.
> (c) Repeat (a) with an air vessel on the suction pipe 0.8 m from the cylinder.
>
> **Geometry.**
>
> $A = \dfrac{\pi}{4}(0.100)^2 = 7.854\times 10^{-3}\ \text{m}^2$; $a = \dfrac{\pi}{4}(0.060)^2 = 2.827\times 10^{-3}\ \text{m}^2$; $\dfrac{A}{a} = 2.778$
>
> $r = 0.075\ \text{m}$, $\omega = \dfrac{2\pi(60)}{60} = 6.283\ \text{rad/s}$
>
> **(a) Acceleration head.**
>
> $h_{a,\max} = \dfrac{\ell}{g}\dfrac{A}{a}\omega^2 r = \dfrac{6.0}{9.81}(2.778)(6.283)^2(0.075) = 5.03\ \text{m}$
>
> $\dfrac{p_{\text{atm}} - p_v}{\gamma} = \dfrac{101.325 - 2.34}{(998.2)(9.81)/1000} = 10.11\ \text{m}$
>
> $\text{NPSH}_A = 10.11 - 2.5 - 5.03 = 2.58\ \text{m}$
>
> **(b) Speed limit.** The allowed acceleration head is $10.11 - 2.5 - 3.0 = 4.61$ m. Since $h_a \propto N^2$:
>
> $N_{\max} = 60\sqrt{\dfrac{4.61}{5.03}} = 57.4\ \text{rpm}$
>
> **(c) With a suction vessel.** Only the 0.8 m between vessel and cylinder is accelerated:
>
> $h_{a,\max} = \dfrac{0.8}{9.81}(2.778)(6.283)^2(0.075) = 0.67\ \text{m}$
>
> $\text{NPSH}_A = 10.11 - 2.5 - 0.67 = 6.94\ \text{m}$
>
> **Friction check.** At mid stroke $v_p = (2.778)(0.075)(6.283) = 1.31$ m/s; for $f = 0.03$, $h_f = \dfrac{0.03(6.0)}{0.060}\dfrac{(1.31)^2}{2(9.81)} = 0.26$ m, small beside $h_a$ and at a different instant.
>
> > [!success] Answer
> > (a) $h_a = 5.03$ m, $\text{NPSH}_A = 2.58$ m, which is below the 3.0 m required, so the pump would knock. (b) At most 57.4 rpm without a vessel. (c) With a suction vessel 0.8 m from the cylinder, $\text{NPSH}_A = 6.94$ m, and the speed is no longer limited by the suction.

> [!warning] Common slip
> Do **not** use the mean velocity in the acceleration head. The relevant quantity is the **peak acceleration** $\omega^2 r$ of the piston, which is $(\pi N/30)^2 (L/2)$. The head grows as $N^2$, so a modest speed increase costs a lot of suction head.

---

## 7. Air vessels and pressure tanks

![[5.3-05-air-vessel.png|680]]
*Left: an air vessel stores the excess of the pump's delivery over the mean (shaded blue) and gives it back when the pump delivers less (shaded pink), so the pipe sees the mean flow. Right: the vessel's position: only the short length between vessel and cylinder is accelerated. Single-acting simplex, computed.*

> [!info] Air vessel (air chamber)
> An **air vessel** is a closed chamber, part full of air, fitted to the pipe as close to the cylinder as practicable. The air is compressed by the surplus flow when the piston delivers faster than the mean and expands to supply flow when it delivers slower. On the **delivery side** it makes the pipe flow nearly steady and removes the pressure pulses; on the **suction side** it supplies the liquid for the cylinder fill and so shortens the length of the column that must be accelerated.
>
> Air vessels are attached to the **discharge side** of reciprocating pumps as the main smoothing device; a **suction vessel** is added where the suction pipe is long or the speed high. *(standard textbook result)*

Two functions result. First, it limits the **speed variation** of the liquid in the long pipe, so that the acceleration head only needs to be supplied over the short length $\ell_1$ between the vessel and the cylinder (Worked Example 5c). Second, it keeps the **delivery pressure** from fluctuating, so valves, pipes and downstream equipment are not hammered. Without it, the cylinder pressure would swing by the delivery-side acceleration head every stroke.

> [!tip] Quick facts
> - The air vessel on the **delivery** pipe should be placed **close to the cylinder**; the nearer it is, the less liquid is accelerated.
> - A board rule of thumb for a steam reciprocating pump is an air chamber of about **2½ times the piston displacement** of the pump.[^airvol]
> - The air in the vessel slowly dissolves in the liquid or is carried away, so a vessel must be **recharged with air** (a snifting valve or a compressor does this), or it becomes waterlogged and stops working.

### 7.1 Size of the vessel

The excess volume to be stored in each stroke, as a fraction of the swept volume per stroke $V_s$ of one cylinder end, depends on the pump arrangement (area of the flow curve above the mean, from Section 5, computed numerically): *(standard textbook result)*

| Pump | Excess volume $\Delta V / V_s$ |
|---|---|
| Simplex single-acting | 0.551 |
| Simplex double-acting | 0.421 |
| Duplex double-acting | 0.169 |
| Triplex single-acting | 0.054 |

If the vessel holds air of volume $V_a$ at mean absolute pressure $p_m$ and the pressure may fluctuate by a total fraction $\varepsilon$ of the mean, Boyle's law at constant temperature ($pV = \text{const}$) gives $\Delta V \approx V_a\,\varepsilon$, so $V_a = \Delta V/\varepsilon$.

> [!example] Worked Example 6. Delivery air vessel of a simplex pump (standard textbook illustration)
> The pump of Worked Example 5 (single-acting, simplex, 100 mm bore, 150 mm stroke) delivers at a mean absolute pressure of 601.3 kPa. The total pressure fluctuation allowed is 3 % of the mean. Find the volume of air in the vessel.
>
> $V_s = \dfrac{\pi}{4}(0.100)^2(0.150) = 1.178\ \text{L}$
>
> $\Delta V = 0.551\,V_s = (0.551)(1.178) = 0.649\ \text{L}$
>
> $V_a = \dfrac{\Delta V}{\varepsilon} = \dfrac{0.649}{0.03} = 21.6\ \text{L} = 18.4\,V_s$
>
> **Check by Boyle.** At the mean pressure the air volume is 21.64 L. At $p_m(1 - 0.015)$ and $p_m(1 + 0.015)$ the volumes are $21.64/0.985 = 21.97$ L and $21.64/1.015 = 21.32$ L, a swing of 0.65 L, which equals $\Delta V$.
>
> > [!success] Answer
> > About 21.6 L of air at 601 kPa absolute, 18 times the swept volume per stroke. A duplex double-acting pump with the same stroke volume would need $0.169/0.551$ of this, 6.6 L, for the same fluctuation.

### 7.2 Pressure tank (Boyle's law on a stored air cushion)

A pump that delivers to a closed pressure tank with an air cushion obeys the same law: the air is compressed between the cut-in and cut-out pressures, and the water that can be drawn is the volume the air gains in expanding. Pressures must be **absolute** in $pV = \text{const}$.

> [!example] Worked Example 7. Drawdown of a pressure tank
> A 200 L tank is 60 % full of water at the cut-out pressure of 300 kPa gauge. The pump starts again at 150 kPa gauge. What volume of water can be drawn between cut-out and cut-in? Take $p_{\text{atm}} = 101.325$ kPa and constant temperature. If the pump delivers 3 m³/h, how long does it take to refill it?
>
> $V_{a1} = 0.40(200) = 80\ \text{L}$ at $p_1 = 300 + 101.325 = 401.325$ kPa
>
> $V_{a2} = V_{a1}\dfrac{p_1}{p_2} = 80\,\dfrac{401.325}{251.325} = 127.75\ \text{L}$
>
> $V_{\text{out}} = V_{a2} - V_{a1} = 127.75 - 80 = 47.75\ \text{L}$
>
> $t = \dfrac{47.75/1000}{3}\times 60 = 0.955\ \text{min} \approx 57\ \text{s}$
>
> > [!success] Answer
> > 47.7 L can be drawn; the pump refills it in about 57 s.

---

## 8. NPSH for positive displacement pumps

The definition is the one in [[Pumps]]: $\text{NPSH}_A$ is the absolute head at the pump suction **above the vapour pressure** of the liquid, a property of the installation; $\text{NPSH}_R$ is a property of the pump. For a tank with surface at pressure $p_0$ and a surface height $z_s$ above the pump (negative for a lift):

$$\text{NPSH}_A = \frac{p_0 - p_v}{\gamma} + z_s - h_{f,s}$$

A **reciprocating** pump needs two corrections, because the suction flow is not steady: *(standard textbook result)*

1. the **acceleration head** $h_{a,s}$ subtracts from the head at the start of every suction stroke, so $\text{NPSH}_A = \dfrac{p_0 - p_v}{\gamma} + z_s - h_{f,s} - h_{a,s}$; this is the value to compare with the pump's requirement, and it is the figure that sets the maximum speed (Worked Example 5);
2. the **valve loss and the inertia of the valve** form part of the $\text{NPSH}_R$ the manufacturer states.

A **rotary** pump draws a nearly steady flow, so no acceleration head arises, but its $\text{NPSH}_R$ rises with speed and with the **viscosity** of the liquid, because the liquid must be pushed into the open pockets through the suction line and port against viscous friction. A viscous liquid is therefore handled at a **lower speed** than water, with a large suction pipe, a short suction line and, if necessary, with the liquid warmed or flooded. *(standard textbook result)*

> [!tip] Quick facts
> - **Suction lift** is limited by atmospheric pressure minus vapour pressure: roughly 10 m for cold water at sea level, less for hot water and at altitude.
> - A positive displacement pump has no best-efficiency point and no "shut-off head," but cavitation still reduces the delivery and damages the pump when the $\text{NPSH}$ falls short.
> - For a liquid at its **boiling point** in a closed tank (a liquefied gas, condensate in a hot well, feed water in a deaerator), $p_0 = p_v$, so $\text{NPSH}_A = z_s - h_{f,s}$: the **static height above the pump minus the suction friction** is all there is.

> [!example] Worked Example 8. NPSH of a liquefied-gas pump (board problem)
> A closed tank holds liquefied butane of specific gravity 0.60 at its pumping temperature. The suction-line loss is 1.5 m and the liquid level is 4 m above the pump (static elevation gain). Find the NPSH available. *(Capote p. III-29, Supplementary Problem 34)*
>
> **Basis.** Butane stands at its boiling point, so $p_0 = p_v$ and the pressure term is zero.
>
> $\text{NPSH}_A = \dfrac{p_0 - p_v}{\gamma} + z_s - h_{f,s} = 0 + 4 - 1.5 = 2.5\ \text{m}$
>
> > [!success] Answer
> > $\text{NPSH}_A = 2.5$ m (of butane). The specific gravity does not enter because every term is already a head in metres of the liquid. Capote's choice (a) is correct.

---

## 9. Rotary pumps

A rotary pump has no valves. A rotor (or two) carries liquid from the suction port to the discharge port in the pockets that form between the rotating parts and the casing, and the meshing or sealing of the parts prevents the return of the liquid. The delivery is almost steady and depends on speed. *(standard textbook result)*

![[5.3-06-rotary-pump-types.png|700]]
*Four rotary pump principles. In each, the liquid is carried between the moving parts and the casing from the suction side (in) to the discharge side (out). Schematic.*

| Pump | How it works | Typical use |
|---|---|---|
| **External gear** | Two gears of equal size mesh in a close-fitting casing. As the teeth unmesh on the suction side, liquid fills the tooth spaces and is carried round the outside of the casing to the discharge side, where the teeth mesh and push it out. | Lubricating oil, fuel transfer, **low and medium pressure** hydraulic systems |
| **Internal gear** | A small external gear meshes with the inside of a larger ring gear; a crescent separates the suction and discharge pockets. | Viscous liquids, fuel oil, resins |
| **Lobe** | Two or three-lobed rotors turn in opposite directions, timed by external gears so that the lobes do not touch. | Food, pulp, slurries, delicate or solid-bearing liquids |
| **Sliding vane** | A rotor with radial vanes turns inside a casing bored off-centre; the vanes follow the bore, and the pockets between them grow on the suction side and shrink on the discharge side. | Light fuels, LPG, solvents, hydraulic power units |
| **Screw** | Two or three screw rotors mesh in a casing; liquid in the thread spaces is displaced axially as the threads mesh. | Heavy fuel oil, crude oil, lubricating oil, high pressure, quiet service |
| **Progressive cavity** | A single helical rotor turns eccentrically in a rubber stator; the cavities travel along the length. | Thick sludge, slurries, shear-sensitive liquids |
| **Peristaltic** | Rollers or a shoe squeeze a flexible tube, pushing the liquid ahead of the point of squeeze. | Chemicals, medical, abrasive fluids (the liquid touches only the tube) |
| **Cam and piston** | An eccentrically bored cam turns in a cylindrical casing with an abutment, so that each turn of the shaft sweeps the cavity. | Light-duty transfer |

*(the gear, screw, vane and cam-and-piston definitions follow the wording used in board questions; the rest are standard textbook results)*

> [!tip] Quick facts
> - A **rotor** is that part of a rotary pump which is mounted on the drive shaft and acts as the principal pumping member.
> - Gear pumps used in hydraulic systems suit **low and medium pressure**.
> - **A pump used to transfer fuel** is usually a **gear pump**.
> - A rotary pump must have a **pressure relief valve** on the discharge, set above the working pressure; it protects the line and the pump from excessive pressure.

### 9.1 Displacement per revolution

The delivery of a rotary pump is displacement per revolution times speed times volumetric efficiency:

$$Q = e_v\,V_d\,N$$

where $V_d$ is the displacement per revolution (volume swept per revolution, in m³/rev) and $N$ the speed in rev/s. The torque is $T = \dfrac{\Delta p\,V_d}{2\pi\,e_{m}}$ with $e_m$ the **mechanical** efficiency, and the hydraulic and shaft powers follow Section 4: $P_w = Q\,\Delta p$, $P_b = P_w/e$. *(standard textbook result)*

**Sliding vane pump.** If the casing bore has radius $R$ and the rotor radius $r$, with eccentricity $e = R - r$ and width $b$, the volume swept per revolution (thin vanes) is the area between the two circles times $b$: *(standard textbook result)*

$$V_d = \pi b\left(R^2 - r^2\right) = \pi b\,e\,(R + r)$$

**External gear pump.** Each gear carries liquid in its tooth spaces, roughly half of the annulus between the outside diameter $D_o$ and the root diameter $D_i$; for two equal gears of width $b$:

$$V_d \approx \frac{\pi}{4}\left(D_o^2 - D_i^2\right) b$$

> [!example] Worked Example 9. Rotary pump, hydraulic power and efficiency (board problem)
> A rotary pump is direct-connected to a 5 hp electric motor running at full load. It handles oil of specific gravity 0.85 at 21 °C at 20 L/s against a total pressure rise of 175 kPa. Find the hydraulic horsepower and the pump efficiency. *(Capote Ch. 3, Past Board Problem 14, pp. III-14 to III-15)*[^mecheff]
>
> **Basis.** The motor output at full load is taken as the pump's brake power, 5 hp, with 1 hp = 0.7457 kW.
>
> **Hydraulic power** (the specific gravity cancels).
>
> $P_w = Q\,\Delta p = (0.020\ \text{m}^3/\text{s})(175\ \text{kPa}) = 3.50\ \text{kW}$
>
> Check through the head: $\gamma = (9.81)(0.85) = 8.34\ \text{kN/m}^3$, $H = \dfrac{175}{8.34} = 20.99\ \text{m}$, $P_w = (8.34)(0.020)(20.99) = 3.50\ \text{kW}$.
>
> $P_w = \dfrac{3.50}{0.7457} = 4.69\ \text{hp}$
>
> **Efficiency.**
>
> $e_p = \dfrac{P_w}{P_b} = \dfrac{4.69}{5} = 0.939$
>
> > [!success] Answer
> > Hydraulic power 4.69 hp (3.50 kW); efficiency 94 %. Choice (a).

> [!example] Worked Example 10. Vane and gear pumps from their geometry (standard textbook illustration)
> **(a)** A sliding-vane pump has a casing bore of 90 mm, a rotor of 70 mm and a width of 30 mm, and turns at 1450 rpm. It delivers at 7 MPa with a volumetric efficiency of 90 % and an overall efficiency of 82 %. Find the displacement, delivery, and shaft power and torque.
>
> $R = 45\ \text{mm},\ r = 35\ \text{mm},\ e = 10\ \text{mm}$
>
> $V_d = \pi b\,e\,(R + r) = \pi(0.030)(0.010)(0.080) = 75.40\ \text{cm}^3/\text{rev}$
>
> $Q_{th} = V_d N = (75.40\times 10^{-6})\dfrac{1450}{60} = 1.822\ \text{L/s}$; $\quad Q = 0.90\,Q_{th} = 1.640\ \text{L/s}$
>
> $P_w = Q\,\Delta p = (1.640\times 10^{-3})(7000) = 11.48\ \text{kW}$; $\quad P_b = \dfrac{11.48}{0.82} = 14.0\ \text{kW}$
>
> $T = \dfrac{P_b}{2\pi N/60} = \dfrac{14\,000}{151.8} = 92.2\ \text{N}\cdot\text{m}$
>
> The torque of a perfect pump would be $\dfrac{\Delta p\,V_d}{2\pi} = 84.0\ \text{N}\cdot\text{m}$.
>
> **(b)** A gear pump has gears with $D_o = 60$ mm, $D_i = 48$ mm, width 25 mm, at 1750 rpm, $e_v = 92\ \%$.
>
> $V_d = \dfrac{\pi}{4}(0.060^2 - 0.048^2)(0.025) = 25.45\ \text{cm}^3/\text{rev}$
>
> $Q_{th} = (25.45)(1750)/1000 = 44.5\ \text{L/min}$; $\quad Q = 0.92(44.5) = 41.0\ \text{L/min}$
>
> > [!success] Answer
> > (a) 75.4 cm³/rev; 1.64 L/s; 14.0 kW shaft power; 92.2 N·m. (b) 25.4 cm³/rev; 41.0 L/min.

### 9.2 Viscous liquids and clearances

Slip in a rotary pump is leakage through the **running clearances** from the discharge back to the suction, and it grows with $\Delta p$ and with the cube of the clearance, while a more viscous liquid leaks less (right panel of the first figure). That is why rotary pumps handle **viscous** liquids very well (heavy fuel oil, lubricating oil, syrups) with a high volumetric efficiency, and run poorly on thin liquids at high pressure. A viscous liquid also needs a lower speed (the pockets must fill) and more power. Abrasive solids erode the clearances and raise the slip permanently; lobe, progressive cavity, and peristaltic pumps are chosen for them. *(standard textbook result)*

---

## 10. Positive displacement and centrifugal pumps compared

| Feature | Positive displacement | Centrifugal |
|---|---|---|
| Energy transfer | Pressure on a moving boundary | Kinetic energy by impeller, then conversion to pressure |
| Flow | Nearly constant at constant speed, set by displacement | Varies with system head |
| Head or pressure | Set by the system, limited by the relief valve and strength | Set by speed and impeller diameter, limited at shut-off |
| Characteristic | Steep, almost vertical $Q$-$H$ line | Falling $H$-$Q$ line |
| Flow control | Speed, bypass; **never** a discharge throttle | Discharge throttle, speed |
| Pulsation | Present (reciprocating); small (rotary) | Smooth |
| Best duty | High pressure, small flow, viscous liquids, metering | Large flow, moderate head, thin liquids |
| Viscosity effect | Efficiency **improves** (less slip) | Efficiency **falls** sharply |
| Self-priming | Yes | No, unless fitted |
| Start against closed discharge | Not allowed | Allowed for a short time |
| Solids | Limited (diaphragm, lobe, progressive cavity handle them) | Handled by open impellers |
| Cost and size per kW | Larger, more wear parts | Compact, fewer parts |

*(standard textbook result, Cengel and Cimbala Ch. 14 and Khurmi)*

> [!tip] Quick facts
> - A positive displacement pump **may be used where a centrifugal pump is unsuitable**: high head with small flow, thick liquids, metering, and self-priming.
> - **Boiler feed pumps** in small plants are positive displacement (reciprocating) because of the high pressure at low flow; large plants use multistage centrifugal pumps ([[Condensers, Cooling Towers and Feedwater Pumps]]).
> - Two or more positive displacement pumps connected **in parallel** add their flows because each delivers its displacement independently; for centrifugal pumps the sum is found on the head curves ([[Pumps]]).

---

## 11. Self-checks

> [!question]- 1. A reciprocating pump of fixed speed is delivering less water than its displacement. A mechanic closes the discharge valve a little further. What happens to the flow and to the pressure?
> > [!success]- Answer
> > The flow stays almost the same (it is set by displacement, less a small slip) and the **pressure rises** until the closed valve is wide open again or the relief valve lifts. Throttling does not control the flow of a positive displacement pump; it only raises power and pressure, and may burst a pipe if there is no relief valve.

> [!question]- 2. A pump has a displacement of 0.050 m³/s and an actual discharge of 0.046 m³/s. State the slip, $e_v$ and $C_d$. What would a discharge of 0.052 m³/s tell you?
> > [!success]- Answer
> > $S = 0.004$ m³/s, $\%S = 8\ \%$, $e_v = C_d = 0.92$. A discharge of 0.052 m³/s gives $C_d = 1.04$ and **negative slip** of 4 %, which implies a long suction pipe, a short delivery pipe and high speed, so that the liquid inertia opens the delivery valve early.

> [!question]- 3. Why does doubling the speed of a reciprocating pump with a long suction pipe cut the NPSH available so much more than doubling the friction would?
> > [!success]- Answer
> > The acceleration head varies with $N^2$, so doubling the speed multiplies it by four, and it acts at the start of the stroke where the cylinder pressure is already the lowest. Friction head also rises with $N^2$ but peaks mid-stroke and is usually much smaller than the acceleration head at the start of the stroke.

> [!question]- 4. Where should the air vessel be fitted, and what happens if it loses its air?
> > [!success]- Answer
> > On the discharge (and, for a long or fast suction, on the suction) as close to the cylinder as possible, so that only a short length of liquid is accelerated. Without the air cushion the vessel is full of liquid and cannot store the excess delivery, so the pipe sees the full pulsation again and the acceleration head returns.

> [!question]- 5. Why does a triplex single-acting pump have a smaller peak-to-mean flow ratio than a duplex double-acting pump?
> > [!success]- Answer
> > Three flows offset 120 degrees overlap with a sum that varies from 0.91 to 1.05 of the mean, while the duplex double-acting sum varies from 0.79 to 1.11 of the mean. More cylinders with equal crank offsets fill the zero-flow gaps better, and an odd number is smoother than an even number.

> [!question]- 6. A rotary gear pump delivers 45 L/min of light oil at 1 MPa with a volumetric efficiency of 95 %. The same pump handles heavy oil, so what happens to $e_v$ and the power?
> > [!success]- Answer
> > With heavy oil the slip is lower, so $e_v$ rises toward 100 % and the delivery gets closer to the displacement. The power input rises because of viscous shear in the clearances and the greater suction and discharge line friction, and the speed may have to be reduced so that the pockets fill.

> [!question]- 7. A closed tank holds a liquid at its boiling point. The pump is 3 m below the liquid level, with 0.8 m of suction friction. What is $\text{NPSH}_A$ and does the specific gravity matter?
> > [!success]- Answer
> > $\text{NPSH}_A = 3 - 0.8 = 2.2$ m of the liquid, because $p_0 = p_v$. The specific gravity does not matter, since every term is a head of the liquid itself.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1: Displacement and delivery from dimensions**

- **Spot it.** Bore, stroke, rpm, single or double acting, "volumetric efficiency" or "slip" given; asked for delivery, displacement or speed.
- **3-Minute Steps.**
  1. Single-acting: $V_D = \frac{\pi}{4}D^2 L N$. Double-acting: double it, or subtract the rod area once if a rod diameter is given: $\frac{\pi}{4}LN(2D^2 - d^2)$. Multiply by the number of cylinders.
  2. Keep one length unit (all in or all m). Convert rpm to per minute or per second consistently.
  3. $e_v = 1 - \%S/100$; $Q = e_v V_D$.
- **Traps & conventions.** "A $3 \times 4 \times 6$ pump" is steam diameter, **liquid diameter**, stroke, in that order, so the bore of the liquid end is the **second** number. Rpm of a double-acting pump is revolutions, so a double-acting pump delivers twice per revolution; do not double the rpm and the area both. Capote's formulas give one cylinder; multiply by the number of cylinders.
- **Sanity check.** A 6 in by 2.5 in single-acting piston at 300 rpm gives about 12 ft³/min and 5.4 L/s per cylinder, so 94 % gives about 11.5 ft³/min; the answer must be a little below displacement.

**Pattern 2: Slip, $C_d$ and conceptual items**

- **Spot it.** "Percent slip", "coefficient of discharge", "negative slip".
- **3-Minute Steps.** $e_v = C_d = Q/V_D$; $\%S = (1 - C_d)\times 100$. A positive slip gives $C_d < 1$; negative slip gives $C_d > 1$.
- **Traps & conventions.** The theoretical discharge in $C_d$ is the **piston displacement**, which makes $C_d$ equal to $e_v$.
- **Sanity check.** $\%S + 100\,e_v = 100$.

**Pattern 3: Power of a pump from flow and pressure or head**

- **Spot it.** Liquid specific gravity, flow in L/s or gpm, pressure in kPa or head in m, "hp" or "kW", "efficiency".
- **3-Minute Steps.**
  1. $P_w = Q\,\Delta p$ (kW with $Q$ in m³/s, $\Delta p$ in kPa); or $P_w = \gamma Q H$ with $\gamma = 9.81\,\text{SG}$ kN/m³.
  2. Brake power $= P_w/e_p$; motor input $= P_b/e_m$.
  3. 1 hp = 0.7457 kW.
- **Traps & conventions.** Use the **actual** discharge. For a pressure rise given in kPa the specific gravity cancels; do not multiply by SG a second time. A source that calls $P_w/P_b$ the "mechanical efficiency" means the **pump efficiency**.[^mecheff]
- **Sanity check.** 20 L/s at 175 kPa is 3.5 kW; check 1 L/s at 100 kPa is 0.1 kW.

**Pattern 4: Pressure tank and air cushion**

- **Spot it.** "Pressure tank", cut-in and cut-out gauge pressures, fraction full of water, "volume that can be taken out".
- **3-Minute Steps.**
  1. Add $p_{\text{atm}}$ (101.325 kPa) to each gauge reading.
  2. Air volume at cut-out $= V_{\text{tank}}\times(1 - \text{water fraction})$.
  3. $V_{a2} = V_{a1}\,p_1/p_2$; drawdown $= V_{a2} - V_{a1}$.
- **Traps & conventions.** Gauge pressure in Boyle's law is the usual error and changes the answer by about 30 %.
- **Sanity check.** Drawdown must be less than the water volume in the tank.

**Pattern 5: Work or force by a hydraulic pump**

- **Spot it.** A load lifted by a hydraulic hoist at a constant pressure; "volume the pump should displace".
- **3-Minute Steps.** $V = mgh/p$; divide by the efficiency if one is given.
- **Traps & conventions.** kJ over kPa gives m³ directly.
- **Sanity check.** A 1.2 t load lifted 1.5 m is about 18 kJ; at 700 kPa that is about 25 L.

**Pattern 6: NPSH and the acceleration head**

- **Spot it.** Closed tank of a liquefied gas or hot well, "NPSH available", suction lift, "pump speed too high".
- **3-Minute Steps.**
  1. $\text{NPSH}_A = (p_0 - p_v)/\gamma + z_s - h_{f,s}$; $z_s$ negative for a lift.
  2. For a reciprocating pump, subtract $h_{a,s} = \dfrac{\ell}{g}\dfrac{A}{a}\left(\dfrac{2\pi N}{60}\right)^2 r$.
  3. At the boiling point $p_0 = p_v$ and only $z_s - h_{f,s}$ remains.
- **Traps & conventions.** Use **absolute** pressures. Acceleration head acts at the **start** of the stroke; friction head at mid stroke; do not add them.
- **Sanity check.** Doubling the speed multiplies $h_a$ by 4.

---

## Appendix A. Formula sheet

**Reciprocating pump**

| Quantity | Relation | Symbols |
|---|---|---|
| Displacement, single-acting | $V_D = \frac{\pi}{4}D^2 L N$ | $D$ bore, $L$ stroke, $N$ rpm |
| Displacement, double-acting, rod neglected | $V_D = \frac{\pi}{2}D^2 L N$ | |
| Displacement, double-acting, rod considered | $V_D = \frac{\pi}{4}LN(2D^2 - d^2)$ | $d$ rod diameter |
| Slip | $S = V_D - Q$ | $Q$ actual discharge |
| Percent slip | $\%S = (V_D - Q)/V_D \times 100$ | |
| Volumetric efficiency | $e_v = Q/V_D = 1 - \%S/100$ | |
| Coefficient of discharge | $C_d = Q_a/Q_{th} = e_v$ | $<1$ positive slip, $>1$ negative |
| Power | $P_w = \gamma Q H = Q\,\Delta p$; $P_b = P_w/e_p$ | kW |
| Indicated power per face | $P_i = p_m A L N$ | $p_m$ indicator mean pressure |
| Peak flow, SA simplex | $\pi\,ALN/60$ | $=\pi Q_{mean}$ |
| Piston motion | $x = r(1 - \cos\theta)$; $v = r\omega\sin\theta$; $a = r\omega^2\cos\theta$ | $r = L/2$, $\omega = 2\pi N/60$ |
| Acceleration head | $h_a = \frac{\ell}{g}\frac{A}{a}\omega^2 r\cos\theta$ | $\ell$, $a$ pipe length, area |
| Friction head | $h_f = \frac{f\ell}{d}\frac{v_p^2}{2g}$, $v_p = \frac{A}{a}r\omega\sin\theta$ | |
| Air vessel volume | $V_a = \Delta V/\varepsilon$, $\Delta V = k V_s$ | $k$ from Section 7.1 |
| Boyle (tank) | $p_1 V_1 = p_2 V_2$ | absolute pressures |
| Load work | $V = mgh/p$ | |
| NPSH available | $\frac{p_0 - p_v}{\gamma} + z_s - h_{f,s} - h_{a,s}$ | $z_s<0$ for a lift |

**Rotary pump**

| Quantity | Relation |
|---|---|
| Delivery | $Q = e_v V_d N$ ($N$ rev/s) |
| Sliding vane displacement | $V_d = \pi b(R^2 - r^2) = \pi b e (R + r)$ |
| External gear displacement | $V_d \approx \frac{\pi}{4}(D_o^2 - D_i^2)b$ |
| Torque | $T = \Delta p V_d/(2\pi e_m)$ |
| Hydraulic power | $P_w = Q\,\Delta p$ |

## Appendix B. Board traps

1. **Single or double acting.** Double-acting means two deliveries per revolution. The rpm is not doubled; the displacement is.
2. **The rod.** The rod reduces only the rod end, so subtract $\frac{\pi}{4}d^2 LN$ once.
3. **Cylinders.** Duplex and triplex multiply by 2 and 3 (and by 2 more if double-acting).
4. **Size marking.** $3 \times 4 \times 6$ is steam cylinder, liquid cylinder, stroke, in inches.
5. **Slip against $C_d$.** Positive slip: $C_d < 1$. Negative slip: $C_d > 1$ (long suction, short delivery, high speed).
6. **Slip is not "volumetric efficiency".** $e_v = 1 - \text{slip}$.
7. **Specific gravity.** In $P = Q\,\Delta p$ it cancels. In $P = \gamma Q H$ it enters once through $\gamma$.
8. **Absolute pressure** in Boyle and NPSH; gauge pressure in a tank problem is the usual error.
9. **Acceleration head** varies with $N^2$, peaks at the start of the stroke, and is not added to the friction head.
10. **The air vessel** must be near the cylinder and recharged with air; without it the acceleration head is of the full pipe length.
11. **Closed discharge.** Positive displacement pumps are not throttled; a relief valve is required.
12. **Convention split.** The reviewer defines the coefficient of discharge on the displacement of the piston, and textbooks agree; the "mechanical efficiency" it assigns to a pump in Past Board Problem 14 is the pump efficiency.[^mecheff]

## Appendix C. Source index

| Source | Pages | Used in |
|---|---|---|
| Capote and Mandawe, IPE Reviewer, Ch. 3 Pumps | p. III-1, PDF p. 61 (classification) | Section 1 |
| | pp. III-2 to III-4 (heads, power, efficiency) | Section 4 |
| | pp. III-4 to III-5, PDF p. 63 (piston displacement, slip, $e_v$) | Section 3 |
| | pp. III-14 to III-15, PDF p. 68 (Past Board Problem 14) | Worked Example 9 |
| | p. III-29, PDF p. 74 (Supplementary Problem 34) | Worked Example 8 |
| | p. III-38, PDF p. 79 (coefficient of discharge) | Section 3 |
| Khurmi, Hydraulics, reciprocating pumps chapter | not checked in the cloud | Sections 2 to 7 |
| Cengel and Cimbala, Fluid Mechanics, Ch. 14 | not checked in the cloud | Sections 1, 9, 10 |

The Capote printed page numbers are those read from the text layer of the reviewer (PDF pages 61 to 64, 68, 74 and 79) and were not checked against the scanned pages. The standard textbook references are chapter-level; their page numbers were not checked in the cloud.

[^rod]: The rod end area is $\frac{\pi}{4}(D^2 - d^2)$; the sum with the full-face end is $\frac{\pi}{4}(2D^2 - d^2)$, which is the third displacement form. The text layer shows the rod-neglected form as "$DLN$" with the constant lost; the physical formula $\frac{\pi}{2}D^2LN$ is used here. *(Capote p. III-4)*
[^cd]: The reviewer's printed choice reads as $Q_a/Q_b$ for the coefficient of discharge with $Q_b$ the theoretical discharge; in the text layer the symbol is garbled. The definition used here is the standard one, $C_d = Q_{actual}/Q_{theoretical}$. *(Capote p. III-38)*
[^airvol]: The "2½ times the piston displacement" air chamber for steam reciprocating pumps is a board rule of thumb that the cloud copy of the sources could not confirm against a printed handbook; sizes in practice depend on pump type and allowable pressure variation, and Section 7.1 gives the calculated route.
[^mecheff]: Capote labels $P_w/P_b$ as "mechanical efficiency" in the rotary-pump problem. The ratio of hydraulic power to brake power is the **pump efficiency**; mechanical efficiency is the ratio of useful shaft power to the power at the shaft input, with the friction of bearings and seals in it. The number, 94 %, is the same. *(Capote pp. III-14 to III-15)*
