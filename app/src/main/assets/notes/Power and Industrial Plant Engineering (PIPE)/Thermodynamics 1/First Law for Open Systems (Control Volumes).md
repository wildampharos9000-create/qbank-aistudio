---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 1
topic: "First law & energy analysis"
subtopic:
  - "Open systems & steady flow"
semester: 2nd Year - 1st Semester
board-subject: PIPE
status: unread
concepts:
  - Conservation of mass and continuity equation
  - Mass flow rate and volume flow rate
  - Flow work and total energy of a flowing fluid
  - Steady-flow energy equation (SFEE)
  - Nozzles and diffusers
  - Turbines, compressors, pumps, and fans
  - Throttling valves and isenthalpic expansion
  - Mixing chambers and heat exchangers
  - Pipe and duct flow energy balance
  - Unsteady-flow and uniform-flow tank charging and discharging
sources:
  - "Çengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 5 (pp. 213-252; PDF pp. 240-279)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 1A, pp. 3, 5 (carried over from prior note)"
tags:
  - First-law-and-energy-analysis
  - Open-systems-and-steady-flow
needs:
  - "[[Energy, Work, Heat, and the First Law for Closed Systems]]"
---

# First Law for Open Systems (Control Volumes)

> [!abstract] Overview
> - **Section 1 — Conservation of Mass:** Mass and volume flow rates ($\dot{m}, \dot{\mathcal{V}}$), average cross-sectional velocity, control-volume mass balance, steady-flow continuity ($\rho_1 V_1 A_1 = \rho_2 V_2 A_2$), and incompressible flow vs. compressible flow (Worked Examples 1 and 2).
> - **Section 2 — Flow Work & Energy Transport:** Flow work ($Pv$), why enthalpy $h = u + Pv$ replaces internal energy $u$ in open-system energy balances, and total flowing energy $\theta = h + \text{ke} + \text{pe}$ (Worked Example 3).
> - **Section 3 — Steady-Flow Energy Equation (SFEE):** Rate and unit-mass forms of the steady-flow First Law, sign-convention comparison between textbook and Philippine board-reviewer forms, and magnitude benchmarks for kinetic and potential energy changes.
> - **Section 4 — Steady-Flow Engineering Devices:** Device-specific simplifications and full calculations for nozzles and diffusers (Worked Examples 4 and 5), compressors and steam turbines (Worked Examples 6 and 7), throttling valves (Worked Example 8), mixing chambers and heat exchangers (Worked Examples 9 and 10), and pipe/duct heating (Worked Example 11).
> - **Section 5 — Unsteady-Flow (Transient) Processes:** Uniform-flow idealization, tank charging and discharging balances, conversion of flow energy to internal energy during charging, and the general Reynolds Transport Theorem bridge (Worked Examples 12 and 13).
> - **Section 6 & Study Aids:** Seven folded self-checks, the **Board-Exam Solving Guide (Under 3 Minutes)**, and **Appendices A–C**. Closed-system nonflow balances and the throttling-calorimeter quality derivation live in [[Energy, Work, Heat, and the First Law for Closed Systems]].

**Sources.** Primary textbook spine: Yunus A. Çengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th ed. (McGraw-Hill, 2015), Chapter 5 (pp. 213–252; PDF pp. 240–279). Philippine board layer: Roger S. Capote and Joel A. Mandawe, *Power Plant Engineering Reviewer*, Ch. 1A, pp. 3, 5.

**How to read this pack.** Sections 1 through 3 establish the two conservation laws for open systems (mass and energy) and explain why enthalpy enters every flowing-stream balance. Section 4 applies those two balances to the seven standard steady-flow devices tested in Thermodynamics 1 and Power Plant Engineering. Section 5 handles transient filling and emptying problems where control-volume mass and energy change with time.

**Assumed background.** Control-volume boundaries and pressure/density basics from [[Introduction, Systems, and Basic Concepts]], steam and refrigerant property tables and quality interpolation from [[Properties of Pure Compressible Substances]], ideal-gas properties and specific heats from [[Equations of State; Ideal and Real Gases]], and closed-system energy balances from [[Energy, Work, Heat, and the First Law for Closed Systems]] (see [[Thermodynamics 1 Overview]]).

---

## 1. Conservation of mass in control volumes

Unlike a closed system (fixed mass), an **open system (control volume)** allows mass to cross the control surface at one or more inlets and outlets. Every energy balance on a control volume begins with a mass balance because each kilogram of fluid entering or leaving carries thermal, mechanical, and flow energy across the boundary *(Çengel Ch. 5, §5-1, p. 214)*.

### 1.1 Mass flow rate, average velocity, and volume flow rate

> [!info] Mass flow rate ($\dot{m}$)
> **Mass flow rate** is the amount of mass flowing through a cross section per unit time.
>
> Formula: $\dot{m} = \int_{A_c} \rho V_n\,dA_c = \rho V_{\text{avg}} A_c = \rho V A_c$
>
> Units: $\text{kg/s}$ ($\text{lbm/s}$)
>
> *(Çengel Ch. 5, §5-1, pp. 214–215)*

Because fluid sticks to a solid pipe wall (the no-slip condition), the local normal velocity $V_n$ varies from zero at the wall to a maximum near the centerline. Engineers replace the exact integral over the cross-sectional area $A_c$ with a uniform **average velocity** $V_{\text{avg}}$ (written simply as $V$) that delivers the same flow rate *(Çengel Ch. 5, §5-1, p. 215)*:

$$V_{\text{avg}} = \frac{1}{A_c} \int_{A_c} V_n\,dA_c$$

> [!info] Volume flow rate ($\dot{\mathcal{V}}$)
> **Volume flow rate** is the volume of fluid flowing through a cross section per unit time. (Many fluid-mechanics texts denote volume flow rate by $Q$; thermodynamics texts use $\dot{\mathcal{V}}$ to prevent confusion with heat transfer $Q$.)
>
> Formula: $\dot{\mathcal{V}} = \int_{A_c} V_n\,dA_c = V A_c$
>
> Units: $\text{m}^3/\text{s}$ ($\text{ft}^3/\text{s}$ or $\text{gpm}$)
>
> *(Çengel Ch. 5, §5-1, p. 215)*

Mass flow rate and volume flow rate are connected through fluid density $\rho$ or specific volume $v = 1/\rho$:

$$\dot{m} = \rho \dot{\mathcal{V}} = \frac{\dot{\mathcal{V}}}{v} = \rho V A_c = \frac{V A_c}{v}$$

> [!tip] Quick fact
> In SI calculations, $1\ \text{m}^3 = 1000\ \text{L}$, and liquid water at room conditions has $\rho \approx 1000\ \text{kg/m}^3 = 1.0\ \text{kg/L}$, so $\dot{\mathcal{V}}$ in $\text{L/s}$ equals $\dot{m}$ in $\text{kg/s}$ numerically. In English calculations, $1\ \text{US gal} = 3.7854\ \text{L}$ and $1\ \text{ft}^3 = 7.4805\ \text{gal}$. *(Çengel Ch. 5, §5-1, p. 220)*

### 1.2 General and steady-flow mass balance

> [!info] Conservation of mass principle (control volume)
> **Conservation of mass** states that the net mass transfer to or from a control volume during a time interval $\Delta t$ equals the net change in total mass within the control volume during $\Delta t$.
>
> Formula (total / rate): $m_{\text{in}} - m_{\text{out}} = \Delta m_{\text{CV}}$, $\qquad \dot{m}_{\text{in}} - \dot{m}_{\text{out}} = \dfrac{dm_{\text{CV}}}{dt}$
>
> Units: $\text{kg}$ ($\text{lbm}$) and $\text{kg/s}$ ($\text{lbm/s}$)
>
> *(Çengel Ch. 5, §5-1, pp. 216–217)*

Summing across discrete inlets and outlets gives the working rate balance for any control volume *(Çengel Ch. 5, §5-1, p. 218)*:

$$\sum_{\text{in}} \dot{m} - \sum_{\text{out}} \dot{m} = \frac{dm_{\text{CV}}}{dt}$$

During a **steady-flow process**, the mass contained within the control volume stays constant ($m_{\text{CV}} = \text{const}$), so $dm_{\text{CV}}/dt = 0$ and the steady-flow mass balance reduces to:

$$\sum_{\text{in}} \dot{m} = \sum_{\text{out}} \dot{m}$$

For a **single-stream** steady-flow device (one inlet at state 1, one outlet at state 2), this yields the steady-flow **continuity equation** *(Çengel Ch. 5, §5-1, p. 219; Capote & Mandawe, p. 3; see also [[Introduction, Systems, and Basic Concepts]])*:

$$\dot{m}_1 = \dot{m}_2 \implies \rho_1 V_1 A_1 = \rho_2 V_2 A_2 \implies \frac{V_1 A_1}{v_1} = \frac{V_2 A_2}{v_2}$$

When the fluid is **incompressible** ($\rho_1 = \rho_2 = \text{const}$, a standard approximation for liquids), density cancels and volume flow rate is conserved as well:

$$\sum_{\text{in}} \dot{\mathcal{V}} = \sum_{\text{out}} \dot{\mathcal{V}}, \qquad \text{or for a single stream:} \qquad \dot{\mathcal{V}}_1 = \dot{\mathcal{V}}_2 \implies V_1 A_1 = V_2 A_2$$

> [!warning] No "conservation of volume" for gases and vapors
> Volume flow rate $\dot{\mathcal{V}}$ is conserved **only** when density is constant. In an air compressor, steam turbine, or gas nozzle, density changes strongly from inlet to outlet: $\dot{m}_1 = \dot{m}_2$ always holds in steady flow, whereas $\dot{\mathcal{V}}_2$ can be several times smaller or larger than $\dot{\mathcal{V}}_1$. *(Çengel Ch. 5, §5-1, p. 219)*

![[1.6-01-mass-conservation-continuity.png|480]]
*Left: parabolic pipe velocity profile $V_n(r)$ vs. equivalent average velocity $V_{\text{avg}}$. Right: steady-flow air compressor showing $\dot{m}_1 = \dot{m}_2$ while $\dot{\mathcal{V}}_2 < \dot{\mathcal{V}}_1$ due to higher exit density. Adapted from Çengel & Boles, Figs. 5-3, 5-4, and 5-9, pp. 215, 219.*

> [!example] Worked Example 1. Water Flow Through a Garden Hose Nozzle (Çengel Example 5-1)
> A garden hose attached with a nozzle is used to fill a $10\text{-gal}$ bucket. The inner diameter of the hose is $2\ \text{cm}$, and it reduces to $0.8\ \text{cm}$ at the nozzle exit. If it takes $50\ \text{s}$ to fill the bucket with water, determine (a) the volume and mass flow rates of water through the hose, and (b) the average velocity of water at the nozzle exit. *(Çengel Ch. 5, pp. 219–220)*
>
> **Basis.** Steady, incompressible water flow with no splashing loss; $\rho = 1000\ \text{kg/m}^3 = 1\ \text{kg/L}$; $1\ \text{US gal} = 3.7854\ \text{L}$.
>
> **Step 1. (a) Volume flow rate and mass flow rate.**
> $$\dot{\mathcal{V}} = \frac{\mathcal{V}}{\Delta t} = \left(\frac{10\ \text{gal}}{50\ \text{s}}\right)\left(\frac{3.7854\ \text{L}}{1\ \text{gal}}\right) = 0.757\ \text{L/s}$$
> $$\dot{m} = \rho \dot{\mathcal{V}} = \left(1\ \frac{\text{kg}}{\text{L}}\right)\left(0.7571\ \frac{\text{L}}{\text{s}}\right) = 0.757\ \text{kg/s}$$
>
> **Step 2. (b) Nozzle exit cross-sectional area.**
> $$A_e = \pi r_e^2 = \pi (0.4\ \text{cm})^2 = 0.5027\ \text{cm}^2 = 0.5027 \times 10^{-4}\ \text{m}^2$$
>
> **Step 3. Exit velocity from $\dot{\mathcal{V}} = V_e A_e$.**
> $$V_e = \frac{\dot{\mathcal{V}}}{A_e} = \frac{0.7571\ \text{L/s}}{0.5027 \times 10^{-4}\ \text{m}^2}\left(\frac{1\ \text{m}^3}{1000\ \text{L}}\right) = 15.1\ \text{m/s}$$
>
> > [!success] Answer
> > (a) $\dot{\mathcal{V}} = 0.757\ \text{L/s}$, $\dot{m} = 0.757\ \text{kg/s}$; (b) $V_e = 15.1\ \text{m/s}$ (about six times the $2.41\ \text{m/s}$ velocity inside the $2\text{-cm}$ hose).

> [!example] Worked Example 2. Unsteady Discharge of Water from a Tank (Çengel Example 5-2)
> A $4\text{-ft-high}$, $3\text{-ft-diameter}$ cylindrical water tank whose top is open to the atmosphere is initially filled with water. Now the discharge plug near the bottom of the tank is pulled out, and a water jet whose diameter is $0.5\ \text{in}$ streams out. The average velocity of the jet is approximated as $V = \sqrt{2gh}$, where $h$ is the height of water in the tank measured from the center of the hole and $g$ is the gravitational acceleration. Determine how long it takes for the water level in the tank to drop to $2\ \text{ft}$ from the bottom. *(Çengel Ch. 5, pp. 220–221)*
>
> **Basis.** Incompressible water ($\rho = \text{const}$); distance from tank bottom to hole center neglected ($h_0 = 4\ \text{ft}$, $h_2 = 2\ \text{ft}$); $g = 32.2\ \text{ft/s}^2$; variable water control volume.
>
> **Step 1. Unsteady mass balance on the water in the tank.**
> $$\dot{m}_{\text{in}} - \dot{m}_{\text{out}} = \frac{dm_{\text{CV}}}{dt}$$
> $$0 - \rho \sqrt{2gh}\,A_{\text{jet}} = \frac{d(\rho A_{\text{tank}} h)}{dt}$$
>
> **Step 2. Cancel $\rho$, substitute $A = \pi D^2 / 4$, and separate variables.**
> $$-\sqrt{2gh}\,\left(\frac{\pi D_{\text{jet}}^2}{4}\right) = \left(\frac{\pi D_{\text{tank}}^2}{4}\right)\frac{dh}{dt}$$
> $$dt = -\left(\frac{D_{\text{tank}}}{D_{\text{jet}}}\right)^2 \frac{dh}{\sqrt{2gh}}$$
>
> **Step 3. Integrate from $t = 0$ ($h = h_0$) to $t$ ($h = h_2$) and substitute values.**
> $$\int_0^t dt = -\frac{1}{\sqrt{2g}}\left(\frac{D_{\text{tank}}}{D_{\text{jet}}}\right)^2 \int_{h_0}^{h_2} h^{-1/2}\,dh \implies t = \frac{\sqrt{h_0} - \sqrt{h_2}}{\sqrt{g/2}}\left(\frac{D_{\text{tank}}}{D_{\text{jet}}}\right)^2$$
> $$t = \frac{\sqrt{4\ \text{ft}} - \sqrt{2\ \text{ft}}}{\sqrt{(32.2/2)\ \text{ft/s}^2}} \left(\frac{3 \times 12\ \text{in}}{0.5\ \text{in}}\right)^2 = 756.8\ \text{s} = 12.6\ \text{min}$$
>
> > [!success] Answer
> > $t = 12.6\ \text{min}$ ($757\ \text{s}$). Setting $h_2 = 0$ shows the bottom half takes $43.1 - 12.6 = 30.5\ \text{min}$ because exit velocity drops as $\sqrt{h}$.

---

## 2. Flow work and energy transport by mass

### 2.1 Flow work and why $H$ replaces $U$

Unlike a closed system, a control volume has fluid continuously pushed across its inlets and outlets by the upstream or downstream fluid. That pushing work is **flow work** (or **flow energy**) *(Çengel Ch. 5, §5-2, pp. 221–222)*.

> [!info] Flow work ($W_{\text{flow}}, w_{\text{flow}}$)
> **Flow work** is the mechanical work required to push a fluid element into or out of a control volume against the local pressure $P$. Consider a fluid element of volume $\mathcal{V} = A L$ and pressure $P$; the upstream fluid exerts a force $F = PA$ over distance $L$.
>
> Formula: $W_{\text{flow}} = FL = PAL = P\mathcal{V}$, $\qquad w_{\text{flow}} = \dfrac{W_{\text{flow}}}{m} = Pv = \dfrac{P}{\rho}$
>
> Units: $W_{\text{flow}}$ in $\text{kJ}$ ($\text{Btu}$); $w_{\text{flow}}$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$)
>
> *(Çengel Ch. 5, §5-2, p. 222)*

> [!tip] Quick fact
> A stationary fluid inside a closed tank has **zero** flow work because no mass crosses a boundary; $Pv$ represents energy transfer only when a stream crosses a control surface. Also remember $1\ \text{kPa}\cdot\text{m}^3 = 1\ \text{kJ}$ directly, whereas in English units $P(\text{psia})\cdot v(\text{ft}^3/\text{lbm})$ must be multiplied by $144/778.17$ to obtain $\text{Btu/lbm}$. *(Çengel Ch. 5, §5-2, p. 222)*

Adding flow work to the internal energy a flowing stream carries gives **enthalpy** *(Capote & Mandawe, p. 5; Çengel Ch. 5, §5-2, p. 223)*:

$$H = U + PV \qquad \text{or per unit mass:} \qquad h = u + Pv$$

> [!note] Why $H$, not $U$, appears in an open-system energy balance
> $H=U+PV$ is a property combination valid at any state, whatever the process. In an *open* system $PV$ is the flow work a moving stream carries with it, so $H$ is the total thermal-plus-flow energy a stream transports across a control surface — which is why $H$, not $U$, appears in the steady-flow energy equation below (contrast the *closed*-system First Law, $Q=\Delta U + W_n$, in [[Energy, Work, Heat, and the First Law for Closed Systems]]).

### 2.2 Total energy of a flowing fluid and mass transport rate

A nonflowing fluid element possesses three energy forms per unit mass: internal, kinetic, and potential ($e = u + \text{ke} + \text{pe} = u + V^2/2 + gz$). A flowing stream carries those three forms plus flow energy $Pv$. Its total unit-mass energy $\theta$ is *(Çengel Ch. 5, §5-2, pp. 222–223)*:

$$\theta = Pv + e = Pv + u + \frac{V^2}{2} + gz = h + \frac{V^2}{2} + gz$$

> [!info] Energy transport by mass ($\dot{E}_{\text{mass}}, E_{\text{mass}}$)
> When a fluid stream of uniform properties flows across a control surface at mass flow rate $\dot{m}$, the rate of energy transported with the stream is $\dot{m}\theta$.
>
> Formula: $\dot{E}_{\text{mass}} = \dot{m}\theta = \dot{m}\left(h + \dfrac{V^2}{2} + gz\right)$, $\qquad E_{\text{mass}} = m\theta = m\left(h + \dfrac{V^2}{2} + gz\right)$
>
> Units: $\dot{E}_{\text{mass}}$ in $\text{kW}$ ($\text{Btu/s}$); $E_{\text{mass}}$ in $\text{kJ}$ ($\text{Btu}$)
>
> *(Çengel Ch. 5, §5-2, pp. 223–224)*

![[1.6-02-flow-work-and-theta.png|480]]
*Left: imaginary piston pushing a fluid element into a control volume ($W_{\text{flow}} = P\mathcal{V}$). Right: comparison of nonflowing energy $e$ and flowing stream energy $\theta = h + \text{ke} + \text{pe}$. Adapted from Çengel & Boles, Figs. 5-12 and 5-15, pp. 221–222.*

> [!example] Worked Example 3. Energy Transport by Steam Leaving a Pressure Cooker (Çengel Example 5-3)
> Steam is leaving a $4\text{-L}$ pressure cooker whose operating pressure is $150\ \text{kPa}$. The amount of liquid in the cooker decreases by $0.6\ \text{L}$ in $40\ \text{min}$ after steady operating conditions are established, and the cross-sectional area of the exit opening is $8\ \text{mm}^2$. Determine (a) the mass flow rate of the steam and the exit velocity, (b) the total and flow energies of the steam per unit mass, and (c) the rate at which energy leaves the cooker by steam. *(Çengel Ch. 5, pp. 224–225)*
>
> **Basis.** Steady saturation conditions inside the cooker at $150\ \text{kPa}$ (Table A-5): $v_f = 0.001053\ \text{m}^3/\text{kg}$, $v_g = 1.1594\ \text{m}^3/\text{kg}$, $u_g = 2519.2\ \text{kJ/kg}$, $h_g = 2693.1\ \text{kJ/kg}$; kinetic and potential energies neglected in $\theta$.
>
> **Step 1. (a) Mass evaporated, mass flow rate, and exit velocity.**
> $$m = \frac{\Delta \mathcal{V}_{\text{liquid}}}{v_f} = \frac{0.6\ \text{L}}{0.001053\ \text{m}^3/\text{kg}}\left(\frac{1\ \text{m}^3}{1000\ \text{L}}\right) = 0.570\ \text{kg}$$
> $$\dot{m} = \frac{m}{\Delta t} = \frac{0.5698\ \text{kg}}{(40\ \text{min})(60\ \text{s/min})} = 2.374 \times 10^{-4}\ \text{kg/s} \approx 2.37 \times 10^{-4}\ \text{kg/s}$$
> $$V = \frac{\dot{m} v_g}{A_c} = \frac{(2.374 \times 10^{-4}\ \text{kg/s})(1.1594\ \text{m}^3/\text{kg})}{8 \times 10^{-6}\ \text{m}^2} = 34.4\ \text{m/s}$$
> *(Rounding $\dot{m}$ to $2.37 \times 10^{-4}\ \text{kg/s}$ as in Çengel gives $34.3\ \text{m/s}$.)*
>
> **Step 2. (b) Flow energy and total flowing energy per unit mass.**
> $$e_{\text{flow}} = Pv = h_g - u_g = 2693.1 - 2519.2 = 173.9\ \text{kJ/kg}$$
> $$\theta = h_g + \text{ke} + \text{pe} \approx h_g = 2693.1\ \text{kJ/kg}$$
> *(Check on neglected kinetic energy: $\text{ke} = (34.4\ \text{m/s})^2 / (2 \times 1000) = 0.59\ \text{kJ/kg} \ll 2693.1\ \text{kJ/kg}$.)*
>
> **Step 3. (c) Rate of energy leaving by steam.**
> $$\dot{E}_{\text{mass}} = \dot{m}\theta = (2.374 \times 10^{-4}\ \text{kg/s})(2693.1\ \text{kJ/kg}) = 0.639\ \text{kW}$$
> *(Using Çengel's rounded $\dot{m} = 2.37 \times 10^{-4}\ \text{kg/s}$ gives $0.638\ \text{kW}$.)*
>
> > [!success] Answer
> > (a) $\dot{m} = 2.37 \times 10^{-4}\ \text{kg/s}$, $V = 34.3\text{–}34.4\ \text{m/s}$; (b) $e_{\text{flow}} = 173.9\ \text{kJ/kg}$, $\theta = 2693.1\ \text{kJ/kg}$; (c) $\dot{E}_{\text{mass}} = 0.638\text{–}0.639\ \text{kW}$.

---

## 3. Energy analysis of steady-flow systems

### 3.1 Steady-flow conditions and the SFEE

> [!info] Steady-flow process
> A **steady-flow process** is one during which fluid flows through a control volume steadily: properties may vary from point to point inside the control volume, but at any fixed point they do not change with time. Consequently, total volume ($\mathcal{V}_{\text{CV}}$), total mass ($m_{\text{CV}}$), and total energy ($E_{\text{CV}}$) inside the control volume remain constant ($\Delta m_{\text{CV}} = 0$, $\Delta E_{\text{CV}} = 0$, $W_b = 0$).
>
> *(Çengel Ch. 5, §5-3, p. 225)*

Because $dE_{\text{CV}}/dt = 0$, the First Law rate balance $\dot{E}_{\text{in}} - \dot{E}_{\text{out}} = dE_{\text{CV}}/dt$ reduces to $\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$ *(Çengel Ch. 5, §5-3, p. 226)*:

$$\dot{Q}_{\text{in}} + \dot{W}_{\text{in}} + \sum_{\text{in}} \dot{m}\left(h + \frac{V^2}{2} + gz\right) = \dot{Q}_{\text{out}} + \dot{W}_{\text{out}} + \sum_{\text{out}} \dot{m}\left(h + \frac{V^2}{2} + gz\right)$$

Grouping heat as net heat input $\dot{Q} = \dot{Q}_{\text{in}} - \dot{Q}_{\text{out}}$ and work as net work output $\dot{W} = \dot{W}_{\text{out}} - \dot{W}_{\text{in}}$ yields the standard **Steady-Flow Energy Equation (SFEE)** *(Çengel Ch. 5, §5-3, p. 227)*:

$$\dot{Q} - \dot{W} = \sum_{\text{out}} \dot{m}\left(h + \frac{V^2}{2} + gz\right) - \sum_{\text{in}} \dot{m}\left(h + \frac{V^2}{2} + gz\right)$$

For a **single-stream** steady-flow device ($\dot{m}_1 = \dot{m}_2 = \dot{m}$), dividing by $\dot{m}$ gives the rate form and unit-mass form:

$$\dot{Q} - \dot{W} = \dot{m}\left[(h_2 - h_1) + \frac{V_2^2 - V_1^2}{2} + g(z_2 - z_1)\right]$$

$$q - w = (h_2 - h_1) + \frac{V_2^2 - V_1^2}{2} + g(z_2 - z_1)$$

where $q = \dot{Q}/\dot{m}$ and $w = \dot{W}/\dot{m}$.

> [!info] First Law of Thermodynamics (Philippine reviewer steady-flow form)
> Energy cannot be created nor destroyed; it can only be transformed from one form to another. Balancing all energy entering against all energy leaving a single-stream steady-flow system gives:
>
> Formula: $PE_1 + KE_1 + H_1 + Q = PE_2 + KE_2 + H_2 + W$
>
> where $PE$ = potential energy, $KE$ = kinetic energy, and $H = U + PV$ = enthalpy.
>
> *(Capote & Mandawe, p. 5)*

![[ppe-ch01a-thermo-fig-01.png|480]]
*Energy balance on a steady-flow system: inlet stream 1 carrying $PE_1, KE_1, H_1$; heat $Q$ entering; work $W$ leaving; outlet stream 2 carrying $PE_2, KE_2, H_2$. Source: Capote & Mandawe, Ch. 1A, p. 5.*

![[1.6-03-sfee-control-volume.png|480]]
*General steady-flow control volume under the textbook sign convention ($\dot{Q}_{\text{net,in}} > 0$, $\dot{W}_{\text{net,out}} > 0$). Adapted from Çengel & Boles, §5-3, pp. 225–227.*

> [!note] Sign-convention bridge: Çengel vs. Capote & Mandawe
> Both equations represent the exact same energy balance:
> - **Sign-defined form ($\dot{Q} - \dot{W} = \Delta \dot{E}_{\text{stream}}$):** $\dot{Q} > 0$ means heat **into** the CV (heat rejected is negative), and $\dot{W} > 0$ means work **out of** the CV (compressor or pump power input is negative).
> - **All-positive balance form ($\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$):** Write $\dot{Q}_{\text{in}}$, $\dot{Q}_{\text{out}}$, $\dot{W}_{\text{in}}$, and $\dot{W}_{\text{out}}$ explicitly on their respective sides as positive numbers (matching Capote & Mandawe's stream diagram when $Q$ enters and $W$ leaves). Using $\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$ prevents sign errors on pumps, compressors, and cooled devices. *(Çengel Ch. 5, §5-3, pp. 226–227; Capote & Mandawe, p. 5)*

### 3.2 Kinetic and potential energy conversion factors and magnitudes

Every term in the unit-mass SFEE must share the same energy unit ($\text{kJ/kg}$ or $\text{Btu/lbm}$). Because $V^2/2$ comes out in $\text{m}^2/\text{s}^2 \equiv \text{J/kg}$ (or $\text{ft}^2/\text{s}^2$) and $g z$ comes out in $\text{J/kg}$ (or $\text{ft}\cdot\text{lbf/lbm}$), divide SI mechanical terms by $1000$ and apply $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ and $J = 778.17\ \text{ft}\cdot\text{lbf/Btu}$ in English units *(Çengel Ch. 5, §5-3, pp. 227–228)*:

| Quantity | SI conversion to $\text{kJ/kg}$ | English conversion to $\text{Btu/lbm}$ | Magnitude for $1\ \text{kJ/kg}$ |
|---|---|---|---|
| **Kinetic energy** ($\frac{V^2}{2}$) | Divide $\frac{V^2}{2}$ ($\text{m}^2/\text{s}^2$) by $1000$ | Divide $\frac{V^2}{2}$ ($\text{ft}^2/\text{s}^2$) by $25{,}037$ ($= 32.174 \times 778.17$) | $V \approx 44.7\ \text{m/s}$ ($0 \to 45\ \text{m/s}$ gives $1\ \text{kJ/kg}$) |
| **Potential energy** ($gz$) | Divide $g z$ ($\text{m}^2/\text{s}^2$) by $1000$ | Divide $\frac{g}{g_c} z$ ($\text{ft}\cdot\text{lbf/lbm}$) by $778.17$ | $\Delta z \approx 102\ \text{m}$ (at $g = 9.81\ \text{m/s}^2$) |

> [!tip] Quick fact
> A $1\ \text{kJ/kg}$ change in energy requires a velocity jump from $0$ to $45\ \text{m/s}$ or an elevation rise of $102\ \text{m}$. However, at high initial speed ($500\ \text{m/s} \to 502\ \text{m/s}$), a tiny $2\ \text{m/s}$ increase still adds $1\ \text{kJ/kg}$ because $\Delta\text{ke} = (V_2^2 - V_1^2)/2$ scales with $V_{\text{avg}}\Delta V$. Never drop $\Delta\text{ke}$ blindly when velocities are already large. *(Çengel Ch. 5, §5-3, p. 228)*

---

## 4. Steady-flow engineering devices

Many power-plant and industrial components run continuously under steady conditions. Applying the mass balance and SFEE to each device eliminates whichever terms are zero or negligible *(Çengel Ch. 5, §5-4, pp. 228–242)*.

### 4.1 Nozzles and diffusers

> [!info] Nozzle and diffuser
> A **nozzle** is a flow-shaping duct that increases fluid velocity at the expense of pressure ($V_2 \gg V_1$, $P_2 < P_1$). A **diffuser** is a flow-shaping duct that increases fluid pressure by decelerating the stream ($V_2 \ll V_1$, $P_2 > P_1$). For **subsonic** flow, a nozzle converges and a diffuser diverges; for **supersonic** flow, the area behavior reverses.
>
> Simplified SFEE ($\dot{W} = 0$, $\dot{Q} \approx 0$, $\Delta\text{pe} \approx 0$): $h_1 + \dfrac{V_1^2}{2} = h_2 + \dfrac{V_2^2}{2}$
>
> *(Çengel Ch. 5, §5-4.1, p. 229)*

> [!tip] Quick fact
> For nozzles and diffusers: shaft/electrical work is always zero ($\dot{W} = 0$), potential energy change is negligible ($\Delta\text{pe} \approx 0$), heat transfer is usually small ($\dot{Q} \approx 0$) unless specified, and kinetic energy change $\Delta\text{ke}$ is the central term and must be retained. *(Çengel Ch. 5, §5-4.1, p. 229)*

![[1.6-04-nozzle-diffuser-turbomachinery.png|480]]
*Top: subsonic nozzle (enthalpy converted to kinetic energy) and subsonic diffuser (kinetic energy recovered as enthalpy and pressure). Bottom: adiabatic turbine ($\dot{W}_{\text{out}} > 0$) and compressor/pump ($\dot{W}_{\text{in}} > 0$). Adapted from Çengel & Boles, §5-4.1 and §5-4.2, pp. 229–234.*

> [!example] Worked Example 4. Deceleration of Air in a Jet-Engine Diffuser (Çengel Example 5-4)
> Air at $10{}^\circ\text{C}$ and $80\ \text{kPa}$ enters the diffuser of a jet engine steadily with a velocity of $200\ \text{m/s}$. The inlet area of the diffuser is $0.4\ \text{m}^2$. The air leaves the diffuser with a velocity that is very small compared with the inlet velocity. Determine (a) the mass flow rate of the air and (b) the temperature of the air leaving the diffuser. *(Çengel Ch. 5, pp. 229–230)*
>
> **Basis.** Steady flow; ideal gas ($R = 0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$); $\dot{Q} \approx 0$, $\dot{W} = 0$, $\Delta\text{pe} \approx 0$, $V_2 \approx 0$; air properties from Table A-17 ($T_1 = 283\ \text{K}$).
>
> **Step 1. (a) Inlet specific volume and mass flow rate.**
> $$v_1 = \frac{R T_1}{P_1} = \frac{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(283\ \text{K})}{80\ \text{kPa}} = 1.0153\ \text{m}^3/\text{kg}$$
> $$\dot{m} = \frac{V_1 A_1}{v_1} = \frac{(200\ \text{m/s})(0.4\ \text{m}^2)}{1.0153\ \text{m}^3/\text{kg}} = 78.8\ \text{kg/s}$$
>
> **Step 2. (b) Look up $h_1$ at $283\ \text{K}$ in Table A-17 and apply the diffuser SFEE.**
>
> | $T$ ($\text{K}$) | $h$ ($\text{kJ/kg}$) |
> |---|---|
> | $280$ | $280.13$ |
> | **$283$** | **$283.14$** |
> | $285$ | $285.14$ |
>
> $$f = \frac{283 - 280}{285 - 280} = 0.600 \implies h_1 = 280.13 + 0.600(285.14 - 280.13) = 283.14\ \text{kJ/kg}$$
> $$h_2 = h_1 + \frac{V_1^2 - V_2^2}{2} = 283.14\ \text{kJ/kg} + \frac{(200\ \text{m/s})^2 - 0}{2}\left(\frac{1\ \text{kJ/kg}}{1000\ \text{m}^2/\text{s}^2}\right) = 303.14\ \text{kJ/kg}$$
>
> **Step 3. Interpolate $T_2$ in Table A-17 at $h_2 = 303.14\ \text{kJ/kg}$.**
>
> | $T$ ($\text{K}$) | $h$ ($\text{kJ/kg}$) |
> |---|---|
> | $300$ | $300.19$ |
> | **$302.93$** | **$303.14$** |
> | $305$ | $305.22$ |
>
> $$f = \frac{303.14 - 300.19}{305.22 - 300.19} = 0.5865 \implies T_2 = 300 + 0.5865(305 - 300) = 302.93\ \text{K} \approx 303\ \text{K}$$
>
> > [!success] Answer
> > (a) $\dot{m} = 78.8\ \text{kg/s}$; (b) $T_2 = 303\ \text{K}$ ($29.9{}^\circ\text{C}$, a $20{}^\circ\text{C}$ rise from decelerating the flow).

> [!example] Worked Example 5. Acceleration of Steam in a Nozzle (Çengel Example 5-5)
> Steam at $250\ \text{psia}$ and $700{}^\circ\text{F}$ steadily enters a nozzle whose inlet area is $0.2\ \text{ft}^2$. The mass flow rate of steam through the nozzle is $10\ \text{lbm/s}$. Steam leaves the nozzle at $200\ \text{psia}$ with a velocity of $900\ \text{ft/s}$. Heat losses from the nozzle per unit mass of the steam are estimated to be $1.2\ \text{Btu/lbm}$. Determine (a) the inlet velocity and (b) the exit temperature of the steam. *(Çengel Ch. 5, pp. 230–231)*
>
> **Basis.** Steady flow; $\dot{W} = 0$, $\Delta\text{pe} \approx 0$, $q_{\text{out}} = 1.2\ \text{Btu/lbm}$; superheated steam Table A-6E; $1\ \text{Btu/lbm} = 25{,}037\ \text{ft}^2/\text{s}^2$.
>
> **Step 1. (a) Inlet state properties from Table A-6E and inlet velocity.**
> At $P_1 = 250\ \text{psia}$ and $T_1 = 700{}^\circ\text{F}$: $v_1 = 2.6883\ \text{ft}^3/\text{lbm}$, $h_1 = 1371.4\ \text{Btu/lbm}$.
> $$V_1 = \frac{\dot{m} v_1}{A_1} = \frac{(10\ \text{lbm/s})(2.6883\ \text{ft}^3/\text{lbm})}{0.2\ \text{ft}^2} = 134.4\ \text{ft/s}$$
>
> **Step 2. (b) Apply $\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$ to find exit enthalpy $h_2$.**
> $$h_2 = h_1 - q_{\text{out}} - \frac{V_2^2 - V_1^2}{2}$$
> $$h_2 = 1371.4\ \text{Btu/lbm} - 1.2\ \text{Btu/lbm} - \frac{(900\ \text{ft/s})^2 - (134.4\ \text{ft/s})^2}{2}\left(\frac{1\ \text{Btu/lbm}}{25{,}037\ \text{ft}^2/\text{s}^2}\right) = 1354.4\ \text{Btu/lbm}$$
>
> **Step 3. Interpolate $T_2$ in Table A-6E at $P_2 = 200\ \text{psia}$ and $h_2 = 1354.4\ \text{Btu/lbm}$.**
>
> | $T$ (${}^\circ\text{F}$) | $h$ ($\text{Btu/lbm}$) at $200\ \text{psia}$ |
> |---|---|
> | $600$ | $1322.3$ |
> | **$662.0$** | **$1354.4$** |
> | $700$ | $1374.1$ |
>
> $$f = \frac{1354.4 - 1322.3}{1374.1 - 1322.3} = 0.6197 \implies T_2 = 600 + 0.6197(700 - 600) = 662.0{}^\circ\text{F}$$
>
> > [!success] Answer
> > (a) $V_1 = 134.4\ \text{ft/s}$; (b) $T_2 = 662.0{}^\circ\text{F}$.

### 4.2 Turbines, compressors, pumps, and fans

> [!info] Turbine vs. compressor, pump, and fan
> A **turbine** extracts work from a flowing fluid as the fluid expands through blades attached to a rotating shaft ($\dot{W}_{\text{out}} > 0$, $P_2 < P_1$). **Compressors**, **pumps**, and **fans** require shaft work input ($\dot{W}_{\text{in}} > 0$) to raise fluid pressure or mobilize a stream: a **fan** increases gas pressure slightly to move air, a **compressor** raises gas pressure substantially, and a **pump** raises liquid pressure.
>
> Adiabatic, negligible $\Delta\text{ke}, \Delta\text{pe}$: $\dot{W}_{\text{turbine,out}} = \dot{m}(h_1 - h_2)$, $\qquad \dot{W}_{\text{comp,in}} = \dot{m}(h_2 - h_1)$
>
> *(Çengel Ch. 5, §5-4.2, p. 232)*

> [!tip] Quick fact
> Turbines are typically well insulated ($\dot{Q} \approx 0$) with negligible $\Delta\text{pe}$; exit velocities can be high, but $\Delta\text{ke}$ is usually under $2\%$ of $\Delta h$ unless velocities are given explicitly. Compressors also neglect $\Delta\text{ke}$ and $\Delta\text{pe}$, though cooled compressors have a non-zero $\dot{Q}_{\text{out}}$ that increases required shaft power relative to $\dot{m}(h_2 - h_1)$ if the same exit temperature is reached, or reduces exit enthalpy for a given pressure ratio. *(Çengel Ch. 5, §5-4.2, pp. 232–233)*

> [!example] Worked Example 6. Compressing Air by a Cooled Compressor (Çengel Example 5-6)
> Air at $100\ \text{kPa}$ and $280\ \text{K}$ is compressed steadily to $600\ \text{kPa}$ and $400\ \text{K}$. The mass flow rate of the air is $0.02\ \text{kg/s}$, and a heat loss of $16\ \text{kJ/kg}$ occurs during the process. Assuming the changes in kinetic and potential energies are negligible, determine the necessary power input to the compressor. *(Çengel Ch. 5, pp. 232–233)*
>
> **Basis.** Steady flow; ideal gas; $\Delta\text{ke} = \Delta\text{pe} = 0$; Table A-17 air enthalpies ($h_1$ at $280\ \text{K} = 280.13\ \text{kJ/kg}$, $h_2$ at $400\ \text{K} = 400.98\ \text{kJ/kg}$).
>
> **Step 1. Write the steady-flow rate balance ($\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$).**
> $$\dot{W}_{\text{in}} + \dot{m} h_1 = \dot{Q}_{\text{out}} + \dot{m} h_2$$
> $$\dot{W}_{\text{in}} = \dot{m} q_{\text{out}} + \dot{m}(h_2 - h_1)$$
>
> **Step 2. Substitute values with units.**
> $$\dot{W}_{\text{in}} = (0.02\ \text{kg/s})(16\ \text{kJ/kg}) + (0.02\ \text{kg/s})(400.98 - 280.13)\ \text{kJ/kg} = 0.320 + 2.417 = 2.74\ \text{kW}$$
>
> > [!success] Answer
> > $\dot{W}_{\text{in}} = 2.74\ \text{kW}$.

> [!example] Worked Example 7. Power Generation by a Steam Turbine (Çengel Example 5-7)
> The power output of an adiabatic steam turbine is $5\ \text{MW}$. Steam enters at $P_1 = 2\ \text{MPa}$, $T_1 = 400{}^\circ\text{C}$, $V_1 = 50\ \text{m/s}$, $z_1 = 10\ \text{m}$, and leaves at $P_2 = 15\ \text{kPa}$, $x_2 = 0.90$, $V_2 = 180\ \text{m/s}$, $z_2 = 6\ \text{m}$. (a) Compare the magnitudes of $\Delta h$, $\Delta\text{ke}$, and $\Delta\text{pe}$. (b) Determine the work done per unit mass of the steam flowing through the turbine. (c) Calculate the mass flow rate of the steam. *(Çengel Ch. 5, pp. 233–234)*
>
> **Basis.** Steady flow; adiabatic ($\dot{Q} = 0$); steam properties from Tables A-5 and A-6; $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. (a) Determine inlet and exit enthalpies and compute $\Delta h$, $\Delta\text{ke}$, and $\Delta\text{pe}$.**
> At $P_1 = 2\ \text{MPa}$, $T_1 = 400{}^\circ\text{C}$ (Table A-6): $h_1 = 3248.4\ \text{kJ/kg}$.
> At $P_2 = 15\ \text{kPa}$, $x_2 = 0.90$ (Table A-5: $h_f = 225.94\ \text{kJ/kg}$, $h_{fg} = 2372.3\ \text{kJ/kg}$):
> $$h_2 = h_f + x_2 h_{fg} = 225.94 + (0.90)(2372.3) = 2361.01\ \text{kJ/kg}$$
> $$\Delta h = h_2 - h_1 = 2361.01 - 3248.4 = -887.39\ \text{kJ/kg}$$
> $$\Delta\text{ke} = \frac{V_2^2 - V_1^2}{2} = \frac{(180\ \text{m/s})^2 - (50\ \text{m/s})^2}{2}\left(\frac{1\ \text{kJ/kg}}{1000\ \text{m}^2/\text{s}^2}\right) = +14.95\ \text{kJ/kg}$$
> $$\Delta\text{pe} = g(z_2 - z_1) = (9.81\ \text{m/s}^2)(6\ \text{m} - 10\ \text{m})\left(\frac{1\ \text{kJ/kg}}{1000\ \text{m}^2/\text{s}^2}\right) = -0.039\ \text{kJ/kg} \approx -0.04\ \text{kJ/kg}$$
>
> **Step 2. (b) Work output per unit mass.**
> $$\dot{m}\left(h_1 + \frac{V_1^2}{2} + gz_1\right) = \dot{W}_{\text{out}} + \dot{m}\left(h_2 + \frac{V_2^2}{2} + gz_2\right)$$
> $$w_{\text{out}} = -(\Delta h + \Delta\text{ke} + \Delta\text{pe}) = -(-887.39 + 14.95 - 0.04)\ \text{kJ/kg} = 872.48\ \text{kJ/kg}$$
>
> **Step 3. (c) Mass flow rate for $\dot{W}_{\text{out}} = 5000\ \text{kW}$.**
> $$\dot{m} = \frac{\dot{W}_{\text{out}}}{w_{\text{out}}} = \frac{5000\ \text{kJ/s}}{872.48\ \text{kJ/kg}} = 5.73\ \text{kg/s}$$
>
> > [!success] Answer
> > (a) $\Delta h = -887.39\ \text{kJ/kg}$, $\Delta\text{ke} = 14.95\ \text{kJ/kg}$ ($1.7\%$ of $|\Delta h|$), $\Delta\text{pe} = -0.04\ \text{kJ/kg}$ ($< 0.005\%$); (b) $w_{\text{out}} = 872.48\ \text{kJ/kg}$; (c) $\dot{m} = 5.73\ \text{kg/s}$.

### 4.3 Throttling valves

> [!info] Throttling valve
> A **throttling valve** is any flow-restricting device (adjustable valve, porous plug, capillary tube, or orifice) that causes a large pressure drop without extracting shaft work ($\dot{W} = 0$). Because the device is small and fluid passes rapidly, heat transfer is negligible ($\dot{Q} \approx 0$), and $\Delta\text{pe} \approx 0$, $\Delta\text{ke} \approx 0$.
>
> Formula: $h_2 \cong h_1 \quad \text{(isenthalpic process)}$
>
> Units: $h$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$)
>
> *(Çengel Ch. 5, §5-4.3, pp. 234–235)*

Writing $h_1 = h_2$ as $u_1 + P_1 v_1 = u_2 + P_2 v_2$ clarifies what happens to fluid temperature across a throttle *(Çengel Ch. 5, §5-4.3, p. 235)*:
- **Ideal gas:** Since $h = h(T)$ alone, $h_1 = h_2 \implies T_2 = T_1$ (no temperature change).
- **Real gas or two-phase mixture:** Internal energy and flow work trade off. If $P_2 v_2 > P_1 v_1$, internal energy and temperature drop (normal cooling for refrigeration expansion valves and throttling steam calorimeters, governed by the Joule-Thomson coefficient $\mu_{\text{JT}} > 0$). If $P_2 v_2 < P_1 v_1$ (e.g., hydrogen or helium at room temperature), temperature actually rises.

> [!tip] Quick fact
> Throttling is **isenthalpic** ($h_1 = h_2$), **never isentropic** ($s_2 > s_1$ because throttling is highly irreversible). In board problems, throttling a saturated or slightly subcooled liquid flashes part of the liquid into vapor ($x_2 = (h_1 - h_{f2})/h_{fg2}$), and throttling wet steam from a high-pressure header into a superheated low-pressure calorimeter determines header steam quality ($h_1 = h_{f1} + x_1 h_{fg1} = h_2$; see [[Energy, Work, Heat, and the First Law for Closed Systems]]). *(Çengel Ch. 5, §5-4.3, pp. 235–236; Capote & Mandawe, p. 24)*

![[1.6-05-throttling-mixing-hx.png|480]]
*Left: throttling valve trading internal energy $u$ for flow work $Pv$ at constant enthalpy $h_1 = h_2$. Right: heat exchanger energy balance depending on whether the entire shell (a) or a single fluid stream (b) is chosen as the control volume. Adapted from Çengel & Boles, Figs. 5-34 and 5-39, pp. 236, 238.*

> [!example] Worked Example 8. Expansion of Refrigerant-134a in a Capillary Tube (Çengel Example 5-8)
> Refrigerant-134a enters the capillary tube of a refrigerator as saturated liquid at $0.8\ \text{MPa}$ and is throttled to a pressure of $0.12\ \text{MPa}$. Determine the quality of the refrigerant at the final state and the temperature drop during this process. *(Çengel Ch. 5, pp. 235–236)*
>
> **Basis.** Steady throttling ($\dot{Q} \approx 0$, $\dot{W} = 0$, $\Delta\text{ke} \approx 0$, $\Delta\text{pe} \approx 0 \implies h_2 = h_1$); R-134a saturation Table A-12.
>
> **Step 1. Inlet state ($P_1 = 0.8\ \text{MPa}$, saturated liquid).**
> $$T_1 = T_{\text{sat}@0.8\ \text{MPa}} = 31.31{}^\circ\text{C}$$
> $$h_1 = h_{f@0.8\ \text{MPa}} = 95.48\ \text{kJ/kg}$$
>
> **Step 2. Exit saturation bounds at $P_2 = 0.12\ \text{MPa}$ and exit quality.**
> From Table A-12 at $0.12\ \text{MPa}$: $T_{\text{sat}} = -22.32{}^\circ\text{C}$, $h_f = 22.47\ \text{kJ/kg}$, $h_g = 236.99\ \text{kJ/kg}$.
> Since $h_f < h_2 < h_g$ ($h_2 = 95.48\ \text{kJ/kg}$), the exit state is a saturated liquid-vapor mixture:
> $$x_2 = \frac{h_2 - h_f}{h_g - h_f} = \frac{95.48 - 22.47}{236.99 - 22.47} = \frac{73.01}{214.52} = 0.340$$
>
> **Step 3. Temperature drop.**
> $$\Delta T = T_2 - T_1 = -22.32{}^\circ\text{C} - 31.31{}^\circ\text{C} = -53.63{}^\circ\text{C}$$
>
> > [!success] Answer
> > $x_2 = 0.340$ ($34.0\%$ flashes to vapor to supply the cooling effect) and $\Delta T = -53.63{}^\circ\text{C}$ (temperature drops by $53.63{}^\circ\text{C}$).

### 4.4 Mixing chambers and heat exchangers

> [!info] Mixing chamber vs. heat exchanger
> A **mixing chamber** (direct-contact heater, open feedwater heater, shower T-elbow) combines two or more entering fluid streams into a single outgoing stream at a common pressure. A **heat exchanger** (condenser, boiler, double-pipe or shell-and-tube exchanger) transfers heat between two moving streams across a separating wall **without mixing** them.
>
> Mixing chamber (adiabatic, $w = 0$): $\dot{m}_1 + \dot{m}_2 = \dot{m}_3$, $\qquad \dot{m}_1 h_1 + \dot{m}_2 h_2 = \dot{m}_3 h_3$
>
> Heat exchanger (entire shell as CV, $\dot{Q}_{\text{CV}} = 0$): $\dot{m}_A(h_{A2} - h_{A1}) = \dot{m}_B(h_{B1} - h_{B2})$
>
> *(Çengel Ch. 5, §5-4.4, pp. 236–239)*

> [!tip] Quick fact
> In a heat exchanger, $\dot{Q}_{\text{CV}} = 0$ when the control volume encloses the **entire** well-insulated exchanger (heat is internal between the two streams), whereas $\dot{Q}_{\text{CV}} = \dot{m}_A(h_{A2} - h_{A1}) \neq 0$ when the control volume encloses **one stream only**. Never double-count $\dot{Q}$ inside the full-exchanger energy balance. *(Çengel Ch. 5, §5-4.4b, pp. 238–240)*

> [!example] Worked Example 9. Mixing of Hot and Cold Water in a Shower (Çengel Example 5-9)
> Hot water at $140{}^\circ\text{F}$ is mixed with cold water at $50{}^\circ\text{F}$ in an ordinary shower mixing T-elbow at $20\ \text{psia}$ to supply a steady stream of warm water at $110{}^\circ\text{F}$. Neglecting heat losses, determine the ratio of the mass flow rates of the hot to cold water ($y = \dot{m}_1/\dot{m}_2$). *(Çengel Ch. 5, pp. 236–237)*
>
> **Basis.** Steady flow; $\dot{Q} \approx 0$, $\dot{W} = 0$, $\text{ke} \approx \text{pe} \approx 0$; at $20\ \text{psia}$, $T_{\text{sat}} = 227.92{}^\circ\text{F}$, so all three streams are compressed liquids approximated as saturated liquid at their respective temperatures ($h \approx h_f(T)$, Table A-4E).
>
> **Step 1. Mass and energy balances.**
> $$\dot{m}_1 + \dot{m}_2 = \dot{m}_3$$
> $$\dot{m}_1 h_1 + \dot{m}_2 h_2 = \dot{m}_3 h_3 = (\dot{m}_1 + \dot{m}_2)h_3$$
> Dividing by $\dot{m}_2$ with $y = \dot{m}_1/\dot{m}_2$:
> $$y h_1 + h_2 = (y + 1)h_3 \implies y = \frac{h_3 - h_2}{h_1 - h_3}$$
>
> **Step 2. Look up $h_f$ values and solve for $y$.**
> $h_1 \approx h_{f@140{}^\circ\text{F}} = 107.99\ \text{Btu/lbm}$, $h_2 \approx h_{f@50{}^\circ\text{F}} = 18.07\ \text{Btu/lbm}$, $h_3 \approx h_{f@110{}^\circ\text{F}} = 78.02\ \text{Btu/lbm}$.
> $$y = \frac{78.02 - 18.07}{107.99 - 78.02} = \frac{59.95}{29.97} = 2.00$$
>
> > [!success] Answer
> > $\dot{m}_1 / \dot{m}_2 = 2.0$ (two parts hot water per one part cold water).

> [!example] Worked Example 10. Cooling of Refrigerant-134a by Water in a Condenser (Çengel Example 5-10)
> Refrigerant-134a is cooled by water in a condenser. The refrigerant enters with a mass flow rate of $6\ \text{kg/min}$ at $1\ \text{MPa}$ and $70{}^\circ\text{C}$ and leaves at $35{}^\circ\text{C}$. Cooling water enters at $300\ \text{kPa}$ and $15{}^\circ\text{C}$ and leaves at $25{}^\circ\text{C}$. Neglecting pressure drops, determine (a) the mass flow rate of cooling water required and (b) the heat transfer rate from the refrigerant to the water. *(Çengel Ch. 5, pp. 239–240)*
>
> **Basis.** Steady flow; entire condenser insulated ($\dot{Q}_{\text{CV}} \approx 0$, $\dot{W} = 0$, $\Delta\text{ke} \approx \Delta\text{pe} \approx 0$); states 1, 2 (water) and 4 (R-134a) are compressed liquids approximated by $h_f(T)$ from Tables A-4 and A-11; state 3 (R-134a) is superheated vapor from Table A-13.
>
> **Step 1. Look up stream enthalpies.**
> Water: $h_1 \approx h_{f@15{}^\circ\text{C}} = 62.982\ \text{kJ/kg}$, $h_2 \approx h_{f@25{}^\circ\text{C}} = 104.83\ \text{kJ/kg}$ (Table A-4).
> R-134a: at $1\ \text{MPa}, 70{}^\circ\text{C}$, $h_3 = 303.87\ \text{kJ/kg}$ (Table A-13); at $35{}^\circ\text{C}$, $h_4 \approx h_{f@35{}^\circ\text{C}} = 100.88\ \text{kJ/kg}$ (Table A-11).
>
> **Step 2. (a) Energy balance on the entire condenser ($\dot{m}_1 = \dot{m}_2 = \dot{m}_w$, $\dot{m}_3 = \dot{m}_4 = \dot{m}_R$).**
> $$\dot{m}_w h_1 + \dot{m}_R h_3 = \dot{m}_w h_2 + \dot{m}_R h_4 \implies \dot{m}_w(h_2 - h_1) = \dot{m}_R(h_3 - h_4)$$
> $$\dot{m}_w = \frac{(6\ \text{kg/min})(303.87 - 100.88)\ \text{kJ/kg}}{(104.83 - 62.982)\ \text{kJ/kg}} = \frac{1217.94}{41.848} = 29.10\ \text{kg/min}$$
>
> **Step 3. (b) Energy balance on the cooling-water stream alone.**
> $$\dot{Q}_{w,\text{in}} = \dot{m}_w(h_2 - h_1) = (29.10\ \text{kg/min})(104.83 - 62.982)\ \text{kJ/kg} = 1218\ \text{kJ/min}$$
>
> > [!success] Answer
> > (a) $\dot{m}_w = 29.1\ \text{kg/min}$; (b) $\dot{Q}_{w,\text{in}} = 1218\ \text{kJ/min}$ ($20.3\ \text{kW}$).

### 4.5 Pipe and duct flow

Flow through constant-area pipes and HVAC ducts is normally steady once start-up ends, with low velocities ($\Delta\text{ke} \approx 0$) unless area changes or compressible heating is large. Heat transfer across pipe walls ($\dot{Q}$), electrical heating coils ($\dot{W}_e$), and fan or pump shaft work ($\dot{W}_{\text{sh}}$) can act simultaneously inside the control volume *(Çengel Ch. 5, §5-4.5, pp. 240–241)*.

> [!example] Worked Example 11. Electric Heating of Air in a House Duct (Çengel Example 5-11)
> Air enters a $15\text{-kW}$ electric heating section of a house duct at $100\ \text{kPa}$ and $17{}^\circ\text{C}$ with a volume flow rate of $150\ \text{m}^3/\text{min}$. If heat is lost from the air in the duct to the surroundings at a rate of $200\ \text{W}$, determine the exit temperature of the air. *(Çengel Ch. 5, pp. 241–242)*
>
> **Basis.** Steady flow; ideal gas ($R = 0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$); $\Delta\text{ke} \approx \Delta\text{pe} \approx 0$; constant air specific heat $c_p = 1.005\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C})$ (error $< 0.5\%$ for air between $-20{}^\circ\text{C}$ and $70{}^\circ\text{C}$).
>
> **Step 1. Inlet specific volume and mass flow rate.**
> $$v_1 = \frac{R T_1}{P_1} = \frac{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(17 + 273.15)\ \text{K}}{100\ \text{kPa}} = 0.8327\ \text{m}^3/\text{kg}$$
> $$\dot{m} = \frac{\dot{\mathcal{V}}_1}{v_1} = \frac{150\ \text{m}^3/\text{min}}{0.8327\ \text{m}^3/\text{kg}}\left(\frac{1\ \text{min}}{60\ \text{s}}\right) = 3.002\ \text{kg/s} \approx 3.0\ \text{kg/s}$$
>
> **Step 2. Steady-flow energy balance ($\dot{W}_{e,\text{in}} = 15\ \text{kW}$, $\dot{Q}_{\text{out}} = 0.2\ \text{kW}$).**
> $$\dot{W}_{e,\text{in}} + \dot{m} h_1 = \dot{Q}_{\text{out}} + \dot{m} h_2 \implies \dot{W}_{e,\text{in}} - \dot{Q}_{\text{out}} = \dot{m} c_p (T_2 - T_1)$$
> $$(15\ \text{kJ/s}) - (0.2\ \text{kJ/s}) = (3.002\ \text{kg/s})(1.005\ \text{kJ}/(\text{kg}\cdot{}^\circ\text{C}))(T_2 - 17{}^\circ\text{C})$$
> $$T_2 = 17 + \frac{14.8}{(3.002)(1.005)} = 21.91{}^\circ\text{C} \approx 21.9{}^\circ\text{C}$$
>
> > [!success] Answer
> > $T_2 = 21.9{}^\circ\text{C}$.

### 4.6 Summary of steady-flow device equations

| Device | Kept terms | Dropped terms | Working SFEE |
|---|---|---|---|
| **Nozzle / Diffuser** | $\Delta h$, $\Delta\text{ke}$ | $\dot{W} = 0$, $\dot{Q} \approx 0$, $\Delta\text{pe} \approx 0$ | $h_1 + \dfrac{V_1^2}{2} = h_2 + \dfrac{V_2^2}{2}$ |
| **Turbine (adiabatic)** | $\dot{W}_{\text{out}}$, $\Delta h$ | $\dot{Q} \approx 0$, $\Delta\text{ke}, \Delta\text{pe} \approx 0$ | $\dot{W}_{\text{out}} = \dot{m}(h_1 - h_2)$ |
| **Compressor / Pump** | $\dot{W}_{\text{in}}$, $\Delta h$ (and $\dot{Q}_{\text{out}}$ if cooled) | $\Delta\text{ke}, \Delta\text{pe} \approx 0$ (unless $\Delta z$ large in pump) | $\dot{W}_{\text{in}} = \dot{m}(h_2 - h_1) + \dot{Q}_{\text{out}}$ |
| **Throttling valve** | $h_1$, $h_2$ | $\dot{W} = 0$, $\dot{Q} \approx 0$, $\Delta\text{ke}, \Delta\text{pe} \approx 0$ | $h_2 \cong h_1$ |
| **Mixing chamber** | $\sum \dot{m}_i h_i$, $\dot{m}_e h_e$ | $\dot{W} = 0$, $\dot{Q} \approx 0$, $\Delta\text{ke}, \Delta\text{pe} \approx 0$ | $\dot{m}_1 h_1 + \dot{m}_2 h_2 = \dot{m}_3 h_3$ |
| **Heat exchanger (full)** | $\dot{m}_A \Delta h_A$, $\dot{m}_B \Delta h_B$ | $\dot{W} = 0$, $\dot{Q}_{\text{CV}} \approx 0$, $\Delta\text{ke}, \Delta\text{pe} \approx 0$ | $\dot{m}_A(h_{A2} - h_{A1}) = \dot{m}_B(h_{B1} - h_{B2})$ |
| **Pipe / Duct flow** | $\Delta h$, $\dot{Q}$, $\dot{W}_e / \dot{W}_{\text{sh}}$ | $\Delta\text{ke}, \Delta\text{pe} \approx 0$ (unless noted) | $\dot{Q}_{\text{net}} + \dot{W}_{\text{net,in}} = \dot{m}(h_2 - h_1)$ |

---

## 5. Energy analysis of unsteady-flow processes

### 5.1 Uniform-flow idealization for charging and discharging

Whenever mass or energy stored inside a control volume changes over time (for example, filling a rigid bottle, venting a steam receiver, or inflating a balloon), steady-flow assumptions fail. Instead of rate equations at an instant, we integrate over a finite time interval $\Delta t$ from initial state $1$ to final state $2$ *(Çengel Ch. 5, §5-5, pp. 242–243)*.

> [!info] Uniform-flow process
> A **uniform-flow process** is an idealized unsteady-flow process in which fluid properties inside the control volume are uniform at any instant (though changing with time), and fluid properties at every inlet or exit remain uniform across the port and constant (or represented by average values) over the time interval $\Delta t$.
>
> Mass balance: $m_{\text{in}} - m_{\text{out}} = \Delta m_{\text{CV}} \implies m_i - m_e = (m_2 - m_1)_{\text{CV}}$
>
> Energy balance: $(Q_{\text{in}} + W_{\text{in}} + \sum_{\text{in}} m\theta) - (Q_{\text{out}} + W_{\text{out}} + \sum_{\text{out}} m\theta) = (m_2 e_2 - m_1 e_1)_{\text{CV}}$
>
> Units: $m$ in $\text{kg}$ ($\text{lbm}$); $Q, W$ in $\text{kJ}$ ($\text{Btu}$); $\theta, e$ in $\text{kJ/kg}$ ($\text{Btu/lbm}$)
>
> *(Çengel Ch. 5, §5-5, pp. 243–244)*

When kinetic and potential energies of both the control volume and the entering/leaving streams are negligible ($e \approx u$, $\theta \approx h$), the uniform-flow energy equation takes its standard working form *(Çengel Ch. 5, §5-5, p. 244)*:

$$Q - W = \sum_{\text{out}} m_e h_e - \sum_{\text{in}} m_i h_i + (m_2 u_2 - m_1 u_1)_{\text{CV}}$$

where $Q = Q_{\text{in}} - Q_{\text{out}}$ is net heat input and $W = W_{\text{out}} - W_{\text{in}}$ is net work output (including any boundary, shaft, or electrical work). Notice that if all valves are closed ($m_i = m_e = 0$ and $m_1 = m_2 = m$), the equation reduces to $Q - W = m(u_2 - u_1)$, the closed-system First Law.

> [!tip] Quick fact
> In every transient control-volume problem, **fluid inside the tank carries internal energy ($u$)** because it is nonflowing, whereas **fluid crossing the valve carries enthalpy ($h = u + Pv$)** because it includes flow work. Confusing $u_i$ with $h_i$ (or $u_2$ with $h_2$) is the number one unsteady-flow exam error. *(Çengel Ch. 5, §5-5, pp. 244–245)*

![[1.6-06-unsteady-tank-charging.png|480]]
*Left: adiabatic charging of an initially evacuated rigid tank ($m_i h_i = m_2 u_2 \implies u_2 = h_i$). Right: discharging a heated tank while maintaining constant temperature ($W_{e,\text{in}} - m_e h_e = m_2 u_2 - m_1 u_1$). Adapted from Çengel & Boles, Figs. 5-50 and 5-52, pp. 245–246.*

### 5.2 Charging and discharging worked examples

> [!example] Worked Example 12. Charging of an Initially Evacuated Rigid Tank by Steam (Çengel Example 5-12)
> A rigid, insulated tank that is initially evacuated is connected through a valve to a supply line carrying steam at $1\ \text{MPa}$ and $300{}^\circ\text{C}$. The valve is opened and steam flows slowly into the tank until the pressure reaches $1\ \text{MPa}$, at which point the valve is closed. Determine the final temperature of the steam in the tank. *(Çengel Ch. 5, pp. 244–246)*
>
> **Basis.** Uniform-flow process; initially evacuated ($m_1 = 0$); rigid insulated tank ($W = 0$, $Q = 0$); single inlet, no exit ($m_e = 0$); $\text{ke} \approx \text{pe} \approx 0$; superheated steam Table A-6.
>
> **Step 1. Mass and energy balances.**
> $$m_i - m_e = m_2 - m_1 \implies m_i = m_2$$
> $$Q - W + m_i h_i = m_2 u_2 - m_1 u_1 \implies m_i h_i = m_2 u_2 \implies u_2 = h_i$$
>
> **Step 2. Supply-line enthalpy $h_i$ at $P_i = 1\ \text{MPa}$, $T_i = 300{}^\circ\text{C}$ (Table A-6).**
> $$h_i = 3051.6\ \text{kJ/kg} \implies u_2 = 3051.6\ \text{kJ/kg}$$
>
> **Step 3. Interpolate final tank temperature $T_2$ at $P_2 = 1.00\ \text{MPa}$ and $u_2 = 3051.6\ \text{kJ/kg}$ (Table A-6).**
>
> | $T$ (${}^\circ\text{C}$) | $u$ ($\text{kJ/kg}$) at $1.00\ \text{MPa}$ |
> |---|---|
> | $400$ | $2957.9$ |
> | **$456.1$** | **$3051.6$** |
> | $500$ | $3125.0$ |
>
> $$f = \frac{3051.6 - 2957.9}{3125.0 - 2957.9} = \frac{93.7}{167.1} = 0.5607 \implies T_2 = 400 + 0.5607(500 - 400) = 456.1{}^\circ\text{C}$$
>
> > [!success] Answer
> > $T_2 = 456.1{}^\circ\text{C}$ (a $156.1{}^\circ\text{C}$ rise because supply-line flow energy $P_i v_i$ is converted into internal energy $u_2$ once the steam comes to rest; for an ideal gas with constant specific heats, $c_v T_2 = c_p T_i \implies T_2 = k T_i$).

> [!example] Worked Example 13. Discharge of Heated Air at Constant Temperature (Çengel Example 5-13)
> An insulated $8\text{-m}^3$ rigid tank contains air at $600\ \text{kPa}$ and $400\ \text{K}$. A valve connected to the tank is opened, and air escapes until the pressure inside drops to $200\ \text{kPa}$. The air temperature during the process is maintained constant by an electric resistance heater placed in the tank. Determine the electrical energy supplied to the air during this process. *(Çengel Ch. 5, pp. 246–247)*
>
> **Basis.** Uniform-flow process; insulated ($Q = 0$); $\text{ke} \approx \text{pe} \approx 0$; ideal gas ($R = 0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K})$); Table A-17 properties at $400\ \text{K}$ ($h_e = 400.98\ \text{kJ/kg}$, $u_1 = u_2 = 286.16\ \text{kJ/kg}$).
>
> **Step 1. Initial, final, and discharged air masses.**
> $$m_1 = \frac{P_1 \mathcal{V}}{R T_1} = \frac{(600\ \text{kPa})(8\ \text{m}^3)}{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(400\ \text{K})} = 41.81\ \text{kg}$$
> $$m_2 = \frac{P_2 \mathcal{V}}{R T_2} = \frac{(200\ \text{kPa})(8\ \text{m}^3)}{(0.287\ \text{kPa}\cdot\text{m}^3/(\text{kg}\cdot\text{K}))(400\ \text{K})} = 13.94\ \text{kg}$$
> $$m_e = m_1 - m_2 = 41.81 - 13.94 = 27.87\ \text{kg}$$
>
> **Step 2. Uniform-flow energy balance ($\dot{m}_i = 0$, $Q = 0$, work is electrical input $W_{e,\text{in}}$).**
> $$W_{e,\text{in}} - m_e h_e = m_2 u_2 - m_1 u_1 \implies W_{e,\text{in}} = m_e h_e + m_2 u_2 - m_1 u_1$$
>
> **Step 3. Substitute values with units.**
> $$W_{e,\text{in}} = (27.87\ \text{kg})(400.98\ \text{kJ/kg}) + (13.94\ \text{kg})(286.16\ \text{kJ/kg}) - (41.81\ \text{kg})(286.16\ \text{kJ/kg})$$
> $$W_{e,\text{in}} = 11{,}175.3 + 3989.1 - 11{,}964.3 = 3200\ \text{kJ} = 0.889\ \text{kWh}$$
> *(Notice that since $u_1 = u_2$ and $m_2 - m_1 = -m_e$, this simplifies identically to $W_{e,\text{in}} = m_e(h_e - u_1) = m_e R T = (27.87)(0.287)(400) = 3200\ \text{kJ}$: the heater supplies exactly the flow work $P_e \mathcal{V}_e$ needed to push the exiting air out isothermally.)*
>
> > [!success] Answer
> > $W_{e,\text{in}} = 3200\ \text{kJ}$ ($0.889\ \text{kWh}$).

### 5.3 General energy equation via Reynolds Transport Theorem

Applying the Reynolds Transport Theorem with extensive property $B = E$ and intensive property $b = e = u + V^2/2 + gz$, and absorbing the boundary pressure work $-\int_{\text{CS}} P(\vec{V}_r \cdot \vec{n})\,dA$ as flow work $P/\rho = Pv$ inside $h = u + Pv$, yields the general integral control-volume energy equation *(Çengel Ch. 5, pp. 247–250)*:

$$\dot{Q}_{\text{net,in}} - \dot{W}_{\text{shaft,net out}} = \frac{d}{dt}\int_{\text{CV}} e\rho\,d\mathcal{V} + \sum_{\text{out}} \dot{m}\left(h + \frac{V^2}{2} + gz\right) - \sum_{\text{in}} \dot{m}\left(h + \frac{V^2}{2} + gz\right)$$

Setting $d/dt(\cdot) = 0$ recovers the steady-flow energy equation of Section 3; integrating over $\Delta t$ with uniform inlet/exit states recovers the uniform-flow equation of Section 5.1.

---

## 6. Self-checks

> [!question]- 1. Air enters an adiabatic compressor at $100\ \text{kPa}$ with a volume flow rate of $2.4\ \text{m}^3/\text{s}$ and exits at $800\ \text{kPa}$. Is the exit volume flow rate still $2.4\ \text{m}^3/\text{s}$?
> > [!success]- Answer
> > No. In steady flow, **mass flow rate** $\dot{m}$ is conserved, not volume flow rate $\dot{\mathcal{V}}$. Because compression raises air density $\rho_2 \gg \rho_1$, $\dot{\mathcal{V}}_2 = \dot{m}/\rho_2$ is much smaller than $2.4\ \text{m}^3/\text{s}$ (only incompressible liquids satisfy $\dot{\mathcal{V}}_1 = \dot{\mathcal{V}}_2$).

> [!question]- 2. Why does the steady-flow energy equation use enthalpy $h = u + Pv$ for entering and leaving streams, whereas a closed-system energy balance uses internal energy $u$?
> > [!success]- Answer
> > Every kilogram of fluid crossing a control surface requires flow work $w_{\text{flow}} = Pv$ to push it into or out of the control volume. Combining internal energy $u$ with flow work $Pv$ gives enthalpy $h = u + Pv$, so $\dot{W}$ in the SFEE represents only shaft and electrical work.

> [!question]- 3. Suppose a nozzle accelerates steam from $50\ \text{m/s}$ to $550\ \text{m/s}$ adiabatically. Does the steam temperature rise or fall, and why?
> > [!success]- Answer
> > It falls. With $\dot{Q} \approx 0$, $\dot{W} = 0$, and $\Delta\text{pe} \approx 0$, the SFEE gives $h_2 = h_1 - (V_2^2 - V_1^2)/2$, so enthalpy drops by $(550^2 - 50^2)/2000 = 150\ \text{kJ/kg}$ to supply the kinetic energy increase; both pressure and temperature decrease.

> [!question]- 4. A throttling valve reduces air pressure from $1\ \text{MPa}$ to $100\ \text{kPa}$ at $300\ \text{K}$. Treating air as an ideal gas, what happens to its temperature and entropy?
> > [!success]- Answer
> > Temperature stays constant ($T_2 = T_1 = 300\ \text{K}$) because throttling is isenthalpic ($h_2 = h_1$) and ideal-gas enthalpy depends on $T$ alone. However, entropy increases ($\Delta s = -R\ln(P_2/P_1) > 0$) because throttling is highly irreversible; isenthalpic does not mean isentropic.

> [!question]- 5. In a shell-and-tube condenser cooling R-134a with water, why is $\dot{Q} = 0$ in the energy balance for the whole condenser even though $1200\ \text{kJ/min}$ of heat moves from refrigerant to water?
> > [!success]- Answer
> > Heat transfer is defined relative to the chosen **control volume boundary**. When the boundary surrounds the insulated outer shell, the $1200\ \text{kJ/min}$ stays completely inside the CV as an internal exchange between the two streams ($\dot{Q}_{\text{CV}} = 0$). Taking only the water tubes as the CV places the tube wall on the boundary, where $\dot{Q}_{w,\text{in}} = 1200\ \text{kJ/min}$.

> [!question]- 6. An initially evacuated insulated rigid tank is charged slowly with an ideal gas ($k = 1.4$) from a supply line at $T_i = 300\ \text{K}$ until tank pressure reaches line pressure. What is the final gas temperature in the tank?
> > [!success]- Answer
> > $T_2 = k T_i = 1.4(300\ \text{K}) = 420\ \text{K}$. With $Q = W = m_1 = 0$, $u_2 = h_i$; for an ideal gas with constant specific heats, $c_v T_2 = c_p T_i \implies T_2 = (c_p/c_v) T_i = k T_i$.

> [!question]- 7. A steam turbine has inlet velocity $40\ \text{m/s}$ and exit velocity $200\ \text{m/s}$. By how many $\text{kJ/kg}$ would neglecting kinetic energy overestimate or underestimate the turbine's specific work output?
> > [!success]- Answer
> > Neglecting $\Delta\text{ke}$ **overestimates** $w_{\text{out}}$ by $\Delta\text{ke} = (200^2 - 40^2)/2000 = 19.2\ \text{kJ/kg}$, because $w_{\text{out}} = (h_1 - h_2) - \Delta\text{ke}$: part of the enthalpy drop goes into accelerating the exhaust steam rather than turning the shaft.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Continuity, Pipe Sizing, and Mass vs. Volume Flow Rate
- **Spot it:** Pipe/nozzle/compressor diameters or areas, velocities ($V$), $\text{L/s}$, $\text{m}^3/\text{min}$, $\text{gpm}$, or $\text{kg/s}$ given, asked for exit velocity, diameter, or mass flow rate.
- **3-Minute Steps:**
  1. Convert volume flow rate to $\text{m}^3/\text{s}$ (or $\text{ft}^3/\text{s}$) and diameters to $\text{m}$ (or $\text{ft}$): $A = \frac{\pi}{4} D^2$.
  2. Find specific volume $v$ (for ideal gases $v = RT/P$ with absolute $P, T$; for steam/refrigerants read $v$ from tables; for liquids $\rho \approx 1000\ \text{kg/m}^3$ or $62.4\ \text{lbm/ft}^3$).
  3. Compute $\dot{m} = \frac{V A}{v} = \rho V A = \frac{\dot{\mathcal{V}}}{v}$, then set $\dot{m}_1 = \dot{m}_2$ to solve for the unknown $V_2$ or $D_2$.
- **Traps & conventions:** Never set $\dot{\mathcal{V}}_1 = \dot{\mathcal{V}}_2$ or $V_1 A_1 = V_2 A_2$ for compressible gases or steam; watch diameter vs. radius and $\text{cm}^2 \to 10^{-4}\ \text{m}^2$ or $\text{mm}^2 \to 10^{-6}\ \text{m}^2$.
- **Sanity check:** Halving a pipe diameter quarters its area and quadruples incompressible velocity ($V_2/V_1 = (D_1/D_2)^2$).

### Pattern 2: Nozzles and Diffusers (Enthalpy $\leftrightarrow$ Kinetic Energy)
- **Spot it:** Words *nozzle* or *diffuser*, high velocities ($100\text{–}900\ \text{m/s}$ or $300\text{–}2000\ \text{ft/s}$), asked for exit velocity $V_2$, exit enthalpy $h_2$, or exit temperature $T_2$.
- **3-Minute Steps:**
  1. Set $\dot{W} = 0$, $\Delta\text{pe} = 0$, and $\dot{Q} = 0$ (unless heat loss $q_{\text{out}}$ is stated).
  2. Write $h_1 + \frac{V_1^2}{2C} = h_2 + \frac{V_2^2}{2C} + q_{\text{out}}$, where $C = 1000\ \frac{\text{m}^2/\text{s}^2}{\text{kJ/kg}}$ in SI or $C = 25{,}037\ \frac{\text{ft}^2/\text{s}^2}{\text{Btu/lbm}}$ in English.
  3. For an ideal gas with constant $c_p$: $V_2 = \sqrt{V_1^2 + 2 C\, c_p (T_1 - T_2)}$ (nozzle) or $T_2 = T_1 + \frac{V_1^2 - V_2^2}{2 C\, c_p}$ (diffuser).
- **Traps & conventions:** Forgetting to divide $V^2/2$ by $1000$ (SI) or $25{,}037$ (English) gives absurd temperatures by a factor of $1000$ or $25{,}000$; never drop $V_1$ in $V_2^2 - V_1^2$ unless $V_1 \ll V_2$ (for example, $V_1 < 0.1 V_2$ means $V_1^2 < 0.01 V_2^2$).
- **Sanity check:** A nozzle speeds up the fluid so $T_2 < T_1$ and $h_2 < h_1$; a diffuser slows it down so $T_2 > T_1$ and $h_2 > h_1$.

### Pattern 3: Steam/Gas Turbines, Compressors, and Pumps
- **Spot it:** Given inlet/exit $(P, T, x)$, mass flow rate $\dot{m}$, and power ($\text{kW}$, $\text{MW}$, $\text{hp}$, $\text{Btu/h}$), or heat loss $q_{\text{out}}$, asked for $\dot{W}$ or $\dot{m}$.
- **3-Minute Steps:**
  1. Evaluate $h_1$ and $h_2$ (steam tables for steam; $c_p \Delta T$ or Table A-17 for gases; $h_2 - h_1 \approx v(P_2 - P_1)$ for an incompressible pump when temperature rise is negligible).
  2. Include $\Delta\text{ke} = \frac{V_2^2 - V_1^2}{2C}$ and $\Delta\text{pe} = g(z_2 - z_1)/C$ only if velocities/elevations are given; otherwise set them to zero.
  3. Write $\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$:
     - Turbine: $\dot{W}_{\text{out}} = \dot{m}(h_1 - h_2 - \Delta\text{ke} - \Delta\text{pe}) - \dot{Q}_{\text{out}}$.
     - Compressor/Pump: $\dot{W}_{\text{in}} = \dot{m}(h_2 - h_1 + \Delta\text{ke} + \Delta\text{pe}) + \dot{Q}_{\text{out}}$.
  4. Convert $\text{kW} \leftrightarrow \text{hp}$ ($1\ \text{hp} = 0.7457\ \text{kW} = 550\ \text{ft}\cdot\text{lbf/s} = 2544.4\ \text{Btu/h}$) if asked in horsepower.
- **Traps & conventions:** Using $c_v$ instead of $c_p$ for an open-system compressor or turbine; confusing $\text{kW}$ with $\text{kJ/kg}$ (always check whether $\dot{m}$ was multiplied); neglecting $\dot{Q}_{\text{out}}$ when heat loss is stated.
- **Sanity check:** Steam turbine specific work is typically $400\text{–}1100\ \text{kJ/kg}$; air compressor temperature always rises ($T_2 > T_1$).

### Pattern 4: Throttling Valves and Throttling Calorimeters
- **Spot it:** Words *throttled*, *expansion valve*, *capillary tube*, *porous plug*, or *throttling calorimeter*, asked for exit quality $x_2$ (refrigeration) or inlet steam quality $x_1$ (calorimeter).
- **3-Minute Steps:**
  1. Set $h_1 = h_2$.
  2. **Refrigeration expansion valve:** Read $h_1 = h_f(P_1)$ (or $h_f(T_1)$ if subcooled), then read $h_{f2}, h_{g2}$ at $P_2$, and compute $x_2 = \frac{h_1 - h_{f2}}{h_{g2} - h_{f2}}$.
  3. **Steam throttling calorimeter:** Read superheated $h_2$ at $(P_2, T_2)$ after the throttle, read $h_{f1}, h_{fg1}$ at line pressure $P_1$, and compute $x_1 = \frac{h_2 - h_{f1}}{h_{fg1}}$.
- **Traps & conventions:** Never assume $s_2 = s_1$ across a valve; never assume $T_2 = T_1$ for steam or refrigerants (only ideal gases stay isothermal across a throttle).
- **Sanity check:** Quality $x$ must satisfy $0 < x < 1$; in a refrigerator expansion valve, exit temperature drops to $T_{\text{sat}}(P_2)$.

### Pattern 5: Mixing Chambers and Heat Exchangers
- **Spot it:** Two streams mixing directly (open feedwater heater, shower) or exchanging heat across a surface (condenser, boiler, oil cooler), asked for $\dot{m}_1/\dot{m}_2$ or cooling-water flow $\dot{m}_w$ or exit temperature.
- **3-Minute Steps:**
  1. **Mixing chamber:** $\dot{m}_1 + \dot{m}_2 = \dot{m}_3$ and $\dot{m}_1 h_1 + \dot{m}_2 h_2 = \dot{m}_3 h_3$.
  2. **Heat exchanger:** Keep stream masses separate ($\dot{m}_A$ and $\dot{m}_B$), set $\dot{Q}_{\text{CV}} = 0$ on the full unit, and equate heat lost by hot stream to heat gained by cold stream: $\dot{m}_{\text{hot}}(h_{\text{hot,in}} - h_{\text{hot,out}}) = \dot{m}_{\text{cold}}(h_{\text{cold,out}} - h_{\text{cold,in}})$.
  3. For liquid water or constant-$c_p$ liquids/gases, replace $\Delta h$ by $c_p \Delta T$ (or use $h_f(T)$ from Table A-4).
- **Traps & conventions:** Mixing up the two mass flow rates in a heat exchanger; adding $P_{\text{sat}}$ pressure enthalpy instead of $h_f(T)$ for subcooled water (for liquids, $h$ depends strongly on $T$ and weakly on $P$).
- **Sanity check:** Outlet temperature of a mixing chamber or unmixed exchanger must lie strictly between the two inlet temperatures.

### Pattern 6: Unsteady-Flow Tank Charging and Discharging
- **Spot it:** Words *rigid tank*, *evacuated bottle*, *supply line/header*, *valve opened until pressure reaches...*, or *air bleeds/escapes until pressure drops to...*.
- **3-Minute Steps:**
  1. Write mass balance: $m_i - m_e = m_2 - m_1$ (evaluate $m_1, m_2$ via $PV/(RT)$ for ideal gases or $\mathcal{V}/v$ for steam).
  2. Write uniform-flow energy balance: $Q_{\text{in}} - Q_{\text{out}} + W_{\text{in}} - W_{\text{out}} + m_i h_i - m_e h_e = m_2 u_2 - m_1 u_1$.
  3. **Special shortcut (adiabatic, $W = 0$, evacuated tank charging, $m_1 = 0$):** $u_2 = h_i$ (for ideal gas with constant $c_v, c_p$: $T_2 = k T_i$; for partially filled adiabatic ideal-gas tank: $m_2 T_2 - m_1 T_1 = (m_2 - m_1) k T_i$).
- **Traps & conventions:** Using $u_i$ instead of $h_i$ for the supply-line fluid (forgetting flow work); using $h_2$ instead of $u_2$ for the gas stored inside the tank.
- **Sanity check:** Adiabatic charging of an evacuated tank always makes $T_2 > T_i$ because flow work enters the tank and turns into internal energy.

---

## Appendix A. Formula sheet

| Group | Relation | Symbols & Units (SI / English) |
|---|---|---|
| **Flow rates & continuity** | $\dot{m} = \rho V A_c = \dfrac{V A_c}{v} = \dfrac{\dot{\mathcal{V}}}{v}$, $\quad \dot{\mathcal{V}} = V A_c$ | $\dot{m}$ ($\text{kg/s}$ / $\text{lbm/s}$), $\dot{\mathcal{V}}$ ($\text{m}^3/\text{s}$ / $\text{ft}^3/\text{s}$), $V$ ($\text{m/s}$ / $\text{ft/s}$), $A_c$ ($\text{m}^2$ / $\text{ft}^2$) |
| **Control-volume mass balance** | $\dot{m}_{\text{in}} - \dot{m}_{\text{out}} = \dfrac{dm_{\text{CV}}}{dt}$, $\quad \sum_{\text{in}} \dot{m} = \sum_{\text{out}} \dot{m}$ (steady) | Steady single stream: $\rho_1 V_1 A_1 = \rho_2 V_2 A_2$; incompressible: $V_1 A_1 = V_2 A_2$ |
| **Flow work & flowing energy** | $W_{\text{flow}} = P\mathcal{V}$, $\quad w_{\text{flow}} = Pv$, $\quad \theta = h + \dfrac{V^2}{2} + gz$ | $h = u + Pv$ ($\text{kJ/kg}$ / $\text{Btu/lbm}$); $\dot{E}_{\text{mass}} = \dot{m}\theta$ ($\text{kW}$ / $\text{Btu/s}$) |
| **General SFEE (multi-stream)** | $\dot{Q} - \dot{W} = \sum_{\text{out}} \dot{m}\left(h + \dfrac{V^2}{2} + gz\right) - \sum_{\text{in}} \dot{m}\left(h + \dfrac{V^2}{2} + gz\right)$ | $\dot{Q} = \dot{Q}_{\text{in}} - \dot{Q}_{\text{out}}$, $\dot{W} = \dot{W}_{\text{out}} - \dot{W}_{\text{in}}$ ($\text{kW}$ / $\text{Btu/s}$) |
| **Single-stream SFEE** | $\dot{Q} - \dot{W} = \dot{m}\left[(h_2 - h_1) + \dfrac{V_2^2 - V_1^2}{2} + g(z_2 - z_1)\right]$ | Unit-mass: $q - w = \Delta h + \Delta\text{ke} + \Delta\text{pe}$; Board form: $PE_1 + KE_1 + H_1 + Q = PE_2 + KE_2 + H_2 + W$ |
| **Kinetic & potential conversions** | $1\ \text{kJ/kg} = 1000\ \text{m}^2/\text{s}^2$, $\quad 1\ \text{Btu/lbm} = 25{,}037\ \text{ft}^2/\text{s}^2$ | $g = 9.81\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$, $1\ \text{Btu} = 778.17\ \text{ft}\cdot\text{lbf}$ |
| **Nozzle / Diffuser** | $h_1 + \dfrac{V_1^2}{2} = h_2 + \dfrac{V_2^2}{2} + q_{\text{out}}$ | $\dot{W} = 0$, $\Delta\text{pe} \approx 0$ |
| **Turbine / Compressor** | $\dot{W}_{\text{turb,out}} = \dot{m}(h_1 - h_2)$, $\quad \dot{W}_{\text{comp,in}} = \dot{m}(h_2 - h_1) + \dot{Q}_{\text{out}}$ | Adiabatic, $\Delta\text{ke} \approx \Delta\text{pe} \approx 0$ |
| **Throttling valve** | $h_2 \cong h_1$ | Isenthalpic, irreversible; ideal gas: $T_2 = T_1$ |
| **Mixing chamber / HX** | $\dot{m}_1 h_1 + \dot{m}_2 h_2 = \dot{m}_3 h_3$, $\quad \dot{m}_A(h_{A2} - h_{A1}) = \dot{m}_B(h_{B1} - h_{B2})$ | $\dot{W} = 0$, $\dot{Q}_{\text{CV}} = 0$ (full unit) |
| **Uniform-flow unsteady** | $m_i - m_e = m_2 - m_1$, $\quad Q - W = \sum_{\text{out}} m_e h_e - \sum_{\text{in}} m_i h_i + (m_2 u_2 - m_1 u_1)$ | Adiabatic evacuated tank charging ($Q = W = m_1 = 0$): $u_2 = h_i$; ideal gas: $T_2 = k T_i$ |

---

## Appendix B. Board traps

1. **Equating $\dot{\mathcal{V}}_1 = \dot{\mathcal{V}}_2$ for gases or steam:** Continuity conserves **mass** ($\dot{m}_1 = \dot{m}_2$), never volume flow rate when density changes; only liquids obey $V_1 A_1 = V_2 A_2$.
2. **Omitting the $1000$ or $25{,}037$ denominator in $\Delta\text{ke}$ and $\Delta\text{pe}$:** $V^2/2$ in $\text{m}^2/\text{s}^2$ equals $\text{J/kg}$, not $\text{kJ/kg}$; adding it directly to $h$ in $\text{kJ/kg}$ creates a $1000\times$ error.
3. **Mixing up unit-mass ($\text{kJ/kg}$) and rate ($\text{kW} = \text{kJ/s}$) terms:** Multiplying specific enthalpy difference $\Delta h$ by $\dot{m}$ ($\text{kg/s}$) gives $\text{kW}$; forgetting $\dot{m}$ is a routine distractor on turbine and compressor questions.
4. **Using $c_v \Delta T$ instead of $c_p \Delta T$ in steady-flow open systems:** Flowing streams carry enthalpy $h$, so ideal-gas enthalpy change across a turbine, compressor, nozzle, or duct is $\Delta h = c_p \Delta T$ (never $c_v \Delta T$).
5. **Confusing sign conventions for $\dot{Q}$ and $\dot{W}$:** In $\dot{Q} - \dot{W} = \Delta \dot{E}_{\text{stream}}$, heat loss is negative ($\dot{Q} = -\dot{Q}_{\text{out}}$) and compressor power input is negative ($\dot{W} = -\dot{W}_{\text{in}}$); writing $\dot{E}_{\text{in}} = \dot{E}_{\text{out}}$ avoids double-negatives.
6. **Assuming throttling is isentropic or isothermal for vapors:** Throttling holds **enthalpy** constant ($h_1 = h_2$), never entropy ($s_2 > s_1$), and drops temperature sharply for two-phase refrigerants or wet steam; only an ideal gas stays at $T_2 = T_1$.
7. **Double-counting $\dot{Q}$ in a heat exchanger balance:** When the control volume encloses the whole insulated condenser or exchanger, internal heat transfer between the hot and cold fluids cancels ($\dot{Q}_{\text{CV}} = 0$).
8. **Using $T_{\text{sat}}(P)$ or wrong pressure for compressed-liquid enthalpy:** Compressed liquid enthalpy depends primarily on temperature and only weakly on pressure; approximate compressed-liquid enthalpy by $h_f(T)$ rather than $h_f(P)$.
9. **Using $u_i$ instead of $h_i$ (or $h_2$ instead of $u_2$) in unsteady tank charging:** Fluid crossing the inlet valve brings flow work with it ($h_i = u_i + P_i v_i$), while fluid sitting inside the tank at rest stores only internal energy ($u_2$).
10. **Assuming $T_2 = T_i$ when charging an insulated rigid tank:** An initially evacuated insulated rigid tank reaches $u_2 = h_i$, so an ideal gas heats up to $T_2 = k T_i$ instead of remaining at $T_i$.
11. **Forgetting gauge-to-absolute pressure or ${}^\circ\text{C} \to \text{K}$ in $v = RT/P$:** Inlet density and mass flow rate for air compressors, diffusers, and duct heaters require absolute $P$ and absolute $T$.
12. **Dropping non-zero inlet velocity $V_1$ in nozzle problems:** If $V_1$ is significant (e.g., $134\ \text{ft/s}$ in Example 5), dropping $V_1^2$ alters $\Delta\text{ke}$; always check $(V_1/V_2)^2$ before neglecting $V_1$.

---

## Appendix C. Source index

### Çengel & Boles (2015), *Thermodynamics: An Engineering Approach*, 8th ed., Ch. 5

| Section | Book pp. (PDF pp.) | Topic | Mapped to pack section |
|---|---|---|---|
| Ch. 5 Intro & §5-1 | 213–221 (240–248) | Mass & volume flow rates, $V_{\text{avg}}$, conservation of mass, Ex. 5-1, Ex. 5-2 | Section 1 (Worked Examples 1, 2) |
| Ch. 5 §5-2 | 221–225 (248–252) | Flow work $Pv$, flowing energy $\theta$, energy transport by mass, Ex. 5-3 | Section 2 (Worked Example 3) |
| Ch. 5 §5-3 | 225–228 (252–255) | Steady-flow conditions, SFEE rate/unit-mass forms, $\Delta\text{ke}/\Delta\text{pe}$ sizes | Section 3 |
| Ch. 5 §5-4.1 | 228–231 (255–258) | Nozzles and diffusers, Ex. 5-4, Ex. 5-5 | Section 4.1 (Worked Examples 4, 5) |
| Ch. 5 §5-4.2 | 232–234 (259–261) | Turbines, compressors, pumps, fans, Ex. 5-6, Ex. 5-7 | Section 4.2 (Worked Examples 6, 7) |
| Ch. 5 §5-4.3 | 234–236 (261–263) | Throttling valves, isenthalpic expansion, Ex. 5-8 | Section 4.3 (Worked Example 8) |
| Ch. 5 §5-4.4 | 236–240 (263–267) | Mixing chambers & heat exchangers, Ex. 5-9, Ex. 5-10 | Section 4.4 (Worked Examples 9, 10) |
| Ch. 5 §5-4.5 | 240–242 (267–269) | Pipe and duct flow, Ex. 5-11 | Section 4.5 (Worked Example 11) |
| Ch. 5 §5-5 | 242–247 (269–274) | Unsteady/uniform-flow tank charging & discharging, Ex. 5-12, Ex. 5-13 | Section 5.1–5.2 (Worked Examples 12, 13) |
| Ch. 5 Special Topic & Summary | 247–252 (274–279) | General energy equation via Reynolds Transport Theorem, summary | Section 5.3 |
| Ch. 5 Problems | 253–274 (280–301) | End-of-chapter problem set | Not duplicated (problem-set patterns reflected in Solving Guide) |

### Capote & Mandawe, *Power Plant Engineering Reviewer*, Ch. 1A (carried over from prior note)

| Reviewer page | Topic | Mapped to pack section |
|---|---|---|
| p. 3 | Steady-flow continuity ($A_1 V_1 \rho_1 = A_2 V_2 \rho_2$) | Section 1.2 |
| p. 5 | Flow work, $H = U + PV$, First Law steady-flow energy equation & Fig. 1 | Sections 2.1, 3.1 |
