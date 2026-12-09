---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: "Renewable Energy and Energy Management"
topic: "Wind energy engineering"
subtopic:
  - "Wind resource, Betz limit & turbines"
  - "Wind Resource Assessment"
  - "Aerodynamics & Turbines"
semester: "3rd Year - 2nd Semester"
board-subject: PIPE
status: unread
concepts:
  - Atmospheric boundary layer, pressure-gradient and Coriolis wind drivers, and Philippine monsoon regimes
  - Air density correction for site elevation and ambient temperature (ISA hydrostatic model)
  - Vertical wind shear: Hellmann Power Law and Logarithmic Law profiles
  - Wind roses, turbulence intensity, and IEC 61400-1 wind turbine design classes (including Class T)
  - Weibull and Rayleigh wind speed distributions and the Energy Pattern Factor (Ke)
  - One-dimensional actuator disk momentum theory, axial induction factor, and the Betz limit (Cp,max = 16/27)
  - Rotor thrust coefficient, wake rotation, and Glauert aerodynamic efficiency limit
  - Tip-speed ratio, local speed ratio, and Blade Element Momentum (BEM) velocity triangle
  - Lift-to-drag ratio, blade twist, solidity, and Cp-lambda performance curves across rotor types
  - HAWT vs. VAWT architectures, cut-in/rated/cut-out power curve regions, and active pitch vs. passive stall control
  - Geared (DFIG) vs. direct-drive (PMSG) drivetrains and power-electronic conversion
  - Binned Annual Energy Production (AEP), capacity factor, equivalent full-load hours, and LCOE linkage
  - Jensen (Park) linear wake model, array spacing rules, onshore vs. offshore wake recovery, and net AEP loss waterfall
sources:
  - "Manwell, McGowan & Rogers, Wind Energy Explained: Theory, Design and Application (2nd ed.), Ch. 2, Ch. 3, Ch. 5, Ch. 7, Ch. 8"
  - "Burton, Jenkins, Sharpe & Bossanyi, Wind Energy Handbook (2nd ed.), Ch. 2, Ch. 3, Ch. 5, Ch. 8"
  - "Masters, Renewable and Efficient Electric Power Systems (2nd ed.), Ch. 6 (Wind Power Systems)"
  - "IEC 61400-1 (4th ed., 2019): Wind energy generation systems - Part 1: Design requirements"
  - "DOE / World Bank Group (2022), Offshore Wind Roadmap for the Philippines; NREL Philippine Wind Energy Resource Atlas"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 13 (p. 566); Agulan, ME 414 Lesson 9.0 (slides 40-59)"
tags:
  - wind-energy-engineering
  - renewable-energy-and-energy-management
  - betz-limit
  - weibull-distribution
  - wind-shear
  - blade-element-momentum
  - wake-losses
  - reading-pack
needs:
  - "[[Energy resources & Philippine framework]]"
  - "[[External Flow, Boundary Layers, Drag and Lift]]"
---

# Wind energy engineering

> [!abstract] Overview
> - **Section 1** covers wind resource assessment inside the atmospheric boundary layer: pressure-gradient and monsoon wind drivers, Philippine wind corridors, altitude and temperature air-density corrections, Hellmann Power Law and Logarithmic Law wind shear profiles, wind roses, turbulence intensity, and IEC 61400-1 turbine classes (Worked Example 1).
> - **Section 2** models fluctuating wind speeds using the Weibull and Rayleigh probability distributions, explaining why cubing the mean wind speed underpredicts energy flux and deriving the Energy Pattern Factor $K_e$ (Worked Example 2).
> - **Section 3** derives one-dimensional actuator disk momentum theory, axial induction factor $a$, rotor thrust coefficient $C_T$, the Betz limit ($C_{p,\max} = 16/27 \approx 59.3\%$), and wake-rotation penalties under Glauert's limit (Worked Example 3).
> - **Section 4** links airfoil lift and drag to rotor torque through Blade Element Momentum (BEM) theory, tip-speed ratio $\lambda$, blade twist geometry, solidity, and $C_p$-$\lambda$ performance maps across HAWT and VAWT rotors (Worked Example 4).
> - **Section 5** examines turbine architectures, power curve regions (cut-in, MPPT, rated, cut-out), active pitch versus passive stall regulation, geared DFIG versus direct-drive PMSG drivetrains, and binned Annual Energy Production (AEP) linked to capacity factor and LCOE (Worked Example 5).
> - **Section 6** analyzes wind farm layout, the Jensen linear wake model, array efficiency, net AEP loss waterfalls, and onshore versus offshore wind engineering in the Philippine context (Worked Example 6).
> - **Section 7, Solving Guide, and Appendices** provide seven folded self-checks, a 3-minute board solving guide, a consolidated formula sheet, twelve board traps, and the source index. Introductory wind turbine part lists and water-pumping windmill problems live in [[Non-conventional and Nuclear Power Plants]].

**Sources.** Primary engineering theory follows J. F. Manwell, J. G. McGowan, and A. L. Rogers, *Wind Energy Explained* (2nd ed., Wiley, cited as *Manwell 2e*); T. Burton, N. Jenkins, D. Sharpe, and E. Bossanyi, *Wind Energy Handbook* (2nd ed., Wiley, cited as *Burton 2e*); and G. M. Masters, *Renewable and Efficient Electric Power Systems* (2nd ed., Wiley, Ch. 6, cited as *Masters 2e*). Design classes follow *IEC 61400-1* (4th ed., 2019). Philippine resource context draws on the *NREL Philippine Wind Energy Resource Atlas* and the *DOE / World Bank Offshore Wind Roadmap for the Philippines* (2022). Board-level definitions and water-pumping windmill conventions link to Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer* (Ch. 13, p. 566) and Engr. Anthony Vic C. Agulan, *ME 414 Lesson 9.0* (slides 40 to 59).

**How to read this pack.** Sections 1 and 2 build the meteorological and statistical inputs (air density, hub-height wind speed, and wind speed probability) that determine how much kinetic energy reaches a site. Sections 3 and 4 develop the fluid mechanics of extraction: actuator disk momentum theory gives the global ceiling (Betz limit), and blade element theory shows how twisted airfoils capture torque locally. Sections 5 and 6 move to machine-level control, electrical drivetrains, annual energy yield, and multi-turbine wake interference. Every worked example builds on the preceding section, and the Solving Guide after Section 7 condenses the five recurring exam calculations.

**Assumed background.** Energy accounting, capacity factor ($\text{CF}$), equivalent full-load hours ($\text{EFLH}$), Capital Recovery Factor ($\text{CRF}$), Levelized Cost of Energy ($\text{LCOE}$), and RA 9513 market mechanisms from [[Energy resources & Philippine framework]]; boundary layers, drag and lift coefficients ($C_D$, $C_L$), airfoil geometry (chord $c$, angle of attack $\alpha$, stall), and standard air density ($\rho = 1.225\ \text{kg/m}^3$ at sea level, $15{}^\circ\text{C}$) from [[External Flow, Boundary Layers, Drag and Lift]]. Plant-level turbine parts and basic windmill efficiency live in [[Non-conventional and Nuclear Power Plants]].

---

## 1. Wind resource assessment and the atmospheric boundary layer

A utility wind turbine does not sit in a uniform wind tunnel. Its rotor sweeps a vertical disk 90 to 150 m across inside the lowest 200 m of the **atmospheric boundary layer (ABL)**, where surface friction slows the air near the ground and generates turbulent eddies. Because available wind power scales with the cube of wind speed ($P \propto V^3$), a $10\%$ error in estimating hub-height wind speed translates into roughly a $33\%$ error in predicted energy yield. Resource assessment therefore starts with three physical inputs: site wind climatology, local air density, and vertical wind shear *(Manwell 2e, Ch. 2; Masters 2e, Ch. 6)*.

### 1.1 Global drivers and Philippine wind corridors

Uneven solar heating between the equator and the poles creates large-scale horizontal pressure gradients. Air accelerates from high pressure toward low pressure under the **pressure-gradient force**, while Earth's rotation deflects moving air to the right in the Northern Hemisphere and to the left in the Southern Hemisphere via the **Coriolis force**. Above the atmospheric boundary layer (roughly 1 km altitude), these two forces balance to produce the frictionless **geostrophic wind** flowing parallel to isobars. Near the ground, surface drag slows the wind, weakens the Coriolis deflection, and turns the wind vector slightly toward low pressure *(Manwell 2e, Sec. 2.2)*.

In the Philippines, two synoptic monsoon systems govern utility wind siting *(NREL Philippine Wind Atlas; DOE)*:

- **Northeast monsoon (Amihan, November to April):** Cool, steady continental air flowing from the Siberian high-pressure cell across the Luzon Strait and South China Sea. Amihan delivers the highest sustained wind power densities in northern Luzon (Ilocos Norte: Bangui, Burgos, Caparispisan, Pagudpud), coastal Rizal (Pililla), and the northern Visayas.
- **Southwest monsoon (Habagat, June to October):** Warm, moist maritime flow from the Indian Ocean and West Philippine Sea, bringing strong winds to western exposures (Guimaras: San Lorenzo; Aklan: Nabas; Mindoro) along with tropical cyclone (typhoon) gusts that dictate structural survival ratings.

> [!tip] Quick fact
> - Wind is indirect solar energy driven by differential heating, pressure gradients, and Coriolis deflection.
> - In the Philippines, **Amihan** (NE monsoon, Nov to Apr) drives peak seasonal wind generation in Ilocos Norte and Rizal, whereas **Habagat** (SW monsoon, Jun to Oct) and typhoons govern extreme-gust structural design.

### 1.2 Air density correction for altitude and temperature

Standard wind turbine power curves are rated at **ISO / IEC sea-level standard air**: $P_0 = 101.325\ \text{kPa}$, $T_0 = 15{}^\circ\text{C} = 288.15\ \text{K}$, and $\rho_0 = 1.225\ \text{kg/m}^3$ ([[External Flow, Boundary Layers, Drag and Lift]] also notes $1.2\ \text{kg/m}^3$ near $20{}^\circ\text{C}$). On a warm Philippine mountain ridge at 600 m elevation and $26{}^\circ\text{C}$, the air is both thinner and warmer than standard sea-level air. Because kinetic power is directly proportional to $\rho$, ignoring site air density overpredicts turbine output by $8\%$ to $15\%$ *(Masters 2e, Sec. 6.4; Manwell 2e, Sec. 2.2)*.

> [!info] Site air density and ISA altitude correction
> Dry air density follows the ideal gas law with specific gas constant $R_{\text{air}} = 287.05\ \text{J/(kg}\cdot\text{K)}$:
>
> Formula: $\rho = \dfrac{P}{R_{\text{air}} T}$
>
> When site barometric pressure $P$ is not measured directly, the **International Standard Atmosphere (ISA)** troposphere relation estimates $P$ at elevation $z_{\text{elev}}$ (in meters) using sea-level temperature $T_0 = 288.15\ \text{K}$, lapse rate $L = 0.0065\ \text{K/m}$, and $g = 9.80665\ \text{m/s}^2$:
>
> Formula: $P(z_{\text{elev}}) = P_0 \left(1 - \dfrac{L \, z_{\text{elev}}}{T_0}\right)^{\dfrac{g}{R_{\text{air}} L}} = 101{,}325 \left(1 - \dfrac{0.0065\,z_{\text{elev}}}{288.15}\right)^{5.2558}$
>
> Units: $P$ in $\text{Pa}$, $T$ in $\text{K}$ ($T = t_{{}^\circ\text{C}} + 273.15$), $\rho$ in $\text{kg/m}^3$, $z_{\text{elev}}$ in $\text{m}$.
>
> *(Masters 2e, Sec. 6.4; Burton 2e, Sec. 2.2)*

At high tropical humidity ($80\%$ to $90\%$ RH at $30{}^\circ\text{C}$), water vapor ($M = 18.02\ \text{kg/kmol}$) displaces heavier dry air ($M = 28.97\ \text{kg/kmol}$) and lowers $\rho$ by an additional $1.0\%$ to $1.5\%$ relative to dry air at the same $P$ and $T$. Most preliminary board and site estimates use dry-air $\rho = P / (R_{\text{air}} T)$ unless dew-point or vapor-pressure data are given *(Manwell 2e, Sec. 2.2)*.

### 1.3 Vertical wind shear: Power Law and Logarithmic Law

Surface roughness (trees, buildings, hills, and ocean waves) retards air motion near the ground through viscous and turbulent shear stress, identical in physical origin to the turbulent boundary layer over a flat plate in [[External Flow, Boundary Layers, Drag and Lift]]. Meteorological masts often measure wind speed at a lower reference height $z_{\text{ref}}$ (commonly 10 m, 40 m, or 60 m), while modern utility hubs sit at 80 m to 140 m. Two models extrapolate wind speed from $z_{\text{ref}}$ to hub height $z$ *(Manwell 2e, Sec. 2.4.4; Masters 2e, Sec. 6.5)*.

> [!info] Hellmann Power Law and Logarithmic Law wind shear profiles
> **Hellmann Power Law** (empirical engineering correlation):
>
> Formula: $\dfrac{V(z)}{V(z_{\text{ref}})} = \left(\dfrac{z}{z_{\text{ref}}}\right)^{\alpha}$
>
> where $\alpha$ is the **wind shear (Hellmann friction) exponent** (dimensionless).
>
> **Logarithmic Law** (derived from Prandtl mixing-length boundary-layer theory under neutral atmospheric stability):
>
> Formula: $\dfrac{V(z)}{V(z_{\text{ref}})} = \dfrac{\ln(z / z_0)}{\ln(z_{\text{ref}} / z_0)}$
>
> where $z_0$ is the **aerodynamic surface roughness length** ($\text{m}$), the theoretical height above ground where mean wind speed extrapolates to zero.
>
> Units: $z, z_{\text{ref}}, z_0$ in $\text{m}$; $V$ in $\text{m/s}$; $\alpha$ dimensionless.
>
> *(Manwell 2e, Sec. 2.4.4; Masters 2e, Sec. 6.5)*

| Terrain description | Typical shear exponent $\alpha$ | Roughness length $z_0$ (m) | Roughness class (WAsP) |
|---|---|---|---|
| Calm open sea / offshore water | $0.10$ | $0.0002$ | 0 |
| Flat coastal sand, runways, mowed grass | $0.12\text{--}0.14$ | $0.005\text{--}0.03$ | 0.5 to 1.0 |
| Open farmland, low crops, scattered hedges | $0.14\text{--}0.16$ | $0.03\text{--}0.05$ | 1.0 to 1.5 |
| Agricultural land with scattered trees/houses | $0.18\text{--}0.20$ | $0.10\text{--}0.25$ | 2.0 to 2.5 |
| Forests, dense orchards, suburban towns | $0.25\text{--}0.30$ | $0.40\text{--}1.00$ | 3.0 to 3.5 |
| Dense urban centers with tall buildings | $0.35\text{--}0.40$ | $1.50\text{--}3.00$ | 4.0 |

*Table 1.1: Standard terrain roughness parameters for Power-Law and Log-Law extrapolation (Masters 2e, Table 6.3; Manwell 2e, Table 2.2).*

Notice the **1/7th power law** ($\alpha = 1/7 \approx 0.143$) used as a standard textbook default for open flat terrain when no site shear measurement is provided. Because power density scales as $V^3$, raising hub height from $z_{\text{ref}}$ to $z$ multiplies available wind power density by:

$$\frac{P(z)/A}{P(z_{\text{ref}})/A} = \left(\frac{V(z)}{V(z_{\text{ref}})}\right)^3 = \left(\frac{z}{z_{\text{ref}}}\right)^{3\alpha}$$

![[re-wind-01-wind-shear-profiles.webp|540]]
*Vertical wind speed profile $V(z)$ and cubic wind power density multiplier $(V(z)/V_{10})^3$ from 10 m to 140 m across offshore, open grassland, and forested terrain, comparing Hellmann Power Law and Logarithmic Law profiles (computed from Masters 2e, Sec. 6.5).*

> [!tip] Quick fact
> - Default open-terrain shear exponent: **$\alpha = 1/7 \approx 0.143$** (one-seventh power law).
> - Raising a hub from $z_1$ to $z_2$ multiplies wind speed by $(z_2/z_1)^\alpha$ and wind power density by **$(z_2/z_1)^{3\alpha}$**.
> - Offshore water has very low roughness ($z_0 \approx 0.0002\ \text{m}$, $\alpha \approx 0.10$), so winds blow faster and with less vertical shear near the surface than over land.

### 1.4 Wind roses and IEC 61400-1 design classes

Mean speed alone does not suffice for turbine placement. Site engineers plot a **wind rose**, a polar histogram showing the frequency of wind occurrence (and optionally the share of total wind energy) across 12 or 16 compass sectors. A narrow, directional wind rose (such as a coastal Amihan pass) lets developers pack rows closer perpendicular to the prevailing wind while leaving wider downwind gaps to limit wake losses *(Manwell 2e, Sec. 2.6)*.

Rapid wind speed fluctuations over a 10-minute averaging window cause cyclic fatigue loads on blades, main bearings, and gearboxes. These fluctuations are quantified by **turbulence intensity ($I$)**:

$$I = \frac{\sigma_V}{\bar{V}}$$

where $\sigma_V$ is the standard deviation of wind speed over a 10-minute interval and $\bar{V}$ is the 10-minute mean wind speed. Smooth offshore sites exhibit $I \approx 0.06$ to $0.10$; complex hilly onshore terrain can exceed $I = 0.16$ to $0.20$ *(IEC 61400-1; Burton 2e, Sec. 2.6)*.

| IEC 61400-1 Wind Class | Reference 10-min 50-yr gust $V_{\text{ref}}$ (m/s) | Annual average hub speed $V_{\text{ave}} = 0.2 V_{\text{ref}}$ (m/s) | Typical site application |
|---|---|---|---|
| **Class I (High wind)** | $50.0$ | $10.0$ | Exposed coastal ridges, severe offshore sites |
| **Class II (Medium wind)** | $42.5$ | $8.5$ | Good onshore corridors (e.g., Ilocos Norte, Guimaras) |
| **Class III (Low wind)** | $37.5$ | $7.5$ | Inland moderate-wind sites using larger rotors per MW |
| **Class T (Tropical cyclone)** | $57.0$ | (Site-specific) | Typhoon-prone regions (Philippines, Japan, Taiwan) |

*Table 1.2: IEC 61400-1 (4th ed., 2019) wind turbine design classes. Each wind class is paired with a turbulence subclass: A+ ($I_{\text{ref}} = 0.18$), A ($0.16$, high), B ($0.14$, medium), or C ($0.12$, low).*

> [!example] Worked Example 1. Air density correction and hub-height wind shear extrapolation
> A proposed wind site on a Philippine highland ridge sits at elevation $z_{\text{elev}} = 600\ \text{m}$ with a mean ambient temperature of $26{}^\circ\text{C}$. A 10 m reference anemometer records a mean wind speed of $V_1 = 5.8\ \text{m/s}$ over open grassland with low shrubs ($\alpha = 0.16$, $z_0 = 0.05\ \text{m}$).
> 1. Calculate the site air density $\rho_{\text{site}}$ using the ISA pressure relation and compare it with standard sea-level air ($\rho_0 = 1.225\ \text{kg/m}^3$).
> 2. Estimate the hub-height wind speed at $z_2 = 80\ \text{m}$ using both the Hellmann Power Law and the Logarithmic Law.
> 3. Compute the wind power density ($\text{W/m}^2$) at 10 m and at 80 m (using the Power Law speed and $\rho_{\text{site}}$), and find the percentage overestimation if sea-level $\rho_0$ were used by mistake.
>
> **Basis:** Dry ideal gas ($R_{\text{air}} = 287.05\ \text{J/(kg}\cdot\text{K)}$); ISA troposphere ($P_0 = 101{,}325\ \text{Pa}$, $T_0 = 288.15\ \text{K}$, $L = 0.0065\ \text{K/m}$, $g = 9.80665\ \text{m/s}^2$).
>
> **Step 1. Site barometric pressure and air density**
> $$P_{\text{site}} = 101{,}325 \left(1 - \frac{0.0065 \times 600\ \text{m}}{288.15\ \text{K}}\right)^{5.2558} = 101{,}325 (0.986465)^{5.2558} = 94{,}321.6\ \text{Pa} = 94.32\ \text{kPa}$$
>
> $$T_{\text{site}} = 26 + 273.15 = 299.15\ \text{K}$$
>
> $$\rho_{\text{site}} = \frac{P_{\text{site}}}{R_{\text{air}} T_{\text{site}}} = \frac{94{,}321.6\ \text{Pa}}{287.05\ \text{J/(kg}\cdot\text{K)} \times 299.15\ \text{K}} = 1.0984\ \text{kg/m}^3$$
>
> $$\text{Change vs. standard air} = \frac{1.0984 - 1.225}{1.225} \times 100\% = -10.33\%$$
>
> **Step 2. Hub-height wind speed at 80 m (Power Law vs. Log Law)**
> $$V_{2,\text{power}} = V_1 \left(\frac{z_2}{z_1}\right)^\alpha = (5.8\ \text{m/s}) \left(\frac{80\ \text{m}}{10\ \text{m}}\right)^{0.16} = 5.8 \times 8^{0.16} = 5.8 \times 1.3947 = 8.090\ \text{m/s}$$
>
> $$V_{2,\text{log}} = V_1 \frac{\ln(z_2 / z_0)}{\ln(z_1 / z_0)} = (5.8\ \text{m/s}) \frac{\ln(80 / 0.05)}{\ln(10 / 0.05)} = 5.8 \times \frac{\ln(1600)}{\ln(200)} = 5.8 \times \frac{7.3778}{5.2983} = 8.076\ \text{m/s}$$
>
> **Step 3. Wind power density at 10 m and 80 m, and density error**
> $$\text{WPD}_{10} = \frac{1}{2} \rho_{\text{site}} V_1^3 = \frac{1}{2}(1.0984\ \text{kg/m}^3)(5.8\ \text{m/s})^3 = 107.16\ \text{W/m}^2$$
>
> $$\text{WPD}_{80,\text{site}} = \frac{1}{2} \rho_{\text{site}} V_{2,\text{power}}^3 = \frac{1}{2}(1.0984\ \text{kg/m}^3)(8.090\ \text{m/s})^3 = 290.74\ \text{W/m}^2$$
>
> $$\text{Power gain ratio} = \frac{290.74}{107.16} = \left(\frac{8.090}{5.8}\right)^3 = 2.713\times$$
>
> $$\text{WPD}_{80,\text{std}} = \frac{1}{2}(1.225\ \text{kg/m}^3)(8.090\ \text{m/s})^3 = 324.24\ \text{W/m}^2$$
>
> $$\text{Overestimation using }\rho_0 = \frac{324.24 - 290.74}{290.74} \times 100\% = +11.52\%$$
>
> > [!success] Answer
> > 1. $\rho_{\text{site}} = 1.098\ \text{kg/m}^3$ ($10.3\%$ thinner than standard sea-level air).
> > 2. $V_{80} = 8.09\ \text{m/s}$ (Power Law) and $8.08\ \text{m/s}$ (Log Law), agreeing within $0.2\%$.
> > 3. $\text{WPD}_{10} = 107.2\ \text{W/m}^2$ and $\text{WPD}_{80} = 290.7\ \text{W/m}^2$ (a $2.71\times$ gain from tower height). Using sea-level $\rho_0$ overestimates available wind power by **$11.5\%$**.

---

## 2. Statistical wind speed modeling: Weibull and Rayleigh distributions

Suppose two sites both have an annual mean wind speed of $\bar{V} = 8.0\ \text{m/s}$. Site A blows at a steady $8.0\ \text{m/s}$ for all $8{,}760$ hours. Site B blows at $4.0\ \text{m/s}$ half the year and $12.0\ \text{m/s}$ the other half. Their mean speeds are identical, yet Site B's average cubed speed is $\frac{1}{2}(4^3 + 12^3) = 896\ \text{m}^3/\text{s}^3$, which is **$1.75\times$ larger** than Site A's $8^3 = 512\ \text{m}^3/\text{s}^3$.

Because $V^3$ is strictly convex, Jensen's inequality guarantees that the average of the cube always exceeds the cube of the average for any varying wind: $\overline{V^3} > \bar{V}^3$. Substituting the annual mean wind speed $\bar{V}$ into $\frac{1}{2}\rho A V^3$ therefore **severely underestimates** a site's true wind power density, often by nearly a factor of two *(Masters 2e, Sec. 6.6; Manwell 2e, Sec. 2.5)*.

### 2.1 The two-parameter Weibull distribution

Long-term anemometer histograms of hourly or 10-minute wind speeds are skewed to the right (bounded at $V = 0$, with a long high-speed tail). Across almost all global onshore and offshore sites, the **two-parameter Weibull probability density function (PDF)** fits measured wind speed data accurately *(Manwell 2e, Sec. 2.5.2; Masters 2e, Sec. 6.7)*.

> [!info] Weibull probability density and cumulative distribution functions
> For wind speed $V \ge 0$, with dimensionless **shape parameter $k > 0$** and **scale parameter $c > 0$** (in $\text{m/s}$):
>
> Formula: $f(V) = \left(\dfrac{k}{c}\right)\left(\dfrac{V}{c}\right)^{k-1} \exp\!\left[-\left(\dfrac{V}{c}\right)^k\right]$
>
> Cumulative probability that wind speed is at or below $V$:
>
> Formula: $F(V) = P(v \le V) = 1 - \exp\!\left[-\left(\dfrac{V}{c}\right)^k\right]$
>
> Exceedance probability that wind speed equals or exceeds $V$:
>
> Formula: $P(v \ge V) = 1 - F(V) = \exp\!\left[-\left(\dfrac{V}{c}\right)^k\right]$
>
> Units: $V, c$ in $\text{m/s}$; $k$ dimensionless; $f(V)$ in $(\text{m/s})^{-1}$; $F(V)$ dimensionless.
>
> *(Manwell 2e, Sec. 2.5.2; Masters 2e, Sec. 6.7)*

The two parameters have direct physical meanings:

- **Scale parameter $c$ ($\text{m/s}$)** stretches the distribution horizontally and tracks the site's average windiness; for typical $k \in [1.5, 3.0]$, $c$ is about $1.12\,\bar{V}$.
- **Shape parameter $k$** controls the width of the distribution. Low $k$ ($1.2$ to $1.6$) indicates gusty, highly variable winds with many calm hours and occasional strong gusts. High $k$ ($2.5$ to $3.5$) indicates steady trade or monsoon winds clustered tightly around $\bar{V}$.

Integrating $V f(V)$ and $V^3 f(V)$ from $0$ to $\infty$ yields closed-form expressions using the **Gamma function $\Gamma(x)$** *(Masters 2e, Sec. 6.7)*:

$$\bar{V} = c \, \Gamma\!\left(1 + \frac{1}{k}\right), \qquad \overline{V^3} = c^3 \, \Gamma\!\left(1 + \frac{3}{k}\right)$$

$$\text{Mean wind power density: } \frac{\bar{P}}{A} = \frac{1}{2}\rho \int_0^\infty V^3 f(V)\,dV = \frac{1}{2}\rho c^3 \, \Gamma\!\left(1 + \frac{3}{k}\right)$$

When only mean speed $\bar{V}$ and standard deviation $\sigma_V$ are known from a site summary, the **Justus empirical approximation** estimates $k$ accurately for $1 \le k \le 10$ *(Manwell 2e, Sec. 2.5.4)*:

$$k \approx \left(\frac{\sigma_V}{\bar{V}}\right)^{-1.086}$$

### 2.2 The Rayleigh distribution ($k = 2$) and the Energy Pattern Factor ($K_e$)

When only the annual mean wind speed $\bar{V}$ is known and no detailed histogram is available, wind engineers set **$k = 2$**. This special one-parameter case of the Weibull distribution is the **Rayleigh distribution** *(Masters 2e, Sec. 6.7; Burton 2e, Sec. 2.4)*.

Setting $k = 2$ uses $\Gamma(1.5) = \frac{\sqrt{\pi}}{2} \approx 0.88623$ and $\Gamma(2.5) = \frac{3\sqrt{\pi}}{4} \approx 1.32934$, which reduces the Weibull formulas to simple constants:

$$c = \frac{2}{\sqrt{\pi}}\bar{V} \approx 1.1284\,\bar{V}$$

$$f_{\text{Rayleigh}}(V) = \frac{\pi}{2}\frac{V}{\bar{V}^2}\exp\!\left[-\frac{\pi}{4}\left(\frac{V}{\bar{V}}\right)^2\right]$$

$$\left(\frac{\bar{P}}{A}\right)_{\text{Rayleigh}} = \frac{6}{\pi} \left(\frac{1}{2}\rho \bar{V}^3\right) = \frac{3}{\pi}\rho \bar{V}^3 \approx 1.9099 \left(\frac{1}{2}\rho \bar{V}^3\right)$$

> [!info] Energy Pattern Factor ($K_e$)
> The **Energy Pattern Factor** (also called the cube factor) is the ratio of the true mean wind power density to the power density calculated from the cube of the mean wind speed:
>
> Formula: $K_e = \dfrac{\overline{V^3}}{\bar{V}^3} = \dfrac{\Gamma(1 + 3/k)}{\left[\Gamma(1 + 1/k)\right]^3}$
>
> For a **Rayleigh distribution ($k = 2$)**, $K_e = \dfrac{6}{\pi} \approx 1.910$. Higher $k$ (steadier wind) lowers $K_e$ toward $1.0$; lower $k$ (gustier wind) raises $K_e$ above $2.0$.
>
> *(Manwell 2e, Sec. 2.5; Masters 2e, Sec. 6.6)*

![[re-wind-02-weibull-rayleigh-pdf.webp|540]]
*Weibull probability density $f(V)$ and corresponding wind power density spectrum $\frac{1}{2}\rho V^3 f(V)$ at fixed mean speed $\bar{V} = 8.0\ \text{m/s}$ and $\rho = 1.18\ \text{kg/m}^3$. Peak energy flux occurs well above the mean speed (computed in Python from Masters 2e, Sec. 6.7).*

> [!tip] Quick fact
> - Never plug annual mean speed $\bar{V}$ into $\frac{1}{2}\rho A V^3$ to estimate annual average power: for a Rayleigh site ($k = 2$), true average wind power density is **$6/\pi \approx 1.91$ times** $\frac{1}{2}\rho \bar{V}^3$.
> - Operating hours per year between cut-in $V_{\text{ci}}$ and cut-out $V_{\text{co}}$ equal $8{,}760 \left[\exp(-(V_{\text{ci}}/c)^k) - \exp(-(V_{\text{co}}/c)^k)\right]$.

> [!example] Worked Example 2. Weibull and Rayleigh wind power density and operating hours
> A coastal wind site in Ilocos Norte has a hub-height annual mean wind speed $\bar{V} = 8.0\ \text{m/s}$ and site air density $\rho = 1.18\ \text{kg/m}^3$.
> 1. Compute the naive power density $\frac{1}{2}\rho \bar{V}^3$, then compute the Rayleigh ($k = 2$) scale parameter $c$, Energy Pattern Factor $K_e$, true mean wind power density, and expected annual operating hours between cut-in $V_{\text{ci}} = 3.5\ \text{m/s}$ and cut-out $V_{\text{co}} = 25.0\ \text{m/s}$.
> 2. Measured anemometer data later show a steadier monsoon distribution with $k = 2.4$ at the same $\bar{V} = 8.0\ \text{m/s}$ (given $\Gamma(1 + 1/2.4) = 0.88648$ and $\Gamma(1 + 3/2.4) = 1.13300$). Recompute $c$, $K_e$, true mean wind power density, and annual hours at or above rated speed $V_r = 12.0\ \text{m/s}$.
>
> **Basis:** Standard year $T = 8{,}760\ \text{h/yr}$; Weibull/Rayleigh wind speed models.
>
> **Step 1. Naive power density and Rayleigh ($k = 2$) model**
> $$\text{WPD}_{\text{naive}} = \frac{1}{2}\rho \bar{V}^3 = \frac{1}{2}(1.18\ \text{kg/m}^3)(8.0\ \text{m/s})^3 = 302.08\ \text{W/m}^2$$
>
> $$c_{\text{Ray}} = \frac{2}{\sqrt{\pi}} \bar{V} = 1.12838 \times 8.0\ \text{m/s} = 9.027\ \text{m/s}$$
>
> $$K_{e,\text{Ray}} = \frac{6}{\pi} = 1.9099$$
>
> $$\text{WPD}_{\text{Ray}} = K_{e,\text{Ray}} \cdot \text{WPD}_{\text{naive}} = 1.9099 \times 302.08\ \text{W/m}^2 = 576.93\ \text{W/m}^2$$
>
> $$P(3.5 \le V \le 25.0) = \exp\!\left[-\left(\frac{3.5}{9.027}\right)^2\right] - \exp\!\left[-\left(\frac{25.0}{9.027}\right)^2\right] = 0.8604 - 0.00047 = 0.8600$$
>
> $$\text{Operating hours} = 0.8600 \times 8{,}760\ \text{h/yr} = 7{,}533\ \text{h/yr}$$
>
> **Step 2. Measured Weibull ($k = 2.4$) model**
> $$c_w = \frac{\bar{V}}{\Gamma(1 + 1/2.4)} = \frac{8.0\ \text{m/s}}{0.88648} = 9.024\ \text{m/s}$$
>
> $$K_{e,w} = \frac{\Gamma(1 + 3/2.4)}{\left[\Gamma(1 + 1/2.4)\right]^3} = \frac{1.13300}{(0.88648)^3} = \frac{1.13300}{0.69664} = 1.6264$$
>
> $$\text{WPD}_w = \frac{1}{2}\rho c_w^3 \,\Gamma(1 + 3/2.4) = \frac{1}{2}(1.18\ \text{kg/m}^3)(9.0244\ \text{m/s})^3(1.13300) = 491.30\ \text{W/m}^2$$
>
> $$P(V \ge 12.0) = \exp\!\left[-\left(\frac{12.0}{9.024}\right)^{2.4}\right] = \exp(-1.9818) = 0.1378$$
>
> $$\text{Hours at or above rated speed} = 0.1378 \times 8{,}760\ \text{h/yr} = 1{,}208\ \text{h/yr}$$
>
> > [!success] Answer
> > 1. Naive WPD $= 302.1\ \text{W/m}^2$; Rayleigh ($k=2$) gives $c = 9.03\ \text{m/s}$, $K_e = 1.910$, true WPD $= 576.9\ \text{W/m}^2$, and **$7{,}533\ \text{h/yr}$** in the operating band.
> > 2. Weibull ($k=2.4$) gives $c = 9.02\ \text{m/s}$, $K_e = 1.626$, true WPD $= 491.3\ \text{W/m}^2$ ($14.8\%$ lower than Rayleigh because steadier winds have a smaller high-speed tail), and **$1{,}208\ \text{h/yr}$** at or above $12\ \text{m/s}$.

---

## 3. Actuator disk theory and the Betz limit

Why can no wind turbine extract $100\%$ of the kinetic energy in the air passing through its rotor? Picture an open streamtube of air approaching a spinning rotor. To extract $100\%$ of its kinetic energy, the rotor would have to stop the air completely ($V_3 = 0$). If the air behind the rotor stopped, continuity ($\dot{m} = \rho A V$) would force the wake cross-section to expand without bound and block fresh upstream air from entering the rotor. Conversely, if the rotor does not slow the air at all ($V_3 = V_1$), mass flow is maximal but zero kinetic energy is removed. Maximum power extraction must lie at an intermediate slowdown *(Manwell 2e, Sec. 3.2; Masters 2e, Sec. 6.2)*.

### 3.1 One-dimensional axial momentum derivation

Albert Betz (1920), following earlier work by Lanchester and Joukowsky, modeled the rotor as an idealized, frictionless, porous **actuator disk** of swept area $A = \pi D^2 / 4$ inside an open control volume with four assumptions: steady incompressible flow ($\rho = \text{const}$), uniform velocity across each cross-section, zero wake rotation, and static pressure returning to ambient $p_\infty$ far upstream (station 1) and far downstream (station 3).

As air approaches the disk, it slows from $V_1$ to $V_2$ and the streamtube expands; by Bernoulli's equation upstream of the disk, static pressure rises from $p_\infty$ to $p_2^+$. Across the disk, the rotor extracts mechanical work, creating a sharp static pressure drop from $p_2^+$ to $p_2^-$ while velocity $V_2$ stays continuous across the thin disk. Downstream of the disk, pressure recovers back to $p_\infty$ as the wake slows further from $V_2$ to $V_3$ *(Manwell 2e, Sec. 3.2; Burton 2e, Sec. 3.2)*.

Apply Bernoulli's equation separately upstream (1 to $2^+$) and downstream ($2^-$ to 3), because work is extracted across the disk:

$$p_\infty + \frac{1}{2}\rho V_1^2 = p_2^+ + \frac{1}{2}\rho V_2^2, \qquad p_2^- + \frac{1}{2}\rho V_2^2 = p_\infty + \frac{1}{2}\rho V_3^2$$

Subtracting the second equation from the first gives the static pressure drop across the rotor disk:

$$p_2^+ - p_2^- = \frac{1}{2}\rho (V_1^2 - V_3^2)$$

The axial **thrust force $T$** exerted by the wind on the rotor disk equals both this pressure difference times disk area $A$ and the rate of axial momentum change of the air ($\dot{m} = \rho A V_2$):

$$T = A(p_2^+ - p_2^-) = \frac{1}{2}\rho A (V_1^2 - V_3^2) = \rho A V_2 (V_1 - V_3)$$

Equating the two expressions for $T$ and dividing by $\rho A (V_1 - V_3)$ proves that the **velocity at the rotor plane is the exact arithmetic average** of the upstream and far-wake velocities:

$$V_2 = \frac{V_1 + V_3}{2}$$

> [!info] Axial induction factor ($a$)
> The **axial induction factor** $a$ is the fractional drop in wind speed between the undisturbed free stream ($V_1$) and the rotor plane ($V_2$):
>
> Formula: $a = \dfrac{V_1 - V_2}{V_1} \implies V_2 = V_1(1 - a), \qquad V_3 = V_1(1 - 2a)$
>
> Notice that half of the total velocity reduction occurs upstream of the rotor and half occurs in the downstream wake. Simple momentum theory breaks down for $a > 0.5$ because $V_3$ would become negative (reversed turbulent wake state).
>
> *(Manwell 2e, Sec. 3.2; Burton 2e, Sec. 3.2)*

### 3.2 Power coefficient ($C_p$) and the Betz limit

The mechanical power extracted by the actuator disk equals thrust times velocity at the disk ($P = T V_2$, or equivalently the kinetic energy drop $\frac{1}{2}\dot{m}(V_1^2 - V_3^2)$):

$$P = \rho A V_2 (V_1 - V_3) V_2 = \rho A V_1^3 \cdot 2a(1 - a)^2 = \frac{1}{2}\rho A V_1^3 \left[4a(1 - a)^2\right]$$

Dividing extracted power $P$ by the undisturbed wind kinetic power $P_{\text{wind}} = \frac{1}{2}\rho A V_1^3$ defines the **rotor power coefficient $C_p$**, and normalizing thrust $T$ by dynamic force $\frac{1}{2}\rho A V_1^2$ defines the **thrust coefficient $C_T$**:

$$C_p = \frac{P}{\frac{1}{2}\rho A V_1^3} = 4a(1 - a)^2, \qquad C_T = \frac{T}{\frac{1}{2}\rho A V_1^2} = 4a(1 - a)$$

To maximize $C_p$, differentiate with respect to $a$ and set to zero:

$$\frac{dC_p}{da} = 4(1 - a)^2 - 8a(1 - a) = 4(1 - a)(1 - 3a) = 0 \implies a_{\text{opt}} = \frac{1}{3}$$

Substituting $a = 1/3$ into $V_2$, $V_3$, $C_p$, and $C_T$ establishes the **Betz limit**:

$$V_2 = \frac{2}{3}V_1, \qquad V_3 = \frac{1}{3}V_1, \qquad C_{p,\max} = 4\left(\frac{1}{3}\right)\left(\frac{2}{3}\right)^2 = \frac{16}{27} \approx 0.5926\ (59.3\%), \qquad C_T\!\left(\frac{1}{3}\right) = \frac{8}{9} \approx 0.889$$

![[re-wind-03-actuator-disk-betz.webp|560]]
*One-dimensional actuator disk streamtube showing velocity slowdown, static pressure discontinuity across the disk, and the resulting $C_p(a)$ and $C_T(a)$ curves peaking at $a = 1/3$ (drawn from Manwell 2e, Figs. 3.1 and 3.2).*

### 3.3 Wake rotation and real drivetrain losses

The Betz derivation ignores swirl in the wake. By Newton's third law, because the air exerts a driving torque on the rotor, the rotor exerts an equal and opposite reaction torque that spins the wake in the opposite direction. That rotational kinetic energy leaves the control volume unused and lowers the theoretical maximum $C_p$ below $16/27$ (**Glauert's limit**). Slow-running, high-torque rotors (low tip-speed ratio) impart heavy wake swirl and suffer large losses; fast-running modern rotors ($\lambda = 6$ to $8$) impart little torque per unit power, so their Glauert ceiling approaches $57\%$ to $58\%$ *(Manwell 2e, Sec. 3.3; Burton 2e, Sec. 3.3)*.

Accounting for aerodynamic profile drag, finite-blade tip losses, gearbox friction ($\eta_{\text{gb}} \approx 0.94$ to $0.97$, or $1.00$ for direct-drive), and generator/converter efficiency ($\eta_{\text{gen}} \approx 0.92$ to $0.96$), net electrical output is:

$$P_{\text{elec}} = \frac{1}{2}\rho A V_1^3 \, C_p \, \eta_{\text{gb}} \, \eta_{\text{gen}}$$

Modern utility 3-blade turbines achieve peak rotor $C_p \approx 0.45$ to $0.50$, yielding overall wind-to-wire efficiency of roughly $40\%$ to $45\%$ in Region II.

> [!tip] Quick fact
> - **Betz limit:** $C_{p,\max} = 16/27 \approx 59.3\%$, reached at $a = 1/3$ ($V_2 = \frac{2}{3}V_1$, $V_3 = \frac{1}{3}V_1$, $C_T = 8/9 \approx 0.889$).
> - The Betz limit is an aerodynamic ceiling on **rotor power extraction** (distinct from a thermodynamic Carnot limit).
> - Tower bending load is governed by axial thrust $T = C_T \frac{1}{2}\rho A V_1^2$, which scales as $V_1^2$ while power scales as $V_1^3$.

> [!example] Worked Example 3. Actuator disk analysis, Betz ceiling, and real turbine electrical output
> A horizontal-axis wind turbine with rotor diameter $D = 90\ \text{m}$ operates in standard sea-level air ($\rho = 1.225\ \text{kg/m}^3$) at an upstream wind speed $V_1 = 10.0\ \text{m/s}$.
> 1. Calculate the swept area $A$ and total available power in the wind $P_{\text{wind}}$.
> 2. At the ideal Betz operating point ($a = 1/3$), find the rotor-plane velocity $V_2$, far-wake velocity $V_3$, maximum extractable aerodynamic power $P_{\text{Betz}}$, and ideal axial thrust $T_{\text{Betz}}$.
> 3. Under actual operating conditions, the turbine runs at $C_p = 0.46$, axial induction $a = 0.25$, gearbox efficiency $\eta_{\text{gb}} = 96\%$, and generator-converter efficiency $\eta_{\text{gen}} = 95\%$. Find the shaft power, electrical output, overall efficiency, and actual axial thrust on the tower.
>
> **Basis:** Standard sea-level air ($\rho = 1.225\ \text{kg/m}^3$); 1D momentum thrust relation $C_T = 4a(1-a)$.
>
> **Step 1. Swept area and available wind power**
> $$A = \frac{\pi D^2}{4} = \frac{\pi (90\ \text{m})^2}{4} = 6{,}361.73\ \text{m}^2$$
>
> $$P_{\text{wind}} = \frac{1}{2}\rho A V_1^3 = \frac{1}{2}(1.225\ \text{kg/m}^3)(6{,}361.73\ \text{m}^2)(10.0\ \text{m/s})^3 = 3{,}896{,}557\ \text{W} = 3{,}896.6\ \text{kW} = 3.897\ \text{MW}$$
>
> **Step 2. Ideal Betz operating point ($a = 1/3$)**
> $$V_2 = V_1(1 - a) = (10.0\ \text{m/s})\left(1 - \frac{1}{3}\right) = 6.667\ \text{m/s}$$
>
> $$V_3 = V_1(1 - 2a) = (10.0\ \text{m/s})\left(1 - \frac{2}{3}\right) = 3.333\ \text{m/s}$$
>
> $$P_{\text{Betz}} = \frac{16}{27} P_{\text{wind}} = 0.59259 \times 3{,}896.56\ \text{kW} = 2{,}309.1\ \text{kW} = 2.309\ \text{MW}$$
>
> $$T_{\text{Betz}} = \frac{1}{2}\rho A V_1^2 C_{T,\text{Betz}} = \frac{1}{2}(1.225\ \text{kg/m}^3)(6{,}361.73\ \text{m}^2)(10.0\ \text{m/s})^2\left(\frac{8}{9}\right) = 346{,}361\ \text{N} = 346.4\ \text{kN}$$
>
> **Step 3. Real turbine shaft power, electrical output, and actual thrust**
> $$P_{\text{shaft}} = C_p P_{\text{wind}} = 0.46 \times 3{,}896.56\ \text{kW} = 1{,}792.4\ \text{kW}$$
>
> $$P_{\text{elec}} = P_{\text{shaft}} \eta_{\text{gb}} \eta_{\text{gen}} = (1{,}792.42\ \text{kW})(0.96)(0.95) = 1{,}634.7\ \text{kW} = 1.635\ \text{MW}$$
>
> $$\eta_{\text{overall}} = C_p \eta_{\text{gb}} \eta_{\text{gen}} = (0.46)(0.96)(0.95) = 0.4195\ (41.95\%)$$
>
> $$C_{T,\text{act}} = 4a(1 - a) = 4(0.25)(0.75) = 0.750$$
>
> $$T_{\text{act}} = \frac{1}{2}(1.225\ \text{kg/m}^3)(6{,}361.73\ \text{m}^2)(10.0\ \text{m/s})^2(0.750) = 292{,}242\ \text{N} = 292.2\ \text{kN}$$
>
> > [!success] Answer
> > 1. $A = 6{,}362\ \text{m}^2$, $P_{\text{wind}} = 3.897\ \text{MW}$.
> > 2. Betz optimum: $V_2 = 6.67\ \text{m/s}$, $V_3 = 3.33\ \text{m/s}$, $P_{\text{Betz}} = 2.309\ \text{MW}$, $T_{\text{Betz}} = 346.4\ \text{kN}$.
> > 3. Actual operation: $P_{\text{shaft}} = 1.792\ \text{MW}$, $P_{\text{elec}} = 1.635\ \text{MW}$ ($42.0\%$ overall efficiency), and $T_{\text{act}} = 292.2\ \text{kN}$.

---

## 4. Blade Element Momentum (BEM) theory and tip-speed ratio

Actuator disk theory treats the rotor as a black box and cannot tell an engineer how many blades to build, what airfoil section to select, or why wind turbine blades twist sharply from root to tip. To answer those questions, **Blade Element Momentum (BEM) theory** divides each blade into thin radial slices of width $dr$ and applies the airfoil lift and drag mechanics from [[External Flow, Boundary Layers, Drag and Lift]] to every slice, then matches the resulting forces to the momentum balance of the corresponding annular streamtube *(Manwell 2e, Sec. 3.5; Burton 2e, Sec. 3.5)*.

### 4.1 Tip-speed ratio ($\lambda$) and why blades twist

A rotating blade element at radius $r$ moves through the air at tangential speed $\omega r$, where $\omega = 2\pi N / 60$ is the rotor angular speed ($\text{rad/s}$) and $N$ is rotational speed ($\text{rpm}$). Near the hub ($r$ small), $\omega r$ is small and the incoming wind hits the blade nearly head-on. Near the tip ($r \approx R$), $\omega r$ is much faster than the wind itself, so the apparent wind strikes the blade at a very shallow angle relative to the rotor plane.

> [!info] Tip-speed ratio ($\lambda$) and local speed ratio ($\lambda_r$)
> The **tip-speed ratio** $\lambda$ (sometimes written $\text{TSR}$) is the ratio of the linear speed of the blade tip to the undisturbed upstream wind speed:
>
> Formula: $\lambda = \dfrac{\omega R}{V_1} = \dfrac{2\pi N R}{60\,V_1} = \dfrac{\pi D N}{60\,V_1}$
>
> At any intermediate radius $r$, the **local speed ratio** is:
>
> Formula: $\lambda_r = \dfrac{\omega r}{V_1} = \lambda \left(\dfrac{r}{R}\right)$
>
> Units: $\omega$ in $\text{rad/s}$, $R$ and $D$ in $\text{m}$, $N$ in $\text{rpm}$, $V_1$ in $\text{m/s}$; $\lambda$ and $\lambda_r$ are dimensionless.
>
> *(Manwell 2e, Sec. 3.3; Masters 2e, Sec. 6.3)*

If a blade had no twist, its outer tip would operate at a tiny or negative angle of attack while its root stalled completely. Designers therefore **twist the blade** (large pitch angle near the root, flat near the tip) so every radial station maintains its optimal angle of attack $\alpha$ (typically $5^\circ$ to $8^\circ$, maximizing $C_L / C_D$) across the span *(Burton 2e, Sec. 3.5)*.

### 4.2 BEM velocity triangle and elemental aerodynamic forces

At radius $r$, the blade element sees two perpendicular air velocity components: an axial flow slowed by axial induction $a$, equal to $V_1(1 - a)$, and a tangential apparent flow slightly increased by wake swirl (tangential induction factor $a'$), equal to $\omega r(1 + a')$. Their vector sum is the **relative wind velocity $V_{\text{rel}}$** arriving at **inflow angle $\phi$** measured from the plane of rotation *(Manwell 2e, Sec. 3.5)*:

$$V_{\text{rel}} = \sqrt{\left[V_1(1 - a)\right]^2 + \left[\omega r(1 + a')\right]^2}, \qquad \tan \phi = \frac{V_1(1 - a)}{\omega r (1 + a')} = \frac{1 - a}{\lambda_r (1 + a')}$$

If the local blade chord makes pitch-plus-twist angle $\beta$ with the rotor plane, the local **angle of attack** $\alpha$ is:

$$\alpha = \phi - \beta$$

From [[External Flow, Boundary Layers, Drag and Lift]], an airfoil slice of chord $c$ and span $dr$ generates lift $dF_L$ perpendicular to $V_{\text{rel}}$ and drag $dF_D$ parallel to $V_{\text{rel}}$:

$$dF_L = \frac{1}{2}\rho V_{\text{rel}}^2 \, c \, C_L \, dr, \qquad dF_D = \frac{1}{2}\rho V_{\text{rel}}^2 \, c \, C_D \, dr$$

Projecting $dF_L$ and $dF_D$ onto the rotor plane (tangential, driving rotation) and onto the rotor axis (normal, pushing the tower backward) gives the elemental **torque-producing force $dF_T$** and **axial thrust $dF_N$** per blade:

$$dF_T = dF_L \sin\phi - dF_D \cos\phi, \qquad dF_N = dF_L \cos\phi + dF_D \sin\phi$$

For a rotor with $B$ blades, the incremental shaft torque $dQ$ and mechanical power $dP$ contributed by the annulus at radius $r$ are:

$$dQ = B \, r \, dF_T, \qquad dP = \omega \, dQ = B \, \omega \, r \, dF_T$$

Look closely at the equation for $dF_T$: **lift drives the rotor forward ($+dF_L \sin\phi$), while drag opposes rotation ($-dF_D \cos\phi$)**. Because $\phi$ is small near the outer span ($6^\circ$ to $10^\circ$), $\cos\phi \approx 0.99$ while $\sin\phi \approx 0.12$. Even a modest increase in drag coefficient $C_D$ (from leading-edge insect buildup, rain erosion, or stall) wipes out a large share of tangential torque. High-efficiency wind turbine airfoils therefore require high lift-to-drag ratios ($C_L/C_D = 60$ to $120$) *(Manwell 2e, Sec. 3.5; Burton 2e, Sec. 3.6)*.

![[re-wind-04-bem-cp-lambda.webp|560]]
*Blade Element Momentum (BEM) airfoil velocity triangle and force decomposition at radius $r$, alongside the $C_p$-$\lambda$ performance map comparing drag-based, multi-blade, vertical-axis, and modern 2- and 3-blade HAWT rotors against the Betz limit (drawn from Manwell 2e, Figs. 3.10 and 3.21).*

### 4.3 Solidity and $C_p$-$\lambda$ rotor performance

**Rotor solidity** $\sigma$ is the ratio of total blade planform area to rotor swept area ($\sigma = B A_{\text{blade}} / (\pi R^2)$, or locally $\sigma_r = B c / (2\pi r)$). Solidity sets the balance between starting torque and operating speed *(Masters 2e, Sec. 6.3; Manwell 2e, Sec. 3.6)*:

- **High-solidity rotors** (American multi-blade water pumpers with 12 to 24 blades, $\sigma \approx 0.5$ to $0.8$) run slowly ($\lambda \approx 1.0$) with very high starting torque to overcome piston-pump friction, but peak at $C_p \approx 0.25$ to $0.30$ due to heavy wake swirl and blade drag.
- **Drag-driven rotors** (Savonius VAWT, panemone windmills) cannot move faster than the wind ($\lambda < 1$), because drag drops to zero as blade speed approaches $V_1$; their $C_p$ stays below $0.15$ to $0.20$.
- **Low-solidity lift rotors** (modern 3-blade HAWTs, $\sigma \approx 0.03$ to $0.06$) run fast ($\lambda \approx 6$ to $8$), minimize wake swirl, and reach $C_p \approx 0.45$ to $0.50$. Tip speed is capped around $70$ to $90\ \text{m/s}$ onshore to limit aerodynamic blade noise (noise power scales roughly with $V_{\text{tip}}^5$) and leading-edge rain erosion.

Why do almost all utility turbines use **three blades** instead of two or four? Moving from two blades to three raises peak $C_p$ by about $2\%$ to $3\%$ (lower **Prandtl tip-loss** as air leaks around each blade tip from the high-pressure to low-pressure side) and eliminates the severe cyclic gyroscopic yaw imbalance of a two-bladed rotor (whose polar moment of inertia about the yaw axis stays constant for $B \ge 3$). Adding a fourth blade yields less than $1\%$ extra $C_p$ while adding blade weight, cost, and hub complexity *(Burton 2e, Sec. 3.8)*.

> [!tip] Quick fact
> - **Why blades twist:** local speed ratio $\lambda_r = \omega r / V_1$ increases outward, so inflow angle $\phi$ decreases from root to tip; twisting the blade keeps angle of attack $\alpha = \phi - \beta$ near its optimum along the span.
> - **Drag machines** (Savonius) always have $\lambda < 1$ and $C_p < 0.20$; **modern 3-blade lift HAWTs** peak at $\lambda \approx 6$ to $8$ with $C_p \approx 0.45$ to $0.50$.
> - **Tip speed ceiling:** onshore rotors stay near $70$ to $90\ \text{m/s}$ to control aerodynamic noise and leading-edge erosion.

> [!example] Worked Example 4. BEM velocity triangle, blade twist, and elemental forces
> A 3-blade HAWT with rotor diameter $D = 100\ \text{m}$ ($R = 50\ \text{m}$) operates in wind speed $V_1 = 9.0\ \text{m/s}$ ($\rho = 1.225\ \text{kg/m}^3$) at rotational speed $N = 13.5\ \text{rpm}$. Consider a blade station at $r = 35\ \text{m}$ ($70\%$ span) with chord $c = 2.0\ \text{m}$, axial induction $a = 0.30$, and tangential induction $a' = 0.015$. The airfoil operates at its design angle of attack $\alpha = 6.0^\circ$, where $C_L = 1.15$ and $C_D = 0.018$.
> 1. Calculate $\omega$, blade tip speed $V_{\text{tip}}$, tip-speed ratio $\lambda$, and local speed ratio $\lambda_r$ at $r = 35\ \text{m}$.
> 2. Find the relative wind speed $V_{\text{rel}}$, inflow angle $\phi$, and required local pitch/twist angle $\beta$.
> 3. Compute the lift and drag per unit span ($L'$, $D'$), the tangential and axial forces per unit span ($F_T'$, $F_N'$), and the total torque and power per unit span from all three blades.
>
> **Basis:** Standard sea-level air ($\rho = 1.225\ \text{kg/m}^3$); 2D strip BEM equations at $r = 35\ \text{m}$.
>
> **Step 1. Angular speed, tip speed, and speed ratios**
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi (13.5\ \text{rpm})}{60\ \text{s/min}} = 1.4137\ \text{rad/s}$$
>
> $$V_{\text{tip}} = \omega R = (1.4137\ \text{rad/s})(50\ \text{m}) = 70.69\ \text{m/s}$$
>
> $$\lambda = \frac{V_{\text{tip}}}{V_1} = \frac{70.69\ \text{m/s}}{9.0\ \text{m/s}} = 7.854, \qquad \lambda_r = \lambda \frac{r}{R} = 7.854 \left(\frac{35}{50}\right) = 5.498$$
>
> **Step 2. Relative velocity, inflow angle, and blade twist angle**
> $$V_{\text{ax}} = V_1(1 - a) = (9.0\ \text{m/s})(1 - 0.30) = 6.300\ \text{m/s}$$
>
> $$V_{\text{tan}} = \omega r (1 + a') = (1.4137\ \text{rad/s})(35\ \text{m})(1 + 0.015) = 50.222\ \text{m/s}$$
>
> $$V_{\text{rel}} = \sqrt{V_{\text{ax}}^2 + V_{\text{tan}}^2} = \sqrt{(6.300)^2 + (50.222)^2} = 50.616\ \text{m/s}$$
>
> $$\phi = \arctan\!\left(\frac{V_{\text{ax}}}{V_{\text{tan}}}\right) = \arctan\!\left(\frac{6.300}{50.222}\right) = 7.15^\circ$$
>
> $$\beta = \phi - \alpha = 7.15^\circ - 6.00^\circ = 1.15^\circ$$
>
> **Step 3. Elemental lift, drag, torque, and power per unit span**
> $$L' = \frac{1}{2}\rho V_{\text{rel}}^2 \, c \, C_L = \frac{1}{2}(1.225\ \text{kg/m}^3)(50.616\ \text{m/s})^2(2.0\ \text{m})(1.15) = 3{,}609.2\ \text{N/m}$$
>
> $$D' = \frac{1}{2}\rho V_{\text{rel}}^2 \, c \, C_D = \frac{1}{2}(1.225\ \text{kg/m}^3)(50.616\ \text{m/s})^2(2.0\ \text{m})(0.018) = 56.5\ \text{N/m}$$
>
> $$F_T' = L'\sin\phi - D'\cos\phi = (3{,}609.2)\sin(7.15^\circ) - (56.5)\cos(7.15^\circ) = 449.2 - 56.0 = 393.2\ \text{N/m}$$
>
> $$F_N' = L'\cos\phi + D'\sin\phi = (3{,}609.2)\cos(7.15^\circ) + (56.5)\sin(7.15^\circ) = 3{,}581.1 + 7.0 = 3{,}588.1\ \text{N/m}$$
>
> $$\frac{dQ}{dr} = B \, r \, F_T' = (3)(35\ \text{m})(393.2\ \text{N/m}) = 41{,}282\ \text{N}\cdot\text{m/m} = 41.28\ \text{kN}\cdot\text{m/m}$$
>
> $$\frac{dP}{dr} = \omega \frac{dQ}{dr} = (1.4137\ \text{rad/s})(41.282\ \text{kN}\cdot\text{m/m}) = 58.36\ \text{kW/m}$$
>
> > [!success] Answer
> > 1. $\omega = 1.414\ \text{rad/s}$, $V_{\text{tip}} = 70.7\ \text{m/s}$, $\lambda = 7.85$, $\lambda_r = 5.50$.
> > 2. $V_{\text{rel}} = 50.6\ \text{m/s}$, $\phi = 7.15^\circ$, required local twist/pitch $\beta = 1.15^\circ$.
> > 3. $L' = 3{,}609\ \text{N/m}$, $D' = 56.5\ \text{N/m}$, $F_T' = 393.2\ \text{N/m}$, $F_N' = 3{,}588\ \text{N/m}$; all 3 blades contribute $41.3\ \text{kN}\cdot\text{m/m}$ of torque and **$58.4\ \text{kW/m}$** of mechanical power at this station.

---

## 5. Wind turbine architectures and power control

A complete wind energy conversion system (WECS) connects the aerodynamic rotor to the utility grid through mechanical shafts, speed-matching hardware, an electrical generator, and active control loops. While [[Non-conventional and Nuclear Power Plants]] catalogs the basic nacelle components and windmill categories, engineering selection depends on rotor orientation, aerodynamic power limiting, and electrical drivetrain topology *(Masters 2e, Sec. 6.3; Manwell 2e, Ch. 5 and Ch. 8)*.

### 5.1 HAWT versus VAWT engineering comparison

| Engineering feature | Horizontal-Axis Wind Turbine (HAWT) | Vertical-Axis Wind Turbine (VAWT) |
|---|---|---|
| **Rotor axis & yaw** | Parallel to wind; upwind rotors require active yaw drive and wind vane | Perpendicular to wind; omnidirectional (no yaw mechanism needed) |
| **Tower & wind shear** | Rotor sits high on a tubular tower, accessing stronger, smoother winds | Rotor sits closer to ground (higher shear, lower mean wind speed) |
| **Drivetrain location** | Gearbox and generator housed aloft inside the nacelle (crane needed for service) | Gearbox and generator sit at ground level (easier maintenance) |
| **Peak $C_p$** | High ($0.45$ to $0.50$ for 3-blade lift rotors) | Lower (Darrieus lift: $0.35$ to $0.40$; Savonius drag: $0.12$ to $0.18$) |
| **Self-starting** | Yes, with pitchable blades | Savonius: yes (high torque); Darrieus: generally no (needs starter motor) |
| **Aerodynamic & fatigue loads** | Steady angle of attack in uniform wind; cyclic gravity bending on blades | Angle of attack reverses every revolution, causing severe cyclic fatigue |
| **Primary application** | Virtually all utility-scale onshore and offshore wind farms (1 to 15+ MW) | Small urban/rooftop units, remote telemetry, experimental floating concepts |

*Table 5.1: Engineering trade-offs between HAWT and VAWT configurations (Manwell 2e, Ch. 1; Burton 2e, Ch. 1; Agulan L9.0, slides 49 to 54).*

### 5.2 Power curve regions and aerodynamic power control

Because wind power grows as $V^3$, sizing a generator and gearbox to absorb hurricane-speed winds ($30\ \text{m/s}$, which carry $15.6\times$ the power of $12\ \text{m/s}$ winds) would be mechanically oversized and uneconomical because extreme winds occur only a few hours per year. Every utility turbine therefore operates across **four distinct wind-speed regions** *(Masters 2e, Sec. 6.8; Manwell 2e, Sec. 8.3)*:

1. **Region I (Below cut-in speed $V_{\text{ci}} \approx 3.0\text{--}4.0\ \text{m/s}$):** Available wind torque is too small to overcome drivetrain friction and generator core losses. The turbine stays parked or idling ($P = 0$).
2. **Region II (Between $V_{\text{ci}}$ and rated speed $V_r \approx 11\text{--}14\ \text{m/s}$):** Variable-speed **Maximum Power Point Tracking (MPPT)**. The controller varies generator torque so rotor speed $\omega$ tracks $\omega = \lambda_{\text{opt}} V / R$, holding $\lambda = \lambda_{\text{opt}}$ and $C_p = C_{p,\max}$ so power rises along the cubic curve $P \propto V^3$.
3. **Region III (Between $V_r$ and cut-out speed $V_{\text{co}} \approx 25\ \text{m/s}$):** Rated-power regulation. Power is capped at the generator's nameplate rating $P_r$, so the controller sheds excess aerodynamic power and drops $C_p$ as $1/V^3$.
4. **Region IV (Above $V_{\text{co}} \approx 25\ \text{m/s}$):** Cut-out (furling) shutdown. Blades feather edge-on into the wind ($90^\circ$ pitch) and mechanical disc brakes lock or idle the rotor to protect blades and tower from extreme loads. Modern storm-control algorithms ramp power down gradually between $25$ and $30\ \text{m/s}$ to prevent sudden grid frequency drops.

![[re-wind-05-power-curve-control.webp|540]]
*Utility 3.0 MW wind turbine power curve across Regions I to IV, contrasting active pitch-to-feather flat rated regulation with passive stall power droop (computed from Masters 2e, Sec. 6.8).*

Three aerodynamic methods limit power in Region III *(Burton 2e, Sec. 8.2; Manwell 2e, Sec. 8.3)*:

- **Active pitch-to-feather (industry standard on MW turbines):** Hydraulic or electric pitch actuators rotate each blade about its longitudinal axis to **decrease** angle of attack $\alpha$. Lower $\alpha$ cuts lift and reduces both power and axial thrust. Feathering also provides the primary aerodynamic brake.
- **Passive stall control (legacy fixed-speed turbines):** Blades are bolted rigidly to the hub at a fixed angle. As wind speed rises above $V_r$ while rotor speed stays fixed by the grid, inflow angle $\phi$ increases until $\alpha$ exceeds the stall angle, causing flow separation on the suction side (as in [[External Flow, Boundary Layers, Drag and Lift]]). It eliminates pitch bearings, but suffers power droop, lower energy yield, and high thrust loads in gusts.
- **Active stall (pitch-to-stall):** Blades pitch slightly *into* the wind to induce controlled deep stall smoothly, offering tighter power regulation than passive stall while still exposing the rotor to higher thrust loads than pitch-to-feather.

### 5.3 Drivetrains and generator topologies

A 100 m utility rotor spins at only $10$ to $18\ \text{rpm}$ (keeping $V_{\text{tip}} \le 85\ \text{m/s}$), whereas a conventional 4-pole or 6-pole 60 Hz AC generator runs at $1{,}200$ to $1{,}800\ \text{rpm}$. Wind turbines bridge this speed gap using two main drivetrain architectures *(Masters 2e, Sec. 6.3; Burton 2e, Ch. 9)*:

- **Geared Type 3: Doubly Fed Induction Generator (DFIG).** A multi-stage planetary/helical gearbox (step-up ratio $\approx 1{:}80$ to $1{:}100$) drives a wound-rotor induction generator. The stator connects directly to the grid, while a **partial-scale power converter** (sized for only $25\%$ to $30\%$ of rated power) feeds the rotor slip rings. This enables variable-speed MPPT ($\pm 30\%$ around synchronous speed) at lower converter cost, which is why DFIG dominates 2 to 5 MW onshore turbines.
- **Direct-Drive (Gearless) Type 4: Permanent Magnet Synchronous Generator (PMSG).** Eliminates the gearbox entirely by coupling the low-speed rotor hub straight to a large-diameter, multi-pole (60 to 120+ poles) ring generator. A **full-scale back-to-back AC-DC-AC converter** ($100\%$ rated power) decouples rotor frequency completely from the 60 Hz grid, offering superior fault ride-through, higher reliability in remote offshore installations, and zero gearbox oil maintenance, at the cost of higher generator mass and rare-earth magnets (or wound-rotor excitation).

### 5.4 Binned Annual Energy Production (AEP) and economic linkage

To calculate **Gross Annual Energy Production ($\text{AEP}_{\text{gross}}$)**, engineers multiply the turbine's manufacturer power curve $P(V_i)$ in each wind-speed bin (typically $1$ or $2\ \text{m/s}$ wide) by the expected annual hours $h_i = 8{,}760 \, P_{\text{bin},i}$ in that bin and sum across all bins:

$$\text{AEP}_{\text{gross}} = \sum_{i} P(V_i) \, h_i = 8{,}760 \int_{V_{\text{ci}}}^{V_{\text{co}}} P(V) f(V)\,dV$$

Connecting directly to [[Energy resources & Philippine framework]], dividing AEP by $(P_{\text{rated}} \times 8{,}760\ \text{h/yr})$ gives the **Capacity Factor ($\text{CF}$)** and **Equivalent Full-Load Hours ($\text{EFLH} = 8{,}760 \cdot \text{CF}$)**, which feed straight into the annualized **LCOE** equation:

$$\text{CF} = \frac{\text{AEP}}{P_{\text{rated}} \times 8{,}760}, \qquad \text{LCOE} = \frac{\text{CAPEX}\cdot\text{CRF} + \text{FOM}}{8{,}760\cdot\text{CF}} + \text{VOM}$$

with $\text{VOM} \approx 0$ and zero fuel cost. Modern onshore wind farms typically reach $\text{CF} = 28\%$ to $42\%$, while large offshore turbines reach $45\%$ to $58\%$ *(Masters 2e, Sec. 6.8; DOE / World Bank 2022)*.

> [!tip] Quick fact
> - **Four power curve regions:** I (below $V_{\text{ci}}$, $P=0$), II ($V_{\text{ci}}$ to $V_r$, variable-speed MPPT at $C_{p,\max}$), III ($V_r$ to $V_{\text{co}}$, pitch-regulated constant $P_r$), IV (above $V_{\text{co}} \approx 25\ \text{m/s}$, feathered shutdown).
> - **Type 3 DFIG** uses a gearbox plus a $30\%$ partial-scale converter; **Type 4 direct-drive PMSG** removes the gearbox and uses a $100\%$ full-scale converter.

> [!example] Worked Example 5. Binned AEP, capacity factor, and LCOE of a 3.0 MW turbine
> A 3.0 MW pitch-regulated wind turbine ($V_{\text{ci}} = 3.5\ \text{m/s}$, $V_r = 12.0\ \text{m/s}$, $V_{\text{co}} = 25.0\ \text{m/s}$) is evaluated at a Philippine coastal site whose annual hub-height wind speed distribution (summing to $8{,}760\ \text{h}$) is binned below.
>
> | Wind speed bin (m/s) | Annual hours $h_i$ (h) | Turbine power $P_i$ (kW) |
> |---|---|---|
> | $0\text{--}2$ | $420$ | $0$ |
> | $2\text{--}4$ | $960$ | $45$ |
> | $4\text{--}6$ | $1{,}620$ | $260$ |
> | $6\text{--}8$ | $1{,}980$ | $710$ |
> | $8\text{--}10$ | $1{,}650$ | $1{,}480$ |
> | $10\text{--}12$ | $1{,}120$ | $2{,}510$ |
> | $12\text{--}14$ | $580$ | $3{,}000$ |
> | $14\text{--}25$ | $390$ | $3{,}000$ |
> | $>25$ | $40$ | $0$ |
>
> 1. Compute Gross AEP ($\text{MWh/yr}$), Gross Capacity Factor, and Gross EFLH.
> 2. Applying a combined $12\%$ site loss factor (wake, availability, and electrical losses), find Net AEP, Net CF, and Net EFLH.
> 3. Given $\text{CAPEX} = \text{PHP } 82{,}000/\text{kW}$, $\text{FOM} = \text{PHP } 2{,}400/(\text{kW}\cdot\text{yr})$, $\text{VOM} = 0$, real discount rate $i = 8\%$, and project life $n = 20\ \text{yr}$, compute the project LCOE ($\text{PHP/kWh}$).
>
> **Basis:** Standard year $8{,}760\ \text{h/yr}$; LCOE and CRF conventions from [[Energy resources & Philippine framework]].
>
> **Step 1. Binned energy summation and Gross AEP**
> | Bin (m/s) | $h_i$ (h) | $P_i$ (kW) | $E_i = P_i h_i / 1000$ (MWh) |
> |---|---|---|---|
> | $0\text{--}2$ | $420$ | $0$ | $0.0$ |
> | $2\text{--}4$ | $960$ | $45$ | $43.2$ |
> | $4\text{--}6$ | $1{,}620$ | $260$ | $421.2$ |
> | $6\text{--}8$ | $1{,}980$ | $710$ | $1{,}405.8$ |
> | $8\text{--}10$ | $1{,}650$ | $1{,}480$ | $2{,}442.0$ |
> | $10\text{--}12$ | $1{,}120$ | $2{,}510$ | $2{,}811.2$ |
> | $12\text{--}14$ | $580$ | $3{,}000$ | $1{,}740.0$ |
> | $14\text{--}25$ | $390$ | $3{,}000$ | $1{,}170.0$ |
> | $>25$ | $40$ | $0$ | $0.0$ |
> | **Total** | **$8{,}760$** | | **$10{,}033.4$** |
>
> $$\text{CF}_{\text{gross}} = \frac{10{,}033.4\ \text{MWh/yr}}{(3.0\ \text{MW})(8{,}760\ \text{h/yr})} = 0.3818\ (38.18\%), \qquad \text{EFLH}_{\text{gross}} = 8{,}760 \times 0.3818 = 3{,}344\ \text{h/yr}$$
>
> **Step 2. Net AEP, Net CF, and Net EFLH (12% combined loss)**
> $$\text{AEP}_{\text{net}} = 10{,}033.4\ \text{MWh/yr} \times (1 - 0.12) = 8{,}829.4\ \text{MWh/yr}$$
>
> $$\text{CF}_{\text{net}} = 0.3818 \times 0.88 = 0.3360\ (33.60\%), \qquad \text{EFLH}_{\text{net}} = 8{,}760 \times 0.3360 = 2{,}943\ \text{h/yr}$$
>
> **Step 3. Capital Recovery Factor and LCOE**
> $$\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1} = \frac{0.08(1.08)^{20}}{(1.08)^{20} - 1} = \frac{0.08(4.66096)}{3.66096} = 0.10185\ \text{yr}^{-1}$$
>
> $$\text{LCOE} = \frac{(\text{PHP } 82{,}000/\text{kW})(0.10185\ \text{yr}^{-1}) + \text{PHP } 2{,}400/(\text{kW}\cdot\text{yr})}{2{,}943.4\ \text{h/yr}} = \frac{8{,}351.9 + 2{,}400}{2{,}943.4} = \text{PHP } 3.65/\text{kWh}$$
>
> > [!success] Answer
> > 1. $\text{AEP}_{\text{gross}} = 10{,}033\ \text{MWh/yr}$, $\text{CF}_{\text{gross}} = 38.2\%$, $\text{EFLH}_{\text{gross}} = 3{,}344\ \text{h/yr}$.
> > 2. $\text{AEP}_{\text{net}} = 8{,}829\ \text{MWh/yr}$, $\text{CF}_{\text{net}} = 33.6\%$, $\text{EFLH}_{\text{net}} = 2{,}943\ \text{h/yr}$.
> > 3. $\text{CRF} = 0.10185\ \text{yr}^{-1}$ and **$\text{LCOE} = \text{PHP } 3.65/\text{kWh}$**.

---

## 6. Wind farm wake losses and offshore siting

When turbines are clustered into a wind farm, every upwind rotor leaves behind a slow-moving, highly turbulent **wake**. A downstream turbine sitting inside that wake sees both lower mean wind speed (slashing power via the cubic law) and higher turbulence intensity (accelerating blade and bearing fatigue). Good array layout balances land area and cabling cost against wake energy losses *(Manwell 2e, Sec. 8.4; Burton 2e, Sec. 2.7)*.

### 6.1 Array spacing and the Jensen (Park) linear wake model

Standard wind farm layouts space turbines **$5D$ to $8D$ apart** along the prevailing wind direction and **$3D$ to $5D$ apart** perpendicular to the prevailing wind (where $D$ is rotor diameter). To estimate the velocity deficit behind an upwind turbine, wind engineers widely use the **Jensen (Park) analytical wake model**, which conserves axial momentum inside a linearly expanding top-hat wake cone *(Burton 2e, Sec. 2.7; Manwell 2e, Sec. 8.4)*:

> [!info] Jensen (Park) single-wake model
> At downstream distance $x$ behind an upwind rotor of diameter $D$ and thrust coefficient $C_T$, the wake diameter expands linearly at **wake decay constant $k_w$**:
>
> Formula: $D_w(x) = D + 2 k_w x$
>
> The reduced wind speed $V(x)$ inside the wake (for free-stream speed $V_0$) is:
>
> Formula: $\dfrac{V(x)}{V_0} = 1 - \dfrac{1 - \sqrt{1 - C_T}}{\left(1 + \dfrac{2 k_w x}{D}\right)^2}$
>
> Standard wake decay constants: **$k_w \approx 0.075$ onshore** (higher ambient turbulence mixes fresh air into the wake faster) and **$k_w \approx 0.040\text{--}0.050$ offshore** (smoother water slows turbulent mixing, so wakes persist much farther downstream).
>
> Units: $D, D_w, x$ in $\text{m}$; $V_0, V(x)$ in $\text{m/s}$; $C_T, k_w$ dimensionless.
>
> *(Burton 2e, Sec. 2.7; Katic et al. 1986)*

When a turbine lies in the overlapping wakes of multiple upwind machines, the **Katic quadratic superposition rule** combines the individual fractional velocity deficits $\delta_j = 1 - V_j / V_0$:

$$\delta_{\text{total}} = \sqrt{\sum_j \delta_j^2}, \qquad V_{\text{eff}} = V_0 (1 - \delta_{\text{total}})$$

**Array efficiency ($\eta_{\text{array}}$)** is the ratio of total farm energy output to the output that $N$ isolated turbines would produce in undisturbed free-stream wind:

$$\eta_{\text{array}} = \frac{E_{\text{farm, actual}}}{N \cdot E_{\text{isolated}}}$$

Well-sited onshore wind farms typically achieve $\eta_{\text{array}} = 90\%$ to $95\%$ ($5\%$ to $10\%$ wake loss), whereas large tightly packed offshore arrays can see $10\%$ to $15\%$ wake loss if spaced under $7D$.

![[re-wind-06-jensen-wake-layout.webp|560]]
*Jensen linear wake expansion schematic and downstream velocity and power recovery versus spacing $x/D$ at $C_T = 0.80$, contrasting faster onshore wake recovery ($k_w = 0.075$) against slower offshore recovery ($k_w = 0.040$) (computed in Python from Burton 2e, Sec. 2.7).*

### 6.2 Net AEP loss waterfall and Philippine offshore wind outlook

Bankable wind energy assessments convert Gross AEP into Net AEP by applying multiplicative loss factors (commonly totaling $10\%$ to $18\%$):

1. **Wake and array losses ($5\%$ to $12\%$):** Momentum deficit from upwind turbines and neighboring wind farms.
2. **Turbine and grid availability ($2\%$ to $4\%$):** Scheduled maintenance, unscheduled faults, and transmission line outages.
3. **Electrical collection losses ($1.5\%$ to $3\%$):** $I^2 R$ heating in medium-voltage collection cables and substation transformers.
4. **Blade degradation, environmental, and curtailment losses ($1\%$ to $4\%$):** Leading-edge insect/salt fouling, typhoon cut-out hysteresis, noise or bird/bat curtailment, and grid dispatch curtailment (note that under RA 9513 and DOE DC2022-10-0031, covered in [[Energy resources & Philippine framework]], wind plants enjoy **must-dispatch / preferential dispatch** priority in WESM).

For **offshore wind**, smooth ocean surfaces ($z_0 \approx 0.0002\ \text{m}$) yield stronger, steadier winds and allow larger rotors ($150$ to $240\ \text{m}$ diameter, $10$ to $15+\ \text{MW}$ per unit) transported by barge rather than mountain roads. Water depth dictates substructure selection: **fixed-bottom monopiles or jackets** are economical up to roughly $50$ to $60\ \text{m}$ depth, while deeper continental shelves require **floating platforms** (semi-submersible, spar buoy, or tension-leg platforms). According to the *DOE / World Bank Offshore Wind Roadmap for the Philippines* (2022), the country holds an estimated **$178\ \text{GW}$** of technical offshore wind potential across six priority development zones (including Northern Luzon, Manila Bay / Cavite, Southern Mindoro, and Guimaras Strait), with roughly $18\ \text{GW}$ suitable for fixed-bottom foundations and $160\ \text{GW}$ requiring floating foundations due to deep coastal bathymetry. All Philippine offshore installations must also meet **IEC Class T** typhoon survival criteria *(DOE / World Bank 2022; IEC 61400-1)*.

> [!tip] Quick fact
> - **Typical turbine spacing:** $5D$ to $8D$ along prevailing wind; $3D$ to $5D$ crosswind.
> - **Why offshore wakes last longer:** lower surface roughness means less ambient turbulence ($k_w \approx 0.04$ offshore vs. $0.075$ onshore), so offshore rows often need $7D$ to $10D$ spacing.
> - **Foundation depth boundary:** fixed-bottom (monopile/jacket) up to $\approx 50\text{--}60\ \text{m}$ water depth; floating platforms beyond $60\ \text{m}$.

> [!example] Worked Example 6. Jensen wake velocity deficit and onshore versus offshore power loss
> Two identical utility HAWTs ($D = 100\ \text{m}$) are aligned directly with a prevailing wind of $V_0 = 9.5\ \text{m/s}$, spaced $x = 600\ \text{m}$ ($6D$) apart. At this wind speed, the upwind turbine operates in Region II with thrust coefficient $C_T = 0.80$ (and both turbines remain in the cubic $P \propto V^3$ region).
> 1. For an **onshore site** ($k_w = 0.075$), calculate the wake diameter $D_w$ at the second turbine, the downstream wind speed $V(x)$, the percentage power loss on the second turbine, and the two-turbine array efficiency $\eta_{\text{array}}$.
> 2. Repeat the wake diameter, wind speed, and downstream power loss calculation for an **offshore site** ($k_w = 0.040$) at the same $6D$ spacing.
>
> **Basis:** Jensen (Park) single-wake model; full wake overlap; cubic Region II power scaling ($P \propto V^3$ at constant $C_p$).
>
> **Step 1. Onshore site ($k_w = 0.075$, $x/D = 6$)**
> $$D_{w,\text{on}} = D + 2 k_w x = 100\ \text{m} + 2(0.075)(600\ \text{m}) = 190.0\ \text{m}$$
>
> $$\delta_{\text{on}} = \frac{1 - \sqrt{1 - C_T}}{(1 + 2 k_w x / D)^2} = \frac{1 - \sqrt{1 - 0.80}}{(1 + 2 \times 0.075 \times 6)^2} = \frac{1 - 0.44721}{(1.90)^2} = \frac{0.55279}{3.61} = 0.1531\ (15.31\%)$$
>
> $$V_{\text{on}}(600\ \text{m}) = V_0 (1 - \delta_{\text{on}}) = (9.5\ \text{m/s})(1 - 0.1531) = 8.045\ \text{m/s}$$
>
> $$\frac{P_2}{P_1} = \left(\frac{V_{\text{on}}}{V_0}\right)^3 = (0.8469)^3 = 0.6074\ (60.74\%)$$
>
> $$\text{Downstream power loss} = 100\% - 60.74\% = 39.26\%$$
>
> $$\eta_{\text{array, 2-turbine}} = \frac{P_1 + P_2}{2 P_1} = \frac{1 + 0.6074}{2} = 0.8037\ (80.37\%)$$
>
> **Step 2. Offshore site ($k_w = 0.040$, $x/D = 6$)**
> $$D_{w,\text{off}} = 100\ \text{m} + 2(0.040)(600\ \text{m}) = 148.0\ \text{m}$$
>
> $$\delta_{\text{off}} = \frac{1 - \sqrt{1 - 0.80}}{(1 + 2 \times 0.040 \times 6)^2} = \frac{0.55279}{(1.48)^2} = \frac{0.55279}{2.1904} = 0.2524\ (25.24\%)$$
>
> $$V_{\text{off}}(600\ \text{m}) = (9.5\ \text{m/s})(1 - 0.2524) = 7.103\ \text{m/s}$$
>
> $$\frac{P_2}{P_1} = (1 - 0.2524)^3 = (0.7476)^3 = 0.4179\ (41.79\%), \qquad \text{Power loss} = 58.21\%$$
>
> > [!success] Answer
> > 1. Onshore ($6D$): $D_w = 190\ \text{m}$, $V_x = 8.05\ \text{m/s}$ ($15.3\%$ speed deficit), **$39.3\%$ power loss** on turbine 2, and $\eta_{\text{array}} = 80.4\%$.
> > 2. Offshore ($6D$): $D_w = 148\ \text{m}$, $V_x = 7.10\ \text{m/s}$ ($25.2\%$ speed deficit), and **$58.2\%$ power loss** on turbine 2, illustrating why offshore wind farms require wider spacing along the prevailing wind.

---

## 7. Self-checks

> [!question]- 1. If hub-height wind speed rises by $20\%$ at constant air density and constant $C_p$, by what percentage does available wind power increase?
> > [!success]- Answer
> > Because $P \propto V^3$, the ratio is $(1.20)^3 = 1.728$, an increase of **$72.8\%$**.

> [!question]- 2. Raising a turbine hub from $50\ \text{m}$ to $100\ \text{m}$ over rolling farmland ($\alpha = 0.20$) multiplies the wind speed and available wind power density by what factors?
> > [!success]- Answer
> > Speed ratio $V_2 / V_1 = (100/50)^{0.20} = 2^{0.20} = 1.149$ ($+14.9\%$); power density ratio $(V_2/V_1)^3 = 2^{0.60} = 1.516$ (**$+51.6\%$**).

> [!question]- 3. A site with $\rho = 1.225\ \text{kg/m}^3$ has a Rayleigh wind speed distribution ($k = 2$) with annual mean speed $\bar{V} = 7.0\ \text{m/s}$. Compare the naive estimate $\frac{1}{2}\rho \bar{V}^3$ against the true Rayleigh mean wind power density.
> > [!success]- Answer
> > Naive WPD $= \frac{1}{2}(1.225)(7.0)^3 = 210.1\ \text{W/m}^2$. True Rayleigh WPD $= \frac{6}{\pi}(210.1) = \frac{3}{\pi}(1.225)(343) = \mathbf{401.2\ \text{W/m}^2}$ ($1.91\times$ higher).

> [!question]- 4. In 1D actuator disk theory, what happens to $V_3$, $C_p$, and $C_T$ if the axial induction factor is pushed from $a = 1/3$ to $a = 0.5$? Why does simple momentum theory fail beyond $a = 0.5$?
> > [!success]- Answer
> > At $a = 0.5$, far-wake speed $V_3 = V_1(1 - 2a) = 0$, $C_p = 4(0.5)(0.5)^2 = 0.500$ (lower than the Betz maximum $0.593$), and $C_T = 4(0.5)(0.5) = 1.000$. Beyond $a = 0.5$, the formula predicts negative (reversed) wake velocity, entering the turbulent wake state where empirical Glauert corrections are required.

> [!question]- 5. A modern HAWT has blade radius $R = 60\ \text{m}$ and enforces a noise-limited maximum tip speed of $80\ \text{m/s}$. What is its maximum rotational speed in $\text{rpm}$, and what tip-speed ratio $\lambda$ does this give at $V_1 = 10\ \text{m/s}$?
> > [!success]- Answer
> > $\omega = V_{\text{tip}} / R = 80/60 = 1.333\ \text{rad/s}$, so $N = 60\omega / (2\pi) = \mathbf{12.73\ \text{rpm}}$. At $V_1 = 10\ \text{m/s}$, $\lambda = 80 / 10 = \mathbf{8.0}$.

> [!question]- 6. A 3.0 MW turbine ($D = 90\ \text{m}$, $\rho = 1.225\ \text{kg/m}^3$, $\eta_{\text{gb}} = 0.96$, $\eta_{\text{gen}} = 0.95$) reaches rated output at $V_r = 12\ \text{m/s}$. When wind rises to $16\ \text{m/s}$ in Region III, what rotor power coefficient $C_p$ must the pitch controller hold to cap electrical output at $3.0\ \text{MW}$?
> > [!success]- Answer
> > At $16\ \text{m/s}$, $P_{\text{wind}} = \frac{1}{2}(1.225)(\pi \cdot 90^2 / 4)(16^3) = 15.96\ \text{MW}$. Required $C_p = \dfrac{3.0\ \text{MW}}{15.96\ \text{MW} \times 0.96 \times 0.95} = \mathbf{0.206}$, which cuts $C_p$ by more than half from its Region II peak ($0.46$).

> [!question]- 7. Using the Jensen wake model onshore ($k_w = 0.075$, $C_T = 0.80$), how does the downstream turbine's relative power $P_2 / P_1$ improve when downwind spacing increases from $5D$ to $8D$?
> > [!success]- Answer
> > At $5D$, $\delta = \frac{1 - \sqrt{0.2}}{(1 + 0.75)^2} = 0.1805$, so $P_2/P_1 = (0.8195)^3 = \mathbf{55.0\%}$. At $8D$, $\delta = \frac{0.5528}{(1 + 1.20)^2} = 0.1142$, so $P_2/P_1 = (0.8858)^3 = \mathbf{69.5\%}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Wind kinetic power, air density, and Betz limit
- **Spot it:** Rotor diameter $D$ (or radius $R$), wind speed $V$, pressure/temperature (or altitude), and $C_p$ (or $\eta_{\text{gb}}$, $\eta_{\text{gen}}$).
- **3-Minute Steps:**
  1. Compute $\rho = P / (R_{\text{air}} T)$ with $R_{\text{air}} = 0.28705\ \text{kJ/(kg}\cdot\text{K)}$, $P$ in $\text{kPa}$, $T$ in $\text{K}$ (or use $1.225\ \text{kg/m}^3$ if sea-level standard is stated).
  2. Compute $A = \pi D^2 / 4$ and $P_{\text{wind}} = \frac{1}{2}\rho A V^3$ (in $\text{W}$; divide by $1000$ for $\text{kW}$).
  3. Multiply by $C_{p,\max} = 16/27 \approx 0.5926$ for Betz limit, or by $C_p \eta_{\text{gb}} \eta_{\text{gen}}$ for electrical output.
- **Traps & conventions:** Using radius $R$ where $D$ belongs; leaving $T$ in ${}^\circ\text{C}$ instead of $\text{K}$; leaving $V$ in $\text{km/h}$ instead of dividing by $3.6$ to get $\text{m/s}$.
- **Sanity check:** A $90\text{--}100\ \text{m}$ diameter turbine at $10\ \text{m/s}$ produces roughly $1.5\text{--}2.2\ \text{MW}$ electrically.

### Pattern 2: Wind shear extrapolation (Power Law vs. Log Law)
- **Spot it:** Anemometer speed $V_1$ at height $z_1$, target hub height $z_2$, and shear exponent $\alpha$ (or roughness length $z_0$).
- **3-Minute Steps:**
  1. Power Law: $V_2 = V_1 (z_2 / z_1)^\alpha$ (use $\alpha = 1/7 \approx 0.143$ if open flat terrain is implied with no $\alpha$ given).
  2. Log Law: $V_2 = V_1 \ln(z_2 / z_0) / \ln(z_1 / z_0)$.
  3. Power density ratio: $\text{WPD}_2 / \text{WPD}_1 = (V_2 / V_1)^3$.
- **Traps & conventions:** Taking $\log_{10}$ vs. $\ln$ (the ratio is identical, so either works, but keep $z$ and $z_0$ in the same length units); squaring instead of cubing the speed ratio for power.
- **Sanity check:** Going from 10 m to 80 m over open land increases speed by $35\%\text{--}45\%$ and power density by $2.4\text{--}3.0\times$.

### Pattern 3: Weibull and Rayleigh wind power density and operating hours
- **Spot it:** Annual mean speed $\bar{V}$ with Rayleigh ($k = 2$) or Weibull ($k, c$) parameters, asking for average WPD or hours/yr above a threshold.
- **3-Minute Steps:**
  1. Rayleigh shortcut: $c = 1.1284\,\bar{V}$, $K_e = 6/\pi \approx 1.910$, $\overline{\text{WPD}} = \frac{3}{\pi}\rho \bar{V}^3$.
  2. General Weibull: $c = \bar{V}/\Gamma(1+1/k)$, $\overline{\text{WPD}} = \frac{1}{2}\rho c^3 \Gamma(1+3/k)$.
  3. Hours above speed $V$: $h = 8{,}760 \exp\!\left[-(V/c)^k\right]$; hours between $V_a$ and $V_b$: subtract the two exceedance probabilities and multiply by $8{,}760$.
- **Traps & conventions:** Plugging $\bar{V}$ directly into $\frac{1}{2}\rho \bar{V}^3$ (misses the $1.91\times$ Rayleigh factor); confusing $F(V) = 1 - e^{-(V/c)^k}$ (below $V$) with $1 - F(V) = e^{-(V/c)^k}$ (above $V$).
- **Sanity check:** Good coastal sites ($\bar{V} = 7\text{--}8\ \text{m/s}$) have Rayleigh WPD around $400\text{--}600\ \text{W/m}^2$ and run $7{,}000\text{--}7{,}800\ \text{h/yr}$.

### Pattern 4: Actuator disk thrust and BEM tip-speed ratio
- **Spot it:** Induction factor $a$ (or $V_1$ and $V_3$), asking for $C_p$, $C_T$, or axial thrust $T$; or $N$ ($\text{rpm}$), $R$, $V_1$, asking for $\lambda$, $\phi$, and $\beta$.
- **3-Minute Steps:**
  1. From $V_1$ and $V_3$: $a = (V_1 - V_3)/(2 V_1)$, $V_2 = V_1(1-a)$, $C_p = 4a(1-a)^2$, $C_T = 4a(1-a)$, $T = \frac{1}{2}\rho A V_1^2 C_T$.
  2. For BEM: $\omega = 2\pi N / 60$, $\lambda = \omega R / V_1$, $\lambda_r = \lambda(r/R)$, $\tan\phi = (1-a)/[\lambda_r(1+a')]$, $\beta = \phi - \alpha$.
- **Traps & conventions:** Forgetting $2\pi/60$ when converting $\text{rpm}$ to $\text{rad/s}$; confusing $\frac{1}{2}\rho A V_1^2$ (thrust force, N) with $\frac{1}{2}\rho A V_1^3$ (power, W).
- **Sanity check:** Modern 3-blade HAWTs run at $10\text{--}20\ \text{rpm}$, $\lambda = 6\text{--}8$, and $C_T \approx 0.70\text{--}0.89$ in Region II.

### Pattern 5: Binned AEP, capacity factor, and Jensen wake loss
- **Spot it:** Table of wind-speed bins $(h_i, P_i)$ or two turbines spaced $x/D$ apart with $C_T$ and $k_w$.
- **3-Minute Steps:**
  1. Binned AEP: $\text{AEP}_{\text{gross}} = \sum P_i h_i$; apply site loss factor for $\text{AEP}_{\text{net}}$; $\text{CF} = \text{AEP} / (8{,}760\,P_{\text{rated}})$.
  2. Jensen wake: $\delta = \dfrac{1 - \sqrt{1 - C_T}}{(1 + 2 k_w x / D)^2}$, $V_x = V_0(1-\delta)$, $P_2 / P_1 = (1-\delta)^3$ (in Region II).
- **Traps & conventions:** Using $k_w = 0.075$ for offshore (use $0.04\text{--}0.05$); forgetting that $P_2/P_1$ equals $(1-\delta)^3$ rather than $(1-\delta)$.
- **Sanity check:** At $6D$ onshore ($C_T = 0.8$), speed drops $\approx 15\%$ while power drops nearly $40\%$.

---

## Appendix A. Formula sheet

| Category | Relation | Symbols & Units |
|---|---|---|
| **Available wind power** | $P_{\text{wind}} = \dfrac{1}{2}\rho A V^3$, $\quad A = \dfrac{\pi D^2}{4}$ | $P$ ($\text{W}$), $\rho$ ($\text{kg/m}^3$), $A$ ($\text{m}^2$), $V$ ($\text{m/s}$) |
| **Site air density** | $\rho = \dfrac{P}{R_{\text{air}} T}$, $\quad P(z) = 101{,}325\left(1 - \dfrac{0.0065 z}{288.15}\right)^{5.2558}$ | $R_{\text{air}} = 287.05\ \text{J/(kg}\cdot\text{K)}$, $T$ ($\text{K}$), $z$ ($\text{m}$) |
| **Hellmann Power Law** | $V(z) = V(z_{\text{ref}})\left(\dfrac{z}{z_{\text{ref}}}\right)^\alpha$ | $\alpha$ (shear exponent; default $1/7 \approx 0.143$) |
| **Logarithmic Law** | $V(z) = V(z_{\text{ref}})\dfrac{\ln(z/z_0)}{\ln(z_{\text{ref}}/z_0)}$ | $z_0$ (roughness length, $\text{m}$) |
| **Turbulence intensity** | $I = \sigma_V / \bar{V}$ | $\sigma_V$ (10-min std dev, $\text{m/s}$) |
| **Weibull PDF & exceedance** | $f(V) = \dfrac{k}{c}\left(\dfrac{V}{c}\right)^{k-1}e^{-(V/c)^k}$, $\quad P(v \ge V) = e^{-(V/c)^k}$ | $k$ (shape), $c$ (scale, $\text{m/s}$) |
| **Weibull mean & WPD** | $\bar{V} = c\,\Gamma(1+1/k)$, $\quad \dfrac{\bar{P}}{A} = \dfrac{1}{2}\rho c^3 \Gamma(1+3/k)$ | $\bar{P}/A$ ($\text{W/m}^2$) |
| **Rayleigh ($k=2$) shortcuts** | $c = \dfrac{2}{\sqrt{\pi}}\bar{V} \approx 1.128\bar{V}$, $\quad K_e = \dfrac{6}{\pi} \approx 1.910$, $\quad \dfrac{\bar{P}}{A} = \dfrac{3}{\pi}\rho \bar{V}^3$ | $K_e = \overline{V^3}/\bar{V}^3$ (Energy Pattern Factor) |
| **Actuator disk velocities** | $V_2 = V_1(1-a) = \dfrac{V_1+V_3}{2}$, $\quad V_3 = V_1(1-2a)$ | $a$ (axial induction factor) |
| **Power & thrust coefficients** | $C_p = 4a(1-a)^2$, $\quad C_T = 4a(1-a)$, $\quad T = \dfrac{1}{2}\rho A V_1^2 C_T$ | Betz: $a=1/3$, $C_{p,\max}=16/27$, $C_T=8/9$ |
| **Electrical power output** | $P_{\text{elec}} = \dfrac{1}{2}\rho A V_1^3 \, C_p \, \eta_{\text{gb}} \, \eta_{\text{gen}}$ | $\eta_{\text{gb}}$, $\eta_{\text{gen}}$ (decimal efficiencies) |
| **Tip-speed ratio** | $\lambda = \dfrac{\omega R}{V_1} = \dfrac{\pi D N}{60\,V_1}$, $\quad \lambda_r = \lambda\left(\dfrac{r}{R}\right)$ | $\omega$ ($\text{rad/s}$), $N$ ($\text{rpm}$) |
| **BEM inflow & forces** | $\tan\phi = \dfrac{1-a}{\lambda_r(1+a')}$, $\quad \alpha = \phi - \beta$, $\quad F_T' = L'\sin\phi - D'\cos\phi$ | $\phi$ (inflow), $\beta$ (pitch/twist), $F_T'$ ($\text{N/m}$) |
| **Binned AEP & CF** | $\text{AEP} = \sum P_i h_i$, $\quad \text{CF} = \dfrac{\text{AEP}}{8{,}760\,P_{\text{rated}}}$, $\quad \text{EFLH} = 8{,}760\,\text{CF}$ | $\text{AEP}$ ($\text{MWh/yr}$), $P_{\text{rated}}$ ($\text{MW}$) |
| **Jensen wake model** | $D_w = D + 2 k_w x$, $\quad \dfrac{V(x)}{V_0} = 1 - \dfrac{1 - \sqrt{1-C_T}}{(1 + 2k_w x / D)^2}$ | $k_w \approx 0.075$ onshore, $0.04\text{--}0.05$ offshore |

---

## Appendix B. Board traps

1. **Cubing the annual mean wind speed.** Plugging $\bar{V}$ into $\frac{1}{2}\rho A \bar{V}^3$ underestimates true average wind power by a factor of $K_e$ ($1.91\times$ for Rayleigh sites).
2. **Ignoring altitude and temperature air-density drop.** Using sea-level $\rho_0 = 1.225\ \text{kg/m}^3$ on a warm 600 m Philippine ridge overstates power by $10\%$ to $12\%$.
3. **Forgetting to convert wind speed from $\text{km/h}$ or $\text{mph}$ to $\text{m/s}$.** Because $V$ is cubed, forgetting to divide $\text{km/h}$ by $3.6$ inflates power by $3.6^3 = 46.7\times$.
4. **Confusing rotor radius $R$ with diameter $D$ in swept area.** Swept area is $A = \pi R^2 = \pi D^2 / 4$; mixing $R$ and $D$ causes a $4\times$ error.
5. **Treating the Betz limit ($59.3\%$) as overall wind-to-wire efficiency.** The Betz limit bounds *aerodynamic* rotor extraction $C_p$ only; real electrical output also incurs airfoil drag, tip loss, gearbox, and generator losses ($\approx 40\%\text{--}45\%$ overall).
6. **Assuming $V_3 = 0$ maximizes power extraction.** Stopping the wind completely gives $a = 0.5$ and $C_p = 0.500$ (less than $16/27 = 0.593$) while choking mass flow.
7. **Confusing axial thrust scaling ($V^2$) with power scaling ($V^3$).** Doubling wind speed quadruples thrust ($4\times$) at constant $C_T$, but octuples available power ($8\times$).
8. **Confusing Weibull CDF $F(V)$ with exceedance probability $1 - F(V)$.** The probability that wind speed *exceeds* $V$ is $\exp[-(V/c)^k]$, not $1 - \exp[-(V/c)^k]$.
9. **Assuming drag machines (Savonius) can exceed $\lambda = 1$.** A drag blade moving faster than the wind experiences drag opposing its motion, so $\lambda < 1$ and $C_p < 0.20$.
10. **Thinking pitch control increases angle of attack in Region III.** Modern **pitch-to-feather** turbines *decrease* angle of attack $\alpha$ (turning blades edge-on into the wind) to shed lift and reduce both power and thrust.
11. **Confusing cut-out speed with rated speed.** Rated speed $V_r$ ($11\text{--}14\ \text{m/s}$) is where the generator first hits nameplate power; cut-out speed $V_{\text{co}}$ ($\approx 25\ \text{m/s}$) is where the turbine shuts down for structural safety.
12. **Applying onshore wake decay ($k_w = 0.075$) to offshore farms.** Offshore ambient turbulence is lower ($k_w \approx 0.04\text{--}0.05$), so wakes recover more slowly and cause heavier downstream power losses at the same $x/D$ spacing.

---

## Appendix C. Source index

### Source mapping

| Source | Scope / Sections Cited | Pack Section(s) |
|---|---|---|
| **Manwell, McGowan & Rogers (2e)** | Ch. 1 (HAWT/VAWT), Ch. 2 (ABL, shear, Weibull/Rayleigh, wind rose), Ch. 3 (actuator disk, Betz, Glauert, BEM), Ch. 5 & 8 (control, wakes) | Sections 1 to 6; Worked Examples 1 to 4, 6 |
| **Burton et al. (2e)** | Ch. 2 (turbulence, Jensen wake model), Ch. 3 (momentum, BEM, blade count), Ch. 8 & 9 (pitch/stall control, DFIG/PMSG drivetrains) | Sections 1.4, 3, 4, 5, 6 |
| **Masters (2e)** | Ch. 6 (air density correction, shear table, Rayleigh/Weibull, $C_p$-$\lambda$, power curve, binned AEP, CF) | Sections 1.2, 1.3, 2, 4.3, 5.2, 5.4; Worked Examples 1, 2, 5 |
| **IEC 61400-1 (4th ed., 2019)** | Wind turbine design classes I, II, III, Class T (typhoon), turbulence subclasses A+, A, B, C | Section 1.4 |
| **NREL Philippine Wind Atlas; DOE / World Bank (2022)** | Amihan/Habagat corridors, 178 GW offshore technical potential (18 GW fixed, 160 GW floating), Class T requirement | Sections 1.1, 6.2 |
| **Capote & Mandawe (Ch. 13, p. 566); Agulan L9.0 (slides 40–59)** | Wind kinetic power $KE_{\text{air}} = \frac{1}{2}\rho A V^3$, turbine parts, HAWT/VAWT classification (cross-linked to [[Non-conventional and Nuclear Power Plants]]) | Sections 3, 5.1 |

### Figure inventory

| Figure File | Section | Source / Data Basis |
|---|---|---|
| `re-wind-01-wind-shear-profiles.webp` | Section 1 | Computed in Python from Hellmann Power Law ($\alpha = 0.10, 0.16, 0.25$) and Log Law ($z_0 = 0.05\ \text{m}$) at $V_{10} = 5.8\ \text{m/s}$ (Worked Example 1) |
| `re-wind-02-weibull-rayleigh-pdf.webp` | Section 2 | Computed in Python for Weibull $k = 1.5, 2.0, 2.4, 3.0$ at fixed $\bar{V} = 8.0\ \text{m/s}$, $\rho = 1.18\ \text{kg/m}^3$ (Worked Example 2) |
| `re-wind-03-actuator-disk-betz.webp` | Section 3 | Drawn in Python from 1D actuator disk momentum theory, $C_p = 4a(1-a)^2$, and $C_T = 4a(1-a)$ (Manwell 2e, Figs. 3.1 and 3.2) |
| `re-wind-04-bem-cp-lambda.webp` | Section 4 | Drawn in Python from BEM airfoil velocity/force triangle and representative $C_p$-$\lambda$ rotor curves (Manwell 2e, Figs. 3.10 and 3.21) |
| `re-wind-05-power-curve-control.webp` | Section 5 | Computed in Python for a 3.0 MW HAWT ($V_{\text{ci}} = 3.5$, $V_r = 12$, $V_{\text{co}} = 25\ \text{m/s}$) showing active pitch vs. passive stall (Masters 2e, Sec. 6.8) |
| `re-wind-06-jensen-wake-layout.webp` | Section 6 | Computed in Python from Jensen linear wake model ($C_T = 0.80$, onshore $k_w = 0.075$ vs. offshore $k_w = 0.040$, Worked Example 6) |
