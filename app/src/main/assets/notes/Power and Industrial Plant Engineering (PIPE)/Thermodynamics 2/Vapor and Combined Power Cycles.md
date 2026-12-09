---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 2
topic: Vapor power cycles
subtopic:
  - Vapor power cycles
  - Rankine cycle
  - Reheat cycle
  - Regenerative cycle and feedwater heaters
  - Reheat-regenerative cycle
  - Combined and cogeneration cycles
concepts:
  - Fixing states from steam tables
  - Simple Rankine cycle
  - Back work ratio, work ratio, steam rate, heat rate
  - Cycle efficiency and Rankine engine efficiency
  - Second-law efficiency
  - Isentropic turbine and pump efficiency
  - Reheat
  - Open feedwater heater and extraction mass fraction
  - Closed feedwater heater, drains cascaded backward and pumped forward
  - Reheat-regenerative cases 1 to 4
  - Supercritical and binary vapor cycles
  - Cogeneration and utilization factor
  - Combined gas-vapor cycle
sources:
  - "Agulan, Lesson 1.0 Introduction to Power Plant: slides 28-31 (vapor power cycles)"
  - "Agulan, Lesson 1.0 Problem Solving handout: pp. 4-12 (cycles, cases 1-4, sample problems 1-4)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 6 Steam Power Plant: pp. 371-379"
  - "Mallare, 01_Introduction to Power Plant Engineering v1.3: slides 25-30, 31-39, 41-64, 65-117, 118-135 (carried over from the superseded 5-Day pack)"
status: unread
board-subject: PIPE
tags:
  - Vapor-power-cycles
semester: 2nd Year - 2nd Semester
needs:
  - "[[Properties of Pure Compressible Substances]]"
  - "[[Entropy]]"
---

# Vapor and Combined Power Cycles

> [!abstract] Overview
> - **Fixing states:** the two-independent-properties rule, the four moves that fix every state in a vapor cycle, single and double interpolation.
> - **The ideal Rankine cycle:** four processes, the energy balance of each component, and the performance measures (net work, cycle efficiency, Rankine engine efficiency, back work ratio, work ratio, steam rate, heat rate, second-law efficiency).
> - **Departures from the ideal:** isentropic turbine and pump efficiencies; how condenser pressure, superheat and boiler pressure move efficiency and exhaust quality; the supercritical cycle.
> - **Reheat:** why it exists (exhaust moisture), and its equations.
> - **Regeneration:** the open feedwater heater, the extraction mass fraction derived from an energy balance, and why regeneration raises efficiency while lowering net work.
> - **Reheat-regenerative cycles:** the four standard cases, which differ only in where the extractions sit relative to the reheater.
> - **Closed feedwater heaters:** drains cascaded backward and drains pumped forward.
> - **Beyond the Rankine cycle:** binary vapor cycles, cogeneration and the utilization factor, and the combined gas-vapor cycle.
> - **Four fully solved problems** (the ME 414 sample problems), with every table lookup shown.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 1.0 Introduction to Power Plant* (slides 28 to 31) and its *Problem Solving* handout (pp. 4 to 12), NEUST ME 414; Capote and Mandawe, *Power Plant Engineering Reviewer*, Chapter 6, *Steam Power Plant* (pp. 371 to 379); Engr. Darren Efren D.C. Mallare, *01 Introduction to Power Plant Engineering v1.3*, slides 25 to 135. Agulan's four sample problems are the same four problems Mallare solves on slides 118 to 135, and Agulan's Cases 1 to 4 are Mallare's Cases 1 to 4; each appears here once, with both lecturers' wording.

**How to read this pack.** Section 1 is property fluency, and it comes first because nearly every lost mark in a vapor-cycle problem is a wrong table read, not a wrong equation. Sections 2 to 6 build the cycle up one modification at a time, each ending with a fully solved problem. Section 7 (closed heaters) and Section 8 (the four cases) are the configurations of the ME 414 problem set. Section 9 is board-scope material the lessons point to but do not work out.

**Steam-table values.** All property values below are IAPWS-IF97 values at the grid points of the standard SI steam tables (saturated water by temperature and by pressure; superheated vapor), rounded as the printed tables round them. A printed table from another edition may differ in the last digit. Where a state falls between table entries, the bracketing rows and the interpolation factor are shown. Values that differ from the lecture decks by more than table rounding are flagged with a footnote.

**Assumed background.** Steady-flow energy equation, the pure-substance vocabulary of [[Properties of Pure Compressible Substances]], entropy and the Carnot efficiency ([[The Second Law of Thermodynamics]], [[Entropy]]).

---

## 1. Fixing states from the steam tables

### 1.1 The two independent properties rule

A pure substance in a single phase has two degrees of freedom. Fix any two **independent** intensive properties and every other property is determined. This is the whole logic of the steam table.

The qualifier "independent" is where the two-phase region misbehaves. Inside the vapor dome, $P$ and $T$ are **not** independent: at 1.2 MPa a mixture sits at 187.96 °C whether it is 10 % vapor or 90 % vapor, so knowing both says nothing new. Inside the dome, the second property must be one that varies across the dome: $x$, $v$, $u$, $h$ or $s$. Outside the dome (compressed liquid or superheated vapor), $P$ and $T$ are independent again.

![[2.3-01-vapor-dome.jpeg|420]]
*The vapor dome: saturated liquid line ($x=0$) on the left, saturated vapor line ($x=1$) on the right, critical point (CP) at the peak. Mallare Deck 1, slide 43.*

### 1.2 The four moves

Every state in every cycle of this pack is fixed by one of four moves.

> [!info] Move 1: given $P$ and $T$ in the superheated region
> Go to the superheated table at that pressure, find the temperature row, and read $h$, $s$, $v$. Interpolate between rows when $T$ falls between them, and between pressure tables when $P$ falls between them.
>
> **Check first** that $T > T_{\text{sat}}$ at that pressure. At 10 MPa, $T_{\text{sat}} = 311.0$ °C, so 600 °C is superheated.
>
> Example: turbine inlets and reheater exits. At 10 MPa, 600 °C: $h = 3625.8$ kJ/kg, $s = 6.9045$ kJ/kg·K.

> [!info] Move 2: given $P$ and $s$ after an isentropic expansion
> After an ideal turbine stage, $s$ is carried forward unchanged and the new pressure is known. The state may be wet or superheated, and the two need different arithmetic. **The test:** compare $s$ with $s_g$ at the new pressure.
>
> - If $s_f < s < s_g$: wet mixture. $x = \dfrac{s - s_f}{s_{fg}}$, then $h = h_f + x\,h_{fg}$.
> - If $s > s_g$: superheated. The quality formula does not apply; interpolate on $s$ in the superheated table.
> - If $s < s_f$: compressed liquid. For a turbine exit this signals an upstream error.
>
> Example: 10 MPa, 600 °C expanded to 0.2 MPa gives $s = 6.9045 < s_g = 7.1269$, so the exit is wet with $x = 0.9603$.

> [!info] Move 3: given $P$ and saturated liquid
> Condenser outlets, open-heater outlets and closed-heater shell drains are specified as **saturated liquid** at a stated pressure. Read $h_f$ and $v_f$ from the saturation table.
>
> This is a modelling convention, not a law. A real open heater delivers water slightly subcooled, and a real condenser hotwell runs a few degrees below saturation; the ideal cycle puts the state exactly on the saturated-liquid line.
>
> Example: at 1.2 MPa, $h_f = 798.50$ kJ/kg and $v_f = 0.001139$ m³/kg.

> [!info] Move 4: given $P$ after a pump, from a known liquid
> Liquid water is very nearly incompressible, so the reversible pump work is the volume times the pressure rise:
>
> Formula: $w_P \approx v_{\text{in}}(P_{\text{out}} - P_{\text{in}})$, then $h_{\text{out}} = h_{\text{in}} + w_P$
> Units: $v$ in m³/kg and $P$ in kPa give kJ/kg.
>
> Do not look for a compressed-liquid table for a pump exit.
>
> Example: saturated liquid at 0.2 MPa ($v_f = 0.001061$ m³/kg) pumped to 10 MPa: $w_P = 0.001061(10\,000 - 200) = 10.40$ kJ/kg.

The pump work is about 1 % of the turbine work in a Rankine cycle, so an error in it barely moves the efficiency. It still has to be right, because the boiler-inlet enthalpy sits in the denominator through $q_A = h_1 - h_4$.

### 1.3 Interpolation

Given two bracketing rows and a target value of a property $\phi$ between $\phi_1$ and $\phi_2$, form the interpolation factor

$$f = \frac{\phi - \phi_1}{\phi_2 - \phi_1}$$

and apply the **same** $f$ to every other property in those rows:

$$\psi = \psi_1 + f(\psi_2 - \psi_1)$$

**Interpolate on the property you were given.** If $s$ is given, form $f$ from the entropy column and use it for $h$ and $T$.

**Double interpolation.** When neither $P$ nor $T$ (or $s$) is on the grid, interpolate within each bracketing pressure table first, then interpolate between the two results in pressure. Worked Problem 2 does this twice.

**The "Sat." row is a legitimate bracket.** In the superheated table, the first row of each pressure block is the saturated-vapor state. When $s$ lies between $s_g$ and the first temperature row, interpolate between them.

**Do not interpolate across the phase boundary.** If a state is superheated at one bracketing pressure but wet at the other, linear interpolation in pressure between the two tables is unreliable. Build the missing pressure's rows from rows that are superheated at both pressures (Worked Problem 4, state 4, does this).

### 1.4 What the properties represent

**Enthalpy** is $h = u + Pv$. The internal energy $u$ is the energy stored in the substance; $Pv$ is the **flow work**, the energy needed to push a unit mass across the control surface against the local pressure. Enthalpy is the right property for steady-flow devices because the flow work is already included, so the steady-flow energy equation reduces to enthalpy differences.

**Entropy**, for these purposes, is the property that tells what an ideal (frictionless, adiabatic) device does: for such a device $\Delta s = 0$, which makes an isentropic expansion a vertical line on the T–s diagram and supplies the second property needed to fix the turbine exit. Real devices generate entropy, so their exit states lie to the right of the vertical, at higher enthalpy, which is the statement that they produce less work.

**Quality** $x$ is a **mass** fraction of vapor, not a volume fraction. Any specific property of the mixture is the mass-weighted blend of the two endpoints:

$$\phi = \phi_f + x\,\phi_{fg} = (1-x)\phi_f + x\,\phi_g$$

which holds for $v$, $u$, $h$ and $s$ alike.

### 1.5 Review definitions the cycle work relies on

*(Mallare Deck 1, slides 25 to 35 and 41 to 50, 55)*

> [!info] Steady-flow energy equation (SFEE)
> For a steady-flow open system, which describes turbines, pumps, boilers, condensers and heaters, the first law with kinetic and potential energy changes neglected is
>
> Formula: $q - w = \Delta h = h_e - h_i$
> Units: kJ/kg
>
> Device by device it reduces to: turbine $w = h_i - h_e$ (adiabatic); pump $-w = h_e - h_i$ (adiabatic); boiler or condenser $q = h_e - h_i$ ($w = 0$); throttling valve $h_e = h_i$; nozzle $h_i = h_e + V_e^2/2$ (inlet velocity negligible).
> *(Mallare Deck 1, slides 25, 26, 31, 32)*

![[2.3-02-sfee-four-question-method.png|480]]
*Four questions that decide which SFEE terms survive for a given device.*

![[2.3-03-sfee-simplification-table.png|480]]
*The SFEE reduced for the common devices.*

> [!info] Thermodynamic processes
> - **Isobaric** ($P = C$): boilers and condensers.
> - **Isochoric / isometric** ($v = C$): heat addition in the Otto cycle.
> - **Isothermal** ($T = C$).
> - **Isentropic** ($s = C$): reversible and adiabatic; the ideal model for turbines, pumps and compressors.
> - **Isenthalpic** ($h = C$): throttling valves, steam traps and expansion valves.
> - **Polytropic** ($Pv^n = C$): $n = 0$ isobaric, $n = 1$ isothermal (ideal gas), $n = k$ isentropic (ideal gas), $n = \infty$ isochoric.
> - **Adiabatic** ($Q = 0$).
> *(Mallare Deck 1, slides 27 and 30)*

The isenthalpic entry is needed in Section 7: a steam trap throttling a closed-heater drain to a lower pressure leaves its enthalpy unchanged.

> [!info] Enthalpy and steady-flow work
> **Enthalpy** combines internal energy and flow work, $h = u + Pv$. The reversible shaft work of a steady-flow device is
>
> Formula: $w_{\text{rev}} = -\displaystyle\int v\,dP$
>
> For an incompressible liquid, $v$ leaves the integral and the result is the pump-work formula of Move 4.
> *(Mallare Deck 1, slide 28)*

> [!info] Specific heats
> $c_v = (\partial u/\partial T)_v$ and $c_p = (\partial h/\partial T)_P$. For an ideal gas, $c_p - c_v = R$, and $c_p > c_v$ because at constant pressure part of the heat goes into boundary work.
> *(Mallare Deck 1, slide 29)*

> [!info] Open and closed systems
> An **open system** (control volume) is a region in space across whose boundary both mass and energy may flow; every steady-flow plant component is analyzed this way. A **closed system** (control mass) has a fixed mass; energy crosses its boundary but mass does not, and its first law is $Q - W = \Delta U$. The trapped charge in a diesel cylinder during compression and expansion is a closed system.
> *(Mallare Deck 1, slides 31 to 35)*

> [!info] Pure substance and phase states
> A **pure substance** has a fixed, uniform chemical composition throughout; liquid water, a water-steam mixture, and air (while it stays gaseous) are all pure substances.
>
> - **Subcooled (compressed) liquid:** $T < T_{\text{sat}}$ at its pressure, or $P > P_{\text{sat}}$ at its temperature.
> - **Saturated liquid:** about to vaporize; any heat addition produces vapor.
> - **Saturated vapor:** about to condense; any heat removal produces liquid.
> - **Superheated vapor:** $T > T_{\text{sat}}$ at its pressure.
>
> The **critical point** is the peak of the vapor dome; above it there is no distinct boiling process.
> *(Mallare Deck 1, slides 41 to 43)*

> [!info] Isobars on the T–s diagram
> Constant-pressure lines rise steeply in the subcooled-liquid region, run **horizontally** through the vapor dome (boiling at constant $T$ and $P$), and rise again in the superheated region.
> *(Mallare Deck 1, slide 44)*

The horizontal segment inside the dome is what makes regeneration worth doing. Heat added inside the dome goes in at the single temperature $T_{\text{sat}}$; heat added to bring subcooled feedwater up to $T_{\text{sat}}$ goes in at lower temperatures, which drags the **average heat-addition temperature** down and pulls the cycle away from Carnot. Preheating the feedwater with bled steam removes that low-temperature portion from the boiler's duty.

> [!info] Second law: Clausius and Kelvin–Planck statements, Carnot efficiency
> **Clausius:** no cyclic device can have, as its sole effect, the transfer of heat from a cooler body to a hotter one.
> **Kelvin–Planck:** no cyclic heat engine can convert all the heat it receives into work.
> The **Carnot efficiency** is the maximum possible efficiency of any engine working between two reservoirs:
>
> Formula: $\eta_C = 1 - \dfrac{T_L}{T_H}$
> Units: $T$ in K (or °R)
> *(Mallare Deck 1, slides 45 and 46)*

Every second-law efficiency in this pack uses $\eta_C$ with $T_H$ the **highest temperature reached in the cycle** and $T_L$ the **condenser saturation temperature**. That is a convention. A Rankine cycle does not add all its heat at $T_{\max}$, so this Carnot benchmark is optimistic; what matters is to apply it consistently.

> [!info] Reversibility and irreversibility
> A **reversible process** can be reversed leaving no trace on the system or surroundings. The two dominant **irreversibilities** in a power plant are **fluid friction** (pressure drops in blading, pipes and valves) and **heat transfer across a finite temperature difference**.
> *(Mallare Deck 1, slide 47)*

> [!info] Entropy and the increase-of-entropy principle
> In engineering thermodynamics, entropy quantifies irreversibility and the quality of energy. For any process, $ds \ge \delta q/T$; the total entropy of an isolated system (system plus surroundings) never decreases. A reversible adiabatic process has $\Delta s = 0$ (isentropic).
>
> | Component | Entropy of the working fluid |
> |---|---|
> | Boiler | increases |
> | Turbine, ideal | constant |
> | Turbine, real | increases slightly |
> | Condenser | decreases |
> | Pump, ideal | constant |
> | Pump, real | increases slightly |
> *(Mallare Deck 1, slide 48)*

> [!info] Isentropic efficiency of turbines and pumps
> **Turbine** (work-producing): actual work over isentropic work.
> Formula: $\eta_T = \dfrac{w_a}{w_s} = \dfrac{h_1 - h_{2a}}{h_1 - h_{2s}}$
>
> **Pump or compressor** (work-consuming): isentropic work over actual work.
> Formula: $\eta_P = \dfrac{w_s}{w_a} = \dfrac{h_{2s} - h_1}{h_{2a} - h_1} = \dfrac{v_1(P_2 - P_1)}{h_{2a} - h_1}$
>
> Efficiency is always the ratio that comes out below one. If an isentropic efficiency exceeds 100 %, one of the two has been inverted.
> *(Mallare Deck 1, slides 49 and 55; Capote & Mandawe p. 379)*

![[2.3-04-ideal-vs-actual-expansion-ts.jpeg|360]]
*Ideal (vertical) and actual (slanted right) expansion and compression on the T–s diagram. Mallare Deck 1, slide 50.*

A real turbine exit sits at **higher enthalpy** than the ideal exit, which inside the dome means **higher quality**. Turbine irreversibility, on its own, leaves the exhaust drier than the ideal calculation predicts. That does not make it harmless: it also means less work.

### 1.6 Drills

Work these before Section 2. The answers are the values the solved problems later in this pack use.

> [!question]- D1. At 4 MPa, $s = 6.5$ kJ/kg·K. Wet or superheated? Find $T$ and $h$.
> > [!success]- Answer
> > $s_g = 6.0697$ at 4 MPa, so $s > s_g$: superheated. Superheated table at 4 MPa: 300 °C ($h = 2961.7$, $s = 6.3638$), 350 °C ($h = 3093.3$, $s = 6.5843$).
> > $f = (6.5 - 6.3638)/(6.5843 - 6.3638) = 0.6177$
> > $T = 300 + 0.6177(50) = 330.9$ °C
> > $h = 2961.7 + 0.6177(3093.3 - 2961.7) = 3043.0$ kJ/kg

> [!question]- D2. At 4 MPa, $s = 5.5$ kJ/kg·K. Wet or superheated? Find $x$ and $h$.
> > [!success]- Answer
> > At 4 MPa: $s_f = 2.7967$, $s_{fg} = 3.2731$, $s_g = 6.0697$, $h_f = 1087.43$, $h_{fg} = 1713.47$. Since $s_f < s < s_g$, the state is wet.
> > $x = (5.5 - 2.7967)/3.2731 = 0.8259$
> > $h = 1087.43 + 0.8259(1713.47) = 2502.6$ kJ/kg

> [!question]- D3. At 0.2 MPa, $s = 6.9045$ kJ/kg·K. Find $x$ and $h$.
> > [!success]- Answer
> > At 0.2 MPa: $s_f = 1.5301$, $s_{fg} = 5.5968$, $h_f = 504.68$, $h_{fg} = 2201.56$.
> > $x = (6.9045 - 1.5301)/5.5968 = 0.9603$
> > $h = 504.68 + 0.9603(2201.56) = 2618.8$ kJ/kg

> [!question]- D4. At 10 kPa, $s = 6.6797$ kJ/kg·K. Find $x$ and $h$.
> > [!success]- Answer
> > At 10 kPa: $T_{\text{sat}} = 45.81$ °C, $s_f = 0.6492$, $s_{fg} = 7.4997$, $h_f = 191.81$, $h_{fg} = 2392.07$.
> > $x = (6.6797 - 0.6492)/7.4997 = 0.8041$
> > $h = 191.81 + 0.8041(2392.07) = 2115.3$ kJ/kg. About 20 % moisture: this is the reason reheat exists.

> [!question]- D5. Saturated liquid at 10 kPa is pumped to 1.2 MPa. Find $w_P$ and the exit enthalpy.
> > [!success]- Answer
> > $v_f = 0.001010$ m³/kg
> > $w_P = 0.001010(1200 - 10) = 1.20$ kJ/kg
> > $h = 191.81 + 1.20 = 193.01$ kJ/kg

> [!question]- D6. Saturated liquid at 1.2 MPa is pumped to 15 MPa. Find $w_P$ and the exit enthalpy.
> > [!success]- Answer
> > $h_f = 798.50$ kJ/kg, $v_f = 0.001139$ m³/kg
> > $w_P = 0.001139(15\,000 - 1200) = 15.72$ kJ/kg
> > $h = 798.50 + 15.72 = 814.22$ kJ/kg

---

## 2. Why the Rankine cycle, and not the Carnot vapor cycle

A Carnot cycle run inside the vapor dome looks attractive: heat is added at constant $T_H$ while the water boils, and rejected at constant $T_L$ while it condenses, so both heat transfers are isothermal, as Carnot requires. It is still not used, for three practical reasons.

1. **The compression would start from a wet mixture.** To return to the saturated-liquid state at the boiler pressure isentropically, the condenser would have to stop condensing partway, leaving a two-phase mixture for the compressor. A machine that compresses a liquid-vapor mixture handles two phases of very different density at once and is not practical.
2. **The turbine would expand saturated vapor into very wet steam.** With heat addition limited to the dome, the turbine inlet is saturated vapor, and the expansion ends deep in the wet region, where droplets erode the blades.
3. **The maximum temperature is capped by the critical temperature** (374 °C for water), far below what boiler tubes and turbine materials can tolerate. Superheating beyond the dome raises $T_H$, but it is not isothermal heat addition.

The **Rankine cycle** fixes the first two defects directly. It **condenses the steam completely**, so the pump handles only liquid and its work is about 1 % of the turbine work. It **superheats** before the turbine, which raises the average heat-addition temperature and dries the exhaust. What it gives up is isothermal heat addition, which is why its efficiency is lower than Carnot between the same extreme temperatures, and why reheat and regeneration were invented.

> [!tip] Quick fact
> **Three Carnot vapor defects:** (1) wet two-phase compression causes pump cavitation, (2) saturated-vapor turbine inlet produces excessive exhaust moisture, and (3) water's critical temperature ($374\ ^\circ\text{C}$) caps the isothermal boiler temperature.

![[2.3-37-carnot-vs-rankine-ts.png|520]]
*Comparison on $T$–$s$ coordinates between the impractical Carnot vapor cycle (left) and the ideal Rankine cycle with complete condensation and superheating (right).*

---

## 3. The simple (ideal) Rankine cycle

> [!tip] Quick fact
> **Rankine pump work** is roughly **1 % of turbine work** ($w_P \approx v_f \Delta P$), because compressing liquid water takes about a thousandth of the specific volume of vapor compression.

> [!info] Rankine cycle
> The **Rankine cycle** is the ideal cycle used as the standard of comparison for steam power plants. It uses a condensable working fluid (water) that changes phase completely in each loop, and circulates the same fluid through four components in a closed loop.
> *(Capote & Mandawe p. 371; Mallare Deck 1, slide 51)*

### 3.1 States and processes

The state numbering used by all three sources for the simple cycle:

| State | Location | Condition |
|---|---|---|
| 1 | Boiler exit, turbine inlet | superheated (or saturated) vapor, highest-energy point |
| 2 | Turbine exit, condenser inlet | usually a wet mixture |
| 3 | Condenser exit, pump inlet | saturated liquid |
| 4 | Pump exit, boiler inlet | subcooled (compressed) liquid |

| Process | Device | Idealization |
|---|---|---|
| 1–2 | Turbine | isentropic expansion, $s = C$ |
| 2–3 | Condenser | constant-pressure heat rejection, $P = C$ (also constant $T$ inside the dome) |
| 3–4 | Pump | isentropic (adiabatic) pumping, $s = C$ |
| 4–1 | Boiler | constant-pressure heat addition, $P = C$ |

*(Agulan L1.0, slide 28; Agulan L1.0 PS, p. 4; Capote & Mandawe p. 371; Mallare Deck 1, slide 52)*

In the ideal cycle, the steam leaving the boiler and entering the turbine are the same state, and the feedwater leaving the pump and entering the boiler are the same state: no pressure drop and no heat leakage in the steam and feed lines, so the mass of steam equals the mass of feedwater, $\dot m_s = \dot m_f$. The quantity of working medium in the system is constant, which means no leakage *(Agulan L1.0 PS, p. 4)*.

![[2.3-32-capote-rankine-plant-and-ts.png|520]]
*Rankine cycle plant (boiler, turbine with generator, condenser, pump) and its T–s diagram; the shaded area is the net work. Capote & Mandawe p. 371.*

![[2.3-05-simple-rankine-schematic.jpeg|320]] ![[2.3-06-simple-rankine-ts.jpeg|320]]
*Schematic and T–s diagram of the simple Rankine cycle. Mallare Deck 1, slides 52 and 56.*

### 3.2 Reading the loop as physics

**4 to 1, in the boiler.** Heat enters at constant pressure. The water arrives subcooled, is warmed to $T_{\text{sat}}$, boils across the dome at constant temperature, and is then superheated. All three stages are one number, $q_A = h_1 - h_4$, because enthalpy already accounts for everything a constant-pressure, no-work process does.

**1 to 2, in the turbine.** Adiabatic, so all the work comes out of the steam's enthalpy: $w_T = h_1 - h_2$. The ideal machine is also reversible, so $s_2 = s_1$, which supplies the second property needed to fix state 2 (Move 2).

**2 to 3, in the condenser.** Heat leaves at constant pressure and, inside the dome, constant temperature: $q_R = h_2 - h_3$. The condenser's real purpose is not to throw heat away. Collapsing the vapor into liquid reduces its volume by three to four orders of magnitude ($v_g/v_f$ is about 14,500 at 10 kPa), which holds a deep **vacuum** at the turbine exhaust; that vacuum lets the expansion continue far below atmospheric pressure, where a large share of the turbine work is produced.

**3 to 4, in the pump.** Work in, no heat: $w_P = h_4 - h_3$. Because the fluid is a liquid, the pressure rise that took about 1000 kJ/kg out of the steam in the turbine costs only about 10 kJ/kg to restore.

**Why the steam is condensed at all.** Compressing vapor from condenser pressure back to boiler pressure would consume a large fraction of the turbine output, as a gas turbine's compressor does. Condensing first and then pumping a liquid moves the compression into the cheap regime. That asymmetry is what the back work ratio measures.

### 3.3 Energy equations

All four follow from the steady-flow energy equation applied to one component at a time, per kilogram of steam, with kinetic and potential energy neglected. *(Capote & Mandawe p. 372; Mallare Deck 1, slide 53)*

> [!info] Heat added in the boiler
> Formula: $Q_A = h_1 - h_4$ (kJ/kg), or $\dot Q_A = \dot m(h_1 - h_4)$ (kW)
> where $\dot m$ is the mass flow rate of steam, kg/s.

> [!info] Heat rejected in the condenser
> Formula: $Q_R = h_2 - h_3$ (kJ/kg), or $\dot Q_R = \dot m(h_2 - h_3)$ (kW)

> [!info] Turbine work
> Formula: $W_t = h_1 - h_2$ (kJ/kg), or $\dot W_t = \dot m(h_1 - h_2)$ (kW)
>
> If the change in kinetic energy is not negligible:
> $W_t = (h_1 - h_2) + \dfrac{V_1^2 - V_2^2}{2000}$ (kJ/kg, with $V$ in m/s)
>
> Actual turbine work: $W_{ta} = e_t\,W_t$, where $e_t$ is the turbine efficiency.
> *(Capote & Mandawe p. 372)*

> [!info] Pump work
> Exact: $W_p = h_4 - h_3$ (kJ/kg)
> Approximate: $W_p = v_{f3}(P_4 - P_3)$ (kJ/kg, with $v$ in m³/kg and $P$ in kPa)
>
> Actual pump work: $W_{pa} = W_p/e_p$, where $e_p$ is the pump efficiency.
> *(Capote & Mandawe p. 372)*

> [!info] Net cycle work
> Formula: $W_{\text{net}} = W_t - W_p = Q_A - Q_R$
> Equivalently: $W_{\text{net}} = h_1 - h_2 - W_p$

> [!info] Cycle thermal efficiency
> Formula: $e_{th} = \dfrac{W_{\text{net}}}{Q_A} = \dfrac{h_1 - h_2 - W_p}{h_1 - h_3 - W_p}$
>
> The denominator follows from $h_4 = h_3 + W_p$, so $Q_A = h_1 - h_4 = h_1 - h_3 - W_p$.
> *(Capote & Mandawe p. 372)*

**The first law gives a free check on every problem.** Over a complete cycle the net heat equals the net work, so $W_{\text{net}}$ computed as $W_t - W_p$ must equal $Q_A - Q_R$. If the two disagree, a state or (later) a mass fraction is wrong.

### 3.4 Performance measures

> [!info] Back work ratio (BWR) and work ratio (WR)
> **Back work ratio** is the fraction of turbine work consumed by the feed pump; for Rankine cycles it is usually below 1 to 2 %. **Work ratio** is the fraction of turbine work delivered as net work.
>
> Formula: $BWR = \dfrac{W_p}{W_t}$, $\quad WR = \dfrac{W_{\text{net}}}{W_t} = 1 - BWR$
> Units: dimensionless
> *(Mallare Deck 1, slide 54)*

> [!info] Steam rate (specific steam consumption)
> **Steam rate** is the mass of steam that must circulate to deliver one kilowatt-hour of net work. For an ideal cycle it is the **ideal steam rate**.
>
> Formula: $SR = \dfrac{3600}{W_{\text{net}}}$ (kg/kWh, with $W_{\text{net}}$ in kJ/kg); $\ SR = \dfrac{2545}{W_{\text{net}}}$ (lbm/hp·h, with $W_{\text{net}}$ in Btu/lbm)
> *(Capote & Mandawe p. 373; Mallare Deck 1, slide 54)*

> [!info] Heat rate
> **Heat rate** is the heat input needed per kilowatt-hour of net output; lower is better.
>
> Formula: $HR = \dfrac{3600}{e_{th}}$ (kJ/kWh), or $\dfrac{3412}{e_{th}}$ (Btu/kWh), with $e_{th}$ as a decimal
> *(Mallare Deck 1, slide 54)*

> [!info] Second-law efficiency
> The ratio of the actual cycle efficiency to the Carnot efficiency between the highest cycle temperature and the condenser temperature.
>
> Formula: $\eta_{II} = \dfrac{e_{th}}{\eta_C} = \dfrac{e_{th}}{1 - T_L/T_H}$
> *(Mallare Deck 1, slide 54)*

> [!info] Rankine engine efficiency
> The **Rankine engine** is the ideal engine (the turbine alone, without the pump). Its thermal efficiency charges it with the heat needed to raise feedwater from saturated liquid at the exhaust pressure to the throttle state, with pump work neglected:
>
> Formula: $e_e = \dfrac{W_t}{h_1 - h_{f2}}$, where $h_{f2}$ is $h_f$ at the exhaust (condenser) pressure
>
> With reheat, the chargeable heat includes the reheat: $e_e = \dfrac{W_t}{(h_1 - h_{f}) + Q_{RH}}$. With regeneration, the feedwater enthalpy used is $h_f$ leaving the last heater.
>
> Example: The lesson problems ask for both the cycle efficiency $e_c$ and the engine efficiency $e_e$. For an ideal cycle the two differ only by the pump work, so they come out within a few tenths of a percent.[^ee-def]

> [!note] "Engine efficiency" has a second meaning
> For a real turbine or engine, **engine efficiency** also denotes the actual work divided by the ideal (isentropic) work between the same pressures, $W_{\text{actual}}/(h_1 - h_{2s})$. That usage belongs to prime-mover testing and is treated in [[Steam Prime Movers (Nozzles, Turbines and Engines)]]. In an all-ideal cycle problem it would be 100 %, so the ideal-cycle problems below use the Rankine engine thermal efficiency.

### 3.5 Cycle areas on the P–v and T–s diagrams

*(Mallare Deck 1, slides 36 and 37)*

On a **P–v diagram**, the area enclosed by the cycle path is the net work, $W_{\text{net}} = \oint P\,dV$. On a **T–s diagram**, the enclosed area is the net heat, $Q_{\text{net}} = \oint T\,ds$. The first law makes the two equal for a complete cycle.

![[2.3-07-rankine-heat-and-work-on-ts.jpeg|400]]
*Ideal Rankine cycle on the T–s diagram with heat in, heat out, turbine work and pump work marked. Mallare Deck 1, slide 37.*

The four processes on the two diagrams:

| Process | P–v diagram | T–s diagram |
|---|---|---|
| 1–2 turbine | curve down and to the right | vertical line down, usually ending just inside the dome |
| 2–3 condenser | horizontal line to the left, to $v_f$ | horizontal line to the left, ending on the saturated-liquid line |
| 3–4 pump | tiny, nearly vertical line at the far left ($\Delta v \approx 0$) | very short vertical line up from the saturated-liquid line |
| 4–1 boiler | horizontal line to the right across the dome | follows the isobar: up to $T_{\text{sat}}$, across the dome, then up into the superheated region |

**Tracing the T–s diagram** *(Mallare Deck 1, slide 56)*: state 1 at the top, usually right of the dome (superheated) or on the saturated-vapor line; a straight vertical drop into the dome to state 2; a horizontal line left to the saturated-liquid line at state 3; a very short vertical rise to state 4 (states 3 and 4 almost coincide); then along the constant-pressure line up, across and out of the dome back to state 1.

Sketching this by hand before computing anything takes two minutes and is the cheapest protection against placing a state on the wrong pressure line.

![[2.3-08-water-ts-chart.jpeg|520]]
*T–s chart for water with isobars (MPa) and lines of constant enthalpy (kJ/kg); the blue curve is the vapor dome. Mallare Deck 1, slide 36.*

### 3.6 Worked Problem 1: simple Rankine cycle

> [!example] Problem 1
> A turbine receives steam at 10.0 MPa, 600 °C and exhausts it at 0.2 MPa. Draw a schematic diagram and plot the condition of the steam in the T–s diagram. Also determine:
> a. enthalpies at all points, kJ/kg
> b. $Q_A$ and $Q_R$, kcal/kg
> c. $W_P$ and $W_T$, Btu/lbm
> d. net cycle work, ft·lbf/lbm
> e. thermal efficiency of the Rankine cycle and of the Rankine engine, %; and the second-law efficiency
> *(Agulan L1.0 PS, problem 1; Mallare Deck 1, slide 118)*

![[2.3-09-problem1-sketch.jpeg|520]]
*T–s diagram and schematic for Problem 1. Mallare Deck 1, slide 119.*

**Conversions used:** 1 kcal = 4.1868 kJ; 1 Btu/lbm = 2.326 kJ/kg; 1 Btu = 778.17 ft·lbf.

**State 1: turbine inlet.** $P_1 = 10$ MPa, $T_1 = 600$ °C. $T_{\text{sat}}$ at 10 MPa is 311.0 °C, so superheated (Move 1). From the superheated table, on the grid:

$h_1 = 3625.8$ kJ/kg
$s_1 = 6.9045$ kJ/kg·K

**State 2: turbine exit.** $P_2 = 0.2$ MPa, $s_2 = s_1 = 6.9045$ kJ/kg·K (Move 2). Saturation row at 200 kPa:

| $P$ (kPa) | $T_{\text{sat}}$ (°C) | $v_f$ (m³/kg) | $h_f$ | $h_{fg}$ | $h_g$ | $s_f$ | $s_{fg}$ | $s_g$ |
|---|---|---|---|---|---|---|---|---|
| 200 | 120.21 | 0.001061 | 504.68 | 2201.56 | 2706.24 | 1.5301 | 5.5968 | 7.1269 |

Test: $s_2 = 6.9045 < s_g = 7.1269$, so state 2 is a wet mixture.

$x_2 = \dfrac{s_2 - s_f}{s_{fg}}$
$x_2 = \dfrac{6.9045 - 1.5301}{5.5968}$
$x_2 = 0.9603$

$h_2 = h_f + x_2 h_{fg}$
$h_2 = 504.68 + (0.9603)(2201.56)$
$h_2 = 2618.8$ kJ/kg

**State 3: condenser exit.** Saturated liquid at 0.2 MPa (Move 3):

$h_3 = h_f = 504.68$ kJ/kg
$v_3 = v_f = 0.001061$ m³/kg

**State 4: pump exit.** $P_4 = 10$ MPa (Move 4):

$W_P = v_3(P_4 - P_3)$
$W_P = (0.001061\ \text{m}^3/\text{kg})(10\,000 - 200)\ \text{kPa}$
$W_P = 10.40$ kJ/kg

$h_4 = h_3 + W_P$
$h_4 = 504.68 + 10.40$
$h_4 = 515.08$ kJ/kg

**a. Enthalpies**

| State | $h$ (kJ/kg) |
|---|---|
| 1 | 3625.8 |
| 2 | 2618.8 |
| 3 | 504.68 |
| 4 | 515.08 |

**b. Heat added and rejected**

$Q_A = h_1 - h_4$
$Q_A = 3625.8 - 515.08$
$Q_A = 3110.7$ kJ/kg
$Q_A = \dfrac{3110.7\ \text{kJ/kg}}{4.1868\ \text{kJ/kcal}} = 743.0$ kcal/kg

$Q_R = h_2 - h_3$
$Q_R = 2618.8 - 504.68$
$Q_R = 2114.1$ kJ/kg
$Q_R = \dfrac{2114.1}{4.1868} = 504.9$ kcal/kg

**c. Pump and turbine work**

$W_T = h_1 - h_2$
$W_T = 3625.8 - 2618.8$
$W_T = 1007.0$ kJ/kg
$W_T = \dfrac{1007.0\ \text{kJ/kg}}{2.326\ \text{kJ/kg per Btu/lbm}} = 433.0$ Btu/lbm

$W_P = \dfrac{10.40}{2.326} = 4.47$ Btu/lbm

**d. Net cycle work**

$W_{\text{net}} = W_T - W_P$
$W_{\text{net}} = 1007.0 - 10.40$
$W_{\text{net}} = 996.6$ kJ/kg

Check: $Q_A - Q_R = 3110.7 - 2114.1 = 996.6$ kJ/kg. Agrees.

$W_{\text{net}} = \dfrac{996.6}{2.326} = 428.5$ Btu/lbm
$W_{\text{net}} = (428.5\ \text{Btu/lbm})(778.17\ \text{ft·lbf/Btu})$
$W_{\text{net}} = 333{,}430$ ft·lbf/lbm

**e. Efficiencies**

Cycle:
$e_c = \dfrac{W_{\text{net}}}{Q_A}$
$e_c = \dfrac{996.6}{3110.7}$
$e_c = 0.3204$

Rankine engine:
$e_e = \dfrac{W_T}{h_1 - h_{f2}}$
$e_e = \dfrac{1007.0}{3625.8 - 504.68}$
$e_e = 0.3227$

Second law, with $T_H = 600 + 273.15 = 873.15$ K and $T_L = 120.21 + 273.15 = 393.36$ K:
$\eta_C = 1 - \dfrac{393.36}{873.15} = 0.5495$
$\eta_{II} = \dfrac{0.3204}{0.5495} = 0.5831$

Also: $SR = 3600/996.6 = 3.612$ kg/kWh; $BWR = 10.40/1007.0 = 1.03$ %; $HR = 3600/0.3204 = 11\,236$ kJ/kWh.

> [!success] Answers, Problem 1
> $\boxed{h_1 = 3625.8,\ h_2 = 2618.8,\ h_3 = 504.68,\ h_4 = 515.08\ \text{kJ/kg}}$
> $\boxed{Q_A = 743.0\ \text{kcal/kg},\ Q_R = 504.9\ \text{kcal/kg}}$
> $\boxed{W_T = 433.0\ \text{Btu/lbm},\ W_P = 4.47\ \text{Btu/lbm}}$
> $\boxed{W_{\text{net}} = 333{,}430\ \text{ft·lbf/lbm}}$
> $\boxed{e_c = 32.04\ \%,\ e_e = 32.27\ \%,\ \eta_{II} = 58.31\ \%}$

**Notes on this solution.**
- **Unit switching.** Part (d) is in Btu and ft·lbf and part (e) returns to kJ. Never divide a Btu/lbm work by a kJ/kg heat.
- **Exhaust quality** $x_2 = 0.960$: about 4 % moisture, acceptable. The usual limit for blade erosion is about 10 to 12 % moisture ($x \ge 0.88$ to $0.90$). Problem 3 below, with a 10 kPa condenser and no reheat, reaches 20 % moisture.
- **The condenser pressure is high.** 0.2 MPa is above atmospheric; utility condensers run at 5 to 15 kPa. The high back pressure is what keeps this exhaust dry, and it is also why the efficiency is only 32 %.

### 3.7 The actual cycle: turbine and pump irreversibility

Real turbines and pumps are not isentropic. With the efficiencies of Section 1.5, the actual work and states follow:

$W_{T,a} = e_t(h_1 - h_{2s})$, $\quad h_{2a} = h_1 - W_{T,a}$
$W_{P,a} = \dfrac{v_3(P_4 - P_3)}{e_p}$, $\quad h_{4a} = h_3 + W_{P,a}$

and then $Q_A = h_1 - h_{4a}$, $Q_R = h_{2a} - h_3$, $W_{\text{net}} = W_{T,a} - W_{P,a}$ as before.

> [!example] Board-type example: Problem 1 with real machines
> Repeat Problem 1 with a turbine efficiency of 85 % and a pump efficiency of 80 %. Find the actual exhaust state, the net work and the thermal efficiency.

$W_{T,a} = e_t(h_1 - h_{2s})$
$W_{T,a} = (0.85)(1007.0)$
$W_{T,a} = 856.0$ kJ/kg

$h_{2a} = h_1 - W_{T,a}$
$h_{2a} = 3625.8 - 856.0$
$h_{2a} = 2769.8$ kJ/kg

At 0.2 MPa, $h_g = 2706.24$ kJ/kg, so $h_{2a} > h_g$: **the actual exhaust is superheated**. From the 0.2 MPa superheated table, 150 °C has $h = 2769.1$ and 200 °C has $h = 2870.8$:

$f = \dfrac{2769.8 - 2769.1}{2870.8 - 2769.1} = 0.007$
$T_{2a} = 150 + 0.007(50) = 150.3$ °C

$W_{P,a} = \dfrac{W_{P,s}}{e_p}$
$W_{P,a} = \dfrac{10.40}{0.80}$
$W_{P,a} = 13.00$ kJ/kg

$h_{4a} = 504.68 + 13.00 = 517.68$ kJ/kg

$Q_A = 3625.8 - 517.68 = 3108.1$ kJ/kg
$W_{\text{net}} = 856.0 - 13.00 = 843.0$ kJ/kg

$e_{th} = \dfrac{843.0}{3108.1}$
$e_{th} = 0.2712$

Check: $Q_R = h_{2a} - h_3 = 2769.8 - 504.68 = 2265.1$ kJ/kg, and $Q_A - Q_R = 843.0$ kJ/kg. Agrees.

> [!success] Answer
> $\boxed{T_{2a} \approx 150\ ^\circ\text{C (superheated)},\quad W_{\text{net}} = 843.0\ \text{kJ/kg},\quad e_{th} = 27.1\ \%}$
> Turbine irreversibility cost about 5 percentage points of efficiency and left the exhaust drier than the ideal expansion.

### 3.8 How the operating conditions move efficiency and exhaust quality

The Rankine efficiency rises whenever the **average temperature of heat addition rises** or the **temperature of heat rejection falls**. The three levers, computed for an ideal cycle about a base case of 10 MPa, 500 °C, 10 kPa:

**Lowering the condenser pressure** (10 MPa, 500 °C):

| Condenser pressure (kPa) | 100 | 50 | 20 | 10 | 5 |
|---|---|---|---|---|---|
| $e_{th}$ (%) | 33.0 | 35.4 | 38.3 | 40.2 | 41.9 |
| Exhaust $x$ | 0.875 | 0.847 | 0.815 | 0.793 | 0.773 |

**Raising the superheat temperature** (10 MPa, 10 kPa):

| Turbine inlet temperature (°C) | 400 | 500 | 600 |
|---|---|---|---|
| $e_{th}$ (%) | 38.7 | 40.2 | 41.7 |
| Exhaust $x$ | 0.742 | 0.793 | 0.834 |

**Raising the boiler pressure** (500 °C, 10 kPa):

| Boiler pressure (MPa) | 5 | 10 | 15 | 20 |
|---|---|---|---|---|
| $e_{th}$ (%) | 37.7 | 40.2 | 41.4 | 42.1 |
| Exhaust $x$ | 0.844 | 0.793 | 0.760 | 0.733 |

Read the tables together. **Lower condenser pressure** and **higher boiler pressure** both raise efficiency, and both push the exhaust wetter. **Superheating** is the only one of the three that raises efficiency *and* dries the exhaust, but it is capped by metallurgy (roughly 600 to 620 °C for conventional steels). The condenser pressure is capped by the cooling-water temperature: 5 kPa corresponds to $T_{\text{sat}} = 32.9$ °C, and the cooling water must be colder than that. The conflict between efficiency and exhaust moisture is exactly what reheat resolves.

> [!info] Supercritical Rankine cycle
> A **supercritical** cycle operates at a boiler pressure above the critical pressure of water (22.06 MPa). There is no boiling plateau: the water heats continuously from liquid-like to vapor-like states, which raises the average heat-addition temperature. With 25 MPa, 600 °C and a 10 kPa condenser, the ideal efficiency is about **44.4 %** with exhaust quality 0.762, which still needs reheat in practice. Supercritical boilers are **once-through** units (no drum), since there is no separation of steam and water to perform.

---

## 4. The reheat cycle

> [!tip] Quick fact
> **Primary purpose of reheat:** dry the turbine exhaust (keep moisture below 10 to 12 % to prevent blade erosion). Higher net work and thermal efficiency are secondary gains.

### 4.1 What problem reheat solves

Section 3.8 showed the conflict: raising boiler pressure or lowering condenser pressure improves efficiency but drives the turbine exhaust deeper into the wet region. Wet steam in a turbine is a mechanical problem. Water droplets moving at blade speed **erode** the leading and trailing edges of the last-stage blades, and moisture also lowers stage efficiency. The usual working limit is about 10 to 12 % moisture at exhaust.

> [!info] Reheat cycle
> In a **reheat cycle** the steam is withdrawn from the turbine after partial expansion, returned to the steam generator, **re-superheated at constant pressure** in a reheater, and returned to the turbine to finish expanding.
>
> **Primary purpose:** to raise the quality (reduce the moisture) of the steam at the turbine exhaust, limiting it to about 10 or 12 %.[^erosion]
> **Secondary purpose:** to increase the net work and, generally, the thermal efficiency.
>
> Steam is usually withdrawn for reheating a few degrees before it reaches the saturation line, that is, while it is still slightly superheated.
> *(Agulan L1.0 PS, p. 5; Capote & Mandawe p. 373; Mallare Deck 1, slide 58)*

Because the second expansion starts much further to the right on the T–s diagram, it ends at higher quality even though it ends at the same condenser pressure. The efficiency effect is secondary and depends on the reheat pressure: reheat adds heat at a somewhat lower average temperature than the primary superheat, and choosing the reheat pressure too low can reduce efficiency. The reliable gains are **dryness at exhaust and extra net work** per kilogram.

![[2.3-33-capote-reheat-plant-and-ts.png|520]]
*Reheat cycle plant layout and T–s diagram. Capote & Mandawe p. 373.*

![[2.3-11-reheat-schematic.jpeg|360]] ![[2.3-10-reheat-ts.jpeg|360]]
*Reheat cycle schematic (high- and low-pressure turbines, reheat section of the steam generator) and its T–s diagram. Mallare Deck 1, slide 58.*

### 4.2 Processes

With one stage of reheating *(Agulan L1.0 PS, p. 5; Capote & Mandawe p. 374)*:

| Process | Device | Idealization |
|---|---|---|
| 1–2 | High-pressure turbine | partial isentropic expansion, $s = C$ |
| 2–3 | Reheater | constant-pressure re-superheating, $P = C$ |
| 3–4 | Low-pressure turbine | complete isentropic expansion, $s = C$ |
| 4–5 | Condenser | constant-pressure heat rejection, $P = C$ |
| 5–6 | Pump | adiabatic (isentropic) pumping |
| 6–1 | Boiler | constant-pressure heat addition, $P = C$ |

### 4.3 Energy equations

*(Capote & Mandawe pp. 374 to 375; Mallare Deck 1, slide 58)*

> [!info] Reheat cycle relations
> Heat added in the boiler: $Q_A = h_1 - h_6$
> Heat added in the reheater: $Q_{RH} = h_3 - h_2$
> Total heat added: $Q_{\text{total}} = Q_A + Q_{RH} = (h_1 - h_6) + (h_3 - h_2)$
> Heat rejected: $Q_R = h_4 - h_5$
> Turbine work: $W_t = (h_1 - h_2) + (h_3 - h_4)$
> Pump work: $W_p = h_6 - h_5 \approx v_{f5}(P_6 - P_5)$
> Net work: $W_{\text{net}} = W_t - W_p = h_1 - h_2 + h_3 - h_4 - W_p$
> Thermal efficiency: $e_{th} = \dfrac{W_{\text{net}}}{Q_{\text{total}}}$
> Steam rate: $SR = \dfrac{3600}{W_{\text{net}}}$ kg/kWh
>
> Multiply each per-kilogram quantity by $\dot m$ (kg/s) for kW.

**The denominator trap.** Capote writes $Q_A$ for the boiler heat alone and $Q_{\text{total}}$ for boiler plus reheater; Mallare writes $q_A$ for the total. Whatever the symbol, the efficiency is always divided by **all** the heat added, boiler plus reheater.

### 4.4 Worked Problem 2: ideal reheat cycle

> [!example] Problem 2
> In an ideal reheat cycle, steam is generated at 6.30 MPa, 450 °C and partially expands to 0.84 MPa. At this point, the steam is withdrawn and passed through a reheater. It enters the turbine at 0.84 MPa and 480 °C. Complete expansion now occurs to the condenser pressure of 0.02 MPa. Find:
> a. enthalpies
> b. total heat added and rejected
> c. total turbine work and pump work
> d. net cycle work
> e. cycle efficiency and engine efficiency (and the second-law efficiency)
> *(Agulan L1.0 PS, problem 2; Mallare Deck 1, slide 122)*

![[2.3-16-problem2-sketch.jpeg|520]]
*T–s diagram and schematic for Problem 2. Mallare Deck 1, slide 123.*

**State 1: HP turbine inlet.** $P_1 = 6.3$ MPa, $T_1 = 450$ °C. The 6.3 MPa table does not exist; interpolate between the 6 MPa and 7 MPa tables at 450 °C:

| $P$ (MPa) | $T$ (°C) | $h$ (kJ/kg) | $s$ (kJ/kg·K) |
|---|---|---|---|
| 6.0 | 450 | 3302.8 | 6.7216 |
| **6.3** | 450 | **3298.4** | **6.6957** |
| 7.0 | 450 | 3288.2 | 6.6351 |

$f = \dfrac{6.3 - 6.0}{7.0 - 6.0} = 0.300$
$h_1 = 3302.8 + 0.300(3288.2 - 3302.8) = 3298.4$ kJ/kg
$s_1 = 6.7216 + 0.300(6.6351 - 6.7216) = 6.6957$ kJ/kg·K

**State 2: HP turbine exit.** $P_2 = 0.84$ MPa, $s_2 = s_1 = 6.6957$. First the test against $s_g$ at 0.84 MPa, from the saturation table:

| $P$ (kPa) | $T_{\text{sat}}$ (°C) | $h_g$ | $s_g$ |
|---|---|---|---|
| 800 | 170.41 | 2768.30 | 6.6615 |
| **840** | **172.43** | **2770.27** | **6.6449** |
| 850 | 172.94 | 2770.76 | 6.6408 |

$f = \dfrac{840 - 800}{850 - 800} = 0.800$

$s_2 = 6.6957 > s_g = 6.6449$: **state 2 is superheated**, and the quality formula does not apply. Interpolate on $s$ in each bracketing pressure table, then in pressure.

At 0.8 MPa, between the Sat. row and 200 °C:

| $T$ (°C) | $h$ | $s$ |
|---|---|---|
| Sat. (170.41) | 2768.30 | 6.6615 |
| 200 | 2839.8 | 6.8176 |

$f = \dfrac{6.6957 - 6.6615}{6.8176 - 6.6615} = 0.2191$
$h = 2768.30 + 0.2191(2839.8 - 2768.30) = 2783.97$ kJ/kg
$T = 170.41 + 0.2191(200 - 170.41) = 176.9$ °C

At 1.0 MPa, between 200 °C and 250 °C:

| $T$ (°C) | $h$ | $s$ |
|---|---|---|
| 200 | 2828.3 | 6.6955 |
| 250 | 2943.2 | 6.9266 |

$f = \dfrac{6.6957 - 6.6955}{6.9266 - 6.6955} = 0.0009$
$h = 2828.3 + 0.0009(2943.2 - 2828.3) = 2828.4$ kJ/kg
$T = 200.0$ °C

In pressure, $f = \dfrac{0.84 - 0.80}{1.00 - 0.80} = 0.200$:

$h_2 = 2783.97 + 0.200(2828.4 - 2783.97)$
$h_2 = 2792.8$ kJ/kg (at about 181.5 °C)

**State 3: reheater exit.** $P_3 = 0.84$ MPa, $T_3 = 480$ °C. Double interpolation: in temperature at each pressure ($f_T = (480 - 400)/(500 - 400) = 0.800$), then in pressure ($f_P = 0.200$):

| $P$ (MPa) | $h$ at 400 °C | $h$ at 500 °C | $h$ at 480 °C | $s$ at 400 °C | $s$ at 500 °C | $s$ at 480 °C |
|---|---|---|---|---|---|---|
| 0.8 | 3267.6 | 3481.2 | 3438.48 | 7.5733 | 7.8690 | 7.8099 |
| 1.0 | 3264.4 | 3479.0 | 3436.08 | 7.4668 | 7.7640 | 7.7046 |

$h_3 = 3438.48 + 0.200(3436.08 - 3438.48) = 3438.0$ kJ/kg
$s_3 = 7.8099 + 0.200(7.7046 - 7.8099) = 7.7888$ kJ/kg·K

**State 4: LP turbine exit.** $P_4 = 20$ kPa, $s_4 = s_3 = 7.7888$. Saturation row at 20 kPa:

| $P$ (kPa) | $T_{\text{sat}}$ (°C) | $v_f$ | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ | $s_g$ |
|---|---|---|---|---|---|---|---|
| 20 | 60.06 | 0.001017 | 251.40 | 2357.55 | 0.8320 | 7.0753 | 7.9072 |

$s_4 < s_g$: wet.
$x_4 = \dfrac{7.7888 - 0.8320}{7.0753} = 0.9833$
$h_4 = 251.40 + (0.9833)(2357.55) = 2569.5$ kJ/kg

**State 5: condenser exit.** $h_5 = h_f = 251.40$ kJ/kg, $v_5 = 0.001017$ m³/kg.

**State 6: pump exit.**
$W_P = v_5(P_6 - P_5)$
$W_P = (0.001017)(6300 - 20)$
$W_P = 6.39$ kJ/kg
$h_6 = 251.40 + 6.39 = 257.79$ kJ/kg

**a. Enthalpies**

| State | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| $h$ (kJ/kg) | 3298.4 | 2792.8 | 3438.0 | 2569.5 | 251.40 | 257.79 |

**b. Total heat added and rejected**

$Q_A = h_1 - h_6 = 3298.4 - 257.79 = 3040.6$ kJ/kg
$Q_{RH} = h_3 - h_2 = 3438.0 - 2792.8 = 645.2$ kJ/kg
$Q_{\text{total}} = 3040.6 + 645.2 = 3685.8$ kJ/kg

$Q_R = h_4 - h_5 = 2569.5 - 251.40 = 2318.1$ kJ/kg

**c. Turbine and pump work**

$W_{T,HP} = h_1 - h_2 = 3298.4 - 2792.8 = 505.6$ kJ/kg
$W_{T,LP} = h_3 - h_4 = 3438.0 - 2569.5 = 868.5$ kJ/kg
$W_T = 505.6 + 868.5 = 1374.1$ kJ/kg
$W_P = 6.39$ kJ/kg

**d. Net work**

$W_{\text{net}} = 1374.1 - 6.39 = 1367.7$ kJ/kg
Check: $Q_{\text{total}} - Q_R = 3685.8 - 2318.1 = 1367.7$ kJ/kg. Agrees.

**e. Efficiencies**

$e_c = \dfrac{W_{\text{net}}}{Q_{\text{total}}} = \dfrac{1367.7}{3685.8} = 0.3711$

$e_e = \dfrac{W_T}{(h_1 - h_{f5}) + Q_{RH}}$
$e_e = \dfrac{1374.1}{(3298.4 - 251.40) + 645.2}$
$e_e = \dfrac{1374.1}{3692.2} = 0.3722$

Carnot, with $T_H = T_3 = 480$ °C $= 753.15$ K (the highest temperature in the cycle) and $T_L = 60.06$ °C $= 333.21$ K:
$\eta_C = 1 - \dfrac{333.21}{753.15} = 0.5576$
$\eta_{II} = \dfrac{0.3711}{0.5576} = 0.6655$

$SR = \dfrac{3600}{1367.7} = 2.632$ kg/kWh

> [!success] Answers, Problem 2
> $\boxed{Q_{\text{total}} = 3685.8\ \text{kJ/kg},\quad Q_R = 2318.1\ \text{kJ/kg}}$
> $\boxed{W_T = 1374.1\ \text{kJ/kg},\quad W_P = 6.39\ \text{kJ/kg},\quad W_{\text{net}} = 1367.7\ \text{kJ/kg}}$
> $\boxed{e_c = 37.11\ \%,\quad e_e = 37.22\ \%,\quad \eta_{II} = 66.55\ \%}$[^p2]

**Notes on this solution.**
- **State 2 is the teaching point.** Assuming a wet mixture at 0.84 MPa would give $x_2 = (6.6957 - 2.0659)/4.5790 = 1.011$, and a quality above one is the warning. Test $s$ against $s_g$ first, every time.
- **Most of the work comes after the reheater**: 868.5 kJ/kg in the LP turbine against 505.6 in the HP turbine.
- **Exhaust quality** $x_4 = 0.983$, under 2 % moisture, with the condenser at 20 kPa. Compare Problem 3, where a 10 kPa condenser without reheat reaches $x = 0.804$.
- **$T_H$ for the Carnot benchmark** is the reheater exit (480 °C), because it is higher than the main steam (450 °C). Check which is higher in every problem.

---

## 5. The regenerative cycle and the open feedwater heater

### 5.1 What problem regeneration solves

A different defect, visible on the same T–s diagram. The feedwater leaves the pump subcooled, far below saturation temperature, so the boiler spends the first part of its duty raising that water from condenser temperature to $T_{\text{sat}}$ before boiling starts. That heat enters at low temperature and drags the average heat-addition temperature down.

> [!info] Regenerative cycle
> In a **regenerative cycle**, part of the throttle steam is **extracted (bled)** from the turbine after partial expansion and used to heat the feedwater before it enters the boiler. The extraction points are usually near the saturation state.
>
> More than half of the heat added in the boiler is ordinarily rejected in the condenser; regeneration returns part of that otherwise-wasted energy to the feedwater.
>
> **Effects of regenerative feedwater heating:**
> 1. Increase in thermal efficiency.
> 2. Decrease in the moisture handled in the later stages of expansion (less steam reaches the low-pressure end).[^regen-moisture]
>
> The bled steam may go to an **open heater**, where it mixes directly with the feedwater, or to a **closed heater**, a shell-and-tube exchanger (Section 7).
> *(Agulan L1.0 PS, p. 6; Capote & Mandawe p. 375; Mallare Deck 1, slide 59)*

**The apparent paradox.** Bleeding steam removes it from the turbine before it has done all its work, so net work per kilogram of boiler steam falls. But the heat input falls proportionally more, because the boiler no longer supplies the low-temperature portion of the feedwater heating. The ratio $W_{\text{net}}/Q_A$ therefore rises. **Regeneration always lowers net work per kilogram and raises efficiency**; modern plants use six to eight heaters.

![[2.3-34-capote-regenerative-plant-and-ts.png|520]]
*Regenerative cycle with one open heater and two pumps, and its T–s diagram.[^capote-qr] Capote & Mandawe p. 375.*

![[2.3-12-regenerative-schematic.jpeg|320]] ![[2.3-13-regenerative-ts.jpeg|360]]
*Regenerative cycle with one open feedwater heater, and its T–s diagram with the 1 kg, $m$ kg and $(1-m)$ kg flows marked. Mallare Deck 1, slide 59.*

### 5.2 Processes

With one open heater *(Capote & Mandawe p. 376)*:

| Process | Device | Idealization |
|---|---|---|
| 1–2 | Turbine, to the bleed point | partial isentropic expansion |
| 2–6 | Heater, bled-steam side | constant-pressure heat rejection (the bled steam condenses in the heater) |
| 2–3 | Turbine, bleed point to exhaust | complete isentropic expansion |
| 3–4 | Condenser | constant-pressure heat rejection |
| 4–5 | First (condensate) pump | adiabatic pumping |
| 5–6 | Heater, feedwater side | constant-pressure heat addition |
| 6–7 | Second (boiler feed) pump | adiabatic pumping |
| 7–1 | Boiler | constant-pressure heat addition |

### 5.3 The mass fraction, derived

This is the idea everything after it depends on.

**Set the basis.** Everything is per kilogram of steam leaving the boiler: 1 kg enters the turbine at state 1.

**Split at the bleed point.** A fraction $m$ is drawn off at state 2 and sent to the heater. The remainder, $(1 - m)$, continues through the turbine. From the bleed point to the heater, **every component sees $(1-m)$ kg**: the lower turbine stages, the condenser and the condensate pump.

**Rejoin at the heater.** The bled steam and the pumped condensate meet in the open heater and mix. In: $m$ kg of steam plus $(1-m)$ kg of liquid. Out: $1$ kg. Full flow is restored, as it must be for the boiler to receive its 1 kg again.

**Energy balance.** The heater is adiabatic, does no work, and runs at steady state, so enthalpy in equals enthalpy out:

$m\,h_2 + (1-m)\,h_5 = 1 \cdot h_6$
$m\,h_2 + h_5 - m\,h_5 = h_6$
$m(h_2 - h_5) = h_6 - h_5$

$$m = \frac{h_6 - h_5}{h_2 - h_5}$$

The numerator is the enthalpy rise the feedwater needs; the denominator is what each kilogram of bled steam can give up. Every mass-fraction formula in Sections 6 to 8 is this same balance applied to another heater, sometimes with a coefficient because the flow arriving at that heater is not 1 kg.

**The pressures must match.** An open heater is a direct-contact mixing chamber, and two streams can mix only at one pressure. The bleed pressure, the condensate-pump discharge and the heater outlet are therefore **one pressure**, which is why every open heater forces an extra pump after it: **$n$ open heaters need $n + 1$ pumps.**

**The heater outlet** is saturated liquid at the heater pressure (Move 3), which is the single lookup that makes the balance solvable.

**Sanity check.** $m$ must lie between 0 and 1, and for one heater it usually lands between 0.1 and 0.3. A negative $m$ means the heater-outlet enthalpy is below the pump-discharge enthalpy (wrong state); $m > 1$ usually means the bleed and outlet enthalpies have been swapped.

> [!info] Open feedwater heater (OFWH)
> A **direct-contact mixing chamber**: bled steam and subcooled feedwater mix directly.
>
> Requirement: both entering streams at the same pressure; the mixture ideally leaves as saturated liquid at that pressure.
> Pros and cons: simple, inexpensive, excellent heat transfer; but it needs a pump after every heater.
> Energy balance: $\sum \dot m_i h_i = \sum \dot m_e h_e$
>
> Example: The **deaerator** in a real plant is an open feedwater heater. Heating the feedwater to its boiling point drives dissolved oxygen and carbon dioxide out of solution, so the same vessel does regenerative heating and corrosion protection (Deaerator).
> *(Mallare Deck 1, slide 60)*

![[2.3-14-deaerator-ofwh-photo.jpeg|420]]
*Deaerators, the open feedwater heaters of a real plant. Mallare Deck 1, slide 60.*

### 5.4 Energy equations

Capote writes the regenerative relations with $m$ as the throttle-steam flow (kg/s) and $m_1$ as the extracted flow. Setting $m = 1$ gives the per-kilogram form. *(Capote & Mandawe pp. 376 to 377; Mallare Deck 1, slides 59, 63, 64)*

> [!info] Regenerative cycle relations (one open heater)
> Mass of extracted steam, from the heater balance:
> $m_1 h_2 + (m - m_1)h_5 = m\,h_6 \ \Rightarrow\ m_1 = \dfrac{m(h_6 - h_5)}{h_2 - h_5}$
>
> Heat added: $Q_A = m(h_1 - h_7)$
> Heat rejected: $Q_R = (m - m_1)(h_3 - h_4)$
> Turbine work: $W_t = m(h_1 - h_2) + (m - m_1)(h_2 - h_3)$
> Pump work, exact: $W_p = (m - m_1)(h_5 - h_4) + m(h_7 - h_6)$
> Pump work, approximate: $W_p = (m - m_1)v_{f4}(P_5 - P_4) + m\,v_{f6}(P_7 - P_6)$
> Net work: $W_{\text{net}} = W_t - W_p = Q_A - Q_R$
> Thermal efficiency: $e_{th} = W_{\text{net}}/Q_A$
> Steam rate: $SR = 3600/W_{\text{net}}$ (per kg of throttle steam)[^capote-pump]

**Where the mass fractions go, term by term.** $(h_1 - h_2)$ carries the full flow, because nothing has been bled yet. $(h_2 - h_3)$ carries $(m - m_1)$. The condensate pump carries $(m - m_1)$; the feed pump after the heater carries $m$. $Q_A$ carries $m$; $Q_R$ carries $(m - m_1)$. Getting one of these wrong is the most common way to fail a regenerative problem, and the first-law check $Q_A - Q_R = W_t - W_p$ catches it.

### 5.5 Worked Problem 3: one open feedwater heater

> [!example] Problem 3
> A Rankine steam power plant operates with one steam bleed for feedwater heating. Steam enters the turbine at 15 MPa and 600 °C. It is condensed at a pressure of 10 kPa. Steam is bled from the turbine at 1.2 MPa for feedwater heating; the rest is routed through the condenser. Draw the T–s diagram and schematic diagram. Find:
> a. enthalpy at all points
> b. mass of steam bled, $m$
> c. $Q_A$ and $Q_R$
> d. $W_T$, $W_P$, work ratio, $e_t$
> e. $e_e$ (and the second-law efficiency)
> *(Agulan L1.0 PS, problem 3; Mallare Deck 1, slide 126)*

![[2.3-17-problem3-sketch.jpeg|520]]
*T–s diagram and schematic for Problem 3. Mallare Deck 1, slide 127.*

States follow the numbering of Section 5.2 (1 turbine inlet, 2 bleed, 3 exhaust, 4 condenser exit, 5 condensate-pump exit, 6 heater exit, 7 feed-pump exit).

**State 1.** 15 MPa, 600 °C, on the grid:
$h_1 = 3583.3$ kJ/kg
$s_1 = 6.6797$ kJ/kg·K

**State 2: bleed point.** $P_2 = 1.2$ MPa, $s_2 = 6.6797$. At 1.2 MPa, $s_g = 6.5217$, so $s_2 > s_g$: superheated. From the 1.2 MPa superheated table:

| $T$ (°C) | $h$ | $s$ |
|---|---|---|
| 200 | 2816.1 | 6.5908 |
| **218.5** | **2860.3** | **6.6797** |
| 250 | 2935.7 | 6.8314 |

$f = \dfrac{6.6797 - 6.5908}{6.8314 - 6.5908} = 0.3695$
$h_2 = 2816.1 + 0.3695(2935.7 - 2816.1) = 2860.3$ kJ/kg
$T_2 = 200 + 0.3695(50) = 218.5$ °C

**State 3: turbine exhaust.** $P_3 = 10$ kPa, $s_3 = 6.6797$. At 10 kPa: $T_{\text{sat}} = 45.81$ °C, $v_f = 0.001010$, $h_f = 191.81$, $h_{fg} = 2392.07$, $s_f = 0.6492$, $s_{fg} = 7.4997$, $s_g = 8.1489$. Wet.
$x_3 = \dfrac{6.6797 - 0.6492}{7.4997} = 0.8041$
$h_3 = 191.81 + (0.8041)(2392.07) = 2115.3$ kJ/kg

**State 4: condenser exit.** $h_4 = 191.81$ kJ/kg, $v_4 = 0.001010$ m³/kg.

**State 5: condensate-pump exit (heater inlet).**
$W_{P1} = v_4(P_5 - P_4) = (0.001010)(1200 - 10) = 1.20$ kJ/kg
$h_5 = 191.81 + 1.20 = 193.01$ kJ/kg

**State 6: heater exit.** Saturated liquid at 1.2 MPa: $h_6 = 798.50$ kJ/kg, $v_6 = 0.001139$ m³/kg.

**State 7: feed-pump exit (boiler inlet).**
$W_{P2} = v_6(P_7 - P_6) = (0.001139)(15\,000 - 1200) = 15.72$ kJ/kg
$h_7 = 798.50 + 15.72 = 814.22$ kJ/kg

**a. Enthalpies**

| State | $h$ (kJ/kg) | Mass through it (per kg of throttle steam) |
|---|---|---|
| 1 | 3583.3 | 1 |
| 2 | 2860.3 | 1 arriving, $m$ bled |
| 3 | 2115.3 | $1 - m$ |
| 4 | 191.81 | $1 - m$ |
| 5 | 193.01 | $1 - m$ |
| 6 | 798.50 | 1 |
| 7 | 814.22 | 1 |

**b. Mass of steam bled**

$m\,h_2 + (1-m)h_5 = h_6$
$m = \dfrac{h_6 - h_5}{h_2 - h_5}$
$m = \dfrac{798.50 - 193.01}{2860.3 - 193.01}$
$m = \dfrac{605.49}{2667.29} = 0.2270$ kg per kg of throttle steam

**c. Heat added and rejected**

$Q_A = h_1 - h_7 = 3583.3 - 814.22 = 2769.1$ kJ/kg

$Q_R = (1 - m)(h_3 - h_4)$
$Q_R = (0.7730)(2115.3 - 191.81)$
$Q_R = 1486.8$ kJ/kg

**d. Work, work ratio, cycle efficiency**

$W_T = (h_1 - h_2) + (1 - m)(h_2 - h_3)$
$W_T = (3583.3 - 2860.3) + (0.7730)(2860.3 - 2115.3)$
$W_T = 723.0 + 575.9 = 1298.9$ kJ/kg

$W_P = (1 - m)W_{P1} + W_{P2}$
$W_P = (0.7730)(1.20) + 15.72$
$W_P = 16.65$ kJ/kg

$W_{\text{net}} = 1298.9 - 16.65 = 1282.3$ kJ/kg
Check: $Q_A - Q_R = 2769.1 - 1486.8 = 1282.3$ kJ/kg. Agrees.

$WR = \dfrac{W_{\text{net}}}{W_T} = \dfrac{1282.3}{1298.9} = 0.9872$

$e_t = \dfrac{W_{\text{net}}}{Q_A} = \dfrac{1282.3}{2769.1} = 0.4631$

**e. Engine and second-law efficiencies**

$e_e = \dfrac{W_T}{h_1 - h_{f6}} = \dfrac{1298.9}{3583.3 - 798.50} = \dfrac{1298.9}{2784.8} = 0.4664$

With $T_H = 873.15$ K and $T_L = 45.81 + 273.15 = 318.96$ K:
$\eta_C = 1 - \dfrac{318.96}{873.15} = 0.6347$
$\eta_{II} = \dfrac{0.4631}{0.6347} = 0.7296$

> [!success] Answers, Problem 3
> $\boxed{m = 0.2270\ \text{kg/kg},\quad Q_A = 2769.1\ \text{kJ/kg},\quad Q_R = 1486.8\ \text{kJ/kg}}$
> $\boxed{W_T = 1298.9\ \text{kJ/kg},\quad W_P = 16.65\ \text{kJ/kg},\quad WR = 0.987}$
> $\boxed{e_t = 46.31\ \%,\quad e_e = 46.64\ \%,\quad \eta_{II} = 72.96\ \%}$[^p3]

**Notes on this solution.**
- **Compare with the simple cycle at the same conditions** (15 MPa, 600 °C, 10 kPa, no bleed): 43.0 %. One open heater adds about 3.3 percentage points; each further heater adds less, which is why real plants stack six to eight.
- **The exhaust is still 20 % wet** ($x_3 = 0.804$). Regeneration does little for exhaust dryness at the condenser end; that is why reheat and regeneration appear together in every case of Section 8.

---

## 6. The reheat-regenerative cycle

> [!info] Reheat-regenerative cycle
> The reheat and regenerative cycles are combined to attain two objectives:
> 1. Further improvement in the overall thermal efficiency.
> 2. Further reduction of the moisture in the steam during the latter part of the expansion, which limits blade erosion.
>
> Reheat removes low-pressure blade erosion and adds work; regeneration raises the average heat-addition temperature. Virtually all modern large fossil-fuel and nuclear plants use both, with several heaters.
> *(Agulan L1.0 PS, p. 7; Capote & Mandawe p. 377; Mallare Deck 1, slide 62)*

![[2.3-35-capote-reheat-regenerative-plant-and-ts.png|520]]
*Reheat-regenerative plant with one open heater, the extraction taken before the reheater, and its T–s diagram. Capote & Mandawe p. 377.*

![[2.3-15-reheat-regenerative-ts.jpeg|360]]
*Reheat-regenerative cycle with one open heater on the T–s diagram: 1 kg through the boiler and HP turbine, $x$ kg bled, $(1-x)$ kg reheated and expanded to the condenser. Mallare Deck 1, slide 62.*

![[2.3-36-reheat-regenerative-plant-with-heater-train.png|520]]
*A utility reheat-regenerative plant: high- and low-pressure turbines, a reheat section, three closed heaters, and one open (deaerating) heater feeding the main boiler feed pump. Agulan L1.0, slide 31.*

### 6.1 Capote's formulation: extraction before the reheater

Capote's plant bleeds at state 2 in the high-pressure turbine, before the reheater. The numbering: 1 throttle; 2 extraction; 3 HP exit (reheater inlet); 4 reheater exit; 5 LP exhaust; 6 condenser exit; 7 first-pump exit; 8 heater exit; 9 feed-pump exit. *(Capote & Mandawe pp. 377 to 379)*

| Process | Idealization |
|---|---|
| 1–2 | partial isentropic expansion in the turbine |
| 2–3 | intermediate isentropic expansion in the turbine |
| 2–8 | constant-pressure heat rejection of the bled steam in the heater |
| 3–4 | constant-pressure re-superheating in the reheater |
| 4–5 | complete isentropic expansion in the turbine |
| 5–6 | constant-pressure heat rejection in the condenser |
| 6–7 | adiabatic pumping in the first pump |
| 7–8 | constant-pressure heat addition in the heater |
| 8–9 | adiabatic pumping in the second pump |
| 9–1 | constant-pressure heat addition in the boiler |

> [!info] Reheat-regenerative relations (Capote numbering, throttle flow $m$, extracted flow $m_1$)
> Mass of extracted steam: $m_1 h_2 + (m - m_1)h_7 = m\,h_8 \ \Rightarrow\ m_1 = \dfrac{m(h_8 - h_7)}{h_2 - h_7}$
> Heat added in the boiler: $Q_A = m(h_1 - h_9)$
> Heat added in the reheater: $Q_{RH} = (m - m_1)(h_4 - h_3)$
> Total heat added: $Q_{\text{total}} = Q_A + Q_{RH}$
> Heat rejected: $Q_R = (m - m_1)(h_5 - h_6)$
> Turbine work: $W_t = m(h_1 - h_2) + (m - m_1)(h_2 - h_3) + (m - m_1)(h_4 - h_5)$
> Pump work, exact: $W_p = (m - m_1)(h_7 - h_6) + m(h_9 - h_8)$
> Pump work, approximate: $W_p = (m - m_1)v_{f6}(P_7 - P_6) + m\,v_{f8}(P_9 - P_8)$[^capote-rr-pump]
> Net work: $W_{\text{net}} = W_t - W_p = Q_{\text{total}} - Q_R$
> Thermal efficiency: $e_{th} = W_{\text{net}}/Q_{\text{total}}$
> Steam rate: $SR = 3600/W_{\text{net}}$

This is the configuration Section 8 calls **Case 1**. Because the steam is bled before the reheater, the reheater carries only $(m - m_1)$, and so does its heat term.

> [!note] Actual efficiencies apply to every steam cycle
> For any of these cycles, actual turbine work is $W_{ta} = e_t W_t$ and actual pump work is $W_{pa} = W_p/e_p$ *(Capote & Mandawe p. 379)*. With multiple turbine sections, apply $e_t$ section by section, since each actual exit state sets the next section's inlet.

### 6.2 Worked Problem 4: reheat with one post-reheat extraction

> [!example] Problem 4
> Steam at 5 MPa and 365 °C enters a turbine and expands until it becomes saturated. The steam is withdrawn and reheated to 330 °C and 1.25 MPa. After expansion in the turbine to 130 °C, $m_1$ kg is extracted for feedwater heating. The remaining steam expands to the condenser pressure of 0.016 MPa. For 1 kg of steam, find $W_{\text{net}}$, $e_c$, $e_e$, the ideal steam rate (and the second-law efficiency).
> *(Agulan L1.0 PS, problem 4; Mallare Deck 1, slide 131)*

![[2.3-18-problem4-sketch.jpeg|520]]
*T–s diagram and schematic for Problem 4. Mallare Deck 1, slide 132.*

Numbering for this problem: 1 throttle; 2 HP exit (saturated vapor, to reheater); 3 reheater exit; 4 extraction; 5 LP exhaust; 6 condenser exit; 7 first-pump exit; 8 heater exit; 9 feed-pump exit.

**Reading "expansion to 130 °C".** The extraction feeds an open heater whose outlet is saturated liquid. Taking the extraction at the saturation pressure of 130 °C makes the heater discharge saturated liquid at exactly 130 °C, which is how the lesson solution reads it. So $P_4 = P_{\text{sat}}(130\ ^\circ\text{C}) = 270.26$ kPa.[^p4-130]

**State 1.** 5 MPa, 365 °C, between the 350 °C and 400 °C rows of the 5 MPa table:

| $T$ (°C) | $h$ | $s$ |
|---|---|---|
| 350 | 3069.3 | 6.4515 |
| **365** | **3107.5** | **6.5105** |
| 400 | 3196.6 | 6.6481 |

$f = \dfrac{365 - 350}{400 - 350} = 0.300$
$h_1 = 3069.3 + 0.300(3196.6 - 3069.3) = 3107.5$ kJ/kg
$s_1 = 6.4515 + 0.300(6.6481 - 6.4515) = 6.5105$ kJ/kg·K

**State 2: saturated vapor at 1.25 MPa.** From the saturation table between 1200 and 1300 kPa:

| $P$ (kPa) | $T_{\text{sat}}$ (°C) | $h_g$ | $s_g$ |
|---|---|---|---|
| 1200 | 187.96 | 2783.77 | 6.5217 |
| **1250** | **189.79** | **2785.13** | **6.5077** |
| 1300 | 191.61 | 2786.49 | 6.4936 |

$f = \dfrac{1250 - 1200}{1300 - 1200} = 0.500$
$h_2 = 2785.13$ kJ/kg

Consistency check: $s_1 = 6.5105$ and $s_g$ at 1.25 MPa is 6.5077, so an isentropic expansion from state 1 does reach the saturated-vapor line at essentially 1.25 MPa (exactly, at about 1.23 MPa). The problem statement is self-consistent.[^p4-s1]

**State 3: reheater exit.** 1.25 MPa, 330 °C. Double interpolation ($f_T = 0.600$, then $f_P = (1.25 - 1.2)/(1.4 - 1.2) = 0.250$):

| $P$ (MPa) | $h$ at 300 °C | $h$ at 350 °C | $h$ at 330 °C | $s$ at 300 °C | $s$ at 350 °C | $s$ at 330 °C |
|---|---|---|---|---|---|---|
| 1.2 | 3046.4 | 3154.1 | 3111.02 | 7.0336 | 7.2138 | 7.1417 |
| 1.4 | 3041.0 | 3150.1 | 3106.46 | 6.9553 | 7.1378 | 7.0648 |

$h_3 = 3111.02 + 0.250(3106.46 - 3111.02) = 3109.9$ kJ/kg
$s_3 = 7.1417 + 0.250(7.0648 - 7.1417) = 7.1225$ kJ/kg·K

**State 4: extraction.** $P_4 = 270.26$ kPa, $s_4 = 7.1225$. From the temperature table at 130 °C: $h_f = 546.39$, $v_f = 0.001070$, $h_g = 2720.09$, $s_g = 7.0264$. Since $s_4 > s_g$, state 4 is **superheated**.

There is no 270.26 kPa superheated table, and the state is wet at 0.2 MPa, so do not interpolate across the 0.2 and 0.3 MPa tables at constant $s$. Instead build the 150 °C row at 270.26 kPa (150 °C is superheated at both 0.2 and 0.3 MPa), with $f_P = (270.26 - 200)/(300 - 200) = 0.7026$:

| $P$ (MPa) | $h$ at 150 °C | $s$ at 150 °C |
|---|---|---|
| 0.2 | 2769.1 | 7.2809 |
| **0.27026** | **2763.55** | **7.1391** |
| 0.3 | 2761.2 | 7.0791 |

Then interpolate at 270.26 kPa between the Sat. row (130 °C) and 150 °C:

$f = \dfrac{7.1225 - 7.0264}{7.1391 - 7.0264} = 0.8527$
$h_4 = 2720.09 + 0.8527(2763.55 - 2720.09) = 2757.1$ kJ/kg
$T_4 = 130 + 0.8527(20) = 147.1$ °C

**State 5: LP exhaust.** $P_5 = 16$ kPa, between the 15 and 20 kPa rows ($f = 0.200$):

| $P$ (kPa) | $T_{\text{sat}}$ | $v_f$ | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ |
|---|---|---|---|---|---|---|
| 15 | 53.97 | 0.001014 | 225.94 | 2372.37 | 0.7548 | 7.2523 |
| **16** | **55.19** | **0.0010146** | **231.03** | **2369.41** | **0.7702** | **7.2169** |
| 20 | 60.06 | 0.001017 | 251.40 | 2357.55 | 0.8320 | 7.0753 |

$x_5 = \dfrac{7.1225 - 0.7702}{7.2169} = 0.8802$
$h_5 = 231.03 + (0.8802)(2369.41) = 2316.6$ kJ/kg

**State 6.** $h_6 = 231.03$ kJ/kg, $v_6 = 0.0010146$ m³/kg.

**State 7.** $W_{P1} = (0.0010146)(270.26 - 16) = 0.26$ kJ/kg; $h_7 = 231.29$ kJ/kg.

**State 8.** Saturated liquid at 130 °C: $h_8 = 546.39$ kJ/kg, $v_8 = 0.001070$ m³/kg.

**State 9.** $W_{P2} = (0.001070)(5000 - 270.26) = 5.06$ kJ/kg; $h_9 = 551.45$ kJ/kg.

**Extraction fraction**

$m_1 h_4 + (1 - m_1)h_7 = h_8$
$m_1 = \dfrac{h_8 - h_7}{h_4 - h_7}$
$m_1 = \dfrac{546.39 - 231.29}{2757.1 - 231.29}$
$m_1 = \dfrac{315.10}{2525.81} = 0.1248$ kg/kg

**Turbine work**

$W_T = (h_1 - h_2) + (h_3 - h_4) + (1 - m_1)(h_4 - h_5)$
$W_T = (3107.5 - 2785.1) + (3109.9 - 2757.1) + (0.8752)(2757.1 - 2316.6)$
$W_T = 322.4 + 352.8 + 385.5$
$W_T = 1060.7$ kJ/kg

**Pump work**

$W_P = (1 - m_1)W_{P1} + W_{P2}$
$W_P = (0.8752)(0.26) + 5.06$
$W_P = 5.29$ kJ/kg

**Heat added and rejected**

$Q_{\text{total}} = (h_1 - h_9) + (h_3 - h_2)$
$Q_{\text{total}} = (3107.5 - 551.45) + (3109.9 - 2785.1)$
$Q_{\text{total}} = 2556.1 + 324.8 = 2880.9$ kJ/kg

$Q_R = (1 - m_1)(h_5 - h_6) = (0.8752)(2316.6 - 231.03) = 1825.3$ kJ/kg

**Net work, efficiencies, steam rate**

$W_{\text{net}} = 1060.7 - 5.29 = 1055.4$ kJ/kg
Check: $Q_{\text{total}} - Q_R = 2880.9 - 1825.3 = 1055.6$ kJ/kg. Agrees to rounding.

$e_c = \dfrac{1055.4}{2880.9} = 0.3663$

$e_e = \dfrac{W_T}{(h_1 - h_8) + (h_3 - h_2)} = \dfrac{1060.7}{(3107.5 - 546.39) + 324.8} = \dfrac{1060.7}{2885.9} = 0.3675$

$T_H = 365 + 273.15 = 638.15$ K (main steam is hotter than the 330 °C reheat); $T_L = 55.19 + 273.15 = 328.34$ K
$\eta_C = 1 - \dfrac{328.34}{638.15} = 0.4855$
$\eta_{II} = \dfrac{0.3663}{0.4855} = 0.7545$

$SR = \dfrac{3600}{1055.4} = 3.411$ kg/kWh

> [!success] Answers, Problem 4
> $\boxed{m_1 = 0.1248\ \text{kg/kg},\quad W_{\text{net}} = 1055.4\ \text{kJ/kg}}$
> $\boxed{e_c = 36.63\ \%,\quad e_e = 36.75\ \%,\quad \eta_{II} = 75.45\ \%,\quad SR = 3.411\ \text{kg/kWh}}$

**Notes on this solution.**
- **Mass-fraction placement.** $(h_1 - h_2)$ and $(h_3 - h_4)$ carry no coefficient: the extraction happens **at** state 4, after the reheater, so the full kilogram passes through the HP turbine, the reheater and the upper LP stage. Only $(h_4 - h_5)$ carries $(1 - m_1)$, and the reheat term carries none.
- **Contrast with Case 1 (Section 8)**, where the extraction is taken before the reheater and the reheat term carries $(1 - m)$. Which side of the reheater an extraction sits on is the one distinction that separates the four cases.

---

## 7. Closed feedwater heaters

The open heater mixes its two streams, which forces both to one pressure and forces a pump after every heater. A **closed heater** keeps the streams apart in a shell-and-tube exchanger, so the feedwater can stay at full boiler pressure through the whole train while each shell sits at its own extraction pressure.

That separation creates a new question. The bled steam condenses in the shell and must go somewhere, and wherever it goes it is at extraction pressure while the feedwater line is at boiler pressure. There are two answers: **drains cascaded backward** and **drains pumped forward**.

> [!info] Closed feedwater heater (CFWH)
> A **shell-and-tube heat exchanger**: bled steam flows over the tubes and condenses; feedwater flows inside the tubes. The streams do not mix and may be at completely different pressures, the feedwater usually at boiler pressure.
>
> The condensed bled steam (the **drain**) is either **pumped forward** into the feedwater line by a drip pump, or **throttled backward** through a steam trap to a lower-pressure heater or the condenser. Throttling is isenthalpic: $h_{\text{in}} = h_{\text{out}}$.
>
> More complex and expensive than an open heater, with slightly lower heat-transfer effectiveness, but it does not need a main feed pump after every heater.
> *(Mallare Deck 1, slide 61)*

![[2.3-19-closed-fwh-cutaway.jpeg|480]]
*Closed feedwater heater cutaway: tube-side feedwater in and out, shell-side steam in and drain out. Mallare Deck 1, slide 61.*

| | Open (OFWH) | Closed (CFWH) |
|---|---|---|
| Contact | direct mixing | separated by tubes |
| Pressures | all streams at one pressure | streams at different pressures |
| Heat-transfer effectiveness | excellent, no terminal difference | slightly lower, finite terminal difference |
| Pumps | one after every heater | one main pump, plus drip pumps if drains are pumped forward |
| Cost and complexity | low | higher |
| Secondary function | deaeration | none |

A real plant uses both. The deaerator is an open heater placed at a mid-pressure point in the train, because oxygen removal requires it, and the heaters above and below it are closed (Agulan's slide-31 figure above shows exactly that arrangement).

### 7.1 Drains cascaded backward

![[2.3-20-cfwh-cascaded-backward-schematic.jpeg|360]] ![[2.3-21-cfwh-cascaded-backward-ts.jpeg|320]]
*Two closed heaters with drains cascaded backward: one main pump, the HP drain throttled into the LP heater shell, the LP drain throttled into the condenser. Mallare Deck 1, slide 66.*

*(Mallare Deck 1, slides 65 to 70)*

The bled steam condenses in the shell of each closed heater. Instead of a drip pump, the drain is routed **backward** to a lower-pressure region: the next lower heater, or the condenser. To pass from the higher-pressure shell to the lower-pressure destination without losing the pressure boundary, it goes through a **steam trap or throttling valve**.

**Turbine side.** 1→2: HP stage; $y_1$ bled at $P_2$ to the HP heater. 2→3: $(1 - y_1)$ expands to $P_3$; $y_2$ bled to the LP heater. 3→4: $(1 - y_1 - y_2)$ expands to the condenser.

**Feedwater side.** 4 and 10 → 5: exhaust and throttled LP drain condense together; saturated liquid at 5. 5→6: the single feed pump raises the liquid to boiler pressure. 6→7: LP heater tubes. 7→8: HP heater tubes. 8→1: boiler.

| State | Role | Pressure | Condition |
|---|---|---|---|
| 1 | boiler exit, turbine inlet | boiler | superheated |
| 2 | HP extraction | $P_2$ | isentropic from 1 |
| 3 | LP extraction | $P_3$ | isentropic from 1 |
| 4 | turbine exhaust | condenser | isentropic from 1 |
| 5 | condenser outlet | condenser | saturated liquid |
| 6 | main pump exit | boiler | subcooled |
| 7 | LP heater tube outlet | boiler | subcooled |
| 8 | HP heater tube outlet, boiler inlet | boiler | subcooled |
| 9 | LP heater shell drain | $P_3$ | saturated liquid |
| 10 | LP drain throttled into condenser | condenser | $h_{10} = h_9$ |
| 11 | HP heater shell drain | $P_2$ | saturated liquid |
| 12 | HP drain throttled into LP shell | $P_3$ | $h_{12} = h_{11}$ |

Pressure levels: boiler ($P_1 = P_6 = P_7 = P_8$); HP extraction ($P_2 = P_{11}$); LP extraction ($P_3 = P_9 = P_{12}$); condenser ($P_4 = P_5 = P_{10}$).

**Both drains end up in the condenser**, so the condenser receives $(1 - y_1 - y_2)$ of exhaust plus $(y_1 + y_2)$ of drain: 1 kg in total. The single feed pump therefore handles the full kilogram, and there is only one pump in the cycle.

> [!info] Cascaded-backward relations
> $W_T = (h_1 - h_2) + (1 - y_1)(h_2 - h_3) + (1 - y_1 - y_2)(h_3 - h_4)$
> $Q_A = h_1 - h_8$
> $W_P = h_6 - h_5 \approx v_5(P_1 - P_4)$
>
> HP heater: $y_1 h_2 + h_7 = h_8 + y_1 h_{11} \ \Rightarrow\ y_1 = \dfrac{h_8 - h_7}{h_2 - h_{11}}$
> LP heater: $y_2 h_3 + y_1 h_{12} + h_6 = h_7 + (y_1 + y_2)h_9 \ \Rightarrow\ y_2 = \dfrac{(h_7 - h_6) - y_1(h_{11} - h_9)}{h_3 - h_9}$, with $h_{12} = h_{11}$
> *(Mallare Deck 1, slides 69 and 70)*

**Reading the two balances.** The HP balance is the simple one: heat given up by the steam equals heat taken by the feedwater, $y_1(h_2 - h_{11}) = h_8 - h_7$. The LP balance has an extra inlet: its shell also receives the HP drain, $y_1$ at $h_{12}$. Part of the LP heater's duty has already been supplied by that drain, which is what the subtracted term $y_1(h_{11} - h_9)$ represents. **Drop it and $y_2$ comes out too large.**

**Why $h_{12} = h_{11}$.** The trap is a throttling device: no work, negligible heat transfer and kinetic-energy change, so the steady-flow equation reduces to $h_{\text{in}} = h_{\text{out}}$. The pressure falls, some liquid flashes to vapor, and enthalpy is unchanged. It is the same process as a refrigeration expansion valve, and a pure irreversibility.

**Solve in order:** $y_1$ first (one unknown), then $y_2$.

### 7.2 Drains pumped forward

![[2.3-22-cfwh-pumped-forward-schematic.jpeg|360]] ![[2.3-23-cfwh-pumped-forward-ts.jpeg|320]]
*Two closed heaters with drains pumped forward: the main pump plus a drip pump on each heater drain. Mallare Deck 1, slide 72.*

*(Mallare Deck 1, slides 71 to 79)*

A dedicated **drain (drip) pump** raises each heater's condensate to boiler pressure and injects it into the feedwater line immediately **downstream** of that heater, where it mixes with the outgoing feedwater. There is no throttling loss.

| State | Role | Pressure | Mass through it |
|---|---|---|---|
| 1 | boiler exit, turbine inlet | boiler | 1 |
| 2 | HP extraction | $P_2$ | 1 arriving, $y_1$ bled |
| 3 | LP extraction | $P_3$ | $(1 - y_1)$ arriving, $y_2$ bled |
| 4 | turbine exhaust | condenser | $1 - y_1 - y_2$ |
| 5 | condenser outlet, saturated liquid | condenser | $1 - y_1 - y_2$ |
| 6 | main pump exit | boiler | $1 - y_1 - y_2$ |
| 7 | LP heater tube outlet | boiler | $1 - y_1 - y_2$ |
| 8 | after LP drain mixing | boiler | $1 - y_1$ |
| 9 | HP heater tube outlet | boiler | $1 - y_1$ |
| 10 | after HP drain mixing, boiler inlet | boiler | 1 |
| 11 | HP shell drain, saturated liquid | $P_2$ | $y_1$ |
| 12 | HP drip-pump exit | boiler | $y_1$ |
| 13 | LP shell drain, saturated liquid | $P_3$ | $y_2$ |
| 14 | LP drip-pump exit | boiler | $y_2$ |

Three pumps (the main pump and two drip pumps) across four pressure levels. Flow on the feedwater line builds back up to 1 kg in two steps as the drains rejoin.

> [!info] Pumped-forward relations
> $W_T = (h_1 - h_2) + (1 - y_1)(h_2 - h_3) + (1 - y_1 - y_2)(h_3 - h_4)$
> $Q_A = h_1 - h_{10}$
> $W_P = (1 - y_1 - y_2)(h_6 - h_5) + y_2(h_{14} - h_{13}) + y_1(h_{12} - h_{11})$
>
> HP heater: $y_1(h_2 - h_{11}) = (1 - y_1)(h_9 - h_8) \ \Rightarrow\ y_1 = \dfrac{h_9 - h_8}{(h_2 - h_{11}) + (h_9 - h_8)}$
> HP mixing junction: $(1 - y_1)h_9 + y_1 h_{12} = h_{10}$
> LP heater: $y_2(h_3 - h_{13}) = (1 - y_1 - y_2)(h_7 - h_6) \ \Rightarrow\ y_2 = \dfrac{(1 - y_1)(h_7 - h_6)}{(h_3 - h_{13}) + (h_7 - h_6)}$
> LP mixing junction: $(1 - y_1 - y_2)h_7 + y_2 h_{14} = (1 - y_1)h_8$
> *(Mallare Deck 1, slides 78 and 79)*

**Why $y_1$ appears on both sides.** The HP heater's tube-side flow is $(1 - y_1)$, not 1 kg, because the HP drain has not yet rejoined. So $y_1$ sits in the coefficient of the feedwater side as well as the steam side:

$y_1(h_2 - h_{11}) = (1 - y_1)(h_9 - h_8)$
$y_1(h_2 - h_{11}) + y_1(h_9 - h_8) = h_9 - h_8$
$y_1 = \dfrac{h_9 - h_8}{(h_2 - h_{11}) + (h_9 - h_8)}$

**The mixing junctions are separate equations.** The boiler inlet is $h_{10}$, the result of a mixing calculation, not $h_9$. Skip the junction and $Q_A$ is wrong.

**The turbine-work expression is identical** to the cascaded-backward case, since the turbine sees the same extractions. The differences are all on the water side.

**Which is better?** Pumping forward is the better cycle thermodynamically. Cascading backward throttles the drains (destroying availability) and dumps their heat into the condenser, where it is rejected to the cooling water. Pumping forward keeps the drain enthalpy in the feedwater line. Against that, each drip pump is a small pump handling nearly saturated liquid, prone to cavitation and a maintenance item. Real plants cascade backward through most of the train and pump forward only where the economics justify it.

### 7.3 The terminal temperature difference

The ideal analysis lets the feedwater leave a closed heater at the saturation temperature of the shell pressure, and the drain leave as saturated liquid at that pressure. A real closed heater cannot do this, because heat transfer needs a finite temperature difference; the feedwater leaves a few degrees below the shell saturation temperature. If a problem gives a **terminal temperature difference (TTD)**, read the feedwater outlet enthalpy at $T_{\text{sat,shell}} - \text{TTD}$ and boiler pressure (approximately $h_f$ at that temperature, since compressed liquid enthalpy depends mainly on temperature). If none is given, use the ideal assumption and say so.

---

## 8. The four reheat-regenerative cases

### 8.1 One question separates all four

Mallare lists the configurations a cycle-analysis program would offer: (1) basic Rankine; (2) regenerative; (3) reheat; (4) reheat with regeneration on the low-pressure turbine; (5) reheat with regeneration on the high-pressure turbine; (6) reheat with regeneration on both turbines *(Mallare Deck 1, slide 57)*. The four cases below are the classic reheat-regenerative arrangements, and the only things that vary among them are **where the extractions sit relative to the reheater** and **how many there are**:

> Of the steam that is bled, how much is bled **before** the reheater, and how much **after**?

Steam bled before the reheater is never reheated, so the reheater carries a reduced mass and its heat term takes a coefficient. Steam bled after the reheater has already been reheated, so the reheater carries the full flow and its heat term takes none. Every difference among the four sets of equations follows from that.

| Case | Heaters | Pumps | Extractions | Position | Reheater carries |
|---|---|---|---|---|---|
| 1 | 1 open | 2 | $m$ | before reheat | $1 - m$ |
| 2 | 3 open | 4 | $m_1, m_2, m_3$ | $m_1$ before; $m_2, m_3$ after | $1 - m_1$ |
| 3 | 3 open | 4 | $m_1, m_2, m_3$ | all after | 1 kg |
| 4 | 2 open | 3 | $m_1, m_2$ | $m_1$ at the reheat pressure; $m_2$ after | $1 - m_1$ |

The pump counts follow the rule of Section 5.3: $n$ open heaters, $n + 1$ pumps.

### 8.2 The procedure for any case

*(Mallare Deck 1, slide 117, expanded)*

1. **Sketch the T–s diagram and the schematic, and number every state.** Use the case's own numbering so the governing equations can be checked directly.
2. **List the pressure levels and assign every state to one.** Write the equalities out, e.g. for Case 1: $P_1 = P_9$, $P_2 = P_7 = P_8$, $P_3 = P_4$, $P_5 = P_6$. Every state then has a known pressure before any table is opened.
3. **Fix the states in dependency order:** turbine inlet from $P$, $T$; each extraction and exhaust from $P$ and the entropy carried down (all points of one uninterrupted expansion share the same $s$); each heater outlet as saturated liquid; each pump exit as $h_{\text{in}} + v_{\text{in}}\Delta P$, working up the feedwater line from the condenser.
4. **Solve the mass fractions from the highest-pressure heater down.** That heater's balance is the only one with a single unknown.
5. **Assemble $W_T$, $Q_A$, $W_P$, compute $Q_R$ independently, and check** $Q_A - Q_R = W_T - W_P$. A disagreement means a misplaced mass-fraction coefficient.
6. **Report $W_{\text{net}}$, $e_{th}$, $\eta_{II}$ and the exhaust quality,** which is what justifies the reheat.

### 8.3 Case 1: one extraction before the reheater

> [!example] Case 1
> Assume an ideal reheat-regenerative cycle: after some expansion, steam is extracted for feedwater heating; after further expansion, there is a reheat; then expansion to exhaust. Write the equations for (a) the quantity of extracted steam, (b) the net work, and (c) the thermal efficiency, referring to a T–s diagram with named points.
> *(Agulan L1.0 PS, p. 7; Mallare Deck 1, slides 80 to 87)*

![[2.3-24-case1-layout.jpeg|400]] ![[2.3-25-case1-ts.jpeg|320]]
*Case 1: one open heater, two pumps, extraction before the reheater. Agulan L1.0 PS, Figs. 1.7 and 1.8; Mallare Deck 1, slide 81.*

**Pressure levels:** boiler $P_1 = P_9$ (1 kg); extraction and heater $P_2 = P_7 = P_8$ ($m$); reheat $P_3 = P_4$ ($1 - m$); condenser $P_5 = P_6$ ($1 - m$). The extraction pressure lies above the reheat pressure, which is what "before the reheater" means physically.

| Process | Mass | Description |
|---|---|---|
| 1→2 | 1 | isentropic HP expansion to the extraction pressure; $m$ bled at 2 to the open heater |
| 2→3 | $1 - m$ | isentropic HP expansion to the reheat pressure |
| 3→4 | $1 - m$ | constant-pressure reheat |
| 4→5 | $1 - m$ | isentropic LP expansion to the condenser |
| 5→6 | $1 - m$ | condensation to saturated liquid |
| 6→7 | $1 - m$ | condensate pump to heater pressure |
| 7 + 2 → 8 | $1 - m$ and $m$ in, 1 out | open-heater mixing; saturated liquid at 8 |
| 8→9 | 1 | feed pump to boiler pressure |
| 9→1 | 1 | boiler |

> [!info] Case 1 equations
> $m = \dfrac{h_8 - h_7}{h_2 - h_7}$
> $W_T = (h_1 - h_2) + (1 - m)(h_2 - h_3) + (1 - m)(h_4 - h_5)$
> $Q_A = (h_1 - h_9) + (1 - m)(h_4 - h_3)$
> $Q_R = (1 - m)(h_5 - h_6)$
> $W_P = (1 - m)(h_7 - h_6) + (h_9 - h_8)$
> $W_{\text{net}} = W_T - W_P = Q_A - Q_R$, $\quad e_{th} = W_{\text{net}}/Q_A$

States 2 and 3 lie on the same isentrope from state 1 ($s_3 = s_2 = s_1$); state 2 is not a new starting point.

### 8.4 Case 2: one extraction before the reheater, two after

> [!example] Case 2
> Assume an ideal reheat-regenerative cycle with, first, an extraction for feedwater heating, then later a single reheating, and finally two extraction points for feedwater heating. Sketch the energy diagram and write equations for (a) the quantity of steam extracted at each point, (b) the work from $Q_A$ and $Q_R$ and the turbine work, and (c) the thermal efficiency.
> *(Agulan L1.0 PS, p. 8; Mallare Deck 1, slides 88 to 98)*

![[2.3-26-case2-layout.jpeg|480]] ![[2.3-27-case2-ts.jpeg|320]]
*Case 2: three open heaters (OH1 to OH3), four pumps. Agulan L1.0 PS, Figs. 1.9 and 1.10; Mallare Deck 1, slide 89.*

**Pressure levels:** boiler $P_1 = P_{15}$; OH1 $P_2 = P_{13} = P_{14}$ ($m_1$, before reheat); reheat $P_3 = P_4$ ($1 - m_1$); OH2 $P_5 = P_{11} = P_{12}$ ($m_2$); OH3 $P_6 = P_9 = P_{10}$ ($m_3$); condenser $P_7 = P_8$ ($1 - m_1 - m_2 - m_3$).

| Process | Mass | Description |
|---|---|---|
| 1→2 | 1 | HP expansion; $m_1$ bled to OH1 |
| 2→3 | $1 - m_1$ | HP expansion to reheat pressure |
| 3→4 | $1 - m_1$ | reheat |
| 4→5 | $1 - m_1$ | LP expansion; $m_2$ bled to OH2 |
| 5→6 | $1 - m_1 - m_2$ | LP expansion; $m_3$ bled to OH3 |
| 6→7 | $1 - m_1 - m_2 - m_3$ | LP expansion to the condenser |
| 7→8 | $1 - m_1 - m_2 - m_3$ | condensation |
| 8→9 | $1 - m_1 - m_2 - m_3$ | pump 1 to OH3 pressure |
| 9 + 6 → 10 | out: $1 - m_1 - m_2$ | OH3 mixing |
| 10→11 | $1 - m_1 - m_2$ | pump 2 to OH2 pressure |
| 11 + 5 → 12 | out: $1 - m_1$ | OH2 mixing |
| 12→13 | $1 - m_1$ | pump 3 to OH1 pressure |
| 13 + 2 → 14 | out: 1 | OH1 mixing; full flow restored |
| 14→15 | 1 | pump 4 to boiler pressure |
| 15→1 | 1 | boiler |

> [!info] Case 2 equations
> $m_1 = \dfrac{h_{14} - h_{13}}{h_2 - h_{13}}$, $\quad m_2 = \dfrac{(1 - m_1)(h_{12} - h_{11})}{h_5 - h_{11}}$, $\quad m_3 = \dfrac{(1 - m_1 - m_2)(h_{10} - h_9)}{h_6 - h_9}$
> $W_T = (h_1 - h_2) + (1 - m_1)(h_2 - h_3) + (1 - m_1)(h_4 - h_5) + (1 - m_1 - m_2)(h_5 - h_6) + (1 - m_1 - m_2 - m_3)(h_6 - h_7)$
> $Q_A = (h_1 - h_{15}) + (1 - m_1)(h_4 - h_3)$
> $Q_R = (1 - m_1 - m_2 - m_3)(h_7 - h_8)$
> $W_P = (1 - m_1 - m_2 - m_3)(h_9 - h_8) + (1 - m_1 - m_2)(h_{11} - h_{10}) + (1 - m_1)(h_{13} - h_{12}) + (h_{15} - h_{14})$
> $e_{th} = \dfrac{W_T - W_P}{Q_A} = \dfrac{Q_A - Q_R}{Q_A}$

**Solve $m_1$, then $m_2$, then $m_3$**, the reverse of the order in which the slide lists them. Where each formula comes from, taking OH2: in, $m_2$ at $h_5$ and $(1 - m_1 - m_2)$ at $h_{11}$; out, $(1 - m_1)$ at $h_{12}$:

$m_2 h_5 + (1 - m_1 - m_2)h_{11} = (1 - m_1)h_{12}$
$m_2(h_5 - h_{11}) = (1 - m_1)(h_{12} - h_{11})$

Each pump term carries exactly the mass flowing through the section of feedwater line it sits in, and those fractions build back to 1 as the heaters restore flow.

### 8.5 Case 3: all three extractions after the reheater

> [!example] Case 3
> The same as Case 2 except that the three extraction points occur after the reheating.
> *(Agulan L1.0 PS, p. 9; Mallare Deck 1, slides 99 to 107)*

![[2.3-28-case3-layout.jpeg|480]] ![[2.3-29-case3-ts.jpeg|320]]
*Case 3: three open heaters, all extractions after the reheater. Agulan L1.0 PS, Figs. 1.11 and 1.12; Mallare Deck 1, slide 100.*

**Pressure levels:** boiler $P_1 = P_{15}$; reheat $P_2 = P_3$ (1 kg, all of it reheated); OH1 $P_4 = P_{13} = P_{14}$; OH2 $P_5 = P_{11} = P_{12}$; OH3 $P_6 = P_9 = P_{10}$; condenser $P_7 = P_8$.

Process ladder: 1→2 full HP expansion (1 kg, nothing bled before reheat); 2→3 reheat (1 kg); 3→4 LP expansion, $m_1$ bled; 4→5, $m_2$ bled; 5→6, $m_3$ bled; 6→7 to the condenser; then the same feedwater line as Case 2 (8 to 15).

> [!info] Case 3 equations
> $m_1 = \dfrac{h_{14} - h_{13}}{h_4 - h_{13}}$, $\quad m_2 = \dfrac{(1 - m_1)(h_{12} - h_{11})}{h_5 - h_{11}}$, $\quad m_3 = \dfrac{(1 - m_1 - m_2)(h_{10} - h_9)}{h_6 - h_9}$
> $W_T = (h_1 - h_2) + (h_3 - h_4) + (1 - m_1)(h_4 - h_5) + (1 - m_1 - m_2)(h_5 - h_6) + (1 - m_1 - m_2 - m_3)(h_6 - h_7)$
> $Q_A = (h_1 - h_{15}) + (h_3 - h_2)$
> $Q_R = (1 - m_1 - m_2 - m_3)(h_7 - h_8)$
> $W_P$: the same four-term expression as Case 2.

**What distinguishes Case 3 from Case 2.** Case 2 bleeds $m_1$ before the reheater, so its reheat term is $(1 - m_1)(h_4 - h_3)$ and its HP turbine has two stages; Case 3 bleeds nothing before the reheater, so its reheat term is $1 \cdot (h_3 - h_2)$ and its HP turbine has one stage. Both have six pressure levels. Case 3 sends all the flow through the reheater, so it recovers the most work from reheated steam and gives the driest exhaust. Case 2 heats the feedwater with the highest-pressure steam available, which raises the feedwater temperature the most. Which wins on efficiency depends on the pressures chosen.

### 8.6 Case 4: one extraction at the reheat pressure, one after

> [!example] Case 4
> Assume an ideal reheat-regenerative cycle: after some expansion, part of the steam is extracted for feedwater heating and the remainder is withdrawn and reheated to the original temperature; after further expansion, a second extraction occurs, then expansion to exhaust. Write the equations for (a) the quantity of steam extracted and (b) the turbine work.
> *(Agulan L1.0 PS, p. 10; Mallare Deck 1, slides 108 to 116)*

![[2.3-30-case4-layout.jpeg|440]] ![[2.3-31-case4-ts.jpeg|320]]
*Case 4: two open heaters, three pumps; the HP turbine exhausts once, and the flow splits there. Agulan L1.0 PS, Figs. 1.13 and 1.14; Mallare Deck 1, slide 109.*

**Pressure levels:** boiler $P_1 = P_{11}$; OH1 and reheat $P_2 = P_3 = P_9 = P_{10}$; OH2 $P_4 = P_7 = P_8$; condenser $P_5 = P_6$. The extraction pressure and the reheat pressure are **the same pressure**: the HP turbine exhausts once, $m_1$ goes to OH1 and $(1 - m_1)$ to the reheater. That is why Case 4 has one HP stage and four pressure levels.

| Process | Mass | Description |
|---|---|---|
| 1→2 | 1 | HP expansion; $m_1$ to OH1, $(1 - m_1)$ to the reheater |
| 2→3 | $1 - m_1$ | reheat (to the original temperature, $T_3 = T_1$) |
| 3→4 | $1 - m_1$ | LP expansion; $m_2$ bled to OH2 |
| 4→5 | $1 - m_1 - m_2$ | LP expansion to the condenser |
| 5→6 | $1 - m_1 - m_2$ | condensation |
| 6→7 | $1 - m_1 - m_2$ | pump 1 to OH2 pressure |
| 7 + 4 → 8 | out: $1 - m_1$ | OH2 mixing |
| 8→9 | $1 - m_1$ | pump 2 to OH1 pressure |
| 9 + 2 → 10 | out: 1 | OH1 mixing |
| 10→11 | 1 | pump 3 to boiler pressure |
| 11→1 | 1 | boiler |

> [!info] Case 4 equations
> $m_1 = \dfrac{h_{10} - h_9}{h_2 - h_9}$, $\quad m_2 = (1 - m_1)\dfrac{h_8 - h_7}{h_4 - h_7}$
> $W_T = (h_1 - h_2) + (1 - m_1)(h_3 - h_4) + (1 - m_1 - m_2)(h_4 - h_5)$
> $Q_A = (h_1 - h_{11}) + (1 - m_1)(h_3 - h_2)$
> $Q_R = (1 - m_1 - m_2)(h_5 - h_6)$
> $W_P = (1 - m_1 - m_2)(h_7 - h_6) + (1 - m_1)(h_9 - h_8) + (h_{11} - h_{10})$

### 8.7 Mapping onto the ME 414 Problem Set 1

| PS1 case | Configuration | Equations |
|---|---|---|
| 1 | one open heater, extraction before reheat | Case 1, Section 8.3 |
| 2 | three open heaters, first extraction before reheat | Case 2, Section 8.4 |
| 3 | three open heaters, all extractions after reheat | Case 3, Section 8.5 |
| 4 | two open heaters, one at the reheat pressure, one after | Case 4, Section 8.6 |
| 5 | closed heaters, drains cascaded backward | Section 7.1 |
| 6 | closed heaters, drains pumped forward | Section 7.2 |

The worked solutions (ME414 Problem Set 1 Solving Guide) are in `_Archive\Vault tidy 2026-11-19`. All six configurations operate between similar peak and condenser conditions, so their efficiencies should land within a few percentage points of each other; a case far outside that band usually has a misplaced mass-fraction coefficient.

---

## 9. Beyond reheat and regeneration

### 9.1 Binary vapor cycle

> [!info] Binary vapor cycle
> A **binary vapor cycle** couples two Rankine cycles with different working fluids. A high-temperature fluid (historically mercury) runs the topping cycle; its condenser is the boiler of a steam cycle below it. The purpose is to add heat at a high temperature without the very high pressure that water would need, and so raise the average heat-addition temperature.

Water is a poor fluid at the top of the cycle (its critical temperature is only 374 °C, and high saturation temperatures need very high pressures) and a good one at the bottom. No single fluid is ideal over the whole range; the binary cycle splits the range. The same idea, with an organic fluid at the bottom, is the organic Rankine cycle used in low-temperature geothermal and OTEC plants ([[Introduction to Power Plants]]).

### 9.2 Cogeneration

> [!info] Cogeneration and utilization factor
> **Cogeneration** is the production of more than one useful form of energy, usually electricity and process heat (steam), from the same energy source. A back-pressure turbine exhausts into a process heater instead of a condenser, so the "rejected" heat is used.
>
> The **utilization factor** measures the fraction of the fuel energy put to use:
> Formula: $\varepsilon_u = \dfrac{W_{\text{net}} + Q_p}{Q_{\text{in}}}$
> where $Q_p$ is the process heat delivered. An ideal cogeneration plant with no condenser has $\varepsilon_u = 1$.

> [!example] Board-type example: ideal cogeneration plant
> Steam at 4 MPa, 400 °C and 10 kg/s expands isentropically in a back-pressure turbine to 0.4 MPa. The exhaust condenses in a process heater, leaves as saturated liquid at 0.4 MPa, and is pumped back to 4 MPa. Find the turbine power, the process heat, and the utilization factor.

State 1 (4 MPa, 400 °C): $h_1 = 3214.4$ kJ/kg, $s_1 = 6.7712$ kJ/kg·K.
At 0.4 MPa: $h_f = 604.72$, $h_{fg} = 2133.33$, $s_f = 1.7766$, $s_{fg} = 5.1188$, $v_f = 0.001084$.

$x_2 = \dfrac{6.7712 - 1.7766}{5.1188} = 0.9757$
$h_2 = 604.72 + (0.9757)(2133.33) = 2686.3$ kJ/kg

$\dot W_T = \dot m(h_1 - h_2) = (10)(3214.4 - 2686.3) = 5281$ kW
$\dot Q_p = \dot m(h_2 - h_f) = (10)(2686.3 - 604.72) = 20\,816$ kW
$\dot W_P = \dot m\,v_f(P_4 - P_3) = (10)(0.001084)(4000 - 400) = 39.0$ kW
$h_4 = 604.72 + 3.90 = 608.62$ kJ/kg
$\dot Q_{\text{in}} = \dot m(h_1 - h_4) = (10)(3214.4 - 608.62) = 26\,058$ kW

$\varepsilon_u = \dfrac{(5281 - 39.0) + 20\,816}{26\,058} = 1.00$

> [!success] Answer
> $\boxed{\dot W_T = 5.28\ \text{MW},\quad \dot Q_p = 20.8\ \text{MW},\quad \varepsilon_u = 100\ \%}$
> Every kilojoule of fuel heat is either work or useful process heat; only the thermal efficiency, $5242/26\,058 = 20.1\ \%$, is low.

### 9.3 The combined gas-vapor cycle

> [!info] Combined gas-vapor cycle
> A **gas-turbine (Brayton) topping cycle** exhausts at 450 to 600 °C into a **heat recovery steam generator (HRSG)**, which raises steam for a **steam (Rankine) bottoming cycle**. The overall efficiency, if all the gas turbine's rejected heat reached the steam cycle, would be
>
> Formula: $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$
>
> In practice the gas leaves the HRSG stack well above ambient, so the actual figure is lower; modern plants still exceed 55 to 60 %.
> *(Agulan L5.0, slides 23 and 24; plant layout in [[Gas Turbine Power Plants]])*

The steam flow that one kilogram of exhaust gas can raise follows from an energy balance on the HRSG:

$\dot m_{\text{gas}}\,c_p(T_{\text{gas,in}} - T_{\text{stack}}) = \dot m_s(h_{\text{steam}} - h_{\text{feed}})$

> [!example] Board-type example: combined cycle
> A gas turbine delivers 30 MW net at 32 % efficiency. Its exhaust, 100 kg/s at 520 °C ($c_p = 1.005$ kJ/kg·K), leaves the HRSG at 140 °C. The HRSG raises steam at 8 MPa, 450 °C for an ideal Rankine cycle with a 10 kPa condenser. Find the steam flow, the steam-turbine net power and the combined-cycle efficiency.

Steam cycle states: $h(8\ \text{MPa}, 450\ ^\circ\text{C}) = 3273.2$ kJ/kg, $s = 6.5577$ kJ/kg·K. At 10 kPa: $h_f = 191.81$, $h_{fg} = 2392.07$, $s_f = 0.6492$, $s_{fg} = 7.4997$, $v_f = 0.001010$.

$W_P = (0.001010)(8000 - 10) = 8.07$ kJ/kg
$h_{\text{feed}} = 191.81 + 8.07 = 199.88$ kJ/kg

HRSG balance:
$\dot Q_{\text{HRSG}} = (100)(1.005)(520 - 140) = 38\,190$ kW
$\dot m_s = \dfrac{38\,190}{3273.2 - 199.88} = 12.43$ kg/s

Turbine exhaust:
$x = \dfrac{6.5577 - 0.6492}{7.4997} = 0.7878$
$h = 191.81 + (0.7878)(2392.07) = 2076.4$ kJ/kg
$W_{\text{net}} = (3273.2 - 2076.4) - 8.07 = 1188.7$ kJ/kg
$\dot W_S = (12.43)(1188.7) = 14\,776$ kW

Fuel heat: $\dot Q_{\text{in}} = 30\,000/0.32 = 93\,750$ kW
$\eta_{CC} = \dfrac{30\,000 + 14\,776}{93\,750} = 0.478$

> [!success] Answer
> $\boxed{\dot m_s = 12.4\ \text{kg/s},\quad \dot W_S = 14.8\ \text{MW},\quad \eta_{CC} = 47.8\ \%}$, against 32 % for the gas turbine alone. The ideal steam cycle's exhaust quality of 0.788 would need reheat or a lower superheat pressure in a real plant.

> [!tip] Quick fact
> **Combined-cycle efficiency upper bound:** $\eta_{CC} = \eta_G + \eta_S - \eta_G \eta_S$ when all gas-turbine exhaust heat enters the steam cycle; actual plants with stack losses still exceed **55 to 60 %**.

![[2.3-38-combined-brayton-rankine.png|520]]
*Combined Brayton–Rankine power plant schematic with heat recovery steam generator (left) and coupled $T$–$s$ diagram showing the topping gas cycle and bottoming steam cycle (right).*

---

## 10. Self-checks

> [!question]- 1. In a simple Rankine cycle, which two processes are isentropic, and what does that give you computationally?
> > [!success]- Answer
> > The turbine (1–2) and pump (3–4). Isentropic expansion carries $s_1$ to the exhaust, which supplies the second property to fix state 2; the isentropic pump gives $w_P = v\Delta P$.

> [!question]- 2. Which two processes are isobaric, and which of them is also isothermal?
> > [!success]- Answer
> > Boiler (4–1) and condenser (2–3). The condenser is also isothermal because the fluid stays inside the dome. The boiler is not, because the water is heated from subcooled to saturation and then superheated.

> [!question]- 3. Given $Q_A$, $Q_R$ and $W_P$ only, write the cycle efficiency.
> > [!success]- Answer
> > $e_{th} = (Q_A - Q_R)/Q_A = 1 - Q_R/Q_A$. $W_P$ is not needed; it is already inside $Q_A - Q_R$.

> [!question]- 4. The Rankine back work ratio is about 1 %; a gas turbine's is 40 to 60 %. What physical difference produces that gap?
> > [!success]- Answer
> > The Rankine pump compresses a liquid, whose specific volume is about a thousandth of the vapor's; since reversible work is $\int v\,dP$, the same pressure rise costs a thousandth as much. The gas turbine compresses a gas.

> [!question]- 5. Reheat has a primary and a secondary purpose. Which is which, and why is the efficiency gain secondary?
> > [!success]- Answer
> > Primary: drier exhaust (less blade erosion). Secondary: more work and, usually, higher efficiency. The efficiency gain is secondary because reheat adds heat at a lower average temperature than the main superheat, so it can even lower efficiency if the reheat pressure is chosen too low.

> [!question]- 6. Regeneration lowers net work per kilogram but raises efficiency. Why are those consistent?
> > [!success]- Answer
> > The bled steam does less work, but the boiler no longer supplies the low-temperature feedwater heating, so heat input falls proportionally more than work. The ratio $W_{\text{net}}/Q_A$ rises.

> [!question]- 7. Why does every open feedwater heater force another pump into the layout?
> > [!success]- Answer
> > The heater mixes its streams, so it operates at the (intermediate) bleed pressure. The saturated liquid leaving it must be raised to the next higher pressure, which takes a pump.

> [!question]- 8. If an extraction is taken upstream of the reheater, what coefficient does the reheat heat term carry? If downstream?
> > [!success]- Answer
> > Upstream: $(1 - m)$, since the bled steam never reaches the reheater. Downstream: 1, since all the steam was reheated before any was bled.

> [!question]- 9. In the cascaded-backward closed-heater train, why does the single feed pump handle 1 kg?
> > [!success]- Answer
> > Both drains are throttled back to the condenser (the HP drain through the LP heater shell), so the condenser outlet carries turbine exhaust plus all the drains, which totals 1 kg.

> [!question]- 10. In the pumped-forward arrangement, why is the HP heater's tube flow $(1 - y_1)$?
> > [!success]- Answer
> > The HP drain rejoins the feedwater only downstream of the HP heater. Upstream of that junction, the line carries the condensate plus the LP drain, $(1 - y_1 - y_2) + y_2 = 1 - y_1$.

> [!question]- 11. A student computes $x = 1.02$ at a turbine exit. What happened, and what is the correct move?
> > [!success]- Answer
> > The state is superheated ($s > s_g$) and the quality formula was applied anyway. Interpolate on $s$ in the superheated table at that pressure.

> [!question]- 12. In Problem 2 the Carnot benchmark uses 480 °C, in Problem 4 it uses 365 °C. Why?
> > [!success]- Answer
> > $T_H$ is the highest temperature reached in the cycle. In Problem 2 the reheater exit (480 °C) exceeds the main steam (450 °C); in Problem 4 the main steam (365 °C) exceeds the reheat (330 °C).

> [!question]- 13. Why does Case 4 have four pressure levels while Case 2 has six, though both bleed before the reheater?
> > [!success]- Answer
> > Two differences account for the two extra levels. In Case 4 the first extraction is taken at the reheat pressure itself: the HP turbine exhausts once and the flow splits, so extraction and reheat share one level. In Case 2 the first extraction is at a higher pressure than the reheat, which adds a level, and Case 2 has a third heater (OH3), which adds another.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Simple ideal and actual Rankine cycle**

- **Spot it:** "Rankine", boiler pressure $P_1$ and temperature $T_1$, condenser pressure $P_2$, optionally turbine/pump efficiencies $\eta_T, \eta_P$.
- **3-Minute Steps:**
  1. Fix turbine inlet state 1 ($P_1, T_1$): read $h_1, s_1$ from superheated steam tables.
  2. Fix condenser state 3 (saturated liquid at $P_2$): read $h_3 = h_f$, $v_3 = v_f$, $s_f, s_{fg}, h_{fg}$.
  3. Pump exit state 4: $w_{P,s} = v_3(P_1 - P_2)$ (kPa $\cdot$ m³/kg = kJ/kg); if $\eta_P$ is given, $w_P = w_{P,s}/\eta_P$, then $h_4 = h_3 + w_P$.
  4. Turbine exhaust state 2: test $s_1$ against $s_g(P_2)$. If $s_1 \le s_g$, compute $x_2 = (s_1 - s_f)/s_{fg}$ and $h_{2s} = h_f + x_2 h_{fg}$; if $s_1 > s_g$, interpolate in the superheated table at $P_2$. Apply $\eta_T$ if given: $h_{2a} = h_1 - \eta_T(h_1 - h_{2s})$.
  5. Cycle metrics: $w_T = h_1 - h_2$, $w_{\text{net}} = w_T - w_P$, $q_A = h_1 - h_4$, $e_{th} = w_{\text{net}}/q_A$.
- **Traps and conventions:** Never apply $x = (s - s_f)/s_{fg}$ when $s > s_g$; never use compressed-liquid tables for $w_P$ when $v_f \Delta P$ is available; convert gauge condenser vacuum to absolute pressure before table lookup.
- **Sanity check:** Rankine pump work is roughly $1\ \%$ of turbine work, and simple Rankine efficiency is typically $28\ \%$ to $38\ \%$.

**Pattern 2. Reheat Rankine cycle**

- **Spot it:** "reheat", high-pressure turbine exhaust pressure $P_2$, reheater exit temperature $T_3$ (at $P_3 = P_2$).
- **3-Minute Steps:**
  1. First expansion 1 to 2: $s_2 = s_1$ at $P_2$ gives $h_2$ (often slightly superheated).
  2. Reheat 2 to 3: read $h_3, s_3$ at $(P_2, T_3)$.
  3. Second expansion 3 to 4: $s_4 = s_3$ at $P_{\text{cond}}$ gives $x_4$ and $h_4$.
  4. Total work and heat: $w_T = (h_1 - h_2) + (h_3 - h_4)$, $q_A = (h_1 - h_6) + (h_3 - h_2)$ (where $h_6 = h_5 + v_5 \Delta P$).
- **Traps and conventions:** Include the reheater heat $(h_3 - h_2)$ in $q_A$; do not reuse $s_1$ for the second expansion (use $s_3$).
- **Sanity check:** Reheat always raises exhaust quality $x_4$ (target $\ge 0.88$) and net work per kilogram.

**Pattern 3. Regenerative Rankine cycle (open and closed feedwater heaters)**

- **Spot it:** "bleed", "extraction", "open feedwater heater (OFWH)" or "closed feedwater heater (CFWH)", fraction $m$ or $y$.
- **3-Minute Steps:**
  1. Find all enthalpies along the uninterrupted turbine expansion using the **same** $s_1$ (unless reheat intervenes), plus saturated-liquid states at each heater pressure.
  2. Solve heater energy balances **from highest pressure to lowest**: for an OFWH, $\dot m_{\text{in}} h_{\text{in}} = \dot m_{\text{out}} h_{\text{out}}$ gives $y_k$ directly.
  3. For a CFWH, check whether drains are **cascaded backward** (throttled to the lower heater/condenser) or **pumped forward** (mixed into feedwater downstream).
  4. Compute $w_T$, $w_P$, and $q_A$ weighting every segment by the actual mass fraction flowing through it; verify $q_A - q_R = w_T - w_P$.
- **Traps and conventions:** An extraction upstream of a reheater leaves $(1 - m)$ flowing through the reheater; an extraction downstream carries factor $1$; every OFWH requires its own pump.
- **Sanity check:** Each extraction fraction $y_k$ is typically $0.05$ to $0.25$, and their sum stays well below $0.5$.

**Pattern 4. Cogeneration and combined gas-vapor cycle**

- **Spot it:** "back-pressure turbine", "process steam", "utilization factor $\varepsilon_u$", or "HRSG" / "combined cycle".
- **3-Minute Steps:**
  1. Cogeneration: $\varepsilon_u = (\dot W_{\text{net}} + \dot Q_p)/\dot Q_{\text{in}}$; an ideal back-pressure plant with no condenser gives $\varepsilon_u = 1.0$.
  2. Combined cycle: balance the HRSG to get steam flow, $\dot m_s = \dot m_g c_p (T_{g,\text{in}} - T_{\text{stack}})/(h_{\text{steam}} - h_{\text{feed}})$.
  3. Overall efficiency: $\eta_{CC} = (\dot W_G + \dot W_S)/\dot Q_{\text{in},G}$, bounded above by $\eta_G + \eta_S - \eta_G \eta_S$.
- **Traps and conventions:** Process heat $\dot Q_p$ uses the latent/sensible drop to saturated liquid at process pressure; combined-cycle fuel input $\dot Q_{\text{in},G}$ comes from $\dot W_G / \eta_G$ (unless duct firing is specified).
- **Sanity check:** Combined-cycle efficiency must exceed both $\eta_G$ and $\eta_S$ individually, typically reaching $45\ \%$ to $60\ \%$.

## Appendix A. Formula sheet

**Fixing states**

| Relation | Notes |
|---|---|
| $x = \dfrac{s - s_f}{s_{fg}} = \dfrac{h - h_f}{h_{fg}} = \dfrac{v - v_f}{v_{fg}}$ | wet region only; test $s$ against $s_g$ first |
| $\phi = \phi_f + x\,\phi_{fg}$ | $v$, $u$, $h$, $s$ |
| $\psi = \psi_1 + f(\psi_2 - \psi_1)$, $f = (\phi - \phi_1)/(\phi_2 - \phi_1)$ | interpolate on the given property |
| $w_P \approx v_{\text{in}}(P_{\text{out}} - P_{\text{in}})$ | $v$ m³/kg, $P$ kPa → kJ/kg |

**Simple Rankine (states 1 turbine inlet, 2 exhaust, 3 condenser exit, 4 pump exit)**

$Q_A = h_1 - h_4$, $\ Q_R = h_2 - h_3$, $\ W_T = h_1 - h_2$, $\ W_P = h_4 - h_3$
$W_{\text{net}} = W_T - W_P = Q_A - Q_R$, $\ e_{th} = W_{\text{net}}/Q_A$
$e_e = W_T/(h_1 - h_{f2})$ (Rankine engine)
$BWR = W_P/W_T$, $\ WR = 1 - BWR$
$SR = 3600/W_{\text{net}}$ kg/kWh, $\ HR = 3600/e_{th}$ kJ/kWh (3412/$e_{th}$ Btu/kWh)
$\eta_C = 1 - T_L/T_H$ (K), $\ \eta_{II} = e_{th}/\eta_C$
Actual: $W_{T,a} = e_t W_{T,s}$, $\ W_{P,a} = W_{P,s}/e_p$

**Reheat (1 HP inlet, 2 HP exit, 3 reheater exit, 4 LP exit, 5 condenser exit, 6 pump exit)**

$Q_{\text{total}} = (h_1 - h_6) + (h_3 - h_2)$, $\ W_T = (h_1 - h_2) + (h_3 - h_4)$, $\ Q_R = h_4 - h_5$

**Open feedwater heater (general)**

Heater discharging a known flow $G$ (so $G - y$ of liquid enters): $\ y\,h_{\text{bled}} + (G - y)h_{\text{liq,in}} = G\,h_{\text{out}} \Rightarrow y = \dfrac{G(h_{\text{out}} - h_{\text{liq,in}})}{h_{\text{bled}} - h_{\text{liq,in}}}$
With full flow restored ($G = 1$): $\ y = \dfrac{h_{\text{out}} - h_{\text{liq,in}}}{h_{\text{bled}} - h_{\text{liq,in}}}$

**Closed feedwater heaters (two heaters)**

Cascaded backward: $y_1 = \dfrac{h_8 - h_7}{h_2 - h_{11}}$, $\ y_2 = \dfrac{(h_7 - h_6) - y_1(h_{11} - h_9)}{h_3 - h_9}$, $\ h_{12} = h_{11}$; $\ Q_A = h_1 - h_8$; $\ W_P = h_6 - h_5$
Pumped forward: $y_1 = \dfrac{h_9 - h_8}{(h_2 - h_{11}) + (h_9 - h_8)}$, $\ y_2 = \dfrac{(1 - y_1)(h_7 - h_6)}{(h_3 - h_{13}) + (h_7 - h_6)}$; junctions $(1 - y_1)h_9 + y_1h_{12} = h_{10}$, $(1 - y_1 - y_2)h_7 + y_2h_{14} = (1 - y_1)h_8$; $\ Q_A = h_1 - h_{10}$

Both: $W_T = (h_1 - h_2) + (1 - y_1)(h_2 - h_3) + (1 - y_1 - y_2)(h_3 - h_4)$

**The four cases:** Sections 8.3 to 8.6.

**Cogeneration and combined cycle**

$\varepsilon_u = (W_{\text{net}} + Q_p)/Q_{\text{in}}$
$\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$ (upper bound)
HRSG: $\dot m_g c_p(T_{g,\text{in}} - T_{\text{stack}}) = \dot m_s(h_{\text{steam}} - h_{\text{feed}})$

**Conversions:** 1 kcal = 4.1868 kJ; 1 Btu/lbm = 2.326 kJ/kg; 1 Btu = 778.17 ft·lbf; 1 kWh = 3600 kJ = 3412 Btu; 1 hp·h = 2545 Btu.

## Appendix B. Board traps

1. **Quality formula on a superheated state.** Test $s$ against $s_g$ first, because a quality of 1.01 is an obvious warning while 0.999 looks plausible.
2. **A mass fraction on the wrong term.** Each term carries the mass actually flowing through that component. Check $Q_A - Q_R = W_T - W_P$ every time.
3. **The reheat coefficient.** Extraction upstream of the reheater: $(1 - m)$. Downstream: 1.
4. **Multi-heater fractions solved in the wrong order.** Highest-pressure heater first.
5. **Skipping a mixing junction** in the pumped-forward arrangement: the boiler inlet is $h_{10}$, not $h_9$.
6. **Dropping the cascaded-drain term** in the backward arrangement: it overstates $y_2$.
7. **Starting a fresh isentrope at an extraction point.** All points of one uninterrupted expansion share $s_1$.
8. **Dividing by boiler heat only** in a reheat cycle. Efficiency uses boiler plus reheater heat.
9. **The wrong $T_H$ for the Carnot benchmark.** Use the highest cycle temperature, which may be the reheat exit.
10. **Inverted isentropic efficiency.** Turbine: actual over ideal. Pump: ideal over actual.
11. **Looking up a pump exit in a compressed-liquid table.** Use $h_{\text{in}} + v\Delta P$.
12. **Gauge pressure in a table lookup.** Convert to absolute first.
13. **"Engine efficiency" read in the wrong sense.** In an ideal-cycle problem it is the Rankine engine thermal efficiency $W_T/(h_1 - h_f)$; in a prime-mover test it is actual over ideal work.
14. **Interpolating across the phase boundary** between two pressure tables. Build the missing pressure's rows from states superheated at both.
15. **Reporting efficiency without exhaust quality.** Every configuration exists to manage moisture as well as efficiency.

## Appendix C. Source index

**Agulan, Lesson 1.0 slides and Problem Solving handout**

| Source | Content | Where it landed |
|---|---|---|
| L1.0 slide 28 | Rankine cycle schematic and T–s | Section 3.1 |
| L1.0 slides 29 to 31 | reheat, regenerative (one OFWH), reheat-regenerative cycles | Sections 4, 5, 6 (slide 31 figure in Section 6) |
| PS p. 4 | Rankine processes and ideal-cycle assumptions | Section 3.1 |
| PS p. 5 | reheat cycle, processes | Sections 4.1, 4.2 |
| PS p. 6 | regenerative cycle, effects | Section 5.1 |
| PS p. 7 | reheat-regenerative cycle; Case 1 | Sections 6, 8.3 |
| PS pp. 8 to 11 | Cases 2, 3, 4 with layouts and T–s diagrams | Sections 8.4 to 8.6 |
| PS p. 12 | Sample problems 1 to 4 | Sections 3.6, 4.4, 5.5, 6.2 |

**Capote & Mandawe, Ch. 6 Steam Power Plant**

| Page | Content | Where it landed |
|---|---|---|
| 371 | Rankine cycle definition, plant, T–s, processes | Section 3 |
| 372 | Rankine analysis: $Q_A$, $Q_R$, $W_t$, $W_p$, $W_{\text{net}}$, $e_{th}$, actual work | Sections 3.3, 3.7 |
| 373 | steam rate; reheat cycle, plant and T–s | Sections 3.4, 4 |
| 374 to 375 | reheat processes and analysis; regenerative cycle, plant and T–s | Sections 4.2, 4.3, 5 |
| 376 to 377 | regenerative processes and analysis; extracted-steam balance; reheat-regenerative plant | Sections 5.2, 5.4, 6 |
| 378 to 379 | reheat-regenerative processes and analysis; actual efficiencies note | Section 6.1 |

**Mallare, 01 Introduction to Power Plant Engineering v1.3**

| Slides | Content | Where it landed |
|---|---|---|
| 25 to 35 | SFEE, processes, enthalpy, specific heats, polytropic, open and closed systems | Section 1.5 |
| 36 to 37 | cycle areas; ideal Rankine on P–v and T–s | Section 3.5 |
| 38 to 39 | Brayton and Diesel cycles for contrast | [[Gas Power Cycles]] |
| 41 to 50 | pure substance, phases, dome, isobars, second law, entropy, isentropic efficiency | Sections 1.1, 1.5 |
| 51 to 56 | Rankine definitions, equations, performance parameters, T–s tracing | Section 3 |
| 57 | list of six configurations | Section 8.1 |
| 58 | reheat | Section 4 |
| 59, 60, 63, 64 | regeneration, OFWH, mass fraction | Section 5 |
| 61 | closed feedwater heater | Section 7 |
| 62 | reheat and regeneration combined | Section 6 |
| 65 to 79 | closed heaters, cascaded backward and pumped forward | Sections 7.1, 7.2 |
| 80 to 116 | Cases 1 to 4 | Sections 8.3 to 8.6 |
| 117 | steps in problem solving | Section 8.2 |
| 118 to 135 | Examples 1 to 4 (the same as Agulan's sample problems) | Sections 3.6, 4.4, 5.5, 6.2 |

Values in Problems 1 to 4 differ from those in the superseded 5-Day pack, which reproduced the deck's property values; the footnotes give the deck values.

---

[^ee-def]: The lesson asks for the "engine efficiency" $e_e$ without defining it. The definition used here, turbine work over the heat chargeable with pump work neglected, is the standard meaning of the thermal efficiency of the ideal (Rankine) engine in Faires-style texts, from which these problems come. For an all-ideal cycle the alternative meaning, actual over ideal work, would be 100 % and would make the question empty.

[^erosion]: Capote and Mandawe (p. 373, and again p. 377) say moisture causes turbine-blade "corrosion." The mechanism is **erosion**: droplets moving at blade speed strike and wear away the blade surfaces. Agulan's handout correctly names erosion (and adds cavitation, which is not a turbine-blade mechanism; it occurs in pumps and hydraulic turbines).

[^p2]: The lecture deck gives $h_1 = 3296.8$ kJ/kg and $s_1 = 6.7022$ kJ/kg·K at 6.3 MPa, 450 °C, and $s_3 = 7.8286$ kJ/kg·K at 0.84 MPa, 480 °C. Interpolating the 6 and 7 MPa tables gives $s_1 = 6.6957$, and interpolating the 0.8 and 1.0 MPa tables gives $s_3 = 7.7888$. The deck's values carry through to $h_2 = 2781.9$, $x_4 = 0.9887$, $h_4 = 2583.1$, $W_{\text{net}} = 1363.7$ kJ/kg, $e_c = 36.90$ % and $\eta_{II} = 66.18$ %. The corrected chain gives $h_2 = 2792.8$, $x_4 = 0.9833$, $h_4 = 2569.5$, $W_{\text{net}} = 1367.7$ kJ/kg, $e_c = 37.11$ % and $\eta_{II} = 66.55$ %.

[^regen-moisture]: Agulan's handout lists "decrease in the moisture content during the later stages of expansion" as an effect of regeneration. For fixed throttle and exhaust states the isentrope, and so the exhaust quality, is unchanged by bleeding. What regeneration reduces is the **mass** of wet steam passing through the last stages, since the bled fraction leaves before it reaches them.

[^capote-qr]: In Capote and Mandawe's regenerative layout (p. 375) the heat leaving the condenser is labelled $Q_A$; it is the heat rejected, $Q_R$. The T–s diagram on the same page labels the condenser exit ①, which should be ④ to match the layout and the analysis.

[^capote-pump]: Capote and Mandawe (p. 376) write the approximate pump work as $m\,v_{f4}(P_5 - P_4) + m\,v_{f6}(P_7 - P_6)$. The condensate pump handles only the unbled steam, so its term is $(m - m_1)v_{f4}(P_5 - P_4)$, as the exact form on the same page correctly has it. The corrected form is shown above.

[^p3]: The lecture deck gives $h_2 = 2844.8$ kJ/kg at about 213 °C for the bleed state (1.2 MPa, $s = 6.6796$). Interpolating the 1.2 MPa superheated table between 200 °C ($s = 6.5908$) and 250 °C ($s = 6.8314$) gives $h_2 = 2860.3$ kJ/kg at 218.5 °C. The deck's value carries through to $m = 0.2283$, $W_{\text{net}} = 1284.7$ kJ/kg, $e_t = 46.39$ % and $\eta_{II} = 73.09$ %; the corrected chain gives $m = 0.2270$, $W_{\text{net}} = 1282.3$ kJ/kg, $e_t = 46.31$ % and $\eta_{II} = 72.96$ %.

[^capote-rr-pump]: Capote and Mandawe (pp. 378 to 379) write the second pump's term as $m_1(h_9 - h_8)$ and $m_1 v_{f8}(P_9 - P_8)$. The second pump follows the heater, where full flow has been restored, so it carries $m$. Their per-kilogram form, $v_{f6}(P_7 - P_6) + v_{f8}(P_9 - P_8)$, also omits the $(1 - m_1)$ on the first pump. The corrected forms are shown above.

[^p4-130]: Read literally, "expansion to 130 °C" means the point on the isentrope where the steam temperature is 130 °C. With $s_3 = 7.1225$ that point is superheated at about 224 kPa ($h \approx 2724.9$ kJ/kg), and an open heater at 224 kPa would discharge saturated liquid at about 123.8 °C, not 130 °C. The lecture solution mixes the two readings: it takes $h_4 = 2725.2$ kJ/kg (the literal reading) but runs the heater at 270.1 kPa with saturated liquid at 130 °C (the other reading). This pack uses one reading throughout: extraction at 270.26 kPa, $h_4 = 2757.1$ kJ/kg.

[^p4-s1]: The lecture deck gives $h_1 = 3111.05$ kJ/kg and $s_1 = 6.6002$ kJ/kg·K at 5 MPa, 365 °C; the tables give $h_1 = 3107.5$ and $s_1 = 6.5105$. With the deck's $s_1$ an isentropic expansion would not reach saturation until well below 1.25 MPa, which made the problem look self-inconsistent; with the correct $s_1$ it reaches saturation at about 1.23 MPa. The deck also gives $s_3 = 7.1371$ (tables: 7.1225). Its results, $m_1 = 0.1261$, $W_{\text{net}} = 1058.9$ kJ/kg, $e_c = 36.69$ % and $SR = 3.400$ kg/kWh, become $m_1 = 0.1248$, $W_{\text{net}} = 1055.4$ kJ/kg, $e_c = 36.63$ % and $SR = 3.411$ kg/kWh.
