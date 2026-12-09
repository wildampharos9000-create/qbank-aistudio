---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: "Renewable Energy and Energy Management"
topic: "Solar energy engineering"
subtopic:
  - "Solar Resource & Geometry"
  - "Solar Photovoltaics (PV)"
  - "Solar Thermal & CSP"
semester: "3rd Year - 2nd Semester"
board-subject: PIPE
status: unread
concepts:
  - Solar constant, extraterrestrial irradiance, and atmospheric attenuation
  - Air mass (AM0, AM1.0, AM1.5G) and Standard Test Conditions (STC)
  - Beam (DNI), diffuse (DHI), ground-reflected, and global horizontal irradiance (GHI)
  - Pyranometers, pyrheliometers, and solar resource instrumentation
  - Earth-sun geometry: latitude, declination, equation of time, hour angle, altitude, zenith, and azimuth
  - Sunrise/sunset hour angle, day length, incidence angle, and Liu-Jordan tilted-surface model
  - Fixed-tilt optimization for Philippine latitudes
  - Photovoltaic p-n junction physics, band gap, and Shockley-Queisser limit
  - Single-diode model, I-V and P-V curves, Fill Factor, and conversion efficiency
  - Irradiance and NOCT cell temperature derating, and Maximum Power Point Tracking (MPPT)
  - Crystalline silicon, thin-film, and tandem PV module technologies
  - Grid-tied, off-grid, and hybrid PV architectures, inverter topologies, and RA 9513 Net Metering
  - Series-parallel string sizing using cold Voc and hot Vmp voltage limits
  - IEC 61724 Reference Yield, Final Yield, Performance Ratio (PR), and Capacity Factor
  - Flat-plate and evacuated-tube solar thermal collectors and Hottel-Whillier-Bliss equation
  - Collector efficiency curve, stagnation temperature, and solar water heating loops
  - Concentrating Solar Power (CSP): concentration ratio, optical efficiency, and receiver heat loss
  - Parabolic trough, linear Fresnel, solar power tower, parabolic dish-Stirling, and molten-salt TES
sources:
  - "Duffie, Beckman, & Blair, Solar Engineering of Thermal Processes, Photovoltaics and Wind (5th ed.), Chs. 1, 2, 6, 7, 17, 23"
  - "Masters, Renewable and Efficient Electric Power Systems (2nd ed.), Chs. 4, 5, 7"
  - "Kalogirou, Solar Energy Engineering: Processes and Systems (2nd ed.), Chs. 2, 3, 9, 10"
  - "IEC 61724-1:2021 (Photovoltaic System Performance Monitoring) and IEEE 1547 (Interconnection)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 13 (pp. 565-566); Agulan L9.0 PS (p. 7)"
  - "DOE Philippines & World Bank Global Solar Atlas (Philippine GHI and PSH resource data)"
tags:
  - solar-energy-engineering
  - renewable-energy-and-energy-management
  - photovoltaics
  - solar-thermal
  - csp
  - hottel-whillier-bliss
  - solar-geometry
  - reading-pack
needs:
  - "[[Energy resources & Philippine framework]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---

# Solar energy engineering

> [!abstract] Overview
> - **Section 1** establishes solar radiation fundamentals, the solar constant ($1{,}367\ \text{W/m}^2$), air mass ($\text{AM1.5G}$), irradiance components ($\text{DNI}$, $\text{DHI}$, $\text{GHI}$), and field instruments (pyranometers and pyrheliometers), with Worked Example 1.
> - **Section 2** derives earth-sun geometry (declination, hour angle, altitude, zenith, day length) and computes irradiance on a tilted collector via the Liu-Jordan model for Philippine fixed-tilt arrays (Worked Example 2).
> - **Section 3** explains photovoltaic $p$-$n$ junction physics, I-V and P-V characteristic curves, Fill Factor, NOCT cell temperature derating, MPPT control, and module technologies (Worked Example 3).
> - **Section 4** covers PV system architecture, inverter topologies, cold-$V_{oc}$ and hot-$V_{mp}$ string sizing, and IEC 61724 Performance Ratio linked to RA 9513 Net Metering (Worked Example 4).
> - **Section 5** builds the thermal resistance model of flat-plate and evacuated-tube collectors, derives the Hottel-Whillier-Bliss equation and stagnation temperature, and compares collector efficiency curves (Worked Example 5).
> - **Section 6** analyzes Concentrating Solar Power (parabolic trough, linear Fresnel, solar power tower, and parabolic dish-Stirling), receiver radiation losses, optimal operating temperature, and two-tank molten-salt Thermal Energy Storage (Worked Example 6).
> - **Section 7, Solving Guide, and Appendices** provide seven folded self-checks, a 3-minute board solving guide, a consolidated formula sheet, twelve board traps, and the source index. Plant-level survey descriptions and basic collector balances live in [[Non-conventional and Nuclear Power Plants]].

**Sources.** Solar radiation, earth-sun geometry, flat-plate thermal analysis, and CSP thermodynamics follow John A. Duffie, William A. Beckman, and Nathan Blair, *Solar Engineering of Thermal Processes, Photovoltaics and Wind* (5th ed., cited as *Duffie & Beckman*), Soteris A. Kalogirou, *Solar Energy Engineering: Processes and Systems* (2nd ed., cited as *Kalogirou*), and Gilbert M. Masters, *Renewable and Efficient Electric Power Systems* (2nd ed., cited as *Masters*). PV system performance monitoring and grid interconnection follow *IEC 61724-1:2021* and *IEEE 1547*. Philippine board conventions and solar-constant splits are compared with *Capote & Mandawe, Power Plant Engineering Reviewer* (Ch. 13, pp. 565-566) and *Agulan L9.0 PS* (p. 7).

**How to read this pack.** Sections 1 and 2 build the input resource (how much sunlight hits a tilted surface at a given hour and latitude). Sections 3 and 4 convert that sunlight directly into electricity with photovoltaics. Sections 5 and 6 convert sunlight into thermal energy for water heating, process heat, and steam-cycle power generation. Read the physical hardware picture at the start of each section before working its numbered example.

**Assumed background.** Primary vs. secondary energy accounting, RA 9513 Net Metering ($\le 100\ \text{kW}$), capacity factor, and LCOE from [[Energy resources & Philippine framework]]; conduction resistance networks, convection film coefficients, Stefan-Boltzmann radiation ($Q = \varepsilon\sigma A(T_1^4 - T_2^4)$), and heat exchangers from [[Conduction, Convection, Radiation and Heat Exchangers]]. Introductory descriptions of solar plants and simple collector heat balances appear in [[Non-conventional and Nuclear Power Plants]].

---

## 1. Solar resource and radiation fundamentals

Every solar installation begins with the same external energy input: electromagnetic radiation emitted by the sun's photosphere at an effective blackbody temperature near $5{,}778\ \text{K}$. At the average Earth-Sun distance of one astronomical unit ($1.496 \times 10^{11}\ \text{m}$), this flux arrives outside Earth's atmosphere as a nearly parallel beam. Before that beam reaches a rooftop panel or a thermal collector tube, atmospheric gases (ozone, water vapor, carbon dioxide), aerosols, and clouds absorb part of the spectrum and scatter another part across the sky dome.

> [!info] Solar constant ($G_{sc}$)
> The **solar constant** is the solar irradiance received on a unit surface area held perpendicular to the sun's rays at the top of Earth's atmosphere at the mean Earth-Sun distance. The World Meteorological Organization (WMO) and *Duffie & Beckman* adopt **$G_{sc} = 1{,}367\ \text{W/m}^2$** *(Duffie & Beckman Ch. 1, p. 6; Masters Ch. 4, p. 158)*.[^solar-constant]
>
> Units: $\text{W/m}^2$ (power per unit area, also called **irradiance**). Integrating irradiance over time gives **irradiation** or **insolation** ($H$, in $\text{kWh/m}^2$ or $\text{MJ/m}^2$).

Because Earth's orbit is slightly elliptical, the Earth-Sun distance varies by about $\pm 1.7\%$ over the year, reaching perihelion (closest approach) in early January and aphelion (farthest point) in early July. The **extraterrestrial normal irradiance** $G_{on}$ on day number $n$ ($n = 1$ for January 1, $n = 365$ for December 31) follows the inverse-square law *(Duffie & Beckman Ch. 1, p. 9)*:

$$G_{on} = G_{sc} \left[ 1 + 0.033 \cos\left( \frac{360\,n}{365} \right) \right]$$

The cosine argument is evaluated in degrees, so $G_{on}$ peaks at $1{,}412\ \text{W/m}^2$ in early January and dips to $1{,}322\ \text{W/m}^2$ in early July.

![[re-sol-01-air-mass-radiation-components.webp|540]]
*Left: atmospheric path length and Air Mass geometry comparing zenith overhead ($\text{AM} = 1.0$) against the standard $\text{AM1.5}$ slant path ($\theta_z = 48.2^\circ$). Right: decomposition of solar radiation incident on a tilted collector into direct beam, sky diffuse, and ground-reflected components. Data basis: Duffie & Beckman Ch. 1 and Masters Ch. 4.*

### 1.1 Air mass and Standard Test Conditions

As the sun drops lower toward the horizon, its rays travel through a thicker slice of atmosphere, which increases scattering and absorption. Engineers quantify this path length with **Air Mass ($\text{AM}$)**.

> [!info] Air Mass ($\text{AM}$)
> **Air Mass** is the ratio of the optical path length of the sun's beam through the atmosphere to the vertical path length when the sun sits directly overhead at the zenith ($\theta_z = 0^\circ$) *(Duffie & Beckman Ch. 1, p. 10; Masters Ch. 4, p. 160)*:
>
> Formula: $\text{AM} = \frac{1}{\cos\theta_z}$ (accurate within $0.3\%$ for $\theta_z \le 70^\circ$)
>
> For low sun angles ($\theta_z > 70^\circ$), Earth's curvature matters and the Kasten-Young (1989) correction applies: $\text{AM} = \left[\cos\theta_z + 0.50572\,(96.07995 - \theta_z)^{-1.6364}\right]^{-1}$.

Three reference air-mass spectra anchor solar engineering:
- **$\text{AM0}$:** Outside Earth's atmosphere ($1{,}367\ \text{W/m}^2$), used for spacecraft and satellite arrays.
- **$\text{AM1.0}$:** Sun directly overhead at sea level ($\theta_z = 0^\circ$).
- **$\text{AM1.5G}$:** Global spectrum at $\theta_z = 48.2^\circ$ ($\text{AM} = 1/\cos 48.2^\circ = 1.50$), normalized to **$G_{\text{STC}} = 1{,}000\ \text{W/m}^2$**. Together with a cell temperature of **$T_c = 25{}^\circ\text{C}$**, $\text{AM1.5G}$ defines **Standard Test Conditions (STC)** for rating every commercial PV module *(Masters Ch. 5, p. 221)*.

> [!tip] Quick fact
> **Peak Sun Hours (PSH)** converts daily solar irradiation into an equivalent number of hours at $1{,}000\ \text{W/m}^2$ ($1\ \text{kW/m}^2$). A Philippine site receiving $5.1\ \text{kWh/m}^2\cdot\text{day}$ has **$5.1\ \text{PSH/day}$** (roughly $1{,}860\ \text{PSH/yr}$). Typical Philippine annual GHI ranges from **$4.5$ to $5.5\ \text{kWh/m}^2\cdot\text{day}$**, peaking during the dry Amihan/summer months (March to May) and dipping during the Habagat monsoon (July to September) *(DOE Philippines / Global Solar Atlas)*.

### 1.2 Irradiance components and field measurement

Sunlight arriving at ground level splits into three physical streams:
1. **Direct Normal Irradiance ($\text{DNI}$ or $G_{bn}$):** Unscattered beam radiation measured on a plane always perpendicular to the sun's rays. Only $\text{DNI}$ can be focused by mirrors or lenses in Concentrating Solar Power (CSP) systems.
2. **Diffuse Horizontal Irradiance ($\text{DHI}$ or $G_d$):** Radiation scattered by air molecules, aerosols, and clouds that arrives on a horizontal plane from the entire sky hemisphere.
3. **Ground-Reflected Irradiance:** Radiation reflected onto a tilted collector from surrounding terrain, governed by ground **albedo** $\rho_g$ (typically $0.20$ for grass, soil, and concrete; $0.60$ to $0.80$ for fresh snow).

On a **horizontal surface**, ground reflection is zero and the beam projection onto the horizontal is $\text{DNI}\cos\theta_z$, giving the **Global Horizontal Irradiance ($\text{GHI}$)** identity *(Duffie & Beckman Ch. 1, p. 11)*:

$$\text{GHI} = \text{DNI}\cos\theta_z + \text{DHI}$$

To measure these streams in the field, meteorological stations and solar farms install two distinct optical sensors:
- **Pyranometer:** A flat horizontal sensor enclosed under two concentric hemispherical glass domes that admit radiation across a $180^\circ$ field of view (wavelengths $0.3$ to $3.0\ \mu\text{m}$). Inside, a blackened thermopile generates a millivolt signal proportional to the temperature difference between the absorbing disk and the shaded housing, measuring **$\text{GHI}$** (or Plane-of-Array irradiance $G_T$ when mounted parallel to a tilted PV rack). Lower-cost silicon-photodiode pyranometers respond faster but carry spectral errors under heavy cloud cover. Adding a narrow shadow ring blocks the direct beam so a second pyranometer measures **$\text{DHI}$** *(Kalogirou Ch. 2, pp. 106-109)*.
- **Pyrheliometer:** A long blackened collimating tube with a narrow aperture angle (typically $5^\circ$) mounted on a two-axis solar tracker. Because its walls block diffuse sky light, its internal thermopile measures **$\text{DNI}$** alone *(Kalogirou Ch. 2, p. 108)*.

> [!tip] Quick fact
> Match the instrument to the irradiance stream on board theory questions: a **pyranometer** (hemispherical glass dome, $180^\circ$ view) measures **global (beam + diffuse)** irradiance; a **pyrheliometer** (tracking collimator tube, $\sim 5^\circ$ view) measures **direct normal (beam)** irradiance only.

> [!example] Worked Example 1. Extraterrestrial irradiance, Air Mass, and GHI
> On April 15 (day $n = 105$), a solar monitoring station in Central Luzon records a solar zenith angle $\theta_z = 35.0^\circ$, a pyrheliometer reading of $\text{DNI} = 780\ \text{W/m}^2$, and a shaded-pyranometer reading of $\text{DHI} = 145\ \text{W/m}^2$. Compute:
> (a) the extraterrestrial normal irradiance $G_{on}$;
> (b) the Air Mass $\text{AM}$; and
> (c) the Global Horizontal Irradiance $\text{GHI}$.
>
> **Basis:** WMO solar constant $G_{sc} = 1{,}367\ \text{W/m}^2$; simple flat-atmosphere Air Mass applies since $\theta_z = 35.0^\circ \le 70^\circ$.
>
> **Step 1 (Extraterrestrial normal irradiance)**
> $$G_{on} = G_{sc} \left[ 1 + 0.033 \cos\left( \frac{360\,n}{365} \right) \right]$$
> $G_{on} = 1{,}367\ \text{W/m}^2 \times \left[ 1 + 0.033 \cos\left( \frac{360 \times 105}{365} \right) \right]$
> $G_{on} = 1{,}367\ \text{W/m}^2 \times \left[ 1 + 0.033 \cos(103.56^\circ) \right]$
> $G_{on} = 1{,}367\ \text{W/m}^2 \times (1 - 0.007737) = 1{,}356.4\ \text{W/m}^2$
>
> **Step 2 (Air Mass)**
> $$\text{AM} = \frac{1}{\cos\theta_z}$$
> $\text{AM} = \frac{1}{\cos(35.0^\circ)} = \frac{1}{0.81915} = 1.221$
> *(The Kasten-Young correction gives $1.220$, a difference of $0.08\%$.)*
>
> **Step 3 (Global Horizontal Irradiance)**
> $$\text{GHI} = \text{DNI}\cos\theta_z + \text{DHI}$$
> $\text{GHI} = (780\ \text{W/m}^2)\cos(35.0^\circ) + 145\ \text{W/m}^2$
> $\text{GHI} = 638.9\ \text{W/m}^2 + 145\ \text{W/m}^2 = 783.9\ \text{W/m}^2$
>
> > [!success] Answer
> > **(a)** $G_{on} = 1{,}356.4\ \text{W/m}^2$; **(b)** $\text{AM} = 1.22$; **(c)** $\text{GHI} = 783.9\ \text{W/m}^2$.

---

## 2. Solar geometry and tilt optimization

A fixed solar panel bolted to a roof cannot chase the sun across the sky. To predict how much power that panel produces at 10:00 AM in December versus noon in June, an engineer must translate a calendar date and clock time into the exact angle between the sun's rays and the normal to the collector plate.

### 2.1 Fundamental Earth-Sun angles

Four angles specify the sun's position relative to any point on Earth *(Duffie & Beckman Ch. 1, pp. 13-16; Masters Ch. 4, pp. 166-176)*:

> [!info] Latitude ($\phi$), Declination ($\delta$), and Hour Angle ($\omega$)
> - **Latitude ($\phi$):** Angular location north (positive) or south (negative) of the equator, $-90^\circ \le \phi \le +90^\circ$. For Cabanatuan City (NEUST), $\phi \approx +15.5^\circ\text{N}$; for Metro Manila, $\phi \approx +14.6^\circ\text{N}$.
> - **Solar Declination ($\delta$):** Angular position of the sun at solar noon relative to the equatorial plane, caused by Earth's $23.45^\circ$ axial tilt. It varies from $-23.45^\circ$ on December 21 (winter solstice) to $0^\circ$ at the equinoxes (March 21, September 21) to $+23.45^\circ$ on June 21 (summer solstice). Cooper's equation gives:
>   $$\delta = 23.45^\circ \sin\left[ \frac{360\,(284 + n)}{365} \right]$$
> - **Hour Angle ($\omega$):** Angular displacement of the sun east or west of the local meridian due to Earth's $15^\circ/\text{h}$ rotation. By convention, **morning is negative, solar noon is $0^\circ$, and afternoon is positive**:
>   $$\omega = 15^\circ (\text{ST} - 12)$$
>   where $\text{ST}$ is **Local Solar Time** in decimal hours.

Local Solar Time ($\text{ST}$) differs from standard wristwatch time ($\text{Clock Time}$) because a time zone spans $15^\circ$ of longitude and Earth's orbital speed varies slightly over the year *(Duffie & Beckman Ch. 1, p. 11)*:

$$\text{ST} = \text{Clock Time} + \frac{4\,(L_{\text{loc}} - L_{\text{st}}) + E}{60}$$

where $L_{\text{loc}}$ is local longitude (positive east for East Asia/Philippines, e.g., $120.97^\circ\text{E}$ for Cabanatuan), $L_{\text{st}}$ is the standard time meridian ($120^\circ\text{E}$ for Philippine Standard Time, $\text{UTC}+8$), the factor $4\ \text{min/deg}$ converts longitude to minutes, and $E$ is the **Equation of Time** in minutes (ranging roughly from $-14$ to $+16\ \text{min}$): $E = 9.87\sin(2B) - 7.53\cos(B) - 1.5\sin(B)$ with $B = \frac{360(n-81)}{364}$ in degrees.

### 2.2 Sun position in the sky and day length

From spherical trigonometry, the **solar altitude angle** $\alpha_s$ (elevation above the horizon) and its complement the **solar zenith angle** $\theta_z = 90^\circ - \alpha_s$ satisfy *(Duffie & Beckman Ch. 1, p. 15)*:

$$\sin\alpha_s = \cos\theta_z = \sin\phi\sin\delta + \cos\phi\cos\delta\cos\omega$$

At **solar noon** ($\omega = 0^\circ$), this simplifies to $\alpha_{s,\text{noon}} = 90^\circ - |\phi - \delta|$. At sunrise and sunset, $\alpha_s = 0^\circ$ ($\cos\theta_z = 0$), which yields the **sunset hour angle** $\omega_s$ and **day length** $N$ *(Duffie & Beckman Ch. 1, p. 17)*:

$$\cos\omega_s = -\tan\phi\tan\delta, \qquad N = \frac{2}{15}\,\omega_s$$

with $\omega_s$ in degrees and $N$ in hours. The **solar azimuth angle** $\gamma_s$ (compass displacement of the sun from true south in the Northern Hemisphere, negative east of south and positive west of south) satisfies $\sin\gamma_s = \frac{\cos\delta\sin\omega}{\cos\alpha_s}$.

![[re-sol-02-solar-geometry-sun-path.webp|540]]
*Left: solar altitude curves across the day for Cabanatuan City ($\phi = 15.5^\circ\text{N}$) on the solstices and equinoxes, with Worked Example 2 plotted at 10:00 AM. Right: beam tilt factor $R_b$ versus south-facing collector tilt angle $\beta$ across seasons; the shaded band shows the practical Philippine fixed-tilt range ($10^\circ$ to $16^\circ$). Computed from Cooper's declination and Duffie & Beckman Ch. 1 relations.*

### 2.3 Tilted-surface irradiance and Philippine tilt optimization

When a flat collector is tilted at angle $\beta$ from the horizontal and oriented at surface azimuth $\gamma$ (where $\gamma = 0^\circ$ faces due south in the Northern Hemisphere), the beam radiation strikes it at the **angle of incidence** $\theta$. For a **due-south surface** ($\gamma = 0^\circ$) in the Northern Hemisphere, tilting by $\beta$ has the exact geometric effect of moving a horizontal plane $\beta$ degrees closer to the equator (effective latitude $\phi - \beta$) *(Duffie & Beckman Ch. 1, p. 15)*:

$$\cos\theta = \sin(\phi - \beta)\sin\delta + \cos(\phi - \beta)\cos\delta\cos\omega$$

The **beam geometric tilt factor** $R_b$ is the ratio of beam irradiance on the tilted plane to beam irradiance on a horizontal plane:

$$R_b = \frac{\cos\theta}{\cos\theta_z}$$

Using the **Liu-Jordan isotropic sky model**, total Plane-of-Array irradiance $G_T$ sums the tilted beam, sky diffuse (weighted by the sky view factor $\frac{1+\cos\beta}{2}$), and ground-reflected (weighted by the ground view factor $\frac{1-\cos\beta}{2}$) streams *(Duffie & Beckman Ch. 2, p. 94)*:

$$G_T = G_b R_b + G_d\left(\frac{1 + \cos\beta}{2}\right) + G\,\rho_g\left(\frac{1 - \cos\beta}{2}\right)$$

where $G_b = \text{DNI}\cos\theta_z$ is horizontal beam irradiance, $G_d = \text{DHI}$ is horizontal diffuse irradiance, and $G = G_b + G_d = \text{GHI}$.

> [!tip] Quick fact
> **Fixed-tilt rule for the Philippines ($\phi \approx 5^\circ\text{N}$ to $19^\circ\text{N}$):** Face fixed arrays **due south** ($\gamma = 0^\circ$) at a tilt angle **$\beta \approx 0.8\phi$ to $\phi$** for maximum annual yield. Near the equator (Mindanao, $\phi \approx 7^\circ\text{N}$), installers still use a **minimum tilt of $10^\circ$ to $15^\circ$** so tropical rain washes dust and bird droppings off the glass (self-cleaning) and prevents water pooling at the bottom frame.

> [!example] Worked Example 2. Solar geometry and tilted irradiance in Cabanatuan, Philippines
> A fixed solar array in Cabanatuan City ($\phi = 15.5^\circ\text{N}$) faces due south ($\gamma = 0^\circ$) at a tilt angle of $\beta = 15.0^\circ$. On December 21 ($n = 355$) at 10:00 AM local solar time, horizontal measurements give beam irradiance $G_b = 520\ \text{W/m}^2$ and diffuse irradiance $G_d = 130\ \text{W/m}^2$ (total $\text{GHI} = 650\ \text{W/m}^2$), with ground albedo $\rho_g = 0.20$. Calculate:
> (a) the solar declination $\delta$, altitude $\alpha_s$, zenith angle $\theta_z$, and day length $N$;
> (b) the angle of incidence $\theta$ and beam tilt factor $R_b$; and
> (c) the total Plane-of-Array irradiance $G_T$ using the Liu-Jordan isotropic sky model.
>
> **Basis:** Cooper's declination equation; due-south Northern Hemisphere tilt formula ($\gamma = 0^\circ$); isotropic sky and ground reflectance.
>
> **Step 1 (Declination and hour angle)**
> $$\delta = 23.45^\circ \sin\left[\frac{360(284 + 355)}{365}\right]$$
> $\delta = 23.45^\circ \sin(630.25^\circ) = 23.45^\circ \sin(270.25^\circ) = -23.45^\circ$
> $\omega = 15^\circ(10.0 - 12.0) = -30.0^\circ$
>
> **Step 2 (Solar altitude, zenith angle, and day length)**
> $$\sin\alpha_s = \cos\theta_z = \sin(15.5^\circ)\sin(-23.45^\circ) + \cos(15.5^\circ)\cos(-23.45^\circ)\cos(-30.0^\circ)$$
> $\sin\alpha_s = (0.26724)(-0.39795) + (0.96363)(0.91741)(0.86603) = -0.10635 + 0.76560 = 0.65926$
> $\alpha_s = \arcsin(0.65926) = 41.24^\circ$
> $\theta_z = 90^\circ - 41.24^\circ = 48.76^\circ$
> $\cos\omega_s = -\tan(15.5^\circ)\tan(-23.45^\circ) = -(0.27732)(-0.43378) = 0.12030$
> $\omega_s = \arccos(0.12030) = 83.09^\circ$
> $N = \frac{2}{15}(83.09^\circ) = 11.08\ \text{h}$
>
> **Step 3 (Incidence angle and beam tilt factor)**
> For $\gamma = 0^\circ$, $\phi - \beta = 15.5^\circ - 15.0^\circ = 0.5^\circ$:
> $$\cos\theta = \sin(0.5^\circ)\sin(-23.45^\circ) + \cos(0.5^\circ)\cos(-23.45^\circ)\cos(-30.0^\circ)$$
> $\cos\theta = (0.008727)(-0.39795) + (0.99996)(0.91741)(0.86603) = -0.00347 + 0.79447 = 0.79100$
> $\theta = \arccos(0.79100) = 37.72^\circ$
> $R_b = \frac{\cos\theta}{\cos\theta_z} = \frac{0.79100}{0.65926} = 1.200$
>
> **Step 4 (Total tilted irradiance via Liu-Jordan model)**
> $$G_T = G_b R_b + G_d\left(\frac{1+\cos\beta}{2}\right) + G\rho_g\left(\frac{1-\cos\beta}{2}\right)$$
> $G_{\text{beam},T} = (520\ \text{W/m}^2)(1.1998) = 623.9\ \text{W/m}^2$
> $G_{\text{diff},T} = (130\ \text{W/m}^2)\left(\frac{1 + \cos 15^\circ}{2}\right) = (130)(0.98296) = 127.8\ \text{W/m}^2$
> $G_{\text{refl},T} = (650\ \text{W/m}^2)(0.20)\left(\frac{1 - \cos 15^\circ}{2}\right) = (130)(0.01704) = 2.2\ \text{W/m}^2$
> $G_T = 623.9 + 127.8 + 2.2 = 753.9\ \text{W/m}^2$
>
> > [!success] Answer
> > **(a)** $\delta = -23.45^\circ$, $\alpha_s = 41.24^\circ$, $\theta_z = 48.76^\circ$, $N = 11.08\ \text{h}$; **(b)** $\theta = 37.72^\circ$, $R_b = 1.200$; **(c)** $G_T = 753.9\ \text{W/m}^2$ (a $16\%$ gain over the $650\ \text{W/m}^2$ horizontal reading).

---

## 3. Solar photovoltaic physics and module technologies

A commercial photovoltaic (PV) module is a rigid, weatherproof laminate roughly $2.3\ \text{m} \times 1.1\ \text{m}$ in size and $25\text{--}30\ \text{kg}$ in mass. From front to back, it stacks low-iron tempered glass (impact protection and high transmittance), an ethylene-vinyl acetate (EVA) encapsulant layer, $60$ to $144$ thin crystalline silicon wafers soldered in series with silver grid fingers and busbars, a second EVA layer, a polymer backsheet (or rear glass in bifacial modules), and an anodized aluminum frame. On the rear sits a sealed junction box housing **bypass diodes** that route current around shaded cells so a single shaded cell cannot overheat (hot-spot failure) or drag down an entire string.

### 3.1 Semiconductor $p$-$n$ junction physics and conversion limits

Each silicon wafer is a large-area **semiconductor $p$-$n$ junction diode** *(Masters Ch. 5, pp. 206-214; [[Non-conventional and Nuclear Power Plants]])*. The thin top layer ($n$-type) is doped with phosphorus (five valence electrons, donating free electrons), while the thicker base ($p$-type) is doped with boron (three valence electrons that leave mobile holes). At the boundary between them, electrons diffuse into the $p$-side and holes into the $n$-side, leaving behind fixed charged ions that create a permanent **built-in electric field** across the depletion region.

When sunlight enters the silicon, each photon carries energy $E = \frac{hc}{\lambda}$, where $h = 6.626 \times 10^{-34}\ \text{J}\cdot\text{s}$ is Planck's constant, $c = 2.998 \times 10^8\ \text{m/s}$ is the speed of light, and $\lambda$ is wavelength. For crystalline silicon, the **band gap energy** is **$E_g \approx 1.12\ \text{eV}$** (corresponding to $\lambda_{\max} = \frac{hc}{E_g} \approx 1{,}107\ \text{nm}$ in the near-infrared).
- Photons with $E < E_g$ ($\lambda > 1{,}107\ \text{nm}$) pass straight through the silicon without freeing an electron (transmission loss).
- Photons with $E \ge E_g$ excite an electron from the valence band to the conduction band to form an **electron-hole pair**. Any excess photon energy above $E_g$ dissipates immediately as lattice heat (**thermalization loss**).
- The built-in electric field sweeps freed electrons to the $n$-type front contact and holes to the $p$-type back contact. This separation establishes a DC voltage of about $0.5\text{--}0.7\ \text{V}$ per cell.

Because every single-junction semiconductor suffers both sub-bandgap transmission and above-bandgap thermalization, its thermodynamic ceiling under unconcentrated sunlight is the **Shockley-Queisser limit**: approximately **$33.7\%$** for a single-junction silicon cell at $E_g = 1.12\ \text{eV}$ *(Masters Ch. 5, p. 212)*.

> [!tip] Quick fact
> A single crystalline silicon PV cell produces an open-circuit voltage of roughly **$0.6\text{--}0.7\ \text{V}$** regardless of its area; making the cell larger increases its **current** ($I_{sc}$), while wiring cells in **series** increases **voltage** (e.g., 72 full cells or 144 half-cut cells in two parallel halves yield $V_{oc} \approx 49\text{--}50\ \text{V}$).

### 3.2 Single-diode model and I-V characteristic curves

Electrically, a PV cell behaves as a light-generated current source $I_L$ in parallel with a $p$-$n$ junction diode, degraded by an internal **series resistance** $R_s$ (metallization, solder, and semiconductor bulk resistance) and a **shunt resistance** $R_{sh}$ (leakage currents across junction defects) *(Duffie & Beckman Ch. 23, p. 746; Masters Ch. 5, p. 225)*:

$$I = I_L - I_0 \left[ \exp\left(\frac{q(V + I R_s)}{n k_B T}\right) - 1 \right] - \frac{V + I R_s}{R_{sh}}$$

where $I_0$ is the dark saturation current, $q = 1.602 \times 10^{-19}\ \text{C}$ is elementary charge, $k_B = 1.381 \times 10^{-23}\ \text{J/K}$ is Boltzmann's constant, $n$ is the diode ideality factor ($1$ to $2$), and $T$ is cell temperature in kelvin.

Plotting terminal current $I$ and electrical power $P = V I$ against voltage $V$ yields the **I-V and P-V characteristic curves** (Figure 3), defined by four nameplate coordinates:

> [!info] Key PV curve parameters and Fill Factor ($\text{FF}$)
> - **Short-Circuit Current ($I_{sc}$):** Maximum current at $V = 0$ (zero external resistance). Directly proportional to irradiance $G_T$.
> - **Open-Circuit Voltage ($V_{oc}$):** Maximum voltage at $I = 0$ (open terminals). Varies only logarithmically with irradiance, but drops sharply with rising cell temperature.
> - **Maximum Power Point ($\text{MPP}$):** The unique knee $(V_{mp}, I_{mp})$ where $P_{mp} = V_{mp} I_{mp}$ reaches its peak.
> - **Fill Factor ($\text{FF}$):** Measures how "square" the I-V curve is, comparing actual peak power against the theoretical rectangle $V_{oc} I_{sc}$ *(Masters Ch. 5, p. 224)*:
>   $$\text{FF} = \frac{P_{mp}}{V_{oc} I_{sc}} = \frac{V_{mp} I_{mp}}{V_{oc} I_{sc}}$$
>   Commercial crystalline silicon modules achieve $\text{FF} = 0.75\text{--}0.82$. Higher $R_s$ or lower $R_{sh}$ rounds off the knee and lowers $\text{FF}$.
> - **Conversion Efficiency ($\eta_{\text{PV}}$):** Ratio of electrical power output to incident solar power on module area $A_m$:
>   $$\eta_{\text{PV}} = \frac{P_{mp}}{G_T A_m} = \frac{V_{oc} I_{sc}\,\text{FF}}{G_T A_m}$$

![[re-sol-03-pv-iv-pv-curves.webp|540]]
*Left: I-V (solid/dashed) and P-V (dash-dot) curves for a 550 Wp monocrystalline module at $25{}^\circ\text{C}$ across three irradiance levels; the red dot marks the STC Maximum Power Point ($41.9\ \text{V}$, $13.1\ \text{A}$). Right: effect of rising cell temperature at $1{,}000\ \text{W/m}^2$, illustrating the sharp drop in $V_{oc}$ and $P_{mp}$ despite a tiny rise in $I_{sc}$. Data basis: single-diode model parameterized to a 550 Wp PERC module.*

### 3.3 Temperature derating (NOCT) and Maximum Power Point Tracking (MPPT)

A dark silicon module sitting on a galvanized-iron roof in Nueva Ecija at $35{}^\circ\text{C}$ ambient air does not stay at $25{}^\circ\text{C}$; it absorbs roughly $80\%$ of incident solar energy as waste heat and commonly reaches $60{}^\circ\text{C}$ to $70{}^\circ\text{C}$. Engineers estimate operating cell temperature $T_c$ from the module's **Nominal Operating Cell Temperature ($\text{NOCT}$)**, defined as the equilibrium cell temperature at $G = 800\ \text{W/m}^2$, $T_a = 20{}^\circ\text{C}$, and $1\ \text{m/s}$ wind *(Masters Ch. 5, p. 244)*:[^noct-nmot]

$$T_c = T_a + \left(\frac{\text{NOCT} - 20}{800}\right) G_T$$

As cell temperature rises, silicon's band gap narrows slightly; $I_{sc}$ rises marginally ($+0.04\%$ to $+0.06\%/{}^\circ\text{C}$) while $I_0$ increases exponentially and pulls $V_{oc}$ down strongly ($-0.25\%$ to $-0.35\%/{}^\circ\text{C}$). The net effect is a **negative power temperature coefficient** $\gamma_P$ (typically $-0.30\%$ to $-0.45\%/{}^\circ\text{C}$ for crystalline silicon):

$$P_{\text{op}} = P_{mp,\text{STC}} \left(\frac{G_T}{G_{\text{STC}}}\right) \left[ 1 + \gamma_P (T_c - 25) \right]$$

Because $V_{mp}$ shifts continuously with clouds and roof temperature, connecting a PV array directly to a fixed-voltage battery or load forces operation away from the knee of the I-V curve. A **Maximum Power Point Tracker (MPPT)** is a high-frequency DC-DC converter inside the inverter or charge controller that continuously adjusts its duty cycle so the apparent load resistance seen by the array matches $R_{mp} = V_{mp}/I_{mp}$. Two algorithms dominate practice:
- **Perturb and Observe (P&O):** Nudges operating voltage by $\Delta V$ and checks the sign of $\Delta P$; if power increased, it keeps stepping in the same direction and settles into a small oscillation around the peak.
- **Incremental Conductance (IncCond):** Uses the exact calculus condition $\frac{dP}{dV} = I + V\frac{dI}{dV} = 0$ (meaning $\frac{dI}{dV} = -\frac{I}{V}$ at MPP). This responds faster under passing clouds and avoids steady-state oscillation.

### 3.4 PV cell technologies

| Technology | Commercial Module $\eta_{\text{STC}}$ | Temp. Coeff. $\gamma_P$ ($\%/{}^\circ\text{C}$) | Construction & Practical Engineering Trade-offs |
|---|---|---|---|
| **Monocrystalline Si (PERC / TOPCon / HJT)** | $20\%\text{--}23.5\%$ | $-0.26$ to $-0.35$ | Single-crystal Czochralski ingot; highest efficiency per $\text{m}^2$, dominant in rooftop and utility deployments; $n$-type TOPCon/HJT have lower heat loss |
| **Polycrystalline (Multicrystalline) Si** | $16\%\text{--}18.5\%$ | $-0.38$ to $-0.42$ | Cast square ingots with grain boundaries that increase recombination; older budget option largely displaced by mono-Si |
| **Thin-Film CdTe** | $17\%\text{--}19.5\%$ | $-0.20$ to $-0.25$ | Micron-thick cadmium telluride on glass; superior hot-climate and low-light retention; widely used in utility desert farms; requires end-of-life Cd recycling |
| **Thin-Film CIGS / a-Si** | $12\%\text{--}16\%$ (CIGS); $6\%\text{--}9\%$ (a-Si) | $-0.20$ to $-0.35$ | Flexible substrates possible; lower areal efficiency requires larger roof/land footprint |
| **Perovskite / Si Tandem (emerging)** | $28\%\text{--}33\%$ (lab/pilot) | $-0.20$ to $-0.30$ | Stacks a wide-bandgap top cell over a Si bottom cell to bypass the single-junction Shockley-Queisser limit; long-term moisture stability still maturing |

> [!example] Worked Example 3. PV module Fill Factor, STC efficiency, and Philippine NOCT derating
> A $550\ \text{W}_p$ monocrystalline silicon PV module has dimensions $2.278\ \text{m} \times 1.134\ \text{m}$, $\text{NOCT} = 45.0{}^\circ\text{C}$, power temperature coefficient $\gamma_P = -0.35\%/{}^\circ\text{C}$, and STC ratings $V_{oc} = 49.8\ \text{V}$, $I_{sc} = 13.98\ \text{A}$, $V_{mp} = 41.9\ \text{V}$, and $I_{mp} = 13.13\ \text{A}$. Compute:
> (a) the exact STC peak power, Fill Factor, and STC conversion efficiency; and
> (b) the operating cell temperature $T_c$, actual DC power output $P_{\text{op}}$, and operating efficiency on a Philippine midday roof with $G_T = 900\ \text{W/m}^2$ and ambient air $T_a = 35.0{}^\circ\text{C}$.
>
> **Basis:** $G_{\text{STC}} = 1{,}000\ \text{W/m}^2$, $T_{\text{STC}} = 25.0{}^\circ\text{C}$; NOCT linear cell-temperature model; MPPT operation.
>
> **Step 1 (STC peak power, Fill Factor, and STC efficiency)**
> $P_{mp,\text{STC}} = V_{mp} I_{mp} = (41.9\ \text{V})(13.13\ \text{A}) = 550.15\ \text{W}$
> $$\text{FF} = \frac{P_{mp,\text{STC}}}{V_{oc} I_{sc}}$$
> $\text{FF} = \frac{550.15\ \text{W}}{(49.8\ \text{V})(13.98\ \text{A})} = \frac{550.15}{696.20} = 0.7902\ (79.0\%)$
> $A_m = (2.278\ \text{m})(1.134\ \text{m}) = 2.5833\ \text{m}^2$
> $$\eta_{\text{STC}} = \frac{P_{mp,\text{STC}}}{G_{\text{STC}} A_m}$$
> $\eta_{\text{STC}} = \frac{550.15\ \text{W}}{(1{,}000\ \text{W/m}^2)(2.5833\ \text{m}^2)} = 0.2130 = 21.30\%$
>
> **Step 2 (Operating cell temperature)**
> $$T_c = T_a + \left(\frac{\text{NOCT} - 20}{800}\right) G_T$$
> $T_c = 35.0{}^\circ\text{C} + \left(\frac{45.0 - 20}{800}\right)(900\ \text{W/m}^2) = 35.0 + 28.125 = 63.13{}^\circ\text{C}$
>
> **Step 3 (Temperature-derated DC power and operating efficiency)**
> $$P_{\text{op}} = P_{mp,\text{STC}} \left(\frac{G_T}{1{,}000}\right) \left[ 1 + \gamma_P (T_c - 25) \right]$$
> $P_{\text{op}} = (550.15\ \text{W})\left(\frac{900}{1{,}000}\right)\left[ 1 + (-0.0035)(63.125 - 25) \right]$
> $P_{\text{op}} = (495.14\ \text{W})(1 - 0.13344) = (495.14\ \text{W})(0.86656) = 429.1\ \text{W}$
> $\eta_{\text{op}} = \frac{429.1\ \text{W}}{(900\ \text{W/m}^2)(2.5833\ \text{m}^2)} = 0.1845 = 18.45\%$
>
> > [!success] Answer
> > **(a)** $P_{mp,\text{STC}} = 550.2\ \text{W}$, $\text{FF} = 0.790$, $\eta_{\text{STC}} = 21.30\%$; **(b)** $T_c = 63.1{}^\circ\text{C}$, $P_{\text{op}} = 429.1\ \text{W}$ (a $13.3\%$ thermal derating loss), $\eta_{\text{op}} = 18.45\%$.

---

## 4. PV system design and performance metrics

Individual PV modules deliver low-voltage DC power that cannot plug directly into a building's $230\ \text{V}$ / $400\ \text{V}$ AC distribution board. A complete PV plant wires modules into series **strings** to build voltage, parallels those strings in a **DC combiner box** (fitted with string fuses, surge protection devices, and a DC disconnect switch) to build current, and feeds an **inverter** that tracks the array's maximum power point while synthesizing grid-synchronized AC power.

![[re-sol-04-pv-system-string-architecture.webp|540]]
*Grid-tied commercial PV layout showing series-parallel string wiring, DC protection, MPPT three-phase inverter with anti-islanding, main switchboard, local loads, and bi-directional net meter under RA 9513. Data basis: Masters Ch. 5 and RA 9513 Sec. 10.*

### 4.1 System types and inverter topologies

PV systems fall into three electrical architectures *(Masters Ch. 5, pp. 247-262)*:
- **Grid-tied (on-grid) systems:** Synchronize directly with the utility grid without batteries. Under **RA 9513 Net Metering** ([[Energy resources & Philippine framework]]), systems up to **$100\ \text{kW}$** export surplus midday energy through a bi-directional meter for bill credits at the distribution utility's blended generation charge. Grid-tied inverters must include **anti-islanding protection** (*IEEE 1547* / Philippine Distribution Code), automatically shutting down within $2\ \text{s}$ of a utility blackout so the array cannot back-feed and electrocute utility lineworkers.
- **Off-grid (standalone) systems:** Serve remote sites (island microgrids, NPC-SPUG areas, rural telecom towers) using an MPPT charge controller, a battery bank (lithium iron phosphate $\text{LiFePO}_4$ or deep-cycle lead-acid) sized for $2\text{--}4$ days of autonomy, and an off-grid inverter.
- **Hybrid systems:** Combine grid connection with battery storage so critical loads remain powered during brownouts while still exporting excess solar energy or shaving peak utility demand.

Inverter hardware scales with array size and shading complexity:
- **String inverters** ($3\text{--}125\ \text{kW}$): Standard for residential and commercial rooftops; each inverter carries $2$ to $12$ independent MPPT channels.
- **Central inverters** ($500\ \text{kW}\text{--}5\ \text{MW}$): Utility-scale solar farms with uniform unshaded rows.
- **Microinverters and DC power optimizers:** Module-level power electronics (MLPE) that perform MPPT on every single panel, eliminating mismatch losses when chimneys, parapets, or trees shade part of a roof.

Designers intentionally oversize the DC array relative to the AC inverter rating with a **DC-to-AC ratio (Inverter Loading Ratio)** of **$1.10$ to $1.30$**. Because modules rarely hit full STC output under real-world heat and tilt, modest DC oversizing raises morning and afternoon energy harvest while causing negligible midday inverter clipping.

### 4.2 String sizing rules (cold $V_{oc}$ and hot $V_{mp}$)

When $N_s$ identical modules are wired in series and $N_p$ identical strings are wired in parallel, array voltage scales by $N_s$ and array current scales by $N_p$. Choosing $N_s$ is constrained by **two opposite temperature extremes** *(Masters Ch. 5, p. 256)*:

1. **Maximum modules per string ($N_{s,\max}$) at the coldest site temperature ($T_{c,\min}$):** Cold morning air before the inverter wakes up pushes open-circuit voltage *above* STC. Exceeding the inverter's maximum DC input voltage $V_{\max,\text{inv}}$ (commonly $600\ \text{V}$, $1{,}000\ \text{V}$, or $1{,}500\ \text{V}$) destroys its power electronics:
   $$V_{oc,\text{cold}} = V_{oc,\text{STC}} \left[ 1 + \beta_{V_{oc}} (T_{c,\min} - 25) \right], \qquad N_{s,\max} = \left\lfloor \frac{V_{\max,\text{inv}}}{V_{oc,\text{cold}}} \right\rfloor$$
   where $\beta_{V_{oc}}$ is negative (so $T_{c,\min} < 25{}^\circ\text{C}$ makes $V_{oc,\text{cold}} > V_{oc,\text{STC}}$) and $\lfloor\cdot\rfloor$ rounds **down**.
2. **Minimum modules per string ($N_{s,\min}$) at the hottest operating cell temperature ($T_{c,\max}$):** Hot afternoon cells drop $V_{mp}$ *below* STC. If string $V_{mp,\text{hot}}$ falls below the inverter's minimum MPPT window $V_{\text{MPPT},\min}$, the inverter drops out of maximum-power tracking:
   $$V_{mp,\text{hot}} = V_{mp,\text{STC}} \left[ 1 + \beta_{V_{mp}} (T_{c,\max} - 25) \right], \qquad N_{s,\min} = \left\lceil \frac{V_{\text{MPPT},\min}}{V_{mp,\text{hot}}} \right\rceil$$
   where $\lceil\cdot\rceil$ rounds **up**. (In addition, verify that $N_s V_{mp,\text{cold}} \le V_{\text{MPPT},\max}$ and parallel string current $N_p I_{sc} \le I_{\max,\text{inv}}$.)

> [!tip] Quick fact
> Always round **$N_{s,\max}$ DOWN** (floor) using the **coldest $V_{oc}$** so you never blow the inverter, and round **$N_{s,\min}$ UP** (ceiling) using the **hottest $V_{mp}$** so the inverter stays inside its MPPT window at midday heat.

### 4.3 IEC 61724 performance metrics: Yields and Performance Ratio

Comparing a $50\ \text{kW}_p$ array in Iloilo against a $500\ \text{kW}_p$ array in Tarlac requires normalized metrics defined in *IEC 61724-1:2021*:

> [!info] Reference Yield ($Y_r$), Final Yield ($Y_f$), and Performance Ratio ($\text{PR}$)
> - **Reference Yield ($Y_r$):** Total in-plane solar irradiation divided by STC irradiance ($G_{\text{STC}} = 1.0\ \text{kW/m}^2$), numerically equal to Plane-of-Array Peak Sun Hours:
>   $$Y_r = \frac{H_{\text{POA}}}{G_{\text{STC}}} \quad (\text{h/yr or h/day})$$
> - **Final Yield ($Y_f$):** Net AC electrical energy delivered divided by rated DC array capacity:
>   $$Y_f = \frac{E_{\text{AC}}}{P_{\text{DC,rated}}} \quad (\text{kWh/kW}_p\cdot\text{yr})$$
> - **Performance Ratio ($\text{PR}$):** Ratio of actual final yield to ideal reference yield, capturing all real-world thermal, soiling, wiring, mismatch, inverter, and availability losses independently of site sunlight *(IEC 61724-1:2021)*:
>   $$\text{PR} = \frac{Y_f}{Y_r} = \frac{E_{\text{AC}}}{P_{\text{DC,rated}} \cdot (H_{\text{POA}} / G_{\text{STC}})}$$
>   Well-engineered Philippine PV plants achieve **$\text{PR} = 0.75$ to $0.85$** ($75\%$ to $85\%$).

Linking directly to [[Energy resources & Philippine framework]], annual **Capacity Factor** on a DC basis equals $\text{CF}_{\text{DC}} = \frac{Y_f}{8{,}760}$, while AC capacity factor is $\text{CF}_{\text{AC}} = \frac{E_{\text{AC}}}{P_{\text{AC,rated}} \times 8{,}760} = \text{CF}_{\text{DC}} \times (\text{DC/AC ratio})$.

> [!example] Worked Example 4. Commercial rooftop PV string sizing and annual yield
> A factory in Central Luzon installs a grid-tied rooftop PV array under RA 9513 Net Metering using a $60.0\ \text{kW}_{\text{AC}}$ three-phase string inverter ($V_{\max,\text{inv}} = 1{,}000\ \text{V}$, MPPT window $200\ \text{V}$ to $850\ \text{V}$) and the $550.15\ \text{W}_p$ modules from Worked Example 3 ($V_{oc,\text{STC}} = 49.8\ \text{V}$, $V_{mp,\text{STC}} = 41.9\ \text{V}$, $\beta_{V_{oc}} = -0.27\%/{}^\circ\text{C}$, $\beta_{V_{mp}} = -0.34\%/{}^\circ\text{C}$). Site cell-temperature extremes are $T_{c,\min} = 15{}^\circ\text{C}$ (coolest dawn) and $T_{c,\max} = 70{}^\circ\text{C}$ (hottest midday).
> (a) Determine the allowable range of series modules per string ($N_{s,\min}$ to $N_{s,\max}$).
> (b) Verify a layout of $8$ parallel strings of $15$ modules each ($120$ modules total), compute its DC/AC ratio, and find the annual AC energy yield and capacity factors if annual in-plane irradiation is $H_{\text{POA}} = 1{,}850\ \text{kWh/m}^2\cdot\text{yr}$ and $\text{PR} = 0.80$.
>
> **Basis:** Standard year $8{,}760\ \text{h}$; $G_{\text{STC}} = 1.0\ \text{kW/m}^2$; IEC 61724 yield definitions.
>
> **Step 1 (Cold $V_{oc}$ and maximum series modules)**
> $V_{oc,\text{cold}} = (49.8\ \text{V})\left[1 + (-0.0027)(15 - 25)\right] = (49.8)(1.0270) = 51.14\ \text{V}$
> $N_{s,\max} = \left\lfloor \frac{1{,}000\ \text{V}}{51.14\ \text{V}} \right\rfloor = \lfloor 19.55 \rfloor = 19\ \text{modules}$
> *(Upper MPPT check at $15{}^\circ\text{C}$: $V_{mp,\text{cold}} = 41.9[1 - 0.0034(-10)] = 43.32\ \text{V}$, so $\lfloor 850/43.32 \rfloor = 19$ modules as well.)*
>
> **Step 2 (Hot $V_{mp}$ and minimum series modules)**
> $V_{mp,\text{hot}} = (41.9\ \text{V})\left[1 + (-0.0034)(70 - 25)\right] = (41.9)(0.8470) = 35.49\ \text{V}$
> $N_{s,\min} = \left\lceil \frac{200\ \text{V}}{35.49\ \text{V}} \right\rceil = \lceil 5.64 \rceil = 6\ \text{modules}$
>
> **Step 3 (Verify $8 \times 15$ design and DC/AC ratio)**
> With $N_s = 15$ (safely inside $6$ to $19$):
> $V_{\text{string,cold}} = 15 \times 51.14\ \text{V} = 767.2\ \text{V} < 1{,}000\ \text{V}$ (safe)
> $V_{\text{string,hot}} = 15 \times 35.49\ \text{V} = 532.3\ \text{V} > 200\ \text{V}$ (safe)
> $P_{\text{DC,rated}} = (120)(550.15\ \text{W}) / 1{,}000 = 66.02\ \text{kW}_p$
> $\text{DC/AC ratio} = \frac{66.02\ \text{kW}_p}{60.0\ \text{kW}_{\text{AC}}} = 1.10$ (within $1.10\text{--}1.30$ target; eligible for RA 9513 Net Metering since $\le 100\ \text{kW}$)
>
> **Step 4 (Annual AC energy, Final Yield, and Capacity Factor)**
> $Y_r = \frac{1{,}850\ \text{kWh/m}^2\cdot\text{yr}}{1.0\ \text{kW/m}^2} = 1{,}850\ \text{h/yr}$
> $Y_f = Y_r \cdot \text{PR} = (1{,}850\ \text{h/yr})(0.80) = 1{,}480\ \text{kWh/kW}_p\cdot\text{yr}$
> $E_{\text{AC}} = P_{\text{DC,rated}} \cdot Y_f = (66.02\ \text{kW}_p)(1{,}480\ \text{kWh/kW}_p\cdot\text{yr}) = 97{,}706\ \text{kWh/yr} = 97.71\ \text{MWh/yr}$
> $\text{CF}_{\text{DC}} = \frac{1{,}480}{8{,}760} = 16.89\%, \qquad \text{CF}_{\text{AC}} = \frac{97{,}706}{60.0 \times 8{,}760} = 18.59\%$
>
> > [!success] Answer
> > **(a)** Allowable string length is **$6$ to $19$ modules**; **(b)** the $8 \times 15$ array ($66.02\ \text{kW}_p$, $\text{DC/AC} = 1.10$) satisfies all voltage limits and produces **$97.71\ \text{MWh/yr}$** ($\text{CF}_{\text{DC}} = 16.9\%$, $\text{CF}_{\text{AC}} = 18.6\%$).

---

## 5. Flat-plate and evacuated-tube solar thermal collectors

When a building or factory needs hot water ($50{}^\circ\text{C}$ to $95{}^\circ\text{C}$) rather than electricity, converting sunlight directly into thermal energy reaches $55\%$ to $75\%$ efficiency, roughly three times the efficiency of PV. Two non-concentrating collector designs handle this service, both absorbing direct and diffuse radiation without tracking *(Duffie & Beckman Ch. 6, pp. 239-275; [[Non-conventional and Nuclear Power Plants]])*:

- **Flat-Plate Collector (FPC):** An insulated rectangular metal box topped by a low-iron tempered glass cover (glazing). Inside sits a blackened copper or aluminum **absorber plate** bonded to parallel **riser tubes** connected between bottom and top **headers**. Sunlight passes through the glass (high shortwave transmittance $\tau$), strikes the plate (high solar absorptance $\alpha$), and conducts into the water or glycol flowing through the risers. The glass cover traps infrared re-radiation (greenhouse effect) and suppresses wind-driven convective cooling across the absorber. Applying a **selective surface coating** (black chrome or titanium nitride: $\alpha \approx 0.92\text{--}0.95$ for shortwave solar, $\varepsilon \approx 0.08\text{--}0.15$ for longwave infrared) cuts radiative top loss sharply.
- **Evacuated-Tube Collector (ETC):** An array of parallel double-walled borosilicate glass tubes with the annular space between inner and outer tubes pumped to a hard vacuum ($< 10^{-3}\ \text{Pa}$). Because there is almost no air inside the annulus, conduction and convection losses vanish; only low-emissivity radiation crosses the vacuum gap. A sealed copper **heat pipe** (or U-tube) inside each glass tube boils a small charge of working fluid and condenses it in a top header manifold to transfer heat to the water loop.

### 5.1 Thermal resistance network and the Hottel-Whillier-Bliss equation

Applying the parallel-and-series heat-transfer network from [[Conduction, Convection, Radiation and Heat Exchangers]], the absorber plate at mean temperature $T_p$ loses heat to ambient air at $T_a$ through three parallel paths: top loss through the glazing by combined convection and radiation ($U_t$), back loss by conduction through the rear fiberglass/rockwool insulation ($U_b = k_{\text{ins}}/L_{\text{ins}}$), and edge loss through the casing perimeter ($U_e$). Their sum is the **overall heat-loss coefficient** $U_L = U_t + U_b + U_e$ (in $\text{W/m}^2\cdot\text{K}$).

Under steady state, useful thermal power $Q_u$ transferred to the fluid equals absorbed solar energy minus thermal losses:

$$Q_u = A_c \left[ S - U_L (T_p - T_a) \right]$$

where $S = G_T (\tau\alpha)$ is the absorbed solar flux per unit aperture area and $(\tau\alpha)$ is the effective transmittance-absorptance product. Because the average plate temperature $T_p$ is hard to measure in practice (it varies along the tube length and between risers), engineers replace $(T_p - T_a)$ with the easily measured **fluid inlet temperature** $(T_{f,i} - T_a)$ using the **collector heat removal factor** $F_R$. This substitution gives the **Hottel-Whillier-Bliss (HWB) equation** *(Duffie & Beckman Ch. 6, p. 268)*:

> [!info] Hottel-Whillier-Bliss (HWB) equation and Heat Removal Factor ($F_R$)
> The **collector heat removal factor ($F_R$)** is the ratio of actual useful energy gain to the useful gain that would occur if the entire absorber plate stayed at the fluid inlet temperature $T_{f,i}$ (typically $F_R = 0.80\text{--}0.92$, which rises as fluid flow rate $\dot{m}$ increases). The governing steady-state collector balance is:
>
> $$Q_u = A_c F_R \left[ G_T (\tau\alpha) - U_L (T_{f,i} - T_a) \right] = \dot{m} c_p (T_{f,o} - T_{f,i})$$
>
> Dividing by incident solar power $A_c G_T$ gives the **linear collector thermal efficiency curve**:
>
> $$\eta_c = \frac{Q_u}{A_c G_T} = F_R (\tau\alpha) - F_R U_L \left( \frac{T_{f,i} - T_a}{G_T} \right)$$
>
> Units: $Q_u$ ($\text{W}$), $A_c$ ($\text{m}^2$), $G_T$ ($\text{W/m}^2$), $U_L$ ($\text{W/m}^2\cdot\text{K}$), $\eta_c$ (dimensionless).

![[re-sol-05-hwb-collector-efficiency.webp|540]]
*Left: cross-section heat-transfer paths of a glazed flat-plate collector showing glazing transmittance, top combined loss $U_t$, absorber risers, and back insulation loss $U_b$. Right: Hottel-Whillier-Bliss efficiency lines comparing unglazed, standard flat-plate, selective flat-plate, and evacuated-tube collectors across the reduced temperature parameter $(T_{f,i}-T_a)/G_T$. Data basis: Duffie & Beckman Ch. 6 and Worked Example 5.*

Plotting $\eta_c$ against the reduced temperature parameter $x = \frac{T_{f,i} - T_a}{G_T}$ yields a straight line with three physical landmarks:
- **Vertical intercept ($x = 0$, $T_{f,i} = T_a$):** $\eta_0 = F_R(\tau\alpha)$, the **optical efficiency** when thermal losses are zero.
- **Slope:** $-F_R U_L$. A steep slope means rapid heat loss as fluid temperature rises.
- **Horizontal intercept ($\eta_c = 0$, zero useful flow):** Occurs at the **stagnation temperature** $T_{\text{stag}}$, the peak temperature the collector reaches if the circulation pump fails under full sun:
  $$T_{\text{stag}} = T_a + \frac{G_T (\tau\alpha)}{U_L} = T_a + \frac{F_R(\tau\alpha)}{F_R U_L}\,G_T$$

> [!tip] Quick fact
> **Flat-plate vs. evacuated-tube crossover:** At low operating temperatures (swimming pools or warm domestic preheating where $T_{f,i} - T_a < 25{}^\circ\text{C}$), a **selective flat-plate collector** often outperforms an evacuated tube because its gross-area optical intercept $F_R(\tau\alpha)$ is slightly higher. At high temperatures ($T_{f,i} > 70{}^\circ\text{C}$ for industrial process heat or absorption chillers) or cold ambient air, the **evacuated-tube collector** wins because its vacuum cuts $F_R U_L$ to roughly one-third that of a flat plate.

### 5.2 Solar water heating loops

As introduced in [[Non-conventional and Nuclear Power Plants]], domestic and commercial solar water heaters run in two circulation modes:
- **Passive thermosiphon:** The insulated storage tank sits directly above the collector. Heated water expands, becomes less dense, and rises naturally into the tank while cooler water sinks to the collector inlet. No pump or controller is needed, making thermosiphon units common on Philippine residential rooftops, though roof structure must carry the full water-tank weight.
- **Active forced circulation:** A small circulation pump driven by a differential temperature controller ($\Delta T$ thermostat) pushes fluid from a ground-level tank through roof collectors. In freezing climates or hard-water areas, an **indirect closed loop** circulates a water-glycol mixture through an internal coil heat exchanger inside the storage tank (sized with LMTD from [[Conduction, Convection, Radiation and Heat Exchangers]]); a check valve prevents nighttime reverse thermosiphoning.

> [!example] Worked Example 5. Flat-plate vs. evacuated-tube collector analysis (HWB equation)
> A selective flat-plate solar water heater with aperture area $A_c = 4.0\ \text{m}^2$ has certified test parameters $F_R(\tau\alpha) = 0.78$ and $F_R U_L = 4.5\ \text{W/m}^2\cdot\text{K}$. It operates under $G_T = 850\ \text{W/m}^2$ and ambient temperature $T_a = 30.0{}^\circ\text{C}$ with water entering at $T_{f,i} = 50.0{}^\circ\text{C}$ and mass flow rate $\dot{m} = 0.060\ \text{kg/s}$ ($c_p = 4{,}187\ \text{J/kg}\cdot\text{K}$).
> (a) Find the thermal efficiency $\eta_c$, useful heat gain $Q_u$, exit water temperature $T_{f,o}$, and stagnation temperature $T_{\text{stag}}$.
> (b) If the same collector is asked to supply industrial process water entering at $T_{f,i} = 85.0{}^\circ\text{C}$ under the same $G_T$ and $T_a$, compare its efficiency against an evacuated-tube collector rated at $F_R(\tau\alpha) = 0.72$ and $F_R U_L = 1.6\ \text{W/m}^2\cdot\text{K}$.
>
> **Basis:** Steady-state Hottel-Whillier-Bliss linear model; constant water $c_p = 4{,}187\ \text{J/kg}\cdot\text{K}$.
>
> **Step 1 (Reduced temperature parameter and efficiency at $50{}^\circ\text{C}$)**
> $$x = \frac{T_{f,i} - T_a}{G_T} = \frac{50.0 - 30.0}{850} = 0.02353\ \text{m}^2\cdot\text{K/W}$$
> $$\eta_c = F_R(\tau\alpha) - F_R U_L\,x$$
> $\eta_c = 0.78 - (4.5\ \text{W/m}^2\cdot\text{K})(0.02353\ \text{m}^2\cdot\text{K/W}) = 0.78 - 0.1059 = 0.6741\ (67.4\%)$
>
> **Step 2 (Useful heat gain and water outlet temperature)**
> $$Q_u = \eta_c A_c G_T$$
> $Q_u = (0.6741)(4.0\ \text{m}^2)(850\ \text{W/m}^2) = 2{,}292\ \text{W} = 2.292\ \text{kW}$
> $$T_{f,o} = T_{f,i} + \frac{Q_u}{\dot{m} c_p}$$
> $T_{f,o} = 50.0{}^\circ\text{C} + \frac{2{,}292\ \text{W}}{(0.060\ \text{kg/s})(4{,}187\ \text{J/kg}\cdot\text{K})} = 50.0 + 9.12 = 59.12{}^\circ\text{C}$
>
> **Step 3 (Stagnation temperature)**
> $$T_{\text{stag}} = T_a + \frac{F_R(\tau\alpha)}{F_R U_L}\,G_T$$
> $T_{\text{stag}} = 30.0{}^\circ\text{C} + \frac{0.78}{4.5\ \text{W/m}^2\cdot\text{K}}(850\ \text{W/m}^2) = 30.0 + 147.3 = 177.3{}^\circ\text{C}$
>
> **Step 4 (High-temperature comparison at $T_{f,i} = 85.0{}^\circ\text{C}$)**
> $x_{\text{high}} = \frac{85.0 - 30.0}{850} = 0.06471\ \text{m}^2\cdot\text{K/W}$
> $\eta_{\text{FP,high}} = 0.78 - (4.5)(0.06471) = 0.78 - 0.2912 = 0.4888\ (48.9\%)$
> $\eta_{\text{ET,high}} = 0.72 - (1.6)(0.06471) = 0.72 - 0.1035 = 0.6165\ (61.7\%)$
>
> > [!success] Answer
> > **(a)** $\eta_c = 67.4\%$, $Q_u = 2.29\ \text{kW}$, $T_{f,o} = 59.1{}^\circ\text{C}$, $T_{\text{stag}} = 177.3{}^\circ\text{C}$; **(b)** at $85{}^\circ\text{C}$ inlet, the evacuated-tube collector achieves **$61.7\%$** against **$48.9\%$** for the flat-plate collector.

---

## 6. Concentrating Solar Power systems and thermal storage

Flat-plate collectors stall below $180{}^\circ\text{C}$, which is far too cool to drive a steam turbine efficiently because Carnot efficiency $\eta_{\text{Carnot}} = 1 - T_c / T_h$ demands a high heat-source temperature ($400{}^\circ\text{C}$ to $800{}^\circ\text{C}$). Raising a flat absorber to $500{}^\circ\text{C}$ is impossible without concentration because Stefan-Boltzmann radiative heat loss grows with $T_r^4$ ([[Conduction, Convection, Radiation and Heat Exchangers]]). **Concentrating Solar Power (CSP)** solves this thermodynamic bottleneck with mirrors that capture sunlight across a large **aperture area** $A_a$ and focus it onto a much smaller **receiver area** $A_r$, which shrinks the radiating surface by the concentration ratio.

### 6.1 Concentration ratio and receiver energy balance

> [!info] Geometric Concentration Ratio ($C$) and CSP Receiver Efficiency ($\eta_{\text{rec}}$)
> The **geometric concentration ratio** is the ratio of collector aperture area to receiver surface area:
> $$C = \frac{A_a}{A_r}$$
> Applying an energy balance on a receiver at surface temperature $T_r$ (in kelvin) losing heat by both convection ($U_L$) and Stefan-Boltzmann radiation ($\varepsilon\sigma$) under Direct Normal Irradiance $G_{bn}$ gives *(Duffie & Beckman Ch. 7, p. 331; Kalogirou Ch. 3, p. 166)*:
>
> $$\eta_{\text{rec}} = \frac{Q_u}{A_a G_{bn}} = \eta_{\text{opt}} - \frac{U_L (T_r - T_a) + \varepsilon\sigma (T_r^4 - T_a^4)}{C \, G_{bn}}$$
>
> where $\eta_{\text{opt}}$ is the optical efficiency (mirror reflectivity $\times$ intercept factor $\times$ receiver absorptance $\times$ incidence-angle modifier) and $\sigma = 5.67 \times 10^{-8}\ \text{W/m}^2\cdot\text{K}^4$.

Notice the factor $C$ in the denominator of the loss term: increasing $C$ from $1$ (flat plate) to $600$ (power tower) divides the thermal loss fraction by $600$, allowing the receiver to run at $565{}^\circ\text{C}$ while keeping $\eta_{\text{rec}}$ above $60\%$. Because receiver efficiency $\eta_{\text{rec}}$ falls with $T_r$ while power-block efficiency $\eta_{\text{pb}}$ rises with $T_r$, their product $\eta_{\text{overall}} = \eta_{\text{rec}} \times \eta_{\text{pb}}$ reaches a distinct **optimal operating temperature** (Figure 6).

![[re-sol-06-csp-efficiency-vs-temperature.webp|540]]
*Left: trade-off between falling receiver thermal efficiency (parabolic trough $C=65$ vs. solar tower $C=600$) and rising power-block efficiency ($\eta_{\text{pb}} \approx 0.62\,\eta_{\text{Carnot}}$). Right: combined solar-to-electric efficiency peaks showing why higher concentration ratios unlock higher operating temperatures and higher net efficiency. Computed at $G_{bn} = 850\ \text{W/m}^2$, $T_a = 30{}^\circ\text{C}$.*

> [!warning] Resource constraint: CSP requires high DNI
> Concentrating mirrors can only focus **Direct Normal Irradiance ($\text{DNI}$)**; diffuse sky light scatters outside the receiver aperture. Economical utility CSP plants normally require annual $\text{DNI} \ge 2{,}000\ \text{kWh/m}^2\cdot\text{yr}$ (arid deserts such as Spain, Morocco, Chile, and the US Southwest). In humid, partly cloudy tropical climates like most of the Philippines (where diffuse radiation makes up $35\%$ to $50\%$ of GHI), **solar PV outperforms CSP** because PV converts both direct and diffuse light.[^csp-philippines]

### 6.2 The four CSP collector architectures and molten-salt TES

Building on the plant layouts in [[Non-conventional and Nuclear Power Plants]], the four CSP architectures separate by **focus geometry** (line-focus vs. point-focus) and **tracking axes** *(Kalogirou Ch. 10, pp. 550-575; Masters Ch. 7)*:

| CSP Technology | Focus & Tracking | Typical $C$ | Receiver Temp. | Working Fluid / Power Cycle | Thermal Storage & Practical Niche |
|---|---|---|---|---|---|
| **Parabolic Trough (PTC)** | Line-focus, 1-axis (N-S axis tracks E-W) | $30\text{--}80$ | $350\text{--}400{}^\circ\text{C}$ | Synthetic thermal oil ($\le 393{}^\circ\text{C}$) $\rightarrow$ steam Rankine | Proven utility fleet; indirect 2-tank molten salt ($290\text{--}385{}^\circ\text{C}$, 6-8 h) |
| **Linear Fresnel Reflector (LFR)** | Line-focus, 1-axis flat mirror strips | $25\text{--}60$ | $250\text{--}390{}^\circ\text{C}$ | Direct steam generation (DSG) or thermal oil $\rightarrow$ Rankine | Lower steel cost and wind load than PTC; lower optical efficiency (cosine/shading) |
| **Solar Power Tower (Central Receiver)** | Point-focus, 2-axis heliostat field | $300\text{--}1{,}500$ | $565{}^\circ\text{C}$ | Direct **nitrate molten salt** ($60\%\ \text{NaNO}_3 / 40\%\ \text{KNO}_3$) $\rightarrow$ superheated Rankine | Best dispatchability: direct 2-tank TES ($290\text{--}565{}^\circ\text{C}$, 8-15 h overnight) |
| **Parabolic Dish-Stirling** | Point-focus, 2-axis dish | $600\text{--}2{,}000$ | $650\text{--}800{}^\circ\text{C}$ | Hydrogen/helium in focal **Stirling engine** | Highest peak solar-to-electric efficiency ($25\%\text{--}31\%$); modular ($10\text{--}25\ \text{kW}$); no central TES |

A decisive operational advantage of CSP over standalone PV is **two-tank sensible Thermal Energy Storage (TES)**. During sunny hours, excess heat from the solar field heats molten nitrate salt (specific heat $c_{p,\text{salt}} \approx 1.50\ \text{kJ/kg}\cdot\text{K}$, freezing point $\approx 220{}^\circ\text{C}$) from the cold tank ($290{}^\circ\text{C}$) into the hot tank ($385{}^\circ\text{C}$ in troughs, $565{}^\circ\text{C}$ in towers). After sunset, hot salt pumps through the steam generator to keep the turbine running at full load for $6$ to $15$ hours at $98\%$ round-trip thermal efficiency. The required salt mass is simply the sensible heat balance:

$$m_{\text{salt}} = \frac{E_{\text{th,TES}}}{c_{p,\text{salt}} (T_{\text{hot}} - T_{\text{cold}})}$$

> [!tip] Quick fact
> **Two-tank molten salt temperature span:** A Solar Power Tower swings nitrate salt across $\Delta T = 565 - 290 = 275\ \text{K}$, nearly **three times** the $95\ \text{K}$ span of an oil-heated parabolic trough ($385 - 290\ \text{K}$). That larger $\Delta T$ cuts the required salt mass and tank volume per $\text{MWh}_{\text{th}}$ by nearly $3\times$.

> [!example] Worked Example 6. Parabolic trough CSP field and molten-salt TES sizing
> A $50.0\ \text{MW}_e$ parabolic trough CSP plant operates at design DNI $G_{bn} = 850\ \text{W/m}^2$ and ambient temperature $T_a = 30.0{}^\circ\text{C}$. The solar field has concentration ratio $C = 65$, optical efficiency $\eta_{\text{opt}} = 0.76$, receiver surface temperature $T_r = 380.0{}^\circ\text{C}$, receiver convective loss coefficient $U_L = 12.0\ \text{W/m}^2\cdot\text{K}$, and selective receiver emissivity $\varepsilon = 0.15$. The steam Rankine power block runs at net thermal efficiency $\eta_{\text{pb}} = 38.0\%$.
> (a) Compute the receiver thermal efficiency $\eta_{\text{rec}}$, overall solar-to-electric efficiency, and required collector aperture area $A_a$ to drive the $50.0\ \text{MW}_e$ turbine directly (solar multiple $= 1.0$).
> (b) Compute the mass of molten nitrate salt ($c_p = 1.50\ \text{kJ/kg}\cdot\text{K}$, $\Delta T = 385{}^\circ\text{C} - 290{}^\circ\text{C} = 95\ \text{K}$, TES round-trip thermal efficiency $\eta_{\text{TES}} = 98\%$) needed to store $8.0\ \text{h}$ of full-load turbine output.
>
> **Basis:** $\sigma = 5.67 \times 10^{-8}\ \text{W/m}^2\cdot\text{K}^4$; temperatures in kelvin for radiation ($T_r = 653.15\ \text{K}$, $T_a = 303.15\ \text{K}$).
>
> **Step 1 (Receiver convective and radiative heat losses per unit receiver area)**
> $q_{\text{conv}} = U_L (T_r - T_a) = (12.0\ \text{W/m}^2\cdot\text{K})(380.0 - 30.0\ \text{K}) = 4{,}200.0\ \text{W/m}^2$
> $q_{\text{rad}} = \varepsilon\sigma(T_r^4 - T_a^4) = (0.15)(5.67 \times 10^{-8}\ \text{W/m}^2\cdot\text{K}^4)(653.15^4 - 303.15^4)\ \text{K}^4$
> $q_{\text{rad}} = (8.505 \times 10^{-9})(1.8200 \times 10^{11} - 8.4456 \times 10^9) = 1{,}476.0\ \text{W/m}^2$
> $q_{\text{loss}} = 4{,}200.0 + 1{,}476.0 = 5{,}676.0\ \text{W/m}^2$
>
> **Step 2 (Receiver and overall solar-to-electric efficiency)**
> $$\eta_{\text{rec}} = \eta_{\text{opt}} - \frac{q_{\text{loss}}}{C \, G_{bn}}$$
> $\eta_{\text{rec}} = 0.76 - \frac{5{,}676.0\ \text{W/m}^2}{(65)(850\ \text{W/m}^2)} = 0.76 - \frac{5{,}676.0}{55{,}250} = 0.76 - 0.1027 = 0.6573\ (65.73\%)$
> $\eta_{\text{overall}} = \eta_{\text{rec}} \cdot \eta_{\text{pb}} = (0.6573)(0.380) = 0.2498\ (24.98\%)$
>
> **Step 3 (Required thermal power and solar field aperture area)**
> $Q_{\text{th}} = \frac{P_e}{\eta_{\text{pb}}} = \frac{50.0\ \text{MW}_e}{0.380} = 131.58\ \text{MW}_{\text{th}}$
> $$A_a = \frac{Q_{\text{th}}}{G_{bn} \, \eta_{\text{rec}}}$$
> $A_a = \frac{131.58 \times 10^6\ \text{W}}{(850\ \text{W/m}^2)(0.6573)} = 235{,}519\ \text{m}^2 \approx 23.55\ \text{hectares}$
>
> **Step 4 (Molten-salt TES energy and mass for $8.0\ \text{h}$)**
> $E_{\text{th,TES}} = \frac{Q_{\text{th}} \cdot t_{\text{TES}}}{\eta_{\text{TES}}} = \frac{(131.58\ \text{MW}_{\text{th}})(8.0\ \text{h})}{0.98} = 1{,}074.1\ \text{MWh}_{\text{th}} = 3{,}866.8\ \text{GJ}$
> $$m_{\text{salt}} = \frac{E_{\text{th,TES}}}{c_{p,\text{salt}}\,\Delta T}$$
> $m_{\text{salt}} = \frac{3{,}866.8 \times 10^6\ \text{kJ}}{(1.50\ \text{kJ/kg}\cdot\text{K})(95\ \text{K})} = 2.7136 \times 10^7\ \text{kg} = 27{,}136\ \text{tonnes}$
>
> > [!success] Answer
> > **(a)** $\eta_{\text{rec}} = 65.73\%$, $\eta_{\text{overall}} = 24.98\%$, $A_a = 235{,}519\ \text{m}^2$ ($23.55\ \text{ha}$); **(b)** $m_{\text{salt}} = 27{,}136\ \text{tonnes}$ of molten nitrate salt.

---

## 7. Self-checks

> [!question]- 1. Why does a pyrheliometer read near zero on a heavily overcast day while a pyranometer still reads $150\text{--}250\ \text{W/m}^2$?
> > [!success]- Answer
> > A pyrheliometer uses a narrow collimating tube ($\sim 5^\circ$ aperture) aimed at the solar disk, so it measures only unscattered Direct Normal Irradiance ($\text{DNI}$), which clouds block. A pyranometer has a $180^\circ$ hemispherical glass dome that captures diffuse sky radiation ($\text{DHI}$) scattered through the cloud layer.

> [!question]- 2. What is the Air Mass when the sun sits $30^\circ$ above the horizon ($\alpha_s = 30^\circ$)?
> > [!success]- Answer
> > The zenith angle is $\theta_z = 90^\circ - \alpha_s = 60^\circ$. Therefore $\text{AM} = \frac{1}{\cos 60^\circ} = \frac{1}{0.50} = 2.0$.

> [!question]- 3. In Metro Manila ($\phi = 14.6^\circ\text{N}$), what is the solar altitude angle at solar noon on the March 21 equinox ($\delta = 0^\circ$)?
> > [!success]- Answer
> > At solar noon ($\omega = 0^\circ$), $\alpha_{s,\text{noon}} = 90^\circ - |\phi - \delta| = 90^\circ - 14.6^\circ = 75.4^\circ$ above the southern horizon.

> [!question]- 4. A crystalline silicon solar cell has band gap $E_g = 1.12\ \text{eV}$. What is the longest photon wavelength $\lambda_{\max}$ it can absorb to generate current, and what happens to photons with shorter wavelengths?
> > [!success]- Answer
> > $\lambda_{\max} = \frac{hc}{E_g} = \frac{(6.626 \times 10^{-34})(2.998 \times 10^8)}{(1.12)(1.602 \times 10^{-19})} = 1{,}107\ \text{nm}$. Photons with shorter wavelengths have energy $E > 1.12\ \text{eV}$: they free an electron-hole pair, and the excess energy $(E - E_g)$ dissipates as heat in the silicon lattice (thermalization loss).

> [!question]- 5. A PV module tests at $V_{oc} = 41.0\ \text{V}$, $I_{sc} = 9.8\ \text{A}$, $V_{mp} = 34.0\ \text{V}$, and $I_{mp} = 9.2\ \text{A}$. Compute its Fill Factor and state what happens to $\text{FF}$ if corroded connectors increase series resistance $R_s$.
> > [!success]- Answer
> > $\text{FF} = \frac{(34.0)(9.2)}{(41.0)(9.8)} = \frac{312.8}{401.8} = 0.7785$ ($77.9\%$). Higher series resistance $R_s$ increases internal $I^2 R_s$ voltage drop near the knee; $V_{mp}$ drops and $\text{FF}$ falls.

> [!question]- 6. Why must PV string length $N_{s,\max}$ be checked at the coldest ambient morning temperature rather than the hottest midday temperature?
> > [!success]- Answer
> > Because crystalline silicon has a negative voltage temperature coefficient ($\beta_{V_{oc}} \approx -0.27\%/{}^\circ\text{C}$), open-circuit voltage *rises* as cell temperature drops. A string sized only from STC $V_{oc}$ can exceed the inverter's maximum DC voltage rating on a cool dawn before the inverter draws load current.

> [!question]- 7. Two solar thermal collectors operate side by side in the same sunlight: Collector A has $F_R(\tau\alpha) = 0.78, F_R U_L = 5.0\ \text{W/m}^2\cdot\text{K}$ and Collector B has $F_R(\tau\alpha) = 0.72, F_R U_L = 1.5\ \text{W/m}^2\cdot\text{K}$. At what value of $(T_{f,i} - T_a)/G_T$ do their efficiencies cross?
> > [!success]- Answer
> > Set $0.78 - 5.0x = 0.72 - 1.5x \Rightarrow 3.5x = 0.06 \Rightarrow x = 0.0171\ \text{m}^2\cdot\text{K/W}$. Below $x = 0.0171$ (low $\Delta T$), Collector A (flat plate) has higher efficiency; above $x = 0.0171$ (higher water temperatures), Collector B (evacuated tube) wins.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Solar geometry and tilted irradiance
- **Spot it:** Given latitude $\phi$, day number $n$ (or calendar date), solar time, tilt $\beta$, and $\text{DNI}$/$\text{DHI}$; asks for $\delta$, $\alpha_s$, $\theta_z$, $\text{AM}$, day length $N$, or tilted irradiance $G_T$.
- **3-Minute Steps:**
  1. Compute $\delta = 23.45^\circ\sin\left[\frac{360(284+n)}{365}\right]$ and $\omega = 15^\circ(\text{ST}-12)$.
  2. Find $\sin\alpha_s = \cos\theta_z = \sin\phi\sin\delta + \cos\phi\cos\delta\cos\omega$; get $\text{AM} = 1/\cos\theta_z$.
  3. For a due-south surface ($\gamma = 0^\circ$), replace $\phi$ with $(\phi - \beta)$ to get $\cos\theta$, then $R_b = \cos\theta/\cos\theta_z$.
  4. Apply Liu-Jordan: $G_T = G_b R_b + G_d\frac{1+\cos\beta}{2} + G\rho_g\frac{1-\cos\beta}{2}$.
- **Traps & conventions:** Keep calculator in **degree mode**; morning $\omega$ is negative; $\theta_z = 90^\circ - \alpha_s$ (do not plug $\alpha_s$ into $\text{AM} = 1/\cos\theta_z$).
- **Sanity check:** $\text{GHI}$ on Earth's surface never exceeds $G_{sc} = 1{,}367\ \text{W/m}^2$ (typically $600\text{--}1{,}050\ \text{W/m}^2$ at clear noon); day length in the Philippines is always between $11$ and $13$ hours.

### Pattern 2: PV Fill Factor and NOCT derating
- **Spot it:** Given $V_{oc}, I_{sc}, V_{mp}, I_{mp}$, module dimensions, $\text{NOCT}$, $\gamma_P$, $G_T$, and $T_a$; asks for $\text{FF}$, $\eta_{\text{STC}}$, $T_c$, or derated power $P_{\text{op}}$.
- **3-Minute Steps:**
  1. Compute $P_{mp,\text{STC}} = V_{mp} I_{mp}$, $\text{FF} = P_{mp}/(V_{oc}I_{sc})$, and $\eta_{\text{STC}} = P_{mp}/(1000 A_m)$.
  2. Find cell temperature $T_c = T_a + \frac{\text{NOCT}-20}{800} G_T$.
  3. Scale power: $P_{\text{op}} = P_{mp,\text{STC}}(G_T/1000)[1 + \gamma_P(T_c - 25)]$.
- **Traps & conventions:** Convert $\gamma_P$ from $\%/{}^\circ\text{C}$ to decimal ($-0.35\%/{}^\circ\text{C} = -0.0035$) and keep its **negative sign**. Reference temperature in the derating bracket is $25{}^\circ\text{C}$ (STC), while NOCT uses $20{}^\circ\text{C}$ and $800\ \text{W/m}^2$.
- **Sanity check:** $\text{FF}$ for c-Si lies between $0.74$ and $0.83$; on a sunny $35{}^\circ\text{C}$ roof, $T_c$ is roughly $25\text{--}30{}^\circ\text{C}$ hotter than ambient air.

### Pattern 3: PV string sizing and Performance Ratio
- **Spot it:** Given inverter $V_{\max,\text{inv}}$, MPPT window, $\beta_{V_{oc}}$, $\beta_{V_{mp}}$, $T_{c,\min}/T_{c,\max}$, or $H_{\text{POA}}$ and $\text{PR}$; asks for $N_{s,\min}$, $N_{s,\max}$, $E_{\text{AC}}$, or $\text{CF}$.
- **3-Minute Steps:**
  1. $N_{s,\max} = \lfloor V_{\max,\text{inv}} / V_{oc,\text{cold}} \rfloor$ using $T_{c,\min}$ (round **down**).
  2. $N_{s,\min} = \lceil V_{\text{MPPT},\min} / V_{mp,\text{hot}} \rceil$ using $T_{c,\max}$ (round **up**).
  3. Annual energy: $E_{\text{AC}} = P_{\text{DC,rated}} \cdot (H_{\text{POA}}/1.0) \cdot \text{PR}$, then $\text{CF}_{\text{AC}} = E_{\text{AC}}/(P_{\text{AC,rated}} \times 8{,}760)$.
- **Traps & conventions:** Do not confuse DC capacity factor with AC capacity factor; remember RA 9513 Net Metering caps installed capacity at $100\ \text{kW}$.
- **Sanity check:** Philippine utility/rooftop PV capacity factor sits near $16\%$ to $21\%$, with $\text{PR}$ near $0.75$ to $0.85$.

### Pattern 4: Hottel-Whillier-Bliss solar thermal collector
- **Spot it:** Given $A_c$, $G_T$, $T_a$, $T_{f,i}$, $\dot{m}$, and collector test coefficients $F_R(\tau\alpha)$ and $F_R U_L$; asks for $\eta_c$, $Q_u$, $T_{f,o}$, or $T_{\text{stag}}$.
- **3-Minute Steps:**
  1. Compute $x = (T_{f,i} - T_a)/G_T$ in $\text{m}^2\cdot\text{K/W}$.
  2. Find $\eta_c = F_R(\tau\alpha) - F_R U_L\,x$ and $Q_u = \eta_c A_c G_T$.
  3. Find $T_{f,o} = T_{f,i} + Q_u/(\dot{m} c_p)$ and $T_{\text{stag}} = T_a + \frac{F_R(\tau\alpha)}{F_R U_L} G_T$.
- **Traps & conventions:** Keep $Q_u$ in watts and $c_p$ in $\text{J/kg}\cdot\text{K}$ ($4{,}187$), or both in kW and $\text{kJ/kg}\cdot\text{K}$ ($4.187$). Check whether the problem gives $T_{f,i}$ (inlet) or $T_{\text{avg}}$.
- **Sanity check:** If $\eta_c$ comes out negative, the fluid is hotter than stagnation and the collector is losing heat to the sky rather than heating the water.

### Pattern 5: CSP receiver balance and molten-salt TES sizing
- **Spot it:** Given $G_{bn}$ ($\text{DNI}$), concentration ratio $C$, $\eta_{\text{opt}}$, $T_r$, $\varepsilon$, $U_L$, $\eta_{\text{pb}}$, $P_e$, and storage hours $t_{\text{TES}}$; asks for $\eta_{\text{rec}}$, $A_a$, or $m_{\text{salt}}$.
- **3-Minute Steps:**
  1. Convert $T_r$ and $T_a$ to **kelvin** ($+273.15$); compute $q_{\text{loss}} = U_L(T_r - T_a) + \varepsilon\sigma(T_r^4 - T_a^4)$.
  2. Compute $\eta_{\text{rec}} = \eta_{\text{opt}} - q_{\text{loss}}/(C G_{bn})$ and $A_a = (P_e / \eta_{\text{pb}}) / (G_{bn} \eta_{\text{rec}})$.
  3. Size salt: $E_{\text{th,TES}} = (P_e/\eta_{\text{pb}}) t_{\text{TES}} / \eta_{\text{TES}}$ (convert $\text{MWh}$ to $\text{GJ}$ by $\times 3.6$), then $m_{\text{salt}} = E_{\text{th,TES}} / (c_p \Delta T)$.
- **Traps & conventions:** Never plug ${}^\circ\text{C}$ into $T_r^4 - T_a^4$; use $\text{DNI}$ ($G_{bn}$), never $\text{GHI}$; divide $q_{\text{loss}}$ by $C G_{bn}$ (not $G_{bn}$ alone).
- **Sanity check:** Commercial CSP net solar-to-electric efficiency at design point sits between $18\%$ and $28\%$; a $50\ \text{MW}_e$ trough plant with $8\ \text{h}$ of salt storage requires tens of thousands of tonnes of salt.

---

## Appendix A. Formula sheet

| Category | Relation | Symbols & Units |
|---|---|---|
| **Extraterrestrial irradiance** | $G_{on} = G_{sc}\left[1 + 0.033\cos\left(\frac{360n}{365}\right)\right]$ | $G_{sc} = 1{,}367\ \text{W/m}^2$, $n = 1\text{--}365$ |
| **Air mass** | $\text{AM} = 1/\cos\theta_z$ ($\theta_z \le 70^\circ$) | $\theta_z$ (zenith angle, deg) |
| **Horizontal irradiance** | $\text{GHI} = \text{DNI}\cos\theta_z + \text{DHI}$ | $\text{W/m}^2$ |
| **Solar declination (Cooper)** | $\delta = 23.45^\circ\sin\left[\frac{360(284+n)}{365}\right]$ | $\delta$ (deg) |
| **Hour angle & solar time** | $\omega = 15^\circ(\text{ST} - 12)$ | $\text{ST}$ (h), $\omega$ (deg, AM $< 0$) |
| **Solar altitude & zenith** | $\sin\alpha_s = \cos\theta_z = \sin\phi\sin\delta + \cos\phi\cos\delta\cos\omega$ | $\phi, \alpha_s, \theta_z$ (deg) |
| **Sunset angle & day length** | $\cos\omega_s = -\tan\phi\tan\delta$, $N = \frac{2}{15}\omega_s$ | $\omega_s$ (deg), $N$ (h) |
| **Due-south incidence ($\gamma=0^\circ$)** | $\cos\theta = \sin(\phi-\beta)\sin\delta + \cos(\phi-\beta)\cos\delta\cos\omega$ | $\beta$ (tilt angle, deg) |
| **Beam tilt factor & Liu-Jordan** | $R_b = \frac{\cos\theta}{\cos\theta_z}$; $G_T = G_b R_b + G_d\frac{1+\cos\beta}{2} + G\rho_g\frac{1-\cos\beta}{2}$ | $G_T$ ($\text{W/m}^2$), $\rho_g$ (albedo) |
| **Photon energy & band gap** | $E = hc/\lambda$ | $h = 6.626\times 10^{-34}\ \text{J}\cdot\text{s}$, $E_g(\text{Si}) = 1.12\ \text{eV}$ |
| **PV Fill Factor & efficiency** | $\text{FF} = \frac{V_{mp} I_{mp}}{V_{oc} I_{sc}}$, $\eta_{\text{PV}} = \frac{P_{mp}}{G_T A_m}$ | $\text{FF}, \eta_{\text{PV}}$ (dimensionless) |
| **NOCT cell temperature** | $T_c = T_a + \left(\frac{\text{NOCT}-20}{800}\right) G_T$ | $T_c, T_a, \text{NOCT}$ (${}^\circ\text{C}$) |
| **PV temperature-derated power** | $P_{\text{op}} = P_{mp,\text{STC}}\left(\frac{G_T}{1{,}000}\right)[1 + \gamma_P(T_c - 25)]$ | $\gamma_P$ ($/{}^\circ\text{C}$, negative) |
| **String sizing bounds** | $N_{s,\max} = \lfloor V_{\max,\text{inv}}/V_{oc,\text{cold}} \rfloor$, $N_{s,\min} = \lceil V_{\text{MPPT},\min}/V_{mp,\text{hot}} \rceil$ | integer modules/string |
| **IEC 61724 yields & PR** | $Y_r = H_{\text{POA}}/G_{\text{STC}}$, $Y_f = E_{\text{AC}}/P_{\text{DC,rated}}$, $\text{PR} = Y_f/Y_r$ | $Y_r, Y_f$ ($\text{h/yr}$), $\text{PR}$ |
| **Hottel-Whillier-Bliss (HWB)** | $Q_u = A_c F_R[G_T(\tau\alpha) - U_L(T_{f,i}-T_a)] = \dot{m} c_p(T_{f,o}-T_{f,i})$ | $Q_u$ ($\text{W}$), $U_L$ ($\text{W/m}^2\cdot\text{K}$) |
| **Collector efficiency & stagnation** | $\eta_c = F_R(\tau\alpha) - F_R U_L\frac{T_{f,i}-T_a}{G_T}$; $T_{\text{stag}} = T_a + \frac{F_R(\tau\alpha)}{F_R U_L}G_T$ | $T_{\text{stag}}$ (${}^\circ\text{C}$) |
| **CSP concentration & receiver** | $C = A_a/A_r$; $\eta_{\text{rec}} = \eta_{\text{opt}} - \frac{U_L(T_r-T_a) + \varepsilon\sigma(T_r^4-T_a^4)}{C G_{bn}}$ | $T_r, T_a$ ($\text{K}$), $\sigma = 5.67\times 10^{-8}$ |
| **Molten-salt TES mass** | $m_{\text{salt}} = \frac{E_{\text{th,TES}}}{c_{p,\text{salt}}(T_{\text{hot}}-T_{\text{cold}})}$ | $m_{\text{salt}}$ ($\text{kg}$), $c_p \approx 1.50\ \text{kJ/kg}\cdot\text{K}$ |

---

## Appendix B. Board traps

1. **Confusing irradiance ($\text{W/m}^2$) with irradiation/insolation ($\text{kWh/m}^2$).** Irradiance is instantaneous power density; irradiation is energy accumulated over an hour, day, or year.
2. **Using altitude angle $\alpha_s$ instead of zenith angle $\theta_z$ in Air Mass.** Air mass is $1/\cos\theta_z = 1/\sin\alpha_s$; plugging $\alpha_s$ into $1/\cos\alpha_s$ inverts the result.
3. **Mixing solar-constant conventions without checking the question.** Modern textbooks use $1{,}367\ \text{W/m}^2$ (WMO) or $1{,}361\ \text{W/m}^2$ (SORCE), whereas older Philippine board reviewers (*Capote & Mandawe p. 565*) print $1{,}200\ \text{kcal/h}\cdot\text{m}^2 = 1{,}396\ \text{W/m}^2$.
4. **Swapping pyranometer and pyrheliometer.** Pyranometers have a glass dome ($180^\circ$ view) and measure global ($\text{GHI}$); pyrheliometers have a tracking tube ($\sim 5^\circ$ view) and measure direct beam ($\text{DNI}$) only.
5. **Assuming PV power rises with temperature.** Rising cell temperature lowers silicon's $V_{oc}$ far more than it raises $I_{sc}$; net power drops by $0.30\%$ to $0.45\%$ per ${}^\circ\text{C}$ above $25{}^\circ\text{C}$.
6. **Using $25{}^\circ\text{C}$ inside the NOCT formula or $20{}^\circ\text{C}$ inside the STC derating formula.** NOCT is referenced to $20{}^\circ\text{C}$ ambient and $800\ \text{W/m}^2$; STC power derating is referenced to $25{}^\circ\text{C}$ cell temperature and $1{,}000\ \text{W/m}^2$.
7. **Sizing PV string $N_{s,\max}$ at STC instead of coldest morning $T_{c,\min}$.** Cold temperatures push $V_{oc}$ upward; ignoring $\beta_{V_{oc}}$ risks exceeding the inverter's maximum DC input voltage.
8. **Rounding $N_{s,\max}$ up or $N_{s,\min}$ down.** Always take the floor for $N_{s,\max}$ and the ceiling for $N_{s,\min}$.
9. **Assuming grid-tied PV keeps running during a utility blackout.** Anti-islanding rules (*IEEE 1547*) force standard grid-tied inverters to shut down immediately when grid voltage disappears unless a hybrid battery/transfer-switch system is installed.
10. **Using $\text{GHI}$ instead of $\text{DNI}$ in CSP calculations.** Concentrating mirrors cannot focus diffuse radiation; only $\text{DNI}$ ($G_{bn}$) enters the CSP receiver aperture.
11. **Plugging Celsius into the Stefan-Boltzmann $T_r^4 - T_a^4$ term.** Radiation heat loss requires absolute temperatures in kelvin ($T_K = T_C + 273.15$).
12. **Forgetting to divide CSP receiver losses by the concentration ratio $C$.** Thermal losses occur over the small receiver area $A_r$, whereas solar input enters across the large aperture area $A_a = C A_r$.

---

## Appendix C. Source index

### Textbook and standard mapping

| Source | Chapters / Sections / Pages | Where used in this pack |
|---|---|---|
| Duffie, Beckman, & Blair, *Solar Engineering of Thermal Processes, Photovoltaics and Wind* (5th ed.) | Chs. 1-2 (pp. 6-98), Ch. 6 (pp. 239-275), Ch. 7 (pp. 325-360), Ch. 23 (pp. 745-770) | Sections 1, 2, 3, 5, 6 (solar constant, Cooper declination, Liu-Jordan model, single-diode equation, HWB equation, CSP receiver balance) |
| Masters, *Renewable and Efficient Electric Power Systems* (2nd ed.) | Ch. 4 (pp. 157-195), Ch. 5 (pp. 205-268), Ch. 7 (CSP) | Sections 1, 2, 3, 4, 6 (AM1.5G, PV physics, NOCT, MPPT, string sizing, CSP) |
| Kalogirou, *Solar Energy Engineering: Processes and Systems* (2nd ed.) | Ch. 2 (pp. 105-112), Ch. 3 (pp. 160-175), Ch. 10 (pp. 545-580) | Sections 1, 5, 6 (pyranometers/pyrheliometers, selective coatings, CSP architectures, TES) |
| *IEC 61724-1:2021* & *IEEE 1547* | Photovoltaic system performance monitoring; DER interconnection | Section 4 (Reference Yield, Final Yield, Performance Ratio, anti-islanding) |
| Capote & Mandawe, *Power Plant Engineering Reviewer* | Ch. 13, pp. 565-566 | Section 1 footnote (board solar constant convention $1{,}200\ \text{kcal/h}\cdot\text{m}^2$) |
| DOE Philippines & World Bank *Global Solar Atlas* | Philippine solar irradiance and PSH data | Sections 1, 2, 4 (Philippine GHI $4.5\text{--}5.5\ \text{kWh/m}^2\cdot\text{day}$ and fixed-tilt practice) |

### Figure inventory

| Figure file | Section | Description & data basis |
|---|---|---|
| `re-sol-01-air-mass-radiation-components.webp` | Section 1 | Atmospheric path length / Air Mass geometry and beam/diffuse/reflected components on a tilted collector |
| `re-sol-02-solar-geometry-sun-path.webp` | Section 2 | Computed solar altitude curves and south-facing tilt factor $R_b$ for Cabanatuan City ($\phi = 15.5^\circ\text{N}$) |
| `re-sol-03-pv-iv-pv-curves.webp` | Section 3 | Computed I-V and P-V curves showing irradiance and cell-temperature effects for a $550\ \text{W}_p$ module |
| `re-sol-04-pv-system-string-architecture.webp` | Section 4 | Grid-tied PV string wiring, DC protection, MPPT inverter, and RA 9513 bi-directional net-metering schematic |
| `re-sol-05-hwb-collector-efficiency.webp` | Section 5 | Flat-plate collector heat-transfer schematic and computed Hottel-Whillier-Bliss efficiency curves (FPC vs. ETC) |
| `re-sol-06-csp-efficiency-vs-temperature.webp` | Section 6 | Computed CSP receiver loss vs. power-block gain and optimal operating temperature for trough ($C=65$) vs. tower ($C=600$) |

[^solar-constant]: Satellite radiometry (SORCE/TIM, 2008 onward) revised the Total Solar Irradiance (TSI) to $1{,}361\ \text{W/m}^2$, while *Duffie & Beckman* and the WMO standard retain $1{,}367\ \text{W/m}^2$ (a $0.44\%$ difference). Older Philippine ME board reviewers (*Capote & Mandawe p. 565*; *Agulan L9.0 PS, p. 7*) cite $1{,}200\ \text{kcal/h}\cdot\text{m}^2 = 1{,}396\ \text{W/m}^2$ for basic collector-interference problems. Use $1{,}367\ \text{W/m}^2$ for modern solar engineering unless a board problem states another value explicitly.
[^noct-nmot]: Newer *IEC 61215* datasheets replace NOCT with **Nominal Module Operating Temperature (NMOT)**, tested under the same $800\ \text{W/m}^2$, $20{}^\circ\text{C}$ ambient, and $1\ \text{m/s}$ wind conditions but with the module electrically loaded at MPP instead of open-circuit; NMOT runs $2{}^\circ\text{C}$ to $3{}^\circ\text{C}$ cooler than NOCT.
[^csp-philippines]: While utility-scale CSP is uncommon in the Philippines due to high diffuse-fraction humidity and monsoon cloud cover, CSP thermodynamics and collector classifications remain part of the CHED CMO 97 Renewable Energy curriculum and the PRC PIPE board syllabus (see [[Non-conventional and Nuclear Power Plants]]).
