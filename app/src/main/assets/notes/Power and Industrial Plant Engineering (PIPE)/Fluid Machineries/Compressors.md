---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Fluid Machineries
topic: "Compressors"
subtopic:
  - Reciprocating compressors
  - Multistage compression and intercooling
  - Centrifugal and axial compressors
  - Surge, choke and performance maps
  - Rotary compressors
concepts:
  - Positive-displacement and dynamic compressors
  - Isothermal, polytropic and isentropic compression work
  - Compressor, isothermal, adiabatic and polytropic efficiency
  - Clearance, volumetric efficiency, free air delivered
  - Mean effective pressure and piston speed
  - Multistage compression, optimum intermediate pressure, intercooler heat
  - Centrifugal compressor, Euler work, slip factor, velocity triangles
  - Axial compressor stage, degree of reaction, stage pressure ratio
  - Surge, stall, choke, performance map, corrected flow and speed
  - Screw, sliding vane, Roots, liquid-ring and scroll compressors
sources:
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Ch. 2 Compressors: pp. II-1 to II-40"
  - "ALCO, PIPE ALCO Book, Air Compressor Nos. 3 to 36 (printed pp. 253 to 275), as worked in P5B.2"
  - "Standard turbomachinery textbooks (Cengel & Boles Ch. 7; Cengel & Cimbala Ch. 14; Dixon & Hall Ch. 7 and 8), cited by chapter only"
status: unread
board-subject: PIPE
tags:
  - compressors
  - multistage-compression
  - centrifugal-compressor
  - axial-compressor
  - surge
semester: 3rd Year - 2nd Semester
needs:
  - "[[Turbomachinery Fundamentals]]"
  - "[[Thermodynamic Properties and Processes of Gases and Vapors]]"
---

# Compressors

> [!abstract] Overview
> - **Section 1** sorts compressors into positive-displacement and dynamic machines and states what each family delivers.
> - **Section 2** is the thermodynamics common to every compressor: reversible work for isothermal, polytropic and isentropic paths, discharge temperature, heat removed, and the four efficiencies.
> - **Section 3** is the reciprocating machine: displacement, clearance, volumetric efficiency, free air delivered, power, mean effective pressure and the limits of one stage.
> - **Section 4** is multistage compression: why intercooling saves work, the optimum intermediate pressure derived for two and $s$ stages, intercooler heat, imperfect intercooling.
> - **Section 5** is the centrifugal compressor: parts, Euler work, velocity triangles, slip, stage pressure ratio.
> - **Section 6** is the axial compressor: blade rows, degree of reaction, stage temperature rise and pressure ratio.
> - **Section 7** is surge, stall and choke, the performance map, corrected flow and speed, and capacity control.
> - **Section 8** is the rotary family: screw, sliding vane, Roots, liquid-ring and scroll.
> - **Worked examples:** eight from Capote and Mandawe's problem set, each re-solved in Python, and six built on this pack's own relations (polytropic efficiency, three-stage with imperfect intercooling, centrifugal impeller, axial stage, map flow and screw compressor).

**Sources.** Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 2 *Compressors*, cited *(Capote & Mandawe, p. II-n)*; this chapter gives the reciprocating spine and the problem set. Theory the board books do not carry (Euler equation, slip, axial stages, surge, maps, rotary machines) is standard textbook material, cited by chapter *(Cengel & Cimbala, Ch. 14)*, *(Dixon & Hall, Ch. 7)*, and marked as such.

**How to read this pack.** Sections 1, 2 and 7 to 8 are description plus a few relations. Sections 3 and 4 are the calculation core: nearly every board compressor problem is a reciprocating-compressor problem and reduces to displacement, volumetric efficiency, work and (for two stages) the intercooler pressure. Sections 5 and 6 give the dynamic machines the quantitative treatment the board asks only occasionally, but the concept questions (surge, choke, slip, reaction) come from there.

**Assumed background.** Ideal-gas relations and polytropic processes ([[Equations of State; Ideal and Real Gases]]), the steady-flow energy equation ([[First Law for Open Systems (Control Volumes)]]), entropy ([[Entropy]]), the Brayton cycle ([[Gas Power Cycles]]), and the general pump and fan background of [[Pumps]], [[Fans and Blowers]] and [[Turbomachinery Fundamentals]].

> [!note] Relation to [[Air Compressors]]
> [[Air Compressors]] (Industrial Plant Engineering) already carries the plant-side practice for reciprocating air compressors and eight ALCO board problems: types and sizes, displacement, volumetric efficiency, power, two-stage intercooler pressure and heat, piston speed and mean effective pressure. This pack does not repeat those problems. It adds the thermodynamic derivations behind them, the optimum intermediate pressure for $s$ stages, polytropic efficiency, imperfect intercooling, and everything dynamic and rotary: centrifugal and axial machines, surge, choke, performance maps, screw and vane compressors. The worked examples here come from the other half of Capote and Mandawe's problem set.

---

## 1. Classification of compressors

> [!info] Compressor
> A **compressor** is a machine that raises the pressure of a gas by doing work on it. It differs from a **fan** or **blower** only by the pressure ratio: a fan moves gas with a rise small enough that density change is neglected, a blower gives a modest rise, and a compressor gives a rise large enough that compressibility and heating of the gas matter *(Capote & Mandawe, p. II-1; see [[Fans and Blowers]])*.

Compressors are divided by how they transfer energy to the gas.

| Family | Principle | Examples | Delivery |
|---|---|---|---|
| **Positive displacement, reciprocating** | A piston traps a volume and reduces it | single- and double-acting air compressors, diaphragm | small to medium flow, high pressure ratio |
| **Positive displacement, rotary** | Rotating elements trap and carry volumes, with or without internal volume reduction | screw, sliding vane, liquid ring, scroll (internal compression); Roots lobe (none) | medium flow, moderate pressure |
| **Dynamic, centrifugal (radial)** | Impeller raises kinetic energy, diffuser converts it to pressure | single or multistage, turbo-compressor | large flow, moderate pressure ratio per stage |
| **Dynamic, axial** | Rotor and stator blade rows diffuse the flow along the shaft axis | gas-turbine and jet-engine compressors | very large flow, small ratio per stage |
| **Jet (ejector)** | Momentum of a motive fluid entrains gas | hydraulic jet, vapor jet | vacuum and exhauster service |

*(Classification: Capote & Mandawe, p. II-1; Cengel & Cimbala, Ch. 14.)*

> [!tip] Quick fact
> - **Positive-displacement** machines give nearly constant **volume flow** and let the pressure float with the system. **Dynamic** machines give nearly constant **pressure** and let the flow float with the system.
> - Capote and Mandawe's size ranges: reciprocating to 5000 to 10 000 ft³/min and 1000 atm; rotary without liquid seals to 50 000 ft³/min at 5 to 20 psi; centrifugal 500 to 100 000 ft³/min and up to 150 psi in 10 to 15 stages; axial 2000 to 100 000 ft³/min and about 75 psi in a 20 or 25 stage unit *(p. II-1, as tabulated in [[Air Compressors]])*.
> - A **centrifugal stage** raises the pressure by a factor of about 1.5 to 3; an **axial stage** only about 1.1 to 1.4 (textbook typical values, Dixon & Hall Ch. 7 and 8).

> [!tip] Quick fact
> A single reciprocating stage is limited to a pressure ratio of about 4 to 6 by the discharge temperature and by volumetric efficiency, Section 3. Above that the compression is split into **stages** with **intercooling**, Section 4.

![[5.6-01-compression-paths-pv.png|560]]
*The three idealized compression paths from the same intake state to the same discharge pressure ($r = 6$). The area to the left of each curve down to the intake line is the work; isothermal is smallest. Computed from the relations of Section 2.*

---

## 2. Thermodynamics of compression

### 2.1 Reversible steady-flow work

For a steady-flow compressor with negligible changes in kinetic and potential energy, the first law gives $w = (h_2 - h_1) + q_{\text{out}}$ and, for a reversible path, the work per unit mass is

$$ w = \int_1^2 v\,dp $$

For an ideal gas along a polytropic path $pv^n = C$ with $n \ne 1$:

$$ w = \frac{n}{n-1}\,p_1v_1\left[\left(\frac{p_2}{p_1}\right)^{\frac{n-1}{n}} - 1\right] = \frac{n}{n-1}\,RT_1\left[\left(\frac{p_2}{p_1}\right)^{\frac{n-1}{n}} - 1\right] $$

and for $n = 1$ (isothermal), $w = p_1v_1\ln(p_2/p_1) = RT_1\ln(p_2/p_1)$. The isentropic case is the polytropic with $n = k$. Multiplied by mass flow $\dot m$ (or by the intake volume flow $\dot V_1$ in place of $v_1$ with $p_1\dot V_1 = \dot m R T_1$) the same expressions give power *(Capote & Mandawe, pp. II-3, II-4; Cengel & Boles, Ch. 7)*.

> [!info] Work of compression, per unit time
> $W_{\text{poly}} = \dfrac{n\,p_1\dot V_1}{n-1}\left[r^{\frac{n-1}{n}} - 1\right]$, $\quad W_{\text{isen}}$ with $n = k$, $\quad W_{\text{iso}} = p_1\dot V_1\ln r$, with $r = p_2/p_1$ (absolute pressures).
>
> Units: $p$ in kPa and $\dot V_1$ in m³/s give kW. $\dot V_1$ is the volume actually drawn in, **at intake conditions**.
>
> *(Capote & Mandawe, pp. II-3, II-4)*

> [!tip] Quick fact
> - **Isothermal work is the least, isentropic the most**, polytropic with $1 < n < k$ in between. At $r = 6$ and $T_1 = 300$ K the work of air per kilogram is 154.3 kJ/kg (isothermal), 191.1 kJ/kg ($n = 1.3$) and 201.5 kJ/kg (isentropic).
> - The **temperature at discharge** follows $T_2 = T_1 r^{(n-1)/n}$: 453.6 K for $n = 1.3$, 500.6 K for isentropic compression, against 300 K isothermal.
> - **Clearance does not change the work per kilogram** of gas delivered, because the gas trapped in the clearance returns the work it absorbed on its re-expansion. Clearance only reduces the mass drawn in per stroke, Section 3.

The reason the ordering is physical, and not a convention: along any path the work is $\int v\,dp$ and, at a given pressure, a hotter gas has a larger specific volume. The isothermal path keeps the gas coldest and so keeps $v$ smallest, and the isentropic path (no heat removal) makes it hottest. This is why every large compressor is cooled, by water jackets on the cylinders and by intercoolers between stages.

### 2.2 Heat removed during polytropic compression

The first law gives $q_{\text{out}} = w - c_p(T_2 - T_1)$. With $w = \frac{n}{n-1}R(T_2-T_1)$ and $c_p = \frac{kR}{k-1}$,

$$ q_{\text{out}} = c_v\,\frac{k-n}{n-1}\,(T_2 - T_1) = w\,\frac{k-n}{n(k-1)} $$

per unit mass. For air, $r = 6$, $n = 1.3$ and $T_1 = 300$ K, the cooling carries away about 36.7 kJ/kg, a fifth of the 191.1 kJ/kg of work. For $n = 1$ the whole of the work leaves as heat; for $n = k$ none does *(standard textbook result)*.

### 2.3 Efficiencies

Compressor efficiency terms have several definitions in use. Each compares an ideal work with an actual one.

> [!info] Efficiencies of a compressor
> - **Isothermal efficiency** $\eta_{\text{iso}} = W_{\text{iso}}/W_{\text{actual}}$. The yardstick for cooled reciprocating machines.
> - **Adiabatic (isentropic) efficiency** $\eta_s = W_{\text{isen}}/W_{\text{actual}}$, equal for a dynamic machine to $\dfrac{T_{2s} - T_1}{T_2 - T_1}$. Capote and Mandawe define it as isentropic work over the actual fluid work *(p. II-4)*.
> - **Compressor efficiency** $e_c$: compressor (fluid) power over brake power *(Capote & Mandawe, p. II-4)*. Brake power $= $ fluid power $/\,e_c$.
> - **Mechanical efficiency** $e_m$: indicated power over brake power, so that $\text{brake} = \text{indicated}/e_m$.
> - **Polytropic (small-stage) efficiency** $\eta_p$: the efficiency of an infinitesimal stage, constant through the machine; $\eta_p = \dfrac{(k-1)/k}{(n-1)/n}$ for compression.

The adiabatic efficiency of a dynamic compressor of pressure ratio $r$ depends on $r$ even when $\eta_p$ does not, because later increments of pressure are compressed from a hotter gas and cost more. The two are linked by

$$ \eta_s = \frac{r^{(k-1)/k} - 1}{r^{(k-1)/(k\,\eta_p)} - 1} $$

so $\eta_p$ is the preferred figure for comparing machines of different pressure ratio, and $\eta_s$ is the one board problems quote *(Cengel & Boles, Ch. 7; Dixon & Hall, Ch. 7)*.

> [!warning] Convention split on the word "efficiency"
> Capote and Mandawe give both "compressor efficiency" (fluid power over brake power) and "adiabatic efficiency" (isentropic work over actual fluid work) *(p. II-4)*, and board problems then use "efficiency" for the ratio of isothermal or isentropic work to the **motor or shaft input** (e.g. Example 5 below, and [[Air Compressors]], Worked Example 6). Read which numerator (isothermal, isentropic, actual fluid work) and which denominator (indicated, shaft, motor input) the statement names; Pattern 6 of the Solving Guide lists the usual cases.

![[5.6-05-optimum-intermediate-pressure.png|500]]
*Total work of a two-stage compressor against the intermediate pressure: the minimum sits at $p_x = \sqrt{p_1p_2}$ (Section 4). Computed for $r = 9$, $n = 1.3$.*

> [!example] Worked Example 1. Ideal single stage without clearance (Capote and Mandawe Problem 1, a past ME Board problem)
> An ideal single-stage air compressor without clearance takes in air at 100 kPa and 16 °C and delivers it at 413 kPa after isentropic compression. Find the work done by the compressor per kilogram. *(Capote & Mandawe, p. II-8)*
>
> **Basis:** air, $R = 0.287$ kJ/kg·K, $k = 1.4$, $T_1 = 289$ K.
>
> **1. Work, isentropic**
>
> $w = \dfrac{k}{k-1}RT_1\left[r^{(k-1)/k} - 1\right]$
>
> $r = 413/100 = 4.13$, $\quad r^{0.4/1.4} = 4.13^{0.2857} = 1.4999$
>
> $w = \dfrac{1.4}{0.4}(0.287)(289)(0.4999) = 145.04\ \text{kJ/kg}$
>
> > [!success] Answer
> > $w = $ **145 kJ/kg** done on the air (the book prints it as $-145$, choice d, with the sign that marks work input).

> [!example] Worked Example 2. Polytropic exponent, discharge temperature and polytropic efficiency (built on Section 2)
> Air at 100 kPa and 300 K is compressed to 600 kPa in a dynamic compressor of adiabatic efficiency 0.80. Find the actual discharge temperature, the work per kilogram, the equivalent polytropic exponent and the polytropic efficiency. Take $c_p = 1.005$ kJ/kg·K and $k = 1.4$. *(This pack's own relations; Cengel & Boles, Ch. 7.)*
>
> **1. Isentropic discharge temperature and work**
>
> $T_{2s} = 300\,(6)^{0.4/1.4} = 500.55$ K
>
> $w_s = 1.005\,(500.55 - 300) = 201.56$ kJ/kg
>
> **2. Actual work and temperature**
>
> $w = w_s/\eta_s = 201.56/0.80 = 251.94$ kJ/kg
>
> $T_2 = 300 + 251.94/1.005 = 550.69$ K
>
> **3. Equivalent polytropic exponent**
>
> $\dfrac{n-1}{n} = \dfrac{\ln(T_2/T_1)}{\ln r} = \dfrac{\ln 1.8356}{\ln 6} = 0.3393$, so $n = \dfrac{1}{1 - 0.3393} = 1.513$
>
> **4. Polytropic efficiency**
>
> $\eta_p = \dfrac{(k-1)/k}{(n-1)/n} = \dfrac{0.2857}{0.3393} = 0.843$
>
> > [!success] Answer
> > $T_2 = $ **550.7 K** (277.5 °C), $w = $ **251.9 kJ/kg**, $n = $ **1.513**, $\eta_p = $ **0.843**. The polytropic efficiency exceeds the adiabatic efficiency because the extra heat of friction in each increment is itself recompressed in later increments.

---

## 3. The reciprocating compressor

![[5.6-02-indicator-diagram.png|620]]
*Indicator diagram of a single-stage compressor with clearance: 1-2 compression, 2-3 delivery, 3-4 re-expansion of the clearance gas, 4-1 suction. Drawn for $c = 0.08$, $n = 1.3$, $r = 5$ after Capote & Mandawe, p. II-2.*

The cycle of the machine consists of four strokes *(Capote & Mandawe, p. II-2)*:

1. **Compression 1-2** along $pV^n = C$ with both valves shut.
2. **Delivery 2-3** at the constant discharge pressure $p_2$.
3. **Re-expansion 3-4** of the gas left in the clearance volume, along the same kind of curve.
4. **Suction 4-1** at the constant intake pressure $p_1$.

The suction valve cannot open until the clearance gas has expanded down to $p_1$ at point 4. The intake is therefore the width of the diagram from 4 to 1, not the full piston displacement.

### 3.1 Piston displacement and piston speed

> [!info] Piston displacement
> **Piston displacement** $V_D$ is the volume swept by the piston from one dead centre to the other. For a single-acting cylinder
>
> $V_D = \dfrac{\pi}{4}D^2 L N$
>
> with $D$ the bore, $L$ the stroke and $N$ the speed (rev/s for m³/s). Multiply by the number of cylinders, and by 2 for double action (rod neglected). For double action with the rod considered, the return side has area $\frac{\pi}{4}(D^2 - d^2)$ *(Capote & Mandawe, pp. II-2, II-3, II-5)*.

> [!tip] Quick fact
> **Mean piston speed** $v_p = 2LN$. For the 355 mm by 381 mm cylinder at 300 rpm of the ALCO problems, $v_p = 2(0.381)(300) = 228.6$ m/min. A given displacement and piston speed fix the bore through $LN = v_p/2$ *(Capote & Mandawe, p. II-4)*.

### 3.2 Clearance and volumetric efficiency

> [!info] Clearance and volumetric efficiency
> **Clearance** $c = V_c/V_D$, the clearance volume over the displacement. The **clearance volumetric efficiency** is the intake volume per stroke over the displacement:
>
> $\eta_v = \dfrac{V_1 - V_4}{V_D} = 1 + c - c\left(\dfrac{p_2}{p_1}\right)^{1/n}$
>
> The expansion exponent is taken equal to the compression exponent in board problems.
>
> *(Capote & Mandawe, p. II-3)*

*Derivation.* The gas trapped at $V_c$ and $p_2$ expands to $V_4 = V_c(p_2/p_1)^{1/n}$ at $p_1$. The cylinder holds $V_D + V_c$ at the end of suction, so the intake is $V_1 - V_4 = V_D + V_c - V_c(p_2/p_1)^{1/n}$. Dividing by $V_D$ gives the formula.

![[5.6-03-volumetric-efficiency.png|520]]
*Clearance volumetric efficiency against pressure ratio for three clearances, $n = 1.3$. Computed from the formula above.*

> [!tip] Quick fact
> - $\eta_v$ **falls as $r$ rises and as $c$ grows**: for $c = 0.05$ and $n = 1.3$, $\eta_v = 0.934$ at $r = 3$, 0.852 at $r = 6$ and 0.802 at $r = 8$.
> - $\eta_v = 0$ when the clearance gas re-expands to fill the whole stroke: $r = \left(\frac{1+c}{c}\right)^n$, which is 52.3 for $c = 0.05$, $n = 1.3$ and 22.6 for $c = 0.10$. That is the theoretical ceiling for a single stage and the reason multistage machines exist.
> - **Actual** volumetric efficiency is lower than the clearance value: valve pressure drop, heating of the entering gas by hot walls, and leakage past rings and valves *(Capote & Mandawe, p. II-3)*. Board problems that give a suction pressure drop use $p_1$ reduced and $p_2$ increased by the valve losses in the formula.

### 3.3 Capacity and free air delivered

> [!info] Capacity and free air delivered (FAD)
> **Capacity** is the actual volume of gas delivered, measured at the **intake pressure and temperature**: $\dot V_1' = \eta_v V_D = \dot m R T_1/p_1$ *(Capote & Mandawe, p. II-3)*. **Free air delivered** restates that mass at the conditions of the surrounding atmosphere (or at standard air, a stated reference): $p_F\dot V_F/T_F = p_1\dot V_1'/T_1$ with absolute temperatures.

FAD is the figure on the nameplate of a compressor: it tells the user how much atmospheric air the machine really processes, whatever the weather at the intake of the cylinder. Standard air is taken as 101.325 kPa and 21.1 °C in Capote and Mandawe's Problem 31 and as 101.325 kPa and 15 °C in other references; read the statement.

> [!example] Worked Example 3. Free air capacity (Capote and Mandawe Problem 11, a past ME Board problem)
> A single-acting compressor at 150 rpm takes in air at 97.9 kPa and 27 °C and discharges at 379 kPa. Bore 355 mm, stroke 381 mm, clearance 5 percent, $pV^{1.3} = C$ for compression and re-expansion. The surrounding air is at 100 kPa and 20 °C. Find the free air capacity. *(Capote & Mandawe, pp. II-15, II-16)*
>
> **1. Displacement**
>
> $V_D = \dfrac{\pi}{4}(0.355)^2(0.381)(150/60) = 0.09428\ \text{m}^3/\text{s}$
>
> **2. Volumetric efficiency**
>
> $\eta_v = 1 + 0.05 - 0.05\,(379/97.9)^{1/1.3} = 0.9084$
>
> **3. Capacity at intake conditions**
>
> $\dot V_1' = 0.9084\,(0.09428) = 0.08564\ \text{m}^3/\text{s}$
>
> **4. Free air**
>
> $\dfrac{100\,\dot V_F}{293.15} = \dfrac{97.9\,(0.08564)}{300.15} \Rightarrow \dot V_F = 0.0819\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $\dot V_F = $ **0.0819 m³/s** (choice a).

### 3.4 Power, mean effective pressure and the one-stage limit

The indicated (ideal fluid) power is the polytropic expression of Section 2.1 with $\dot V_1'$ as the intake volume. **Mean effective pressure** $p_m$ is the constant pressure that, acting on the displacement, gives the same power: $W = p_m \dot V_D$ *(Capote & Mandawe, p. II-4)*, so that $p_m = W/\dot V_D$ with $W$ in kW and $\dot V_D$ in m³/s giving kPa. The brake power is the indicated power divided by $e_m$; the motor input is the brake power divided by the drive and motor efficiencies.

> [!note] What bounds a single stage
> - **Discharge temperature.** With $r = 8$ and $n = 1.3$ air leaves at 485 K (212 °C) from a 300 K intake; at $n = 1.4$ it is 543 K. Cylinder lubricating oil limits the discharge temperature to roughly 150 to 200 °C in practice (typical industrial practice, unconfirmed here), so $r$ above about 4 to 6 needs cooling or staging.
> - **Volumetric efficiency**, Section 3.2.
> - **Valve and ring loads.** The piston load is $p_2 A$; a high ratio on a large piston is a mechanical limit before it is a thermodynamic one.

> [!example] Worked Example 4. Where in the stroke the discharge valve opens (Capote and Mandawe Problem 7)
> The stroke of a compressor piston is 250 mm and the clearance volume is 6 percent of the stroke volume. The pressure at the start of compression is 0.98 bar and the delivery pressure is 3.8 bar, with $pV^{1.25} = C$. Find the distance the piston moves from the start of its compression stroke before the discharge valve opens, as a percentage of the stroke. *(Capote & Mandawe, pp. II-12, II-13)*
>
> **Basis:** work in lengths, since the area is constant. The cylinder length at the start of compression is $L_1 = L + cL = 250 + 15 = 265$ mm.
>
> **1. Length at the moment of discharge**
>
> $L_2 = L_1\,(p_1/p_2)^{1/n} = 265\,(0.98/3.8)^{1/1.25} = 89.62$ mm
>
> **2. Distance moved**
>
> $s = L_1 - L_2 = 265 - 89.62 = 175.38$ mm
>
> $s/L = 175.38/250 = 70.15\ \%$
>
> > [!success] Answer
> > **70.15 percent** of the stroke (choice a). Problems 15, 16 and 21 of the same set run the same relation backwards for $c$, for $n$ and for the pressure at a given piston position *(pp. II-18 to II-22)*.

> [!example] Worked Example 5. Overall efficiency, shaft power and displacement per stroke (Capote and Mandawe Problem 40)
> A reciprocating compressor compresses 47 L/s of dry air from 1 atm and 32 °C to 6 atm. The clearance is 0.05, the overall efficiency is 65.6 percent, and the machine is double-acting at 200 strokes per minute. Find the actual power and the displacement per stroke. *(Capote & Mandawe, p. II-34)*
>
> **Basis:** the 47 L/s is the intake capacity; "overall efficiency" is isentropic work over shaft power, which is how the book solves it.[^ex40]
>
> **1. Isentropic power**
>
> $W_s = \dfrac{1.4}{0.4}(101.325)(0.047)\left[6^{0.2857} - 1\right] = 11.14\ \text{kW}$
>
> **2. Shaft power**
>
> $W_{\text{shaft}} = 11.14/0.656 = 16.98\ \text{kW}$
>
> **3. Volumetric efficiency and displacement**
>
> $\eta_v = 1 + 0.05 - 0.05\,(6)^{1/1.4} = 0.870$
>
> $\dot V_D = 0.047/0.870 = 0.0540\ \text{m}^3/\text{s}$
>
> **4. Per displacement stroke** (two per revolution, 200 rev/min)
>
> $\dfrac{0.0540\,(60)}{200\,(2)} = 0.0081\ \text{m}^3 = 8.1\ \text{L}$
>
> > [!success] Answer
> > **17 kW** and **8.1 L** (choice a).

> [!example] Worked Example 6. Bore and stroke of a double-acting cylinder (Capote and Mandawe Problem 36)
> A single-cylinder double-acting reciprocating compressor handles 3000 cm³ of air at 99 kPa per revolution and delivers at 594 kPa with $pV^{1.32} = C$. The clearance is 6 percent and the stroke equals the bore. The crank-end and head-end displacements are taken equal, with no valve pressure drop. Find the cylinder dimensions. *(Capote & Mandawe, p. II-31)*
>
> **1. Volumetric efficiency**
>
> $\eta_v = 1 + 0.06 - 0.06\,(594/99)^{1/1.32} = 0.8268$
>
> **2. Displacement per revolution**
>
> $V_D = 3000/0.8268 = 3628.3\ \text{cm}^3$
>
> **3. Bore, with $L = D$ and two working strokes per revolution**
>
> $2\,\dfrac{\pi}{4}D^2(D) = 3628.3\ \text{cm}^3 \Rightarrow D^3 = 2309.8\ \text{cm}^3 \Rightarrow D = 13.22\ \text{cm}$
>
> > [!success] Answer
> > **132 mm bore and 132 mm stroke** (choice a); the exact result is 132.19 mm.

---

## 4. Multistage compression and intercooling

Compression in one cylinder to a high ratio gives a hot discharge, a low $\eta_v$ and a large work. **Staging** splits the ratio among cylinders and cools the gas between them in an **intercooler**, a heat exchanger that returns the gas at nearly constant pressure to close to the first-stage intake temperature *(Capote & Mandawe, pp. II-5 to II-7)*.

![[5.6-04-two-stage-pv.png|600]]
*Two-stage compression with perfect intercooling against a single stage to the same discharge pressure ($r = 9$, $n = 1.3$, clearance omitted). The shaded area is the work saved: after the intercooler, stage 2 starts from the smaller volume $V_b = p_1V_1/p_x$. Computed.*

### 4.1 Why intercooling saves work

After stage 1 the gas is hot and its specific volume is large. The intercooler cools it at constant pressure $p_x$ to $T_1$, so stage 2 compresses a smaller volume through the same pressure rise. The area between the single-stage curve and the staged path in the $p$-$V$ plane is the work saved. As the number of stages grows with perfect intercooling the path approaches the isothermal line, which is the lower bound of the work *(Cengel & Boles, Ch. 7)*.

> [!tip] Quick fact
> - Intercooling **saves compressor work**, lowers the discharge temperature of each stage, raises $\eta_v$ (each cylinder works at a smaller $r$) and lets the machine be built from smaller cylinders.
> - In a **Brayton cycle** intercooling lowers the compressor work and so lowers the back-work ratio and raises the net work; without a regenerator the cycle thermal efficiency still falls, because more heat must be added to reach the turbine inlet temperature ([[Gas Power Cycles]]).
> - The **aftercooler** that follows the last stage removes the moisture of the compressed air as condensate ([[Air Compressors]]).

### 4.2 Optimum intermediate pressure

For two stages with perfect intercooling (stage 2 draws in the cooled gas at $T_1$, so $p_xV_b = p_1V_1$) and the same exponent $n$ in both stages, the total power is

$$ W = \frac{n\,p_1\dot V_1}{n-1}\left[\left(\frac{p_x}{p_1}\right)^{a} + \left(\frac{p_2}{p_x}\right)^{a} - 2\right], \qquad a = \frac{n-1}{n} $$

Setting $dW/dp_x = 0$ gives $p_x^{2a} = p_1^{a}p_2^{a}$, hence

$$ p_x = \sqrt{p_1p_2}, \qquad \frac{p_x}{p_1} = \frac{p_2}{p_x} $$

The **stage pressure ratios are equal**, each stage does the same work, and the total is

$$ W_{\min} = \frac{2\,n\,p_1\dot V_1}{n-1}\left[\left(\frac{p_x}{p_1}\right)^{\frac{n-1}{n}} - 1\right] \quad \text{(Capote \& Mandawe, p. II-5, II-6)} $$

For $s$ stages with perfect intercooling the result generalizes to equal ratios $r_s = (p_f/p_1)^{1/s}$ and

$$ W_{\min} = \frac{s\,n\,p_1\dot V_1}{n-1}\left[r_s^{\frac{n-1}{n}} - 1\right] $$

The interstage pressures are $p_1r_s,\ p_1r_s^2,\ \dots$; for three stages $p_x = \sqrt[3]{p_1^2p_f}$ and $p_y = \sqrt[3]{p_1p_f^2}$ *(Capote & Mandawe, pp. II-6, II-7)*.

> [!tip] Quick fact
> - **Minimum work = equal pressure ratio per stage = equal work per stage**, provided the intercooling is perfect and the exponent is the same in every stage.
> - Given $p_x$ and either end pressure, the other end follows from $p_x^2 = p_1p_2$: ALCO problems that give the intercooler pressure ask for the discharge pressure ($p_2 = p_x^2/p_1$).
> - All pressures in $\sqrt{p_1p_2}$ are **absolute**; convert gauge before taking the root and convert back after.

**Imperfect intercooling.** If the gas enters stage 2 at $T_b = \phi T_1$ with $\phi > 1$, the work is $\propto\,[(p_x/p_1)^a - 1] + \phi[(p_2/p_x)^a - 1]$ and the optimum moves to $p_x = \sqrt{p_1p_2}\,\phi^{1/(2a)}$. The minimum is flat: for $\phi = 1.05$, $r = 9$, $n = 1.3$ the optimum rises from 3.00 to 3.33 times $p_1$ yet the work at $p_x = 3$ exceeds the true minimum by only 0.13 percent. In practice the geometric mean is used with a small allowance for the pressure drop of the intercooler.

### 4.3 Intercooler heat and cooling water

With intake mass flow $\dot m$, the gas leaves stage 1 at $T_x = T_1(p_x/p_1)^{(n-1)/n}$ and is returned to $T_1$, so the heat to be removed is

$$ Q = \dot m\,c_p\,(T_x - T_1), \qquad \text{per intercooler} $$

with $c_p = 1.0$ kJ/kg·K in Capote and Mandawe *(p. II-6)*; the more exact 1.005 kJ/kg·K changes the result by half a percent. The cooling water takes $Q = \dot m_w c_{pw}\Delta T_w$ with $c_{pw} = 4.187$ kJ/kg·K. A three-stage machine has two intercoolers: $Q = 2\dot m c_p(T_x - T_1)$ when the ratios are equal *(p. II-7)*.

### 4.4 Choosing the number of stages

The ratio per stage is limited by the permissible discharge temperature and by the volumetric efficiency of the cylinder. The designer picks the smallest $s$ for which $r_s = (p_f/p_1)^{1/s}$ stays below that limit, then rounds up, since the ratios are equal at the optimum. For example, 1 to 10 bar with a limiting $r_s$ of 4.5 needs $s = \lceil \ln 10 / \ln 4.5 \rceil = 2$ stages ($r_s = 3.16$), while 1 to 30 bar needs $s = 3$ ($r_s = 3.11$). Capote and Mandawe's problem 39 reaches the same conclusion for a centrifugal machine from the head each stage can develop: the stage count is the total head over the head per stage, rounded up *(p. II-33)*.

> [!example] Worked Example 7. Minimum-work two-stage compressor, first-stage power (Capote and Mandawe Problem 25)
> A single-acting two-stage compressor delivers air at 16 bar. The inlet flow is 17 m³/min at 33 °C and 1 bar. The compressor is designed for minimum work with complete intercooling. Find the power to drive the first stage, with $pV^{1.3} = C$. *(Capote & Mandawe, pp. II-24, II-25)*
>
> **1. Mass flow**
>
> $\dot m = \dfrac{p_1\dot V_1}{RT_1} = \dfrac{101.325\,(17/60)}{0.287\,(306)} = 0.3269\ \text{kg/s}$
>
> **2. Intermediate pressure and temperature**
>
> $p_x = \sqrt{1 \times 16} = 4\ \text{bar}$
>
> $T_x = 306\,(4)^{0.3/1.3} = 421.36\ \text{K} = 148.2\ ^\circ\text{C}$
>
> **3. First-stage power**
>
> $W_1 = \dfrac{n}{n-1}\dot m R(T_x - T_1) = \dfrac{1.3}{0.3}(0.3269)(0.287)(421.36 - 306) = 46.90\ \text{kW}$
>
> > [!success] Answer
> > **46.9 kW** (choice a; the book prints 46.93 kW from a rounded $T_x$). The second stage takes the same power, so the total is 93.8 kW.

> [!example] Worked Example 8. Power from the measured discharge temperature (Capote and Mandawe Problem 33)
> Air at 100 kPa and 21 °C is delivered to a receiver at 689 kPa and 150 °C by a water-jacketed reciprocating compressor of rated free-air capacity 360 m³/h. Find the power. *(Capote & Mandawe, pp. II-28, II-29)*
>
> **Basis:** the rating is taken as the intake volume at 100 kPa and 21 °C, so the polytropic formula applies directly; the exponent comes from the measured temperatures.
>
> **1. Exponent from the temperature ratio**
>
> $\dfrac{T_2}{T_1} = \dfrac{423.15}{294.15} = (6.89)^{(n-1)/n} \Rightarrow \dfrac{n-1}{n} = \dfrac{\ln 1.4385}{\ln 6.89} = 0.1884 \Rightarrow n = 1.232$
>
> **2. Power**
>
> $\dot V_1 = 360/3600 = 0.10\ \text{m}^3/\text{s}$
>
> $W = \dfrac{1.232\,(100)(0.10)}{0.232}\left[6.89^{0.1884} - 1\right] = 23.24\ \text{kW}$
>
> > [!success] Answer
> > **23.24 kW** (choice a). Problem 6 of the same set is the identical calculation for 0.15 m³/s and gives 34.94 kW *(pp. II-11, II-12)*.

> [!example] Worked Example 9. Three stages, imperfect intercooling and the single-stage alternative (built on Section 4)
> A compressor draws 0.20 m³/s of air at 100 kPa and 300 K and delivers at 1000 kPa with $n = 1.3$. Compare one stage, two stages and three stages with perfect intercooling, find the interstage pressures and intercooler heat of the three-stage machine, and the effect of intercooling only down to 315 K. Use $c_p = 1.005$ kJ/kg·K, $R = 0.287$ kJ/kg·K. *(This pack's own relations.)*
>
> **1. Mass flow**
>
> $\dot m = \dfrac{100\,(0.20)}{0.287\,(300)} = 0.2323\ \text{kg/s}$
>
> **2. Single stage**
>
> $W_1 = \dfrac{1.3}{0.3}(0.2323)(0.287)(300)\left[10^{0.2308} - 1\right] = 60.78\ \text{kW}$
>
> $T_2 = 300\,(10)^{0.2308} = 510.4\ \text{K}$ (237 °C)
>
> **3. Two stages**
>
> $p_x = \sqrt{100 \times 1000} = 316.2$ kPa; $\quad W_2 = 2\,\dfrac{1.3}{0.3}(0.2323)(0.287)(300)\left[(3.162)^{0.2308} - 1\right] = 52.75\ \text{kW}$
>
> **4. Three stages**
>
> $r_s = 10^{1/3} = 2.1544$, $\quad p_x = 215.4\ \text{kPa}$, $\quad p_y = 464.2\ \text{kPa}$
>
> $W_3 = 3\,\dfrac{1.3}{0.3}(0.2323)(0.287)(300)\left[(2.1544)^{0.2308} - 1\right] = 50.38\ \text{kW}$
>
> **5. Intercooler heat, three stages**
>
> $T_x = 300\,(2.1544)^{0.2308} = 358.1\ \text{K}$
>
> $Q = 2\,(0.2323)(1.005)(358.1 - 300) = 27.14\ \text{kW}$
>
> **6. Imperfect intercooling** (stages 2 and 3 enter at 315 K)
>
> $W = \dfrac{n}{n-1}\dot m R\left[T_1 + 2(315)\right]\left[r_s^{0.2308} - 1\right] = 52.06\ \text{kW}$
>
> > [!success] Answer
> > One, two and three stages: **60.78, 52.75 and 50.38 kW**; the discharge temperature falls from 510 K to 358 K per stage. Interstage pressures **215.4 and 464.2 kPa**, intercooler heat **27.1 kW**. Intercooling to 315 K instead of 300 K costs **1.68 kW** (3.3 percent) in the three-stage machine. The returns diminish: the second stage saves 8.0 kW, the third only 2.4 kW.

---

## 5. Centrifugal compressors

### 5.1 Construction and flow path

![[5.6-06-centrifugal-stage.png|480]]
*Centrifugal compressor stage, front view: the eye, a backward-curved impeller, a vaned diffuser and the volute casing. Schematic.*

A centrifugal stage has four parts in series *(Cengel & Cimbala, Ch. 14; Dixon & Hall, Ch. 7)*:

- **Inlet and inducer.** The gas enters axially at the eye. Inlet guide vanes, when fitted, give it a pre-whirl and make the flow adjustable.
- **Impeller.** The rotating blades throw the gas outward; the gas leaves with a large tangential velocity, a radial velocity and a higher pressure.
- **Diffuser.** A vaneless space or a ring of vanes decelerates the flow and converts the kinetic energy of the impeller exit into static pressure.
- **Volute (scroll) casing.** A spiral passage collects the flow and leads it to the discharge flange, with further diffusion.

> [!tip] Quick fact
> - A centrifugal compressor raises pressure by **centrifugal force on the gas** (the radius increase from $r_1$ to $r_2$ gives $U_2^2 - U_1^2$ in the work) and by **diffusion of kinetic energy**.
> - Roughly **half of the static-pressure rise** takes place in the impeller and half in the diffuser and volute for a typical stage (reaction about 0.5 to 0.6, textbook typical).
> - **Backward-curved** blades give a stable, wide operating range and high efficiency and are standard in process compressors; **radial** blades withstand high tip speed; **forward-curved** blades are for low-pressure fans ([[Fans and Blowers]]).

### 5.2 Euler work and velocity triangles

The torque on the gas equals the change of angular momentum, so the work per unit mass is *(Euler's turbomachinery equation; Cengel & Cimbala, Ch. 14)*

$$ w = U_2C_{\theta 2} - U_1C_{\theta 1} $$

With axial entry and no pre-whirl ($C_{\theta 1} = 0$), $w = U_2C_{\theta 2}$. The tip speed $U_2 = \omega r_2$ and the **exit velocity triangle** fix $C_{\theta 2}$:

$$ C_{\theta 2} = U_2 - C_{r2}\tan\beta_2' $$

where $C_{r2}$ is the radial component of the absolute velocity at the exit and $\beta_2'$ the angle of the relative velocity from the radial direction (positive for a backward-curved blade). For radial blades $\beta_2' = 0$ and $C_{\theta 2} = U_2$.

> [!info] Velocity triangle terms
> $\vec C = \vec U + \vec W$: the absolute velocity $C$ is the vector sum of the blade speed $U$ and the velocity $W$ relative to the blade. Subscript $\theta$ is the tangential component, $r$ the radial. $\alpha$ is the angle of $C$ and $\beta$ the angle of $W$, both here measured from the radial (centrifugal) or axial (axial) direction.

For air, an adiabatic stage with a stagnation enthalpy rise $w = c_p(T_{03} - T_{01})$ and isentropic efficiency $\eta_s$ gives the stage total-pressure ratio

$$ \frac{p_{03}}{p_{01}} = \left[1 + \frac{\eta_s\,w}{c_p\,T_{01}}\right]^{\frac{k}{k-1}} $$

so the pressure ratio rises with the **square of the tip speed**, since $w \propto U_2^2$: doubling the tip speed raises the work four times.

### 5.3 Slip

> [!info] Slip and slip factor
> In a real impeller the flow does not follow the blade exactly at the exit. A relative eddy in each passage, opposite to the rotation, deflects the exit stream backward, so the actual tangential component $C_{\theta 2}$ is less than the value $C_{\theta 2}'$ that the blade angle alone would give. The **slip factor** is
>
> $\sigma = \dfrac{C_{\theta 2}}{C_{\theta 2}'}$
>
> so the work is $w = U_2\,(\sigma C_{\theta 2}')$, with $C_{\theta 2}' = U_2 - C_{r2}\tan\beta_2'$ (for the $\sigma$ applied to the full tangential component, as in the Wiesner form used below, $C_{\theta 2} = \sigma U_2 - C_{r2}\tan\beta_2'$).
>
> *(Dixon & Hall, Ch. 7)*

The slip factor depends on the number of blades $Z$ and on the blade angle. The Wiesner correlation, widely used for centrifugal compressors, is $\sigma = 1 - \sqrt{\cos\beta_2'}/Z^{0.7}$. **More blades reduce slip**, and slip is largest at low flow. The older Stodola form $\sigma = 1 - \pi\cos\beta_2'/Z$ gives 0.864 for 20 blades at $\beta_2' = 30^\circ$ against 0.886 by Wiesner; textbook values run about 0.85 to 0.95 *(standard textbook values, not checked in the cloud)*.

![[5.6-07-impeller-exit-triangle-slip.png|600]]
*Impeller exit triangle for backward-curved blades with and without slip (data of Worked Example 10). Computed.*

> [!note] Slip is a kinematic loss, not an energy loss
> Slip reduces the work the impeller can put into the gas ($\sigma U_2 C_{\theta 2}'$ rather than $U_2C_{\theta 2}'$) and therefore the pressure ratio at a given speed, but the energy supplied is still all delivered to the gas; the stage efficiency accounts for friction and diffusion losses separately.

### 5.4 Limits on a stage

- **Tip speed**, set by the stress in the impeller. Typical steel impellers run to about 400 to 450 m/s and titanium ones somewhat higher (textbook typical, unconfirmed here), which bounds the stage ratio.
- **Mach number.** At $U_2$ near the inlet sonic speed the relative flow in the inducer reaches sonic velocity and shocks begin; the machine then **chokes**, Section 7.
- **Diffuser stall** at low flow and **choking** at high flow limit the operating range, Section 7.

The ratio per stage is about 1.5 to 3 with a single impeller; higher ratios are obtained by putting stages in series on one shaft or in several casings with intercoolers, exactly as for reciprocating machines (Section 4).

> [!example] Worked Example 10. Impeller work, slip and stage pressure ratio (built on Section 5)
> An impeller with 20 backward-curved blades ($\beta_2' = 30^\circ$ from the radial) turns at a tip speed $U_2 = 420$ m/s. The radial component of the exit velocity is $C_{r2} = 100$ m/s, the entry is axial, and the inlet total conditions are 101.325 kPa and 300 K. Take the Wiesner slip factor, $c_p = 1.005$ kJ/kg·K, $k = 1.4$, stage efficiency $\eta_s = 0.82$. Find the slip factor, the work, the exit temperature and pressure ratio, the exit flow angle and the tip Mach number. *(This pack's own relations; Dixon & Hall, Ch. 7.)*
>
> **1. Slip factor**
>
> $\sigma = 1 - \dfrac{\sqrt{\cos 30^\circ}}{20^{0.7}} = 1 - \dfrac{0.9306}{8.141} = 0.886$
>
> **2. Tangential velocity, with and without slip**
>
> $C_{\theta 2}' = 420 - 100\tan 30^\circ = 362.3\ \text{m/s}$
>
> $C_{\theta 2} = 0.886(420) - 100\tan 30^\circ = 314.3\ \text{m/s}$
>
> **3. Work**
>
> $w = U_2C_{\theta 2} = 420\,(314.3)/1000 = 131.99\ \text{kJ/kg}$ (against 152.15 kJ/kg without slip)
>
> **4. Exit temperature and pressure ratio**
>
> $T_{03} = 300 + 131.99/1.005 = 431.3\ \text{K}$
>
> $\dfrac{p_{03}}{p_{01}} = \left[1 + \dfrac{0.82\,(131.99)}{1.005\,(300)}\right]^{3.5} = 2.93$
>
> **5. Absolute exit angle (from radial) and tip Mach number**
>
> $\alpha_2 = \tan^{-1}(314.3/100) = 72.3^\circ$
>
> $M_{U} = \dfrac{420}{\sqrt{1.4(287)(300)}} = 1.21$
>
> > [!success] Answer
> > $\sigma = $ **0.886**, $w = $ **132.0 kJ/kg**, $T_{03} = $ **431 K**, $p_{03}/p_{01} = $ **2.93**, $\alpha_2 = $ **72.3°**, $M_U = $ **1.21**. Slip costs 13 percent of the work (20.2 kJ/kg) and about 0.4 in pressure ratio (3.36 without slip). The high absolute flow angle shows why a diffuser is needed: the exit kinetic energy ($C_2^2/2 \approx 54$ kJ/kg) is 41 percent of the work.

> [!example] Worked Example 11. Inlet and outlet velocities of a turbo-compressor (Capote and Mandawe Problem 46)
> A turbo-compressor in a gas turbine plant compresses 10 kg/s of air from 102 kPa and 297 K to 622 kPa and 527 K. The inlet pipe is 50 cm in inside diameter and the discharge pipe 20 cm. Find the inlet and discharge velocities. *(Capote & Mandawe, pp. II-37, II-38)*
>
> **1. Volume flows**
>
> $\dot V_1 = \dfrac{\dot m R T_1}{p_1} = \dfrac{10\,(0.287)(297)}{102} = 8.357\ \text{m}^3/\text{s}$
>
> $\dot V_2 = \dfrac{10\,(0.287)(527)}{622} = 2.432\ \text{m}^3/\text{s}$
>
> **2. Velocities**
>
> $C_1 = \dfrac{8.357}{\frac{\pi}{4}(0.5)^2} = 42.56\ \text{m/s}$
>
> $C_2 = \dfrac{2.432}{\frac{\pi}{4}(0.2)^2} = 77.40\ \text{m/s}$
>
> > [!success] Answer
> > **42.56 m/s** inlet and **77.40 m/s** discharge (choice a). The kinetic-energy rise is $(77.40^2 - 42.56^2)/2 = 2.09$ kJ/kg against an enthalpy rise of 231 kJ/kg, which is why the steady-flow energy balance of a compressor neglects the velocity terms unless the problem asks for them.

---

## 6. Axial compressors

### 6.1 Stage and flow path

![[5.6-08-axial-stage-cascade.png|560]]
*An axial stage as an unrolled blade cascade: a rotor row that moves at $U$, followed by a stator row. Both rows are diffusers. Schematic after Dixon & Hall, Ch. 8.*

In an **axial** compressor the flow stays at nearly constant radius and passes through alternating rows of **rotor** blades (moving) and **stator** blades (fixed). The rotor adds angular momentum and turns the relative flow; the stator removes the swirl, turns the flow back to the axial direction and diffuses it so that the next stage sees an inlet of the same form. The annulus narrows along the machine to keep the axial velocity $C_a$ nearly constant as the density rises *(Dixon & Hall, Ch. 8; Cengel & Cimbala, Ch. 14)*.

Each blade row is a **diffuser**: the passage widens in the flow direction, so the relative velocity falls and the static pressure rises. The pressure rise per row is limited by how much the boundary layer on the blade can take before it separates (stall). That limit is what makes the stage ratio low and the number of stages large.

> [!tip] Quick fact
> - An axial stage gives a pressure ratio of only about **1.1 to 1.4**, against 1.5 to 3 for a centrifugal stage, so a machine of ratio 8 or more needs 8 to 15 stages. In return it passes much more air for a given frontal area at higher efficiency, so it is the compressor of the jet engine and of the large gas turbine.
> - The **stage temperature rise** is limited to about 20 to 40 K (textbook typical).
> - The compressor of a gas turbine absorbs **half to two-thirds** of the turbine's gross work, so every point of compressor efficiency is felt directly in the cycle efficiency ([[Gas Turbine Power Plants]]).

### 6.2 Work, reaction and stage pressure ratio

With constant axial velocity $C_a$ and the same radius at inlet and outlet ($U_1 = U_2 = U$), the Euler equation gives the stage work

$$ w = U\,(C_{\theta 2} - C_{\theta 1}) = U\,C_a\,(\tan\beta_1 - \tan\beta_2) $$

where $\beta_1$ and $\beta_2$ are the relative flow angles at rotor inlet and exit, measured from the axial direction. The actual stage temperature rise is

$$ \Delta T_0 = \frac{\lambda\,U\,C_a(\tan\beta_1 - \tan\beta_2)}{c_p} $$

with $\lambda \approx 0.85$ to 0.95, the **work-done factor**, allowing for the boundary-layer growth on the annulus walls that reduces the work of the later stages.

> [!info] Degree of reaction
> The **degree of reaction** $R$ is the fraction of the stage static-pressure (enthalpy) rise that occurs in the rotor:
>
> $R = \dfrac{h_2 - h_1}{h_3 - h_1} = \dfrac{C_a}{2U}(\tan\beta_1 + \tan\beta_2)$
>
> for constant $C_a$. At $R = 0.5$ the rotor and stator share the rise equally and the velocity triangles are symmetrical ($\beta_1 = \alpha_2$, $\beta_2 = \alpha_1$). This is the common design choice for it keeps the diffusion in both rows low.
>
> *(Dixon & Hall, Ch. 8)*

![[5.6-09-axial-velocity-triangles.png|560]]
*Rotor velocity triangles of a 50 percent reaction stage with $U = 250$ m/s and $C_a = 150$ m/s: the inlet and exit triangles are mirror images. Data of Worked Example 12.*

The stage total-pressure ratio follows from the isentropic efficiency exactly as for the centrifugal stage:

$$ \frac{p_{03}}{p_{01}} = \left[1 + \frac{\eta_s\,\Delta T_0}{T_{01}}\right]^{\frac{k}{k-1}} $$

and the pressure ratio of a multistage axial machine is the product of the stage ratios. The compressor ratio grows quickly with the number of stages but the efficiency of the whole falls slightly below the stage efficiency, because the **reheat factor** (the heating of each stage by the losses of the previous one) works against the later stages, Section 2.3.

> [!note] Design reaction
> Board and reviewer material states that blades for minimum fluid friction and tip-clearance losses are designed for about 50 percent reaction; one reviewer figure of 53 percent also circulates and could not be traced to a primary source. The 50 percent symmetrical stage is the textbook standard.[^reaction]

> [!example] Worked Example 12. Axial compressor stage and number of stages (built on Section 6)
> An axial compressor stage has blade speed $U = 250$ m/s and constant axial velocity $C_a = 150$ m/s. The relative flow enters the rotor at $\beta_1 = 50^\circ$ and the stage has 50 percent reaction. The work-done factor is 0.86, the stage efficiency 0.88, $T_{01} = 300$ K, $c_p = 1.005$ kJ/kg·K, $k = 1.4$. Find $\beta_2$, the stage temperature rise and pressure ratio, and the number of stages for an overall ratio of 8. *(This pack's own relations; Dixon & Hall, Ch. 8.)*
>
> **1. Exit angle from the reaction**
>
> $R = \dfrac{C_a}{2U}(\tan\beta_1 + \tan\beta_2) = 0.5 \Rightarrow \tan\beta_2 = \dfrac{U}{C_a} - \tan\beta_1 = 1.6667 - 1.1918 = 0.4749$
>
> $\beta_2 = 25.4^\circ$
>
> **2. Stage temperature rise**
>
> $\Delta T_0 = \dfrac{0.86\,(250)(150)(1.1918 - 0.4749)}{1005} = 23.0\ \text{K}$
>
> (the Euler work without $\lambda$ is $w = 26.88$ kJ/kg)
>
> **3. Stage pressure ratio**
>
> $r_{\text{stage}} = \left[1 + \dfrac{0.88\,(23.0)}{300}\right]^{3.5} = 1.257$
>
> **4. Number of stages**
>
> $s = \dfrac{\ln 8}{\ln 1.257} = 9.1 \Rightarrow$ **10 stages**
>
> > [!success] Answer
> > $\beta_2 = $ **25.4°**, $\Delta T_0 = $ **23.0 K**, $r_{\text{stage}} = $ **1.257**, about **10 stages** for $r = 8$. The inlet and exit absolute angles are both 25.4°, as the symmetrical 50 percent stage requires. Relative speeds are $W_1 = 233$ m/s and $W_2 = 166$ m/s: the rotor diffuses the relative flow by a ratio of 0.71, which is right at the de Haller limit of about 0.72 below which the blade boundary layer is prone to separate.


---

## 7. Surge, stall, choke and performance maps

### 7.1 The compressor characteristic

A dynamic compressor does not deliver a pressure ratio independent of flow. At a fixed speed the **characteristic** is a curve of pressure ratio against flow: at high flow the curve falls steeply as the blade passages approach sonic velocity, and at low flow it flattens and may turn downward as the blades stall. The set of curves for several speeds, with lines of constant efficiency, is the **performance map** *(Dixon & Hall, Ch. 7 and 8; Cengel & Cimbala, Ch. 14)*.

![[5.6-10-compressor-map.png|600]]
*Schematic compressor map: speed lines, surge line on the left, choke (stonewall) limit on the right, and an island of peak efficiency. Illustrative shape only.*

### 7.2 Stall, surge and choke

> [!info] Rotating stall
> **Rotating stall** is a local separation of the flow on a few blade passages. The stalled cells travel round the annulus at a fraction of the rotor speed. The machine keeps delivering flow but at a reduced pressure ratio, with strong blade vibration. It is the first sign of operation near the left end of a speed line *(Dixon & Hall, Ch. 8)*.

> [!info] Surge
> **Surge** is a violent, system-wide, low-frequency oscillation of flow and pressure when the operating point crosses to the left of the peak of the characteristic. The flow reverses through the machine, the delivery line empties, the compressor recovers and the cycle repeats several times a second. Surge is governed by the compressor *together with* its downstream volume and pipe, not by the blades alone.
>
> *(Dixon & Hall, Ch. 7; Cengel & Cimbala, Ch. 14)*

> [!info] Choke (stonewall)
> **Choke** is the limit at high flow where the flow reaches sonic velocity at the throat of a blade row or at the inducer. The mass flow cannot increase further, so the speed line becomes **vertical** and the pressure ratio falls steeply to the right.
>
> *(Dixon & Hall, Ch. 7 and 8)*

> [!tip] Quick fact
> - The **surge line** on a map is the **limit of stable operation** at low flow; the machine must run to the right of it.
> - **Choke** (stonewall) is the **maximum flow** limit at each speed; it appears as the near-vertical end of a speed line.
> - **Stall** is local and non-oscillatory; **surge** is global and cyclic. Surge can break blades, bearings and seals.
> - Surge is the compressor analog of cavitation and runout in a pump: the machine's own limit of operation. Compare [[Pumps]].

![[5.6-11-system-curve-and-surge.png|560]]
*Why surge occurs: the compressor curve rises with falling flow until its peak at about 0.75, then drops. Left of the peak a small flow reduction lowers the delivered pressure below what the system requires, so the flow falls further. Throttling the system raises the system curve and moves the intersection toward the peak. Illustrative curves.*

The stability condition is graphical: the operating point is stable when the slope of the compressor curve, $d p/d Q$, is **smaller** than that of the system curve at the intersection. On the falling branch to the right of the peak the compressor curve slopes down while the system curve slopes up, which is always stable. Left of the peak the compressor curve slopes up, and when it climbs more steeply than the system curve the point is unstable.

### 7.3 Corrected flow and speed

A map is drawn for one inlet condition. To use it at another, the flow and speed are **corrected** to the reference condition (sea-level standard, 288.15 K and 101.325 kPa), because the dimensionless groups of the compressor are $\dot m\sqrt{RT_{01}}/(p_{01}D^2)$ and $ND/\sqrt{RT_{01}}$ for a given gas and size *(Dixon & Hall, Ch. 7)*:

$$ \dot m_{\text{corr}} = \frac{\dot m\sqrt{\theta}}{\delta}, \qquad N_{\text{corr}} = \frac{N}{\sqrt{\theta}}, \qquad \theta = \frac{T_{01}}{288.15\ \text{K}}, \quad \delta = \frac{p_{01}}{101.325\ \text{kPa}} $$

> [!tip] Quick fact
> - On a cold day ($\theta < 1$) the corrected speed rises for a given actual speed: the compressor behaves as if it were running faster and its choke flow and pressure ratio both rise.
> - The pump affinity laws ([[Pumps]]) and the fan laws ([[Fans and Blowers]]) apply to compressors only approximately, since compressibility changes the density along the machine. The corrected-parameter form is the one that holds.

### 7.4 Surge margin and anti-surge control

> [!info] Surge margin
> The **surge margin** is a measure of the distance between the operating point and the surge line. One common definition at constant speed is $SM = (\dot m_{op} - \dot m_{\text{surge}})/\dot m_{op}$; a pressure-ratio based definition is also used, so state which is meant.

Compressor control protects the machine from surge and matches capacity to demand:

- **Recycle or blow-off (anti-surge) valve.** A controller measures flow and pressure rise, compares them with a **surge control line** set to the right of the surge line (typically with a margin of about 10 percent, textbook practice) and opens a bypass from discharge to suction (recycle) or to atmosphere when the point approaches it.
- **Speed control.** The speed line is moved; efficient, since the map is traversed along lines of near-constant efficiency.
- **Inlet guide vanes.** Pre-whirl reduces the work at fixed speed and shift the characteristic left, so the stable range is wider.
- **Suction throttling.** Reduces $p_{01}$ and so $\delta$, which lowers the flow; it is inexpensive but costs efficiency.
- **Discharge throttling.** Raises the system curve toward the surge line; wasteful and used only on small machines.
- **Capacity control of a reciprocating machine.** Cylinder unloaders (holding the suction valve open), clearance pockets that add clearance and so reduce $\eta_v$ without changing the work per kilogram, speed variation, and start-stop or load-unload between two pressure limits ([[Air Compressors]]).

> [!example] Worked Example 13. Corrected flow and surge margin (built on Section 7)
> A centrifugal compressor draws 12.0 kg/s at 268.15 K (total) and 90 kPa (total) and runs at 9000 rpm. At this corrected speed its map shows a surge flow of 10.4 kg/s corrected flow. Find the corrected flow and speed and the surge margin. *(This pack's own relations; Dixon & Hall, Ch. 7.)*
>
> **1. Correction factors**
>
> $\theta = 268.15/288.15 = 0.9306$, $\quad \delta = 90/101.325 = 0.8882$
>
> **2. Corrected flow and speed**
>
> $\dot m_{\text{corr}} = \dfrac{12.0\sqrt{0.9306}}{0.8882} = 13.03\ \text{kg/s}$
>
> $N_{\text{corr}} = \dfrac{9000}{\sqrt{0.9306}} = 9330\ \text{rpm}$
>
> **3. Surge margin at the corrected speed**
>
> $SM = \dfrac{13.03 - 10.4}{13.03} = 20.2\ \%$
>
> > [!success] Answer
> > $\dot m_{\text{corr}} = $ **13.03 kg/s**, $N_{\text{corr}} = $ **9330 rpm**, surge margin **20.2 percent**: comfortably to the right of the surge line, with 2.6 kg/s of flow that could be removed before the machine reaches it.

---

## 8. Rotary compressors

Rotary compressors are positive-displacement machines with rotating elements instead of a piston. None has suction or discharge valves; the flow is nearly continuous and free of the pulsation of a reciprocating machine. They fall into two groups: those that **reduce the trapped volume** before the discharge port opens (internal compression) and those that do not *(Capote & Mandawe, p. II-1; Cengel & Cimbala, Ch. 14)*.

![[5.6-13-vane-and-roots.png|620]]
*Sliding-vane compressor (eccentric rotor, vanes slide in slots) and Roots lobe blower (two lobed rotors, no internal compression). Schematic.*

| Type | How it works | Internal compression | Typical use |
|---|---|---|---|
| **Screw** (oil-flooded) | Two meshing helical rotors (male and female) trap gas between lobes and casing and move it axially to a smaller volume. Oil injected into the cavity seals, lubricates and cools | Yes, set by the built-in volume ratio | Plant air, process gas, refrigeration; the dominant industrial rotary machine |
| **Screw** (oil-free) | The same, with the rotors timed by gears and no liquid in the working space | Yes | Oil-free air; usually two stages for ratios above about 3 to 4 (textbook typical) |
| **Sliding vane** | An eccentric rotor with radial vanes sliding in slots; the pockets between vanes shrink as the rotor turns | Yes | Small compressors, vacuum |
| **Liquid ring** | An eccentric impeller throws a ring of sealing liquid against the casing; the liquid piston compresses the gas | Yes, near isothermal | Vacuum and wet or corrosive gases |
| **Scroll** | An orbiting scroll within a fixed scroll moves crescent pockets toward the centre | Yes | Small air conditioning and oil-free air |
| **Roots (lobe) blower** | Two counter-rotating lobed rotors carry fixed volumes from inlet to outlet | **None** | Low-pressure air, vacuum boosting, blowers |

*(Capote & Mandawe, p. II-1 for the rotary ranges; the descriptions follow Cengel & Cimbala, Ch. 14.)*

> [!tip] Quick fact
> - The **Roots blower** is a positive-displacement machine **without internal compression**: the gas is compressed by back-flow from the discharge when the pocket opens to it, so its efficiency falls as the pressure ratio rises.
> - **Rotary without liquid seals**: up to 50 000 ft³/min, vacuum not below 15 in. Hg abs, moderate pressures of 5 to 20 psi; **rotary with liquid seals**: up to 5000 ft³/min, vacuum service to 28 in. Hg, positive pressure to 75 psig *(Capote & Mandawe, p. II-1)*.
> - Rotary machines deliver **large quantities of air at low pressure**; reciprocating machines reach the highest pressures.

### 8.1 Screw compressor with a built-in volume ratio

The gas is trapped at the suction volume and, as the lobes mesh, the volume falls to $V_1/V_i$ by the time the cavity opens to the discharge port; $V_i$ is the **built-in (internal) volume ratio**, fixed by the geometry of the rotors and the port. For adiabatic compression the **built-in pressure ratio** is $r_i = V_i^{\,k}$. The discharge port opens at that internal pressure whatever the system pressure is.

![[5.6-12-screw-built-in-volume-ratio.png|620]]
*Screw compressor $p$-$V$ diagram for three discharge pressures against a built-in ratio of $V_i = 3$: over-compression, matched, under-compression. Computed for $k = 1.4$.*

- **Matched** ($p_d = r_ip_1$): no loss; the work equals the isentropic work.
- **Over-compression** ($p_d < r_ip_1$): the gas is compressed past $p_d$ and then expands back; the extra work is wasted.
- **Under-compression** ($p_d > r_ip_1$): the gas in the cavity is at a lower pressure than the discharge when the port opens, and a back-flow from the discharge line raises it at constant volume, an irreversible process that also costs work, though less.

Because an oil-flooded screw machine removes heat as it compresses, its path in practice lies between isentropic and isothermal. The adiabatic calculation is the board model.

> [!example] Worked Example 14. Screw compressor with matched, over- and under-compression (built on Section 8)
> A screw compressor with built-in volume ratio $V_i = 4.5$ takes 0.50 kg/s of air at 100 kPa and 300 K, with $k = 1.4$, $R = 0.287$ kJ/kg·K. Find the built-in pressure ratio and compare the power at discharge pressures of 300 kPa and 900 kPa with the isentropic power for the same pressures. *(This pack's own relations; Cengel & Cimbala, Ch. 14.)*
>
> **1. Intake volume flow and built-in ratio**
>
> $\dot V_1 = \dfrac{0.50\,(0.287)(300)}{100} = 0.4305\ \text{m}^3/\text{s}$
>
> $r_i = 4.5^{1.4} = 8.21$, so the internal pressure at the port is $821.3$ kPa
>
> **2. Internal compression to 821.3 kPa**
>
> $W_{\text{int}} = \dfrac{1.4}{0.4}(100)(0.4305)\left[8.213^{0.2857} - 1\right] = 124.32\ \text{kW}$
>
> **3. Constant-volume change at discharge**, with the trapped volume $\dot V_1/4.5 = 0.09567$ m³/s
>
> $W = 124.32 + 0.09567\,(p_d - 821.3)$
>
> $p_d = 300$ kPa: $W = 124.32 + 0.09567(-521.3) = 74.45\ \text{kW}$ against $W_s = 55.56$ kW
>
> $p_d = 900$ kPa: $W = 124.32 + 0.09567(78.7) = 131.85\ \text{kW}$ against $W_s = 131.61$ kW
>
> > [!success] Answer
> > Built-in ratio **8.21** (821 kPa). At 300 kPa the machine over-compresses and takes **74.45 kW**, 34 percent above the isentropic 55.56 kW. At 900 kPa, close to the built-in ratio, it takes **131.85 kW**, within 0.2 percent of the isentropic power. A screw compressor is therefore selected for a built-in ratio near the working pressure ratio.

---

## 9. Self-checks

> [!question]- 1. Why does a gas-compressor cylinder need cooling when the gas is going to be heated by the compression anyway?
> > [!success]- Answer
> > The work is $\int v\,dp$ and a hotter gas has a larger specific volume at every pressure, so the work rises with temperature. The isothermal path is the minimum: for air at $r = 6$ the work is 154.3 kJ/kg isothermal against 201.5 kJ/kg isentropic. Cooling (jacket, intercooler) moves the path toward the isothermal and so lowers the work, the discharge temperature and the cylinder load.

> [!question]- 2. A single-stage compressor of 5 percent clearance and $n = 1.3$ is asked to deliver at a pressure ratio of 40. What happens to the capacity, and what does the result show about the design?
> > [!success]- Answer
> > $\eta_v = 1 + 0.05 - 0.05(40)^{1/1.3} = 1.05 - 0.05(17.1) = 0.20$ (about 20 percent of the displacement). The limit $r = ((1+c)/c)^n = 52.3$ is not far away. Most of the cylinder volume is spent re-expanding the clearance gas, so two or three stages with intercooling are used.

> [!question]- 3. In a two-stage machine with $p_1 = 100$ kPa and $p_2 = 900$ kPa the intercooler pressure is found to be 250 kPa. Is the machine at minimum work, and in which stage is the work larger?
> > [!success]- Answer
> > Minimum work needs $p_x = \sqrt{100 \times 900} = 300$ kPa. At 250 kPa the first-stage ratio is 2.5 and the second 3.6, so stage 2 takes more work. The work is not at minimum, but the minimum is flat, and 250 kPa would cost only a fraction of a percent more.

> [!question]- 4. Why does slip reduce the pressure ratio of a centrifugal compressor at a given speed, and why does a larger number of blades improve it?
> > [!success]- Answer
> > Slip is a relative eddy in each blade passage that makes the exit flow lag the blade, so $C_{\theta 2} < C_{\theta 2}'$ and the Euler work $U_2C_{\theta 2}$ is smaller. Closer spacing guides the flow better and shrinks the eddy, so $\sigma$ approaches 1. With 20 blades and $\beta_2' = 30^\circ$ the Wiesner factor is 0.886, and the work is 13 percent below the no-slip value.

> [!question]- 5. Why does an axial compressor need many more stages than a centrifugal compressor for the same overall ratio?
> > [!success]- Answer
> > The flow in an axial stage is turned and diffused through blade passages that behave as diffusers, and the boundary layers limit how much turning and diffusion the blades take before stall (a de Haller ratio $W_2/W_1$ near 0.72). The stage ratio is about 1.1 to 1.4. A centrifugal stage adds the centrifugal rise in radius $(U_2^2 - U_1^2)/2$ and gets about 1.5 to 3. In return the axial machine has far larger flow per frontal area and higher efficiency.

> [!question]- 6. A centrifugal compressor on a throttled line begins to pulsate and its discharge pressure swings. A pressure gauge shows the flow reversing. What is the condition, and what is the fix?
> > [!success]- Answer
> > **Surge**: the operating point has moved to the left of the peak of the characteristic, where the compressor curve slopes up with flow and the system takes the flow back. Open the recycle (anti-surge) valve or reduce the delivery pressure to restore flow, then reset the surge control line. Opening the throttle works too; closing it makes surge worse.

> [!question]- 7. A screw compressor has a built-in volume ratio of 3 and is asked to run at a pressure ratio of 3. Is this a good selection?
> > [!success]- Answer
> > The built-in pressure ratio is $3^{1.4} = 4.66$, much higher than the required 3, so the gas is over-compressed to 4.66 and then re-expands to the discharge pressure: the work is more than the isentropic work for ratio 3. A machine with $V_i = 3^{1/1.4} = 2.19$ would be matched.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Compressor problems fall into a few repeating types; reciprocating air-compressor arithmetic accounts for nearly all the numerical items. Gas: air, $R = 0.287$ kJ/kg·K, $k = 1.4$, unless the problem gives otherwise. **Every pressure and temperature in a ratio is absolute.**

### Pattern 1. Suction volume and free air from bore, stroke, speed and clearance

**Spot it.** Bore and stroke (355 mm by 381 mm is the classic), rpm, percent clearance, suction and discharge pressure; asked for volume of air at suction, capacity, free air, or mass flow.

**3-Minute Steps.**
1. $V_D = \frac{\pi}{4}D^2LN$ in m³/s (N in rev/s), times 2 if double-acting.
2. $\eta_v = 1 + c - c(p_2/p_1)^{1/n}$, with $n = 1.4$ unless given.
3. $\dot V_1' = \eta_vV_D$ (at suction conditions); multiply by 3600 for m³/h.
4. Free air: $\dot V_F = \dot V_1'\,(p_1/p_F)(T_F/T_1)$; mass: $\dot m = p_1\dot V_1'/(RT_1)$.

**Traps and conventions.** Convert mm to m and rpm to rev/s. "Free air" is at the **atmosphere**, not at suction. Use absolute pressures. A double-acting problem with rod neglected doubles $V_D$.

**Sanity check.** $\eta_v$ is 0.80 to 0.95 for ratios of 3 to 6 and $c$ of 3 to 8 percent, and it always falls with $r$.

### Pattern 2. Work or power of one stage (polytropic, isentropic, isothermal)

**Spot it.** Suction volume or mass flow, two pressures, an exponent or an "isentropic", "isothermal" or "rotary" keyword; asked for power in kW or hp or work in kJ/kg.

**3-Minute Steps.**
1. Write $\dot V_1$ at suction conditions (use FAD only if the problem states the suction state).
2. Choose the exponent: $n$ if given, $k$ for isentropic, 1 for isothermal ($W = p_1\dot V_1\ln r$).
3. $W = \frac{n}{n-1}p_1\dot V_1\left[r^{(n-1)/n} - 1\right]$ in kPa·m³/s = kW.
4. If $n$ is not given but $T_2$ is, $\frac{n-1}{n} = \frac{\ln(T_2/T_1)}{\ln r}$.

**Traps and conventions.** **Clearance does not change the work per kilogram delivered.** Use $\dot V_1'$ (what is drawn in), not the displacement. The sign: the book prints compressor work negative. A temperature drop of 3 °C at the intake saves about 1 percent of the power, since $W \propto T_1$.

**Sanity check.** Isothermal < polytropic < isentropic; air at $r = 4$ and 300 K needs about 146 kJ/kg isentropic.

### Pattern 3. Clearance, stroke position and cylinder geometry

**Spot it.** "Distance moved by the piston before the discharge valve opens", clearance volume as a percent of stroke, find $c$ or $n$ or bore.

**3-Minute Steps.**
1. Work in lengths: initial length $L_1 = L(1 + c)$.
2. Length at discharge $L_2 = L_1(p_1/p_2)^{1/n}$; travel $= L_1 - L_2$.
3. Measured delivery and displacement give $\eta_v$; solve $c = (1 - \eta_v)/[(p_2/p_1)^{1/n} - 1]$.
4. For bore and stroke from displacement per revolution: divide by $\eta_v$, then $V_D = N_{\text{ends}}\frac{\pi}{4}D^2L$.

**Traps and conventions.** Distance from the **start of the compression stroke**, not from top dead centre. Percent of stroke is relative to the stroke, not to $L_1$.

**Sanity check.** Travel is less than the stroke; the discharge valve opens at 60 to 80 percent for ratios of 3 to 5.

### Pattern 4. Intercooler pressure and the saving from staging

**Spot it.** "Two-stage", "three-stage", "intercooler pressure", "discharge pressure given the intercooler pressure", "saving in work due to two-staging".

**3-Minute Steps.**
1. Convert to absolute pressures.
2. Two stages: $p_x = \sqrt{p_1p_2}$; three: $p_x = \sqrt[3]{p_1^2p_f}$, $p_y = \sqrt[3]{p_1p_f^2}$; $s$ stages: ratio $(p_f/p_1)^{1/s}$.
3. Given $p_x$ and $p_1$: $p_2 = p_x^2/p_1$.
4. Work: $W = \frac{s\,n}{n-1}p_1\dot V_1\left[r_s^{(n-1)/n} - 1\right]$; saving $= W_{\text{single}} - W_{\text{staged}}$.

**Traps and conventions.** Gauge vs absolute (14 psi and 130 psig give 45 psi abs = 208.9 kPa gauge). "Between the 2nd and 3rd stage" of a three-stage machine is $p_y$ (the higher pressure). The factor $s$ multiplies the **whole** bracket. Perfect intercooling is assumed unless the problem gives $T_b \ne T_1$.

**Sanity check.** $p_x$ lies between $p_1$ and $p_2$ and is closer to $p_1$ in proportion; saving is about 10 to 15 percent of one-stage work for $r$ of 7 to 10.

### Pattern 5. Intercooler heat and $n$ from the intercooler temperature

**Spot it.** "Air enters the intercooler at ... deg C", "heat transferred in the intercooler", "find $n$".

**3-Minute Steps.**
1. $p_x = \sqrt{p_1p_2}$.
2. $T_x = T_1(p_x/p_1)^{(n-1)/n}$, or $\frac{n-1}{n} = \frac{\ln(T_x/T_1)}{\ln(p_x/p_1)}$ if $T_x$ is given.
3. $Q = \dot m c_p(T_x - T_1)$ with $c_p = 1.0$ kJ/kg·K (Capote) or 1.005.

**Traps and conventions.** Temperatures in kelvin. Cooling-water heat $= \dot m_wc_{pw}\Delta T_w$. For the Capote and ALCO problems $c_p = 1.0$; with 1.005 the answer is about 0.5 percent larger, within the choice spacing.

**Sanity check.** $T_x$ for air from 300 K at an interstage ratio of 3 to 4 is 390 to 420 K; $n$ for water-cooled air machines is 1.2 to 1.35.

### Pattern 6. Efficiencies, drive power, mean effective pressure

**Spot it.** Motor kW, "compressor efficiency", "adiabatic", "isothermal", "mechanical efficiency", "mean effective pressure", "power to drive".

**3-Minute Steps.**
1. Compute the ideal work needed (isentropic, isothermal or polytropic, as the efficiency states).
2. Brake power $=$ ideal work divided by the stated efficiency; $\text{brake} = \text{indicated}/e_m$; $\text{motor input} = \text{brake}/\eta_{\text{motor}}$.
3. MEP: $p_m = W/\dot V_D$ (kW over m³/s gives kPa); displacement $= W/p_m$.
4. Isothermal basis: $W = p_1\dot V_1\ln r$, then divide by the product of the isothermal and mechanical efficiencies.

**Traps and conventions.** Which numerator (isothermal or isentropic work) and which denominator (indicated, shaft, motor input) the statement uses. Horsepower: 1 hp $= 0.746$ kW. The two-stage board problem uses **total** air power of both stages over motor output times mechanical efficiency.

**Sanity check.** Efficiencies are 0.65 to 0.90; adiabatic efficiency is greater than isothermal efficiency for the same machine, because isentropic work is larger than isothermal.

### Pattern 7. Concept items (types, surge, slip, reaction)

**Spot it.** "Which is a positive-displacement rotary compressor", "surge line represents", "blades designed for ... reaction", "removal of heat between stages", "effect of clearance on power".

**3-Minute Steps.** Recall the line: Roots, screw, vane, liquid ring, scroll are rotary positive displacement; **surge line = limit of stable operation**; choke = maximum flow; axial blades about 50 percent reaction; intercooling = heat removal between stages; aftercooler condenses moisture; unloader reduces capacity; $p_x = \sqrt{p_1p_2}$ gives minimum work; no effect of clearance on the work per unit mass.

**Traps and conventions.** A "no effect of clearance on power" answer holds when the delivered **mass** is the same; a larger clearance at the same displacement lowers the delivered mass and so the total power. One reviewer figure of 53 percent reaction for axial blades is not found in the textbooks; 50 percent is the standard.

**Sanity check.** Match the answer to the family: dynamic machines have surge and choke; displacement machines have neither.

### Pattern 8. Dynamic stage numbers (Euler work, stage rise, number of stages)

**Spot it.** Tip speed, blade angle, slip factor, "head per stage", "number of stages", stage temperature rise.

**3-Minute Steps.**
1. $w = U_2C_{\theta 2}$ with $C_{\theta 2} = \sigma U_2 - C_{r2}\tan\beta_2'$ (centrifugal); $w = UC_a(\tan\beta_1 - \tan\beta_2)$ (axial).
2. $\Delta T = w/c_p$ and $r = [1 + \eta_s\Delta T/T_{01}]^{k/(k-1)}$.
3. Stages $= $ total head (or $\ln r_{\text{total}}$) over head (or $\ln r$) per stage, **rounded up**.

**Traps and conventions.** The work is in J/kg until divided by 1000 for kJ/kg. Round stage counts **up**. Angles for centrifugal blades are from the radial direction, for axial blades from the axial direction.

**Sanity check.** Centrifugal stage ratio 1.5 to 3; axial 1.1 to 1.4; a tip Mach number above 1.3 signals an unrealistic input.

---

## Appendix A. Formula sheet

**Thermodynamics of compression** (absolute $p$ and $T$; $r = p_2/p_1$)

| Quantity | Relation |
|---|---|
| Polytropic work per unit mass | $w = \dfrac{n}{n-1}RT_1\left[r^{(n-1)/n} - 1\right]$ |
| Power | $W = \dfrac{n}{n-1}p_1\dot V_1\left[r^{(n-1)/n} - 1\right]$, kW for kPa and m³/s |
| Isentropic | same with $n = k$ |
| Isothermal | $W = p_1\dot V_1\ln r = \dot mRT_1\ln r$ |
| Discharge temperature | $T_2 = T_1r^{(n-1)/n}$ |
| Heat removed | $q = c_v\dfrac{k-n}{n-1}(T_2 - T_1)$ |
| Exponent from temperatures | $\dfrac{n-1}{n} = \dfrac{\ln(T_2/T_1)}{\ln r}$ |
| Adiabatic efficiency | $\eta_s = \dfrac{T_{2s} - T_1}{T_2 - T_1}$, $\;\eta_{\text{iso}} = W_{\text{iso}}/W_{\text{actual}}$ |
| Polytropic efficiency | $\eta_p = \dfrac{(k-1)/k}{(n-1)/n}$; $\;\eta_s = \dfrac{r^{(k-1)/k} - 1}{r^{(k-1)/(k\eta_p)} - 1}$ |

**Reciprocating machine**

| Quantity | Relation |
|---|---|
| Displacement | $V_D = \dfrac{\pi}{4}D^2LN$ (times cylinders, times 2 if double-acting) |
| Piston speed | $v_p = 2LN$ |
| Clearance | $c = V_c/V_D$ |
| Volumetric efficiency | $\eta_v = 1 + c - c\,r^{1/n}$; limit $r_{\max} = ((1+c)/c)^n$ |
| Capacity | $\dot V_1' = \eta_vV_D$ |
| Free air | $\dot V_F = \dot V_1'\dfrac{p_1T_F}{p_FT_1}$ |
| Mean effective pressure | $p_m = W/\dot V_D$ |
| Brake power | $\text{indicated}/e_m$; $\;\text{fluid power}/e_c$ |

**Multistage**

| Quantity | Relation |
|---|---|
| Two-stage optimum | $p_x = \sqrt{p_1p_2}$, $\;p_2 = p_x^2/p_1$ |
| Three-stage | $p_x = \sqrt[3]{p_1^2p_f}$, $\;p_y = \sqrt[3]{p_1p_f^2}$ |
| $s$ stages | $r_s = (p_f/p_1)^{1/s}$; $\;W = \dfrac{s\,n}{n-1}p_1\dot V_1[r_s^{(n-1)/n} - 1]$ |
| Intercooler heat | $Q = \dot mc_p(T_x - T_1)$ per cooler |
| Imperfect intercooling | $p_x = \sqrt{p_1p_2}\,(T_b/T_1)^{1/(2a)}$, $a = (n-1)/n$ |

**Dynamic compressors**

| Quantity | Relation |
|---|---|
| Euler work | $w = U_2C_{\theta 2} - U_1C_{\theta 1}$ |
| Centrifugal exit tangential velocity | $C_{\theta 2} = \sigma U_2 - C_{r2}\tan\beta_2'$; Wiesner $\sigma = 1 - \sqrt{\cos\beta_2'}/Z^{0.7}$ |
| Stage ratio | $\dfrac{p_{03}}{p_{01}} = \left[1 + \dfrac{\eta_sw}{c_pT_{01}}\right]^{k/(k-1)}$ |
| Axial stage | $\Delta T_0 = \dfrac{\lambda UC_a(\tan\beta_1 - \tan\beta_2)}{c_p}$; $\;R = \dfrac{C_a}{2U}(\tan\beta_1 + \tan\beta_2)$ |
| Corrected flow and speed | $\dot m\sqrt\theta/\delta$, $\;N/\sqrt\theta$; $\theta = T_{01}/288.15$, $\delta = p_{01}/101.325$ |
| Surge margin | $(\dot m_{op} - \dot m_{\text{surge}})/\dot m_{op}$ |
| Screw built-in ratio | $r_i = V_i^{\,k}$ |

Symbols: $p$ pressure (kPa), $V$ volume (m³), $\dot V$ volume flow (m³/s), $\dot m$ mass flow (kg/s), $T$ temperature (K), $U$ blade speed (m/s), $C$ absolute and $W$ relative velocity (m/s), $\beta$ blade angle, $\sigma$ slip factor, $\lambda$ work-done factor, $R$ degree of reaction (and gas constant in the thermodynamic rows).

---

## Appendix B. Board traps

1. **Gauge vs absolute.** $p_x = \sqrt{p_1p_2}$ and every ratio use absolute pressures; the answer may be asked in gauge.
2. **Suction volume vs free air.** Capacity is at intake conditions; free air is at the surrounding atmosphere. Convert with $p/T$.
3. **Displacement vs capacity in the power formula.** Use the volume actually drawn in ($\eta_vV_D$).
4. **Double-acting.** Double the displacement; with the rod considered the return side has $\frac{\pi}{4}(D^2 - d^2)$. Capote's "200 strokes per minute" is read as revolutions per minute in Problem 40.[^ex40]
5. **Clearance and power.** Clearance does not change the work **per kilogram**; it changes the delivered mass and so the total power. Board answers of "no effect" refer to the former.
6. **Exponent of re-expansion** is taken equal to that of compression in the volumetric efficiency formula; an actual machine differs.
7. **The factor $s$** multiplies the whole bracket in the multistage work; forgetting it halves the two-stage work.
8. **Which junction.** "Intercooler pressure between the second and third stage" is $p_y$ of a three-stage machine.
9. **Efficiency definitions.** Capote's "compressor efficiency" is fluid power over brake; ALCO's "adiabatic" or "isothermal" efficiency is isentropic or isothermal work over shaft or motor input. State the numerator and denominator.
10. **Standard air.** 101.325 kPa with 15 °C, 20 °C or 21.1 °C in different sources; Capote's Problem 31 uses 21.11 °C.
11. **$c_p$ of air** is 1.0 in Capote and 1.005 kJ/kg·K in Cengel; the intercooler heat differs by 0.5 percent.
12. **Surge vs stall vs choke.** Surge is system-wide and cyclic; stall is local; choke is the sonic limit at high flow.
13. **Reaction of axial blades.** The textbook standard is 50 percent; a reviewer figure of 53 percent has no primary source.[^reaction]
14. **Blade angle reference.** Centrifugal blade angles are from the radial or tangential direction depending on the author; axial angles from the axial direction. State the reference before using $\tan\beta$.

---

## Appendix C. Source index

**Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 2 Compressors, printed pp. II-1 to II-40.**

| Pages | Content | Used in |
|---|---|---|
| II-1 | Compressor families, ranges | Sections 1 and 8 (via [[Air Compressors]]) |
| II-2 | Single-stage P-V diagram, displacement | Section 3.1 |
| II-3 | Volumetric efficiency, capacity, actual $\eta_v$, polytropic work | Sections 2.1, 3.2, 3.3 |
| II-4 | Isentropic and isothermal work, compressor efficiency, piston speed, MEP, adiabatic efficiency | Sections 2.1, 2.3, 3.4 |
| II-5 | Double-acting displacement, two-stage work | Sections 3.1, 4.2 |
| II-6, II-7 | Intercooler pressure and heat, three and $s$ stages | Sections 4.2, 4.3 |
| II-8 | Problem 1 | Worked Example 1 |
| II-12, II-13 | Problem 7 | Worked Example 4 |
| II-15, II-16 | Problem 11 | Worked Example 3 |
| II-24, II-25 | Problem 25 | Worked Example 7 |
| II-28, II-29 | Problem 33 | Worked Example 8 |
| II-30, II-31 | Problem 36 | Worked Example 6 |
| II-33 | Problem 39 | Section 4.4 |
| II-34 | Problem 40 | Worked Example 5 |
| II-37, II-38 | Problem 46 | Worked Example 11 |
| remaining problem pages | Variants of the same types; most are worked in [[Air Compressors]] | not used (duplicates) |

**ALCO, PIPE ALCO Book, Air Compressor Nos. 3 to 36 (printed pp. 253 to 275):** worked in [[Air Compressors]]; cited here only through that pack.

**Standard textbooks, cited by chapter only: Cengel and Boles Ch. 7 (reversible steady-flow work, isentropic efficiency, multistage compression with intercooling); Cengel and Cimbala Ch. 14 (turbomachinery, compressors); Dixon and Hall Ch. 7 and 8 (centrifugal and axial compressors, slip, reaction, surge, maps).** The cloud environment did not have the texts; chapter-level citations come from the standard contents of these books and **page numbers were not checked**. The Euler equation, the Wiesner slip factor, the de Haller limit, the corrected-parameter definitions, the typical stage ratios and tip-speed limits, and the description of rotary machines are standard textbook results.

**Related packs.** [[Air Compressors]] (plant practice and ALCO problems), [[Pumps]], [[Fans and Blowers]], [[Turbomachinery Fundamentals]], [[Positive Displacement Pumps]], [[Hydraulic Turbines]], [[Gas Power Cycles]], [[Gas Turbine Power Plants]].

[^ex40]: Problem 40 states "200 strokes per minute" for a double-acting cylinder. The book divides the displacement per second by 200 revolutions per minute and by two ends, which is 8.1 L per displacement stroke. This reads the 200 as crank revolutions per minute. It also treats the 47 L/s as the intake capacity at 1 atm and 32 °C and computes the actual power as isentropic power over the overall efficiency of 65.6 percent. *(Capote & Mandawe, p. II-34)*

[^reaction]: Standard textbooks (Dixon and Hall, Ch. 8) take 50 percent reaction as the symmetrical design that balances diffusion between rotor and stator. A figure of 53 percent appears in some reviewer material for blades "designed for minimum fluid friction and tip clearance losses"; no primary source was found for the 3 percent difference, which may reflect a particular design point of a specific machine. The pack uses 50 percent.
