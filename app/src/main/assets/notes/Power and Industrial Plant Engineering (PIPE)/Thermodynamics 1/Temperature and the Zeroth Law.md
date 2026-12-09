---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Thermodynamic fundamentals & properties"
subtopic:
  - "Temperature & temperature scales"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Temperature
  - Thermal equilibrium
  - Zeroth law of thermodynamics
  - Temperature scales
  - Constant-volume gas thermometer
  - Ideal-gas temperature scale
  - Absolute zero
  - International Temperature Scale of 1990 (ITS-90)
  - Temperature intervals vs. readings
sources:
  - "Çengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 1, §1-8, pp. 17-22 (PDF pp. 44-49)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 1A, p. 1 & p. 5"
  - "Agulan, ME 414 Lesson 1.0, slide 27"
  - "PIPE Reviewer, Day 1 - Thermodynamics, pp. 7-9, 15"
tags:
  - Thermodynamic-fundamentals-and-properties
  - Temperature-and-temperature-scales
needs:
  - "[[Introduction, Systems, and Basic Concepts]]"
---

# Temperature and the Zeroth Law

> [!abstract] Overview
> - **Section 1 — Thermal equilibrium and the Zeroth Law:** Why physiological sensation fails as a measurement, how heat stops flowing at thermal equilibrium, and how the Zeroth Law grounds thermometry through transitivity.
> - **Section 2 — Temperature scales and conversions:** Two-point empirical scales (${}^\circ\text{C}$, ${}^\circ\text{F}$, ${}^\circ\text{Ré}$) and absolute thermodynamic scales ($\text{K}$, $\text{R}$), exact conversions, Philippine board rounding ($273$ vs. $273.15$ and $460$ vs. $459.67$), plus Worked Examples 1 and 2 (scale conversions, algebraic coincidence, and custom linear scales).
> - **Section 3 — Constant-volume gas thermometer and the ideal-gas scale:** Linear $P$–$T$ behavior at low pressure, universal extrapolation to $-273.15\,{}^\circ\text{C}$, physical limits of real gases, and Worked Example 3 (gas thermometer calibration).
> - **Section 4 — The International Temperature Scale of 1990 (ITS-90):** History from ITS-27 to ITS-90, the triple point of water as sole defining fixed point, the $99.975\,{}^\circ\text{C}$ steam point revision, the four defining ranges, and industrial plant temperature sensors.
> - **Section 5 — Temperature readings vs. temperature intervals ($\Delta T$):** Why $\Delta T$ drops $+32$, $+273.15$, and $+459.67$, degree-before vs. degree-after notation, when absolute $T$ is mandatory, and Worked Examples 4 and 5 (Çengel Example 1–4 and a mixed-scale heat exchanger / Carnot check).
> - **Self-checks, Solving Guide, and Appendices:** Six folded check questions, a 3-minute board solving guide, a formula sheet, twelve board traps, and the source index.

**Sources.** Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (2015), Ch. 1, §1–8, pp. 17–22 (*Çengel 8e §1-8*); Ricardo T. Capote and Jaime R. Mandawe, *Power Plant Engineering Reviewer*, Ch. 1A, pp. 1, 5 (*Capote & Mandawe*); Engr. Agulan, *ME 414 Lesson 1.0*, slide 27 (*Agulan L1.0*); and *PIPE Reviewer: Day 1 – Thermodynamics*, pp. 7–9, 15 (*PIPE Day 1*).

**How to read this pack.** Sections 1 and 4 cover theory and instrumentation; Sections 2, 3, and 5 carry the equations and worked examples needed for problem solving. Finish with Section 6 before reading the Board-Exam Solving Guide.

**Assumed background.** Intensive properties and thermodynamic equilibrium from [[Introduction, Systems, and Basic Concepts]]. See [[Thermodynamics 1 Overview]] for the sequence of topics in Thermodynamics 1.

---

## 1. Thermal equilibrium and the Zeroth Law

Although temperature is familiar in daily life as a qualitative measure of "hotness" or "coldness," human senses cannot assign reliable numbers to it. A metal chair and a wooden chair sitting in the same room are at the exact same temperature, yet the metal feels much colder to the touch because its higher thermal conductivity draws heat from skin faster. Because physiological sensation measures heat flux rather than thermal state, engineering requires measurable physical properties that vary repeatably with temperature, such as the thermal expansion of mercury in glass, the electrical resistance of platinum wire, or the pressure of a confined low-pressure gas. *(Çengel 8e §1-8, p. 17)*

> [!info] Temperature
> **Temperature** ($T$) is an intensive thermodynamic property that provides a macroscopic measure of the thermal energy (average molecular translational kinetic energy in a monatomic ideal gas) within a substance and determines the direction of spontaneous heat transfer.
>
> Heat flows spontaneously from a region of higher temperature to a region of lower temperature; no spontaneous heat transfer occurs between two bodies at the same temperature.
>
> Units: Celsius (${}^\circ\text{C}$), Kelvin ($\text{K}$), Fahrenheit (${}^\circ\text{F}$), Rankine ($\text{R}$ or ${}^\circ\text{R}$), Réaumur (${}^\circ\text{Ré}$).
> *(Çengel 8e §1-8, p. 17; Capote & Mandawe, Ch. 1A p. 1)*

When a hot body is placed in thermal contact with a cold body inside an isolated enclosure (for example, a block of iron at $150\,{}^\circ\text{C}$ placed atop a block of copper at $20\,{}^\circ\text{C}$), heat transfers from the iron to the copper until both reach a common final temperature ($60\,{}^\circ\text{C}$ in Çengel's illustration). At that state, net heat exchange ceases and the two bodies are in thermal equilibrium. *(Çengel 8e §1-8, p. 17)*

> [!info] Thermal equilibrium
> **Thermal equilibrium** is the condition in which two or more bodies in thermal contact cease to exchange net heat because their temperatures are equal.
>
> Equality of temperature is both the necessary and sufficient requirement for thermal equilibrium, even when mechanical properties (such as pressure across a rigid diathermal wall) differ.
> *(Çengel 8e §1-8, p. 17)*

> [!tip] Quick fact
> Any object at a temperature above absolute zero ($T > 0\text{ K}$) continuously emits thermal radiation; thermal equilibrium means net heat transfer is zero, not that molecular motion or radiative exchange stops.

The logical foundation that turns thermal equilibrium into a usable measurement rule is the **Zeroth Law of Thermodynamics**, formulated and named by R. H. Fowler in 1931. Its fundamental role as a postulate independent of the First and Second Laws was recognized more than half a century after those two laws had been established, so it was numbered "zeroth" to place it logically ahead of them. *(Çengel 8e §1-8, p. 18)*

> [!info] Zeroth law of thermodynamics
> The **Zeroth Law of Thermodynamics** states that if two bodies are each in thermal equilibrium with a third body, they are also in thermal equilibrium with each other.
>
> Replacing the third body with a calibrated thermometer converts this transitivity statement into an operational rule: two systems are in thermal equilibrium if and only if they yield the same thermometer reading, even when they are never brought into direct contact.
>
> Example: If a tank of water (Body A) reads $45\,{}^\circ\text{C}$ on a mercury thermometer (Body C) and a steel billet (Body B) also reads $45\,{}^\circ\text{C}$ on that thermometer, Body A and Body B are in thermal equilibrium with each other.
> *(Çengel 8e §1-8, p. 18; Capote & Mandawe, Ch. 1A p. 5; Agulan L1.0, slide 27)*[^third-law-note]

> [!tip] Quick fact
> R. H. Fowler stated and named the Zeroth Law in 1931; it cannot be derived from the First or Second Laws, and it establishes temperature as a well-defined transitive equivalence property.

![[1.2-01-thermal-equilibrium-zeroth-law.png|480]]
*Thermal equilibrium in an isolated iron-copper system (left, redrawn from Çengel 8e Fig. 1–34) and the Zeroth Law transitivity relation using a thermometer as Body C (right).*

---

## 2. Temperature scales and conversions

Temperature scales establish a common numerical basis for thermometry. Historically, practical scales were defined by assigning arbitrary numbers to two easily reproducible phase-equilibrium states at $1\text{ atm}$ pressure: the **ice point** (an air-saturated mixture of ice and liquid water in equilibrium at $1\text{ atm}$) and the **steam point** (an air-free mixture of liquid water and water vapor in equilibrium at $1\text{ atm}$). *(Çengel 8e §1-8, p. 18)*

The two-point empirical scales in engineering use are the **Celsius scale** (formerly *centigrade*, officially renamed in 1948 after Anders Celsius, 1702–1744), which originally assigned $0\,{}^\circ\text{C}$ to the ice point and $100\,{}^\circ\text{C}$ to the steam point, and the **Fahrenheit scale** (Gabriel Fahrenheit, 1686–1736), which assigns $32\,{}^\circ\text{F}$ and $212\,{}^\circ\text{F}$ to those same points, while the historical **Réaumur scale** assigns $0\,{}^\circ\text{Ré}$ and $80\,{}^\circ\text{Ré}$. *(Çengel 8e §1-8, p. 18; Capote & Mandawe, Ch. 1A p. 1)*

Because two-point empirical scales depend on the arbitrary behavior of a thermometric substance (for example, mercury vs. alcohol expansion between fixed points), thermodynamics requires a **thermodynamic temperature scale** that is completely independent of the properties of any substance, developed formally from the Carnot principle in [[The Second Law of Thermodynamics]]. In the SI system, this thermodynamic scale is the **Kelvin scale** (named after Lord Kelvin, 1824–1907), whose unit is the **kelvin ($\text{K}$)**. Its lowest attainable limit is **absolute zero ($0\text{ K}$)**, which scientists have approached within $2\times 10^{-9}\text{ K}$ ($0.000000002\text{ K}$ in 1989) using laser and magnetic cooling, while the corresponding thermodynamic scale in the English system is the **Rankine scale** (named after William Rankine, 1820–1872), denoted $\text{R}$ (or ${}^\circ\text{R}$ in US and Philippine board usage). *(Çengel 8e §1-8, p. 18)*

> [!info] Absolute temperature and absolute zero
> **Absolute temperature** is temperature measured on a thermodynamic scale starting from absolute zero, independent of the properties of any specific thermometric substance.
>
> **Absolute zero** ($0\text{ K} = -273.15\,{}^\circ\text{C} = 0\text{ R} = -459.67\,{}^\circ\text{F}$) is the lower limit of temperature at which no more heat can be removed from a substance. In classical physics, thermal molecular motion vanishes at $T = 0$; in quantum mechanics, a residual zero-point vibrational energy remains, while thermally accessible excitation energy reaches zero.
> *(Çengel 8e §1-8, pp. 18–20)*

> [!tip] Quick fact
> The degree symbol for kelvin was officially dropped by the 13th CGPM in 1967: write **$\text{K}$** (not ${}^\circ\text{K}$), although older Philippine board stems still print ${}^\circ\text{K}$.

### Exact scale relations and reference values

At the 10th General Conference on Weights and Measures (CGPM) in 1954, the Kelvin and Celsius scales were anchored to a single, much more reproducible reference state: the **triple point of water** (where solid ice, liquid water, and water vapor coexist in equilibrium), assigned the exact values $273.16\text{ K}$ and $0.01\,{}^\circ\text{C}$. This kept the ice point at $273.15\text{ K}$ ($0\,{}^\circ\text{C}$). *(Çengel 8e §1-8, p. 20)*

The exact conversion equations linking the four primary engineering scales and Réaumur are:

$$T(\text{K}) = t({}^\circ\text{C}) + 273.15$$

$$T(\text{R}) = t({}^\circ\text{F}) + 459.67$$

$$T(\text{R}) = 1.8\,T(\text{K}) = \frac{9}{5}\,T(\text{K})$$

$$t({}^\circ\text{F}) = 1.8\,t({}^\circ\text{C}) + 32 = \frac{9}{5}\,t({}^\circ\text{C}) + 32 \qquad\Longleftrightarrow\qquad t({}^\circ\text{C}) = \frac{5}{9}\bigl[t({}^\circ\text{F}) - 32\bigr]$$

$$t({}^\circ\text{Ré}) = \frac{4}{5}\,t({}^\circ\text{C}) = 0.8\,t({}^\circ\text{C})$$

*(Çengel 8e §1-8, Eqs. 1–9 to 1–12, p. 20; Capote & Mandawe, Ch. 1A p. 1)*

| Scale | Symbol | Ice point ($1\text{ atm}$) | Triple point of water | Steam point ($1\text{ atm}$, IPTS-68) | Absolute zero |
|---|---|---|---|---|---|
| Celsius | ${}^\circ\text{C}$ | $0$ | $0.01$ | $100.00$ | $-273.15$ |
| Kelvin | $\text{K}$ | $273.15$ | $273.16$ | $373.15$ | $0$ |
| Fahrenheit | ${}^\circ\text{F}$ | $32$ | $32.018$ ($32.02$) | $212.00$ | $-459.67$ |
| Rankine | $\text{R}$ (${}^\circ\text{R}$) | $491.67$ | $491.688$ ($491.69$) | $671.67$ | $0$ |
| Réaumur | ${}^\circ\text{Ré}$ | $0$ | $0.008$ | $80.00$ | $-218.52$ |

*Note on local reviewer scale lists:* Philippine reviewers frequently list six scales—Celsius, Fahrenheit, Kelvin, Rankine, Réaumur, and a sixth entry written as "Ligem" ($0\,{}^\circ\text{L}$ freezing, $4\,{}^\circ\text{L}$ boiling, or $1\,{}^\circ\text{Ré} = 20\,{}^\circ\text{L}$ in Capote & Mandawe)—sometimes alongside Newton ($0$ to $33$), Rømer ($7.5$ to $60$), and Delisle. No independent metrological definition of a "Ligem" scale exists outside that Philippine reviewer lineage, and only the four main scales plus occasional Réaumur conversions appear in standard engineering calculations. *(Capote & Mandawe, Ch. 1A p. 1; PIPE Day 1, p. 7)*[^ligem-note]

> [!warning] Philippine board rounding vs. exact textbook constants
> Çengel 8e notes that engineering work commonly rounds $273.15 \to 273$ and $459.67 \to 460$, and Philippine board reviewers almost always write $T_{\text{K}} = t_{\text{C}} + 273$ and $T_{\text{R}} = t_{\text{F}} + 460$. However, these two rounded offsets are **not mutually consistent** under the $1.8$ scale factor:
> $$1.8(273) - 32 = 491.4 - 32 = 459.4 \ne 460$$
> As a result, converting between $\text{K}$ and $\text{R}$ via the rounded path ($\text{R} \to {}^\circ\text{F} \to {}^\circ\text{C} \to \text{K}$) differs by $0.33\text{ K}$ (or $0.60\text{ R}$) from the direct factor $T_{\text{R}} = 1.8\,T_{\text{K}}$. Always compute the exact value first, then check whether the board choices match the rounded $+273 / +460$ path.
> *(Çengel 8e §1-8, p. 20; PIPE Day 1, p. 8)*[^board-rounding]

> [!tip] Quick fact
> The Celsius and Fahrenheit scales read the exact same numerical value at **$-40\,{}^\circ\text{C} = -40\,{}^\circ\text{F}$** ($233.15\text{ K} = 419.67\text{ R}$).

![[1.2-02-temperature-scales-comparison.png|480]]
*Comparison of Celsius, Kelvin, Fahrenheit, Rankine, and Réaumur scales across five reference states (adapted from Çengel 8e Fig. 1–37 with Réaumur added).*

> [!example] Worked Example 1. Scale conversions and exact vs. board-rounded paths (PIPE Day 1, pp. 9, 15)
> (a) A solution is at $31\,{}^\circ\text{C}$. Express this temperature in Rankine ($\text{R}$) and on the Réaumur scale (${}^\circ\text{Ré}$).
> (b) Convert $750\text{ R}$ to kelvin ($\text{K}$), comparing the exact relation against the Philippine board-rounded $+273 / +460$ path.
>
> **Basis:** Exact equations $T_{\text{K}} = t_{\text{C}} + 273.15$, $T_{\text{R}} = t_{\text{F}} + 459.67$, $T_{\text{R}} = 1.8\,T_{\text{K}}$; board-rounded offsets $273$ and $460$.
>
> **Part (a) — Convert $31\,{}^\circ\text{C}$ to Fahrenheit and Rankine (exact vs. board rounded):**
> $$t({}^\circ\text{F}) = 1.8\,t({}^\circ\text{C}) + 32 = 1.8(31\,{}^\circ\text{C}) + 32 = 87.80\,{}^\circ\text{F}$$
> $$T(\text{R})_{\text{exact}} = 87.80\,{}^\circ\text{F} + 459.67 = 547.47\text{ R}$$
> $$T(\text{R})_{\text{board}} = 87.80\,{}^\circ\text{F} + 460 = 547.80\text{ R}$$
>
> **Part (a) — Convert $31\,{}^\circ\text{C}$ to Réaumur:**
> $$t({}^\circ\text{Ré}) = \frac{4}{5}\,t({}^\circ\text{C}) = 0.8(31\,{}^\circ\text{C}) = 24.80\,{}^\circ\text{Ré}$$
>
> **Part (b) — Convert $750\text{ R}$ to kelvin (exact direct ratio):**
> $$T(\text{K})_{\text{exact}} = \frac{T(\text{R})}{1.8} = \frac{750\text{ R}}{1.8} = 416.67\text{ K}$$
>
> **Part (b) — Convert $750\text{ R}$ via the Philippine board-rounded path ($-460$, then $+273$):**
> $$t({}^\circ\text{F}) = 750\text{ R} - 460 = 290.00\,{}^\circ\text{F}$$
> $$t({}^\circ\text{C}) = \frac{5}{9}(290.00 - 32) = 143.33\,{}^\circ\text{C}$$
> $$T(\text{K})_{\text{board}} = 143.33\,{}^\circ\text{C} + 273 = 416.33\text{ K}$$
>
> > [!success] Answer
> > (a) $547.47\text{ R}$ exact ($547.80\text{ R}$ using $+460$) and $24.80\,{}^\circ\text{Ré}$.
> > (b) $416.67\text{ K}$ exact ($416.33\text{ K}$ using the board-rounded $-460/+273$ path; typical PRC option lists carry `416.33 K`).

> [!example] Worked Example 2. Algebraic scale coincidence and custom linear thermometer (Board pattern)
> (a) Find the temperature at which the Fahrenheit reading is numerically twice the Celsius reading ($t_{\text{F}} = 2\,t_{\text{C}}$).
> (b) A custom linear temperature scale ${}^\circ\text{X}$ assigns $100\,{}^\circ\text{X}$ to the ice point ($0\,{}^\circ\text{C}$) and $500\,{}^\circ\text{X}$ to the steam point ($100\,{}^\circ\text{C}$). Find absolute zero ($-273.15\,{}^\circ\text{C}$) on scale ${}^\circ\text{X}$ and the reading corresponding to $40\,{}^\circ\text{C}$.
>
> **Basis:** Linear calibration between ice and steam points at $1\text{ atm}$; $t_{\text{F}} = 1.8\,t_{\text{C}} + 32$.
>
> **Part (a) — Solve $t_{\text{F}} = 2\,t_{\text{C}}$:**
> $$2\,t_{\text{C}} = 1.8\,t_{\text{C}} + 32$$
> $$(2 - 1.8)\,t_{\text{C}} = 32 \implies t_{\text{C}} = \frac{32}{0.2} = 160.0\,{}^\circ\text{C}$$
> $$t_{\text{F}} = 2(160.0) = 320.0\,{}^\circ\text{F}$$
>
> **Part (b) — Set up two-point linear interpolation between ${}^\circ\text{X}$ and ${}^\circ\text{C}$:**
> $$\frac{t_{\text{X}} - 100}{500 - 100} = \frac{t_{\text{C}} - 0}{100 - 0} \implies t_{\text{X}} = 100 + 4.0\,t_{\text{C}}$$
>
> **Evaluate at absolute zero ($t_{\text{C}} = -273.15\,{}^\circ\text{C}$) and at $40\,{}^\circ\text{C}$:**
> $$t_{\text{X,abs0}} = 100 + 4.0(-273.15) = 100 - 1092.60 = -992.60\,{}^\circ\text{X}$$
> $$t_{\text{X}}(40\,{}^\circ\text{C}) = 100 + 4.0(40) = 260.0\,{}^\circ\text{X}$$
>
> > [!success] Answer
> > (a) $160.0\,{}^\circ\text{C}$ ($320.0\,{}^\circ\text{F}$).
> > (b) Absolute zero is $-992.60\,{}^\circ\text{X}$; $40\,{}^\circ\text{C}$ reads $260.0\,{}^\circ\text{X}$.

---

## 3. Constant-volume gas thermometer and the ideal-gas scale

A temperature scale that closely approximates the thermodynamic Kelvin scale across practical ranges is the **ideal-gas temperature scale**, realized experimentally with a **constant-volume gas thermometer**. The device consists of a rigid bulb filled with a gas (typically hydrogen or helium) at low pressure, where the temperature at constant volume varies linearly with absolute pressure:

$$T = a + bP$$

In this expression, $a$ and $b$ are experimental constants calibrated for a given thermometer. *(Çengel 8e §1-8, Eq. 1–8, p. 19)*

> [!info] Constant-volume gas thermometer
> A **constant-volume gas thermometer** is a rigid vessel containing a low-pressure gas (usually $\text{H}_2$ or $\text{He}$) whose pressure is measured once thermal equilibrium is established with a medium; its pressure varies linearly with temperature ($T = a + bP$) in the low-pressure limit.
> *(Çengel 8e §1-8, p. 19)*

> [!info] Ideal-gas temperature scale
> The **ideal-gas temperature scale** is defined by extrapolating constant-volume gas-thermometer measurements to zero pressure ($a = 0$ in $T = bP$), anchored at a single nonzero reference state (the triple point of water at $273.16\text{ K}$):
>
> $$T(\text{K}) = 273.16 \lim_{P_{\text{tp}} \to 0} \left(\frac{P}{P_{\text{tp}}}\right)_{V=\text{const}}$$
> *(Çengel 8e §1-8, p. 19)*

When the ice point ($0\,{}^\circ\text{C}$) and steam point ($100\,{}^\circ\text{C}$) are used to calibrate different gases (say, Gases A, B, C, and D at different initial fill pressures), each gas yields a different slope $b$ on a $P$–$T$ plot. Yet when every straight line is extrapolated backward to zero absolute pressure ($P = 0$), **all lines intersect the temperature axis at the exact same point: $a = -273.15\,{}^\circ\text{C}$**, regardless of gas identity or fill amount. Setting $a = 0$ defines the absolute gas scale $T = bP$, which requires only **one** nonzero fixed point (the triple point of water, $273.16\text{ K}$) to fix the slope $b = 273.16 / P_{\text{tp}}$. *(Çengel 8e §1-8, p. 19)*

A real constant-volume gas thermometer is not itself valid over all temperatures: at very low temperatures the gas **condenses** into a liquid, and at very high temperatures its molecules **dissociate** and **ionize**. Within the operating window where the gas remains dilute and ideal, however, the ideal-gas scale agrees identically with the thermodynamic Kelvin scale. One can therefore interpret the thermodynamic scale as an ideal-gas thermometer filled with a hypothetical gas that behaves ideally at all temperatures. *(Çengel 8e §1-8, p. 19)*

> [!tip] Quick fact
> Extrapolating the $P$–$T$ line of *any* low-pressure constant-volume gas thermometer to $P = 0\text{ kPa}$ gives $-273.15\,{}^\circ\text{C}$ ($0\text{ K}$); with the origin shifted to absolute zero, only one fixed point ($273.16\text{ K}$) is needed.

![[1.2-03-constant-volume-gas-thermometer.png|480]]
*Pressure versus temperature curves for four low-pressure gases in a constant-volume gas thermometer; all extrapolations intersect at $(-273.15\,{}^\circ\text{C},\, 0\text{ kPa})$ (redrawn from Çengel 8e Figs. 1–35 and 1–36).*

> [!example] Worked Example 3. Constant-volume gas thermometer calibration (Built on Çengel 8e Eq. 1–8)
> A constant-volume helium thermometer reads $P_{\text{ice}} = 100.00\text{ kPa}$ when immersed in an ice-water bath at $0\,{}^\circ\text{C}$ and $P_{\text{steam}} = 136.61\text{ kPa}$ in boiling water at $100\,{}^\circ\text{C}$.
> (a) Determine the calibration constants $a$ and $b$ in $T({}^\circ\text{C}) = a + bP$.
> (b) When placed in a hot oil bath, the thermometer reads $P = 154.90\text{ kPa}$. Find the oil temperature in ${}^\circ\text{C}$ and $\text{K}$.
>
> **Basis:** Linear low-pressure gas-thermometer model $T = a + bP$ (Çengel Eq. 1–8).
>
> **Step 1 — Compute slope $b$ from the two fixed-point readings:**
> $$b = \frac{T_{\text{steam}} - T_{\text{ice}}}{P_{\text{steam}} - P_{\text{ice}}} = \frac{100.00\,{}^\circ\text{C} - 0.00\,{}^\circ\text{C}}{136.61\text{ kPa} - 100.00\text{ kPa}} = \frac{100.00\,{}^\circ\text{C}}{36.61\text{ kPa}} = 2.73149\,{}^\circ\text{C/kPa}$$
>
> **Step 2 — Compute intercept $a$ (the Celsius temperature at $P = 0$):**
> $$a = T_{\text{ice}} - b\,P_{\text{ice}} = 0.00\,{}^\circ\text{C} - (2.73149\,{}^\circ\text{C/kPa})(100.00\text{ kPa}) = -273.15\,{}^\circ\text{C}$$
>
> **Step 3 — Compute the oil bath temperature at $P = 154.90\text{ kPa}$:**
> $$T({}^\circ\text{C}) = -273.15\,{}^\circ\text{C} + (2.73149\,{}^\circ\text{C/kPa})(154.90\text{ kPa}) = 149.96\,{}^\circ\text{C}$$
> $$T(\text{K}) = 149.96\,{}^\circ\text{C} + 273.15 = 423.11\text{ K}$$
> *(Cross-check using single-point triple-point scaling: $P_{\text{tp}} = 100.00(273.16/273.15) = 100.0037\text{ kPa}$, so $T = 273.16(154.90/100.0037) = 423.11\text{ K}$.)*
>
> > [!success] Answer
> > (a) $a = -273.15\,{}^\circ\text{C}$, $b = 2.73149\,{}^\circ\text{C/kPa}$.
> > (b) $149.96\,{}^\circ\text{C}$ ($423.11\text{ K}$).

---

## 4. The International Temperature Scale of 1990 (ITS-90)

Because constant-volume gas thermometry is slow and experimentally demanding, international metrology bodies established practical temperature scales calibrated against reproducible phase-equilibrium fixed points. The **International Temperature Scale of 1990 (ITS-90)**—adopted by the International Committee for Weights and Measures (CIPM) in 1989 at the request of the 18th CGPM—superseded IPTS-68 (1968), IPTS-48 (1948), and ITS-27 (1927). *(Çengel 8e §1-8, p. 20)*

Under ITS-90 as presented in Çengel 8e, the **kelvin ($\text{K}$)** is defined as $1/273.16$ of the thermodynamic temperature of the **triple point of water** ($273.16\text{ K}$, $0.01\,{}^\circ\text{C}$), which is the sole defining fixed point of both ITS-90 and the Kelvin scale.[^redef-2019] While the ice point remained unchanged at $0\,{}^\circ\text{C}$ ($273.15\text{ K}$), high-precision gas thermometry accounting for **sorption** (the release at high temperatures of gas impurities previously adsorbed on bulb walls at the reference temperature) revised the standard steam point at $1\text{ atm}$ from $100.000\,{}^\circ\text{C}$ (IPTS-68) to **$99.975\,{}^\circ\text{C} \pm 0.005\,{}^\circ\text{C}$** on ITS-90. *(Çengel 8e §1-8, pp. 20–21)*

> [!info] International Temperature Scale of 1990 (ITS-90)
> **ITS-90** is the international practical temperature scale extending upward from $0.65\text{ K}$ to the highest temperatures measurable by monochromatic optical pyrometry, defined across four overlapping ranges by fixed points, primary instruments, and interpolating equations.
> *(Çengel 8e §1-8, pp. 20–21)*

| ITS-90 range | Temperature span ($\text{K}$) | Primary defining instrument / law | Key benchmark fixed points |
|---|---|---|---|
| Range 1 | $0.65\text{ K}$ to $5.0\text{ K}$ | ${}^3\text{He}$ and ${}^4\text{He}$ vapor-pressure–temperature relations | Helium boiling / $\lambda$-point regimes |
| Range 2 | $3.0\text{ K}$ to $24.5561\text{ K}$ | Interpolating constant-volume helium gas thermometer | Triple point of neon ($24.5561\text{ K}$) |
| Range 3 | $13.8033\text{ K}$ to $1234.93\text{ K}$ | Platinum resistance thermometer (PRT) calibrated at fixed points | $\text{H}_2$ triple point ($13.8033\text{ K}$), $\text{H}_2\text{O}$ triple point ($273.16\text{ K}$), $\text{Zn}$ freezing point ($692.677\text{ K}$ / $419.527\,{}^\circ\text{C}$), $\text{Ag}$ freezing point ($1234.93\text{ K}$) |
| Range 4 | Above $1234.93\text{ K}$ | Planck radiation law (monochromatic radiation ratio) | Freezing points of silver ($1234.93\text{ K}$), gold ($1337.33\text{ K}$), or copper ($1357.77\text{ K}$) |

*(Çengel 8e §1-8, p. 21)*

In industrial power and process plants, engineers translate ITS-90 into rugged field instruments tailored to temperature range and pressure containment:

| Sensor / arrangement | Thermometric property | Typical industrial role |
|---|---|---|
| Liquid-in-glass thermometer | Thermal volumetric expansion (Hg, alcohol) | Local ambient / low-pressure check points |
| Resistance temperature detector (RTD / PRT) | Electrical resistance of platinum ($R$ increases with $T$) | High-accuracy process control up to $\sim 850\,{}^\circ\text{C}$ |
| Thermocouple (e.g., Type K, J, T) | Seebeck EMF at dissimilar-metal junction | Boilers, turbines, flue gas, wide range up to $> 1200\,{}^\circ\text{C}$ |
| Thermistor | Semiconductor resistance (sharp negative $dR/dT$) | HVAC, electronics, narrow high-sensitivity spans |
| Optical / radiation pyrometer | Emitted monochromatic or broadband thermal radiation | Furnaces and molten metals ($> 1000\,{}^\circ\text{C}$), non-contact |
| Thermowell assembly | Protective closed-end metal pocket in pipe wall | Measuring pressurized fluid temperature in piping without depressurizing the line |

> [!tip] Quick fact
> On ITS-90, the steam point of water at $1\text{ atm}$ is **$99.975\,{}^\circ\text{C}$** (not $100.000\,{}^\circ\text{C}$ as on IPTS-68); the shift came from correcting gas-bulb wall **sorption** errors. For flowing fluids under pressure in plant piping, temperature is measured using a thermometer or thermocouple seated inside a **thermowell**.

![[1.2-04-its90-ranges-instruments.png|480]]
*The four overlapping defining temperature ranges of ITS-90 on a logarithmic Kelvin axis, with primary instruments and fixed-point benchmarks (based on Çengel 8e §1-8, p. 21).*

---

## 5. Temperature Readings vs. Temperature Intervals ($\Delta T$)

The most frequent temperature error in thermodynamics and heat-transfer board problems is applying point-conversion offsets ($+32$, $+273.15$, or $+459.67$) to a **temperature difference** ($\Delta T$). Because the Celsius and Kelvin scales share the exact same degree size ($1\,{}^\circ\text{C} = 1\text{ K}$), and the Fahrenheit and Rankine scales share the exact same degree size ($1\,{}^\circ\text{F} = 1\text{ R}$), any constant additive shift cancels out when subtracting two temperatures on the same scale:

$$\Delta T(\text{K}) = T_2(\text{K}) - T_1(\text{K}) = \bigl[t_2({}^\circ\text{C}) + 273.15\bigr] - \bigl[t_1({}^\circ\text{C}) + 273.15\bigr] = \Delta T({}^\circ\text{C})$$

$$\Delta T(\text{R}) = \Delta T({}^\circ\text{F}) = 1.8\,\Delta T({}^\circ\text{C}) = 1.8\,\Delta T(\text{K})$$

*(Çengel 8e §1-8, Eqs. 1–13 and 1–14, p. 21)*

> [!info] Temperature interval
> A **temperature interval** ($\Delta T$) is the difference between two temperature readings on the same scale, such as the temperature rise, drop, or approach difference across a process or heat exchanger.
>
> Interval conversions scale *only* by the degree-size ratio ($1.8$ between metric and English scales, $0.8$ between Celsius and Réaumur) and **never** include $+32$, $+273.15$, or $+459.67$.
> *(Çengel 8e §1-8, pp. 21–22; Capote & Mandawe, Ch. 1A p. 1)*

### Degree-before vs. degree-after notation and the Réaumur inversion

Capote and Mandawe emphasize a compact notation rule: placing the degree symbol **before** the scale letter denotes a **temperature reading** (for example, $80\,{}^\circ\text{C}$ or $80\,{}^\circ\text{Ré}$), whereas placing the degree symbol **after** the scale letter denotes a **temperature interval** (for example, $1\text{ C}^\circ = 1.8\text{ F}^\circ$). Because $80\text{ Ré}^\circ$ span the same ice-to-steam interval as $100\text{ C}^\circ$, the reading conversion and the degree-size conversion are reciprocals:

$$t({}^\circ\text{Ré}) = \frac{4}{5}\,t({}^\circ\text{C}) = 0.8\,t({}^\circ\text{C}) \quad\text{(readings)} \qquad\qquad 1\text{ Ré}^\circ = \frac{5}{4}\text{ C}^\circ = 1.25\text{ C}^\circ \quad\text{(intervals)}$$

Because one Réaumur degree is larger than one Celsius degree, a temperature change of $10\text{ C}^\circ$ equals $8\text{ Ré}^\circ$, while a change of $10\text{ Ré}^\circ$ equals $12.5\text{ C}^\circ$. *(Capote & Mandawe, Ch. 1A p. 1)*[^reaumur-notation]

### Absolute temperature vs. interval equations

Çengel gives a decisive rule for thermodynamic equations:
1. **Equations containing only $\Delta T$** (sensible heat $Q = m c\,\Delta T$, conduction $\dot{Q} = kA\,\Delta T / L$, heat exchanger $\text{LMTD}$, thermal expansion $\Delta L = \alpha L\,\Delta T$, specific heat denominators $\text{kJ/(kg}\cdot\text{K)}$ or $\text{kJ/(kg}\cdot{}^\circ\text{C)}$): ${}^\circ\text{C}$ and $\text{K}$ are interchangeable; ${}^\circ\text{F}$ and $\text{R}$ are interchangeable.
2. **Equations containing standalone $T$ or ratios of temperatures** (ideal gas law $PV = mRT$ or $P_1 V_1 / T_1 = P_2 V_2 / T_2$, speed of sound $c = \sqrt{kRT}$, Carnot thermal efficiency $\eta_{\text{th}} = 1 - T_L/T_H$, Stefan–Boltzmann radiation $E_b = \sigma T^4$, entropy $dS = \delta Q / T$): **absolute temperature ($\text{K}$ or $\text{R}$) is mandatory**.
3. **Mixed expressions** such as the reversed Carnot refrigerator $\text{COP}_R = T_L / (T_H - T_L)$: the numerator $T_L$ is a standalone temperature and **must** be absolute ($\text{K}$ or $\text{R}$), whereas the denominator $(T_H - T_L) = \Delta T$ gives the same value in ${}^\circ\text{C}$ or $\text{K}$. When in doubt, convert every temperature to $\text{K}$ or $\text{R}$, because absolute temperature is never wrong. *(Çengel 8e §1-8, p. 21)*

> [!tip] Quick fact
> $1\text{ K} = 1\text{ C}^\circ = 1.8\text{ R} = 1.8\text{ F}^\circ = 0.8\text{ Ré}^\circ$. Never add $32$ or $273.15$ when converting a $\Delta T$, specific heat ($c_p, c_v$), or $\text{LMTD}$.

![[1.2-05-unit-size-and-interval-trap.png|480]]
*Equivalent temperature division magnitudes across five scales (left, expanded from Çengel 8e Fig. 1–38) and the distinction between point-reading shifts and interval scaling (right).*

> [!example] Worked Example 4. Temperature rise in different units (Çengel 8e Example 1–4, pp. 21–22)
> During a heating process, the temperature of a system rises by $10\,{}^\circ\text{C}$. Express this rise in temperature in $\text{K}$, ${}^\circ\text{F}$, and $\text{R}$.
>
> **Basis:** Temperature change (interval) relations $\Delta T(\text{K}) = \Delta T({}^\circ\text{C})$ and $\Delta T(\text{R}) = \Delta T({}^\circ\text{F}) = 1.8\,\Delta T({}^\circ\text{C})$.
>
> **Step 1 — Convert the temperature rise to kelvin:**
> $$\Delta T(\text{K}) = \Delta T({}^\circ\text{C}) = 10\text{ K}$$
>
> **Step 2 — Convert the temperature rise to Rankine and Fahrenheit degrees:**
> $$\Delta T(\text{R}) = 1.8\,\Delta T(\text{K}) = 1.8(10\text{ K}) = 18\text{ R}$$
> $$\Delta T({}^\circ\text{F}) = \Delta T(\text{R}) = 18\,{}^\circ\text{F}$$
>
> > [!success] Answer
> > $\Delta T = 10\text{ K} = 18\text{ R} = 18\,{}^\circ\text{F}$.

> [!example] Worked Example 5. Mixed-scale heater $\Delta T$ and Carnot ratio check (Board pattern)
> (a) Water enters a heater at $35\,{}^\circ\text{C}$ and leaves at $145\,{}^\circ\text{F}$. Determine the temperature rise $\Delta T$ in $\text{C}^\circ$ and $\text{R}^\circ$.
> (b) A Carnot heat engine operates between a source at $620\,{}^\circ\text{C}$ and a sink at $170\,{}^\circ\text{C}$. Find its thermal efficiency and verify why Celsius readings cannot be used directly.
>
> **Basis:** Convert endpoints to a common scale before subtracting; use absolute temperature ($\text{K}$) in $\eta_{\text{th}} = 1 - T_L/T_H$.
>
> **Part (a) — Convert exit reading $145\,{}^\circ\text{F}$ to ${}^\circ\text{C}$, then subtract:**
> $$t_{\text{out}} = \frac{5}{9}(145\,{}^\circ\text{F} - 32) = \frac{5}{9}(113) = 62.78\,{}^\circ\text{C}$$
> $$\Delta T_C = t_{\text{out}} - t_{\text{in}} = 62.78\,{}^\circ\text{C} - 35\,{}^\circ\text{C} = 27.78\text{ C}^\circ$$
> $$\Delta T_R = 1.8\,\Delta T_C = 1.8(27.7778\text{ C}^\circ) = 50.00\text{ R}^\circ$$
>
> **Part (b) — Convert source and sink temperatures to kelvin:**
> $$T_H = 620\,{}^\circ\text{C} + 273.15 = 893.15\text{ K}$$
> $$T_L = 170\,{}^\circ\text{C} + 273.15 = 443.15\text{ K}$$
>
> **Compute Carnot thermal efficiency:**
> $$\eta_{\text{th}} = \left(1 - \frac{T_L}{T_H}\right)\times 100\% = \left(1 - \frac{443.15\text{ K}}{893.15\text{ K}}\right)\times 100\% = 50.38\%$$
> *(If $+273$ board rounding is used: $1 - 443/893 = 50.39\%$. Plugging Celsius directly gives the erroneous value $1 - 170/620 = 72.58\%$.)*
>
> > [!success] Answer
> > (a) $\Delta T = 27.78\text{ C}^\circ = 50.00\text{ R}^\circ$.
> > (b) $\eta_{\text{th}} = 50.38\%$ (exact) or $50.39\%$ (board-rounded $+273$).

---

## 6. Self-checks

> [!question]- 1. Why does a bare steel handrail feel colder than an adjacent wooden bench at $20\,{}^\circ\text{C}$, and which thermodynamic law explains why a thermometer can verify they are at the same temperature?
> > [!success]- Answer
> > Physiological touch responds to the rate of heat transfer away from the skin, not temperature alone; steel has a much higher thermal conductivity than wood and conducts heat out of the hand faster. By the **Zeroth Law of Thermodynamics**, if a thermometer reaches thermal equilibrium at $20\,{}^\circ\text{C}$ with the steel and separately at $20\,{}^\circ\text{C}$ with the wood, the steel and wood are in thermal equilibrium with each other.

> [!question]- 2. At what temperature is the Fahrenheit reading numerically three times the Celsius reading ($t_{\text{F}} = 3\,t_{\text{C}}$)?
> > [!success]- Answer
> > Set $3\,t_{\text{C}} = 1.8\,t_{\text{C}} + 32$, so $1.2\,t_{\text{C}} = 32$; then $t_{\text{C}} = 26.67\,{}^\circ\text{C}$ and $t_{\text{F}} = 3(26.67) = 80.00\,{}^\circ\text{F}$.

> [!question]- 3. Cooling water enters a condenser at $25\,{}^\circ\text{C}$ and undergoes a temperature rise of $18\,{}^\circ\text{F}$. What is the exit temperature in ${}^\circ\text{C}$ and in $\text{K}$?
> > [!success]- Answer
> > The $18\,{}^\circ\text{F}$ rise is an interval ($\Delta T$), so $\Delta T_C = 18 / 1.8 = 10.00\text{ C}^\circ$ (do not subtract $32$). Exit temperature is $25 + 10.00 = 35.00\,{}^\circ\text{C} = 308.15\text{ K}$.

> [!question]- 4. A Carnot refrigerator maintains a cold space at $-10\,{}^\circ\text{C}$ while rejecting heat at $35\,{}^\circ\text{C}$. Compute $\text{COP}_R$ and state which temperatures can stay in ${}^\circ\text{C}$ and which cannot.
> > [!success]- Answer
> > $\text{COP}_R = \dfrac{T_L}{T_H - T_L} = \dfrac{-10 + 273.15}{35 - (-10)} = \dfrac{263.15\text{ K}}{45\text{ K}} = 5.85$. The denominator $(T_H - T_L)$ is a $\Delta T$ ($45\text{ C}^\circ = 45\text{ K}$), so ${}^\circ\text{C}$ or $\text{K}$ gives the same difference, but the numerator $T_L$ **must** be absolute ($263.15\text{ K}$); using $-10$ would give an unphysical negative COP ($-0.22$).

> [!question]- 5. A board problem asks for the Rankine equivalent of $300\text{ K}$. Why do two solution keys give $540.00\text{ R}$ and $540.60\text{ R}$?
> > [!success]- Answer
> > Exact conversion uses $T_{\text{R}} = 1.8\,T_{\text{K}} = 1.8(300) = 540.00\text{ R}$. A solution following Philippine reviewer rounding converts $300 - 273 = 27\,{}^\circ\text{C} \to 1.8(27)+32 = 80.6\,{}^\circ\text{F} \to 80.6 + 460 = 540.60\text{ R}$, and this introduces a $+0.60\text{ R}$ discrepancy because $1.8(273) - 32 = 459.4 \ne 460$.

> [!question]- 6. Why did ITS-90 revise the $1\text{ atm}$ boiling point of water from $100.000\,{}^\circ\text{C}$ to $99.975\,{}^\circ\text{C}$, and what limits a constant-volume gas thermometer at extreme temperatures?
> > [!success]- Answer
> > Precision gas thermometry revealed **sorption** errors in earlier IPTS-68 measurements: gas impurities adsorbed on the bulb wall at the reference temperature desorbed at higher temperature and raised the measured pressure. Real gas thermometers fail at very low temperatures due to **condensation** and at very high temperatures due to molecular **dissociation and ionization**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Single-Point Scale Conversions & Exact vs. Rounded Constants
- **Spot it:** Gives one state temperature in ${}^\circ\text{C}, {}^\circ\text{F}, \text{K}, \text{R}$, or ${}^\circ\text{Ré}$ and asks for another scale.
- **3-Minute Steps:**
  1. Compute exact first: $t_F = 1.8\,t_C + 32$, $T_K = t_C + 273.15$, $T_R = t_F + 459.67 = 1.8\,T_K$, $t_{\text{Ré}} = 0.8\,t_C$.
  2. Scan the MCQ choices. If your exact answer sits $0.33\text{ K}$ or $0.60\text{ R}$ away from an option, re-run the chain using board-rounded $+273$ and $+460$ via ${}^\circ\text{C}$ and ${}^\circ\text{F}$.
- **Traps & conventions:** Using $273$ and $460$ simultaneously breaks $T_R = 1.8\,T_K$ by $0.60\text{ R}$ ($0.33\text{ K}$).
- **Sanity check:** $0\,{}^\circ\text{C} = 32\,{}^\circ\text{F} = 273.15\text{ K} = 491.67\text{ R}$; $-40\,{}^\circ\text{C} = -40\,{}^\circ\text{F}$.

### Pattern 2: Temperature Intervals ($\Delta T$) & Mixed-Scale Heating/Cooling
- **Spot it:** Keywords like *temperature rise, drop, difference, $\Delta T$, LMTD*, or *specific heat* ($c_p, c_v$), or two endpoints given in different scales (one ${}^\circ\text{C}$, one ${}^\circ\text{F}$).
- **3-Minute Steps:**
  1. If a single $\Delta T$ is given, drop all additive offsets ($+32, +273.15, +459.67$) and scale solely by $1.8$: $\Delta T_F = \Delta T_R = 1.8\,\Delta T_C = 1.8\,\Delta T_K$.
  2. If two endpoints are in different scales (e.g., $T_1$ in ${}^\circ\text{C}$, $T_2$ in ${}^\circ\text{F}$), convert one endpoint to the other's scale **first** (with $+32$), subtract to get $\Delta T$, and then scale $\Delta T$ by $1.8$ if needed.
- **Traps & conventions:** Never add $32$ or $273.15$ to a temperature difference or to the $\text{C}^\circ$ / $\text{F}^\circ$ in $Q = mc\,\Delta T$ or $\text{LMTD}$.
- **Sanity check:** A $10\,{}^\circ\text{C}$ rise is always $18\,{}^\circ\text{F}$ (larger number because a Fahrenheit degree is smaller).

### Pattern 3: Algebraic Scale Coincidence & Custom Linear Scales (${}^\circ\text{X}$)
- **Spot it:** "At what temperature is ${}^\circ\text{F}$ equal to $k$ times ${}^\circ\text{C}$?" or "A thermometer reads $A\,{}^\circ\text{X}$ at freezing and $B\,{}^\circ\text{X}$ at boiling."
- **3-Minute Steps:**
  1. For ratio problems, substitute $t_F = k\,t_C$ into $t_F = 1.8\,t_C + 32$ and solve $t_C = 32 / (k - 1.8)$.
  2. For custom linear scales, use two-point interpolation against Celsius:
     $$t_X = X_{\text{ice}} + (X_{\text{steam}} - X_{\text{ice}})\left(\frac{t_C}{100}\right)$$
     To find absolute zero on ${}^\circ\text{X}$, plug in $t_C = -273.15$ (or $-273$ if board-rounded).
- **Traps & conventions:** Check whether the custom scale's fixed points are given relative to ${}^\circ\text{C}$ ($0$ to $100$) or ${}^\circ\text{F}$ ($32$ to $212$, denominator $180$), and whether the problem defines boiling and freezing in reverse order.
- **Sanity check:** For standard ${}^\circ\text{F}$ vs. ${}^\circ\text{C}$, $k = 1 \implies -40$; $k = 2 \implies 160\,{}^\circ\text{C}$; $k = 3 \implies 26.67\,{}^\circ\text{C}$.

### Pattern 4: Mandatory Absolute Temperature in Gas Laws & Carnot Cycles
- **Spot it:** Ideal gas law ($PV = mRT$, $P_1 V_1 / T_1 = P_2 V_2 / T_2$), constant-volume gas thermometer ($T = bP$), Carnot efficiency ($\eta_{\text{th}}$), or Carnot $\text{COP}$.
- **3-Minute Steps:**
  1. Immediately convert every standalone $T$ to $\text{K}$ ($+273.15$) or $\text{R}$ ($+459.67$) before substituting.
  2. Keep pressure absolute ($\text{kPaa}$ / $\text{psia}$) at the same time; do not mix gauge pressure or ${}^\circ\text{C}$ into $P_1 V_1 / T_1 = P_2 V_2 / T_2$.
- **Traps & conventions:** In $\text{COP}_R = T_L / (T_H - T_L)$, the denominator works in ${}^\circ\text{C}$ or $\text{K}$, but the numerator $T_L$ **must** be absolute.
- **Sanity check:** Carnot $\eta_{\text{th}}$ must lie strictly between $0$ and $1$; an efficiency above $100\%$ or negative $\text{COP}$ signals an un-converted ${}^\circ\text{C}$ or ${}^\circ\text{F}$ reading.

---

## Appendix A. Formula sheet

| Quantity / Relation | Formula | Symbols & Units |
|---|---|---|
| Fahrenheit from Celsius | $t_F = 1.8\,t_C + 32 = \frac{9}{5}\,t_C + 32$ | $t_F$ in ${}^\circ\text{F}$, $t_C$ in ${}^\circ\text{C}$ |
| Celsius from Fahrenheit | $t_C = \frac{5}{9}(t_F - 32)$ | $t_C$ in ${}^\circ\text{C}$, $t_F$ in ${}^\circ\text{F}$ |
| Kelvin from Celsius | $T_K = t_C + 273.15$ *(board: $+273$)* | $T_K$ in $\text{K}$, $t_C$ in ${}^\circ\text{C}$ |
| Rankine from Fahrenheit | $T_R = t_F + 459.67$ *(board: $+460$)* | $T_R$ in $\text{R}$, $t_F$ in ${}^\circ\text{F}$ |
| Rankine and Kelvin | $T_R = 1.8\,T_K$ | $T_R$ in $\text{R}$, $T_K$ in $\text{K}$ |
| Réaumur (reading) | $t_{\text{Ré}} = \frac{4}{5}\,t_C = 0.8\,t_C$ | $t_{\text{Ré}}$ in ${}^\circ\text{Ré}$, $t_C$ in ${}^\circ\text{C}$ |
| Temperature intervals ($\Delta T$) | $\Delta T_K = \Delta T_C$; $\;\Delta T_R = \Delta T_F = 1.8\,\Delta T_C$; $\;1\text{ Ré}^\circ = 1.25\text{ C}^\circ$ | Differences on same scale |
| Custom linear scale ${}^\circ\text{X}$ | $\dfrac{t_X - X_{\text{ice}}}{X_{\text{steam}} - X_{\text{ice}}} = \dfrac{t_C}{100} = \dfrac{t_F - 32}{180}$ | $X_{\text{ice}}, X_{\text{steam}}$ at $1\text{ atm}$ |
| Constant-volume gas thermometer | $T = a + bP$; $\;T(\text{K}) = 273.16\,(P / P_{\text{tp}})$ | $P$ abs. gas pressure ($\text{kPa}$) |
| Ideal-gas / Carnot checks | $\dfrac{P_1 V_1}{T_1} = \dfrac{P_2 V_2}{T_2}$; $\;\eta_{\text{Carnot}} = 1 - \dfrac{T_L}{T_H}$; $\;\text{COP}_R = \dfrac{T_L}{T_H - T_L}$ | $T, T_H, T_L$ in $\text{K}$ or $\text{R}$ |

---

## Appendix B. Board traps

1. **Adding $+32$ or $+273.15$ to a temperature difference ($\Delta T$):** Converting a $10\text{ C}^\circ$ rise to $1.8(10)+32 = 50\,{}^\circ\text{F}$ instead of $1.8(10) = 18\,{}^\circ\text{F}$ is the single most common PIPE calculation error.
2. **Plugging ${}^\circ\text{C}$ or ${}^\circ\text{F}$ into standalone-$T$ equations:** Gas laws ($PV = mRT$), Carnot efficiency ($\eta = 1 - T_L/T_H$), and radiation ($E_b = \sigma T^4$) fail completely unless $T$ is in $\text{K}$ or $\text{R}$.
3. **Inconsistent $+273$ and $+460$ board rounding:** Converting $750\text{ R} \to \text{K}$ via $-460 \to {}^\circ\text{C} \to +273$ yields $416.33\text{ K}$, whereas direct $750/1.8$ yields $416.67\text{ K}$. Check which convention the MCQ options follow.
4. **Degree symbol on kelvin (${}^\circ\text{K}$ vs. $\text{K}$):** The 13th CGPM dropped the degree symbol in 1967; modern SI uses $\text{K}$, even though legacy Philippine board stems still print ${}^\circ\text{K}$.
5. **Réaumur reading vs. interval inversion:** Readings obey $t_{\text{Ré}} = 0.8\,t_C$, whereas degree magnitudes obey $1\text{ Ré}^\circ = 1.25\text{ C}^\circ$ (the reciprocal).
6. **Degree-before vs. degree-after notation:** ${}^\circ\text{C}$ marks a state reading; $\text{C}^\circ$ marks a temperature interval (same for ${}^\circ\text{F}$ vs. $\text{F}^\circ$ and ${}^\circ\text{Ré}$ vs. $\text{Ré}^\circ$).
7. **Mixed-endpoint $\Delta T$ subtraction:** When one state is in ${}^\circ\text{C}$ and the other is in ${}^\circ\text{F}$, convert one reading to the other's scale (including $+32$) *before* subtracting.
8. **Reversed Carnot $\text{COP}_R$ numerator trap:** In $T_L / (T_H - T_L)$, the denominator can be taken in ${}^\circ\text{C}$ or $\text{K}$, but $T_L$ in the numerator **must** be converted to $\text{K}$ (or $\text{R}$).
9. **Custom linear scale inverted endpoints:** Verify which fixed point is freezing ($0\,{}^\circ\text{C}$) and which is boiling ($100\,{}^\circ\text{C}$), and whether the scale runs upward or downward.
10. **ITS-90 vs. IPTS-68 steam point:** Under ITS-90, water boils at $99.975\,{}^\circ\text{C} \pm 0.005\,{}^\circ\text{C}$ at $1\text{ atm}$ (not $100.000\,{}^\circ\text{C}$ as in IPTS-68) due to gas-bulb sorption corrections.
11. **Real gas thermometer operating limits:** Gas thermometers cannot be used near absolute zero (condensation) or at ultra-high temperatures (dissociation and ionization).
12. **Unverified "Ligem" scale in reviewer lists:** Listed in several Philippine reviewers alongside Réaumur, but lacks independent metrological verification; treat as reviewer-lineage trivia only.

---

## Appendix C. Source index

### Çengel & Boles 8th ed. (2015) Ch. 1 §1–8

| Book p. (PDF p.) | Content in source | Where covered in pack |
|---|---|---|
| p. 17 (PDF 44) | §1–8 opening, physiological sensation vs. thermometric properties, thermal equilibrium, Fig. 1–34 | Section 1 (`1.2-01`) |
| p. 18 (PDF 45) | Zeroth Law (Fowler 1931), two-point scales (${}^\circ\text{C}$, ${}^\circ\text{F}$), Kelvin ($\text{K}$, dropped ${}^\circ$ in 1967), Rankine ($\text{R}$), ideal-gas scale start | Sections 1 and 2 |
| p. 19 (PDF 46) | Constant-volume gas thermometer, Eq. 1–8 ($T = a + bP$), Figs. 1–35 & 1–36, condensation/dissociation limits | Section 3 (`1.2-03`, Worked Example 3) |
| p. 20 (PDF 47) | Eqs. 1–9 to 1–12, Fig. 1–37, rounded $273 / 460$ offsets; 1954 triple point ($273.16\text{ K}$) and ITS-90 origin | Sections 2 and 4 (`1.2-02`) |
| p. 21 (PDF 48) | ITS-90 sorption & $99.975\,{}^\circ\text{C}$ steam point, 4 ITS-90 ranges, Fig. 1–38, Eqs. 1–13 & 1–14, when $T$ vs. $\Delta T$ needs $\text{K}$, Example 1–4 start | Sections 4 and 5 (`1.2-04`, `1.2-05`, Worked Example 4) |
| p. 22 (PDF 49) | Example 1–4 solution and discussion | Section 5 (Worked Example 4) |

### Philippine board and lecture sources

| Source | Pages / slides | Where covered in pack |
|---|---|---|
| Capote & Mandawe, Ch. 1A | p. 1 (temperature definition, six scales, Réaumur reading vs. interval notation) | Sections 1, 2, and 5 |
| Capote & Mandawe, Ch. 1A | p. 5 (thermometer note moved from Third Law to Zeroth Law) | Section 1 (`[^third-law-note]`) |
| Agulan, ME 414 Lesson 1.0 | slide 27 (Zeroth Law statement) | Section 1 |
| PIPE Reviewer, Day 1 | pp. 7–9, 15 (scale summary, $+273/+460$ rounding, $31\,{}^\circ\text{C}$ and $750\text{ R}$ examples) | Section 2 (Worked Example 1, board-rounding flag) |

---

[^third-law-note]: In Capote & Mandawe, Ch. 1A p. 5, the note *"The third body is usually a thermometer"* was printed beneath the Third Law of Thermodynamics; it belongs to the Zeroth Law and is placed here in Section 1 (logged in [[Capote and Mandawe - Corrections Register]]).
[^ligem-note]: Capote & Mandawe (Ch. 1A p. 1) lists $1\,{}^\circ\text{Ré} = 20\,{}^\circ\text{L}$, while *PIPE Day 1* (p. 7) lists "Ligem" with freezing $0\,{}^\circ\text{L}$ and boiling $4\,{}^\circ\text{L}$ (matching $80 / 20 = 4$). No independent metrological reference defines a "Ligem" scale.
[^board-rounding]: Exact definitions give $T_{\text{R}} = 1.8(t_{\text{C}} + 273.15) = 1.8\,t_{\text{C}} + 491.67 = t_{\text{F}} + 459.67$. Philippine reviewers round $273.15 \to 273$ and $459.67 \to 460$, which shifts $T_{\text{R}}$ by $+0.60\text{ R}$ ($+0.33\text{ K}$) whenever the conversion passes through ${}^\circ\text{C}$ and ${}^\circ\text{F}$.
[^redef-2019]: Çengel 8e (2015) uses the 1954–2018 definition of the kelvin ($1/273.16$ of the triple-point temperature of water). Note for modern context: in May 2019 the 26th CGPM redefined the kelvin in terms of a fixed numerical value of the Boltzmann constant ($k_B = 1.380649 \times 10^{-23}\text{ J/K}$); the triple point of water remains $273.16\text{ K}$ within experimental uncertainty, and ITS-90 remains the active practical calibration scale.
[^reaumur-notation]: Capote & Mandawe (Ch. 1A p. 1) printed $1\,{}^\circ\text{Re} = \frac{4}{5}\,{}^\circ\text{C}$, which mixed reading and interval notation. The corrected forms are $t_{\text{Ré}} = \frac{4}{5}\,t_{\text{C}}$ for readings and $1\text{ Ré}^\circ = \frac{5}{4}\text{ C}^\circ$ for intervals (logged in [[Capote and Mandawe - Corrections Register]]).
