---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Second law, entropy & availability"
subtopic:
  - "Entropy & availability"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Clausius inequality and definition of entropy
  - Increase of entropy principle and entropy generation
  - Entropy change of pure substances, liquids, and solids
  - Isentropic processes and property diagrams (T-s and h-s Mollier)
  - Microscopic interpretation of entropy and the Third Law
  - First and second T ds (Gibbs) relations
  - Ideal-gas entropy change (constant vs. variable specific heats, s°, Pr, vr)
  - Reversible steady-flow work and multistage compression with intercooling
  - Isentropic efficiencies of turbines, compressors, pumps, and nozzles
  - Entropy balance for closed systems and control volumes
  - Dead state, nonflow exergy, and flow (stream) exergy
  - Reversible work, irreversibility (Gouy-Stodola), and Second-Law efficiency
sources:
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 7 (§7-1 to §7-13, pp. 329–420; PDF pp. 356–447)"
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 8 (§8-1 to §8-7, pp. 421–443; PDF pp. 448–470)"
  - "Capote and Mandawe, Power Plant Engineering Reviewer, Ch. 1A (pp. 3–5, 8, 23–26, carried over from prior course note)"
  - "Agulan, ME 414 Lesson 1.0 Introduction to Power Plant, slide 27"
tags:
  - Second-law-entropy-and-availability
  - Entropy-and-availability
needs:
  - "[[The Second Law of Thermodynamics]]"
  - "[[Foundations of Integration]]"
---

# Entropy

> [!abstract] Overview
> - **Section 1 (Clausius inequality and Increase of Entropy Principle):** cyclic integral $\oint \delta Q/T \le 0$, definition of entropy $dS = (\delta Q/T)_{\text{int rev}}$, isothermal heat transfer $\Delta S = Q/T_0$, entropy generation $S_{\text{gen}} \ge 0$, and Worked Examples 1–2.
> - **Section 2 (Pure substances, isentropic processes, and property diagrams):** steam and refrigerant entropy lookups, quality from $s$, compressed-liquid approximation, $T$–$s$ and $h$–$s$ (Mollier) diagrams, Carnot cycle area representation, and Worked Examples 3–6.
> - **Section 3 (Microscopic entropy, Third Law, and $T\,ds$ relations):** Boltzmann relation $S = k \ln W$, Third Law of Thermodynamics (Nernst–Planck crystal statement vs. board-reviewer wording), and the first and second Gibbs $T\,ds$ relations.
> - **Section 4 (Liquids, solids, and ideal gases):** incompressible entropy change, two-term ideal-gas relations, exact Table A-17 $s^\circ$, $P_r$, and $v_r$ methods, consolidated non-flow process summary, and Worked Examples 7–10.
> - **Section 5 (Reversible steady-flow work and minimizing compressor work):** $w_{\text{rev}} = -\int v\,dP$, liquid vs. vapor compression, isothermal vs. polytropic vs. isentropic compression, two-stage intercooling ($P_x = \sqrt{P_1 P_2}$), and Worked Examples 11–12.
> - **Section 6 (Isentropic efficiencies of steady-flow devices):** turbine, compressor, pump, and nozzle isentropic efficiencies on $h$–$s$ and $T$–$s$ coordinates, and Worked Examples 13–15.
> - **Section 7 (Entropy balance for closed systems and control volumes):** entropy transfer by heat and mass, zero entropy transfer by work, extended-boundary $\Delta T$ analysis, throttling, quenching, heat exchangers, and Worked Examples 16–20.
> - **Section 8 (Exergy, irreversibility, and Second-Law efficiency):** dead state, nonflow exergy $\phi$ and flow exergy $\psi$, reversible work, Gouy–Stodola irreversibility $I = T_0 S_{\text{gen}}$, Second-Law efficiency $\eta_{II}$, and Worked Examples 21–26.
> - **Section 9, Solving Guide, and Appendices:** seven folded self-checks, a 3-minute board solving guide, formula sheet, fourteen board traps, and source mapping.

**Sources.** Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (McGraw-Hill, 2015), Chapter 7 (§7-1 to §7-13, pp. 329–420; PDF pp. 356–447) and Chapter 8 (§8-1 to §8-7, pp. 421–443; PDF pp. 448–470); Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer*, Chapter 1A (pp. 3–5, 8, 23–26); Engr. Anthony Vic C. Agulan, *ME 414 Lesson 1.0 Introduction to Power Plant* (slide 27).

**How to read this pack.** Sections 1 to 4 establish what entropy is and how to compute $\Delta S$ for pure substances, incompressible solids/liquids, and ideal gases. Sections 5 to 7 apply entropy to steady-flow work, device efficiencies, and full control-volume entropy balances. Section 8 connects entropy generation directly to lost work potential (exergy destruction) and Second-Law efficiency.

**Assumed background.** Properties and steam tables in [[Properties of Pure Compressible Substances]], ideal-gas constants and specific heats in [[Equations of State; Ideal and Real Gases]], closed-system process work in [[Energy, Work, Heat, and the First Law for Closed Systems]], steady-flow energy balances in [[First Law for Open Systems (Control Volumes)]], and heat engines, refrigerators, and Carnot efficiency in [[The Second Law of Thermodynamics]] (see [[Thermodynamics 1 Overview]]).

---

## 1. The Clausius inequality and the Increase of Entropy Principle

### 1.1 The Clausius inequality and the definition of entropy

The Second Law introduces directionality through inequalities: real heat engines produce less work than reversible engines between the same reservoirs, and real refrigerators require more work input. In 1865, R. J. E. Clausius stated a general inequality valid for every thermodynamic cycle, reversible or irreversible *(Çengel Ch. 7, pp. 330–331)*:

$$\oint \frac{\delta Q}{T} \le 0$$

where $\delta Q$ is the differential heat transfer crossing the system boundary and $T$ is the **absolute temperature** at the boundary location where $\delta Q$ is transferred.

> [!info] Clausius inequality
> The **Clausius inequality** states that the cyclic integral of $\delta Q/T$ around any complete cycle is always less than or equal to zero.
>
> Formula: $\oint \dfrac{\delta Q}{T} \le 0$ (equality holds for internally reversible cycles; strictly $< 0$ for irreversible cycles; $> 0$ is impossible)
>
> Units: $\text{kJ/K}$ ($\text{Btu}/{}^\circ\text{R}$)
>
> *(Çengel Ch. 7, pp. 330–332)*

For an **internally reversible cycle**, no irreversibilities occur inside the system boundary, so the cyclic integral vanishes *(Çengel Ch. 7, p. 332)*:

$$\left(\oint \frac{\delta Q}{T}\right)_{\text{int rev}} = 0$$

A quantity whose cyclic integral equals zero around every closed path depends solely on the thermodynamic state and not on the process path. Clausius named this thermodynamic property **entropy**, denoted $S$ (total) or $s = S/m$ (specific) *(Çengel Ch. 7, p. 332; Capote & Mandawe, p. 3)*:[^ds-typo]

$$dS = \left(\frac{\delta Q}{T}\right)_{\text{int rev}} \qquad \text{and} \qquad \Delta S = S_2 - S_1 = \int_1^2 \left(\frac{\delta Q}{T}\right)_{\text{int rev}}$$

> [!info] Entropy ($S$, $s$)
> **Entropy** is an extensive thermodynamic property whose change between two equilibrium states equals $\int_1^2 (\delta Q/T)_{\text{int rev}}$ along any internally reversible path connecting those states. Microscopically, it measures molecular randomness or disorder; thermodynamically, it tracks the degradation of energy quality during energy conversions.
>
> Formula: $dS = \left(\dfrac{\delta Q}{T}\right)_{\text{int rev}}$
>
> Units: $S$ in $\text{kJ/K}$ ($\text{Btu}/{}^\circ\text{R}$); $s = S/m$ in $\text{kJ}/(\text{kg}\cdot\text{K})$ ($\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$)
>
> *(Çengel Ch. 7, p. 332; Capote & Mandawe, pp. 3–4)*

![[1.8-01-clausius-and-increase-of-entropy.png|480]]
*Left: $\Delta S = S_2 - S_1$ depends only on the end states 1 and 2 and is identical for reversible and irreversible paths. Right: heat transfer across a finite temperature difference generates positive entropy $S_{\text{gen}}$ inside an isolated boundary (Çengel Figs. 7–3 and 7–9).*

> [!tip] Quick fact
> Because entropy is a state property, $\Delta S = S_2 - S_1$ between two specified states is the same whether the actual process is reversible or irreversible. Never evaluate $\int (\delta Q/T)$ along an irreversible path to get $\Delta S$; instead, use tabulated properties or integrate along any convenient internally reversible path connecting states 1 and 2. *(Çengel Ch. 7, p. 332)*

### 1.2 Internally reversible isothermal heat transfer

When a system undergoes an internally reversible process at constant absolute temperature $T_0$, $T_0$ factors out of the integral *(Çengel Ch. 7, p. 333)*:

$$\Delta S = \frac{Q}{T_0}$$

This relation applies directly to phase-change processes at constant pressure (where saturation temperature stays fixed) and to thermal energy reservoirs that absorb or supply heat at constant temperature. Heat transfer **into** a system increases its entropy ($Q > 0 \implies \Delta S > 0$), while heat transfer **out of** a system decreases it ($Q < 0 \implies \Delta S < 0$); rejecting heat is the only mechanism that lowers a closed system's entropy *(Çengel Ch. 7, p. 333)*.

> [!example] Worked Example 1. Entropy change during isothermal vaporization (Çengel Example 7-1)
> A piston–cylinder device contains a liquid–vapor mixture of water at $300\ \text{K}$. During a constant-pressure process, $750\ \text{kJ}$ of heat transfers to the water and vaporizes part of the liquid. Determine the entropy change of the water during this process. *(Çengel Ch. 7, p. 333)*
>
> **Basis.** Closed system of water; constant-pressure two-phase heating keeps temperature constant at $T_{\text{sys}} = 300\ \text{K}$; internally reversible process.
>
> **Step 1. Apply the isothermal entropy-change relation.**
> $$\Delta S_{\text{sys}} = \frac{Q}{T_{\text{sys}}}$$
> $$\Delta S_{\text{sys}} = \frac{+750\ \text{kJ}}{300\ \text{K}} = 2.500\ \frac{\text{kJ}}{\text{K}}$$
>
> > [!success] Answer
> > $\Delta S_{\text{sys}} = 2.50\ \text{kJ/K}$ (positive because heat enters the water).

### 1.3 Entropy generation and the Increase of Entropy Principle

Consider a cycle formed by an arbitrary (possibly irreversible) process $1 \to 2$ followed by an internally reversible return $2 \to 1$. Applying the Clausius inequality gives *(Çengel Ch. 7, pp. 334–335)*:

$$\int_1^2 \frac{\delta Q}{T} + \int_2^1 \left(\frac{\delta Q}{T}\right)_{\text{int rev}} \le 0 \implies S_2 - S_1 \ge \int_1^2 \frac{\delta Q}{T}$$

Turning the inequality into an equality introduces **entropy generation** $S_{\text{gen}}$:

$$\Delta S_{\text{sys}} = S_2 - S_1 = \int_1^2 \frac{\delta Q}{T} + S_{\text{gen}}$$

where $S_{\text{gen}} \ge 0$ accounts for internal irreversibilities (friction, unrestrained expansion, mixing, finite-$\Delta T$ heat transfer).

> [!info] Entropy generation ($S_{\text{gen}}$) and Increase of Entropy Principle
> **Entropy generation** $S_{\text{gen}}$ is the entropy created within a boundary by irreversibilities during a process. For an **isolated system** ($\delta Q = 0$), $\Delta S_{\text{isolated}} = S_{\text{gen}} \ge 0$. Grouping any system together with its surroundings forms an isolated universe, yielding the **Increase of Entropy Principle**:
>
> Formula: $S_{\text{gen}} = \Delta S_{\text{total}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$
>
> Criteria: $S_{\text{gen}} > 0$ (irreversible process); $S_{\text{gen}} = 0$ (reversible process); $S_{\text{gen}} < 0$ (impossible process).
>
> Units: $\text{kJ/K}$ ($\text{Btu}/{}^\circ\text{R}$)
>
> *(Çengel Ch. 7, pp. 335–336; Agulan L1.0, slide 27)*

Unlike energy, **entropy is conserved only in the ideal reversible limit** and is created in every real process [^isolated]. As an isolated system moves toward equilibrium, its entropy increases until it reaches a maximum at equilibrium *(Çengel Ch. 7, p. 336)*.

> [!tip] Quick fact
> A single system's entropy **can decrease** ($\Delta S_{\text{sys}} < 0$) when it rejects heat or is cooled. What cannot be negative is the **total** entropy change of system plus surroundings, $S_{\text{gen}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$. *(Çengel Ch. 7, pp. 335, 339)*

> [!example] Worked Example 2. Entropy generation during finite-$\Delta T$ heat transfer (Çengel Example 7-2)
> A heat source at $800\ \text{K}$ loses $2000\ \text{kJ}$ of heat to a sink at (a) $500\ \text{K}$ and (b) $750\ \text{K}$. Determine which heat transfer process is more irreversible. *(Çengel Ch. 7, pp. 336–337)*
>
> **Basis.** Both reservoirs remain at constant temperature; the source, sink, and intervening partition together form an isolated system ($\Delta S_{\text{partition}} = 0$ at steady state).
>
> **Step 1. Compute the entropy change of the heat source ($Q_{\text{source}} = -2000\ \text{kJ}$ at $800\ \text{K}$).**
> $$\Delta S_{\text{source}} = \frac{Q_{\text{source}}}{T_{\text{source}}} = \frac{-2000\ \text{kJ}}{800\ \text{K}} = -2.500\ \frac{\text{kJ}}{\text{K}}$$
>
> **Step 2. Case (a): sink at $T_{\text{sink}} = 500\ \text{K}$.**
> $$\Delta S_{\text{sink,A}} = \frac{+2000\ \text{kJ}}{500\ \text{K}} = +4.000\ \frac{\text{kJ}}{\text{K}}$$
> $$S_{\text{gen,A}} = \Delta S_{\text{source}} + \Delta S_{\text{sink,A}} = -2.500\ \frac{\text{kJ}}{\text{K}} + 4.000\ \frac{\text{kJ}}{\text{K}} = +1.500\ \frac{\text{kJ}}{\text{K}}$$
>
> **Step 3. Case (b): sink at $T_{\text{sink}} = 750\ \text{K}$.**
> $$\Delta S_{\text{sink,B}} = \frac{+2000\ \text{kJ}}{750\ \text{K}} = +2.667\ \frac{\text{kJ}}{\text{K}}$$
> $$S_{\text{gen,B}} = \Delta S_{\text{source}} + \Delta S_{\text{sink,B}} = -2.500\ \frac{\text{kJ}}{\text{K}} + 2.667\ \frac{\text{kJ}}{\text{K}} = +0.167\ \frac{\text{kJ}}{\text{K}}$$
>
> > [!success] Answer
> > Case (a) is more irreversible ($S_{\text{gen}} = 1.50\ \text{kJ/K}$ vs. $0.167\ \text{kJ/K}$; Çengel rounds $2.667$ to $2.7$ and obtains $0.2\ \text{kJ/K}$) because heat crosses a larger temperature difference ($300\ \text{K}$ vs. $50\ \text{K}$).

---

## 2. Pure substances and entropy property diagrams

### 2.1 Evaluating entropy of pure substances from property tables

For pure substances such as water and refrigerants, no simple closed-form equation expresses $s$ as a function of $T$ alone, so values are tabulated relative to an arbitrary reference state *(Çengel Ch. 7, pp. 337–338)*:
- Steam tables (A-4 to A-7) set $s_f = 0$ at the triple-point liquid state ($0.01{}^\circ\text{C}$, or $32.018{}^\circ\text{F}$ in Table A-4E).
- Refrigerant-134a tables (A-11 to A-13) set $s_f = 0$ for saturated liquid at $-40{}^\circ\text{C}$ ($-40{}^\circ\text{F}$).

Because entropy is used almost exclusively through **differences** $\Delta s = s_2 - s_1$, arbitrary reference states cancel out as long as both states use the same table family *(Çengel Ch. 7, p. 338)*.

> [!info] Pure-substance entropy lookup rules
> - **Saturated liquid–vapor mixture ($s_f < s < s_g$):** $s = s_f + x\,s_{fg}$, where $s_{fg} = s_g - s_f$ and $x = (s - s_f)/s_{fg}$.
> - **Superheated vapor ($s > s_g$ or $T > T_{\text{sat}}$):** read $s(P, T)$ directly from the superheated table and interpolate between pressure or temperature rows when needed.
> - **Compressed liquid ($s < s_f$ or $T < T_{\text{sat}}$):** when compressed-liquid tables (Table A-7) do not cover the pressure, approximate using saturated liquid at the **temperature** alone: $s \approx s_{f @ T}$.
>
> Total change for fixed mass $m$: $\Delta S = m(s_2 - s_1)$ ($\text{kJ/K}$ or $\text{Btu}/{}^\circ\text{R}$).
>
> *(Çengel Ch. 7, pp. 338–339)*

> [!tip] Quick fact
> Inside the vapor dome ($s_f < s < s_g$), $P$ and $T$ are dependent, so $s$ cannot be found from $P$ and $T$ alone—you need $x$, $v$, $u$, or $h$. Conversely, knowing $P$ (or $T$) and $s$ fixes quality immediately: $x = (s - s_f)/s_{fg}$. *(Çengel Ch. 7, p. 338)*

> [!example] Worked Example 3. Entropy change of R-134a in a rigid tank (Çengel Example 7-3)
> A rigid tank contains $5\ \text{kg}$ of refrigerant-134a initially at $20{}^\circ\text{C}$ and $140\ \text{kPa}$. The refrigerant is cooled while being stirred until its pressure drops to $100\ \text{kPa}$. Determine the entropy change of the refrigerant during this process. *(Çengel Ch. 7, p. 339)*
>
> **Basis.** Closed rigid tank ($v_2 = v_1$); Çengel Tables A-12 and A-13 (SI).
>
> **Step 1. Read State 1 from Table A-13 ($P_1 = 0.14\ \text{MPa}$, $T_1 = 20{}^\circ\text{C}$).**
> $$v_1 = 0.16544\ \frac{\text{m}^3}{\text{kg}}, \qquad s_1 = 1.0625\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. Identify phase at State 2 ($P_2 = 100\ \text{kPa}$, $v_2 = v_1 = 0.16544\ \text{m}^3/\text{kg}$) from Table A-12.**
> At $100\ \text{kPa}$: $v_f = 0.0007258\ \text{m}^3/\text{kg}$ and $v_g = 0.19255\ \text{m}^3/\text{kg}$. Since $v_f < v_2 < v_g$, State 2 is a saturated liquid–vapor mixture, with $s_f = 0.07182\ \text{kJ}/(\text{kg}\cdot\text{K})$ and $s_{fg} = 0.88008\ \text{kJ}/(\text{kg}\cdot\text{K})$.
>
> **Step 3. Compute quality $x_2$ and specific entropy $s_2$.**
> $$x_2 = \frac{v_2 - v_f}{v_g - v_f} = \frac{0.16544 - 0.0007258}{0.19255 - 0.0007258} = 0.8587 \approx 0.859$$
> $$s_2 = s_f + x_2 s_{fg} = 0.07182\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}} + (0.8587)\left(0.88008\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right) = 0.8275\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 4. Calculate total entropy change $\Delta S$.**
> $$\Delta S = m(s_2 - s_1) = (5\ \text{kg})\left(0.8275 - 1.0625\right)\frac{\text{kJ}}{\text{kg}\cdot\text{K}} = -1.175\ \frac{\text{kJ}}{\text{K}}$$
>
> > [!success] Answer
> > $\Delta S = -1.175\ \text{kJ/K}$ (using rounded $x_2 = 0.859$ gives $s_2 = 0.8278$ and $\Delta S = -1.173\ \text{kJ/K}$ as printed in Çengel).

> [!example] Worked Example 4. Entropy change during constant-pressure heating in English units (Çengel Example 7-4)
> A piston–cylinder device initially contains $3\ \text{lbm}$ of liquid water at $20\ \text{psia}$ and $70{}^\circ\text{F}$. The water is heated at constant pressure by adding $3450\ \text{Btu}$ of heat. Determine the entropy change of the water. *(Çengel Ch. 7, pp. 339–340)*
>
> **Basis.** Closed quasi-equilibrium constant-pressure process ($P_2 = P_1 = 20\ \text{psia}$, $\Delta KE = \Delta PE = 0$, $Q_{\text{in}} = \Delta H$); Çengel Tables A-4E and A-6E.
>
> **Step 1. Approximate compressed-liquid State 1 as saturated liquid at $T_1 = 70{}^\circ\text{F}$ (Table A-4E; $P_{\text{sat}} = 0.36334\ \text{psia} < 20\ \text{psia}$).**
> $$h_1 \approx h_{f @ 70{}^\circ\text{F}} = 38.08\ \frac{\text{Btu}}{\text{lbm}}, \qquad s_1 \approx s_{f @ 70{}^\circ\text{F}} = 0.07459\ \frac{\text{Btu}}{\text{lbm}\cdot{}^\circ\text{R}}$$
>
> **Step 2. Find final enthalpy $h_2$ from the constant-pressure energy balance.**
> $$Q_{\text{in}} = \Delta H = m(h_2 - h_1)$$
> $$3450\ \text{Btu} = (3\ \text{lbm})\left(h_2 - 38.08\ \frac{\text{Btu}}{\text{lbm}}\right) \implies h_2 = 38.08 + \frac{3450}{3} = 1188.08\ \frac{\text{Btu}}{\text{lbm}}$$
>
> **Step 3. Interpolate State 2 at $P_2 = 20\ \text{psia}$ and $h_2 = 1188.08\ \text{Btu/lbm}$ in Table A-6E.**
>
> | $T$ (${}^\circ\text{F}$) | $h$ ($\text{Btu/lbm}$) | $s$ ($\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$) |
> |---|---|---|
> | $280$ | $1181.9$ | $1.7679$ |
> | **Interpolated** | **$1188.08$** | **$1.77603$** |
> | $320$ | $1201.2$ | $1.7933$ |
>
> $$f = \frac{1188.08 - 1181.9}{1201.2 - 1181.9} = \frac{6.18}{19.3} = 0.3202$$
> $$s_2 = 1.7679 + (0.3202)(1.7933 - 1.7679) = 1.77603\ \frac{\text{Btu}}{\text{lbm}\cdot{}^\circ\text{R}}$$
>
> **Step 4. Compute $\Delta S$.**
> $$\Delta S = m(s_2 - s_1) = (3\ \text{lbm})(1.77603 - 0.07459)\ \frac{\text{Btu}}{\text{lbm}\cdot{}^\circ\text{R}} = 5.104\ \frac{\text{Btu}}{{}^\circ\text{R}}$$
>
> > [!success] Answer
> > $\Delta S = 5.104\ \text{Btu}/{}^\circ\text{R}$ ($\approx 5.105\ \text{Btu}/{}^\circ\text{R}$ in Çengel).

### 2.2 Isentropic processes

A process during which specific entropy stays constant ($s_2 = s_1$) is an **isentropic process**. From the entropy balance $\Delta S_{\text{sys}} = \int (\delta Q/T) + S_{\text{gen}}$, any process that is both **internally reversible** ($S_{\text{gen}} = 0$) and **adiabatic** ($\delta Q = 0$) is necessarily isentropic. Because turbines, compressors, pumps, and nozzles are nearly adiabatic and perform best when internal friction is minimized, the isentropic process serves as their ideal baseline model *(Çengel Ch. 7, pp. 340–341)*.

> [!info] Isentropic process
> An **isentropic process** is a constant-entropy process ($s_2 = s_1$, $\Delta s = 0$). In thermodynamics, the term customarily implies a process that is **internally reversible and adiabatic**.
>
> Formula: $s_2 = s_1$
>
> *(Çengel Ch. 7, pp. 340–341)*

> [!note] Reversible + adiabatic $\implies$ isentropic, but NOT always the reverse
> A reversible, adiabatic process is always isentropic. Conversely, a process can have $\Delta s = 0$ without being adiabatic or reversible if heat rejection decreases entropy by the exact amount internal irreversibility generates it *(Çengel Ch. 7, p. 341)*. On the board, however, "isentropic" always means reversible and adiabatic unless stated otherwise; conversely, "adiabatic" alone does **not** imply $s_2 = s_1$ (throttling is adiabatic yet irreversible, so $s_2 > s_1$).[^adiabatic-trap]

> [!example] Worked Example 5. Isentropic expansion of steam in a turbine (Çengel Example 7-5)
> Steam enters an adiabatic turbine at $5\ \text{MPa}$ and $450{}^\circ\text{C}$ and leaves at $1.4\ \text{MPa}$. Determine the work output of the turbine per unit mass of steam if the process is reversible. *(Çengel Ch. 7, pp. 341–342)*
>
> **Basis.** Steady-flow adiabatic reversible (isentropic) turbine; $\Delta ke \approx 0$, $\Delta pe \approx 0$; Çengel Table A-6.
>
> **Step 1. Read State 1 from Table A-6 ($P_1 = 5.0\ \text{MPa}$, $T_1 = 450{}^\circ\text{C}$).**
> $$h_1 = 3317.2\ \frac{\text{kJ}}{\text{kg}}, \qquad s_1 = 6.8210\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. Fix State 2 at $P_2 = 1.4\ \text{MPa}$ and $s_2 = s_1 = 6.8210\ \text{kJ}/(\text{kg}\cdot\text{K})$ (Table A-6).**
> At $1.40\ \text{MPa}$, $s_g = 6.4675 < 6.8210$, so exit steam is superheated. Interpolate between $250{}^\circ\text{C}$ and $300{}^\circ\text{C}$:
>
> | $T$ (${}^\circ\text{C}$) | $h$ ($\text{kJ/kg}$) | $s$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) |
> |---|---|---|
> | $250$ | $2927.9$ | $6.7488$ |
> | **Interpolated** | **$2967.41$** | **$6.8210$** |
> | $300$ | $3040.9$ | $6.9553$ |
>
> $$f = \frac{6.8210 - 6.7488}{6.9553 - 6.7488} = \frac{0.0722}{0.2065} = 0.3496$$
> $$h_2 = 2927.9 + (0.3496)(3040.9 - 2927.9) = 2967.41\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 3. Apply the steady-flow energy balance ($\dot{Q} = 0$).**
> $$w_{\text{out}} = h_1 - h_2 = 3317.2\ \frac{\text{kJ}}{\text{kg}} - 2967.41\ \frac{\text{kJ}}{\text{kg}} = 349.8\ \frac{\text{kJ}}{\text{kg}}$$
>
> > [!success] Answer
> > $w_{\text{out}} = 349.8\ \text{kJ/kg}$.

### 2.3 Property diagrams involving entropy ($T$–$s$ and $h$–$s$ Mollier)

Two entropy-based property diagrams anchor Second-Law analysis *(Çengel Ch. 7, pp. 342–344)*:
1. **Temperature–entropy ($T$–$s$) diagram:** Rearranging $ds = (\delta q/T)_{\text{int rev}}$ gives $\delta q_{\text{int rev}} = T\,ds$, so the **area under the process curve on a $T$–$s$ diagram equals the internally reversible heat transfer** $q_{\text{int rev}} = \int_1^2 T\,ds$ (analogous to $\int P\,dv$ work on a $P$–$v$ diagram). An isentropic process is a vertical line segment ($s = \text{const}$), and an isothermal process is a horizontal line segment ($T = \text{const}$). Note that the area under an *irreversible* path on $T$–$s$ does **not** equal actual heat transfer.
2. **Enthalpy–entropy ($h$–$s$, Mollier) diagram:** For adiabatic steady-flow devices ($\Delta ke \approx 0, \Delta pe \approx 0$), $w = \Delta h$ and $s_{\text{gen}} = \Delta s$. On an $h$–$s$ chart, **vertical distance $\Delta h$ measures work** and **horizontal shift $\Delta s$ measures irreversibility**.

![[1.8-02-ts-hs-mollier-diagrams.png|480]]
*Left: $T$–$s$ diagram for water showing the saturation dome, a constant-pressure line, and the rectangular Carnot cycle whose enclosed area equals $W_{\text{net}}$. Right: $h$–$s$ (Mollier) diagram for a steam turbine showing vertical enthalpy drop ($\Delta h_s = w_s$) and rightward entropy drift ($\Delta s = s_{\text{gen}}$) (Çengel Figs. 7–18 and 7–19).*

> [!example] Worked Example 6. The Carnot cycle on a $T$–$S$ diagram (Çengel Example 7-6)
> Sketch the Carnot heat-engine cycle on a $T$–$S$ diagram and identify the areas representing heat supplied $Q_H$, heat rejected $Q_L$, and net work output $W_{\text{net,out}}$. *(Çengel Ch. 7, p. 343)*
>
> **Basis.** A Carnot cycle consists of two reversible isothermal legs ($T_H = \text{const}$ from $1 \to 2$, $T_L = \text{const}$ from $3 \to 4$) and two isentropic legs ($s = \text{const}$ along $2 \to 3$ and $4 \to 1$) that trace a rectangle on $T$–$S$ coordinates.
>
> **Step 1. Identify heat added, heat rejected, and net work areas.**
> - Heat added along isothermal expansion $1 \to 2$: $Q_H = T_H(S_2 - S_1)$, equal to the full rectangle under $1$–$2$ down to $T = 0\ \text{K}$.
> - Heat rejected along isothermal compression $3 \to 4$: $Q_L = T_L(S_3 - S_4) = T_L(S_2 - S_1)$, equal to the lower rectangle under $4$–$3$ down to $T = 0\ \text{K}$.
> - Net work output: $W_{\text{net,out}} = Q_H - Q_L = (T_H - T_L)(S_2 - S_1)$, equal to the **enclosed rectangle $1$–$2$–$3$–$4$**.
>
> > [!success] Answer
> > $Q_H = T_H \Delta S$ (area under $1$–$2$), $Q_L = T_L \Delta S$ (area under $4$–$3$), and $W_{\text{net,out}} = (T_H - T_L)\Delta S$ (enclosed rectangle $1$–$2$–$3$–$4$); compare the alternative state-numbering convention in [[The Second Law of Thermodynamics]].

---

## 3. Microscopic entropy and the Third Law

### 3.1 Microscopic interpretation of entropy

At the molecular level, **entropy measures molecular disorder (randomness)** *(Çengel Ch. 7, pp. 344–345; Capote & Mandawe, p. 4)*. Molecules in a solid vibrate around fixed lattice sites (high order, low entropy); molecules in a liquid translate in clusters (moderate entropy); molecules in a gas move freely across the container volume with continuous collisions (high disorder, high entropy). Boltzmann expressed this statistically as *(Çengel Ch. 7, p. 344)*:

$$S = k \ln W$$

where $k = 1.3806 \times 10^{-23}\ \text{J/K}$ is the Boltzmann constant and $W$ is the number of microstates consistent with a given macroscopic state. For non-uniform microstate probabilities $p_i$, Gibbs generalized this to $S = -k \sum p_i \ln p_i$ *(Çengel Ch. 7, p. 344)*.

Organized energy forms—such as a rotating flywheel or gravitational potential energy—carry zero macroscopic disorder and can be converted completely to work in principle. Heat and friction convert organized motion into disordered molecular agitation, increasing entropy and permanently reducing the fraction of energy convertible to work *(Çengel Ch. 7, pp. 345–347)*.

![[1.8-03-microscopic-disorder-third-law.png|480]]
*Left: molecular disorder rises from a perfect crystal at $0\ \text{K}$ ($W=1, S=0$) through liquid clusters to gas molecules. Right: the first and second $T\,ds$ Gibbs relations link $du, dh, P, v$ directly to $ds$ across all processes (Çengel Figs. 7–20, 7–21, and 7–27).*

> [!tip] Quick fact
> Raising a weight with a frictionless shaft creates no molecular disorder ($S_{\text{gen}} = 0$), whereas stirring a gas with a paddle wheel turns shaft work directly into molecular agitation and generates entropy ($S_{\text{gen}} > 0$). That is why paddle-wheel work is irreversible even when the container is insulated. *(Çengel Ch. 7, pp. 345–346)*

### 3.2 Third Law of thermodynamics

As temperature drops toward absolute zero, thermal motion ceases and molecules settle into their lowest energy state. The **Third Law of Thermodynamics** establishes an absolute zero reference point for entropy *(Çengel Ch. 7, p. 345; Capote & Mandawe, p. 5; Agulan L1.0, slide 27)*:

> [!info] Third Law of Thermodynamics
> **Standard (Nernst–Planck) statement:** The entropy of a **pure crystalline substance** approaches zero as the absolute thermodynamic temperature approaches zero ($S = 0$ at $T = 0\ \text{K}$).
>
> Formula: $\lim_{T \to 0\ \text{K}} S_{\text{perfect crystal}} = 0$
>
> *(Çengel Ch. 7, p. 345)*

> [!note] Philippine board wording vs. exact crystal qualifier
> Capote & Mandawe (p. 5) write "The total entropy of **pure substances** approaches zero as the absolute thermodynamic temperature approaches zero," and Agulan (L1.0, slide 27) states the more general form: "the entropy of a system approaches a **constant value** as the temperature approaches absolute zero." Both reflect the Third Law: Planck's statement sets that constant to zero specifically for a **perfect crystal** ($W = 1 \implies k \ln 1 = 0$), whereas disordered solids, glasses, and molecules with frozen orientation degeneracy (such as $\text{CO}$) retain measurable residual entropy as $T \to 0\ \text{K}$. Board MCQs frequently test the crystal wording (e.g., "entropy of a crystal at $0{}^\circ\text{F}$ is zero" is **false** because zero entropy occurs at $0\ \text{K}$ or $0{}^\circ\text{R}$, not $0{}^\circ\text{F}$). *(Capote & Mandawe, p. 5; Agulan L1.0, slide 27)*

### 3.3 The $T\,ds$ Gibbs relations

For a closed stationary simple compressible system undergoing an internally reversible process, the differential First Law $\delta Q_{\text{int rev}} - \delta W_{\text{int rev,out}} = dU$ with $\delta Q_{\text{int rev}} = T\,dS$ and $\delta W_{\text{int rev,out}} = P\,dV$ gives *(Çengel Ch. 7, pp. 347–348)*:

$$T\,ds = du + P\,dv \qquad \implies \qquad ds = \frac{du}{T} + \frac{P\,dv}{T} \quad \text{(First } T\,ds \text{ relation)}$$

Differentiating the definition of enthalpy ($h = u + Pv \implies dh = du + P\,dv + v\,dP$) and substituting $du + P\,dv = T\,ds$ yields the second form *(Çengel Ch. 7, p. 348)*:

$$T\,ds = dh - v\,dP \qquad \implies \qquad ds = \frac{dh}{T} - \frac{v\,dP}{T} \quad \text{(Second } T\,ds \text{ relation)}$$

> [!info] First and Second $T\,ds$ (Gibbs) relations
> Differential property identities connecting $s$ to $u, h, P, v$, and $T$:
>
> 1. $T\,ds = du + P\,dv$
> 2. $T\,ds = dh - v\,dP$
>
> Although derived using an internally reversible path, both equations contain **only thermodynamic properties** ($T, s, u, h, P, v$). Therefore, they are valid for **all processes** (reversible and irreversible) and **all systems** (closed and open) as long as the substance is simple compressible.
>
> Units: $\text{kJ/kg}$ ($\text{Btu/lbm}$) for $T\,ds$; $\text{kJ}/(\text{kg}\cdot\text{K})$ for $ds$.
>
> *(Çengel Ch. 7, pp. 347–348)*

---

## 4. Entropy change of incompressible substances and ideal gases

### 4.1 Incompressible liquids and solids

Liquids and solids have nearly constant specific volume ($dv \approx 0$) and equal constant-pressure and constant-volume specific heats ($c_p = c_v = c$), so $du = c\,dT$. Substituting into the first $T\,ds$ relation gives *(Çengel Ch. 7, p. 349)*:

$$ds = \frac{du}{T} = \frac{c\,dT}{T} \implies s_2 - s_1 = \int_1^2 \frac{c(T)}{T}\,dT \approx c_{\text{avg}} \ln\frac{T_2}{T_1}$$

where $T_1$ and $T_2$ must be **absolute temperatures** ($\text{K}$ or ${}^\circ\text{R}$). Setting $s_2 - s_1 = 0$ shows that for a truly incompressible substance, an **isentropic process is also isothermal** ($T_2 = T_1$) *(Çengel Ch. 7, p. 349)*.

> [!info] Incompressible substance entropy change
> For solids and liquids modeled with constant specific heat $c_{\text{avg}}$:
>
> Formula: $\Delta s = c_{\text{avg}} \ln\dfrac{T_2}{T_1}$ (total: $\Delta S = m c_{\text{avg}} \ln\dfrac{T_2}{T_1}$)
>
> Isentropic limit ($\Delta s = 0$): $T_2 = T_1$
>
> Units: $\text{kJ}/(\text{kg}\cdot\text{K})$ ($\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$); $T$ in $\text{K}$ or ${}^\circ\text{R}$.
>
> *(Çengel Ch. 7, p. 349)*

> [!example] Worked Example 7. Error of the incompressible-liquid model near saturation (Çengel Example 7-7)
> Liquid methane is pumped from $110\ \text{K}$ and $1\ \text{MPa}$ to $120\ \text{K}$ and $5\ \text{MPa}$. Using Çengel Table 7-1 data ($s_1 = 4.875\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_{p1} = 3.471\ \text{kJ}/(\text{kg}\cdot\text{K})$; $s_2 = 5.145\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_{p2} = 3.486\ \text{kJ}/(\text{kg}\cdot\text{K})$), determine $\Delta s$ (a) from tabulated values and (b) using the incompressible approximation, and find the percentage error. *(Çengel Ch. 7, pp. 349–350)*
>
> **Basis.** Unit mass of liquid methane; Table 7-1 properties.
>
> **Step 1. (a) Tabulated entropy change.**
> $$\Delta s_{\text{actual}} = s_2 - s_1 = 5.145 - 4.875 = 0.270\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. (b) Incompressible approximation with average specific heat.**
> $$c_{\text{avg}} = \frac{c_{p1} + c_{p2}}{2} = \frac{3.471 + 3.486}{2} = 3.4785\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$\Delta s_{\text{ideal}} = c_{\text{avg}} \ln\frac{T_2}{T_1} = \left(3.4785\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{120\ \text{K}}{110\ \text{K}}\right) = 0.3027\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 3. Compute the relative error.**
> $$\text{Error} = \frac{|\Delta s_{\text{actual}} - \Delta s_{\text{ideal}}|}{\Delta s_{\text{actual}}} \times 100\% = \frac{|0.270 - 0.3027|}{0.270} \times 100\% = 12.1\%$$
>
> > [!success] Answer
> > (a) $\Delta s_{\text{actual}} = 0.270\ \text{kJ}/(\text{kg}\cdot\text{K})$; (b) $\Delta s_{\text{ideal}} = 0.303\ \text{kJ}/(\text{kg}\cdot\text{K})$ ($12.1\%$ error; Çengel reports $12.2\%$ using rounded $0.303$, due to a $3\%$ density shift near the critical temperature $191\ \text{K}$).

### 4.2 Ideal gases with constant specific heats

Substituting $du = c_v(T)\,dT$ and $P/T = R/v$ into the first $T\,ds$ equation, and $dh = c_p(T)\,dT$ and $v/T = R/P$ into the second $T\,ds$ equation, gives the general differential and integrated forms for any ideal gas *(Çengel Ch. 7, pp. 352–353)*:

$$s_2 - s_1 = \int_1^2 c_v(T)\frac{dT}{T} + R\ln\frac{v_2}{v_1} = \int_1^2 c_p(T)\frac{dT}{T} - R\ln\frac{P_2}{P_1}$$

When specific heats are treated as constant (evaluated at $T_{\text{avg}} = (T_1 + T_2)/2$ or room temperature for modest $\Delta T$), the integrals yield the two workhorse ideal-gas equations *(Çengel Ch. 7, p. 353)*:

$$s_2 - s_1 = c_{v,\text{avg}} \ln\frac{T_2}{T_1} + R \ln\frac{v_2}{v_1} \qquad\text{and}\qquad s_2 - s_1 = c_{p,\text{avg}} \ln\frac{T_2}{T_1} - R \ln\frac{P_2}{P_1}$$

Multiplying by molar mass $M$ puts both on a molar basis ($\bar{s}_2 - \bar{s}_1$ in $\text{kJ}/(\text{kmol}\cdot\text{K})$ with $\bar{c}_v, \bar{c}_p, R_u$).

![[1.8-04-ideal-gas-entropy-isentropic.png|480]]
*Left: ideal-gas process curves on the $T$–$s$ plane from a common state (the constant-volume curve is steeper than the constant-pressure curve because $c_v < c_p$). Right: exact Table A-17 $s^\circ(T)$ diverges from room-temperature constant-$c_p$ curves at elevated temperatures.*

> [!tip] Quick fact
> On a $T$–$s$ diagram of an ideal gas, a constant-volume line has slope $(\partial T/\partial s)_v = T/c_v$, whereas a constant-pressure line has slope $(\partial T/\partial s)_P = T/c_p$. Because $c_p > c_v$, **isochoric lines are always steeper than isobaric lines** passing through the same state. *(Çengel Ch. 7, p. 353)*

Consolidating the five non-flow processes from [[Energy, Work, Heat, and the First Law for Closed Systems]] with the general ideal-gas and pure-substance formulas gives the complete board reference below:

| Process | Ideal gas ($\Delta S$) | Pure substance / vapor ($\Delta S$) |
|---|---|---|
| Isometric ($V = C$) | $m c_v \ln(T_2/T_1) = m c_v \ln(P_2/P_1)$ | $m(s_2 - s_1)$ from steam/R-134a tables |
| Isobaric ($P = C$) | $m c_p \ln(T_2/T_1) = m c_p \ln(V_2/V_1)$ | $m(s_2 - s_1)$ from tables |
| Isothermal ($T = C$) | $m R \ln(V_2/V_1) = -m R \ln(P_2/P_1)$ | $m(s_2 - s_1)$ (equals $Q/T$ if internally rev.) |
| Isentropic ($S = C$) | $0$ | $0$ ($s_2 = s_1$) |
| Polytropic ($PV^n = C$) | $m c_n \ln(T_2/T_1)$, with $c_n = c_v \dfrac{k - n}{1 - n}$ | $m(s_2 - s_1)$ from tables |
| Isenthalpic / throttling | $m R \ln(P_1/P_2) > 0$ ($T_2 = T_1$) | $m(s_2 - s_1) > 0$ ($h_2 = h_1$, always increases) |
| General (any path) | $m c_v \ln\dfrac{T_2}{T_1} + m R \ln\dfrac{V_2}{V_1} = m c_p \ln\dfrac{T_2}{T_1} - m R \ln\dfrac{P_2}{P_1}$ | $m(s_2 - s_1)$ from tables |

*(Çengel Ch. 7, p. 353; Capote & Mandawe, pp. 8, 10–16, 21–25)*[^one-term-entropy]

### 4.3 Ideal gases with variable specific heats ($s^\circ$ function)

Over large temperature swings, $c_p(T)$ varies appreciably. Tabulating the zero-pressure temperature integral from absolute zero defines $s^\circ(T)$ *(Çengel Ch. 7, p. 354)*:

$$s^\circ(T) = \int_0^T \frac{c_p(T)}{T}\,dT \implies s_2 - s_1 = s^\circ_2 - s^\circ_1 - R\ln\frac{P_2}{P_1}$$

For air, $s^\circ$ is listed against $T$ in Çengel Table A-17 ($\text{kJ}/(\text{kg}\cdot\text{K})$), and on a molar basis for other gases in Tables A-18 to A-25 ($\bar{s}^\circ_2 - \bar{s}^\circ_1 - R_u \ln(P_2/P_1)$). Unlike $u(T)$ and $h(T)$, **entropy always depends on both $T$ and $P$**, so $s^\circ$ alone is only the temperature-dependent part *(Çengel Ch. 7, p. 354)*.

> [!example] Worked Example 8. Entropy change of air via Table A-17 vs. average $c_p$ (Çengel Example 7-9)
> Air is compressed from $100\ \text{kPa}$ and $17{}^\circ\text{C}$ to $600\ \text{kPa}$ and $57{}^\circ\text{C}$. Determine $\Delta s$ using (a) Table A-17 and (b) average specific heat at $T_{\text{avg}}$. *(Çengel Ch. 7, pp. 354–355)*
>
> **Basis.** Ideal-gas air ($R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$); $T_1 = 17 + 273 = 290\ \text{K}$, $T_2 = 57 + 273 = 330\ \text{K}$, $T_{\text{avg}} = 310\ \text{K}$.
>
> **Step 1. (a) Exact Table A-17 lookup.**
> At $290\ \text{K}$: $s^\circ_1 = 1.66802\ \text{kJ}/(\text{kg}\cdot\text{K})$. At $330\ \text{K}$: $s^\circ_2 = 1.79783\ \text{kJ}/(\text{kg}\cdot\text{K})$.
> $$s_2 - s_1 = s^\circ_2 - s^\circ_1 - R\ln\frac{P_2}{P_1}$$
> $$s_2 - s_1 = (1.79783 - 1.66802)\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}} - \left(0.287\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{600\ \text{kPa}}{100\ \text{kPa}}\right) = -0.3844\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. (b) Constant specific heat at $T_{\text{avg}} = 310\ \text{K}$.**
> Interpolating Table A-2b between $300\ \text{K}$ ($1.005$) and $350\ \text{K}$ ($1.008$) gives $c_{p,\text{avg}} = 1.0056 \approx 1.006\ \text{kJ}/(\text{kg}\cdot\text{K})$:
> $$s_2 - s_1 = c_{p,\text{avg}}\ln\frac{T_2}{T_1} - R\ln\frac{P_2}{P_1}$$
> $$s_2 - s_1 = \left(1.0056\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{330\ \text{K}}{290\ \text{K}}\right) - \left(0.287\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{600\ \text{kPa}}{100\ \text{kPa}}\right) = -0.3843\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> > [!success] Answer
> > (a) $-0.3844\ \text{kJ}/(\text{kg}\cdot\text{K})$ (Table A-17); (b) $-0.3843\ \text{kJ}/(\text{kg}\cdot\text{K})$ ($-0.3842$ with $c_p = 1.006$).

### 4.4 Isentropic relations of ideal gases

Setting $s_2 - s_1 = 0$ under **constant specific heats** ($k = c_p/c_v$ constant) and substituting $c_v = R/(k - 1)$ and $c_p = kR/(k - 1)$ gives the three classic isentropic relations *(Çengel Ch. 7, pp. 355–356)*:

$$\left(\frac{T_2}{T_1}\right)_{s=\text{const}} = \left(\frac{v_1}{v_2}\right)^{k - 1} \qquad \left(\frac{T_2}{T_1}\right)_{s=\text{const}} = \left(\frac{P_2}{P_1}\right)^{(k - 1)/k} \qquad \left(\frac{P_2}{P_1}\right)_{s=\text{const}} = \left(\frac{v_1}{v_2}\right)^k$$

Equivalently: $Tv^{k - 1} = C$, $TP^{(1 - k)/k} = C$, and $Pv^k = C$.

Under **variable specific heats**, setting $s_2 - s_1 = 0$ yields $s^\circ_2 = s^\circ_1 + R\ln(P_2/P_1)$, which rearranges using the dimensionless **relative pressure** $P_r = \exp(s^\circ/R)$ and **relative specific volume** $v_r = T/P_r$ tabulated in Table A-17 *(Çengel Ch. 7, pp. 356–358)*:

$$\left(\frac{P_2}{P_1}\right)_{s=\text{const}} = \frac{P_{r2}}{P_{r1}} \qquad\text{and}\qquad \left(\frac{v_2}{v_1}\right)_{s=\text{const}} = \frac{v_{r2}}{v_{r1}}$$

> [!info] Relative pressure ($P_r$) and relative specific volume ($v_r$)
> **Relative pressure** $P_r(T) = \exp(s^\circ/R)$ and **relative specific volume** $v_r(T) = T/P_r$ are dimensionless functions of temperature alone tabulated for air in Table A-17. They allow exact variable-$c_p$ isentropic calculations without iteration.
>
> Warning: $P_r$ and $v_r$ are **not** reduced properties ($P/P_{\text{cr}}$) and apply **strictly to isentropic processes of ideal gases** (never to non-isentropic steps or steam).
>
> *(Çengel Ch. 7, pp. 357–358)*

> [!example] Worked Example 9. Isentropic compression of air in an engine cylinder (Çengel Example 7-10)
> Air is compressed reversibly and adiabatically in a car engine from $22{}^\circ\text{C}$ and $95\ \text{kPa}$ with a compression ratio $V_1/V_2 = 8$. Determine the final air temperature using (a) Table A-17 $v_r$ data and (b) constant specific heats ($k_{\text{avg}}$). *(Çengel Ch. 7, pp. 357–358)*
>
> **Basis.** Closed-system isentropic ideal-gas compression ($v_2/v_1 = V_2/V_1 = 1/8$); $T_1 = 22 + 273 = 295\ \text{K}$; Table A-17 and Table A-2b.
>
> **Step 1. (a) Exact Table A-17 $v_r$ method.**
> At $T_1 = 295\ \text{K}$, Table A-17 gives $v_{r1} = 647.9$.
> $$v_{r2} = v_{r1}\left(\frac{v_2}{v_1}\right) = (647.9)\left(\frac{1}{8}\right) = 80.99$$
>
> Interpolate $T_2$ in Table A-17:
>
> | $T$ ($\text{K}$) | $v_r$ |
> |---|---|
> | $660$ | $81.89$ |
> | **$662.7$** | **$80.99$** |
> | $670$ | $78.61$ |
>
> $$f = \frac{80.99 - 81.89}{78.61 - 81.89} = \frac{-0.90}{-3.28} = 0.2744 \implies T_2 = 660 + (0.2744)(10) = 662.7\ \text{K}$$
>
> **Step 2. (b) Constant specific heat check ($k = 1.391$ at guessed $T_{\text{avg}} \approx 450\ \text{K}$, Table A-2b).**
> $$T_2 = T_1\left(\frac{v_1}{v_2}\right)^{k - 1} = (295\ \text{K})(8)^{1.391 - 1} = 665.2\ \text{K}$$
> *(Check: $T_{\text{avg}} = (295 + 665.2)/2 = 480.1\ \text{K}$, close to $450\ \text{K}$; error vs. exact is $0.38\%$.)*
>
> > [!success] Answer
> > $T_2 = 662.7\ \text{K}$ (Table A-17 exact); $665.2\ \text{K}$ (constant-$k$).

> [!example] Worked Example 10. Isentropic compression of helium in English units (Çengel Example 7-11)
> Helium gas is compressed reversibly and adiabatically from $14\ \text{psia}$ and $50{}^\circ\text{F}$ to $320{}^\circ\text{F}$. Determine the exit pressure of helium. *(Çengel Ch. 7, p. 359)*
>
> **Basis.** Monatomic ideal gas ($k = 1.667$, strictly constant with $T$); absolute temperatures $T_1 = 50 + 460 = 510{}^\circ\text{R}$, $T_2 = 320 + 460 = 780{}^\circ\text{R}$.
>
> **Step 1. Apply the isentropic $P$–$T$ relation.**
> $$P_2 = P_1\left(\frac{T_2}{T_1}\right)^{k/(k - 1)}$$
> $$P_2 = (14\ \text{psia})\left(\frac{780{}^\circ\text{R}}{510{}^\circ\text{R}}\right)^{1.667/(1.667 - 1)} = (14\ \text{psia})(1.5294)^{2.499} = 40.49\ \text{psia}$$
>
> > [!success] Answer
> > $P_2 = 40.5\ \text{psia}$.

---

## 5. Reversible steady-flow work and minimizing compressor work

### 5.1 Reversible steady-flow work

For an internally reversible steady-flow device ($\delta q_{\text{rev}} = T\,ds$), combining the differential steady-flow energy balance ($\delta q_{\text{rev}} - \delta w_{\text{rev}} = dh + d\text{ke} + d\text{pe}$) with the second $T\,ds$ relation ($T\,ds = dh - v\,dP \implies \delta q_{\text{rev}} = dh - v\,dP$) cancels $dh$ and isolates the reversible work *(Çengel Ch. 7, pp. 359–360)*:

$$w_{\text{rev}} = -\int_1^2 v\,dP - \Delta\text{ke} - \Delta\text{pe} \qquad \text{(work output positive)}$$

For work-consuming devices (pumps, compressors) with negligible $\Delta\text{ke}$ and $\Delta\text{pe}$:

$$w_{\text{rev,in}} = \int_1^2 v\,dP$$

If the fluid is **incompressible** ($v = \text{const}$), such as liquid water in a boiler feedpump, $v$ comes outside the integral *(Çengel Ch. 7, p. 360)*:

$$w_{\text{rev,in}} = v(P_2 - P_1)$$

> [!tip] Quick fact
> **Why steam power plants pump liquid instead of compressing vapor:** Reversible steady-flow work scales directly with specific volume $v$ ($\int v\,dP$). Because saturated vapor occupies roughly $1000$ to $1600$ times the specific volume of saturated liquid at low pressures, compressing vapor across the same pressure rise consumes over $500$ times more shaft work than pumping liquid. *(Çengel Ch. 7, pp. 361–362)*

Comparing any actual steady-flow device and a reversible one operating between the same end states shows $\delta w_{\text{rev}} - \delta w_{\text{act}} = T\,\delta s_{\text{gen}} \ge 0$. Thus, **reversible steady-flow devices always deliver the maximum work output (turbines) and require the minimum work input (compressors and pumps)** *(Çengel Ch. 7, pp. 362–363)*.

> [!example] Worked Example 11. Compressing liquid water vs. steam vapor (Çengel Example 7-12)
> Determine the reversible steady-flow work input needed to compress steam isentropically from $100\ \text{kPa}$ to $1\ \text{MPa}$ if the inlet state is (a) saturated liquid and (b) saturated vapor. *(Çengel Ch. 7, pp. 361–362)*
>
> **Basis.** Steady-flow isentropic device ($\Delta\text{ke} = \Delta\text{pe} = 0$); Çengel Tables A-5 and A-6.
>
> **Step 1. (a) Saturated liquid inlet at $P_1 = 100\ \text{kPa}$ (Table A-5).**
> $$v_1 = v_{f @ 100\ \text{kPa}} = 0.001043\ \frac{\text{m}^3}{\text{kg}}$$
> $$w_{\text{rev,in}} \approx v_1(P_2 - P_1) = \left(0.001043\ \frac{\text{m}^3}{\text{kg}}\right)(1000\ \text{kPa} - 100\ \text{kPa})\left(\frac{1\ \text{kJ}}{1\ \text{kPa}\cdot\text{m}^3}\right) = 0.939\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 2. (b) Saturated vapor inlet at $P_1 = 100\ \text{kPa}$ (Table A-5).**
> $$h_1 = h_{g @ 100\ \text{kPa}} = 2675.0\ \frac{\text{kJ}}{\text{kg}}, \qquad s_1 = s_{g @ 100\ \text{kPa}} = 7.3589\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 3. Interpolate $h_2$ at $P_2 = 1.00\ \text{MPa}$ and $s_2 = s_1 = 7.3589\ \text{kJ}/(\text{kg}\cdot\text{K})$ (Table A-6).**
>
> | $T$ (${}^\circ\text{C}$) | $h$ ($\text{kJ/kg}$) | $s$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) |
> |---|---|---|
> | $350$ | $3158.2$ | $7.3029$ |
> | **Interpolated** | **$3194.48$** | **$7.3589$** |
> | $400$ | $3264.5$ | $7.4670$ |
>
> $$f = \frac{7.3589 - 7.3029}{7.4670 - 7.3029} = \frac{0.0560}{0.1641} = 0.3413$$
> $$h_2 = 3158.2 + (0.3413)(3264.5 - 3158.2) = 3194.48\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 4. Compute vapor compression work ($v\,dP = dh$ when $ds = 0$).**
> $$w_{\text{rev,in}} = h_2 - h_1 = 3194.48\ \frac{\text{kJ}}{\text{kg}} - 2675.0\ \frac{\text{kJ}}{\text{kg}} = 519.5\ \frac{\text{kJ}}{\text{kg}}$$
>
> > [!success] Answer
> > (a) $0.94\ \text{kJ/kg}$ (liquid); (b) $519.5\ \text{kJ/kg}$ (vapor, $553\times$ larger than liquid).

### 5.2 Minimizing compressor work and multistage intercooling

Because steady-flow compressor work equals the area to the left of the compression curve on a $P$–$v$ diagram ($\int v\,dP$), work input is minimized by keeping the gas **specific volume $v$ as small as possible**—meaning **cooling the gas during compression**. Integrating $\int v\,dP$ for an ideal gas ($Pv = RT$) along three reversible paths gives *(Çengel Ch. 7, pp. 363–364)*:

1. **Isentropic** ($Pv^k = C$, adiabatic):
   $$w_{\text{comp,in}} = \frac{k R (T_2 - T_1)}{k - 1} = \frac{k R T_1}{k - 1}\left[\left(\frac{P_2}{P_1}\right)^{(k - 1)/k} - 1\right]$$
2. **Polytropic** ($Pv^n = C$, $1 < n < k$, partial cooling):
   $$w_{\text{comp,in}} = \frac{n R (T_2 - T_1)}{n - 1} = \frac{n R T_1}{n - 1}\left[\left(\frac{P_2}{P_1}\right)^{(n - 1)/n} - 1\right]$$
3. **Isothermal** ($Pv = C$, maximum cooling):
   $$w_{\text{comp,in}} = R T \ln\frac{P_2}{P_1}$$

![[1.8-05-compressor-work-intercooling.png|480]]
*Left: on $P$–$v$ coordinates, cooling shifts the compression curve leftward and shrinks $\int v\,dP$ from isentropic through polytropic to isothermal. Right: two-stage compression with intercooling back to $T_1$ at optimal $P_x = \sqrt{P_1 P_2}$ saves the shaded area (Çengel Figs. 7–44 and 7–45).*

When continuous jacket cooling is impractical, **multistage compression with intercooling** compresses the gas from $P_1$ to an intermediate pressure $P_x$, cools it at constant pressure back to $T_1$, and compresses it to $P_2$. Differentiating total two-stage work with respect to $P_x$ sets the minimum-work condition: **equal pressure ratios across each stage** *(Çengel Ch. 7, pp. 364–365)*:

$$P_x = \sqrt{P_1 P_2} \qquad \text{or} \qquad \frac{P_x}{P_1} = \frac{P_2}{P_x}$$

For $N$ stages with perfect intercooling back to $T_1$, each stage shares the same pressure ratio $r_p = (P_2/P_1)^{1/N}$ and equal stage work.

> [!example] Worked Example 12. Compressor work across four compression modes (Çengel Example 7-13)
> Air enters a reversible steady-flow compressor at $100\ \text{kPa}$ and $300\ \text{K}$ and is compressed to $900\ \text{kPa}$. Find the compressor work input per unit mass for (a) isentropic ($k = 1.4$), (b) polytropic ($n = 1.3$), (c) isothermal, and (d) ideal two-stage polytropic ($n = 1.3$) compression with intercooling back to $300\ \text{K}$. *(Çengel Ch. 7, pp. 365–366)*
>
> **Basis.** Ideal-gas air ($R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$); $T_1 = 300\ \text{K}$, $P_1 = 100\ \text{kPa}$, $P_2 = 900\ \text{kPa}$.
>
> **Step 1. (a) Isentropic compression ($k = 1.4$).**
> $$w_{\text{comp,in}} = \frac{(1.4)(0.287\ \text{kJ}/(\text{kg}\cdot\text{K}))(300\ \text{K})}{1.4 - 1}\left[\left(\frac{900\ \text{kPa}}{100\ \text{kPa}}\right)^{0.4/1.4} - 1\right] = 263.2\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 2. (b) Single-stage polytropic compression ($n = 1.3$).**
> $$w_{\text{comp,in}} = \frac{(1.3)(0.287\ \text{kJ}/(\text{kg}\cdot\text{K}))(300\ \text{K})}{1.3 - 1}\left[\left(\frac{900\ \text{kPa}}{100\ \text{kPa}}\right)^{0.3/1.3} - 1\right] = 246.4\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 3. (c) Isothermal compression ($T = 300\ \text{K}$).**
> $$w_{\text{comp,in}} = \left(0.287\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(300\ \text{K})\ln\left(\frac{900\ \text{kPa}}{100\ \text{kPa}}\right) = 189.2\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 4. (d) Optimal two-stage polytropic ($n = 1.3$) compression with intercooling.**
> $$P_x = \sqrt{(100\ \text{kPa})(900\ \text{kPa})} = 300\ \text{kPa}$$
> $$w_{\text{comp,in}} = 2 \times \frac{(1.3)(0.287\ \text{kJ}/(\text{kg}\cdot\text{K}))(300\ \text{K})}{1.3 - 1}\left[\left(\frac{300\ \text{kPa}}{100\ \text{kPa}}\right)^{0.3/1.3} - 1\right] = 215.3\ \frac{\text{kJ}}{\text{kg}}$$
>
> > [!success] Answer
> > (a) $263.2\ \text{kJ/kg}$ (isentropic); (b) $246.4\ \text{kJ/kg}$ (polytropic); (c) $189.2\ \text{kJ/kg}$ (isothermal); (d) $215.3\ \text{kJ/kg}$ (two-stage intercooled).

---

## 6. Isentropic efficiencies of steady-flow devices

Real adiabatic turbines, compressors, pumps, and nozzles experience fluid friction, so actual exit entropy exceeds inlet entropy ($s_{2a} > s_1 = s_{2s}$). **Isentropic efficiency** compares actual device performance to an idealized isentropic device operating between the **same inlet state and actual exit pressure** *(Çengel Ch. 7, pp. 367–372)*.

![[1.8-06-isentropic-efficiencies-hs.png|480]]
*Comparison of isentropic ($1 \to 2s$) and actual ($1 \to 2a$) states on $h$–$s$ diagrams for (a) turbines, (b) compressors/pumps, and (c) nozzles. Friction shifts $2a$ to the right ($s_{2a} > s_{2s}$) and raises exit enthalpy $h_{2a} > h_{2s}$ in every case (Çengel Figs. 7–48, 7–50, and 7–53).*

> [!info] Isentropic efficiency definitions ($\eta_T, \eta_C, \eta_P, \eta_N$)
> Every efficiency stays $\le 100\%$ by placing the smaller quantity in the numerator:
>
> - **Turbine (work-producing):** $\eta_T = \dfrac{w_a}{w_s} \approx \dfrac{h_1 - h_{2a}}{h_1 - h_{2s}}$ ($\Delta ke, \Delta pe \approx 0$)
> - **Compressor (work-consuming):** $\eta_C = \dfrac{w_s}{w_a} \approx \dfrac{h_{2s} - h_1}{h_{2a} - h_1}$
> - **Pump (incompressible liquid):** $\eta_P = \dfrac{w_s}{w_a} = \dfrac{v(P_2 - P_1)}{h_{2a} - h_1}$
> - **Nozzle (kinetic-energy device, $V_1 \ll V_2$):** $\eta_N = \dfrac{V_{2a}^2 / 2}{V_{2s}^2 / 2} \approx \dfrac{h_1 - h_{2a}}{h_1 - h_{2s}}$
>
> *(Çengel Ch. 7, pp. 367–372)*

> [!tip] Quick fact
> Typical industrial ranges: large steam/gas turbines achieve $\eta_T \approx 85\text{–}92\%$ (small turbines below $70\%$); well-designed compressors achieve $\eta_C \approx 80\text{–}90\%$; nozzles exceed $90\text{–}95\%$. If a compressor is **intentionally cooled** by a water jacket, the reversible **isothermal** work $w_t$ replaces $w_s$ to define isothermal efficiency $\eta_{C,\text{iso}} = w_t / w_a$. *(Çengel Ch. 7, pp. 368–372)*

> [!example] Worked Example 13. Isentropic efficiency of a steam turbine (Çengel Example 7-14)
> Steam enters an adiabatic turbine steadily at $3\ \text{MPa}$ and $400{}^\circ\text{C}$ and leaves at $50\ \text{kPa}$ and $100{}^\circ\text{C}$. If the power output is $2\ \text{MW}$, determine (a) the turbine isentropic efficiency and (b) the steam mass flow rate. *(Çengel Ch. 7, pp. 368–369)*
>
> **Basis.** Steady-flow adiabatic turbine ($\Delta ke \approx 0, \Delta pe \approx 0$); Çengel Tables A-5 and A-6.
>
> **Step 1. Look up inlet state 1 and actual exit state 2a (Table A-6).**
> At $3.0\ \text{MPa}, 400{}^\circ\text{C}$: $h_1 = 3231.7\ \text{kJ/kg}$, $s_1 = 6.9235\ \text{kJ}/(\text{kg}\cdot\text{K})$.
> At $0.05\ \text{MPa}, 100{}^\circ\text{C}$ ($T_{\text{sat}} = 81.32{}^\circ\text{C}$): $h_{2a} = 2682.4\ \text{kJ/kg}$.
>
> **Step 2. Fix isentropic exit state 2s at $P_2 = 50\ \text{kPa}$ with $s_{2s} = s_1 = 6.9235\ \text{kJ}/(\text{kg}\cdot\text{K})$ (Table A-5).**
> At $50\ \text{kPa}$: $s_f = 1.0912$, $s_{fg} = 6.5019$, $s_g = 7.5931\ \text{kJ}/(\text{kg}\cdot\text{K})$; $h_f = 340.54$, $h_{fg} = 2304.7\ \text{kJ/kg}$.
> Since $s_f < s_{2s} < s_g$, state $2s$ is a wet mixture:
> $$x_{2s} = \frac{s_{2s} - s_f}{s_{fg}} = \frac{6.9235 - 1.0912}{6.5019} = 0.8970$$
> $$h_{2s} = h_f + x_{2s} h_{fg} = 340.54 + (0.8970)(2304.7) = 2407.9\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 3. (a) Calculate $\eta_T$ and (b) mass flow rate $\dot{m}$.**
> $$\eta_T = \frac{h_1 - h_{2a}}{h_1 - h_{2s}} = \frac{3231.7 - 2682.4}{3231.7 - 2407.9} = \frac{549.3}{823.8} = 0.6668 \text{ (or } 66.7\%)$$
> $$\dot{m} = \frac{\dot{W}_{a,\text{out}}}{h_1 - h_{2a}} = \frac{2000\ \text{kW}}{(3231.7 - 2682.4)\ \text{kJ/kg}} = 3.641\ \frac{\text{kg}}{\text{s}}$$
>
> > [!success] Answer
> > (a) $\eta_T = 66.7\%$; (b) $\dot{m} = 3.64\ \text{kg/s}$.

> [!example] Worked Example 14. Adiabatic air compressor with isentropic efficiency (Çengel Example 7-15)
> Air enters an adiabatic compressor at $100\ \text{kPa}$ and $12{}^\circ\text{C}$ at $0.2\ \text{kg/s}$ and is compressed to $800\ \text{kPa}$. If $\eta_C = 80\%$, find (a) the actual exit temperature $T_{2a}$ and (b) the required power input. *(Çengel Ch. 7, pp. 370–371)*
>
> **Basis.** Steady-flow ideal-gas air ($\Delta ke \approx 0, \Delta pe \approx 0$); $T_1 = 12 + 273 = 285\ \text{K}$; Table A-17 exact variable specific heats.
>
> **Step 1. Read State 1 from Table A-17 ($T_1 = 285\ \text{K}$).**
> $$h_1 = 285.14\ \frac{\text{kJ}}{\text{kg}}, \qquad P_{r1} = 1.1584$$
>
> **Step 2. Find isentropic state $2s$ using $P_r$ and interpolate $h_{2s}$ in Table A-17.**
> $$P_{r2} = P_{r1}\left(\frac{P_2}{P_1}\right) = (1.1584)\left(\frac{800\ \text{kPa}}{100\ \text{kPa}}\right) = 9.2672$$
>
> | $T$ ($\text{K}$) | $P_r$ | $h$ ($\text{kJ/kg}$) |
> |---|---|---|
> | $510$ | $9.031$ | $513.32$ |
> | **Interpolated** | **$9.2672$** | **$517.05$** |
> | $520$ | $9.684$ | $523.63$ |
>
> $$f_1 = \frac{9.2672 - 9.031}{9.684 - 9.031} = \frac{0.2362}{0.653} = 0.3617$$
> $$h_{2s} = 513.32 + (0.3617)(523.63 - 513.32) = 517.05\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 3. Solve for $h_{2a}$ from $\eta_C = 0.80$, then interpolate $T_{2a}$ in Table A-17.**
> $$0.80 = \frac{h_{2s} - h_1}{h_{2a} - h_1} = \frac{517.05 - 285.14}{h_{2a} - 285.14} \implies h_{2a} = 285.14 + \frac{231.91}{0.80} = 575.03\ \frac{\text{kJ}}{\text{kg}}$$
>
> | $T$ ($\text{K}$) | $h$ ($\text{kJ/kg}$) |
> |---|---|
> | $560$ | $565.17$ |
> | **$569.5$** | **$575.03$** |
> | $570$ | $575.59$ |
>
> $$f_2 = \frac{575.03 - 565.17}{575.59 - 565.17} = \frac{9.86}{10.42} = 0.9463 \implies T_{2a} = 560 + (0.9463)(10) = 569.5\ \text{K}$$
>
> **Step 4. Compute actual power input (using $h_{2a}$, never $h_{2s}$).**
> $$\dot{W}_{a,\text{in}} = \dot{m}(h_{2a} - h_1) = (0.2\ \text{kg/s})(575.03 - 285.14)\ \frac{\text{kJ}}{\text{kg}} = 57.98\ \text{kW}$$
>
> > [!success] Answer
> > (a) $T_{2a} = 569.5\ \text{K}$; (b) $\dot{W}_{a,\text{in}} = 58.0\ \text{kW}$.

> [!example] Worked Example 15. Air nozzle exit velocity and temperature (Çengel Example 7-16)
> Air at $200\ \text{kPa}$ and $950\ \text{K}$ enters an adiabatic nozzle at negligible velocity and expands to $110\ \text{kPa}$. If $\eta_N = 92\%$, find (a) maximum possible exit velocity $V_{2s}$, (b) actual exit temperature $T_{2a}$, and (c) actual exit velocity $V_{2a}$. Assume constant specific heats at anticipated $T_{\text{avg}} \approx 850\ \text{K}$ ($c_p = 1.11\ \text{kJ}/(\text{kg}\cdot\text{K})$, $k = 1.349$ from Table A-2b). *(Çengel Ch. 7, pp. 372–373)*
>
> **Basis.** Steady-flow adiabatic nozzle ($V_1 \approx 0$, $w = 0$); constant specific heats at $850\ \text{K}$.
>
> **Step 1. (a) Isentropic exit temperature $T_{2s}$ and velocity $V_{2s}$.**
> $$T_{2s} = T_1\left(\frac{P_2}{P_1}\right)^{(k - 1)/k} = (950\ \text{K})\left(\frac{110\ \text{kPa}}{200\ \text{kPa}}\right)^{0.349/1.349} = 813.9\ \text{K} \approx 814\ \text{K}$$
> $$V_{2s} = \sqrt{2 c_{p,\text{avg}}(T_1 - T_{2s})} = \sqrt{2\left(1.11\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(950 - 814)\ \text{K}\left(\frac{1000\ \text{m}^2/\text{s}^2}{1\ \text{kJ/kg}}\right)} = 549.5\ \frac{\text{m}}{\text{s}}$$
>
> **Step 2. (b) Actual exit temperature $T_{2a}$ and (c) actual exit velocity $V_{2a}$.**
> $$\eta_N = \frac{T_1 - T_{2a}}{T_1 - T_{2s}} \implies 0.92 = \frac{950 - T_{2a}}{950 - 814} \implies T_{2a} = 950 - 0.92(136) = 824.9\ \text{K} \approx 825\ \text{K}$$
> $$V_{2a} = \sqrt{\eta_N V_{2s}^2} = \sqrt{0.92}(549\ \text{m/s}) = 526.6\ \frac{\text{m}}{\text{s}}$$
>
> > [!success] Answer
> > (a) $V_{2s} = 549\ \text{m/s}$; (b) $T_{2a} = 825\ \text{K}$; (c) $V_{2a} = 527\ \text{m/s}$ (friction keeps $T_{2a}$ $11\ \text{K}$ warmer at the expense of kinetic energy).

---

## 7. Entropy balance for closed systems and control volumes

### 7.1 General entropy balance and entropy transfer mechanisms

Entropy crosses a system boundary in only **two ways**: **heat transfer** and **mass flow**. **Work transfers zero entropy** ($S_{\text{work}} = 0$) because work is organized energy transfer *(Çengel Ch. 7, pp. 373–375)*. Heat carries entropy $S_{\text{heat}} = \int \delta Q/T \approx \sum Q_k / T_k$ at boundary temperature $T_k$, and mass carries entropy $S_{\text{mass}} = m s$ (rate $\dot{S}_{\text{mass}} = \dot{m} s$).

Combining boundary transfers with internal entropy generation $S_{\text{gen}}$ produces the **general entropy balance** *(Çengel Ch. 7, pp. 375–377)*:

$$S_{\text{in}} - S_{\text{out}} + S_{\text{gen}} = \Delta S_{\text{system}} \qquad \text{or (rate form):} \qquad \dot{S}_{\text{in}} - \dot{S}_{\text{out}} + \dot{S}_{\text{gen}} = \frac{dS_{\text{system}}}{dt}$$

For a **closed system** (no mass flow, $Q_k > 0$ into the system):
$$\sum \frac{Q_k}{T_k} + S_{\text{gen}} = (S_2 - S_1)_{\text{sys}}$$

For a **steady-flow control volume** ($dS_{\text{CV}}/dt = 0$):
$$\dot{S}_{\text{gen}} = \sum \dot{m}_e s_e - \sum \dot{m}_i s_i - \sum \frac{\dot{Q}_k}{T_k}$$

For a **single-stream, adiabatic, steady-flow** device ($\dot{Q} = 0$, $\dot{m}_i = \dot{m}_e = \dot{m}$), this simplifies to $\dot{S}_{\text{gen}} = \dot{m}(s_e - s_i) \ge 0$, so exit entropy stays at or above inlet entropy *(Çengel Ch. 7, pp. 377–379)*.

![[1.8-07-entropy-balance-control-volume.png|480]]
*Left: general control-volume entropy balance tracking heat ($\dot{Q}_k/T_k$) and mass ($\dot{m}s$) transfers while work carries zero entropy. Right: extending the system boundary past the air films captures the full $\Delta T$ entropy generation (Çengel Figs. 7–59 and 7–64).*

> [!info] Extended system boundary for finite-$\Delta T$ irreversibility
> When heat transfers from a room at $T_{\text{room}}$ through a wall (surface temperatures $T_{w1}, T_{w2}$) to outdoor air at $T_{\text{out}}$, applying the entropy balance to the **wall alone** measures only entropy generated *inside* the wall. Extending the boundary to include the adjacent air boundary layers places the boundary at $T_{\text{room}}$ and $T_{\text{out}}$, yielding the **total** entropy generation $\dot{S}_{\text{gen,total}}$ of the entire heat-transfer process.
>
> *(Çengel Ch. 7, pp. 376–380)*

### 7.2 Applications across closed and steady-flow devices

> [!example] Worked Example 16. Entropy generation in a brick wall vs. extended boundary (Çengel Example 7-17)
> Steady heat transfers at $\dot{Q} = 1035\ \text{W}$ through a brick wall whose inner and outer surfaces are at $20{}^\circ\text{C}$ and $5{}^\circ\text{C}$, while the room and outdoors are at $27{}^\circ\text{C}$ and $0{}^\circ\text{C}$. Find (a) $\dot{S}_{\text{gen}}$ within the wall and (b) $\dot{S}_{\text{gen,total}}$ for the process. *(Çengel Ch. 7, pp. 379–380)*
>
> **Basis.** Steady 1D heat conduction ($dS_{\text{sys}}/dt = 0$); absolute temperatures $293\ \text{K}$, $278\ \text{K}$, $300\ \text{K}$, $273\ \text{K}$.
>
> **Step 1. (a) Entropy balance on the wall alone ($20{}^\circ\text{C}$ to $5{}^\circ\text{C}$).**
> $$\frac{\dot{Q}}{T_{w,\text{in}}} - \frac{\dot{Q}}{T_{w,\text{out}}} + \dot{S}_{\text{gen,wall}} = 0$$
> $$\dot{S}_{\text{gen,wall}} = \frac{1035\ \text{W}}{278\ \text{K}} - \frac{1035\ \text{W}}{293\ \text{K}} = 3.7230 - 3.5324 = 0.1906\ \frac{\text{W}}{\text{K}}$$
>
> **Step 2. (b) Entropy balance on the extended system ($27{}^\circ\text{C}$ to $0{}^\circ\text{C}$).**
> $$\dot{S}_{\text{gen,total}} = \frac{1035\ \text{W}}{273\ \text{K}} - \frac{1035\ \text{W}}{300\ \text{K}} = 3.7912 - 3.4500 = 0.3412\ \frac{\text{W}}{\text{K}}$$
>
> > [!success] Answer
> > (a) $\dot{S}_{\text{gen,wall}} = 0.191\ \text{W/K}$; (b) $\dot{S}_{\text{gen,total}} = 0.341\ \text{W/K}$ (the difference, $0.150\ \text{W/K}$, is generated in the indoor and outdoor air films).

> [!example] Worked Example 17. Entropy generation during throttling of steam (Çengel Example 7-18)
> Steam at $7\ \text{MPa}$ and $450{}^\circ\text{C}$ is throttled in a valve to $3\ \text{MPa}$ during steady flow. Determine the entropy generated per kilogram of steam. *(Çengel Ch. 7, pp. 380–381)*
>
> **Basis.** Steady-flow adiabatic valve with no shaft work ($h_2 = h_1$, $\Delta ke \approx 0$); Çengel Table A-6.
>
> **Step 1. Read State 1 at $7.0\ \text{MPa}, 450{}^\circ\text{C}$ (Table A-6).**
> $$h_1 = 3288.3\ \frac{\text{kJ}}{\text{kg}}, \qquad s_1 = 6.6353\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. Interpolate $s_2$ at $P_2 = 3.0\ \text{MPa}$ and $h_2 = h_1 = 3288.3\ \text{kJ/kg}$ (Table A-6).**
>
> | $T$ (${}^\circ\text{C}$) | $h$ ($\text{kJ/kg}$) | $s$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) |
> |---|---|---|
> | $400$ | $3231.7$ | $6.9235$ |
> | **$425$** | **$3288.3$** | **$7.0046$** |
> | $450$ | $3344.9$ | $7.0856$ |
>
> $$f = \frac{3288.3 - 3231.7}{3344.9 - 3231.7} = \frac{56.6}{113.2} = 0.5000 \implies s_2 = 6.9235 + 0.5000(7.0856 - 6.9235) = 7.0046\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 3. Apply the steady adiabatic single-stream entropy balance.**
> $$s_{\text{gen}} = s_2 - s_1 = 7.0046 - 6.6353 = 0.3693\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> > [!success] Answer
> > $s_{\text{gen}} = 0.3693\ \text{kJ}/(\text{kg}\cdot\text{K}) > 0$ (unrestrained expansion makes throttling intrinsically irreversible).

> [!note] Throttling proves that "adiabatic" does not imply "isentropic"
> A throttling valve has $Q = 0$ and $W_s = 0$, yet $\Delta s > 0$: pressure drops across the restriction with no work recovered, so all entropy growth is generated inside the valve. Isentropic behavior requires both **adiabatic** and **internally reversible** conditions. *(Capote & Mandawe, p. 24; Çengel Ch. 7, p. 381)*

> [!example] Worked Example 18. Quenching a hot iron casting in a lake (Çengel Example 7-19)
> A $50\text{-kg}$ iron casting at $500\ \text{K}$ is dropped into a large lake at $285\ \text{K}$ and reaches thermal equilibrium with the water. Using $c_{\text{avg}} = 0.45\ \text{kJ}/(\text{kg}\cdot\text{K})$ for iron, determine (a) $\Delta S_{\text{iron}}$, (b) $\Delta S_{\text{lake}}$, and (c) $S_{\text{gen}}$. *(Çengel Ch. 7, pp. 381–382)*
>
> **Basis.** Incompressible iron block cooling to constant lake temperature $T_{\text{lake}} = 285\ \text{K}$; closed isolated universe (iron + lake).
>
> **Step 1. (a) Entropy change of the iron block.**
> $$\Delta S_{\text{iron}} = m c_{\text{avg}}\ln\frac{T_2}{T_1} = (50\ \text{kg})\left(0.45\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{285\ \text{K}}{500\ \text{K}}\right) = -12.648\ \frac{\text{kJ}}{\text{K}}$$
>
> **Step 2. (b) Heat rejected to the lake and entropy change of the lake.**
> $$Q_{\text{out}} = m c_{\text{avg}}(T_1 - T_2) = (50\ \text{kg})\left(0.45\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(500 - 285)\ \text{K} = 4837.5\ \text{kJ}$$
> $$\Delta S_{\text{lake}} = \frac{+Q_{\text{out}}}{T_{\text{lake}}} = \frac{4837.5\ \text{kJ}}{285\ \text{K}} = +16.974\ \frac{\text{kJ}}{\text{K}}$$
>
> **Step 3. (c) Total entropy generated.**
> $$S_{\text{gen}} = \Delta S_{\text{iron}} + \Delta S_{\text{lake}} = -12.648 + 16.974 = +4.326\ \frac{\text{kJ}}{\text{K}}$$
>
> > [!success] Answer
> > (a) $\Delta S_{\text{iron}} = -12.65\ \text{kJ/K}$; (b) $\Delta S_{\text{lake}} = +16.97\ \text{kJ/K}$; (c) $S_{\text{gen}} = 4.33\ \text{kJ/K}$ ($4.32\ \text{kJ/K}$ in Çengel using rounded intermediates).

> [!example] Worked Example 19. Entropy generation in a steam–air heat exchanger (Çengel Example 7-20)
> Saturated steam enters a well-insulated heat exchanger at $35{}^\circ\text{C}$ at $10{,}000\ \text{kg/h}$ and leaves as saturated liquid at $32{}^\circ\text{C}$. Air at $1\ \text{atm}$ enters at $20{}^\circ\text{C}$ and leaves at $30{}^\circ\text{C}$ at constant pressure. Determine the rate of entropy generation $\dot{S}_{\text{gen}}$. *(Çengel Ch. 7, pp. 382–383)*
>
> **Basis.** Steady-flow adiabatic overall heat exchanger ($\dot{Q}_{\text{loss}} = 0$, $\Delta ke \approx 0$); Table A-4 for steam; Table A-2a air $c_p = 1.005\ \text{kJ}/(\text{kg}\cdot\text{K})$.
>
> **Step 1. Read steam inlet and outlet states from Table A-4.**
> At $35{}^\circ\text{C}$ ($x_1 = 1$): $h_1 = 2564.6\ \text{kJ/kg}$, $s_1 = 8.3517\ \text{kJ}/(\text{kg}\cdot\text{K})$.
> At $32{}^\circ\text{C}$ (interpolate between $30{}^\circ\text{C}$ and $35{}^\circ\text{C}$ in Table A-4, or read Çengel values): $h_2 = 134.10\ \text{kJ/kg}$, $s_2 = 0.4641\ \text{kJ}/(\text{kg}\cdot\text{K})$.
>
> **Step 2. Find heat transfer rate $\dot{Q}$ and air mass flow rate $\dot{m}_{\text{air}}$.**
> $$\dot{m}_{\text{steam}} = \frac{10{,}000\ \text{kg/h}}{3600\ \text{s/h}} = 2.7778\ \frac{\text{kg}}{\text{s}}$$
> $$\dot{Q} = \dot{m}_{\text{steam}}(h_1 - h_2) = \left(2.7778\ \frac{\text{kg}}{\text{s}}\right)(2564.6 - 134.10)\ \frac{\text{kJ}}{\text{kg}} = 6751.4\ \text{kW}$$
> $$\dot{m}_{\text{air}} = \frac{\dot{Q}}{c_p(T_4 - T_3)} = \frac{6751.4\ \text{kW}}{(1.005\ \text{kJ}/(\text{kg}\cdot\text{K}))(30 - 20)\ \text{K}} = 671.78\ \frac{\text{kg}}{\text{s}}$$
>
> **Step 3. Apply the steady-flow entropy balance (air at $P = \text{const}$ drops the $\ln(P_4/P_3)$ term).**
> $$\dot{S}_{\text{gen}} = \dot{m}_{\text{steam}}(s_2 - s_1) + \dot{m}_{\text{air}} c_p \ln\frac{T_4}{T_3}$$
> $$\dot{S}_{\text{gen}} = \left(2.7778\ \frac{\text{kg}}{\text{s}}\right)(0.4641 - 8.3517)\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}} + \left(671.78\ \frac{\text{kg}}{\text{s}}\right)\left(1.005\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\ln\left(\frac{303\ \text{K}}{293\ \text{K}}\right)$$
> $$\dot{S}_{\text{gen}} = -21.910\ \frac{\text{kW}}{\text{K}} + 22.658\ \frac{\text{kW}}{\text{K}} = 0.748\ \frac{\text{kW}}{\text{K}}$$
>
> > [!success] Answer
> > $\dot{S}_{\text{gen}} = 0.748\ \text{kW/K}$ ($0.745\ \text{kW/K}$ in Çengel using rounded $\dot{Q} = 6751\ \text{kW}$ and $\dot{m}_{\text{air}} = 671.7\ \text{kg/s}$).

> [!example] Worked Example 20. Entropy generation when water condenses in room air (Çengel Example 7-21)
> A frictionless piston–cylinder device contains saturated liquid–vapor water at $100{}^\circ\text{C}$. During a constant-pressure process, $600\ \text{kJ}$ of heat transfers to surrounding air at $25{}^\circ\text{C}$. Determine (a) $\Delta S_{\text{water}}$ and (b) total entropy generation $S_{\text{gen}}$. *(Çengel Ch. 7, pp. 383–384)*
>
> **Basis.** Internally reversible isothermal water at $T_{\text{sys}} = 100 + 273 = 373\ \text{K}$; extended boundary at $T_b = 25 + 273 = 298\ \text{K}$.
>
> **Step 1. (a) Water entropy change ($Q = -600\ \text{kJ}$ leaving).**
> $$\Delta S_{\text{water}} = \frac{Q}{T_{\text{sys}}} = \frac{-600\ \text{kJ}}{373\ \text{K}} = -1.609\ \frac{\text{kJ}}{\text{K}}$$
>
> **Step 2. (b) Extended-system entropy balance ($S_{\text{gen}}$ includes finite-$\Delta T$ air film).**
> $$S_{\text{gen}} = \Delta S_{\text{water}} + \frac{Q_{\text{out}}}{T_b} = -1.609\ \frac{\text{kJ}}{\text{K}} + \frac{600\ \text{kJ}}{298\ \text{K}} = -1.609 + 2.013 = +0.405\ \frac{\text{kJ}}{\text{K}}$$
>
> > [!success] Answer
> > (a) $\Delta S_{\text{water}} = -1.61\ \text{kJ/K}$; (b) $S_{\text{gen}} = 0.405\ \text{kJ/K}$ ($\approx 0.40\ \text{kJ/K}$ in Çengel).

---

## 8. Exergy (availability) and Second-Law efficiency

### 8.1 Dead state and work potential of energy

While the First Law tracks total energy quantity, **exergy** (called **availability** in older textbooks and many board problems) measures the **maximum useful work** obtainable as a system comes into equilibrium with its specified environment *(Çengel Ch. 8, pp. 422–423)*.

> [!info] Dead state and Exergy ($X$, $\phi$, $\psi$)
> A system is at the **dead state** when it is in thermal, mechanical, and chemical equilibrium with its environment: at environment temperature $T_0$ and pressure $P_0$, with zero velocity ($V = 0$) and zero elevation ($z = 0$) relative to the environment. Unless specified otherwise, take $T_0 = 25{}^\circ\text{C}$ ($298.15\ \text{K}$ or $77{}^\circ\text{F} = 537{}^\circ\text{R}$) and $P_0 = 1\ \text{atm}$ ($101.325\ \text{kPa}$ or $14.7\ \text{psia}$). At the dead state, **exergy equals zero**.
>
> *(Çengel Ch. 8, pp. 422–423)*

Different forms of energy carry different work potentials *(Çengel Ch. 8, pp. 423–425)*:
- **Kinetic and potential energy** are organized mechanical forms, so their specific exergy equals the energy itself: $x_{\text{ke}} = V^2/2$ and $x_{\text{pe}} = gz$.
- **Heat transfer $Q$ at constant temperature $T$** can drive at best a Carnot engine rejecting heat to $T_0$, so its exergy is:
  $$X_{\text{heat}} = \left(1 - \frac{T_0}{T}\right)Q$$
  The remaining portion $(T_0/T)Q$ is **unavailable energy** that must be rejected even in a reversible cycle.

![[1.8-08-exergy-irreversibility-flow.png|480]]
*Left: Carnot work-potential fraction $(1 - T_0/T)$ of heat vs. unavailable energy, together with reversible power, actual power, and irreversibility $I = W_{\text{rev}} - W_u = T_0 S_{\text{gen}}$. Right: dead state $(T_0, P_0)$ and the closed-system ($\phi$) vs. open-system ($\psi$) exergy formulas (Çengel Figs. 8–6, 8–9, and 8–22).*

> [!example] Worked Example 21. Exergy flow rate of furnace heat (Çengel Example 8-2)
> A large furnace transfers heat at $2000{}^\circ\text{R}$ at a steady rate of $3000\ \text{Btu/s}$. Find the rate of exergy flow associated with this heat transfer if the environment is at $77{}^\circ\text{F}$ ($537{}^\circ\text{R}$). *(Çengel Ch. 8, p. 425)*
>
> **Basis.** Constant-temperature heat source $T_H = 2000{}^\circ\text{R}$, dead-state sink $T_0 = 537{}^\circ\text{R}$.
>
> **Step 1. Compute Carnot thermal efficiency between $T_H$ and $T_0$.**
> $$\eta_{\text{th,rev}} = 1 - \frac{T_0}{T_H} = 1 - \frac{537{}^\circ\text{R}}{2000{}^\circ\text{R}} = 0.7315 \text{ (or } 73.15\%)$$
>
> **Step 2. Multiply by heat rate to obtain exergy flow rate.**
> $$\dot{X}_{\text{heat}} = \dot{W}_{\text{rev}} = \eta_{\text{th,rev}} \dot{Q}_{\text{in}} = (0.7315)(3000\ \text{Btu/s}) = 2194.5\ \frac{\text{Btu}}{\text{s}}$$
>
> > [!success] Answer
> > $\dot{X}_{\text{heat}} = 2194.5\ \text{Btu/s}$ ($2196\ \text{Btu/s}$ in Çengel using rounded $\eta_{\text{th,rev}} = 0.732$; the remaining $26.85\%$ is unavailable energy).

### 8.2 Reversible work and the Gouy–Stodola theorem

For a piston–cylinder system expanding against atmospheric pressure $P_0$, the work spent pushing back the atmosphere ($W_{\text{surr}} = P_0(V_2 - V_1)$) is not usable, leaving **useful work** $W_u = W - P_0(V_2 - V_1)$ (for rigid tanks and steady-flow devices, $W_{\text{surr}} = 0$ so $W_u = W$) *(Çengel Ch. 8, p. 426)*.

> [!info] Reversible work ($W_{\text{rev}}$) and Irreversibility ($I$)
> **Reversible work** $W_{\text{rev}}$ is the maximum useful work output (or minimum useful work input) between the specified initial and final states when executed reversibly. When the final state is the dead state, $W_{\text{rev}}$ equals exergy.
>
> **Irreversibility** $I$ (also called **exergy destroyed** $X_{\text{destroyed}}$) is the wasted work potential caused by irreversibilities:
>
> $$I = X_{\text{destroyed}} = W_{\text{rev,out}} - W_{u,\text{out}} \quad \text{(work-producing)} \qquad I = X_{\text{destroyed}} = W_{u,\text{in}} - W_{\text{rev,in}} \quad \text{(work-consuming)}$$
>
> Units: $\text{kJ}$ ($\text{Btu}$), or $\text{kW}$ ($\text{Btu/s}$) in rate form.
>
> *(Çengel Ch. 8, pp. 426, 442)*

Applying energy and entropy balances to an isolated system (system + surroundings) proves the **Decrease of Exergy Principle** ($\Delta X_{\text{isolated}} \le 0$) and the **Gouy–Stodola relation** linking irreversibility directly to entropy generation *(Çengel Ch. 8, pp. 441–442)*:

$$I = X_{\text{destroyed}} = T_0 S_{\text{gen}} \ge 0 \qquad \text{or} \qquad \dot{I} = \dot{X}_{\text{destroyed}} = T_0 \dot{S}_{\text{gen}} \ge 0$$

> [!tip] Quick fact
> **Two equivalent ways to compute irreversibility on the board:** (1) $I = W_{\text{rev}} - W_u$, or (2) $I = T_0 S_{\text{gen}}$ (**Gouy–Stodola theorem**). For a process with no work interactions ($W_u = 0$), irreversibility equals $W_{\text{rev}}$ directly—and $T_0 S_{\text{gen}}$ always gives the exact same answer in one line once $S_{\text{gen}}$ is known. *(Çengel Ch. 8, pp. 426–429, 442)*

> [!example] Worked Example 22. Irreversibility rate of a heat engine (Çengel Example 8-3)
> A heat engine receives $500\ \text{kJ/s}$ of heat from a source at $1200\ \text{K}$, rejects waste heat to a sink at $300\ \text{K}$, and delivers $180\ \text{kW}$ of power. Determine the reversible power and the irreversibility rate. *(Çengel Ch. 8, p. 427)*
>
> **Basis.** Steady-state cyclic heat engine between $T_H = 1200\ \text{K}$ and $T_0 = T_L = 300\ \text{K}$.
>
> **Step 1. Compute reversible (Carnot) power output.**
> $$\dot{W}_{\text{rev,out}} = \left(1 - \frac{T_L}{T_H}\right)\dot{Q}_{\text{in}} = \left(1 - \frac{300\ \text{K}}{1200\ \text{K}}\right)(500\ \text{kW}) = 375.0\ \text{kW}$$
>
> **Step 2. Compute irreversibility rate (and cross-check via $T_0 \dot{S}_{\text{gen}}$).**
> $$\dot{I} = \dot{W}_{\text{rev,out}} - \dot{W}_{u,\text{out}} = 375.0\ \text{kW} - 180.0\ \text{kW} = 195.0\ \text{kW}$$
> *(Check: $\dot{Q}_L = 500 - 180 = 320\ \text{kW}$, $\dot{S}_{\text{gen}} = 320/300 - 500/1200 = 0.650\ \text{kW/K}$, and $\dot{I} = T_0\dot{S}_{\text{gen}} = 300(0.650) = 195.0\ \text{kW}$.)*
>
> > [!success] Answer
> > $\dot{W}_{\text{rev,out}} = 375\ \text{kW}$, $\dot{I} = 195\ \text{kW}$.

> [!example] Worked Example 23. Irreversibility of a cooling iron block (Çengel Example 8-4)
> A $500\text{-kg}$ iron block ($c_{\text{avg}} = 0.45\ \text{kJ}/(\text{kg}\cdot\text{K})$) initially at $200{}^\circ\text{C}$ cools to $27{}^\circ\text{C}$ in surrounding air at $T_0 = 27{}^\circ\text{C}$. Determine the reversible work and the irreversibility. *(Çengel Ch. 8, pp. 427–429)*
>
> **Basis.** Closed system with $W_u = 0$; $T_1 = 200 + 273 = 473\ \text{K}$, $T_0 = 27 + 273 = 300\ \text{K}$.
>
> **Step 1. Compute reversible work via imaginary Carnot engines operating down to $T_0$.**
> $$W_{\text{rev}} = \int_{T_0}^{T_1}\left(1 - \frac{T_0}{T}\right) m c_{\text{avg}}\,dT = m c_{\text{avg}}(T_1 - T_0) - m c_{\text{avg}} T_0 \ln\frac{T_1}{T_0}$$
> $$W_{\text{rev}} = (500\ \text{kg})\left(0.45\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)\left[(473 - 300)\ \text{K} - (300\ \text{K})\ln\left(\frac{473\ \text{K}}{300\ \text{K}}\right)\right] = 8191.4\ \text{kJ}$$
>
> **Step 2. Compute irreversibility ($W_u = 0$).**
> $$I = W_{\text{rev}} - W_u = 8191.4\ \text{kJ} - 0 = 8191.4\ \text{kJ}$$
>
> > [!success] Answer
> > $W_{\text{rev}} = I = 8191\ \text{kJ}$ (out of $Q = 38{,}925\ \text{kJ}$ transferred, $21\%$ could have produced work).

### 8.3 Second-Law efficiency ($\eta_{II}$)

First-Law thermal efficiency ($\eta_{\text{th}}$) and $\text{COP}$ ignore the maximum performance allowed by the Second Law. **Second-Law efficiency** $\eta_{II}$ measures how closely an actual process approaches reversible operation under the same conditions ($0 \le \eta_{II} \le 1$) *(Çengel Ch. 8, pp. 430–433)*:

$$\eta_{II} = \frac{\eta_{\text{th}}}{\eta_{\text{th,rev}}} \quad \text{(heat engines)} \qquad \eta_{II} = \frac{W_u}{W_{\text{rev}}} \quad \text{(work-producing)} \qquad \eta_{II} = \frac{W_{\text{rev}}}{W_u} \quad \text{(work-consuming)}$$

$$\eta_{II} = \frac{\text{COP}}{\text{COP}_{\text{rev}}} \quad \text{(refrigerators / heat pumps)} \qquad \eta_{II} = \frac{\text{Exergy recovered}}{\text{Exergy expended}} = 1 - \frac{X_{\text{destroyed}}}{X_{\text{expended}}} \quad \text{(general)}$$

For an **electric resistance heater** keeping a space at $T_H$ when outdoors is at $T_0$, First-Law efficiency is $100\%$ ($\text{COP} = 1$), while a reversible heat pump has $\text{COP}_{\text{HP,rev}} = T_H/(T_H - T_0)$, so *(Çengel Ch. 8, pp. 432–433)*:

$$\eta_{II,\text{electric heater}} = \frac{1}{\text{COP}_{\text{HP,rev}}} = 1 - \frac{T_0}{T_H}$$

> [!example] Worked Example 24. Second-Law efficiency of an electric resistance heater (Çengel Example 8-6)
> An electric resistance heater advertises $100\%$ efficiency while maintaining an indoor room at $21{}^\circ\text{C}$ when the outdoor temperature is $10{}^\circ\text{C}$. Determine its Second-Law efficiency. *(Çengel Ch. 8, pp. 432–433)*
>
> **Basis.** $\text{COP}_{\text{actual}} = 1.0$ (1 unit heat per unit electrical work); $T_H = 21 + 273 = 294\ \text{K}$, $T_0 = T_L = 10 + 273 = 283\ \text{K}$.
>
> **Step 1. Compute reversible heat-pump COP between $T_L$ and $T_H$.**
> $$\text{COP}_{\text{HP,rev}} = \frac{1}{1 - T_L/T_H} = \frac{1}{1 - 283\ \text{K}/294\ \text{K}} = 26.73$$
>
> **Step 2. Evaluate Second-Law efficiency.**
> $$\eta_{II} = \frac{\text{COP}}{\text{COP}_{\text{HP,rev}}} = \frac{1.0}{26.73} = 0.0374 \text{ (or } 3.74\%)$$
> *(Check: $1 - T_0/T_H = 1 - 283/294 = 0.0374 = 3.74\%$.)*
>
> > [!success] Answer
> > $\eta_{II} = 3.7\%$ ($96.3\%$ of the electrical exergy is destroyed in converting high-grade work to low-temperature heat).

### 8.4 Nonflow exergy ($\phi$) and flow exergy ($\psi$)

When a closed system or fluid stream changes between two arbitrary states (neither necessarily the dead state), reversible work equals the **decrease in exergy** between states 1 and 2 *(Çengel Ch. 8, pp. 434–438)*:

1. **Closed-system (nonflow) exergy ($\phi$):**
   $$\phi = (u - u_0) + P_0(v - v_0) - T_0(s - s_0) + \frac{V^2}{2} + gz \qquad \Delta\phi = (u_2 - u_1) + P_0(v_2 - v_1) - T_0(s_2 - s_1) + \Delta\text{ke} + \Delta\text{pe}$$
2. **Open-system (flow or stream) exergy ($\psi = \phi + (P - P_0)v$):**
   $$\psi = (h - h_0) - T_0(s - s_0) + \frac{V^2}{2} + gz \qquad \Delta\psi = (h_2 - h_1) - T_0(s_2 - s_1) + \Delta\text{ke} + \Delta\text{pe}$$

> [!tip] Quick fact
> Closed-system exergy $\phi$ is always $\ge 0$ (even a cold vacuum has positive work potential because atmospheric pressure or ambient heat can do work). Flow exergy $\psi$, by contrast, can be negative when $P < P_0$. Reversible steady-flow work between two states is simply $w_{\text{rev,out}} = \psi_1 - \psi_2$ (or $w_{\text{rev,in}} = \psi_2 - \psi_1$). *(Çengel Ch. 8, pp. 435–438)*

> [!example] Worked Example 25. Nonflow exergy of compressed air in a rigid tank (Çengel Example 8-7)
> A $200\text{-m}^3$ rigid tank contains compressed air at $1\ \text{MPa}$ and $300\ \text{K}$. Determine the maximum useful work obtainable if the environment is at $100\ \text{kPa}$ and $300\ \text{K}$. *(Çengel Ch. 8, p. 437)*
>
> **Basis.** Closed system of ideal-gas air ($R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$); $T_1 = T_0 = 300\ \text{K}$, so $u_1 = u_0$; $\text{ke} = \text{pe} = 0$.
>
> **Step 1. Compute air mass in the tank.**
> $$m_1 = \frac{P_1 V}{R T_1} = \frac{(1000\ \text{kPa})(200\ \text{m}^3)}{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(300\ \text{K})} = 2322.9\ \text{kg}$$
>
> **Step 2. Evaluate specific nonflow exergy $\phi_1$ (with $u_1 - u_0 = 0$ and $T_1 = T_0$).**
> $$P_0(v_1 - v_0) = P_0\left(\frac{R T_0}{P_1} - \frac{R T_0}{P_0}\right) = R T_0\left(\frac{P_0}{P_1} - 1\right)$$
> $$T_0(s_1 - s_0) = T_0\left(c_p\ln\frac{T_1}{T_0} - R\ln\frac{P_1}{P_0}\right) = -R T_0\ln\frac{P_1}{P_0}$$
> $$\phi_1 = R T_0\left(\ln\frac{P_1}{P_0} + \frac{P_0}{P_1} - 1\right) = (0.287)(300)\left(\ln\frac{1000}{100} + \frac{100}{1000} - 1\right) = 120.76\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 3. Multiply by mass for total exergy $X_1$.**
> $$X_1 = m_1 \phi_1 = (2322.9\ \text{kg})(120.76\ \text{kJ/kg}) = 280{,}517\ \text{kJ} \approx 281\ \text{MJ}$$
>
> > [!success] Answer
> > $W_{\text{max,useful}} = X_1 = 281\ \text{MJ}$.

> [!example] Worked Example 26. Minimum compression work from flow exergy change (Çengel Example 8-8)
> Refrigerant-134a is steadily compressed from $0.14\ \text{MPa}$ and $-10{}^\circ\text{C}$ to $0.8\ \text{MPa}$ and $50{}^\circ\text{C}$ in an environment at $20{}^\circ\text{C}$ ($293\ \text{K}$) and $95\ \text{kPa}$. Find the flow exergy change $\Delta\psi$ and minimum compression work input per kilogram. *(Çengel Ch. 8, p. 438)*
>
> **Basis.** Steady-flow control volume ($\Delta\text{ke} = \Delta\text{pe} = 0$); Table A-13 values ($h_1 = 246.37\ \text{kJ/kg}$, $s_1 = 0.9724\ \text{kJ}/(\text{kg}\cdot\text{K})$; $h_2 = 286.71\ \text{kJ/kg}$, $s_2 = 0.9803\ \text{kJ}/(\text{kg}\cdot\text{K})$).
>
> **Step 1. Compute flow exergy change $\Delta\psi = \psi_2 - \psi_1$.**
> $$\Delta\psi = (h_2 - h_1) - T_0(s_2 - s_1)$$
> $$\Delta\psi = (286.71 - 246.37)\ \frac{\text{kJ}}{\text{kg}} - (293\ \text{K})\left[(0.9803 - 0.9724)\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right] = 40.34 - 2.31 = 38.03\ \frac{\text{kJ}}{\text{kg}}$$
>
> **Step 2. Equate to minimum steady-flow work input.**
> $$w_{\text{in,min}} = \Delta\psi = 38.0\ \frac{\text{kJ}}{\text{kg}}$$
>
> > [!success] Answer
> > $\Delta\psi = w_{\text{in,min}} = 38.0\ \text{kJ/kg}$.

---

## 9. Self-checks

> [!question]- 1. A piston–cylinder device undergoes an adiabatic process during which the gas entropy stays constant ($s_2 = s_1$). Must the process be internally reversible?
> > [!success]- Answer
> > Yes, if it is truly adiabatic ($Q = 0$). From $\Delta S = \int (\delta Q/T) + S_{\text{gen}}$, setting $\delta Q = 0$ and $\Delta S = 0$ forces $S_{\text{gen}} = 0$, which means internally reversible. However, if a *non-adiabatic* process rejects just enough heat to cancel internal entropy generation ($\int \delta Q/T = -S_{\text{gen}}$), then $s_2 = s_1$ can occur in an irreversible process.

> [!question]- 2. On a $T$–$s$ diagram for water, what does the area under a real (irreversible) heating curve represent?
> > [!success]- Answer
> > Nothing physical. The relation $q_{\text{int rev}} = \int T\,ds$ holds **only** for internally reversible processes. For an irreversible process, $\delta Q < T\,dS$, so the area under the curve on a $T$–$s$ diagram exceeds the actual heat transfer by $T\,\delta s_{\text{gen}}$.

> [!question]- 3. An inventor claims an adiabatic compressor takes in air at $100\ \text{kPa}, 300\ \text{K}$ and discharges it at $500\ \text{kPa}, 420\ \text{K}$. Using $c_p = 1.005\ \text{kJ}/(\text{kg}\cdot\text{K})$ and $R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$, check whether this is possible.
> > [!success]- Answer
> > Impossible. For a single-stream adiabatic steady-flow device, $\Delta s = s_{\text{gen}} = 1.005\ln(420/300) - 0.287\ln(500/100) = 0.338 - 0.462 = -0.124\ \text{kJ}/(\text{kg}\cdot\text{K}) < 0$, which violates the Increase of Entropy Principle (an adiabatic compressor must discharge at or above $T_{2s} = 300(5)^{0.2857} = 475.1\ \text{K}$).

> [!question]- 4. Why does a constant-volume curve slope more steeply than a constant-pressure curve on a $T$–$s$ diagram of an ideal gas?
> > [!success]- Answer
> > From $T\,ds = du + P\,dv$ at constant $v$, $(\partial T/\partial s)_v = T/c_v$. From $T\,ds = dh - v\,dP$ at constant $P$, $(\partial T/\partial s)_P = T/c_p$. Because $c_p = c_v + R > c_v$, $T/c_v > T/c_p$ at every temperature $T$.

> [!question]- 5. A steady adiabatic throttling valve drops steam pressure from $4\ \text{MPa}$ to $1\ \text{MPa}$ while doing zero shaft work. Does exergy stay constant?
> > [!success]- Answer
> > No. Enthalpy stays constant ($h_2 = h_1$), so energy is conserved, but entropy increases ($s_2 > s_1$). By $\Delta\psi = (h_2 - h_1) - T_0(s_2 - s_1) = -T_0 s_{\text{gen}} < 0$, flow exergy decreases by $T_0 s_{\text{gen}}$, which is the work potential permanently destroyed.

> [!question]- 6. Which has a higher Second-Law efficiency: a heat engine with $\eta_{\text{th}} = 30\%$ operating between $600\ \text{K}$ and $300\ \text{K}$, or one with $\eta_{\text{th}} = 30\%$ operating between $1000\ \text{K}$ and $300\ \text{K}$?
> > [!success]- Answer
> > The $600\ \text{K}/300\ \text{K}$ engine. Its Carnot limit is $1 - 300/600 = 50\%$, so $\eta_{II} = 0.30/0.50 = 60\%$. The $1000\ \text{K}/300\ \text{K}$ engine has a $70\%$ Carnot limit, so it achieves only $\eta_{II} = 0.30/0.70 = 42.9\%$.

> [!question]- 7. Can the nonflow exergy $\phi$ of a rigid tank of ice at $-20{}^\circ\text{C}$ and $101.325\ \text{kPa}$ be positive in a $25{}^\circ\text{C}$ room?
> > [!success]- Answer
> > Yes. Nonflow exergy is always $\ge 0$ for any state away from the dead state $(T_0, P_0)$. A reversible heat engine can absorb heat from the $25{}^\circ\text{C}$ room and reject heat to the $-20{}^\circ\text{C}$ ice to produce positive useful work until the ice warms to $25{}^\circ\text{C}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Pure substance & wet-steam entropy lookups
- **Spot it:** Steam or refrigerant given at $(P, s)$ or $(T, s)$, or "expands isentropically in a turbine/nozzle," asked for quality $x$, enthalpy $h$, or work $w$.
- **3-Minute Steps:**
  1. Read $s_1$ (and $h_1$) from the initial table.
  2. Set $s_{2s} = s_1$, look up $s_f$ and $s_g$ at $P_2$ (or $T_2$):
     - If $s_f < s_{2s} < s_g$: wet mixture $\implies x_{2s} = \dfrac{s_{2s} - s_f}{s_{fg}}$, then $h_{2s} = h_f + x_{2s} h_{fg}$.
     - If $s_{2s} > s_g$: superheated $\implies$ interpolate on $s$ in the superheated table at $P_2$.
  3. Compute work: $w_s = h_1 - h_{2s}$ (turbine) or $w_s = h_{2s} - h_1$ (compressor).
- **Traps & conventions:** Never plug $s > s_g$ into $x = (s - s_f)/s_{fg}$ ($x$ cannot exceed $1.0$). For a compressed liquid without Table A-7, approximate $s \approx s_{f @ T}$ (at **temperature**, never at $P$).
- **Sanity check:** An isentropic turbine drop always lands at lower $h$ and lower $T$; for compressed liquid, $s < s_{f @ P}$.

### Pattern 2: Ideal-gas entropy change & isentropic relations
- **Spot it:** Air, helium, nitrogen, or "a perfect gas with $R$ and $k$," asked for $\Delta S$ between two states or final $T_2, P_2$ after reversible adiabatic expansion/compression.
- **3-Minute Steps:**
  1. Convert $T_1, T_2$ to **Kelvin** ($+273$ or $+273.15$) or **Rankine** ($+460$) and pressures to **absolute**.
  2. If finding $\Delta S$ with constant $c_p, c_v$: pick the formula matching givens: $\Delta S = m c_v \ln(T_2/T_1) + m R \ln(V_2/V_1)$ or $m c_p \ln(T_2/T_1) - m R \ln(P_2/P_1)$. (Use Table A-17 $s^\circ$ only when air tables are supplied or $\Delta T$ is huge.)
  3. If isentropic ($s_2 = s_1$): use $T_2/T_1 = (P_2/P_1)^{(k-1)/k} = (V_1/V_2)^{k-1}$ or $P_2/P_1 = (V_1/V_2)^k$.
- **Traps & conventions:** Never drop the pressure/volume term $-R\ln(P_2/P_1)$ on general or isothermal processes; never mix ${}^\circ\text{C}$ or ${}^\circ\text{F}$ inside $\ln(T_2/T_1)$ or $(T_2/T_1)^{k/(k-1)}$.
- **Sanity check:** Isentropic compression always raises both $P$ and $T$; isothermal compression lowers entropy ($\Delta s = -R\ln(P_2/P_1) < 0$).

### Pattern 3: Entropy generation in mixing and finite-$\Delta T$ heat transfer
- **Spot it:** Hot metal block dropped in water/lake, two reservoirs transferring heat $Q$, or two streams mixing in a chamber/heat exchanger, asked for $S_{\text{gen}}$ or $\Delta S_{\text{total}}$.
- **3-Minute Steps:**
  1. If final equilibrium temperature $T_f$ is unknown (block + water), solve energy conservation first: $m_1 c_1 (T_1 - T_f) = m_2 c_2 (T_f - T_2)$.
  2. Compute each body's $\Delta S$ separately: $\Delta S_{\text{solid/liq}} = m c \ln(T_f/T_i)$ (absolute $T$!), $\Delta S_{\text{reservoir}} = Q_{\text{into res}} / T_{\text{res}}$.
  3. Sum: $S_{\text{gen}} = \sum \Delta S_i$.
- **Traps & conventions:** Heat leaving a hot reservoir gives $Q < 0 \implies \Delta S < 0$; heat entering a cold sink gives $Q > 0 \implies \Delta S > 0$. Always check units ($\text{kJ/K}$ vs. $\text{kW/K}$ vs. $\text{Btu}/{}^\circ\text{R}$).
- **Sanity check:** $S_{\text{gen}}$ must always be **$\ge 0$** (if negative, a sign on $Q$ or a $T_2/T_1$ ratio is inverted).

### Pattern 4: Isentropic efficiencies of steady-flow devices
- **Spot it:** Given $\eta_T, \eta_C, \eta_P,$ or $\eta_N$ (or both $h_{2a}$ and $h_{2s}$), asked for actual exit temperature/enthalpy or actual power.
- **3-Minute Steps:**
  1. Find the **isentropic** exit state $2s$ first ($s_{2s} = s_1 \implies h_{2s}$ or $T_{2s}$).
  2. Apply the correct efficiency orientation:
     - Work/KE **output** (turbine, nozzle): $\eta = \dfrac{h_1 - h_{2a}}{h_1 - h_{2s}} \implies h_{2a} = h_1 - \eta(h_1 - h_{2s})$.
     - Work **input** (compressor, pump): $\eta = \dfrac{h_{2s} - h_1}{h_{2a} - h_1} \implies h_{2a} = h_1 + \dfrac{h_{2s} - h_1}{\eta}$.
  3. Use **$h_{2a}$** (never $h_{2s}$) for actual power: $\dot{W}_a = \dot{m}|h_1 - h_{2a}|$.
- **Traps & conventions:** Never flip numerator/denominator on a compressor ($\eta_C$ is $w_s/w_a$, not $w_a/w_s$). For a nozzle, $\eta_N = V_{2a}^2 / V_{2s}^2$ (velocities squared, so $V_{2a} = \sqrt{\eta_N}\,V_{2s}$).
- **Sanity check:** Irreversibilities always push actual exit enthalpy higher than isentropic ($h_{2a} > h_{2s}$) in both turbines and compressors.

### Pattern 5: Multistage compression & minimum compressor work
- **Spot it:** Multi-stage air/gas compressor with perfect intercooling, asked for optimum interstage pressure $P_x$ or minimum work.
- **3-Minute Steps:**
  1. Two stages: $P_x = \sqrt{P_1 P_2}$ (absolute pressures!). For $N$ stages: $r_p = (P_2/P_1)^{1/N}$.
  2. Total work for $N$ equal stages with intercooling back to $T_1$: $w_{\text{total}} = N \cdot \dfrac{n R T_1}{n - 1}\left[r_p^{(n-1)/n} - 1\right]$.
- **Traps & conventions:** Convert $P_1, P_2$ to **absolute** before taking $\sqrt{P_1 P_2}$; match $n$ (polytropic) vs. $k$ (isentropic).
- **Sanity check:** Work ordering from smallest to largest between fixed $(P_1, P_2)$: Isothermal $<$ 2-stage intercooled $<$ 1-stage polytropic ($1 < n < k$) $<$ 1-stage isentropic ($k$).

### Pattern 6: Irreversibility ($I = T_0 S_{\text{gen}}$) and Second-Law efficiency ($\eta_{II}$)
- **Spot it:** Keywords *dead state*, *availability*, *exergy*, *reversible power*, *irreversibility*, *lost work*, or *second-law efficiency*.
- **3-Minute Steps:**
  1. Set $T_0$ in **Kelvin** or **Rankine** (default $25{}^\circ\text{C} = 298.15\ \text{K}$ or $77{}^\circ\text{F} = 537{}^\circ\text{R}$ if unstated).
  2. For a heat engine: $\dot{W}_{\text{rev}} = (1 - T_0/T_H)\dot{Q}_{\text{in}}$, $\dot{I} = \dot{W}_{\text{rev}} - \dot{W}_u$, and $\eta_{II} = \eta_{\text{th}}/\eta_{\text{th,rev}} = \dot{W}_u/\dot{W}_{\text{rev}}$.
  3. For any process where $S_{\text{gen}}$ is known: $I = X_{\text{destroyed}} = T_0 S_{\text{gen}}$.
  4. For a stream: $\Delta\psi = (h_2 - h_1) - T_0(s_2 - s_1) + \Delta\text{ke} + \Delta\text{pe}$.
- **Traps & conventions:** Confusing heat rejected to the sink ($Q_L$) with irreversibility $I$—only the *lost work potential* ($W_{\text{rev}} - W_u$) is irreversibility. Resistance heaters have $\eta_{\text{I}} = 100\%$ ($\text{COP}=1$) but $\eta_{II} = 1 - T_0/T_H \approx 4\text{–}6\%$.
- **Sanity check:** $\eta_{II}$ always sits between $0\%$ and $100\%$; $I \ge 0$ always.

---

## Appendix A. Formula sheet

| Group | Relation | Symbols & Units (SI / English) |
|---|---|---|
| **Clausius & entropy def.** | $\oint \dfrac{\delta Q}{T} \le 0$, $\quad dS = \left(\dfrac{\delta Q}{T}\right)_{\text{int rev}}$, $\quad \Delta S_{\text{isothermal}} = \dfrac{Q}{T_0}$ | $T$ abs. ($\text{K}$ / ${}^\circ\text{R}$), $S$ ($\text{kJ/K}$ / $\text{Btu}/{}^\circ\text{R}$), $s$ ($\text{kJ}/(\text{kg}\cdot\text{K})$ / $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$) |
| **Increase of entropy** | $S_{\text{gen}} = \Delta S_{\text{total}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$ | $S_{\text{gen}} > 0$ irrev., $= 0$ rev., $< 0$ impossible |
| **Pure substances** | $s = s_f + x\,s_{fg}$, $\quad x = \dfrac{s - s_f}{s_{fg}}$, $\quad s_{\text{comp liq}} \approx s_{f @ T}$ | $s_f, s_g, s_{fg}$ from steam/refrigerant tables |
| **Microscopic & Third Law** | $S = k \ln W$, $\quad S_{\text{perfect crystal}}(T \to 0\ \text{K}) = 0$ | $k = 1.3806 \times 10^{-23}\ \text{J/K}$, $W$ = microstates |
| **$T\,ds$ (Gibbs) relations** | $T\,ds = du + P\,dv$, $\quad T\,ds = dh - v\,dP$ | Valid for all processes (rev./irrev.), closed & open |
| **Incompressible solids/liq.** | $\Delta s = c_{\text{avg}}\ln\dfrac{T_2}{T_1}$ ($\Delta s = 0 \implies T_2 = T_1$) | $c_{\text{avg}}$ ($\text{kJ}/(\text{kg}\cdot\text{K})$), $T_1, T_2$ abs. |
| **Ideal gas ($\Delta s$, const $c$)** | $\Delta s = c_v \ln\dfrac{T_2}{T_1} + R \ln\dfrac{v_2}{v_1} = c_p \ln\dfrac{T_2}{T_1} - R \ln\dfrac{P_2}{P_1}$ | $c_v, c_p, R$ in $\text{kJ}/(\text{kg}\cdot\text{K})$ or $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ |
| **Ideal gas ($\Delta s$, var $c_p$)** | $\Delta s = s^\circ_2 - s^\circ_1 - R\ln\dfrac{P_2}{P_1}$ | $s^\circ(T)$ from Table A-17 ($\text{kJ}/(\text{kg}\cdot\text{K})$) |
| **Ideal gas isentropic** | $\dfrac{T_2}{T_1} = \left(\dfrac{v_1}{v_2}\right)^{k-1} = \left(\dfrac{P_2}{P_1}\right)^{(k-1)/k}$, $\quad \dfrac{P_2}{P_1} = \dfrac{P_{r2}}{P_{r1}}$, $\quad \dfrac{v_2}{v_1} = \dfrac{v_{r2}}{v_{r1}}$ | $k = c_p/c_v$; $P_r, v_r$ dimensionless (Table A-17) |
| **Reversible steady work** | $w_{\text{rev}} = -\int_1^2 v\,dP - \Delta\text{ke} - \Delta\text{pe}$, $\quad w_{\text{pump,rev}} = v(P_2 - P_1)$ | $v$ ($\text{m}^3/\text{kg}$), $P$ ($\text{kPa}$) $\implies \text{kJ/kg}$ |
| **Compressor work & staging** | $w_{\text{comp,in}} = \dfrac{nRT_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{(n-1)/n} - 1\right]$, $\quad w_{\text{iso}} = RT\ln\dfrac{P_2}{P_1}$, $\quad P_x = \sqrt{P_1 P_2}$ | $n = k$ (isentropic), $1 < n < k$ (polytropic) |
| **Isentropic efficiencies** | $\eta_T = \dfrac{h_1 - h_{2a}}{h_1 - h_{2s}}$, $\quad \eta_C = \dfrac{h_{2s} - h_1}{h_{2a} - h_1}$, $\quad \eta_P = \dfrac{v(P_2 - P_1)}{h_{2a} - h_1}$, $\quad \eta_N = \dfrac{V_{2a}^2}{V_{2s}^2}$ | Subscript $2s$: isentropic; $2a$: actual at same $P_2$ |
| **Entropy balance** | $\sum\dfrac{Q_k}{T_k} + S_{\text{gen}} = \Delta S_{\text{sys}}$ (closed); $\quad \dot{S}_{\text{gen}} = \sum\dot{m}_e s_e - \sum\dot{m}_i s_i - \sum\dfrac{\dot{Q}_k}{T_k}$ (steady CV) | Work carries zero entropy ($S_{\text{work}} = 0$) |
| **Exergy & irreversibility** | $\phi = (u-u_0)+P_0(v-v_0)-T_0(s-s_0)+\text{ke}+\text{pe}$, $\quad \psi = (h-h_0)-T_0(s-s_0)+\text{ke}+\text{pe}$ | Dead state $(T_0, P_0)$ default $25{}^\circ\text{C}, 101.325\ \text{kPa}$ |
| **Gouy–Stodola & $\eta_{II}$** | $I = X_{\text{destroyed}} = W_{\text{rev}} - W_u = T_0 S_{\text{gen}}$, $\quad \eta_{II} = \dfrac{\eta_{\text{th}}}{\eta_{\text{th,rev}}} = \dfrac{W_u}{W_{\text{rev}}} = \dfrac{\text{COP}}{\text{COP}_{\text{rev}}}$ | $X_{\text{heat}} = \left(1 - \dfrac{T_0}{T}\right)Q$; heater $\eta_{II} = 1 - \dfrac{T_0}{T_H}$ |

---

## Appendix B. Board traps

1. **Treating "adiabatic" as "isentropic":** Adiabatic means $Q = 0$ only. An adiabatic throttling valve or adiabatic turbine with friction generates entropy ($s_2 > s_1$). Isentropic requires **both** adiabatic and internally reversible.
2. **Evaluating $\int \delta Q / T$ along an irreversible path for $\Delta S$:** Only $\int (\delta Q/T)_{\text{int rev}}$ equals $\Delta S$. For any irreversible process, $\Delta S > \int \delta Q/T$ by $S_{\text{gen}}$.
3. **Thinking $\Delta S_{\text{sys}}$ cannot be negative:** Cooling a closed system lowers its entropy ($\Delta S_{\text{sys}} < 0$); only the **total** entropy generation $S_{\text{gen}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}}$ must stay $\ge 0$.
4. **Using the one-term formula $\Delta S = m c \ln(T_2/T_1)$ for general gas processes:** That shortcut works only for solids/liquids, isometric ($c_v$), or isobaric ($c_p$) ideal-gas processes. General ideal-gas paths require the second $R\ln(V_2/V_1)$ or $-R\ln(P_2/P_1)$ term.
5. **Plugging ${}^\circ\text{C}$ or ${}^\circ\text{F}$ into $Q/T$, $\ln(T_2/T_1)$, or $T_2/T_1 = (P_2/P_1)^{(k-1)/k}$:** Temperature ratios and entropy denominators always require absolute $\text{K}$ or ${}^\circ\text{R}$.
6. **Using $x = (s - s_f)/s_{fg}$ when $s > s_g$:** Always compare $s$ to $s_g$ at $P_2$ first; if $s > s_g$, the exit is superheated and requires Table A-6 interpolation, not a quality above $1.0$.
7. **Approximating compressed-liquid entropy at $P$ instead of $T$:** Compressed-liquid properties depend strongly on temperature and weakly on pressure, so $s(P, T) \approx s_{f @ T}$, never $s_{f @ P}$.
8. **Confusing $P_r$ with reduced pressure $P_R = P/P_{\text{cr}}$:** Table A-17 $P_r$ is the isentropic relative pressure $\exp(s^\circ/R)$ for air; it applies **only** when $s_2 = s_1$.
9. **Inverting the compressor isentropic efficiency ratio:** For a turbine, $\eta_T = w_a / w_s$; for a compressor or pump, $\eta_C = w_s / w_a$ because actual work input $w_a$ exceeds isentropic work $w_s$.
10. **Using $h_{2s}$ instead of $h_{2a}$ for actual power or downstream states:** Isentropic enthalpy $h_{2s}$ is a reference target; actual shaft power and exhaust temperature always come from $h_{2a}$.
11. **Forgetting to square velocities in nozzle efficiency:** $\eta_N$ is a **kinetic-energy** ratio $(V_{2a}^2/2)/(V_{2s}^2/2)$, so $V_{2a} = \sqrt{\eta_N}\,V_{2s}$, not $\eta_N V_{2s}$.
12. **Assuming work carries entropy:** Work is organized energy transfer ($S_{\text{work}} = 0$); only heat ($\dot{Q}/T$) and mass ($\dot{m}s$) transport entropy across a control surface.
13. **Misreading the Third Law temperature as $0{}^\circ\text{F}$ or $0{}^\circ\text{C}$:** Zero entropy for a perfect crystal occurs at **absolute zero** ($0\ \text{K}$ or $0{}^\circ\text{R}$), never $0{}^\circ\text{F}$ or $0{}^\circ\text{C}$.
14. **Confusing waste heat $Q_L$ with irreversibility $I$:** Even a reversible Carnot engine must reject $Q_L = (T_0/T_H)Q_H$ to the sink; irreversibility is only the **lost work potential** $I = W_{\text{rev}} - W_u = T_0 S_{\text{gen}}$.

---

## Appendix C. Source index

### Çengel & Boles (2015), *Thermodynamics: An Engineering Approach*, 8th ed.

| Chapter & Section | Book pp. (PDF pp.) | Topic | Mapped to pack section |
|---|---|---|---|
| Ch. 7 §7-1 | 329–334 (356–361) | Clausius inequality, entropy definition, isothermal $\Delta S$, Ex. 7-1 | Section 1.1–1.2 (Worked Example 1) |
| Ch. 7 §7-2 | 334–337 (361–364) | Increase of entropy principle, $S_{\text{gen}}$, Ex. 7-2 | Section 1.3 (Worked Example 2) |
| Ch. 7 §7-3 | 337–340 (364–367) | Pure-substance entropy, quality, compressed liquid, Ex. 7-3, 7-4 | Section 2.1 (Worked Examples 3, 4) |
| Ch. 7 §7-4 | 340–342 (367–369) | Isentropic processes, Ex. 7-5 | Section 2.2 (Worked Example 5) |
| Ch. 7 §7-5 | 342–344 (369–371) | $T$–$s$ and $h$–$s$ (Mollier) diagrams, Ex. 7-6 | Section 2.3 (Worked Example 6) |
| Ch. 7 §7-6 | 344–347 (371–374) | Microscopic entropy ($S = k \ln W$), Third Law | Section 3.1–3.2 |
| Ch. 7 §7-7 | 347–349 (374–376) | First and second $T\,ds$ (Gibbs) relations | Section 3.3 |
| Ch. 7 §7-8 | 349–351 (376–378) | Entropy change of liquids and solids, Ex. 7-7 | Section 4.1 (Worked Example 7; Ex. 7-8 omitted, plant economics) |
| Ch. 7 §7-9 | 352–359 (379–386) | Ideal-gas $\Delta s$, $s^\circ$, $P_r, v_r$, Ex. 7-9, 7-10, 7-11 | Sections 4.2–4.4 (Worked Examples 8–10) |
| Ch. 7 §7-10 | 359–363 (386–390) | Reversible steady-flow work, Ex. 7-12 | Section 5.1 (Worked Example 11) |
| Ch. 7 §7-11 | 363–366 (390–393) | Minimizing compressor work, intercooling, Ex. 7-13 | Section 5.2 (Worked Example 12) |
| Ch. 7 §7-12 | 367–373 (394–400) | Isentropic efficiencies of turbines, compressors, pumps, nozzles, Ex. 7-14–7-16 | Section 6 (Worked Examples 13–15) |
| Ch. 7 §7-13 | 373–385 (400–412) | Entropy balance for closed systems & control volumes, Ex. 7-17–7-21 | Section 7 (Worked Examples 16–20) |
| Ch. 7 Special Topic, Summary, Problems | 386–420 (413–447) | Compressed air cost reduction & chapter review problems | Cross-referenced in Solving Guide; cost problems reserved for Plant Engineering |
| Ch. 8 §8-1 | 421–425 (448–452) | Dead state, exergy of KE/PE and heat, Ex. 8-1, 8-2 | Section 8.1 (Worked Example 21; Ex. 8-1 wind turbine in [[Power Plant Engineering Overview]]) |
| Ch. 8 §8-2 | 425–430 (452–457) | Surroundings work, reversible work, irreversibility, Ex. 8-3, 8-4, 8-5 | Section 8.2 (Worked Examples 22, 23) |
| Ch. 8 §8-3 | 430–433 (457–460) | Second-Law efficiency $\eta_{II}$, Ex. 8-6 | Section 8.3 (Worked Example 24) |
| Ch. 8 §8-4 | 433–438 (460–465) | Nonflow exergy $\phi$ & flow exergy $\psi$, Ex. 8-7, 8-8 | Section 8.4 (Worked Examples 25, 26) |
| Ch. 8 §8-5 to §8-7 | 438–443 (465–470) | Exergy transfer, decrease of exergy principle, $X_{\text{destroyed}} = T_0 S_{\text{gen}}$ | Sections 8.1–8.2 |
| App. 1–2 Tables | 899–960 (926–987) | Tables A-2b, A-4, A-5, A-6, A-12, A-13, A-17, A-4E, A-6E | Sections 2–7 Worked Examples |

### Capote & Mandawe and Agulan (carried over from prior course note)

| Source & page/slide | Topic | Mapped to pack section |
|---|---|---|
| Capote & Mandawe, pp. 3–5 | Entropy definition, $dS = dQ/T$, Third Law wording | Sections 1.1, 3.1, 3.2 |
| Capote & Mandawe, pp. 8, 10–16, 21–25 | Ideal-gas & vapor process $\Delta S$ formulas, throttling | Sections 4.2, 7.2 |
| Agulan, ME 414 L1.0, slide 27 | Increase-of-entropy principle, Third Law general statement | Sections 1.3, 3.2 |

[^ds-typo]: Capote & Mandawe (p. 11) contains a misprint $dS = dQ/dT$; the correct relation, printed elsewhere in the same chapter (p. 3) and used in all examples, is $dS = (\delta Q/T)_{\text{int rev}}$.

[^isolated]: Agulan (L1.0, slide 27) states that "the entropy of any isolated system always increases." Including the reversible limiting case makes the statement exact: the entropy of an isolated system **never decreases** ($\Delta S_{\text{isolated}} \ge 0$).

[^adiabatic-trap]: Capote & Mandawe (pp. 13, 23) initially define an adiabatic/isentropic process as both constant-entropy and no-heat-transfer, then treat throttling ($Q = 0, \Delta s > 0$) on the following page. Keeping "adiabatic" ($Q = 0$) distinct from "isentropic" ($s_2 = s_1$) resolves the contradiction.

[^one-term-entropy]: Capote & Mandawe (p. 8) present $\Delta S = m C \ln(T_2/T_1)$ without naming the constant-volume or constant-pressure restriction. It applies only when $V = C$ ($C = c_v$) or $P = C$ ($C = c_p$); general processes require the two-term ideal-gas formulas in Section 4.2.
