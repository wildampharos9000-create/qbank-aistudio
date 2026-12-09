---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Dynamics of Rigid Bodies
semester: 3rd Year - 1st Semester
topic: "Kinetics, work-energy & momentum"
subtopic:
  - Newton's laws & force
  - Work, energy & power
  - Impulse & momentum
  - Kinetics, work-energy & momentum
concepts:
  - equations of motion in rectangular, n-t and cylindrical coordinates
  - D'Alembert's principle and reversed effective force (REF)
  - coupled pulley-constraint kinetics and system mass-center motion
  - vertical circular loops, centrifugal force and highway curve banking
  - mass moment of inertia, radius of gyration and rotational kinetic energy
  - principle of work and energy, power and mechanical efficiency
  - conservative forces, potential energy functions and energy conservation
  - linear impulse-momentum, direct impact and 2D oblique central impact
  - steady fluid-jet momentum and moving-vane thrust
  - angular impulse, angular momentum, central-force motion and 3D particle kinetics
sources:
  - "AERC Engineering Sciences (Physics & Mechanics) Day 15 (AERC Day 23), pp. 4-5"
  - "AERC Engineering Sciences (Physics & Mechanics) Day 16 (AERC Day 24), pp. 1-4"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 13 Physics - Mechanics (pp. 361-373; PDF pp. 192-198)"
  - "Hibbeler, Engineering Mechanics: Dynamics (14th ed.), Ch. 13-15 Kinetics of a Particle (cited by section)"
  - "Meriam & Kraige, Engineering Mechanics: Dynamics (8th ed.), Ch. 3-4 Kinetics of Particles and Systems (cited by section)"
status: unread
board-subject: MESL
tags:
  - dynamics-of-rigid-bodies
  - kinetics
  - work-energy-power
  - impulse-momentum
  - mass-moment-of-inertia
  - reading-pack
needs:
  - "[[Kinematics of particles]]"
  - "[[Newton's Laws of Motion and Particle Dynamics]]"
  - "[[Work, Energy, Power, and Linear Momentum]]"
---

# Kinetics, work-energy & momentum

> [!abstract] Overview
> - **Section 1** formulates Newton's equations of motion in rectangular coordinates and D'Alembert's reversed effective force (REF), coupling free-body diagrams with pulley-cord constraints and system mass-center motion (Worked Examples 1 to 3).
> - **Section 2** develops curvilinear kinetics in normal-tangential ($n$-$t$) and polar-cylindrical ($r$-$\theta$-$z$) frames, covering horizontal and vertical circular loops, banked highway curves, and rotating slotted arms (Worked Examples 4 to 7).
> - **Section 3** presents the engineering Principle of Work and Energy ($T_1 + \sum U_{1\to 2} = T_2$), rotational kinetic energy and mass moment of inertia of standard solids, shaft and hydraulic power, mechanical efficiency, and connected-system work-energy (Worked Examples 8 to 11).
> - **Section 4** links conservative forces to potential energy functions ($V = V_g + V_e$), combining mechanical energy conservation with $n$-$t$ kinetics to determine contact reactions on curved tracks and multi-stage paths with friction (Worked Examples 12 and 13).
> - **Section 5** builds vector linear impulse and momentum, direct inelastic collisions, 2D oblique central impact of smooth spheres, and steady fluid-jet impact on stationary and moving vanes (Worked Examples 14 to 16).
> - **Section 6** derives angular impulse and angular momentum ($\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$), central-force conservation, and full 3D particle kinetics in vector form (Worked Examples 17 and 18).
> - **Section 7 and Guides** include seven folded self-checks, a 3-minute Board-Exam Solving Guide with a method-selection table, a grouped formula sheet (Appendix A), board traps (Appendix B), and a source index with figure specifications (Appendix C).

**Sources.** Alcorcon Engineering Review Center, *Engineering Sciences (Physics & Mechanics) Day 15* (`AERC Day 23.pdf`, pp. 4 to 5), cited as *(AERC Day 23, p. n)*; Alcorcon Engineering Review Center, *Engineering Sciences (Physics & Mechanics) Day 16* (`AERC Day 24.pdf`, pp. 1 to 4), cited as *(AERC Day 24, p. n)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13 *Physics - Mechanics*, book pp. 361 to 373, PDF pp. 192 to 198), cited as *(Capote & Mandawe p. n)*; R. C. Hibbeler, *Engineering Mechanics: Dynamics* (14th ed., Ch. 13 to 15), cited by section *(Hibbeler Sec. n.m)*; and J. L. Meriam and L. G. Kraige, *Engineering Mechanics: Dynamics* (8th ed., Ch. 3 to 4), cited by section *(Meriam & Kraige Sec. n/m)*.

**How to read this pack.** Particle kinetics answers one central question: how do applied forces produce or change motion? Three equivalent formulations solve different classes of problems cleanly. Sections 1 and 2 use **force and acceleration** ($\sum \mathbf{F} = m\mathbf{a}$), which relates instantaneous forces to instantaneous acceleration. Sections 3 and 4 integrate that law over displacement to obtain **work and energy**, so time drops out when forces depend on position. Sections 5 and 6 integrate the same law over time to obtain **impulse and momentum**, which avoids unknown impact forces during collisions and handles 3D moments. Work Examples 1 through 18 with a scientific calculator, test yourself on Section 7, and drill the method-selection table in the Board-Exam Solving Guide.

**Assumed background.** Rectilinear, $n$-$t$, cylindrical, and pulley-cord kinematics from [[Kinematics of particles]]; inertial frames, free-body diagrams, dry friction, and introductory banked curves from [[Newton's Laws of Motion and Particle Dynamics]]; and physics-level work, kinetic energy, and 1D collisions from [[Work, Energy, Power, and Linear Momentum]]. Rigid-body planar equations of motion and general 3D rigid-body rotation continue in [[Rotation & rigid-body dynamics]].

---

## 1. Equations of motion: rectangular coordinates and D'Alembert's principle

[[Kinematics of particles]] described position, velocity, and acceleration without asking what pushed or pulled the particle. **Kinetics** closes that loop by connecting the resultant external force on a body to its mass and acceleration *(Capote & Mandawe p. 361; Hibbeler Sec. 13.1)*.

> [!info] Kinetics
> **Kinetics** is the branch of dynamics that relates the unbalanced external forces acting on a body to the resulting change in its motion (acceleration, velocity, or momentum).
>
> Governing law (inertial frame): $\sum \mathbf{F} = m\mathbf{a}$
>
> Units: $F$ in $\text{N}$ ($\text{lb}_f$), $m$ in $\text{kg}$ ($\text{slug} = \text{lb}_f\cdot\text{s}^2/\text{ft}$), $a$ in $\text{m/s}^2$ ($\text{ft/s}^2$).
>
> *(Capote & Mandawe pp. 361 to 362; Hibbeler Sec. 13.1)*

### 1.1 Inertial equations vs. D'Alembert's reversed effective force (REF)

In an inertial rectangular coordinate system ($x, y, z$), Newton's Second Law splits into three independent scalar equations *(Hibbeler Sec. 13.4; Meriam & Kraige Sec. 3/4)*:

$$\sum F_x = m a_x, \qquad \sum F_y = m a_y, \qquad \sum F_z = m a_z$$

Engineering mechanics texts and Philippine board reviewers also rearrange this relation as **D'Alembert's Principle** by moving $m\mathbf{a}$ to the left side of the equation *(Capote & Mandawe p. 363; AERC Day 23, p. 4)*:

$$\sum \mathbf{F} - m\mathbf{a} = \mathbf{0} \implies \sum \mathbf{F} + \mathbf{F}_{\text{REF}} = \mathbf{0}$$

> [!info] Reversed Effective Force (REF)
> The **reversed effective force** (also called the kinetic reaction or inertia force) is the fictitious vector $\mathbf{F}_{\text{REF}} = -m\mathbf{a} = -(W/g)\mathbf{a}$ placed on a body in the direction **opposite to its acceleration** so that the equations of dynamic motion take the algebraic form of static equilibrium.
>
> Formula: $F_{\text{REF}} = ma = \dfrac{W}{g}a$
>
> Units: $\text{N}$ (SI, with $W$ in $\text{N}$, $g = 9.81\ \text{m/s}^2$) or $\text{lb}_f$ (English, with $W$ in $\text{lb}_f$, $g = 32.2\ \text{ft/s}^2$).
>
> *(AERC Day 23, p. 4; Capote & Mandawe p. 363)*

> [!tip] Quick fact
> When a body accelerates forward, $\mathbf{F}_{\text{REF}}$ points **backward** (opposing motion). When a body decelerates while moving forward, its acceleration vector points backward, so $\mathbf{F}_{\text{REF}}$ points **forward** (in the direction of motion) *(AERC Day 23, p. 4)*.

Both the Newtonian **FBD = Kinetic Diagram** method ($\sum \mathbf{F} = m\mathbf{a}$) and D'Alembert's **dynamic equilibrium** method ($\sum \mathbf{F} + \mathbf{F}_{\text{REF}} = \mathbf{0}$) yield identical scalar equations. As established in [[Newton's Laws of Motion and Particle Dynamics]], $\mathbf{F}_{\text{REF}}$ serves as an algebraic bookkeeping device rather than a physical contact force, allowing you to apply $\sum F_x = 0$ and $\sum F_y = 0$ directly. Never put both $\mathbf{F}_{\text{REF}}$ on the left side and $m\mathbf{a}$ on the right side of the same equation, or you double-count inertia.

![[dyn-2-01-fbd-kinetic-diagram-pulley.webp|480]]
*Left: free-body diagram with D'Alembert's reversed effective force on a rough $30^\circ$ incline (Example 2). Right: coupled two-block pulley-constraint system linking cord geometry to equations of motion (Example 3).*

> [!example] Worked Example 1. Elevator cable tension using D'Alembert's REF (AERC Day 23 REF #1)
> An elevator weighing $2{,}000\ \text{lb}$ moves vertically upward with an acceleration of $3\ \text{ft/s}^2$. A man standing inside the elevator weighs $180\ \text{lb}$. Compute the tension in the supporting cable under this condition, and find the apparent weight of the man on the elevator floor *(AERC Day 23, p. 5)*.
>
> **Basis:** Standard English gravitational acceleration $g = 32.2\ \text{ft/s}^2$; cable mass and air drag neglected; elevator and man accelerate upward together at $a = 3\ \text{ft/s}^2$.
>
> **Step 1. Isolate the combined system (elevator plus man).**
>
> $$W_{\text{tot}} = W_{\text{elev}} + W_{\text{man}} = 2{,}000\ \text{lb} + 180\ \text{lb} = 2{,}180\ \text{lb}$$
>
> **Step 2. Compute the downward reversed effective force on the combined system.**
> Because the system accelerates upward, $\mathbf{F}_{\text{REF}}$ acts downward:
>
> $$F_{\text{REF}} = \frac{W_{\text{tot}}}{g} a = \frac{2{,}180\ \text{lb}}{32.2\ \text{ft/s}^2}(3\ \text{ft/s}^2) = 203.11\ \text{lb}$$
>
> **Step 3. Sum vertical forces in dynamic equilibrium ($\sum F_y = 0$, upward positive).**
>
> $$T - W_{\text{tot}} - F_{\text{REF}} = 0$$
>
> $$T = 2{,}180\ \text{lb} + 203.11\ \text{lb} = 2{,}383.1\ \text{lb}$$
>
> **Step 4. Isolate the man alone to find his apparent weight $N_{\text{man}}$.**
>
> $$N_{\text{man}} = W_{\text{man}}\left(1 + \frac{a}{g}\right) = (180\ \text{lb})\left(1 + \frac{3\ \text{ft/s}^2}{32.2\ \text{ft/s}^2}\right) = 196.77\ \text{lb}$$
>
> > [!success] Answer
> > Cable tension $T = \mathbf{2{,}383.1\ \text{lb}}$[^aerc-elev]; apparent weight of the man on the floor $N_{\text{man}} = \mathbf{196.8\ \text{lb}}$.

> [!example] Worked Example 2. Block sliding down a rough incline during the third second (AERC Day 23 REF #2)
> A body weighing $40\ \text{lb}$ starts from rest and slides down a plane inclined at $30^\circ$ with the horizontal. The coefficient of kinetic friction between the body and the plane is $\mu_k = 0.30$. How far does the body move during the third second? *(AERC Day 23, p. 5)*
>
> **Basis:** Standard English gravity $g = 32.2\ \text{ft/s}^2$; $x$-axis directed down the incline, $y$-axis perpendicular to the incline (Figure 1A).
>
> **Step 1. Determine the normal force and kinetic friction force.**
>
> $$\sum F_y = 0 \implies N = W\cos 30^\circ = (40\ \text{lb})\cos 30^\circ = 34.641\ \text{lb}$$
>
> $$F_f = \mu_k N = (0.30)(34.641\ \text{lb}) = 10.392\ \text{lb}$$
>
> **Step 2. Apply dynamic equilibrium along the incline to find acceleration $a$.**
>
> $$W\sin 30^\circ - F_f - \frac{W}{g}a = 0$$
>
> $$a = g(\sin 30^\circ - \mu_k \cos 30^\circ) = (32.2\ \text{ft/s}^2)(0.5000 - 0.30 \times 0.8660) = 7.7342\ \text{ft/s}^2$$
>
> Notice that the weight $W$ cancels out of the acceleration equation when only gravity and dry friction act.
>
> **Step 3. Compute the displacement during the third second ($t = 2\ \text{s}$ to $t = 3\ \text{s}$).**
> From [[Kinematics of particles]] Section 1.3, with $v_0 = 0$:
>
> $$s(3) = \frac{1}{2}a(3\ \text{s})^2 = \frac{1}{2}(7.7342\ \text{ft/s}^2)(9\ \text{s}^2) = 34.804\ \text{ft}$$
>
> $$s(2) = \frac{1}{2}a(2\ \text{s})^2 = \frac{1}{2}(7.7342\ \text{ft/s}^2)(4\ \text{s}^2) = 15.468\ \text{ft}$$
>
> $$\Delta s_{3\text{rd}} = s(3) - s(2) = 34.804\ \text{ft} - 15.468\ \text{ft} = 19.336\ \text{ft}$$
>
> > [!success] Answer
> > Distance traveled during the third second: $\Delta s_{3\text{rd}} = \mathbf{19.34\ \text{ft}}$.

### 1.2 Systems of particles and pulley-constrained kinetics

For a system of $n$ interacting particles, summing $\sum \mathbf{F}_i = m_i \mathbf{a}_i$ over all particles cancels every internal action-reaction pair by Newton's Third Law. The resultant external force determines the acceleration $\mathbf{a}_G$ of the **center of mass** $G$ of the system *(Hibbeler Sec. 13.3; Meriam & Kraige Sec. 4/2)*:

$$\sum \mathbf{F}_{\text{ext}} = m_{\text{tot}} \mathbf{a}_G, \qquad m_{\text{tot}} = \sum_{i=1}^n m_i$$

When blocks are linked by inextensible cords and movable pulleys, the kinetic equations contain more unknowns (accelerations plus cord tension) than force equations alone. The missing equation comes directly from the **cord-length constraint** developed in [[Kinematics of particles]] Section 6.1: write the constant total cord length in terms of block positions, differentiate twice with respect to time to relate $a_A$ and $a_B$, and solve simultaneously with the individual free-body diagrams.

> [!example] Worked Example 3. Coupled two-block pulley-constraint kinetics
> Block $A$ ($m_A = 10\ \text{kg}$) rests on a rough horizontal table ($\mu_k = 0.25$) and carries a light movable pulley on its right face (Figure 1B). A single inextensible cord is anchored to the right wall, wraps around the movable pulley on $A$, passes over a smooth fixed corner pulley, and supports hanging block $B$ ($m_B = 8\ \text{kg}$). The system is released from rest. Determine the acceleration of each block and the cord tension $T$ *(Hibbeler Sec. 13.4 style)*.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; massless frictionless pulleys; $x_A$ measured rightward, $y_B$ measured downward from the table level.
>
> **Step 1. Establish the kinematic pulley constraint.**
> Let $d$ be the horizontal distance from the origin to the right wall. Two horizontal cord segments of length $(d - x_A)$ and one vertical segment of length $y_B$ form the constant total cord length $L$:
>
> $$2(d - x_A) + y_B = L$$
>
> Differentiating twice with respect to time gives:
>
> $$-2a_A + a_B = 0 \implies a_B = 2a_A$$
>
> **Step 2. Write the equation of motion for block $A$ (horizontal, right positive).**
> Two cord segments pull the movable pulley on $A$ to the right, giving $2T$:
>
> $$2T - \mu_k m_A g = m_A a_A$$
>
> **Step 3. Write the equation of motion for block $B$ (vertical, downward positive).**
>
> $$m_B g - T = m_B a_B = 2 m_B a_A \implies T = m_B g - 2 m_B a_A$$
>
> **Step 4. Eliminate $T$ and solve for $a_A$, $a_B$, and $T$.**
> Substituting $T$ into the block $A$ equation:
>
> $$2(m_B g - 2 m_B a_A) - \mu_k m_A g = m_A a_A$$
>
> $$a_A = \frac{(2m_B - \mu_k m_A)g}{m_A + 4m_B} = \frac{[2(8\ \text{kg}) - 0.25(10\ \text{kg})](9.81\ \text{m/s}^2)}{10\ \text{kg} + 4(8\ \text{kg})} = \frac{(13.5)(9.81)}{42}\ \text{m/s}^2 = 3.153\ \text{m/s}^2$$
>
> $$a_B = 2 a_A = 2(3.153\ \text{m/s}^2) = 6.306\ \text{m/s}^2$$
>
> $$T = m_B(g - a_B) = (8\ \text{kg})(9.81 - 6.306)\ \text{m/s}^2 = 28.03\ \text{N}$$
>
> *Sanity check:* $2T - \mu_k m_A g = 2(28.03) - 0.25(10)(9.81) = 56.06 - 24.53 = 31.53\ \text{N} = (10\ \text{kg})(3.153\ \text{m/s}^2)$. Matches exactly.
>
> > [!success] Answer
> > $a_A = \mathbf{3.15\ \text{m/s}^2}$ (right), $a_B = \mathbf{6.31\ \text{m/s}^2}$ (down), and cord tension $T = \mathbf{28.0\ \text{N}}$.

---

## 2. Curvilinear kinetics: normal-tangential ($n$-$t$) and cylindrical ($r$-$\theta$-$z$) coordinates

When a particle travels along a known curved path, rectangular components $(x, y)$ force you to decompose both forces and accelerations continuously as the slope changes. Aligning the axes with the path ($n$-$t$-$b$) or with a rotating arm ($r$-$\theta$-$z$) aligns directly with the unknown normal contact force and the known radius of curvature.

### 2.1 Equations of motion in $n$-$t$-$b$ coordinates and vertical loops

From [[Kinematics of particles]] Section 4.1, acceleration along a plane curve has a tangential component $a_t = \dot{v}$ (changing speed) and a normal component $a_n = v^2/\rho$ directed toward the center of curvature (changing direction). Applying $\sum \mathbf{F} = m\mathbf{a}$ along the tangent ($t$), inward normal ($n$), and binormal ($b$, perpendicular to the osculating plane) gives *(Hibbeler Sec. 13.5; Meriam & Kraige Sec. 3/5)*:

$$\sum F_t = m a_t = m \frac{dv}{dt}, \qquad \sum F_n = m a_n = m \frac{v^2}{\rho}, \qquad \sum F_b = 0$$

> [!tip] Quick fact
> **Centripetal force** is the real net inward force ($\sum F_n = mv^2/\rho$) provided by tension, gravity, friction, or a normal reaction that pulls a body into a curved path. **Centrifugal force** ($F_c = mv^2/\rho = mr\omega^2$) is its D'Alembert reversed effective force directed radially **outward** from the center of curvature *(AERC Day 24, pp. 2 to 3; Capote & Mandawe pp. 363 to 364)*[^cm-centrifugal].

In a **vertical circular loop** of radius $R$ (such as a bucket swung on a rope or a car on a roller-coaster loop), gravity changes its orientation relative to the inward normal at every angle (Figure 2A) *(AERC Day 24, p. 3)*:

- **At the top of the loop:** Both weight $W = mg$ and cable tension $T_{\text{top}}$ (or track normal $N_{\text{top}}$) point downward toward the center. Setting $\sum F_n = mv^2/R$ gives:

$$T_{\text{top}} + W = \frac{mv^2}{R} \implies T_{\text{top}} = F_c - W$$

  The cord goes slack (or a car loses track contact) when $T_{\text{top}} = 0$. That threshold gives the **minimum speed at the top**, $v_{\min} = \sqrt{gR}$.
- **At the bottom of the loop:** Cable tension $T_{\text{bot}}$ points upward toward the center while weight $W$ points downward away from the center:

$$T_{\text{bot}} - W = \frac{mv^2}{R} \implies T_{\text{bot}} = F_c + W$$

![[dyn-2-02-curvilinear-nt-vertical-loop.webp|480]]
*Left: free-body diagrams at the top and bottom of a vertical circular loop (Example 5). Right: polar-coordinate forces on a smooth collar sliding along a rotating horizontal slotted arm (Example 7).*

> [!example] Worked Example 4. Centrifugal force on a horizontal circular track (AERC Day 24 Centrifugal #1)
> A mass of $2\ \text{kg}$ moves in a horizontal circle of radius $0.50\ \text{m}$ at a constant rotational speed of $5\ \text{rev/s}$. Calculate the centrifugal force acting on the body *(AERC Day 24, p. 4)*.
>
> **Basis:** Uniform circular motion ($\alpha = 0$); convert rotational frequency $N$ to angular velocity $\omega$ in $\text{rad/s}$.
>
> **Step 1. Compute angular velocity $\omega$.**
>
> $$\omega = 2\pi N = 2\pi(5\ \text{rev/s}) = 10\pi\ \text{rad/s} = 31.416\ \text{rad/s}$$
>
> **Step 2. Compute centrifugal force $F_c = mr\omega^2$.**
>
> $$F_c = mr\omega^2 = (2\ \text{kg})(0.50\ \text{m})(31.416\ \text{rad/s})^2 = 986.96\ \text{N}$$
>
> > [!success] Answer
> > Centrifugal force $F_c = \mathbf{987.0\ \text{N}}$ (radially outward; inward centripetal tension is $987.0\ \text{N}$).

> [!example] Worked Example 5. Cable tension in a vertical circular loop
> A $3.0\ \text{kg}$ sphere attached to a light cord of length $R = 1.5\ \text{m}$ swings in a vertical circle (Figure 2A). At the instant the sphere passes the top and bottom points at speed $v = 6.0\ \text{m/s}$, determine (a) the cord tension at the top, (b) the cord tension at the bottom, and (c) the minimum speed at the top needed to keep the cord taut *(AERC Day 24, p. 3; Hibbeler Sec. 13.5)*.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; inward radial direction taken positive for $\sum F_n$.
>
> **Step 1. Compute weight $W$ and normal inertia term $F_c = mv^2/R$.**
>
> $$W = mg = (3.0\ \text{kg})(9.81\ \text{m/s}^2) = 29.43\ \text{N}$$
>
> $$F_c = \frac{mv^2}{R} = \frac{(3.0\ \text{kg})(6.0\ \text{m/s})^2}{1.5\ \text{m}} = 72.00\ \text{N}$$
>
> **Step 2. Evaluate tensions at the top and bottom.**
>
> $$T_{\text{top}} = F_c - W = 72.00\ \text{N} - 29.43\ \text{N} = 42.57\ \text{N}$$
>
> $$T_{\text{bot}} = F_c + W = 72.00\ \text{N} + 29.43\ \text{N} = 101.43\ \text{N}$$
>
> **Step 3. Find the minimum speed at the top ($T_{\text{top}} = 0$).**
>
> $$v_{\min} = \sqrt{gR} = \sqrt{(9.81\ \text{m/s}^2)(1.5\ \text{m})} = 3.836\ \text{m/s}$$
>
> > [!success] Answer
> > (a) $T_{\text{top}} = \mathbf{42.6\ \text{N}}$; (b) $T_{\text{bot}} = \mathbf{101.4\ \text{N}}$; (c) $v_{\min} = \mathbf{3.84\ \text{m/s}}$.

### 2.2 Banked highway curves and limiting friction

The full free-body derivation of flat, ideally banked, and rough banked curves sits in [[Newton's Laws of Motion and Particle Dynamics]] Section 5. In Philippine ME board problems, three compact relations govern curve design *(Capote & Mandawe pp. 365 to 366; AERC Day 24, p. 3)*:

- **Unbanked (flat) curve at impending skid:** $\mu = \dfrac{v^2}{gR}$
- **Ideally banked curve (zero side friction required):** $\tan\theta = \dfrac{v^2}{gR}$
- **Rough banked curve at impending outward skid (maximum speed):** $\tan(\theta + \phi) = \dfrac{v^2}{gR}$, where $\phi = \arctan\mu$ is the friction angle.

> [!example] Worked Example 6. Banked highway curves (AERC Day 24 Centrifugal #2 and #3)
> **(a)** Compute the banking angle $\theta$ required in degrees for a highway curve of radius $R = 200\ \text{m}$ so that an automobile traveling at $25\ \text{m/s}$ has no tendency to slip laterally.
> **(b)** A concrete highway curve with a radius of $R = 600\ \text{ft}$ is banked to give a lateral slope equivalent to $\tan\theta = 0.18$. For what coefficient of friction $\mu$ will outward skidding impend at a speed of $60\ \text{mph}$? *(AERC Day 24, p. 4)*
>
> **Basis:** $g = 9.81\ \text{m/s}^2$ for part (a); $g = 32.2\ \text{ft/s}^2$ and $60\ \text{mph} = 88\ \text{ft/s}$ for part (b).
>
> **Step 1. Solve part (a) using the ideal banking formula.**
>
> $$\tan\theta = \frac{v^2}{gR} = \frac{(25\ \text{m/s})^2}{(9.81\ \text{m/s}^2)(200\ \text{m})} = 0.31855$$
>
> $$\theta = \arctan(0.31855) = 17.67^\circ$$
>
> **Step 2. Convert speed and evaluate $\tan(\theta + \phi)$ for part (b).**
>
> $$v = \left(60\ \frac{\text{mi}}{\text{h}}\right)\left(\frac{5{,}280\ \text{ft}}{1\ \text{mi}}\right)\left(\frac{1\ \text{h}}{3{,}600\ \text{s}}\right) = 88.00\ \text{ft/s}$$
>
> $$\tan(\theta + \phi) = \frac{v^2}{gR} = \frac{(88.00\ \text{ft/s})^2}{(32.2\ \text{ft/s}^2)(600\ \text{ft})} = 0.40083$$
>
> $$\theta + \phi = \arctan(0.40083) = 21.842^\circ$$
>
> **Step 3. Subtract the bank angle $\theta$ and find $\mu = \tan\phi$.**
>
> $$\theta = \arctan(0.18) = 10.204^\circ$$
>
> $$\phi = 21.842^\circ - 10.204^\circ = 11.638^\circ$$
>
> $$\mu = \tan(11.638^\circ) = 0.2060$$
>
> > [!success] Answer
> > (a) Ideal banking angle $\theta = \mathbf{17.7^\circ}$ (matches board option $18^\circ$); (b) limiting friction coefficient $\mu = \mathbf{0.206}$[^aerc-bank3].

### 2.3 Equations of motion in cylindrical ($r$-$\theta$-$z$) coordinates

When a particle slides along a rotating arm, cam slot, or spiral track, angular motion is controlled directly as $\theta(t)$ while radial position $r$ changes. Substituting the cylindrical acceleration components from [[Kinematics of particles]] Section 5.2 into $\sum \mathbf{F} = m\mathbf{a}$ gives *(Hibbeler Sec. 13.6; Meriam & Kraige Sec. 3/5)*:

$$\sum F_r = m(\ddot{r} - r\dot{\theta}^2), \qquad \sum F_\theta = m(r\ddot{\theta} + 2\dot{r}\dot{\theta}), \qquad \sum F_z = m\ddot{z}$$

If the particle is also constrained by a stationary smooth curved guide $r = f(\theta)$, the normal reaction $\mathbf{N}$ from the guide acts perpendicular to the curve tangent, making an angle $\psi$ with the radial line where:

$$\tan\psi = \frac{r}{dr/d\theta}$$

> [!example] Worked Example 7. Smooth collar on a rotating horizontal arm in polar coordinates
> A $0.50\ \text{kg}$ collar slides along a smooth horizontal slotted arm that rotates counterclockwise in the horizontal plane at a constant angular velocity $\dot{\theta} = 4.0\ \text{rad/s}$ (Figure 2B). A light cord passing through pivot $O$ pulls the collar inward at a constant radial speed $\dot{r} = -0.60\ \text{m/s}$. At the instant $r = 0.40\ \text{m}$, determine the cord tension $T_{\text{cord}}$ and the horizontal normal force $N_{\text{arm}}$ exerted by the slot wall on the collar *(Hibbeler Sec. 13.6 style)*.
>
> **Basis:** Horizontal plane ($z$-forces balance weight and vertical support, $N_z = mg$); constant $\dot{r}$ and $\dot{\theta}$ mean $\ddot{r} = 0$ and $\ddot{\theta} = 0$; $+\mathbf{u}_r$ points radially outward, $+\mathbf{u}_\theta$ points counterclockwise.
>
> **Step 1. Compute the radial and transverse acceleration components.**
>
> $$a_r = \ddot{r} - r\dot{\theta}^2 = 0 - (0.40\ \text{m})(4.0\ \text{rad/s})^2 = -6.40\ \text{m/s}^2$$
>
> $$a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta} = (0.40\ \text{m})(0) + 2(-0.60\ \text{m/s})(4.0\ \text{rad/s}) = -4.80\ \text{m/s}^2$$
>
> **Step 2. Apply the radial and transverse equations of motion.**
> Cord tension pulls inward ($-T_{\text{cord}}$ along $+\mathbf{u}_r$):
>
> $$\sum F_r = m a_r \implies -T_{\text{cord}} = (0.50\ \text{kg})(-6.40\ \text{m/s}^2) = -3.20\ \text{N} \implies T_{\text{cord}} = 3.20\ \text{N}$$
>
> $$\sum F_\theta = m a_\theta \implies N_{\text{arm}} = (0.50\ \text{kg})(-4.80\ \text{m/s}^2) = -2.40\ \text{N}$$
>
> The negative sign on $N_{\text{arm}}$ means the leading wall of the slot pushes the collar in the $-\mathbf{u}_\theta$ (clockwise) direction to supply the inward Coriolis deceleration as the collar moves to smaller radius.
>
> > [!success] Answer
> > Cord tension $T_{\text{cord}} = \mathbf{3.20\ \text{N}}$ (inward); slot wall normal force $N_{\text{arm}} = \mathbf{2.40\ \text{N}}$ directed in $-\mathbf{u}_\theta$.

---

## 3. Work, kinetic energy, power, and efficiency

When a problem asks for speed after a given displacement, solving $\sum \mathbf{F} = m\mathbf{a}$ and integrating kinematics takes unnecessary steps, especially if forces vary with position or the path curves. Taking the dot product of $\sum \mathbf{F} = m\mathbf{a}$ with $d\mathbf{r}$ and integrating from state 1 to state 2 eliminates acceleration and time in one stroke *(Hibbeler Sec. 14.1 to 14.2; Meriam & Kraige Sec. 3/6)*.

> [!note] Engineering dynamics vs. physics notation
> [[Work, Energy, Power, and Linear Momentum]] uses $W$ for work and $K$ for kinetic energy. Engineering dynamics texts (Hibbeler, Meriam & Kraige) reserve $W$ for **weight** ($W = mg$), so they write **$U_{1\to 2}$** for work and **$T$** for kinetic energy. This pack uses $U_{1\to 2}$ and $T$ throughout to avoid colliding with weight $W$, while noting Capote & Mandawe's $W_{\text{net}} = \Delta KE$ form where cited.

### 3.1 Principle of work and energy

> [!info] Principle of Work and Energy
> The **Principle of Work and Energy** states that the initial kinetic energy of a particle (or system of particles) plus the algebraic sum of the work done by all forces acting on it between states 1 and 2 equals its final kinetic energy.
>
> Formula: $T_1 + \sum U_{1\to 2} = T_2$, where $T = \dfrac{1}{2}mv^2 = \dfrac{Wv^2}{2g}$ and $U_{1\to 2} = \displaystyle\int_{\mathbf{r}_1}^{\mathbf{r}_2} \mathbf{F}\cdot d\mathbf{r}$.
>
> Units: $\text{J} = \text{N}\cdot\text{m}$ (SI); $\text{ft}\cdot\text{lb}_f$ (English); $1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$.
>
> *(Capote & Mandawe pp. 368 to 369; Hibbeler Sec. 14.2)*

For standard forces encountered in board problems, the work integral reduces to four closed forms:

| Force type | Work formula $U_{1\to 2}$ | Sign rule |
|---|---|---|
| Constant force $F_c$ at angle $\theta$ to straight displacement $s$ | $U = F_c s \cos\theta$ | Positive if component assists motion |
| Weight $W = mg$ over vertical elevation change $\Delta y = y_2 - y_1$ | $U_W = -W(y_2 - y_1) = -mg\Delta y$ | Positive going down; negative going up |
| Linear elastic spring (stiffness $k$, stretch/compression $s_1 \to s_2$) | $U_s = -\left(\dfrac{1}{2}ks_2^2 - \dfrac{1}{2}ks_1^2\right)$ | Negative when stretching or compressing away from equilibrium |
| Kinetic dry friction $F_f = \mu_k N$ along path length $s$ | $U_f = -\mu_k N s$ | Always negative (dissipates mechanical energy) |

> [!tip] Quick fact
> Forces that never move their point of application (fixed pin reactions) and forces always perpendicular to velocity (smooth normal reactions, centripetal cable tension in a fixed-radius circle) do **zero work**. In a system of blocks connected by an inextensible cord, the positive and negative works of the internal cord tension **cancel identically** ($U_T = 0$). You can therefore write a single energy equation for the entire system *(Hibbeler Sec. 14.3)*.

> [!example] Worked Example 8. Work of a constant inclined force (AERC Day 24 Work #1)
> A constant force of $200\ \text{lb}$ ($890\ \text{N}$) acts on a block at an angle of $28^\circ$ above the horizontal. The block moves $2\ \text{ft}$ ($0.609\ \text{m}$) horizontally. Compute the work done by this force in joules *(AERC Day 24, p. 3)*.
>
> **Basis:** Constant force and straight horizontal displacement; $1\ \text{ft}\cdot\text{lb}_f = 1.35582\ \text{J}$.
>
> **Step 1. Compute work in English units and convert to joules.**
>
> $$U = F s \cos\theta = (200\ \text{lb})(2\ \text{ft})\cos 28^\circ = 353.18\ \text{ft}\cdot\text{lb}_f$$
>
> $$U = (353.18\ \text{ft}\cdot\text{lb}_f)\left(1.35582\ \frac{\text{J}}{\text{ft}\cdot\text{lb}_f}\right) = 478.85\ \text{J}$$
>
> **Step 2. Cross-check directly with the handout's parenthetical SI figures.**
>
> $$U_{\text{SI}} = (890\ \text{N})(0.609\ \text{m})\cos 28^\circ = 478.57\ \text{J}$$
>
> > [!success] Answer
> > Work done $U = \mathbf{478.9\ \text{J}}$ (or $478.6\ \text{J}$ using the rounded SI givens)[^aerc-work1].

### 3.2 Rotational kinetic energy and mass moment of inertia

A flywheel, gear, or turbine rotor spinning about a fixed axis has zero velocity at its center, yet its rim carries substantial kinetic energy. Summing $\frac{1}{2}dm\,v^2 = \frac{1}{2}dm\,(r\omega)^2$ over every mass element $dm$ in the body isolates the **mass moment of inertia** $I$ *(AERC Day 24, p. 1; Capote & Mandawe pp. 366 to 368)*:

$$T_{\text{rot}} = \frac{1}{2} I \omega^2, \qquad I = \int r^2\,dm = m k^2$$

> [!info] Mass Moment of Inertia ($I$) and Radius of Gyration ($k$)
> The **mass moment of inertia** $I$ measures a body's rotational resistance to angular acceleration about a specified axis, weighting each mass element $dm$ by the square of its perpendicular distance $r$ from that axis. The **radius of gyration** $k = \sqrt{I/m}$ is the radial distance at which the entire mass could be concentrated without changing $I$.
>
> Parallel-Axis Theorem: $I = I_G + m d^2$ (where $d$ is the perpendicular distance between the centroidal axis and the parallel axis).
>
> Units: $I$ in $\text{kg}\cdot\text{m}^2$ ($\text{slug}\cdot\text{ft}^2$ or $\text{lb}_f\cdot\text{ft}\cdot\text{s}^2$); $k$ in $\text{m}$ ($\text{ft}$).
>
> *(Capote & Mandawe pp. 366 to 367; Hibbeler Sec. 17.1)*

| Homogeneous Solid | Axis Orientation | Centroidal $I_G$ | Radius of Gyration $k$ |
|---|---|---|---|
| Thin ring or cylindrical shell | Longitudinal symmetry axis | $mR^2$ | $R$ |
| Solid cylinder or flat disk | Longitudinal symmetry axis | $\dfrac{1}{2}mR^2$ | $R/\sqrt{2} \approx 0.707R$ |
| Hollow cylinder (outer $R$, inner $r$) | Longitudinal symmetry axis | $\dfrac{1}{2}m(R^2 + r^2)$ | $\sqrt{(R^2+r^2)/2}$ |
| Solid sphere | Any diameter | $\dfrac{2}{5}mR^2$ | $\sqrt{2/5}\,R \approx 0.632R$ |
| Thin-walled hollow sphere | Any diameter | $\dfrac{2}{3}mR^2$ | $\sqrt{2/3}\,R \approx 0.816R$ |
| Right circular cone | Longitudinal symmetry axis | $\dfrac{3}{10}mR^2$ | $\sqrt{3/10}\,R \approx 0.548R$ |
| Solid elliptic cylinder (semi-axes $a, b$) | Longitudinal axis | $\dfrac{1}{4}m(a^2 + b^2)$ | $\frac{1}{2}\sqrt{a^2+b^2}$ |
| Slender uniform rod (length $L$) | Perpendicular through center $G$ | $\dfrac{1}{12}mL^2$ | $L/\sqrt{12}$ |
| Slender uniform rod (length $L$) | Perpendicular through one end | $\dfrac{1}{3}mL^2$ | $L/\sqrt{3}$ |

*(Capote & Mandawe pp. 367 to 368; Hibbeler inside back cover)*

![[dyn-2-03-mass-moment-inertia-work-energy.webp|480]]
*Left: standard centroidal mass moments of inertia for solid disk, hollow cylinder, solid sphere, and slender rod. Right: connected two-block spring-friction system solved in one step by system work-energy (Example 11).*

> [!example] Worked Example 9. Flywheel rotational kinetic energy and mass moment of inertia (AERC Day 24 Work #2)
> **(a)** A solid disk flywheel with a mass moment of inertia $I = 200\ \text{kg}\cdot\text{m}^2$ rotates at $900\ \text{rpm}$. Calculate its rotational kinetic energy in $\text{kJ}$ *(AERC Day 24, p. 3)*.
> **(b)** If the solid disk has an outer radius $R = 0.80\ \text{m}$, determine its mass $m$ and radius of gyration $k$.
>
> **Basis:** Convert $\text{rpm}$ to $\text{rad/s}$ before squaring; solid disk formula $I = \frac{1}{2}mR^2$.
>
> **Step 1. Convert rotational speed to $\text{rad/s}$.**
>
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi(900\ \text{rev/min})}{60\ \text{s/min}} = 30\pi\ \text{rad/s} = 94.248\ \text{rad/s}$$
>
> **Step 2. Compute rotational kinetic energy.**
>
> $$T_{\text{rot}} = \frac{1}{2}I\omega^2 = \frac{1}{2}(200\ \text{kg}\cdot\text{m}^2)(94.248\ \text{rad/s})^2 = 888{,}264\ \text{J} = 888.26\ \text{kJ}$$
>
> **Step 3. Solve part (b) for mass $m$ and radius of gyration $k$.**
>
> $$I = \frac{1}{2}mR^2 \implies m = \frac{2I}{R^2} = \frac{2(200\ \text{kg}\cdot\text{m}^2)}{(0.80\ \text{m})^2} = 625.0\ \text{kg}$$
>
> $$k = \sqrt{\frac{I}{m}} = \sqrt{\frac{200\ \text{kg}\cdot\text{m}^2}{625.0\ \text{kg}}} = 0.5657\ \text{m}$$
>
> > [!success] Answer
> > (a) $T_{\text{rot}} = \mathbf{888.3\ \text{kJ}}$; (b) $m = \mathbf{625\ \text{kg}}$ and $k = \mathbf{0.566\ \text{m}}$.

### 3.3 Power, mechanical efficiency, and connected-system work-energy

**Power** is the rate at which work is performed or energy is transferred: $P = dU/dt = \mathbf{F}\cdot\mathbf{v}$. Engineering board problems test four forms of power alongside mechanical efficiency $\eta = P_{\text{out}} / P_{\text{in}} = U_{\text{out}} / U_{\text{in}}$ *(AERC Day 24, p. 1; Capote & Mandawe p. 368)*:

- **Translational power:** $P = Fv\cos\theta$ (watts $\text{W} = \text{N}\cdot\text{m/s}$)
- **Rotating shaft power:** $P = \tau\omega = 2\pi \tau N$ (with torque $\tau$ in $\text{N}\cdot\text{m}$ and speed $N$ in $\text{rev/s}$)
- **Hydraulic water power:** $P_w = \gamma Q H = \rho g Q H$ (with specific weight $\gamma$, volume flow rate $Q$, head $H$)
- **Fuel thermal power input:** $P_f = \dot{m}_f Q_H$ (with fuel mass flow rate $\dot{m}_f$ and heating value $Q_H$)

> [!tip] Quick fact
> Memorize the board horsepower conversions: $1\ \text{hp} = 550\ \text{ft}\cdot\text{lb}_f/\text{s} = 33{,}000\ \text{ft}\cdot\text{lb}_f/\text{min} = 0.7457\ \text{kW}$ (Philippine board reviewers routinely round to $0.746\ \text{kW}$) and $1\ \text{kWh} = 3{,}600\ \text{kJ} = 3.6 \times 10^6\ \text{J}$ *(AERC Day 24, p. 1)*.

> [!example] Worked Example 10. Winch hoisting power and energy consumed (AERC Day 24 Work #3)
> A winch lifts a mass of $1{,}600\ \text{kg}$ vertically through a height of $25\ \text{m}$ in $30\ \text{s}$. If the mechanical efficiency of the winch is $60\%$, calculate the useful output power, the electrical input power, and the total energy consumed in $\text{kWh}$ *(AERC Day 24, p. 4)*.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; constant hoisting speed ($\Delta T = 0$); $1\ \text{kWh} = 3{,}600\ \text{kJ}$.
>
> **Step 1. Compute useful output work and output power.**
>
> $$U_{\text{out}} = mgh = (1{,}600\ \text{kg})(9.81\ \text{m/s}^2)(25\ \text{m}) = 392{,}400\ \text{J} = 392.40\ \text{kJ}$$
>
> $$P_{\text{out}} = \frac{U_{\text{out}}}{t} = \frac{392.40\ \text{kJ}}{30\ \text{s}} = 13.080\ \text{kW}$$
>
> **Step 2. Divide by efficiency to find input power and input energy.**
>
> $$P_{\text{in}} = \frac{P_{\text{out}}}{\eta} = \frac{13.080\ \text{kW}}{0.60} = 21.800\ \text{kW}$$
>
> $$E_{\text{in}} = \frac{U_{\text{out}}}{\eta} = \frac{392.40\ \text{kJ}}{0.60} = 654.00\ \text{kJ}$$
>
> **Step 3. Convert energy consumed to $\text{kWh}$.**
>
> $$E_{\text{in}} = \frac{654.00\ \text{kJ}}{3{,}600\ \text{kJ/kWh}} = 0.18167\ \text{kWh}$$
>
> > [!success] Answer
> > $P_{\text{out}} = \mathbf{13.08\ \text{kW}}$, $P_{\text{in}} = \mathbf{21.80\ \text{kW}}$, and energy consumed $E_{\text{in}} = \mathbf{0.1817\ \text{kWh}}$.

> [!example] Worked Example 11. Connected two-block system with spring and friction
> Block $A$ ($m_A = 15\ \text{kg}$) rests on a rough horizontal table ($\mu_k = 0.20$) and is attached on the left to an initially unstretched horizontal spring of stiffness $k = 120\ \text{N/m}$ (Figure 3B). A light cord passes from $A$ over a smooth corner pulley to hanging block $B$ ($m_B = 10\ \text{kg}$). The system is released from rest. Determine (a) the speed of the blocks after $B$ descends $s = 0.50\ \text{m}$, and (b) the maximum descent $s_{\max}$ before the system momentarily stops *(Hibbeler Sec. 14.3 style)*.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; single inextensible cord means $s_A = s_B = s$ and $v_A = v_B = v$; internal cord tensions do zero net work.
>
> **Step 1. Compute each external work term for $s = 0.50\ \text{m}$.**
>
> $$U_{\text{grav}} = +m_B g s = (10\ \text{kg})(9.81\ \text{m/s}^2)(0.50\ \text{m}) = +49.050\ \text{J}$$
>
> $$U_{\text{fric}} = -\mu_k m_A g s = -(0.20)(15\ \text{kg})(9.81\ \text{m/s}^2)(0.50\ \text{m}) = -14.715\ \text{J}$$
>
> $$U_{\text{spring}} = -\frac{1}{2}k s^2 = -\frac{1}{2}(120\ \text{N/m})(0.50\ \text{m})^2 = -15.000\ \text{J}$$
>
> $$\sum U_{1\to 2} = 49.050 - 14.715 - 15.000 = +19.335\ \text{J}$$
>
> **Step 2. Apply system work-energy ($T_1 = 0$) to find $v$.**
>
> $$0 + \sum U_{1\to 2} = \frac{1}{2}(m_A + m_B)v^2$$
>
> $$v = \sqrt{\frac{2(19.335\ \text{J})}{15\ \text{kg} + 10\ \text{kg}}} = \sqrt{1.5468\ \text{m}^2/\text{s}^2} = 1.244\ \text{m/s}$$
>
> **Step 3. Find maximum descent $s_{\max}$ by setting $T_2 = 0$ ($\sum U_{1\to 2} = 0$).**
>
> $$(m_B - \mu_k m_A)g s_{\max} - \frac{1}{2}k s_{\max}^2 = 0$$
>
> $$s_{\max} = \frac{2(m_B - \mu_k m_A)g}{k} = \frac{2[10 - 0.20(15)](9.81)}{120}\ \text{m} = 1.1445\ \text{m}$$
>
> > [!success] Answer
> > (a) Speed at $s = 0.50\ \text{m}$: $v = \mathbf{1.24\ \text{m/s}}$; (b) maximum descent: $s_{\max} = \mathbf{1.14\ \text{m}}$.


---

## 4. Conservative forces, potential energy, and conservation of mechanical energy

Some forces depend strictly on position and return every joule of work done against them when the particle retraces its path. Gravity and ideal linear springs belong to this class, whereas dry friction and fluid drag dissipate mechanical energy along the path. Separating conservative work into a scalar **potential energy function** $V$ turns path integrals into simple endpoint differences *(Hibbeler Sec. 14.5 to 14.6; Meriam & Kraige Sec. 3/7)*.

> [!info] Conservative Force and Potential Energy ($V$)
> A force $\mathbf{F}$ is **conservative** if the work it does between two positions is independent of the path taken and depends only on the endpoints. Every conservative force can be written as the negative gradient of a scalar potential energy function $V(x, y, z)$:
>
> $$\mathbf{F} = -\nabla V = -\left(\frac{\partial V}{\partial x}\mathbf{i} + \frac{\partial V}{\partial y}\mathbf{j} + \frac{\partial V}{\partial z}\mathbf{k}\right), \qquad U_{1\to 2}^{\text{cons}} = V_1 - V_2$$
>
> Common mechanical potential energies: gravitational $V_g = mgy$ (measured above an arbitrary horizontal datum) and elastic spring $V_e = \dfrac{1}{2}ks^2$ (always nonnegative, whether stretched or compressed).
>
> *(Hibbeler Sec. 14.5; Meriam & Kraige Sec. 3/7)*

### 4.1 Energy conservation coupled with $n$-$t$ kinetics

Substituting $U_{1\to 2} = (V_1 - V_2) + U_{1\to 2}^{\text{nc}}$ into the Principle of Work and Energy yields the general mechanical energy balance *(Hibbeler Sec. 14.6)*:

$$T_1 + V_1 + U_{1\to 2}^{\text{nc}} = T_2 + V_2$$

When non-conservative forces (such as dry friction or external motors) do zero work ($U_{1\to 2}^{\text{nc}} = 0$), total mechanical energy is conserved: $T_1 + V_1 = T_2 + V_2$.

A classic board-exam pairing combines **Conservation of Energy** with **$n$-$t$ Equations of Motion**: energy conservation delivers the speed $v_2$ at any height along a curved track without integrating the track's changing slope, and substituting $v_2^2$ directly into $\sum F_n = mv_2^2/\rho$ yields the track's normal reaction $N$ at that point.

![[dyn-2-04-energy-conservation-track.webp|480]]
*Left: spring-launched collar traveling around a vertical circular track (Example 12). Right: mechanical energy budget showing spring potential energy $V_e$ converting into gravitational potential $V_g$ and kinetic energy $T$.*

> [!example] Worked Example 12. Spring-launched collar on a vertical circular track
> A $2.0\ \text{kg}$ collar is pressed against a horizontal spring ($k = 800\ \text{N/m}$) by $\delta = 0.40\ \text{m}$ and released from rest on a smooth track that enters a vertical circular loop of radius $R = 0.80\ \text{m}$ (Figure 4). Determine (a) the speed of the collar at the top of the loop (State 2) and (b) the normal force exerted by the track on the collar at the top *(Hibbeler Sec. 14.6 style)*.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; smooth track ($U_{1\to 2}^{\text{nc}} = 0$); horizontal datum $y = 0$ at the bottom of the loop so $y_1 = 0$ and $y_2 = 2R = 1.60\ \text{m}$.
>
> **Step 1. Compute initial and final potential energies.**
>
> $$V_{e1} = \frac{1}{2}k\delta^2 = \frac{1}{2}(800\ \text{N/m})(0.40\ \text{m})^2 = 64.00\ \text{J}, \qquad V_{g1} = 0, \qquad T_1 = 0$$
>
> $$V_{g2} = mgy_2 = (2.0\ \text{kg})(9.81\ \text{m/s}^2)(1.60\ \text{m}) = 31.392\ \text{J}, \qquad V_{e2} = 0$$
>
> **Step 2. Apply conservation of mechanical energy to find $v_{\text{top}}$.**
>
> $$T_1 + V_1 = T_2 + V_2 \implies 64.00\ \text{J} = \frac{1}{2}(2.0\ \text{kg})v_{\text{top}}^2 + 31.392\ \text{J}$$
>
> $$T_2 = 64.00\ \text{J} - 31.392\ \text{J} = 32.608\ \text{J}$$
>
> $$v_{\text{top}} = \sqrt{\frac{2(32.608\ \text{J})}{2.0\ \text{kg}}} = 5.710\ \text{m/s}$$
>
> **Step 3. Apply $\sum F_n = mv_{\text{top}}^2/R$ at the top of the loop (downward positive).**
>
> $$N_{\text{top}} + mg = \frac{mv_{\text{top}}^2}{R}$$
>
> $$N_{\text{top}} = \frac{(2.0\ \text{kg})(5.710\ \text{m/s})^2}{0.80\ \text{m}} - (2.0\ \text{kg})(9.81\ \text{m/s}^2) = 81.52\ \text{N} - 19.62\ \text{N} = 61.90\ \text{N}$$
>
> Because $N_{\text{top}} > 0$, the collar remains pressed firmly against the outer track wall at the crest.
>
> > [!success] Answer
> > (a) $v_{\text{top}} = \mathbf{5.71\ \text{m/s}}$; (b) track normal force $N_{\text{top}} = \mathbf{61.9\ \text{N}}$ (downward).

> [!example] Worked Example 13. Multi-stage path with friction and bumper spring
> A $5.0\ \text{kg}$ block is released from rest at height $h = 3.0\ \text{m}$ on a smooth curved ramp, slides across a $4.0\ \text{m}$ horizontal rough patch ($\mu_k = 0.25$), and then strikes a smooth horizontal bumper spring of stiffness $k = 600\ \text{N/m}$. Determine the maximum compression $x_{\max}$ of the bumper spring.
>
> **Basis:** $g = 9.81\ \text{m/s}^2$; datum $y = 0$ on the horizontal flat; $v_1 = 0$ at release and $v_2 = 0$ at maximum spring compression.
>
> **Step 1. Evaluate initial potential energy and friction work across the rough patch.**
>
> $$V_{g1} = mgh = (5.0\ \text{kg})(9.81\ \text{m/s}^2)(3.0\ \text{m}) = 147.15\ \text{J}$$
>
> $$U_{1\to 2}^{\text{nc}} = -\mu_k mg d = -(0.25)(5.0\ \text{kg})(9.81\ \text{m/s}^2)(4.0\ \text{m}) = -49.05\ \text{J}$$
>
> **Step 2. Apply $T_1 + V_1 + U_{1\to 2}^{\text{nc}} = T_2 + V_2$ directly between release and full compression.**
>
> $$0 + 147.15\ \text{J} - 49.05\ \text{J} = 0 + \frac{1}{2}(600\ \text{N/m})x_{\max}^2$$
>
> $$98.10\ \text{J} = (300\ \text{N/m})x_{\max}^2 \implies x_{\max} = \sqrt{\frac{98.10}{300}}\ \text{m} = 0.5718\ \text{m}$$
>
> > [!success] Answer
> > Maximum bumper spring compression: $x_{\max} = \mathbf{0.572\ \text{m}}$ ($572\ \text{mm}$).

---

## 5. Linear impulse, momentum, and 2D oblique central impact

While work-energy integrates $\sum \mathbf{F} = m\mathbf{a}$ over displacement, integrating Newton's Second Law over **time** directly connects force, time, and velocity *(Capote & Mandawe p. 370; Hibbeler Sec. 15.1)*:

$$m\mathbf{v}_1 + \sum \int_{t_1}^{t_2} \mathbf{F}\,dt = m\mathbf{v}_2$$

Unlike work-energy (a scalar equation), the **Principle of Linear Impulse and Momentum** is a **vector** equation that separates cleanly into independent $x$, $y$, and $z$ components.

### 5.1 Conservation of linear momentum and direct impact

For a system of colliding particles during a brief impact interval $\Delta t$, internal contact forces are equal and opposite (Newton's Third Law) and cancel out of the system impulse sum. When external impulses are zero or negligible compared to the huge impulsive contact force, total linear momentum is conserved *(AERC Day 24, p. 2; Capote & Mandawe p. 371)*:

$$\sum m_i \mathbf{v}_{i1} = \sum m_i \mathbf{v}_{i2}$$

Recall from [[Work, Energy, Power, and Linear Momentum]] Section 4.1 that the **coefficient of restitution** $e$ quantifies the ratio of relative separation speed to relative approach speed along the line of impact:

$$e = \frac{(v_{B2})_n - (v_{A2})_n}{(v_{A1})_n - (v_{B1})_n}, \qquad 0 \le e \le 1$$

- $e = 1$: **perfectly elastic** impact (kinetic energy conserved).
- $0 < e < 1$: **inelastic** impact (partial kinetic energy lost to deformation and heat).
- $e = 0$: **perfectly plastic** (completely inelastic) impact; the bodies couple and move at a single common velocity $v_f$.

> [!example] Worked Example 14. Railcar coupling and inelastic collision energy (AERC Day 24 Impulse #1 and #2)
> **(a)** A $60\text{-ton}$ railcar moving at $1.0\ \text{mi/h}$ couples instantaneously with a stationary $40\text{-ton}$ railcar. What is the common speed of the coupled cars?
> **(b)** Two particles of mass $10\ \text{g}$ each move in the same direction with velocities $10\ \text{m/s}$ and $100\ \text{m/s}$, collide, and stick together. Determine the kinetic energy of the system after the collision and the energy lost *(AERC Day 24, p. 4)*.
>
> **Basis:** Perfectly plastic impacts ($e = 0$); horizontal track with negligible external impulse during coupling; consistent mass units cancel in part (a).
>
> **Step 1. Solve part (a) by conservation of linear momentum.**
>
> $$m_1 v_1 + m_2 v_2 = (m_1 + m_2) v_f$$
>
> $$(60\ \text{ton})(1.0\ \text{mi/h}) + (40\ \text{ton})(0) = (60 + 40\ \text{ton}) v_f$$
>
> $$v_f = \frac{60}{100}\ \text{mi/h} = 0.60\ \text{mi/h}$$
>
> **Step 2. Solve part (b) for common velocity $v_f$ and post-impact kinetic energy.**
> Converting mass: $m_1 = m_2 = 10\ \text{g} = 0.010\ \text{kg}$. Taking both initial velocities in the same positive direction:
>
> $$v_f = \frac{m_1 v_1 + m_2 v_2}{m_1 + m_2} = \frac{(0.010\ \text{kg})(10\ \text{m/s}) + (0.010\ \text{kg})(100\ \text{m/s})}{0.020\ \text{kg}} = 55.0\ \text{m/s}$$
>
> $$T_2 = \frac{1}{2}(m_1 + m_2)v_f^2 = \frac{1}{2}(0.020\ \text{kg})(55.0\ \text{m/s})^2 = 30.25\ \text{J}$$
>
> $$T_1 = \frac{1}{2}(0.010)(10)^2 + \frac{1}{2}(0.010)(100)^2 = 0.50\ \text{J} + 50.00\ \text{J} = 50.50\ \text{J}$$
>
> $$\Delta T_{\text{loss}} = T_1 - T_2 = 50.50\ \text{J} - 30.25\ \text{J} = 20.25\ \text{J}$$
>
> > [!success] Answer
> > (a) Coupled railcar speed $v_f = \mathbf{0.60\ \text{mi/h}}$ (option C); (b) post-collision kinetic energy $T_2 = \mathbf{30.25\ \text{J}}$ (matches board option $30.2\ \text{J}$)[^aerc-imp2], with $20.25\ \text{J}$ dissipated.

### 5.2 2D oblique central impact of two smooth bodies

When two smooth spheres or disks collide at an angle, their velocities do not lie along the line joining their centers. Resolving every velocity onto two perpendicular axes reduces the 2D collision to four simple scalar equations *(Hibbeler Sec. 15.4; Meriam & Kraige Sec. 3/12)*:

1. **Line of impact ($n$-axis):** connects the mass centers at contact. All impulsive contact forces act strictly along this axis.
2. **Plane of contact ($t$-axis):** tangent to both surfaces at the contact point. For smooth (frictionless) bodies, **zero impulsive force** acts along $t$.

Because no force acts along $t$ on either body individually, **each body conserves its own tangential velocity component** while the system conserves normal momentum and obeys restitution along $n$:

$$(v_{A2})_t = (v_{A1})_t, \qquad (v_{B2})_t = (v_{B1})_t$$

$$m_A (v_{A1})_n + m_B (v_{B1})_n = m_A (v_{A2})_n + m_B (v_{B2})_n, \qquad (v_{B2})_n - (v_{A2})_n = e\big[(v_{A1})_n - (v_{B1})_n\big]$$

![[dyn-2-05-oblique-impact-geometry.webp|480]]
*Two-dimensional oblique central impact of smooth disks $A$ and $B$ decomposed into the line of impact ($n$) and plane of contact ($t$) before and after collision (Example 15).*

> [!example] Worked Example 15. 2D oblique central impact of two smooth disks
> Two smooth disks slide on a frictionless horizontal plane and undergo oblique central impact (Figure 5). Disk $A$ ($m_A = 2.0\ \text{kg}$) approaches at $v_{A1} = 6.0\ \text{m/s}$ directed $30^\circ$ above the $+n$ line of impact. Disk $B$ ($m_B = 3.0\ \text{kg}$) approaches at $v_{B1} = 4.0\ \text{m/s}$ directed $120^\circ$ from the $+n$ axis ($60^\circ$ above $-n$). If $e = 0.75$, find the magnitude and direction of each disk's velocity after impact and the percentage of kinetic energy lost *(Hibbeler Sec. 15.4 style)*.
>
> **Basis:** Smooth disks ($\sum F_t = 0$ on each disk); $+n$ points right from $A$ to $B$, $+t$ points upward along the plane of contact.
>
> **Step 1. Resolve initial velocities into $n$ and $t$ components.**
>
> $$(v_{A1})_n = 6.0\cos 30^\circ = +5.196\ \text{m/s}, \qquad (v_{A1})_t = 6.0\sin 30^\circ = +3.000\ \text{m/s}$$
>
> $$(v_{B1})_n = 4.0\cos 120^\circ = -2.000\ \text{m/s}, \qquad (v_{B1})_t = 4.0\sin 120^\circ = +3.464\ \text{m/s}$$
>
> **Step 2. Keep tangential components unchanged.**
>
> $$(v_{A2})_t = +3.000\ \text{m/s}, \qquad (v_{B2})_t = +3.464\ \text{m/s}$$
>
> **Step 3. Solve the two linear equations along the $n$-axis.**
> Normal momentum conservation:
>
> $$(2.0)(5.196) + (3.0)(-2.000) = 2.0(v_{A2})_n + 3.0(v_{B2})_n \implies 2(v_{A2})_n + 3(v_{B2})_n = 4.392$$
>
> Coefficient of restitution:
>
> $$(v_{B2})_n - (v_{A2})_n = 0.75\big[5.196 - (-2.000)\big] = 5.397 \implies (v_{B2})_n = (v_{A2})_n + 5.397$$
>
> Substituting $(v_{B2})_n$ into the momentum equation:
>
> $$5(v_{A2})_n + 3(5.397) = 4.392 \implies (v_{A2})_n = \frac{4.392 - 16.191}{5} = -2.360\ \text{m/s}$$
>
> $$(v_{B2})_n = -2.360 + 5.397 = +3.037\ \text{m/s}$$
>
> **Step 4. Recombine magnitudes, angles, and kinetic energy loss.**
>
> $$v_{A2} = \sqrt{(-2.360)^2 + (3.000)^2} = 3.817\ \text{m/s}, \qquad \theta_{A2} = \text{atan2}(3.000, -2.360) = 128.2^\circ$$
>
> $$v_{B2} = \sqrt{(3.037)^2 + (3.464)^2} = 4.607\ \text{m/s}, \qquad \theta_{B2} = \text{atan2}(3.464, 3.037) = 48.8^\circ$$
>
> $$T_1 = \frac{1}{2}(2.0)(6.0)^2 + \frac{1}{2}(3.0)(4.0)^2 = 36.0 + 24.0 = 60.00\ \text{J}$$
>
> $$T_2 = \frac{1}{2}(2.0)(3.817)^2 + \frac{1}{2}(3.0)(4.607)^2 = 14.57 + 31.84 = 46.41\ \text{J}$$
>
> $$\text{Energy lost} = \frac{60.00 - 46.41}{60.00} \times 100\% = 22.66\%$$
>
> > [!success] Answer
> > $v_{A2} = \mathbf{3.82\ \text{m/s}}$ at $\mathbf{128.2^\circ}$; $v_{B2} = \mathbf{4.61\ \text{m/s}}$ at $\mathbf{48.8^\circ}$; kinetic energy lost = $\mathbf{13.59\ \text{J}}$ ($\mathbf{22.7\%}$).

### 5.3 Steady fluid-stream momentum (stationary and moving vanes)

When a continuous stream of water, steam, or air strikes a turbine blade or pipe bend at a steady mass flow rate $\dot{m} = \rho A v$, applying the impulse-momentum principle to a control volume enclosing the stream yields the resultant external force $\sum \mathbf{F}$ that the solid boundary exerts **on the fluid** *(Hibbeler Sec. 15.8; Meriam & Kraige Sec. 4/7; Capote & Mandawe pp. 474 to 475)*:

$$\sum \mathbf{F}_{\text{on fluid}} = \dot{m}(\mathbf{v}_{\text{out}} - \mathbf{v}_{\text{in}})$$

By Newton's Third Law, the force exerted **by the fluid jet on the vane** is equal and opposite: $\mathbf{F}_{\text{on vane}} = \dot{m}(\mathbf{v}_{\text{in}} - \mathbf{v}_{\text{out}})$. If a single vane translates away from the jet at speed $u$ along the jet axis, the jet overtakes the vane at relative speed $v_{\text{rel}} = v_j - u$, reducing both the velocity change and the intercepted mass flow rate to $\dot{m}_{\text{rel}} = \rho A(v_j - u)$ (for a series of Pelton buckets on a wheel, every drop hits a bucket so $\dot{m} = \rho A v_j$ remains unchanged; this distinction returns in [[Fluid Machineries Overview|Fluid Machineries]]).

> [!example] Worked Example 16. Steady water jet striking a stationary and moving curved vane
> A horizontal water jet ($\rho = 1{,}000\ \text{kg/m}^3$) with cross-sectional area $A = 0.0020\ \text{m}^2$ and velocity $v_j = 20\ \text{m/s}$ strikes a smooth curved vane that deflects the jet upward by $60^\circ$. Determine (a) the horizontal and vertical forces exerted by the jet on the vane when stationary, and (b) the horizontal thrust and power developed if a single vane moves in the $+x$ direction at $u = 5.0\ \text{m/s}$ *(Hibbeler Sec. 15.8; Capote & Mandawe pp. 474 to 475)*.
>
> **Basis:** Steady incompressible frictionless flow ($v_{\text{out}} = v_{\text{in}}$ relative to vane); $+x$ rightward, $+y$ upward.
>
> **Step 1. Solve part (a) for the stationary vane.**
>
> $$\dot{m} = \rho A v_j = (1{,}000\ \text{kg/m}^3)(0.0020\ \text{m}^2)(20\ \text{m/s}) = 40.0\ \text{kg/s}$$
>
> $$F_x = \dot{m}(v_{\text{in},x} - v_{\text{out},x}) = (40.0\ \text{kg/s})(20 - 20\cos 60^\circ)\ \text{m/s} = (40.0)(10.0)\ \text{N} = +400.0\ \text{N}$$
>
> $$F_y = \dot{m}(v_{\text{in},y} - v_{\text{out},y}) = (40.0\ \text{kg/s})(0 - 20\sin 60^\circ)\ \text{m/s} = -692.8\ \text{N}$$
>
> $$|\mathbf{F}| = \sqrt{400.0^2 + (-692.8)^2} = 800.0\ \text{N}$$
>
> **Step 2. Solve part (b) for the single moving vane ($u = 5.0\ \text{m/s}$).**
>
> $$v_{\text{rel}} = v_j - u = 20\ \text{m/s} - 5.0\ \text{m/s} = 15.0\ \text{m/s}$$
>
> $$\dot{m}_{\text{rel}} = \rho A v_{\text{rel}} = (1{,}000\ \text{kg/m}^3)(0.0020\ \text{m}^2)(15.0\ \text{m/s}) = 30.0\ \text{kg/s}$$
>
> $$F_{x,\text{moving}} = \dot{m}_{\text{rel}} v_{\text{rel}}(1 - \cos 60^\circ) = (30.0\ \text{kg/s})(15.0\ \text{m/s})(0.50) = 225.0\ \text{N}$$
>
> $$P = F_{x,\text{moving}} u = (225.0\ \text{N})(5.0\ \text{m/s}) = 1{,}125\ \text{W} = 1.125\ \text{kW}$$
>
> > [!success] Answer
> > (a) Stationary vane: $F_x = \mathbf{400\ \text{N}}$ (right), $F_y = \mathbf{-693\ \text{N}}$ (down), $|\mathbf{F}| = \mathbf{800\ \text{N}}$; (b) moving single vane: $F_x = \mathbf{225\ \text{N}}$ and $P = \mathbf{1.125\ \text{kW}}$.

---

## 6. Angular impulse, angular momentum, and 3D particle kinetics

Just as force has a moment $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$ about a fixed reference point $O$, linear momentum $m\mathbf{v}$ has a moment called **angular momentum** *(Capote & Mandawe pp. 370 to 371; Hibbeler Sec. 15.5 to 15.7)*.

> [!info] Angular Momentum ($\mathbf{H}_O$) and Angular Impulse
> The **angular momentum** of a particle about a fixed point $O$ is the moment of its linear momentum about $O$:
>
> $$\mathbf{H}_O = \mathbf{r} \times m\mathbf{v} = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ r_x & r_y & r_z \\ mv_x & mv_y & mv_z \end{vmatrix}$$
>
> In 2D planar motion, the scalar magnitude is $H_O = d\,(mv) = mr v\sin\phi = mr^2\dot{\theta}$ (counterclockwise positive), where $d$ is the perpendicular lever arm from $O$ to the velocity line of action.
>
> Units: $\text{kg}\cdot\text{m}^2/\text{s}$ ($\text{N}\cdot\text{m}\cdot\text{s}$) or $\text{slug}\cdot\text{ft}^2/\text{s}$ ($\text{lb}_f\cdot\text{ft}\cdot\text{s}$).
>
> *(Capote & Mandawe p. 371; Hibbeler Sec. 15.5)*

### 6.1 Moment-angular momentum relation and central-force motion

Differentiating $\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$ with respect to time gives $\dot{\mathbf{H}}_O = (\mathbf{v} \times m\mathbf{v}) + (\mathbf{r} \times m\mathbf{a})$. Because $\mathbf{v} \times \mathbf{v} = \mathbf{0}$ and $m\mathbf{a} = \sum \mathbf{F}$, the result is the rotational counterpart of Newton's Second Law *(Hibbeler Sec. 15.6)*:

$$\sum \mathbf{M}_O = \dot{\mathbf{H}}_O = \frac{d\mathbf{H}_O}{dt}$$

Integrating from $t_1$ to $t_2$ gives the **Principle of Angular Impulse and Momentum**:

$$(\mathbf{H}_O)_1 + \sum \int_{t_1}^{t_2} \mathbf{M}_O\,dt = (\mathbf{H}_O)_2$$

A **central force** always points directly toward or away from a fixed center $O$ (such as a cord passing through a center hole, or planetary gravity toward the Sun). Because its line of action passes through $O$, its moment is identically zero ($\sum \mathbf{M}_O = \mathbf{0}$), so **angular momentum is strictly conserved**:

$$(\mathbf{H}_O)_1 = (\mathbf{H}_O)_2 \implies r_1 v_1 \sin\phi_1 = r_2 v_2 \sin\phi_2$$

> [!tip] Quick fact
> When a tethered mass on a smooth table is pulled inward to half its radius ($r_2 = r_1/2$), angular momentum conservation doubles its speed ($v_2 = 2v_1$), quadruples its kinetic energy ($T_2 = 4T_1$), and increases the cord tension by a factor of **eight** ($T_{\text{cord},2} = mv_2^2/r_2 = 8\,T_{\text{cord},1}$). The extra kinetic energy comes from the positive mechanical work done by the person pulling the cord inward.

![[dyn-2-06-angular-momentum-3d-kinetics.webp|480]]
*Left: central-force conservation of angular momentum as a tethered puck is pulled from $r_1 = 0.60\ \text{m}$ to $r_2 = 0.30\ \text{m}$ (Example 17). Right: 3D trajectory showing $\mathbf{r}$, $m\mathbf{v}$, $\mathbf{F} = m\mathbf{a}$, and $\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$ at $t = 2\ \text{s}$ (Example 18).*

> [!example] Worked Example 17. Tethered puck pulled through a central hole
> A $0.80\ \text{kg}$ puck moves on a smooth horizontal table in a circle of radius $r_1 = 0.60\ \text{m}$ at speed $v_1 = 2.0\ \text{m/s}$, tethered by a cord passing through a smooth hole $O$ (Figure 6A). The cord is slowly pulled downward until the puck orbits at radius $r_2 = 0.30\ \text{m}$. Find (a) the new speed $v_2$, (b) the cord tensions $T_1$ and $T_2$, and (c) the work done by the pulling force *(Hibbeler Sec. 15.7 style)*.
>
> **Basis:** Smooth horizontal table; cord tension passes through $O$ ($\sum M_O = 0$); circular orbits have $\phi_1 = \phi_2 = 90^\circ$.
>
> **Step 1. Apply conservation of angular momentum about $O$ to find $v_2$.**
>
> $$m r_1 v_1 = m r_2 v_2 \implies v_2 = v_1 \frac{r_1}{r_2} = (2.0\ \text{m/s})\left(\frac{0.60\ \text{m}}{0.30\ \text{m}}\right) = 4.00\ \text{m/s}$$
>
> **Step 2. Compute cord tensions at $r_1$ and $r_2$ from radial kinetics.**
>
> $$T_1 = \frac{m v_1^2}{r_1} = \frac{(0.80\ \text{kg})(2.0\ \text{m/s})^2}{0.60\ \text{m}} = 5.333\ \text{N}$$
>
> $$T_2 = \frac{m v_2^2}{r_2} = \frac{(0.80\ \text{kg})(4.00\ \text{m/s})^2}{0.30\ \text{m}} = 42.667\ \text{N}$$
>
> **Step 3. Compute pulling work via the Principle of Work and Energy.**
>
> $$U_{\text{pull}} = T_{\text{KE},2} - T_{\text{KE},1} = \frac{1}{2}(0.80\ \text{kg})\big[(4.00\ \text{m/s})^2 - (2.0\ \text{m/s})^2\big] = 0.40(12.0)\ \text{J} = 4.80\ \text{J}$$
>
> > [!success] Answer
> > (a) $v_2 = \mathbf{4.00\ \text{m/s}}$; (b) $T_1 = \mathbf{5.33\ \text{N}}$, $T_2 = \mathbf{42.7\ \text{N}}$ ($8\times$ increase); (c) $U_{\text{pull}} = \mathbf{4.80\ \text{J}}$.

### 6.2 Three-dimensional particle kinetics

In general 3D motion, forces, moments, and angular momentum are full spatial vectors governed simultaneously by $\sum \mathbf{F} = m\mathbf{a}$ and $\sum \mathbf{M}_O = \mathbf{r} \times \sum \mathbf{F} = \dot{\mathbf{H}}_O$ *(Hibbeler Sec. 13.4, 15.6; Meriam & Kraige Sec. 3/4, 3/10)*. Whenever position $\mathbf{r}(t) = x(t)\mathbf{i} + y(t)\mathbf{j} + z(t)\mathbf{k}$ is given, differentiate twice to obtain $\mathbf{v}$ and $\mathbf{a}$, multiply by $m$ for the resultant force $\mathbf{F}$, and evaluate cross products directly using $3 \times 3$ determinants.

> [!example] Worked Example 18. 3D particle kinetics: force, angular momentum, and moment
> A $2.0\ \text{kg}$ particle travels along the 3D space curve $\mathbf{r}(t) = (3t)\mathbf{i} + (2t^2)\mathbf{j} + (t^3)\mathbf{k}\ \text{m}$, where $t$ is in seconds (Figure 6B). At $t = 2.0\ \text{s}$, determine (a) the resultant force vector $\mathbf{F}$ and its magnitude, (b) the angular momentum $\mathbf{H}_O$ about the origin $O$, and (c) the resultant moment $\mathbf{M}_O = \dot{\mathbf{H}}_O$ about $O$.
>
> **Basis:** Inertial 3D Cartesian frame; all coordinates in meters, time in seconds.
>
> **Step 1. Evaluate $\mathbf{r}$, $\mathbf{v}$, and $\mathbf{a}$ at $t = 2.0\ \text{s}$.**
>
> $$\mathbf{r}(2) = 6\mathbf{i} + 8\mathbf{j} + 8\mathbf{k}\ \text{m}$$
>
> $$\mathbf{v}(t) = 3\mathbf{i} + 4t\mathbf{j} + 3t^2\mathbf{k} \implies \mathbf{v}(2) = 3\mathbf{i} + 8\mathbf{j} + 12\mathbf{k}\ \text{m/s}$$
>
> $$\mathbf{a}(t) = 4\mathbf{j} + 6t\mathbf{k} \implies \mathbf{a}(2) = 0\mathbf{i} + 4\mathbf{j} + 12\mathbf{k}\ \text{m/s}^2$$
>
> **Step 2. Compute resultant force $\mathbf{F} = m\mathbf{a}$.**
>
> $$\mathbf{F}(2) = (2.0\ \text{kg})(4\mathbf{j} + 12\mathbf{k}\ \text{m/s}^2) = 8\mathbf{j} + 24\mathbf{k}\ \text{N}$$
>
> $$|\mathbf{F}| = \sqrt{0^2 + 8^2 + 24^2} = \sqrt{640} = 25.30\ \text{N}$$
>
> **Step 3. Compute angular momentum $\mathbf{H}_O = \mathbf{r} \times (m\mathbf{v})$.**
> Linear momentum is $m\mathbf{v}(2) = 6\mathbf{i} + 16\mathbf{j} + 24\mathbf{k}\ \text{kg}\cdot\text{m/s}$:
>
> $$\mathbf{H}_O = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 6 & 8 & 8 \\ 6 & 16 & 24 \end{vmatrix} = (192 - 128)\mathbf{i} - (144 - 48)\mathbf{j} + (96 - 48)\mathbf{k} = 64\mathbf{i} - 96\mathbf{j} + 48\mathbf{k}\ \text{kg}\cdot\text{m}^2/\text{s}$$
>
> $$|\mathbf{H}_O| = \sqrt{64^2 + (-96)^2 + 48^2} = \sqrt{15{,}616} = 124.96\ \text{kg}\cdot\text{m}^2/\text{s}$$
>
> **Step 4. Compute resultant moment $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$.**
>
> $$\mathbf{M}_O = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 6 & 8 & 8 \\ 0 & 8 & 24 \end{vmatrix} = (192 - 64)\mathbf{i} - (144 - 0)\mathbf{j} + (48 - 0)\mathbf{k} = 128\mathbf{i} - 144\mathbf{j} + 48\mathbf{k}\ \text{N}\cdot\text{m}$$
>
> $$|\mathbf{M}_O| = \sqrt{128^2 + (-144)^2 + 48^2} = \sqrt{39{,}424} = 198.55\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $\mathbf{F} = \mathbf{8\mathbf{j} + 24\mathbf{k}\ \text{N}}$ ($25.3\ \text{N}$); (b) $\mathbf{H}_O = \mathbf{64\mathbf{i} - 96\mathbf{j} + 48\mathbf{k}\ \text{kg}\cdot\text{m}^2/\text{s}}$ ($125.0\ \text{kg}\cdot\text{m}^2/\text{s}$); (c) $\mathbf{M}_O = \mathbf{128\mathbf{i} - 144\mathbf{j} + 48\mathbf{k}\ \text{N}\cdot\text{m}}$ ($198.6\ \text{N}\cdot\text{m}$).

---

## 7. Self-checks

> [!question]- 1. A truck traveling forward at $72\ \text{km/h}$ slams on its brakes and decelerates uniformly. In D'Alembert's dynamic equilibrium diagram, which way does the reversed effective force ($\mathbf{F}_{\text{REF}}$) point?
> > [!success]- Answer
> > **Forward** (in the same direction as the truck's motion). Because the truck is decelerating, its acceleration vector $\mathbf{a}$ points backward, so $\mathbf{F}_{\text{REF}} = -m\mathbf{a}$ points forward. That is why unsecured cargo slides forward against the cab wall during hard braking.

> [!question]- 2. A block slides down a rough incline of angle $\theta$ with kinetic friction coefficient $\mu_k$. If you double the mass of the block without changing $\theta$ or $\mu_k$, how does its downward acceleration change?
> > [!success]- Answer
> > **It does not change.** From $a = g(\sin\theta - \mu_k\cos\theta)$, mass cancels out of every term when only gravity and dry Coulomb friction act.

> [!question]- 3. Two solid cylinders have the same mass $m$ and outer radius $R$: one is solid ($I_G = \frac{1}{2}mR^2$) and one is a thin-walled hollow ring ($I_G = mR^2$). Both spin at the same angular speed $\omega$. Which carries more kinetic energy, and by what ratio?
> > [!success]- Answer
> > The **thin-walled hollow ring** carries **twice** as much rotational kinetic energy ($T_{\text{ring}} / T_{\text{solid}} = I_{\text{ring}} / I_{\text{solid}} = 2$), because all of its mass sits at the maximum radius $R$.

> [!question]- 4. In a connected two-block pulley problem, why can you apply the Principle of Work and Energy to the entire system without ever solving for the cord tension $T$?
> > [!success]- Answer
> > Because the cord is inextensible, the positive work done by tension on one block is equal in magnitude and opposite in sign to the negative work done by tension on the other block (even with movable pulleys: $2T \cdot s_A = T \cdot 2s_A = T \cdot s_B$). The internal tension work cancels identically.

> [!question]- 5. A spring-launched collar slides around a smooth vertical loop. You need the normal force $N$ at the top of the loop. Why can you not find $N$ using energy conservation alone?
> > [!success]- Answer
> > Because the smooth normal force $N$ is always perpendicular to the collar's velocity and does **zero work** and therefore drops out of the energy equation. You must use energy conservation first to find $v_{\text{top}}$, then substitute $v_{\text{top}}$ into the normal equation of motion $\sum F_n = mv_{\text{top}}^2/R$ to solve for $N$.

> [!question]- 6. During a 2D oblique central impact of two smooth disks with $e = 0.6$, which quantities are conserved and which are not?
> > [!success]- Answer
> > Conserved: (1) total system momentum along the line of impact ($n$-axis), and (2) each disk's **individual** momentum (and velocity) along the plane of contact ($t$-axis). **Not** conserved: total kinetic energy (because $e < 1$, normal-direction kinetic energy is partially dissipated).

> [!question]- 7. A particle moves under a central force directed toward origin $O$ with no other forces acting. Is its linear momentum conserved? Is its angular momentum about $O$ conserved?
> > [!success]- Answer
> > **Linear momentum is not conserved** because the net force $\mathbf{F} \ne \mathbf{0}$ continuously changes the velocity vector's direction (and magnitude). **Angular momentum about $O$ is conserved** because the force passes through $O$, giving zero moment ($\mathbf{M}_O = \mathbf{r} \times \mathbf{F} = \mathbf{0} \implies \dot{\mathbf{H}}_O = \mathbf{0}$).

---

## Board-Exam Solving Guide (Under 3 Minutes)

Every particle kinetics problem links three groups of variables: **Force ($\mathbf{F}$)**, **Displacement ($s$)**, **Velocity ($v$)**, **Acceleration ($a$)**, and **Time ($t$)**. Choose the method that matches what is given and what is asked:

| Given and Unknown | Fastest Method | Core Equation |
|---|---|---|
| Force, mass, acceleration, or instantaneous normal/tension reaction | **Force & Acceleration** (Sec. 1 to 2) | $\sum \mathbf{F} = m\mathbf{a}$ (or $\sum \mathbf{F} + \mathbf{F}_{\text{REF}} = \mathbf{0}$) |
| Force, displacement, height, spring compression, and speed (no time) | **Work & Energy** (Sec. 3 to 4) | $T_1 + \sum U_{1\to 2} = T_2$ or $T_1 + V_1 + U^{\text{nc}} = T_2 + V_2$ |
| Force, time, collisions, restitution $e$, fluid jets, or orbital radii | **Impulse & Momentum** (Sec. 5 to 6) | $m\mathbf{v}_1 + \sum \int \mathbf{F}\,dt = m\mathbf{v}_2$ or $\mathbf{H}_{O1} = \mathbf{H}_{O2}$ |

### Pattern 1: Elevator, incline, or pulley-constrained acceleration
- **Spot it:** Words like *acceleration*, *cable tension*, *distance in the $n$-th second*, or *movable pulley*.
- **3-Minute Steps:** (1) Draw FBD with weight $W$, normal $N$, friction $\mu_k N$, tension $T$. (2) If English units, use $m = W/32.2$; if SI, $m = W/9.81$. (3) Write $\sum F = ma$ (or add $\text{REF} = (W/g)a$ opposite to $\mathbf{a}$). (4) For movable pulleys, differentiate cord length twice to link $a_A$ and $a_B$.
- **Traps & conventions:** Never double-count inertia by putting $\text{REF}$ on the left and $ma$ on the right. In elevator problems, include the passenger's mass in $W_{\text{tot}}$ for cable tension.
- **Sanity check:** Upward acceleration increases cable tension above $W_{\text{tot}}$; downward acceleration decreases it below $W_{\text{tot}}$.

### Pattern 2: Vertical circular loop and banked highway curves
- **Spot it:** *Top/bottom of vertical circle*, *centrifugal force*, *banked curve*, *superelevation*, or *impending skid*.
- **3-Minute Steps:** (1) Convert $\text{km/h} \div 3.6 \to \text{m/s}$, $\text{mph} \times (88/60) \to \text{ft/s}$, or $\text{rpm} \times (2\pi/60) \to \text{rad/s}$. (2) Vertical loop: $T_{\text{top}} = mv^2/R - W$, $T_{\text{bot}} = mv^2/R + W$, $v_{\min} = \sqrt{gR}$. (3) Banked curve: ideal $\tan\theta = v^2/(gR)$; rough outward skid $\tan(\theta + \phi) = v^2/(gR)$ with $\mu = \tan\phi$.
- **Traps & conventions:** Do not confuse $\text{rev/s}$ with $\text{rad/s}$ ($\omega = 2\pi N$). Always keep $g = 32.2\ \text{ft/s}^2$ when $R$ is in feet.
- **Sanity check:** For a rough banked curve, $\tan(\theta + \phi)$ must be larger than $\tan\theta$ for outward skid.

### Pattern 3: Flywheel energy, hoist power, and efficiency
- **Spot it:** *Flywheel*, *rotational kinetic energy*, *winch/hoist*, *efficiency*, *kWh*, or *shaft horsepower*.
- **3-Minute Steps:** (1) Convert $\text{rpm}$ to $\omega = 2\pi N/60$. (2) Compute $T_{\text{rot}} = \frac{1}{2}I\omega^2$ (use solid disk $\frac{1}{2}mR^2$ if $I$ is not given). (3) For hoists, $P_{\text{out}} = mgh/t$, $P_{\text{in}} = P_{\text{out}}/\eta$, and $E_{\text{kWh}} = E_{\text{kJ}}/3{,}600$.
- **Traps & conventions:** Dividing vs. multiplying by $\eta$: input power is always **larger** than useful output power ($P_{\text{in}} = P_{\text{out}}/\eta$).
- **Sanity check:** $1\ \text{kW}$ running for $1\ \text{h}$ is $1\ \text{kWh}$; a $20\ \text{kW}$ winch running for $30\ \text{s}$ uses roughly $20 \times (30/3600) \approx 0.17\ \text{kWh}$.

### Pattern 4: Spring-gravity-friction energy and curved-track reactions
- **Spot it:** *Released from rest*, *compressed spring*, *rough patch*, *maximum compression*, or *normal force at top of loop*.
- **3-Minute Steps:** (1) Pick datum $y = 0$ at the lowest point. (2) Write $T_1 + V_{g1} + V_{e1} + U^{\text{nc}} = T_2 + V_{g2} + V_{e2}$ with $U^{\text{nc}} = -\mu_k N d$. (3) Solve for $v_2$ or $x_{\max}$. (4) If normal force $N$ is asked, plug $v_2^2$ into $\sum F_n = mv_2^2/\rho$.
- **Traps & conventions:** Spring potential energy $\frac{1}{2}ks^2$ is always positive; never forget to square $s$ or convert $\text{mm} \to \text{m}$.
- **Sanity check:** $T_2$ must be nonnegative; if $T_2 < 0$, the body cannot reach State 2.

### Pattern 5: Direct and 2D oblique impact plus fluid jets
- **Spot it:** *Coupled railcars*, *stick together*, *coefficient of restitution $e$*, *oblique collision*, or *water jet on vane*.
- **3-Minute Steps:** (1) Assign a positive sign axis; keep signed velocities. (2) 1D impact: solve $m_1 v_1 + m_2 v_2 = m_1 v_1' + m_2 v_2'$ and $v_2' - v_1' = e(v_1 - v_2)$. (3) 2D oblique: keep $v_{At}$ and $v_{Bt}$ unchanged, solve 1D impact along $n$. (4) Fluid jet: $F_x = \dot{m}(v_{\text{in},x} - v_{\text{out},x})$ with $\dot{m} = \rho A v_{\text{rel}}$.
- **Traps & conventions:** Never conserve kinetic energy in an inelastic collision ($e < 1$); compute $T_2$ directly from post-impact speeds.
- **Sanity check:** Final speed of coupled bodies must lie strictly between $v_1$ and $v_2$; $T_2 \le T_1$ always.

### Pattern 6: Angular momentum and 3D kinetics
- **Spot it:** *Cord pulled through hole*, *central force*, *orbital speed*, or *3D vector $\mathbf{r}(t) = x\mathbf{i} + y\mathbf{j} + z\mathbf{k}$*.
- **3-Minute Steps:** (1) Central force: set $r_1 v_1 \sin\phi_1 = r_2 v_2 \sin\phi_2$ to find $v_2$, then $U = \frac{1}{2}m(v_2^2 - v_1^2)$. (2) 3D vector: differentiate $\mathbf{r}(t)$ for $\mathbf{v}, \mathbf{a}$; compute $\mathbf{F} = m\mathbf{a}$, $\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$, $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$ via $3 \times 3$ determinants.
- **Traps & conventions:** Remember the negative sign on the $\mathbf{j}$-component in a $3 \times 3$ cross-product determinant.
- **Sanity check:** $\mathbf{H}_O$ must be perpendicular to both $\mathbf{r}$ and $\mathbf{v}$ ($\mathbf{r}\cdot\mathbf{H}_O = 0$).

---

## Appendix A. Formula sheet

### Equations of motion (rectangular, $n$-$t$, cylindrical)

| Quantity / Law | Equation | Units (SI / English) |
|---|---|---|
| Newton's Second Law (rectangular) | $\sum F_x = ma_x,\ \sum F_y = ma_y,\ \sum F_z = ma_z$ | $\text{N}$ / $\text{lb}_f$ |
| D'Alembert Reversed Effective Force | $F_{\text{REF}} = ma = \dfrac{W}{g}a$ (opposite to $\mathbf{a}$) | $\text{N}$ / $\text{lb}_f$ |
| System mass-center motion | $\sum \mathbf{F}_{\text{ext}} = m_{\text{tot}} \mathbf{a}_G$ | $\text{N}$ / $\text{lb}_f$ |
| Normal-tangential ($n$-$t$-$b$) | $\sum F_t = m\dot{v},\ \sum F_n = \dfrac{mv^2}{\rho},\ \sum F_b = 0$ | $\text{N}$ / $\text{lb}_f$ |
| Vertical circular loop tension | $T_{\text{top}} = \dfrac{mv^2}{R} - W,\ T_{\text{bot}} = \dfrac{mv^2}{R} + W,\ v_{\min} = \sqrt{gR}$ | $\text{N}$ / $\text{lb}_f$; $\text{m/s}$ |
| Banked highway curves | Ideal: $\tan\theta = \dfrac{v^2}{gR}$; Rough max: $\tan(\theta + \phi) = \dfrac{v^2}{gR}$ | $\theta, \phi$ in deg; $\mu = \tan\phi$ |
| Cylindrical ($r$-$\theta$-$z$) | $\sum F_r = m(\ddot{r}-r\dot{\theta}^2),\ \sum F_\theta = m(r\ddot{\theta}+2\dot{r}\dot{\theta}),\ \sum F_z = m\ddot{z}$ | $\text{N}$ / $\text{lb}_f$ |

### Work, energy, mass moment of inertia, and power

| Quantity / Law | Equation | Units (SI / English) |
|---|---|---|
| Principle of Work and Energy | $T_1 + \sum U_{1\to 2} = T_2$, $T = \dfrac{1}{2}mv^2 = \dfrac{Wv^2}{2g}$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ |
| Rotational kinetic energy | $T_{\text{rot}} = \dfrac{1}{2}I\omega^2$, $I = mk^2 = I_G + md^2$ | $\text{J}$; $I$ in $\text{kg}\cdot\text{m}^2$ |
| Work of constant force / spring / weight | $U = Fs\cos\theta$; $U_s = -\frac{1}{2}k(s_2^2 - s_1^2)$; $U_W = -mg\Delta y$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ |
| Conservation of mechanical energy | $T_1 + V_{g1} + V_{e1} + U_{1\to 2}^{\text{nc}} = T_2 + V_{g2} + V_{e2}$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ |
| Power and efficiency | $P = \mathbf{F}\cdot\mathbf{v} = 2\pi\tau N = \gamma QH$; $\eta = P_{\text{out}}/P_{\text{in}}$ | $\text{W}$, $\text{kW}$, $\text{hp}$ |
| Key conversions | $1\ \text{hp} = 0.746\ \text{kW} = 550\ \text{ft}\cdot\text{lb}_f/\text{s}$; $1\ \text{kWh} = 3{,}600\ \text{kJ}$ | exact / board standard |

### Linear impulse, impact, fluid jets, and angular momentum

| Quantity / Law | Equation | Units (SI / English) |
|---|---|---|
| Linear impulse-momentum | $m\mathbf{v}_1 + \sum \int_{t_1}^{t_2} \mathbf{F}\,dt = m\mathbf{v}_2$ | $\text{N}\cdot\text{s}$ / $\text{lb}_f\cdot\text{s}$ |
| Coefficient of restitution | $e = \dfrac{(v_{B2})_n - (v_{A2})_n}{(v_{A1})_n - (v_{B1})_n}$; drop: $e = \sqrt{\dfrac{h_2}{h_1}}$ | dimensionless ($0 \le e \le 1$) |
| 2D oblique impact (smooth) | $(v_{A2})_t = (v_{A1})_t$, $(v_{B2})_t = (v_{B1})_t$; 1D impact on $n$ | $\text{m/s}$ / $\text{ft/s}$ |
| Steady fluid jet on vane | $\mathbf{F}_{\text{on vane}} = \dot{m}(\mathbf{v}_{\text{in}} - \mathbf{v}_{\text{out}})$, $\dot{m} = \rho A v_{\text{rel}}$ | $\text{N}$ / $\text{lb}_f$ |
| Angular momentum & moment | $\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$; $\sum \mathbf{M}_O = \dot{\mathbf{H}}_O$ | $\text{kg}\cdot\text{m}^2/\text{s}$; $\text{N}\cdot\text{m}$ |
| Central-force conservation | $r_1 v_1 \sin\phi_1 = r_2 v_2 \sin\phi_2$ ($\sum \mathbf{M}_O = \mathbf{0}$) | $\text{m}^2/\text{s}$ |

---

## Appendix B. Board traps

1. **Double-counting inertia in D'Alembert problems.** Placing $\mathbf{F}_{\text{REF}} = -m\mathbf{a}$ on the free-body diagram and still setting $\sum F = ma$ doubles the inertial term. Use either $\sum F = ma$ (without REF) or $\sum F + F_{\text{REF}} = 0$ (with REF), never both.
2. **Using weight $W$ directly as mass $m$ in English units.** In $\sum F = ma$ and $T = \frac{1}{2}mv^2$, a $40\ \text{lb}$ block has mass $m = 40/32.2 = 1.242\ \text{slug}$, not $40$.
3. **Omitting a passenger's mass from elevator cable tension.** Both the elevator cab and the passenger accelerate upward together, so $F_{\text{REF}} = [(W_{\text{elev}} + W_{\text{man}})/g]a$, not $(W_{\text{elev}}/g)a$.
4. **Reversing the direction of $\mathbf{F}_{\text{REF}}$ during braking.** $\mathbf{F}_{\text{REF}}$ opposes **acceleration**, not velocity. During deceleration, acceleration points backward, so $\mathbf{F}_{\text{REF}}$ points forward.
5. **Plugging $\text{rpm}$ or $\text{rev/s}$ directly into $T_{\text{rot}} = \frac{1}{2}I\omega^2$ or $F_c = mr\omega^2$.** Angular velocity $\omega$ must be in $\text{rad/s}$ ($\omega = 2\pi N_{\text{rps}} = 2\pi N_{\text{rpm}}/60$).
6. **Multiplying by efficiency instead of dividing when finding input power.** Because $\eta = P_{\text{out}}/P_{\text{in}} < 1$, the electrical or fuel input power is always $P_{\text{in}} = P_{\text{out}}/\eta > P_{\text{out}}$.
7. **Forgetting the initial spring compression $s_1$ in spring work.** Spring work is $U_s = -\frac{1}{2}k(s_2^2 - s_1^2)$, not $-\frac{1}{2}k(s_2 - s_1)^2$.
8. **Conserving mechanical energy across an inelastic impact.** Whenever $e < 1$ (including sticking collisions with $e = 0$), mechanical energy is lost during impact. Use impulse-momentum across the impact and work-energy only before or after the impact.
9. **Applying restitution $e$ to total speeds in a 2D oblique collision.** The coefficient of restitution applies **only** to the velocity components along the line of impact ($n$-axis), never to total speed magnitudes.
10. **Using absolute jet speed $v_j$ instead of relative speed $v_j - u$ for a single moving vane.** Both the velocity change and the intercepted mass flow rate $\dot{m}_{\text{rel}} = \rho A(v_j - u)$ drop when a single vane moves away from the jet.
11. **Forgetting the negative sign on the $\mathbf{j}$-term in 3D cross products.** In $\mathbf{H}_O = \mathbf{r} \times m\mathbf{v}$, the middle determinant term is $-(r_x m v_z - r_z m v_x)\mathbf{j}$.
12. **Assuming angular momentum conservation implies kinetic energy conservation.** Pulling a tethered mass inward conserves $\mathbf{H}_O$ ($\sum M_O = 0$), but the pulling force moves radially and performs positive work that increases the puck's kinetic energy.

---

## Appendix C. Source index

### AERC Engineering Sciences (Physics & Mechanics) Day 15 (`AERC Day 23.pdf`, pp. 4 to 5)

| Page | Content in source | Where it landed |
|---|---|---|
| 4 (bottom) | Section IV Reverse Effective Force (definition, SI/English units, accelerating vs. decelerating direction) | Section 1.1 |
| 5 (REF #1) | Elevator ($2{,}000\ \text{lb}$) plus man ($180\ \text{lb}$) accelerating upward at $3\ \text{ft/s}^2$ | Worked Example 1 (Section 1.1) |
| 5 (REF #2) | $40\ \text{lb}$ block sliding down rough $30^\circ$ incline ($\mu = 0.3$), distance in 3rd second | Worked Example 2 (Section 1.1) |

### AERC Engineering Sciences (Physics & Mechanics) Day 16 (`AERC Day 24.pdf`, pp. 1 to 4)

| Page | Content in source | Where it landed |
|---|---|---|
| 1 | Section I Work, Power & Energy (PE, KE, rotational KE, work, shaft/hydraulic/fuel power, efficiency, hp conversions) | Sections 3.1 to 3.3 |
| 2 | Section II Impulse & Momentum (linear momentum, impulse, conservation, restitution, pendulum); Centrifugal/Centripetal definitions | Sections 2.1, 5.1 |
| 3 (top) | Section III Centrifugal Force (horizontal track, vertical loop top/bottom tension) and Banking Curves | Sections 2.1, 2.2 |
| 3 (Work #1) | $200\ \text{lb}$ ($890\ \text{N}$) force at $28^\circ$ over $2\ \text{ft}$ ($0.609\ \text{m}$) | Worked Example 8 (Section 3.1) |
| 3 (Work #2) | Solid disk flywheel ($I = 200\ \text{kg}\cdot\text{m}^2$) at $900\ \text{rpm}$ | Worked Example 9 (Section 3.2) |
| 4 (Work #3) | Winch lifting $1{,}600\ \text{kg}$ through $25\ \text{m}$ in $30\ \text{s}$ at $60\%$ efficiency | Worked Example 10 (Section 3.3) |
| 4 (Impulse #1-2) | $60\text{-ton}$ + $40\text{-ton}$ railcars; two $10\ \text{g}$ particles sticking together | Worked Example 14 (Section 5.1) |
| 4 (Centrifugal #1) | $2\ \text{kg}$ mass in $0.50\ \text{m}$ circle at $5\ \text{rps}$ | Worked Example 4 (Section 2.1) |
| 4 (Centrifugal #2-3) | Ideal bank angle ($25\ \text{m/s}$, $200\ \text{m}$); rough banked curve ($600\ \text{ft}$, $60\ \text{mph}$) | Worked Example 6 (Section 2.2) |
| 4 (bottom) to 6 | Section IV Specific Heat Capacity, Thermal Expansion, Ohm's Law | Not used here (covered in Thermodynamics and Basic Electrical Engineering packs) |

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13, pp. 361 to 373)

| Book page (PDF p.) | Topic in source | Where it landed |
|---|---|---|
| 361 to 363 (PDF 192 to 193) | Kinetics definition, Newton's Laws, Universal Gravitation, D'Alembert's Principle (REF) | Section 1.1 |
| 363 to 366 (PDF 193 to 194) | Curvilinear $n$-$t$ forces, conical pendulum, ideal and rough highway curve banking | Sections 2.1, 2.2 |
| 366 to 368 (PDF 194 to 195) | Centroidal rotation, radius of gyration, Mass Moment of Inertia table of common solids | Section 3.2 |
| 368 to 369 (PDF 195 to 196) | Work, kinetic energy, potential energy, power, Work-Energy Theorem | Sections 3.1, 3.3, 4.1 |
| 370 to 373 (PDF 196 to 198) | Linear impulse-momentum, angular impulse-momentum, conservation, coefficient of restitution | Sections 5.1, 6.1 |

### Textbook spine (Hibbeler 14th ed. Ch. 13 to 15 & Meriam & Kraige 8th ed. Ch. 3 to 4)

| Textbook section | Topic | Where it landed |
|---|---|---|
| Hibbeler 13.1 to 13.4 / M&K 3/1 to 3/4, 4/2 | Equations of motion in rectangular coordinates, pulley constraints, mass-center motion | Section 1 |
| Hibbeler 13.5 to 13.6 / M&K 3/5 | Curvilinear kinetics in $n$-$t$ and cylindrical ($r$-$\theta$-$z$) coordinates | Section 2 |
| Hibbeler 14.1 to 14.4, 17.1 / M&K 3/6 | Work and energy, power, efficiency, mass moment of inertia | Section 3 |
| Hibbeler 14.5 to 14.6 / M&K 3/7 | Conservative forces, potential energy, conservation of mechanical energy | Section 4 |
| Hibbeler 15.1 to 15.4, 15.8 / M&K 3/9, 3/12, 4/7 | Linear impulse-momentum, 2D oblique central impact, steady fluid streams | Section 5 |
| Hibbeler 15.5 to 15.7 / M&K 3/10 | Angular impulse-momentum, central-force motion, 3D particle kinetics | Section 6 |

### Figure Specifications (`Images/`)

| File | Section | Basis |
|---|---|---|
| `dyn-2-01-fbd-kinetic-diagram-pulley.webp` | Section 1 | Rough $30^\circ$ incline FBD with D'Alembert REF (Example 2) and coupled two-block pulley-constraint FBD (Example 3) |
| `dyn-2-02-curvilinear-nt-vertical-loop.webp` | Section 2 | Vertical circular loop top and bottom FBDs (Example 5) and polar-coordinate rotating slotted-arm collar FBD (Example 7) |
| `dyn-2-03-mass-moment-inertia-work-energy.webp` | Section 3 | Standard centroidal mass moment of inertia geometries and connected block-spring-friction work-energy system (Example 11) |
| `dyn-2-04-energy-conservation-track.webp` | Section 4 | Spring-launched collar on vertical circular track and conserved mechanical energy bar budget (Example 12) |
| `dyn-2-05-oblique-impact-geometry.webp` | Section 5 | Two-dimensional oblique central impact velocity decomposition along $n$ and $t$ axes before and after collision (Example 15) |
| `dyn-2-06-angular-momentum-3d-kinetics.webp` | Section 6 | Central-force tethered puck radius shortening (Example 17) and 3D particle trajectory with $\mathbf{r}$, $m\mathbf{v}$, $\mathbf{F}$, and $\mathbf{H}_O$ (Example 18) |

[^aerc-elev]: The handout lists options `A. 2180 lbs`, `B. 2191 lbs`, `C. 1820 lbs`, and `D. 2366 lbs`, keying `D. 2366 lbs`. That value omits the upward inertial force of the $180\ \text{lb}$ man: $2{,}000(1 + 3/32.2) + 180 = 2{,}366.3\ \text{lb}$. Physically, both the elevator and the man accelerate upward at $3\ \text{ft/s}^2$, so the exact cable tension is $2{,}180(1 + 3/32.2) = 2{,}383.1\ \text{lb}$. *(AERC Day 23, p. 5)*
[^cm-centrifugal]: Capote & Mandawe p. 364 mislabels the tangential reversed effective force $F_t = ma_t$ as "(Centrifugal force)" and $a_t$ as "tangential (centrifugal) acceleration." Centrifugal force is strictly the **normal (radial outward)** reversed effective force $F_n = mv^2/r = mr\omega^2$; tangential acceleration $a_t = dv/dt = r\alpha$ changes speed along the tangent and is not centrifugal. *(Capote & Mandawe p. 364)*
[^aerc-work1]: Converting $200\ \text{lb}$ and $2\ \text{ft}$ exactly ($1\ \text{lb}_f = 4.44822\ \text{N}$, $1\ \text{ft} = 0.3048\ \text{m}$) gives $889.64\ \text{N}$ and $0.6096\ \text{m}$, yielding $478.85\ \text{J}$. Using the handout's rounded parenthetical equivalents ($890\ \text{N}$ and $0.609\ \text{m}$) gives $478.57\ \text{J}$, a $0.06\%$ rounding difference. *(AERC Day 24, p. 3)*
[^aerc-imp2]: The handout states "their respective velocities before the collision were $10\ \text{m/s}$ and $100\ \text{m/s}$" without naming directions. Moving in the same direction gives $v_f = 55\ \text{m/s}$ and $T_2 = 30.25\ \text{J}$, matching board option `B. 30.2 J`. (Opposite directions would give $v_f = 45\ \text{m/s}$ and $T_2 = 20.25\ \text{J}$.) *(AERC Day 24, p. 4)*
[^aerc-bank3]: In Philippine board mechanics problems, "banked to give lateral pressure equivalent to $f = 0.18$" means the road is superelevated at $\tan\theta = 0.18$ ($\theta = 10.20^\circ$), so $\tan(\theta + \phi) = v^2/(gR) = 0.40083$ gives $\phi = 11.64^\circ$ and $\mu = \tan\phi = 0.206$. *(AERC Day 24, p. 4)*
