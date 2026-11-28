---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic: ["SI & English units", "Conversions", "Mass, force & gravity"]
board-subject: MESL
status: unread
sources:
  - "Conversions.pdf, pp. 1-3"
  - "ES CONSTANTS & CONVERSIONS.pdf, pp. 1-35"
  - "Capote & Mandawe, Ch. 13 p. 337; Ch. 15 pp. 403-406; Ch. 16 pp. 455-456"
  - "Lesson 14 Physics Reviewer Deck, slides 35-57, 68-80"
tags:
  - reading-pack
  - physics-1
  - mesl
  - units-and-dimensions
---

# Units, Dimensions, Conversions, and Measurement

> [!abstract] Overview
> - **Section 1** establishes physical quantities, the seven SI base units, metric prefixes, coherent vs. non-coherent unit systems, and maritime, surveying, and Philippine traditional units.
> - **Section 2** covers primary dimensions, dimensional homogeneity, the Buckingham Pi concept, and converting empirical equations across unit systems.
> - **Section 3** teaches significant-figure rules, scientific notation, rounding, and order-of-magnitude estimation.
> - **Section 4** separates mass from weight, introduces $g_c$ in English Engineering and Metric Gravitational systems, and compares spring scales with beam balances across gravitational fields.
> - **Section 5** consolidates derived engineering conversions for density, specific gravity, ${}^\circ\text{API}$, pressure and hydrostatic head, energy, power, refrigeration tonnage, and temperature points vs. intervals.
> - **Section 6** provides folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** `Conversions.pdf` (pp. 1–3), `ES CONSTANTS & CONVERSIONS.pdf` (`ES Constants`, pp. 1–35), Capote and Mandawe *Engineering Sciences Formulas* (Ch. 13 p. 337; Ch. 15 pp. 403–406; Ch. 16 pp. 455–456), and Lesson 14 Physics Reviewer Deck (`Lesson 14`, selected unit and measurement slides 35–57 and 68–80).

**How to read this pack.** Sections 1 through 3 build the structural rules for units, dimensions, and measurement precision. Sections 4 and 5 apply those rules to mechanics, fluids, and thermal engineering calculations. Use the **Board-Exam Solving Guide** before Appendix A to drill fast recognition under exam time limits.

**Assumed background.** [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]] sets the mechanics sequence; vector operations continue in [[M2B.2 Vectors and Kinematics]], fluid statics and flow in [[M2B.6 Fluid Mechanics (Physics Level)]] and [[P2B.0 Course Overview|Fluid Mechanics]], and thermodynamic cycles in [[M2B.8 Heat, Kinetic Theory, and Thermodynamics (Physics Level)]] and [[P1.0 Course Overview|Thermodynamics 1]].

---

## 1. Physical quantities, unit systems, and SI standards

Every physical measurement consists of a **numerical magnitude** and a **unit** (for example, $25.4\ \text{mm}$). A number without a unit is physically incomplete because changing the unit scales the number inversely.

> [!info] Scalar quantity vs. vector quantity
> A **scalar quantity** is completely specified by its magnitude alone (and an algebraic sign where applicable), such as mass, volume, speed, distance, energy, and temperature.
>
> A **vector quantity** requires both magnitude and direction (sense in space) to be specified completely, such as displacement, velocity, acceleration, force, weight, and torque.
>
> *(Capote & Mandawe, p. 337–338; Lesson 14, slides 60–64)*

> [!tip] Quick fact
> Mass, distance, speed, energy, and temperature are scalars; force, weight, displacement, velocity, acceleration, and torque are vectors. *(Lesson 14, slides 60–61, 68–70)*

### 1.1 The seven SI base units and historical standards

The **International System of Units (SI)** builds all derived mechanical, thermal, and electromagnetic units from **seven independent base units**. Board exams test both the seven base quantities and the classic atomic definitions of the meter and second from standard physics texts.

| Quantity | Dimension Symbol | SI Base Unit | Symbol | Classic / Board-Tested Standard |
|---|---|---|---|---|
| Length | $L$ | meter | $\text{m}$ | Formerly $1{,}650{,}763.73$ vacuum wavelengths of krypton-86 orange-red light; modern: distance light travels in $1/299{,}792{,}458\ \text{s}$ |
| Mass | $M$ | kilogram | $\text{kg}$ | Formerly international prototype cylinder; modern: fixed Planck constant $h$ |
| Time | $T$ | second | $\text{s}$ | $9{,}192{,}631{,}770$ periods of cesium-133 hyperfine transition radiation |
| Thermodynamic temperature | $\Theta$ | kelvin | $\text{K}$ | Fixed Boltzmann constant $k_B$; triple point of water sits at $273.16\ \text{K}$ ($0.01{}^\circ\text{C}$) |
| Electric current | $I$ | ampere | $\text{A}$ | Fixed elementary charge $e$ |
| Amount of substance | $N$ | mole | $\text{mol}$ | Exactly $6.02214076 \times 10^{23}$ elementary entities |
| Luminous intensity | $J$ | candela | $\text{cd}$ | Monochromatic $540 \times 10^{12}\ \text{Hz}$ radiation at $1/683\ \text{W/sr}$ |

*(Lesson 14, slides 39–40; ES Constants, p. 21)*

> [!tip] Quick fact
> Memorize the two classic board numbers: $1\ \text{m} = 1{,}650{,}763.73$ wavelengths of Kr-86 light, and $1\ \text{s} = 9{,}192{,}631{,}770$ periods of Cs-133 radiation. *(Lesson 14, slides 39–40)*

### 1.2 SI prefixes and microscopic length units

**SI prefixes** scale any base or derived unit by powers of $10$. When raising a prefixed unit to a power, **the prefix is raised to that power too**: $1\ \text{cm}^3 = (10^{-2}\ \text{m})^3 = 10^{-6}\ \text{m}^3$, not $10^{-2}\ \text{m}^3$.

| Prefix | Symbol | Factor | Prefix | Symbol | Factor |
|---|---|---|---|---|---|
| exa | $\text{E}$ | $10^{18}$ | deci | $\text{d}$ | $10^{-1}$ |
| peta | $\text{P}$ | $10^{15}$ | centi | $\text{c}$ | $10^{-2}$ |
| tera | $\text{T}$ | $10^{12}$ | milli | $\text{m}$ | $10^{-3}$ |
| giga | $\text{G}$ | $10^{9}$ | micro | $\mu$ | $10^{-6}$ |
| mega | $\text{M}$ | $10^{6}$ | nano | $\text{n}$ | $10^{-9}$ |
| kilo | $\text{k}$ | $10^{3}$ | pico | $\text{p}$ | $10^{-12}$ |
| hecto | $\text{h}$ | $10^{2}$ | femto | $\text{f}$ | $10^{-15}$ |
| deka | $\text{da}$ | $10^{1}$ | atto | $\text{a}$ | $10^{-18}$ |

*(Standard SI; ES Constants, p. 5)*

> [!info] Microscopic and wire-gauge units
> **Micron ($\mu\text{m}$):** $1\ \mu\text{m} = 10^{-6}\ \text{m} = 10^{-4}\ \text{cm}$.
>
> **Ångström ($\text{\AA}$):** $1\ \text{\AA} = 10^{-10}\ \text{m} = 0.1\ \text{nm}$ (optical and atomic wavelengths).
>
> **Mil:** $1\ \text{mil} = 0.001\ \text{in} = 25.4\ \mu\text{m}$ (wire diameter and sheet thickness).
>
> **Circular mil (CM):** Area of a circle with diameter $1\ \text{mil}$:
> $$1\ \text{CM} = \frac{\pi}{4}(0.001\ \text{in})^2 = 7.854 \times 10^{-7}\ \text{in}^2, \qquad A_{\text{CM}} = (d_{\text{mil}})^2$$
>
> *(Conversions.pdf, p. 1; ES Constants, p. 5)*

### 1.3 Coherent vs. non-coherent unit systems

A unit system is **coherent (absolute)** when Newton's second law holds as $F = ma$ with unit proportionality constant ($k = 1$). A system is **non-coherent (gravitational or engineering)** when mass and force units are defined independently so that a standard $1\ \text{unit}$ of mass weighs $1\ \text{unit}$ of force at standard Earth gravity ($g_0 = 9.80665\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$), so Newton's second law takes the form $F = ma/g_c$ with a dimensional constant $g_c$.

![[phys1-1-01-unit-systems-comparison.png|480]]
*Comparison of coherent and non-coherent mechanical unit systems (left) alongside the SI prefix ladder from atto to exa (right). Based on ES Constants pp. 5, 7–8 and Lesson 14 slides 39–40, 76, 80.*

| System | Base Quantities | Mass Unit | Force Unit | Energy Unit | $g_c$ Needed? |
|---|---|---|---|---|---|
| **SI (MKS Absolute)** | $M, L, T$ | $\text{kg}$ | $\text{N} = 1\ \text{kg}\cdot\text{m/s}^2$ | $\text{J} = 1\ \text{N}\cdot\text{m}$ | No ($1$) |
| **CGS (Absolute)** | $M, L, T$ | $\text{g}$ | $\text{dyne} = 1\ \text{g}\cdot\text{cm/s}^2$ | $\text{erg} = 1\ \text{dyne}\cdot\text{cm} = 10^{-7}\ \text{J}$ | No ($1$) |
| **British Gravitational (FPS)** | $F, L, T$ | $\text{slug} = 32.174\ \text{lbm} = 14.594\ \text{kg}$ | $\text{lbf} = 1\ \text{slug}\cdot\text{ft/s}^2$ | $\text{ft}\cdot\text{lbf}$ | No ($1$) |
| **English Absolute** | $M, L, T$ | $\text{lbm}$ | $\text{poundal} = 1\ \text{lbm}\cdot\text{ft/s}^2$ | $\text{ft}\cdot\text{poundal}$ | No ($1$) |
| **English Engineering** | $M, F, L, T$ | $\text{lbm}$ | $\text{lbf} = 4.4482\ \text{N} = 32.174\ \text{poundals}$ | $\text{ft}\cdot\text{lbf}$, $\text{Btu}$ | Yes ($32.174\ \frac{\text{lbm}\cdot\text{ft}}{\text{lbf}\cdot\text{s}^2}$) |
| **Metric Gravitational** | $F, L, T$ | $\text{kg}$ (or $\text{hyl} = 9.80665\ \text{kg}$)[^hyl] | $\text{kgf} = 1\ \text{kp} = 9.80665\ \text{N}$ | $\text{kgf}\cdot\text{m}$ | Yes if mass in $\text{kg}$ ($9.80665\ \frac{\text{kg}\cdot\text{m}}{\text{kgf}\cdot\text{s}^2}$) |

*(Conversions.pdf, p. 1; ES Constants, pp. 7–8; Lesson 14, slides 76, 80)*

> [!tip] Quick fact
> $1\ \text{N} = 10^5\ \text{dynes}$, $1\ \text{lbf} = 32.174\ \text{poundals} = 4.4482\ \text{N}$[^poundal], and $1\ \text{kgf} = 1\ \text{kilopond} = 9.80665\ \text{N} = 2.2046\ \text{lbf}$. *(Conversions.pdf, p. 1; ES Constants, pp. 7–8)*

### 1.4 Surveying, maritime, angle, and Philippine traditional units

Board questions under MESL frequently mix SI, US customary, surveying, maritime, and traditional Philippine volume measures.

| Category | Unit | Exact / Board Conversion | Notes |
|---|---|---|---|
| **Linear & Surveying** | $1\ \text{in}$ | $2.54\ \text{cm} = 25.4\ \text{mm}$ (exact) | $1\ \text{ft} = 12\ \text{in} = 0.3048\ \text{m}$ (exact) |
| | $1\ \text{yd}$ | $3\ \text{ft} = 0.9144\ \text{m}$ (exact) | $1\ \text{m} = 3.2808\ \text{ft} \approx 3.28\ \text{ft}$ |
| | $1\ \text{statute mile}$ | $5{,}280\ \text{ft} = 1{,}760\ \text{yd} = 1.60934\ \text{km}$ | $1\ \text{section} = 1\ \text{mi}^2 = 640\ \text{acres}$ |
| | $1\ \text{hand} / 1\ \text{span} / 1\ \text{pace}$ | $4\ \text{in}$ / $9\ \text{in}$ / $30\ \text{in}$ | $1\ \text{ft} = 3\ \text{hands}$ |
| | $1\ \text{vara}$ | $33.33\ \text{in}$ ($\approx 0.8467\ \text{m}$) | Philippine/Spanish land survey |
| | $1\ \text{rod}$ | $5.5\ \text{yd} = 16.5\ \text{ft}$ | $1\ \text{furlong} = 40\ \text{rods} = 220\ \text{yd} = 201.17\ \text{m}$ |
| **Maritime** | $1\ \text{fathom}$ | $6\ \text{ft} = 1.8288\ \text{m}$ | Water depth measurement |
| | $1\ \text{cable length}$ | $120\ \text{fathoms} = 720\ \text{ft}$ | |
| | $1\ \text{nautical mile (nmi)}$ | $6{,}080\ \text{ft}$ (board) / $1{,}852\ \text{m}$ (intl.) | $1\ \text{nmi} \approx 1.1515\text{ to }1.152\ \text{statute mi}$ |
| | $1\ \text{knot}$ | $1\ \text{nmi/h} \approx 1.152\ \text{mph} = 0.5144\ \text{m/s}$ | $1\ \text{league} = 3\ \text{nmi} = 18{,}240\ \text{ft}$ (nautical) or $3\ \text{mi}$ (land) |
| **Area** | $1\ \text{hectare (ha)}$ | $100\ \text{ares} = 10{,}000\ \text{m}^2 \approx 2.471\ \text{acres}$ | $1\ \text{are} = 100\ \text{m}^2$ |
| | $1\ \text{acre}$ | $43{,}560\ \text{ft}^2 = 4{,}840\ \text{yd}^2 = 4{,}046.86\ \text{m}^2$[^acre] | $0.4047\ \text{ha}$ |
| **Angle** | $1\ \text{rev}$ | $360^\circ = 2\pi\ \text{rad} = 400\ \text{grads (gons)} = 6{,}400\ \text{mils}$ | $90^\circ = 100\ \text{grads}$; $1^\circ = 60' = 3{,}600''$ |
| **Volume & Philippine** | $1\ \text{m}^3$ (`stere`) | $1{,}000\ \text{L} = 35.315\ \text{ft}^3 = 264.17\ \text{US gal}$ | $1\ \text{ft}^3 = 7.481\ \text{US gal} = 28.317\ \text{L} = 1{,}728\ \text{in}^3$ |
| | $1\ \text{US gallon}$ | $231\ \text{in}^3 = 3.7854\ \text{L} = 4\ \text{qt} = 8\ \text{pt}$ | $1\ \text{Imperial (UK) gal} = 277.42\ \text{in}^3 = 4.546\ \text{L}$ |
| | $1\ \text{bbl} / 1\ \text{drum}$ | $42\ \text{US gal}$ ($0.1590\ \text{m}^3$) / $55\ \text{US gal}$ | Petroleum barrel vs. standard drum |
| | $1\ \text{ganta}$ | $3\ \text{L} = 8\ \text{chupas}$ | Philippine traditional dry/liquid measure |
| | $1\ \text{cavan}$ | $25\ \text{gantas} = 75\ \text{L} = 0.075\ \text{m}^3$ | Grain measure |
| **Mass (Misc.)** | $1\ \text{short ton} / \text{long ton} / \text{tonne}$ | $2{,}000\ \text{lbm}$ / $2{,}240\ \text{lbm}$ / $1{,}000\ \text{kg}$ | $1\ \text{tonne} = 2{,}204.6\ \text{lbm}$; $1\ \text{quintal} = 100\ \text{kg}$ |
| | $1\ \text{lbm}$ | $16\ \text{oz} = 7{,}000\ \text{grains} = 0.453592\ \text{kg}$ | $1\ \text{scruple} = 20\ \text{grains}$; $1\ \text{kip} = 1{,}000\ \text{lbf}$ |

*(Conversions.pdf, p. 1; ES Constants, pp. 3, 5–8, 10)*

> [!example] Worked Example 1. Maritime, Surveying, and Philippine Traditional Units (Board Pattern)
> (a) A ship cruises at $21\ \text{knots}$ for $21\ \text{h}$. Find the distance traveled in nautical miles, statute miles (using both the board factor $1\ \text{nmi} = 6{,}080\ \text{ft}$ and the international definition $1\ \text{nmi} = 1{,}852\ \text{m}$), and kilometers.
> (b) Convert a bridge span of $5\ \text{furlongs}$ to yards and meters, and convert $2.5\ \text{cavans}$ of rice to liters and cubic meters.
>
> **Basis.** $1\ \text{knot} = 1\ \text{nmi/h}$; $1\ \text{statute mi} = 5{,}280\ \text{ft} = 1{,}609.344\ \text{m}$; $1\ \text{furlong} = 220\ \text{yd}$; $1\ \text{cavan} = 25\ \text{gantas}$; $1\ \text{ganta} = 3\ \text{L}$.
>
> **Step 1. Ship distance in nautical miles and kilometers**
> $$d = v t = \left(21\ \frac{\text{nmi}}{\text{h}}\right)(21\ \text{h}) = 441\ \text{nmi}$$
> $$d_{\text{km}} = (441\ \text{nmi})\left(1.852\ \frac{\text{km}}{\text{nmi}}\right) = 816.73\ \text{km}$$
>
> **Step 2. Statute miles via board factor vs. international factor**
> $$d_{\text{mi, board}} = (441\ \text{nmi})\left(\frac{6{,}080\ \text{ft}}{1\ \text{nmi}}\right)\left(\frac{1\ \text{mi}}{5{,}280\ \text{ft}}\right) = 507.82\ \text{statute mi}$$
> $$d_{\text{mi, ES}} = (441\ \text{nmi})\left(1.152\ \frac{\text{mi}}{\text{nmi}}\right) = 508.03\ \text{statute mi}, \qquad d_{\text{mi, intl}} = \frac{816.73\ \text{km}}{1.609344\ \text{km/mi}} = 507.49\ \text{statute mi}$$
>
> **Step 3. Surveying span and Philippine grain volume**
> $$L = (5\ \text{furlongs})\left(220\ \frac{\text{yd}}{\text{furlong}}\right) = 1{,}100\ \text{yd} = (1{,}100\ \text{yd})\left(0.9144\ \frac{\text{m}}{\text{yd}}\right) = 1{,}005.84\ \text{m}$$
> $$V = (2.5\ \text{cavans})\left(25\ \frac{\text{gantas}}{\text{cavan}}\right)\left(3\ \frac{\text{L}}{\text{ganta}}\right) = 187.5\ \text{L} = 0.1875\ \text{m}^3$$
>
> > [!success] Answer
> > (a) $441\ \text{nmi}$, $507.5\text{ to }508.0\ \text{statute mi}$ (depending on $1.1515$ vs. $1.152$), and $816.73\ \text{km}$.
> > (b) $1{,}100\ \text{yd}$ ($1{,}005.84\ \text{m}$); $187.5\ \text{L}$ ($0.1875\ \text{m}^3$).

> [!example] Worked Example 2. Circular Mils and Metric Prefixes
> A round copper wire has a diameter of $2.59\ \text{mm}$. Determine its diameter in mils and its cross-sectional area in circular mils ($\text{CM}$) and square inches ($\text{in}^2$). Also express a He-Ne laser wavelength of $632.8\ \text{nm}$ in micrometers and Ångströms.
>
> **Basis.** $1\ \text{in} = 25.4\ \text{mm}$ (exact); $1\ \text{mil} = 0.001\ \text{in}$; $1\ \text{nm} = 10^{-9}\ \text{m} = 10\ \text{\AA}$.
>
> **Step 1. Diameter in inches and mils**
> $$d = \frac{2.59\ \text{mm}}{25.4\ \text{mm/in}} = 0.101969\ \text{in}$$
> $$d_{\text{mil}} = \frac{0.101969\ \text{in}}{0.001\ \text{in/mil}} = 101.97\ \text{mil}$$
>
> **Step 2. Area in circular mils and square inches**
> $$A_{\text{CM}} = (101.969\ \text{mil})^2 = 10{,}397.6\ \text{CM}$$
> $$A_{\text{in}^2} = \frac{\pi}{4}(0.101969\ \text{in})^2 = 8.166 \times 10^{-3}\ \text{in}^2$$
>
> **Step 3. Wavelength prefix conversions**
> $$\lambda = (632.8\ \text{nm})\left(\frac{10^{-9}\ \text{m}}{1\ \text{nm}}\right)\left(\frac{1\ \mu\text{m}}{10^{-6}\ \text{m}}\right) = 0.6328\ \mu\text{m}$$
> $$\lambda = (632.8\ \text{nm})\left(\frac{10\ \text{\AA}}{1\ \text{nm}}\right) = 6{,}328\ \text{\AA}$$
>
> > [!success] Answer
> > $d = 101.97\ \text{mil}$, $A = 10{,}398\ \text{CM} = 0.008166\ \text{in}^2$; $\lambda = 0.6328\ \mu\text{m} = 6{,}328\ \text{\AA}$.

---

## 2. Dimensional analysis, homogeneity, and empirical equations

A **dimension** is the physical nature of a quantity independent of the unit chosen (length $[L]$ regardless of whether it is measured in meters or feet). Every valid physical equation must satisfy **dimensional homogeneity**: every additive term on both sides of an equation must carry the exact same primary dimensions.

![[phys1-1-02-dimensional-tree.png|480]]
*Derivation tree showing how mechanical, fluid, and thermal engineering dimensions build from the four primary dimensions $[M, L, T, \Theta]$.*

### 2.1 Dimensions of common engineering quantities

Using the $[M, L, T, \Theta]$ basis (and noting the $[F, L, T, \Theta]$ alternative where $[F] = [M L T^{-2}]$):

| Quantity | Defining Relation | $[M, L, T, \Theta]$ | $[F, L, T, \Theta]$ | SI Derived Unit |
|---|---|---|---|---|
| Velocity ($V$) | $dx/dt$ | $L T^{-1}$ | $L T^{-1}$ | $\text{m/s}$ |
| Acceleration ($a, g$) | $dV/dt$ | $L T^{-2}$ | $L T^{-2}$ | $\text{m/s}^2$ |
| Force ($F$) | $ma$ | $M L T^{-2}$ | $F$ | $\text{N} = \text{kg}\cdot\text{m/s}^2$ |
| Pressure / Stress ($p, \tau$) | $F/A$ | $M L^{-1} T^{-2}$ | $F L^{-2}$ | $\text{Pa} = \text{N/m}^2$ |
| Energy / Work ($E, W$) | $F \cdot d$ | $M L^2 T^{-2}$ | $F L$ | $\text{J} = \text{N}\cdot\text{m}$ |
| Power ($P$) | $W/t$ | $M L^2 T^{-3}$ | $F L T^{-1}$ | $\text{W} = \text{J/s}$ |
| Density ($\rho$) | $m/V$ | $M L^{-3}$ | $F L^{-4} T^2$ | $\text{kg/m}^3$ |
| Dynamic viscosity ($\mu$) | $\tau / (dV/dy)$ | $M L^{-1} T^{-1}$ | $F L^{-2} T$ | $\text{Pa}\cdot\text{s}$ |
| Kinematic viscosity ($\nu$) | $\mu / \rho$ | $L^2 T^{-1}$ | $L^2 T^{-1}$ | $\text{m}^2/\text{s}$ |
| Surface tension ($\sigma$) | $F/L$ | $M T^{-2}$ | $F L^{-1}$ | $\text{N/m}$ |
| Specific heat ($c_p, c_v$) | $Q / (m \Delta T)$ | $L^2 T^{-2} \Theta^{-1}$ | $L^2 T^{-2} \Theta^{-1}$ | $\text{J}/(\text{kg}\cdot\text{K})$ |
| Thermal conductivity ($k$) | $\dot{q}'' / (dT/dx)$ | $M L T^{-3} \Theta^{-1}$ | $F T^{-1} \Theta^{-1}$ | $\text{W}/(\text{m}\cdot\text{K})$ |
| Convection coeff. ($h$) | $\dot{q}'' / \Delta T$ | $M T^{-3} \Theta^{-1}$ | $F L^{-1} T^{-1} \Theta^{-1}$ | $\text{W}/(\text{m}^2\cdot\text{K})$ |
| Thermal diffusivity ($\alpha$) | $k / (\rho c_p)$ | $L^2 T^{-1}$ | $L^2 T^{-1}$ | $\text{m}^2/\text{s}$ |

*(ES Constants, pp. 23–24, 29, 32)*[^alpha-label]

> [!tip] Quick fact
> Kinematic viscosity ($\nu$), thermal diffusivity ($\alpha$), and mass diffusivity ($D_{AB}$) all share the exact same dimensions $[L^2 T^{-1}]$ ($\text{m}^2/\text{s}$ or $\text{stokes} = \text{cm}^2/\text{s}$). Transcendental functions ($\sin x$, $\ln x$, $e^x$) and their arguments ($x$) must be dimensionless ($M^0 L^0 T^0$).

### 2.2 Buckingham Pi concept and empirical equations

> [!info] Buckingham Pi theorem
> If a physical process depends on $n$ dimensional variables involving $k$ independent primary dimensions (usually $k = 3$ for $M, L, T$, or $k = 4$ with $\Theta$), the relationship can be reduced to $p = n - k$ independent dimensionless $\Pi$ groups:
> $$\Pi_1 = f(\Pi_2, \Pi_3, \dots, \Pi_{n-k})$$
>
> Example: Pipe pressure drop depends on $(D, V, \rho, \mu, \Delta p/L)$ ($n=5, k=3 \implies 2$ groups): the Euler/Darcy friction factor and the Reynolds number $Re = \rho V D / \mu$.

In contrast to dimensionally homogeneous laws, **empirical correlations** (such as Manning's equation $V = \frac{1.486}{n} R_h^{2/3} S^{1/2}$ in US units vs. $\frac{1.0}{n}$ in SI, or natural convection $h = c (\Delta T / L)^{0.25}$) pack units into a **dimensional constant**. To convert an empirical equation from system $A$ to system $B$, substitute each old variable in terms of the new variable multiplied by its unit-conversion factor, then collect all numeric factors into the new constant.

> [!example] Worked Example 3. Dimensional Homogeneity and Dimensionless Groups
> (a) Position is given by $x = A t^2 + B \sin(\omega t)$, where $x$ is in meters and $t$ is in seconds. Find the dimensions and SI units of $A$, $B$, and $\omega$.
> (b) Verify that Reynolds number $Re = \frac{\rho V D}{\mu}$ is dimensionless and that the Darcy-Weisbach head loss $h_f = f \frac{L}{D} \frac{V^2}{2g}$ has dimensions of length $[L]$ (compute numerical values for $\rho = 998\ \text{kg/m}^3$, $V = 2.5\ \text{m/s}$, $D = 0.05\ \text{m}$, $\mu = 0.001\ \text{Pa}\cdot\text{s}$, $f = 0.02$, $L = 10\ \text{m}$, $g = 9.80665\ \text{m/s}^2$).
>
> **Basis.** Additive terms match $[L]$; argument of $\sin(\cdot)$ is dimensionless.
>
> **Step 1. Dimensions of $A$, $B$, and $\omega$**
> $$[A t^2] = [L] \implies [A] = L T^{-2}\ (\text{m/s}^2)$$
> $$[\omega t] = 1 \implies [\omega] = T^{-1}\ (\text{rad/s})$$
> $$[B \sin(\omega t)] = [L] \implies [B] = L\ (\text{m})$$
>
> **Step 2. Dimensions and check of $Re$ and $h_f$**
> $$[Re] = \frac{[M L^{-3}][L T^{-1}][L]}{[M L^{-1} T^{-1}]} = \frac{M L^{-1} T^{-1}}{M L^{-1} T^{-1}} = M^0 L^0 T^0 = 1$$
> $$Re = \frac{(998\ \text{kg/m}^3)(2.5\ \text{m/s})(0.05\ \text{m})}{0.001\ \text{kg}/(\text{m}\cdot\text{s})} = 124{,}750\ \text{(dimensionless)}$$
> $$[h_f] = [1]\frac{[L]}{[L]} \frac{[L T^{-1}]^2}{[L T^{-2}]} = \frac{L^2 T^{-2}}{L T^{-2}} = L\ (\text{m})$$
> $$h_f = (0.02)\left(\frac{10\ \text{m}}{0.05\ \text{m}}\right)\frac{(2.5\ \text{m/s})^2}{2(9.80665\ \text{m/s}^2)} = 1.2746\ \text{m}$$
>
> > [!success] Answer
> > (a) $[A] = LT^{-2}\ (\text{m/s}^2)$, $[B] = L\ (\text{m})$, $[\omega] = T^{-1}\ (\text{rad/s})$.
> > (b) $Re = 124{,}750$ (dimensionless); $h_f = 1.275\ \text{m}$ ($[L]$).

> [!example] Worked Example 4. Converting an Empirical Equation Across Unit Systems
> For laminar natural convection on a vertical plate in air, a standard empirical correlation in English units is
> $$h = 0.29 \left(\frac{\Delta T}{L}\right)^{0.25}$$
> where $h$ is in $\text{Btu}/(\text{h}\cdot\text{ft}^2\cdot{}^\circ\text{F})$, $\Delta T$ is in ${}^\circ\text{F}$, and $L$ is in $\text{ft}$. Convert this equation to SI so that $h'$ is in $\text{W}/(\text{m}^2\cdot\text{K})$, $\Delta T'$ is in $\text{K}$ (or ${}^\circ\text{C}$), and $L'$ is in $\text{m}$.
>
> **Basis.** $1\ \text{Btu} = 1{,}055.056\ \text{J}$, $1\ \text{ft} = 0.3048\ \text{m}$, $1\ \text{h} = 3{,}600\ \text{s}$, and temperature interval $\Delta T_{\text{F}} = 1.8\,\Delta T'_{\text{K}}$.
>
> **Step 1. Find the conversion factor for $h$**
> $$1\ \frac{\text{Btu}}{\text{h}\cdot\text{ft}^2\cdot{}^\circ\text{F}} = \frac{1{,}055.056\ \text{J}}{(3{,}600\ \text{s})(0.3048\ \text{m})^2 \left(\frac{1}{1.8}\ \text{K}\right)} = 5.67826\ \frac{\text{W}}{\text{m}^2\cdot\text{K}}$$
>
> **Step 2. Express old variables ($h, \Delta T, L$) in terms of new SI variables ($h', \Delta T', L'$)**
> $$h = \frac{h'}{5.67826}, \qquad \Delta T = 1.8\,\Delta T', \qquad L = \frac{L'}{0.3048}$$
>
> **Step 3. Substitute into the correlation and isolate $h'$**
> $$\frac{h'}{5.67826} = 0.29 \left(\frac{1.8\,\Delta T'}{L' / 0.3048}\right)^{0.25} = 0.29 (0.54864)^{0.25} \left(\frac{\Delta T'}{L'}\right)^{0.25}$$
> $$h' = (5.67826)(0.29)(0.86064)\left(\frac{\Delta T'}{L'}\right)^{0.25} = 1.4172 \left(\frac{\Delta T'}{L'}\right)^{0.25}$$
>
> > [!success] Answer
> > $h' = 1.42 \left(\dfrac{\Delta T'}{L'}\right)^{0.25}\ \text{W}/(\text{m}^2\cdot\text{K})$ (with $\Delta T'$ in $\text{K}$ or ${}^\circ\text{C}$ and $L'$ in $\text{m}$).

---

## 3. Measurement, significant figures, scientific notation, and estimation

Every measured value carries finite precision fixed by the instrument scale. Recording extra calculator digits that exceed measurement precision implies false certainty.

![[phys1-1-03-sig-figs-and-rounding.png|480]]
*Digit-by-digit identification of significant figures (left) and the distinction between accuracy and precision (right).*

### 3.1 Accuracy, precision, and significant-figure rules

> [!info] Accuracy vs. precision
> **Accuracy** is how close a measurement is to the true or accepted value (governed by systematic error or calibration bias).
>
> **Precision** is how tightly repeated measurements cluster around one another (governed by random error and instrument resolution).

**Counting significant figures (SF):**
1. **All nonzero digits** ($1$–$9$) are significant ($34.7$ has $3\ \text{SF}$).
2. **Trapped zeros** between nonzero digits are significant ($4005$ has $4\ \text{SF}$).
3. **Leading zeros** to the left of the first nonzero digit are placeholders and are **never** significant ($0.00405$ has $3\ \text{SF}$).
4. **Trailing zeros after a decimal point** are significant ($0.004050$ has $4\ \text{SF}$; $12.00$ has $4\ \text{SF}$).
5. **Trailing zeros in an integer without a decimal point** are ambiguous ($4050$ could be $3$ or $4\ \text{SF}$). Remove ambiguity using **scientific notation**: $4.05 \times 10^3$ ($3\ \text{SF}$) vs. $4.050 \times 10^3$ ($4\ \text{SF}$).
6. **Exact definitions and counted integers** (such as $1\ \text{in} = 2.54\ \text{cm}$, $1\ \text{min} = 60\ \text{s}$, or the factor $2$ in $2\pi r$) have **infinite** significant figures and never limit precision.

**Arithmetic propagation rules:**
- **Addition and subtraction:** The result keeps the **fewest decimal places** among the operands ($12.48 + 3.2 = 15.68 \to 15.7$, bounded by $1$ decimal place in $3.2$).
- **Multiplication and division:** The result keeps the **fewest significant figures** among the operands ($2.41 \times 3.1 = 7.471 \to 7.5$, bounded by $2\ \text{SF}$ in $3.1$).
- **Multi-step calculations:** Carry **at least 2 extra guard digits** in intermediate steps and round **only the final answer** to prevent cumulative rounding drift.

> [!tip] Quick fact
> On the Philippine ME board exam, carry full calculator precision (4–5 digits minimum) through intermediate steps and match the printed choice at the end. When adding or subtracting, decimal places govern; when multiplying or dividing, significant figures govern.

### 3.2 Order-of-magnitude estimation and sanity checks

Before accepting any calculator result, estimate the answer to the nearest power of $10$ by rounding inputs to one digit. Useful engineering sanity benchmarks from standard conversions:
- $1\ \text{lbf/ft}^3 \approx 157\ \text{N/m}^3$ (so water at $62.4\ \text{lbf/ft}^3$ is $62.4 \times 0.1571 \approx 9.80\ \text{kN/m}^3$).
- $1\ \text{atm} \approx 101.3\ \text{kPa} \approx 100\ \text{kPa} \approx 10\ \text{m H}_2\text{O}$ (so $50\ \text{kPa}$ is roughly half an atmosphere, $\approx 5.1\ \text{m H}_2\text{O}$).
- $1\ \text{kW} \approx 1.34\ \text{hp}$ (a motor rated in $\text{hp}$ always has a *larger* number than its $\text{kW}$ rating: $10\ \text{kW} \approx 13.4\ \text{hp}$).

> [!example] Worked Example 5. Significant Figures and Estimation
> (a) A cylindrical steel bar has measured diameter $d = 5.24\ \text{cm}$, length $L = 1.250\ \text{m}$, and density $\rho = 7{,}850\ \text{kg/m}^3$ (taken as $3\ \text{SF}$). Compute its volume and mass with correct significant figures, and check by 1-digit estimation.
> (b) Evaluate $(12.48 + 3.2) \times 0.0451 / 2.1$ with proper intermediate guard digits and final significant figures.
>
> **Basis.** Exact geometric factor $\pi/4$ does not limit SF; $d = 5.24\ \text{cm}$ ($3\ \text{SF}$), $L = 1.250\ \text{m}$ ($4\ \text{SF}$), $\rho = 7.85 \times 10^3\ \text{kg/m}^3$ ($3\ \text{SF}$).
>
> **Step 1. Order-of-magnitude check for the bar**
> $$d \approx 0.05\ \text{m}, \quad L \approx 1\ \text{m} \implies V \approx 0.8 (0.0025)(1) \approx 2 \times 10^{-3}\ \text{m}^3, \quad m \approx 8{,}000 \times 2 \times 10^{-3} \approx 16\ \text{kg}$$
>
> **Step 2. Volume and mass with guard digits, then round to 3 SF**
> $$V = \frac{\pi}{4}(0.0524\ \text{m})^2(1.250\ \text{m}) = 2.69564 \times 10^{-3}\ \text{m}^3 \to 2.70 \times 10^{-3}\ \text{m}^3$$
> $$m = \rho V = \left(7{,}850\ \frac{\text{kg}}{\text{m}^3}\right)(2.69564 \times 10^{-3}\ \text{m}^3) = 21.161\ \text{kg} \to 21.2\ \text{kg}$$
>
> **Step 3. Combined arithmetic expression**
> $$12.48 + 3.2 = 15.68 \quad (\text{1 decimal place limits the sum to } 15.7,\ 3\ \text{SF; keep } 15.68 \text{ as guard value})$$
> $$\frac{15.68 \times 0.0451}{2.1} = 0.33675 \to 0.34 \quad (\text{limited to 2 SF by } 2.1)$$
>
> > [!success] Answer
> > (a) $V = 2.70 \times 10^{-3}\ \text{m}^3$, $m = 21.2\ \text{kg}$ (matches the $\sim 20\ \text{kg}$ estimate).
> > (b) $0.34$ ($2\ \text{SF}$).

---

## 4. Mass, force, weight, and gravity ($g_c$ and reference frames)

Confusion between mass and weight is the single most frequent conceptual trap in basic engineering sciences.

> [!info] Mass vs. weight
> **Mass ($m$)** is an intrinsic scalar property measuring the quantity of matter and a body's **inertia** (resistance to change in velocity). Mass is independent of location in the universe.
>
> **Weight ($W$)** is a vector force equal to the gravitational attraction exerted on a body by a celestial body (such as Earth or the Moon). Weight varies directly with the local gravitational acceleration $g$.
>
> *(Capote & Mandawe, p. 455; Lesson 14, slides 68–75)*

![[phys1-1-04-mass-weight-earth-moon.png|480]]
*A spring scale measures local gravitational force ($W = mg/g_c$) and drops from $30.0\ \text{lbf}$ on Earth to $5.10\ \text{lbf}$ on the Moon, while a two-pan beam balance compares against a reference mass and reads $30.0\ \text{lbm}$ in both locations.*

### 4.1 Newton's Second Law and $g_c$

In **SI** and **British Gravitational (slug)** units, mass and force are coherent, so $g_c = 1$ (omitted):
$$F = ma, \qquad W = mg$$

In **English Engineering units**, mass is in $\text{lbm}$ and force is in $\text{lbf}$. Because $1\ \text{lbf}$ is defined as the force required to accelerate $1\ \text{lbm}$ at $g_0 = 32.174\ \text{ft/s}^2$, Newton's second law requires the conversion constant $g_c$:
$$g_c = 32.174\ \frac{\text{lbm}\cdot\text{ft}}{\text{lbf}\cdot\text{s}^2}, \qquad F = \frac{ma}{g_c}, \qquad W = \frac{mg}{g_c}$$

**Never confuse $g$ with $g_c$.** The gravitational acceleration $g$ varies with altitude and planet ($g_{\text{Earth}} \approx 9.80665\ \text{m/s}^2 \approx 32.174\ \text{ft/s}^2$; $g_{\text{Moon}} \approx g/6 \approx 1.62\text{ to }1.67\ \text{m/s}^2$ or $5.47\ \text{ft/s}^2$), whereas $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ is a **universal unit-conversion constant** that stays $32.174$ even on the Moon or in deep space.[^lbm-lbf]

Similarly, in **energy and fluid equations** written with $\text{lbm}$:
$$\text{KE} = \frac{m V^2}{2 g_c}\ (\text{ft}\cdot\text{lbf}), \qquad \text{PE} = \frac{m g z}{g_c}\ (\text{ft}\cdot\text{lbf}), \qquad \gamma = \frac{\rho g}{g_c}\ (\text{lbf/ft}^3)$$

> [!warning] Spring scale vs. beam balance
> A **spring scale** stretches until $k x = W = mg/g_c$, so it reads **weight** and drops by $g_{\text{Moon}}/g_{\text{Earth}} \approx 1/6$ on the Moon. A **two-pan beam balance** equates $m_1 g = m_2 g$, so $g$ cancels out and it reads **mass** identically anywhere $g > 0$. *(Lesson 14, slides 70–74)*

### 4.2 Universal gravitation

Newton's Law of Universal Gravitation gives the attractive force between any two point masses $m_1$ and $m_2$ separated by center-to-center distance $r$:
$$F = \frac{G m_1 m_2}{r^2}, \qquad G = 6.674 \times 10^{-11}\ \frac{\text{N}\cdot\text{m}^2}{\text{kg}^2}$$
Near Earth's surface ($m_E \approx 5.98 \times 10^{24}\ \text{kg}$, $r_E \approx 6.37 \times 10^6\ \text{m}$), $g = G m_E / r_E^2 \approx 9.81\ \text{m/s}^2$. *(ES Constants, p. 22)*[^grav-unit]

> [!tip] Quick fact
> Standard Earth gravity on the ME board is $g = 9.81\ \text{m/s}^2$ ($9.80665\ \text{m/s}^2$ exact) or $32.2\ \text{ft/s}^2$ ($32.174\ \text{ft/s}^2$ exact). $1\ \text{slug} = 32.174\ \text{lbm} = 14.594\ \text{kg}$; $1\ \text{hyl} = 9.80665\ \text{kg} = 0.6720\ \text{slug}$. *(ES Constants, pp. 8, 22; Lesson 14, slide 35)*

> [!example] Worked Example 6. Mass, Weight, and Acceleration on Earth and the Moon (Board Pattern)
> (a) An equipment module has a mass of $30\ \text{lbm}$. Find its mass in slugs, and determine its weight in $\text{lbf}$ and $\text{N}$ on the surface of the Moon where $g_{\text{Moon}} = 5.47\ \text{ft/s}^2$.
> (b) A $50\ \text{kg}$ block is pushed up a $30^\circ$ inclined plane with an acceleration of $5\ \text{m/s}^2$. If the coefficient of kinetic friction is $f = 0.015$, calculate the applied pushing force parallel to the plane in $\text{N}$ and $\text{lbf}$.
>
> **Basis.** $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$, $1\ \text{lbf} = 4.44822\ \text{N}$, $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Mass in slugs and lunar weight (Part a)**
> $$m_{\text{slug}} = \frac{30\ \text{lbm}}{32.174\ \text{lbm/slug}} = 0.9324\ \text{slug}$$
> $$W_{\text{Moon}} = \frac{m g_{\text{Moon}}}{g_c} = \frac{(30\ \text{lbm})(5.47\ \text{ft/s}^2)}{32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)} = 5.100\ \text{lbf}$$
> $$W_{\text{Moon, N}} = (5.1004\ \text{lbf})(4.44822\ \text{N/lbf}) = 22.69\ \text{N}$$
>
> **Step 2. Force balance up the $30^\circ$ incline (Part b)**
> $$F_{\text{net}} = m a = (50\ \text{kg})(5\ \text{m/s}^2) = 250.00\ \text{N}$$
> $$W \sin 30^\circ = (50\ \text{kg})(9.81\ \text{m/s}^2)\sin 30^\circ = 245.25\ \text{N}$$
> $$f_k = \mu_k N = \mu_k W \cos 30^\circ = (0.015)(50\ \text{kg})(9.81\ \text{m/s}^2)\cos 30^\circ = 6.37\ \text{N}$$
> $$F = m a + W \sin 30^\circ + f_k = 250.00 + 245.25 + 6.37 = 501.62\ \text{N} = \frac{501.62\ \text{N}}{4.44822\ \text{N/lbf}} = 112.77\ \text{lbf}$$
>
> > [!success] Answer
> > (a) Mass remains $30\ \text{lbm}$ ($0.932\ \text{slug}$); lunar weight is $5.10\ \text{lbf}$ ($22.69\ \text{N}$).
> > (b) Pushing force is $501.6\ \text{N}$ ($112.8\ \text{lbf}$).

> [!example] Worked Example 7. Kinetic Energy and Specific Weight Using $g_c$
> (a) A $1{,}200\ \text{lbm}$ flywheel rim element moves at $85\ \text{ft/s}$. Find its kinetic energy in $\text{ft}\cdot\text{lbf}$ and $\text{Btu}$.
> (b) A gas has a density of $\rho = 0.003\ \text{slug/ft}^3$. Find its specific weight in $\text{lbf/ft}^3$ and $\text{N/m}^3$. Also convert a liquid specific weight of $60\ \text{lbf/ft}^3$ to $\text{kN/m}^3$.
>
> **Basis.** $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$, $1\ \text{Btu} = 778.17\ \text{ft}\cdot\text{lbf}$, $1\ \text{slug}\cdot\text{ft/s}^2 = 1\ \text{lbf}$, $1\ \text{lbf/ft}^3 = 157.087\ \text{N/m}^3$.
>
> **Step 1. Kinetic energy with $g_c$**
> $$\text{KE} = \frac{m V^2}{2 g_c} = \frac{(1{,}200\ \text{lbm})(85\ \text{ft/s})^2}{2\left(32.174\ \frac{\text{lbm}\cdot\text{ft}}{\text{lbf}\cdot\text{s}^2}\right)} = 134{,}736\ \text{ft}\cdot\text{lbf}$$
> $$\text{KE}_{\text{Btu}} = \frac{134{,}736\ \text{ft}\cdot\text{lbf}}{778.17\ \text{ft}\cdot\text{lbf/Btu}} = 173.15\ \text{Btu}$$
>
> **Step 2. Specific weight from slug density (coherent FPS, no $g_c$ needed)**
> $$\gamma_{\text{gas}} = \rho g = \left(0.003\ \frac{\text{slug}}{\text{ft}^3}\right)\left(32.174\ \frac{\text{ft}}{\text{s}^2}\right) = 0.09652\ \frac{\text{lbf}}{\text{ft}^3}$$
> $$\gamma_{\text{gas, SI}} = \left(0.09652\ \frac{\text{lbf}}{\text{ft}^3}\right)\left(157.087\ \frac{\text{N/m}^3}{\text{lbf/ft}^3}\right) = 15.16\ \frac{\text{N}}{\text{m}^3}$$
>
> **Step 3. Converting $60\ \text{lbf/ft}^3$ to $\text{kN/m}^3$**
> $$\gamma = \left(60\ \frac{\text{lbf}}{\text{ft}^3}\right)\left(0.157087\ \frac{\text{kN/m}^3}{\text{lbf/ft}^3}\right) = 9.425\ \frac{\text{kN}}{\text{m}^3}$$
>
> > [!success] Answer
> > (a) $\text{KE} = 134{,}736\ \text{ft}\cdot\text{lbf} = 173.15\ \text{Btu}$.
> > (b) $\gamma_{\text{gas}} = 0.0965\ \text{lbf/ft}^3 = 15.16\ \text{N/m}^3$; $60\ \text{lbf/ft}^3 = 9.425\ \text{kN/m}^3$.

---

## 5. Derived engineering conversions (density, pressure, energy, power, and temperature)

Engineering problems pair unit conversions with four core fluid and thermal definitions: density/gravity, pressure/head, energy/power rates, and temperature scales.

![[phys1-1-05-pressure-and-temp-scales.png|480]]
*Pressure datum relationships showing $P_{\text{abs}}$, $P_{\text{gauge}}$, and $P_{\text{vac}}$ relative to $P_{\text{atm}}$ (left), and alignment of the four temperature scales highlighting the $-40^\circ$ crossover and interval equivalence (right). Based on Capote & Mandawe pp. 404–406.*

### 5.1 Density, specific volume, specific weight, and gravity scales

> [!info] Density, specific weight, specific volume, and specific gravity
> **Mass density ($\rho$):** Mass per unit volume, $\rho = m / V$ ($\text{kg/m}^3$ or $\text{lbm/ft}^3$).[^capote-rho]
>
> **Specific volume ($v$):** Volume per unit mass, $v = V / m = 1 / \rho$ ($\text{m}^3/\text{kg}$ or $\text{ft}^3/\text{lbm}$).
>
> **Specific weight ($\gamma$):** Weight per unit volume, $\gamma = W / V = \rho g$ in SI ($\text{N/m}^3$ or $\text{kN/m}^3$), or $\gamma = \rho g / g_c$ in English Engineering ($\text{lbf/ft}^3$).
>
> **Specific gravity ($\text{SG}$, relative density):** Ratio of a substance's density (or specific weight) to that of a standard reference substance (pure water at $4{}^\circ\text{C}$ for physicists, $15.6{}^\circ\text{C}$ / $60{}^\circ\text{F}$ for engineers):
> $$\text{SG} = \frac{\rho}{\rho_{\text{water}}} = \frac{\gamma}{\gamma_{\text{water}}}$$
>
> *(Capote & Mandawe, pp. 455–456; ES Constants, p. 17; Lesson 14, slides 41–46, 50)*

Standard reference values for water and common board fluids:
- **Water:** $\rho_w = 1{,}000\ \text{kg/m}^3 = 1.0\ \text{g/cm}^3 = 1\ \text{kg/L} = 62.4\ \text{lbm/ft}^3$; $\gamma_w = 9.81\ \text{kN/m}^3 = 62.4\ \text{lbf/ft}^3$; $\text{SG} = 1.0$. *(ES Constants, p. 17; Capote & Mandawe, p. 456)*
- **Seawater / Oil / Mercury / Air:** $\text{SG}_{\text{sea}} = 1.03$, $\text{SG}_{\text{oil}} \approx 0.80$, $\text{SG}_{\text{Hg}} = 13.6$, $\rho_{\text{air}} \approx 1.2\ \text{kg/m}^3 = 0.075\ \text{lbm/ft}^3$. *(ES Constants, p. 17; Lesson 14, slide 47)*

**Hydrometer gravity scales** convert directly to specific gravity at $60{}^\circ\text{F}$:
$${}^\circ\text{API} = \frac{141.5}{\text{SG}_{60/60{}^\circ\text{F}}} - 131.5 \implies \text{SG} = \frac{141.5}{{}^\circ\text{API} + 131.5}$$
$${}^\circ\text{B\'e}\ (\text{heavy, }\text{SG}>1) = 145 - \frac{145}{\text{SG}}, \qquad {}^\circ\text{B\'e}\ (\text{light, }\text{SG}<1) = \frac{140}{\text{SG}} - 130$$

### 5.2 Pressure and hydrostatic head

> [!info] Absolute, gauge, atmospheric, and vacuum pressure
> **Absolute pressure ($P_{\text{abs}}$)** is the true pressure measured above a **perfect vacuum** ($P_{\text{abs}} = 0$).
>
> **Gauge pressure ($P_{\text{gauge}}$)** is measured relative to local atmospheric pressure ($P_{\text{atm}}$):
> $$P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}}$$
>
> **Vacuum pressure ($P_{\text{vac}}$)** denotes pressure *below* atmospheric pressure ($P_{\text{gauge}} = -P_{\text{vac}}$):
> $$P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}}$$
>
> **Hydrostatic head ($h$):** $P = \gamma h = \rho g h$ (in SI), so $h = P / \gamma$.
>
> *(Capote & Mandawe, pp. 405–406; Lesson 14, slides 52–57)*

Standard atmospheric pressure at sea level equals:
$$1\ \text{atm} = 101.325\ \text{kPa} = 1.01325\ \text{bar} = 14.696\ \text{psi}\ (\approx 14.7\ \text{psi}) = 760\ \text{mm Hg} = 760\ \text{torr} = 29.92\ \text{in Hg} = 10.33\ \text{m H}_2\text{O} = 33.9\ \text{ft H}_2\text{O} = 1.0332\ \text{kgf/cm}^2$$

Other key pressure identities: $1\ \text{Pa} = 1\ \text{N/m}^2$[^pa-typo], $1\ \text{kPa} = 1\ \text{kN/m}^2$, $1\ \text{MPa} = 1\ \text{N/mm}^2 = 1{,}000\ \text{kPa}$, $1\ \text{bar} = 100\ \text{kPa} = 10^6\ \text{dynes/cm}^2$, $1\ \text{mbar} = 100\ \text{Pa} = 1{,}000\ \text{dynes/cm}^2$, and $1\ \text{psi} = 6.8948\ \text{kPa}$. *(Conversions.pdf, p. 2; ES Constants, pp. 12, 29)*

### 5.3 Work, energy, heat, and power

| Quantity | Unit Equivalence | Notes / Board Conventions |
|---|---|---|
| **Work & Energy** | $1\ \text{J} = 1\ \text{N}\cdot\text{m} = 1\ \text{W}\cdot\text{s} = 10^7\ \text{ergs}$ | $1\ \text{kJ} = 1\ \text{kPa}\cdot\text{m}^3$; $1\ \text{kWh} = 3{,}600\ \text{kJ}$ |
| | $1\ \text{cal} = 4.187\ \text{J}$ ($4.1868\ \text{J}$ IT) | $1\ \text{kcal} = 4.187\ \text{kJ}$ |
| | $1\ \text{Btu} = 1.055\ \text{kJ} = 778.17\ \text{ft}\cdot\text{lbf} \approx 778\ \text{ft}\cdot\text{lbf} = 252\ \text{cal}$ | $1\ \text{therm} = 100{,}000\ \text{Btu}$; $1\ \text{CHU} = 1.8\ \text{Btu} = 1.899\ \text{kJ}$ |
| | $1\ \text{ft}\cdot\text{lbf} = 1.3558\ \text{J}$; $1\ \text{eV} = 1.602 \times 10^{-19}\ \text{J}$ | |
| **Mechanical Power** | $1\ \text{hp} = 550\ \text{ft}\cdot\text{lbf/s} = 33{,}000\ \text{ft}\cdot\text{lbf/min}$ | $= 2{,}544.4\ \text{Btu/h}\ (\approx 2{,}545\ \text{Btu/h}) = 42.4\ \text{Btu/min}$ |
| | $1\ \text{hp} = 745.7\ \text{W} \approx 0.746\ \text{kW} = 1.0139\ \text{MHP}$ | $1\ \text{kW} = 3{,}412.14\ \text{Btu/h}\ (\approx 3{,}413\ \text{Btu/h})$ |
| **Metric HP (MHP / PS / CV)** | $1\ \text{MHP} = 75\ \text{kgf}\cdot\text{m/s} = 735.5\ \text{W} \approx 0.736\ \text{kW}$ | Used in European/Asian machinery specs |
| **Boiler HP (BHP)** | $1\ \text{BHP} = 33{,}475\ \text{Btu/h}\ (\approx 33{,}480\ \text{Btu/h}) = 35{,}322\ \text{kJ/h} = 9.81\ \text{kW}$ | Board-fixed definition (PSME / ASME) |
| **Refrigeration (TR)** | $1\ \text{TR} = 12{,}000\ \text{Btu/h} = 200\ \text{Btu/min} = 3.517\ \text{kW}$ ($3.516\ \text{kW}$) | $1\ \text{TR} = 4\ \text{frigories/s}$? No: $1\ \text{TR} \approx 3{,}024\ \text{kcal/h} \approx 50.4\ \text{kcal/min}$[^frigorie]; $\text{EER} = 3.412\,\text{COP}$ |
| **Shaft Power ($T, N$)** | $P_{\text{kW}} = \dfrac{T_{\text{N}\cdot\text{mm}}\,N_{\text{rpm}}}{9.549 \times 10^6}$, $\quad P_{\text{hp}} = \dfrac{T_{\text{in}\cdot\text{lbf}}\,N_{\text{rpm}}}{63{,}025}$ | Derived from $P = T \omega = 2\pi T N / 60$ |

*(Conversions.pdf, pp. 1–2; ES Constants, pp. 9, 13, 25, 33)*

### 5.4 Temperature scales: points vs. intervals

Temperature conversions split into **point conversions** (converting a specific state reading) and **interval conversions** (converting a temperature difference $\Delta T$ in specific-heat or heat-transfer formulas).

- **Point conversions:**
  $$t_{\text{F}} = \frac{9}{5} t_{\text{C}} + 32, \qquad t_{\text{C}} = \frac{5}{9}(t_{\text{F}} - 32)$$
  $$T_{\text{K}} = t_{\text{C}} + 273.15\ (\text{board often } +273), \qquad T_{\text{R}} = t_{\text{F}} + 459.67\ (\text{board often } +460)$$
  The Celsius and Fahrenheit scales intersect at $-40{}^\circ\text{C} = -40{}^\circ\text{F}$. Absolute zero is $0\ \text{K} = -273.15{}^\circ\text{C} = 0\ {}^\circ\text{R} = -459.67{}^\circ\text{F}$. *(Capote & Mandawe, p. 404; Lesson 14, slides 48–49, 51)*

- **Interval conversions ($\Delta T$, never add $32$, $273$, or $460$!):**
  $$\Delta T_{\text{K}} = \Delta t_{\text{C}} = \frac{5}{9} \Delta t_{\text{F}} = \frac{5}{9} \Delta T_{\text{R}}, \qquad \Delta t_{\text{F}} = \Delta T_{\text{R}} = \frac{9}{5} \Delta t_{\text{C}} = \frac{9}{5} \Delta T_{\text{K}}$$
  Specific heats carry interval temperature in the denominator ($1\ \text{Btu}/(\text{lbm}\cdot{}^\circ\text{R}) = 4.1868\ \text{kJ}/(\text{kg}\cdot\text{K})$), whereas enthalpy ($h_f, h_g$) carries **energy per unit mass only** ($\text{Btu/lbm}$ or $\text{kJ/kg}$).[^enthalpy-unit] *(Conversions.pdf, p. 2; Capote & Mandawe, p. 404)*

> [!tip] Quick fact
> When computing $\Delta T = T_2 - T_1$, **never add 32 or 273**. A change of $18{}^\circ\text{F}$ is always $10{}^\circ\text{C} = 10\ \text{K}$, whereas a reading of $18{}^\circ\text{F}$ is $-7.78{}^\circ\text{C} = 265.37\ \text{K}$. *(Capote & Mandawe, p. 404)*

> [!example] Worked Example 8. Specific Gravity, API Gravity, and Vacuum Head
> (a) A crude oil has $\text{SG} = 0.85$ at $60{}^\circ\text{F}$. Determine its density in $\text{kg/m}^3$ and $\text{lbm/ft}^3$, its specific weight in $\text{kN/m}^3$, and its API gravity in ${}^\circ\text{API}$.
> (b) A steam condenser operates at a vacuum reading of $640\ \text{mm Hg}$ when the local barometer reads $750\ \text{mm Hg}$. Find the absolute pressure inside the condenser in $\text{kPa}$, $\text{psia}$, and equivalent meters of water head.
>
> **Basis.** $\rho_w = 1{,}000\ \text{kg/m}^3 = 62.4\ \text{lbm/ft}^3$; $\gamma_w = 9.81\ \text{kN/m}^3$; $760\ \text{mm Hg} = 101.325\ \text{kPa} = 14.696\ \text{psia}$.
>
> **Step 1. Oil properties and ${}^\circ\text{API}$ (Part a)**
> $$\rho_{\text{oil}} = (0.85)(1{,}000\ \text{kg/m}^3) = 850.0\ \text{kg/m}^3, \qquad \rho_{\text{oil, Eng}} = (0.85)(62.4\ \text{lbm/ft}^3) = 53.04\ \text{lbm/ft}^3$$
> $$\gamma_{\text{oil}} = (0.85)(9.81\ \text{kN/m}^3) = 8.338\ \text{kN/m}^3$$
> $${}^\circ\text{API} = \frac{141.5}{0.85} - 131.5 = 34.97\ {}^\circ\text{API}$$
>
> **Step 2. Absolute pressure and water head (Part b)**
> $$P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}} = 750\ \text{mm Hg} - 640\ \text{mm Hg} = 110.0\ \text{mm Hg abs}$$
> $$P_{\text{abs, kPa}} = (110.0\ \text{mm Hg})\left(\frac{101.325\ \text{kPa}}{760\ \text{mm Hg}}\right) = 14.665\ \text{kPa}$$
> $$P_{\text{abs, psia}} = (110.0\ \text{mm Hg})\left(\frac{14.696\ \text{psia}}{760\ \text{mm Hg}}\right) = 2.127\ \text{psia}$$
> $$h_{\text{H}_2\text{O}} = \frac{P_{\text{abs}}}{\gamma_w} = \frac{14.665\ \text{kN/m}^2}{9.81\ \text{kN/m}^3} = 1.495\ \text{m H}_2\text{O}$$
>
> > [!success] Answer
> > (a) $\rho = 850\ \text{kg/m}^3 = 53.04\ \text{lbm/ft}^3$, $\gamma = 8.338\ \text{kN/m}^3$, $34.97\ {}^\circ\text{API}$.
> > (b) $P_{\text{abs}} = 14.67\ \text{kPa} = 2.127\ \text{psia} = 1.495\ \text{m H}_2\text{O}$.

> [!example] Worked Example 9. Refrigeration Capacity, Power Conversions, and Temperature Intervals
> A water-cooled chiller provides $15\ \text{TR}$ of cooling while its compressor draws $11.5\ \text{kW}$. Condenser cooling water enters at $85{}^\circ\text{F}$ and leaves at $95{}^\circ\text{F}$. Find:
> (a) the cooling capacity in $\text{kW}$ and $\text{Btu/h}$,
> (b) the $\text{COP}$ and $\text{EER}$,
> (c) the compressor power in mechanical $\text{hp}$ and metric $\text{MHP}$, and
> (d) the entering water temperature in ${}^\circ\text{C}$ and $\text{K}$ and the temperature rise $\Delta T$ in ${}^\circ\text{C}$ and $\text{K}$.
>
> **Basis.** $1\ \text{TR} = 12{,}000\ \text{Btu/h} = 3.51685\ \text{kW}$ ($3.516\ \text{kW}$ in `ES Constants`); $1\ \text{hp} = 0.7457\ \text{kW}$; $1\ \text{MHP} = 0.7355\ \text{kW}$.
>
> **Step 1. Cooling capacity, COP, and EER**
> $$\dot{Q}_L = (15\ \text{TR})(3.51685\ \text{kW/TR}) = 52.75\ \text{kW} \quad (\text{or } 52.74\ \text{kW using } 3.516)$$
> $$\dot{Q}_{L,\text{Btu/h}} = (15\ \text{TR})(12{,}000\ \text{Btu/(h}\cdot\text{TR)}) = 180{,}000\ \text{Btu/h}$$
> $$\text{COP} = \frac{\dot{Q}_L}{\dot{W}_{\text{in}}} = \frac{52.753\ \text{kW}}{11.5\ \text{kW}} = 4.587$$
> $$\text{EER} = \frac{180{,}000\ \text{Btu/h}}{11{,}500\ \text{W}} = 15.65\ \frac{\text{Btu}}{\text{W}\cdot\text{h}} \quad (= 3.412 \times 4.587 = 15.65)$$
>
> **Step 2. Mechanical and metric horsepower**
> $$P_{\text{hp}} = \frac{11.5\ \text{kW}}{0.7457\ \text{kW/hp}} = 15.42\ \text{hp}, \qquad P_{\text{MHP}} = \frac{11.5\ \text{kW}}{0.7355\ \text{kW/MHP}} = 15.64\ \text{MHP}$$
>
> **Step 3. Temperature point vs. temperature interval**
> $$t_1 = \frac{5}{9}(85 - 32) = 29.44{}^\circ\text{C}, \qquad T_1 = 29.44 + 273.15 = 302.59\ \text{K}$$
> $$\Delta T_{\text{F}} = 95{}^\circ\text{F} - 85{}^\circ\text{F} = 10.0{}^\circ\text{F} \implies \Delta T_{\text{C}} = \Delta T_{\text{K}} = \frac{5}{9}(10.0{}^\circ\text{F}) = 5.56{}^\circ\text{C} = 5.56\ \text{K}$$
>
> > [!success] Answer
> > (a) $52.75\ \text{kW}$ ($180{,}000\ \text{Btu/h}$); (b) $\text{COP} = 4.59$, $\text{EER} = 15.65\ \text{Btu/(W}\cdot\text{h)}$; (c) $15.42\ \text{hp}$ ($15.64\ \text{MHP}$); (d) $t_1 = 29.44{}^\circ\text{C} = 302.59\ \text{K}$, $\Delta T = 5.56{}^\circ\text{C} = 5.56\ \text{K}$.

---

## 6. Self-checks

> [!question]- 1. Why does $1\ \text{cm}^3$ equal $10^{-6}\ \text{m}^3$ instead of $10^{-2}\ \text{m}^3$, and what happens if you forget to cube the prefix?
> > [!success]- Answer
> > The prefix $\text{centi}$ ($10^{-2}$) is part of the linear unit $\text{cm}$, so cubing the length cubes the prefix: $(10^{-2}\ \text{m})^3 = 10^{-6}\ \text{m}^3$. Forgetting to cube the prefix produces an answer off by a factor of $10^4$ (four orders of magnitude).

> [!question]- 2. A textbook prints $F = G m_1 m_2 / r^2$ with $G = 6.67 \times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}$. How can you prove by dimensional homogeneity that this unit is defective?
> > [!success]- Answer
> > Substituting the printed unit into $G m_1 m_2 / r^2$ yields $(\text{N}\cdot\text{m}^2/\text{kg})(\text{kg})(\text{kg})/\text{m}^2 = \text{N}\cdot\text{kg}$, which is not force ($\text{N}$). Therefore the denominator must be $\text{kg}^2$: $[G] = \text{N}\cdot\text{m}^2/\text{kg}^2 = M^{-1} L^3 T^{-2}$.

> [!question]- 3. How many significant figures does $0.03040\ \text{m}$ have, and how does $(15.2 - 14.95) \times 8.42$ round?
> > [!success]- Answer
> > $0.03040\ \text{m}$ has $4\ \text{SF}$ (the two leading zeros are placeholders; the trapped zero and trailing zero after the decimal are significant). In $(15.2 - 14.95) \times 8.42$, the subtraction $15.2 - 14.95 = 0.25$ is limited to $1$ decimal place ($0.3$, i.e. $1\ \text{SF}$), so keeping guard digits gives $0.25 \times 8.42 = 2.105 \to 2$ ($1\ \text{SF}$).

> [!question]- 4. A steel block balances a $20\ \text{kg}$ reference mass on a two-pan beam balance on Earth, and a spring scale underneath reads $196.1\ \text{N}$. What does each instrument read on the Moon ($g_{\text{Moon}} = 1.62\ \text{m/s}^2$)?
> > [!success]- Answer
> > The beam balance compares $m_{\text{block}} g_{\text{Moon}} = m_{\text{ref}} g_{\text{Moon}}$, so it still balances at $20\ \text{kg}$. The spring scale measures local weight $W = m g_{\text{Moon}} = (20\ \text{kg})(1.62\ \text{m/s}^2) = 32.4\ \text{N}$.

> [!question]- 5. Why is $g_c$ retained in $W = mg/g_c$ on the Moon, and why does its numerical value stay $32.174$?
> > [!success]- Answer
> > $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ is a fixed definition linking $\text{lbm}$ and $\text{lbf}$, not a local acceleration. Only $g$ changes with location ($g_{\text{Moon}} = 5.47\ \text{ft/s}^2$); changing $g_c$ to $5.47$ would falsely say the object still weighs $m\ \text{lbf}$ on the Moon.

> [!question]- 6. Which has a larger numerical value for the same fluid: density in $\text{kg/m}^3$ or specific weight in $\text{kN/m}^3$, and why?
> > [!success]- Answer
> > Density in $\text{kg/m}^3$ is roughly $102$ times larger in number ($1{,}000\ \text{kg/m}^3$ vs. $9.81\ \text{kN/m}^3$ for water) because $\gamma = \rho g / 1{,}000\ \text{kN/m}^3$ divides $9.81$ by $1{,}000$. By contrast, in English Engineering units at sea level, $\rho\ (\text{lbm/ft}^3)$ and $\gamma\ (\text{lbf/ft}^3)$ have the exact same number ($62.4$).

> [!question]- 7. If a process cools air from $120{}^\circ\text{F}$ to $75{}^\circ\text{F}$, why is it wrong to compute $\Delta T = \frac{5}{9}(120 - 75 - 32)$?
> > [!success]- Answer
> > Because the $+32$ offset cancels out when subtracting two temperatures: $T_1 - T_2 = (\frac{9}{5}t_1 + 32) - (\frac{9}{5}t_2 + 32) = \frac{9}{5}(t_1 - t_2)$. Subtracting $32$ from a temperature difference shifts the interval by $17.78{}^\circ\text{C}$. The correct interval is $\Delta T = \frac{5}{9}(45{}^\circ\text{F}) = 25{}^\circ\text{C} = 25\ \text{K}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Direct Unit-Chain Conversions & Hydrostatic Head
- **Spot it:** Gives a single value in non-SI or mixed units ($\text{gal}$, $\text{lbf/ft}^3$, $\text{mm Hg}$, $\text{kN/m}^2$ head, $\text{knots}$, $\text{furlongs}$, $\text{fathoms}$) and asks for its equivalent in another unit.
- **3-Minute Steps:**
  1. Write the given with explicit numerator/denominator units.
  2. Multiply by unit-fraction chains until every unwanted unit cancels ($\text{gal} \to \text{L} \to \text{m}^3$; $\text{mm Hg} \to \text{kPa}$ via $\times 101.325/760$).
  3. For water head: $h_{\text{m}} = P_{\text{kPa}} / 9.81$ (in $\text{m H}_2\text{O}$). For specific weight: $\gamma_{\text{kN/m}^3} = 0.15709 \times \gamma_{\text{lbf/ft}^3}$.
- **Traps & conventions:** Watch for $1\ \text{nmi} = 6{,}080\ \text{ft}$ ($1.1515\ \text{mi}$) vs. `ES Constants` $1.152\ \text{mi}$ vs. exact $1{,}852\ \text{m}$ ($1.1508\ \text{mi}$); check which choice matches closest. Remember $1\ \text{acre} = 43{,}560\ \text{ft}^2$ (not $\text{yd}^2$).
- **Sanity check:** $100\ \text{gal} \approx 0.38\ \text{m}^3$; $760\ \text{mm Hg} \approx 101.3\ \text{kPa}$; $62.4\ \text{lbf/ft}^3 \approx 9.81\ \text{kN/m}^3$.

### Pattern 2: Mass, Weight, and $g_c$ on Earth vs. Moon
- **Spot it:** Mentions $\text{lbm}$ and $\text{lbf}$, an astronaut/object on the Moon ($g_{\text{Moon}} \approx g/6$ or $5.47\ \text{ft/s}^2$), or local gravity $g \neq 9.81\ \text{m/s}^2$.
- **3-Minute Steps:**
  1. Separate mass (invariant) from weight (gravity-dependent). If asked for mass on the Moon, copy the Earth mass directly.
  2. In SI: $W = mg$ ($\text{N}$). In English Engineering: $W = mg/g_c$ ($\text{lbf}$) with $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ (or $32.2$ if options are rounded).
  3. If density is given in $\text{slug/ft}^3$, omit $g_c$: $\gamma = \rho g$ directly in $\text{lbf/ft}^3$.
- **Traps & conventions:** Never cancel $g$ with $g_c$ unless $g = 32.174\ \text{ft/s}^2$. Do not confuse $\text{N}$ with $\text{kg}$ (a few legacy problems ask for "weight in kg" meaning $\text{kgf}$, numerically equal to mass in $\text{kg}$ on Earth; check option units).
- **Sanity check:** On the Moon, weight is roughly $1/6$ of Earth weight ($30\ \text{lbm} \to 5.1\ \text{lbf}$).

### Pattern 3: Dimensional Homogeneity & Empirical Equation Conversion
- **Spot it:** Gives an equation with unknown constants ($A, B, C$), asks for dimensions of a fluid/thermal property ($\mu, \nu, k, h$), or asks to convert an equation's constant from US units to SI.
- **3-Minute Steps:**
  1. Replace every variable by its $[M, L, T, \Theta]$ powers; set arguments of $\sin, \cos, \ln, \exp$ to $1$.
  2. Equate exponents of $M, L, T, \Theta$ across every additive term.
  3. To convert an empirical equation, substitute $X_{\text{old}} = (\text{factor}) \cdot X_{\text{new}}$ for each variable, raise factors to the variable's exponent, and multiply through.
- **Traps & conventions:** In thermal correlations, $\Delta T_{\text{F}} = 1.8\,\Delta T_{\text{K}}$ (interval, no $+32$). Do not confuse $\alpha$ (thermal diffusivity $L^2 T^{-1}$ or thermal expansion $\Theta^{-1}$) with $k$ (thermal conductivity $M L T^{-3} \Theta^{-1}$).
- **Sanity check:** Test one sample input point in the original equation, convert the output directly, and compare against the new equation.

### Pattern 4: Pressure Datums, Power/TR, and Temperature Intervals
- **Spot it:** Mentions vacuum pressure, gauge pressure, $\text{TR}$, $\text{hp}$ vs. $\text{MHP}$ vs. $\text{BHP}$, or temperature change $\Delta T$.
- **3-Minute Steps:**
  1. Pressure: $P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}} = P_{\text{atm}} - P_{\text{vac}}$.
  2. Power: divide $\text{kW}$ by $0.7457$ (or $0.746$) for mechanical $\text{hp}$, by $0.7355$ (or $0.736$) for $\text{MHP}$, and multiply $\text{TR}$ by $3.517$ (or $3.516$) for $\text{kW}$.
  3. Temperature: point reading uses $+32$ / $+273.15$ / $+459.67$; difference $\Delta T$ uses only $\times 5/9$ or $\times 9/5$.
- **Traps & conventions:** Using $+32$ on a $\Delta T$; treating vacuum pressure as positive gauge pressure; confusing $\text{hp}$ ($746\ \text{W}$) with $\text{MHP}$ ($736\ \text{W}$) or $\text{BHP}$ ($35{,}322\ \text{kJ/h} = 9.81\ \text{kW}$).
- **Sanity check:** $P_{\text{abs}}$ in a vacuum must lie between $0$ and $P_{\text{atm}}$; $\text{MHP} > \text{hp} > \text{kW}$ numerically for the same shaft power.

---

## Appendix A. Formula sheet

| Relation | Formula | Units / Scope |
|---|---|---|
| Newton's 2nd law (coherent) | $F = ma, \quad W = mg$ | SI ($\text{N, kg, m/s}^2$) or FPS ($\text{lbf, slug, ft/s}^2$) |
| Newton's 2nd law (Eng. Eng.) | $F = \dfrac{ma}{g_c}, \quad W = \dfrac{mg}{g_c}$ | $g_c = 32.174\ \dfrac{\text{lbm}\cdot\text{ft}}{\text{lbf}\cdot\text{s}^2}$ |
| Universal gravitation | $F = \dfrac{G m_1 m_2}{r^2}$ | $G = 6.674 \times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$ |
| Density & specific volume | $\rho = \dfrac{m}{V}, \quad v = \dfrac{1}{\rho}$ | $\text{kg/m}^3$, $\text{m}^3/\text{kg}$ |
| Specific weight | $\gamma = \dfrac{W}{V} = \rho g\ \left(= \dfrac{\rho g}{g_c}\right)$ | $\text{N/m}^3$, $\text{lbf/ft}^3$ ($1\ \text{lbf/ft}^3 = 157.09\ \text{N/m}^3$) |
| Specific gravity | $\text{SG} = \dfrac{\rho}{\rho_w} = \dfrac{\gamma}{\gamma_w}$ | $\rho_w = 1{,}000\ \text{kg/m}^3 = 62.4\ \text{lbm/ft}^3$; $\gamma_w = 9.81\ \text{kN/m}^3$ |
| API & Baumé gravity | ${}^\circ\text{API} = \dfrac{141.5}{\text{SG}} - 131.5$ | ${}^\circ\text{B\'e}_{\text{heavy}} = 145 - \dfrac{145}{\text{SG}}$; ${}^\circ\text{B\'e}_{\text{light}} = \dfrac{140}{\text{SG}} - 130$ |
| Pressure & head | $P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}} = P_{\text{atm}} - P_{\text{vac}}, \quad P = \gamma h$ | $1\ \text{atm} = 101.325\ \text{kPa} = 14.696\ \text{psi} = 760\ \text{mm Hg}$ |
| Circular mils | $A_{\text{CM}} = (d_{\text{mil}})^2, \quad 1\ \text{CM} = \dfrac{\pi}{4}(0.001)^2\ \text{in}^2$ | $1\ \text{mil} = 0.001\ \text{in} = 25.4\ \mu\text{m}$ |
| Kinetic & potential energy | $\text{KE} = \dfrac{m V^2}{2 g_c}, \quad \text{PE} = \dfrac{m g z}{g_c}$ | $\text{ft}\cdot\text{lbf}$ with $m$ in $\text{lbm}$; omit $g_c$ in SI |
| Shaft power | $P_{\text{kW}} = \dfrac{T_{\text{N}\cdot\text{mm}}\,N}{9.549 \times 10^6}, \quad P_{\text{hp}} = \dfrac{T_{\text{in}\cdot\text{lbf}}\,N}{63{,}025}$ | $N$ in $\text{rpm}$ |
| Refrigeration & EER | $1\ \text{TR} = 12{,}000\ \text{Btu/h} = 3.517\ \text{kW}, \quad \text{EER} = 3.412\,\text{COP}$ | $\text{EER}$ in $\text{Btu}/(\text{W}\cdot\text{h})$ |
| Temperature points | $t_{\text{F}} = \dfrac{9}{5}t_{\text{C}} + 32, \quad T_{\text{K}} = t_{\text{C}} + 273.15, \quad T_{\text{R}} = t_{\text{F}} + 459.67$ | Board often uses $+273$ and $+460$ |
| Temperature intervals | $\Delta T_{\text{K}} = \Delta t_{\text{C}} = \dfrac{5}{9}\Delta t_{\text{F}} = \dfrac{5}{9}\Delta T_{\text{R}}$ | No additive offset |

---

## Appendix B. Board traps

1. **Setting $1\ \text{lbm} = 1\ \text{lbf}$ everywhere:** Mass ($\text{lbm}$) and force ($\text{lbf}$) are numerically equal *only* at standard gravity ($g = g_c = 32.174\ \text{ft/s}^2$). On the Moon or in kinetic energy ($mV^2/2g_c$), you must keep $g_c = 32.174$.
2. **Changing $g_c$ on the Moon:** $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ is a unit-definition constant, never the local gravity $g$. Only $g$ changes to $5.47\ \text{ft/s}^2$.
3. **Forgetting to raise prefixes to powers:** $1\ \text{cm}^2 = 10^{-4}\ \text{m}^2$ and $1\ \text{cm}^3 = 10^{-6}\ \text{m}^3$ (not $10^{-2}$). Likewise, $1\ \text{mm}^2 = 10^{-6}\ \text{m}^2$, which is why $1\ \text{MPa} = 1\ \text{N/mm}^2$ while $1\ \text{Pa} = 1\ \text{N/m}^2$.
4. **Adding $32$ or $273$ to a temperature difference ($\Delta T$):** Point readings take offsets; intervals take only the $5/9$ or $9/5$ scale ratio.
5. **Treating vacuum pressure as positive gauge pressure:** A $640\ \text{mm Hg}$ vacuum at $750\ \text{mm Hg}$ barometric pressure means $P_{\text{abs}} = 750 - 640 = 110\ \text{mm Hg}$, not $750 + 640$.
6. **Printed typos in `Conversions.pdf`:** `1 lb = 0.138255 N` is actually $1\ \text{poundal}$ ($1\ \text{lbf} = 4.4482\ \text{N}$); `1 N = 0.1019 kg = 0.0459` omits the `f` on `kgf` and adds a meaningless `0.0459`; `1 acre = 43,560 sq. yards` should be `43,560 sq. ft`; and `1 Pa = 1 N/mm^2` should be `1 N/m^2`.
7. **Printed typos in `ES Constants`:** `1 hyl = 1.055 slug` is wrong ($1\ \text{hyl} = 9.80665\ \text{kg} = 0.6720\ \text{slug}$); $G$ omits the square on $\text{kg}$ ($\text{N}\cdot\text{m}^2/\text{kg}^2$); $\alpha$ on p. 32 is linear thermal expansion, not thermal conductivity; and $h_f, h_g$ on p. 35 carry $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ instead of $\text{Btu/lbm}$.
8. **Printed typo in Capote & Mandawe p. 456:** $\rho = m/g$ is a misprint for $\rho = m/V$.
9. **Mechanical hp vs. Metric hp vs. Boiler hp:** $1\ \text{hp} = 0.7457\ \text{kW}$ ($746\ \text{W}$), $1\ \text{MHP} = 0.7355\ \text{kW}$ ($736\ \text{W}$), and $1\ \text{BHP} = 9.81\ \text{kW}$ ($35{,}322\ \text{kJ/h}$). Never swap these factors.
10. **US gallon vs. Imperial (British) gallon:** $1\ \text{US gal} = 231\ \text{in}^3 = 3.7854\ \text{L}$, whereas $1\ \text{UK gal} = 277.42\ \text{in}^3 = 4.546\ \text{L}$. Default to US gallons unless "British" or "Imperial" is stated.
11. **Spring scale vs. beam balance on another planet:** Spring scales measure weight ($W \propto g$); beam balances compare masses ($m$ invariant).
12. **Nautical mile variants:** $1\ \text{nmi} = 1{,}852\ \text{m} = 6{,}076.1\ \text{ft}$ internationally ($1.1508\ \text{statute mi}$), whereas older UK/board tables use $6{,}080\ \text{ft}$ ($1.1515\ \text{mi}$) or $1.152\ \text{mi}$.

---

## Appendix C. Source index

### Source 1: `Conversions.pdf` (pp. 1–3)

| Page | Topic | Where Used |
|---|---|---|
| p. 1 | Linear, surveying, maritime, area, angle, volume, Philippine (ganta, cavan), mass/weight, work/energy | Sections 1.2–1.4, 4.1, 5.3; Appendix B; footnotes |
| p. 2 | Power, temperature points/intervals, pressure, fluid viscosity/flow, air and water properties | Sections 5.2–5.4; Worked Examples 8–9; Appendix B; footnote |
| p. 3 | Blank trailing page | not used (blank) |

### Source 2: `ES CONSTANTS & CONVERSIONS.pdf` (pp. 1–35)

| Page(s) | Topic | Where Used |
|---|---|---|
| pp. 1–2, 4, 14–16, 34 | Title/divider/contact pages | not used (cover / blank) |
| p. 3 | Angle conversions (rev, deg, rad, grad/gon, mil) | Section 1.4 |
| pp. 5–6 | Linear, Angstrom, micron, area, volume, bbl, drum, ganta, cavan | Sections 1.2, 1.4 |
| pp. 7–8 | Mass & weight, lbm/lbf, poundal, slug, hyl, short/long/metric ton, dynes | Sections 1.3–1.4, 4.1; Appendix B; footnotes |
| p. 9 | Work, energy, Btu, J, erg, cal, kWh, eV, therm, chu | Section 5.3 |
| p. 10 | Surveying, maritime, miscellaneous units (hand, span, fathom, cable, furlong, knot, quintal, scruple, stere) | Section 1.4; Worked Example 1 |
| p. 11 | Time conversions | Reference context (basic time units) |
| p. 12 | Pressure units and standard atmosphere | Section 5.2 |
| p. 13 | English hp vs. Metric hp (MHP, PS, CV) | Section 5.3 |
| p. 17 | Density, specific weight, SG of water, seawater, oil, mercury, air | Section 5.1; Worked Example 8 |
| pp. 18–21, 24, 26–28, 30–31, 35 | Specific heats, gas constants, MW, latent heats, critical/triple point, $k$/$\sigma$, refrigeration product loads, refrigerant/pipe colors, steel $E$/$G$/$\gamma$/$\nu$, enthalpy approximations | Sections 1.1, 2.1, 5.4; Appendix B; footnote (color codes & thermo tables belong to Thermodynamics / Plant courses) |
| p. 22 | $g$, universal gravitational constant $G$, Earth mass and radius | Section 4.2; footnote |
| p. 23 | Dynamic and kinematic viscosity units (SI, CGS, English) | Section 2.1 |
| p. 25 | Ton of refrigeration (TR), EER = 3.412 COP, tonne | Section 5.3; Worked Example 9; footnote |
| p. 29 | SI and English stress/pressure units (Pa, MPa, psf, psi, ksi) | Section 5.2 |
| p. 32 | Thermal expansion $\alpha$ of steel (mislabelled thermal conductivity), aluminum $E$ | Section 2.1; Appendix B; footnote |
| p. 33 | Shaft power formula $P = TN / \text{Factor}$ | Section 5.3; Appendix A |

### Source 3: Capote & Mandawe, *Engineering Sciences Formulas* (Selected Pages)

| Page(s) | Topic | Where Used |
|---|---|---|
| pp. 337–338 | Ch. 13: Mechanics, scalar vs. vector quantities, vector operations | Section 1 (vector diagram skipped; belongs to [[M2B.2 Vectors and Kinematics]]) |
| pp. 403–404 | Ch. 15: Temperature definition, four scales, absolute zero, point and interval conversions | Section 5.4; Figure 5; Worked Example 9 |
| pp. 405–406 | Ch. 15: Absolute, gauge, atmospheric, and vacuum pressures | Section 5.2; Figure 5; Worked Example 8; footnote |
| pp. 455–456 | Ch. 16: Specific weight, mass, density, specific gravity, specific volume | Sections 4.1, 5.1; Appendix B; footnote |

### Source 4: Lesson 14 Physics Reviewer Deck (Selected Unit & Measurement Slides)

| Slide(s) | Topic | Where Used |
|---|---|---|
| slides 1–34, 58–59, 65–67, 81–163 | Mechanics, waves, thermo laws, fluid theorems, projectiles, collisions, simple machines | not used (covered in later Physics 1 packs) |
| slides 35–40 | Standard $g$, buoyancy/SG, melting point, Kr-86 meter, Cs-133 second | Sections 1.1, 4.1, 5.1 |
| slides 41–57 | Density, SG, water max density ($4{}^\circ\text{C}$), Hg SG, temperature scales ($-40{}^\circ$, $0\ \text{K}$), atmospheric/gauge/absolute pressure | Sections 5.1–5.2, 5.4 |
| slides 60–64 | Scalar vs. vector quantities | Section 1 |
| slides 68–80 | Mass vs. weight, inertia, Earth vs. location dependence, slug, force, dyne | Sections 1.3, 4.1 |

---

[^hyl]: `ES Constants` p. 8 prints `1 hyl = 1 metric slug = 1.055 slug(English)`. Because $1\ \text{hyl} = 1\ \text{kgf}\cdot\text{s}^2/\text{m} = 9.80665\ \text{kg}$ and $1\ \text{English slug} = 32.174\ \text{lbm} = 14.5939\ \text{kg}$, the true ratio is $1\ \text{hyl} = 9.80665 / 14.5939 = 0.67197\ \text{slug} \approx 0.672\ \text{slug}$. *(ES Constants, p. 8)*

[^poundal]: `Conversions.pdf` p. 1 prints `1 POUND (lb) = 0.453592 kg = 0.138255 N` and `1 NEWTON = 0.1019 kg = 0.0459`. The value $0.138255\ \text{N}$ is $1\ \text{poundal}$ ($1\ \text{lbm}\cdot\text{ft/s}^2$), not $1\ \text{lbf}$ ($4.44822\ \text{N}$). Similarly, $1\ \text{N} = 0.10197\ \text{kgf}$ (force, not mass $\text{kg}$) $= 0.22481\ \text{lbf}$; the printed `0.0459` has no physical correspondence. *(Conversions.pdf, p. 1)*

[^acre]: `Conversions.pdf` p. 1 prints `1 ACRE = 43,560 sq. yards`. The correct value is $43{,}560\ \text{sq. ft}$ ($= 4{,}840\ \text{sq. yd} = 4{,}046.86\ \text{m}^2$). *(Conversions.pdf, p. 1)*

[^alpha-label]: `ES Constants` p. 32 labels $\alpha = 6.5 \times 10^{-6}/{}^\circ\text{F} = 11.7 \times 10^{-6}/{}^\circ\text{C}$ as `THERMAL CONDUCTIVITY OF STEEL`. That value and unit ($1/\Theta$) belong to the **coefficient of linear thermal expansion** of steel, not thermal conductivity ($k_{\text{steel}} \approx 45\text{ to }54\ \text{W}/(\text{m}\cdot\text{K})$). *(ES Constants, p. 32)*

[^lbm-lbf]: `ES Constants` p. 7 prints `1 lbm = lbf`, which conflates mass and force. One pound-mass ($\text{lbm}$) has a weight of $1\ \text{lbf}$ only where $g = 32.174\ \text{ft/s}^2$. *(ES Constants, p. 7)*

[^grav-unit]: `ES Constants` p. 22 prints $G = 6.67 \times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}$ and omits the exponent $2$ on $\text{kg}$ in the denominator; the true SI unit is $\text{N}\cdot\text{m}^2/\text{kg}^2$. *(ES Constants, p. 22)*

[^capote-rho]: Capote & Mandawe p. 456 prints $\rho = m/g$ under "Density is the mass per unit volume of a substance." That is a typographical error for $\rho = m/V$ (compare $m = W/g$ on p. 455). *(Capote & Mandawe, p. 456)*

[^pa-typo]: `Conversions.pdf` p. 2 prints `1 Pa = 1 N/mm^2`. Actually $1\ \text{Pa} = 1\ \text{N/m}^2$, whereas $1\ \text{N/mm}^2 = 1\ \text{MPa} = 10^6\ \text{Pa}$. Also, Capote & Mandawe p. 406 notes "The pressure in perfect vacuum is $-101.325\ \text{kPa}$," which refers to **gauge** pressure ($-101.325\ \text{kPag}$); absolute pressure in a perfect vacuum is $0\ \text{kPa abs}$. *(Conversions.pdf, p. 2; Capote & Mandawe, p. 406)*

[^frigorie]: `ES Constants` p. 25 prints `1 TOR = 4 FRIGORIES` and `1 Tonne = 3.88 kW`. Historically $1\ \text{frigorie} = 1\ \text{kcal}$ of heat removed (or $1\ \text{frigorie/h} = 1\ \text{kcal/h}$), giving $1\ \text{TR} = 3{,}024\ \text{kcal/h} \approx 3{,}024\ \text{frigories/h}$ (not $4$); `1 Tonne = 3.88 kW` corresponds to melting $1{,}000\ \text{kg}$ of ice per $24\ \text{h}$ ($1{,}000 \times 335 / 86{,}400 = 3.877\ \text{kW}$). *(ES Constants, p. 25)*

[^enthalpy-unit]: `ES Constants` p. 35 prints `hf = (cp)(t - 32) ; BTU/ lbm-°R` and `hg = 1061 + (0.45)(t) ; BTU/ lbm-°R`. Specific enthalpy ($h_f, h_g$) has units of $\text{Btu/lbm}$, not $\text{Btu}/(\text{lbm}\cdot{}^\circ\text{R})$ (the unit of $c_p$). *(ES Constants, p. 35)*
