---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Ideal gases & processes"
subtopic:
  - "Gas laws & equation of state"
  - "Gas property calculations"
  - "Gas mixtures"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Equation of state and ideal gas law
  - Universal and characteristic gas constants
  - Boyle's, Charles', Gay-Lussac's, and combined gas laws
  - Avogadro's law and molar mass
  - Ideal-gas internal energy, enthalpy, and specific heats
  - Mayer's relation and specific heat ratio
  - Compressibility factor and Principle of Corresponding States
  - Generalized compressibility chart and pseudo-reduced volume
  - Van der Waals, Redlich-Kwong, Beattie-Bridgeman, BWR, and Virial equations of state
  - Mass and mole fractions in gas mixtures
  - Dalton's law of additive pressures and Amagat's law of additive volumes
  - Apparent molar mass, mixture gas constant, and mixture specific heats
sources:
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 3 §3-6 to §3-8 (pp. 135-146; PDF pp. 162-173)"
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 4 §4-4 (pp. 176-183; PDF pp. 203-210)"
  - "Çengel and Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 13 §13-1 to §13-3 (pp. 687-701; PDF pp. 714-728)"
  - "Capote and Mandawe, Power Plant Engineering Reviewer (pp. 6-8, 17, carried over from prior course note)"
tags:
  - Ideal-gases-and-processes
  - Gas-laws-and-equation-of-state
  - Gas-property-calculations
  - Gas-mixtures
needs:
  - "[[Properties of Pure Compressible Substances]]"
---

# Equations of State; Ideal and Real Gases

> [!abstract] Overview
> - **Section 1** develops the ideal-gas equation of state ($Pv = RT$, $PV = mRT = N R_u T$), universal vs. characteristic gas constants, molar mass, Boyle's, Charles', Gay-Lussac's, and Avogadro's laws, and the region where real gases follow ideal-gas behavior (Worked Examples 1 and 2).
> - **Section 2** covers ideal-gas internal energy $u(T)$, enthalpy $h(T)$, constant-volume and constant-pressure specific heats ($c_v, c_p$), Mayer's relation ($c_p - c_v = R$), specific heat ratio $k$, and the three ways to evaluate $\Delta u$ and $\Delta h$ (Worked Examples 3 and 4).
> - **Section 3** introduces real-gas deviations via the compressibility factor $Z = Pv/RT$, reduced properties ($P_R, T_R$), the Principle of Corresponding States, generalized compressibility charts, and pseudo-reduced specific volume $v_R$ (Worked Examples 5 and 6).
> - **Section 4** compares multi-constant real-gas equations of state: Van der Waals, Redlich-Kwong, Beattie-Bridgeman, Benedict-Webb-Rubin, and Virial (Worked Example 7).
> - **Section 5** extends state and property relations to nonreacting gas mixtures: gravimetric vs. molar/volumetric analysis, apparent molar mass $M_m$, mixture gas constant $R_m$, Dalton's and Amagat's laws, Kay's rule, mixture specific heats, and entropy of mixing (Worked Examples 8, 9, and 10).
> - **Section 6** provides seven self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and **Appendices A–C**. Non-flow work and the five closed-system ideal-gas processes live in [[Energy, Work, Heat, and the First Law for Closed Systems]]; mixed board drills on gas processes live in [[Thermodynamic Properties and Processes of Gases and Vapors]].

**Sources.** Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (McGraw-Hill, 2015), Chapter 3 §3-6 to §3-8 (pp. 135–146; PDF pp. 162–173), Chapter 4 §4-4 (pp. 176–183; PDF pp. 203–210), and Chapter 13 §13-1 to §13-3 (pp. 687–701; PDF pp. 714–728); Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer* (pp. 6–8, 17, carried over from the prior course note).

**How to read this pack.** Sections 1 and 2 supply the daily working tools of gas thermodynamics: the ideal-gas law, gas constants, and specific-heat relations. Sections 3 and 4 explain when that model breaks down near the vapor dome or at high pressure, and how to correct it. Section 5 applies those same laws to gas mixtures, where confusing mass fractions with mole fractions causes most exam errors.

**Assumed background.** Pressure scales (absolute, gauge, vacuum) and density from [[Introduction, Systems, and Basic Concepts]], absolute temperature scales ($\text{K}$ and ${}^\circ\text{R}$) from [[Temperature and the Zeroth Law]], and critical-point and phase boundaries from [[Properties of Pure Compressible Substances]] (see [[Thermodynamics 1 Overview]]).

---

## 1. The ideal-gas equation of state and classical gas laws

### 1.1 Equation of state, molar mass, and gas constants

Any mathematical relation connecting pressure $P$, temperature $T$, and specific volume $v$ at an equilibrium state is an **equation of state**. For gases at low density, pressure varies inversely with specific volume at constant temperature and directly with absolute temperature at constant specific volume. Combining those experimental observations gives the **ideal-gas equation of state**, written on a unit-mass basis as $Pv = RT$ *(Çengel Ch. 3, p. 135)*.

> [!info] Equation of state
> An **equation of state** is any mathematical relation that connects the pressure, temperature, and specific volume of a substance at equilibrium states.
>
> Formula: $f(P, v, T) = 0$ (simplest gas form: $Pv = RT$)
>
> Units: $P$ in $\text{kPa}$ ($\text{psia}$), $v$ in $\text{m}^3/\text{kg}$ ($\text{ft}^3/\text{lbm}$), $T$ in $\text{K}$ (${}^\circ\text{R}$)
>
> *(Çengel Ch. 3, p. 135)*

> [!info] Ideal (perfect) gas
> An **ideal gas** (called a **perfect gas** in Philippine board reviewers) is an imaginary substance that strictly obeys $Pv = RT$ and Boyle's and Charles' laws at all temperatures and pressures, with internal energy depending on temperature alone.
>
> Real gases approximate ideal-gas behavior closely when density is low (low pressure or high temperature relative to the critical point). The word *gas* customarily refers to a vapor well above its critical temperature, whereas *vapor* implies proximity to condensation.
>
> *(Çengel Ch. 3, p. 135; Capote & Mandawe, p. 6)*

> [!info] Molar mass ($M$) and mole number ($N$)
> **Molar mass** (molecular weight) $M$ is the mass of one mole of a substance: one gram-mole ($\text{gmol}$) in grams, one kilogram-mole ($\text{kmol}$) in kilograms, or one pound-mole ($\text{lbmol}$) in pounds-mass. Because of this definition, $M$ has the same numerical value in SI and English units (for nitrogen, $M = 28.013\ \text{kg/kmol} = 28.013\ \text{lbm/lbmol}$).
>
> Formula: $m = M N \implies N = \dfrac{m}{M}$
>
> Units: $M$ in $\text{kg/kmol}$ ($\text{lbm/lbmol}$); $N$ in $\text{kmol}$ ($\text{lbmol}$)
>
> *(Çengel Ch. 3, pp. 135–136)*

The **universal gas constant** $R_u$ (also written $\bar{R}$ in board reviewers) takes the same value for every gas. Dividing $R_u$ by the gas's molar mass $M$ yields the **characteristic (specific) gas constant** $R$ for that substance *(Çengel Ch. 3, p. 135; Capote & Mandawe, p. 6)*:

$$R = \frac{R_u}{M}$$

where:
- $R_u$ = universal gas constant
- $M$ = molar mass ($\text{kg/kmol}$ or $\text{lbm/lbmol}$)
- $R$ = characteristic gas constant ($\text{kJ}/(\text{kg}\cdot\text{K})$ or $\text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$)

> [!info] Universal gas constant ($R_u$) and characteristic gas constant ($R$)
> **Universal gas constant** $R_u$ is the gas-law proportionality constant on a molar basis, identical for all ideal gases. **Characteristic gas constant** $R$ is the proportionality constant on a mass basis for one specific gas.
>
> $$R_u = 8.31447\ \frac{\text{kJ}}{\text{kmol}\cdot\text{K}} = 8.31447\ \frac{\text{kPa}\cdot\text{m}^3}{\text{kmol}\cdot\text{K}} = 0.08206\ \frac{\text{L}\cdot\text{atm}}{\text{mol}\cdot\text{K}} = 1545.37\ \frac{\text{ft}\cdot\text{lbf}}{\text{lbmol}\cdot{}^\circ\text{R}} = 1.98588\ \frac{\text{Btu}}{\text{lbmol}\cdot{}^\circ\text{R}} = 10.7316\ \frac{\text{psia}\cdot\text{ft}^3}{\text{lbmol}\cdot{}^\circ\text{R}}$$
>
> Example (Air, $M = 28.97$): $R_{\text{air}} = \dfrac{8.31447}{28.97} = 0.2870\ \text{kJ}/(\text{kg}\cdot\text{K}) = \dfrac{1545.37}{28.97} = 53.34\ \text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$.
>
> *(Çengel Ch. 3, p. 135; Capote & Mandawe, p. 6)*

> [!warning] Two unit traps in $R_u$
> 1. **Chem-lab constant:** $R_u = 0.0821\ \text{L}\cdot\text{atm}/(\text{mol}\cdot\text{K})$, never $0.821$: since $1\ \text{L}\cdot\text{atm} = 101.325\ \text{J}$, $8.31447 / 101.325 = 0.08206$.
> 2. **English lbmol basis:** $1545.37\ \text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R})$ is **per lbmol**, not per mole or per lbm.[^capote-lbmol] Since $1\ \text{Btu} = 778.169\ \text{ft}\cdot\text{lbf}$, $1545.37 / 778.169 = 1.9859\ \text{Btu}/(\text{lbmol}\cdot{}^\circ\text{R})$, and dividing that by $144\ \text{in}^2/\text{ft}^2$ yields $10.7316\ \text{psia}\cdot\text{ft}^3/(\text{lbmol}\cdot{}^\circ\text{R})$.

> [!tip] Quick fact
> Memorize these two baseline values for air and oxygen: $R_{\text{air}} = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K}) = 53.34\ \text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$ ($M = 28.97$), and $R_{\text{O}_2} = 0.2598\ \text{kJ}/(\text{kg}\cdot\text{K}) = 48.29\ \text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$ ($M = 32$). Also note $\text{kJ}/(\text{kg}\cdot\text{K}) \equiv \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$ identically because $1\ \text{kPa}\cdot\text{m}^3 = 1\ \text{kN}\cdot\text{m} = 1\ \text{kJ}$. *(Çengel Ch. 3, p. 135; Capote & Mandawe, p. 6)*

### 1.2 Forms of the ideal-gas equation and the classical gas laws

Using $V = m v$ and $m R = (M N) R = N R_u$, the ideal-gas law takes four equivalent forms *(Çengel Ch. 3, p. 136)*:

$$Pv = RT \qquad PV = mRT \qquad PV = N R_u T \qquad P\bar{v} = R_u T$$

where $\bar{v} = V/N$ is the **molar specific volume** ($\text{m}^3/\text{kmol}$ or $\text{ft}^3/\text{lbmol}$). When a fixed mass ($m_1 = m_2$) moves between states 1 and 2, $mR$ cancels to yield the **general (combined) gas law** *(Çengel Ch. 3, p. 136; Capote & Mandawe, p. 7)*:

$$\frac{P_1 V_1}{T_1} = \frac{P_2 V_2}{T_2}$$

Holding one of the three variables constant isolates each classical gas law *(Capote & Mandawe, pp. 7–8)*:

| Classical law | Held constant | Governing relation | Physical behavior |
|---|---|---|---|
| **Boyle's law** (1662) | Temperature ($T_1 = T_2$), fixed mass | $P_1 V_1 = P_2 V_2$ | Pressure varies inversely with volume along a hyperbola on $P$-$v$ |
| **Charles' law** (1802) | Pressure ($P_1 = P_2$), fixed mass | $\dfrac{V_1}{T_1} = \dfrac{V_2}{T_2}$ | Volume varies directly with absolute temperature |
| **Gay-Lussac's (Amontons') law** | Volume ($V_1 = V_2$), fixed mass | $\dfrac{P_1}{T_1} = \dfrac{P_2}{T_2}$ | Absolute pressure varies directly with absolute temperature |
| **Avogadro's law** | Same $P$, $T$, and $V$ across gases | $N_1 = N_2 \implies \dfrac{m_1}{m_2} = \dfrac{M_1}{M_2}$ and $\dfrac{R_1}{R_2} = \dfrac{M_2}{M_1}$ | Equal volumes at identical $P$ and $T$ hold equal mole numbers |

> [!note] Gay-Lussac's vs. Charles' law in Philippine board reviewers
> Constant-volume $P$-$T$ scaling is properly **Gay-Lussac's law** (historically Amontons' law), whereas constant-pressure $V$-$T$ scaling is **Charles' law**. Several Philippine reviewers group both under "Charles' law,"[^charles-gaylussac] yet board theory questions frequently ask which law governs constant-volume heating. State both clearly: $V/T = C$ at constant $P$ is Charles; $P/T = C$ at constant $V$ is Gay-Lussac.

> [!tip] Quick fact
> Why does Avogadro's gas-constant ratio invert relative to the mass ratio? Because $N = m/M$ is equal for equal $P, V, T$, the heavier molecule puts more mass in the box ($m_1/m_2 = M_1/M_2$), whereas $R = R_u/M$ places $M$ in the denominator, so $R_1/R_2 = M_2/M_1$. Check: $R_{\text{O}_2}/R_{\text{air}} = 0.2598/0.2870 = 0.905 = 28.97/32$. *(Capote & Mandawe, p. 8)*

### 1.3 When real gases behave as ideal gases

![[1.4-01-ideal-gas-validity.png|480]]
*Left: ideal-gas isotherms on the $P$-$v$ plane ($Pv = RT$) showing hyperbolic inverse scaling. Right: reduced-property map showing where real gases stay within 1–2% of the ideal-gas law (high $T_R$ or very low $P_R$) versus high error near the critical point ($P_R = 1, T_R = 1$).*

At room conditions and atmospheric pressure, **air, $\text{N}_2$, $\text{O}_2$, $\text{H}_2$, $\text{He}$, $\text{Ar}$, $\text{Ne}$, $\text{Kr}$, and $\text{CO}_2$** sit far above their critical temperatures or far below their critical pressures, so $Pv = RT$ predicts their states within $1\%$. Conversely, **water vapor in steam power plants** and **refrigerant vapors in chillers** operate close to saturation and the critical point, where ideal-gas errors reach $20\text{–}150\%$. Even water vapor becomes an ideal gas at sufficiently low pressure: below $10\ \text{kPa}$, steam follows $Pv = RT$ with less than $0.1\%$ error regardless of temperature (the basis of ideal-gas moisture in psychrometrics) *(Çengel Ch. 3, pp. 137–138)*.

> [!tip] Quick fact
> Never apply $Pv = mRT$ to high-pressure boiler steam or R-134a inside a refrigeration cycle; use property tables ([[Properties of Pure Compressible Substances]]) or the compressibility factor $Z$ (Section 3). At low partial pressures below $10\ \text{kPa}$ (such as water vapor in atmospheric air), steam behaves as an ideal gas to within $0.1\%$. *(Çengel Ch. 3, pp. 137–138)*

> [!example] Worked Example 1. Temperature rise of air in a tire (Çengel Example 3-10)
> The gage pressure of an automobile tire is measured to be $210\ \text{kPa}$ before a trip and $220\ \text{kPa}$ after the trip at a location where the atmospheric pressure is $95\ \text{kPa}$. Assuming the volume of the tire remains constant and the air temperature before the trip is $25{}^\circ\text{C}$, determine the air temperature in the tire after the trip. *(Çengel Ch. 3, pp. 136–137)*
>
> **Basis.** Rigid tire ($V_1 = V_2$), fixed air mass ($m_1 = m_2$), ideal gas, local barometric pressure $P_{\text{atm}} = 95\ \text{kPa}$.
>
> **Step 1. Convert gauge pressures to absolute pressures.**
> $$P_{\text{abs}} = P_{\text{gage}} + P_{\text{atm}}$$
> $$P_1 = 210\ \text{kPa} + 95\ \text{kPa} = 305\ \text{kPa}$$
> $$P_2 = 220\ \text{kPa} + 95\ \text{kPa} = 315\ \text{kPa}$$
>
> **Step 2. Convert initial temperature to Kelvin.**
> $$T_1 = 25 + 273 = 298\ \text{K}$$
>
> **Step 3. Apply the combined gas law with $V_1 = V_2$ (Gay-Lussac's law).**
> $$\frac{P_1 V_1}{T_1} = \frac{P_2 V_2}{T_2} \implies T_2 = T_1 \frac{P_2}{P_1}$$
> $$T_2 = (298\ \text{K}) \left(\frac{315\ \text{kPa}}{305\ \text{kPa}}\right) = 307.77\ \text{K} \approx 307.8\ \text{K}$$
> $$t_2 = 307.77 - 273 = 34.77{}^\circ\text{C} \approx 34.8{}^\circ\text{C}$$
>
> > [!success] Answer
> > $T_2 = 307.8\ \text{K}$ ($34.8{}^\circ\text{C}$). Using $273.15$ gives $T_1 = 298.15\ \text{K}$, $T_2 = 307.93\ \text{K}$, and $t_2 = 34.78{}^\circ\text{C}$.

> [!example] Worked Example 2. Mass discharged from a rigid oxygen tank (Board-format example on ideal-gas relations)
> A rigid $1.5\ \text{m}^3$ tank holds oxygen ($\text{O}_2$, $M = 32\ \text{kg/kmol}$) at $600\ \text{kPaa}$ and $27{}^\circ\text{C}$. Oxygen is bled from the tank until the final state settles at $220\ \text{kPaa}$ and $20{}^\circ\text{C}$. Determine (a) the gas constant $R$ of oxygen, (b) the initial and final masses in the tank, and (c) the mass and percentage of oxygen discharged.
>
> **Basis.** Rigid tank ($V_1 = V_2 = 1.5\ \text{m}^3$), ideal-gas behavior, $R_u = 8.31447\ \text{kJ}/(\text{kmol}\cdot\text{K})$, $T(\text{K}) = t({}^\circ\text{C}) + 273.15$.
>
> **Step 1. Compute the characteristic gas constant of $\text{O}_2$.**
> $$R_{\text{O}_2} = \frac{R_u}{M_{\text{O}_2}} = \frac{8.31447\ \text{kJ}/(\text{kmol}\cdot\text{K})}{32\ \text{kg/kmol}} = 0.2598\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}} = 0.2598\ \frac{\text{kPa}\cdot\text{m}^3}{\text{kg}\cdot\text{K}}$$
>
> **Step 2. Compute the initial and final masses (open-system tank; $m_1 \neq m_2$, so do NOT apply $P_1 V_1/T_1 = P_2 V_2/T_2$).**
> $$T_1 = 27 + 273.15 = 300.15\ \text{K}, \qquad T_2 = 20 + 273.15 = 293.15\ \text{K}$$
> $$m_1 = \frac{P_1 V}{R_{\text{O}_2} T_1} = \frac{(600\ \text{kPa})(1.5\ \text{m}^3)}{(0.2598\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(300.15\ \text{K})} = 11.540\ \text{kg}$$
> $$m_2 = \frac{P_2 V}{R_{\text{O}_2} T_2} = \frac{(220\ \text{kPa})(1.5\ \text{m}^3)}{(0.2598\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(293.15\ \text{K})} = 4.333\ \text{kg}$$
>
> **Step 3. Find mass discharged and percentage removed.**
> $$\Delta m_{\text{out}} = m_1 - m_2 = 11.540\ \text{kg} - 4.333\ \text{kg} = 7.207\ \text{kg}$$
> $$\text{Fraction removed} = \frac{7.207\ \text{kg}}{11.540\ \text{kg}} \times 100\% = 62.45\%$$
>
> > [!success] Answer
> > $R_{\text{O}_2} = 0.2598\ \text{kJ}/(\text{kg}\cdot\text{K})$; $m_1 = 11.540\ \text{kg}$; $m_2 = 4.333\ \text{kg}$; $\Delta m_{\text{out}} = 7.207\ \text{kg}$ ($62.45\%$).

---

## 2. Internal energy, enthalpy, and specific heats of ideal gases

### 2.1 Joule's law, $u(T)$, $h(T)$, and process independence

For a general pure substance, internal energy and enthalpy depend on two independent properties, such as $T$ and $v$ or $T$ and $P$. In 1843, James Prescott Joule submerged two rigid tanks—one pressurized with air and one evacuated—inside a water bath and opened the valve connecting them. Even though pressure and volume changed drastically during the free expansion, the water-bath temperature stayed constant, showing zero net heat transfer and zero work, so $\Delta U = 0$ despite a large change in $P$ and $v$. Both this experiment and thermodynamic Maxwell relations prove that for an **ideal gas**, internal energy depends on temperature alone: $u = u(T)$ *(Çengel Ch. 4, p. 176)*.

Combining $u = u(T)$ with the definition of enthalpy $h = u + Pv$ and the ideal-gas law $Pv = RT$ yields:

$$h = u(T) + RT = h(T)$$

Because $u$ and $h$ are functions of temperature alone, their derivatives with respect to $T$ define the ideal-gas specific heats $c_v(T)$ and $c_p(T)$, which also depend on temperature only *(Çengel Ch. 4, pp. 176–177)*:

$$du = c_v(T)\,dT \qquad\text{and}\qquad dh = c_p(T)\,dT$$

$$\Delta u = u_2 - u_1 = \int_{T_1}^{T_2} c_v(T)\,dT \qquad\text{and}\qquad \Delta h = h_2 - h_1 = \int_{T_1}^{T_2} c_p(T)\,dT$$

> [!info] Constant-volume and constant-pressure specific heats ($c_v, c_p$)
> For a general substance, $c_v = (\partial u / \partial T)_v$ is the energy required to raise unit mass by $1\ \text{K}$ at constant volume, and $c_p = (\partial h / \partial T)_P$ is the energy required to raise unit mass by $1\ \text{K}$ at constant pressure. For an **ideal gas**, $u = u(T)$ and $h = h(T)$, so partial derivatives become ordinary derivatives and $\Delta u = c_{v,\text{avg}}\Delta T$ and $\Delta h = c_{p,\text{avg}}\Delta T$ hold for **every** ideal-gas process (constant volume, constant pressure, isothermal, adiabatic, or polytropic).
>
> Units: $\text{kJ}/(\text{kg}\cdot\text{K})$ or $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ (molar: $\bar{c}_v, \bar{c}_p$ in $\text{kJ}/(\text{kmol}\cdot\text{K})$)
>
> *(Çengel Ch. 4, pp. 176–178)*

### 2.2 Three ways to evaluate $\Delta u$ and $\Delta h$

![[1.4-02-specific-heats.png|480]]
*Left: molar ideal-gas specific heat $\bar{c}_{p0}(T)$ from Çengel Table A-2c polynomials, showing constant $\frac{5}{2}R_u$ for monatomic gases and rising curves for diatomic and polyatomic molecules. Right: linear midpoint approximation $c_{p,\text{avg}} = c_p(T_{\text{avg}})$ over an interval $[T_1, T_2]$.*

At low pressures, real-gas specific heats approach the zero-pressure ideal-gas values $c_{p0}(T)$ and $c_{v0}(T)$. Monatomic gases ($\text{He}, \text{Ar}, \text{Ne}$) store translational kinetic energy only, so their specific heats remain constant across temperature ($\bar{c}_v = \frac{3}{2}R_u$, $\bar{c}_p = \frac{5}{2}R_u$). Diatomic and polyatomic gases excite rotational and vibrational modes as temperature rises, so $c_p$ and $c_v$ increase smoothly with $T$ *(Çengel Ch. 4, pp. 177–178)*.

Three methods evaluate $\Delta u$ and $\Delta h$ for an ideal gas *(Çengel Ch. 4, pp. 177–178)*:
1. **Tabulated ideal-gas data** (e.g., Çengel Table A-17 for air, referenced to $u = 0, h = 0$ at $0\ \text{K}$): fastest and exact for variable specific heats.
2. **Polynomial integration** (Table A-2c third-degree polynomials $\bar{c}_p(T) = a + bT + cT^2 + dT^3$): accurate over wide temperature swings, best suited to calculators or code.
3. **Constant or average specific heats** ($\Delta u \approx c_{v,\text{avg}}(T_2 - T_1)$, $\Delta h \approx c_{p,\text{avg}}(T_2 - T_1)$ evaluated at $T_{\text{avg}} = (T_1 + T_2)/2$ from Table A-2b, or room-temperature Table A-2a when $\Delta T$ is small): standard on the ME board exam when property tables are not supplied.

> [!tip] Quick fact
> Never let the subscript in $\Delta U = m c_v \Delta T$ fool you into using it only for constant-volume heating, or $\Delta H = m c_p \Delta T$ only for constant-pressure heating. For an ideal gas, both relations hold for **any** process because $u$ and $h$ depend solely on $T$. (Heat transfer $Q$, by contrast, depends on the process path: $Q = \Delta U$ only at constant volume, and $Q = \Delta H$ only at constant pressure.) *(Çengel Ch. 4, p. 178)*

### 2.3 Mayer's relation and the specific heat ratio $k$

Differentiating $h = u + RT$ gives $dh = du + R\,dT$. Substituting $dh = c_p\,dT$ and $du = c_v\,dT$ and dividing by $dT$ produces **Mayer's relation** *(Çengel Ch. 4, p. 178; Capote & Mandawe, p. 7)*:

$$c_p - c_v = R \qquad\text{and}\qquad \bar{c}_p - \bar{c}_v = R_u$$

Defining the dimensionless **specific heat ratio** $k = c_p / c_v$ (also written $\gamma$ in some texts) and solving the two-equation pair ($c_p - c_v = R$ and $c_p / c_v = k$) gives explicit formulas from $R$ and $k$ alone *(Çengel Ch. 4, p. 179; Capote & Mandawe, p. 7)*:

$$k = \frac{c_p}{c_v} \qquad\qquad c_v = \frac{R}{k - 1} \qquad\qquad c_p = \frac{k R}{k - 1}$$

> [!info] Specific heat ratio ($k$)
> The **specific heat ratio** $k = c_p / c_v$ is a dimensionless property that governs adiabatic and isentropic gas processes ($Pv^k = \text{const}$). At room temperature, $k \approx 1.667$ for monatomic gases ($\text{He}, \text{Ar}, \text{Ne}$), $k \approx 1.40$ for air and diatomic gases ($\text{N}_2, \text{O}_2, \text{CO}, \text{H}_2$), and $k \approx 1.29\text{–}1.33$ for triatomic/polyatomic gases ($\text{CO}_2, \text{CH}_4, \text{H}_2\text{O}$).
>
> *(Çengel Ch. 4, p. 179; Capote & Mandawe, p. 7)*

> [!tip] Quick fact
> Use lower-case $k$ for specific heat ratio ($1.4$ for air) and capital $\text{K}$ for Kelvin. For air at $300\ \text{K}$, memorize $c_p = 1.005\ \text{kJ}/(\text{kg}\cdot\text{K})$ ($0.240\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$), $c_v = 0.718\ \text{kJ}/(\text{kg}\cdot\text{K})$ ($0.171\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$), $R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$, and $k = 1.400$. *(Çengel Table A-2a, p. 899; Capote & Mandawe, p. 7)*

| Gas | Formula | $M$ ($\text{kg/kmol}$) | $R$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) | $c_p$ at $300\ \text{K}$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) | $c_v$ at $300\ \text{K}$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) | $k$ | $T_{\text{cr}}$ ($\text{K}$) | $P_{\text{cr}}$ ($\text{MPa}$) |
|---|---|---|---|---|---|---|---|---|
| Air | — | $28.97$ | $0.2870$ | $1.005$ | $0.718$ | $1.400$ | $132.5$ | $3.77$ |
| Nitrogen | $\text{N}_2$ | $28.013$ | $0.2968$ | $1.039$ | $0.743$ | $1.400$ | $126.2$ | $3.39$ |
| Oxygen | $\text{O}_2$ | $31.999$ | $0.2598$ | $0.918$ | $0.658$ | $1.395$ | $154.8$ | $5.08$ |
| Carbon dioxide | $\text{CO}_2$ | $44.01$ | $0.1889$ | $0.846$ | $0.657$ | $1.289$ | $304.2$ | $7.39$ |
| Carbon monoxide | $\text{CO}$ | $28.011$ | $0.2968$ | $1.040$ | $0.744$ | $1.400$ | $133$ | $3.50$ |
| Hydrogen | $\text{H}_2$ | $2.016$ | $4.1240$ | $14.307$ | $10.183$ | $1.405$ | $33.3$ | $1.30$ |
| Helium | $\text{He}$ | $4.003$ | $2.0769$ | $5.1926$ | $3.1156$ | $1.667$ | $5.3$ | $0.23$ |
| Argon | $\text{Ar}$ | $39.948$ | $0.2081$ | $0.5203$ | $0.3122$ | $1.667$ | $151$ | $4.86$ |
| Methane | $\text{CH}_4$ | $16.043$ | $0.5182$ | $2.2537$ | $1.7354$ | $1.299$ | $191.1$ | $4.64$ |
| Steam (water vapor) | $\text{H}_2\text{O}$ | $18.015$ | $0.4615$ | $1.8723$ | $1.4108$ | $1.327$ | $647.1$ | $22.06$ |

*(Çengel Tables A-1 and A-2a, pp. 898–899)*

> [!example] Worked Example 3. Evaluation of $\Delta u$ of air by three methods (Çengel Example 4-7)
> Air at $300\ \text{K}$ and $200\ \text{kPa}$ is heated at constant pressure to $600\ \text{K}$. Determine the change in internal energy of air per unit mass using (a) data from the air table (Table A-17), (b) the functional form of specific heat (Table A-2c), and (c) the average specific heat value (Table A-2b). *(Çengel Ch. 4, pp. 179–180)*
>
> **Basis.** Air behaves as an ideal gas ($T \gg T_{\text{cr}} = 132.5\ \text{K}$, $P \ll P_{\text{cr}} = 3.77\ \text{MPa}$); $\Delta u$ depends only on $T_1$ and $T_2$.
>
> **Step 1. (a) Tabulated ideal-gas air table (Table A-17).**
> $$u_1 = u_{@300\ \text{K}} = 214.07\ \text{kJ/kg}, \qquad u_2 = u_{@600\ \text{K}} = 434.78\ \text{kJ/kg}$$
> $$\Delta u = u_2 - u_1 = 434.78\ \text{kJ/kg} - 214.07\ \text{kJ/kg} = 220.71\ \text{kJ/kg}$$
>
> **Step 2. (b) Polynomial integration (Table A-2c).**
> For air, $\bar{c}_p(T) = a + bT + cT^2 + dT^3$ with $a = 28.11$, $b = 0.1967 \times 10^{-2}$, $c = 0.4802 \times 10^{-5}$, $d = -1.966 \times 10^{-9}$ ($\text{kJ}/(\text{kmol}\cdot\text{K})$), and $\bar{c}_v(T) = \bar{c}_p(T) - R_u$:
> $$\Delta \bar{u} = \int_{300}^{600} \left[(28.11 - 8.31447) + 0.1967\times 10^{-2}T + 0.4802\times 10^{-5}T^2 - 1.966\times 10^{-9}T^3\right] dT = 6447\ \text{kJ/kmol}$$
> $$\Delta u = \frac{\Delta \bar{u}}{M_{\text{air}}} = \frac{6447\ \text{kJ/kmol}}{28.97\ \text{kg/kmol}} = 222.54\ \text{kJ/kg} \quad (0.83\% \text{ above table})$$
>
> **Step 3. (c) Average specific heat at $T_{\text{avg}} = (300 + 600)/2 = 450\ \text{K}$ (Table A-2b).**
> $$c_{v,\text{avg}} = c_{v @ 450\ \text{K}} = 0.733\ \text{kJ}/(\text{kg}\cdot\text{K})$$
> $$\Delta u = c_{v,\text{avg}}(T_2 - T_1) = \left(0.733\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(600\ \text{K} - 300\ \text{K}) = 219.9\ \text{kJ/kg} \approx 220\ \text{kJ/kg}$$
>
> > [!success] Answer
> > $\Delta u = 220.71\ \text{kJ/kg}$ (table), $222.5\ \text{kJ/kg}$ (polynomial), $219.9\ \text{kJ/kg}$ (average $c_v$).

> [!example] Worked Example 4. Specific heats, $\Delta U$, and $\Delta H$ from $R$ and $k$ (Board-format gas property problem)
> A closed system contains $2.5\ \text{kg}$ of an ideal gas with $R = 0.320\ \text{kJ}/(\text{kg}\cdot\text{K})$ and $k = 1.35$. The gas is heated from $30{}^\circ\text{C}$ to $180{}^\circ\text{C}$. Determine (a) $c_v$ and $c_p$, (b) $\Delta U$, and (c) $\Delta H$.
>
> **Basis.** Ideal gas with constant specific heats; $\Delta T = 180{}^\circ\text{C} - 30{}^\circ\text{C} = 150\ \text{K}$.
>
> **Step 1. Solve for $c_v$ and $c_p$ from $R$ and $k$.**
> $$c_v = \frac{R}{k - 1} = \frac{0.320\ \text{kJ}/(\text{kg}\cdot\text{K})}{1.35 - 1} = 0.9143\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$c_p = \frac{k R}{k - 1} = k c_v = (1.35)\left(0.9143\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right) = 1.2343\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> *(Check: $c_p - c_v = 1.2343 - 0.9143 = 0.3200 = R$.)*
>
> **Step 2. Compute $\Delta U$ and $\Delta H$.**
> $$\Delta U = m c_v \Delta T = (2.5\ \text{kg})\left(0.9143\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(150\ \text{K}) = 342.86\ \text{kJ}$$
> $$\Delta H = m c_p \Delta T = (2.5\ \text{kg})\left(1.2343\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}\right)(150\ \text{K}) = 462.86\ \text{kJ}$$
>
> > [!success] Answer
> > $c_v = 0.9143\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_p = 1.2343\ \text{kJ}/(\text{kg}\cdot\text{K})$, $\Delta U = 342.86\ \text{kJ}$, $\Delta H = 462.86\ \text{kJ}$.

---

## 3. Real-gas behavior and the compressibility factor

### 3.1 Compressibility factor $Z$ and physical meaning

When a gas is compressed to high density or cooled close to saturation, intermolecular attractive forces pull molecules together so that $v < v_{\text{ideal}}$ and $Z < 1$. At extreme pressures, the finite volume of the molecules resists compression so that $v > v_{\text{ideal}}$ and $Z > 1$. The dimensionless **compressibility factor** $Z$ quantifies this departure from ideal-gas behavior *(Çengel Ch. 3, p. 138; Capote & Mandawe, p. 17)*:

$$Z = \frac{Pv}{RT} = \frac{v_{\text{actual}}}{v_{\text{ideal}}} \implies Pv = ZRT$$

> [!info] Compressibility factor ($Z$)
> The **compressibility factor** $Z$ is a dimensionless correction factor defined as the ratio of the actual specific volume of a gas to the specific volume predicted by the ideal-gas law at the same $T$ and $P$.
>
> Formula: $Z = \dfrac{Pv}{RT} = \dfrac{v_{\text{actual}}}{v_{\text{ideal}}}$
>
> Values: $Z = 1$ for an ideal gas; $Z < 1$ when attractive intermolecular forces dominate; $Z > 1$ when molecular volume (repulsive) effects dominate.
>
> *(Çengel Ch. 3, p. 138)*

### 3.2 Reduced properties and the Principle of Corresponding States

![[1.4-03-compressibility-chart.png|480]]
*Generalized compressibility chart behavior across reduced isotherms $T_R = 1.00$ to $2.00$. All gases converge to $Z \to 1$ as $P_R \to 0$, dip below $1$ at moderate pressures near $T_R \approx 1$, and rise above $1$ at high reduced pressure.*

Normalizing pressure and temperature by a substance's critical-point values puts every gas on a common dimensionless scale *(Çengel Ch. 3, pp. 138–139)*:

$$P_R = \frac{P}{P_{\text{cr}}} \qquad\text{and}\qquad T_R = \frac{T}{T_{\text{cr}}}$$

> [!info] Reduced properties and Principle of Corresponding States
> **Reduced pressure** $P_R = P/P_{\text{cr}}$ and **reduced temperature** $T_R = T/T_{\text{cr}}$ are dimensionless ratios using absolute $P$ and absolute $T$. The **Principle of Corresponding States** states that all gases have approximately the same compressibility factor $Z$ at the same $P_R$ and $T_R$.
>
> *(Çengel Ch. 3, pp. 138–139)*

Three practical rules follow directly from the generalized compressibility chart (Çengel Fig. A-15) *(Çengel Ch. 3, p. 139)*:
1. **Very low pressure ($P_R \ll 1$):** all gases approach ideal-gas behavior ($Z \approx 1$) regardless of temperature.
2. **High temperature ($T_R > 2$):** ideal-gas behavior holds within a few percent regardless of pressure (except when $P_R \gg 1$).
3. **Near the critical point ($P_R \approx 1, T_R \approx 1$):** deviation from ideal-gas behavior is greatest (for example, $Z$ drops to $\approx 0.23\text{–}0.29$ right at the critical point).

> [!tip] Quick fact
> Always use **absolute** $P$ and $T$ when computing $P_R$ and $T_R$. Because $Z = v_{\text{actual}}/v_{\text{ideal}}$, once $Z$ is read from the chart at $(P_R, T_R)$, the specific volume is simply $v = Z \,(RT/P)$. *(Çengel Ch. 3, pp. 138–140)*

### 3.3 Pseudo-reduced specific volume $v_R$

When $P$ and $v$ (or $T$ and $v$) are given instead of $P$ and $T$, finding $Z$ directly would require trial-and-error because $P_R$ or $T_R$ is unknown. To remove iteration, define the **pseudo-reduced specific volume** $v_R$ using $R T_{\text{cr}} / P_{\text{cr}}$ instead of $v_{\text{cr}}$ *(Çengel Ch. 3, p. 140)*:

$$v_R = \frac{v_{\text{actual}}}{R T_{\text{cr}} / P_{\text{cr}}}$$

Constant-$v_R$ lines are plotted directly on the generalized compressibility chart so $P_R$ or $T_R$ can be read in one step *(Çengel Ch. 3, pp. 140–141)*.

> [!example] Worked Example 5. Specific volume of R-134a via compressibility chart (Çengel Example 3-11)
> Determine the specific volume of refrigerant-134a at $1\ \text{MPa}$ and $50{}^\circ\text{C}$ using (a) the ideal-gas equation of state and (b) the generalized compressibility chart. Compare both to the actual value of $0.021796\ \text{m}^3/\text{kg}$. *(Çengel Ch. 3, p. 140)*
>
> **Basis.** From Table A-1 for R-134a: $R = 0.0815\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$, $P_{\text{cr}} = 4.059\ \text{MPa}$, $T_{\text{cr}} = 374.2\ \text{K}$; $T = 50 + 273 = 323\ \text{K}$.
>
> **Step 1. (a) Ideal-gas approximation.**
> $$v_{\text{ideal}} = \frac{R T}{P} = \frac{(0.0815\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(323\ \text{K})}{1000\ \text{kPa}} = 0.026325\ \frac{\text{m}^3}{\text{kg}}$$
> $$\text{Error} = \frac{0.026325 - 0.021796}{0.021796} \times 100\% = +20.8\%$$
>
> **Step 2. (b) Reduced properties and compressibility factor.**
> $$P_R = \frac{P}{P_{\text{cr}}} = \frac{1.0\ \text{MPa}}{4.059\ \text{MPa}} = 0.246$$
> $$T_R = \frac{T}{T_{\text{cr}}} = \frac{323\ \text{K}}{374.2\ \text{K}} = 0.863$$
> From the generalized compressibility chart (Fig. A-15), $Z \approx 0.84$.
>
> **Step 3. Corrected specific volume.**
> $$v = Z \, v_{\text{ideal}} = (0.84)(0.026325\ \text{m}^3/\text{kg}) = 0.022113\ \frac{\text{m}^3}{\text{kg}}$$
> $$\text{Error} = \frac{0.022113 - 0.021796}{0.021796} \times 100\% = +1.45\%$$
>
> > [!success] Answer
> > (a) $v_{\text{ideal}} = 0.026325\ \text{m}^3/\text{kg}$ ($20.8\%$ error); (b) $v_{\text{chart}} = 0.022113\ \text{m}^3/\text{kg}$ ($1.45\%$ error).

> [!example] Worked Example 6. Pressure of steam via pseudo-reduced volume (Çengel Example 3-12)
> Determine the pressure of water vapor at $600{}^\circ\text{F}$ and $0.51431\ \text{ft}^3/\text{lbm}$ using (a) the steam tables, (b) the ideal-gas equation, and (c) the generalized compressibility chart. *(Çengel Ch. 3, p. 141)*
>
> **Basis.** From Table A-1E for $\text{H}_2\text{O}$: $R = 0.5956\ \text{psia}\cdot\text{ft}^3/(\text{lbm}\cdot{}^\circ\text{R})$, $P_{\text{cr}} = 3200\ \text{psia}$, $T_{\text{cr}} = 1164.8{}^\circ\text{R}$; $T = 600 + 460 = 1060{}^\circ\text{R}$.
>
> **Step 1. (a) Exact value from superheated steam table (Table A-6E).**
> At $T = 600{}^\circ\text{F}$ and $v = 0.51431\ \text{ft}^3/\text{lbm}$: $P = 1000\ \text{psia}$.
>
> **Step 2. (b) Ideal-gas approximation.**
> $$P_{\text{ideal}} = \frac{RT}{v} = \frac{(0.5956\ \text{psia}\cdot\text{ft}^3/(\text{lbm}\cdot{}^\circ\text{R}))(1060{}^\circ\text{R})}{0.51431\ \text{ft}^3/\text{lbm}} = 1227.5\ \text{psia} \approx 1228\ \text{psia} \quad (+22.8\%\text{ error})$$
>
> **Step 3. (c) Pseudo-reduced specific volume and reduced temperature.**
> $$v_R = \frac{v_{\text{actual}}}{R T_{\text{cr}} / P_{\text{cr}}} = \frac{(0.51431\ \text{ft}^3/\text{lbm})(3200\ \text{psia})}{(0.5956\ \text{psia}\cdot\text{ft}^3/(\text{lbm}\cdot{}^\circ\text{R}))(1164.8{}^\circ\text{R})} = 2.372$$
> $$T_R = \frac{T}{T_{\text{cr}}} = \frac{1060{}^\circ\text{R}}{1164.8{}^\circ\text{R}} = 0.91$$
> From the generalized compressibility chart (Fig. A-15) at $T_R = 0.91$ and $v_R = 2.372$: $P_R \approx 0.33$.
> $$P = P_R P_{\text{cr}} = (0.33)(3200\ \text{psia}) = 1056\ \text{psia} \quad (+5.6\%\text{ error})$$
>
> > [!success] Answer
> > (a) $1000\ \text{psia}$ (steam tables); (b) $1228\ \text{psia}$ (ideal gas, $22.8\%$ error); (c) $1056\ \text{psia}$ ($Z$-chart, $5.6\%$ error).

---

## 4. Other equations of state for real gases

When greater analytical accuracy than the ideal-gas law is required without looking up charts, multi-constant equations of state represent real $P$-$v$-$T$ behavior directly. All such equations apply strictly to the **gas phase** and must not be used for liquids or two-phase mixtures *(Çengel Ch. 3, pp. 141–145)*.

### 4.1 Two-constant equations: Van der Waals and Redlich-Kwong

> [!info] Van der Waals equation of state (1873)
> Proposed in 1873, the **Van der Waals equation** corrects the ideal-gas law for two nonideal effects: intermolecular attraction ($a/v^2$ increases internal cohesive pressure) and the finite volume occupied by molecules themselves ($b$ reduces free volume to $v - b$).
>
> Formula: $\left(P + \dfrac{a}{v^2}\right)(v - b) = RT \quad\text{with}\quad a = \dfrac{27 R^2 T_{\text{cr}}^2}{64 P_{\text{cr}}}, \quad b = \dfrac{R T_{\text{cr}}}{8 P_{\text{cr}}}$
>
> Units: $P$ in $\text{kPa}$, $v$ in $\text{m}^3/\text{kg}$, $T$ in $\text{K}$, $a$ in $\text{kPa}\cdot\text{m}^6/\text{kg}^2$, $b$ in $\text{m}^3/\text{kg}$ (replace $v$ by $\bar{v}$ and $R$ by $R_u$ on a molar basis)
>
> *(Çengel Ch. 3, p. 142)*

The constants $a$ and $b$ follow from forcing the critical isotherm on a $P$-$v$ diagram to have a horizontal inflection point at the critical state: $(\partial P/\partial v)_{T_{\text{cr}}} = 0$ and $(\partial^2 P/\partial v^2)_{T_{\text{cr}}} = 0$. Although historically foundational, Van der Waals accuracy degrades near the critical dome and at high densities *(Çengel Ch. 3, p. 142)*.

> [!info] Redlich-Kwong equation of state (1949, standard textbook result)
> The **Redlich-Kwong equation** improves on Van der Waals by introducing temperature dependence ($T^{-1/2}$) and $v(v+b)$ in the attraction term while still requiring only $T_{\text{cr}}$ and $P_{\text{cr}}$.
>
> Formula: $P = \dfrac{RT}{v - b} - \dfrac{a}{T^{1/2} v(v + b)} \quad\text{with}\quad a = \dfrac{0.42748\,R^2 T_{\text{cr}}^{2.5}}{P_{\text{cr}}}, \quad b = \dfrac{0.08664\,R T_{\text{cr}}}{P_{\text{cr}}}$
>
> Units: $P$ in $\text{kPa}$, $v$ in $\text{m}^3/\text{kg}$, $T$ in $\text{K}$, $a$ in $\text{kPa}\cdot\text{m}^6\cdot\text{K}^{1/2}/\text{kg}^2$, $b$ in $\text{m}^3/\text{kg}$

### 4.2 Empirical multi-constant and series equations: Beattie-Bridgeman, BWR, and Virial

> [!info] Beattie-Bridgeman equation of state (1928)
> A **five-constant** empirical equation of state formulated on a molar basis, accurate for densities up to about $0.8\,\rho_{\text{cr}}$.
>
> Formula: $P = \dfrac{R_u T}{\bar{v}^2}\left(1 - \dfrac{c}{\bar{v} T^3}\right)(\bar{v} + B) - \dfrac{A}{\bar{v}^2}, \quad A = A_0\left(1 - \dfrac{a}{\bar{v}}\right), \quad B = B_0\left(1 - \dfrac{b}{\bar{v}}\right)$
>
> Units: $P$ in $\text{kPa}$, $\bar{v}$ in $\text{m}^3/\text{kmol}$, $T$ in $\text{K}$, $R_u = 8.314\ \text{kPa}\cdot\text{m}^3/(\text{kmol}\cdot\text{K})$
>
> *(Çengel Ch. 3, pp. 142–143)*

> [!info] Benedict-Webb-Rubin (BWR) equation of state (1940)
> An **eight-constant** extension of Beattie-Bridgeman that remains accurate up to densities of about $2.5\,\rho_{\text{cr}}$ (well into compressed/supercritical fluid regimes).
>
> Formula: $P = \dfrac{R_u T}{\bar{v}} + \left(B_0 R_u T - A_0 - \dfrac{C_0}{T^2}\right)\dfrac{1}{\bar{v}^2} + \dfrac{b R_u T - a}{\bar{v}^3} + \dfrac{a\alpha}{\bar{v}^6} + \dfrac{c}{\bar{v}^3 T^2}\left(1 + \dfrac{\gamma}{\bar{v}^2}\right)e^{-\gamma/\bar{v}^2}$
>
> Units: $P$ in $\text{kPa}$, $\bar{v}$ in $\text{m}^3/\text{kmol}$, $T$ in $\text{K}$, $R_u = 8.314\ \text{kPa}\cdot\text{m}^3/(\text{kmol}\cdot\text{K})$
>
> *(Çengel Ch. 3, p. 143)*

> [!info] Virial equation of state
> A **series expansion** in inverse powers of specific volume whose coefficients $a(T), b(T), c(T), \dots$ are functions of temperature alone, grounded in statistical mechanics. As $P \to 0$ ($v \to \infty$), all higher-order terms vanish and the series reduces to $P = RT/v$.
>
> Formula: $P = \dfrac{RT}{v} + \dfrac{a(T)}{v^2} + \dfrac{b(T)}{v^3} + \dfrac{c(T)}{v^4} + \dots$
>
> *(Çengel Ch. 3, p. 144)*

| Equation of state | Fitted constants | Density / validity range | Key trade-off |
|---|---|---|---|
| **Ideal gas** | $0$ (just $R$) | Low density ($P_R \ll 1$ or $T_R > 2$) | Explicit in $P, v, T$; large error near dome |
| **Van der Waals** | $2$ ($a, b$ from $T_{\text{cr}}, P_{\text{cr}}$) | Moderate range near low density | Simple; qualitative near critical point |
| **Redlich-Kwong** | $2$ ($a, b$ from $T_{\text{cr}}, P_{\text{cr}}$) | Good across gas phase above $T_{\text{cr}}$ | Much sharper than vdW with same 2 inputs |
| **Beattie-Bridgeman** | $5$ ($A_0, a, B_0, b, c$) | Up to $\rho \le 0.8\,\rho_{\text{cr}}$ | Accurate; requires substance-specific table |
| **Benedict-Webb-Rubin** | $8$ ($a, A_0, b, B_0, c, C_0, \alpha, \gamma$) | Up to $\rho \le 2.5\,\rho_{\text{cr}}$ | High accuracy; heavy hand algebra, implicit in $\bar{v}$ |
| **Virial** | Variable ($a(T), b(T), \dots$) | Depends on number of terms kept | Statistical-mechanics basis; reduces cleanly to $Pv=RT$ |

*(Çengel Ch. 3, pp. 142–144; Redlich-Kwong standard textbook result)*

![[1.4-04-eos-comparison.png|480]]
*Pressure-volume isotherms for nitrogen at $175\ \text{K}$ predicted by five equations of state, with the experimental target of Worked Example 7 ($v = 0.00375\ \text{m}^3/\text{kg}$, $P = 10.0\ \text{MPa}$) marked.*

> [!tip] Quick fact
> When solving for pressure $P$ given $T$ and $v$, all five real-gas equations are explicit and plug-and-chug. When solving for specific volume $v$ given $P$ and $T$, every one of them is **implicit in $v$** (cubic in Van der Waals/Redlich-Kwong, nonlinear in Beattie-Bridgeman/BWR) and requires iteration or a numerical solver. *(Çengel Ch. 3, p. 145)*

> [!example] Worked Example 7. Predicting nitrogen pressure with four equations of state (Çengel Example 3-13)
> Predict the pressure of nitrogen gas ($\text{N}_2$) at $T = 175\ \text{K}$ and $v = 0.00375\ \text{m}^3/\text{kg}$ using (a) the ideal-gas equation, (b) the Van der Waals equation, (c) the Beattie-Bridgeman equation, and (d) the Benedict-Webb-Rubin equation (also checking Redlich-Kwong). Compare all results against the experimental value of $10{,}000\ \text{kPa}$. *(Çengel Ch. 3, pp. 145–146)*
>
> **Basis.** For $\text{N}_2$ (Tables A-1 and 3-4): $M = 28.013\ \text{kg/kmol}$, $R = 0.2968\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$, $T_{\text{cr}} = 126.2\ \text{K}$, $P_{\text{cr}} = 3390\ \text{kPa}$, $R_u = 8.314\ \text{kPa}\cdot\text{m}^3/(\text{kmol}\cdot\text{K})$, and $\bar{v} = M v = (28.013)(0.00375) = 0.10505\ \text{m}^3/\text{kmol}$.
>
> **Step 1. (a) Ideal-gas equation.**
> $$P = \frac{RT}{v} = \frac{(0.2968\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(175\ \text{K})}{0.00375\ \text{m}^3/\text{kg}} = 13{,}851\ \text{kPa} \quad (+38.5\% \text{ error})$$
>
> **Step 2. (b) Van der Waals equation (and Redlich-Kwong check).**
> $$a = \frac{27 R^2 T_{\text{cr}}^2}{64 P_{\text{cr}}} = \frac{27(0.2968)^2(126.2)^2}{64(3390)} = 0.17459\ \frac{\text{m}^6\cdot\text{kPa}}{\text{kg}^2}, \qquad b = \frac{R T_{\text{cr}}}{8 P_{\text{cr}}} = \frac{(0.2968)(126.2)}{8(3390)} = 0.001381\ \frac{\text{m}^3}{\text{kg}}$$
> $$P = \frac{RT}{v - b} - \frac{a}{v^2} = \frac{(0.2968)(175)}{0.00375 - 0.001381} - \frac{0.17459}{(0.00375)^2} = 9510\ \text{kPa} \quad (-4.9\% \text{ error})$$[^vdw-round]
> *(Using Redlich-Kwong with $a_{\text{RK}} = 1.98743\ \text{m}^6\cdot\text{kPa}\cdot\text{K}^{1/2}/\text{kg}^2$ and $b_{\text{RK}} = 0.000957\ \text{m}^3/\text{kg}$ gives $P = 10{,}088\ \text{kPa}$, $+0.88\%$ error.)*
>
> **Step 3. (c) Beattie-Bridgeman equation (Table 3-4a constants for $\text{N}_2$).**
> $A_0 = 136.2315$, $a = 0.02617$, $B_0 = 0.05046$, $b = -0.00691$, $c = 4.20\times 10^4$:
> $$A = 136.2315\left(1 - \frac{0.02617}{0.10505}\right) = 102.29, \qquad B = 0.05046\left(1 - \frac{-0.00691}{0.10505}\right) = 0.05378$$
> $$P = \frac{(8.314)(175)}{(0.10505)^2}\left(1 - \frac{4.20\times 10^4}{(0.10505)(175)^3}\right)(0.10505 + 0.05378) - \frac{102.29}{(0.10505)^2} = 10{,}109\ \text{kPa} \quad (+1.1\% \text{ error})$$
>
> **Step 4. (d) Benedict-Webb-Rubin equation (Table 3-4b constants for $\text{N}_2$).**
> $a = 2.54$, $A_0 = 106.73$, $b = 0.002328$, $B_0 = 0.04074$, $c = 7.379\times 10^4$, $C_0 = 8.164\times 10^5$, $\alpha = 1.272\times 10^{-4}$, $\gamma = 0.0053$:
> $$P = \frac{8.314(175)}{0.10505} + \frac{(0.04074)(8.314)(175) - 106.73 - 8.164\times 10^5/175^2}{0.10505^2} + \frac{(0.002328)(8.314)(175) - 2.54}{0.10505^3} + \frac{2.54(1.272\times 10^{-4})}{0.10505^6} + \frac{7.379\times 10^4}{(0.10505^3)(175^2)}\left(1 + \frac{0.0053}{0.10505^2}\right)e^{-0.0053/0.10505^2} = 10{,}009\ \text{kPa} \quad (+0.09\% \text{ error})$$
>
> > [!success] Answer
> > (a) Ideal gas: $13{,}851\ \text{kPa}$ ($+38.5\%$); (b) Van der Waals: $9510\ \text{kPa}$ ($-4.9\%$); (c) Beattie-Bridgeman: $10{,}109\ \text{kPa}$ ($+1.1\%$); (d) BWR: $10{,}009\ \text{kPa}$ ($+0.09\%$ vs. $10{,}000\ \text{kPa}$ actual).

---

## 5. Nonreacting gas mixtures: composition, P-v-T models, and mixture properties

### 5.1 Composition: mass fraction, mole fraction, and apparent molar mass

A nonreacting gas mixture of $k$ components is completely specified once we know either its **gravimetric analysis** (mass of each component) or its **molar / volumetric analysis** (moles or volume of each component) *(Çengel Ch. 13, p. 688; Capote & Mandawe, p. 17)*:

$$m_m = \sum_{i=1}^{k} m_i \qquad\text{and}\qquad N_m = \sum_{i=1}^{k} N_i$$

> [!info] Mass fraction ($\text{mf}_i$) and mole fraction ($y_i$)
> The **mass fraction** $\text{mf}_i = m_i / m_m$ is the ratio of component $i$'s mass to total mixture mass. The **mole fraction** $y_i = N_i / N_m$ is the ratio of component $i$'s moles to total mixture moles. Both satisfy $\sum_{i=1}^k \text{mf}_i = 1$ and $\sum_{i=1}^k y_i = 1$.
>
> Conversion: $\text{mf}_i = y_i \dfrac{M_i}{M_m}$
>
> *(Çengel Ch. 13, pp. 688–689)*

The **apparent (average) molar mass** $M_m$ and **mixture gas constant** $R_m$ relate total mass to total moles *(Çengel Ch. 13, p. 688)*:

$$M_m = \frac{m_m}{N_m} = \sum_{i=1}^{k} y_i M_i = \frac{1}{\sum_{i=1}^{k} (\text{mf}_i / M_i)} \qquad\text{and}\qquad R_m = \frac{R_u}{M_m} = \sum_{i=1}^{k} \text{mf}_i R_i$$

> [!tip] Quick fact
> To convert **gravimetric (%) $\to$ molar (%)**, assume $100\ \text{kg}$ of mixture, divide each mass by its molar mass ($N_i = m_i / M_i$), sum to get $N_m$, and take $y_i = N_i / N_m$. To convert **molar (%) $\to$ gravimetric (%)**, assume $100\ \text{kmol}$, multiply each $N_i$ by $M_i$, sum to get $m_m$, and take $\text{mf}_i = m_i / m_m$. Never substitute a mass fraction where a mole fraction is required. *(Çengel Ch. 13, pp. 688–689; Capote & Mandawe, p. 17)*

### 5.2 $P$-$v$-$T$ behavior: Dalton's law, Amagat's law, and Kay's rule

![[1.4-05-gas-mixtures.png|480]]
*Left: Dalton's law of additive pressures (each gas alone at $V_m, T_m$) vs. Amagat's law of additive volumes (each gas alone at $P_m, T_m$). Right: gravimetric vs. molar fractions for Worked Example 8 ($\text{O}_2, \text{N}_2, \text{CH}_4$); light $\text{CH}_4$ ($M = 16$) holds a larger mole fraction ($73.4\%$) than mass fraction ($60.0\%$). Data from Çengel Example 13-1.*

Two classical models predict mixture $P$-$v$-$T$ behavior *(Çengel Ch. 13, pp. 690–691; Capote & Mandawe, pp. 8, 17)*:

> [!info] Dalton's law of additive pressures
> The total pressure of a gas mixture equals the sum of the pressures each component gas would exert if it existed alone at the mixture temperature $T_m$ and mixture volume $V_m$.
>
> Formula: $P_m = \sum_{i=1}^{k} P_i(T_m, V_m)$ ($P_i$ = component pressure; called **partial pressure** for ideal gases)
>
> *(Çengel Ch. 13, pp. 690–691; Capote & Mandawe, p. 8)*

> [!info] Amagat's law of additive volumes
> The total volume of a gas mixture equals the sum of the volumes each component gas would occupy if it existed alone at the mixture temperature $T_m$ and mixture pressure $P_m$.
>
> Formula: $V_m = \sum_{i=1}^{k} V_i(T_m, P_m)$ ($V_i$ = component volume; called **partial volume** for ideal gases)
>
> *(Çengel Ch. 13, pp. 690–691; Capote & Mandawe, p. 17)*

For **ideal-gas mixtures**, molecules do not interact, so Dalton's and Amagat's laws hold **exactly** and the **pressure fraction**, **volume fraction**, and **mole fraction** are identical *(Çengel Ch. 13, p. 691)*:

$$\frac{P_i}{P_m} = \frac{V_i}{V_m} = \frac{N_i}{N_m} = y_i \implies P_i = y_i P_m \quad\text{and}\quad V_i = y_i V_m$$

For **real-gas mixtures**, Dalton's and Amagat's laws hold only approximately, and $P_m V_m = Z_m N_m R_u T_m$ uses the weighted mixture compressibility factor *(Çengel Ch. 13, pp. 692–693)*:

$$Z_m = \sum_{i=1}^{k} y_i Z_i$$

where each $Z_i$ is evaluated at $(T_m, V_m)$ under Dalton's law (better at low pressure) or at $(T_m, P_m)$ under Amagat's law (more accurate at high pressure because evaluating $Z_i$ at total $P_m$ accounts for intermolecular spacing). Alternatively, **Kay's rule** treats the mixture as a single pseudopure gas (within $\approx 10\%$ accuracy) with pseudocritical properties *(Çengel Ch. 13, pp. 692–693)*:

$$P'_{\text{cr},m} = \sum_{i=1}^{k} y_i P_{\text{cr},i} \qquad\text{and}\qquad T'_{\text{cr},m} = \sum_{i=1}^{k} y_i T_{\text{cr},i}$$

### 5.3 Extensive and intensive properties of gas mixtures

Extensive properties ($U, H, S$) always add directly across components. Intensive properties per unit mass use **mass-fraction** weighting, whereas molar intensive properties use **mole-fraction** weighting *(Çengel Ch. 13, pp. 695–696; Capote & Mandawe, p. 17)*:

$$u_m = \sum_{i=1}^{k} \text{mf}_i u_i, \qquad h_m = \sum_{i=1}^{k} \text{mf}_i h_i, \qquad c_{v,m} = \sum_{i=1}^{k} \text{mf}_i c_{v,i}, \qquad c_{p,m} = \sum_{i=1}^{k} \text{mf}_i c_{p,i}$$

$$\bar{u}_m = \sum_{i=1}^{k} y_i \bar{u}_i, \qquad \bar{h}_m = \sum_{i=1}^{k} y_i \bar{h}_i, \qquad \bar{c}_{v,m} = \sum_{i=1}^{k} y_i \bar{c}_{v,i}, \qquad \bar{c}_{p,m} = \sum_{i=1}^{k} y_i \bar{c}_{p,i}$$

Once $c_{p,m}$ and $c_{v,m}$ are found on a mass basis, the mixture still obeys $R_m = c_{p,m} - c_{v,m}$ and $k_m = c_{p,m} / c_{v,m}$. By the **Gibbs-Dalton law**, each ideal-gas component behaves as if it alone occupied $V_m$ at $T_m$, so its entropy change uses its **partial pressure** $P_i = y_i P_m$:

$$\Delta s_i \approx c_{p,i} \ln\frac{T_2}{T_1} - R_i \ln\frac{P_{i,2}}{P_{i,1}}$$

When $k$ initially separated ideal gases at the same $T$ and $P$ mix adiabatically at constant volume (or constant $P, T$), each component expands irreversibly from $P$ to $P_i = y_i P$ and creates an **entropy of mixing** *(Çengel Ch. 13, pp. 697, 699)*:

$$\Delta S_{\text{mix}} = -R_u \sum_{i=1}^{k} N_i \ln y_i > 0$$

> [!example] Worked Example 8. Mass and mole fractions of a gas mixture (Çengel Example 13-1)
> A gas mixture consists of $3\ \text{kg}$ of $\text{O}_2$, $5\ \text{kg}$ of $\text{N}_2$, and $12\ \text{kg}$ of $\text{CH}_4$. Determine (a) the mass fraction of each component, (b) the mole fraction of each component, and (c) the average molar mass and gas constant of the mixture. *(Çengel Ch. 13, pp. 689–690)*
>
> **Basis.** $M_{\text{O}_2} = 32\ \text{kg/kmol}$, $M_{\text{N}_2} = 28\ \text{kg/kmol}$, $M_{\text{CH}_4} = 16\ \text{kg/kmol}$; $R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})$.
>
> **Step 1. (a) Total mass and mass fractions.**
> $$m_m = 3 + 5 + 12 = 20\ \text{kg}$$
> $$\text{mf}_{\text{O}_2} = \frac{3}{20} = 0.15, \qquad \text{mf}_{\text{N}_2} = \frac{5}{20} = 0.25, \qquad \text{mf}_{\text{CH}_4} = \frac{12}{20} = 0.60$$
>
> **Step 2. (b) Mole numbers and mole fractions.**
> $$N_{\text{O}_2} = \frac{3\ \text{kg}}{32\ \text{kg/kmol}} = 0.0938\ \text{kmol}, \qquad N_{\text{N}_2} = \frac{5\ \text{kg}}{28\ \text{kg/kmol}} = 0.1786\ \text{kmol}, \qquad N_{\text{CH}_4} = \frac{12\ \text{kg}}{16\ \text{kg/kmol}} = 0.7500\ \text{kmol}$$
> $$N_m = 0.0938 + 0.1786 + 0.7500 = 1.0223\ \text{kmol}$$
> $$y_{\text{O}_2} = \frac{0.0938}{1.0223} = 0.0917, \qquad y_{\text{N}_2} = \frac{0.1786}{1.0223} = 0.1747, \qquad y_{\text{CH}_4} = \frac{0.7500}{1.0223} = 0.7336$$
>
> **Step 3. (c) Apparent molar mass and mixture gas constant.**
> $$M_m = \frac{m_m}{N_m} = \frac{20\ \text{kg}}{1.0223\ \text{kmol}} = 19.56\ \text{kg/kmol}$$
> $$R_m = \frac{R_u}{M_m} = \frac{8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})}{19.56\ \text{kg/kmol}} = 0.425\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> > [!success] Answer
> > (a) $\text{mf} = (0.15,\ 0.25,\ 0.60)$; (b) $y = (0.0917,\ 0.1747,\ 0.7336)$; (c) $M_m = 19.56\ \text{kg/kmol}$, $R_m = 0.425\ \text{kJ}/(\text{kg}\cdot\text{K})$. (Çengel rounds $N_i$ to 3 decimal places and reports $19.6\ \text{kg/kmol}$ and $0.424\ \text{kJ}/(\text{kg}\cdot\text{K})$.)

> [!example] Worked Example 9. Partial pressures and specific heats from gravimetric analysis (Board-format gas mixture problem)
> A gas mixture at $101\ \text{kPaa}$ and $25{}^\circ\text{C}$ has a gravimetric (mass) analysis of $35\%\ \text{CO}_2$ and $65\%\ \text{N}_2$. Determine (a) the partial pressure of $\text{CO}_2$, (b) the apparent molar mass and gas constant of the mixture, and (c) the mixture $c_{p,m}$, $c_{v,m}$, and $k_m$.
>
> **Basis.** $1\ \text{kg}$ mixture basis; ideal-gas mixture; $M_{\text{CO}_2} = 44\ \text{kg/kmol}$, $M_{\text{N}_2} = 28\ \text{kg/kmol}$; from Table A-2a, $c_{p,\text{CO}_2} = 0.846$, $c_{v,\text{CO}_2} = 0.657$, $c_{p,\text{N}_2} = 1.039$, $c_{v,\text{N}_2} = 0.743\ \text{kJ}/(\text{kg}\cdot\text{K})$.
>
> **Step 1. Convert mass fractions to mole fractions.**
> $$N_{\text{CO}_2} = \frac{0.35\ \text{kg}}{44\ \text{kg/kmol}} = 0.007955\ \text{kmol}, \qquad N_{\text{N}_2} = \frac{0.65\ \text{kg}}{28\ \text{kg/kmol}} = 0.023214\ \text{kmol}$$
> $$N_m = 0.007955 + 0.023214 = 0.031169\ \text{kmol}$$
> $$y_{\text{CO}_2} = \frac{0.007955}{0.031169} = 0.2552, \qquad y_{\text{N}_2} = \frac{0.023214}{0.031169} = 0.7448$$
>
> **Step 2. Partial pressure of $\text{CO}_2$ via Dalton's law.**
> $$P_{\text{CO}_2} = y_{\text{CO}_2} P_m = (0.2552)(101\ \text{kPaa}) = 25.78\ \text{kPaa}$$
>
> **Step 3. Apparent molar mass, $R_m$, and mixture specific heats (mass-weighted).**
> $$M_m = \frac{1\ \text{kg}}{0.031169\ \text{kmol}} = 32.08\ \text{kg/kmol}, \qquad R_m = \frac{8.31447}{32.083} = 0.2592\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$c_{p,m} = 0.35(0.846) + 0.65(1.039) = 0.9715\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$c_{v,m} = 0.35(0.657) + 0.65(0.743) = 0.7129\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
> $$k_m = \frac{c_{p,m}}{c_{v,m}} = \frac{0.9715}{0.7129} = 1.363$$
>
> > [!success] Answer
> > (a) $P_{\text{CO}_2} = 25.78\ \text{kPaa}$; (b) $M_m = 32.08\ \text{kg/kmol}$, $R_m = 0.2592\ \text{kJ}/(\text{kg}\cdot\text{K})$; (c) $c_{p,m} = 0.9715\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_{v,m} = 0.7129\ \text{kJ}/(\text{kg}\cdot\text{K})$, $k_m = 1.363$.

> [!example] Worked Example 10. Nonideal gas-mixture volume via Kay's rule and Amagat's law (Çengel Example 13-2)
> A rigid tank contains $2\ \text{kmol}$ of $\text{N}_2$ and $6\ \text{kmol}$ of $\text{CO}_2$ at $300\ \text{K}$ and $15\ \text{MPa}$. Estimate the tank volume using (a) the ideal-gas equation, (b) Kay's rule, and (c) compressibility factors with Amagat's law. *(Çengel Ch. 13, pp. 693–694)*
>
> **Basis.** Table A-1: $\text{N}_2$ ($T_{\text{cr}} = 126.2\ \text{K}$, $P_{\text{cr}} = 3.39\ \text{MPa}$); $\text{CO}_2$ ($T_{\text{cr}} = 304.2\ \text{K}$, $P_{\text{cr}} = 7.39\ \text{MPa}$). $N_m = 2 + 6 = 8\ \text{kmol}$, $y_{\text{N}_2} = 0.25$, $y_{\text{CO}_2} = 0.75$.
>
> **Step 1. (a) Ideal-gas volume.**
> $$V_{\text{ideal}} = \frac{N_m R_u T_m}{P_m} = \frac{(8\ \text{kmol})(8.314\ \text{kPa}\cdot\text{m}^3/(\text{kmol}\cdot\text{K}))(300\ \text{K})}{15{,}000\ \text{kPa}} = 1.330\ \text{m}^3$$
>
> **Step 2. (b) Kay's rule (pseudocritical properties).**
> $$T'_{\text{cr},m} = 0.25(126.2\ \text{K}) + 0.75(304.2\ \text{K}) = 259.7\ \text{K}$$
> $$P'_{\text{cr},m} = 0.25(3.39\ \text{MPa}) + 0.75(7.39\ \text{MPa}) = 6.39\ \text{MPa}$$
> $$T_R = \frac{300}{259.7} = 1.16, \qquad P_R = \frac{15}{6.39} = 2.35 \implies Z_m \approx 0.49 \text{ (Fig. A-15b)}$$
> $$V_m = Z_m V_{\text{ideal}} = (0.49)(1.330\ \text{m}^3) = 0.652\ \text{m}^3$$
>
> **Step 3. (c) Amagat's law with individual compressibility factors at $(T_m, P_m)$.**
> $\text{N}_2$: $T_{R,\text{N}_2} = 300/126.2 = 2.38$, $P_{R,\text{N}_2} = 15/3.39 = 4.42 \implies Z_{\text{N}_2} \approx 1.02$
> $\text{CO}_2$: $T_{R,\text{CO}_2} = 300/304.2 = 0.99$, $P_{R,\text{CO}_2} = 15/7.39 = 2.03 \implies Z_{\text{CO}_2} \approx 0.30$
> $$Z_m = y_{\text{N}_2} Z_{\text{N}_2} + y_{\text{CO}_2} Z_{\text{CO}_2} = 0.25(1.02) + 0.75(0.30) = 0.48$$
> $$V_m = Z_m V_{\text{ideal}} = (0.48)(1.330\ \text{m}^3) = 0.638\ \text{m}^3$$
>
> > [!success] Answer
> > (a) $1.330\ \text{m}^3$ (ideal gas, overpredicts by $>100\%$); (b) $0.652\ \text{m}^3$ (Kay's rule); (c) $0.638\ \text{m}^3$ (Amagat + $Z$).

---

## 6. Self-checks

> [!question]- 1. An air tank reads $30\ \text{psig}$ at $50{}^\circ\text{F}$ when ambient pressure is $14.7\ \text{psia}$. If the tank warms to $100{}^\circ\text{F}$ with no leaks, does the gauge pressure double?
> > [!success]- Answer
> > No. Two traps apply: both pressure and temperature must be **absolute**. First, $T_1 = 50 + 460 = 510{}^\circ\text{R}$ and $T_2 = 100 + 460 = 560{}^\circ\text{R}$ (absolute temperature increases by less than $10\%$, not double). Second, $P_1 = 30 + 14.7 = 44.7\ \text{psia}$, so $P_2 = 44.7(560/510) = 49.08\ \text{psia}$ and $P_{\text{gage},2} = 49.08 - 14.7 = 34.4\ \text{psig}$.

> [!question]- 2. Which gas holds more mass in a $1\ \text{m}^3$ bottle at $200\ \text{kPa}$ and $300\ \text{K}$: helium ($M = 4$) or argon ($M = 40$), and which has the larger gas constant $R$?
> > [!success]- Answer
> > By Avogadro's law, both bottles hold the same number of moles $N = PV/(R_u T)$. Since $m = M N$, argon holds $10$ times the mass of helium. Conversely, $R = R_u / M$, so helium has $10$ times the gas constant of argon ($2.077$ vs. $0.208\ \text{kJ}/(\text{kg}\cdot\text{K})$).

> [!question]- 3. Why is $\Delta u = c_{v,\text{avg}}(T_2 - T_1)$ valid during a constant-pressure expansion of an ideal gas?
> > [!success]- Answer
> > Because $u$ is a state property that depends on temperature alone for an ideal gas ($u = u(T)$). Changing $P$ or $V$ at the same endpoints $T_1$ and $T_2$ produces the exact same $\Delta u$. The symbol $c_v$ only identifies the slope $du/dT$; it does not restrict the formula to constant-volume paths.

> [!question]- 4. Suppose a real gas at moderate pressure and near-critical temperature has $Z = 0.75$. Is its actual specific volume larger or smaller than $RT/P$, and why?
> > [!success]- Answer
> > Smaller ($v_{\text{actual}} = 0.75\,v_{\text{ideal}}$). When $Z < 1$, attractive intermolecular forces pull molecules closer together than an ideal gas would permit, which shrinks the volume at a given $T$ and $P$. At much higher pressures, molecular size dominates and pushes $Z > 1$.

> [!question]- 5. You are given $P = 2.0\ \text{MPa}$ and specific volume $v = 0.08\ \text{m}^3/\text{kg}$ for a real gas, but temperature $T$ is unknown. Which reduced variables let you read the compressibility chart without trial-and-error?
> > [!success]- Answer
> > Reduced pressure $P_R = P/P_{\text{cr}}$ and **pseudo-reduced specific volume** $v_R = v/(R T_{\text{cr}}/P_{\text{cr}})$. Plotting the intersection of $P_R$ and $v_R$ on Fig. A-15 gives $T_R$ directly, from which $T = T_R T_{\text{cr}}$.

> [!question]- 6. For an ideal-gas mixture of $50\%\ \text{H}_2$ ($M = 2$) and $50\%\ \text{O}_2$ ($M = 32$) by **mass**, which gas exerts the higher partial pressure?
> > [!success]- Answer
> > Hydrogen, by a $16:1$ ratio! Equal mass means $N_{\text{H}_2}/N_{\text{O}_2} = (0.5/2)/(0.5/32) = 16$, so $y_{\text{H}_2} = 16/17 = 94.1\%$ and $P_{\text{H}_2} = 0.941 P_m$. Partial pressure follows **mole fraction**, never mass fraction.

> [!question]- 7. A mixture of $1\ \text{kmol}$ $\text{N}_2$ and $1\ \text{kmol}$ $\text{O}_2$ at $300\ \text{K}$ is compressed isothermally from $100\ \text{kPa}$ to $300\ \text{kPa}$ without changing composition. What pressure ratio goes into $\Delta s_i$ for each gas?
> > [!success]- Answer
> > Either $P_{i,2}/P_{i,1}$ or $P_{m,2}/P_{m,1}$, which are equal here ($300/100 = 3$) because $y_i$ stays constant ($P_{i,2}/P_{i,1} = (y_i P_{m,2})/(y_i P_{m,1})$). Whenever mole fractions *change* (during mixing or separation), you must use the individual partial pressures $P_{i,2}/P_{i,1}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Gas laws & fixed-mass vs. tank charge/discharge
- **Spot it:** Words like *rigid tank*, *tire*, *cylinder*, *bled/leaked/added*, or changing $(P, V, T)$ between state 1 and state 2.
- **3-Minute Steps:**
  1. Convert every pressure to **absolute** ($P_{\text{abs}} = P_{\text{atm}} + P_{\text{gage}}$ or $P_{\text{atm}} - P_{\text{vac}}$) and every temperature to **Kelvin** ($t + 273.15$ or $+273$) or **Rankine** ($t + 460$).
  2. Check whether **mass is constant**: if sealed, write $\dfrac{P_1 V_1}{T_1} = \dfrac{P_2 V_2}{T_2}$ and drop whichever variable ($P, V,$ or $T$) stays fixed.
  3. If mass enters or leaves (tank bled/charged), compute $m_1 = \dfrac{P_1 V_1}{R T_1}$ and $m_2 = \dfrac{P_2 V_2}{R T_2}$ separately, then subtract $\Delta m = |m_2 - m_1|$.
- **Traps & conventions:** Never plug ${}^\circ\text{C}$, ${}^\circ\text{F}$, or `psig`/`kPag` straight into $PV = mRT$ or ratio laws; never use $P_1 V_1/T_1 = P_2 V_2/T_2$ when mass leaks or is vented.
- **Sanity check:** Heating at constant volume raises absolute pressure in proportion to $T_2/T_1$; venting half the mass at constant $T$ halves the absolute pressure.

### Pattern 2: Characteristic gas constant $R$, molar mass $M$, and $c_p, c_v, k$
- **Spot it:** Given any two of $(M, R, c_p, c_v, k)$, asked for the remaining properties or for $\Delta U, \Delta H$.
- **3-Minute Steps:**
  1. From $M$: $R = R_u / M$ ($R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})$ or $1545\ \text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R})$).
  2. From $R$ and $k$: $c_v = \dfrac{R}{k - 1}$ and $c_p = \dfrac{kR}{k - 1} = c_v + R$.
  3. From $c_p$ and $c_v$: $R = c_p - c_v$ and $k = c_p / c_v$.
  4. If English units mix $\text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$ and $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$, convert via $1\ \text{Btu} = 778.17\ \text{ft}\cdot\text{lbf}$ (memorize $R_{\text{air}} = 53.34\ \text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R}) = 0.06855\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$).
- **Traps & conventions:** Lower-case $k$ is $c_p/c_v$ (capital $\text{K}$ is Kelvin); $1545$ is per **lbmol**, so always divide by $M$ before multiplying by mass in $\text{lbm}$.
- **Sanity check:** Always verify $c_p > c_v$, $k > 1$ ($1.67$ monatomic, $1.40$ diatomic, $\approx 1.3$ triatomic), and $c_p - c_v = R$.

### Pattern 3: Internal energy, enthalpy, and entropy changes ($\Delta U, \Delta H, \Delta S$)
- **Spot it:** Gas heated or cooled between $T_1$ and $T_2$, asked for $\Delta U$, $\Delta H$, or $\Delta S$.
- **3-Minute Steps:**
  1. Compute $\Delta T = T_2 - T_1$ (differences in ${}^\circ\text{C}$ equal differences in $\text{K}$; differences in ${}^\circ\text{F}$ equal differences in ${}^\circ\text{R}$).
  2. Compute $\Delta U = m c_v \Delta T$ and $\Delta H = m c_p \Delta T$ regardless of process path.
  3. For $\Delta S$, always use the **two-term** formula with **absolute** temperatures: $\Delta S = m c_v \ln(T_2/T_1) + m R \ln(V_2/V_1) = m c_p \ln(T_2/T_1) - m R \ln(P_2/P_1)$.
- **Traps & conventions:** Using $\Delta S = m c \ln(T_2/T_1)$ alone drops the pressure/volume term and fails for isothermal or general processes; inside $\ln(T_2/T_1)$, $T$ must be absolute ($\text{K}$ or ${}^\circ\text{R}$).
- **Sanity check:** $\Delta H / \Delta U = k$ for constant specific heats; heating raises $U$ and $H$ together.

### Pattern 4: Compressibility factor $Z$ and real-gas EOS
- **Spot it:** High-pressure gas or vapor near saturation, critical properties $(P_{\text{cr}}, T_{\text{cr}})$ given, or named EOS (Van der Waals, Redlich-Kwong, Beattie-Bridgeman, BWR).
- **3-Minute Steps:**
  1. Compute $P_R = P/P_{\text{cr}}$ and $T_R = T/T_{\text{cr}}$ (or $v_R = v/(R T_{\text{cr}}/P_{\text{cr}})$ if $v$ is given).
  2. Read $Z$ from the generalized chart, then compute $v = Z R T / P$ (or $P = Z R T / v$).
  3. For Van der Waals $P$ given $(T, v)$, evaluate $a = \frac{27 R^2 T_{\text{cr}}^2}{64 P_{\text{cr}}}$ and $b = \frac{R T_{\text{cr}}}{8 P_{\text{cr}}}$, then $P = \frac{RT}{v - b} - \frac{a}{v^2}$.
- **Traps & conventions:** Keep units of $a$ and $b$ consistent on either a **mass** basis ($R, v$) or **molar** basis ($R_u, \bar{v}$); Beattie-Bridgeman and BWR table constants in Çengel Table 3-4 require **kPa**, **$\text{m}^3/\text{kmol}$**, and **K**.
- **Sanity check:** If $P_R < 0.05$ or $T_R > 2$, $Z$ must sit close to $1.0$; near $P_R \approx 1, T_R \approx 1$, $Z$ drops well below $1$.

### Pattern 5: Gas mixtures (gravimetric vs. volumetric analysis & partial pressures)
- **Spot it:** Mixture percentages "by weight/mass" or "by volume/mole", asked for partial pressure $P_i$, $M_m$, $R_m$, or mixture $c_{p,m}, c_{v,m}, k_m$.
- **3-Minute Steps:**
  1. **Volumetric = Mole = Pressure fraction ($y_i$).** If percentages are by volume/mole, $P_i = y_i P_m$ and $M_m = \sum y_i M_i$ immediately.
  2. **Gravimetric (by mass) given:** Assume $100\ \text{kg}$ (or $1\ \text{kg}$), divide each mass by $M_i$ to get moles $N_i$, sum $N_m = \sum N_i$, then $y_i = N_i / N_m$, $M_m = m_m / N_m$, $R_m = R_u / M_m$, and $P_i = y_i P_m$.
  3. **Mixture specific heats:** Always use **mass fractions** with mass-based $c_p, c_v$: $c_{p,m} = \sum \text{mf}_i c_{p,i}$, $c_{v,m} = \sum \text{mf}_i c_{v,i}$, then $k_m = c_{p,m}/c_{v,m}$.
- **Traps & conventions:** Never multiply total pressure by a **mass fraction** to get partial pressure; never multiply mass-based $c_{p,i}$ ($\text{kJ}/(\text{kg}\cdot\text{K})$) by a **mole fraction**.
- **Sanity check:** $M_m$ must lie strictly between the smallest and largest $M_i$; $\sum P_i = P_m$; light gases ($\text{H}_2, \text{He}, \text{CH}_4$) have a much larger mole fraction than mass fraction.

---

## Appendix A. Formula sheet

| Group | Relation | Symbols & Units (SI / English) |
|---|---|---|
| **Ideal-gas EOS** | $Pv = RT$, $\quad PV = mRT = N R_u T$, $\quad P\bar{v} = R_u T$ | $P$ abs. ($\text{kPa}$ / $\text{psia}$), $V$ ($\text{m}^3$ / $\text{ft}^3$), $T$ abs. ($\text{K}$ / ${}^\circ\text{R}$) |
| **Gas constants** | $R = \dfrac{R_u}{M}$, $\quad m = MN$ | $R_u = 8.31447\ \text{kJ}/(\text{kmol}\cdot\text{K}) = 1545.37\ \text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R})$ |
| **Combined & classical laws** | $\dfrac{P_1 V_1}{T_1} = \dfrac{P_2 V_2}{T_2}$ ($P_1 V_1 = P_2 V_2$; $\dfrac{V_1}{T_1} = \dfrac{V_2}{T_2}$; $\dfrac{P_1}{T_1} = \dfrac{P_2}{T_2}$) | Fixed mass ($m_1 = m_2$); $P, T$ absolute |
| **Avogadro's law** | $\dfrac{m_1}{m_2} = \dfrac{M_1}{M_2}$, $\quad \dfrac{R_1}{R_2} = \dfrac{M_2}{M_1}$ | Equal $P, T, V \implies N_1 = N_2$ |
| **Specific heats & Mayer** | $c_p - c_v = R$, $\quad k = \dfrac{c_p}{c_v}$, $\quad c_v = \dfrac{R}{k-1}$, $\quad c_p = \dfrac{kR}{k-1}$ | $c_p, c_v, R$ in $\text{kJ}/(\text{kg}\cdot\text{K})$ or $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$; $k$ dimensionless |
| **Ideal-gas $\Delta u, \Delta h, \Delta s$** | $\Delta u = c_{v,\text{avg}}\Delta T$, $\quad \Delta h = c_{p,\text{avg}}\Delta T$, $\quad \Delta s = c_p\ln\dfrac{T_2}{T_1} - R\ln\dfrac{P_2}{P_1}$ | Valid for any process of an ideal gas |
| **Compressibility & reduced** | $Z = \dfrac{Pv}{RT} = \dfrac{v_{\text{actual}}}{v_{\text{ideal}}}$, $\quad P_R = \dfrac{P}{P_{\text{cr}}}$, $\quad T_R = \dfrac{T}{T_{\text{cr}}}$, $\quad v_R = \dfrac{v}{RT_{\text{cr}}/P_{\text{cr}}}$ | $Z, P_R, T_R, v_R$ dimensionless |
| **Van der Waals EOS** | $\left(P + \dfrac{a}{v^2}\right)(v - b) = RT$, $\quad a = \dfrac{27 R^2 T_{\text{cr}}^2}{64 P_{\text{cr}}}$, $\quad b = \dfrac{R T_{\text{cr}}}{8 P_{\text{cr}}}$ | $a$ ($\text{kPa}\cdot\text{m}^6/\text{kg}^2$), $b$ ($\text{m}^3/\text{kg}$) |
| **Redlich-Kwong EOS** | $P = \dfrac{RT}{v-b} - \dfrac{a}{T^{1/2}v(v+b)}$, $\quad a = \dfrac{0.42748 R^2 T_{\text{cr}}^{2.5}}{P_{\text{cr}}}$, $\quad b = \dfrac{0.08664 R T_{\text{cr}}}{P_{\text{cr}}}$ | Two-constant EOS; gas phase |
| **Beattie-Bridgeman EOS** | $P = \dfrac{R_u T}{\bar{v}^2}\left(1 - \dfrac{c}{\bar{v} T^3}\right)(\bar{v} + B) - \dfrac{A}{\bar{v}^2}$, $A = A_0\left(1-\dfrac{a}{\bar{v}}\right)$, $B = B_0\left(1-\dfrac{b}{\bar{v}}\right)$ | $\bar{v}$ ($\text{m}^3/\text{kmol}$), $P$ ($\text{kPa}$), $T$ ($\text{K}$) |
| **Mixture composition** | $\text{mf}_i = \dfrac{m_i}{m_m}$, $\quad y_i = \dfrac{N_i}{N_m} = \dfrac{P_i}{P_m} = \dfrac{V_i}{V_m}$, $\quad \text{mf}_i = y_i \dfrac{M_i}{M_m}$ | $\sum \text{mf}_i = 1$, $\sum y_i = 1$ |
| **Mixture $M_m, R_m, c_{p,m}, c_{v,m}$** | $M_m = \sum y_i M_i = \dfrac{1}{\sum (\text{mf}_i/M_i)}$, $\quad R_m = \dfrac{R_u}{M_m}$, $\quad c_{p,m} = \sum \text{mf}_i c_{p,i}$ | Mass fractions with mass-based $c_p, c_v$; mole fractions with $\bar{c}_p, \bar{c}_v$ |
| **Real-gas mixtures** | $Z_m = \sum y_i Z_i$, $\quad P'_{\text{cr},m} = \sum y_i P_{\text{cr},i}$, $\quad T'_{\text{cr},m} = \sum y_i T_{\text{cr},i}$ | Kay's rule & Amagat/Dalton models |

---

## Appendix B. Board traps

1. **Gauge vs. absolute pressure in gas laws:** Substituting `psig` or `kPag` into $PV = mRT$ or $P_1/T_1 = P_2/T_2$ produces large errors; always add $P_{\text{atm}}$ ($101.325\ \text{kPa}$ or $14.7\ \text{psia}$ unless local $P_{\text{atm}}$ is stated).
2. **Celsius/Fahrenheit in $PV = mRT$:** Only temperature *differences* ($\Delta T$) match between ${}^\circ\text{C}$ and $\text{K}$ (or ${}^\circ\text{F}$ and ${}^\circ\text{R}$); ratios and $PV = mRT$ always require $\text{K}$ or ${}^\circ\text{R}$.
3. **Applying $P_1 V_1/T_1 = P_2 V_2/T_2$ to a leaking or vented tank:** The combined gas law requires constant mass ($m_1 = m_2$); when gas enters or leaves a tank, solve $m_1$ and $m_2$ separately.
4. **$0.0821$ vs. $0.821$ in $R_u$:** In liter-atmosphere units, $R_u = 0.08206 \approx 0.0821\ \text{L}\cdot\text{atm}/(\text{mol}\cdot\text{K})$, never $0.821$.
5. **$1545\ \text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R})$ is per lbmol, not per lbm:** Always divide $1545.37$ by $M$ before multiplying by mass in $\text{lbm}$; similarly, $J = 778.17\ \text{ft}\cdot\text{lbf}/\text{Btu}$ is needed whenever mixing mechanical work ($\text{ft}\cdot\text{lbf}$) with specific heats ($\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$).
6. **Lower-case $k$ vs. capital $\text{K}$:** $k = c_p/c_v$ is dimensionless ($1.4$ for air), whereas $\text{K}$ is Kelvin.
7. **Gay-Lussac's vs. Charles' law naming:** Constant-volume $P \propto T$ is Gay-Lussac's (Amontons') law; constant-pressure $V \propto T$ is Charles' law, even when older local reviewers group them together.
8. **Assuming $\Delta u = c_v \Delta T$ only works at constant volume:** For an ideal gas, $\Delta u = c_v \Delta T$ and $\Delta h = c_p \Delta T$ hold for **every** process; only $Q$ changes with the path.
9. **Using the one-term entropy formula $\Delta s = c \ln(T_2/T_1)$ for general processes:** Entropy depends on two properties; dropping $-R\ln(P_2/P_1)$ fails on isothermal and polytropic paths.
10. **Treating boiler steam or refrigerants as ideal gases:** Near saturation or the critical point, $Z$ drops far below $1$ and creates $20\text{–}150\%$ error in $v$ or $P$.
11. **Confusing $v_{\text{cr}}$ with $RT_{\text{cr}}/P_{\text{cr}}$ in pseudo-reduced volume:** $v_R$ is normalized by $R T_{\text{cr}}/P_{\text{cr}}$, not by the actual critical volume $v_{\text{cr}}$.
12. **Mixing mass fractions and mole fractions in gas mixtures:** Partial pressure $P_i = y_i P_m$ and partial volume $V_i = y_i V_m$ always use **mole fractions**, whereas mass-based $c_{p,m}$ and $c_{v,m}$ always use **mass fractions**.
13. **Using total mixture pressure in component entropy change:** By Gibbs-Dalton, $\Delta s_i$ requires partial pressures $P_{i,2}/P_{i,1}$, which matters whenever composition changes during mixing or separation.
14. **Using $\text{kg}$ with molar Beattie-Bridgeman / BWR constants:** Çengel Table 3-4 constants require molar specific volume $\bar{v} = Mv$ in $\text{m}^3/\text{kmol}$ and $R_u = 8.314\ \text{kPa}\cdot\text{m}^3/(\text{kmol}\cdot\text{K})$.

---

## Appendix C. Source index

### Çengel & Boles (2015), *Thermodynamics: An Engineering Approach*, 8th ed.

| Chapter & Section | Book pp. (PDF pp.) | Topic | Mapped to pack section |
|---|---|---|---|
| Ch. 3 §3-6 | 135–138 (162–165) | Ideal-gas EOS, $R_u, R, M$, steam error chart, Ex. 3-10 | Section 1 (Worked Example 1) |
| Ch. 3 §3-7 | 138–141 (165–168) | Compressibility factor $Z$, $P_R, T_R, v_R$, Ex. 3-11, Ex. 3-12 | Section 3 (Worked Examples 5, 6) |
| Ch. 3 §3-8 | 141–146 (168–173) | Van der Waals, Beattie-Bridgeman, BWR, Virial EOS, Ex. 3-13 | Section 4 (Worked Example 7) |
| Ch. 4 §4-4 | 176–183 (203–210) | Ideal-gas $u(T), h(T), c_v, c_p, k$, Mayer's relation, Ex. 4-7 | Section 2 (Worked Example 3) |
| Ch. 13 §13-1 | 687–690 (714–717) | Mixture mass/mole fractions, $M_m, R_m$, Ex. 13-1 | Section 5.1 (Worked Example 8) |
| Ch. 13 §13-2 | 690–695 (717–722) | Dalton's & Amagat's laws, Kay's rule, $Z_m$, Ex. 13-2 | Section 5.2 (Worked Example 10) |
| Ch. 13 §13-3 | 695–701 (722–728) | Mixture $u, h, s, c_v, c_p$, Gibbs-Dalton, entropy of mixing | Section 5.3 |
| App. 1 Tables A-1, A-2a | 898–899 (925–926) | Critical properties, $M, R, c_p, c_v, k$ of common gases | Section 2 table, Examples 3–10 |

### Capote & Mandawe, *Power Plant Engineering Reviewer* (carried over from prior note)

| Reviewer page | Topic | Mapped to pack section |
|---|---|---|
| p. 6 | Perfect gas definition, $PV = mRT$, $R_u$, $R_{\text{O}_2}$, $R_{\text{air}}$ | Section 1.1 |
| p. 7 | $C_p - C_v = R$, $k$, Boyle's, Charles', Gay-Lussac's, general gas law | Sections 1.2, 2.3 |
| p. 8 | Dalton's law, Avogadro's law, $m_1/m_2$ and $R_1/R_2$ ratios | Sections 1.2, 5.2 |
| p. 17 | Gravimetric vs. volumetric analysis, Amagat's law, mixture specific heats | Sections 5.1–5.3 |

[^capote-lbmol]: The prior course note (following Capote & Mandawe, p. 6) printed $1545\ \text{ft}\cdot\text{lb}_f/({}^\circ\text{R})$ without `lbmol` in the denominator while dividing by molecular weight in $\text{lb}_m/\text{lbmol}$. The exact dimension is $\text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R})$.

[^charles-gaylussac]: Several Philippine board reviewers group both constant-pressure ($V/T = C$) and constant-volume ($P/T = C$) relations under "Charles' law." Standard textbooks distinguish Charles' law (constant $P$) from Gay-Lussac's or Amontons' law (constant $V$).

[^vdw-round]: Çengel Example 3-13 rounds the Van der Waals constants to $a = 0.175\ \text{m}^6\cdot\text{kPa}/\text{kg}^2$ and $b = 0.00138\ \text{m}^3/\text{kg}$, which gives $P = 9471\ \text{kPa}$ ($-5.3\%$ error). Full-precision constants $a = 0.17459$ and $b = 0.001381$ yield $9510\ \text{kPa}$ ($-4.9\%$ error).
