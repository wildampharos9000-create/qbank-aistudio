---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Flywheels & governors"
subtopic:
  - Flywheels
concepts:
  - function of a flywheel versus a governor
  - coefficient of fluctuation of speed, coefficient of steadiness
  - turning moment diagrams, mean resisting torque
  - fluctuation of energy, maximum fluctuation of energy
  - coefficient of fluctuation of energy
  - energy stored, rim mass and dimensions
  - hoop stress and bending stress in the rim
  - stresses in the arms, elliptical arm section
  - shaft, hub and key of a flywheel
  - flywheels for punching and shearing presses
  - solid, web, arm and split flywheels, shrink links
  - cast iron and cast steel rim speed limits
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 22 Flywheel, pp. 776-815"
  - "Llovido, Machine Design Reviewer (2012), Section E Flywheels, pp. 20-21"
  - "Machine Design with Machine Shop Practice References, Lec 15 Flywheels, p. 48"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - flywheel
semester: 4th Year - 2nd Semester
needs:
  - "[[Force Analysis, Balancing and Flywheels]]"
  - "[[Introduction to Machine Design]]"
---
# Flywheels

> [!abstract] Overview
> - **Section 1** gives the physical role of a flywheel, contrasts it with a governor, and defines the coefficient of fluctuation of speed $C_S$ and steadiness $m$.
> - **Section 2** reads the turning moment diagram and finds the maximum fluctuation of energy $\Delta E$ from cumulative running energy.
> - **Section 3** defines the coefficient of fluctuation of energy $C_E$ and work done per cycle for steam, two stroke, and four stroke engines.
> - **Section 4** derives stored kinetic energy and rim mass in SI and English units (Examples 22.1, 22.3, and 22.4).
> - **Section 5** analyzes centrifugal hoop stress, arm-restrained rim bending stress, and board rim speed limits (Example 22.5).
> - **Section 6** solves a machine whose resisting torque varies over a multi-revolution cycle (Example 22.8).
> - **Section 7** covers punching and shearing presses in both SI and US customary units (Examples 22.9, 22.12, and board Example 10).
> - **Section 8** designs the elliptical arms, shaft, hub, and sunk key (Example 22.10).
> - **Section 9** covers web, arm, and split flywheel construction, rim joints, and shrink links (Example 22.13).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 22, cited as *(Khurmi Ch. 22, p. n)* with printed page numbers; Agerico U. Llovido, *Machine Design Reviewer* (2012), Section E, cited as *(Llovido Sec. E, p. n)*; and *Machine Design with Machine Shop Practice References*, Lecture 15, cited as *(MD References, p. 48)*. Example numbers 22.1 through 22.13 are Khurmi's own; Example 10 is a board-format US customary problem built on Llovido and MD References.

**How to read this pack.** Nearly every flywheel problem follows four sequential steps. First find the **maximum fluctuation of energy** $\Delta E$ (from turning-moment areas, from work per cycle and $C_E$, or from punching energy). Second, insert $\Delta E$ into $\Delta E = m v^2 C_S$ (or $W = g\Delta E/(v^2 C_S)$ in US units) to obtain the **rim mass or weight**. Third, use the **hoop stress** $\sigma_t = \rho v^2$ or a conventional rim speed limit to fix the rim speed $v$ and mean diameter $D$. Last, convert the rim mass into the rectangular section $b \times t$ and size the shaft, hub, key, and arms. Sections 4 and 5 carry the core equations; the other sections feed $\Delta E$ into that chain or design the supporting hardware.

**Assumed background.** Kinetic energy of rotating bodies, turning-moment fundamentals, and clutch-coupled flywheel momentum conservation come from [[Force Analysis, Balancing and Flywheels]] (Sections 9 to 11; note that Machine Elements writes lowercase $C_s$, Khurmi writes $C_S$, and Llovido writes $C_f$ for the same speed fluctuation ratio). Direct normal stress, shear stress, bending, torsion, and factors of safety come from [[Introduction to Machine Design]]. Pure-torsion shaft sizing ($T = \frac{\pi}{16}\tau d_1^3$) comes from [[Shaft Design]], sunk-key shear and crushing checks come from [[Keys and Couplings]], and net belt pull ($T_1 - T_2$) for a flywheel acting as a belt pulley comes from [[Flat Belt Drives and Pulleys]]. The related question-bank topic is [[Flywheels & governors]].

## 1. Function of a flywheel and coefficient of fluctuation of speed

Picture a heavy cast-iron wheel keyed directly onto the rear end of a diesel crankshaft or the high-speed pinion shaft of a shop punching press. Most of its iron sits out in a thick outer **rim**, linked to a central **hub** by six elliptical **arms** or a solid **web**, because pushing mass to the largest radius $R$ maximizes rotational inertia ($I = mR^2$) per kilogram of metal. Without that spinning mass, a single-cylinder four-stroke engine would surge violently during its firing stroke and stall during compression, while a punch press would require an oversized motor just to survive the fraction of a second the punch shears through steel plate. In service, a flywheel fails either by centrifugal rim bursting at overspeed, by fatigue fracture at the arm-to-hub root under cyclic torque shocks, or by casting shrinkage cracks from uneven cooling.

A flywheel is a **mechanical energy reservoir**. It absorbs energy when the driving supply exceeds the load demand and releases energy when demand exceeds supply. In reciprocating engines the energy arrives in a brief power stroke and must carry the shaft through the remaining idle strokes; in punching, shearing, and riveting machines the motor feeds energy steadily over the whole cycle and the flywheel dumps it rapidly during the cut *(Khurmi Ch. 22, pp. 776-777; Llovido Sec. E, p. 20)*.

When a flywheel absorbs energy its angular speed **rises**; when it releases energy its speed **falls**. A flywheel therefore cannot hold shaft speed strictly constant. Its job is to **confine speed variation within an acceptable band** around the mean speed.

![[15.7-00-flywheel-assembly-and-speed-band.webp|540]]
*Arm-type flywheel assembly (rim, elliptical arms, hub, and sunk key) alongside the cyclic speed band $N_1 - N_2$ controlled by the flywheel around the mean speed $N$.*

> [!tip] Quick fact
> **Flywheel versus governor.** A **flywheel** controls cyclic speed variation inside a single engine cycle caused by turning-moment fluctuations with crank angle. A **governor** controls the **mean speed** over many cycles when external load changes by regulating the fuel or steam supply. A flywheel cannot correct a long-term drop in mean speed caused by a sustained load increase. *(Khurmi Ch. 22, p. 777)*

> [!info] Coefficient of fluctuation of speed
> The **maximum fluctuation of speed** is $N_1 - N_2$, the difference between the maximum speed $N_1$ and minimum speed $N_2$ during one cycle. The **coefficient of fluctuation of speed** $C_S$ (also written $C_f$ in Philippine board reviewers and $C_s$ in [[Force Analysis, Balancing and Flywheels]]) is the ratio of that speed swing to the mean speed:
>
> $$C_S = \frac{N_1 - N_2}{N} = \frac{2(N_1 - N_2)}{N_1 + N_2} = \frac{\omega_1 - \omega_2}{\omega} = \frac{v_1 - v_2}{v}, \qquad N = \frac{N_1 + N_2}{2}$$
>
> The reciprocal is the **coefficient of steadiness**, $m = 1/C_S$.
>
> *(Khurmi Ch. 22, p. 777; Llovido Sec. E, p. 20)*

Read speed-tolerance wording carefully before substituting $C_S$. A speed specified as "$\pm 2\%$ of the mean" spans from $0.98N$ to $1.02N$, which is a **total** fluctuation of 4% ($C_S = 0.04$). A speed specified as "total fluctuation within 3% of the mean" gives $C_S = 0.03$.

**Table 22.1. Permissible $C_S$ by machine service** *(Khurmi Ch. 22, p. 778; MD References, p. 48)*

| Machine or service | $C_S$ |
|---|---|
| Crushing machines and stamp mills | 0.200 |
| Hammering machines | 0.200 |
| Punching, shearing, and power presses | 0.10 to 0.15 (0.05 to 0.10 in MD References) |
| Pumping machines and reciprocating compressors | 0.03 to 0.05 |
| Engines with belt transmission | 0.030 |
| Machine tools | 0.030 |
| Paper making, textile looms, and weaving | 0.025 |
| Rolling mills and mining machines | 0.025 |
| Gear wheel transmission | 0.020 |
| Spinning machinery | 0.010 to 0.020[^spin-cs] |
| Electrical machines (AC/DC generators) | 0.003 |
| Electrical machines (direct drive DC generator) | 0.002 |

> [!tip] Quick fact
> Presses and crushers tolerate large $C_S$ (0.10 to 0.20) because slowing down during impact is how they deliver work. Electrical generators require tight frequency regulation ($C_S = 0.002$ to $0.003$). Because rim mass scales as $1/C_S$, a smaller permissible $C_S$ demands a **heavier flywheel**. *(Khurmi Ch. 22, p. 778)*

## 2. Turning moment diagram and fluctuation of energy

In a reciprocating engine, gas pressure pushes down on the piston and forces the connecting rod against the crankpin, producing a twisting effort (turning moment) that rises sharply after ignition and drops below zero during compression. Plotting that crankshaft torque $T$ against crank angle $\theta$ over one complete thermodynamic cycle yields the **turning moment diagram** (already introduced for slider-crank mechanics in [[Force Analysis, Balancing and Flywheels]] Section 9.2). Because mechanical work is $W = \int T\,d\theta$, the **area under the turning moment curve equals the work done per cycle**. For steady average operation, the driven load is represented by a horizontal **mean resisting torque** line $T_{\text{mean}}$ whose rectangular area equals the net area under the torque curve *(Khurmi Ch. 22, p. 778)*.

![[15.7-01-turning-moment-steam.webp|420]]
*Fig. 22.1. Turning moment diagram of a single-cylinder double-acting steam engine, with mean torque line AF cutting the curve at B, C, D, and E. (Khurmi Ch. 22, p. 778)*

Whenever the engine torque curve rises **above** the mean resisting torque line, the engine supplies more torque than the load absorbs, so the shaft accelerates and the flywheel **stores** the excess energy. Whenever the curve dips **below** the mean line, the load exceeds the engine torque, so the shaft decelerates and the flywheel **releases** stored energy. Each shaded loop between the curve and the mean line represents a **fluctuation of energy** *(Khurmi Ch. 22, p. 779)*. Physically, the shaft reaches its **maximum speed** at the end of a surplus loop (such as point $q$ or $s$ in Fig. 22.1) and its **minimum speed** at the end of a deficit loop (such as point $p$ or $r$).

![[15.7-02-turning-moment-four-stroke.webp|460]]
*Fig. 22.2. Four-stroke internal combustion engine turning moment diagram: one working stroke per 720 degrees ($4\pi$ rad), with negative loops during suction and compression. (Khurmi Ch. 22, p. 780)*

![[15.7-03-turning-moment-compound.webp|420]]
*Fig. 22.3. Compound steam engine turning moment diagram: three cylinder curves spaced 120 degrees apart add into a much flatter resultant torque curve. (Khurmi Ch. 22, p. 780)*

> [!tip] Quick fact
> Adding cylinders overlaps their power strokes; the resultant torque curve flattens and $\Delta E$ drops. A multi-cylinder engine therefore uses a much lighter flywheel than a single-cylinder four-stroke engine of the same power. *(Khurmi Ch. 22, p. 780)*

![[15.7-04-multicylinder-areas.webp|420]]
*Fig. 22.4. Multi-cylinder turning moment diagram showing surplus areas $a_1, a_3, a_5$ above and deficit areas $a_2, a_4, a_6$ below the mean torque line. (Khurmi Ch. 22, p. 780)*

To find the largest energy swing in a multi-loop diagram, track the **cumulative running energy** from point to point rather than picking the largest single loop by eye. Two consecutive deficit loops separated by a tiny surplus loop can produce a larger net drop than any single loop alone.

> [!info] Maximum fluctuation of energy from loop areas
> Assign energy $E$ at the start of the cycle (point A) and add each signed loop area in order (positive above $T_{\text{mean}}$, negative below $T_{\text{mean}}$). The **maximum fluctuation of energy** $\Delta E$ is the **largest running energy minus the smallest running energy** in the cycle. For Fig. 22.4, if the maximum occurs at B and the minimum at E:
>
> $$\Delta E = (E + a_1) - (E + a_1 - a_2 + a_3 - a_4) = a_2 - a_3 + a_4$$
>
> *(Khurmi Ch. 22, pp. 780-781)*

**Diagram area scale.** When a turning moment diagram is plotted on graph paper with torque scale $1\ \text{mm} = x\ \text{N}\cdot\text{m}$ and crank-angle scale $1\ \text{mm} = y^\circ$, each $1\ \text{mm}^2$ of area represents $x \cdot (y\pi/180)\ \text{N}\cdot\text{m}$ of energy. Always convert the horizontal crank-angle scale to **radians** before multiplying.

## 3. Coefficient of fluctuation of energy

Comparing flywheels across engines of different power ratings requires normalizing the maximum energy swing $\Delta E$ against the total work produced in one cycle. A small lawnmower engine and a marine diesel may have completely different $\Delta E$ values in joules, yet share nearly the same dimensionless ratio $\Delta E / W_{\text{cycle}}$ if they share the same cylinder arrangement and cycle type.

> [!info] Coefficient of fluctuation of energy
> $$C_E = \frac{\text{maximum fluctuation of energy}}{\text{work done per cycle}} = \frac{\Delta E}{W_{\text{cycle}}}$$
>
> Work done per cycle is $W_{\text{cycle}} = T_{\text{mean}}\,\theta$, where $T_{\text{mean}} = \dfrac{P}{\omega} = \dfrac{60P}{2\pi N}$, and the cycle angle is $\theta = 2\pi\ \text{rad}$ for a steam engine or two-stroke engine and $\theta = 4\pi\ \text{rad}$ for a **four-stroke** engine. Equivalently:
>
> $$W_{\text{cycle}} = \frac{60P}{n}$$
>
> where $n$ is the number of working strokes (cycles) per minute: $n = N$ for steam or two-stroke engines, and $n = N/2$ for four-stroke engines.
>
> *(Khurmi Ch. 22, p. 781)*

**Table 22.2. Typical values of $C_E$ for reciprocating engines** *(Khurmi Ch. 22, p. 781)*

| Engine type | $C_E$ |
|---|---|
| Single-cylinder, double-acting steam | 0.21 |
| Cross-compound steam | 0.096 |
| Single-cylinder, single-acting, four-stroke gas | 1.93 |
| Four-cylinder, single-acting, four-stroke gas | 0.066 |
| Six-cylinder, single-acting, four-stroke gas | 0.031 |

![[15.7-04b-ce-engine-comparison.webp|500]]
*Comparison of $C_E = \Delta E / W_{\text{cycle}}$ across engine configurations from Khurmi Table 22.2, illustrating why a six-cylinder four-stroke engine needs a fraction of the flywheel inertia of a single-cylinder unit.*

Notice that for a single-cylinder four-stroke gas engine, $C_E = 1.93 > 1$. That occurs because the single power stroke generates far more positive work than the net cycle work (the excess goes to pay for compression, exhaust, and suction), so the flywheel must absorb nearly twice the net cycle work during expansion and release it across the other three strokes.

> [!tip] Quick fact
> $C_E$ is a ratio of **energies** ($\Delta E / W_{\text{cycle}}$) while $C_S$ is a ratio of **speeds** ($(N_1 - N_2)/N$). The two connect directly through the flywheel kinetic energy relation: $\Delta E = C_E W_{\text{cycle}} = I\omega^2 C_S$. *(Khurmi Ch. 22, pp. 781-782)*

## 4. Energy stored and rim mass

Look at the cross-section of an industrial flywheel rim in Fig. 22.9. The outer band of metal has axial width $b$, radial thickness $t$, and mean radius $R$ (mean diameter $D = 2R$). Because kinetic energy scales with the square of radius ($I = mk^2$), placing 90% to 95% of the wheel's inertia out at the rim makes the flywheel far lighter than a solid flat disc of the same diameter (which has $I = \frac{1}{2}mR^2$ and needs twice the mass for the same energy storage).

![[15.7-07-flywheel-rim-section.webp|440]]
*Fig. 22.9. Flywheel geometry showing the rim, arms, and hub, with rectangular rim cross-section $b \times t$ at mean radius $R$. (Khurmi Ch. 22, p. 788)*

Let $I = mk^2$ be the mass moment of inertia, $\omega_1$ and $\omega_2$ the maximum and minimum angular speeds, and $\omega = (\omega_1 + \omega_2)/2$ the mean angular speed. The kinetic energy exchanged between $\omega_1$ and $\omega_2$ factors cleanly by the difference of squares *(Khurmi Ch. 22, p. 782)*:

$$\Delta E = \tfrac{1}{2}I(\omega_1^2 - \omega_2^2) = I\left(\frac{\omega_1 + \omega_2}{2}\right)(\omega_1 - \omega_2) = I\omega(\omega_1 - \omega_2)$$

Substituting $\omega_1 - \omega_2 = \omega C_S$ translates the physics directly into the working design equation.

> [!info] Energy stored and rim mass
> $$\Delta E = \tfrac{1}{2}I(\omega_1^2 - \omega_2^2) = I\omega^2 C_S = m k^2\omega^2 C_S = 2E\,C_S$$
>
> where $E = \tfrac{1}{2}I\omega^2$ is the mean kinetic energy. For a rim-type flywheel whose thickness $t$ is small relative to $R$, take $k \approx R$ and $v = R\omega = \pi D N / 60$:
>
> $$\Delta E = m R^2\omega^2 C_S = m v^2 C_S \qquad \Rightarrow \qquad m = \frac{\Delta E}{v^2 C_S}$$
>
> In US customary units ($\Delta E$ in $\text{ft}\cdot\text{lb}$, $v$ in $\text{ft/s}$, $g = 32.2\ \text{ft/s}^2$), the rim weight in $\text{lb}$ is:
>
> $$W = \frac{g\,\Delta E}{v^2 C_S}$$
>
> *(Khurmi Ch. 22, p. 782; Llovido Sec. E, pp. 20-21)*

> [!tip] Quick fact
> **Rim geometry and densities.** Rim mass is $m = 2\pi R\,A\,\rho = \pi D\,b\,t\,\rho$ with cross-sectional area $A = b t$. Standard rim proportion is **$b/t = 2$** unless stated otherwise. Typical densities: **cast iron 7260 kg/m³** (problems often round to 7200 or 7250 kg/m³) and **cast steel 7800 to 7860 kg/m³**. If the flywheel is also a **belt pulley**, make the rim width 20 to 40 mm wider than the belt width. *(Khurmi Ch. 22, pp. 782-783; Llovido Sec. E, p. 21)*

Because the hub and arms sit close to the shaft axis and hold a small fraction of the total mass, their inertia is either neglected or assigned a stated percentage (typically 5% to 10%). When the hub and arms contribute 5% of the flywheel effect, the rim carries **95%** of $\Delta E$. In Philippine board problems where total flywheel weight is asked without an arm/hub specification, a common rule of thumb takes $W_{\text{arms+hub}} \approx 0.10\,W_{\text{rim}}$, so $W_{\text{total}} = 1.10\,W_{\text{rim}}$ *(MD References, p. 48)*.

> [!example] Worked Example 1. Rim from the turning moment areas (Khurmi Example 22.1)
> A petrol engine's turning moment diagram is drawn with scales 1 mm = 5 N·m and 1 mm = 1°. It repeats every half revolution, with loop areas (mm²) above and below the mean line, in order: $+295$, $-685$, $+40$, $-340$, $+960$, $-270$. The flywheel rim has mean diameter $D = 300\ \text{mm}$, $C_S = 0.3\%$, mean speed $N = 1800\ \text{rpm}$, rim width $b = 2t$, and $\rho = 7250\ \text{kg/m}^3$. Find the rim mass and cross-section. *(Khurmi Ch. 22, pp. 783-784)*
>
> **Basis:** Thin-rim approximation ($k = R$); hub and arm inertia neglected.
>
> ![[15.7-05-ex221-diagram.webp|400]]
> *Fig. 22.5. Turning moment diagram areas for Example 22.1. (Khurmi Ch. 22, p. 783)*
>
> **1. Energy scale and $\Delta E$**
>
> $1\ \text{mm}^2 = 5\ \text{N}\cdot\text{m} \times \dfrac{\pi}{180}\ \text{rad} = 0.08727\ \text{N}\cdot\text{m}$
>
> Running energies from $E$ at A: $E + 295$, $E - 390$, $E - 350$, $E - 690$, $E + 270$, $E$.
>
> Maximum at B ($E + 295$) and minimum at E ($E - 690$), for a total swing of $295 - (-690) = 985\ \text{mm}^2$.
>
> $\Delta E = 985 \times 0.08727 = 85.96\ \text{N}\cdot\text{m} \approx 86.0\ \text{N}\cdot\text{m}$
>
> **2. Rim mass**
>
> $\omega = \dfrac{2\pi(1800)}{60} = 188.50\ \text{rad/s}$
>
> $m = \dfrac{\Delta E}{R^2\omega^2 C_S} = \dfrac{85.96}{(0.15\ \text{m})^2(188.50\ \text{rad/s})^2(0.003)} = 35.84\ \text{kg}$
>
> **3. Rim cross-section ($b = 2t$)**
>
> $m = 2\pi R(2t^2)\rho \quad \Rightarrow \quad 35.84 = 2\pi(0.15)(2t^2)(7250) = 13\,666\,t^2$
>
> $t = \sqrt{\dfrac{35.84}{13\,666}} = 0.0512\ \text{m} = 51.2\ \text{mm}, \qquad b = 2t = 102.4\ \text{mm}$
>
> > [!success] Answer
> > Rim mass $m = 35.8\ \text{kg}$; thickness $t = 51\ \text{mm}$, width $b = 102\ \text{mm}$.

> [!example] Worked Example 2. Steam engine with $C_E$ and a hub share (Khurmi Example 22.3)
> A single-cylinder double-acting steam engine develops 150 kW at a mean speed of 80 rpm. Take $C_E = 0.1$, speed fluctuation $\pm 2\%$, rim mean diameter $D = 2\ \text{m}$, hub and spokes providing 5% of the inertia, and cast iron density $\rho = 7200\ \text{kg/m}^3$. Find the rim mass and cross-sectional area. *(Khurmi Ch. 22, pp. 785-786)*
>
> **Basis:** Steam engine cycle uses $n = N = 80$ cycles/min; rim supplies 95% of $\Delta E$.
>
> **1. Work per cycle and rim energy fluctuation**
>
> $\omega = \dfrac{2\pi(80)}{60} = 8.378\ \text{rad/s}, \qquad C_S = 2(0.02) = 0.04$
>
> $W_{\text{cycle}} = \dfrac{60P}{N} = \dfrac{60(150\,000\ \text{W})}{80\ \text{rpm}} = 112\,500\ \text{N}\cdot\text{m}$
>
> $\Delta E = C_E W_{\text{cycle}} = 0.1(112\,500) = 11\,250\ \text{N}\cdot\text{m}$
>
> $(\Delta E)_{\text{rim}} = 0.95(11\,250) = 10\,687.5\ \text{N}\cdot\text{m}$
>
> **2. Rim mass and cross-sectional area**
>
> $m = \dfrac{(\Delta E)_{\text{rim}}}{R^2\omega^2 C_S} = \dfrac{10\,687.5}{(1.0\ \text{m})^2(8.378\ \text{rad/s})^2(0.04)} = 3807\ \text{kg}$
>
> $A = \dfrac{m}{\pi D\rho} = \dfrac{3807}{\pi(2.0\ \text{m})(7200\ \text{kg/m}^3)} = 0.0842\ \text{m}^2$
>
> > [!success] Answer
> > Rim mass $m = 3807\ \text{kg}$ (Khurmi prints 3790 kg[^ex223]); rim area $A = 0.084\ \text{m}^2$.

> [!example] Worked Example 3. Four-stroke oil engine with triangular diagram (Khurmi Example 22.4)
> A single-cylinder, single-acting, four-stroke oil engine develops 20 kW at 300 rpm. Expansion work is 2.3 times the compression work, while suction and exhaust work are negligible. Speed must stay within $\pm 1\%$ of the mean. Find the moment of inertia of the flywheel. *(Khurmi Ch. 22, pp. 786-788)*
>
> **Basis:** Four-stroke cycle uses $\theta = 4\pi$ rad; expansion torque curve modeled as a triangle of base $\pi$ rad.
>
> ![[15.7-06-four-stroke-ex224.webp|400]]
> *Fig. 22.8. Idealized four-stroke turning moment diagram with triangular expansion stroke for Example 22.4. (Khurmi Ch. 22, p. 787)*
>
> **1. Work per cycle and expansion triangle**
>
> $T_{\text{mean}} = \dfrac{60P}{2\pi N} = \dfrac{60(20\,000)}{2\pi(300)} = 636.62\ \text{N}\cdot\text{m}$
>
> $W_{\text{cycle}} = T_{\text{mean}}(4\pi) = 636.62(4\pi) = 8000\ \text{N}\cdot\text{m}$
>
> $W_{\text{cycle}} = W_E - W_C = W_E - \dfrac{W_E}{2.3} = 0.5652\,W_E \quad \Rightarrow \quad W_E = 14\,154\ \text{N}\cdot\text{m}$
>
> For triangle ABC with base $\pi$ and height $T_{\max}$:
>
> $W_E = \tfrac{1}{2}\pi T_{\max} \quad \Rightarrow \quad T_{\max} = \dfrac{2(14\,154)}{\pi} = 9011\ \text{N}\cdot\text{m}$
>
> **2. $\Delta E$ from similar triangles above the mean torque line**
>
> $BG = T_{\max} - T_{\text{mean}} = 9011 - 636.62 = 8374\ \text{N}\cdot\text{m}$
>
> $\Delta E = W_E\left(\dfrac{BG}{BF}\right)^2 = 14\,154\left(\dfrac{8374}{9011}\right)^2 = 12\,225\ \text{N}\cdot\text{m}$
>
> **3. Moment of inertia**
>
> $\omega = \dfrac{2\pi(300)}{60} = 31.42\ \text{rad/s}, \qquad C_S = 2(0.01) = 0.02$
>
> $I = \dfrac{\Delta E}{\omega^2 C_S} = \dfrac{12\,225}{(31.42)^2(0.02)} = 619.3\ \text{kg}\cdot\text{m}^2$
>
> > [!success] Answer
> > $I = 619.3\ \text{kg}\cdot\text{m}^2$.

> [!tip] Quick fact
> **Triangle shortcut.** For a triangular power stroke of area $W_E$ and peak torque $T_{\max} = 2W_E/\pi$, the excess area above $T_{\text{mean}}$ scales as the square of the height ratio: $\Delta E = W_E\bigl(\tfrac{T_{\max} - T_{\text{mean}}}{T_{\max}}\bigr)^2$. A quicker conservative check is $W_E - W_{\text{cycle}}/4$. *(Khurmi Ch. 22, pp. 787-788, 805)*

## 5. Stresses in the rim

Spinning a heavy cast-iron rim at 25 to 30 m/s pulls every element of the rim radially outward with intense centrifugal acceleration ($v^2/R$). That outward pull tries to stretch the ring to a larger diameter, creating circumferential tension exactly like internal pressure inside a thin-walled cylinder. Meanwhile, the arms bolted or cast into the rim refuse to stretch as freely as the rim wants to, pinning the ring inward at $n$ discrete anchor points and forcing each curved rim segment between arms to bow outward like a fixed-ended beam.

Three stresses therefore act in a cast flywheel rim *(Khurmi Ch. 22, p. 788)*:
- **Tensile hoop stress** $\sigma_t$ caused by centrifugal force acting around the ring.
- **Tensile bending stress** $\sigma_b$ caused by radial restraint from the arms.
- **Shrinkage stress** locked in during unequal cooling of the thick rim and thinner arms in the foundry mold; because it cannot be computed reliably in closed form, it is absorbed by a generous **factor of safety**.

> [!info] Centrifugal hoop stress in the rim
> Cut the rim across a diameter and balance the outward centrifugal force on one half-ring against the two cross-sectional tension forces: $2\rho A R^2\omega^2 = 2\sigma_t A$. The cross-sectional area $A$ cancels out completely:
>
> $$\sigma_t = \rho R^2\omega^2 = \rho v^2 \qquad (\rho \text{ in kg/m}^3,\ v \text{ in m/s} \Rightarrow \sigma_t \text{ in Pa})$$
>
> Because $A$ cancels, making the rim thicker or wider **cannot reduce hoop stress**. Only material density $\rho$ and peripheral speed $v$ control bursting, so the allowable $\sigma_t$ directly sets the maximum rim speed $v = \sqrt{\sigma_t/\rho}$ and maximum mean diameter $D = 60v/(\pi N)$.
>
> *(Khurmi Ch. 22, pp. 788-790; Llovido Sec. E, p. 21)*

![[15.7-08-rim-between-arms.webp|420]]
*Fig. 22.11. Rim segment between two adjacent arms modeled as a fixed-ended beam of span $l = \pi D/n$ under uniform radial centrifugal load. (Khurmi Ch. 22, p. 790)*

> [!info] Arm-restrained bending stress and total rim stress
> Modeling each rim span between $n$ arms as a **beam fixed at both ends** of span $l = 2\pi R/n$ under uniform centrifugal load $w = b\,t\,\rho\,\omega^2 R$ per metre, with $M = wl^2/12$ and $Z = bt^2/6$, yields:
>
> $$\sigma_b = \frac{4\pi^2 \rho R^3 \omega^2}{2 n^2 t} = 19.74\,\frac{\rho v^2 R}{n^2 t}$$
>
> By G. Lanza's analysis, the arms stretch elastically by about **three quarters** of the free radial expansion of the rim, so the actual combined tensile stress in the rim is:
>
> $$\sigma = \tfrac{3}{4}\sigma_t + \tfrac{1}{4}\sigma_b = \rho v^2\left(0.75 + \frac{4.935\,R}{n^2 t}\right)$$
>
> *(Khurmi Ch. 22, p. 790)*

> [!tip] Quick fact
> **Rim speed limits (Philippine board convention split).** Board rules of thumb cap peripheral velocity at **6000 ft/min (30.5 m/s) for cast iron**. For **cast steel**, Llovido and MD References quote **10,000 ft/min (50.8 m/s)**, whereas other board reviewers quote **12,000 ft/min (61.0 m/s)**. Khurmi sets rim speed directly from allowable hoop stress $\sigma_t = \rho v^2$ (typically 13 to 29 m/s for cast iron at $\sigma_t = 4$ to $6$ MPa). *(Llovido Sec. E, p. 21; MD References, p. 48; Khurmi Ch. 22, p. 791)*

> [!example] Worked Example 4. Diameter from hoop stress with 92% rim share (Khurmi Example 22.5)
> A multi-cylinder engine runs at 600 rpm on constant load. Its crank-effort diagram has scales 1 mm = 250 N·m and 1 mm = 3°; loop areas (mm²) above and below the mean line are $+160$, $-172$, $+168$, $-191$, $+197$, $-162$. Speed must stay within $\pm 1\%$. Using cast iron ($\rho = 7250\ \text{kg/m}^3$, $\sigma_t = 6\ \text{MPa}$), $b = 2t$, and a rim providing **92%** of the flywheel effect, find $I$, $D$, $m$, and rim dimensions. *(Khurmi Ch. 22, pp. 791-793)*
>
> **Basis:** Allowable hoop stress sets $v$ and $D$; rim supplies 92% of mean kinetic energy $E$.
>
> **1. Energy scale, $\Delta E$, and total inertia $I$**
>
> $1\ \text{mm}^2 = 250 \times \dfrac{3\pi}{180} = 13.09\ \text{N}\cdot\text{m}$
>
> Running energy: $E + 160$, $E - 12$, $E + 156$, $E - 35$, $E + 162$, $E$. Maximum $E + 162$, minimum $E - 35$, swing $= 197\ \text{mm}^2$.
>
> $\Delta E = 197 \times 13.09 = 2579\ \text{N}\cdot\text{m}$
>
> $\omega = \dfrac{2\pi(600)}{60} = 62.83\ \text{rad/s}, \qquad C_S = 0.02$
>
> $I = \dfrac{\Delta E}{\omega^2 C_S} = \dfrac{2579}{(62.83)^2(0.02)} = 32.66\ \text{kg}\cdot\text{m}^2$
>
> **2. Rim speed and mean diameter from $\sigma_t$**
>
> $v = \sqrt{\dfrac{\sigma_t}{\rho}} = \sqrt{\dfrac{6 \times 10^6\ \text{Pa}}{7250\ \text{kg/m}^3}} = 28.77\ \text{m/s}$
>
> $D = \dfrac{60v}{\pi N} = \dfrac{60(28.77)}{\pi(600)} = 0.916\ \text{m} \approx 915\ \text{mm}$
>
> **3. Rim mass and cross-section**
>
> $E = \dfrac{\Delta E}{2C_S} = \dfrac{2579}{2(0.02)} = 64\,468\ \text{N}\cdot\text{m}, \qquad E_{\text{rim}} = 0.92E = 59\,310\ \text{N}\cdot\text{m}$
>
> $m = \dfrac{2E_{\text{rim}}}{v^2} = \dfrac{2(59\,310)}{(28.77)^2} = 143.3\ \text{kg}$
>
> $143.3 = 2t^2(\pi \times 0.916)(7250) \quad \Rightarrow \quad t = 0.0586\ \text{m} \approx 60\ \text{mm}, \qquad b = 2t = 120\ \text{mm}$
>
> > [!success] Answer
> > $I = 32.7\ \text{kg}\cdot\text{m}^2$; $D = 915\ \text{mm}$; $m = 143.3\ \text{kg}$; rim $t = 60\ \text{mm}$, $b = 120\ \text{mm}$.

## 6. Cyclic load torque on a driven machine

Not every flywheel sits on a reciprocating engine. Rolling mills, stone crushers, and industrial mixers are driven by steady-torque electric motors, while the **driven machine** itself imposes a periodic torque spike over several shaft revolutions. Physically, the roles reverse: the motor supplies a flat horizontal line $T_{\text{mean}}$, and the load curve rises above and dips below that line. Whenever the load rises above $T_{\text{mean}}$, the flywheel decelerates to help the motor push through the heavy pass; whenever the load drops below $T_{\text{mean}}$, the motor accelerates the flywheel back up to speed.

To size the wheel, integrate the area under one full load cycle to get the cycle work, divide by the total cycle angle $\theta_{\text{cycle}}$ to find $T_{\text{mean}}$ and motor power $P = T_{\text{mean}}\omega$, and compute $\Delta E$ as the shaded area **above** the $T_{\text{mean}}$ line between the crossing points.

![[15.7-11-ex228-diagram.webp|420]]
*Fig. 22.15. Periodic resisting torque curve of Example 22.8 over one full $6\pi\ \text{rad}$ (3-revolution) cycle. (Khurmi Ch. 22, p. 798)*

> [!tip] Quick fact
> When a driven machine repeats its torque profile every $k$ revolutions, the cycle angle is $\theta_{\text{cycle}} = 2\pi k\ \text{rad}$. Always check where the sloped ramps cross $T_{\text{mean}}$ using linear interpolation before integrating $\Delta E$. *(Khurmi Ch. 22, pp. 797-798)*

> [!example] Worked Example 5. Torque varying over 3 revolutions (Khurmi Example 22.8)
> A shaft at 250 rpm drives a machine whose resisting torque rises uniformly from 750 to 3000 N·m in half a revolution, stays at 3000 N·m for one revolution, falls uniformly to 750 N·m in half a revolution, and stays at 750 N·m for one revolution before repeating. Total speed fluctuation is 3% of the mean, rim width is 4 times thickness, allowable centrifugal stress is 6 MPa, and $\rho = 7200\ \text{kg/m}^3$. Find the motor power, rim diameter, and rim section. *(Khurmi Ch. 22, pp. 797-799)*
>
> **Basis:** Cycle spans 3 revolutions ($\theta_{\text{cycle}} = 6\pi\ \text{rad}$); total fluctuation gives $C_S = 0.03$.
>
> **1. Mean torque and motor power**
>
> $\text{Area} = 6\pi(750) + \tfrac{1}{2}\pi(2250) + 2\pi(2250) + \tfrac{1}{2}\pi(2250) = 11\,250\pi\ \text{N}\cdot\text{m}$
>
> $T_{\text{mean}} = \dfrac{11\,250\pi}{6\pi} = 1875\ \text{N}\cdot\text{m}, \qquad \omega = \dfrac{2\pi(250)}{60} = 26.18\ \text{rad/s}$
>
> $P = T_{\text{mean}}\omega = 1875(26.18) = 49\,087\ \text{W} \approx 49.1\ \text{kW}$
>
> **2. Rim speed and diameter from hoop stress**
>
> $v = \sqrt{\dfrac{6 \times 10^6}{7200}} = 28.87\ \text{m/s}, \qquad D = \dfrac{60(28.87)}{\pi(250)} = 2.205\ \text{m} \approx 2.2\ \text{m}$
>
> **3. $\Delta E$ above $T_{\text{mean}} = 1875\ \text{N}\cdot\text{m}$**
>
> Because 1875 sits halfway between 750 and 3000, the ramps cross $T_{\text{mean}}$ at midpoint ($\Delta\theta = 0.5\pi\ \text{rad}$ from each corner), with peak excess $3000 - 1875 = 1125\ \text{N}\cdot\text{m}$:
>
> $\Delta E = \tfrac{1}{2}(0.5\pi)(1125) + 2\pi(1125) + \tfrac{1}{2}(0.5\pi)(1125) = 2.5\pi(1125) = 8836\ \text{N}\cdot\text{m}$
>
> **4. Rim mass and cross-section ($b = 4t$)**
>
> $m = \dfrac{8836}{(1.1\ \text{m})^2(26.18\ \text{rad/s})^2(0.03)} = 355.0\ \text{kg}$ (using $D = 2.2\ \text{m}$)
>
> $355.0 = 4t^2(\pi \times 2.2)(7200) \quad \Rightarrow \quad t = 0.0422\ \text{m} \approx 45\ \text{mm}, \qquad b = 4t = 180\ \text{mm}$
>
> > [!success] Answer
> > $P = 49.1\ \text{kW}$; $D = 2.2\ \text{m}$; rim $t = 45\ \text{mm}$, $b = 180\ \text{mm}$.

## 7. Flywheels for punching and shearing presses

A mechanical punching press drives a hardened steel punch straight down through a sheet or plate, shearing out a slug in a fraction of a second (often 1/10 to 4/10 of one crankshaft revolution), then coasts through the remaining idle portion of the revolution while the operator repositions the plate. To keep the wheel compact, designers mount the flywheel on the **high-speed motor/pinion shaft** ahead of the gear reduction rather than on the slow crank shaft: because stored energy scales with $\omega^2$, spinning the flywheel 9 times faster cuts the required rim mass by a factor of $9^2 = 81$.

![[15.7-11b-punching-press-energy-cycle.webp|540]]
*Triangular punching force-displacement model ($E_{\text{hole}} = \frac{1}{2} F_s t_p$) and the single-cycle press energy exchange between steady motor input and short-duration punching demand.*

> [!info] Punching press energy and power
> - **Shear area** for a circular hole of diameter $d$ in plate thickness $t_p$: $A_s = \pi d\,t_p$. For a **non-circular hole**, replace $\pi d$ by the hole perimeter $P_{\text{hole}}$ (equivalently $d_{\text{eq}} = P_{\text{hole}}/\pi$).
> - **Maximum punching force:** $F_s = A_s \tau_u$, using the **ultimate shear strength** $\tau_u$ with **no factor of safety** (the press must intentionally shear the plate).
> - **Energy per hole:** $E_{\text{hole}} = \tfrac{1}{2}F_s\,t_p = \tfrac{1}{2}(\pi d\,t_p\,\tau_u)\,t_p$ (the force drops roughly linearly from $F_s$ to zero as the punch penetrates the plate).
> - **Motor power:** $P = \dfrac{E_{\text{hole}} \times (\text{holes per minute})}{60\,\eta}$ (in watts when $E_{\text{hole}}$ is in N·m).
> - **Energy fluctuation $\Delta E$:** energy drawn from the flywheel during the cut, equal to the punching energy minus the energy delivered by the motor during the cut fraction $f_{\text{cut}}$: $\Delta E = E_{\text{hole}}(1 - f_{\text{cut}})$ when motor efficiency is applied before the flywheel, or $E_T - E_{\text{belt}}$ when computed at the pulley shaft.
>
> *(Khurmi Ch. 22, pp. 799-801, 810-811; Llovido Sec. E, p. 21; MD References, p. 48)*

> [!tip] Quick fact
> **Board punching shortcuts.** Never divide $\tau_u$ by a factor of safety when finding punching force. For quick tonnage checks in inches ($d$ and $t_p$ in in), board handbooks quote $F_{\text{tons}} \approx 80\,d\,t_p$ for steel and $65\,d\,t_p$ for brass. Always compute $\omega$ and $v$ at the **flywheel's own shaft speed**, not the slower crankshaft speed. *(MD References, p. 48; Khurmi Ch. 22, p. 800)*

> [!example] Worked Example 6. Geared punching press (Khurmi Example 22.9)
> A press makes 25 working strokes per minute and punches 25 mm holes in 18 mm steel plate with $\tau_u = 300\ \text{MPa}$. Each punching operation takes 1/10 of a crankshaft revolution, and mechanical efficiency is 95%. The flywheel turns 9 times faster than the crankshaft with $C_S = 0.1$, cast iron $\sigma_t = 6\ \text{MPa}$, $\rho = 7250\ \text{kg/m}^3$, $D \le 1.4\ \text{m}$, $b = 2t$, and hub and spokes providing 5% of the inertia. Find the motor power, rim section, and hoop stress. *(Khurmi Ch. 22, pp. 799-801)*
>
> **Basis:** Flywheel speed $N = 9 \times 25 = 225\ \text{rpm}$; rim supplies 95% of $\Delta E$.
>
> **1. Punching force, energy per hole, and motor power**
>
> $A_s = \pi(25\ \text{mm})(18\ \text{mm}) = 1413.7\ \text{mm}^2$
>
> $F_s = A_s\tau_u = 1413.7\ \text{mm}^2 \times 300\ \text{N/mm}^2 = 424\,115\ \text{N}$
>
> $E_{\text{hole}} = \tfrac{1}{2}F_s t_p = \tfrac{1}{2}(424\,115\ \text{N})(0.018\ \text{m}) = 3817\ \text{N}\cdot\text{m}$
>
> $P = \dfrac{3817 \times 25}{60 \times 0.95} = 1674\ \text{W} \approx 1.675\ \text{kW}$
>
> **2. Energy fluctuation carried by the rim**
>
> The flywheel recharges during 9/10 of each revolution: $\Delta E = 0.9(3817) = 3435\ \text{N}\cdot\text{m}$.
>
> $(\Delta E)_{\text{rim}} = 0.95(3435) = 3264\ \text{N}\cdot\text{m}$
>
> **3. Rim mass and cross-section (taking $D = 1.4\ \text{m}$, $R = 0.7\ \text{m}$)**
>
> $N = 9(25) = 225\ \text{rpm}, \qquad \omega = \dfrac{2\pi(225)}{60} = 23.56\ \text{rad/s}$
>
> $m = \dfrac{3264}{(0.7\ \text{m})^2(23.56\ \text{rad/s})^2(0.1)} = 120.0\ \text{kg}$
>
> $120.0 = 2t^2(\pi \times 1.4)(7250) \quad \Rightarrow \quad t = 0.0434\ \text{m} \approx 44\ \text{mm}, \qquad b = 2t = 88\ \text{mm}$
>
> **4. Hoop stress check**
>
> $v = \dfrac{\pi(1.4)(225)}{60} = 16.49\ \text{m/s}, \qquad \sigma_t = 7250(16.49)^2 = 1.97\ \text{MPa} < 6\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > Motor $P = 1.675\ \text{kW}$; $m = 120\ \text{kg}$; rim $44\ \text{mm} \times 88\ \text{mm}$; $\sigma_t = 1.97\ \text{MPa}$ (safe).

> [!example] Worked Example 7. Punching press with belt drive and full hardware sizing (Khurmi Example 22.12)
> A press pierces 35 holes per minute, using 10 kN·m per hole in each revolution, with each piercing taking 40% of the revolution time. Power enters through a belt pulley of 800 mm diameter running at 210 rpm ahead of a gear reduction; overall efficiency is 80%. Find the motor power and design a cast-iron flywheel for **coefficient of steadiness 5**, $D \le 1.3\ \text{m}$, $\tau_{\text{shaft}} = 50\ \text{MPa}$, allowable rim and arm stress 4 MPa, and $\rho = 7200\ \text{kg/m}^3$. *(Khurmi Ch. 22, pp. 810-812)*
>
> **Basis:** $C_S = 1/5 = 0.2$; choose $D = 1.2\ \text{m}$ ($R = 0.6\ \text{m}$), $b = 2t$, six elliptical arms ($b_1 = 0.5a_1$), and $T_{\max} = 2T_{\text{mean}}$.
>
> **1. Motor power and energy fluctuation at the pulley shaft**
>
> $P = \dfrac{35 \times 10\,000}{60 \times 0.80} = 7292\ \text{W} \approx 7.29\ \text{kW}$
>
> Total energy supplied per hole: $E_T = \dfrac{10\,000}{0.80} = 12\,500\ \text{N}\cdot\text{m}$
>
> Belt speed $v_b = \pi(0.8)(210) = 527.8\ \text{m/min}$; net belt pull $= \dfrac{7292 \times 60}{527.8} = 829.0\ \text{N}$
>
> Time per cut $= \dfrac{0.40}{35} = 0.01143\ \text{min}$; belt travel during cut $= 527.8(0.01143) = 6.032\ \text{m}$
>
> Energy supplied by belt during cut: $E_B = 829.0(6.032) = 5000\ \text{N}\cdot\text{m}$
>
> $\Delta E = E_T - E_B = 12\,500 - 5000 = 7500\ \text{N}\cdot\text{m}$ (Khurmi rounds intermediate steps to 7504 N·m)
>
> **2. Rim mass and cross-section**
>
> $\omega = \dfrac{2\pi(210)}{60} = 21.99\ \text{rad/s}$
>
> $m = \dfrac{7500}{(0.6)^2(21.99)^2(0.2)} = 215.4\ \text{kg}$
>
> $215.4 = 2t^2(\pi \times 1.2)(7200) \quad \Rightarrow \quad t = 0.0630\ \text{m}$, take **65 mm**; $b = 2t = \mathbf{130\ \text{mm}}$
>
> **3. Shaft, hub, arms, key, and total rim stress check**
>
> $T_{\text{mean}} = \dfrac{60(7292)}{2\pi(210)} = 331.6\ \text{N}\cdot\text{m}, \qquad T_{\max} = 2T_{\text{mean}} = 663.1\ \text{N}\cdot\text{m}$
>
> $d_1 = \left(\dfrac{16 T_{\max}}{\pi\tau}\right)^{1/3} = \left(\dfrac{16 \times 663.1 \times 10^3}{\pi \times 50}\right)^{1/3} = 40.7\ \text{mm}$, take **45 mm**
>
> Hub diameter $d = 2d_1 = 90\ \text{mm}$ ($r = 45\ \text{mm}$); hub length $l = b = 130\ \text{mm}$.
>
> Six elliptical arms: $M = \dfrac{T_{\max}}{R n}(R - r) = \dfrac{663.1}{0.6 \times 6}(0.6 - 0.045) = 102.2\ \text{N}\cdot\text{m}$
>
> With $Z = 0.05a_1^3$ and $\sigma_b = 4\ \text{MPa}$: $a_1 = \left(\dfrac{102.2 \times 10^3}{0.05 \times 4}\right)^{1/3} = 80.0\ \text{mm}$, $b_1 = 40\ \text{mm}$.
>
> Standard key for 45 mm shaft ($w = 16\ \text{mm}$, thickness $10\ \text{mm}$): $L = \dfrac{663.1 \times 10^3}{16 \times 50 \times 22.5} = 36.8\ \text{mm}$, take **38 mm**.
>
> Total rim stress check at $v = \pi(1.2)(210)/60 = 13.19\ \text{m/s}$:
>
> $\sigma = 7200(13.19)^2\left(0.75 + \dfrac{4.935 \times 0.6}{36 \times 0.065}\right) = 2.53\ \text{MPa} < 4\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > Motor 7.29 kW; $\Delta E = 7500\ \text{N}\cdot\text{m}$; $m = 215.4\ \text{kg}$; rim $65 \times 130\ \text{mm}$; shaft 45 mm; hub $90 \times 130\ \text{mm}$; arms $80 \times 40\ \text{mm}$; key $16 \times 10 \times 38\ \text{mm}$; $\sigma = 2.53\ \text{MPa}$ (safe).

> [!example] Worked Example 10. US customary punching press with square hole and speed limit (Board-format problem)
> A cast-iron flywheel on a punching press turns at 240 rpm with mean rim speed limited to 5400 ft/min (below the 6000 ft/min cast-iron limit). The press punches a 1.0 in. square hole in a 0.50 in. thick steel plate ($\tau_u = 50\,000\ \text{psi}$). The flywheel supplies 85% of the punching energy with $C_S = 0.10$, and the hub and arms add 10% to the rim weight. Find (a) punching force and energy per hole, (b) mean rim diameter $D$, and (c) rim weight $W_{\text{rim}}$ and total flywheel weight $W_{\text{total}}$. *(Method from Llovido Sec. E, pp. 20-21; MD References, p. 48; data chosen for this pack.)*
>
> **Basis:** Non-circular perimeter $P_{\text{hole}} = 4(1.0) = 4.0\ \text{in.}$; no factor of safety on $\tau_u$; $g = 32.2\ \text{ft/s}^2$.
>
> **1. Punching force and energy per hole**
>
> $A_s = P_{\text{hole}}\,t_p = (4.0\ \text{in.})(0.50\ \text{in.}) = 2.0\ \text{in.}^2$
>
> $F_s = A_s\tau_u = (2.0\ \text{in.}^2)(50\,000\ \text{psi}) = 100\,000\ \text{lbf} = 50.0\ \text{tons}$
>
> $E_{\text{hole}} = \tfrac{1}{2}F_s t_p = \tfrac{1}{2}(100\,000\ \text{lbf})\left(\dfrac{0.50}{12}\ \text{ft}\right) = 2083.3\ \text{ft}\cdot\text{lb}$
>
> $\Delta E = 0.85(2083.3) = 1770.8\ \text{ft}\cdot\text{lb}$
>
> **2. Mean diameter from rim speed limit**
>
> $v = \dfrac{5400\ \text{ft/min}}{60\ \text{s/min}} = 90.0\ \text{ft/s}$
>
> $D = \dfrac{v_{\text{fpm}}}{\pi N} = \dfrac{5400}{\pi(240)} = 7.162\ \text{ft} = 85.9\ \text{in.}$
>
> **3. Rim weight and total flywheel weight**
>
> $W_{\text{rim}} = \dfrac{g\,\Delta E}{C_S v^2} = \dfrac{(32.2\ \text{ft/s}^2)(1770.8\ \text{ft}\cdot\text{lb})}{(0.10)(90.0\ \text{ft/s})^2} = 70.40\ \text{lb}$
>
> $W_{\text{total}} = 1.10\,W_{\text{rim}} = 1.10(70.40) = 77.44\ \text{lb}$
>
> > [!success] Answer
> > (a) $F_s = 100\,000\ \text{lbf}$ (50 tons), $E_{\text{hole}} = 2083\ \text{ft}\cdot\text{lb}$; (b) $D = 7.16\ \text{ft}$ (85.9 in.); (c) $W_{\text{rim}} = 70.4\ \text{lb}$, $W_{\text{total}} = 77.4\ \text{lb}$.

## 8. Flywheel arms and hub assembly

The rim cannot float in space; torque must travel continuously from the shaft, across the sunk key into the hub, out through the radial arms, and into the rim. Whenever the engine fires or a press punch hits steel, the inertia of the heavy rim resists the sudden speed change, twisting the hub relative to the rim and bending every arm like a cantilever beam built into the hub. Designers shape flywheel arms with an **elliptical cross-section** oriented with the major axis $a_1$ in the plane of rotation for two practical reasons: placing depth in the plane of rotation maximizes bending stiffness ($Z \propto b_1 a_1^2$) where torque bends the arm, while the streamlined oval profile slices cleanly through air to cut windage drag and noise.

![[15.7-09-arm-cantilever.webp|440]]
*Fig. 22.16. Flywheel arm modeled as a cantilever fixed at the hub of radius $r$ and loaded at the rim by tangential force $T/(Rn)$. (Khurmi Ch. 22, p. 802)*

> [!info] Stresses in flywheel arms
> 1. **Direct tension** from the centrifugal pull of the rim: $\sigma_{t1} = \tfrac{3}{4}\rho v^2$ (matching Lanza's three-quarters arm stretch factor).
> 2. **Bending stress** from transmitted torque $T$. Modeling $T$ at the mean rim radius $R$ as a tangential load $T/R$ shared equally by $n$ cantilever arms fixed at the hub outer radius $r$:
>
> $$M = \frac{T}{R\,n}(R - r), \qquad \sigma_{b1} = \frac{M}{Z}$$
>
> Total tensile stress at the hub root is $\sigma = \sigma_{t1} + \sigma_{b1}$.
>
> 3. **Additional belt-pulley bending:** if the flywheel is also a belt pulley (see [[Flat Belt Drives and Pulleys]]), add bending from the net belt pull $(T_1 - T_2)$ carried by only **half the arms**:
>
> $$\sigma_{b2} = \frac{(T_1 - T_2)(R - r)}{(n/2)\,Z}$$
>
> *(Khurmi Ch. 22, pp. 801-802)*

![[15.7-10-elliptical-arm.webp|300]]
*Fig. 22.17. Elliptical arm cross-section with major axis $a_1$ in the plane of rotation and minor axis $b_1$. (Khurmi Ch. 22, p. 803)*

> [!info] Proportions of arms, shaft, hub, and key
> - **Elliptical arm section:** standard ratio $a_1 = 2b_1$, so $Z = \dfrac{\pi}{32}b_1 a_1^2 \approx 0.05\,a_1^3$. Solve $\sigma_b = M/Z$ for $a_1$ at the hub root.
> - **Arm taper:** taper toward the rim by about **20 mm per metre** of arm length on the major axis $a_1$ and **10 mm per metre** on the minor axis $b_1$, since bending moment drops linearly to zero at the rim.
> - **Number of arms:** usually **6**; 8, 10, or 12 for very large wheels. Straight arms are lighter and easier to cast than curved arms.
> - **Factor of safety for arms:** at least **8** because torque reverses during cyclic acceleration and deceleration; up to **15** for punching presses or severe shock service.
> - **Shaft diameter $d_1$:** from pure torsion ([[Shaft Design]]), $T_{\max} = \dfrac{\pi}{16}\tau d_1^3$. When peak torque is unstated, take $T_{\max} = 2T_{\text{mean}}$.
> - **Hub dimensions:** outer diameter $d = 2d_1$; length $l$ usually equal to rim width $b$ (typical range $2d_1$ to $2.5d_1$). Check torsional stress as a hollow shaft: $T_{\max} = \dfrac{\pi}{16}\tau\,\dfrac{d^4 - d_1^4}{d}$.
> - **Sunk key:** pick standard width $w$ and thickness for shaft $d_1$ ([[Keys and Couplings]]); size length $L$ from shear, $T_{\max} = L\,w\,\tau\,\dfrac{d_1}{2}$.
> - **Small wheels:** flywheels under **600 mm** diameter omit arms and use a solid **web** with handling holes.
>
> *(Khurmi Ch. 22, pp. 803-804)*

> [!tip] Quick fact
> Remember the two standard flywheel hardware proportions tested repeatedly: hub diameter **$d = 2d_1$**, elliptical arm **$a_1 = 2b_1$** with **$Z = 0.05\,a_1^3$**, and default peak shaft torque **$T_{\max} = 2T_{\text{mean}}$** when only power and rpm are given. *(Khurmi Ch. 22, pp. 803-804)*

> [!example] Worked Example 8. Complete design of a four-stroke engine flywheel (Khurmi Example 22.10)
> Design a cast-iron flywheel for a four-stroke engine developing 180 kW at 240 rpm. Allowable hoop stress is 5.2 MPa, total speed fluctuation is 3%, power-stroke work is one-third more than the average work per cycle, maximum shaft torque is twice the mean torque, and $\rho = 7220\ \text{kg/m}^3$. Take $b = 2t$, $\tau = 40\ \text{MPa}$ for steel shaft and key, and $\sigma_b = 15\ \text{MPa}$ for six cast-iron arms ($b_1 = 0.5a_1$). *(Khurmi Ch. 22, pp. 804-807)*
>
> **Basis:** Four-stroke cycle uses $\theta = 4\pi$; corrected speed $N = 240\ \text{rpm}$ used throughout[^ex2210].
>
> **1. Maximum fluctuation of energy $\Delta E$**
>
> $T_{\text{mean}} = \dfrac{60(180\,000)}{2\pi(240)} = 7162\ \text{N}\cdot\text{m}, \qquad W_{\text{cycle}} = 7162(4\pi) = 90\,000\ \text{N}\cdot\text{m}$
>
> $W_E = \tfrac{4}{3}(90\,000) = 120\,000\ \text{N}\cdot\text{m} = \tfrac{1}{2}\pi T_{\max} \quad \Rightarrow \quad T_{\max} = 76\,394\ \text{N}\cdot\text{m}$
>
> $\Delta E = W_E\left(\dfrac{T_{\max} - T_{\text{mean}}}{T_{\max}}\right)^2 = 120\,000\left(\dfrac{76\,394 - 7162}{76\,394}\right)^2 = 98\,555\ \text{N}\cdot\text{m}$
>
> **2. Rim diameter, mass, and cross-section**
>
> $v = \sqrt{\dfrac{5.2 \times 10^6}{7220}} = 26.84\ \text{m/s}, \qquad D = \dfrac{60(26.84)}{\pi(240)} = 2.136\ \text{m}\ (R = 1.068\ \text{m})$
>
> $\omega = \dfrac{2\pi(240)}{60} = 25.13\ \text{rad/s}$
>
> $m = \dfrac{98\,555}{(1.068)^2(25.13)^2(0.03)} = 4561\ \text{kg}$
>
> $4561 = 2t^2(\pi \times 2.136)(7220) \quad \Rightarrow \quad t = 0.217\ \text{m}$, take **220 mm**; $b = 2t = \mathbf{440\ \text{mm}}$
>
> **3. Shaft and hub**
>
> $T_{\text{shaft,max}} = 2(7162) = 14\,324\ \text{N}\cdot\text{m}$
>
> $d_1 = \left(\dfrac{16 \times 14\,324 \times 10^3}{\pi \times 40}\right)^{1/3} = 122.2\ \text{mm}$, take **125 mm**
>
> Hub diameter $d = 2d_1 = 250\ \text{mm}$ ($r = 0.125\ \text{m}$); hub length $l = b = 440\ \text{mm}$.
>
> **4. Arms ($n = 6$, $b_1 = 0.5a_1$, $\sigma_b = 15\ \text{MPa}$)**
>
> $M = \dfrac{14\,324}{1.068 \times 6}(1.068 - 0.125) = 2108\ \text{N}\cdot\text{m}$
>
> $a_1 = \left(\dfrac{2108 \times 10^3}{0.05 \times 15}\right)^{1/3} = 141.1\ \text{mm}$, take **140 mm** by **70 mm**.
>
> **5. Sunk key (125 mm shaft: standard $36\ \text{mm} \times 20\ \text{mm}$)**
>
> $L = \dfrac{14\,324 \times 10^3}{36 \times 40 \times 62.5} = 159.2\ \text{mm}$, take **160 mm**.
>
> **6. Combined rim stress check**
>
> $\sigma = 7220(26.84)^2\left(0.75 + \dfrac{4.935 \times 1.068}{36 \times 0.22}\right) = 5.20(0.75 + 0.666) = 7.36\ \text{MPa} < 15\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > $D = 2.14\ \text{m}$; rim $220 \times 440\ \text{mm}$ ($m = 4561\ \text{kg}$); shaft 125 mm; hub $250 \times 440\ \text{mm}$; arms $140 \times 70\ \text{mm}$; key $36 \times 20 \times 160\ \text{mm}$; $\sigma = 7.36\ \text{MPa}$ (safe).

## 9. Flywheel construction and split-rim joints

As a cast-iron flywheel grows larger, foundry physics dictates its geometry. Small wheels cool fast and uniformly, so a solid plate or web works cleanly. Once diameter exceeds about 2.5 m, however, thin arms solidify and shrink far faster than the massive outer rim; if cast as one continuous ring, that uneven contraction locks severe residual tensile stresses into the arms and can crack the casting before it ever spins. Casting large flywheels in **two halves** (a split flywheel) solves both foundry shrinkage and shipping/installation onto long engine crankshafts.

![[15.7-12-web-and-arm-flywheels.webp|440]]
*Fig. 22.19. (a) Solid web flywheel with handling holes for small diameters; (b) arm-type flywheel for medium diameters. (Khurmi Ch. 22, p. 812)*

> [!info] Construction ranges and split-rim fasteners
> - **Up to about 600 mm diameter:** cast in one piece with a solid **web** (often with lightening/handling holes) connecting rim and hub.
> - **About 600 mm to 2.5 m diameter:** cast in one piece with **arms** (usually 6) replacing the web to cut weight and cooling mass.
> - **Above 2.5 m diameter:** cast in **two pieces (split flywheel)** to relieve foundry shrinkage stresses and ease transport and assembly. Part the wheel **through the arms** (splitting an arm down its centreline) rather than midway between arms so the joint avoids the peak mid-span centrifugal bending moment.
> - **Rim fasteners:** the two halves bolt together at the hub and join at the rim using **flanged bolts**, a **cotter/anchor joint**, or heated **shrink links** (steel dog-bone links shrunk into rim recesses). Shrink link depth (or width) is **1.25 to 1.35 times** link thickness, with the machined slot cut slightly wider than the link for assembly.
>
> *(Khurmi Ch. 22, pp. 812-813)*

![[15.7-13-split-flywheel.webp|420]]
*Fig. 22.20. Split flywheel assembly with bolted hub and cotter joint at the rim. (Khurmi Ch. 22, p. 813)*

![[15.7-14-shrink-links.webp|400]]
*Fig. 22.21. Shrink links seated into opposite sides of a split flywheel rim. (Khurmi Ch. 22, p. 814)*

**Table 22.3. Relative strength of rim joints compared to a solid rim** *(Khurmi Ch. 22, p. 814)*

| Rim joint construction | Relative strength |
|---|---|
| Solid rim (one-piece casting) | 1.00 |
| Flanged bolted joint, parted between arms | 0.25 |
| Flanged bolted joint, parted on an arm | 0.50 |
| Shrink link joint | 0.60 |
| Cotter or anchor joint | 0.70 |

> [!tip] Quick fact
> Splitting a flanged bolted rim **on an arm** doubles its relative joint strength compared to splitting **between arms** (0.50 vs. 0.25). Shrink links reach 0.60 and cotter/anchor joints reach 0.70. Some board reviewers quote 0.75 for a bolted split rim; use the figure stated in the problem. *(Khurmi Ch. 22, p. 814)*

> [!example] Worked Example 9. Split flywheel bolts, shrink links, and arms (Khurmi Example 22.13)
> A split flywheel has outside diameter 1.80 m, inside diameter 1.35 m, width 300 mm, and runs at 250 rpm while transmitting 15 kN·m. Four bolts join the halves through the hub and near the rim ($\sigma = 35\ \text{MPa}$), four shrink links tie the rim ($\sigma = 40\ \text{MPa}$, width $w = 1.25h$), six elliptical arms carry the torque ($\sigma_b = 15\ \text{MPa}$, $b_1 = 0.5a_1$), shaft diameter is 150 mm, and $\rho = 7200\ \text{kg/m}^3$. Size the bolts, shrink links, and arms. *(Khurmi Ch. 22, pp. 814-815)*
>
> **Basis:** Bolts resist one rim cross-section force $F = \sigma_t A$; four shrink links across the two split seams resist the full half-rim separating force $2\sigma_t A$.
>
> **1. Centrifugal rim force and hub/rim bolts**
>
> $D = \dfrac{1.80 + 1.35}{2} = 1.575\ \text{m}\ (R = 0.7875\ \text{m}), \qquad t = \dfrac{1.80 - 1.35}{2} = 0.225\ \text{m}$
>
> $v = \dfrac{\pi(1.575)(250)}{60} = 20.62\ \text{m/s}, \qquad \sigma_t = 7200(20.62)^2 = 3.06\ \text{MPa}$
>
> $A = 0.30(0.225) = 0.0675\ \text{m}^2, \qquad F = \sigma_t A = (3.06 \times 10^6)(0.0675) = 206\,574\ \text{N}$
>
> Sizing four bolts to match $F$:
>
> $4 \times \dfrac{\pi}{4}d_c^2(35) = 206\,574 \quad \Rightarrow \quad d_c = 43.3\ \text{mm}$
>
> Selecting a standard metric coarse bolt from tables: **M56** ($d_c = 48.65\ \text{mm}$; Khurmi rounds $\sigma_t$ to 3.1 MPa and gets $d_c = 43.6\ \text{mm}$).
>
> **2. Four shrink links**
>
> Total separating force on half the rim $= 2\sigma_t A = 413\,148\ \text{N}$:
>
> $4 \times (1.25h^2)(40) = 413\,148 \quad \Rightarrow \quad 200h^2 = 413\,148 \quad \Rightarrow \quad h = 45.5\ \text{mm}$
>
> Take **$h = 46\ \text{mm}$** and $w = 1.25(46) = \mathbf{58\ \text{mm}}$.
>
> **3. Six elliptical arms**
>
> Hub diameter $d = 2(150) = 300\ \text{mm}$ ($r = 0.15\ \text{m}$):
>
> $M = \dfrac{T}{R n}(R - r) = \dfrac{15\,000}{0.7875 \times 6}(0.7875 - 0.15) = 2024\ \text{N}\cdot\text{m}$
>
> $a_1 = \left(\dfrac{2024 \times 10^3}{0.05 \times 15}\right)^{1/3} = 139.2\ \text{mm}$, take **$a_1 = 140\ \text{mm}$**, $b_1 = \mathbf{70\ \text{mm}}$.
>
> > [!success] Answer
> > Four M56 bolts; four shrink links $46\ \text{mm} \times 58\ \text{mm}$; six elliptical arms $140\ \text{mm} \times 70\ \text{mm}$.

## 10. Self-checks

> [!question]- 1. What separates the job of a flywheel from the job of a governor?
> > [!success]- Answer
> > A flywheel smooths speed variation within one operating cycle by storing and releasing kinetic energy. A governor regulates the mean speed over many cycles when external load changes by adjusting the fuel or steam supply.

> [!question]- 2. An engine's speed fluctuates within $\pm 1.5\%$ of the mean speed. What is $C_S$ and what is the coefficient of steadiness $m$?
> > [!success]- Answer
> > Total fluctuation is $2 \times 1.5\% = 3\%$, so $C_S = 0.03$, and steadiness is $m = 1/C_S = 33.3$.

> [!question]- 3. Where on a turning moment diagram does the flywheel reach its highest and lowest speeds?
> > [!success]- Answer
> > Highest speed occurs where cumulative running energy is maximum (at the end of a surplus area above $T_{\text{mean}}$). Lowest speed occurs where cumulative running energy is minimum (at the end of a deficit area below $T_{\text{mean}}$).

> [!question]- 4. Why does centrifugal hoop stress $\sigma_t = \rho v^2$ stay unchanged if you double the rim cross-sectional area $A$?
> > [!success]- Answer
> > Both the centrifugal load pulling the rim apart and the cross-sectional area resisting that pull scale directly with $A$, so $A$ cancels out. Only density $\rho$ and rim velocity $v$ remain.

> [!question]- 5. Why is the flywheel of a geared punching press mounted on the high-speed motor/pinion shaft instead of the slow crankshaft?
> > [!success]- Answer
> > Stored energy scales with $\omega^2$ ($\Delta E = m R^2 \omega^2 C_S$). Mounting the flywheel on a shaft spinning $k$ times faster cuts the required rim mass by a factor of $k^2$.

> [!question]- 6. Why do punching-press flywheel arms use a factor of safety up to 15, while no factor of safety is applied to $\tau_u$ when computing the punching force?
> > [!success]- Answer
> > Flywheel arms experience cyclic reversing bending plus heavy impact shocks and must never fracture. Punching force must intentionally exceed the plate's ultimate shear strength to cut out the slug, so $\tau_u$ is used directly without a safety divisor.

> [!question]- 7. Why is a split flywheel parted through an arm instead of midway between two arms?
> > [!success]- Answer
> > Splitting through an arm avoids the peak mid-span centrifugal bending moment between arms, and doubles the relative strength of a bolted flanged joint from 0.25 to 0.50.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Coefficients and speeds
- **Spot it:** Prompts naming "coefficient of fluctuation", "coefficient of steadiness", or "speed varies from $N_2$ to $N_1$".
- **3-Minute Steps:** (1) Compute $N = (N_1 + N_2)/2$ and $C_S = (N_1 - N_2)/N$. (2) Steadiness $m = 1/C_S$. (3) Convert "$\pm x\%$" directly to $C_S = 2x\%$.
- **Traps & conventions:** When mean speed $N$ and $C_S$ are given, recover extreme speeds via $N_{1,2} = N(1 \pm C_S/2)$. Llovido writes $C_f$ for $C_S$.
- **Sanity check:** $C_S \le 0.20$ even for crushers and presses; generators sit near $0.002$ to $0.003$.

### Pattern 2. Energy swing $\Delta E$ from turning moment loop areas
- **Spot it:** Prompts listing signed loop areas above and below the mean torque line with graph scales ($1\ \text{mm} = x\ \text{N}\cdot\text{m}$, $1\ \text{mm} = y^\circ$).
- **3-Minute Steps:** (1) Compute area scale $k = x \cdot (y\pi/180)\ \text{N}\cdot\text{m/mm}^2$. (2) Build the running cumulative sum starting at 0. (3) Multiply $(\max - \min)$ by $k$ to get $\Delta E$.
- **Traps & conventions:** Always convert the angle scale to radians; $\Delta E$ is the largest cumulative swing, rarely just the largest single area.
- **Sanity check:** The cumulative sum must return to 0 at the end of a closed cycle.

### Pattern 3. Rim mass and cross-section (SI and US units)
- **Spot it:** Prompts asking for "rim mass", "rim weight", or "rim cross-section with width twice thickness".
- **3-Minute Steps:** (1) SI: $m = \Delta E/(v^2 C_S)$ or $\Delta E/(R^2\omega^2 C_S)$; US: $W = g\Delta E/(v^2 C_S)$. (2) Find area $A = m/(\pi D\rho)$. (3) For aspect ratio $r = b/t$, compute $t = \sqrt{A/r}$ and $b = r t$.
- **Traps & conventions:** Apply the rim's inertia share (e.g., 95% if hub/arms take 5%) to $\Delta E$ before solving for $m$. If total weight is asked in board problems with no share given, check whether $W_{\text{total}} = 1.10\,W_{\text{rim}}$ applies.
- **Sanity check:** Radial thickness $t$ runs tens of millimetres on small wheels and 100 to 250 mm on large engines.

### Pattern 4. Mean diameter from hoop stress or rim speed limit
- **Spot it:** Prompts giving allowable "hoop stress", "centrifugal stress", or "cast iron / cast steel speed limit".
- **3-Minute Steps:** (1) Compute $v = \sqrt{\sigma_t/\rho}$ (with $\sigma_t$ in Pa and $\rho$ in $\text{kg/m}^3$), or take the speed cap (6000 fpm CI; 10,000 or 12,000 fpm CS). (2) Solve $D = 60v/(\pi N)$ (SI) or $D = v_{\text{fpm}}/(\pi N)$ (ft).
- **Traps & conventions:** Never plug MPa directly into $\sqrt{\sigma_t/\rho}$ without multiplying by $10^6$.
- **Sanity check:** Cast iron at 6 MPa yields $v \approx 28.8\ \text{m/s}$ (about 5660 fpm).

### Pattern 5. Engine $\Delta E$ from power and cycle type
- **Spot it:** Prompts stating "four-stroke", "two-stroke", "steam engine", "$C_E$", or "power stroke work is $k$ times compression work".
- **3-Minute Steps:** (1) Find $W_{\text{cycle}} = 60P/n$ ($n = N/2$ for four-stroke, $n = N$ for two-stroke/steam). (2) Use $\Delta E = C_E W_{\text{cycle}}$, or for a triangular power stroke compute $W_E$, $T_{\max} = 2W_E/\pi$, and $\Delta E = W_E[(T_{\max} - T_{\text{mean}})/T_{\max}]^2$. (3) Feed $\Delta E$ into Pattern 3.
- **Traps & conventions:** Four-stroke cycles span $4\pi\ \text{rad}$ ($n = N/2$); missing the factor of 2 cuts $W_{\text{cycle}}$ in half.
- **Sanity check:** Single-cylinder four-stroke engines often have $\Delta E > W_{\text{cycle}}$.

### Pattern 6. Punching and shearing presses
- **Spot it:** Prompts naming "punch", "hole diameter", "plate thickness", "ultimate shear stress", and "strokes per minute".
- **3-Minute Steps:** (1) Compute $F_s = (\text{perimeter})\,t_p\,\tau_u$ and $E_{\text{hole}} = \tfrac{1}{2}F_s t_p$. (2) Motor power $P = E_{\text{hole}} \times (\text{holes/min})/(60\eta)$. (3) Find $\Delta E = E_{\text{hole}}(1 - f_{\text{cut}})$ (or $E_T - E_{\text{belt}}$). (4) Size rim using the flywheel's own shaft speed.
- **Traps & conventions:** Keep the $\tfrac{1}{2}$ factor for triangular punching work; never apply a factor of safety to $\tau_u$; multiply crankshaft rpm by the gear ratio to get flywheel rpm.
- **Sanity check:** Check $\sigma_t = \rho v^2$ to confirm rim stress stays well below allowable.

### Pattern 7. Arm and hub assembly sizing
- **Spot it:** Prompts asking for "elliptical arms", "shaft diameter", "hub dimensions", or "sunk key".
- **3-Minute Steps:** (1) Take $T_{\max} = 2T_{\text{mean}}$ if unstated. (2) Size shaft $d_1 = (16T_{\max}/(\pi\tau))^{1/3}$. (3) Set hub $d = 2d_1$ and $l = b$. (4) Compute arm moment $M = T_{\max}(R - r)/(Rn)$ and $a_1 = (M/(0.05\sigma_b))^{1/3}$. (5) Size key length $L = 2T_{\max}/(w\tau d_1)$.
- **Traps & conventions:** Arm lever length is $(R - r)$, measured from hub outer radius $r = d/2$ to mean rim radius $R$.
- **Sanity check:** Elliptical major axis $a_1$ typically falls between 80 and 160 mm for industrial flywheels.

## Appendix A. Formula sheet

| Quantity | Formula | Units / notes |
|---|---|---|
| Coefficient of fluctuation of speed | $C_S = \dfrac{N_1 - N_2}{N} = \dfrac{2(N_1 - N_2)}{N_1 + N_2} = \dfrac{\omega_1 - \omega_2}{\omega} = \dfrac{v_1 - v_2}{v}$ | dimensionless ($C_f$ in Llovido) |
| Coefficient of steadiness | $m = 1/C_S$ | dimensionless |
| Mean torque | $T_{\text{mean}} = \dfrac{P}{\omega} = \dfrac{60P}{2\pi N}$ | $\text{N}\cdot\text{m}$ ($P$ in W, $N$ in rpm) |
| Work done per cycle | $W_{\text{cycle}} = T_{\text{mean}}\theta = \dfrac{60P}{n}$ | $\theta = 2\pi$ (2-stroke/steam), $4\pi$ (4-stroke); $n = N$ or $N/2$ |
| Coefficient of fluctuation of energy | $C_E = \dfrac{\Delta E}{W_{\text{cycle}}}$ | dimensionless |
| Maximum fluctuation of energy | $\Delta E = E_{\max} - E_{\min} = I\omega^2 C_S = m k^2\omega^2 C_S = 2E\,C_S$ | J ($\text{N}\cdot\text{m}$) or $\text{ft}\cdot\text{lb}$ |
| Turning-moment area scale | $1\ \text{mm}^2 = (\text{torque scale}) \times (\text{angle scale in rad})$ | $\text{N}\cdot\text{m/mm}^2$ |
| Triangular power stroke | $T_{\max} = \dfrac{2W_E}{\pi}, \quad \Delta E = W_E\left(\dfrac{T_{\max} - T_{\text{mean}}}{T_{\max}}\right)^2$ | base $\pi\ \text{rad}$ |
| Rim mass (SI) | $m = \dfrac{\Delta E}{v^2 C_S} = \pi D\,b\,t\,\rho$ | kg ($b/t = 2$ usual) |
| Rim weight (US customary) | $W = \dfrac{g\,\Delta E}{v^2 C_S}$ | lb ($g = 32.2\ \text{ft/s}^2$, $v$ in ft/s) |
| Mean rim speed | $v = \dfrac{\pi D N}{60} = R\omega$ | m/s (or $\pi D N$ in fpm with $D$ in ft) |
| Centrifugal hoop stress | $\sigma_t = \rho v^2 = \rho R^2\omega^2$ | Pa ($\rho$ in $\text{kg/m}^3$, $v$ in m/s) |
| Combined rim stress (Lanza) | $\sigma = \tfrac{3}{4}\sigma_t + \tfrac{1}{4}\sigma_b = \rho v^2\left(0.75 + \dfrac{4.935\,R}{n^2 t}\right)$ | Pa ($n$ = number of arms) |
| Arm centrifugal tension | $\sigma_{t1} = \tfrac{3}{4}\rho v^2$ | Pa |
| Arm bending moment | $M = \dfrac{T}{R n}(R - r)$ | $\text{N}\cdot\text{m}$ (cantilever fixed at hub radius $r$) |
| Belt-pulley arm bending | $\sigma_{b2} = \dfrac{(T_1 - T_2)(R - r)}{(n/2)Z}$ | half the arms effective |
| Elliptical arm section modulus | $Z = \dfrac{\pi}{32}b_1 a_1^2 \approx 0.05\,a_1^3$ | for $a_1 = 2b_1$; taper 20 and 10 mm/m |
| Shaft diameter (pure torsion) | $T_{\max} = \dfrac{\pi}{16}\tau d_1^3$ | $T_{\max} = 2T_{\text{mean}}$ if unstated |
| Hub proportions | $d = 2d_1, \quad l = b\ (\text{or } 2d_1 \text{ to } 2.5d_1)$ | check as hollow shaft |
| Sunk key shear | $T_{\max} = L\,w\,\tau\,\dfrac{d_1}{2}$ | $\text{N}\cdot\text{mm}$ |
| Punching force and energy | $F_s = (\text{perimeter})\,t_p\,\tau_u, \quad E_{\text{hole}} = \tfrac{1}{2}F_s t_p$ | no FOS on $\tau_u$ |
| Rotational kinematics | $\omega = 2\pi N/60,\ \alpha = (\omega_2 - \omega_1)/t,\ \theta = \omega_1 t + \tfrac{1}{2}\alpha t^2$ | rad/s, $\text{rad/s}^2$, rad |
| Standard densities | Cast iron: 7260 kg/m³ (7200 to 7250 in problems); Cast steel: 7800 to 7860 kg/m³ | SI |

## Appendix B. Board traps

1. **"$\pm x\%$ of the mean" means $C_S = 2x\%$.** A $\pm 2\%$ band has total fluctuation 0.04, whereas "total fluctuation of 2%" has $C_S = 0.02$.
2. **Four-stroke cycles use $4\pi$ radians ($n = N/2$).** Using $2\pi$ cuts work per cycle and rim mass in half.
3. **$C_S$ is a speed ratio and $C_E$ is an energy ratio.** Swapping them produces wildly wrong inertia values.
4. **Diagram angle scale must be in radians.** Multiplying torque-per-mm by degrees-per-mm inflates $\Delta E$ by a factor of $180/\pi \approx 57.3$.
5. **Hub and arm inertia share reduces the rim's share of $\Delta E$.** If arms and hub provide 5% of the flywheel effect, size the rim for $0.95\Delta E$.
6. **Punching energy carries the $\tfrac{1}{2}$ factor.** Because shearing force falls from $F_s$ to zero as the punch exits, $E_{\text{hole}} = \tfrac{1}{2}F_s t_p$.
7. **Never apply a factor of safety to $\tau_u$ in punching problems.** The punch must intentionally fracture the plate.
8. **Use the flywheel's own shaft speed in geared presses.** A 9:1 gear ratio means the flywheel turns 9 times faster than the crankshaft.
9. **Hoop stress $\sigma_t = \rho v^2$ outputs pascals.** Multiply MPa by $10^6$ before taking the square root for $v$.
10. **Standard hardware proportions:** hub $d = 2d_1$, elliptical arm $a_1 = 2b_1$ ($Z = 0.05a_1^3$), and $T_{\max} = 2T_{\text{mean}}$ when unstated.
11. **Rim joint strength convention split:** Khurmi Table 22.3 lists 0.25 (flanged between arms), 0.50 (flanged on arm), 0.60 (shrink links), and 0.70 (cotter/anchor). Some board reviewers quote 0.75 for a bolted split rim; follow the figure named in the problem.
12. **Cast-steel speed limit convention split:** Conventional cast-iron limit is 6000 ft/min (30.5 m/s). For cast steel, Llovido and MD References quote 10,000 ft/min (50.8 m/s) while other reviewers quote 12,000 ft/min (61.0 m/s).
13. **US customary weight equation requires $g = 32.2\ \text{ft/s}^2$:** $W = g\Delta E/(v^2 C_S)$. Forgetting $g$ returns mass in slugs instead of weight in pounds.

## Appendix C. Source index

### 1. Khurmi and Gupta (*A Textbook of Machine Design* Ch. 22)
Printed pages are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 776-778 | Arts. 22.1, 22.2: introduction, $C_S$, steadiness; Table 22.1 | 1 |
| 778-781 | Arts. 22.3, 22.4: turning moment diagrams, $\Delta E$; Figs. 22.1 to 22.4 | 2 |
| 781-782 | Art. 22.5: $C_E$, work per cycle; Table 22.2 | 3 |
| 782-788 | Art. 22.6: energy stored, rim mass; Examples 22.1 to 22.4; Figs. 22.5 to 22.8 | 4 (Ex. 22.2 omitted; same method as 22.1) |
| 788-796 | Art. 22.7: rim stresses; Examples 22.5 to 22.7; Figs. 22.9 to 22.14 | 5 (Ex. 22.6, 22.7 omitted) |
| 797-799 | Example 22.8; Fig. 22.15 | 6 |
| 799-801 | Example 22.9 (punching press) | 7 |
| 801-804 | Arts. 22.8 to 22.10: arms, shaft, hub, key; Figs. 22.16, 22.17 | 8 |
| 804-810 | Examples 22.10, 22.11 | 8 (Ex. 22.11 omitted) |
| 810-812 | Example 22.12 (belt-driven punching press) | 7 |
| 812-815 | Art. 22.11: construction, split flywheels; Table 22.3; Example 22.13; Figs. 22.19 to 22.21 | 9 |
| 815-819 | End-of-chapter exercises and objective questions | not used |

### 2. Philippine board reviewers

| Source | Pages / Section | Content used | Pack section |
|---|---|---|---|
| Llovido, *Machine Design Reviewer* (2012) | Sec. E Flywheels, pp. 20-21 | $C_f$ notation, US rim weight $W = g\Delta E/(C_f v^2)$, 6000/10,000 fpm limits, punching energy, rotational kinematics | 1, 4, 5, 7, App. A, App. B |
| *Machine Design with Machine Shop Practice References* | Lec 15 Flywheels, p. 48 | $W_{\text{arms+hub}} = 0.10 W_{\text{rim}}$, $C_f$ table, punching tonnage rules, non-circular hole $d_{\text{eq}} = P/\pi$, no-FOS punching rule | 1, 4, 5, 7, App. B |

### 3. Figure inventory (all `.webp` in `Images/`)

| File | Section | Origin |
|---|---|---|
| `15.7-00-flywheel-assembly-and-speed-band.webp` | 1 | Generated schematic: flywheel parts and $C_S$ speed band |
| `15.7-01-turning-moment-steam.webp` | 2 | Khurmi Ch. 22, Fig. 22.1 (p. 778) |
| `15.7-02-turning-moment-four-stroke.webp` | 2 | Khurmi Ch. 22, Fig. 22.2 (p. 780) |
| `15.7-03-turning-moment-compound.webp` | 2 | Khurmi Ch. 22, Fig. 22.3 (p. 780) |
| `15.7-04-multicylinder-areas.webp` | 2 | Khurmi Ch. 22, Fig. 22.4 (p. 780) |
| `15.7-04b-ce-engine-comparison.webp` | 3 | Generated chart from Khurmi Table 22.2 (p. 781) |
| `15.7-05-ex221-diagram.webp` | 4 | Khurmi Ch. 22, Fig. 22.5 (p. 783) |
| `15.7-06-four-stroke-ex224.webp` | 4 | Khurmi Ch. 22, Fig. 22.8 (p. 787) |
| `15.7-07-flywheel-rim-section.webp` | 4 | Khurmi Ch. 22, Fig. 22.9 (p. 788) |
| `15.7-08-rim-between-arms.webp` | 5 | Khurmi Ch. 22, Fig. 22.11 (p. 790) |
| `15.7-09-arm-cantilever.webp` | 8 | Khurmi Ch. 22, Fig. 22.16 (p. 802) |
| `15.7-10-elliptical-arm.webp` | 8 | Khurmi Ch. 22, Fig. 22.17 (p. 803) |
| `15.7-11-ex228-diagram.webp` | 6 | Khurmi Ch. 22, Fig. 22.15 (p. 798) |
| `15.7-11b-punching-press-energy-cycle.webp` | 7 | Generated schematic: punching force triangle and press energy cycle |
| `15.7-12-web-and-arm-flywheels.webp` | 9 | Khurmi Ch. 22, Fig. 22.19 (p. 812) |
| `15.7-13-split-flywheel.webp` | 9 | Khurmi Ch. 22, Fig. 22.20 (p. 813) |
| `15.7-14-shrink-links.webp` | 9 | Khurmi Ch. 22, Fig. 22.21 (p. 814) |

[^spin-cs]: Khurmi Table 22.1 prints "0.10 to 0.020" for spinning machinery, a misprint for 0.010 to 0.020 (matching the range for fine-to-coarse thread spinning mills). *(Khurmi Ch. 22, p. 778)*

[^ex223]: In Example 22.3 Khurmi rounds the angular speed to 8.4 rad/s (exact 8.378 rad/s), so it gets $m = 3790\ \text{kg}$ and $A = 0.084\ \text{m}^2$. Using the unrounded speed gives $m = 3807\ \text{kg}$, while the cross-sectional area remains $0.084\ \text{m}^2$. *(Khurmi Ch. 22, p. 786)*

[^ex2210]: In Example 22.10 Khurmi states $N = 240\ \text{rpm}$ in the problem stem but substitutes 250 rpm into the rim speed ($13.1D$) and angular speed ($25.14\ \text{rad/s}$), so it gets $D = 2.04\ \text{m}$, $m = 4995\ \text{kg}$ and $t = 235\ \text{mm}$; the book also misprints hub length as "0.47 mm" instead of 0.47 m. Computing consistently with the stated $N = 240\ \text{rpm}$ gives $D = 2.14\ \text{m}$, $m = 4561\ \text{kg}$, and $t = 217\ \text{mm}$ (rounded to 220 mm), while the shaft, hub diameter, arms, and key remain unchanged. *(Khurmi Ch. 22, pp. 804-807)*
