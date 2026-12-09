---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Fluid properties"
subtopic:
  - Density & specific gravity
  - Viscosity
  - Surface tension & other properties
concepts:
  - Fluid versus solid, continuum hypothesis, Knudsen number
  - Density, specific weight, specific volume, specific gravity, API and Baume gravity
  - Bulk modulus of elasticity, compressibility, speed of sound, Mach number
  - Newton's law of viscosity, dynamic and kinematic viscosity, units and conversions
  - Viscosity and temperature, viscosity index, Saybolt seconds
  - Shear force, torque and power in oil films (plates, inclines, pistons, journal bearings)
  - Newtonian and non-Newtonian fluids (Bingham plastic, pseudoplastic, dilatant, power law)
  - Surface tension, pressure in droplets, bubbles and jets
  - Contact angle, capillary rise and depression
  - Vapor pressure, boiling, maximum suction lift, cavitation number
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), Ch. 1, Fundamental Concepts (chapter only; page numbers not checked)"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 2, Properties of Fluids (section titles only; page numbers not checked)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics, slides 2-16 and 22-23, 59-62"
status: unread
board-subject: PIPE
tags:
  - fluid-mechanics
  - reading-pack
  - fluid-properties
  - viscosity
  - surface-tension
  - cavitation
semester: 3rd Year - 1st Semester
needs:
  - "[[Introduction, Systems, and Basic Concepts]]"
---

# Fluid Properties and Fundamentals

> [!abstract] Overview
> - **Section 1:** what a fluid is, why the continuum hypothesis lets density and velocity be treated as smooth functions of position, and the primary dimensions and units used in the rest of the course.
> - **Section 2:** the mass-related properties: density, specific weight, specific volume and specific gravity, with the API and Baume scales for petroleum liquids and the density of gases and mixtures.
> - **Section 3:** compressibility, the bulk modulus of liquids and gases, the speed of sound and the Mach-number criterion for treating a gas flow as incompressible.
> - **Section 4:** viscosity: Newton's law, dynamic and kinematic viscosity, unit conversions, the effect of temperature, and the shear force, torque and power in oil films.
> - **Section 5:** non-Newtonian fluids and the power-law and Bingham models.
> - **Section 6:** surface tension, the pressure inside droplets, bubbles and jets, contact angle and capillary rise or depression.
> - **Section 7:** vapor pressure, boiling, the limit on suction lift, and cavitation.
> - **Worked examples:** twenty-four worked examples with full steps. Statics, Bernoulli and pipe losses are in the neighbouring packs ([[Fluid Statics]], [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Pipe Flow, Losses and Networks]]).

**Sources.** Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed. (2021), Chapter 1, *Fundamental Concepts*; Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*, Chapter 2, *Properties of Fluids* (sections on density and specific gravity, vapor pressure and cavitation, compressibility and speed of sound, viscosity, surface tension and capillary effect). Philippine board conventions and the board-style examples come from the PIPE Reviewer, Day 5 lesson on Fluid Mechanics, cited *(PIPE Reviewer, slide n)*. Theory is written from the standard textbook treatment; the books are cited by chapter, and the property values are the usual rounded table values for water, air and common liquids.

**How to read this pack.** Sections 1 and 2 are definitions and unit work. Section 3 is the first place a derivative of a property appears ($E_v = -V\,dp/dV$). Sections 4 to 7 are the four calculation families the board asks: **shear stress in a film**, **capillary and droplet pressure**, **bulk modulus and speed of sound**, and **vapor pressure and suction lift**. Each family ends in a short procedure in the Board-Exam Solving Guide.

**Assumed background.** Force, pressure and units of mass, length and time ([[Fluid Mechanics (Physics Level)]]); the ideal-gas equation ([[Equations of State; Ideal and Real Gases]]). The earlier whole-course pack [[Fluid Statics, Flow and Pipe Losses]] uses these properties inside larger problems.

**Constants used throughout.** $g = 9.81\ \text{m/s}^2$; water at the standard board condition $\rho_w = 1000\ \text{kg/m}^3$, $\gamma_w = 9.81\ \text{kN/m}^3$ (62.4 lbf/ft$^3$); air $R = 0.287\ \text{kJ/kg}\cdot\text{K}$. Property tables for water at a stated temperature give slightly different densities (998.0 kg/m$^3$ at 20 $^\circ$C); a problem that gives a table value must be solved with it.

---

## 1. Fluids and the continuum

### 1.1 Definition of a fluid

> [!info] Fluid
> A **fluid** is a substance that deforms continuously when a shear stress is applied, however small the stress. At rest a fluid cannot sustain a shear stress; a solid can, and deforms only to a finite angle.
>
> Liquids and gases are the two common fluid states. A **gas** expands to fill its container and has no free surface; a **liquid** occupies a fixed volume, is nearly incompressible, and forms a free surface.
>
> *(Hibbeler, Ch. 1; PIPE Reviewer, slides 2-3)*

![[3.1-02-shear-solid-vs-fluid.png|560]]
*A solid under shear settles at a fixed angle; a fluid keeps deforming for as long as the force acts. Redrawn from the standard textbook illustration.*

Under a steady shear force a fluid does not reach a static deformation. Its layers keep sliding over one another, and the **rate** of deformation, not the amount, is tied to the stress. This is why Section 4 relates shear stress to a velocity gradient and why the statics pack ([[Fluid Statics]]) can assume that the pressure at a point of a fluid at rest acts equally in all directions.

> [!tip] Quick fact
> - Liquid: difficult to compress, a given mass fills a fixed volume, forms a free surface.
> - Gas: compresses easily, fills any container, no free surface.
> - **Ideal (perfect) fluid** in the board lecture: no friction (zero viscosity) and incompressible. No real fluid is ideal; the idealization is used where viscous effects are small. *(PIPE Reviewer, slide 3)*
>
> Fluid statics (ΣF = 0) studies fluids at rest. Fluid dynamics (ΣF = ma) studies fluids in motion, and splits into kinematics (motion without forces) and hydrodynamics (motion with forces). *(PIPE Reviewer, slide 4)*

### 1.2 The continuum hypothesis

A fluid is made of molecules separated by gaps and in constant random motion. Engineering analysis ignores this and treats the fluid as a **continuum**: matter spread without gaps, so that density, pressure, temperature and velocity are smooth functions of position that can be differentiated.

The density at a point is defined as a limit of mass over volume:

$$\rho = \lim_{\delta V \to \delta V^{*}} \frac{\delta m}{\delta V}$$

The limit stops at a small volume $\delta V^{*}$ that still holds a very large number of molecules. If the sampling volume shrinks below that, the count of molecules in it fluctuates and the ratio $\delta m/\delta V$ is no longer a property of the fluid.

![[3.1-01-continuum-density-limit.png|520]]
*Density as a function of sampling size: scattered at molecular scale, steady in the continuum range, and drifting only when the volume is large enough to include real variations of the fluid. Schematic.*

> [!info] Knudsen number
> The **Knudsen number** $Kn = \lambda/L$ compares the **mean free path** $\lambda$ (the average distance a molecule travels between collisions) with the smallest physical dimension $L$ of the problem. The continuum model holds for $Kn < 0.01$.
>
> At sea-level conditions the mean free path of air is of the order of $0.07\ \mu\text{m}$, so a 1 mm duct has $Kn \approx 7\times10^{-5}$ and the continuum assumption is safe. In the upper atmosphere, or in vacuum equipment at very low pressure, $\lambda$ is large and the assumption fails.
>
> *(Cengel and Cimbala, Ch. 1, continuum; mean free path value is the usual textbook figure)*

Liquids have molecular spacings of a few tenths of a nanometre, so the continuum idealization holds for every board problem on liquids.

### 1.3 Primary dimensions and unit systems

Every property in this pack has a dimension built from mass $M$, length $L$, time $T$ and temperature $\Theta$. Writing dimensions is the quickest way to check a formula and is the starting point of [[Dimensional Analysis and Similitude]].

| Property | Symbol | Dimensions | SI unit | English unit |
|---|---|---|---|---|
| Density | $\rho$ | $ML^{-3}$ | kg/m$^3$ | slug/ft$^3$, lbm/ft$^3$ |
| Specific weight | $\gamma$ | $ML^{-2}T^{-2}$ | N/m$^3$ | lbf/ft$^3$ |
| Specific volume | $v$ | $M^{-1}L^{3}$ | m$^3$/kg | ft$^3$/lbm |
| Bulk modulus | $E_v$ | $ML^{-1}T^{-2}$ | Pa | psi |
| Dynamic viscosity | $\mu$ | $ML^{-1}T^{-1}$ | Pa$\cdot$s | lbf$\cdot$s/ft$^2$ |
| Kinematic viscosity | $\nu$ | $L^{2}T^{-1}$ | m$^2$/s | ft$^2$/s |
| Surface tension | $\sigma$ | $MT^{-2}$ | N/m | lbf/ft |
| Vapor pressure | $p_v$ | $ML^{-1}T^{-2}$ | Pa abs | psia |

> [!warning] Mass and weight in English units
> In the English engineering system a pound of mass (lbm) and a pound of force (lbf) are different units, linked by $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$. The slug is the mass that a 1 lbf force accelerates at 1 ft/s$^2$: 1 slug = 32.174 lbm. Density in slug/ft$^3$ goes into $F = ma$ directly; density in lbm/ft$^3$ needs $g_c$.

---

## 2. Mass-related properties

### 2.1 Density, specific weight and specific volume

> [!info] Density
> **Density** $\rho$ is mass per unit volume. **Specific weight** $\gamma$ is weight per unit volume. **Specific volume** $v$ is volume per unit mass, the reciprocal of density.
>
> Formulas: $\rho = m/V$, $\ \gamma = W/V = \rho g$, $\ v = V/m = 1/\rho$
>
> Units: kg/m$^3$; N/m$^3$ (kN/m$^3$); m$^3$/kg
>
> Example: water at 4 $^\circ$C, $\rho = 1000\ \text{kg/m}^3$, $\gamma = 9.81\ \text{kN/m}^3$, $v = 0.001\ \text{m}^3/\text{kg}$.
>
> *(Hibbeler, Ch. 1; Cengel and Cimbala, Ch. 2, density and specific gravity; PIPE Reviewer, slide 5)*

Density depends on temperature in all fluids and on pressure strongly in gases and only weakly in liquids. For water between 0 and 100 $^\circ$C the density changes by about 4 %, with the maximum at 4 $^\circ$C:

| Temperature ($^\circ$C) | 0 | 10 | 20 | 40 | 60 | 80 | 100 |
|---|---|---|---|---|---|---|---|
| $\rho$ of water (kg/m$^3$) | 999.8 | 999.7 | 998.0 | 992.1 | 983.3 | 971.8 | 957.9 |

*Standard saturated-water values, rounded (Cengel and Cimbala, Table A-3).*

> [!tip] Quick fact
> - Water: $\rho = 1000\ \text{kg/m}^3 = 1\ \text{g/cm}^3 = 1\ \text{kg/L} = 62.4\ \text{lbm/ft}^3 = 1.94\ \text{slug/ft}^3$; $\gamma = 9.81\ \text{kN/m}^3 = 62.4\ \text{lbf/ft}^3$.
> - Specific volume of water, about $0.001\ \text{m}^3/\text{kg}$ (1 L/kg).
> - Mercury: SG 13.6, $\rho = 13{,}600\ \text{kg/m}^3$, $\gamma = 133.4\ \text{kN/m}^3$.
> - Air at 101.325 kPa and 20 $^\circ$C: $\rho = 1.204\ \text{kg/m}^3$.

> [!example] Worked Example 1. Density, specific weight, specific gravity and specific volume of a liquid
> A 250 mL sample of a liquid has a mass of 0.205 kg. Find $\rho$, $\gamma$, SG and $v$.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$, water 1000 kg/m$^3$.
>
> **Step 1. Density.**
> $\rho = m/V = 0.205\ \text{kg} / (250\times10^{-6}\ \text{m}^3)$
> $\rho = 820\ \text{kg/m}^3$
>
> **Step 2. Specific weight.**
> $\gamma = \rho g = 820 \times 9.81 = 8044\ \text{N/m}^3$
>
> **Step 3. Specific gravity and specific volume.**
> $\text{SG} = 820/1000 = 0.82$
> $v = 1/820 = 1.22\times10^{-3}\ \text{m}^3/\text{kg}$
>
> > [!success] Answer
> > $\rho = 820\ \text{kg/m}^3$, $\gamma = 8.04\ \text{kN/m}^3$, SG = 0.82, $v = 1.22\times10^{-3}\ \text{m}^3/\text{kg}$.

### 2.2 Specific gravity

> [!info] Specific gravity
> **Specific gravity** (relative density) SG is the ratio of the density of a substance to the density of a reference substance at a stated temperature. For liquids and solids the reference is water; for gases it is usually air.
>
> Formula: $\text{SG} = \rho/\rho_w = \gamma/\gamma_w$
>
> Units: none. SG of a liquid in g/cm$^3$ has the same number as its density.
>
> *(Cengel and Cimbala, Ch. 2; PIPE Reviewer, slide 5 and slide 78)*

SG is dimensionless, so it is the same in every unit system, which is why the board gives liquids by SG. The reference water density is that at 4 $^\circ$C (1000 kg/m$^3$) in most textbooks and that at 15.6 $^\circ$C (60 $^\circ$F, 999.0 kg/m$^3$) for petroleum products; the difference is 0.1 %, below the spread of board answer choices.

> [!warning] 9.81 or 9.807
> The standard gravity is 9.80665 m/s$^2$. Board solutions use 9.81, 9.8 or 9.807 depending on the author. For $\gamma_\text{Hg} = 13.6\times9.81 = 133.42\ \text{kN/m}^3$ against $13.6\times9.807 = 133.38\ \text{kN/m}^3$ the relative difference is 0.03 %, so the choice changes the answer in the fourth digit and almost never the lettered choice. Use 9.81 unless the problem says otherwise.

> [!example] Worked Example 2. Specific volume of a mixture of two liquids
> 120 g of water and 80 g of oil of SG 0.85 are mixed. The liquids do not react and their volumes add. Find the specific volume and density of the mixture.
>
> **Step 1. Volumes.**
> $V_w = 0.120/1000 = 1.200\times10^{-4}\ \text{m}^3$
> $V_o = 0.080/850 = 9.412\times10^{-5}\ \text{m}^3$
> $V = 2.141\times10^{-4}\ \text{m}^3$
>
> **Step 2. Mixture.**
> $v = V/m = 2.141\times10^{-4}/0.200 = 1.071\times10^{-3}\ \text{m}^3/\text{kg}$
> $\rho = 1/v = 934\ \text{kg/m}^3$ (SG 0.934)
>
> > [!success] Answer
> > $v = 1.07\times10^{-3}\ \text{m}^3/\text{kg}$, $\rho = 934\ \text{kg/m}^3$.
>
> The mixture density is **not** the mean of 1000 and 850 (925, which would be right only if equal volumes were mixed). Add masses and add volumes.

> [!note] Instruments
> A **hydrometer** reads SG where the liquid surface cuts its stem; a **Jolly balance** finds the SG of a solid by weighing it in air and in water; a **tensiometer** measures surface tension by the force to detach a ring.

### 2.3 API and Baume gravity

Petroleum products are specified on hydrometer scales that run opposite to SG: the lighter the oil, the higher the number.

> [!info] API gravity
> **API gravity** is the scale of the American Petroleum Institute, referred to 60 $^\circ$F (15.6 $^\circ$C).
>
> Formula: $^\circ\text{API} = \dfrac{141.5}{\text{SG}_{15.6/15.6}} - 131.5$, equivalently $\text{SG} = \dfrac{141.5}{131.5 + {}^\circ\text{API}}$
>
> A liquid of $^\circ\text{API} > 10$ is lighter than water and floats on it; $^\circ\text{API} < 10$ sinks.
>
> *(PIPE Reviewer, slide 78)*

> [!info] Baume gravity
> **Baume gravity** is an older hydrometer scale with different moduli for liquids lighter and heavier than water.
>
> Lighter than water: $^\circ\text{B\'e} = \dfrac{140}{\text{SG}} - 130$. Heavier than water: $^\circ\text{B\'e} = 145 - \dfrac{145}{\text{SG}}$.
>
> The two Baume formulas in use for petroleum (140 and 130) and for acids and brines (145) are not interchangeable; use the form for the liquid in the problem.

![[3.1-03-api-baume-scale.png|520]]
*API and Baume against specific gravity. The two light-liquid scales lie almost on top of each other (the 140/130 pair against 141.5/131.5), and API goes negative above SG 1.0. Plotted from the formulas.*

**Temperature correction.** A petroleum SG is quoted at 15.6 $^\circ$C. At another temperature the Philippine reviewer uses

$$\text{SG}_t = \text{SG}_{15.6}\,[1 - 0.00072\,(t - 15.6)]\quad (t\ \text{in}\ ^\circ\text{C})$$

with the English-unit form $1 - 0.0004\,(t - 60)$ for $t$ in $^\circ$F. *(PIPE Reviewer, slide 79)* The correction is the thermal expansion of the oil: a hot oil is less dense. The coefficient 0.00072 per $^\circ$C is a fixed board constant for fuel oils.

> [!example] Worked Example 3. A fuel oil by API gravity: density and day-tank volume at 40 $^\circ$C
> A diesel engine burns fuel oil of 32 $^\circ$API at 0.30 kg/s. The oil in the day tank is at 40 $^\circ$C. Find the SG at 15.6 $^\circ$C, the SG at 40 $^\circ$C, and the tank volume needed for one day. Water is 1000 kg/m$^3$.
>
> **Step 1. SG at 15.6 $^\circ$C.**
> $\text{SG} = 141.5/(131.5 + 32) = 141.5/163.5 = 0.8654$
>
> **Step 2. Temperature correction.**
> $\text{CF} = 1 - 0.00072\,(40 - 15.6) = 1 - 0.01757 = 0.98243$
> $\text{SG}_{40} = 0.8654 \times 0.98243 = 0.8502$
> $\rho_{40} = 850.2\ \text{kg/m}^3$
>
> **Step 3. Daily mass and volume.**
> $m = 0.30 \times 86{,}400 = 25{,}920\ \text{kg/day}$
> $V = m/\rho = 25{,}920/850.2 = 30.49\ \text{m}^3$
>
> > [!success] Answer
> > $\text{SG}_{15.6} = 0.865$, $\text{SG}_{40} = 0.850$, tank volume **30.5 m$^3$** per day.

### 2.4 Density of gases

A gas density comes from the ideal-gas equation, $\rho = p/(RT)$ with **absolute** pressure and temperature. The specific weight is then $\gamma = \rho g$ and the specific volume is $RT/p$. The values of $\rho$ for gases are small, so the unit of $\gamma$ is N/m$^3$ rather than kN/m$^3$.

> [!example] Worked Example 4. Density of air and mass of air in a tank
> (a) Find the density and specific weight of air at 101.325 kPa and 30 $^\circ$C. (b) A 0.5 m$^3$ tank holds air at 600 kPa gauge and 25 $^\circ$C. Find the mass of air. $R = 0.287\ \text{kJ/kg}\cdot\text{K}$, $p_\text{atm} = 101.325\ \text{kPa}$.
>
> **(a)**
> $T = 30 + 273.15 = 303.15\ \text{K}$
> $\rho = p/(RT) = 101{,}325/(287 \times 303.15) = 1.165\ \text{kg/m}^3$
> $\gamma = \rho g = 1.165 \times 9.81 = 11.42\ \text{N/m}^3$
>
> **(b)**
> $p = 600 + 101.325 = 701.325\ \text{kPa abs}$, $T = 298.15\ \text{K}$
> $m = pV/(RT) = 701.325 \times 0.5/(0.287 \times 298.15) = 4.098\ \text{kg}$
>
> > [!success] Answer
> > (a) $\rho = 1.165\ \text{kg/m}^3$, $\gamma = 11.4\ \text{N/m}^3$. (b) $m = 4.10\ \text{kg}$.

---

## 3. Compressibility and the bulk modulus

### 3.1 Definition

Pressure acting on a fluid decreases its volume. The **bulk modulus of elasticity** $E_v$ measures the pressure change needed for a given fractional change in volume (or density) and is the fluid counterpart of Young's modulus.

> [!info] Bulk modulus and compressibility
> **Bulk modulus of elasticity** $E_v$ is the change in pressure divided by the fractional change in volume it produces, at constant temperature (isothermal) or constant entropy (isentropic).
>
> Formula: $E_v = -\dfrac{dp}{dV/V} = -V\dfrac{dp}{dV} = \rho\dfrac{dp}{d\rho}$
>
> **Compressibility** $\beta = 1/E_v$ is the fractional volume change per unit pressure.
>
> Units: Pa (psi); compressibility in 1/Pa.
>
> The minus sign is there because $dV$ is negative when $dp$ is positive; $E_v$ is positive.
>
> *(Cengel and Cimbala, Ch. 2, compressibility; PIPE Reviewer, slides 6-7)*

For a finite compression of a liquid, $E_v$ is nearly constant and

$$\frac{\Delta V}{V} \approx -\frac{\Delta p}{E_v}, \qquad \frac{\Delta\rho}{\rho} \approx \frac{\Delta p}{E_v}$$

![[3.1-04-bulk-modulus.png|560]]
*Left: gas p-V curves; the slope at any point is $-E_v/V$. Right: water follows a nearly straight line, $E_v \approx 2.2$ GPa. Plotted from the formulas.*

### 3.2 Values

| Fluid | $E_v$ (GPa) | Remark |
|---|---|---|
| Water, 20 $^\circ$C | 2.2 | $\beta = 4.5\times10^{-10}\ \text{Pa}^{-1}$ |
| Seawater | 2.3 | slightly stiffer from dissolved salts |
| Ethyl alcohol | about 0.9 | |
| Gas, isothermal | $p$ (absolute) | $E_v = p$ |
| Gas, isentropic | $kp$ (absolute) | $k = c_p/c_v$; 1.4 for air |

> [!tip] Quick fact
> - A liquid's $E_v$ is of the order of $10^9$ Pa. Water volume falls by about **0.45 % per 10 MPa**, so liquids are treated as incompressible in almost every flow problem.
> - A gas has $E_v = p$ (isothermal) or $kp$ (isentropic). At atmospheric pressure that is 0.1 MPa, about 20,000 times softer than water.

> [!note] Gas modulus uses absolute pressure
> $pV = \text{const}$ gives $dp/dV = -p/V$, hence $E_v = p$; $pV^k = \text{const}$ gives $E_v = kp$. In both, $p$ is **absolute**.

> [!example] Worked Example 5. Compression of water
> 2.00 m$^3$ of water at 20 $^\circ$C is pressurized from 100 kPa to 20 MPa. $E_v = 2.18$ GPa, initial $\rho = 998.2\ \text{kg/m}^3$. Find the volume change and the final density. Then find the pressure rise that reduces the volume of water by 1 %, with $E_v = 2.2$ GPa.
>
> **Step 1. Pressure change.**
> $\Delta p = 20 - 0.1 = 19.9\ \text{MPa}$
>
> **Step 2. Volume change.**
> $\Delta V = -V\,\Delta p/E_v = -2.00 \times 19.9\times10^6/(2.18\times10^9)$
> $\Delta V = -0.01826\ \text{m}^3$, a decrease of **0.913 %**
>
> **Step 3. Final density.** Mass is unchanged and the volume is 0.9909 of the initial value.
> $\rho_2 = 998.2/(1 - 0.009128) = 1007.4\ \text{kg/m}^3$
>
> **Step 4. Pressure for a 1 % volume reduction.**
> $\Delta p = 0.01 \times 2.2\times10^9 = 22\ \text{MPa}$
>
> > [!success] Answer
> > $\Delta V = -0.0183\ \text{m}^3$ (0.913 %); $\rho_2 = 1007\ \text{kg/m}^3$; 22 MPa for 1 %.
>
> A 200-bar rise changes the density of water by only 0.9 %.

> [!example] Worked Example 6. Bulk modulus of a gas in compression
> Air at 150 kPa abs is compressed from 0.9 m$^3$ to 0.3 m$^3$. Find the bulk modulus at the initial and final states for (a) an isothermal process and (b) an isentropic process with $k = 1.4$.
>
> **(a) Isothermal.** $p_2 = p_1 V_1/V_2 = 150\times(0.9/0.3) = 450\ \text{kPa}$
> $E_{v1} = p_1 = 150\ \text{kPa}$, $E_{v2} = p_2 = 450\ \text{kPa}$
>
> **(b) Isentropic.** $p_2 = p_1 (V_1/V_2)^k = 150\times3^{1.4} = 698.3\ \text{kPa}$
> $E_{v1} = k p_1 = 1.4\times150 = 210\ \text{kPa}$
> $E_{v2} = k p_2 = 1.4\times698.3 = 977.7\ \text{kPa}$
>
> > [!success] Answer
> > Isothermal: 150 kPa and 450 kPa. Isentropic: 210 kPa and 978 kPa.

### 3.3 Speed of sound and the Mach number

A small pressure disturbance travels through a fluid at the **speed of sound** $c$, which depends on how stiff the fluid is:

$$c = \sqrt{\frac{E_v}{\rho}} \quad(\text{liquids}),\qquad c = \sqrt{kRT} \quad(\text{ideal gas})$$

The gas form follows from $E_v = kp$ and $p/\rho = RT$. In the English system, with $E_v$ in lbf/ft$^2$ and $\rho$ in lbm/ft$^3$, $c = \sqrt{E_v g_c/\rho}$. *(PIPE Reviewer, slide 60)*

> [!info] Mach number
> The **Mach number** is the ratio of the flow speed to the local speed of sound, $\text{Ma} = V/c$. It classifies compressible flow:
>
> | Regime | Ma |
> |---|---|
> | Subsonic | below 0.8 |
> | Transonic | 0.8 to 1.3 |
> | Sonic | 1 |
> | Supersonic | 1.3 to 5 |
> | Hypersonic | above 5 |
>
> *(PIPE Reviewer, slides 59-60)*

The density change in a gas flow that is brought to rest isentropically is about $\text{Ma}^2/2$ of the density. At Ma = 0.3 that is 4.5 %, the usual limit below which a gas flow is analysed as **incompressible**. Compressibility belongs to the flow speed relative to $c$, not to the fluid alone: air at 60 m/s can be treated as incompressible, air at 250 m/s cannot.

> [!example] Worked Example 7. Speed of sound and the incompressibility check
> (a) Find the speed of sound in water at 20 $^\circ$C ($E_v = 2.18$ GPa, $\rho = 998\ \text{kg/m}^3$). (b) Find it in air at 20 $^\circ$C. (c) Air at 20 $^\circ$C flows at 60 m/s; can it be taken as incompressible? (d) What is the Mach number of a body moving at 250 m/s through air at 0 $^\circ$C?
>
> **(a)** $c = \sqrt{2.18\times10^9/998} = 1478\ \text{m/s}$
>
> **(b)** $T = 293.15\ \text{K}$; $c = \sqrt{1.4 \times 287 \times 293.15} = 343.2\ \text{m/s}$
>
> **(c)** $\text{Ma} = 60/343.2 = 0.175$; density change about $\text{Ma}^2/2 = 1.5\ \%$. Below 0.3, so incompressible.
>
> **(d)** $c = \sqrt{1.4 \times 287 \times 273.15} = 331.3\ \text{m/s}$; $\text{Ma} = 250/331.3 = 0.755$, subsonic and compressible.
>
> > [!success] Answer
> > Water 1478 m/s; air 343 m/s; yes for 60 m/s (Ma = 0.175); Ma = 0.755.

> [!example] Worked Example 8. Speed of sound in water in English units (board form)
> What is the speed of sound in 150 $^\circ$F water of density 61.2 lbm/ft$^3$ and bulk modulus 328,000 psi? *(PIPE Reviewer, slide 62)*
>
> **Step 1. Convert the modulus.** $E_v = 328{,}000 \times 144 = 4.723\times10^{7}\ \text{lbf/ft}^2$
>
> **Step 2. Apply the formula with $g_c$.**
> $c = \sqrt{E_v g_c/\rho} = \sqrt{4.723\times10^{7} \times 32.174/61.2}$
> $c = \sqrt{2.483\times10^{7}} = 4983\ \text{ft/s}$
>
> > [!success] Answer
> > $c \approx 4985\ \text{ft/s}$ (choice a); with $g_c = 32.2$ the result is 4985.06 ft/s, and with 32.174 it is 4983 ft/s. Both round to the same choice.
>
> The English-unit trap is leaving $E_v$ in psi: the 144 in$^2$/ft$^2$ and the $g_c$ both belong in the square root.

---

## 4. Viscosity

### 4.1 Newton's law of viscosity

When a real fluid flows past a solid surface, the fluid layer touching the surface moves with it. This is the **no-slip condition**: the fluid has the velocity of the wall it touches. Layers farther from the wall move at different speeds, and the layers drag on one another. The resisting drag per unit area is the **shear stress** $\tau$.

Place a fluid between a fixed plate and a parallel plate moving at speed $U$, a distance $h$ apart. Each layer moves at a speed that rises from 0 at the fixed plate to $U$ at the moving plate. For a narrow gap and low speed the profile is a straight line.

![[3.1-05-couette-flow.png|520]]
*Fluid between a fixed and a moving plate. The velocity profile is linear, and the shear stress is the same at every level. Redrawn from the standard textbook illustration.*

> [!info] Newton's law of viscosity
> The shear stress in a **Newtonian fluid** is proportional to the velocity gradient (the rate of shear strain) across the layers. The constant of proportionality is the **dynamic (absolute) viscosity** $\mu$.
>
> Formula: $\tau = \mu\,\dfrac{du}{dy}$; for a linear profile, $\tau = \mu\,\dfrac{U}{h}$ and the force on a plate of area $A$ is $F = \tau A = \mu A U/h$
>
> Units: $\tau$ in Pa; $du/dy$ in 1/s; $\mu$ in Pa$\cdot$s.
>
> Example: $\mu = 0.25\ \text{Pa}\cdot\text{s}$ with $U = 1.5\ \text{m/s}$, $h = 2\ \text{mm}$ gives $\tau = 187.5\ \text{Pa}$.
>
> *(Hibbeler, Ch. 1; Cengel and Cimbala, Ch. 2, viscosity; PIPE Reviewer, slide 8)*

Viscosity is the property by which a real fluid resists shearing, and it is the fluid's internal friction. Water, air, oils and most pure liquids and gases are Newtonian. Section 5 covers non-Newtonian fluids.

> [!note] Force and power
> $F = \mu A U/h$ is the force the moving plate must supply against the fluid drag; $FU$ is the power spent, which ends as heat in the film. A sliding block, a piston and a shaft in a bearing are the same problem in different geometry.

### 4.2 Dynamic and kinematic viscosity

> [!info] Kinematic viscosity
> **Kinematic viscosity** $\nu$ is the dynamic viscosity divided by the density.
>
> Formula: $\nu = \mu/\rho$
>
> Units: m$^2$/s; the CGS unit is the **stokes** (St, cm$^2$/s), with 1 St = $10^{-4}$ m$^2$/s and 1 cSt = $10^{-6}$ m$^2$/s = 1 mm$^2$/s.
>
> The kinematic viscosity has dimensions of length squared over time, which contain no force or mass, hence "kinematic". It enters the Reynolds number $\text{Re} = VD/\nu$ ([[Pipe Flow, Losses and Networks]]).
>
> *(PIPE Reviewer, slide 9)*

The two viscosities differ by the density only. For gases $\nu$ is **inversely** related to pressure, because the density in $\nu = \mu/\rho$ is proportional to pressure while $\mu$ is nearly independent of it. For liquids, $\nu$ is nearly independent of pressure.

### 4.3 Units and conversion

> [!tip] Quick fact
> - SI: $\mu$ in Pa$\cdot$s = N$\cdot$s/m$^2$ = kg/(m$\cdot$s).
> - CGS: the **poise** (P) = 1 dyne$\cdot$s/cm$^2$ = 0.1 Pa$\cdot$s, so **1 Pa$\cdot$s = 10 P = 1000 cP**.
> - **1 cP = 1 mPa$\cdot$s**. Water at 20 $^\circ$C is almost exactly 1 cP (1.002).
> - English: lbf$\cdot$s/ft$^2$ (the reyn is lbf$\cdot$s/in$^2$). 1 lbf$\cdot$s/ft$^2$ = 47.88 Pa$\cdot$s.
> - Fluidity is the reciprocal of $\mu$: 1/(1 cP) = 1 per centipoise.
> *(PIPE Reviewer, slide 8)*

| Fluid at 20 $^\circ$C | $\mu$ (Pa$\cdot$s) | $\rho$ (kg/m$^3$) | $\nu$ (m$^2$/s) |
|---|---|---|---|
| Air | $1.83\times10^{-5}$ | 1.204 | $1.52\times10^{-5}$ |
| Water | $1.00\times10^{-3}$ | 998 | $1.00\times10^{-6}$ |
| Mercury | about $1.5\times10^{-3}$ | 13,550 | about $1.1\times10^{-7}$ |
| Glycerin | about 1.5 | 1,260 | about $1.2\times10^{-3}$ |

*Rounded values from standard tables (Cengel and Cimbala, Tables A-9 to A-13). Glycerin changes by a factor of about ten for each 20 $^\circ$C.*

Water is 55 times more viscous than air by $\mu$ but 15 times less viscous by $\nu$, because it is 830 times denser. Shear stress in a film uses $\mu$; the inertia-to-viscosity balance in a flow uses $\nu$.

> [!example] Worked Example 9. Conversions between viscosity units
> An oil of SG 0.88 has $\mu = 3.5$ P. Find $\mu$ in Pa$\cdot$s and lbf$\cdot$s/ft$^2$, and $\nu$ in m$^2$/s, stokes, centistokes and ft$^2$/s.
>
> **Step 1. Dynamic viscosity.**
> $\mu = 3.5 \times 0.1 = 0.35\ \text{Pa}\cdot\text{s}$
> $\mu = 0.35/47.88 = 7.31\times10^{-3}\ \text{lbf}\cdot\text{s/ft}^2$
>
> **Step 2. Density and kinematic viscosity.**
> $\rho = 0.88 \times 1000 = 880\ \text{kg/m}^3$
> $\nu = \mu/\rho = 0.35/880 = 3.977\times10^{-4}\ \text{m}^2/\text{s}$
> $\nu = 3.977\ \text{St} = 397.7\ \text{cSt}$
> $\nu = 3.977\times10^{-4} \times 10.764 = 4.28\times10^{-3}\ \text{ft}^2/\text{s}$
>
> > [!success] Answer
> > $\mu = 0.35\ \text{Pa}\cdot\text{s} = 7.31\times10^{-3}\ \text{lbf}\cdot\text{s/ft}^2$; $\nu = 3.98\times10^{-4}\ \text{m}^2/\text{s} = 3.98\ \text{St} = 398\ \text{cSt}$.
>
> The board's own version of this problem (water at 70 $^\circ$C, 0.00402 P, SG 0.978) gives $\mu = 4.02\times10^{-4}\ \text{Pa}\cdot\text{s}$ and $\nu = 4.11\times10^{-7}\ \text{m}^2/\text{s} = 4.11\times10^{-3}\ \text{St}$. The SG is printed as 0.0978 in the lecture slide, which is a misprint; 0.978 reproduces the printed answers.[^sg-misprint]

### 4.4 Shear force and power in oil films

> [!example] Worked Example 10. Two plates and an oil film
> Two large parallel plates are 2 mm apart and the gap is filled with oil of $\mu = 0.25\ \text{Pa}\cdot\text{s}$. The upper plate has an area of 0.4 m$^2$ and moves at 1.5 m/s; the lower plate is fixed. Find the shear stress, the force and the power. Assume a linear profile.
>
> **Step 1. Velocity gradient and stress.**
> $du/dy = U/h = 1.5/0.002 = 750\ \text{s}^{-1}$
> $\tau = \mu\,du/dy = 0.25 \times 750 = 187.5\ \text{Pa}$
>
> **Step 2. Force and power.**
> $F = \tau A = 187.5 \times 0.4 = 75.0\ \text{N}$
> $P = FU = 75.0 \times 1.5 = 112.5\ \text{W}$
>
> > [!success] Answer
> > $\tau = 187.5\ \text{Pa}$, $F = 75\ \text{N}$, $P = 112.5\ \text{W}$.

#### Sliding block on an inclined oil film

![[3.1-06-incline-oil-film.png|520]]
*A block sliding down an incline on a thin oil film. At the terminal speed the component of weight along the slope balances the shear force of the film. Redrawn from the standard textbook illustration.*

At constant speed the net force along the slope is zero, so $W\sin\theta = \tau A = \mu A V/h$ and

$$V = \frac{W\sin\theta\;h}{\mu A}$$

> [!example] Worked Example 11. Terminal velocity of a block on an oil film
> A 12 kg block with a square base 0.15 m on a side slides down a 25$^\circ$ plane on a film of oil, $\mu = 0.8\ \text{Pa}\cdot\text{s}$, thickness 0.5 mm. Find the steady speed.
>
> **Step 1. Driving force along the slope.**
> $W\sin\theta = 12 \times 9.81 \times \sin 25^\circ = 49.75\ \text{N}$
>
> **Step 2. Shear stress at steady speed.**
> $A = 0.15^2 = 0.0225\ \text{m}^2$
> $\tau = 49.75/0.0225 = 2211\ \text{Pa}$
>
> **Step 3. Speed from the linear profile.**
> $V = \tau h/\mu = 2211 \times 0.0005/0.8 = 1.382\ \text{m/s}$
>
> > [!success] Answer
> > $V = 1.38\ \text{m/s}$.
>
> The same steps solve the board's version (20 cm cube, 20 kg, 30$^\circ$, $\mu = 2.16\times10^{-3}\ \text{Pa}\cdot\text{s}$, film 0.025 mm) and give 28.38 m/s: $20\times9.81\times\sin30^\circ = 98.1\ \text{N}$, $\tau = 98.1/0.04 = 2452.5\ \text{Pa}$, $V = 2452.5\times2.5\times10^{-5}/2.16\times10^{-3} = 28.38\ \text{m/s}$. *(PIPE Reviewer, slide 11)*

#### Piston in a cylinder

A piston with a small clearance in a cylinder is a plate moving over a fixed plate, with the film thickness equal to the radial clearance $h = (D - d)/2$ and the area equal to the piston side area $\pi d L$.

> [!example] Worked Example 12. Drag on a piston
> A 100 mm piston, 150 mm long, moves at 3 m/s in a concentric cylinder of 100.4 mm bore. The oil has $\mu = 0.2\ \text{Pa}\cdot\text{s}$. Find the viscous force and the power.
>
> **Step 1. Film thickness.** $h = (100.4 - 100)/2 = 0.2\ \text{mm}$
>
> **Step 2. Shear stress.**
> $\tau = \mu V/h = 0.2 \times 3/0.0002 = 3000\ \text{Pa}$
>
> **Step 3. Area, force and power.**
> $A = \pi d L = \pi \times 0.1 \times 0.15 = 0.04712\ \text{m}^2$
> $F = \tau A = 3000 \times 0.04712 = 141.4\ \text{N}$
> $P = FV = 141.4 \times 3 = 424\ \text{W}$
>
> > [!success] Answer
> > $F = 141\ \text{N}$, $P = 424\ \text{W}$.

> [!warning] Clearance is radial
> The film thickness is the **radial** clearance, half the difference between the diameters. Using the diametral difference of 0.4 mm doubles $h$ and halves the answer.

#### Journal bearing and torque

A shaft turning in a fixed bearing is a cylindrical surface moving at $V = \omega R$ over a fixed surface a small clearance $c$ away. The stress acts on the surface area $2\pi R L$ and its moment about the axis is the **torque**.

![[3.1-07-journal-bearing.png|420]]
*Shaft in a journal bearing. The oil film (clearance $c$, drawn thick) is sheared at the surface speed $\omega R$.*

$$\tau = \frac{\mu\omega R}{c},\qquad T = \tau\,(2\pi R L)\,R,\qquad P = T\omega$$

> [!example] Worked Example 13. Torque and power loss in a journal bearing
> A 60 mm shaft turns at 1200 rpm in a bearing 80 mm long. The radial clearance is 0.2 mm and the oil has $\mu = 0.05\ \text{Pa}\cdot\text{s}$. Find the torque and the power lost.
>
> **Step 1. Surface speed.**
> $\omega = 1200 \times 2\pi/60 = 125.66\ \text{rad/s}$
> $V = \omega R = 125.66 \times 0.03 = 3.770\ \text{m/s}$
>
> **Step 2. Shear stress.**
> $\tau = \mu V/c = 0.05 \times 3.770/0.0002 = 942.5\ \text{Pa}$
>
> **Step 3. Force, torque and power.**
> $A = \pi d L = \pi \times 0.06 \times 0.08 = 0.01508\ \text{m}^2$
> $F = \tau A = 942.5 \times 0.01508 = 14.21\ \text{N}$
> $T = F R = 14.21 \times 0.03 = 0.4264\ \text{N}\cdot\text{m}$
> $P = T\omega = 0.4264 \times 125.66 = 53.6\ \text{W}$
>
> > [!success] Answer
> > $T = 0.426\ \text{N}\cdot\text{m}$, $P = 53.6\ \text{W}$.

### 4.5 Effect of temperature and pressure

![[3.1-08-viscosity-vs-temperature.png|560]]
*Left: water viscosity from standard tables. Right: air viscosity from Sutherland's law with $S = 110.4$ K.*

> [!tip] Quick fact
> - **Liquids:** viscosity **falls** as temperature rises. The molecules gain enough energy to slip past the attraction of their neighbours; the cohesive forces dominate. Water drops from 1.79 mPa$\cdot$s at 0 $^\circ$C to 0.28 mPa$\cdot$s at 100 $^\circ$C.
> - **Gases:** viscosity **rises** with temperature. The momentum exchange by molecular collisions, which causes the drag between layers, grows with molecular speed.
> - Pressure has little effect on $\mu$ except at very high pressure.
> - Andrade's equation for liquids, $\mu = A\,e^{B/T}$, and Sutherland's equation for gases, $\mu = \mu_0\,(T/T_0)^{3/2}\,(T_0+S)/(T+S)$, give the trends. *(Cengel and Cimbala, Ch. 2, viscosity)*

The **viscosity index** (VI) is an empirical number that rates how little an oil's viscosity changes with temperature; **viscosity-index improvers** are additives that lift the viscosity of an oil at high temperature relative to low temperature, which is how multi-grade engine oils work. Industrial oils and fuels are often rated in **Saybolt Universal Seconds** (SSU), the time for 60 mL to flow through a standard orifice; heavy fuel oils are heated until the viscosity at the injector is within the engine maker's limit.

### 4.6 Measuring viscosity

A **rotating-cylinder viscometer** shears the sample in a narrow annulus, and the torque at a given speed gives $\mu$ by the journal-bearing relations above. A **falling-sphere viscometer** times a sphere settling through the liquid; at $\text{Re} = \rho V d/\mu < 1$ a force balance gives $\mu = (\rho_s - \rho)\,g\,d^2/(18\,V)$. A 3 mm steel ball ($\rho_s = 7800\ \text{kg/m}^3$) falling at 0.045 m/s in a liquid of 1260 kg/m$^3$ gives $\mu = 6540\times9.81\times0.003^2/(18\times0.045) = 0.713\ \text{Pa}\cdot\text{s}$ and $\text{Re} = 0.24$, so the law applies.

---

## 5. Non-Newtonian fluids

A **non-Newtonian fluid** is one whose shear stress is not proportional to the velocity gradient. A plot of $\tau$ against $du/dy$ is a straight line through the origin for a Newtonian fluid, with slope $\mu$. For others the curve is bent or does not start at the origin, and the ratio $\tau/(du/dy)$, the **apparent viscosity**, depends on the rate of shear.

![[3.1-09-rheology-curves.png|480]]
*Shear stress against velocity gradient for a Newtonian fluid, a Bingham plastic, a pseudoplastic and a dilatant fluid. Plotted from the models below.*

> [!info] Types of fluid behaviour
> - **Newtonian:** $\tau = \mu\,du/dy$. Water, air, gasoline, most oils.
> - **Bingham plastic:** does not flow until the stress exceeds a **yield stress** $\tau_y$, then behaves as a Newtonian fluid: $\tau = \tau_y + \mu_p\,du/dy$. Toothpaste, drilling mud, fresh concrete, sewage sludge.
> - **Pseudoplastic (shear-thinning):** apparent viscosity **falls** with shear rate. Paint, blood, polymer solutions, ketchup.
> - **Dilatant (shear-thickening):** apparent viscosity **rises** with shear rate. Concentrated cornstarch in water, wet sand.
> - **Power-law model** for the last two: $\tau = K\,(du/dy)^n$, with flow-consistency index $K$ and flow-behaviour index $n$; $n < 1$ pseudoplastic, $n > 1$ dilatant, $n = 1$ Newtonian. The apparent viscosity is $\mu_a = K\,(du/dy)^{n-1}$.
> - **Time-dependent** fluids: a **thixotropic** fluid thins with time under constant shear (some paints, yogurt); a **rheopectic** fluid thickens with time.
>
> *(Cengel and Cimbala, Ch. 2, viscosity)*

Gases and simple liquids are Newtonian; suspensions, emulsions, long-chain polymers and pastes are the usual non-Newtonian cases.

> [!example] Worked Example 14. Apparent viscosity of a power-law fluid and a Bingham plastic
> (a) A power-law fluid has $K = 2.0\ \text{Pa}\cdot\text{s}^n$ and $n = 0.6$. Find the shear stress and the apparent viscosity at $du/dy = 50\ \text{s}^{-1}$. (b) A Bingham plastic has $\tau_y = 15\ \text{Pa}$ and $\mu_p = 0.08\ \text{Pa}\cdot\text{s}$. Find the same quantities at $100\ \text{s}^{-1}$.
>
> **(a)** $\tau = K\,(du/dy)^n = 2.0 \times 50^{0.6} = 2.0 \times 10.46 = 20.9\ \text{Pa}$
> $\mu_a = \tau/(du/dy) = 20.9/50 = 0.418\ \text{Pa}\cdot\text{s}$
>
> **(b)** $\tau = \tau_y + \mu_p\,du/dy = 15 + 0.08 \times 100 = 23\ \text{Pa}$
> $\mu_a = 23/100 = 0.23\ \text{Pa}\cdot\text{s}$
>
> > [!success] Answer
> > (a) $\tau = 20.9\ \text{Pa}$, $\mu_a = 0.418\ \text{Pa}\cdot\text{s}$. (b) $\tau = 23\ \text{Pa}$, $\mu_a = 0.23\ \text{Pa}\cdot\text{s}$.
>
> The Bingham apparent viscosity falls as the rate rises because the fixed $\tau_y$ is divided by a larger gradient: at $du/dy = 1000\ \text{s}^{-1}$ it is $0.095\ \text{Pa}\cdot\text{s}$, approaching $\mu_p$.

---

## 6. Surface tension and capillarity

### 6.1 Surface tension

A molecule in the interior of a liquid is pulled equally in all directions by its neighbours (cohesion). A molecule at a free surface has neighbours on one side only, so it is pulled inward. The surface behaves like a stretched membrane, and work is needed to enlarge it.

![[3.1-10-surface-tension-droplet.png|560]]
*Left: the unbalanced cohesive force at a free surface. Right: free body of half a droplet; the pressure excess pushes the half apart and surface tension around the rim holds it together.*

> [!info] Surface tension
> **Surface tension** $\sigma$ is the tensile force per unit length acting in the surface of a liquid in contact with a gas, or at the interface between two immiscible liquids. It equals the work per unit area needed to enlarge the surface.
>
> Formula: $\sigma = F/L$
>
> Units: N/m (equal to J/m$^2$); lbf/ft.
>
> Typical values at 20 $^\circ$C against air: water 0.0728 N/m; mercury about 0.44 N/m;[^sigma-hg] ethyl alcohol 0.0227 N/m. Water falls from 0.0756 N/m at 0 $^\circ$C to 0.0589 N/m at 100 $^\circ$C.
>
> *(Cengel and Cimbala, Ch. 2, surface tension; PIPE Reviewer, slide 12)*

Two molecular forces are involved. **Cohesion** is the attraction between like molecules; it lets a liquid resist tension and forms the surface membrane. **Adhesion** is the attraction between unlike molecules, a liquid and a solid wall; it makes a liquid cling to the wall. *(PIPE Reviewer, slide 12)* A surface-active agent (**surfactant**) lowers the surface tension of a liquid or the interfacial tension between a liquid and a solid.

> [!tip] Quick fact
> - Surface tension **falls** as temperature rises and is zero at the critical point.
> - It belongs to the **pair** of fluids at the interface (water against air differs from water against oil).

### 6.2 Pressure inside droplets, bubbles and jets

Cut a spherical droplet of radius $R$ in half. The excess internal pressure $\Delta p$ acts over the circular cut of area $\pi R^2$; surface tension acts on the rim of length $2\pi R$. Balance gives

$$\Delta p\,\pi R^2 = \sigma\,(2\pi R)\quad\Rightarrow\quad \Delta p = \frac{2\sigma}{R} = \frac{4\sigma}{d}$$

| Shape | Surfaces | Excess pressure |
|---|---|---|
| Droplet (liquid sphere in gas) | 1 | $\Delta p = 4\sigma/d = 2\sigma/R$ |
| Soap bubble (thin film) | 2 | $\Delta p = 8\sigma/d = 4\sigma/R$ |
| Cylindrical jet | 1 | $\Delta p = 2\sigma/d = \sigma/R$ |

*(Cengel and Cimbala, Ch. 2; PIPE Reviewer, slide 13)*

A smaller drop has a higher internal pressure; a 1 mm water droplet has about 290 Pa excess.

> [!example] Worked Example 15. Excess pressure in a droplet, a soap bubble and a jet
> Take $\sigma_\text{water} = 0.0728\ \text{N/m}$ and $\sigma_\text{soap} = 0.025\ \text{N/m}$. Find the excess pressure in (a) a 1.2 mm water droplet, (b) a 50 mm soap bubble, (c) a 2 mm water jet.
>
> **(a)** $\Delta p = 4\sigma/d = 4 \times 0.0728/0.0012 = 242.7\ \text{Pa}$
>
> **(b)** $\Delta p = 8\sigma/d = 8 \times 0.025/0.05 = 4.0\ \text{Pa}$
>
> **(c)** $\Delta p = 2\sigma/d = 2 \times 0.0728/0.002 = 72.8\ \text{Pa}$
>
> > [!success] Answer
> > 243 Pa, 4.0 Pa, 72.8 Pa.
>
> The reverse problem uses the same formulas. A soap bubble of 40 mm diameter with 2.5 N/m$^2$ inside excess gives $\sigma = \Delta p\,d/8 = 2.5\times0.04/8 = 0.0125\ \text{N/m}$, the answer printed for the board example. *(PIPE Reviewer, slide 15)* Check first whether the body is a droplet (4) or a film with two surfaces (8).

### 6.3 Capillary rise and depression

When a narrow tube is dipped in a liquid the liquid in the tube rises (or falls) relative to the free surface outside. The cause is the contact angle $\theta$ between the liquid surface and the wall.

> [!info] Contact angle and capillary action
> The **contact angle** $\theta$ is the angle, measured inside the liquid, between the liquid surface and the solid wall. A liquid that **wets** the wall ($\theta < 90^\circ$, adhesion exceeds cohesion) rises; one that does not wet it ($\theta > 90^\circ$, cohesion exceeds adhesion) is depressed.
>
> Formula (tube of diameter $d$): $h = \dfrac{4\sigma\cos\theta}{\gamma d} = \dfrac{2\sigma\cos\theta}{\rho g R}$
>
> $\theta \approx 0^\circ$ for water on clean glass; $\theta \approx 130^\circ$ to $140^\circ$ for mercury on glass.
>
> *(Hibbeler, Ch. 1; Cengel and Cimbala, Ch. 2, capillary effect; PIPE Reviewer, slide 14)*

![[3.1-11-capillary-rise.png|560]]
*A water meniscus rises in a glass tube; a mercury meniscus is depressed. $h$ is measured from the free surface outside the tube. Schematic.*

**Derivation.** The vertical component of the surface-tension force round the circumference, $\sigma\cos\theta\,(\pi d)$, lifts the column; its weight is $\gamma\,(\pi d^2/4)\,h$. Setting them equal,

$$\sigma\cos\theta\,\pi d = \gamma\,\frac{\pi d^2}{4}\,h \quad\Rightarrow\quad h = \frac{4\sigma\cos\theta}{\gamma d}$$

For $\theta > 90^\circ$ the cosine is negative and $h$ is negative: a depression. 

For two parallel plates a distance $t$ apart, the force per unit length of plate is $2\sigma\cos\theta$ (one wall each side) and the weight per unit length is $\gamma\,t\,h$:

$$h = \frac{2\sigma\cos\theta}{\gamma\,t}$$

> [!tip] Quick fact
> For water in clean glass at 20 $^\circ$C, $h \approx 30\times10^{-6}/d$ with $h$ and $d$ in metres (30 mm for $d = 1$ mm). Capillarity matters for tubes under about 10 mm. Piezometers and gauge glasses must be wide for this reason.

> [!example] Worked Example 16. Capillary rise of water
> Find the capillary rise of water at 20 $^\circ$C ($\sigma = 0.0728\ \text{N/m}$, $\gamma = 9.790\ \text{kN/m}^3$) in a clean glass tube of 1.5 mm diameter.
>
> $h = 4\sigma\cos\theta/(\gamma d) = 4 \times 0.0728 \times 1/(9790 \times 0.0015)$
> $h = 0.2912/14.685 = 0.01983\ \text{m}$
>
> > [!success] Answer
> > $h = 19.8\ \text{mm}$.

> [!example] Worked Example 17. Depression of mercury
> A clean glass tube of 3 mm diameter stands in mercury ($\sigma = 0.44\ \text{N/m}$, $\rho = 13{,}550\ \text{kg/m}^3$, $\theta = 135^\circ$). Find the depression.
>
> $\gamma = 13{,}550 \times 9.81 = 132{,}926\ \text{N/m}^3$
> $h = 4\sigma\cos\theta/(\gamma d) = 4 \times 0.44 \times \cos135^\circ/(132{,}926 \times 0.003)$
> $h = 4 \times 0.44 \times (-0.7071)/398.8 = -3.12\times10^{-3}\ \text{m}$
>
> > [!success] Answer
> > Depression of **3.1 mm** below the outside level.

> [!example] Worked Example 18. Tube diameter to keep the capillary error small
> What clean-glass tube diameter keeps the capillary rise of water at 20 $^\circ$C below 0.5 mm? ($\gamma = 9.789\ \text{kN/m}^3$, $\sigma = 0.0728\ \text{N/m}$.)
>
> $d = 4\sigma\cos\theta/(\gamma h) = 4 \times 0.0728/(9790 \times 0.0005)$
> $d = 0.2912/4.895 = 0.0595\ \text{m}$
>
> > [!success] Answer
> > $d \ge 59.5\ \text{mm}$.
>
> The board's version of this problem asks for the diameter at a 1.0 mm rise and gives 29.8 mm. *(PIPE Reviewer, slide 16)* Rise is inversely proportional to diameter, so halving the allowed error doubles the diameter.

> [!example] Worked Example 19. Force on a wire frame holding a soap film
> A soap film ($\sigma = 0.025\ \text{N/m}$ per surface) is stretched across a frame with a sliding wire 12 cm long. Find the force on the wire.
>
> The film has two surfaces, so the total length in contact with the wire is $2L$.
> $F = 2\sigma L = 2 \times 0.025 \times 0.12 = 6.0\times10^{-3}\ \text{N}$
>
> > [!success] Answer
> > $F = 6.0\ \text{mN}$. A single free surface (such as a thin mercury film) would give half the force per unit width for the same $\sigma$.

---

## 7. Vapor pressure and cavitation

### 7.1 Vapor pressure and boiling

A liquid in a closed space is in equilibrium with its vapor. Molecules leave the surface and return to it at equal rates, and the vapor exerts a pressure on the walls.

> [!info] Vapor pressure
> **Vapor pressure** $p_v$ is the **absolute** pressure at which a liquid and its vapor are in equilibrium at a given temperature. It is the saturation pressure $p_\text{sat}(T)$ of the liquid.
>
> A liquid **boils** when the pressure over it falls to its vapor pressure (equivalently, when its temperature reaches $T_\text{sat}$ at that pressure). Vapor pressure rises steeply with temperature.
>
> *(Cengel and Cimbala, Ch. 2, vapor pressure and cavitation)*

| Water at $T$ ($^\circ$C) | 0 | 20 | 40 | 60 | 80 | 100 |
|---|---|---|---|---|---|---|
| $p_v$ (kPa abs) | 0.611 | 2.339 | 7.385 | 19.95 | 47.42 | 101.42 |

*Standard saturated-water values, rounded (Cengel and Cimbala, Table A-3).*

![[3.1-12-vapor-pressure-water.png|520]]
*Water vapor pressure (Antoine equation) with tabulated points.*

> [!tip] Quick fact
> - Water boils at 100 $^\circ$C at 101.325 kPa. On a mountain with 80 kPa air pressure it boils at about 93.5 $^\circ$C.
> - At 20 $^\circ$C, $p_v = 2.34$ kPa, about 0.24 m of water gauge.
> - **Vapor pressure is an absolute pressure.** Mercury has a vapor pressure so low that it is neglected in a mercury barometer; water, alcohol and light liquids have vapor pressures that must be kept.

### 7.2 Limit on suction lift

A pump, siphon or straw lifts liquid by lowering the pressure at the top of the column so that atmospheric pressure on the free surface pushes the liquid up. The pressure at the top cannot fall below the vapor pressure, because the liquid boils there and a vapor space forms. The upper limit is the barometer height of the liquid:

$$h_\text{max} = \frac{p_\text{atm} - p_v}{\gamma}$$

![[3.1-14-suction-lift-limit.png|420]]
*Column of liquid supported by the atmosphere. Above it the pressure is the vapor pressure, so the supported height is $(p_\text{atm} - p_v)/\gamma$.*

The real suction lift is lower, because pipe friction, entrance loss and inlet velocity head use part of the available head; what is left is the net positive suction head available (NPSHa), treated in [[Pumps]].

> [!example] Worked Example 20. Maximum suction lift of water with temperature and altitude
> Find the theoretical maximum suction lift of water (a) at 20 $^\circ$C at sea level ($p_\text{atm} = 101.325$ kPa, $\gamma = 9.79$ kN/m$^3$, $p_v = 2.339$ kPa), (b) at 70 $^\circ$C at sea level ($\rho = 977.5\ \text{kg/m}^3$, $p_v = 31.51$ kPa), and (c) at 20 $^\circ$C at 1500 m ($p_\text{atm} = 84.56$ kPa, standard atmosphere).
>
> **(a)** $h = (101.325 - 2.339)/9.79 = 10.11\ \text{m}$
>
> **(b)** $\gamma = 977.5 \times 9.81/1000 = 9.589\ \text{kN/m}^3$
> $h = (101.325 - 31.51)/9.589 = 7.28\ \text{m}$
>
> **(c)** $h = (84.56 - 2.339)/9.79 = 8.40\ \text{m}$
>
> > [!success] Answer
> > 10.11 m, 7.28 m and 8.40 m. Hot water and high altitude both shorten the lift.

> [!example] Worked Example 21. Barometer with a volatile liquid
> A barometer uses ethyl alcohol ($\rho = 789\ \text{kg/m}^3$, $p_v \approx 5.9$ kPa at 20 $^\circ$C).[^etoh-pv] What column height does it show when the atmosphere is 101.325 kPa?
>
> The pressure at the top of the column is the vapor pressure, so $p_\text{atm} = \gamma h + p_v$.
> $h = (p_\text{atm} - p_v)/(\rho g) = (101{,}325 - 5900)/(789 \times 9.81) = 95{,}425/7740 = 12.33\ \text{m}$
>
> > [!success] Answer
> > $h = 12.3\ \text{m}$ (ignoring $p_v$ would give 13.1 m, 6 % too high).

> [!example] Worked Example 22. Altitude and boiling temperature
> At what temperature does water boil where the atmospheric pressure is 80 kPa? Use the Antoine equation $\log_{10}p = 8.07131 - 1730.63/(233.426 + T)$, $p$ in mmHg, $T$ in $^\circ$C (valid 1 to 100 $^\circ$C).
>
> $p = 80/0.133322 = 600.0\ \text{mmHg}$, $\log_{10}p = 2.7782$
> $T = 1730.63/(8.07131 - 2.7782) - 233.426 = 326.95 - 233.43 = 93.5\ ^\circ\text{C}$
>
> > [!success] Answer
> > Water boils at **93.5 $^\circ$C**. A straight-line interpolation between the 90 and 100 $^\circ$C table rows (70.18 and 101.42 kPa) gives 93.1 $^\circ$C, because the curve is convex; interpolate over narrow ranges.

### 7.3 Cavitation

**Cavitation** is the formation of vapor bubbles in a flowing liquid where the local pressure falls to the vapor pressure, and their violent collapse where the pressure recovers. The liquid is not heated; the pressure is lowered by the flow, as at a venturi throat, at the suction side of a pump impeller, on the back of a hydrofoil or propeller blade, or at a partly open valve.

![[3.1-13-cavitation-venturi.png|520]]
*Pressure along a venturi tube. At the throat the high velocity lowers the pressure to $p_v$ and vapor bubbles form; in the diverging section the pressure recovers and the bubbles collapse. Schematic.*

Bubbles collapse in microseconds and the surrounding liquid rushes in. When the collapse takes place against a metal surface, it produces local pressure pulses large enough to **pit** the metal. The effects are **noise and vibration**, **pitting and erosion** of impellers, propellers and valve seats, and a **loss of head and efficiency** in pumps and turbines. *(Cengel and Cimbala, Ch. 2, vapor pressure and cavitation)*

> [!info] Cavitation number
> The **cavitation number** compares the pressure margin above vapor pressure with the dynamic pressure of the flow:
>
> Formula: $\text{Ca} = \dfrac{p - p_v}{\tfrac12\rho V^2}$ (also written $\sigma_c$)
>
> $p$ is the absolute pressure of the undisturbed stream. A **low** Ca means cavitation is likely; cavitation starts when Ca falls to the **incipient** value for the shape, found by test.

> [!example] Worked Example 23. Throat size at which a venturi cavitates
> Water at 20 $^\circ$C ($\rho = 998\ \text{kg/m}^3$, $p_v = 2.339$ kPa) enters a venturi at 250 kPa absolute and 3 m/s. How fast must the water be at the throat for the pressure there to fall to $p_v$, and what is the diameter ratio $d_1/d_2$? Ignore friction.
>
> Bernoulli's equation between the inlet and the throat (developed in [[Fluid Kinematics, Bernoulli, Energy and Momentum]]) is $p_1 + \tfrac12\rho V_1^2 = p_2 + \tfrac12\rho V_2^2$ for level flow.
>
> **Step 1. Throat velocity at $p_2 = p_v$.**
> $V_2 = \sqrt{V_1^2 + 2(p_1 - p_v)/\rho} = \sqrt{9 + 2 \times 247{,}661/998}$
> $V_2 = \sqrt{9 + 496.3} = 22.48\ \text{m/s}$
>
> **Step 2. Continuity** gives $A_1/A_2 = V_2/V_1 = 22.48/3 = 7.49$.
> $d_1/d_2 = \sqrt{7.49} = 2.74$
>
> > [!success] Answer
> > $V_2 = 22.5\ \text{m/s}$; a throat smaller than $d_1/2.74$ would cavitate at this flow.

> [!example] Worked Example 24. Cavitation number for a submerged body
> Water at 20 $^\circ$C flows at 18 m/s past a body in a pipe where the absolute pressure is 60 kPa. Find the cavitation number.
>
> $\text{Ca} = (p - p_v)/(\tfrac12\rho V^2) = (60{,}000 - 2339)/(0.5 \times 998 \times 18^2)$
> $\text{Ca} = 57{,}661/161{,}676 = 0.357$
>
> > [!success] Answer
> > $\text{Ca} = 0.357$. Raising the pressure or lowering the speed raises Ca and moves the body away from cavitation.

> [!tip] Quick fact
> - Prevent cavitation by raising the system pressure, lowering the liquid temperature (lowering $p_v$), lowering the speed, or choosing smoother shapes.
> - Pump suction conditions are graded by NPSH, which restates the cavitation margin in metres of head ([[Pumps]]).

---

## 8. Self-checks

> [!question]- 1. A fluid has SG 0.85. Is its density 850 kg/m$^3$ or 0.85 kg/m$^3$? What is its specific weight in kN/m$^3$?
> > [!success]- Answer
> > $\rho = 0.85 \times 1000 = 850\ \text{kg/m}^3$; $\gamma = 850 \times 9.81 = 8.34\ \text{kN/m}^3$. SG is a ratio to water and has no units.

> [!question]- 2. Why is the bulk modulus of an ideal gas at 100 kPa gauge pressure not 100 kPa?
> > [!success]- Answer
> > $E_v = p$ (isothermal) or $kp$ (isentropic) with **absolute** pressure. At 100 kPa gauge and 101.3 kPa atmosphere the isothermal $E_v$ is 201.3 kPa.

> [!question]- 3. Why does the viscosity of a liquid fall with temperature while that of a gas rises?
> > [!success]- Answer
> > In a liquid the shear stress comes mainly from the cohesion between close molecules, which weakens as the molecules gain energy. In a gas it comes from momentum carried between layers by molecules moving across, which increases with molecular speed.

> [!question]- 4. Oil of $\mu = 0.1\ \text{Pa}\cdot\text{s}$ fills a 1 mm film. Does the shear stress double if the film is 0.5 mm?
> > [!success]- Answer
> > Yes. $\tau = \mu U/h$ doubles when $h$ halves at the same $U$. The force on a plate of fixed area doubles with it.

> [!question]- 5. A droplet and a soap bubble have the same diameter and surface tension. Which has the larger internal excess pressure, and by what ratio?
> > [!success]- Answer
> > The bubble, by a factor of 2. The bubble film has two surfaces ($8\sigma/d$), the droplet has one ($4\sigma/d$).

> [!question]- 6. Mercury in a glass tube stands lower than the mercury outside. What does that say about the contact angle and about the sign of $h$ in $h = 4\sigma\cos\theta/(\gamma d)$?
> > [!success]- Answer
> > $\theta > 90^\circ$, so $\cos\theta < 0$ and $h$ is negative: a depression. Cohesion in mercury exceeds its adhesion to glass.

> [!question]- 7. Why can a pump never lift water 11 m at sea level, however perfect the pump?
> > [!success]- Answer
> > The pressure above the water column cannot fall below $p_v$ (2.3 kPa at 20 $^\circ$C), so the pressure difference available is $p_\text{atm} - p_v \approx 99$ kPa, a column of 10.1 m. Beyond that the water boils.

---

## Board-Exam Solving Guide (Under 3 Minutes)

These patterns cover the recurring families of fluid-property problems and the units that go wrong in them.

### Pattern 1. Density, specific weight, specific gravity, specific volume

**Spot it.** A mass or weight and a volume, an SG, or a "find $\gamma$" prompt; liquids given by SG or API.

**3-Minute Steps.**
1. Convert every unit to SI first (L to m$^3$, g to kg, cm$^3$ to m$^3$).
2. $\rho = m/V$ or $\text{SG} \times 1000$; $\gamma = \rho g$ or $\text{SG} \times 9.81$ kN/m$^3$; $v = 1/\rho$.
3. Mixtures: add the masses and add the volumes, then divide.
4. API: $\text{SG} = 141.5/(131.5 + {}^\circ\text{API})$; correct to temperature with $1 - 0.00072\,(t - 15.6)$.

**Traps and conventions.** SG has no unit; a "density in g/cm$^3$" has the same number as the SG. Gas density needs absolute $p$ and $T$ in kelvin. The slug is not the pound-mass.

**Sanity check.** Oils lie between SG 0.8 and 0.95, water is 1, mercury 13.6, air about 0.0012.

### Pattern 2. Shear stress, force and power in a film

**Spot it.** "Film of oil", "clearance", "plate moves at", "piston", "shaft in a bearing", "block slides on oil".

**3-Minute Steps.**
1. Sketch the gap and find the film thickness $h$ (radial clearance for cylinders: half the diametral difference).
2. Surface speed $U$ (for a shaft, $U = \omega R = \pi D N/60$).
3. $\tau = \mu U/h$.
4. Area wetted $A$ (flat area; $\pi d L$ for a cylinder).
5. $F = \tau A$; torque $T = F R$; power $P = F U = T\omega$.
6. Block on an incline at steady speed: $W\sin\theta = \tau A$, solve for $U$ or $\mu$.

**Traps and conventions.** Poise to Pa$\cdot$s is a factor of 0.1; centipoise is $10^{-3}$. $h$ in metres, usually given in mm. The stress is uniform only when the profile is linear; a question that says "assume a linear velocity profile" says so.

**Sanity check.** Light oil on a 0.1 to 1 mm film gives stresses in the tens to thousands of pascals; check the power against the driving force times the speed.

### Pattern 3. Surface tension: droplet, bubble, jet and capillary

**Spot it.** A tube diameter in mm, "rises in a tube", "soap bubble", "droplet", "inside pressure above atmospheric".

**3-Minute Steps.**
1. Decide the geometry: droplet $4\sigma/d$, soap bubble $8\sigma/d$, jet $2\sigma/d$; tube $h = 4\sigma\cos\theta/(\gamma d)$; plates $h = 2\sigma\cos\theta/(\gamma t)$.
2. Use $\gamma$ of the **liquid** that rises, in N/m$^3$, and $d$ in metres.
3. Take $\theta = 0$ for water on clean glass unless given; negative $\cos\theta$ means depression.

**Traps and conventions.** $\sigma$ in N/m: dyne/cm is $10^{-3}$ N/m. A soap bubble has two surfaces. Using radius in a formula written for diameter is a factor-of-two error.

**Sanity check.** Water in a 1 mm tube rises about 30 mm; in a 10 mm tube about 3 mm.

### Pattern 4. Bulk modulus, compressibility and speed of sound

**Spot it.** "Bulk modulus", "compressibility", "volume decreases by", "speed of sound", "Mach".

**3-Minute Steps.**
1. Liquid: $\Delta V/V = -\Delta p/E_v$; $\Delta p = E_v\,|\Delta V|/V$.
2. Gas: $E_v = p$ (isothermal) or $kp$ (isentropic), with $p$ absolute.
3. Sound: liquids $c = \sqrt{E_v/\rho}$; gases $c = \sqrt{kRT}$ with $T$ in kelvin.
4. English units: $E_v$ in lbf/ft$^2$ (multiply psi by 144) and $c = \sqrt{E_v g_c/\rho}$ with $\rho$ in lbm/ft$^3$.

**Traps and conventions.** Gauge pressure in a gas modulus. Kelvin in $c$. The Mach limit for treating a gas flow as incompressible is 0.3.

**Sanity check.** Water: $c \approx 1480$ m/s. Air at 20 $^\circ$C: 343 m/s.

### Pattern 5. Vapor pressure, suction lift and boiling

**Spot it.** "Vapor pressure", "boils", "pump cannot lift higher than", "barometer of ethyl alcohol".

**3-Minute Steps.**
1. Convert all pressures to absolute.
2. Maximum height of the liquid column: $h = (p_\text{atm} - p_v)/\gamma$, using $\gamma$ at the liquid temperature.
3. Barometer with a vapor space: $p_\text{atm} = \gamma h + p_v$.
4. Boiling: set $p_v(T) = p_\text{atm}$ and read the temperature from the table.

**Traps and conventions.** Using the gauge vapor pressure. Neglecting $p_v$ for alcohol and warm water. Using 1000 kg/m$^3$ for hot water.

**Sanity check.** The answer must be below 10.33 m of water at sea level.

### Pattern 6. Viscosity unit conversion

**Spot it.** "In poise and stokes", "in Pa$\cdot$s and m$^2$/s", a given SG with a viscosity in P or cP.

**3-Minute Steps.**
1. $\mu$ (Pa$\cdot$s) = $\mu$ (P)/10 = $\mu$ (cP)/1000.
2. $\rho = \text{SG} \times 1000$.
3. $\nu = \mu/\rho$ in m$^2$/s; multiply by $10^4$ for stokes, $10^6$ for centistokes.

**Traps and conventions.** SG misprints (0.0978 for 0.978). Mixing up dynamic and kinematic viscosity: the first carries force units and the second does not.

**Sanity check.** Water at 20 $^\circ$C: 1 cP, 1 cSt (to two figures).

---

## Appendix A. Formula sheet

**Mass properties.** $\rho = m/V$; $\gamma = \rho g$; $v = 1/\rho$; $\text{SG} = \rho/\rho_w = \gamma/\gamma_w$. Ideal gas: $\rho = p/(RT)$.

**Gravity scales.** $\text{SG} = 141.5/(131.5 + {}^\circ\text{API})$; ${}^\circ\text{B\'e} = 140/\text{SG} - 130$ (lighter), $145 - 145/\text{SG}$ (heavier); $\text{SG}_t = \text{SG}_{15.6}\,[1 - 0.00072\,(t - 15.6)]$.

**Compressibility.** $E_v = -V\,dp/dV = \rho\,dp/d\rho$; $\beta = 1/E_v$; $\Delta V/V = -\Delta p/E_v$; gas: $E_v = p$ or $kp$. Speed of sound: $c = \sqrt{E_v/\rho}$, $c = \sqrt{kRT}$; $\text{Ma} = V/c$.

**Viscosity.** $\tau = \mu\,du/dy$; film: $\tau = \mu U/h$; $F = \tau A$; $\nu = \mu/\rho$; shaft: $T = \tau\,(2\pi R L)\,R$, $P = T\omega$, $U = \omega R$; falling sphere: $\mu = (\rho_s - \rho)g d^2/(18V)$. Conversions: 1 Pa$\cdot$s = 10 P = 1000 cP; 1 m$^2$/s = $10^4$ St = $10^6$ cSt; 1 lbf$\cdot$s/ft$^2$ = 47.88 Pa$\cdot$s; 1 ft$^2$/s = 0.0929 m$^2$/s.

**Non-Newtonian.** $\tau = K\,(du/dy)^n$; $\mu_a = K\,(du/dy)^{n-1}$; Bingham: $\tau = \tau_y + \mu_p\,du/dy$.

**Surface tension.** $\sigma = F/L$; $\Delta p = 4\sigma/d$ (droplet), $8\sigma/d$ (soap bubble), $2\sigma/d$ (jet); $h = 4\sigma\cos\theta/(\gamma d)$ (tube), $2\sigma\cos\theta/(\gamma t)$ (plates).

**Vapor pressure and cavitation.** Boiling at $p_v(T) = p$; $h_\text{max} = (p_\text{atm} - p_v)/\gamma$; $\text{Ca} = (p - p_v)/(\tfrac12\rho V^2)$.

**Constants.** $g = 9.81\ \text{m/s}^2$ (9.80665 standard); $g_c = 32.174\ \text{lbm}\cdot\text{ft/(lbf}\cdot\text{s}^2)$; water 1000 kg/m$^3$; $\sigma_\text{water} = 0.0728$ N/m at 20 $^\circ$C; $E_{v,\text{water}} = 2.2$ GPa; air $R = 287\ \text{J/kg}\cdot\text{K}$, $k = 1.4$.

---

## Appendix B. Board traps

1. **9.81 against 9.807 or 9.8.** The differences are 0.03 % and 0.1 %, below the choice spacing; use 9.81 unless the problem gives another value.
2. **SG and temperature.** SG is referred to 4 $^\circ$C water for ordinary liquids and to 15.6 $^\circ$C (60 $^\circ$F) for petroleum; the board correction $1 - 0.00072\,(t - 15.6)$ applies only to petroleum.
3. **Mass and force in English units.** lbm and lbf; slug versus lbm; $g_c$ appears with lbm.
4. **Poise, centipoise, Pa$\cdot$s.** 1 Pa$\cdot$s = 10 P. A viscosity "in centipoise" is the number in mPa$\cdot$s.
5. **Stokes against poise.** Kinematic (cm$^2$/s) against dynamic (dyne$\cdot$s/cm$^2$); convert only by dividing by density.
6. **Gauge pressure in a gas bulk modulus or in vapor pressure.** Both use absolute pressure.
7. **Radial clearance.** The film thickness is half the diametral difference.
8. **Droplet against soap bubble.** One surface against two, a factor of 2 in $\Delta p$.
9. **Diameter and radius.** Capillary formulas and $\Delta p$ formulas come in $d$ and $R$ versions; do not mix.
10. **Contact angle sign.** Mercury ($\theta > 90^\circ$) gives a negative $h$; report it as a depression.
11. **Liquid viscosity and temperature.** Liquids thin on heating, gases thicken; a table of viscosity at the wrong temperature is a common distractor.
12. **Mach limit.** Incompressible treatment of a gas flow holds for $\text{Ma} < 0.3$; the board slide's subsonic class (Ma below 0.8) names a flow regime and does not set the incompressibility limit.
13. **Hot water density.** Use the density at the stated temperature in suction-lift and head problems; 1000 kg/m$^3$ at 70 $^\circ$C is 2.3 % off.

---

## Appendix C. Source index

Textbook page numbers were not checked in the cloud; Hibbeler is cited by chapter and Cengel and Cimbala by chapter and section title.

| Source | Part used | Section of this pack |
|---|---|---|
| Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed., Ch. 1, Fundamental Concepts | fluid definition, density and specific weight, viscosity, surface tension, capillarity | 1, 2, 4, 6 |
| Cengel and Cimbala, Ch. 1 (continuum) | continuum hypothesis, Knudsen number | 1.2 |
| Cengel and Cimbala, Ch. 2, density and specific gravity | $\rho$, SG, density of gases | 2 |
| Cengel and Cimbala, Ch. 2, compressibility and speed of sound | $E_v$, $c$, Ma | 3 |
| Cengel and Cimbala, Ch. 2, viscosity | Newton's law, temperature effect, non-Newtonian fluids | 4, 5 |
| Cengel and Cimbala, Ch. 2, surface tension and capillary effect | $\Delta p$, capillary rise | 6 |
| Cengel and Cimbala, Ch. 2, vapor pressure and cavitation | $p_v$, Ca, cavitation damage | 7 |
| Cengel and Cimbala, Table A-3 | water $\rho$, $p_v$, $\mu$, $\sigma$ | 2.1, 4.5, 7.1 |

| PIPE Reviewer, Day 5 lesson, Fluid Mechanics | Section |
|---|---|
| 2-4 fluid definition, liquids and gases, ideal fluid | 1.1 |
| 5 list of properties | 2.1 |
| 6-7 bulk modulus and compressibility | 3.1 |
| 8-9 dynamic and kinematic viscosity | 4.1-4.3 |
| 10-11 viscosity examples (water at 70 $^\circ$C, block on oil film) | 4.3, 4.4 |
| 12-16 surface tension, capillary action, bubble and tube examples | 6 |
| 23 vapor pressure in the suction-lift example | 7.2 |
| 59-62 Mach number, speed of sound, sound in water example | 3.3 |
| 78-79 specific gravity, API gravity, temperature correction | 2.3 |
| 17-22, 24-58, 63-68 pressure, manometers, hydrostatic force, continuity, Bernoulli, orifices, drag, buoyancy | not used here (later packs) |
| 69-86 fuels and combustion | not used here (combustion pack) |

Water property values (density, vapor pressure, viscosity, surface tension) are the usual rounded table values; ethyl alcohol vapor pressure and the modulus of ethyl alcohol, mercury and glycerin are approximate values.

[^sg-misprint]: The lecture states the SG of the water as 0.0978. Water has SG about 0.98 at 70 $^\circ$C, and 0.978 reproduces the printed answers ($\nu = 4.11\times10^{-7}\ \text{m}^2/\text{s}$). *(PIPE Reviewer, slide 10)*

[^sigma-hg]: Published surface tensions of mercury in air range from about 0.37 to 0.52 N/m depending on the purity, the surface and the source; 0.44 N/m is used here and a problem that gives its own value must be solved with it.

[^etoh-pv]: Ethyl alcohol has a vapor pressure of about 5.9 kPa at 20 $^\circ$C; a problem normally states it.
