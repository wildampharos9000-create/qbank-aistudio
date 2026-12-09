---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "Thermodynamic fundamentals & properties"
subtopic:
  - "Properties, state & systems"
  - Pressure concepts
concepts:
  - Thermodynamics and energy
  - Classical thermodynamics
  - Statistical thermodynamics
  - Dimensions and units
  - Dimensional homogeneity
  - Unity conversion ratios
  - Systems, surroundings, and boundaries
  - Continuum idealization
  - Intensive and extensive properties
  - Density, specific volume, specific gravity, and specific weight
  - Thermodynamic equilibrium
  - State postulate
  - Processes, paths, and cycles
  - Steady-flow process
  - Absolute, gage, and vacuum pressure
  - Hydrostatic pressure variation
  - Pascal's law
  - Barometer and manometer
sources:
  - "Çengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 1, pp. 1–40 (PDF pp. 28–67)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 1A, pp. 1–3"
  - "Agulan, ME 414 Thermodynamics 1 Lecture L1.0, slide 27"
status: unread
board-subject: PIPE
tags:
  - Thermodynamic-fundamentals-and-properties
  - Properties-state-and-systems
  - Pressure-concepts
semester: 2nd Year - 1st Semester
needs: []
---

# Introduction, Systems, and Basic Concepts

> [!abstract] Overview
> - **Section 1 — Energy & Viewpoints:** Classical (macroscopic) vs. statistical (microscopic) thermodynamics, First and Second Law scope, and macroscopic vs. microscopic forms of energy.
> - **Section 2 — Dimensions & Units:** Primary vs. secondary dimensions, SI and English force definitions ($1\text{ N}$ vs. $1\text{ lbf}$), unity conversion ratios vs. $g_c$, dimensional homogeneity, and full SI/English conversion tables (Worked Examples 1–1 to 1–3).
> - **Section 3 — Systems & Control Volumes:** System, surroundings, real/imaginary and fixed/moving boundaries; closed (control mass), open (control volume), and isolated systems; conservation of mass bridge.
> - **Section 4 — Properties & Continuum:** Intensive, extensive, and specific properties; the partition test; continuum validity and molecular mean free path.
> - **Section 5 — Density, Specific Volume, SG, & Specific Weight:** Definitions, temperature/pressure sensitivity of liquids vs. gases, reference densities, and a board-style tank calculation (Worked Example 1–4).
> - **Section 6 — State, Equilibrium, & State Postulate:** Thermal, mechanical, phase, and chemical equilibrium; fixing a simple compressible state with two independent intensive properties.
> - **Section 7 — Processes, Paths, & Cycles:** Quasi-equilibrium vs. nonquasi-equilibrium compression, `iso-` processes, cycles, steady-flow vs. transient operation, and work integral forms.
> - **Section 8 — Pressure & Hydrostatics:** Absolute, gage, and vacuum pressure; standard-atmosphere conversions (including the corrected $1.033\text{ kg}_f/\text{cm}^2$); hydrostatic depth variation and Pascal's law (Worked Example 1–5).
> - **Section 9 — Pressure Measurement Devices:** Mercury barometers, U-tube, differential, and multifluid manometers, Bourdon tubes, transducers, and deadweight testers (Worked Examples 1–6 to 1–10).
> - **Section 10 — Problem-Solving Method & Significant Digits:** Seven-step analysis workflow and rounding rules.
> - **Cross-references:** Temperature scales and the Zeroth Law (Çengel §1–8) live in [[Temperature and the Zeroth Law]]; full First Law closed- and open-system energy balances live in [[Energy, Work, Heat, and the First Law for Closed Systems]] and [[First Law for Open Systems (Control Volumes)]].

**Sources.** Primary textbook spine: Çengel & Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (2015), Chapter 1, pp. 1–40 (PDF pp. 28–67; §1–8 Temperature and the Zeroth Law is covered in [[Temperature and the Zeroth Law]]). Philippine board layer: Capote & Mandawe, *Power Plant Engineering Reviewer*, Ch. 1A, pp. 1–3; Agulan, *ME 414* Lecture L1.0, slide 27.

**How to read this pack.** Sections 1, 3, 4, 6, and 7 establish the physical definitions and system classification rules tested in board multiple-choice questions. Sections 2, 5, 8, and 9 are computational and carry the full worked examples and unit conversions.

**Assumed background.** Basic college physics (Newton's second law, force, work, hydrostatic head) and integral calculus; links forward to [[Temperature and the Zeroth Law]], [[Properties of Pure Compressible Substances]], [[Energy, Work, Heat, and the First Law for Closed Systems]], and [[First Law for Open Systems (Control Volumes)]].

---

## 1. Thermodynamics, energy, and viewpoints

> [!info] Thermodynamics
> **Thermodynamics** is the science of energy—the study of energy transformations (especially heat into work and vice versa) and the relationships among the properties of matter. The name comes from the Greek *therme* (heat) and *dynamis* (power).
>
> *(Çengel & Boles Ch. 1, §1–1, p. 2; Capote & Mandawe Ch. 1A, p. 1)*

> [!tip] Quick fact
> **Foundational Laws in Engineering Thermodynamics:**
> - **First Law of Thermodynamics (Conservation of Energy):** Energy can change from one form to another during an interaction, but the total amount of energy remains constant ($E_{\text{in}} - E_{\text{out}} = \Delta E$); energy is a thermodynamic property.
> - **Second Law of Thermodynamics (Quality & Direction):** Energy has quality as well as quantity; spontaneous processes occur only in the direction of decreasing energy quality (e.g., heat flows spontaneously from $70^\circ\text{C}$ coffee to $20^\circ\text{C}$ air, never the reverse).
> *(Çengel & Boles Ch. 1, §1–1, p. 2)*

Although thermodynamic principles govern all physical phenomena, the discipline emerged as a formal science after Thomas Savery (1697) and Thomas Newcomen (1712) built the first atmospheric steam engines in England. Lord Kelvin first used the term *thermodynamics* in print in 1849, the First and Second Laws were formulated in the 1850s by William Rankine, Rudolph Clausius, and Lord Kelvin, and Rankine published the first thermodynamics textbook in 1859 *(Çengel & Boles Ch. 1, §1–1, p. 2)*.

![[1.1-01-energy-conversion-heat-direction.png|480]]
*(a) Conservation of mechanical energy on a falling rock, (b) directional heat transfer from hot coffee to cool air, and (c) classical gage pressure vs. statistical molecular motion. Adapted from Çengel & Boles, Figs. 1–1 and 1–3, p. 2–3.*

### 1.1 Classical vs. statistical thermodynamics

Every substance consists of vast numbers of molecules whose motions and collisions determine its properties. Pressure on a tank wall, for instance, arises from momentum transfer during molecular impacts. Engineers analyze those properties from two distinct viewpoints *(Çengel & Boles Ch. 1, §1–1, pp. 2–3)*:

> [!info] Classical thermodynamics (macroscopic viewpoint)
> **Classical thermodynamics** is a macroscopic approach that studies gross, time- and space-averaged behavior directly measurable by instruments (pressure gages, thermometers) without tracking individual molecules. It provides a direct, practical framework for engineering design and problem solving.
>
> Example: Reading tank pressure from a Bourdon gage rather than computing collision rates of $10^{23}$ gas molecules.
>
> *(Çengel & Boles Ch. 1, §1–1, pp. 2–3)*

> [!info] Statistical thermodynamics (microscopic viewpoint)
> **Statistical thermodynamics** is a microscopic approach based on the average behavior of large groups of individual particles using kinetic theory and statistical mechanics. It explains *why* macroscopic properties behave as they do and serves in a supporting role in introductory engineering thermodynamics.
>
> *(Çengel & Boles Ch. 1, §1–1, p. 3)*

### 1.2 Macroscopic vs. microscopic forms of energy

> [!info] Forms of energy
> Energy is broadly grouped into two categories for thermal-system analysis:
> - **Macroscopic energy** is the energy a system possesses as a whole relative to an external reference frame: **Kinetic Energy** ($\text{KE} = \frac{1}{2}mV^2$) from bulk motion and **Potential Energy** ($\text{PE} = mgz$) from elevation in a gravity field.
> - **Microscopic energy** is the energy associated with molecular structure and molecular activity inside the system, independent of external reference frames. The sum of all microscopic forms (sensible, latent, chemical, nuclear) is **Internal Energy** ($U$).
>
> *(Capote & Mandawe Ch. 1A, p. 4; Çengel & Boles Ch. 2)*

---

## 2. Dimensions, units, and dimensional homogeneity

Any physical quantity is characterized by **dimensions**, and the arbitrary magnitudes assigned to those dimensions are **units** *(Çengel & Boles Ch. 1, §1–2, p. 3)*.

> [!info] Primary and secondary dimensions
> **Primary (fundamental) dimensions** are independent base quantities from which other dimensions are constructed: mass ($m$), length ($L$), time ($t$), temperature ($T$), electric current ($I$), luminous intensity ($I_v$), and amount of matter ($N$).
>
> **Secondary (derived) dimensions** are expressed in terms of primary dimensions, such as velocity ($L/t$), volume ($L^3$), force ($mL/t^2$), pressure ($m/(Lt^2)$), and energy ($mL^2/t^2$).
>
> *(Çengel & Boles Ch. 1, §1–2, pp. 3, 5)*

Two unit systems remain in board-exam use: the **SI system** (*Le Système International d'Unités*), which is decimal-based, and the **English / US Customary System (USCS)**, where conversion factors are non-decimal ($12\text{ in} = 1\text{ ft}$, $5280\text{ ft} = 1\text{ mi}$). Under SI notation rules adopted in 1967, unit names written in full are lowercase (`newton`, `kelvin`, `pascal`), symbols derived from proper names are capitalized (`N`, `K`, `Pa`), symbols are never pluralized (`5 m`, not `5 ms`), and no period follows a symbol unless it ends a sentence *(Çengel & Boles Ch. 1, §1–2, p. 5)*.

| Dimension | SI Base Unit | Symbol | English Unit | Key Conversion |
|---|---|---|---|---|
| Length ($L$) | meter | $\text{m}$ | foot ($\text{ft}$), inch ($\text{in}$) | $1\text{ ft} = 0.3048\text{ m} = 12\text{ in}$ |
| Mass ($m$) | kilogram | $\text{kg}$ | pound-mass ($\text{lbm}$), slug | $1\text{ lbm} = 0.45359\text{ kg}$; $1\text{ slug} = 32.174\text{ lbm}$ |
| Time ($t$) | second | $\text{s}$ | second ($\text{s}$), hour ($\text{h}$) | $1\text{ h} = 3600\text{ s}$ |
| Temperature ($T$) | kelvin | $\text{K}$ | rankine ($\text{R}$), Fahrenheit (${}^\circ\text{F}$) | $T(\text{R}) = 1.8\,T(\text{K})$ |
| Force ($F$) | newton ($\text{kg}\cdot\text{m/s}^2$) | $\text{N}$ | pound-force ($\text{lbf}$) | $1\text{ lbf} = 4.4482\text{ N}$; $1\text{ kg}_f = 9.80665\text{ N}$ |
| Volume ($V$) | cubic meter | $\text{m}^3$ | cubic foot ($\text{ft}^3$), US gal | $1\text{ m}^3 = 1000\text{ L} = 35.315\text{ ft}^3 = 264.17\text{ gal}$ |
| Pressure ($P$) | pascal ($\text{N/m}^2$) | $\text{Pa}$ | $\text{lbf/in}^2$ ($\text{psi}$) | $1\text{ atm} = 101.325\text{ kPa} = 14.696\text{ psi}$; $1\text{ bar} = 100\text{ kPa}$ |
| Energy ($E$) | joule ($\text{N}\cdot\text{m}$) | $\text{J}$ | $\text{Btu}$, $\text{ft}\cdot\text{lbf}$ | $1\text{ Btu} = 1.0551\text{ kJ} = 778.17\text{ ft}\cdot\text{lbf}$; $1\text{ cal} = 4.1868\text{ J}$ |
| Power ($\dot{W}$) | watt ($\text{J/s}$) | $\text{W}$ | $\text{Btu/h}$, $\text{hp}$ | $1\text{ hp} = 745.7\text{ W} \approx 746\text{ W} = 550\text{ ft}\cdot\text{lbf/s} = 2544.4\text{ Btu/h}$ |

*(Çengel & Boles Ch. 1, Table 1–1 & pp. 5–8)*

| SI Multiple | Prefix | Symbol | SI Submultiple | Prefix | Symbol |
|---|---|---|---|---|---|
| $10^{12}$ | tera | $\text{T}$ | $10^{-1}$ | deci | $\text{d}$ |
| $10^{9}$ | giga | $\text{G}$ | $10^{-2}$ | centi | $\text{c}$ |
| $10^{6}$ | mega | $\text{M}$ | $10^{-3}$ | milli | $\text{m}$ |
| $10^{3}$ | kilo | $\text{k}$ | $10^{-6}$ | micro | $\mu$ |
| $10^{2}$ | hecto | $\text{h}$ | $10^{-9}$ | nano | $\text{n}$ |
| $10^{1}$ | deka | $\text{da}$ | $10^{-12}$ | pico | $\text{p}$ |

*(Çengel & Boles Ch. 1, Table 1–2, p. 5; extreme prefixes span $10^{24}$ yotta $\text{Y}$ to $10^{-24}$ yocto $\text{y}$)*

### 2.1 Force, weight, and unity conversion ratios vs. $g_c$

In SI, **force** is a derived unit defined by Newton's second law ($F = ma$), so $1\text{ N} = 1\text{ kg}\cdot\text{m/s}^2$. In the English system, the pound-force ($\text{lbf}$) is treated as a nonderived unit equal to the force that accelerates $32.174\text{ lbm}$ ($1\text{ slug}$) at $1\text{ ft/s}^2$ *(Çengel & Boles Ch. 1, §1–2, p. 6)*.

> [!info] Force, weight, and the dimensional constant $g_c$
> **Weight** ($W$) is the gravitational force exerted on a mass $m$ by local gravity $g$:
> $$W = mg \qquad \left(g_{\text{std}} = 9.807\text{ m/s}^2 = 32.174\text{ ft/s}^2 \text{ at sea level, } 45^\circ \text{ latitude}\right)$$
>
> **Unity conversion ratios** divide two equivalent representations of the same physical unit so the ratio equals $1$ (dimensionless) and can multiply any expression cleanly:
> $$\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2} = 1 \qquad \text{and} \qquad \frac{1\text{ lbf}}{32.174\text{ lbm}\cdot\text{ft/s}^2} = 1$$
>
> **Philippine Board / Traditional $g_c$ Notation:** Many board reviewers write Newton's second law and kinetic/potential energy with an explicit constant $g_c$:
> $$F = \frac{ma}{g_c}, \qquad \text{KE} = \frac{mV^2}{2g_c}, \qquad \text{PE} = \frac{mgz}{g_c}$$
> where $g_c = 1\text{ kg}\cdot\text{m/(N}\cdot\text{s}^2)$ in SI and $g_c = 32.174\text{ lbm}\cdot\text{ft/(lbf}\cdot\text{s}^2)$ in English units. The numerical result of dividing by $g_c$ equals that of multiplying by the unity conversion ratio.
>
> *(Çengel & Boles Ch. 1, §1–2, pp. 6, 9–10)*

> [!tip] Quick fact
> **Mass vs. Weight & Energy vs. Power:**
> - **Mass is invariant** across locations; **weight changes with $g$**. On the Moon ($g \approx \frac{1}{6}g_{\text{earth}}$), a $150\text{-lbf}$ astronaut weighs $25\text{ lbf}$ while keeping the same mass *(Çengel & Boles Ch. 1, p. 7)*.
> - At sea level on Earth, $1\text{ kg}$ weighs $9.807\text{ N} = 1\text{ kg}_f$, and $1\text{ lbm}$ weighs $1.00\text{ lbf}$. Never treat $\text{lbm}$ and $\text{lbf}$ as interchangeable when computing kinetic energy, potential energy, or pressure *(Çengel & Boles Ch. 1, p. 7)*.
> - **Energy vs. Power:** $1\text{ J} = 1\text{ N}\cdot\text{m}$ and $1\text{ kWh} = 3600\text{ kJ}$ are units of **energy**; $1\text{ W} = 1\text{ J/s}$ and $1\text{ hp} \approx 746\text{ W}$ are units of **power** (rate of energy transfer). A wind turbine generates $\text{kWh}$ per year, not "$\text{kW}$ per year" *(Çengel & Boles Ch. 1, pp. 7–8)*.
> - **Calorie & Btu:** $1\text{ Btu} = 1.0551\text{ kJ}$ raises $1\text{ lbm}$ of water at $68^\circ\text{F}$ by $1^\circ\text{F}$; $1\text{ cal} = 4.1868\text{ J}$ raises $1\text{ g}$ of water at $14.5^\circ\text{C}$ by $1^\circ\text{C}$ *(Çengel & Boles Ch. 1, p. 7)*.

![[1.1-02-force-units-lbm-vs-lbf.png|480]]
*Comparison of SI force ($1\text{ N}$) and English force ($1\text{ lbf}$), sea-level weights of unit masses, and unity conversion ratios. Adapted from Çengel & Boles, Figs. 1–7, 1–8, 1–10, and 1–15, pp. 6–9.*

### 2.2 Dimensional homogeneity

> [!info] Dimensional homogeneity
> **Dimensional homogeneity** requires that every additive term in a valid physical equation carry the exact same dimensions and units. A dimensionally inhomogeneous equation is always wrong, whereas a dimensionally homogeneous equation can still miss a dimensionless factor (such as $\frac{1}{2}$ or $\pi$).
>
> Example: In $E = U + \text{KE} + \text{PE}$, convert $\text{KE} = \frac{1}{2}mV^2$ from $\text{J}$ ($\text{kg}\cdot\text{m}^2/\text{s}^2$) to $\text{kJ}$ (divide by $1000$) before adding it to internal energy $U$ in $\text{kJ}$.
>
> *(Çengel & Boles Ch. 1, §1–2, pp. 8–9)*

> [!example] Worked Example 1. Electric Power Generation by a Wind Turbine (Çengel Example 1–1, p. 8)
> A school pays $\$0.12/\text{kWh}$ for electric power and installs a $30\text{-kW}$ wind turbine that operates $2200\text{ h/yr}$ at rated power. Determine the electric energy generated per year (in $\text{kWh}$ and $\text{kJ}$) and the annual cost savings.
>
> **Basis.** Steady rated output over $2200\text{ h/yr}$; unit electricity price $= \$0.12/\text{kWh}$.
>
> **Step 1. Compute annual electric energy in $\text{kWh}$.**
> $$\text{Total energy} = \dot{W} \cdot \Delta t$$
> $$\text{Total energy} = (30\text{ kW})(2200\text{ h}) = 66{,}000\text{ kWh}$$
>
> **Step 2. Compute annual monetary savings.**
> $$\text{Money saved} = (\text{Total energy})(\text{Unit price})$$
> $$\text{Money saved} = (66{,}000\text{ kWh})(\$0.12/\text{kWh}) = \$7920$$
>
> **Step 3. Express annual energy in $\text{kJ}$ using unity conversion ratios.**
> $$\text{Total energy} = (30\text{ kW})(2200\text{ h})\left(\frac{3600\text{ s}}{1\text{ h}}\right)\left(\frac{1\text{ kJ/s}}{1\text{ kW}}\right) = 2.38 \times 10^8\text{ kJ}$$
>
> > [!success] Answer
> > Annual electric energy $= 66{,}000\text{ kWh}$ ($2.38 \times 10^8\text{ kJ}$); annual savings $= \$7920$. *(Çengel & Boles Ch. 1, p. 8)*

> [!example] Worked Example 2. Obtaining Formulas from Unit Considerations (Çengel Example 1–2, p. 9)
> A tank is filled with oil whose density is $\rho = 850\text{ kg/m}^3$. If the volume of the tank is $V = 2\text{ m}^3$, determine the mass $m$ of oil in the tank.
>
> **Basis.** Oil is nearly incompressible, so $\rho$ is uniform throughout the tank.
>
> **Step 1. Match units to isolate mass in $\text{kg}$.**
> $$\left(\frac{\text{kg}}{\text{m}^3}\right)(\text{m}^3) = \text{kg} \implies m = \rho V$$
>
> **Step 2. Substitute given values with units.**
> $$m = \left(850\ \frac{\text{kg}}{\text{m}^3}\right)(2\text{ m}^3) = 1700\text{ kg}$$
>
> > [!success] Answer
> > $m = 1700\text{ kg}$. *(Çengel & Boles Ch. 1, p. 9)*

> [!example] Worked Example 3. Weight of One Pound-Mass and a Packaged Box (Çengel Example 1–3, p. 10)
> Using unity conversion ratios, (a) show that $1.00\text{ lbm}$ weighs $1.00\text{ lbf}$ at standard sea-level gravity ($g = 32.174\text{ ft/s}^2$), and (b) determine the actual weight in $\text{N}$ of a cereal box labeled "Net weight: One pound ($454\text{ g}$)" taking $m = 0.4536\text{ kg}$ and $g = 9.81\text{ m/s}^2$.
>
> **Basis.** Standard sea-level conditions; $1\text{ lbf} = 32.174\text{ lbm}\cdot\text{ft/s}^2$ and $1\text{ N} = 1\text{ kg}\cdot\text{m/s}^2$.
>
> **Step 1. Compute weight of $1.00\text{ lbm}$ in $\text{lbf}$.**
> $$W = mg\left(\frac{1\text{ lbf}}{32.174\text{ lbm}\cdot\text{ft/s}^2}\right)$$
> $$W = (1.00\text{ lbm})(32.174\text{ ft/s}^2)\left(\frac{1\text{ lbf}}{32.174\text{ lbm}\cdot\text{ft/s}^2}\right) = 1.00\text{ lbf}$$
>
> **Step 2. Compute weight of $453.6\text{ g}$ in $\text{N}$.**
> $$W = (453.6\text{ g})(9.81\text{ m/s}^2)\left(\frac{1\text{ kg}}{1000\text{ g}}\right)\left(\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2}\right) = 4.45\text{ N}$$[^cengel-cereal]
>
> > [!success] Answer
> > (a) $W = 1.00\text{ lbf}$; (b) $W = 4.45\text{ N}$. *(Çengel & Boles Ch. 1, p. 10)*

---

## 3. Systems, surroundings, and control volumes

> [!info] System, surroundings, and boundary
> - **System:** A quantity of matter or a region in space chosen for study.
> - **Surroundings:** The mass or region outside the system.
> - **Boundary:** The real or imaginary surface separating the system from its surroundings. It has zero thickness, contains no mass, occupies no volume, and may be fixed or movable.
>
> *(Çengel & Boles Ch. 1, §1–3, p. 10; Capote & Mandawe Ch. 1A, p. 2)*

Selecting the boundary carefully simplifies an analysis. Depending on whether mass can cross the boundary, systems fall into three classes *(Çengel & Boles Ch. 1, §1–3, pp. 10–12)*:

> [!info] Closed system (control mass)
> A **closed system** consists of a fixed amount of mass; no mass can cross its boundary ($m = \text{const}$). Energy in the form of heat or work may cross the boundary, and the volume need not stay constant (e.g., a piston-cylinder device with closed valves). A process occurring in a closed system is a **nonflow process**.
>
> *(Çengel & Boles Ch. 1, §1–3, pp. 10–11; Capote & Mandawe Ch. 1A, p. 2)*

> [!info] Isolated system
> An **isolated system** is a special case of a closed system in which neither mass nor energy (heat or work) can cross the boundary. Both total mass and total energy inside remain strictly constant (e.g., an idealized perfectly insulated rigid tank, or the universe as a whole).
>
> *(Çengel & Boles Ch. 1, §1–3, p. 11; Capote & Mandawe Ch. 1A, p. 2)*

In a piston-cylinder device enclosing gas, the inner surfaces of the cylinder and piston form the boundary. Because no mass crosses this surface, the gas is a closed system even while the piston face is a moving boundary during heating *(Çengel & Boles Ch. 1, §1–3, p. 11)*.

![[Pasted image 20250618225052.png|480]]
*A closed system (fixed 2 kg mass of gas) with fixed cylinder walls and a moving piston boundary expanding from $1\text{ m}^3$ to $1.5\text{ m}^3$. Çengel & Boles, Fig. 1–20, p. 11.*

> [!info] Open system (control volume)
> An **open system**, or **control volume (CV)**, is a chosen region in space across whose boundaries both mass and energy can pass. Its boundary is called the **control surface**, which can have real parts (solid walls) and imaginary parts (inlet and exit flow cross-sections), and can be fixed or involve a moving boundary.
>
> Examples: Turbines, compressors, pumps, nozzles, heat exchangers, and water heaters.
>
> *(Çengel & Boles Ch. 1, §1–3, pp. 11–12)*

![[Pasted image 20250618225151.png|480]]
*A control volume enclosing a nozzle: the inner metal wall forms the real boundary and the inlet/exit planes form the imaginary boundaries. Çengel & Boles, Fig. 1–21a, p. 11.*

> [!tip] Quick fact
> **Conservation of Mass Bridge (see [[First Law for Open Systems (Control Volumes)]]):**
> For any control volume over an interval, mass entering equals mass leaving plus stored mass change:
> $$m_1 = m_2 + \Delta m \qquad (\text{rate form: } \dot{m}_{\text{in}} - \dot{m}_{\text{out}} = dm_{\text{CV}}/dt)$$
> Under **steady flow** ($\Delta m = 0$), mass flow rate is constant through every section:
> $$\dot{m}_1 = \dot{m}_2 \implies \rho_1 A_1 V_1 = \rho_2 A_2 V_2$$
> where $A$ is cross-sectional area ($\text{m}^2$), $V$ is mean velocity ($\text{m/s}$), and $\rho$ is fluid density ($\text{kg/m}^3$).
> *(Capote & Mandawe Ch. 1A, p. 3)*

---

## 4. Properties of a system and the continuum

> [!info] Property
> A **property** is any observable or calculable characteristic of a system, such as pressure $P$, temperature $T$, volume $V$, mass $m$, viscosity $\mu$, thermal conductivity $k$, velocity, or elevation.
>
> *(Çengel & Boles Ch. 1, §1–4, p. 12)*

To test whether a property is intensive or extensive, divide the system into two equal parts with an imaginary partition *(Çengel & Boles Ch. 1, §1–4, p. 12)*:

> [!info] Intensive, extensive, and specific properties
> - **Intensive properties** are independent of the mass or size of the system; each half retains the original value (e.g., $T$, $P$, $\rho$).
> - **Extensive properties** depend on the size or extent of the system; each half has half the original value (e.g., mass $m$, total volume $V$, total internal energy $U$, total enthalpy $H$, total momentum).
> - **Specific properties** are extensive properties divided by total mass ($v = V/m$, $u = U/m$, $h = H/m$, $e = E/m$). Because dividing two extensive quantities cancels mass dependence, **all specific properties are intensive**.
>
> Convention: Uppercase letters denote extensive properties (with $m$ as the main exception); lowercase letters denote intensive properties (with $P$ and $T$ as the main exceptions).
>
> *(Çengel & Boles Ch. 1, §1–4, p. 12)*

![[1.1-03-intensive-vs-extensive.png|480]]
*(a) Partition criterion separating intensive and extensive properties, and (b) molecular spacing vs. the continuum validity criterion ($L_{\text{system}} \gg \lambda$). Adapted from Çengel & Boles, Figs. 1–23 and 1–24, pp. 12–13.*

> [!info] Continuum idealization
> The **continuum** model disregards discrete atomic gaps and treats matter as continuous, homogeneous substance with no voids, allowing properties such as $\rho$, $P$, and $T$ to be defined as smooth point functions in space.
>
> **Validity limit:** The continuum model holds whenever the characteristic length of the system ($L$) is much larger than the molecular **mean free path** ($\lambda$). For oxygen at $1\text{ atm}$ and $20^\circ\text{C}$, $1\text{ mm}^3$ holds $\approx 3 \times 10^{16}$ molecules with $\lambda = 6.3 \times 10^{-8}\text{ m}$ ($\approx 200$ molecular diameters), so continuum holds easily. At $100\text{ km}$ altitude or in ultra-high vacuum where $\lambda \approx 0.1\text{ m}$, continuum breaks down and rarefied-gas theory is required.
>
> *(Çengel & Boles Ch. 1, §1–4, pp. 12–13)*

---

## 5. Density, specific volume, specific gravity, and specific weight

> [!info] Density and specific volume
> **Density** ($\rho$) is mass per unit volume, and **specific volume** ($v$) is volume per unit mass (the reciprocal of density):
> $$\rho = \frac{m}{V} \quad \left(\text{kg/m}^3\right), \qquad v = \frac{V}{m} = \frac{1}{\rho} \quad \left(\text{m}^3/\text{kg}\right)$$
> Differential form for non-uniform media: $\rho = dm/dV$.
>
> *(Çengel & Boles Ch. 1, §1–5, p. 13)*

For **gases**, density is roughly proportional to pressure and inversely proportional to absolute temperature ($\rho \propto P/T$). **Liquids and solids** are nearly incompressible: at $20^\circ\text{C}$, increasing water pressure 100-fold from $1\text{ atm}$ to $100\text{ atm}$ raises its density from $998\text{ kg/m}^3$ to only $1003\text{ kg/m}^3$ ($+0.5\%$). Heating water at $1\text{ atm}$ from $20^\circ\text{C}$ to $75^\circ\text{C}$ lowers its density from $998\text{ kg/m}^3$ to $975\text{ kg/m}^3$ ($-2.3\%$) *(Çengel & Boles Ch. 1, §1–5, p. 13)*.

> [!info] Specific gravity (relative density) and specific weight
> **Specific gravity** ($\text{SG}$) is the dimensionless ratio of a substance's density to the density of a reference substance at a specified temperature—for liquids and solids, water at $4^\circ\text{C}$ ($\rho_{\text{H}_2\text{O}} = 1000\text{ kg/m}^3 = 1\text{ g/cm}^3 = 1\text{ kg/L} = 62.4\text{ lbm/ft}^3$):
> $$\text{SG} = \frac{\rho}{\rho_{\text{H}_2\text{O}}}$$
>
> **Specific weight** ($\gamma_s$ or $\gamma$) is the weight of a unit volume of a substance:
> $$\gamma_s = \rho g \quad \left(\text{N/m}^3 \text{ or } \text{lbf/ft}^3\right)$$
>
> *(Çengel & Boles Ch. 1, §1–5, p. 14)*

> [!tip] Quick fact
> In SI units, the numerical value of $\text{SG}$ equals the density in $\text{g/cm}^3$ or $\text{kg/L}$ (and equals $0.001\,\rho$ in $\text{kg/m}^3$). Substances with $\text{SG} < 1$ float on water; substances with $\text{SG} > 1$ sink. At $0^\circ\text{C}$, $\text{SG}_{\text{Hg}} = 13.6$, so $\rho_{\text{Hg}} = 13{,}600\text{ kg/m}^3$ *(Çengel & Boles Ch. 1, p. 14)*.

| Substance (at $0^\circ\text{C}$) | Specific Gravity ($\text{SG}$) | Density ($\text{kg/m}^3$) |
|---|---|---|
| Water ($4^\circ\text{C}$ reference) | $1.0$ | $1000$ |
| Blood | $1.05$ | $1050$ |
| Seawater | $1.025$ | $1025$ |
| Gasoline | $0.7$ | $700$ |
| Ethyl alcohol | $0.79$ | $790$ |
| Mercury | $13.6$ | $13{,}600$ |
| Ice | $0.92$ | $920$ |
| Gold | $19.2$ | $19{,}200$ |
| Air (at $1\text{ atm}$) | $0.0013$ | $1.3$ |

*(Çengel & Boles Ch. 1, Table 1–3, p. 14)*

![[1.1-04-density-specific-gravity.png|480]]
*(a) Density–specific volume reciprocal relation and (b) specific gravities of common substances at $0^\circ\text{C}$ relative to water ($\text{SG} = 1.0$). Data from Çengel & Boles, Fig. 1–25 & Table 1–3, pp. 13–14.*

> [!example] Worked Example 4. Mass and Specific Weight of a Cylindrical Tank Fluid (Board-Format Example on Çengel §1–5 Relations)
> A vertical cylindrical storage tank with an inside diameter of $1.20\text{ m}$ and height of $2.50\text{ m}$ is filled completely with ethyl alcohol ($\text{SG} = 0.79$) at sea level ($g = 9.807\text{ m/s}^2$). Determine (a) the density ($\text{kg/m}^3$), (b) specific volume ($\text{m}^3/\text{kg}$), (c) specific weight ($\text{N/m}^3$), and (d) total mass ($\text{kg}$) and weight ($\text{kN}$) of the alcohol.
>
> **Basis.** Incompressible liquid at $0^\circ\text{C}$; reference $\rho_{\text{H}_2\text{O}} = 1000\text{ kg/m}^3$.
>
> **Step 1. Compute density and specific volume.**
> $$\rho = \text{SG}\cdot\rho_{\text{H}_2\text{O}} = (0.79)(1000\text{ kg/m}^3) = 790\text{ kg/m}^3$$
> $$v = \frac{1}{\rho} = \frac{1}{790\text{ kg/m}^3} = 0.001266\text{ m}^3/\text{kg}$$
>
> **Step 2. Compute specific weight.**
> $$\gamma_s = \rho g = (790\text{ kg/m}^3)(9.807\text{ m/s}^2)\left(\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2}\right) = 7748\text{ N/m}^3$$
>
> **Step 3. Compute tank volume, mass, and total weight.**
> $$V = \frac{\pi}{4}D^2 H = \frac{\pi}{4}(1.20\text{ m})^2(2.50\text{ m}) = 2.827\text{ m}^3$$
> $$m = \rho V = (790\text{ kg/m}^3)(2.827\text{ m}^3) = 2234\text{ kg}$$
> $$W = \gamma_s V = (7747.5\text{ N/m}^3)(2.8274\text{ m}^3)\left(\frac{1\text{ kN}}{1000\text{ N}}\right) = 21.9\text{ kN}$$
>
> > [!success] Answer
> > (a) $\rho = 790\text{ kg/m}^3$; (b) $v = 1.27 \times 10^{-3}\text{ m}^3/\text{kg}$; (c) $\gamma_s = 7748\text{ N/m}^3$; (d) $m = 2234\text{ kg}$, $W = 21.9\text{ kN}$.

---

## 6. State, thermodynamic equilibrium, and the state postulate

> [!info] State
> The **state** of a system is its complete condition as described by the set of fixed values of all its properties. If even a single property changes, the system changes to a different state.
>
> *(Çengel & Boles Ch. 1, §1–6, p. 14)*

Classical thermodynamics analyzes **equilibrium states**—conditions of balance with no unbalanced internal potentials or driving forces *(Çengel & Boles Ch. 1, §1–6, p. 14)*:

> [!info] Thermodynamic equilibrium
> A system is in **thermodynamic equilibrium** only when all relevant equilibrium conditions hold simultaneously:
> - **Thermal equilibrium:** Temperature is uniform throughout the system (no temperature gradient, so no internal heat transfer).
> - **Mechanical equilibrium:** Pressure does not change with time at any point (hydrostatic pressure variation with elevation due to gravity is balanced by fluid weight and is usually negligible in gas systems).
> - **Phase equilibrium:** In a multiphase system, the mass of each phase reaches an equilibrium level and stays constant.
> - **Chemical equilibrium:** Chemical composition does not change with time (no net chemical reactions occur).
>
> *(Çengel & Boles Ch. 1, §1–6, pp. 14–15)*

> [!info] State postulate and simple compressible system
> **State postulate:** The thermodynamic state of a **simple compressible system** is completely specified by **two independent, intensive properties**.
>
> A **simple compressible system** experiences no significant electrical, magnetic, gravitational, motion, or surface-tension effects (external force fields are negligible; if gravity or motion matters, one extra property such as elevation $z$ or velocity $V$ must be added per active effect).
>
> Two properties are **independent** if one can be varied while the other is held constant.
>
> *(Çengel & Boles Ch. 1, §1–6, p. 15)*

> [!tip] Quick fact
> **The Two-Phase Trap on the State Postulate:**
> Temperature $T$ and pressure $P$ are independent for a **single-phase** system (e.g., dry air or superheated steam), so $(T, P)$ fixes the state. During a **phase-change process** (saturated liquid–vapor mixture), $T = T_{\text{sat}}(P)$—varying $P$ forces $T$ to change (water boils at $100^\circ\text{C}$ at $1\text{ atm}$, lower on a mountain). Thus $(T, P)$ are **dependent** in a two-phase mixture and cannot fix the state; pair either $T$ or $P$ with specific volume $v$ or quality $x$ instead (see [[Properties of Pure Compressible Substances]]). *(Çengel & Boles Ch. 1, §1–6, p. 15)*

![[1.1-05-state-postulate-equilibrium.png|480]]
*(a) Distinct thermodynamic states and attainment of thermal equilibrium; (b) why $(T, P)$ fixes a single-phase state but fails to fix a two-phase saturation state. Adapted from Çengel & Boles, Figs. 1–26 to 1–28, pp. 14–15.*

---

## 7. Processes, paths, and cycles

> [!info] Process and path
> - **Process:** Any change a system undergoes from one equilibrium state to another.
> - **Path:** The continuous series of states through which a system passes during a process. Specifying a process completely requires its initial state, final state, path, and boundary interactions.
>
> *(Çengel & Boles Ch. 1, §1–7, p. 15)*

> [!info] Quasi-static (quasi-equilibrium) process
> A **quasi-equilibrium (quasi-static) process** proceeds slowly enough that the system stays infinitesimally close to an equilibrium state at all times, so properties remain uniform throughout the system at each instant.
>
> Engineers use quasi-equilibrium processes as ideal benchmarks because (1) their continuous paths can be plotted on $P\text{-}V$ or $T\text{-}s$ diagrams (solid lines; nonquasi-equilibrium processes are drawn as dashed lines), and (2) work-producing devices deliver maximum work along quasi-equilibrium paths.
>
> *(Çengel & Boles Ch. 1, §1–7, p. 16)*

When a piston compresses gas abruptly, molecules pile up ahead of the piston face, creating a high-pressure zone and breaking internal equilibrium (a nonquasi-equilibrium process). Moving the piston slowly lets molecules redistribute continuously *(Çengel & Boles Ch. 1, §1–7, p. 16)*.

![[Pasted image 20250713195241.png|480]]
*Comparison of (a) slow quasi-equilibrium compression and (b) rapid nonquasi-equilibrium compression in a piston-cylinder device. Çengel & Boles, Fig. 1–30, p. 16.*

> [!info] Common named processes and cycles
> The prefix **iso-** denotes a property held constant throughout the process:
> - **Isothermal:** constant temperature ($T = \text{const}$).
> - **Isobaric:** constant pressure ($P = \text{const}$).
> - **Isochoric (isometric):** constant specific volume ($v = \text{const}$; constant $V$ for a fixed mass).
> - **Adiabatic:** zero heat transfer across the boundary ($Q = 0$).
> - **Isentropic:** constant entropy ($s = \text{const}$; an internally reversible adiabatic process).
> - **Thermodynamic cycle:** A sequence of processes whose final state returns identically to its initial state. Over any complete cycle, the net change in every property is zero ($\Delta U = 0$, $\Delta H = 0$, $\Delta P = 0$), while path functions are generally nonzero ($W_{\text{net}} = Q_{\text{net}}$).
>
> *(Çengel & Boles Ch. 1, §1–7, p. 16; Capote & Mandawe Ch. 1A, p. 13–23)*

![[1.1-06-process-paths-and-cycle.png|480]]
*(a) Solid quasi-equilibrium path vs. dashed nonquasi-equilibrium representation on a $P\text{-}V$ diagram, and (b) a closed cycle combining isobaric, isochoric, and isothermal paths.*

### 7.1 Steady-flow vs. transient processes

> [!info] Steady vs. uniform, steady-flow, and transient processes
> - **Steady** means no change with **time** at any fixed point ($\partial / \partial t = 0$). **Uniform** means no change with **position** over a specified region.
> - **Steady-flow process:** Fluid flows steadily through a control volume; properties may vary from inlet to outlet, but at every fixed location they stay constant in time, so total control-volume mass $m_{\text{CV}}$ and total energy $E_{\text{CV}}$ remain constant ($\dot{m}_{\text{in}} = \dot{m}_{\text{out}}$). Continuous devices (turbines, compressors, pumps, nozzles, boilers, heat exchangers) operate near steady-flow; cyclic reciprocating machines are analyzed as steady-flow using time-averaged values.
> - **Transient (unsteady-flow) process:** Conditions inside the control volume change with time ($\dot{m}_{\text{in}} \neq \dot{m}_{\text{out}}$), as in charging or discharging a pressurized tank.
>
> *(Çengel & Boles Ch. 1, §1–7, p. 17)*

![[Pasted image 20250713200026.png|480]]
*Spatial temperature distribution inside a steady-flow control volume remains unchanged between 1 PM and 3 PM. Çengel & Boles, Fig. 1–32, p. 17.*

![[Pasted image 20250713200115.png|480]]
*Under steady-flow conditions, total mass $m_{\text{CV}}$ and total energy $E_{\text{CV}}$ inside the control volume remain constant. Çengel & Boles, Fig. 1–33, p. 17.*

> [!note] Bridge to closed-system and steady-flow work integrals (see [[Energy, Work, Heat, and the First Law for Closed Systems]])
> For quasi-equilibrium boundary and steady-flow processes, the general work integrals are:
> $$W_n = \int_1^2 P\,dV \quad \xrightarrow{\ P=C\ } \quad W_n = P(V_2 - V_1), \qquad W_s = -\int_1^2 V\,dP \quad \xrightarrow{\ V=C\ } \quad W_s = V(P_1 - P_2)$$
> The closed forms $P(V_2 - V_1)$ and $V(P_1 - P_2)$ apply only when $P$ is constant (nonflow) or $V$ is constant (steady-flow) respectively; they are special cases, not general definitions.[^closed-work-special] *(Capote & Mandawe Ch. 1A, p. 3)*

---

## 8. Pressure: absolute, gage, vacuum, and variation with depth

> [!info] Pressure
> **Pressure** ($P$) is the normal compressive force exerted by a fluid per unit area. Unlike stress in solids (a tensor), fluid pressure at a point is a **scalar** acting equally in all directions.
> $$P = \frac{F_n}{A} \qquad \left(1\text{ Pa} = 1\text{ N/m}^2\right)$$
>
> *(Çengel & Boles Ch. 1, §1–9, p. 22)*

Because $1\text{ Pa}$ is tiny for engineering equipment, calculations commonly use $\text{kPa}$ ($10^3\text{ Pa}$), $\text{MPa}$ ($10^6\text{ Pa}$), $\text{bar}$, $\text{atm}$, $\text{kg}_f/\text{cm}^2$, and $\text{psi}$ ($\text{lbf/in}^2$).

> [!tip] Quick fact
> **Standard Atmospheric Pressure ($1\text{ atm}$) Equivalents:**
> $$\begin{aligned}
> 1\text{ atm} &= 101.325\text{ kPa} = 101{,}325\text{ Pa} = 1.01325\text{ bar} \\
> &= 14.696\text{ psi} \approx 14.7\text{ psi} = 1.033\text{ kg}_f/\text{cm}^2 \\
> &= 760\text{ mmHg} = 760\text{ torr} = 29.92\text{ in.Hg} \\
> &= 1.01325 \times 10^6\text{ dyne/cm}^2 = 0\text{ kPag} = 0\text{ psig}
> \end{aligned}$$
> Also note $1\text{ bar} = 100\text{ kPa} = 0.1\text{ MPa}$ and $1\text{ kg}_f/\text{cm}^2 = 98.0665\text{ kPa} = 0.9807\text{ bar} = 14.223\text{ psi} = 0.9679\text{ atm}$.[^1033-kgf] *(Çengel & Boles Ch. 1, p. 22; Capote & Mandawe Ch. 1A, p. 2)*

### 8.1 Absolute, gage, and vacuum pressure

Most mechanical and electronic gages are vented to the ambient atmosphere and read zero when open to air, so they report pressure relative to local atmospheric pressure $P_{\text{atm}}$ *(Çengel & Boles Ch. 1, §1–9, p. 23; Capote & Mandawe Ch. 1A, p. 2)*:

> [!info] Absolute, gage, and vacuum pressures
> - **Absolute pressure ($P_{\text{abs}}$):** True pressure measured above absolute zero (perfect vacuum). Thermodynamic tables and ideal-gas relations always require absolute pressure.
> - **Gage pressure ($P_{\text{gage}}$):** Pressure above local atmospheric pressure ($P_{\text{abs}} > P_{\text{atm}}$):
>   $$P_{\text{gage}} = P_{\text{abs}} - P_{\text{atm}} \implies P_{\text{abs}} = P_{\text{atm}} + P_{\text{gage}}$$
> - **Vacuum pressure ($P_{\text{vac}}$):** Magnitude of pressure below local atmospheric pressure ($P_{\text{abs}} < P_{\text{atm}}$):
>   $$P_{\text{vac}} = P_{\text{atm}} - P_{\text{abs}} \implies P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}}$$
>
> Note: When reported as a signed gage pressure, vacuum corresponds to a negative gage value; perfect vacuum at standard atmosphere is $-101.325\text{ kPag}$ ($-14.7\text{ psig}$). Units often carry `a` (psia, kPaa) or `g` (psig, kPag).
>
> *(Çengel & Boles Ch. 1, §1–9, p. 23; Capote & Mandawe Ch. 1A, p. 2)*

![[thermo-01-pressure-scales.png|480]]
*Reference datum diagram connecting absolute pressure ($P_{\text{abs}} = 0$ at perfect vacuum), local atmospheric pressure $P_{\text{atm}}$, positive gage pressure, and vacuum pressure.*

> [!example] Worked Example 5. Absolute Pressure of a Vacuum Chamber (Çengel Example 1–5, p. 24)
> A vacuum gage connected to a chamber reads $5.8\text{ psi}$ at a location where local atmospheric pressure is $14.5\text{ psi}$. Determine the absolute pressure inside the chamber.
>
> **Basis.** Vacuum reading $P_{\text{vac}} = 5.8\text{ psi}$ indicates pressure *below* local $P_{\text{atm}} = 14.5\text{ psia}$.
>
> **Step 1. Subtract vacuum pressure from local atmospheric pressure.**
> $$P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}}$$
> $$P_{\text{abs}} = 14.5\text{ psia} - 5.8\text{ psi} = 8.7\text{ psia}$$
>
> > [!success] Answer
> > $P_{\text{abs}} = 8.7\text{ psia}$. *(Çengel & Boles Ch. 1, p. 24)*

### 8.2 Variation of pressure with depth and Pascal's law

In a static fluid, pressure is uniform horizontally but increases downward because deeper layers support the weight of fluid above them. A vertical force balance on a fluid element of thickness $\Delta z = z_2 - z_1$ (with $z$ positive upward) gives *(Çengel & Boles Ch. 1, §1–9, pp. 24–25)*:

$$\Delta P = P_2 - P_1 = -\rho g\,\Delta z = -\gamma_s\,\Delta z$$

or, written without sign ambiguity between any two points in the same continuous static fluid:

$$P_{\text{below}} = P_{\text{above}} + \rho g|\Delta z| = P_{\text{above}} + \gamma_s|\Delta z|$$

For a liquid with a free surface open to the atmosphere, at depth $h$ below the surface:

$$P = P_{\text{atm}} + \rho gh \qquad \text{and} \qquad P_{\text{gage}} = \rho gh$$

When density varies significantly with elevation (deep oceans, atmosphere, stratified solar ponds), integrate the differential relation:

$$\frac{dP}{dz} = -\rho g \implies P_2 - P_1 = -\int_1^2 \rho g\,dz$$

> [!tip] Quick fact
> **Hydrostatic Rules & Gas Column Simplification:**
> - Across small or moderate heights (inside a room or pressure vessel), pressure variation in a **gas** is negligible because $\rho_{\text{gas}}$ is very small (air in a $5\text{-m}$ room varies by less than $0.06\text{ kPa}$, though Fig. 1–44 exaggerates the concept; exact $\rho g h \approx 1.2 \times 9.81 \times 5 = 59\text{ Pa}$).
> - **Stevin's horizontal-plane principle:** Pressure is identical at all points on the same horizontal plane provided they are interconnected through the **same continuous static fluid**—regardless of vessel shape. If separated by an isolated pocket of a different fluid (e.g., mercury), the pressures across the break are **not** equal *(Çengel & Boles Ch. 1, pp. 25–26)*.

> [!info] Pascal's law
> **Pascal's law** states that pressure applied to a confined incompressible fluid increases the pressure throughout the fluid by the same amount. For a hydraulic press or lift with two pistons at the same elevation ($P_1 = P_2$):
> $$\frac{F_1}{A_1} = \frac{F_2}{A_2} \implies \frac{F_2}{F_1} = \frac{A_2}{A_1}$$
> where $A_2/A_1$ is the **ideal mechanical advantage**. With $A_2/A_1 = 100$, a $1000\text{-kg}$ car is lifted by an input force of $10\text{ kg}_f = 98.1\text{ N}$.[^cengel-jack]
>
> *(Çengel & Boles Ch. 1, §1–9, p. 26)*

![[1.1-07-hydrostatic-pressure-pascal.png|480]]
*(a) Hydrostatic equality along a horizontal plane within a single continuous fluid ($P_A = P_B = P_C$) and (b) Pascal's hydraulic lift multiplying force by the piston area ratio $A_2/A_1$. Adapted from Çengel & Boles, Figs. 1–46 and 1–47, p. 26.*

---

## 9. Pressure measurement devices: barometers, manometers, and gages

### 9.1 The barometer

> [!info] Barometer
> A **barometer** measures local atmospheric (barometric) pressure by inverting a mercury-filled tube into an open mercury reservoir. Neglecting the tiny mercury vapor pressure at the top of the closed tube ($P_C \approx 0$), vertical force equilibrium gives:
> $$P_{\text{atm}} = \rho_{\text{Hg}} g h$$
> Tube cross-sectional area and tube length do not affect column height $h$ (provided diameter is large enough to avoid capillary surface tension).
>
> *(Çengel & Boles Ch. 1, §1–10, p. 27)*

Standard atmospheric pressure is defined as the pressure produced by a $760\text{-mm}$ ($29.92\text{-in}$) mercury column at $0^\circ\text{C}$ ($\rho_{\text{Hg}} = 13{,}595\text{ kg/m}^3$) under standard gravity ($g = 9.807\text{ m/s}^2$). One millimeter of mercury is $1\text{ torr} = 133.3\text{ Pa}$. Using water instead of mercury would require a column $\approx 10.3\text{ m}$ tall *(Çengel & Boles Ch. 1, §1–10, p. 27)*.

Because atmospheric pressure is the weight of the air column above a site, $P_{\text{atm}}$ falls with altitude: $101.325\text{ kPa}$ at sea level, $89.88\text{ kPa}$ at $1000\text{ m}$, $83.4\text{ kPa}$ at $1610\text{ m}$ (Denver), and $54.05\text{ kPa}$ at $5000\text{ m}$. Lower air density at altitude reduces naturally aspirated engine power and fan mass flow rate *(Çengel & Boles Ch. 1, §1–10, pp. 27–28)*.

> [!example] Worked Example 6. Measuring Atmospheric Pressure with a Barometer (Çengel Example 1–6, p. 28)
> Determine the atmospheric pressure at a site where the barometer reads $740\text{ mmHg}$, $g = 9.805\text{ m/s}^2$, and mercury at $10^\circ\text{C}$ has $\rho = 13{,}570\text{ kg/m}^3$.
>
> **Basis.** Mercury vapor pressure at top of tube is negligible ($P_{\text{vapor}} \approx 0$).
>
> **Step 1. Convert column height to meters and apply $P_{\text{atm}} = \rho gh$.**
> $$h = 740\text{ mm} = 0.740\text{ m}$$
> $$P_{\text{atm}} = (13{,}570\text{ kg/m}^3)(9.805\text{ m/s}^2)(0.740\text{ m})\left(\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2}\right)\left(\frac{1\text{ kPa}}{1000\text{ N/m}^2}\right) = 98.5\text{ kPa}$$
>
> > [!success] Answer
> > $P_{\text{atm}} = 98.5\text{ kPa}$. *(Çengel & Boles Ch. 1, p. 28)*

> [!example] Worked Example 7. Gravity-Driven Flow from an IV Bottle (Çengel Example 1–7, pp. 28–29)
> An IV bottle open to the atmosphere holds fluid of density $\rho = 1020\text{ kg/m}^3$. (a) If the fluid and blood pressures balance when the bottle surface is $1.20\text{ m}$ above the arm, find the gage pressure of the blood. (b) How high must the bottle be placed to produce a gage pressure of $20\text{ kPa}$ at arm level? Take $g = 9.81\text{ m/s}^2$.
>
> **Basis.** Incompressible IV fluid; open top surface at $P_{\text{atm}}$; no flow (static balance) in (a).
>
> **Step 1. Find gage blood pressure at $h = 1.20\text{ m}$.**
> $$P_{\text{gage, arm}} = \rho g h$$
> $$P_{\text{gage, arm}} = (1020\text{ kg/m}^3)(9.81\text{ m/s}^2)(1.20\text{ m})\left(\frac{1\text{ kN}}{1000\text{ kg}\cdot\text{m/s}^2}\right)\left(\frac{1\text{ kPa}}{1\text{ kN/m}^2}\right) = 12.0\text{ kPa}$$
>
> **Step 2. Solve for required elevation $h$ at $P_{\text{gage, arm}} = 20\text{ kPa}$.**
> $$h = \frac{P_{\text{gage, arm}}}{\rho g}$$
> $$h = \frac{20\text{ kPa}}{(1020\text{ kg/m}^3)(9.81\text{ m/s}^2)}\left(\frac{1000\text{ kg}\cdot\text{m/s}^2}{1\text{ kN}}\right)\left(\frac{1\text{ kN/m}^2}{1\text{ kPa}}\right) = 2.00\text{ m}$$
>
> > [!success] Answer
> > (a) $P_{\text{gage, arm}} = 12.0\text{ kPa}$; (b) $h = 2.00\text{ m}$. *(Çengel & Boles Ch. 1, pp. 28–29)*

> [!example] Worked Example 8. Hydrostatic Pressure in a Solar Pond with Variable Density (Çengel Example 1–8, pp. 29–30)
> A salt-gradient solar pond has a constant-density surface zone of thickness $h_1 = 0.8\text{ m}$ ($\rho_0 = 1040\text{ kg/m}^3$) above a gradient zone of thickness $H = 4\text{ m}$ where brine density varies with downward coordinate $s$ as $\rho(s) = \rho_0\sqrt{1 + \tan^2\left(\frac{\pi s}{4H}\right)}$. Calculate the gage pressure at the bottom of the gradient zone ($s = H = 4\text{ m}$). Take $g = 9.81\text{ m/s}^2$.
>
> **Basis.** Constant density in the surface zone ($0.8\text{ m}$); variable density from $s = 0$ (point 1) to $s = 4\text{ m}$ (point 2).
>
> **Step 1. Compute gage pressure at the bottom of the surface zone (point 1).**
> $$P_1 = \rho_0 g h_1 = (1040\text{ kg/m}^3)(9.81\text{ m/s}^2)(0.8\text{ m})\left(\frac{1\text{ kPa}}{1000\text{ kg/(m}\cdot\text{s}^2)}\right) = 8.162\text{ kPa}$$
>
> **Step 2. Integrate $dP = \rho(s) g\,ds$ across the gradient zone.**
> $$P_2 - P_1 = \int_0^H \rho_0 g\sqrt{1 + \tan^2\left(\frac{\pi s}{4H}\right)}\,ds = \int_0^H \rho_0 g\sec\left(\frac{\pi s}{4H}\right)\,ds$$
> $$P_2 = P_1 + \rho_0 g\left(\frac{4H}{\pi}\right)\sinh^{-1}\left[\tan\left(\frac{\pi s}{4H}\right)\right]_0^H$$
>
> **Step 3. Evaluate at $s = H = 4\text{ m}$ (note $\tan(\pi/4) = 1$, $\sinh^{-1}(1) = 0.88137$).**
> $$P_2 = 8.162\text{ kPa} + (1040\text{ kg/m}^3)(9.81\text{ m/s}^2)\left(\frac{16\text{ m}}{\pi}\right)\sinh^{-1}(1)\left(\frac{1\text{ kPa}}{1000\text{ kg/(m}\cdot\text{s}^2)}\right) = 54.0\text{ kPa (gage)}$$
>
> > [!success] Answer
> > $P_2 = 54.0\text{ kPa (gage)}$ (compared with $49.0\text{ kPa}$ if density had remained constant at $1040\text{ kg/m}^3$). *(Çengel & Boles Ch. 1, pp. 29–30)*

![[1.1-10-solar-pond-pressure.png|480]]
*Gage pressure vs. depth in the solar pond gradient zone (Worked Example 1–8) for variable brine density and constant density. Adapted from Çengel & Boles, Fig. 1–53, p. 30.*

### 9.2 Manometers (simple, differential, and multifluid)

> [!info] Manometer
> A **manometer** is a U-tube (vertical or inclined for finer resolution) filled with one or more immiscible fluids (mercury, water, oil, alcohol) that measures small to moderate pressure differences via fluid column height $h$. For a single open U-tube attached to a gas tank:
> $$P_{\text{tank}} = P_{\text{atm}} + \rho gh$$
> For a **differential manometer** (manometer fluid density $\rho_2$) measuring pressure drop across a pipe section carrying fluid of density $\rho_1$:
> $$P_1 - P_2 = (\rho_2 - \rho_1)gh \qquad (\text{if flowing fluid is a gas, } \rho_1 \ll \rho_2 \implies P_1 - P_2 \approx \rho_2 gh)$$
>
> *(Çengel & Boles Ch. 1, §1–10, pp. 30–32)*

> [!tip] Quick fact
> **Three-Step Multifluid Manometer Walking Rule:**
> 1. Start at one end where pressure is known (or the unknown $P_1$).
> 2. **Add** $\rho gh$ when moving **downward** through a fluid column; **subtract** $\rho gh$ when moving **upward**.
> 3. Jump horizontally at the same elevation **only within the same continuous static fluid** (Pascal's law), and equate the running sum to the pressure at the other end. *(Çengel & Boles Ch. 1, pp. 31–32)*

![[1.1-08-barometer-and-manometer.png|480]]
*(a) Torricelli mercury barometer and (b) differential U-tube manometer across a flow restriction. Adapted from Çengel & Boles, Figs. 1–48 and 1–58, pp. 27, 32.*

> [!example] Worked Example 9. Measuring Gas Pressure with a Manometer (Çengel Example 1–9, p. 31)
> A manometer filled with oil ($\text{SG} = 0.85$) measures the pressure of gas in a tank. If the column height is $h = 55\text{ cm}$ and local atmospheric pressure is $96\text{ kPa}$, determine the absolute pressure in the tank. Take $g = 9.81\text{ m/s}^2$.
>
> **Basis.** Gas density is negligible compared with manometer oil density; $\rho_{\text{H}_2\text{O}} = 1000\text{ kg/m}^3$.
>
> **Step 1. Convert $\text{SG}$ to density and $h$ to meters.**
> $$\rho = \text{SG}\cdot\rho_{\text{H}_2\text{O}} = (0.85)(1000\text{ kg/m}^3) = 850\text{ kg/m}^3$$
> $$h = 55\text{ cm} = 0.55\text{ m}$$
>
> **Step 2. Apply $P = P_{\text{atm}} + \rho gh$.**
> $$P = 96\text{ kPa} + (850\text{ kg/m}^3)(9.81\text{ m/s}^2)(0.55\text{ m})\left(\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2}\right)\left(\frac{1\text{ kPa}}{1000\text{ N/m}^2}\right) = 100.6\text{ kPa}$$
>
> > [!success] Answer
> > $P_{\text{abs}} = 100.6\text{ kPa}$ ($P_{\text{gage}} = 4.6\text{ kPa}$). *(Çengel & Boles Ch. 1, p. 31)*

> [!example] Worked Example 10. Multifluid Manometer on a Pressurized Tank (Çengel Example 1–10 & 1–12, pp. 32–33, 38–39)
> Water in a tank is pressurized by air and connected to a multifluid manometer containing water ($\rho_w = 1000\text{ kg/m}^3$), oil ($\rho_{\text{oil}} = 850\text{ kg/m}^3$), and mercury ($\rho_{\text{Hg}} = 13{,}600\text{ kg/m}^3$) with $h_1 = 0.1\text{ m}$, $h_2 = 0.2\text{ m}$, and $h_3 = 0.35\text{ m}$. At $1400\text{ m}$ altitude, $P_{\text{atm}} = 85.6\text{ kPa}$. (a) Find the air pressure $P_1$ in the tank. (b) Find the required $h_3$ if mercury were replaced by seawater ($\rho_{\text{sw}} = 1030\text{ kg/m}^3$) at the same $P_1$. Take $g = 9.81\text{ m/s}^2$.
>
> **Basis.** Air pressure in the tank is uniform; jump horizontally through continuous water, oil, and mercury loops.
>
> **Step 1. Walk from point 1 (air–water interface) to point 2 (open to atmosphere).**
> $$P_1 + \rho_w g h_1 + \rho_{\text{oil}} g h_2 - \rho_{\text{Hg}} g h_3 = P_{\text{atm}}$$
>
> **Step 2. Solve for $P_1$ and substitute with units.**
> $$P_1 = P_{\text{atm}} + g\left(\rho_{\text{Hg}}h_3 - \rho_w h_1 - \rho_{\text{oil}}h_2\right)$$
> $$P_1 = 85.6\text{ kPa} + (9.81\text{ m/s}^2)\left[(13{,}600)(0.35) - (1000)(0.1) - (850)(0.2)\right]\left(\frac{\text{kg}}{\text{m}^2}\right)\left(\frac{1\text{ kPa}}{1000\text{ kg/(m}\cdot\text{s}^2)}\right)$$
> $$P_1 = 85.6\text{ kPa} + 44.047\text{ kPa} = 129.65\text{ kPa} \approx 130\text{ kPa}$$
>
> **Step 3. Recompute $h_3$ with seawater ($\rho_{\text{sw}} = 1030\text{ kg/m}^3$) using unrounded $P_1 = 129{,}647\text{ Pa}$.**
> $$h_3 = \frac{P_1 - P_{\text{atm}} + g(\rho_w h_1 + \rho_{\text{oil}} h_2)}{\rho_{\text{sw}} g}$$
> $$h_3 = \frac{(129{,}647 - 85{,}600)\text{ Pa} + (9.81\text{ m/s}^2)\left[(1000)(0.1) + (850)(0.2)\right]\text{ kg/m}^2}{(1030\text{ kg/m}^3)(9.81\text{ m/s}^2)} = 4.62\text{ m}$$
>
> > [!success] Answer
> > (a) $P_1 = 130\text{ kPa}$; (b) $h_3 = 4.62\text{ m}$ (illustrating why dense mercury keeps manometers compact). *(Çengel & Boles Ch. 1, pp. 32–33, 38–39)*

![[1.1-09-multifluid-manometer-ex10.png|480]]
*Multifluid manometer schematic for Worked Example 1–10 showing hydrostatic column heights $h_1$, $h_2$, and $h_3$. Adapted from Çengel & Boles, Fig. 1–59, p. 32.*

### 9.3 Bourdon tubes, transducers, and deadweight testers

> [!info] Mechanical and electronic pressure instruments
> - **Bourdon tube:** A curved, spiral, helical, or twisted flattened metal tube sealed at one end; internal pressure straightens the cross-section and drives a dial pointer calibrated to zero at $P_{\text{atm}}$ (reads gage pressure).
> - **Pressure transducers:** Convert diaphragm deflection or crystal strain into electrical voltage, resistance (strain-gage Wheatstone bridge), or capacitance signals. Available as gage (back vented to air), absolute (back sealed at full vacuum), or differential sensors. **Piezoelectric transducers** (Curie brothers, 1880) offer fast high-frequency response for high pressures but lower sensitivity at low pressures.
> - **Deadweight tester:** Primary calibration standard for high pressures (up to $10{,}000\text{ psi}$). Calibrated weights plus piston weight apply force $F$ over known piston area $A_e$ in oil: $P = F/A_e$.
>
> *(Çengel & Boles Ch. 1, §1–10, pp. 33–34)*

---

## 10. Engineering problem-solving methodology and significant digits

Consistent engineering work follows a structured sequence from physical model to verified numerical answer *(Çengel & Boles Ch. 1, §1–11, pp. 34–36, 39)*:

> [!tip] Quick fact
> **Seven-Step Problem-Solving Sequence (Çengel §1–11):**
> 1. **Problem Statement:** Restate givens and required unknowns in your own words.
> 2. **Schematic:** Sketch the system, mark the boundary (closed vs. CV), and write givens on the sketch.
> 3. **Assumptions & Approximations:** Record idealizations (incompressible liquid, negligible gas column height, local $P_{\text{atm}}$).
> 4. **Physical Laws:** Apply conservation of mass, hydrostatic balance, or Newton's second law to the chosen boundary.
> 5. **Properties:** Extract $\rho$, $\text{SG}$, or $g$ from reliable tables.
> 6. **Calculations:** Carry units and unity conversion ratios on every line; keep full intermediate precision.
> 7. **Reasoning & Verification:** Check sign, units, physical reasonableness, and round final results to match the least-precise input (typically **3 significant digits**).

![[1.1-11-problem-solving-workflow.png|480]]
*Seven-step engineering solution workflow and significant-digit rounding rule. Adapted from Çengel & Boles, §1–11 & Fig. 1–69, pp. 34–39.*

---

## 11. Self-checks

> [!question]- 1. A $180\text{-lbm}$ astronaut lands on the Moon where $g_{\text{moon}} = 5.32\text{ ft/s}^2$. Compare the astronaut's mass and weight on Earth ($g = 32.174\text{ ft/s}^2$) and on the Moon.
> > [!success]- Answer
> > Mass is invariant: $m = 180\text{ lbm}$ on both Earth and the Moon.
> > On Earth: $W_{\text{earth}} = (180\text{ lbm})(32.174\text{ ft/s}^2)/(32.174\text{ lbm}\cdot\text{ft/lbf}\cdot\text{s}^2) = 180\text{ lbf}$.
> > On the Moon: $W_{\text{moon}} = (180\text{ lbm})(5.32\text{ ft/s}^2)/(32.174\text{ lbm}\cdot\text{ft/lbf}\cdot\text{s}^2) = 29.8\text{ lbf}$.

> [!question]- 2. Is an automobile radiator best modeled as a closed system or a control volume? What if you cap both hoses and heat the trapped coolant?
> > [!success]- Answer
> > During normal operation, coolant enters and leaves continuously while transferring heat to air, so the radiator is an **open system (control volume)**. Once both hoses are capped so no coolant crosses the boundary, the trapped coolant becomes a **closed system (control mass)** even though heat still crosses the metal walls.

> [!question]- 3. Why can temperature and pressure $(T, P)$ fix the state of dry nitrogen at $25^\circ\text{C}$ and $100\text{ kPa}$, yet fail to fix the state of boiling water at $100^\circ\text{C}$ and $101.325\text{ kPa}$?
> > [!success]- Answer
> > The state postulate requires two **independent** intensive properties. Dry nitrogen is single-phase, so $T$ and $P$ can vary independently. Boiling water is a two-phase liquid–vapor mixture where $T = T_{\text{sat}}(P)$; fixing $P = 101.325\text{ kPa}$ automatically fixes $T = 100^\circ\text{C}$, so only one independent property remains. A second independent property such as quality $x$ or specific volume $v$ is needed.

> [!question]- 4. A condenser vacuum gage in Baguio City (local $P_{\text{atm}} = 85.0\text{ kPa}$) reads $35.0\text{ kPa}$ vacuum. What is the absolute condenser pressure?
> > [!success]- Answer
> > Use local atmospheric pressure, not standard sea-level $101.325\text{ kPa}$:
> > $P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}} = 85.0 - 35.0 = 50.0\text{ kPa}$.

> [!question]- 5. A pressure gage reads $1.50\text{ kg}_f/\text{cm}^2$ at standard sea level ($P_{\text{atm}} = 101.325\text{ kPa}$). Find the gage pressure in $\text{kPag}$ and the absolute pressure in $\text{kPaa}$ and $\text{psia}$.
> > [!success]- Answer
> > $P_{\text{gage}} = 1.50 \times 98.0665\text{ kPa} = 147.1\text{ kPag}$.
> > $P_{\text{abs}} = 101.325 + 147.10 = 248.4\text{ kPaa}$.
> > $P_{\text{abs}} = 248.42\text{ kPa} \times (14.696\text{ psi}/101.325\text{ kPa}) = 36.0\text{ psia}$.

> [!question]- 6. A differential mercury manometer ($\rho_{\text{Hg}} = 13{,}600\text{ kg/m}^3$) connected across an orifice in a water pipe ($\rho_w = 1000\text{ kg/m}^3$) reads $h = 0.24\text{ m}$. How much error is introduced if the water column above the mercury is neglected?
> > [!success]- Answer
> > Exact: $\Delta P = (\rho_{\text{Hg}} - \rho_w)gh = (13{,}600 - 1000)(9.81)(0.24)/1000 = 29.67\text{ kPa}$.
> > Approximate (neglecting water): $\Delta P_{\text{approx}} = 13{,}600(9.81)(0.24)/1000 = 32.02\text{ kPa}$, an overestimate of $+7.9\%$, so water cannot be neglected in differential manometers (unlike gas lines).

> [!question]- 7. A closed tank holds $2\text{ kg}$ of air at $20^\circ\text{C}$ and $1\text{ atm}$, divided internally by an imaginary partition into two $1\text{-kg}$ halves. Which properties stay constant and which halve?
> > [!success]- Answer
> > Intensive properties stay constant in each half: $T = 20^\circ\text{C}$, $P = 1\text{ atm}$, density $\rho$, and specific volume $v$. Extensive properties halve: mass $m$ ($2 \to 1\text{ kg}$), total volume $V$, and total internal energy $U$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: English Force, Weight, & Energy-vs-Power Conversions
- **Spot it:** Givens mix $\text{lbm}$, $\text{lbf}$, $\text{slug}$, $\text{kg}_f$, $\text{hp}$, $\text{kW}$, $\text{kWh}$, or $\text{Btu}$, or ask for weight at a non-standard $g$.
- **3-Minute Steps:**
  1. Write the target unit on the right side first.
  2. Insert unity conversion ratios: $\frac{1\text{ lbf}}{32.174\text{ lbm}\cdot\text{ft/s}^2} = 1$, $\frac{1\text{ N}}{1\text{ kg}\cdot\text{m/s}^2} = 1$, $\frac{9.807\text{ N}}{1\text{ kg}_f} = 1$, $\frac{3600\text{ kJ}}{1\text{ kWh}} = 1$.
  3. Cancel every unit explicitly before touching the calculator.
- **Traps & conventions:** Never equate $\text{lbm}$ and $\text{lbf}$ in $F = ma$ or $W = mg$ when $g \neq 32.174\text{ ft/s}^2$; never add $\text{kW}$ (power) to $\text{kWh}$ (energy).
- **Sanity check:** $1\text{ lbf} \approx 4.45\text{ N}$; $1\text{ kg}_f \approx 9.81\text{ N}$; $1\text{ Btu} \approx 1.055\text{ kJ}$.

### Pattern 2: Density, Specific Volume, SG, & Tank Mass/Weight
- **Spot it:** Given tank geometry ($D, H, V$) and $\text{SG}$ or $\rho$, find mass $m$, specific volume $v$, or weight $W$.
- **3-Minute Steps:**
  1. Convert $\text{SG}$ to density: $\rho = \text{SG} \times 1000\text{ kg/m}^3$ (or $\times 62.4\text{ lbm/ft}^3$).
  2. Get specific volume $v = 1/\rho$ or specific weight $\gamma_s = \rho g$.
  3. Compute $m = \rho V$ and $W = mg = \gamma_s V$.
- **Traps & conventions:** Check whether density is needed in $\text{kg/m}^3$ vs. $\text{kg/L}$ ($1\text{ kg/L} = 1000\text{ kg/m}^3$); note $\text{SG}$ is dimensionless.
- **Sanity check:** Liquid $\text{SG}$ is around $0.7\text{–}1.05$ (water $= 1.0$, mercury $= 13.6$), so $v_{\text{liquid}} \approx 0.001\text{ m}^3/\text{kg}$.

### Pattern 3: Absolute, Gage, Vacuum, & Standard-Atmosphere Pressure Conversions
- **Spot it:** Keywords `gage`, `psig`, `kPag`, `vacuum`, `barometric`, `mmHg`, `kgf/cm2`, `psia`.
- **3-Minute Steps:**
  1. Identify local $P_{\text{atm}}$ (use $101.325\text{ kPa}$ / $14.696\text{ psi}$ only if sea level or standard atmosphere is stated/implied).
  2. Convert all pressures to the **same unit** first ($1\text{ kg}_f/\text{cm}^2 = 98.0665\text{ kPa}$; $1\text{ bar} = 100\text{ kPa}$; $1\text{ atm} = 760\text{ mmHg}$).
  3. If above atmospheric: $P_{\text{abs}} = P_{\text{atm}} + P_{\text{gage}}$. If vacuum: $P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}}$.
- **Traps & conventions:** Philippine board reviewers occasionally print $1\text{ atm} = 1.032\text{ kg}_f/\text{cm}^2$; the exact defined value is **$1.033\text{ kg}_f/\text{cm}^2$** ($101.325 / 98.0665 = 1.0332$). Negative gage pressure means vacuum, never subtract a negative vacuum reading twice.
- **Sanity check:** Absolute pressure is always nonnegative ($P_{\text{abs}} \ge 0$).

### Pattern 4: Barometers & Multifluid / Differential Manometers
- **Spot it:** Inverted mercury column, U-tube heights ($h_1, h_2, h_3$), `oil`, `mercury`, `water`, or pressure drop across a pipe orifice/valve.
- **3-Minute Steps:**
  1. Convert all column heights to meters ($\text{m}$).
  2. Start at point 1 ($P_1$) and walk along the tube: **down = $+\rho gh$**, **up = $-\rho gh$**, and jump horizontally only through the **same** fluid.
  3. Equate to point 2 ($P_{\text{atm}}$ if open to air, or $P_2$), and divide $\rho g h$ ($\text{Pa}$) by $1000$ to get $\text{kPa}$.
- **Traps & conventions:** For a liquid pipe with a differential manometer, use $(\rho_2 - \rho_1)gh$, **not** $\rho_2 gh$. For a barometer, check whether $\rho_{\text{Hg}}$ is given at a specific temperature ($13{,}570$ vs. $13{,}595$ vs. $13{,}600\text{ kg/m}^3$).
- **Sanity check:** $1\text{ m}$ of water $\approx 9.81\text{ kPa}$; $1\text{ m}$ of mercury $\approx 133\text{ kPa}$ ($760\text{ mmHg} \approx 101.3\text{ kPa}$).

### Pattern 5: Conceptual MCQs (Systems, Properties, State Postulate, Equilibrium)
- **Spot it:** Short conceptual stems asking whether a property is intensive/extensive, whether $(T, P)$ fixes a state, or classifying closed/open/isolated systems and processes.
- **3-Minute Steps:**
  1. **System check:** Does mass cross the boundary? Yes $\to$ control volume; No $\to$ closed system; No mass AND no energy $\to$ isolated.
  2. **Property check:** Halve the system—does the property halve? Yes $\to$ extensive ($m, V, U, H$); No $\to$ intensive ($T, P, \rho, v, u, h$).
  3. **State postulate check:** Is the substance single-phase or two-phase? Two-phase means $T$ and $P$ are dependent.
- **Traps & conventions:** Lowercase specific properties ($v, u, h, s$) are **intensive** even though they come from extensive properties ($V, U, H, S$). Adiabatic ($Q = 0$) does not imply reversible or isentropic unless frictionless/reversible is also stated.
- **Sanity check:** Every valid thermodynamic equilibrium state satisfies thermal, mechanical, phase, and chemical equilibrium simultaneously.

---

## Appendix A. Formula sheet

| Relation | Formula | Symbols & Units | Reference |
|---|---|---|---|
| Conservation of energy | $E_{\text{in}} - E_{\text{out}} = \Delta E$ | $E$: total energy ($\text{J}, \text{kJ}, \text{Btu}$) | Çengel §1–1 |
| Newton's 2nd law / weight | $F = ma$, $W = mg$ (or $mg/g_c$) | $m$ ($\text{kg}, \text{lbm}$), $g$ ($\text{m/s}^2, \text{ft/s}^2$), $F, W$ ($\text{N}, \text{lbf}$) | Çengel Eq. 1–1, 1–2 |
| Steady-flow continuity | $\dot{m} = \rho A V = A V / v$ | $\dot{m}$ ($\text{kg/s}$), $A$ ($\text{m}^2$), $V$ ($\text{m/s}$) | Capote & Mandawe p. 3 |
| Density & specific volume | $\rho = m/V$, $v = V/m = 1/\rho$ | $\rho$ ($\text{kg/m}^3$), $v$ ($\text{m}^3/\text{kg}$) | Çengel Eq. 1–4, 1–5 |
| Specific gravity & weight | $\text{SG} = \rho/\rho_{\text{H}_2\text{O}}$, $\gamma_s = \rho g$ | $\text{SG}$ (–), $\gamma_s$ ($\text{N/m}^3, \text{lbf/ft}^3$) | Çengel Eq. 1–6, 1–7 |
| Gage & vacuum pressure | $P_{\text{gage}} = P_{\text{abs}} - P_{\text{atm}}$, $P_{\text{vac}} = P_{\text{atm}} - P_{\text{abs}}$ | $P$ ($\text{Pa}, \text{kPa}, \text{psi}$) | Çengel Eq. 1–15, 1–16 |
| Hydrostatic variation | $\Delta P = P_2 - P_1 = -\rho g\,\Delta z$, $dP/dz = -\rho g$ | $z$ upward ($\text{m}$), $\rho$ ($\text{kg/m}^3$) | Çengel Eq. 1–17, 1–20 |
| Free-surface liquid pressure | $P = P_{\text{atm}} + \rho gh$, $P_{\text{gage}} = \rho gh$ | $h$: depth below surface ($\text{m}$) | Çengel Eq. 1–19 |
| Pascal's hydraulic lift | $F_1/A_1 = F_2/A_2 \implies F_2/F_1 = A_2/A_1$ | $F$ ($\text{N}, \text{lbf}$), $A$ ($\text{m}^2, \text{in}^2$) | Çengel Eq. 1–22 |
| Barometer & U-tube manometer | $P_{\text{atm}} = \rho gh$, $P_{\text{tank}} = P_{\text{atm}} + \rho gh$ | $h$: fluid column height ($\text{m}$) | Çengel Eq. 1–23, 1–24 |
| Differential manometer | $P_1 - P_2 = (\rho_2 - \rho_1)gh$ | $\rho_2$: gage fluid, $\rho_1$: pipe fluid | Çengel Eq. 1–26 |
| Deadweight tester | $P = F/A_e$ | $F$: piston + weights, $A_e$: piston area | Çengel §1–10 |

---

## Appendix B. Board traps

1. **Confusing $\text{lbm}$ and $\text{lbf}$:** $1\text{ lbm}$ weighs $1\text{ lbf}$ only at sea level ($g = 32.174\text{ ft/s}^2$). In $F = ma$, $\text{KE}$, $\text{PE}$, or at non-standard $g$, insert $g_c = 32.174\text{ lbm}\cdot\text{ft/(lbf}\cdot\text{s}^2)$.
2. **Mixing $\text{kW}$ (power) and $\text{kWh}$ (energy):** Always multiply power ($\text{kW}$) by operating hours ($\text{h}$) to get electrical energy ($\text{kWh}$), or multiply by $3600\text{ s/h}$ to get $\text{kJ}$.
3. **Treating specific properties as extensive:** Specific volume $v$, specific internal energy $u$, and specific enthalpy $h$ are **intensive** (mass-independent), even though $V$, $U$, and $H$ are extensive.
4. **Assuming $(T, P)$ always fixes a state:** $(T, P)$ works for single-phase fluids only; inside the two-phase dome $T = T_{\text{sat}}(P)$, so $T$ and $P$ are dependent.
5. **Using $1.032\text{ kg}_f/\text{cm}^2$ for $1\text{ atm}$:** Some Philippine reviewers print $1.032$; exact conversion from $g_n = 9.80665\text{ m/s}^2$ gives $101.325 / 98.0665 = 1.033\text{ kg}_f/\text{cm}^2$.
6. **Using sea-level $P_{\text{atm}}$ when local barometric pressure is given:** Always convert gage or vacuum readings using the **local** $P_{\text{atm}}$ stated in the problem (e.g., $85.6\text{ kPa}$ on a mountain).
7. **Double-negating vacuum pressure:** If a problem states "$25\text{ kPa}$ vacuum," $P_{\text{abs}} = P_{\text{atm}} - 25\text{ kPa}$. If it states "$-25\text{ kPag}$," $P_{\text{abs}} = P_{\text{atm}} + (-25\text{ kPa})$. Never do $P_{\text{atm}} - (-25)$.
8. **Forgetting gauge vs. absolute in thermodynamic laws:** Ideal gas law ($PV = mRT$), steam tables, and entropy relations require **absolute** pressure ($P_{\text{abs}}$), never gage pressure.
9. **Applying $P_1 - P_2 = \rho_2 gh$ to a liquid-filled pipe:** Neglecting $\rho_1$ is valid only for gases ($\rho_1 \ll \rho_2$). For water in a pipe with a mercury manometer, omitting $\rho_w$ causes an $\approx 8\%$ error.
10. **Jumping horizontally across different fluids in a manometer:** Pascal's horizontal equality applies **only** if a continuous path stays inside the **same** static fluid between the two points.
11. **Treating $W_n = P(V_2 - V_1)$ and $W_s = V(P_1 - P_2)$ as universal:** They hold only for constant-pressure closed-system processes and constant-volume steady-flow processes respectively; otherwise integrate $\int P\,dV$ or $-\int V\,dP$.
12. **Rounding intermediate calculations too early:** Keep full calculator precision through intermediate steps (such as $P_1 = 129.647\text{ kPa}$ in Example 1–10) and round only the final answer (typically to 3 significant digits).

---

## Appendix C. Source index

**Source 1: Çengel & Boles, *Thermodynamics: An Engineering Approach* (8th ed., 2015), Ch. 1 (pp. 1–40; PDF pp. 28–67)**

| Book Pages (PDF Pages) | Content | Mapped Section |
|---|---|---|
| 1–3 (28–30) | Chapter overview; §1–1 Thermodynamics, First & Second Laws, classical vs. statistical, applications | §1 |
| 3–10 (30–37) | §1–2 Dimensions & units, Tables 1–1 & 1–2, force/weight, $g_c$, unity ratios, Examples 1–1 to 1–3 | §2 |
| 10–12 (37–39) | §1–3 Systems, surroundings, boundary, closed/isolated/open systems, control surface | §3 |
| 12–13 (39–40) | §1–4 Properties, intensive vs. extensive, specific properties, continuum idealization | §4 |
| 13–14 (40–41) | §1–5 Density, specific volume, specific gravity (Table 1–3), specific weight | §5 |
| 14–15 (41–42) | §1–6 State, thermal/mechanical/phase/chemical equilibrium, state postulate | §6 |
| 15–17 (42–44) | §1–7 Processes, paths, quasi-equilibrium, `iso-` processes, cycles, steady-flow | §7 |
| 17–22 (44–49) | §1–8 Temperature, Zeroth Law, temperature scales, ITS-90, Example 1–4 | Not used here (covered in [[Temperature and the Zeroth Law]]) |
| 22–26 (49–53) | §1–9 Pressure, gage/vacuum/abs, Example 1–5, depth variation, Stevin & Pascal's law | §8 |
| 27–34 (54–61) | §1–10 Barometer, Examples 1–6 to 1–8, manometers, Examples 1–9 & 1–10, Bourdon/transducers/deadweight | §9 |
| 34–40 (61–67) | §1–11 Problem-solving technique, EES software examples (1–11, 1–12 folded into Ex. 10), significant digits, summary | §10 (Ex. 1–11 EES algebra demo omitted) |

**Source 2: Capote & Mandawe, *Power Plant Engineering Reviewer*, Ch. 1A (pp. 1–3)**

| Pages | Content | Mapped Section |
|---|---|---|
| 1 | Definition of thermodynamics; temperature scales | §1 (scales in [[Temperature and the Zeroth Law]]) |
| 2 | Pressure scales ($P_{\text{abs}}, P_{\text{gage}}, P_{\text{atm}}$ conversions); systems, surroundings, closed/open/isolated | §3, §8 |
| 3 | Steady flow, conservation of mass, nonflow & steady-flow work integrals | §3, §7 (and [[First Law for Open Systems (Control Volumes)]], [[Energy, Work, Heat, and the First Law for Closed Systems]]) |

**Source 3: Agulan, *ME 414 Thermodynamics 1* Lecture L1.0**

| Slide | Content | Mapped Section |
|---|---|---|
| 27 | Zeroth Law and First Law statement cross-check | [[Temperature and the Zeroth Law]], [[Energy, Work, Heat, and the First Law for Closed Systems]] |

---

[^cengel-cereal]: Çengel & Boles (2015), p. 10 prints the cereal-box weight as $4.49\text{ N}$. Direct substitution $(0.4536\text{ kg})(9.81\text{ m/s}^2) = 4.4498\text{ N}$ rounds to $4.45\text{ N}$.
[^cengel-jack]: Çengel & Boles (2015), p. 26 prints $10\text{ kgf} = 90.8\text{ N}$ (a digit transposition); using $1\text{ kg}_f = 9.807\text{ N}$ gives $10\text{ kg}_f = 98.1\text{ N}$.
[^1033-kgf]: Philippine reviewers occasionally print $1\text{ atm} = 1.032\text{ kg}_f/\text{cm}^2$. Using the exact standard kilogram-force ($g_n = 9.80665\text{ m/s}^2$, so $1\text{ kg}_f/\text{cm}^2 = 98.0665\text{ kPa}$), $101.325 / 98.0665 = 1.03323 \approx 1.033\text{ kg}_f/\text{cm}^2$. *(Capote & Mandawe Ch. 1A, p. 2)*
[^closed-work-special]: Capote & Mandawe (Ch. 1A, p. 3) write $W_n = \int P\,dV = P(V_2 - V_1)$ and $W_s = -\int V\,dP = V(P_1 - P_2)$ without stating the constant-$P$ and constant-$V$ restrictions; those closed forms hold only for those respective special cases.
