---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic:
  - "Mass, force & gravity"
concepts:
  - "Work and energy"
  - "Conservation of energy"
  - "Impulse and momentum"
  - "Collisions"
  - "Rocket propulsion"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Chapter 13 Physics - Mechanics, pp. 368-371, 373"
  - "Lesson 14 Physics Reviewer Deck (slides 4-7, 13-14, 22, 31, 81-124)"
  - "Lesson 13 Mechanics & Strength of Materials Deck (slides 3-4, 7)"
  - "ES Mechanical Engineering Review Conversion & Constants Tables (pp. 1-2, 9, 13)"
tags:
  - work-energy-power
  - conservation-of-energy
  - impulse-momentum
  - collisions
  - rocket-propulsion
---

# Work, Energy, Power, and Linear Momentum

> [!abstract] Overview
> - **Work, variable forces, and power:** constant-force dot product, Hooke's law spring work, graphical integration under $F(x)$, instantaneous and average power, and machine efficiency across SI, CGS, and English units.
> - **Energy and conservation:** kinetic energy, the Work-Energy Theorem, conservative vs. non-conservative forces, gravitational and elastic potential energy, energy diagrams with turning points and equilibrium stability, and energy conservation with friction.
> - **Linear momentum and impulse:** momentum in SI and English ($\text{lb}_m$/slug) systems, Newton's Second Law in rate form, the Impulse-Momentum Theorem, and isolated-system conservation.
> - **Collisions and restitution:** elastic, inelastic, and completely inelastic impacts, coefficient of restitution $e$, kinetic energy loss, drop-and-rebound heights, oblique wall bounces, and the two-stage ballistic pendulum.
> - **Center of mass and propulsion:** discrete and continuous center of mass, center-of-mass motion under external forces, and variable-mass rocket thrust and velocity gain.

**Sources.** Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13 *Physics - Mechanics*, pp. 368–371 and 373 (cited as Capote & Mandawe); *Lesson 14 Physics Reviewer Deck*, slides 4–7, 13–14, 22, 31, and 81–124 (cited as Lesson 14); *Lesson 13 Mechanics & Strength of Materials Deck*, slides 3–4 and 7 (cited as Lesson 13); and *ES Mechanical Engineering Review Conversion & Constants Tables*, pp. 1–2, 9, and 13 (cited as ES Tables). Standard calculus-based mechanics derivations bridge the formula sheets and reviewer items.

**How to read this pack.** Sections 1 and 2 develop energy methods for problems connecting force, displacement, and speed without solving for time. Sections 3 and 4 develop momentum methods for short-duration impacts where forces peak sharply over brief intervals. Section 5 extends momentum conservation to continuous mass distributions and rockets. Worked examples appear inside each section immediately after the equations they use.

**Assumed background.** Unit conversions and $g_c$ from [[M2B.1 Units, Dimensions, Conversions, and Measurement]]; free-body diagrams, friction, and Newton's Laws from [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]; rotational inertia and gravitation (covered in [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]) connect directly at the end of Sections 2 and 3.

---

## 1. Work, variable forces, and power

### 1.1 Constant-force work and zero-work conditions

> [!info] Mechanical work ($W$)
> **Work** is the scalar energy transfer produced when a force acts through a displacement of its point of application *(Lesson 14, slide 81)*.
>
> Formula: $W = \mathbf{F}\cdot\mathbf{s} = Fs\cos\theta$ (constant force along a straight path)
>
> Units: joule ($\text{J} = \text{N}\cdot\text{m}$) in SI; $\text{erg} = \text{dyne}\cdot\text{cm} = 10^{-7}\ \text{J}$ in CGS; $\text{ft}\cdot\text{lb}_f$ in English ($1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$) *(Capote & Mandawe p. 368; ES Tables pp. 1, 9)*.
>
> Example: a $200\ \text{lb}_f$ force pulling $2\ \text{ft}$ at $28^\circ$ above the horizontal does $W = 200\cos 28^\circ(2) = 353.2\ \text{ft}\cdot\text{lb}_f$.

Work is a **scalar** quantity whose sign depends on the angle $\theta$ between the force vector $\mathbf{F}$ and the displacement vector $\mathbf{s}$ *(Lesson 14, slides 86, 89)*:

- **Positive work ($0^\circ \le \theta < 90^\circ$):** the force component along motion assists the displacement and adds energy to the body.
- **Zero work ($\theta = 90^\circ$, $F = 0$, or $s = 0$):** a force acting perpendicular to the displacement does zero work. Examples include the normal force on a flat or inclined track, centripetal force in uniform circular motion, and gravity acting on a body carried horizontally parallel to the Earth's surface *(Lesson 14, slides 86, 90)*.[^lesson14-erg]
- **Negative work ($90^\circ < \theta \le 180^\circ$):** the force opposes motion and removes kinetic energy from the body, as kinetic friction does on a sliding block.

When lifting a body of mass $m$ vertically upward at constant velocity over height $h$, the applied lifting force equals its weight $W_g = mg$ (SI) or $W_g = mg/g_c$ (English), so the work done against gravity is *(Lesson 14, slide 88)*:

$$W_{\text{lift}} = mgh \quad \text{(SI)}, \qquad W_{\text{lift}} = \frac{mgh}{g_c} \quad \text{(English)}$$

> [!tip] Quick fact
> - Work is zero whenever the force is perpendicular to the displacement ($\theta = 90^\circ$) or the displacement is zero *(Lesson 14, slides 86, 90)*.
> - A closed rigid-vessel (isometric) thermodynamic boundary does zero boundary work because $dV = 0$ *(Lesson 14, slide 16)*.
> - Key energy equivalents: $1\ \text{J} = 1\ \text{N}\cdot\text{m} = 10^7\ \text{erg}$, $1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$, $1\ \text{Btu} = 778\ \text{ft}\cdot\text{lb}_f = 1.055\ \text{kJ}$, and $1\ \text{kWh} = 3600\ \text{kJ}$ *(ES Tables pp. 1, 9)*.

### 1.2 Variable forces and Hooke's law

When either the magnitude or direction of $\mathbf{F}$ changes along a curved path from position $\mathbf{r}_1$ to $\mathbf{r}_2$, work is the **line integral** of the tangential force component along the displacement:

$$W = \int_{\mathbf{r}_1}^{\mathbf{r}_2} \mathbf{F}\cdot d\mathbf{r} = \int_{x_1}^{x_2} F_x(x)\,dx + \int_{y_1}^{y_2} F_y(y)\,dy + \int_{z_1}^{z_2} F_z(z)\,dz$$

For one-dimensional motion along $x$, **$W$ equals the signed area under the $F_x(x)$ vs. $x$ curve** between $x_1$ and $x_2$.

![[phys1-4-01-work-variable-force.png|560]]
*Left: force decomposition showing why only $F\cos\theta$ does work along horizontal displacement $s$. Right: variable-force work as the area under $F_{\text{ext}}(x) = kx$ from $x_1$ to $x_2$.*

An ideal linear spring obeys **Hooke's law**: when deformed by displacement $x$ from its unstretched equilibrium length ($x = 0$), the restoring force exerted **by the spring** is $F_s = -kx$, where $k$ is the spring constant ($\text{N/m}$ or $\text{lb}_f/\text{ft}$). Integrating from $x_1$ to $x_2$ gives the work done **by the spring on the body**:

$$W_s = \int_{x_1}^{x_2} (-kx)\,dx = \frac{1}{2}k\left(x_1^2 - x_2^2\right)$$

The external force required to hold or slowly deform the spring is $F_{\text{ext}} = +kx$, so the work done **by the external agent on the spring** is opposite in sign:

$$W_{\text{ext}} = \int_{x_1}^{x_2} kx\,dx = \frac{1}{2}k\left(x_2^2 - x_1^2\right)$$

Stretching or compressing a spring further from equilibrium ($|x_2| > |x_1|$) makes $W_s < 0$ (the spring opposes the motion and absorbs energy) and $W_{\text{ext}} > 0$. Notice also that compressing a spring by $x$ stores the same elastic energy as stretching it by $x$, because $x^2$ is always positive.

> [!example] Worked Example 1. Constant inclined pull and spring compression
> (a) A horizontal block is pulled $2.0\ \text{ft}$ along a floor by a constant $200\ \text{lb}_f$ force directed $28^\circ$ above the horizontal. Find the work done by the force in $\text{ft}\cdot\text{lb}_f$ and in joules. (b) Separately, a spring of stiffness $k = 1800\ \text{N/m}$ is compressed from $x_1 = 4.0\ \text{cm}$ to $x_2 = 10.0\ \text{cm}$. Find the work done by the external compressing force and by the spring.
>
> **Basis.** Constant force at angle $\theta = 28^\circ$ on a straight path ($1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$); linear elastic spring obeying Hooke's law with $x = 0$ at free length.
>
> **Part (a): Constant inclined force**
> $$W = F\cos\theta\,s = (200\ \text{lb}_f)(\cos 28^\circ)(2.0\ \text{ft}) = (200)(0.88295)(2.0) = 353.18\ \text{ft}\cdot\text{lb}_f$$
> $$W_{\text{SI}} = (353.18\ \text{ft}\cdot\text{lb}_f)\left(1.3558\ \frac{\text{J}}{\text{ft}\cdot\text{lb}_f}\right) = 478.85\ \text{J}$$
>
> **Part (b): Spring compression**
> $$x_1 = 0.040\ \text{m}, \qquad x_2 = 0.100\ \text{m}$$
> $$W_{\text{ext}} = \frac{1}{2}k\left(x_2^2 - x_1^2\right) = \frac{1}{2}(1800\ \text{N/m})\left[(0.100\ \text{m})^2 - (0.040\ \text{m})^2\right] = 900(0.0100 - 0.0016) = 7.56\ \text{J}$$
> $$W_s = -W_{\text{ext}} = -7.56\ \text{J}$$
>
> > [!success] Answer
> > (a) $W = 353.2\ \text{ft}\cdot\text{lb}_f$ ($478.9\ \text{J}$, or $478.91\ \text{J}$ using the rounded board factor $1.356$). (b) $W_{\text{ext}} = +7.56\ \text{J}$ on the spring; $W_s = -7.56\ \text{J}$ done by the spring.

### 1.3 Power and mechanical efficiency

> [!info] Mechanical power ($P$)
> **Power** is the time rate of doing work or transferring energy *(Capote & Mandawe p. 368; Lesson 14, slide 91)*.
>
> Formula: $P_{\text{avg}} = \dfrac{W}{\Delta t}$, $\quad P = \dfrac{dW}{dt} = \mathbf{F}\cdot\mathbf{v} = Fv\cos\theta$
>
> Units: watt ($\text{W} = \text{J/s} = \text{N}\cdot\text{m/s}$), kilowatt ($\text{kW} = 1\ \text{kJ/s}$), English horsepower ($1\ \text{hp} = 550\ \text{ft}\cdot\text{lb}_f/\text{s} = 33{,}000\ \text{ft}\cdot\text{lb}_f/\text{min} = 746\ \text{W}$), and metric horsepower ($1\ \text{MHP} = 75\ \text{kg}_f\cdot\text{m/s} = 0.736\ \text{kW}$) *(Capote & Mandawe pp. 368–369; Lesson 14, slides 14, 92–93; ES Tables pp. 2, 13)*.
>
> Example: lifting $4000\ \text{kg}$ by $100\ \text{m}$ in $10\ \text{s}$ requires $P_{\text{out}} = 4000(9.81)(100)/10 = 392.4\ \text{kW}$.

In real machines, **friction** dissipates part of the supplied energy as heat, so delivered output power is always less than input power *(Lesson 14, slide 95)*. **Mechanical efficiency** $\eta$ relates output to input:

$$\eta = \frac{P_{\text{out}}}{P_{\text{in}}} = \frac{W_{\text{out}}}{W_{\text{in}}} = \frac{\text{AMA}}{\text{IMA}} \le 1$$

where actual mechanical advantage is $\text{AMA} = F_{\text{load}}/F_{\text{effort}}$ and ideal mechanical advantage is $\text{IMA} = s_{\text{effort}}/s_{\text{load}}$ *(Lesson 14, slides 162–163)*.

> [!warning] Symbol collision in Capote & Mandawe (pp. 368–371)
> Capote & Mandawe use uppercase **$P$** for **power** on pp. 368–369 and the exact same uppercase **$P$** for **linear momentum** on pp. 370–371.[^capote-p-collision] In this pack, $P$ denotes power and $\mathbf{p}$ (lowercase) denotes linear momentum.

> [!example] Worked Example 2. Accelerating vehicle power on an incline with drag
> A $2000\ \text{kg}$ car travels up a road of slope $1\text{ vertical} : 10\text{ horizontal}$ at an instantaneous speed of $v = 25\ \text{m/s}$ while accelerating at $a = 0.85\ \text{m/s}^2$. Aerodynamic drag resists motion with $F_d = 0.30 v^2$ (with $F_d$ in newtons and $v$ in $\text{m/s}$), and the drivetrain efficiency is $\eta = 82\%$. Find the required tractive force at the wheels, the wheel power in $\text{kW}$, and the engine power in $\text{kW}$ and $\text{hp}$.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; $1\ \text{hp} = 746\ \text{W}$; slope $1:10$ gives $\sin\theta = 1/\sqrt{1^2 + 10^2} = 1/\sqrt{101}$.
>
> **Step 1: Resolve forces along the incline**
> $$\sin\theta = \frac{1}{\sqrt{101}} = 0.09950$$
> $$W\sin\theta = mg\sin\theta = (2000\ \text{kg})(9.81\ \text{m/s}^2)(0.09950) = 1952.26\ \text{N}$$
> $$F_d = 0.30(25\ \text{m/s})^2 = 187.50\ \text{N}$$
> $$F_{\text{tractive}} = ma + mg\sin\theta + F_d = (2000)(0.85) + 1952.26 + 187.50 = 1700.0 + 1952.26 + 187.50 = 3839.76\ \text{N}$$
>
> **Step 2: Compute instantaneous wheel power and engine power**
> $$P_{\text{wheel}} = F_{\text{tractive}}\,v = (3839.76\ \text{N})(25\ \text{m/s}) = 95{,}994\ \text{W} = 95.99\ \text{kW}$$
> $$P_{\text{engine}} = \frac{P_{\text{wheel}}}{\eta} = \frac{95.994\ \text{kW}}{0.82} = 117.07\ \text{kW}$$
> $$P_{\text{engine, hp}} = \frac{117{,}066\ \text{W}}{746\ \text{W/hp}} = 156.92\ \text{hp}$$
>
> > [!success] Answer
> > $F_{\text{tractive}} = 3840\ \text{N}$ ($3.84\ \text{kN}$), $P_{\text{wheel}} = 96.0\ \text{kW}$, and $P_{\text{engine}} = 117.1\ \text{kW}$ ($156.9\ \text{hp}$).

---

## 2. Kinetic energy, potential energy, and energy conservation

### 2.1 Kinetic energy and the Work-Energy Theorem

> [!info] Kinetic energy ($K$)
> **Kinetic energy** is the scalar energy a body possesses by virtue of its motion *(Lesson 14, slides 97–98, 105)*.
>
> Formula: $K = \dfrac{1}{2}mv^2$ (SI or slugs); $\quad K = \dfrac{mv^2}{2g_c} = \dfrac{W_gv^2}{2g}$ (English $\text{lb}_m$ or weight $\text{lb}_f$)
>
> Units: $\text{J}$ (SI), $\text{erg}$ (CGS), $\text{ft}\cdot\text{lb}_f$ (English).
>
> Example: doubling speed $v$ quadruples kinetic energy ($K \propto v^2$) *(Lesson 14, slide 106)*.

For a particle of constant mass $m$ moving under net force $\mathbf{F}_{\text{net}}$, Newton's Second Law gives $\mathbf{F}_{\text{net}}\cdot d\mathbf{r} = m\frac{d\mathbf{v}}{dt}\cdot\mathbf{v}\,dt = d\left(\frac{1}{2}mv^2\right)$. Integrating from initial state $1$ to final state $2$ yields the **Work-Energy Theorem** *(Capote & Mandawe p. 369; Lesson 14, slide 84)*:

$$W_{\text{net}} = W_{\text{positive}} - |W_{\text{negative}}| = \Delta K = K_2 - K_1 = \frac{1}{2}mv_2^2 - \frac{1}{2}mv_1^2$$

> [!warning] Missing $g_c$ in Capote & Mandawe (pp. 368–369)
> Capote & Mandawe write $PE = mgh$ and $KE = \frac{1}{2}mV^2$ while listing $m$ in "kg, gm, and slug or $\text{lb}_m$" and energy in "Joules, erg, and ft-lb" *(Capote & Mandawe pp. 368–369)*. When $m$ is in **slugs**, $PE = mgh$ and $KE = \frac{1}{2}mv^2$ hold directly. When $m$ is in **$\text{lb}_m$**, you must divide by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ to obtain $\text{ft}\cdot\text{lb}_f$; otherwise your answer is off by a factor of $32.174$.[^capote-gc]

> [!example] Worked Example 3. English kinetic energy and braking distance
> A steel cube having a mass of $490\ \text{lb}_m$ (weight $490\ \text{lb}_f$ at standard gravity) moves along a horizontal conveyor at $6.0\ \text{mph}$ ($8.80\ \text{ft/s}$). (a) Compute its kinetic energy in $\text{ft}\cdot\text{lb}_f$. (b) If the conveyor locks and the cube slides to rest against kinetic friction $\mu_k = 0.28$, find the stopping distance $s$.
>
> **Basis.** $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ ($1\ \text{mph} = 5280/3600 = 1.4667\ \text{ft/s}$); horizontal track so $N = W_g = 490\ \text{lb}_f$.
>
> **Step 1: Convert speed and compute kinetic energy**
> $$v_1 = \left(6.0\ \frac{\text{mi}}{\text{h}}\right)\left(\frac{5280\ \text{ft/mi}}{3600\ \text{s/h}}\right) = 8.80\ \text{ft/s}$$
> $$K_1 = \frac{mv_1^2}{2g_c} = \frac{(490\ \text{lb}_m)(8.80\ \text{ft/s})^2}{2\left(32.174\ \frac{\text{lb}_m\cdot\text{ft}}{\text{lb}_f\cdot\text{s}^2}\right)} = \frac{37{,}945.6}{64.348} = 589.69\ \text{ft}\cdot\text{lb}_f$$
>
> **Step 2: Apply the Work-Energy Theorem to stopping**
> $$W_{\text{net}} = -\mu_k N s = K_2 - K_1 = 0 - 589.69\ \text{ft}\cdot\text{lb}_f$$
> $$s = \frac{589.69\ \text{ft}\cdot\text{lb}_f}{(0.28)(490\ \text{lb}_f)} = \frac{589.69}{137.20} = 4.298\ \text{ft}$$
>
> > [!success] Answer
> > (a) $K_1 = 589.7\ \text{ft}\cdot\text{lb}_f$ (or $589.2\ \text{ft}\cdot\text{lb}_f$ if using rounded $g = 32.2\ \text{ft/s}^2$). (b) Stopping distance $s = 4.30\ \text{ft}$.

### 2.2 Conservative forces, potential energy, and energy diagrams

A force is **conservative** when the work it does on a particle moving between two points depends only on the initial and final positions and is **independent of the path taken** *(Lesson 14, slide 104)*. Equivalently, the work around any closed loop is zero: $\oint \mathbf{F}\cdot d\mathbf{r} = 0$. Gravity and ideal springs are conservative; kinetic friction and aerodynamic drag are **non-conservative** because their work is path-dependent and converts mechanical energy into thermal energy.

Every conservative force defines a **potential energy** function $U(\mathbf{r})$ such that the work done by the force equals the negative change in $U$:

$$W_c = -\Delta U = U_1 - U_2, \qquad \mathbf{F} = -\nabla U \quad \left(\text{in 1D: } F_x = -\frac{dU}{dx}\right)$$

Near Earth's surface, **gravitational potential energy** is $U_g = mgy$ (or $mgh/g_c$ in English $\text{lb}_m$), where $y$ is measured above an arbitrary reference datum *(Capote & Mandawe p. 368; Lesson 14, slides 99, 101)*. For a spring displaced by $x$ from equilibrium, **elastic potential energy** is *(Lesson 14, slides 7, 102)*:

$$U_s = \frac{1}{2}kx^2$$

Notice that $F_s = -dU_s/dx = -kx$; this derivative recovers Hooke's law directly.

![[phys1-4-02-energy-diagram.png|540]]
*Potential energy curve $U(x)$ vs. position $x$: total mechanical energy $E$ sets the turning points $x_a$ and $x_b$, while $dU/dx = 0$ marks stable ($d^2U/dx^2 > 0$) and unstable ($d^2U/dx^2 < 0$) equilibrium points.*

An **energy diagram** plots $U(x)$ against position $x$ alongside a horizontal line for total mechanical energy $E = K + U$:

- **Kinetic energy gap:** $K(x) = E - U(x) \ge 0$, so motion is confined to regions where $U(x) \le E$. Regions with $U(x) > E$ are classically forbidden.
- **Turning points ($x_a, x_b$):** where $U(x) = E$, speed is momentarily zero ($K = 0$) and the force $F_x = -dU/dx$ reverses the particle's direction.
- **Equilibrium points ($F_x = -dU/dx = 0$):** a local minimum ($d^2U/dx^2 > 0$) is **stable equilibrium** (small displacements produce a restoring force back toward the well); a local maximum ($d^2U/dx^2 < 0$) is **unstable equilibrium**; a flat segment ($d^2U/dx^2 = 0$) is **neutral equilibrium**.

> [!tip] Quick fact
> - Gravitational potential energy change depends only on initial and final vertical elevations, never on the path *(Lesson 14, slide 104)*.
> - Elastic potential energy $U_s = \frac{1}{2}kx^2$ is always non-negative whether the spring is stretched ($x > 0$) or compressed ($x < 0$).
> - Rest energy associated with mass alone is $E_0 = mc^2$ *(Lesson 14, slides 100, 137)*, and thermal energy is the random kinetic energy of atoms and molecules *(Lesson 14, slides 103, 107)*.

### 2.3 Conservation of mechanical energy with non-conservative work

Separating net work into conservative work ($W_c = -\Delta U$) and non-conservative work ($W_{\text{nc}}$, such as friction or an external motor) inside the Work-Energy Theorem $W_c + W_{\text{nc}} = \Delta K$ produces the general mechanical energy balance *(Lesson 14, slide 85)*:

$$K_1 + U_1 + W_{\text{nc}} = K_2 + U_2$$

When $W_{\text{nc}} = 0$ (no friction, drag, or external push doing work), total mechanical energy $E = K + U$ is **conserved**: $K_1 + U_{g1} + U_{s1} = K_2 + U_{g2} + U_{s2}$.

> [!example] Worked Example 4. Mass falling onto a vertical helical spring
> A $11.5\ \text{kg}$ mass falls from rest through a vertical free distance of $h = 1.50\ \text{m}$ onto the top of an uncompressed vertical helical spring whose stiffness is $k = 3.6\ \text{kg}_f/\text{cm}$. Neglect air resistance. Determine (a) the speed of the mass after compressing the spring by $y = 0.20\ \text{m}$, and (b) the maximum compression $y_{\max}$ of the spring.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; $1\ \text{kg}_f = 9.81\ \text{N}$; set gravitational datum $U_g = 0$ at the compressed position $y$ below the spring's free top, so the drop height is $h + y$. Only conservative forces act ($W_{\text{nc}} = 0$).
>
> **Step 1: Convert spring stiffness to SI**
> $$k = \left(3.6\ \frac{\text{kg}_f}{\text{cm}}\right)\left(\frac{9.81\ \text{N}}{1\ \text{kg}_f}\right)\left(\frac{100\ \text{cm}}{1\ \text{m}}\right) = 3531.6\ \text{N/m}$$
>
> **Step 2: Speed at compression $y = 0.20\ \text{m}$**
> $$mg(h + y) = \frac{1}{2}mv^2 + \frac{1}{2}ky^2$$
> $$(11.5\ \text{kg})(9.81\ \text{m/s}^2)(1.50 + 0.20\ \text{m}) = \frac{1}{2}(11.5\ \text{kg})v^2 + \frac{1}{2}(3531.6\ \text{N/m})(0.20\ \text{m})^2$$
> $$191.786\ \text{J} = 5.75\,v^2 + 70.632\ \text{J}$$
> $$v = \sqrt{\frac{191.786 - 70.632}{5.75}} = \sqrt{21.070} = 4.59\ \text{m/s}$$
>
> **Step 3: Maximum compression $y_{\max}$ (where $v = 0$)**
> $$mg(h + y_{\max}) = \frac{1}{2}k y_{\max}^2 \implies 1765.8\,y_{\max}^2 - 112.815\,y_{\max} - 169.223 = 0$$
> $$y_{\max} = \frac{112.815 + \sqrt{(-112.815)^2 - 4(1765.8)(-169.223)}}{2(1765.8)} = \frac{112.815 + 1099.07}{3531.6} = 0.343\ \text{m}$$
>
> > [!success] Answer
> > (a) $v = 4.59\ \text{m/s}$ at $y = 0.20\ \text{m}$. (b) Maximum compression $y_{\max} = 0.343\ \text{m}$ ($34.3\ \text{cm}$). Note that neglecting $mg y_{\max}$ in the drop height is a common mistake that underpredicts $y_{\max}$.

---

## 3. Linear momentum, impulse, and momentum conservation

### 3.1 Linear momentum and Newton's Second Law

> [!info] Linear momentum ($\mathbf{p}$)
> **Linear momentum** is the vector product of a body's mass and velocity *(Capote & Mandawe p. 370; Lesson 13, slides 4, 7; Lesson 14, slides 5, 13, 108, 110)*.
>
> Formula: $\mathbf{p} = m\mathbf{v}$
>
> Units: $\text{kg}\cdot\text{m/s} = \text{N}\cdot\text{s}$ (SI); $\text{slug}\cdot\text{ft/s} = \text{lb}_f\cdot\text{s}$ (English absolute/gravitational), or $m\mathbf{v}/g_c$ in $\text{lb}_f\cdot\text{s}$ when $m$ is in $\text{lb}_m$ *(Lesson 14, slides 112–113)*.
>
> Example: a $20\ \text{kg}$ body moving at $20\ \text{m/s}$ carries $p = 20(20) = 400\ \text{kg}\cdot\text{m/s}$.

Momentum is directly proportional to velocity (doubling velocity doubles momentum, whereas kinetic energy quadruples) and always points along $\mathbf{v}$ *(Lesson 14, slide 114)*. Newton's Second Law in its full general form—valid even when mass varies—states that net external force equals the **time rate of change of linear momentum** *(Lesson 14, slide 128)*:

$$\mathbf{F}_{\text{net}} = \frac{d\mathbf{p}}{dt} = \frac{d(m\mathbf{v})}{dt}$$

When mass is constant, this reduces to $\mathbf{F}_{\text{net}} = m\,d\mathbf{v}/dt = m\mathbf{a}$.

### 3.2 Impulse and the impulse-momentum theorem

> [!info] Linear impulse ($\mathbf{J}$)
> **Impulse** is the vector time integral of a force over the interval during which it acts; it equals the total momentum change delivered *(Capote & Mandawe p. 370; Lesson 13, slide 3; Lesson 14, slides 22, 109, 111)*.
>
> Formula: $\mathbf{J} = \int_{t_1}^{t_2} \mathbf{F}_{\text{net}}(t)\,dt = \mathbf{F}_{\text{avg}}\,\Delta t = \Delta\mathbf{p} = m(\mathbf{v}_f - \mathbf{v}_i)$
>
> Units: $\text{N}\cdot\text{s} = \text{kg}\cdot\text{m/s}$ (SI); $\text{lb}_f\cdot\text{s} = \text{slug}\cdot\text{ft/s}$ (English).
>
> Example: reversing a $0.145\ \text{kg}$ ball horizontally from $-38\ \text{m/s}$ to $+41.7\ \text{m/s}$ requires $J_x = 0.145[41.7 - (-38)] = +11.56\ \text{N}\cdot\text{s}$.

Graphically, the magnitude of a 1D impulse equals the **area under the $F(t)$ vs. $t$ curve**, which equals the area of a rectangle of height $F_{\text{avg}}$ and width $\Delta t = t_2 - t_1$.

![[phys1-4-03-impulse-force-time.png|540]]
*Impulse $J$ as the shaded area under an impulsive force pulse $F(t)$ from $t_1$ to $t_2$, equal to the rectangular area $F_{\text{avg}}\Delta t$.*

> [!warning] Reviewer errors and typos on Capote & Mandawe pp. 370–371
> - Capote p. 370 defines impulse using symbol **$I = F\,\Delta t$**, then uses **$I_o$** for rotational inertia on p. 371. Standard textbooks reserve $\mathbf{J}$ for linear impulse to avoid colliding with inertia $I$.
> - Capote p. 370 states the Impulse-Momentum Theorem in prose as "equal to the net force," omitting "times the time interval" (the boxed equation $\Delta P = F\Delta t$ directly below it is correct).[^capote-force-impulse]
> - Under *Angular Impulse and Momentum* (p. 370), Capote prints $J = P \times r = I r \sin\theta$, mixing linear momentum $P$ with linear impulse $I$, and spells "angular Impluse" on p. 371. Linear impulse times moment arm is $\mathbf{J}_{\text{ang}} = \mathbf{r} \times \mathbf{I}_{\text{lin}} = \mathbf{r} \times \mathbf{F}\Delta t$, whereas $\mathbf{r} \times \mathbf{p}$ is angular momentum $\mathbf{H}$ *(covered in [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]])*.[^capote-angular-typo]

> [!example] Worked Example 5. Vector impulse in a bat-ball impact
> A $0.145\ \text{kg}$ baseball approaches a bat horizontally at $38.0\ \text{m/s}$ (in the $-x$ direction) and leaves at $46.0\ \text{m/s}$ directed $25^\circ$ above the $+x$ axis. If contact lasts $\Delta t = 1.20\ \text{ms}$, determine the $x$ and $y$ components of the impulse on the ball, the magnitude and direction of the impulse, and the average force exerted by the bat.
>
> **Basis.** Take $+x$ toward the pitcher and $+y$ upward; neglect the ball's weight ($1.42\ \text{N}$) relative to the kilonewton impact force during the $1.20\ \text{ms}$ contact.
>
> **Step 1: Resolve initial and final velocities**
> $$v_{ix} = -38.0\ \text{m/s}, \qquad v_{iy} = 0\ \text{m/s}$$
> $$v_{fx} = 46.0\cos 25^\circ = +41.690\ \text{m/s}, \qquad v_{fy} = 46.0\sin 25^\circ = +19.440\ \text{m/s}$$
>
> **Step 2: Apply Impulse-Momentum component by component**
> $$J_x = m(v_{fx} - v_{ix}) = (0.145\ \text{kg})\left[41.690 - (-38.0)\right]\ \text{m/s} = (0.145)(79.690) = +11.555\ \text{N}\cdot\text{s}$$
> $$J_y = m(v_{fy} - v_{iy}) = (0.145\ \text{kg})(19.440 - 0)\ \text{m/s} = +2.819\ \text{N}\cdot\text{s}$$
> $$|\mathbf{J}| = \sqrt{J_x^2 + J_y^2} = \sqrt{11.555^2 + 2.819^2} = 11.894\ \text{N}\cdot\text{s}$$
> $$\theta_J = \arctan\left(\frac{2.819}{11.555}\right) = 13.71^\circ \text{ above }+x$$
>
> **Step 3: Average force over contact time**
> $$F_{\text{avg}} = \frac{|\mathbf{J}|}{\Delta t} = \frac{11.894\ \text{N}\cdot\text{s}}{1.20 \times 10^{-3}\ \text{s}} = 9912\ \text{N} = 9.91\ \text{kN}$$
>
> > [!success] Answer
> > $J_x = +11.56\ \text{N}\cdot\text{s}$, $J_y = +2.82\ \text{N}\cdot\text{s}$; $|\mathbf{J}| = 11.89\ \text{N}\cdot\text{s}$ at $13.7^\circ$ above $+x$; $F_{\text{avg}} = 9.91\ \text{kN}$.

### 3.3 Conservation of linear momentum

For a system of $n$ particles, internal action-reaction forces between particles cancel in pairs by Newton's Third Law, leaving only the net external force $\sum \mathbf{F}_{\text{ext}} = d\mathbf{P}_{\text{tot}}/dt$. When the net external impulse on a system is zero ($\sum \mathbf{F}_{\text{ext}} = \mathbf{0}$, or during a brief collision where internal impact forces overwhelm external forces), the **total linear momentum of the system is conserved**:

$$\sum_{k=1}^{n} m_k \mathbf{v}_{k,i} = \sum_{k=1}^{n} m_k \mathbf{v}_{k,f} = \text{constant}$$

Capote & Mandawe (p. 371) phrase this as "the momentum of the body before the impact is equal to the momentum of the body after the impact," which is imprecise: an individual colliding body changes momentum, whereas the **vector sum of all bodies in the isolated system** remains constant.[^capote-system-momentum]

> [!tip] Quick fact
> - Linear momentum is a vector with SI units $\text{kg}\cdot\text{m/s} = \text{N}\cdot\text{s}$ *(Lesson 14, slides 108, 112–113)*.
> - An impulse always changes an object's momentum vector ($\mathbf{J} = \Delta\mathbf{p}$), increasing, decreasing, or redirecting it depending on force direction *(Lesson 13, slide 3)*.
> - Momentum conservation applies along any coordinate axis with zero net external force component, even when external forces act along a perpendicular axis.

---

## 4. Collisions and coefficient of restitution

### 4.1 Collision types and coefficient of restitution ($e$)

An **impact** (collision) is a brief, high-force interaction between two or more bodies *(Lesson 14, slides 4, 31, 115–117)*. Because the collision duration $\Delta t$ is short, external impulses like gravity or friction are negligible during contact, so **total linear momentum is conserved in every isolated collision** (elastic or inelastic). Collisions are classified by whether **total kinetic energy** is also conserved:

| Collision type | Coefficient $e$ | Total momentum $\mathbf{P}$ | Total kinetic energy $K$ | Behavior after impact |
|---|---|---|---|---|
| **Perfectly elastic** | $e = 1$ | Conserved | Conserved ($\Delta K = 0$) | Bodies separate with relative speed unchanged *(Lesson 14, slides 4, 122, 124)* |
| **Inelastic** | $0 < e < 1$ | Conserved | Not conserved ($K_f < K_i$) | Part of $K$ converts to heat, sound, deformation *(Lesson 14, slides 31, 116)* |
| **Completely (perfectly) inelastic** | $e = 0$ | Conserved | Maximum $K$ loss | Bodies stick together ($v_{1f} = v_{2f} = V$) *(Lesson 14, slides 117, 123)* |

> [!info] Coefficient of restitution ($e$)
> The **coefficient of restitution** is the negative ratio of the relative velocity of separation after impact to the relative velocity of approach before impact, measured along the line of impact *(Capote & Mandawe p. 373; Lesson 14, slide 115)*:
>
> Formula: $e = -\dfrac{v_{2f} - v_{1f}}{v_{2i} - v_{1i}} = \dfrac{v_{2f} - v_{1f}}{v_{1i} - v_{2i}}$ (along the line of impact)
>
> Units: dimensionless ($0 \le e \le 1$).
>
> Example: if body 1 approaches at $+6\ \text{m/s}$ and body 2 at $-2\ \text{m/s}$ (closing speed $8\ \text{m/s}$), and they separate at $v_{2f} - v_{1f} = 6\ \text{m/s}$, then $e = 6/8 = 0.75$.

Note carefully that Lesson 14 slide 118 prints four true/false statements about collisions in which every printed option is physically false (stating that inelastic collisions lose no kinetic energy, elastic bodies stick together, completely inelastic collisions lose no kinetic energy, or elastic collisions do not conserve kinetic energy). Always verify each claim directly against the summary table above.[^lesson14-q118]

### 4.2 Head-on 1D collisions and kinetic energy loss

Solving 1D momentum conservation ($m_1 v_{1i} + m_2 v_{2i} = m_1 v_{1f} + m_2 v_{2f}$) simultaneously with the restitution equation ($v_{2f} - v_{1f} = e(v_{1i} - v_{2i})$) yields the exact post-impact velocities:

$$v_{1f} = \frac{m_1 v_{1i} + m_2 v_{2i} - m_2 e(v_{1i} - v_{2i})}{m_1 + m_2}, \qquad v_{2f} = \frac{m_1 v_{1i} + m_2 v_{2i} + m_1 e(v_{1i} - v_{2i})}{m_1 + m_2}$$

When a target of mass $m_2$ is **initially stationary** ($v_{2i} = 0$) and the collision is **elastic** ($e = 1$), three benchmark outcomes appear frequently on conceptual board items *(Lesson 14, slides 119–121)*:

- **Equal masses ($m_1 = m_2$):** $v_{1f} = 0$ and $v_{2f} = v_{1i}$. The projectile stops and transfers all velocity and kinetic energy to the target.
- **Light projectile hitting heavy target ($m_1 < m_2$):** $v_{1f} < 0$. The lighter body rebounds backward while the heavier body moves forward slowly.
- **Heavy projectile hitting light target ($m_1 > m_2$):** $v_{1f} > 0$. The heavier body continues forward at reduced speed while the lighter target shoots ahead faster ($v_{2f} > v_{1i}$).

For any direct central impact with restitution $e$, the **kinetic energy lost** to heat and permanent deformation is:

$$\Delta K_{\text{lost}} = K_i - K_f = \frac{1}{2}\left(\frac{m_1 m_2}{m_1 + m_2}\right)(1 - e^2)(v_{1i} - v_{2i})^2$$

Setting $e = 1$ gives $\Delta K_{\text{lost}} = 0$; setting $e = 0$ gives the maximum possible loss consistent with momentum conservation.

> [!example] Worked Example 6. Direct 1D collision with restitution and energy loss
> A $4.0\ \text{kg}$ sphere moving right at $6.0\ \text{m/s}$ collides head-on with a $6.0\ \text{kg}$ sphere moving left at $2.0\ \text{m/s}$. If the coefficient of restitution is $e = 0.75$, find the final velocity of each sphere and the percentage of initial kinetic energy lost.
>
> **Basis.** Take $+x$ to the right, so $v_{1i} = +6.0\ \text{m/s}$ and $v_{2i} = -2.0\ \text{m/s}$; isolated 1D collision.
>
> **Step 1: Total momentum and restitution equations**
> $$P_{\text{tot}} = m_1 v_{1i} + m_2 v_{2i} = (4.0)(6.0) + (6.0)(-2.0) = 24.0 - 12.0 = +12.0\ \text{kg}\cdot\text{m/s}$$
> $$v_{2f} - v_{1f} = e(v_{1i} - v_{2i}) = 0.75\left[6.0 - (-2.0)\right] = 0.75(8.0) = 6.0\ \text{m/s} \implies v_{2f} = v_{1f} + 6.0$$
>
> **Step 2: Solve for post-impact velocities**
> $$4.0\,v_{1f} + 6.0(v_{1f} + 6.0) = 12.0 \implies 10.0\,v_{1f} = -24.0 \implies v_{1f} = -2.40\ \text{m/s}$$
> $$v_{2f} = -2.40 + 6.0 = +3.60\ \text{m/s}$$
>
> **Step 3: Compute initial, final, and lost kinetic energy**
> $$K_i = \frac{1}{2}(4.0)(6.0)^2 + \frac{1}{2}(6.0)(-2.0)^2 = 72.0 + 12.0 = 84.0\ \text{J}$$
> $$K_f = \frac{1}{2}(4.0)(-2.40)^2 + \frac{1}{2}(6.0)(3.60)^2 = 11.52 + 38.88 = 50.40\ \text{J}$$
> $$\Delta K_{\text{lost}} = 84.0 - 50.40 = 33.60\ \text{J} \qquad \left(\text{check: } \frac{1}{2}\frac{4(6)}{4+6}(1 - 0.75^2)(8.0)^2 = 1.2(0.4375)(64) = 33.60\ \text{J}\right)$$
> $$\text{Percent lost} = \frac{33.60}{84.0} \times 100\% = 40.0\%$$
>
> > [!success] Answer
> > $v_{1f} = 2.40\ \text{m/s}$ to the left ($-2.40\ \text{m/s}$); $v_{2f} = 3.60\ \text{m/s}$ to the right; $33.6\ \text{J}$ ($40.0\%$) of initial kinetic energy is lost.

### 4.3 Drop-and-rebound, oblique impact, and the ballistic pendulum

Two classic board shortcuts follow directly from $e$ against a stationary massive surface ($v_{2i} = v_{2f} = 0$, Capote & Mandawe p. 373):

1. **Vertical drop and rebound:** Dropping a ball from height $h_1$ produces impact speed $v_1 = \sqrt{2gh_1}$; rebounding to height $h_2$ requires launch speed $v_1' = \sqrt{2gh_2}$. Therefore:

$$e = \frac{v_1'}{v_1} = \sqrt{\frac{h_2}{h_1}}, \qquad h_n = e^{2(n-1)} h_1$$

Summing the geometric series $h_1 + 2h_2 + 2h_3 + \dots$ gives the **total vertical distance** traveled over an infinite number of bounces until rest: $H_{\text{total}} = h_1\left(\dfrac{1 + e^2}{1 - e^2}\right)$.

2. **Oblique bounce on a smooth flat surface:** With no friction along the surface, tangential velocity is unchanged ($v_1'\cos\theta = v_1\cos\beta$), while the normal component is scaled by $e$ ($v_1'\sin\theta = e\,v_1\sin\beta$). Capote & Mandawe measure both incident angle $\beta$ and rebound angle $\theta$ **from the surface**, which yields *(Capote & Mandawe p. 373)*:[^oblique-angle-convention]

$$e = \frac{\tan\theta}{\tan\beta} = \tan\theta\,\cot\beta \qquad (\beta, \theta \text{ measured from the surface})$$

![[phys1-4-04-collisions-restitution.png|560]]
*Left: oblique bounce off a smooth floor using Capote's surface-angle convention ($\beta, \theta$), giving $e = \tan\theta\cot\beta$. Right: two-stage separation of a ballistic pendulum.*

3. **2D oblique collision between two smooth spheres:** Construct the **line of impact** (connecting the sphere centers at contact) and the perpendicular **common tangent plane**. Because smooth surfaces exert impulse only along the line of impact, each sphere preserves its tangential velocity component individually ($v_{1t,f} = v_{1t,i}$ and $v_{2t,f} = v_{2t,i}$), while the normal components obey 1D momentum conservation and the $e$ equation.

4. **Ballistic pendulum:** A projectile of mass $m_b$ embeds in a suspended block of mass $M$, and the combined mass $(m_b + M)$ swings upward by vertical height $h$. **Never equate initial projectile kinetic energy to $(m_b+M)gh$ directly**, because mechanical energy is lost during the inelastic embedding impact. Solve strictly in two stages:
   - **Stage 1 (impact, momentum conserved):** $m_b v_b = (m_b + M)V$.
   - **Stage 2 (swing, mechanical energy conserved):** $\frac{1}{2}(m_b + M)V^2 = (m_b + M)gh \implies V = \sqrt{2gh}$, so $v_b = \dfrac{m_b + M}{m_b}\sqrt{2gh}$.

> [!example] Worked Example 7. Ballistic pendulum, rebound height, and oblique bounce
> (a) A $12.0\ \text{g}$ bullet strikes and embeds in a $2.40\ \text{kg}$ wooden block suspended as a ballistic pendulum; the block swings up by $h = 0.22\ \text{m}$. Find the bullet's initial speed and the fraction of kinetic energy lost during impact. (b) Separately, a ball dropped from $h_1 = 4.00\ \text{m}$ rebounds to $h_2 = 2.56\ \text{m}$. Using the same coefficient of restitution, find the third bounce height $h_3$, total distance before stopping, and the rebound angle $\theta$ (from the floor) if the ball strikes at $\beta = 35^\circ$ from the floor.
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; smooth horizontal floor for oblique bounce; angles $\beta, \theta$ measured from the floor surface.
>
> **Part (a): Ballistic pendulum**
> $$m_b = 0.012\ \text{kg}, \qquad M = 2.40\ \text{kg}, \qquad m_b + M = 2.412\ \text{kg}$$
> $$V = \sqrt{2gh} = \sqrt{2(9.81\ \text{m/s}^2)(0.22\ \text{m})} = \sqrt{4.3164} = 2.078\ \text{m/s}$$
> $$v_b = \frac{m_b + M}{m_b}\,V = \left(\frac{2.412}{0.012}\right)(2.0776) = 201(2.0776) = 417.6\ \text{m/s}$$
> $$K_i = \frac{1}{2}(0.012)(417.60)^2 = 1046.3\ \text{J}, \qquad K_f = \frac{1}{2}(2.412)(2.0776)^2 = 5.206\ \text{J}$$
> $$\text{Fraction lost} = \frac{1046.3 - 5.206}{1046.3} = 0.9950 \quad (99.5\%)$$
>
> **Part (b): Drop-rebound and oblique bounce**
> $$e = \sqrt{\frac{h_2}{h_1}} = \sqrt{\frac{2.56\ \text{m}}{4.00\ \text{m}}} = \sqrt{0.64} = 0.800$$
> $$h_3 = e^2 h_2 = (0.800)^2(2.56\ \text{m}) = 1.638\ \text{m}$$
> $$H_{\text{total}} = h_1\left(\frac{1 + e^2}{1 - e^2}\right) = (4.00)\left(\frac{1 + 0.64}{1 - 0.64}\right) = (4.00)\left(\frac{1.64}{0.36}\right) = 18.22\ \text{m}$$
> $$\tan\theta = e\tan\beta = 0.800\tan 35^\circ = 0.800(0.70021) = 0.56017 \implies \theta = 29.26^\circ$$
>
> > [!success] Answer
> > (a) $v_b = 417.6\ \text{m/s}$, with $99.5\%$ of initial kinetic energy dissipated in the impact. (b) $e = 0.80$, $h_3 = 1.64\ \text{m}$, $H_{\text{total}} = 18.22\ \text{m}$, and $\theta = 29.3^\circ$ from the floor.

---

## 5. Center of mass and variable-mass propulsion

### 5.1 Center of mass of discrete and continuous systems

> [!info] Center of mass ($\mathbf{r}_{\text{cm}}$)
> The **center of mass** (CM) is the mass-weighted average position of a system of particles or a continuous body—the point about which the first moment of mass vanishes *(Lesson 13, slide 20; Lesson 14, slide 147)*.
>
> Formula: $\mathbf{r}_{\text{cm}} = \dfrac{\sum m_i \mathbf{r}_i}{\sum m_i}$ (discrete); $\quad \mathbf{r}_{\text{cm}} = \dfrac{1}{M}\displaystyle\int \mathbf{r}\,dm$ (continuous)
>
> Units: $\text{m}$ or $\text{ft}$.
>
> Example: a $2.0\ \text{m}$ rod whose linear density grows as $\lambda(x) = 3.0 + 1.5x\ \text{kg/m}$ has its CM at $x_{\text{cm}} = 1.111\ \text{m}$, shifted past the $1.0\ \text{m}$ midpoint.

Although board reviewers sometimes treat **center of mass**, **center of gravity**, and **centroid** interchangeably *(Lesson 13, slide 20; Lesson 14, slide 148)*, the three concepts coincide only under specific conditions:
- **Center of mass:** purely a property of mass distribution ($\mathbf{r}_{\text{cm}} = \frac{1}{M}\int \mathbf{r}\,dm$).
- **Center of gravity:** the point through which the resultant gravitational force passes regardless of orientation *(Lesson 13, slide 21)*. It coincides with the CM whenever $\mathbf{g}$ is uniform over the body.
- **Centroid:** purely a geometric center of length, area, or volume ($\bar{\mathbf{r}} = \frac{1}{V}\int \mathbf{r}\,dV$). It coincides with the CM only when the body has uniform density.

### 5.2 Motion of the center of mass

Differentiating $M\mathbf{r}_{\text{cm}} = \sum m_i \mathbf{r}_i$ with respect to time connects the CM directly to total linear momentum and Newton's Second Law:

$$\mathbf{P}_{\text{tot}} = \sum m_i \mathbf{v}_i = M\mathbf{v}_{\text{cm}}, \qquad \sum \mathbf{F}_{\text{ext}} = M\mathbf{a}_{\text{cm}}$$

Because internal forces cancel in action-reaction pairs, **internal explosions, springs, or collisions never alter $\mathbf{v}_{\text{cm}}$ or $\mathbf{a}_{\text{cm}}$**. Even if a shell explodes mid-flight, its center of mass continues along the original parabolic trajectory until fragments strike external obstacles.

![[phys1-4-05-cm-and-rocket.png|560]]
*Left: center of mass of a non-uniform rod shifted toward the denser end. Right: control-volume momentum balance of a rocket ejecting exhaust mass $-dm$ at relative speed $v_{\text{ex}}$.*

> [!example] Worked Example 8. Center of mass of a non-uniform rod and recoil motion
> (a) A thin rod of length $L = 2.00\ \text{m}$ lies along the $x$-axis from $x = 0$ to $x = 2.00\ \text{m}$ with linear mass density $\lambda(x) = 3.00 + 1.50x$ (in $\text{kg/m}$). Find its total mass $M$ and center-of-mass coordinate $x_{\text{cm}}$. (b) Separately, two carts of masses $m_A = 3.0\ \text{kg}$ and $m_B = 5.0\ \text{kg}$ rest together on a frictionless track with a compressed spring between them. After release, cart $A$ moves left at $v_A = -2.50\ \text{m/s}$. Find $v_B$ and verify $v_{\text{cm}}$.
>
> **Basis.** Continuous differential mass $dm = \lambda(x)\,dx$; isolated horizontal track ($\sum F_{\text{ext},x} = 0$).
>
> **Part (a): Continuous integration**
> $$M = \int_0^L \lambda(x)\,dx = \int_0^{2.0} (3.00 + 1.50x)\,dx = \left[3.00x + 0.75x^2\right]_0^{2.0} = 6.00 + 3.00 = 9.00\ \text{kg}$$
> $$\int_0^L x\,dm = \int_0^{2.0} x(3.00 + 1.50x)\,dx = \left[1.50x^2 + 0.50x^3\right]_0^{2.0} = 6.00 + 4.00 = 10.00\ \text{kg}\cdot\text{m}$$
> $$x_{\text{cm}} = \frac{1}{M}\int_0^L x\,dm = \frac{10.00\ \text{kg}\cdot\text{m}}{9.00\ \text{kg}} = 1.111\ \text{m}$$
>
> **Part (b): Recoil and CM velocity**
> $$P_i = 0 = m_A v_A + m_B v_B \implies v_B = -\frac{m_A v_A}{m_B} = -\frac{(3.0\ \text{kg})(-2.50\ \text{m/s})}{5.0\ \text{kg}} = +1.50\ \text{m/s}$$
> $$v_{\text{cm}} = \frac{m_A v_A + m_B v_B}{m_A + m_B} = \frac{(3.0)(-2.50) + (5.0)(1.50)}{3.0 + 5.0} = 0\ \text{m/s}$$
>
> > [!success] Answer
> > (a) $M = 9.00\ \text{kg}$ and $x_{\text{cm}} = 1.111\ \text{m}$ (shifted past the geometric midpoint $1.00\ \text{m}$). (b) $v_B = +1.50\ \text{m/s}$, and the center of mass remains stationary ($v_{\text{cm}} = 0$).

### 5.3 Variable-mass systems and rocket propulsion

A common mistake is writing $\mathbf{F}_{\text{ext}} = m\mathbf{a} + \mathbf{v}(dm/dt)$ carelessly, which fails Galilean invariance because $\mathbf{v}$ depends on the observer's frame. Instead, track a fixed-mass **control system** between $t$ and $t + dt$: at time $t$ the rocket has mass $m$ and velocity $v$; at time $t + dt$ the rocket has mass $m + dm$ (with $dm < 0$) and velocity $v + dv$, while an exhaust mass packet of positive mass $-dm$ moves at velocity $v - v_{\text{ex}}$ in the ground frame, where $v_{\text{ex}} > 0$ is the exhaust speed **relative to the rocket**. Equating $\mathbf{F}_{\text{ext}}\,dt = d\mathbf{P}_{\text{system}}$ and dropping the second-order term $dm\,dv$:

$$F_{\text{ext}}\,dt = (m + dm)(v + dv) + (-dm)(v - v_{\text{ex}}) - mv = m\,dv + v_{\text{ex}}\,dm$$

Dividing by $dt$ gives the **rocket equation of motion** and **rocket thrust** $F_{\text{th}}$:

$$m\frac{dv}{dt} = F_{\text{ext}} + F_{\text{th}} = F_{\text{ext}} - v_{\text{ex}}\frac{dm}{dt}, \qquad F_{\text{th}} = v_{\text{ex}}\left|\frac{dm}{dt}\right|$$

For a rocket launching vertically in uniform gravity ($F_{\text{ext}} = -mg$) with no drag, dividing by $m$ and integrating from initial mass $m_i$ and speed $v_i$ to final mass $m_f$ and speed $v_f$ over burn time $t_b$ yields the **Tsiolkovsky rocket equation**:

$$v_f - v_i = v_{\text{ex}}\ln\left(\frac{m_i}{m_f}\right) \quad \text{(field-free space)}, \qquad v_f - v_i = v_{\text{ex}}\ln\left(\frac{m_i}{m_f}\right) - g t_b \quad \text{(vertical launch in uniform } g\text{)}$$

> [!tip] Quick fact
> - A vertical rocket can lift off from the launch pad only if thrust exceeds initial weight: $F_{\text{th}} = v_{\text{ex}}|dm/dt| > m_i g$.
> - Because $m$ decreases as propellant burns while $F_{\text{th}}$ stays constant, upward acceleration increases throughout the burn until burnout.

> [!example] Worked Example 9. Rocket thrust, lift-off acceleration, and burnout speed
> A sounding rocket has an initial mass of $m_i = 2500\ \text{kg}$, of which $1500\ \text{kg}$ is propellant (final empty mass $m_f = 1000\ \text{kg}$). The engine burns propellant at a constant rate $|dm/dt| = 25.0\ \text{kg/s}$ with exhaust speed $v_{\text{ex}} = 2400\ \text{m/s}$ relative to the rocket. Launching vertically from rest ($v_i = 0$) in uniform gravity $g = 9.81\ \text{m/s}^2$ (neglecting air drag), calculate (a) the thrust $F_{\text{th}}$ and initial upward acceleration $a_0$, (b) the burn duration $t_b$, and (c) the burnout speed $v_f$.
>
> **Basis.** Constant mass burn rate $dm/dt = -25.0\ \text{kg/s}$; $g = 9.81\ \text{m/s}^2$; no aerodynamic drag.
>
> **Step 1: Thrust and lift-off acceleration**
> $$F_{\text{th}} = v_{\text{ex}}\left|\frac{dm}{dt}\right| = (2400\ \text{m/s})(25.0\ \text{kg/s}) = 60{,}000\ \text{N} = 60.0\ \text{kN}$$
> $$W_i = m_i g = (2500\ \text{kg})(9.81\ \text{m/s}^2) = 24{,}525\ \text{N} = 24.53\ \text{kN}$$
> $$a_0 = \frac{F_{\text{th}} - W_i}{m_i} = \frac{60{,}000 - 24{,}525}{2500} = 14.19\ \text{m/s}^2 \quad (1.45g)$$
>
> **Step 2: Burn time and burnout velocity**
> $$t_b = \frac{m_i - m_f}{|dm/dt|} = \frac{2500 - 1000}{25.0} = 60.0\ \text{s}$$
> $$\Delta v_{\text{free}} = v_{\text{ex}}\ln\left(\frac{m_i}{m_f}\right) = (2400\ \text{m/s})\ln\left(\frac{2500}{1000}\right) = 2400(0.91629) = 2199.1\ \text{m/s}$$
> $$v_f = \Delta v_{\text{free}} - g t_b = 2199.1 - (9.81)(60.0) = 2199.1 - 588.6 = 1610.5\ \text{m/s}$$
>
> > [!success] Answer
> > (a) $F_{\text{th}} = 60.0\ \text{kN}$ and $a_0 = 14.19\ \text{m/s}^2$. (b) $t_b = 60.0\ \text{s}$. (c) Burnout speed $v_f = 1610.5\ \text{m/s}$ ($1.61\ \text{km/s}$).

---

## 6. Self-checks

> [!question]- 1. A $50\ \text{kg}$ crate is carried horizontally across a $12\ \text{m}$ warehouse floor at constant velocity. How much work does gravity do on the crate?
> > [!success]- Answer
> > Zero. Gravity acts vertically downward while the displacement is horizontal ($\theta = 90^\circ$), so $W_g = mg s\cos 90^\circ = 0$.

> [!question]- 2. Why does Capote's $KE = \frac{1}{2}mV^2$ fail if you plug in $m = 100\ \text{lb}_m$ and $V = 20\ \text{ft/s}$ directly?
> > [!success]- Answer
> > Because $\text{lb}_m\cdot\text{ft}^2/\text{s}^2$ is not $\text{ft}\cdot\text{lb}_f$. Divide by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ to obtain $K = \frac{100(20^2)}{2(32.174)} = 621.6\ \text{ft}\cdot\text{lb}_f$, or convert $m$ to slugs first ($100/32.174 = 3.108\ \text{slugs}$).

> [!question]- 3. On a potential energy curve $U(x)$, a particle has total energy $E$ at a local maximum where $dU/dx = 0$ and $d^2U/dx^2 < 0$. What happens if it is nudged slightly right?
> > [!success]- Answer
> > It accelerates away from the equilibrium point rather than returning, because $U(x)$ decreases to the right ($dU/dx < 0$) and $F_x = -dU/dx > 0$ pushes it farther away. That point is an unstable equilibrium.

> [!question]- 4. A truck of mass $4m$ moving at speed $v$ and a car of mass $m$ moving at speed $2v$ are braked to a stop by identical constant friction forces. Which vehicle has the larger momentum, and which requires a longer stopping distance?
> > [!success]- Answer
> > Momentum: $p_{\text{truck}} = 4mv > p_{\text{car}} = 2mv$, so the truck has twice the momentum. Stopping distance: by the Work-Energy Theorem, $F s = K = \frac{1}{2}mv^2$, so $K_{\text{truck}} = \frac{1}{2}(4m)v^2 = 2mv^2$ and $K_{\text{car}} = \frac{1}{2}m(2v)^2 = 2mv^2$. Both vehicles have the same kinetic energy and stop in the same distance.

> [!question]- 5. In a ballistic pendulum, why is momentum conserved during impact while kinetic energy is not, and why is mechanical energy conserved during the swing while linear momentum is not?
> > [!success]- Answer
> > During the brief horizontal impact, internal forces between bullet and block are huge and horizontal external impulses are zero, so horizontal momentum is conserved while plastic deformation dissipates kinetic energy as heat. During the upward swing, gravity and pivot tension exert external impulses that remove horizontal momentum and change vertical momentum, while gravity is conservative and pivot tension does zero work perpendicular to the arc, so mechanical energy is conserved.

> [!question]- 6. A ball strikes a smooth floor at $30^\circ$ measured from the **normal** to the floor, with $e = 0.60$. Can you plug $\beta = 30^\circ$ straight into Capote's $e = \tan\theta\cot\beta$?
> > [!success]- Answer
> > No. Capote's formula defines $\beta$ and $\theta$ from the **surface**, so $\beta_{\text{surface}} = 90^\circ - 30^\circ = 60^\circ$. With angles from the normal ($\alpha_i, \alpha_r$), the relation becomes $e = \tan\alpha_i\cot\alpha_r$, so $\tan\alpha_r = \tan 30^\circ / 0.60$ and $\alpha_r = 43.9^\circ$ from the normal (or $\theta = 46.1^\circ$ from the surface).

> [!question]- 7. Does a rocket need external air to push against to accelerate in deep space?
> > [!success]- Answer
> > No. Rocket thrust $F_{\text{th}} = v_{\text{ex}}|dm/dt|$ comes from Newton's Third Law between the rocket body and its own ejected exhaust gas—pushing mass backward inside the nozzle pushes the rocket forward regardless of surrounding air.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Constant, inclined, and spring work
- **Spot it:** givens include force $F$ at angle $\theta$, displacement $s$, or spring constant $k$ with two positions $x_1, x_2$ (or weight $m$ lifted by $h$).
- **3-Minute Steps:**
  1. Resolve $W = (F\cos\theta)\,s$ for constant forces; drop perpendicular forces ($\theta = 90^\circ$, $W = 0$).
  2. For a spring, compute $W_{\text{ext}} = \frac{1}{2}k(x_2^2 - x_1^2)$ (external agent) or $W_s = \frac{1}{2}k(x_1^2 - x_2^2)$ (spring on mass).
  3. Convert units at the end: $1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$, $1\ \text{kJ} = 1000\ \text{J}$.
- **Traps & conventions:** Never use $W = \frac{1}{2}k(x_2 - x_1)^2$ when $x_1 \ne 0$; integrate $kx\,dx$ to get $(x_2^2 - x_1^2)$. Always read whether the question asks for work done *by the spring* or *on the spring*.
- **Sanity check:** Stretching from $x_1 > 0$ to $x_2 > x_1$ must give $W_{\text{ext}} > 0$ and larger than $\frac{1}{2}k(x_2 - x_1)^2$.

### Pattern 2: Instantaneous tractive power, hoist power, and efficiency
- **Spot it:** asks for motor input/output power ($\text{kW}$ or $\text{hp}$) given load, speed $v$ (or height $h$ and time $t$), acceleration $a$, drag, slope, and efficiency $\eta$.
- **3-Minute Steps:**
  1. For constant-speed lifting: $P_{\text{out}} = mgh/t$ (SI) or $W_g h / (550\,t)$ in $\text{hp}$ (English).
  2. For accelerating vehicles: $F_{\text{tractive}} = ma + mg\sin\theta + F_{\text{drag}} + F_{\text{rolling}}$, then $P_{\text{out}} = F_{\text{tractive}} v$.
  3. Divide by efficiency for input power: $P_{\text{in}} = P_{\text{out}} / \eta$.
- **Traps & conventions:** Convert $\text{km/h}$ to $\text{m/s}$ ($\div 3.6$) or $\text{mph}$ to $\text{ft/s}$ ($\times 5280/3600 = \times 1.4667$) before multiplying by force. English $1\ \text{hp} = 550\ \text{ft}\cdot\text{lb}_f/\text{s} = 746\ \text{W}$; metric $\text{MHP} = 75\ \text{kg}_f\cdot\text{m/s} = 736\ \text{W}$.
- **Sanity check:** $P_{\text{in}}$ must always exceed $P_{\text{out}}$ when $\eta < 1$.

### Pattern 3: Work-Energy Theorem and spring-gravity conservation
- **Spot it:** asks for speed $v$, stopping distance $s$, or spring deflection $y$ given mass/weight, heights, friction $\mu_k$, and initial/final speeds (with no time given).
- **3-Minute Steps:**
  1. Write $K_1 + U_{g1} + U_{s1} + W_{\text{nc}} = K_2 + U_{g2} + U_{s2}$.
  2. In English units with mass in $\text{lb}_m$, use $K = mv^2/(2g_c)$ and $U_g = mgh/g_c$; if weight $W_g$ in $\text{lb}_f$ is given, use $W_g v^2/(2g)$ and $W_g h$.
  3. For a mass falling height $h$ onto a vertical spring, include $y$ in total gravitational drop: $mg(h + y) = \frac{1}{2}mv^2 + \frac{1}{2}ky^2$.
- **Traps & conventions:** Capote p. 368 prints $KE = \frac{1}{2}mV^2$ without $g_c$; never drop $g_c$ when $m$ is in $\text{lb}_m$. For an incline, friction work is $-\mu_k (mg\cos\theta)\,s$ using the path length $s$ along the incline rather than vertical height $h$.
- **Sanity check:** For $m$ dropping onto a spring, $y_{\max}$ must exceed the static equilibrium deflection $\delta_{\text{st}} = mg/k$ (in fact $y_{\max} > 2\delta_{\text{st}}$ whenever $h > 0$).

### Pattern 4: 1D collisions, coefficient of restitution $e$, and ballistic pendulum
- **Spot it:** two bodies collide with $e$ given, or a ball bounces ($h_1 \to h_2$, oblique angles), or a bullet embeds in a swinging block.
- **3-Minute Steps:**
  1. Keep signed velocities along $+x$: write $m_1 v_{1i} + m_2 v_{2i} = m_1 v_{1f} + m_2 v_{2f}$ and $v_{2f} - v_{1f} = e(v_{1i} - v_{2i})$.
  2. For drop-and-rebound: $e = \sqrt{h_2/h_1}$; for Capote surface-angle oblique bounce: $e = \tan\theta\cot\beta$.
  3. For ballistic pendulum: find $V = \sqrt{2gh}$ from swing height first, then $v_b = \frac{m_b + M}{m_b}V$.
- **Traps & conventions:** Check whether bounce angles are measured from the **surface** (Capote: $e = \tan\theta\cot\beta$) or from the **normal** ($e = \tan\alpha_i\cot\alpha_r$). Never conserve $K$ across an inelastic impact or bullet embedding.
- **Sanity check:** Separation speed $|v_{2f} - v_{1f}|$ cannot exceed approach speed $|v_{1i} - v_{2i}|$, and $\Delta K_{\text{lost}} \ge 0$ always.

### Pattern 5: Variable-mass rocket thrust and burnout velocity
- **Spot it:** gives initial/final mass $m_i, m_f$, exhaust speed $v_{\text{ex}}$, and burn rate $|dm/dt|$.
- **3-Minute Steps:**
  1. Compute thrust $F_{\text{th}} = v_{\text{ex}}|dm/dt|$.
  2. Check lift-off net acceleration $a_0 = (F_{\text{th}} - m_i g)/m_i$.
  3. Compute burn velocity gain $\Delta v = v_{\text{ex}}\ln(m_i/m_f)$ (subtract $gt_b$ for vertical launch in uniform gravity, where $t_b = (m_i - m_f)/|dm/dt|$).
- **Traps & conventions:** Make sure $v_{\text{ex}}$ is relative to the rocket and mass ratio is $m_i/m_f > 1$ (inverting the ratio gives a negative $\Delta v$).
- **Sanity check:** Even when $m_i/m_f = e \approx 2.718$, $\Delta v_{\text{free}} = v_{\text{ex}}$; typical single-stage $\Delta v$ is $0.5\,v_{\text{ex}}$ to $1.5\,v_{\text{ex}}$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units (SI / English) | Source |
|---|---|---|---|
| Constant-force work | $W = \mathbf{F}\cdot\mathbf{s} = Fs\cos\theta$ | $\text{J}\ (\text{N}\cdot\text{m})$ / $\text{ft}\cdot\text{lb}_f$ | Capote p. 368 |
| Variable-force work | $W = \int_{\mathbf{r}_1}^{\mathbf{r}_2} \mathbf{F}\cdot d\mathbf{r}$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Mechanics |
| Hooke's law & spring work | $F_s = -kx$; $W_s = \frac{1}{2}k(x_1^2 - x_2^2)$; $W_{\text{ext}} = \frac{1}{2}k(x_2^2 - x_1^2)$ | $\text{N}$, $\text{J}$ / $\text{lb}_f$, $\text{ft}\cdot\text{lb}_f$ | Mechanics |
| Power | $P_{\text{avg}} = W/t$; $P = dW/dt = \mathbf{F}\cdot\mathbf{v}$ | $\text{W}$, $\text{kW}$ / $\text{ft}\cdot\text{lb}_f/\text{s}$, $\text{hp}$ | Capote p. 368 |
| Mechanical efficiency | $\eta = P_{\text{out}}/P_{\text{in}} = \text{AMA}/\text{IMA}$ | dimensionless | Lesson 14, sl. 162 |
| Kinetic energy | $K = \frac{1}{2}mv^2$ (SI, slug); $K = \frac{mv^2}{2g_c} = \frac{W_gv^2}{2g}$ ($\text{lb}_m$) | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Capote p. 368 |
| Work-Energy Theorem | $W_{\text{net}} = \Delta K = K_f - K_i$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Capote p. 369 |
| Gravitational & elastic PE | $U_g = mgh$ (or $mgh/g_c$); $U_s = \frac{1}{2}kx^2$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Capote p. 368 |
| Force from potential | $\mathbf{F} = -\nabla U$ ($F_x = -dU/dx$) | $\text{N}$ / $\text{lb}_f$ | Mechanics |
| Energy conservation | $K_1 + U_1 + W_{\text{nc}} = K_2 + U_2$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Lesson 14, sl. 85 |
| Linear momentum | $\mathbf{p} = m\mathbf{v}$ (SI, slug); $\mathbf{p} = m\mathbf{v}/g_c$ ($\text{lb}_f\cdot\text{s}$) | $\text{kg}\cdot\text{m/s}$ / $\text{lb}_f\cdot\text{s}$ | Capote p. 370 |
| Impulse-Momentum Theorem | $\mathbf{J} = \int_{t_1}^{t_2} \mathbf{F}\,dt = \mathbf{F}_{\text{avg}}\Delta t = \Delta\mathbf{p}$ | $\text{N}\cdot\text{s}$ / $\text{lb}_f\cdot\text{s}$ | Capote p. 370 |
| Coefficient of restitution | $e = -\dfrac{v_{2f} - v_{1f}}{v_{2i} - v_{1i}} = \dfrac{v_{2f} - v_{1f}}{v_{1i} - v_{2i}}$ | dimensionless ($0 \le e \le 1$) | Lesson 14, sl. 115 |
| Kinetic energy lost in 1D impact | $\Delta K_{\text{lost}} = \dfrac{1}{2}\dfrac{m_1 m_2}{m_1 + m_2}(1 - e^2)(v_{1i} - v_{2i})^2$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Mechanics |
| Drop-rebound & total travel | $e = \sqrt{h_2/h_1}$; $H_{\text{total}} = h_1\dfrac{1+e^2}{1-e^2}$ | dimensionless, $\text{m}$ / $\text{ft}$ | Capote p. 373 |
| Oblique surface bounce | $e = \tan\theta\cot\beta$ ($\beta, \theta$ from surface) | dimensionless | Capote p. 373 |
| Ballistic pendulum | $v_b = \dfrac{m_b + M}{m_b}\sqrt{2gh}$ | $\text{m/s}$ / $\text{ft/s}$ | Mechanics |
| Center of mass | $\mathbf{r}_{\text{cm}} = \dfrac{\sum m_i \mathbf{r}_i}{M} = \dfrac{1}{M}\int \mathbf{r}\,dm$; $\sum\mathbf{F}_{\text{ext}} = M\mathbf{a}_{\text{cm}}$ | $\text{m}$ / $\text{ft}$ | Lesson 13, sl. 20 |
| Rocket thrust & $\Delta v$ | $F_{\text{th}} = v_{\text{ex}}\left\|\dfrac{dm}{dt}\right\|$; $v_f - v_i = v_{\text{ex}}\ln\left(\dfrac{m_i}{m_f}\right) - gt_b$ | $\text{N}$, $\text{m/s}$ / $\text{lb}_f$, $\text{ft/s}$ | Mechanics |

Conversion constants: $g = 9.81\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$ ($32.2\ \text{ft/s}^2$ rounded); $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$; $1\ \text{J} = 10^7\ \text{erg}$; $1\ \text{ft}\cdot\text{lb}_f = 1.3558\ \text{J}$; $1\ \text{hp} = 550\ \text{ft}\cdot\text{lb}_f/\text{s} = 33{,}000\ \text{ft}\cdot\text{lb}_f/\text{min} = 746\ \text{W}$; $1\ \text{MHP} = 75\ \text{kg}_f\cdot\text{m/s} = 0.736\ \text{kW}$; $1\ \text{Btu} = 778\ \text{ft}\cdot\text{lb}_f = 1.055\ \text{kJ}$ *(Capote & Mandawe p. 369; ES Tables pp. 1–2, 9, 13)*.

---

## Appendix B. Board traps

1. **Missing $g_c$ in Capote English formulas:** Capote p. 368 writes $PE = mgh$ and $KE = \frac{1}{2}mV^2$ while listing $m$ in $\text{lb}_m$. Always divide by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ unless $m$ is converted to slugs ($m_{\text{slug}} = m_{\text{lbm}}/32.174$).
2. **Symbol collision for $P$ in Capote:** Capote uses $P$ for **power** on pp. 368–369 and $P$ for **linear momentum** on pp. 370–371. Check the units ($\text{W}, \text{hp}$ vs. $\text{kg}\cdot\text{m/s}, \text{N}\cdot\text{s}$) before substituting.
3. **Capote's angular impulse typo (`J = P x r = I r sin theta`):** On p. 370, Capote mixes momentum $P$ and linear impulse $I$ in one line and writes "angular Impluse" on p. 371. Remember $\mathbf{H} = \mathbf{r} \times \mathbf{p}$ is angular momentum and $\mathbf{J}_{\text{ang}} = \mathbf{r} \times \mathbf{J}_{\text{lin}}$ is angular impulse.
4. **CGS vs. English unit trap:** The **erg** ($\text{dyne}\cdot\text{cm} = 10^{-7}\ \text{J}$) is a **CGS** unit, never an English unit *(Lesson 14, slide 89)*. The English work unit is $\text{ft}\cdot\text{lb}_f$.
5. **Kilogram-meter (`kg-m`) confusion:** `kg-m` in older board choices is shorthand for $\text{kg}_f\cdot\text{m}$ ($= 9.81\ \text{J}$), whereas $\text{kg}\cdot\text{m/s}$ is momentum and $\text{kg}\cdot\text{m}^2/\text{s}^2 = \text{J}$ is energy.
6. **English vs. Metric horsepower:** $1\ \text{English hp} = 550\ \text{ft}\cdot\text{lb}_f/\text{s} = 746\ \text{W}$, whereas $1\ \text{metric hp (MHP, PS, CV)} = 75\ \text{kg}_f\cdot\text{m/s} = 736\ \text{W}$ ($1\ \text{hp} = 1.014\ \text{MHP}$).
7. **Spring work between two nonzero displacements:** Use $W_{\text{ext}} = \frac{1}{2}k(x_2^2 - x_1^2)$, never $\frac{1}{2}k(x_2 - x_1)^2$.
8. **Sign of spring work:** Work done *on* the spring to deform it farther from equilibrium is positive; work done *by* the spring on the attached block is negative.
9. **Mass falling onto a spring:** Total gravitational drop is $h + y$, not $h$ alone. Omitting $y$ underestimates both impact speed and $y_{\max}$.
10. **Velocity-momentum vs. velocity-energy scaling:** Doubling $v$ doubles momentum $p$, but **quadruples** kinetic energy $K$ and stopping distance $s$ under constant braking force.
11. **Sign errors in 1D rebound impulse:** A ball hitting a wall at $+v_i$ and rebounding at $-v_f$ has $\Delta p = m(-v_f - v_i) = -m(v_f + v_i)$. Subtracting speeds instead of adding magnitudes is the single most common impulse slip.
12. **Surface-angle vs. normal-angle in oblique bounce:** Capote p. 373 measures $\beta$ and $\theta$ from the **wall/floor surface** ($e = \tan\theta\cot\beta$). Textbooks measuring $\alpha_i$ and $\alpha_r$ from the **normal** reverse the ratio ($e = \tan\alpha_i\cot\alpha_r$).
13. **Ballistic pendulum conservation slip:** Total kinetic energy is **not** conserved when the bullet embeds in the block; never set $\frac{1}{2}m_b v_b^2 = (m_b + M)gh$. Conserve momentum first, then mechanical energy.
14. **All-false MCQ on collision definitions:** Lesson 14 slide 118 lists four options that are all physically incorrect regarding kinetic energy conservation in elastic vs. inelastic collisions; rely on the governing definitions ($e=1$ conserves $K$, $e<1$ loses $K$).

---

## Appendix C. Source index

**Capote & Mandawe, Chapter 13 Physics - Mechanics (pp. 368–371, 373)**

| Page | Content | Placed in |
|---|---|---|
| 368 | Mass moment of inertia shapes 4–6; Work, Energy, and Power formulas ($W=FS$, $P=W/t=FV$, $PE=mgh$, $KE=\frac{1}{2}mV^2$) | §1.1, §1.3, §2.1, §2.2; shapes 4–6 deferred to [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]; footnote `capote-gc` |
| 369 | Symbols and units for work/energy/power; $g$ values; Work-Energy Theorem ($W_{\text{net}} = \Delta KE$) | §1.3, §2.1; footnotes `capote-gc`, `capote-p-collision` |
| 370 | Impulse ($I = F\Delta t$), Momentum ($P = mV$), Impulse-Momentum Theorem, Angular Impulse & Momentum (`J = P x r = I r sin theta`) | §3.1, §3.2; footnotes `capote-p-collision`, `capote-force-impulse`, `capote-angular-typo` |
| 371 | Angular momentum ($H = I_o\omega$), "angular Impluse" typo, Law of Conservation of Momentum | §3.1–§3.3; footnotes `capote-angular-typo`, `capote-system-momentum`; angular momentum deferred to Pack 5 |
| 373 | Coefficient of restitution values ($e=0, 1, 0<e<1$); Drop & Rebound ($e=\sqrt{h_2/h_1}$); Oblique Bounce ($e=\tan\theta\cot\beta$) | §4.1, §4.3 (Figure `phys1-4-04`); Worked Example 7; footnote `oblique-angle-convention` |

**Lesson 14 Physics Reviewer Deck (selected slides)**

| Slides | Content | Placed in |
|---|---|---|
| 4 | Elastic collision definition | §4.1 |
| 5, 13 | Momentum definition (mass and velocity) | §3.1 |
| 7 | Elastic potential energy in stretched spring | §2.2 |
| 14 | Horsepower ($1\ \text{hp} = 746\ \text{W}$) | §1.3 |
| 22 | Linear momentum as function of force and time | §3.2 |
| 31 | Inelastic collision ($K_f < K_i$) | §4.1 |
| 81–90 | Work definition, SI/CGS/English units, Work-Energy Theorem, zero-work conditions, lifting work, gravity work | §1.1, §2.1, §2.3; footnote `lesson14-erg` |
| 91–95 | Power definition, SI units (W, N·m/s), friction loss in machines | §1.3 |
| 96–107 | Energy forms: kinetic, gravitational & elastic potential, rest ($mc^2$), thermal energy, $K \propto v^2$, path independence of $U_g$ | §2.1, §2.2 |
| 108–114 | Momentum, impulse, SI units ($\text{N}\cdot\text{s}$, $\text{kg}\cdot\text{m/s}$), $p \propto v$ | §3.1, §3.2 |
| 115–124 | Coefficient of restitution, elastic/inelastic/completely inelastic collisions, 1D equal/unequal mass outcomes | §4.1, §4.2; footnote `lesson14-q118` |

**Lesson 13 Mechanics & Strength of Materials Deck (selected slides)**

| Slides | Content | Placed in |
|---|---|---|
| 3 | Impulse changes momentum | §3.2 |
| 4, 7 | Momentum depends on mass and velocity | §3.1 |

**ES Mechanical Engineering Review Conversion & Constants Tables**

| Pages | Content | Placed in |
|---|---|---|
| 1–2, 9, 13 | Work, energy, and power unit conversions ($\text{J}$, $\text{erg}$, $\text{ft}\cdot\text{lb}_f$, $\text{Btu}$, $\text{kWh}$, $\text{hp}$, $\text{MHP}$) | §1.1, §1.3, Appendix A |

---

[^capote-gc]: Capote & Mandawe (pp. 368–369) print $PE = mgh$ and $KE = \frac{1}{2}mV^2$ while listing $m$ in "kg, gm, and slug or $\text{lb}_m$" and energy in "Joules, erg, and ft-lb." In the English Engineering system where $m$ is in $\text{lb}_m$, dimensional consistency requires dividing by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$: $K = mv^2/(2g_c)$ and $U_g = mgh/g_c$.

[^capote-p-collision]: Capote & Mandawe use uppercase $P$ for **power** on pp. 368–369 and the same uppercase $P$ for **linear momentum** on pp. 370–371. Standard physics notation uses $P$ for power and lowercase $\mathbf{p}$ for linear momentum.

[^capote-force-impulse]: Capote & Mandawe (p. 370) state in prose that "the change in momentum of a body during the time interval is equal to the net force that acts on the body during the time interval." The accompanying equation $\Delta P = F\Delta t$ is correct: the change in momentum equals the **net impulse** ($\mathbf{F}_{\text{avg}}\Delta t$) rather than the net force alone.

[^capote-angular-typo]: Capote & Mandawe (p. 370) print $J = P \times r = I r \sin\theta$ for angular impulse, mixing linear momentum $P$ with linear impulse $I$ (and spelling "angular Impluse" on p. 371, where $I_o$ is then reassigned to rotational inertia). Angular impulse is $\mathbf{J}_{\text{ang}} = \mathbf{r} \times \mathbf{J}_{\text{lin}} = \mathbf{r} \times (\mathbf{F}\Delta t)$, whereas $\mathbf{H} = \mathbf{r} \times \mathbf{p}$ is angular momentum.

[^capote-system-momentum]: Capote & Mandawe (p. 371) state the Law of Conservation of Momentum for "the body before the impact" and "the body after the impact." During impact, each individual body exchanges momentum with its partner; only the **total vector momentum of the isolated system** of colliding bodies stays constant.

[^oblique-angle-convention]: Capote & Mandawe (p. 373) measure the incident angle $\beta$ and rebound angle $\theta$ from the **surface** to obtain $e = \tan\theta\cot\beta$. Texts that measure $\alpha_i$ and $\alpha_r$ from the **surface normal** obtain the reciprocal trigonometric ratio $e = \tan\alpha_i\cot\alpha_r$.

[^lesson14-erg]: Lesson 14, slide 89 uses the false statement "The unit of work in the SI system is Joules and erg in the English system" as the distractor to identify. The **erg** ($\text{dyne}\cdot\text{cm}$) is a CGS unit; the English unit of work is $\text{ft}\cdot\text{lb}_f$.

[^lesson14-q118]: Lesson 14, slide 118 asks "Which of the following is true about collision?" with four choices—A (*inelastic loses no KE*), B (*elastic bodies stick together*), C (*completely inelastic loses no KE*), and D (*KE is not conserved in an elastic collision*). Every printed choice is physically false; the intended distinction is that an **elastic** collision conserves total kinetic energy whereas an **inelastic** collision does not.
