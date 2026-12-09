---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: DC and AC Machinery
topic: "DC & AC machinery"
subtopic:
  - "DC machines"
  - "Transformers"
  - "AC machines"
  - "Motor operation & control"
  - "Motor application & performance"
concepts:
  - electromechanical energy conversion, field energy, co-energy and air-gap dominance
  - DC machine construction, pole pitch, lap vs. wave windings, commutator and brushes
  - DC generators (separately excited, shunt, series, compound), armature reaction, voltage regulation and efficiency
  - DC motors, back EMF, torque-speed characteristics, starting, speed control, electric braking and voltage variation
  - single-phase and three-phase transformers, ideal ratios, equivalent circuit, OC/SC tests, regulation and efficiency
  - three-phase induction motors, rotating magnetic field, synchronous speed, slip, power stages, torque-speed curve and NEMA classes
  - induction motor starting methods, VFD constant V/f speed control and single-phase motor types
  - synchronous generators (alternators), winding factors, phasor diagrams, voltage regulation and parallel synchronizing
  - synchronous motors, damper windings, V-curves and power factor correction
  - motor and generator nameplate conventions, mechanical drive transmission, plant efficiency chains and dynamometers
sources:
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. II: AC & DC Machines (23rd ed.), Ch. 25-38"
status: unread
board-subject: MESL
tags:
  - dc-and-ac-machinery
  - electrical-machines
  - reading-pack
semester: 3rd Year - 1st Semester
needs:
  - "[[Electrical fundamentals & circuits]]"
  - "[[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]"
---

# DC & AC machinery

> [!abstract] Overview
> - **Section 1** builds electromechanical energy conversion from magnetic field energy and co-energy, explains why the air gap stores most of the coupling energy, and details DC machine construction including pole pitch, lap and wave windings, commutators, and brushes (Worked Example 1).
> - **Section 2** develops DC generator excitation circuits (separately excited, shunt, series, and compound), armature reaction, commutation, magnetization curves, voltage regulation, and power-stage efficiency (Worked Example 2).
> - **Section 3** covers DC motor back EMF, developed and shaft torque, torque-speed curves for shunt, series, and compound motors, supply-voltage dip effects, starting, speed control, and electric braking (Worked Example 3).
> - **Section 4** treats single-phase and three-phase transformers: EMF and turns-ratio equations, practical equivalent circuits, open-circuit and short-circuit tests, voltage regulation, maximum and all-day efficiency, autotransformers, instrument transformers, and three-phase connections (Worked Example 4).
> - **Section 5** develops three-phase induction motors: rotating magnetic fields, synchronous speed, slip, rotor frequency, power stages, torque-speed characteristics, NEMA design classes, starting methods, variable-frequency drives, and single-phase motors (Worked Example 5).
> - **Section 6** covers synchronous generators (alternators) and synchronous motors: salient-pole vs. cylindrical rotors, pitch and distribution factors, synchronous impedance, phasor diagrams, voltage regulation, synchronizing conditions, V-curves, and synchronous condensers (Worked Example 6).
> - **Section 7** ties electrical machines to mechanical plant hardware: motor and generator nameplate conventions, shaft torque and speed-ratio drives, engine-generator efficiency chains, electrical work, and absorption dynamometers (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** B.L. Theraja & A.K. Theraja, *A Textbook of Electrical Technology, Volume II: AC & DC Machines* (S. Chand, 23rd ed.), cited by chapter and book page as *(Theraja Ch. n, p. x)*.

**How to read this pack.** Section 1 connects magnetic circuits and rotational mechanics into one electromechanical framework. Sections 2 and 3 cover DC machines. Section 4 covers stationary transformers, which supply the equivalent-circuit language reused for AC induction motors in Section 5 and synchronous machines in Section 6. Section 7 translates electrical ratings into mechanical shaft torque, belt or gear drives, and plant fuel heat rates. Work through the seven examples in order, because later power-flow and torque calculations reuse the relations established earlier.

**Assumed background.** Magnetic flux $\Phi$, flux density $B$, reluctance, Faraday's law, phasors, AC power triangles, and three-phase $Y$/$\Delta$ circuits from [[Electrical fundamentals & circuits]]; angular velocity $\omega = 2\pi N / 60$, shaft torque $T$, tangential velocity $v = \pi D N$, and rotational power $P = T\omega$ from [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]. Utility lines, substations, and distribution feeders continue in [[Power transmission & distribution]], and solid-state power converters continue in [[Actuators, power electronics & drives]].

## 1. Electromechanical energy conversion and machine construction

### 1.1 Magnetic coupling and air-gap energy

Every rotating electrical machine consists of a stationary outer iron cylinder (the **stator**), a rotating inner iron cylinder mounted on a steel shaft (the **rotor**), and a narrow radial clearance between them (the **air gap**). Current in the windings establishes magnetic poles on the stator and rotor, and the magnetic field crossing the air gap couples the electrical terminals to the mechanical shaft *(Theraja Ch. 25, pp. 867-868)*. Without the air gap the rotor could not spin; without the ferromagnetic cores the windings would need impractically large currents to establish useful flux density.

A motor absorbs electrical energy at its terminals and delivers mechanical work at its shaft, whereas a generator absorbs mechanical work from a prime mover (such as a steam turbine, hydro turbine, or diesel engine) and delivers electrical energy at its terminals. Separating copper heating ($I^2 R$), core hysteresis and eddy-current losses, and bearing friction plus windage from the lossless coupling field yields the differential energy balance *(Theraja Ch. 25, p. 868)*:

$$dW_{\text{elec}} = dW_{\text{mech}} + dW_{\text{fld}}$$

For a linear magnetic circuit with flux linkage $\lambda = N\Phi$ and magnetomotive force $\mathcal{F} = N i$ (from [[Electrical fundamentals & circuits]]), the stored **field energy** $W_{\text{fld}}$ and **co-energy** $W'_{\text{fld}}$ are equal at any operating point *(Theraja Ch. 25, pp. 869-870)*:

$$W_{\text{fld}} = W'_{\text{fld}} = \frac{1}{2} L i^2 = \frac{1}{2} \mathcal{F}\Phi$$

When a movable iron member translates by $dx$ or a rotor turns by $d\theta$, the electromagnetic force or developed torque equals the spatial rate of change of field energy (at constant flux linkage) or co-energy (at constant current) *(Theraja Ch. 25, pp. 872-874)*:

$$F = -\left.\frac{\partial W_{\text{fld}}}{\partial x}\right|_{\lambda} = +\left.\frac{\partial W'_{\text{fld}}}{\partial x}\right|_{i}, \qquad T = -\left.\frac{\partial W_{\text{fld}}}{\partial \theta}\right|_{\lambda} = +\left.\frac{\partial W'_{\text{fld}}}{\partial \theta}\right|_{i}$$

Because magnetic energy density is $u = \frac{B^2}{2\mu} = \frac{B^2}{2\mu_0 \mu_r}$ and electrical silicon steel has $\mu_r \approx 1000$ to $5000$ while air has $\mu_r = 1$, a tiny air gap stores roughly $1000$ times more energy per unit volume than the surrounding iron at the same flux density $B$. Most of the electromechanical energy conversion therefore takes place in the air gap *(Theraja Ch. 25, pp. 876-877)*.

> [!tip] Quick fact
> In a rotating electrical machine with flux density $B$, the magnetic energy density in the air gap ($B^2 / 2\mu_0$) exceeds that in silicon-steel iron ($B^2 / 2\mu_0\mu_r$) by a factor of $\mu_r$. Even though the iron core occupies far more volume than the air gap, the air gap stores the majority of the coupling field energy. *(Theraja Ch. 25, p. 877)*

### 1.2 DC machine construction and generated EMF

A practical DC machine places its stationary field poles on the inside of a cast-steel or rolled-steel **yoke** (outer frame), which provides both mechanical support and the return path for main pole flux. The rotating **armature core** is built from thin, insulated silicon-steel laminations ($0.4$ to $0.5\text{ mm}$ thick) keyed to the shaft to limit eddy-current heating as the core rotates through alternating north and south poles. Copper armature coils sit in axial slots around the core periphery and terminate on the **commutator**, a cylindrical ring of wedge-shaped **hard-drawn copper segments** insulated from one another by thin **mica** sheets. Stationary **carbon (or electrographite) brushes** press against the spinning commutator under spring tension to collect or inject DC current *(Theraja Ch. 26, pp. 888-894)*.

> [!info] Pole pitch
> **Pole pitch** is the peripheral space on the stator or armature allocated to one magnetic pole, measured as the total armature periphery (or total number of armature slots or conductors $Z$) divided by the number of poles $P$.
>
> One pole pitch always spans $180^\circ$ electrical, regardless of the total pole count.
>
> Formula: $Y_p = \dfrac{Z}{P}$ (in conductors per pole) or $\dfrac{S}{P}$ (in slots per pole)
>
> *(Theraja Ch. 26, p. 897)*

> [!tip] Quick fact
> **Commutator segments** are made of hard-drawn **copper** insulated by **mica**. **Commutator brushes** are made of **carbon** (self-lubricating, high contact resistance that aids sparkless commutation, and softer than copper so the brush wears instead of the commutator). When soldering electrical connections or commutator riser leads, use non-corrosive rosin or stearin flux and **avoid acid fluxes**, which corrode copper joints. *(Theraja Ch. 26, pp. 893-894)*

Armature coils connect to the commutator in one of two standard closed-winding patterns *(Theraja Ch. 26, pp. 899-907)*:

| Winding type | Parallel paths $A$ | Voltage & current capability | Typical application |
|---|---|---|---|
| **Simplex lap winding** | $A = P$ | Low voltage, high current | Heavy-current plating, welding, low-voltage generators |
| **Simplex wave winding** | $A = 2$ (independent of $P$) | High voltage, low current | Standard $220\text{ V}$ to $600\text{ V}$ small and medium DC machines |

As the armature rotates at $N\text{ rpm}$, each conductor cuts a total flux of $P\Phi$ webers per revolution ($N/60\text{ rev/s}$). By Faraday's law, the average EMF induced in one conductor is $e_{\text{cond}} = P\Phi N / 60$. Because $Z/A$ conductors sit in series along each parallel path, the total generated EMF across the brushes is *(Theraja Ch. 26, p. 910)*:

$$E_g = \frac{P \Phi Z N}{60 A} = K_a \Phi \omega$$

where $P$ is the number of poles, $\Phi$ is the useful flux per pole ($\text{Wb}$), $Z$ is the total number of armature conductors, $N$ is the shaft speed ($\text{rpm}$), $A$ is the number of parallel armature paths, $\omega = 2\pi N / 60$ ($\text{rad/s}$), and $K_a = P Z / (2\pi A)$ is the dimensionless machine constant.

![[mach-01-dc-construction-and-emf.webp|480]]
*Figure 1.1: (a) Cross-section of a 4-pole DC machine identifying the yoke, salient field poles, air gap, laminated armature core, copper commutator, and carbon brushes; (b) comparison of magnetic field energy stored in the air gap versus the stator and rotor iron cores for Worked Example 1c. (Theraja Ch. 25, p. 877; Ch. 26, p. 889)*

> [!example] Worked Example 1. DC armature generated EMF and air-gap stored energy
> **Problem.** (a) A 4-pole DC generator has $Z = 600$ armature conductors, a useful flux per pole of $\Phi = 25\text{ mWb}$, and rotates at $N = 1200\text{ rpm}$. Calculate the generated EMF $E_g$ if the armature is (i) simplex lap-wound and (ii) simplex wave-wound. (b) In a rotary machine with air-gap volume $V_{\text{gap}} = 6.3\text{ cm}^3$ and combined stator-plus-rotor core volume $V_{\text{core}} = 1250\text{ cm}^3$ ($\mu_r = 1000$), both carrying uniform flux density $B = 1.20\text{ T}$, compute the field energy stored in the air gap and in the iron cores *(adapted from Theraja Ch. 25 Ex. 25.1, pp. 876-877; Ch. 26, p. 910)*.
>
> **Basis.** Simplex windings ($A = P$ for lap, $A = 2$ for wave); linear magnetic medium with $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$.
>
> **Step 1. Generated EMF for simplex lap winding ($A = P = 4$).**
> $$E_{g,\text{lap}} = \frac{P \Phi Z N}{60 A}$$
> $$E_{g,\text{lap}} = \frac{(4)(0.025\text{ Wb})(600)(1200\text{ rpm})}{(60)(4)} = 300.00\text{ V}$$
>
> **Step 2. Generated EMF for simplex wave winding ($A = 2$).**
> $$E_{g,\text{wave}} = \frac{(4)(0.025\text{ Wb})(600)(1200\text{ rpm})}{(60)(2)} = 600.00\text{ V}$$
>
> **Step 3. Energy density and stored energy in the air gap.**
> $$u_{\text{gap}} = \frac{B^2}{2\mu_0} = \frac{(1.20\text{ T})^2}{2(4\pi \times 10^{-7}\text{ H/m})} = 572,957.8\text{ J/m}^3$$
> $$W_{\text{gap}} = u_{\text{gap}} V_{\text{gap}} = (572,957.8\text{ J/m}^3)(6.3 \times 10^{-6}\text{ m}^3) = 3.610\text{ J}$$
>
> **Step 4. Energy density and stored energy in the iron cores.**
> $$u_{\text{core}} = \frac{u_{\text{gap}}}{\mu_r} = \frac{572,957.8\text{ J/m}^3}{1000} = 572.96\text{ J/m}^3$$
> $$W_{\text{core}} = u_{\text{core}} V_{\text{core}} = (572.96\text{ J/m}^3)(1250 \times 10^{-6}\text{ m}^3) = 0.716\text{ J}$$
> $$\frac{W_{\text{gap}}}{W_{\text{core}}} = \frac{3.610\text{ J}}{0.716\text{ J}} = 5.04$$
>
> > [!success] Answer
> > (a) $E_{g,\text{lap}} = 300.0\text{ V}$, $E_{g,\text{wave}} = 600.0\text{ V}$. (b) $W_{\text{gap}} = 3.61\text{ J}$ and $W_{\text{core}} = 0.72\text{ J}$ (the air gap stores $5.04$ times as much energy as the iron cores despite having $1/198$ of their volume).

## 2. Direct current (DC) generators

### 2.1 Excitation circuits and voltage build-up

A DC generator converts mechanical power at its shaft into DC electrical power at its terminals. The alternating EMF induced inside each rotating armature coil is mechanically rectified into unidirectional terminal voltage by the commutator. Generators are classified by how their field windings receive DC excitation current *(Theraja Ch. 26, pp. 911-913)*:

- **Separately excited:** field winding powered by an independent external DC source; $I_a = I_L$ and $E_g = V + I_a R_a + V_{\text{brush}}$.
- **Shunt-wound:** high-resistance, many-turn field winding ($R_{sh}$) connected in parallel with the armature; $I_{sh} = V / R_{sh}$, $I_a = I_L + I_{sh}$, and $E_g = V + I_a R_a + V_{\text{brush}}$.
- **Series-wound:** low-resistance, heavy-wire field winding ($R_{se}$) connected in series with the armature and load; $I_a = I_{se} = I_L$ and $E_g = V + I_a (R_a + R_{se}) + V_{\text{brush}}$.
- **Compound-wound:** combines both shunt and series field windings. In a **short-shunt** connection the shunt field bridges only the armature ($V_{sh} = V + I_L R_{se}$); in a **long-shunt** connection the shunt field bridges both the armature and the series field ($V_{sh} = V$). When the series field magnetomotive force aids the shunt field, the generator is **cumulatively compounded** (flat-, under-, or over-compounded); when it opposes the shunt field, it is **differentially compounded** (used where current limiting is desired, such as arc welding) *(Theraja Ch. 28, pp. 975-977)*.

> [!info] Voltage build-up in a self-excited shunt generator
> A self-excited DC shunt generator builds up terminal voltage from rest only when four conditions hold simultaneously: (1) **residual magnetism** exists in the field poles, (2) the shunt field is connected with the correct polarity so its current reinforces the residual flux, (3) the total shunt-field circuit resistance lies below the **critical field resistance** $R_c$ (the tangent slope to the linear part of the open-circuit magnetization curve), and (4) the shaft speed exceeds the **critical speed** $N_c$ *(Theraja Ch. 28, pp. 970-972)*.

> [!tip] Quick fact
> The **voltage regulation** of any generator or transformer measures the fractional rise in terminal voltage when full load is removed at constant speed and excitation: $\text{VR} = \dfrac{V_{NL} - V_{FL}}{V_{FL}} \times 100\%$. A flat-compounded DC generator has $\text{VR} \approx 0\%$; an over-compounded generator has negative regulation ($V_{FL} > V_{NL}$) to offset feeder line drops. *(Theraja Ch. 28, p. 976)*

### 2.2 Armature reaction and efficiency

When load current flows through the armature conductors, the armature itself creates a magnetic field perpendicular to the main pole field. This **armature reaction** has two physical consequences *(Theraja Ch. 27, pp. 938-941)*:
1. **Cross-magnetization** distorts the main flux distribution, shifting the magnetic neutral axis (MNA) forward in the direction of rotation for a generator (and backward for a motor).
2. **Demagnetization** weakens the net useful flux per pole because the crowded trailing pole tips saturate magnetically.

As each coil passes under a brush, its current must reverse from $+I_c$ to $-I_c$ in a few milliseconds (**commutation**). Coil self-inductance produces a reactance voltage $L \, di/dt$ that opposes this reversal and causes brush sparking. Practical medium and large DC machines counter both effects using narrow **interpoles (commutating poles)** midway between main poles and **compensating windings** embedded in the main pole faces, both wired in series with the armature so their counter-MMF scales automatically with load current *(Theraja Ch. 27, pp. 945-952)*.

The power flow of a DC generator moves through three stages *(Theraja Ch. 26, pp. 918-920)*:

$$P_{\text{in}} \xrightarrow{-\,P_{\text{rot}}\;(\text{core + F\&W})} P_{\text{dev}} = E_g I_a \xrightarrow{-\,P_{\text{cu}}\;-\,P_{\text{brush}}} P_{\text{out}} = V I_L$$

Three efficiencies follow directly: mechanical efficiency $\eta_m = P_{\text{dev}} / P_{\text{in}}$, electrical efficiency $\eta_e = P_{\text{out}} / P_{\text{dev}}$, and overall (commercial) efficiency $\eta_c = \eta_m \eta_e = P_{\text{out}} / P_{\text{in}}$. Treating iron, friction, windage, and shunt-field losses as constant loss $W_c$, overall efficiency peaks when **variable armature copper loss equals constant loss**: $I_a^2 R_a = W_c$, or $I_a = \sqrt{W_c / R_a}$ *(Theraja Ch. 26, p. 921)*.

![[mach-02-dc-generator-circuits-and-curves.webp|480]]
*Figure 2.1: (a) Short-shunt compound DC generator circuit diagram for Worked Example 2; (b) external terminal voltage versus load current characteristics comparing over-compound, flat-compound, shunt, differential-compound, and series DC generators. (Theraja Ch. 26, p. 913; Ch. 28, p. 976)*

> [!example] Worked Example 2. Short-shunt compound DC generator EMF and efficiency
> **Problem.** A short-shunt compound DC generator delivers a load current of $I_L = 30\text{ A}$ at a terminal voltage of $V = 220\text{ V}$. Its armature, series-field, and shunt-field resistances are $R_a = 0.05\ \Omega$, $R_{se} = 0.30\ \Omega$, and $R_{sh} = 200\ \Omega$. Allow $1.0\text{ V}$ per brush for contact drop (two brush sets in series) and $P_{\text{rot}} = 450\text{ W}$ for combined iron, friction, and windage losses. Calculate (a) the shunt-field and armature currents, (b) the generated EMF $E_g$, and (c) the electrical and commercial efficiencies *(Theraja Ch. 26 Ex. 26.5, p. 913, extended with efficiency)*.
>
> **Basis.** Short-shunt topology (shunt field across armature terminals only); total brush contact drop $V_{\text{brush}} = 2 \times 1.0\text{ V} = 2.0\text{ V}$.
>
> **Step 1. Series-field drop and voltage across the shunt field.**
> $$V_{se} = I_L R_{se} = (30\text{ A})(0.30\ \Omega) = 9.00\text{ V}$$
> $$V_{sh} = V + V_{se} = 220\text{ V} + 9.00\text{ V} = 229.00\text{ V}$$
>
> **Step 2. Shunt-field current and armature current.**
> $$I_{sh} = \frac{V_{sh}}{R_{sh}} = \frac{229.00\text{ V}}{200\ \Omega} = 1.145\text{ A}$$
> $$I_a = I_L + I_{sh} = 30\text{ A} + 1.145\text{ A} = 31.145\text{ A}$$
>
> **Step 3. Armature resistance drop and generated EMF.**
> $$I_a R_a = (31.145\text{ A})(0.05\ \Omega) = 1.557\text{ V}$$
> $$E_g = V + V_{se} + I_a R_a + V_{\text{brush}} = 220 + 9.00 + 1.557 + 2.00 = 232.56\text{ V}$$
>
> **Step 4. Power stages and efficiencies.**
> $$P_{\text{out}} = V I_L = (220\text{ V})(30\text{ A}) = 6600.0\text{ W}$$
> $$P_{\text{dev}} = E_g I_a = (232.56\text{ V})(31.145\text{ A}) = 7243.0\text{ W}$$
> $$P_{\text{in}} = P_{\text{dev}} + P_{\text{rot}} = 7243.0\text{ W} + 450.0\text{ W} = 7693.0\text{ W}$$
> $$\eta_e = \frac{P_{\text{out}}}{P_{\text{dev}}} \times 100\% = \frac{6600.0\text{ W}}{7243.0\text{ W}} \times 100\% = 91.12\%$$
> $$\eta_c = \frac{P_{\text{out}}}{P_{\text{in}}} \times 100\% = \frac{6600.0\text{ W}}{7693.0\text{ W}} \times 100\% = 85.79\%$$
>
> > [!success] Answer
> > (a) $I_{sh} = 1.145\text{ A}$, $I_a = 31.15\text{ A}$; (b) $E_g = 232.56\text{ V}$; (c) $\eta_e = 91.12\%$ and $\eta_c = 85.79\%$.

## 3. Direct current (DC) motors

### 3.1 Back EMF and torque equations

Physically, a DC motor is identical to a DC generator. Supplying DC voltage $V$ to the armature drives current $I_a$ through conductors immersed in the stator field flux $\Phi$, and produces a Lorentz force $F = B I L$ on each conductor to spin the rotor. Because the armature conductors now cut the magnetic field lines as they turn, Faraday's law immediately induces an opposing **back EMF** (counter-EMF) $E_b$ inside the armature *(Theraja Ch. 29, pp. 997-999)*:

$$E_b = \frac{P \Phi Z N}{60 A} = V - I_a R_a - V_{\text{brush}}, \qquad I_a = \frac{V - E_b - V_{\text{brush}}}{R_a}$$

Back EMF makes a DC motor self-regulating. When mechanical load on the shaft increases, the rotor slows down slightly, lowering $E_b$; the difference $(V - E_b)$ rises, drawing more armature current $I_a$ until developed torque matches the heavier load. Multiplying the voltage equation by $I_a$ gives the motor power balance *(Theraja Ch. 29, p. 999)*:

$$V I_a = E_b I_a + I_a^2 R_a$$

Here $V I_a$ is the electrical power supplied to the armature, $I_a^2 R_a$ is armature copper heat, and $P_{\text{dev}} = E_b I_a$ is the gross mechanical power developed by the armature. Differentiating $P_{\text{dev}} = V I_a - I_a^2 R_a$ with respect to $I_a$ gives the theoretical condition for **maximum mechanical power**: $E_b = V/2$ (though operating there wastes half the input power as heat, so practical motors run near $E_b \approx 0.90 V$ to $0.97 V$).

Equating developed mechanical power $P_{\text{dev}} = E_b I_a$ to rotational power $T_a \omega = T_a (2\pi N / 60)$ (from [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]) yields the **developed armature torque** $T_a$ and **shaft torque** $T_{\text{sh}}$ *(Theraja Ch. 29, pp. 1000-1001)*:

$$T_a = \frac{P \Phi Z I_a}{2\pi A} = 0.1592\,\frac{P \Phi Z I_a}{A} = \frac{E_b I_a}{\omega} = \frac{9.549\, E_b I_a}{N}$$

$$T_{\text{sh}} = \frac{P_{\text{out}}}{\omega} = \frac{9.549\, P_{\text{out}}}{N}$$

where $T_a$ and $T_{\text{sh}}$ are in $\text{N}\cdot\text{m}$, $P_{\text{out}}$ is in $\text{W}$, and $N$ is in $\text{rpm}$. The difference $T_a - T_{\text{sh}} = T_{\text{loss}}$ is the lost torque consumed by iron, friction, and windage losses.

Solving $E_b = K_a \Phi \omega$ for speed gives the governing **DC motor speed relation** *(Theraja Ch. 29, p. 1005)*:

$$N \propto \frac{E_b}{\Phi} = \frac{V - I_a R_a}{\Phi}$$

### 3.2 Motor characteristics and speed control

How a DC motor responds to load torque depends directly on how its field flux $\Phi$ behaves with load current *(Theraja Ch. 29, pp. 1006-1010)*:

| DC motor type | Flux behavior | Torque relation | Speed behavior | Typical use |
|---|---|---|---|---|
| **Shunt** | Nearly constant $\Phi$ | $T_a \propto I_a$ (linear) | Nearly constant speed ($3\%$ to $5\%$ droop) | Lathes, fans, blowers, centrifugal pumps, conveyors |
| **Series** | $\Phi \propto I_a$ (below saturation) | $T_a \propto I_a^2$ (very high starting torque) | Steep drop with load; **dangerous overspeed at no load** | Cranes, hoists, electric traction, engine starters |
| **Cumulative compound** | Constant shunt + aiding series | High starting torque without runaway | Definite safe no-load speed; $15\%$ to $25\%$ droop | Elevators, punch presses, rolling mills, shears |
| **Permanent magnet (PMDC)** | Fixed magnet flux $\Phi$ | $T_a \propto I_a$ (linear) | Linear speed-torque droop | Servo drives, robotics, small battery-powered actuators |

> [!tip] Quick fact
> **Never start or run a DC series motor without a mechanical load coupled to its shaft** (and never drive it through a belt that could slip off). As load torque approaches zero, $I_a$ and flux $\Phi$ drop toward zero, forcing $N \propto (V - I_a R_a)/\Phi$ to climb until centrifugal force destroys the armature. *(Theraja Ch. 29, p. 1009)*

> [!tip] Quick fact
> If the supply voltage to a loaded **compound-wound or shunt DC motor** drops to **90% of normal voltage** while driving the same constant-power mechanical load ($P_{\text{out}} = \text{const}$), the full-load line current **increases by approximately 10%** (strictly $1/0.90 - 1 = 11.1\%$, moderated slightly by speed-dependent load changes). Reduced voltage therefore causes motor overheating unless load is shed. *(Theraja Ch. 29, p. 1012)*

**Starting.** At standstill ($N = 0$), back EMF is zero, so applying full line voltage directly across a low armature resistance ($R_a \approx 0.1\ \Omega$) would draw $10$ to $20$ times rated current and burn the commutator. A **3-point or 4-point starter** inserts external resistance in series with the armature at start and steps it out as speed and $E_b$ rise, while incorporating a no-volt release coil (protects against sudden power restoration) and an overload release coil *(Theraja Ch. 29, pp. 1014-1017)*.

**Speed control and braking.** The speed equation $N \propto (V - I_a R_a)/\Phi$ points to three speed-control methods *(Theraja Ch. 30, pp. 1042-1055)*:
1. **Field flux control (field weakening):** inserting a rheostat in series with the shunt field reduces $\Phi$ and raises speed **above rated base speed** at constant power (low loss).
2. **Armature resistance control:** adding resistance in series with the armature lowers $E_b$ and gives speeds **below base speed** at constant torque, at the cost of heavy $I_a^2 R_{\text{ext}}$ heat loss.
3. **Armature voltage control (Ward-Leonard or solid-state PWM chopper):** varies $V$ smoothly from zero to rated voltage for efficient speed control below base speed.

To stop a DC motor rapidly, three **electric braking** methods are used: **dynamic (rheostatic) braking** disconnects the armature from the supply and dumps its kinetic energy into a braking resistor; **plugging** reverses the armature leads (creating double voltage $V + E_b$ across a current-limiting resistor) for fast stops; and **regenerative braking** lets an overhauling load drive $E_b > V$ so the motor operates as a generator and returns energy to the DC bus *(Theraja Ch. 30, pp. 1060-1063)*.

![[mach-03-dc-motor-characteristics.webp|480]]
*Figure 3.1: Characteristic curves of DC shunt, cumulative-compound, and series motors: (a) developed torque versus armature current; (b) shaft speed versus shaft torque illustrating the steep no-load runaway hazard of a series motor. (Theraja Ch. 29, pp. 1007-1010)*

> [!example] Worked Example 3. DC shunt motor speed, torque, efficiency, and supply-voltage dip
> **Problem.** A 4-pole, $220\text{ V}$ DC shunt motor has $Z = 540$ simplex lap-wound armature conductors, an armature resistance of $R_a = 0.09\ \Omega$, and a flux per pole of $\Phi = 30\text{ mWb}$. At full load it draws a line current of $I_L = 32\text{ A}$ (of which $I_{sh} = 1.0\text{ A}$ enters the shunt field) and delivers a shaft output power of $P_{\text{out}} = 5595\text{ W}$ ($7.5\text{ hp}$). Calculate (a) the armature current and back EMF, (b) the shaft speed $N$, (c) the developed torque $T_a$ and shaft torque $T_{\text{sh}}$, (d) the overall efficiency $\eta$, and (e) the new line current if the supply voltage drops to $90\%$ of rated at constant input power *(Theraja Ch. 29 Ex. 29.12, p. 1004, extended)*[^ex3-const].
>
> **Basis.** Simplex lap winding ($A = P = 4$); brush contact drop neglected per problem statement.
>
> **Step 1. Armature current and back EMF.**
> $$I_a = I_L - I_{sh} = 32\text{ A} - 1.0\text{ A} = 31.0\text{ A}$$
> $$E_b = V - I_a R_a = 220\text{ V} - (31.0\text{ A})(0.09\ \Omega) = 217.21\text{ V}$$
>
> **Step 2. Shaft speed from the EMF equation.**
> $$N = \frac{60 A E_b}{P \Phi Z} = \frac{(60)(4)(217.21\text{ V})}{(4)(0.030\text{ Wb})(540)} = 804.48\text{ rpm}$$
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi (804.48\text{ rpm})}{60} = 84.245\text{ rad/s}$$
>
> **Step 3. Developed armature torque and useful shaft torque.**
> $$P_{\text{dev}} = E_b I_a = (217.21\text{ V})(31.0\text{ A}) = 6733.51\text{ W}$$
> $$T_a = \frac{P_{\text{dev}}}{\omega} = \frac{6733.51\text{ W}}{84.245\text{ rad/s}} = 79.93\text{ N}\cdot\text{m}$$
> $$T_{\text{sh}} = \frac{P_{\text{out}}}{\omega} = \frac{5595\text{ W}}{84.245\text{ rad/s}} = 66.41\text{ N}\cdot\text{m}$$
>
> **Step 4. Overall efficiency.**
> $$P_{\text{in}} = V I_L = (220\text{ V})(32\text{ A}) = 7040.0\text{ W}$$
> $$\eta = \frac{P_{\text{out}}}{P_{\text{in}}} \times 100\% = \frac{5595\text{ W}}{7040.0\text{ W}} \times 100\% = 79.47\%$$
>
> **Step 5. Line current at $90\%$ supply voltage ($V_{\text{new}} = 198.0\text{ V}$).**
> $$I_{L,\text{new}} = \frac{P_{\text{in}}}{V_{\text{new}}} = \frac{7040.0\text{ W}}{198.0\text{ V}} = 35.56\text{ A}$$
> $$\text{Percent rise} = \frac{35.56 - 32.0}{32.0} \times 100\% = +11.11\%$$
>
> > [!success] Answer
> > (a) $I_a = 31.0\text{ A}$, $E_b = 217.21\text{ V}$; (b) $N = 804.48\text{ rpm}$; (c) $T_a = 79.93\text{ N}\cdot\text{m}$, $T_{\text{sh}} = 66.41\text{ N}\cdot\text{m}$; (d) $\eta = 79.47\%$; (e) $I_{L,\text{new}} = 35.56\text{ A}$ (an $11.1\%$ rise, which aligns with the approximate $+10\%$ rule of thumb).

## 4. Single-phase and three-phase transformers

### 4.1 Transformer principles and ideal ratios

A **transformer** is a static electromagnetic device that transfers AC electrical power between two or more circuits at the **same frequency** while stepping voltage up or down through mutual induction. Physically, two insulated copper or aluminum windings (primary $N_1$ turns, secondary $N_2$ turns) share a closed laminated silicon-steel magnetic core (arranged as **core-type**, where windings surround two vertical limbs, or **shell-type**, where the iron surrounds a central winding limb). Because a transformer has no rotating parts, it avoids friction and windage losses and achieves $95\%$ to $99\%$ efficiency *(Theraja Ch. 32, pp. 1116-1121)*.

When a sinusoidal AC voltage at frequency $f$ drives peak core flux $\Phi_m = B_m A_c$, Faraday's law ($e = -N\,d\Phi/dt$) produces an RMS induced EMF in each winding *(Theraja Ch. 32, p. 1122)*:

$$E_1 = 4.44\, f N_1 \Phi_m = 4.44\, f N_1 B_m A_c, \qquad E_2 = 4.44\, f N_2 \Phi_m$$

where $4.44 = \sqrt{2}\,\pi$ (valid for a pure sine wave). In an **ideal transformer** (zero winding resistance, zero leakage flux, infinite core permeability), primary and secondary apparent power are equal ($V_1 I_1 = V_2 I_2$), which gives the transformation ratio $a$[^turns-ratio] *(Theraja Ch. 32, p. 1123)*:

$$a = \frac{N_1}{N_2} = \frac{E_1}{E_2} = \frac{V_1}{V_2} = \frac{I_2}{I_1}, \qquad Z_1' = a^2 Z_2$$

> [!tip] Quick fact
> **Transformers work only on AC** (changing flux). Connecting a transformer primary to a steady DC source produces zero steady-state counter-EMF, so current is limited only by the tiny winding resistance $R_1$ and burns out the winding. Also remember the inverse current rule: stepping voltage **down** by a turns ratio $a = N_1/N_2 = 3$ steps current **up** by the same factor ($I_2 = 3 I_1$). *(Theraja Ch. 32, p. 1123)*

### 4.2 Equivalent circuit and efficiency

A real transformer exhibits winding resistance ($R_1, R_2$), leakage reactance ($X_1, X_2$), core hysteresis and eddy-current loss ($R_c$), and finite magnetizing current ($X_m$). Referring secondary quantities to the primary side via $R_2' = a^2 R_2$ and $X_2' = a^2 X_2$ combines the two windings into one series equivalent impedance $Z_{e1} = R_{e1} + j X_{e1}$ where $R_{e1} = R_1 + a^2 R_2$ and $X_{e1} = X_1 + a^2 X_2$ *(Theraja Ch. 32, pp. 1138-1142)*.

Two standard shop tests measure all four parameters without applying a full-size physical load *(Theraja Ch. 32, pp. 1147-1151)*:
1. **Open-circuit (no-load) test:** performed at **rated voltage** on the low-voltage (LV) side with the high-voltage (HV) side open. Because no-load current is tiny ($2\%$ to $5\%$ of rated), copper loss is negligible and the wattmeter reads the **constant core (iron) loss** $P_i = P_{oc}$; from this test, $R_c = V_{oc}^2 / P_{oc}$ and $X_m$ follow directly.
2. **Short-circuit test:** performed at **rated current** on the HV side with the LV side shorted through a heavy conductor. Only $3\%$ to $10\%$ of rated voltage is required, so core flux and core loss are negligible and the wattmeter reads the **full-load copper loss** $P_{\text{cu,FL}} = P_{sc}$, yielding $Z_{e1} = V_{sc} / I_{sc}$, $R_{e1} = P_{sc} / I_{sc}^2$, and $X_{e1} = \sqrt{Z_{e1}^2 - R_{e1}^2}$.

The approximate **voltage regulation** at full-load current $I_1$ (referred to primary) and load power factor $\cos\phi$ is *(Theraja Ch. 32, p. 1154)*:

$$\text{VR} = \frac{I_1 R_{e1} \cos\phi \pm I_1 X_{e1} \sin\phi}{V_1} \times 100\%$$

Use the **$+$ sign for lagging (inductive) power factors** and the **$-$ sign for leading (capacitive) power factors** (a sufficiently leading load produces negative voltage regulation, so secondary voltage rises under load).

At any fraction $x = S / S_{\text{rated}}$ of full-load kVA and power factor $\cos\phi$, core loss stays fixed at $P_i$ while copper loss scales as $x^2 P_{\text{cu,FL}}$. The **transformer efficiency** is *(Theraja Ch. 32, pp. 1158-1161)*:

$$\eta = \frac{x S_{\text{rated}} \cos\phi}{x S_{\text{rated}} \cos\phi + P_i + x^2 P_{\text{cu,FL}}} \times 100\%$$

Efficiency reaches its maximum when **variable copper loss equals constant core loss**:

$$x_{\max} = \sqrt{\frac{P_i}{P_{\text{cu,FL}}}}, \qquad S_{\max} = S_{\text{rated}} \sqrt{\frac{P_i}{P_{\text{cu,FL}}}}$$

Distribution transformers stay energized 24 hours a day even when serving light nighttime loads, so utilities evaluate them by **all-day (energy) efficiency**: $\eta_{\text{all-day}} = \dfrac{\text{kWh output over 24 h}}{\text{kWh output} + 24 P_i + \sum P_{\text{cu}}(t)\,t}$ *(Theraja Ch. 32, p. 1168)*.

### 4.3 Autotransformers and three-phase banks

An **autotransformer** uses a single continuous tapped winding shared electrically between primary and secondary. Compared to a two-winding transformer of the same kVA rating, it saves copper by a fraction equal to $V_L / V_H$ (substantial when the voltage ratio is close to unity), but sacrifices electrical isolation between high- and low-voltage sides *(Theraja Ch. 32, p. 1173)*.

**Instrument transformers** step down high grid currents and voltages to safe metering ranges ($5\text{ A}$ or $1\text{ A}$ for **current transformers, CTs**; $110\text{ V}$ or $120\text{ V}$ for **potential transformers, PTs**).

> [!warning] Never open-circuit a CT secondary under load
> Because a CT primary carries line current fixed by the main power load rather than by the CT core, opening the secondary circuit removes all opposing secondary MMF. The full primary current becomes magnetizing current, driving the core into deep saturation and inducing dangerously high peak voltages across the open secondary terminals. Always short-circuit CT secondary terminals before disconnecting an ammeter. *(Theraja Ch. 33, p. 1230)*

Three-phase transformation uses either a single three-limb unit or three single-phase banks wired in **$Y$-$Y$**, **$Y$-$\Delta$**, **$\Delta$-$Y$**, or **$\Delta$-$\Delta$**. Step-up generator transformers typically use **$\Delta$-$Y$** (delta traps third-harmonic currents; wye provides a grounded neutral on the high-voltage transmission side), while distribution step-down units also use **$\Delta$-$Y$** (providing 4-wire three-phase plus single-phase line-to-neutral service). If one unit of a **$\Delta$-$\Delta$** bank fails, the remaining two units can continue delivering balanced three-phase power in an **open-delta ($V$-$V$) connection** at $1/\sqrt{3} = 57.7\%$ of the original $\Delta$-$\Delta$ bank kVA rating *(Theraja Ch. 33, pp. 1212-1220)*.

![[mach-04-transformer-equiv-and-efficiency.webp|480]]
*Figure 4.1: (a) Practical single-phase transformer approximate equivalent circuit referred to the primary side for Worked Example 4b; (b) efficiency versus fraction of full load at unity and 0.80 lagging power factor showing peak efficiency at $x = 70.7\%$ where copper loss equals core loss. (Theraja Ch. 32, pp. 1142, 1161)*

> [!example] Worked Example 4. Transformer turns ratio, OC/SC parameters, regulation, and efficiency
> **Problem.** (a) An ideal transformer has a primary-to-secondary turns ratio of $a = N_1/N_2 = 3$. If the primary draws $I_1 = 30\text{ A}$, find the secondary current $I_2$. (b) A $25\text{ kVA}$, $2400/240\text{ V}$, $60\text{ Hz}$ single-phase transformer yields the following test data: open-circuit test (LV side) $240\text{ V}$, $1.5\text{ A}$, $160\text{ W}$; short-circuit test (HV side at rated current) $72\text{ V}$, $10.417\text{ A}$, $320\text{ W}$. Compute (i) $R_{e1}$ and $X_{e1}$ referred to the HV primary, (ii) voltage regulation at full load and $0.80$ lagging PF, (iii) full-load efficiency at $0.80$ lagging PF, and (iv) the kVA load and value of maximum efficiency at $0.80$ lagging PF *(Theraja Ch. 32, pp. 1148-1161)*.
>
> **Basis.** Approximate equivalent circuit referred to the HV primary; $P_i = P_{oc} = 160\text{ W}$ and $P_{\text{cu,FL}} = P_{sc} = 320\text{ W}$.
>
> **Step 1. Part (a) ideal secondary current.**
> $$\frac{I_2}{I_1} = \frac{N_1}{N_2} = a \implies I_2 = a I_1 = (3)(30\text{ A}) = 90.0\text{ A}$$
>
> **Step 2. Part (b)(i) equivalent series parameters from SC test.**
> $$I_{1,\text{FL}} = \frac{S}{V_1} = \frac{25,000\text{ VA}}{2400\text{ V}} = 10.417\text{ A}$$
> $$Z_{e1} = \frac{V_{sc}}{I_{1,\text{FL}}} = \frac{72\text{ V}}{10.417\text{ A}} = 6.912\ \Omega$$
> $$R_{e1} = \frac{P_{sc}}{I_{1,\text{FL}}^2} = \frac{320\text{ W}}{(10.417\text{ A})^2} = 2.949\ \Omega$$
> $$X_{e1} = \sqrt{Z_{e1}^2 - R_{e1}^2} = \sqrt{(6.912)^2 - (2.949)^2} = 6.251\ \Omega$$
>
> **Step 3. Part (b)(ii) voltage regulation at $0.80$ lagging PF ($\sin\phi = 0.60$).**
> $$\text{VR} = \frac{I_{1,\text{FL}}(R_{e1}\cos\phi + X_{e1}\sin\phi)}{V_1} \times 100\%$$
> $$\text{VR} = \frac{10.417\text{ A}\left[(2.949\ \Omega)(0.80) + (6.251\ \Omega)(0.60)\right]}{2400\text{ V}} \times 100\% = 2.65\%$$
>
> **Step 4. Part (b)(iii) full-load efficiency at $0.80$ lagging PF.**
> $$P_{\text{out,FL}} = S\cos\phi = (25,000\text{ VA})(0.80) = 20,000\text{ W}$$
> $$\eta_{\text{FL}} = \frac{20,000\text{ W}}{20,000\text{ W} + 160\text{ W} + 320\text{ W}} \times 100\% = 97.66\%$$
>
> **Step 5. Part (b)(iv) maximum efficiency load and value.**
> $$x_{\max} = \sqrt{\frac{P_i}{P_{\text{cu,FL}}}} = \sqrt{\frac{160\text{ W}}{320\text{ W}}} = 0.7071$$
> $$S_{\max} = (0.7071)(25\text{ kVA}) = 17.68\text{ kVA}$$
> $$P_{\text{out,max}} = (17,678\text{ VA})(0.80) = 14,142\text{ W}$$
> $$\eta_{\max} = \frac{14,142\text{ W}}{14,142\text{ W} + 2(160\text{ W})} \times 100\% = 97.79\%$$
>
> > [!success] Answer
> > (a) $I_2 = 90.0\text{ A}$. (b) $R_{e1} = 2.949\ \Omega$, $X_{e1} = 6.251\ \Omega$; $\text{VR} = 2.65\%$; $\eta_{\text{FL}} = 97.66\%$; maximum efficiency $\eta_{\max} = 97.79\%$ occurs at $17.68\text{ kVA}$ ($70.7\%$ of full load).

## 5. Three-phase induction (asynchronous) motors

### 5.1 Rotating magnetic field and slip

More than $80\%$ of industrial mechanical drives (centrifugal pumps, fans, compressors, conveyors) use **three-phase squirrel-cage induction motors** because they have no brushes, no commutator, and no external electrical connection to the rotor. The laminated stator carries three identical phase windings displaced by $120^\circ$ electrical around the bore. Energizing those windings from a balanced three-phase AC supply (from [[Electrical fundamentals & circuits]]) produces a magnetic field of constant magnitude ($1.5\, B_m$) that rotates smoothly around the air gap at the **synchronous speed** $N_s$ *(Theraja Ch. 34, pp. 1245-1251)*:

$$N_s = \frac{120 f}{P}$$

where $f$ is the supply frequency ($\text{Hz}$, $60\text{ Hz}$ in the Philippines and North America; $50\text{ Hz}$ in Europe and much of Asia) and $P$ is the number of stator magnetic poles (always an even integer: $2, 4, 6, 8, \dots$).

> [!tip] Quick fact
> To **reverse the direction of rotation** of any three-phase induction motor (for example, a $440\text{ V}$ pump or fan motor), **interchange any two of the three supply power leads**. Swapping two leads reverses the stator phase sequence ($ABC \to ACB$), which reverses the rotating magnetic field. *(Theraja Ch. 34, p. 1252)*

The rotating stator flux sweeps across the rotor conductors and induces rotor EMF and current by Faraday's law. By Lenz's law, the induced rotor current interacts with the stator flux to produce torque that chases the rotating field. The rotor speed $N_r$ must always remain slightly below $N_s$: if $N_r$ reached $N_s$, relative motion between flux and rotor bars would vanish, induced rotor current would drop to zero, and torque would disappear. This fractional lag is the **slip** $s$ *(Theraja Ch. 34, pp. 1253-1254)*:

$$s = \frac{N_s - N_r}{N_s}, \qquad N_r = N_s (1 - s), \qquad f_r = s f$$

At standstill ($N_r = 0$), slip is $s = 1$ and the rotor frequency equals the supply frequency ($f_r = f$). At normal full load, slip is typically $2\%$ to $5\%$ ($s = 0.02$ to $0.05$), so rotor current alternates at only $1$ to $3\text{ Hz}$.

Two rotor constructions exist *(Theraja Ch. 34, pp. 1246-1248)*:
- **Squirrel-cage rotor:** solid aluminum or copper bars cast into skewed rotor slots and shorted at both ends by heavy end rings. Rugged, inexpensive, and virtually maintenance-free, with fixed rotor resistance.
- **Wound (slip-ring) rotor:** three-phase insulated rotor winding wired to three shaft-mounted slip rings and brushes so external starting or speed-control resistors can be inserted in series with the rotor during start and shorted out at full speed.

### 5.2 Power stages and torque-speed curve

Power enters the stator at $P_{\text{in}} = \sqrt{3}\,V_L I_L \cos\phi$, sheds stator copper loss ($P_{\text{SCL}} = 3 I_1^2 R_1$) and stator core loss ($P_{\text{core}}$), and crosses the air gap as **air-gap power** $P_{\text{ag}}$. Inside the rotor, exact slip fractions divide $P_{\text{ag}}$ between **rotor copper loss** ($P_{\text{RCL}}$) and **converted mechanical power** ($P_{\text{conv}}$) *(Theraja Ch. 34, pp. 1270-1273)*:

$$P_{\text{ag}} = P_{\text{in}} - P_{\text{SCL}} - P_{\text{core}}$$

$$P_{\text{RCL}} = s P_{\text{ag}}, \qquad P_{\text{conv}} = (1 - s) P_{\text{ag}}, \qquad P_{\text{ag}} : P_{\text{RCL}} : P_{\text{conv}} = 1 : s : (1 - s)$$

Subtracting mechanical friction, windage, and stray load losses ($P_{\text{fw}}$) leaves the **shaft output power** $P_{\text{sh}} = P_{\text{conv}} - P_{\text{fw}}$. Because $\omega_r = (1 - s)\omega_s$, developed torque simplifies cleanly to air-gap power divided by **synchronous** angular velocity:

$$T_d = \frac{P_{\text{conv}}}{\omega_r} = \frac{(1 - s) P_{\text{ag}}}{(1 - s)\omega_s} = \frac{P_{\text{ag}}}{\omega_s}, \qquad T_{\text{sh}} = \frac{P_{\text{sh}}}{\omega_r}$$

From the per-phase Thevenin equivalent circuit ($V_{\text{th}}, R_{\text{th}}, X_{\text{th}}$ feeding referred rotor impedance $R_2'/s + j X_2'$), developed torque is *(Theraja Ch. 34, pp. 1277-1281)*:

$$T_d = \frac{3 V_{\text{th}}^2 (R_2'/s)}{\omega_s \left[(R_{\text{th}} + R_2'/s)^2 + (X_{\text{th}} + X_2')^2\right]}$$

Three physical features govern this curve:
1. **Voltage sensitivity:** torque scales as the **square of supply voltage** ($T \propto V^2$). A $10\%$ voltage drop reduces starting and breakdown torque by $19\%$.
2. **Pull-out (breakdown) torque $T_{\max}$:** occurs at slip $s_{\max} = R_2' / \sqrt{R_{\text{th}}^2 + (X_{\text{th}} + X_2')^2}$. Crucially, the **magnitude of $T_{\max}$ is independent of rotor resistance $R_2'$**; raising $R_2'$ shifts $s_{\max}$ toward lower speed (higher slip) and raises starting torque without changing the peak height.
3. **NEMA design classes** tailor squirrel-cage rotor bar geometry (deep-bar or double-cage) to shape the curve: **Class B** (general-purpose standard: normal starting torque, low starting current, $s < 5\%$), **Class A** (similar to B but higher starting current), **Class C** (high starting torque, low starting current via double cage for conveyors and compressors), and **Class D** (high rotor resistance, very high starting torque, high full-load slip $5\%$ to $13\%$ for punch presses and hoists).

### 5.3 Starting methods and single-phase motors

Standard induction motor tests mirror transformer tests: a **DC stator resistance test** measures $R_1$, a **no-load test** (rated voltage, uncoupled shaft) measures core loss plus friction and windage ($P_0$) and magnetizing reactance $X_m$, and a **blocked-rotor test** (reduced voltage at rated current, $s = 1$) measures total equivalent resistance $R_1 + R_2'$ and leakage reactance $X_1 + X_2'$ *(Theraja Ch. 35, pp. 1315-1318)*.

Large squirrel-cage motors draw $5$ to $7$ times full-load current if started **direct-on-line (DOL)**. Reduced-voltage starters limit inrush current at the cost of reduced starting torque ($T_{\text{start}} \propto V^2$) *(Theraja Ch. 35, pp. 1330-1335)*:
- **Wye-Delta ($Y$-$\Delta$) starter:** connects a normally $\Delta$-wound stator in $Y$ during starting; this lowers phase voltage to $1/\sqrt{3}$ ($57.7\%$) and cuts both **starting line current and starting torque to exactly $1/3$** of their DOL values.
- **Autotransformer starter:** reduces motor voltage by tap ratio $k < 1$ and scales both starting line current and starting torque by $k^2$.
- **Variable Frequency Drive (VFD):** varies supply frequency $f$ and voltage $V$ together at constant **$V/f$ ratio** to maintain rated air-gap flux $\Phi \propto V/f$, providing soft starting and smooth, high-efficiency speed control across a wide range *(Theraja Ch. 35, p. 1341)*.

**Single-phase induction motors** have a pulsating (not rotating) stator field at standstill and therefore produce **zero starting torque** on their own. Auxiliary starting arrangements (split-phase resistance, capacitor-start, capacitor-start capacitor-run, or copper shading coils on shaded-pole motors) create a phase-shifted second flux component to start the rotor. A **universal motor** is a laminated-core series DC motor capable of running on either AC or DC at high speed ($3000$ to $15,000\text{ rpm}$) in portable power tools and vacuum cleaners *(Theraja Ch. 36, pp. 1368-1384)*.

![[mach-05-induction-motor-power-and-torque.webp|480]]
*Figure 5.1: (a) Power-stage progression from electrical input to shaft output for the 4-pole, 60 Hz induction motor in Worked Example 5; (b) three-phase induction motor torque-speed curves for normal rotor resistance (NEMA Design B) and increased rotor resistance (wound rotor or Design D), showing invariant breakdown torque height. (Theraja Ch. 34, pp. 1265-1273)*

> [!example] Worked Example 5. Three-phase induction motor slip, power stages, and torque
> **Problem.** A 4-pole, $60\text{ Hz}$, three-phase induction motor runs at $N_r = 1728\text{ rpm}$ while drawing $P_{\text{in}} = 32.0\text{ kW}$ from the line. Its stator copper loss is $1.1\text{ kW}$, stator core loss is $0.9\text{ kW}$, and combined friction, windage, and stray loss is $0.8\text{ kW}$. Calculate (a) synchronous speed $N_s$, slip $s$, and rotor frequency $f_r$, (b) air-gap power $P_{\text{ag}}$, rotor copper loss $P_{\text{RCL}}$, converted mechanical power $P_{\text{conv}}$, and shaft output power $P_{\text{sh}}$, and (c) developed torque $T_d$, shaft torque $T_{\text{sh}}$, and overall efficiency $\eta$ *(Theraja Ch. 34, pp. 1255, 1273)*.
>
> **Basis.** Steady-state balanced three-phase operation; core loss lumped on the stator side.
>
> **Step 1. Synchronous speed, slip, and rotor frequency.**
> $$N_s = \frac{120 f}{P} = \frac{120 (60\text{ Hz})}{4} = 1800\text{ rpm}$$
> $$s = \frac{N_s - N_r}{N_s} = \frac{1800 - 1728}{1800} = 0.0400 \text{ (or } 4.00\%\text{)}$$
> $$f_r = s f = (0.0400)(60\text{ Hz}) = 2.40\text{ Hz}$$
>
> **Step 2. Air-gap power, rotor copper loss, converted power, and shaft output.**
> $$P_{\text{ag}} = P_{\text{in}} - P_{\text{SCL}} - P_{\text{core}} = 32.0 - 1.1 - 0.9 = 30.00\text{ kW}$$
> $$P_{\text{RCL}} = s P_{\text{ag}} = (0.0400)(30.00\text{ kW}) = 1.20\text{ kW}$$
> $$P_{\text{conv}} = (1 - s) P_{\text{ag}} = (0.9600)(30.00\text{ kW}) = 28.80\text{ kW}$$
> $$P_{\text{sh}} = P_{\text{conv}} - P_{\text{fw}} = 28.80 - 0.80 = 28.00\text{ kW}$$
>
> **Step 3. Angular velocities, torques, and efficiency.**
> $$\omega_s = \frac{2\pi N_s}{60} = \frac{2\pi (1800\text{ rpm})}{60} = 188.496\text{ rad/s}$$
> $$\omega_r = \frac{2\pi N_r}{60} = \frac{2\pi (1728\text{ rpm})}{60} = 180.956\text{ rad/s}$$
> $$T_d = \frac{P_{\text{ag}}}{\omega_s} = \frac{30,000\text{ W}}{188.496\text{ rad/s}} = 159.15\text{ N}\cdot\text{m}$$
> $$T_{\text{sh}} = \frac{P_{\text{sh}}}{\omega_r} = \frac{28,000\text{ W}}{180.956\text{ rad/s}} = 154.73\text{ N}\cdot\text{m}$$
> $$\eta = \frac{P_{\text{sh}}}{P_{\text{in}}} \times 100\% = \frac{28.00\text{ kW}}{32.00\text{ kW}} \times 100\% = 87.50\%$$
>
> > [!success] Answer
> > (a) $N_s = 1800\text{ rpm}$, $s = 4.00\%$, $f_r = 2.40\text{ Hz}$; (b) $P_{\text{ag}} = 30.00\text{ kW}$, $P_{\text{RCL}} = 1.20\text{ kW}$, $P_{\text{conv}} = 28.80\text{ kW}$, $P_{\text{sh}} = 28.00\text{ kW}$; (c) $T_d = 159.15\text{ N}\cdot\text{m}$, $T_{\text{sh}} = 154.73\text{ N}\cdot\text{m}$, $\eta = 87.50\%$.

## 6. Synchronous machines: alternators and synchronous motors

### 6.1 Alternator construction and winding factors

Almost all bulk utility electric power is generated by three-phase **synchronous generators (alternators)**. Unlike a DC generator, an alternator keeps its high-voltage three-phase armature winding stationary on the stator (simplifying insulation and eliminating heavy sliding contacts) while rotating the DC-excited magnetic field on the rotor. Two rotor geometries match the prime mover *(Theraja Ch. 37, pp. 1402-1406)*:

| Rotor type | Geometry & pole count | Typical speed | Prime mover |
|---|---|---|---|
| **Cylindrical (non-salient)** | Long, small-diameter forged steel cylinder; $2$ or $4$ poles | High speed ($1500$ to $3600\text{ rpm}$) | Steam turbines and gas turbines (thermal power plants) |
| **Salient-pole** | Short, large-diameter projecting poles; $6$ to $60+$ poles | Low to medium speed ($100$ to $1200\text{ rpm}$) | Hydro turbines and low-speed diesel engines |

Because the rotor DC field is locked mechanically to the prime mover, generated electrical frequency is strictly fixed by shaft speed and pole count:

$$f = \frac{P N_s}{120} \quad \Longleftrightarrow \quad P = \frac{120 f}{N_s}$$

> [!tip] Quick fact
> In **thermal power plants** (steam and gas turbines), most turbo-alternators are 2-pole or 4-pole cylindrical-rotor machines. On a **$50\text{ Hz}$ grid** (common in European and Indian textbooks, including Theraja), a 2-pole turbo-alternator runs at **$3000\text{ rpm}$** and a 4-pole unit runs at **$1500\text{ rpm}$**; on a **$60\text{ Hz}$ grid** (Philippines and North America), those speeds are **$3600\text{ rpm}$** (2-pole) and **$1800\text{ rpm}$** (4-pole). *(Theraja Ch. 37, p. 1405)*[^thermal-rpm]

Real stator windings are distributed across $m$ slots per pole per phase (slot angle $\beta = 180^\circ / (\text{slots/pole})$) and short-pitched by an angle $\alpha$ to suppress harmonic distortion and save end-turn copper. Both measures reduce the fundamental RMS induced phase EMF by the **pitch factor** $k_p$ and **distribution factor** $k_d$ *(Theraja Ch. 37, pp. 1411-1415)*:

$$k_p = \cos\left(\frac{\alpha}{2}\right), \qquad k_d = \frac{\sin(m\beta / 2)}{m \sin(\beta / 2)}, \qquad E_{\text{ph}} = 4.44\, f \Phi T_{\text{ph}} k_p k_d$$

where $T_{\text{ph}} = Z_{\text{ph}} / 2$ is the number of turns in series per phase. For a Y-connected stator, $E_L = \sqrt{3}\, E_{\text{ph}}$.

### 6.2 Synchronous impedance and parallel operation

Under load, the stator current $I_a$ produces an armature resistance drop $I_a R_a$, a leakage reactance drop $j I_a X_L$, and an armature-reaction demagnetizing effect modeled as a fictitious reactance $j I_a X_{ar}$. Combining $X_s = X_L + X_{ar}$ gives the **synchronous impedance** $Z_s = R_a + j X_s$ and the per-phase no-load EMF *(Theraja Ch. 37, pp. 1421-1425)*:

$$\mathbf{E}_0 = \mathbf{V}_p + \mathbf{I}_a (R_a + j X_s)$$

$$E_0 = \sqrt{(V_p \cos\phi + I_a R_a)^2 + (V_p \sin\phi \pm I_a X_s)^2}, \qquad \text{VR} = \frac{E_0 - V_p}{V_p} \times 100\%$$

Use the **$+$ sign for lagging PF** (where armature reaction demagnetizes the field, requiring $E_0 > V_p$ and yielding positive regulation) and the **$-$ sign for leading PF** (where armature reaction magnetizes the field, often yielding $E_0 < V_p$ and negative regulation).

Before closing the breaker to connect an incoming alternator in **parallel** with a live grid (infinite bus), four **synchronizing conditions** must be satisfied *(Theraja Ch. 37, pp. 1447-1449)*:
1. Equal terminal voltage magnitude ($V_{\text{incoming}} = V_{\text{bus}}$).
2. Equal frequency ($f_{\text{incoming}} = f_{\text{bus}}$).
3. Identical phase sequence ($ABC$ matches $ABC$).
4. Zero phase displacement (voltages in phase at the instant of breaker closure).

Once synchronized to an infinite bus, adjusting the **prime mover governor (steam/fuel input)** controls **real power $P$** (via load angle $\delta$), while adjusting the **DC field excitation $I_f$** controls **reactive power $Q$ and power factor** *(Theraja Ch. 37, p. 1455)*.

### 6.3 Synchronous motors and V-curves

Running a synchronous machine as a motor locks the rotor speed strictly to synchronous speed $N = N_s = 120f/P$ from no load up to pull-out torque ($P = \frac{3 V_p E_b}{X_s}\sin\delta$ for a cylindrical rotor). Because a stationary rotor cannot lock instantaneously onto a $60\text{ Hz}$ rotating stator field, a synchronous motor is **not inherently self-starting**. Most synchronous motors include short-circuited copper **damper (amortisseur) bars** embedded in the rotor pole faces so the machine accelerates as a squirrel-cage induction motor up to roughly $95\%$ of $N_s$, at which point DC field excitation is applied to pull the rotor into synchronism *(Theraja Ch. 38, pp. 1491, 1510)*.

Varying the DC field current $I_f$ at constant shaft load traces a characteristic **V-curve** of armature current $I_a$ versus $I_f$ *(Theraja Ch. 38, pp. 1502-1504)*:
- **Normal excitation:** minimum $I_a$ at **unity power factor** ($\cos\phi = 1$).
- **Under-excited** (low $I_f$): motor draws **lagging** current.
- **Over-excited** (high $I_f$): motor draws **leading** current and supplies reactive power to the grid. An over-excited synchronous motor running at no mechanical load is called a **synchronous condenser** and performs the same power factor correction role as a shunt capacitor bank (from [[Electrical fundamentals & circuits]]).

![[mach-06-synchronous-phasor-and-vcurve.webp|480]]
*Figure 6.1: (a) Per-phase alternator phasor diagram at 0.80 lagging power factor for Worked Example 6c; (b) synchronous motor V-curves plotting armature current against DC field excitation across no-load, half-load, and full-load conditions. (Theraja Ch. 37, p. 1424; Ch. 38, p. 1503)*

> [!example] Worked Example 6. Alternator poles, winding factors, generated EMF, and voltage regulation
> **Problem.** (a) Find the number of poles required for a $60\text{ Hz}$ alternator running at (i) $600\text{ rpm}$ and (ii) $5\text{ rev/s}$. (b) A 4-pole, 3-phase, $50\text{ Hz}$, Y-connected alternator has $60$ stator slots with $4$ conductors per slot, coils short-pitched by $3$ slots, and sinusoidal flux per pole $\Phi = 50\text{ mWb}$. Calculate $k_p$, $k_d$, and the induced line voltage $E_L$. (c) A $1000\text{ kVA}$, $4160\text{ V}$, 3-phase Y-connected alternator has $R_a = 0.40\ \Omega$/phase and $X_s = 4.50\ \Omega$/phase. Compute its voltage regulation at full load and $0.80$ lagging PF *(Theraja Ch. 37 Ex. 37.10, p. 1418; pp. 1424-1425)*.
>
> **Basis.** Balanced three-phase Y-connected stator; synchronous-impedance method for part (c).
>
> **Step 1. Part (a) pole counts at $f = 60\text{ Hz}$.**
> $$P_{\text{(i)}} = \frac{120 f}{N} = \frac{120 (60\text{ Hz})}{600\text{ rpm}} = 12\text{ poles}$$
> $$N_{\text{(ii)}} = (5\text{ rev/s})(60\text{ s/min}) = 300\text{ rpm} \implies P_{\text{(ii)}} = \frac{120 (60\text{ Hz})}{300\text{ rpm}} = 24\text{ poles}$$
>
> **Step 2. Part (b) pitch factor, distribution factor, and line EMF.**
> $$\text{Slots/pole} = \frac{60}{4} = 15, \qquad m = \frac{15}{3} = 5\text{ slots/pole/phase}, \qquad \beta = \frac{180^\circ}{15} = 12^\circ$$
> $$\alpha = 3\beta = 3(12^\circ) = 36^\circ \implies k_p = \cos\left(\frac{36^\circ}{2}\right) = \cos 18^\circ = 0.9511$$
> $$k_d = \frac{\sin(5 \times 12^\circ / 2)}{5 \sin(12^\circ / 2)} = \frac{\sin 30^\circ}{5 \sin 6^\circ} = 0.9567$$
> $$Z_{\text{ph}} = \frac{60 \times 4}{3} = 80\text{ conductors/phase} \implies T_{\text{ph}} = \frac{80}{2} = 40\text{ turns/phase}$$
> $$E_{\text{ph}} = 4.44 (50\text{ Hz})(0.050\text{ Wb})(40)(0.9511)(0.9567) = 403.98\text{ V}$$
> $$E_L = \sqrt{3}\, E_{\text{ph}} = \sqrt{3}(403.98\text{ V}) = 699.71\text{ V}$$
>
> **Step 3. Part (c) per-phase voltage, full-load current, no-load EMF, and voltage regulation.**
> $$V_p = \frac{4160\text{ V}}{\sqrt{3}} = 2401.78\text{ V}, \qquad I_a = \frac{1,000,000\text{ VA}}{\sqrt{3}(4160\text{ V})} = 138.79\text{ A}$$
> $$E_0 = \sqrt{\left[(2401.78)(0.80) + (138.79)(0.40)\right]^2 + \left[(2401.78)(0.60) + (138.79)(4.50)\right]^2}$$
> $$E_0 = \sqrt{(1976.94)^2 + (2065.62)^2} = 2859.19\text{ V}$$
> $$\text{VR} = \frac{2859.19 - 2401.78}{2401.78} \times 100\% = 19.04\%$$
>
> > [!success] Answer
> > (a) $12\text{ poles}$ at $600\text{ rpm}$; $24\text{ poles}$ at $5\text{ rev/s}$. (b) $k_p = 0.9511$, $k_d = 0.9567$, $E_L = 699.71\text{ V}$. (c) $\text{VR} = 19.04\%$ at $0.80$ lagging PF.

## 7. Motor application and mechanical drives

### 7.1 Nameplate rating conventions and plant efficiency chains

In mechanical engineering practice, electrical machines sit at the boundary between power grids and mechanical equipment (pumps, saws, hoists, compressors, turbine-generators). Two nameplate conventions are fixed across IEC, NEMA, and PRC board standards:

> [!tip] Quick fact
> 1. A **motor nameplate power rating** (for example, "100 kW electric motor" or "200 hp motor") always specifies its **shaft mechanical power output** $P_{\text{sh}}$, not its electrical input. Electrical input power is $P_{\text{in}} = P_{\text{sh}} / \eta_{\text{motor}}$.
> 2. A **generator nameplate power rating** always specifies its **electrical power output** ($S$ in $\text{kVA}$ at rated power factor $\cos\phi$, so real electrical output is $P_e = S \cos\phi$ in $\text{kW}$). Prime mover shaft input is $P_b = P_e / \eta_{\text{gen}}$.

For an engine-generator or thermal power plant with overall plant thermal efficiency $\eta_{\text{plant}} = P_e / \dot{Q}_{\text{fuel}}$, the fuel heat input rate follows directly from the generator's real electrical output:

$$P_e = S \cos\phi, \qquad P_b = \frac{P_e}{\eta_{\text{gen}}}, \qquad \dot{Q}_{\text{fuel}} = \frac{P_e}{\eta_{\text{plant}}}$$

Notice that when $\eta_{\text{plant}}$ is already defined as the **overall** plant efficiency (electrical output divided by fuel heat input), $\eta_{\text{gen}}$ is already embedded inside $\eta_{\text{plant}}$; dividing by $\eta_{\text{gen}}$ a second time double-counts the generator loss.

### 7.2 Shaft torque and absorption dynamometers

Linking [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] directly to motor shafts yields the two standard torque-power relations (SI and US customary):

$$T\,[\text{N}\cdot\text{m}] = \frac{P\,[\text{W}]}{\omega\,[\text{rad/s}]} = \frac{9549.3\, P\,[\text{kW}]}{N\,[\text{rpm}]}$$

$$T\,[\text{lb}\cdot\text{ft}] = \frac{5252.1\, P\,[\text{hp}]}{N\,[\text{rpm}]}, \qquad T\,[\text{lb}\cdot\text{in}] = \frac{63,025\, P\,[\text{hp}]}{N\,[\text{rpm}]}$$

When a motor running at $N_1$ drives a machine shaft through a gear reducer, belt drive, or chain sprocket of velocity ratio $\text{VR} = N_1 / N_2$ and mechanical transmission efficiency $\eta_{\text{tr}}$, the driven speed, peripheral velocity at pitch diameter $D$, and tangential force $F_t$ are:

$$N_2 = \frac{N_1}{\text{VR}}, \qquad v = \pi D \left(\frac{N_2}{60}\right), \qquad P_{\text{out}} = \eta_{\text{tr}} P_{\text{motor}}, \qquad F_t = \frac{T_{\text{out}}}{D/2} = \frac{P_{\text{out}}}{v}$$

**Speed and power measurement.** Rotational speed $N$ is checked with a **tachometer** (mechanical contact or optical/digital) or a **stroboscope** (non-contact flashing light synchronized to shaft frequency). To measure shaft brake power directly on a test stand, engineers use an **absorption dynamometer** *(Theraja Ch. 31, pp. 1091-1093)*:
- **Prony brake and rope brake:** simple friction brakes suited only for low-power, low-speed testing because of heat dissipation limits.
- **Eddy-current dynamometer:** electromagnetic drag; smooth electronic control for small to medium engines and motors.
- **Hydraulic (water) dynamometer:** absorbs wide ranges of power across wide speed ranges by fluid churning inside a vaned stator casing; standard for large industrial motors and engines.

![[mach-07-motor-drive-and-plant-chain.webp|480]]
*Figure 7.1: (a) Motor-gearbox-blade mechanical transmission layout for Worked Example 7b; (b) engine-generator power chain from fuel heat input to electrical output for Worked Example 7d.*

> [!example] Worked Example 7. Motor electrical work, mechanical drive transmission, and engine-generator plant chain
> **Problem.** (a) A $12\text{ V}$ DC motor draws $15\text{ A}$ for $10\text{ minutes}$. Calculate the electrical work supplied in $\text{kJ}$. (b) An $1800\text{ rpm}$ motor drives an $800\text{ mm}$ diameter circular saw blade through a gear reducer with velocity ratio $\text{VR} = 1.8$. Compute the peripheral speed of the blade in $\text{m/s}$ and $\text{ft/s}$. (c) A $400\text{ hp}$ motor running at $3600\text{ rpm}$ drives a $48\text{ in}$ diameter chain sprocket with an output efficiency of $85\%$. Compute the output horsepower and the tangential force on the chain in $\text{lb}$. (d) An engine-generator rated $9000\text{ kVA}$ at $0.85$ PF, 3-phase, $4160\text{ V}$ has a generator efficiency of $90\%$. If overall plant efficiency is $28\%$, calculate the real electrical output $P_e$, engine brake power $P_b$, and fuel heat input rate $\dot{Q}_{\text{fuel}}$ in $\text{kW}$.
>
> **Basis.** Board-format synthesis combining electrical ratings ($1\text{ hp} = 33,000\text{ ft}\cdot\text{lb/min}$, $1\text{ ft} = 0.3048\text{ m}$) and rotational mechanics from [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]].
>
> **Step 1. Part (a) DC motor electrical work.**
> $$W = V I t = (12\text{ V})(15\text{ A})(10 \times 60\text{ s}) = 108,000\text{ J} = 108.0\text{ kJ}$$
>
> **Step 2. Part (b) blade speed and peripheral velocity.**
> $$N_{\text{blade}} = \frac{N_{\text{motor}}}{\text{VR}} = \frac{1800\text{ rpm}}{1.8} = 1000.0\text{ rpm}$$
> $$v = \pi D \left(\frac{N_{\text{blade}}}{60}\right) = \pi (0.800\text{ m})\left(\frac{1000.0}{60}\text{ s}^{-1}\right) = 41.89\text{ m/s}$$
> $$v = \frac{41.89\text{ m/s}}{0.3048\text{ m/ft}} = 137.43\text{ ft/s}$$
>
> **Step 3. Part (c) sprocket output power, torque, and tangential force.**
> $$P_{\text{out}} = \eta_{\text{tr}} P_{\text{motor}} = (0.85)(400\text{ hp}) = 340.0\text{ hp}$$
> $$T_{\text{out}} = \frac{P_{\text{out}}(33,000\text{ ft}\cdot\text{lb/min})}{2\pi N} = \frac{(340.0)(33,000)}{2\pi(3600)} = 496.03\text{ lb}\cdot\text{ft}$$
> $$r = \frac{48\text{ in}}{2 \times 12\text{ in/ft}} = 2.00\text{ ft} \implies F_t = \frac{T_{\text{out}}}{r} = \frac{496.03\text{ lb}\cdot\text{ft}}{2.00\text{ ft}} = 248.02\text{ lb}$$
>
> **Step 4. Part (d) engine-generator output, brake power, and fuel heat rate.**
> $$P_e = S \cos\phi = (9000\text{ kVA})(0.85) = 7650.0\text{ kW}$$
> $$P_b = \frac{P_e}{\eta_{\text{gen}}} = \frac{7650.0\text{ kW}}{0.90} = 8500.0\text{ kW}$$
> $$\dot{Q}_{\text{fuel}} = \frac{P_e}{\eta_{\text{plant}}} = \frac{7650.0\text{ kW}}{0.28} = 27,321.43\text{ kW}$$
>
> > [!success] Answer
> > (a) $W = 108.0\text{ kJ}$; (b) $v = 41.89\text{ m/s}$ ($137.43\text{ ft/s}$); (c) $P_{\text{out}} = 340.0\text{ hp}$, $F_t = 248.02\text{ lb}$; (d) $P_e = 7650.0\text{ kW}$, $P_b = 8500.0\text{ kW}$, $\dot{Q}_{\text{fuel}} = 27,321.43\text{ kW}$.

## 8. Self-checks

> [!question]- 1. A 6-pole DC armature is rewound from simplex lap to simplex wave with the same total conductors, flux per pole, and speed. By what factor does its generated EMF change?
> > [!success]- Answer
> > For simplex lap, $A = P = 6$. For simplex wave, $A = 2$. Because $E_g = P\Phi Z N / (60 A)$, the ratio is $E_{g,\text{wave}} / E_{g,\text{lap}} = A_{\text{lap}} / A_{\text{wave}} = 6 / 2 = 3$. The generated EMF triples while the rated current capacity drops to one-third.

> [!question]- 2. Why is a DC series motor coupled directly by gears or rigid shafts to hoists and cranes rather than through a flat belt?
> > [!success]- Answer
> > If a belt snaps or slips off, shaft load torque drops to zero. In a DC series motor, $\Phi \propto I_a$, so dropping load current drives $\Phi \to 0$ and forces speed $N \propto (V - I_a R_a)/\Phi$ to rise without bound until centrifugal stresses destroy the rotor.

> [!question]- 3. A 4-pole, 60 Hz three-phase induction motor runs at 5% slip. What are its synchronous speed, actual rotor speed, and rotor current frequency?
> > [!success]- Answer
> > $N_s = 120(60)/4 = 1800\text{ rpm}$; $N_r = 1800(1 - 0.05) = 1710\text{ rpm}$; $f_r = s f = 0.05(60) = 3.0\text{ Hz}$.

> [!question]- 4. A 50 kVA transformer has a constant core loss of 400 W and a full-load copper loss of 900 W. At what kVA load does it achieve maximum efficiency?
> > [!success]- Answer
> > Maximum efficiency occurs when copper loss equals core loss: $x_{\max} = \sqrt{400 / 900} = 2/3 = 66.7\%$, so $S_{\max} = (2/3)(50\text{ kVA}) = 33.33\text{ kVA}$.

> [!question]- 5. Why do thermal power plant turbo-alternators run at 3000 rpm (50 Hz) or 3600 rpm (60 Hz), whereas hydroelectric alternators often run below 300 rpm?
> > [!success]- Answer
> > Steam and gas turbines reach peak aerodynamic efficiency at high rotational speeds, so they drive 2-pole ($P = 2$) cylindrical-rotor alternators ($N_s = 120f/2 = 3000$ or $3600\text{ rpm}$). Hydraulic turbines run slowly under water head, so they require multi-pole ($P = 24$ to $60+$) salient-pole rotors to generate $50$ or $60\text{ Hz}$.

> [!question]- 6. What happens if an over-excited synchronous motor is connected to a factory bus with a low lagging power factor?
> > [!success]- Answer
> > An over-excited synchronous motor draws a leading current (supplying leading reactive power kVAR to the bus), which cancels part of the lagging inductive kVAR drawn by induction motors and improves the plant's overall power factor.

> [!question]- 7. A nameplate reads "75 kW, 460 V, 3-phase induction motor, 92% efficiency." How much electrical power does it draw from the utility line at full load?
> > [!success]- Answer
> > Motor nameplates state mechanical shaft output ($P_{\text{sh}} = 75\text{ kW}$). Electrical input power is $P_{\text{in}} = 75 / 0.92 = 81.52\text{ kW}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Synchronous speed and induction slip
- **Spot it:** Given any two of $(f, P, N_s)$ or actual speed $N_r$ and slip $s$ for an alternator or induction motor.
- **3-Minute Steps:**
  1. Convert speed to $\text{rpm}$ if given in $\text{rev/s}$ ($\text{rpm} = 60 \times \text{rps}$).
  2. Compute $N_s = 120 f / P$ (or $P = 120 f / N_s$, which must be an even integer).
  3. For induction motors, find $s = (N_s - N_r)/N_s$ and $f_r = s f$.
- **Traps & conventions:** Forgetting to multiply $\text{rev/s}$ by $60$; using $50\text{ Hz}$ vs. $60\text{ Hz}$ without checking the problem statement.
- **Sanity check:** At $60\text{ Hz}$, valid $N_s$ values are $3600, 1800, 1200, 900, 720, 600, 300\text{ rpm}$; typical induction motor slip is $2\%$ to $5\%$.

### Pattern 2: DC generator EMF and DC motor back EMF / torque
- **Spot it:** Given $P, \Phi, Z, N$, lap/wave winding, terminal voltage $V$, and resistances $R_a, R_{sh}, R_{se}$.
- **3-Minute Steps:**
  1. Set $A = P$ (lap) or $A = 2$ (wave).
  2. Write KCL for $I_a$: generator $I_a = I_L + I_{sh}$; motor $I_a = I_L - I_{sh}$.
  3. Apply KVL: generator $E_g = V + I_a R_a + V_{\text{brush}}$; motor $E_b = V - I_a R_a - V_{\text{brush}}$.
  4. Use $E = P\Phi Z N / (60 A)$ and $T_a = 9.549\, E_b I_a / N$.
- **Traps & conventions:** Reversing the sign of $I_a R_a$ between generator ($+$) and motor ($-$); forgetting $2\times$ brush drop when given "per brush."
- **Sanity check:** Generator always has $E_g > V$; motor always has $E_b < V$ (typically $0.85 V$ to $0.98 V$).

### Pattern 3: Ideal transformer ratios and OC/SC efficiency
- **Spot it:** Given turns ratio $a = N_1/N_2$, primary/secondary voltages or currents, or OC/SC wattmeter readings $P_i, P_{\text{cu,FL}}$.
- **3-Minute Steps:**
  1. Ideal ratios: $V_1/V_2 = N_1/N_2 = I_2/I_1 = a$.
  2. Full-load efficiency at $\cos\phi$: $\eta = \frac{S\cos\phi}{S\cos\phi + P_i + P_{\text{cu,FL}}}$.
  3. Maximum-efficiency load fraction: $x_{\max} = \sqrt{P_i / P_{\text{cu,FL}}}$, with total loss $2 P_i$.
- **Traps & conventions:** Inverting the current ratio (current moves opposite to voltage); forgetting to multiply $\text{kVA}$ by $\cos\phi$ to get $\text{kW}$ output.
- **Sanity check:** Power transformer efficiencies fall between $94\%$ and $99.5\%$; if $V_2 < V_1$ (step-down), $I_2$ must exceed $I_1$.

### Pattern 4: Induction motor power stages ($1 : s : 1 - s$)
- **Spot it:** Given $P_{\text{in}}$, stator losses, slip $s$, and friction/windage loss, asking for rotor copper loss, shaft power, or torque.
- **3-Minute Steps:**
  1. $P_{\text{ag}} = P_{\text{in}} - P_{\text{SCL}} - P_{\text{core}}$.
  2. $P_{\text{RCL}} = s P_{\text{ag}}$ and $P_{\text{conv}} = (1 - s) P_{\text{ag}}$.
  3. $P_{\text{sh}} = P_{\text{conv}} - P_{\text{fw}}$; $T_d = P_{\text{ag}} / \omega_s$ and $T_{\text{sh}} = P_{\text{sh}} / \omega_r$.
- **Traps & conventions:** Dividing $P_{\text{ag}}$ by $\omega_r$ instead of $\omega_s$ for $T_d$, or applying $s$ directly to $P_{\text{in}}$ instead of $P_{\text{ag}}$.
- **Sanity check:** $P_{\text{in}} > P_{\text{ag}} > P_{\text{conv}} > P_{\text{sh}}$, and $P_{\text{RCL}}$ is a small fraction ($2\%$ to $5\%$) of $P_{\text{ag}}$.

### Pattern 5: Motor-driven shaft torque and peripheral speed
- **Spot it:** Motor hp or kW, rpm, gear/pulley ratio, drum/blade/sprocket diameter, and drive efficiency.
- **3-Minute Steps:**
  1. Output power $P_{\text{out}} = \eta_{\text{tr}} P_{\text{motor}}$; driven speed $N_2 = N_1 / \text{VR}$.
  2. Peripheral speed $v = \pi D N_2 / 60$ (watch $\text{mm} \to \text{m}$ or $\text{in} \to \text{ft}$).
  3. Torque $T = 9549\,P_{\text{kW}}/N$ ($\text{N}\cdot\text{m}$) or $T = 5252\,P_{\text{hp}}/N$ ($\text{lb}\cdot\text{ft}$); tangential force $F_t = T / r = P_{\text{out}} / v$.
- **Traps & conventions:** Using diameter $D$ instead of radius $r = D/2$ in $F_t = T/r$; mixing $\text{in}$ and $\text{ft}$ in $5252$ ($\text{lb}\cdot\text{ft}$) vs. $63,025$ ($\text{lb}\cdot\text{in}$).
- **Sanity check:** Check $F_t v = P_{\text{out}}$ in consistent units ($1\text{ hp} = 550\text{ ft}\cdot\text{lb/s} = 745.7\text{ W}$).

### Pattern 6: Engine-generator kVA to fuel heat input
- **Spot it:** Generator rated in $\text{kVA}$ at a power factor $\cos\phi$, with generator efficiency $\eta_{\text{gen}}$ and overall plant efficiency $\eta_{\text{plant}}$.
- **3-Minute Steps:**
  1. Real electrical output $P_e = S \cos\phi$.
  2. Engine shaft brake power $P_b = P_e / \eta_{\text{gen}}$.
  3. Fuel heat input rate $\dot{Q}_{\text{fuel}} = P_e / \eta_{\text{plant}}$ (do not divide by $\eta_{\text{gen}}$ again).
- **Traps & conventions:** Dividing $S$ (kVA) instead of $P_e$ (kW) by $\eta_{\text{plant}}$, or double-dividing by both $\eta_{\text{gen}}$ and $\eta_{\text{plant}}$.
- **Sanity check:** $\dot{Q}_{\text{fuel}}$ is roughly $3$ to $4$ times $P_e$ for a $25\%$ to $35\%$ efficient thermal plant.

## Appendix A. Formula Sheet

### Electromechanical conversion and DC machines

| Quantity | Formula | Units / Notes |
|---|---|---|
| Magnetic field energy density | $u = \dfrac{B^2}{2\mu_0 \mu_r}$ | $\text{J/m}^3$; $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$ |
| DC generated / back EMF | $E = \dfrac{P \Phi Z N}{60 A}$ | $\text{V}$; lap $A = P$, wave $A = 2$ |
| DC generator terminal KVL | $E_g = V + I_a R_a + V_{\text{brush}}$ | $I_a = I_L + I_{sh}$ (shunt) |
| DC motor terminal KVL | $E_b = V - I_a R_a - V_{\text{brush}}$ | $I_a = I_L - I_{sh}$ (shunt) |
| DC armature developed torque | $T_a = \dfrac{P \Phi Z I_a}{2\pi A} = \dfrac{9.549\, E_b I_a}{N}$ | $\text{N}\cdot\text{m}$ |
| DC motor speed proportionality | $N \propto \dfrac{V - I_a R_a}{\Phi}$ | $\text{rpm}$ |
| Voltage regulation | $\text{VR} = \dfrac{V_{NL} - V_{FL}}{V_{FL}} \times 100\%$ | $\%$ |

### Transformers

| Quantity | Formula | Units / Notes |
|---|---|---|
| Transformer RMS EMF | $E = 4.44\, f N \Phi_m = 4.44\, f N B_m A_c$ | $\text{V}$ |
| Ideal transformation ratio | $a = \dfrac{N_1}{N_2} = \dfrac{V_1}{V_2} = \dfrac{I_2}{I_1}, \quad Z_1' = a^2 Z_2$ | Dimensionless |
| Approximate voltage regulation | $\text{VR} = \dfrac{I_1 (R_{e1}\cos\phi \pm X_{e1}\sin\phi)}{V_1} \times 100\%$ | $+$ lag, $-$ lead |
| Efficiency at load fraction $x$ | $\eta = \dfrac{x S \cos\phi}{x S \cos\phi + P_i + x^2 P_{\text{cu,FL}}} \times 100\%$ | Max at $x_{\max} = \sqrt{P_i / P_{\text{cu,FL}}}$ |
| Open-delta ($V$-$V$) capacity | $S_{VV} = \dfrac{1}{\sqrt{3}} S_{\Delta\Delta} = 0.577\, S_{\Delta\Delta}$ | $\text{kVA}$ |

### AC rotating machines and mechanical drives

| Quantity | Formula | Units / Notes |
|---|---|---|
| Synchronous speed | $N_s = \dfrac{120 f}{P}$ | $\text{rpm}$; $P$ even |
| Induction motor slip & rotor freq. | $s = \dfrac{N_s - N_r}{N_s}, \quad f_r = s f$ | $s$ dimensionless, $f_r$ in $\text{Hz}$ |
| Induction motor power ratio | $P_{\text{ag}} : P_{\text{RCL}} : P_{\text{conv}} = 1 : s : (1 - s)$ | $T_d = P_{\text{ag}} / \omega_s$ |
| Alternator phase EMF | $E_{\text{ph}} = 4.44\, f \Phi T_{\text{ph}} k_p k_d$ | $k_p = \cos(\alpha/2)$, $k_d = \dfrac{\sin(m\beta/2)}{m\sin(\beta/2)}$ |
| Alternator no-load EMF | $E_0 = \sqrt{(V_p\cos\phi + I_a R_a)^2 + (V_p\sin\phi \pm I_a X_s)^2}$ | $+$ lag, $-$ lead |
| Shaft torque (SI / US) | $T = \dfrac{9549.3\, P_{\text{kW}}}{N_{\text{rpm}}}\;[\text{N}\cdot\text{m}] = \dfrac{5252.1\, P_{\text{hp}}}{N_{\text{rpm}}}\;[\text{lb}\cdot\text{ft}]$ | $T = 63,025\,P_{\text{hp}}/N\;[\text{lb}\cdot\text{in}]$ |
| Peripheral velocity & force | $v = \pi D (N/60), \quad F_t = \dfrac{T}{D/2} = \dfrac{P}{v}$ | $1\text{ hp} = 745.7\text{ W} = 550\text{ ft}\cdot\text{lb/s}$ |

## Appendix B. Board Traps

1. **Motor vs. generator nameplate rating:** A motor's kW or hp rating is its **mechanical shaft output** ($P_{\text{in}} = P_{\text{rated}}/\eta$); a generator's kVA or kW rating is its **electrical output** ($P_b = P_e/\eta_{\text{gen}}$).
2. **Speed in $\text{rev/s}$ vs. $\text{rpm}$:** In $N_s = 120 f / P$, $N_s$ must be in $\text{rpm}$. If speed is stated as $5\text{ rps}$, multiply by $60$ to get $300\text{ rpm}$ before solving for poles ($P = 24$, not $1440$).
3. **Lap vs. wave parallel paths $A$:** Simplex lap has $A = P$; simplex wave always has $A = 2$ regardless of pole count. Mixing them up in a 6-pole or 8-pole machine introduces a factor-of-3 or factor-of-4 error.
4. **DC generator vs. motor KVL sign:** Generator EMF is higher than terminal voltage ($E_g = V + I_a R_a$), whereas motor back EMF is lower ($E_b = V - I_a R_a$).
5. **Running a DC series motor unloaded:** Removing mechanical load from a DC series motor causes $\Phi \to 0$ and destructive overspeed; it must always be directly coupled to a load.
6. **Transformer current direction:** Ideal transformer current varies **inversely** with turns ($I_2 / I_1 = N_1 / N_2$). A $3:1$ step-down transformer triples the secondary current.
7. **Transformer on DC supply:** A transformer requires alternating flux; applying DC produces zero inductive reactance and overheats the primary winding.
8. **Opening a CT secondary under load:** Never open-circuit a current transformer secondary while primary line current flows; core saturation induces hazardous high voltages.
9. **Induction motor reversal:** Reversing a three-phase induction motor requires swapping **any two** of the three line leads. Swapping all three cyclically ($A\to B\to C\to A$) leaves rotation direction unchanged.
10. **Wye-Delta starter reduction factor:** Starting a $\Delta$-rated induction motor in $Y$ reduces phase voltage by $1/\sqrt{3}$ ($57.7\%$), which reduces both line current and starting torque by **$(1/\sqrt{3})^2 = 1/3$** (not $1/\sqrt{3}$).
11. **Overall plant efficiency vs. generator efficiency:** When overall plant efficiency $\eta_{\text{plant}}$ is given along with $\eta_{\text{gen}}$, fuel heat input is $P_e / \eta_{\text{plant}}$ directly; dividing by $\eta_{\text{gen}}$ again double-counts generator losses.
12. **50 Hz vs. 60 Hz thermal turbo-alternator speeds:** Older British/Indian sources list 2-pole and 4-pole steam-turbine alternators at $3000\text{ rpm}$ and $1500\text{ rpm}$ ($50\text{ Hz}$); Philippine $60\text{ Hz}$ grid equivalents are $3600\text{ rpm}$ and $1800\text{ rpm}$.

## Appendix C. Source Index and Figure Specifications

### Source mapping (Theraja Vol. II)

| Chapter & book pages | Topic in source | Reading pack section |
|---|---|---|
| Ch. 25, pp. 865-886 | Electromechanical energy conversion, field energy/co-energy, air-gap energy | Section 1.1, Worked Example 1b |
| Ch. 26, pp. 887-936 | DC generator construction, windings, EMF equation, losses, efficiency | Sections 1.2, 2.1, 2.2, Worked Examples 1a & 2 |
| Ch. 27, pp. 937-966 | Armature reaction, commutation, interpoles, compensating windings | Section 2.2 |
| Ch. 28, pp. 967-994 | DC generator OCC, voltage build-up, load characteristics, voltage regulation | Section 2.1 |
| Ch. 29, pp. 995-1040 | DC motor back EMF, torque, characteristics, starters, voltage variation | Sections 3.1, 3.2, Worked Example 3 |
| Ch. 30, pp. 1041-1090 | Speed control and electric braking of DC motors | Section 3.2 |
| Ch. 31, pp. 1091-1114 | Testing of DC machines and dynamometers | Section 7.2 |
| Ch. 32, pp. 1115-1210 | Single-phase transformers, EMF, equivalent circuit, OC/SC tests, regulation, efficiency, autotransformers | Sections 4.1-4.3, Worked Example 4 |
| Ch. 33, pp. 1211-1242 | Three-phase transformer connections, open-delta, instrument transformers (CT/PT) | Section 4.3 |
| Ch. 34, pp. 1243-1312 | Three-phase induction motor principles, slip, power stages, torque-speed curve | Sections 5.1, 5.2, Worked Example 5 |
| Ch. 35, pp. 1313-1366 | Induction motor testing, starting methods, speed control, VFDs | Section 5.3 |
| Ch. 36, pp. 1367-1400 | Single-phase induction motors and universal motors | Section 5.3 |
| Ch. 37, pp. 1401-1488 | Alternators, winding factors, synchronous impedance, regulation, parallel operation | Sections 6.1, 6.2, Worked Example 6 |
| Ch. 38, pp. 1489-1534 | Synchronous motors, damper starting, V-curves, synchronous condensers | Section 6.3 |

### Figure inventory (`Images/`)

| Figure | File | Source basis | Content |
|---|---|---|---|
| Fig. 1.1 | `mach-01-dc-construction-and-emf.webp` | Theraja Ch. 25 p. 877; Ch. 26 p. 889 | 4-pole DC machine cross-section and air-gap vs. core energy bar chart (Ex. 1c) |
| Fig. 2.1 | `mach-02-dc-generator-circuits-and-curves.webp` | Theraja Ch. 26 p. 913; Ch. 28 p. 976 | Short-shunt compound generator circuit (Ex. 2) and DC generator external $V$-$I_L$ curves |
| Fig. 3.1 | `mach-03-dc-motor-characteristics.webp` | Theraja Ch. 29 pp. 1007-1010 | DC shunt, series, and compound motor $T$-$I_a$ and $N$-$T$ characteristic curves |
| Fig. 4.1 | `mach-04-transformer-equiv-and-efficiency.webp` | Theraja Ch. 32 pp. 1142, 1161 | Primary-referred transformer equivalent circuit and efficiency vs. load curve (Ex. 4b) |
| Fig. 5.1 | `mach-05-induction-motor-power-and-torque.webp` | Theraja Ch. 34 pp. 1265-1273 | Induction motor power-stage waterfall (Ex. 5) and torque-speed curves for normal vs. high $R_2$ |
| Fig. 6.1 | `mach-06-synchronous-phasor-and-vcurve.webp` | Theraja Ch. 37 p. 1424; Ch. 38 p. 1503 | Alternator lagging-PF phasor diagram (Ex. 6c) and synchronous motor V-curves |
| Fig. 7.1 | `mach-07-motor-drive-and-plant-chain.webp` | Board synthesis (Ex. 7b & 7d) | Motor-gear-blade mechanical drive schematic and engine-generator power-flow chain |

[^ex3-const]: Theraja Ch. 29 Ex. 29.12 (p. 1004) computes $T_{\text{sh}} = 66.5\text{ N}\cdot\text{m}$ using the rounded constant $9.55$ and $N = 804.4\text{ rpm}$. Using exact $60/(2\pi) = 9.5493$ and $E_b = 217.21\text{ V}$ gives $N = 804.48\text{ rpm}$ and $T_{\text{sh}} = 66.41\text{ N}\cdot\text{m}$.
[^turns-ratio]: Theraja defines the voltage transformation ratio as $K = N_2 / N_1 = V_2 / V_1$ *(Theraja Ch. 32, p. 1123)*, whereas most North American and Philippine board reviewers define the turns ratio as $a = N_1 / N_2 = V_1 / V_2$. Both express the same physical relation $V_1/V_2 = N_1/N_2 = I_2/I_1$; this pack uses $a = N_1 / N_2$ to match standard board notation.
[^thermal-rpm]: Philippine ME board review items drawn from 50 Hz references state $3000\text{ rpm}$ (2-pole) or $1500\text{ rpm}$ (4-pole) for thermal power plant generators; on the 60 Hz Philippine grid the corresponding synchronous speeds are $3600\text{ rpm}$ and $1800\text{ rpm}$.
