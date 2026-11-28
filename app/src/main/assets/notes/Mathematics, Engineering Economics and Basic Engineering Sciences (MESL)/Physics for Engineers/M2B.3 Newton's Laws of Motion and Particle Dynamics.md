---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic:
  - "Mass, force & gravity"
concepts:
  - "Newton's laws"
  - "Free-body diagrams"
  - "Friction"
  - "Fluid drag"
  - "Circular dynamics"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 13 Engineering Mechanics (book pp. 344, 361-366)"
  - "Lesson 13 — Mechanics & Strength of Materials (slides 2, 5, 14-15, 22-23, 33, 39-40, 70, 73)"
  - "Lesson 14 — Physics (slides 10, 22, 29, 68-80, 125-129, 135, 144-146, 149)"
  - "Physics for Engineers 1 Curriculum Spine (MESL Roadmap Section 11.2)"
tags:
  - Physics-1
  - Newtons-laws
  - Particle-dynamics
  - Friction
  - Fluid-drag
  - Circular-motion
  - DAlemberts-principle
---

# Newton's Laws of Motion and Particle Dynamics

> [!abstract] Overview
> - **Section 1** defines inertial reference frames, states Newton's three laws of motion, separates mass from weight across SI and English Engineering ($g_c$) unit systems, and solves Atwood machine and elevator apparent-weight problems.
> - **Section 2** sets out the Free-Body Diagram (FBD) protocol, static and kinetic dry friction, angle of friction and angle of repose, coupled inclined-plane pulley systems, and flat belt friction.
> - **Section 3** derives terminal velocity and velocity-time profiles $v(t)$ for falling bodies under linear Stokes drag and quadratic aerodynamic drag.
> - **Section 4** reconciles Newtonian centripetal force in an inertial frame with D'Alembert's Reversed Effective Force (REF) in engineering mechanics, then applies both to rectilinear translation and the conical pendulum.
> - **Section 5** develops flat, ideally banked, and rough banked highway curve equations ($\tan\theta$ and $\tan(\theta \pm \phi)$) up to impending outward skid or inward slip.
> - **Section 6** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Chapter 13: Engineering Mechanics (book pp. 344, 361–366); Lesson 13 — Mechanics & Strength of Materials (slides 2, 5, 14–15, 22–23, 33, 39–40, 70, 73); Lesson 14 — Physics (slides 10, 22, 29, 68–80, 125–129, 135, 144–146, 149); Physics for Engineers 1 Curriculum Spine (MESL Roadmap Section 11.2).

**How to read this pack.** Sections 1 and 2 establish force accounting, unit consistency, and friction models that every dynamics problem uses. Section 3 applies differential equations from Calculus 1 to fluid resistance, while Sections 4 and 5 cover circular dynamics from both the inertial and D'Alembert viewpoints. Work Examples 1–9 sequentially before attempting the self-checks in Section 6.

**Assumed background.** Unit conversions and dimensional consistency from [[M2B.1 Units, Dimensions, Conversions, and Measurement]], vector decomposition and circular kinematics ($a_c = v^2/r$) from [[M2B.2 Vectors and Kinematics]], and overview context in [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]]. Work, energy, and momentum conservation follow in [[M2B.4 Work, Energy, Power, and Linear Momentum]].

---

## 1. Inertial reference frames, Newton's laws, and unit systems

Mechanics separates into **statics** (bodies at rest or in uniform motion under balanced forces) and **dynamics** (bodies undergoing accelerated motion). Dynamics divides further into **kinematics**, which describes geometry of motion without asking what causes it, and **kinetics**, which relates acceleration directly to applied forces and mass *(Lesson 13, slides 2, 11; Capote & Mandawe p. 361)*.

> [!info] Force
> A **force** is any push or pull capable of changing a body's state of rest or velocity. Its action on a rigid or particle body is fully specified by three characteristics: magnitude, direction (line of action and sense), and point of application.
>
> *(Lesson 13, slide 14; Lesson 14, slide 78)*

### 1.1 Inertial reference frames and Newton's First Law

Newton's laws hold directly only inside an **inertial reference frame**: a coordinate frame that is either at rest or moving at constant velocity in a straight line (zero acceleration). An observer standing on the ground treats Earth as approximately inertial for short-duration engineering problems; an observer inside an accelerating elevator or a rounding vehicle occupies a non-inertial frame where uncompensated apparent forces appear unless corrected.

> [!info] Newton's First Law (Law of Inertia)
> Every body continues in its state of rest or of uniform motion in a straight line unless compelled to change that state by a net external force acting on it:
> $$\sum \mathbf{F} = \mathbf{F}_{\text{net}} = \mathbf{0} \implies \mathbf{a} = \mathbf{0}$$
>
> *(Capote & Mandawe p. 361; Lesson 14, slides 77, 126)*

**Inertia** is the natural tendency of matter to resist any change in its velocity *(Lesson 14, slide 77)*. A body in translational equilibrium satisfies $\sum \mathbf{F} = \mathbf{0}$ (its force polygon closes), which covers both static rest ($\mathbf{v} = \mathbf{0}$) and steady straight-line cruise ($\mathbf{v} = \text{constant}$) *(Lesson 13, slide 15; Capote & Mandawe p. 361)*.

> [!tip] Quick fact
> Equilibrium ($\sum \mathbf{F} = \mathbf{0}$) means **zero acceleration**, not necessarily zero speed. A cargo crate sliding at a steady $2.0\text{ m/s}$ across a rough floor is in dynamic equilibrium. *(Capote & Mandawe p. 361)*

### 1.2 Mass, weight, and Newton's Second Law

**Mass ($m$)** is the scalar quantity of matter in a body and the quantitative measure of its translational inertia *(Lesson 14, slides 69, 72–73)*. **Weight ($W$)** is the local gravitational force exerted on that mass by a planet or moon *(Lesson 14, slide 68)*. Mass does not vary with location; weight changes wherever the local gravitational acceleration $g$ changes *(Lesson 14, slide 70)*.

> [!info] Newton's Second Law (Law of Acceleration)
> In an inertial frame, the net external force on a particle equals the time rate of change of its linear momentum $\mathbf{p} = m\mathbf{v}$. For a body of constant mass $m$, the net force produces an acceleration directly proportional to $\mathbf{F}_{\text{net}}$ and inversely proportional to $m$[^slide135-mass], pointing in the direction of $\mathbf{F}_{\text{net}}$:
> $$\sum \mathbf{F} = \frac{d\mathbf{p}}{dt} = m\mathbf{a}$$
>
> *(Capote & Mandawe p. 362; Lesson 14, slides 29, 127–128, 144)*

Force has the dimensions of mass times acceleration ($[M][L][T]^{-2}$), which is the same physical dimension as weight *(Lesson 13, slide 70)*. Table 1 summarizes the four unit systems tested on Philippine ME board exams.

| Unit System | Mass Unit | Acceleration Unit | Force Unit | Conversion Constant $g_c$ | Weight Formula |
|---|---|---|---|---|---|
| **SI (Absolute)** | $\text{kg}$ | $\text{m/s}^2$ | $\text{N} = \text{kg}\cdot\text{m/s}^2$ | $1$ (coherent) | $W = mg$ ($g = 9.80665 \approx 9.81\text{ m/s}^2$) |
| **CGS (Absolute)** | $\text{g}$ | $\text{cm/s}^2$ | $\text{dyne} = \text{g}\cdot\text{cm/s}^2$ | $1$ ($1\text{ N} = 10^5\text{ dynes}$) | $W = mg$ ($g \approx 981\text{ cm/s}^2$) |
| **British Gravitational** | $\text{slug}$ | $\text{ft/s}^2$ | $\text{lbf} = \text{slug}\cdot\text{ft/s}^2$ | $1$ (coherent) | $W = mg$ ($1\text{ slug} \approx 32.174\text{ lbm}$) |
| **English Engineering** | $\text{lbm}$ | $\text{ft/s}^2$ | $\text{lbf}$ | $g_c = 32.174\ \frac{\text{lbm}\cdot\text{ft}}{\text{lbf}\cdot\text{s}^2}$ | $W = \frac{mg}{g_c}$ |

*(Lesson 14, slides 35, 76, 79–80; Capote & Mandawe p. 366)*

> [!warning] The $g_c$ Trap in English Engineering Problems
> When mass is given in $\text{lbm}$ and force is required in $\text{lbf}$, **never** write $F = ma$ without dividing by $g_c = 32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ (often rounded to $32.2$ on board options). At standard sea-level gravity ($g = 32.174\text{ ft/s}^2$), $1\text{ lbm}$ weighs $1\text{ lbf}$, which misleads examinees into forgetting $g_c$ when computing acceleration ($F = ma/g_c$) or lunar weight ($W_{\text{moon}} = m g_{\text{moon}}/g_c$).

> [!tip] Quick fact
> In the CGS system, $1\text{ dyne} = 1\text{ g}\cdot\text{cm/s}^2$ is a unit of force, whereas $1\text{ erg} = 1\text{ dyne}\cdot\text{cm}$ is a unit of work or energy *(Lesson 14, slides 79–80)*.

### 1.3 Newton's Third Law and universal gravitation

> [!info] Newton's Third Law (Action and Reaction)
> Whenever body $A$ exerts a force $\mathbf{F}_{B \leftarrow A}$ on body $B$, body $B$ simultaneously exerts a force $\mathbf{F}_{A \leftarrow B}$ on body $A$ that is equal in magnitude and opposite in direction along the same line of action:
> $$\mathbf{F}_{B \leftarrow A} = -\mathbf{F}_{A \leftarrow B}$$
>
> *(Capote & Mandawe p. 362; Lesson 14, slide 125)*

An action-reaction pair **never cancels** on a Free-Body Diagram because the two forces act on two *different* bodies. When a crate rests on a table, the table's upward normal force $\mathbf{N}_{B\leftarrow T}$ acts on the crate, while the crate's downward contact force $\mathbf{N}_{T\leftarrow B}$ acts on the table. Meanwhile, Earth's gravitational pull $\mathbf{W}$ on the crate is paired with the crate's equal upward gravitational pull on Earth—not with $\mathbf{N}_{B\leftarrow T}$, which only happens to balance $\mathbf{W}$ when vertical acceleration is zero.

For two point masses $m_1$ and $m_2$ separated by center-to-center distance $s$, Newton's Law of Universal Gravitation gives the mutual attractive force as $F = G m_1 m_2 / s^2$, where $G = 6.670 \times 10^{-11}\text{ N}\cdot\text{m}^2/\text{kg}^2$ *(Capote & Mandawe p. 362)*.

![[phys1-3-01-fbd-atwood-elevator.png|560]]
*Action–reaction pairs on separate bodies (a), elevator apparent-weight FBD (b), and coupled Atwood machine FBDs (c).*

> [!example] Worked Example 1. Weight on the Moon and Hoisting Force in English Units
> A machine component has a mass of $150\text{ lbm}$. Using $g_c = 32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$:
> (a) Find its weight on Earth ($g = 32.174\text{ ft/s}^2$) and on the Moon ($g_{\text{moon}} = 5.47\text{ ft/s}^2$).
> (b) Find the cable tension $T$ required to accelerate the component vertically upward on Earth at $a = 8.0\text{ ft/s}^2$.
>
> **Basis.** English Engineering system ($W = mg/g_c$ and $\sum F_y = m a_y / g_c$). Mass $m = 150\text{ lbm}$ stays constant everywhere.
>
> **Step 1. Compute weight on Earth.**
> $$W_{\text{earth}} = \frac{m g_{\text{earth}}}{g_c}$$
> $$W_{\text{earth}} = \frac{(150\text{ lbm})(32.174\text{ ft/s}^2)}{32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)}$$
> $$W_{\text{earth}} = 150.00\text{ lbf}$$
>
> **Step 2. Compute weight on the Moon.**
> $$W_{\text{moon}} = \frac{m g_{\text{moon}}}{g_c}$$
> $$W_{\text{moon}} = \frac{(150\text{ lbm})(5.47\text{ ft/s}^2)}{32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)}$$
> $$W_{\text{moon}} = 25.50\text{ lbf}$$
>
> **Step 3. Apply Newton's Second Law vertically upward on Earth.**
> $$\sum F_y = T - W_{\text{earth}} = \frac{m a}{g_c}$$
> $$T = 150.00\text{ lbf} + \frac{(150\text{ lbm})(8.0\text{ ft/s}^2)}{32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)} = 150.00\text{ lbf} + 37.30\text{ lbf}$$
> $$T = 187.30\text{ lbf}$$
>
> > [!success] Answer
> > (a) $W_{\text{earth}} = 150.00\text{ lbf}$, $W_{\text{moon}} = 25.50\text{ lbf}$ (mass stays $150\text{ lbm}$); (b) $T = 187.3\text{ lbf}$.

> [!example] Worked Example 2. Atwood Machine and Elevator Apparent Weight
> (a) Two blocks of mass $m_1 = 4.0\text{ kg}$ and $m_2 = 6.0\text{ kg}$ hang from a light, inextensible cord over a smooth, massless pulley (Atwood machine). Find the acceleration $a$ and cord tension $T$ ($g = 9.81\text{ m/s}^2$).
> (b) A $75\text{ kg}$ technician stands on a floor scale inside an elevator. Find the scale reading $N$ when the elevator accelerates upward at $1.80\text{ m/s}^2$ and when it accelerates downward at $2.20\text{ m/s}^2$.
>
> **Basis.** Massless, inextensible cord transmits uniform tension $T$; both Atwood blocks share acceleration magnitude $a$ ($m_2$ downward, $m_1$ upward).
>
> **Step 1. Write Newton's Second Law for each Atwood mass.**
> $$T - m_1 g = m_1 a \quad \text{and} \quad m_2 g - T = m_2 a$$
>
> **Step 2. Add the equations to eliminate $T$ and solve for $a$.**
> $$a = \frac{m_2 - m_1}{m_2 + m_1} g$$
> $$a = \frac{6.0\text{ kg} - 4.0\text{ kg}}{6.0\text{ kg} + 4.0\text{ kg}} (9.81\text{ m/s}^2) = \frac{2.0}{10.0}(9.81\text{ m/s}^2)$$
> $$a = 1.962\text{ m/s}^2$$
>
> **Step 3. Substitute $a$ into either equation for $T$.**
> $$T = m_1(g + a) = \frac{2 m_1 m_2 g}{m_1 + m_2}$$
> $$T = (4.0\text{ kg})(9.81\text{ m/s}^2 + 1.962\text{ m/s}^2)$$
> $$T = 47.09\text{ N}$$
>
> **Step 4. Compute elevator apparent weight $N = m(g + a_y)$ (positive $y$ upward).**
> $$N_{\text{up}} = (75\text{ kg})(9.81\text{ m/s}^2 + 1.80\text{ m/s}^2) = 870.75\text{ N}$$
> $$N_{\text{down}} = (75\text{ kg})(9.81\text{ m/s}^2 - 2.20\text{ m/s}^2) = 570.75\text{ N}$$
>
> > [!success] Answer
> > (a) $a = 1.96\text{ m/s}^2$, $T = 47.1\text{ N}$; (b) $N_{\text{up}} = 870.8\text{ N}$, $N_{\text{down}} = 570.8\text{ N}$.

---

## 2. Free-body diagrams, coupled bodies, and dry friction

> [!info] Free-Body Diagram (FBD)
> A **Free-Body Diagram** is an isolated sketch of a single chosen body (or rigid system) separated from all supports and contacting surfaces, showing every external force acting *on* that body along with a chosen coordinate frame and acceleration vector.
>
> *(Lesson 13, slide 33)*

Follow a fixed five-step sequence for every particle dynamics problem:
1. **Isolate** the body of interest (one FBD per body in multi-body problems).
2. **Draw gravity** ($W = mg$) straight toward Earth's center.
3. **Replace contacts** with normal forces $\mathbf{N}$ perpendicular to the contacting surface *(Lesson 13, slide 22)*, friction forces $\mathbf{f}$ tangent to the surface opposing impending or actual relative slip, and string tensions $\mathbf{T}$ pulling along the taut cord.
4. **Choose axes** aligned with the acceleration vector (e.g., $x$ parallel to an incline, $y$ perpendicular to it) so only one component equation contains $a$.
5. **Apply $\sum F_x = m a_x$ and $\sum F_y = m a_y$** (with $a_y = 0$ perpendicular to a rigid plane).

### 2.1 Static friction, kinetic friction, and angle of repose

When two dry surfaces contact under normal load $N$, tangential resistance opposes sliding *(Lesson 13, slide 23)*. The dry-friction coefficient $\mu$ depends on both the **material composition** of the pair and the **surface finish condition** *(Lesson 13, slide 73)*, and is largely independent of apparent contact area.

- **Static friction ($f_s$):** Acts when the surfaces are at rest relative to each other. It adjusts automatically to match the driving load up to a ceiling:
  $$0 \le f_s \le f_{s,\max} = \mu_s N$$
- **Kinetic (sliding) friction ($f_k$):** Acts once sliding begins, opposing the direction of relative velocity:
  $$f_k = \mu_k N \quad (\text{typically } \mu_k < \mu_s)$$

*(Capote & Mandawe p. 344)*

> [!info] Angle of Friction ($\phi$) and Angle of Repose ($\theta_r$)
> Combining the normal reaction $N$ and friction force $f$ into a single total surface reaction $R = \sqrt{N^2 + f^2}$ defines the **angle of friction $\phi$** between $R$ and the normal line:
> $$\tan\phi = \frac{f}{N} = \mu$$
> When a block rests on an incline tilted up until sliding just begins, the critical tilt angle (the **angle of repose $\theta_r$**) equals the static angle of friction: $\tan\theta_r = \mu_s \implies \theta_r = \phi_s$.
>
> *(Capote & Mandawe p. 344)*

> [!tip] Quick fact
> On a flat or inclined ramp, **normal force $N$ does not automatically equal weight $W$**. On an incline of angle $\theta$ with no other vertical forces, $N = W\cos\theta$. Always solve $\sum F_{\perp} = 0$ first before substituting into $f = \mu N$. *(Lesson 13, slide 22)*

![[phys1-3-02-incline-friction-fbd.png|560]]
*Rough inclined-plane FBD with weight resolution and angle of friction $\phi$ (a); coupled incline-pulley system and flat belt friction drum (b).*

### 2.2 Coupled incline systems, wedges, and belt friction

For two blocks connected by a light inextensible cord over a frictionless pulley, write $\sum F = ma$ separately for each block along its own direction of motion. Because the cord does not stretch, both blocks share the same magnitude of displacement, speed, and acceleration $a$.

Two classical engineering friction extensions also appear in introductory mechanics *(Capote & Mandawe p. 344)*:
- **Wedges:** Analyzing a wedge uses two separate FBDs (the wedge and the lifted load) where each contact reaction $R$ is tilted by the friction angle $\phi = \arctan\mu$ against the direction of impending slip.
- **Flat belt friction:** When a flexible belt or rope wraps across a fixed cylindrical drum or pulley over an angle of contact $\beta$ (in **radians**), impending slip raises the tight-side tension $T_1$ exponentially above the slack-side tension $T_2$:
  $$\frac{T_1}{T_2} = e^{\mu\beta} \quad \Longleftrightarrow \quad \ln\left(\frac{T_1}{T_2}\right) = \mu\beta$$

> [!warning] Radian Requirement in Belt Friction
> The belt friction exponent $\mu\beta$ is dimensionless, so the contact wrap angle $\beta$ **must** be converted from degrees or turns into **radians** ($\beta_{\text{rad}} = \theta^\circ \times \pi/180^\circ$ or $2\pi \times \text{turns}$) before evaluating $e^{\mu\beta}$. *(Capote & Mandawe p. 344)*

> [!example] Worked Example 3. Accelerating a Block Up a Rough Incline
> A $50\text{ kg}$ block rests on a $30^\circ$ plane inclined above the horizontal with kinetic friction factor $\mu_k = 0.015$.
> (a) What force $P$ parallel to the plane pushes the block up the incline at $a = 5.0\text{ m/s}^2$ ($g = 9.81\text{ m/s}^2$)?
> (b) If the surface had $\mu_s = 0.45$, what is the angle of repose $\theta_r$?
>
> **Basis.** Choose $+x$ up along the incline and $+y$ outward perpendicular to the incline ($a_y = 0$). Kinetic friction acts down the incline opposite upward motion.
>
> **Step 1. Compute weight and normal force from $\sum F_y = 0$.**
> $$W = mg = (50\text{ kg})(9.81\text{ m/s}^2) = 490.50\text{ N}$$
> $$N = W\cos 30^\circ = (490.50\text{ N})(\cos 30^\circ) = 424.79\text{ N}$$
>
> **Step 2. Compute down-slope gravity component and kinetic friction.**
> $$W\sin 30^\circ = (490.50\text{ N})(0.500) = 245.25\text{ N}$$
> $$f_k = \mu_k N = (0.015)(424.79\text{ N}) = 6.37\text{ N}$$
>
> **Step 3. Apply Newton's Second Law along $+x$ (up the incline).**
> $$\sum F_x = P - W\sin 30^\circ - f_k = ma$$
> $$P = ma + W\sin 30^\circ + f_k = (50\text{ kg})(5.0\text{ m/s}^2) + 245.25\text{ N} + 6.37\text{ N}$$
> $$P = 250.00\text{ N} + 245.25\text{ N} + 6.37\text{ N} = 501.62\text{ N}$$
>
> **Step 4. Find angle of repose for $\mu_s = 0.45$.**
> $$\theta_r = \arctan(\mu_s) = \arctan(0.45) = 24.23^\circ$$
>
> > [!success] Answer
> > (a) $P = 501.6\text{ N}$; (b) $\theta_r = 24.2^\circ$.

> [!example] Worked Example 4. Coupled Two-Block Incline-Pulley System
> Block $A$ ($m_A = 12.0\text{ kg}$) rests on a $35^\circ$ rough incline ($\mu_k = 0.20$) and connects by a light cord over a frictionless pulley to a hanging block $B$ ($m_B = 10.0\text{ kg}$), as in Figure 2(b). Verify the direction of motion, then find the acceleration $a$ and cord tension $T$ ($g = 9.81\text{ m/s}^2$).
>
> **Basis.** Frictionless, massless pulley transmits equal tension $T$ to both blocks. Test whether $W_B$ exceeds the down-slope weight component plus friction on $A$.
>
> **Step 1. Compute forces acting on Block $B$ and along the slope on Block $A$.**
> $$W_B = m_B g = (10.0\text{ kg})(9.81\text{ m/s}^2) = 98.10\text{ N}$$
> $$W_A \sin 35^\circ = (12.0\text{ kg})(9.81\text{ m/s}^2)(\sin 35^\circ) = 67.52\text{ N}$$
> $$N_A = m_A g \cos 35^\circ = (12.0\text{ kg})(9.81\text{ m/s}^2)(\cos 35^\circ) = 96.43\text{ N}$$
> $$f_A = \mu_k N_A = (0.20)(96.43\text{ N}) = 19.29\text{ N}$$
>
> **Step 2. Check motion direction.**
> $$W_A \sin 35^\circ + f_A = 67.52\text{ N} + 19.29\text{ N} = 86.81\text{ N} < W_B = 98.10\text{ N}$$
> Block $B$ accelerates downward and Block $A$ accelerates up the incline.
>
> **Step 3. Solve coupled equations of motion.**
> $$T - W_A \sin 35^\circ - f_A = m_A a \quad \text{and} \quad W_B - T = m_B a$$
> $$a = \frac{W_B - W_A \sin 35^\circ - f_A}{m_A + m_B} = \frac{98.10\text{ N} - 67.52\text{ N} - 19.29\text{ N}}{12.0\text{ kg} + 10.0\text{ kg}} = \frac{11.29\text{ N}}{22.0\text{ kg}}$$
> $$a = 0.513\text{ m/s}^2$$
>
> **Step 4. Find cord tension $T$.**
> $$T = W_B - m_B a = 98.10\text{ N} - (10.0\text{ kg})(0.5133\text{ m/s}^2)$$
> $$T = 92.97\text{ N}$$
>
> > [!success] Answer
> > Block $B$ moves downward and Block $A$ moves up the incline at $a = 0.513\text{ m/s}^2$, with cord tension $T = 93.0\text{ N}$.

> [!example] Worked Example 5. Flat Belt Friction Around a Drum
> *(Modeled on Capote & Mandawe p. 344)* A flat belt wraps around a stationary cylindrical drum over a contact arc of $210^\circ$ with static friction coefficient $\mu = 0.30$. If the slack-side tension is $T_2 = 400\text{ N}$, find the maximum tight-side tension $T_1$ just before slipping occurs.
>
> **Basis.** Capstan/belt friction equation $T_1 / T_2 = e^{\mu\beta}$ with wrap angle $\beta$ in radians.
>
> **Step 1. Convert wrap angle $\beta$ to radians.**
> $$\beta = 210^\circ \times \frac{\pi\text{ rad}}{180^\circ} = 3.6652\text{ rad}$$
>
> **Step 2. Compute tight-side tension $T_1$.**
> $$T_1 = T_2 e^{\mu\beta}$$
> $$T_1 = (400\text{ N}) \exp\left[(0.30)(3.6652)\right] = (400\text{ N})(3.0028)$$
> $$T_1 = 1201.1\text{ N}$$
>
> > [!success] Answer
> > $T_1 = 1.20\text{ kN}$ ($1201\text{ N}$).

---

## 3. Fluid Drag and Terminal Velocity (Calculus-Based)

Objects of different shapes and densities released from the same height in air do not strike the ground simultaneously because **air drag increases with speed** until the upward resistive force balances weight *(Lesson 14, slide 146)*.

> [!info] Terminal Velocity ($v_t$)
> **Terminal velocity** is the steady vertical speed reached by a falling body when the upward fluid drag force (plus buoyancy, when non-negligible) equals the downward weight, reducing net force and acceleration to zero:
> $$\sum F_y = mg - F_d(v_t) = 0 \implies a = 0$$
>
> *(Lesson 14, slides 145–146)*

Two idealized drag laws cover most engineering flows, separated by Reynolds number (particle size and speed).

### 3.1 Linear Drag ($F_d = -bv$, Low-Speed / Stokes Regime)

For small spheres or slow motion in viscous fluids, drag is proportional to velocity: $F_d = bv$ opposing motion. Taking $+y$ downward for an object released from rest ($v(0) = 0$), Newton's Second Law gives a separable first-order linear ODE:
$$m \frac{dv}{dt} = mg - bv$$

Setting $a = 0$ gives the terminal speed $v_t = mg/b$ and characteristic time constant $\tau = m/b = v_t/g$. Separating variables and integrating from $v = 0$ to $v(t)$:
$$\int_0^v \frac{dv'}{v_t - v'} = \frac{b}{m} \int_0^t dt' \implies -\ln\left(\frac{v_t - v}{v_t}\right) = \frac{t}{\tau}$$
$$v(t) = v_t \left(1 - e^{-bt/m}\right) = \frac{mg}{b}\left(1 - e^{-t/\tau}\right)$$

At $t = \tau = m/b$, the speed reaches $1 - e^{-1} \approx 63.2\%$ of $v_t$.

### 3.2 Quadratic Drag ($F_d = -\frac{1}{2}\rho C_d A v^2$, High-Speed Aerodynamic Regime)

For large objects moving rapidly through air (skydivers, projectiles, industrial particulates), inertial pressure drag dominates and scales with $v^2$:
$$F_d = \frac{1}{2} \rho C_d A v^2 = c v^2, \qquad c \equiv \frac{1}{2} \rho C_d A$$
where $\rho$ is fluid density ($\text{kg/m}^3$), $C_d$ is the dimensionless drag coefficient, and $A$ is the projected frontal cross-sectional area ($\text{m}^2$). Setting $mg - c v_t^2 = 0$ yields the quadratic terminal speed:
$$v_t = \sqrt{\frac{2mg}{\rho C_d A}}$$

With $c = mg/v_t^2$, the equation of motion for downward release from rest ($v(0) = 0$) is $m(dv/dt) = mg[1 - (v/v_t)^2]$. Separating variables via $\int du/(1 - u^2) = \operatorname{artanh}(u)$ gives:
$$v(t) = v_t \tanh\left(\frac{gt}{v_t}\right)$$

At $t = \tau_q = v_t/g$, the body reaches $\tanh(1) \approx 76.2\%$ of $v_t$. Because the hyperbolic tangent saturates more steeply than $1 - e^{-t/\tau}$, the body approaches $v_t$ faster than under linear drag.

| Feature | Linear Drag (Stokes / Laminar) | Quadratic Drag (Aerodynamic / Turbulent) |
|---|---|---|
| **Drag force law** | $F_d = bv$ | $F_d = \frac{1}{2}\rho C_d A v^2$ |
| **Equation of motion ($+y$ down)** | $m\frac{dv}{dt} = mg - bv$ | $m\frac{dv}{dt} = mg - \frac{1}{2}\rho C_d A v^2$ |
| **Terminal velocity ($v_t$)** | $v_t = \frac{mg}{b}$ | $v_t = \sqrt{\frac{2mg}{\rho C_d A}}$ |
| **Velocity from rest ($v_0 = 0$)** | $v(t) = v_t\left(1 - e^{-bt/m}\right)$ | $v(t) = v_t\tanh\left(\frac{gt}{v_t}\right)$ |
| **Mass scaling of $v_t$** | $v_t \propto m$ | $v_t \propto \sqrt{m}$ |

![[phys1-3-03-drag-terminal-velocity.png|560]]
*Normalized downward speed $v/v_t$ versus $t/\tau$ comparing vacuum free fall, linear drag, and quadratic drag (a), and descent FBDs showing $F_d < mg$ during acceleration versus $F_d = mg$ at terminal speed (b).*

> [!example] Worked Example 6. Linear Fluid Drag and Characteristic Time Constant
> A small sensor sphere of mass $m = 0.080\text{ kg}$ is released from rest in a viscous oil where drag obeys $F_d = bv$ with $b = 0.16\text{ N}\cdot\text{s/m}$ ($g = 9.81\text{ m/s}^2$; buoyancy is neglected). Find:
> (a) the terminal speed $v_t$ and time constant $\tau$;
> (b) the speed at $t = 0.80\text{ s}$; and
> (c) the time required to reach $90\%$ of $v_t$.
>
> **Basis.** Linear drag model $v(t) = v_t(1 - e^{-t/\tau})$ with $v_t = mg/b$ and $\tau = m/b$.
>
> **Step 1. Compute terminal speed $v_t$ and time constant $\tau$.**
> $$v_t = \frac{mg}{b} = \frac{(0.080\text{ kg})(9.81\text{ m/s}^2)}{0.16\text{ N}\cdot\text{s/m}} = 4.905\text{ m/s}$$
> $$\tau = \frac{m}{b} = \frac{0.080\text{ kg}}{0.16\text{ N}\cdot\text{s/m}} = 0.500\text{ s}$$
>
> **Step 2. Evaluate $v(0.80\text{ s})$.**
> $$v(0.80\text{ s}) = (4.905\text{ m/s})\left(1 - e^{-0.80\text{ s}/0.500\text{ s}}\right) = (4.905\text{ m/s})\left(1 - e^{-1.60}\right)$$
> $$v(0.80\text{ s}) = 3.915\text{ m/s}$$
>
> **Step 3. Solve for $t_{90\%}$ where $1 - e^{-t/\tau} = 0.90$.**
> $$e^{-t/\tau} = 0.10 \implies t_{90\%} = -\tau\ln(0.10) = -(0.500\text{ s})(-2.3026)$$
> $$t_{90\%} = 1.151\text{ s}$$
>
> > [!success] Answer
> > (a) $v_t = 4.91\text{ m/s}$, $\tau = 0.500\text{ s}$; (b) $v(0.80\text{ s}) = 3.92\text{ m/s}$; (c) $t_{90\%} = 1.15\text{ s}$.

> [!example] Worked Example 7. Quadratic Aerodynamic Drag on a Falling Steel Sphere
> A $2.0\text{ kg}$ steel sphere of diameter $D = 0.12\text{ m}$ ($C_d = 0.47$) is dropped from rest in air ($\rho = 1.225\text{ kg/m}^3$, $g = 9.81\text{ m/s}^2$). Find its terminal velocity $v_t$ and its downward speed $3.0\text{ s}$ after release.
>
> **Basis.** Quadratic drag $F_d = \frac{1}{2}\rho C_d A v^2$ with circular frontal area $A = \pi D^2/4$.
>
> **Step 1. Compute projected frontal area $A$.**
> $$A = \frac{\pi D^2}{4} = \frac{\pi (0.12\text{ m})^2}{4} = 0.011310\text{ m}^2$$
>
> **Step 2. Compute terminal velocity $v_t$.**
> $$v_t = \sqrt{\frac{2mg}{\rho C_d A}} = \sqrt{\frac{2(2.0\text{ kg})(9.81\text{ m/s}^2)}{(1.225\text{ kg/m}^3)(0.47)(0.011310\text{ m}^2)}}$$
> $$v_t = 77.63\text{ m/s}$$
>
> **Step 3. Compute downward speed at $t = 3.0\text{ s}$.**
> $$v(3.0\text{ s}) = v_t \tanh\left(\frac{gt}{v_t}\right) = (77.63\text{ m/s})\tanh\left(\frac{(9.81\text{ m/s}^2)(3.0\text{ s})}{77.63\text{ m/s}}\right)$$
> $$v(3.0\text{ s}) = (77.63\text{ m/s})\tanh(0.3791) = 28.10\text{ m/s}$$
>
> > [!success] Answer
> > $v_t = 77.6\text{ m/s}$; at $t = 3.0\text{ s}$, $v = 28.1\text{ m/s}$.

---

## 4. Circular dynamics and D'Alembert's principle

### 4.1 Inertial-frame centripetal force versus D'Alembert's reversed effective force

A particle moving along a curved path of radius $r$ at instantaneous speed $v$ has a centripetal (normal) acceleration $a_n = v^2/r = r\omega^2$ directed radially inward toward the center of curvature *(Capote & Mandawe p. 363)*. By Newton's Second Law in an **inertial frame**, a real net inward radial force called the **centripetal force** produces this acceleration:
$$\sum F_n = m a_n = \frac{mv^2}{r} = mr\omega^2$$

Centripetal force is the net inward component of tension, gravity, normal force, or static friction rather than a separate physical interaction.

> [!warning] Authority & Convention Flag: Centripetal Force vs. Centrifugal Force / REF
> Philippine board reviewers and Engineering Mechanics texts (including Capote & Mandawe pp. 363–364 and Lesson 13/14 slides) frequently compute the **"centrifugal force"** $F_c = mv^2/r$ directly as an outward vector in force polygons[^centrifugal-frame]. Keep both viewpoints straight:
> 1. **Inertial-frame physics (Newtonian):** Only real inward forces act on the particle, and their radial sum equals $mv^2/r$ toward the center. There is no outward physical force pushing a car or pendulum bob away from the axis.
> 2. **D'Alembert's Principle (Engineering Mechanics / board convention):** Rewrites $\sum \mathbf{F} = m\mathbf{a}$ as $\sum \mathbf{F} - m\mathbf{a} = \mathbf{0}$ by introducing a fictitious **Reversed Effective Force ($\text{REF} = -m\mathbf{a}$)** acting opposite the acceleration vector *(Capote & Mandawe p. 363; Lesson 13, slides 39–40)*. Because $a_n$ points inward, the normal $\text{REF}$ ($mv^2/r$) points **radially outward**—and this outward normal $\text{REF}$ is what engineering mechanics texts call the **centrifugal force** *(Capote & Mandawe p. 363)*.
>
> Both methods produce **identical** scalar equations for tension, normal force, and speed, as long as you never double-count $mv^2/r$ on both sides of the same equation.

> [!info] D'Alembert's Principle
> **D'Alembert's Principle** converts a dynamics problem into an equivalent static-equilibrium problem by adding the **reversed effective force** ($\text{REF} = -m\mathbf{a} = -\frac{W}{g}\mathbf{a}$) opposite the acceleration vector:
> $$\sum \mathbf{F} + \mathbf{REF} = \mathbf{0} \quad (\text{e.g., } P - F - \text{REF} = 0)$$
> In rectilinear motion, $\text{REF} = ma$ opposes the linear acceleration; in curvilinear motion, the normal $\text{REF}_n = mv^2/r$ points radially outward and the tangential $\text{REF}_t = ma_t$ opposes tangential acceleration[^capote364-tangential][^capote364-at].
>
> *(Capote & Mandawe pp. 363–364; Lesson 13, slides 39–40)*

> [!tip] Quick fact
> Centrifugal force (magnitude $F_c = mv^2/r$) is **directly proportional to the square of the tangential velocity** ($v^2$) and **inversely proportional to the radius of curvature** ($r$) *(Lesson 13, slide 5; Lesson 14, slides 10, 149)*.

![[phys1-3-04-conical-pendulum-dalembert.png|560]]
*Conical pendulum showing real forces ($T, W$) versus D'Alembert's outward normal REF (a), and rectilinear D'Alembert equilibrium $P - F - ma = 0$ (b).*

### 4.2 Conical Pendulum

In a **conical pendulum**, a bob of mass $m$ attached to a cord of length $L$ sweeps out a horizontal circle of radius $r = L\sin\theta$ at constant speed $v$, while the cord maintains a steady angle $\theta$ from the vertical and vertical height $h = L\cos\theta$ below the pivot *(Capote & Mandawe pp. 364–365)*.

Resolving real forces in the inertial frame (vertical equilibrium and radial centripetal motion):
$$\sum F_y = T\cos\theta - W = 0 \implies T = W\sec\theta$$
$$\sum F_r = T\sin\theta = \frac{mv^2}{r} \implies \tan\theta = \frac{F_n}{W} = \frac{v^2}{gr}$$

Substituting $v = 2\pi r / t$ and $r = h\tan\theta$ gives the period $t$ for one complete revolution:
$$\tan\theta = \frac{4\pi^2 r^2}{g r t^2} = \frac{4\pi^2 (h\tan\theta)}{g t^2} \implies t = 2\pi \sqrt{\frac{h}{g}} = 2\pi \sqrt{\frac{L\cos\theta}{g}}$$

As the speed slows toward zero ($\theta \to 0$), $h = L\cos\theta$ rises toward $L$, so the period approaches its small-angle maximum bound $t_{\max} = 2\pi\sqrt{L/g}$[^capote365-maxtime] *(Capote & Mandawe p. 365)*.

> [!example] Worked Example 8. Conical Pendulum Tension, Speed, and Period
> *(Modeled on Capote & Mandawe pp. 364–365)* A $0.50\text{ kg}$ bob swings as a conical pendulum on a $1.20\text{ m}$ cord inclined at $\theta = 30^\circ$ to the vertical ($g = 9.81\text{ m/s}^2$). Find the cord tension $T$, tangential speed $v$, period of revolution $t$, rotational speed in $\text{rpm}$, and the small-angle maximum period $t_{\max}$.
>
> **Basis.** $r = L\sin\theta$, $h = L\cos\theta$, $T = W\sec\theta$, and $\tan\theta = v^2/(gr)$.
>
> **Step 1. Find orbit radius $r$, vertical height $h$, and weight $W$.**
> $$r = (1.20\text{ m})\sin 30^\circ = 0.600\text{ m}$$
> $$h = (1.20\text{ m})\cos 30^\circ = 1.0392\text{ m}$$
> $$W = mg = (0.50\text{ kg})(9.81\text{ m/s}^2) = 4.905\text{ N}$$
>
> **Step 2. Compute cord tension $T$.**
> $$T = W\sec 30^\circ = \frac{4.905\text{ N}}{\cos 30^\circ} = 5.664\text{ N}$$
>
> **Step 3. Compute tangential speed $v$.**
> $$v = \sqrt{gr\tan\theta} = \sqrt{(9.81\text{ m/s}^2)(0.600\text{ m})(\tan 30^\circ)}$$
> $$v = 1.843\text{ m/s}$$
>
> **Step 4. Compute revolution period $t$, $\text{rpm}$, and small-angle limit $t_{\max}$.**
> $$t = 2\pi\sqrt{\frac{h}{g}} = 2\pi\sqrt{\frac{1.0392\text{ m}}{9.81\text{ m/s}^2}} = 2.045\text{ s}$$
> $$N_{\text{rpm}} = \frac{60\text{ s/min}}{2.045\text{ s/rev}} = 29.34\text{ rpm}$$
> $$t_{\max} = 2\pi\sqrt{\frac{L}{g}} = 2\pi\sqrt{\frac{1.20\text{ m}}{9.81\text{ m/s}^2}} = 2.198\text{ s}$$
>
> > [!success] Answer
> > $T = 5.66\text{ N}$, $v = 1.84\text{ m/s}$, $t = 2.05\text{ s}$ ($29.3\text{ rpm}$), and small-angle maximum period $t_{\max} = 2.20\text{ s}$.

---

## 5. Flat and banked highway curves

When a vehicle rounds a horizontal circular curve of radius $r$ at speed $v$, lateral forces must supply the inward centripetal force $mv^2/r$ without relying on skidding.

### 5.1 Flat (unbanked) curve

On a flat road ($\theta = 0$), the normal force is purely vertical ($N = mg$), so **lateral static friction alone** provides the centripetal force:
$$f_s = \frac{mv^2}{r} \le \mu_s N = \mu_s mg \implies v_{\max,\text{flat}} = \sqrt{\mu_s g r}$$

Notice that vehicle mass $m$ cancels out: a heavy truck and a compact car share the same theoretical flat-curve skid speed for the same tire-pavement $\mu_s$.

### 5.2 Ideally banked curve (zero friction required)

Tilting the roadway by an angle $\theta$ toward the inside of the turn lets the horizontal component of the normal force $N\sin\theta$ supply the entire centripetal force at the design speed $v_{\text{design}}$ *(Capote & Mandawe p. 365)*:
$$N\sin\theta = \frac{mv^2}{r} \quad \text{and} \quad N\cos\theta = mg$$
$$\tan\theta = \frac{v^2}{gr} \implies v_{\text{ideal}} = \sqrt{gr\tan\theta}$$

At $v = v_{\text{ideal}}$, zero lateral tire friction is needed, which keeps the vehicle stable even on wet or icy pavement.

![[phys1-3-05-banked-curve-fbd.png|560]]
*Ideally banked curve with normal force decomposition (a), and rough banked curve at maximum speed showing impending outward skid and D'Alembert force polygon (b).*

### 5.3 Rough Banked Curve (Maximum and Minimum Speeds)

When tire-road static friction ($\mu_s = \tan\phi$) is also present on a banked curve of angle $\theta$:

- **Maximum speed ($v_{\max}$, impending outward skid):** Friction $f_s = \mu_s N$ acts **down the slope** to help keep the vehicle from sliding up and outward. Using the total reaction $R$ tilted at angle $\theta + \phi$ from the vertical *(Capote & Mandawe p. 366)*:
  $$\tan(\theta + \phi) = \frac{v_{\max}^2}{gr} \implies v_{\max} = \sqrt{gr\tan(\theta + \phi)} = \sqrt{gr\frac{\sin\theta + \mu_s\cos\theta}{\cos\theta - \mu_s\sin\theta}}$$
- **Minimum speed ($v_{\min}$, impending inward slip when $\theta > \phi$):** If a vehicle moves too slowly on a steep bank where $\theta > \phi$, friction reverses and acts **up the slope** to stop it from sliding down toward the center:
  $$\tan(\theta - \phi) = \frac{v_{\min}^2}{gr} \implies v_{\min} = \sqrt{gr\tan(\theta - \phi)}$$
  If $\theta \le \phi$, static friction holds the car even at rest ($v_{\min} = 0$).

> [!warning] Angle Limit on $\tan(\theta + \phi)$
> The formula $\tan(\theta + \phi) = v_{\max}^2/(gr)$ requires $\theta + \phi < 90^\circ$. If $\theta + \phi \ge 90^\circ$ (extremely steep banking with high friction), the denominator $\cos\theta - \mu_s\sin\theta \le 0$: normal force grows with $v^2$ faster than friction can saturate, so rigid-body sliding never occurs before structural/tire limits take over.

> [!example] Worked Example 9. Flat vs. Ideally Banked vs. Rough Banked Highway Curve
> A highway turn has radius $r = 120\text{ m}$ and design speed $72.0\text{ km/h}$ ($g = 9.81\text{ m/s}^2$).
> (a) If the road is flat with $\mu_s = 0.30$, what is the maximum safe speed?
> (b) What banking angle $\theta$ makes the curve safe at $72.0\text{ km/h}$ with zero lateral friction?
> (c) With that banking angle $\theta$ and $\mu_s = 0.30$, find the maximum speed $v_{\max}$ and minimum speed $v_{\min}$ before skidding.
>
> **Basis.** Convert $72.0\text{ km/h}$ to $\text{m/s}$, then apply flat, ideal-bank, and $\tan(\theta \pm \phi)$ relations with $\phi = \arctan(\mu_s)$.
>
> **Step 1. Convert design speed to $\text{m/s}$.**
> $$v_{\text{design}} = \frac{72.0\text{ km/h}}{3.6} = 20.00\text{ m/s}$$
>
> **Step 2. Compute maximum speed on a flat curve ($\mu_s = 0.30$).**
> $$v_{\text{flat}} = \sqrt{\mu_s g r} = \sqrt{(0.30)(9.81\text{ m/s}^2)(120\text{ m})} = 18.79\text{ m/s} = 67.7\text{ km/h}$$
>
> **Step 3. Compute ideal banking angle $\theta$ for $20.00\text{ m/s}$.**
> $$\theta = \arctan\left(\frac{v_{\text{design}}^2}{gr}\right) = \arctan\left(\frac{(20.00\text{ m/s})^2}{(9.81\text{ m/s}^2)(120\text{ m})}\right) = \arctan(0.3398) = 18.77^\circ$$
>
> **Step 4. Compute friction angle $\phi$ and rough banked speed limits.**
> $$\phi = \arctan(\mu_s) = \arctan(0.30) = 16.70^\circ$$
> $$v_{\max} = \sqrt{gr\tan(\theta + \phi)} = \sqrt{(9.81\text{ m/s}^2)(120\text{ m})\tan(18.77^\circ + 16.70^\circ)} = 28.96\text{ m/s} = 104.3\text{ km/h}$$
> Since $\theta = 18.77^\circ > \phi = 16.70^\circ$, a nonzero minimum speed exists:
> $$v_{\min} = \sqrt{gr\tan(\theta - \phi)} = \sqrt{(9.81\text{ m/s}^2)(120\text{ m})\tan(18.77^\circ - 16.70^\circ)} = 6.52\text{ m/s} = 23.5\text{ km/h}$$
>
> > [!success] Answer
> > (a) $v_{\text{flat}} = 18.79\text{ m/s}$ ($67.7\text{ km/h}$); (b) $\theta = 18.8^\circ$; (c) $v_{\max} = 28.96\text{ m/s}$ ($104.3\text{ km/h}$), $v_{\min} = 6.52\text{ m/s}$ ($23.5\text{ km/h}$).

---

## 6. Self-checks

> [!question]- 1. A crate sits stationary on a horizontal floor. Are the crate's weight $\mathbf{W}$ and the floor's upward normal force $\mathbf{N}$ a Newton's Third Law action–reaction pair?
> > [!success]- Answer
> > No. Both $\mathbf{W}$ and $\mathbf{N}$ act on the **same body** (the crate), whereas Newton's Third Law pairs always act on **two different bodies** and belong to the same physical interaction. The reaction to $\mathbf{W}$ (Earth pulling the crate down) is the crate pulling Earth upward; the reaction to $\mathbf{N}$ (floor pushing the crate up) is the crate pushing the floor downward.

> [!question]- 2. An elevator moving **upward** is slowing down (decelerating) as it approaches the top floor. Does a bathroom scale under a passenger read more or less than $mg$?
> > [!success]- Answer
> > **Less than $mg$.** Moving upward while slowing down means the acceleration vector $\mathbf{a}$ points **downward** ($a_y < 0$). From $N = m(g + a_y)$, a downward acceleration yields $N < mg$.

> [!question]- 3. A $50\text{ lbm}$ steel billet is shipped from Manila to a lunar base ($g_{\text{moon}} = 5.47\text{ ft/s}^2$). What happens to its mass and its weight?
> > [!success]- Answer
> > Its **mass remains $50\text{ lbm}$** because mass is an intrinsic measure of inertia independent of gravity. Its **weight drops** from $50\text{ lbf}$ on Earth to $W = mg_{\text{moon}}/g_c = 50(5.47)/32.174 = 8.50\text{ lbf}$ on the Moon.

> [!question]- 4. A wooden block sits at rest on an adjustable ramp at $\theta = 20^\circ$ ($\mu_s = 0.50$). If you double the mass of the block by stacking an identical block on top, how do the normal force, maximum static friction, and angle of repose change?
> > [!success]- Answer
> > Both the **normal force** ($N = mg\cos\theta$) and the **maximum static friction** ($f_{s,\max} = \mu_s mg\cos\theta$) **double**, because both scale linearly with $m$. The **angle of repose** ($\theta_r = \arctan\mu_s = 26.6^\circ$) **does not change** because $m$ cancels in $\tan\theta_r = \mu_s$.

> [!question]- 5. Two solid steel balls—one $5\text{ cm}$ in diameter and one $10\text{ cm}$ in diameter—are dropped from a high tower in air (quadratic drag, identical $C_d$). Which reaches a higher terminal speed, and by what factor?
> > [!success]- Answer
> > The **$10\text{ cm}$ ball** reaches a higher terminal speed by a factor of **$\sqrt{2} \approx 1.414$**. Mass scales with $D^3$ ($m \propto D^3$) while frontal area scales with $D^2$ ($A \propto D^2$), so $v_t = \sqrt{2mg/(\rho C_d A)} \propto \sqrt{D^3/D^2} = \sqrt{D}$. Doubling $D$ multiplies $v_t$ by $\sqrt{2}$.

> [!question]- 6. On a rainy day ($\mu_s$ drops near zero), what happens to a car entering a curve banked at $\theta = 15^\circ$ at the exact design speed $v = \sqrt{gr\tan 15^\circ}$?
> > [!success]- Answer
> > It rounds the curve **without skidding**, because at the design speed $v = \sqrt{gr\tan\theta}$, the horizontal component of the normal force ($N\sin\theta$) supplies $100\%$ of the required centripetal force $mv^2/r$ and the required lateral friction force is **zero**.

> [!question]- 7. Why does Capote & Mandawe (p. 365) note that for the maximum period of a conical pendulum you "replace $h$ by $L$"?
> > [!success]- Answer
> > Because $t = 2\pi\sqrt{h/g} = 2\pi\sqrt{L\cos\theta/g}$, and $\cos\theta \le 1$ for every tilt angle. As the angular speed drops toward zero ($\theta \to 0$), $h \to L$ and the period approaches its maximum possible value $t_{\max} = 2\pi\sqrt{L/g}$. (If the bob rotates faster, $\theta$ increases, $h$ shrinks, and the period becomes *shorter*.)

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Weight, Mass, and Acceleration in English Engineering Units ($g_c$ Trap)
- **Spot it:** Given mass in $\text{lbm}$ (or weight in $\text{lbf}$ on Earth) and asked for weight at another $g$ (Moon/planet) or net force/tension in $\text{lbf}$ for a given acceleration in $\text{ft/s}^2$.
- **3-Minute Steps:**
  1. Lock down mass first: if given $W_{\text{earth}}$ in $\text{lbf}$ at standard sea level, $m = W_{\text{earth}}$ numerically in $\text{lbm}$ (otherwise $m = W g_c / g$).
  2. Compute local weight via $W = m g_{\text{local}} / g_c$ ($g_c = 32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$).
  3. Compute dynamic force via $F_{\text{net}} = m a / g_c$; combine with $W$ (e.g., $T = W + ma/g_c$ for upward acceleration).
- **Traps & conventions:** Never plug $\text{lbm} \cdot \text{ft/s}^2$ straight into $\text{lbf}$ without dividing by $32.174$ (or $32.2$). Watch whether options use $32.174$ or $32.2$.
- **Sanity check:** On the Moon ($g \approx \frac{1}{6} g_{\text{earth}}$), weight must drop to roughly $1/6$ of Earth weight while mass stays identical.

### Pattern 2: Single or Coupled Block on a Rough Incline
- **Spot it:** Keywords *"inclined plane"*, *"angle $\theta$"*, *"friction factor $f$ or $\mu$"*, *"push/pull up the plane"*, or two masses linked over a pulley.
- **3-Minute Steps:**
  1. Compute $W = mg$, normal force $N = W\cos\theta$, slope component $W\sin\theta$, and friction $f = \mu N = \mu W\cos\theta$ (add any extra perpendicular push component to $N$ if the force is horizontal!).
  2. Determine direction of motion (compare $W_B$ vs. $W_A\sin\theta$ if coupled). Flip friction opposite motion.
  3. Write one net-force line: $P - W\sin\theta - f = ma$ (single block pushing up) or $a = (W_B - W_A\sin\theta - f_A)/(m_A + m_B)$ (coupled).
- **Traps & conventions:** Using $N = W$ instead of $W\cos\theta$, or forgetting that a *horizontal* force $P_h$ adds $P_h\sin\theta$ to $N$! Check whether friction helps or opposes motion (downhill braking vs. uphill pushing).
- **Sanity check:** $F_{\text{push up}}$ must always exceed $W\sin\theta$; if $\mu$ is small ($0.015$), friction is a tiny correction ($< 2\%$ of $W$).

### Pattern 3: Atwood Machine and Elevator Scales
- **Spot it:** Two hanging masses $m_1, m_2$ over a pulley, or a person/scale accelerating vertically.
- **3-Minute Steps:**
  1. Atwood: $a = \frac{m_2 - m_1}{m_2 + m_1} g$ (larger mass down), then $T = m_1(g + a) = \frac{2 m_1 m_2 g}{m_1 + m_2}$.
  2. Elevator: $N = m(g + a_y)$ with $+a_y$ upward; subtract $a$ when accelerating downward or braking upward.
- **Traps & conventions:** Moving upward while *slowing down* means $a_y < 0$ (scale reads *less* than $mg$). Tension in an Atwood cord is strictly between $m_1 g$ and $m_2 g$, never equal to either weight unless $a = 0$.
- **Sanity check:** If $m_2 = m_1$, $a = 0$ and $T = m_1 g$; if $m_1 \ll m_2$, $a \to g$.

### Pattern 4: Flat Belt Friction
- **Spot it:** Belt, rope, or band brake wrapped over a fixed drum/pulley by angle $\beta$ (degrees or turns), given $\mu$ and one tension.
- **3-Minute Steps:**
  1. Convert wrap angle $\beta$ to **radians**: $\beta = \theta^\circ (\pi/180^\circ) = 2\pi (\text{turns})$.
  2. Identify tight side $T_1$ (the direction of impending slip) and slack side $T_2$.
  3. Solve $T_1 = T_2 e^{\mu\beta}$.
- **Traps & conventions:** Plugging $\beta$ in degrees directly into $e^{\mu\beta}$ blows up the exponential by $180/\pi \approx 57.3\times$!
- **Sanity check:** For half a wrap ($\beta = \pi$) and $\mu = 0.30$, $e^{0.3\pi} \approx 2.57$.

### Pattern 5: Terminal Velocity (Linear vs. Quadratic Drag)
- **Spot it:** *"Terminal speed/velocity"*, *"air resistance proportional to $v$ or $v^2$"*, $C_d$, $\rho$, projected area $A$, or $v(t)$ after release.
- **3-Minute Steps:**
  1. Read the exponent on $v$: linear ($F_d = bv \implies v_t = mg/b$, $v(t) = v_t(1 - e^{-bt/m})$) vs. quadratic ($F_d = \frac{1}{2}\rho C_d A v^2 \implies v_t = \sqrt{2mg/(\rho C_d A)}$).
  2. For spheres, compute $A = \pi D^2/4 = \pi r^2$ (not surface area $4\pi r^2$!).
  3. Check units ($m$ in $\text{kg}$, $\rho$ in $\text{kg/m}^3$, $A$ in $\text{m}^2$).
- **Traps & conventions:** Using total sphere surface area $4\pi r^2$ instead of cross-sectional frontal area $\pi r^2$; omitting the factor of $2$ inside $\sqrt{2mg/(\rho C_d A)}$.
- **Sanity check:** A dense steel sphere in air has $v_t$ in the tens of $\text{m/s}$; a human skydiver belly-down has $v_t \approx 50\text{–}60\text{ m/s}$.

### Pattern 6: Banked Curves & Conical Pendulum
- **Spot it:** *"Banked curve"*, *"ideal banking angle"*, *"about to skid"*, *"conical pendulum"*, radius $r$, speed $v$ (often in $\text{km/h}$ or $\text{mph}$).
- **3-Minute Steps:**
  1. Convert speed $v$ to $\text{m/s}$ ($\div 3.6$ from $\text{km/h}$) or $\text{ft/s}$ ($\times 5280/3600$ from $\text{mph}$).
  2. Pick the right tangent ratio:
     - Ideal bank or conical pendulum: $\tan\theta = v^2/(gr)$.
     - Rough bank maximum speed (skid outward): $\tan(\theta + \phi) = v_{\max}^2/(gr)$ with $\phi = \arctan\mu_s$.
     - Rough bank minimum speed (slip inward, $\theta > \phi$): $\tan(\theta - \phi) = v_{\min}^2/(gr)$.
  3. Conical pendulum extras: $r = L\sin\theta$, $h = L\cos\theta$, $T = W\sec\theta$, $t = 2\pi\sqrt{h/g}$.
- **Traps & conventions:** Mixing $\text{km/h}$ with $g = 9.81\text{ m/s}^2$; confusing $\text{rad/s}$ ($\omega = 2\pi N/60$) with $\text{rpm}$; or adding $+mv^2/r$ twice when mixing inertial and D'Alembert FBDs.
- **Sanity check:** $v_{\min} < v_{\text{ideal}} < v_{\max}$; on a conical pendulum, $T$ is always strictly greater than $W$ ($\sec\theta > 1$).

---

## Appendix A. Formula sheet

### A.1 Newton's laws and weight

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| Equilibrium (1st Law) | $\sum \mathbf{F} = \mathbf{0}$ | $\mathbf{F}$ in $\text{N}$ or $\text{lbf}$ |
| Newton's 2nd Law (SI / BG) | $\sum \mathbf{F} = \frac{d\mathbf{p}}{dt} = m\mathbf{a}$ | $m$ ($\text{kg}$, $\text{slug}$), $a$ ($\text{m/s}^2$, $\text{ft/s}^2$), $F$ ($\text{N}$, $\text{lbf}$) |
| Newton's 2nd Law (English Eng.) | $\sum \mathbf{F} = \frac{m\mathbf{a}}{g_c}$ | $m$ ($\text{lbm}$), $g_c = 32.174\ \text{lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ |
| Weight | $W = mg$ (SI) / $W = \frac{mg}{g_c}$ (Eng.) | $g = 9.80665 \approx 9.81\text{ m/s}^2 = 32.174\text{ ft/s}^2$ |
| Universal Gravitation | $F = G \frac{m_1 m_2}{s^2}$ | $G = 6.670 \times 10^{-11}\text{ N}\cdot\text{m}^2/\text{kg}^2$, $s$ ($\text{m}$) |
| Atwood Machine | $a = \frac{m_2 - m_1}{m_2 + m_1} g,\quad T = \frac{2 m_1 m_2}{m_1 + m_2}g$ | $m_2 > m_1$ ($\text{kg}$), $T$ ($\text{N}$) |
| Elevator Apparent Weight | $N = m(g + a_y)$ | $+a_y$ upward ($\text{m/s}^2$), $N$ ($\text{N}$) |

### A.2 Dry friction and belt friction

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| Static friction bound | $0 \le f_s \le \mu_s N$ | $\mu_s$ dimensionless, $N$ ($\text{N}$, $\text{lbf}$) |
| Kinetic friction | $f_k = \mu_k N$ | $\mu_k$ dimensionless ($\mu_k < \mu_s$) |
| Angle of friction & repose | $\tan\phi = \mu,\quad \theta_r = \phi_s = \arctan\mu_s$ | $\phi, \theta_r$ in degrees or radians |
| Flat belt friction | $\frac{T_1}{T_2} = e^{\mu\beta},\quad \ln\left(\frac{T_1}{T_2}\right) = \mu\beta$ | $T_1 > T_2$ ($\text{N}$, $\text{lbf}$), $\beta$ in **rad** |

### A.3 Fluid drag and terminal velocity

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| Linear drag & terminal speed | $F_d = bv,\quad v_t = \frac{mg}{b},\quad \tau = \frac{m}{b}$ | $b$ ($\text{N}\cdot\text{s/m} = \text{kg/s}$), $v_t$ ($\text{m/s}$), $\tau$ ($\text{s}$) |
| Linear drag $v(t)$ ($v_0=0$) | $v(t) = v_t\left(1 - e^{-bt/m}\right)$ | $t$ ($\text{s}$) |
| Quadratic drag & terminal speed | $F_d = \frac{1}{2}\rho C_d A v^2,\quad v_t = \sqrt{\frac{2mg}{\rho C_d A}}$ | $\rho$ ($\text{kg/m}^3$), $C_d$ (dimensionless), $A$ ($\text{m}^2$) |
| Quadratic drag $v(t)$ ($v_0=0$) | $v(t) = v_t\tanh\left(\frac{gt}{v_t}\right)$ | $t$ ($\text{s}$) |

### A.4 Circular dynamics, D'Alembert's principle, and banked curves

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| D'Alembert dynamic equilibrium | $\sum \mathbf{F} - m\mathbf{a} = \mathbf{0}\quad (\text{REF} = -m\mathbf{a})$ | $\text{REF}$ opposite $\mathbf{a}$ ($\text{N}$, $\text{lbf}$) |
| Centripetal / normal REF | $F_n = m a_n = \frac{mv^2}{r} = m r \omega^2$ | $v$ ($\text{m/s}$), $r$ ($\text{m}$), $\omega$ ($\text{rad/s}$) |
| Conical pendulum | $T = W\sec\theta,\quad \tan\theta = \frac{v^2}{gr},\quad t = 2\pi\sqrt{\frac{h}{g}}$ | $h = L\cos\theta$, $r = L\sin\theta$ ($\text{m}$), $t$ ($\text{s}$) |
| Flat curve max speed | $v_{\max,\text{flat}} = \sqrt{\mu_s g r}$ | $r$ ($\text{m}$), $v$ ($\text{m/s}$) |
| Ideally banked curve | $\tan\theta = \frac{v^2}{gr}$ | $\theta$ bank angle above horizontal |
| Rough banked curve | $\tan(\theta \pm \phi) = \frac{v^2}{gr}$ ($+$ max, $-$ min if $\theta > \phi$) | $\phi = \arctan\mu_s$ |

---

## Appendix B. Board traps

1. **Forgetting $g_c$ in English Engineering units:** Writing $F = ma$ with $m$ in $\text{lbm}$ and $a$ in $\text{ft/s}^2$ gives $\text{lbm}\cdot\text{ft/s}^2$ instead of $\text{lbf}$, so you must always divide by $g_c = 32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ *(Topic patterns; Section 1.2)*.
2. **Equating mass and weight:** Mass ($m$) is invariant from Earth to the Moon; weight ($W = mg$ or $mg/g_c$) changes with local $g$ *(Lesson 14, slide 70)*.
3. **Treating normal force $N$ as equal to $W$:** On an inclined plane, $N = W\cos\theta$ (or $W\cos\theta + P\sin\theta$ if a horizontal push $P$ is applied). Never assume $N = mg$ *(Lesson 13, slide 22)*.
4. **Assuming static friction is always $\mu_s N$:** Static friction equals whatever value balances the applied tangential force, up to the ceiling $\mu_s N$. Only at impending slip does $f_s = \mu_s N$ *(Section 2.1)*.
5. **Canceling action–reaction pairs on one FBD:** Action and reaction forces act on *different* bodies, so only one of the pair appears on any single body's FBD *(Section 1.3)*.
6. **Degree wrap angle in belt friction:** Substituting $\beta$ in degrees into $T_1 = T_2 e^{\mu\beta}$ is wrong; convert $\beta$ to radians first *(Capote & Mandawe p. 344)*.
7. **Sign of elevator acceleration during braking:** Moving upward and *slowing down* means acceleration points *downward*, so scale normal force $N = m(g - |a|)$ is *less* than $mg$ *(Section 1.3)*.
8. **Double-counting centripetal force and centrifugal REF:** Use either $\sum F_{\text{inward}} = mv^2/r$ (inertial frame) or $\sum F_{\text{inward}} - mv^2/r = 0$ (D'Alembert frame), never both on opposite sides *(Section 4.1)*.
9. **Capote p. 364 misprints:** Capote & Mandawe p. 364 mislabels the tangential REF ($F_t = ma_t$) as "Centrifugal force" and writes $a_t = V/t$. Centrifugal force is the *normal* REF ($mv^2/r$), and $a_t = dv/dt = r\alpha$ in general *(Capote & Mandawe p. 364)*.
10. **Lesson 14 Slide 135 proportionality typo:** The slide writes "acceleration that is directly proportional to the mass"; Newton's Second Law gives $a = F_{\text{net}}/m$, so acceleration is **inversely** proportional to mass *(Lesson 14, slide 135)*.
11. **Using surface area $4\pi r^2$ in quadratic drag:** The drag equation $F_d = \frac{1}{2}\rho C_d A v^2$ uses the **projected frontal area** $A = \pi r^2 = \pi D^2/4$ *(Section 3.2)*.
12. **Forgetting $\text{km/h} \to \text{m/s}$ in banked curves:** Highway curve speeds are almost always stated in $\text{km/h}$ or $\text{mph}$; divide $\text{km/h}$ by $3.6$ before computing $v^2/(gr)$ *(Section 5.3)*.

---

## Appendix C. Source index

### C.1 Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Ch. 13

| Page | Source Topic | Pack Section |
|---|---|---|
| 344 | B.3 Friction (block $F = \mu N$, $\mu = \tan\phi$; belt friction $T_1/T_2 = e^{\mu\beta}$) | Section 2.1, Section 2.2, Example 5 |
| 346–347 | Parabolic cables and catenary | Not used (statics topic; deferred outside particle dynamics) |
| 354 | Area moments of inertia (quarter circle, sector) | Not used (statics / strength of materials topic) |
| 361 | Angular relations; C.2 Dynamics–Kinetics; Newton's First Law | Section 1, Section 1.1 |
| 362 | Newton's Second Law, Third Law, Universal Gravitation | Section 1.2, Section 1.3 |
| 363 | D'Alembert's Principle (rectilinear); Curvilinear motion normal REF | Section 4.1 |
| 364 | Tangential REF (misprint footnoted); Conical pendulum | Section 4.1, Section 4.2, Example 8 |
| 365 | Conical pendulum legend; Ideal banking of highway curves | Section 4.2, Section 5.2, Example 9 |
| 366 | Rough banked curve $\tan(\theta+\phi) = v^2/(gr)$; Centroidal rotation | Section 5.3, Example 9 (rotation deferred to Pack 5) |

### C.2 Lesson 13 — Mechanics & Strength of Materials (Selected Slides)

| Slide(s) | Topic | Pack Section |
|---|---|---|
| 2, 11 | Mechanics, dynamics, kinetics vs. kinematics | Section 1 |
| 5 | Centrifugal force proportionality ($v^2$) | Section 4.1 |
| 14–15 | Force characteristics; equilibrium conditions | Section 1, Section 1.1 |
| 22–23 | Normal force perpendicular to surface; definition of friction | Section 2, Section 2.1 |
| 33 | Free-Body Diagram definition | Section 2 |
| 39–40 | D'Alembert's principle and relation to Newton's 2nd Law | Section 4.1 |
| 70 | Dimension of acceleration $\times$ mass = weight | Section 1.2 |
| 73 | Factors governing dry friction coefficient ($\mu$) | Section 2.1 |
| Other slides | Statics, centroids, stress/strain, moments of inertia | Not used (outside Pack 3 dynamics scope) |

### C.3 Lesson 14 — Physics (Selected Slides)

| Slide(s) | Topic | Pack Section |
|---|---|---|
| 10, 149 | Centrifugal force dependence on $v^2$ | Section 4.1 |
| 22 | Linear momentum as function of force and time | Section 1.2 (impulse–momentum continued in Pack 4) |
| 29, 127–128, 135, 144 | Newton's Second Law (rate of change of momentum; slide 135 typo footnoted) | Section 1.2 |
| 35, 76, 79–80 | Standard gravity, slug, dyne, erg (not force) | Section 1.2 |
| 68–75, 77–78 | Weight vs. mass, inertia, force definition | Section 1, Section 1.1, Section 1.2 |
| 125–126, 129 | Newton's Third Law, First Law, historical attribution | Section 1.1, Section 1.3 |
| 145–146 | Terminal speed and unequal fall times in air | Section 3 |
| Other slides | Heat, work/energy, collisions, hydrostatics, projectile kinematics | Not used (covered in Pack 2, Pack 4, or Thermodynamics) |

---

[^slide135-mass]: **Source typo:** Lesson 14, slide 135 reads *"an acceleration that is directly proportional to the mass of the body."* By Newton's Second Law ($a = F_{\text{net}}/m$), acceleration is **inversely** proportional to mass (as correctly stated in Lesson 14, slide 29 and Capote & Mandawe p. 362).

[^centrifugal-frame]: **Frame convention:** In an inertial reference frame, no outward centrifugal force acts on the body; the real inward forces sum to the centripetal force $mv^2/r$. In a co-rotating non-inertial frame—or in D'Alembert's static-equilibrium representation—the outward quantity $mv^2/r$ enters as an apparent inertial force (the normal Reversed Effective Force).

[^capote364-tangential]: **Source misprint:** Capote & Mandawe (p. 364) heads the tangential inertial reaction as *"The tangential REF: (Centrifugal force)"*. The centrifugal force is the **normal** (radial) REF $F_n = m v^2/r$ shown on p. 363; the tangential REF $F_t = m a_t$ acts tangent to the path and opposes tangential acceleration rather than pointing radially outward.

[^capote364-at]: **Source simplification:** Capote & Mandawe (p. 364) prints $a_t = V/t = r\alpha$. The relation $a_t = V/t$ holds only for constant tangential acceleration starting from $V_0 = 0$; the general definition is $a_t = dv/dt = r\alpha$.

[^capote365-maxtime]: **Conical pendulum limit:** Capote & Mandawe (p. 365) writes *"Note: for maximum time replace $h$ by $L$."* Since $h = L\cos\theta \le L$, the period $t = 2\pi\sqrt{h/g}$ increases as $\theta \to 0$ and reaches its upper bound $t_{\max} = 2\pi\sqrt{L/g}$ in the small-angle limit.
