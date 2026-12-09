---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 2
topic: "Fluid flow & energy equations"
subtopic:
  - "Drag, lift & compressible flow"
  - "Nozzles & blading"
concepts:
  - Stagnation enthalpy, temperature, pressure and density
  - Speed of sound and Mach number
  - One-dimensional isentropic flow of an ideal gas
  - Area-velocity relation, critical (sonic) ratios, A/A*
  - Converging nozzle, choking and maximum mass flow
  - Converging-diverging (de Laval) nozzle and back pressure regimes
  - Normal shock, Fanno line and Rayleigh line
  - Oblique shock and Prandtl-Meyer expansion (brief)
  - Rayleigh flow, heating of a duct stream
  - Steam nozzles, supersaturation, Wilson line, critical pressure ratio 0.546 and 0.577
  - Nozzle efficiency and velocity coefficient
sources:
  - "Cengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 17 Compressible Flow: pp. 839-889"
status: unread
board-subject: PIPE
tags:
  - compressible-flow
  - nozzles
  - mach-number
  - shock-waves
  - steam-nozzles
semester: 2nd Year - 2nd Semester
needs:
  - "[[First Law for Open Systems (Control Volumes)]]"
  - "[[Fluid Kinematics, Bernoulli, Energy and Momentum]]"
  - "[[Entropy]]"
---

# Introductory Compressible Flow

> [!abstract] Overview
> - **Sections 1 and 2:** stagnation properties and the stagnation enthalpy, the speed of sound, and the Mach number as the parameter that separates subsonic, sonic and supersonic flow.
> - **Section 3:** one-dimensional isentropic flow of an ideal gas: the area-velocity relation, the static-to-stagnation ratios as functions of Mach number, the critical (sonic) ratios and the area ratio $A/A^*$.
> - **Sections 4 and 5:** converging nozzles (choking, maximum mass flow) and converging-diverging nozzles (the regimes produced by lowering the back pressure, design and off-design operation).
> - **Section 6:** the normal shock wave, with the Fanno and Rayleigh lines used only to show why a shock exists, and a nozzle that carries a shock inside.
> - **Section 7:** oblique shocks and expansion waves, kept to the relations the board can ask for.
> - **Section 8:** duct flow with heat transfer and negligible friction (Rayleigh flow), the thermal choking limit and combustor problems.
> - **Section 9:** steam nozzles: supersaturation and the Wilson line, the critical pressure ratio (0.546 for superheated and 0.577 for saturated steam), nozzle efficiency and the velocity coefficient.
> - **Section 10:** where the relations return in steam turbine and gas turbine plants.
> - **Worked examples:** thirteen examples from Cengel and Boles (Examples 17-1 to 17-7, 17-9 to 17-12, 17-15 and 17-16 of the text) and eleven board-style problems, every number recomputed in Python; steam states are from IAPWS-95 through CoolProp.

**Sources.** Yunus A. Cengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th edition (2015), Chapter 17, *Compressible Flow*, cited *(Cengel p. n)* with the printed page. Worked examples taken from Cengel keep his numbering and are marked with the book page; board-style problems are built on the relations of the section they sit in. The text is the one teaching spine of this pack; its section order (stagnation, sound, isentropic flow, nozzles, shocks, Rayleigh flow, steam nozzles) is kept.

**How to read this pack.** Sections 1 to 3 are the vocabulary and the three relations that everything else uses: $T_0=T+V^2/2c_p$, $c=\sqrt{kRT}$ and the Mach-number ratios. Sections 4 and 5 are the nozzle calculations that dominate the board. Sections 6 to 8 are the effects that depart from isentropic flow; the board asks them mostly as definitions, with an occasional shock-table calculation. Section 9 is the steam form of the same nozzle problem, solved with enthalpy rather than with Mach-number ratios. Throughout, $k=1.4$, $R=0.287$ kJ/kg$\cdot$K and $c_p=1.005$ kJ/kg$\cdot$K for air unless a problem states other values.

**Assumed background.** The steady-flow energy equation and the nozzle as a control volume ([[First Law for Open Systems (Control Volumes)]]), isentropic processes and entropy change of an ideal gas ([[Entropy]]), the ideal-gas equation and $c_p-c_v=R$ ([[Equations of State; Ideal and Real Gases]]), and the Rankine cycle ([[Vapor and Combined Power Cycles]]). Steam nozzles and turbines as plant equipment are in [[Steam Prime Movers (Nozzles, Turbines and Engines)]]; gas turbines in [[Gas Turbine Power Plants]] and [[Gas Power Cycles]].

**Property basis.** Air and the other gases are ideal gases with constant specific heats. Steam properties are IAPWS-95 values computed with CoolProp; they agree with the printed Cengel tables to about 0.1 % in enthalpy, and the small differences are listed beside each steam example. Where Cengel reads a value from his tables A-32 to A-34 (isentropic, normal-shock and Rayleigh functions for $k=1.4$), the value here is computed from the equation that generates the table, so the third digit may differ from the printed one.

---

## 1. Stagnation properties

When the speed of a fluid is small, the enthalpy $h=u+P/\rho$ is the whole energy of the stream per unit mass. At the speeds of jet engines and turbine nozzles the kinetic energy is of the same order as the enthalpy change, and it is convenient to carry the two together *(Cengel p. 840)*.

> [!info] Stagnation (total) enthalpy
> The **stagnation enthalpy** is the enthalpy a fluid would have if it were brought to rest adiabatically:
>
> $$h_0=h+\frac{V^2}{2}$$
>
> It is the total energy of the stream per unit mass when the potential energy is negligible. In a steady adiabatic flow with no shaft work, $h_{01}=h_{02}$: **the stagnation enthalpy is constant along a nozzle or a diffuser**, and every gain in velocity is paid for by an equal fall in static enthalpy. Units: kJ/kg when $V$ is in m/s and the product is divided by 1000.
>
> *(Cengel pp. 840-841)*

The properties at the end of the stopping process are the **stagnation properties** and carry the subscript 0. If the stopping process is also reversible (isentropic), the state is the **isentropic stagnation state**. For an ideal gas the actual stagnation process reaches the same $h_0$ and $T_0$ but a lower pressure, because friction raises the entropy; most stagnation processes are treated as isentropic, and "stagnation pressure" means the isentropic value *(Cengel p. 841)*.

![[2.6-01-stagnation-states-hs.png|480]]
*Fig. 1. Actual state, isentropic stagnation state and actual stagnation state of air moving at 250 m/s. The actual stagnation pressure is drawn 10 % below the isentropic value for illustration; $h_0$ and $T_0$ are the same for both. Cengel Fig. 17-3, p. 841.*

For an ideal gas with constant specific heats, $h=c_pT$ turns the stagnation enthalpy into the working relations:

$$T_0=T+\frac{V^2}{2c_p}\qquad \frac{P_0}{P}=\left(\frac{T_0}{T}\right)^{k/(k-1)}\qquad \frac{\rho_0}{\rho}=\left(\frac{T_0}{T}\right)^{1/(k-1)}$$

The term $V^2/2c_p$ is the **dynamic temperature**, the rise in temperature when the gas is stopped. For air at 100 m/s it is $(100)^2/(2\times1.005\times1000)=4.98$ K, so air at 300 K and 100 m/s reads 305 K on a stationary probe *(Cengel p. 841)*. At low speed the stagnation and static temperatures are practically the same; a thermometer in a fast stream reads $T_0$, not $T$.

> [!tip] Quick fact
> - $h_0=h+V^2/2$ stays constant through any adiabatic, no-work duct flow; $T_0$ of an ideal gas does too. **Stagnation pressure is constant only if the flow is also reversible.**
> - With $V$ in m/s and $c_p$ in kJ/kg$\cdot$K: $T_0=T+V^2/(2000\,c_p)$ and $h_0=h+V^2/2000$ (kJ/kg).
> - A stagnation temperature probe measures $T_0$. For air at 100 m/s the error is 5 K; at 300 m/s it is 45 K.

With stagnation enthalpies the steady-flow energy balance needs no explicit kinetic-energy term; for an ideal gas, $(q_{\text{in}}-q_{\text{out}})+(w_{\text{in}}-w_{\text{out}})=c_p(T_{02}-T_{01})+g(z_2-z_1)$, so compressor and turbine work in a moving gas is done on stagnation temperatures *(Cengel pp. 841-842)*.

### 1.1 Worked examples

> [!example] Worked Example 1. Compression of high-speed air in an aircraft (Cengel Example 17-1, p. 842)
> An aircraft cruises at 250 m/s where the atmospheric pressure is 54.05 kPa and the air temperature is 255.7 K. The air is decelerated isentropically in the diffuser before the compressor. Find (a) the stagnation pressure at the compressor inlet and (b) the compressor work per kilogram if the stagnation pressure ratio of the compressor is 8.
>
> **Basis:** air, $c_p=1.005$ kJ/kg$\cdot$K, $k=1.4$; diffuser and compressor isentropic.
>
> **(a) Stagnation state at the compressor inlet.**
>
> $T_{01}=T_1+\dfrac{V_1^2}{2c_p}=255.7+\dfrac{250^2}{2(1.005)(1000)}=286.8\ \text{K}$
>
> $P_{01}=P_1\left(\dfrac{T_{01}}{T_1}\right)^{k/(k-1)}=54.05\left(\dfrac{286.8}{255.7}\right)^{3.5}=80.77\ \text{kPa}$
>
> The air warms by 31.1 K and the pressure rises by 26.72 kPa as the kinetic energy turns into enthalpy.
>
> **(b) Compressor work.** The stagnation temperature at the compressor outlet follows from the isentropic relation applied to stagnation states:
>
> $T_{02}=T_{01}\left(\dfrac{P_{02}}{P_{01}}\right)^{(k-1)/k}=286.8(8)^{0.2857}=519.5\ \text{K}$
>
> $w_{\text{in}}=c_p(T_{02}-T_{01})=1.005(519.5-286.8)=233.9\ \text{kJ/kg}$
>
> > [!success] Answer
> > $P_{01}=$ **80.77 kPa**; $w_{\text{in}}=$ **233.9 kJ/kg**. Using stagnation properties accounts for the kinetic-energy change automatically.

> [!example] Worked Example 2. Stagnation temperature and pressure from a static state (board style)
> Air flows in a duct at a static pressure of 95 kPa and a static temperature of 270 K with a velocity of 240 m/s. Find the stagnation temperature, the stagnation pressure and the Mach number.
>
> **Basis:** air, $c_p=1.005$, $k=1.4$, $R=0.287$; isentropic stagnation.
>
> $T_0=T+\dfrac{V^2}{2000c_p}=270+\dfrac{240^2}{2000(1.005)}=270+28.66=298.66\ \text{K}$
>
> $P_0=P\left(\dfrac{T_0}{T}\right)^{3.5}=95\left(\dfrac{298.66}{270}\right)^{3.5}=135.2\ \text{kPa}$
>
> $c=\sqrt{kRT}=\sqrt{1.4(287)(270)}=329.4\ \text{m/s}$, so $\text{Ma}=240/329.4=0.7287$.
>
> **Check by the Mach-number form (Section 3):** $T_0=T(1+0.2\,\text{Ma}^2)=298.67$ K; $P_0=135.25$ kPa.
>
> > [!success] Answer
> > $T_0=$ **298.7 K**, $P_0=$ **135.2 kPa**, $\text{Ma}=$ **0.729**.

> [!example] Worked Example 3. Stagnation enthalpy of steam and static temperature from a stagnation state (board style)
> (a) Steam flows through a nozzle with an enthalpy of 3050 kJ/kg and a velocity of 450 m/s. Find the stagnation enthalpy. (b) Air has a stagnation temperature of 560 K and flows at 300 m/s; find its static temperature, and its static pressure if the stagnation pressure is 500 kPa.
>
> **(a)** $h_0=h+\dfrac{V^2}{2000}=3050+\dfrac{450^2}{2000}=3050+101.25=3151.25\ \text{kJ/kg}$
>
> **(b)** $T=T_0-\dfrac{V^2}{2000c_p}=560-\dfrac{300^2}{2000(1.005)}=560-44.78=515.22\ \text{K}$
>
> $P=P_0\left(\dfrac{T}{T_0}\right)^{3.5}=500\left(\dfrac{515.22}{560}\right)^{3.5}=373.5\ \text{kPa}$
>
> > [!success] Answer
> > (a) $h_0=$ **3151.2 kJ/kg**. (b) $T=$ **515.2 K**, $P=$ **373.5 kPa**.
>
> Part (b) is the same relation solved backwards; the usual slip is the kJ/kg conversion.

## 2. Speed of sound and Mach number

A small pressure disturbance travels through a fluid at the **speed of sound** (sonic speed) $c$. Apply the conservation of mass and energy to a control volume that moves with the wave front, with the fluid on one side at rest and the fluid on the other moving at $dV$. For so weak a wave the process is adiabatic and, to first order, reversible, so $T\,ds=dh-dP/\rho$ gives $dh=dP/\rho$, and the result is *(Cengel pp. 843-844)*

$$c^2=\left(\frac{\partial P}{\partial \rho}\right)_s=k\left(\frac{\partial P}{\partial \rho}\right)_T$$

For an ideal gas with $P=\rho RT$ the isothermal derivative is $RT$, so

$$c=\sqrt{kRT}$$

> [!tip] Quick fact
> - **The speed of sound in an ideal gas depends on temperature only** (and on the gas through $k$ and $R$). Air: 331 m/s at 0 deg C, 343 m/s at 20 deg C, 347 m/s at 300 K; "about 340 m/s" at ordinary temperatures *(Cengel Figs. 17-8 and 17-9, p. 844)*.
> - Sound is nearly isentropic because the amplitude is small; it is not isothermal.
> - Sound travels faster in a light gas (helium) and in a hot gas.

![[2.6-02-speed-of-sound-vs-temperature.png|480]]
*Fig. 2. Speed of sound against temperature for air, helium and carbon dioxide, from $c=\sqrt{kRT}$. Cengel Fig. 17-9, p. 844.*

The **Mach number** is the ratio of the flow speed to the local speed of sound *(Cengel p. 844)*:

$$\text{Ma}=\frac{V}{c}$$

Because $c$ changes with temperature, the same flight speed gives different Mach numbers at different altitudes and in different parts of a nozzle. The regimes are *(Cengel p. 845)*:

| Regime | Mach number |
|---|---|
| Subsonic | Ma $<1$ |
| Sonic | Ma $=1$ |
| Transonic | Ma $\approx1$ (roughly 0.8 to 1.2) |
| Supersonic | Ma $>1$ |
| Hypersonic | Ma $\gg1$ (above about 5) |

Cengel defines the hypersonic and transonic regimes only as Ma $\gg1$ and Ma $\approx1$ *(Cengel p. 845)*; the numerical bands (transonic about 0.8 to 1.2, hypersonic above 5, supersonic from 1 to 5) are the usual convention of aerodynamics texts and board answer keys.

### 2.1 Worked examples

> [!example] Worked Example 4. Mach number of air entering a diffuser (Cengel Example 17-2, p. 845)
> Air enters a diffuser at 200 m/s and 30 deg C. Find the speed of sound and the Mach number.
>
> **Basis:** $k=1.4$, $R=0.287$ kJ/kg$\cdot$K, $T=303$ K.
>
> $c=\sqrt{kRT}=\sqrt{1.4(0.287)(303)(1000)}=348.9\ \text{m/s}$
>
> $\text{Ma}=\dfrac{V}{c}=\dfrac{200}{348.9}=0.573$
>
> > [!success] Answer
> > $c=$ **349 m/s**, $\text{Ma}=$ **0.573** (subsonic).

> [!example] Worked Example 5. Mach number from the stagnation-to-static temperature ratio (board style)
> Air flows through a nozzle. At a section the static temperature is 360 K and the stagnation temperature is 395 K. Find the Mach number and the velocity.
>
> **Basis:** $T_0/T=1+\tfrac{k-1}{2}\text{Ma}^2$ (derived in Section 3), $k=1.4$, $R=0.287$.
>
> $\text{Ma}=\sqrt{\dfrac{2}{k-1}\left(\dfrac{T_0}{T}-1\right)}=\sqrt{5\left(\dfrac{395}{360}-1\right)}=0.6972$
>
> $c=\sqrt{1.4(287)(360)}=380.3\ \text{m/s}$, so $V=\text{Ma}\cdot c=265.2\ \text{m/s}$
>
> > [!success] Answer
> > $\text{Ma}=$ **0.697**, $V=$ **265 m/s**.

> [!example] Worked Example 6. Mach number of an aircraft (board style)
> An aircraft flies at 1100 km/h where the air temperature is $-56.5$ deg C. Find its Mach number.
>
> $V=1100/3.6=305.6\ \text{m/s}$; $T=216.65$ K
>
> $c=\sqrt{1.4(287)(216.65)}=295.0\ \text{m/s}$
>
> $\text{Ma}=305.6/295.0=1.036$
>
> > [!success] Answer
> > $\text{Ma}=$ **1.04** (marginally supersonic). The same speed at sea-level temperature would give Ma $\approx0.9$: the speed of sound used must be the one at the flight temperature.


## 3. One-dimensional isentropic flow

Flow in nozzles, diffusers and turbine passages varies mainly along the flow direction, and the friction and heat transfer are small enough over the short length that the flow is taken as **steady, one-dimensional and isentropic** *(Cengel p. 845)*. This section develops three results: how the duct area must change to speed the flow up or slow it down, how every static property compares with its stagnation value as a function of Mach number alone, and what happens at Ma $=1$.

### 3.1 Area change and velocity

Continuity for steady flow, $\dot m=\rho AV=\text{constant}$, differentiates to $d\rho/\rho+dA/A+dV/V=0$. The energy equation for isentropic flow with no work, $dh+V\,dV=0$ with $dh=dP/\rho$, gives $dP/\rho+V\,dV=0$. Eliminating $d\rho$ through $c^2=(\partial P/\partial\rho)_s$ gives *(Cengel pp. 847-848)*

$$\frac{dA}{A}=\frac{dP}{\rho V^2}\left(1-\text{Ma}^2\right)\qquad\qquad \frac{dA}{A}=-\frac{dV}{V}\left(1-\text{Ma}^2\right)$$

The sign of $1-\text{Ma}^2$ decides everything:

| Flow | $dA/dV$ | To accelerate the flow | To decelerate the flow |
|---|---|---|---|
| Subsonic, Ma $<1$ | negative | **converge** the duct (subsonic nozzle) | **diverge** it (subsonic diffuser) |
| Supersonic, Ma $>1$ | positive | **diverge** the duct (supersonic nozzle) | **converge** it (supersonic diffuser) |
| Sonic, Ma $=1$ | zero | the throat: minimum area | the throat: minimum area |

![[2.6-04-nozzle-diffuser-trends.png|520]]
*Fig. 3. Duct shape and flow trends for subsonic and supersonic nozzles and diffusers. Cengel Fig. 17-17, p. 849.*

> [!tip] Quick fact
> - In **subsonic** flow pressure falls in a converging duct and rises in a diverging duct; in **supersonic** flow it is the opposite.
> - The highest speed a **converging** nozzle can deliver is **sonic**, reached at its exit. Extending the converging section only moves the sonic section and lowers the flow *(Cengel pp. 848-849)*.
> - To go supersonic a nozzle must **converge to a throat and then diverge** (a converging-diverging or de Laval nozzle, first used in 1893 in a steam turbine). Ma $=1$ occurs only at the throat.
> - Velocity keeps rising in the diverging section even though the area increases, because the **density falls faster** than the area rises ($\dot m=\rho AV$ stays constant).

> [!question] Theory check
> A converging-diverging duct is a **venturi** (subsonic flow that speeds up to the throat and slows down again) when the back pressure is not low enough; it is a Laval nozzle only when the throat is sonic *(Cengel pp. 847, 857)*. Section 5 treats the difference.

### 3.2 Static-to-stagnation ratios

Divide $T_0=T+V^2/2c_p$ by $T$ and use $c_p=kR/(k-1)$, $c^2=kRT$ and $\text{Ma}=V/c$. The result, with the isentropic relations of Section 1, is *(Cengel p. 850)*:

$$\frac{T_0}{T}=1+\frac{k-1}{2}\text{Ma}^2\qquad\frac{P_0}{P}=\left[1+\frac{k-1}{2}\text{Ma}^2\right]^{k/(k-1)}\qquad\frac{\rho_0}{\rho}=\left[1+\frac{k-1}{2}\text{Ma}^2\right]^{1/(k-1)}$$

Where the flow is sonic, Ma $=1$, the properties are the **critical properties**, marked with an asterisk. They are not the critical-point properties of the substance *(Cengel p. 850)*:

$$\frac{T^*}{T_0}=\frac{2}{k+1}\qquad\frac{P^*}{P_0}=\left(\frac{2}{k+1}\right)^{k/(k-1)}\qquad\frac{\rho^*}{\rho_0}=\left(\frac{2}{k+1}\right)^{1/(k-1)}$$

| Gas | $k$ | $P^*/P_0$ | $T^*/T_0$ | $\rho^*/\rho_0$ |
|---|---|---|---|---|
| Superheated steam | 1.300 | 0.5457 | 0.8696 | 0.6276 |
| Hot products of combustion | 1.330 | 0.5404 | 0.8584 | 0.6295 |
| Air | 1.400 | 0.5283 | 0.8333 | 0.6339 |
| Monatomic gases | 1.667 | 0.4871 | 0.7500 | 0.6495 |
| Carbon dioxide | 1.289 | 0.5477 | 0.8737 | 0.6269 |
| Saturated steam (board convention $n=1.135$) | 1.135 | 0.5774 | 0.9368 | 0.6164 |
| Saturated steam (Cengel, $k=1.14$) | 1.140 | 0.5764 | 0.9346 | 0.6168 |
*Table 1. Critical ratios for isentropic flow (Cengel Table 17-2, p. 851, with the other gases of this pack added). Both saturated-steam rows are discussed in Section 9.*[^satsteam]

![[2.6-06-static-to-stagnation-ratios.png|480]]
*Fig. 4. $T/T_0$, $P/P_0$ and $\rho/\rho_0$ against Mach number for air, from the equations above. The critical ratios at Ma $=1$ are marked. Cengel Eqs. 17-18 to 17-23, p. 850.*

| Ma | $T/T_0$ | $P/P_0$ | $\rho/\rho_0$ | $A/A^*$ |
|---|---|---|---|---|
| 0.2 | 0.9921 | 0.9725 | 0.9803 | 2.9635 |
| 0.5 | 0.9524 | 0.8430 | 0.8852 | 1.3398 |
| 0.8 | 0.8865 | 0.6560 | 0.7400 | 1.0382 |
| 1.0 | 0.8333 | 0.5283 | 0.6339 | 1.0000 |
| 1.5 | 0.6897 | 0.2724 | 0.3950 | 1.1762 |
| 2.0 | 0.5556 | 0.1278 | 0.2300 | 1.6875 |
| 2.5 | 0.4444 | 0.0585 | 0.1317 | 2.6367 |
| 3.0 | 0.3571 | 0.0272 | 0.0762 | 4.2346 |
*Table 2. Isentropic flow functions for air, $k=1.4$, computed from the equations of this section (the content of Cengel Table A-32, whose rounded printed values agree to the fourth digit).*

> [!tip] Quick fact
> - Air, $k=1.4$: $P^*/P_0=\mathbf{0.5283}$, $T^*/T_0=\mathbf{0.8333}$, $\rho^*/\rho_0=\mathbf{0.6339}$.
> - At Ma $=1$: $T_0/T=1.2$, $P_0/P=1.893$.
> - Steam: $P^*/P_0=0.546$ (superheated, $k=1.3$) and about 0.577 (saturated); gas turbine products: 0.540 ($k=1.33$).
> - The critical pressure ratio is a property of the **gas** ($k$) only. It does not depend on the temperature or the pressure level.

### 3.3 Area ratio $A/A^*$

Dividing the general mass flow of an isentropic stream by the flow at the sonic throat gives, for the same $\dot m$, $P_0$ and $T_0$ *(Cengel p. 853)*:

$$\frac{A}{A^*}=\frac{1}{\text{Ma}}\left[\frac{2}{k+1}\left(1+\frac{k-1}{2}\text{Ma}^2\right)\right]^{(k+1)/[2(k-1)]}$$

Here $A^*$ is the area where the flow is (or would be) sonic. There is one $A/A^*$ for each Mach number, but **two Mach numbers for each $A/A^*>1$**, one subsonic and one supersonic. Which one applies depends on the pressure ratio the nozzle operates under as well as on the shape.

![[2.6-05-area-ratio-vs-mach.png|480]]
*Fig. 5. $A/A^*$ against Mach number for $k=1.4$. A section with $A/A^*=1.6875$ passes either Ma $=0.372$ (subsonic branch) or Ma $=2$ (supersonic branch). Cengel Eq. 17-26, p. 853.*

A related variable is $\text{Ma}^*=V/c^*$, the local velocity over the sonic speed **at the throat**, with $\text{Ma}^*=\text{Ma}\sqrt{(k+1)/[2+(k-1)\text{Ma}^2]}$ *(Cengel pp. 853-854)*. It is tabulated beside Ma in Table A-32 and gives $V=\text{Ma}^*c^*$.

### 3.4 Worked examples

> [!example] Worked Example 7. Carbon dioxide in a converging-diverging duct (Cengel Example 17-3, pp. 845-847)
> Carbon dioxide flows steadily at 3.00 kg/s. It enters at 1400 kPa and 200 deg C with negligible velocity and expands isentropically to 200 kPa. Find the density, velocity, flow area and Mach number at each point of the duct that corresponds to a 200 kPa pressure drop.
>
> **Basis:** $c_p=0.846$ kJ/kg$\cdot$K, $k=1.289$, $R=0.1889$ kJ/kg$\cdot$K, constant. $T_0\approx T_1=473$ K and $P_0\approx P_1=1400$ kPa throughout the duct.
>
> **Step 1. Static temperature at $P=1200$ kPa.** $T=T_0(P/P_0)^{(k-1)/k}=473\left(\dfrac{1200}{1400}\right)^{0.2242}=456.9\ \text{K}$
>
> **Step 2. Velocity.** $V=\sqrt{2c_p(T_0-T)}=\sqrt{2(0.846)(473-456.9)(1000)}=164.9\ \text{m/s}$
>
> **Step 3. Density.** $\rho=\dfrac{P}{RT}=\dfrac{1200}{0.1889(456.9)}=13.9\ \text{kg/m}^3$
>
> **Step 4. Area.** $A=\dfrac{\dot m}{\rho V}=\dfrac{3.00}{(13.90)(164.9)}=13.1\times10^{-4}\ \text{m}^2=13.1\ \text{cm}^2$
>
> **Step 5. Mach number.** $c=\sqrt{kRT}=333.6$ m/s, $\text{Ma}=164.9/333.6=0.494$
>
> The same steps at the other pressures give the table below.
>
> | $P$, kPa | $T$, K | $V$, m/s | $\rho$, kg/m$^3$ | $c$, m/s | $A$, cm$^2$ | Ma |
> |---|---|---|---|---|---|---|
> | 1400 | 473.0 | 0 | 15.7 | 339.4 | $\infty$ | 0 |
> | 1200 | 456.9 | 164.9 | 13.90 | 333.6 | 13.09 | 0.494 |
> | 1000 | 438.6 | 241.2 | 12.07 | 326.8 | 10.31 | 0.738 |
> | 800 | 417.2 | 307.2 | 10.15 | 318.7 | 9.62 | 0.964 |
> | **767 (critical)** | **413.3** | **317.8** | **9.82** | **317.2** | **9.61** | **1.002** |
> | 600 | 391.2 | 372.1 | 8.12 | 308.6 | 9.93 | 1.206 |
> | 400 | 357.2 | 442.7 | 5.93 | 294.9 | 11.43 | 1.501 |
> | 200 | 305.8 | 531.9 | 3.46 | 272.9 | 16.29 | 1.950 |
>
> > [!success] Answer
> > The area falls from infinity at the inlet to a **minimum of about 9.6 cm$^2$ at the critical pressure 767 kPa, where Ma $=1$** (the throat), then rises to 16.3 cm$^2$ at the exit where Ma $=1.95$. Temperature, sound speed and density fall in the flow direction; velocity and Mach number rise throughout.[^cengel-ex173]

![[2.6-03-co2-duct-properties.png|480]]
*Fig. 6. Normalized properties of the carbon dioxide stream of Example 7 against pressure. The area passes through its minimum where the pressure reaches 767 kPa and Ma $=1$. Cengel Fig. 17-13, p. 846.*

> [!example] Worked Example 8. Critical temperature and pressure of carbon dioxide (Cengel Example 17-4, p. 851)
> Find the critical pressure and temperature for the flow of Example 7.
>
> $\dfrac{T^*}{T_0}=\dfrac{2}{k+1}=\dfrac{2}{2.289}=0.8737$, $\quad\dfrac{P^*}{P_0}=\left(\dfrac{2}{2.289}\right)^{1.289/0.289}=0.5477$
>
> $T^*=0.8737(473)=413$ K, $\quad P^*=0.5477(1400)=767$ kPa
>
> > [!success] Answer
> > $T^*=$ **413 K** and $P^*=$ **767 kPa**, the values in the throat row of the table in Example 7. A throat whose pressure is above $P^*$ is not sonic.

## 4. Isentropic flow through converging nozzles

A nozzle discharges into a region of pressure $P_b$, the **back pressure**. For given inlet (reservoir) conditions the exit velocity, the mass flow and the pressure along the nozzle all depend on $P_b$ *(Cengel pp. 851-852)*. Take a converging nozzle fed from a large reservoir at $P_0$, $T_0$, so that the inlet velocity is zero and the stagnation state is the reservoir state at every section.

As the back pressure is lowered from $P_0$:

1. $P_b=P_0$: no flow, uniform pressure.
2. $P^*<P_b<P_0$: the exit pressure equals the back pressure, $P_e=P_b$; the flow is **subsonic** and the mass flow rises as $P_b$ falls.
3. $P_b=P^*$: the exit is sonic, Ma$_e=1$, and the mass flow reaches its **maximum**. The flow is **choked**.
4. $P_b<P^*$: **nothing changes in the nozzle.** The exit pressure stays at $P^*$, the exit Mach number stays at 1, and the mass flow stays at its maximum; the further expansion from $P^*$ down to $P_b$ happens outside the nozzle.

![[2.6-07-converging-nozzle-back-pressure.png|520]]
*Fig. 7. Pressure along a converging nozzle for decreasing back pressure; computed from the isentropic relations. Cengel Fig. 17-20, p. 852.*

A sonic stream cannot sense a lower back pressure: disturbances travel at the speed of sound, equal to the exit speed, so they cannot move upstream *(Cengel p. 853)*.

### 4.1 Mass flow rate

From $\dot m=\rho AV=(P/RT)\,A\,\text{Ma}\sqrt{kRT}$ and the static-to-stagnation ratios *(Cengel p. 852)*:

$$\dot m=\frac{A\,\text{Ma}\,P_0\sqrt{k/(RT_0)}}{\left[1+(k-1)\text{Ma}^2/2\right]^{(k+1)/[2(k-1)]}}$$

At a given $A$, $P_0$ and $T_0$ this is largest at Ma $=1$, which is possible only at the throat of area $A^*$:

$$\dot m_{\max}=A^*P_0\sqrt{\frac{k}{RT_0}}\left(\frac{2}{k+1}\right)^{(k+1)/[2(k-1)]}$$

For air this is $\dot m_{\max}=0.0404\,A^*P_0/\sqrt{T_0}$ in SI base units (kg/s, m$^2$, Pa, K). The maximum flow of a given gas through a given throat is fixed by the **stagnation pressure and temperature of the supply**. It increases with $P_0$ and decreases with $T_0$, and is independent of the back pressure once $P_b\le P^*$. A choked converging nozzle is therefore a flow meter *(Cengel p. 853)*.

![[2.6-08-mass-flow-vs-back-pressure.png|560]]
*Fig. 8. Mass flow rate and exit pressure against back pressure for a converging nozzle (left) and for a converging-diverging nozzle with $A_e/A_t=1.6875$ (right); computed. The C-D nozzle chokes at $P_C$, far above $P^*$, and then the flow stays constant for every lower back pressure. Cengel Fig. 17-21, p. 853.*

> [!tip] Quick fact
> - **Choked** means Ma $=1$ at the throat; the mass flow is then $\dot m_{\max}=0.0404A^*P_0/\sqrt{T_0}$ for air and cannot be raised by lowering $P_b$.
> - The test is always the same: compute $P^*=0.5283P_0$ (air) and compare it with $P_b$. **If $P_b\ge P^*$ the flow is subsonic and the exit pressure is $P_b$; if $P_b<P^*$ the exit pressure is $P^*$.**
> - To raise the choked flow, raise $P_0$ or the throat area, or lower $T_0$.

### 4.2 Worked examples

> [!example] Worked Example 9. Effect of back pressure on mass flow (Cengel Example 17-5, pp. 854-855)
> Air at 1 MPa and 600 deg C enters a converging nozzle at 150 m/s. The throat area is 50 cm$^2$. Find the mass flow rate for a back pressure of (a) 0.7 MPa and (b) 0.4 MPa.
>
> **Basis:** $c_p=1.005$, $k=1.4$, $R=0.287$; isentropic flow.
>
> **Stagnation state.** $T_0=873+\dfrac{150^2}{2(1.005)(1000)}=884.2$ K; $P_0=1000\left(\dfrac{884.2}{873}\right)^{3.5}=1045.6$ kPa. The critical pressure is $P^*=0.5283P_0=552$ kPa.
>
> **(a) $P_b=0.7$ MPa.** $P_b/P_0=0.669>0.5283$: **not choked**, $P_t=P_b=700$ kPa. Mach number from $P_0/P=(1+0.2\text{Ma}^2)^{3.5}$:
>
> $\text{Ma}_t=\sqrt{5\left[(P_0/P_t)^{0.2857}-1\right]}=0.7794$
>
> $T_t=T_0/(1+0.2\text{Ma}_t^2)=788.4$ K; $\rho_t=P_t/RT_t=700/(0.287)(788.4)=3.094$ kg/m$^3$
>
> $V_t=\text{Ma}_t\sqrt{kRT_t}=438.7$ m/s
>
> $\dot m=\rho_tA_tV_t=(3.094)(50\times10^{-4})(438.7)=6.78$ kg/s
>
> **(b) $P_b=0.4$ MPa.** $P_b/P_0=0.383<0.5283$: **choked**, Ma$_t=1$, and
>
> $\dot m_{\max}=A^*P_0\sqrt{\dfrac{k}{RT_0}}\left(\dfrac{2}{k+1}\right)^{3}=(50\times10^{-4})(1046)\sqrt{\dfrac{1.4}{0.287(884)}}(0.8333)^{3}\sqrt{1000}=7.11\ \text{kg/s}$
>
> (the factor $\sqrt{1000}$ is the unit conversion for kPa$\cdot$m$^2/\sqrt{\text{kJ/kg}}$ into kg/s).
>
> > [!success] Answer
> > (a) $\dot m=$ **6.78 kg/s**; (b) $\dot m=$ **7.11 kg/s**, the maximum. Lowering the back pressure from 0.7 to 0.4 MPa raises the flow by only 5 %, because the flow chokes at 552 kPa.[^cengel-ex175]

> [!example] Worked Example 10. Air loss from a flat tire (Cengel Example 17-6, pp. 855-856)
> A tire holds air at 220 kPa gage and 25 deg C; the atmosphere is 94 kPa. A leak of 4 mm diameter opens. Find the initial mass flow rate.
>
> **Basis:** $P_0=220+94=314$ kPa absolute, $T_0=298$ K, isentropic flow through the hole.
>
> $P^*=0.5283(314)=166\ \text{kPa}>P_b=94$ kPa, so the flow is **choked** and the exit velocity is sonic.
>
> $\rho_0=\dfrac{314}{0.287(298)}=3.671$ kg/m$^3$; $\rho^*=\rho_0(0.6339)=2.327$ kg/m$^3$; $T^*=0.8333(298)=248.3$ K
>
> $V=c^*=\sqrt{1.4(287)(248.3)}=315.9$ m/s
>
> $\dot m=\rho^*AV=(2.327)\left[\pi(0.004)^2/4\right](315.9)=0.00924$ kg/s
>
> > [!success] Answer
> > $\dot m=$ **0.00924 kg/s** (**0.554 kg/min**), falling as the tire pressure drops.

> [!example] Worked Example 11. Choked converging nozzle, and the trap of expanding to the back pressure (board style)
> Air from a tank at 600 kPa and 400 K discharges through a converging nozzle of 6 cm$^2$ exit area into the atmosphere at 100 kPa. Find the exit pressure, exit velocity and mass flow rate.
>
> **Test for choking:** $P^*=0.5283(600)=317.0$ kPa $>100$ kPa, so the nozzle is **choked**.
>
> $P_e=P^*=$ **317.0 kPa**, $T_e=T^*=0.8333(400)=333.3$ K
>
> $V_e=c^*=\sqrt{kRT^*}=\sqrt{1.4(287)(333.3)}=366.0$ m/s
>
> $\rho^*=\dfrac{317.0}{0.287(333.3)}=3.313$ kg/m$^3$; $\dot m=\rho^*A_eV_e=(3.313)(6\times10^{-4})(366.0)=0.7275$ kg/s
>
> **The trap.** Expanding all the way to 100 kPa, $V=\sqrt{2c_pT_0[1-(100/600)^{0.2857}]}=568$ m/s, is wrong for a converging nozzle: it overstates the exit velocity by 55 %, because the stream cannot expand below $P^*$ inside the nozzle.
>
> **If the back pressure were 400 kPa instead** ($>P^*$): $\text{Ma}_e=0.784$, $T_e=356.2$ K, $V_e=296.5$ m/s, $\dot m=0.696$ kg/s, below the choked value.
>
> > [!success] Answer
> > $P_e=$ **317 kPa**, $V_e=$ **366 m/s**, $\dot m=$ **0.728 kg/s**.


## 5. Isentropic flow through converging-diverging nozzles

Accelerating a gas beyond sonic speed needs a converging-diverging (C-D) nozzle, but the shape is no guarantee of supersonic flow. The state of the flow is fixed by the overall pressure ratio $P_b/P_0$, and the nozzle can serve as a venturi, a choked nozzle with a shock, or a true supersonic nozzle *(Cengel pp. 856-857)*.

Let the fluid enter from a reservoir at $P_0$ with negligible velocity and lower the back pressure step by step (the letters A to G are those of Cengel's Fig. 17-27, p. 857):

1. **A. $P_b=P_0$:** no flow.
2. **B. $P_0>P_b>P_C$:** the flow is **subsonic throughout**: velocity peaks at the throat (Ma $<1$) and the diverging section works as a **diffuser**; pressure is lowest at the throat. The mass flow is below the choked value.
3. **C. $P_b=P_C$:** the throat pressure is $P^*$ and the throat is sonic, but the diverging section still decelerates the flow to a subsonic exit. The mass flow reaches its **maximum**. $P_C$ is the exit pressure of the **subsonic** isentropic solution for the area ratio $A_e/A_t$.
4. **D. $P_C>P_b>P_E$:** the flow accelerates to supersonic speed after the throat and then a **normal shock** forms in the diverging section; downstream of the shock the flow is subsonic and decelerates to the exit. The shock moves downstream as $P_b$ falls and reaches the exit plane when $P_b=P_E$.
5. **E. $P_b=P_E$:** the shock stands in the exit plane. The flow is supersonic and isentropic throughout the diverging section, and drops to subsonic through the shock just at the exit. $P_E$ is the **pressure behind a normal shock** in the design exit stream.
6. **F. $P_b=P_F$:** the flow is supersonic and isentropic to the exit and **no shock** forms inside or outside the nozzle. $P_F$ is the **design** back pressure, the exit pressure of the **supersonic** isentropic solution.
7. **G. $P_E>P_b>0$, $P_b\ne P_F$:** the flow inside the nozzle is the same as for F. For $P_b<P_F$ the jet expands further outside the exit through expansion waves (mixing is irreversible); for $P_F<P_b<P_E$ the pressure rises irreversibly outside the exit through oblique shocks *(Cengel p. 858)*.

![[2.6-09-cd-nozzle-back-pressure.png|560]]
*Fig. 9. Pressure along a converging-diverging nozzle ($A_e/A_t=1.6875$) for the back pressures A to F; computed from the isentropic area-Mach relation with the normal-shock relations of Section 6 for the shock positions. Cengel Fig. 17-27, p. 857.*

> [!tip] Quick fact
> - **Choked from $P_C$ downward** (right panel of Fig. 8): for every $P_b\le P_C$ the throat is sonic and the mass flow is the maximum value $\dot m_{\max}=0.0404A_tP_0/\sqrt{T_0}$ (air), whatever the shock position. A shock in the nozzle **does not change the mass flow** *(Cengel p. 865)*.
> - $P_C$ is much higher than the critical ratio $0.5283P_0$ of a converging nozzle, because the diverging section recovers pressure. For $A_e/A_t=1.6875$ it is $0.909P_0$.
> - Only at $P_b\le P_E$ is the exit flow supersonic; only at $P_b=P_F$ is the nozzle perfectly expanded.
> - Flow through a shock is **irreversible**, so the portion of the nozzle with a shock cannot be treated as isentropic.

### 5.1 Worked examples

> [!example] Worked Example 12. Air through a converging-diverging nozzle (Cengel Example 17-7, pp. 859-860)
> Air enters a C-D nozzle at 1.0 MPa and 800 K with negligible velocity. The flow is steady, one-dimensional and isentropic with $k=1.4$. For an exit Mach number of 2 and a throat area of 20 cm$^2$, find (a) the throat conditions, (b) the exit conditions including the exit area and (c) the mass flow rate.
>
> **Basis:** $T_0=800$ K, $P_0=1000$ kPa; $R=0.287$. Stagnation density $\rho_0=\dfrac{1000}{0.287(800)}=4.355$ kg/m$^3$.
>
> **(a) Throat (Ma $=1$).**
>
> $P^*=0.5283(1000)=528.3$ kPa; $T^*=0.8333(800)=666.7$ K; $\rho^*=0.6339(4.355)=2.761$ kg/m$^3$
>
> $V^*=c^*=\sqrt{1.4(287)(666.7)}=517.6$ m/s
>
> **(b) Exit (Ma $=2$)**, from the isentropic functions: $P_e/P_0=0.1278$, $T_e/T_0=0.5556$, $\rho_e/\rho_0=0.2300$, $A_e/A^*=1.6875$.
>
> $P_e=127.8$ kPa; $T_e=444.4$ K; $\rho_e=1.002$ kg/m$^3$
>
> $A_e=1.6875(20)=33.75$ cm$^2$
>
> $V_e=\text{Ma}_e\sqrt{kRT_e}=2\sqrt{1.4(287)(444.4)}=845.2$ m/s
>
> **(c) Mass flow.** $\dot m=\rho^*A^*V^*=(2.761)(20\times10^{-4})(517.6)=2.858$ kg/s.
>
> **Check:** $\rho_eA_eV_e=(1.002)(33.75\times10^{-4})(845.2)=2.858$ kg/s.
>
> **Back pressures of this nozzle.** $A_e/A^*=1.6875$ has a subsonic solution at Ma $=0.3722$ and a supersonic solution at Ma $=2$. Therefore $P_C=0.9088P_0=909$ kPa; $P_F=0.1278P_0=128$ kPa; and $P_E=P_F\times(P_2/P_1)_{\text{shock, Ma 2}}=0.1278(4.5)P_0=575$ kPa.
>
> > [!success] Answer
> > Throat: **528.3 kPa, 666.7 K, 517.6 m/s**. Exit: **127.8 kPa, 444.4 K, 845.2 m/s, $A_e=$ 33.75 cm$^2$**. $\dot m=$ **2.86 kg/s**, the maximum possible through this throat.

> [!example] Worked Example 13. Throat and exit areas of a nozzle from the mass flow rate (board style)
> A C-D nozzle expands 1.2 kg/s of air from a stagnation state of 700 kPa and 500 K to an exit pressure of 100 kPa. Find the exit Mach number, exit temperature and velocity, and the throat and exit areas, if the flow is isentropic.
>
> **Test:** $P_e/P_0=100/700=0.1429<0.5283$, so the nozzle is a supersonic C-D nozzle with a sonic throat.
>
> **Exit Mach number.** $\dfrac{P_0}{P_e}=(1+0.2\text{Ma}_e^2)^{3.5}$ gives $\text{Ma}_e=\sqrt{5\left[(700/100)^{0.2857}-1\right]}=1.9283$
>
> $T_e=\dfrac{500}{1+0.2(1.9283)^2}=286.8$ K; $V_e=\text{Ma}_e\sqrt{1.4(287)T_e}=654.5$ m/s
>
> **Throat area from the choked mass flow:** $A^*=\dfrac{\dot m}{0.0404P_0/\sqrt{T_0}}=\dfrac{1.2}{0.0404(700{,}000)/\sqrt{500}}$; with the exact coefficient this is $A^*=9.484$ cm$^2$ ($d_t=3.47$ cm).
>
> **Exit area:** $\dfrac{A_e}{A^*}=1.5910$ at Ma $=1.928$, so $A_e=15.09$ cm$^2$ ($d_e=4.38$ cm).
>
> **Check by continuity:** $\rho_e=100/(0.287)(286.8)=1.215$ kg/m$^3$; $\rho_eA_eV_e=1.200$ kg/s.
>
> > [!success] Answer
> > $\text{Ma}_e=$ **1.93**, $T_e=$ **287 K**, $V_e=$ **655 m/s**, $A_t=$ **9.48 cm$^2$**, $A_e=$ **15.09 cm$^2$**. The throat pressure is $0.5283(700)=369.8$ kPa.

## 6. Shock waves

For back pressures in the range $P_E<P_b<P_C$ the supersonic stream must return to the higher back pressure, and it does so across an extremely thin region, a **shock wave**. A **normal shock** lies in a plane perpendicular to the flow; the flow through it is adiabatic but strongly irreversible *(Cengel p. 860)*.

### 6.1 Conservation equations and the Fanno and Rayleigh lines

Apply conservation of mass, energy and momentum to a stationary control volume around the shock. The thickness is so small that the flow areas on the two sides are equal. With subscript 1 upstream and 2 downstream *(Cengel pp. 860-861)*:

$$\rho_1V_1=\rho_2V_2\qquad h_1+\frac{V_1^2}{2}=h_2+\frac{V_2^2}{2}\qquad P_1-P_2=\rho_2V_2^2-\rho_1V_1^2\qquad s_2-s_1\ge0$$

The first two combine into a single curve on the $h$-$s$ or $T$-$s$ plane, the **Fanno line**: the locus of states with the same stagnation enthalpy and the same mass flux $\rho V$. The first and third combine into the **Rayleigh line**: the locus of states with the same mass flux and the same impulse function $P+\rho V^2$. The point of maximum entropy of each line is Ma $=1$, the upper arm is subsonic and the lower arm supersonic *(Cengel p. 861; the proof that Ma $=1$ at maximum entropy is Example 17-8, pp. 863-864)*.

The two lines cross at two points, the only states satisfying all three conservation laws: state 1 on the supersonic arm (before the shock) and state 2 on the subsonic arm (after it). Since $s_2>s_1$, only the passage from supersonic to subsonic is possible: **a normal shock can exist only in supersonic flow**, and at Ma$_1=1$ it becomes a sound wave *(Cengel p. 861)*.

![[2.6-11-normal-shock-fanno-rayleigh-ts.png|520]]
*Fig. 10. A normal shock on the $T$-$s$ plane for air at Ma$_1=2$ and $T_{01}=800$ K, with the Fanno and Rayleigh lines computed from their defining conditions. The two lines meet at state 1 (Ma $=2$) and state 2 (Ma $=0.577$); entropy rises by 0.0942 kJ/kg$\cdot$K. Cengel Fig. 17-31, p. 861 (drawn there on the $h$-$s$ plane).*

> [!info] Fanno line and Rayleigh line
> The **Fanno line** is the locus of states of a steady flow with constant stagnation enthalpy $h_0$ and constant mass flux $\dot m/A$ (adiabatic flow in a constant-area duct). The **Rayleigh line** is the locus of states with constant mass flux and constant momentum flux $P+\rho V^2$ (flow in a constant-area duct with heat transfer and no friction). The normal shock is the jump from one point to the other at their two intersections.
>
> *(Cengel pp. 861, 875)*

### 6.2 Property changes across a normal shock

Since $h_{01}=h_{02}$, for an ideal gas **$T_{01}=T_{02}$: the stagnation temperature is unchanged across a shock**, while the stagnation pressure falls and the static temperature rises sharply *(Cengel p. 861)*. Applying $T_0/T=1+\tfrac{k-1}{2}\text{Ma}^2$ on both sides and eliminating the static pressure with the mass and momentum equations gives *(Cengel pp. 861-862)*:

$$\text{Ma}_2^2=\frac{(k-1)\text{Ma}_1^2+2}{2k\,\text{Ma}_1^2-(k-1)}\qquad\frac{T_2}{T_1}=\frac{2+\text{Ma}_1^2(k-1)}{2+\text{Ma}_2^2(k-1)}\qquad\frac{P_2}{P_1}=\frac{1+k\text{Ma}_1^2}{1+k\text{Ma}_2^2}=\frac{2k\text{Ma}_1^2-k+1}{k+1}$$

$$\frac{\rho_2}{\rho_1}=\frac{(k+1)\text{Ma}_1^2}{2+(k-1)\text{Ma}_1^2}\qquad s_2-s_1=c_p\ln\frac{T_2}{T_1}-R\ln\frac{P_2}{P_1}$$

| Ma$_1$ | Ma$_2$ | $P_2/P_1$ | $\rho_2/\rho_1$ | $T_2/T_1$ | $P_{02}/P_{01}$ |
|---|---|---|---|---|---|
| 1.0 | 1.0000 | 1.0000 | 1.0000 | 1.0000 | 1.0000 |
| 1.2 | 0.8422 | 1.5133 | 1.3416 | 1.1280 | 0.9928 |
| 1.5 | 0.7011 | 2.4583 | 1.8621 | 1.3202 | 0.9298 |
| 2.0 | 0.5774 | 4.5000 | 2.6667 | 1.6875 | 0.7209 |
| 2.5 | 0.5130 | 7.1250 | 3.3333 | 2.1375 | 0.4990 |
| 3.0 | 0.4752 | 10.3333 | 3.8571 | 2.6790 | 0.3283 |
| 5.0 | 0.4152 | 29.0000 | 5.0000 | 5.8000 | 0.0617 |
*Table 3. Normal shock functions for air, $k=1.4$, computed from the equations above (the content of Cengel Table A-33, p. 862).*

![[2.6-10-normal-shock-property-ratios.png|520]]
*Fig. 11. Static ratios, downstream Mach number and stagnation pressure ratio across a normal shock, against the upstream Mach number. Cengel Table A-33 and Fig. 17-32, pp. 861-862.*

> [!tip] Quick fact
> - Across a normal shock: **Ma, velocity and stagnation pressure fall; static pressure, temperature, density and entropy rise; stagnation temperature stays constant.** Ma$_2<1$ always, and falls toward 0.378 ($k=1.4$) as Ma$_1\to\infty$.
> - The stronger the shock (the larger Ma$_1$), the larger the stagnation-pressure loss. At Ma$_1=2$ the stagnation pressure falls to 72.1 % of its upstream value.
> - A shock needs Ma$_1>1$: for Ma$_1<1$ the equations give $s_2<s_1$, which the second law forbids *(Cengel p. 863)*.

### 6.3 Worked examples

> [!example] Worked Example 14. Shock at the nozzle exit (Cengel Example 17-9, pp. 864-865)
> The air of Example 12 now meets a normal shock in the exit plane of the nozzle. Find, after the shock, (a) the stagnation pressure, static pressure, static temperature and density, (b) the entropy change, (c) the exit velocity and (d) the mass flow rate.
>
> **Before the shock (from Example 12):** $P_{01}=1.0$ MPa, $P_1=127.8$ kPa, $T_1=444.4$ K, $\rho_1=1.002$ kg/m$^3$, Ma$_1=2$.
>
> **Shock functions at Ma$_1=2$:** Ma$_2=0.5774$, $P_{02}/P_{01}=0.7209$, $P_2/P_1=4.5000$, $T_2/T_1=1.6875$, $\rho_2/\rho_1=2.6667$.
>
> **(a)** $P_{02}=0.7209(1000)=720.9$ kPa; $P_2=4.5(127.8)=575.1$ kPa; $T_2=1.6875(444.4)=750.0$ K; $\rho_2=2.6667(1.002)=2.672$ kg/m$^3$
>
> **(b)** $s_2-s_1=c_p\ln\dfrac{T_2}{T_1}-R\ln\dfrac{P_2}{P_1}=1.005\ln(1.6875)-0.287\ln(4.5)=0.0942$ kJ/kg$\cdot$K
>
> **(c)** $V_2=\text{Ma}_2\sqrt{kRT_2}=0.5774\sqrt{1.4(287)(750.0)}=316.9$ m/s
>
> **(d)** The mass flow rate of a nozzle with a sonic throat is unaffected by a shock: $\dot m=2.86$ kg/s. **Check:** $\rho_2A_eV_2=(2.672)(33.75\times10^{-4})(316.9)=2.858$ kg/s.
>
> > [!success] Answer
> > $P_{02}=$ **721 kPa**, $P_2=$ **575 kPa**, $T_2=$ **750 K**, $\rho_2=$ **2.67 kg/m$^3$**, $s_2-s_1=$ **0.0942 kJ/kg$\cdot$K**, $V_2=$ **317 m/s**, $\dot m=$ **2.86 kg/s**. The static pressure after the shock, 575 kPa, is the back pressure $P_E$ of Example 12: a shock at the exit plane is exactly the case $P_b=P_E$.

> [!example] Worked Example 15. A shock inside a converging-diverging nozzle (board style)
> Air flows from a stagnation state of 500 kPa and 600 K through a C-D nozzle of throat area 10 cm$^2$ and exit area 20 cm$^2$. A normal shock stands at the section where the area is 1.5 times the throat area. Find the Mach numbers and pressures just before and just after the shock, and the exit Mach number, pressure and velocity. Which back-pressure range produces this flow?
>
> **Method:** isentropic up to the shock; shock relations across it; **isentropic again with a new reference area**, because the stagnation pressure has fallen. The mass flow $\dot m\propto A^*P_0$ is the same on both sides, so $A^*_2=A^*_1\,(P_{01}/P_{02})$.
>
> **Before the shock.** $A/A^*=1.5$ on the supersonic branch gives $\text{Ma}_1=1.8541$ and $P_1=P_0/(1+0.2\text{Ma}_1^2)^{3.5}=80.1$ kPa.
>
> **Across the shock.** $\text{Ma}_2=0.6048$; $P_2/P_1=3.8441$, so $P_2=307.9$ kPa; $P_{02}/P_{01}=0.7884$, so $P_{02}=394.2$ kPa.
>
> **After the shock.** The new reference area is $A^*_2=A^*_1/(P_{02}/P_{01})=10/0.7884=12.68$ cm$^2$, so $A_e/A^*_2=20/12.68=1.5767$. On the subsonic branch this gives
>
> $\text{Ma}_e=0.4042$; $P_e=P_{02}/(1+0.2\text{Ma}_e^2)^{3.5}=352.2$ kPa; $T_e=600/(1+0.2\text{Ma}_e^2)=581.0$ K
>
> $V_e=\text{Ma}_e\sqrt{1.4(287)T_e}=195.3$ m/s
>
> **Back-pressure range.** For $A_e/A_t=2$: $P_C=468.6$ kPa (Ma$_e=0.3059$ subsonic), $P_F=47.0$ kPa (Ma$_e=2.1972$ supersonic) and $P_E=256.7$ kPa. The exit pressure 352 kPa lies between $P_E$ and $P_C$, the range for a shock in the diverging section; $\dot m_{\max}=0.825$ kg/s whatever the shock position.
>
> > [!success] Answer
> > Before the shock Ma $=$ **1.85**, $P=$ **80.1 kPa**; after it Ma $=$ **0.605**, $P=$ **308 kPa**. Exit: Ma **0.404**, $P_e=$ **352 kPa**, $V_e=$ **195 m/s**.


## 7. Oblique shocks and expansion waves

Not every shock is normal. A uniform supersonic stream that meets a slender two-dimensional wedge of half-angle $\delta$ cannot know of the wedge until it reaches the nose, where it must turn through the **deflection (turning) angle** $\theta$, equal to $\delta$ when the boundary layer is ignored. The result is a straight **oblique shock** inclined at the **shock (wave) angle** $\beta$ to the oncoming flow, with $\beta>\theta$ *(Cengel p. 866)*. As for a normal shock, the Mach number falls and the pressure, temperature and density rise; unlike a normal shock, the Mach number behind an oblique shock **may still be supersonic**.

### 7.1 Normal-shock relations applied to the normal component

Split each velocity into a component normal to the shock and a component tangential to it. The tangential component does not change, $V_{1,t}=V_{2,t}$. The mass, normal momentum and energy equations then have exactly the form of the normal-shock equations written for the **normal** components, so every normal-shock relation, table and equation of Section 6 applies if Ma is replaced by the normal Mach number *(Cengel pp. 867-868)*:

$$\text{Ma}_{1,n}=\text{Ma}_1\sin\beta\qquad\text{Ma}_{2,n}=\text{Ma}_2\sin(\beta-\theta)$$

A normal shock is the special case $\beta=90$ deg. An oblique shock exists only if Ma$_{1,n}>1$ and then Ma$_{2,n}<1$. The turning angle, shock angle and Mach number are tied together by *(Cengel p. 868)*:

$$\tan\theta=\frac{2\cot\beta\left(\text{Ma}_1^2\sin^2\beta-1\right)}{\text{Ma}_1^2(k+\cos2\beta)+2}$$

![[2.6-12-oblique-shock-wedge-theta-beta.png|560]]
*Fig. 12. A wedge with its oblique shock (left) and the $\theta$-$\beta$-Ma relation for air from the equation above (right). Dots mark $\theta_{\max}$; the two squares are the weak and strong solutions of Example 17. Cengel Figs. 17-39 and 17-43, pp. 867 and 869.*

The equation is implicit in $\beta$ and is solved by iteration or read from the chart. The chart gives *(Cengel pp. 868-870)*:

- For a given Ma$_1$ and $\theta<\theta_{\max}$ there are **two** shock angles: the smaller gives a **weak** shock (the usual one; Ma$_2$ normally still supersonic) and the larger a **strong** shock (Ma$_2<1$).
- If the wedge angle exceeds $\theta_{\max}$ the shock **detaches** and becomes a curved **bow wave**; a blunt body always carries one.
- As Ma$_1\to\infty$, $\theta_{\max}\approx$ **45.6 deg** for air (Cengel: 45.6 deg).
- At $\theta=0$ the weak solution is a **Mach wave**, a vanishingly weak isentropic disturbance at the **Mach angle**
$$\mu=\sin^{-1}\frac{1}{\text{Ma}_1}$$
which does not depend on $k$. Measuring $\mu$ on a photograph of the flow gives the Mach number.

> [!tip] Quick fact
> - Oblique shock: $\text{Ma}_{1,n}=\text{Ma}_1\sin\beta$; use the **normal** shock tables with Ma$_{1,n}$; then $\text{Ma}_2=\text{Ma}_{2,n}/\sin(\beta-\theta)$.
> - Mach angle: $\sin\mu=1/\text{Ma}$; at Ma $=2$, $\mu=30$ deg; at Ma $=3$, $\mu=19.5$ deg.
> - Stagnation temperature is unchanged across an oblique shock; stagnation pressure falls.

### 7.2 Prandtl-Meyer expansion waves

If the supersonic stream is turned **away** from itself (the flow along a wall that falls away, or the upper surface of a wedge at an angle of attack), there is no shock. A fan of an infinite number of Mach waves, the **Prandtl-Meyer expansion fan**, turns the flow gradually, and the process is nearly isentropic: Ma rises, and $P$, $\rho$ and $T$ fall, as in the diverging part of a C-D nozzle *(Cengel p. 870)*. The turning angle is the difference of the Prandtl-Meyer function $\nu$ *(Cengel p. 871)*:

$$\theta=\nu(\text{Ma}_2)-\nu(\text{Ma}_1)\qquad\nu(\text{Ma})=\sqrt{\frac{k+1}{k-1}}\tan^{-1}\sqrt{\frac{k-1}{k+1}(\text{Ma}^2-1)}-\tan^{-1}\sqrt{\text{Ma}^2-1}$$

$\nu=0$ at Ma $=1$. Since $T_0$ and $P_0$ stay constant, the other properties follow from the isentropic ratios of Section 3. Solving for Ma$_2$ is implicit.

### 7.3 Worked examples

> [!example] Worked Example 16. Mach number from the Mach angle (Cengel Example 17-10, p. 873)
> The Mach lines in the free stream ahead of a model make an angle of about 19 deg with the flow direction. Estimate the Mach number.
>
> $\text{Ma}_1=\dfrac{1}{\sin\mu}=\dfrac{1}{\sin19^\circ}=3.07$
>
> > [!success] Answer
> > $\text{Ma}_1\approx$ **3.07**, independent of the gas.

> [!example] Worked Example 17. Weak and strong oblique shocks on a wedge (Cengel Example 17-11, pp. 873-874)
> Air at Ma$_1=2.0$ and 75.0 kPa strikes a two-dimensional wedge of half-angle $\delta=10$ deg. Find the two possible shock angles and, for each, the downstream Mach number and pressure.
>
> **Basis:** $k=1.4$; $\theta\approx\delta=10$ deg. Solving the $\theta$-$\beta$-Ma equation for $\theta=10$ deg gives $\beta_{\text{weak}}=39.3$ deg and $\beta_{\text{strong}}=83.7$ deg (maximum deflection at Ma $=2$ is $23.0$ deg, so a 10 deg wedge is attached).
>
> | Quantity | Weak shock | Strong shock |
> |---|---|---|
> | $\text{Ma}_{1,n}=2.0\sin\beta$ | 1.267 | 1.988 |
> | $\text{Ma}_{2,n}$ (normal-shock relation) | 0.8032 | 0.5794 |
> | $P_2=75\,\dfrac{2k\text{Ma}_{1,n}^2-k+1}{k+1}$, kPa | 128.0 | 333.3 |
> | $\text{Ma}_2=\text{Ma}_{2,n}/\sin(\beta-10^\circ)$ | 1.641 | 0.604 |
>
> > [!success] Answer
> > **Weak shock:** $\beta=$ **39.3 deg**, $P_2=$ **128 kPa**, Ma$_2=$ **1.64** (supersonic). **Strong shock:** $\beta=$ **83.7 deg**, $P_2=$ **333 kPa**, Ma$_2=$ **0.60** (subsonic). The strong shock changes pressure and Mach number far more, and the flow normally takes the weak one.

> [!example] Worked Example 18. Prandtl-Meyer expansion (Cengel Example 17-12, pp. 874-875)
> Air at Ma$_1=2.0$ and 230 kPa flows along a wall that suddenly turns away through $\delta=10$ deg. Find the downstream Mach number and pressure.
>
> $\nu(2.0)=26.38$ deg. $\nu(\text{Ma}_2)=\nu(\text{Ma}_1)+\theta=26.38+10=36.38$ deg, which gives $\text{Ma}_2=2.385$ (iteration).
>
> $P_2=P_1\left[\dfrac{1+0.2\text{Ma}_1^2}{1+0.2\text{Ma}_2^2}\right]^{3.5}=230\left[\dfrac{1.8}{1+0.2(2.385)^2}\right]^{3.5}=126.0$ kPa
>
> > [!success] Answer
> > $\text{Ma}_2=$ **2.38**, $P_2=$ **126 kPa**: the Mach number rises and the pressure falls, as in a supersonic nozzle.

> [!example] Worked Example 19. Oblique shock on a 15 deg wedge at Ma 2.5 (board style)
> Air at Ma$_1=2.5$ flows over a wedge that turns it by 15 deg. Find the weak-shock angle, the Mach number downstream, and the static pressure, static temperature and stagnation pressure ratios.
>
> Solving the $\theta$-$\beta$-Ma equation: $\beta=36.94$ deg (weak). Then
>
> $\text{Ma}_{1,n}=2.5\sin(36.94^\circ)=1.5026$
>
> From the normal-shock functions at this normal Mach number: $\text{Ma}_{2,n}=0.7002$, $P_2/P_1=2.4675$, $T_2/T_1=1.3220$, $P_{02}/P_{01}=0.9290$.
>
> $\text{Ma}_2=\dfrac{\text{Ma}_{2,n}}{\sin(\beta-\theta)}=\dfrac{0.7002}{\sin(36.94^\circ-15^\circ)}=1.874$
>
> > [!success] Answer
> > $\beta=$ **36.9 deg**, Ma$_2=$ **1.87**, $P_2/P_1=$ **2.47**, $T_2/T_1=$ **1.32**, $P_{02}/P_{01}=$ **0.929**. The maximum deflection at Ma $=2.5$ is 29.8 deg, so the 15 deg wedge carries an attached shock.

## 8. Duct flow with heat transfer and negligible friction (Rayleigh flow)

Combustion, evaporation, condensation and wall heating add or remove thermal energy from a gas stream. The simplest model is steady one-dimensional flow of an ideal gas in a **constant-area** duct with heat transfer and **negligible friction**, called **Rayleigh flow** *(Cengel pp. 875-876)*. With heat transfer $q$ per unit mass *(Cengel pp. 876-877)*:

$$\rho_1V_1=\rho_2V_2\qquad P_1+\rho_1V_1^2=P_2+\rho_2V_2^2\qquad q=h_{02}-h_{01}=c_p(T_{02}-T_{01})$$

with $s_2-s_1=c_p\ln(T_2/T_1)-R\ln(P_2/P_1)$. The stagnation temperature **changes** in Rayleigh flow: it rises with heat added and falls with heat removed. For one inlet state the locus of all attainable downstream states is the **Rayleigh line** on the $T$-$s$ plane; heating moves the state to the right and cooling to the left, for any initial Mach number *(Cengel pp. 877-878)*.

![[2.6-13-rayleigh-line-and-functions.png|560]]
*Fig. 13. The Rayleigh line for $k=1.4$ in non-dimensional form (left) and the Rayleigh flow functions against Mach number (right); computed from the relations below. Cengel Fig. 17-54 and Table A-34, pp. 877 and 881-882.*

The properties of the line *(Cengel pp. 877-878, Table 17-3)*:

| Property | Heating, subsonic | Heating, supersonic | Cooling, subsonic | Cooling, supersonic |
|---|---|---|---|---|
| Velocity $V$ | increases | decreases | decreases | increases |
| Mach number | increases (toward 1) | decreases (toward 1) | decreases | increases |
| Stagnation temperature $T_0$ | increases | increases | decreases | decreases |
| Static temperature $T$ | increases for Ma $<1/\sqrt{k}$, then **decreases** | increases | decreases for Ma $<1/\sqrt{k}$, then increases | decreases |
| Density $\rho$ | decreases | increases | increases | decreases |
| Stagnation pressure $P_0$ | decreases | decreases | increases | increases |
| Static pressure $P$ | decreases | increases | increases | decreases |
| Entropy $s$ | increases | increases | decreases | decreases |

> [!tip] Quick fact
> - **Maximum entropy is at Ma $=1$**; maximum static temperature is at Ma $=1/\sqrt{k}$ (**0.845 for air**), in subsonic flow. Heating a subsonic stream between 0.845 and 1 therefore *lowers* its temperature, in the same way that the temperature falls in the diverging part of a nozzle.
> - **Heating drives the Mach number toward 1 from either side.** The flow at Ma $=1$ is **thermally choked**: more heat does not accelerate it to supersonic speed; the sonic section moves upstream and the inlet flow falls.
> - Heating always **lowers stagnation pressure**, in subsonic and in supersonic flow; cooling raises it.
> - Heating **raises** velocity in subsonic flow and **lowers** it in supersonic flow, because $dV/V=\dfrac{dq}{c_pT}\dfrac{1}{1-\text{Ma}^2}$ *(Cengel p. 880)*.

Expressed in terms of the Mach number, with the sonic (critical) state as the reference *(Cengel pp. 881-882)*:

$$\frac{P}{P^*}=\frac{1+k}{1+k\text{Ma}^2}\qquad\frac{T}{T^*}=\left[\frac{\text{Ma}(1+k)}{1+k\text{Ma}^2}\right]^2\qquad\frac{V}{V^*}=\frac{\rho^*}{\rho}=\frac{(1+k)\text{Ma}^2}{1+k\text{Ma}^2}$$

$$\frac{T_0}{T_0^*}=\frac{(k+1)\text{Ma}^2\left[2+(k-1)\text{Ma}^2\right]}{(1+k\text{Ma}^2)^2}\qquad\frac{P_0}{P_0^*}=\frac{k+1}{1+k\text{Ma}^2}\left[\frac{2+(k-1)\text{Ma}^2}{k+1}\right]^{k/(k-1)}$$

| Ma | $P/P^*$ | $T/T^*$ | $V/V^*$ | $T_0/T_0^*$ | $P_0/P_0^*$ |
|---|---|---|---|---|---|
| 0.2 | 2.2727 | 0.2066 | 0.0909 | 0.1736 | 1.2346 |
| 0.5 | 1.7778 | 0.7901 | 0.4444 | 0.6914 | 1.1141 |
| 0.845 | 1.2002 | 1.0286 | 0.8570 | 0.9795 | 1.0116 |
| 1 | 1.0000 | 1.0000 | 1.0000 | 1.0000 | 1.0000 |
| 2 | 0.3636 | 0.5289 | 1.4545 | 0.7934 | 1.5031 |
| 3 | 0.1765 | 0.2803 | 1.5882 | 0.6540 | 3.4245 |
*Table 4. Rayleigh flow functions for air, $k=1.4$, computed from the equations above (the content of Cengel Table A-34).*

For a given inlet state the **maximum heat** that can be added without changing the inlet state is the amount that brings the exit to Ma $=1$ *(Cengel p. 882)*:

$$q_{\max}=h_0^*-h_{01}=c_p\left(T_0^*-T_{01}\right)$$

Supersonic Rayleigh flow cannot be cooled indefinitely either: as Ma $\to\infty$, $T_0/T_0^*\to1-1/k^2=0.49$ for air, so air with $T_0^*=1000$ K cannot be cooled below $T_0\approx490$ K; before that the supersonic flow is not sustainable and a normal shock forms *(Cengel p. 882)*.

### 8.1 Worked examples

> [!example] Worked Example 20. Rayleigh flow in a tubular combustor (Cengel Example 17-15, pp. 883-884)
> A combustor of 15 cm tube diameter receives air at 550 K, 480 kPa and 80 m/s. Fuel of heating value 42,000 kJ/kg burns with an air-fuel mass ratio of 40. Treating combustion as heat transfer to the air, find the temperature, pressure, velocity and Mach number at the exit.
>
> **Basis:** air, $k=1.4$, $c_p=1.005$, $R=0.287$; the added fuel mass is neglected; Rayleigh flow.
>
> **Heat added per kg of air.** $\rho_1=\dfrac{480}{0.287(550)}=3.041$ kg/m$^3$; $\dot m_a=\rho_1A_1V_1=3.041\left[\pi(0.15)^2/4\right](80)=4.299$ kg/s
>
> $\dot m_f=\dot m_a/40=0.1075$ kg/s; $\dot Q=\dot m_f\,\text{HV}=4514$ kW; $q=\dot Q/\dot m_a=1050$ kJ/kg
>
> **Inlet.** $T_{01}=550+\dfrac{80^2}{2(1.005)(1000)}=553.2$ K; $c_1=\sqrt{1.4(287)(550)}=470.1$ m/s; $\text{Ma}_1=80/470.1=0.1702$
>
> $T_{01}/T_0^*=0.1291$ (Table A-34 reads 0.1291), so $T_0^*=553.2/0.1291=4284$ K
>
> **Exit.** $T_{02}=T_{01}+q/c_p=553.2+1050/1.005=1598$ K; $T_{02}/T_0^*=0.3730$, which gives $\text{Ma}_2=0.3142$ (subsonic branch).
>
> $\dfrac{T_2}{T_1}=\dfrac{T_2/T^*}{T_1/T^*}=2.849$, so $T_2=1567$ K; $\dfrac{P_2}{P_1}=0.9142$, so $P_2=439$ kPa; $\dfrac{V_2}{V_1}=3.117$, so $V_2=249$ m/s.
>
> > [!success] Answer
> > $T_2=$ **1567 K**, $P_2=$ **439 kPa**, $V_2=$ **249 m/s**, $\text{Ma}_2=$ **0.314**. In subsonic Rayleigh flow with heating, temperature and velocity rise and pressure falls.[^cengel-ex1715]

> [!example] Worked Example 21. Combustor heating limit (board style)
> Air enters a constant-area combustor at Ma$_1=0.3$, $T_1=400$ K and $P_1=300$ kPa. Heat of 500 kJ/kg is added. Find the exit Mach number, temperature and pressure, and the maximum heat that can be added without choking.
>
> **Inlet stagnation state.** $T_{01}=400(1+0.2(0.3)^2)=407.2$ K; $T_{01}/T_0^*=0.3469$ at Ma $=0.3$, so $T_0^*=1174.0$ K.
>
> **Exit.** $T_{02}=407.2+500/1.005=904.7$ K; $T_{02}/T_0^*=0.7707$; solving $\dfrac{(k+1)\text{Ma}^2[2+(k-1)\text{Ma}^2]}{(1+k\text{Ma}^2)^2}=0.7707$ on the subsonic branch gives $\text{Ma}_2=0.5585$.
>
> $T_2=T_1\dfrac{T_2/T^*}{T_1/T^*}=851.6$ K; $P_2=P_1\dfrac{P_2/P^*}{P_1/P^*}=235.1$ kPa; $V_1=120.3$ m/s and $V_2=326.7$ m/s.
>
> The stagnation pressure falls from 319.3 kPa to 290.6 kPa.
>
> **Heating limit.** $q_{\max}=c_p(T_0^*-T_{01})=1.005(1174.0-407.2)=770.6$ kJ/kg. A heat input above this value chokes the duct and reduces the inlet flow.
>
> > [!success] Answer
> > $\text{Ma}_2=$ **0.559**, $T_2=$ **852 K**, $P_2=$ **235 kPa**, $q_{\max}=$ **771 kJ/kg**.


## 9. Steam nozzles

Most of the relations of this chapter assume an ideal gas with constant specific heats, and water vapor at moderate and high pressure is not one. Steam enthalpy depends on pressure as well as temperature, and no simple property relation exists, so the accurate analysis of a steam nozzle uses **steam tables, an $h$-$s$ diagram or a property program** and works with enthalpy differences rather than with Mach-number ratios *(Cengel p. 884)*. The ideal-gas critical-pressure ratio, however, is a good estimate over a wide range of inlet states, and the board uses this part.

### 9.1 Supersaturation and the Wilson line

As steam expands in a nozzle it may cross the saturation line into the wet region, but the residence time is so short that droplet formation lags. Condensation is **delayed**, and steam in the wet region with no liquid is **supersaturated steam**, a non-equilibrium (metastable) state *(Cengel p. 885)*.

> [!info] Wilson line
> The **Wilson line** is the locus of points on the $h$-$s$ diagram where condensation takes place regardless of the initial temperature and pressure at the nozzle entrance. It lies between the 4 and 5 percent moisture curves in the saturation region and is often approximated by the **4 percent moisture line** ($x=0.96$). Steam in a high-velocity nozzle is assumed to begin condensing when this line is crossed.
>
> *(Cengel p. 885)*

![[2.6-15-steam-nozzle-hs.png|520]]
*Fig. 14. A steam nozzle on the $h$-$s$ diagram: isentropic expansion 1 to t to 2s from 2 MPa and 400 deg C to 300 kPa, and the actual expansion to 2 for a nozzle efficiency of 93 % (Example 22). The saturated vapor line and the $x=0.96$ line are from IAPWS-95 (CoolProp). Cengel Fig. 17-61 and Fig. 17-62, pp. 884 and 886.*

### 9.2 Critical pressure ratio of steam

The ideal-gas formula $P^*/P_0=\left(\dfrac{2}{k+1}\right)^{k/(k-1)}$ is used with an equivalent specific heat ratio for steam *(Cengel p. 885)*:

| Inlet state | Equivalent exponent | $P^*/P_0$ |
|---|---|---|
| **Superheated** steam | $k=1.3$ | **0.5457, taken as 0.546** |
| **Saturated** (dry) steam | $k=1.14$ (Cengel) | 0.5764, printed as 0.576 |
| **Saturated** (dry) steam | $n=1.135$ (exponent of board books for dry saturated steam) | 0.5774, taken as **0.577** |

The ratio depends on the inlet state and on the exponent chosen, but weakly: the two saturated values differ by 0.001. **The Philippine board uses 0.546 (superheated) and 0.577 (saturated)** (see [[Steam Prime Movers (Nozzles, Turbines and Engines)]]); Cengel prints 0.546 and 0.576. For dry saturated steam at 1 MPa the throat velocity is 454.6 m/s with 0.577 and 455.3 m/s with 0.576 (IAPWS-95), a difference of 0.15 %, and the throat quality is 0.961 either way.[^satsteam] The steam is **saturated** at the nozzle inlet in the lower stages of a turbine *(Cengel p. 885)*.

![[2.6-14-critical-pressure-ratio-vs-k.png|480]]
*Fig. 15. The critical pressure ratio $(2/(k+1))^{k/(k-1)}$ against $k$, with the values used for steam, air and monatomic gases. Cengel Table 17-2, p. 851, and p. 885.*

> [!tip] Quick fact
> - **Choose the nozzle by the pressure ratio:** if $P_b/P_1>0.546$ (superheated) or $>0.577$ (saturated), a **convergent** nozzle is enough, and the exit pressure is $P_b$. If the ratio is **below** it, a **convergent-divergent** nozzle is needed to use the whole pressure drop; the **throat** pressure is $P^*=0.546P_1$ or $0.577P_1$.
> - With a convergent nozzle and $P_b<P^*$ the flow is choked: the exit pressure is $P^*$ and the remaining expansion takes place outside, in the blading or the jet.
> - The throat velocity is the **local sonic velocity** of the steam; for superheated steam from 2 MPa and 400 deg C it is 585 m/s (Example 22).

### 9.3 Nozzle calculations with enthalpy

Between two sections of an adiabatic nozzle without work the energy equation is $h_{01}=h_{02}$, so with a negligible inlet velocity *(Cengel p. 886)*:

$$V_2=\sqrt{2000\,(h_1-h_2)}=44.72\sqrt{\Delta h}\ \text{m/s}\qquad(\Delta h=h_1-h_2\text{ in kJ/kg})$$

If the inlet velocity is not negligible, $V_2=\sqrt{V_1^2+2000\,\Delta h}$ with $\Delta h$ in kJ/kg. Enthalpy drops given in kcal/kg (older problems) use $V_2=\sqrt{2(4.1868)(1000)\Delta h}=91.51\sqrt{\Delta h}$. The area at any section follows from continuity, $A=\dot mv/V$, with $v$ the specific volume of the steam at that section.

### 9.4 Nozzle efficiency and velocity coefficient

An actual nozzle is adiabatic but not reversible; friction raises the exit enthalpy above the isentropic value $h_{2s}$ and lowers the exit velocity. Cengel takes the flow as isentropic from the inlet to the throat and irreversible from the throat to the exit, and defines the **nozzle efficiency** as the ratio of the actual to the isentropic kinetic-energy change *(Cengel p. 886, with the definition of Chapter 7)*:

$$\eta_N=\frac{h_{01}-h_2}{h_{01}-h_{2s}}=\frac{V_2^2}{V_{2s}^2}$$

> [!info] Velocity coefficient
> The **velocity coefficient** $C_v$ (nozzle coefficient) of a nozzle is the ratio of the actual exit velocity to the isentropic exit velocity at the same pressures, $C_v=V_2/V_{2s}$. Because the velocity enters the kinetic energy squared,
>
> $$C_v=\sqrt{\eta_N}\qquad\eta_N=C_v^2$$
>
> A velocity coefficient of 0.95 means a nozzle efficiency of 90.25 %; a nozzle efficiency of 90 % means $C_v=0.9487$. This is the definition of the turbine texts rather than of Cengel, who works with $\eta_N$ directly (outside context).

> [!tip] Quick fact
> - **$V_{\text{actual}}=\sqrt{\eta_N}\;V_{\text{ideal}}$, not $\eta_N V_{\text{ideal}}$.** Nozzle efficiency is a ratio of kinetic energies; the velocity ratio is its square root.
> - Friction **reheats** the steam: at the same exit pressure the actual exit state ($h_2>h_{2s}$) is **drier** than the isentropic exit state.
> - Cengel takes the flow as isentropic to the throat and applies the efficiency to the whole drop to the exit; a board problem usually applies one efficiency to the total enthalpy drop.

### 9.5 Worked examples

> [!example] Worked Example 22. Steam flow through a converging-diverging nozzle (Cengel Example 17-16, pp. 885-887)
> Steam enters a C-D nozzle at 2 MPa and 400 deg C with negligible velocity and a mass flow rate of 2.5 kg/s, and exits at 300 kPa. The flow is isentropic from the inlet to the throat and the overall nozzle efficiency is 93 %. Find (a) the throat and exit areas and (b) the Mach number at the throat and at the exit.
>
> **Basis:** IAPWS-95 steam states (CoolProp); Cengel's table values are in the footnote.[^cengel-ex1716]
>
> **Inlet.** $P_{01}=P_1=2000$ kPa, $T_1=400$ deg C: $h_1=h_{01}=3248.3$ kJ/kg, $s_1=7.1292$ kJ/kg$\cdot$K.
>
> **Check for supersonic exit:** $P_2/P_{01}=300/2000=0.15<0.546$, so the flow is supersonic at the exit and sonic at the throat; $P_t=0.546(2000)=1092$ kPa.
>
> **(a) Throat.** At $P_t$ and $s_t=s_1$: $h_t=3077.2$ kJ/kg and $v_t=0.24162$ m$^3$/kg.
>
> $V_t=\sqrt{2(h_{01}-h_t)}=\sqrt{2(3248.3-3077.2)(1000)}=585.0$ m/s
>
> $A_t=\dfrac{\dot mv_t}{V_t}=\dfrac{2.5(0.24162)}{585.0}=10.33\ \text{cm}^2$
>
> **Exit.** At $P_2=300$ kPa and $s=s_1$: $h_{2s}=2782.6$ kJ/kg. With $\eta_N=0.93$:
>
> $h_2=h_{01}-\eta_N(h_{01}-h_{2s})=3248.3-0.93(3248.3-2782.6)=2815.2$ kJ/kg
>
> At 300 kPa and $h_2$: $v_2=0.67648$ m$^3$/kg, $s_2=7.2031$ kJ/kg$\cdot$K.
>
> $V_2=\sqrt{2(h_{01}-h_2)}=930.7$ m/s; $A_2=\dfrac{\dot mv_2}{V_2}=\dfrac{2.5(0.67648)}{930.7}=18.17\ \text{cm}^2$
>
> **(b) Mach numbers.** The speed of sound is found from $c=\left(\Delta P/\Delta\rho\right)_s^{1/2}$ with the specific volume at $P\pm25$ kPa on the isentrope through the state: $c_t=584.7$ m/s and $c_2=515.5$ m/s.
>
> $\text{Ma}_t=585.0/584.7=1.001$; $\text{Ma}_2=930.7/515.5=1.805$
>
> > [!success] Answer
> > $A_t=$ **10.33 cm$^2$**, $A_2=$ **18.17 cm$^2$**; $\text{Ma}_t=$ **1.00** (sonic, as expected) and $\text{Ma}_2=$ **1.81** (supersonic).

> [!example] Worked Example 23. Steam nozzle from superheated steam with nozzle efficiency (board style)
> Steam at 1.5 MPa and 350 deg C expands through a nozzle to 100 kPa at a rate of 1 kg/s. The nozzle efficiency is 92 %. Find (a) the type of nozzle and the throat pressure, (b) the throat area, (c) the ideal and actual exit velocities, the velocity coefficient and the exit steam condition, and (d) the exit area.
>
> **Basis:** IAPWS-95 properties; flow isentropic to the throat; $P^*/P_1=0.546$ for superheated steam.
>
> **(a) Type.** $P_b/P_1=100/1500=0.0667<0.546$: a **convergent-divergent** nozzle. Throat pressure $P_t=0.546(1500)=819$ kPa.
>
> **Inlet:** $h_1=3148.0$ kJ/kg, $s_1=7.1036$ kJ/kg$\cdot$K.
>
> **(b) Throat.** At $P_t$ and $s_1$: $h_t=2989.8$ kJ/kg, $v_t=0.29761$ m$^3$/kg. $V_t=\sqrt{2000(3148.0-2989.8)}=562.5$ m/s; $A_t=\dot mv_t/V_t=5.29$ cm$^2$.
>
> **(c) Exit.** At 100 kPa and $s_1$: $h_{2s}=2579.8$ kJ/kg (quality $0.958$). $V_{2s}=\sqrt{2000(3148.0-2579.8)}=1066.1$ m/s.
>
> $h_2=h_1-\eta_N(h_1-h_{2s})=2625.3$ kJ/kg; $V_2=\sqrt{2000(h_1-h_2)}=1022.5$ m/s
>
> $C_v=\sqrt{0.92}=0.9592$ and $C_vV_{2s}=1022.5$ m/s (the same value); the mistake $\eta_NV_{2s}=980.8$ m/s is 4 % low.
>
> At 100 kPa and $h_2$ the steam is wet with quality $x_2=0.978$ (against $0.958$ for the isentropic exit: friction dries the steam), $T=99.6$ deg C and $\rho_2=0.604$ kg/m$^3$.
>
> **(d) Exit area.** $A_2=\dfrac{\dot m}{\rho_2V_2}=\dfrac{1}{(0.604)(1022.5)}=16.20$ cm$^2$ (area ratio $A_2/A_t=16.2/5.29\approx3.1$).
>
> > [!success] Answer
> > C-D nozzle, $P_t=$ **819 kPa**, $A_t=$ **5.29 cm$^2$**, $V_{2s}=$ **1066 m/s**, $V_2=$ **1023 m/s**, $C_v=$ **0.959**, $x_2=$ **0.978**, $A_2=$ **16.2 cm$^2$**.

> [!example] Worked Example 24. Exit velocity from an enthalpy drop, with efficiency (board style)
> Steam expands in a nozzle with an isentropic enthalpy drop of 250 kJ/kg and a negligible inlet velocity. Find the exit velocity (a) for the ideal nozzle and (b) when the nozzle efficiency is 90 %.
>
> **(a)** $V_{2s}=\sqrt{2000\,\Delta h_s}=\sqrt{2000(250)}=707.1$ m/s
>
> **(b)** $V_2=\sqrt{\eta_N}\,V_{2s}=\sqrt{0.90}\,(707.1)=670.8$ m/s; equivalently, the actual enthalpy drop is $0.90(250)=225$ kJ/kg and $V_2=\sqrt{2000(225)}=670.8$ m/s.
>
> **The trap:** $0.90	imes707.1=636.4$ m/s is wrong, 5 % low.
>
> With an inlet velocity of 40 m/s the isentropic exit velocity becomes $\sqrt{40^2+2000(250)}=708.2$ m/s: the inlet kinetic energy adds to $h_0$.
>
> > [!success] Answer
> > (a) **707 m/s**; (b) **671 m/s**.

## 10. Where the relations return in the plant

The nozzle relations of this chapter are the thermodynamic core of several pieces of plant equipment; the plant treatment is in the notes named below.

| Equipment | Relation used | Where to go |
|---|---|---|
| Steam turbine nozzles and reaction blading | $V=\sqrt{2000\Delta h}$, nozzle efficiency, critical ratio 0.546 and 0.577 | [[Steam Prime Movers (Nozzles, Turbines and Engines)]], [[Vapor and Combined Power Cycles]] |
| Gas turbine inlet, diffuser and exhaust nozzle; jet engines | work on stagnation temperatures, isentropic nozzle and diffuser flow | [[Gas Turbine Power Plants]], [[Gas Power Cycles]] |
| Combustion chamber | Rayleigh heating at nearly constant area lowers the stagnation pressure | Section 8 above |
| Gas flow measurement by a nozzle | choked flow rate $\dot m_{\max}$ | Section 4 above |

![[2.6-16-plant-compressible-map.png|520]]
*Plant applications of compressible-flow relations across steam turbine nozzles, gas turbine diffusers and exhausts, combustors, and choked flow meters.*

## 11. Self-checks

> [!question]- 1. A converging nozzle is fed from a tank at 400 kPa and 500 K and discharges into 150 kPa. What are the exit pressure and exit velocity? Would a longer or narrower converging section raise the exit velocity?
> > [!success]- Answer
> > $P^*=0.5283(400)=211.3$ kPa $>150$ kPa, so the nozzle is **choked**: $P_e=211$ kPa (not 150) and $V_e=c^*=\sqrt{1.4(287)(500)(0.8333)}=409$ m/s. No converging passage can exceed Ma $=1$ at its exit; a narrower exit only reduces the flow, and the further expansion from 211 to 150 kPa takes place outside the nozzle.

> [!question]- 2. Air at 300 K moves at Ma $=0.6$. What does a stationary temperature probe read, and by what factor does the stagnation pressure exceed the static pressure?
> > [!success]- Answer
> > $T_0=300(1+0.2\times0.36)=321.6$ K and $P_0/P=(1.072)^{3.5}=1.2755$: the probe reads 21.6 K above the static temperature, and the stagnation pressure is 27.6 % above the static value.

> [!question]- 3. A C-D nozzle is choked and a shock stands in its diverging section. Does moving the shock downstream by lowering the back pressure change the mass flow? What changes?
> > [!success]- Answer
> > No. The mass flow is fixed by the sonic throat, $\dot m_{\max}=0.0404A_tP_0/\sqrt{T_0}$ for air. A shock further downstream occurs at a higher Mach number, so its stagnation-pressure loss is larger; the exit pressure falls toward $P_E$ and the exit Mach number rises toward the value behind a shock at the exit plane (0.577 in Example 14).

> [!question]- 4. Which properties are the same on the two sides of a normal shock, and which of the following can happen: a shock in subsonic flow, an increase of Mach number across a shock, a decrease of entropy?
> > [!success]- Answer
> > Unchanged: **mass flux $\rho V$, impulse function $P+\rho V^2$, $h_0$ and (for an ideal gas) $T_0$.** Changed: Ma falls to below 1, $P$, $T$, $\rho$ and $s$ rise, $P_0$ falls. None of the three events can happen: a shock in subsonic flow would require $s_2<s_1$, an increase in Ma would contradict Ma$_2<1$, and entropy cannot decrease in an adiabatic process.

> [!question]- 5. Supersonic air is heated in a constant-area duct without friction. What happens to its Mach number, velocity, static pressure and stagnation pressure, and what happens when the heat is increased beyond a certain amount?
> > [!success]- Answer
> > Ma falls toward 1, velocity falls, static pressure and stagnation temperature rise, stagnation pressure falls. At the heat input $q_{\max}=c_p(T_0^*-T_{01})$ the exit reaches Ma $=1$ and the flow is **thermally choked**; more heat changes the inlet state.

> [!question]- 6. A steam nozzle has a velocity coefficient of 0.95. What is its efficiency? If the isentropic enthalpy drop is 200 kJ/kg and the inlet velocity is negligible, what is the exit velocity?
> > [!success]- Answer
> > $\eta_N=C_v^2=0.9025$ (90.25 %). $V_{2s}=\sqrt{2000(200)}=632.5$ m/s and $V_2=C_vV_{2s}=0.95(632.5)=600.8$ m/s. Efficiency applied directly to the velocity (0.9025 $\times$ 632.5 = 570.8 m/s) is the usual error.

> [!question]- 7. Superheated steam is supplied at 3 MPa. For back pressures of 2.0 MPa and 1.0 MPa, which nozzle is needed, and what is the throat pressure in each case? Repeat for dry saturated steam.
> > [!success]- Answer
> > Superheated: $P^*=0.546(3)=1.638$ MPa. At 2.0 MPa ($>P^*$) a **convergent** nozzle is enough and the exit (throat) pressure is 2.0 MPa; at 1.0 MPa ($<P^*$) a **C-D** nozzle with the throat at 1.638 MPa. Saturated: $P^*=0.577(3)=1.731$ MPa; at 2.0 MPa convergent, at 1.0 MPa C-D with the throat at 1.731 MPa.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Stagnation temperature, pressure and enthalpy**

- **Spot it:** "stagnation", "total", "probe", "brought to rest", "dynamic temperature"; static values and a velocity are given, or stagnation values and a velocity.
- **3-Minute Steps:**
  1. Convert the velocity term: $V^2/(2000c_p)$ in K, or $V^2/2000$ in kJ/kg ($V$ in m/s).
  2. $T_0=T+V^2/(2000c_p)$; steam or any fluid with enthalpy: $h_0=h+V^2/2000$.
  3. $P_0=P(T_0/T)^{k/(k-1)}$ (isentropic stagnation); static from stagnation: $T=T_0-V^2/(2000c_p)$.
  4. With Mach number given: $T_0/T=1+0.2\,\text{Ma}^2$, $P_0/P=(1+0.2\,\text{Ma}^2)^{3.5}$ for air.
- **Traps and conventions:** the 1000 conversion; other gases (CO$_2$, products, helium) have their own $c_p$ and $k$; friction leaves $T_0$ unchanged and lowers $P_0$.
- **Sanity check:** the dynamic temperature of air is 5 K at 100 m/s and 45 K at 300 m/s.

**Pattern 2. Speed of sound, Mach number and flow regime**

- **Spot it:** "speed of sound", "Mach number", "subsonic", "sonic", "supersonic", flight speed in km/h or knots, a gas other than air.
- **3-Minute Steps:**
  1. $c=\sqrt{kRT}$ with $T$ in kelvin and $R$ in J/kg$\cdot$K (287 for air, 2077 for helium, 188.9 for CO$_2$).
  2. $\text{Ma}=V/c$; convert km/h by dividing by 3.6.
  3. From temperatures: $\text{Ma}=\sqrt{\dfrac{2}{k-1}\left(\dfrac{T_0}{T}-1\right)}$.
  4. Classify: $<1$ subsonic, $=1$ sonic, $>1$ supersonic.
- **Traps and conventions:** use the **local** temperature in kelvin; the transonic and hypersonic bands are conventions.
- **Sanity check:** $c$ of air is about 340 m/s at room temperature.

**Pattern 3. Nozzle exit velocity from an enthalpy drop, with efficiency**

- **Spot it:** "steam enters the nozzle", enthalpies in kJ/kg or kcal/kg, "nozzle efficiency", "velocity coefficient", "exit velocity", "horizontal, no heat loss".
- **3-Minute Steps:**
  1. $V_2=\sqrt{V_1^2+2000(h_1-h_2)}$ in m/s; with $V_1=0$, $V_2=44.72\sqrt{\Delta h}$.
  2. kcal/kg: $V_2=91.5\sqrt{\Delta h}$ (1 kcal $=4.1868$ kJ).
  3. Efficiency: $V_2=\sqrt{\eta_N}\,V_{2s}$ or use the actual enthalpy drop $\eta_N\,\Delta h_s$.
  4. Mass flow: $\dot m=AV/v$.
- **Traps and conventions:** $\sqrt\eta$ and not $\eta$ on the velocity; a problem that gives $g$ and $J=427$ kgf$\cdot$m/kcal is an older-unit version of the same equation.
- **Sanity check:** 250 kJ/kg gives about 707 m/s and 1000 kJ/kg about 1414 m/s; the velocity grows as the square root of the enthalpy drop.

**Pattern 4. Gas expansion in a nozzle to a given exit pressure (choked or not)**

- **Spot it:** "converging nozzle", "converging-diverging nozzle", air or combustion gas at a stated $P_0$ and $T_0$ (or "negligible approach velocity"), a back or exit pressure, "isentropic expansion", exit temperature or velocity or kinetic energy.
- **3-Minute Steps:**
  1. Critical test: $P^*=0.5283P_0$ for air (or $(2/(k+1))^{k/(k-1)}$).
  2. Converging nozzle: $P_e=\max(P_b,P^*)$. If $P_b<P^*$: $T_e=T^*=0.8333T_0$, $V_e=\sqrt{kRT^*}$, $\dot m=\dot m_{\max}$.
  3. C-D nozzle, or converging with $P_b\ge P^*$: $T_e=T_0(P_e/P_0)^{(k-1)/k}$, $V_e=\sqrt{2c_p(T_0-T_e)}$, KE $=c_p(T_0-T_e)$.
  4. Mass flow: $\dot m=\rho_eA_eV_e$ or $\dot m_{\max}=0.0404A^*P_0/\sqrt{T_0}$ (air, SI base units).
- **Traps and conventions:** **expanding a converging nozzle below $P^*$ gives an exit velocity that is too high**; British-unit problems need absolute temperature (deg R) and 32.17 lbm$\cdot$ft/lbf$\cdot$s$^2$; "negligible velocity" means $P_0=P$, $T_0=T$ at the inlet.
- **Sanity check:** $T_e<T_0$; $V_e$ for a converging nozzle never exceeds $c^*$; air at $T_0=400$ K chokes at 366 m/s.

**Pattern 5. Properties, areas and mass flow from a Mach number**

- **Spot it:** "Mach number at the throat is ...", "exit Mach number is 2", "find the throat/exit area", "find temperature at exit".
- **3-Minute Steps:**
  1. $T=T_0/(1+0.2\text{Ma}^2)$, $P=P_0/(1+0.2\text{Ma}^2)^{3.5}$ for air; for other gases replace 0.2 by $(k-1)/2$ and 3.5 by $k/(k-1)$.
  2. $V=\text{Ma}\sqrt{kRT}$ with the static $T$.
  3. $\dot m$ from the sonic throat: $\dot m_{\max}=A^*P_0\sqrt{k/(RT_0)}\,(2/(k+1))^{(k+1)/[2(k-1)]}$.
  4. $A/A^*=\dfrac1{\text{Ma}}\left[\dfrac{2}{k+1}(1+\tfrac{k-1}{2}\text{Ma}^2)\right]^{(k+1)/[2(k-1)]}$.
- **Traps and conventions:** $k\ne1.4$ for hot gases and steam; **one $A/A^*$ gives two Mach numbers**; $T^*$ and $P^*$ are not critical-point values.
- **Sanity check:** Ma $=2$ gives $T/T_0=0.5556$, $P/P_0=0.1278$, $A/A^*=1.6875$.

**Pattern 6. Back-pressure and flow-regime questions (definitions)**

- **Spot it:** "back pressure equal to inlet pressure", "Mach number at the throat", "increase in velocity past the throat is due to", "shock wave occurs in the", "critical properties", "Fanno line", "Wilson line".
- **3-Minute Steps:**
  1. $P_b=P_0$: **no flow**. $P_0>P_b>P_C$: subsonic throughout, venturi action. $P_b=P_C$: throat sonic.
  2. $P_C>P_b>P_E$: **normal shock in the diverging section**. $P_b=P_E$: shock at the exit. $P_b=P_F$: designed supersonic expansion.
  3. Throat of a choked nozzle: Ma $=1$, and the properties there are the **critical properties**.
  4. Velocity rises past the throat because the **density** falls faster than the area rises.
- **Traps and conventions:** **Fanno line** = constant $h_0$ and mass flux; **Rayleigh line** = constant mass flux and momentum flux; **Wilson line** = condensation line ($x\approx0.96$); a shock needs supersonic flow.
- **Sanity check:** the choked mass flow does not depend on the back pressure or the shock position.

**Pattern 7. Normal and oblique shock calculations; Rayleigh heating**

- **Spot it:** "normal shock at the exit", "shock in the diverging section", "wedge", "shock angle", "heat is added in a constant-area duct", "combustion chamber".
- **3-Minute Steps:**
  1. Normal shock from Ma$_1$: $\text{Ma}_2^2=\dfrac{0.4\text{Ma}_1^2+2}{2.8\text{Ma}_1^2-0.4}$, $P_2/P_1=\dfrac{2.8\text{Ma}_1^2-0.4}{2.4}$; $T_0$ unchanged; use $P_{02}/P_{01}$ for the stagnation pressure.
  2. Shock inside a nozzle: Ma$_1$ from $A/A^*$ at the shock (supersonic root), then $A^*_2=A^*_1P_{01}/P_{02}$ and the subsonic root at the exit area.
  3. Oblique shock: Ma$_{1,n}=\text{Ma}_1\sin\beta$, use the normal-shock values with Ma$_{1,n}$, then Ma$_2=\text{Ma}_{2,n}/\sin(\beta-\theta)$.
  4. Rayleigh heating: $q=c_p(T_{02}-T_{01})$, find $T_{02}/T_0^*$ and Ma$_2$; heat limit $q_{\max}=c_p(T_0^*-T_{01})$.
- **Traps and conventions:** Ma$_2$ behind a normal shock is always below 1; **stagnation pressure falls** across a shock and with heating; for a normal shock $P$, $T$, $\rho$ rise but $T_0$ stays the same; weak shock is the default for a wedge.
- **Sanity check:** at Ma$_1=2$: Ma$_2=0.577$, $P_2/P_1=4.5$, $T_2/T_1=1.6875$, $P_{02}/P_{01}=0.721$.

**Pattern 8. Steam nozzle: critical pressure, throat and exit areas**

- **Spot it:** "steam nozzle", "dry and saturated", "pressure at the throat is $x\,P_1$", "convergent or convergent-divergent", "quality at the throat", "specific volume at the exit", "diameter at the throat".
- **3-Minute Steps:**
  1. Critical ratio: **0.546 superheated**, **0.577 saturated** (the board value; Cengel prints 0.576).
  2. Throat: $P_t=(0.546\text{ or }0.577)P_1$; $h_t$ and $v_t$ at $s_t=s_1$ from the steam table or Mollier chart.
  3. Velocities: $V=\sqrt{2000(h_1-h)}$; $A=\dot mv/V$; diameter $d=\sqrt{4A/\pi}$.
  4. Nozzle efficiency: replace $h_{2s}$ by $h_2=h_1-\eta_N(h_1-h_{2s})$ and read $v_2$ at $P_2$ and $h_2$.
- **Traps and conventions:** older (Keenan-Keyes) steam tables and IAPWS-95 values differ slightly, so use the table the problem names; quality $x=(s-s_f)/s_{fg}$ at the **isentropic** state; units kg/hr to kg/s; mmHg absolute to kPa (1 mmHg $=0.1333$ kPa).
- **Sanity check:** the exit area is larger than the throat area and the exit steam is wetter than the inlet when the inlet is saturated.

## Appendix A. Formula sheet

**Stagnation, sound and Mach**

| Quantity | Relation |
|---|---|
| Stagnation enthalpy | $h_0=h+V^2/2$ ($V$ in m/s: $h_0=h+V^2/2000$ kJ/kg) |
| Stagnation temperature | $T_0=T+V^2/2c_p$ (kJ/kg$\cdot$K: $V^2/2000c_p$) |
| Stagnation pressure, density | $P_0/P=(T_0/T)^{k/(k-1)}$, $\rho_0/\rho=(T_0/T)^{1/(k-1)}$ |
| Speed of sound | $c=\sqrt{kRT}$; $c^2=(\partial P/\partial\rho)_s$ |
| Mach number | $\text{Ma}=V/c$ |
| Mach angle | $\mu=\sin^{-1}(1/\text{Ma})$ |

**Isentropic flow of an ideal gas**

| Quantity | Relation |
|---|---|
| Area-velocity | $dA/A=-(dV/V)(1-\text{Ma}^2)$ |
| Static to stagnation | $T_0/T=1+\tfrac{k-1}{2}\text{Ma}^2$; $P_0/P=[\ ]^{k/(k-1)}$; $\rho_0/\rho=[\ ]^{1/(k-1)}$ |
| Critical ratios | $T^*/T_0=2/(k+1)$; $P^*/P_0=(2/(k+1))^{k/(k-1)}$; $\rho^*/\rho_0=(2/(k+1))^{1/(k-1)}$ |
| Air, $k=1.4$ | 0.8333; 0.5283; 0.6339 |
| Mass flow | $\dot m=AMaP_0\sqrt{k/RT_0}/[1+\tfrac{k-1}{2}\text{Ma}^2]^{(k+1)/2(k-1)}$ |
| Maximum (choked) flow | $\dot m_{\max}=A^*P_0\sqrt{k/RT_0}\,(2/(k+1))^{(k+1)/2(k-1)}$; air: $0.0404A^*P_0/\sqrt{T_0}$ |
| Area ratio | $A/A^*=\dfrac1{\text{Ma}}\left[\dfrac2{k+1}\left(1+\tfrac{k-1}2\text{Ma}^2\right)\right]^{(k+1)/2(k-1)}$ |
| $\text{Ma}^*$ | $V/c^*=\text{Ma}\sqrt{(k+1)/[2+(k-1)\text{Ma}^2]}$ |

**Normal and oblique shocks**

| Quantity | Relation |
|---|---|
| Conservation | $\rho_1V_1=\rho_2V_2$; $h_{01}=h_{02}$; $P_1+\rho_1V_1^2=P_2+\rho_2V_2^2$ |
| Downstream Mach | $\text{Ma}_2^2=\dfrac{(k-1)\text{Ma}_1^2+2}{2k\text{Ma}_1^2-(k-1)}$ |
| Pressure ratio | $P_2/P_1=\dfrac{2k\text{Ma}_1^2-k+1}{k+1}=\dfrac{1+k\text{Ma}_1^2}{1+k\text{Ma}_2^2}$ |
| Temperature, density | $T_2/T_1=\dfrac{2+\text{Ma}_1^2(k-1)}{2+\text{Ma}_2^2(k-1)}$; $\rho_2/\rho_1=\dfrac{(k+1)\text{Ma}_1^2}{2+(k-1)\text{Ma}_1^2}$ |
| Entropy rise | $s_2-s_1=c_p\ln(T_2/T_1)-R\ln(P_2/P_1)>0$ |
| Oblique | $\text{Ma}_{1,n}=\text{Ma}_1\sin\beta$; $\text{Ma}_{2,n}=\text{Ma}_2\sin(\beta-\theta)$; $\tan\theta=\dfrac{2\cot\beta(\text{Ma}_1^2\sin^2\beta-1)}{\text{Ma}_1^2(k+\cos2\beta)+2}$ |
| Prandtl-Meyer | $\theta=\nu(\text{Ma}_2)-\nu(\text{Ma}_1)$; $\nu=\sqrt{\tfrac{k+1}{k-1}}\tan^{-1}\sqrt{\tfrac{k-1}{k+1}(\text{Ma}^2-1)}-\tan^{-1}\sqrt{\text{Ma}^2-1}$ |

**Rayleigh flow (constant area, no friction)**

| Quantity | Relation |
|---|---|
| Heat | $q=c_p(T_{02}-T_{01})$; $q_{\max}=c_p(T_0^*-T_{01})$ |
| $P/P^*$ | $(1+k)/(1+k\text{Ma}^2)$ |
| $T/T^*$ | $[\text{Ma}(1+k)/(1+k\text{Ma}^2)]^2$ |
| $V/V^*=\rho^*/\rho$ | $(1+k)\text{Ma}^2/(1+k\text{Ma}^2)$ |
| $T_0/T_0^*$ | $(k+1)\text{Ma}^2[2+(k-1)\text{Ma}^2]/(1+k\text{Ma}^2)^2$ |
| $P_0/P_0^*$ | $\dfrac{k+1}{1+k\text{Ma}^2}\left[\dfrac{2+(k-1)\text{Ma}^2}{k+1}\right]^{k/(k-1)}$ |
| Maximum $T$ at | Ma $=1/\sqrt{k}$ (0.845 for air) |

**Steam nozzles**

| Quantity | Relation |
|---|---|
| Critical pressure ratio | 0.546 superheated ($k=1.3$); 0.577 saturated (board), 0.576 (Cengel, $k=1.14$) |
| Exit velocity | $V_2=\sqrt{V_1^2+2000(h_1-h_2)}$; $V_2=44.72\sqrt{\Delta h}$ (kJ/kg), $91.5\sqrt{\Delta h}$ (kcal/kg) |
| Nozzle efficiency | $\eta_N=(h_{01}-h_2)/(h_{01}-h_{2s})$ |
| Velocity coefficient | $C_v=V_2/V_{2s}=\sqrt{\eta_N}$ |
| Area | $A=\dot mv/V$ |
| Wilson line | $x\approx0.96$ (4 % moisture) |

## Appendix B. Board traps

1. **Converging nozzle: the exit pressure is the larger of $P_b$ and $P^*$.** Expanding to a back pressure below $P^*$ overstates the velocity (by 55 % in Example 11).
2. **Choked flow does not depend on the back pressure.** It depends on $P_0$, $T_0$ and the throat area; lowering $P_b$ below $P^*$ changes nothing inside the nozzle.
3. **Choked is not supersonic.** A C-D nozzle is choked from $P_C$ downward, but the exit is subsonic (with a shock inside) until $P_b\le P_E$. $P_C$ is far above $0.5283P_0$.
4. **One $A/A^*$, two Mach numbers.** The converging side is subsonic; the diverging side is supersonic only when the throat is sonic and $P_b\le P_E$.
5. **Unit factor of 1000.** $V^2/(2000c_p)$ in K with $c_p$ in kJ/kg$\cdot$K; $\sqrt{kRT\times1000}$ with $R$ in kJ/kg$\cdot$K; $\sqrt{1000}$ in the choked-flow formula with $P_0$ in kPa.
6. **Static against stagnation.** A probe reads $T_0$; a problem that gives "entrance temperature" and a velocity wants $T_0=T+V^2/2000c_p$. $T_0$ stays constant with friction, while $P_0$ falls.
7. **Other gases.** $k=1.3$ (steam), 1.33 (combustion products), 1.289 (CO$_2$), 1.667 (helium); $R$ = 287 (air), 2077 (helium), 188.9 (CO$_2$) J/kg$\cdot$K. Using 1.4 for them gives wrong ratios and areas.
8. **A shock never raises $P_0$ or lowers $s$.** Stagnation pressure falls, $T_0$ is unchanged, the downstream Mach number is below 1, and the mass flow of the nozzle is unchanged by it. After the shock, use the new $A^*=A^*_1P_{01}/P_{02}$.
9. **Oblique shocks use $\text{Ma}_1\sin\beta$** in the normal-shock tables, not $\text{Ma}_1$. Two shock angles exist (weak, strong); the weak one is the default, and Ma$_2$ behind it is usually supersonic.
10. **Mach angle does not depend on $k$.** $\sin\mu=1/\text{Ma}$.
11. **Rayleigh flow changes $T_0$**; isentropic flow and a shock leave it constant. Heating drives Ma toward 1 from both sides, lowers $P_0$ always, and the static temperature falls when heating subsonic flow between Ma $=1/\sqrt{k}$ and 1.
12. **Fanno and Rayleigh lines.** Fanno: constant $h_0$ and $\rho V$. Rayleigh: constant $\rho V$ and $P+\rho V^2$. Both peak in entropy at Ma $=1$.
13. **Velocity coefficient against nozzle efficiency.** $V_{\text{actual}}=\sqrt{\eta_N}V_{\text{ideal}}$. Check whether a stated efficiency is on enthalpy drop or on velocity ("nozzle coefficient" and "velocity coefficient" are the same ratio of velocities).
14. **Critical pressure ratio of saturated steam: 0.577 in the board books, 0.576 in Cengel** (exponents 1.135 and 1.14); superheated 0.546 in both. The ratio is an approximation for steam and does not change the answers beyond a table-reading error.[^satsteam]
15. **Steam table basis.** The older Keenan-Keyes tables of board books and the IAPWS-95 values of Cengel and CoolProp differ slightly; the velocity from $\sqrt{2000\Delta h}$ changes by well under 1 % (Example 22 shows 0.1 %), so choose the answer closest to the table the problem names.

## Appendix C. Source index

**Cengel and Boles, *Thermodynamics: An Engineering Approach*, 8th edition (2015), Chapter 17** (printed page = PDF page minus 27)

| Pages | Content | Section |
|---|---|---|
| 839-840 | Chapter opener, objectives | Overview |
| 840-843 | 17-1 Stagnation properties; Fig. 17-3; Example 17-1 | 1, Example 1 |
| 843-845 | 17-2 Speed of sound and Mach number; Example 17-2 | 2, Example 4 |
| 845-847 | 17-3 One-dimensional isentropic flow; Example 17-3, Table 17-1 | 3.4, Example 7 |
| 847-851 | Area-velocity relation; static-to-stagnation ratios; critical ratios; Table 17-2; Example 17-4 | 3.1 to 3.3, Example 8 |
| 851-856 | 17-4 Converging nozzles: back pressure, mass flow, $A/A^*$, $\text{Ma}^*$; Examples 17-5 and 17-6 | 4, Examples 9 and 10 |
| 856-860 | Converging-diverging nozzles, regimes A to G; Example 17-7 | 5, Example 12 |
| 860-866 | 17-5 Normal shocks, Fanno and Rayleigh lines; Examples 17-8 (proof, cited) and 17-9 | 6, Example 14 |
| 866-872 | Oblique shocks, Mach angle, Prandtl-Meyer expansion | 7.1, 7.2 |
| 873-875 | Examples 17-10, 17-11, 17-12 | 7.3, Examples 16 to 18 |
| 875-884 | 17-6 Rayleigh flow; Examples 17-13 and 17-14 (proofs, cited); Example 17-15 | 8, Example 20 |
| 884-887 | 17-7 Steam nozzles; Wilson line; Example 17-16 | 9, Example 22 |
| 887-888 | Summary | not used (repeats the sections above) |
| 888-889 | References; end-of-chapter problems 17-1 to 17-19 | not used (problem lists; the recurring types are in the Solving Guide) |

Tables A-32, A-33 and A-34 are appendix tables outside the chapter text; the tables of this pack are computed from their defining equations. The board value 0.577 for saturated steam is from [[Steam Prime Movers (Nozzles, Turbines and Engines)]]. No other source is used.

[^satsteam]: Cengel takes $k=1.14$ for dry saturated steam (p. 885), which gives $(2/2.14)^{1.14/0.14}=0.5764$, printed as 0.576. The board books, and [[Steam Prime Movers (Nozzles, Turbines and Engines)]], use the exponent $n=1.135$ and 0.577; superheated steam, $k=1.3$, gives 0.5457, taken as 0.546 in both. Textbook physics prevails in the text (the ratio is an approximation that depends on the inlet state), and the board value 0.577 is stated beside it in Section 9.2, in Pattern 8 of the Solving Guide and in Appendix B. *(Cengel p. 885)*

[^cengel-ex173]: Cengel prints $V=164.5$ m/s at 1200 kPa from a temperature rounded to 457 K ($\sqrt{2(0.846)(473-457)(1000)}=164.5$). With the unrounded 456.9 K the velocity is 164.9 m/s, the area 13.09 cm$^2$ and Ma 0.494 against the printed 0.493; the other rows agree to the digits shown. *(Cengel pp. 846-847)*

[^cengel-ex175]: Cengel prints 6.77 kg/s for part (a), from table values $\text{Ma}_t=0.778$ and $T_t/T_0=0.892$ rounded to three digits. The exact evaluation gives 6.785 kg/s. Part (b), 7.10 kg/s, agrees (7.106). *(Cengel p. 855)*

[^cengel-ex1715]: Cengel prints $T_2=1570$ K, a three-figure rounding of $2.848\times550=1566$ K; the exact relations give $T_2/T_1=2.849$ and $T_2=1567$ K. The pressure (439 kPa) and velocity (249 m/s) agree. *(Cengel p. 884)*

[^cengel-ex1716]: Cengel's printed steam values for Example 17-16, from his tables, against IAPWS-95: $h_t=3076.8$ (3077.2), $V_t=585.8$ (585.0) m/s, $A_t=10.33$ (10.32) cm$^2$, $h_{2s}=2783.6$ (2782.6), $h_2=2816.1$ (2815.2), $V_2=929.8$ (930.7) m/s, $A_2=18.21$ (18.17) cm$^2$, Ma$_t=1.002$ (1.0005) and Ma$_2=1.804$ (1.805). The differences are table and interpolation error, all below 0.2 %. The text uses the IAPWS-95 values. *(Cengel pp. 885-887)*
