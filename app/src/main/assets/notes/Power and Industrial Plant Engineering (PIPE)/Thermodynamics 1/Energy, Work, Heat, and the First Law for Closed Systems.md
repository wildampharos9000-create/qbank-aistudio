---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "First law & energy analysis"
subtopic:
  - "Energy balance concepts"
  - "Energy balance & first law"
  - "Closed systems"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Total, macroscopic, and microscopic energy
  - Kinetic, potential, and internal energy (sensible, latent, chemical, nuclear)
  - Mechanical energy and hydraulic head conversion
  - Enthalpy as a combination property
  - Heat transfer, sensible heat, latent heat, and conduction/convection/radiation modes
  - Work, power, and formal vs. subscript sign conventions
  - Point functions vs. path functions (exact vs. inexact differentials)
  - Electrical work and mechanical forms of work (shaft, spring, surface tension, gravitational, acceleration)
  - First Law of Thermodynamics for closed systems and complete cycles
  - Energy conversion, pump-motor, and turbine-generator efficiencies
  - Moving boundary (P dV) work and piston-on-stops / linear-spring systems
  - Constant-volume, constant-pressure, isothermal, isentropic, and polytropic processes (ideal gas and vapor)
  - Throttling (isenthalpic) process and throttling calorimeter
  - Specific heats and thermal equilibration of incompressible solids and liquids
sources:
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 2 (§2-1 to §2-8, pp. 51-100; PDF pp. 78-127)"
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 4 (§4-1 to §4-5, pp. 163-187; PDF pp. 190-214)"
  - "Capote and Mandawe, Power Plant Engineering Reviewer (pp. 3-5, 8-17, 21-26, carried over from prior course note)"
  - "Agulan, ME 414 Thermodynamics 1 Lecture L1.0, slide 27"
tags:
  - First-law-and-energy-analysis
  - Energy-balance-concepts
  - Energy-balance-and-first-law
  - Closed-systems
needs:
  - "[[Properties of Pure Compressible Substances]]"
  - "[[Equations of State; Ideal and Real Gases]]"
  - "[[Foundations of Integration]]"
---

# Energy, Work, Heat, and the First Law for Closed Systems

> [!abstract] Overview
> - **Section 1** classifies total energy into macroscopic ($\text{KE}, \text{PE}$), microscopic ($U$: sensible, latent, chemical, nuclear), mechanical ($e_{\text{mech}}$), and enthalpy ($H = U + PV$), with energy density and wind-power calculations (Worked Examples 1 and 2).
> - **Section 2** defines heat and work as boundary-crossing path functions, reconciles the formal sign convention with subscript accounting ($E_{\text{in}} - E_{\text{out}} = \Delta E$), contrasts sensible/latent heat with strict thermodynamic heat, and bridges to the three heat-transfer modes.
> - **Section 3** formulates electrical work, mechanical forms of work (rotating shaft, linear spring, surface tension, raising, and acceleration), and nonflow vs. steady-flow reversible work (Worked Examples 3 to 5).
> - **Section 4** states the First Law for closed systems and complete cycles ($Q_{\text{net,in}} = W_{\text{net,out}}$) and develops combustion, mechanical, motor-pump, and turbine-generator efficiencies (Worked Examples 6 to 8).
> - **Section 5** evaluates moving-boundary ($P\,dV$) work across constant-volume, constant-pressure, isothermal, polytropic, linear-spring, and piston-on-stops paths (Worked Examples 9 to 12).
> - **Section 6** applies the closed-system energy balance and ideal-gas specific heats across all five nonflow ideal-gas processes, including polytropic specific heat $C_n$ and the two-term $\Delta S$ rule (Worked Examples 13 to 15).
> - **Section 7** covers closed-system vapor processes (including isenthalpic throttling calorimeters) and incompressible solids and liquids, including compressed-liquid enthalpy approximations and thermal-equilibrium calorimetry (Worked Examples 16 to 19).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and **Appendices A–C**. Open-system steady-flow devices live in [[First Law for Open Systems (Control Volumes)]]; full cycle entropy tables live in [[Entropy]].

**Sources.** Primary textbook spine: Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (McGraw-Hill, 2015), Chapter 2 §§2–1 to 2–8 (pp. 51–100; PDF pp. 78–127) and Chapter 4 §§4–1 to 4–5 (pp. 163–187; PDF pp. 190–214). Philippine board layer: Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer* (pp. 3–5, 8–17, 21–26); Engr. Anthony Vic C. Agulan, *ME 414* Lecture L1.0 (slide 27).

**How to read this pack.** Sections 1 through 4 establish energy accounting, sign conventions, non-boundary work, and device efficiencies. Sections 5 through 7 carry the core closed-system calculations: boundary work integrals, ideal-gas processes, vapor-table energy balances, and calorimetry. Use the Board-Exam Solving Guide after Section 8 for timed problem patterns.

**Assumed background.** System definitions, intensive vs. extensive properties, and pressure scales from [[Introduction, Systems, and Basic Concepts]]; absolute temperature scales from [[Temperature and the Zeroth Law]]; steam-table interpolation and saturation properties from [[Properties of Pure Compressible Substances]]; ideal-gas constants ($R, c_p, c_v, k$) from [[Equations of State; Ideal and Real Gases]] (see [[Thermodynamics 1 Overview]]).

---

## 1. Forms of energy: macroscopic, microscopic, and mechanical

### 1.1 Total, macroscopic, and microscopic energy

Energy appears in thermal, mechanical, kinetic, potential, electric, magnetic, chemical, and nuclear forms, and their sum constitutes the **total energy** $E$ of a system *(Çengel & Boles Ch. 2, §2–2, p. 53)*. Thermodynamics gives no absolute scale for total energy; engineering calculations track **energy changes** $\Delta E$ relative to an arbitrary reference state.

> [!info] Total energy ($E$) and specific total energy ($e$)
> **Total energy** $E$ is the sum of all macroscopic and microscopic energy modes stored within a system. Dividing by system mass $m$ gives the intensive **specific total energy** $e$.
>
> Formula: $e = \dfrac{E}{m} = u + \text{ke} + \text{pe} = u + \dfrac{V^2}{2} + gz$
>
> Units: $E$ in $\text{kJ}$ ($\text{Btu}$); $e$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$)
>
> *(Çengel & Boles Ch. 2, §2–2, pp. 53–54)*

**Macroscopic forms of energy** depend on the system's motion or position relative to an external coordinate frame *(Çengel & Boles Ch. 2, §2–2, p. 53)*:
- **Kinetic energy ($\text{KE}$):** energy possessed by a system because of its bulk velocity $V$:
  $$\text{KE} = m\frac{V^2}{2} \quad (\text{kJ}) \qquad\text{and}\qquad \text{ke} = \frac{V^2}{2} \quad (\text{kJ/kg})$$
- **Potential energy ($\text{PE}$):** energy possessed by a system because of its elevation $z$ in a gravitational field ($g = 9.81\ \text{m/s}^2$ or $32.174\ \text{ft/s}^2$):
  $$\text{PE} = mgz \quad (\text{kJ}) \qquad\text{and}\qquad \text{pe} = gz \quad (\text{kJ/kg})$$

When a fluid flows steadily through a cross-sectional area $A_c$ at average speed $V_{\text{avg}}$, the **mass flow rate** $\dot{m}$ and **energy flow rate** $\dot{E}$ are *(Çengel & Boles Ch. 2, §2–2, p. 54)*:

$$\dot{m} = \rho \dot{V} = \rho A_c V_{\text{avg}} \quad (\text{kg/s}) \qquad\text{and}\qquad \dot{E} = \dot{m}e \quad (\text{kW or kJ/s})$$

**Microscopic forms of energy** are independent of external reference frames and sum into the **internal energy** $U$ ($u = U/m$ per unit mass). Internal energy separates into four physical contributions *(Çengel & Boles Ch. 2, §2–2, pp. 55–57; Capote & Mandawe, p. 4)*:
1. **Sensible energy:** the kinetic energy of individual molecules—molecular translation, rotation, and vibration, plus electron translation, electron spin, and nuclear spin. Higher temperature raises these motions directly.
2. **Latent energy:** the internal energy tied to intermolecular binding forces between phases. Breaking solid bonds into liquid or liquid bonds into vapor requires energy without changing temperature.
3. **Chemical energy:** internal energy stored in atomic bonds within a molecule, released or absorbed when bonds rearrange during combustion or chemical reaction.
4. **Nuclear energy:** the large binding energy inside the atomic nucleus, released by **fission** (splitting heavy nuclei such as $\text{U-235}$) or **fusion** (combining light nuclei such as $\text{H-2}$ into $\text{He-3}$).

> [!tip] Quick fact
> Most closed-system thermodynamic devices (rigid tanks, stationary piston–cylinders) undergo no bulk displacement or acceleration ($\Delta\text{KE} = \Delta\text{PE} = 0$). For any stationary system, the total energy change reduces identically to the internal energy change: $\Delta E = \Delta U$. Also remember the unit conversion $1\ \text{kJ/kg} = 1000\ \text{m}^2/\text{s}^2$, so $V^2/2$ and $gz$ in $\text{m}^2/\text{s}^2$ must be divided by $1000$ before adding to $u$ in $\text{kJ/kg}$. *(Çengel & Boles Ch. 2, §2–2, p. 54)*

![[1.5-01-energy-forms-macro-micro.png|480]]
*Left: decomposition of total energy $E$ into organized macroscopic energy ($\text{KE}, \text{PE}$) and microscopic internal energy ($U$), alongside enthalpy $H = U + PV$. Right: mechanical potential energy drop across an ideal hydraulic turbine. Adapted from Çengel & Boles Ch. 2, Figs. 2–5, 2–7, and 2–14.*

### 1.2 Internal energy, enthalpy, and mechanical energy

Macroscopic kinetic energy is **organized energy**: every molecule moves in the same bulk direction, so a turbine or wheel can extract nearly all of it as shaft work. Microscopic thermal energy is **disorganized** molecular motion; by the Second Law, only a fraction of it can ever be converted into work *(Çengel & Boles Ch. 2, §2–2, p. 56)*.

> [!info] Internal energy ($U$) and enthalpy ($H$)
> **Internal energy** $U$ is the energy stored within a body from the kinetic energies of its constituent particles plus the potential energies of intermolecular, chemical, and nuclear interactions.
>
> **Enthalpy** $H$ is the combination property equal to internal energy plus the product of absolute pressure and volume. Philippine reviewers often describe enthalpy as the heat transferred at constant pressure; that describes one **consequence** valid only for a closed system at constant pressure with no non-boundary work, whereas $H = U + PV$ is the general state definition valid for any state and any process.
>
> Formula: $H = U + PV$ (specific basis: $h = u + Pv$)
>
> Units: $U, H$ in $\text{kJ}$ ($\text{Btu}$); $u, h$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$)
>
> *(Capote & Mandawe, pp. 4–5; Çengel & Boles Ch. 4, §4–2, p. 172)*

For incompressible fluid flow where heat transfer and chemical/nuclear conversion are absent (such as water through a pump or hydraulic turbine, or wind across a rotor), it is convenient to group the energy forms that an ideal mechanical device can convert directly and completely into shaft work as **mechanical energy** $e_{\text{mech}}$ *(Çengel & Boles Ch. 2, §2–2, pp. 58–59)*:

> [!info] Mechanical energy ($e_{\text{mech}}$)
> **Mechanical energy** is the form of energy that can be converted to mechanical work completely and directly by an ideal mechanical device such as an ideal turbine. Thermal energy is excluded because it cannot be converted directly and completely into work.
>
> Formula: $e_{\text{mech}} = \dfrac{P}{\rho} + \dfrac{V^2}{2} + gz$ (rate form: $\dot{E}_{\text{mech}} = \dot{m}e_{\text{mech}}$)
>
> Units: $e_{\text{mech}}$ in $\text{kJ/kg}$ or $\text{J/kg}$; $\dot{E}_{\text{mech}}$ in $\text{kW}$ or $\text{W}$
>
> *(Çengel & Boles Ch. 2, §2–2, pp. 58–59)*

For an incompressible fluid ($\rho = \text{constant}$) flowing between state 1 and state 2, the mechanical energy change is *(Çengel & Boles Ch. 2, §2–2, p. 59)*:

$$\Delta e_{\text{mech}} = \frac{P_2 - P_1}{\rho} + \frac{V_2^2 - V_1^2}{2} + g(z_2 - z_1) \quad (\text{kJ/kg})$$

> [!example] Worked Example 1. Chemical vs. nuclear fuel energy density (Çengel Example 2–1)
> An average car consumes $5\ \text{L}$ of gasoline per day ($\rho = 0.75\ \text{kg/L}$, lower heating value $\text{LHV} = 44{,}000\ \text{kJ/kg}$). Suppose a car were powered instead by $0.1\ \text{kg}$ of $\text{U-235}$, whose complete fission releases $6.73 \times 10^{10}\ \text{kJ/kg}$. Determine how many days this nuclear fuel would last under the same driving demand. *(Çengel & Boles Ch. 2, §2–2, pp. 57–58)*
>
> **Basis.** Average gasoline density $\rho = 0.75\ \text{kg/L}$; $\text{LHV} = 44{,}000\ \text{kJ/kg}$; $\text{U-235}$ fission energy $= 6.73 \times 10^{10}\ \text{kJ/kg}$.
>
> **Step 1. Daily mass and chemical energy of gasoline consumed.**
> $$m_{\text{gasoline}} = \rho V = (0.75\ \text{kg/L})(5\ \text{L/day}) = 3.75\ \text{kg/day}$$
> $$E_{\text{day}} = m_{\text{gasoline}} \cdot \text{LHV} = (3.75\ \text{kg/day})(44{,}000\ \text{kJ/kg}) = 165{,}000\ \text{kJ/day}$$
>
> **Step 2. Total energy available from $0.1\ \text{kg}$ of U-235.**
> $$E_{\text{fuel}} = (0.1\ \text{kg})\left(6.73 \times 10^{10}\ \frac{\text{kJ}}{\text{kg}}\right) = 6.73 \times 10^9\ \text{kJ}$$
>
> **Step 3. Operating duration.**
> $$\text{Days} = \frac{E_{\text{fuel}}}{E_{\text{day}}} = \frac{6.73 \times 10^9\ \text{kJ}}{165{,}000\ \text{kJ/day}} = 40{,}788\ \text{days} \approx 112\ \text{years}$$
>
> > [!success] Answer
> > $40{,}790\ \text{days}$ (about $112\ \text{years}$; Çengel rounds to four significant figures).

> [!example] Worked Example 2. Kinetic energy of wind (Çengel Example 2–2)
> A wind-farm site has steady winds at $V = 8.5\ \text{m/s}$. Determine the wind energy (a) per unit mass, (b) for an air mass of $10\ \text{kg}$, and (c) for an air mass flow rate of $1154\ \text{kg/s}$. *(Çengel & Boles Ch. 2, §2–2, pp. 59–60)*
>
> **Basis.** $1\ \text{J/kg} = 1\ \text{m}^2/\text{s}^2$; $1\ \text{kW} = 1000\ \text{J/s}$.
>
> **Step 1. (a) Specific kinetic energy.**
> $$e = \text{ke} = \frac{V^2}{2} = \frac{(8.5\ \text{m/s})^2}{2}\left(\frac{1\ \text{J/kg}}{1\ \text{m}^2/\text{s}^2}\right) = 36.125\ \text{J/kg}$$
>
> **Step 2. (b) Total energy for $10\ \text{kg}$ of air.**
> $$E = m e = (10\ \text{kg})(36.125\ \text{J/kg}) = 361.25\ \text{J}$$
>
> **Step 3. (c) Power carried by $\dot{m} = 1154\ \text{kg/s}$.**
> $$\dot{E} = \dot{m} e = (1154\ \text{kg/s})(36.125\ \text{J/kg})\left(\frac{1\ \text{kW}}{1000\ \text{J/s}}\right) = 41.69\ \text{kW}$$
>
> > [!success] Answer
> > (a) $36.1\ \text{J/kg}$; (b) $361\ \text{J}$; (c) $41.7\ \text{kW}$ (wind power scales with $\dot{m}V^2 \propto V^3$, since $\dot{m} = \rho A V$).

---

## 2. Energy transfer by heat and work; point vs. path functions

### 2.1 Heat, sensible heat, latent heat, and heat-transfer modes

Energy crosses the boundary of a closed system in only two forms: **heat** and **work** *(Çengel & Boles Ch. 2, §2–3, p. 60)*.

> [!info] Heat ($Q$), heat transfer rate ($\dot{Q}$), and adiabatic process
> **Heat** is the form of energy transferred between two systems (or a system and its surroundings) **by virtue of a temperature difference**. Two systems at the same temperature cannot exchange heat. Heat is energy in transition, recognized only as it crosses a system boundary; once inside a system, it becomes stored internal energy. An **adiabatic process** is any process during which no heat crosses the system boundary ($Q = 0$).
>
> Formula: $q = \dfrac{Q}{m}$, $\qquad Q = \int_{t_1}^{t_2} \dot{Q}\,dt = \dot{Q}\Delta t\ (\text{constant }\dot{Q})$
>
> Units: $Q$ in $\text{kJ}$ ($\text{Btu}$); $q$ in $\text{kJ/kg}$; $\dot{Q}$ in $\text{kW}$ or $\text{kJ/s}$
>
> *(Çengel & Boles Ch. 2, §2–3, pp. 60–62)*

![[Pasted image 20250619001611.png|360]]
*Energy inside a baked potato is stored thermal (internal) energy; it is recognized as heat only as it crosses the system boundary into the surrounding air. From Çengel & Boles Ch. 2, Fig. 2–16, p. 61.*

In engineering calorimetry and board problems, two practical heat-transfer formulas appear continuously *(Capote & Mandawe, pp. 3–4)*:

> [!info] Sensible heat and latent heat
> **Sensible heat** is the heat needed to change the temperature of a body without changing its phase:
> $$Q_s = m c \Delta T$$
> **Latent heat** is the heat needed to change the **phase** of a body without changing its temperature (latent heat of **fusion** between solid and liquid; latent heat of **vaporization** between liquid and gas):
> $$Q_L = \pm m L$$
> where $+$ denotes heat entering (melting or vaporization) and $-$ denotes heat leaving (freezing or condensation).
>
> Reference water values: $c_{\text{water}} = 1.0\ \text{cal}/(\text{g}\cdot{}^\circ\text{C}) = 1.0\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{F}) = 4.186\ \text{kJ}/(\text{kg}\cdot\text{K})$; ice fusion $L_f = 144\ \text{Btu/lbm} = 334\ \text{kJ/kg} = 80\ \text{cal/g}$; water vaporization at $1\ \text{atm}$ ($100{}^\circ\text{C}$), $L_v = 970\ \text{Btu/lbm} = 2257\ \text{kJ/kg} = 540\ \text{cal/g}$.
>
> *(Capote & Mandawe, pp. 3–4)*

> [!tip] Quick fact
> An **adiabatic** boundary can occur in two ways: the system is perfectly insulated so negligible heat crosses, or both the system and surroundings sit at the exact same temperature so there is no driving temperature difference. Adiabatic ($Q = 0$) does **not** guarantee constant temperature: compressing an insulated gas raises its temperature by work input. *(Çengel & Boles Ch. 2, §2–3, p. 61)*

Heat crosses boundaries through three physical mechanisms *(Çengel & Boles Ch. 2, §2–8, pp. 90–94)*:
- **Conduction** (Fourier's law, $\dot{Q}_{\text{cond}} = -k_t A \frac{dT}{dx}$): energy transfer from more energetic to less energetic adjacent particles by lattice vibration and free electrons in solids, or molecular collisions in fluids.
- **Convection** (Newton's law of cooling, $\dot{Q}_{\text{conv}} = h A (T_s - T_f)$): combined conduction and bulk fluid motion (forced by a fan/pump or natural by buoyancy).
- **Radiation** (Stefan–Boltzmann law, $\dot{Q}_{\text{rad}} = \varepsilon \sigma A (T_s^4 - T_{\text{surr}}^4)$, $\sigma = 5.67 \times 10^{-8}\ \text{W}/(\text{m}^2\cdot\text{K}^4)$): electromagnetic photon emission requiring no intervening medium.

### 2.2 Work, sign conventions, and point vs. path functions

Any energy transfer across a system boundary that is **not** driven by a temperature difference is **work** *(Çengel & Boles Ch. 2, §2–4, p. 62)*. A rising piston, a rotating shaft, or electrons crossing a boundary wire all constitute work interactions. On a unit-mass basis, specific work is $w = W/m$ ($\text{kJ/kg}$), and the time rate of doing work is **power** $\dot{W} = W/\Delta t$ ($\text{kW}$).

Because heat and work are directional quantities, engineers use one of two equivalent conventions *(Çengel & Boles Ch. 2, §2–4, p. 63)*:
1. **Formal sign convention (classical & Capote–Mandawe):** Heat transferred **to** a system ($Q_{\text{in}}$) is positive ($+$) and heat **from** a system ($Q_{\text{out}}$) is negative ($-$); work done **by** a system ($W_{\text{out}}$) is positive ($+$) and work done **on** a system ($W_{\text{in}}$) is negative ($-$). This matches heat-engine intuition ($Q_{\text{in}} > 0$ produces $W_{\text{out}} > 0$) and enters the First Law as $Q - W = \Delta E$.
2. **Subscript (`in`/`out`) convention (Çengel):** Write magnitudes with explicit direction subscripts ($Q_{\text{in}}, Q_{\text{out}}, W_{\text{in}}, W_{\text{out}}$) inside $E_{\text{in}} - E_{\text{out}} = \Delta E$ so nested minus signs disappear. If an assumed direction solves to a negative number, the actual transfer flows the opposite way.

> [!warning] Sign-convention conflict across disciplines
> Thermodynamics writes $Q - W = \Delta U$ with **work out positive** ($W_{\text{out}} > 0$), whereas physics/chemistry textbooks often write $\Delta U = Q + W$ with **work in positive** ($W_{\text{on}} > 0$). Board problems in ME thermodynamics always treat **expansion work done by a gas as positive** and **compression work done on a gas as negative**. Check the sign of $W$ before substituting into $Q = \Delta U + W$.

![[1.5-02-heat-work-path-sign.png|480]]
*Left: formal sign convention vs. `in`/`out` energy accounting across a closed boundary. Right: point vs. path functions—Paths A and B share identical endpoints and $\Delta V = 3\ \text{m}^3$, but deliver different boundary works ($8\ \text{kJ}$ vs. $12\ \text{kJ}$). Adapted from Çengel & Boles Ch. 2, Figs. 2–21 and 2–22, p. 63.*

> [!info] Point functions vs. path functions
> **Point functions** (state properties such as $P, V, T, U, H, S$) depend only on the equilibrium state and possess **exact differentials** ($dV, dU$): $\int_1^2 dV = V_2 - V_1 = \Delta V$, independent of the path.
>
> **Path functions** (transfer quantities: heat $Q$ and work $W$) depend on the process path as well as the endpoints and possess **inexact differentials** ($\delta Q, \delta W$): $\int_1^2 \delta W = W_{12}$ (never $\Delta W$ or $W_2 - W_1$, because a system contains energy, never heat or work).
>
> *(Çengel & Boles Ch. 2, §2–4, pp. 63–64)*

**How boundary choice turns work into heat (and vice versa):** Whether an interaction counts as $Q$ or $W$ depends strictly on where you draw the system boundary *(Çengel & Boles Ch. 2, §2–3 & §2–4, Examples 2–3 to 2–6, pp. 64–65)*:

| Scenario (Çengel Example) | System boundary choice | Heat ($Q$) | Work ($W$) | Energy change ($\Delta U$) |
|---|---|---|---|---|
| **Ex. 2–3:** Candle burning in insulated room | Room air + candle | $0$ (adiabatic wall) | $0$ | $0$ (chemical $U \to$ sensible $U$) |
| **Ex. 2–4:** Potato baking in $200{}^\circ\text{C}$ oven | Potato (skin = boundary) | $Q_{\text{in}} > 0$ ($\Delta T$ drives transfer) | $0$ (neglect expansion) | $\Delta U = Q_{\text{in}} > 0$ |
| **Ex. 2–5:** Electric oven **including** heater element | Oven interior + heating wire | $0$ (insulated wall) | $W_{e,\text{in}} > 0$ (electrons cross boundary) | $\Delta U = W_{e,\text{in}} > 0$ |
| **Ex. 2–6:** Electric oven air **excluding** heater element | Air only (boundary wraps outer surface of wire) | $Q_{\text{in}} > 0$ ($\Delta T$ from wire to air) | $0$ (no electrons cross boundary) | $\Delta U = Q_{\text{in}} > 0$ |

---

## 3. Mechanical and nonmechanical forms of work

### 3.1 Electrical work and mechanical work forms

Work requires a **force acting through a distance** (mechanical work) or charge moving across a **potential difference** (electrical work). When $N$ coulombs of charge cross a potential difference $\mathbf{V}$ with current $I$, **electrical work** and **electrical power** are *(Çengel & Boles Ch. 2, §2–4, p. 65)*:

$$\dot{W}_e = \mathbf{V}I = I^2 R = \frac{\mathbf{V}^2}{R} \quad (\text{W}) \qquad\text{and}\qquad W_e = \int_1^2 \mathbf{V}I\,dt = \mathbf{V}I\Delta t\ (\text{constant }\mathbf{V}, I)$$

Mechanical work forms follow $W = \int F\,ds$ specialized to each physical mechanism *(Çengel & Boles Ch. 2, §2–5, pp. 66–69)*:

| Mechanical work form | Physical mechanism | Governing formula | Key unit checks |
|---|---|---|---|
| **Rotating shaft work** | Constant torque $T = Fr$ over $n$ revolutions ($\dot{n}$ rev/s) | $W_{\text{sh}} = 2\pi n T$, $\quad \dot{W}_{\text{sh}} = 2\pi \dot{n} T$ | $\dot{n}$ in $\text{rev/s}$ ($\text{rpm}/60$); $1\ \text{kJ} = 1000\ \text{N}\cdot\text{m}$ |
| **Linear spring work** | Spring force $F = kx$ from $x_1$ to $x_2$ (zero at rest) | $W_{\text{spring}} = \dfrac{1}{2}k(x_2^2 - x_1^2)$ | $k$ in $\text{kN/m}$, $x$ in $\text{m} \to \text{kJ}$ |
| **Elastic solid bar** | Normal stress $\sigma_n = F/A$ stretching length $L$ | $W_{\text{elastic}} = \int_1^2 \sigma_n A\,dx$ | Same $F$-$x$ area structure as linear spring |
| **Surface tension work** | Stretching a liquid film of surface tension $\sigma_s$ | $W_{\text{surface}} = \int_1^2 \sigma_s\,dA = 2b\sigma_s\Delta x$ | Factor $2$ accounts for top and bottom film surfaces |
| **Gravitational (raising)** | Lifting mass $m$ vertically by $\Delta z$ at constant speed | $W_g = mg(z_2 - z_1)$, $\quad \dot{W}_g = mgV_{\text{vertical}}$ | $1\ \text{kJ/kg} = 1000\ \text{m}^2/\text{s}^2$ |
| **Acceleration work** | Accelerating mass $m$ from $V_1$ to $V_2$ | $W_a = \dfrac{1}{2}m(V_2^2 - V_1^2)$ | Divide $\text{m}^2/\text{s}^2$ by $1000$ for $\text{kJ/kg}$ |

![[1.5-03-mechanical-work-forms.png|480]]
*Three common mechanical work modes: (a) rotating shaft transmitting torque $T = Fr$ at speed $\dot{n}$, (b) linear spring work equal to the trapezoidal area under $F = kx$, and (c) stretching a liquid film with two active surfaces ($dA = 2b\,dx$). Adapted from Çengel & Boles Ch. 2, Figs. 2–29, 2–31, and 2–34.*

### 3.2 Nonflow vs. steady-flow reversible work

For a simple compressible fluid undergoing an **internally reversible** process, boundary-displacement work differs sharply depending on whether the system is closed (nonflow) or open (steady-flow) *(Capote & Mandawe, p. 5)*:

> [!info] Nonflow work ($W_n$) vs. steady-flow work ($W_s$)
> **Nonflow work** $W_n$ (also written $W_b$) is the reversible moving-boundary work in a closed system:
> $$W_n = \int_1^2 P\,dV \quad\xrightarrow{\ P = C\ }\quad W_n = P(V_2 - V_1)$$
> **Steady-flow work** $W_s$ is the reversible shaft work of an open control volume (with negligible $\Delta\text{KE}$ and $\Delta\text{PE}$):
> $$W_s = -\int_1^2 V\,dP \quad\xrightarrow{\ V = C\ }\quad W_s = V(P_1 - P_2)$$
>
> *(Capote & Mandawe, p. 5; see [[First Law for Open Systems (Control Volumes)]] for the full open-system SFEE derivation)*

> [!tip] Quick fact
> Look at the two differentials side by side: in a closed piston–cylinder, constant **volume** gives $W_n = 0$ and constant **pressure** gives $P(V_2 - V_1)$. In a steady-flow pump or compressor, constant **pressure** gives $W_s = 0$ and constant **volume** (incompressible liquid pump) gives $W_s = V(P_1 - P_2) = -\dot{V}\Delta P$. *(Capote & Mandawe, p. 5)*

> [!example] Worked Example 3. Shaft power transmission (Çengel Example 2–7)
> Determine the power transmitted through the shaft of a car when the torque applied is $200\ \text{N}\cdot\text{m}$ and the shaft rotates at $4000\ \text{rpm}$. *(Çengel & Boles Ch. 2, §2–5, p. 67)*
>
> **Basis.** Constant torque $T = 200\ \text{N}\cdot\text{m}$; $\dot{n} = 4000\ \text{rpm}$; $1\ \text{hp} = 0.7457\ \text{kW}$.
>
> **Step 1. Convert speed to revolutions per second and evaluate shaft power.**
> $$\dot{W}_{\text{sh}} = 2\pi \dot{n} T = (2\pi)\left(\frac{4000\ \text{rev/min}}{60\ \text{s/min}}\right)(200\ \text{N}\cdot\text{m})\left(\frac{1\ \text{kJ}}{1000\ \text{N}\cdot\text{m}}\right) = 83.78\ \text{kW}$$
>
> **Step 2. Convert to mechanical horsepower.**
> $$\dot{W}_{\text{sh,hp}} = \frac{83.78\ \text{kW}}{0.7457\ \text{kW/hp}} = 112.4\ \text{hp}$$
>
> > [!success] Answer
> > $83.8\ \text{kW}$ ($112\ \text{hp}$).

> [!example] Worked Example 4. Power required to climb a hill (Çengel Example 2–8)
> A $1200\text{-kg}$ car cruises steadily on a level road at $90\ \text{km/h}$ and starts climbing a $30{}^\circ$ slope at the same speed. Determine the additional engine power required for the climb. *(Çengel & Boles Ch. 2, §2–5, p. 69)*
>
> **Basis.** $m = 1200\ \text{kg}$; $g = 9.81\ \text{m/s}^2$; $V = 90\ \text{km/h}$; $\theta = 30{}^\circ$; $1\ \text{m/s} = 3.6\ \text{km/h}$.
>
> **Step 1. Vertical climb velocity.**
> $$V_{\text{vertical}} = V \sin 30{}^\circ = \left(\frac{90\ \text{km/h}}{3.6\ \text{km/h per m/s}}\right)(0.5) = 12.50\ \text{m/s}$$
>
> **Step 2. Rate of potential energy increase (additional power).**
> $$\dot{W}_g = mgV_{\text{vertical}} = (1200\ \text{kg})(9.81\ \text{m/s}^2)(12.50\ \text{m/s})\left(\frac{1\ \text{kW}}{1000\ \text{N}\cdot\text{m/s}}\right) = 147.15\ \text{kW} \quad (197.3\ \text{hp})$$
>
> > [!success] Answer
> > $147\ \text{kW}$ ($197\ \text{hp}$).

> [!example] Worked Example 5. Power required to accelerate a car (Çengel Example 2–9)
> Determine the average power required to accelerate a $900\text{-kg}$ car from rest to $80\ \text{km/h}$ in $20\ \text{s}$ on a level road. *(Çengel & Boles Ch. 2, §2–5, p. 69)*
>
> **Basis.** $m = 900\ \text{kg}$; $V_1 = 0$; $V_2 = 80\ \text{km/h}$; $\Delta t = 20\ \text{s}$; neglect rolling and aerodynamic drag.
>
> **Step 1. Convert final velocity and compute kinetic energy change.**
> $$V_2 = \frac{80\ \text{km/h}}{3.6\ \text{km/h per m/s}} = 22.22\ \text{m/s}$$
> $$W_a = \frac{1}{2}m(V_2^2 - V_1^2) = \frac{1}{2}(900\ \text{kg})\left[(22.22\ \text{m/s})^2 - 0\right]\left(\frac{1\ \text{kJ/kg}}{1000\ \text{m}^2/\text{s}^2}\right) = 222.2\ \text{kJ}$$
>
> **Step 2. Divide by acceleration time.**
> $$\dot{W}_a = \frac{W_a}{\Delta t} = \frac{222.2\ \text{kJ}}{20\ \text{s}} = 11.11\ \text{kW} \quad (14.9\ \text{hp})$$
>
> > [!success] Answer
> > $11.1\ \text{kW}$ ($14.9\ \text{hp}$).

---

## 4. The First Law of Thermodynamics and energy conversion efficiencies

### 4.1 Conservation of energy for closed systems and cycles

The **First Law of Thermodynamics** (conservation of energy) states that during an interaction, energy can change from one form to another, but the total amount of energy remains constant *(Çengel & Boles Ch. 2, §2–6, pp. 70–72; Agulan L1.0, slide 27)*.

> [!info] First Law of Thermodynamics (conservation of energy)
> Energy can neither be created nor destroyed; it can only be **converted** from one form to another or **transferred** across a boundary.[^first-law]
>
> General energy balance: $E_{\text{in}} - E_{\text{out}} = \Delta E_{\text{system}}$ ($\text{kJ}$), $\quad \dot{E}_{\text{in}} - \dot{E}_{\text{out}} = \dfrac{dE_{\text{system}}}{dt}$ ($\text{kW}$)
>
> Closed stationary system: $Q - W = \Delta U + \Delta\text{KE} + \Delta\text{PE} \xrightarrow{\text{stationary}} Q = \Delta U + W_n$
>
> Complete cycle ($\Delta E = 0$): $Q_{\text{net,in}} = W_{\text{net,out}}$ ($\dot{Q}_{\text{net,in}} = \dot{W}_{\text{net,out}}$)
>
> *(Çengel & Boles Ch. 2, §2–6, pp. 72–74; Agulan L1.0, slide 27)*

For any simple compressible system without magnetic, electric, or surface-tension storage effects, the total energy change splits into internal, kinetic, and potential parts *(Çengel & Boles Ch. 2, §2–6, p. 72)*:

$$\Delta E_{\text{system}} = \Delta U + \Delta\text{KE} + \Delta\text{PE} = m(u_2 - u_1) + \frac{1}{2}m(V_2^2 - V_1^2) + mg(z_2 - z_1)$$

Because a closed system allows no mass transfer across its boundary ($E_{\text{mass,in}} = E_{\text{mass,out}} = 0$), the explicit closed-system energy balance in `in`/`out` form is:

$$(Q_{\text{in}} - Q_{\text{out}}) + (W_{\text{in}} - W_{\text{out}}) = \Delta U + \Delta\text{KE} + \Delta\text{PE}$$

For a **complete cycle**, the system returns to its initial state ($E_2 = E_1$). Every property change—including $\Delta U_{\text{cycle}}$—vanishes, so $Q_{\text{net,in}} = W_{\text{net,out}}$ *(Çengel & Boles Ch. 2, §2–6, p. 74)*.

![[1.5-04-first-law-energy-balance.png|480]]
*Left: closed-system cyclic path on $P$–$V$ where $\Delta E = 0$ enforces $W_{\text{net,out}} = Q_{\text{net,in}}$. Right: energy flow and multiplying efficiencies across the hydraulic turbine–generator chain of Worked Example 7. Adapted from Çengel & Boles Ch. 2, Figs. 2–42 and 2–52.*

### 4.2 Energy conversion, mechanical, and electrical efficiencies

Every real conversion device loses a fraction of its input energy, quantified by **efficiency** $\eta = \text{desired output} / \text{required input}$ *(Çengel & Boles Ch. 2, §2–7, pp. 78–83)*:

- **Combustion efficiency:** $\eta_{\text{combustion}} = Q / \text{HV}$, where fuel heating value is either **HHV** (Higher Heating Value: $\text{H}_2\text{O}$ in flue products condensed as liquid) or **LHV** (Lower Heating Value: $\text{H}_2\text{O}$ leaves as vapor).
- **Overall power plant efficiency:** $\eta_{\text{overall}} = \eta_{\text{combustion}} \eta_{\text{thermal}} \eta_{\text{generator}} = \dfrac{\dot{W}_{\text{net,electric}}}{\text{HHV} \times \dot{m}_{\text{fuel}}}$ (up to $\approx 60\%$ in combined-cycle plants, $34\text{–}40\%$ in diesel engines, $26\text{–}30\%$ in spark-ignition cars).
- **Pump and turbine mechanical efficiencies:**
  $$\eta_{\text{pump}} = \frac{\Delta\dot{E}_{\text{mech,fluid}}}{\dot{W}_{\text{shaft,in}}} = \frac{\dot{W}_{\text{pump},u}}{\dot{W}_{\text{pump}}} \qquad\text{and}\qquad \eta_{\text{turbine}} = \frac{\dot{W}_{\text{shaft,out}}}{|\Delta\dot{E}_{\text{mech,fluid}}|} = \frac{\dot{W}_{\text{turbine}}}{\dot{W}_{\text{turbine},e}}$$
- **Motor and generator efficiencies:** $\eta_{\text{motor}} = \dot{W}_{\text{shaft,out}} / \dot{W}_{\text{elec,in}}$ and $\eta_{\text{generator}} = \dot{W}_{\text{elec,out}} / \dot{W}_{\text{shaft,in}}$.
- **Combined efficiencies:**
  $$\eta_{\text{pump-motor}} = \eta_{\text{pump}}\eta_{\text{motor}} = \frac{\Delta\dot{E}_{\text{mech,fluid}}}{\dot{W}_{\text{elec,in}}} \qquad\text{and}\qquad \eta_{\text{turbine-gen}} = \eta_{\text{turbine}}\eta_{\text{generator}} = \frac{\dot{W}_{\text{elec,out}}}{|\Delta\dot{E}_{\text{mech,fluid}}|}$$

> [!tip] Quick fact
> When comparing a standard electric motor ($\eta_{\text{st}}$) against a high-efficiency motor ($\eta_{\text{eff}}$) delivering the same rated shaft output $\dot{W}_{\text{shaft}}$, electric power input is $\dot{W}_{\text{shaft}}/\eta$, so annual energy saved over $H$ operating hours at load factor $LF$ is $\Delta E = \dot{W}_{\text{shaft}} \cdot H \cdot LF \left(\frac{1}{\eta_{\text{st}}} - \frac{1}{\eta_{\text{eff}}}\right)$. *(Çengel & Boles Ch. 2, §2–7, p. 84)*

> [!example] Worked Example 6. Cooling a stirred fluid in a rigid tank (Çengel Example 2–10)
> A rigid tank contains a hot fluid with initial internal energy $U_1 = 800\ \text{kJ}$. During cooling, the fluid loses $500\ \text{kJ}$ of heat while a paddle wheel does $100\ \text{kJ}$ of shaft work on the fluid. Neglecting energy stored in the paddle wheel, find the final internal energy $U_2$. *(Çengel & Boles Ch. 2, §2–6, pp. 74–75)*
>
> **Basis.** Closed stationary rigid tank ($\Delta V = 0 \implies W_b = 0$; $\Delta\text{KE} = \Delta\text{PE} = 0 \implies \Delta E = \Delta U$).
>
> **Step 1. Apply closed-system energy balance ($E_{\text{in}} - E_{\text{out}} = \Delta U$).**
> $$W_{\text{sh,in}} - Q_{\text{out}} = U_2 - U_1$$
>
> **Step 2. Substitute given magnitudes.**
> $$100\ \text{kJ} - 500\ \text{kJ} = U_2 - 800\ \text{kJ}$$
> $$U_2 = 800\ \text{kJ} - 400\ \text{kJ} = 400\ \text{kJ}$$
>
> > [!success] Answer
> > $U_2 = 400\ \text{kJ}$.

> [!example] Worked Example 7. Performance of a hydraulic turbine–generator (Çengel Example 2–15)
> A hydraulic turbine–generator sits $70\ \text{m}$ below the free surface of a large reservoir supplying water at $\dot{m} = 1500\ \text{kg/s}$. The turbine shaft delivers $800\ \text{kW}$ and the generator produces $750\ \text{kW}$ of electricity. Determine (a) the turbine efficiency and (b) the combined turbine–generator efficiency. *(Çengel & Boles Ch. 2, §2–7, pp. 83–84)*
>
> **Basis.** Reservoir surface (1) and turbine exit (2) both at atmospheric pressure ($P_1 = P_2$), $V_1 \approx 0$, neglect exit kinetic energy ($V_2 \approx 0$), $z_1 - z_2 = 70\ \text{m}$, $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Rate of mechanical energy supplied by the water.**
> $$|\Delta e_{\text{mech,fluid}}| = g(z_1 - z_2) = (9.81\ \text{m/s}^2)(70\ \text{m})\left(\frac{1\ \text{kJ/kg}}{1000\ \text{m}^2/\text{s}^2}\right) = 0.6867\ \text{kJ/kg}$$
> $$|\Delta\dot{E}_{\text{mech,fluid}}| = \dot{m}|\Delta e_{\text{mech}}| = (1500\ \text{kg/s})(0.6867\ \text{kJ/kg}) = 1030.1\ \text{kW}$$
>
> **Step 2. Turbine and combined turbine–generator efficiencies.**
> $$\eta_{\text{turbine}} = \frac{\dot{W}_{\text{shaft,out}}}{|\Delta\dot{E}_{\text{mech,fluid}}|} = \frac{800\ \text{kW}}{1030.1\ \text{kW}} = 0.7767 = 77.7\%$$
> $$\eta_{\text{turbine-gen}} = \frac{\dot{W}_{\text{elec,out}}}{|\Delta\dot{E}_{\text{mech,fluid}}|} = \frac{750\ \text{kW}}{1030.1\ \text{kW}} = 0.7281 = 72.8\%$$
>
> > [!success] Answer
> > (a) $\eta_{\text{turbine}} = 77.7\%$ ($77.6\%$ if $0.6867$ is rounded early to $0.687\ \text{kJ/kg}$ as in Çengel); (b) $\eta_{\text{turbine-gen}} = 72.8\%$ ($72.7\%$ with early rounding).

> [!example] Worked Example 8. Energy savings and payback of a high-efficiency motor (Çengel Example 2–16)
> A $60\text{-hp}$ electric motor ($89.0\%$ efficient) is replaced by a $93.2\%$ high-efficiency motor operating $3500\ \text{h/yr}$ at full load ($LF = 1$). Electricity costs $\$0.08/\text{kWh}$, and the two motors cost $\$4520$ and $\$5160$. Determine the annual energy saved, annual cost saved, and simple payback period. *(Çengel & Boles Ch. 2, §2–7, pp. 84–85)*
>
> **Basis.** Rated shaft power $\dot{W}_{\text{rated}} = 60\ \text{hp} \times 0.7457\ \text{kW/hp} = 44.742\ \text{kW}$; $H = 3500\ \text{h/yr}$.
>
> **Step 1. Annual electric energy savings.**
> $$\text{Energy saved} = \dot{W}_{\text{rated}} H (LF)\left(\frac{1}{\eta_{\text{st}}} - \frac{1}{\eta_{\text{eff}}}\right) = (44.742\ \text{kW})(3500\ \text{h/yr})(1)\left(\frac{1}{0.890} - \frac{1}{0.932}\right) = 7929\ \text{kWh/yr}$$
>
> **Step 2. Annual cost savings and simple payback.**
> $$\text{Cost saved} = (7929\ \text{kWh/yr})(\$0.08/\text{kWh}) = \$634.33/\text{yr}$$
> $$\text{Payback} = \frac{\$5160 - \$4520}{\$634.33/\text{yr}} = \frac{\$640}{\$634.33/\text{yr}} = 1.01\ \text{yr}$$
>
> > [!success] Answer
> > $7929\ \text{kWh/yr}$ saved, $\$634/\text{yr}$ saved, simple payback $= 1.01\ \text{years}$.

---

## 5. Moving boundary ($P\,dV$) work in closed systems

### 5.1 Quasi-equilibrium boundary work and $P$–$V$ area

In a piston–cylinder device, expanding or compressing gas pushes against the moving inner face of the piston. For a **quasi-equilibrium (quasi-static) process**, the gas pressure $P$ stays uniform throughout the cylinder at every instant, so an infinitesimal piston stroke $ds = dV/A$ produces differential boundary work *(Çengel & Boles Ch. 4, §4–1, pp. 164–165)*:

$$\delta W_b = F\,ds = PA\,ds = P\,dV \qquad\implies\qquad W_b = \int_1^2 P\,dV \quad (\text{kJ})$$

Because absolute pressure $P$ is always positive, $W_b > 0$ during expansion ($dV > 0$, work output) and $W_b < 0$ during compression ($dV < 0$, work input). On a $P$–$V$ diagram, $\int_1^2 P\,dV$ equals the **area under the process curve**; on a $P$–$v$ diagram, the area represents specific boundary work $w_b$ ($\text{kJ/kg}$).

For a real internal-combustion engine, boundary work done by the gas overcomes piston friction, pushes back atmospheric air, and turns the crankshaft *(Çengel & Boles Ch. 4, §4–1, p. 166)*:

$$W_b = W_{\text{friction}} + W_{\text{atm}} + W_{\text{crank}} = \int_1^2 (F_{\text{friction}} + P_{\text{atm}}A + F_{\text{crank}})\,dx$$

> [!tip] Quick fact
> Evaluating $W_b = \int_1^2 P\,dV$ requires knowing $P = f(V)$ along the path:
> - **Constant volume ($V = C$):** $W_b = 0$.
> - **Constant pressure ($P = P_0$):** $W_b = P_0(V_2 - V_1) = mP_0(v_2 - v_1)$.
> - **Isothermal ideal gas ($PV = mRT_0 = C$):** $W_b = P_1 V_1 \ln(V_2/V_1) = mRT_0 \ln(V_2/V_1) = P_1 V_1 \ln(P_1/P_2)$.
> - **Polytropic ($PV^n = C$, $n \neq 1$):** $W_b = \dfrac{P_2 V_2 - P_1 V_1}{1 - n}$ (for any substance); for an ideal gas, $W_b = \dfrac{mR(T_2 - T_1)}{1 - n}$.
> *(Çengel & Boles Ch. 4, §4–1, pp. 166–168)*

![[1.5-05-boundary-work-spring-stops.png|480]]
*Computed $P$–$V$ work areas for two standard board setups. Left: linear-spring expansion (Worked Example 11) splits into a constant-pressure rectangle (Region I, $10\ \text{kJ}$) and a spring triangle (Region II, $3\ \text{kJ}$). Right: piston resting on stops (Worked Example 12) rises vertically at constant volume ($W_{12} = 0$) to lift-off pressure $350\ \text{kPa}$, then expands isobarically ($W_{23} = 140\ \text{kJ}$).*

### 5.2 Boundary work worked examples (constant-$P$, isothermal, spring, and stops)

> [!example] Worked Example 9. Constant-pressure steam expansion in English units (Çengel Example 4–2)
> A frictionless piston–cylinder device contains $10\ \text{lbm}$ of steam at $60\ \text{psia}$ and $320{}^\circ\text{F}$. Heat is added at constant pressure until $T_2 = 400{}^\circ\text{F}$. Determine the boundary work done by the steam. *(Çengel & Boles Ch. 4, §4–1, pp. 166–167)*
>
> **Basis.** Quasi-equilibrium constant-pressure expansion ($P_0 = 60\ \text{psia}$); superheated steam Table A–6E: $v_1 = 7.4863\ \text{ft}^3/\text{lbm}$ at $(60\ \text{psia}, 320{}^\circ\text{F})$, $v_2 = 8.3548\ \text{ft}^3/\text{lbm}$ at $(60\ \text{psia}, 400{}^\circ\text{F})$; conversion $1\ \text{Btu} = 5.404\ \text{psia}\cdot\text{ft}^3$.
>
> **Step 1. Apply constant-pressure boundary work formula.**
> $$W_b = P_0(V_2 - V_1) = m P_0 (v_2 - v_1)$$
>
> **Step 2. Substitute mass, pressure, specific volumes, and English energy conversion.**
> $$W_b = (10\ \text{lbm})(60\ \text{psia})(8.3548 - 7.4863)\ \frac{\text{ft}^3}{\text{lbm}}\left(\frac{1\ \text{Btu}}{5.404\ \text{psia}\cdot\text{ft}^3}\right) = 96.43\ \text{Btu}$$
>
> > [!success] Answer
> > $W_b = 96.4\ \text{Btu}$ (positive: work done by the steam).

> [!example] Worked Example 10. Isothermal compression of air (Çengel Example 4–3)
> A piston–cylinder device initially contains $0.4\ \text{m}^3$ of air at $100\ \text{kPa}$ and $80{}^\circ\text{C}$. The air is compressed isothermally in a quasi-equilibrium manner to $0.1\ \text{m}^3$. Determine the boundary work. *(Çengel & Boles Ch. 4, §4–1, pp. 167–168)*
>
> **Basis.** Air behaves as an ideal gas at $100\ \text{kPa}, 80{}^\circ\text{C}$ ($353.15\ \text{K}$); $PV = mRT_0 = C$; $1\ \text{kJ} = 1\ \text{kPa}\cdot\text{m}^3$.
>
> **Step 1. Integrate $P\,dV$ along $PV = P_1 V_1$.**
> $$W_b = \int_1^2 \frac{P_1 V_1}{V}\,dV = P_1 V_1 \ln\left(\frac{V_2}{V_1}\right)$$
>
> **Step 2. Substitute numerical values.**
> $$W_b = (100\ \text{kPa})(0.4\ \text{m}^3)\ln\left(\frac{0.1\ \text{m}^3}{0.4\ \text{m}^3}\right)\left(\frac{1\ \text{kJ}}{1\ \text{kPa}\cdot\text{m}^3}\right) = -55.45\ \text{kJ}$$
>
> > [!success] Answer
> > $W_b = -55.5\ \text{kJ}$ (negative: $55.5\ \text{kJ}$ of compression work done on the air).

> [!example] Worked Example 11. Expansion of a gas against a linear spring (Çengel Example 4–4)
> A piston–cylinder device contains $0.05\ \text{m}^3$ of gas at $200\ \text{kPa}$. A linear spring ($k = 150\ \text{kN/m}$) touches the piston with zero initial force. Heat is transferred until the volume doubles ($A = 0.25\ \text{m}^2$). Determine (a) final pressure, (b) total work done by the gas, and (c) work done to compress the spring. *(Çengel & Boles Ch. 4, §4–1, pp. 169–170)*
>
> **Basis.** Quasi-equilibrium expansion; linear spring ($F = kx$, $x_1 = 0$); $V_2 = 2V_1 = 0.10\ \text{m}^3$.
>
> **Step 1. (a) Piston travel, spring force, and final pressure.**
> $$x_2 = \frac{V_2 - V_1}{A} = \frac{0.10\ \text{m}^3 - 0.05\ \text{m}^3}{0.25\ \text{m}^2} = 0.20\ \text{m}$$
> $$F_{\text{spring}} = k x_2 = (150\ \text{kN/m})(0.20\ \text{m}) = 30\ \text{kN}$$
> $$P_{\text{spring}} = \frac{F_{\text{spring}}}{A} = \frac{30\ \text{kN}}{0.25\ \text{m}^2} = 120\ \text{kPa} \implies P_2 = P_1 + P_{\text{spring}} = 200 + 120 = 320\ \text{kPa}$$
>
> **Step 2. (b) Total boundary work from trapezoidal $P$–$V$ area.**
> $$W_{\text{total}} = \frac{P_1 + P_2}{2}(V_2 - V_1) = \frac{(200 + 320)\ \text{kPa}}{2}(0.10 - 0.05)\ \text{m}^3\left(\frac{1\ \text{kJ}}{1\ \text{kPa}\cdot\text{m}^3}\right) = 13.0\ \text{kJ}$$
>
> **Step 3. (c) Work done against the spring (triangular $P$–$V$ area or $\frac{1}{2}kx_2^2$).**
> $$W_{\text{spring}} = \frac{1}{2}(320 - 200)\ \text{kPa}(0.05\ \text{m}^3) = \frac{1}{2}(150\ \text{kN/m})(0.20\ \text{m})^2 = 3.0\ \text{kJ}$$
>
> > [!success] Answer
> > (a) $P_2 = 320\ \text{kPa}$; (b) $W_{\text{total}} = 13\ \text{kJ}$; (c) $W_{\text{spring}} = 3\ \text{kJ}$ (the remaining $10\ \text{kJ}$ lifts the piston and pushes back the atmosphere).

> [!example] Worked Example 12. Heating air in a piston–cylinder resting on stops (Çengel Example 4–10)
> A piston–cylinder device initially contains $400\ \text{L}$ ($0.4\ \text{m}^3$) of air at $150\ \text{kPa}$ and $27{}^\circ\text{C}$, resting on a set of stops. A pressure of $350\ \text{kPa}$ is required to lift the piston. The air is heated until its volume doubles ($0.8\ \text{m}^3$). Determine (a) final temperature, (b) work done by the air, and (c) total heat transferred to the air. *(Çengel & Boles Ch. 4, §4–4, pp. 182–183)*
>
> **Basis.** Air ideal gas ($R = 0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$); stationary system ($\Delta E = \Delta U$); process $1 \to 2$ at constant volume ($0.4\ \text{m}^3$) until $P_2 = 350\ \text{kPa}$, then $2 \to 3$ at constant pressure ($350\ \text{kPa}$) to $V_3 = 0.8\ \text{m}^3$; Table A–17 air internal energies $u_{@300\ \text{K}} = 214.07\ \text{kJ/kg}$ and $u_{@1400\ \text{K}} = 1113.52\ \text{kJ/kg}$.
>
> **Step 1. (a) Final temperature $T_3$ using the ideal-gas state relation ($T_1 = 27 + 273 = 300\ \text{K}$).**
> $$\frac{P_1 V_1}{T_1} = \frac{P_3 V_3}{T_3} \implies \frac{(150\ \text{kPa})(0.4\ \text{m}^3)}{300\ \text{K}} = \frac{(350\ \text{kPa})(0.8\ \text{m}^3)}{T_3} \implies T_3 = 1400\ \text{K}$$
>
> **Step 2. (b) Boundary work ($W_{12} = 0$ on stops; isobaric $2 \to 3$).**
> $$W_{13} = W_{12} + W_{23} = 0 + P_2(V_3 - V_2) = (350\ \text{kPa})(0.8\ \text{m}^3 - 0.4\ \text{m}^3)\left(\frac{1\ \text{kJ}}{1\ \text{kPa}\cdot\text{m}^3}\right) = 140.0\ \text{kJ}$$
>
> **Step 3. (c) Air mass and closed-system energy balance ($Q_{\text{in}} - W_{13} = \Delta U$).**
> $$m = \frac{P_1 V_1}{R T_1} = \frac{(150\ \text{kPa})(0.4\ \text{m}^3)}{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(300\ \text{K})} = 0.6969\ \text{kg}$$
> $$Q_{\text{in}} = \Delta U + W_{13} = m(u_3 - u_1) + W_{13} = (0.6969\ \text{kg})(1113.52 - 214.07)\ \text{kJ/kg} + 140.0\ \text{kJ} = 766.8\ \text{kJ}$$
>
> > [!success] Answer
> > (a) $T_3 = 1400\ \text{K}$ ($1127{}^\circ\text{C}$); (b) $W_{13} = 140\ \text{kJ}$; (c) $Q_{\text{in}} = 767\ \text{kJ}$.

---

## 6. Closed-system energy balance and the five ideal-gas processes

### 6.1 Closed-system First Law and constant-pressure enthalpy identity

Separating total work into moving-boundary work $W_b$ and all other work $W_{\text{other}}$ (electrical, shaft, spring) transforms the stationary closed-system energy balance into *(Çengel & Boles Ch. 4, §4–2, pp. 171–172)*:

$$Q - W_{\text{other}} - W_b = U_2 - U_1$$

For any **quasi-equilibrium constant-pressure process** ($P_1 = P_2 = P_0$), substituting $W_b = P_0(V_2 - V_1)$ gives:

$$Q - W_{\text{other}} = (U_2 - U_1) + (P_2 V_2 - P_1 V_1) = (U_2 + P_2 V_2) - (U_1 + P_1 V_1) = H_2 - H_1 = \Delta H$$

This identity ($\Delta U + W_b = \Delta H$) automatically accounts for moving-boundary work in any constant-pressure closed process, for both ideal gases and steam, **provided pressure stays constant throughout**. When $W_{\text{other}} = 0$, $Q = \Delta H$.

### 6.2 Specific heats and ideal-gas $\Delta U$, $\Delta H$, and $\Delta S$

Specific heats measure how internal energy and enthalpy vary with temperature *(Çengel & Boles Ch. 4, §4–3, p. 174)*:

$$c_v = \left(\frac{\partial u}{\partial T}\right)_v \qquad\text{and}\qquad c_p = \left(\frac{\partial h}{\partial T}\right)_p \qquad\left[\frac{\text{kJ}}{\text{kg}\cdot\text{K}}\text{ or }\frac{\text{Btu}}{\text{lbm}\cdot{}^\circ\text{R}}\right]$$

For an **ideal gas**, internal energy and enthalpy depend on temperature alone ($u = u(T), h = h(T)$), which yields Mayer's relation and the specific heat ratio $k$ (derived in [[Equations of State; Ideal and Real Gases]]) *(Capote & Mandawe, p. 8; Çengel & Boles Ch. 4, §4–4, pp. 176–179)*:

$$c_p - c_v = R \qquad \frac{c_p}{c_v} = k \qquad c_v = \frac{R}{k - 1} \qquad c_p = \frac{kR}{k - 1}$$

$$\Delta U = m c_{v,\text{avg}}(T_2 - T_1) \qquad \Delta H = m c_{p,\text{avg}}(T_2 - T_1)$$

> [!warning] The one-term $\Delta S$ formula is not general
> The general entropy-change formulas for an ideal gas with constant specific heats are:
> $$\Delta S = m c_v \ln\left(\frac{T_2}{T_1}\right) + m R \ln\left(\frac{V_2}{V_1}\right) = m c_p \ln\left(\frac{T_2}{T_1}\right) - m R \ln\left(\frac{P_2}{P_1}\right)$$
> A single-term formula $\Delta S = m C \ln(T_2/T_1)$ is valid **only** when the second logarithm drops out ($V = C$ with $C = c_v$, or $P = C$ with $C = c_p$) or when $C$ is replaced by the polytropic specific heat $C_n$. Using $\Delta S = m C \ln(T_2/T_1)$ for an isothermal ideal-gas process gives zero when the true result is $\Delta S = mR\ln(V_2/V_1)$. By contrast, $\Delta U = m c_v \Delta T$ and $\Delta H = m c_p \Delta T$ have **no path restriction** because $u$ and $h$ depend on $T$ alone. *(Capote & Mandawe, p. 8)*

### 6.3 The five ideal-gas nonflow processes

Each process below assumes an internally reversible path of a fixed mass of ideal gas with constant specific heats ($W_n$ = nonflow boundary work; $W_s$ = steady-flow reversible shaft work for cross-comparison) *(Capote & Mandawe, pp. 9–17)*.

#### 1. Isometric (isochoric) process — $V = C$

$$\frac{P_1}{T_1} = \frac{P_2}{T_2}\quad\text{(Gay-Lussac's law)}$$

$$W_n = 0 \qquad W_s = V(P_1 - P_2) \qquad \Delta U = m c_v \Delta T \qquad \Delta H = m c_p \Delta T$$

$$Q = \Delta U + W_n = \Delta U = m c_v \Delta T \qquad \Delta S = m c_v \ln\left(\frac{T_2}{T_1}\right)$$

![[ppe-ch01a-thermo-fig-02.png|240]] ![[ppe-ch01a-thermo-fig-03.png|240]]
*$P$–$V$ (vertical constant-volume line) and $T$–$S$ (steep rising curve) diagrams for an isometric ideal-gas heating process. From Capote & Mandawe, p. 9.*

#### 2. Isobaric process — $P = C$

$$\frac{V_1}{T_1} = \frac{V_2}{T_2}\quad\text{(Charles' law)}$$

$$W_n = P(V_2 - V_1) = mR\Delta T \qquad W_s = 0 \qquad \Delta U = m c_v \Delta T \qquad \Delta H = m c_p \Delta T$$

$$Q = \Delta U + W_n = \Delta H = m c_p \Delta T \qquad \Delta S = m c_p \ln\left(\frac{T_2}{T_1}\right)$$

![[ppe-ch01a-thermo-fig-04.png|240]] ![[ppe-ch01a-thermo-fig-05.png|240]]
*$P$–$V$ (horizontal constant-pressure line) and $T$–$S$ diagrams for an isobaric ideal-gas expansion. From Capote & Mandawe, p. 10.*

#### 3. Isothermal process — $T = C$

$$P_1 V_1 = P_2 V_2\quad\text{(Boyle's law)}$$

$$W_n = P_1 V_1 \ln\left(\frac{V_2}{V_1}\right) = m R T \ln\left(\frac{V_2}{V_1}\right) = P_1 V_1 \ln\left(\frac{P_1}{P_2}\right) \qquad W_s = W_n$$

$$\Delta U = 0 \qquad \Delta H = 0 \qquad Q = W_n \qquad \Delta S = m R \ln\left(\frac{V_2}{V_1}\right) = m R \ln\left(\frac{P_1}{P_2}\right)$$

![[ppe-ch01a-thermo-fig-06.png|240]] ![[ppe-ch01a-thermo-fig-07.png|240]]
*$P$–$V$ (rectangular hyperbola) and $T$–$S$ (horizontal constant-temperature line) diagrams for an isothermal ideal-gas expansion. From Capote & Mandawe, p. 11.*

> [!note] Why $W_s = W_n$ exclusively for isothermal ideal-gas processes
> Both $\int P\,dV$ and $-\int V\,dP$ reduce to $P_1 V_1 \ln(V_2/V_1)$ when $PV = \text{constant}$. Comparing with the polytropic ratio $W_s = n W_n$, isothermal is the $n = 1$ special case where $W_s = 1 \cdot W_n$.

#### 4. Isentropic (reversible adiabatic) process — $S = C$, $PV^k = C$

> [!info] Isentropic vs. adiabatic
> **Isentropic** means **internally reversible and adiabatic** ($Q = 0$ and $\Delta S = 0$). **Adiabatic** requires only $Q = 0$, with no reversibility requirement. An uninsulated slow expansion is not adiabatic, and a real adiabatic expansion with friction or throttling has $Q = 0$ with $\Delta S > 0$.
>
> *(Capote & Mandawe, p. 12; Çengel & Boles Ch. 7)*

$$P_1 V_1^k = P_2 V_2^k \qquad \frac{T_2}{T_1} = \left(\frac{V_1}{V_2}\right)^{k-1} = \left(\frac{P_2}{P_1}\right)^{\frac{k-1}{k}}$$

$$W_n = \frac{P_2 V_2 - P_1 V_1}{1 - k} = \frac{mR(T_2 - T_1)}{1 - k} = -\Delta U \qquad W_s = k W_n = -\Delta H$$

$$\Delta U = m c_v \Delta T \qquad \Delta H = m c_p \Delta T \qquad Q = 0 \qquad \Delta S = 0$$

![[ppe-ch01a-thermo-fig-08.png|240]] ![[ppe-ch01a-thermo-fig-09.png|240]]
*$P$–$V$ (steeper drop than isothermal) and $T$–$S$ (vertical constant-entropy line) diagrams for an isentropic expansion. From Capote & Mandawe, p. 13.*

#### 5. Polytropic process — $PV^n = C$, $n$ constant

$$P_1 V_1^n = P_2 V_2^n \qquad \frac{T_2}{T_1} = \left(\frac{V_1}{V_2}\right)^{n-1} = \left(\frac{P_2}{P_1}\right)^{\frac{n-1}{n}}$$

$$W_n = \frac{P_2 V_2 - P_1 V_1}{1 - n} = \frac{mR(T_2 - T_1)}{1 - n} \qquad W_s = n W_n = \frac{nmR(T_2 - T_1)}{1 - n}$$

$$\Delta U = m c_v \Delta T \qquad \Delta H = m c_p \Delta T \qquad Q = m C_n \Delta T, \quad C_n = c_v\left(\frac{k - n}{1 - n}\right) \qquad \Delta S = m C_n \ln\left(\frac{T_2}{T_1}\right)$$

![[ppe-ch01a-thermo-fig-10.png|240]] ![[ppe-ch01a-thermo-fig-11.png|240]]
*$P$–$V$ and $T$–$S$ diagrams for a general polytropic expansion ($1 < n < k$). From Capote & Mandawe, p. 15.*

> [!tip] Quick fact
> The polytropic family $PV^n = C$ contains all four classical processes: $n = 0$ (isobaric, $C_n = c_p$), $n = 1$ (isothermal, $C_n \to \infty$ while $C_n\Delta T$ stays finite), $n = k$ (isentropic, $C_n = 0 \implies Q = 0$), and $n = \pm\infty$ (isometric, $C_n \to c_v$). For $1 < n < k$ (typical cooled compression), $C_n$ is **negative** because compression work heats the gas faster than jacket cooling removes heat. *(Capote & Mandawe, pp. 15–17)*

> [!example] Worked Example 13. Stirring helium in an insulated rigid tank (Çengel Example 4–8)
> An insulated rigid tank initially holds $1.5\ \text{lbm}$ of helium at $80{}^\circ\text{F}$ and $50\ \text{psia}$. A $0.02\text{-hp}$ paddle wheel stirs the helium for $30\ \text{min}$. Determine (a) the final temperature and (b) the final pressure. *(Çengel & Boles Ch. 4, §4–4, pp. 180–181)*
>
> **Basis.** Helium is a monatomic ideal gas with constant $c_v = 0.753\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{F})$ (Table A–2Ea); rigid adiabatic tank ($Q = 0$, $W_b = 0$); $1\ \text{hp} = 2545\ \text{Btu/h}$; $T(\text{R}) = t({}^\circ\text{F}) + 460$.
>
> **Step 1. Paddle-wheel shaft work input over $0.5\ \text{h}$.**
> $$W_{\text{sh,in}} = \dot{W}_{\text{sh}}\Delta t = (0.02\ \text{hp})(0.5\ \text{h})\left(\frac{2545\ \text{Btu/h}}{1\ \text{hp}}\right) = 25.45\ \text{Btu}$$
>
> **Step 2. (a) Closed-system energy balance ($W_{\text{sh,in}} = \Delta U = m c_v \Delta T$).**
> $$25.45\ \text{Btu} = (1.5\ \text{lbm})(0.753\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{F}))(T_2 - 80{}^\circ\text{F})$$
> $$T_2 = 80 + \frac{25.45}{1.1295} = 102.53{}^\circ\text{F}$$
>
> **Step 3. (b) Constant-volume ideal-gas pressure ratio.**
> $$P_2 = P_1\frac{T_2}{T_1} = (50\ \text{psia})\frac{102.53 + 460}{80 + 460} = (50\ \text{psia})\frac{562.53\ \text{R}}{540\ \text{R}} = 52.09\ \text{psia}$$
>
> > [!success] Answer
> > (a) $T_2 = 102.5{}^\circ\text{F}$; (b) $P_2 = 52.1\ \text{psia}$.

> [!example] Worked Example 14. Constant-pressure electric heating of nitrogen (Çengel Example 4–9)
> A piston–cylinder device initially contains $0.5\ \text{m}^3$ of nitrogen at $400\ \text{kPa}$ and $27{}^\circ\text{C}$. An internal resistance heater runs at $2\ \text{A}$ and $120\ \text{V}$ for $5\ \text{min}$ while $2800\ \text{J}$ of heat escapes at constant pressure. Determine the final temperature of the nitrogen. *(Çengel & Boles Ch. 4, §4–4, pp. 181–182)*
>
> **Basis.** Nitrogen ideal gas (Table A–2a: $R = 0.297\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_p = 1.039\ \text{kJ}/(\text{kg}\cdot\text{K})$); constant-pressure closed system ($W_{e,\text{in}} - Q_{\text{out}} = \Delta H = m c_p \Delta T$); $T_1 = 27 + 273 = 300\ \text{K}$.
>
> **Step 1. Electrical work input and heat loss.**
> $$W_{e,\text{in}} = \mathbf{V}I\Delta t = (120\ \text{V})(2\ \text{A})(300\ \text{s})\left(\frac{1\ \text{kJ}}{1000\ \text{J}}\right) = 72.0\ \text{kJ}, \qquad Q_{\text{out}} = 2.8\ \text{kJ}$$
>
> **Step 2. Mass of nitrogen from $PV = mRT$.**
> $$m = \frac{P_1 V_1}{R T_1} = \frac{(400\ \text{kPa})(0.5\ \text{m}^3)}{(0.297\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(300\ \text{K})} = 2.245\ \text{kg}$$
>
> **Step 3. Solve constant-pressure energy balance for $T_2$.**
> $$72.0\ \text{kJ} - 2.8\ \text{kJ} = (2.245\ \text{kg})(1.039\ \text{kJ}/(\text{kg}\cdot\text{K}))(T_2 - 27{}^\circ\text{C})$$
> $$T_2 = 27{}^\circ\text{C} + \frac{69.2\ \text{kJ}}{2.3326\ \text{kJ/K}} = 56.67{}^\circ\text{C}$$
>
> > [!success] Answer
> > $T_2 = 56.7{}^\circ\text{C}$.

> [!example] Worked Example 15. Polytropic expansion of air using $C_n$ (Board-format problem)
> One kilogram of air at $32{}^\circ\text{C}$ expands reversibly in a closed cylinder according to $PV^{1.25} = C$ until its pressure is halved. Taking $R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$, $k = 1.40$, and $c_v = R/(k - 1) = 0.7175\ \text{kJ}/(\text{kg}\cdot\text{K})$, determine (a) final temperature $T_2$, (b) boundary work $W_n$, and (c) heat transferred $Q$ (verify with both $mC_n\Delta T$ and $\Delta U + W_n$).
>
> **Basis.** Ideal gas air, $m = 1\ \text{kg}$, $T_1 = 32 + 273.15 = 305.15\ \text{K}$, $P_2/P_1 = 0.5$, $n = 1.25$.
>
> **Step 1. (a) Final temperature from the polytropic $T$–$P$ relation.**
> $$T_2 = T_1\left(\frac{P_2}{P_1}\right)^{\frac{n-1}{n}} = (305.15\ \text{K})(0.5)^{\frac{1.25 - 1}{1.25}} = (305.15\ \text{K})(0.5)^{0.20} = 265.65\ \text{K}\ (-7.50{}^\circ\text{C})$$
>
> **Step 2. (b) Polytropic nonflow boundary work.**
> $$W_n = \frac{mR(T_2 - T_1)}{1 - n} = \frac{(1\ \text{kg})(0.287\ \text{kJ}/(\text{kg}\cdot\text{K}))(265.65 - 305.15)\ \text{K}}{1 - 1.25} = \frac{-11.337}{-0.25} = +45.35\ \text{kJ}$$
>
> **Step 3. (c) Polytropic specific heat $C_n$, heat transfer $Q$, and First Law check.**
> $$C_n = c_v\left(\frac{k - n}{1 - n}\right) = (0.7175\ \text{kJ}/(\text{kg}\cdot\text{K}))\left(\frac{1.40 - 1.25}{1 - 1.25}\right) = -0.4305\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$Q = m C_n (T_2 - T_1) = (1\ \text{kg})(-0.4305\ \text{kJ}/(\text{kg}\cdot\text{K}))(-39.50\ \text{K}) = +17.00\ \text{kJ}$$
> $$\text{Check: } \Delta U + W_n = m c_v (T_2 - T_1) + W_n = (1)(0.7175)(-39.50) + 45.35 = -28.34 + 45.35 = +17.00\ \text{kJ}$$
>
> > [!success] Answer
> > (a) $T_2 = 265.7\ \text{K}$; (b) $W_n = 45.35\ \text{kJ}$ (output); (c) $Q = +17.00\ \text{kJ}$ (heat added during expansion despite temperature drop).

---

## 7. Closed-system processes for pure substances (vapors) and incompressible solids/liquids

### 7.1 Pure-substance (vapor) closed-system processes

Unlike ideal gases, a vapor near or inside the saturation dome has $u$ and $h$ depending on **two** independent properties. Consequently, $PV = mRT$, $\Delta u = c_v\Delta T$, and $\Delta h = c_p\Delta T$ are **invalid** for vapors *(Capote & Mandawe, pp. 21–26)*. Instead, locate states 1 and 2 on the $P$–$v$ and $T$–$s$ diagrams, fix state 2 using the constant property defining the process ($v_2 = v_1$, $P_2 = P_1$, $T_2 = T_1$, $s_2 = s_1$, or $h_2 = h_1$), read $u, h, v, s$ from steam tables, and evaluate $\Delta U = m(u_2 - u_1)$, $\Delta H = m(h_2 - h_1)$, and $\Delta S = m(s_2 - s_1)$.

#### 1. Isometric (constant-volume) vapor process — $v_2 = v_1$

$$W_n = 0 \qquad \Delta U = m(u_2 - u_1) \qquad Q = \Delta U = m(u_2 - u_1) \qquad \Delta S = m(s_2 - s_1)$$

If state 2 lands inside the saturation dome, $x_2 = (v_1 - v_{f2})/v_{fg2}$.

![[ppe-ch01a-thermo-fig-14.png|420]]
*$P$–$V$ and $T$–$S$ diagrams for a constant-specific-volume vapor cooling from superheated state 1 into the wet region at state 2. From Capote & Mandawe, p. 21.*

#### 2. Isobaric (constant-pressure) vapor process — $P_2 = P_1$

$$W_n = P(V_2 - V_1) = mP(v_2 - v_1) \qquad \Delta U = m(u_2 - u_1) \qquad Q = \Delta U + W_n = \Delta H = m(h_2 - h_1)$$

Because boilers, condensers, and feedwater heaters operate at nearly constant pressure without shaft work, $Q = m(h_2 - h_1)$ governs steady-flow heat exchangers as well as constant-pressure piston–cylinders.

![[ppe-ch01a-thermo-fig-15.png|420]]
*$P$–$V$ and $T$–$S$ diagrams for an isobaric steam heating process passing across the saturation dome. From Capote & Mandawe, p. 22.*

#### 3. Isothermal (constant-temperature) vapor process — $T_2 = T_1$

$$Q_{\text{rev}} = T\Delta S = mT(s_2 - s_1) \qquad \Delta U = m(u_2 - u_1) \qquad W_n = Q - \Delta U$$

For an ideal gas at constant $T$, $\Delta U = 0$ so $Q = W_n$; for a vapor, $\Delta U \neq 0$, so dropping $\Delta U$ loses the latent-heat energy change. Inside the dome, constant $T$ is simultaneously constant $P$.

![[ppe-ch01a-thermo-fig-16.png|420]]
*$P$–$V$ and $T$–$S$ diagrams for an isothermal vapor compression from superheated state 1 toward the saturation dome. From Capote & Mandawe, p. 23.*

#### 4. Isentropic (reversible adiabatic) vapor process — $s_2 = s_1$

$$Q = 0 \qquad \Delta S = 0 \qquad W_n = -\Delta U = m(u_1 - u_2)$$

If state 2 falls inside the wet dome ($s_{f2} < s_1 < s_{g2}$), find exit quality from $x_2 = (s_1 - s_{f2})/s_{fg2}$, then compute $u_2 = u_{f2} + x_2 u_{fg2}$ (for closed nonflow work) or $h_2 = h_{f2} + x_2 h_{fg2}$ (for steady-flow turbine work $W_s = m(h_1 - h_2)$).

![[ppe-ch01a-thermo-fig-17.png|420]]
*$P$–$V$ and $T$–$S$ diagrams for an isentropic steam expansion from superheated state 1 into the wet mixture at state 2. From Capote & Mandawe, p. 24.*

#### 5. Isenthalpic (throttling) process — $h_2 = h_1$ (open-system quality check)

Although throttling across a valve or porous plug is a steady-flow open process rather than a closed-system process, Philippine board syllabi classify it with the named vapor processes because a **throttling calorimeter** uses $h_1 = h_2$ to measure steam line quality $x_1$ *(Capote & Mandawe, p. 25)*:

$$W_s = 0 \qquad Q \approx 0 \qquad h_2 = h_1 = h_{f1} + x_1 h_{fg1} \qquad \Delta S = m(s_2 - s_1) > 0$$

When downstream steam clears into the superheated region at low pressure $P_2$ (typically atmospheric), measuring $t_2$ and $P_2$ fixes $h_2$ (from superheated Table A–6, or approximately $h_2 \approx h_{g2} + c_{p,\text{steam}}(t_2 - t_{\text{sat},2})$ with $c_{p,\text{steam}} \approx 1.996 \cong 2.0\ \text{kJ}/(\text{kg}\cdot\text{K})$ near $1\ \text{atm}$). Line quality then follows from $x_1 = (h_2 - h_{f1})/h_{fg1}$. Because $Q = 0$ yet $\Delta S > 0$ from pressure dissipation, throttling is the standard counterexample proving that adiabatic does not imply isentropic.

![[ppe-ch01a-thermo-fig-18.png|440]]
*$P$–$V$, $T$–$S$, and $h$–$S$ (Mollier) diagrams of a throttling process from wet line steam (state 1) to superheated calorimeter exhaust (state 2). From Capote & Mandawe, p. 25.*

#### 6. Polytropic vapor process — $PV^n = C$

$$W_n = \frac{P_2 V_2 - P_1 V_1}{1 - n} \qquad \Delta U = m(u_2 - u_1) \qquad Q = \Delta U + W_n \qquad \Delta S = m(s_2 - s_1)$$

Unlike an ideal gas, $W_n = mR(T_2 - T_1)/(1 - n)$ and $Q = m C_n \Delta T$ are **invalid** for a vapor; only the $PV$ work formula $(P_2 V_2 - P_1 V_1)/(1 - n)$ and the First Law $Q = \Delta U + W_n$ carry over. When $n$ is unknown between two measured states, $n = \ln(P_1/P_2)/\ln(V_2/V_1)$ *(Capote & Mandawe, p. 26)*.

![[ppe-ch01a-thermo-fig-19.png|420]]
*$P$–$V$ and $T$–$S$ diagrams for a polytropic expansion of a pure substance. From Capote & Mandawe, p. 26.*

### 7.2 Closed-system vapor worked examples

> [!example] Worked Example 16. Constant-pressure electric heating of steam (Çengel Example 4–5)
> A piston–cylinder device contains $25\ \text{g}$ ($0.025\ \text{kg}$) of saturated water vapor at $300\ \text{kPa}$. A resistance heater inside the cylinder carries $0.2\ \text{A}$ at $120\ \text{V}$ for $5\ \text{min}$ while $3.7\ \text{kJ}$ of heat is lost at constant pressure. Determine the final temperature of the steam. *(Çengel & Boles Ch. 4, §4–2, pp. 171–172)*
>
> **Basis.** Constant-pressure closed system with boundary work absorbed into $\Delta H$ ($W_{e,\text{in}} - Q_{\text{out}} = \Delta H$); Table A–5 at $300\ \text{kPa}$: $h_1 = h_g = 2724.9\ \text{kJ/kg}$; Table A–6 at $300\ \text{kPa}$: $h = 2865.9\ \text{kJ/kg}$ at $200{}^\circ\text{C}$ (Çengel reads $200{}^\circ\text{C}$ at $2864.9\ \text{kJ/kg}$).
>
> **Step 1. Electrical work input.**
> $$W_{e,\text{in}} = \mathbf{V}I\Delta t = (120\ \text{V})(0.2\ \text{A})(300\ \text{s})\left(\frac{1\ \text{kJ}}{1000\ \text{J}}\right) = 7.20\ \text{kJ}$$
>
> **Step 2. Final enthalpy from constant-pressure energy balance.**
> $$W_{e,\text{in}} - Q_{\text{out}} = m(h_2 - h_1) \implies 7.20\ \text{kJ} - 3.70\ \text{kJ} = (0.025\ \text{kg})(h_2 - 2724.9\ \text{kJ/kg})$$
> $$h_2 = 2724.9 + \frac{3.50}{0.025} = 2864.9\ \text{kJ/kg}$$
>
> **Step 3. Locate state 2 in Table A–6 at $P_2 = 300\ \text{kPa}$.**
> At $300\ \text{kPa}$ ($T_{\text{sat}} = 133.52{}^\circ\text{C}$, $h_g = 2724.9\ \text{kJ/kg}$), $h_2 = 2864.9\ \text{kJ/kg}$ matches the $200{}^\circ\text{C}$ superheated row ($2865.9\ \text{kJ/kg}$ in Table A–6; $T_2 \approx 199.6{}^\circ\text{C}$).
>
> > [!success] Answer
> > $T_2 \approx 200{}^\circ\text{C}$.

> [!example] Worked Example 17. Unrestrained expansion of water into an evacuated tank (Çengel Example 4–6)
> A rigid tank is divided into two equal halves by a partition. One half holds $5\ \text{kg}$ of water at $200\ \text{kPa}$ and $25{}^\circ\text{C}$; the other half is evacuated. The partition is removed, and the water expands to fill the entire tank while exchanging heat until it returns to $25{}^\circ\text{C}$. Determine (a) the tank volume, (b) the final pressure, and (c) the heat transfer. *(Çengel & Boles Ch. 4, §4–2, pp. 172–173)*
>
> **Basis.** Take the entire tank (water + evacuated half) as the closed system: rigid walls ($W_b = 0$) and unrestrained expansion against vacuum ($W = 0$); Table A–4 at $25{}^\circ\text{C}$: $P_{\text{sat}} = 3.1698\ \text{kPa}$, $v_f = 0.001003\ \text{m}^3/\text{kg}$, $v_g = 43.340\ \text{m}^3/\text{kg}$, $u_f = 104.83\ \text{kJ/kg}$, $u_{fg} = 2304.3\ \text{kJ/kg}$.
>
> **Step 1. (a) Initial liquid volume and total tank volume ($v_1 \approx v_{f@25{}^\circ\text{C}} \approx 0.001\ \text{m}^3/\text{kg}$).**
> $$V_1 = m v_1 = (5\ \text{kg})(0.001003\ \text{m}^3/\text{kg}) = 0.005015\ \text{m}^3 \implies V_{\text{tank}} = 2 V_1 = 0.01003\ \text{m}^3\ (\approx 0.01\ \text{m}^3)$$
>
> **Step 2. (b) Final specific volume and phase check at $25{}^\circ\text{C}$.**
> $$v_2 = \frac{V_{\text{tank}}}{m} = \frac{0.01003\ \text{m}^3}{5\ \text{kg}} = 0.002006\ \text{m}^3/\text{kg}$$
> Because $v_f < v_2 < v_g$ at $25{}^\circ\text{C}$, state 2 is a wet liquid–vapor mixture, so $P_2 = P_{\text{sat}@25{}^\circ\text{C}} = 3.1698\ \text{kPa}$.
>
> **Step 3. (c) Quality $x_2$, internal energy $u_2$, and heat transfer ($Q_{\text{in}} = \Delta U$).**
> $$x_2 = \frac{v_2 - v_f}{v_g - v_f} = \frac{0.002006 - 0.001003}{43.340 - 0.001003} = 2.314 \times 10^{-5}$$
> $$u_2 = u_f + x_2 u_{fg} = 104.83 + (2.314 \times 10^{-5})(2304.3) = 104.883\ \text{kJ/kg}$$
> $$Q_{\text{in}} = m(u_2 - u_1) = (5\ \text{kg})(104.883 - 104.83)\ \text{kJ/kg} = +0.267\ \text{kJ}$$
>
> > [!success] Answer
> > (a) $V_{\text{tank}} = 0.010\ \text{m}^3$; (b) $P_2 = 3.17\ \text{kPa}$; (c) $Q_{\text{in}} = 0.27\ \text{kJ}$ ($0.25\ \text{kJ}$ in Çengel using two-decimal $u_2 = 104.88\ \text{kJ/kg}$).

### 7.3 Incompressible substances: solids, liquids, and calorimetry

Solids and liquids have nearly constant specific volume ($v = \text{constant}$) and are modeled as **incompressible substances**. Because $P\,dv \approx 0$ is negligible for energy bookkeeping, their constant-volume and constant-pressure specific heats are identical ($c_p = c_v = c$) *(Çengel & Boles Ch. 4, §4–5, pp. 183–184)*:

$$\Delta u = \int_1^2 c(T)\,dT \approx c_{\text{avg}}(T_2 - T_1) \quad (\text{kJ/kg})$$

$$\Delta h = \Delta u + v\Delta P \approx c_{\text{avg}}(T_2 - T_1) + v(P_2 - P_1) \quad (\text{kJ/kg})$$

> [!info] Incompressible-substance enthalpy cases and compressed liquid correction
> - **Solids** (and constant-pressure liquid heaters, $\Delta P = 0$): $v\Delta P \approx 0$, so $\Delta h = \Delta u \approx c_{\text{avg}}\Delta T$.
> - **Isothermal liquid pumps** ($\Delta T = 0$): $\Delta h \approx v\Delta P$.
> - **Compressed liquid enthalpy:** when Table A–7 is unavailable, $h_{@P,T} \approx h_{f@T} + v_{f@T}(P - P_{\text{sat}@T})$, though dropping the small $v_f \Delta P$ term ($h \approx h_{f@T}$) usually stays within $1\text{–}3\%$ at moderate pressures.
>
> *(Çengel & Boles Ch. 4, §4–5, pp. 184–185)*

When a hot solid or liquid exchanges heat inside an insulated calorimeter with no work ($Q = 0, W = 0$), the closed-system First Law reduces to $\Delta U_{\text{hot}} + \Delta U_{\text{cold}} = 0$, or heat lost equals heat gained:

$$m_h c_h (T_h - T_{\text{eq}}) = m_c c_c (T_{\text{eq}} - T_c)$$

![[1.5-06-incompressible-calorimetry.png|480]]
*Left: compressed-liquid water enthalpy approximations at $100{}^\circ\text{C}, 15\ \text{MPa}$ (Worked Example 18). Right: thermal equilibration of a $50\text{-kg}$ iron block in $500\ \text{kg}$ of water (Worked Example 19); water's $93$-fold higher heat capacity keeps $T_{\text{eq}}$ within $0.6{}^\circ\text{C}$ of the initial water temperature.*

> [!example] Worked Example 18. Compressed-liquid enthalpy approximations (Çengel Example 4–11)
> Determine the enthalpy of liquid water at $100{}^\circ\text{C}$ and $15\ \text{MPa}$ using (a) compressed-liquid Table A–7, (b) the saturated-liquid approximation $h_{f@100{}^\circ\text{C}}$, and (c) the pressure-corrected formula $h_{f@T} + v_{f@T}(P - P_{\text{sat}@T})$. *(Çengel & Boles Ch. 4, §4–5, p. 185)*
>
> **Basis.** At $100{}^\circ\text{C}$ (Table A–4): $P_{\text{sat}} = 101.42\ \text{kPa}$, $h_f = 419.17\ \text{kJ/kg}$, $v_f = 0.001043\ \text{m}^3/\text{kg}$ (Çengel uses $v \approx 0.001\ \text{m}^3/\text{kg}$).
>
> **Step 1. (a) Exact compressed-liquid Table A–7 lookup.**
> $$h_{\text{exact}} = 430.39\ \text{kJ/kg}$$
>
> **Step 2. (b) Saturated-liquid approximation.**
> $$h \approx h_{f@100{}^\circ\text{C}} = 419.17\ \text{kJ/kg} \quad \left(\text{error} = \frac{419.17 - 430.39}{430.39} = -2.61\%\right)$$
>
> **Step 3. (c) Pressure-corrected estimate.**
> $$h_{@P,T} \approx 419.17\ \text{kJ/kg} + (0.001\ \text{m}^3/\text{kg})(15{,}000 - 101.42)\ \text{kPa}\left(\frac{1\ \text{kJ}}{1\ \text{kPa}\cdot\text{m}^3}\right) = 434.07\ \text{kJ/kg} \quad (+0.86\%\text{ error})$$
> *(Using exact $v_f = 0.001043\ \text{m}^3/\text{kg}$ yields $434.71\ \text{kJ/kg}$, $+1.00\%$ error.)*
>
> > [!success] Answer
> > (a) $430.39\ \text{kJ/kg}$; (b) $419.17\ \text{kJ/kg}$; (c) $434.07\ \text{kJ/kg}$.

> [!example] Worked Example 19. Thermal equilibrium of an iron block in water (Çengel Example 4–12)
> A $50\text{-kg}$ iron block at $80{}^\circ\text{C}$ is dropped into an insulated tank containing $0.5\ \text{m}^3$ of liquid water at $25{}^\circ\text{C}$. Determine the final equilibrium temperature. *(Çengel & Boles Ch. 4, §4–5, pp. 185–186)*
>
> **Basis.** Adiabatic rigid tank ($Q = 0, W = 0$); incompressible substances (Table A–3: $c_{\text{iron}} = 0.45\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C})$, $c_{\text{water}} = 4.18\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C})$, $v_{\text{water}} \approx 0.001\ \text{m}^3/\text{kg}$).
>
> **Step 1. Mass of liquid water.**
> $$m_{\text{water}} = \frac{V_{\text{water}}}{v_{\text{water}}} = \frac{0.5\ \text{m}^3}{0.001\ \text{m}^3/\text{kg}} = 500\ \text{kg}$$
>
> **Step 2. Closed-system energy balance ($\Delta U_{\text{iron}} + \Delta U_{\text{water}} = 0$).**
> $$(50\ \text{kg})(0.45\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C}))(T_{\text{eq}} - 80{}^\circ\text{C}) + (500\ \text{kg})(4.18\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C}))(T_{\text{eq}} - 25{}^\circ\text{C}) = 0$$
> $$22.5(T_{\text{eq}} - 80) + 2090(T_{\text{eq}} - 25) = 0 \implies 2112.5\,T_{\text{eq}} = 54{,}050 \implies T_{\text{eq}} = 25.59{}^\circ\text{C}$$
>
> > [!success] Answer
> > $T_{\text{eq}} = 25.6{}^\circ\text{C}$.

---

## 8. Self-checks

> [!question]- 1. An electric resistance heater sits inside a perfectly insulated room. If you draw the system boundary around the air only (excluding the heating element), is the energy entering the air heat or work? What if the boundary encloses the entire room plus the wire?
> > [!success]- Answer
> > Around the **air only**, no electrical charge crosses the boundary; energy crosses from the hot wire to the cooler air because of a temperature difference, so it is **heat transfer** ($Q_{\text{in}}$). Around the **room plus wire**, electrons cross the boundary through the supply cord, so it is **electrical work** ($W_{e,\text{in}}$) with $Q = 0$.

> [!question]- 2. A student writes $\Delta W = W_2 - W_1$ for a gas expanding in a cylinder. Why is this expression physically invalid?
> > [!success]- Answer
> > Work is a **path function**, not a property. A system stores energy ($U, E$), never heat or work, so $W_1$ and $W_2$ at states 1 and 2 have no meaning. The total work is the path integral $\int_1^2 \delta W = W_{12}$, which depends on the exact $P$–$V$ curve followed.

> [!question]- 3. Air in a cylinder rests on stops at $100\ \text{kPa}$ and $25{}^\circ\text{C}$, and a pressure of $500\ \text{kPa}$ is required to lift the piston. If heat is added until the pressure reaches $450\ \text{kPa}$, how much boundary work is done?
> > [!success]- Answer
> > **Zero.** Because $450\ \text{kPa} < 500\ \text{kPa}$, the piston never lifts off the stops, so volume stays constant ($dV = 0$) and $W_b = \int P\,dV = 0$.

> [!question]- 4. Why does $\Delta U + W_b = \Delta H$ work in Worked Example 14 (nitrogen heater at constant $400\ \text{kPa}$) and Worked Example 16 (steam at constant $300\ \text{kPa}$), yet fail in Worked Example 12 (piston on stops)?
> > [!success]- Answer
> > The identity $\Delta U + W_b = \Delta H$ holds only when **pressure stays constant** throughout the boundary movement ($W_b = P_0 \Delta V$). In Worked Example 12, pressure climbs from $150\ \text{kPa}$ to $350\ \text{kPa}$ while the piston sits on the stops, so $P_1 \neq P_3$ and $\Delta U + W_b \neq \Delta H$.

> [!question]- 5. Saturated steam at $200{}^\circ\text{C}$ ($x = 0.80$) expands isothermally in a piston–cylinder to $0.515\ \text{MPa}$ (superheated). Why is $W_n = Q$ wrong here even though $\Delta T = 0$?
> > [!success]- Answer
> > $Q = W_n$ requires $\Delta U = 0$, which holds at constant $T$ **only for an ideal gas** ($u = u(T)$). For steam undergoing phase change or superheating at constant $T$, internal energy changes sharply ($\Delta u \neq 0$), so you must keep $W_n = Q - m(u_2 - u_1)$.

> [!question]- 6. A student calculates the entropy change of an ideal gas during isothermal expansion using $\Delta S = m c_p \ln(T_2/T_1)$ and gets zero. What went wrong?
> > [!success]- Answer
> > The single-term $\Delta S = m c_p \ln(T_2/T_1)$ applies only to an **isobaric** process where $-mR\ln(P_2/P_1)$ vanishes. For an isothermal ideal-gas process, $\Delta T = 0$ leaves $\Delta S = m R \ln(V_2/V_1) = m R \ln(P_1/P_2) \neq 0$.

> [!question]- 7. A $150\text{-W}$ electric fan runs continuously inside a sealed, perfectly insulated $4\text{ m} \times 6\text{ m} \times 6\text{ m}$ dormitory room. Does the room air cool down or heat up, and why?
> > [!success]- Answer
> > The room **heats up**. Taking the sealed room as the closed system, $Q = 0$ and $W_b = 0$, while the motor adds $150\ \text{J/s}$ of electrical work ($W_{e,\text{in}}$) across the wall outlet. By the First Law, $\Delta U = W_{e,\text{in}} > 0$, so the air temperature rises steadily.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Closed-system First Law & piston-on-stops / rigid-tank problems
- **Spot it:** Keywords like *rigid tank*, *piston resting on stops*, *insulated room with fan/paddle wheel/heater*, or *mass fixed* with heat and work transfers.
- **3-Minute Steps:**
  1. Write the stationary closed-system balance: $Q_{\text{in}} - Q_{\text{out}} + W_{\text{other,in}} - W_{\text{other,out}} - W_b = \Delta U$.
  2. Check boundary movement: rigid tank $\implies W_b = 0$; piston on stops $\implies$ isochoric ($V_2 = V_1, W_{12} = 0$) until $P$ hits lift-off $P_{\text{lift}}$, then isobaric ($W_{23} = P_{\text{lift}}(V_3 - V_1)$).
  3. For constant-pressure piston–cylinders (no stops), skip computing $W_b$ separately by using $Q - W_{\text{other}} = \Delta H = m c_p \Delta T$ (gas) or $m(h_2 - h_1)$ (steam).
- **Traps & conventions:** Never plug ${}^\circ\text{C}$, ${}^\circ\text{F}$, or `kPag`/`psig` into $PV = mRT$; never apply $\Delta H = Q$ across a multi-stage piston-on-stops process.
- **Sanity check:** In a rigid tank with $W_{e,\text{in}}$ or $W_{\text{sh,in}}$ and $Q = 0$, $T_2$ and $P_2$ must both rise.

### Pattern 2: Ideal-gas nonflow processes & polytropic $C_n$
- **Spot it:** Ideal gas undergoing *isometric*, *isobaric*, *isothermal*, *isentropic (reversible adiabatic)*, or *polytropic ($PV^n = C$)* expansion/compression.
- **3-Minute Steps:**
  1. Convert $P$ to absolute and $T$ to $\text{K}$ or ${}^\circ\text{R}$. Find unknown end-state $(P_2, V_2, T_2)$ using $P_1 V_1^n = P_2 V_2^n$ and $T_2/T_1 = (P_2/P_1)^{(n-1)/n} = (V_1/V_2)^{n-1}$ (with $n = k$ for isentropic).
  2. Compute $W_n$ from the process formula ($0$, $P\Delta V$, $P_1 V_1 \ln(V_2/V_1)$, or $\frac{P_2 V_2 - P_1 V_1}{1-n}$).
  3. Compute $\Delta U = m c_v \Delta T$ (always valid!) and $Q = \Delta U + W_n$ (or $Q = m C_n \Delta T$ with $C_n = c_v \frac{k-n}{1-n}$).
- **Traps & conventions:** Remember $1\ \text{kPa}\cdot\text{m}^3 = 1\ \text{kJ}$ and $1\ \text{Btu} = 778.17\ \text{ft}\cdot\text{lbf} = 5.404\ \text{psia}\cdot\text{ft}^3$; keep $\Delta S$ two-term unless $V$ or $P$ is constant; compression gives $W_n < 0$.
- **Sanity check:** For $n = k$, verify $C_n = 0$ and $W_n = -\Delta U$; for $1 < n < k$ compression, $C_n < 0$ (heat rejected while $T$ rises).

### Pattern 3: Closed-system pure-substance (vapor) processes & unrestrained expansion
- **Spot it:** *Steam*, *water*, or *refrigerant* in a rigid vessel, piston–cylinder, or partitioned evacuated tank, with $P, T, x$ given.
- **3-Minute Steps:**
  1. Fix state 1 from steam tables ($v_1, u_1, h_1, s_1$). If wet, $y_1 = y_{f1} + x_1 y_{fg1}$.
  2. Use the constant process property ($v_2 = v_1$, $P_2 = P_1$, $T_2 = T_1$, or $s_2 = s_1$) plus one other datum to locate state 2 (check $v_f < v_2 < v_g$ or $s_f < s_2 < s_g$ before assuming wet vs. superheated).
  3. Compute $W_n$ ($0$ if rigid, $P\Delta V$ if isobaric, $T\Delta S - \Delta U$ if isothermal reversible, $-\Delta U$ if isentropic) and $Q = m(u_2 - u_1) + W_n$.
- **Traps & conventions:** Never use $PV = mRT$, $\Delta u = c_v \Delta T$, or $PV^k = C$ on steam/vapors; in unrestrained expansion against a vacuum, $W_b = 0$ even though volume increases.
- **Sanity check:** Rigid-tank cooling of superheated steam lowers both $P$ and $T$; if it crosses into the dome, $x_2$ must lie strictly between $0$ and $1$.

### Pattern 4: Specific heat, calorimetry & phase-change mixing
- **Spot it:** Hot metal dropped into water/oil, melting ice cooling water, or heating/boiling water at atmospheric pressure.
- **3-Minute Steps:**
  1. List every substance, mass ($m = \rho V$), initial $T$, and specific heat ($c_{\text{water}} = 4.18\text{–}4.187\ \text{kJ}/(\text{kg}\cdot\text{K}) = 1.0\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{F})$).
  2. Check for **phase change** first: compare available heat $m_h c_h (T_h - T_{\text{phase}})$ against $m_c L_f$ (or $m_c c_w (100 - T_c)$) to see whether all ice melts or all water boils before solving for $T_{\text{eq}}$.
  3. Set $\sum m_i \Delta u_i = 0$ (no work, insulated calorimeter): $\sum m_h c_h (T_h - T_{\text{eq}}) = \sum m_c c_c (T_{\text{eq}} - T_c) + m_{\text{phase}} L$.
- **Traps & conventions:** Never ignore latent heat when ice melts ($334\ \text{kJ/kg}$ or $144\ \text{Btu/lbm}$) or water vaporizes ($2257\ \text{kJ/kg}$ or $970\ \text{Btu/lbm}$); check that $T_{\text{eq}}$ lies strictly between the hottest and coldest initial temperatures.
- **Sanity check:** Because $c_{\text{water}} \approx 4.18$ is roughly $9\times$ iron ($0.45$), water temperature moves only a small fraction of the metal's drop for comparable masses.

### Pattern 5: Mechanical/electrical work & device efficiencies
- **Spot it:** Torque and rpm, car hill-climb/acceleration, electrical heater ($V, I, t$), pump-motor or turbine-generator efficiency chains, or motor payback.
- **3-Minute Steps:**
  1. Shaft power: $\dot{W}_{\text{sh}} = 2\pi (\text{rpm}/60) T / 1000\ (\text{kW})$; electrical work: $W_e = \mathbf{V}I\Delta t / 1000\ (\text{kJ})$.
  2. Hill/acceleration power: $\dot{W}_g = mg(V\sin\theta)/1000\ (\text{kW})$; $W_a = \frac{1}{2}m(V_2^2 - V_1^2)/1000\ (\text{kJ})$.
  3. Apply $\eta = \text{desired out}/\text{required in}$ sequentially: divide by $\eta$ when stepping upstream toward input, multiply by $\eta$ when stepping downstream toward output.
- **Traps & conventions:** Watch `rpm` vs. `rev/s`, `km/h` vs. `m/s` ($\div 3.6$), and `1 hp = 0.7457 kW = 2545 Btu/h = 550 ft·lbf/s`.
- **Sanity check:** Input power must always exceed output power ($\eta < 1$); combined efficiency must be smaller than each individual component efficiency.

---

## Appendix A. Formula sheet

| Group | Relation | Symbols & Units (SI / English) |
|---|---|---|
| **Total & mechanical energy** | $e = u + \dfrac{V^2}{2} + gz$, $\quad e_{\text{mech}} = \dfrac{P}{\rho} + \dfrac{V^2}{2} + gz$ | $e, u$ ($\text{kJ/kg}$ / $\text{Btu/lbm}$); $1\ \text{kJ/kg} = 1000\ \text{m}^2/\text{s}^2$ |
| **Sensible & latent heat** | $Q_s = mc\Delta T$, $\quad Q_L = \pm mL$ | $c_{\text{water}} = 4.186\ \text{kJ}/(\text{kg}\cdot\text{K}) = 1.0\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{F})$; $L_f = 334\ \text{kJ/kg}$, $L_v = 2257\ \text{kJ/kg}$ |
| **Enthalpy & First Law** | $H = U + PV$, $\quad E_{\text{in}} - E_{\text{out}} = \Delta E$, $\quad Q - W = \Delta U + \Delta\text{KE} + \Delta\text{PE}$ | Stationary: $Q - W = \Delta U$; cycle: $Q_{\text{net,in}} = W_{\text{net,out}}$ |
| **Electrical & shaft work** | $W_e = \mathbf{V}I\Delta t$, $\quad \dot{W}_{\text{sh}} = 2\pi \dot{n} T$ | $\mathbf{V}$ ($\text{V}$), $I$ ($\text{A}$), $T$ ($\text{N}\cdot\text{m}$), $\dot{n}$ ($\text{rev/s}$) |
| **Spring & surface work** | $W_{\text{spring}} = \dfrac{1}{2}k(x_2^2 - x_1^2)$, $\quad W_{\text{surface}} = \int \sigma_s\,dA$ | $k$ ($\text{kN/m}$), $x$ ($\text{m}$), $\sigma_s$ ($\text{N/m}$) |
| **Moving boundary work** | $W_b = W_n = \int_1^2 P\,dV$, $\quad W_s = -\int_1^2 V\,dP$ | $1\ \text{kPa}\cdot\text{m}^3 = 1\ \text{kJ}$; $1\ \text{Btu} = 5.404\ \text{psia}\cdot\text{ft}^3 = 778.17\ \text{ft}\cdot\text{lbf}$ |
| **Constant-$P$ identity** | $Q - W_{\text{other}} = \Delta U + W_b = \Delta H$ | Valid **only** when $P = \text{constant}$ throughout |
| **Ideal-gas $\Delta U, \Delta H, \Delta S$** | $\Delta U = m c_{v,\text{avg}}\Delta T$, $\quad \Delta H = m c_{p,\text{avg}}\Delta T$, $\quad \Delta S = m c_p \ln\dfrac{T_2}{T_1} - mR\ln\dfrac{P_2}{P_1}$ | Valid for all ideal-gas processes; $c_p - c_v = R$, $k = c_p/c_v$ |
| **Ideal-gas nonflow work** | $V=C:\ 0$; $\quad P=C:\ P(V_2-V_1)$; $\quad T=C:\ P_1 V_1 \ln\dfrac{V_2}{V_1}$; $\quad PV^n=C:\ \dfrac{P_2 V_2 - P_1 V_1}{1-n}$ | $W_s = n W_n$ ($n=1$ isothermal, $n=k$ isentropic) |
| **Polytropic heat** | $Q = m C_n \Delta T$, $\quad C_n = c_v\left(\dfrac{k - n}{1 - n}\right)$ | Ideal gas with constant $c_v, k$ only |
| **Vapor closed processes** | $\Delta U = m(u_2 - u_1)$, $\quad \Delta H = m(h_2 - h_1)$, $\quad \Delta S = m(s_2 - s_1)$ | Read $u, h, v, s$ from steam tables; $W_n = (P_2 V_2 - P_1 V_1)/(1-n)$ holds for polytropic vapor |
| **Throttling calorimeter** | $h_1 = h_2 = h_{f1} + x_1 h_{fg1} \approx h_{g2} + c_{p,\text{steam}}(t_2 - t_{\text{sat},2})$ | $c_{p,\text{steam}} \approx 1.996\ \text{kJ}/(\text{kg}\cdot\text{K})$ near $1\ \text{atm}$; $\Delta S > 0$ |
| **Incompressible & calorimetry** | $\Delta u = c_{\text{avg}}\Delta T$, $\quad \Delta h = c_{\text{avg}}\Delta T + v\Delta P$, $\quad m_h c_h (T_h - T_{\text{eq}}) = m_c c_c (T_{\text{eq}} - T_c)$ | $c_p = c_v = c$ for solids and liquids |
| **Device efficiencies** | $\eta_{\text{pump-motor}} = \eta_p \eta_m$, $\quad \eta_{\text{turbine-gen}} = \eta_t \eta_g$, $\quad \eta_{\text{overall}} = \eta_{\text{comb}}\eta_{\text{th}}\eta_{\text{gen}}$ | $\eta = \text{desired output}/\text{required input} < 1$ |

---

## Appendix B. Board traps

1. **Forgetting the $1000$ factor in $\text{KE}$ and $\text{PE}$:** $V^2/2$ and $gz$ in SI evaluate to $\text{m}^2/\text{s}^2 = \text{J/kg}$, never $\text{kJ/kg}$. Divide by $1000$ before adding to $u$ or $h$ in $\text{kJ/kg}$.
2. **Physics vs. thermodynamics sign of $W$:** ME board thermodynamics takes work **done by** the system (expansion) as positive in $Q - W = \Delta U$; compressing a gas gives negative $W_b$.
3. **Treating heat or work as stored properties:** Never write $\Delta Q$, $\Delta W$, or "heat contained in the tank." Energy is stored as $U, \text{KE}, \text{PE}$; heat and work exist only while crossing the boundary.
4. **System boundary misplacement on electric heaters:** If the boundary encloses the heating element, electrical power enters as $W_{e,\text{in}}$ with $Q = 0$; if it encloses only the surrounding air, the same energy enters as $Q_{\text{in}}$ with $W = 0$.
5. **Applying $Q = \Delta H$ when pressure changes:** $\Delta U + W_b = \Delta H$ holds **only** when pressure stays constant throughout boundary expansion (fails for piston-on-stops and spring-loaded pistons).
6. **Using $W_b = \int P\,dV$ on unrestrained expansion:** When a gas or water expands into an evacuated chamber across a ruptured membrane (Example 17), the external pressure resisting the fluid is zero, so $W_b = 0$ even though $V_2 > V_1$.
7. **Equating "adiabatic" with "isentropic":** Adiabatic means $Q = 0$; isentropic requires both adiabatic **and** internally reversible ($\Delta S = 0$). Throttling and stirred-tank expansion have $Q = 0$ with $\Delta S > 0$.
8. **Using the one-term entropy formula on isothermal or polytropic paths:** $\Delta S = m c_p \ln(T_2/T_1)$ gives zero at constant $T$; always include $\pm mR\ln(V_2/V_1)$ or $-mR\ln(P_2/P_1)$, or use $m C_n \ln(T_2/T_1)$ for polytropic paths.
9. **Importing ideal-gas equations onto steam/vapors:** Never apply $PV = mRT$, $\Delta u = c_v \Delta T$, $W_n = mR\Delta T/(1-n)$, or $Q = m C_n \Delta T$ to wet or superheated vapors. Always use steam-table $u$ and $h$.
10. **Setting $Q = W_n$ for isothermal steam processes:** Only ideal gases have $\Delta U = 0$ at constant $T$. For steam at constant $T$, $W_n = Q - m(u_2 - u_1)$.
11. **Missing the $5.404$ or $778.17$ conversion in English $P\,dV$ work:** Multiplying `psia` by $\text{ft}^3$ does not yield `Btu`; divide by $5.404\ \text{psia}\cdot\text{ft}^3/\text{Btu}$ (from $778.17/144$).
12. **Mixing `rpm` and `rev/s` in shaft power:** $\dot{W}_{\text{sh}} = 2\pi \dot{n} T$ requires $\dot{n}$ in $\text{rev/s}$ ($\text{rpm}/60$); using `rpm` directly inflates power by $60\times$.
13. **Dropping the factor of $2$ on soap/liquid films:** A stretched liquid film on a wire frame has **two** liquid–air interfaces (top and bottom), so $dA = 2b\,dx$.
14. **Ignoring latent heat in water/ice calorimetry:** Check whether the temperature crosses $0{}^\circ\text{C}$ ($L_f = 334\ \text{kJ/kg}$) or $100{}^\circ\text{C}$ ($L_v = 2257\ \text{kJ/kg}$) before equating $m_h c_h \Delta T_h = m_c c_c \Delta T_c$.

---

## Appendix C. Source index

### Çengel & Boles (2015), *Thermodynamics: An Engineering Approach*, 8th ed.

| Chapter & Section | Book pp. (PDF pp.) | Topic | Mapped to pack section |
|---|---|---|---|
| Ch. 2 §2–1 to §2–2 | 51–60 (78–87) | Energy forms ($E, \text{KE}, \text{PE}, U, e_{\text{mech}}$), Examples 2–1, 2–2 | Section 1 (Worked Examples 1, 2) |
| Ch. 2 §2–3 to §2–4 | 60–66 (87–93) | Heat vs. work, sign conventions, path functions, electrical work, Examples 2–3 to 2–6 | Section 2, Section 3.1 |
| Ch. 2 §2–5 | 66–70 (93–97) | Shaft, spring, elastic bar, surface tension, raising, acceleration work, Examples 2–7 to 2–9 | Section 3 (Worked Examples 3–5) |
| Ch. 2 §2–6 | 70–77 (97–104) | First Law, energy balance, cycle $Q = W$, Example 2–10 | Section 4.1 (Worked Example 6) |
| Ch. 2 §2–7 | 78–85 (105–112) | Conversion, pump, turbine, motor, generator efficiencies, Examples 2–15, 2–16 | Section 4.2 (Worked Examples 7, 8) |
| Ch. 2 §2–7 (Env.) & §2–8 | 85–100 (112–127) | Energy & environment; conduction, convection, radiation bridge (covered in full in Heat Transfer) | Section 2.1 (brief mode definitions) |
| Ch. 4 §4–1 | 163–170 (190–197) | Moving boundary ($P\,dV$) work, spring work, Examples 4–1 to 4–4 | Section 5 (Worked Examples 9–11) |
| Ch. 4 §4–2 | 170–174 (197–201) | Closed-system energy balance, $\Delta U + W_b = \Delta H$, Examples 4–5, 4–6 | Sections 6.1, 7.2 (Worked Examples 16, 17) |
| Ch. 4 §4–3 to §4–4 | 174–183 (201–210) | Specific heats, ideal-gas $\Delta u, \Delta h$, Examples 4–7 to 4–10 | Section 5 (Example 12), Section 6 (Examples 13, 14) |
| Ch. 4 §4–5 | 183–187 (210–214) | Incompressible solids/liquids, compressed liquid $\Delta h$, calorimetry, Examples 4–11, 4–12 | Section 7.3 (Worked Examples 18, 19) |
| Ch. 4 Special Topic | 187–195 (214–222) | Biological systems, BMI, food Calories | Not used (outside PIPE board scope) |

### Capote & Mandawe, *Power Plant Engineering Reviewer* (carried over from prior note)

| Reviewer page | Topic | Mapped to pack section |
|---|---|---|
| pp. 3–5 | Sensible/latent heat, enthalpy vs. internal energy, $W_n$ vs. $W_s$ | Sections 1.2, 2.1, 3.2 |
| pp. 8–17 | Ideal-gas $\Delta S$ warning and five nonflow ideal-gas processes (Figs. 02–11) | Sections 6.2, 6.3 |
| pp. 21–26 | Six pure-substance vapor processes and throttling calorimeter (Figs. 14–19) | Section 7.1 |

### Agulan, *ME 414 Thermodynamics 1* Lecture L1.0

| Slide | Topic | Mapped to pack section |
|---|---|---|
| Slide 27 | First Law statement (energy conversion and transfer) | Section 4.1 (`[^first-law]`) |

[^first-law]: The lecture wording prints "it can only be transferred from one form to another." Energy is **converted** (transformed) from one form to another—for example chemical to thermal in a furnace or thermal to mechanical in a turbine—and **transferred** from one system to another as heat, as work, or with a mass flow. The two verbs describe distinct mechanisms, and the First Law governs both. *(Agulan L1.0, slide 27)*
