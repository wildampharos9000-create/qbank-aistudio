---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Dynamics of Rigid Bodies
semester: 3rd Year - 1st Semester
topic: "Rotation & rigid-body dynamics"
subtopic:
  - Rotation & rigid-body dynamics
  - Equations of Motion
  - 3D Kinematics
concepts:
  - planar rigid-body kinematics (translation, fixed-axis rotation, general plane motion)
  - relative velocity and acceleration on rigid links
  - instantaneous center of zero velocity (IC)
  - rotating reference frames and Coriolis acceleration
  - planar rigid-body equations of motion (translation, fixed-axis rotation, general plane motion)
  - rolling without slipping vs. rolling with slipping
  - center of percussion and dynamic bearing reactions
  - rigid-body work, rotational kinetic energy, flywheel fluctuation, and shaft power
  - rigid-body angular momentum, angular impulse, clutch engagement, and eccentric impact
  - 3D rigid-body kinematics (angular velocity addition, rotating axes, angular acceleration)
  - 3D inertia tensor, Euler equations of motion, dynamic unbalance, and gyroscopic precession
sources:
  - "AERC Engineering Sciences (Physics & Mechanics) Day 15 (AERC Day 23), pp. 3, 5"
  - "AERC Engineering Sciences (Physics & Mechanics) Day 16 (AERC Day 24), pp. 1, 3"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 13 Physics - Mechanics (pp. 360-361, 366-371; PDF pp. 191-197)"
  - "Hibbeler, Engineering Mechanics: Dynamics (14th ed.), Ch. 16-21 Rigid-Body Kinematics and Kinetics (cited by section)"
  - "Meriam & Kraige, Engineering Mechanics: Dynamics (8th ed.), Ch. 5-7 Kinematics and Kinetics of Rigid Bodies (cited by section)"
status: unread
board-subject: MESL
tags:
  - dynamics-of-rigid-bodies
  - rigid-body-kinematics
  - equations-of-motion
  - rolling-without-slipping
  - 3d-kinematics
  - gyroscopic-motion
  - reading-pack
needs:
  - "[[Kinetics, work-energy & momentum]]"
  - "[[Centroids, Center of Gravity, and Moments of Inertia]]"
---

# Rotation & rigid-body dynamics

> [!abstract] Overview
> - **Section 1** establishes planar rigid-body kinematics: classification of motion, constant-$\alpha$ angular relations, relative velocity, the Instantaneous Center of Zero Velocity (IC), relative acceleration, and rotating-frame Coriolis acceleration (Worked Examples 1 to 3).
> - **Section 2** formulates the planar Newton-Euler equations of motion for translation (slipping vs. tipping weight transfer) and fixed-axis rotation (dynamic pin reactions, center of percussion, and massive drum-block hoists) (Worked Examples 4 to 6).
> - **Section 3** solves general plane motion with rolling without slipping, the mandatory static-friction verification protocol, stepped spools, and incline rolling races comparing solid cylinders, thin hoops, and slipping motion (Worked Examples 7 and 8).
> - **Section 4** extends work, energy, and power to rigid bodies: total planar kinetic energy ($T = \frac{1}{2}mv_G^2 + \frac{1}{2}I_G\omega^2$), shaft power ($P = T\omega$), flywheel energy fluctuation, spring-coupled pivoted bars, and multi-body rolling systems (Worked Examples 9 to 11).
> - **Section 5** develops planar linear and angular impulse-momentum for rigid bodies, coaxial clutch engagement, and eccentric impact on pivoted bars using contact-point restitution (Worked Examples 12 and 13).
> - **Section 6** covers three-dimensional rigid-body kinematics ($\boldsymbol{\alpha} = (\dot{\boldsymbol{\omega}})_{xyz} + \boldsymbol{\Omega}\times\boldsymbol{\omega}$), 3D products of inertia, Euler's equations of motion for dynamic unbalance, and steady gyroscopic precession on rotating machinery (Worked Examples 14 to 16).
> - **Section 7 and Guides** provide seven folded self-checks, a 3-minute Board-Exam Solving Guide with a method-selection table, a grouped formula sheet (Appendix A), board traps (Appendix B), and a source index with figure specifications (Appendix C).

**Sources.** Alcorcon Engineering Review Center, *Engineering Sciences (Physics & Mechanics) Day 15* (`AERC Day 23.pdf`, pp. 3 and 5), cited as *(AERC Day 23, p. n)*; Alcorcon Engineering Review Center, *Engineering Sciences (Physics & Mechanics) Day 16* (`AERC Day 24.pdf`, pp. 1 and 3), cited as *(AERC Day 24, p. n)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13 *Physics - Mechanics*, book pp. 360 to 361 and 366 to 371, PDF pp. 191 to 197), cited as *(Capote & Mandawe p. n)*; R. C. Hibbeler, *Engineering Mechanics: Dynamics* (14th ed., Ch. 16 to 21), cited by section *(Hibbeler Sec. n.m)*; and J. L. Meriam and L. G. Kraige, *Engineering Mechanics: Dynamics* (8th ed., Ch. 5 to 7), cited by section *(Meriam & Kraige Sec. n/m)*.

**How to read this pack.** A particle has mass concentrated at a point, so forces can only translate it. A rigid body has finite dimensions, so forces that do not pass through the mass center $G$ also twist it. Section 1 builds the geometric velocity and acceleration links between points on a rigid body. Sections 2 and 3 apply force and moment equations ($\sum\mathbf{F} = m\mathbf{a}_G$, $\sum M_G = I_G\alpha$) directly to translation, fixed-axis rotation, and rolling. Sections 4 and 5 integrate those equations over displacement (work-energy and flywheels) and over time (angular impulse and eccentric impact). Section 6 lifts both kinematics and kinetics into three dimensions for compound rotations, skewed rotors, and gyroscopes. Work Examples 1 through 16 with a calculator, check your reasoning in Section 7, and drill the method-selection table in the Board-Exam Solving Guide.

**Assumed background.** Particle kinetics, D'Alembert's reversed effective force (REF), work-energy, and linear impulse-momentum from [[Kinetics, work-energy & momentum]]; mass moment of inertia $I_G$, the Parallel-Axis Theorem ($I_O = I_G + md^2$), and radius of gyration ($k = \sqrt{I/m}$) from [[Centroids, Center of Gravity, and Moments of Inertia]]; and introductory rotational mechanics from [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]. Oscillatory rigid-body systems continue directly in [[Vibrations]].

---

## 1. Planar kinematics of rigid bodies: rotation, relative motion, and instantaneous centers

### 1.1 Types of planar motion and fixed-axis angular kinematics

A **rigid body** is an assembly of particles whose mutual distances remain constant under all loads. In **planar motion**, every particle moves in a path parallel to a single fixed reference plane *(Hibbeler Sec. 16.1; Meriam & Kraige Sec. 5/1)*. Three distinct categories exhaust all planar motion:

1. **Translation:** Every line segment fixed in the body stays parallel to its original orientation ($\omega = 0$, $\alpha = 0$). In **rectilinear translation**, all particles move along parallel straight lines; in **curvilinear translation** (such as a Ferris wheel gondola or a parallelogram linkage coupler), all particles trace congruent curved paths while the body itself does not rotate. Every point has identical velocity and acceleration: $\mathbf{v}_A = \mathbf{v}_B = \mathbf{v}_G$ and $\mathbf{a}_A = \mathbf{a}_B = \mathbf{a}_G$.
2. **Rotation about a fixed axis:** All particles except those on the fixed axis move in concentric circular paths centered on that axis. Every radial line on the body shares the same angular displacement $\theta$, angular velocity $\omega$, and angular acceleration $\alpha$.
3. **General plane motion:** Simultaneous translation and rotation, such as a rolling wheel or the connecting rod of an internal combustion engine.

> [!info] Angular velocity ($\omega$) and angular acceleration ($\alpha$)
> **Angular velocity** $\omega$ is the time rate of change of angular position $\theta$ of any line fixed in a rigid body. **Angular acceleration** $\alpha$ is the time rate of change of $\omega$.
>
> Formulas:
> $$\omega = \frac{d\theta}{dt}, \qquad \alpha = \frac{d\omega}{dt} = \frac{d^2\theta}{dt^2}, \qquad \alpha\,d\theta = \omega\,d\omega$$
>
> Units: $\theta$ in $\text{rad}$, $\omega$ in $\text{rad/s}$ ($1\ \text{rpm} = 2\pi/60\ \text{rad/s}$), $\alpha$ in $\text{rad/s}^2$.
>
> *(Capote & Mandawe pp. 360–361; AERC Day 23, p. 3; Hibbeler Sec. 16.3)*

When angular acceleration $\alpha$ is constant, integrating the differential definitions gives the three kinematic equations that mirror rectilinear motion *(AERC Day 23, p. 3; Capote & Mandawe pp. 360–361)*:

$$\omega_f = \omega_0 + \alpha t, \qquad \theta = \omega_0 t + \frac{1}{2}\alpha t^2, \qquad \omega_f^2 = \omega_0^2 + 2\alpha\theta$$

For any point $P$ at perpendicular distance $r$ from a fixed rotation axis $O$, the arc length $s = r\theta$ differentiates directly into linear velocity and normal-tangential acceleration components *(AERC Day 23, p. 3; Hibbeler Sec. 16.3)*:

$$v = r\omega, \qquad a_t = r\alpha, \qquad a_n = r\omega^2 = \frac{v^2}{r}, \qquad a = \sqrt{a_t^2 + a_n^2}$$

In vector form, with $\boldsymbol{\omega} = \omega\mathbf{k}$ and $\boldsymbol{\alpha} = \alpha\mathbf{k}$ along the fixed $z$-axis and position vector $\mathbf{r}$ from $O$ to $P$:

$$\mathbf{v} = \boldsymbol{\omega} \times \mathbf{r}, \qquad \mathbf{a} = \boldsymbol{\alpha} \times \mathbf{r} + \boldsymbol{\omega} \times (\boldsymbol{\omega} \times \mathbf{r}) = \boldsymbol{\alpha} \times \mathbf{r} - \omega^2\mathbf{r}$$

> [!tip] Quick fact
> Always convert speed from $\text{rpm}$ ($N$) to $\text{rad/s}$ using $\omega = \frac{2\pi N}{60}$ before substituting into $v = r\omega$, $a_n = r\omega^2$, $T = \frac{1}{2}I\omega^2$, or $P = T\omega$. Feeding $\text{rpm}$ directly into radian equations is the most common board-exam unit error. *(AERC Day 23, p. 3; Capote & Mandawe p. 361)*

> [!example] Worked Example 1. Punching-press flywheel deceleration and rim acceleration (AERC Day 23, p. 5, Motion #3)
> A flywheel rotates at $12.57\ \text{rad/s}$ and slows uniformly to $10.68\ \text{rad/s}$ during a punching operation that takes $3/4\ \text{s}$. (a) Compute the angular acceleration of the flywheel in $\text{rad/s}^2$. (b) Find the number of revolutions turned during the punch. (c) If the flywheel rim radius is $r = 0.45\ \text{m}$, find the magnitude of the total acceleration of a rim point at the end of the punch.
>
> **Basis:** Fixed-axis rotation with constant angular acceleration $\alpha$; positive direction taken in the direction of initial rotation.
>
> **Step 1. Angular acceleration ($\alpha$):**
> $$\omega_f = \omega_0 + \alpha t$$
> $$\alpha = \frac{10.68\ \text{rad/s} - 12.57\ \text{rad/s}}{0.75\ \text{s}}$$
> $$\alpha = -2.52\ \text{rad/s}^2$$
>
> **Step 2. Angular displacement ($\theta$) and revolutions:**
> $$\theta = \frac{\omega_0 + \omega_f}{2}\,t$$
> $$\theta = \frac{12.57\ \text{rad/s} + 10.68\ \text{rad/s}}{2}(0.75\ \text{s}) = 8.719\ \text{rad}$$
> $$\text{Revolutions} = \frac{8.719\ \text{rad}}{2\pi\ \text{rad/rev}} = 1.388\ \text{rev}$$
>
> **Step 3. Rim tangential, normal, and total acceleration at $t = 0.75\ \text{s}$:**
> $$a_t = r|\alpha| = (0.45\ \text{m})(2.52\ \text{rad/s}^2) = 1.134\ \text{m/s}^2$$
> $$a_n = r\omega_f^2 = (0.45\ \text{m})(10.68\ \text{rad/s})^2 = 51.33\ \text{m/s}^2$$
> $$a = \sqrt{a_t^2 + a_n^2} = \sqrt{(1.134\ \text{m/s}^2)^2 + (51.33\ \text{m/s}^2)^2} = 51.34\ \text{m/s}^2$$
>
> > [!success] Answer
> > (a) $\alpha = -2.52\ \text{rad/s}^2$; (b) $1.39\ \text{rev}$; (c) $a = 51.34\ \text{m/s}^2$ (dominated by inward centripetal acceleration $a_n$).

### 1.2 Relative velocity and the Instantaneous Center of Zero Velocity (IC)

General plane motion of any rigid body can be decomposed at any instant into a **translation** matching one base point $A$ plus a **pure rotation** of the body about $A$ at angular velocity $\boldsymbol{\omega}$ *(Hibbeler Sec. 16.5; Meriam & Kraige Sec. 5/4)*. Because the distance between $A$ and any second point $B$ on the same rigid body cannot change, the relative velocity $\mathbf{v}_{B/A}$ must be strictly perpendicular to the position vector $\mathbf{r}_{B/A}$ from $A$ to $B$:

$$\mathbf{v}_B = \mathbf{v}_A + \mathbf{v}_{B/A} = \mathbf{v}_A + \boldsymbol{\omega} \times \mathbf{r}_{B/A}$$

The angular velocity $\boldsymbol{\omega}$ is a property of the entire rigid body, independent of which base point $A$ is chosen.

> [!info] Instantaneous Center of Zero Velocity (IC)
> At any given instant in general plane motion, there exists a unique point **IC** (located either on the body or on an imaginary rigid extension of it) whose instantaneous linear velocity is zero ($\mathbf{v}_{\text{IC}} = \mathbf{0}$).
>
> At that instant, the velocity field of the entire rigid body is identical to pure rotation about the IC:
> $$\mathbf{v}_P = \boldsymbol{\omega} \times \mathbf{r}_{P/\text{IC}}, \qquad v_P = \omega\,r_{P/\text{IC}}$$
>
> *(Hibbeler Sec. 16.6; Meriam & Kraige Sec. 5/5)*

Locating the IC geometrically avoids solving simultaneous vector equations for velocity. Three standard rules locate it *(Hibbeler Sec. 16.6)*:

1. **Two non-parallel known velocity directions ($\mathbf{v}_A$ and $\mathbf{v}_B$):** Draw lines perpendicular to $\mathbf{v}_A$ through $A$ and perpendicular to $\mathbf{v}_B$ through $B$. Their intersection is the IC.
2. **Two parallel velocity vectors perpendicular to line $AB$:** Connect the tips of $\mathbf{v}_A$ and $\mathbf{v}_B$ with a straight line; its intersection with line $AB$ is the IC (by similar triangles, $v_A/r_{A/\text{IC}} = v_B/r_{B/\text{IC}} = \omega$). If $\mathbf{v}_A = \mathbf{v}_B$, the IC lies at infinity and the body is in instantaneous translation ($\omega = 0$).
3. **Rolling without slipping on a stationary surface:** The contact point $C$ has zero velocity relative to the fixed surface, so $C$ is the IC directly.

> [!warning] IC is for velocity only, never for acceleration
> Although $\mathbf{v}_{\text{IC}} = \mathbf{0}$ at the instant considered, the particle at the IC generally has a **nonzero acceleration** directed toward the center of curvature (for a rolling wheel of radius $R$, the bottom contact point $C$ has upward acceleration $a_C = R\omega^2$). Never substitute $\mathbf{a}_{\text{IC}} = \mathbf{0}$ into relative-acceleration equations. *(Hibbeler Sec. 16.6–16.7)*

![[dyn-3-01-planar-kinematics-ic-coriolis.webp|480]]
*Left: slider-crank Instantaneous Center construction and velocity vectors (Example 2). Right: collar sliding along a rotating arm with centripetal and Coriolis acceleration components (Example 3). Basis: Hibbeler Sec. 16.5–16.8.*

> [!example] Worked Example 2. Slider-crank velocity by relative vectors and Instantaneous Center (Hibbeler Sec. 16.5–16.6)
> In a slider-crank mechanism, crank $OA$ of length $r = 0.20\ \text{m}$ rotates counterclockwise at $\omega_{OA} = 10\ \text{rad/s}$. Connecting rod $AB$ has length $L = 0.50\ \text{m}$, and piston $B$ slides horizontally along the $x$-axis. At the instant $\theta = 60^\circ$ above the positive $x$-axis, find the angular velocity $\omega_{AB}$ of the connecting rod and the linear velocity $v_B$ of the piston using (a) the vector relative-velocity equation and (b) the Instantaneous Center method.
>
> **Basis:** Rigid links $OA$ and $AB$; standard $x$-$y$ frame with origin at $O$, $+x$ right, $+y$ up, $+z$ ($\mathbf{k}$) out of the page (CCW positive).
>
> **Step 1. Configuration geometry and pin $A$ velocity:**
> $$x_A = r\cos 60^\circ = (0.20\ \text{m})(0.5000) = 0.1000\ \text{m}$$
> $$y_A = r\sin 60^\circ = (0.20\ \text{m})(0.8660) = 0.1732\ \text{m}$$
> $$\sin\phi = \frac{y_A}{L} = \frac{0.1732\ \text{m}}{0.50\ \text{m}} = 0.3464 \implies \phi = 20.27^\circ$$
> $$x_B = x_A + L\cos\phi = 0.1000\ \text{m} + (0.50\ \text{m})\cos 20.27^\circ = 0.5690\ \text{m}$$
> $$\mathbf{v}_A = \boldsymbol{\omega}_{OA} \times \mathbf{r}_A = (10\mathbf{k}\ \text{rad/s}) \times (0.1000\mathbf{i} + 0.1732\mathbf{j})\ \text{m} = (-1.732\mathbf{i} + 1.000\mathbf{j})\ \text{m/s}$$
> $$v_A = r\omega_{OA} = (0.20\ \text{m})(10\ \text{rad/s}) = 2.000\ \text{m/s}$$
>
> **Step 2. Part (a) Relative-velocity vector equation:**
> $$\mathbf{r}_{B/A} = (x_B - x_A)\mathbf{i} + (0 - y_A)\mathbf{j} = (0.4690\mathbf{i} - 0.1732\mathbf{j})\ \text{m}$$
> $$v_B\mathbf{i} = (-1.732\mathbf{i} + 1.000\mathbf{j}) + (\omega_{AB}\mathbf{k}) \times (0.4690\mathbf{i} - 0.1732\mathbf{j})$$
> $$v_B\mathbf{i} = (-1.732 + 0.1732\omega_{AB})\mathbf{i} + (1.000 + 0.4690\omega_{AB})\mathbf{j}$$
> Equating $\mathbf{j}$-components to zero gives $\omega_{AB}$, then substituting into the $\mathbf{i}$-component gives $v_B$:
> $$1.000 + 0.4690\omega_{AB} = 0 \implies \omega_{AB} = -2.132\ \text{rad/s}\quad (\text{2.13 rad/s CW})$$
> $$v_B = -1.732\ \text{m/s} + (0.1732\ \text{m})(-2.132\ \text{rad/s}) = -2.101\ \text{m/s}\quad (\text{2.10 m/s left})$$
>
> **Step 3. Part (b) Instantaneous Center verification:**
> The perpendicular to $\mathbf{v}_A$ extends along crank line $OA$ ($y = x\tan 60^\circ$). The perpendicular to horizontal $\mathbf{v}_B$ is the vertical line $x = x_B = 0.5690\ \text{m}$. Their intersection is the IC:
> $$y_{\text{IC}} = x_B\tan 60^\circ = (0.5690\ \text{m})(1.7321) = 0.9856\ \text{m}$$
> $$r_{A/\text{IC}} = \sqrt{(x_B - x_A)^2 + (y_{\text{IC}} - y_A)^2} = \sqrt{(0.4690\ \text{m})^2 + (0.8124\ \text{m})^2} = 0.9381\ \text{m}$$
> $$\omega_{AB} = \frac{v_A}{r_{A/\text{IC}}} = \frac{2.000\ \text{m/s}}{0.9381\ \text{m}} = 2.132\ \text{rad/s}\ (\text{CW})$$
> $$v_B = \omega_{AB}\,r_{B/\text{IC}} = (2.132\ \text{rad/s})(0.9856\ \text{m}) = 2.101\ \text{m/s}\ (\text{left})$$
>
> > [!success] Answer
> > $\omega_{AB} = 2.13\ \text{rad/s}$ clockwise and $v_B = 2.10\ \text{m/s}$ to the left. Both methods agree exactly.

### 1.3 Relative acceleration and rotating reference frames (Coriolis acceleration)

Differentiating $\mathbf{v}_B = \mathbf{v}_A + \boldsymbol{\omega} \times \mathbf{r}_{B/A}$ with respect to time yields the **relative-acceleration equation** for two points $A$ and $B$ fixed on the same rigid body in planar motion *(Hibbeler Sec. 16.7; Meriam & Kraige Sec. 5/6)*:

$$\mathbf{a}_B = \mathbf{a}_A + \boldsymbol{\alpha} \times \mathbf{r}_{B/A} - \omega^2\mathbf{r}_{B/A}$$

The term $\boldsymbol{\alpha} \times \mathbf{r}_{B/A}$ is the tangential relative acceleration (magnitude $\alpha r_{B/A}$, perpendicular to $\mathbf{r}_{B/A}$), and $-\omega^2\mathbf{r}_{B/A}$ is the normal relative acceleration (magnitude $\omega^2 r_{B/A}$, directed from $B$ back toward $A$).

When a particle or slider $B$ moves *along* a rotating link or slot (so the distance $r_{B/A}$ itself changes in time), attach a rotating $x$-$y$ coordinate frame to the link rotating at angular velocity $\boldsymbol{\Omega}$ and angular acceleration $\dot{\boldsymbol{\Omega}}$. Differentiating the position vector $\mathbf{r}_B = \mathbf{r}_A + \mathbf{r}_{B/A}$ using the transport theorem ($\frac{d\mathbf{u}}{dt} = \boldsymbol{\Omega} \times \mathbf{u}$ for rotating unit vectors) produces the **rotating-frame velocity and acceleration equations** *(Hibbeler Sec. 16.8; Meriam & Kraige Sec. 5/7)*:

$$\mathbf{v}_B = \mathbf{v}_A + \boldsymbol{\Omega} \times \mathbf{r}_{B/A} + (\mathbf{v}_{B/A})_{\text{rel}}$$

$$\mathbf{a}_B = \mathbf{a}_A + \dot{\boldsymbol{\Omega}} \times \mathbf{r}_{B/A} + \boldsymbol{\Omega} \times (\boldsymbol{\Omega} \times \mathbf{r}_{B/A}) + 2\boldsymbol{\Omega} \times (\mathbf{v}_{B/A})_{\text{rel}} + (\mathbf{a}_{B/A})_{\text{rel}}$$

> [!info] Coriolis acceleration ($2\boldsymbol{\Omega} \times \mathbf{v}_{\text{rel}}$)
> **Coriolis acceleration** arises whenever a body moves with relative velocity $\mathbf{v}_{\text{rel}}$ inside a reference frame rotating at angular velocity $\boldsymbol{\Omega}$. Physically, half of the factor of 2 comes from the rotating frame turning the direction of $\mathbf{v}_{\text{rel}}$, and the other half comes from the particle moving to a larger or smaller radius where the frame's own tangential speed $\Omega r$ is different.
>
> Formula: $\mathbf{a}_{\text{Cor}} = 2\boldsymbol{\Omega} \times (\mathbf{v}_{B/A})_{\text{rel}}$
>
> Units: $\text{m/s}^2$ ($\text{ft/s}^2$).
>
> *(Hibbeler Sec. 16.8; Meriam & Kraige Sec. 5/7)*

> [!tip] Quick fact
> For a collar sliding radially on a straight rotating rod, the rotating-frame equation reduces directly to the polar acceleration components from [[Kinetics, work-energy & momentum]]: $a_r = \ddot{r} - r\dot{\theta}^2$ and $a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta}$, where $2\dot{r}\dot{\theta}$ is the Coriolis term. *(Hibbeler Sec. 16.8)*

> [!example] Worked Example 3. Collar sliding on a rotating arm with Coriolis acceleration (Hibbeler Sec. 16.8)
> A straight slotted arm $OA$ rotates counterclockwise in a horizontal plane about fixed pin $O$ with $\Omega = 4\ \text{rad/s}$ and $\dot{\Omega} = 2\ \text{rad/s}^2$. At the instant $r = 0.60\ \text{m}$, a collar $C$ slides outward along the arm at relative speed $v_{\text{rel}} = 1.5\ \text{m/s}$ while decelerating relative to the arm at $a_{\text{rel}} = -0.8\ \text{m/s}^2$. Determine the absolute velocity $\mathbf{v}_C$ and absolute acceleration $\mathbf{a}_C$ of the collar.
>
> **Basis:** Rotating unit vectors $\mathbf{u}_r$ (outward along arm $OA$), $\mathbf{u}_\theta$ (perpendicular to arm in CCW sense), and $\mathbf{k} = \mathbf{u}_r \times \mathbf{u}_\theta$. Pin $O$ is fixed ($\mathbf{v}_O = \mathbf{0}$, $\mathbf{a}_O = \mathbf{0}$).
>
> **Step 1. Absolute velocity ($\mathbf{v}_C$):**
> $$\mathbf{v}_C = \mathbf{v}_O + \boldsymbol{\Omega} \times \mathbf{r}_{C/O} + (\mathbf{v}_{C/O})_{\text{rel}}$$
> $$\mathbf{v}_C = \mathbf{0} + (4\mathbf{k}\ \text{rad/s}) \times (0.60\mathbf{u}_r\ \text{m}) + (1.5\mathbf{u}_r\ \text{m/s})$$
> $$\mathbf{v}_C = (1.500\mathbf{u}_r + 2.400\mathbf{u}_\theta)\ \text{m/s}$$
> $$v_C = \sqrt{(1.500\ \text{m/s})^2 + (2.400\ \text{m/s})^2} = 2.830\ \text{m/s}$$
>
> **Step 2. Individual acceleration terms:**
> $$\dot{\boldsymbol{\Omega}} \times \mathbf{r}_{C/O} = (2\mathbf{k}\ \text{rad/s}^2) \times (0.60\mathbf{u}_r\ \text{m}) = 1.200\mathbf{u}_\theta\ \text{m/s}^2$$
> $$\boldsymbol{\Omega} \times (\boldsymbol{\Omega} \times \mathbf{r}_{C/O}) = -(4\ \text{rad/s})^2(0.60\mathbf{u}_r\ \text{m}) = -9.600\mathbf{u}_r\ \text{m/s}^2$$
> $$\mathbf{a}_{\text{Cor}} = 2\boldsymbol{\Omega} \times (\mathbf{v}_{C/O})_{\text{rel}} = 2(4\mathbf{k}\ \text{rad/s}) \times (1.5\mathbf{u}_r\ \text{m/s}) = 12.00\mathbf{u}_\theta\ \text{m/s}^2$$
> $$(\mathbf{a}_{C/O})_{\text{rel}} = -0.800\mathbf{u}_r\ \text{m/s}^2$$
>
> **Step 3. Sum components and magnitude:**
> $$\mathbf{a}_C = (-9.600 - 0.800)\mathbf{u}_r + (1.200 + 12.00)\mathbf{u}_\theta = (-10.40\mathbf{u}_r + 13.20\mathbf{u}_\theta)\ \text{m/s}^2$$
> $$a_C = \sqrt{(-10.40\ \text{m/s}^2)^2 + (13.20\ \text{m/s}^2)^2} = 16.80\ \text{m/s}^2$$
>
> > [!success] Answer
> > $\mathbf{v}_C = 1.50\mathbf{u}_r + 2.40\mathbf{u}_\theta\ \text{m/s}$ ($v_C = 2.83\ \text{m/s}$) and $\mathbf{a}_C = -10.40\mathbf{u}_r + 13.20\mathbf{u}_\theta\ \text{m/s}^2$ ($a_C = 16.80\ \text{m/s}^2$). Notice that the Coriolis term ($12.0\ \text{m/s}^2$) provides over $90\%$ of the transverse acceleration.

---

## 2. Planar equations of motion: translation and fixed-axis rotation

### 2.1 Planar Newton-Euler equations and the Kinetic Diagram

Consider a rigid body symmetric about the $x$-$y$ plane of motion. Summing $\mathbf{F}_i = m_i\mathbf{a}_i$ over every differential mass element $dm$ cancels all internal action-reaction pairs and leaves the mass-center translational law already established in [[Kinetics, work-energy & momentum]]. Summing moments of all forces about the mass center $G$ yields the rotational law, where the body's resistance to angular acceleration is its centroidal mass moment of inertia $I_G = \int r^2\,dm$ from [[Centroids, Center of Gravity, and Moments of Inertia]] *(Capote & Mandawe p. 366; Hibbeler Sec. 17.2; Meriam & Kraige Sec. 6/2)*:

$$\sum F_x = m a_{Gx}, \qquad \sum F_y = m a_{Gy}, \qquad \sum M_G = I_G \alpha$$

To keep signs consistent, draw two side-by-side diagrams for every kinetics problem: the **Free-Body Diagram (FBD)** showing all external forces and couples, and the **Kinetic Diagram (KD)** showing the effective force vector $m\mathbf{a}_G$ attached at $G$ and the effective couple $I_G\alpha$. Because the external force system on the FBD is equipollent to the kinetic vector system on the KD, moments can be summed about **any arbitrary point $P$** in the plane *(Hibbeler Sec. 17.2)*:

$$\sum M_P = \sum (M_k)_P = I_G\alpha + m a_G d$$

where $d$ is the perpendicular moment arm from point $P$ to the line of action of $m\mathbf{a}_G$, with signs matching the chosen positive rotation sense.

> [!tip] Quick fact
> When summing moments about an arbitrary point $P$ (not $G$ and not a fixed pivot $O$), do not write $\sum M_P = I_P\alpha$ unless $P$ has zero acceleration or its acceleration vector passes directly through $G$. Using $\sum M_P = \sum (M_k)_P$ from the Kinetic Diagram is always valid. *(Hibbeler Sec. 17.2; Meriam & Kraige Sec. 6/2)*

### 2.2 Rigid-body translation: slipping vs. tipping

In pure translation ($\alpha = 0$), the planar equations reduce to $\sum F_x = m a_{Gx}$, $\sum F_y = m a_{Gy}$, and $\sum M_G = 0$. Even though the body does not rotate, the moment equation $\sum M_G = 0$ is still active: it determines **dynamic weight transfer** (how normal reactions shift toward the rear wheels during acceleration or toward the front wheels during braking) and reveals whether a tall body will **slip** or **tip** first *(Hibbeler Sec. 17.3; Meriam & Kraige Sec. 6/3)*.

For a uniform rectangular block of width $b$ and height $h$ resting on a flat accelerating surface (static friction coefficient $\mu_s$), friction provides the forward accelerating force $f = ma_G$. Taking moments about $G$ shifts the resultant normal force $N = mg$ backward by distance $x_N$ so that $N x_N = f (h/2)$:

$$x_N = \frac{a_G}{g}\left(\frac{h}{2}\right)$$

Tipping impends when $N$ reaches the rear edge ($x_N = b/2$), while slipping impends when $f$ reaches $\mu_s N$:

$$a_{\text{slip}} = \mu_s g, \qquad a_{\text{tip}} = g\left(\frac{b}{h}\right)$$
The smaller of these two accelerations governs which failure mode occurs first.

![[dyn-3-02-translation-fixed-axis-fbd.webp|480]]
*Left: accelerating crate FBD and kinetic force $m a_G$ showing backward normal-force shift $x_N$ (Example 4). Right: pivoted slender rod released from horizontal showing pin reactions $O_n, O_t$, kinetic vectors, and center of percussion $q = 2L/3$ (Example 5). Basis: Hibbeler Sec. 17.3–17.4.*

> [!example] Worked Example 4. Accelerating crate: slipping vs. tipping and normal-force shift (Hibbeler Sec. 17.3)
> A uniform rectangular crate of mass $m = 80\ \text{kg}$, base width $b = 0.80\ \text{m}$, and height $h = 1.40\ \text{m}$ rests unstrapped on a horizontal flatbed truck. The coefficient of static friction between the crate and truck bed is $\mu_s = 0.45$. (a) Determine the maximum forward acceleration of the truck before the crate either slips or tips, and identify which occurs first. (b) At a safe acceleration of $a = 3.0\ \text{m/s}^2$, find the friction force $f$ and the backward shift $x_N$ of the resultant normal force behind $G$.
>
> **Basis:** Rectilinear translation ($\alpha = 0$, $a_{Gy} = 0$, $g = 9.81\ \text{m/s}^2$); mass center $G$ at geometric center ($h_G = h/2 = 0.70\ \text{m}$, $b/2 = 0.40\ \text{m}$).
>
> **Step 1. Slipping threshold ($a_{\text{slip}}$):**
> $$N = mg = (80\ \text{kg})(9.81\ \text{m/s}^2) = 784.8\ \text{N}$$
> $$f_{\max} = \mu_s N = m a_{\text{slip}} \implies a_{\text{slip}} = \mu_s g = (0.45)(9.81\ \text{m/s}^2) = 4.415\ \text{m/s}^2$$
>
> **Step 2. Tipping threshold ($a_{\text{tip}}$):**
> Setting $x_N = b/2 = 0.40\ \text{m}$ in $\sum M_G = 0$:
> $$N\left(\frac{b}{2}\right) - f\left(\frac{h}{2}\right) = 0 \implies mg\left(\frac{b}{2}\right) = m a_{\text{tip}}\left(\frac{h}{2}\right)$$
> $$a_{\text{tip}} = g\left(\frac{b}{h}\right) = (9.81\ \text{m/s}^2)\left(\frac{0.80\ \text{m}}{1.40\ \text{m}}\right) = 5.606\ \text{m/s}^2$$
> Because $a_{\text{slip}} = 4.41\ \text{m/s}^2 < a_{\text{tip}} = 5.61\ \text{m/s}^2$, the crate **slips first**.
>
> **Step 3. Friction force and normal-force shift at $a = 3.0\ \text{m/s}^2$:**
> $$f = ma = (80\ \text{kg})(3.0\ \text{m/s}^2) = 240.0\ \text{N}$$
> $$x_N = \frac{f\,h_G}{N} = \frac{(240.0\ \text{N})(0.70\ \text{m})}{784.8\ \text{N}} = 0.2141\ \text{m}$$
> Since $x_N = 0.214\ \text{m} < b/2 = 0.40\ \text{m}$, the normal force remains well inside the base.
>
> > [!success] Answer
> > (a) $a_{\max} = 4.41\ \text{m/s}^2$ (slips before tipping); (b) $f = 240\ \text{N}$ forward, $x_N = 0.214\ \text{m}$ behind $G$.

### 2.3 Fixed-axis rotation, dynamic pin reactions, and center of percussion

When a rigid body rotates about a fixed pin $O$ at distance $r_G$ from mass center $G$, point $G$ moves in a circular path of radius $r_G$. Aligning coordinates along the normal ($n$, pointing from $G$ toward $O$) and tangential ($t$, pointing in the direction of $\alpha$) directions gives *(Hibbeler Sec. 17.4; Meriam & Kraige Sec. 6/4)*:

$$\sum F_n = m a_{Gn} = m r_G \omega^2, \qquad \sum F_t = m a_{Gt} = m r_G \alpha, \qquad \sum M_G = I_G \alpha$$

Summing moments directly about the fixed pin $O$ eliminates the unknown pin reactions $O_n$ and $O_t$ in one step. Using $\sum M_O = I_G\alpha + (m r_G\alpha)r_G = (I_G + m r_G^2)\alpha$ and the Parallel-Axis Theorem $I_O = I_G + m r_G^2$ from [[Centroids, Center of Gravity, and Moments of Inertia]]:

$$\sum M_O = I_O \alpha$$

> [!info] Center of percussion ($q$)
> For a rigid body pivoted at fixed pin $O$, the **center of percussion** is the specific point along line $OG$ (at distance $q$ from $O$) where a transverse applied force or impact produces **zero tangential pin reaction** ($O_t = 0$) at the pivot.
>
> Formula:
> $$q = \frac{I_O}{m r_G} = \frac{k_O^2}{r_G} = r_G + \frac{k_G^2}{r_G}$$
>
> Units: $\text{m}$ ($\text{ft}$). Example: for a uniform slender rod of length $L$ pivoted at one end ($I_O = \frac{1}{3}mL^2$, $r_G = L/2$), $q = \frac{2}{3}L$.
>
> *(Meriam & Kraige Sec. 6/4; Hibbeler Sec. 17.4)*

In impact testing machines (Charpy and Izod pendulums) and striking hammers, the striking face is placed at the center of percussion so that shock loads do not shear the pivot bearings.

> [!example] Worked Example 5. Pivoted slender rod: angular acceleration, pin reactions, and center of percussion (Hibbeler Sec. 17.4)
> A uniform slender rod of mass $m = 6\ \text{kg}$ and length $L = 1.2\ \text{m}$ is pinned at one end $O$ and released from rest in the horizontal position. (a) Find its initial angular acceleration $\alpha$ and pin reactions $O_n, O_t$ immediately upon release. (b) Find its angular speed $\omega$ and pin reactions as it swings through the vertical position. (c) Locate its center of percussion from $O$.
>
> **Basis:** Fixed-axis rotation about frictionless pin $O$; $g = 9.81\ \text{m/s}^2$; $r_G = L/2 = 0.60\ \text{m}$. From [[Centroids, Center of Gravity, and Moments of Inertia]], $I_G = \frac{1}{12}mL^2$ and $I_O = \frac{1}{3}mL^2$.
>
> **Step 1. Mass moments of inertia:**
> $$I_G = \frac{1}{12}(6\ \text{kg})(1.2\ \text{m})^2 = 0.7200\ \text{kg}\cdot\text{m}^2$$
> $$I_O = \frac{1}{3}(6\ \text{kg})(1.2\ \text{m})^2 = 2.880\ \text{kg}\cdot\text{m}^2$$
>
> **Step 2. Part (a) Release at horizontal ($\omega = 0$):**
> $$\sum M_O = I_O\alpha \implies (6\ \text{kg})(9.81\ \text{m/s}^2)(0.60\ \text{m}) = (2.880\ \text{kg}\cdot\text{m}^2)\alpha$$
> $$\alpha = \frac{35.316\ \text{N}\cdot\text{m}}{2.880\ \text{kg}\cdot\text{m}^2} = 12.26\ \text{rad/s}^2\quad (\text{CW})$$
> $$a_{Gt} = r_G\alpha = (0.60\ \text{m})(12.2625\ \text{rad/s}^2) = 7.358\ \text{m/s}^2\quad (\text{downward})$$
> $$\sum F_n = m r_G\omega^2 \implies O_n = 0\ \text{N}$$
> $$\sum F_t = m a_{Gt} \implies mg - O_t = m a_{Gt} \implies O_t = (6\ \text{kg})(9.81\ \text{m/s}^2 - 7.3575\ \text{m/s}^2) = 14.72\ \text{N}\quad (\text{upward})$$
> Note that $O_t = \frac{1}{4}mg$ is exact for any uniform slender rod released from horizontal.
>
> **Step 3. Part (b) Vertical position ($\alpha = 0$ since $mg$ passes through $O$):**
> By conservation of energy as $G$ drops by $r_G = 0.60\ \text{m}$:
> $$mg r_G = \frac{1}{2}I_O\omega^2 \implies \omega = \sqrt{\frac{2(6\ \text{kg})(9.81\ \text{m/s}^2)(0.60\ \text{m})}{2.880\ \text{kg}\cdot\text{m}^2}} = \sqrt{\frac{3g}{L}} = 4.952\ \text{rad/s}$$
> $$\sum F_n = m r_G\omega^2 \implies O_n - mg = m r_G\omega^2$$
> $$O_n = (6\ \text{kg})(9.81\ \text{m/s}^2) + (6\ \text{kg})(0.60\ \text{m})(4.9523\ \text{rad/s})^2 = 58.86\ \text{N} + 88.29\ \text{N} = 147.2\ \text{N}\quad (\text{upward})$$
> $$\sum F_t = 0 \implies O_t = 0\ \text{N}$$
> Note that $O_n = 2.5\,mg$ at the bottom of the swing regardless of length $L$.
>
> **Step 4. Part (c) Center of percussion:**
> $$q = \frac{I_O}{m r_G} = \frac{2.880\ \text{kg}\cdot\text{m}^2}{(6\ \text{kg})(0.60\ \text{m})} = 0.800\ \text{m}\quad \left(\frac{2}{3}L\right)$$
>
> > [!success] Answer
> > (a) $\alpha = 12.26\ \text{rad/s}^2$ CW, $O_n = 0$, $O_t = 14.72\ \text{N}$ upward; (b) $\omega = 4.95\ \text{rad/s}$, $O_n = 147.2\ \text{N}$ upward ($2.5\,mg$), $O_t = 0$; (c) $q = 0.800\ \text{m}$ from $O$.

> [!example] Worked Example 6. Massive hoist drum coupled to a hanging block (Hibbeler Sec. 17.4)
> A hoist drum of mass $m_d = 40\ \text{kg}$, outer radius $R = 0.25\ \text{m}$, and radius of gyration $k_O = 0.20\ \text{m}$ rotates about its fixed horizontal centroidal axle $O$ against a constant bearing friction torque $M_f = 8\ \text{N}\cdot\text{m}$. A lightweight inextensible cable wrapped around the drum supports a hanging block of mass $m_b = 25\ \text{kg}$. When released from rest, find (a) the angular acceleration $\alpha$ of the drum and linear acceleration $a$ of the block, (b) the cable tension $T$, and (c) the vertical bearing reaction $O_y$.
>
> **Basis:** No cable slip on drum ($a = R\alpha$); $g = 9.81\ \text{m/s}^2$. Unlike the massless-pulley model in [[Kinetics, work-energy & momentum]], cable tension $T$ is strictly less than the static weight $m_b g$ because part of the weight accelerates both the block and the drum.
>
> **Step 1. Drum mass moment of inertia:**
> $$I_O = m_d k_O^2 = (40\ \text{kg})(0.20\ \text{m})^2 = 1.600\ \text{kg}\cdot\text{m}^2$$
>
> **Step 2. Coupled equations of motion (block and drum):**
> For the descending block ($+$ downward):
> $$m_b g - T = m_b a = m_b R\alpha \implies T = m_b(g - R\alpha)$$
> For the rotating drum ($+$ in lowering direction):
> $$T R - M_f = I_O\alpha$$
> Substituting $T$ into the drum moment equation:
> $$m_b(g - R\alpha)R - M_f = I_O\alpha \implies \alpha = \frac{m_b g R - M_f}{I_O + m_b R^2}$$
> $$\alpha = \frac{(25\ \text{kg})(9.81\ \text{m/s}^2)(0.25\ \text{m}) - 8\ \text{N}\cdot\text{m}}{1.600\ \text{kg}\cdot\text{m}^2 + (25\ \text{kg})(0.25\ \text{m})^2} = \frac{53.3125\ \text{N}\cdot\text{m}}{3.1625\ \text{kg}\cdot\text{m}^2} = 16.86\ \text{rad/s}^2$$
> $$a = R\alpha = (0.25\ \text{m})(16.858\ \text{rad/s}^2) = 4.214\ \text{m/s}^2$$
>
> **Step 3. Cable tension ($T$) and bearing reaction ($O_y$):**
> $$T = (25\ \text{kg})(9.81\ \text{m/s}^2 - 4.214\ \text{m/s}^2) = 139.9\ \text{N}$$
> (Sanity check: static weight is $25 \times 9.81 = 245.3\ \text{N}$; dynamic tension $139.9\ \text{N}$ is properly smaller.)
> Since the drum center $O$ does not translate ($a_{Oy} = 0$):
> $$O_y = m_d g + T = (40\ \text{kg})(9.81\ \text{m/s}^2) + 139.9\ \text{N} = 392.4\ \text{N} + 139.9\ \text{N} = 532.3\ \text{N}$$
>
> > [!success] Answer
> > (a) $\alpha = 16.86\ \text{rad/s}^2$, $a = 4.21\ \text{m/s}^2$; (b) $T = 139.9\ \text{N}$; (c) $O_y = 532.3\ \text{N}$ upward.

---

## 3. General plane motion: rolling without slipping, slipping check, and coupled mechanisms

### 3.1 Equations of motion and the friction-verification protocol

In general plane motion, a rigid body translates and rotates simultaneously, so all three planar equations are coupled:

$$\sum F_x = m a_{Gx}, \qquad \sum F_y = m a_{Gy}, \qquad \sum M_G = I_G \alpha$$

When a circular wheel, cylinder, or spool of outer radius $R$ rolls on a stationary flat surface, there are four scalar unknowns on the FBD/KD ($a_G$, $\alpha$, normal force $N$, and friction force $f$) but only three equations of motion. The fourth equation comes from the **contact condition**, which has two mutually exclusive regimes *(Hibbeler Sec. 17.5; Meriam & Kraige Sec. 6/5)*:

1. **Rolling without slipping (pure rolling):** Static friction holds the contact point $C$ momentarily stationary relative to the surface. The kinematic constraint is $a_G = R\alpha$, and static friction $f$ is an **unknown reaction** that is NOT equal to $\mu_s N$ (it takes whatever value is needed up to $\mu_s N$).
2. **Rolling with slipping:** Static friction cannot meet the no-slip demand. The constraint $a_G = R\alpha$ breaks, $a_G$ and $\alpha$ become independent, and the fourth equation becomes the kinetic friction law $f = \mu_k N$ opposing the direction of relative slip at contact point $C$.

> [!important] Mandatory three-step rolling protocol
> Never assume $f = \mu_s N$ on a rolling wheel. Always follow this sequence:
> 1. **Assume pure rolling** ($a_G = R\alpha$) and solve the three equations of motion for $a_G$, $\alpha$, $N$, and the required friction force $f$.
> 2. **Check static friction:** verify whether $|f| \le \mu_s N$. If true, the pure-rolling solution is exact.
> 3. **Re-solve if slipping:** if $|f| > \mu_s N$, discard $a_G = R\alpha$, set $f = \mu_k N$ in the direction opposing slip, and solve again for independent $a_G$ and $\alpha$. *(Hibbeler Sec. 17.5; Meriam & Kraige Sec. 6/5)*

For a symmetric wheel rolling without slipping on a flat surface, the acceleration of contact point $C$ is purely upward ($R\omega^2$) and passes directly through the mass center $G$. Consequently, summing moments about the Instantaneous Center $C$ simplifies cleanly to:

$$\sum M_C = I_C \alpha = (I_G + m R^2)\alpha$$

This single equation gives $\alpha$ immediately without involving $f$ or $N$ at all, and reveals at a glance which direction a pulled spool will roll.

![[dyn-3-03-rolling-spool-incline-fbd.webp|480]]
*Left: stepped spool pulled horizontally at the bottom of its inner hub, analyzed about IC contact point $C$ (Example 7). Right: pure-rolling vs. slipping comparison for a solid cylinder and thin hoop on a $30^\circ$ incline (Example 8). Basis: Hibbeler Sec. 17.5.*

> [!example] Worked Example 7. Stepped spool pulled horizontally at its inner hub (Hibbeler Sec. 17.5)
> A stepped spool of mass $m = 30\ \text{kg}$, centroidal radius of gyration $k_G = 0.22\ \text{m}$, outer radius $R = 0.35\ \text{m}$, and inner hub radius $r = 0.15\ \text{m}$ rests on a rough horizontal floor ($\mu_s = 0.25$, $\mu_k = 0.20$). A horizontal cord wrapped around the bottom of the inner hub is pulled to the right with $P = 90\ \text{N}$. Determine the angular acceleration $\alpha$, the acceleration $a_G$, and whether the spool slips.
>
> **Basis:** Assume rolling to the right without slipping ($a_G = R\alpha$, $\alpha$ CW); $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Mass moments of inertia ($I_G$ and $I_C$):**
> $$I_G = m k_G^2 = (30\ \text{kg})(0.22\ \text{m})^2 = 1.452\ \text{kg}\cdot\text{m}^2$$
> $$I_C = I_G + m R^2 = 1.452\ \text{kg}\cdot\text{m}^2 + (30\ \text{kg})(0.35\ \text{m})^2 = 5.127\ \text{kg}\cdot\text{m}^2$$
>
> **Step 2. Moment about contact point $C$ (CW positive):**
> The cord pulls rightward at vertical height $R - r = 0.35 - 0.15 = 0.20\ \text{m}$ above $C$, creating a **clockwise** moment about $C$ (so the spool rolls to the right, winding the cord up):
> $$\sum M_C = I_C\alpha \implies P(R - r) = I_C\alpha$$
> $$\alpha = \frac{(90\ \text{N})(0.35\ \text{m} - 0.15\ \text{m})}{5.127\ \text{kg}\cdot\text{m}^2} = \frac{18.00\ \text{N}\cdot\text{m}}{5.127\ \text{kg}\cdot\text{m}^2} = 3.511\ \text{rad/s}^2\quad (\text{CW})$$
> $$a_G = R\alpha = (0.35\ \text{m})(3.5108\ \text{rad/s}^2) = 1.229\ \text{m/s}^2\quad (\text{right})$$
>
> **Step 3. Friction force and no-slip check:**
> $$\sum F_x = m a_G \implies P - f = m a_G$$
> $$f = 90\ \text{N} - (30\ \text{kg})(1.2288\ \text{m/s}^2) = 53.14\ \text{N}\quad (\text{left})$$
> $$N = mg = (30\ \text{kg})(9.81\ \text{m/s}^2) = 294.3\ \text{N}$$
> $$f_{\max} = \mu_s N = (0.25)(294.3\ \text{N}) = 73.58\ \text{N}$$
> Since $|f| = 53.14\ \text{N} \le f_{\max} = 73.58\ \text{N}$, the spool **rolls without slipping**.
>
> > [!success] Answer
> > $\alpha = 3.51\ \text{rad/s}^2$ CW, $a_G = 1.23\ \text{m/s}^2$ right, $f = 53.1\ \text{N}$ left; no slipping occurs.

### 3.2 Rolling down an incline: shape factor and critical slope

For any symmetric rolling body (sphere, solid cylinder, hollow tube, or thin hoop) of mass $m$, radius $r$, and centroidal radius of gyration $k_G$ released on a rough incline of angle $\theta$, summing moments about contact point $C$ gives $mg\sin\theta\cdot r = m(k_G^2 + r^2)\alpha$. Substituting $a_G = r\alpha$ yields the universal pure-rolling incline formula *(Hibbeler Sec. 17.5; Meriam & Kraige Sec. 6/5)*:

$$a_G = \frac{g\sin\theta}{1 + k_G^2/r^2}, \qquad f = \frac{mg\sin\theta}{1 + r^2/k_G^2}$$

Setting $f \le \mu_s N = \mu_s mg\cos\theta$ gives the minimum static friction required to prevent slipping:

$$\mu_{s,\min} = \frac{\tan\theta}{1 + r^2/k_G^2} \iff \tan\theta_{\max} = \mu_s\left(1 + \frac{r^2}{k_G^2}\right)$$

> [!tip] Quick fact
> In a pure-rolling race down any incline, mass $m$ and radius $r$ cancel completely. Only the dimensionless shape factor $c = k_G^2/r^2$ decides the winner (smallest $c$ wins): **solid sphere** ($c = 2/5$, $a_G = \frac{5}{7}g\sin\theta$) beats **solid cylinder/disk** ($c = 1/2$, $a_G = \frac{2}{3}g\sin\theta$), which beats **hollow spherical shell** ($c = 2/3$, $a_G = \frac{3}{5}g\sin\theta$), which beats **thin hoop** ($c = 1$, $a_G = \frac{1}{2}g\sin\theta$). *(Hibbeler Sec. 17.5)*

> [!example] Worked Example 8. Solid cylinder vs. thin hoop on a rough incline and slipping transition (Hibbeler Sec. 17.5)
> (a) A solid cylinder ($k_G^2/r^2 = 1/2$) and a thin hoop ($k_G^2/r^2 = 1$) are released from rest on a $30^\circ$ incline with $\mu_s = 0.30$. Compute the acceleration $a_G$ and minimum required $\mu_s$ for each body. (b) Now suppose the incline is oiled so that $\mu_s = 0.15$ and $\mu_k = 0.12$. For a $10\ \text{kg}$ solid cylinder of radius $R = 0.20\ \text{m}$, find the actual $a_G$ and $\alpha$.
>
> **Basis:** Down-slope taken as $+x$, outward normal as $+y$; $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Part (a) Pure-rolling acceleration and $\mu_{s,\min}$ at $\theta = 30^\circ$:**
> For the solid cylinder ($k_G^2/r^2 = 1/2$, $r^2/k_G^2 = 2$):
> $$a_{G,\text{cyl}} = \frac{(9.81\ \text{m/s}^2)\sin 30^\circ}{1 + 1/2} = \frac{4.905\ \text{m/s}^2}{1.5} = 3.270\ \text{m/s}^2$$
> $$\mu_{s,\min,\text{cyl}} = \frac{\tan 30^\circ}{1 + 2} = \frac{0.57735}{3} = 0.1925 \le 0.30\quad (\text{pure rolling})$$
> For the thin hoop ($k_G^2/r^2 = 1$, $r^2/k_G^2 = 1$):
> $$a_{G,\text{hoop}} = \frac{(9.81\ \text{m/s}^2)\sin 30^\circ}{1 + 1} = \frac{4.905\ \text{m/s}^2}{2.0} = 2.453\ \text{m/s}^2$$
> $$\mu_{s,\min,\text{hoop}} = \frac{\tan 30^\circ}{1 + 1} = \frac{0.57735}{2} = 0.2887 \le 0.30\quad (\text{pure rolling})$$
>
> **Step 2. Part (b) Slipping check for solid cylinder on oiled incline ($\mu_s = 0.15$, $\mu_k = 0.12$):**
> Because $\mu_s = 0.15 < \mu_{s,\min,\text{cyl}} = 0.1925$, static friction is insufficient; the cylinder **rolls and slips**. Drop $a_G = R\alpha$ and set $f = \mu_k N$ directed up the incline:
> $$N = mg\cos 30^\circ = (10\ \text{kg})(9.81\ \text{m/s}^2)(0.86603) = 84.96\ \text{N}$$
> $$f = \mu_k N = (0.12)(84.957\ \text{N}) = 10.195\ \text{N}$$
> $$\sum F_x = m a_G \implies a_G = g(\sin 30^\circ - \mu_k\cos 30^\circ) = (9.81\ \text{m/s}^2)(0.5000 - 0.12 \times 0.86603) = 3.886\ \text{m/s}^2$$
> $$I_G = \frac{1}{2}m R^2 = \frac{1}{2}(10\ \text{kg})(0.20\ \text{m})^2 = 0.2000\ \text{kg}\cdot\text{m}^2$$
> $$\sum M_G = I_G\alpha \implies \alpha = \frac{f R}{I_G} = \frac{(10.195\ \text{N})(0.20\ \text{m})}{0.2000\ \text{kg}\cdot\text{m}^2} = 10.19\ \text{rad/s}^2$$
> (Sanity check: $R\alpha = (0.20)(10.195) = 2.04\ \text{m/s}^2 < a_G = 3.89\ \text{m/s}^2$. This confirms that the contact point slides forward down the incline.)
>
> > [!success] Answer
> > (a) Cylinder: $a_G = 3.27\ \text{m/s}^2$ ($\mu_{s,\min} = 0.193$); hoop: $a_G = 2.45\ \text{m/s}^2$ ($\mu_{s,\min} = 0.289$); (b) Slipping cylinder: $a_G = 3.89\ \text{m/s}^2$ down-slope, $\alpha = 10.19\ \text{rad/s}^2$ CW.

---

## 4. Work, energy, and shaft power for rigid bodies

### 4.1 Kinetic energy of a rigid body, couple work, and shaft power

In [[Kinetics, work-energy & momentum]], kinetic energy of a particle was $T = \frac{1}{2}mv^2$, and pure centroidal rotation gave $T = \frac{1}{2}I\omega^2$. For a rigid body in **general plane motion**, summing $\frac{1}{2}v_i^2\,dm$ over every particle $i$ using $\mathbf{v}_i = \mathbf{v}_G + \boldsymbol{\omega}\times\mathbf{r}_{i/G}$ cancels the cross term (by definition of the mass center $G$, $\int \mathbf{r}_{i/G}\,dm = \mathbf{0}$) and separates total kinetic energy cleanly into translation of $G$ plus rotation about $G$ *(Hibbeler Sec. 18.1; Meriam & Kraige Sec. 6/6)*:

$$T = \frac{1}{2}m v_G^2 + \frac{1}{2}I_G\omega^2$$

Three special cases simplify this formula immediately:
- **Pure translation ($\omega = 0$):** $T = \frac{1}{2}m v_G^2$.
- **Fixed-axis rotation about $O$ ($v_G = r_G\omega$):** $T = \frac{1}{2}(I_G + m r_G^2)\omega^2 = \frac{1}{2}I_O\omega^2$.
- **Pure rolling without slipping about IC ($v_G = R\omega$):** $T = \frac{1}{2}(I_G + m R^2)\omega^2 = \frac{1}{2}I_{\text{IC}}\omega^2$.

When an external couple moment $M$ acts on a rigid body rotating through an angle $\theta$ (in radians), its work is $U_{1\to 2} = \int_{\theta_1}^{\theta_2} M\,d\theta$, which for a constant torque $T$ reduces to $U_{1\to 2} = T(\theta_2 - \theta_1)$. Differentiating with respect to time gives **rotational shaft power** *(AERC Day 24, p. 1; Hibbeler Sec. 18.2)*:

$$P = T\omega = 2\pi N T$$

where $T$ is shaft torque in $\text{N}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$), $\omega$ is angular speed in $\text{rad/s}$, and $N$ is speed in $\text{rev/s}$ (use $N/60$ if $N$ is given in $\text{rpm}$).

> [!info] Coefficient of fluctuation of speed ($C_s$) for a flywheel
> A **flywheel** is a heavy rotating disk or rim mounted on a shaft to absorb surplus energy during low-load portions of a machine cycle and release energy during peak loads (such as a punch press stroke). The **coefficient of fluctuation of speed** $C_s$ measures the allowable fractional speed swing about the mean speed $\omega_{\text{avg}} = \frac{1}{2}(\omega_{\max} + \omega_{\min})$:
>
> $$C_s = \frac{\omega_{\max} - \omega_{\min}}{\omega_{\text{avg}}} = \frac{N_{\max} - N_{\min}}{N_{\text{avg}}}$$
>
> The energy released or absorbed between $\omega_{\max}$ and $\omega_{\min}$ is:
> $$\Delta E = \frac{1}{2}I(\omega_{\max}^2 - \omega_{\min}^2) = I\omega_{\text{avg}}^2 C_s$$
>
> Units: $C_s$ dimensionless (often expressed as a percentage), $\Delta E$ in $\text{J}$ or $\text{kJ}$.
>
> *(AERC Day 24, pp. 1, 3; Hibbeler Sec. 18.1)*

> [!tip] Quick fact
> Static friction at the contact point of a wheel rolling **without slipping** does **zero work** ($U_f = 0$), because the material point in contact with the ground has zero instantaneous displacement ($\mathbf{v}_C = \mathbf{0}$). Mechanical energy is therefore conserved in pure rolling unless an external brake torque, drag force, or slipping occurs. *(Hibbeler Sec. 18.3)*

> [!example] Worked Example 9. Shaft power transmission and flywheel energy fluctuation (Board standard; AERC Day 24, pp. 1, 3)
> (a) A drive shaft transmits a steady torque of $T = 188\ \text{N}\cdot\text{m}$ at $1{,}350\ \text{rpm}$. Find the transmitted power in $\text{kW}$ and in horsepower ($\text{hp}$). (b) A punching-press flywheel with mass moment of inertia $I = 200\ \text{kg}\cdot\text{m}^2$ slows from $300\ \text{rpm}$ to $270\ \text{rpm}$ during a single punching stroke. Compute the kinetic energy released $\Delta E$ in $\text{kJ}$ and the coefficient of fluctuation of speed $C_s$.
>
> **Basis:** Steady shaft rotation for (a); $1\ \text{hp} = 0.746\ \text{kW}$ *(AERC Day 24, p. 1)*. Fixed-axis flywheel rotation for (b).
>
> **Step 1. Part (a) Angular speed and shaft power:**
> $$\omega = \frac{2\pi(1{,}350\ \text{rev/min})}{60\ \text{s/min}} = 141.37\ \text{rad/s}$$
> $$P = T\omega = (188\ \text{N}\cdot\text{m})(141.372\ \text{rad/s}) = 26{,}578\ \text{W} = 26.58\ \text{kW}$$
> $$P_{\text{hp}} = \frac{26.578\ \text{kW}}{0.746\ \text{kW/hp}} = 35.63\ \text{hp}$$
>
> **Step 2. Part (b) Flywheel energy drop ($\Delta E$) and $C_s$:**
> $$\omega_1 = \frac{2\pi(300)}{60} = 31.416\ \text{rad/s}, \qquad \omega_2 = \frac{2\pi(270)}{60} = 28.274\ \text{rad/s}$$
> $$\Delta E = \frac{1}{2}I(\omega_1^2 - \omega_2^2) = \frac{1}{2}(200\ \text{kg}\cdot\text{m}^2)\left[(31.416\ \text{rad/s})^2 - (28.274\ \text{rad/s})^2\right]$$
> $$\Delta E = 100(986.96 - 799.44)\ \text{J} = 18{,}752\ \text{J} = 18.75\ \text{kJ}$$
> $$\omega_{\text{avg}} = \frac{31.416 + 28.274}{2} = 29.845\ \text{rad/s}$$
> $$C_s = \frac{\omega_1 - \omega_2}{\omega_{\text{avg}}} = \frac{31.416 - 28.274}{29.845} = 0.1053\quad (10.53\%)$$
> (Cross-check: $I\omega_{\text{avg}}^2 C_s = (200)(29.845)^2(0.10526) = 18{,}752\ \text{J}$, exact match.)
>
> > [!success] Answer
> > (a) $P = 26.58\ \text{kW}$ ($35.63\ \text{hp}$); (b) $\Delta E = 18.75\ \text{kJ}$, $C_s = 0.1053$ ($10.53\%$).

### 4.2 Conservation of energy and connected rigid-body systems

For any rigid body or interconnected assembly of rigid bodies (gears, pulleys, linkages, rolling wheels), the Principle of Work and Energy holds in the exact same form as in [[Kinetics, work-energy & momentum]] *(Hibbeler Sec. 18.4–18.5; Meriam & Kraige Sec. 6/6)*:

$$T_1 + V_1 + (U_{1\to 2})_{\text{nc}} = T_2 + V_2$$

where $V = V_g + V_e = m g y_G + \frac{1}{2}k s^2$ sums the gravitational potential energy of each body's **mass center $G$** and the elastic potential energy of every linear spring (using stretch $s = l - l_0$ measured from unstretched length $l_0$). Internal pin forces, inextensible cord tensions, and gear tooth contact forces act in equal and opposite pairs over equal displacements, so their net work on the whole system cancels to zero.

When a problem asks for both speed at a new position and a support reaction at that position, solve in two stages: use work-energy first to find $\omega_2$ cleanly, then substitute $\omega_2$ into the $n$-$t$ equations of motion from Section 2.

![[dyn-3-04-rigid-body-energy-flywheel.webp|480]]
*Left: pivoted slender rod with linear spring moving from horizontal rest to vertical downward (Example 10). Right: kinetic energy partition across rolling disk A, massive pulley B, and hanging block C after a $1.5\ \text{m}$ drop (Example 11). Basis: Hibbeler Sec. 18.4–18.5.*

> [!example] Worked Example 10. Pivoted slender rod with attached spring: energy plus pin reaction (Hibbeler Sec. 18.5)
> A uniform slender rod of mass $m = 10\ \text{kg}$ and length $L = 1.2\ \text{m}$ is pinned at end $O$. A linear spring of stiffness $k = 250\ \text{N/m}$ and unstretched length $l_0 = 0.50\ \text{m}$ connects the rod's midpoint $G$ ($r_G = 0.60\ \text{m}$) to a fixed anchor $C$ located $0.60\ \text{m}$ directly above $O$. The rod is released from rest in the horizontal position. Determine (a) its angular velocity $\omega_2$ when it reaches the vertical downward position and (b) the vertical pin reaction $O_y$ at that instant.
>
> **Basis:** Frictionless pin $O$; datum $y = 0$ at pin $O$; $g = 9.81\ \text{m/s}^2$; $I_O = \frac{1}{3}mL^2$.
>
> **Step 1. Inertia and spring stretches at Positions 1 and 2:**
> $$I_O = \frac{1}{3}(10\ \text{kg})(1.2\ \text{m})^2 = 4.800\ \text{kg}\cdot\text{m}^2$$
> At Position 1 (horizontal), $G_1$ is at $(0.60, 0)\ \text{m}$ and $C$ is at $(0, 0.60)\ \text{m}$:
> $$l_1 = \sqrt{(0.60\ \text{m})^2 + (0.60\ \text{m})^2} = 0.8485\ \text{m} \implies s_1 = l_1 - l_0 = 0.8485 - 0.50 = 0.3485\ \text{m}$$
> At Position 2 (vertical downward), $G_2$ is at $(0, -0.60)\ \text{m}$:
> $$l_2 = 0.60\ \text{m} + 0.60\ \text{m} = 1.200\ \text{m} \implies s_2 = l_2 - l_0 = 1.200 - 0.50 = 0.7000\ \text{m}$$
>
> **Step 2. Part (a) Conservation of mechanical energy ($T_1 + V_1 = T_2 + V_2$):**
> $$T_1 = 0, \qquad V_{g1} = 0, \qquad V_{e1} = \frac{1}{2}(250\ \text{N/m})(0.3485\ \text{m})^2 = 15.18\ \text{J}$$
> $$V_{g2} = -mg r_G = -(10\ \text{kg})(9.81\ \text{m/s}^2)(0.60\ \text{m}) = -58.86\ \text{J}$$
> $$V_{e2} = \frac{1}{2}(250\ \text{N/m})(0.7000\ \text{m})^2 = 61.25\ \text{J}$$
> $$T_2 = (V_{g1} + V_{e1}) - (V_{g2} + V_{e2}) = 15.18\ \text{J} - (-58.86\ \text{J} + 61.25\ \text{J}) = 12.79\ \text{J}$$
> $$\frac{1}{2}I_O\omega_2^2 = 12.794\ \text{J} \implies \omega_2 = \sqrt{\frac{2(12.794\ \text{J})}{4.800\ \text{kg}\cdot\text{m}^2}} = 2.309\ \text{rad/s}$$
>
> **Step 3. Part (b) Vertical pin reaction $O_y$ at Position 2:**
> At the bottom of the swing, the spring pulls upward at $G$ with $F_{s2} = k s_2 = (250\ \text{N/m})(0.700\ \text{m}) = 175.0\ \text{N}$, and $a_{Gn} = r_G\omega_2^2$ points upward toward $O$. Assuming $O_y$ upward:
> $$\sum F_n = m r_G\omega_2^2 \implies O_y + F_{s2} - mg = m r_G\omega_2^2$$
> $$O_y = (10\ \text{kg})(9.81\ \text{m/s}^2) - 175.0\ \text{N} + (10\ \text{kg})(0.60\ \text{m})(2.3089\ \text{rad/s})^2$$
> $$O_y = 98.10\ \text{N} - 175.0\ \text{N} + 31.99\ \text{N} = -44.92\ \text{N}$$
> The negative sign shows that the pin actually pulls **downward** on the rod with $44.9\ \text{N}$, because the stretched spring's upward pull exceeds the combined weight and centripetal demand.
>
> > [!success] Answer
> > (a) $\omega_2 = 2.31\ \text{rad/s}$; (b) $O_y = 44.9\ \text{N}$ downward.

> [!example] Worked Example 11. Rolling disk coupled to a massive pulley and hanging block (Hibbeler Sec. 18.5)
> A uniform solid disk $A$ ($m_A = 20\ \text{kg}$, $R_A = 0.30\ \text{m}$) rolls without slipping on a horizontal floor. A light inextensible cord attached to its axle $G_A$ runs horizontally over a uniform solid-disk pulley $B$ ($m_B = 8\ \text{kg}$, $R_B = 0.15\ \text{m}$) to a hanging block $C$ ($m_C = 12\ \text{kg}$). The system starts from rest. Find the speed $v$ of block $C$ after it drops $h = 1.5\ \text{m}$.
>
> **Basis:** Pure rolling on disk $A$ ($U_f = 0$), no cord slip on pulley $B$, frictionless bearings; $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Kinematic coupling in terms of common cord speed $v$:**
> $$v_{GA} = v_C = v, \qquad \omega_A = \frac{v}{R_A}, \qquad \omega_B = \frac{v}{R_B}$$
>
> **Step 2. Total system kinetic energy ($T_2$):**
> Using $I_G = \frac{1}{2}m R^2$ for both solid disks $A$ and $B$:
> $$T_A = \frac{1}{2}m_A v^2 + \frac{1}{2}\left(\frac{1}{2}m_A R_A^2\right)\left(\frac{v}{R_A}\right)^2 = \frac{3}{4}m_A v^2$$
> $$T_B = \frac{1}{2}\left(\frac{1}{2}m_B R_B^2\right)\left(\frac{v}{R_B}\right)^2 = \frac{1}{4}m_B v^2$$
> $$T_C = \frac{1}{2}m_C v^2$$
> $$T_2 = \frac{1}{2}\left(1.5\,m_A + 0.5\,m_B + m_C\right)v^2 = \frac{1}{2}\left[1.5(20) + 0.5(8) + 12\right]v^2 = \frac{1}{2}(46.0\ \text{kg})v^2$$
> Notice that both radii $R_A$ and $R_B$ cancel identically.
>
> **Step 3. Work-energy balance ($T_1 + \sum U_{1\to 2} = T_2$):**
> Only block $C$'s weight does net work ($m_A$ moves horizontally, $m_B$ has fixed center, static friction at disk $A$ does zero work, internal cord tensions cancel):
> $$U_{1\to 2} = m_C g h = (12\ \text{kg})(9.81\ \text{m/s}^2)(1.5\ \text{m}) = 176.58\ \text{J}$$
> $$\frac{1}{2}(46.0\ \text{kg})v^2 = 176.58\ \text{J} \implies v = \sqrt{\frac{2(176.58\ \text{J})}{46.0\ \text{kg}}} = 2.771\ \text{m/s}$$
>
> > [!success] Answer
> > $v = 2.77\ \text{m/s}$ (with $115.2\ \text{J}$ in disk $A$, $15.4\ \text{J}$ in pulley $B$, and $46.1\ \text{J}$ in block $C$).

---

## 5. Planar impulse, angular momentum, and eccentric rigid-body impact

### 5.1 Linear and angular impulse-momentum of a rigid body

Integrating the planar equations of motion ($\sum\mathbf{F} = m\mathbf{a}_G$ and $\sum M_G = I_G\alpha$) over a finite time interval $t_1$ to $t_2$ extends the particle impulse-momentum principles of [[Kinetics, work-energy & momentum]] directly to rigid bodies *(Capote & Mandawe pp. 370–371; Hibbeler Sec. 19.1–19.2; Meriam & Kraige Sec. 6/8)*:

$$m\mathbf{v}_{G1} + \sum \int_{t_1}^{t_2} \mathbf{F}\,dt = m\mathbf{v}_{G2}$$

$$I_G\omega_1 + \sum \int_{t_1}^{t_2} M_G\,dt = I_G\omega_2$$

For a rigid body rotating about a **fixed axis $O$**, summing angular momentum about $O$ gives $H_O = I_G\omega + m v_G r_G = I_O\omega$, so the angular impulse-momentum equation eliminates unknown pin impulses immediately:

$$I_O\omega_1 + \sum \int_{t_1}^{t_2} M_O\,dt = I_O\omega_2$$

For **general plane motion**, the angular momentum about any arbitrary fixed point $P$ is $H_P = I_G\omega + m v_G d$ (where $d$ is the perpendicular moment arm from $P$ to the line of $\mathbf{v}_G$).

> [!tip] Quick fact
> When two coaxial disks engage through an internal friction clutch, the friction torque $M_f$ is internal to the two-disk system, so **total angular momentum is strictly conserved** ($I_A\omega_{A1} + I_B\omega_{B1} = (I_A + I_B)\omega_f$). Kinetic energy is **not** conserved: the lost kinetic energy dissipates as heat across the slipping clutch faces. *(Hibbeler Sec. 19.3)*

![[dyn-3-05-angular-impulse-eccentric-impact.webp|480]]
*Left: coaxial friction clutch engagement conserving angular momentum while dissipating $60\%$ of initial kinetic energy (Example 12). Right: eccentric impact of a sphere striking a pivoted slender rod; angular momentum $H_O$ is conserved about pin $O$ (Example 13). Basis: Hibbeler Sec. 19.3–19.4.*

> [!example] Worked Example 12. Coaxial disk clutch engagement: final speed, lockup time, and heat loss (Hibbeler Sec. 19.3)
> A flywheel disk $A$ ($I_A = 0.40\ \text{kg}\cdot\text{m}^2$) spinning at $1{,}200\ \text{rpm}$ is lowered onto a coaxial stationary disk $B$ ($I_B = 0.60\ \text{kg}\cdot\text{m}^2$) on a frictionless vertical shaft. While slipping, the clutch faces transmit a constant friction torque $M_f = 15\ \text{N}\cdot\text{m}$. Determine (a) the common final angular speed $\omega_f$ in $\text{rad/s}$ and $\text{rpm}$, (b) the time $t$ required for slipping to end, and (c) the kinetic energy lost to friction heat.
>
> **Basis:** No external shaft torque ($\sum M_z = 0$ on combined $A + B$ system); constant internal friction torque $M_f$ during slip.
>
> **Step 1. Part (a) Conservation of system angular momentum:**
> $$\omega_{A1} = \frac{2\pi(1{,}200\ \text{rev/min})}{60\ \text{s/min}} = 125.66\ \text{rad/s}$$
> $$I_A\omega_{A1} + I_B(0) = (I_A + I_B)\omega_f$$
> $$\omega_f = \frac{(0.40\ \text{kg}\cdot\text{m}^2)(125.664\ \text{rad/s})}{0.40\ \text{kg}\cdot\text{m}^2 + 0.60\ \text{kg}\cdot\text{m}^2} = 50.27\ \text{rad/s}$$
> $$N_f = \frac{50.265\ \text{rad/s} \times 60}{2\pi} = 480.0\ \text{rpm}$$
>
> **Step 2. Part (b) Slipping duration $t$ (angular impulse on disk $B$ alone):**
> $$I_B\omega_{B1} + M_f t = I_B\omega_f \implies 0 + (15\ \text{N}\cdot\text{m})\,t = (0.60\ \text{kg}\cdot\text{m}^2)(50.265\ \text{rad/s})$$
> $$t = \frac{30.159\ \text{N}\cdot\text{m}\cdot\text{s}}{15\ \text{N}\cdot\text{m}} = 2.011\ \text{s}$$
>
> **Step 3. Part (c) Kinetic energy lost to clutch heating:**
> $$T_1 = \frac{1}{2}I_A\omega_{A1}^2 = \frac{1}{2}(0.40\ \text{kg}\cdot\text{m}^2)(125.664\ \text{rad/s})^2 = 3{,}158.3\ \text{J}$$
> $$T_2 = \frac{1}{2}(I_A + I_B)\omega_f^2 = \frac{1}{2}(1.00\ \text{kg}\cdot\text{m}^2)(50.265\ \text{rad/s})^2 = 1{,}263.3\ \text{J}$$
> $$\Delta T_{\text{loss}} = T_1 - T_2 = 3{,}158.3\ \text{J} - 1{,}263.3\ \text{J} = 1{,}895.0\ \text{J}\quad (60.0\%\ \text{of}\ T_1)$$
>
> > [!success] Answer
> > (a) $\omega_f = 50.3\ \text{rad/s}$ ($480\ \text{rpm}$); (b) $t = 2.01\ \text{s}$; (c) $\Delta T_{\text{loss}} = 1.90\ \text{kJ}$ ($60\%$ dissipated as heat).

### 5.2 Eccentric impact on rigid bodies

An **eccentric impact** occurs when the line of impact does not pass through the mass centers of both colliding bodies (for example, a projectile striking a hanging rod below its pivot $O$). Two rules govern every eccentric impact problem *(Hibbeler Sec. 19.4; Meriam & Kraige Sec. 6/8)*:

1. **Conserve angular momentum about the fixed pivot $O$ (not linear momentum!):** Because the pin exerts an unknown impulsive reaction $\int O_x\,dt$ during collision (unless impact hits the center of percussion $q$), linear momentum of the projectile-plus-rod system is **not** conserved. However, the pin impulse has zero moment arm about $O$, so **angular momentum about $O$ is strictly conserved**:
   $$\sum H_{O1} = \sum H_{O2}$$
2. **Apply the coefficient of restitution $e$ strictly to the velocities of the contact points $C$** along the normal line of impact (never to mass centers $G$ directly):
   $$e = \frac{(v_{C,\text{rod}})_2 - (v_{C,\text{proj}})_2}{(v_{C,\text{proj}})_1 - (v_{C,\text{rod}})_1}$$
   where $(v_{C,\text{rod}})_2 = d\,\omega_2$ for impact at distance $d$ from pivot $O$.

> [!example] Worked Example 13. Eccentric impact on a pivoted slender rod plus post-impact swing (Hibbeler Sec. 19.4)
> A uniform slender rod ($m_r = 4\ \text{kg}$, $L = 1.0\ \text{m}$) hangs vertically at rest from a frictionless top pin $O$. A steel sphere ($m_s = 0.5\ \text{kg}$) moving horizontally at $v_{s1} = 12\ \text{m/s}$ strikes the rod at distance $d = 0.80\ \text{m}$ below $O$. (a) If the coefficient of restitution is $e = 0.6$, find the rod's angular velocity $\omega_2$ immediately after impact, the sphere's rebound velocity $v_{s2}$, and the maximum swing angle $\theta_{\max}$ of the rod. (b) Compare $\omega_2$ with a perfectly plastic impact ($e = 0$).
>
> **Basis:** Non-impulsive gravity neglected during the brief collision; $I_O = \frac{1}{3}m_r L^2$; conservation of mechanical energy applies *after* impact separates the bodies; $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Moment of inertia and conservation of $H_O$:**
> $$I_O = \frac{1}{3}(4\ \text{kg})(1.0\ \text{m})^2 = 1.3333\ \text{kg}\cdot\text{m}^2$$
> Taking CCW about $O$ as positive (rightward strike creates CCW rotation):
> $$m_s v_{s1} d = I_O\omega_2 + m_s v_{s2} d$$
>
> **Step 2. Restitution at contact point $C$ ($v_{C2} = d\omega_2$, $v_{C1} = 0$):**
> $$e = \frac{d\omega_2 - v_{s2}}{v_{s1} - 0} \implies v_{s2} = d\omega_2 - e v_{s1}$$
> Substituting $v_{s2}$ into the $H_O$ equation:
> $$m_s v_{s1} d = I_O\omega_2 + m_s d(d\omega_2 - e v_{s1}) \implies \omega_2 = \frac{m_s v_{s1} d(1 + e)}{I_O + m_s d^2}$$
>
> **Step 3. Part (a) Numerical evaluation for $e = 0.6$:**
> $$\omega_2 = \frac{(0.5\ \text{kg})(12\ \text{m/s})(0.80\ \text{m})(1 + 0.6)}{1.3333\ \text{kg}\cdot\text{m}^2 + (0.5\ \text{kg})(0.80\ \text{m})^2} = \frac{7.680\ \text{kg}\cdot\text{m}^2\text{/s}}{1.6533\ \text{kg}\cdot\text{m}^2} = 4.645\ \text{rad/s}\quad (\text{CCW})$$
> $$v_{s2} = (0.80\ \text{m})(4.6452\ \text{rad/s}) - (0.6)(12\ \text{m/s}) = 3.716 - 7.200 = -3.484\ \text{m/s}\quad (\text{rebounds left})$$
>
> **Step 4. Maximum swing angle $\theta_{\max}$ of the rod (post-impact energy conservation):**
> As the rod swings from $\theta = 0$ to $\theta_{\max}$, its mass center $G$ rises by $\Delta h_G = \frac{L}{2}(1 - \cos\theta_{\max})$:
> $$\frac{1}{2}I_O\omega_2^2 = m_r g\left(\frac{L}{2}\right)(1 - \cos\theta_{\max})$$
> $$1 - \cos\theta_{\max} = \frac{\frac{1}{2}(1.3333\ \text{kg}\cdot\text{m}^2)(4.6452\ \text{rad/s})^2}{(4\ \text{kg})(9.81\ \text{m/s}^2)(0.50\ \text{m})} = \frac{14.385\ \text{J}}{19.620\ \text{J}} = 0.7332$$
> $$\cos\theta_{\max} = 0.2668 \implies \theta_{\max} = 74.5^\circ$$
>
> **Step 5. Part (b) Comparison with plastic impact ($e = 0$):**
> $$\omega_{2,\text{plastic}} = \frac{(0.5)(12)(0.80)(1 + 0)}{1.6533} = 2.903\ \text{rad/s}$$
>
> > [!success] Answer
> > (a) $\omega_2 = 4.65\ \text{rad/s}$ CCW, $v_{s2} = 3.48\ \text{m/s}$ to the left, $\theta_{\max} = 74.5^\circ$; (b) Plastic impact gives $\omega_2 = 2.90\ \text{rad/s}$ (smaller because the sphere does not rebound).

---

## 6. Three-dimensional rigid-body kinematics and kinetics

### 6.1 Three-dimensional rigid-body kinematics and compound angular acceleration

In planar motion, the angular velocity vector $\boldsymbol{\omega} = \omega\mathbf{k}$ always points along the fixed $z$-axis, so $\boldsymbol{\alpha} = \dot{\omega}\mathbf{k}$ changes only its magnitude. In **three-dimensional motion**, a rigid body can spin about an axis that is itself rotating in space (for example, a bevel gear, a propeller on a turning airplane, or a disk mounted on a rotating turntable).

While large **finite** 3D rotations do not commute (rotating $90^\circ$ about $x$ then $90^\circ$ about $y$ lands in a different orientation than $y$ then $x$), **infinitesimal** rotations $d\boldsymbol{\theta}$ and angular velocities $\boldsymbol{\omega}$ add strictly as free vectors *(Hibbeler Sec. 20.1; Meriam & Kraige Sec. 7/2)*:

$$\boldsymbol{\omega} = \boldsymbol{\omega}_1 + \boldsymbol{\omega}_2$$

To find the **total angular acceleration** $\boldsymbol{\alpha} = \frac{d\boldsymbol{\omega}}{dt}$ when $\boldsymbol{\omega}$ is expressed in a moving $x$-$y$-$z$ reference frame rotating at angular velocity $\boldsymbol{\Omega}$, apply the transport theorem *(Hibbeler Sec. 20.2; Meriam & Kraige Sec. 7/3)*:

$$\boldsymbol{\alpha} = \dot{\boldsymbol{\omega}} = (\dot{\boldsymbol{\omega}})_{xyz} + \boldsymbol{\Omega} \times \boldsymbol{\omega}$$

> [!important] Constant spin speed can still have large angular acceleration
> Even when both the spin rate $\omega_s$ and the frame rotation rate $\Omega$ are constant in magnitude ($(\dot{\boldsymbol{\omega}})_{xyz} = \mathbf{0}$), the body still experiences a nonzero angular acceleration $\boldsymbol{\alpha} = \boldsymbol{\Omega} \times \boldsymbol{\omega}_s$ because the **direction** of the spin axis is rotating in space. *(Hibbeler Sec. 20.2)*

Once $\boldsymbol{\omega}$ and $\boldsymbol{\alpha}$ are known, the velocity and acceleration of any point $B$ relative to point $A$ on the same 3D rigid body follow directly from the vector cross products *(Hibbeler Sec. 20.3)*:

$$\mathbf{v}_B = \mathbf{v}_A + \boldsymbol{\omega} \times \mathbf{r}_{B/A}$$

$$\mathbf{a}_B = \mathbf{a}_A + \boldsymbol{\alpha} \times \mathbf{r}_{B/A} + \boldsymbol{\omega} \times (\boldsymbol{\omega} \times \mathbf{r}_{B/A})$$

Note that in 3D, $\boldsymbol{\omega} \times (\boldsymbol{\omega} \times \mathbf{r}_{B/A})$ does **not** simplify to $-\omega^2\mathbf{r}_{B/A}$ unless $\boldsymbol{\omega}$ is strictly perpendicular to $\mathbf{r}_{B/A}$; always compute the double cross product explicitly. If point $B$ also moves *relative* to the rotating frame, add $(\mathbf{v}_{B/A})_{xyz}$ to $\mathbf{v}_B$ and add $2\boldsymbol{\Omega}\times(\mathbf{v}_{B/A})_{xyz} + (\mathbf{a}_{B/A})_{xyz}$ to $\mathbf{a}_B$, identical in form to Section 1.3 *(Hibbeler Sec. 20.4)*.

![[dyn-3-06-3d-kinematics-gyroscope.webp|480]]
*Left: spinning disk on a rotating vertical shaft showing compound $\boldsymbol{\omega}$, $\boldsymbol{\alpha} = \boldsymbol{\Omega}\times\boldsymbol{\omega}_s$, and rim kinematics at top point $P$ (Example 14). Right: marine turbine rotor in a steady port turn showing $\mathbf{H}_s$, $\boldsymbol{\Omega}_p$, and vertical gyroscopic bearing reactions (Example 15). Basis: Hibbeler Sec. 20.2–20.3, 21.5.*

> [!example] Worked Example 14. 3D kinematics of a spinning disk on a rotating shaft (Hibbeler Sec. 20.2–20.3)
> A vertical shaft rotates about the fixed $Z$-axis at constant $\boldsymbol{\Omega} = 3\mathbf{k}\ \text{rad/s}$. A horizontal arm of length $L = 0.40\ \text{m}$ extends along the $+y$ axis and carries a circular disk of radius $r = 0.15\ \text{m}$ spinning about the arm at constant $\boldsymbol{\omega}_s = 12\mathbf{j}\ \text{rad/s}$ relative to the arm. At the instant the arm aligns with $+y$, determine (a) the total angular velocity $\boldsymbol{\omega}$ and angular acceleration $\boldsymbol{\alpha}$ of the disk, and (b) the velocity $\mathbf{v}_P$ and acceleration $\mathbf{a}_P$ of the topmost point $P$ on the disk rim.
>
> **Basis:** Instantaneous fixed $x$-$y$-$z$ axes aligned with the arm ($+y$) and vertical shaft ($+z$); origin $O$ on the fixed shaft has $\mathbf{v}_O = \mathbf{0}$, $\mathbf{a}_O = \mathbf{0}$.
>
> **Step 1. Part (a) Total angular velocity ($\boldsymbol{\omega}$) and angular acceleration ($\boldsymbol{\alpha}$):**
> $$\boldsymbol{\omega} = \boldsymbol{\Omega} + \boldsymbol{\omega}_s = (12\mathbf{j} + 3\mathbf{k})\ \text{rad/s}$$
> $$|\boldsymbol{\omega}| = \sqrt{12^2 + 3^2} = 12.37\ \text{rad/s}$$
> Because $\Omega$ and $\omega_s$ are constant in magnitude, $(\dot{\boldsymbol{\omega}})_{xyz} = \mathbf{0}$ and $\boldsymbol{\Omega} \times \boldsymbol{\Omega} = \mathbf{0}$:
> $$\boldsymbol{\alpha} = \boldsymbol{\Omega} \times \boldsymbol{\omega}_s = (3\mathbf{k}\ \text{rad/s}) \times (12\mathbf{j}\ \text{rad/s}) = -36.0\mathbf{i}\ \text{rad/s}^2$$
>
> **Step 2. Part (b) Position and velocity of top point $P$:**
> $$\mathbf{r}_P = (0.40\mathbf{j} + 0.15\mathbf{k})\ \text{m}$$
> $$\mathbf{v}_P = \boldsymbol{\omega} \times \mathbf{r}_P = (12\mathbf{j} + 3\mathbf{k}) \times (0.40\mathbf{j} + 0.15\mathbf{k})$$
> $$\mathbf{v}_P = 12(0.15)(\mathbf{j}\times\mathbf{k}) + 3(0.40)(\mathbf{k}\times\mathbf{j}) = 1.80\mathbf{i} - 1.20\mathbf{i} = 0.600\mathbf{i}\ \text{m/s}$$
>
> **Step 3. Acceleration of point $P$:**
> $$\boldsymbol{\alpha} \times \mathbf{r}_P = (-36\mathbf{i}) \times (0.40\mathbf{j} + 0.15\mathbf{k}) = -14.4\mathbf{k} + 5.4\mathbf{j}\ \text{m/s}^2$$
> $$\boldsymbol{\omega} \times (\boldsymbol{\omega} \times \mathbf{r}_P) = \boldsymbol{\omega} \times \mathbf{v}_P = (12\mathbf{j} + 3\mathbf{k}) \times (0.60\mathbf{i}) = -7.2\mathbf{k} + 1.8\mathbf{j}\ \text{m/s}^2$$
> $$\mathbf{a}_P = (5.4 + 1.8)\mathbf{j} + (-14.4 - 7.2)\mathbf{k} = (7.20\mathbf{j} - 21.6\mathbf{k})\ \text{m/s}^2$$
> $$a_P = \sqrt{(7.20)^2 + (-21.6)^2} = 22.77\ \text{m/s}^2$$
>
> > [!success] Answer
> > (a) $\boldsymbol{\omega} = 12\mathbf{j} + 3\mathbf{k}\ \text{rad/s}$, $\boldsymbol{\alpha} = -36\mathbf{i}\ \text{rad/s}^2$; (b) $\mathbf{v}_P = 0.60\mathbf{i}\ \text{m/s}$, $\mathbf{a}_P = 7.20\mathbf{j} - 21.6\mathbf{k}\ \text{m/s}^2$ ($22.8\ \text{m/s}^2$).

### 6.2 3D inertia tensor, Euler's equations of motion, and dynamic unbalance

In 3D kinetics, angular momentum $\mathbf{H}_G$ is generally **not parallel** to $\boldsymbol{\omega}$ unless the body rotates about one of its **principal axes of inertia** (where all products of inertia vanish). Extending the area product of inertia from [[Centroids, Center of Gravity, and Moments of Inertia]] to 3D mass elements gives the **mass inertia tensor** *(Hibbeler Sec. 21.1–21.2; Meriam & Kraige Sec. 7/7)*:

$$I_{xx} = \int (y^2 + z^2)\,dm, \qquad I_{xy} = \int xy\,dm, \qquad I_{xz} = \int xz\,dm, \qquad I_{yz} = \int yz\,dm$$

In matrix form (using Hibbeler's negative off-diagonal sign convention for the inertia tensor)[^inertia-sign],

$$\begin{bmatrix} H_x \\ H_y \\ H_z \end{bmatrix} = \begin{bmatrix} I_{xx} & -I_{xy} & -I_{xz} \\ -I_{xy} & I_{yy} & -I_{yz} \\ -I_{xz} & -I_{yz} & I_{zz} \end{bmatrix} \begin{bmatrix} \omega_x \\ \omega_y \\ \omega_z \end{bmatrix}$$

Applying $\sum \mathbf{M}_G = \dot{\mathbf{H}}_G = (\dot{\mathbf{H}}_G)_{xyz} + \boldsymbol{\Omega}\times\mathbf{H}_G$ along body-fixed **principal axes** ($I_{xy} = I_{yz} = I_{xz} = 0$, $\boldsymbol{\Omega} = \boldsymbol{\omega}$) yields **Euler's Equations of Motion** *(Hibbeler Sec. 21.3; Meriam & Kraige Sec. 7/9)*:

$$\sum M_x = I_x \dot{\omega}_x - (I_y - I_z)\omega_y\omega_z$$
$$\sum M_y = I_y \dot{\omega}_y - (I_z - I_x)\omega_z\omega_x$$
$$\sum M_z = I_z \dot{\omega}_z - (I_x - I_y)\omega_x\omega_y$$

For a rotor spinning at constant speed $\omega$ about a fixed $z$-axis ($\boldsymbol{\omega} = \omega\mathbf{k}$, $\dot{\boldsymbol{\omega}} = \mathbf{0}$) whose mass distribution is **not symmetric** about the $z$-axis ($I_{xz} \ne 0$ or $I_{yz} \ne 0$), $\mathbf{H}_G = -I_{xz}\omega\mathbf{i} - I_{yz}\omega\mathbf{j} + I_{zz}\omega\mathbf{k}$ rotates with the shaft, requiring a continuous **dynamic bearing couple** $\sum\mathbf{M}_G = \boldsymbol{\omega} \times \mathbf{H}_G$:

$$\sum M_x = I_{yz}\omega^2, \qquad \sum M_y = -I_{xz}\omega^2, \qquad \sum M_z = 0$$

> [!tip] Quick fact
> **Static balance** requires only that the mass center $G$ lie on the spin axis ($x_G = y_G = 0$). **Dynamic balance** requires both $G$ on the spin axis AND zero products of inertia ($I_{xz} = I_{yz} = 0$) so that rotating bearing couples vanish at high speed. *(Hibbeler Sec. 21.3; Meriam & Kraige Sec. 7/9)*

### 6.3 Steady gyroscopic precession

When an axisymmetric rotor (flywheel, turbine, or ship gyroscope) spins rapidly about its symmetry axis $z$ at spin rate $\omega_s$ (spin angular momentum $\mathbf{H}_s = I_s\boldsymbol{\omega}_s$) while its spin axis precesses steadily at angular velocity $\boldsymbol{\Omega}_p$, the tip of $\mathbf{H}_s$ traces a circle. By $\sum \mathbf{M}_G = \dot{\mathbf{H}}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s$, maintaining steady orthogonal precession ($\boldsymbol{\Omega}_p \perp \boldsymbol{\omega}_s$) requires an applied **gyroscopic moment** *(Hibbeler Sec. 21.4–21.5; Meriam & Kraige Sec. 7/10)*:

$$\mathbf{M}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s = I_s\omega_s(\boldsymbol{\Omega}_p \times \hat{\mathbf{u}}_s), \qquad M_G = I_s \omega_s \Omega_p$$

For general steady precession at nutation angle $\theta$ between the vertical precession axis and the spin axis (with transverse centroidal inertia $I_t$ perpendicular to the spin axis):

$$M_G = \Omega_p\sin\theta\left[I_s\omega_s + (I_s - I_t)\Omega_p\cos\theta\right]$$

When $\theta = 90^\circ$ ($\cos\theta = 0$, $\sin\theta = 1$), this exact relation reduces cleanly to $M_G = I_s\omega_s\Omega_p$. By Newton's Third Law, the **gyroscopic reaction couple exerted by the rotor on its bearings/hull** is $-\mathbf{M}_G$, opposite to the moment required to precess the rotor.

> [!example] Worked Example 15. Gyroscopic bearing loads on a marine turbine rotor (Hibbeler Sec. 21.5; Meriam & Kraige Sec. 7/10)
> A marine steam turbine rotor has mass $m = 1{,}800\ \text{kg}$, axial radius of gyration $k_s = 0.35\ \text{m}$, and spins at $3{,}600\ \text{rpm}$ with its angular momentum vector $\mathbf{H}_s$ directed forward toward the bow ($+x$). The ship executes a steady level turn to port (left, so $\boldsymbol{\Omega}_p$ points vertically upward along $+z$) at speed $v = 12\ \text{m/s}$ on a turn radius $R = 400\ \text{m}$. The rotor is supported by aft bearing $A$ and forward bearing $B$ spaced $d = 1.60\ \text{m}$ apart symmetrically about $G$. Determine (a) the gyroscopic moment $M_G$ and (b) the total vertical reaction force at each bearing.
>
> **Basis:** Steady orthogonal precession ($\theta = 90^\circ$); right-handed ship frame $+x$ forward (bow), $+y$ port (left), $+z$ upward; $g = 9.81\ \text{m/s}^2$.
>
> **Step 1. Rotor inertia, spin rate, and precession rate:**
> $$I_s = m k_s^2 = (1{,}800\ \text{kg})(0.35\ \text{m})^2 = 220.5\ \text{kg}\cdot\text{m}^2$$
> $$\omega_s = \frac{2\pi(3{,}600\ \text{rev/min})}{60\ \text{s/min}} = 376.99\ \text{rad/s}$$
> $$\Omega_p = \frac{v}{R} = \frac{12\ \text{m/s}}{400\ \text{m}} = 0.0300\ \text{rad/s}$$
>
> **Step 2. Part (a) Gyroscopic moment on the rotor ($\mathbf{M}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s$):**
> $$\mathbf{M}_G = (0.0300\mathbf{k}\ \text{rad/s}) \times (220.5 \times 376.99\mathbf{i}\ \text{kg}\cdot\text{m}^2\text{/s}) = +2{,}493.8\mathbf{j}\ \text{N}\cdot\text{m} = 2.494\mathbf{j}\ \text{kN}\cdot\text{m}$$
> By the right-hand rule (thumb along $+y$ to port), a $+y$ moment pitches the bow **downward**, so bearing $A$ (aft) pushes **upward** ($+F_g$) and bearing $B$ (forward) pushes **downward** ($-F_g$) on the rotor.
>
> **Step 3. Part (b) Dynamic plus static vertical bearing forces on the rotor:**
> $$F_g = \frac{M_G}{d} = \frac{2{,}493.8\ \text{N}\cdot\text{m}}{1.60\ \text{m}} = 1{,}558.6\ \text{N}$$
> $$\frac{W}{2} = \frac{mg}{2} = \frac{(1{,}800\ \text{kg})(9.81\ \text{m/s}^2)}{2} = 8{,}829.0\ \text{N}\quad (\text{upward at each bearing})$$
> $$A_z = \frac{W}{2} + F_g = 8{,}829.0\ \text{N} + 1{,}558.6\ \text{N} = 10{,}388\ \text{N}\quad (\text{10.39 kN upward})$$
> $$B_z = \frac{W}{2} - F_g = 8{,}829.0\ \text{N} - 1{,}558.6\ \text{N} = 7{,}270\ \text{N}\quad (\text{7.27 kN upward})$$
>
> > [!success] Answer
> > (a) $M_G = 2.49\ \text{kN}\cdot\text{m}$ along $+y$ (pitching bow down on rotor); (b) $A_z = 10.39\ \text{kN}$ upward (aft), $B_z = 7.27\ \text{kN}$ upward (forward).

> [!example] Worked Example 16. Dynamic bearing reactions on a skewed rotating rod (Hibbeler Sec. 21.3)
> A uniform slender rod ($m = 4\ \text{kg}$, $L = 0.80\ \text{m}$) is welded at its midpoint $G$ to a vertical shaft ($z$-axis) at a fixed skew angle $\beta = 30^\circ$ in the $x$-$z$ plane. The shaft rotates at constant angular velocity $\omega = 15\ \text{rad/s}$ and is supported by bearings $A$ and $B$ spaced $d = 0.60\ \text{m}$ symmetrically about $G$. Determine the dynamic bearing couple $M_y$ and the rotating horizontal dynamic force $R_{\text{dyn}}$ at each bearing.
>
> **Basis:** Statically balanced ($G$ lies on the $z$-axis), so static horizontal reactions are zero; coordinates $x, y, z$ rotate with the shaft so the rod remains in the $x$-$z$ plane ($y = 0 \implies I_{yz} = 0$).
>
> **Step 1. Product of inertia $I_{xz}$:**
> Parameterize position along the rod by $s \in [-L/2, +L/2]$ with $x = s\sin\beta$, $z = s\cos\beta$, and $dm = (m/L)\,ds$:
> $$I_{xz} = \int_{-L/2}^{L/2} (s\sin\beta)(s\cos\beta)\frac{m}{L}\,ds = \frac{1}{12}m L^2\sin\beta\cos\beta$$
> With the upper half in the $+x, +z$ quadrant ($I_{xz} > 0$) or leaning into $-x, +z$ ($I_{xz} < 0$), taking the rod leaning into $-x, +z$ gives $I_{xz} = -\frac{1}{12}m L^2\sin\beta\cos\beta$:
> $$|I_{xz}| = \frac{1}{12}(4\ \text{kg})(0.80\ \text{m})^2\sin 30^\circ\cos 30^\circ = (0.21333\ \text{kg}\cdot\text{m}^2)(0.5000)(0.86603) = 0.09238\ \text{kg}\cdot\text{m}^2$$
>
> **Step 2. Dynamic couple ($M_y$) and bearing force ($R_{\text{dyn}}$):**
> $$|M_y| = |I_{xz}|\omega^2 = (0.09238\ \text{kg}\cdot\text{m}^2)(15\ \text{rad/s})^2 = 20.78\ \text{N}\cdot\text{m}$$
> $$R_{\text{dyn}} = \frac{|M_y|}{d} = \frac{20.785\ \text{N}\cdot\text{m}}{0.60\ \text{m}} = 34.64\ \text{N}$$
> These two equal and opposite $34.6\ \text{N}$ horizontal forces rotate continuously with the shaft in the $x$-$z$ plane. They tend to align the rod perpendicular to the spin axis.
>
> > [!success] Answer
> > Dynamic couple $|M_y| = 20.8\ \text{N}\cdot\text{m}$; rotating dynamic bearing force $R_{\text{dyn}} = 34.6\ \text{N}$ at each bearing.

---

## 7. Self-checks

> [!question]- 1. A solid sphere ($k_G^2/r^2 = 2/5$) and a solid cylinder ($k_G^2/r^2 = 1/2$) roll without slipping down the same incline from rest. What is the ratio $a_{\text{sphere}} / a_{\text{cylinder}}$, and does it depend on their masses or radii?
> > [!success]- Answer
> > $a_G = \frac{g\sin\theta}{1 + k_G^2/r^2}$, so $a_{\text{sphere}} = \frac{5}{7}g\sin\theta$ and $a_{\text{cylinder}} = \frac{2}{3}g\sin\theta$. Their ratio is $\frac{5/7}{2/3} = \frac{15}{14} \approx 1.071$. Mass and radius cancel completely, so the solid sphere always finishes first regardless of size or weight.

> [!question]- 2. On a wheel rolling to the right without slipping at constant angular velocity $\omega$, the bottom contact point $C$ is the Instantaneous Center ($\mathbf{v}_C = \mathbf{0}$). Is the acceleration $\mathbf{a}_C$ also zero?
> > [!success]- Answer
> > No. From $\mathbf{a}_C = \mathbf{a}_G + \boldsymbol{\alpha}\times\mathbf{r}_{C/G} - \omega^2\mathbf{r}_{C/G}$ with $\mathbf{a}_G = \mathbf{0}$ and $\alpha = 0$, the contact point has upward centripetal acceleration $a_C = R\omega^2$ directed toward the wheel center $G$. The IC applies to velocity only.

> [!question]- 3. A uniform slender bar of length $L = 1.5\ \text{m}$ is hinged at one end $O$. At what distance $q$ from $O$ should a transverse blow strike so that the hinge experiences zero impulsive shear reaction?
> > [!success]- Answer
> > At the center of percussion: $q = \frac{I_O}{m r_G} = \frac{\frac{1}{3}mL^2}{m(L/2)} = \frac{2}{3}L = \frac{2}{3}(1.5\ \text{m}) = 1.00\ \text{m}$ from $O$.

> [!question]- 4. A spool rests on a rough floor and is pulled horizontally to the right by a cord wound around the bottom of its inner hub (radius $r < R$). Does it roll right or left, and which way does static friction point?
> > [!success]- Answer
> > Taking moments about the bottom contact point $C$ (IC), the rightward pull acts at height $R - r > 0$ above $C$ and creates a **clockwise** moment about $C$. The spool therefore rolls **to the right** (winding the cord onto the hub), and since $a_G = R\alpha = P R(R - r)/I_C < P/m$, static friction acts **to the left** to satisfy $P - f = m a_G$.

> [!question]- 5. A flywheel with $I = 50\ \text{kg}\cdot\text{m}^2$ operates at mean speed $600\ \text{rpm}$ with a speed fluctuation coefficient $C_s = 0.04$. How much energy $\Delta E$ does it deliver between its maximum and minimum speeds?
> > [!success]- Answer
> > $\omega_{\text{avg}} = \frac{2\pi(600)}{60} = 62.83\ \text{rad/s}$. Then $\Delta E = I\omega_{\text{avg}}^2 C_s = (50)(62.832)^2(0.04) = 7{,}896\ \text{J} = 7.90\ \text{kJ}$.

> [!question]- 6. A disk spins at constant $\omega_s = 20\ \text{rad/s}$ about a horizontal shaft that is simultaneously rotating in a horizontal plane at constant $\Omega = 5\ \text{rad/s}$ about a vertical axis. What is the magnitude of the disk's angular acceleration $\boldsymbol{\alpha}$?
> > [!success]- Answer
> > Even though both speeds are constant, the spin axis changes direction, so $\boldsymbol{\alpha} = \boldsymbol{\Omega} \times \boldsymbol{\omega}_s$. Because the two axes are perpendicular, $|\boldsymbol{\alpha}| = \Omega\omega_s = (5\ \text{rad/s})(20\ \text{rad/s}) = 100\ \text{rad/s}^2$.

> [!question]- 7. Why is linear momentum NOT conserved when a bullet strikes a hanging rod pivoted at its top pin $O$, whereas angular momentum about $O$ IS conserved?
> > [!success]- Answer
> > During impact, the fixed pin $O$ exerts an unknown external impulsive reaction $\int O_x\,dt$ on the rod that changes the system's linear momentum. Because that pin impulse passes directly through $O$, its moment arm about $O$ is zero, so angular momentum about $O$ stays conserved.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Choose the governing method before writing equations:

| What the problem asks | Fastest governing tool | Key relation |
|---|---|---|
| Velocity of a linkage or rolling wheel | Instantaneous Center (IC) | $v_P = \omega\,r_{P/\text{IC}}$ |
| Acceleration of a slider on a rotating arm | Rotating-frame kinematics | $\mathbf{a}_{\text{Cor}} = 2\boldsymbol{\Omega}\times\mathbf{v}_{\text{rel}}$ |
| Instantaneous $\alpha$, pin reactions, tipping, or slip check | Planar Equations of Motion (FBD + KD) | $\sum\mathbf{F} = m\mathbf{a}_G$, $\sum M_G = I_G\alpha$ (or $\sum M_O = I_O\alpha$) |
| Speed after a drop, spring stretch, or flywheel energy | Rigid-Body Work-Energy | $T = \frac{1}{2}mv_G^2 + \frac{1}{2}I_G\omega^2$; $\Delta E = I\omega_{\text{avg}}^2 C_s$ |
| Clutch engagement, braking time, or eccentric impact | Angular Impulse-Momentum + contact $e$ | $H_{O1} + \sum\int M_O\,dt = H_{O2}$ |
| Compound 3D spin or gyroscopic bearing load | 3D Transport Theorem / Gyroscope law | $\boldsymbol{\alpha} = \boldsymbol{\Omega}\times\boldsymbol{\omega}_s$; $M_G = I_s\omega_s\Omega_p$ |

### Pattern 1: Angular kinematics, shaft power, and flywheel energy
- **Spot it:** Givens include $\text{rpm}$ ($N$), torque ($T$), time ($t$), revolutions, or flywheel $I$ and $C_s$.
- **3-Minute Steps:**
  1. Convert every speed immediately: $\omega = \frac{2\pi N}{60}\ \text{rad/s}$.
  2. For uniform acceleration, select from $\omega_f = \omega_0 + \alpha t$, $\omega_f^2 = \omega_0^2 + 2\alpha\theta$, or $\theta = \frac{1}{2}(\omega_0 + \omega_f)t$.
  3. For shaft power use $P = T\omega$ (divide $\text{kW}$ by $0.746$ for $\text{hp}$); for flywheel energy use $\Delta E = \frac{1}{2}I(\omega_1^2 - \omega_2^2) = I\omega_{\text{avg}}^2 C_s$.
- **Traps & conventions:** Never plug $\text{rpm}$ directly into $\frac{1}{2}I\omega^2$ or $P = T\omega$; never drop the factor of $2\pi$ when converting radians to revolutions.
- **Sanity check:** $1{,}000\ \text{rpm} \approx 104.7\ \text{rad/s}$; a rim point at $10\ \text{rad/s}$ and $0.5\ \text{m}$ radius has $a_n = 50\ \text{m/s}^2$, usually much larger than $a_t$.

### Pattern 2: Fixed-axis rotation and massive hoist drums
- **Spot it:** A pivoted rod, compound pendulum, or hanging mass tied to a massive pulley/drum with given $I_O$ or $k_O$.
- **3-Minute Steps:**
  1. Compute $I_O = m k_O^2$ (or $I_O = I_G + m r_G^2$ via Parallel-Axis Theorem).
  2. For a drum-block hoist, write $\alpha = \frac{m_b g R - M_f}{I_O + m_b R^2}$ directly, then $a = R\alpha$ and $T = m_b(g - a)$.
  3. For pin reactions on a pivoted rod, solve $\sum M_O = I_O\alpha$ first, then plug $a_{Gt} = r_G\alpha$ and $a_{Gn} = r_G\omega^2$ into $\sum F_t$ and $\sum F_n$.
- **Traps & conventions:** Cable tension $T$ is always **less** than $m_b g$ for a descending mass; never use $I_G$ when summing moments about a non-centroidal pin $O$.
- **Sanity check:** For a uniform rod released from horizontal, $O_t = \frac{1}{4}mg$ at release and $O_n = 2.5\,mg$ at the bottom.

### Pattern 3: Rolling without slipping vs. slipping check
- **Spot it:** A wheel, cylinder, sphere, or spool rolling on a floor or incline with $\mu_s$ (and optionally $\mu_k$) given.
- **3-Minute Steps:**
  1. Assume pure rolling ($a_G = R\alpha$) and take $\sum M_C = I_C\alpha = (I_G + mR^2)\alpha$ about contact point $C$ (or use $a_G = \frac{g\sin\theta}{1 + k_G^2/r^2}$ on an incline).
  2. Solve $\sum F_x = m a_G$ for required static friction $f$ and $\sum F_y = 0$ for $N$.
  3. Test $|f| \le \mu_s N$. If violated, drop $a_G = R\alpha$, set $f = \mu_k N$, and re-solve $\sum F_x = m a_G$ and $\sum M_G = I_G\alpha$ independently.
- **Traps & conventions:** Never assume $f = \mu_s N$ before checking; never assume $a_G = R\alpha$ after slipping begins.
- **Sanity check:** On a $30^\circ$ incline, a solid cylinder needs $\mu_s \ge 0.193$ and a thin hoop needs $\mu_s \ge 0.289$ for pure rolling.

### Pattern 4: Rigid-body work-energy and coupled systems
- **Spot it:** Velocity or $\omega$ requested after a drop height $h$, rotation angle $\theta$, or spring stretch $s$ (no time given).
- **3-Minute Steps:**
  1. Express every body's $v_G$ and $\omega$ in terms of one reference speed $v$ (or $\omega$).
  2. Include **both** $\frac{1}{2}mv_G^2$ and $\frac{1}{2}I_G\omega^2$ for every rolling or general-plane-motion body (solid rolling disk totals $\frac{3}{4}mv^2$).
  3. Set $T_1 + V_1 + (U_{1\to 2})_{\text{nc}} = T_2 + V_2$; static rolling friction does zero work.
- **Traps & conventions:** Dropping $\frac{1}{2}I_G\omega^2$ on a rolling wheel overestimates final speed; measure spring stretch $s = l - l_0$ from the unstretched length rather than from Position 1.
- **Sanity check:** Energy of a rolling body must be strictly less than a frictionless sliding block of the same mass after the same vertical drop.

### Pattern 5: Clutch engagement and eccentric impact
- **Spot it:** Two coaxial disks coupling together, or a bullet/ball hitting a pivoted bar with restitution $e$.
- **3-Minute Steps:**
  1. For coaxial clutches: conserve $H_z$ ($I_A\omega_{A1} + I_B\omega_{B1} = (I_A + I_B)\omega_f$), then use $M_f t = I_B(\omega_f - \omega_{B1})$ on one disk for lockup time.
  2. For eccentric impact on a pivoted bar: conserve $H_O$ about the fixed pin ($m_s v_{s1} d = I_O\omega_2 + m_s v_{s2} d$).
  3. Pair with restitution at the **contact point** ($v_{s2} = d\omega_2 - e v_{s1}$) to obtain $\omega_2 = \frac{m_s v_{s1} d(1+e)}{I_O + m_s d^2}$.
- **Traps & conventions:** Never conserve linear momentum across a fixed pin; never conserve kinetic energy during an inelastic impact or clutch lockup (only apply energy conservation *after* impact during the post-impact swing).
- **Sanity check:** Plastic impact ($e = 0$) always gives a smaller post-impact $\omega_2$ than elastic impact ($e > 0$).

### Pattern 6: 3D compound rotation and steady gyroscopic precession
- **Spot it:** A rotor spinning about one axis while mounted on a turning vehicle, ship, airplane, or rotating turntable.
- **3-Minute Steps:**
  1. Write unit-vector spin $\boldsymbol{\omega}_s$ and precession $\boldsymbol{\Omega}_p$ in a right-handed frame.
  2. For 3D kinematics: $\boldsymbol{\omega} = \boldsymbol{\Omega} + \boldsymbol{\omega}_s$ and $\boldsymbol{\alpha} = \boldsymbol{\Omega} \times \boldsymbol{\omega}_s$ (for constant rates).
  3. For orthogonal gyroscopic loads: $I_s = m k_s^2$, $M_G = I_s\omega_s\Omega_p$, and bearing dynamic force $F_g = M_G / d$ (direction from $\mathbf{M}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s$ on the rotor).
- **Traps & conventions:** Remember that the couple exerted **by the rotor on the hull/bearings** is $-\mathbf{M}_G$, opposite to the couple exerted **by the bearings on the rotor** ($+\mathbf{M}_G$).
- **Sanity check:** Convert spin speed from $\text{rpm}$ to $\text{rad/s}$ and compute $\Omega_p = v/R$ in $\text{rad/s}$ before multiplying.

---

## Appendix A. Formula sheet

### Planar rigid-body kinematics

| Relation | Formula | Symbols & SI units |
|---|---|---|
| Constant-$\alpha$ rotation | $\omega_f = \omega_0 + \alpha t$, $\theta = \omega_0 t + \frac{1}{2}\alpha t^2$, $\omega_f^2 = \omega_0^2 + 2\alpha\theta$ | $\theta$ ($\text{rad}$), $\omega$ ($\text{rad/s}$), $\alpha$ ($\text{rad/s}^2$) |
| Speed conversion | $\omega = \frac{2\pi N}{60}$ | $N$ ($\text{rpm}$) |
| Fixed-axis point kinematics | $v = r\omega$, $a_t = r\alpha$, $a_n = r\omega^2 = v^2/r$ | $r$ ($\text{m}$), $v$ ($\text{m/s}$), $a$ ($\text{m/s}^2$) |
| Relative velocity (rigid body) | $\mathbf{v}_B = \mathbf{v}_A + \boldsymbol{\omega}\times\mathbf{r}_{B/A}$ | $\mathbf{r}_{B/A}$ ($\text{m}$) |
| Instantaneous Center (IC) | $v_P = \omega\,r_{P/\text{IC}}$ | $r_{P/\text{IC}}$ ($\text{m}$, velocity only) |
| Relative acceleration (rigid body) | $\mathbf{a}_B = \mathbf{a}_A + \boldsymbol{\alpha}\times\mathbf{r}_{B/A} - \omega^2\mathbf{r}_{B/A}$ | Planar rigid body |
| Rotating-frame acceleration | $\mathbf{a}_B = \mathbf{a}_A + \dot{\boldsymbol{\Omega}}\times\mathbf{r}_{B/A} + \boldsymbol{\Omega}\times(\boldsymbol{\Omega}\times\mathbf{r}_{B/A}) + 2\boldsymbol{\Omega}\times\mathbf{v}_{\text{rel}} + \mathbf{a}_{\text{rel}}$ | $\mathbf{a}_{\text{Cor}} = 2\boldsymbol{\Omega}\times\mathbf{v}_{\text{rel}}$ ($\text{m/s}^2$) |

### Planar equations of motion, rolling, and center of percussion

| Relation | Formula | Symbols & SI units |
|---|---|---|
| Planar Newton-Euler equations | $\sum F_x = m a_{Gx}$, $\sum F_y = m a_{Gy}$, $\sum M_G = I_G\alpha$ | $m$ ($\text{kg}$), $I_G = mk_G^2$ ($\text{kg}\cdot\text{m}^2$) |
| Fixed-axis moment equation | $\sum M_O = I_O\alpha$, $I_O = I_G + m r_G^2$ | $O$ fixed pin |
| Arbitrary-point moment | $\sum M_P = \sum (M_k)_P = I_G\alpha + m a_G d$ | $d$ moment arm of $m\mathbf{a}_G$ |
| Slipping vs. tipping (uniform block) | $a_{\text{slip}} = \mu_s g$, $a_{\text{tip}} = g(b/h)$ | $b$ base width, $h$ height ($\text{m}$) |
| Center of percussion | $q = \frac{I_O}{m r_G} = \frac{k_O^2}{r_G}$ | $q$ distance from pin $O$ ($\text{m}$) |
| Pure rolling on incline | $a_G = \frac{g\sin\theta}{1 + k_G^2/r^2}$, $\mu_{s,\min} = \frac{\tan\theta}{1 + r^2/k_G^2}$ | Valid only if $\mu_s \ge \mu_{s,\min}$ |
| Pure rolling moment about IC | $\sum M_C = I_C\alpha = (I_G + mR^2)\alpha$ | Symmetric wheel of radius $R$ |

### Rigid-body work-energy, impulse-momentum, and 3D dynamics

| Relation | Formula | Symbols & SI units |
|---|---|---|
| Planar rigid-body kinetic energy | $T = \frac{1}{2}mv_G^2 + \frac{1}{2}I_G\omega^2$ | Fixed axis: $\frac{1}{2}I_O\omega^2$; pure rolling: $\frac{1}{2}I_{\text{IC}}\omega^2$ |
| Couple work and shaft power | $U = \int M\,d\theta$, $P = T\omega = 2\pi N T$ | $P$ ($\text{W}$), $T$ ($\text{N}\cdot\text{m}$), $1\ \text{hp} = 0.746\ \text{kW}$ |
| Flywheel energy fluctuation | $\Delta E = \frac{1}{2}I(\omega_{\max}^2 - \omega_{\min}^2) = I\omega_{\text{avg}}^2 C_s$ | $C_s = (\omega_{\max} - \omega_{\min})/\omega_{\text{avg}}$ |
| Planar angular impulse-momentum | $I_G\omega_1 + \sum\int M_G\,dt = I_G\omega_2$ (or $I_O\omega$ about fixed $O$) | $H$ ($\text{kg}\cdot\text{m}^2\text{/s}$) |
| Eccentric impact (contact restitution) | $e = \frac{(v_{C,B})_2 - (v_{C,A})_2}{(v_{C,A})_1 - (v_{C,B})_1}$ | Applied at contact point $C$, not $G$ |
| 3D angular acceleration | $\boldsymbol{\alpha} = (\dot{\boldsymbol{\omega}})_{xyz} + \boldsymbol{\Omega}\times\boldsymbol{\omega}$ | $\boldsymbol{\Omega}$ frame angular velocity ($\text{rad/s}$) |
| 3D point acceleration | $\mathbf{a}_B = \mathbf{a}_A + \boldsymbol{\alpha}\times\mathbf{r}_{B/A} + \boldsymbol{\omega}\times(\boldsymbol{\omega}\times\mathbf{r}_{B/A})$ | General 3D rigid body |
| Euler equations (principal axes) | $\sum M_x = I_x\dot{\omega}_x - (I_y - I_z)\omega_y\omega_z$ (cyclic) | Principal body axes $x, y, z$ |
| Steady orthogonal gyroscopic moment | $\mathbf{M}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s$, $M_G = I_s\omega_s\Omega_p$ | Moment **on rotor**; reaction on hull is $-\mathbf{M}_G$ |

---

## Appendix B. Board traps

1. **Feeding $\text{rpm}$ directly into radian equations:** Always multiply $\text{rpm}$ by $2\pi/60$ before using $v = r\omega$, $a_n = r\omega^2$, $T = \frac{1}{2}I\omega^2$, or $P = T\omega$.
2. **Treating the Instantaneous Center as a point of zero acceleration:** $\mathbf{v}_{\text{IC}} = \mathbf{0}$, but $\mathbf{a}_{\text{IC}} \ne \mathbf{0}$ (on a rolling wheel, $a_C = R\omega^2$ upward). Never use the IC for acceleration.
3. **Omitting the factor of $2$ in Coriolis acceleration:** The rotating-frame transverse acceleration contains $2\boldsymbol{\Omega}\times\mathbf{v}_{\text{rel}}$, not $\boldsymbol{\Omega}\times\mathbf{v}_{\text{rel}}$.
4. **Assuming $f = \mu_s N$ on a rolling wheel:** In pure rolling, static friction $f$ is an unknown reaction determined by equilibrium/kinetics and is usually less than $\mu_s N$. Always solve assuming $a_G = R\alpha$ first, then verify $|f| \le \mu_s N$.
5. **Keeping $a_G = R\alpha$ after slipping occurs:** Once $|f| > \mu_s N$, pure rolling fails; $a_G$ and $\alpha$ decouple, and $f = \mu_k N$ becomes the fourth equation.
6. **Using $I_G$ instead of $I_O$ about a non-centroidal pin:** For fixed-axis rotation about pin $O$, $\sum M_O = I_O\alpha$ and $T = \frac{1}{2}I_O\omega^2$ require $I_O = I_G + m r_G^2$ from the Parallel-Axis Theorem.
7. **Forgetting rotational kinetic energy in rolling problems:** A rolling body carries $T = \frac{1}{2}mv_G^2 + \frac{1}{2}I_G\omega^2$. Dropping the rotational term overestimates the linear speed by $\sqrt{1 + k_G^2/r^2}$ (about $22\%$ too high for a solid cylinder).
8. **Subtracting static friction work in pure rolling:** Because the contact point has zero instantaneous velocity, static rolling friction does zero work ($U_f = 0$). Only kinetic slipping friction dissipates energy.
9. **Conserving linear momentum across a fixed pin during eccentric impact:** The pin applies an impulsive reaction $\int O_x\,dt$ unless impact hits the center of percussion $q$. Conserve angular momentum about the fixed pin $O$ instead.
10. **Applying restitution $e$ to mass-center velocities in eccentric impact:** Coefficient of restitution $e$ relates the normal velocities of the **contact points** ($v_C = d\omega$ on a pivoted bar), never $v_G$.
11. **Assuming constant $\omega_s$ and constant $\Omega$ imply $\boldsymbol{\alpha} = \mathbf{0}$ in 3D:** When a spinning axis rotates in space, $\boldsymbol{\alpha} = \boldsymbol{\Omega}\times\boldsymbol{\omega}_s \ne \mathbf{0}$ even at constant magnitudes.
12. **Reversing the gyroscopic reaction sign:** $\mathbf{M}_G = \boldsymbol{\Omega}_p \times \mathbf{H}_s$ is the moment the bearings must exert **on the rotor**; the reaction couple exerted **by the rotor on the bearings/hull** is $-\mathbf{M}_G$.

---

## Appendix C. Source index

### AERC Engineering Sciences (Physics & Mechanics) Day 15 (`AERC Day 23.pdf`, pp. 3 and 5)

| Page | Content in source | Where it landed |
|---|---|---|
| 3 | Section III.3 Circular Motion (constant and varying $\omega$, $\alpha$, $\theta$, $v = 2\pi r N = \pi D N$) | Section 1.1 |
| 5 (Motion #3) | Flywheel slowing from $12.57\ \text{rad/s}$ to $10.68\ \text{rad/s}$ in $3/4\ \text{s}$ | Worked Example 1 (Section 1.1) |

### AERC Engineering Sciences (Physics & Mechanics) Day 16 (`AERC Day 24.pdf`, pp. 1 and 3)

| Page | Content in source | Where it landed |
|---|---|---|
| 1 | Rotational kinetic energy $KE = \frac{1}{2}I\omega^2$, shaft power $P = 2\pi T N$, $1\ \text{hp} = 0.746\ \text{kW}$ | Section 4.1, Worked Example 9 |
| 3 (Work #2) | Flywheel ($I = 200\ \text{kg}\cdot\text{m}^2$) rotational energy basis | Section 4.1, Worked Example 9 |

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13, pp. 360 to 361, 366 to 371)

| Book page (PDF p.) | Topic in source | Where it landed |
|---|---|---|
| 360 to 361 (PDF 191 to 192) | Rotational motion (uniform and uniform angular acceleration, $s = r\theta$, $v = r\omega$) | Section 1.1 |
| 366 to 368 (PDF 194 to 195) | Centroidal rotation $\sum M = I\alpha$, $I = mk^2$, standard solid inertias | Sections 2.1, 3.2 |
| 370 to 371 (PDF 196 to 197) | Angular impulse $J = Fr\Delta t$ and angular momentum $H = I\omega$ | Section 5.1 |

### Textbook spine (Hibbeler 14th ed. Ch. 16 to 21 & Meriam & Kraige 8th ed. Ch. 5 to 7)

| Textbook section | Topic | Where it landed |
|---|---|---|
| Hibbeler 16.1 to 16.8 / M&K 5/1 to 5/7 | Planar rigid-body kinematics, IC, relative acceleration, Coriolis acceleration | Section 1 (Examples 1 to 3) |
| Hibbeler 17.1 to 17.4 / M&K 6/1 to 6/4 | Planar equations of motion, translation (slip/tip), fixed-axis rotation, center of percussion | Section 2 (Examples 4 to 6) |
| Hibbeler 17.5 / M&K 6/5 | General plane motion, rolling without slipping, friction check, incline rolling | Section 3 (Examples 7 to 8) |
| Hibbeler 18.1 to 18.5 / M&K 6/6 to 6/7 | Rigid-body kinetic energy, couple work, shaft power, flywheels, energy conservation | Section 4 (Examples 9 to 11) |
| Hibbeler 19.1 to 19.4 / M&K 6/8 | Planar impulse-momentum, coaxial clutches, eccentric impact | Section 5 (Examples 12 to 13) |
| Hibbeler 20.1 to 20.4 / M&K 7/1 to 7/6 | 3D rigid-body kinematics, compound $\boldsymbol{\omega}$ and $\boldsymbol{\alpha}$, rotating axes | Section 6.1 (Example 14) |
| Hibbeler 21.1 to 21.5 / M&K 7/7 to 7/10 | 3D inertia tensor, Euler equations, dynamic unbalance, steady gyroscopic precession | Sections 6.2 to 6.3 (Examples 15 to 16) |

### Figure Specifications (`Images/`)

| File | Section | Basis |
|---|---|---|
| `dyn-3-01-planar-kinematics-ic-coriolis.webp` | Section 1 | Slider-crank Instantaneous Center construction (Example 2) and rotating slotted arm with Coriolis acceleration (Example 3) |
| `dyn-3-02-translation-fixed-axis-fbd.webp` | Section 2 | Accelerating crate FBD/KD showing normal-force shift $x_N$ (Example 4) and pivoted slender rod with pin reactions and center of percussion (Example 5) |
| `dyn-3-03-rolling-spool-incline-fbd.webp` | Section 3 | Stepped spool pulled horizontally at inner hub about IC (Example 7) and $30^\circ$ incline rolling comparison for cylinder vs. hoop (Example 8) |
| `dyn-3-04-rigid-body-energy-flywheel.webp` | Section 4 | Pivoted rod with linear spring moving from horizontal to vertical (Example 10) and coupled rolling-system energy partition bar chart (Example 11) |
| `dyn-3-05-angular-impulse-eccentric-impact.webp` | Section 5 | Coaxial clutch engagement before/after lockup (Example 12) and eccentric impact of a sphere striking a pivoted slender rod (Example 13) |
| `dyn-3-06-3d-kinematics-gyroscope.webp` | Section 6 | Spinning disk on rotating vertical shaft with 3D $\boldsymbol{\alpha} = \boldsymbol{\Omega}\times\boldsymbol{\omega}_s$ (Example 14) and ship turbine gyroscopic bearing reactions (Example 15) |

[^inertia-sign]: Hibbeler defines the product of inertia as $I_{xy} = \int xy\,dm$ and inserts negative signs on the off-diagonal entries of the inertia matrix ($H_x = I_{xx}\omega_x - I_{xy}\omega_y - I_{xz}\omega_z$), whereas Meriam & Kraige define $I_{xy} = \int xy\,dm$ with the same negative off-diagonal signs in $\mathbf{H}$ and Euler's equations. Some physics texts absorb the minus sign into the definition $I_{xy} = -\int xy\,dm$; check the sign convention before substituting. *(Hibbeler Sec. 21.1–21.2; Meriam & Kraige Sec. 7/7)*
