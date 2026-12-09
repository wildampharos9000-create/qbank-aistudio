---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Steam engines & turbines"
subtopic:
  - Steam nozzles
  - Steam turbines
  - Blade velocity diagrams
  - Turbine performance and Willans line
  - Steam engines
concepts:
  - Prime mover
  - Convergent, divergent and convergent-divergent nozzles
  - Nozzle velocity and nozzle efficiency
  - Critical pressure ratio
  - Impulse and reaction turbines, degree of reaction
  - Compounding (velocity, pressure, pressure-velocity)
  - Blade work and blade efficiency
  - Stage efficiency, turbine power, generator efficiency
  - Brake thermal, combined thermal and engine efficiencies
  - Ideal Rankine (equivalent Rankine) efficiency
  - Willans line
  - Volume displacement, indicated and brake power
  - Mechanical efficiency
sources:
  - "Agulan, Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump (43 slides): slides 1-25, 38-39"
  - "Agulan, Lesson 2.0 Problem Solving handout: pp. 6-10 (prime movers), pp. 15-16 (sample problems 5-12)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 8 Steam Prime Movers: pp. 453-456"
  - "Mallare, 02.5_Steam Power Plant Cont. v1.1: slides 2-43 (carried over from the superseded 3-Day pack)"
  - "ALCO, PIPE ALCO Book, Steam Engine Nos. 1 to 9 and Steam Turbine Nos. 1 to 10 (PDF pp. 71 to 77, printed pp. 135 to 148)"
status: unread
board-subject: PIPE
tags:
  - Steam-engines-and-turbines
semester: 4th Year - 1st Semester
needs:
  - "[[Steam Generators (Boilers)]]"
  - "[[Introductory Compressible Flow]]"
---

# Steam Prime Movers (Nozzles, Turbines and Engines)

> [!abstract] Overview
> - **Steam prime movers:** the steam turbine and the steam engine, and why the turbine displaced the engine.
> - **Steam nozzles:** nozzle profiles, velocity and continuity relations, nozzle efficiency, and the critical pressure ratio.
> - **Steam turbines:** working principle, classification, impulse versus reaction blading, compounding, and blade velocity diagrams.
> - **Turbine performance:** Capote & Mandawe's nine quantities, from ideal and actual work to the combined thermal and engine efficiencies, and the Willans line.
> - **Steam engines:** terms, classification, volume displacement, indicated and brake power, and the four engine efficiencies.
> - **Worked examples & 3-minute guide:** the eight prime-mover sample problems of the handout, ALCO board items, plus a calculator-ready board-exam solving guide.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump* (NEUST ME 414, 43 slides), slides 1 to 25 and 38 to 39, and pages 6 to 10 and sample problems 5 to 12 of the *Lesson 2.0 Problem Solving* handout (cited as L2.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 8, pp. 453 to 456; Engr. Darren Efren D.C. Mallare, *02.5 Steam Power Plant Cont. v1.1*, slides 2 to 43 (cited as Mallare Deck 2.5). Condenser and feedwater pump material from the same lesson sits in [[Condensers, Cooling Towers and Feedwater Pumps]].

**How to read this pack.** Section 1 places the prime mover in the plant. Section 2 is the nozzle, which is where the turbine's energy conversion begins. Section 3 is the turbine: description, then blading, then performance. Section 4 is the steam engine. Each performance section states the formulas first and then works the handout's problems in full.

**Assumed background.** Steady-flow energy equation for a nozzle and a turbine ([[First Law for Open Systems (Control Volumes)]]); isentropic expansion and isentropic efficiency ([[Entropy]]); the Rankine cycle and its engine efficiency ([[Vapor and Combined Power Cycles]]).

---

## 1. Steam prime movers

High-pressure steam leaves the boiler main header and enters a prime mover bolted to an electric generator or a driven machine, where the steam expands down to condenser or atmospheric pressure before exhausting. In a steam power plant, this prime mover is either a high-speed rotating turbine or a low-speed reciprocating piston engine. Without a properly matched prime mover, boiler enthalpy cannot become shaft torque without severe throttling or exhaust losses.

> [!info] Steam prime mover
> A machine that originates mechanical motion using some natural source of energy, here the energy of steam. All heat engines are prime movers; the steam prime movers are the steam engine and the steam turbine *(Capote & Mandawe p. 453)*.

The two machines extract work from steam in different ways:

| | Steam engine | Steam turbine |
|---|---|---|
| Motion | Reciprocating; a crank converts it to rotation | Continuous rotation |
| How the steam does work | Its pressure acts on a piston in a cylinder (positive displacement) | Its enthalpy is converted to kinetic energy in nozzles, and the jets act on moving blades |
| Speed | Low (below about 100 to over 250 rpm) | High (3000 or 3600 rpm for generator drives) |
| Size range | Small | Up to the largest units built |

In a turbine the conversion of heat energy to work takes place in two stages *(Agulan L2.2, slide 8)*:

1. the available energy of the steam is converted into **kinetic energy**, in the nozzles;
2. the kinetic energy is converted into **mechanical work**, on the moving blades.

![[9.4-00-steam-prime-movers-overview.webp|620]]
*Comparison of the two steam prime movers between boiler header and condenser: the steam turbine (nozzles plus moving blades) and the reciprocating steam engine (piston, cylinder, crosshead, and crank).*

> [!tip] Quick fact
> - **Two steam prime movers:** steam turbine (continuous rotation, 3000 or 3600 rpm for 50/60 Hz generators) and steam engine (positive-displacement reciprocating piston, typically under 100 to 250+ rpm).
> - **Turbine energy conversion:** two steps, enthalpy to kinetic energy in stationary nozzles, then kinetic energy to shaft work on moving blades.

---

## 2. Steam nozzles

Inside a steam turbine, a nozzle is a precision-machined metal passage cut into a stationary diaphragm or bolted into a nozzle block directly upstream of the first moving wheel. High-pressure steam enters at low pipe velocity and accelerates into a high-speed jet aimed at the rotor blades. Choosing the wrong passage profile chokes the mass flow or creates shock losses that waste available enthalpy drop before the steam reaches the blades.

> [!info] Steam nozzle
> A duct or passage of smoothly varying cross-sectional area that converts the heat energy (enthalpy) of steam into kinetic energy. Its shape is designed to make this conversion with the least loss. The cross-section may be circular, rectangular, elliptical or square *(Agulan L2.2, slide 8; Agulan L2.0 PS, p. 8)*.
>
> Nozzles are placed immediately before the moving blades, to produce the high-velocity jets that drive the rotor *(Mallare Deck 2.5, slide 4)*.

![[9.4-02-nozzle-profiles.webp|550]]
*Nozzle passage profiles. Agulan L2.2, slide 8.*

**Applications of nozzles** *(Agulan L2.2, slide 9)*: steam and gas turbines; jet engines; rocket motors; flow measurement (flow nozzles); injectors for pumping water into boilers; and ejectors for removing air from condensers.

![[9.4-04-steam-ejector-nozzle.webp|550]]
*A steam jet ejector: high-pressure steam expands through the motive nozzle, entrains the low-pressure gas or vapor, and the mixture is compressed in the converging-diverging diffuser. Mallare Deck 2.5, slide 4.*

### 2.1 Types of nozzles

*(Agulan L2.2, slides 10 to 11; Agulan L2.0 PS, p. 8; Mallare Deck 2.5, slide 5)*

| Type | Shape | Use |
|---|---|---|
| Convergent | Area decreases continuously from entrance to exit | Back pressure at or above the critical pressure; the steam leaves at most at sonic velocity |
| Divergent | Area increases continuously from entrance to exit | Accelerates flow that is already supersonic; decelerates subsonic flow (diffuser)[^divergent] |
| Convergent-divergent (de Laval) | Area decreases to a throat, then increases to the exit | Back pressure below the critical pressure; accelerates the steam to supersonic velocity; widely used in steam turbines |

![[9.4-03-nozzle-types.webp|650]]
*A convergent and a divergent nozzle (top), and a convergent-divergent nozzle: high-pressure, low-velocity steam enters, the flow is subsonic in the convergent section, sonic at the throat, and supersonic in the divergent section. Agulan L2.2, slide 11.*

As established in [[Introductory Compressible Flow]] (Section 9 covers supersaturation, the Wilson line, and steam critical pressure ratios), a converging passage accelerates the flow only while it is subsonic, and the velocity at the narrowest section cannot exceed the local speed of sound. To go on accelerating below the pressure at which the flow becomes sonic, the passage has to widen: in supersonic flow, velocity rises as the area increases. The narrowest section of a convergent-divergent nozzle, where the flow is sonic, is the **throat**.

> [!tip] Quick fact
> **Convergent nozzle** when the pressure ratio is above the critical ratio (0.577 saturated, 0.546 superheated); **convergent-divergent** below it. A nozzle chokes at the critical ratio.

### 2.2 Nozzle analysis

> [!info] Nozzle exit velocity
> From the steady-flow energy equation with no work, no heat transfer and no change of elevation, $h_1 + \tfrac12 V_1^2 = h_2 + \tfrac12 V_2^2$ *(Mallare Deck 2.5, slide 6)*.
>
> Formula: $V_2 = \sqrt{2000\,(h_1 - h_2) + V_1^2}$; with negligible inlet velocity, $V_2 = 44.72\sqrt{h_1 - h_2}$
>
> Units: $V$ in m/s, $h$ in kJ/kg. The 2000 converts kJ/kg to J/kg ($\tfrac12 V^2$ in J/kg equals $1000\,\Delta h$).
>
> Example: an enthalpy drop of 150 kJ/kg from rest gives $V_2 = 44.72\sqrt{150} = 547.7\ \text{m/s}$.

> [!info] Nozzle efficiency
> The ratio of the actual enthalpy drop to the isentropic enthalpy drop between the same pressures *(Mallare Deck 2.5, slide 6)*.
>
> Formula: $\eta_n = \dfrac{h_1 - h_2'}{h_1 - h_2}$, where $h_2'$ is the actual and $h_2$ the isentropic exit enthalpy.
>
> Units: dimensionless.
>
> Example: the actual exit velocity is $V_2' = 44.72\sqrt{\eta_n (h_1 - h_2)}$; the velocity coefficient $V_2'/V_2$ equals $\sqrt{\eta_n}$.

> [!info] Mass flow (continuity)
> The mass flow through any section is the area times the velocity divided by the specific volume *(Mallare Deck 2.5, slide 6)*.
>
> Formula: $\dot m = \dfrac{A V}{v}$, so $A = \dfrac{\dot m v}{V}$
>
> Units: $\dot m$ in kg/s, $A$ in m², $V$ in m/s, $v$ in m³/kg.

> [!info] Critical pressure ratio
> The ratio of throat pressure to inlet pressure at which the flow at the throat reaches sonic velocity, and the mass flow per unit throat area is a maximum. Lowering the back pressure further does not increase the flow: the nozzle is **choked**.
>
> Formula: $\dfrac{P^*}{P_1} = \left(\dfrac{2}{n+1}\right)^{n/(n-1)}$, with the isentropic index $n = 1.135$ for steam initially dry saturated and $n = 1.3$ for superheated steam.
>
> Units: dimensionless.
>
> Example: $n = 1.135$ gives $P^*/P_1 = 0.577$; $n = 1.3$ gives $0.546$. A convergent nozzle is used when the back pressure is above about $0.55P_1$ to $0.58P_1$; below that, a convergent-divergent nozzle.

> [!example] Worked Example 1. Steam nozzle (Sample Problem 5)
> An ideal steam nozzle receives 7256 kg of steam per hour at 2.7 MPa, dry and saturated, and expands it to an exit pressure of 76.2 mmHg absolute. The pressure at the throat is $0.459P_1$, and the entrance velocity is zero. Determine (a) the quality of the steam at the throat and exit, (b) the specific volume at the throat and exit, (c) the velocity at the throat and exit, and (d) the diameter at the throat and exit *(Agulan L2.0 PS, p. 15; Mallare Deck 2.5, slides 7 to 10)*.[^throat-ratio]
>
> **Given:** $\dot m = 7256/3600 = 2.0156\ \text{kg/s}$; $P_1 = 2700\ \text{kPa}$, $x_1 = 1$; $P_t = (0.459)(2700) = 1239.3\ \text{kPa}$; $P_2 = (76.2)(101.325/760) = 10.159\ \text{kPa}$
>
> **Inlet**, saturated vapor at 2700 kPa (Table A-5):
>
> | $P$ (kPa) | $h_g$ | $s_g$ |
> |---|---|---|
> | 2500 | 2801.9 | 6.2558 |
> | **2700** | **2802.42** | **6.2277** |
> | 3000 | 2803.2 | 6.1856 |
>
> $f = \dfrac{2700 - 2500}{3000 - 2500} = 0.4$; $\quad h_1 = 2802.42\ \text{kJ/kg}$, $\ s_1 = 6.2277\ \text{kJ/kg·K}$
>
> **Throat**, 1239.3 kPa, $s_t = s_1$ (Table A-5):
>
> | $P$ (kPa) | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ | $v_f$ | $v_g$ |
> |---|---|---|---|---|---|---|
> | 1200 | 798.33 | 1985.4 | 2.2159 | 4.3058 | 0.001138 | 0.16326 |
> | **1239.3** | **804.72** | **1980.09** | **2.2296** | **4.2810** | **0.001140** | **0.15852** |
> | 1300 | 814.59 | 1971.9 | 2.2508 | 4.2428 | 0.001144 | 0.15119 |
>
> $f = \dfrac{1239.3 - 1200}{1300 - 1200} = 0.393$
>
> $x_t = \dfrac{s_1 - s_f}{s_{fg}} = \dfrac{6.2277 - 2.2296}{4.2810} = 0.9339$
>
> $v_t = v_f + x_t(v_g - v_f) = 0.001140 + (0.9339)(0.15852 - 0.001140) = 0.14812\ \text{m}^3/\text{kg}$
>
> $h_t = h_f + x_t h_{fg} = 804.72 + (0.9339)(1980.09) = 2653.95\ \text{kJ/kg}$
>
> $V_t = \sqrt{2000(h_1 - h_t)} = \sqrt{2000(2802.42 - 2653.95)} = 544.9\ \text{m/s}$
>
> $A_t = \dfrac{\dot m v_t}{V_t} = \dfrac{(2.0156)(0.14812)}{544.9} = 5.478 \times 10^{-4}\ \text{m}^2$
>
> $D_t = \sqrt{\dfrac{4A_t}{\pi}} = \sqrt{\dfrac{4(5.478 \times 10^{-4})}{\pi}} = 0.02641\ \text{m} = 26.4\ \text{mm}$
>
> **Exit**, 10.159 kPa, $s_2 = s_1$ (Table A-5):
>
> | $P$ (kPa) | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ | $v_f$ | $v_g$ |
> |---|---|---|---|---|---|---|
> | 10 | 191.81 | 2392.1 | 0.6492 | 7.4996 | 0.001010 | 14.670 |
> | **10.159** | **192.90** | **2391.47** | **0.6526** | **7.4917** | **0.001010** | **14.522** |
> | 15 | 225.94 | 2372.3 | 0.7549 | 7.2522 | 0.001014 | 10.020 |
>
> $f = \dfrac{10.159 - 10}{15 - 10} = 0.0318$
>
> $x_2 = \dfrac{6.2277 - 0.6526}{7.4917} = 0.7442$
>
> $v_2 = 0.001010 + (0.7442)(14.522 - 0.001010) = 10.807\ \text{m}^3/\text{kg}$
>
> $h_2 = 192.90 + (0.7442)(2391.47) = 1972.57\ \text{kJ/kg}$
>
> $V_2 = \sqrt{2000(2802.42 - 1972.57)} = 1288.3\ \text{m/s}$
>
> $A_2 = \dfrac{(2.0156)(10.807)}{1288.3} = 0.016908\ \text{m}^2$
>
> $D_2 = \sqrt{\dfrac{4(0.016908)}{\pi}} = 0.1467\ \text{m} = 146.7\ \text{mm}$
>
> > [!success] Answer
> > | | Throat | Exit |
> > |---|---|---|
> > | (a) Quality | 0.9339 | 0.7442 |
> > | (b) Specific volume, m³/kg | 0.14812 | 10.807 |
> > | (c) Velocity, m/s | 544.9 | 1288.3 |
> > | (d) Diameter, mm | 26.4 | 146.7 |
>
> The steam enters dry and leaves 26 % wet: an isentropic expansion of saturated steam carries it into the wet region, which is also why the last stages of a turbine run in wet steam. The exit area is 31 times the throat area, the divergent section of the nozzle at work.

> [!tip] Quick fact
> The 2000 in $V = \sqrt{2000\,\Delta h}$ comes from kJ to J and the factor $\tfrac12$.

---

## 3. Steam turbines

A utility steam turbine is a heavy split steel casing enclosing a horizontal rotor shaft fitted with successive wheels of curved steel blades, bolted directly to a synchronous generator at the coupling end. Blade height increases sharply from the compact high-pressure inlet to the wide low-pressure exhaust because steam specific volume grows more than a hundredfold during expansion. Moisture droplets in the last wet stages erode blade leading edges if exhaust quality drops too far, which limits allowable stage moisture.

> [!info] Steam turbine
> A prime mover that converts the heat energy of steam into work on a revolving shaft, using the principles of fluid acceleration in jet and vane machinery *(Capote & Mandawe p. 453; Mallare Deck 2.5, slide 17)*. It converts part of the energy of the steam, evidenced by its high temperature and pressure, into mechanical power and in turn into electrical power *(Agulan L2.2, slide 4)*.

**Working principle** *(Agulan L2.2, slides 4 to 5; Agulan L2.0 PS, p. 6)*. The steam from the boiler expands in a nozzle and leaves as a high-velocity jet. The jet strikes the moving blades (vanes or buckets) mounted on a disc on the shaft, and its direction of motion is changed. The change of momentum of the steam gives rise to a force on the blades, and the motive power of the turbine is the rate of change of momentum of the jet. The conversion of energy in the blades takes place by impulse, by reaction, or by both.

![[9.4-01-steam-turbine-principle.webp|600]]
*A multistage steam turbine: the steam passes through successive rows of fixed and moving blades of increasing size, and the rotor drives the generator. Agulan L2.2, slide 6.*

### 3.1 Classification of steam turbines

*(Agulan L2.2, slides 12 to 13; Agulan L2.0 PS, pp. 6 to 7)*

| Criterion | Classes |
|---|---|
| Action of the steam (principle of operation) | Impulse; reaction; combination of impulse and reaction |
| Direction of flow | **Axial**: the steam flows along the axis of the shaft (all large turbines). **Radial**: the steam flows radially; the Ljungström type has two discs turning in opposite directions on two shafts end to end, each driving its own generator. **Tangential**: the steam flows tangentially |
| Number of stages | Single-stage; multistage |
| Steam pressure at inlet | Low; medium; high; supercritical |
| Method of governing | **Throttle**: the steam flow is controlled by throttling at the main stop valve. **Nozzle**: groups of nozzles are opened or closed. **By-pass**: at overload, steam is admitted to a later stage, by-passing the first stages |
| Usage | Stationary, constant speed (generator drives); stationary, variable speed (pump, compressor and fan drives); non-stationary (marine propulsion) |

### 3.2 Impulse and reaction turbines

> [!info] Impulse turbine
> The steam jets are directed at bucket-shaped moving blades. The pressure drop, and the whole acceleration of the steam, takes place in the fixed nozzles; the moving blades only change the direction of the jet, and the steam gives up its kinetic energy to them. The passage between two moving blades has a constant cross-section, so the pressure is the same on both sides of the moving blades. Impulse turbines are also called **constant-pressure turbines** *(Agulan L2.2, slide 14)*.

> [!info] Reaction turbine
> The moving blades are shaped like airfoils, and the passages between them narrow from inlet to exit, so that they act as nozzles. As the steam passes through them its velocity relative to the blades increases and its pressure falls, just as in the fixed blades; the pressure falls in both the fixed and the moving blades. The steam leaving the moving blades as a jet exerts a reaction force on them, which adds to the turning moment on the rotor *(Agulan L2.2, slide 14)*.

![[9.4-07-impulse-vs-reaction-schematic.webp|550]]
*Impulse turbine (fixed nozzles, moving buckets) and reaction turbine (the moving blades are rotating nozzles), with the steam pressure and velocity through each. Mallare Deck 2.5, slide 17.*

![[9.4-08-impulse-vs-reaction-pressure-velocity.webp|450]]
*Pressure and velocity of the steam through the fixed and moving blades of an impulse and a reaction stage. Agulan L2.2, slide 15.*

![[9.4-09-impulse-vs-reaction-blades.webp|550]]
*Impulse blades (symmetrical, bucket-shaped) and reaction blades (airfoil-shaped). Agulan L2.2, slide 16.*

Comparison of impulse and reaction turbines *(Agulan L2.2, slides 17 to 18; Agulan L2.0 PS, p. 7)*:

| No. | Impulse turbine | Reaction turbine |
|---|---|---|
| 1 | The steam expands completely, from high to low pressure, in the nozzles before it enters the moving blades | The high-pressure steam expands continuously in both the fixed and the moving blades |
| 2 | The symmetrical profile of the moving blades gives a passage of uniform section, so the steam does not expand between them | The asymmetrical profiles of both fixed and moving blades give passages of varying section, so the steam expands between them |
| 3 | The pressure is the same at both ends of the moving blades and while the steam passes over them | The pressure differs at the two ends of the fixed and of the moving blades, and while the steam passes over them |
| 4 | The large pressure drop in the nozzles gives high steam velocities and high rotor speeds | The small pressure drop in each row gives lower steam and rotor speeds |
| 5 | Fewer stages, each with a large pressure drop, so the turbine is comparatively small for a given output | More stages, each with a small pressure drop, so the turbine is larger for a given output |
| 6 | Less space per unit power | More space per unit power |
| 7 | Suited to small outputs as a single-stage machine[^impulse-size] | Suited to medium and large outputs |
| 8 | Compounding is needed to reduce the high rotor speed | The speeds are lower, and the stages already divide the pressure drop |

> [!info] Degree of reaction
> The fraction of the enthalpy drop of a stage that takes place in the moving blades.
>
> Formula: $R = \dfrac{\Delta h_{\text{moving blades}}}{\Delta h_{\text{moving}} + \Delta h_{\text{fixed}}}$
>
> Units: dimensionless.
>
> Example: $R = 0$ for a pure impulse stage; $R = 0.5$ for the Parsons (50 % reaction) stage, in which the fixed and moving blades have the same profile and share the enthalpy drop equally.

**Compounding.** A single impulse stage that expands steam from boiler to condenser pressure produces a jet of 1000 m/s or more, and to use that jet efficiently the blades would have to move at about half its speed, too fast for any rotor. Compounding divides the work among several rows:

| Arrangement | How the energy is divided | Named type |
|---|---|---|
| Single-stage impulse | One set of nozzles and one row of moving blades; very high speed | De Laval |
| Velocity compounding | One set of nozzles; the jet passes through two or more rows of moving blades, with fixed guide blades between them that redirect it | Curtis |
| Pressure compounding | Several impulse stages in series, each with its own nozzles; the pressure drop is divided among them | Rateau |
| Pressure-velocity compounding | Several stages, each velocity compounded | Curtis-Rateau |
| Reaction staging | Many rows of fixed and moving blades, each taking a small pressure drop | Parsons |

![[9.4-05-impulse-turbine-de-laval.webp|400]]
*Single-stage impulse (de Laval) turbine: the steam jets from the nozzles act on the buckets of one wheel. Mallare Deck 2, slide 13.*

![[9.4-06-impulse-turbine-stages.webp|400]]
*A multistage impulse turbine driving a generator, with the steam entering through the nozzle at the left. Mallare Deck 2.5, slide 4.*

![[9.4-19-turbine-blades.webp|450]]
*Moving blades of a turbine rotor. Mallare Deck 2, slide 13.*

> [!tip] Quick fact
> - Impulse turbine: constant pressure across the moving blades. Reaction turbine: pressure falls across both fixed and moving blades.
> - Parsons = 50 % reaction; de Laval = single-stage impulse; Curtis = velocity compounded; Rateau = pressure compounded.

### 3.3 The blade velocity diagram

The work done on a moving blade comes from the change in the tangential (whirl) component of the steam velocity. With the blade moving at speed $U$ and the steam entering at absolute velocity $V_1$ at an angle $\alpha_1$ to the direction of blade motion, the velocity triangles at inlet and exit relate the absolute velocities $V$ to the velocities $V_r$ relative to the blade.

> [!info] Blade work and blade efficiency
> Blade work per kilogram of steam is the blade speed times the change in whirl velocity. Blade (diagram) efficiency is the blade work divided by the kinetic energy of the jet supplied to the blades.
>
> Formula: $w_b = U\,\Delta V_w$; $\quad \eta_b = \dfrac{w_b}{V_1^2/2} = \dfrac{2U\,\Delta V_w}{V_1^2}$
>
> For a single impulse stage with symmetrical, frictionless blades ($\beta_2 = \beta_1$, $V_{r2} = V_{r1}$): $\Delta V_w = 2(V_1\cos\alpha_1 - U)$, so $\eta_b = 4\rho(\cos\alpha_1 - \rho)$ with $\rho = U/V_1$.
>
> Units: $w_b$ in J/kg with velocities in m/s; $\eta_b$ dimensionless.
>
> Example: $\eta_b$ is greatest at $\rho = \tfrac12\cos\alpha_1$, where $\eta_{b,\max} = \cos^2\alpha_1$; for $\alpha_1 = 20°$, $\eta_{b,\max} = 0.883$ at $U = 0.470\,V_1$.

![[9.4-10-velocity-triangles.webp|650]]
*Inlet and exit velocity triangles for the symmetrical impulse blade of Worked Example 2 (drawn to scale).*

> [!example] Worked Example 2. Impulse blade (Sample Problem 9)
> Steam enters the blades of a single-stage impulse turbine with a velocity of 1250 m/s at an angle of 20° with the direction of blade motion. The blade speed is 244 m/s. The blades are frictionless and symmetrical, and the steam consumption is 13,065 kg/h. Determine (a) the absolute velocity of the steam leaving the blades, (b) the blade power, and (c) the blade efficiency *(Agulan L2.0 PS, p. 16)*.
>
> **Given:** $V_1 = 1250\ \text{m/s}$, $\alpha_1 = 20°$, $U = 244\ \text{m/s}$, $\dot m = 13{,}065/3600 = 3.6292\ \text{kg/s}$
>
> **Inlet triangle**
>
> $V_{w1} = V_1\cos\alpha_1 = (1250)\cos 20° = 1174.62\ \text{m/s}$
>
> $V_{f1} = V_1\sin\alpha_1 = (1250)\sin 20° = 427.53\ \text{m/s}$
>
> $V_{r1} = \sqrt{(V_{w1} - U)^2 + V_{f1}^2} = \sqrt{(1174.62 - 244)^2 + 427.53^2} = 1024.12\ \text{m/s}$
>
> $\beta_1 = \tan^{-1}\dfrac{V_{f1}}{V_{w1} - U} = \tan^{-1}\dfrac{427.53}{930.62} = 24.67°$
>
> **Exit triangle** (symmetrical, frictionless: $\beta_2 = 24.67°$, $V_{r2} = 1024.12\ \text{m/s}$, directed backward relative to the blade)
>
> $V_{r2}\cos\beta_2 = 930.62\ \text{m/s}$ (backward); $\quad V_{f2} = V_{r2}\sin\beta_2 = 427.53\ \text{m/s}$
>
> $V_{w2} = V_{r2}\cos\beta_2 - U = 930.62 - 244 = 686.62\ \text{m/s}$ (backward)
>
> **(a) Absolute exit velocity**
>
> $V_2 = \sqrt{V_{w2}^2 + V_{f2}^2} = \sqrt{686.62^2 + 427.53^2}$
>
> $V_2 = 808.8\ \text{m/s}$, at $\tan^{-1}(427.53/686.62) = 31.9°$ to the direction opposite to blade motion
>
> **(b) Blade power**
>
> $\Delta V_w = V_{w1} + V_{w2} = 1174.62 + 686.62 = 1861.24\ \text{m/s}$
>
> $w_b = U\,\Delta V_w = (244)(1861.24) = 454{,}142\ \text{J/kg} = 454.14\ \text{kJ/kg}$
>
> $P_b = \dot m\,w_b = (3.6292\ \text{kg/s})(454.14\ \text{kJ/kg})$
>
> $P_b = 1648.2\ \text{kW}$
>
> **(c) Blade efficiency**
>
> $\eta_b = \dfrac{2U\,\Delta V_w}{V_1^2} = \dfrac{2(244)(1861.24)}{1250^2}$
>
> $\eta_b = 0.5813$
>
> Check: $\rho = 244/1250 = 0.1952$; $4\rho(\cos\alpha_1 - \rho) = 4(0.1952)(0.9397 - 0.1952) = 0.5813$
>
> > [!success] Answer
> > (a) $V_2 = 808.8\ \text{m/s}$; (b) $P_b = 1648.2\ \text{kW}$; (c) $\eta_b = 58.13\ \%$.
>
> The blade speed is well below the optimum of $0.470 \times 1250 = 587\ \text{m/s}$, so the steam leaves with 42 % of its kinetic energy unused. A single wheel cannot run at the optimum with a jet of 1250 m/s, which is the reason for velocity compounding.

> [!tip] Quick fact
> Blade efficiency peaks at $U = \tfrac12 V_1\cos\alpha_1$, where $\eta_{b,\max} = \cos^2\alpha_1$.

### 3.4 Advantages of the steam turbine over the steam engine

*(Agulan L2.2, slide 7; Agulan L2.0 PS, pp. 7 to 8)*

1. **Compact footprint:** It requires far less floor space per kilowatt than a reciprocating unit of equal output.
2. **Simple rotating mechanism:** Because it has no piston, piston rod, crosshead, or crank links, operation is quiet, balanced, and free of reciprocating inertia forces.
3. **High overload capacity:** Opening bypass or overload nozzles lets the turbine carry sustained overloads without stalling.
4. **Wide capacity range:** Units scale from a few horsepower in mechanical drives up to the largest central-station generators in service.[^200k]
5. **Oil-free exhaust:** Steam never touches lubricated cylinder walls, so no internal cylinder lubrication is needed and oil does not foul the condensate or boiler tubes.
6. **Sustained steam economy:** Without piston rings wearing against cylinder bores, steam consumption does not climb noticeably with years of service.
7. **Uniform torque:** Continuous steam admission delivers smooth torque around the entire revolution, so the rotor needs no heavy flywheel.
8. **High operating speed:** Turbines run directly at 3000 or 3600 rpm for 50 Hz or 60 Hz alternators without speed-increasing gears.
9. **Higher thermodynamic efficiency:** Large pressure ratios down to low condenser vacuum are handled without excessive cylinder condensation losses.

### 3.5 Performance of steam turbines

![[9.4-11-turbine-in-rankine-plant.webp|600]]
*The turbine as a control volume in the steam plant: steam enters at state 1 ($P_1$, $T_1$), leaves at state 2 ($P_2$, $x_2$) to the condenser, and delivers $\dot W_{\text{turbine}}$. Agulan L2.2, slide 38.*

**Notation** *(Capote & Mandawe pp. 453 to 454)*. $\dot m_s$ is the steam flow; $h_1$ the enthalpy entering; $h_2$ the enthalpy after **isentropic** expansion to the exhaust pressure; $h_{2a}$ the enthalpy after the **actual** expansion; $h_{f2}$ the enthalpy of saturated liquid at the exhaust pressure.

![[9.4-12-hs-ideal-actual-expansion.webp|450]]
*Ideal (isentropic, 1 to 2) and actual (1 to 2a) expansion on the h-s diagram; the actual expansion ends at a higher enthalpy and entropy. Capote & Mandawe p. 455.*

| No. | Quantity | Formula |
|---|---|---|
| 1 | Ideal turbine work | $W_{ti} = \dot m_s(h_1 - h_2)$ |
| 2 | Actual turbine work | $W_{ta} = \dot m_s(h_1 - h_{2a})$; with a stage efficiency $e_s$ given, $W_{ta} = \dot m_s(h_1 - h_2)\,e_s$[^capote-stage] |
| 3 | Turbine power output | $P_t = \dot m_s(h_1 - h_2)\,e_t$, with $e_t$ the turbine efficiency |
| 4 | Electrical (generator) efficiency | $e_g = \dfrac{\text{Generator output}}{\text{Turbine output}}$ |
| 5 | Brake thermal efficiency | $e_{tb} = \dfrac{\text{Turbine output}}{\dot m_s(h_1 - h_{f2})} = \dfrac{(h_1 - h_2)e_t}{h_1 - h_{f2}}$ |
| 6 | Combined (overall) thermal efficiency | $e_{tc} = \dfrac{\text{Generator output}}{\dot m_s(h_1 - h_{f2})} = \dfrac{(h_1 - h_2)e_t e_g}{h_1 - h_{f2}}$ |
| 7 | Ideal Rankine thermal efficiency | $e_{r} = \dfrac{h_1 - h_2}{h_1 - h_{f2}}$ |
| 8 | Brake engine efficiency | $e_{eb} = \dfrac{\text{Brake power}}{\dot m_s(h_1 - h_2)}$ |
| 9 | Combined (overall) engine efficiency | $e_{ec} = \dfrac{\text{Generator output}}{\dot m_s(h_1 - h_2)}$ |

*(Capote & Mandawe pp. 453 to 454; Mallare Deck 2.5, slide 18)*

The table has two families. The **thermal** efficiencies (5, 6, 7) divide by $h_1 - h_{f2}$, the heat needed to make the steam from condensate at the exhaust pressure: they compare the output with the heat supplied. The **engine** efficiencies (8, 9) divide by $h_1 - h_2$, the isentropic work between the same pressures: they compare the output with what a perfect turbine would give, and say nothing about the heat. The two families are linked by the Rankine efficiency: thermal efficiency $=$ engine efficiency $\times\ e_r$ (for the same numerator). The pump work is neglected throughout, which is why $h_{f2}$, the condensate enthalpy, stands in for the feedwater enthalpy.

> [!example] Worked Example 3. Actual exhaust state from the stage efficiency (Sample Problem 6)
> A steam turbine with 90 % stage efficiency receives steam at 7 MPa and 550 °C and exhausts at 20 kPa. Determine (a) the actual exhaust enthalpy, (b) the actual turbine work, and (c) the quality of the exhaust *(Agulan L2.0 PS, p. 15; Mallare Deck 2.5, slides 32 to 34)*.
>
> **Inlet**, 7 MPa and 550 °C (Table A-6): $h_1 = 3531.6\ \text{kJ/kg}$, $s_1 = 6.9507\ \text{kJ/kg·K}$
>
> **Exhaust saturation properties**, 20 kPa (Table A-5): $h_f = 251.42$, $h_{fg} = 2357.5\ \text{kJ/kg}$; $s_f = 0.8320$, $s_{fg} = 7.0752\ \text{kJ/kg·K}$
>
> **Isentropic expansion**
>
> $x_2 = \dfrac{s_1 - s_f}{s_{fg}} = \dfrac{6.9507 - 0.8320}{7.0752} = 0.8648$
>
> $h_2 = h_f + x_2 h_{fg} = 251.42 + (0.8648)(2357.5) = 2290.21\ \text{kJ/kg}$
>
> $w_{ti} = h_1 - h_2 = 3531.6 - 2290.21 = 1241.39\ \text{kJ/kg}$
>
> **(b) Actual turbine work**
>
> $w_{ta} = e_s\,w_{ti} = (0.90)(1241.39) = 1117.25\ \text{kJ/kg}$
>
> **(a) Actual exhaust enthalpy**
>
> $h_{2a} = h_1 - w_{ta} = 3531.6 - 1117.25 = 2414.35\ \text{kJ/kg}$
>
> **(c) Actual exhaust quality**
>
> $x_{2a} = \dfrac{h_{2a} - h_f}{h_{fg}} = \dfrac{2414.35 - 251.42}{2357.5} = 0.9175$
>
> > [!success] Answer
> > (a) $h_{2a} = 2414.35\ \text{kJ/kg}$; (b) $w_{ta} = 1117.25\ \text{kJ/kg}$; (c) $x_{2a} = 91.75\ \%$.[^ps6-props]
>
> The actual exhaust is drier than the isentropic exhaust (91.75 % against 86.48 %). The friction of the real expansion reheats the steam, so it ends with more enthalpy and entropy at the same pressure; an actual expansion always ends to the right of the isentropic one on the h-s diagram.

> [!example] Worked Example 4. Turbine-generator efficiencies
> The turbine of Worked Example 3 passes 10 kg/s of steam and drives a generator of 96 % efficiency. Find the turbine output, the generator output, the ideal Rankine, brake thermal and combined thermal efficiencies, and the brake and combined engine efficiencies.
>
> **Given:** $h_1 = 3531.6$, $h_2 = 2290.21$, $h_{f2} = 251.42\ \text{kJ/kg}$; $e_t = 0.90$; $e_g = 0.96$; $\dot m_s = 10\ \text{kg/s}$
>
> $P_t = \dot m_s(h_1 - h_2)e_t = (10)(1241.39)(0.90) = 11{,}172.5\ \text{kW}$
>
> $P_g = e_g P_t = (0.96)(11{,}172.5) = 10{,}725.6\ \text{kW}$
>
> $h_1 - h_{f2} = 3531.6 - 251.42 = 3280.18\ \text{kJ/kg}$
>
> $e_r = \dfrac{h_1 - h_2}{h_1 - h_{f2}} = \dfrac{1241.39}{3280.18} = 0.3785$
>
> $e_{tb} = \dfrac{P_t}{\dot m_s(h_1 - h_{f2})} = \dfrac{11{,}172.5}{(10)(3280.18)} = 0.3406$
>
> $e_{tc} = \dfrac{P_g}{\dot m_s(h_1 - h_{f2})} = \dfrac{10{,}725.6}{(10)(3280.18)} = 0.3270$
>
> $e_{eb} = \dfrac{P_t}{\dot m_s(h_1 - h_2)} = \dfrac{11{,}172.5}{(10)(1241.39)} = 0.9000$
>
> $e_{ec} = \dfrac{P_g}{\dot m_s(h_1 - h_2)} = \dfrac{10{,}725.6}{(10)(1241.39)} = 0.8640$
>
> > [!success] Answer
> > $P_t = 11{,}172.5\ \text{kW}$; $P_g = 10{,}725.6\ \text{kW}$; $e_r = 37.85\ \%$; $e_{tb} = 34.06\ \%$; $e_{tc} = 32.70\ \%$; $e_{eb} = 90.00\ \%$; $e_{ec} = 86.40\ \%$.
>
> Check: $e_{tc} = e_r\,e_t\,e_g = (0.3785)(0.90)(0.96) = 0.3270$. Each efficiency is one ratio in the chain from the heat supplied to the electricity delivered.

> [!example] Worked Example 5. Turbine power from the steady-flow energy equation (Sample Problem 7)
> A steam turbine receives 32 kg of steam per minute with an enthalpy of 3714 kJ/kg and a velocity of 30 m/s. The steam leaves at 27 m/s with an enthalpy of 3064 kJ/kg. The radiation loss is 88,620 kJ/h. Find the output in kW *(Agulan L2.0 PS, p. 15; Mallare Deck 2.5, slides 35 to 37)*.
>
> **Given:** $\dot m = 32/60 = 0.5333\ \text{kg/s}$; $\dot Q_{\text{loss}} = 88{,}620/3600 = 24.617\ \text{kW}$
>
> **Energy balance** (heat lost from the casing, elevation change neglected)
>
> $\dot W = \dot m\left[(h_1 - h_2) + \dfrac{V_1^2 - V_2^2}{2000}\right] - \dot Q_{\text{loss}}$
>
> $h_1 - h_2 = 3714 - 3064 = 650\ \text{kJ/kg}$
>
> $\dfrac{V_1^2 - V_2^2}{2000} = \dfrac{30^2 - 27^2}{2000} = 0.0855\ \text{kJ/kg}$
>
> $\dot W = (0.5333)(650 + 0.0855) - 24.617$
>
> $\dot W = 346.71 - 24.62 = 322.10\ \text{kW}$
>
> > [!success] Answer
> > $\dot W = 322.1\ \text{kW}$
>
> The kinetic energy term is one part in 7600 of the enthalpy drop. Velocities at the inlet and outlet connections of a turbine are small; the large velocities exist only inside the nozzle and blade passages.

> [!tip] Quick fact
> - Thermal efficiencies divide by $h_1 - h_{f2}$; engine efficiencies by $h_1 - h_2$.
> - Apply an efficiency to the **isentropic** drop, never to an actual drop. The actual exhaust quality is higher than the isentropic one.

> [!example] Worked Example A1. Turbine power with kinetic energy and heat loss (ALCO)
> A steam turbine receives 5000 kg/h of steam at 5 MPa and 400 °C with a velocity of 25 m/s. It leaves at 0.006 MPa and 85 % quality with a velocity of 20 m/s. The radiation loss is 10,000 kJ/h. Find the kW developed. *(ALCO, Steam Turbine No. 1, p. 142)*
>
> **Table values printed in the book.** At 5 MPa and 400 °C: $h_1 = 3195.7\ \text{kJ/kg}$. At 0.006 MPa: $h_f = 151.53$, $h_{fg} = 2415.9\ \text{kJ/kg}$.
>
> **Exit enthalpy**
>
> $h_2 = 151.53 + (0.85)(2415.9) = 2205.05\ \text{kJ/kg}$
>
> **Energy balance** (steady flow, no change of elevation): $\dot m\left(h_1 + \dfrac{V_1^2}{2}\right) = \dot m\left(h_2 + \dfrac{V_2^2}{2}\right) + \dot Q_{loss} + \dot W$
>
> $\dot m = \dfrac{5000}{3600} = 1.3889\ \text{kg/s}$; $\quad \dot Q_{loss} = \dfrac{10{,}000}{3600} = 2.778\ \text{kW}$
>
> Kinetic energy change: $\dot m\dfrac{V_1^2 - V_2^2}{2(1000)} = (1.3889)\dfrac{25^2 - 20^2}{2000} = 0.156\ \text{kW}$
>
> $\dot W = 1.3889\,(3195.7 - 2205.05) + 0.156 - 2.778$
>
> $\dot W = 1375.91 + 0.156 - 2.778 = 1373.29\ \text{kW}$
>
> > [!success] Answer
> > 1373.29 kW.
>
> The kinetic energy term is 0.16 kW out of 1373, and the heat loss 2.8 kW. Both are under 0.3 %, so they test the energy equation without changing the choice.

> [!example] Worked Example A2. Power of an extraction turbine and condenser plant (ALCO, ME Board Apr. 1987)
> An industrial power plant requires 1.5 kg of dry saturated steam per second at 165 °C for heating purposes. This steam may be supplied from an extraction turbine which receives steam at 4 MPa and 380 °C and is exhausted to the condenser at the rate of 0.8 kg of steam per second at 0.0034 MPa while rejecting 1400 kW to the cooling water. If the mechanical-electrical efficiency is 95 % and the heat loss in the turbine casing is 10 kW, calculate the power generated by the plant. *(ALCO, Steam Turbine No. 2, p. 143)*
>
> **Table values printed in the book**
>
> 4 MPa and 380 °C: $h_1 = 3165.9$. Dry saturated steam at 165 °C: $h_2 = h_g = 2763.5$. Condensate at 0.0034 MPa: $h_3 = h_f = 109.84\ \text{kJ/kg}$.
>
> **Mass balance:** $\dot m_1 = 1.5 + 0.8 = 2.3\ \text{kg/s}$
>
> **Energy balance** on the turbine and condenser together (the 1400 kW leaves with the cooling water, the 0.8 kg/s leaves as saturated liquid, the 1.5 kg/s leaves as process steam):
>
> $\dot m_1 h_1 = \dot m_2 h_2 + \dot m_3 h_3 + \dot Q_{casing} + \dot Q_{cooling} + \dot W$
>
> $(2.3)(3165.9) = (1.5)(2763.5) + (0.8)(109.84) + 10 + 1400 + \dot W$
>
> $7281.57 = 4145.25 + 87.87 + 10 + 1400 + \dot W$
>
> $\dot W = 1638.45\ \text{kW}$ (turbine shaft)
>
> **Generator output:** $(1638.45)(0.95) = 1556.5\ \text{kW}$
>
> > [!success] Answer
> > 1556.5 kW (choice B).
>
> The system boundary encloses the turbine and the condenser, so the condenser's 1400 kW appears in the balance and the exhaust steam does not. Drawing the boundary around the turbine alone would need the exhaust enthalpy, which the stem does not give.

> [!tip] Quick fact (ALCO steam turbine balances and Willans line)
> - **Turbine energy balance:** $\dot W = \dot m(h_1 - h_2) + \Delta KE - \dot Q_{loss}$. With an extraction, $\dot W = \dot m_1 h_1 - \dot m_2 h_2 - \dot m_3 h_3$.
> - **Choose the boundary first.** If it includes the condenser, the cooling-water heat is in the balance and the exhaust enthalpy is not needed.
> - **Willans line at a load:** substitute the load in kW, not the percent (ALCO Steam Turbine No. 8: 70 % of 6000 kW is 4200 kW, so $5.5(4200) + 3000 = 26{,}100$ kg/h).

### 3.6 The Willans line

> [!info] Willans line (Willans' law)
> When the output of a turbine or engine is varied by throttling alone, its steam consumption varies linearly with its output. The straight line of steam consumption against load does not pass through the origin: at zero load the machine still uses steam to overcome its friction and losses *(Mallare Deck 2.5, slide 19)*.
>
> Formula: $\dot m_s = a\,P + b$
>
> Units: $\dot m_s$ in kg/h; $P$ (load) in kW; slope $a$ in kg/kWh; $b$ = no-load steam consumption, kg/h.
>
> Example: see Worked Example 6.

![[9.4-13-willans-line.webp|550]]
*Willans line of a large turbine: steam flow against load, with the no-load flow (350 t/h) and the extension of the line to the load axis (−130 MW), which represents the losses. Mallare Deck 2.5, slide 19.*

The **steam rate** (steam consumption per kWh) is $\dot m_s/P = a + b/P$. It falls as the load rises, because the fixed no-load consumption $b$ is spread over more output; a throttle-governed turbine is least economical at light load.

> [!example] Worked Example 6. Willans line of a turbine-generator (Sample Problem 8)
> A small steam turbine-generator plant of 5000 kW capacity has a full-load steam rate of 6.0 kg/kWh. The no-load steam consumption may be taken as 10 % of the full-load steam consumption. (a) Write the equation of the Willans line. (b) Calculate the hourly steam consumption at 60 % of rated load *(Agulan L2.0 PS, p. 15; Mallare Deck 2.5, slides 38 to 43)*.
>
> **Full-load and no-load consumption**
>
> $\dot m_{FL} = (5000\ \text{kW})(6.0\ \text{kg/kWh}) = 30{,}000\ \text{kg/h}$
>
> $\dot m_0 = (0.10)(30{,}000) = 3000\ \text{kg/h}$
>
> **(a) Willans line** through $(0, 3000)$ and $(5000, 30{,}000)$
>
> $a = \dfrac{30{,}000 - 3000}{5000 - 0} = 5.4\ \text{kg/kWh}$
>
> $\dot m_s = 5.4P + 3000$
>
> **(b) At 60 % load**
>
> $P = (0.60)(5000) = 3000\ \text{kW}$
>
> $\dot m_s = (5.4)(3000) + 3000 = 19{,}200\ \text{kg/h}$
>
> > [!success] Answer
> > (a) $\dot m_s = 5.4P + 3000$ (kg/h, with $P$ in kW); (b) 19,200 kg/h.
>
> The steam rate at 60 % load is $19{,}200/3000 = 6.4\ \text{kg/kWh}$, against 6.0 at full load.

![[9.4-14-willans-line-example.webp|650]]
*Willans line of Worked Example 6, through (0, 3000) and passing (3000, 19 200). Mallare Deck 2.5, slide 43.*

> [!tip] Quick fact
> The Willans line has a **positive intercept**; the steam rate is not constant with load.

---

## 4. Steam engines

A reciprocating steam engine consists of a heavy cast-iron cylinder bolted to a frame, a piston that seals against the cylinder bore, and a piston rod passing through a steam-tight stuffing box to a sliding crosshead. A connecting rod links the crosshead to the crankshaft, while a massive cast-iron flywheel stores rotational inertia to carry the crank smoothly past dead centers. Because the cylinder alternately heats during steam admission and cools during exhaust, cylinder condensation limits practical expansion ratios compared with a turbine.

> [!info] Steam engine
> A device that converts the heat of steam into work, generally by means of a positive-displacement piston and cylinder mechanism *(Capote & Mandawe p. 454)*. Steam from the boiler enters the cylinder and acts on the piston, which reciprocates; the heat energy of the steam is converted into mechanical work, which the crank delivers as shaft power. Hence the name **reciprocating steam engine** *(Agulan L2.2, slide 19; Agulan L2.0 PS, p. 9)*.

![[9.4-15-steam-engine.webp|550]]
*Reciprocating steam engine: steam enters the cylinder through the valve, the piston drives the crank through the piston rod and connecting rod, and the exhaust leaves. Agulan L2.2, slide 20.*

![[9.4-16-double-acting-engine.webp|500]]
*Double-acting engine: steam acts on both faces of the piston in turn. Mallare Deck 2.5, slide 13.*

![[9.4-17-slide-valve-engine.webp|500]]
*Steam engine with a slide valve in the steam chest, which admits steam to each end of the cylinder in turn and releases the exhaust. Mallare Deck 2.5, slide 13.*

### 4.1 Terms and instruments

*(Agulan L2.2, slide 21; Agulan L2.0 PS, p. 9)*

| Term | Meaning |
|---|---|
| Single-acting engine | Work is done on only one side of the piston; one working stroke per revolution |
| Double-acting engine | Work is done on both sides of the piston; two working strokes per revolution |
| Engine indicator | Traces the actual P-V diagram of the cylinder |
| Planimeter | Measures the area of the P-V (indicator) diagram, from which the mean effective pressure is found |
| Dynamometer | Measures the torque (brake) |
| Tachometer | Measures the speed |

> [!tip] Quick fact
> - Brake power by dynamometer; indicated power by indicator and planimeter.
> - 1 hp = 0.7457 kW (mechanical); 1 metric hp = 0.7355 kW.

### 4.2 Classification of steam engines

*(Agulan L2.2, slides 22 to 25; Agulan L2.0 PS, p. 10)*

| Criterion | Classes |
|---|---|
| Position of the cylinder | Horizontal; vertical |
| Number of working strokes | Single-acting (one working stroke per revolution); double-acting (two, and nearly twice the power) |
| Number of cylinders in which the steam expands | Simple (one cylinder); compound (two or more cylinders in series) |
| Type of exhaust | Condensing (to a condenser); non-condensing (to the atmosphere) |
| Method of governing | **Throttling**: a throttle valve in the steam pipe varies the pressure of the steam admitted. **Automatic cut-off**: a governor varies the point of cut-off, the fraction of the stroke during which steam is admitted[^cutoff] |
| Field of application | Stationary; locomotive; marine |
| Crankshaft speed | Slow (below 100 rpm); medium (100 to 250 rpm); high (above 250 rpm) |
| Valve gear | Slide valve; Corliss valve |

### 4.3 Performance of steam engines

![[9.4-18-capote-steam-engine.webp|550]]
*Steam engine test arrangement: steam enters at $h_1$, the cylinder of bore $D$ and piston-rod diameter $d$ delivers indicated power, the exhaust at $h_2$ goes to the condenser and leaves as condensate at $h_{f2}$, and the brake on the flywheel measures the brake power. Capote & Mandawe p. 454.*

*(Capote & Mandawe pp. 455 to 456; Mallare Deck 2.5, slides 14 to 16)*

| No. | Quantity | Formula |
|---|---|---|
| 1 | Volume displacement, double-acting, piston rod neglected | $V_D = 2\left(\dfrac{\pi D^2}{4}\right)LN = \dfrac{\pi D^2 L N}{2}$ |
| | Volume displacement, double-acting, piston rod considered | $V_D = \dfrac{\pi D^2}{4}LN + \dfrac{\pi}{4}(D^2 - d^2)LN = 2\left(\dfrac{\pi D^2}{4}\right)LN - \dfrac{\pi d^2}{4}LN$ |
| 2 | Indicated power | $P_{\text{ind}} = P_{mi}\,V_D$ |
| 3 | Brake power | $P_b = P_{mb}\,V_D = \dfrac{2\pi T N}{60}$ |
| 4 | Friction power | $P_f = P_{\text{ind}} - P_b$ |
| 5 | Mechanical efficiency | $e_m = \dfrac{P_b}{P_{\text{ind}}}$ |
| 6 | Indicated thermal efficiency | $e_{ti} = \dfrac{P_{\text{ind}}}{\dot m_s(h_1 - h_{f2})}$ |
| 7 | Brake thermal efficiency | $e_{tb} = \dfrac{P_b}{\dot m_s(h_1 - h_{f2})}$ |
| 8 | Indicated engine efficiency | $e_{ei} = \dfrac{P_{\text{ind}}}{\dot m_s(h_1 - h_2)}$ |
| 9 | Brake engine efficiency | $e_{eb} = \dfrac{P_b}{\dot m_s(h_1 - h_2)}$ |
| 10 | Equivalent Rankine cycle efficiency | $e_{rc} = \dfrac{h_1 - h_2}{h_1 - h_{f2}}$ |

$D$ = bore, $d$ = piston-rod diameter, $L$ = stroke, $N$ = speed (rev/s for $V_D$ in m³/s, or rev/min for m³/min); $P_{mi}$, $P_{mb}$ = indicated and brake mean effective pressures (kPa); $T$ = torque (kN·m, with $N$ in rpm in $2\pi TN/60$). For a single-acting engine the factor 2 is dropped. The efficiencies are linked: $e_{ti} = e_{ei}\,e_{rc}$, $e_{tb} = e_{eb}\,e_{rc}$, and $e_{eb} = e_m\,e_{ei}$.

> [!example] Worked Example 7. Indicated horsepower of a double-acting engine (Sample Problem 10)
> The crankshaft of a double-acting steam engine rotates at 220 rpm. The bore and stroke are 300 mm and 450 mm, and the mean effective pressure acting on the piston is 4 kg/cm². Find the indicated horsepower developed in the cylinder *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 20 to 23)*.
>
> **Given:** $N = 220\ \text{rpm}$; $D = 0.30\ \text{m}$; $L = 0.45\ \text{m}$; $P_{mi} = 4\ \text{kgf/cm}^2 = (4)(98.0665) = 392.27\ \text{kPa}$
>
> **Volume displacement** (double-acting, rod neglected)
>
> $V_D = 2\left(\dfrac{\pi D^2}{4}\right)L\,\dfrac{N}{60} = 2\left(\dfrac{\pi (0.30)^2}{4}\right)(0.45)\left(\dfrac{220}{60}\right)$
>
> $V_D = 2(0.070686)(0.45)(3.6667) = 0.23326\ \text{m}^3/\text{s}$
>
> **Indicated power**
>
> $P_{\text{ind}} = P_{mi}V_D = (392.27\ \text{kPa})(0.23326\ \text{m}^3/\text{s})$
>
> $P_{\text{ind}} = 91.50\ \text{kW}$
>
> $\text{ihp} = \dfrac{91.50\ \text{kW}}{0.7457\ \text{kW/hp}} = 122.7\ \text{hp}$
>
> In metric horsepower ($1\ \text{PS} = 75\ \text{kgf·m/s} = 0.7355\ \text{kW}$): $\dfrac{91.50}{0.7355} = 124.4\ \text{PS}$
>
> > [!success] Answer
> > $P_{\text{ind}} = 91.50\ \text{kW} = 122.7\ \text{hp}$ (124.4 metric hp).
>
> The two horsepower figures are two different units, not a rounding difference: the mechanical horsepower is 745.7 W and the metric horsepower 735.5 W. A mean effective pressure in kg/cm² suggests the metric unit; unless the problem says otherwise, the board expects 0.746 kW/hp.

> [!example] Worked Example 8. Four engine efficiencies (Sample Problem 11)
> A 350 mm × 450 mm engine running at 260 rpm takes steam at 2 MPa and 230 °C and exhausts at 0.1 MPa. The steam consumption is 2000 kg/h and the mechanical efficiency is 88 %. If the indicated mean effective pressure is 600 kPa, determine (a) the indicated thermal efficiency, (b) the brake thermal efficiency, (c) the indicated engine efficiency, and (d) the brake engine efficiency *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 24 to 27)*. Take the engine as double-acting.[^ps11-acting]
>
> **Inlet**, 2 MPa and 230 °C (Table A-6, 2.0 MPa):
>
> | $T$ (°C) | $h$ | $s$ |
> |---|---|---|
> | 225 | 2836.1 | 6.4160 |
> | **230** | **2849.54** | **6.4423** |
> | 250 | 2903.3 | 6.5475 |
>
> $f = \dfrac{230 - 225}{250 - 225} = 0.2$
>
> **Exhaust saturation properties**, 100 kPa (Table A-5): $h_f = 417.51$, $h_{fg} = 2257.5\ \text{kJ/kg}$; $s_f = 1.3028$, $s_{fg} = 6.0562\ \text{kJ/kg·K}$
>
> **Isentropic exhaust**
>
> $x_2 = \dfrac{6.4423 - 1.3028}{6.0562} = 0.8486$
>
> $h_2 = 417.51 + (0.8486)(2257.5) = 2333.30\ \text{kJ/kg}$
>
> **Power**
>
> $V_D = 2\left(\dfrac{\pi (0.35)^2}{4}\right)(0.45)\left(\dfrac{260}{60}\right) = 0.37522\ \text{m}^3/\text{s}$
>
> $P_{\text{ind}} = (600\ \text{kPa})(0.37522\ \text{m}^3/\text{s}) = 225.13\ \text{kW}$
>
> $P_b = e_m P_{\text{ind}} = (0.88)(225.13) = 198.12\ \text{kW}$
>
> **Heat and ideal work rates**, $\dot m_s = 2000/3600 = 0.55556\ \text{kg/s}$
>
> $\dot m_s(h_1 - h_{f2}) = (0.55556)(2849.54 - 417.51) = 1351.13\ \text{kW}$
>
> $\dot m_s(h_1 - h_2) = (0.55556)(2849.54 - 2333.30) = 286.80\ \text{kW}$
>
> **Efficiencies**
>
> (a) $e_{ti} = \dfrac{225.13}{1351.13} = 0.1666$
>
> (b) $e_{tb} = \dfrac{198.12}{1351.13} = 0.1466$
>
> (c) $e_{ei} = \dfrac{225.13}{286.80} = 0.7850$
>
> (d) $e_{eb} = \dfrac{198.12}{286.80} = 0.6908$
>
> > [!success] Answer
> > (a) 16.66 %; (b) 14.66 %; (c) 78.50 %; (d) 69.08 %.
>
> The engine efficiencies are about five times the thermal efficiencies because their denominator, the isentropic work, is about a fifth of the heat supplied: $e_{rc} = 286.80/1351.13 = 21.2\ \%$.

> [!example] Worked Example 9. Engine test in English units (Sample Problem 12)
> A steam engine delivers 300 hp under the following conditions: initial steam pressure 180 psia; exhaust pressure 2.46 psia; initial steam temperature 400 °F; mechanical efficiency 88 %; steam consumption 12 lb per ihp-hr. Calculate (a) the thermal efficiency based on bhp, (b) the Rankine efficiency, and (c) the engine efficiency *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 28 to 31)*.
>
> **Steam properties** (English steam tables)[^ps12-props]
>
> Inlet, 180 psia and 400 °F: $h_1 = 1214.5\ \text{Btu/lb}$, $s_1 = 1.5752\ \text{Btu/lb·R}$
>
> Exhaust, 2.46 psia ($T_{\text{sat}} = 133.8\ \text{°F}$): $h_f = 101.8$, $h_{fg} = 1017.3\ \text{Btu/lb}$; $s_f = 0.1881$, $s_{fg} = 1.7142\ \text{Btu/lb·R}$
>
> **Isentropic exhaust**
>
> $x_2 = \dfrac{1.5752 - 0.1881}{1.7142} = 0.8092$
>
> $h_2 = 101.8 + (0.8092)(1017.3) = 924.9\ \text{Btu/lb}$
>
> **Work and heat per pound of steam** ($1\ \text{hp·h} = 2544.4\ \text{Btu}$)
>
> $w_i = \dfrac{2544.4\ \text{Btu/ihp·h}}{12\ \text{lb/ihp·h}} = 212.04\ \text{Btu/lb}$
>
> $w_b = e_m w_i = (0.88)(212.04) = 186.59\ \text{Btu/lb}$
>
> $h_1 - h_f = 1214.5 - 101.8 = 1112.7\ \text{Btu/lb}$
>
> $h_1 - h_2 = 1214.5 - 924.9 = 289.6\ \text{Btu/lb}$
>
> **(a) Brake thermal efficiency**
>
> $e_{tb} = \dfrac{w_b}{h_1 - h_f} = \dfrac{186.59}{1112.7} = 0.1677$
>
> **(b) Rankine efficiency**
>
> $e_{rc} = \dfrac{h_1 - h_2}{h_1 - h_f} = \dfrac{289.6}{1112.7} = 0.2603$
>
> **(c) Engine efficiency**
>
> $e_{ei} = \dfrac{w_i}{h_1 - h_2} = \dfrac{212.04}{289.6} = 0.7322$ (indicated); $\quad e_{eb} = \dfrac{186.59}{289.6} = 0.6443$ (brake)
>
> > [!success] Answer
> > (a) 16.77 %; (b) 26.03 %; (c) indicated engine efficiency 73.22 %, brake engine efficiency 64.43 %.
>
> The 300 hp output is not needed: every quantity asked is a ratio per pound of steam. It would be needed to find the steam flow, $(300/0.88)(12) = 4091\ \text{lb/h}$.

> [!tip] Quick fact
> - Double-acting engines carry the factor 2 in the displacement; mind the piston rod when its diameter is given.
> - Throttle governing varies the steam pressure; cut-off governing varies the admission period.

> [!example] Worked Example A3. Efficiencies of a steam engine rated in brake horsepower (ALCO)
> A steam engine develops 60 Bhp with dry saturated steam at 1034.25 kPa absolute and exhaust at 124.11 kPa. Steam consumption is 736.36 kg/h. Calculate (a) the indicated engine efficiency, based on 90 % mechanical efficiency, and (b) the thermal efficiency of the equivalent Rankine engine. *(ALCO, Steam Engine No. 5 and No. 6, pp. 137 to 138)*[^se5-tables]
>
> **Table values printed in the book**
>
> Dry saturated steam at 1.03425 MPa: $h_1 = 2779.4\ \text{kJ/kg}$, $s_1 = 6.5748\ \text{kJ/kg·K}$ (interpolated by the book).
>
> At 0.12411 MPa: $s_f = 1.37165$, $s_{fg} = 5.9152$, $h_f = 443.43$, $h_{fg} = 2241.56$.
>
> **Isentropic exhaust**
>
> $x_2 = \dfrac{6.5748 - 1.37165}{5.9152} = 0.8796$; $\quad h_2 = 443.43 + (0.8796)(2241.56) = 2415.16\ \text{kJ/kg}$
>
> **Indicated power.** $\text{Brake power} = (60)(0.746) = 44.76\ \text{kW}$; $\quad \text{Indicated power} = \dfrac{44.76}{0.90} = 49.73\ \text{kW}$
>
> **(a) Indicated engine efficiency**
>
> $\dot m_s = \dfrac{736.36}{3600} = 0.2045\ \text{kg/s}$
>
> $\eta_{ei} = \dfrac{\text{Indicated power}}{\dot m_s(h_1 - h_2)} = \dfrac{49.73}{(0.2045)(2779.4 - 2415.16)} = 0.6675$
>
> **(b) Equivalent Rankine engine** (isentropic expansion to the exhaust pressure, then condensation to saturated liquid)
>
> $\eta_{R} = \dfrac{h_1 - h_2}{h_1 - h_{f2}} = \dfrac{2779.4 - 2415.16}{2779.4 - 443.43} = 0.1559$
>
> > [!success] Answer
> > (a) 66.75 % (book 66.74 %, choice D); (b) 15.59 % (choice A).
>
> The links in Section 4.3 give the indicated thermal efficiency at once: $\eta_{ti} = \eta_{ei}\,\eta_R = (0.6675)(0.1559) = 10.41\ \%$, and the brake thermal efficiency is $44.76/[(0.2045)(2335.97)] = 9.37\ \%$.

> [!example] Worked Example A4. Brake and indicated thermal efficiency from the mean effective pressure (ALCO)
> A 350 mm × 450 mm engine running at 260 rpm has an entrance steam condition of 2 MPa and 230 °C and exit at 0.1 MPa. The steam consumption is 2000 kg/h and the mechanical efficiency is 88 %. If the indicated mean effective pressure is 600 kPa, determine (a) the brake thermal efficiency and (b) the indicated thermal efficiency. *(ALCO, Steam Engine No. 7 and No. 8, pp. 138 to 140)*[^se7-acting]
>
> **Table values printed in the book.** At 2 MPa and 230 °C: $h_1 = 2849.6$, $s_1 = 6.4423$. At 0.1 MPa: $h_f = 417.46\ \text{kJ/kg}$.
>
> **Displacement** (double-acting)
>
> $V_D = 2\left(\dfrac{\pi}{4}D^2\right)LN = 2\left[\dfrac{\pi}{4}(0.35)^2\right](0.45)\left(\dfrac{260}{60}\right) = 0.3752\ \text{m}^3/\text{s}$
>
> **Powers**
>
> $P_{ind} = p_{mi}V_D = (600)(0.3752) = 225.13\ \text{kW}$
>
> $P_b = \eta_m P_{ind} = (0.88)(225.13) = 198.12\ \text{kW}$
>
> **Heat basis.** The thermal efficiencies divide by the heat above the saturated liquid at the exhaust pressure:
>
> $\dot m_s(h_1 - h_{f2}) = \dfrac{2000}{3600}(2849.6 - 417.46) = 1351.19\ \text{kW}$
>
> **(a)** $\eta_{tb} = \dfrac{198.12}{1351.19} = 0.1466$
>
> **(b)** $\eta_{ti} = \dfrac{225.13}{1351.19} = 0.1666$
>
> > [!success] Answer
> > (a) 14.66 % (choice C); (b) 16.66 % (choice A).

> [!example] Worked Example A5. Indicated horsepower in English units (ALCO, ME Board Apr. 1997)
> Steam is admitted to the cylinder of an engine in such a manner that the average pressure is 120 psi. The diameter of the piston is 10 in. and the length of stroke is 12 in. What is the engine horsepower when it is making 300 rpm? *(ALCO, Steam Engine No. 9, pp. 140 to 141)*[^se9]
>
> **Piston displacement** (double-acting, per minute)
>
> $V_D = 2\left[\dfrac{\pi}{4}\left(\dfrac{10}{12}\right)^2\right]\left(\dfrac{12}{12}\right)(300) = 327.25\ \text{ft}^3/\text{min}$
>
> **Power.** Pressure in lb/ft²: $(120)(144) = 17{,}280$.
>
> $P = \dfrac{p\,V_D}{33{,}000} = \dfrac{(17{,}280)(327.25)}{33{,}000} = 171.4\ \text{hp}$
>
> > [!success] Answer
> > 171.4 hp (choice A, 171.5).
>
> With 33,000 ft·lb/min per horsepower the result is in mechanical horsepower; 171.4 hp is 127.8 kW.

> [!example] Worked Example A6. Brake power from the brake thermal efficiency, and from the indicated efficiency (ALCO)
> (a) A steam engine has a 10 % brake thermal efficiency and delivers 750 kg/h of steam. The enthalpy at the engine entrance is 2800 kJ/kg and at the condenser exit 450 kJ/kg. Determine the brake power. (b) The indicated efficiency of a steam engine is 60 %. The entrance is 2700 kJ/kg and the exit 2000 kJ/kg; the steam consumption is 800 kg/h and the mechanical efficiency 90 %. Find the brake power. *(ALCO, Steam Engine No. 1 and No. 2, pp. 135 to 136)*
>
> **(a)** The brake thermal efficiency uses the heat above the condensate, $h_1 - h_{f2}$ (here the condenser exit, 450 kJ/kg):
>
> $P_b = \eta_{tb}\,\dot m_s(h_1 - h_{f2}) = (0.10)\left(\dfrac{750}{3600}\right)(2800 - 450) = 48.96\ \text{kW}$
>
> **(b)** The indicated *engine* efficiency uses $h_1 - h_2$, the drop to the exhaust state:
>
> $P_{ind} = \eta_{ei}\,\dot m_s(h_1 - h_2) = (0.60)\left(\dfrac{800}{3600}\right)(2700 - 2000) = 93.33\ \text{kW}$
>
> $P_b = \eta_m P_{ind} = (0.90)(93.33) = 84.0\ \text{kW}$
>
> > [!success] Answer
> > (a) 48.96 kW, about 49 kW (choice C); (b) 84 kW (choice B).
>
> Part (b) illustrates Trap 1 in Appendix B: engine efficiencies divide by $h_1 - h_2$, thermal efficiencies by $h_1 - h_{f2}$.

**Short checks** *(ALCO Steam Engines and Steam Turbines)*

| ALCO item (page) | Question in brief | Answer | Note |
|---|---|---|---|
| Steam Engine No. 3 (p. 136) | 300 × 420 mm, 250 rpm, $p_{mi}$ = 400 kPa; indicated power | $400(0.2474) = 98.96$ kW | Double-acting assumed; choice D, 99 kW |
| Steam Engine No. 4 (pp. 136 to 137) | 300 × 450 mm, 220 rpm, 4 kg/cm² | 122.7 hp | Worked Example 7 above |
| Steam Turbine No. 3 (pp. 143 to 144) | 7 MPa and 550 °C to 20 kPa, stage efficiency 90 %; turbine work | 1117.0 kJ/kg | [^st3] |
| No. 4 (pp. 144 to 145) | Same turbine; exhaust quality | 91.70 % | Worked Example 3 above |
| No. 5 (p. 145) | 5000 kW, 6 kg/kWh, no-load 10 %; Willans line, 60 % load | $\dot m_s = 5.4L + 3000$; 19,200 kg/h | Worked Example 6 above |
| No. 6 (pp. 145 to 146) | 10 kg/s, 10 kW lost, 2739 to 2300.5 kJ/kg | $10(438.5) - 10 = 4375$ kW | |
| No. 7 (p. 146) | 10 kg/s, 3400 to 2600 kJ/kg, 100 kW lost | $8000 - 100 = 7900$ kW | |
| No. 8 (pp. 146 to 147) | 6 MW turbine, $\dot m_s = 5.5L + 3000$ kg/h; 70 % load | $5.5(4200) + 3000 = 26{,}100$ kg/h | $L = 0.7 \times 6000 = 4200$ kW |
| No. 9 (p. 147) | Entrance 3050, isentropic exit 2500 kJ/kg, stage efficiency 90 %; actual exit | $3050 - 0.9(550) = 2555$ kJ/kg | The book calls 2500 the "exit", but it is the isentropic one |
| No. 10 (pp. 147 to 148) | 2.5 kg/s at 3200 kJ/kg, exhaust 1100, 1 kg/s extracted at 2750 kJ/kg; turbine work | $8000 - 2750 - 1.5(1100) = 3600$ kW | Answer is on the first lines of printed p. 148 |

> [!tip] Quick fact (ALCO steam engine conventions)
> - **Engine efficiency chain:** $\eta_{ti} = \eta_{ei}\,\eta_R$ and $\eta_{tb} = \eta_m\,\eta_{ei}\,\eta_R$.
> - **Brake horsepower to kW:** $\times 0.746$ in ALCO (Appendix B lists 0.7457 kW mechanical, 0.7355 kW metric); the 0.05 % difference does not change a choice. Similarly ALCO converts $1\ \text{kg/cm}^2 = 98.09\ \text{kPa}$ ($101.325/1.033$) against 98.0665 kPa here (within 0.03 %), and uses Keenan-Keyes style steam tables that can shift the last digit relative to Çengel Tables A-5 and A-6.
> - **English-unit engine:** $P = p\,(144)\,V_D/33{,}000$ with $p$ in psi, $V_D$ in ft³/min.

---

## 5. Self-checks

> [!question]- 1. Dry saturated steam expands isentropically in a nozzle. Does it leave dry, wet, or superheated? Explain why.
> > [!success]- Answer
> > Wet. The saturated-vapor line of water slopes so that $s_g$ increases as the pressure falls; an isentropic expansion from a point on that line therefore moves to the left of it, into the wet region. In Worked Example 1 the quality falls from 1 to 0.744.

> [!question]- 2. Superheated steam at 1 MPa is to be expanded in a nozzle to 0.6 MPa. Is a convergent nozzle enough?
> > [!success]- Answer
> > Yes. The pressure ratio is $0.6/1 = 0.60$, above the critical ratio for superheated steam (0.546), so the flow does not reach sonic velocity and a convergent nozzle expands it fully. Expansion to 0.4 MPa (ratio 0.40) would need a convergent-divergent nozzle.

> [!question]- 3. What is the degree of reaction of a pure impulse stage, and why must a single impulse wheel supplied with a 1250 m/s jet be velocity compounded?
> > [!success]- Answer
> > Zero: none of the enthalpy drop takes place in the moving blades. The best blade speed for an impulse stage is about $\tfrac12 V_1\cos\alpha_1$, here about 590 m/s, too high for a practical wheel; at a blade speed of 244 m/s one row of blades leaves 42 % of the jet's energy unused (Worked Example 2). Velocity compounding passes the jet through two or more moving rows so that each row can run at a practical speed.

> [!question]- 4. In Worked Example 3 the actual exhaust quality (91.75 %) is higher than the isentropic quality (86.48 %). Is that an error?
> > [!success]- Answer
> > No. The friction of the real expansion generates entropy and leaves more enthalpy in the steam at the exhaust pressure, so the actual end state lies to the right of the isentropic one on the h-s diagram, at higher quality. For any expansion that ends in the wet region, the actual quality is higher than the isentropic quality.

> [!question]- 5. For the same engine test, which is larger, the brake thermal efficiency or the brake engine efficiency, and why?
> > [!success]- Answer
> > The brake engine efficiency. Both have the brake power as numerator, but the engine efficiency divides by the isentropic work $\dot m_s(h_1 - h_2)$ and the thermal efficiency by the heat $\dot m_s(h_1 - h_{f2})$, which is several times larger. Their ratio is the Rankine efficiency: $e_{tb} = e_{eb}\,e_{rc}$.

> [!question]- 6. For the turbine of Worked Example 6, find the steam rate at 25 % load and explain why it is higher than at full load.
> > [!success]- Answer
> > $P = 1250\ \text{kW}$; $\dot m_s = (5.4)(1250) + 3000 = 9750\ \text{kg/h}$; steam rate $= 9750/1250 = 7.8\ \text{kg/kWh}$, against 6.0 at full load. The no-load consumption of 3000 kg/h is spent whatever the load, so the lighter the load, the more of it each kilowatt-hour carries.

> [!question]- 7. Why is the displacement of a double-acting engine slightly less than twice that of the same engine single-acting?
> > [!success]- Answer
> > On the crank-end side the piston rod occupies part of the cylinder, so that face sweeps only the annular area $\tfrac{\pi}{4}(D^2 - d^2)$. The displacement per revolution is $\tfrac{\pi}{4}D^2L + \tfrac{\pi}{4}(D^2 - d^2)L$, which is less than $2\cdot\tfrac{\pi}{4}D^2L$ by $\tfrac{\pi}{4}d^2L$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Steam nozzle sizing and exit state
- **Spot it:** Gives inlet steam state ($P_1, T_1$ or $x_1$), mass flow $\dot m$, and exit/throat pressure; asks for nozzle type, throat or exit quality $x$, specific volume $v$, velocity $V$, or diameter $D$.
- **3-Minute Steps:**
  1. Check the pressure ratio $P_2/P_1$ against the critical ratio $P^*/P_1$ ($0.577$ for dry saturated steam, $0.546$ for superheated steam). Below critical requires a convergent-divergent nozzle; above critical uses a convergent nozzle.
  2. Find inlet $h_1$ and $s_1$ from steam tables. Set $s_{2s} = s_1$ to get isentropic exit quality $x_2 = (s_1 - s_f)/s_{fg}$, then $h_2$ and $v_2$.
  3. Apply nozzle efficiency if given: $h_2' = h_1 - \eta_n(h_1 - h_2)$. Compute $V_2 = \sqrt{2000(h_1 - h_2') + V_1^2}$.
  4. Use continuity $A = \dot m v / V$ and $D = \sqrt{4A/\pi}$.
- **Traps & conventions:** Convert $\dot m$ from kg/h to kg/s ($\div 3600$) and mmHg to kPa ($\times 101.325/760$). Never forget the $2000$ factor when $h$ is in kJ/kg.
- **Sanity check:** Typical turbine nozzle exit velocities sit around $400$ to $1300\ \text{m/s}$, and throat diameters are usually a few centimetres.

### Pattern 2: Impulse blade velocity triangle and blade efficiency
- **Spot it:** Gives jet speed $V_1$, nozzle angle $\alpha_1$, blade speed $U$, and steam flow $\dot m$; asks for exit velocity $V_2$, blade power $P_b$, or blade efficiency $\eta_b$.
- **3-Minute Steps:**
  1. Compute inlet whirl and axial components: $V_{w1} = V_1\cos\alpha_1$, $V_{f1} = V_1\sin\alpha_1$.
  2. Find relative velocity $V_{r1} = \sqrt{(V_{w1} - U)^2 + V_{f1}^2}$ and inlet blade angle $\beta_1 = \tan^{-1}[V_{f1}/(V_{w1} - U)]$.
  3. For symmetrical frictionless blades ($\beta_2 = \beta_1$, $V_{r2} = V_{r1}$), exit whirl is $V_{w2} = V_{r2}\cos\beta_2 - U$ (backward), so $\Delta V_w = V_{w1} + V_{w2}$. (Shortcut: $\Delta V_w = 2(V_1\cos\alpha_1 - U)$.)
  4. Compute $P_b = \dot m U \Delta V_w / 1000$ (kW) and $\eta_b = 2U\Delta V_w / V_1^2$.
- **Traps & conventions:** Watch whether $V_{w2}$ points opposite to $U$ (add to $V_{w1}$) or in the same direction (subtract from $V_{w1}$). Convert $\dot m$ to kg/s and J/kg to kJ/kg.
- **Sanity check:** Blade efficiency cannot exceed $\cos^2\alpha_1$ (about $88\ \%$ for $\alpha_1 = 20^\circ$).

### Pattern 3: Turbine stage efficiency, energy balance, and extraction
- **Spot it:** Gives inlet/exhaust states, stage or turbine efficiency $e_t$, generator efficiency $e_g$, radiation loss $\dot Q_{\text{loss}}$, or an extraction stream; asks for actual exhaust enthalpy $h_{2a}$, shaft/generator power, or thermal/engine efficiencies.
- **3-Minute Steps:**
  1. If $h_{2s}$ is not given, expand isentropically ($s_2 = s_1$) to find $h_2$.
  2. Apply stage efficiency to the **isentropic** drop: $w_{ta} = e_s(h_1 - h_2)$ and $h_{2a} = h_1 - w_{ta}$.
  3. For steady-flow power with $\Delta KE$ and heat loss: $\dot W = \dot m[(h_1 - h_2) + (V_1^2 - V_2^2)/2000] - \dot Q_{\text{loss}}$.
  4. For extraction + condenser heat rejection given, draw the control volume around turbine + condenser: $\dot m_1 h_1 = \dot m_{\text{ext}} h_{\text{ext}} + \dot m_{\text{cond}} h_{f,\text{cond}} + \dot Q_{\text{cond}} + \dot Q_{\text{casing}} + \dot W$.
- **Traps & conventions:** Never multiply $(h_1 - h_{2a})$ by $e_s$. Thermal efficiencies divide by $(h_1 - h_{f2})$; engine efficiencies divide by $(h_1 - h_2)$.
- **Sanity check:** Actual exhaust enthalpy $h_{2a}$ and quality $x_{2a}$ are always higher than isentropic $h_2$ and $x_2$.

### Pattern 4: Willans line and steam rate
- **Spot it:** Gives rated kW, full-load steam rate (or steam flow), and no-load consumption (often as % of full-load flow), or gives a linear equation $\dot m_s = aL + b$ and asks for steam flow at part load.
- **3-Minute Steps:**
  1. Compute full-load flow $\dot m_{FL} = P_{FL} \times \text{steam rate}$ and no-load intercept $b = \dot m_0$.
  2. Slope $a = (\dot m_{FL} - b)/P_{FL}$.
  3. Substitute part load **in kW** ($L = \text{fraction} \times P_{FL}$) into $\dot m_s = aL + b$.
- **Traps & conventions:** Never plug percent load (like `70` or `0.70`) into $L$; always convert to kW first.
- **Sanity check:** Part-load steam rate ($\dot m_s / P$) is always higher than full-load steam rate because $b$ is spread over fewer kilowatts.

### Pattern 5: Steam engine displacement, IHP/BHP, and four efficiencies
- **Spot it:** Gives bore $D$, stroke $L$, speed $N$, IMEP $P_{mi}$, mechanical efficiency $e_m$, steam flow $\dot m_s$, and steam conditions; asks for IHP, BHP, or thermal/engine efficiencies.
- **3-Minute Steps:**
  1. Compute displacement $V_D = 2(\pi D^2/4)LN$ for double-acting (drop the $2$ for single-acting; subtract $\frac{\pi}{4}d^2LN$ if piston rod diameter $d$ is given), with $N$ in rev/s for m³/s.
  2. $P_{\text{ind}} = P_{mi} V_D$ (kW when $P_{mi}$ in kPa) and $P_b = e_m P_{\text{ind}}$.
  3. Find $h_1$, $h_2$ (isentropic at $s_2 = s_1$), and $h_{f2}$ at exhaust pressure.
  4. Thermal: divide by $\dot m_s(h_1 - h_{f2})$. Engine: divide by $\dot m_s(h_1 - h_2)$.
- **Traps & conventions:** Assume double-acting if unspecified on board problems. Watch $1\ \text{kgf/cm}^2 = 98.0665\ \text{kPa}$, $1\ \text{hp} = 0.7457\ \text{kW}$ ($0.746$ in ALCO), and $1\ \text{hp}\cdot\text{h} = 2544.4\ \text{Btu}$.
- **Sanity check:** Engine efficiencies ($60\ \%$ to $80\ \%$) are roughly 4 to 5 times larger than thermal efficiencies ($12\ \%$ to $20\ \%$).

---

## Appendix A. Formula sheet

**Nozzles**

| Quantity | Formula | Units |
|---|---|---|
| Exit velocity | $V_2 = \sqrt{2000(h_1 - h_2) + V_1^2}$; from rest $V_2 = 44.72\sqrt{h_1 - h_2}$ | m/s, $h$ in kJ/kg |
| Nozzle efficiency | $\eta_n = \dfrac{h_1 - h_2'}{h_1 - h_2}$ | dimensionless |
| Continuity | $\dot m = AV/v$ | kg/s |
| Critical pressure ratio | $\dfrac{P^*}{P_1} = \left(\dfrac{2}{n+1}\right)^{n/(n-1)}$; 0.577 ($n = 1.135$, saturated), 0.546 ($n = 1.3$, superheated) | dimensionless |

**Turbine blading**

| Quantity | Formula | Units |
|---|---|---|
| Blade work | $w_b = U\,\Delta V_w$ | J/kg |
| Blade efficiency | $\eta_b = \dfrac{2U\,\Delta V_w}{V_1^2}$; symmetrical frictionless impulse blade: $4\rho(\cos\alpha_1 - \rho)$ | dimensionless |
| Optimum blade speed ratio (single impulse stage) | $\rho = U/V_1 = \tfrac12\cos\alpha_1$; $\eta_{b,\max} = \cos^2\alpha_1$ | dimensionless |
| Degree of reaction | $R = \Delta h_{\text{moving}}/\Delta h_{\text{stage}}$ | dimensionless |

**Turbine performance** (Capote & Mandawe)

| Quantity | Formula |
|---|---|
| Ideal work | $W_{ti} = \dot m_s(h_1 - h_2)$ |
| Actual work | $W_{ta} = \dot m_s(h_1 - h_{2a}) = \dot m_s(h_1 - h_2)e_s$ |
| Turbine output | $P_t = \dot m_s(h_1 - h_2)e_t$ |
| Generator efficiency | $e_g = P_g/P_t$ |
| Brake thermal efficiency | $e_{tb} = P_t/[\dot m_s(h_1 - h_{f2})]$ |
| Combined thermal efficiency | $e_{tc} = P_g/[\dot m_s(h_1 - h_{f2})]$ |
| Ideal Rankine efficiency | $e_r = (h_1 - h_2)/(h_1 - h_{f2})$ |
| Brake engine efficiency | $e_{eb} = P_t/[\dot m_s(h_1 - h_2)]$ |
| Combined engine efficiency | $e_{ec} = P_g/[\dot m_s(h_1 - h_2)]$ |
| Willans line | $\dot m_s = aP + b$ |
| Steam rate | $\dot m_s/P$ (kg/kWh) |

**Steam engine** (Capote & Mandawe)

| Quantity | Formula |
|---|---|
| Displacement, double-acting | $V_D = 2\cdot\tfrac{\pi}{4}D^2LN$ (rod neglected); $2\cdot\tfrac{\pi}{4}D^2LN - \tfrac{\pi}{4}d^2LN$ (rod considered) |
| Indicated and brake power | $P_{\text{ind}} = P_{mi}V_D$; $P_b = P_{mb}V_D = 2\pi TN/60$ |
| Friction power, mechanical efficiency | $P_f = P_{\text{ind}} - P_b$; $e_m = P_b/P_{\text{ind}}$ |
| Thermal efficiencies | $e_{ti} = P_{\text{ind}}/[\dot m_s(h_1 - h_{f2})]$; $e_{tb} = P_b/[\dot m_s(h_1 - h_{f2})]$ |
| Engine efficiencies | $e_{ei} = P_{\text{ind}}/[\dot m_s(h_1 - h_2)]$; $e_{eb} = P_b/[\dot m_s(h_1 - h_2)]$ |
| Equivalent Rankine efficiency | $e_{rc} = (h_1 - h_2)/(h_1 - h_{f2})$ |
| Links | $e_{ti} = e_{ei}e_{rc}$; $e_{tb} = e_{eb}e_{rc}$; $e_{eb} = e_m e_{ei}$ |

Constants: $1\ \text{hp} = 0.7457\ \text{kW}$; $1\ \text{PS (metric hp)} = 0.7355\ \text{kW}$; $1\ \text{hp·h} = 2544.4\ \text{Btu}$; $1\ \text{kgf/cm}^2 = 98.0665\ \text{kPa}$; $760\ \text{mmHg} = 101.325\ \text{kPa}$.

**From the course formula sheet** (folded in 2026-11-25)

| Quantity | Formula |
|---|---|
| Displacement, any engine | $V_D = \dfrac{k\pi D^2 L N n_c}{4}$ (rod neglected); $V_D = \left[\dfrac{\pi D^2}{4} + (k-1)\dfrac{\pi(D^2 - d^2)}{4}\right]LNn_c$ (rod considered); $k = 1$ single-acting, $k = 2$ double-acting, $n_c$ = number of cylinders |
| Single-acting | $V_D = \tfrac{\pi}{4}D^2LNn_c$ (the rod never counts) |
| Double-acting, rod considered | $V_D = \left[\dfrac{D^2}{2} - \dfrac{d^2}{4}\right]\pi LNn_c$ |
| Mechanical efficiency | $e_m = P_b/P_{\text{ind}} = \text{BHP}/\text{IHP} = \text{BMEP}/\text{IMEP}$ |
| Combined thermal efficiency, turbine | $e_{tc} = \dfrac{P_g}{\dot m_s(h_1 - h_{f2})} = \dfrac{(h_1 - h_2)\,e_t\,e_{gen}}{h_1 - h_{f2}}$ |

---

## Appendix B. Board traps

1. **$h_2$ versus $h_{2a}$ versus $h_{f2}$.** $h_2$ is the isentropic exhaust enthalpy, $h_{2a}$ the actual one, and $h_{f2}$ the saturated liquid at the exhaust pressure. Thermal efficiencies divide by $h_1 - h_{f2}$; engine efficiencies by $h_1 - h_2$.
2. **Apply an efficiency to the isentropic drop,** never to an actual drop.
3. **Actual exhaust quality is higher** than isentropic exhaust quality.
4. **Impulse versus reaction pressure drop.** An impulse stage drops pressure only in the fixed nozzles (constant pressure across the moving blades), whereas a reaction stage drops pressure across both the fixed and moving blades.
5. **Parsons = 50 % reaction; de Laval = single-stage impulse; Curtis = velocity compounded; Rateau = pressure compounded.**
6. **Convergent nozzle** when the pressure ratio is above the critical ratio (0.577 saturated, 0.546 superheated); **convergent-divergent** below it. A nozzle chokes at the critical ratio.
7. **The 2000 factor in $V = \sqrt{2000\,\Delta h}$.** Because enthalpy is in kJ/kg while kinetic energy $\tfrac12 V^2$ is in J/kg, multiplying $\Delta h$ by $2 \times 1000 = 2000$ keeps $V$ in m/s.
8. **Double-acting engines** have the factor 2 in the displacement; mind the piston rod when its diameter is given.
9. **Brake power by dynamometer, indicated power by indicator and planimeter.**
10. **Horsepower conversion constants.** One mechanical horsepower equals 0.7457 kW (often rounded to 0.746 kW in ALCO problems), whereas one metric horsepower (PS) equals 0.7355 kW.
11. **Willans line has a positive intercept;** the steam rate is not constant with load.
12. **Throttle governing varies the steam pressure; cut-off governing varies the admission period.**
13. **Blade efficiency is highest at $U = \tfrac12 V_1\cos\alpha_1$,** giving $\cos^2\alpha_1$.
14. **Thermal efficiency divides by $h_1 - h_{f2}$; engine efficiency by $h_1 - h_2$.** Steam Engine No. 1 is the first, No. 2 the second.
15. **A 60 Bhp rating is brake power;** the indicated power is brake over the mechanical efficiency (49.73 kW, not 44.76 kW).
16. **The turbine boundary:** with the condenser inside, add the condenser's heat to the cooling water; with it outside, use the exhaust enthalpy.
17. **Double-acting is assumed** when the stem does not say (Steam Engine Nos. 3, 7, 8, 9; No. 4 says so); a single-acting engine would give half the power.
18. **"Actual" and "isentropic" exit enthalpy can be confused in a stem** (Steam Turbine No. 9 calls the isentropic 2500 the exit). The efficiency always applies to the isentropic drop.
19. **Check the order of magnitude of a turbine work.** Steam Turbine No. 3 is 1117 kJ/kg; a result of 117 means a digit was dropped.

---

## Appendix C. Source index

**Agulan, Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump (44 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 | Title | Not used (title slide) |
| 2 | Midterm topics | Not used (course outline) |
| 3 | Learning objectives | Overview |
| 4 to 6 | Steam turbine; working principle | §1, §3 |
| 7 | Advantages of steam turbine over steam engine | §3.4; footnote 200k |
| 8 | Steam nozzles | §1, §2 |
| 9 | Applications of nozzles | §2 |
| 10 to 11 | Types of steam nozzles | §2.1; footnote divergent |
| 12 to 13 | Classification of steam turbines | §3.1 |
| 14 to 16 | Impulse and reaction turbines | §3.2 |
| 17 to 18 | Comparison of impulse and reaction turbines | §3.2; footnote impulse-size |
| 19 to 20 | Steam engine | §4 |
| 21 | Important terms | §4.1 |
| 22 to 25 | Types of steam engine | §4.2; footnote cutoff |
| 26 to 37 | Condenser, cooling tower, feedwater pump | [[Condensers, Cooling Towers and Feedwater Pumps]] |
| 38 | Performance of steam turbine and steam engine (figure) | §3.5 |
| 39 | Sample problems (title) | Not used; the problems are those of the L2.0 PS handout |
| 40 to 43 | Condenser and pump performance | [[Condensers, Cooling Towers and Feedwater Pumps]] |
| 44 | Closing | Not used (closing slide) |

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 6 to 7 | Steam turbine; working principle; classification; comparison of impulse and reaction | §3.1, §3.2 |
| 7 to 8 | Advantages of turbine over engine; steam nozzles and types | §3.4, §2 |
| 9 to 10 | Steam engine; terms; classification | §4 |
| 15, problems 5 to 8 | Nozzle; turbine stage efficiency; turbine energy balance; Willans line | Worked Examples 1, 3, 5, 6; footnotes throat-ratio, ps6-props |
| 16, problems 9 to 12 | Impulse blade; engine ihp; engine efficiencies; engine in English units | Worked Examples 2, 7, 8, 9; footnotes ps11-acting, ps12-props |

**Capote & Mandawe, Chapter 8 Steam Prime Movers (pp. 453 to 456)**

| Pages | Content | Placed in |
|---|---|---|
| 453 | Prime mover; steam turbine; turbine performance 1 to 3 | §1, §3, §3.5; footnote capote-stage |
| 454 | Turbine performance 4 to 9; steam engine | §3.5, §4 |
| 455 | h-s diagram; volume displacement; indicated and brake power | §3.5 (figure), §4.3 |
| 456 | Friction power; mechanical, thermal and engine efficiencies; equivalent Rankine efficiency | §4.3 |

**Mallare, 02.5 Steam Power Plant Cont. v1.1 (slides 1 to 43 of 75)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 3 | Title, introduction, section divider | Not used |
| 4 | Nozzles: definition and context | §2 |
| 5 | Nozzle types | §2.1 |
| 6 | Nozzle velocity, efficiency, continuity | §2.2 |
| 7 to 10 | Nozzle problem and solution | Worked Example 1 |
| 11 | Section divider | Not used |
| 12 to 13 | Steam engine: definition and terms | §4, §4.1 |
| 14 to 16 | Engine displacement, power, efficiencies | §4.3 |
| 17 | Steam turbine: definition and classification | §3 |
| 18 | Turbine performance formulas | §3.5 |
| 19 | Willans law | §3.6 |
| 20 to 31 | Steam engine problems 1 to 3 | Worked Examples 7, 8, 9 |
| 32 to 43 | Steam turbine problems 1 to 3 | Worked Examples 3, 5, 6 |
| 44 to 75 | Condensers, feed pump, draught system | [[Condensers, Cooling Towers and Feedwater Pumps]], [[Draft Systems and Chimneys]] |

**ALCO, PIPE ALCO Book, Steam Engines & Steam Turbines (printed pp. 135 to 148)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 135 to 136 | Steam Engine No. 1, No. 2, No. 3 | §4.3 Worked Example A6, short checks |
| 136 to 137 | No. 4 | §4.3 short checks (Worked Example 7) |
| 137 to 138 | No. 5, No. 6 | §4.3 Worked Example A3 |
| 138 to 140 | No. 7, No. 8 | §4.3 Worked Example A4 |
| 140 to 141 | No. 9 | §4.3 Worked Example A5 |
| 142 | Steam Turbine No. 1 | §3.5 Worked Example A1 |
| 143 | No. 2 | §3.5 Worked Example A2 |
| 143 to 148 | No. 3 to No. 10 | §4.3 short checks |

---

[^divergent]: The lesson says the divergent nozzle "is used in a case where the back pressure is less than the critical pressure ratio," and the convergent nozzle where "the back pressure is equal to or greater than the critical pressure ratio." The comparison is between the ratio of back pressure to inlet pressure and the critical pressure ratio. A purely divergent passage cannot accelerate steam that enters it at low velocity: a divergent passage accelerates only flow that is already supersonic, as in the divergent part of a convergent-divergent nozzle, and with subsonic flow it decelerates the stream as a diffuser. When the pressure ratio is below the critical ratio, the nozzle used is the convergent-divergent one.

[^throat-ratio]: The given throat pressure, $0.459P_1$, is below the critical pressure ratio for steam initially dry and saturated (0.577, from $n = 1.135$). In steady flow the pressure at a nozzle throat cannot fall below the critical pressure, because the flow there is at most sonic; accordingly, the throat velocity found, 545 m/s, exceeds the sonic velocity of the steam at that state, about $\sqrt{nPv} = 456$ m/s. At the critical pressure, $0.577 \times 2700 = 1559$ kPa, the throat values are $x = 0.9507$, $v = 0.12117$ m³/kg, $V = 460.7$ m/s and $D = 26.0$ mm. The exit values do not depend on the throat pressure. The worked example follows the problem as stated.

[^impulse-size]: The statement that impulse turbines suit small outputs and reaction turbines medium and large outputs holds for single-stage machines. Large utility turbines are built both as multistage impulse machines (with a small degree of reaction) and as 50 % reaction machines, over the same range of outputs; the choice is a matter of the manufacturer's design practice.

[^200k]: The slide gives the range as "a few horsepower to over 200,000 horsepower in single units," a figure from older texts. Single turbine-generator units now exceed 1700 MW, more than 2 million horsepower.

[^capote-stage]: Capote & Mandawe print the stage-efficiency form as $W_{ta} = \dot m_s(h_1 - h_{2a})\,e_s$. Because $h_1 - h_{2a}$ is already the actual enthalpy drop, multiplying it by $e_s$ would count the internal loss twice. The efficiency applies to the isentropic drop, $W_{ta} = \dot m_s(h_1 - h_2)\,e_s$, which is also the form of their item 3 and of Mallare Deck 2.5, slide 18.

[^ps6-props]: The source solution uses $h_1 = 3530.90$ kJ/kg, $s_1 = 6.9486$ kJ/kg·K and $s_{fg} = 7.0765$ kJ/kg·K, values from a different steam table, and obtains 2413.29 kJ/kg, 1117.61 kJ/kg and 91.70 %. With the Table A-5 and A-6 values the results are 2414.35 kJ/kg, 1117.25 kJ/kg and 91.75 %.

[^cutoff]: The slide says the automatic cut-off governor "controls the steam pressure to the engine." Cut-off governing admits steam at the full supply pressure and varies the point of cut-off, the fraction of the stroke during which steam is admitted; it is throttle governing that varies the pressure.

[^ps11-acting]: The problem does not say whether the engine is single- or double-acting. The source solution, like Capote & Mandawe's displacement formula, takes it as double-acting. As single-acting, the displacement, both powers and all four efficiencies would be half the values found.

[^ps12-props]: The source solution uses $h_1 = 1220.4$ Btu/lb and $s_1 = 1.5833$ Btu/lb·R at 180 psia and 400 °F, and $h_f = 101.5$, $h_{fg} = 1018.0$ Btu/lb, $s_f = 0.1912$, $s_{fg} = 1.7161$ Btu/lb·R at 2.46 psia, and obtains 16.68 %, 26.20 % and 72.36 %. The inlet values belong to a hotter state: at 180 psia (1241 kPa) and 400 °F (204.4 °C) the steam tables give about 2825 kJ/kg, or 1214.5 Btu/lb, and 1.5752 Btu/lb·R. With these, the results are 16.77 %, 26.03 % and 73.22 %.

[^se5-tables]: The book's steam values for this item are interpolations between table rows that correspond to 150 psia and 18 psia (1034.25 kPa and 124.11 kPa), which is why the pressures look unusual. The stem does not say whether the engine is single or double acting; the efficiencies need only the brake power, so it does not matter here. The book prints 66.74 % for (a) because it rounds $h_2$ to 2415.1.

[^se7-acting]: The stem does not say double-acting. The book takes the engine as double-acting; as single-acting the displacement, both powers and both efficiencies would be half the values found (7.33 % and 8.33 %). Footnote `ps11-acting` on Sample Problem 11 makes the same point.

[^se9]: The stem ends "What is the engine when it is making 300 rpm?", with the word "horsepower" missing. The average pressure is the mean effective pressure. The book takes the engine as double-acting and gets 171.40 hp; single-acting it would be 85.7 hp.

[^st3]: The book prints $W_T = 3530.9 - 2413.89 = 117.01$ kJ/kg and its choices are 117, 123, 132 and 143. The subtraction is 1117.01 kJ/kg, not 117.01: the slip is a missing digit. The key follows the book (117). Worked Example 3 above gives 1117.25 kJ/kg with Çengel's tables for the same problem.
