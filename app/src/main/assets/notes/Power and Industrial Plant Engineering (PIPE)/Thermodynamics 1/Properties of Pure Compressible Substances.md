---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Pure substances & steam properties"
subtopic:
  - "Saturation & phase change"
  - "Steam quality & properties"
  - "Critical & triple point"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Pure substance and working substance
  - Phases and molecular arrangement
  - Compressed (subcooled) liquid, saturated liquid, wet mixture, saturated vapor, superheated vapor
  - Saturation temperature and saturation pressure
  - Latent heat of fusion and vaporization
  - Degrees of superheat and degrees of subcooling
  - Critical point and triple point
  - Property diagrams (T-v, P-v, T-s, P-T, P-v-T)
  - Enthalpy as a combination property
  - Quality (dryness fraction) and moisture content
  - Saturated, superheated, and compressed-liquid steam tables
  - Linear interpolation
  - Compressed liquid approximation and reference states
sources:
  - "Çengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 3 (§3-1 to §3-5, pp. 111–134; Appendix 1–2 Steam Tables)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 1A, pp. 17–20"
  - "Agulan, Lesson 1.0 Introduction to Power Plant, slides 21–26 & Problem Solving handout, pp. 2–4"
tags:
  - Pure-substances-and-steam-properties
  - Saturation-and-phase-change
  - Steam-quality-and-properties
  - Critical-and-triple-point
needs:
  - "[[Temperature and the Zeroth Law]]"
---

# 1.3 Properties of Pure Compressible Substances

> [!abstract] Overview
> - **Section 1 (Pure substances and phases):** chemical homogeneity across single-phase and two-phase mixtures, molecular structure of solids, liquids, and gases, and plant definitions of working substance, steam, and vapor power cycles.
> - **Section 2 (Phase-change processes and saturation):** the five fluid states from compressed liquid to superheated vapor, $T_{\text{sat}}$–$P_{\text{sat}}$ dependence, degrees of subcooling and superheat, sensible vs. latent heat, and Worked Examples 1–2.
> - **Section 3 (Critical and triple points):** merging of saturated liquid and vapor at the critical state, supercritical fluids, triple-point equilibrium, and why substances such as dry ice sublime at 1 atm.
> - **Section 4 (Property diagrams):** $T$–$v$, $P$–$v$, $T$–$s$, $P$–$T$, and $P$–$v$–$T$ surfaces, and the distinction between contraction and expansion on freezing.
> - **Section 5 (Property tables and state evaluation):** enthalpy $h = u + Pv$, saturated tables (A–4, A–5), quality and mixture formulas, superheated vapor (A–6) with linear interpolation, compressed-liquid approximations (A–7), reference states, and Worked Examples 3–11.
> - **Section 6, Solving Guide, and Appendices:** seven folded self-checks, a 3-minute board solving guide, formula sheet, twelve board traps, and source mapping.

**Sources.** Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (2015), Chapter 3, §§3–1 to 3–5 (pp. 111–134) and Appendix 1–2 Property Tables (Tables A–4 to A–7, A–12, A–5E, A–6E); Capote and Mandawe, *Power Plant Engineering Reviewer*, Chapter 1A (pp. 17–20); Engr. Anthony Vic C. Agulan, *ME 414 Lesson 1.0 Introduction to Power Plant* (slides 21–26) and *Problem Solving* handout (pp. 2–4).

**How to read this pack.** Sections 1 to 4 build the physical model of phase change and the geometry of property diagrams. Section 5 turns that geometry into steam-table arithmetic across eleven fully verified worked examples. Use the Board-Exam Solving Guide right after Section 6 when practicing timed problems.

**Assumed background.** Thermodynamic systems, state postulate (two independent intensive properties fix a simple compressible state), and pressure conventions in [[Introduction, Systems, and Basic Concepts]]; temperature scales and thermal equilibrium in [[Temperature and the Zeroth Law]]. First-law energy balances appear in [[Energy, Work, Heat, and the First Law for Closed Systems]], entropy and $T$–$s$ calculations in [[Entropy]], and full steam plant cycles in [[Vapor and Combined Power Cycles]].

![[thermo-03-saturation-dome.png|480]]
*Roadmap of pure-substance states on a temperature–volume saturation dome: compressed liquid on the left, saturated liquid ($f$) and saturated vapor ($g$) bounding the wet mixture, the critical point at the peak, and superheated vapor on the right.*

---

## 1. Pure substances and phases

A substance that has a **fixed chemical composition throughout** is a **pure substance**. Water ($\mathrm{H_2O}$), nitrogen ($\mathrm{N_2}$), helium ($\mathrm{He}$), and carbon dioxide ($\mathrm{CO_2}$) are familiar examples. A pure substance need not consist of a single chemical element or compound: a **homogeneous mixture** of several elements or compounds also qualifies as a pure substance as long as its composition is uniform everywhere. Air in the gas phase is treated as a pure substance because its composition is uniform throughout the container. By contrast, a mixture of oil and water is not a pure substance because oil does not dissolve in water and separates into two chemically dissimilar layers. *(Çengel & Boles, p. 112)*

A **two-phase or multi-phase mixture** of a pure substance remains a pure substance provided every phase shares the **same chemical composition**. Liquid water mixed with ice, or liquid water mixed with steam, is a pure substance because every phase is $\mathrm{H_2O}$. A mixture of liquid air and gaseous air is **not** a pure substance because nitrogen and oxygen condense at different temperatures at a fixed pressure; the liquid phase ends up richer in oxygen than the gas phase above it. *(Çengel & Boles, p. 112)*

> [!info] Pure substance
> A **pure substance** is a substance that has a homogeneous and invariable chemical composition throughout, even when it undergoes a change of phase.
>
> Example: $\mathrm{H_2O}$ (liquid water, ice, steam, or any mixture of them), $\mathrm{NH_3}$, $\mathrm{CO_2}$, or single-phase gaseous air.
>
> *(Çengel & Boles, p. 112; Capote & Mandawe, p. 17)*

> [!info] Working substance
> A **working substance** is the fluid medium in a thermodynamic system from which energy can be stored, transferred, or extracted as heat and work.
>
> Example: steam in a Rankine power plant, air and combustion gases in a gas turbine, or R-134a in a vapor-compression refrigerator.
>
> *(Capote & Mandawe, p. 17)*

> [!info] Vapor power cycle
> A **vapor power cycle** is a power-generating cycle that uses steam (or another condensable vapor) as the working substance, alternately vaporizing and condensing it.
>
> Heat is added **externally** in the steam generator rather than inside working cylinders as in an internal combustion engine.[^vpc] The basic vapor power cycle is the Rankine cycle, developed in [[Vapor and Combined Power Cycles]].
>
> Example: coal-fired, geothermal, biomass, or nuclear steam power plants.
>
> *(Agulan L1.0, slide 21)*

> [!info] Steam
> **Steam** is water ($\mathrm{H_2O}$) in the vapor phase. It is a pure substance on its own and requires no air to exist; the water side of a steam power plant contains no air.[^steam]
>
> Plant terminology divides vapor-side states of water into **wet steam** (saturated vapor carrying suspended saturated-liquid droplets, $0 < x < 1$), **dry saturated steam** ($x = 1$), and **superheated steam**. Steam is produced by heating water at constant pressure, and most of the energy it holds per kilogram is the latent enthalpy $h_{fg}$ absorbed during boiling.
>
> *(Agulan L1.0, slide 21)*

> [!tip] Quick fact
> - Single-phase gaseous air is a pure substance; a two-phase mixture of liquid air and gaseous air is **not** a pure substance because the two phases have different compositions. *(Çengel & Boles, p. 112)*
> - True steam is invisible; the white plume seen above a kettle or cooling tower consists of condensed liquid water droplets suspended in air. *(Agulan L1.0, slide 21)*

Substances exist in three principal **phases**: solid, liquid, and gas. A substance may also have multiple distinct crystal or fluid structures within a principal phase, each counted as a separate phase because it has a uniform molecular arrangement separated by clear boundaries. Carbon appears in the solid phase as graphite or diamond; iron has three solid phases; helium has two liquid phases; and water ice exists in seven solid phases at pressures above $100\text{ MPa}$. *(Çengel & Boles, pp. 112, 122)*

> [!info] Phase
> A **phase** is a quantity of matter that has a distinct molecular arrangement, is homogeneous throughout, and is separated from other phases by identifiable boundary surfaces.
>
> *(Çengel & Boles, p. 112)*

At the microscopic level, intermolecular bond strength decreases from solid to liquid to gas:

- **Solid:** Molecules sit closely packed in a repeating three-dimensional lattice held together by strong attractive forces (and short-range repulsive forces if pushed closer), oscillating about fixed equilibrium positions at amplitudes that grow with temperature.
- **Liquid:** When thermal energy breaks groups of molecules free from the fixed lattice, the solid melts. Molecular spacing remains small, so intermolecular forces stay strong compared to gases, and molecules translate and rotate freely in clusters.
- **Gas (vapor):** Molecules are far apart with negligible molecular order and collide continuously with one another and the container walls, putting gases at much higher internal energy levels than liquids or solids at the same temperature. *(Çengel & Boles, pp. 112–113)*

![[1.3-03-pure-substance-phases.png|480]]
*Left: chemical homogeneity criterion distinguishing two-phase $\mathrm{H_2O}$ (pure) from liquid-plus-gas air and oil-plus-water (not pure); right: molecular spacing and motion across solid, liquid, and gas phases (Çengel & Boles, Figs. 3–1 to 3–4, pp. 112–113).*

---

## 2. Phase-change processes and saturation states

Pure substances follow the same general behavior during heating or cooling at constant pressure. Using water inside a frictionless piston–cylinder device maintained at $1\text{ atm}$ ($101.325\text{ kPa}$) illustrates five distinct states along a constant-pressure path. *(Çengel & Boles, pp. 114–115)*

### 2.1 The five fluid states at constant pressure

1. **State 1 — Compressed (subcooled) liquid ($20^\circ\text{C},\ 1\text{ atm}$):** Water is a liquid that is not about to vaporize. Because its temperature is below the boiling temperature at $1\text{ atm}$, it is called a **subcooled liquid**; equivalently, because its pressure exceeds the saturation pressure at $20^\circ\text{C}$, it is called a **compressed liquid**.
2. **State 2 — Saturated liquid ($100^\circ\text{C},\ 1\text{ atm}$):** As heat enters at constant pressure, temperature rises and specific volume increases slightly until the liquid reaches the verge of boiling. A liquid about to vaporize is a **saturated liquid** ($x = 0$).
3. **State 3 — Saturated liquid–vapor mixture ($100^\circ\text{C},\ 1\text{ atm}$):** Once boiling starts, **both temperature and pressure remain constant** throughout the entire phase change until the last drop of liquid vaporizes. Liquid and vapor coexist in equilibrium as a **wet mixture** ($0 < x < 1$).
4. **State 4 — Saturated vapor ($100^\circ\text{C},\ 1\text{ atm}$):** When the last drop of liquid vaporizes, the cylinder holds only vapor on the borderline of condensation. A vapor about to condense is a **saturated vapor** ($x = 1$).
5. **State 5 — Superheated vapor ($300^\circ\text{C},\ 1\text{ atm}$):** Adding further heat after complete vaporization raises both the temperature and the specific volume again. A vapor not about to condense is a **superheated vapor**. *(Çengel & Boles, pp. 114–115)*

Reversing the heat transfer cools the steam back along the same path and releases the exact same amount of heat at each stage. *(Çengel & Boles, p. 115)*

> [!info] Compressed (subcooled) liquid
> A **compressed liquid** (or **subcooled liquid**) is a liquid that is not about to vaporize: its pressure is higher than the saturation pressure for its temperature ($P > P_{\text{sat}@T}$), or equivalently its temperature is lower than the saturation temperature for its pressure ($T < T_{\text{sat}@P}$).
>
> Example: liquid water at $50^\circ\text{C}$ and $97.78\text{ kPa}$ ($T_{\text{sat}} = 99^\circ\text{C}$), or liquid water at $90^\circ\text{C}$ and $105\text{ kPa}$ ($P_{\text{sat}} = 70.18\text{ kPa}$).
>
> *(Çengel & Boles, p. 114; Capote & Mandawe, p. 18)*

> [!info] Saturated liquid
> A **saturated liquid** is a liquid that is about to vaporize: its temperature equals the saturation temperature at its pressure ($T = T_{\text{sat}@P}$), and it contains no vapor ($x = 0$).
>
> Example: liquid water at $50^\circ\text{C}$ and $12.35\text{ kPa}$.
>
> *(Çengel & Boles, p. 114; Capote & Mandawe, p. 18)*

> [!info] Vapor and wet vapor (saturated liquid–vapor mixture)
> **Vapor** denotes a gaseous phase that is near condensation or in contact with the liquid phase (for example, steam). A **wet vapor** (or **saturated liquid–vapor mixture**) is a two-phase equilibrium mixture of saturated liquid and saturated vapor.
>
> Inside the wet region, $P$ and $T$ are **not independent**: fixing one fixes the other through $T_{\text{sat}}(P)$. A second independent property ($x$, $v$, $u$, $h$, or $s$) is required to fix the state.
>
> *(Capote & Mandawe, pp. 18–19; Çengel & Boles, p. 114)*

> [!info] Saturated vapor
> A **saturated vapor** (or **dry saturated vapor**) is a vapor that is about to condense: its temperature and pressure lie on the saturation curve ($T = T_{\text{sat}@P}$), and it contains no liquid droplets ($x = 1$).
>
> Example: steam at $300^\circ\text{C}$ and $8.5879\text{ MPa}$ (Çengel Table A–4).
>
> *(Çengel & Boles, p. 114; Capote & Mandawe, p. 18)*

> [!info] Superheated vapor
> A **superheated vapor** is a vapor that is not about to condense: its temperature exceeds the saturation temperature at its pressure ($T > T_{\text{sat}@P}$), or its pressure is lower than the saturation pressure at its temperature ($P < P_{\text{sat}@T}$).
>
> Example: steam at $350^\circ\text{C}$ and $11.88\text{ MPa}$ ($T_{\text{sat}} = 323.91^\circ\text{C}$).
>
> *(Çengel & Boles, p. 115; Capote & Mandawe, p. 18)*

### 2.2 Saturation temperature and saturation pressure

Stating that "water boils at $100^\circ\text{C}$" without naming the pressure is incomplete.[^tsat] The boiling temperature of every pure substance depends directly on pressure. At $101.325\text{ kPa}$ ($1\text{ atm}$), water boils at $99.97^\circ\text{C}$; raising pressure to $500\text{ kPa}$ raises the boiling temperature to $151.83^\circ\text{C}$; at $3976\text{ kPa}$ ($\approx 40\text{ atm}$), water boils at $250^\circ\text{C}$. Conversely, at $25^\circ\text{C}$, water boils if pressure is dropped to $3.17\text{ kPa}$. *(Çengel & Boles, pp. 115–116)*

> [!info] Saturation temperature ($T_{\text{sat}}$) and saturation pressure ($P_{\text{sat}}$)
> **Saturation temperature** $T_{\text{sat}}$ is the temperature at which a pure substance changes phase at a given pressure. **Saturation pressure** $P_{\text{sat}}$ is the pressure at which a pure substance changes phase at a given temperature.
>
> Formula: $T_{\text{sat}} = f(P_{\text{sat}})$ and $P_{\text{sat}} = f(T_{\text{sat}})$ (one-to-one along the liquid–vapor curve)
>
> Units: $^\circ\text{C}$ or $\text{K}$ for $T_{\text{sat}}$; $\text{kPa}$ or $\text{MPa}$ for $P_{\text{sat}}$
>
> *(Çengel & Boles, p. 115; Capote & Mandawe, p. 18)*

> [!info] Degrees of superheat (${}^\circ\text{SH}$) and degrees of subcooling (${}^\circ\text{SC}$ / ${}^\circ\text{SB}$)
> **Degrees of superheat** is the temperature excess of a superheated vapor above its saturation temperature at the same pressure. **Degrees of subcooling** is the temperature deficit of a subcooled liquid below its saturation temperature at the same pressure.
>
> Formula: ${}^\circ\text{SH} = T_{\text{actual}} - T_{\text{sat}@P}$ and ${}^\circ\text{SC} = {}^\circ\text{SB} = T_{\text{sat}@P} - T_{\text{actual}}$
>
> Units: $^\circ\text{C}$ ($\text{K}$) or $^\circ\text{F}$ ($\text{R}$)
>
> *(Capote & Mandawe, p. 19; Agulan L1.0, slide 24 — Agulan writes ${}^\circ\text{SB}$, Capote & Mandawe write ${}^\circ\text{SC}$)*

> [!info] Sensible heat and latent heat
> **Sensible heat** is heat transfer that changes the temperature of a substance without a change of phase. **Latent heat** is heat transfer that changes the phase of a substance at constant temperature (and constant pressure for a pure substance).
>
> - **Latent heat of fusion:** energy absorbed during melting (equals energy released during freezing). For water at $1\text{ atm}$, $h_{if} = 333.7\text{ kJ/kg}$.
> - **Latent heat of vaporization ($h_{fg}$):** energy absorbed by unit mass of saturated liquid to vaporize completely at constant pressure and temperature (equals energy released during condensation).[^hfg] For water at $1\text{ atm}$, $h_{fg} = 2256.5\text{ kJ/kg}$ (Çengel Table A–5; $2257.0\text{ kJ/kg}$ in Keenan–Keyes).
>
> *(Çengel & Boles, p. 116; Agulan L1.0, slides 25–26)*

> [!tip] Quick fact
> - At $1\text{ atm}$, water's latent heat of fusion is $333.7\text{ kJ/kg}$ and its latent heat of vaporization is $2256.5\text{ kJ/kg}$ (about $6.8\times$ larger). *(Çengel & Boles, p. 116)*
> - Atmospheric pressure drops with altitude, lowering the boiling point of water by roughly **$3^\circ\text{C}$ per $1000\text{ m}$** of elevation. *(Çengel & Boles, p. 116)*
> - In a pressure cooker at $3\text{ atm}$ ($\approx 304\text{ kPa}$), water boils near $134^\circ\text{C}$ and cuts cooking time sharply; in **vacuum cooling** of leafy vegetables, pumping the chamber down to $0.61\text{ kPa}$ evaporates surface moisture and drops product temperature to $0^\circ\text{C}$ without external refrigeration. *(Çengel & Boles, pp. 116–117)*
> - Use **MPa** and **kPa** (capital M, lowercase k); older Philippine reviewers inconsistently print "Mpa" or "Kpa".

| Elevation (m) | Standard atmospheric pressure $P$ (kPa) | Water boiling temperature $T_{\text{sat}}$ ($^\circ\text{C}$) |
|---|---|---|
| 0 | 101.33 | 100.0 |
| 1,000 | 89.55 | 96.5 |
| 2,000 | 79.50 | 93.3 |
| 5,000 | 54.05 | 83.3 |
| 10,000 | 26.50 | 66.3 |
| 20,000 | 5.53 | 34.7 |

*Variation of standard atmospheric pressure and boiling temperature of water with altitude (Çengel & Boles, Table 3–2, p. 117).*

![[1.3-04-water-psat-tsat-curve.png|480]]
*Left: liquid–vapor saturation curve $P_{\text{sat}}(T_{\text{sat}})$ of water from Çengel Table A–4 across 1 atm, a 3 atm pressure cooker, and boiler pressures; right: drop in boiling temperature with elevation from Table 3–2.*

### 2.3 Phase identification rule

To classify any state of a pure substance, compare one given property against the **saturation property evaluated at the other given property**:

| Comparison against saturation state | Phase |
|---|---|
| $P_{\text{given}} > P_{\text{sat}}$ **at the given $T$** | Compressed liquid |
| $T_{\text{given}} < T_{\text{sat}}$ **at the given $P$** | Subcooled (compressed) liquid |
| $P_{\text{given}} < P_{\text{sat}}$ **at the given $T$** | Superheated vapor |
| $T_{\text{given}} > T_{\text{sat}}$ **at the given $P$** | Superheated vapor |
| $T_{\text{given}} = T_{\text{sat}@P}$ (or $P_{\text{given}} = P_{\text{sat}@T}$) | On the saturation line — saturated liquid ($x=0$), wet mixture ($0 < x < 1$), or saturated vapor ($x=1$) |

*(Capote & Mandawe, p. 20; Çengel & Boles, pp. 133–134)*

> [!note] Why naming the reference state matters
> $P_{\text{sat}}$ and $T_{\text{sat}}$ vary along the saturation curve, not as fixed constants. Always evaluate $T_{\text{sat}}$ at the **given pressure** or $P_{\text{sat}}$ at the **given temperature**. On the saturation line, $P$ and $T$ are dependent, so a state cannot be placed between $x=0$ and $x=1$ unless $x$, $v$, $u$, $h$, or $s$ is also specified.

> [!example] Worked Example 1. Phase of lecture states and degrees of superheat/subcooling *(Agulan L1.0, slides 21–24)*
> Classify each state of $\mathrm{H_2O}$ listed in the lecture and compute ${}^\circ\text{SH}$ or ${}^\circ\text{SB}$ for the last three states. Compare the lecture's Keenan–Keyes values with Çengel 8e (IAPWS-95/97).
>
> **Basis.** Compare each given property against $T_{\text{sat}@P}$ (Table A–5) or $P_{\text{sat}@T}$ (Table A–4).
>
> | State given | Reference property | Lecture (Keenan–Keyes) | Çengel 8e | Comparison | Phase |
> |---|---|---|---|---|---|
> | Water at $101.325\text{ kPa}$ | $T_{\text{sat}}$ at $101.325\text{ kPa}$ | $100^\circ\text{C}$ | $99.97^\circ\text{C}$ (A–5) | boils at $T_{\text{sat}}$ | Saturation line |
> | Steam at $10\text{ MPa}$ | $T_{\text{sat}}$ at $10\text{ MPa}$ | $311.06^\circ\text{C}$ | $311.00^\circ\text{C}$ (A–5) | condenses at $T_{\text{sat}}$ | Saturation line |
> | Liquid water, $60^\circ\text{C},\ 101.325\text{ kPa}$ | $T_{\text{sat}}$ at $101.325\text{ kPa}$ | $100^\circ\text{C}$ | $99.97^\circ\text{C}$ (A–5) | $60 < T_{\text{sat}}$ | Subcooled liquid |
> | Liquid water, $110\text{ kPa},\ 100^\circ\text{C}$ | $P_{\text{sat}}$ at $100^\circ\text{C}$ | $101.325\text{ kPa}$ | $101.42\text{ kPa}$ (A–4) | $110 > P_{\text{sat}}$ | Compressed liquid |
> | Liquid water, $233.90^\circ\text{C},\ 3\text{ MPa}$ | $T_{\text{sat}}$ at $3\text{ MPa}$ | $233.90^\circ\text{C}$ | $233.85^\circ\text{C}$ (A–5) | $T = T_{\text{sat}}$ | Saturated liquid ($x=0$ from "liquid") |
> | Steam, $212.42^\circ\text{C},\ 2\text{ MPa}$ | $T_{\text{sat}}$ at $2\text{ MPa}$ | $212.42^\circ\text{C}$ | $212.38^\circ\text{C}$ (A–5) | $T = T_{\text{sat}}$ | Saturated vapor ($x=1$ from "saturated vapor") |
> | Steam, $300^\circ\text{C},\ 5\text{ MPa}$ | $T_{\text{sat}}$ at $5\text{ MPa}$ | $263.99^\circ\text{C}$ | $263.94^\circ\text{C}$ (A–5) | $300 > T_{\text{sat}}$ | Superheated vapor |
> | Steam, $200^\circ\text{C},\ 101.325\text{ kPa}$ | $T_{\text{sat}}$ at $101.325\text{ kPa}$ | $100^\circ\text{C}$ | $99.97^\circ\text{C}$ (A–5) | $200 > T_{\text{sat}}$ | Superheated vapor |
> | Liquid water, $90^\circ\text{C},\ 101.325\text{ kPa}$ | $T_{\text{sat}}$ at $101.325\text{ kPa}$ | $100^\circ\text{C}$ | $99.97^\circ\text{C}$ (A–5) | $90 < T_{\text{sat}}$ | Subcooled liquid |
>
> **Step 1. Degrees of superheat at $300^\circ\text{C},\ 5\text{ MPa}$**
>
> ${}^\circ\text{SH}_{5\text{ MPa}} = T_{\text{actual}} - T_{\text{sat}@5\text{ MPa}}$
>
> ${}^\circ\text{SH}_{5\text{ MPa}} = 300 - 263.94 = 36.06^\circ\text{C}$ (lecture Keenan–Keyes: $300 - 263.99 = 36.01^\circ\text{C}$)
>
> **Step 2. Degrees of superheat at $200^\circ\text{C},\ 101.325\text{ kPa}$**
>
> ${}^\circ\text{SH}_{101.325\text{ kPa}} = 200 - 99.97 = 100.03^\circ\text{C}$ (lecture Keenan–Keyes: $200 - 100 = 100^\circ\text{C}$)
>
> **Step 3. Degrees of subcooling at $90^\circ\text{C},\ 101.325\text{ kPa}$**
>
> ${}^\circ\text{SB}_{101.325\text{ kPa}} = T_{\text{sat}@101.325\text{ kPa}} - T_{\text{actual}}$
>
> ${}^\circ\text{SB}_{101.325\text{ kPa}} = 99.97 - 90 = 9.97^\circ\text{C}$ (lecture Keenan–Keyes: $100 - 90 = 10^\circ\text{C}$)
>
> > [!success] Answer
> > Subcooled: $60^\circ\text{C}$ and $90^\circ\text{C}$ at $101.325\text{ kPa}$ (${}^\circ\text{SB} = 9.97^\circ\text{C}$); Compressed: $110\text{ kPa},\ 100^\circ\text{C}$; Saturated: $233.90^\circ\text{C}$ at $3\text{ MPa}$ (liquid) and $212.42^\circ\text{C}$ at $2\text{ MPa}$ (vapor); Superheated: $300^\circ\text{C}$ at $5\text{ MPa}$ (${}^\circ\text{SH} = 36.06^\circ\text{C}$) and $200^\circ\text{C}$ at $101.325\text{ kPa}$ (${}^\circ\text{SH} = 100.03^\circ\text{C}$).[^tables]

![[1.3-01-water-heating-curve-101kPa.png|480]]
*Temperature against specific enthalpy for water heated at $101.325\text{ kPa}$ from $60^\circ\text{C}$ liquid to $200^\circ\text{C}$ steam, showing sensible liquid heating, the latent boiling plateau $h_{fg}$, sensible vapor heating, ${}^\circ\text{SB}$, and ${}^\circ\text{SH}$.*

> [!example] Worked Example 2. Constant-pressure heating from $60^\circ\text{C}$ liquid to $200^\circ\text{C}$ steam *(Agulan L1.0, slides 21–26)*
> Water at $60^\circ\text{C}$ and $101.325\text{ kPa}$ is heated at constant pressure until it becomes steam at $200^\circ\text{C}$. Find the sensible heat added to the liquid, the latent heat, the sensible heat added to the vapor, the total heat added per kilogram, the latent fraction, and the end-state ${}^\circ\text{SB}$ and ${}^\circ\text{SH}$.
>
> **Basis.** Constant-pressure heating with negligible $\Delta KE$ and $\Delta PE$ gives $q = \Delta h$. Properties from Çengel 8e, Tables A–4, A–5, and A–6.
>
> **Step 1. State 1 (subcooled liquid at $60^\circ\text{C},\ 101.325\text{ kPa}$)**
>
> Using the compressed-liquid approximation $h_1 \approx h_{f@60^\circ\text{C}}$ from Table A–4 ($P_{\text{sat}} = 19.947\text{ kPa}$, $v_f = 0.001017\text{ m}^3\text{/kg}$, $h_f = 251.18\text{ kJ/kg}$):
>
> $h_1 = 251.18\text{ kJ/kg}$
>
> *(Reference pressure check: $v_f(P - P_{\text{sat}}) = (0.001017\text{ m}^3\text{/kg})(101.325 - 19.947)\text{ kPa} = 0.083\text{ kJ/kg}$, negligible.)*
>
> **Step 2. States 2 and 3 (saturated liquid and vapor at $101.325\text{ kPa}$, Table A–5)**
>
> $T_{\text{sat}} = 99.97^\circ\text{C}$, $h_f = 419.06\text{ kJ/kg}$, $h_{fg} = 2256.5\text{ kJ/kg}$, $h_g = 2675.6\text{ kJ/kg}$.
>
> **Step 3. State 4 (superheated vapor at $200^\circ\text{C},\ 101.325\text{ kPa}$, Table A–6)**
>
> Interpolate in pressure at $200^\circ\text{C}$ between $0.10\text{ MPa}$ and $0.20\text{ MPa}$:
>
> | $P$ (MPa) | $h$ at $200^\circ\text{C}$ (kJ/kg) |
> |---|---|
> | 0.10 | 2875.5 |
> | **0.101325** | **2875.44** |
> | 0.20 | 2870.7 |
>
> $f = \dfrac{0.101325 - 0.10}{0.20 - 0.10} = 0.01325$
>
> $h_4 = 2875.5 + (0.01325)(2870.7 - 2875.5) = 2875.44\text{ kJ/kg}$
>
> **Step 4. Sensible heat to liquid ($1 \to 2$)**
>
> $q_{12} = h_f - h_1 = 419.06 - 251.18 = 167.88\text{ kJ/kg}$
>
> **Step 5. Latent heat ($2 \to 3$)**
>
> $q_{23} = h_{fg} = 2256.5\text{ kJ/kg}$
>
> **Step 6. Sensible heat to vapor ($3 \to 4$)**
>
> $q_{34} = h_4 - h_g = 2875.44 - 2675.6 = 199.84\text{ kJ/kg}$
>
> **Step 7. Total heat and latent share**
>
> $q_{14} = h_4 - h_1 = 2875.44 - 251.18 = 2624.26\text{ kJ/kg}$ *(sum of rounded parts: $167.88 + 2256.5 + 199.84 = 2624.22\text{ kJ/kg}$, $0.04\text{ kJ/kg}$ table rounding)*
>
> $\dfrac{q_{23}}{q_{14}} = \dfrac{2256.5}{2624.26} = 0.8599 \approx 86.0\%$
>
> **Step 8. Degrees of subcooling and superheat**
>
> ${}^\circ\text{SB}_1 = T_{\text{sat}} - T_1 = 99.97 - 60 = 39.97^\circ\text{C}$
>
> ${}^\circ\text{SH}_4 = T_4 - T_{\text{sat}} = 200 - 99.97 = 100.03^\circ\text{C}$
>
> > [!success] Answer
> > Liquid sensible heat $= 167.88\text{ kJ/kg}$; latent heat $= 2256.5\text{ kJ/kg}$ ($86.0\%$ of total); vapor sensible heat $= 199.84\text{ kJ/kg}$; total heat $= 2624.26\text{ kJ/kg}$; ${}^\circ\text{SB}_1 = 39.97^\circ\text{C}$ and ${}^\circ\text{SH}_4 = 100.03^\circ\text{C}$.

---

## 3. Critical and triple points

As pressure rises, the horizontal boiling plateau on a $T$–$v$ diagram becomes shorter because saturated liquid specific volume grows and saturated vapor specific volume shrinks. At the **critical pressure**, the plateau shrinks to zero length and the saturated liquid and saturated vapor states merge into a single state. *(Çengel & Boles, pp. 118–119)*

> [!info] Critical point
> The **critical point** is the state at which the saturated liquid and saturated vapor states become identical ($v_{fg} = 0$, $h_{fg} = 0$, $s_{fg} = 0$), marking the highest temperature and pressure at which liquid and vapor can coexist in equilibrium.
>
> For water: $P_{\text{cr}} = 22.064\text{ MPa}$, $T_{\text{cr}} = 373.95^\circ\text{C}$ ($647.10\text{ K}$), $v_{\text{cr}} = 0.003106\text{ m}^3\text{/kg}$.[^cengel-pcr]
>
> *(Çengel & Boles, pp. 118–119, Table A–1; Capote & Mandawe, p. 20; Agulan L1.0, slide 26)*

> [!info] Supercritical fluid
> At pressures above $P_{\text{cr}}$, a pure substance exhibits **no distinct boiling process** and no phase boundary separating liquid from vapor: its density and specific volume vary continuously with temperature. By convention, states above $T_{\text{cr}}$ are called superheated vapor (or gas) and states below $T_{\text{cr}}$ are called compressed liquid.
>
> *(Çengel & Boles, p. 119)*

Under specific conditions, **all three principal phases**—solid, liquid, and vapor—can coexist in thermodynamic equilibrium. On a $P$–$T$ diagram this state is a single point called the **triple point**; on $P$–$v$ and $T$–$v$ diagrams, where specific volume varies from solid to vapor, it appears as a horizontal **triple line**. *(Çengel & Boles, p. 121)*

> [!info] Triple point and triple line
> The **triple point** is the unique state of temperature and pressure at which solid, liquid, and vapor phases of a pure substance **coexist in equilibrium**.[^triple] On $P$–$v$ and $T$–$v$ coordinates, these states share $T_{\text{tp}}$ and $P_{\text{tp}}$ across different specific volumes and form the **triple line**.
>
> For water: $T_{\text{tp}} = 0.01^\circ\text{C}$ ($273.16\text{ K}$), $P_{\text{tp}} = 0.6117\text{ kPa}$ ($0.61\text{ kPa}$).
>
> *(Çengel & Boles, pp. 121–122, Table A–4; Agulan L1.0, slide 26)*

> [!info] Sublimation
> **Sublimation** is the direct phase transition from solid to vapor without passing through the liquid phase. It is the only solid-to-vapor path available at pressures below the triple-point pressure ($P < P_{\text{tp}}$), where no stable liquid phase can exist.
>
> Example: solid $\mathrm{CO_2}$ (dry ice), whose triple-point pressure is $517\text{ kPa}$, sublimes directly into gas at $1\text{ atm}$ ($101.325\text{ kPa} < 517\text{ kPa}$).
>
> *(Çengel & Boles, p. 122)*

> [!tip] Quick fact
> - **Water critical point:** $P_{\text{cr}} = 22.064\text{ MPa}$ ($22{,}064\text{ kPa}$), $T_{\text{cr}} = 373.95^\circ\text{C}$ ($647.1\text{ K}$), $v_{\text{cr}} = 0.003106\text{ m}^3\text{/kg}$, $h_{fg} = 0$. *(Çengel Table A–4 / Table A–1)*
> - **Water triple point:** $T_{\text{tp}} = 0.01^\circ\text{C}$ ($273.16\text{ K}$), $P_{\text{tp}} = 0.6117\text{ kPa}$. *(Çengel Table A–4)*
> - **Expansion on freezing:** Most substances contract on freezing, so their solid–liquid fusion line slopes right on $P$–$T$. Water **expands on freezing** ($\rho_{\text{ice}} < \rho_{\text{liquid}}$), so its fusion line leans slightly left—raising pressure lowers water's melting temperature (ice stays liquid at $-20^\circ\text{C}$ under $200\text{ MPa}$). *(Çengel & Boles, pp. 121–122)*

| Substance | Formula | Triple-point temp. $T_{\text{tp}}$ (K) | Triple-point press. $P_{\text{tp}}$ (kPa) |
|---|---|---|---|
| Water | $\mathrm{H_2O}$ | 273.16 | 0.61 |
| Carbon dioxide | $\mathrm{CO_2}$ | 216.55 | 517 |
| Ammonia | $\mathrm{NH_3}$ | 195.40 | 6.076 |
| Nitrogen | $\mathrm{N_2}$ | 63.18 | 12.6 |
| Oxygen | $\mathrm{O_2}$ | 54.36 | 0.152 |
| Mercury | $\mathrm{Hg}$ | 234.2 | $1.65 \times 10^{-7}$ |
| Acetylene | $\mathrm{C_2H_2}$ | 192.4 | 120 |

*Selected triple-point temperatures and pressures (Çengel & Boles, Table 3–3, p. 122).*

![[1.3-02-water-p-t-phase-diagram.png|480]]
*$P$–$T$ phase diagram of water computed from IAPWS formulations. Sublimation, fusion, and vaporization curves meet at the triple point ($0.01^\circ\text{C},\ 0.6117\text{ kPa}$); the vaporization curve ends at the critical point ($373.95^\circ\text{C},\ 22.064\text{ MPa}$); the fusion curve leans slightly left because ice expands on freezing.*

---

## 4. Property diagrams ($T$–$v$, $P$–$v$, $T$–$s$, $P$–$v$–$T$)

Connecting all saturated liquid states across pressures forms the **saturated liquid line**, and connecting all saturated vapor states forms the **saturated vapor line**. The two lines meet at the critical point to form the **vapor dome** (saturation dome). *(Çengel & Boles, p. 119)*

> [!info] Vapor dome boundaries
> - **Saturated liquid line ($x = 0$):** left flank of the dome, bounding the compressed liquid region on the left and the wet mixture region on the right.
> - **Saturated vapor line ($x = 1$):** right flank of the dome, bounding the wet mixture region on the left and the superheated vapor region on the right.
>
> *(Çengel & Boles, pp. 119–120)*

### 4.1 $T$–$v$ and $P$–$v$ diagrams

On a **$T$–$v$ diagram**, constant-pressure lines (**isobars**) rise steeply through the compressed liquid region, run horizontally across the wet dome at $T_{\text{sat}}$, and slope upward to the right in the superheated vapor region. Higher pressures sit at higher saturation temperatures and shorter horizontal plateaus. *(Çengel & Boles, pp. 119–120)*

On a **$P$–$v$ diagram**, the dome has the same bell-like outline, but constant-temperature lines (**isotherms**) trend **downward** from left to right. Lowering the pressure of compressed liquid water at constant temperature (for example, by removing weights from a piston at $150^\circ\text{C}$) causes volume to expand slightly until reaching $P_{\text{sat}}$ ($0.4762\text{ MPa}$), crossing the dome horizontally at constant $P$ and $T$, and then expanding downward as superheated vapor. *(Çengel & Boles, p. 120)*

When the solid phase is added to $P$–$v$ or $T$–$v$ coordinates, the horizontal **triple line** marks the boundary above which liquid–vapor mixtures exist and below which only **solid–vapor** mixtures exist. Substances that contract on freezing show a solid–liquid band leaning left of the liquid line, whereas substances that expand on freezing (such as water) show the solid phase overlapping at larger specific volume than liquid. *(Çengel & Boles, pp. 120–121)*

> [!tip] Quick fact
> - On a $T$–$v$ diagram, constant-$P$ lines slope **upward** in single-phase regions; on a $P$–$v$ diagram, constant-$T$ lines slope **downward**. *(Çengel & Boles, p. 120)*
> - The $P$–$v$, $T$–$v$, and $P$–$T$ diagrams are two-dimensional **projections** of the three-dimensional $P$–$v$–$T$ equilibrium surface: single-phase regions are curved surfaces, while two-phase regions are ruled surfaces perpendicular to the $P$–$T$ plane (projecting onto lines on $P$–$T$). *(Çengel & Boles, pp. 123–124)*

![[1.3-05-tv-pv-property-diagrams.png|480]]
*(a) $T$–$v$ diagram showing upward-sloping isobars and a supercritical curve ($P > P_{\text{cr}}$) with no boiling plateau; (b) $P$–$v$ diagram showing downward-sloping isotherms and the horizontal triple line (Çengel & Boles, Figs. 3–16, 3–17, 3–19, pp. 119–121).*

### 4.2 $P$–$v$ and $T$–$s$ diagrams in power plant practice

In vapor power and refrigeration calculations, the **$T$–$s$ diagram** replaces specific volume with specific entropy $s$ as the horizontal axis, making heat addition and isentropic expansion easy to read visually (developed further in [[Entropy]] and [[Vapor and Combined Power Cycles]]). The reviewer diagrams below show the standard $P$–$v$ and $T$–$s$ region layouts side by side. *(Capote & Mandawe, p. 17)*

![[ppe-ch01a-thermo-fig-12.png|480]]
*$P$–$v$ diagram of a pure substance from Capote & Mandawe (Ch. 1A, p. 17, Fig. 12): compressed liquid left of the saturated liquid line, wet region inside the dome, superheated vapor to the right, and supercritical region above the critical point.*

![[ppe-ch01a-thermo-fig-13.png|480]]
*$T$–$s$ diagram of a pure substance from Capote & Mandawe (Ch. 1A, p. 17, Fig. 13) showing the same fluid regions plotted against temperature and entropy.*

---

## 5. Property tables and state evaluation

For real vapors such as steam and refrigerants, property relations are too nonlinear for simple equations of state, so values are tabulated separately by region: **saturated** (Tables A–4 and A–5), **superheated vapor** (Table A–6), **compressed liquid** (Table A–7), and **saturated solid–vapor** (Table A–8). English-unit equivalents carry an `E` suffix (e.g., A–5E, A–6E). *(Çengel & Boles, pp. 124–125)*

### 5.1 Enthalpy as a combination property

In control-volume energy balances (turbines, boilers, condensers, pumps), internal energy $u$ regularly appears paired with flow work $Pv$. Defining **enthalpy** $h = u + Pv$ simplifies those equations. *(Çengel & Boles, p. 124)*

> [!info] Enthalpy ($h$, $H$)
> **Enthalpy** is a combination property defined as the sum of internal energy and the product of pressure and volume.
>
> Formula: $h = u + Pv$ (specific) and $H = U + PV$ (total)
>
> Units: $\text{kJ/kg}$ (specific), $\text{kJ}$ (total); English: $\text{Btu/lbm}$ and $\text{Btu}$
>
> *(Çengel & Boles, p. 124, Eqs. 3–1 and 3–2)*

> [!tip] Quick fact
> - Always verify $Pv$ unit conversions before adding to $u$: $1\text{ kPa}\cdot\text{m}^3 = 1\text{ kJ}$, $1\text{ bar}\cdot\text{m}^3 = 100\text{ kJ}$, $1\text{ MPa}\cdot\text{m}^3 = 1000\text{ kJ}$, and $1\text{ psia}\cdot\text{ft}^3 = 0.18505\text{ Btu}$. *(Çengel & Boles, Fig. 3–26, p. 124)*
> - Richard Mollier originally called $u + Pv$ "heat content" and "total heat"; modern thermodynamics replaced those names with **enthalpy** in the 1930s. If $u$ is omitted from a chart, recover it from $u = h - Pv$. *(Çengel & Boles, pp. 124–125)*

### 5.2 Saturated liquid and saturated vapor states (Tables A–4 and A–5)

Tables A–4 and A–5 contain identical saturation data for water: **Table A–4** is indexed by temperature $T$, while **Table A–5** is indexed by pressure $P$. Enter Table A–4 when $T$ is given, and Table A–5 when $P$ is given. Subscript $f$ denotes saturated liquid, $g$ denotes saturated vapor, and $fg$ denotes the vaporization difference ($y_{fg} = y_g - y_f$). *(Çengel & Boles, p. 125)*

> [!example] Worked Example 3. Pressure of saturated liquid in a tank *(Çengel & Boles, Example 3–1, p. 125)*
> A rigid tank contains $50\text{ kg}$ of saturated liquid water at $90^\circ\text{C}$. Determine the pressure in the tank and the volume of the tank.
>
> **Basis.** Saturated liquid water ($x = 0$), $m = 50\text{ kg}$, $T = 90^\circ\text{C}$. Properties from Table A–4.
>
> **Step 1. Read saturation pressure at $90^\circ\text{C}$ (Table A–4)**
>
> $P = P_{\text{sat}@90^\circ\text{C}} = 70.183\text{ kPa}$
>
> **Step 2. Read saturated liquid specific volume at $90^\circ\text{C}$ (Table A–4)**
>
> $v = v_{f@90^\circ\text{C}} = 0.001036\text{ m}^3\text{/kg}$
>
> **Step 3. Compute tank volume**
>
> $V = m v = (50\text{ kg})(0.001036\text{ m}^3\text{/kg}) = 0.0518\text{ m}^3$
>
> > [!success] Answer
> > $P = 70.183\text{ kPa}$, $V = 0.0518\text{ m}^3$.

> [!example] Worked Example 4. Temperature of saturated vapor in a cylinder *(Çengel & Boles, Example 3–2, p. 126)*
> A piston–cylinder device contains $2\text{ ft}^3$ of saturated water vapor at $50\text{ psia}$ pressure. Determine the temperature and the mass of the vapor inside the cylinder.
>
> **Basis.** Saturated water vapor ($x = 1$), $V = 2\text{ ft}^3$, $P = 50\text{ psia}$. Properties from English Table A–5E.
>
> **Step 1. Read saturation temperature and vapor specific volume at $50\text{ psia}$ (Table A–5E)**
>
> $T = T_{\text{sat}@50\text{ psia}} = 280.99\,^\circ\text{F}$
>
> $v = v_{g@50\text{ psia}} = 8.5175\text{ ft}^3\text{/lbm}$
>
> **Step 2. Compute vapor mass**
>
> $m = \dfrac{V}{v} = \dfrac{2\text{ ft}^3}{8.5175\text{ ft}^3\text{/lbm}} = 0.2348\text{ lbm} \approx 0.235\text{ lbm}$
>
> > [!success] Answer
> > $T = 280.99\,^\circ\text{F}$, $m = 0.235\text{ lbm}$.

> [!example] Worked Example 5. Volume and energy change during evaporation *(Çengel & Boles, Example 3–3, p. 126)*
> A mass of $200\text{ g}$ of saturated liquid water is completely vaporized at a constant pressure of $100\text{ kPa}$. Determine (a) the volume change and (b) the amount of energy transferred to the water.
>
> **Basis.** Constant-pressure vaporization from $x=0$ to $x=1$ at $P = 100\text{ kPa}$, $m = 200\text{ g} = 0.2\text{ kg}$, $q = h_{fg}$. Properties from Table A–5.
>
> **Step 1. Read $v_f$, $v_g$, and $h_{fg}$ at $100\text{ kPa}$ (Table A–5)**
>
> $v_f = 0.001043\text{ m}^3\text{/kg}$, $v_g = 1.6941\text{ m}^3\text{/kg}$, $h_{fg} = 2257.5\text{ kJ/kg}$
>
> $v_{fg} = v_g - v_f = 1.6941 - 0.001043 = 1.6931\text{ m}^3\text{/kg}$ *(truncated to four decimals matching $v_g$)*
>
> **Step 2. Volume change**
>
> $\Delta V = m v_{fg} = (0.2\text{ kg})(1.6931\text{ m}^3\text{/kg}) = 0.3386\text{ m}^3$
>
> **Step 3. Energy transferred**
>
> $Q = m h_{fg} = (0.2\text{ kg})(2257.5\text{ kJ/kg}) = 451.5\text{ kJ}$
>
> > [!success] Answer
> > (a) $\Delta V = 0.3386\text{ m}^3$; (b) $Q = 451.5\text{ kJ}$.

### 5.3 Saturated liquid–vapor mixtures and quality

Inside the vapor dome, the proportions of liquid and vapor are tracked by **quality** $x$ (dryness fraction) or **moisture content** $y$. *(Çengel & Boles, pp. 127–128; Agulan L1.0, slide 25)*

> [!info] Quality ($x$) and percentage moisture ($y$)
> **Quality** (dryness fraction) is the ratio of the mass of saturated vapor to the total mass of a saturated mixture. **Moisture** is the ratio of the mass of saturated liquid to the total mass. Both are defined **only** for saturated mixtures ($0 \le x \le 1$, or $0\% \le x \le 100\%$).
>
> Formula: $x = \dfrac{m_g}{m_t}$, $\quad y = \dfrac{m_f}{m_t} = 1 - x$, $\quad m_t = m_f + m_g$
>
> Units: dimensionless fraction ($0$ to $1$) or percent ($0\%$ to $100\%$)
>
> *(Çengel & Boles, p. 127; Capote & Mandawe, p. 19; Agulan L1.0, slide 25)*

Because volume, internal energy, enthalpy, and entropy are extensive properties, the total property of a two-phase mixture equals the sum of its liquid and vapor parts ($V = V_f + V_g = m_f v_f + m_g v_g$). Dividing by $m_t$ and substituting $m_f/m_t = 1 - x$ and $m_g/m_t = x$ yields the **mixture property equations**:

$$v = v_f + x v_{fg} \qquad u = u_f + x u_{fg} \qquad h = h_f + x h_{fg} \qquad s = s_f + x s_{fg}$$

where $y_{fg} = y_g - y_f$. Solving for quality gives the **lever rule**:

$$x = \frac{y - y_f}{y_{fg}} = \frac{y - y_f}{y_g - y_f} \qquad (y \in \{v, u, h, s\})$$

On a $P$–$v$ or $T$–$v$ diagram, $x = \overline{AB}/\overline{AC}$ is the horizontal distance from the saturated liquid line ($A$) to the state ($B$) divided by the total width of the dome ($AC$) at that $T$ or $P$. Every mixture property satisfies $y_f \le y \le y_g$. *(Çengel & Boles, pp. 127–128)*

| State | Quality $x$ | Moisture $y$ | Property position |
|---|---|---|---|
| Saturated liquid | $0$ ($0\%$) | $1$ ($100\%$) | $y = y_f$ |
| Wet mixture | $0 < x < 1$ | $0 < y < 1$ | $y_f < y < y_g$ |
| Saturated vapor | $1$ ($100\%$) | $0$ ($0\%$) | $y = y_g$ |

*(Agulan L1.0, slide 25; Çengel & Boles, p. 128)*

![[1.3-06-quality-lever-rule.png|480]]
*Geometric meaning of quality $x = \overline{AB}/\overline{AC} = (y - y_f)/y_{fg}$ on a saturation dome together with the three property-comparison regimes at fixed $T$ or $P$ (Çengel & Boles, Figs. 3–33 and 3–34, p. 128).*

> [!example] Worked Example 6. Pressure and volume of a saturated mixture *(Çengel & Boles, Example 3–4, pp. 128–129)*
> A rigid tank contains $10\text{ kg}$ of water at $90^\circ\text{C}$. If $8\text{ kg}$ is in the liquid form and the rest is in the vapor form, determine (a) the pressure in the tank and (b) the volume of the tank.
>
> **Basis.** Saturated mixture at $T = 90^\circ\text{C}$, $m_f = 8\text{ kg}$, $m_g = 2\text{ kg}$, $m_t = 10\text{ kg}$. Properties from Table A–4.
>
> **Step 1. Tank pressure (Table A–4 at $90^\circ\text{C}$)**
>
> $P = P_{\text{sat}@90^\circ\text{C}} = 70.183\text{ kPa}$
>
> **Step 2. Tank volume (Method 1: sum of phase volumes)**
>
> From Table A–4 at $90^\circ\text{C}$: $v_f = 0.001036\text{ m}^3\text{/kg}$, $v_g = 2.3593\text{ m}^3\text{/kg}$.
>
> $V = m_f v_f + m_g v_g = (8\text{ kg})(0.001036\text{ m}^3\text{/kg}) + (2\text{ kg})(2.3593\text{ m}^3\text{/kg}) = 0.00829 + 4.7186 = 4.7269\text{ m}^3 \approx 4.73\text{ m}^3$
>
> **Step 3. Alternative check (Method 2: quality $x$)**
>
> $x = \dfrac{m_g}{m_t} = \dfrac{2\text{ kg}}{10\text{ kg}} = 0.20$
>
> $v = v_f + x(v_g - v_f) = 0.001036 + 0.20(2.3593 - 0.001036) = 0.4727\text{ m}^3\text{/kg}$
>
> $V = m_t v = (10\text{ kg})(0.4727\text{ m}^3\text{/kg}) = 4.73\text{ m}^3$
>
> > [!success] Answer
> > (a) $P = 70.183\text{ kPa}$; (b) $V = 4.73\text{ m}^3$. *(Notice the $2\text{ kg}$ of vapor occupies $99.8\%$ of the tank volume.)*

> [!example] Worked Example 7. Properties of a saturated R-134a mixture *(Çengel & Boles, Example 3–5, pp. 129–130)*
> An $80\text{-L}$ vessel contains $4\text{ kg}$ of refrigerant-134a at a pressure of $160\text{ kPa}$. Determine (a) the temperature, (b) the quality, (c) the enthalpy, and (d) the volume occupied by the vapor phase.
>
> **Basis.** $V = 80\text{ L} = 0.080\text{ m}^3$, $m_t = 4\text{ kg}$, $P = 160\text{ kPa}$. Properties from Çengel Table A–12.
>
> **Step 1. Specific volume and phase check**
>
> $v = \dfrac{V}{m_t} = \dfrac{0.080\text{ m}^3}{4\text{ kg}} = 0.0200\text{ m}^3\text{/kg}$
>
> From Table A–12 at $160\text{ kPa}$: $v_f = 0.0007435\text{ m}^3\text{/kg}$, $v_g = 0.12355\text{ m}^3\text{/kg}$, $h_f = 31.18\text{ kJ/kg}$, $h_{fg} = 209.96\text{ kJ/kg}$, $T_{\text{sat}} = -15.60^\circ\text{C}$. Since $v_f < v < v_g$, the state is a wet mixture:
>
> $T = T_{\text{sat}@160\text{ kPa}} = -15.60^\circ\text{C}$
>
> **Step 2. Quality**
>
> $x = \dfrac{v - v_f}{v_g - v_f} = \dfrac{0.0200 - 0.0007435}{0.12355 - 0.0007435} = 0.1568 \approx 0.157$
>
> **Step 3. Enthalpy**
>
> $h = h_f + x h_{fg} = 31.18 + (0.1568)(209.96) = 64.10\text{ kJ/kg}$ *(using rounded $x = 0.157$ gives $64.14\text{ kJ/kg}$)*
>
> **Step 4. Vapor mass and vapor volume**
>
> $m_g = x m_t = (0.157)(4\text{ kg}) = 0.628\text{ kg}$
>
> $V_g = m_g v_g = (0.628\text{ kg})(0.12355\text{ m}^3\text{/kg}) = 0.0776\text{ m}^3 = 77.6\text{ L}$
>
> > [!success] Answer
> > (a) $T = -15.60^\circ\text{C}$; (b) $x = 0.157$; (c) $h = 64.1\text{ kJ/kg}$; (d) $V_g = 0.0776\text{ m}^3$ ($77.6\text{ L}$; liquid occupies the remaining $2.4\text{ L}$).

### 5.4 Superheated vapor and linear interpolation (Table A–6)

In the superheated vapor region (right of the saturated vapor line and above $T_{\text{cr}}$), $T$ and $P$ are independent. Compared to saturated vapor at the same $P$ or $T$, a superheated vapor has lower $P$ ($P < P_{\text{sat}@T}$), higher $T$ ($T > T_{\text{sat}@P}$), and larger $v > v_g$, $u > u_g$, $h > h_g$, and $s > s_g$. Table A–6 groups blocks by constant pressure and starts each block with the `Sat.` row at $T_{\text{sat}}(P)$ in parentheses. *(Çengel & Boles, p. 130)*

When a target state falls between listed table rows, **linear interpolation** uses the fraction $f$ across the known bracketing variable $\phi$ to compute the unknown variable $\psi$:

$$f = \frac{\phi - \phi_1}{\phi_2 - \phi_1} \qquad\qquad \psi = \psi_1 + f(\psi_2 - \psi_1)$$

If both $P$ and $T$ fall between listed grid entries, perform **double interpolation** by interpolating in $T$ at $P_1$ and $P_2$ first and then interpolating between those two results in $P$. *(Capote & Mandawe, p. 20; Çengel & Boles, p. 131)*

> [!info] Linear interpolation factor ($f$)
> **Linear interpolation** estimates a property between two consecutive table entries assuming linear variation across the interval.
>
> Formula: $f = \dfrac{\phi - \phi_1}{\phi_2 - \phi_1}$, $\quad \psi = \psi_1 + f(\psi_2 - \psi_1)$
>
> *(Çengel & Boles, p. 131; Capote & Mandawe, p. 20)*

> [!example] Worked Example 8. Internal energy of superheated vapor *(Çengel & Boles, Example 3–6, p. 130)*
> Determine the internal energy of water at $20\text{ psia}$ and $400\,^\circ\text{F}$.
>
> **Basis.** $P = 20\text{ psia}$, $T = 400\,^\circ\text{F}$. Properties from English Table A–6E.
>
> **Step 1. Phase check**
>
> At $P = 20\text{ psia}$, $T_{\text{sat}} = 227.92\,^\circ\text{F}$ (Table A–6E). Since $T = 400\,^\circ\text{F} > 227.92\,^\circ\text{F}$, water is superheated vapor.
>
> **Step 2. Direct table lookup (Table A–6E, $P = 20\text{ psia}$, $T = 400\,^\circ\text{F}$)**
>
> $u = 1145.1\text{ Btu/lbm}$
>
> > [!success] Answer
> > $u = 1145.1\text{ Btu/lbm}$.

> [!example] Worked Example 9. Temperature of superheated vapor by interpolation *(Çengel & Boles, Example 3–7, p. 131)*
> Determine the temperature of water at $P = 0.5\text{ MPa}$ and $h = 2890\text{ kJ/kg}$.
>
> **Basis.** $P = 0.5\text{ MPa}$, $h = 2890\text{ kJ/kg}$. Properties from Table A–6.
>
> **Step 1. Phase check**
>
> At $0.5\text{ MPa}$, $h_g = 2748.1\text{ kJ/kg}$ (Table A–6 `Sat.` row, $T_{\text{sat}} = 151.83^\circ\text{C}$). Since $h = 2890 > h_g$, the steam is superheated vapor.
>
> **Step 2. Bracket $h = 2890\text{ kJ/kg}$ in Table A–6 under $P = 0.50\text{ MPa}$**
>
> | $T$ ($^\circ\text{C}$) | $h$ (kJ/kg) |
> |---|---|
> | 200 | 2855.8 |
> | **216.3** | **2890.0** |
> | 250 | 2961.0 |
>
> **Step 3. Interpolation factor and temperature**
>
> $f = \dfrac{2890.0 - 2855.8}{2961.0 - 2855.8} = \dfrac{34.2}{105.2} = 0.3251$
>
> $T = 200 + (0.3251)(250 - 200) = 216.25^\circ\text{C} \approx 216.3^\circ\text{C}$
>
> > [!success] Answer
> > $T = 216.3^\circ\text{C}$.

### 5.5 Compressed liquid approximations and reference states (Table A–7)

Compressed liquid properties vary very little with pressure: multiplying pressure by $100$ changes $v$ and $u$ by less than $1\%$. Consequently, Table A–7 only starts at $5\text{ MPa}$. Below $5\text{ MPa}$ (or whenever compressed liquid tables are unavailable), treat a compressed liquid as **saturated liquid at the given temperature**, not at the given pressure. *(Çengel & Boles, pp. 131–132)*

> [!info] Compressed liquid approximation
> Because compressed liquid properties depend strongly on temperature and weakly on pressure, $v$, $u$, and $h$ are approximated by saturated liquid values at the **given temperature** $T$:
>
> Formula: $v \approx v_{f@T}$, $\quad u \approx u_{f@T}$, $\quad h \approx h_{f@T}$
>
> For enthalpy $h$ at low-to-moderate pressures and temperatures, the pressure-work correction improves accuracy:
>
> $$h \approx h_{f@T} + v_{f@T}(P - P_{\text{sat}@T})$$
>
> At very high pressures and temperatures, this linear pressure correction can overcorrect and introduce more error than using $h_f$ alone (Kostic, 2006).
>
> *(Çengel & Boles, pp. 131–132, Eqs. 3–8 and 3–9)*

> [!info] Reference state
> Internal energy $u$, enthalpy $h$, and entropy $s$ cannot be measured directly; tables assign zero to convenient properties at a chosen **reference state**.
>
> - **Water (Çengel / IAPWS-95/97):** saturated liquid at the triple point ($0.01^\circ\text{C}$), where $u_f = 0$ and $s_f = 0$ (making $h_f = u_f + P_{\text{sat}} v_f = 0.001\text{ kJ/kg}$).
> - **Refrigerant-134a:** saturated liquid at $-40^\circ\text{C}$, where $h_f = 0$ and $s_f = 0$.
>
> Because thermodynamic calculations use **differences** ($\Delta u, \Delta h, \Delta s$), any reference state cancels out provided you stay within one consistent table set.
>
> *(Çengel & Boles, p. 132)*

> [!tip] Quick fact
> - Always approximate a compressed liquid at **$T_{\text{given}}$** ($y \approx y_{f@T}$), **never** at $P_{\text{given}}$ ($y_{f@P}$). Using $h_{f@P}$ in a high-pressure boiler feedwater line produces massive error. *(Çengel & Boles, pp. 131, 134)*
> - Some properties in tables (such as $u_f$ of R-134a below $-40^\circ\text{C}$, or $u_f$ of ice below $0.01^\circ\text{C}$) take **negative values** solely because of the chosen zero reference. *(Çengel & Boles, p. 132)*

> [!example] Worked Example 10. Approximating compressed liquid as saturated liquid *(Çengel & Boles, Example 3–8, p. 132)*
> Determine the internal energy of compressed liquid water at $80^\circ\text{C}$ and $5\text{ MPa}$ using (a) the compressed liquid table (Table A–7) and (b) the saturated liquid approximation (Table A–4). Find the percentage error of the approximation.
>
> **Basis.** $T = 80^\circ\text{C}$, $P = 5\text{ MPa}$. At $80^\circ\text{C}$, $P_{\text{sat}} = 47.416\text{ kPa} < 5\text{ MPa}$, which confirms compressed liquid.
>
> **Step 1. Exact table value at $5\text{ MPa}$ and $80^\circ\text{C}$ (Table A–7)**
>
> $u_{\text{exact}} = 333.82\text{ kJ/kg}$
>
> **Step 2. Saturated liquid approximation at $80^\circ\text{C}$ (Table A–4)**
>
> $u_{\text{approx}} \approx u_{f@80^\circ\text{C}} = 334.97\text{ kJ/kg}$
>
> **Step 3. Percentage error**
>
> $\%\text{ error} = \dfrac{334.97 - 333.82}{333.82} \times 100\% = 0.3445\% \approx 0.34\%$
>
> > [!success] Answer
> > (a) $u = 333.82\text{ kJ/kg}$; (b) $u \approx 334.97\text{ kJ/kg}$; error $= 0.34\%$ (well under $1\%$).

> [!example] Worked Example 11. Using steam tables to determine missing properties *(Çengel & Boles, Example 3–9, pp. 133–134)*
> Complete the missing entries and phase descriptions in the water table below.
>
> | Case | $T$ ($^\circ\text{C}$) | $P$ (kPa) | $u$ (kJ/kg) | $x$ | Phase description |
> |---|---|---|---|---|---|
> | (a) | | 200 | | 0.6 | |
> | (b) | 125 | | 1600 | | |
> | (c) | | 1000 | 2950 | | |
> | (d) | 75 | 500 | | | |
> | (e) | | 850 | | 0.0 | |
>
> **Basis.** Pure $\mathrm{H_2O}$ properties from Çengel 8e Tables A–4, A–5, and A–6.
>
> **Case (a): $P = 200\text{ kPa},\ x = 0.6$**
>
> Since $0 < x < 1$, the state is a **saturated liquid–vapor mixture**. From Table A–5 at $200\text{ kPa}$: $T_{\text{sat}} = 120.21^\circ\text{C}$, $u_f = 504.50\text{ kJ/kg}$, $u_{fg} = 2024.6\text{ kJ/kg}$.
>
> $T = 120.21^\circ\text{C}$
>
> $u = u_f + x u_{fg} = 504.50 + (0.6)(2024.6) = 1719.26\text{ kJ/kg}$
>
> **Case (b): $T = 125^\circ\text{C},\ u = 1600\text{ kJ/kg}$**
>
> From Table A–4 at $125^\circ\text{C}$: $P_{\text{sat}} = 232.23\text{ kPa}$, $u_f = 524.83\text{ kJ/kg}$, $u_{fg} = 2009.5\text{ kJ/kg}$, $u_g = 2534.3\text{ kJ/kg}$. Since $u_f < u < u_g$, the state is a **saturated liquid–vapor mixture**.
>
> $P = P_{\text{sat}@125^\circ\text{C}} = 232.23\text{ kPa}$
>
> $x = \dfrac{u - u_f}{u_{fg}} = \dfrac{1600 - 524.83}{2009.5} = 0.5350 \approx 0.535$
>
> **Case (c): $P = 1000\text{ kPa}\ (1.0\text{ MPa}),\ u = 2950\text{ kJ/kg}$**
>
> From Table A–5 at $1000\text{ kPa}$: $u_f = 761.39\text{ kJ/kg}$, $u_g = 2582.8\text{ kJ/kg}$. Since $u = 2950 > u_g$, the state is **superheated vapor** (quality $x$ is undefined). Bracketing rows in Table A–6 under $P = 1.00\text{ MPa}$:
>
> | $T$ ($^\circ\text{C}$) | $u$ (kJ/kg) |
> |---|---|
> | 350 | 2875.7 |
> | **395.2** | **2950.0** |
> | 400 | 2957.9 |
>
> $f = \dfrac{2950.0 - 2875.7}{2957.9 - 2875.7} = \dfrac{74.3}{82.2} = 0.9039$
>
> $T = 350 + (0.9039)(400 - 350) = 395.19^\circ\text{C} \approx 395.2^\circ\text{C}$
>
> **Case (d): $T = 75^\circ\text{C},\ P = 500\text{ kPa}$**
>
> From Table A–5 at $500\text{ kPa}$: $T_{\text{sat}} = 151.83^\circ\text{C}$. Since $T = 75^\circ\text{C} < T_{\text{sat}}$, the state is **compressed liquid** (quality $x$ is undefined). Because $500\text{ kPa} < 5\text{ MPa}$ (lowest pressure in Table A–7), approximate as saturated liquid at $T = 75^\circ\text{C}$ (Table A–4):
>
> $u \approx u_{f@75^\circ\text{C}} = 313.99\text{ kJ/kg}$
>
> **Case (e): $P = 850\text{ kPa},\ x = 0.0$**
>
> A quality of $x = 0.0$ defines **saturated liquid**. From Table A–5 at $850\text{ kPa}$:
>
> $T = T_{\text{sat}@850\text{ kPa}} = 172.94^\circ\text{C}$, $\quad u = u_{f@850\text{ kPa}} = 731.00\text{ kJ/kg}$
>
> > [!success] Answer
> > | Case | $T$ ($^\circ\text{C}$) | $P$ (kPa) | $u$ (kJ/kg) | $x$ | Phase description |
> > |---|---|---|---|---|---|
> > | (a) | 120.21 | 200 | 1719.26 | 0.6 | Saturated liquid–vapor mixture |
> > | (b) | 125 | 232.23 | 1600 | 0.535 | Saturated liquid–vapor mixture |
> > | (c) | 395.2 | 1000 | 2950 | — | Superheated vapor |
> > | (d) | 75 | 500 | 313.99 | — | Compressed liquid |
> > | (e) | 172.94 | 850 | 731.00 | 0.0 | Saturated liquid |

---

## 6. Self-checks

> [!question]- 1. Why is a mixture of liquid water and water vapor a pure substance, whereas a mixture of liquid air and gaseous air is not?
> > [!success]- Answer
> > A pure substance requires homogeneous chemical composition across all phases present. Liquid water and steam are both $100\%\ \mathrm{H_2O}$. In liquid–gas air, oxygen and nitrogen condense at different saturation temperatures at a given pressure, so the liquid phase has a higher $\mathrm{O_2}$ mass fraction than the gas phase above it.

> [!question]- 2. A rigid tank holds $2\text{ kg}$ of water at $120^\circ\text{C}$ and $198.67\text{ kPa}$ (the saturation pressure at $120^\circ\text{C}$). Can you determine its enthalpy from $T$ and $P$ alone?
> > [!success]- Answer
> > No. At $120^\circ\text{C}$ and $P_{\text{sat}} = 198.67\text{ kPa}$, the state lies inside or on the boundaries of the wet region where $P$ and $T$ are dependent. Any enthalpy between $h_f = 503.81\text{ kJ/kg}$ and $h_g = 2706.0\text{ kJ/kg}$ satisfies that $(T, P)$ pair; you must also know $x$, $v$, $u$, or $s$.

> [!question]- 3. Why does a $2\text{ kg}$ steam and $8\text{ kg}$ water mixture at $90^\circ\text{C}$ ($x = 0.20$) have $99.8\%$ of its tank volume occupied by the vapor?
> > [!success]- Answer
> > At $90^\circ\text{C}$, $v_g = 2.3593\text{ m}^3\text{/kg}$ while $v_f = 0.001036\text{ m}^3\text{/kg}$, a volume ratio of about $2277:1$. Even though vapor is only $20\%$ of the mass, it takes up $4.7186 / 4.7269 = 99.82\%$ of the volume.

> [!question]- 4. What happens to the latent heat of vaporization $h_{fg}$ as pressure increases up to $22.064\text{ MPa}$, and what happens when water is heated at $25\text{ MPa}$?
> > [!success]- Answer
> > As pressure increases toward $P_{\text{cr}} = 22.064\text{ MPa}$, $h_{fg}$ drops steadily and reaches $0$ at the critical point. At $25\text{ MPa} > P_{\text{cr}}$, no boiling plateau or phase boundary forms; density decreases smoothly from liquid-like to gas-like without discrete vaporization.

> [!question]- 5. A student needs $h$ of liquid water at $60^\circ\text{C}$ and $2\text{ MPa}$ and reads $h_{f@2\text{ MPa}} = 908.47\text{ kJ/kg}$ instead of $h_{f@60^\circ\text{C}} = 251.18\text{ kJ/kg}$. What went wrong?
> > [!success]- Answer
> > Compressed liquid properties depend strongly on temperature and weakly on pressure. Reading $h_f$ at $2\text{ MPa}$ evaluates liquid water at $212.38^\circ\text{C}$ instead of $60^\circ\text{C}$ and yields nearly four times the true enthalpy. The right approximation is $h \approx h_{f@60^\circ\text{C}} + v_{f@60^\circ\text{C}}(2000 - 19.947) = 253.19\text{ kJ/kg}$.

> [!question]- 6. Solid $\mathrm{CO_2}$ (dry ice) melts at $-56.6^\circ\text{C}$ inside a high-pressure cylinder but turns directly to gas at $-78.5^\circ\text{C}$ on a laboratory bench. Why?
> > [!success]- Answer
> > $\mathrm{CO_2}$ has a triple-point pressure of $517\text{ kPa}$ ($5.1\text{ atm}$). At atmospheric pressure ($101.325\text{ kPa} < P_{\text{tp}}$), liquid $\mathrm{CO_2}$ cannot exist in equilibrium, so solid $\mathrm{CO_2}$ sublimes directly into vapor.

> [!question]- 7. A problem gives $u = 2850\text{ kJ/kg}$ for steam at $0.5\text{ MPa}$ ($u_f = 639.54$, $u_g = 2560.7\text{ kJ/kg}$). A candidate writes $x = (2850 - 639.54)/(2560.7 - 639.54) = 1.15$. Why is this invalid?
> > [!success]- Answer
> > Since $u = 2850 > u_g = 2560.7\text{ kJ/kg}$, the steam is **superheated vapor**, not a wet mixture. Quality $x$ is defined only for $0 \le x \le 1$ inside the dome; computing $x > 1$ is a signal to switch immediately to the superheated table (Table A–6).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Phase Identification & Degrees of Superheat / Subcooling
- **Spot it:** Given $(P, T)$ and asked for the phase, ${}^\circ\text{SH}$, or ${}^\circ\text{SB}$ / ${}^\circ\text{SC}$ (high-frequency MCQ and first step of every steam problem).
- **3-Minute Steps:**
  1. Convert pressure to $\text{kPa}$ or $\text{MPa}$ absolute (add $P_{\text{atm}}$ if gauge; watch psia vs. psig in English problems).
  2. Look up $T_{\text{sat}}$ at $P_{\text{given}}$ (or $P_{\text{sat}}$ at $T_{\text{given}}$).
  3. Compare: $T < T_{\text{sat}}$ $\to$ subcooled/compressed liquid (${}^\circ\text{SB} = T_{\text{sat}} - T$); $T = T_{\text{sat}}$ $\to$ saturated; $T > T_{\text{sat}}$ $\to$ superheated vapor (${}^\circ\text{SH} = T - T_{\text{sat}}$).
- **Traps & conventions:** Board items often supply an old Keenan–Keyes value ($T_{\text{sat}@1\text{ atm}} = 100^\circ\text{C}$, $h_{fg} = 2257.0\text{ kJ/kg}$ vs. Çengel $99.97^\circ\text{C}$, $2256.5\text{ kJ/kg}$). Stick to the numbers given in the stem if provided; otherwise stay on one edition throughout.
- **Sanity check:** Higher $P$ always means higher $T_{\text{sat}}$; ${}^\circ\text{SH}$ and ${}^\circ\text{SB}$ are always positive magnitudes.

### Pattern 2: Wet Mixture Properties, Quality ($x$), and Moisture ($y$)
- **Spot it:** Given $(P \text{ or } T)$ plus quality $x$, moisture $y$, phase masses $(m_f, m_g)$, or tank $(V, m)$ with $y_f \le y \le y_g$.
- **3-Minute Steps:**
  1. If $(V, m)$ is given, compute $v = V/m$ first; compare against $v_f$ and $v_g$ at the given $P$ or $T$.
  2. If given moisture $y$ (e.g., $8\%$ moisture), convert immediately to quality $x = 1 - y = 0.92$.
  3. Compute unknown property via $y = y_f + x\,y_{fg}$, or solve quality via $x = (y - y_f)/y_{fg}$.
  4. For phase volumes: $V_g = x m v_g$ and $V_f = (1 - x) m v_f$.
- **Traps & conventions:** Confusing **moisture** ($y = m_f/m_t$) with **quality** ($x = m_g/m_t$), or forgetting to divide percent quality by $100$ before multiplying by $h_{fg}$. Also check units of $v$: $\text{L}$ to $\text{m}^3$ divides by $1000$.
- **Sanity check:** Every valid wet-mixture property must sit strictly between $y_f$ and $y_g$, and $0 \le x \le 1$.

### Pattern 3: Superheated Vapor Lookup & Linear Interpolation
- **Spot it:** $T > T_{\text{sat}@P}$ or a given property ($v, u, h, s$) exceeds the saturated vapor value ($y > y_g$), with $P$ or $T$ off-grid.
- **3-Minute Steps:**
  1. Verify $y > y_g$ at the given $P$ (or $T > T_{\text{sat}}$) before opening Table A–6.
  2. Write the two bracketing rows $(\phi_1, \psi_1)$ and $(\phi_2, \psi_2)$.
  3. Compute $f = (\phi - \phi_1)/(\phi_2 - \phi_1)$ and store it in calculator memory.
  4. Evaluate $\psi = \psi_1 + f(\psi_2 - \psi_1)$.
- **Traps & conventions:** Using $y = y_f + x y_{fg}$ when $y > y_g$ gives an unphysical $x > 1$. For **double interpolation** (both $P$ and $T$ off-table), interpolate $T$ at $P_1$ and $P_2$ first, then interpolate between those two values in $P$.
- **Sanity check:** $f$ must lie between $0$ and $1$, and $\psi$ must fall between $\psi_1$ and $\psi_2$.

### Pattern 4: Compressed Liquid Approximation & Enthalpy Correction
- **Spot it:** Liquid with $T < T_{\text{sat}@P}$ at pressures below $5\text{ MPa}$ (below Table A–7) or when Table A–7 is unavailable.
- **3-Minute Steps:**
  1. Confirm $T < T_{\text{sat}@P}$ (or $P > P_{\text{sat}@T}$).
  2. Look up saturated liquid properties at **$T_{\text{given}}$** in Table A–4: $v \approx v_{f@T}$, $u \approx u_{f@T}$.
  3. Use $h \approx h_{f@T}$ for quick problems, or $h \approx h_{f@T} + v_{f@T}(P - P_{\text{sat}@T})$ when pressure is several MPa ($v$ in $\text{m}^3\text{/kg}$, $P$ in $\text{kPa}$ gives $\text{kJ/kg}$).
- **Traps & conventions:** Evaluating $h_f$ at **$P_{\text{given}}$** instead of $T_{\text{given}}$, or mixing $\text{MPa}$ with $\text{m}^3\text{/kg}$ without multiplying by $1000\text{ kPa/MPa}$.
- **Sanity check:** At moderate pressures, $v_f(P - P_{\text{sat}})$ adds roughly $1\text{ kJ/kg}$ per $\text{MPa}$ above $P_{\text{sat}}$ for cold liquid water ($v_f \approx 0.001\text{ m}^3\text{/kg}$).

### Pattern 5: Critical Point, Triple Point, and Reference-Value Recall
- **Spot it:** Conceptual MCQs on critical/triple point coordinates, $h_{fg}$ behavior, sublimation, or water's freezing behavior.
- **3-Minute Steps:**
  1. Recall water critical point: $373.95^\circ\text{C}$ ($647.1\text{ K}$), $22.064\text{ MPa}$, $0.003106\text{ m}^3\text{/kg}$; $h_{fg} = v_{fg} = s_{fg} = 0$.
  2. Recall water triple point: $0.01^\circ\text{C}$ ($273.16\text{ K}$), $0.6117\text{ kPa}$ ($0.61\text{ kPa}$).
  3. Check pressure relative to $P_{\text{tp}}$ for sublimation questions ($P < P_{\text{tp}} \implies$ solid to vapor directly).
- **Traps & conventions:** Confusing triple point (all **three** phases in equilibrium) with saturation curve (liquid + vapor in equilibrium), or confusing the critical point with any state on the dome. Older reviewers round $P_{\text{cr}}$ to $22.09\text{ MPa}$ ($374.14^\circ\text{C}$, Keenan–Keyes) vs. $22.064\text{ MPa}$ ($373.95^\circ\text{C}$, IAPWS-95/97).

---

## Appendix A. Formula sheet

| Quantity / Relation | Formula | Symbols and Units |
|---|---|---|
| Specific enthalpy | $h = u + Pv$ | $h, u$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$); $P$ in $\text{kPa}$; $v$ in $\text{m}^3\text{/kg}$ |
| Total enthalpy | $H = U + PV$ | $H, U$ in $\text{kJ}$ ($\text{Btu}$); $1\text{ kPa}\cdot\text{m}^3 = 1\text{ kJ}$ |
| Degrees of superheat | ${}^\circ\text{SH} = T_{\text{actual}} - T_{\text{sat}@P}$ | $^\circ\text{C}$ or $\text{K}$ ($^\circ\text{F}$ or $\text{R}$) |
| Degrees of subcooling | ${}^\circ\text{SC} = {}^\circ\text{SB} = T_{\text{sat}@P} - T_{\text{actual}}$ | $^\circ\text{C}$ or $\text{K}$ ($^\circ\text{F}$ or $\text{R}$) |
| Quality (dryness fraction) | $x = \dfrac{m_g}{m_t} = \dfrac{m_g}{m_f + m_g}$ | dimensionless ($0 \le x \le 1$) or $\%$ |
| Moisture content | $y = \dfrac{m_f}{m_t} = 1 - x$ | dimensionless ($0 \le y \le 1$) or $\%$ |
| Vaporization difference | $y_{fg} = y_g - y_f$ | $y \in \{v, u, h, s\}$ |
| Wet mixture properties | $y = y_f + x\,y_{fg} = (1-x)y_f + x\,y_g$ | $v$ ($\text{m}^3\text{/kg}$), $u, h$ ($\text{kJ/kg}$), $s$ ($\text{kJ/(kg}\cdot\text{K)}$) |
| Quality from mixture property | $x = \dfrac{y - y_f}{y_{fg}}$ | valid only when $y_f \le y \le y_g$ |
| Phase volumes in mixture | $V_f = m_f v_f$, $\quad V_g = m_g v_g$, $\quad V = V_f + V_g$ | $V$ in $\text{m}^3$; $m$ in $\text{kg}$ |
| Linear interpolation | $f = \dfrac{\phi - \phi_1}{\phi_2 - \phi_1}$, $\quad \psi = \psi_1 + f(\psi_2 - \psi_1)$ | $\phi$ known property; $\psi$ unknown property |
| Compressed liquid ($v, u, h$) | $v \approx v_{f@T}$, $\quad u \approx u_{f@T}$, $\quad h \approx h_{f@T}$ | evaluate at $T_{\text{given}}$, not $P_{\text{given}}$ |
| Compressed liquid $h$ correction | $h \approx h_{f@T} + v_{f@T}(P - P_{\text{sat}@T})$ | $v_f$ ($\text{m}^3\text{/kg}$), $P$ ($\text{kPa}$) $\to$ $\text{kJ/kg}$ |
| Constant-$P$ heating / cooling | $q = \Delta h = h_2 - h_1$ | $\text{kJ/kg}$ (negligible $\Delta KE, \Delta PE$) |

**Benchmark water constants (Çengel 8e / IAPWS-95/97):**
- Triple point: $T_{\text{tp}} = 0.01^\circ\text{C} = 273.16\text{ K}$, $P_{\text{tp}} = 0.6117\text{ kPa}$.
- Normal boiling point ($101.325\text{ kPa}$): $T_{\text{sat}} = 99.97^\circ\text{C}$, $h_f = 419.06\text{ kJ/kg}$, $h_{fg} = 2256.5\text{ kJ/kg}$, $h_g = 2675.6\text{ kJ/kg}$.
- Critical point: $T_{\text{cr}} = 373.95^\circ\text{C} = 647.10\text{ K}$, $P_{\text{cr}} = 22.064\text{ MPa}$, $v_{\text{cr}} = 0.003106\text{ m}^3\text{/kg}$.

---

## Appendix B. Board traps

1. **Gauge vs. absolute pressure before entering steam tables.** Steam tables always use **absolute pressure**. Adding $101.325\text{ kPa}$ ($14.7\text{ psia}$) to gauge pressure, or subtracting vacuum from $101.325\text{ kPa}$, comes before every table lookup.
2. **Reading compressed liquid at $P_{\text{given}}$ instead of $T_{\text{given}}$.** Compressed liquid properties depend on temperature, so $h \approx h_{f@T}$, never $h_{f@P}$.
3. **Applying $y = y_f + x y_{fg}$ outside the dome.** Always check $y_f \le y \le y_g$ first; if $y > y_g$, the steam is superheated and quality has no physical meaning.
4. **Confusing quality $x$ with moisture $y$.** If a board problem states "$12\%$ wet steam" or "$12\%$ moisture," $y = 0.12$ and $x = 0.88$, not $x = 0.12$.
5. **Assuming $P$ and $T$ fix a saturated state.** Inside the dome, $P$ and $T$ are dependent; you need a third cue ("saturated liquid," "saturated vapor," $x$, $v$, $u$, $h$, or $s$) to fix the state.
6. **Using $Q = m c \Delta T$ across high-pressure superheated steam.** Near saturation and at high pressures, $c_p$ varies strongly with $T$ and $P$; use $\Delta h$ from the steam tables instead of constant $c_p$.
7. **Mixing Keenan–Keyes and Çengel/IAPWS table editions in one problem.** Old Philippine reviewers list $T_{\text{sat}@1\text{ atm}} = 100^\circ\text{C}$ and $h_{fg}@100^\circ\text{C} = 2257.0\text{ kJ/kg}$ ($P_{\text{cr}} = 22.09\text{ MPa}$), while Çengel 8e lists $99.97^\circ\text{C}$, $2256.4\text{ kJ/kg}$, and $22.064\text{ MPa}$. Mixing editions across states shifts saturation checks by $0.03$ to $0.06^\circ\text{C}$.
8. **Equating "three phases present" with the triple point.** Ice cubes in boiling water contain solid, liquid, and vapor together without being at equilibrium; the triple point requires equilibrium coexistence ($0.01^\circ\text{C},\ 0.6117\text{ kPa}$).
9. **Assuming all substances contract on freezing.** Water expands on freezing ($\rho_{\text{ice}} < \rho_{\text{water}}$), so its fusion line slopes backward on the $P$–$T$ diagram.
10. **Calling moist air or white kettle plumes "steam."** Steam is pure $\mathrm{H_2O}$ vapor and is invisible; visible mist is condensed liquid droplets suspended in air.
11. **Forgetting unit conversion in $Pv$ or $v_f(P - P_{\text{sat}})$.** Multiplying $\text{m}^3\text{/kg}$ by $\text{MPa}$ yields $\text{MJ/kg}$, which is $1000\times$ larger than $\text{kJ/kg}$; convert pressure to $\text{kPa}$ first.
12. **Assuming $v_f(P - P_{\text{sat}})$ correction works up to critical pressures.** Equation $h \approx h_f + v_f(P - P_{\text{sat}})$ improves accuracy at low-to-moderate $T$ and $P$, but can overcorrect at very high $T$ and $P$; use Table A–7 above $5\text{ MPa}$ whenever available.

---

## Appendix C. Source index

### Çengel & Boles (8th ed., 2015), Chapter 3, §§3–1 to 3–5

| Book pages (PDF pages) | Topic | Where covered in this pack |
|---|---|---|
| p. 111 (p. 138) | Chapter opener and objectives | Overview |
| p. 112 (p. 139) | §3–1 Pure substance; §3–2 Phases and lattice forces | Section 1 |
| pp. 113–115 (pp. 140–142) | Molecular arrangement; §3–3 Five phase-change states; $T_{\text{sat}}$, $P_{\text{sat}}$ | Sections 1, 2.1, 2.2 |
| pp. 116–118 (pp. 143–145) | Latent heat, Tables 3–1 & 3–2, altitude, cryogenics, vacuum cooling | Section 2.2 |
| pp. 118–120 (pp. 145–147) | §3–4 $T$–$v$ and $P$–$v$ diagrams, critical point, supercritical fluid | Sections 3, 4.1 |
| pp. 121–124 (pp. 148–151) | Solid phase, triple line/point, Table 3–3, sublimation, $P$–$T$, $P$–$v$–$T$ | Sections 3, 4.1 |
| pp. 124–126 (pp. 151–153) | §3–5 Enthalpy, $Pv$ units, Tables A–4 & A–5, Examples 3–1 to 3–3 | Sections 5.1, 5.2 (WE 3–5) |
| pp. 127–130 (pp. 154–157) | Quality $x$, mixture equations, Examples 3–4 & 3–5, Superheated vapor, Example 3–6 | Sections 5.3, 5.4 (WE 6–8) |
| pp. 131–134 (pp. 158–161) | Example 3–7, Compressed liquid, Example 3–8, Reference states, Example 3–9 | Sections 5.4, 5.5 (WE 9–11) |

### Capote & Mandawe, Chapter 1A

| Pages | Topic | Where covered in this pack |
|---|---|---|
| p. 17 | Pure substance, working substance, $P$–$v$ and $T$–$s$ diagrams (Figs. 12–13) | Sections 1, 4.2 |
| pp. 18–19 | Saturation definitions, ${}^\circ\text{SH}$, ${}^\circ\text{SC}$, wet vapor, quality | Sections 2.1, 2.2, 5.3 |
| p. 20 | Moisture $y$, critical point, mixture equations, phase guide, interpolation | Sections 2.3, 3, 5.3, 5.4 |

### Agulan, ME 414 Lesson 1.0 & Problem Solving Handout

| Slides / Pages | Topic | Where covered in this pack |
|---|---|---|
| Slides 21–24; handout pp. 2–3 | Cycle, vapor power cycle, steam, 9 saturation examples, ${}^\circ\text{SH}$, ${}^\circ\text{SB}$ | Sections 1, 2.2 (WE 1) |
| Slide 25; handout p. 3 | Quality and moisture in percent, latent heat of vaporization | Sections 2.2, 5.3 |
| Slide 26; handout p. 4 | Critical point, triple point, sensible and latent heat on heating curve | Sections 2.2 (WE 2), 3 |

[^vpc]: The lecture states that in a vapor power cycle "the combustion occurs in the boiler." Heat addition in a vapor power cycle is external to the working substance, but it need not come from combustion: geothermal, nuclear, and solar-thermal steam plants run the same cycle with no fuel burned. In a fired plant, combustion takes place in the furnace of the steam generator, and heat reaches the water through the tube walls. *(Agulan L1.0, slide 21; handout p. 2)*

[^steam]: The lecture defines steam as "water vapor suspended in the air." Water vapor mixed with air is **moist air** (the subject of psychrometrics), not steam; steam is $\mathrm{H_2O}$ vapor alone. The visible white plume above a kettle or cooling tower consists of liquid droplets condensed out of the vapor and carried by air. The lecture's second sentence, that steam "carries large quantities of heat within itself," is corrected to **steam holds a large enthalpy**, mostly the latent part $h_{fg}$, and gives it up as heat when it condenses; heat is energy in transit across a boundary, not a property stored inside a system ([[Energy, Work, Heat, and the First Law for Closed Systems]]). *(Agulan L1.0, slide 21; handout p. 2)*

[^tsat]: The lecture's wording, "the temperature at which liquid starts to boil or the temperature at which vapors begin to condensate," omits the pressure. A saturation temperature is always paired with a stated pressure ($100^\circ\text{C}$ at $101.325\text{ kPa}$, $311.06^\circ\text{C}$ at $10\text{ MPa}$, as the lecture's own examples show). The verb is *condense*; *condensate* is the liquid formed. *(Agulan L1.0, slide 21)*

[^tables]: The lecture's saturation values ($311.06^\circ\text{C}$ at $10\text{ MPa}$, $233.90^\circ\text{C}$ at $3\text{ MPa}$, $212.42^\circ\text{C}$ at $2\text{ MPa}$, $263.99^\circ\text{C}$ at $5\text{ MPa}$, $h_{fg} = 2257.0\text{ kJ/kg}$ at $100^\circ\text{C}$, $T_{\text{sat}} = 100^\circ\text{C}$ at $101.325\text{ kPa}$) match the 1969 Keenan, Keyes, Hill, and Moore SI steam tables, the edition used in Capote & Mandawe. Çengel 8e, built on IAPWS-95/97 formulations and ITS-90, gives $311.00$, $233.85$, $212.38$, and $263.94^\circ\text{C}$, $h_{fg} = 2256.4\text{ kJ/kg}$ at $100^\circ\text{C}$ ($2256.5\text{ kJ/kg}$ at $101.325\text{ kPa}$), and $T_{\text{sat}} = 99.97^\circ\text{C}$ at $101.325\text{ kPa}$ (so $P_{\text{sat}} = 101.42\text{ kPa}$ at $100^\circ\text{C}$). Keep one table edition throughout a calculation.

[^hfg]: The lecture's definition keeps temperature constant without mentioning pressure. For a pure substance, pressure and temperature remain locked together during a phase change, and the identity "heat added $= h_{fg}$" holds for a **constant-pressure** process where $q = \Delta h$. Vaporization along another path (such as constant volume) requires a different heat transfer. *(Agulan L1.0, slide 25)*

[^triple]: The lecture defines the triple point as "the point where solid, liquid, and vapor are present." All three phases can be present together without being at the triple point (for instance, ice melting in boiling water at $101.325\text{ kPa}$), since that system is not in equilibrium. Coexistence **in equilibrium** is what fixes $T_{\text{tp}}$ and $P_{\text{tp}}$. *(Agulan L1.0, slide 26)*

[^cengel-pcr]: Çengel & Boles write $P_{\text{cr}} = 22.06\text{ MPa}$ in the body text of §3–4 (p. 119) and list the more precise IAPWS value $22{,}064\text{ kPa}$ ($22.064\text{ MPa}$) in Table A–1 and Table A–4 (p. 905). Older Keenan–Keyes reviewers report $22.09\text{ MPa}$ and $374.14^\circ\text{C}$.
