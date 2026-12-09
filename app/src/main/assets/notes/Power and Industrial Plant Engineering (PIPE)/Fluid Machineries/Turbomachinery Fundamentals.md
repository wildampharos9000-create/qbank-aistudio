---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Machineries
topic: "Pumps"
subtopic:
  - Euler's Turbomachinery Equation
  - Pump affinity laws & specific speed
  - Similarity & Selection
  - Head, power & specific speed
concepts:
  - classification of turbomachines (positive displacement and rotodynamic, absorbing and producing, radial, mixed and axial)
  - velocity triangles, absolute, relative and blade velocity, meridional and whirl components
  - Euler turbomachine equation, Euler head, ideal and actual head
  - slip, slip factor, hydraulic efficiency
  - degree of reaction, impulse and 50 percent reaction
  - dimensional analysis, flow, head and power coefficients, similarity
  - affinity laws for similar machines, model and prototype
  - specific speed of pumps and turbines in SI, US and metric units
  - unit speed, unit discharge and unit power
  - cavitation similarity, suction specific speed, Thoma cavitation number
  - selection of pump and turbine type by specific speed
sources:
  - "Capote and Mandawe, Industrial Plant Engineering Reviewer, Ch. 3 Pumps, pp. III-5 to III-6, III-24 to III-31, III-35 to III-36"
  - "ALCO, PIPE ALCO Book, Hydro-electric Power Plant Nos. 7 and 22, pp. 202 to 203 and 210 to 211"
  - "Standard textbook theory (Cengel and Cimbala, Fluid Mechanics, Ch. 14; Hibbeler, Fluid Mechanics, Ch. 14): cited by chapter only"
status: unread
board-subject: PIPE
tags:
  - turbomachinery
  - euler-equation
  - velocity-triangles
  - degree-of-reaction
  - similarity
  - specific-speed
  - cavitation
semester: 3rd Year - 2nd Semester
needs:
  - "[[Fluid Kinematics, Bernoulli, Energy and Momentum]]"
  - "[[Dimensional Analysis and Similitude]]"
---

# Turbomachinery Fundamentals

> [!abstract] Overview
> - **Section 1:** what a turbomachine is, how it differs from a positive displacement machine, and the three ways the board sorts the family: by the direction of energy transfer, by the path of the flow, and by the fluid.
> - **Sections 2 and 3:** the velocity triangle at inlet and outlet, and the Euler turbomachine equation derived from angular momentum, with its head form, its energy form and the effect of the outlet blade angle (Example 1).
> - **Sections 4 and 5:** slip in a centrifugal impeller (Example 2), and the Euler equation applied to a turbine runner (Example 3).
> - **Section 6:** degree of reaction, and why 0 means impulse and 0.5 means symmetrical blading (Example 4).
> - **Sections 7 to 9:** dimensional analysis, the exact affinity laws for similar machines (Example 5), specific speed of pumps and turbines in SI, US and metric units (Example 6), and unit speed, unit discharge and unit power (Example 7).
> - **Sections 10 and 11:** cavitation as a similarity problem, suction specific speed and the Thoma number (Example 8), and selection of a pump or turbine type from its specific speed (Examples 9 and 10).
> - **Not repeated here:** total dynamic head, water and brake power, the pump curve and NPSH available are in [[Pumps]]; this pack adds the theory behind them and the cases [[Pumps]] does not reach.

**Sources.** Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 3, cited *(Capote & Mandawe IPE, p. III-n)* with the printed page; the ALCO problem-and-solution book, cited *(ALCO, Hydro-electric Plant No. n, p. n)*. Neither book has a section on velocity triangles, the Euler equation or the degree of reaction, so those sections rest on standard textbook theory *(Cengel & Cimbala Ch. 14; Hibbeler Ch. 14)* and are marked *(standard textbook result)*. Every worked number was recomputed from the stated data.

**How to read this pack.** Sections 1 to 6 are theory: they explain **why** a rotor adds or removes energy and where each term of the head comes from. Sections 7 to 11 are the calculation half and carry nearly every numerical board problem on this topic: scale a machine with the affinity laws, compute a specific speed, size a station from a specific speed, scale an NPSH from model to prototype. The three-minute routes are in the Board-Exam Solving Guide.

**Assumed background.** Bernoulli's equation in head form and the continuity equation ([[Fluid Statics, Flow and Pipe Losses]]), the pump heads and power of [[Pumps]], and vector addition. The plant side of the hydraulic turbine is in [[Hydroelectric Power Plants]] and the steam turbine in [[Steam Prime Movers (Nozzles, Turbines and Engines)]].

---

## 1. Classification of turbomachines

> [!info] Turbomachine
> A **turbomachine** (rotodynamic machine) transfers energy between a **rotating blade row** and a **continuously flowing fluid** by the dynamic action of the blades on the fluid: the blades change the fluid's angular momentum, and the change appears as a torque on the shaft. The flow is steady in the mean, there is no closed, moving volume of trapped fluid, and the fluid passes through the machine without being sealed in.
>
> A **positive displacement machine** instead traps a fixed volume of fluid and moves it from the inlet to the outlet by the motion of a piston, gear, vane or screw.
>
> *(Cengel & Cimbala Ch. 14)*

The two families behave differently, and the difference explains most of the board's conceptual questions *(standard textbook result)*:

| Property | Positive displacement | Rotodynamic (turbomachine) |
|---|---|---|
| What the machine fixes | The **flow** per revolution (displacement) | The **head** at a given speed and flow, about $U^2/g$ |
| Flow against rising pressure | Nearly constant; set by speed | Falls steadily as the head demanded rises |
| Discharge valve closed | Pressure rises until something fails; a relief valve is required | Pressure rises only to the shutoff head and stops there |
| Flow | Pulsating (reciprocating) or nearly steady (rotary) | Smooth and continuous |
| Viscous liquids | Handled well | Efficiency falls quickly |
| Typical duty | High pressure, small flow, metering | Large flow, moderate pressure |

The positive displacement machines are treated in [[Positive Displacement Pumps]] and, for gases, in [[Compressors]] and [[Air Compressors]]. This pack and the packs it feeds deal with the rotodynamic family.

### 1.1 By the direction of energy transfer

> [!tip] Quick fact
> - **Absorbing machines** add energy to the fluid: pumps (liquids), fans and blowers (gases at small pressure ratio), compressors (gases at large pressure ratio).
> - **Producing machines** extract energy from the fluid: hydraulic, steam, gas and wind turbines.
> - The same blade row can often run either way. The Euler equation of Section 3 holds for both with the sign reversed.

### 1.2 By the path of the flow

The flow through the rotor has a component along the axis and a component in the plane of rotation. The path is described in the **meridional plane**, the plane that contains the axis.

![[5.1-02-flow-paths.png|680]]
*Meridional section of the three rotor types. Radial flow changes the radius a great deal; axial flow keeps it nearly constant. (standard textbook result)*

| Flow path | Radius change $r_1 \to r_2$ | Head per stage | Flow per size | Examples |
|---|---|---|---|---|
| **Radial** (centrifugal) | $r_2 \gg r_1$ | High | Small | Centrifugal pump, centrifugal fan and compressor, Pelton wheel (tangential jet) |
| **Mixed** (diagonal) | $r_2 > r_1$, moderate | Medium | Medium | Mixed-flow pump, Francis turbine |
| **Axial** | $r_2 \approx r_1$ | Low | Large | Propeller and axial pumps, axial fans, Kaplan turbine, axial compressor |

The reason is in the Euler equation: the head depends on $U_2V_{u2}-U_1V_{u1}$, and in a radial machine $U_2 = \omega r_2$ is much larger than $U_1$. In an axial machine $U_1 = U_2$, so the head comes only from the change in whirl velocity, which is why an axial stage develops a small head and passes a large flow *(Cengel & Cimbala Ch. 14)*.

### 1.3 By the fluid

A **liquid** (pumps, hydraulic turbines) and a gas at a small pressure change (fans) can be treated as **incompressible**: the head $H$ in metres of the fluid is the working variable, and the density drops out of the Euler equation. For **compressors, steam turbines and gas turbines** the density changes along the flow, and the Euler work $w = U_2V_{u2}-U_1V_{u1}$ is set equal to the change of **stagnation enthalpy** instead of $gH$; the machine is then analysed with the thermodynamics of [[Gas Power Cycles]] and [[Steam Prime Movers (Nozzles, Turbines and Engines)]].

> [!note] Where each machine is treated
> Pumps: [[Pumps]]. Fans: [[Fans and Blowers]]. Positive displacement pumps: [[Positive Displacement Pumps]]. Hydraulic turbines: [[Hydraulic Turbines]] and [[Hydroelectric Power Plants]]. Compressors: [[Compressors]] and [[Air Compressors]]. Steam turbines: [[Steam Prime Movers (Nozzles, Turbines and Engines)]]. Gas turbines: [[Gas Turbine Power Plants]].

![[5.1-01-classification.png|700]]
*Classification of fluid machines: displacement or dynamic action, direction of energy transfer, and path of the flow. (standard textbook result)*

---

## 2. Velocity triangles

A blade moves with the rotor, so the fluid is seen differently by a stationary observer and by an observer riding on the blade. Three velocities describe every station of the flow, and they always close into a triangle.

> [!info] The three velocities
> - **Absolute velocity $V$:** the fluid velocity relative to the casing (the ground).
> - **Blade velocity $U$:** the velocity of the rotor at that radius, $U = \omega r = \pi D N/60$, tangential, with $N$ in rpm.
> - **Relative velocity $W$:** the fluid velocity relative to the blade. A fluid following the blade has $W$ **tangent to the blade surface**.
>
> $$\vec V = \vec W + \vec U$$
>
> Each is resolved into a **meridional** component $V_m$ (axial in an axial machine, radial in a radial one; it carries the flow rate) and a **whirl** (tangential) component $V_u$ (it carries the angular momentum).
>
> *(Cengel & Cimbala Ch. 14; Hibbeler Ch. 14)*

![[5.1-03-velocity-triangles.png|700]]
*Inlet and outlet velocity triangles of a pump impeller. The meridional component $V_m$ is perpendicular to $U$; the whirl component $V_u$ is the projection of $V$ on $U$. (standard textbook result)*

Reading the triangle gives the working relations (stations 1 and 2 are written alike):

$$V_u = V\cos\alpha \qquad V_m = V\sin\alpha = W\sin\beta \qquad V_u = U - V_m\cot\beta$$

$$W^2 = V^2 + U^2 - 2UV_u \qquad V^2 = V_m^2 + V_u^2 \qquad W^2 = V_m^2 + (U - V_u)^2$$

The flow rate fixes the meridional velocity through the flow area at that station:

$$Q = \pi D\,b\,V_m \ \ \text{(radial machine, } b = \text{blade width)} \qquad Q = \frac{\pi}{4}(D_{\text{tip}}^2 - D_{\text{hub}}^2)\,V_m \ \ \text{(axial machine)}$$

Blade thickness blocks a few percent of the area; the textbook idealization ignores it. The inlet whirl $V_{u1}$ is zero when the fluid enters **without swirl** (a pump drawing straight from a suction pipe; a turbine with the whirl removed). Guide vanes ahead of the rotor, as in a turbine's guide vanes or the inlet guide vanes of a fan, set a non-zero $V_{u1}$ *(Cengel & Cimbala Ch. 14)*.

> [!warning] Convention flag: where the angle is measured from
> Pump and steam-turbine texts measure the angles $\alpha$ and $\beta$ from the **tangent** (the direction of $U$), as in the figure. Gas-turbine, axial-compressor and many fluid-mechanics texts measure them from the **axial (meridional) direction**, so their angle is the complement, $90^\circ$ minus the tangent angle. The formulas change from $V_u = V\cos\alpha$ to $V_u = V\sin\alpha$. Read the angle's definition in the problem before using a formula. This pack measures angles from the tangent.[^angles]

> [!tip] Quick fact
> - $V_m$ sets the **flow rate**; $V_u$ sets the **work**. Increasing $V_u$ at the outlet raises the head; increasing $V_m$ raises the flow but not directly the head.
> - A fluid that follows the blades leaves with $W_2$ at the **blade angle** $\beta_2$ (in the ideal case of infinitely many thin blades).
> - $\beta_2 < 90^\circ$ is a **backward-curved** blade, $\beta_2 = 90^\circ$ **radial**, $\beta_2 > 90^\circ$ **forward-curved**, with $\beta_2$ measured from the tangent opposite to $U$.

---

## 3. The Euler turbomachine equation

### 3.1 Derivation from angular momentum

Take a control volume that surrounds the rotor, with a steady flow $\dot m = \rho Q$ entering at radius $r_1$ and leaving at $r_2$. The torque the blades exert on the fluid equals the rate at which the fluid's **angular momentum** increases. The moment of momentum of the fluid about the axis is $r V_u$ per unit mass, so *(Cengel & Cimbala Ch. 14)*

$$T = \dot m\,(r_2V_{u2} - r_1V_{u1})$$

The power transferred is $T\omega$, and $\omega r = U$:

$$\boxed{\;P = \dot m\,(U_2V_{u2} - U_1V_{u1})\;} \qquad\text{so the work per unit mass is}\qquad w = U_2V_{u2} - U_1V_{u1}$$

Dividing by $g$ gives the **Euler head**, the head the blades impart to the fluid with no loss:

$$\boxed{\;H_e = \frac{U_2V_{u2} - U_1V_{u1}}{g}\;}$$

Three things follow from the form of this equation.

1. **Only the end states matter.** The inside shape of the rotor does not appear; the head depends on the velocity triangles at inlet and outlet alone.
2. **The fluid does not matter.** $H_e$ is the same for water, oil or air at the same triangles. The pressure rise is $\rho g H_e$, so a given impeller develops a thousand times more pressure in water than in air.
3. **Sign.** For a pump or fan the fluid gains angular momentum, $H_e > 0$ as written. For a turbine the fluid loses it, and the head is taken from the fluid as $H_e = (U_1V_{u1}-U_2V_{u2})/g$ (Section 5).

> [!note] Assumptions of the equation
> Steady flow; the flow at each radius is uniform around the circumference (as if the blades were infinitely many and thin); no friction or leakage is included. Real machines depart from the last two assumptions, and the corrections are the slip of Section 4 and the hydraulic efficiency of Section 3.4. *(Cengel & Cimbala Ch. 14)*

### 3.2 The energy form: where the head comes from

Substituting $W^2 = V^2 + U^2 - 2UV_u$ at each station gives $UV_u = \tfrac12(V^2 + U^2 - W^2)$, and the Euler head becomes

$$gH_e = \underbrace{\frac{V_2^2 - V_1^2}{2}}_{\text{gain of kinetic energy}} + \underbrace{\frac{U_2^2 - U_1^2}{2}}_{\text{centrifugal effect}} + \underbrace{\frac{W_1^2 - W_2^2}{2}}_{\text{diffusion in the blade passage}}$$

The first term is the **dynamic head** (absolute velocity) the fluid gains; the second and third together are the **static head** the rotor produces. The second term acts only when the radius changes; it is the pressure rise that a rotating fluid column would have even with no flow. The third acts when the blade passage widens, so $W$ falls and the pressure rises, as in a diffuser. In the volute or diffuser behind the impeller the dynamic term is partly converted to pressure.

> [!tip] Quick fact
> - **Euler head:** $H_e = (U_2V_{u2}-U_1V_{u1})/g$; with no inlet whirl, $H_e = U_2V_{u2}/g$.
> - **Euler power:** $P = \rho g Q H_e$, equivalently torque times $\omega$, with torque $T = \rho Q(r_2V_{u2}-r_1V_{u1})$.
> - The head depends on the **triangles**, not on the fluid; the **pressure** depends on the fluid, $\Delta p = \rho g H$.

### 3.3 Effect of the outlet blade angle

With no inlet whirl and $V_{u2} = U_2 - V_{m2}\cot\beta_2$, and with $V_{m2} = Q/(\pi D_2 b_2)$, the Euler head becomes a **straight line in the flow**:

$$H_e = \frac{U_2^2}{g} - \frac{U_2\cot\beta_2}{g\,\pi D_2 b_2}\,Q$$

![[5.1-04-euler-head-vs-flow.png|600]]
*Euler head against flow for the impeller of Example 1 at three outlet blade angles. All start from the same value $U_2^2/g$ at zero flow; the backward blade falls with flow, the radial blade is flat, the forward blade rises. (standard textbook result)*

| Outlet blade | $\beta_2$ | Head against flow | Kinetic part of the head | Use |
|---|---|---|---|---|
| **Backward-curved** | below $90^\circ$, usually $20^\circ$ to $30^\circ$ in pumps | Falls as $Q$ rises (stable) | Low, so the diffuser has little to recover | Standard in pumps, and in high-efficiency fans |
| **Radial** | $90^\circ$ | Flat | Medium | Some fans, high-speed compressors |
| **Forward-curved** | above $90^\circ$ | Rises as $Q$ rises (unstable) | High, hard to convert into pressure | Low-pressure, low-cost fans |

*(standard textbook result; see [[Fans and Blowers]] for the fan blade types)*

The same $U_2$ gives the **same shutoff Euler head** for all three; the forward blade gives the largest head at the design flow but passes a large share of it as velocity, which the casing must convert to pressure with losses. That is why pumps use backward blades and why the board states that the efficiency of forward-curved fans is lower than that of backward-curved fans.

### 3.4 From the Euler head to the actual head

The head a pump actually delivers is smaller than $H_e$:

$$H = \eta_h H_e \qquad \eta_h = \frac{H}{H_e} \quad\text{(hydraulic efficiency)}$$

where $H$ is the total dynamic head of [[Pumps]] and $\eta_h$ collects friction and shock losses in the passages and the casing. For a turbine the relation is inverted: the net head $H$ at the turbine supplies $H_e = \eta_h H$ to the runner (Section 5). The power chain of [[Pumps]], $P_{\text{input}} \to P_{\text{brake}} \to P_{\text{water}}$, then follows with $P_{\text{water}} = \rho g Q H$.

> [!example] Worked Example 1. Euler head and triangles of a radial pump (standard textbook illustration)
> A single-stage centrifugal pump runs at 1450 rpm and delivers water ($\rho = 998.2\ \text{kg/m}^3$) at $Q = 0.060\ \text{m}^3/\text{s}$. The impeller has $D_1 = 0.16$ m, $b_1 = 40$ mm, $D_2 = 0.32$ m, $b_2 = 25$ mm and an outlet blade angle $\beta_2 = 25^\circ$ (backward). The water enters without whirl. Neglect blade thickness. Find (a) the blade speeds, meridional velocities and the inlet blade angle; (b) the outlet triangle; (c) the Euler head and power; (d) the shares of the head from the velocity, centrifugal and diffusion terms and the degree of reaction (Section 6); (e) the delivered head if $\eta_h = 0.85$.
>
> **Basis.** Ideal flow with infinitely many blades (no slip, Section 4); radial inlet, $V_{u1} = 0$; $g = 9.81\ \text{m/s}^2$.
>
> **(a) Inlet**
>
> $U_1 = \dfrac{\pi D_1N}{60} = \dfrac{\pi(0.16)(1450)}{60} = 12.15\ \text{m/s}$
>
> $V_{m1} = \dfrac{Q}{\pi D_1 b_1} = \dfrac{0.060}{\pi(0.16)(0.040)} = 2.984\ \text{m/s}$
>
> $\beta_1 = \tan^{-1}\dfrac{V_{m1}}{U_1} = \tan^{-1}\dfrac{2.984}{12.15} = 13.8^\circ$
>
> **(b) Outlet**
>
> $U_2 = \dfrac{\pi(0.32)(1450)}{60} = 24.29\ \text{m/s}$
>
> $V_{m2} = \dfrac{0.060}{\pi(0.32)(0.025)} = 2.387\ \text{m/s}$
>
> $V_{u2} = U_2 - \dfrac{V_{m2}}{\tan\beta_2} = 24.29 - \dfrac{2.387}{\tan 25^\circ} = 24.29 - 5.12 = 19.18\ \text{m/s}$
>
> $V_2 = \sqrt{V_{m2}^2 + V_{u2}^2} = 19.32\ \text{m/s}, \qquad \alpha_2 = \tan^{-1}\dfrac{2.387}{19.18} = 7.1^\circ$
>
> **(c) Euler head and power**
>
> $H_e = \dfrac{U_2V_{u2}}{g} = \dfrac{(24.29)(19.18)}{9.81} = 47.49\ \text{m}$
>
> $P = \rho g Q H_e = (998.2)(9.81)(0.060)(47.49) = 27.9\ \text{kW}$
>
> Check by torque: $T = \rho Q r_2V_{u2} = (998.2)(0.060)(0.16)(19.18) = 183.8\ \text{N}\cdot\text{m}$, and $T\omega = (183.8)(151.8) = 27.9\ \text{kW}$.
>
> **(d) Energy terms** with $V_1 = V_{m1}$ (no whirl at inlet) and $W_1 = \sqrt{V_{m1}^2+U_1^2} = 12.51$ m/s, $W_2 = \sqrt{V_{m2}^2 + (U_2-V_{u2})^2} = 5.65$ m/s:
>
> | Term | Expression | Head (m) |
> |---|---|---|
> | Kinetic (dynamic) | $(V_2^2 - V_1^2)/2g$ | 18.58 |
> | Centrifugal | $(U_2^2 - U_1^2)/2g$ | 22.56 |
> | Diffusion | $(W_1^2 - W_2^2)/2g$ | 6.35 |
> | **Sum** | | **47.49** |
>
> The static (rotor) head is $22.56 + 6.35 = 28.91$ m, so the degree of reaction is $R = 28.91/47.49 = 0.61$.
>
> **(e) Delivered head**
>
> $H = \eta_h H_e = (0.85)(47.49) = 40.37\ \text{m}$
>
> > [!success] Answer
> > $U_1 = 12.15$ m/s, $U_2 = 24.29$ m/s; $\beta_1 = 13.8^\circ$; $V_{u2} = 19.18$ m/s, $\alpha_2 = 7.1^\circ$; $H_e = 47.49$ m, $P = 27.9$ kW; $R = 0.61$; $H = 40.37$ m.
>
> Over a third of the Euler head, 39 %, leaves the impeller as velocity head, and the volute or diffuser must convert it. For a radial blade ($\beta_2 = 90^\circ$) at the same flow, $V_{u2} = U_2$ and $H_e = 60.2$ m, but the velocity share rises and $R$ falls to 0.50. The board's tip-speed rule of [[Pumps]], $U_2 = \sqrt{2gH}$, corresponds to a head coefficient $gH/U_2^2 = 0.5$; this pump has $gH/U_2^2 = 0.67$, so the rule gives an estimate of the diameter and holds only approximately.

> [!tip] Quick fact
> - **Euler head of a radial pump** with $V_{u1}=0$: $H_e = U_2(U_2 - V_{m2}\cot\beta_2)/g$.
> - **Euler head is not delivered head.** $H = \eta_hH_e$, and slip lowers $H_e$ itself (Section 4).
> - A **centrifugal pump's ideal shutoff head** is $U_2^2/g$ for any blade angle, because $V_{m2} = 0$ and $V_{u2} = U_2$.

---

## 4. Slip in a centrifugal impeller

The Euler head of Section 3 assumes the fluid leaves every blade passage exactly along the blade, which would need infinitely many blades. A real impeller has a finite number $Z$, and the flow in each passage is not uniform: pressure is higher on the leading face of a blade than on the trailing face, and a **relative eddy** turns in the passage opposite to the rotation of the impeller. The fluid then leaves at a relative angle larger than the blade angle $\beta_2$, with a **smaller whirl component** than the ideal. *(standard textbook result)*

> [!info] Slip and slip factor
> **Slip** is the departure of the actual outlet whirl velocity $V_{u2}'$ from the ideal value $V_{u2\infty}$ of an impeller with infinitely many blades:
>
> $$\Delta V_u = V_{u2\infty} - V_{u2}' \qquad\qquad \sigma = \frac{V_{u2}'}{V_{u2\infty}}$$
>
> The **slip factor** $\sigma$ is below 1 and rises toward 1 as the number of blades increases. The Euler head with slip is $H_e' = \sigma H_{e\infty} = U_2V_{u2}'/g$ (no inlet whirl).
>
> *(standard textbook result; Cengel & Cimbala Ch. 14)*

Two correlations are in common use for the slip factor of a radial-flow impeller with $Z$ blades and outlet blade angle $\beta_2$ measured from the tangent *(standard textbook result)*:

$$\text{Stodola:}\quad \Delta V_u = \frac{\pi U_2\sin\beta_2}{Z} \qquad\qquad \text{Wiesner:}\quad \sigma = 1 - \frac{\sqrt{\sin\beta_2}}{Z^{0.7}}$$

Wiesner's expression holds while $D_1/D_2 < \exp(-8.16\sin\beta_2/Z)$; beyond that limit the slip is larger and a correction factor applies. The two correlations differ by a few percent of the head in ordinary pumps, and a problem that needs slip states which one to use or gives $\sigma$ directly.

![[5.1-05-slip-outlet-triangle.png|640]]
*Outlet triangle of the impeller of Example 1 with eight blades: the actual whirl velocity is shorter than the ideal by the slip velocity. $V_m$ is drawn three times its scale for visibility. (standard textbook result)*

> [!example] Worked Example 2. Slip in the impeller of Example 1 (standard textbook illustration)
> The impeller of Example 1 has $Z = 8$ blades. Find the slip factor by Wiesner's correlation, the outlet whirl velocity, the Euler head with slip and the delivered head for $\eta_h = 0.85$. Compare with Stodola's correlation.
>
> **Basis.** $\beta_2 = 25^\circ$, $U_2 = 24.29$ m/s, $V_{m2} = 2.387$ m/s, $V_{u2\infty} = 19.18$ m/s, $D_1/D_2 = 0.5$.
>
> **Validity of Wiesner:** $\exp(-8.16\sin 25^\circ/8) = \exp(-0.431) = 0.650 > D_1/D_2 = 0.50$, so the correlation applies.
>
> **Slip factor (Wiesner)**
>
> $\sigma = 1 - \dfrac{\sqrt{\sin 25^\circ}}{8^{0.7}} = 1 - \dfrac{0.6501}{4.287} = 0.848$
>
> **Outlet whirl and head**
>
> $V_{u2}' = \sigma V_{u2\infty} = (0.848)(19.18) = 16.27\ \text{m/s}$
>
> $H_e' = \dfrac{U_2V_{u2}'}{g} = \dfrac{(24.29)(16.27)}{9.81} = 40.29\ \text{m}$
>
> $H = \eta_h H_e' = (0.85)(40.29) = 34.24\ \text{m}$
>
> The outlet triangle becomes $V_2 = \sqrt{2.387^2 + 16.27^2} = 16.44$ m/s at $\alpha_2 = \tan^{-1}(2.387/16.27) = 8.3^\circ$.
>
> **Stodola for comparison**
>
> $\Delta V_u = \dfrac{\pi(24.29)\sin 25^\circ}{8} = 4.03\ \text{m/s}$, so $V_{u2}' = 19.18 - 4.03 = 15.14$ m/s, $\sigma = 0.790$, $H_e' = 37.50$ m.
>
> > [!success] Answer
> > $\sigma = 0.848$ (Wiesner); $V_{u2}' = 16.27$ m/s; $H_e' = 40.29$ m; $H = 34.24$ m. Stodola gives $\sigma = 0.790$ and $H_e' = 37.50$ m.
>
> Slip took 7.2 m, 15 %, off the 47.49 m of Example 1, and the hydraulic losses took a further 6.0 m. The pump's delivered head is 72 % of the ideal Euler head.

> [!warning] Three meanings of "slip" and two of "slip factor"
> 1. **Impeller slip** (this section): the deviation of the flow from the blade direction, a hydraulic effect in a centrifugal machine.
> 2. **Slip of a reciprocating or rotary pump:** the volumetric loss, the difference between displacement and actual discharge ([[Positive Displacement Pumps]]). A different quantity.
> 3. **Slip factor definition.** Pump texts use $\sigma = V_{u2}'/V_{u2\infty}$ (above). Compressor texts commonly use $\sigma = V_{u2}'/U_2$, which for the impeller above is $16.27/24.29 = 0.67$. [[Compressors]] measures the blade angle from the **radial** direction and so writes Wiesner's expression with $\cos\beta_2'$ in place of $\sin\beta_2$; it is the same relation. Check the definition and the angle convention before substituting. [^slipfactor]

---

## 5. The Euler equation for a turbine runner

In a turbine the fluid gives up angular momentum to the runner. The signs of Section 3 reverse and the head extracted is *(Cengel & Cimbala Ch. 14; Hibbeler Ch. 14)*

$$H_e = \frac{U_1V_{u1} - U_2V_{u2}}{g} \qquad \eta_h = \frac{H_e}{H}$$

where $H$ is the net head at the turbine and $\eta_h$ is the **hydraulic efficiency** of the runner, the fraction of the net head converted to blade work ([[Hydroelectric Power Plants]], Section 7.4). The design aim is to make the discharge leave **without whirl**, $V_{u2} = 0$, so that no angular momentum is carried away and the exit kinetic energy is the only loss left in the runner. Then

$$\eta_h H = \frac{U_1V_{u1}}{g}, \qquad V_{u1} = \frac{\eta_h g H}{U_1}$$

The whirl at inlet is set by the **guide vanes** (wicket gates) of a Francis or Kaplan turbine, which direct the water at the angle $\alpha_1$ onto the runner. In a **Pelton wheel** the jet strikes the buckets tangentially at $U_1 = U_2 = U$; the Euler equation reduces to $H_e = U(V_{u1}-V_{u2})/g$, and the design speed ratio of about 0.5 follows from it. [[Hydraulic Turbines]], Section 3, applies the equation to the Pelton, Francis and Kaplan runners.

![[5.1-06-francis-runner-triangles.png|700]]
*Velocity triangles of the Francis runner in Example 3: the relative velocity $W_1$ is nearly radial at inlet, and the discharge leaves axially with no whirl. (standard textbook result)*

> [!example] Worked Example 3. Inlet triangle of a Francis runner (standard textbook illustration)
> A Francis runner turns at 450 rpm under a net head $H = 60$ m and passes $Q = 4.5\ \text{m}^3/\text{s}$. The inlet diameter is $D_1 = 1.00$ m and the inlet width is $B_1 = 0.25$ m. The hydraulic efficiency is 0.92, the overall efficiency is 0.89, and the discharge leaves without whirl, into a draft tube of 0.75 m inlet diameter. Find the inlet triangle, the guide vane angle, the torque and the shaft power.
>
> **Basis.** $\rho = 998.2\ \text{kg/m}^3$; $V_{u2} = 0$; blade thickness neglected.
>
> **Inlet velocities**
>
> $U_1 = \dfrac{\pi(1.00)(450)}{60} = 23.56\ \text{m/s}$
>
> $V_{m1} = \dfrac{Q}{\pi D_1B_1} = \dfrac{4.5}{\pi(1.00)(0.25)} = 5.73\ \text{m/s}$
>
> $V_{u1} = \dfrac{\eta_hgH}{U_1} = \dfrac{(0.92)(9.81)(60)}{23.56} = 22.98\ \text{m/s}$
>
> **Angles**
>
> Guide vane (flow) angle: $\alpha_1 = \tan^{-1}\dfrac{V_{m1}}{V_{u1}} = \tan^{-1}\dfrac{5.73}{22.98} = 14.0^\circ$, with $V_1 = 23.69$ m/s.
>
> Relative flow: $V_{u1} - U_1 = -0.58$ m/s, so $W_1 = 5.76$ m/s points slightly **backward** and the blade angle measured from the tangent opposite to $U$ is $\beta_1 = 180^\circ - \tan^{-1}(5.73/0.58) = 95.8^\circ$.
>
> **Power and torque**
>
> $H_e = \eta_hH = (0.92)(60) = 55.2\ \text{m}$
>
> $P_{\text{blade}} = \rho gQH_e = (998.2)(9.81)(4.5)(55.2)\times10^{-3} = 2432\ \text{kW}$
>
> $T = \rho Q r_1V_{u1} = (998.2)(4.5)(0.50)(22.98) = 51.6\ \text{kN}\cdot\text{m}$, and $T\omega = (51.6)(47.12) = 2432\ \text{kW}$
>
> $P_{\text{shaft}} = \eta_o\rho gQH = (0.89)(998.2)(9.81)(4.5)(60)\times10^{-3} = 2353\ \text{kW}$
>
> **Exit loss and reaction.** The draft tube inlet velocity is $V_{m2} = 4.5/(\pi\,0.75^2/4) = 10.19$ m/s, a velocity head of $10.19^2/2g = 5.29$ m, 8.8 % of the head. The degree of reaction is $R = 1 - (V_1^2 - V_2^2)/(2gH_e) = 1 - (561.2 - 103.8)/(1083.0) = 0.58$ (Section 6).
>
> > [!success] Answer
> > $U_1 = 23.56$, $V_{m1} = 5.73$, $V_{u1} = 22.98$ m/s; $\alpha_1 = 14.0^\circ$, $\beta_1 = 95.8^\circ$; $H_e = 55.2$ m; $T = 51.6$ kN$\cdot$m; blade power 2432 kW, shaft power 2353 kW; $R = 0.58$.
>
> The mechanical efficiency is $\eta_m = \eta_o/\eta_h = 0.89/0.92 = 0.967$ with negligible leakage, which the shaft power above already contains. The velocity ratio $U_1/\sqrt{2gH} = 0.69$ is typical of a Francis runner, in contrast with 0.45 to 0.5 for a Pelton wheel.

> [!tip] Quick fact
> - **Turbine Euler head:** $H_e = (U_1V_{u1}-U_2V_{u2})/g = \eta_hH$.
> - **Design condition:** $V_{u2}=0$ at the best-efficiency point; at part load the discharge carries whirl and the efficiency falls.
> - **Hydraulic efficiency** is net head used by the runner over net head available: $\eta_h = H_e/H$ ([[Hydroelectric Power Plants]]).

---

## 6. Degree of reaction

> [!info] Degree of reaction
> The **degree of reaction** $R$ is the fraction of the energy transfer in the rotor that appears as a change of **static** pressure (static head) in the rotor, the remainder being a change of kinetic energy.
>
> $$R = \frac{\text{static head change in the rotor}}{H_e} = \frac{(U_2^2 - U_1^2) + (W_1^2 - W_2^2)}{2gH_e} \quad\text{(pump)}$$
>
> From Section 3.2 this is the same as $R = 1 - (V_2^2 - V_1^2)/(2gH_e)$ for an absorbing machine and $R = 1 - (V_1^2 - V_2^2)/(2gH_e)$ for a turbine.
>
> In a compressible stage $R$ is the ratio of the enthalpy change in the moving blades to that of the whole stage, the form used for steam turbines in [[Steam Prime Movers (Nozzles, Turbines and Engines)]]: $R = \Delta h_{\text{moving}}/(\Delta h_{\text{moving}} + \Delta h_{\text{fixed}})$.
>
> *(Cengel & Cimbala Ch. 14; Hibbeler Ch. 14)*

For an **axial stage** the blade speed and meridional velocity are the same at inlet and outlet, $U_1=U_2=U$ and $V_{m1}=V_{m2}$, and the general expression reduces to a function of the whirl velocities alone. Take $V_{u}$ positive in the direction of $U$ at both stations. The work is $w = U(V_{u1}-V_{u2})$ and the static enthalpy change in the rotor is $(W_2^2 - W_1^2)/2$, so

$$R = \frac{(W_2^2 - W_1^2)/2}{U(V_{u1} - V_{u2})} = 1 - \frac{V_{u1} + V_{u2}}{2U}$$

> [!warning] Sign convention of $V_{u2}$
> The result $R = 1 - (V_{u1}+V_{u2})/(2U)$ takes both whirl components positive in the direction of $U$. Texts that take $V_{u2}$ positive when it points **opposite** to $U$ write $R = 1 - (V_{u1}-V_{u2})/(2U)$. The two are the same physics; use the one that matches the text's triangle.

The three cases that the board names:

| Case | $R$ | Condition | Consequence | Examples |
|---|---|---|---|---|
| **Impulse** | 0 | $V_{u1}+V_{u2}=2U$; the pressure is the same across the rotor and $W_1=W_2$ (no friction) | All the head change happens in the nozzle or guide vane; the rotor only turns the jet; high absolute velocities | Pelton wheel, de Laval, Curtis wheels |
| **50 % reaction** | 0.5 | $V_{u1}+V_{u2}=U$; **symmetrical blading**: moving and fixed blades are mirror images, $V_1=W_2$ and $V_2=W_1$ | The static change is shared equally between fixed and moving rows; lower velocities | Parsons turbine; axial compressor and fan stages |
| **Reaction, general** | between 0 and 1 | Static change shared unequally | The runner works as a nozzle for part of the change | Francis and Kaplan runners |

![[5.1-07-reaction-stage-triangles.png|660]]
*Velocity triangles of the axial stages of Example 4: the impulse stage has equal relative velocities $W_1=W_2$; the symmetrical stage has $V_1=W_2$ and $V_2=W_1$. (standard textbook result)*

> [!example] Worked Example 4. Impulse and 50 % reaction stages with the same blade speed (standard textbook illustration)
> An axial stage has blade speed $U = 120$ m/s and meridional velocity $V_m = 60$ m/s. (a) It is a 50 % reaction stage with $\alpha_1 = 30^\circ$. (b) It is an impulse stage with inlet whirl $V_{u1} = 170$ m/s. Find the outlet whirl, the work, the velocities and the degree of reaction by definition and by the formula.
>
> **Basis.** Frictionless blading; $V_u$ positive along $U$; the stage repeats, so the absolute velocity leaving the moving blade is the one entering the next fixed row.
>
> **(a) 50 % reaction**
>
> $V_{u1} = \dfrac{V_m}{\tan\alpha_1} = \dfrac{60}{\tan30^\circ} = 103.9\ \text{m/s}$; $\quad V_{u2} = U - V_{u1} = 16.1\ \text{m/s}$ (symmetrical stage, $V_{u1}+V_{u2}=U$)
>
> $V_1 = \sqrt{60^2+103.9^2} = 120.0$, $\ V_2 = \sqrt{60^2+16.1^2} = 62.1$, $\ W_1 = \sqrt{60^2+16.1^2} = 62.1$, $\ W_2 = \sqrt{60^2+103.9^2} = 120.0\ \text{m/s}$
>
> $w = U(V_{u1}-V_{u2}) = 120(103.9-16.1) = 10{,}540\ \text{J/kg} = 10.54\ \text{kJ/kg}$
>
> Rotor: $(W_2^2-W_1^2)/2 = (14{,}400 - 3{,}859)/2 = 5.27\ \text{kJ/kg}$; fixed row: $(V_1^2-V_2^2)/2 = 5.27\ \text{kJ/kg}$
>
> $R = \dfrac{5.27}{10.54} = 0.50 = 1 - \dfrac{103.9+16.1}{240}$
>
> **(b) Impulse**
>
> $V_{u2} = 2U - V_{u1} = 240 - 170 = 70\ \text{m/s}$ so that $R = 1 - (170+70)/240 = 0$
>
> $V_1 = \sqrt{60^2+170^2} = 180.3$, $\ V_2 = \sqrt{60^2+70^2} = 92.2$, $\ W_1 = \sqrt{60^2+50^2} = 78.1$, $\ W_2 = \sqrt{60^2+50^2} = 78.1\ \text{m/s}$ (equal, as an impulse rotor requires)
>
> $w = 120(170 - 70) = 12.0\ \text{kJ/kg}$; rotor static change $(78.1^2-78.1^2)/2 = 0$; the nozzle takes $(180.3^2 - 92.2^2)/2 = 12.0\ \text{kJ/kg}$
>
> $\alpha_1 = \tan^{-1}(60/170) = 19.4^\circ$
>
> > [!success] Answer
> > (a) $V_{u2} = 16.1$ m/s, $w = 10.54$ kJ/kg, $R = 0.50$, $V_1 = W_2 = 120$ m/s, $V_2 = W_1 = 62.1$ m/s. (b) $V_{u2} = 70$ m/s, $w = 12.0$ kJ/kg, $R = 0$, $W_1 = W_2 = 78.1$ m/s.
>
> For the same blade speed the impulse stage needs an absolute inlet velocity of 180 m/s, the 50 % reaction stage only 120 m/s. This is why reaction machines run at lower velocities and use more stages ([[Steam Prime Movers (Nozzles, Turbines and Engines)]], Section 3.2).

> [!tip] Quick fact
> - **Impulse:** $R=0$, constant pressure across the moving blades, $W_1=W_2$. **Symmetrical blading** means $R=0.5$.
> - The Pelton wheel is the hydraulic impulse turbine: the jet is at atmospheric pressure throughout the bucket. Francis and Kaplan turbines are reaction turbines: the pressure falls through the runner ([[Hydroelectric Power Plants]], Section 5.1).
> - A centrifugal pump impeller is a reaction rotor: the example of Section 3 has $R = 0.61$, the static head rise being produced in the impeller and the rest in the volute.

---

## 7. Dimensional analysis, similarity and the affinity laws

### 7.1 The dimensionless groups

The performance of a rotodynamic machine depends on the diameter $D$, the angular speed $\omega$, the flow $Q$, the fluid density $\rho$ and viscosity $\mu$, and the surface roughness. The head enters as the **specific energy** $gH$ and the shaft power as $P$. Dimensional analysis reduces these variables to a small set of dimensionless groups *(Cengel & Cimbala Ch. 14)*:

$$\phi = \frac{Q}{\omega D^3}\ \text{(flow coefficient)} \qquad \psi = \frac{gH}{\omega^2D^2}\ \text{(head coefficient)} \qquad \lambda = \frac{P}{\rho\omega^3D^5}\ \text{(power coefficient)}$$

$$\eta = \frac{\rho gQH}{P} = \frac{\psi\,\phi}{\lambda} \qquad\quad \text{Re} = \frac{\rho\omega D^2}{\mu}$$

with $\omega$ in rad/s. When the machine is read in rpm the factor $2\pi/60$ is common to both sides of any ratio and cancels, so the board writes the same relations with $N$ in rpm.

> [!info] Similarity of turbomachines
> Two machines are **similar** when they have
> - **geometric similarity:** the same shape at a different scale (every length in a fixed ratio, including blade angles, number of blades and relative roughness);
> - **kinematic similarity:** corresponding velocity triangles are similar, so the flow coefficient $\phi$ is the same;
> - **dynamic similarity:** the forces scale alike, which for the head and power means equal $\psi$ and $\lambda$ at equal $\phi$.
>
> Points of two machines with the same $\phi$ are **homologous points**. At homologous points $\psi$, $\lambda$ and $\eta$ are equal, to the extent that the Reynolds number has no effect.
>
> *(Cengel & Cimbala Ch. 14)*

The dimensionless curve $\psi(\phi)$ of one machine is the performance curve of **every** similar machine at every speed and size, as in the figure. The effect of the Reynolds number on the head and power is small for the turbulent flows of ordinary pumps and fans, and the efficiency is the first quantity to show it (Section 7.4).

![[5.1-08-dimensionless-curve.png|680]]
*A pump curve measured at three speeds (left) falls onto one $\psi$-$\phi$ curve (right). The base curve is the pump of Example 5. (standard textbook result)*

### 7.2 The affinity laws in exact form

Holding $\phi$, $\psi$ and $\lambda$ equal between machine 1 and machine 2 gives the relations that [[Pumps]] writes for speed and for impeller trimming, in their general form *(Cengel & Cimbala Ch. 14; Capote & Mandawe IPE, p. III-6)*:

$$\frac{Q_2}{Q_1} = \frac{N_2}{N_1}\left(\frac{D_2}{D_1}\right)^3 \qquad \frac{H_2}{H_1} = \left(\frac{N_2}{N_1}\right)^2\left(\frac{D_2}{D_1}\right)^2 \qquad \frac{P_2}{P_1} = \frac{\rho_2}{\rho_1}\left(\frac{N_2}{N_1}\right)^3\left(\frac{D_2}{D_1}\right)^5$$

The special cases the board sets:

| Situation | Constraint | $Q$ | $H$ | $P$ |
|---|---|---|---|---|
| **Same pump**, speed changed | $D$ fixed | $\propto N$ | $\propto N^2$ | $\propto N^3$ |
| **Similar pumps**, same speed | $N$ fixed | $\propto D^3$ | $\propto D^2$ | $\propto D^5$ |
| **Same head** (model test to prototype) | $ND$ constant | $\propto D^2$ | constant | $\propto D^2$ |
| **Same power**, different speed | $N^3D^5$ constant | | | $D_2 = D_1(N_1/N_2)^{3/5}$ |
| **Same flow** | $ND^3$ constant | constant | | |
| **Another liquid**, same machine and speed | $N$, $D$ fixed | same | same (in metres of the liquid) | $\propto\rho$ |

> [!warning] Same pump with a trimmed impeller, and similar pumps of different size
> [[Pumps]] gives the **trim** laws $Q\propto D$, $H\propto D^2$, $P\propto D^3$, which are for one casing with a smaller impeller at constant speed; the passage width does not scale, so they are an approximation good for small trims. The **similar-pump** laws above are the exact ones and give $Q\propto D^3$ and $P\propto D^5$. Capote and Mandawe write both, as "same pumps" and "similar pumps" *(Capote & Mandawe IPE, p. III-6)*. A problem that says "geometrically similar" calls for the second set.

![[pump-06-affinity-laws.png|520]]
*The points of a pump curve move along parabolas $H\propto Q^2$ when the speed changes (from [[Pumps]]). The parabola is the locus of homologous points. (standard textbook result)*

> [!tip] Quick fact
> - **Same speed**: the proportionalities are $Q\propto D^3$, $H\propto D^2$, $P\propto D^5$; **same diameter**: $Q\propto N$, $H\propto N^2$, $P\propto N^3$.
> - **Same head:** $N_1D_1 = N_2D_2$. A prototype four times larger runs at one quarter of the speed, passes 16 times the flow and takes 16 times the power.
> - Power is proportional to the **density** of the liquid at the same speed and size; head and flow do not depend on it.

### 7.3 Worked example

> [!example] Worked Example 5. Scaling a pump by similarity (Capote & Mandawe, with standard textbook illustrations)
> **(a)** A pump with $D_1 = 0.25$ m at 1450 rpm delivers $0.080\ \text{m}^3/\text{s}$ of water against 22 m at an overall efficiency of 0.82. A geometrically similar pump of 0.40 m diameter runs at 1160 rpm. Find its flow, head and shaft power at the homologous point.
>
> **Basis.** $\rho = 998.2\ \text{kg/m}^3$; same efficiency at the homologous point.
>
> **Base shaft power:** $P_1 = \dfrac{\rho gQH}{\eta} = \dfrac{(998.2)(9.81)(0.080)(22)}{0.82}\times10^{-3} = 21.02\ \text{kW}$
>
> **Ratios:** $\dfrac{N_2}{N_1} = \dfrac{1160}{1450} = 0.8$, $\ \dfrac{D_2}{D_1} = 1.6$
>
> $Q_2 = 0.080(0.8)(1.6)^3 = 0.2621\ \text{m}^3/\text{s}$
>
> $H_2 = 22(0.8)^2(1.6)^2 = 36.04\ \text{m}$
>
> $P_2 = 21.02(0.8)^3(1.6)^5 = 112.8\ \text{kW}$, and $\dfrac{\rho gQ_2H_2}{\eta} = 112.8\ \text{kW}$ confirms it.
>
> The coefficients are unchanged: $\phi = 0.03372$, $\psi = 0.1498$ at both points.
>
> **(b) Model test at the same head.** A model pump $D_m = 0.12$ m at 3000 rpm delivers $0.020\ \text{m}^3/\text{s}$ against 30 m at $\eta_m = 0.80$. The prototype is four times larger and must develop the same head, with $\eta_p = 0.88$. Find its speed, flow and input power.
>
> Same head means $ND$ is constant: $N_p = 3000/4 = 750$ rpm.
>
> $Q_p = Q_m\dfrac{N_p}{N_m}\left(\dfrac{D_p}{D_m}\right)^3 = 0.020(0.25)(4)^3 = 0.320\ \text{m}^3/\text{s}$
>
> Model water power $= (998.2)(9.81)(0.020)(30)\times10^{-3} = 5.875$ kW, so the model input is $5.875/0.80 = 7.34$ kW.
>
> $P_{p,\text{water}} = 5.875(0.25)^3(4)^5 = 94.0\ \text{kW}$ (equal to $\rho gQ_pH$, as it must be), and $P_{p,\text{input}} = 94.0/0.88 = 106.8\ \text{kW}$.
>
> **(c) Capote and Mandawe, Supplementary Problems 30 and 47.** *(Capote & Mandawe IPE, pp. III-26 and III-35 to III-36)*
>
> No. 30: a pump of 30 cm at 1500 rpm needs 6.0 hp; a similar pump of 40 cm at 1750 rpm with the same efficiency needs $P_2 = 6.0\left(\dfrac{1750}{1500}\right)^3\left(\dfrac{40}{30}\right)^5 = 6.0(1.588)(4.214) = 40.15$ hp.
>
> No. 47: a pump at 1150 rpm gives 40 ft and 600 gpm with a 10.5 in impeller. A similar pump of 10 in at the same speed gives $H_2 = 40(10/10.5)^2 = 36.28$ ft and $Q_2 = 600(10/10.5)^3 = 518.3$ gpm.[^cap47]
>
> **(d) Same power.** A 3 ft pump runs at 800 rpm. For the same shaft power at 1200 rpm: $N^3D^5$ constant gives $D_2 = 3\left(\dfrac{800}{1200}\right)^{3/5} = 2.35$ ft.
>
> > [!success] Answer
> > (a) 0.2621 m³/s, 36.04 m, 112.8 kW. (b) 750 rpm, 0.320 m³/s, 106.8 kW input (model 7.34 kW). (c) 40.15 hp (choice C); 36.28 ft and 518.3 gpm. (d) 2.35 ft.
>
> The prototype of (b) takes 16 times the model's water power, as the same-head rule predicts, and the model's power from 7.34 kW to 106.8 kW is a ratio of 14.5 only because the assumed efficiency rises from 0.80 to 0.88.

### 7.4 Scale effect

Large machines are more efficient than small similar ones: the relative roughness, the clearances and the Reynolds number do not scale. The textbook **step-up** relation for the efficiency of a prototype from a model of the same shape has the form

$$\frac{1 - \eta_p}{1 - \eta_m} = \left(\frac{D_m}{D_p}\right)^{n}$$

with an exponent $n$ between about 0.2 and 0.25 in the common textbooks. For the model of Example 5(b) the exponent $\tfrac14$ and $D_m/D_p = \tfrac14$ give $\eta_p = 1 - 0.20(0.7071) = 0.86$, close to the 0.88 assumed. The affinity laws, strictly, assume the **same efficiency** at homologous points; a problem that gives both efficiencies is asking for the step-up to be made by the stated values. *(standard textbook result)*

---

## 8. Specific speed

### 8.1 Definition and derivation

The coefficients $\phi$ and $\psi$ both contain the diameter. Eliminating it gives one number that describes the **shape** of the machine and not its size:

$$\omega_s = \frac{\phi^{1/2}}{\psi^{3/4}} = \frac{\omega\sqrt{Q}}{(gH)^{3/4}}$$

> [!info] Specific speed of a pump
> The **specific speed** $N_s$ is a number that predicts the performance of a centrifugal pump and fixes the shape of its impeller. By definition it is the speed at which a geometrically similar impeller would run to discharge **1 gpm at 1 ft of head** *(Capote & Mandawe IPE, p. III-5)*.
>
> $$N_s = \frac{N\sqrt{Q}}{H^{3/4}}$$
>
> It is evaluated at the **best-efficiency point**, so one pump has one specific speed. Two pumps of equal specific speed are geometrically similar and have equal efficiency at their best-efficiency points; for similar pumps $N_1\sqrt{Q_1}/H_1^{3/4} = N_2\sqrt{Q_2}/H_2^{3/4}$ *(Capote & Mandawe IPE, p. III-6)*.

Units decide the number. Three forms are in use:

| Form | Formula | $N$ | $Q$ | $H$ | Relation |
|---|---|---|---|---|---|
| **Dimensionless (SI)** | $\omega_s = \omega\sqrt{Q}/(gH)^{3/4}$ | rad/s | m³/s | m ($gH$ in J/kg) | $\omega_s$ |
| **US customary** (the board's form) | $N_s = N\sqrt{Q}/H^{3/4}$ | rpm | gpm | ft | $N_s \approx 2730\,\omega_s$ |
| **Metric** | $N_s = N\sqrt{Q}/H^{3/4}$ | rpm | m³/s | m | $N_s \approx 52.9\,\omega_s$; US value $= 51.65\times$ metric |

The factor 2730 is $\dfrac{60}{2\pi}\sqrt{15{,}850}\,(9.81)^{3/4}(0.3048)^{3/4}$ evaluated exactly (2734 with $g = 9.81$; [[Pumps]] prints 2733, a rounding).[^2733]

> [!note] Which flow and which head
> - **Double suction:** the pump is two single-suction impellers back to back, so $Q$ in the formula is **half** the total flow.
> - **Multistage:** $H$ is the head **per stage**, because $N_s$ describes one impeller.
> - **Overall vs per impeller:** the board form uses $H$ in feet and $Q$ in gpm; with metric data, convert before substituting, or use the 51.65 factor.
>
> *(Capote & Mandawe IPE, pp. III-5, III-25, III-36; [[Pumps]], Section 6)*

### 8.2 The shape of the machine from its specific speed

A low specific speed describes a high head and a small flow at a given speed, a **narrow radial impeller** with a large diameter for its width. A high specific speed describes a large flow at a small head, a **wide, short impeller** that turns toward the axial direction, and in the limit a propeller.

![[5.1-09-specific-speed-chart.png|680]]
*Specific speed ranges of pump and turbine types on one dimensionless axis. Pump limits are those of [[Pumps]] converted by 2734; turbine limits are the metric values of [[Hydroelectric Power Plants]], Section 5.1, converted in Section 9. The bands are approximate. (standard textbook result)*

| Pump type | $N_s$ (US) | $\omega_s$ | Features |
|---|---|---|---|
| **Radial flow** | about 500 to 4000 | 0.18 to 1.46 | Highest head per stage; power rises with flow, so it starts against a closed valve |
| **Mixed flow** | about 4000 to 9000 | 1.46 to 3.29 | Medium head and flow |
| **Axial flow** | above about 9000 | above 3.29 | Large flow, small head; power is **highest at shutoff**, so it starts with the valve open |

*(standard textbook result; US ranges as in [[Pumps]], Section 6)*

> [!tip] Quick fact
> - A pump below $N_s\approx500$ is inefficient as a single stage (large disk friction and leakage relative to the power), so a high head is divided among stages until the per-stage $N_s$ is acceptable.
> - **Specific speed in US units is not dimensionless**: $N_s$ in rpm is a label for the shape. Only $\omega_s$ is dimensionless.
> - **Low $N_s$:** radial, high head, small flow. **High $N_s$:** axial, low head, large flow.

### 8.3 Worked example

> [!example] Worked Example 6. Specific speed in three unit systems, double suction, two stages and a similar pump (Capote & Mandawe)
> **(a) Units.** A pump delivers $0.045\ \text{m}^3/\text{s}$ against 30 m at 1750 rpm. Express its specific speed in all three forms.
>
> $\omega = \dfrac{2\pi(1750)}{60} = 183.3\ \text{rad/s}$, $\quad \omega_s = \dfrac{183.3\sqrt{0.045}}{[(9.81)(30)]^{3/4}} = \dfrac{38.88}{71.06} = 0.547$
>
> $Q = 0.045(15{,}850) = 713.3\ \text{gpm}$, $\ H = 30/0.3048 = 98.43\ \text{ft}$, $\ N_s = \dfrac{1750\sqrt{713.3}}{(98.43)^{3/4}} = 1496$
>
> Metric: $N_s = \dfrac{1750\sqrt{0.045}}{30^{3/4}} = 28.96$; the ratios are $1496/28.96 = 51.65$ and $1496/0.547 = 2734$.
>
> **(b) Double suction, Supplementary Problem 48.** A double-suction pump delivers $3\ \text{m}^3/\text{s}$ at 15 m and 1200 rpm. *(Capote & Mandawe IPE, p. III-36)*
>
> $Q = \dfrac{3(15{,}850)}{2} = 23{,}778\ \text{gpm}$ per eye, $\ H = 15(3.281) = 49.22\ \text{ft}$
>
> $N_s = \dfrac{1200\sqrt{23{,}778}}{(49.22)^{3/4}} = \dfrac{185{,}040}{18.58} = 9958.5\ \text{rpm}$
>
> **(c) Two stages, Supplementary Problem 31.** A two-stage pump delivers 15,000 kg/h of water at 110 °C ($v = 0.001052\ \text{m}^3/\text{kg}$) against a total head of 76 m at 3500 rpm. *(Capote & Mandawe IPE, pp. III-26 to III-27)*
>
> $Q = \dfrac{15{,}000(0.001052)}{3600} = 0.004383\ \text{m}^3/\text{s} = 69.47\ \text{gpm}$; $\ H = \dfrac{76}{2} = 38\ \text{m} = 124.7\ \text{ft}$ per stage
>
> $N_s = \dfrac{3500\sqrt{69.47}}{(124.7)^{3/4}} = \dfrac{29{,}172}{37.31} = 782\ \text{rpm}$ (the book prints 780.39, choice A)[^cap31]
>
> **(d) A pump of the same specific speed.** A pump delivers $2.4\ \text{m}^3/\text{s}$ against 25 m at 1000 rpm with an impeller of 0.50 m. A second pump of the **same specific speed** is to deliver $7.0\ \text{m}^3/\text{s}$ at 880 rpm. Find its head and impeller diameter.
>
> Equal specific speed: $\dfrac{N_1\sqrt{Q_1}}{H_1^{3/4}} = \dfrac{N_2\sqrt{Q_2}}{H_2^{3/4}}$, so $H_2 = H_1\left(\dfrac{N_2\sqrt{Q_2}}{N_1\sqrt{Q_1}}\right)^{4/3}$
>
> $H_2 = 25\left(\dfrac{880\sqrt{7.0}}{1000\sqrt{2.4}}\right)^{4/3} = 25(1.503)^{4/3} = 43.04\ \text{m}$
>
> The head scales as $N^2D^2$, so $D_2 = D_1\dfrac{N_1}{N_2}\sqrt{\dfrac{H_2}{H_1}} = 0.50\left(\dfrac{1000}{880}\right)\sqrt{\dfrac{43.04}{25}} = 0.7455\ \text{m}$
>
> Check on the flow: $Q_2 = 2.4(0.88)(1.491)^3 = 7.00\ \text{m}^3/\text{s}$.
>
> > [!success] Answer
> > (a) $\omega_s = 0.547$; $N_s = 1496$ (US); 28.96 (metric). (b) 9958 rpm (choice A). (c) 782 rpm (the book's 780.39, choice A). (d) $H_2 = 43.04$ m, $D_2 = 0.746$ m.
>
> For (b), the specific speed of nearly 10,000 places the pump in the axial range of the table; for (c) the value 782 is a low-specific-speed radial impeller.

The board turns the definition around in two further ways, both in [[Pumps]], Section 6: the **allowable head per stage** from a limit on $N_s$, $H = (N\sqrt{Q}/N_s)^{4/3}$, giving the number of stages, and the **impeller diameter** from the tip-speed rule.

---

## 9. Unit quantities and the specific speed of turbines

### 9.1 Unit speed, unit discharge and unit power

A turbine runs under a head $H$ set by the site, not by the speed. To compare turbines at different heads the performance is reduced to the values it would have under a **unit head** (1 m or 1 ft). For one runner (fixed $D$), the head coefficient gives $N\propto\sqrt{H}$, the flow coefficient gives $Q\propto N\propto\sqrt{H}$, and the power coefficient gives $P\propto N^3\propto H^{3/2}$ *(standard textbook result; Cengel & Cimbala Ch. 14)*:

$$N_u = \frac{N}{\sqrt{H}} \qquad Q_u = \frac{Q}{\sqrt{H}} \qquad P_u = \frac{P}{H^{3/2}}$$

> [!info] Unit quantities
> **Unit speed, unit discharge and unit power** are the speed, flow and power of the same turbine when the head is 1 m (or 1 ft). They convert one test to any head. When the **diameter** also changes, the corresponding unit values of a similar family are
>
> $$N_{11} = \frac{ND}{\sqrt{H}} \qquad Q_{11} = \frac{Q}{D^2\sqrt{H}} \qquad P_{11} = \frac{P}{D^2H^{3/2}}$$
>
> and are equal for homologous points of the model and the prototype.

### 9.2 Specific speed of a turbine

The specific speed of a turbine is built on **power**, the quantity the site and the generator fix, in place of flow. Eliminating $D$ between $N_{11}$ and $P_{11}$ (or, for one runner, multiplying $N_u$ by $\sqrt{P_u}$) gives

$$N_s = N_u\sqrt{P_u} = \frac{N\sqrt{P}}{H^{5/4}}$$

> [!info] Specific speed of a turbine
> The speed of a geometrically similar turbine that would develop **unit power under unit head**. It is computed for **one runner** (one unit; one jet or one wheel for a Pelton wheel). The board's English form takes $P$ in hp and $H$ in ft:
>
> $$N_s = \frac{N\sqrt{\text{hp}}}{h_{\text{ft}}^{5/4}}\ \text{(English)} \qquad N_s = \frac{0.2623\,N\sqrt{\text{kW}}}{h_{\text{m}}^{5/4}}\ \text{(SI inputs, English value)} \qquad N_s = \frac{N\sqrt{\text{kW}}}{h_{\text{m}}^{5/4}}\ \text{(metric)}$$
>
> The constant 0.2623 only converts kW to hp and m to ft; the metric specific speed is $1/0.2623 = 3.81$ times the English one. [[Hydroelectric Power Plants]] (Section 7.5) gives the board conventions and the problems.

The three forms, with the dimensionless SI form $\omega_s = \omega\sqrt{P/\rho}/(gH)^{5/4}$ for water, are related by

$$N_s^{\text{metric}} = 165.8\,\omega_s \qquad N_s^{\text{English}} = 43.5\,\omega_s \qquad \omega_{s,\text{power}} = \sqrt{\eta}\;\omega_{s,\text{flow}}$$

The last relation follows from $P = \eta\rho gQH$ and shows that the pump form and the turbine form are the same shape number; they differ only by the factor $\sqrt\eta$.

| Runner | Metric $N_s$ ($N$ rpm, kW, m) | English $N_s$ (rpm, hp, ft) | $\omega_s$ |
|---|---|---|---|
| **Pelton** (impulse) | 5 to 70 | 1.3 to 18 | 0.03 to 0.42 |
| **Francis** | 60 to 400 | 16 to 105 | 0.36 to 2.4 |
| **Kaplan, propeller** | 300 to 1100 | 79 to 289 | 1.8 to 6.6 |

*(Metric ranges: Agulan L6.0, slide 23, as tabulated in [[Hydroelectric Power Plants]], Section 5.1; the other two columns are the conversions of this section.)*

> [!warning] Convention flag: the 0.2623 formula and the metric table
> The lecture table of ranges is in **metric** specific speed. The lecture formula with 0.2623 returns the **English** value. A Francis runner with $N_s = 28$ is therefore an English value (107 in metric units), and a table lookup with an English value in the metric table would give a Pelton wheel. The ALCO key uses the English form (rpm, hp, ft). Establish the units before comparing a computed $N_s$ with a range. [^nsunits]

> [!tip] Quick fact
> - **Unit speed** $N/\sqrt H$, **unit discharge** $Q/\sqrt H$, **unit power** $P/H^{3/2}$.
> - **Turbine** $N_s = N\sqrt P/H^{5/4}$; **pump** $N_s = N\sqrt Q/H^{3/4}$.
> - Specific speed uses the power of **one unit**, in **hp and ft** for the English value.
> - **Low $N_s$ is impulse, mid is Francis, high is Kaplan or propeller.** The generator speed is $N = 120f/p$, $7200/p$ rpm at 60 Hz.

### 9.3 Worked example

> [!example] Worked Example 7. Model test to prototype by unit quantities, and one turbine in three unit systems (standard textbook illustration and ALCO)
> **(a)** A model turbine with $D_m = 0.35$ m is tested under $H_m = 6$ m at 600 rpm, passing $0.42\ \text{m}^3/\text{s}$ at $\eta_m = 0.88$. The prototype has $D_p = 2.1$ m and works under $H_p = 60$ m. Find its speed, flow and power, and the specific speed.
>
> **Basis.** $\gamma = 9.81\ \text{kN/m}^3$; the prototype efficiency equals the model's (the step-up of Section 7.4 would raise it).
>
> **Model power:** $P_m = \gamma Q_mH_m\eta_m = (9.81)(0.42)(6)(0.88) = 21.75\ \text{kW}$
>
> **Unit values of the model:** $N_{11} = \dfrac{(600)(0.35)}{\sqrt6} = 85.7$, $\ Q_{11} = \dfrac{0.42}{(0.35)^2\sqrt6} = 1.40$, $\ P_{11} = \dfrac{21.75}{(0.35)^2(6)^{3/2}} = 12.08$
>
> **Prototype** (scale $D_p/D_m = 6$, head ratio 10):
>
> $N_p = N_m\dfrac{D_m}{D_p}\sqrt{\dfrac{H_p}{H_m}} = 600\left(\dfrac{1}{6}\right)\sqrt{10} = 316.2\ \text{rpm}$
>
> $Q_p = Q_m\left(\dfrac{D_p}{D_m}\right)^2\sqrt{\dfrac{H_p}{H_m}} = 0.42(36)(3.162) = 47.81\ \text{m}^3/\text{s}$
>
> $P_p = P_m\left(\dfrac{D_p}{D_m}\right)^2\left(\dfrac{H_p}{H_m}\right)^{3/2} = 21.75(36)(31.62) = 24{,}770\ \text{kW}$, and $\gamma Q_pH_p\eta = (9.81)(47.81)(60)(0.88) = 24{,}770\ \text{kW}$ agrees.
>
> **Specific speed** (the same for both): $N_s = \dfrac{316.2\sqrt{24{,}770}}{60^{5/4}} = 298$ (metric), which is $0.2623(298) = 78.2$ in English units. In the table of Section 9.2 this is a Francis runner (metric 60 to 400).
>
> ![[5.1-10-unit-quantities.png|660]]
> *Model and prototype of Example 7(a): different size, head and speed, the same $N_{11}$, $Q_{11}$ and $P_{11}$. (standard textbook illustration)*
>
> **(b) One turbine in three systems.** A hydro-electric plant has a brake power of 1800 kW at 450 rpm under a net head of 30 m. *(ALCO, Hydro-electric Plant No. 7, pp. 202 to 203)*
>
> English: $\text{hp} = 1800/0.746 = 2413$, $\ h = 30(3.281) = 98.43\ \text{ft}$, $\ N_s = \dfrac{450\sqrt{2413}}{(98.43)^{5/4}} = 71.3$ (the book's 71.29, choice D)
>
> Metric: $N_s = \dfrac{450\sqrt{1800}}{30^{5/4}} = 271.9$; the ratio is $271.9/71.3 = 3.81$.
>
> Dimensionless: $\omega_s = \dfrac{(47.12)\sqrt{1800}}{(9.81\times30)^{5/4}} = 1.64$ for water.
>
> > [!success] Answer
> > (a) 316.2 rpm, 47.81 m³/s, 24,770 kW; $N_s = 298$ metric (78.2 English). (b) 71.3 (English), 271.9 (metric), 1.64 (dimensionless): a Francis runner in every system.

The rated speed that follows from a specific speed read from a chart, and the number of poles it implies, are in [[Hydroelectric Power Plants]], Example 10 (ALCO Nos. 22 and 27), and are used in Section 11 below. [[Hydraulic Turbines]], Section 7, carries the turbine problems in full.

---

## 10. Cavitation as a similarity problem

[[Pumps]], Section 7, explains cavitation and computes $\text{NPSH}_A$ of an installation. Here the question is how the **required** suction head scales from one machine to a similar one, and how the same idea limits the setting of a turbine runner.

### 10.1 NPSH required, the Thoma number and suction specific speed

The pressure is lowest near the inlet edge of the blades, below the pressure at the suction flange. Cavitation begins when that lowest pressure reaches the vapour pressure. The pressure drop between the flange and the lowest-pressure point is a combination of the local velocities, $\Delta p \propto \rho W^2$ and $\rho V^2$, and both scale as $(ND)^2$ in a similar machine at a homologous flow. Therefore *(standard textbook result; Cengel & Cimbala Ch. 14)*

$$\frac{\text{NPSH}_{R2}}{\text{NPSH}_{R1}} = \left(\frac{N_2}{N_1}\right)^2\left(\frac{D_2}{D_1}\right)^2 = \frac{H_2}{H_1}$$

NPSH required scales **exactly like head**. The ratio of the two is a dimensionless number:

> [!info] Thoma cavitation number
> $$\sigma = \frac{\text{NPSH}}{H}$$
>
> At the point where the pump begins to cavitate, $\sigma_c = \text{NPSH}_R/H$ is the **critical Thoma number**, equal for similar pumps at homologous points. The installation is safe when its own $\sigma = \text{NPSH}_A/H$ is above $\sigma_c$, which is the condition $\text{NPSH}_A \ge \text{NPSH}_R$ of [[Pumps]] written as a ratio.
>
> *(standard textbook result)*

Eliminating the diameter between the flow and the NPSH, as was done for the head to obtain the specific speed, gives the **suction specific speed**:

> [!info] Suction specific speed
> $$S = \frac{N\sqrt{Q}}{\text{NPSH}_R^{3/4}}$$
>
> with $N$ in rpm, $Q$ in gpm (per eye for a double-suction pump) and $\text{NPSH}_R$ in ft, the US form; the dimensionless form is $\omega\sqrt{Q}/(g\,\text{NPSH}_R)^{3/4}$ and the US value is 2734 times it. A good design has $S$ of roughly 8000 to 11,000 in US units (about 3 to 4 dimensionless); a pump with a larger $S$ is cheaper and smaller for its duty but has a narrow stable range of flow. *(standard textbook result; the figures are an industry guideline)*

$S$ is the number that limits speed: for a given $\text{NPSH}_A$ and flow the highest safe speed is $N_{\max} = S\,\text{NPSH}_A^{3/4}/\sqrt{Q}$.

> [!tip] Quick fact
> - $\text{NPSH}_R \propto N^2D^2$: **a 20 % increase in speed raises $\text{NPSH}_R$ by 44 %**, and the flow by only 20 %.
> - **Thoma number** $\sigma = \text{NPSH}/H$ for a pump; for a turbine $\sigma = (H_b - H_v - H_s)/H$.
> - **Suction specific speed** $S = N\sqrt Q/\text{NPSH}_R^{3/4}$: cavitation sets the upper limit of speed for a given suction.
> - Cavitation causes noise, vibration, pitting and loss of head and efficiency. [[Pumps]], Section 7, lists the remedies.

![[5.1-11-npsh-scaling-and-thoma.png|700]]
*Left: the NPSH required rises with the square of the speed at homologous flows and meets the NPSH available at a smaller flow at higher speed (illustrative curves). Right: the maximum runner setting of Example 8(c) against site altitude for three critical Thoma numbers. (standard textbook result)*

### 10.2 The turbine runner

In a reaction turbine the lowest pressure occurs at the runner outlet, inside the draft tube. Writing the energy equation from the tailwater surface to the runner outlet gives the **Thoma number** of the plant:

$$\sigma = \frac{H_b - H_v - H_s}{H}$$

where $H_b$ is the atmospheric pressure head, $H_v$ the vapour pressure head of the water, $H_s$ the height of the runner outlet **above the tailwater** (negative when the runner is submerged) and $H$ the net head. A runner of given type has a **critical** value $\sigma_c$, found by model test; it rises with specific speed, so Kaplan and propeller runners need a lower setting than Francis runners. The plant is safe when $\sigma > \sigma_c$, which fixes the highest allowable runner position *(standard textbook result)*:

$$H_{s,\max} = H_b - H_v - \sigma_cH$$

Atmospheric pressure falls with the altitude of the site, which lowers $H_{s,\max}$, and a high-head runner has a large $\sigma_cH$, which lowers it further. The draft tube both recovers the exit velocity head and sets the pressure at the runner outlet; [[Hydraulic Turbines]], Section 8, treats the draft tube and the Thoma factor in detail.

> [!example] Worked Example 8. NPSH of a prototype, suction specific speed and the setting of a turbine (standard textbook illustrations)
> **(a) Model to prototype.** A model pump at 2900 rpm, handling water at 20 °C, begins to cavitate when the absolute pressure at its inlet falls to 62 kPa with an inlet velocity of 6.5 m/s. A prototype three times larger runs at 1450 rpm. Find the NPSH required by the prototype at the corresponding flow.
>
> **Basis.** $p_v = 2.339$ kPa and $\rho = 998.2\ \text{kg/m}^3$ at 20 °C, so $\gamma = 9.792\ \text{kN/m}^3$.
>
> $\text{NPSH}_{R,m} = \dfrac{p_1 - p_v}{\gamma} + \dfrac{V_1^2}{2g} = \dfrac{62 - 2.339}{9.792} + \dfrac{6.5^2}{2(9.81)} = 6.092 + 2.153 = 8.246\ \text{m}$
>
> $\text{NPSH}_{R,p} = 8.246\left(\dfrac{1450}{2900}\right)^2(3)^2 = 8.246(0.25)(9) = 18.55\ \text{m}$
>
> **(b) Suction specific speed.** A single-suction pump runs at 1750 rpm and 1500 gpm and needs $\text{NPSH}_R = 22$ ft; its head is 180 ft.
>
> $S = \dfrac{1750\sqrt{1500}}{(22)^{3/4}} = \dfrac{67{,}777}{10.158} = 6672$; dimensionless: $\dfrac{183.3\sqrt{0.09464}}{(9.81\times6.706)^{3/4}} = 2.44$ (ratio $6672/2.44 = 2734$)
>
> Critical Thoma number: $\sigma_c = 22/180 = 0.122$.
>
> If the speed is raised to 2100 rpm at the corresponding flow, $\text{NPSH}_R = 22(2100/1750)^2 = 31.7$ ft. With $\text{NPSH}_A = 18$ ft available and $S = 8500$ as the limit, the highest safe speed at 1500 gpm is $N_{\max} = \dfrac{8500(18)^{3/4}}{\sqrt{1500}} = 1918\ \text{rpm}$.
>
> **(c) Turbine setting.** A Francis turbine works under a net head of 120 m with a critical Thoma number of 0.09 (from the model test). Water is at 20 °C and the site is at 800 m altitude. Find the highest runner setting, and compare with a site at sea level.
>
> **Basis.** Standard atmosphere: $p_b = 101.325\,(1 - 2.25577\times10^{-5}z)^{5.25588}$ kPa.
>
> $p_b = 92.08\ \text{kPa}$ at 800 m, so $H_b = \dfrac{92.08}{9.792} = 9.403\ \text{m}$ and $H_v = \dfrac{2.339}{9.792} = 0.239\ \text{m}$
>
> $H_{s,\max} = 9.403 - 0.239 - (0.09)(120) = -1.64\ \text{m}$
>
> At sea level $H_b = 10.347$ m and $H_{s,\max} = 10.347 - 0.239 - 10.8 = -0.69$ m.
>
> > [!success] Answer
> > (a) 18.55 m (the model's 8.246 m times 2.25). (b) $S = 6672$ US (2.44 dimensionless), $\sigma_c = 0.122$, $\text{NPSH}_R = 31.7$ ft at 2100 rpm, $N_{\max} = 1918$ rpm for the limit. (c) $H_{s,\max} = -1.64$ m at 800 m, so the runner outlet must sit at least 1.64 m **below** the tailwater; $-0.69$ m at sea level.
>
> The prototype is larger but slower, so the product $ND$ rises only to 1.5 times the model's and $\text{NPSH}_R$ to $1.5^2 = 2.25$ times. A turbine at a high-altitude, high-head site has the least margin, and is often set below tailwater, which is why such runners are set below the tailwater.

---

## 11. Selection by specific speed

The specific speed is computed from the three numbers that the site or the duty fixes (flow or power, head, and the speed the driver or the generator allows) and tells which type of machine fits. The selection is a loop: compute $N_s$, read the type, and change the number of stages, units or speed if $N_s$ falls outside the efficient range.

### 11.1 Pumps

1. Compute $N_s$ for **one stage and one eye** at the proposed speed.
2. If $N_s$ is below about 500 (US), the single-stage impeller is inefficient: add stages until the per-stage $N_s$ is acceptable.
3. If $N_s$ is high (above 4000), the machine is mixed flow or axial; the head per stage is low and the flow large.
4. Check the suction: $\text{NPSH}_A$ against $\text{NPSH}_R$, and the suction specific speed (Section 10), before raising the speed.
5. Choose the construction by the duty: radial for high head, double suction to halve the per-eye flow, axial for large flow at low head ([[Pumps]], Section 1).

> [!example] Worked Example 9. Choosing the number of stages from the specific speed (standard textbook illustration)
> A pump must deliver $0.35\ \text{m}^3/\text{s}$ at 1750 rpm. Find the specific speed (US and dimensionless) of a single-stage pump for a total head of (a) 85 m and (b) 340 m, and the number of stages that brings (b) back to the range of (a).
>
> $Q = 0.35(15{,}850) = 5548\ \text{gpm}$; $\ \sqrt Q = 74.5$
>
> **(a) 85 m = 278.9 ft:** $N_s = \dfrac{1750(74.5)}{(278.9)^{3/4}} = 1910$, $\ \omega_s = 0.70$. This is a **radial** single-stage pump, in the efficient part of the radial range.
>
> **(b) 340 m = 1115.5 ft per all stages.** The specific speed for $n$ stages uses $H/n$:
>
> | Stages $n$ | Head per stage (m) | $N_s$ (US) | $\omega_s$ |
> |---|---|---|---|
> | 1 | 340 | 675 | 0.25 |
> | 2 | 170 | 1136 | 0.42 |
> | 3 | 113 | 1539 | 0.56 |
> | **4** | **85** | **1910** | **0.70** |
> | 5 | 68 | 2258 | 0.83 |
>
> A single stage at 340 m has $N_s = 675$, low in the radial range and inefficient; four stages give each impeller the 85 m of part (a) and $N_s = 1910$.
>
> > [!success] Answer
> > (a) $N_s = 1910$ (US), $\omega_s = 0.70$: single-stage radial. (b) $N_s = 675$ for one stage; four stages give 1910 per stage.
>
> The head per stage scales as $(N\sqrt Q/N_s)^{4/3}$, so doubling the number of stages raises $N_s$ by $2^{3/4} = 1.68$.

### 11.2 Turbines

The head fixes the type to a first approximation, because it fixes the speed of the jet or of the water in the runner, $\sqrt{2gH}$. The usual limits *(Agulan L6.0, slide 32, as tabulated in [[Hydroelectric Power Plants]], Section 5.5)*:

| Net head | Turbine |
|---|---|
| up to 21 m (70 ft) | Propeller type |
| 21 to 34 m | Propeller or Francis |
| 34 to 244 m (110 to 800 ft) | Francis |
| 244 to 396 m | Francis or impulse |
| 396 m (1300 ft) and above | Impulse |

The specific speed refines this, and the **generator speed** closes the design: the runner is coupled directly to an alternator of $p$ poles, so $N = 120f/p$, and $p$ is an even number. The runner speed then fixes $N_s$ for the available power.

![[5.1-12-runner-speed-vs-head.png|640]]
*Runner speed against head for a 7.4 MW unit at four metric specific speeds, with the synchronous speeds of a 60 Hz alternator. A Pelton runner turns slowly at low head and a Kaplan runner turns fast at the same head. (standard textbook result)*

> [!example] Worked Example 10. Number of units and poles for a hydro station (standard textbook illustration, ALCO method)
> A station has a net head of 85 m and a flow of $30\ \text{m}^3/\text{s}$ at an overall efficiency of 0.89. The station is to be built with three identical units coupled to 60 Hz alternators. Find the unit power, the speed and the specific speed for 20, 24 and 28 poles, and select the type.
>
> **Basis.** $\gamma = 9.81\ \text{kN/m}^3$; specific speed in English units (rpm, hp, ft) with the metric value alongside.
>
> **Station power:** $P = \gamma QH\eta = (9.81)(30)(85)(0.89) = 22{,}265\ \text{kW}$; per unit $P_1 = 22{,}265/3 = 7421\ \text{kW}$ at $Q_1 = 10\ \text{m}^3/\text{s}$.
>
> **Specific speed for each synchronous speed** ($N = 7200/p$; $85^{5/4} = 258.1$ for the metric form):
>
> | Poles | $N$ (rpm) | $N_s$ metric $= N\sqrt{P_1}/h^{5/4}$ | $N_s$ English $= 0.2623\times$ metric |
> |---|---|---|---|
> | 20 | 360 | 120.2 | 31.5 |
> | **24** | **300** | **100.1** | **26.3** |
> | 28 | 257 | 85.8 | 22.5 |
>
> Every case lies in the Francis range (metric 60 to 400; English 16 to 105), the head 85 m is in the Francis range of the head table, and so the type is a **Francis turbine**. The speed can be chosen on the cost of the alternator against the size of the runner: fewer poles mean a faster, smaller runner of higher specific speed, which lowers the allowable setting (Section 10.2).
>
> For 24 poles the unit values are $N_u = 300/\sqrt{85} = 32.5$, $Q_u = 10/\sqrt{85} = 1.085$, $P_u = 7421/85^{3/2} = 9.47$, and $N_u\sqrt{P_u} = 100.1$ as required. The dimensionless value is $\omega_s = 0.60$ for water.
>
> **From the specific speed to the poles.** Suppose a chart gives the English specific speed of this unit as 26. Then $N = \dfrac{N_sh^{5/4}}{0.2623\sqrt{P_1}} = \dfrac{26(258.1)}{(0.2623)(86.15)} = 297\ \text{rpm}$, $\ p = \dfrac{7200}{297} = 24.2$, so **24 poles**, the nearest even number, and the synchronous speed 300 rpm.
>
> > [!success] Answer
> > $P = 22{,}265$ kW, 7421 kW per unit; 24 poles at 300 rpm gives $N_s = 100.1$ metric (26.3 English); the type is Francis. 20 and 28 poles give 120.2 and 85.8 metric.

> [!note] Design-selection loop for a turbine
> 1. Net head $\to$ first choice of type from the head table. 2. Flow and efficiency $\to$ station power, split into $n$ equal units. 3. For each even number of poles, $N = 7200/p$ at 60 Hz, compute $N_s$ of one unit. 4. Keep the speeds whose $N_s$ lies in the efficient range of the type. 5. Check the cavitation setting of the faster options (Section 10.2). 6. Choose by cost and the setting.

---

## 12. Self-checks

> [!question]- 1. Why is the Euler head of a pump the same for water and for air at the same velocity triangles, while the pressure rise is not?
> > [!success]- Answer
> > The Euler equation $H_e = (U_2V_{u2}-U_1V_{u1})/g$ contains only velocities, so the head is a property of the triangles. The pressure rise is $\Delta p = \rho g H$, so it is proportional to the density: water, 800 times denser than air, gives about 800 times the pressure from the same impeller at the same speed.

> [!question]- 2. At the same flow, a forward-curved impeller develops a larger Euler head than a backward-curved impeller of the same diameter and speed. Why is the backward-curved impeller still the standard in pumps?
> > [!success]- Answer
> > The extra head of the forward blade is **velocity** head: the outlet absolute velocity $V_2$ is large, and the volute or diffuser must convert it to pressure with a loss. The Euler head also **rises** with flow (an unstable curve), where the backward blade gives a falling, stable curve. Backward blades give the higher hydraulic efficiency and a stable operating point.

> [!question]- 3. A pump's speed is raised by 20 %. By what factor do the flow, head, shaft power and required NPSH change, and what does an unchanged efficiency assume?
> > [!success]- Answer
> > Flow $\times1.20$, head $\times1.44$, power $\times1.728$, $\text{NPSH}_R\times1.44$. The laws hold at homologous points and assume the same efficiency, that is, the Reynolds number has no effect. The $\text{NPSH}_R$ grows as fast as the head, so a speed increase can start cavitation in a suction that was adequate.

> [!question]- 4. A model turbine of 1:6 scale is tested at one-tenth the prototype head. By what factors do the prototype's speed, flow and power exceed the model's?
> > [!success]- Answer
> > Speed $N_p/N_m = (D_m/D_p)\sqrt{H_p/H_m} = \sqrt{10}/6 = 0.527$, flow $\times(6)^2\sqrt{10} = 113.8$, power $\times(6)^2(10)^{3/2} = 1138$, at the same efficiency. The prototype turns slower, passes 114 times the flow and has 1138 times the power.

> [!question]- 5. A double-suction pump delivers $0.5\ \text{m}^3/\text{s}$. If the specific speed is computed with the **whole** flow instead of half, by what factor is it overstated?
> > [!success]- Answer
> > $N_s\propto\sqrt{Q}$, so the factor is $\sqrt2 = 1.414$. A double-suction pump is two single-suction impellers in parallel; each eye passes half the flow, and half is used in the formula.

> [!question]- 6. A Francis runner is given a specific speed of 28 and another is given 107. Are these two different runners?
> > [!success]- Answer
> > No: 28 is the English value (rpm, hp, ft) and 107 is the metric value ($N\sqrt{\text{kW}}/h^{5/4}$, h in m) of the same runner, since $28/0.2623 = 106.7$. Both place it in the Francis range once the matching table is used.

> [!question]- 7. For a degree of reaction of 0.5, what is the relation of the blade triangles, and what does $R = 0$ say about the pressure in the rotor?
> > [!success]- Answer
> > At $R=0.5$ the stage is symmetrical: $V_1=W_2$ and $V_2=W_1$ (and $V_{u1}+V_{u2}=U$ for an axial stage). At $R=0$ there is no static pressure change in the rotor, $W_1=W_2$ ignoring friction, and the whole drop occurs in the nozzle: an impulse stage, such as the Pelton wheel.

> [!question]- 8. A prototype pump runs at the same head as its model but is four times larger. What happens to its $\text{NPSH}_R$?
> > [!success]- Answer
> > Unchanged. Same head means $ND$ constant, and $\text{NPSH}_R\propto N^2D^2$ is therefore constant; the critical Thoma number is the same for both machines and the head is the same.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Most numerical problems on this topic belong to seven recurring types. The first five are the ones that appear again and again: a specific speed, a number of stages, a scaling by the affinity laws, a turbine specific speed with a count of units or poles, and an NPSH scaled from a model.

### Pattern 1. Specific speed of a pump

**Spot it.** "Specific speed", flow, head and speed given; often "double suction", "two-stage", "in SI units" or "in rpm".

**3-Minute Steps**
1. Flow **per eye** in gpm: total flow for single suction, **half** the flow for double suction. Conversions: 1 m³/s = 15,850 gpm; 1 ft³/s = 448.8 gpm; 1 L/s = 15.85 gpm; 1 m³/h = 4.403 gpm.
2. Head **per stage** in ft: $H_{\text{ft}} = 3.281\,H_{\text{m}}$, divided by the number of stages.
3. $N_s = N\sqrt{Q}/H^{3/4}$.
4. For "specific speed in SI units" use $\omega_s = \omega\sqrt{Q}/(gH)^{3/4}$ with $\omega = 2\pi N/60$ (rad/s), $Q$ in m³/s and $H$ in m: $\omega_s = N_s/2734$.

**Traps & conventions.** Double suction halves $Q$; multistage divides $H$; the answer in rpm is not dimensionless; metric specific speed ($Q$ in m³/s, $H$ in m) is $N_s^{US}/51.65$; a stem that gives the **total** head of a multistage pump wants the per-stage head.

**Sanity check.** Radial pumps run 500 to 4000 (US) or 0.18 to 1.5 (SI); a result of 20,000 or 0.02 signals a unit slip.

### Pattern 2. Number of stages from a limiting specific speed

**Spot it.** "Specific speed not to exceed ...", "each impeller develops ... ft", "how many stages".

**3-Minute Steps**
1. Head per stage from the limit: $H_{\text{stage}} = (N\sqrt{Q}/N_s)^{4/3}$ in ft with $Q$ in gpm; or take the head per impeller as given.
2. Stages $= H_{\text{total}}/H_{\text{stage}}$, **rounded up**.

**Traps & conventions.** Put total head and head per stage in the same unit (a metres-against-feet slip changes the answer by a factor of 3.28); the limit is a maximum, so round the stage count up. See [[Pumps]], Section 6.

**Sanity check.** Each stage head times the stage count must cover the total head.

### Pattern 3. Affinity laws and similar pumps

**Spot it.** "Speed is increased to", "geometrically similar", "same power", "model", "scale ratio 1:n", "same head".

**3-Minute Steps**
1. Decide: **same pump** (only $N$ changes, or a trimmed impeller) or **similar pumps** (both $N$ and $D$ change).
2. Write $Q_2/Q_1 = (N_2/N_1)(D_2/D_1)^3$, $\ H_2/H_1 = (N_2/N_1)^2(D_2/D_1)^2$, $\ P_2/P_1 = (\rho_2/\rho_1)(N_2/N_1)^3(D_2/D_1)^5$.
3. Apply the constraint: same head gives $N_1D_1 = N_2D_2$; same power gives $D_2 = D_1(N_1/N_2)^{3/5}$; a different liquid scales only the power by $\rho$.
4. If the question asks for the **increase**, subtract the old value.

**Traps & conventions.** The trim laws ($Q\propto D$, $P\propto D^3$) apply only to a trimmed impeller; "geometrically similar" calls for $D^3$ and $D^5$. The affinity laws assume the same efficiency; a stated higher prototype efficiency is applied to the power at the end (Example 5b). Power in hp or kW goes through unchanged.

**Sanity check.** At equal efficiency $P_2/P_1 = (Q_2/Q_1)(H_2/H_1)$.

### Pattern 4. A pump of the same specific speed

**Spot it.** "A pump with the same specific speed", new flow and speed given, find head or impeller diameter.

**3-Minute Steps**
1. $H_2 = H_1\left[\dfrac{N_2\sqrt{Q_2}}{N_1\sqrt{Q_1}}\right]^{4/3}$.
2. $D_2 = D_1\,\dfrac{N_1}{N_2}\sqrt{\dfrac{H_2}{H_1}}$.
3. Check the flow with $Q_2 = Q_1(N_2/N_1)(D_2/D_1)^3$.

**Traps & conventions.** The head exponent is 4/3, the inverse of the 3/4 in $N_s$; use the exact similarity $H\propto N^2D^2$ for the diameter. Units cancel in the ratio, so no conversion is needed when the same unit is used for both pumps.

**Sanity check.** The new pump handles more flow at a lower speed, so the head and the diameter both rise.

### Pattern 5. Turbine specific speed, number of units, poles

**Spot it.** "Specific speed of the turbine", "how many turbines", "how many poles", "rated speed", a head in m or ft and a flow or power.

**3-Minute Steps**
1. Power of the station: $P = \gamma QH\eta$ in kW (with $\gamma = 9.81$ kN/m³), or $62.4\,QH\eta/550$ in hp (ft³/s, ft). 1 hp = 0.746 kW.
2. English specific speed: $N_s = N\sqrt{\text{hp}}/h_{\text{ft}}^{5/4}$, or $0.2623\,N\sqrt{\text{kW}}/h_{\text{m}}^{5/4}$.
3. **Number of units:** the power of one unit from $N_s$ and $N$ is $\sqrt{P_1} = N_sh^{5/4}/N$ (hp, ft); then $n = P/P_1$.
4. **Poles:** $N = N_sh^{5/4}/\sqrt{P_1}$; $p = 7200/N$ for 60 Hz; round to the nearest **even** number.

**Traps & conventions.** Specific speed uses the power of **one unit**; the English value is the key's unit unless the problem says metric; the 0.2623 formula returns the English value from kW and m. A count of units is rounded to the nearest whole number when it falls within the rounding of the data (8.02 is 8 units), and up when it would otherwise exceed the allowed specific speed. A chart-read specific speed (a "from tables" Francis value) is not derivable from the data.

**Sanity check.** English $N_s$: Pelton below about 18, Francis 16 to 105, Kaplan above about 79; a Francis runner with an English value of 300 is a unit slip. See [[Hydroelectric Power Plants]], Section 7.5, and [[Hydraulic Turbines]], Section 7.

### Pattern 6. NPSH and cavitation by similarity

**Spot it.** "Model pump", "begins to cavitate", "prototype ... times larger", suction specific speed, Thoma factor, turbine setting.

**3-Minute Steps**
1. Model $\text{NPSH}_R = (p_{in} - p_v)/\gamma + V_{in}^2/2g$, with **absolute** pressures (psia to ft: multiply by $144/\gamma$ in lb/ft³).
2. Prototype: $\text{NPSH}_R = \text{NPSH}_{R,m}\,(N_p/N_m)^2(D_p/D_m)^2$.
3. $\sigma = \text{NPSH}/H$; suction specific speed $S = N\sqrt{Q}/\text{NPSH}_R^{3/4}$.
4. Turbine: $H_{s,\max} = H_b - H_v - \sigma_cH$, negative when the runner must be submerged.

**Traps & conventions.** Vapour pressure at the temperature of the liquid, not at 100 °C; velocity head is part of the NPSH of the model at the inlet; $\text{NPSH}_R\propto N^2D^2$, not $N^2D^3$; atmospheric pressure falls with altitude. Hot-liquid installations such as boiler feed pumps are in [[Pumps]], Section 7.

**Sanity check.** Bigger and slower: $N^2D^2$ may rise or fall, so evaluate; at the same head, $\text{NPSH}_R$ does not change.

### Pattern 7. Concept questions

| Question | Answer |
|---|---|
| Equation relating head to the velocity triangles | $H_e = (U_2V_{u2}-U_1V_{u1})/g$ |
| Degree of reaction of an impulse stage; of symmetrical blading | 0; 0.5 |
| Constant relative velocity through the rotor | Impulse, $W_1 = W_2$ |
| Machine type for low specific speed; for high | Radial (Pelton for turbines); axial (Kaplan, propeller) |
| What fixes the head of a rotodynamic pump | The tip speed, about $U_2^2/g$ at shutoff |
| Backward-curved blades | Stable curve, high efficiency |
| Cavitation is avoided when | $\text{NPSH}_A \ge \text{NPSH}_R$ |

---

## Appendix A. Formula sheet

**Velocity triangle**

| Relation | Formula |
|---|---|
| Closure | $\vec V = \vec W + \vec U$; $U = \pi DN/60$ |
| Components | $V_u = V\cos\alpha$; $V_m = V\sin\alpha = W\sin\beta$; $V_u = U - V_m\cot\beta$ |
| Cosine law | $W^2 = V^2 + U^2 - 2UV_u$ |
| Continuity | $Q = \pi D\,b\,V_m$ (radial); $Q = A\,V_m$ (axial) |

**Euler equation**

| Quantity | Formula | Units |
|---|---|---|
| Work per unit mass | $w = U_2V_{u2} - U_1V_{u1}$ | J/kg |
| Euler head (pump) | $H_e = (U_2V_{u2} - U_1V_{u1})/g$ | m |
| Euler head (turbine) | $H_e = (U_1V_{u1} - U_2V_{u2})/g = \eta_hH$ | m |
| Power, torque | $P = \rho QgH_e$; $T = \rho Q(r_2V_{u2}-r_1V_{u1})$ | W, N$\cdot$m |
| Energy form | $gH_e = \tfrac12(V_2^2-V_1^2) + \tfrac12(U_2^2-U_1^2) + \tfrac12(W_1^2-W_2^2)$ | J/kg |
| Radial pump, no whirl at inlet | $H_e = U_2(U_2 - V_{m2}\cot\beta_2)/g$ | m |
| Delivered head | $H = \eta_hH_e$ | m |

**Slip**

| Quantity | Formula |
|---|---|
| Slip factor | $\sigma = V_{u2}'/V_{u2\infty}$ |
| Stodola | $\Delta V_u = \pi U_2\sin\beta_2/Z$ |
| Wiesner | $\sigma = 1 - \sqrt{\sin\beta_2}/Z^{0.7}$, valid for $D_1/D_2 < \exp(-8.16\sin\beta_2/Z)$ |

**Degree of reaction**

| Case | Formula |
|---|---|
| General (pump) | $R = [(U_2^2-U_1^2) + (W_1^2-W_2^2)]/(2gH_e) = 1 - (V_2^2-V_1^2)/(2gH_e)$ |
| Turbine | $R = 1 - (V_1^2-V_2^2)/(2gH_e)$ |
| Axial stage | $R = 1 - (V_{u1}+V_{u2})/(2U)$ ($V_u$ positive along $U$) |
| Impulse; symmetrical | $R = 0$; $R = 0.5$ with $V_1 = W_2$, $V_2 = W_1$ |

**Similarity**

| Quantity | Formula |
|---|---|
| Coefficients | $\phi = Q/(\omega D^3)$; $\psi = gH/(\omega^2D^2)$; $\lambda = P/(\rho\omega^3D^5)$; $\eta = \psi\phi/\lambda$ |
| Affinity laws | $Q\propto ND^3$; $H\propto N^2D^2$; $P\propto\rho N^3D^5$ |
| Same head | $ND$ constant |
| Same power | $D_2 = D_1(N_1/N_2)^{3/5}$ |
| Step-up of efficiency | $(1-\eta_p)/(1-\eta_m) = (D_m/D_p)^n$, $n \approx 0.2$ to $0.25$ |

**Specific speed**

| Quantity | Formula | Units |
|---|---|---|
| Pump, dimensionless | $\omega_s = \omega\sqrt{Q}/(gH)^{3/4}$ | rad/s, m³/s, m |
| Pump, US | $N_s = N\sqrt{Q}/H^{3/4}$; $N_s = 2734\,\omega_s$ | rpm, gpm, ft |
| Pump, metric | $N_s = N\sqrt{Q}/H^{3/4}$; $N_s^{US} = 51.65\,N_s^{metric}$ | rpm, m³/s, m |
| Same specific speed | $N_1\sqrt{Q_1}/H_1^{3/4} = N_2\sqrt{Q_2}/H_2^{3/4}$ | |
| Double suction, multistage | $Q/2$ per eye; $H/n$ per stage | |
| Turbine, English | $N_s = N\sqrt{\text{hp}}/h_{\text{ft}}^{5/4}$ | rpm, hp, ft |
| Turbine, SI inputs, English value | $N_s = 0.2623\,N\sqrt{\text{kW}}/h_{\text{m}}^{5/4}$ | rpm, kW, m |
| Turbine, metric | $N\sqrt{\text{kW}}/h_{\text{m}}^{5/4} = 3.81\times$ English | |
| Turbine, dimensionless | $\omega_s = \omega\sqrt{P/\rho}/(gH)^{5/4}$; metric $=165.8\,\omega_s$; English $=43.5\,\omega_s$ | |
| Relation | $\omega_{s,\text{power}} = \sqrt\eta\,\omega_{s,\text{flow}}$ | |

**Unit quantities and generator**

| Quantity | Formula |
|---|---|
| Unit speed, discharge, power | $N_u = N/\sqrt H$; $Q_u = Q/\sqrt H$; $P_u = P/H^{3/2}$ |
| With diameter | $N_{11} = ND/\sqrt H$; $Q_{11} = Q/(D^2\sqrt H)$; $P_{11} = P/(D^2H^{3/2})$ |
| Model to prototype | $N_p = N_m(D_m/D_p)\sqrt{H_p/H_m}$; $Q_p = Q_m(D_p/D_m)^2\sqrt{H_p/H_m}$; $P_p = P_m(D_p/D_m)^2(H_p/H_m)^{3/2}$ |
| Generator | $N = 120f/p$; 60 Hz: $7200/p$ |

**Cavitation**

| Quantity | Formula |
|---|---|
| NPSH required, model | $(p_{in}-p_v)/\gamma + V_{in}^2/2g$ |
| Scaling | $\text{NPSH}_{R2}/\text{NPSH}_{R1} = (N_2/N_1)^2(D_2/D_1)^2$ |
| Thoma number, pump | $\sigma = \text{NPSH}/H$ |
| Suction specific speed | $S = N\sqrt{Q}/\text{NPSH}_R^{3/4}$ (rpm, gpm, ft); $S = 2734\times$ dimensionless |
| Thoma number, turbine | $\sigma = (H_b - H_v - H_s)/H$; $H_{s,\max} = H_b - H_v - \sigma_cH$ |
| Atmospheric pressure | $p_b = 101.325(1 - 2.25577\times10^{-5}z)^{5.25588}$ kPa, $z$ in m |

---

## Appendix B. Board traps

1. **Angle convention.** $\alpha$ and $\beta$ from the tangent (pump, steam) or from the axial or radial direction (gas turbine, compressor): $\cos$ and $\sin$ swap.
2. **Euler head is not delivered head.** $H = \eta_hH_e$, and slip lowers $H_e$.
3. **Slip is three things.** Impeller slip (deviation), slip of a positive displacement pump (volumetric loss), and two definitions of the slip factor ($V_{u2}'/V_{u2\infty}$ against $V_{u2}'/U_2$).
4. **Trimmed impeller versus similar pump.** $Q\propto D$, $P\propto D^3$ against $Q\propto D^3$, $P\propto D^5$.
5. **Same head means $ND$ constant.** A prototype four times larger turns at one quarter of the speed and takes 16 times the power.
6. **"Increase" is not "new".** Subtract the old value when the question asks for the increase.
7. **Specific speed in rpm is not dimensionless.** US, metric and dimensionless values differ by 2734 and 51.65 and 165.8; never compare across systems.
8. **Double suction halves $Q$; multistage divides $H$.**
9. **Turbine specific speed formula with 0.2623 returns the English value.** The lecture range table is metric; the ranges differ by 3.81.
10. **Turbine specific speed uses the power of one unit,** not of the station, and one jet or one wheel for a Pelton runner.
11. **Reaction sign.** $R = 1-(V_{u1}+V_{u2})/(2U)$ takes both whirls positive along $U$; with $V_{u2}$ taken opposite, the sign inside changes.
12. **$R = 0.5$ is symmetrical blading, $R = 0$ is impulse;** $R$ is a share of the energy transfer, not of the pressure drop alone, when the velocity changes.
13. **$\text{NPSH}_R\propto N^2D^2$.** Raising the speed 20 % raises $\text{NPSH}_R$ 44 %.
14. **Generator poles are even.** Round $7200/N$ to the nearest even number.
15. **Chart-read specific speeds** (a Francis value "from tables") are not derivable from the stated data.

---

## Appendix C. Source index

| Source | Pages and items used | Where used |
|---|---|---|
| Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Ch. 3 Pumps | p. III-5, specific speed definition | Section 8.1 |
| | p. III-6, similar pumps and basic pump laws | Sections 7.2, 8.1 |
| | Supplementary Problem 28, pp. III-24 to III-25 (double suction, tides) | Section 8.1 note |
| | Supplementary Problem 30, p. III-26 (similar pump, $P\propto D^5N^3$) | Example 5(c) |
| | Supplementary Problem 31, pp. III-26 to III-27 (two-stage, 780 rpm) | Example 6(c) |
| | Supplementary Problem 47, pp. III-35 to III-36 (similar pump at 10 in) | Example 5(c) |
| | Supplementary Problem 48, p. III-36 (double suction, 9958 rpm) | Example 6(b) |
| ALCO, PIPE ALCO Book | Hydro-electric Plant No. 7, pp. 202 to 203 | Example 7(b) |
| | Hydro-electric Plant No. 22, pp. 210 to 211 | Section 11 note, through [[Hydroelectric Power Plants]] |
| Cengel and Cimbala, *Fluid Mechanics*, Ch. 14 | Euler equation, velocity triangles, slip, dimensionless groups, affinity laws, specific speed, cavitation | Sections 1 to 10 |
| Hibbeler, *Fluid Mechanics*, Ch. 14 | Euler equation and velocity triangles | Sections 2, 3, 5, 6 |
| Standard textbook results without a page | Wiesner and Stodola slip, Thoma number, suction specific speed, standard atmosphere | Sections 4, 10 |

Neither Capote and Mandawe nor the ALCO book contains the Euler equation, the velocity triangle or the degree of reaction. The two standard texts are cited by chapter, and their page numbers were not checked in the cloud copy; the formulas were derived or checked against the relations of Section 2 and every worked number was recomputed. The head and specific-speed tables of [[Hydroelectric Power Plants]] (Agulan L6.0 slides 23 and 32) are quoted through that pack. Related packs: [[Pumps]], [[Fans and Blowers]], [[Positive Displacement Pumps]], [[Hydraulic Turbines]], [[Compressors]], [[Steam Prime Movers (Nozzles, Turbines and Engines)]], [[Gas Turbine Power Plants]], [[Air Compressors]].

[^angles]: Texts differ on the reference direction of $\alpha$ and $\beta$, and the convention of the two cited chapters was not checked page by page. Pump and steam-turbine practice measures from the tangent (the plane of the wheel); gas-turbine and axial-compressor practice measures from the axial direction; [[Compressors]] measures blade angles from the radial direction. The Euler equation itself does not depend on the convention; only the trigonometric form of $V_u$ does.

[^slipfactor]: The two definitions $\sigma = V_{u2}'/V_{u2\infty}$ and $\sigma = V_{u2}'/U_2$ coincide only for a radial blade ($V_{u2\infty} = U_2$). For the backward blade of Example 2 they give 0.848 and 0.670. The Wiesner expression $1 - \sqrt{\sin\beta_2}/Z^{0.7}$ is stated for the first definition when $\beta_2$ is measured from the tangent; in the radial-angle form it reads $1 - \sqrt{\cos\beta_2'}/Z^{0.7}$ with $\beta_2'$ from the radial direction.

[^cap47]: Capote and Mandawe, Supplementary Problem 47, label the solution with the heading "New head" ($H\propto D^2$) and "New capacity" ($Q\propto D^3$): the 518.3 gpm is $600(10/10.5)^3$, the exact similar-pump relation, and the 36.28 ft is $40(10/10.5)^2$. A reader who applies the trim law $Q\propto D$ gets 571.4 gpm, which is not among the choices. *(Capote & Mandawe IPE, pp. III-35 to III-36)*

[^2733]: Computing $N_s^{US}/\omega_s$ with $g = 9.81\ \text{m/s}^2$, 1 m³/s = 15,850.3 gpm and 1 ft = 0.3048 m gives 2733.7, which rounds to 2734; [[Pumps]] prints 2733. The difference is 0.03 % and is below the spacing of any board choices.

[^cap31]: Capote and Mandawe solve Supplementary Problem 31 as $N_s = 3500\sqrt{0.004383}/[0.0194(38)^{3/4}] = 780.39$, with $Q$ in m³/s, $H$ in m and the constant 0.0194, which is the metric-to-US factor $1/51.65 = 0.01936$ rounded to three digits. With the exact conversion the value is 781.9; both lie within 0.2 % of each other and select the same choice. *(Capote & Mandawe IPE, pp. III-26 to III-27)*

[^nsunits]: The specific-speed table of Agulan L6.0, slide 23 (Pelton 5 to 70, Francis 60 to 400, Kaplan 300 to 1100) is metric. The handout formula $N_s = 0.2623\,N\sqrt{\text{kW}}/h^{5/4}$ returns the English (hp, ft) value, about 3.8 times smaller, and the handout's Sample Problem 3 gives a Francis turbine $N_s = 28$, which is a Francis value only in English units (107 metric). See [[Hydroelectric Power Plants]], footnote on specific-speed units. The dimensionless values for the three ranges follow from $N_s^{\text{metric}} = 165.8\,\omega_s$.
