---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Second law, entropy & availability"
subtopic:
  - "Second-law statements & PMM"
  - "Carnot cycles"
  - "Heat engines & thermal efficiency"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Directionality of thermodynamic processes
  - Thermal energy reservoirs, heat sources, and heat sinks
  - Heat engines and thermal efficiency
  - Kelvin-Planck statement of the second law
  - Refrigerators, heat pumps, and coefficients of performance
  - Clausius statement and equivalence with Kelvin-Planck
  - Perpetual-motion machines (PMM1 and PMM2)
  - Reversible and irreversible processes and sources of irreversibility
  - Internal, external, and total reversibility
  - Carnot cycle (power and reversed) and Carnot principles
  - Thermodynamic (Kelvin) temperature scale
  - Carnot heat engine, quality of energy, and second-law limits
  - Carnot refrigerators and heat pumps
  - Ideal-gas Carnot cycle volume ratios and Carnot engines in series
sources:
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 6 §6-1 to §6-11 (pp. 276-311; PDF pp. 303-338)"
  - "Capote and Mandawe, Power Plant Engineering Reviewer (pp. 5, 26-27, carried over from prior course note)"
  - "Agulan, Thermodynamics Lecture 1.0, slide 27 (carried over from prior course note)"
tags:
  - Second-law-entropy-and-availability
  - Second-law-statements-and-PMM
  - Heat-engines-and-thermal-efficiency
  - Carnot-cycles
needs:
  - "[[First Law for Open Systems (Control Volumes)]]"
---

# The Second Law of Thermodynamics

> [!abstract] Overview
> - **Section 1** establishes why processes proceed in one natural direction even when the reverse would conserve energy, introduces the increase-of-entropy criterion, and defines thermal energy reservoirs (sources and sinks).
> - **Section 2** develops the thermodynamic model of heat engines, defines thermal efficiency $\eta_{\text{th}}$, states the Kelvin–Planck form of the second law, and shows why a cyclic engine cannot operate without a cold sink (Worked Examples 1 and 2).
> - **Section 3** covers refrigerators and heat pumps, derives $\text{COP}_R$ and $\text{COP}_{\text{HP}} = \text{COP}_R + 1$, states the Clausius form of the second law, and proves its equivalence to the Kelvin–Planck statement (Worked Examples 3 and 4).
> - **Section 4** classifies perpetual-motion machines (PMM1 vs. PMM2), identifies the physical causes of irreversibility (friction, unrestrained expansion, finite-$\Delta T$ heat transfer), and distinguishes internal, external, and total reversibility.
> - **Section 5** constructs the forward and reversed Carnot cycles, presents both Carnot principles, preserves the classical heat-coil Carnot cycle numbering, and derives the thermodynamic (Kelvin) temperature scale.
> - **Section 6** applies Carnot limits to heat engines, refrigerators, and heat pumps, quantifies the thermal quality of energy, covers practical household refrigerator loads, and adds board techniques for ideal-gas Carnot volume ratios and Carnot engines in series (Worked Examples 5 through 10).
> - **Section 7** provides seven self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and **Appendices A–C**. Quantitative entropy calculations ($\Delta s$ of ideal gases and pure substances, $T$-$s$ / $h$-$s$ diagrams, isentropic efficiencies, and exergy) live in [[Entropy]].

**Sources.** Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (McGraw-Hill, 2015), Chapter 6 §6-1 to §6-11 (pp. 276–311; PDF pp. 303–338); Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer* (pp. 5, 26–27, carried over from the prior course note); and Agulan, *Thermodynamics Lecture 1.0*, slide 27.

**How to read this pack.** Sections 1 through 4 build the physical laws and sign-free energy accounting used on every power and refrigeration cycle problem. Sections 5 and 6 turn those laws into quantitative upper bounds ($\eta_{\text{th,rev}}$, $\text{COP}_{R,\text{rev}}$, $\text{COP}_{\text{HP,rev}}$) and solve ten worked examples spanning steam power plants, fuel burn rates, refrigeration systems, series Carnot engines, and saturation-dome cycles.

**Assumed background.** Basic system boundaries and energy forms from [[Introduction, Systems, and Basic Concepts]], absolute temperature scales ($\text{K}$ and ${}^\circ\text{R}$) from [[Temperature and the Zeroth Law]], saturation properties of pure substances from [[Properties of Pure Compressible Substances]], ideal-gas relations from [[Equations of State; Ideal and Real Gases]], closed-system First Law processes from [[Energy, Work, Heat, and the First Law for Closed Systems]], and steady-flow energy balances from [[First Law for Open Systems (Control Volumes)]] (see [[Thermodynamics 1 Overview]]).

---

## 1. Directionality of processes and thermal energy reservoirs

### 1.1 Process direction and the second law

Every physical process must obey the **First Law of Thermodynamics** (conservation of energy), yet satisfying the First Law does not guarantee that a process can actually occur *(Çengel Ch. 6, p. 276)*. A cup of hot coffee left in a cooler room cools down because heat flows from the coffee to the air; the reverse process—the room air heating the coffee until it boils—would still satisfy the First Law if the air lost the same energy the coffee gained, but it never occurs. Likewise, passing electric current through a resistor heats a room, whereas heating the wire does not generate an electric current; a falling weight turning a paddle wheel warms the fluid in an insulated tank, whereas heating the fluid will not spin the paddle wheel and lift the weight *(Çengel Ch. 6, p. 276)*.

These observations show that **thermodynamic processes occur in one definite direction** and not in the reverse direction. The **Second Law of Thermodynamics** supplies the directional rule: a process cannot occur unless it satisfies **both the first and second laws** *(Çengel Ch. 6, p. 276)*. Beyond fixing process direction, the second law also establishes that **energy has quality as well as quantity**, defines theoretical perfection for thermodynamic cycles, and determines how far chemical reactions proceed *(Çengel Ch. 6, pp. 276–277)*.

> [!info] Entropy (introductory second-law role)
> **Entropy** ($S$) is the thermodynamic property used to detect second-law violations and measure the lack of potential (quality) of energy to do work.
>
> In an isolated system—one exchanging no heat, work, or mass with anything else—**the entropy never decreases** ($\Delta S_{\text{isolated}} \ge 0$): it stays constant in a reversible limit and increases in every actual (irreversible) process.[^isolated]
>
> Formula: $\Delta S_{\text{isolated}} \ge 0$
>
> Units: $\text{kJ/K}$ ($\text{Btu}/{}^\circ\text{R}$)
>
> Example: If $1\ \text{kJ}$ of heat passes directly from a $500\ \text{K}$ reservoir to a $300\ \text{K}$ reservoir (an isolated pair), $\Delta S = -\dfrac{1\ \text{kJ}}{500\ \text{K}} + \dfrac{1\ \text{kJ}}{300\ \text{K}} = -0.00200 + 0.00333 = +0.00133\ \text{kJ/K} > 0$, so spontaneous cooling proceeds. The reverse flow (cold to hot alone) gives $\Delta S = -0.00133\ \text{kJ/K} < 0$, which the second law forbids.
>
> *(Çengel Ch. 6, p. 276; Agulan L1.0, slide 27; full property tables and calculations live in [[Entropy]])*

> [!tip] Quick fact
> Whenever energy is exchanged or converted from one form to another, the total quantity of energy is conserved (First Law), while the potential of that energy to do work (its quality) decreases unless the process is idealized as reversible (Second Law). *(Çengel Ch. 6, pp. 276–277)*

![[1.7-01-second-law-directionality-reservoirs.png|480]]
*Left: Spontaneous heat flow satisfies both laws, while spontaneous cold-to-hot flow violates the second law despite conserving energy. Right: A thermal energy source supplies $Q_H$ and a thermal energy sink absorbs $Q_L$ at constant temperature. Adapted from Çengel Ch. 6, Figs. 6–1 to 6–7 (pp. 276–277).*

### 1.2 Thermal energy reservoirs

To analyze cyclic devices cleanly, thermodynamics idealizes large isothermal environments as **thermal energy reservoirs**. Any physical body whose thermal energy capacity ($m c$) is large enough relative to the heat exchanged that its temperature does not change measurably can be modeled as a reservoir *(Çengel Ch. 6, p. 277)*. Examples include the atmosphere, oceans, rivers, and lakes; two-phase liquid–vapor mixtures undergoing phase change at fixed pressure; controlled industrial furnaces; and even room air relative to a small appliance *(Çengel Ch. 6, p. 277)*.

> [!info] Thermal energy reservoir, source, and sink
> A **thermal energy reservoir** (heat reservoir) is a hypothetical body with a large thermal energy capacity ($m c$) that can supply or absorb finite amounts of heat without undergoing any change in temperature.
>
> - A **source** is a reservoir that supplies energy in the form of heat ($Q_H$ at $T_H$).
> - A **sink** is a reservoir that absorbs energy in the form of heat ($Q_L$ at $T_L$).
>
> *(Çengel Ch. 6, p. 277)*

> [!tip] Quick fact
> Dumping large quantities of waste heat from power plants into rivers or lakes without temperature control raises water temperatures and disrupts aquatic ecosystems—a phenomenon termed **thermal pollution**. *(Çengel Ch. 6, p. 277)*

---

## 2. Heat engines, thermal efficiency, and the Kelvin–Planck statement

### 2.1 How heat engines convert heat to work

Mechanical work can be converted into heat directly and completely—for example, a paddle wheel stirring water raises its internal energy, which then leaves as heat—but heating the water will not spin the paddle wheel in reverse *(Çengel Ch. 6, p. 278)*. Converting heat continuously into work requires a specialized cyclic device called a **heat engine**.

> [!info] Heat engine
> A **heat engine** is a cyclic device that converts part of the heat it receives into mechanical work while rejecting the remainder to a lower-temperature sink. All heat engines share four characteristics:
> 1. They receive heat from a **high-temperature source** (furnace, nuclear reactor, solar collector, geothermal steam).
> 2. They convert **part** of that heat into **work** (usually a rotating shaft).
> 3. They reject the remaining **waste heat** to a **low-temperature sink** (atmosphere, river, cooling tower).
> 4. They **operate on a cycle**, returning a **working fluid** to its initial state.
>
> *(Çengel Ch. 6, p. 278)*

Internal-combustion engines (spark-ignition car engines and open gas turbines) operate in a **mechanical cycle** rather than a closed thermodynamic cycle because the exhaust gases are purged and replaced by fresh air and fuel instead of being cooled back to the intake state *(Çengel Ch. 6, p. 278)*. By contrast, a **steam power plant** is an external-combustion engine whose closed working-fluid loop (boiler, turbine, condenser, pump) matches the closed-cycle definition directly *(Çengel Ch. 6, pp. 278–279)*.

For the combined power-plant control boundary, all four heat and work magnitudes are written as positive quantities whose directions are fixed by their subscripts *(Çengel Ch. 6, p. 279)*:
- $Q_{\text{in}}$ (or $Q_H$) = heat supplied to steam in the boiler from the furnace at $T_H$
- $Q_{\text{out}}$ (or $Q_L$) = waste heat rejected from steam in the condenser to the sink at $T_L$
- $W_{\text{out}}$ = work delivered by the steam expanding through the turbine
- $W_{\text{in}}$ = work consumed by the pump to raise water to boiler pressure

The **net work output** is the turbine output minus the pump input; because the closed loop returns to its starting state ($\Delta U_{\text{cycle}} = 0$), the First Law for a cycle equates net work output to net heat input *(Çengel Ch. 6, p. 279)*:

$$W_{\text{net,out}} = W_{\text{out}} - W_{\text{in}} = Q_{\text{in}} - Q_{\text{out}} = Q_H - Q_L$$

where all heat and work magnitudes carry units of $\text{kJ}$ ($\text{Btu}$), or $\text{kW}$ ($\text{Btu/h}$) in rate form ($\dot{W}_{\text{net,out}} = \dot{Q}_H - \dot{Q}_L$).

### 2.2 Thermal efficiency and why $Q_L$ cannot be zero

The performance of any work-producing cyclic device is measured by its **thermal efficiency** $\eta_{\text{th}}$, defined as the ratio of desired net work output to required high-temperature heat input *(Çengel Ch. 6, p. 280)*:

> [!info] Thermal efficiency ($\eta_{\text{th}}$)
> **Thermal efficiency** is the fraction of the heat supplied from the high-temperature source that a heat engine converts into net work output.
>
> Formula: $\eta_{\text{th}} = \dfrac{W_{\text{net,out}}}{Q_H} = \dfrac{Q_H - Q_L}{Q_H} = 1 - \dfrac{Q_L}{Q_H}$
>
> Units: Dimensionless (often expressed as a percentage, $0 \le \eta_{\text{th}} < 100\%$)
>
> *(Çengel Ch. 6, p. 280)*

> [!tip] Quick fact
> Typical real-world thermal efficiencies are roughly **$25\%$** for spark-ignition automotive engines, up to **$40\%$** for diesel engines and large gas-turbine plants, and up to **$60\%$** for large combined gas–steam power plants. Even the best commercial heat engines reject nearly half of their input heat as waste. *(Çengel Ch. 6, pp. 280–281)*

Why can we not remove the condenser from a steam power plant and convert $100\%$ of $Q_H$ into work? Consider an ideal frictionless piston–cylinder gas engine initially at $30{}^\circ\text{C}$ resting on lower stops *(Çengel Ch. 6, pp. 281–282)*. Receiving $100\ \text{kJ}$ of heat from a $100{}^\circ\text{C}$ source lifts a load ($W = 15\ \text{kJ}$) to upper stops while raising the gas temperature to $90{}^\circ\text{C}$. Once the load is removed, the gas cannot return to $30{}^\circ\text{C}$ by transferring the remaining $85\ \text{kJ}$ back into the $100{}^\circ\text{C}$ source, because heat flows spontaneously only toward lower temperature. It must contact a colder sink (say $20{}^\circ\text{C}$) and reject $85\ \text{kJ}$ to close the cycle *(Çengel Ch. 6, pp. 281–282)*.

> [!note] "Heat cannot be converted $100\%$ into work" — the cycle qualifier
> A single **non-cyclic** process *can* convert heat completely into work: an ideal gas expanding isothermally has $\Delta U = 0$, so $Q = W_n$ exactly (see [[Energy, Work, Heat, and the First Law for Closed Systems]]). What cannot be done is to **return to the initial state in a cycle** without rejecting some heat to a colder sink. *(Capote & Mandawe, p. 5)*

![[1.7-02-heat-engine-kelvin-planck.png|480]]
*Left: Every working heat engine absorbs $Q_H$ from a source at $T_H$, outputs $W_{\text{net,out}}$, and rejects $Q_L > 0$ to a sink at $T_L$. Right: A cyclic engine producing net work from a single reservoir ($Q_L = 0$, $\eta_{\text{th}} = 100\%$) violates the Kelvin–Planck statement. Adapted from Çengel Ch. 6, Figs. 6–13 and 6–18 (pp. 280, 283).*

### 2.3 The Kelvin–Planck statement

> [!info] Kelvin–Planck statement of the second law
> **It is impossible for any device that operates on a cycle to receive heat from a single reservoir and produce a net amount of work.**
>
> Equivalently, no heat engine can have a thermal efficiency of $100\%$, and every continuous-cycle power plant must exchange heat with at least two thermal reservoirs at different temperatures.
>
> *(Çengel Ch. 6, p. 283; Capote & Mandawe, p. 5; Agulan L1.0, slide 27)*

> [!tip] Quick fact
> The impossibility of a $100\%$-efficient heat engine is a fundamental law of nature that holds for **both idealized (reversible) and actual (irreversible)** heat engines—it is not caused by friction or heat leaks. *(Çengel Ch. 6, p. 283)*

> [!example] Worked Example 1. Net power production of a heat engine (Çengel Example 6–1)
> Heat is transferred to a heat engine from a furnace at a rate of $80\ \text{MW}$. If the rate of waste heat rejection to a nearby river is $50\ \text{MW}$, determine the net power output and the thermal efficiency for this heat engine. *(Çengel Ch. 6, p. 282)*
>
> **Basis.** Steady cyclic operation; pipe and component heat losses to air are negligible; $\dot{Q}_H = 80\ \text{MW}$, $\dot{Q}_L = 50\ \text{MW}$.
>
> **Step 1. Determine net power output from cyclic energy conservation.**
> $$\dot{W}_{\text{net,out}} = \dot{Q}_H - \dot{Q}_L$$
> $$\dot{W}_{\text{net,out}} = 80\ \text{MW} - 50\ \text{MW} = 30\ \text{MW}$$
>
> **Step 2. Determine thermal efficiency.**
> $$\eta_{\text{th}} = \frac{\dot{W}_{\text{net,out}}}{\dot{Q}_H}$$
> $$\eta_{\text{th}} = \frac{30\ \text{MW}}{80\ \text{MW}} = 0.375 \quad (37.5\%)$$
>
> > [!success] Answer
> > $\dot{W}_{\text{net,out}} = 30\ \text{MW}$; $\eta_{\text{th}} = 37.5\%$.

> [!example] Worked Example 2. Fuel consumption rate of a car (Çengel Example 6–2)
> A car engine with a power output of $65\ \text{hp}$ has a thermal efficiency of $24\%$. Determine the fuel consumption rate of this car if the fuel has a heating value of $19{,}000\ \text{Btu/lbm}$ (that is, $19{,}000\ \text{Btu}$ of energy is released for each $\text{lbm}$ of fuel burned). *(Çengel Ch. 6, pp. 282–283)*
>
> **Basis.** Constant power output $\dot{W}_{\text{net,out}} = 65\ \text{hp}$; $\eta_{\text{th}} = 0.24$; $\text{HHV} = 19{,}000\ \text{Btu/lbm}$; conversion $1\ \text{hp} = 2545\ \text{Btu/h}$.[^hp-conversion]
>
> **Step 1. Compute required rate of heat input $\dot{Q}_H$ from thermal efficiency.**
> $$\dot{Q}_H = \frac{\dot{W}_{\text{net,out}}}{\eta_{\text{th}}}$$
> $$\dot{Q}_H = \frac{65\ \text{hp}}{0.24}\left(\frac{2545\ \text{Btu/h}}{1\ \text{hp}}\right) = 689{,}271\ \text{Btu/h}$$
>
> **Step 2. Divide heat input rate by the fuel heating value to obtain mass flow rate.**
> $$\dot{m}_{\text{fuel}} = \frac{\dot{Q}_H}{\text{HV}}$$
> $$\dot{m}_{\text{fuel}} = \frac{689{,}271\ \text{Btu/h}}{19{,}000\ \text{Btu/lbm}} = 36.28\ \text{lbm/h}$$
>
> > [!success] Answer
> > $\dot{m}_{\text{fuel}} = 36.3\ \text{lbm/h}$. (Notice that doubling thermal efficiency from $24\%$ to $48\%$ cuts fuel consumption in half.)

---

## 3. Refrigerators, heat pumps, and the Clausius statement

### 3.1 Refrigerators and heat pumps

Heat flows naturally from high temperature to low temperature; moving heat in the opposite direction—from a cold space to a warm environment—requires a cyclic device driven by external work, such as a **refrigerator** or a **heat pump** *(Çengel Ch. 6, pp. 283–285)*. A vapor-compression refrigerator circulates a refrigerant through four core components: compressor, condenser, expansion valve, and evaporator *(Çengel Ch. 6, p. 284)*.

Both refrigerators and heat pumps run on the same thermodynamic cycle; they differ only in which heat transfer is the **desired output** *(Çengel Ch. 6, p. 285)*:
- **Refrigerator:** the goal is to keep a cold space at $T_L$ by **removing $Q_L$** from it (exhausting $Q_H = Q_L + W_{\text{net,in}}$ to the warm room is incidental).
- **Heat pump:** the goal is to keep a warm space at $T_H$ by **supplying $Q_H$** to it (absorbing $Q_L$ from cold outdoor air, ground, or well water).

### 3.2 Coefficients of performance ($\text{COP}_R$ and $\text{COP}_{\text{HP}}$)

Because refrigerators and heat pumps commonly transfer more heat than the work input required, their performance is expressed as a **Coefficient of Performance ($\text{COP}$)** rather than an "efficiency" greater than $100\%$ *(Çengel Ch. 6, p. 285)*.

> [!info] Coefficient of performance of a refrigerator ($\text{COP}_R$) and heat pump ($\text{COP}_{\text{HP}}$)
> The **coefficient of performance** is the ratio of the desired heat transfer to the required net work input. By cyclic energy conservation, $W_{\text{net,in}} = Q_H - Q_L$.
>
> - **Refrigerator:** $\text{COP}_R = \dfrac{\text{Desired cooling}}{\text{Work input}} = \dfrac{Q_L}{W_{\text{net,in}}} = \dfrac{Q_L}{Q_H - Q_L} = \dfrac{1}{Q_H/Q_L - 1}$
> - **Heat pump:** $\text{COP}_{\text{HP}} = \dfrac{\text{Desired heating}}{\text{Work input}} = \dfrac{Q_H}{W_{\text{net,in}}} = \dfrac{Q_H}{Q_H - Q_L} = \dfrac{1}{1 - Q_L/Q_H}$
> - **Exact identity (same cycle and temperatures):** $\text{COP}_{\text{HP}} = \text{COP}_R + 1$
>
> Units: Dimensionless ($\text{COP}_R > 0$; $\text{COP}_{\text{HP}} > 1$ for any device supplying $Q_L > 0$)
>
> *(Çengel Ch. 6, pp. 285–286)*

> [!tip] Quick fact
> For fixed $Q_L$ and $Q_H$, $\text{COP}_{\text{HP}} = \text{COP}_R + 1$ strictly. Because $\text{COP}_R \ge 0$, a heat pump always delivers at least as much heat as the electrical work it consumes ($\text{COP}_{\text{HP}} \ge 1$) and outperforms $1:1$ electric resistance heating ($\text{COP} = 1$). *(Çengel Ch. 6, pp. 285–286)*

In air-conditioning and heat-pump practice, performance is also quoted using the **Energy Efficiency Ratio ($\text{EER}$)**—the heat removed in $\text{Btu/h}$ per watt-hour ($\text{W}$) of electric input—so $\text{EER} = 3.412\,\text{COP}_R$ *(Çengel Ch. 6, p. 286)*. Typical commercial refrigeration COPs drop sharply as target temperature decreases: $2.6\text{–}3.0$ for preparation rooms, $2.3\text{–}2.6$ for meat/dairy/produce coolers, $1.2\text{–}1.5$ for frozen-food freezers, and $1.0\text{–}1.2$ for ice-cream units *(Çengel Ch. 6, p. 287)*.

![[1.7-03-refrigerator-heat-pump-clausius.png|480]]
*Left: Refrigerator removing $Q_L$ from $T_L$ ($\text{COP}_R = Q_L/W_{\text{in}}$). Center: Heat pump delivering $Q_H$ to $T_H$ ($\text{COP}_{\text{HP}} = Q_H/W_{\text{in}} = \text{COP}_R + 1$). Right: Work-free heat transfer from cold to hot violates the Clausius statement. Adapted from Çengel Ch. 6, Figs. 6–20, 6–21, and 6–25 (pp. 284–285, 289).*

> [!example] Worked Example 3. Heat rejection by a refrigerator (Çengel Example 6–3)
> The food compartment of a refrigerator is maintained at $4{}^\circ\text{C}$ by removing heat from it at a rate of $360\ \text{kJ/min}$. If the required power input to the refrigerator is $2\ \text{kW}$, determine (a) the coefficient of performance of the refrigerator and (b) the rate of heat rejection to the room that houses the refrigerator. *(Çengel Ch. 6, p. 287)*
>
> **Basis.** Steady operating conditions; $\dot{Q}_L = 360\ \text{kJ/min}$; $\dot{W}_{\text{net,in}} = 2\ \text{kW} = 120\ \text{kJ/min}$.
>
> **Step 1. (a) Compute $\text{COP}_R$ with consistent rate units.**
> $$\text{COP}_R = \frac{\dot{Q}_L}{\dot{W}_{\text{net,in}}}$$
> $$\text{COP}_R = \frac{360\ \text{kJ/min}}{(2\ \text{kW})(60\ \text{kJ/(min}\cdot\text{kW)})} = \frac{360\ \text{kJ/min}}{120\ \text{kJ/min}} = 3.00$$
>
> **Step 2. (b) Compute heat rejected to the room via First Law energy balance.**
> $$\dot{Q}_H = \dot{Q}_L + \dot{W}_{\text{net,in}}$$
> $$\dot{Q}_H = 360\ \text{kJ/min} + 120\ \text{kJ/min} = 480\ \text{kJ/min} \quad (8.00\ \text{kW})$$
>
> > [!success] Answer
> > (a) $\text{COP}_R = 3.00$; (b) $\dot{Q}_H = 480\ \text{kJ/min}$ ($8.00\ \text{kW}$).

> [!example] Worked Example 4. Heating a house by a heat pump (Çengel Example 6–4)
> A heat pump maintains a house at $20{}^\circ\text{C}$ on a day when outdoor air drops to $-2{}^\circ\text{C}$. The house loses heat at a rate of $80{,}000\ \text{kJ/h}$. If the heat pump has a $\text{COP}_{\text{HP}}$ of $2.5$, determine (a) the power consumed by the heat pump and (b) the rate at which heat is absorbed from the cold outdoor air. *(Çengel Ch. 6, p. 288)*
>
> **Basis.** Steady state ($\dot{Q}_H = \dot{Q}_{\text{loss}} = 80{,}000\ \text{kJ/h}$); $\text{COP}_{\text{HP}} = 2.5$.
>
> **Step 1. (a) Compute required power input from $\text{COP}_{\text{HP}}$.**
> $$\dot{W}_{\text{net,in}} = \frac{\dot{Q}_H}{\text{COP}_{\text{HP}}}$$
> $$\dot{W}_{\text{net,in}} = \frac{80{,}000\ \text{kJ/h}}{2.5} = 32{,}000\ \text{kJ/h} = \frac{32{,}000\ \text{kJ/h}}{3600\ \text{s/h}} = 8.89\ \text{kW}$$
>
> **Step 2. (b) Compute heat absorbed from the cold outdoors.**
> $$\dot{Q}_L = \dot{Q}_H - \dot{W}_{\text{net,in}}$$
> $$\dot{Q}_L = 80{,}000\ \text{kJ/h} - 32{,}000\ \text{kJ/h} = 48{,}000\ \text{kJ/h}$$
>
> > [!success] Answer
> > (a) $\dot{W}_{\text{net,in}} = 32{,}000\ \text{kJ/h}$ ($8.89\ \text{kW}$, reported as $8.9\ \text{kW}$ in Çengel); (b) $\dot{Q}_L = 48{,}000\ \text{kJ/h}$.

### 3.3 The Clausius statement and equivalence with Kelvin–Planck

> [!info] Clausius statement of the second law
> **It is impossible to construct a device that operates in a cycle and produces no effect other than the transfer of heat from a lower-temperature body to a higher-temperature body.**
>
> In engineering terms, a refrigerator or heat pump cannot operate without a net external work input.[^clausius]
>
> *(Çengel Ch. 6, p. 288; Capote & Mandawe, p. 5; Agulan L1.0, slide 27)*

The **Kelvin–Planck** and **Clausius** statements are logically equivalent: any device that violates one can be coupled with an ordinary device to violate the other *(Çengel Ch. 6, pp. 289–290)*. Suppose a hypothetical heat engine violated Kelvin–Planck by converting $100\%$ of $Q_H$ from a hot reservoir into work $W_{\text{net}} = Q_H$ with zero heat rejection. Feeding that work to an ordinary refrigerator operating between $T_L$ and $T_H$ removes $Q_L$ from the cold reservoir and rejects $Q_H + Q_L$ to the hot reservoir. Treating the engine + refrigerator pair as one combined system, the hot reservoir has a net heat gain of $(Q_H + Q_L) - Q_H = Q_L$, and the combined device moves $Q_L$ from $T_L$ to $T_H$ with zero external work, violating the Clausius statement *(Çengel Ch. 6, pp. 289–290)*. Conversely, using a work-free Clausius-violating refrigerator to return $Q_L$ to the hot reservoir lets a heat engine operate effectively on a single reservoir and violates the Kelvin–Planck statement.

---

## 4. Perpetual-motion machines and reversibility

### 4.1 Perpetual-motion machines (PMM1 and PMM2)

Any proposed cyclic device that violates either the first or second law of thermodynamics is a **perpetual-motion machine** *(Çengel Ch. 6, p. 290)*.

> [!info] Perpetual-motion machine of the first kind (PMM1) and second kind (PMM2)
> - **PMM1:** A device that violates the **First Law of Thermodynamics** by creating energy (producing net work or heat continuously with zero energy input, or more work than total energy supplied).
> - **PMM2:** A device that satisfies the First Law (energy balances) but violates the **Second Law of Thermodynamics**—such as a cyclic power plant with no condenser ($100\%$ thermal efficiency, operating on one reservoir) or a work-free refrigerator.
>
> *(Çengel Ch. 6, pp. 290–291; Capote & Mandawe, p. 5)*

For example, a steam power plant heated by its own electric resistance heaters while simultaneously powering the pump and exporting electrical work $\dot{W}_{\text{net,out}}$ creates $\dot{W}_{\text{net,out}} + \dot{Q}_{\text{out}}$ out of nothing (**PMM1**) *(Çengel Ch. 6, pp. 290–291)*. Removing the condenser and feeding turbine exhaust straight to the pump while burning fuel in the boiler conserves energy ($\dot{W}_{\text{net,out}} = \dot{Q}_{\text{in}}$), yet operates on a single reservoir with zero heat rejection (**PMM2**) *(Çengel Ch. 6, p. 291)*.

> [!tip] Quick fact
> The **PMM1 vs. PMM2** distinction is a frequent board MCQ: **"creates energy from nothing"** = PMM1 (violates 1st Law); **"converts heat completely into work in a cycle / single reservoir / spontaneous cold-to-hot flow"** = PMM2 (violates 2nd Law). *(Çengel Ch. 6, p. 290)*

![[1.7-04-pmm-and-irreversibilities.png|480]]
*Left: PMM1 creates energy from nothing (1st-law violation), while PMM2 omits the condenser to convert heat from one reservoir completely into work (2nd-law violation). Right: Totally reversible heat transfer crosses an infinitesimal $dT$, whereas heat transfer across a finite $\Delta T$ is externally irreversible. Adapted from Çengel Ch. 6, Figs. 6–27, 6–28, and 6–35 (pp. 290–291, 295).*

### 4.2 Reversible processes and sources of irreversibility

To establish the theoretical ceiling on heat-engine efficiency and refrigeration COP, we define an idealized limiting process that wastes zero work potential.

> [!info] Reversible and irreversible processes
> - A **reversible process** is one that can be reversed **without leaving any trace on the surroundings**: at the end of the forward and reverse processes, both the system and the surroundings are restored to their exact initial states (requiring zero net heat and zero net work exchange between system and surroundings).
> - An **irreversible process** is any process that is not reversible; all actual processes occurring in nature are irreversible.
>
> *(Çengel Ch. 6, pp. 292–293)*

Engineers use reversible processes for two reasons: (1) the system stays in equilibrium throughout, making analysis exact, and (2) reversible processes set the **theoretical performance limit**—work-producing devices (turbines, engines) deliver the **maximum work**, and work-consuming devices (compressors, pumps, fans) require the **minimum work**, when all processes are reversible *(Çengel Ch. 6, pp. 292–293)*.

The physical factors that render a process irreversible are called **irreversibilities** *(Çengel Ch. 6, pp. 293–294)*:
1. **Friction** (solid-on-solid sliding, fluid-solid drag, or viscous shear within a fluid): converts mechanical work into thermal energy that cannot be converted completely back into work upon reversal.
2. **Unrestrained (free) expansion** (e.g., rupturing a membrane separating pressurized gas from a vacuum): restoring the initial volume requires work input and heat rejection, leaving a net change in the surroundings.
3. **Heat transfer across a finite temperature difference $\Delta T$**: heat flowing from $20{}^\circ\text{C}$ air to a $5{}^\circ\text{C}$ soda can only be undone by running a refrigerator, which requires work from the surroundings. Only heat transfer across an infinitesimal difference $dT \to 0$ is reversible.
4. **Mixing of two different fluids**, **electrical resistance** ($I^2 R$ dissipation), **inelastic solid deformation**, and **spontaneous chemical reactions**.

### 4.3 Internally, externally, and totally reversible processes

> [!info] Internal, external, and total reversibility
> - **Internally reversible:** No irreversibilities occur **within the system boundaries**; the system passes through quasi-equilibrium states, and forward and reverse paths coincide.
> - **Externally reversible:** No irreversibilities occur **outside the system boundaries** (e.g., heat transfer between a reservoir and a system whose outer boundary is at the reservoir's temperature, $\Delta T \to 0$).
> - **Totally reversible (reversible):** Both internally and externally reversible—no friction, no unrestrained expansion, no non-quasi-equilibrium steps, and no heat transfer across a finite $\Delta T$.
>
> *(Çengel Ch. 6, pp. 294–295)*

> [!tip] Quick fact
> Boiling or condensing a pure substance at constant pressure inside a frictionless piston–cylinder is **internally reversible**, even if the external furnace or cooling water sits $10{}^\circ\text{C}$ away; it becomes **totally reversible** only when the external temperature difference shrinks to $dT$. *(Çengel Ch. 6, p. 295)*

---

## 5. The Carnot cycle, Carnot principles, and the thermodynamic temperature scale

### 5.1 The four processes of the Carnot cycle

Proposed in 1824 by French engineer Sadi Carnot, the **Carnot cycle** is a totally reversible cycle composed of **two reversible isothermal processes and two reversible adiabatic (isentropic) processes**, executable in either a closed piston–cylinder system or a steady-flow plant *(Çengel Ch. 6, p. 295)*.

> [!info] Carnot cycle
> The **Carnot cycle** is the most efficient cycle that can operate **between two given constant-temperature reservoirs** ($T_H$ and $T_L$). It consists of four totally reversible steps:
> 1. **Reversible isothermal expansion ($T_H = \text{const}$):** Cylinder head contacts source at $T_H$; gas expands slowly while absorbing heat $Q_H$ across an infinitesimal $dT$.
> 2. **Reversible adiabatic (isentropic) expansion ($T_H \to T_L$):** Insulation replaces the source; gas expands frictionlessly, doing work as temperature drops from $T_H$ to $T_L$.
> 3. **Reversible isothermal compression ($T_L = \text{const}$):** Insulation is removed and sink at $T_L$ is attached; piston compresses gas slowly while rejecting heat $Q_L$ across $dT$.
> 4. **Reversible adiabatic (isentropic) compression ($T_L \to T_H$):** Insulation is restored; frictionless compression raises gas temperature from $T_L$ back to $T_H$ and closes the cycle.
>
> *(Çengel Ch. 6, pp. 295–296; Capote & Mandawe, p. 26)*

If at state 3 we tried to save $Q_L$ by compressing adiabatically back up toward $T_H$, the gas would simply retrace the adiabatic expansion line back to state 2 with **zero enclosed area and zero net work** *(Çengel Ch. 6, p. 297)*. Rejecting $Q_L$ to the cold sink at $T_L$ is therefore geometric proof of the Kelvin–Planck requirement.

Because every step in the Carnot heat-engine cycle is totally reversible, reversing all four steps gives the **reversed Carnot cycle** (Carnot refrigeration / heat-pump cycle): the $P$-$V$ and $T$-$s$ paths remain identical, while heat and work arrows reverse direction ($Q_L$ absorbed at $T_L$, $Q_H$ rejected at $T_H$, net work $W_{\text{net,in}}$ supplied) *(Çengel Ch. 6, p. 297)*.

![[1.7-05-carnot-cycle-pv-ts-scale.png|480]]
*Computed Carnot cycle for air ($k = 1.4$, $T_H = 900\ \text{K}$, $T_L = 450\ \text{K}$). Left: $P$–$V$ diagram enclosing net work $W_{\text{net,out}}$ (clockwise for heat engine; counterclockwise for reversed Carnot cycle). Right: $T$–$s$ rectangle showing $Q_H = T_H \Delta s$, $Q_L = T_L \Delta s$, and $\eta_{\text{th,rev}} = 1 - T_L/T_H$.*

### 5.2 Classical Philippine reviewer Carnot diagram and entropy bookkeeping

Philippine board reviewers (following Capote & Mandawe) often draw the steady-flow Carnot cycle with a **heat-coil schematic** and number the states so that **4–1** is isothermal heat addition and **1–2** is isentropic expansion:

![[ppe-ch01a-thermo-fig-20.png|480]]
*Schematic: pump (work in) $\to$ heat added (coil) $\to$ engine (work out) $\to$ heat rejected (coil) $\to$ back to pump. $P$–$V$ diagram: closed loop $4 \to 1 \to 2 \to 3 \to 4$, traversed clockwise (net work output). $T$–$S$ diagram: rectangle $4 \to 1$ (heat addition at high $T_1$) $\to 2$ (isentropic expansion) $\to 3$ (heat rejection at low $T_2$) $\to 4$ (isentropic compression). (Capote & Mandawe, p. 26)*

In that numbering:
- Process $4\text{–}1$: Isothermal heat addition at $T_1$ ($Q_A = T_1(S_1 - S_4)$)
- Process $1\text{–}2$: Isentropic expansion ($S_2 = S_1$)
- Process $2\text{–}3$: Isothermal heat rejection at $T_2$ ($Q_R = T_2(S_2 - S_3) = T_2(S_1 - S_4)$)
- Process $3\text{–}4$: Isentropic compression ($S_4 = S_3$)

Subtracting $Q_R$ from $Q_A$ gives the net work and efficiency directly from the $T$-$S$ rectangle *(Capote & Mandawe, pp. 26–27)*:

$$W_{\text{net}} = Q_A - Q_R = (T_1 - T_2)(S_1 - S_4)$$

$$e = \eta_{\text{th,rev}} = \frac{W_{\text{net}}}{Q_A} = 1 - \frac{Q_R}{Q_A} = \frac{T_1 - T_2}{T_1} = 1 - \frac{T_2}{T_1} \qquad\text{and}\qquad \frac{Q_R}{Q_A} = \frac{T_2}{T_1}$$

*(Note: $S_1$–$S_4$ above are total entropies in $\text{kJ/K}$, and $T_1, T_2$ correspond to $T_H, T_L$ in Çengel's notation; both numberings yield the exact same efficiency and heat ratio.)*

### 5.3 The Carnot principles and the thermodynamic temperature scale

> [!tip] Quick fact
> **The Two Carnot Principles:**
> 1. The efficiency of an **irreversible** heat engine is **always less than** the efficiency of a reversible one operating between the same two reservoirs ($\eta_{\text{th,irrev}} < \eta_{\text{th,rev}}$).
> 2. The efficiencies of **all reversible** heat engines operating between the same two reservoirs are **identical** ($\eta_{\text{th,rev},A} = \eta_{\text{th,rev},B}$), regardless of the working fluid or mechanical design.
>
> *(Çengel Ch. 6, p. 297)*

> [!note] "Most efficient," qualified — Carnot's theorem
> Calling Carnot "the most efficient thermodynamic cycle" without qualification is false: thermal efficiency depends on the reservoir temperatures, so a Carnot cycle between narrow limits is easily beaten by a real engine between wide limits (a Carnot engine between $400\ \text{K}$ and $300\ \text{K}$ has $\eta = 25\%$; an ordinary gas turbine between $1400\ \text{K}$ and $300\ \text{K}$ easily exceeds $25\%$). The true theorem holds **between the same two constant-temperature reservoirs**, which is also why ideal **Stirling** and **Ericsson** cycles (using ideal regeneration) match Carnot efficiency between the same $T_H$ and $T_L$. *(Capote & Mandawe, p. 26; Çengel Ch. 6, p. 297)*

The first Carnot principle is proved by contradiction: if an irreversible engine had $\eta_{\text{th,irrev}} > \eta_{\text{th,rev}}$, reversing the reversible engine into a refrigerator and coupling both to the same reservoirs would eliminate net heat exchange at $T_H$ while producing net work $W_{\text{irrev}} - W_{\text{rev}} > 0$ from the single reservoir at $T_L$, which violates the Kelvin–Planck statement *(Çengel Ch. 6, p. 298)*.

Because every reversible engine between $T_H$ and $T_L$ has the same efficiency independent of the working fluid, the heat ratio $Q_H/Q_L$ depends only on reservoir temperatures: $Q_H/Q_L = f(T_H, T_L)$. Cascading three reversible engines across $T_1 > T_2 > T_3$ gives $f(T_1, T_3) = f(T_1, T_2)\,f(T_2, T_3)$, which forces $f(T_H, T_L) = \phi(T_H)/\phi(T_L)$ *(Çengel Ch. 6, pp. 299–300)*. Lord Kelvin chose the linear scale $\phi(T) = T$, defining the **thermodynamic (Kelvin) temperature scale**:

$$\left(\frac{Q_H}{Q_L}\right)_{\text{rev}} = \frac{T_H}{T_L}$$

Assigning the triple point of water the exact value $T_{\text{tp}} = 273.16\ \text{K}$ defines the kelvin magnitude as $1/273.16$ of the interval from absolute zero to the triple point of water and fixes $T(\text{K}) = T({}^\circ\text{C}) + 273.15$ *(Çengel Ch. 6, p. 300)*.

> [!info] Thermodynamic temperature scale
> A **thermodynamic temperature scale** is an absolute temperature scale independent of the physical properties of any thermometric substance, defined via reversible heat-transfer ratios:
>
> Formula: $\left(\dfrac{Q_H}{Q_L}\right)_{\text{rev}} = \dfrac{T_H}{T_L}$, with $T = 273.16\left(\dfrac{Q}{Q_{\text{tp}}}\right)_{\text{rev}}$
>
> Units: $\text{K}$ (SI) or ${}^\circ\text{R}$ (English)
>
> *(Çengel Ch. 6, p. 300)*

---

## 6. The Carnot heat engine, quality of energy, and Carnot refrigerators and heat pumps

### 6.1 Carnot heat engine efficiency and comparison with real engines

Substituting $(Q_L/Q_H)_{\text{rev}} = T_L/T_H$ into $\eta_{\text{th}} = 1 - Q_L/Q_H$ yields the **Carnot efficiency** *(Çengel Ch. 6, p. 301)*:

> [!info] Carnot thermal efficiency ($\eta_{\text{th,rev}}$)
> The **Carnot efficiency** is the maximum possible thermal efficiency any heat engine can achieve when operating between two thermal reservoirs at absolute temperatures $T_H$ and $T_L$.
>
> Formula: $\eta_{\text{th,rev}} = 1 - \dfrac{T_L}{T_H} = \dfrac{T_H - T_L}{T_H}$
>
> Units: $T_H, T_L$ **must be absolute** ($\text{K}$ or ${}^\circ\text{R}$); $\eta_{\text{th,rev}}$ is dimensionless (or $\%$).
>
> Comparison test for any proposed heat engine between $T_H$ and $T_L$:
> - $\eta_{\text{th}} < \eta_{\text{th,rev}}$ $\implies$ **irreversible (actual, possible)** heat engine
> - $\eta_{\text{th}} = \eta_{\text{th,rev}}$ $\implies$ **reversible (ideal Carnot)** heat engine
> - $\eta_{\text{th}} > \eta_{\text{th,rev}}$ $\implies$ **impossible** heat engine (violates 2nd law)
>
> *(Çengel Ch. 6, p. 301)*

> [!important] $T_H$ and $T_L$ must be **absolute** ($\text{K}$ or ${}^\circ\text{R}$) — never ${}^\circ\text{C}$ or ${}^\circ\text{F}$
> Using Celsius or Fahrenheit directly in $\eta_{\text{th,rev}} = 1 - T_L/T_H$ or $Q_L/Q_H = T_L/T_H$ is one of the most heavily tested board traps. Between $300{}^\circ\text{C}$ ($573.15\ \text{K}$) and $40{}^\circ\text{C}$ ($313.15\ \text{K}$), the true Carnot efficiency is $1 - 313.15/573.15 = 45.4\%$, whereas plugging in Celsius directly gives $1 - 40/300 = 86.7\%$—wrong, and commonly planted as an exam distractor. *(Çengel Ch. 6, p. 301; Capote & Mandawe, pp. 26–27)*

Real power-plant efficiencies ($35\text{–}45\%$) look modest compared to $100\%$, but $100\%$ is physically meaningless. Measured against the true ceiling—for example, $\eta_{\text{th,rev}} = 1 - 300/1000 = 70\%$ for $T_H = 1000\ \text{K}$ and $T_L = 300\ \text{K}$—a $40\%$ plant achieves a **second-law efficiency** of $\eta_{II} = \eta_{\text{th}}/\eta_{\text{th,rev}} = 0.40/0.70 = 57.1\%$ *(Çengel Ch. 6, p. 301)*.

> [!note] Sink temperature $T_L$ vs. source temperature $T_H$ — sensitivity of Carnot efficiency
> Differentiating $\eta_{\text{th,rev}} = 1 - T_L/T_H$ shows $\dfrac{\partial \eta}{\partial T_L} = -\dfrac{1}{T_H}$ while $\dfrac{\partial \eta}{\partial T_H} = \dfrac{T_L}{T_H^2}$. Since $T_L < T_H$ always, **lowering the sink temperature $T_L$ by $1\ \text{K}$ raises efficiency more than raising $T_H$ by $1\ \text{K}$**. In practice, $T_L$ is pinned by the ambient cooling water or air, while $T_H$ is capped by turbine and superheater metallurgy (around $540\text{–}620{}^\circ\text{C}$ for conventional steam plants). *(Capote & Mandawe, p. 27; Çengel Ch. 6, p. 302)*

> [!example] Worked Example 5. Analysis of a Carnot heat engine (Çengel Example 6–5)
> A Carnot heat engine receives $500\ \text{kJ}$ of heat per cycle from a high-temperature source at $652{}^\circ\text{C}$ and rejects heat to a low-temperature sink at $30{}^\circ\text{C}$. Determine (a) the thermal efficiency of this Carnot engine and (b) the amount of heat rejected to the sink per cycle. *(Çengel Ch. 6, p. 302)*
>
> **Basis.** Reversible Carnot cycle; $Q_H = 500\ \text{kJ}$; absolute temperatures converted using Çengel's $+273$ convention.[^carnot-kelvin-offset]
>
> **Step 1. (a) Convert temperatures to Kelvin and compute Carnot efficiency.**
> $$T_H = 652 + 273 = 925\ \text{K}$$
> $$T_L = 30 + 273 = 303\ \text{K}$$
> $$\eta_{\text{th,rev}} = 1 - \frac{T_L}{T_H} = 1 - \frac{303\ \text{K}}{925\ \text{K}} = 0.6724 \quad (67.2\%)$$
>
> **Step 2. (b) Compute heat rejected per cycle using $(Q_L/Q_H)_{\text{rev}} = T_L/T_H$.**
> $$Q_{L,\text{rev}} = \left(\frac{T_L}{T_H}\right) Q_{H,\text{rev}}$$
> $$Q_{L,\text{rev}} = \left(\frac{303\ \text{K}}{925\ \text{K}}\right)(500\ \text{kJ}) = 163.78\ \text{kJ} \approx 164\ \text{kJ}$$
>
> > [!success] Answer
> > (a) $\eta_{\text{th,rev}} = 67.2\%$; (b) $Q_{L,\text{rev}} = 164\ \text{kJ}$.

### 6.2 Quality of energy

Holding the sink fixed at $T_L = 303\ \text{K}$ in Example 5 and lowering the source temperature $T_H$ sharply reduces the maximum work fraction: from $67.2\%$ at $925\ \text{K}$, to $62.1\%$ at $800\ \text{K}$, $56.7\%$ at $700\ \text{K}$, $39.4\%$ at $500\ \text{K}$, and $13.4\%$ at $350\ \text{K}$ *(Çengel Ch. 6, p. 302)*.

> [!tip] Quick fact
> **Thermal energy has quality as well as quantity:** the higher the source temperature $T_H$, the greater the fraction of thermal energy convertible into work. Transferring heat across a temperature drop—say $100\ \text{kJ}$ from $1000\ \text{K}$ to $300\ \text{K}$—conserves the $100\ \text{kJ}$ quantity but destroys its $70\ \text{kJ}$ maximum work potential (energy degradation). *(Çengel Ch. 6, pp. 302–303)*

That is why solar-pond plants ($T_H \approx 350\ \text{K}$) achieve real efficiencies below $5\%$ despite free solar energy, and why tropical ocean-thermal energy conversion (OTEC) struggles economically despite vast low-temperature energy reserves *(Çengel Ch. 6, p. 303)*.

![[1.7-06-carnot-limits-energy-quality.png|480]]
*Left: Carnot thermal efficiency vs. source temperature $T_H$ for $T_L = 303\ \text{K}$ (Çengel Fig. 6–48 points marked) between the achievable and impossible regions. Right: Carnot $\text{COP}_{\text{HP,rev}}$ and $\text{COP}_{R,\text{rev}}$ vs. cold temperature $T_L$ at $T_H = 300\ \text{K}$, showing $\text{COP}_{\text{HP,rev}} - \text{COP}_{R,\text{rev}} = 1$ and the rapid drop at cryogenic $T_L$.*

### 6.3 Board derivations: ideal-gas Carnot volume ratios and Carnot engines in series

Two algebraic extensions of the Carnot cycle appear regularly in Philippine ME board problems:

1. **Ideal-gas Carnot cycle in terms of volumes ($V_1, V_2, V_3, V_4$):** In standard $1\text{–}2\text{–}3\text{–}4$ numbering (isothermal expansion $1\to 2$ at $T_H$, isentropic expansion $2\to 3$, isothermal compression $3\to 4$ at $T_L$, isentropic compression $4\to 1$):
   $$\frac{T_H}{T_L} = \left(\frac{V_3}{V_2}\right)^{k-1} = \left(\frac{V_4}{V_1}\right)^{k-1} \implies \frac{V_2}{V_1} = \frac{V_3}{V_4}$$
   Therefore, using the **isentropic expansion ratio** $r_e = V_3/V_2$ (or compression ratio $V_4/V_1$), the Carnot efficiency can be calculated directly from volumes and $k = c_p/c_v$ without knowing temperatures:
   $$\eta_{\text{th,rev}} = 1 - \frac{T_L}{T_H} = 1 - \left(\frac{V_2}{V_3}\right)^{k-1} = 1 - \left(\frac{V_1}{V_4}\right)^{k-1}$$

2. **Two Carnot heat engines A and B in series:** Engine A operates between $T_1$ and intermediate temperature $T_2$, rejecting $Q_2$ to Engine B, which operates between $T_2$ and $T_3$:
   - **Condition 1 — Equal thermal efficiencies ($\eta_A = \eta_B$):**
     $$1 - \frac{T_2}{T_1} = 1 - \frac{T_3}{T_2} \implies T_2 = \sqrt{T_1 T_3} \quad\text{(geometric mean)}$$
   - **Condition 2 — Equal work outputs ($W_A = W_B$):** Because $Q_1/T_1 = Q_2/T_2 = Q_3/T_3$ for reversible engines, $W_A = Q_1 - Q_2 = W_B = Q_2 - Q_3$ gives:
     $$T_1 - T_2 = T_2 - T_3 \implies T_2 = \frac{T_1 + T_3}{2} \quad\text{(arithmetic mean)}$$
   - **Overall efficiency:** Regardless of $T_2$, the combined pair is equivalent to a single Carnot engine between $T_1$ and $T_3$, so $\eta_{\text{total}} = 1 - \dfrac{T_3}{T_1} = \eta_A + \eta_B - \eta_A \eta_B$.

> [!example] Worked Example 6. Ideal-gas Carnot engine from cycle volumes (Board-format problem)
> An ideal-gas Carnot engine uses air ($k = 1.40$) as the working fluid. Beginning with isothermal heat addition at $900\ \text{K}$, the cycle volumes are $V_1 = 0.15\ \text{m}^3$, $V_2 = 0.30\ \text{m}^3$, and $V_3 = 1.80\ \text{m}^3$. Determine (a) the volume $V_4$ at the start of isentropic compression, (b) the low-temperature sink temperature $T_L$, and (c) the thermal efficiency $\eta_{\text{th}}$.
>
> **Basis.** Air ideal gas, constant specific heats ($k = 1.40$); standard Carnot numbering ($1\to 2$ isothermal at $T_H = 900\ \text{K}$, $2\to 3$ isentropic expansion, $3\to 4$ isothermal at $T_L$, $4\to 1$ isentropic compression).
>
> **Step 1. (a) Apply the Carnot volume-ratio identity $V_2/V_1 = V_3/V_4$.**
> $$V_4 = V_3 \left(\frac{V_1}{V_2}\right)$$
> $$V_4 = (1.80\ \text{m}^3)\left(\frac{0.15\ \text{m}^3}{0.30\ \text{m}^3}\right) = 0.900\ \text{m}^3$$
>
> **Step 2. (b) Solve for $T_L$ along isentropic expansion $2\to 3$.**
> $$T_L = T_H \left(\frac{V_2}{V_3}\right)^{k-1}$$
> $$T_L = (900\ \text{K})\left(\frac{0.30\ \text{m}^3}{1.80\ \text{m}^3}\right)^{1.40 - 1} = (900\ \text{K})\left(\frac{1}{6}\right)^{0.40} = 439.5\ \text{K}$$
>
> **Step 3. (c) Compute thermal efficiency.**
> $$\eta_{\text{th}} = 1 - \frac{T_L}{T_H} = 1 - \left(\frac{V_2}{V_3}\right)^{k-1}$$
> $$\eta_{\text{th}} = 1 - \frac{439.5\ \text{K}}{900\ \text{K}} = 0.5116 \quad (51.16\%)$$
>
> > [!success] Answer
> > (a) $V_4 = 0.900\ \text{m}^3$; (b) $T_L = 439.5\ \text{K}$ ($166.4{}^\circ\text{C}$); (c) $\eta_{\text{th}} = 51.16\%$.

> [!example] Worked Example 7. Two Carnot heat engines in series (Board-format problem)
> Two Carnot heat engines A and B operate in series between a high-temperature reservoir at $T_1 = 1200\ \text{K}$ and a low-temperature reservoir at $T_3 = 450\ \text{K}$. Engine A receives $\dot{Q}_1 = 400\ \text{kW}$ and rejects $\dot{Q}_2$ at intermediate temperature $T_2$ to Engine B. Determine the intermediate temperature $T_2$, individual efficiencies $\eta_A, \eta_B$, and total power output $\dot{W}_{\text{total}}$ if (a) both engines have equal thermal efficiencies, and (b) both engines deliver equal power.
>
> **Basis.** Reversible Carnot engines in series; $T_1 = 1200\ \text{K}$, $T_3 = 450\ \text{K}$, $\dot{Q}_1 = 400\ \text{kW}$.
>
> **Step 1. (a) Equal thermal efficiencies ($\eta_A = \eta_B$): geometric mean.**
> $$T_2 = \sqrt{T_1 T_3} = \sqrt{(1200\ \text{K})(450\ \text{K})} = 734.85\ \text{K}$$
> $$\eta_A = 1 - \frac{T_2}{T_1} = 1 - \frac{734.85\ \text{K}}{1200\ \text{K}} = 0.3876 \quad (38.76\%)$$
> $$\eta_B = 1 - \frac{T_3}{T_2} = 1 - \frac{450\ \text{K}}{734.85\ \text{K}} = 0.3876 \quad (38.76\%)$$
> $$\dot{W}_{\text{total}} = \dot{Q}_1 \left(1 - \frac{T_3}{T_1}\right) = (400\ \text{kW})\left(1 - \frac{450\ \text{K}}{1200\ \text{K}}\right) = 250.0\ \text{kW}$$
>
> **Step 2. (b) Equal power outputs ($\dot{W}_A = \dot{W}_B$): arithmetic mean.**
> $$T_2 = \frac{T_1 + T_3}{2} = \frac{1200\ \text{K} + 450\ \text{K}}{2} = 825.0\ \text{K}$$
> $$\eta_A = 1 - \frac{825.0\ \text{K}}{1200\ \text{K}} = 31.25\%, \qquad \eta_B = 1 - \frac{450\ \text{K}}{825.0\ \text{K}} = 45.45\%$$
> $$\dot{W}_A = \dot{W}_B = \frac{\dot{W}_{\text{total}}}{2} = \frac{250.0\ \text{kW}}{2} = 125.0\ \text{kW}$$
>
> > [!success] Answer
> > (a) $T_2 = 734.85\ \text{K}$, $\eta_A = \eta_B = 38.76\%$, $\dot{W}_{\text{total}} = 250.0\ \text{kW}$; (b) $T_2 = 825.0\ \text{K}$, $\eta_A = 31.25\%$, $\eta_B = 45.45\%$, $\dot{W}_A = \dot{W}_B = 125.0\ \text{kW}$ ($\dot{W}_{\text{total}} = 250.0\ \text{kW}$ unchanged).

### 6.4 Carnot refrigerators, heat pumps, and household refrigerator loads

Replacing $(Q_H/Q_L)_{\text{rev}}$ by $T_H/T_L$ in the COP definitions yields the Carnot (maximum theoretical) COPs for any refrigerator or heat pump between absolute temperatures $T_L$ and $T_H$ *(Çengel Ch. 6, pp. 304–305)*:

> [!info] Carnot refrigerator and heat pump COPs ($\text{COP}_{R,\text{rev}}$, $\text{COP}_{\text{HP,rev}}$)
> - **Carnot refrigerator:** $\text{COP}_{R,\text{rev}} = \dfrac{1}{T_H/T_L - 1} = \dfrac{T_L}{T_H - T_L}$
> - **Carnot heat pump:** $\text{COP}_{\text{HP,rev}} = \dfrac{1}{1 - T_L/T_H} = \dfrac{T_H}{T_H - T_L} = \text{COP}_{R,\text{rev}} + 1$
>
> Units: $T_H, T_L$ **must be absolute** ($\text{K}$ or ${}^\circ\text{R}$); COP is dimensionless.
>
> Feasibility test between $T_L$ and $T_H$: $\text{COP} < \text{COP}_{\text{rev}}$ (irreversible/real); $\text{COP} = \text{COP}_{\text{rev}}$ (reversible); $\text{COP} > \text{COP}_{\text{rev}}$ (**impossible**).
>
> *(Çengel Ch. 6, pp. 304–305)*

As the cold-space temperature $T_L$ drops toward absolute zero, $\text{COP}_{R,\text{rev}} \to 0$ and the work required per unit of cooling approaches infinity—which explains why cryogenic refrigeration is vastly more energy-intensive than air conditioning *(Çengel Ch. 6, p. 305)*.

> [!example] Worked Example 8. A Carnot refrigeration cycle operating in the saturation dome (Çengel Example 6–6)
> A Carnot refrigeration cycle is executed in a closed system in the saturated liquid–vapor mixture region using $0.8\ \text{kg}$ of refrigerant-134a as the working fluid. The maximum and minimum temperatures in the cycle are $20{}^\circ\text{C}$ and $-8{}^\circ\text{C}$, respectively. The refrigerant is saturated liquid at the end of the heat rejection process, and the net work input to the cycle is $15\ \text{kJ}$. Determine (a) the fraction of the mass of the refrigerant that vaporizes during the heat addition process and (b) the pressure at the end of the heat rejection process. *(Çengel Ch. 6, pp. 305–306)*
>
> **Basis.** Reversible Carnot refrigeration cycle; $m_{\text{total}} = 0.8\ \text{kg}$ R-134a; $W_{\text{net,in}} = 15\ \text{kJ}$; Çengel Table A-11 at $-8{}^\circ\text{C}$ ($h_{fg} = 204.59\ \text{kJ/kg}$) and $20{}^\circ\text{C}$ ($P_{\text{sat}} = 572.1\ \text{kPa}$); $+273$ Kelvin offset.
>
> **Step 1. Compute $\text{COP}_R$ using absolute temperatures.**
> $$T_H = 20 + 273 = 293\ \text{K}, \qquad T_L = -8 + 273 = 265\ \text{K}$$
> $$\text{COP}_{R,\text{rev}} = \frac{1}{T_H/T_L - 1} = \frac{1}{(293\ \text{K})/(265\ \text{K}) - 1} = 9.464$$
>
> **Step 2. Compute heat absorbed $Q_L$ from $\text{COP}_R$ and net work input.**
> $$Q_L = \text{COP}_{R,\text{rev}}\, W_{\text{net,in}}$$
> $$Q_L = (9.464)(15\ \text{kJ}) = 141.96\ \text{kJ} \approx 142\ \text{kJ}$$
>
> **Step 3. (a) Find vaporized mass from $h_{fg}$ at $-8{}^\circ\text{C}$ and divide by total mass.**
> $$m_{\text{evap}} = \frac{Q_L}{h_{fg@-8{}^\circ\text{C}}} = \frac{142\ \text{kJ}}{204.59\ \text{kJ/kg}} = 0.694\ \text{kg}$$
> $$\text{Mass fraction} = \frac{m_{\text{evap}}}{m_{\text{total}}} = \frac{0.694\ \text{kg}}{0.8\ \text{kg}} = 0.8676 \approx 86.8\%$$
>
> **Step 4. (b) Read saturation pressure at the heat-rejection temperature ($20{}^\circ\text{C}$).**
> $$P_4 = P_{\text{sat}@20{}^\circ\text{C}} = 572.1\ \text{kPa}$$
>
> > [!success] Answer
> > (a) Mass fraction vaporized $= 86.8\%$; (b) $P_4 = 572.1\ \text{kPa}$.

> [!example] Worked Example 9. Heating a house by a Carnot heat pump (Çengel Example 6–7)
> A heat pump maintains a house at $21{}^\circ\text{C}$ during winter. The house loses heat at a rate of $135{,}000\ \text{kJ/h}$ when the outside temperature drops to $-5{}^\circ\text{C}$. Determine the minimum power required to drive this heat pump. *(Çengel Ch. 6, pp. 306–307)*
>
> **Basis.** Steady state; $\dot{Q}_H = 135{,}000\ \text{kJ/h} = 37.50\ \text{kW}$; minimum power corresponds to a reversible (Carnot) heat pump between $T_H = 21 + 273 = 294\ \text{K}$ and $T_L = -5 + 273 = 268\ \text{K}$.
>
> **Step 1. Compute $\text{COP}_{\text{HP,rev}}$.**
> $$\text{COP}_{\text{HP,rev}} = \frac{1}{1 - T_L/T_H}$$
> $$\text{COP}_{\text{HP,rev}} = \frac{1}{1 - (268\ \text{K})/(294\ \text{K})} = 11.31$$
>
> **Step 2. Compute minimum required power input.**
> $$\dot{W}_{\text{net,in,min}} = \frac{\dot{Q}_H}{\text{COP}_{\text{HP,rev}}}$$
> $$\dot{W}_{\text{net,in,min}} = \frac{37.50\ \text{kW}}{11.31} = 3.316\ \text{kW}$$
>
> > [!success] Answer
> > $\dot{W}_{\text{net,in,min}} = 3.32\ \text{kW}$ (compared to $37.5\ \text{kW}$, or $11.3$ times as much, for electric resistance heating).

Household refrigerators operate on the vapor-compression cycle at far higher actual efficiency than absorption or thermoelectric units under typical freezer ($-18{}^\circ\text{C}$) and ambient ($32{}^\circ\text{C}$) conditions:

| Refrigeration system ($T_L = -18{}^\circ\text{C}$, $T_H = 32{}^\circ\text{C}$) | Typical actual $\text{COP}_R$ | Source |
|---|---|---|
| Vapor-compression | $1.3$ | Çengel Ch. 6, Table 6–1 (p. 307) |
| Absorption refrigeration | $0.4$ | Çengel Ch. 6, Table 6–1 (p. 307) |
| Thermoelectric refrigeration | $0.1$ | Çengel Ch. 6, Table 6–1 (p. 307) |

Notice that even a Carnot refrigerator between $-18{}^\circ\text{C}$ ($255.15\ \text{K}$) and $32{}^\circ\text{C}$ ($305.15\ \text{K}$) has $\text{COP}_{R,\text{rev}} = 255.15/(305.15 - 255.15) = 5.10$, so actual vapor-compression units achieve roughly $25\%$ of the Carnot limit. Of a refrigerator's predictable heat load, wall insulation accounts for $52\%$, door gaskets for $30\%$, and fan motors, defrost heaters, and external anti-sweat heaters for $6\%$ each *(Çengel Ch. 6, Fig. 6–54, p. 308)*.

> [!example] Worked Example 10. Malfunction of a refrigerator light switch (Çengel Example 6–8)
> A refrigerator's $40\text{-W}$ interior incandescent lightbulb remains on continuously because its door switch malfunctions. If the refrigerator has $\text{COP}_R = 1.3$ and electricity costs $\$0.12/\text{kWh}$, determine the increase in annual electricity consumption and annual cost if the switch is not fixed. Assume normal door openings average $20\text{ times/day}$ for $30\ \text{s}$ each. *(Çengel Ch. 6, pp. 310–311)*
>
> **Basis.** Bulb power $\dot{W}_{\text{light}} = 40\ \text{W}$ adds $\dot{Q}_{\text{refrig}} = 40\ \text{W}$ to the cold-compartment heat load; $\text{COP}_R = 1.3$; $365\ \text{days/yr}$.
>
> **Step 1. Compute extra compressor power needed to remove the $40\text{-W}$ bulb heat.**
> $$\dot{W}_{\text{refrig}} = \frac{\dot{Q}_{\text{refrig}}}{\text{COP}_R} = \frac{40\ \text{W}}{1.3} = 30.77\ \text{W}$$
> $$\dot{W}_{\text{total,add}} = \dot{W}_{\text{light}} + \dot{W}_{\text{refrig}} = 40\ \text{W} + 30.77\ \text{W} = 70.77\ \text{W} = 0.07077\ \text{kW}$$
>
> **Step 2. Compute extra operating hours per year.**
> $$\text{Annual hours} = (365\ \text{days/yr})(24\ \text{h/day}) = 8760\ \text{h/yr}$$
> $$\text{Normal door-open hours} = (20/\text{day})(30\ \text{s})\left(\frac{1\ \text{h}}{3600\ \text{s}}\right)(365\ \text{days/yr}) = 60.83\ \text{h/yr} \approx 61\ \text{h/yr}$$
> $$\text{Additional hours} = 8760 - 61 = 8699\ \text{h/yr}$$
>
> **Step 3. Compute additional annual energy and cost.**
> $$\Delta E = (0.0708\ \text{kW})(8699\ \text{h/yr}) = 615.9\ \text{kWh/yr} \approx 616\ \text{kWh/yr}$$
> $$\Delta\text{Cost} = (616\ \text{kWh/yr})(\$0.12/\text{kWh}) = \$73.92/\text{yr}$$
>
> > [!success] Answer
> > Increase in energy $= 616\ \text{kWh/yr}$; increase in annual cost $= \$73.9/\text{yr}$.[^lightbulb-hours]

---

## 7. Self-checks

> [!question]- 1. Why does an isothermal expansion of an ideal gas convert $100\%$ of heat into work ($Q = W_n$) without violating the Kelvin–Planck statement?
> > [!success]- Answer
> > Because the Kelvin–Planck statement applies exclusively to a **cyclic** device returning to its initial state. A single isothermal expansion leaves the gas at a larger volume and lower pressure; to return to state 1 in a cycle without doing the exact same work back, the device must reject heat to a lower-temperature sink.

> [!question]- 2. An inventor claims a cyclic power plant receives $500\ \text{kW}$ from a $1200\ \text{K}$ furnace, rejects $100\ \text{kW}$ to a $300\ \text{K}$ river, and outputs $400\ \text{kW}$ of shaft power. Does this satisfy the First Law? Does it satisfy the Second Law?
> > [!success]- Answer
> > First Law: $\dot{W}_{\text{net}} = 500 - 100 = 400\ \text{kW}$, so energy is conserved ($\text{OK}$). Second Law: actual $\eta_{\text{th}} = 400/500 = 80\%$, whereas Carnot limit is $\eta_{\text{th,rev}} = 1 - 300/1200 = 75\%$. Since $\eta_{\text{th}} > \eta_{\text{th,rev}}$, the claim is **impossible** (PMM2 violating the second law).

> [!question]- 3. A heat pump has $\text{COP}_{\text{HP}} = 3.5$ while heating a house in winter. If the same machine operates in cooling mode between the same two reservoirs in summer, what is its $\text{COP}_R$?
> > [!success]- Answer
> > By $\text{COP}_{\text{HP}} = \text{COP}_R + 1$, $\text{COP}_R = 3.5 - 1 = 2.5$. (Check: if $Q_H/W_{\text{in}} = 3.5$, then $Q_L = Q_H - W_{\text{in}} = 2.5 W_{\text{in}}$, so $Q_L/W_{\text{in}} = 2.5$.)

> [!question]- 4. Heat of $100\ \text{kJ}$ transfers from a $1000\ \text{K}$ reservoir to a $300\ \text{K}$ reservoir across a metal wall. Is energy conserved, and is the process reversible?
> > [!success]- Answer
> > Energy is conserved ($100\ \text{kJ}$ leaves $1000\ \text{K}$ and enters $300\ \text{K}$), so the First Law holds. However, heat transfer across a finite $\Delta T = 700\ \text{K}$ is **irreversible**: $\Delta S_{\text{total}} = -100/1000 + 100/300 = +0.233\ \text{kJ/K} > 0$, destroying $70\ \text{kJ}$ of work potential that a Carnot engine between $1000\ \text{K}$ and $300\ \text{K}$ could have produced.

> [!question]- 5. Why is a constant-temperature phase-change process inside a frictionless cylinder externally irreversible when heated by a reservoir $10{}^\circ\text{C}$ warmer?
> > [!success]- Answer
> > Inside the cylinder, the working fluid passes through equilibrium states isothermally (**internally reversible**), but outside the boundary heat crosses a finite $\Delta T = 10{}^\circ\text{C}$ between the reservoir and the cylinder wall (**externally irreversible**). Total reversibility requires $\Delta T \to dT \to 0$.

> [!question]- 6. A heat engine receives $500\ \text{kJ/s}$ from a $1200\ \text{K}$ source, rejects heat to a $300\ \text{K}$ sink, and produces $200\ \text{kW}$ of power. Find its thermal efficiency and its second-law efficiency ($\eta_{II} = \eta_{\text{th}}/\eta_{\text{th,rev}}$).
> > [!success]- Answer
> > $\eta_{\text{th}} = 200/500 = 0.40$ ($40\%$). Carnot limit $\eta_{\text{th,rev}} = 1 - 300/1200 = 0.75$ ($75\%$). Second-law efficiency $\eta_{II} = 0.40 / 0.75 = 0.533$ ($53.3\%$).

> [!question]- 7. A house at $22{}^\circ\text{C}$ is heated by an electric resistance heater ($\text{COP} = 1.0$) when the outdoor air is $5{}^\circ\text{C}$. What is its second-law efficiency relative to a Carnot heat pump?
> > [!success]- Answer
> > A Carnot heat pump between $295.15\ \text{K}$ and $278.15\ \text{K}$ has $\text{COP}_{\text{HP,rev}} = 1/(1 - 278.15/295.15) = 17.36$. Thus $\eta_{II} = \text{COP}_{\text{actual}}/\text{COP}_{\text{HP,rev}} = 1.0 / 17.36 = 0.0576$ ($5.8\%$). Electric resistance heating destroys over $94\%$ of the work potential of electricity.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Heat engine efficiency, work output, and fuel burn rate
- **Spot it:** Given any two of $(\dot{Q}_H, \dot{Q}_L, \dot{W}_{\text{net}}, \eta_{\text{th}})$, or asked for fuel mass flow rate $\dot{m}_{\text{fuel}}$ given power ($\text{kW}$ or $\text{hp}$), $\eta_{\text{th}}$, and heating value ($\text{kJ/kg}$ or $\text{Btu/lbm}$).
- **3-Minute Steps:**
  1. Write $\dot{W}_{\text{net}} = \dot{Q}_H - \dot{Q}_L$ and $\eta_{\text{th}} = \dot{W}_{\text{net}}/\dot{Q}_H = 1 - \dot{Q}_L/\dot{Q}_H$.
  2. For fuel rate, find $\dot{Q}_H = \dot{W}_{\text{net}} / \eta_{\text{th}}$ first (convert $\text{hp} \times 2545 = \text{Btu/h}$, or $\text{hp} \times 0.7457 = \text{kW}$).
  3. Divide $\dot{m}_{\text{fuel}} = \dot{Q}_H / \text{HV}$.
- **Traps & conventions:** Never divide $\dot{W}_{\text{net}}$ by $\text{HV}$ directly—always divide by $\eta_{\text{th}}$ first to get $\dot{Q}_H$; keep time bases consistent ($\text{/s}$ vs. $\text{/min}$ vs. $\text{/h}$).
- **Sanity check:** $\eta_{\text{th}} < 1$ always; $\dot{Q}_H > \dot{W}_{\text{net}}$ always.

### Pattern 2: Refrigerators, heat pumps, and $\text{COP}_{\text{HP}} = \text{COP}_R + 1$
- **Spot it:** Words like *refrigerator*, *freezer*, *air conditioner*, *heat pump*, *tons of refrigeration ($\text{TR}$)*, *$\text{EER}$*, or *$\text{COP}$*.
- **3-Minute Steps:**
  1. Match the **desired output** to the device: refrigerator uses $Q_L$ ($\text{COP}_R = Q_L / W_{\text{in}}$); heat pump uses $Q_H$ ($\text{COP}_{\text{HP}} = Q_H / W_{\text{in}}$).
  2. Apply energy conservation: $Q_H = Q_L + W_{\text{in}}$.
  3. Convert cooling loads if given in $\text{TR}$ ($1\ \text{TR} = 3.517\ \text{kW} = 211\ \text{kJ/min} = 12{,}000\ \text{Btu/h}$) or $\text{EER} = 3.412\,\text{COP}_R$.
- **Traps & conventions:** Using $Q_L$ instead of $Q_H$ in a heat pump problem (or forgetting $\text{COP}_{\text{HP}} = \text{COP}_R + 1$); mixing $\text{kJ/min}$ or $\text{kJ/h}$ with $\text{kW}$ ($\text{kJ/s}$).
- **Sanity check:** $Q_H > Q_L$ always; $\text{COP}_{\text{HP}} > 1$ always.

### Pattern 3: Carnot engine / refrigerator / heat pump limits & feasibility check
- **Spot it:** Words like *Carnot*, *reversible*, *maximum possible efficiency*, *minimum power required*, or *an inventor claims...* between two temperatures $T_H$ and $T_L$.
- **3-Minute Steps:**
  1. Convert both temperatures immediately to **Kelvin** ($t_{{}^\circ\text{C}} + 273.15$, or $+273$ when checking older board keys) or **Rankine** ($t_{{}^\circ\text{F}} + 460$).
  2. Compute the reversible limit: $\eta_{\text{rev}} = 1 - T_L/T_H$, $\text{COP}_{R,\text{rev}} = T_L/(T_H - T_L)$, or $\text{COP}_{\text{HP,rev}} = T_H/(T_H - T_L)$.
  3. For feasibility claims, compare actual vs. Carnot: actual $>$ Carnot $\implies$ **impossible**; actual $=$ Carnot $\implies$ **reversible**; actual $<$ Carnot $\implies$ **irreversible (possible)** with $\eta_{II} = \text{actual}/\text{Carnot}$.
- **Traps & conventions:** Plugging ${}^\circ\text{C}$ or ${}^\circ\text{F}$ straight into $1 - T_L/T_H$; using $Q_H/Q_L = T_H/T_L$ on an **irreversible** cycle (only valid for reversible cycles!).
- **Sanity check:** Raising $T_H$ or lowering $T_L$ increases $\eta_{\text{th,rev}}$; narrowing $(T_H - T_L)$ increases $\text{COP}_{\text{rev}}$.

### Pattern 4: Ideal-gas Carnot cycle volumes & Carnot engines in series
- **Spot it:** Given four volumes $(V_1, V_2, V_3, V_4)$ and $k$ for a Carnot gas cycle, OR *two Carnot engines in series* between $T_1$ and $T_3$ with equal efficiency or equal work.
- **3-Minute Steps:**
  1. **Volume cycle:** Identify the isothermal expansion ($1\to 2$) and isentropic expansion ($2\to 3$), verify $V_2/V_1 = V_3/V_4$, and compute $\eta_{\text{th}} = 1 - (V_2/V_3)^{k-1}$.
  2. **Series engines:** Equal efficiencies $\implies T_2 = \sqrt{T_1 T_3}$; equal work outputs $\implies T_2 = (T_1 + T_3)/2$; overall $\eta_{\text{total}} = 1 - T_3/T_1$.
- **Traps & conventions:** Confusing isothermal volume ratio ($V_2/V_1$) with isentropic expansion ratio ($V_3/V_2$) in $1 - (V_2/V_3)^{k-1}$; using ${}^\circ\text{C}$ in $\sqrt{T_1 T_3}$.
- **Sanity check:** $T_3 < T_2 < T_1$ always, with $T_{\text{geom}} < T_{\text{arith}}$; overall efficiency of series Carnot engines equals one Carnot engine spanning $T_1$ to $T_3$.

### Pattern 5: Second-law statements & PMM1 vs. PMM2 identification (MCQ)
- **Spot it:** Conceptual MCQ asking which law is violated or naming PMM1 / PMM2 / Kelvin–Planck / Clausius.
- **3-Minute Steps:**
  1. Check energy balance first ($E_{\text{out}} > E_{\text{in}}$ or creating energy) $\implies$ **PMM1** (First Law violated).
  2. If energy balances ($W_{\text{out}} = Q_{\text{in}}$ or $Q_H = Q_L$ with $W_{\text{in}} = 0$), check single-reservoir $100\%$ engine (**Kelvin–Planck / PMM2**) or spontaneous cold-to-hot transfer (**Clausius / PMM2**).
- **Traps & conventions:** Confusing a non-cyclic isothermal expansion ($Q = W_n$, valid) with a cyclic heat engine ($\eta_{\text{th}} = 100\%$, impossible).
- **Sanity check:** Every PMM2 satisfies the First Law and violates the Second Law.

---

## Appendix A. Formula sheet

| Group | Relation | Symbols & Units (SI / English) |
|---|---|---|
| **Cyclic First Law** | $W_{\text{net,out}} = W_{\text{out}} - W_{\text{in}} = Q_H - Q_L$ (HE); $\quad W_{\text{net,in}} = Q_H - Q_L$ (R/HP) | $Q_H, Q_L, W$ positive magnitudes ($\text{kJ}$ or $\text{kW}$; $\text{Btu}$ or $\text{Btu/h}$) |
| **Heat engine thermal efficiency** | $\eta_{\text{th}} = \dfrac{W_{\text{net,out}}}{Q_H} = 1 - \dfrac{Q_L}{Q_H}$ | Dimensionless ($0 \le \eta_{\text{th}} < 1$) |
| **Fuel consumption rate** | $\dot{Q}_H = \dfrac{\dot{W}_{\text{net,out}}}{\eta_{\text{th}}}$, $\quad \dot{m}_{\text{fuel}} = \dfrac{\dot{Q}_H}{\text{HV}}$ | $\dot{m}_{\text{fuel}}$ ($\text{kg/s}$, $\text{lbm/h}$); $\text{HV}$ ($\text{kJ/kg}$, $\text{Btu/lbm}$) |
| **Refrigerator & heat pump COP** | $\text{COP}_R = \dfrac{Q_L}{W_{\text{net,in}}} = \dfrac{1}{Q_H/Q_L - 1}$, $\quad \text{COP}_{\text{HP}} = \dfrac{Q_H}{W_{\text{net,in}}} = \dfrac{1}{1 - Q_L/Q_H}$ | Dimensionless; $\text{COP}_{\text{HP}} = \text{COP}_R + 1$ |
| **Cooling & power conversions** | $1\ \text{TR} = 3.517\ \text{kW} = 12{,}000\ \text{Btu/h}$; $\quad \text{EER} = 3.412\,\text{COP}_R$; $\quad 1\ \text{hp} = 2545\ \text{Btu/h}$ | Standard board unit conversions |
| **Kelvin thermodynamic scale** | $\left(\dfrac{Q_H}{Q_L}\right)_{\text{rev}} = \dfrac{T_H}{T_L}$, $\quad T(\text{K}) = T({}^\circ\text{C}) + 273.15$ | Valid **only** for reversible cycles; $T$ absolute ($\text{K}$, ${}^\circ\text{R}$) |
| **Carnot heat engine** | $\eta_{\text{th,rev}} = 1 - \dfrac{T_L}{T_H} = \dfrac{T_H - T_L}{T_H}$ | $T_H, T_L$ in $\text{K}$ or ${}^\circ\text{R}$ |
| **Carnot R & HP** | $\text{COP}_{R,\text{rev}} = \dfrac{T_L}{T_H - T_L}$, $\quad \text{COP}_{\text{HP,rev}} = \dfrac{T_H}{T_H - T_L} = \text{COP}_{R,\text{rev}} + 1$ | Maximum theoretical COP between $T_L$ and $T_H$ |
| **Ideal-gas Carnot volume cycle** | $\dfrac{V_2}{V_1} = \dfrac{V_3}{V_4}$, $\quad \eta_{\text{th,rev}} = 1 - \left(\dfrac{V_2}{V_3}\right)^{k-1} = 1 - \left(\dfrac{V_1}{V_4}\right)^{k-1}$ | $1\to 2$ isothermal at $T_H$; $2\to 3$ isentropic; $k = c_p/c_v$ |
| **Two Carnot engines in series** | Equal $\eta$: $T_2 = \sqrt{T_1 T_3}$; $\quad$ Equal $W$: $T_2 = \dfrac{T_1 + T_3}{2}$; $\quad \eta_{\text{tot}} = 1 - \dfrac{T_3}{T_1}$ | $T_1 > T_2 > T_3$ in $\text{K}$ or ${}^\circ\text{R}$ |
| **Second-law efficiency** | $\eta_{II} = \dfrac{\eta_{\text{th}}}{\eta_{\text{th,rev}}}$ (HE), $\quad \eta_{II} = \dfrac{\text{COP}}{\text{COP}_{\text{rev}}}$ (R/HP) | Ratio of actual performance to reversible limit |
| **Isolated-system entropy** | $\Delta S_{\text{isolated}} \ge 0$ | $= 0$ reversible; $> 0$ irreversible ($\text{kJ/K}$) |

---

## Appendix B. Board traps

1. **Plugging ${}^\circ\text{C}$ or ${}^\circ\text{F}$ into Carnot formulas:** $\eta_{\text{th,rev}} = 1 - T_L/T_H$ and $\text{COP}_{R,\text{rev}} = T_L/(T_H - T_L)$ fail completely on relative scales; always add $273.15$ (or $273$) for $\text{K}$ and $460$ (or $459.67$) for ${}^\circ\text{R}$.
2. **Applying $Q_H/Q_L = T_H/T_L$ to an irreversible engine or refrigerator:** That equality holds **only** for reversible (Carnot) cycles; for actual cycles, use $Q_H = Q_L + W_{\text{net}}$ and the actual $\eta_{\text{th}}$ or $\text{COP}$.
3. **Mixing up $\text{COP}_R$ and $\text{COP}_{\text{HP}}$:** A refrigerator values $Q_L$, a heat pump values $Q_H$, and $\text{COP}_{\text{HP}} = \text{COP}_R + 1$ for identical cycle reservoirs.
4. **Thinking a $100\%$-efficient non-cyclic process violates Kelvin–Planck:** An isothermal expansion of an ideal gas converts $100\%$ of heat to work ($Q = W_n$) because it is **not a cycle**; Kelvin–Planck forbids $100\%$ efficiency only for a **cyclic** device.
5. **Confusing PMM1 with PMM2:** PMM1 creates energy (violates 1st Law); PMM2 conserves energy while operating on a single reservoir or moving heat cold-to-hot with zero work (violates 2nd Law).
6. **Assuming Carnot is "the most efficient cycle" unconditionally:** It is most efficient **between two fixed temperature limits** $T_H$ and $T_L$; a real cycle operating at higher $T_H$ can easily beat a Carnot cycle operating between narrow temperature limits.
7. **Using $\dot{W}_{\text{net}}$ instead of $\dot{Q}_H$ to compute fuel consumption:** Fuel burn rate uses heat input $\dot{Q}_H = \dot{W}_{\text{net}}/\eta_{\text{th}}$ rather than net shaft power $\dot{W}_{\text{net}}$.
8. **Mixing up geometric vs. arithmetic mean in series Carnot engines:** Equal thermal efficiencies require $T_2 = \sqrt{T_1 T_3}$; equal work outputs require $T_2 = (T_1 + T_3)/2$.
9. **Using the isothermal volume ratio $V_2/V_1$ inside $1 - (1/r)^{k-1}$:** The exponent $k - 1$ belongs to the **isentropic** expansion ratio $V_3/V_2$ (or compression ratio $V_4/V_1$), not $V_2/V_1$.
10. **Calling an internally reversible process "totally reversible":** A constant-temperature phase change inside a cylinder is internally reversible, but external heat transfer across a finite $\Delta T$ still makes it externally irreversible.
11. **Forgetting that $\Delta S_{\text{isolated}} \ge 0$ includes equality:** The lecture statement "entropy always increases" describes all real irreversible processes, whereas the full second-law bound permits $\Delta S_{\text{isolated}} = 0$ in the reversible limit.
12. **Forgetting unit-time conversions in refrigeration problems:** Heat loads are often given in $\text{kJ/min}$ or $\text{kJ/h}$ while compressor power is in $\text{kW}$ ($\text{kJ/s}$); convert both to $\text{kW}$ or $\text{kJ/min}$ before dividing.

---

## Appendix C. Source index

### Çengel & Boles (2015), *Thermodynamics: An Engineering Approach*, 8th ed.

| Chapter & Section | Book pp. (PDF pp.) | Topic | Mapped to pack section |
|---|---|---|---|
| Ch. 6 §6-1 | 276–277 (303–304) | Process directionality, quality vs. quantity of energy | Section 1.1 |
| Ch. 6 §6-2 | 277–278 (304–305) | Thermal energy reservoirs, sources, sinks, thermal pollution | Section 1.2 |
| Ch. 6 §6-3 | 278–283 (305–310) | Heat engines, $\eta_{\text{th}}$, Kelvin–Planck statement, Ex. 6-1, Ex. 6-2 | Section 2 (Worked Examples 1, 2) |
| Ch. 6 §6-4 | 283–290 (310–317) | Refrigerators, heat pumps, $\text{COP}$, Clausius statement, equivalence, Ex. 6-3, Ex. 6-4 | Section 3 (Worked Examples 3, 4) |
| Ch. 6 §6-5 | 290–292 (317–319) | Perpetual-motion machines (PMM1 and PMM2) | Section 4.1 |
| Ch. 6 §6-6 | 292–295 (319–322) | Reversible vs. irreversible processes, irreversibilities, internal/external reversibility | Sections 4.2–4.3 |
| Ch. 6 §6-7 | 295–297 (322–324) | Carnot cycle (4 processes), reversed Carnot cycle | Section 5.1 |
| Ch. 6 §6-8 | 297–298 (324–325) | Carnot principles and proofs | Section 5.3 |
| Ch. 6 §6-9 | 299–301 (326–328) | Thermodynamic (Kelvin) temperature scale | Section 5.3 |
| Ch. 6 §6-10 | 301–304 (328–331) | Carnot heat engine, quality of energy, Ex. 6-5 | Sections 6.1–6.2 (Worked Example 5) |
| Ch. 6 §6-11 & Special Topic | 304–311 (331–338) | Carnot R & HP, household refrigerator loads, Ex. 6-6, Ex. 6-7, Ex. 6-8 | Section 6.4 (Worked Examples 8–10) |

### Capote & Mandawe and Agulan Lecture (carried over from prior note)

| Source | Page / Slide | Topic | Mapped to pack section |
|---|---|---|---|
| Capote & Mandawe | p. 5 | Clausius, Kelvin–Planck, isothermal non-cyclic work qualifier, PMM1/PMM2 | Sections 2.2, 2.3, 3.3, 4.1 |
| Capote & Mandawe | pp. 26–27 | Carnot heat-coil schematic (`ppe-ch01a-thermo-fig-20.png`), Carnot's theorem, $T_1$ vs. $T_2$ sensitivity | Sections 5.2, 5.3, 6.1 |
| Agulan L1.0 | slide 27 | Standard Kelvin–Planck and Clausius wording; increase-of-entropy principle ($\Delta S_{\text{isolated}} \ge 0$) | Sections 1.1, 2.3, 3.3 |

[^clausius]: The lecture labels the Clausius statement "(for heat pump)", and the prior course note followed Capote & Mandawe in the same way. The statement applies equally to refrigerators: a refrigerator and a heat pump execute the same reversed cycle for different objectives, both transfer heat from a colder body to a warmer one, and both require external work input. *(Agulan L1.0, slide 27)*

[^isolated]: The lecture states that "the entropy of any isolated system always increases." That holds for every real process, because every real process is irreversible, but the general law also covers the limiting reversible case in which isolated-system entropy stays constant. The exact statement is that it **never decreases**, $\Delta S_{\text{isolated}} \ge 0$. *(Agulan L1.0, slide 27)*

[^hp-conversion]: Çengel Example 6-2 uses $1\ \text{hp} = 2545\ \text{Btu/h}$ (giving $\dot{Q}_H = 689{,}271\ \text{Btu/h}$ and $\dot{m}_{\text{fuel}} = 36.28\ \text{lbm/h}$, rounded to $36.3\ \text{lbm/h}$). Using the exact mechanical horsepower conversion $2544.43\ \text{Btu/h}$ gives $36.27\ \text{lbm/h}$, which rounds to the same three significant figures.

[^carnot-kelvin-offset]: Çengel Chapter 6 Examples 6-5 through 6-7 add $273$ rather than $273.15$ when converting ${}^\circ\text{C}$ to $\text{K}$. Using $273.15$ changes $\eta_{\text{th,rev}}$ in Example 5 from $67.24\%$ to $67.23\%$ and $\text{COP}_R$ in Example 8 from $9.464$ to $9.470$—differences under $0.1\%$. On board exams, check whether $+273$ or $+273.15$ matches the printed choices.

[^lightbulb-hours]: In Çengel Example 6-8, using exact unrounded values ($\dot{W}_{\text{total,add}} = 70.77\ \text{W}$ and $8760 - 60.83 = 8699.17\ \text{h/yr}$) yields $615.6\ \text{kWh/yr}$ and $\$73.88/\text{yr}$, which rounds to the same $616\ \text{kWh/yr}$ and $\$73.9/\text{yr}$ printed in the textbook.
