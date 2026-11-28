---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic:
  - "Mass, force & gravity"
concepts:
  - "Rotational dynamics"
  - "Moment of inertia"
  - "Angular momentum"
  - "Static equilibrium"
  - "Elasticity"
  - "Gravitation"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Chapter 13 Physics - Mechanics (pp. 353–355, 360–362, 366–371) & Chapter 14 Strength of Materials (pp. 374–376, 381–386)"
  - "Lesson 13 Mechanics & Strength of Materials Deck (slides 6, 8, 10, 15–21, 24–38, 41–66)"
  - "Lesson 14 Physics Reviewer Deck (slides 3, 12, 32, 130–131, 136, 147–148)"
  - "ES Mechanical Engineering Review Conversion & Constants Tables (pp. 3, 22, 30–31, 33)"
tags:
  - rotational-motion
  - moment-of-inertia
  - angular-momentum
  - static-equilibrium
  - elasticity
  - universal-gravitation
---

# Rotational Motion, Static Equilibrium, Elasticity, and Gravitation

> [!abstract] Overview
> - **Rotational kinematics and inertia:** angular displacement, velocity, and acceleration ($\theta, \omega, \alpha$); constant-$\alpha$ kinematic relations; linear-angular coupling ($s = r\theta$, $v = r\omega$, $a_t = r\alpha$, $a_c = r\omega^2$); mass moment of inertia $I = \int r^2\,dm$, radius of gyration $k$, the Parallel-Axis Theorem, and standard rigid-body shapes.
> - **Torque, rolling, and rotational energy:** torque $\boldsymbol{\tau} = \mathbf{r}\times\mathbf{F}$, rotational Newton's Second Law ($\sum\tau = I\alpha$), coupled drum-mass systems, pure rolling without slipping, incline rolling races, rotational work, kinetic energy, and shaft power.
> - **Angular momentum and precession:** particle and rigid-body angular momentum ($\mathbf{L} = \mathbf{r}\times\mathbf{p} = I\boldsymbol{\omega}$), angular impulse, conservation of angular momentum, and steady gyroscopic precession ($\Omega = \tau / L$).
> - **Static equilibrium and elasticity:** the equilibrium conditions ($\sum\mathbf{F} = \mathbf{0}$, $\sum\boldsymbol{\tau} = \mathbf{0}$), support reaction types, center of gravity vs. center of mass vs. centroid, Hooke's law, Young's modulus ($E$), shear modulus ($G$), bulk modulus ($B$), compressibility ($1/B$), and Poisson's ratio ($\nu$).
> - **Universal gravitation and orbital mechanics:** Newton's Law of Universal Gravitation, radial field $g(r)$, gravitational potential energy $U = -GMm/r$, escape speed, Kepler's three laws, circular and elliptical orbits, and orbital energy.

**Sources.** Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13 *Physics - Mechanics* (pp. 353–355, 360–362, 366–371) and Chapter 14 *Strength of Materials* (pp. 374–376, 381–386), cited as Capote & Mandawe; *Lesson 13 Mechanics & Strength of Materials Deck* (slides 6, 8, 10, 15–21, 24–38, 41–66), cited as Lesson 13; *Lesson 14 Physics Reviewer Deck* (slides 3, 12, 32, 130–131, 136, 147–148), cited as Lesson 14; and *ES Mechanical Engineering Review Conversion & Constants Tables* (pp. 3, 22, 30–31, 33), cited as ES Tables. Standard calculus-based mechanics derivations supply the proofs linking the formula sheets and reviewer items.

**How to read this pack.** Sections 1 through 3 build rigid-body rotational mechanics from kinematics and inertia to torque, rolling, and angular momentum. Section 4 covers static equilibrium of rigid bodies and elastic deformation under axial, shear, and hydrostatic loads. Section 5 treats universal gravitation and orbital mechanics. Worked examples follow each group of equations.

**Assumed background.** Unit conversions and $g_c$ from [[M2B.1 Units, Dimensions, Conversions, and Measurement]]; rectilinear kinematics, normal-tangential acceleration, and vectors from [[M2B.2 Vectors and Kinematics]]; free-body diagrams and Newton's Laws from [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]; and work, energy, power, linear momentum, and center of mass from [[M2B.4 Work, Energy, Power, and Linear Momentum]]. Deeper beam-bending, torsion, and buckling topics link forward to [[D3B.1 Columns and Struts]] and the [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]] sequence.

---

## 1. Rotational kinematics and moment of inertia

### 1.1 Angular kinematics and linear-angular coupling

When a rigid body rotates about a fixed axis, every particle in the body sweeps through the same angle $\theta$ in the same time interval. Measuring $\theta$ in **radians** keeps all arc-length, speed, and acceleration equations free of extra conversion factors *(Capote & Mandawe pp. 360–361; ES Tables p. 3)*:

$$1\ \text{rev} = 360^\circ = 2\pi\ \text{rad} = 400\ \text{grad (gons)} = 6400\ \text{mils}$$

> [!info] Angular displacement ($\theta$), angular velocity ($\omega$), and angular acceleration ($\alpha$)
> **Angular displacement** $\theta$ is the angle swept by a reference radial line from a fixed axis, **angular velocity** $\omega = d\theta/dt$ is its time rate of change, and **angular acceleration** $\alpha = d\omega/dt = d^2\theta/dt^2$ is the rate of change of angular velocity *(Capote & Mandawe pp. 360–361)*.
>
> Formula: $\omega = \dfrac{d\theta}{dt} = \dfrac{2\pi N}{60}$, $\quad \alpha = \dfrac{d\omega}{dt}$
>
> Units: $\theta$ in $\text{rad}$ ($\text{rev}, {}^\circ$); $\omega$ in $\text{rad/s}$ ($\text{rpm}$); $\alpha$ in $\text{rad/s}^2$.
>
> Example: a shaft turning at $N = 1800\ \text{rpm}$ has $\omega = \frac{2\pi(1800)}{60} = 60\pi \approx 188.50\ \text{rad/s}$.

For **uniform angular motion** ($\alpha = 0$), $\theta = \omega t$. For **uniform angular acceleration** (constant $\alpha$), integrating $\alpha = d\omega/dt$ and $\omega = d\theta/dt$ gives the exact rotational counterparts of constant-acceleration rectilinear kinematics *(Capote & Mandawe pp. 360–361)*:

$$\omega_f = \omega_0 + \alpha t, \qquad \theta = \omega_0 t + \frac{1}{2}\alpha t^2, \qquad \omega_f^2 - \omega_0^2 = 2\alpha\theta, \qquad \theta = \frac{1}{2}(\omega_0 + \omega_f)t$$

Each particle located at perpendicular distance $r$ from the rotation axis moves along a circle of radius $r$. Differentiating $s = r\theta$ with respect to time gives the tangential speed $v$ and tangential acceleration $a_t$, while circular path curvature produces the inward centripetal acceleration $a_c$ *(Capote & Mandawe p. 361; [[M2B.2 Vectors and Kinematics]])*:

$$s = r\theta, \qquad v = r\omega, \qquad a_t = r\alpha, \qquad a_c = r\omega^2 = \frac{v^2}{r}, \qquad a = \sqrt{a_t^2 + a_c^2}$$

![[phys1-5-01-rotational-kinematics-inertia.png|560]]
*Left: linear-angular coupling at point $P$ on a rotating disk showing tangential acceleration $a_t = r\alpha$, centripetal acceleration $a_c = r\omega^2$, and total acceleration $a$. Right: Parallel-Axis Theorem ($I = I_{\text{cm}} + Md^2$) and centroidal mass moments of inertia for common bodies.*

> [!tip] Quick fact
> - Always convert $\text{rpm}$ to $\text{rad/s}$ via $\omega = \frac{2\pi N}{60}$ before computing $v = r\omega$, $a_c = r\omega^2$, or $K = \frac{1}{2}I\omega^2$ *(ES Tables p. 3)*.
> - Every point on a rigid rotor shares the same $\omega$ and $\alpha$, whereas $v$, $a_t$, and $a_c$ scale linearly with radial distance $r$.

> [!example] Worked Example 1. Multi-stage flywheel kinematics and rim acceleration
> A flywheel of radius $r = 0.40\ \text{m}$ accelerates uniformly from $N_0 = 180\ \text{rpm}$ to $N_f = 720\ \text{rpm}$ in $t_1 = 6.0\ \text{s}$, runs at constant speed for $t_2 = 10.0\ \text{s}$, and then decelerates uniformly to rest in $t_3 = 8.0\ \text{s}$. Find (a) the angular acceleration during Stage 1, (b) the total revolutions turned over all three stages, and (c) the magnitude of the total acceleration of a rim point just as Stage 1 finishes ($t = 6.0\ \text{s}$).
>
> **Basis.** Constant angular acceleration in Stages 1 and 3; $\theta, \omega, \alpha$ in radian units.
>
> **Step 1: Convert speeds and find Stage 1 angular acceleration**
> $$\omega_0 = \frac{2\pi(180\ \text{rev/min})}{60\ \text{s/min}} = 18.8496\ \text{rad/s}$$
> $$\omega_f = \frac{2\pi(720\ \text{rev/min})}{60\ \text{s/min}} = 75.3982\ \text{rad/s}$$
> $$\alpha_1 = \frac{\omega_f - \omega_0}{t_1} = \frac{75.3982 - 18.8496\ \text{rad/s}}{6.0\ \text{s}} = 9.4248\ \text{rad/s}^2$$
>
> **Step 2: Compute angular displacement in each stage**
> $$\theta_1 = \frac{1}{2}(\omega_0 + \omega_f)t_1 = \frac{1}{2}(18.8496 + 75.3982\ \text{rad/s})(6.0\ \text{s}) = 282.74\ \text{rad} = 45.00\ \text{rev}$$
> $$\theta_2 = \omega_f t_2 = (75.3982\ \text{rad/s})(10.0\ \text{s}) = 753.98\ \text{rad} = 120.00\ \text{rev}$$
> $$\theta_3 = \frac{1}{2}(\omega_f + 0)t_3 = \frac{1}{2}(75.3982\ \text{rad/s})(8.0\ \text{s}) = 301.59\ \text{rad} = 48.00\ \text{rev}$$
> $$\text{Total revolutions} = 45.00 + 120.00 + 48.00 = 213.0\ \text{rev} \quad (1338.3\ \text{rad})$$
>
> **Step 3: Compute rim acceleration components at $t = 6.0\ \text{s}$**
> $$a_t = r\alpha_1 = (0.40\ \text{m})(9.4248\ \text{rad/s}^2) = 3.770\ \text{m/s}^2$$
> $$a_c = r\omega_f^2 = (0.40\ \text{m})(75.3982\ \text{rad/s})^2 = 2273.96\ \text{m/s}^2$$
> $$a = \sqrt{a_t^2 + a_c^2} = \sqrt{(3.770)^2 + (2273.96)^2} = 2273.96\ \text{m/s}^2$$
>
> > [!success] Answer
> > (a) $\alpha_1 = 9.42\ \text{rad/s}^2$. (b) $213.0\ \text{rev}$ ($1338\ \text{rad}$). (c) $a_t = 3.77\ \text{m/s}^2$, $a_c = 2274\ \text{m/s}^2$, and $a = 2274\ \text{m/s}^2$.

### 1.2 Mass moment of inertia, radius of gyration, and the Parallel-Axis Theorem

> [!info] Mass moment of inertia ($I$)
> **Mass moment of inertia** (rotational inertia) is a body's resistance to changes in angular velocity about a specified rotation axis, determined by the body's mass and how that mass is distributed relative to the axis *(Lesson 13, slide 6; Lesson 14, slide 136)*.
>
> Formula: $I = \displaystyle\sum_i m_i r_i^2$ (discrete), $\quad I = \displaystyle\int r^2\,dm$ (continuous)
>
> Units: $\text{kg}\cdot\text{m}^2$ in SI; $\text{slug}\cdot\text{ft}^2 = \text{lb}_f\cdot\text{ft}\cdot\text{s}^2$ in English (never leave $I$ in $\text{lb}_m\cdot\text{ft}^2$ without dividing by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$) *(Capote & Mandawe pp. 366–367)*.
>
> Example: a solid disk of mass $12\ \text{kg}$ and radius $0.40\ \text{m}$ has $I = \frac{1}{2}(12)(0.40)^2 = 0.96\ \text{kg}\cdot\text{m}^2$.

> [!info] Radius of gyration ($k$)
> The **radius of gyration** $k$ about a given axis is the radial distance from that axis at which the body's entire mass $m$ could be concentrated as a thin ring without changing its moment of inertia *(Capote & Mandawe pp. 366–367)*.
>
> Formula: $I = m k^2 = \dfrac{W}{g}k^2 \implies k = \sqrt{\dfrac{I}{m}}$
>
> Units: $\text{m}$ or $\text{ft}$.
>
> Example: for a solid cylinder about its axis, $I = \frac{1}{2}mR^2 = mk^2 \implies k = R/\sqrt{2} \approx 0.7071R$.

When the rotation axis does not pass through the center of mass (CM), the **Parallel-Axis Theorem** relates the moment of inertia $I$ about any axis parallel to a centroidal axis at perpendicular separation $d$ *(Lesson 13, slide 8)*:

$$I = I_{\text{cm}} + M d^2$$

Because $Md^2 \ge 0$ always, **$I_{\text{cm}}$ is the minimum moment of inertia among all parallel axes**; moving an axis farther from the center of mass strictly increases $I$ *(Lesson 13, slide 8)*.

Board questions test both **mass moment of inertia** ($I = \int r^2\,dm$, units $ML^2$, governing rotation) and **area moment of inertia** or **second moment of area** ($I_{\text{area}} = \int y^2\,dA$, units $L^4$ such as $\text{mm}^4$ or $\text{in}^4$); the latter governs beam bending and buckling in [[D3B.1 Columns and Struts]] *(Capote & Mandawe pp. 353–355; Lesson 13, slides 8, 10, 24–28, 32)*. Keep the two quantities distinct by checking dimensions before substituting.

| Body / cross-section | Axis location | Formula | Source |
|---|---|---|---|
| **Mass moment of inertia** ($ML^2$) | | | |
| Hoop or thin cylindrical shell | Central symmetry axis | $I = mR^2$ | Mechanics |
| Solid circular cylinder or disk | Central symmetry axis | $I = \frac{1}{2}mR^2$ | Capote p. 367; Lesson 13 sl. 30 |
| Hollow circular cylinder | Central symmetry axis ($R$ outer, $r$ inner) | $I = \frac{1}{2}m(R^2 + r^2)$ | Capote p. 368 |
| Solid elliptic cylinder | Central symmetry axis (semi-axes $a, b$) | $I = \frac{1}{4}m(a^2 + b^2)$ | Capote p. 368 |
| Homogeneous solid sphere | Any diameter through CM | $I = \frac{2}{5}mR^2$ | Capote p. 367; Lesson 13 sl. 29 |
| Thin-walled hollow sphere | Any diameter through CM | $I = \frac{2}{3}mR^2$ | Capote p. 367 |
| Right circular cone | Symmetry axis through apex & base center | $I = \frac{3}{10}mR^2$ | Capote p. 368 |
| Slender uniform rod (length $L$) | Perpendicular through CM / through one end | $I_{\text{cm}} = \frac{1}{12}mL^2$; $I_{\text{end}} = \frac{1}{3}mL^2$ | Mechanics |
| Rectangular plate ($a \times b$) | Perpendicular through CM | $I_{\text{cm}} = \frac{1}{12}m(a^2 + b^2)$ | Mechanics |
| **Area moment of inertia** ($L^4$) | | | |
| Rectangle ($b \times h$) | Centroidal axis / base | $I_c = \frac{bh^3}{12}$; $I_b = \frac{bh^3}{3}$ | Capote p. 353; Lesson 13 sl. 28 |
| Triangle (base $b$, height $h$) | Centroidal axis / base | $I_c = \frac{bh^3}{36}$; $I_b = \frac{bh^3}{12}$ | Lesson 13 sl. 24–25 |
| Circle (radius $r$, diameter $d$) | Diameter / tangent / polar ($J$) | $I_c = \frac{\pi r^4}{4} = \frac{\pi d^4}{64}$; $I_{\text{tan}} = \frac{5\pi r^4}{4}$; $J = \frac{\pi r^4}{2}$ | Capote p. 353; Lesson 13 sl. 26–27 |

> [!tip] Quick fact
> - Mass moment of inertia depends solely on mass and its geometric distribution about the chosen axis; angular speed $\omega$ and run time have zero effect on $I$ *(Lesson 13, slide 6)*.
> - The central-axis mass moment of inertia of a solid cylinder ($I = \frac{1}{2}mR^2$) is **independent of its length** $L$ once total mass $m$ and radius $R$ are fixed *(Capote & Mandawe p. 367)*.
> - Area parallel-axis theorem: $I = I_c + A d^2$, so for a rectangle $I_b = 4 I_c$, for a triangle $I_b = 3 I_c$, and for a circle $I_{\text{tan}} = 5 I_c$ *(Lesson 13, slides 25, 27–28)*.

> [!example] Worked Example 2. Composite flywheel inertia, Parallel-Axis Theorem, and English units
> (a) A solid disk of mass $M_d = 12.0\ \text{kg}$ and radius $R = 0.40\ \text{m}$ carries two identical $1.50\ \text{kg}$ balance weights bolted symmetrically on opposite sides at $d_w = 0.30\ \text{m}$ from the center (treated as point masses). Find the system centroidal moment of inertia $I_{\text{cm}}$, the centroidal radius of gyration $k_{\text{cm}}$, and the moment of inertia $I_{\text{rim}}$ about an axis parallel to the shaft passing through the rim at $r = 0.40\ \text{m}$. (b) Separately, an English cast-iron flywheel weighs $W = 1288\ \text{lb}_f$ with a radius of gyration $k = 15\ \text{in.}$ and spins at $N = 300\ \text{rpm}$. Find its mass moment of inertia in $\text{slug}\cdot\text{ft}^2$ and rotational kinetic energy in $\text{ft}\cdot\text{lb}_f$.
>
> **Basis.** $g = 32.174\ \text{ft/s}^2$; symmetric counterweights keep the system CM at the disk center; Parallel-Axis Theorem applies to the rigid composite assembly.
>
> **Part (a): Composite inertia and parallel-axis shift**
> $$I_{\text{disk}} = \frac{1}{2}M_d R^2 = \frac{1}{2}(12.0\ \text{kg})(0.40\ \text{m})^2 = 0.960\ \text{kg}\cdot\text{m}^2$$
> $$I_{\text{weights}} = 2\,m_w d_w^2 = 2(1.50\ \text{kg})(0.30\ \text{m})^2 = 0.270\ \text{kg}\cdot\text{m}^2$$
> $$I_{\text{cm}} = 0.960 + 0.270 = 1.230\ \text{kg}\cdot\text{m}^2, \qquad M_{\text{tot}} = 12.0 + 2(1.50) = 15.0\ \text{kg}$$
> $$k_{\text{cm}} = \sqrt{\frac{I_{\text{cm}}}{M_{\text{tot}}}} = \sqrt{\frac{1.230\ \text{kg}\cdot\text{m}^2}{15.0\ \text{kg}}} = \sqrt{0.0820} = 0.2864\ \text{m}$$
> $$I_{\text{rim}} = I_{\text{cm}} + M_{\text{tot}} R^2 = 1.230 + (15.0\ \text{kg})(0.40\ \text{m})^2 = 1.230 + 2.400 = 3.630\ \text{kg}\cdot\text{m}^2$$
>
> **Part (b): English flywheel inertia and kinetic energy**
> $$m = \frac{W}{g} = \frac{1288\ \text{lb}_f}{32.174\ \text{ft/s}^2} = 40.032\ \text{slugs}, \qquad k = \frac{15\ \text{in.}}{12\ \text{in./ft}} = 1.25\ \text{ft}$$
> $$I = m k^2 = (40.032\ \text{slugs})(1.25\ \text{ft})^2 = 62.55\ \text{slug}\cdot\text{ft}^2$$[^capote-moi-slug]
> $$\omega = \frac{2\pi(300\ \text{rpm})}{60\ \text{s/min}} = 31.416\ \text{rad/s}$$
> $$K = \frac{1}{2}I\omega^2 = \frac{1}{2}(62.5505\ \text{slug}\cdot\text{ft}^2)(31.4159\ \text{rad/s})^2 = 30{,}867\ \text{ft}\cdot\text{lb}_f$$
>
> > [!success] Answer
> > (a) $I_{\text{cm}} = 1.230\ \text{kg}\cdot\text{m}^2$, $k_{\text{cm}} = 0.286\ \text{m}$, and $I_{\text{rim}} = 3.630\ \text{kg}\cdot\text{m}^2$. (b) $I = 62.55\ \text{slug}\cdot\text{ft}^2$ and $K = 30{,}867\ \text{ft}\cdot\text{lb}_f$.

---

## 2. Torque, rotational dynamics, rolling, and rotational energy

### 2.1 Torque and Newton's Second Law for rotation

> [!info] Torque ($\boldsymbol{\tau}$) and couple
> **Torque** (or **moment of a force**) measures a force's tendency to rotate a body about a chosen pivot or axis; a **couple** consists of two equal, parallel, oppositely directed forces separated by a perpendicular distance $d$, producing a pure moment $M = Fd$ with zero net force *(Lesson 13, slides 16–17, 19)*.
>
> Formula: $\boldsymbol{\tau} = \mathbf{r}\times\mathbf{F}$, $\quad \tau = rF\sin\phi = F d_{\perp}$
>
> Units: $\text{N}\cdot\text{m}$ in SI; $\text{ft}\cdot\text{lb}_f$ or $\text{in.}\cdot\text{lb}_f$ in English.
>
> Example: a $250\ \text{N}$ tangential force at rim radius $0.30\ \text{m}$ produces $\tau = 250(0.30) = 75\ \text{N}\cdot\text{m}$.

Summing the tangential force equation $F_{t,i} = m_i a_{t,i} = m_i r_i \alpha$ multiplied by $r_i$ over every particle in a rigid body eliminates internal action-reaction torques and yields **Newton's Second Law for centroidal rotation** (Capote & Mandawe p. 366 write $\sum M = I\alpha$):

$$\sum \tau = \sum M = I\alpha$$

When a falling weight drives a massive pulley or drum, the rope tensions on opposite sides of the pulley are **not equal** if the pulley has non-zero inertia $I$: the tension difference $(T_1 - T_2)$ supplies the net torque $I\alpha$ that accelerates the pulley.

![[phys1-5-02-rolling-incline-torque.png|560]]
*Left: free-body diagrams of a coupled drum and falling block ($TR - \tau_f = I\alpha$ and $mg - T = ma$). Right: forces during pure rolling down an incline and acceleration factors $a_{\text{cm}} = g\sin\theta/(1 + c)$.*

> [!example] Worked Example 3. Coupled drum-block dynamics with bearing friction
> A solid cylindrical drum of mass $M = 10.0\ \text{kg}$ and radius $R = 0.25\ \text{m}$ rotates on horizontal bearings that exert a constant resisting friction torque $\tau_f = 1.20\ \text{N}\cdot\text{m}$. A light inextensible cord wrapped around the drum supports a hanging block of mass $m = 4.00\ \text{kg}$ released from rest. Determine (a) the downward acceleration $a$ of the block, (b) the angular acceleration $\alpha$ of the drum, (c) the cord tension $T$, and (d) the drum's angular speed $\omega$ after the block falls $h = 2.00\ \text{m}$.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; no cord slip ($a = R\alpha$); solid cylinder $I = \frac{1}{2}MR^2$.
>
> **Step 1: Compute drum inertia and write coupled equations of motion**
> $$I = \frac{1}{2}MR^2 = \frac{1}{2}(10.0\ \text{kg})(0.25\ \text{m})^2 = 0.3125\ \text{kg}\cdot\text{m}^2$$
> $$\text{Block: } mg - T = ma, \qquad \text{Drum: } TR - \tau_f = I\alpha = I\frac{a}{R}$$
>
> **Step 2: Solve for $a$, $\alpha$, and $T$**
> $$mg - \frac{\tau_f}{R} = \left(m + \frac{I}{R^2}\right)a \implies m_{\text{eff}} = 4.00 + \frac{0.3125}{(0.25)^2} = 4.00 + 5.00 = 9.00\ \text{kg}$$
> $$a = \frac{(4.00\ \text{kg})(9.81\ \text{m/s}^2) - (1.20\ \text{N}\cdot\text{m})/(0.25\ \text{m})}{9.00\ \text{kg}} = \frac{39.24 - 4.80}{9.00} = 3.827\ \text{m/s}^2$$
> $$\alpha = \frac{a}{R} = \frac{3.8267\ \text{m/s}^2}{0.25\ \text{m}} = 15.31\ \text{rad/s}^2$$
> $$T = m(g - a) = (4.00\ \text{kg})(9.81 - 3.8267\ \text{m/s}^2) = 23.93\ \text{N}$$
>
> **Step 3: Find speed after falling $h = 2.00\ \text{m}$**
> $$v = \sqrt{2ah} = \sqrt{2(3.8267\ \text{m/s}^2)(2.00\ \text{m})} = 3.912\ \text{m/s}$$
> $$\omega = \frac{v}{R} = \frac{3.9124\ \text{m/s}}{0.25\ \text{m}} = 15.65\ \text{rad/s}$$
>
> > [!success] Answer
> > (a) $a = 3.83\ \text{m/s}^2$. (b) $\alpha = 15.3\ \text{rad/s}^2$. (c) $T = 23.9\ \text{N}$. (d) $\omega = 15.65\ \text{rad/s}$.

### 2.2 Rolling without slipping and the incline race

A round rigid body of radius $R$ rolling smoothly along a stationary surface without slipping has **zero instantaneous velocity at the contact point**. Consequently, the center-of-mass kinematics lock directly to the angular motion:

$$s_{\text{cm}} = R\theta, \qquad v_{\text{cm}} = R\omega, \qquad a_{\text{cm}} = R\alpha$$

Because the ground contact point is the **instantaneous center of zero velocity**, every point on the body at distance $d_C$ from the contact point has instantaneous speed $v = \omega d_C$: the bottom contact point has $v = 0$, the center has $v = \omega R = v_{\text{cm}}$, a rim point $90^\circ$ from the bottom has $d_C = \sqrt{2}R$ and $v = \sqrt{2}\,v_{\text{cm}}$, and the top of the wheel moves at $2v_{\text{cm}}$.

By **Chasles' theorem** (or the Parallel-Axis Theorem about the instantaneous contact point), total kinetic energy splits cleanly into translation of the CM plus rotation about the CM:

$$K = \frac{1}{2}m v_{\text{cm}}^2 + \frac{1}{2}I_{\text{cm}}\omega^2 = \frac{1}{2}m v_{\text{cm}}^2\left(1 + \frac{I_{\text{cm}}}{mR^2}\right) = \frac{1}{2}m v_{\text{cm}}^2(1 + c)$$

where $c = I_{\text{cm}}/(mR^2)$ is the dimensionless **shape factor** ($c = \frac{2}{5}$ for a solid sphere, $\frac{1}{2}$ for a solid cylinder, $\frac{2}{3}$ for a thin spherical shell, $1$ for a thin hoop).

On an incline of angle $\theta$ and vertical drop $h$, static friction $f_s$ acts **up the incline** to supply the clockwise rolling torque $f_s R = I_{\text{cm}}\alpha$ without dissipating mechanical energy (the contact point does not slide). Combining $mg\sin\theta - f_s = ma_{\text{cm}}$ with $f_s R = I_{\text{cm}}(a_{\text{cm}}/R)$, and independently applying energy conservation $mgh = \frac{1}{2}mv_{\text{cm}}^2(1+c)$, gives the **incline race formulas**:

$$a_{\text{cm}} = \frac{g\sin\theta}{1 + I_{\text{cm}}/(mR^2)}, \qquad v_{\text{cm}} = \sqrt{\frac{2gh}{1 + I_{\text{cm}}/(mR^2)}}, \qquad \mu_{s,\min} = \frac{\tan\theta}{1 + mR^2/I_{\text{cm}}}$$

Every solid sphere ($c = 0.40$) reaches the bottom ahead of every solid cylinder ($c = 0.50$), hollow sphere ($c = 0.67$), and thin hoop ($c = 1.00$), **completely independent of mass $m$ and radius $R$**.

> [!tip] Quick fact
> - Pure rolling requires static friction to prevent slipping; if $\mu_s < \mu_{s,\min}$, the body slides while rolling and loses mechanical energy to kinetic friction.
> - To make a solid billiard ball of radius $R$ roll immediately without sliding on a horizontal table when struck horizontally, apply the cue impulse at height $h = R + \frac{I_{\text{cm}}}{mR} = \frac{7}{5}R$ above the table (the **center of percussion** relative to the contact point).

### 2.3 Rotational work, kinetic energy, and shaft power

For rotation about a fixed axis under torque $\tau$, the work done over angular displacement $\theta_1 \to \theta_2$, the Rotational Work-Energy Theorem, and instantaneous shaft power mirror linear mechanics *(Capote & Mandawe pp. 368–369; ES Tables p. 33)*:

$$W = \int_{\theta_1}^{\theta_2} \tau\,d\theta \quad (= \tau\,\Delta\theta \text{ for constant }\tau), \qquad W_{\text{net}} = \Delta K_{\text{rot}} = \frac{1}{2}I\omega_f^2 - \frac{1}{2}I\omega_0^2$$

$$P = \frac{dW}{dt} = \tau\omega = \frac{2\pi T N}{60} \quad \text{(W, with }T\text{ in N}\cdot\text{m, }N\text{ in rpm)}$$

Board formula sheets also pack unit conversions directly into shaft power denominators *(ES Tables p. 33)*:

$$P_{\text{kW}} = \frac{T_{\text{N}\cdot\text{mm}}\,N_{\text{rpm}}}{9.549\times 10^6}, \qquad P_{\text{hp}} = \frac{T_{\text{in.}\cdot\text{lb}_f}\,N_{\text{rpm}}}{63{,}025}$$

> [!example] Worked Example 4. Incline rolling race and industrial shaft power
> (a) A solid sphere and a thick-walled hollow cylinder ($r_i = 0.60 R$) start from rest at vertical height $h = 3.00\ \text{m}$ on a $25^\circ$ incline and roll without slipping. Compare their center-of-mass accelerations and bottom speeds, and find the minimum static friction coefficient $\mu_{s,\min}$ required for the solid sphere. (b) Separately, a drive shaft transmits $T = 450\ \text{N}\cdot\text{m}$ at $N = 1500\ \text{rpm}$. Compute the transmitted power in $\text{kW}$ and in English $\text{hp}$.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; $1\ \text{hp} = 746\ \text{W}$; $1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$.
>
> **Part (a): Rolling race comparison**
> $$c_{\text{sphere}} = \frac{2}{5} = 0.40, \qquad c_{\text{hollow}} = \frac{1}{2}\left(1 + 0.60^2\right) = 0.68$$
> $$a_{\text{sphere}} = \frac{g\sin 25^\circ}{1 + 0.40} = \frac{9.81(0.42262)}{1.40} = 2.961\ \text{m/s}^2, \qquad v_{\text{sphere}} = \sqrt{\frac{2(9.81)(3.00)}{1.40}} = 6.484\ \text{m/s}$$
> $$a_{\text{hollow}} = \frac{g\sin 25^\circ}{1 + 0.68} = \frac{4.1459}{1.68} = 2.468\ \text{m/s}^2, \qquad v_{\text{hollow}} = \sqrt{\frac{2(9.81)(3.00)}{1.68}} = 5.919\ \text{m/s}$$
> $$\mu_{s,\min,\text{sphere}} = \frac{\tan 25^\circ}{1 + 1/0.40} = \frac{0.46631}{3.50} = 0.133$$
>
> **Part (b): Shaft power**
> $$\omega = \frac{2\pi(1500)}{60} = 157.080\ \text{rad/s}$$
> $$P = T\omega = (450\ \text{N}\cdot\text{m})(157.080\ \text{rad/s}) = 70{,}686\ \text{W} = 70.69\ \text{kW}$$
> $$\text{Check (ES factor): } P_{\text{kW}} = \frac{(450{,}000\ \text{N}\cdot\text{mm})(1500\ \text{rpm})}{9.549\times 10^6} = 70.69\ \text{kW}$$
> $$P_{\text{hp}} = \frac{70{,}686\ \text{W}}{746\ \text{W/hp}} = 94.75\ \text{hp}$$
>
> > [!success] Answer
> > (a) Solid sphere: $a = 2.96\ \text{m/s}^2$, $v = 6.48\ \text{m/s}$, $\mu_{s,\min} = 0.133$; hollow cylinder: $a = 2.47\ \text{m/s}^2$, $v = 5.92\ \text{m/s}$. (b) $P = 70.69\ \text{kW}$ ($94.8\ \text{hp}$).

---

## 3. Angular momentum, conservation, and gyroscopic precession

### 3.1 Angular momentum and angular impulse

> [!info] Angular momentum ($\mathbf{L}$)
> **Angular momentum** is the rotational counterpart of linear momentum. For a particle with linear momentum $\mathbf{p} = m\mathbf{v}$ at position $\mathbf{r}$ from an origin $O$, it equals the cross product $\mathbf{r}\times\mathbf{p}$; for a rigid body rotating about a symmetry axis, it equals $I\boldsymbol{\omega}$ *(Capote & Mandawe p. 371)*.
>
> Formula: $\mathbf{L} = \mathbf{r}\times\mathbf{p} = m(\mathbf{r}\times\mathbf{v})$ ($L = mrv\sin\theta$), $\quad \mathbf{L} = I\boldsymbol{\omega}$
>
> Units: $\text{kg}\cdot\text{m}^2/\text{s} = \text{N}\cdot\text{m}\cdot\text{s}$ in SI; $\text{slug}\cdot\text{ft}^2/\text{s} = \text{lb}_f\cdot\text{ft}\cdot\text{s}$ in English.
>
> Example: a $0.50\ \text{lb}_m$ lug nut $0.50\ \text{ft}$ from an axle spinning at $600\ \text{rpm}$ ($62.83\ \text{rad/s}$) has $L = \frac{0.50}{32.174}(0.50)^2(62.83) = 0.244\ \text{ft}\cdot\text{lb}_f\cdot\text{s}$.

Differentiating $\mathbf{L} = \mathbf{r}\times\mathbf{p}$ with respect to time gives $\frac{d\mathbf{L}}{dt} = \mathbf{v}\times(m\mathbf{v}) + \mathbf{r}\times\frac{d\mathbf{p}}{dt} = \mathbf{r}\times\sum\mathbf{F}_{\text{ext}} = \sum\boldsymbol{\tau}_{\text{ext}}$. Integrating over time defines **angular impulse** $\mathbf{J}_{\text{ang}}$:

$$\sum \boldsymbol{\tau}_{\text{ext}} = \frac{d\mathbf{L}}{dt}, \qquad \mathbf{J}_{\text{ang}} = \int_{t_1}^{t_2} \boldsymbol{\tau}_{\text{ext}}\,dt = \boldsymbol{\tau}_{\text{avg}}\Delta t = \mathbf{r}\times\mathbf{J}_{\text{lin}} = \Delta\mathbf{L}$$

Capote & Mandawe denote angular momentum by $H$ and angular impulse by $J$, but contain symbol collisions and typos on those pages that need care.[^capote-angular-typo]

### 3.2 Conservation of angular momentum

When the net external torque about an axis or pivot vanishes ($\sum \boldsymbol{\tau}_{\text{ext}} = \mathbf{0}$), total system angular momentum stays constant:

$$\mathbf{L}_i = \mathbf{L}_f \implies I_1 \omega_1 = I_2 \omega_2 \quad \text{(fixed symmetry axis)}$$

Although angular momentum $L$ stays conserved when a spinning skater or turntable assembly pulls mass inward ($I_2 < I_1$), **rotational kinetic energy increases**:

$$K_{\text{rot}} = \frac{1}{2}I\omega^2 = \frac{L^2}{2I}$$

Because $L$ is fixed while $I$ decreases, $K_2 / K_1 = I_1 / I_2 > 1$: the person or internal actuator performs positive mechanical work pulling the masses inward against centrifugal inertia. Conversely, in a rotational collision (such as dropping a stationary disk onto a rotating turntable), internal friction brings both disks to a common $\omega_f$; total $L$ stays conserved while sliding friction dissipates mechanical energy as heat.[^capote-system-momentum]

![[phys1-5-03-angular-momentum-gyroscope.png|560]]
*Left: conservation of angular momentum when mass moves radially inward ($I_1\omega_1 = I_2\omega_2$ while $K = L^2/(2I)$ rises). Right: torque $\boldsymbol{\tau} = \mathbf{r}_{\text{cm}}\times M\mathbf{g}$ perpendicular to spin $\mathbf{L}$ drives steady horizontal precession at $\Omega = \tau / L$.*

### 3.3 Gyroscopic precession

When a flywheel spinning rapidly with angular momentum $\mathbf{L} = I\boldsymbol{\omega}$ along a horizontal axle is supported at a pivot distance $r_{\text{cm}}$ from its center of mass, gravity exerts a horizontal torque $\boldsymbol{\tau} = \mathbf{r}_{\text{cm}}\times M\mathbf{g}$ **perpendicular** to $\mathbf{L}$. Because $d\mathbf{L} = \boldsymbol{\tau}\,dt$ is perpendicular to $\mathbf{L}$, it changes the **direction** of $\mathbf{L}$ without changing its magnitude and swings the axle in a horizontal circle.

In the fast-spin limit ($L_{\text{spin}} \gg I_z \Omega$), the infinitesimal sweep angle in time $dt$ is $d\phi = \frac{|d\mathbf{L}|}{L} = \frac{\tau\,dt}{L}$, giving the **steady precession angular speed** $\Omega$:

$$\Omega = \frac{d\phi}{dt} = \frac{\tau}{L} = \frac{M g r_{\text{cm}}}{I\omega}$$

Spinning the wheel faster ($\omega$ larger) increases $L$, slows the precession rate $\Omega$, and keeps the gyroscope from tilting rapidly.

> [!example] Worked Example 5. Rotational collision and steady gyroscopic precession
> (a) A horizontal turntable with moment of inertia $I_t = 4.50\ \text{kg}\cdot\text{m}^2$ rotates freely at $\omega_1 = 3.00\ \text{rad/s}$. A uniform solid disk of mass $m_d = 2.00\ \text{kg}$ and radius $R_d = 0.50\ \text{m}$ is dropped coaxially from rest onto the turntable and sticks without external torque. Find the final angular velocity $\omega_2$ and the kinetic energy lost. (b) Separately, a gyroscope rotor of mass $M_g = 1.80\ \text{kg}$ and radius of gyration $k_g = 0.120\ \text{m}$ spins at $N = 3600\ \text{rpm}$ on a horizontal shaft pivoted at distance $r_{\text{cm}} = 0.150\ \text{m}$ from the rotor's center of mass. Compute its steady precession angular speed $\Omega$ in $\text{rad/s}$ and $\text{rpm}$.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; negligible bearing torque in (a); rapid-spin approximation ($L_{\text{spin}} \gg L_{\text{prec}}$) in (b).
>
> **Part (a): Coaxial disk drop**
> $$I_d = \frac{1}{2}m_d R_d^2 = \frac{1}{2}(2.00\ \text{kg})(0.50\ \text{m})^2 = 0.250\ \text{kg}\cdot\text{m}^2$$
> $$I_{\text{tot}} = I_t + I_d = 4.50 + 0.250 = 4.75\ \text{kg}\cdot\text{m}^2$$
> $$\omega_2 = \frac{I_t \omega_1}{I_{\text{tot}}} = \frac{(4.50\ \text{kg}\cdot\text{m}^2)(3.00\ \text{rad/s})}{4.75\ \text{kg}\cdot\text{m}^2} = 2.842\ \text{rad/s}$$
> $$K_1 = \frac{1}{2}(4.50)(3.00)^2 = 20.25\ \text{J}, \qquad K_2 = \frac{1}{2}(4.75)(2.8421)^2 = 19.18\ \text{J}$$
> $$\Delta K_{\text{lost}} = K_1 - K_2 = 20.25 - 19.184 = 1.07\ \text{J} \quad (5.26\%\text{ dissipated})$$
>
> **Part (b): Gyroscopic precession**
> $$I_g = M_g k_g^2 = (1.80\ \text{kg})(0.120\ \text{m})^2 = 0.02592\ \text{kg}\cdot\text{m}^2$$
> $$\omega = \frac{2\pi(3600)}{60} = 376.99\ \text{rad/s}, \qquad L = I_g\omega = (0.02592)(376.991) = 9.772\ \text{kg}\cdot\text{m}^2/\text{s}$$
> $$\tau = M_g g r_{\text{cm}} = (1.80\ \text{kg})(9.81\ \text{m/s}^2)(0.150\ \text{m}) = 2.649\ \text{N}\cdot\text{m}$$
> $$\Omega = \frac{\tau}{L} = \frac{2.6487\ \text{N}\cdot\text{m}}{9.7716\ \text{kg}\cdot\text{m}^2/\text{s}} = 0.2711\ \text{rad/s} \quad \left(\frac{0.2711 \times 60}{2\pi} = 2.59\ \text{rpm}\right)$$
>
> > [!success] Answer
> > (a) $\omega_2 = 2.84\ \text{rad/s}$, with $1.07\ \text{J}$ ($5.26\%$) lost as frictional heat. (b) $\Omega = 0.271\ \text{rad/s}$ ($2.59\ \text{rpm}$).

---

## 4. Static equilibrium and elasticity

### 4.1 Conditions for static equilibrium and support reactions

> [!info] Static equilibrium
> A rigid body is in **static equilibrium** when it experiences neither linear acceleration nor angular acceleration—requiring both zero net external force and zero net external torque about any chosen point *(Capote & Mandawe p. 374; Lesson 13, slides 15, 18)*.
>
> Formula: $\sum F_x = 0$, $\ \sum F_y = 0$, $\ \sum F_z = 0$ and $\sum M_x = 0$, $\ \sum M_y = 0$, $\ \sum M_z = 0$ (three equations $\sum F_x = 0, \sum F_y = 0, \sum M_O = 0$ in 2D coplanar statics).
>
> Example: a beam supported at two ends with known loads yields two vertical reactions and zero horizontal reaction from the three 2D equations.

Force equilibrium alone ($\sum\mathbf{F} = \mathbf{0}$, or a closed force polygon) does not guarantee static equilibrium: a pure **couple** has zero resultant force yet turns the body unless $\sum M_O = 0$ also holds *(Lesson 13, slides 15–16, 18)*. When unknown support reactions outnumber the independent equilibrium equations (more than 3 in 2D, or 6 in 3D), the structure is **statically indeterminate** and requires deformation compatibility equations from Section 4.2 to solve *(Lesson 13, slide 36)*.

| Support / connection | Unknown reactions | Direction & notes | Source |
|---|---|---|---|
| **Cable, rope, or link** | 1 ($T$) | Tension directed strictly along the cable axis away from the body | Capote p. 374 |
| **Roller, rocker, or smooth surface** | 1 ($N$) | Normal compressive force perpendicular to the supporting surface | Capote p. 374; Lesson 13 sl. 22 |
| **External pin or hinge** | 2 ($F_x, F_y$) | Horizontal and vertical components; resultant $R = \sqrt{F_x^2 + F_y^2}$ | Capote p. 375 |
| **Fixed / built-in wall support** | 3 ($F_x, F_y, M$) | Axial force, transverse shear force, and bending moment | Capote p. 375; Lesson 13 sl. 38 |

Weight acts through the **center of gravity** (CG), the point through which the resultant gravitational force passes regardless of orientation *(Lesson 13, slide 21)*. As established in [[M2B.4 Work, Energy, Power, and Linear Momentum]], the CG coincides with the **center of mass** whenever $g$ is uniform over the body, and both coincide with the geometric **centroid** (or **barycenter**) when density is uniform *(Lesson 13, slide 20; Lesson 14, slides 147–148)*.

![[phys1-5-04-equilibrium-stress-strain.png|560]]
*Left: 2D free-body diagram of a hinged boom showing pin reactions $A_x, A_y$, cable tension $T$, and distributed/end weights. Right: engineering stress-strain curve of a ductile metal marking the proportional limit, elastic limit, yield point, ultimate strength, and rupture.*

> [!example] Worked Example 6. 2D static equilibrium of a hinged boom
> A uniform horizontal boom $AB$ of length $L = 4.00\ \text{m}$ and mass $M_b = 120\ \text{kg}$ is hinged to a vertical wall at $A$ and held by a cable attached at $C$ ($x_c = 3.00\ \text{m}$ from $A$) anchored to the wall at $D$ ($y_d = 2.25\ \text{m}$ directly above $A$). A load of mass $m_L = 400\ \text{kg}$ hangs from the tip $B$. Find the cable tension $T$ and the magnitude and direction of the pin reaction at $A$.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; uniform boom weight acts at $L/2 = 2.00\ \text{m}$; 3-4-5 cable geometry gives $\sin\theta = 0.600$ and $\cos\theta = 0.800$.
>
> **Step 1: Compute weights and take moments about hinge $A$**
> $$W_b = M_b g = (120\ \text{kg})(9.81\ \text{m/s}^2) = 1177.2\ \text{N}, \qquad W_L = m_L g = (400\ \text{kg})(9.81\ \text{m/s}^2) = 3924.0\ \text{N}$$
> $$\sum M_A = 0 \implies (T\sin\theta)(3.00\ \text{m}) - W_b(2.00\ \text{m}) - W_L(4.00\ \text{m}) = 0$$
> $$T(0.600)(3.00) = 1177.2(2.00) + 3924.0(4.00) = 2354.4 + 15{,}696.0 = 18{,}050.4\ \text{N}\cdot\text{m}$$
> $$T = \frac{18{,}050.4}{1.80} = 10{,}028\ \text{N} = 10.03\ \text{kN}$$
>
> **Step 2: Resolve horizontal and vertical force equilibrium**
> $$\sum F_x = 0 \implies A_x - T\cos\theta = 0 \implies A_x = (10{,}028\ \text{N})(0.800) = +8022.4\ \text{N}\ \text{(rightward)}$$
> $$\sum F_y = 0 \implies A_y + T\sin\theta - W_b - W_L = 0$$
> $$A_y = 1177.2 + 3924.0 - 10{,}028(0.600) = 5101.2 - 6016.8 = -915.6\ \text{N}\ \text{(downward)}$$
> $$R_A = \sqrt{A_x^2 + A_y^2} = \sqrt{(8022.4)^2 + (-915.6)^2} = 8074.5\ \text{N} = 8.07\ \text{kN}$$
> $$\phi_A = \tan^{-1}\left(\frac{-915.6}{8022.4}\right) = -6.51^\circ\ \text{(below }+x\text{)}$$
>
> > [!success] Answer
> > $T = 10.03\ \text{kN}$; pin reaction $R_A = 8.07\ \text{kN}$ directed $6.51^\circ$ below the horizontal ($A_x = 8.02\ \text{kN}$ right, $A_y = 0.916\ \text{kN}$ down).

### 4.2 Stress, strain, Hooke's law, and elastic moduli

**Elasticity** is the property by which a deformed body recovers its original size and shape once deforming loads are removed *(Lesson 14, slide 32)*. Internal force intensity is **stress** ($\sigma = F/A$ for normal forces perpendicular to $A$, or $\tau = F/A_s$ for shear forces parallel to $A_s$, with SI unit $\text{Pa} = \text{N/m}^2$ and $1\ \text{MPa} = 1\ \text{N/mm}^2$), while dimensionless relative deformation is **strain** ($\varepsilon = \delta / L$) *(Capote & Mandawe pp. 376, 382; Lesson 13, slides 50–51, 62–64)*.

> [!info] Hooke's law and the three elastic moduli ($E, G, B$)
> Within the **proportional limit**, stress is directly proportional to strain *(Capote & Mandawe pp. 382–386; Lesson 13, slides 44–49, 59, 61)*:[^capote-hooke-typo]
> - **Young's modulus (modulus of elasticity, $E$):** ratio of normal tensile/compressive stress to longitudinal strain, $E = \sigma / \varepsilon \implies \delta = \dfrac{PL}{AE}$.
> - **Shear modulus (modulus of rigidity, $G$):** ratio of shear stress to angular shear strain $\gamma = \delta_s / L$, $G = \tau / \gamma \implies \delta_s = \dfrac{PL}{A_s G}$.
> - **Bulk modulus ($B$ or $K$) and compressibility ($\beta$):** ratio of hydrostatic pressure increase $\Delta p$ to fractional volume decrease, $B = -\dfrac{\Delta p}{\Delta V / V_0}$, with **compressibility** $\beta = \dfrac{1}{B}$ *(Lesson 13, slide 59; Lesson 14, slide 12)*.
>
> Units: $E, G, B$ in $\text{Pa}$, $\text{MPa}$, $\text{GPa}$, or $\text{psi}$; $\beta$ in $\text{Pa}^{-1}$ or $\text{psi}^{-1}$.
>
> Example: steel has $E = 207\ \text{GPa}$ ($30\times 10^6\ \text{psi}$), $G \approx 80\text{–}83\ \text{GPa}$ ($11.5\text{–}12\times 10^6\ \text{psi}$), and $\nu \approx 0.30$ *(ES Tables pp. 30–31)*.

For homogeneous isotropic materials, **Poisson's ratio** $\nu = -\varepsilon_{\text{lateral}} / \varepsilon_{\text{longitudinal}}$ measures transverse contraction under tension ($0 \le \nu < 0.5$ for stable solids) and links the three moduli together *(Lesson 13, slides 56, 65)*:

$$E = 2G(1 + \nu) = 3B(1 - 2\nu)$$

Capote & Mandawe (pp. 384–385) also record three classic variable-force axial elongation results: self-weight elongation of a uniform hanging bar $\delta = \frac{\rho g L^2}{2E} = \frac{MgL}{2AE}$, self-weight elongation of a hanging cone $\delta = \frac{\rho g L^2}{6E}$, and centrifugal stretch of a uniform rod rotating about one end $\delta = \frac{\rho \omega^2 L^3}{3E}$.

On a tensile test curve (Figure 4, right), the **proportional limit** ends linear Hooke's law behavior, the **elastic limit** is the threshold of permanent (**plastic**) deformation, the **yield point** begins rapid strain at nearly constant stress, the **ultimate strength** is the highest stress ordinate, and **ductility** vs. **malleability** measure plastic elongation in tension vs. flattening under compression *(Lesson 13, slides 41–42, 48, 52, 66; Lesson 14, slide 3)*. Design working stress stays bounded by **factor of safety** $\text{FS} = \sigma_u / \sigma_{\text{allow}}$ (see [[D3B.1 Columns and Struts]] for stability limits).

| Material | $E$ ($\text{GPa}$ / $\text{psi}$) | $G$ ($\text{GPa}$ / $\text{psi}$) | $\nu$ (dimensionless) | Source |
|---|---|---|---|---|
| **Structural / carbon steel** | $207\ \text{GPa}$ ($30\times 10^6\ \text{psi}$); $200\ \text{GPa}$ common | $80\text{–}83\ \text{GPa}$ ($11.5\text{–}12\times 10^6\ \text{psi}$) | $0.25\text{–}0.30$ (use $0.30$) | ES Tables pp. 30–31; Lesson 13 sl. 47 |
| **Aluminum alloys** | $69\text{–}70\ \text{GPa}$ ($10\times 10^6\ \text{psi}$) | $\sim 26\ \text{GPa}$ ($3.8\times 10^6\ \text{psi}$) | $\sim 0.33$ | ES Tables p. 32 |

> [!tip] Quick fact
> - As Poisson's ratio $\nu \to 0.5$ (nearly incompressible rubber or water), bulk modulus $B = \frac{E}{3(1 - 2\nu)} \to \infty$ and compressibility $\beta = 1/B \to 0$.
> - Always match stress-strain units before multiplying: $1\ \text{MPa} = 1\ \text{N/mm}^2$ and $1\ \text{GPa} = 10^3\ \text{MPa} = 10^9\ \text{Pa}$ *(ES Tables p. 29)*.

> [!example] Worked Example 7. Axial, lateral, shear, and hydrostatic bulk deformation
> (a) A square steel bar $40\ \text{mm} \times 40\ \text{mm}$ in cross-section and $L = 2.50\ \text{m}$ long carries an axial tensile load $P = 180\ \text{kN}$ ($E = 207\ \text{GPa}$, $\nu = 0.30$). Find the axial stress $\sigma$, axial elongation $\delta_L$, lateral contraction $\delta_w$, and implied $G$ and $B$. (b) An elastomeric isolation pad ($A_s = 0.020\ \text{m}^2$, thickness $t = 50\ \text{mm}$, $G = 1.20\ \text{MPa}$) carries a horizontal shear force $F_s = 3.00\ \text{kN}$; find its shear strain $\gamma$ and top-face shear displacement $\delta_s$. (c) At ocean depth $h = 4000\ \text{m}$ ($\rho = 1030\ \text{kg/m}^3$, $B_w = 2.20\ \text{GPa}$), find seawater's fractional volume change $\Delta V / V_0$ and compressibility $\beta$.
>
> **Basis.** Linear isotropic elasticity throughout; $g = 9.81\ \text{m/s}^2$; hydrostatic pressure rise $\Delta p = \rho g h$.
>
> **Part (a): Steel bar axial and lateral deformation**
> $$A = (0.040\ \text{m})^2 = 1.60\times 10^{-3}\ \text{m}^2, \qquad \sigma = \frac{180\times 10^3\ \text{N}}{1.60\times 10^{-3}\ \text{m}^2} = 112.5\ \text{MPa}$$
> $$\varepsilon_{\text{long}} = \frac{\sigma}{E} = \frac{112.5\times 10^6\ \text{Pa}}{207\times 10^9\ \text{Pa}} = 5.435\times 10^{-4}$$
> $$\delta_L = \varepsilon_{\text{long}} L = (5.4348\times 10^{-4})(2500\ \text{mm}) = 1.359\ \text{mm}$$
> $$\delta_w = -\nu\,\varepsilon_{\text{long}}\,w = -0.30(5.4348\times 10^{-4})(40\ \text{mm}) = -0.00652\ \text{mm}$$
> $$G = \frac{E}{2(1 + \nu)} = \frac{207\ \text{GPa}}{2(1.30)} = 79.6\ \text{GPa}, \qquad B = \frac{E}{3(1 - 2\nu)} = \frac{207\ \text{GPa}}{3(0.40)} = 172.5\ \text{GPa}$$
>
> **Part (b): Elastomeric pad shear**
> $$\tau = \frac{F_s}{A_s} = \frac{3000\ \text{N}}{0.020\ \text{m}^2} = 150.0\ \text{kPa}$$
> $$\gamma = \frac{\tau}{G} = \frac{150\times 10^3\ \text{Pa}}{1.20\times 10^6\ \text{Pa}} = 0.125\ \text{rad}, \qquad \delta_s = \gamma t = (0.125)(50\ \text{mm}) = 6.25\ \text{mm}$$
>
> **Part (c): Seawater bulk compression**
> $$\Delta p = \rho g h = (1030\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(4000\ \text{m}) = 40.42\ \text{MPa}$$
> $$\frac{\Delta V}{V_0} = -\frac{\Delta p}{B_w} = -\frac{40.417\times 10^6\ \text{Pa}}{2.20\times 10^9\ \text{Pa}} = -0.01837 \quad (-1.84\%)$$
> $$\beta = \frac{1}{B_w} = \frac{1}{2.20\times 10^9\ \text{Pa}} = 4.55\times 10^{-10}\ \text{Pa}^{-1}$$
>
> > [!success] Answer
> > (a) $\sigma = 112.5\ \text{MPa}$, $\delta_L = 1.36\ \text{mm}$, $\delta_w = -6.52\times 10^{-3}\ \text{mm}$, $G = 79.6\ \text{GPa}$, $B = 172.5\ \text{GPa}$. (b) $\gamma = 0.125\ \text{rad}$, $\delta_s = 6.25\ \text{mm}$. (c) $\Delta V/V_0 = -1.84\%$, $\beta = 4.55\times 10^{-10}\ \text{Pa}^{-1}$.

---

## 5. Universal gravitation and orbital mechanics

### 5.1 Newton's Law of Universal Gravitation and gravitational field

> [!info] Newton's Law of Universal Gravitation
> Every particle in the universe attracts every other particle with a force directly proportional to the product of their masses and inversely proportional to the square of the center-to-center distance between them *(Capote & Mandawe p. 362; Lesson 14, slide 129)*.
>
> Formula: $F = G\dfrac{m_1 m_2}{r^2}$
>
> Units: $F$ in $\text{N}$; $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$ (CODATA 2022).[^capote-g-codata][^es-g-unit]
>
> Example: between Earth ($M_E = 5.972\times 10^{24}\ \text{kg}$) and a $1\ \text{kg}$ mass at mean radius $R_E = 6.371\times 10^6\ \text{m}$, $F = 9.82\ \text{N}$.

By Newton's **Shell Theorem**, a spherically symmetric mass distribution $M$ attracts any external mass $m$ at distance $r \ge R$ as if all of $M$ were concentrated at its center, while inside a uniform sphere ($r < R$) only the enclosed mass $M_{\text{enc}} = M(r/R)^3$ pulls inward:

$$g(r) = \frac{GM}{r^2} = g_0\left(\frac{R}{r}\right)^2 \quad (r \ge R), \qquad g(r) = g_0\left(\frac{r}{R}\right) \quad (r < R)$$

At altitude $h$ above Earth's surface ($r = R_E + h$), gravitational acceleration drops as $g(h) = \frac{GM_E}{(R_E + h)^2}$.

### 5.2 Gravitational potential energy and escape speed

Over planetary distances where $g(r)$ varies with $1/r^2$, $U = mgh$ no longer holds. Defining the zero of potential energy at infinite separation ($U(\infty) = 0$) and integrating $dU = -\mathbf{F}\cdot d\mathbf{r} = +\frac{GMm}{r^2}dr$ from $\infty$ to $r$ yields the exact **universal gravitational potential energy**:

$$U(r) = -\frac{GMm}{r}$$

Near the surface ($r = R_E + h$, $h \ll R_E$), expanding $\Delta U = -\frac{GMm}{R_E+h} + \frac{GMm}{R_E} = \frac{GMm}{R_E^2}\frac{h}{1+h/R_E} \approx m g_0 h$ recovers the local flat-Earth formula from [[M2B.4 Work, Energy, Power, and Linear Momentum]].

A projectile launched from radius $R$ reaches $r \to \infty$ with zero residual speed ($E = K + U = 0$) at the **escape speed** $v_e$:

$$\frac{1}{2}m v_e^2 - \frac{GMm}{R} = 0 \implies v_e = \sqrt{\frac{2GM}{R}} = \sqrt{2 g_0 R}$$

![[phys1-5-05-gravitation-kepler-orbits.png|560]]
*Left: normalized gravitational field $g(r)$ (linear inside, inverse-square outside) and negative potential well $U(r)$ with bound states $E < 0$. Right: elliptical orbit with Earth at one focus, perigee, apogee, and equal-area wedges.*

> [!example] Worked Example 8. Altitude gravity, escape speed, and non-uniform-g launch
> Using CODATA $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$, $M_E = 5.972\times 10^{24}\ \text{kg}$, and mean radius $R_E = 6.371\times 10^6\ \text{m}$: (a) find Earth's surface field $g_0$, the gravitational acceleration at orbital altitude $h = 1600\ \text{km}$, and Earth's escape speed $v_e$. (b) A sounding payload is launched vertically from Earth's surface at $v_0 = 8.00\ \text{km/s}$ (neglecting air drag and Earth rotation). Compute its exact maximum altitude $h_{\max}$ and compare against the invalid constant-$g$ estimate $v_0^2/(2g_0)$.
>
> **Basis.** Spherically symmetric Earth; $U(\infty) = 0$; mechanical energy conserved after burnout.
>
> **Part (a): Surface $g_0$, altitude $g(h)$, and escape speed**
> $$g_0 = \frac{GM_E}{R_E^2} = \frac{(6.67430\times 10^{-11})(5.972\times 10^{24})}{(6.371\times 10^6)^2} = 9.820\ \text{m/s}^2$$
> $$g(1600\ \text{km}) = \frac{GM_E}{(R_E + h)^2} = 9.820\left(\frac{6371}{6371 + 1600}\right)^2 = 9.820(0.6388) = 6.273\ \text{m/s}^2$$
> $$v_e = \sqrt{\frac{2GM_E}{R_E}} = \sqrt{\frac{2(6.67430\times 10^{-11})(5.972\times 10^{24})}{6.371\times 10^6}} = 11{,}186\ \text{m/s} = 11.19\ \text{km/s}$$
>
> **Part (b): Exact maximum altitude**
> $$\frac{1}{2}m v_0^2 - \frac{GM_E m}{R_E} = -\frac{GM_E m}{r_{\max}} \implies \frac{1}{r_{\max}} = \frac{1}{R_E} - \frac{v_0^2}{2GM_E}$$
> $$\frac{1}{r_{\max}} = \frac{1}{6.371\times 10^6} - \frac{(8000)^2}{2(3.9859\times 10^{14})} = 1.5696\times 10^{-7} - 8.0283\times 10^{-8} = 7.6678\times 10^{-8}\ \text{m}^{-1}$$
> $$r_{\max} = 1.3042\times 10^7\ \text{m} = 13{,}042\ \text{km}, \qquad h_{\max} = r_{\max} - R_E = 6671\ \text{km}$$
> $$\text{Constant-}g\text{ error: } \frac{v_0^2}{2(9.81)} = \frac{6.40\times 10^7}{19.62} = 3262\ \text{km} \quad (\text{underpredicts by } 51\%)$$
>
> > [!success] Answer
> > (a) $g_0 = 9.82\ \text{m/s}^2$ (vs. $9.74\ \text{m/s}^2$ using ES Tables' rounded $R_E = 6400\ \text{km}$ and $M_E = 5.98\times 10^{24}\ \text{kg}$), $g(1600\ \text{km}) = 6.27\ \text{m/s}^2$, $v_e = 11.19\ \text{km/s}$. (b) Exact $h_{\max} = 6671\ \text{km}$.

### 5.3 Kepler's three laws and satellite orbits

> [!info] Kepler's Three Laws of Planetary Motion
> Kepler's empirical laws govern planets, moons, comets, and artificial satellites under an inverse-square central gravitational force *(Lesson 14, slides 130–131)*:
> 1. **Law of Orbits:** Bound orbits are ellipses with the central mass at one **focus**, characterized by semi-major axis $a$, eccentricity $e = c/a$, closest approach (**perigee** for Earth, $r_p = a(1-e)$), and farthest point (**apogee**, $r_a = a(1+e)$).[^lesson14-kepler-q131]
> 2. **Law of Areas:** The radial line from focus to satellite sweeps out equal areas in equal times ($\frac{dA}{dt} = \frac{L}{2m} = \text{const}$), because central gravity exerts zero torque ($\boldsymbol{\tau} = \mathbf{r}\times\mathbf{F} = \mathbf{0}$) and conserves angular momentum ($r_p v_p = r_a v_a$).
> 3. **Law of Periods:** The square of the orbital period is proportional to the cube of the semi-major axis, $T^2 = \dfrac{4\pi^2}{GM} a^3$.
>
> Example: for a circular orbit ($a = r$), equating $\frac{GMm}{r^2} = m\frac{v^2}{r} = m\left(\frac{2\pi}{T}\right)^2 r$ directly yields $T^2 = \frac{4\pi^2}{GM}r^3$.

For any bound circular or elliptical orbit of semi-major axis $a$, combining $v_{\text{orb,circ}} = \sqrt{GM/r}$ with $U = -GMm/r$ gives the **orbital energy** and **vis-viva equation**:

$$E = K + U = -\frac{GMm}{2a} < 0, \qquad v^2 = GM\left(\frac{2}{r} - \frac{1}{a}\right)$$

Notice that at any radius $r$, escape speed is exactly $\sqrt{2}$ times circular orbital speed ($v_e = \sqrt{2}\,v_{\text{orb}}$).

> [!tip] Quick fact
> - For an elliptical orbit, $a = \frac{r_p + r_a}{2}$ and eccentricity $e = \frac{r_a - r_p}{r_a + r_p}$.
> - Speed is maximum at perigee ($r_p$) and minimum at apogee ($r_a$) in keeping with $r_p v_p = r_a v_a$.
> - Total orbital energy $E = -\frac{GMm}{2a}$ depends **only** on semi-major axis $a$, not on eccentricity $e$; a more tightly bound (smaller $a$) orbit has lower total energy $E$ but **higher** orbital speed.

> [!example] Worked Example 9. Geostationary orbit and elliptical transfer orbit
> Using $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$, $M_E = 5.972\times 10^{24}\ \text{kg}$, and $R_E = 6371\ \text{km}$: (a) find the orbital radius $r_{\text{geo}}$, altitude $h_{\text{geo}}$, and orbital speed $v_{\text{geo}}$ of a geostationary satellite matching Earth's sidereal rotation period $T = 86{,}164\ \text{s}$. (b) A satellite moves in an elliptical transfer orbit with perigee radius $r_p = 6700\ \text{km}$ and apogee radius $r_a = 42{,}200\ \text{km}$. Find its semi-major axis $a$, eccentricity $e$, speeds $v_p$ and $v_a$, and orbital period $T_{\text{ell}}$.
>
> **Basis.** Two-body point-mass gravity ($GM_E = 3.9859\times 10^{14}\ \text{m}^3/\text{s}^2$).
>
> **Part (a): Geostationary circular orbit**
> $$a_{\text{geo}} = \left(\frac{GM_E T^2}{4\pi^2}\right)^{1/3} = \left(\frac{(3.9859\times 10^{14})(86{,}164)^2}{4\pi^2}\right)^{1/3} = (7.4962\times 10^{22})^{1/3} = 4.2164\times 10^7\ \text{m} = 42{,}164\ \text{km}$$
> $$h_{\text{geo}} = a_{\text{geo}} - R_E = 42{,}164 - 6371 = 35{,}793\ \text{km}$$
> $$v_{\text{geo}} = \sqrt{\frac{GM_E}{a_{\text{geo}}}} = \sqrt{\frac{3.9859\times 10^{14}}{4.2164\times 10^7}} = 3075\ \text{m/s} = 3.075\ \text{km/s}$$
>
> **Part (b): Elliptical transfer orbit**
> $$a = \frac{r_p + r_a}{2} = \frac{6700 + 42{,}200}{2} = 24{,}450\ \text{km}, \qquad e = \frac{42{,}200 - 6700}{42{,}200 + 6700} = 0.7260$$
> $$v_p = \sqrt{GM_E\left(\frac{2}{r_p} - \frac{1}{a}\right)} = \sqrt{3.9859\times 10^{14}\left(\frac{2}{6.700\times 10^6} - \frac{1}{2.445\times 10^7}\right)} = 10{,}133\ \text{m/s} = 10.13\ \text{km/s}$$
> $$v_a = v_p\frac{r_p}{r_a} = (10{,}133\ \text{m/s})\left(\frac{6700}{42{,}200}\right) = 1609\ \text{m/s} = 1.609\ \text{km/s}$$
> $$T_{\text{ell}} = 2\pi\sqrt{\frac{a^3}{GM_E}} = 2\pi\sqrt{\frac{(2.445\times 10^7)^3}{3.9859\times 10^{14}}} = 38{,}048\ \text{s} = 10.57\ \text{h}$$
>
> > [!success] Answer
> > (a) $r_{\text{geo}} = 42{,}164\ \text{km}$, $h_{\text{geo}} = 35{,}793\ \text{km}$, $v_{\text{geo}} = 3.075\ \text{km/s}$. (b) $a = 24{,}450\ \text{km}$, $e = 0.7260$, $v_p = 10.13\ \text{km/s}$, $v_a = 1.609\ \text{km/s}$, $T_{\text{ell}} = 10.57\ \text{h}$.

---

## 6. Self-checks

> [!question]- 1. A solid cylinder and a hollow hoop of the same mass $M$ and radius $R$ roll without slipping down the same incline from rest. Which reaches the bottom first, and does changing the mass to $2M$ alter the winner?
> > [!success]- Answer
> > The **solid cylinder** wins because its shape factor $c = I_{\text{cm}}/(mR^2) = \frac{1}{2}$ is smaller than the hoop's $c = 1$, giving $a_{\text{cyl}} = \frac{2}{3}g\sin\theta > a_{\text{hoop}} = \frac{1}{2}g\sin\theta$. Doubling mass $M$ cancels out of $a_{\text{cm}} = \frac{g\sin\theta}{1+c}$, so the winner is unchanged.

> [!question]- 2. A board problem asks for the inertia of a cylinder ($R = 0.5\ \text{m}$, $m = 4\ \text{kg}$) spinning at $300\ \text{rpm}$ for $10\ \text{s}$, and another problem asks for the moment of inertia of a $2\ \text{in.}\times 24\ \text{in.}$ beam section. Why do their units differ?
> > [!success]- Answer
> > The cylinder problem asks for **mass moment of inertia** ($I = \frac{1}{2}mR^2 = 0.50\ \text{kg}\cdot\text{m}^2$, independent of $\omega$ and time), with dimensions $ML^2$. The beam section asks for **area moment of inertia** ($I = bh^3/12 = 2304\ \text{in.}^4$), with dimensions $L^4$.

> [!question]- 3. When a spinning ice skater or rotating stool system pulls weights radially inward with zero external torque, angular momentum $L$ stays constant while kinetic energy $K$ rises. Where does the extra kinetic energy come from?
> > [!success]- Answer
> > Pulling the weights inward against their outward inertia requires an inward force acting through a radial displacement, so the internal agent performs positive mechanical work $W_{\text{int}} = \Delta K = \frac{L^2}{2I_2} - \frac{L^2}{2I_1} > 0$.

> [!question]- 4. If the force polygon of all external forces acting on a rigid beam closes ($\sum\mathbf{F} = \mathbf{0}$), is the beam guaranteed to be in static equilibrium?
> > [!success]- Answer
> > No. A closed force polygon guarantees only translational equilibrium ($\sum\mathbf{F} = \mathbf{0}$). Two equal, opposite, non-collinear forces form a couple whose force polygon closes yet produces a nonzero net moment $\sum M \ne 0$.

> [!question]- 5. Can a stable homogeneous isotropic solid have a Poisson's ratio $\nu = 0.60$?
> > [!success]- Answer
> > No. Because $E = 3B(1 - 2\nu)$ and both $E > 0$ and $B > 0$ for stable isotropic solids, Poisson's ratio must satisfy $\nu < 0.50$ (for $\nu = 0.60$, $B$ would be negative, so the solid would expand under hydrostatic compression).

> [!question]- 6. A student calculates the work required to lift a $500\ \text{kg}$ satellite from Earth's surface ($R_E = 6371\ \text{km}$) to altitude $h = R_E$ using $W = mgh$. Why is that answer twice too large?
> > [!success]- Answer
> > Gravity weakens as $1/r^2$ above the surface and drops to $g_0/4$ at $r = 2R_E$. Exact integration gives $\Delta U = GM_E m\left(\frac{1}{R_E} - \frac{1}{2R_E}\right) = \frac{1}{2}\left(\frac{GM_E}{R_E^2}\right)mR_E = \frac{1}{2}mg_0 R_E$, half of $mg_0 R_E$.

> [!question]- 7. At which point in an elliptical orbit does a satellite have maximum speed and maximum magnitude of gravitational potential energy $|U|$?
> > [!success]- Answer
> > Both occur at **perigee** ($r = r_p$, closest to the central focus): angular momentum conservation ($r_p v_p = r_a v_a$) maximizes speed at minimum $r$, while $U = -GMm/r$ reaches its deepest negative value (maximum $|U|$) at $r_p$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Rotational kinematics, rpm conversions, and rim acceleration
- **Spot it:** gives speed in $\text{rpm}$ or $\text{rev/s}$, time $t$ or revolutions, and asks for $\alpha$, $\theta$, or particle $v, a_t, a_c$ at radius $r$.
- **3-Minute Steps:**
  1. Convert rpm to $\text{rad/s}$ immediately: $\omega = \frac{2\pi N}{60}$.
  2. Apply $\omega_f = \omega_0 + \alpha t$, $\theta = \frac{1}{2}(\omega_0 + \omega_f)t$, or $\omega_f^2 - \omega_0^2 = 2\alpha\theta$.
  3. Multiply by $r$: $v = r\omega$, $a_t = r\alpha$, $a_c = r\omega^2$, $a = \sqrt{a_t^2 + a_c^2}$.
- **Traps & conventions:** Never plug $\text{rpm}$ or degrees into $v = r\omega$ or $a_c = r\omega^2$. Convert revolutions to radians ($\times 2\pi$) before dividing by $r$ or $t$.
- **Sanity check:** $100\ \text{rpm} \approx 10.47\ \text{rad/s}$, and for spinning rotors $a_c$ is usually orders of magnitude larger than $a_t$ once $\omega$ is high.

### Pattern 2: Mass moment of inertia, radius of gyration, and Parallel-Axis Theorem
- **Spot it:** gives geometry (sphere, cylinder, hollow cylinder, cone, rod) or radius of gyration $k$ and asks for $I$ or $I_{\text{parallel}}$.
- **3-Minute Steps:**
  1. Pick the shape formula about CM: sphere $\frac{2}{5}mr^2$, solid cylinder $\frac{1}{2}mr^2$, hollow cylinder $\frac{1}{2}m(R^2+r^2)$, cone $\frac{3}{10}mr^2$, rod CM $\frac{1}{12}mL^2$.
  2. If given $k$, use $I = mk^2$ (SI) or $I = (W/g)k^2$ (English $\text{slug}\cdot\text{ft}^2$).
  3. For a parallel axis offset by $d$, add $Md^2$: $I = I_{\text{cm}} + Md^2$.
- **Traps & conventions:** Check whether the problem wants **mass** MOI ($\text{kg}\cdot\text{m}^2$, $\text{slug}\cdot\text{ft}^2$) or **area** MOI ($\text{mm}^4$, $\text{in.}^4$). In English units with weight $W$ in $\text{lb}_f$, always divide by $g = 32.174\ \text{ft/s}^2$ (or convert $k$ from inches to feet first!).
- **Sanity check:** $k$ must always be less than the outer radius $R$ of a solid disk/sphere ($k/R = 0.707$ solid cylinder, $0.632$ solid sphere), and $I_{\text{parallel}} > I_{\text{cm}}$.

### Pattern 3: Torque, coupled pulley-mass, rolling race, and shaft power
- **Spot it:** falling mass unwinding a drum, body rolling down an incline, or shaft torque $T$ at $N\ \text{rpm}$ asking for power ($\text{kW}$ or $\text{hp}$).
- **3-Minute Steps:**
  1. Coupled drum-block: $a = \frac{mg - \tau_f/R}{m + I/R^2}$, then $T = m(g - a)$ and $\alpha = a/R$.
  2. Pure rolling incline: $a_{\text{cm}} = \frac{g\sin\theta}{1 + I_{\text{cm}}/(mR^2)}$ and $v_{\text{cm}} = \sqrt{\frac{2gh}{1 + I_{\text{cm}}/(mR^2)}}$.
  3. Shaft power: $P = T\omega = \frac{2\pi T N}{60}$, or use $P_{\text{kW}} = \frac{T_{\text{N}\cdot\text{mm}}N}{9.549\times 10^6}$ and $P_{\text{hp}} = \frac{T_{\text{in.}\cdot\text{lb}_f}N}{63{,}025}$.
- **Traps & conventions:** Never set cord tension $T = mg$ when the block accelerates, and never omit $I_{\text{cm}}\omega^2/2$ from rolling kinetic energy. Check torque units ($\text{N}\cdot\text{m}$ vs. $\text{N}\cdot\text{mm}$, $\text{ft}\cdot\text{lb}_f$ vs. $\text{in.}\cdot\text{lb}_f$).
- **Sanity check:** Rolling speed $v_{\text{cm}}$ must always be less than the frictionless sliding speed $\sqrt{2gh}$, and $T_{\text{cord}} < mg$ for a descending mass.

### Pattern 4: Angular momentum conservation and precession
- **Spot it:** coaxial disk drop, skater/arm radius change ($I_1 \to I_2$), or spinning rotor supported at one end ($\Omega$).
- **3-Minute Steps:**
  1. Conserve angular momentum: $I_1\omega_1 + I_2\omega_2 = (I_1 + I_2)\omega_f$ (or $I_1\omega_1 = I_2\omega_2$).
  2. Compute energy change from $K = \frac{1}{2}I\omega^2$ separately (do not conserve $K$).
  3. Precession rate: $\Omega = \frac{Mgr_{\text{cm}}}{I\omega}$.
- **Traps & conventions:** In a coaxial clutch/disk drop, kinetic energy is **lost**; when mass pulls inward, kinetic energy **increases**. Convert rotor rpm to $\text{rad/s}$ before computing $L = I\omega$.
- **Sanity check:** Increasing inertia lowers $\omega_f$; faster spin $\omega$ slows gyroscopic precession $\Omega$.

### Pattern 5: 2D static equilibrium and elastic deformation
- **Spot it:** hinged beam/boom with cable, or rod/pad/fluid under load $P$, $\Delta p$ asking for reactions, $\delta$, $\Delta w$, or $G, B$.
- **3-Minute Steps:**
  1. Draw FBD; take moments about the pin ($\sum M_{\text{pin}} = 0$) first to eliminate both pin unknowns and solve cable tension $T$ directly.
  2. Solve $\sum F_x = 0$ and $\sum F_y = 0$ for pin components; get $R = \sqrt{A_x^2 + A_y^2}$.
  3. Axial/shear/bulk: $\delta = \frac{PL}{AE}$, $\delta_w = -\nu\frac{PL}{AE}\frac{w}{L}$, $\delta_s = \frac{PL}{A_s G}$, $\frac{\Delta V}{V_0} = -\frac{\Delta p}{B}$, $E = 2G(1+\nu) = 3B(1-2\nu)$.
- **Traps & conventions:** Watch units in $\delta = PL/(AE)$: using $P$ in $\text{N}$, $L$ in $\text{mm}$, $A$ in $\text{mm}^2$, and $E$ in $\text{MPa}$ ($\text{N/mm}^2$) gives $\delta$ directly in $\text{mm}$. Capote p. 383 prints `S = E M` for $\sigma = E\varepsilon$; read `M` as strain $\varepsilon$.
- **Sanity check:** Under tension, $\delta_L > 0$ and lateral width shrinks ($\delta_w < 0$); for metals $G \approx 0.38 E$ and $B \approx 0.83 E$ when $\nu = 0.30$.

### Pattern 6: Universal gravitation, escape speed, and Kepler's 3rd Law
- **Spot it:** two masses at distance $r$, gravity at altitude $h$, escape velocity $v_e$, or orbital period $T$ and radius $a$.
- **3-Minute Steps:**
  1. Use radial distance from planet **center**: $r = R_E + h$ (never $h$ alone).
  2. Altitude $g$: $g(h) = g_0\left(\frac{R_E}{R_E+h}\right)^2$; escape speed: $v_e = \sqrt{\frac{2GM}{R}} = \sqrt{2g_0 R}$.
  3. Orbit period & speed: $T = 2\pi\sqrt{\frac{a^3}{GM}}$; elliptical speeds via $r_p v_p = r_a v_a$ and $v^2 = GM\left(\frac{2}{r} - \frac{1}{a}\right)$.
- **Traps & conventions:** Always add Earth's radius $R_E$ to altitude $h$ before squaring or cubing. Never use $U = mgh$ for launches comparable to $R_E$; use $U = -GMm/r$. Use $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$ (flag Capote's $6.670\times 10^{-11}$ and ES Tables' missing $\text{kg}^2$).
- **Sanity check:** Orbital speed near Earth is $\sim 7.9\ \text{km/s}$, escape speed is $\sim 11.2\ \text{km/s}$, and geostationary altitude is $\sim 35{,}800\ \text{km}$ ($r \approx 6.6 R_E$).

---

## Appendix A. Formula sheet

| Quantity | Formula | Units (SI / English) | Source |
|---|---|---|---|
| Angular speed & conversions | $\omega = \dfrac{d\theta}{dt} = \dfrac{2\pi N}{60}$; $1\ \text{rev} = 2\pi\ \text{rad} = 360^\circ$ | $\text{rad/s}$, $\text{rpm}$ | Capote p. 360; ES Tables p. 3 |
| Constant-$\alpha$ kinematics | $\omega_f = \omega_0 + \alpha t$; $\theta = \omega_0 t + \frac{1}{2}\alpha t^2$; $2\alpha\theta = \omega_f^2 - \omega_0^2$ | $\text{rad}$, $\text{rad/s}$, $\text{rad/s}^2$ | Capote pp. 360–361 |
| Linear-angular coupling | $s = r\theta$; $v = r\omega$; $a_t = r\alpha$; $a_c = r\omega^2$; $a = \sqrt{a_t^2+a_c^2}$ | $\text{m}$, $\text{m/s}$, $\text{m/s}^2$ / $\text{ft}$, $\text{ft/s}$ | Capote p. 361 |
| Mass moment of inertia & $k$ | $I = \int r^2\,dm = mk^2 = \dfrac{W}{g}k^2$; $I = I_{\text{cm}} + Md^2$ | $\text{kg}\cdot\text{m}^2$ / $\text{slug}\cdot\text{ft}^2$ | Capote pp. 366–368; Lesson 13 |
| Torque & rotational 2nd Law | $\boldsymbol{\tau} = \mathbf{r}\times\mathbf{F}$; $\sum \tau = \sum M = I\alpha$ | $\text{N}\cdot\text{m}$ / $\text{ft}\cdot\text{lb}_f$ | Capote p. 366; Lesson 13 sl. 17 |
| Pure rolling & incline race | $v_{\text{cm}} = R\omega$; $a_{\text{cm}} = \dfrac{g\sin\theta}{1+I_{\text{cm}}/(mR^2)}$; $v_{\text{cm}} = \sqrt{\dfrac{2gh}{1+I_{\text{cm}}/(mR^2)}}$ | $\text{m/s}$, $\text{m/s}^2$ | Mechanics |
| Rotational work, energy, power | $W = \int\tau\,d\theta$; $K_{\text{rot}} = \frac{1}{2}I\omega^2$; $P = \tau\omega = \dfrac{T_{\text{N}\cdot\text{mm}}N}{9.549\times 10^6}\ \text{kW}$ | $\text{J}$, $\text{W}$, $\text{kW}$ / $\text{ft}\cdot\text{lb}_f$, $\text{hp}$ | ES Tables p. 33 |
| Angular momentum & impulse | $\mathbf{L} = \mathbf{r}\times\mathbf{p} = I\boldsymbol{\omega}$; $\mathbf{J}_{\text{ang}} = \boldsymbol{\tau}_{\text{avg}}\Delta t = \Delta\mathbf{L}$; $I_1\omega_1 = I_2\omega_2$ | $\text{kg}\cdot\text{m}^2/\text{s}$ / $\text{lb}_f\cdot\text{ft}\cdot\text{s}$ | Capote pp. 370–371 |
| Gyroscopic precession | $\Omega = \dfrac{\tau}{L} = \dfrac{Mgr_{\text{cm}}}{I\omega}$ | $\text{rad/s}$ | Mechanics |
| Static equilibrium | $\sum \mathbf{F} = \mathbf{0}$, $\sum \boldsymbol{\tau} = \mathbf{0}$ | $\text{N}$, $\text{N}\cdot\text{m}$ / $\text{lb}_f$, $\text{ft}\cdot\text{lb}_f$ | Capote p. 374; Lesson 13 sl. 15 |
| Axial, shear & bulk elasticity | $\delta = \dfrac{PL}{AE}$; $\delta_s = \dfrac{PL}{A_s G}$; $B = -\dfrac{\Delta p}{\Delta V/V_0} = \dfrac{1}{\beta}$ | $\text{Pa}$, $\text{m}$ / $\text{psi}$, $\text{in.}$ | Capote pp. 383, 386; Lesson 13–14 |
| Poisson's ratio & moduli link | $\nu = -\dfrac{\varepsilon_{\text{lat}}}{\varepsilon_{\text{long}}}$; $E = 2G(1+\nu) = 3B(1-2\nu)$ | dimensionless, $\text{GPa}$ / $\text{psi}$ | Lesson 13 sl. 56; ES Tables p. 31 |
| Self-weight & rotating rod | $\delta_{\text{cyl}} = \dfrac{\rho g L^2}{2E}$; $\delta_{\text{cone}} = \dfrac{\rho g L^2}{6E}$; $\delta_{\text{rot}} = \dfrac{\rho\omega^2 L^3}{3E}$ | $\text{m}$ / $\text{in.}$ | Capote pp. 384–385 |
| Universal gravitation & $g(r)$ | $F = G\dfrac{m_1 m_2}{r^2}$; $g(h) = \dfrac{GM}{(R+h)^2}$; $U(r) = -\dfrac{GMm}{r}$ | $\text{N}$, $\text{m/s}^2$, $\text{J}$ | Capote p. 362; Lesson 14 sl. 129 |
| Escape speed & Kepler's 3rd Law | $v_e = \sqrt{\dfrac{2GM}{R}}$; $T^2 = \dfrac{4\pi^2}{GM}a^3$; $v^2 = GM\left(\dfrac{2}{r} - \dfrac{1}{a}\right)$ | $\text{m/s}$, $\text{s}$ | Lesson 14 sl. 130–131 |

Constants: $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$ (CODATA 2022; Capote p. 362 prints $6.670\times 10^{-11}$); $M_E = 5.972\times 10^{24}\ \text{kg}$ ($5.98\times 10^{24}\ \text{kg}$ in ES Tables p. 22); $R_E = 6.371\times 10^6\ \text{m}$ ($6400\ \text{km}$ rounded in ES Tables p. 22); $g = 9.81\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$; steel $E = 207\ \text{GPa}$ ($30\times 10^6\ \text{psi}$), $G = 80\text{–}83\ \text{GPa}$, $\nu = 0.30$ *(ES Tables pp. 22, 30–31)*.

---

## Appendix B. Board traps

1. **Outdated $G$ in Capote & Mandawe (p. 362):** Capote prints $G = 6.670\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$, whereas the modern CODATA 2022 standard is $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$.
2. **Missing exponent in ES Tables (p. 22):** ES Tables prints $G = 6.67\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}$ without the squared exponent on $\text{kg}^2$; dimensionally $G$ must carry $\text{kg}^{-2}$.
3. **Capote angular impulse symbol confusion (pp. 370–371):** Capote prints $J = P\times r = I r \sin\theta$, mixing linear momentum $P$ and linear impulse $I$, and spells "angular Impluse" on p. 371. Use $\mathbf{J}_{\text{ang}} = \mathbf{r}\times\mathbf{J}_{\text{lin}} = \Delta\mathbf{L}$.
4. **Capote single-body momentum wording (p. 371):** Capote states that "the momentum of the body" is conserved before and after impact. Only the **total momentum of an isolated system** is conserved when net external impulse/torque is zero.
5. **Capote Hooke's law font misprint (p. 383):** Capote prints $S \propto M$ and $S = E M$ due to a font substitution for strain $\varepsilon$. Read the equation as $\sigma = E\varepsilon$.
6. **Mass vs. area moment of inertia:** Mass MOI ($I = \int r^2\,dm$, $\text{kg}\cdot\text{m}^2$) resists angular acceleration, whereas area MOI ($I = \int y^2\,dA$, $\text{mm}^4, \text{in.}^4$) resists beam bending.
7. **English mass MOI ($g_c$ / slug trap):** When flywheel weight $W$ is in $\text{lb}_f$, divide by $g = 32.174\ \text{ft/s}^2$ to get slugs ($I = \frac{W}{g}k^2$ in $\text{slug}\cdot\text{ft}^2$), and convert $k$ from inches to feet.
8. **Radian requirement in kinematics:** Never insert $\text{rpm}$ or degrees directly into $v = r\omega$, $a_c = r\omega^2$, $K = \frac{1}{2}I\omega^2$, or $P = \tau\omega$; always convert via $\omega = 2\pi N / 60$.
9. **Closed force polygon $\ne$ full equilibrium:** $\sum\mathbf{F} = \mathbf{0}$ ignores couples; always verify $\sum M = 0$ as well *(Lesson 13, slide 15)*.
10. **Incline rolling race independence:** Acceleration down an incline depends only on the dimensionless shape factor $c = I_{\text{cm}}/(mR^2)$ and angle $\theta$, never on mass $m$ or radius $R$.
11. **Kinetic energy in zero-torque angular momentum problems:** Pulling mass inward **increases** $K_{\text{rot}} = L^2/(2I)$ even though $L$ stays constant; a coaxial disk drop **loses** $K_{\text{rot}}$.
12. **Poisson's ratio upper bound:** Isotropic solids cannot have $\nu \ge 0.50$, because $B = E/[3(1-2\nu)]$ becomes infinite at $\nu = 0.50$ and negative above it.
13. **Altitude vs. orbital radius $r$:** Universal gravitation uses center-to-center distance $r = R_E + h$, never surface altitude $h$ alone.
14. **Using $U = mgh$ for escape or high-altitude launches:** Constant-$g$ formulas fail badly once $h$ is a significant fraction of $R_E$; use $U(r) = -GMm/r$.

---

## Appendix C. Source index

**Capote & Mandawe, Chapter 13 Physics - Mechanics & Chapter 14 Strength of Materials**

| Pages | Content | Placed in |
|---|---|---|
| 353–355 | Area moments of inertia (rectangle, circle, semicircle, quarter circle, sector, ellipse, parabola) | §1.2 (core area-MOI table & contrast with mass MOI); details belong to Statics / Strength of Materials |
| 360–361 | Rotational motion kinematics ($\theta, \omega, \alpha$, uniform & accelerated rotation, $S = r\theta$, $V = r\omega$) | §1.1, Figure `phys1-5-01`, Worked Example 1 |
| 362 | Newton's Laws and Universal Gravitation ($F = Gm_1 m_2/S^2$, $G = 6.670\times 10^{-11}$) | §5.1, Figure `phys1-5-05`, footnote `capote-g-codata` |
| 366–368 | Centroidal rotation ($\sum M = I\alpha$, $I = mk^2 = \frac{W}{g}k^2$), mass MOI of sphere, hollow sphere, cylinder, hollow cylinder, elliptic cylinder, cone | §1.2, §2.1, Worked Examples 2–4, footnote `capote-moi-slug` |
| 369 | Work-Energy Theorem ($W_{\text{net}} = \Delta KE$) | Rotational analog in §2.3 (translational covered in Pack 4) |
| 370–371 | Angular impulse ($J = P\times r = I r\sin\theta$), angular momentum ($H = r p\sin\theta = I_o\omega$), "angular Impluse" typo, momentum conservation | §3.1–§3.2, footnotes `capote-angular-typo`, `capote-system-momentum` |
| 374–375 | Equations of equilibrium ($\sum F_x, F_y, F_z, M_o = 0$) and support connections (cable, roller, external/internal pin, fixed support) | §4.1, Figure `phys1-5-04`, Worked Example 6 |
| 376, 381–382 | Simple axial stress ($S = P/A$), thin-walled cylinder stress, simple strain ($\varepsilon = \delta/L$), stress-strain diagram | §4.2, Figure `phys1-5-04` (thin-walled vessels belong to Strength of Materials) |
| 383–386 | Hooke's law (`S = E M` misprint), axial deformation of cylinder, frustum, cone, rotating rod, variable area, and shear deformation ($\delta = PL/(A_s G)$) | §4.2, Worked Example 7, footnote `capote-hooke-typo` |

**Lesson 13 Mechanics & Strength of Materials Deck (selected slides)**

| Slides | Content | Placed in |
|---|---|---|
| 6, 8, 10, 24–32 | Mass MOI definition, area MOI centroidal vs. parallel axis, length-to-fourth-power units, shapes (triangle, circle, rectangle, sphere, cylinder) | §1.2 |
| 15–21, 33–38 | Equilibrium conditions, couple, torque, rotational equilibrium, center of mass/gravity, Varignon's theorem, statically indeterminate structures, fixed support reactions | §2.1, §4.1 |
| 41–52, 56–66 | Ductility, plasticity, factor of safety, shear/tensile/volume strain, Young's modulus, modulus of rigidity, Poisson's ratio, bulk modulus, proportional & elastic limits, yield & ultimate strength | §4.2 |

**Lesson 14 Physics Reviewer Deck (selected slides)**

| Slides | Content | Placed in |
|---|---|---|
| 3, 12, 32 | Ductility, compressibility ($1/B$), elasticity definition | §4.2 |
| 129–131 | Newton's gravitation, Kepler's laws, apogee/perigee/eccentricity/focus | §5.1, §5.3, footnote `lesson14-kepler-q131` |
| 136 | Mass moment of inertia definition | §1.2 |
| 147–148 | Center of gravity and centroid (barycenter) | §4.1 |

**ES Mechanical Engineering Review Conversion & Constants Tables**

| Pages | Content | Placed in |
|---|---|---|
| 3 | Angle conversions ($1\ \text{rev} = 360^\circ = 2\pi\ \text{rad} = 400\ \text{grads} = 6400\ \text{mils}$) | §1.1 |
| 22 | $g$, $G$ (missing $\text{kg}^2$), Earth mass $5.98\times 10^{24}\ \text{kg}$ & radius $6400\ \text{km}$ | §5.1, Worked Example 8, footnote `es-g-unit` |
| 30–31 | Steel $E$, $G$, and Poisson's ratio $\nu$ (aluminum $E$ on p. 32) | §4.2, Worked Example 7 |
| 33 | Shaft power factor formulas ($9.549\times 10^6$ for $\text{kW}$; $63{,}025$ for $\text{hp}$) | §2.3, Worked Example 4 |

---

[^capote-g-codata]: Capote & Mandawe (p. 362) print $G = 6.670\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$. The modern CODATA 2022 value used in physics and orbital calculations is $G = 6.67430\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}^2$.

[^es-g-unit]: In ES Tables (p. 22), the entry $G = 6.67\times 10^{-11}\ \text{N}\cdot\text{m}^2/\text{kg}$ drops the exponent `2` on the denominator kilogram; Newton's law $F = Gm_1 m_2/r^2$ requires $\text{kg}^2$.

[^capote-moi-slug]: Capote & Mandawe (p. 366) correctly write $I = (W/g)k^2$ alongside $I = mk^2$. When mass is stated in $\text{lb}_m$, divide by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ so $I$ carries $\text{slug}\cdot\text{ft}^2 = \text{lb}_f\cdot\text{ft}\cdot\text{s}^2$.

[^capote-angular-typo]: Capote & Mandawe (p. 370) print $J = P \times r = I r \sin\theta$ for angular impulse, mixing linear momentum $P$ with linear impulse $I$, and misspell "angular Impluse" on p. 371 while reusing $P$ and $p$ on the same line ($H = P\times r = r p \sin\theta$). Correct notation uses $\mathbf{L} = \mathbf{r}\times\mathbf{p}$ for angular momentum and $\mathbf{J}_{\text{ang}} = \mathbf{r}\times\mathbf{J}_{\text{lin}} = \int\boldsymbol{\tau}\,dt$ for angular impulse.

[^capote-system-momentum]: Capote & Mandawe (p. 371) state momentum conservation for "the body before the impact" and "the body after the impact." During impact or internal redistribution, individual components exchange momentum; only the **total angular momentum of an isolated system** ($\sum\boldsymbol{\tau}_{\text{ext}} = \mathbf{0}$) stays conserved.

[^capote-hooke-typo]: Capote & Mandawe (p. 383) print Hooke's law as $S \propto M$ and $S = E M$, a font-substitution misprint for strain $\varepsilon$ (the next line correctly expands to $\frac{P}{A} = E\frac{\delta}{L}$).

[^lesson14-kepler-q131]: Lesson 14, slide 131 asks "Which of the following does not describes the objects as observed from earth?" with choices *Apogee*, *Perigee*, *Eccentricity*, and *Focus*; perigee and apogee specifically denote Earth-centered orbital extremes (from Greek *ge*, Earth), whereas eccentricity and focus describe general conic-section geometry.
