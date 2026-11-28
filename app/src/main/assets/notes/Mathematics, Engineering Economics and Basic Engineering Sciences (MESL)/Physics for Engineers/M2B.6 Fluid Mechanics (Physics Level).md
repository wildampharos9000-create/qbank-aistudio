---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic:
  - "SI & English units"
  - "Conversions"
concepts:
  - "Fluid statics"
  - "Buoyancy"
  - "Bernoulli's equation"
  - "Viscosity"
  - "Poiseuille's law"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Sciences Formulas, Chapter 16 Fluid Mechanics, pp. 454-474"
  - "Lesson 14 Physics Reviewer Deck (slides 11-12, 17-19, 30, 36, 41-47, 52-57, 132, 134, 157-161)"
  - "ES Mechanical Engineering Review Conversion & Constants Tables (pp. 12, 17, 22-23)"
  - "Engineering Conversion Tables (pp. 1-2)"
tags:
  - fluid-mechanics
  - fluid-statics
  - buoyancy
  - bernoulli
  - viscosity
  - poiseuille
  - physics-1
---

# Fluid Mechanics (Physics Level)

> [!abstract] Overview
> - **Section 1** covers fluid properties: density, specific weight across SI and English ($\text{lb}_m$, slug) systems, specific gravity, bulk modulus and compressibility, surface tension in drops, bubbles, and capillary tubes, and dynamic vs. kinematic viscosity.
> - **Section 2** develops fluid statics: hydrostatic pressure variation with depth, gauge vs. absolute pressure and barometers, Pascal's principle in hydraulic presses, open and differential U-tube manometers, and hydrostatic forces on submerged vertical and inclined plane surfaces.
> - **Section 3** derives buoyancy and Archimedes' principle: floating submersion fraction, neutral and sinking regimes, and apparent-weight determination of specific gravity.
> - **Section 4** develops ideal fluid dynamics from conservation laws: steady continuity, Bernoulli's equation from the Work-Energy Theorem, Torricelli's efflux theorem, Venturi meters, and Pitot tubes.
> - **Section 5** introduces viscous pipe flow: laminar vs. turbulent regimes via the Reynolds number, the parabolic laminar velocity profile, and Poiseuille's Law ($r^4$ pressure-drop scaling). These sections bridge directly to [[P2B.0 Course Overview|Fluid Mechanics]] and [[P2B.1 Fluid Statics, Flow and Pipe Losses]].

**Sources.** Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 16 *Fluid Mechanics*, pp. 454–474 (cited as Capote & Mandawe); *Lesson 14 Physics Reviewer Deck*, slides 11–12, 17–19, 30, 36, 41–47, 52–57, 132, 134, and 157–161 (cited as Lesson 14); *ES Mechanical Engineering Review Conversion & Constants Tables*, pp. 12, 17, and 22–23 (cited as ES Tables); and *Engineering Conversion Tables*, pp. 1–2 (cited as Conversions). Standard calculus-based physics derivations connect the formula summaries to worked board-style problems.

**How to read this pack.** Sections 1 through 3 govern fluids at rest (properties, pressure, manometry, and buoyancy). Sections 4 and 5 govern fluids in motion, separating inviscid energy conservation (Bernoulli) from viscous pipe friction (Poiseuille). Use the full engineering hydraulics pack [[P2B.1 Fluid Statics, Flow and Pipe Losses]] (under [[P2B.0 Course Overview|Fluid Mechanics]]) for curved submerged surfaces, Darcy-Weisbach pipe networks, minor losses, jets, and compressible flow.

**Assumed background.** Unit conversions and $g_c$ from [[M2B.1 Units, Dimensions, Conversions, and Measurement]]; force equilibrium and Newton's Laws from [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]; and the Work-Energy Theorem from [[M2B.4 Work, Energy, Power, and Linear Momentum]]. See [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]] for course placement.

---

## 1. Fluid properties

### 1.1 Fluids vs. solids and liquids vs. gases

> [!info] Fluid
> A **fluid** is a substance that deforms continuously under an applied shear stress, however small that stress may be *(Capote & Mandawe p. 454)*.
>
> Idealization: an **ideal (perfect) fluid** is assumed incompressible and inviscid ($\mu = 0$) and offers zero resistance to shear deformation *(Capote & Mandawe p. 455)*.

Unlike a rigid solid, which resists shear with a static elastic deflection, a fluid at rest cannot sustain any tangential force. Every stress inside a stationary fluid acts strictly normal to any surface. Fluids divide into two physical phases *(Capote & Mandawe p. 455)*:

- **Liquids** possess strong intermolecular cohesion, resist volume compression strongly, occupy a definite volume, and form a free surface when placed in an open vessel.
- **Gases** have weak intermolecular forces, offer little resistance to volume or shape change, and expand to fill the entire container.

### 1.2 Density, specific weight, and specific gravity

> [!info] Density ($\rho$) and specific weight ($\gamma$)
> **Mass density** $\rho$ is mass per unit volume *(Capote & Mandawe p. 456)*:
>
> Formula: $\rho = \dfrac{m}{V}$ (and specific volume $v = \dfrac{V}{m} = \dfrac{1}{\rho}$)[^capote-density-typo]
>
> **Specific weight** $\gamma$ (also written $w$) is weight per unit volume *(Capote & Mandawe p. 455)*:
>
> Formula: $\gamma = \dfrac{W}{V} = \rho g$ (SI and English slugs), $\quad \gamma = \dfrac{\rho g}{g_c}$ (English $\text{lb}_m$)[^english-specific-weight]
>
> Units: $\rho$ in $\text{kg/m}^3$, $\text{g/cm}^3$, or $\text{slug/ft}^3$ ($\text{lb}_m/\text{ft}^3$); $\gamma$ in $\text{N/m}^3$ ($\text{kN/m}^3$) or $\text{lb}_f/\text{ft}^3$.
>
> Example: pure water at $4^\circ\text{C}$ has $\rho_w = 1000\ \text{kg/m}^3 = 1\ \text{g/cm}^3 = 1.94\ \text{slug/ft}^3$ and $\gamma_w = 9.81\ \text{kN/m}^3 = 62.4\ \text{lb}_f/\text{ft}^3$ *(ES Tables p. 17)*.

> [!info] Specific gravity ($SG$)
> **Specific gravity** (or **relative density**) is the dimensionless ratio of a substance's density or specific weight to that of a standard reference substance *(Capote & Mandawe p. 456; Lesson 14, slides 41–43)*.
>
> Formula: $SG = \dfrac{\rho}{\rho_{\text{water}}} = \dfrac{\gamma}{\gamma_{\text{water}}}$ (for liquids and solids, using water at $4^\circ\text{C}$ for physics and $15.6^\circ\text{C}$ [$60^\circ\text{F}$] in engineering)
>
> Units: dimensionless.
>
> Example: mercury has $SG = 13.6$, so $\rho_{\text{Hg}} = 13{,}600\ \text{kg/m}^3$ and $\gamma_{\text{Hg}} = 13.6(9.81) = 133.4\ \text{kN/m}^3$ *(Lesson 14, slide 47; ES Tables p. 17)*.

| Substance | $\rho$ ($\text{kg/m}^3$) | $\gamma$ ($\text{kN/m}^3$) | $\gamma$ ($\text{lb}_f/\text{ft}^3$) | $SG$ | Source |
|---|---|---|---|---|---|
| Pure water ($4^\circ\text{C}$) | $1000$ | $9.81$ | $62.4$ | $1.00$ | ES Tables p. 17; Lesson 14, sl. 44, 50 |
| Seawater | $1030$ | $10.10$ | $64.27$ | $1.03$ | ES Tables p. 17 |
| Light oil (typical board) | $800$ | $7.85$ | $49.92$ | $0.80$ | ES Tables p. 17 |
| Mercury | $13{,}600$ | $133.4$ | $848.6$ | $13.6$ | ES Tables p. 17; Lesson 14, sl. 47 |
| Air (std. sea level) | $1.20$ | $0.01177$ | $0.075$ | $0.0012$ | ES Tables p. 17 |

> [!tip] Quick fact
> - Pure water reaches its **maximum density** ($1000\ \text{kg/m}^3$) at **$4^\circ\text{C}$** ($39.2^\circ\text{F}$) *(Lesson 14, slide 50; Capote & Mandawe p. 456)*.
> - Do not confuse $64.2\ \text{lb/ft}^3$ with water's $62.4\ \text{lb}_f/\text{ft}^3$; $64.2$ is a transposed-digit distractor, and $9.81\ \text{kN/m}^3$ is water's **specific weight**, not its mass density *(Lesson 14, slide 46)*.[^lesson14-water-density]
> - When two immiscible or ideal-mixing liquids are combined, **masses and volumes add** ($m_{\text{mix}} = m_1 + m_2$, $V_{\text{mix}} = V_1 + V_2$), so $v_{\text{mix}} = (V_1 + V_2)/(m_1 + m_2)$ rather than a direct average of densities.

### 1.3 Compressibility and bulk modulus

> [!info] Bulk modulus ($B$) and compressibility ($\beta$)
> **Bulk modulus of elasticity** $B$ measures a fluid's resistance to uniform volumetric compression *(Lesson 14, slide 12)*.
>
> Formula: $B = -\dfrac{\Delta P}{\Delta V / V_0} = \dfrac{\Delta P}{\Delta \rho / \rho_0}$, $\quad \beta = \dfrac{1}{B}$
>
> Units: $B$ in $\text{Pa}$ ($\text{GPa}$) or $\text{psi}$; compressibility $\beta$ in $\text{Pa}^{-1}$ or $\text{psi}^{-1}$.
>
> Example: water has $B \approx 2.2\ \text{GPa}$, so a $15\ \text{MPa}$ pressure rise compresses its volume by only $0.68\%$.

The negative sign keeps $B$ positive because a pressure increase ($\Delta P > 0$) causes a volume decrease ($\Delta V < 0$). Because $m = \rho V$ is fixed for a closed sample, $\Delta V / V_0 = -\Delta \rho / \rho_0$ for small fractional changes. **Compressibility** $\beta$ is the reciprocal of bulk modulus *(Lesson 14, slide 12)*. For liquids under ordinary physics-level pressures, $\Delta V / V_0 \ll 1\%$, which justifies treating liquids as incompressible in statics and Bernoulli problems.

> [!example] Worked Example 1. Specific weight, liquid mixture, and bulk modulus compression
> **(a)** An oil with $SG = 0.85$ occupies $12.0\ \text{ft}^3$. Find its specific weight in $\text{lb}_f/\text{ft}^3$ and $\text{kN/m}^3$, its total weight in $\text{lb}_f$, and its mass in both $\text{lb}_m$ and slugs. *(Board pattern; ES Tables p. 17)*
> **(b)** If $200\ \text{g}$ of water ($\rho_1 = 1000\ \text{kg/m}^3$) are mixed with $150\ \text{g}$ of alcohol ($\rho_2 = 790\ \text{kg/m}^3$) with zero volume change on mixing, find the mixture specific volume and density. *(Board pattern)*
> **(c)** Water ($B = 2.2\ \text{GPa}$, $\rho_0 = 1000\ \text{kg/m}^3$) initially at $0.1\ \text{MPa}$ occupying $0.50\ \text{m}^3$ is pressurized to $15.1\ \text{MPa}$. Find the volume decrease $\Delta V$ and the final density.
>
> **Basis.** $\gamma_w = 62.4\ \text{lb}_f/\text{ft}^3 = 9.81\ \text{kN/m}^3$, $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$, additive volumes in (b), constant $B$ in (c).
>
> **Part (a): English and SI properties**
> $$\gamma_{\text{oil}} = SG \cdot \gamma_w = (0.85)(62.4\ \text{lb}_f/\text{ft}^3) = 53.04\ \text{lb}_f/\text{ft}^3$$
> $$\gamma_{\text{oil, SI}} = SG \cdot \gamma_{w,\text{SI}} = (0.85)(9.81\ \text{kN/m}^3) = 8.339\ \text{kN/m}^3$$
> $$W = \gamma_{\text{oil}} V = (53.04\ \text{lb}_f/\text{ft}^3)(12.0\ \text{ft}^3) = 636.48\ \text{lb}_f$$
> $$m_{\text{lbm}} = (0.85)(62.4\ \text{lb}_m/\text{ft}^3)(12.0\ \text{ft}^3) = 636.48\ \text{lb}_m$$
> $$m_{\text{slug}} = \frac{m_{\text{lbm}}}{g_c} = \frac{636.48\ \text{lb}_m}{32.174\ \text{lb}_m/\text{slug}} = 19.78\ \text{slugs}$$
>
> **Part (b): Liquid mixture**
> $$V_1 = \frac{m_1}{\rho_1} = \frac{0.200\ \text{kg}}{1000\ \text{kg/m}^3} = 2.000 \times 10^{-4}\ \text{m}^3, \qquad V_2 = \frac{0.150\ \text{kg}}{790\ \text{kg/m}^3} = 1.899 \times 10^{-4}\ \text{m}^3$$
> $$V_{\text{mix}} = V_1 + V_2 = (2.000 + 1.899) \times 10^{-4}\ \text{m}^3 = 3.899 \times 10^{-4}\ \text{m}^3$$
> $$v_{\text{mix}} = \frac{V_{\text{mix}}}{m_1 + m_2} = \frac{3.899 \times 10^{-4}\ \text{m}^3}{0.350\ \text{kg}} = 1.114 \times 10^{-3}\ \text{m}^3/\text{kg}$$
> $$\rho_{\text{mix}} = \frac{1}{v_{\text{mix}}} = \frac{0.350\ \text{kg}}{3.899 \times 10^{-4}\ \text{m}^3} = 897.7\ \text{kg/m}^3$$
>
> **Part (c): Bulk modulus compression**
> $$\Delta P = 15.1\ \text{MPa} - 0.1\ \text{MPa} = 15.0 \times 10^6\ \text{Pa}$$
> $$\Delta V = -V_0\frac{\Delta P}{B} = -(0.50\ \text{m}^3)\frac{15.0 \times 10^6\ \text{Pa}}{2.2 \times 10^9\ \text{Pa}} = -0.003409\ \text{m}^3 = -3.409\ \text{L}\ (-0.682\%)$$
> $$\rho = \frac{\rho_0}{1 + \Delta V / V_0} = \frac{1000\ \text{kg/m}^3}{1 - 0.006818} = 1006.9\ \text{kg/m}^3$$
>
> > [!success] Answer
> > (a) $\gamma = 53.04\ \text{lb}_f/\text{ft}^3 = 8.339\ \text{kN/m}^3$, $W = 636.5\ \text{lb}_f$, $m = 636.5\ \text{lb}_m = 19.78\ \text{slugs}$. (b) $v_{\text{mix}} = 1.114 \times 10^{-3}\ \text{m}^3/\text{kg}$, $\rho_{\text{mix}} = 897.7\ \text{kg/m}^3$. (c) Volume decreases by $3.41\ \text{L}$ ($0.682\%$); $\rho = 1006.9\ \text{kg/m}^3$.

### 1.4 Surface tension and capillarity

> [!info] Surface tension ($\sigma$) and vapor pressure ($P_v$)
> **Surface tension** $\sigma$ is the intermolecular cohesive force per unit length acting along a liquid free surface that pulls the surface toward minimum area *(Capote & Mandawe p. 458; Lesson 14, slide 160)*.
>
> Formula: $\sigma = \dfrac{F}{L}$ (general contact line); $\quad F = 2\sigma L$ (two-sided thin film on a wire frame of width $L$)
>
> **Vapor pressure** $P_v$ is the partial pressure exerted by vapor molecules in phase equilibrium above a liquid surface inside a closed space *(Capote & Mandawe p. 459)*.
>
> Units: $\sigma$ in $\text{N/m}$ ($\text{dyne/cm} = 10^{-3}\ \text{N/m}$); $P_v$ in $\text{Pa}$ ($\text{kPa}$) or $\text{psi}$.
>
> Example: clean water has $\sigma \approx 0.076\ \text{N/m}$ at $0^\circ\text{C}$, $0.073\ \text{N/m}$ at $20^\circ\text{C}$, and $0.059\ \text{N/m}$ at $100^\circ\text{C}$ *(Capote & Mandawe p. 458)*.

Surface tension explains why a dripping faucet breaks into discrete drops rather than an unbroken filament *(Lesson 14, slide 18)*. Cutting a spherical drop or soap bubble across its equator balances the internal gauge pressure force ($\Delta P \cdot \pi R^2$) against the surface-tension perimeter pull:

- **Liquid droplet (one air-liquid interface):** circumference $2\pi R$, so $\Delta P(\pi R^2) = \sigma(2\pi R)$ *(Capote & Mandawe p. 458)*:

$$\Delta P_{\text{droplet}} = P_{\text{in}} - P_{\text{out}} = \frac{2\sigma}{R} = \frac{4\sigma}{D}$$

- **Soap bubble (two interfaces: inner and outer air-liquid walls):** total contact perimeter $2(2\pi R) = 4\pi R$, so $\Delta P(\pi R^2) = \sigma(4\pi R)$ *(Capote & Mandawe p. 458)*:

$$\Delta P_{\text{bubble}} = P_{\text{in}} - P_{\text{out}} = \frac{4\sigma}{R} = \frac{8\sigma}{D}$$

When a narrow cylindrical tube of inner diameter $d = 2r$ is dipped into a liquid bath, **capillarity** arises from the competition between **adhesion** (liquid-to-wall attraction) and **cohesion** (liquid-to-liquid attraction) *(Capote & Mandawe p. 458)*:[^capote-capillarity-typo]

$$h = \frac{4\sigma\cos\theta}{\gamma d} = \frac{2\sigma\cos\theta}{\rho g r}$$

- **Wetting liquid ($\theta < 90^\circ$, e.g., water in clean glass where $\theta \approx 0^\circ$):** adhesion exceeds cohesion, $\cos\theta > 0$, the meniscus is concave, and the column **rises** ($h > 0$).
- **Non-wetting liquid ($\theta > 90^\circ$, e.g., mercury in glass where $\theta \approx 130^\circ\text{–}140^\circ$):** cohesion exceeds adhesion, $\cos\theta < 0$, the meniscus is convex, and the column is **depressed** ($h < 0$).

![[phys1-6-01-viscosity-capillarity.png|560]]
*Left: linear Couette velocity profile $u(y)$ between stationary and moving plates under shear stress $\tau = \mu\,du/dy$. Right: wetting capillary rise ($h > 0$) vs. non-wetting depression ($h < 0$).*

### 1.5 Dynamic and kinematic viscosity

> [!info] Viscosity ($\mu$ and $\nu$)
> **Dynamic (absolute) viscosity** $\mu$ measures a fluid's internal resistance to shear deformation rate; for a **Newtonian fluid**, shear stress is directly proportional to the spatial velocity gradient *(Capote & Mandawe p. 457; Lesson 14, slide 161)*.[^capote-viscosity-typo]
>
> Formula: $\tau = \mu \dfrac{du}{dy}$ (for thin uniform gap $\Delta y$ at plate speed $U$: $\tau = \mu \dfrac{U}{\Delta y}$); $\quad \nu = \dfrac{\mu}{\rho}$ (kinematic viscosity)
>
> Units: $\mu$ in $\text{Pa}\cdot\text{s} = \text{N}\cdot\text{s/m}^2$ (SI), $\text{poise} = \text{dyne}\cdot\text{s/cm}^2 = 0.1\ \text{Pa}\cdot\text{s}$ (CGS), $\text{reyn} = \text{lb}_f\cdot\text{s/in}^2$ or $\text{lb}_f\cdot\text{s/ft}^2$ (English); $\nu$ in $\text{m}^2/\text{s}$ (SI), $\text{stoke} = \text{cm}^2/\text{s} = 10^{-4}\ \text{m}^2/\text{s}$ (CGS), $\text{ft}^2/\text{s}$ or $\text{in}^2/\text{s}$ (English) *(ES Tables p. 23; Conversions p. 2)*.[^es-poise-typo][^conversions-typos]

| Property | SI Unit | CGS Unit | English Unit | Conversion |
|---|---|---|---|---|
| Dynamic viscosity $\mu$ | $\text{Pa}\cdot\text{s}\ (\text{kg/m}\cdot\text{s})$ | $1\ \text{poise} = 1\ \text{dyne}\cdot\text{s/cm}^2$ | $\text{lb}_f\cdot\text{s/ft}^2$, $\text{reyn}\ (\text{psi}\cdot\text{s})$ | $1\ \text{Pa}\cdot\text{s} = 10\ \text{poise}$; $1\ \text{lb}_f\cdot\text{s/ft}^2 = 47.88\ \text{Pa}\cdot\text{s} = 478.8\ \text{poise}$ |
| Kinematic viscosity $\nu$ | $\text{m}^2/\text{s}$ | $1\ \text{stoke} = 1\ \text{cm}^2/\text{s}$ | $\text{ft}^2/\text{s}$, $\text{in}^2/\text{s}$ | $1\ \text{stoke} = 10^{-4}\ \text{m}^2/\text{s}$; $1\ \text{ft}^2/\text{s} = 929.0\ \text{stokes}$ |

Absolute viscosity $\mu$ is essentially independent of pressure (at ordinary pressures) and depends primarily on **temperature**, but liquids and gases respond in opposite directions *(Lesson 14, slide 19)*:

- **In liquids:** viscosity **decreases** strongly as temperature rises, because higher thermal energy weakens intermolecular cohesive bonds (the main source of liquid shear resistance).
- **In gases:** viscosity **increases** as temperature rises, because faster molecular thermal speeds increase cross-stream momentum exchange between adjacent layers.

> [!tip] Quick fact
> - $1\ \text{centipoise (cP)} = 10^{-3}\ \text{Pa}\cdot\text{s} = 1\ \text{mPa}\cdot\text{s}$ (water at $20^\circ\text{C}$ has $\mu \approx 1.0\ \text{cP}$ and $\nu \approx 1.0\ \text{cSt} = 10^{-6}\ \text{m}^2/\text{s}$).
> - In a thin concentric annular gap (piston of diameter $D_p$ inside bore $D_c$), the shear film thickness is the **radial clearance** $\Delta y = (D_c - D_p)/2$ (half the diametral clearance $D_c - D_p$).

> [!example] Worked Example 2. Couette oil shear, soap bubble pressure, and capillary depression
> **(a)** A piston of diameter $D_p = 160\ \text{mm}$ and length $L = 120\ \text{mm}$ slides at $U = 4.5\ \text{m/s}$ concentrically inside a $160.3\ \text{mm}$ bore filled with oil ($SG = 0.88$, $\mu = 0.80\ \text{poise}$). Find $\mu$ in $\text{Pa}\cdot\text{s}$, $\nu$ in $\text{m}^2/\text{s}$ and stokes, the oil shear stress, and the viscous drag force on the piston. *(Board pattern; ES Tables p. 23; Conversions p. 2)*
> **(b)** Compute the gauge pressure inside a $2.0\ \text{mm}$-radius water droplet and a $2.0\ \text{mm}$-radius soap bubble (both $\sigma = 0.073\ \text{N/m}$), and find the capillary depression of mercury ($SG = 13.6$, $\sigma = 0.48\ \text{N/m}$, contact angle $\theta = 140^\circ$) in a $2.0\ \text{mm}$-ID glass tube.
>
> **Basis.** Linear velocity profile across radial gap $\Delta y = (D_c - D_p)/2$; Newtonian oil; static meniscus balance.
>
> **Part (a): Couette film and viscosity conversions**
> $$\mu = (0.80\ \text{poise})\left(0.1\ \frac{\text{Pa}\cdot\text{s}}{\text{poise}}\right) = 0.080\ \text{Pa}\cdot\text{s}$$
> $$\nu = \frac{\mu}{\rho} = \frac{0.080\ \text{Pa}\cdot\text{s}}{(0.88)(1000\ \text{kg/m}^3)} = 9.091 \times 10^{-5}\ \text{m}^2/\text{s} = 0.9091\ \text{stokes}$$
> $$\Delta y = \frac{D_c - D_p}{2} = \frac{0.1603\ \text{m} - 0.1600\ \text{m}}{2} = 1.500 \times 10^{-4}\ \text{m}$$
> $$\tau = \mu\frac{U}{\Delta y} = (0.080\ \text{Pa}\cdot\text{s})\frac{4.5\ \text{m/s}}{1.500 \times 10^{-4}\ \text{m}} = 2400\ \text{Pa}$$
> $$F = \tau A = \tau(\pi D_p L) = (2400\ \text{N/m}^2)\left[\pi(0.160\ \text{m})(0.120\ \text{m})\right] = (2400)(0.06032) = 144.8\ \text{N}$$
>
> **Part (b): Droplet, soap bubble, and mercury capillarity**
> $$\Delta P_{\text{droplet}} = \frac{2\sigma}{R} = \frac{2(0.073\ \text{N/m})}{0.0020\ \text{m}} = 73.0\ \text{Pa}$$
> $$\Delta P_{\text{bubble}} = \frac{4\sigma}{R} = \frac{4(0.073\ \text{N/m})}{0.0020\ \text{m}} = 146.0\ \text{Pa}$$
> $$h = \frac{4\sigma\cos\theta}{\gamma d} = \frac{4(0.48\ \text{N/m})\cos 140^\circ}{(13.6 \times 9810\ \text{N/m}^3)(0.0020\ \text{m})} = \frac{1.92(-0.76604)}{266{,}832} = -5.51 \times 10^{-3}\ \text{m} = -5.51\ \text{mm}$$
>
> > [!success] Answer
> > (a) $\mu = 0.080\ \text{Pa}\cdot\text{s}$, $\nu = 9.09 \times 10^{-5}\ \text{m}^2/\text{s}$ ($0.909\ \text{stokes}$), $\tau = 2400\ \text{Pa}$, $F = 144.8\ \text{N}$. (b) $\Delta P_{\text{droplet}} = 73.0\ \text{Pa}$, $\Delta P_{\text{bubble}} = 146.0\ \text{Pa}$; mercury depresses by $5.51\ \text{mm}$.

---

## 2. Fluid statics and submerged plane gates

### 2.1 Hydrostatic pressure variation with depth

> [!info] Hydrostatic pressure ($P$)
> **Pressure** is the normal compressive force exerted by a fluid per unit surface area *(Capote & Mandawe p. 459)*.
>
> Formula: $P = \dfrac{F}{A}$, $\quad dP = \gamma\,dh$ (measuring depth $h$ downward from a reference surface)
>
> Units: $\text{Pa}\ (\text{N/m}^2)$, $\text{kPa}\ (\text{kN/m}^2)$, $\text{bar}\ (100\ \text{kPa})$, $\text{psi}\ (\text{lb}_f/\text{in}^2)$, $\text{psf}\ (\text{lb}_f/\text{ft}^2)$.

Consider a thin horizontal fluid slab of thickness $dh$ and cross-sectional area $A$ in static equilibrium. Balancing vertical forces gives $(P + dP)A - PA = \gamma A\,dh$, so $dP/dh = \gamma$. For an **incompressible liquid** ($\gamma = \text{const}$), integrating from depth $h_1$ to $h_2$ with vertical separation $h = h_2 - h_1$ yields the fundamental hydrostatic equation *(Capote & Mandawe p. 460)*:

$$P_2 = P_1 + \gamma h = P_1 + \rho g h$$

Pressure in a static connected liquid depends **only on vertical depth $h$ and fluid specific weight $\gamma$**, never on container shape or total liquid volume. Along any horizontal line in a continuous single static fluid, pressure is uniform.

For a **compressible gas** moving upward by height $h$ (measured positive upward), specific weight subtracts for small elevation steps ($P_2 = P_1 - \gamma h$); for a tall **isothermal ideal-gas column** ($P = \rho R T$), integrating $dP/dz = -\rho g = -Pg/(RT)$ gives the exponential barometric decay law *(Capote & Mandawe p. 460)*:[^capote-isothermal-g]

$$P_2 = P_1 \exp\!\left(-\frac{gh}{RT}\right)$$

### 2.2 Absolute, gauge, and barometric pressure

> [!info] Pressure reference scales
> - **Atmospheric (barometric) pressure** $P_{\text{atm}}$ is the pressure exerted by the surrounding atmosphere, measured by a mercury barometer *(Capote & Mandawe p. 461; Lesson 14, slide 56)*.
> - **Absolute pressure** $P_{\text{abs}}$ is measured relative to a perfect vacuum ($P_{\text{abs}} \ge 0$ always) *(Capote & Mandawe p. 461; Lesson 14, slide 53)*.
> - **Gauge pressure** $P_{\text{gage}}$ is measured relative to local atmospheric pressure *(Capote & Mandawe p. 461; Lesson 14, slide 54)*.
>
> Formula: $P_{\text{abs}} = P_{\text{atm}} + P_{\text{gage}}$; $\quad P_{\text{vac}} = P_{\text{atm}} - P_{\text{abs}} = -P_{\text{gage}}$ (when $P_{\text{abs}} < P_{\text{atm}}$)

Standard sea-level atmospheric pressure equals *(Capote & Mandawe p. 461; ES Tables p. 12; Conversions p. 2; Lesson 14, slides 52, 57)*:[^capote-atm-kgcm2]

$$1\ \text{atm} = 101.325\ \text{kPa} = 1.01325\ \text{bar} = 14.696\ \text{psi}\ (\approx 14.7\ \text{psi}) = 760\ \text{mmHg} = 29.921\ \text{in Hg} = 10.33\ \text{m H}_2\text{O} = 1.0332\ \text{kg}_f/\text{cm}^2$$

In an inverted barometer tube closed at the top, the trapped space contains only the liquid's vapor at $P_v$ (negligible for mercury at room temperature, $P_v \approx 0.16\ \text{Pa}$, but essential for volatile liquids such as alcohol or warm water). Static balance at the bath surface gives:

$$P_{\text{atm}} = P_v + \gamma h_{\text{bar}}$$

**Pressure head** expresses a pressure as the equivalent vertical column height of a specified fluid *(Capote & Mandawe p. 461)*:

$$H = \frac{P}{\gamma} = \frac{P}{\rho g}$$

> [!tip] Quick fact
> - Under normal open conditions at a free water surface, **$P_{\text{gage}} = 0$** and **$P_{\text{abs}} = P_{\text{atm}}$** *(Lesson 14, slide 55; Capote & Mandawe p. 461)*.
> - Standard atmosphere supports a column of **$760\ \text{mmHg}$** ($29.92\ \text{in Hg}$) or **$10.33\ \text{m}$** ($33.9\ \text{ft}$) of water *(ES Tables p. 12)*.
> - Quick English check: $1\ \text{psi} = 144\ \text{lb}_f/\text{ft}^2$, and $1\ \text{ft of water}$ exerts $62.4 / 144 = 0.433\ \text{psi}$.

### 2.3 Pascal's principle and the hydraulic press

> [!info] Pascal's Law
> At any point in a fluid at rest, the hydrostatic pressure has the **same magnitude in all directions** ($P_x = P_y = P_z$). Equivalently, any external pressure applied to an enclosed incompressible fluid is transmitted undiminished to every point in the fluid and the container walls *(Capote & Mandawe p. 459; Lesson 14, slides 11, 132)*.
>
> Formula: $\Delta P = \dfrac{F_1}{A_1} = \dfrac{F_2}{A_2} \implies F_2 = F_1\left(\dfrac{A_2}{A_1}\right) = F_1\left(\dfrac{d_2}{d_1}\right)^2$

In a hydraulic press with pistons at the same elevation, applying force $F_1$ to small piston area $A_1$ raises the working fluid pressure by $\Delta P = F_1/A_1$ and generates an amplified output force $F_2 = (A_2/A_1)F_1$ on large piston $A_2$. By volume conservation (incompressible fluid), displaced fluid volume matches ($A_1 s_1 = A_2 s_2$), so ideal work is conserved ($F_1 s_1 = F_2 s_2$): force multiplication trades directly against stroke reduction.

### 2.4 Open and differential U-tube manometers

A **manometer** measures pressure or pressure difference using balanced liquid columns *(Capote & Mandawe p. 462)*. Because gas specific weight is roughly $10^{-3}$ times liquid specific weight, gas columns in short manometer legs are neglected unless specified. Start at one end $A$ and march continuously through every fluid interface to the other end $B$:

1. Moving **downward** by vertical height $h$ through fluid of specific weight $\gamma$: **add** $+\gamma h$.
2. Moving **upward** by vertical height $h$ through fluid of specific weight $\gamma$: **subtract** $-\gamma h$.
3. Jumping horizontally across a continuous static fluid at the same elevation leaves pressure unchanged.

The algebraic sum equals $P_B$ *(Capote & Mandawe p. 462)*:

$$P_A + \sum \gamma_i h_i\ (\text{down}) - \sum \gamma_j h_j\ (\text{up}) = P_B$$

![[phys1-6-02-statics-manometer-press.png|620]]
*Left: absolute, gauge, and vacuum pressure datum. Center: differential U-tube manometer marching rule. Right: Pascal's hydraulic press and hydrostatic force on a submerged vertical plate.*

> [!example] Worked Example 3. Multi-layer tank pressure and differential U-tube manometer
> **(a)** A closed cylindrical tank holds $3.5\ \text{m}$ of water beneath a $2.0\ \text{m}$ layer of oil ($SG = 0.82$). The trapped air space above the oil reads $25.0\ \text{kPag}$ when local barometer pressure is $101.325\ \text{kPa}$. Find the gauge and absolute pressures at the tank bottom (and the gauge pressure in $\text{psig}$). *(Board pattern)*
> **(b)** A differential U-tube mercury manometer ($SG_{\text{Hg}} = 13.6$) connects pipe $A$ (carrying water) and pipe $B$ (carrying oil, $SG = 0.85$) as shown in Figure 2(b). The water-mercury interface in the left leg lies $h_1 = 0.60\ \text{m}$ below pipe $A$; the mercury rises $h_{\text{Hg}} = 0.25\ \text{m}$ in the right leg to the mercury-oil interface, which lies $h_2 = 0.40\ \text{m}$ below pipe $B$. Find $P_A - P_B$ in $\text{kPa}$.
>
> **Basis.** Incompressible static liquids; $\gamma_w = 9.81\ \text{kN/m}^3$; $1\ \text{psi} = 6.89476\ \text{kPa}$.
>
> **Part (a): Layered tank bottom pressure**
> $$P_{\text{bot, gage}} = P_{\text{air, gage}} + \gamma_{\text{oil}} h_{\text{oil}} + \gamma_w h_w$$
> $$P_{\text{bot, gage}} = 25.0\ \text{kPa} + (0.82 \times 9.81\ \text{kN/m}^3)(2.0\ \text{m}) + (9.81\ \text{kN/m}^3)(3.5\ \text{m})$$
> $$P_{\text{bot, gage}} = 25.0 + 16.088 + 34.335 = 75.423\ \text{kPag}$$
> $$P_{\text{bot, abs}} = P_{\text{bot, gage}} + P_{\text{atm}} = 75.423 + 101.325 = 176.75\ \text{kPaa}$$
> $$P_{\text{bot, psig}} = \frac{75.423\ \text{kPa}}{6.89476\ \text{kPa/psi}} = 10.94\ \text{psig}$$
>
> **Part (b): Differential manometer pressure march**
> $$P_A + \gamma_w h_1 - \gamma_{\text{Hg}} h_{\text{Hg}} - \gamma_{\text{oil}} h_2 = P_B$$
> $$P_A - P_B = \gamma_{\text{Hg}} h_{\text{Hg}} + \gamma_{\text{oil}} h_2 - \gamma_w h_1$$
> $$P_A - P_B = (13.6 \times 9.81)(0.25) + (0.85 \times 9.81)(0.40) - (9.81)(0.60)$$
> $$P_A - P_B = 33.354\ \text{kPa} + 3.335\ \text{kPa} - 5.886\ \text{kPa} = 30.80\ \text{kPa}$$
>
> > [!success] Answer
> > (a) $P_{\text{bot}} = 75.42\ \text{kPag}$ ($10.94\ \text{psig}$) and $176.75\ \text{kPaa}$. (b) $P_A - P_B = 30.80\ \text{kPa}$ (pipe $A$ is at higher pressure).

### 2.5 Hydrostatic force on submerged plane surfaces (physics-level bridge)

Because hydrostatic pressure increases linearly with depth ($P = \gamma h$ gauge), the total resultant force on a submerged flat plate of area $A$ inclined at angle $\theta$ from the free surface equals the product of the **centroid pressure** ($\gamma h_c$) and the plate area *(Capote & Mandawe pp. 463–464)*:[^lesson14-hydrostatic-area]

$$F = \gamma h_c A$$

where $h_c$ is the vertical depth from the free liquid surface to the geometric **centroid** ($CG$) of the area, and $y_c = h_c / \sin\theta$ is the slant distance along the plane from the free-surface intersection line $O$. Because pressure is higher near the bottom of the plate than near the top, the resultant force acts through the **center of pressure** ($CP$), which always lies deeper than the centroid by an eccentricity $e$ *(Capote & Mandawe pp. 463–464)*:

$$y_p = \frac{I_o}{A y_c} = y_c + \frac{I_g}{A y_c}, \qquad e = y_p - y_c = \frac{I_g}{A y_c}, \qquad h_p = h_c + \frac{I_g \sin^2\theta}{A h_c}$$

Here $I_g$ is the second moment of area about the horizontal centroidal axis of the plate (for a rectangle of width $b$ and slant height $H$, $I_g = bH^3/12$). For a vertical wall ($\theta = 90^\circ$), $y_c = h_c$ and $y_p = h_p$. Notice that as depth $h_c \to \infty$, eccentricity $e \to 0$ and the center of pressure approaches the centroid. Full derivations for inclined gates and **curved submerged surfaces** ($F_H = \gamma h_c A_{\text{proj}}$, $F_V = \gamma V_{\text{above}}$) are treated in [[P2B.1 Fluid Statics, Flow and Pipe Losses]] under [[P2B.0 Course Overview|Fluid Mechanics]].

> [!example] Worked Example 4. Hydraulic press and vertical rectangular sluice gate
> **(a)** A hydraulic press has a $25\ \text{mm}$-diameter input plunger and a $200\ \text{mm}$-diameter output ram at the same elevation. An operator applies $F_1 = 180\ \text{N}$ over a $150\ \text{mm}$ plunger stroke. Find the fluid gauge pressure, the output force $F_2$, and the ram travel $s_2$. *(Board pattern; Capote & Mandawe p. 459)*
> **(b)** A vertical rectangular sluice gate $b = 1.5\ \text{m}$ wide and $H = 2.0\ \text{m}$ tall has its top edge $3.0\ \text{m}$ below a free water surface. Find the resultant hydrostatic force $F$ and the depth $h_p$ of the center of pressure. *(Capote & Mandawe pp. 463–464)*
>
> **Basis.** Frictionless hydraulic press ($P_1 = P_2$); vertical plate ($\theta = 90^\circ$), $\gamma_w = 9.81\ \text{kN/m}^3$.
>
> **Part (a): Hydraulic press**
> $$A_1 = \frac{\pi d_1^2}{4} = \frac{\pi(0.025\ \text{m})^2}{4} = 4.909 \times 10^{-4}\ \text{m}^2$$
> $$P = \frac{F_1}{A_1} = \frac{180\ \text{N}}{4.909 \times 10^{-4}\ \text{m}^2} = 366.7 \times 10^3\ \text{Pa} = 366.7\ \text{kPa}$$
> $$F_2 = F_1\left(\frac{d_2}{d_1}\right)^2 = (180\ \text{N})\left(\frac{200\ \text{mm}}{25\ \text{mm}}\right)^2 = 180(64) = 11{,}520\ \text{N} = 11.52\ \text{kN}$$
> $$s_2 = s_1\left(\frac{d_1}{d_2}\right)^2 = \frac{150\ \text{mm}}{64} = 2.344\ \text{mm}$$
>
> **Part (b): Vertical sluice gate**
> $$h_c = 3.0\ \text{m} + \frac{2.0\ \text{m}}{2} = 4.00\ \text{m}, \qquad A = bH = (1.5\ \text{m})(2.0\ \text{m}) = 3.00\ \text{m}^2$$
> $$F = \gamma h_c A = (9.81\ \text{kN/m}^3)(4.00\ \text{m})(3.00\ \text{m}^2) = 117.72\ \text{kN}$$
> $$I_g = \frac{bH^3}{12} = \frac{(1.5\ \text{m})(2.0\ \text{m})^3}{12} = 1.000\ \text{m}^4$$
> $$e = \frac{I_g}{A h_c} = \frac{1.000\ \text{m}^4}{(3.00\ \text{m}^2)(4.00\ \text{m})} = 0.0833\ \text{m} = 8.33\ \text{cm}$$
> $$h_p = h_c + e = 4.00 + 0.0833 = 4.083\ \text{m}$$
>
> > [!success] Answer
> > (a) $P = 366.7\ \text{kPa}$, $F_2 = 11.52\ \text{kN}$, $s_2 = 2.34\ \text{mm}$. (b) $F = 117.7\ \text{kN}$ acting at $h_p = 4.083\ \text{m}$ below the surface ($8.33\ \text{cm}$ below the gate centroid).

---

## 3. Buoyancy and Archimedes' principle

### 3.1 Physical origin and Archimedes' principle

> [!info] Buoyant force ($F_B$) and Archimedes' principle
> A body wholly or partly submerged in a static fluid experiences an upward **buoyant force** equal in magnitude to the weight of the displaced fluid, acting vertically upward through the centroid of the displaced volume (**center of buoyancy**) *(Capote & Mandawe pp. 465–466; Lesson 14, slides 157, 159)*.
>
> Formula: $F_B = \gamma_f V_{\text{sub}} = \rho_f g V_{\text{sub}}$ (SI and slugs); $\quad F_B = \dfrac{\rho_f g V_{\text{sub}}}{g_c}$ (English $\text{lb}_m$)
>
> Units: $\text{N}$ ($\text{kN}$) or $\text{lb}_f$.

Consider a vertical prism of cross-sectional area $A$ and height $L$ submerged between depths $h_1$ and $h_2 = h_1 + L$ in a fluid of density $\rho_f$. Horizontal hydrostatic forces on opposite sides cancel symmetrically. The bottom face experiences upward pressure $P_2 = P_1 + \rho_f g L$, while the top face experiences downward pressure $P_1$. Their net upward thrust is:

$$F_B = (P_2 - P_1)A = (\rho_f g L)A = \rho_f g V_{\text{sub}}$$

By replacing any irregular body with an identical volume of ambient fluid at rest, the surrounding fluid pressure field cannot distinguish the solid from the fluid that would occupy that space; hence the net upward pressure force always equals the weight of that displaced fluid volume.

### 3.2 Floating fraction and apparent weight

For an unloaded homogeneous object of volume $V$ and density $\rho_{\text{obj}}$:

- **Floating ($\rho_{\text{obj}} < \rho_f$):** the body settles until $F_B = W$, i.e. $\rho_f g V_{\text{sub}} = \rho_{\text{obj}} g V$, so the submerged fraction satisfies *(Capote & Mandawe p. 465; Lesson 14, slide 36)*:

$$\frac{V_{\text{sub}}}{V} = \frac{\rho_{\text{obj}}}{\rho_f} = \frac{SG_{\text{obj}}}{SG_f}$$

- **Neutral buoyancy ($\rho_{\text{obj}} = \rho_f$):** $V_{\text{sub}} = V$ and the body remains suspended at any depth.
- **Sinking / submerged ($ \rho_{\text{obj}} > \rho_f$):** $V_{\text{sub}} = V$, and a downward net force $W - F_B$ remains. If suspended by a cable or spring scale (Jolly balance), equilibrium gives the **apparent weight** $W_{\text{app}} = T = W_{\text{air}} - F_B$. When the fluid is pure water ($\rho_f = \rho_w$), dividing $W_{\text{air}} = \rho_{\text{obj}} g V$ by $F_B = W_{\text{air}} - W_{\text{water}} = \rho_w g V$ gives the object's specific gravity directly:

$$SG_{\text{obj}} = \frac{W_{\text{air}}}{W_{\text{air}} - W_{\text{water}}}$$

![[phys1-6-03-buoyancy-archimedes.png|600]]
*Free-body diagrams for the three buoyancy regimes: (a) floating equilibrium ($V_{\text{sub}}/V = \rho_{\text{obj}}/\rho_f$), (b) neutral submersion, and (c) sunken object supported by a scale ($W_{\text{app}} = W_{\text{air}} - F_B$).*

> [!tip] Quick fact
> - Buoyant force depends on the **fluid's density** and the **submerged volume**, never on the object's material density once submerged *(Lesson 14, slide 159)*.
> - Ice has $SG \approx 0.917$ and seawater has $SG \approx 1.03$, so an iceberg floats with $0.917/1.03 \approx 89\%$ of its volume below the waterline.

> [!example] Worked Example 5. Loaded floating block and apparent-weight specific gravity
> **(a)** A rectangular timber block ($0.60\ \text{m} \times 0.40\ \text{m} \times 0.30\ \text{m}$ high, $SG = 0.65$) floats upright in seawater ($SG = 1.03$). What fraction is submerged when unloaded, and what depth is submerged when a $25.0\ \text{kg}$ iron mass rests on top? *(Board pattern; Capote & Mandawe p. 465)*
> **(b)** A metal casting weighs $120.0\ \text{N}$ in air and $95.0\ \text{N}$ when fully immersed in pure water. Find its volume, specific gravity, density, and apparent weight when immersed in oil ($SG = 0.80$).
>
> **Basis.** Static vertical equilibrium ($\sum F_y = 0$), $\rho_w = 1000\ \text{kg/m}^3$, $\gamma_w = 9810\ \text{N/m}^3$.
>
> **Part (a): Floating timber block**
> $$\text{Unloaded fraction: } \frac{V_{\text{sub},0}}{V} = \frac{SG_{\text{wood}}}{SG_{\text{sea}}} = \frac{0.65}{1.03} = 0.6311\ (63.1\%)$$
> $$V_{\text{wood}} = (0.60\ \text{m})(0.40\ \text{m})(0.30\ \text{m}) = 0.0720\ \text{m}^3$$
> $$m_{\text{wood}} = \rho_{\text{wood}} V_{\text{wood}} = (0.65 \times 1000\ \text{kg/m}^3)(0.0720\ \text{m}^3) = 46.80\ \text{kg}$$
> $$m_{\text{total}} = m_{\text{wood}} + m_{\text{load}} = 46.80 + 25.0 = 71.80\ \text{kg}$$
> $$\rho_{\text{sea}} V_{\text{sub}} = m_{\text{total}} \implies V_{\text{sub}} = \frac{71.80\ \text{kg}}{1030\ \text{kg/m}^3} = 0.06971\ \text{m}^3\ (96.8\% \text{ submerged})$$
> $$h_{\text{sub}} = \frac{V_{\text{sub}}}{A_{\text{base}}} = \frac{0.06971\ \text{m}^3}{(0.60\ \text{m})(0.40\ \text{m})} = 0.2905\ \text{m} = 29.05\ \text{cm}$$
>
> **Part (b): Apparent weight and specific gravity**
> $$F_{B,w} = W_{\text{air}} - W_{\text{water}} = 120.0\ \text{N} - 95.0\ \text{N} = 25.0\ \text{N}$$
> $$V = \frac{F_{B,w}}{\gamma_w} = \frac{25.0\ \text{N}}{9810\ \text{N/m}^3} = 2.548 \times 10^{-3}\ \text{m}^3 = 2548\ \text{cm}^3$$
> $$SG_{\text{cast}} = \frac{W_{\text{air}}}{W_{\text{air}} - W_{\text{water}}} = \frac{120.0\ \text{N}}{25.0\ \text{N}} = 4.80 \implies \rho_{\text{cast}} = 4800\ \text{kg/m}^3$$
> $$F_{B,\text{oil}} = SG_{\text{oil}} \gamma_w V = (0.80)(25.0\ \text{N}) = 20.0\ \text{N}$$
> $$W_{\text{oil}} = W_{\text{air}} - F_{B,\text{oil}} = 120.0\ \text{N} - 20.0\ \text{N} = 100.0\ \text{N}$$
>
> > [!success] Answer
> > (a) Unloaded submerged fraction is $63.1\%$; with the $25\ \text{kg}$ load, $h_{\text{sub}} = 29.05\ \text{cm}$ ($96.8\%$ submerged, $0.95\ \text{cm}$ freeboard left). (b) $V = 2548\ \text{cm}^3$, $SG = 4.80$, $\rho = 4800\ \text{kg/m}^3$, $W_{\text{oil}} = 100.0\ \text{N}$.

---

## 4. Ideal fluid dynamics and flow meters

### 4.1 Steady flow and the continuity equation

In **steady flow**, fluid properties ($P, \rho, \mathbf{v}$) at every fixed point in space remain constant over time ($\partial/\partial t = 0$), even though individual fluid parcels accelerate as they move from wider to narrower cross-sections. A **streamline** is a curve everywhere tangent to the instantaneous velocity vector; in steady flow, fluid particles move along fixed streamlines that never cross.

Conservation of mass for steady flow through a streamtube or pipe with one inlet and one outlet requires equal **mass flow rate** $\dot{m}$ at both sections:

$$\dot{m} = \rho_1 A_1 v_1 = \rho_2 A_2 v_2 \quad (\text{kg/s or lb}_m/\text{s})$$

When the fluid is **incompressible** ($\rho_1 = \rho_2$), density cancels and the **volumetric flow rate** $Q$ is conserved *(Capote & Mandawe p. 466)*:[^capote-continuity-legend]

$$Q = A_1 v_1 = A_2 v_2 \quad (\text{m}^3/\text{s}, \text{ L/s}, \text{ or ft}^3/\text{s})$$

Where a circular pipe narrows from diameter $D_1$ to $D_2$, area scales as $D^2$, so mean velocity scales inversely as $D^2$: $v_2 = v_1(D_1/D_2)^2$.

### 4.2 Bernoulli's equation from the Work-Energy Theorem

Consider a fluid parcel of mass $dm = \rho\,dV$ moving steadily along a streamline without viscosity (zero friction) and with no shaft work or heat transfer (ideal incompressible flow). Between section 1 (pressure $P_1$, speed $v_1$, elevation $z_1$) and section 2 ($P_2, v_2, z_2$), the net work done on the parcel by surrounding fluid pressures is $(P_1 - P_2)\,dV$. By the Work-Energy Theorem (from [[M2B.4 Work, Energy, Power, and Linear Momentum]]), pressure work equals the change in kinetic plus gravitational potential energy:

$$(P_1 - P_2)\,dV = \frac{1}{2}(\rho\,dV)(v_2^2 - v_1^2) + (\rho\,dV)g(z_2 - z_1)$$

Dividing through by $dV$ yields **Bernoulli's equation in energy-per-unit-volume (pressure) form** *(Lesson 14, slides 30, 134)*:

$$P_1 + \frac{1}{2}\rho v_1^2 + \rho g z_1 = P_2 + \frac{1}{2}\rho v_2^2 + \rho g z_2 = \text{constant}$$

Dividing instead by specific weight $\gamma = \rho g$ yields the **head form** (energy per unit weight, in meters or feet of fluid) *(Capote & Mandawe pp. 466–467; Lesson 14, slide 17)*:[^capote-bernoulli-typo][^lesson14-torricelli]

$$\frac{P_1}{\gamma} + \frac{v_1^2}{2g} + z_1 = \frac{P_2}{\gamma} + \frac{v_2^2}{2g} + z_2 \quad (\text{ideal, } h_L = 0)$$

where $P/\gamma$ is **pressure head**, $v^2/(2g)$ is **velocity head**, and $z$ is **elevation (potential) head**. When real viscous losses exist, a positive head-loss term $h_{L(1\to 2)}$ is added to the downstream right-hand side *(Capote & Mandawe p. 467)*.

> [!warning] Assumptions required for Bernoulli's equation
> Ideal Bernoulli applies **only** when four conditions hold: (1) **steady** flow, (2) **incompressible** fluid ($\rho = \text{const}$), (3) **inviscid** flow (negligible friction, $h_L = 0$), and (4) evaluated **along a single streamline** with no pumps or turbines between points 1 and 2.

> [!example] Worked Example 6. Continuity and Bernoulli in an inclined pipe reducer
> Water flows upward at $Q = 0.045\ \text{m}^3/\text{s}$ through an inclined frictionless reducer from section 1 ($D_1 = 200\ \text{mm}$, $z_1 = 0$, $P_1 = 320\ \text{kPag}$) to section 2 ($D_2 = 100\ \text{mm}$, $z_2 = 4.0\ \text{m}$). Find the velocities $v_1, v_2$ and the gauge pressure $P_2$. *(Board pattern; Capote & Mandawe pp. 466–467)*
>
> **Basis.** Steady, incompressible ($\rho = 1000\ \text{kg/m}^3$), frictionless flow ($h_L = 0$).
>
> **Step 1: Cross-sectional areas and velocities from continuity**
> $$A_1 = \frac{\pi(0.200\ \text{m})^2}{4} = 0.031416\ \text{m}^2, \qquad A_2 = \frac{\pi(0.100\ \text{m})^2}{4} = 0.007854\ \text{m}^2$$
> $$v_1 = \frac{Q}{A_1} = \frac{0.045\ \text{m}^3/\text{s}}{0.031416\ \text{m}^2} = 1.432\ \text{m/s}$$
> $$v_2 = \frac{Q}{A_2} = \frac{0.045\ \text{m}^3/\text{s}}{0.007854\ \text{m}^2} = 5.730\ \text{m/s}\ (= 4v_1)$$
>
> **Step 2: Pressure at section 2 from Bernoulli's equation**
> $$P_2 = P_1 + \frac{1}{2}\rho\left(v_1^2 - v_2^2\right) + \rho g(z_1 - z_2)$$
> $$\frac{1}{2}\rho\left(v_1^2 - v_2^2\right) = 0.5(1000)\left(1.4324^2 - 5.7296^2\right) = -15{,}388\ \text{Pa} = -15.39\ \text{kPa}$$
> $$\rho g(z_1 - z_2) = (1000)(9.81)(0 - 4.0) = -39{,}240\ \text{Pa} = -39.24\ \text{kPa}$$
> $$P_2 = 320.0 - 15.39 - 39.24 = 265.37\ \text{kPag}$$
>
> > [!success] Answer
> > $v_1 = 1.432\ \text{m/s}$, $v_2 = 5.730\ \text{m/s}$, and $P_2 = 265.4\ \text{kPag}$. Both the constriction acceleration ($-15.39\ \text{kPa}$) and the $4.0\ \text{m}$ climb ($-39.24\ \text{kPa}$) reduce the static pressure.

### 4.3 Torricelli's theorem and flow meters

Three classical physics instruments follow directly from pairing Bernoulli's equation with continuity:

1. **Torricelli's theorem (open-tank efflux):** Take point 1 at the large free surface ($A_1 \gg A_2$, so $v_1 \approx 0$, $P_1 = P_{\text{atm}}$, $z_1 - z_2 = h$) and point 2 at the exiting free jet ($P_2 = P_{\text{atm}}$). Bernoulli reduces to $\frac{1}{2}\rho v_2^2 = \rho g h$ and yields the ideal efflux speed *(Capote & Mandawe p. 471)*:

$$v_{\text{ideal}} = \sqrt{2gh}$$

Real orifices experience slight viscous slowing ($v_{\text{actual}} = C_v\sqrt{2gh}$) and vena-contracta jet narrowing ($A_{\text{jet}} = C_c A_o$), giving actual discharge $Q_{\text{actual}} = C_d A_o \sqrt{2gh}$ where $C_d = C_c C_v$ *(Capote & Mandawe p. 471)*. If the tank headspace is pressurized to gauge pressure $P_{\text{gage}}$ instead of open to atmosphere, replace $h$ with total available head $h_{\text{eq}} = h + P_{\text{gage}}/\gamma$.

2. **Venturi meter:** A horizontal converging-diverging constriction accelerates the stream from $v_1$ ($A_1$) to $v_2$ ($A_2$). Bernoulli gives $P_1 - P_2 = \frac{1}{2}\rho(v_2^2 - v_1^2)$. Substituting $v_1 = v_2(A_2/A_1)$ solves directly for ideal throat velocity and volumetric discharge:

$$Q_{\text{ideal}} = A_2\sqrt{\frac{2(P_1 - P_2)}{\rho\left[1 - (A_2/A_1)^2\right]}} = A_2\sqrt{\frac{2g\,\Delta h}{1 - (D_2/D_1)^4}}$$

where $\Delta h = (P_1 - P_2)/\gamma$ is the piezometric head difference (or $\Delta h = h_m\left(\frac{SG_m}{SG_f} - 1\right)$ when read on a differential U-tube manometer of fluid $SG_m$ beneath flowing fluid $SG_f$).

3. **Pitot tube:** A probe facing upstream brings fluid smoothly to rest ($v_0 = 0$) at its nose **stagnation point**, converting kinetic energy into a measurable **stagnation pressure** $P_0 = P + \frac{1}{2}\rho v^2$. Subtracting local static pressure $P$ yields the stream speed:

$$v = \sqrt{\frac{2(P_0 - P)}{\rho}} = \sqrt{2gh}$$

![[phys1-6-04-bernoulli-venturi-torricelli.png|580]]
*Left: Venturi constriction converting pressure head into velocity head, paired with the Pitot stagnation-pressure principle. Right: open-tank Torricelli efflux.*

> [!example] Worked Example 7. Torricelli efflux and Venturi meter discharge
> **(a)** An open large water tank discharges through a smooth $40\ \text{mm}$-diameter nozzle located $h = 5.0\ \text{m}$ below the water surface. Find the ideal jet speed and flow rate. How fast does the water exit if the tank is sealed and air above the surface is pressurized to $30\ \text{kPag}$? *(Capote & Mandawe p. 471)*
> **(b)** A horizontal Venturi meter ($D_1 = 150\ \text{mm}$, $D_2 = 75\ \text{mm}$) carrying water is connected to a U-tube mercury manometer ($SG_{\text{Hg}} = 13.6$) reading a deflection $h_{\text{Hg}} = 220\ \text{mm}$. Assuming ideal flow ($C_v = 1$), find the pressure drop $P_1 - P_2$, throat velocity $v_2$, and flow rate $Q$. Separately, what flow speed gives a Pitot pressure rise $\Delta P = 18.0\ \text{kPa}$ in water?
>
> **Basis.** Ideal steady incompressible flow ($\rho = 1000\ \text{kg/m}^3$, $\gamma_w = 9.81\ \text{kN/m}^3$).
>
> **Part (a): Torricelli efflux**
> $$v_{\text{open}} = \sqrt{2gh} = \sqrt{2(9.81\ \text{m/s}^2)(5.0\ \text{m})} = \sqrt{98.1} = 9.905\ \text{m/s}$$
> $$Q_{\text{open}} = A_{\text{noz}} v_{\text{open}} = \frac{\pi(0.040\ \text{m})^2}{4}(9.905\ \text{m/s}) = 0.01245\ \text{m}^3/\text{s} = 12.45\ \text{L/s}$$
> $$h_{\text{eq}} = h + \frac{P_{\text{gage}}}{\gamma_w} = 5.0\ \text{m} + \frac{30.0\ \text{kPa}}{9.81\ \text{kN/m}^3} = 5.0 + 3.058 = 8.058\ \text{m}$$
> $$v_{\text{press}} = \sqrt{2gh_{\text{eq}}} = \sqrt{2(9.81)(8.058)} = 12.57\ \text{m/s}$$
>
> **Part (b): Venturi meter and Pitot tube**
> $$\Delta h_w = h_{\text{Hg}}\left(\frac{SG_{\text{Hg}}}{SG_w} - 1\right) = (0.220\ \text{m})(13.6 - 1.0) = 2.772\ \text{m H}_2\text{O}$$
> $$P_1 - P_2 = \gamma_w \Delta h_w = (9.81\ \text{kN/m}^3)(2.772\ \text{m}) = 27.19\ \text{kPa}$$
> $$\left(\frac{A_2}{A_1}\right)^2 = \left(\frac{D_2}{D_1}\right)^4 = \left(\frac{75}{150}\right)^4 = 0.0625$$
> $$v_2 = \sqrt{\frac{2g\,\Delta h_w}{1 - (A_2/A_1)^2}} = \sqrt{\frac{2(9.81)(2.772)}{1 - 0.0625}} = \sqrt{58.01} = 7.617\ \text{m/s}$$
> $$Q = A_2 v_2 = \frac{\pi(0.075\ \text{m})^2}{4}(7.617\ \text{m/s}) = 0.03365\ \text{m}^3/\text{s} = 33.65\ \text{L/s}$$
> $$v_{\text{Pitot}} = \sqrt{\frac{2\Delta P}{\rho}} = \sqrt{\frac{2(18{,}000\ \text{Pa})}{1000\ \text{kg/m}^3}} = 6.00\ \text{m/s}$$
>
> > [!success] Answer
> > (a) Open tank: $v = 9.91\ \text{m/s}$, $Q = 12.45\ \text{L/s}$; pressurized tank: $v = 12.57\ \text{m/s}$. (b) Venturi: $\Delta P = 27.19\ \text{kPa}$, $v_2 = 7.62\ \text{m/s}$, $Q = 33.65\ \text{L/s}$; Pitot speed $= 6.00\ \text{m/s}$.

---

## 5. Viscous pipe flow: Reynolds number and Poiseuille's Law

### 5.1 Laminar vs. turbulent regimes and the Reynolds number

Real fluids stick to stationary solid walls (**no-slip condition**, $u = 0$ at $r = R$), creating viscous shear that dissipates mechanical energy as heat and causes pressure to drop along even a constant-diameter horizontal pipe. Whether the flow remains smooth and layered or breaks into chaotic eddies is governed by the dimensionless **Reynolds number** $Re$, the ratio of fluid inertia forces to viscous forces *(Capote & Mandawe pp. 467–468)*:

$$Re = \frac{\rho V D}{\mu} = \frac{V D}{\nu} = \frac{\gamma V D}{\mu g}$$

where $V = Q/A$ is the mean cross-sectional velocity and $D$ is the pipe inner diameter. Standard board thresholds for circular pipes classify steady flow into three bands *(Capote & Mandawe p. 467)*:

- **Laminar flow ($Re \le 2000$):** fluid parcels glide in smooth concentric cylindrical laminae with zero radial mixing.
- **Transition zone ($2000 < Re \le 4000$):** intermittent bursts of eddies appear; flow oscillates between laminar and turbulent behavior.
- **Turbulent flow ($Re > 4000$):** vigorous cross-stream eddies flatten the velocity profile and raise wall shear stress markedly.

### 5.2 Poiseuille's Law (Hagen-Poiseuille viscous flow)

> [!info] Poiseuille's Law (laminar pipe flow)
> For steady, fully developed, laminar ($Re \le 2000$), incompressible Newtonian flow through a straight horizontal circular pipe of radius $r = D/2$ and length $L$, balancing the axial pressure force $\Delta P(\pi r_0^2)$ against wall shear yields a **parabolic velocity profile** $u(r) = u_{\max}\left(1 - r^2/R^2\right)$ with $u_{\max} = 2V_{\text{avg}}$, and a volumetric flow rate proportional to the **fourth power of radius** *(Capote & Mandawe p. 468)*:
>
> Formula: $Q = \dfrac{\pi \Delta P r^4}{8\mu L} = \dfrac{\pi \Delta P D^4}{128\mu L}$, $\quad \Delta P = \dfrac{8\mu L Q}{\pi r^4} = \dfrac{32\mu L V}{D^2}$, $\quad h_f = \dfrac{\Delta P}{\gamma} = \dfrac{32\mu L V}{\gamma D^2}$
>
> Units: $Q$ in $\text{m}^3/\text{s}$, $\Delta P$ in $\text{Pa}$, $\mu$ in $\text{Pa}\cdot\text{s}$, $r, D, L$ in $\text{m}$, $h_f$ in $\text{m}$.

In viscous laminar pipe flow, **pressure drop $\Delta P$ measures the mechanical energy per unit volume converted into thermal energy** by internal fluid friction over length $L$:

1. Doubling viscosity $\mu$, pipe length $L$, or flow rate $Q$ doubles the required driving pressure $\Delta P$.
2. Because $Q \propto r^4$ (half from cross-sectional area $\pi r^2$ and half because a wider pipe moves the zero-velocity wall farther from the core, doubling the velocity-gradient distance), **halving the pipe radius increases the pressure drop required for the same flow rate by $2^4 = 16$ times**.

![[phys1-6-05-poiseuille-laminar-turbulent.png|580]]
*Left: normalized laminar parabolic profile ($u_{\max} = 2V_{\text{avg}}$) vs. flatter turbulent profile for the same volumetric flow rate. Right: fourth-power Poiseuille pressure-drop penalty when reducing pipe radius.*

**Bridge to engineering Fluid Mechanics.** At higher Reynolds numbers ($Re > 4000$, turbulent flow), Poiseuille's linear $\Delta P \propto V$ relation breaks down because turbulent eddy mixing makes pressure loss nearly quadratic in speed ($\Delta P \propto V^2$). In full engineering hydraulics, both laminar ($f = 64/Re$) and turbulent pipe friction are unified by the **Darcy-Weisbach equation** $h_f = f\frac{L}{D}\frac{V^2}{2g}$, Moody-chart roughness correlations, minor fitting losses ($h_m = K V^2/2g$), and series/parallel pipe networks—all developed in [[P2B.1 Fluid Statics, Flow and Pipe Losses]] under [[P2B.0 Course Overview|Fluid Mechanics]].[^capote-pipe-typos]

> [!example] Worked Example 8. Reynolds number and Poiseuille viscous pressure drop
> Lubricating oil ($SG = 0.90$, $\mu = 0.12\ \text{Pa}\cdot\text{s}$) flows at $Q = 0.35\ \text{L/s}$ through a horizontal $20\ \text{mm}$-ID pipe ($r = 10\ \text{mm}$) of length $L = 15\ \text{m}$.
> **(a)** Find the mean velocity $V$ and Reynolds number $Re$, and verify whether the flow is laminar.
> **(b)** Compute the pressure drop $\Delta P$ and friction head loss $h_f$ via Poiseuille's Law.
> **(c)** What pressure drop would be required to maintain the same $0.35\ \text{L/s}$ flow if deposits narrowed the inner radius to $5.0\ \text{mm}$? *(Capote & Mandawe pp. 467–468)*
>
> **Basis.** Steady, fully developed, incompressible horizontal Newtonian flow; $\rho = 0.90(1000) = 900\ \text{kg/m}^3$, $\gamma = 900(9.81) = 8829\ \text{N/m}^3$.
>
> **Part (a): Mean velocity and Reynolds number**
> $$Q = 0.35\ \text{L/s} = 3.50 \times 10^{-4}\ \text{m}^3/\text{s}$$
> $$V = \frac{Q}{\pi D^2 / 4} = \frac{3.50 \times 10^{-4}\ \text{m}^3/\text{s}}{\pi(0.020\ \text{m})^2 / 4} = \frac{3.50 \times 10^{-4}}{3.1416 \times 10^{-4}} = 1.114\ \text{m/s}$$
> $$Re = \frac{\rho V D}{\mu} = \frac{(900\ \text{kg/m}^3)(1.1141\ \text{m/s})(0.020\ \text{m})}{0.12\ \text{Pa}\cdot\text{s}} = 167.1$$
> Since $Re = 167.1 \le 2000$, the flow is strictly **laminar**, so Poiseuille's Law applies.
>
> **Part (b): Pressure drop and head loss**
> $$\Delta P = \frac{8\mu L Q}{\pi r^4} = \frac{8(0.12\ \text{Pa}\cdot\text{s})(15\ \text{m})(3.50 \times 10^{-4}\ \text{m}^3/\text{s})}{\pi(0.010\ \text{m})^4} = \frac{5.040 \times 10^{-3}}{3.1416 \times 10^{-8}} = 160{,}428\ \text{Pa} = 160.4\ \text{kPa}$$
> $$h_f = \frac{\Delta P}{\gamma} = \frac{160{,}428\ \text{Pa}}{8829\ \text{N/m}^3} = 18.17\ \text{m}$$
> *(Check with Capote's Hagen-Poiseuille head form: $h_f = \frac{32(0.12)(15)(1.1141)}{8829(0.020)^2} = 18.17\ \text{m}$.)*
>
> **Part (c): Effect of halving the radius ($r_2 = r_1/2 = 5.0\ \text{mm}$)**
> $$\Delta P_2 = \Delta P_1 \left(\frac{r_1}{r_2}\right)^4 = (160.43\ \text{kPa})(2)^4 = 160.43(16) = 2567\ \text{kPa} = 2.57\ \text{MPa}$$
>
> > [!success] Answer
> > (a) $V = 1.114\ \text{m/s}$, $Re = 167.1$ (laminar). (b) $\Delta P = 160.4\ \text{kPa}$, $h_f = 18.17\ \text{m}$. (c) Halving the radius raises the required pressure drop $16$-fold to $2.57\ \text{MPa}$.

---

## 6. Self-checks

> [!question]- 1. Capote & Mandawe (p. 456) prints $\rho = m/g$ in the density formula box. Why is this dimensionally impossible, and what is the correct equation?
> > [!success]- Answer
> > Dividing mass ($\text{kg}$) by gravitational acceleration ($\text{m/s}^2$) yields $\text{kg}\cdot\text{s}^2/\text{m}$, not mass per unit volume ($\text{kg/m}^3$). The correct definition stated in Capote's own prose directly above the box is $\rho = m/V$, while weight divided by $g$ gives mass ($m = W/g$).

> [!question]- 2. Why is the gauge pressure inside a soap bubble ($4\sigma/R$) double that inside a liquid droplet ($2\sigma/R$) of the same radius and surface tension?
> > [!success]- Answer
> > A liquid droplet has only one liquid-air surface (outer boundary, circumference $2\pi R$), whereas a thin-walled soap bubble has two concentric liquid-air surfaces (inner and outer walls, total contact perimeter $4\pi R$) pulling together across any equatorial cut.

> [!question]- 3. In English board tables, water is listed as $\rho = 62.4\ \text{lb}_m/\text{ft}^3$ and $\gamma = 62.4\ \text{lb}_f/\text{ft}^3$. If a tank of water is moved to the Moon ($g = 5.47\ \text{ft/s}^2$), which number changes?
> > [!success]- Answer
> > Only $\gamma$ changes. Mass density $\rho = 62.4\ \text{lb}_m/\text{ft}^3$ ($1.94\ \text{slug/ft}^3$) is an intrinsic mass property and stays fixed on the Moon, whereas specific weight drops with local gravity: $\gamma_{\text{moon}} = \rho g_{\text{moon}}/g_c = 62.4(5.47)/32.174 = 10.61\ \text{lb}_f/\text{ft}^3$.

> [!question]- 4. Two identical-volume blocks, one wood ($SG = 0.6$) and one steel ($SG = 7.8$), are placed in a deep water tank. Which experiences the larger buoyant force at equilibrium?
> > [!success]- Answer
> > The steel block. Buoyant force equals $\gamma_w V_{\text{sub}}$; the wood floats with only $60\%$ of its volume submerged ($F_B = 0.6\gamma_w V$), whereas the steel sinks to the bottom so $100\%$ of its volume displaces water ($F_B = 1.0\gamma_w V$).

> [!question]- 5. In a horizontal Venturi meter, why does fluid speed rise at the throat while static pressure drops, and why must you use $A_1 v_1 = A_2 v_2$ before Bernoulli?
> > [!success]- Answer
> > Incompressible continuity forces the same volumetric flow $Q$ through a smaller cross-section $A_2 < A_1$, so $v_2$ rises. By Bernoulli at constant elevation ($z_1 = z_2$), total mechanical energy $P + \frac{1}{2}\rho v^2$ stays constant, so the gain in kinetic energy per unit volume ($\frac{1}{2}\rho v_2^2$) comes at the expense of static pressure $P_2$. Without continuity, a single Bernoulli equation has two unknown speeds ($v_1, v_2$).

> [!question]- 6. If a steady laminar pipe flow carries oil at fixed flow rate $Q$, what happens to the required pressure drop $\Delta P$ if you double the oil's viscosity $\mu$ and simultaneously double the pipe radius $r$?
> > [!success]- Answer
> > By Poiseuille's Law ($\Delta P = 8\mu L Q / (\pi r^4)$), doubling $\mu$ multiplies $\Delta P$ by $2$, while doubling $r$ divides $\Delta P$ by $2^4 = 16$. The net pressure drop falls to $2/16 = 1/8$ of its original value.

> [!question]- 7. How does raising temperature affect the dynamic viscosity $\mu$ of a liquid versus a gas, and why?
> > [!success]- Answer
> > Heating **lowers** liquid viscosity because thermal agitation weakens intermolecular cohesive forces, whereas heating **raises** gas viscosity because faster random molecular speeds transfer more transverse momentum between adjacent flow layers.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Fluid properties and capillarity
- **Spot it:** asks for $\gamma$, $SG$, mixture $v_{\text{mix}}$, Couette shear force $F$, poise/stokes conversion, droplet/bubble $\Delta P$, or capillary rise $h$.
- **3-Minute Steps:**
  1. Convert $SG$ immediately: $\rho = SG(1000\ \text{kg/m}^3)$, $\gamma = SG(9.81\ \text{kN/m}^3)$ or $SG(62.4\ \text{lb}_f/\text{ft}^3)$.
  2. For liquid mixtures, compute each volume $V_i = m_i/\rho_i$, sum $V_{\text{mix}} = \sum V_i$, then divide by $\sum m_i$.
  3. For viscosity: $1\ \text{poise} = 0.1\ \text{Pa}\cdot\text{s}$, $1\ \text{stoke} = 10^{-4}\ \text{m}^2/\text{s}$, radial gap $\Delta y = (D_c - D_p)/2$, and $\tau = \mu U/\Delta y$.
  4. For capillarity: $h = 4\sigma\cos\theta/(\gamma d)$; use $\Delta P = 4\sigma/R$ for a soap bubble and $2\sigma/R$ for a droplet.
- **Traps & conventions:** Do not average two densities linearly in a mixture; never double-count diametral clearance for radial clearance; use $\cos\theta < 0$ for non-wetting mercury ($\theta \approx 130^\circ\text{–}140^\circ$).
- **Sanity check:** Mixture $\rho_{\text{mix}}$ must sit between $\rho_{\min}$ and $\rho_{\max}$; capillary rise in millimeter glass tubes is millimeters to a few centimeters, never meters.

### Pattern 2: Hydrostatic pressure and manometers
- **Spot it:** asks for tank-bottom pressure, barometer column height, U-tube pressure difference $P_A - P_B$, hydraulic press force, or gate force $F$ and center of pressure $h_p$.
- **3-Minute Steps:**
  1. Sum $\Delta P = \sum \gamma_i h_i$ layer by layer; convert to absolute with $P_{\text{abs}} = P_{\text{gage}} + P_{\text{atm}}$ ($101.325\ \text{kPa}$ or $14.7\ \text{psi}$ std.).
  2. For a barometer with vapor pressure $P_v$: $h = (P_{\text{atm}} - P_v)/\gamma$.
  3. For a U-tube manometer: start at $A$, add $+\gamma h$ going down and subtract $-\gamma h$ going up, equate to $P_B$.
  4. For a hydraulic press: $F_2 = F_1(d_2/d_1)^2$. For a plane gate: $F = \gamma h_c A$ and $h_p = h_c + I_g\sin^2\theta/(Ah_c)$.
- **Traps & conventions:** Check whether the question asks for **gauge** ($\text{kPag}, \text{psig}$) or **absolute** ($\text{kPaa}, \text{psia}$) pressure; divide $\text{lb}_f/\text{ft}^2$ by $144$ to get $\text{psi}$; neglect gas column weight in manometers unless stated.
- **Sanity check:** $10\ \text{m}$ of water is about $98.1\ \text{kPa}$; $1\ \text{ft}$ of water is $0.433\ \text{psi}$; $h_p$ is always deeper than $h_c$.

### Pattern 3: Buoyancy and apparent weight
- **Spot it:** mentions "weighs in air and in water", "floating depth", "fraction submerged", or "added mass to submerge".
- **3-Minute Steps:**
  1. Floating: equate total weight to displaced fluid weight ($W_{\text{obj}} + W_{\text{load}} = \gamma_f V_{\text{sub}}$); unloaded $V_{\text{sub}}/V = SG_{\text{obj}}/SG_f$.
  2. Submerged/weighed in fluid: find buoyant force $F_B = W_{\text{air}} - W_{\text{fluid}}$, then object volume $V = F_B/\gamma_f$.
  3. In water: $SG_{\text{obj}} = W_{\text{air}} / (W_{\text{air}} - W_{\text{water}})$.
- **Traps & conventions:** Never plug total object volume $V$ into $F_B$ when the body floats partly above the surface; if resting on the bottom or fully submerged, use full $V$.
- **Sanity check:** Apparent weight in a denser fluid must be lower than in a lighter fluid; $SG < SG_f$ means the body floats.

### Pattern 4: Continuity, Bernoulli, and flow meters
- **Spot it:** gives pipe diameters $D_1, D_2$, flow rate $Q$, height drop/rise $\Delta z$, tank head $h$, or Venturi/Pitot $\Delta P$.
- **3-Minute Steps:**
  1. Find speeds from $Q = A_1 v_1 = A_2 v_2$ (or $v_2 = v_1(D_1/D_2)^2$).
  2. Apply Bernoulli: $P_2 = P_1 + \frac{1}{2}\rho(v_1^2 - v_2^2) + \rho g(z_1 - z_2)$.
  3. For tank drain: $v = \sqrt{2g(h + P_{\text{gage}}/\gamma)}$; for Venturi manometer: $\Delta h_f = h_m(SG_m/SG_f - 1)$ and $v_2 = \sqrt{2g\Delta h_f / [1 - (D_2/D_1)^4]}$.
- **Traps & conventions:** Keep elevation signs consistent ($z_2 > z_1$ drops downstream pressure); use consistent units ($\text{m}^3/\text{s}$ from $\text{L/s} \div 1000$, $\text{Pa}$ with $\text{kg/m}^3$ and $\text{m/s}$); Capote p. 467 prints `/3 P` as a typo for $P/\gamma$.
- **Sanity check:** In a horizontal frictionless Venturi, smaller throat diameter always means faster flow and **lower** static pressure ($P_2 < P_1$).

### Pattern 5: Reynolds number and Poiseuille laminar flow
- **Spot it:** gives viscosity $\mu$ or $\nu$, pipe diameter $D$ (or radius $r$), length $L$, and asks for flow regime, $Re$, pressure drop $\Delta P$, or flow-rate scaling with $r$.
- **3-Minute Steps:**
  1. Compute $V = 4Q/(\pi D^2)$ and $Re = \rho V D / \mu = V D / \nu$.
  2. Classify: $Re \le 2000$ laminar, $2000 < Re \le 4000$ transition, $Re > 4000$ turbulent.
  3. If laminar, apply Poiseuille: $\Delta P = 8\mu L Q / (\pi r^4) = 32\mu L V / D^2$ and $h_f = \Delta P / \gamma$.
- **Traps & conventions:** Check whether the problem gives pipe **radius** $r$ or **diameter** $D$ (using radius where $D$ belongs halves $Re$); never apply Poiseuille's Law to turbulent water pipes ($Re > 4000$).
- **Sanity check:** For fixed $Q, \mu, L$, cutting radius in half raises $\Delta P$ by $16\times$; laminar centerline speed is exactly $2V_{\text{avg}}$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units (SI / English) | Source |
|---|---|---|---|
| Density & specific volume | $\rho = m/V$; $\quad v = V/m = 1/\rho$ | $\text{kg/m}^3$, $\text{m}^3/\text{kg}$ / $\text{slug/ft}^3$, $\text{lb}_m/\text{ft}^3$ | Capote pp. 456–457 |
| Specific weight | $\gamma = W/V = \rho g$ (SI, slug); $\quad \gamma = \rho g/g_c$ ($\text{lb}_m$) | $\text{N/m}^3$ ($\text{kN/m}^3$) / $\text{lb}_f/\text{ft}^3$ | Capote p. 455; ES p. 17 |
| Specific gravity | $SG = \rho/\rho_w = \gamma/\gamma_w$ | dimensionless | Capote p. 456 |
| Bulk modulus & compressibility | $B = -\Delta P/(\Delta V/V_0)$; $\quad \beta = 1/B$ | $\text{Pa}$, $\text{Pa}^{-1}$ / $\text{psi}$, $\text{psi}^{-1}$ | Lesson 14, sl. 12 |
| Surface tension & excess $\Delta P$ | $\sigma = F/L$; $\quad \Delta P_{\text{drop}} = 2\sigma/R$; $\quad \Delta P_{\text{bubble}} = 4\sigma/R$ | $\text{N/m}$, $\text{Pa}$ / $\text{lb}_f/\text{ft}$, $\text{psi}$ | Capote p. 458 |
| Capillary rise / depression | $h = \dfrac{4\sigma\cos\theta}{\gamma d}$ | $\text{m}$ / $\text{ft}$ | Capote p. 458; Physics |
| Dynamic & kinematic viscosity | $\tau = \mu\,du/dy$; $\quad \nu = \mu/\rho$ | $\text{Pa}\cdot\text{s}$, $\text{m}^2/\text{s}$ / $\text{lb}_f\cdot\text{s/ft}^2$, $\text{ft}^2/\text{s}$ | Capote p. 457; ES p. 23 |
| Hydrostatic pressure & head | $P_2 = P_1 + \gamma h$; $\quad H = P/\gamma$; $\quad P_{\text{abs}} = P_{\text{gage}} + P_{\text{atm}}$ | $\text{Pa}$, $\text{m}$ / $\text{psi}$, $\text{ft}$ | Capote pp. 460–461 |
| Isothermal gas altitude law | $P_2 = P_1 e^{-gh/(RT)}$ | $\text{Pa}$ / $\text{psi}$ | Capote p. 460 |
| Pascal's hydraulic press | $F_1/A_1 = F_2/A_2$; $\quad A_1 s_1 = A_2 s_2$ | $\text{N}$, $\text{m}$ / $\text{lb}_f$, $\text{ft}$ | Capote p. 459 |
| Submerged plane surface force | $F = \gamma h_c A$; $\quad y_p = y_c + \dfrac{I_g}{A y_c}$; $\quad h_p = h_c + \dfrac{I_g\sin^2\theta}{Ah_c}$ | $\text{N}$, $\text{m}$ / $\text{lb}_f$, $\text{ft}$ | Capote pp. 463–464 |
| Buoyancy & flotation | $F_B = \gamma_f V_{\text{sub}}$; $\quad \dfrac{V_{\text{sub}}}{V} = \dfrac{SG_{\text{obj}}}{SG_f}$; $\quad SG = \dfrac{W_{\text{air}}}{W_{\text{air}} - W_w}$ | $\text{N}$ / $\text{lb}_f$ | Capote pp. 465–466 |
| Continuity equation | $\dot{m} = \rho A v$; $\quad Q = A_1 v_1 = A_2 v_2$ (incompressible) | $\text{kg/s}$, $\text{m}^3/\text{s}$ / $\text{lb}_m/\text{s}$, $\text{ft}^3/\text{s}$ | Capote p. 466 |
| Bernoulli's equation (ideal) | $P + \frac{1}{2}\rho v^2 + \rho g z = \text{const}$; $\quad \dfrac{P}{\gamma} + \dfrac{v^2}{2g} + z = \text{const}$ | $\text{Pa}$, $\text{m}$ / $\text{psf}$, $\text{ft}$ | Capote p. 467; Lesson 14, sl. 30 |
| Torricelli's theorem | $v_{\text{ideal}} = \sqrt{2gh}$; $\quad Q_{\text{act}} = C_d A_o \sqrt{2gh}$ | $\text{m/s}$, $\text{m}^3/\text{s}$ / $\text{ft/s}$, $\text{ft}^3/\text{s}$ | Capote p. 471 |
| Venturi & Pitot meters | $Q = A_2\sqrt{\dfrac{2\Delta P}{\rho[1 - (A_2/A_1)^2]}}$; $\quad v_{\text{Pitot}} = \sqrt{\dfrac{2\Delta P}{\rho}}$ | $\text{m}^3/\text{s}$, $\text{m/s}$ | Physics / Hydraulics |
| Reynolds number | $Re = \dfrac{\rho V D}{\mu} = \dfrac{V D}{\nu}$ (laminar $\le 2000$, turbulent $> 4000$) | dimensionless | Capote pp. 467–468 |
| Poiseuille's Law (laminar) | $Q = \dfrac{\pi \Delta P r^4}{8\mu L}$; $\quad \Delta P = \dfrac{8\mu L Q}{\pi r^4} = \dfrac{32\mu L V}{D^2}$; $\quad h_f = \dfrac{32\mu L V}{\gamma D^2}$ | $\text{m}^3/\text{s}$, $\text{Pa}$, $\text{m}$ | Capote p. 468; Physics |

Standard constants and conversions: $g = 9.81\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$ ($32.2\ \text{ft/s}^2$); $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$; $\rho_w = 1000\ \text{kg/m}^3$; $\gamma_w = 9.81\ \text{kN/m}^3 = 62.4\ \text{lb}_f/\text{ft}^3$; $1\ \text{atm} = 101.325\ \text{kPa} = 14.7\ \text{psi} = 760\ \text{mmHg} = 29.921\ \text{in Hg} = 10.33\ \text{m H}_2\text{O} = 1.01325\ \text{bar}$; $1\ \text{poise} = 0.1\ \text{Pa}\cdot\text{s}$; $1\ \text{stoke} = 10^{-4}\ \text{m}^2/\text{s}$; $1\ \text{m}^3 = 1000\ \text{L} = 35.31\ \text{ft}^3$; $1\ \text{ft}^3 = 7.481\ \text{gal}$ *(ES Tables pp. 12, 17, 22–23; Conversions pp. 1–2)*.

---

## Appendix B. Board traps

1. **Capote p. 456 density misprint ($\rho = m/g$):** Capote prints $\rho = m/g$ in the box while defining density correctly in words as mass per unit volume ($\rho = m/V$).
2. **English $\text{lb}_m$ vs. $\text{lb}_f$ in $\gamma$ and $P = \gamma h$:** ES Tables p. 17 writes $\rho_w = 62.4\ \text{lb}_m/\text{ft}^3$ and $\gamma_w = 62.4\ \text{lb}_f/\text{ft}^3$. Numerically they match only at standard Earth gravity because $\gamma = \rho g / g_c$. With slug density ($1.94\ \text{slug/ft}^3$), $\gamma = \rho g$ directly without $g_c$.
3. **$\text{lb}_f/\text{ft}^2$ vs. $\text{psi}$ factor of 144:** Computing $P = (62.4\ \text{lb}_f/\text{ft}^3) h$ with $h$ in feet gives $\text{psf}$ ($\text{lb}_f/\text{ft}^2$); divide by $144\ \text{in}^2/\text{ft}^2$ to convert to $\text{psi}$.
4. **Capote p. 457 velocity-gradient misprint ($dV/dt$):** Capote writes $\mu_d = S_s / (dV/dt)$ and calls $dV/dt$ the velocity gradient; the true shear rate is the spatial derivative $du/dy$ (or $dv/dy$), and standard notation uses $\mu$ and $\nu$ rather than $\mu_d$ and $\mu_k$.
5. **Viscosity units in ES Tables and Conversions:** ES Tables p. 23 prints `dyne / cm2 - s` for poise; a poise is $\text{dyne}\cdot\text{s/cm}^2 = 0.1\ \text{Pa}\cdot\text{s}$. Conversions p. 2 prints `1 Pa = 1 N/mm2` ($1\ \text{MPa} = 1\ \text{N/mm}^2$; $1\ \text{Pa} = 1\ \text{N/m}^2$) and p. 1 prints `1 lbf = 0.138255 N` ($1\ \text{poundal} = 0.138255\ \text{N}$; $1\ \text{lbf} = 4.448\ \text{N}$).
6. **Liquid vs. gas viscosity with temperature:** Raising temperature **decreases** viscosity in liquids (weaker cohesion) but **increases** viscosity in gases (faster molecular momentum exchange).
7. **Soap bubble vs. liquid droplet excess pressure:** A soap bubble has two surfaces ($\Delta P = 4\sigma/R$), whereas a droplet has one ($\Delta P = 2\sigma/R$).
8. **Radial vs. diametral gap in piston-cylinder shear:** The oil-film thickness in a concentric cylinder is $(D_c - D_p)/2$, not $D_c - D_p$.
9. **Missing $g$ in Capote's isothermal atmosphere formula:** Capote p. 460 prints $P_2 = P_1 e^{-h/(RT)}$, omitting $g$; dimensional consistency requires $e^{-gh/(RT)}$ when $R$ is in $\text{J}/(\text{kg}\cdot\text{K})$.
10. **Capote p. 467 Bernoulli misprint (`/3 P`):** The printed Bernoulli box replaces $P_1/\gamma$ and $P_2/\gamma$ with $\frac{P_1}{3} P_1$ and $\frac{P_2}{3} P_2$; the legend below the box correctly reads $P/\gamma$.
11. **Gauge vs. absolute pressure and vapor pressure in barometers:** Volatile barometric liquids (e.g., alcohol) require subtracting $P_v$ in $P_{\text{atm}} = \gamma h + P_v$; neglecting $P_v$ overpredicts atmospheric pressure or underpredicts column height.
12. **Poiseuille $r^4$ sensitivity and laminar limit:** Never use Poiseuille's Law for turbulent flow ($Re > 4000$), and remember that halving pipe radius multiplies $\Delta P$ by $16$ at fixed $Q$.
13. **Mislabeled diagrams and names in Capote pp. 468–470:** Capote prints *Marcy-Weisbach* for *Darcy-Weisbach*, *Manny-Chezy* for *Manning-Chezy*, and labels a parallel-pipe network (`G`) as *PIPES IN SERIES*.

---

## Appendix C. Source index

**Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 16 Fluid Mechanics (pp. 454–474)**

| Pages | Content | Placed in |
|---|---|---|
| 454–455 | Fluid mechanics branches, fluid definition, ideal fluid, gases vs. liquids, specific weight, mass | §1.1, §1.2; footnote `english-specific-weight` |
| 456–457 | Density ($\rho = m/g$ misprint), specific gravity, specific volume, dynamic & kinematic viscosity ($dV/dt$ misprint) | §1.2, §1.5; footnotes `capote-density-typo`, `capote-viscosity-typo` |
| 458–459 | Surface tension (wire film, bubble, droplet), capillarity, vapor pressure, pressure $P=F/A$, Pascal's Law | §1.4, §2.1, §2.3; footnote `capote-capillarity-typo` |
| 460–462 | Hydrostatic depth law, isothermal gas variation, atmospheric/gauge/absolute pressure, pressure head, manometers | §2.1, §2.2, §2.4; footnotes `capote-isothermal-g`, `capote-atm-kgcm2` |
| 463–465 | Hydrostatic force on plane surfaces; curved surfaces (bridged); Archimedes' principle and buoyancy | §2.5, §3.1, §3.2; curved surfaces deferred to [[P2B.1 Fluid Statics, Flow and Pipe Losses]] |
| 466–468 | Continuity equation, Bernoulli's equation (`/3 P` misprint), flow regimes, Reynolds number, Hagen-Poiseuille head loss | §4.1, §4.2, §5.1, §5.2; footnotes `capote-continuity-legend`, `capote-bernoulli-typo`, `capote-pipe-typos` |
| 469–470 | Manning-Chezy, Hazen-Williams, minor losses, pipes in series and parallel | §5.2 (bridge to [[P2B.1 Fluid Statics, Flow and Pipe Losses]]); footnote `capote-pipe-typos` |
| 471–474 | Steady/unsteady orifice flow (Torricelli), weirs, jet force on fixed objects | §4.3 (steady Torricelli); unsteady orifices, weirs, and jets deferred to [[P2B.1 Fluid Statics, Flow and Pipe Losses]] |

**Lesson 14 Physics Reviewer Deck (selected slides)**

| Slides | Content | Placed in |
|---|---|---|
| 11, 132 | Pascal's principle | §2.3 |
| 12 | Reciprocal of bulk modulus (compressibility) | §1.3 |
| 17, 30, 134 | Bernoulli's theorem (with `Torrecellos's theorem` distractor) | §4.2; footnote `lesson14-torricelli` |
| 18, 160 | Surface tension (faucet drops, minimum surface area) | §1.4 |
| 19, 161 | Viscosity temperature dependence and internal friction | §1.5 |
| 36, 157, 159 | Buoyant force, Archimedes' principle, floating specific gravity | §3.1, §3.2 |
| 41–47 | Density, specific gravity of water and mercury, water density distractor | §1.2; footnote `lesson14-water-density` |
| 52–57 | Standard atmospheric pressure, gauge/absolute pressure, barometer | §2.2 |
| 158 | Hydrostatic force on plane area (`Square of ate are` distractor) | §2.5; footnote `lesson14-hydrostatic-area` |

**ES Mechanical Engineering Review Conversion & Constants Tables & Engineering Conversion Tables**

| Source & Pages | Content | Placed in |
|---|---|---|
| ES Tables pp. 12, 17, 22–23 | Atmospheric equivalents, fluid densities/SG, $g$, viscosity units (poise, stoke, reyn) | §1.2, §1.5, §2.2, Appendix A; footnotes `english-specific-weight`, `es-poise-typo` |
| Conversions pp. 1–2 | Force, pressure, volume, and viscosity conversion factors | §1.5, §2.2, Appendix A; footnote `conversions-typos` |

---

[^capote-density-typo]: Capote & Mandawe (p. 456) define density in words as "mass per unit volume of a substance" but print $\rho = m/g$ in the shaded formula box (with $g = 9.81\ \text{m/s}^2$ in the legend). Density is $\rho = m/V$.

[^english-specific-weight]: Capote & Mandawe (p. 456) and ES Tables (p. 17) write $\rho_{\text{water}} = 62.4\ \text{lb}_m/\text{ft}^3$ alongside $\gamma_{\text{water}} = 62.4\ \text{lb}_f/\text{ft}^3$. In the English Engineering system, $\gamma = \rho g / g_c$; at standard sea-level gravity ($g = 32.174\ \text{ft/s}^2$), $g/g_c = 1\ \text{lb}_f/\text{lb}_m$; the numerical values match on Earth while the units remain distinct. With slug mass units ($\rho = 1.94\ \text{slug/ft}^3$), $\gamma = \rho g$ directly.

[^lesson14-water-density]: Lesson 14 (slide 46) asks which value is *not* a density of water among $1000\ \text{kg/m}^3$, $9.81\ \text{kN/m}^3$, $1\ \text{g/cm}^3$, and $64.2\ \text{lb/ft}^3$. Both $64.2\ \text{lb/ft}^3$ (a transposition of $62.4\ \text{lb}_m/\text{ft}^3$) and $9.81\ \text{kN/m}^3$ (specific weight, not mass density) fail the strict physics definition of mass density, though $64.2\ \text{lb/ft}^3$ is the intended key in the deck.

[^capote-capillarity-typo]: Capote & Mandawe (p. 458, Note 2) print "The will be depressed if cohesion is prevalent," omitting the word *liquid* after *The*.

[^capote-viscosity-typo]: Capote & Mandawe (p. 457) print $\mu_d = S_s/(dV/dt)$ and define $dV/dt$ as "velocity gradient." Shear rate in Newton's viscosity law is the spatial gradient $du/dy$ (or $dv/dy$), not a time derivative. Capote (p. 457) and ES Tables (p. 23) also denote dynamic and kinematic viscosity as $\mu_d$ and $\mu_k$, whereas standard physics and fluid-mechanics textbooks use $\mu$ and $\nu$.

[^es-poise-typo]: ES Tables (p. 23) prints `dyne / cm2 - s` for poise in the CGS row. By definition, $1\ \text{poise} = 1\ \text{dyne}\cdot\text{s/cm}^2 = 0.1\ \text{Pa}\cdot\text{s}$ (as printed in Conversions p. 2).

[^conversions-typos]: Conversions contains three printing errors: p. 1 prints `1 POUND (lb) = 0.138255 N` (that is $1\ \text{poundal}$; $1\ \text{lb}_f = 4.448\ \text{N}$); p. 2 prints `1 Pa = 1 N/mm2` ($1\ \text{Pa} = 1\ \text{N/m}^2$, while $1\ \text{MPa} = 1\ \text{N/mm}^2$); and p. 2 rounds $1\ \text{lb}_f\cdot\text{s/ft}^2 = 478.7\ \text{poise}$ against the exact $478.80\ \text{poise}$ (from $4.44822\ \text{N}/(0.3048\ \text{m})^2 \times 10$).

[^capote-isothermal-g]: Capote & Mandawe (p. 460) print $P_2 = P_1 e^{-h/(RT)}$ for isothermal gas variation with elevation. When $R$ is the specific gas constant in $\text{J}/(\text{kg}\cdot\text{K})$, the exponent requires $g$ in the numerator ($-gh/(RT)$) to remain dimensionless.

[^capote-atm-kgcm2]: Capote & Mandawe (p. 461) print $P_{\text{atm}} = 1.032\ \text{kg/cm}^2$. Dividing $101.325\ \text{kPa}$ by $98.0665\ \text{kPa}/(\text{kg}_f/\text{cm}^2)$ gives $1.0332\ \text{kg}_f/\text{cm}^2$ (matching ES Tables p. 12).

[^lesson14-hydrostatic-area]: Lesson 14 (slide 158) prints option C as `Square of ate are` (for "Square of the area"). Physically, hydrostatic force $F = \gamma h_c A$ is directly proportional to fluid density (specific weight $\gamma = \rho g$), centroid pressure head $h_c$, and area $A$ (linear in area $A$).

[^capote-continuity-legend]: Capote & Mandawe (p. 466) list $\rho$ and $m$ in the continuity legend even though only $Q_1 = Q_2$ and $A_1 V_1 = A_2 V_2$ appear in the formula boxes (from $\dot{m} = \rho A V$).

[^capote-bernoulli-typo]: Capote & Mandawe (p. 467) misprint the pressure-head terms in Bernoulli's equation as $\frac{P_1}{3} P_1$ and $\frac{P_2}{3} P_2$, while the legend directly beneath correctly defines $P/\gamma = \text{pressure head}$.

[^lesson14-torricelli]: Lesson 14 (slide 17) spells Torricelli's theorem as `Torrecellos's theorem` in distractor B while testing Bernoulli's theorem (sum of pressure, elevation, and velocity heads).

[^capote-pipe-typos]: Capote & Mandawe misprint *Darcy-Weisbach* as `Marcy-Weisbach` (p. 468), *Manning-Chezy* as `Manny-Chezy` (p. 469), and label the parallel-pipe network (`G`) as `PIPES IN SERIES` (p. 470). On p. 473 (outside Physics 1 scope), the theoretical weir discharge box places $L$ inside $\sqrt{2gL}$ instead of $\frac{2}{3}L\sqrt{2g}$.
