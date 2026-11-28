---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Statics: force systems & equilibrium"
subtopic: ["Resultants & components", "Equilibrium & supports"]
board-subject: MESL
status: unread
sources:
  - "Hibbeler, Engineering Mechanics: Statics (14th ed.), Ch. 1–3 (pp. 3–114)"
  - "Capote & Mandawe, Engineering Sciences Formulas, Ch. 13 (pp. 337–343)"
  - "Day 19 Mechanics 1 (Statics) Lecture Problems (#1–4, #6–11)"
  - "Day 19 Mechanics 1 (Statics) Take-Home Problems (#10–12, #18–20)"
tags:
  - Statics-of-Rigid-Bodies
  - Force-Vectors
  - Particle-Equilibrium
  - MESL
---

# Force Vectors and Particle Equilibrium

> [!abstract] Overview
> - **Section 1** sets out mechanics idealizations, Newton's laws, SI vs. FPS units, Philippine board `kgf` and `lbm` conventions, and basic unit conversions (Hibbeler Ex. 1.1–1.2, Day 19 Lec #10 / TH #11).
> - **Section 2** builds 2D vector operations, the parallelogram law, triangle rule, slope triangles, and coplanar rectangular force resultants (Hibbeler Ex. 2.1, 2.2, 2.4, 2.6; Day 19 Lec #6–7; TH #10, #18–19).
> - **Section 3** extends force analysis into 3D using Cartesian unit vectors ($\mathbf{i}, \mathbf{j}, \mathbf{k}$), direction cosines, position vectors, unit vectors along a line, dot products, projections, and scalar triple products (Hibbeler Ex. 2.8, 2.12, 2.15, 2.16; Day 19 Lec #1–4; TH #12, #20).
> - **Section 4** develops particle free-body diagrams (FBDs), elastic spring forces ($F = ks$), frictionless pulley/cable assumptions, smooth surface contacts, and 2D equilibrium equations (Hibbeler Ex. 3.2–3.4; Day 19 Lec #8–9, #11).
> - **Section 5** solves 3D concurrent particle equilibrium systems using Cartesian vector components and decoupled scalar equations (Hibbeler Ex. 3.5, 3.7, 3.8).
> - **Section 6 & Guides** give six folded self-checks, a 3-minute board solving guide, a formula sheet (Appendix A), board traps (Appendix B), and a source index (Appendix C).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics* (14th ed.), Chapters 1–3 (pp. 3–114), cited as *(Hibbeler p. NN)*; R. S. Capote & J. A. Mandawe, *Engineering Sciences Formulas*, Chapter 13 (pp. 337–343), cited as *(Capote & Mandawe p. NN)*; Day 19 Mechanics 1 (Statics) Lecture Problems (`#1–4`, `#6–11`), cited as *(Day 19 Lec #N)*; and Day 19 Mechanics 1 (Statics) Take-Home Problems (`#10–12`, `#18–20`), cited as *(Day 19 TH #N)*.

**How to read this pack.** Section 1 handles unit systems and dimensional checks that keep later substitutions clean. Sections 2 and 3 build the 2D and 3D vector algebra used throughout Statics. Sections 4 and 5 apply vector summation to particles in static equilibrium. Work every example with a calculator in degree mode, then use Section 6 and the Board-Exam Solving Guide for speed drills.

**Assumed background.** Basic unit conversions and dimensional homogeneity from [[M2B.1 Units, Dimensions, Conversions, and Measurement]], introductory vector geometry from [[M2B.2 Vectors and Kinematics]], and Newton's laws from [[M2B.3 Newton's Laws of Motion and Particle Dynamics]].

---

## 1. Fundamental concepts, Newton's laws, and units

Engineering mechanics studies the state of rest or motion of bodies acted upon by forces *(Hibbeler p. 3; Capote & Mandawe p. 337)*. **Rigid-body mechanics** divides into **statics** (bodies at rest or moving with constant velocity, so acceleration is zero) and **dynamics** (accelerated motion, split into **kinematics** for geometry of motion and **kinetics** for the forces causing motion) *(Hibbeler p. 3; Capote & Mandawe p. 337)*.

> [!info] Particle
> **A particle** has mass, but its physical size and shape are neglected because all forces acting on it pass through a single common point (or its dimensions do not affect the motion being analyzed).
>
> Modeling a ring, knot, or block as a particle removes rotational moments from the analysis so equilibrium depends only on force balance.
>
> *(Hibbeler p. 5)*

> [!info] Rigid body and concentrated force
> **A rigid body** is a collection of particles that remain at fixed distances from one another both before and after a load is applied. **A concentrated force** represents a loading assumed to act at a single point when the contact area is small compared with the overall body size.
>
> *(Hibbeler p. 5)*

> [!tip] Quick fact
> Forces are **concurrent** when their lines of action meet at a single common point, **coplanar** when all lie in the same plane, and **collinear** when they share the same line of action *(Hibbeler pp. 19–20; Capote & Mandawe p. 342)*.

Mechanics rests on **Newton's three laws of motion** measured from a nonaccelerating (inertial) reference frame *(Hibbeler p. 6)*:

1. **First Law (Equilibrium).** A particle originally at rest, or moving in a straight line with constant velocity, remains in that state provided the net force acting on it is zero ($\sum \mathbf{F} = \mathbf{0}$).
2. **Second Law (Accelerated motion).** A particle acted upon by an unbalanced force $\mathbf{F}$ experiences an acceleration $\mathbf{a}$ in the direction of $\mathbf{F}$ with magnitude proportional to $\mathbf{F}$: $\mathbf{F} = m\mathbf{a}$.
3. **Third Law (Action–reaction).** The mutual forces of action and reaction between two particles are equal in magnitude, opposite in direction, and collinear.

By **Newton's Law of Gravitational Attraction**, $F = G m_1 m_2 / r^2$ where $G = 66.73 \times 10^{-12}\text{ m}^3/(\text{kg}\cdot\text{s}^2)$ *(Hibbeler p. 7)*. Near Earth's surface, the gravitational pull on mass $m$ is its **weight**, $W = mg$, where standard sea-level gravitational acceleration at $45^\circ$ latitude is $g = 9.81\text{ m/s}^2$ in SI ($9.80665\text{ m/s}^2$ exact standard) or $g = 32.2\text{ ft/s}^2$ in U.S. Customary FPS *(Hibbeler pp. 7–8)*.

![[stat-1-01.png|480]]
*(a) Weight resolution on an inclined plane (Day 19 Lec #10) and (b) SI vs. U.S. Customary FPS mass–weight systems with Philippine board conventions. Based on Hibbeler pp. 8–9 and Day 19 Lec #10.*

### 1.1 Systems of units and board conventions

Because $\mathbf{F} = m\mathbf{a}$ links length, time, mass, and force, only three base units can be chosen independently and the fourth is derived *(Hibbeler p. 7)*.

| System | Length | Time | Mass | Force | Standard Gravity Relation | Source |
|---|---|---|---|---|---|---|
| **SI (Metric)** | meter ($\text{m}$) | second ($\text{s}$) | kilogram ($\text{kg}$, base) | newton ($\text{N} = \text{kg}\cdot\text{m/s}^2$) | $1\text{ kg}$ weighs $9.81\text{ N}$ | Hibbeler p. 8 |
| **U.S. Customary (FPS)** | foot ($\text{ft}$) | second ($\text{s}$) | slug ($\text{lbf}\cdot\text{s}^2/\text{ft}$, derived) | pound-force ($\text{lb}$ or $\text{lbf}$, base) | $1\text{ slug}$ weighs $32.2\text{ lbf}$ | Hibbeler p. 8 |
| **English Engineering** | foot ($\text{ft}$) | second ($\text{s}$) | pound-mass ($\text{lbm}$) | pound-force ($\text{lbf}$) | $W = mg/g_c$, $g_c = 32.174\text{ lbm}\cdot\text{ft}/(\text{lbf}\cdot\text{s}^2)$ | MESL Roadmap §8.1 |
| **MKS Gravitational (Board)** | meter ($\text{m}$) | second ($\text{s}$) | $\text{kg}_m$ | kilogram-force ($\text{kgf}$ or $\text{kg}$) | $1\text{ kgf} = 9.81\text{ N}$ | Day 19 Lec #16 |

> [!tip] Quick fact
> Direct FPS–SI conversions from Hibbeler Table 1–2: $1\text{ lb} = 4.448\text{ N}$, $1\text{ slug} = 14.59\text{ kg}$, $1\text{ ft} = 0.3048\text{ m}$, $1\text{ kip} = 1000\text{ lb}$, and $1\text{ ton (short)} = 2000\text{ lb}$ *(Hibbeler p. 9)*.

Philippine board problems often express forces directly in `kg` (meaning kilogram-force, $\text{kgf}$) rather than newtons *(Day 19 Lec #16; Day 19 TH #28)*[^kgf-board]. In any homogeneous force-only problem (such as finding a resultant force or unknown tension when all loads are given in `kg`), keep `kg` throughout and report the answer in `kg` or `kgf`. Convert to newtons ($1\text{ kgf} = 9.81\text{ N}$) only when mixing with SI lengths and moments ($\text{N}\cdot\text{m}$) or when options are in $\text{N}$ or $\text{kN}$.

### 1.2 Prefixes, dimensional homogeneity, and numerical rounding

Use standard SI prefixes in powers of $10^3$: $\text{G}$ ($10^9$), $\text{M}$ ($10^6$), $\text{k}$ ($10^3$), $\text{m}$ ($10^{-3}$), $\mu$ ($10^{-6}$), $\text{n}$ ($10^{-9}$) *(Hibbeler p. 9)*. When raising a prefixed unit to a power, the exponent applies to both the prefix and the unit: $\text{mm}^2 = (10^{-3}\text{ m})^2 = 10^{-6}\text{ m}^2$ *(Hibbeler p. 10)*. Avoid prefixes in the denominator except $\text{kg}$ (write $\text{kN/m}$ rather than $\text{N/mm}$), convert prefixes to base units during intermediate computation, retain full calculator precision until the end, and round final engineering answers to three significant figures *(Hibbeler pp. 10–11)*.

> [!example] Worked Example 1. Unit Conversions (Hibbeler Ex. 1.1 & 1.2, p. 13)
> (a) Convert $2\text{ km/h}$ to $\text{m/s}$ and $\text{ft/s}$. (b) Convert $300\text{ lb}\cdot\text{s}$ and $52\text{ slug/ft}^3$ to SI units.
>
> **Basis.** Conversion factors $1\text{ km} = 1000\text{ m}$, $1\text{ h} = 3600\text{ s}$, $1\text{ ft} = 0.3048\text{ m}$, $1\text{ lb} = 4.448\text{ N}$, $1\text{ slug} = 14.59\text{ kg}$. *(Hibbeler p. 13)*
>
> **Step 1 — Convert $2\text{ km/h}$ to $\text{m/s}$ and $\text{ft/s}$:**
> $$v = \left(2\ \frac{\text{km}}{\text{h}}\right)\left(\frac{1000\text{ m}}{1\text{ km}}\right)\left(\frac{1\text{ h}}{3600\text{ s}}\right) = \frac{2000\text{ m}}{3600\text{ s}} = 0.5556\text{ m/s}$$
> $$v = \left(0.5556\ \frac{\text{m}}{\text{s}}\right)\left(\frac{1\text{ ft}}{0.3048\text{ m}}\right) = 1.823\text{ ft/s}$$
>
> **Step 2 — Convert $300\text{ lb}\cdot\text{s}$ to $\text{kN}\cdot\text{s}$:**
> $$I = (300\text{ lb}\cdot\text{s})\left(\frac{4.448\text{ N}}{1\text{ lb}}\right) = 1334.4\text{ N}\cdot\text{s} = 1.334\text{ kN}\cdot\text{s}$$
>
> **Step 3 — Convert $52\text{ slug/ft}^3$ to $\text{Mg/m}^3$:**
> $$\rho = \left(52\ \frac{\text{slug}}{\text{ft}^3}\right)\left(\frac{14.59\text{ kg}}{1\text{ slug}}\right)\left(\frac{1\text{ ft}}{0.3048\text{ m}}\right)^3 = 26\,792.5\ \frac{\text{kg}}{\text{m}^3} = 26.8\text{ Mg/m}^3$$
>
> > [!success] Answer
> > (a) $0.556\text{ m/s}$ and $1.82\text{ ft/s}$
> > (b) $1.33\text{ kN}\cdot\text{s}$ and $26.8\text{ Mg/m}^3$[^hib-1-2]

> [!example] Worked Example 2. Weight Component Down an Inclined Plane (Day 19 Lec #10 / TH #11)
> A block weighing $500\text{ kN}$ rests on a ramp inclined at $25^\circ$ with the horizontal. Determine the force tending to move the block down the ramp.
>
> **Basis.** Smooth-plane resolution along axes parallel ($x'$) and perpendicular ($y'$) to the ramp; weight $W = 500\text{ kN}$ acts vertically downward. *(Day 19 Lec #10; Day 19 TH #11)*
>
> **Step 1 — Identify angle between weight and ramp normal:**
> The normal to a ramp inclined at $\theta = 25^\circ$ from the horizontal makes the same angle $\theta = 25^\circ$ with the vertical weight vector.
>
> **Step 2 — Compute the component parallel to the ramp:**
> $$F_{\text{down}} = W \sin\theta$$
> $$F_{\text{down}} = (500\text{ kN})\sin 25^\circ = 211.3\text{ kN}$$
>
> > [!success] Answer
> > $211.3\text{ kN}$ down the ramp (Option B in Day 19 TH #11)

---

## 2. Scalars, vectors, and 2D force resolution

A **scalar** is any positive or negative physical quantity specified completely by its magnitude (length, mass, time, temperature, speed) *(Hibbeler p. 17; Capote & Mandawe p. 337)*. A **vector** requires both magnitude and direction (line of action plus arrowhead sense) for its complete description (force, position, displacement, moment) *(Hibbeler p. 17; Capote & Mandawe pp. 337–338)*.

Multiplying a vector $\mathbf{A}$ by a positive scalar scales its magnitude; multiplying by a negative scalar scales its magnitude and reverses its sense *(Hibbeler p. 18)*. Vector addition is commutative ($\mathbf{A} + \mathbf{B} = \mathbf{B} + \mathbf{A}$) and associative *(Hibbeler p. 18; Capote & Mandawe p. 338)*. Vector subtraction is a special case of addition: $\mathbf{R}' = \mathbf{A} - \mathbf{B} = \mathbf{A} + (-\mathbf{B})$ *(Hibbeler p. 19)*.

### 2.1 Parallelogram law and triangle rule

Two concurrent forces $\mathbf{F}_1$ and $\mathbf{F}_2$ add by the **parallelogram law**: join their tails at a point, draw parallel lines from each tip to close a parallelogram, and take the diagonal from the common tail to the opposite vertex as the resultant $\mathbf{F}_R = \mathbf{F}_1 + \mathbf{F}_2$ *(Hibbeler pp. 18, 20)*. Cutting the parallelogram in half gives the **triangle rule** (head-to-tail construction), solved quantitatively using the oblique-triangle **Law of Cosines** and **Law of Sines** *(Hibbeler p. 22)*:

$$C = \sqrt{A^2 + B^2 - 2AB\cos c}, \qquad \frac{A}{\sin a} = \frac{B}{\sin b} = \frac{C}{\sin c}$$

where $c$ is the interior angle opposite side $C$ inside the head-to-tail force triangle.

![[stat-1-02.png|480]]
*(a) Parallelogram law construction for two forces (Hibbeler Ex. 2.1) and (b) five concurrent forces acting at point A with resultant $F_R = 233.7\text{ N}$ at $76.6^\circ$ (Day 19 Lec #7).*

> [!tip] Quick fact
> When resolving a single force $\mathbf{F}$ along two **non-orthogonal** $u$ and $v$ axes via the parallelogram law, a component can be **larger** in magnitude than the resultant $\mathbf{F}$ itself if the angle between $u$ and $v$ is obtuse *(Hibbeler Ex. 2.2, p. 24)*.

> [!example] Worked Example 3. Parallelogram Law Resultant (Hibbeler Ex. 2.1, p. 23)
> A screw eye is subjected to two forces: $F_1 = 100\text{ N}$ directed at $15^\circ$ above the $+x$ axis, and $F_2 = 150\text{ N}$ directed at $10^\circ$ to the right of the $+y$ axis. Determine the magnitude and direction of the resultant force $\mathbf{F}_R$.
>
> **Basis.** Parallelogram law and head-to-tail triangle rule solved with Law of Cosines and Law of Sines. *(Hibbeler p. 23)*
>
> **Step 1 — Find the interior angle between $\mathbf{F}_1$ and $\mathbf{F}_2$:**
> The angle between $\mathbf{F}_1$ and $\mathbf{F}_2$ at the origin is $90^\circ - 15^\circ - 10^\circ = 65^\circ$. In the head-to-tail triangle, the supplementary interior angle opposite $\mathbf{F}_R$ is:
> $$\psi = 180^\circ - 65^\circ = 115^\circ$$
>
> **Step 2 — Magnitude of $\mathbf{F}_R$ by Law of Cosines:**
> $$F_R = \sqrt{F_1^2 + F_2^2 - 2F_1 F_2 \cos\psi}$$
> $$F_R = \sqrt{(100\text{ N})^2 + (150\text{ N})^2 - 2(100\text{ N})(150\text{ N})\cos 115^\circ} = 212.6\text{ N}$$
>
> **Step 3 — Angle $\theta$ from $\mathbf{F}_1$ to $\mathbf{F}_R$ by Law of Sines, and direction $\phi$ from $+x$:**
> $$\frac{150\text{ N}}{\sin\theta} = \frac{212.55\text{ N}}{\sin 115^\circ} \implies \sin\theta = \frac{150\text{ N}}{212.55\text{ N}}\sin 115^\circ = 0.6396 \implies \theta = 39.76^\circ$$
> $$\phi = 39.76^\circ + 15^\circ = 54.8^\circ$$
>
> > [!success] Answer
> > $F_R = 213\text{ N}$ ($212.6\text{ N}$) directed at $\phi = 54.8^\circ$ counterclockwise from the $+x$ axis.

> [!example] Worked Example 4. Resolving Along Non-Orthogonal Axes & Minimum Resultant Force (Hibbeler Ex. 2.2 & 2.4, pp. 24, 26)
> (a) Resolve a horizontal $600\text{ lb}$ force (directed to the right) into components along the $u$ axis ($30^\circ$ above $+x$) and the $v$ axis ($60^\circ$ above $+x$, which extends into the third quadrant at $120^\circ$ below $+x$). Find the magnitudes $F_u$ and $F_v$. (b) On an eyebolt, $F_1 = 800\text{ N}$ acts at $60^\circ$ above $+x$. Force $\mathbf{F}_2$ acts downward-right at angle $\theta$ below $\mathbf{F}_R$, where $\mathbf{F}_R$ must lie along $+x$. Find the minimum magnitude of $\mathbf{F}_2$, the angle $\theta$, and the corresponding $F_R$.
>
> **Basis.** Triangle rule and Law of Sines; shortest distance from a point to a line is perpendicular. *(Hibbeler pp. 24, 26)*
>
> **Step 1 — Part (a), $u$–$v$ components by Law of Sines:**
> In the force triangle, $600\text{ lb}$ sits opposite $30^\circ$, $F_u$ sits opposite $120^\circ$, and $F_v$ sits opposite $30^\circ$:
> $$F_u = (600\text{ lb})\frac{\sin 120^\circ}{\sin 30^\circ} = 1039.2\text{ lb}$$
> $$F_v = (600\text{ lb})\frac{\sin 30^\circ}{\sin 30^\circ} = 600.0\text{ lb}$$
>
> **Step 2 — Part (b), minimum $F_2$ condition:**
> For the tip of $\mathbf{F}_2$ to touch the $+x$ line of action of $\mathbf{F}_R$ with minimum length, $\mathbf{F}_2$ must be perpendicular to $\mathbf{F}_R$, so $\theta = 90^\circ$.
>
> **Step 3 — Solve the right triangle:**
> $$F_R = (800\text{ N})\cos 60^\circ = 400.0\text{ N}$$
> $$F_{2,\min} = (800\text{ N})\sin 60^\circ = 692.8\text{ N}$$
>
> > [!success] Answer
> > (a) $F_u = 1039\text{ lb}$, $F_v = 600\text{ lb}$
> > (b) $\theta = 90^\circ$, $F_{2,\min} = 693\text{ N}$, $F_R = 400\text{ N}$

### 2.2 Coplanar rectangular components and resultant of multiple forces

Adding three or more forces by repeated parallelograms is slow and error-prone. Instead, resolve every force into orthogonal $x$ and $y$ components using either trig angles ($F_x = F\cos\theta$, $F_y = F\sin\theta$ when $\theta$ is measured from $x$) or **similar slope triangles** ($F_x = F(a/c)$, $F_y = F(b/c)$ for an $a$–$b$–$c$ right triangle) *(Hibbeler pp. 33–35; Capote & Mandawe pp. 340–342)*. Then sum algebraically:

$$F_{Rx} = \sum F_x, \qquad F_{Ry} = \sum F_y$$

$$F_R = \sqrt{F_{Rx}^2 + F_{Ry}^2}, \qquad \theta_{\text{ref}} = \tan^{-1}\left|\frac{F_{Ry}}{F_{Rx}}\right|$$

Always check the signs of $F_{Rx}$ and $F_{Ry}$ (or sketch the $(F_{Rx}, F_{Ry})$ right triangle) to place $\mathbf{F}_R$ in the correct quadrant *(Hibbeler p. 35; Capote & Mandawe p. 341)*.

> [!example] Worked Example 5. Two-Force Resultants by Rectangular Components (Hibbeler Ex. 2.6, p. 37; Day 19 Lec #6; Day 19 TH #18)
> Solve three recurring two-force setups:
> (a) Hibbeler Ex. 2.6: $F_1 = 600\text{ N}$ at $30^\circ$ above $+x$, $F_2 = 400\text{ N}$ at $45^\circ$ left of $+y$.
> (b) Day 19 Lec #6: $100\text{ N}$ acting right ($0^\circ$) and $50\text{ N}$ directed upward-right at $15^\circ$ with the $+y$ axis.
> (c) Day 19 TH #18: $200\text{ N}$ at $20^\circ$ and $400\text{ N}$ at $144^\circ$ (measured counterclockwise from $+x$).
>
> **Basis.** Rectangular scalar summation $F_{Rx} = \sum F_x$, $F_{Ry} = \sum F_y$. *(Hibbeler p. 37; Day 19 Lec #6; Day 19 TH #18)*
>
> **Step 1 — Part (a), Hibbeler Ex. 2.6:**
> $$F_{Rx} = 600\cos 30^\circ\text{ N} - 400\sin 45^\circ\text{ N} = 236.77\text{ N}$$
> $$F_{Ry} = 600\sin 30^\circ\text{ N} + 400\cos 45^\circ\text{ N} = 582.84\text{ N}$$
> $$F_R = \sqrt{(236.77\text{ N})^2 + (582.84\text{ N})^2} = 629.1\text{ N}, \qquad \theta = \tan^{-1}\left(\frac{582.84}{236.77}\right) = 67.89^\circ$$
>
> **Step 2 — Part (b), Day 19 Lec #6 (note $15^\circ$ is from vertical, so $75^\circ$ from $+x$):**
> $$F_{Rx} = 100\text{ N} + (50\text{ N})\sin 15^\circ = 112.94\text{ N}$$
> $$F_{Ry} = (50\text{ N})\cos 15^\circ = 48.30\text{ N}$$
> $$F_R = \sqrt{(112.94\text{ N})^2 + (48.30\text{ N})^2} = 122.83\text{ N}, \qquad \theta = \tan^{-1}\left(\frac{48.30}{112.94}\right) = 23.15^\circ$$
>
> **Step 3 — Part (c), Day 19 TH #18:**
> $$F_{Rx} = (200\text{ N})\cos 20^\circ + (400\text{ N})\cos 144^\circ = -135.67\text{ N}$$
> $$F_{Ry} = (200\text{ N})\sin 20^\circ + (400\text{ N})\sin 144^\circ = 303.52\text{ N}$$
> $$F_R = \sqrt{(-135.67\text{ N})^2 + (303.52\text{ N})^2} = 332.46\text{ N}$$
>
> > [!success] Answer
> > (a) $629\text{ N}$ at $67.9^\circ$ (Q1)
> > (b) $122.8\text{ N}$ at $23.15^\circ$ (Option A)
> > (c) $332.5\text{ N}$ at $114.1^\circ$ from $+x$ (Option A)

> [!example] Worked Example 6. Five Concurrent Forces at Point A (Day 19 Lec #7)
> Five forces act at point $A$: $30\text{ N}$ along $+x$ ($0^\circ$), $45\text{ N}$ at $30^\circ$, $60\text{ N}$ at $60^\circ$, $75\text{ N}$ along $+y$ ($90^\circ$), and $90\text{ N}$ at $120^\circ$ (all angles measured counterclockwise from $+x$, see Fig. 2b). Determine the magnitude of the resultant force.
>
> **Basis.** Sum scalar $x$ and $y$ components over all five forces. *(Day 19 Lec #7)*
>
> **Step 1 — Sum $x$ components:**
> $$F_{Rx} = 30\cos 0^\circ + 45\cos 30^\circ + 60\cos 60^\circ + 75\cos 90^\circ + 90\cos 120^\circ$$
> $$F_{Rx} = 30.00 + 38.97 + 30.00 + 0 - 45.00 = 53.97\text{ N}$$
>
> **Step 2 — Sum $y$ components:**
> $$F_{Ry} = 30\sin 0^\circ + 45\sin 30^\circ + 60\sin 60^\circ + 75\sin 90^\circ + 90\sin 120^\circ$$
> $$F_{Ry} = 0 + 22.50 + 51.96 + 75.00 + 77.94 = 227.40\text{ N}$$
>
> **Step 3 — Magnitude and direction:**
> $$F_R = \sqrt{(53.97\text{ N})^2 + (227.40\text{ N})^2} = 233.72\text{ N}, \qquad \theta = \tan^{-1}\left(\frac{227.40}{53.97}\right) = 76.65^\circ$$
>
> > [!success] Answer
> > $F_R = 234\text{ N}$ (Option A) at $76.6^\circ$ above $+x$.

> [!example] Worked Example 7. Four Coplanar Forces & Compass Bearing Resolution (Day 19 TH #10 & #19)
> (a) Find the resultant of four forces: $200\text{ lb}$ right ($0^\circ$), $300\text{ lb}$ at $60^\circ$ above $+x$, $100\text{ lb}$ at $45^\circ$ above $-x$ ($135^\circ$), and $200\text{ lb}$ vertically down ($270^\circ$).
> (b) A boat travels $8\text{ mph}$ in still water and heads $35^\circ$ East of North. Find the eastward component of its velocity relative to the shore *(Day 19 TH #19)*[^boat-velocity].
>
> **Basis.** Rectangular resolution with explicit sign tracking; compass bearings measure angles from North ($+y$) or South ($-y$), not East ($+x$). *(Day 19 TH #10, #19)*
>
> **Step 1 — Part (a), sum $x$ and $y$ components:**
> $$F_{Rx} = (200\text{ lb}) + (300\text{ lb})\cos 60^\circ - (100\text{ lb})\cos 45^\circ + 0 = 279.29\text{ lb}$$
> $$F_{Ry} = 0 + (300\text{ lb})\sin 60^\circ + (100\text{ lb})\sin 45^\circ - 200\text{ lb} = 130.52\text{ lb}$$
> $$F_R = \sqrt{(279.29\text{ lb})^2 + (130.52\text{ lb})^2} = 308.28\text{ lb}, \qquad \theta = \tan^{-1}\left(\frac{130.52}{279.29}\right) = 25.05^\circ$$
>
> **Step 2 — Part (b), resolve bearing $35^\circ$ East of North:**
> Since the angle $35^\circ$ is measured from North ($+y$), the East ($+x$) component uses sine:
> $$v_{\text{east}} = (8\text{ mph})\sin 35^\circ = 4.589\text{ mph}$$
>
> > [!success] Answer
> > (a) $R = 308.3\text{ lb} \approx 310\text{ lb}$ (Option B) at $25.0^\circ$ above $+x$
> > (b) $4.59\text{ mph} \approx 4.6\text{ mph}$ eastward (Option D)

---

## 3. 3D Cartesian vectors, position vectors, and dot product

In three dimensions, right-handed $x$, $y$, $z$ axes use dimensionless unit vectors $\mathbf{i}$, $\mathbf{j}$, $\mathbf{k}$ along the positive $x$, $y$, and $z$ directions *(Hibbeler p. 45; Capote & Mandawe p. 338)*. Any vector $\mathbf{A}$ is written in **Cartesian vector form** as:

$$\mathbf{A} = A_x\mathbf{i} + A_y\mathbf{j} + A_z\mathbf{k}, \qquad A = |\mathbf{A}| = \sqrt{A_x^2 + A_y^2 + A_z^2}$$

> [!info] Direction cosines and unit vector
> **Coordinate direction angles** $\alpha, \beta, \gamma \in [0^\circ, 180^\circ]$ are measured from the positive $x, y, z$ axes to the tail of $\mathbf{A}$. Their cosines are the **direction cosines**, which equal the components of the **unit vector** $\mathbf{u}_A = \mathbf{A}/A$:
>
> Formula: $\cos\alpha = \frac{A_x}{A},\ \cos\beta = \frac{A_y}{A},\ \cos\gamma = \frac{A_z}{A}$, with $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$
>
> *(Hibbeler pp. 45–46; Capote & Mandawe p. 343)*

When two of $(\alpha, \beta, \gamma)$ are known, $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$ yields the third angle up to sign (check the octant of the vector to choose $+$ or $-$). When the direction is specified by a **transverse angle** $\theta$ in the $x$–$y$ plane and an **azimuth angle** $\phi$ from the $z$ axis (or elevation angle from the $x$–$y$ plane), resolve twice in two orthogonal steps rather than memorizing one formula *(Hibbeler pp. 46–48)*.

![[stat-1-03.png|480]]
*(a) 3D Cartesian components and coordinate direction angles $\alpha, \beta, \gamma$; (b) orthogonal projection $\mathbf{A}_a$ and perpendicular component $\mathbf{A}_\perp$ onto line $a$–$a$ via the dot product. Based on Hibbeler Figs. 2–26 and 2–41.*

### 3.1 Position vectors and force directed along a line

> [!info] Position vector
> **A position vector** $\mathbf{r}_{AB}$ locates point $B(x_B, y_B, z_B)$ relative to point $A(x_A, y_A, z_A)$ by subtracting tail coordinates from head coordinates:
>
> Formula: $\mathbf{r}_{AB} = \mathbf{r}_B - \mathbf{r}_A = (x_B - x_A)\mathbf{i} + (y_B - y_A)\mathbf{j} + (z_B - z_A)\mathbf{k}$
>
> Units: length ($\text{m}$ or $\text{ft}$)
>
> *(Hibbeler p. 57)*

A force of magnitude $F$ directed along cable or line $AB$ shares the same unit vector $\mathbf{u}_{AB} = \mathbf{r}_{AB}/r_{AB}$ *(Hibbeler p. 59)*:

$$\mathbf{F} = F\mathbf{u}_{AB} = F\left(\frac{(x_B - x_A)\mathbf{i} + (y_B - y_A)\mathbf{j} + (z_B - z_A)\mathbf{k}}{\sqrt{(x_B - x_A)^2 + (y_B - y_A)^2 + (z_B - z_A)^2}}\right)$$

To add several 3D concurrent forces, express each as a Cartesian vector and sum matching components: $\mathbf{F}_R = \sum F_x\,\mathbf{i} + \sum F_y\,\mathbf{j} + \sum F_z\,\mathbf{k}$ *(Hibbeler p. 47)*.

> [!example] Worked Example 8. 3D Resolution by Transverse/Azimuth Angles (Hibbeler Ex. 2.8, p. 48)
> A force $F = 100\text{ lb}$ acts at $60^\circ$ above the $x$–$y$ horizontal plane, and its horizontal projection $F'$ lies in the $x$–$y$ quadrant with $+x$ and $-y$ at $45^\circ$ from the $+x$ axis. Express $\mathbf{F}$ as a Cartesian vector and find its coordinate direction angles $\alpha, \beta, \gamma$.
>
> **Basis.** Two-step right-triangle projection ($z$ axis and $x$–$y$ plane, then $x$ and $y$ axes), followed by unit-vector direction cosines. *(Hibbeler p. 48)*
>
> **Step 1 — Resolve into vertical ($z$) and horizontal ($x$–$y$) components:**
> $$F_z = (100\text{ lb})\sin 60^\circ = 86.60\text{ lb}$$
> $$F' = (100\text{ lb})\cos 60^\circ = 50.00\text{ lb}$$
>
> **Step 2 — Resolve $F'$ into $x$ ($+$) and $y$ ($-$) components:**
> $$F_x = F'\cos 45^\circ = (50.00\text{ lb})\cos 45^\circ = 35.36\text{ lb}$$
> $$F_y = -F'\sin 45^\circ = -(50.00\text{ lb})\sin 45^\circ = -35.36\text{ lb}$$
> $$\mathbf{F} = \{35.4\mathbf{i} - 35.4\mathbf{j} + 86.6\mathbf{k}\}\text{ lb}$$
>
> **Step 3 — Coordinate direction angles from $\mathbf{u} = \mathbf{F}/F$:**
> $$\alpha = \cos^{-1}\left(\frac{35.36\text{ lb}}{100\text{ lb}}\right) = 69.3^\circ, \qquad \beta = \cos^{-1}\left(\frac{-35.36\text{ lb}}{100\text{ lb}}\right) = 110.7^\circ, \qquad \gamma = \cos^{-1}\left(\frac{86.60\text{ lb}}{100\text{ lb}}\right) = 30.0^\circ$$
>
> > [!success] Answer
> > $\mathbf{F} = \{35.4\mathbf{i} - 35.4\mathbf{j} + 86.6\mathbf{k}\}\text{ lb}$; $\alpha = 69.3^\circ$, $\beta = 111^\circ$, $\gamma = 30.0^\circ$

> [!example] Worked Example 9. 3D Cable Resultant via Position Vectors (Hibbeler Ex. 2.12, p. 61)
> Two roof cables exert forces $F_{AB} = 100\text{ N}$ and $F_{AC} = 120\text{ N}$ on a wall hook at $A(0, 0, 4\text{ m})$. Cable $AB$ attaches at $B(4\text{ m}, 0, 0)$ and cable $AC$ attaches at $C(4\text{ m}, 2\text{ m}, 0)$. Determine the resultant force $\mathbf{F}_R$ acting at $A$.
>
> **Basis.** Head-minus-tail position vectors from $A$ to $B$ and $A$ to $C$, scaled by $\mathbf{F} = F(\mathbf{r}/r)$. *(Hibbeler p. 61)*
>
> **Step 1 — Express $\mathbf{F}_{AB}$ as a Cartesian vector:**
> $$\mathbf{r}_{AB} = (4 - 0)\mathbf{i} + (0 - 0)\mathbf{j} + (0 - 4)\mathbf{k} = \{4\mathbf{i} - 4\mathbf{k}\}\text{ m}, \qquad r_{AB} = \sqrt{(4\text{ m})^2 + (-4\text{ m})^2} = 5.657\text{ m}$$
> $$\mathbf{F}_{AB} = (100\text{ N})\left(\frac{4\mathbf{i} - 4\mathbf{k}}{5.657}\right) = \{70.71\mathbf{i} - 70.71\mathbf{k}\}\text{ N}$$
>
> **Step 2 — Express $\mathbf{F}_{AC}$ as a Cartesian vector:**
> $$\mathbf{r}_{AC} = \{4\mathbf{i} + 2\mathbf{j} - 4\mathbf{k}\}\text{ m}, \qquad r_{AC} = \sqrt{(4\text{ m})^2 + (2\text{ m})^2 + (-4\text{ m})^2} = 6.000\text{ m}$$
> $$\mathbf{F}_{AC} = (120\text{ N})\left(\frac{4\mathbf{i} + 2\mathbf{j} - 4\mathbf{k}}{6.000}\right) = \{80.00\mathbf{i} + 40.00\mathbf{j} - 80.00\mathbf{k}\}\text{ N}$$
>
> **Step 3 — Sum Cartesian components:**
> $$\mathbf{F}_R = \mathbf{F}_{AB} + \mathbf{F}_{AC} = \{(70.71 + 80.00)\mathbf{i} + 40.00\mathbf{j} + (-70.71 - 80.00)\mathbf{k}\}\text{ N} = \{150.7\mathbf{i} + 40.0\mathbf{j} - 150.7\mathbf{k}\}\text{ N}$$
>
> > [!success] Answer
> > $\mathbf{F}_R = \{151\mathbf{i} + 40.0\mathbf{j} - 151\mathbf{k}\}\text{ N}$ ($|\mathbf{F}_R| = 217\text{ N}$)

### 3.2 Dot product, angle between vectors, and projection

> [!info] Dot (scalar) product
> **The dot product** of two vectors $\mathbf{A}$ and $\mathbf{B}$ separated by angle $\theta \in [0^\circ, 180^\circ]$ at their tails is a scalar defined by:
>
> Formula: $\mathbf{A} \cdot \mathbf{B} = AB\cos\theta = A_x B_x + A_y B_y + A_z B_z$
>
> *(Hibbeler pp. 69–70; Capote & Mandawe p. 338)*

Two engineering tasks rely on the dot product *(Hibbeler p. 70)*:

1. **Angle between two 3D lines or vectors:** $\theta = \cos^{-1}\left(\frac{\mathbf{A}\cdot\mathbf{B}}{AB}\right)$. If $\mathbf{A}\cdot\mathbf{B} = 0$ (and neither vector is zero), $\theta = 90^\circ$ and the vectors are **orthogonal** (perpendicular).
2. **Parallel and perpendicular components onto a line $a$–$a$ with unit vector $\mathbf{u}_a$:**
   $$A_a = \mathbf{A} \cdot \mathbf{u}_a, \qquad \mathbf{A}_a = A_a\mathbf{u}_a, \qquad \mathbf{A}_\perp = \mathbf{A} - \mathbf{A}_a, \qquad A_\perp = \sqrt{A^2 - A_a^2}$$

> [!tip] Quick fact
> The **orthogonal projection** $F_u = \mathbf{F} \cdot \mathbf{u}_u = F\cos\theta$ onto an axis is **not** equal to the parallelogram-law component along $u$ unless the $u$ and $v$ axes are perpendicular *(Hibbeler Ex. 2.14, p. 71)*.

For three 3D vectors $\mathbf{A}, \mathbf{B}, \mathbf{C}$, the **scalar triple product** $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C}$ is computed as the $3 \times 3$ determinant of their components (used later in Statics for the moment of a force about a line) *(Day 19 Lec #4; Capote & Mandawe p. 338)*:

$$(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C} = \begin{vmatrix} A_x & A_y & A_z \\ B_x & B_y & B_z \\ C_x & C_y & C_z \end{vmatrix}$$

> [!example] Worked Example 10. Force Projection & Angle in 3D (Hibbeler Ex. 2.15 & 2.16, pp. 72–73)
> (a) A frame member $AB$ runs from $A(0,0,0)$ to $B(2\text{ m}, 6\text{ m}, 3\text{ m})$ and carries a horizontal force $\mathbf{F} = \{300\mathbf{j}\}\text{ N}$ at $B$. Find the magnitudes of the components of $\mathbf{F}$ parallel ($F_{AB}$) and perpendicular ($F_\perp$) to $AB$.
> (b) At joint $B$, pipe segment $BA$ has $\mathbf{r}_{BA} = \{-2\mathbf{i} - 2\mathbf{j} + 1\mathbf{k}\}\text{ ft}$ and cable $BC$ has $\mathbf{r}_{BC} = \{-3\mathbf{j} + 1\mathbf{k}\}\text{ ft}$ carrying $F = 80\text{ lb}$ along $BC$. Find the angle $\theta$ between $F$ and $BA$, and the scalar projection $F_{BA}$.
>
> **Basis.** Unit vector along the target axis dotted with the force vector. *(Hibbeler pp. 72–73)*
>
> **Step 1 — Part (a), unit vector along $AB$ and parallel projection:**
> $$r_{AB} = \sqrt{(2\text{ m})^2 + (6\text{ m})^2 + (3\text{ m})^2} = 7.000\text{ m}, \qquad \mathbf{u}_B = \frac{2\mathbf{i} + 6\mathbf{j} + 3\mathbf{k}}{7.000} = 0.2857\mathbf{i} + 0.8571\mathbf{j} + 0.4286\mathbf{k}$$
> $$F_{AB} = \mathbf{F} \cdot \mathbf{u}_B = (0)(0.2857) + (300\text{ N})(0.8571) + (0)(0.4286) = 257.1\text{ N}$$
> $$F_\perp = \sqrt{F^2 - F_{AB}^2} = \sqrt{(300\text{ N})^2 - (257.14\text{ N})^2} = 154.5\text{ N}$$
>
> **Step 2 — Part (b), angle between $\mathbf{r}_{BA}$ and $\mathbf{r}_{BC}$:**
> $$r_{BA} = \sqrt{(-2\text{ ft})^2 + (-2\text{ ft})^2 + (1\text{ ft})^2} = 3.000\text{ ft}, \qquad r_{BC} = \sqrt{0 + (-3\text{ ft})^2 + (1\text{ ft})^2} = \sqrt{10}\text{ ft}$$
> $$\cos\theta = \frac{\mathbf{r}_{BA}\cdot\mathbf{r}_{BC}}{r_{BA}r_{BC}} = \frac{(-2)(0) + (-2)(-3) + (1)(1)}{(3.000)(\sqrt{10})} = \frac{7}{3\sqrt{10}} = 0.7379 \implies \theta = 42.45^\circ$$
>
> **Step 3 — Projection of $F = 80\text{ lb}$ along $BA$:**
> $$F_{BA} = F\cos\theta = (80\text{ lb})(0.7379) = 59.03\text{ lb}$$
>
> > [!success] Answer
> > (a) $F_{AB} = 257\text{ N}$, $F_\perp = 155\text{ N}$
> > (b) $\theta = 42.5^\circ$, $F_{BA} = 59.0\text{ lb}$

> [!example] Worked Example 11. 3D Vector Operations Drill Set (Day 19 Lec #1–4; Day 19 TH #12, #20)
> Evaluate these six board-style 3D vector problems:
> (a) *(Day 19 Lec #1 / TH #34)* Compare $\mathbf{A} = \mathbf{i} + 2\mathbf{j} + \mathbf{k}$ and $\mathbf{B} = \mathbf{i} + 3\mathbf{j} - 7\mathbf{k}$.
> (b) *(Day 19 Lec #2)* Find the angle between $\mathbf{A} = \mathbf{i} + 2\mathbf{j} + \mathbf{k}$ and the $+x$ axis.
> (c) *(Day 19 Lec #3)* Points in space are $A(1, 2, 3)$ and $B(4, -1, 2)$. Find the angle between radius vectors $\mathbf{r}_A$ and $\mathbf{r}_B$.
> (d) *(Day 19 Lec #4)* Given $\mathbf{A} = 3\mathbf{i} + 2\mathbf{j}$, $\mathbf{B} = 2\mathbf{i} + 3\mathbf{j} + \mathbf{k}$, $\mathbf{C} = 5\mathbf{i} + 2\mathbf{k}$, evaluate $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C}$.
> (e) *(Day 19 TH #12)* Find $\mathbf{R} = \mathbf{F}_1 + \mathbf{F}_2 + \mathbf{F}_3$ for $\mathbf{F}_1 = 4\mathbf{i} + 7\mathbf{j} + 6\mathbf{k}$, $\mathbf{F}_2 = 9\mathbf{i} + 2\mathbf{j} + 11\mathbf{k}$, $\mathbf{F}_3 = 5\mathbf{i} - 3\mathbf{j} - 8\mathbf{k}$.
> (f) *(Day 19 TH #20)* Find $|\mathbf{R}|$ for $\mathbf{F}_1 = \mathbf{i} + 3\mathbf{j} + 4\mathbf{k}$, $\mathbf{F}_2 = 2\mathbf{i} + 7\mathbf{j} - \mathbf{k}$, $\mathbf{F}_3 = -\mathbf{i} + 4\mathbf{j} + 2\mathbf{k}$.
>
> **Basis.** Cartesian dot product, direction cosine, determinant scalar triple product, and componentwise addition. *(Day 19 Lec #1–4; Day 19 TH #12, #20)*
>
> **Step 1 — Part (a), check orthogonality via dot product:**
> $$\mathbf{A}\cdot\mathbf{B} = (1)(1) + (2)(3) + (1)(-7) = 1 + 6 - 7 = 0 \implies \text{orthogonal (perpendicular)}$$
>
> **Step 2 — Part (b), direction angle $\alpha$ with $+x$ axis:**
> $$|\mathbf{A}| = \sqrt{1^2 + 2^2 + 1^2} = \sqrt{6}, \qquad \alpha = \cos^{-1}\left(\frac{1}{\sqrt{6}}\right) = 65.91^\circ \approx 66^\circ$$
>
> **Step 3 — Part (c), angle between $\mathbf{r}_A$ and $\mathbf{r}_B$:**
> $$\mathbf{r}_A\cdot\mathbf{r}_B = (1)(4) + (2)(-1) + (3)(2) = 8, \qquad |\mathbf{r}_A| = \sqrt{1^2 + 2^2 + 3^2} = \sqrt{14}, \qquad |\mathbf{r}_B| = \sqrt{4^2 + (-1)^2 + 2^2} = \sqrt{21}$$
> $$\theta = \cos^{-1}\left(\frac{8}{\sqrt{14}\sqrt{21}}\right) = \cos^{-1}\left(\frac{8}{\sqrt{294}}\right) = 62.19^\circ$$
>
> **Step 4 — Part (d), scalar triple product $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C}$:**
> $$\mathbf{A} \times \mathbf{B} = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 3 & 2 & 0 \\ 2 & 3 & 1 \end{vmatrix} = (2 - 0)\mathbf{i} - (3 - 0)\mathbf{j} + (9 - 4)\mathbf{k} = 2\mathbf{i} - 3\mathbf{j} + 5\mathbf{k}$$
> $$(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C} = (2)(5) + (-3)(0) + (5)(2) = 10 + 0 + 10 = 20$$
>
> **Step 5 — Parts (e) and (f), 3D vector sums:**
> $$\mathbf{R}_{(e)} = (4 + 9 + 5)\mathbf{i} + (7 + 2 - 3)\mathbf{j} + (6 + 11 - 8)\mathbf{k} = 18\mathbf{i} + 6\mathbf{j} + 9\mathbf{k}$$
> $$\mathbf{R}_{(f)} = (1 + 2 - 1)\mathbf{i} + (3 + 7 + 4)\mathbf{j} + (4 - 1 + 2)\mathbf{k} = 2\mathbf{i} + 14\mathbf{j} + 5\mathbf{k}, \qquad |\mathbf{R}_{(f)}| = \sqrt{2^2 + 14^2 + 5^2} = \sqrt{225} = 15$$
>
> > [!success] Answer
> > (a) The vectors are orthogonal (Option C)
> > (b) $65.9^\circ \approx 66^\circ$ (Option C)
> > (c) $62.2^\circ$ (Option A prints $62.1^\circ$)[^lec3-round]
> > (d) $20$ (Option A)
> > (e) $\mathbf{R} = 18\mathbf{i} + 6\mathbf{j} + 9\mathbf{k}$ (Option A)
> > (f) $|\mathbf{R}| = 15$ (Option A)

---

## 4. Free-body diagrams and coplanar particle equilibrium

A particle is in **static equilibrium** when it remains at rest (or moves with constant velocity) so the vector resultant of all external forces acting on it is zero *(Hibbeler p. 87)*:

$$\sum \mathbf{F} = \mathbf{0}$$

In 2D ($x$–$y$ plane), resolving into $\mathbf{i}$ and $\mathbf{j}$ yields two independent scalar equations of equilibrium *(Hibbeler p. 91; Capote & Mandawe p. 343)*:

$$\sum F_x = 0, \qquad \sum F_y = 0$$

Because there are two independent scalar equations, a single 2D particle FBD can solve for **at most two unknowns** (two magnitudes, one magnitude and one angle, or two angles) *(Hibbeler p. 91)*.

> [!info] Free-body diagram (FBD)
> **A free-body diagram** is an isolated sketch of the particle freed from all supports, showing every active force (such as weight or applied loads) and reactive force (such as cable tensions, spring forces, or normal reactions) that acts directly on it.
>
> Procedure: (1) draw the outlined shape of the isolated body/ring/knot; (2) show all active and reactive forces; (3) label known magnitudes/angles and assign symbols to unknowns.
>
> *(Hibbeler p. 89)*

### 4.1 Springs, cables, pulleys, and smooth surfaces

Three idealized elements dominate particle equilibrium problems *(Hibbeler p. 88)*:

1. **Linearly elastic spring:** Force magnitude is proportional to deformation $s = l - l_0$ measured from the unstretched length $l_0$:
   $$F = ks$$
   where $k$ is the spring stiffness ($\text{N/m}$ or $\text{lb/ft}$). If $s > 0$ (elongation), the spring pulls on the particle; if $s < 0$ (compression), it pushes.
2. **Inextensible cable and frictionless pulley:** Cables have negligible weight, never stretch, and can carry **tension (pulling force) only** along the cable's line of action. A continuous cable passing over a frictionless pulley carries **constant tension $T$** on both sides regardless of wrap angle.
3. **Smooth contact surface:** Friction is zero, so the surface exerts only a **normal force $\mathbf{N}$** directed perpendicular to the tangent surface toward the body.

> [!tip] Quick fact
> **Lami's Theorem (Board shortcut):** When exactly three concurrent coplanar forces $\mathbf{F}_1, \mathbf{F}_2, \mathbf{F}_3$ hold a particle in equilibrium, they form a closed triangle and satisfy $F_1/\sin\alpha = F_2/\sin\beta = F_3/\sin\gamma$, where $\alpha, \beta, \gamma$ are the angles opposite each force.

![[stat-1-04.png|480]]
*(a) Spring–cord particle FBD (Hibbeler Ex. 3.4); (b) boom and horizontal cable supporting a hanging weight (Day 19 Lec #8); (c) two smooth spheres in a $30^\circ$/$60^\circ$ channel with upper-sphere FBD (Day 19 Lec #11).*

> [!example] Worked Example 12. Coplanar Cable Equilibrium & Limiting Angle (Hibbeler Ex. 3.2 & 3.3, pp. 93–94)
> (a) A $60\text{ kg}$ cylinder hangs at $B$ from cable $BD$, held by cable $BA$ (3–4–5 slope up-left) and cable $BC$ ($45^\circ$ above $+x$). Find the tensions $T_A$ and $T_C$.
> (b) A $200\text{ kg}$ crate hangs at $A$ from horizontal rope $AB$ and inclined rope $AC$ (angle $\theta$ above $-x$). Each rope breaks at $10\text{ kN}$. Find the smallest angle $\theta$ before either rope breaks.
>
> **Basis.** Isolated ring FBD, $W = mg$ with $g = 9.81\text{ m/s}^2$, and 2D equilibrium $\sum F_x = 0, \sum F_y = 0$. *(Hibbeler pp. 93–94)*
>
> **Step 1 — Part (a), cylinder weight and ring $B$ equilibrium:**
> $$W = m g = (60\text{ kg})(9.81\text{ m/s}^2) = 588.6\text{ N}$$
> $$\sum F_x = 0: \quad T_C\cos 45^\circ - \left(\frac{4}{5}\right)T_A = 0 \implies T_A = 0.8839\,T_C$$
> $$\sum F_y = 0: \quad T_C\sin 45^\circ + \left(\frac{3}{5}\right)T_A - 588.6\text{ N} = 0$$
> $$T_C\left(\sin 45^\circ + 0.6 \times 0.8839\right) = 588.6\text{ N} \implies T_C = \frac{588.6\text{ N}}{1.2374} = 475.7\text{ N}$$
> $$T_A = 0.8839(475.66\text{ N}) = 420.4\text{ N}$$
>
> **Step 2 — Part (b), identify critical rope and solve for $\theta_{\min}$:**
> $$W = (200\text{ kg})(9.81\text{ m/s}^2) = 1962\text{ N}$$
> From $\sum F_x = 0$, $F_B = F_C\cos\theta \le F_C$, so inclined rope $AC$ always carries the larger tension and reaches $F_{C,\max} = 10\,000\text{ N}$ first.
> $$\sum F_y = 0: \quad (10\,000\text{ N})\sin\theta - 1962\text{ N} = 0 \implies \theta = \sin^{-1}(0.1962) = 11.31^\circ$$
>
> > [!success] Answer
> > (a) $T_C = 476\text{ N}$, $T_A = 420\text{ N}$
> > (b) $\theta_{\min} = 11.3^\circ$ (with $F_B = 9.81\text{ kN}$)

> [!example] Worked Example 13. Particle Equilibrium with an Elastic Spring (Hibbeler Ex. 3.4, p. 95)
> An $8\text{ kg}$ lamp is suspended at ring $A$ by cord $AC$ ($30^\circ$ above $-x$) and horizontal spring $AB$ ($k_{AB} = 300\text{ N/m}$, undeformed length $l_{0,AB} = 0.4\text{ m}$). The horizontal distance between wall mounts $C$ and $B$ is $2\text{ m}$. Determine the required length of cord $AC$.
>
> **Basis.** Force balance gives spring tension $T_{AB}$, Hooke's law gives stretch $s_{AB}$, and horizontal geometry gives $l_{AC}$. *(Hibbeler p. 95)*
>
> **Step 1 — Solve $\sum F_y = 0$ and $\sum F_x = 0$ at ring $A$:**
> $$W = (8\text{ kg})(9.81\text{ m/s}^2) = 78.48\text{ N}$$
> $$\sum F_y = 0: \quad T_{AC}\sin 30^\circ - 78.48\text{ N} = 0 \implies T_{AC} = 156.96\text{ N}$$
> $$\sum F_x = 0: \quad T_{AB} - T_{AC}\cos 30^\circ = 0 \implies T_{AB} = (156.96\text{ N})\cos 30^\circ = 135.93\text{ N}$$
>
> **Step 2 — Spring stretch and stretched length:**
> $$s_{AB} = \frac{T_{AB}}{k_{AB}} = \frac{135.93\text{ N}}{300\text{ N/m}} = 0.4531\text{ m}$$
> $$l_{AB} = l_{0,AB} + s_{AB} = 0.4\text{ m} + 0.4531\text{ m} = 0.8531\text{ m}$$
>
> **Step 3 — Horizontal span geometry for $l_{AC}$:**
> $$2\text{ m} = l_{AC}\cos 30^\circ + l_{AB} \implies l_{AC} = \frac{2\text{ m} - 0.8531\text{ m}}{\cos 30^\circ} = 1.324\text{ m}$$
>
> > [!success] Answer
> > $l_{AC} = 1.32\text{ m}$

> [!example] Worked Example 14. Boom Cable and Sagging Midpoint Rope (Day 19 Lec #8 & #9)
> (a) *(Day 19 Lec #8)* A weightless boom inclined at $60^\circ$ to the floor supports a $1000\text{ kN}$ load[^boom-load] at tip $B$ and is held by horizontal cable $AB$ attached to a vertical wall. Find the tension $T_{AB}$ in cable $AB$.
> (b) *(Day 19 Lec #9 / TH #40)* A $100\text{ lb}$ load hangs from the midpoint of a rope stretched between two rigid walls $30\text{ ft}$ apart and produces a midpoint sag of $4\text{ ft}$. Find the tension in the rope.
>
> **Basis.** Three concurrent forces at tip $B$ (Part a) and at the midpoint knot (Part b). *(Day 19 Lec #8, #9)*
>
> **Step 1 — Part (a), equilibrium at tip $B$:**
> The weightless pin-connected boom is a two-force compression member along $60^\circ$.
> $$\sum F_y = 0: \quad F_{\text{boom}}\sin 60^\circ - 1000\text{ kN} = 0 \implies F_{\text{boom}} = \frac{1000\text{ kN}}{\sin 60^\circ} = 1154.7\text{ kN}$$
> $$\sum F_x = 0: \quad F_{\text{boom}}\cos 60^\circ - T_{AB} = 0 \implies T_{AB} = \frac{1000\text{ kN}}{\tan 60^\circ} = 577.35\text{ kN}$$
>
> **Step 2 — Part (b), midpoint sag triangle and vertical balance:**
> Each half of the rope spans $15\text{ ft}$ horizontally and rises $4\text{ ft}$ vertically, giving hypotenuse $L_{\text{half}} = \sqrt{(15\text{ ft})^2 + (4\text{ ft})^2} = 15.524\text{ ft}$. By symmetry, both halves carry equal tension $T$:
> $$\sum F_y = 0: \quad 2T\left(\frac{4\text{ ft}}{15.524\text{ ft}}\right) - 100\text{ lbf} = 0 \implies T = (50\text{ lbf})\left(\frac{15.524}{4}\right) = 194.05\text{ lbf}$$
>
> > [!success] Answer
> > (a) $T_{AB} = 577.4\text{ kN} \approx 580\text{ kN}$ (Option C)
> > (b) $T = 194.1\text{ lbf} \approx 194\text{ lbf}$ (Option A)

> [!example] Worked Example 15. Smooth Identical Spheres in a Channel (Day 19 Lec #11 / TH #35)
> Two identical smooth spheres weighing $100\text{ kN}$ each rest between a vertical left wall, a horizontal floor, and a $60^\circ$ right inclined wall (see Fig. 4c). The line connecting their centers makes $30^\circ$ with the horizontal. Determine the contact reaction force $R_A$ at point $A$ between the two spheres.
>
> **Basis.** Smooth walls exert normal reactions only; isolate the upper sphere first because its FBD has only two unknown forces ($R_A$ and $N_{\text{wall}}$). *(Day 19 Lec #11)*
>
> **Step 1 — Establish force directions on the upper sphere:**
> Weight $W = 100\text{ kN}$ acts straight down. Contact force $R_A$ from the lower sphere pushes along the center line at $30^\circ$ above $+x$. The $60^\circ$ right wall exerts normal force $N_{\text{wall}}$ perpendicular to the wall, which points upward-left at $90^\circ - 60^\circ = 30^\circ$ above $-x$.
>
> **Step 2 — Apply 2D equilibrium to the upper sphere:**
> $$\sum F_x = 0: \quad R_A\cos 30^\circ - N_{\text{wall}}\cos 30^\circ = 0 \implies N_{\text{wall}} = R_A$$
> $$\sum F_y = 0: \quad R_A\sin 30^\circ + N_{\text{wall}}\sin 30^\circ - 100\text{ kN} = 0$$
> $$2R_A\sin 30^\circ = 100\text{ kN} \implies 2R_A(0.5) = 100\text{ kN} \implies R_A = 100\text{ kN}$$
>
> > [!success] Answer
> > $R_A = 100\text{ kN}$ (Option D)

---

## 5. Three-dimensional particle equilibrium

In 3D space, vector equilibrium $\sum \mathbf{F} = \mathbf{0}$ expands into $\sum F_x\mathbf{i} + \sum F_y\mathbf{j} + \sum F_z\mathbf{k} = \mathbf{0}$. Setting each component to zero gives **three independent scalar equations** *(Hibbeler p. 107; Capote & Mandawe p. 343)*:

$$\sum F_x = 0, \qquad \sum F_y = 0, \qquad \sum F_z = 0$$

These three equations solve for up to **three unknowns** at a single 3D node or particle. Express every force on the FBD as a Cartesian vector ($\mathbf{F} = F\mathbf{u}$ from direction cosines or from position vectors $\mathbf{r}/r$), group coefficients of $\mathbf{i}$, $\mathbf{j}$, and $\mathbf{k}$, and solve the resulting $3 \times 3$ linear system *(Hibbeler pp. 107–110)*. Look first for a coordinate axis that contains only one unknown (often $\sum F_z = 0$ or $\sum F_y = 0$ when cables are symmetric) before running full elimination.

![[stat-1-05.png|480]]
*(a) 3D cable and spring assembly supporting a 100 kg crate and (b) isolated 3D free-body diagram at node A (Hibbeler Ex. 3.8).*

> [!tip] Quick fact
> If two 3D cables lie symmetrically on opposite sides of a coordinate plane (for example, $y = \pm 4\text{ ft}$ with identical $x$ and $z$ coordinates), setting $\sum F_y = 0$ proves their tensions are equal on inspection before any substitution *(Hibbeler Ex. 3.7, p. 109)*.

> [!example] Worked Example 16. Decoupled 3D Equilibrium with a Spring (Hibbeler Ex. 3.5, p. 107)
> A $90\text{ lb}$ load hangs from hook $A$ (along $-z$), supported by spring $AB$ along $+y$ ($k = 500\text{ lb/ft}$), cable $AC$ in the $x$–$z$ plane with a $3$–$4$–$5$ slope (upward along $+z$ and $-x$), and cable $AD$ in the $x$–$y$ plane directed $30^\circ$ from $-y$ toward $+x$. Find $F_C$, $F_D$, $F_B$, and spring stretch $s_{AB}$.
>
> **Basis.** Decoupled scalar resolution along $x, y, z$ axes at hook $A$. *(Hibbeler p. 107)*
>
> **Step 1 — Solve $\sum F_z = 0$ for $F_C$:**
> $$\sum F_z = 0: \quad \left(\frac{3}{5}\right)F_C - 90\text{ lb} = 0 \implies F_C = 150.0\text{ lb}$$
>
> **Step 2 — Solve $\sum F_x = 0$ for $F_D$:**
> $$\sum F_x = 0: \quad F_D\sin 30^\circ - \left(\frac{4}{5}\right)(150.0\text{ lb}) = 0 \implies F_D = \frac{120.0\text{ lb}}{0.5} = 240.0\text{ lb}$$
>
> **Step 3 — Solve $\sum F_y = 0$ for $F_B$, then find $s_{AB}$:**
> $$\sum F_y = 0: \quad -F_D\cos 30^\circ + F_B = 0 \implies F_B = (240.0\text{ lb})\cos 30^\circ = 207.85\text{ lb}$$
> $$s_{AB} = \frac{F_B}{k} = \frac{207.85\text{ lb}}{500\text{ lb/ft}} = 0.4157\text{ ft}$$
>
> > [!success] Answer
> > $F_C = 150\text{ lb}$, $F_D = 240\text{ lb}$, $F_B = 208\text{ lb}$, $s_{AB} = 0.416\text{ ft}$

> [!example] Worked Example 17. Symmetric 3D Cable Equilibrium (Hibbeler Ex. 3.7, p. 109)
> A $40\text{ lb}$ crate hangs from ring $A(0,0,0)$ supported by horizontal cable $AD$ along $+x$ and two cables attached at $B(-3\text{ ft}, -4\text{ ft}, 8\text{ ft})$ and $C(-3\text{ ft}, 4\text{ ft}, 8\text{ ft})$. Determine the tension in each cable.
>
> **Basis.** Position-vector formulation at node $A$; $y$-symmetry forces $F_B = F_C$. *(Hibbeler p. 109)*
>
> **Step 1 — Unit vectors for $AB$ and $AC$:**
> $$r_{AB} = r_{AC} = \sqrt{(-3\text{ ft})^2 + (\pm 4\text{ ft})^2 + (8\text{ ft})^2} = \sqrt{89}\text{ ft} = 9.434\text{ ft}$$
> $$\mathbf{F}_B = F_B\left(\frac{-3\mathbf{i} - 4\mathbf{j} + 8\mathbf{k}}{\sqrt{89}}\right) = (-0.3180\mathbf{i} - 0.4240\mathbf{j} + 0.8480\mathbf{k})F_B$$
> $$\mathbf{F}_C = F_C\left(\frac{-3\mathbf{i} + 4\mathbf{j} + 8\mathbf{k}}{\sqrt{89}}\right) = (-0.3180\mathbf{i} + 0.4240\mathbf{j} + 0.8480\mathbf{k})F_C$$
>
> **Step 2 — Equilibrium equations ($\mathbf{F}_D = F_D\mathbf{i}$, $\mathbf{W} = -40\mathbf{k}\text{ lb}$):**
> $$\sum F_y = 0: \quad -0.4240 F_B + 0.4240 F_C = 0 \implies F_B = F_C$$
> $$\sum F_z = 0: \quad 0.8480 F_B + 0.8480 F_C - 40\text{ lb} = 0 \implies 1.6960 F_B = 40\text{ lb} \implies F_B = F_C = 23.59\text{ lb}$$
> $$\sum F_x = 0: \quad -0.3180(23.59\text{ lb}) - 0.3180(23.59\text{ lb}) + F_D = 0 \implies F_D = 15.00\text{ lb}$$
>
> > [!success] Answer
> > $F_B = F_C = 23.6\text{ lb}$, $F_D = 15.0\text{ lb}$

> [!example] Worked Example 18. General 3D Equilibrium Mixing Direction Angles & Coordinates (Hibbeler Ex. 3.8, p. 110)
> A $100\text{ kg}$ crate hangs from ring $A(0,0,0)$ supported by cord $AB$ along $+x$, cord $AC$ with coordinate direction angles $\alpha = 120^\circ, \beta = 135^\circ, \gamma = 60^\circ$, and cord $AD$ anchored at $D(-1\text{ m}, 2\text{ m}, 2\text{ m})$ (see Fig. 5). Determine the tension in each cord.
>
> **Basis.** Express $\mathbf{F}_C$ via direction cosines and $\mathbf{F}_D$ via position vector $\mathbf{r}_{AD}$, then solve the $3\times 3$ system. *(Hibbeler p. 110)*
>
> **Step 1 — Weight and Cartesian force vectors:**
> $$W = (100\text{ kg})(9.81\text{ m/s}^2) = 981.0\text{ N} \implies \mathbf{W} = \{-981.0\mathbf{k}\}\text{ N}$$
> $$\mathbf{F}_B = F_B\mathbf{i}$$
> $$\mathbf{F}_C = F_C(\cos 120^\circ\mathbf{i} + \cos 135^\circ\mathbf{j} + \cos 60^\circ\mathbf{k}) = (-0.5000\mathbf{i} - 0.7071\mathbf{j} + 0.5000\mathbf{k})F_C$$
> $$r_{AD} = \sqrt{(-1\text{ m})^2 + (2\text{ m})^2 + (2\text{ m})^2} = 3.000\text{ m}, \qquad \mathbf{F}_D = F_D\left(\frac{-1\mathbf{i} + 2\mathbf{j} + 2\mathbf{k}}{3}\right) = (-0.3333\mathbf{i} + 0.6667\mathbf{j} + 0.6667\mathbf{k})F_D$$
>
> **Step 2 — Scalar equilibrium equations:**
> $$\sum F_x = 0: \quad F_B - 0.5000 F_C - 0.3333 F_D = 0$$
> $$\sum F_y = 0: \quad -0.7071 F_C + 0.6667 F_D = 0 \implies F_D = 1.0607 F_C$$
> $$\sum F_z = 0: \quad 0.5000 F_C + 0.6667(1.0607 F_C) - 981.0\text{ N} = 0 \implies 1.2071 F_C = 981.0\text{ N}$$
>
> **Step 3 — Back-substitute for $F_C$, $F_D$, and $F_B$:**
> $$F_C = 812.7\text{ N}, \qquad F_D = 1.0607(812.69\text{ N}) = 862.0\text{ N}$$
> $$F_B = 0.5000(812.69\text{ N}) + 0.3333(861.98\text{ N}) = 693.7\text{ N}$$
>
> > [!success] Answer
> > $F_C = 813\text{ N}$, $F_D = 862\text{ N}$, $F_B = 694\text{ N}$

---

## 6. Self-checks

> [!question]- 1. Why can a component $F_u$ obtained by the parallelogram law be larger than the resultant $F$ itself, whereas an orthogonal projection $F_a = \mathbf{F}\cdot\mathbf{u}_a$ cannot exceed $F$?
> > [!success]- Answer
> > By the parallelogram law, lines parallel to $u$ and $v$ form an oblique triangle where the side opposite an obtuse angle can exceed the side representing $F$ (e.g., Hibbeler Ex. 2.2 gives $F_u = 1039\text{ lb}$ for $F = 600\text{ lb}$). By contrast, an orthogonal projection forms a right triangle whose hypotenuse is $F$, so $|F_a| = |F\cos\theta| \le F$.

> [!question]- 2. Two forces yield $\sum F_x = -135.7\text{ N}$ and $\sum F_y = +303.5\text{ N}$. A student enters $\tan^{-1}(303.5 / -135.7)$ into a calculator and reports $-65.9^\circ$. What went wrong?
> > [!success]- Answer
> > The calculator returns the principal value in Quadrant IV ($-65.9^\circ$), whereas negative $F_{Rx}$ and positive $F_{Ry}$ lie in Quadrant II. Sketching the components shows the true angle from $+x$ is $180^\circ - 65.9^\circ = 114.1^\circ$.

> [!question]- 3. A 3D force vector has $\alpha = 60^\circ$ and $\beta = 45^\circ$. Can this vector exist? What if $\alpha = 40^\circ$ and $\beta = 40^\circ$?
> > [!success]- Answer
> > For $\alpha = 60^\circ, \beta = 45^\circ$: $\cos^2 60^\circ + \cos^2 45^\circ = 0.25 + 0.50 = 0.75 \le 1$, so $\cos\gamma = \pm\sqrt{0.25} = \pm 0.5$ ($\gamma = 60^\circ$ or $120^\circ$), which is valid. For $\alpha = 40^\circ, \beta = 40^\circ$: $\cos^2 40^\circ + \cos^2 40^\circ \approx 1.174 > 1$, so no such vector exists.

> [!question]- 4. What happens if you reverse the subtraction order in a position vector and compute $\mathbf{r}_A - \mathbf{r}_B$ instead of $\mathbf{r}_B - \mathbf{r}_A$ when finding a cable force at $A$?
> > [!success]- Answer
> > You reverse the unit vector $\mathbf{u}$, turning a tensile pulling force (directed from $A$ toward $B$) into a compressive pushing force (from $B$ toward $A$). In an equilibrium system this flips every sign in that cable's column and produces a negative tension scalar.

> [!question]- 5. A spring of stiffness $k = 400\text{ N/m}$ and unstretched length $0.5\text{ m}$ is measured in equilibrium at $0.8\text{ m}$ long. Which length goes into $F = ks$?
> > [!success]- Answer
> > Only the deformation $s = l - l_0 = 0.8\text{ m} - 0.5\text{ m} = 0.3\text{ m}$ enters $F = ks$, so $F = 120\text{ N}$. Substituting the total stretched length $0.8\text{ m}$ is a frequent exam mistake.

> [!question]- 6. A single continuous rope passes over a smooth pulley attached to a $500\text{ N}$ weight. Why can you write $T_{\text{left}} = T_{\text{right}} = T$ even if the two rope branches leave at different angles?
> > [!success]- Answer
> > Because the pulley is frictionless, it exerts no tangential force on the rope; equilibrium of the rope segment around the pulley rim requires equal tension $T$ throughout the continuous cord.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: 2D Resultant of Multiple Concurrent Forces
- **Spot it:** Multiple forces given with magnitudes and angles (from $+x$, from $+y$, bearings, or slope triangles); asks for resultant magnitude $R$ and/or direction $\theta$.
- **3-Minute Steps:**
  1. Convert every angle to components relative to $+x$ (right $+$) and $+y$ (up $+$); watch angles given from the vertical or North/South.
  2. Sum in calculator memory: $R_x = \sum F_x$ and $R_y = \sum F_y$.
  3. Compute $R = \sqrt{R_x^2 + R_y^2}$ and $\theta_{\text{ref}} = \tan^{-1}(|R_y/R_x|)$, then assign quadrant from the signs of $(R_x, R_y)$.
- **Traps & conventions:** Using $\cos$ for $x$ when the angle is measured from the $y$-axis (vertical); blindly trusting a Quadrant IV/I calculator `atan` output for QII or QIII.
- **Sanity check:** $R$ cannot exceed the arithmetic sum $\sum F_i$; if forces roughly oppose, $R$ is smaller than the sum of magnitudes.

### Pattern 2: 3D Vector Operations (Dot Product, Angle, Triple Product, Resultant)
- **Spot it:** Vectors written in $\mathbf{i}, \mathbf{j}, \mathbf{k}$ or given as 3D points $A(x_1,y_1,z_1)$ and $B(x_2,y_2,z_2)$; asks for angle, orthogonality, projection, or resultant.
- **3-Minute Steps:**
  1. Build position vector head-minus-tail ($\mathbf{r}_{AB} = B - A$) if points are given; scale to force via $\mathbf{F} = F(\mathbf{r}/r)$.
  2. For angle or orthogonality: compute $\mathbf{A}\cdot\mathbf{B} = A_x B_x + A_y B_y + A_z B_z$; if $0$, orthogonal; else $\theta = \cos^{-1}(\mathbf{A}\cdot\mathbf{B}/(AB))$.
  3. For projection onto line $a$: compute $F_a = \mathbf{F}\cdot\mathbf{u}_a$ and $F_\perp = \sqrt{F^2 - F_a^2}$.
- **Traps & conventions:** Tail-minus-head sign flip on $\mathbf{r}_{AB}$; forgetting to normalize $\mathbf{u}_a$ to unit length before dotting for a projection.
- **Sanity check:** $|\cos\theta| \le 1$; $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$; $|F_a| \le F$.

### Pattern 3: 2D Concurrent Equilibrium (Cables, Booms, Springs, Smooth Cylinders)
- **Spot it:** Weight $W$ (or mass $m$) hung from two cables, seated against smooth inclines or walls, or attached to a spring with stiffness $k$.
- **3-Minute Steps:**
  1. Convert mass to weight ($W = mg = 9.81m$ in SI) if mass is given in $\text{kg}$; keep `kgf` if all forces and options are in `kg`.
  2. Isolate the knot, ring, or cylinder center; draw all tensions pulling away and smooth normals pushing toward the body.
  3. Apply $\sum F_x = 0$ and $\sum F_y = 0$ (or Lami's sine rule for 3 forces); if a spring is present, use $s = F/k$ and $l = l_0 + s$.
- **Traps & conventions:** Using total spring length $l$ in $F = ks$; assigning compressive force to a cable; confusing $30^\circ$ wall inclination with the normal direction ($60^\circ$ wall $\implies$ normal is $30^\circ$ from horizontal).
- **Sanity check:** Every cable tension must come out positive; for a symmetric two-cable hanger with sag $d$, $T > W/2$.

### Pattern 4: 3D Particle Equilibrium
- **Spot it:** A crate or weight suspended by 3 cables/springs in 3D space with coordinates or direction angles $(\alpha, \beta, \gamma)$.
- **3-Minute Steps:**
  1. Convert each cable into $\mathbf{F}_i = F_i \mathbf{u}_i$ (unit vector from $\mathbf{r}/r$ or $\cos\alpha\,\mathbf{i} + \cos\beta\,\mathbf{j} + \cos\gamma\,\mathbf{k}$).
  2. Write $\sum F_x = 0$, $\sum F_y = 0$, $\sum F_z = 0$.
  3. Solve the simplest axis first (often $\sum F_y = 0$ or $\sum F_z = 0$ gives a direct ratio or symmetry $F_1 = F_2$), then back-substitute.
- **Traps & conventions:** Mixing up transverse/azimuth angles with coordinate direction angles $(\alpha, \beta, \gamma)$; dropping a negative sign on $z$-components when $\mathbf{W} = -W\mathbf{k}$.
- **Sanity check:** Sum of vertical components $\sum F_{i,z}$ must equal $W$; all cable tensions must be positive.

---

## Appendix A. Formula sheet

| Concept / Group | Formula | Symbols & Units |
|---|---|---|
| Weight & Newton's 2nd Law | $\mathbf{F} = m\mathbf{a}$, $W = mg$ | $m$ ($\text{kg}$ or $\text{slug}$), $g = 9.81\text{ m/s}^2 = 32.2\text{ ft/s}^2$, $W$ ($\text{N}$ or $\text{lbf}$) |
| Oblique Force Triangle | $R = \sqrt{A^2 + B^2 - 2AB\cos c}$, $\dfrac{A}{\sin a} = \dfrac{B}{\sin b} = \dfrac{C}{\sin c}$ | $A, B, C$ force magnitudes ($\text{N}$ or $\text{lbf}$); $a, b, c$ opposite interior angles ($^\circ$) |
| 2D Coplanar Resultant | $F_{Rx} = \sum F_x$, $F_{Ry} = \sum F_y$, $F_R = \sqrt{F_{Rx}^2 + F_{Ry}^2}$ | $F_{Rx}, F_{Ry}$ scalar components; $\theta_{\text{ref}} = \tan^{-1}\|F_{Ry}/F_{Rx}\|$ |
| Slope-Triangle Components | $F_x = \pm F(a/c)$, $F_y = \pm F(b/c)$ | $a$ horizontal leg, $b$ vertical leg, $c = \sqrt{a^2 + b^2}$ |
| 3D Cartesian Magnitude | $\mathbf{A} = A_x\mathbf{i} + A_y\mathbf{j} + A_z\mathbf{k}$, $A = \sqrt{A_x^2 + A_y^2 + A_z^2}$ | $\mathbf{i}, \mathbf{j}, \mathbf{k}$ dimensionless unit basis vectors |
| Direction Cosines & Unit Vector | $\mathbf{u}_A = \dfrac{\mathbf{A}}{A} = \cos\alpha\,\mathbf{i} + \cos\beta\,\mathbf{j} + \cos\gamma\,\mathbf{k}$, $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$ | $\alpha, \beta, \gamma \in [0^\circ, 180^\circ]$ from $+x, +y, +z$ |
| Position Vector & Force Along Line | $\mathbf{r}_{AB} = (x_B - x_A)\mathbf{i} + (y_B - y_A)\mathbf{j} + (z_B - z_A)\mathbf{k}$, $\mathbf{F} = F\dfrac{\mathbf{r}_{AB}}{r_{AB}}$ | $\mathbf{r}_{AB}$ ($\text{m}$ or $\text{ft}$), $\mathbf{F}$ ($\text{N}$ or $\text{lbf}$) |
| Dot Product & Angle | $\mathbf{A}\cdot\mathbf{B} = A_x B_x + A_y B_y + A_z B_z = AB\cos\theta$ | Orthogonal test: $\mathbf{A}\cdot\mathbf{B} = 0$ |
| Vector Projection onto Line $a$–$a$ | $A_a = \mathbf{A}\cdot\mathbf{u}_a$, $\mathbf{A}_a = A_a\mathbf{u}_a$, $A_\perp = \sqrt{A^2 - A_a^2}$ | $\mathbf{u}_a$ unit vector along line $a$–$a$ |
| Elastic Spring Force | $F = ks$, $s = l - l_0$ | $k$ stiffness ($\text{N/m}$ or $\text{lb/ft}$), $l_0$ unstretched length ($\text{m}$ or $\text{ft}$) |
| Particle Equilibrium (2D / 3D) | $\sum F_x = 0$, $\sum F_y = 0$ (2D); add $\sum F_z = 0$ (3D) | Max 2 scalar unknowns (2D); max 3 scalar unknowns (3D) |
| Lami's Theorem (3 coplanar forces) | $\dfrac{F_1}{\sin\alpha} = \dfrac{F_2}{\sin\beta} = \dfrac{F_3}{\sin\gamma}$ | $\alpha, \beta, \gamma$ angles opposite $F_1, F_2, F_3$ |

---

## Appendix B. Board traps

1. **Mass (`kg`) vs. force (`kgf`) in local problems:** Foreign textbooks keep `kg` strictly for mass ($W = 9.81m\text{ N}$), whereas Philippine board reviewers often state loads and tensions in `kg` (meaning `kgf`). Check the options first: if options are in `kg`, do not multiply by $9.81$; if options are in `N` or `kN`, multiply mass in `kg` by $9.81\text{ m/s}^2$.
2. **`slug` vs. `lbm` ($g_c$) in U.S. Customary units:** In Hibbeler (FPS), mass is in `slug` ($m = W/32.2$). In English Engineering thermodynamics/board problems, mass is in `lbm` ($W = mg/g_c$), where $1\text{ slug} = 32.174\text{ lbm}$.
3. **Angle measured from the vertical or from North:** When a problem says "$15^\circ$ with the vertical" *(Day 19 Lec #6)* or "$35^\circ$ East of North" *(Day 19 TH #19)*, the $x$-component uses **sine** and the $y$-component uses **cosine**, opposite to standard $+x$ angles.
4. **Quadrant trap on $\tan^{-1}(F_{Ry}/F_{Rx})$:** Calculators return angles only in $(-90^\circ, +90^\circ)$. Always draw $(F_{Rx}, F_{Ry})$ before reporting a directional angle in QII or QIII.
5. **Sign inside the Law of Cosines:** For a head-to-tail triangle with interior angle $\psi$ opposite $F_R$, use $F_R = \sqrt{F_1^2 + F_2^2 - 2F_1 F_2 \cos\psi}$. If using the tail-to-tail angle $\theta_{\text{tail}} = 180^\circ - \psi$ between vectors instead, the sign flips to $+2F_1 F_2\cos\theta_{\text{tail}}$. Mixing the two flips the sign error into the magnitude.
6. **Orthogonal projection vs. parallelogram component:** Dot product $\mathbf{F}\cdot\mathbf{u}_a$ gives the perpendicular shadow onto axis $a$, which matches the parallelogram component along $a$ only when the two axes meet at $90^\circ$.
7. **Spring stretch $s$ vs. total length $l$:** Hooke's law $F = ks$ uses only the deformation $s = l - l_0$, never the total length $l$.
8. **Transverse/azimuth angles vs. direction cosines $(\alpha, \beta, \gamma)$:** Angles given to an inclined plane and its projection (e.g., $60^\circ$ and $45^\circ$ in Hibbeler Ex. 2.8) are **not** coordinate direction angles and cannot be plugged straight into $\cos\alpha\,\mathbf{i} + \cos\beta\,\mathbf{j} + \cos\gamma\,\mathbf{k}$.
9. **Position vector sign flip:** $\mathbf{r}_{AB} = \mathbf{r}_B - \mathbf{r}_A$ (head minus tail), never $\mathbf{r}_A - \mathbf{r}_B$.
10. **Smooth inclined wall normal angle:** A wall inclined at $60^\circ$ to the horizontal exerts a normal reaction perpendicular to the wall, which sits at $90^\circ - 60^\circ = 30^\circ$ above the horizontal *(Day 19 Lec #11)*.
11. **Text vs. figure load mismatch:** On printed handouts, always compare the diagram against the stem; Day 19 Lec #8 prints `100 kN` in the stem while labeling the weight `1000 kN` in the figure, and the options match `1000 kN`.
12. **Prefix exponents in area and volume:** $(1\text{ ft}/0.3048\text{ m})^3$ cubes the conversion factor ($35.315$), and $\text{mm}^2 = 10^{-6}\text{ m}^2$, not $10^{-3}\text{ m}^2$.

---

## Appendix C. Source index

### Hibbeler, *Engineering Mechanics: Statics* (14th ed.), Chapters 1–3

| Book Pages (PDF pp.) | Section / Example | Pack Section |
|---|---|---|
| pp. 3–7 (PDF 28–32) | §§1.1–1.2 Mechanics, idealizations, Newton's laws | Section 1 |
| pp. 7–14 (PDF 32–39) | §§1.3–1.6 Units, prefixes, rounding, Ex. 1.1–1.2 | Section 1, Worked Ex. 1 |
| pp. 17–26 (PDF 42–51) | §§2.1–2.3 Vectors, parallelogram law, Ex. 2.1–2.4 | Section 2.1, Worked Ex. 3–4 |
| pp. 33–39 (PDF 58–64) | §2.4 Coplanar rectangular components, Ex. 2.6 | Section 2.2, Worked Ex. 5 |
| pp. 45–50 (PDF 70–75) | §§2.5–2.6 3D Cartesian vectors, direction cosines, Ex. 2.8 | Section 3, Worked Ex. 8 |
| pp. 57–63 (PDF 82–88) | §§2.7–2.8 Position vectors, force along a line, Ex. 2.12 | Section 3.1, Worked Ex. 9 |
| pp. 69–75 (PDF 94–100) | §2.9 Dot product, angle, projections, Ex. 2.14–2.16 | Section 3.2, Worked Ex. 10 |
| pp. 87–95 (PDF 112–120) | §§3.1–3.3 Particle FBD, springs, cables, 2D eq., Ex. 3.2–3.4 | Section 4, Worked Ex. 12–13 |
| pp. 107–110 (PDF 132–135) | §3.4 3D particle equilibrium, Ex. 3.5, 3.7, 3.8 | Section 5, Worked Ex. 16–18 |

### Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13

| Book Pages | Content | Pack Section |
|---|---|---|
| pp. 337–338 | Branches of mechanics, scalars, vectors, dot/cross product, 3D basis | Sections 1, 2, 3 |
| pp. 340–343 | Graphical addition, analytical component sum, quadrant rule, static force systems, 3D direction cosines, equilibrium conditions | Sections 2.2, 3, 4, 5 |

### Day 19 Mechanics 1 (Statics) Lecture & Take-Home Problems (In Scope)

| Problem | Topic | Pack Location |
|---|---|---|
| Lec #1–4 | 3D orthogonality, direction angle, angle between radius vectors, scalar triple product | Section 3.2, Worked Ex. 11 |
| Lec #6–7 | 2D two-force resultant (angle from vertical) and 5-force concurrent resultant | Section 2.2, Worked Ex. 5–6 |
| Lec #8–9 | Boom with horizontal cable and sagging midpoint rope | Section 4.1, Worked Ex. 14 |
| Lec #10 | $500\text{ kN}$ block on $25^\circ$ ramp | Section 1.2, Worked Ex. 2 |
| Lec #11 | Two identical $100\text{ kN}$ smooth spheres in $30^\circ$/$60^\circ$ channel | Section 4.1, Worked Ex. 15 |
| TH #10–12 | Four coplanar forces, $500\text{ kN}$ ramp force, 3D Cartesian sum | Sections 1.2, 2.2, 3.2 (Worked Ex. 2, 7, 11) |
| TH #18–20 | Two-force resultant ($200\text{ N}, 400\text{ N}$), boat bearing component, 3D resultant magnitude | Sections 2.2, 3.2 (Worked Ex. 5, 7, 11) |

*(Day 19 Lec #5 and #12–24, and TH #1–9, #13–17, #21–64 cover moments, couples, rigid-body supports, beams, friction, cables, and dynamics/fluid topics outside Pack 1.)*

[^kgf-board]: Philippine board-review problems routinely omit the subscript `f` on `kgf` and write forces in `kg` (e.g., "a 500-kg block... find the horizontal force P in kg"). By the Authority & Conflict-Flagging Rule, treat `kg` as `kgf` ($1\text{ kgf} = 9.81\text{ N}$) whenever the problem and its answer choices express forces in `kg`, while keeping SI mass (`kg`) vs. force (`N`) distinct in textbook problems.
[^hib-1-2]: Hibbeler's printed solution *(Hibbeler p. 13)* prints $300 \times 4.448 = 1334.5\text{ N}\cdot\text{s}$ from unrounded $4.44822\text{ N/lb}$; using Table 1–2's rounded $4.448$ gives $1334.4\text{ N}\cdot\text{s}$. Both round to $1.33\text{ kN}\cdot\text{s}$ at three significant figures.
[^boat-velocity]: Day 19 TH #19 asks *"What is its velocity with respect to the shore if it heads 35° East of North?"* without specifying a river current or stating *"eastward component."* Option D ($4.6\text{ mph}$) matches the eastward scalar component $v_x = 8\sin 35^\circ = 4.59\text{ mph}$.
[^lec3-round]: Exact evaluation gives $\cos^{-1}(8/\sqrt{294}) = 62.188^\circ \approx 62.2^\circ$, whereas Day 19 Lec #3 Option A (and TH #44 Option A) prints `62.1 deg` due to intermediate rounding ($\sqrt{14} \approx 3.74, \sqrt{21} \approx 4.58 \implies \cos^{-1}(8/17.13) = 62.16^\circ$).
[^boom-load]: Day 19 Lec #8 prints `100 kN` in the problem text, whereas the accompanying diagram on the same page labels the suspended block `1000 kN`. Solving with $1000\text{ kN}$ gives $T_{AB} = 1000/\tan 60^\circ = 577.4\text{ kN} \approx 580\text{ kN}$ (Option C), whereas $100\text{ kN}$ would give $57.7\text{ kN}$ (not among the options).
