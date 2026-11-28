---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic: ["SI & English units", "Conversions"]
concepts: ["Thermal expansion", "Calorimetry", "Heat transfer", "Kinetic theory of gases", "Laws of thermodynamics"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Ch. 15 pp. 403-418"
  - "ES CONSTANTS & CONVERSIONS.pdf, pp. 18-21, 24, 32, 35"
  - "Conversions.pdf, p. 2"
  - "Lesson 14 Physics Reviewer Deck, slides 2, 6, 15-16, 23-25, 37-38, 48-51, 58-59, 103, 107, 150-156"
tags:
  - reading-pack
  - physics-1
  - mesl
  - thermodynamics
  - heat-transfer
  - kinetic-theory
---

# Heat, Kinetic Theory, and Thermodynamics (Physics Level)

> [!abstract] Overview
> - **Section 1** establishes the Zeroth Law, temperature scales and intervals, gauge versus absolute pressure, linear/area/volume thermal expansion (including holes and apparent liquid overflow), and thermal stress.
> - **Section 2** covers sensible and latent heat, calorimetry energy balances with phase-change traps, and the phase diagram of water (triple point and critical point).
> - **Section 3** develops the physics-level heat transfer mechanisms: Fourier conduction and series thermal resistance networks, Newton's law of cooling, and Stefan-Boltzmann thermal radiation.
> - **Section 4** links macroscopic ideal gas laws (Boyle, Charles, Gay-Lussac, Dalton, Avogadro) to microscopic kinetic theory: molecular pressure, $K_{\text{avg}}$, $v_{\text{rms}}$, Maxwell-Boltzmann speed distributions, equipartition of energy, and mean free path.
> - **Section 5** covers the First, Second, and Third Laws of Thermodynamics, quasi-static ideal-gas processes, heat engines, refrigerators, heat pumps, the Carnot limits, and entropy changes.
> - **Section 6** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote and Mandawe *Engineering Sciences Formulas* (Ch. 15, pp. 403–418), `ES CONSTANTS & CONVERSIONS.pdf` (`ES Constants`, pp. 18–21, 24, 32, 35), `Conversions.pdf` (p. 2), and Lesson 14 Physics Reviewer Deck (`Lesson 14`, slides 2, 6, 15–16, 23–25, 37–38, 48–51, 58–59, 103, 107, 150–156).

**How to read this pack.** Sections 1 through 3 treat macroscopic thermal properties and heat flow, while Sections 4 and 5 build molecular kinetic theory and the thermodynamic laws. Work through the nine worked examples sequentially to master sign conventions and unit checks before drilling the **Board-Exam Solving Guide (Under 3 Minutes)**.

**Assumed background.** [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]] and [[M2B.1 Units, Dimensions, Conversions, and Measurement]] supply unit chains and mechanical energy foundations; hydrostatics and fluid pressure continue in [[M2B.6 Fluid Mechanics (Physics Level)]]; engineering property tables and vapor power cycles continue in [[P1.0 Course Overview|Thermodynamics 1]]; multi-mode heat exchangers continue in [[P3A.1 Conduction, Convection, Radiation and Heat Exchangers]]; and thermochemical sign conventions are compared in [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]].

---

## 1. Temperature, thermal expansion, and thermal stress

Thermal equilibrium governs every temperature measurement. Two bodies placed in thermal contact exchange energy until their macroscopic properties stop changing; at that point they share the same **temperature**.

> [!info] Zeroth Law of Thermodynamics
> **The Zeroth Law of Thermodynamics** states that if body $A$ and body $B$ are each in thermal equilibrium with a third body $C$ (the thermometer), then $A$ and $B$ are in thermal equilibrium with each other.
>
> This transitive property establishes temperature as a well-defined scalar state variable and justifies calibrating thermometers against fixed reference points.
>
> *(Capote & Mandawe, p. 412)*

### 1.1 Temperature scales, intervals, and pressure datums

Four temperature scales appear on Philippine ME board exams: two relative scales (**Celsius** ${}^\circ\text{C}$ and **Fahrenheit** ${}^\circ\text{F}$) and two absolute scales (**Kelvin** $\text{K}$ and **Rankine** ${}^\circ\text{R}$), where **absolute zero** is the lower thermodynamic limit at which classical molecular translational motion ceases (quantum zero-point energy remains). *(Capote & Mandawe, pp. 403–404; Lesson 14, slides 48–51)*[^centigrade-kelvin]

| Scale | Ice Point ($1\ \text{atm}$) | Steam Point ($1\ \text{atm}$) | Absolute Zero | Point Conversion | Interval Equivalence |
|---|---|---|---|---|---|
| **Celsius** (${}^\circ\text{C}$) | $0{}^\circ\text{C}$ | $100{}^\circ\text{C}$ | $-273.15{}^\circ\text{C}$ | $t_{\text{C}} = \frac{5}{9}(t_{\text{F}} - 32)$ | $1\ {}^\circ\text{C} = 1\ \text{K}$ |
| **Kelvin** ($\text{K}$) | $273.15\ \text{K}$ | $373.15\ \text{K}$ | $0\ \text{K}$ | $T_{\text{K}} = t_{\text{C}} + 273.15$ | $\Delta T_{\text{K}} = \Delta t_{\text{C}}$ |
| **Fahrenheit** (${}^\circ\text{F}$) | $32{}^\circ\text{F}$ | $212{}^\circ\text{F}$ | $-459.67{}^\circ\text{F}$ | $t_{\text{F}} = \frac{9}{5}t_{\text{C}} + 32$ | $1\ {}^\circ\text{F} = \frac{5}{9}\ {}^\circ\text{C}$ |
| **Rankine** (${}^\circ\text{R}$) | $491.67{}^\circ\text{R}$ | $671.67{}^\circ\text{R}$ | $0{}^\circ\text{R}$ | $T_{\text{R}} = t_{\text{F}} + 459.67$ | $\Delta T_{\text{R}} = \Delta t_{\text{F}}$ |

*(Capote & Mandawe, pp. 403–404; Conversions.pdf, p. 2; Lesson 14, slides 48–51)*[^offset-rounding]

> [!tip] Quick fact
> Celsius and Fahrenheit read the exact same numerical value at $-40{}^\circ\text{C} = -40{}^\circ\text{F}$. For a **temperature interval** ($\Delta T$), never add or subtract $32$ or $273.15$: $\Delta T_{\text{F}} = \frac{9}{5}\Delta T_{\text{C}}$ and $\Delta T_{\text{K}} = \Delta T_{\text{C}}$. *(Capote & Mandawe, p. 404; Lesson 14, slide 49)*

Thermodynamic state equations also require **absolute pressure** ($P_{\text{abs}}$), measured above a perfect vacuum ($P_{\text{abs}} = 0$), rather than **gauge pressure** ($P_{\text{gauge}}$), which reads relative to local atmospheric pressure ($P_{\text{atm}} = 101.325\ \text{kPa} = 14.696\ \text{psi} = 760\ \text{mm Hg}$ at sea level):

$$P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}} = P_{\text{atm}} - P_{\text{vac}}$$

*(Capote & Mandawe, pp. 405–406; ES Constants, p. 12; Lesson 14, slides 52–57)*[^capote-vacuum]

### 1.2 Linear, area, and volume thermal expansion

As temperature rises, asymmetric anharmonic vibrations increase the mean interatomic spacing in solids and liquids. Over modest temperature ranges, fractional expansion is linear in $\Delta T$.

> [!info] Coefficient of linear thermal expansion ($\alpha$)
> **Linear thermal expansion** is the fractional change in any linear dimension per unit temperature rise:
> $$\Delta L = \alpha L_0 \Delta T, \qquad L = L_0(1 + \alpha \Delta T)$$
>
> For an **isotropic solid**, every linear dimension—including diameters of drilled holes, inner radii of rings, and cavity widths—expands by the same factor $(1 + \alpha \Delta T)$, as if the missing material were still solid.
>
> Units: $1/{}^\circ\text{C} = 1/\text{K}$ (or $1/{}^\circ\text{F} = 1/{}^\circ\text{R}$, where $\alpha_{\text{F}} = \frac{5}{9}\alpha_{\text{C}}$).
>
> Example: For structural steel, $\alpha = 11.7 \times 10^{-6}\ /{}^\circ\text{C} = 6.5 \times 10^{-6}\ /{}^\circ\text{F}$.
>
> *(ES Constants, p. 32)*[^alpha-label]

Expanding a rectangular plate of area $A_0 = L_0 W_0$ or a block of volume $V_0 = L_0 W_0 H_0$ and dropping higher-order $(\alpha \Delta T)^2$ and $(\alpha \Delta T)^3$ terms yields the area and volume expansion coefficients for isotropic solids:

$$\Delta A = \beta A_0 \Delta T \quad (\beta \approx 2\alpha), \qquad \Delta V = \gamma V_0 \Delta T \quad (\gamma \approx 3\alpha)$$

When a liquid of volumetric expansion coefficient $\beta_{\text{liq}}$ fills a solid vessel of linear coefficient $\alpha_{\text{vessel}}$ to the brim, both the liquid and the vessel cavity expand upon heating. The **apparent overflow** equals the difference:

$$\Delta V_{\text{app}} = \left(\beta_{\text{liq}} - 3\alpha_{\text{vessel}}\right) V_0 \Delta T$$

Water exhibits a critical **anomalous expansion** between $0{}^\circ\text{C}$ and $4{}^\circ\text{C}$: open hydrogen-bonded ice crystals break down upon melting, so liquid water contracts upon warming from $0{}^\circ\text{C}$ to $4{}^\circ\text{C}$ and reaches its **maximum density** ($\rho_{\max} = 1{,}000\ \text{kg/m}^3$) at $4{}^\circ\text{C}$. *(Lesson 14, slide 50)*

![[phys1-8-01-thermal-expansion-stress.png|480]]
*Thermal expansion of plates with circular holes and liquid-in-vessel overflow (left) alongside constrained thermal stress and bimetallic bending toward the lower-$\alpha$ metal (right).*

### 1.3 Bimetallic strips and thermal stress

Bonding two metals with different linear expansion coefficients ($\alpha_1 > \alpha_2$) forms a **bimetallic strip**. When heated ($\Delta T > 0$), layer 1 lengthens more than layer 2, forcing the strip to curve toward the **lower-$\alpha$ metal**; when cooled, it curves toward the higher-$\alpha$ metal.

If a straight rod of Young's modulus $E$ is prevented from expanding or contracting by rigid supports, the suppressed thermal strain $\varepsilon_{\text{th}} = \alpha \Delta T$ produces an internal axial **thermal stress**:

$$\sigma_{\text{th}} = E \alpha \Delta T, \qquad F_{\text{th}} = \sigma_{\text{th}} A = E A \alpha \Delta T$$

Heating a constrained bar creates **compression**; cooling creates **tension**. If an initial expansion gap $\delta_{\text{gap}} < \alpha L_0 \Delta T$ is left before the bar contacts the stop, only the unaccommodated expansion induces stress:

$$\sigma = E \left(\alpha \Delta T - \frac{\delta_{\text{gap}}}{L_0}\right)$$

> [!tip] Quick fact
> Thermal stress $\sigma_{\text{th}} = E \alpha \Delta T$ is completely **independent of the rod's length $L_0$ and cross-sectional area $A$**; only the axial **force** $F_{\text{th}} = \sigma_{\text{th}} A$ depends on $A$.

> [!example] Worked Example 1. Hole Expansion and Liquid-in-Vessel Overflow
> *(Board-format example on isotropic area expansion and apparent liquid expansion)*
>
> (a) A brass plate ($\alpha_{\text{brass}} = 19.0 \times 10^{-6}\ /{}^\circ\text{C}$) has a circular hole of diameter $D_0 = 40.000\ \text{mm}$ at $20.0{}^\circ\text{C}$. Find the hole diameter and hole area change when heated to $180.0{}^\circ\text{C}$.
> (b) A $500\ \text{cm}^3$ Pyrex glass flask ($\alpha_{\text{glass}} = 3.2 \times 10^{-6}\ /{}^\circ\text{C}$) is filled to the brim with mercury ($\beta_{\text{Hg}} = 1.82 \times 10^{-4}\ /{}^\circ\text{C}$) at $20.0{}^\circ\text{C}$. How much mercury overflows if the system is heated to $95.0{}^\circ\text{C}$?
>
> **Basis.** Isotropic linear expansion applies to the hole as if it were solid brass; constant $\alpha$ and $\beta$ over the stated temperature ranges.
>
> **Step 1 (Part a): Compute temperature change and hole diameter growth.**
> $$\Delta T = 180.0{}^\circ\text{C} - 20.0{}^\circ\text{C} = 160.0{}^\circ\text{C}$$
> $$\Delta D = \alpha_{\text{brass}} D_0 \Delta T = (19.0 \times 10^{-6}\ /{}^\circ\text{C})(40.000\ \text{mm})(160.0{}^\circ\text{C}) = 0.1216\ \text{mm}$$
> $$D_f = 40.000\ \text{mm} + 0.1216\ \text{mm} = 40.1216\ \text{mm}$$
>
> **Step 2 (Part a): Compute hole area increase using $\beta = 2\alpha$.**
> $$A_0 = \frac{\pi D_0^2}{4} = \frac{\pi (40.000\ \text{mm})^2}{4} = 1{,}256.64\ \text{mm}^2$$
> $$\Delta A = 2 \alpha_{\text{brass}} A_0 \Delta T = 2(19.0 \times 10^{-6}\ /{}^\circ\text{C})(1{,}256.64\ \text{mm}^2)(160.0{}^\circ\text{C}) = 7.640\ \text{mm}^2$$
>
> **Step 3 (Part b): Compute apparent volume expansion coefficient and overflow.**
> $$\beta_{\text{glass}} = 3\alpha_{\text{glass}} = 3(3.2 \times 10^{-6}\ /{}^\circ\text{C}) = 9.60 \times 10^{-6}\ /{}^\circ\text{C}$$
> $$\beta_{\text{app}} = \beta_{\text{Hg}} - \beta_{\text{glass}} = 1.82 \times 10^{-4} - 9.60 \times 10^{-6} = 1.724 \times 10^{-4}\ /{}^\circ\text{C}$$
> $$\Delta V_{\text{app}} = \beta_{\text{app}} V_0 \Delta T = (1.724 \times 10^{-4}\ /{}^\circ\text{C})(500\ \text{cm}^3)(95.0 - 20.0{}^\circ\text{C}) = 6.465\ \text{cm}^3$$
>
> > [!success] Answer
> > (a) $D_f = 40.1216\ \text{mm}$, $\Delta A = 7.640\ \text{mm}^2$ (expanded outward, not shrunk); (b) $\Delta V_{\text{app}} = 6.47\ \text{cm}^3$ of mercury overflows.

> [!example] Worked Example 2. Thermal Stress in a Steel Rail with an Expansion Gap
> *(Board-format example using `ES Constants` steel properties, pp. 30, 32)*
>
> A $12.0\ \text{m}$ steel rail ($A = 60\ \text{cm}^2 = 6.0 \times 10^{-3}\ \text{m}^2$, $E = 207\ \text{GPa}$, $\alpha = 11.7 \times 10^{-6}\ /{}^\circ\text{C}$) is laid at $15.0{}^\circ\text{C}$ and heats up to $45.0{}^\circ\text{C}$.
> (a) Express the temperature rise in ${}^\circ\text{F}$ and find the free thermal expansion $\Delta L_{\text{free}}$.
> (b) Find the compressive stress if the rail is completely restrained.
> (c) Find the compressive stress and axial force if a $2.0\ \text{mm}$ expansion gap is provided between rails.
>
> **Basis.** $E = 207 \times 10^9\ \text{Pa}$ and $\alpha = 11.7 \times 10^{-6}\ /{}^\circ\text{C}$ from `ES Constants` pp. 30, 32; elastic Hookean behavior.
>
> **Step 1: Temperature interval and free expansion.**
> $$\Delta T_{\text{C}} = 45.0{}^\circ\text{C} - 15.0{}^\circ\text{C} = 30.0{}^\circ\text{C}, \qquad \Delta T_{\text{F}} = \frac{9}{5}(30.0{}^\circ\text{C}) = 54.0{}^\circ\text{F}$$
> $$\Delta L_{\text{free}} = \alpha L_0 \Delta T_{\text{C}} = (11.7 \times 10^{-6}\ /{}^\circ\text{C})(12.0\ \text{m})(30.0{}^\circ\text{C}) = 4.212 \times 10^{-3}\ \text{m} = 4.212\ \text{mm}$$
>
> **Step 2: Fully restrained thermal stress.**
> $$\sigma_{\text{full}} = E \alpha \Delta T_{\text{C}} = (207 \times 10^9\ \text{Pa})(11.7 \times 10^{-6}\ /{}^\circ\text{C})(30.0{}^\circ\text{C}) = 72.657 \times 10^6\ \text{Pa} = 72.66\ \text{MPa}$$
>
> **Step 3: Stress and force with a $2.0\ \text{mm}$ expansion gap.**
> $$\varepsilon_{\text{net}} = \frac{\Delta L_{\text{free}} - \delta_{\text{gap}}}{L_0} = \frac{4.212\ \text{mm} - 2.000\ \text{mm}}{12{,}000\ \text{mm}} = 1.8433 \times 10^{-4}$$
> $$\sigma_{\text{gap}} = E \varepsilon_{\text{net}} = (207 \times 10^9\ \text{Pa})(1.8433 \times 10^{-4}) = 38.157\ \text{MPa}$$
> $$F_{\text{gap}} = \sigma_{\text{gap}} A = (38.157 \times 10^6\ \text{N/m}^2)(6.0 \times 10^{-3}\ \text{m}^2) = 228{,}942\ \text{N} = 228.9\ \text{kN}$$
>
> > [!success] Answer
> > (a) $\Delta T = 54.0{}^\circ\text{F}$, $\Delta L_{\text{free}} = 4.212\ \text{mm}$; (b) $\sigma_{\text{full}} = 72.66\ \text{MPa}$ (compression); (c) $\sigma_{\text{gap}} = 38.16\ \text{MPa}$, $F_{\text{gap}} = 228.9\ \text{kN}$.

---

## 2. Heat, calorimetry, and phase changes

**Heat** ($Q$) is energy in transit across a system boundary driven solely by a temperature difference. Unlike **internal energy** ($U$)—which is the microscopic kinetic and potential energy stored inside a body—heat is never "stored" in a substance; it is a boundary transfer quantity. *(Capote & Mandawe, pp. 408–409; Lesson 14, slides 103, 107)*

The historical thermal units match mechanical energy through the **mechanical equivalent of heat**:
- $1\ \text{cal} = 4.187\ \text{J}$ (amount of heat to raise $1\ \text{g}$ of water by $1{}^\circ\text{C}$). *(Conversions.pdf, p. 1; Lesson 14, slide 151)*
- $1\ \text{Btu} = 778\ \text{ft}\cdot\text{lbf} = 1.055\ \text{kJ} = 252\ \text{cal}$ (heat to raise $1\ \text{lbm}$ of water by $1{}^\circ\text{F}$). *(ES Constants, p. 9; Lesson 14, slides 25, 150)*[^latent-units]

### 2.1 Sensible heat, latent heat, and calorimetry

> [!info] Sensible heat vs. latent heat
> **Sensible heat** ($Q_s$) changes a body's temperature without changing its phase:
> $$Q_s = m c \Delta T$$
> where $c$ is the **specific heat capacity** (heat per unit mass per degree temperature change, $\text{kJ}/(\text{kg}\cdot\text{K})$ or $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$).
>
> **Latent heat** ($Q_L$) changes a substance's phase at constant temperature and pressure:
> $$Q_L = \pm m L$$
> where $L_f$ is the **latent heat of fusion** (solid $\leftrightarrow$ liquid) and $L_v$ is the **latent heat of vaporization** (liquid $\leftrightarrow$ vapor). Heat entering (melting, boiling) is positive ($+mL$); heat leaving (freezing, condensing) is negative ($-mL$).
>
> *(Capote & Mandawe, pp. 408–409; Lesson 14, slides 2, 6, 15, 152–156)*

| Substance / Property | SI Value | English Value | CGS / Metric Value |
|---|---|---|---|
| **Water (liquid)** $c_w$ | $4.187\ \text{kJ}/(\text{kg}\cdot\text{K})$ | $1.0\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ | $1.0\ \text{cal}/(\text{g}\cdot{}^\circ\text{C})$ |
| **Ice** $c_{\text{ice}}$ | $2.094\ \text{kJ}/(\text{kg}\cdot\text{K})$ | $0.5\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ | $0.5\ \text{cal}/(\text{g}\cdot{}^\circ\text{C})$ |
| **Air** ($c_p$ / $c_v$) | $1.005$ / $0.718\ \text{kJ}/(\text{kg}\cdot\text{K})$ | $0.24$ / $0.1714\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ | $k = 1.40$ |
| **Latent heat of fusion (ice)** $L_f$ | $335\ \text{kJ/kg}$ ($334$ in Capote) | $144\ \text{Btu/lbm}$ | $80\ \text{cal/g}$ |
| **Latent heat of vaporization (water)** $L_v$ | $2{,}257\ \text{kJ/kg}$ | $970\ \text{Btu/lbm}$ | $540\ \text{cal/g}$ |

*(ES Constants, pp. 18, 20; Conversions.pdf, p. 2; Capote & Mandawe, pp. 408–409)*[^latent-units]

In an isolated **calorimeter**, conservation of energy requires the algebraic sum of all heat transfers inside the vessel to vanish:

$$\sum_i Q_i = 0 \qquad \Longleftrightarrow \qquad Q_{\text{gained}} = Q_{\text{lost}}$$

When ice and warm water are mixed, **never assume all the ice melts** in one equation. First check whether the maximum heat available when the warm water and calorimeter cool to $0{}^\circ\text{C}$ exceeds the heat needed to warm the ice to $0{}^\circ\text{C}$ plus melt all of it. If it falls short, the final equilibrium temperature stays at $0{}^\circ\text{C}$ with a water-ice mixture; if the available heat is even smaller than warming the ice to $0{}^\circ\text{C}$, the water partially or completely freezes below $0{}^\circ\text{C}$. *(Lesson 14, slide 37)*

> [!tip] Quick fact
> Dropping $1\ \text{g}$ of ice at $0{}^\circ\text{C}$ into a huge tank of water at $0{}^\circ\text{C}$ with no heat loss causes **no phase change**: both are at thermal equilibrium ($T_{\text{ice}} = T_{\text{water}} = 0{}^\circ\text{C}$), so zero heat flows and the ice mass stays unchanged. *(Lesson 14, slide 37)*

### 2.2 Heating curve and phase diagram of water

Plotting temperature $T$ against cumulative heat added $q$ at $1\ \text{atm}$ highlights why latent plateaus dominate thermal budgets: vaporizing $1\ \text{kg}$ of water at $100{}^\circ\text{C}$ absorbs $2{,}257\ \text{kJ/kg}$—nearly **$5.4$ times** as much energy as heating liquid water all the way from $0{}^\circ\text{C}$ to $100{}^\circ\text{C}$ ($418.7\ \text{kJ/kg}$).

On the $P\text{–}T$ phase diagram of water, three equilibrium curves meet at two landmark board points:

> [!info] Triple point and critical point of water
> **Triple point of water:** The unique thermodynamic state where solid ice, liquid water, and water vapor coexist in equilibrium:
> $$T_{\text{tp}} = 0.01{}^\circ\text{C} = 273.16\ \text{K}, \qquad P_{\text{tp}} = 0.6113\ \text{kPa}$$
>
> **Critical point of water:** The endpoint of the liquid-vapor saturation curve above which distinct liquid and vapor phases no longer exist (supercritical fluid):
> $$T_{\text{cr}} = 373.95{}^\circ\text{C} = 647.1\ \text{K}, \qquad P_{\text{cr}} = 22.064\ \text{MPa}$$
>
> *(ES Constants, p. 21; IAPWS-IF97)*[^critical-temp]

Unlike most substances, water's solid-liquid fusion curve has a **negative slope** ($dP/dT < 0$) because ice ($\rho \approx 917\ \text{kg/m}^3$) is less dense than liquid water ($\rho \approx 1{,}000\ \text{kg/m}^3$). Raising pressure on ice near $0{}^\circ\text{C}$ lowers its melting point (pressure melting).

![[phys1-8-02-heating-curve-phase-diagram.png|480]]
*Heating curve of $1\ \text{kg}\ \text{H}_2\text{O}$ at $1\ \text{atm}$ showing sensible slopes and latent plateaus (left), and the $P\text{–}T$ phase diagram of water with negative fusion slope, triple point, and critical point (right).*

> [!example] Worked Example 3. Calorimetry Mixture with Partial-Melting Check
> *(Board-format calorimetry example using `ES Constants` pp. 18, 20)*
>
> An insulated aluminum calorimeter of mass $m_{\text{Al}} = 0.250\ \text{kg}$ ($c_{\text{Al}} = 0.900\ \text{kJ}/(\text{kg}\cdot\text{K})$) holds $m_w = 0.600\ \text{kg}$ of liquid water at $25.0{}^\circ\text{C}$. An ice block of mass $m_{\text{ice}} = 0.220\ \text{kg}$ at $-15.0{}^\circ\text{C}$ is dropped in. Find the final equilibrium temperature and the masses of liquid water and ice remaining.
>
> **Basis.** Insulated vessel ($Q_{\text{loss}} = 0$); $c_w = 4.187\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_{\text{ice}} = 2.094\ \text{kJ}/(\text{kg}\cdot\text{K})$, $L_f = 335\ \text{kJ/kg}$ (`ES Constants`, pp. 18, 20).
>
> **Step 1: Compute heat required to warm the ice to $0{}^\circ\text{C}$ and melt all of it.**
> $$Q_{\text{warm ice}} = m_{\text{ice}} c_{\text{ice}} (0 - (-15.0{}^\circ\text{C})) = (0.220\ \text{kg})(2.094\ \text{kJ}/(\text{kg}\cdot\text{K}))(15.0\ \text{K}) = 6.910\ \text{kJ}$$
> $$Q_{\text{melt all}} = m_{\text{ice}} L_f = (0.220\ \text{kg})(335\ \text{kJ/kg}) = 73.700\ \text{kJ}$$
> $$Q_{\text{needed, total}} = 6.910 + 73.700 = 80.610\ \text{kJ}$$
>
> **Step 2: Compute maximum heat available as water and calorimeter cool to $0{}^\circ\text{C}$.**
> $$Q_{\text{avail}} = (m_w c_w + m_{\text{Al}} c_{\text{Al}})(25.0{}^\circ\text{C} - 0{}^\circ\text{C})$$
> $$Q_{\text{avail}} = \left[(0.600)(4.187) + (0.250)(0.900)\right](25.0) = (2.5122 + 0.2250)(25.0) = 68.430\ \text{kJ}$$
>
> **Step 3: Compare budgets and solve for melted ice mass at $0{}^\circ\text{C}$.**
> Because $Q_{\text{warm ice}} < Q_{\text{avail}} < Q_{\text{needed, total}}$ ($6.910 < 68.430 < 80.610\ \text{kJ}$), the warm water cools completely to $0{}^\circ\text{C}$ and melts only a fraction $m_{\text{melted}}$ of the ice. Setting $T_f = 0{}^\circ\text{C}$:
> $$m_{\text{melted}} = \frac{Q_{\text{avail}} - Q_{\text{warm ice}}}{L_f} = \frac{68.430\ \text{kJ} - 6.910\ \text{kJ}}{335\ \text{kJ/kg}} = 0.1836\ \text{kg}$$
> $$m_{\text{ice, rem}} = 0.220 - 0.1836 = 0.0364\ \text{kg}, \qquad m_{\text{liq, final}} = 0.600 + 0.1836 = 0.7836\ \text{kg}$$
>
> > [!success] Answer
> > $T_f = 0.0{}^\circ\text{C}$, with $0.784\ \text{kg}$ of liquid water and $0.0364\ \text{kg}$ ($36.4\ \text{g}$) of ice remaining.

---

## 3. Heat transfer mechanisms (physics level)

Heat flows spontaneously from higher to lower temperature through three distinct physical mechanisms. Full multi-dimensional heat exchangers and correlations are covered in [[P3A.1 Conduction, Convection, Radiation and Heat Exchangers]]; here we establish the three governing rate laws used on physics-level board problems.

### 3.1 Conduction and thermal resistance networks

> [!info] Fourier's Law of Heat Conduction
> **Conduction** is energy transfer from more energetic particles to adjacent less energetic particles by molecular collisions and free-electron motion without bulk fluid displacement. For steady one-dimensional conduction across a plane slab of area $A$, thickness $L$, and thermal conductivity $k$:
> $$\dot{Q}_{\text{cond}} = \frac{Q}{t} = \frac{k A (T_1 - T_2)}{L} = \frac{\Delta T}{R_{\text{cond}}}, \qquad R_{\text{cond}} = \frac{L}{k A}$$
>
> Units: $\dot{Q}$ in $\text{W}$ ($\text{J/s}$) or $\text{Btu/h}$; $k$ in $\text{W}/(\text{m}\cdot\text{K})$ or $\text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F})$; $R_{\text{cond}}$ in $\text{K/W}$.
>
> Conversion (`ES Constants`, p. 24): $1\ \text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F}) = 1.7307\ \text{W}/(\text{m}\cdot\text{K})$ (board tables round to $1.73$).

Analogous to Ohm's law ($\Delta V = I R$), temperature difference $\Delta T$ is the driving potential and heat transfer rate $\dot{Q}$ is the current. For layers stacked in **series**, resistances add directly:

$$R_{\text{tot}} = R_1 + R_2 + \dots + R_n = \frac{1}{h_1 A} + \sum_{i=1}^n \frac{L_i}{k_i A} + \frac{1}{h_2 A}, \qquad \dot{Q} = \frac{T_{\infty,1} - T_{\infty,2}}{R_{\text{tot}}} = U A \Delta T$$

where $U = 1 / (R_{\text{tot}} A)$ is the **overall heat transfer coefficient** ($\text{W}/(\text{m}^2\cdot\text{K})$). Once $\dot{Q}$ is known, any intermediate interface temperature follows from $\Delta T_i = \dot{Q} R_i$.

### 3.2 Convection: Newton's law of cooling

**Convection** transfers heat between a solid surface and an adjacent moving fluid by combining conduction at the boundary layer with bulk fluid circulation (natural buoyancy-driven flow or forced fan/pump flow). *(Lesson 14, slide 23)*

> [!info] Newton's Law of Cooling
> For a surface at temperature $T_s$ of area $A$ exposed to a fluid at bulk temperature $T_\infty$:
> $$\dot{Q}_{\text{conv}} = h A (T_s - T_\infty) = \frac{T_s - T_\infty}{R_{\text{conv}}}, \qquad R_{\text{conv}} = \frac{1}{h A}$$
> where $h$ is the **convection heat transfer coefficient** ($\text{W}/(\text{m}^2\cdot\text{K})$ or $\text{Btu}/(\text{h}\cdot\text{ft}^2\cdot{}^\circ\text{F})$).

### 3.3 Thermal radiation and the Stefan-Boltzmann Law

**Thermal radiation** transfers energy via electromagnetic waves emitted by matter at finite temperature; unlike conduction and convection, it **requires no intervening medium** and proceeds through a vacuum.

> [!info] Stefan-Boltzmann Law
> A **blackbody** ($\varepsilon = 1$) is an ideal emitter and absorber that radiates the maximum energy possible at absolute temperature $T$. A real gray surface of **emissivity** $\varepsilon$ ($0 < \varepsilon \le 1$) enclosed by large surroundings at $T_{\text{surr}}$ emits and exchanges net radiative power:
> $$P_{\text{emit}} = \varepsilon \sigma A T^4, \qquad P_{\text{net}} = \varepsilon \sigma A \left(T^4 - T_{\text{surr}}^4\right)$$
> where the **Stefan-Boltzmann constant** is:
> $$\sigma = 5.67 \times 10^{-8}\ \frac{\text{W}}{\text{m}^2\cdot\text{K}^4} = 0.1714 \times 10^{-8}\ \frac{\text{Btu}}{\text{h}\cdot\text{ft}^2\cdot{}^\circ\text{R}^4}$$
>
> *(ES Constants, p. 24)*

> [!tip] Quick fact
> In Stefan-Boltzmann calculations, **both $T$ and $T_{\text{surr}}$ must be in absolute units ($\text{K}$ or ${}^\circ\text{R}$)** before raising to the fourth power—never evaluate $(T_s - T_{\text{surr}})^4$, and never plug in ${}^\circ\text{C}$ or ${}^\circ\text{F}$. By contrast, conduction and convection use linear $\Delta T$, so ${}^\circ\text{C}$ differences equal $\text{K}$ differences.

![[phys1-8-03-heat-transfer-resistance.png|480]]
*Composite wall temperature profile and series thermal resistance circuit (left), and comparison of linear convection heat flux against $T^4$ radiation heat flux as surface temperature rises (right).*

> [!example] Worked Example 4. Composite Wall Conduction and Overall $U$
> *(Board-format thermal resistance network example)*
>
> A furnace room wall of area $A = 12.0\ \text{m}^2$ consists of $150\ \text{mm}$ brick ($k_1 = 0.72\ \text{W}/(\text{m}\cdot\text{K})$) on the hot outside, $80\ \text{mm}$ fiberglass insulation ($k_2 = 0.040\ \text{W}/(\text{m}\cdot\text{K})$), and $12\ \text{mm}$ gypsum board ($k_3 = 0.17\ \text{W}/(\text{m}\cdot\text{K})$) inside. Outside air is at $T_o = 38.0{}^\circ\text{C}$ ($h_o = 25.0\ \text{W}/(\text{m}^2\cdot\text{K})$) and inside air is at $T_i = 22.0{}^\circ\text{C}$ ($h_i = 8.5\ \text{W}/(\text{m}^2\cdot\text{K})$). Find:
> (a) the total thermal resistance $R_{\text{tot}}$ and overall coefficient $U$,
> (b) the steady heat transfer rate $\dot{Q}$ and brick-fiberglass interface temperature $T_{12}$, and
> (c) $k_2$ expressed in $\text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F})$.
>
> **Basis.** Steady 1-D series heat transfer; negligible contact resistance.
>
> **Step 1: Compute each resistance in series.**
> $$R_o = \frac{1}{h_o A} = \frac{1}{(25.0)(12.0)} = 0.00333\ \text{K/W}$$
> $$R_1 = \frac{L_1}{k_1 A} = \frac{0.150}{(0.72)(12.0)} = 0.01736\ \text{K/W}$$
> $$R_2 = \frac{L_2}{k_2 A} = \frac{0.080}{(0.040)(12.0)} = 0.16667\ \text{K/W}$$
> $$R_3 = \frac{L_3}{k_3 A} = \frac{0.012}{(0.17)(12.0)} = 0.00588\ \text{K/W}$$
> $$R_i = \frac{1}{h_i A} = \frac{1}{(8.5)(12.0)} = 0.00980\ \text{K/W}$$
> $$R_{\text{tot}} = 0.00333 + 0.01736 + 0.16667 + 0.00588 + 0.00980 = 0.20305\ \text{K/W}$$
> $$U = \frac{1}{R_{\text{tot}} A} = \frac{1}{(0.20305\ \text{K/W})(12.0\ \text{m}^2)} = 0.4104\ \text{W}/(\text{m}^2\cdot\text{K})$$
>
> **Step 2: Find steady heat transfer rate and interface temperature $T_{12}$.**
> $$\dot{Q} = \frac{T_o - T_i}{R_{\text{tot}}} = \frac{38.0{}^\circ\text{C} - 22.0{}^\circ\text{C}}{0.20305\ \text{K/W}} = 78.80\ \text{W}$$
> $$T_{12} = T_o - \dot{Q}(R_o + R_1) = 38.0 - (78.80)(0.00333 + 0.01736) = 36.37{}^\circ\text{C}$$
>
> **Step 3: Convert $k_2$ to English units (`ES Constants`, p. 24).**
> $$k_2 = \frac{0.040\ \text{W}/(\text{m}\cdot\text{K})}{1.73\ \frac{\text{W}/(\text{m}\cdot\text{K})}{\text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F})}} = 0.02312\ \text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F})$$
>
> > [!success] Answer
> > (a) $R_{\text{tot}} = 0.203\ \text{K/W}$, $U = 0.410\ \text{W}/(\text{m}^2\cdot\text{K})$; (b) $\dot{Q} = 78.8\ \text{W}$, $T_{12} = 36.37{}^\circ\text{C}$; (c) $k_2 = 0.0231\ \text{Btu}/(\text{h}\cdot\text{ft}\cdot{}^\circ\text{F})$.

> [!example] Worked Example 5. Combined Radiation and Convection from a Steam Pipe
> *(Board-format example using `ES Constants` p. 24)*
>
> An uninsulated horizontal steam pipe ($D = 0.100\ \text{m}$, $L = 4.0\ \text{m}$) has an outer surface temperature of $T_s = 180{}^\circ\text{C}$ and emissivity $\varepsilon = 0.80$ in a room whose air and walls are at $T_{\text{surr}} = 25{}^\circ\text{C}$. If the convection coefficient is $h = 12.0\ \text{W}/(\text{m}^2\cdot\text{K})$, compute the convective, radiative, and total heat loss rates.
>
> **Basis.** Gray diffuse surface in large surroundings; $\sigma = 5.67 \times 10^{-8}\ \text{W}/(\text{m}^2\cdot\text{K}^4)$ (`ES Constants`, p. 24).
>
> **Step 1: Compute surface area and convert temperatures to Kelvin.**
> $$A = \pi D L = \pi (0.100\ \text{m})(4.0\ \text{m}) = 1.2566\ \text{m}^2$$
> $$T_s = 180 + 273.15 = 453.15\ \text{K}, \qquad T_{\text{surr}} = 25 + 273.15 = 298.15\ \text{K}$$
>
> **Step 2: Compute convection and radiation heat losses separately.**
> $$\dot{Q}_{\text{conv}} = h A (T_s - T_{\text{surr}}) = (12.0)(1.2566)(180 - 25) = 2{,}337.3\ \text{W}$$
> $$\dot{Q}_{\text{rad}} = \varepsilon \sigma A \left(T_s^4 - T_{\text{surr}}^4\right) = (0.80)(5.67 \times 10^{-8})(1.2566)\left(453.15^4 - 298.15^4\right) = 1{,}953.1\ \text{W}$$
>
> **Step 3: Total heat loss rate.**
> $$\dot{Q}_{\text{total}} = 2{,}337.3 + 1{,}953.1 = 4{,}290.5\ \text{W} = 4.29\ \text{kW}$$
>
> > [!success] Answer
> > $\dot{Q}_{\text{conv}} = 2.34\ \text{kW}$, $\dot{Q}_{\text{rad}} = 1.95\ \text{kW}$ ($45.5\%$ of total), $\dot{Q}_{\text{total}} = 4.29\ \text{kW}$.

---

## 4. Kinetic theory of gases

### 4.1 Macroscopic ideal gas laws

An **ideal (perfect) gas** consists of point-like molecules undergoing elastic collisions with negligible intermolecular forces between collisions. Real gases follow the ideal gas laws closely at low pressure and high temperature relative to their critical state. *(Capote & Mandawe, pp. 412–416)*

| Law | Constant Parameter(s) | Governing Relation | Source / Scope Note |
|---|---|---|---|
| **Boyle's Law** | $T, m$ | $P_1 V_1 = P_2 V_2$ | Isothermal confined gas *(Capote p. 414; Lesson 14, slide 59)* |
| **Charles' Law** | $P, m$ | $\dfrac{V_1}{T_1} = \dfrac{V_2}{T_2}$ | Isobaric confined gas *(Capote p. 414; Lesson 14, slide 58)* |
| **Gay-Lussac's Law** | $V, m$ | $\dfrac{P_1}{T_1} = \dfrac{P_2}{T_2}$ | Isochoric confined gas (Capote calls this Charles' Law)[^capote-gas-errors] |
| **Combined Gas Law** | $m$ | $\dfrac{P_1 V_1}{T_1} = \dfrac{P_2 V_2}{T_2}$ | Fixed mass, all three vary *(Capote p. 415)* |
| **Dalton's Law** | $T, V$ | $P_{\text{tot}} = \sum_i P_i$ | Non-reacting gas mixture *(Capote p. 415)* |
| **Avogadro's Law** | $T, P, V$ | $n_1 = n_2 \implies \dfrac{m_1}{m_2} = \dfrac{M_1}{M_2}$ | $R_1/R_2 = M_2/M_1$ (inverse!)[^capote-gas-errors] |

Combining the empirical laws gives the **Ideal Gas Equation of State** in molar, molecular, and mass forms:

$$P V = n R_u T = N k_B T = m R T, \qquad R = \frac{R_u}{M}$$

where:
- $R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K}) = 8.314\ \text{J}/(\text{mol}\cdot\text{K}) = 1{,}545\ \text{ft}\cdot\text{lbf}/(\text{lbmol}\cdot{}^\circ\text{R}) = 1.986\ \text{Btu}/(\text{lbmol}\cdot{}^\circ\text{R})$ is the **universal gas constant**. *(ES Constants, p. 18; Capote & Mandawe, p. 413)*[^capote-gas-errors]
- $k_B = R_u / N_A = 1.3806 \times 10^{-23}\ \text{J/K}$ is the **Boltzmann constant** ($N_A = 6.022 \times 10^{23}\ \text{molecules/mol}$).
- $R$ is the **specific gas constant** for the substance ($R_{\text{air}} = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K}) = 53.34\ \text{ft}\cdot\text{lbf}/(\text{lbm}\cdot{}^\circ\text{R})$). *(ES Constants, p. 18; Capote & Mandawe, p. 413)*[^capote-gas-errors]

### 4.2 Molecular pressure, kinetic temperature, and speeds

Consider $N$ molecules of mass $m_0$ inside a rigid cube of side $L$ and volume $V = L^3$. Each elastic rebound of velocity component $v_x$ against a wall transfers momentum $2 m_0 v_x$ every $\Delta t = 2L / v_x$, so the average wall force per molecule is $m_0 v_x^2 / L$. Summing over all $N$ molecules and invoking isotropy ($\overline{v_x^2} = \overline{v_y^2} = \overline{v_z^2} = \frac{1}{3}v_{\text{rms}}^2$) gives the **kinetic pressure equation**:

$$P = \frac{1}{3}\frac{N m_0}{V} v_{\text{rms}}^2 = \frac{1}{3}\rho v_{\text{rms}}^2 = \frac{2}{3}\left(\frac{N}{V}\right) K_{\text{avg}}$$

Comparing $PV = \frac{2}{3} N K_{\text{avg}}$ with $PV = N k_B T$ reveals the microscopic meaning of temperature:

$$K_{\text{avg}} = \frac{1}{2} m_0 v_{\text{rms}}^2 = \frac{3}{2} k_B T, \qquad v_{\text{rms}} = \sqrt{\frac{3 k_B T}{m_0}} = \sqrt{\frac{3 R_u T}{M}} = \sqrt{3 R T}$$

> [!tip] Quick fact
> At a given absolute temperature $T$, **every ideal gas molecule has the exact same average translational kinetic energy** $\frac{3}{2}k_B T$ regardless of molecular mass—but lighter molecules move faster ($v_{\text{rms}} \propto 1/\sqrt{M}$). When computing $v_{\text{rms}}$ in $\text{m/s}$ from $R_u = 8.314\ \text{J}/(\text{mol}\cdot\text{K})$, convert $M$ to $\text{kg/mol}$ (for $\text{N}_2$, $M = 0.028\ \text{kg/mol}$, not $28$).

Because molecular speeds fluctuate randomly around the mean, the **Maxwell-Boltzmann speed distribution** defines three characteristic speeds at temperature $T$:

$$v_{\text{mp}} = \sqrt{\frac{2 R_u T}{M}}, \qquad v_{\text{avg}} = \sqrt{\frac{8 R_u T}{\pi M}}, \qquad v_{\text{rms}} = \sqrt{\frac{3 R_u T}{M}}$$

with fixed ordering $v_{\text{mp}} : v_{\text{avg}} : v_{\text{rms}} = 1 : 1.128 : 1.225$.

### 4.3 Equipartition of energy, specific heats, and mean free path

> [!info] Equipartition Theorem and Degrees of Freedom ($f$)
> **Equipartition of energy** states that at thermal equilibrium, each active quadratic degree of freedom contributes $\frac{1}{2} k_B T$ per molecule (or $\frac{1}{2} R_u T$ per mole) to internal energy:
> $$U = \frac{f}{2} n R_u T, \qquad C_v = \frac{f}{2} R_u, \qquad C_p = C_v + R_u = \frac{f+2}{2} R_u, \qquad \gamma = k = \frac{C_p}{C_v} = 1 + \frac{2}{f}$$
> - **Monatomic** ($\text{He, Ar, Ne}$, translation only): $f = 3 \implies C_v = \frac{3}{2}R_u,\ C_p = \frac{5}{2}R_u,\ \gamma = \frac{5}{3} \approx 1.667$.
> - **Diatomic / linear at $300\ \text{K}$** ($\text{N}_2, \text{O}_2$, air; $3$ trans + $2$ rot): $f = 5 \implies C_v = \frac{5}{2}R_u,\ C_p = \frac{7}{2}R_u,\ \gamma = \frac{7}{5} = 1.40$.
> - **Nonlinear polyatomic** ($\text{CH}_4, \text{H}_2\text{O}$ without vibration; $3$ trans + $3$ rot): $f = 6 \implies C_v = 3 R_u,\ C_p = 4 R_u,\ \gamma = \frac{4}{3} \approx 1.333$.
>
> *(Compare `ES Constants`, p. 19: $\text{He, Ar, Ne, Hg} = 1.666$; air, $\text{H}_2 = 1.40$; $\text{N}_2 = 1.399$; $\text{O}_2 = 1.395$; $\text{CO}_2 = 1.288$; $\text{CH}_4 = 1.321$.)*

In mass units, **Mayer's relation** and the specific-heat forms from `Capote & Mandawe` p. 413 follow directly:

$$c_p - c_v = R, \qquad \frac{c_p}{c_v} = k, \qquad c_v = \frac{R}{k - 1}, \qquad c_p = \frac{k R}{k - 1}$$

Between collisions, a molecule of effective hard-sphere diameter $d$ travels an average distance called the **mean free path** ($\lambda$) at collision frequency $Z$:

$$\lambda = \frac{1}{\sqrt{2}\,\pi d^2 (N/V)} = \frac{k_B T}{\sqrt{2}\,\pi d^2 P}, \qquad Z = \frac{v_{\text{avg}}}{\lambda}$$

![[phys1-8-04-maxwell-boltzmann-dof.png|480]]
*Maxwell-Boltzmann speed distribution for $\text{N}_2$ at $300\ \text{K}$ and $900\ \text{K}$ showing $v_{\text{mp}} < v_{\text{avg}} < v_{\text{rms}}$ (left), and equipartition $C_v/R_u$, $C_p/R_u$, and $\gamma$ for $f = 3, 5, 6$ (right).*

> [!example] Worked Example 6. Gas Mixture Partial Pressures, Kinetic Speeds, and Mean Free Path
> *(Board-format example contrasting Capote & Mandawe p. 413, 415)*
>
> A rigid $0.500\ \text{m}^3$ tank at $27.0{}^\circ\text{C}$ ($300.15\ \text{K}$) holds $1.20\ \text{kg}$ of $\text{O}_2$ ($M = 32.0\ \text{kg/kmol}$) and $1.40\ \text{kg}$ of $\text{N}_2$ ($M = 28.0\ \text{kg/kmol}$).
> (a) Compute the specific gas constants $R_{\text{O}_2}$ and $R_{\text{N}_2}$ and the total pressure using Dalton's Law.
> (b) Compute $v_{\text{mp}}$, $v_{\text{avg}}$, $v_{\text{rms}}$, and $K_{\text{avg}}$ for $\text{N}_2$ at $300.15\ \text{K}$.
> (c) Estimate the mean free path $\lambda$ using an effective collision diameter $d = 3.70 \times 10^{-10}\ \text{m}$ at $P_{\text{tot}}$.
>
> **Basis.** Ideal gas mixture; $R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})$ (`ES Constants`, p. 18), $k_B = 1.3806 \times 10^{-23}\ \text{J/K}$.
>
> **Step 1: Specific gas constants and mole counts.**
> $$R_{\text{O}_2} = \frac{8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})}{32.0\ \text{kg/kmol}} = 0.2598\ \text{kJ}/(\text{kg}\cdot\text{K})$$
> $$R_{\text{N}_2} = \frac{8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})}{28.0\ \text{kg/kmol}} = 0.2969\ \text{kJ}/(\text{kg}\cdot\text{K})$$
> $$n_{\text{O}_2} = \frac{1.20\ \text{kg}}{32.0\ \text{kg/kmol}} = 0.03750\ \text{kmol}, \qquad n_{\text{N}_2} = \frac{1.40\ \text{kg}}{28.0\ \text{kg/kmol}} = 0.05000\ \text{kmol}$$
>
> **Step 2: Partial pressures and Dalton's total pressure.**
> $$P_{\text{O}_2} = \frac{n_{\text{O}_2} R_u T}{V} = \frac{(0.03750)(8.314)(300.15)}{0.500} = 187.16\ \text{kPa}$$
> $$P_{\text{N}_2} = \frac{n_{\text{N}_2} R_u T}{V} = \frac{(0.05000)(8.314)(300.15)}{0.500} = 249.55\ \text{kPa}$$
> $$P_{\text{tot}} = 187.16 + 249.55 = 436.70\ \text{kPa}$$
>
> **Step 3: Characteristic speeds and translational kinetic energy for $\text{N}_2$ ($M = 0.028\ \text{kg/mol}$).**
> $$v_{\text{mp}} = \sqrt{\frac{2(8.314)(300.15)}{0.028}} = 422.2\ \text{m/s}, \qquad v_{\text{avg}} = \sqrt{\frac{8(8.314)(300.15)}{\pi(0.028)}} = 476.4\ \text{m/s}$$
> $$v_{\text{rms}} = \sqrt{\frac{3(8.314)(300.15)}{0.028}} = 517.1\ \text{m/s}$$
> $$K_{\text{avg}} = \frac{3}{2} k_B T = 1.5(1.3806 \times 10^{-23}\ \text{J/K})(300.15\ \text{K}) = 6.216 \times 10^{-21}\ \text{J}$$
>
> **Step 4: Mean free path at $P_{\text{tot}} = 436{,}703\ \text{Pa}$.**
> $$\lambda = \frac{k_B T}{\sqrt{2}\pi d^2 P_{\text{tot}}} = \frac{(1.3806 \times 10^{-23})(300.15)}{\sqrt{2}\pi (3.70 \times 10^{-10})^2 (436{,}703)} = 1.560 \times 10^{-8}\ \text{m} = 15.6\ \text{nm}$$
>
> > [!success] Answer
> > (a) $R_{\text{O}_2} = 0.2598\ \text{kJ}/(\text{kg}\cdot\text{K})$, $R_{\text{N}_2} = 0.2969\ \text{kJ}/(\text{kg}\cdot\text{K})$, $P_{\text{tot}} = 436.7\ \text{kPa}$; (b) $v_{\text{mp}} = 422.2\ \text{m/s}$, $v_{\text{avg}} = 476.4\ \text{m/s}$, $v_{\text{rms}} = 517.1\ \text{m/s}$, $K_{\text{avg}} = 6.22 \times 10^{-21}\ \text{J}$; (c) $\lambda = 15.6\ \text{nm}$.

---

## 5. Laws of thermodynamics (physics level)

### 5.1 Systems, work, internal energy, and the First Law

A **thermodynamic system** is the fixed quantity of matter (**closed / non-flow system**) or fixed region in space (**open / control-volume system**) separated from the **surroundings** by a boundary; an **isolated system** exchanges neither mass nor energy. A process is **quasi-static** when the system departs only infinitesimally from equilibrium at every instant, and **reversible** when both system and surroundings can be restored to their exact initial states without net trace. *(Capote & Mandawe, pp. 406, 417)*

For a quasi-static closed system, **boundary ($P\,dV$) work** equals the area under the $P\text{–}V$ process curve, whereas a steady-flow open device produces shaft work from $-\int V\,dP$:

$$W = \int_{V_1}^{V_2} P\,dV \quad (\text{closed, non-flow}), \qquad W_s = -\int_{P_1}^{P_2} V\,dP \quad (\text{open, steady-flow})$$

*(Capote & Mandawe, p. 407)*[^capote-work-enthalpy]

> [!info] First Law of Thermodynamics (Closed System)
> **The First Law of Thermodynamics** expresses conservation of energy: the change in a closed system's internal energy $\Delta U$ equals the net heat $Q$ transferred **into** the system minus the net work $W$ performed **by** the system:
> $$\Delta U = Q - W$$
> Over any complete **cyclic process**, the system returns to its initial state so $\Delta U_{\text{cycle}} = 0$ and $W_{\text{net}} = Q_{\text{net}}$.
>
> **Enthalpy** ($H$) is a composite state property defined as $H = U + PV$; during an internally reversible **constant-pressure** process with only boundary work, $\Delta H = Q_P$.
>
> *(Capote & Mandawe, pp. 409–410, 417)*[^capote-work-enthalpy]

> [!warning] Sign convention split: Physics / ME vs. Chemistry (IUPAC)
> Physics and Mechanical Engineering textbooks write $\Delta U = Q - W$ with $W > 0$ for work **done by** the gas ($W = \int P\,dV$, expansion positive). General Chemistry (IUPAC, see [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]]) writes $\Delta E = q + w$ with $w = -\int P\,dV > 0$ for work **done on** the system. Keep your sign rule explicit in every step.[^iupac-work]

### 5.2 Quasi-static processes of an ideal gas

For any ideal gas with constant specific heats, internal energy and enthalpy depend on temperature alone ($\Delta U = m c_v \Delta T$, $\Delta H = m c_p \Delta T$), even when $V$ or $P$ varies. *(Capote & Mandawe, pp. 416, 418)*

| Process | Constraint | $P\text{–}V\text{–}T$ Relation | Work $W = \int P\,dV$ | Heat $Q = \Delta U + W$ | $\Delta U$ |
|---|---|---|---|---|---|
| **Isochoric (Isometric)** | $V = C$ | $\dfrac{P_1}{T_1} = \dfrac{P_2}{T_2}$ | $0$ | $m c_v (T_2 - T_1)$ | $m c_v \Delta T$ |
| **Isobaric** | $P = C$ | $\dfrac{V_1}{T_1} = \dfrac{V_2}{T_2}$ | $P(V_2 - V_1) = m R \Delta T$ | $m c_p (T_2 - T_1) = \Delta H$ | $m c_v \Delta T$ |
| **Isothermal** | $T = C$ | $P_1 V_1 = P_2 V_2$ | $P_1 V_1 \ln\!\left(\dfrac{V_2}{V_1}\right) = P_1 V_1 \ln\!\left(\dfrac{P_1}{P_2}\right)$ | $W$ (since $\Delta U = 0$) | $0$ |
| **Adiabatic (rev.)** | $Q = 0$ | $P V^\gamma = C,\ T V^{\gamma-1} = C,\ T P^{(1-\gamma)/\gamma} = C$ | $\dfrac{P_1 V_1 - P_2 V_2}{\gamma - 1} = \dfrac{m R(T_1 - T_2)}{\gamma - 1}$ | $0$ | $-W$ |

*(Capote & Mandawe, pp. 414, 416, 418; Lesson 14, slide 16)*

Because $\gamma > 1$, an adiabatic curve drops **steeper** on a $P\text{–}V$ diagram than an isotherm through the same point: $\left|\frac{dP}{dV}\right|_{\text{adiab}} = \gamma \frac{P}{V} > \frac{P}{V} = \left|\frac{dP}{dV}\right|_{\text{isoth}}$.

![[phys1-8-05-pv-processes-carnot.png|480]]
*Comparison of isobaric, isothermal, adiabatic, and isochoric ideal-gas processes on the $P\text{–}V$ plane (left), and the Carnot cycle $T\text{–}S$ rectangle with heat-engine and refrigerator limits (right).*

> [!example] Worked Example 7. Three-Process Ideal-Gas Cycle (Adiabatic, Isobaric, Isochoric)
> *(Board-format cycle example using `ES Constants` air properties, p. 18)*
>
> Air of mass $m = 0.50\ \text{kg}$ ($R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_v = 0.718\ \text{kJ}/(\text{kg}\cdot\text{K})$, $c_p = 1.005\ \text{kJ}/(\text{kg}\cdot\text{K})$, $k = c_p/c_v = 1.3997 \approx 1.40$) starts at $P_1 = 100\ \text{kPa}$ and $T_1 = 300.0\ \text{K}$. It undergoes:
> - $1 \to 2$: reversible adiabatic compression to $P_2 = 500\ \text{kPa}$;
> - $2 \to 3$: isobaric heating back to $V_3 = V_1$;
> - $3 \to 1$: isochoric cooling back to State 1.
>
> Compute $P, V, T$ at each state, $Q, W, \Delta U$ for every leg, the cycle thermal efficiency $\eta$, and compare $W_{12}$ with an isothermal compression $1 \to 2'$ to the same final volume $V_2$.
>
> **Basis.** Ideal gas with constant specific heats ($c_p - c_v = R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$); internally reversible steps.
>
> **Step 1: State points ($1, 2, 3$).**
> $$V_1 = \frac{m R T_1}{P_1} = \frac{(0.50)(0.287)(300.0)}{100} = 0.4305\ \text{m}^3$$
> $$V_2 = V_1 \left(\frac{P_1}{P_2}\right)^{1/k} = (0.4305)\left(\frac{100}{500}\right)^{1/1.3997} = 0.1363\ \text{m}^3$$
> $$T_2 = T_1 \left(\frac{P_2}{P_1}\right)^{(k-1)/k} = (300.0)\left(5\right)^{0.3997/1.3997} = 475.04\ \text{K}$$
> $$P_3 = 500\ \text{kPa}, \quad V_3 = V_1 = 0.4305\ \text{m}^3 \implies T_3 = T_2 \left(\frac{V_3}{V_2}\right) = \frac{P_3 V_3}{m R} = 1{,}500.0\ \text{K}$$
>
> **Step 2: Energy transfers on each leg ($\Delta U = Q - W$).**
> - **Leg $1 \to 2$ (Adiabatic):** $Q_{12} = 0$,
>   $$W_{12} = \frac{P_1 V_1 - P_2 V_2}{k - 1} = \frac{(100)(0.4305) - (500)(0.1363)}{0.3997} = -62.84\ \text{kJ}$$
>   $$\Delta U_{12} = m c_v (T_2 - T_1) = (0.50)(0.718)(475.04 - 300.0) = +62.84\ \text{kJ}$$
> - **Leg $2 \to 3$ (Isobaric):**
>   $$W_{23} = P_2 (V_3 - V_2) = (500)(0.4305 - 0.1363) = +147.08\ \text{kJ}$$
>   $$Q_{23} = m c_p (T_3 - T_2) = (0.50)(1.005)(1{,}500.0 - 475.04) = +515.04\ \text{kJ}$$
>   $$\Delta U_{23} = Q_{23} - W_{23} = +367.96\ \text{kJ}$$
> - **Leg $3 \to 1$ (Isochoric):** $W_{31} = 0$,
>   $$Q_{31} = \Delta U_{31} = m c_v (T_1 - T_3) = (0.50)(0.718)(300.0 - 1{,}500.0) = -430.80\ \text{kJ}$$
>
> **Step 3: Cycle totals and isothermal comparison.**
> $$W_{\text{net}} = -62.84 + 147.08 + 0 = +84.24\ \text{kJ}, \qquad Q_{\text{net}} = 0 + 515.04 - 430.80 = +84.24\ \text{kJ}$$
> $$\Delta U_{\text{cycle}} = 62.84 + 367.96 - 430.80 = 0.00\ \text{kJ}, \qquad \eta = \frac{W_{\text{net}}}{Q_{\text{in}}} = \frac{84.24}{515.04} = 16.36\%$$
> For isothermal compression to the same $V_2 = 0.1363\ \text{m}^3$:
> $$W_{12,\text{iso}} = P_1 V_1 \ln\!\left(\frac{V_2}{V_1}\right) = (100)(0.4305)\ln\!\left(\frac{0.1363}{0.4305}\right) = -49.50\ \text{kJ}$$
> Isothermal compression takes less input work magnitude ($49.50\ \text{kJ}$) than adiabatic compression ($62.84\ \text{kJ}$) to reach the same volume because cooling keeps pressure lower along the path.
>
> > [!success] Answer
> > $W_{\text{net}} = Q_{\text{net}} = 84.24\ \text{kJ}$, $\eta = 16.36\%$; isothermal compression to $V_2$ requires $49.50\ \text{kJ}$ vs. $62.84\ \text{kJ}$ adiabatically.

### 5.3 Second Law, heat engines, refrigerators, and Carnot limits

The First Law allows energy conversion in any direction, whereas the **Second Law of Thermodynamics** restricts the **direction** and **maximum efficiency** of heat-to-work conversion. *(Capote & Mandawe, pp. 410–411)*

> [!info] Kelvin-Planck and Clausius Statements
> **Kelvin-Planck Statement (Heat Engines):** It is impossible to construct a cyclic device that absorbs heat $Q_H$ from a single thermal reservoir and converts all of it into net work ($W_{\text{net}} = Q_H$, $\eta = 100\%$). Some waste heat $Q_C > 0$ must always be rejected to a cold sink.
>
> **Clausius Statement (Refrigerators and Heat Pumps):** It is impossible to construct a cyclic device whose sole effect is to transfer heat from a colder body to a hotter body without an external work input ($W_{\text{in}} > 0$).
>
> *(Capote & Mandawe, p. 411)*

For cyclic devices operating between a hot reservoir at $T_H$ and a cold reservoir at $T_C$ (both in **absolute** $\text{K}$ or ${}^\circ\text{R}$):

- **Heat Engine Thermal Efficiency:**
  $$\eta = \frac{W_{\text{net}}}{Q_H} = 1 - \frac{Q_C}{Q_H}, \qquad \eta_{\max} = \eta_{\text{Carnot}} = 1 - \frac{T_C}{T_H}$$
- **Refrigerator Coefficient of Performance** (desired effect is cold-space heat removal $Q_C$):
  $$\text{COP}_R = \frac{Q_C}{W_{\text{in}}} = \frac{Q_C}{Q_H - Q_C}, \qquad \text{COP}_{R,\text{Carnot}} = \frac{T_C}{T_H - T_C}$$
- **Heat Pump Coefficient of Performance** (desired effect is heated-space delivery $Q_H$):
  $$\text{COP}_{HP} = \frac{Q_H}{W_{\text{in}}} = \text{COP}_R + 1, \qquad \text{COP}_{HP,\text{Carnot}} = \frac{T_H}{T_H - T_C}$$

**Carnot's Theorem** states two corollaries: (1) no irreversible engine operating between two fixed temperatures $T_H$ and $T_C$ can exceed the efficiency of a reversible engine operating between those same temperatures, and (2) all reversible engines operating between the same $T_H$ and $T_C$ share the identical Carnot efficiency $\eta_C = 1 - T_C/T_H$. *(Capote & Mandawe, pp. 410–411)*

> [!example] Worked Example 8. Coupled Carnot Heat Engine and Carnot Refrigerator
> *(Board-format Carnot cycle example; compare `+273.15` vs. board `+273` offsets)*
>
> A Carnot heat engine receives $Q_H = 1{,}200\ \text{kJ}$ per cycle at $T_H = 527{}^\circ\text{C}$ and rejects heat at $T_C = 27{}^\circ\text{C}$. Its net work output drives a Carnot refrigerator operating between $-13{}^\circ\text{C}$ and $27{}^\circ\text{C}$. Find the engine efficiency, engine work output, $\text{COP}_R$, $\text{COP}_{HP}$, and heat removed from the cold space $Q_{L,r}$ per cycle.
>
> **Basis.** Both cycles are internally and externally reversible; exact Kelvin conversion $T_{\text{K}} = t_{\text{C}} + 273.15$ (with $+273$ board rounding noted alongside).
>
> **Step 1: Convert all temperatures to Kelvin.**
> $$T_{H,e} = 527 + 273.15 = 800.15\ \text{K}, \qquad T_{C,e} = 27 + 273.15 = 300.15\ \text{K}$$
> $$T_{C,r} = -13 + 273.15 = 260.15\ \text{K}, \qquad T_{H,r} = 27 + 273.15 = 300.15\ \text{K}$$
>
> **Step 2: Carnot heat engine efficiency and work.**
> $$\eta_C = 1 - \frac{T_{C,e}}{T_{H,e}} = 1 - \frac{300.15}{800.15} = 0.62488 = 62.49\%$$
> $$W_{\text{eng}} = \eta_C Q_H = (0.62488)(1{,}200\ \text{kJ}) = 749.86\ \text{kJ}$$
>
> **Step 3: Carnot refrigerator COP and cold-space heat extraction.**
> $$\text{COP}_{R,C} = \frac{T_{C,r}}{T_{H,r} - T_{C,r}} = \frac{260.15}{300.15 - 260.15} = 6.504, \qquad \text{COP}_{HP,C} = \text{COP}_{R,C} + 1 = 7.504$$
> $$Q_{L,r} = \text{COP}_{R,C} \cdot W_{\text{eng}} = (6.50375)(749.86\ \text{kJ}) = 4{,}876.9\ \text{kJ}$$
> *(Note: using the rounded board offset $+273$ gives $T = 800, 300, 260\ \text{K}$, which produces $\eta_C = 62.50\%$, $W_{\text{eng}} = 750.0\ \text{kJ}$, $\text{COP}_R = 6.50$, and $Q_{L,r} = 4{,}875.0\ \text{kJ}$.)*
>
> > [!success] Answer
> > $\eta_C = 62.49\%$ ($62.50\%$ with $+273$), $W_{\text{eng}} = 749.9\ \text{kJ}$, $\text{COP}_R = 6.504$, $\text{COP}_{HP} = 7.504$, $Q_{L,r} = 4{,}877\ \text{kJ}$.

### 5.4 Entropy and the third law of thermodynamics

**Entropy** ($S$) is a thermodynamic state property that quantifies microscopic disorder (available energy degradation) and determines process feasibility. *(Lesson 14, slide 24; Capote & Mandawe, p. 409)*

> [!info] Entropy Change ($\Delta S$) and the Increase of Entropy Principle
> For any reversible path connecting state 1 to state 2:
> $$\Delta S = S_2 - S_1 = \int_1^2 \frac{dQ_{\text{rev}}}{T}$$
>
> For every real or idealized process, the **total entropy of the universe** (system plus surroundings) **never decreases**:
> $$\Delta S_{\text{univ}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$$
> with equality ($\Delta S_{\text{univ}} = 0$) holding only for reversible processes and strict inequality ($> 0$) for all irreversible processes.

Special closed-form entropy relations used on board exams:
- **Isothermal phase change or reservoir heat transfer** at constant $T$: $\Delta S = \dfrac{Q}{T}$ (for melting/boiling, $\Delta S = \pm \dfrac{m L}{T}$).
- **Incompressible solid or liquid** heated/cooled from $T_1$ to $T_2$: $\Delta S = m c \ln\!\left(\dfrac{T_2}{T_1}\right)$.
- **Ideal gas (general process)** with constant specific heats:
  $$\Delta S = m c_v \ln\!\left(\frac{T_2}{T_1}\right) + m R \ln\!\left(\frac{V_2}{V_1}\right) = m c_p \ln\!\left(\frac{T_2}{T_1}\right) - m R \ln\!\left(\frac{P_2}{P_1}\right)$$
  *(Note: the simplified form $\Delta S = m c \ln(T_2/T_1)$ applies only when $V$ is constant with $c_v$, or when $P$ is constant with $c_p$.)*[^capote-entropy-third]

**Third Law of Thermodynamics:** The entropy of a **pure crystalline substance** approaches zero as absolute temperature approaches zero ($S \to 0$ as $T \to 0\ \text{K}$). *(Capote & Mandawe, p. 411)*[^capote-entropy-third] For extended cycle work and steam tables, proceed to [[P1.0 Course Overview|Thermodynamics 1]].

> [!example] Worked Example 9. Entropy Change in Thermal Mixing and Ideal-Gas Compression
> *(Board-format entropy example)*
>
> (a) $2.0\ \text{kg}$ of water at $80{}^\circ\text{C}$ is mixed adiabatically at constant pressure with $3.0\ \text{kg}$ of water at $20{}^\circ\text{C}$ ($c_w = 4.187\ \text{kJ}/(\text{kg}\cdot\text{K})$). Find the equilibrium temperature and total entropy change of the universe.
> (b) $1.5\ \text{kg}$ of air ($c_p = 1.005\ \text{kJ}/(\text{kg}\cdot\text{K})$, $R = 0.287\ \text{kJ}/(\text{kg}\cdot\text{K})$) is compressed from $P_1 = 100\ \text{kPa}, T_1 = 300\ \text{K}$ to $P_2 = 400\ \text{kPa}, T_2 = 450\ \text{K}$. Find $\Delta S$.
>
> **Basis.** Insulated mixing tank ($Q_{\text{surr}} = 0 \implies \Delta S_{\text{surr}} = 0$); ideal gas with constant specific heats in (b).
>
> **Step 1 (Part a): Find equilibrium mixing temperature.**
> $$m_1 c_w (T_f - T_1) + m_2 c_w (T_f - T_2) = 0 \implies T_f = \frac{m_1 T_1 + m_2 T_2}{m_1 + m_2}$$
> $$T_f = \frac{(2.0)(353.15\ \text{K}) + (3.0)(293.15\ \text{K})}{2.0 + 3.0} = 317.15\ \text{K} = 44.0{}^\circ\text{C}$$
>
> **Step 2 (Part a): Compute entropy change of each stream and universe.**
> $$\Delta S_1 = m_1 c_w \ln\!\left(\frac{T_f}{T_1}\right) = (2.0)(4.187)\ln\!\left(\frac{317.15}{353.15}\right) = -0.9004\ \text{kJ/K}$$
> $$\Delta S_2 = m_2 c_w \ln\!\left(\frac{T_f}{T_2}\right) = (3.0)(4.187)\ln\!\left(\frac{317.15}{293.15}\right) = +0.9884\ \text{kJ/K}$$
> $$\Delta S_{\text{univ}} = \Delta S_1 + \Delta S_2 = -0.9004 + 0.9884 = +0.0881\ \text{kJ/K} > 0\ \text{(irreversible)}$$
>
> **Step 3 (Part b): Compute ideal-gas $\Delta S$ including the pressure term.**
> $$\Delta S = m \left[ c_p \ln\!\left(\frac{T_2}{T_1}\right) - R \ln\!\left(\frac{P_2}{P_1}\right) \right]$$
> $$\Delta S = (1.5)\left[ 1.005 \ln\!\left(\frac{450}{300}\right) - 0.287 \ln\!\left(\frac{400}{100}\right) \right] = (1.5)(0.40749 - 0.39787) = +0.0144\ \text{kJ/K}$$
> *(Omitting the pressure term $-mR\ln(P_2/P_1)$ would falsely give $+0.611\ \text{kJ/K}$.)*
>
> > [!success] Answer
> > (a) $T_f = 44.0{}^\circ\text{C}$, $\Delta S_{\text{univ}} = +0.0881\ \text{kJ/K}$; (b) $\Delta S = +0.0144\ \text{kJ/K}$.

---

## 6. Self-checks

> [!question]- 1. Why does a circular hole drilled through a flat steel plate grow larger rather than smaller when the plate is heated uniformly?
> > [!success]- Answer
> > Thermal expansion increases the equilibrium spacing between every pair of atoms in the solid proportionally by $(1 + \alpha \Delta T)$. The ring of material bordering the hole therefore expands outward circumferentially just as a solid disk of the same diameter would, so $\Delta D = \alpha D_0 \Delta T > 0$.

> [!question]- 2. A rigid steel bar ($L = 2\ \text{m}$) and a rigid steel bar ($L = 6\ \text{m}$) of the same cross-sectional area are clamped rigidly between immovable walls and heated by $40{}^\circ\text{C}$. Which bar develops greater thermal stress, and which exerts more force on the walls?
> > [!success]- Answer
> > Both bars develop the **exact same** thermal stress $\sigma_{\text{th}} = E \alpha \Delta T$ and the **exact same** axial force $F_{\text{th}} = E A \alpha \Delta T$. Both $\Delta L_{\text{free}} = \alpha L_0 \Delta T$ and $L_0$ scale proportionally with length, so the suppressed strain $\Delta L_{\text{free}} / L_0 = \alpha \Delta T$ is independent of length.

> [!question]- 3. Suppose $100\ \text{g}$ of ice at $0{}^\circ\text{C}$ is dropped into $200\ \text{g}$ of water at $20{}^\circ\text{C}$ in an insulated cup. What happens if you naively solve $(0.100)(335) + (0.100)(4.187)(T_f - 0) = (0.200)(4.187)(20 - T_f)$?
> > [!success]- Answer
> > The naive equation yields $T_f < 0{}^\circ\text{C}$ (specifically $-13.3{}^\circ\text{C}$), which is physically impossible because the available cooling energy of the $20{}^\circ\text{C}$ water ($16.75\ \text{kJ}$) is less than the $33.5\ \text{kJ}$ needed to melt all $100\ \text{g}$ of ice. Only $16.75 / 335 = 0.050\ \text{kg}$ ($50\ \text{g}$) of ice melts, and the final equilibrium temperature is $0{}^\circ\text{C}$.

> [!question]- 4. A blackened plate sits inside a vacuum chamber whose walls are held at $300\ \text{K}$. If the plate's absolute temperature doubles from $400\ \text{K}$ to $800\ \text{K}$, by what factor does its **emitted** radiative power increase, and does its **net** heat loss scale by the same factor?
> > [!success]- Answer
> > Emitted power follows $P_{\text{emit}} = \varepsilon \sigma A T^4$, so doubling absolute temperature $T$ increases **emitted** power by $2^4 = 16$ times. By contrast, **net** radiative heat loss scales as $(T^4 - T_{\text{surr}}^4)$: raising $T$ from $400\ \text{K}$ to $800\ \text{K}$ against $T_{\text{surr}} = 300\ \text{K}$ increases $T^4 - T_{\text{surr}}^4$ by $(800^4 - 300^4)/(400^4 - 300^4) \approx 22.9$ times rather than $16$.

> [!question]- 5. At $300\ \text{K}$, a rigid tank holds equal molar amounts of Helium ($\text{He}$, $M = 4\ \text{g/mol}$) and Nitrogen ($\text{N}_2$, $M = 28\ \text{g/mol}$). Compare their average molecular translational kinetic energy $K_{\text{avg}}$, their $v_{\text{rms}}$ ratio, and their molar $C_v$.
> > [!success]- Answer
> > Both gases have the **same** $K_{\text{avg}} = \frac{3}{2} k_B T$. Helium moves faster by $\frac{v_{\text{rms, He}}}{v_{\text{rms, N}_2}} = \sqrt{\frac{28}{4}} = \sqrt{7} \approx 2.65$. For molar heat capacity, monatomic $\text{He}$ ($f = 3$) has $C_v = \frac{3}{2} R_u$ ($\gamma = 1.67$), whereas diatomic $\text{N}_2$ ($f = 5$) has $C_v = \frac{5}{2} R_u$ ($\gamma = 1.40$).

> [!question]- 6. An inventor claims a cyclic heat engine takes in heat from a furnace at $527{}^\circ\text{C}$, rejects waste heat to ambient air at $27{}^\circ\text{C}$, and achieves a thermal efficiency of $65\%$. Is this engine possible?
> > [!success]- Answer
> > No. Converting to Kelvin gives $T_H = 800.15\ \text{K}$ and $T_C = 300.15\ \text{K}$, so the maximum theoretical (Carnot) efficiency is $\eta_C = 1 - 300.15/800.15 = 62.49\%$. Claiming $65\%$ violates the Second Law of Thermodynamics (Carnot's theorem).

> [!question]- 7. One kilomole of an ideal gas undergoes free (unrestrained) adiabatic expansion into an evacuated half of an insulated rigid tank so its volume doubles ($V_2 = 2 V_1$). Find $Q$, $W$, $\Delta U$, $\Delta T$, and $\Delta S_{\text{univ}}$.
> > [!success]- Answer
> > Because the tank is insulated ($Q = 0$) and the gas expands against zero opposing pressure ($W = 0$), the First Law gives $\Delta U = 0$, so for an ideal gas $\Delta T = 0$ ($T_2 = T_1$). Even though $Q = 0$, the expansion is irreversible, and entropy is a state function, so evaluating $\Delta S$ along a reversible isothermal path between the same states yields $\Delta S_{\text{sys}} = \Delta S_{\text{univ}} = n R_u \ln(V_2/V_1) = (1)(8.314)\ln(2) = +5.76\ \text{kJ/K} > 0$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Thermal Expansion, Holes, Overflow, and Thermal Stress
- **Spot it:** Gives $L_0$ or $D_0$, $\alpha$ (or $\beta$), $\Delta T$ (or $T_1 \to T_2$), Young's modulus $E$, or a liquid overflowing a heated container.
- **3-Minute Steps:**
  1. Compute $\Delta T = T_2 - T_1$ (no $+32$ or $+273$ on intervals; if $\alpha$ is per ${}^\circ\text{F}$ and $\Delta T$ is in ${}^\circ\text{C}$, multiply $\Delta T_{\text{C}}$ by $9/5$ first).
  2. For holes or solid volumes, treat cavities as solid: $\Delta D = \alpha D_0 \Delta T$, $\Delta A = 2\alpha A_0 \Delta T$, $\Delta V = 3\alpha V_0 \Delta T$.
  3. For liquid overflow: $\Delta V_{\text{app}} = (\beta_{\text{liq}} - 3\alpha_{\text{vessel}}) V_0 \Delta T$.
  4. For restrained bars: $\sigma = E(\alpha \Delta T - \delta_{\text{gap}}/L_0)$ and $F = \sigma A$.
- **Traps & conventions:** Treating a hole as shrinking when heated; forgetting to convert $\alpha$ from $/{}^\circ\text{F}$ to $/{}^\circ\text{C}$ ($\alpha_{\text{C}} = 1.8\,\alpha_{\text{F}}$); using $E$ in $\text{GPa}$ without converting to $\text{MPa}$ or $\text{Pa}$; `ES Constants` p. 32 mislabels steel $\alpha$ as "thermal conductivity."
- **Sanity check:** Metals expand by roughly $0.1\%$ to $0.3\%$ per $100{}^\circ\text{C}$; restrained steel stress is $\sim 2.4\ \text{MPa}$ per ${}^\circ\text{C}$.

### Pattern 2: Calorimetry with Phase Change
- **Spot it:** Two or more bodies (ice, water, steam, metal cup) mixed to a common final temperature $T_f$, or asks how much ice melts / steam condenses.
- **3-Minute Steps:**
  1. Before writing an algebraic $T_f$ equation, test the phase boundary ($0{}^\circ\text{C}$ or $100{}^\circ\text{C}$): compute $Q_{\text{avail}}$ to bring the warm stream to $0{}^\circ\text{C}$ and compare it with $Q_{\text{warm ice}} + m_{\text{ice}} L_f$.
  2. If $Q_{\text{avail}}$ lies inside the latent plateau, set $T_f = 0{}^\circ\text{C}$ and solve for $m_{\text{melted}}$.
  3. Only if $Q_{\text{avail}}$ clears the plateau, write the full $\sum Q_i = 0$ equation for $T_f > 0{}^\circ\text{C}$.
- **Traps & conventions:** Solving directly for $T_f$ and accepting $T_f < 0{}^\circ\text{C}$ when liquid water is still present; forgetting the calorimeter vessel's $m_{\text{cal}} c_{\text{cal}} \Delta T$; mixing `Capote` $L_f = 334\ \text{kJ/kg}$ with `ES Constants` $335\ \text{kJ/kg}$ (difference is $0.3\%$, check closest option).
- **Sanity check:** $T_f$ must lie strictly between $T_{\min}$ and $T_{\max}$ of the initial streams.

### Pattern 3: Conduction, Convection, and Radiation
- **Spot it:** Composite wall layers ($L_i, k_i$), surface convection ($h$), or glowing hot object ($\varepsilon, \sigma, T^4$).
- **3-Minute Steps:**
  1. For series walls, compute $R_i = L_i / (k_i A)$ and $R_{\text{conv}} = 1/(hA)$ in $\text{K/W}$, sum to $R_{\text{tot}}$, and get $\dot{Q} = \Delta T / R_{\text{tot}}$.
  2. For radiation, convert $T$ and $T_{\text{surr}}$ to **Kelvin** (or Rankine) first, then compute $P_{\text{net}} = \varepsilon \sigma A (T^4 - T_{\text{surr}}^4)$.
- **Traps & conventions:** Writing $(T - T_{\text{surr}})^4$ instead of $T^4 - T_{\text{surr}}^4$; using ${}^\circ\text{C}$ in Stefan-Boltzmann; forgetting unit conversion when $L$ is in $\text{mm}$ ($10^{-3}\ \text{m}$).
- **Sanity check:** Adding insulation must decrease $\dot{Q}$ and increase $R_{\text{tot}}$; intermediate interface temperatures must step monotonically from hot to cold.

### Pattern 4: Ideal Gas Laws, Kinetic Theory, and Cycles
- **Spot it:** Gives $P, V, T, m$ or $M$ of a gas, asks for $v_{\text{rms}}$, $K_{\text{avg}}$, $\lambda$, or asks for $W, Q, \Delta U, \Delta S$ across isothermal/adiabatic/isobaric/isochoric legs.
- **3-Minute Steps:**
  1. Convert $P$ to absolute ($\text{kPa}$ or $\text{Pa}$) and $T$ to absolute ($\text{K}$ or ${}^\circ\text{R}$).
  2. Find $R = R_u / M$ (`8.314 / M_kg_per_kmol` in $\text{kJ}/(\text{kg}\cdot\text{K})$). For $v_{\text{rms}}$ in $\text{m/s}$, use $M$ in $\text{kg/mol}$ ($\text{g/mol} \times 10^{-3}$).
  3. Identify the thermodynamic process constraint ($V=C, P=C, T=C$, or $PV^k=C$), compute end states first, then compute $W$, $\Delta U = m c_v \Delta T$, and $Q = \Delta U + W$.
  4. For Carnot devices, use $\eta_C = 1 - T_C/T_H$ and $\text{COP}_{R,C} = T_C/(T_H - T_C)$ with Kelvin/Rankine temperatures.
- **Traps & conventions:** Using gauge pressure or ${}^\circ\text{C}$ in $PV=mRT$ or Carnot formulas; using $M = 28$ instead of $0.028\ \text{kg/mol}$ in $v_{\text{rms}}$ (off by $\sqrt{1{,}000} \approx 31.6\times$); using $\Delta S = m c \ln(T_2/T_1)$ when both $T$ and $P$ change; Capote p. 416 $R_1/R_2 = M_1/M_2$ inversion error.
- **Sanity check:** Room-temperature gas molecular speeds sit near $350\text{–}550\ \text{m/s}$ (except $\text{H}_2, \text{He}$ near $1{,}300\text{–}1{,}900\ \text{m/s}$); $\Delta U_{\text{cycle}} = 0$ and $W_{\text{net}} = Q_{\text{net}}$ for any closed cycle; $\eta < \eta_C < 100\%$; $\Delta S_{\text{univ}} \ge 0$.

---

## Appendix A. Formula sheet

| Topic | Formula | Symbols & Units |
|---|---|---|
| **Temperature points** | $t_{\text{F}} = \frac{9}{5}t_{\text{C}} + 32$, $T_{\text{K}} = t_{\text{C}} + 273.15$, $T_{\text{R}} = t_{\text{F}} + 459.67$ | Board often rounds to $+273$, $+460$ |
| **Temperature intervals** | $\Delta T_{\text{K}} = \Delta t_{\text{C}} = \frac{5}{9}\Delta t_{\text{F}} = \frac{5}{9}\Delta T_{\text{R}}$ | No additive offset |
| **Thermal expansion** | $\Delta L = \alpha L_0 \Delta T$, $\Delta A = 2\alpha A_0 \Delta T$, $\Delta V = 3\alpha V_0 \Delta T$ | $\alpha$ in $1/{}^\circ\text{C}$ ($1/\text{K}$) |
| **Apparent overflow** | $\Delta V_{\text{app}} = (\beta_{\text{liq}} - 3\alpha_{\text{vessel}}) V_0 \Delta T$ | $\beta_{\text{liq}}$ in $1/{}^\circ\text{C}$ |
| **Thermal stress** | $\sigma_{\text{th}} = E \alpha \Delta T$, $\sigma = E(\alpha \Delta T - \delta_{\text{gap}}/L_0)$ | $E, \sigma$ in $\text{Pa}$ ($\text{psi}$) |
| **Sensible & latent heat** | $Q_s = m c \Delta T$, $Q_L = \pm m L$ | $c$ in $\text{kJ}/(\text{kg}\cdot\text{K})$, $L$ in $\text{kJ/kg}$ |
| **Fourier conduction** | $\dot{Q} = \dfrac{k A \Delta T}{L} = \dfrac{\Delta T}{R_{\text{cond}}}$, $R_{\text{cond}} = \dfrac{L}{k A}$ | $k$ in $\text{W}/(\text{m}\cdot\text{K})$, $R$ in $\text{K/W}$ |
| **Convection & overall $U$** | $\dot{Q} = h A \Delta T$, $R_{\text{conv}} = \dfrac{1}{h A}$, $\dot{Q} = U A \Delta T = \dfrac{\Delta T}{R_{\text{tot}}}$ | $h, U$ in $\text{W}/(\text{m}^2\cdot\text{K})$ |
| **Radiation (Stefan-Boltzmann)** | $P_{\text{net}} = \varepsilon \sigma A (T^4 - T_{\text{surr}}^4)$ | $\sigma = 5.67 \times 10^{-8}\ \text{W}/(\text{m}^2\cdot\text{K}^4)$; $T$ in $\text{K}$ |
| **Ideal gas state** | $PV = n R_u T = N k_B T = m R T$, $R = \dfrac{R_u}{M}$ | $R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})$; $P, T$ abs. |
| **Kinetic theory** | $P = \frac{1}{3}\rho v_{\text{rms}}^2$, $K_{\text{avg}} = \frac{3}{2} k_B T$, $v_{\text{rms}} = \sqrt{\dfrac{3 R_u T}{M}}$ | $M$ in $\text{kg/mol}$ for $\text{m/s}$ |
| **Speeds & mean free path** | $v_{\text{mp}} = \sqrt{\dfrac{2 R_u T}{M}}$, $v_{\text{avg}} = \sqrt{\dfrac{8 R_u T}{\pi M}}$, $\lambda = \dfrac{k_B T}{\sqrt{2}\pi d^2 P}$ | $d$ in $\text{m}$, $P$ in $\text{Pa}$ |
| **Equipartition & Mayer** | $C_v = \frac{f}{2}R_u$, $C_p = C_v + R_u$, $c_p - c_v = R$, $k = \gamma = \dfrac{c_p}{c_v}$ | $f = 3$ (mono), $5$ (diat), $6$ (poly) |
| **First Law & enthalpy** | $\Delta U = Q - W$, $W = \int P\,dV$, $H = U + PV$ | Physics/ME: $W > 0$ out |
| **Adiabatic (rev. ideal gas)** | $P V^k = C$, $T V^{k-1} = C$, $W = \dfrac{P_1 V_1 - P_2 V_2}{k - 1}$ | $Q = 0$, $\Delta S = 0$ |
| **Heat engine / Refrig / HP** | $\eta = \dfrac{W_{\text{net}}}{Q_H} = 1 - \dfrac{Q_C}{Q_H}$, $\text{COP}_R = \dfrac{Q_C}{W_{\text{in}}}$, $\text{COP}_{HP} = \text{COP}_R + 1$ | Carnot: $Q_C/Q_H = T_C/T_H$ |
| **Entropy (ideal gas / phase)** | $\Delta S = m c_p \ln\frac{T_2}{T_1} - m R \ln\frac{P_2}{P_1}$, $\Delta S_{\text{phase}} = \pm \frac{m L}{T}$ | $\Delta S_{\text{univ}} \ge 0$ |

---

## Appendix B. Board traps

1. **Using ${}^\circ\text{C}$ or ${}^\circ\text{F}$ in $PV = mRT$, Stefan-Boltzmann $T^4$, or Carnot efficiency:** All gas laws, radiation $T^4$, and Carnot ratios require absolute $\text{K}$ or ${}^\circ\text{R}$.
2. **Adding $32$ or $273$ to a temperature interval $\Delta T$:** Point readings carry additive offsets; $\Delta T$ converts strictly by $\Delta T_{\text{F}} = \frac{9}{5}\Delta T_{\text{C}}$ and $\Delta T_{\text{K}} = \Delta T_{\text{C}}$.
3. **Thinking a hole shrinks when heated:** Holes and cavities in isotropic solids expand at the exact same rate $\Delta D = \alpha D_0 \Delta T$ as solid material.
4. **Assuming all ice melts in calorimetry:** Always check whether $Q_{\text{avail}}$ to $0{}^\circ\text{C}$ exceeds $Q_{\text{warm ice}} + m_{\text{ice}} L_f$ before solving for $T_f > 0{}^\circ\text{C}$.
5. **Evaluating $(T_s - T_{\text{surr}})^4$ in radiation:** Radiation requires $T_s^4 - T_{\text{surr}}^4$, never $(T_s - T_{\text{surr}})^4$.
6. **Using $M = 28$ instead of $0.028\ \text{kg/mol}$ in $v_{\text{rms}} = \sqrt{3 R_u T / M}$:** With $R_u = 8.314\ \text{J}/(\text{mol}\cdot\text{K})$, $M$ must be in $\text{kg/mol}$ (or use $R_u = 8{,}314\ \text{J}/(\text{kmol}\cdot\text{K})$ with $M = 28\ \text{kg/kmol}$).
7. **Printed error in Capote & Mandawe p. 413 ($R_{\text{O}_2}$ and $R_u$ units):** Capote prints $\bar{R} = 8.314\ \text{J}/(\text{mol}\cdot\text{K}) = 1{,}545\ \text{ft}\cdot\text{lbf}/(\text{mol}\cdot{}^\circ\text{R}) = 0.0821\ \text{L}\cdot\text{atm}/(\text{mol}\cdot{}^\circ\text{R})$ and evaluates $R_{\text{O}_2} = 0.268\ \text{J}/(\text{kg}\cdot\text{K})$. The true value is $R_{\text{O}_2} = 8.314/32 = 0.2598\ \text{kJ}/(\text{kg}\cdot\text{K}) = 259.8\ \text{J}/(\text{kg}\cdot\text{K})$, the English molar unit is $\text{lbmol}\cdot{}^\circ\text{R}$, and $0.08206\ \text{L}\cdot\text{atm}$ is per $\text{mol}\cdot\mathbf{K}$.
8. **Inverted Avogadro ratio in Capote & Mandawe p. 416:** Capote prints $R_1 / R_2 = M_1 / M_2$, which is upside down; because $R = R_u / M$, the correct ratio is $R_1 / R_2 = M_2 / M_1$.
9. **Mislabelled steel thermal conductivity in `ES Constants` p. 32:** The sheet prints `THERMAL CONDUCTIVITY OF STEEL, alpha = 6.5 x 10^-6 / °F = 11.7 x 10^-6 / °C`. That constant is the **linear thermal expansion coefficient** $\alpha$, not thermal conductivity $k_{\text{steel}} \approx 45\text{–}54\ \text{W}/(\text{m}\cdot\text{K})$.
10. **Critical temperature and enthalpy unit typos in `ES Constants` pp. 21, 35:** Page 21 prints $375{}^\circ\text{C}$ for water's critical temperature (modern IAPWS-IF97 is $373.95{}^\circ\text{C}$; older Keenan-Keyes tables gave $374.14{}^\circ\text{C}$), and p. 35 prints `BTU/ lbm-°R` as the unit of $h_f$ and $h_g$ instead of $\text{Btu/lbm}$.
11. **Incomplete formulas in Capote & Mandawe pp. 407, 416:** Page 407 writes $W_n = P(V_2 - V_1)$ and $W_s = V(P_1 - P_2)$ without stating that those closed-form expressions apply only when $P$ is constant ($W_n$) or $V$ is constant ($W_s$). Page 416 writes $\Delta S = m C \ln(T_2/T_1)$ and leaves out the volume/pressure term for general ideal-gas processes.
12. **Work sign convention split ($\Delta U = Q - W$ vs. $\Delta E = q + w$):** Physics and ME treat expansion work done *by* the gas as positive ($W > 0$, $\Delta U = Q - W$), while IUPAC chemistry defines $w > 0$ for compression work done *on* the gas ($\Delta E = q + w$).
13. **Perfect vacuum pressure wording in Capote & Mandawe p. 406:** A perfect vacuum corresponds to $-101.325\ \text{kPa}$ **gauge** ($-101.325\ \text{kPag}$), while its **absolute** pressure is $0\ \text{kPa abs}$.
14. **Rounded vs. exact Kelvin/Rankine offsets ($+273/+460$ vs. $+273.15/+459.67$):** Philippine board problems routinely use $273$ and $460$; check whether choices differ by $< 0.1\%$ before rounding.

---

## Appendix C. Source index

### Source 1: Capote & Mandawe, *Engineering Sciences Formulas* (Ch. 15, pp. 403–418)

| Page(s) | Topic | Where Used |
|---|---|---|
| pp. 403–404 | Thermodynamics definition, temperature scales, absolute zero, point & interval conversions | Section 1.1; Appendix A, B; footnotes |
| pp. 405–406 | Absolute, gauge, atmospheric, vacuum pressures; closed, open, isolated systems; non-flow vs. steady-flow | Sections 1.1, 5.1; Appendix B; footnote |
| pp. 407–408 | Non-flow & steady-flow work, conservation of mass, heat, sensible heat, latent heat | Sections 2.1, 5.1; Appendix B; footnote |
| pp. 409–410 | Latent heat values ($L_f, L_v$), entropy, enthalpy, internal energy, First Law, Second Law start | Sections 2.1, 5.1, 5.3–5.4; Figure 5; footnote |
| pp. 411–412 | Carnot efficiency, Clausius & Kelvin-Planck statements, Third Law, Zeroth Law, Ideal Gas Law | Sections 1, 4.1, 5.3–5.4; Appendix A, B; footnote |
| pp. 413–414 | $R_u, R_{\text{O}_2}, R_{\text{air}}$, Mayer/specific heat relations, Boyle's & Charles'/Gay-Lussac's laws | Sections 4.1, 4.3; Worked Example 6; footnote |
| pp. 415–416 | Combined Gas Law, Dalton's Law, Avogadro's Law, ideal gas $\Delta U, \Delta H, \Delta S$ | Sections 4.1, 5.2, 5.4; Appendix B; footnote |
| pp. 417–418 | Processes (reversible, cyclic, quasi-static, isometric/isochoric), $P\text{–}V$ and $T\text{–}S$ sketches | Sections 5.1–5.2; Figure 5 |

### Source 2: `ES CONSTANTS & CONVERSIONS.pdf` (Selected Thermal Pages)

| Page(s) | Topic | Where Used |
|---|---|---|
| pp. 18–19 | Specific heats of water, ice, air; $R_{\text{air}}, R_u$; MW and $k = c_p/c_v$ | Sections 2.1, 4.1, 4.3; Worked Examples 3, 6, 7 |
| pp. 20–21 | Latent heats ($L_f, L_v$), critical temperature and triple point of water | Section 2.1–2.2; Figure 2; Worked Example 3; footnote |
| p. 24 | Thermal conductivity conversion, Stefan-Boltzmann $\sigma$, blackbody emissivity $\varepsilon$ | Sections 3.1, 3.3; Worked Examples 4, 5 |
| p. 32 | Steel linear thermal expansion $\alpha$ (mislabelled thermal conductivity); aluminum $E$ | Section 1.2; Worked Example 2; Appendix B; footnote |
| p. 35 | Empirical steam enthalpy $h_f, h_g$ and $t_{\text{sat}}$ approximations (unit typo noted) | Appendix B; footnote (full steam tables in [[P1.0 Course Overview|Thermodynamics 1]]) |

### Source 3: `Conversions.pdf` (p. 2)

| Page | Topic | Where Used |
|---|---|---|
| p. 2 | Temperature conversions & intervals, air ($c_p, c_v, k$) and water ($c_p, c_{\text{ice}}, L_f, L_v$) properties | Sections 1.1, 2.1, 4.1; Appendix A; footnote |

### Source 4: Lesson 14 Physics Reviewer Deck (Selected Thermal Slides)

| Slide(s) | Topic | Where Used |
|---|---|---|
| slides 2, 6, 15 | Freezing heat sign ($Q = -mL_f$), latent heat of fusion definition and values | Section 2.1; footnote |
| slide 16 | Closed reversible isometric work ($W = 0$) | Section 5.2 |
| slides 23–25 | Convection definition, entropy randomness definition, specific heat / BTU wording | Sections 2, 3.2, 5.4; footnote |
| slides 37–38 | Ice-water equilibrium at $0{}^\circ\text{C}$, ice melting point ($273\ \text{K}$) | Sections 1.1, 2.1 |
| slides 48–51 | Absolute zero ($0\ \text{K}$), $-40{}^\circ$ crossover, water max density ($4{}^\circ\text{C}$), temperature statements | Sections 1.1–1.2; footnote |
| slides 58–59 | Charles' Law and Boyle's Law | Section 4.1 |
| slides 103, 107 | Thermal energy as random molecular kinetic energy | Section 2 |
| slides 150–156 | BTU, calorie, specific heat capacity, water $c$, heat of vaporization & fusion | Sections 2, 2.1; footnote |

---

[^centigrade-kelvin]: Capote & Mandawe p. 404 refers to "Celsius or Centigrade" and prints `.F = Fahrenheit` with a stray leading dot; Lesson 14 slide 51 also prints `centigrade` and slides 48 and 51 use `°K`. The international CGPM officially renamed "centigrade" to **Celsius** in 1948 and dropped the degree symbol from **kelvin** ($\text{K}$, not ${}^\circ\text{K}$) in 1967. *(Capote & Mandawe, p. 404; Lesson 14, slides 48, 51)*

[^offset-rounding]: Capote & Mandawe p. 404 and `Conversions.pdf` p. 2 write $K = C + 273$ and $R = F + 460$, which are standard Philippine board-exam roundings of the exact thermodynamic offsets $273.15$ and $459.67$. *(Capote & Mandawe, p. 404; Conversions.pdf, p. 2)*

[^capote-vacuum]: Capote & Mandawe pp. 405–406 print `Kpa` and `Kpag` (instead of `kPa` and `kPag`), truncate $1\ \text{atm} = 1.013 \times 10^6\ \text{dyne/cm}^2$ (exact $1.01325 \times 10^6$), and state "The pressure in perfect vacuum is $-101.325\ \text{Kpa}$," which means **gauge** pressure ($-101.325\ \text{kPag}$); absolute pressure in a perfect vacuum is $0\ \text{kPa abs}$. *(Capote & Mandawe, pp. 405–406)*

[^alpha-label]: `ES Constants` p. 32 prints `THERMAL CONDUCTIVITY OF STEEL, alpha = 6.5 x 10^-6 / °F = 11.7 x 10^-6 / °C`. That quantity and dimension ($1/\Theta$) belong to the **coefficient of linear thermal expansion** of steel, not thermal conductivity ($k_{\text{steel}} \approx 45\text{ to }54\ \text{W}/(\text{m}\cdot\text{K})$). *(ES Constants, p. 32)*

[^critical-temp]: `ES Constants` p. 21 lists the critical temperature of water as `375°C`; modern IAPWS-IF97 tables give $373.95{}^\circ\text{C}$ ($647.10\ \text{K}$), and older Keenan-Keyes tables gave $374.14{}^\circ\text{C}$. On p. 35, `ES Constants` also prints `BTU/ lbm-°R` as the unit for specific enthalpies $h_f$ and $h_g$; enthalpy carries units of $\text{Btu/lbm}$, not $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$. *(ES Constants, pp. 21, 35)*

[^latent-units]: Capote & Mandawe pp. 408–409 print `Cal/gm` (uppercase `Cal` usually denotes kilocalories) and `KJ/kg` (uppercase `K`), and list $L_f = 334\ \text{kJ/kg}$ whereas `ES Constants` p. 20 and `Conversions.pdf` p. 2 use $335\ \text{kJ/kg}$ (exact $333.5\ \text{kJ/kg}$). In `Lesson 14`, slide 15 prints `334kJ.kg` and `168BTU/Ibm`, slide 25 defines "1 pound of that substance" (mixing **BTU** for water with **specific heat** for an arbitrary substance), slide 154 prints `LJ/KG °C` for `kJ/(kg·°C)`, and slide 155 calls vaporization "Heat of evaporation." *(Capote & Mandawe, pp. 408–409; ES Constants, p. 20; Lesson 14, slides 15, 25, 154–155)*

[^capote-work-enthalpy]: Capote & Mandawe p. 407 prints $W_n = \int_1^2 P\,dV = P(V_2 - V_1)$ and $W_s = -\int_1^2 V\,dP = V(P_1 - P_2)$ without stating that the right-hand expressions hold only for constant-$P$ (isobaric) and constant-$V$ (incompressible) processes respectively, and prints "the systems" plural. On p. 409, enthalpy is defined as "the heat energy transferred to a substance at a constant pressure process," whereas $H = U + PV$ is a general thermodynamic state property ($\Delta H = Q_P$ only for reversible isobaric heating without shaft work). Page 410 writes the steady-flow energy equation under the First Law heading without distinguishing closed from open systems. *(Capote & Mandawe, pp. 407, 409–410)*

[^capote-gas-errors]: Capote & Mandawe p. 412 lists molar mass $M$ in `kg/mol`, which is inconsistent with $R_u = 8.314\ \text{kJ}/(\text{kmol}\cdot\text{K})$ unless `kg/kmol` is used. Page 413 prints `1545 ft-lbf/(mol-°R)` (missing `lb` in `lbmol`) and `0.0821 L-atm/(mol-°R)` (should be `mol-K`), and computes $R(\text{O}_2) = 8.314/32 = 0.268\ \text{J}/(\text{kg}\cdot\text{K})$—the true quotient is $0.2598\ \text{kJ}/(\text{kg}\cdot\text{K}) = 259.8\ \text{J}/(\text{kg}\cdot\text{K})$. Page 414 prints `K = specific ratio` instead of specific heat ratio $k$, and pp. 414 and 418 label $P_1/T_1 = P_2/T_2$ as Charles' Law rather than Gay-Lussac's (Amontons') Law. Finally, p. 416 prints `R_1/R_2 = M_1/M_2` under Avogadro's Law; since $R = R_u / M$, the true inverse relation is $R_1/R_2 = M_2/M_1$. *(Capote & Mandawe, pp. 412–414, 416, 418)*

[^capote-entropy-third]: Capote & Mandawe p. 411 states the Third Law for "pure substances" without specifying a **perfect crystalline** solid (disordered glasses retain residual entropy at $0\ \text{K}$). Page 416 writes $\Delta S = m C \ln(T_2/T_1)$ for an ideal gas, which omits the volume/pressure term $+ m R \ln(V_2/V_1)$ or $- m R \ln(P_2/P_1)$ required whenever $V$ and $P$ both change. *(Capote & Mandawe, pp. 411, 416)*

[^iupac-work]: Physics and Mechanical Engineering use $\Delta U = Q - W$ with $W = \int P\,dV > 0$ for expansion work done *by* the system, whereas IUPAC chemistry uses $\Delta E = q + w$ with $w = -\int P\,dV > 0$ for work done *on* the system (see [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]]). Both express the exact same physical conservation law.
