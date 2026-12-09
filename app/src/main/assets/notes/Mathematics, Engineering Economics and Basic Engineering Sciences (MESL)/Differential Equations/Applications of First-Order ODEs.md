---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "First-order equations"
  - "Types, order & solution methods"
concepts:
  - orthogonal trajectories in Cartesian and polar coordinates
  - isogonal trajectories
  - exponential growth, decay, half-life, and continuous compounding
  - power-law population growth
  - Newton's law of cooling and heating with constant and staged ambient temperatures
  - compartmental mixing and dilution (constant and variable volume)
  - first-order and second-order chemical reaction kinetics
  - Verhulst logistic growth, carrying capacity, and harvesting thresholds
  - Gompertz population model
  - rectilinear motion with linear and quadratic fluid drag
  - variable gravity and escape velocity
  - hanging cables and the catenary curve
  - Torricelli's law and draining tanks
  - series RL and RC electrical circuits
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 2.3 (book pp. 31-40, PDF pp. 48-57), Sec. 2.4 (book pp. 41-47, PDF pp. 58-64), Sec. 2.8 (book pp. 70-76, PDF pp. 87-93), Sec. 2.9 (book pp. 77-88, PDF pp. 94-105)"
  - "Differential Equations 2 Lecture Problems, Day 15 (items 12-26, pp. 1-2)"
  - "Differential Equations 2 Take-Home Problems, Day 15 (selected application items 1, 3, 10, 12, 13, 15, 16, 20, 21, 37, 38, 68, 75)"
  - "AERC Mathematics Handout, Day 05 (Exponential Growth and Decay, p. 4)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - applications-of-first-order-odes
  - orthogonal-trajectories
  - newtons-law-of-cooling
  - mixing-problems
  - logistic-model
  - air-resistance
  - escape-velocity
  - torricellis-law
  - rl-rc-circuits
  - reading-pack
needs:
  - "[[First-Order ODEs]]"
---

# Applications of First-Order ODEs

> [!abstract] Overview
> - **Section 1 (Geometry: orthogonal and isogonal trajectories):** eliminating the family parameter $C$, applying the negative-reciprocal slope condition $y' \to -1/y'$ in Cartesian coordinates, and extending to isogonal angles and polar curves (Worked Example 1).
> - **Section 2 (Growth, decay, and thermal systems):** modeling proportional growth, continuous compounding, radioactive half-life, power-law growth, and Newton's law of cooling or heating under constant and staged ambient temperatures (Worked Examples 2, 3, and 4).
> - **Section 3 (Compartmental mixing, chemical kinetics, and logistic growth):** formulating mass balances for constant- and variable-volume tanks, first- and second-order chemical reactions, and bounded Verhulst logistic and Gompertz models (Worked Examples 5 and 6).
> - **Section 4 (Mechanics: fluid drag, escape velocity, and hanging cables):** translating Newton's second law into linear and quadratic drag ODEs, integrating $v(t)$ for distance, deriving $v_{\text{esc}} = \sqrt{2gR}$ via $v\,dv/dr$, and deriving the catenary curve $y = a\cosh(x/a)$ (Worked Examples 7 and 8).
> - **Section 5 (Fluid mechanics: Torricelli's law and draining tanks):** coupling volume conservation $A_s(h)\,dh/dt = -C_d A_0\sqrt{2gh}$ with cylindrical, conical, and spherical tank cross-sections and handling the sharp-edged orifice coefficient $C_d = 0.6$ (Worked Example 9).
> - **Section 6 (Electrical systems: RL and RC series circuits):** applying Kirchhoff's voltage law to DC step responses, variable-resistance loops, RC charging or discharging, and sinusoidal AC forcing (Worked Examples 10 and 11).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). First-order solution techniques live in [[First-Order ODEs]], direction fields and existence theorems in [[ODE Fundamentals and Qualitative Analysis]], higher-order constant-coefficient methods in [[Higher-Order Linear ODEs]], and mechanical vibrations or RLC circuits in [[Applications of Higher-Order ODEs]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Section 2.3 (book pp. 31-40), Section 2.4 (book pp. 41-47), Section 2.8 (book pp. 70-76), and Section 2.9 (book pp. 77-88), cited as *(Kohler & Johnson Sec. 2.3, p. 33)*; *Differential Equations 2 Lecture Problems*, Day 15 (items 12-26, pp. 1-2), cited as *(DE 2 Lecture Day 15, item 20)*; *Differential Equations 2 Take-Home Problems*, Day 15, cited as *(DE 2 Take-Home Day 15, item 3)*; and Alcorcon Engineering Review Center (AERC) Mathematics Handout, Day 05 (p. 4), cited as *(AERC Day 05, p. 4)*. Standard engineering-mathematics derivations supply orthogonal/isogonal trajectories, chemical kinetics, Gompertz growth, the catenary, Torricelli's law, and RL/RC circuit models where Kohler and Johnson focuses on mixing, cooling, population dynamics, and mechanics.

**How to read this pack.** Every physical model in this pack reduces to one of three first-order ODE types already solved in [[First-Order ODEs]]: separable equations, first-order linear equations with an integrating factor $\mu(t)$, or Bernoulli equations. Read the governing conservation law or geometric condition in each section first, note how the ODE is assembled from the physical statement, and then follow the worked examples. Sections 2, 3, 5, and 6 carry the highest calculation frequency on the Philippine ME board exam.

**Assumed background.** Separable ODEs, first-order linear ODEs with $\mu(x) = e^{\int P(x)\,dx}$, exact equations, and Bernoulli linearization $v = y^{1-n}$ ([[First-Order ODEs]]); partial fractions and integration of rational and trigonometric functions ([[Techniques of Integration]]); Newton's second law and energy balance ([[Newton's Laws of Motion and Particle Dynamics]]); and basic DC/AC circuit elements ([[Electrical fundamentals & circuits]]).

## 1. Geometry: orthogonal and isogonal trajectories

### 1.1 Orthogonal trajectories in Cartesian coordinates

Physical fields in heat transfer and fluid flow occur in perpendicular pairs: heat flows across isotherms at right angles, and fluid streamlines cross equipotential lines at $90^\circ$. Given a one-parameter family of curves $F(x, y, C) = 0$, finding its **orthogonal trajectories** means finding a second one-parameter family $G(x, y, K) = 0$ that intersects every member of the first family at right angles.

> [!info] Orthogonal trajectories
> Two one-parameter families of plane curves are **orthogonal trajectories** of each other if every curve in the first family intersects every curve in the second family at a $90^\circ$ angle, meaning the product of their tangent slopes at every intersection point is $-1$:
>
> $$m_1 m_2 = -1$$
>
> *(Standard ODE geometry; tested in DE 2 Take-Home Day 15, items 21 and 75)*

The procedure converts a geometric condition into a first-order ODE in three steps:

1. **Eliminate the parameter $C$:** Differentiate $F(x, y, C) = 0$ with respect to $x$, then combine the differentiated equation with the original equation to eliminate $C$. This yields the differential equation of the given family, $y' = f(x, y)$.
2. **Replace the slope with its negative reciprocal:** Substitute $y' \to -\dfrac{1}{y'}$ (equivalently, replace $\dfrac{dy}{dx}$ with $-\dfrac{dx}{dy}$) to obtain the differential equation of the orthogonal family:
   $$\frac{dy}{dx} = -\frac{1}{f(x, y)}$$
3. **Solve the new ODE:** Use the methods from [[First-Order ODEs]] (usually separable, linear, or homogeneous) to obtain the orthogonal family $G(x, y, K) = 0$.

> [!tip] Quick fact
> Always eliminate the arbitrary constant $C$ **before** replacing $y'$ with $-1/y'$. If $C$ remains in the derivative expression, the negative reciprocal only produces curves orthogonal to one specific member instead of the entire family.

![[afo-01-orthogonal-trajectories.webp|560]]
*Orthogonal trajectory pairs in Cartesian coordinates: (a) radial lines $y = Cx$ and concentric circles $x^2 + y^2 = K$; (b) parabolas $y^2 = 2x + C$ and exponential curves $y = Ke^{-x}$. Computed from DE 2 Take-Home Day 15, items 21 and 75.*

> [!example] Worked Example 1. Orthogonal trajectories of a family of parabolas (DE 2 Take-Home Day 15, item 75)
> Find the equation of the family of orthogonal trajectories of the system of parabolas $y^2 = 2x + C$.
>
> **Basis:** Cartesian orthogonal-trajectory condition $m_1 m_2 = -1$ applied after eliminating $C$.
>
> **Step 1. Find the differential equation of the given family.**
> Differentiate $y^2 = 2x + C$ implicitly with respect to $x$:
> $$2y\frac{dy}{dx} = 2$$
> $$\frac{dy}{dx} = \frac{1}{y}$$
> Notice $C$ disappeared automatically upon differentiation.
>
> **Step 2. Write the differential equation of the orthogonal trajectories.**
> Replace $\dfrac{dy}{dx}$ with $-\dfrac{dx}{dy}$ (equivalently, take the negative reciprocal of $1/y$):
> $$\frac{dy}{dx} = -y$$
>
> **Step 3. Separate variables and integrate.**
> $$\frac{dy}{y} = -dx$$
> $$\ln|y| = -x + C_1$$
> $$y = K e^{-x}$$
> where $K = \pm e^{C_1}$ (and $K = 0$ recovers the equilibrium trajectory $y = 0$, which crosses the horizontal parabolas at their vertices with vertical tangents).
>
> > [!success] Answer
> > $y = K e^{-x}$ (written as $y = C e^{-x}$ in the printed choices; matches Option A).

A second classic board pair is the family of lines through the origin, $y - Cx = 0$ *(DE 2 Take-Home Day 15, item 21)*. Differentiating gives $y' = C$, and substituting $C = y/x$ yields $y' = y/x$. Replacing $y'$ with $-1/y'$ gives $y' = -x/y$, which separates to $x\,dx + y\,dy = 0$ and integrates to concentric circles $x^2 + y^2 = K$.

### 1.2 Isogonal trajectories and polar coordinates

When two families of curves intersect at a constant angle $\alpha \neq 90^\circ$, they are called **isogonal trajectories**. Using the tangent-difference identity $\tan\alpha = \dfrac{m_2 - m_1}{1 + m_1 m_2}$, solving for the new slope $m_2$ in terms of the original family's slope $m_1 = f(x, y)$ gives:

$$\frac{dy}{dx} = \frac{f(x, y) + \tan\alpha}{1 - f(x, y)\tan\alpha}$$

Setting $\alpha = 90^\circ$ sends $\tan\alpha \to \infty$ and recovers $\dfrac{dy}{dx} = -\dfrac{1}{f(x, y)}$.

For families given in **polar coordinates** $F(r, \theta, C) = 0$ (such as cardioids $r = C(1 - \cos\theta)$ or circles $r = 2C\cos\theta$), the angle $\psi$ between the radius vector and the tangent line satisfies $\tan\psi = r\dfrac{d\theta}{dr}$. Two polar curves are orthogonal when $\tan\psi_1 \tan\psi_2 = -1$, which translates to replacing:

$$\frac{dr}{d\theta} \longrightarrow -r^2\frac{d\theta}{dr}$$

> [!tip] Quick fact
> In polar coordinates, the orthogonal replacement is $\dfrac{dr}{d\theta} \to -r^2 \dfrac{d\theta}{dr}$, **not** $\dfrac{dr}{d\theta} \to -\dfrac{d\theta}{dr}$. The factor $r^2$ accounts for the arc-length scale $ds^2 = dr^2 + (r\,d\theta)^2$.

## 2. Growth, decay, and thermal systems

### 2.1 Exponential growth, decay, continuous compounding, and power-law growth

Many engineering and scientific quantities change at a rate proportional to their current size: unconstrained bacterial colonies and spontaneous radioactive disintegration. Letting $Q(t)$ denote the quantity at time $t$, the **Malthusian** or **first-order growth/decay model** is *(Kohler & Johnson Sec. 2.4, pp. 42-45; AERC Day 05, p. 4)*:

$$\frac{dQ}{dt} = k Q, \qquad Q(0) = Q_0$$

> [!info] Half-life and doubling time
> For exponential decay $Q(t) = Q_0 e^{-kt}$ ($k > 0$), the **half-life** $\tau$ is the constant time required for any current amount $Q(t)$ to drop to $\tfrac{1}{2}Q(t)$. For exponential growth $P(t) = P_0 e^{kt}$ ($k > 0$), the **doubling time** $t_d$ is the constant time required to reach $2P(t)$.
>
> Formula: $\tau = \dfrac{\ln 2}{k} \approx \dfrac{0.6931}{k}$ (same formula for $t_d$ when $k > 0$)
>
> Units: time (s, min, h, days, or yr), which is the reciprocal unit of $k$.
>
> *(Kohler & Johnson Sec. 2.4, p. 45; AERC Day 05, p. 4)*

Separating variables gives $Q(t) = Q_0 e^{kt}$ ($k > 0$ for growth, $k < 0$ for decay). Because the ratio $Q(t_2)/Q(t_1) = e^{k(t_2 - t_1)}$ depends only on the elapsed interval $\Delta t = t_2 - t_1$, you can skip solving for $k$ explicitly by using the **ratio form**:

$$\frac{Q(t)}{Q_0} = \left(\frac{Q_1}{Q_0}\right)^{t / t_1}$$

Three important board-exam variations sit right beside the basic exponential model:

- **Continuous compounding:** If principal $P(t)$ earns nominal annual rate $r$ compounded continuously, then $\dfrac{dP}{dt} = rP$ and $P(t) = P_0 e^{rt}$ *(DE 2 Take-Home Day 15, item 68)*.
- **Constant harvesting or migration:** Adding a constant withdrawal rate $R$ produces the linear ODE $\dfrac{dP}{dt} = kP - R$ *(Kohler & Johnson Sec. 2.4, p. 43)*. Using an integrating factor from [[First-Order ODEs]] gives $P(t) = \dfrac{R}{k} + \left(P_0 - \dfrac{R}{k}\right)e^{kt}$. If $R = kP_0$, the population remains constant at equilibrium; if $R > kP_0$, the population goes extinct in finite time.
- **Radiocarbon dating:** Living tissue maintains a fixed ratio of Carbon-14 ($\tau \approx 5730\text{ yr}$). After death, Carbon-14 decays without replenishment, so measuring the remaining fraction $f = Q(t)/Q_0$ gives the specimen's age $t = -\dfrac{\tau}{\ln 2}\ln f$ *(Kohler & Johnson Sec. 2.4, p. 47)*.
- **Non-exponential (power-law) growth:** Read the problem wording carefully. If the rate is proportional to $\sqrt{P}$ rather than $P$, the ODE is $\dfrac{dP}{dt} = k\sqrt{P}$, which is separable and yields a **quadratic** function of time *(DE 2 Lecture Day 15, item 12)*.

> [!tip] Quick fact
> When a radioactive decay problem says **"90% is dissipated"** (or "90% decomposes"), the remaining fraction is $Q/Q_0 = 1 - 0.90 = 0.10$, not $0.90$. Always plug the **remaining** amount into $Q(t) = Q_0 e^{-kt}$.

![[afo-02-decay-and-cooling.webp|560]]
*Exponential decay and thermal relaxation: (a) radioactive decay with half-life $\tau = 38\text{ h}$ reaching 90% dissipation at $126.23\text{ h}$; (b) two-stage Newton cooling and warming trajectory for a thermometer moved outdoors at 9:00 a.m. and indoors at 9:10 a.m. Computed from DE 2 Lecture Day 15, item 16, and DE 2 Take-Home Day 15, item 3.*

> [!example] Worked Example 2. Population tripling time and radioactive 90% dissipation (DE 2 Lecture Day 15, items 15 and 16)
> **(a)** The rate of population growth of a country is proportional to the number of inhabitants. If the current population is $40\text{ million}$ and is expected to double in $25\text{ years}$, in how many years will the population be $3$ times the present?
> **(b)** A radioactive substance has a half-life of $38\text{ h}$. How long does it take for $90\%$ of the radioactivity to be dissipated?
>
> **Basis:** First-order exponential model $dQ/dt = kQ$; exact arithmetic kept through intermediate steps before final rounding.
>
> **Part (a): Population tripling time.**
> From $P(t) = P_0 e^{kt}$ with $P(25) = 2P_0$:
> $$2 = e^{25k} \implies k = \frac{\ln 2}{25} = 0.027726\text{ yr}^{-1}$$
> Set $P(t) = 3P_0$ (notice $P_0 = 40\text{ million}$ cancels out):
> $$3 = e^{kt} \implies t = \frac{\ln 3}{k} = 25\frac{\ln 3}{\ln 2}$$
> $$t = 25\left(\frac{1.098612}{0.693147}\right) = 39.62\text{ yr}$$
>
> **Part (b): Time for 90% radioactive dissipation.**
> Since $90\%$ is dissipated, $10\%$ remains ($Q/Q_0 = 0.10$). With half-life $\tau = 38\text{ h}$:
> $$k = \frac{\ln 2}{38\text{ h}} = 0.018241\text{ h}^{-1}$$
> Substitute $Q/Q_0 = 0.10$ into $Q/Q_0 = e^{-kt}$:
> $$0.10 = e^{-kt} \implies t = \frac{\ln 10}{k} = 38\frac{\ln 10}{\ln 2}$$
> $$t = 38\left(\frac{2.302585}{0.693147}\right) = 126.23\text{ h}$$
>
> > [!success] Answer
> > **(a)** $39.62\text{ yr}$ (Option C: $39.6\text{ yr}$). **(b)** $126.23\text{ h}$ (nearest printed choice Option C: $126.5\text{ h}$ due to intermediate rounding of $k$).[^rad-round]

> [!example] Worked Example 3. Non-exponential power-law population growth (DE 2 Lecture Day 15, item 12)
> The population in a certain city is $50{,}000$ and is increasing at a rate numerically equal to the square root of the population. What will the population be $20\text{ years}$ hence?
>
> **Basis:** Separable ODE $dP/dt = \sqrt{P}$ with $P(0) = 50{,}000$ and $t$ in years.
>
> **Step 1. Separate variables and integrate.**
> $$\frac{dP}{dt} = P^{1/2} \implies P^{-1/2}\,dP = dt$$
> $$2\sqrt{P} = t + C$$
>
> **Step 2. Apply the initial condition $P(0) = 50{,}000$.**
> $$C = 2\sqrt{50{,}000} = 447.2136$$
>
> **Step 3. Evaluate $P(20)$.**
> $$2\sqrt{P(20)} = 20 + 2\sqrt{50{,}000}$$
> $$\sqrt{P(20)} = 10 + \sqrt{50{,}000} = 10 + 223.6068 = 233.6068$$
> $$P(20) = (233.6068)^2 = 54{,}572.14 \approx 54{,}572$$
>
> > [!success] Answer
> > $54{,}572$ inhabitants (Option A).

### 2.2 Newton's law of cooling and heating

When a hot casting cools in a room or a cold thermometer warms indoors, heat transfers across its surface by convection at a rate proportional to the temperature difference between the object and its surroundings *(Kohler & Johnson Sec. 2.3, pp. 35-37)*. Because internal energy scales linearly with temperature ($dU = mc\,dT$), the object's temperature $T(t)$ (denoted $\Theta(t)$ in Kohler and Johnson) obeys a first-order linear ODE.

> [!info] Newton's law of cooling (and heating)
> The time rate of change of an object's temperature $T(t)$ is proportional to the difference between the ambient temperature $T_m(t)$ (denoted $S(t)$ in Kohler and Johnson) and the object's temperature $T(t)$:
>
> $$\frac{dT}{dt} = -k\bigl(T - T_m(t)\bigr) = k\bigl(T_m(t) - T\bigr), \qquad k > 0$$
>
> When the ambient temperature $T_m$ is constant, the exact solution with $T(0) = T_0$ is:
>
> $$T(t) = T_m + (T_0 - T_m)e^{-kt}$$
>
> Units: $T$ and $T_m$ in ${}^\circ\text{C}$, ${}^\circ\text{F}$, or $\text{K}$ (any consistent scale, because only differences enter); $k$ in $\text{time}^{-1}$.
>
> *(Kohler & Johnson Sec. 2.3, p. 36)*

Notice how the sign works automatically for both cooling and heating: if $T > T_m$, then $dT/dt < 0$ (cooling); if $T < T_m$, then $dT/dt > 0$ (heating). In both cases, $T(t)$ decays exponentially toward the stable equilibrium $T = T_m$.

Two board-exam extensions appear frequently:

- **Two-stage ambient shifts:** When an object is moved from one environment ($T_{m1}$) to another ($T_{m2}$) at time $t_1$, the heat-transfer constant $k$ stays the same (same object and surface area), while the initial condition for Stage 2 resets to $T(t_1)$ and the asymptote switches to $T_{m2}$ *(DE 2 Take-Home Day 15, item 3)*.
- **Variable ambient temperature $T_m(t)$:** If the room temperature drifts (for example, $T_m(t) = S_0 + \alpha t$ or $S_0 + A\sin\omega t$), the ODE is no longer separable. Rewrite it in standard linear form $T' + kT = k T_m(t)$ and solve with the integrating factor $\mu(t) = e^{kt}$ from [[First-Order ODEs]] *(Kohler & Johnson Sec. 2.3, p. 36)*.

> [!tip] Quick fact
> For constant $T_m$, equal time intervals produce equal **ratios** of the temperature difference $\Delta T = T - T_m$. If $\Delta T$ drops by a factor of $6/11$ in $5\text{ min}$, it drops by $(6/11)^2$ in $10\text{ min}$, without ever needing to compute $k$ numerically.

> [!example] Worked Example 4. Two-stage thermometer cooling and heating (DE 2 Take-Home Day 15, item 3)
> At 9:00 a.m., a thermometer reading $70{}^\circ\text{F}$ is taken outside where the temperature is $15{}^\circ\text{F}$. At 9:05 a.m., the thermometer reads $45{}^\circ\text{F}$. At 9:10 a.m., the thermometer is taken back indoors where the temperature is fixed at $70{}^\circ\text{F}$. Find the thermometer reading at 9:20 a.m.
>
> **Basis:** Newton's law of cooling/heating with constant $k$ across both stages; $T_m = 15{}^\circ\text{F}$ for $0 \le t \le 10\text{ min}$ and $T_m = 70{}^\circ\text{F}$ for $t \ge 10\text{ min}$.
>
> **Step 1. Find the decay factor over 5 minutes (Stage 1, outdoors).**
> Set $t = 0$ at 9:00 a.m. With $T_0 = 70{}^\circ\text{F}$ and $T_{m1} = 15{}^\circ\text{F}$:
> $$T(t) = 15 + (70 - 15)e^{-kt} = 15 + 55e^{-kt}$$
> At $t = 5\text{ min}$ (9:05 a.m.), $T(5) = 45{}^\circ\text{F}$:
> $$45 = 15 + 55e^{-5k} \implies e^{-5k} = \frac{30}{55} = \frac{6}{11}$$
> $$k = -\frac{1}{5}\ln\left(\frac{6}{11}\right) = 0.121227\text{ min}^{-1}$$
>
> **Step 2. Find the temperature at 9:10 a.m. ($t = 10\text{ min}$).**
> Because $e^{-10k} = (e^{-5k})^2 = (6/11)^2$:
> $$T(10) = 15 + 55\left(\frac{6}{11}\right)^2 = 15 + 55\left(\frac{36}{121}\right) = 15 + 16.3636 = 31.3636{}^\circ\text{F}$$
>
> **Step 3. Reset the cooling equation for Stage 2 (indoors, $T_{m2} = 70{}^\circ\text{F}$).**
> Let $\Delta t = t - 10$ be minutes elapsed after 9:10 a.m., with initial temperature $T_1 = 31.3636{}^\circ\text{F}$:
> $$T(10 + \Delta t) = 70 + (31.3636 - 70)e^{-k\Delta t} = 70 - 38.6364\,e^{-k\Delta t}$$
> At 9:20 a.m., $\Delta t = 10\text{ min}$, so $e^{-10k} = (6/11)^2 = 36/121$:
> $$T(20) = 70 - 38.6364\left(\frac{36}{121}\right) = 70 - 11.4951 = 58.5049{}^\circ\text{F}$$
>
> > [!success] Answer
> > $58.50{}^\circ\text{F}$ (matches Option A: $58.5{}^\circ\text{F}$).

## 3. Compartmental mixing, chemical kinetics, and logistic growth

### 3.1 Compartmental mixing and dilution (constant and variable volume)

A tank holds a liquid solution (water with dissolved salt, pollutant, or chemical reagent) that is **well stirred**, meaning any incoming solute disperses instantaneously so the tank concentration $c(t)$ is spatially uniform *(Kohler & Johnson Sec. 2.3, pp. 32-35)*. Conservation of solute mass over a control volume states that the rate of accumulation equals the mass rate in minus the mass rate out:

$$\frac{dQ}{dt} = \dot{m}_{\text{in}} - \dot{m}_{\text{out}} = r_i(t)\,c_i(t) - r_o(t)\frac{Q(t)}{V(t)}, \qquad Q(0) = Q_0$$

where $Q(t)$ is the total mass of solute in the tank (kg or lb), $r_i$ and $r_o$ are the volumetric inflow and outflow rates (L/min or gal/min), $c_i$ is the inflow concentration (kg/L or lb/gal), and $V(t)$ is the instantaneous liquid volume in the tank:

$$V(t) = V_0 + \int_0^t \bigl(r_i(s) - r_o(s)\bigr)\,ds$$

For constant flow rates $r_i$ and $r_o$, the volume is linear in time: $V(t) = V_0 + (r_i - r_o)t$. Rearranging gives the standard **first-order linear ODE** from [[First-Order ODEs]]:

$$\frac{dQ}{dt} + \frac{r_o}{V_0 + (r_i - r_o)t}Q = r_i c_i$$

- **Constant volume ($r_i = r_o = r$):** Then $V(t) = V_0$ is constant, the integrating factor is $\mu(t) = e^{(r/V_0)t}$, and the solution approaches the steady-state mass $Q_L = c_i V_0$ (for example, Kohler and Johnson's 1000-gal tank with $r = 5\text{ gal/min}$, $c_i = 0.2\text{ lb/gal}$, and $Q_0 = 20\text{ lb}$ gives $Q(t) = 200 - 180e^{-t/200}\text{ lb}$; it reaches within $1\%$ of $200\text{ lb}$ at $t = 899.96\text{ min}$) *(Kohler & Johnson Sec. 2.3, pp. 33-34)*.
- **Variable volume ($r_i \neq r_o$):** The integrating factor is a power of the volume function rather than an exponential:
  $$\mu(t) = \exp\left(\int \frac{r_o\,dt}{V_0 + (r_i - r_o)t}\right) = \bigl[V_0 + (r_i - r_o)t\bigr]^{\frac{r_o}{r_i - r_o}}$$
  If $r_i < r_o$, this equation holds only until the tank empties at $t_{\text{empty}} = V_0 / (r_o - r_i)$. If $r_i > r_o$, this equation holds until the tank overflows.

> [!tip] Quick fact
> Always track the **total mass of solute $Q(t)$** inside the ODE, not the concentration $c(t)$. Only after solving for $Q(t)$ do you divide by the instantaneous volume $V(t)$ to get concentration $c(t) = Q(t)/V(t)$ or percent concentration *(DE 2 Take-Home Day 15, item 10)*.

![[afo-03-mixing-and-logistic.webp|560]]
*Compartmental and bounded growth models: (a) variable-volume mixing tank salt mass $Q(t)$ and concentration $c(t) = Q(t)/(200 + t)$ for $r_i = 4\text{ L/min}$, $r_o = 3\text{ L/min}$, $c_i = 2\text{ kg/L}$; (b) Verhulst logistic solution family showing carrying capacity $P^* = 1000$ and maximum-growth inflection at $P^*/2 = 500$. Computed from DE 2 Lecture Day 15, item 20, and Kohler & Johnson Sec. 2.8.*

> [!example] Worked Example 5. Variable-volume brine mixing tank (DE 2 Lecture Day 15, items 20 and 19)
> **(a)** A tank initially contains $200\text{ L}$ of fresh water. Brine containing $2\text{ kg/L}$ of salt enters at $4\text{ L/min}$, and the well-stirred mixture leaves at $3\text{ L/min}$. Find the amount of salt in the tank after $30\text{ min}$.
> **(b)** In a second tank holding $100\text{ L}$ of brine with $50\text{ kg}$ of dissolved salt, pure water enters at $3\text{ L/min}$ while well-stirred brine leaves at $2\text{ L/min}$. How much salt remains after $1\text{ h}$?
>
> **Basis:** Well-stirred control volume; mass balance $dQ/dt = r_i c_i - r_o Q/V(t)$.
>
> **Part (a): Brine inflow with net volume increase.**
> Here $V_0 = 200\text{ L}$, $Q(0) = 0\text{ kg}$, $r_i = 4\text{ L/min}$, $c_i = 2\text{ kg/L}$, and $r_o = 3\text{ L/min}$.
> Instantaneous volume:
> $$V(t) = 200 + (4 - 3)t = 200 + t\text{ L}$$
> Assemble the linear ODE:
> $$\frac{dQ}{dt} + \frac{3}{200 + t}Q = (4\text{ L/min})(2\text{ kg/L}) = 8\text{ kg/min}$$
> Compute the integrating factor:
> $$\mu(t) = \exp\left(\int \frac{3\,dt}{200 + t}\right) = (200 + t)^3$$
> Multiply through and integrate:
> $$\frac{d}{dt}\bigl[(200 + t)^3 Q\bigr] = 8(200 + t)^3$$
> $$(200 + t)^3 Q = 2(200 + t)^4 + C$$
> Apply $Q(0) = 0$:
> $$0 = 2(200)^4 + C \implies C = -2(200)^4$$
> Solve for $Q(t)$ and evaluate at $t = 30\text{ min}$:
> $$Q(t) = 2(200 + t) - \frac{2(200)^4}{(200 + t)^3}$$
> $$Q(30) = 2(230) - \frac{2(200)^4}{(230)^3} = 460 - \frac{3.2\times 10^9}{1.2167\times 10^7} = 460 - 263.0065 = 196.99\text{ kg}$$
>
> **Part (b): Pure-water flushing ($c_i = 0$, separable).**
> Here $V(t) = 100 + (3 - 2)t = 100 + t\text{ L}$, $Q(0) = 50\text{ kg}$, and $r_i c_i = 0$:
> $$\frac{dQ}{dt} = -\frac{2}{100 + t}Q \implies \frac{dQ}{Q} = -\frac{2\,dt}{100 + t}$$
> $$\ln Q = -2\ln(100 + t) + C_1 \implies Q(t) = \frac{K}{(100 + t)^2}$$
> From $Q(0) = 50\text{ kg}$, $K = 50(100)^2$. At $t = 60\text{ min}$ ($1\text{ h}$):
> $$Q(60) = 50\left(\frac{100}{160}\right)^2 = 50(0.390625) = 19.53\text{ kg}$$
>
> > [!success] Answer
> > **(a)** $196.99\text{ kg}$ of salt (Option A). **(b)** $19.53\text{ kg}$ of salt (Option A).

### 3.2 First- and second-order chemical reaction kinetics

By the **law of mass action**, the rate of an elementary chemical reaction is proportional to the product of the concentrations of the unreacted species.

- **First-order reaction ($A \to B$):** A single reactant decomposes at a rate proportional to its remaining concentration or mass $C(t)$:
  $$\frac{dC}{dt} = -kC \implies C(t) = C_0 e^{-kt}$$
  This is mathematically identical to radioactive decay *(DE 2 Take-Home Day 15, item 20)*.
- **Second-order reaction ($A + B \to X$):** If initial reactant amounts are $a$ and $b$ and $X(t)$ is the amount of product formed at time $t$ (with $1:1$ stoichiometry), the remaining amounts are $(a - X)$ and $(b - X)$:
  $$\frac{dX}{dt} = k(a - X)(b - X), \qquad X(0) = 0$$
  For $a \neq b$, separating variables and applying partial fractions from [[Techniques of Integration]] gives:
  $$\frac{1}{a - b}\ln\left|\frac{b(a - X)}{a(b - X)}\right| = kt$$
  For $a = b$ (or a single-species bimolecular reaction $2A \to X$), $\dfrac{dX}{dt} = k(a - X)^2$ integrates directly to $\dfrac{1}{a - X} - \dfrac{1}{a} = kt$, so $X(t) = \dfrac{a^2 kt}{1 + akt}$ *(Kohler & Johnson Sec. 2.6, pp. 61-62)*.

### 3.3 Logistic (Verhulst) and Gompertz population models

Unconstrained exponential growth $P' = kP$ predicts infinite population because it assumes the per-capita growth rate $P'/P = k$ stays constant regardless of crowding. The **Verhulst (logistic) model** replaces $k$ with a linearly declining per-capita rate $r(1 - P/P^*)$ that drops to zero when $P$ reaches the environment's **carrying capacity** $P^*$ *(Kohler & Johnson Sec. 2.8, pp. 70-73)*.

> [!info] Verhulst logistic equation
> A population $P(t)$ with intrinsic growth rate $r > 0$ and carrying capacity $P^* > 0$ (denoted $P_e$ in Kohler and Johnson) satisfies:
>
> $$\frac{dP}{dt} = r\left(1 - \frac{P}{P^*}\right)P, \qquad P(0) = P_0$$
>
> Explicit solution:
>
> $$P(t) = \frac{P^* P_0}{P_0 + (P^* - P_0)e^{-rt}} = \frac{P^*}{1 + \left(\dfrac{P^* - P_0}{P_0}\right)e^{-rt}}$$
>
> *(Kohler & Johnson Sec. 2.8, pp. 70-72)*

The logistic equation is both separable (solved by partial fractions) and a **Bernoulli equation** with $n = 2$ (linearized by $v = P^{-1}$ in [[First-Order ODEs]]). Its qualitative geometry governs many board conceptual questions:

- **Equilibria:** $P = 0$ is unstable and $P = P^*$ is asymptotically stable; every trajectory with $P_0 > 0$ converges to $P^*$ as $t \to \infty$.
- **Point of inflection (maximum growth rate):** Differentiating $P' = rP - (r/P^*)P^2$ gives $P'' = r(1 - 2P/P^*)P'$. Thus $P'' = 0$ at $P = P^*/2$. Any curve starting at $0 < P_0 < P^*/2$ is concave up until $P = P^*/2$ and concave down thereafter. That inflection gives the S-curve its shape.
- **Constant harvesting or out-migration:** Subtracting a constant harvest rate $H$ gives $P' = r(1 - P/P^*)P - H$ *(Kohler & Johnson Sec. 2.8, p. 73)*. The maximum sustainable yield equals the peak growth rate $H_{\max} = rP^*/4$ at $P = P^*/2$. If $H > rP^*/4$, the quadratic right-hand side has no real roots, $P'(t) < 0$ everywhere, and the population drops to zero in finite time.

A closely related S-curve model used for tumor growth and technology adoption is the **Gompertz equation**:

$$\frac{dP}{dt} = rP\ln\left(\frac{K}{P}\right)$$

Substituting $u = \ln(K/P)$ converts it to the linear decay equation $u' = -ru$, whose solution is $P(t) = K\exp\!\bigl(-e^{-rt}\ln(K/P_0)\bigr)$. Unlike the symmetric logistic curve (inflection at $P^*/2$), the Gompertz curve reaches its maximum growth rate earlier, at $P = K/e \approx 0.368K$.

> [!example] Worked Example 6. Logistic population growth and equilibrium under out-migration (Kohler & Johnson Sec. 2.8, pp. 71-73)
> **(a)** A fish colony follows the logistic model $dP/dt = 0.08(1 - P/1000)P$ with $P(0) = 100$ and $t$ in years. Find the time required to reach the point of maximum growth rate ($P = 500$) and the time to reach $75\%$ of carrying capacity ($P = 750$).
> **(b)** A second colony (measured in units of $100{,}000$ individuals) obeys the logistic equation with constant out-migration $dP/dt = (1 - P)P - \tfrac{2}{9}$ with $P(0) = 2$ *(Kohler & Johnson Sec. 2.8, Example 1, p. 73)*. Find all equilibrium populations and determine $\lim_{t\to\infty} P(t)$ without solving the ODE.
>
> **Basis:** Standard logistic solution for Part (a); phase-line stability from [[ODE Fundamentals and Qualitative Analysis]] for Part (b).
>
> **Part (a): Times to $P = 500$ and $P = 750$.**
> With $r = 0.08\text{ yr}^{-1}$, $P^* = 1000$, and $P_0 = 100$, we have $(P^* - P_0)/P_0 = 9$, so:
> $$P(t) = \frac{1000}{1 + 9e^{-0.08t}}$$
> Set $P(t_1) = 500$:
> $$1 + 9e^{-0.08t_1} = \frac{1000}{500} = 2 \implies e^{-0.08t_1} = \frac{1}{9}$$
> $$t_1 = \frac{\ln 9}{0.08} = \frac{2.197225}{0.08} = 27.47\text{ yr}$$
> Set $P(t_2) = 750$:
> $$1 + 9e^{-0.08t_2} = \frac{1000}{750} = \frac{4}{3} \implies e^{-0.08t_2} = \frac{1}{27}$$
> $$t_2 = \frac{\ln 27}{0.08} = \frac{3.295837}{0.08} = 41.20\text{ yr}$$
>
> **Part (b): Equilibria and long-term limit under out-migration.**
> Set $dP/dt = 0$:
> $$P - P^2 - \frac{2}{9} = 0 \implies 9P^2 - 9P + 2 = 0 \implies (3P - 2)(3P - 1) = 0$$
> The nonnegative equilibria are $P = \tfrac{1}{3}$ and $P = \tfrac{2}{3}$. Testing signs of $P'$:
> - For $P > \tfrac{2}{3}$: $P' < 0$ (decreasing).
> - For $\tfrac{1}{3} < P < \tfrac{2}{3}$: $P' > 0$ (increasing).
> - For $0 < P < \tfrac{1}{3}$: $P' < 0$ (decreasing to extinction).
>
> Because $P(0) = 2 > \tfrac{2}{3}$, the population decreases monotonically and approaches the stable equilibrium $P = \tfrac{2}{3}$ without crossing it.
>
> > [!success] Answer
> > **(a)** $t = 27.47\text{ yr}$ to reach $P = 500$; $t = 41.20\text{ yr}$ to reach $P = 750$. **(b)** Equilibria at $P = \tfrac{1}{3}$ (unstable threshold) and $P = \tfrac{2}{3}$ (stable); $\lim_{t\to\infty} P(t) = \tfrac{2}{3}$ ($66{,}667$ individuals).

## 4. Mechanics: fluid drag, escape velocity, and hanging cables

### 4.1 Rectilinear motion with linear and quadratic fluid drag

In vacuum, a falling body obeys $m\,dv/dt = mg$ and accelerates without bound. In air or water, pressure and skin friction create a **drag force** that always opposes the velocity vector *(Kohler & Johnson Sec. 2.9, pp. 78-82)*. Two drag laws cover almost all board and textbook problems:

1. **Linear (viscous / Stokes) drag ($F_d = kv$):** Taking the direction of driving force (downward for a falling body, or forward for a motorboat with constant thrust $F$) as positive, Newton's second law $m\,dv/dt = \sum F$ gives a first-order linear ODE:
   $$m\frac{dv}{dt} = F_{\text{drive}} - kv \implies \frac{dv}{dt} + \frac{k}{m}v = \frac{F_{\text{drive}}}{m}$$
   For a falling body, $F_{\text{drive}} = mg$; for a powered boat or vehicle, $F_{\text{drive}} = F$. Solving with the integrating factor $\mu(t) = e^{(k/m)t}$ and initial velocity $v(0) = v_0$ yields:
   $$v(t) = v_T + (v_0 - v_T)e^{-(k/m)t}, \qquad v_T = \frac{F_{\text{drive}}}{k}$$
   Starting from rest ($v_0 = 0$), velocity builds up as $v(t) = v_T\bigl(1 - e^{-(k/m)t}\bigr)$ and approaches the **terminal velocity** $v_T = F_{\text{drive}}/k$ asymptotically *(Kohler & Johnson Sec. 2.9, p. 79)*. Integrating $dx/dt = v(t)$ from $0$ to $t$ gives the distance traveled from rest:
   $$x(t) = v_T\left[t - \frac{m}{k}\left(1 - e^{-(k/m)t}\right)\right]$$

2. **Quadratic (turbulent / aerodynamic) drag ($F_d = \kappa v^2$):** Because $v^2$ is always positive, you must attach the drag sign explicitly for each direction of motion *(Kohler & Johnson Sec. 2.9, pp. 79-83)*:
   - **Falling downward** ($v > 0$ downward): $m\dfrac{dv}{dt} = mg - \kappa v^2$, separable with terminal velocity $v_T = \sqrt{\dfrac{mg}{\kappa}}$. Starting from rest, $v(t) = v_T\tanh\!\left(\dfrac{gt}{v_T}\right)$.
   - **Rising upward** ($v > 0$ upward): both gravity and drag act downward, so $m\dfrac{dv}{dt} = -mg - \kappa v^2$, which integrates via $\arctan$ to give the time to peak height $t_m = \sqrt{\dfrac{m}{\kappa g}}\arctan\!\left(v_0\sqrt{\dfrac{\kappa}{mg}}\right)$ *(Kohler & Johnson Sec. 2.9, p. 80)*.
   - **Chain-rule trick ($v$ as a function of position $y$):** When a problem asks for maximum height or impact speed without asking for time, replace $\dfrac{dv}{dt} = v\dfrac{dv}{dy}$ *(Kohler & Johnson Sec. 2.9, pp. 82-83)*. For upward motion with quadratic drag, $m v\dfrac{dv}{dy} = -mg - \kappa v^2$ integrates directly to a logarithm; setting $v = 0$ gives maximum height $y_m = \dfrac{m}{2\kappa}\ln\!\left(1 + \dfrac{\kappa v_0^2}{mg}\right)$.

> [!tip] Quick fact
> In Philippine ME board problems on boats, cars, or falling objects, **weight $W$** (in N or lbf) is often given instead of mass $m$. Always convert $m = W/g$ ($g = 9.81\text{ m/s}^2$ or $32.2\text{ ft/s}^2$) before writing $m\,dv/dt = \sum F$.

![[afo-04-drag-and-catenary.webp|560]]
*First-order mechanics applications: (a) downward velocity $v(t)$ of a falling body from rest comparing vacuum, linear drag, and quadratic drag for the same terminal velocity $v_T = 40\text{ m/s}$; (b) free-body diagram of a uniform hanging cable segment $OP$ yielding the catenary differential equation. Data from Kohler & Johnson Sec. 2.9 and standard statics.*

> [!example] Worked Example 7. Motorboat with constant thrust and linear drag (DE 2 Lecture Day 15, item 22)
> A motorboat and its load weigh $2150\text{ N}$. The propeller exerts a constant forward thrust of $110\text{ N}$, and water resistance is numerically equal to $6.7v$ (in newtons), where $v$ is the speed in $\text{m/s}$. If the boat starts from rest, determine the speed and the distance traveled at the end of $10\text{ s}$.
>
> **Basis:** Newton's second law $m\,dv/dt = F - kv$ with $g = 9.81\text{ m/s}^2$ and $v(0) = 0$, $x(0) = 0$.
>
> **Step 1. Convert weight to mass and set up the linear ODE.**
> $$m = \frac{W}{g} = \frac{2150\text{ N}}{9.81\text{ m/s}^2} = 219.164\text{ kg}$$
> $$219.164\frac{dv}{dt} = 110 - 6.7v$$
> $$\frac{dv}{dt} + \frac{6.7}{219.164}v = \frac{110}{219.164}$$
> Here $k/m = 6.7 / 219.164 = 0.030571\text{ s}^{-1}$ and terminal velocity $v_T = F/k = 110 / 6.7 = 16.4179\text{ m/s}$.
>
> **Step 2. Solve for velocity $v(t)$ and evaluate at $t = 10\text{ s}$.**
> Using the linear-drag solution from rest, $v(t) = v_T\bigl(1 - e^{-(k/m)t}\bigr)$:
> $$v(10) = 16.4179\bigl(1 - e^{-(0.030571)(10)}\bigr)$$
> $$v(10) = 16.4179(1 - 0.73660) = 4.324\text{ m/s}$$
>
> **Step 3. Integrate $v(t)$ to find distance traveled $x(10)$.**
> $$x(t) = \int_0^t v_T\bigl(1 - e^{-(k/m)\tau}\bigr)\,d\tau = v_T\left[t - \frac{m}{k}\left(1 - e^{-(k/m)t}\right)\right]$$
> Substitute $t = 10\text{ s}$ and $m/k = 219.164 / 6.7 = 32.711\text{ s}$:
> $$x(10) = 16.4179\bigl[10 - 32.711(1 - 0.73660)\bigr]$$
> $$x(10) = 16.4179(10 - 8.6161) = 16.4179(1.3839) = 22.72\text{ m}$$
>
> > [!success] Answer
> > Speed $v(10) = 4.32\text{ m/s}$; distance traveled $x(10) = 22.72\text{ m}$ (matches Option A).

### 4.2 Variable gravity and escape velocity

For a spacecraft or high-altitude projectile, gravitational acceleration decreases with the square of the distance $r$ from the planet's center *(Kohler & Johnson Sec. 2.9, pp. 83-85)*. At the surface $r = R$, $GM/R^2 = g$, so Newton's law of universal gravitation gives $F_g = -GMm/r^2 = -mg R^2/r^2$. Writing acceleration as $v\,dv/dr$ turns the nonlinear second-order equation $d^2r/dt^2 = -gR^2/r^2$ into a separable first-order ODE:

$$v\frac{dv}{dr} = -\frac{gR^2}{r^2}, \qquad v(R) = v_0$$

Integrating from $(R, v_0)$ to $(r, v)$ yields the energy equation:

$$\frac{1}{2}v^2 - \frac{1}{2}v_0^2 = gR^2\left(\frac{1}{r} - \frac{1}{R}\right) \implies v^2 = v_0^2 - 2gR + \frac{2gR^2}{r}$$

> [!info] Escape velocity
> The **escape velocity** $v_{\text{esc}}$ is the minimum launch speed from a planet's surface (radius $R$, surface gravity $g$, neglecting drag) required for a projectile to move outward indefinitely so that $v \to 0$ as $r \to \infty$:
>
> $$v_{\text{esc}} = \sqrt{2gR}$$
>
> Units: consistent length and time units ($\text{m/s}$, $\text{ft/s}$, or $\text{mi/s}$). Always convert $g$ and $R$ to the same length unit before taking the square root.
>
> *(Kohler & Johnson Sec. 2.9, pp. 84-85; DE 2 Lecture Day 15, item 26)*

> [!example] Worked Example 8. Lunar escape velocity (DE 2 Lecture Day 15, item 26)
> The radius of the Moon is $1080\text{ miles}$, and the gravitational acceleration at the Moon's surface is $0.165$ times Earth's surface gravitational acceleration. Determine the escape velocity from the Moon in miles per second.
>
> **Basis:** Variable-gravity ODE $v\,dv/dr = -g_m R_m^2 / r^2$ yielding $v_{\text{esc}} = \sqrt{2g_m R_m}$; Earth surface gravity $g_e = 32.2\text{ ft/s}^2$; $1\text{ mi} = 5280\text{ ft}$.
>
> **Step 1. Convert lunar surface gravity to $\text{mi/s}^2$.**
> $$g_m = 0.165 \times 32.2\text{ ft/s}^2 = 5.313\text{ ft/s}^2$$
> $$g_m = \frac{5.313\text{ ft/s}^2}{5280\text{ ft/mi}} = 1.00625 \times 10^{-3}\text{ mi/s}^2$$
>
> **Step 2. Compute $v_{\text{esc}} = \sqrt{2g_m R_m}$.**
> $$v_{\text{esc}} = \sqrt{2\bigl(1.00625 \times 10^{-3}\text{ mi/s}^2\bigr)(1080\text{ mi})}$$
> $$v_{\text{esc}} = \sqrt{2.1735\text{ mi}^2/\text{s}^2} = 1.474\text{ mi/s}$$
>
> > [!success] Answer
> > $1.47\text{ mi/s}$ (Option A).

### 4.3 Hanging cables: parabolic cable versus catenary

Consider a flexible, inextensible cable hanging under its own weight from two supports, with lowest point $O$ on the $y$-axis (Figure 4b). Isolating the segment $OP$ of arc length $s$ gives horizontal tension $H$ at $O$, tangent tension $T$ at angle $\theta$ at $P(x, y)$, and downward weight $W$. Force equilibrium gives $T\cos\theta = H$ and $T\sin\theta = W$, so the slope satisfies:

$$\frac{dy}{dx} = \tan\theta = \frac{W}{H}$$

Two distinct curves arise depending on how the weight is distributed:

- **Parabolic cable (suspension bridge deck):** When the load is uniform per unit **horizontal** distance ($W = w_0 x$), then $\dfrac{dy}{dx} = \dfrac{w_0}{H}x$, which integrates directly to the parabola $y = \dfrac{w_0}{2H}x^2 + y_0$.
- **Catenary (uniform self-weight cable):** When the weight is uniform per unit **arc length** ($W = ws$), then $\dfrac{dy}{dx} = \dfrac{w}{H}s$. Differentiating with respect to $x$ and using $\dfrac{ds}{dx} = \sqrt{1 + (dy/dx)^2}$ produces a first-order separable ODE in the slope $p = dy/dx$:
  $$\frac{dp}{dx} = \frac{w}{H}\sqrt{1 + p^2} = \frac{1}{a}\sqrt{1 + p^2}, \qquad a = \frac{H}{w}$$
  Separating and integrating with $p(0) = 0$ gives $\sinh^{-1}(p) = x/a$, so $p = \dfrac{dy}{dx} = \sinh(x/a)$. Integrating once more with $y(0) = a$ yields the **catenary equation**:
  $$y = a\cosh\left(\frac{x}{a}\right), \qquad s = a\sinh\left(\frac{x}{a}\right), \qquad T = wy$$

> [!tip] Quick fact
> A cable supporting a uniform **horizontal** load (like a bridge deck) hangs in a **parabola**; a cable supporting only its **own uniform weight per unit length** hangs in a **catenary** $y = a\cosh(x/a)$ with parameter $a = H/w$.

## 5. Fluid mechanics: Torricelli's law and draining tanks

### 5.1 Volume conservation and Torricelli's efflux law

When water drains from an open tank through a small orifice of area $A_0$ at depth $h$ below the free surface, Bernoulli's equation (energy conservation between the free surface and the exiting jet) predicts an ideal efflux velocity $v_{\text{ideal}} = \sqrt{2gh}$. Real orifices contract the jet (vena contracta) and incur viscous head loss, reducing the discharge by an empirical **discharge coefficient** $C_d$ (typically $C_d \approx 0.60$ to $0.62$ for a sharp-edged circular orifice).

> [!info] Torricelli's draining-tank ODE
> Equating the rate of volume loss in the tank $-A_s(h)\,dh/dt$ to the volumetric discharge rate $Q_{\text{out}} = C_d A_0 \sqrt{2gh}$ gives the separable first-order ODE:
>
> $$A_s(h)\frac{dh}{dt} = -C_d A_0 \sqrt{2gh}$$
>
> where $A_s(h)$ is the horizontal cross-sectional area of the liquid surface at depth $h$ above the orifice, $A_0$ is the orifice area, $C_d$ is the discharge coefficient ($C_d = 1$ ideal, $C_d \approx 0.6$ sharp-edged orifice), and $g = 9.81\text{ m/s}^2$ ($32.2\text{ ft/s}^2$).
>
> *(Standard fluid-mechanics ODE; tested in DE 2 Lecture Day 15, item 23, and DE 2 Take-Home Day 15, item 38)*

Separating variables gives the exact time to drain from initial depth $h_1$ to final depth $h_2$:

$$t = \frac{1}{C_d A_0 \sqrt{2g}} \int_{h_2}^{h_1} \frac{A_s(h)}{\sqrt{h}}\,dh$$

Three tank geometries account for nearly all board problems:

| Tank geometry | Surface area $A_s(h)$ | Time to drain completely from $h_1$ to $0$ |
|---|---|---|
| Vertical cylinder (radius $R$) | $\pi R^2$ (constant) | $t_{\text{empty}} = \dfrac{2A_s\sqrt{h_1}}{C_d A_0\sqrt{2g}} = \dfrac{R^2}{C_d r_0^2}\sqrt{\dfrac{2h_1}{g}}$ |
| Inverted circular cone (top radius $R$, height $H$) | $\pi\left(\dfrac{R}{H}h\right)^2$ | $t_{\text{empty}} = \dfrac{2R^2}{5 C_d r_0^2}\sqrt{\dfrac{2H}{g}}$ (when full, $h_1 = H$) |
| Sphere (radius $R$, orifice at bottom) | $\pi(2Rh - h^2)$ | $t_{\text{empty}} = \dfrac{16 R^{5/2}}{15 C_d r_0^2 \sqrt{g}}$ (when full, $h_1 = 2R$) |

> [!warning] Board convention on $C_d$ for draining tanks
> Watch the printed choices carefully when a board problem omits $C_d$. In some Philippine ME board items (such as *DE 2 Lecture Day 15, item 23*), the stem does not state $C_d$, yet the official keyed answer uses the sharp-edged orifice convention $C_d = 0.6$ (multiplying the ideal time by $1/0.6 = 5/3$). Always check $C_d = 1.0$ first; if the result is $0.6$ times one of the choices, the problem assumed $C_d = 0.6$.[^torricelli-cd]

![[afo-05-torricelli-draining.webp|560]]
*Torricelli's law for a draining spherical tank: (a) cross-section showing surface radius $r_s = \sqrt{2Rh - h^2}$ at depth $h$ above a bottom orifice of radius $r_0$; (b) depth-versus-time curves for $R = 1.0\text{ m}$ and $r_0 = 5\text{ cm}$ comparing ideal ($C_d = 1.0$) and sharp-edged ($C_d = 0.6$) discharge. Computed from DE 2 Lecture Day 15, item 23.*

> [!example] Worked Example 9. Draining a spherical tank: full emptying and half-empty times (DE 2 Lecture Day 15, item 23; DE 2 Take-Home Day 15, item 38)
> **(a)** A spherical tank of radius $R = 100\text{ cm}$ is full of water and has a circular orifice of radius $r_0 = 5\text{ cm}$ at the bottom. Determine the time in minutes for the tank to empty completely using the sharp-edged orifice coefficient $C_d = 0.6$.
> **(b)** A spherical tank with inner diameter $2\text{ m}$ ($R = 1\text{ m}$) is full of water and drains through a $1\text{ cm}$ diameter hole ($r_0 = 0.5\text{ cm}$) at the bottom with $dV/dt = -0.6 A_0 \sqrt{2gh}$. When will the tank be half empty?
>
> **Basis:** Torricelli's law $A_s(h)\,dh/dt = -C_d A_0 \sqrt{2gh}$ with $A_s(h) = \pi(2Rh - h^2)$, $A_0 = \pi r_0^2$, $C_d = 0.6$, and $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Set up the general integral for a spherical tank.**
> From the right triangle in Figure 5a, $r_s^2 = R^2 - (h - R)^2 = 2Rh - h^2$, so $A_s(h) = \pi(2Rh - h^2)$. Substituting $A_s(h)$ and $A_0 = \pi r_0^2$ cancels $\pi$:
> $$\frac{2Rh - h^2}{\sqrt{h}}\,dh = -C_d r_0^2 \sqrt{2g}\,dt$$
> $$\left(2R h^{1/2} - h^{3/2}\right)dh = -C_d r_0^2 \sqrt{2g}\,dt$$
> Antiderivative of the left side:
> $$F(h) = \frac{4}{3}R h^{3/2} - \frac{2}{5}h^{5/2}$$
>
> **Part (a): Full emptying from $h_1 = 2R = 2.0\text{ m}$ to $h_2 = 0$ ($r_0 = 0.05\text{ m}$).**
> Evaluate $F(2R) - F(0)$:
> $$F(2R) = \frac{4}{3}R(2R)^{3/2} - \frac{2}{5}(2R)^{5/2} = (2R)^{5/2}\left(\frac{2}{3} - \frac{2}{5}\right) = \frac{4}{15}(2R)^{5/2} = \frac{16\sqrt{2}}{15}R^{5/2}$$
> Divide by $C_d r_0^2 \sqrt{2g}$ (notice $\sqrt{2}$ cancels cleanly):
> $$t_{\text{empty}} = \frac{16 R^{5/2}}{15 C_d r_0^2 \sqrt{g}} = \frac{16 (1.0\text{ m})^{5/2}}{15 (0.6)(0.05\text{ m})^2 \sqrt{9.81\text{ m/s}^2}}$$
> $$t_{\text{empty}} = \frac{16}{(0.0225)(3.13209)} = 227.04\text{ s} = 3.784\text{ min}$$
> (For reference, the ideal $C_d = 1.0$ time would be $136.22\text{ s} = 2.27\text{ min}$.)
>
> **Part (b): Half-empty from $h_1 = 2R = 2.0\text{ m}$ to $h_2 = R = 1.0\text{ m}$ ($r_0 = 0.005\text{ m}$).**
> Evaluate $F(2R) - F(R)$:
> $$F(2R) - F(R) = R^{5/2}\left(\frac{16\sqrt{2}}{15} - \left[\frac{4}{3} - \frac{2}{5}\right]\right) = R^{5/2}\left(\frac{16\sqrt{2} - 14}{15}\right) = 1.0^{5/2}(0.575161) = 0.575161\text{ m}^{5/2}$$
> Divide by $C_d r_0^2 \sqrt{2g}$:
> $$t_{\text{half}} = \frac{0.575161\text{ m}^{5/2}}{(0.6)(0.005\text{ m})^2 \sqrt{2(9.81\text{ m/s}^2)}} = \frac{0.575161}{(1.5\times 10^{-5})(4.42945)} = 8656.6\text{ s} = 144.28\text{ min}$$
>
> > [!success] Answer
> > **(a)** $3.78\text{ min}$ (Option B: $3.79\text{ min}$, using $g = 9.8\text{ m/s}^2$ gives $3.786\text{ min}$). **(b)** $144.3\text{ min}$ (Option A: $144\text{ min}$).[^torricelli-cd]

## 6. Electrical systems: RL and RC series circuits

### 6.1 Series RL circuit

In a single-loop series circuit containing an inductor $L$ (henries, H), a resistor $R$ (ohms, $\Omega$), and an applied emf $E(t)$ (volts, V), the voltage drop across the resistor is $v_R = R i$ and the voltage drop across the inductor is $v_L = L\dfrac{di}{dt}$. Applying **Kirchhoff's voltage law (KVL)** around the closed loop yields a first-order linear ODE for the current $i(t)$ (amperes, A):

$$L\frac{di}{dt} + R i = E(t) \implies \frac{di}{dt} + \frac{R}{L}i = \frac{E(t)}{L}$$

> [!info] Series RL circuit response and time constant
> For a constant resistance $R$, constant inductance $L$, and constant DC emf $E$ with zero initial current $i(0) = 0$:
>
> $$i(t) = \frac{E}{R}\left(1 - e^{-(R/L)t}\right) = I_{\infty}\left(1 - e^{-t/\tau}\right)$$
>
> where $I_{\infty} = E/R$ is the **steady-state current** and $\tau = L/R$ (seconds) is the **inductive time constant**.
>
> *(Standard circuit ODE; tested in DE 2 Lecture Day 15, items 24 and 25, and DE 2 Take-Home Day 15, items 1 and 16)*

Two important extensions appear on the board exam:

- **Variable resistance $R(t)$:** When $R$ varies with time (for example, $R(t) = 2/(t+20)$), the formula $I_\infty(1 - e^{-Rt/L})$ does not apply. Put the ODE in standard linear form $\dfrac{di}{dt} + \dfrac{R(t)}{L}i = \dfrac{E(t)}{L}$ and compute the integrating factor $\mu(t) = \exp\!\left(\int \dfrac{R(t)}{L}\,dt\right)$ directly *(DE 2 Lecture Day 15, item 24)*.
- **Sinusoidal AC forcing $E(t) = E_0 \sin(\omega t)$:** Solving $L\dfrac{di}{dt} + R i = E_0\sin(\omega t)$ with $i(0) = 0$ decomposes $i(t)$ into a **steady-state AC current** plus a decaying **transient term** *(DE 2 Take-Home Day 15, items 16 and 44)*:
  $$i(t) = \frac{E_0}{R^2 + (\omega L)^2}\left(R\sin\omega t - \omega L\cos\omega t + \omega L\,e^{-(R/L)t}\right)$$
  The steady-state amplitude is $I_{\max} = \dfrac{E_0}{\sqrt{R^2 + (\omega L)^2}} = \dfrac{E_0}{Z}$, where $Z = \sqrt{R^2 + (\omega L)^2}$ is the AC impedance.

### 6.2 Series RC circuit

In a series loop containing a resistor $R$ ($\Omega$), a capacitor $C$ (farads, F), and an emf $E(t)$ (V), the voltage drops are $v_R = R i = R\dfrac{dq}{dt}$ and $v_C = \dfrac{q}{C}$, where $q(t)$ is the capacitor charge (coulombs, C) and $i(t) = dq/dt$. Kirchhoff's voltage law gives a first-order linear ODE for charge $q(t)$:

$$R\frac{dq}{dt} + \frac{1}{C}q = E(t) \implies \frac{dq}{dt} + \frac{1}{RC}q = \frac{E(t)}{R}$$

- **Charging from uncharged state ($q(0) = 0$, constant DC emf $E$):** Solving with integrating factor $\mu(t) = e^{t/(RC)}$ gives:
  $$q(t) = CE\left(1 - e^{-t/(RC)}\right), \qquad i(t) = \frac{dq}{dt} = \frac{E}{R}e^{-t/(RC)}$$
  Here $\tau = RC$ (seconds) is the **capacitive time constant**. Notice the physical contrast with the RL circuit: at $t = 0^+$, an uncharged capacitor acts like a short circuit ($i(0^+) = E/R$), and as $t \to \infty$ it charges to $q_\infty = CE$ and blocks DC current ($i \to 0$).
- **Discharging ($E = 0$, initial charge $q(0) = q_0$):** Both charge and current decay exponentially as $q(t) = q_0 e^{-t/(RC)}$ and $|i(t)| = \dfrac{q_0}{RC}e^{-t/(RC)}$.
- **Direct current ODE for constant DC $E$:** Differentiating $R\dfrac{dq}{dt} + \dfrac{q}{C} = E$ with respect to $t$ gives $R\dfrac{di}{dt} + \dfrac{1}{C}i = 0$, so $i(t) = i(0)e^{-t/(RC)}$ for any given initial current $i(0)$.

> [!tip] Quick fact
> Memorize the universal first-order transient milestones for both RL ($\tau = L/R$) and RC ($\tau = RC$) DC step responses: at $t = 1\tau$, a rising response reaches **$63.2\%$** of steady state ($1 - e^{-1}$); at $t = 3\tau$, **$95.0\%$**; and at $t = 5\tau$, **$99.3\%$** (effectively steady state).

![[afo-06-rl-rc-circuits.webp|560]]
*First-order electrical transients: (a) series RL and RC Kirchhoff voltage loops with their governing ODEs and time constants; (b) normalized rising ($1 - e^{-t/\tau}$) and decaying ($e^{-t/\tau}$) DC step responses marked at $1\tau$, $3\tau$, and $5\tau$.*

> [!example] Worked Example 10. Series RL circuits with constant and variable resistance (DE 2 Lecture Day 15, items 25 and 24)
> **(a)** A resistance $R = 10\,\Omega$ and an inductance $L = 2\text{ H}$ are connected in series with a constant emf $E = 100\text{ V}$. Assuming $i(0) = 0$, find the current at $t = 0.02\text{ s}$.
> **(b)** An inductance $L = 2\text{ H}$ and a time-varying resistance $R(t) = \dfrac{2}{t + 20}\,\Omega$ are connected in series with a constant emf $E$. If $i(0) = 0$, determine $E$ so that $i(4) = 100\text{ A}$.
>
> **Basis:** KVL for series RL loop, $L\,di/dt + R(t)i = E$.
>
> **Part (a): Constant $R = 10\,\Omega$, $L = 2\text{ H}$, $E = 100\text{ V}$.**
> Time constant and steady-state current:
> $$\tau = \frac{L}{R} = \frac{2\text{ H}}{10\,\Omega} = 0.2\text{ s}, \qquad I_\infty = \frac{E}{R} = \frac{100\text{ V}}{10\,\Omega} = 10\text{ A}$$
> Evaluate $i(0.02)$:
> $$i(0.02) = 10\left(1 - e^{-0.02/0.2}\right) = 10\left(1 - e^{-0.1}\right) = 10(1 - 0.904837) = 0.9516\text{ A}$$
>
> **Part (b): Variable resistance $R(t) = 2/(t + 20)\,\Omega$.**
> Write the ODE in standard linear form:
> $$2\frac{di}{dt} + \frac{2}{t + 20}i = E \implies \frac{di}{dt} + \frac{1}{t + 20}i = \frac{E}{2}$$
> Integrating factor:
> $$\mu(t) = \exp\left(\int \frac{dt}{t + 20}\right) = t + 20$$
> Multiply through and integrate:
> $$\frac{d}{dt}\bigl[(t + 20)i\bigr] = \frac{E}{2}(t + 20)$$
> $$(t + 20)i = \frac{E}{4}(t + 20)^2 + C$$
> Apply $i(0) = 0$:
> $$0 = \frac{E}{4}(20)^2 + C \implies C = -100E$$
> Solve for $i(t)$ and impose $i(4) = 100\text{ A}$:
> $$i(t) = \frac{E}{4(t + 20)}\bigl[(t + 20)^2 - 400\bigr]$$
> $$100 = \frac{E}{4(24)}\bigl(24^2 - 400\bigr) = \frac{E}{96}(576 - 400) = \frac{176}{96}E = \frac{11}{6}E$$
> $$E = \frac{600}{11} = 54.55\text{ V}$$
>
> > [!success] Answer
> > **(a)** $0.952\text{ A}$ (Option A: $0.951\text{ A}$). **(b)** $54.55\text{ V}$ (Option A: $54.5\text{ V}$).

> [!example] Worked Example 11. Sinusoidal AC RL circuit and RC charging response (DE 2 Take-Home Day 15, item 16; standard RC board format)
> **(a)** An inductance $L = 2\text{ H}$ and a resistance $R = 20\,\Omega$ are connected in series with a sinusoidal emf $E(t) = 100\sin(150t)\text{ V}$ (with $\omega = 150\text{ rad/s}$). Assuming $i(0) = 0$, find the current at $t = 0.01\text{ s}$.
> **(b)** *(Board-format RC example)* A resistor $R = 2000\,\Omega$ and an initially uncharged capacitor $C = 50\,\mu\text{F}$ are connected in series with a $100\text{ V}$ DC source. Find the charge $q(0.1)$ and current $i(0.1)$ at $t = 0.1\text{ s}$.[^rc-misprint]
>
> **Basis:** Linear first-order circuit ODEs; calculator in **radians** for $\sin(\omega t)$ and $\cos(\omega t)$.
>
> **Part (a): AC RL circuit at $t = 0.01\text{ s}$.**
> Compute $\omega L$, $R/L$, and $Z^2 = R^2 + (\omega L)^2$:
> $$\omega L = (150\text{ rad/s})(2\text{ H}) = 300\,\Omega, \qquad \frac{R}{L} = \frac{20\,\Omega}{2\text{ H}} = 10\text{ s}^{-1}$$
> $$Z^2 = 20^2 + 300^2 = 400 + 90{,}000 = 90{,}400\,\Omega^2$$
> At $t = 0.01\text{ s}$, $\omega t = 1.5\text{ rad}$ and $(R/L)t = 0.1$:
> $$\sin(1.5) = 0.997495, \qquad \cos(1.5) = 0.070737, \qquad e^{-0.1} = 0.904837$$
> Substitute into $i(t) = \dfrac{E_0}{Z^2}\bigl(R\sin\omega t - \omega L\cos\omega t + \omega L\,e^{-(R/L)t}\bigr)$:
> $$i(0.01) = \frac{100}{90{,}400}\bigl[20(0.997495) - 300(0.070737) + 300(0.904837)\bigr]$$
> $$i(0.01) = \frac{100}{90{,}400}(19.950 - 21.221 + 271.451) = \frac{100}{90{,}400}(270.180) = 0.2989\text{ A}$$
>
> **Part (b): DC RC circuit at $t = 0.1\text{ s}$.**
> Time constant $\tau = RC = (2000\,\Omega)(50 \times 10^{-6}\text{ F}) = 0.1\text{ s}$, so $t/\tau = 1$:
> $$q(0.1) = CE\left(1 - e^{-1}\right) = (50 \times 10^{-6}\text{ F})(100\text{ V})(0.63212) = 3.16 \times 10^{-3}\text{ C} = 3.16\text{ mC}$$
> $$i(0.1) = \frac{E}{R}e^{-1} = \left(\frac{100\text{ V}}{2000\,\Omega}\right)(0.36788) = 0.01839\text{ A} = 18.39\text{ mA}$$
>
> > [!success] Answer
> > **(a)** $i(0.01) = 0.299\text{ A}$ (Option A: $0.30\text{ A}$). **(b)** $q(0.1) = 3.16\text{ mC}$; $i(0.1) = 18.39\text{ mA}$.

## 7. Self-checks

> [!question]- 1. Why must you eliminate the arbitrary constant $C$ before replacing $y'$ with $-1/y'$ when finding orthogonal trajectories?
> > [!success]- Answer
> > Keeping $C$ fixes a single curve from the given family, so $-1/y'$ only describes slopes perpendicular to that one curve. Eliminating $C$ expresses the slope $y' = f(x, y)$ purely in terms of coordinates $(x, y)$ for every member of the family simultaneously.

> [!question]- 2. A radioactive isotope has a half-life of $20\text{ days}$. How many days does it take for $75\%$ of the original sample to decay, and why can you answer without using a calculator?
> > [!success]- Answer
> > $75\%$ decayed means $25\% = \tfrac{1}{4} = \left(\tfrac{1}{2}\right)^2$ remains. That is exactly $2$ half-lives, so $t = 2 \times 20 = 40\text{ days}$.

> [!question]- 3. A hot metal block cools from $100{}^\circ\text{C}$ to $70{}^\circ\text{C}$ in $10\text{ min}$ inside a $20{}^\circ\text{C}$ room. Will it cool from $70{}^\circ\text{C}$ to $40{}^\circ\text{C}$ in the next $10\text{ min}$?
> > [!success]- Answer
> > No, it will take longer than $10\text{ min}$. In the first $10\text{ min}$, the temperature difference dropped from $80{}^\circ\text{C}$ to $50{}^\circ\text{C}$ (ratio $5/8$). In the next $10\text{ min}$, $\Delta T$ drops by the same ratio to $50(5/8) = 31.25{}^\circ\text{C}$, so $T(20) = 20 + 31.25 = 51.25{}^\circ\text{C} > 40{}^\circ\text{C}$.

> [!question]- 4. In a well-stirred tank with $r_i = 4\text{ L/min}$ (concentration $2\text{ kg/L}$) and $r_o = 3\text{ L/min}$, does the total salt mass $Q(t)$ approach a finite limit as $t \to \infty$ (assuming an infinitely tall tank)? What about the concentration $c(t)$?
> > [!success]- Answer
> > The total salt mass $Q(t)$ grows without bound because the liquid volume $V(t) = V_0 + t$ grows indefinitely. However, the concentration $c(t) = Q(t)/V(t)$ approaches the finite inflow concentration $2\text{ kg/L}$.

> [!question]- 5. A fish population follows the logistic model $P' = 0.1(1 - P/2000)P$. At what population $P$ is the number of new fish added per year maximized, and what is the maximum sustainable constant harvest rate $H_{\max}$?
> > [!success]- Answer
> > The growth rate $P'$ is maximized at half the carrying capacity, $P = P^*/2 = 1000$. The maximum sustainable harvest rate equals that peak growth rate: $H_{\max} = rP^*/4 = (0.1)(2000)/4 = 50\text{ fish/yr}$.

> [!question]- 6. If you double the radius of a draining orifice ($r_0 \to 2r_0$) on the bottom of a tank, by what factor does the emptying time change?
> > [!success]- Answer
> > Emptying time is inversely proportional to orifice area $A_0 = \pi r_0^2$. Doubling $r_0$ quadruples $A_0$ and reduces the emptying time to $1/4$ of its original value.

> [!question]- 7. At the instant $t = 0^+$ when a DC switch closes on an uncharged series RC circuit versus an unenergized series RL circuit, which component initially blocks current and which initially passes maximum current?
> > [!success]- Answer
> > The inductor resists sudden changes in current, so the RL circuit starts at $i(0^+) = 0$ and builds toward $E/R$. The uncharged capacitor has zero initial voltage ($v_C(0^+) = 0$), so the RC circuit starts at maximum current $i(0^+) = E/R$ and decays toward $0$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Exponential growth, decay, half-life, and continuous compounding
- **Spot it:** Keywords "proportional to the amount present", "half-life", "doubles in $t_1$ years", "radioactive", or "compounded continuously".
- **3-Minute Steps:**
  1. Write the ratio directly: $\dfrac{Q_2}{Q_0} = \left(\dfrac{Q_1}{Q_0}\right)^{t_2/t_1}$ (or $Q_2/Q_0 = (1/2)^{t_2/\tau}$ for half-life).
  2. Solve for unknown time $t_2 = t_1 \dfrac{\ln(Q_2/Q_0)}{\ln(Q_1/Q_0)}$ in one calculator line (avoid rounding $k$ midway).
  3. If the stem says "rate equals $\sqrt{P}$", switch immediately to separable power-law integration $2\sqrt{P} = t + C$.
- **Traps and conventions:** "90% dissipated" means $Q_2/Q_0 = 0.10$, not $0.90$. Keep $k$ unrounded in calculator memory.
- **Sanity check:** Tripling time is always $1.585 \times$ doubling time ($\ln 3 / \ln 2 \approx 1.585$); $90\%$ decay is always $3.322 \times$ half-life ($\ln 10 / \ln 2 \approx 3.322$).

### Pattern 2: Newton's law of cooling and heating (single- and two-stage)
- **Spot it:** "thermometer", "coffee", "metal casting", "brought into a room", or "taken outside".
- **3-Minute Steps:**
  1. Form excess temperatures $\Delta T = T - T_m$ for every given reading.
  2. Use the ratio identity $\dfrac{T(t) - T_m}{T_0 - T_m} = \left(\dfrac{T_1 - T_m}{T_0 - T_m}\right)^{t/t_1}$.
  3. For a two-stage room transfer, find $T(t_{\text{move}})$ from Stage 1, reset $T_0 \leftarrow T(t_{\text{move}})$ and $T_m \leftarrow T_{m2}$, and reuse the same decay factor $e^{-k\Delta t}$.
- **Traps and conventions:** Never take the ratio of raw temperatures $T/T_0$; always subtract $T_m$ first.
- **Sanity check:** $T(t)$ stays strictly between $T_0$ and $T_m$ and approaches $T_m$ monotonically.

### Pattern 3: Constant- and variable-volume mixing tanks
- **Spot it:** "tank contains $V_0$ L of brine", "enters at $r_i$ L/min", "well-stirred mixture leaves at $r_o$ L/min".
- **3-Minute Steps:**
  1. Write $V(t) = V_0 + (r_i - r_o)t$.
  2. Set up $\dfrac{dQ}{dt} + \dfrac{r_o}{V(t)}Q = r_i c_i$.
  3. If $c_i = 0$ (pure water entering), separate variables immediately; otherwise use $\mu(t) = V(t)^{r_o/(r_i - r_o)}$ (or $e^{(r/V_0)t}$ if $r_i = r_o$).
  4. Apply $Q(0) = Q_0$, evaluate $Q(t_{\text{target}})$, and divide by $V(t_{\text{target}})$ only if concentration or percentage is requested.
- **Traps and conventions:** Mixing liters and gallons, or forgetting to convert "50% salt solution" into $Q_0 = 0.50 V_0$.
- **Sanity check:** Concentration $Q(t)/V(t)$ must lie between initial concentration $Q_0/V_0$ and inflow concentration $c_i$.

### Pattern 4: Linear drag (falling body / motorboat) and escape velocity
- **Spot it:** "medium offering resistance $kv$", "propeller force", "terminal velocity", or "escape velocity from planet/Moon".
- **3-Minute Steps:**
  1. Convert weight to mass ($m = W/g$) and compute $v_T = F/k$ (or $mg/k$).
  2. Evaluate $v(t) = v_T(1 - e^{-kt/m})$ from rest; if distance is asked, compute $x(t) = v_T\bigl[t - (m/k)(1 - e^{-kt/m})\bigr]$.
  3. For escape velocity, match length units of $g$ and $R$, then compute $v_{\text{esc}} = \sqrt{2gR}$.
- **Traps and conventions:** Using weight $W$ directly as mass $m$, or mixing $\text{ft/s}^2$ with miles in $\sqrt{2gR}$ (divide $\text{ft/s}^2$ by $5280$ to get $\text{mi/s}^2$).
- **Sanity check:** Distance $x(t)$ from rest must be strictly less than $v(t) \cdot t$ and roughly near $\tfrac{1}{2}v(t)\cdot t$ for short times ($kt/m \ll 1$).

### Pattern 5: Torricelli's law (draining tanks)
- **Spot it:** "spherical / cylindrical / conical tank", "orifice at the bottom", "time to empty / half empty".
- **3-Minute Steps:**
  1. Convert all radii/diameters to meters (or feet) matching $g$.
  2. Write $A_s(h)$ (sphere: $\pi(2Rh - h^2)$; cylinder: $\pi R^2$; inverted cone: $\pi(Rh/H)^2$) and cancel $\pi$ against $A_0 = \pi r_0^2$.
  3. Integrate $t = \dfrac{1}{C_d r_0^2 \sqrt{2g}}\int_{h_2}^{h_1} \dfrac{A_s(h)/\pi}{\sqrt{h}}\,dh$ (or use the closed form $t_{\text{empty}} = \dfrac{16 R^{5/2}}{15 C_d r_0^2 \sqrt{g}}$ for a full sphere).
- **Traps and conventions:** Confusing diameter with radius; forgetting $C_d = 0.6$ when the sharp-edged orifice convention is expected; converting seconds to minutes.
- **Sanity check:** Half-emptying a full sphere from $2R$ down to $R$ takes about $38.1\%$ of the full emptying time (faster than the bottom half because head $h$ is higher in the upper half).

### Pattern 6: Series RL and RC circuits
- **Spot it:** "resistance $R$ and inductance $L$ (or capacitance $C$) in series with emf $E$".
- **3-Minute Steps:**
  1. For constant DC RL from $i(0) = 0$: compute $\tau = L/R$ and $i(t) = (E/R)(1 - e^{-t/\tau})$.
  2. For constant DC RC from $q(0) = 0$: compute $\tau = RC$, $q(t) = CE(1 - e^{-t/\tau})$, and $i(t) = (E/R)e^{-t/\tau}$.
  3. For variable $R(t)$ or AC $E_0\sin(\omega t)$: use the integrating factor $\mu(t) = e^{\int (R/L)\,dt}$ or the closed AC formula (calculator in **radians**).
- **Traps and conventions:** Leaving calculator in **degrees** instead of radians for $\sin(\omega t)$; mixing $\mu\text{F}$ ($10^{-6}\text{ F}$) with farads.
- **Sanity check:** For DC RL with $t \ll \tau$, $i(t) \approx (E/L)t$; for AC RL, steady-state amplitude cannot exceed $E_0/Z$.

## Appendix A. Formula sheet

| Application | Governing ODE | Closed-form solution / key formula | Symbols and units |
|---|---|---|---|
| Orthogonal trajectories (Cartesian) | $y' = -1/f(x, y)$ | Solve after eliminating $C$ from $F(x, y, C) = 0$ | $f(x, y)$: slope of given family |
| Isogonal trajectories (angle $\alpha$) | $y' = \dfrac{f(x, y) + \tan\alpha}{1 - f(x, y)\tan\alpha}$ | Reduces to orthogonal at $\alpha = 90^\circ$ | $\alpha$: constant intersection angle |
| Orthogonal trajectories (polar) | $\dfrac{dr}{d\theta} \to -r^2\dfrac{d\theta}{dr}$ | Solve for $r(\theta)$ after eliminating $C$ | $r, \theta$: polar coordinates |
| Exponential growth / decay | $\dfrac{dQ}{dt} = kQ$ | $Q(t) = Q_0 e^{kt}$; $\tau = \dfrac{\ln 2}{|k|}$; $\dfrac{Q}{Q_0} = \left(\dfrac{Q_1}{Q_0}\right)^{t/t_1}$ | $k$: rate constant ($\text{time}^{-1}$); $\tau$: half-life / doubling time |
| Continuous compounding | $\dfrac{dP}{dt} = rP$ | $P(t) = P_0 e^{rt}$ | $P$: principal; $r$: nominal annual rate ($\text{yr}^{-1}$) |
| Newton's law of cooling / heating | $\dfrac{dT}{dt} = k(T_m - T)$ | $T(t) = T_m + (T_0 - T_m)e^{-kt}$ (constant $T_m$) | $T_m$: ambient temperature; $k > 0$ ($\text{time}^{-1}$) |
| Mixing tank (control volume) | $\dfrac{dQ}{dt} + \dfrac{r_o}{V(t)}Q = r_i c_i$ | $V(t) = V_0 + (r_i - r_o)t$; $\mu = V(t)^{r_o/(r_i - r_o)}$ ($r_i \neq r_o$) | $Q$: solute mass; $c = Q/V$; $r_i, r_o$: flow rates |
| Second-order kinetics ($A + B \to X$) | $\dfrac{dX}{dt} = k(a - X)(b - X)$ | $\dfrac{1}{a - b}\ln\left\|\dfrac{b(a - X)}{a(b - X)}\right\| = kt$ ($a \neq b$) | $a, b$: initial amounts; $X(t)$: product formed |
| Logistic (Verhulst) growth | $\dfrac{dP}{dt} = r\left(1 - \dfrac{P}{P^*}\right)P$ | $P(t) = \dfrac{P^*}{1 + \left(\frac{P^* - P_0}{P_0}\right)e^{-rt}}$; $H_{\max} = \dfrac{rP^*}{4}$ | $r$: intrinsic rate; $P^*$: carrying capacity |
| Gompertz growth | $\dfrac{dP}{dt} = rP\ln\left(\dfrac{K}{P}\right)$ | $P(t) = K\exp\!\left(-e^{-rt}\ln\dfrac{K}{P_0}\right)$ | Inflection at $P = K/e$ |
| Linear drag (from rest) | $m\dfrac{dv}{dt} = F - kv$ | $v(t) = v_T(1 - e^{-kt/m})$; $x(t) = v_T\!\left[t - \dfrac{m}{k}(1 - e^{-kt/m})\right]$ | $m = W/g$; $v_T = F/k$ (falling: $F = mg$) |
| Quadratic drag (falling from rest) | $m\dfrac{dv}{dt} = mg - \kappa v^2$ | $v(t) = v_T\tanh\!\left(\dfrac{gt}{v_T}\right)$, $v_T = \sqrt{\dfrac{mg}{\kappa}}$ | $\kappa$: quadratic drag coeff. ($\text{kg/m}$) |
| Escape velocity | $v\dfrac{dv}{dr} = -\dfrac{gR^2}{r^2}$ | $v_{\text{esc}} = \sqrt{2gR}$ | $R$: planet radius; $g$: surface gravity |
| Catenary (self-weight cable) | $\dfrac{dp}{dx} = \dfrac{w}{H}\sqrt{1 + p^2}$ | $y = a\cosh(x/a)$, $s = a\sinh(x/a)$, $a = H/w$ | $H$: tension at lowest point; $w$: weight/length |
| Torricelli's law (draining tank) | $A_s(h)\dfrac{dh}{dt} = -C_d A_0\sqrt{2gh}$ | Sphere full-empty: $t = \dfrac{16 R^{5/2}}{15 C_d r_0^2 \sqrt{g}}$ | $C_d = 1$ (ideal) or $0.6$ (sharp-edged orifice) |
| Series RL circuit (DC, $i(0)=0$) | $L\dfrac{di}{dt} + R i = E$ | $i(t) = \dfrac{E}{R}(1 - e^{-t/\tau})$, $\tau = \dfrac{L}{R}$ | $L$: H; $R$: $\Omega$; $E$: V; $i$: A |
| Series RL circuit (AC, $i(0)=0$) | $L\dfrac{di}{dt} + R i = E_0\sin(\omega t)$ | $i(t) = \dfrac{E_0}{Z^2}\bigl(R\sin\omega t - \omega L\cos\omega t + \omega L\,e^{-Rt/L}\bigr)$ | $Z = \sqrt{R^2 + (\omega L)^2}$; $\omega t$ in rad |
| Series RC circuit (DC, $q(0)=0$) | $R\dfrac{dq}{dt} + \dfrac{q}{C} = E$ | $q(t) = CE(1 - e^{-t/\tau})$, $i(t) = \dfrac{E}{R}e^{-t/\tau}$, $\tau = RC$ | $C$: F; $q$: C; $\tau$: s |

## Appendix B. Board traps

1. **Forgetting to eliminate $C$ before taking $-1/y'$:** Differentiating $y = Cx$ gives $y' = C$, not $y' = y/x$. Always substitute $C$ out before inverting the slope.
2. **Dropping $r^2$ in polar orthogonal trajectories:** Polar orthogonality replaces $dr/d\theta$ with $-r^2\,d\theta/dr$, not $-d\theta/dr$.
3. **Plugging the decayed percentage instead of the remaining percentage:** "90% dissipated" means $Q/Q_0 = 0.10$, not $0.90$.
4. **Rounding $k$ too early in exponential problems:** Rounding $k = \ln(2)/38 = 0.018241$ to $0.0182$ shifts the final time from $126.23\text{ h}$ to $126.52\text{ h}$. Use the exact ratio formula $t_2 = t_1 \ln(r_2)/\ln(r_1)$ whenever possible.
5. **Assuming every population problem is exponential:** If the stem states "increasing at a rate equal to $\sqrt{P}$", use separable power-law integration ($dP/dt = \sqrt{P}$) rather than $P_0 e^{kt}$.
6. **Using raw temperatures instead of excess temperatures in Newton's cooling:** The exponential decay applies to $T - T_m$, never to $T$ alone.
7. **Forgetting to reset $T_0$ and $T_m$ in two-stage cooling/heating:** When a thermometer moves indoors, its new initial temperature is the exact reading at the moment of transfer, while $k$ stays unchanged.
8. **Treating variable-volume mixing as constant-volume:** When $r_i \neq r_o$, $V(t) = V_0 + (r_i - r_o)t$ changes with time, so the integrating factor is a power of $V(t)$, not an exponential.
9. **Using weight $W$ as mass $m$ in drag ODEs:** Weight in newtons or pounds-force must be divided by $g$ ($9.81\text{ m/s}^2$ or $32.2\text{ ft/s}^2$) to obtain mass in kg or slugs.
10. **Mixing miles and feet in escape velocity:** Convert $g$ from $\text{ft/s}^2$ to $\text{mi/s}^2$ (divide by $5280$) or convert $R$ from miles to feet before evaluating $\sqrt{2gR}$.
11. **Missing the sharp-edged orifice coefficient $C_d = 0.6$:** Many Philippine ME board draining-tank problems omit $C_d$ from the wording while keying the $C_d = 0.6$ answer; always check whether $1/0.6$ bridges your ideal answer to a printed choice.
12. **Evaluating AC circuit trig functions in degrees:** In $E(t) = E_0\sin(\omega t)$, $\omega$ is in $\text{rad/s}$, so $\omega t$ must be evaluated in **radians** on the calculator.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section | Book pages | PDF pages | Pack section | Content used |
|---|---|---|---|---|
| Sec. 2.3 Introduction to Mathematical Models | pp. 31-40 | pp. 48-57 | Sections 2.2, 3.1 | Mixing tank control-volume derivation, Example 1 (constant-volume brine tank), Newton's law of cooling derivation, Example 2, direction-field equilibrium |
| Sec. 2.4 Population Dynamics and Radioactive Decay | pp. 41-47 | pp. 58-64 | Section 2.1 | Malthusian growth, Example 1 (bacteria), Example 2 (constant harvesting), radioactive decay, half-life $\tau = \ln 2/k$, radiocarbon dating |
| Sec. 2.6 Separable First Order Equations (exercises) | pp. 61-62 | pp. 78-79 | Section 3.2 | Second-order chemical reaction kinetics |
| Sec. 2.8 The Logistic Population Model | pp. 70-76 | pp. 87-93 | Section 3.3 | Verhulst logistic derivation, carrying capacity, inflection at $P^*/2$, Example 1 (out-migration equilibria) |
| Sec. 2.9 Applications to Mechanics | pp. 77-88 | pp. 94-105 | Sections 4.1, 4.2 | Linear drag $kv$, quadratic drag $\kappa v^2$, Examples 1-2 ($v\,dv/dy$ trick), Example 3 (variable gravity and escape velocity) |

### Differential Equations 2 Lecture Problems, Day 15

| Item | Page | Pack section | Topic / usage |
|---|---|---|---|
| Items 1-11 | p. 1 | Not used here | Higher-order constant-coefficient ODEs (covered in [[Higher-Order Linear ODEs]]) |
| Item 12 | p. 1 | Section 2.1 (Worked Example 3) | Non-exponential growth $dP/dt = \sqrt{P}$ |
| Item 13 | p. 1 | Section 4.1, Solving Guide | Falling body with linear drag $dV/dt + V/10 = 32$ |
| Item 14 | p. 1 | Section 2.2 | Coffee cooling $dH/dt = -0.05(H - 70)$ |
| Item 15 | p. 1 | Section 2.1 (Worked Example 2a) | Population doubling and tripling time |
| Item 16 | p. 1 | Section 2.1 (Worked Example 2b) | Radioactive half-life and 90% dissipation |
| Items 17-18 | p. 1 | Section 2.2 | Single-stage thermometer heating and cooling |
| Items 19-20 | pp. 1-2 | Section 3.1 (Worked Example 5) | Variable-volume mixing tanks (pure water flushing and brine inflow) |
| Items 21-22 | p. 2 | Section 4.1 (Worked Example 7) | Motorboat with constant thrust and linear water drag |
| Item 23 | p. 2 | Section 5.1 (Worked Example 9a) | Draining spherical tank (full emptying time) |
| Items 24-25 | p. 2 | Section 6.1 (Worked Example 10) | Series RL circuits (variable $R(t)$ and constant $R$) |
| Item 26 | p. 2 | Section 4.2 (Worked Example 8) | Lunar escape velocity |

### Differential Equations 2 Take-Home Problems, Day 15 (selected application items)

| Item | Pack section | Topic / usage |
|---|---|---|
| Items 1, 32, 44, 95 | Section 6.1 | Constant-DC and sinusoidal-AC series RL circuits |
| Item 3 | Section 2.2 (Worked Example 4) | Two-stage indoor/outdoor thermometer cooling and heating |
| Item 10, 15, 48, 50 | Section 3.1 | Variable-volume mixing and percent-salt concentration |
| Item 12 | Section 6.2 (footnote) | Series RC circuit current decay (flagged misprint in $C$) |
| Item 16 | Section 6.1 (Worked Example 11a) | Sinusoidal AC RL circuit transient + steady-state current |
| Item 20 | Section 3.2 | First-order chemical decomposition rate constant |
| Items 21, 75 | Section 1.1 (Worked Example 1) | Orthogonal trajectories of radial lines and parabolas |
| Item 37 | Section 4.2 | Earth escape velocity ($36{,}880\text{ ft/s}$) |
| Item 38 | Section 5.1 (Worked Example 9b) | Spherical tank half-empty time with $C_d = 0.6$ |
| Item 68, 79 | Section 2.1 | Continuous compounding via ODE |

### AERC Mathematics Handout, Day 05

| Page | Pack section | Content used |
|---|---|---|
| p. 4 | Section 2.1 | Exponential growth/decay model $x = x_0 e^{kt}$ and half-life definition |

### Figure inventory

| Figure file | Section | Description | Source / data basis |
|---|---|---|---|
| `afo-01-orthogonal-trajectories.webp` | Section 1.1 | Radial lines vs. concentric circles and parabolas vs. exponential trajectories | Computed from DE 2 Take-Home Day 15, items 21 and 75 |
| `afo-02-decay-and-cooling.webp` | Section 2.1 | Radioactive decay curve ($\tau = 38\text{ h}$) and two-stage Newton cooling/heating thermometer curve | Computed from DE 2 Lecture Day 15, item 16, and Take-Home item 3 |
| `afo-03-mixing-and-logistic.webp` | Section 3.1 | Variable-volume brine mixing curves $Q(t)$, $c(t)$ and Verhulst logistic S-curve family | Computed from DE 2 Lecture Day 15, item 20, and Kohler & Johnson Sec. 2.8 |
| `afo-04-drag-and-catenary.webp` | Section 4.1 | Linear vs. quadratic drag velocity profiles and hanging cable catenary FBD | Computed from Kohler & Johnson Sec. 2.9 and standard statics |
| `afo-05-torricelli-draining.webp` | Section 5.1 | Draining spherical tank cross-section and ideal vs. sharp-edged ($C_d = 0.6$) drainage curves | Computed from DE 2 Lecture Day 15, item 23 |
| `afo-06-rl-rc-circuits.webp` | Section 6.2 | Series RL and RC KVL loop schematics and normalized $1 - e^{-t/\tau}$, $e^{-t/\tau}$ transient responses | Standard first-order circuit theory |

[^rad-round]: *DE 2 Lecture Day 15, item 16* prints Option C as $126.5\text{ h}$. Using exact arithmetic, $t = 38\ln(10)/\ln(2) = 126.23\text{ h}$; the printed $126.5\text{ h}$ comes from rounding $k = \ln(2)/38 = 0.018241\text{ h}^{-1}$ down to $0.0182\text{ h}^{-1}$, which yields $\ln(10)/0.0182 = 126.52\text{ h}$.
[^torricelli-cd]: *DE 2 Lecture Day 15, item 23* omits $C_d$ from the problem stem, yet none of the four printed choices matches the ideal $C_d = 1.0$ result ($2.27\text{ min}$). Applying the sharp-edged orifice coefficient $C_d = 0.6$ (explicitly printed in *DE 2 Take-Home Day 15, item 38*) gives $3.784\text{ min}$ ($g = 9.81\text{ m/s}^2$) or $3.786\text{ min}$ ($g = 9.8\text{ m/s}^2$), which matches Option B ($3.79\text{ min}$).
[^rc-misprint]: *DE 2 Take-Home Day 15, item 12* gives $R = 2000\,\Omega$, $C = 5 \times 10^{-6}\text{ F}$, $E = 100\text{ V}$, and $i(0) = 0.001\text{ A}$ at $t = 0.1\text{ s}$. Those values yield $\tau = RC = 0.01\text{ s}$ and $i(0.1) = 0.001 e^{-10} = 4.54 \times 10^{-8}\text{ A}$, which does not match any of the printed choices ($0.0005\text{ A}$ to $0.0098\text{ A}$). The printed capacitance or time likely contains a power-of-ten misprint. Worked Example 11b therefore uses $C = 50\,\mu\text{F}$ ($\tau = 0.1\text{ s}$) with $q(0) = 0$ to illustrate the standard RC charging calculation cleanly.
