---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic: ["SI & English units", "Conversions"]
concepts: ["Vectors", "Kinematics", "Projectile motion", "Relative velocity"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Sciences Formulas, Ch. 13 (pp. 337-343, 356-364)"
  - "Lesson 14 Physics Reviewer Deck (slides 9, 60-67, 138-146)"
  - "Lesson 13 Mechanics & Strength of Materials Deck (slide 9)"
tags:
  - Physics-for-Engineers-1
  - Vectors
  - Kinematics
  - Projectile-motion
  - Relative-velocity
---

# Vectors and Kinematics

> [!abstract] Overview
> - **Section 1** defines scalar and vector quantities, graphical addition and subtraction, 2D/3D rectangular components, unit vectors, dot products, cross products, and scalar triple products.
> - **Section 2** builds 1D rectilinear kinematics from calculus ($v = dx/dt$, $a = dv/dt = v\,dv/dx$), graphical slope and area rules, constant-acceleration formulas, multi-stage motion, and vertical free fall.
> - **Section 3** extends motion to 2D and 3D position vectors and analyzes projectile trajectories on level ground, from elevated cliffs, and on inclined planes ($\beta$).
> - **Section 4** treats curvilinear and circular motion in normal-tangential coordinates ($a_t = dv/dt = r\alpha$, $a_n = v^2/\rho = r\omega^2$) alongside constant angular acceleration.
> - **Section 5** develops relative velocity in 1D pursuit problems and 2D river-crossing and aircraft wind-triangle problems.
> - **Section 6 & Guides** provide seven self-checks, a 3-minute board solving guide, a grouped formula sheet (Appendix A), board traps (Appendix B), and a source index (Appendix C).

**Sources.** Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13 (pp. 337–343, 356–364), cited as *(Capote & Mandawe p. NN)*; Lesson 14 Physics reviewer deck (slides 9, 60–67, 138–146), cited as *(Lesson 14, slide NN)*; Lesson 13 Mechanics & Strength of Materials deck (slide 9), cited as *(Lesson 13, slide 9)*.

**How to read this pack.** Sections 1 and 2 establish the vector algebra and calculus notation used in every later topic. Sections 3 through 5 apply that toolkit to projectiles, curved paths, and moving reference frames. Work through the nine examples with a calculator in degree and radian modes as noted, then test yourself on Section 6 before drilling the patterns in the Board-Exam Solving Guide.

**Assumed background.** SI and English unit conversions, dimensional homogeneity, and standard gravitational acceleration $g = 9.81\text{ m/s}^2 = 32.2\text{ ft/s}^2$ from [[M2B.1 Units, Dimensions, Conversions, and Measurement]] under [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Physics for Engineers/M2B.0 Course Overview|Physics for Engineers 1]], plus basic derivatives and definite integrals from Calculus 1.

---

## 1. Scalars and vector algebra

Mechanics is divided into **statics** (bodies at rest or in equilibrium) and **dynamics** (bodies in motion under forces), where dynamics splits into **kinematics** (geometry of motion without reference to the forces that cause it) and **kinetics** (motion related to forces) *(Capote & Mandawe p. 337)*. Kinematics depends on distinguishing quantities described by size alone from quantities that also carry direction in space.

> [!info] Scalar quantity
> **A scalar quantity** has magnitude only and obeys ordinary arithmetic addition.
>
> Scalars have no spatial orientation; two scalars with the same unit add algebraically.
>
> Examples: speed, distance, mass, volume, time, energy, temperature, electric current.
>
> *(Capote & Mandawe p. 337; Lesson 14, slides 60–61, 64)*

> [!info] Vector quantity
> **A vector quantity** is a physical quantity that has magnitude, direction, and sense (sign along a line of action), and obeys vector addition.
>
> Graphically, a vector is drawn as a directed line segment whose length represents magnitude to scale and whose arrowhead gives its sense along the line of direction.
>
> Notation: boldface $\mathbf{A}$ (or arrow $\vec{A}$) for the vector; $A$ or $|\mathbf{A}|$ for its scalar magnitude.
>
> Examples: displacement, velocity, acceleration, force, momentum, torque, electric field intensity.
>
> *(Capote & Mandawe pp. 337–338; Lesson 14, slides 61–62)*

> [!tip] Quick fact
> Every vector has magnitude, direction, and sense; every scalar has magnitude only, never direction *(Lesson 14, slides 62, 64)*. Mass is a scalar (measure of inertia), whereas weight is a gravitational force vector.

| Quantity | Type | SI Unit | Common Board Trap |
|---|---|---|---|
| Distance vs. Displacement | Scalar / Vector | $\text{m}$ | Equal only if motion never reverses |
| Speed vs. Velocity | Scalar / Vector | $\text{m/s}$ | Speed is $\|\mathbf{v}\|$, always $\ge 0$ |
| Acceleration ($\mathbf{a}$) | Vector | $\text{m/s}^2$ | Nonzero when direction changes at constant speed |
| Mass ($m$) vs. Weight ($\mathbf{W}$) | Scalar / Vector | $\text{kg}$ / $\text{N}$ | Mass is invariant; weight depends on $g$ |
| Torque / Moment ($\mathbf{M}$) | Vector | $\text{N}\cdot\text{m}$ | Directed along axis by right-hand rule |
| Energy / Work | Scalar | $\text{J}$ | Computed from dot product $\mathbf{F}\cdot d\mathbf{r}$ |

### 1.1 Graphical addition and subtraction

Vector addition is **commutative** and **associative**: $\mathbf{A} + \mathbf{B} = \mathbf{B} + \mathbf{A}$ and $(\mathbf{A} + \mathbf{B}) + \mathbf{C} = \mathbf{A} + (\mathbf{B} + \mathbf{C})$ *(Capote & Mandawe p. 338)*. Graphically, two vectors add by the **parallelogram law** (placing tails together and taking the diagonal) or by the **head-to-tail (polygon) method** (placing the tail of $\mathbf{B}$ at the head of $\mathbf{A}$ and drawing the resultant $\mathbf{R}$ from the tail of $\mathbf{A}$ to the head of $\mathbf{B}$). For three or more vectors, the polygon method extends directly in sequence.

Vector subtraction is **non-commutative**: reversing the order flips the sign of the difference vector:

$$\mathbf{A} - \mathbf{B} = \mathbf{A} + (-\mathbf{B}) = -(\mathbf{B} - \mathbf{A})$$

where $-\mathbf{B}$ has the same magnitude as $\mathbf{B}$ but opposite sense *(Lesson 14, slide 65)*[^capote-sub]. For two vectors of magnitudes $A$ and $B$ separated by angle $\theta$ when placed tail-to-tail, the law of cosines gives the magnitudes of their sum and difference directly:

$$|\mathbf{A} + \mathbf{B}| = \sqrt{A^2 + B^2 + 2AB\cos\theta}, \qquad |\mathbf{A} - \mathbf{B}| = \sqrt{A^2 + B^2 - 2AB\cos\theta}$$

Notice the sign inside the radical: adding tail-to-tail vectors uses $+2AB\cos\theta$ (because the interior triangle angle in the head-to-tail diagram is $180^\circ - \theta$), while subtracting uses $-2AB\cos\theta$ (directly the triangle with included angle $\theta$).

### 1.2 Rectangular components and unit vectors

To add several vectors accurately without scale drawings, resolve each vector along perpendicular coordinate axes $x$, $y$, and $z$ using orthogonal **unit vectors** $\hat{\mathbf{i}}$, $\hat{\mathbf{j}}$, and $\hat{\mathbf{k}}$ pointing in the $+x$, $+y$, and $+z$ directions *(Capote & Mandawe p. 338)*:

$$\mathbf{A} = A_x\hat{\mathbf{i}} + A_y\hat{\mathbf{j}} + A_z\hat{\mathbf{k}}$$

Every 3D vector carries the basis triad $(\hat{\mathbf{i}}, \hat{\mathbf{j}}, \hat{\mathbf{k}})$[^capote-kvec]. Its magnitude and **unit vector** $\hat{\mathbf{u}}_A$ (dimensionless vector of length $1$ pointing in the direction of $\mathbf{A}$) are:

$$A = |\mathbf{A}| = \sqrt{A_x^2 + A_y^2 + A_z^2}, \qquad \hat{\mathbf{u}}_A = \frac{\mathbf{A}}{|\mathbf{A}|} = \frac{A_x}{A}\hat{\mathbf{i}} + \frac{A_y}{A}\hat{\mathbf{j}} + \frac{A_z}{A}\hat{\mathbf{k}}$$

The components of $\hat{\mathbf{u}}_A$ are the **direction cosines** with the positive coordinate axes ($\alpha$ from $+x$, $\beta$ from $+y$, $\gamma$ from $+z$):

$$\cos\alpha = \frac{A_x}{A}, \qquad \cos\beta = \frac{A_y}{A}, \qquad \cos\gamma = \frac{A_z}{A}, \qquad \cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$$

*(Capote & Mandawe p. 343)*

In 2D, signed rectangular components sum cleanly axis by axis:

$$R_x = \sum A_{ix}, \qquad R_y = \sum A_{iy}, \qquad R = \sqrt{R_x^2 + R_y^2}, \qquad \theta_R = \operatorname{atan2}(R_y, R_x)$$

When a vector lies in Quadrant II, III, or IV, check the signs of $R_x$ and $R_y$ before assigning $\theta_R$ because $\tan^{-1}(R_y/R_x)$ returns values only in $(-90^\circ, +90^\circ)$[^capote-fy][^capote-tan].

![[phys1-2-01-vector-components-3d-addition.png|580]]
*Two-dimensional analytical component addition (a) and three-dimensional vector decomposition along unit vectors $\hat{\mathbf{i}}, \hat{\mathbf{j}}, \hat{\mathbf{k}}$ (b). Adapted from Capote & Mandawe pp. 338, 340 with corrected component labels.*

### 1.3 Dot and cross products

> [!info] Dot product (scalar product)
> **The dot product** of two vectors $\mathbf{A}$ and $\mathbf{B}$ separated by angle $\theta \in [0, \pi]$ is a scalar equal to the product of their magnitudes and the cosine of the angle between them.
>
> $$\mathbf{A} \cdot \mathbf{B} = AB\cos\theta = A_x B_x + A_y B_y + A_z B_z$$
>
> *(Capote & Mandawe p. 338; Lesson 14, slide 63)*

The dot product is **commutative** ($\mathbf{A}\cdot\mathbf{B} = \mathbf{B}\cdot\mathbf{A}$) and **distributive**. For the basis vectors, $\hat{\mathbf{i}}\cdot\hat{\mathbf{i}} = \hat{\mathbf{j}}\cdot\hat{\mathbf{j}} = \hat{\mathbf{k}}\cdot\hat{\mathbf{k}} = 1$, and all mixed pairs equal zero. Two immediate uses appear on board exams:

1. **Angle between two vectors:** $\cos\theta = \dfrac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{A}||\mathbf{B}|}$. If $\mathbf{A}\cdot\mathbf{B} = 0$ (for nonzero vectors), $\mathbf{A} \perp \mathbf{B}$; if $\mathbf{A}\cdot\mathbf{B} < 0$, the angle is obtuse ($\theta > 90^\circ$).
2. **Scalar and vector projection of $\mathbf{A}$ onto $\mathbf{B}$:**

$$\operatorname{comp}_{\mathbf{B}}\mathbf{A} = \mathbf{A}\cdot\hat{\mathbf{u}}_B = \frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{B}|}, \qquad \operatorname{proj}_{\mathbf{B}}\mathbf{A} = \left(\frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{B}|^2}\right)\mathbf{B}$$

> [!info] Cross product (vector product)
> **The cross product** $\mathbf{A} \times \mathbf{B}$ is a vector perpendicular to the plane containing $\mathbf{A}$ and $\mathbf{B}$, with magnitude equal to the area of the parallelogram they span and direction given by the right-hand rule.
>
> $$\mathbf{A} \times \mathbf{B} = (AB\sin\theta)\,\hat{\mathbf{a}}_n = \begin{vmatrix} \hat{\mathbf{i}} & \hat{\mathbf{j}} & \hat{\mathbf{k}} \\ A_x & A_y & A_z \\ B_x & B_y & B_z \end{vmatrix} = (A_y B_z - A_z B_y)\hat{\mathbf{i}} - (A_x B_z - A_z B_x)\hat{\mathbf{j}} + (A_x B_y - A_y B_x)\hat{\mathbf{k}}$$
>
> *(Capote & Mandawe p. 338)*

Unlike the dot product, the cross product is **anti-commutative**: $\mathbf{B} \times \mathbf{A} = -(\mathbf{A} \times \mathbf{B})$. For a right-handed coordinate triad, $\hat{\mathbf{i}} \times \hat{\mathbf{j}} = \hat{\mathbf{k}}$, $\hat{\mathbf{j}} \times \hat{\mathbf{k}} = \hat{\mathbf{i}}$, $\hat{\mathbf{k}} \times \hat{\mathbf{i}} = \hat{\mathbf{j}}$, and any self-cross product vanishes ($\mathbf{A} \times \mathbf{A} = \mathbf{0}$). Two vectors are parallel (or collinear) if and only if $\mathbf{A} \times \mathbf{B} = \mathbf{0}$.

Combining one cross product with one dot product gives the **scalar triple product** $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C}$, equal to the $3\times 3$ determinant of the components of $\mathbf{A}$, $\mathbf{B}$, and $\mathbf{C}$. Its absolute value equals the volume of the parallelepiped formed by the three vectors; if $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C} = 0$, the three vectors are coplanar.

> [!tip] Quick fact
> Dot product yields a scalar ($\mathbf{A}\cdot\mathbf{B} = AB\cos\theta$); cross product yields a vector perpendicular to both factors ($|\mathbf{A}\times\mathbf{B}| = AB\sin\theta$); scalar triple product yields a scalar whose magnitude is the parallelepiped volume.

> [!example] Worked Example 1. Coplanar Vector Addition and Subtraction
> Three displacement vectors in the $xy$-plane are shown in Figure 1a: $\mathbf{A}$ has magnitude $40.0\text{ m}$ at $\alpha = 35^\circ$ above the $+x$-axis; $\mathbf{B}$ has magnitude $55.0\text{ m}$ at $\beta = 50^\circ$ above the $-x$-axis (Quadrant II); $\mathbf{C}$ has magnitude $30.0\text{ m}$ at $\phi = 25^\circ$ east of the $-y$-axis (Quadrant IV). Find (a) the resultant $\mathbf{R} = \mathbf{A} + \mathbf{B} + \mathbf{C}$ (magnitude and counterclockwise angle from $+x$), and (b) the difference $\mathbf{D} = \mathbf{A} - \mathbf{B}$. *(Model geometry from Capote & Mandawe p. 340)*
>
> **Basis:** Standard Cartesian axes ($+x$ right, $+y$ up); angles measured from the indicated reference axes.
>
> **Step 1. Resolve each vector into signed $(x, y)$ components.**
> $$A_x = A\cos 35^\circ = (40.0\text{ m})(0.81915) = +32.766\text{ m}$$
> $$A_y = A\sin 35^\circ = (40.0\text{ m})(0.57358) = +22.943\text{ m}$$
> $$B_x = -B\cos 50^\circ = -(55.0\text{ m})(0.64279) = -35.353\text{ m}$$
> $$B_y = +B\sin 50^\circ = +(55.0\text{ m})(0.76604) = +42.132\text{ m}$$
> $$C_x = +C\sin 25^\circ = +(30.0\text{ m})(0.42262) = +12.679\text{ m}$$
> $$C_y = -C\cos 25^\circ = -(30.0\text{ m})(0.90631) = -27.189\text{ m}$$
>
> **Step 2. Sum components for $\mathbf{R} = \mathbf{A} + \mathbf{B} + \mathbf{C}$.**
> $$R_x = 32.766 - 35.353 + 12.679 = +10.091\text{ m}$$
> $$R_y = 22.943 + 42.132 - 27.189 = +37.886\text{ m}$$
> $$R = \sqrt{(10.091\text{ m})^2 + (37.886\text{ m})^2} = 39.21\text{ m}$$
> $$\theta_R = \tan^{-1}\left(\frac{37.886}{10.091}\right) = 75.09^\circ \quad (\text{Quadrant I, since } R_x > 0,\ R_y > 0)$$
>
> **Step 3. Subtract components for $\mathbf{D} = \mathbf{A} - \mathbf{B}$.**
> $$D_x = A_x - B_x = 32.766 - (-35.353) = +68.119\text{ m}$$
> $$D_y = A_y - B_y = 22.943 - 42.132 = -19.189\text{ m}$$
> $$D = \sqrt{(68.119\text{ m})^2 + (-19.189\text{ m})^2} = 70.77\text{ m}$$
> $$\theta_D = \tan^{-1}\left(\frac{-19.189}{68.119}\right) = -15.73^\circ \quad (\text{or } 344.27^\circ\text{ CCW from }+x\text{, Quadrant IV})$$
>
> > [!success] Answer
> > (a) $\mathbf{R} = 39.21\text{ m}$ at $75.09^\circ$ counterclockwise from $+x$. (b) $\mathbf{D} = 70.77\text{ m}$ at $-15.73^\circ$ (or $15.73^\circ$ below $+x$).

> [!example] Worked Example 2. 3D Unit Vector, Angle, Projection, Cross Product, and Scalar Triple Product
> Given $\mathbf{A} = 2\hat{\mathbf{i}} + 4\hat{\mathbf{j}} + 8\hat{\mathbf{k}}$, $\mathbf{B} = -2\hat{\mathbf{i}} + \hat{\mathbf{j}} - 4\hat{\mathbf{k}}$, and $\mathbf{C} = 3\hat{\mathbf{i}} - \hat{\mathbf{j}} + 2\hat{\mathbf{k}}$ (dimensionless position coordinates in meters), find (a) the unit vector $\hat{\mathbf{u}}_A$, (b) the angle $\theta$ between $\mathbf{A}$ and $\mathbf{B}$ and the scalar projection of $\mathbf{A}$ onto $\mathbf{B}$, (c) $\mathbf{A} \times \mathbf{B}$, and (d) $(\mathbf{A} \times \mathbf{B}) \cdot \mathbf{C}$.
>
> **Basis:** Right-handed Cartesian triad $(\hat{\mathbf{i}}, \hat{\mathbf{j}}, \hat{\mathbf{k}})$.
>
> **Step 1. Compute magnitudes and $\hat{\mathbf{u}}_A$.**
> $$|\mathbf{A}| = \sqrt{2^2 + 4^2 + 8^2} = \sqrt{84} = 9.1652\text{ m}$$
> $$|\mathbf{B}| = \sqrt{(-2)^2 + 1^2 + (-4)^2} = \sqrt{21} = 4.5826\text{ m}$$
> $$\hat{\mathbf{u}}_A = \frac{2\hat{\mathbf{i}} + 4\hat{\mathbf{j}} + 8\hat{\mathbf{k}}}{\sqrt{84}} = 0.2182\hat{\mathbf{i}} + 0.4364\hat{\mathbf{j}} + 0.8729\hat{\mathbf{k}}$$
>
> **Step 2. Compute dot product, angle, and scalar projection.**
> $$\mathbf{A}\cdot\mathbf{B} = (2)(-2) + (4)(1) + (8)(-4) = -4 + 4 - 32 = -32\text{ m}^2$$
> $$\cos\theta = \frac{-32}{\sqrt{84}\sqrt{21}} = \frac{-32}{42} = -0.7619 \implies \theta = \cos^{-1}(-0.7619) = 139.63^\circ$$
> $$\operatorname{comp}_{\mathbf{B}}\mathbf{A} = \frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{B}|} = \frac{-32}{\sqrt{21}} = -6.983\text{ m}$$
>
> **Step 3. Expand the cross product $\mathbf{A} \times \mathbf{B}$.**
> $$\mathbf{A} \times \mathbf{B} = \begin{vmatrix} \hat{\mathbf{i}} & \hat{\mathbf{j}} & \hat{\mathbf{k}} \\ 2 & 4 & 8 \\ -2 & 1 & -4 \end{vmatrix} = [(4)(-4) - (8)(1)]\hat{\mathbf{i}} - [(2)(-4) - (8)(-2)]\hat{\mathbf{j}} + [(2)(1) - (4)(-2)]\hat{\mathbf{k}}$$
> $$\mathbf{A} \times \mathbf{B} = (-24\hat{\mathbf{i}} - 8\hat{\mathbf{j}} + 10\hat{\mathbf{k}})\text{ m}^2$$
>
> **Step 4. Dot with $\mathbf{C}$ for the scalar triple product.**
> $$(\mathbf{A} \times \mathbf{B})\cdot\mathbf{C} = (-24)(3) + (-8)(-1) + (10)(2) = -72 + 8 + 20 = -44\text{ m}^3$$
>
> > [!success] Answer
> > (a) $\hat{\mathbf{u}}_A = 0.218\hat{\mathbf{i}} + 0.436\hat{\mathbf{j}} + 0.873\hat{\mathbf{k}}$. (b) $\theta = 139.6^\circ$; $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = -6.98\text{ m}$. (c) $\mathbf{A}\times\mathbf{B} = (-24\hat{\mathbf{i}} - 8\hat{\mathbf{j}} + 10\hat{\mathbf{k}})\text{ m}^2$. (d) $(\mathbf{A}\times\mathbf{B})\cdot\mathbf{C} = -44\text{ m}^3$.

---

## 2. One-dimensional rectilinear kinematics and free fall

Rectilinear motion constrains a particle to a straight line with signed position coordinate $x(t)$ measured from a chosen origin $O$.

> [!info] Displacement vs. distance
> **Displacement** $\Delta x = x_2 - x_1$ is the net change in position along the coordinate axis (a signed vector component). **Distance traveled** $d$ is the total positive path length covered along the trajectory, regardless of direction reversals.
>
> Formula: $\Delta x = \int_{t_1}^{t_2} v(t)\,dt$, whereas $d = \int_{t_1}^{t_2} |v(t)|\,dt$
>
> Units: $\text{m}$ ($\text{ft}$, $\text{cm}$, $\text{km}$)

> [!info] Velocity and acceleration (calculus definitions)
> **Instantaneous velocity** $v$ is the time rate of change of position; **instantaneous acceleration** $a$ is the time rate of change of velocity.
>
> $$v = \frac{dx}{dt}, \qquad a = \frac{dv}{dt} = \frac{d^2x}{dt^2} = v\frac{dv}{dx}$$
>
> Units: $v$ in $\text{m/s}$ ($\text{ft/s}$); $a$ in $\text{m/s}^2$ ($\text{ft/s}^2$).
>
> *(Lesson 14, slides 66–67)*

Over a finite interval $\Delta t = t_2 - t_1$, **average velocity** is $v_{\text{avg}} = \Delta x / \Delta t$, **average speed** is $d / \Delta t$, and **average acceleration** is $a_{\text{avg}} = \Delta v / \Delta t$. The chain-rule identity $a\,dx = v\,dv$ eliminates time $t$ whenever acceleration is given as a function of position $a(x)$ or velocity $a(v)$ rather than time $a(t)$.

### 2.1 Graphical calculus and integration rules

Motion graphs encode derivatives as slopes and integrals as signed areas:

- **Slope of $x(t)$** equals $v(t)$; where $x(t)$ has a local extremum ($dx/dt = 0$), the particle is momentarily at rest ($v = 0$) and may reverse direction.
- **Slope of $v(t)$** equals $a(t)$; where $v(t) = 0$ and changes sign, split the integral $\int v\,dt$ at that root when computing **total distance traveled**.
- **Signed area under $a(t)$** equals change in velocity: $\Delta v = v_2 - v_1 = \int_{t_1}^{t_2} a(t)\,dt$.
- **Signed area under $v(t)$** equals displacement: $\Delta x = x_2 - x_1 = \int_{t_1}^{t_2} v(t)\,dt$.

![[phys1-2-02-rectilinear-calculus-graphs.png|580]]
*Calculus relations across $x(t)$, $v(t)$, and $a(t)$ showing direction reversal at $v=0$ (a) and a three-stage trapezoidal velocity profile (b).*

### 2.2 Constant-acceleration equations and free fall

When acceleration $a$ is constant over an interval from $t = 0$ (where $x = x_0$ and $v = v_0$) to time $t$, direct integration yields the four constant-acceleration equations:

$$v = v_0 + at$$
$$\Delta x = x - x_0 = v_0 t + \frac{1}{2}at^2$$
$$v^2 = v_0^2 + 2a\,\Delta x$$
$$\Delta x = \frac{v_0 + v}{2}\,t$$

Using a single signed axis (keeping $+a$ in every equation and substituting a negative number for $a$ when acceleration points opposite to $+x$) handles reversals cleanly without switching formulas[^capote-sign].

> [!tip] Quick fact
> For free fall near Earth's surface (air resistance neglected), acceleration is constant and always directed downward at $g = 9.81\text{ m/s}^2 = 981\text{ cm/s}^2 = 32.2\text{ ft/s}^2$, even at the top of a vertical throw where $v = 0$ *(Capote & Mandawe p. 357; Lesson 14, slides 9, 143)*.

In real air, drag grows with speed until upward aerodynamic drag balances downward weight $W$, so the body stops accelerating and descends at a constant **terminal speed** *(Lesson 14, slides 145–146)*. Absent drag, all bodies dropped from the same height fall with identical acceleration $g$, and the vertical coordinate $y(t)$ measured positive upward satisfies $v_y = v_{0y} - gt$, $y = y_0 + v_{0y}t - \frac{1}{2}gt^2$, and $v_y^2 = v_{0y}^2 - 2g(y - y_0)$.

> [!example] Worked Example 3. Calculus-Based 1D Kinematics (Derivatives and Integrals)
> (a) A particle moves along the $x$-axis according to $x(t) = 3.4t^3 - 5.4t$, where $x$ is in meters and $t$ is in seconds. Find its acceleration at $t = 5.0\text{ s}$, the time at which it reverses direction, and both its net displacement and total distance traveled from $t = 0$ to $t = 2.0\text{ s}$. (b) A second particle has velocity $v(t) = 12t^4 + 7/t\text{ cm/s}$. Find its displacement between $t = 0.2\text{ s}$ and $t = 0.3\text{ s}$.
>
> **Basis:** Rectilinear motion along $+x$; time $t > 0$.
>
> **Part (a) Step 1. Differentiate $x(t)$ twice.**
> $$v(t) = \frac{dx}{dt} = 10.2t^2 - 5.4\text{ m/s}$$
> $$a(t) = \frac{dv}{dt} = 20.4t\text{ m/s}^2$$
> $$a(5.0\text{ s}) = 20.4(5.0) = 102.0\text{ m/s}^2$$
>
> **Part (a) Step 2. Find the reversal time where $v(t) = 0$.**
> $$10.2t_{\text{rev}}^2 - 5.4 = 0 \implies t_{\text{rev}} = \sqrt{\frac{5.4}{10.2}} = 0.7276\text{ s}$$
> $$x(0) = 0\text{ m}, \quad x(0.7276) = 3.4(0.7276)^3 - 5.4(0.7276) = -2.6194\text{ m}, \quad x(2.0) = 3.4(8) - 5.4(2) = +16.400\text{ m}$$
>
> **Part (a) Step 3. Compute displacement vs. total distance on $[0, 2.0\text{ s}]$.**
> $$\Delta x = x(2.0) - x(0) = 16.400 - 0 = +16.40\text{ m}$$
> $$d = |x(0.7276) - x(0)| + |x(2.0) - x(0.7276)| = 2.6194 + |16.400 - (-2.6194)| = 21.64\text{ m}$$
>
> **Part (b) Integrate $v(t)$ directly over $[0.2, 0.3]\text{ s}$.**
> $$\Delta s = \int_{0.2}^{0.3}\left(12t^4 + \frac{7}{t}\right)dt = \left[2.4t^5 + 7\ln t\right]_{0.2}^{0.3}$$
> $$\Delta s = \left(2.4(0.3)^5 + 7\ln 0.3\right) - \left(2.4(0.2)^5 + 7\ln 0.2\right) = (-8.4220) - (-11.2653) = 2.84\text{ cm}$$
>
> > [!success] Answer
> > (a) $a(5) = 102.0\text{ m/s}^2$; reversal at $t = 0.728\text{ s}$; $\Delta x = +16.40\text{ m}$, total distance $d = 21.64\text{ m}$. (b) $\Delta s = 2.84\text{ cm}$.

> [!example] Worked Example 4. Braking-Stop Trap and Multi-Stage Trapezoidal Motion
> (a) A bicycle moving at $v_0 = 4.0\text{ m/s}$ brakes with constant deceleration $a = -2.0\text{ m/s}^2$ until it comes to rest. How far does it travel during the first $3.0\text{ s}$? (b) A commuter train travels between two stations $1.00\text{ km}$ apart in a total time of $60.0\text{ s}$. Starting from rest, it accelerates at $3.40\text{ m/s}^2$ for $t_1$ seconds, cruises at constant top speed $v_{\max}$, and decelerates at $3.40\text{ m/s}^2$ for $t_1$ seconds to stop at the second station. Find $t_1$ and $v_{\max}$ in $\text{km/h}$.
>
> **Basis:** Friction brakes hold the bicycle at rest once $v = 0$; symmetric trapezoidal velocity profile for the train (Figure 2b).
>
> **Part (a) Check stopping time before substituting $t = 3.0\text{ s}$.**
> $$t_{\text{stop}} = \frac{0 - v_0}{a} = \frac{-4.0\text{ m/s}}{-2.0\text{ m/s}^2} = 2.00\text{ s} < 3.0\text{ s}$$
> Because the bicycle stops at $2.00\text{ s}$ and remains stationary for the remaining $1.00\text{ s}$, integrate only up to $t_{\text{stop}}$:
> $$d = \frac{v_0^2}{2|a|} = \frac{(4.0\text{ m/s})^2}{2(2.0\text{ m/s}^2)} = 4.00\text{ m}$$
> *(Note: blindly substituting $t = 3.0\text{ s}$ into $v_0 t + \frac{1}{2}at^2$ yields $4.0(3) - 0.5(2)(9) = 3.0\text{ m}$, which falsely assumes the brakes propel the bicycle backward after $t = 2.0\text{ s}$.)*
>
> **Part (b) Set the area of the $v(t)$ trapezoid equal to $1000\text{ m}$.**
> With $v_{\max} = a t_1 = 3.40 t_1$, the trapezoid has bottom base $T = 60.0\text{ s}$ and top cruise base $T - 2t_1$:
> $$x_{\text{total}} = \frac{T + (T - 2t_1)}{2}\,v_{\max} = (T - t_1)(a t_1) = 1000\text{ m}$$
> $$3.40 t_1 (60.0 - t_1) = 1000 \implies t_1^2 - 60.0 t_1 + 294.118 = 0$$
> $$t_1 = \frac{60.0 - \sqrt{60.0^2 - 4(294.118)}}{2} = 5.385\text{ s} \quad (\text{the root } 54.61\text{ s exceeds } T/2)$$
> $$v_{\max} = (3.40\text{ m/s}^2)(5.3853\text{ s}) = 18.310\text{ m/s} \times 3.6 = 65.92\text{ km/h}$$
>
> > [!success] Answer
> > (a) $4.00\text{ m}$. (b) $t_1 = 5.39\text{ s}$, $v_{\max} = 65.9\text{ km/h}$ ($18.3\text{ m/s}$).

> [!example] Worked Example 5. Vertical Free Fall and Two-Body Interception
> (a) A stone is released from a hot-air balloon while ascending at $7.50\text{ m/s}$ and strikes the ground $6.00\text{ s}$ later. What was the balloon's altitude when the stone was released? (b) A steel ball is launched straight up at $v_{01} = 80.0\text{ m/s}$, followed $5.00\text{ s}$ later by a second ball from the same point. What initial upward velocity $v_{02}$ must the second ball have to meet the first ball at $y = 150\text{ m}$ while the first ball is descending? Use $g = 9.81\text{ m/s}^2$.
>
> **Basis:** No air resistance; $+y$ upward from ground level ($y = 0$).
>
> **Part (a) Apply signed vertical displacement from release height $h$ to ground ($y = 0$).**
> At release, the stone shares the balloon's upward velocity $v_{0y} = +7.50\text{ m/s}$:
> $$y - y_0 = v_{0y} t - \frac{1}{2}g t^2 \implies 0 - h = (7.50\text{ m/s})(6.00\text{ s}) - \frac{1}{2}(9.81\text{ m/s}^2)(6.00\text{ s})^2$$
> $$-h = 45.00 - 176.58 = -131.58\text{ m} \implies h = 131.6\text{ m}$$
>
> **Part (b) Step 1. Find the descent time when Ball 1 passes $y = 150\text{ m}$.**
> $$150 = 80.0\,t_1 - 4.905\,t_1^2 \implies 4.905\,t_1^2 - 80.0\,t_1 + 150 = 0$$
> $$t_1 = \frac{80.0 \pm \sqrt{80.0^2 - 4(4.905)(150)}}{2(4.905)} = \frac{80.0 \pm 58.796}{9.81}$$
> The ascending root is $t_{1,\text{up}} = 2.161\text{ s}$; the descending root is $t_{1,\text{down}} = 14.148\text{ s}$.
>
> **Part (b) Step 2. Solve for $v_{02}$ over Ball 2's flight time $t_2 = t_{1,\text{down}} - 5.00\text{ s}$.**
> $$t_2 = 14.1484 - 5.00 = 9.1484\text{ s}$$
> $$150 = v_{02}(9.1484\text{ s}) - \frac{1}{2}(9.81\text{ m/s}^2)(9.1484\text{ s})^2$$
> $$v_{02} = \frac{150 + 410.52}{9.1484} = 61.27\text{ m/s}$$
>
> > [!success] Answer
> > (a) $h = 131.6\text{ m}$. (b) $v_{02} = 61.3\text{ m/s}$ upward.

---

## 3. Two- and three-dimensional motion and projectiles

In two or three dimensions, a particle's position, velocity, and acceleration are time-varying vectors differentiated component by component:

$$\mathbf{r}(t) = x(t)\hat{\mathbf{i}} + y(t)\hat{\mathbf{j}} + z(t)\hat{\mathbf{k}}, \qquad \mathbf{v}(t) = \frac{d\mathbf{r}}{dt} = v_x\hat{\mathbf{i}} + v_y\hat{\mathbf{j}} + v_z\hat{\mathbf{k}}, \qquad \mathbf{a}(t) = \frac{d\mathbf{v}}{dt} = a_x\hat{\mathbf{i}} + a_y\hat{\mathbf{j}} + a_z\hat{\mathbf{k}}$$

Because the Cartesian unit vectors $(\hat{\mathbf{i}}, \hat{\mathbf{j}}, \hat{\mathbf{k}})$ are fixed in space, each coordinate axis evolves independently once initial position and velocity components are specified.

### 3.1 Level projectile motion and the trajectory equation

> [!info] Projectile motion
> **Projectile motion** is the 2D motion of a body launched with initial speed $V_0$ at elevation angle $\theta$ and moving under uniform downward gravity alone ($a_x = 0$, $a_y = -g$, air drag neglected).
>
> Because horizontal acceleration is zero, horizontal velocity remains constant ($V_x = V_{0x} = V_0\cos\theta$) while vertical motion obeys free-fall kinematics ($V_{0y} = V_0\sin\theta$).
>
> *(Capote & Mandawe p. 358; Lesson 14, slides 138–142)*

At any instant $t$ measured from launch at $(0, 0)$ *(Capote & Mandawe pp. 358–359)*:

$$x = (V_0\cos\theta)\,t, \qquad y = (V_0\sin\theta)\,t - \frac{1}{2}gt^2$$
$$V_x = V_0\cos\theta, \qquad V_y = V_0\sin\theta - gt, \qquad V = \sqrt{V_x^2 + V_y^2}, \qquad \theta_v = \tan^{-1}\frac{V_y}{V_x}$$

Eliminating $t = x / (V_0\cos\theta)$ gives the **general equation of a projectile trajectory**—a downward-opening parabola *(Lesson 14, slide 142)*:

$$y = x\tan\theta - \frac{g x^2}{2V_0^2\cos^2\theta}$$

Here $y$ is the **signed** vertical displacement relative to the launch point: $y > 0$ for targets above launch and $y < 0$ for targets below launch[^capote-t].

For a projectile launching and landing at the **same elevation** ($y = 0$, level ground):

1. **Time to maximum height ($V_y = 0$):** $t_{\text{peak}} = \dfrac{V_0\sin\theta}{g}$.
2. **Maximum height:** $y_{\max} = (V_0\sin\theta)t_{\text{peak}} - \frac{1}{2}gt_{\text{peak}}^2 = \dfrac{(V_0\sin\theta)^2}{2g}$ *(correcting the misprinted RHS on Capote p. 358)*[^capote-ymax].
3. **Total time of flight (level ground):** $T = 2t_{\text{peak}} = \dfrac{2V_0\sin\theta}{g}$ *(Lesson 14, slide 141)*.
4. **Horizontal range (level ground):** $R = (V_0\cos\theta)T = \dfrac{V_0^2\sin 2\theta}{g}$ *(Capote & Mandawe p. 359; Lesson 14, slide 140)*.

Because $\sin 2\theta$ reaches $1$ at $2\theta = 90^\circ$, **maximum horizontal range on level ground** occurs at $\theta = 45^\circ$ (where $\tan 45^\circ = 1$), so $R_{\max} = V_0^2/g$ *(Lesson 13, slide 9)*[^deck-range-max]. Complementary angles $\theta$ and $90^\circ - \theta$ produce the same level range $R$ because $\sin[2(90^\circ - \theta)] = \sin 2\theta$, though the higher angle stays aloft longer and reaches a greater height. In real air, drag reduces speed, maximum height, and range together *(Lesson 14, slide 139)*.

> [!tip] Quick fact
> On level ground with zero air drag, range depends only on $V_0$, $\theta$, and $g$—never on projectile mass or weight *(Lesson 14, slide 138)*. At the apex, $V_y = 0$ while $V = V_{0x} = V_0\cos\theta \neq 0$ and acceleration stays $g$ downward.

![[phys1-2-03-projectile-level-and-incline.png|580]]
*Level and elevated cliff projectile geometry (a) and upslope inclined-plane projectile geometry distinguishing slope-referenced angle $\theta_{\text{slope}}$ from horizontal-referenced angle $\alpha$ (b).*

### 3.2 Range on an Inclined Plane ($\beta$)

When a projectile lands on a plane inclined at angle $\beta > 0$ from the horizontal, substitute the slope landing coordinates into the general trajectory equation $y = x\tan\alpha - \frac{gx^2}{2V_0^2\cos^2\alpha}$, where $\alpha$ is the launch angle measured **from the horizontal** *(Capote & Mandawe p. 360)*:

- **Upslope** ($x = R\cos\beta$, $y = +R\sin\beta$):

$$R_{\text{up}} = \frac{2V_0^2\sin(\alpha - \beta)\cos\alpha}{g\cos^2\beta}$$

- **Downslope** ($x = R\cos\beta$, $y = -R\sin\beta$):

$$R_{\text{down}} = \frac{2V_0^2\sin(\alpha + \beta)\cos\alpha}{g\cos^2\beta}$$

> [!note] Convention flag: horizontal angle $\alpha$ vs. slope-referenced angle $\theta_{\text{slope}}$
> Capote & Mandawe (p. 360) write $R_{\text{up}} = \dfrac{2V_0^2\sin\theta\cos(\theta + \beta)}{g\cos^2\beta}$ and $R_{\text{down}} = \dfrac{2V_0^2\sin\theta\cos(\theta - \beta)}{g\cos^2\beta}$. Those two expressions are algebraically identical to the $\alpha$-forms above **only when $\theta = \theta_{\text{slope}}$ is measured from the inclined plane** (so $\alpha = \theta_{\text{slope}} + \beta$ upslope and $\alpha = \theta_{\text{slope}} - \beta$ downslope)[^capote-incline]. Always verify from the problem wording whether the given launch angle is measured above the horizontal ($\alpha$) or above the incline ($\theta_{\text{slope}}$).

By maximizing $\sin(\alpha \mp \beta)\cos\alpha$, the maximum slant range on an incline occurs at $\alpha_{\text{opt}} = 45^\circ + \frac{\beta}{2}$ upslope and $\alpha_{\text{opt}} = 45^\circ - \frac{\beta}{2}$ downslope (equivalently $\theta_{\text{slope, opt}} = 45^\circ \mp \frac{\beta}{2}$ above the slope), which gives $R_{\max} = \dfrac{V_0^2}{g(1 \pm \sin\beta)}$.

> [!example] Worked Example 6. 3D Vector Kinematics and Elevated Cliff Projectile
> (a) A particle moves along a space curve given by $\mathbf{r}(t) = (2\sin t)\hat{\mathbf{i}} + (4\cos t)\hat{\mathbf{j}} + 3t^2\hat{\mathbf{k}}\text{ m}$, where $t$ is in seconds and trig arguments are in radians. Find the magnitudes of $\mathbf{v}$ and $\mathbf{a}$ at $t = \pi\text{ s}$. (b) From the edge of a $45.0\text{ m}$ vertical cliff, a projectile is launched at $V_0 = 60.0\text{ m/s}$ and $\theta = 35^\circ$ above the horizontal. Find its maximum height above the plain below, total time of flight, and horizontal distance from the cliff base.
>
> **Basis:** $g = 9.81\text{ m/s}^2$; cliff launch at $(0, 0)$, plain at $y = -45.0\text{ m}$.
>
> **Part (a) Differentiate $\mathbf{r}(t)$ twice and evaluate at $t = \pi\text{ s}$.**
> $$\mathbf{v}(t) = \frac{d\mathbf{r}}{dt} = (2\cos t)\hat{\mathbf{i}} - (4\sin t)\hat{\mathbf{j}} + 6t\hat{\mathbf{k}}\text{ m/s}$$
> $$\mathbf{a}(t) = \frac{d\mathbf{v}}{dt} = (-2\sin t)\hat{\mathbf{i}} - (4\cos t)\hat{\mathbf{j}} + 6\hat{\mathbf{k}}\text{ m/s}^2$$
> At $t = \pi\text{ rad}$ ($\sin\pi = 0$, $\cos\pi = -1$):
> $$\mathbf{v}(\pi) = -2\hat{\mathbf{i}} + 0\hat{\mathbf{j}} + 6\pi\hat{\mathbf{k}}\text{ m/s} \implies |\mathbf{v}(\pi)| = \sqrt{(-2)^2 + (6\pi)^2} = 18.96\text{ m/s}$$
> $$\mathbf{a}(\pi) = 0\hat{\mathbf{i}} + 4\hat{\mathbf{j}} + 6\hat{\mathbf{k}}\text{ m/s}^2 \implies |\mathbf{a}(\pi)| = \sqrt{4^2 + 6^2} = \sqrt{52} = 7.21\text{ m/s}^2$$
>
> **Part (b) Step 1. Initial velocity components and maximum height.**
> $$V_{0x} = 60.0\cos 35^\circ = 49.149\text{ m/s}, \qquad V_{0y} = 60.0\sin 35^\circ = 34.415\text{ m/s}$$
> $$y_{\max,\text{cliff}} = \frac{V_{0y}^2}{2g} = \frac{(34.415\text{ m/s})^2}{2(9.81\text{ m/s}^2)} = 60.37\text{ m}$$
> $$H_{\text{plain}} = 45.0\text{ m} + 60.37\text{ m} = 105.4\text{ m}$$
>
> **Part (b) Step 2. Total time of flight to $y = -45.0\text{ m}$ and horizontal distance $R$.**
> $$-45.0 = 34.415\,T - 4.905\,T^2 \implies 4.905\,T^2 - 34.415\,T - 45.0 = 0$$
> $$T = \frac{34.415 + \sqrt{34.415^2 + 4(4.905)(45.0)}}{2(4.905)} = 8.143\text{ s}$$
> $$R = V_{0x}\,T = (49.149\text{ m/s})(8.1429\text{ s}) = 400.2\text{ m}$$
> Check via general trajectory equation: $y = 400.22\tan 35^\circ - \dfrac{9.81(400.22)^2}{2(49.149)^2} = -45.00\text{ m}$.
>
> > [!success] Answer
> > (a) $|\mathbf{v}(\pi)| = 18.96\text{ m/s}$, $|\mathbf{a}(\pi)| = 7.21\text{ m/s}^2$. (b) $H_{\text{plain}} = 105.4\text{ m}$, $T = 8.14\text{ s}$, $R = 400.2\text{ m}$.

> [!example] Worked Example 7. Projectile on an Inclined Plane ($\beta$)
> A projectile is fired at $V_0 = 80.0\text{ m/s}$ and angle $\alpha = 50^\circ$ above the horizontal up a hillside inclined at $\beta = 18^\circ$ above the horizontal. (a) Find the slant range $R_{\text{up}}$ along the hill and the time of flight $T_{\text{up}}$. (b) If the same projectile is instead fired **down** the $18^\circ$ slope, compute the downslope slant range when the launch angle is (i) $32^\circ$ measured above the downward slope, and (ii) $32^\circ$ measured above the horizontal.
>
> **Basis:** $g = 9.81\text{ m/s}^2$; no air drag; launch point at slope origin.
>
> **Part (a) Upslope range using $\alpha = 50^\circ$ ($\theta_{\text{slope}} = 50^\circ - 18^\circ = 32^\circ$).**
> $$R_{\text{up}} = \frac{2V_0^2\sin(\alpha - \beta)\cos\alpha}{g\cos^2\beta} = \frac{2(80.0)^2\sin 32^\circ\cos 50^\circ}{9.81\cos^2 18^\circ} = \frac{4359.65}{8.8730} = 491.3\text{ m}$$
> *(Capote check: $2(80)^2\sin 32^\circ\cos(32^\circ + 18^\circ)/(9.81\cos^2 18^\circ) = 491.3\text{ m}$.)*
> $$T_{\text{up}} = \frac{R_{\text{up}}\cos\beta}{V_0\cos\alpha} = \frac{(491.37\text{ m})\cos 18^\circ}{(80.0\text{ m/s})\cos 50^\circ} = 9.09\text{ s}$$
>
> **Part (b) Downslope range under the two angle references.**
> - Case (i): $\theta_{\text{slope}} = 32^\circ$ above the slope $\implies \alpha = \theta_{\text{slope}} - \beta = 32^\circ - 18^\circ = 14^\circ$ above horizontal:
> $$R_{\text{down,(i)}} = \frac{2(80.0)^2\sin 32^\circ\cos(32^\circ - 18^\circ)}{9.81\cos^2 18^\circ} = \frac{2(80.0)^2\sin(14^\circ + 18^\circ)\cos 14^\circ}{9.81\cos^2 18^\circ} = 741.7\text{ m}$$
> - Case (ii): $\alpha = 32^\circ$ above the horizontal ($\theta_{\text{slope}} = 32^\circ + 18^\circ = 50^\circ$):
> $$R_{\text{down,(ii)}} = \frac{2(80.0)^2\sin(32^\circ + 18^\circ)\cos 32^\circ}{9.81\cos^2 18^\circ} = 937.1\text{ m}$$
>
> > [!success] Answer
> > (a) $R_{\text{up}} = 491.3\text{ m}$, $T_{\text{up}} = 9.09\text{ s}$. (b) $R_{\text{down}} = 741.7\text{ m}$ if $32^\circ$ is measured from the slope, or $937.1\text{ m}$ if $32^\circ$ is measured from the horizontal.

---

## 4. Curvilinear and Circular Motion (Tangential and Normal Components)

When a particle travels along a curved path, decomposing velocity and acceleration along the path's instantaneous **unit tangent** $\hat{\mathbf{e}}_t$ (pointing in the direction of motion) and **principal unit normal** $\hat{\mathbf{e}}_n$ (pointing inward toward the center of curvature at distance $\rho$) separates changes in **speed** from changes in **direction**.

> [!info] Tangential and normal acceleration
> **Tangential acceleration** $a_t$ measures the rate of change of speed along the path; **normal (centripetal) acceleration** $a_n$ measures the rate at which the velocity vector turns inward toward the center of curvature.
>
> $$\mathbf{v} = v\hat{\mathbf{e}}_t, \qquad \mathbf{a} = a_t\hat{\mathbf{e}}_t + a_n\hat{\mathbf{e}}_n = \frac{dv}{dt}\hat{\mathbf{e}}_t + \frac{v^2}{\rho}\hat{\mathbf{e}}_n, \qquad a = |\mathbf{a}| = \sqrt{a_t^2 + a_n^2}$$
>
> Units: $a_t, a_n, a$ in $\text{m/s}^2$ ($\text{ft/s}^2$); radius of curvature $\rho$ in $\text{m}$ ($\text{ft}$).
>
> *(Capote & Mandawe pp. 363–364)*

Two special cases follow directly:
1. **Straight-line motion ($\rho \to \infty$):** $a_n = 0$, so $\mathbf{a} = a_t\hat{\mathbf{e}}_t$ reduces to 1D rectilinear motion.
2. **Uniform circular motion ($\rho = r = \text{const}$, $v = \text{const}$):** $a_t = dv/dt = 0$, yet acceleration is **nonzero** and points radially inward with magnitude $a_n = v^2/r = r\omega^2$ *(Capote & Mandawe p. 363)*[^capote-at]. By Newton's second law (covered in [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]), this inward acceleration requires an inward centripetal force $F_n = mv^2/r$ *(Lesson 14, slides 10, 149)*.

![[phys1-2-04-curvilinear-normal-tangential.png|480]]
*Normal-tangential unit basis at a point on a curved path of radius $r$ (or $\rho$), showing $\mathbf{v}$, tangential acceleration $\mathbf{a}_t$, inward normal acceleration $\mathbf{a}_n$, and total acceleration $\mathbf{a}$.*

### 4.1 Angular kinematics and linear–angular links

For circular motion of radius $r$, angular displacement $\theta$ (in **radians**), angular velocity $\omega = d\theta/dt$ ($\text{rad/s}$), and angular acceleration $\alpha = d\omega/dt = \omega\,d\omega/d\theta$ ($\text{rad/s}^2$) obey the exact rotational analogues of 1D rectilinear equations when $\alpha$ is constant *(Capote & Mandawe pp. 360–361)*:

| Linear Quantity ($s, v, a_t$) | Angular Quantity ($\theta, \omega, \alpha$) | Coupling Relation ($\theta$ in rad) | Constant-$\alpha$ Equation |
|---|---|---|---|
| Arc length $s$ ($\text{m}$) | Angle $\theta$ ($\text{rad}$) | $s = r\theta$ | $\theta = \omega_0 t + \frac{1}{2}\alpha t^2$ |
| Speed $v$ ($\text{m/s}$) | Angular speed $\omega$ ($\text{rad/s}$) | $v = r\omega$ | $\omega_f = \omega_0 + \alpha t$ |
| Tangential accel. $a_t$ ($\text{m/s}^2$) | Angular accel. $\alpha$ ($\text{rad/s}^2$) | $a_t = r\alpha$ | $\omega_f^2 = \omega_0^2 + 2\alpha\theta$ |
| Average speed $\frac{1}{2}(v_0+v_f)$ | Average $\omega$, $\frac{1}{2}(\omega_0+\omega_f)$ | $1\text{ rev} = 2\pi\text{ rad}$ | $\theta = \frac{1}{2}(\omega_0 + \omega_f)t$ |

For a general plane curve $y = f(x)$, the instantaneous radius of curvature is $\rho = \dfrac{[1 + (dy/dx)^2]^{3/2}}{|d^2y/dx^2|}$. Full rigid-body rotational inertia, torque, and rolling dynamics are developed in [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]].

> [!tip] Quick fact
> Convert revolutions and rpm before substituting into $s = r\theta$, $v = r\omega$, or $a_t = r\alpha$: $1\text{ rev} = 2\pi\text{ rad}$ and $\omega\ (\text{rad/s}) = \dfrac{2\pi N}{60}$, where $N$ is in $\text{rpm}$.

> [!example] Worked Example 8. Angular Acceleration and Non-Uniform Circular Motion
> (a) A flywheel starts from rest and accelerates uniformly to $\omega_f = 500\text{ rad/s}$ in $15.0\text{ s}$. Find its angular acceleration $\alpha$, total angular displacement in radians, and number of revolutions completed. (b) A motorcycle enters a circular curve of radius $r = 100\text{ m}$ at $v_0 = 12.0\text{ m/s}$ while accelerating uniformly along the path at $a_t = 0.80\text{ m/s}^2$. Find the normal acceleration $a_n$, total acceleration magnitude $a$, and angle $\psi$ of $\mathbf{a}$ inward from the tangent (i) at entry ($v = 12.0\text{ m/s}$) and (ii) $4.00\text{ s}$ later.
>
> **Basis:** Constant $\alpha$ in (a); constant $a_t$ and constant radius $r = 100\text{ m}$ in (b).
>
> **Part (a) Compute $\alpha$, $\theta$, and revolutions.**
> $$\alpha = \frac{\omega_f - \omega_0}{t} = \frac{500\text{ rad/s} - 0}{15.0\text{ s}} = 33.33\text{ rad/s}^2$$
> $$\theta = \frac{\omega_0 + \omega_f}{2}\,t = \frac{0 + 500\text{ rad/s}}{2}(15.0\text{ s}) = 3750\text{ rad}$$
> $$N_{\text{rev}} = \frac{\theta}{2\pi} = \frac{3750\text{ rad}}{2\pi\text{ rad/rev}} = 596.8\text{ rev}$$
>
> **Part (b) Step 1. Entry instant ($v_0 = 12.0\text{ m/s}$).**
> $$a_{n,0} = \frac{v_0^2}{r} = \frac{(12.0\text{ m/s})^2}{100\text{ m}} = 1.440\text{ m/s}^2$$
> $$a_0 = \sqrt{a_t^2 + a_{n,0}^2} = \sqrt{(0.80)^2 + (1.440)^2} = 1.647\text{ m/s}^2$$
> $$\psi_0 = \tan^{-1}\left(\frac{a_{n,0}}{a_t}\right) = \tan^{-1}\left(\frac{1.440}{0.80}\right) = 60.95^\circ \text{ inward from }\hat{\mathbf{e}}_t$$
>
> **Part (b) Step 2. At $t = 4.00\text{ s}$ later.**
> $$v_4 = v_0 + a_t t = 12.0 + (0.80)(4.00) = 15.20\text{ m/s}$$
> $$a_{n,4} = \frac{v_4^2}{r} = \frac{(15.20\text{ m/s})^2}{100\text{ m}} = 2.310\text{ m/s}^2$$
> $$a_4 = \sqrt{(0.80)^2 + (2.3104)^2} = 2.445\text{ m/s}^2, \qquad \psi_4 = \tan^{-1}\left(\frac{2.3104}{0.80}\right) = 70.90^\circ \text{ inward}$$
>
> > [!success] Answer
> > (a) $\alpha = 33.3\text{ rad/s}^2$, $\theta = 3750\text{ rad}$, $596.8\text{ rev}$. (b) At entry: $a_n = 1.44\text{ m/s}^2$, $a = 1.65\text{ m/s}^2$ at $60.95^\circ$ inward; at $t = 4.00\text{ s}$: $a_n = 2.31\text{ m/s}^2$, $a = 2.45\text{ m/s}^2$ at $70.90^\circ$ inward.

---

## 5. Relative velocity in one and two dimensions

Every position, velocity, and acceleration measurement depends on a reference frame. If frame $B$ translates relative to a fixed ground frame $G$, the absolute position of particle $A$ equals the position of $B$ plus the position of $A$ as seen from $B$:

$$\mathbf{r}_A = \mathbf{r}_B + \mathbf{r}_{A/B} \implies \mathbf{v}_A = \mathbf{v}_B + \mathbf{v}_{A/B}, \qquad \mathbf{a}_A = \mathbf{a}_B + \mathbf{a}_{A/B}$$

Rearranging gives the **relative velocity** of $A$ with respect to $B$:

$$\mathbf{v}_{A/B} = \mathbf{v}_A - \mathbf{v}_B = -\mathbf{v}_{B/A}$$

Read the subscript order from left to right: $\mathbf{v}_{A/B}$ means "velocity of $A$ relative to (measured by) $B$." Reversing the observers negates the vector.

### 5.1 1D Closing Speed and 2D River-Crossing / Wind-Drift Triangles

In **1D pursuit or head-on motion** along a line, two bodies approaching each other at speeds $v_1$ and $v_2$ close the gap at relative speed $v_{\text{close}} = v_1 + v_2$; if one chases the other in the same direction, the closing speed is $v_1 - v_2$.

In **2D navigation** across a flowing river of width $W$ and current $\mathbf{v}_W$, the boat's ground velocity is $\mathbf{v}_B = \mathbf{v}_{B/W} + \mathbf{v}_W$:
- **Minimum crossing time:** Aim $\mathbf{v}_{B/W}$ perpendicular to the banks ($\theta = 0^\circ$ from straight across), giving $t_{\min} = W / v_{B/W}$ and downstream drift $x_{\text{drift}} = v_W t_{\min}$.
- **Zero drift (shortest path directly across):** Aim upstream at crab angle $\sin\phi = v_W / v_{B/W}$ (possible only if $v_{B/W} > v_W$), which produces ground speed $v_B = \sqrt{v_{B/W}^2 - v_W^2}$ straight across.

For **aircraft wind drift**, the ground velocity $\mathbf{v}_A$ equals true airspeed vector $\mathbf{v}_{A/W}$ (heading) plus wind velocity $\mathbf{v}_W$:

$$\mathbf{v}_A = \mathbf{v}_{A/W} + \mathbf{v}_W$$

> [!tip] Quick fact
> Meteorology and aviation specify wind by the direction it blows **from**, whereas vector addition uses the direction the air mass moves **toward**. A "wind from the northwest ($315^\circ$)" pushes the aircraft toward the **southeast ($135^\circ$)**, which is a $180^\circ$ flip.

![[phys1-2-05-relative-velocity-wind-river.png|580]]
*Two-dimensional relative velocity triangles: (a) river crossing comparing minimum-time drift against upstream crabbing for zero drift, and (b) aircraft wind triangle connecting true airspeed heading $\mathbf{v}_{A/W}$, wind $\mathbf{v}_W$, and ground track $\mathbf{v}_A$.*

> [!example] Worked Example 9. Moving-Target Projectile and Aircraft Wind Triangle
> (a) A trench mortar fires a shell at $53^\circ$ above the horizontal with muzzle speed $V_0 = 200\text{ ft/s}$ toward a tank advancing directly toward the mortar on level ground at $v_{\text{tank}} = 10.0\text{ ft/s}$. At what horizontal distance from the mortar must the tank be when the mortar fires for a direct hit? Use $g = 32.2\text{ ft/s}^2$. (b) An aircraft maintains an airspeed of $300\text{ mph}$ while a steady wind blows **toward** the East at $50.0\text{ mph}$. What compass heading (east of north) must the pilot steer so that the ground track is $\text{N}\,30^\circ\,\text{E}$, and what is the resulting ground speed?
>
> **Basis:** Level ground and zero drag in (a); flat-earth horizontal vector triangle with $+x$ East and $+y$ North in (b) (Figure 5b).
>
> **Part (a) Compute shell flight time and ground range, then add tank travel.**
> $$T = \frac{2V_0\sin 53^\circ}{g} = \frac{2(200\text{ ft/s})\sin 53^\circ}{32.2\text{ ft/s}^2} = 9.9209\text{ s}$$
> $$x_{\text{shell}} = (V_0\cos 53^\circ)T = (200\cos 53^\circ)(9.9209) = 1194.11\text{ ft}$$
> $$x_{\text{tank}} = v_{\text{tank}}\,T = (10.0\text{ ft/s})(9.9209\text{ s}) = 99.21\text{ ft}$$
> $$d_0 = x_{\text{shell}} + x_{\text{tank}} = 1194.11 + 99.21 = 1293.3\text{ ft}$$
> *(Relative-frame check: relative to the tank, the shell closes horizontally at $200\cos 53^\circ + 10.0 = 130.36\text{ ft/s}$, so $d_0 = 130.36(9.9209) = 1293.3\text{ ft}$.)*
>
> **Part (b) Step 1. Express $\mathbf{v}_{A/W} = \mathbf{v}_A - \mathbf{v}_W$ in East-North components.**
> Let $v_g = |\mathbf{v}_A|$ be the unknown ground speed along $\text{N}\,30^\circ\,\text{E}$:
> $$\mathbf{v}_A = (v_g\sin 30^\circ)\hat{\mathbf{i}} + (v_g\cos 30^\circ)\hat{\mathbf{j}} = 0.500\,v_g\hat{\mathbf{i}} + 0.86603\,v_g\hat{\mathbf{j}}$$
> $$\mathbf{v}_W = 50.0\hat{\mathbf{i}}\text{ mph}$$
> $$\mathbf{v}_{A/W} = (0.500\,v_g - 50.0)\hat{\mathbf{i}} + 0.86603\,v_g\hat{\mathbf{j}}$$
>
> **Part (b) Step 2. Apply $|\mathbf{v}_{A/W}| = 300\text{ mph}$ to solve for $v_g$ and compass heading.**
> $$(0.500\,v_g - 50.0)^2 + (0.86603\,v_g)^2 = 300^2$$
> $$v_g^2 - 50.0\,v_g + 2500 = 90000 \implies v_g^2 - 50.0\,v_g - 87500 = 0$$
> $$v_g = \frac{50.0 + \sqrt{50.0^2 + 4(87500)}}{2} = 321.86\text{ mph}$$
> $$v_{A/W,x} = 0.500(321.86) - 50.0 = 110.93\text{ mph}, \qquad v_{A/W,y} = 0.86603(321.86) = 278.74\text{ mph}$$
> $$\theta_{\text{heading}} = \tan^{-1}\left(\frac{110.93}{278.74}\right) = 21.70^\circ \implies \text{N}\,21.7^\circ\,\text{E}$$
>
> > [!success] Answer
> > (a) $d_0 = 1293\text{ ft}$. (b) Steer $\text{N}\,21.7^\circ\,\text{E}$ ($21.7^\circ$ compass bearing); ground speed $v_g = 321.9\text{ mph}$.

---

## 6. Self-checks

> [!question]- 1. What is the angle in degrees between the vector $\mathbf{V} = 4\hat{\mathbf{i}} - 3\hat{\mathbf{j}} + 2\hat{\mathbf{k}}$ and the positive $x$-axis?
> > [!success]- Answer
> > $|\mathbf{V}| = \sqrt{4^2 + (-3)^2 + 2^2} = \sqrt{29} = 5.385$. The direction cosine along $+x$ is $\cos\alpha = 4/\sqrt{29} = 0.7428$, so $\alpha = 42.03^\circ$.

> [!question]- 2. A train has a top speed of $85\text{ km/h}$ and cannot accelerate or decelerate faster than $1.50\text{ m/s}^2$. What is the minimum distance between two station stops for the train to reach top speed and stop again?
> > [!success]- Answer
> > Convert speed first: $v = 85/3.6 = 23.611\text{ m/s}$. The train needs $v^2/(2a)$ to accelerate and $v^2/(2a)$ to decelerate, so $d_{\min} = v^2/a = (23.611)^2 / 1.50 = 371.7\text{ m}$ (with zero cruise segment).

> [!question]- 3. An object is thrown vertically upward and has a speed of $32.0\text{ ft/s}$ when it reaches one-half of its maximum height. How high does it rise ($g = 32.2\text{ ft/s}^2$)?
> > [!success]- Answer
> > Between $y = H/2$ and the apex $y = H$ ($v = 0$), $0^2 = v^2 - 2g(H/2) \implies v^2 = gH$. Thus $H = 32.0^2 / 32.2 = 31.8\text{ ft}$.

> [!question]- 4. A plane drops test packages at a steady rate of one per second from rest vertically. What is the vertical separation between the first and second packages $7.0\text{ s}$ after the first package is released (neglecting air drag, $g = 9.80\text{ m/s}^2$)?
> > [!success]- Answer
> > At $t = 7.0\text{ s}$, the first package has fallen $7.0\text{ s}$ and the second has fallen $6.0\text{ s}$, so $\Delta y = \frac{1}{2}(9.80)(7^2 - 6^2) = 4.90(13) = 63.7\text{ m}$.

> [!question]- 5. Two projectiles are launched from level ground at $40.0\text{ m/s}$, one at $30^\circ$ and one at $60^\circ$ above the horizontal. Compare their horizontal ranges and maximum heights ($g = 9.81\text{ m/s}^2$).
> > [!success]- Answer
> > Both have the same range $R = 40.0^2\sin 60^\circ / 9.81 = 141.3\text{ m}$ because $30^\circ + 60^\circ = 90^\circ$. However, $y_{\max,30^\circ} = (40\sin 30^\circ)^2 / 19.62 = 20.4\text{ m}$, whereas $y_{\max,60^\circ} = (40\sin 60^\circ)^2 / 19.62 = 61.2\text{ m}$, which is three times as high because $\sin^2 60^\circ / \sin^2 30^\circ = 3$.

> [!question]- 6. A particle moves at constant speed along a circular curve of radius $r$. Is its acceleration zero? Explain in terms of $a_t$ and $a_n$.
> > [!success]- Answer
> > No. Because speed is constant, $a_t = dv/dt = 0$, but the velocity vector continuously turns inward, producing a nonzero normal (centripetal) acceleration $a_n = v^2/r$ directed toward the center of curvature.

> [!question]- 7. An airplane points $\text{N}\,30^\circ\,\text{E}$ at an airspeed of $160\text{ mph}$ while a $15.0\text{ mph}$ wind blows **from** the northwest. What is its ground speed?
> > [!success]- Answer
> > Wind **from** NW blows **toward** SE (bearing $135^\circ$). With $+x$ East and $+y$ North: $v_{Ax} = 160\sin 30^\circ + 15\sin 135^\circ = 90.61\text{ mph}$, $v_{Ay} = 160\cos 30^\circ + 15\cos 135^\circ = 127.96\text{ mph}$, so $v_A = \sqrt{90.61^2 + 127.96^2} = 156.8\text{ mph}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: 3D Vector Algebra (Unit Vector, Angle, Cross Product, Triple Product)
- **Spot it:** Given two or three vectors in $\hat{\mathbf{i}}, \hat{\mathbf{j}}, \hat{\mathbf{k}}$ form; asked for unit vector, angle, projection, $\mathbf{A}\times\mathbf{B}$, or $(\mathbf{A}\times\mathbf{B})\cdot\mathbf{C}$.
- **3-Minute Steps:**
  1. Compute magnitudes $|\mathbf{A}| = \sqrt{A_x^2+A_y^2+A_z^2}$ and $|\mathbf{B}|$.
  2. For angle/projection: $\mathbf{A}\cdot\mathbf{B} = A_xB_x + A_yB_y + A_zB_z$, then $\theta = \cos^{-1}[\mathbf{A}\cdot\mathbf{B}/(|\mathbf{A}||\mathbf{B}|)]$.
  3. For cross product: expand the $3\times 3$ determinant with the **minus sign on the $\hat{\mathbf{j}}$ cofactor**.
  4. For triple product: dot the cross-product vector with $\mathbf{C}$ (no need to re-expand a full determinant).
- **Traps & conventions:** Forgetting the negative sign on the $\hat{\mathbf{j}}$ term in $\mathbf{A}\times\mathbf{B}$; taking $|\theta|$ acute when $\mathbf{A}\cdot\mathbf{B} < 0$ (negative dot product means obtuse $\theta > 90^\circ$).
- **Sanity check:** Verify $(\mathbf{A}\times\mathbf{B})\cdot\mathbf{A} = 0$ and $(\mathbf{A}\times\mathbf{B})\cdot\mathbf{B} = 0$; verify $|\hat{\mathbf{u}}_A|^2 = 1$.

### Pattern 2: Calculus 1D/3D Motion ($x(t)$, $v(t)$, $a(t)$)
- **Spot it:** Given a polynomial, trig, or logarithmic function of $t$ (or $v(t)$ over $[t_1, t_2]$); asked for velocity, acceleration, displacement, or distance.
- **3-Minute Steps:**
  1. Differentiate term by term: $\mathbf{r} \xrightarrow{d/dt} \mathbf{v} \xrightarrow{d/dt} \mathbf{a}$ (use **radians** for $\sin/\cos$ calculus!).
  2. Integrate $v(t)\,dt$ for displacement; if **total distance** is asked, solve $v(t) = 0$ first, split at any root inside $[t_1, t_2]$, and sum $|x(t_i) - x(t_{i-1})|$.
  3. If $a(x)$ is given without time, separate $v\,dv = a(x)\,dx$ and integrate.
- **Traps & conventions:** Calculator left in Degree mode when differentiating/evaluating $\sin t$ or $\cos t$; equating displacement to distance when $v(t)$ changes sign.
- **Sanity check:** Check units of each coefficient; verify $d \ge |\Delta x|$.

### Pattern 3: Multi-Stage Rectilinear Motion & Early-Stop Deceleration
- **Spot it:** Braking to rest within a given time, two-ball vertical interception, or acceleration–cruise–deceleration between two stops.
- **3-Minute Steps:**
  1. **Braking check:** Compute $t_{\text{stop}} = v_0/|a|$. If $t_{\text{query}} > t_{\text{stop}}$, use $t_{\text{stop}}$ (or $v_0^2/(2|a|)$) directly.
  2. **Multi-stage profile:** Sketch the $v(t)$ trapezoid/triangle; equate its area to total distance $\Delta x$.
  3. **Two-body meeting:** Set $y_1(t) = y_2(t)$ using shifted time $t_2 = t_1 - \Delta t_{\text{delay}}$ on a single upward $+y$ axis.
- **Traps & conventions:** Mixing $\text{km/h}$ with $\text{m/s}^2$ (always divide $\text{km/h}$ by $3.6$ first); choosing the ascending root instead of the descending root (or vice versa) in two-ball problems.
- **Sanity check:** For symmetric accel/decel trips with zero cruise, $d = v_{\max}^2 / a$; any cruise segment gives $v_{\max}$ lower than $\sqrt{ad}$.

### Pattern 4: Level, Elevated, and Inclined-Plane Projectiles
- **Spot it:** Launch speed $V_0$ and angle $\theta$; asks for $y_{\max}$, $T$, $R$, target height $y$, or range $R$ on slope $\beta$.
- **3-Minute Steps:**
  1. Split $V_{0x} = V_0\cos\alpha$ and $V_{0y} = V_0\sin\alpha$ ($\alpha$ from horizontal).
  2. **Level ground ($y = 0$):** $T = 2V_{0y}/g$, $y_{\max} = V_{0y}^2/(2g)$, $R = V_0^2\sin 2\alpha / g$.
  3. **Cliff / target at $(x, y)$:** Use $y = x\tan\alpha - \dfrac{gx^2}{2V_0^2\cos^2\alpha}$ with signed $y$ ($-h$ below launch), or solve the $y(t)$ quadratic for $T$ then $x = V_{0x}T$.
  4. **Incline $\beta$:** Convert slope angle $\theta_{\text{slope}}$ to $\alpha = \theta_{\text{slope}} \pm \beta$ if needed, then apply $R = \dfrac{2V_0^2\sin(\alpha \mp \beta)\cos\alpha}{g\cos^2\beta}$ ($-$ upslope, $+$ downslope).
- **Traps & conventions:** Using $t_{\text{peak}}$ instead of $2t_{\text{peak}}$ in $R = V_{0x}T$; confusing slope-referenced $\theta_{\text{slope}}$ with horizontal-referenced $\alpha$ on downslope problems; applying level $R = V_0^2\sin 2\theta / g$ when launch and landing heights differ.
- **Sanity check:** On a cliff drop, $R$ must exceed $V_0^2\sin 2\alpha / g$; upslope $R$ must be smaller than level $R$, and downslope $R$ larger.

### Pattern 5: Circular & Curvilinear Acceleration ($a_t$, $a_n$, $\omega$, $\alpha$)
- **Spot it:** Curved path of radius $r$ (or $\rho$) with speed $v$, speed changing at rate $dv/dt$, or $\text{rpm}$ / $\text{rad/s}$ acceleration.
- **3-Minute Steps:**
  1. Convert $\text{rpm}$ to $\text{rad/s}$ ($\omega = 2\pi N/60$) or $\text{km/h}$ to $\text{m/s}$.
  2. Compute $a_n = v^2/r = r\omega^2$ (always inward) and $a_t = dv/dt = r\alpha$ (along path).
  3. Total magnitude $a = \sqrt{a_t^2 + a_n^2}$; angle inward from tangent $\psi = \tan^{-1}(a_n/|a_t|)$.
- **Traps & conventions:** Using $a_t = V/t$ when $V_0 \neq 0$ (Capote p. 364 typo); forgetting to convert revolutions to radians ($\times 2\pi$) before using $s = r\theta$.
- **Sanity check:** Total $a$ must satisfy $a \ge \max(|a_t|, a_n)$.

### Pattern 6: Relative Velocity (Advancing Targets & Wind/Current Triangles)
- **Spot it:** River current, wind "from" or "toward" a compass bearing, or target moving during projectile flight.
- **3-Minute Steps:**
  1. Write $\mathbf{v}_{\text{obj}} = \mathbf{v}_{\text{obj/med}} + \mathbf{v}_{\text{med}}$ (boat/plane relative to water/air, plus water/air relative to ground).
  2. Flip "wind **from** bearing $\phi$" by $180^\circ$ to get the wind velocity vector **toward** $\phi + 180^\circ$.
  3. Resolve in $(E, N)$ or $(x, y)$ components (for compass bearings clockwise from North, $v_x = v\sin\phi$, $v_y = v\cos\phi$) and solve for the unknown speed or angle.
- **Traps & conventions:** Swapping $\sin$ and $\cos$ on compass bearings (compass angles measure from $+y$ North, not $+x$ East); forgetting to flip "blowing from" wind directions.
- **Sanity check:** With a tailwind component, ground speed exceeds airspeed; with a headwind component, ground speed is lower.

---

## Appendix A. Formula Sheet

### Vector Algebra

| Formula | Meaning | Units / Notes |
|---|---|---|
| $\mathbf{A} = A_x\hat{\mathbf{i}} + A_y\hat{\mathbf{j}} + A_z\hat{\mathbf{k}}$ | Rectangular component form | Same unit as magnitude $A$ |
| $A = \sqrt{A_x^2 + A_y^2 + A_z^2}$ | Magnitude of 3D vector | $\ge 0$ |
| $\hat{\mathbf{u}}_A = \mathbf{A}/|\mathbf{A}|$ | Unit vector along $\mathbf{A}$ | Dimensionless, $|\hat{\mathbf{u}}_A| = 1$ |
| $\cos\alpha = A_x/A,\ \cos\beta = A_y/A,\ \cos\gamma = A_z/A$ | Direction cosines | $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$ |
| $\|\mathbf{A}\pm\mathbf{B}\| = \sqrt{A^2 + B^2 \pm 2AB\cos\theta}$ | Resultant / difference of two vectors | $\theta$ = tail-to-tail angle |
| $\mathbf{A}\cdot\mathbf{B} = AB\cos\theta = A_xB_x + A_yB_y + A_zB_z$ | Dot (scalar) product | Scalar; $= 0$ if $\mathbf{A}\perp\mathbf{B}$ |
| $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = (\mathbf{A}\cdot\mathbf{B})/\|\mathbf{B}\|$ | Scalar projection of $\mathbf{A}$ onto $\mathbf{B}$ | Signed scalar |
| $\mathbf{A}\times\mathbf{B} = (A_yB_z - A_zB_y)\hat{\mathbf{i}} - (A_xB_z - A_zB_x)\hat{\mathbf{j}} + (A_xB_y - A_yB_x)\hat{\mathbf{k}}$ | Cross (vector) product | $\|\mathbf{A}\times\mathbf{B}\| = AB\sin\theta$, $\perp$ plane |
| $(\mathbf{A}\times\mathbf{B})\cdot\mathbf{C}$ | Scalar triple product | $\|\cdot\| =$ parallelepiped volume |

### 1D Rectilinear & Calculus Kinematics

| Formula | Meaning | Units / Notes |
|---|---|---|
| $v = dx/dt$ | Instantaneous velocity | $\text{m/s}$ ($\text{ft/s}$) |
| $a = dv/dt = d^2x/dt^2 = v\,dv/dx$ | Instantaneous acceleration | $\text{m/s}^2$ ($\text{ft/s}^2$) |
| $\Delta x = \int_{t_1}^{t_2} v\,dt,\quad d = \int_{t_1}^{t_2} \|v\|\,dt$ | Displacement vs. distance | Split at $v = 0$ roots for $d$ |
| $\Delta v = \int_{t_1}^{t_2} a\,dt$ | Velocity change from $a(t)$ | Area under $a$-$t$ curve |
| $v = v_0 + at$ | Velocity (constant $a$) | Signed $a$ |
| $\Delta x = v_0 t + \frac{1}{2}at^2 = \frac{1}{2}(v_0 + v)t$ | Displacement (constant $a$) | Check stopping time if braking |
| $v^2 = v_0^2 + 2a\,\Delta x$ | Time-free kinematic relation | Valid for constant $a$ |
| $g = 9.81\text{ m/s}^2 = 981\text{ cm/s}^2 = 32.2\text{ ft/s}^2$ | Standard gravity (free fall) | Always directed downward |

### 2D/3D Motion & Projectile Trajectories

| Formula | Meaning | Units / Notes |
|---|---|---|
| $\mathbf{r}(t) = x\hat{\mathbf{i}} + y\hat{\mathbf{j}} + z\hat{\mathbf{k}}$, $\mathbf{v} = d\mathbf{r}/dt$, $\mathbf{a} = d\mathbf{v}/dt$ | Vector position, velocity, acceleration | $t$ in $\text{s}$; trig in rad |
| $V_{0x} = V_0\cos\theta$, $V_{0y} = V_0\sin\theta$ | Initial velocity components | $\theta$ above horizontal |
| $x = (V_0\cos\theta)t$, $y = (V_0\sin\theta)t - \frac{1}{2}gt^2$ | Projectile coordinates | Origin at launch point |
| $y = x\tan\theta - \dfrac{gx^2}{2V_0^2\cos^2\theta}$ | General trajectory equation | $y > 0$ above, $y < 0$ below launch |
| $t_{\text{peak}} = \dfrac{V_0\sin\theta}{g}$, $y_{\max} = \dfrac{(V_0\sin\theta)^2}{2g}$ | Peak time and maximum height | Above launch elevation |
| $T = \dfrac{2V_0\sin\theta}{g}$, $R = \dfrac{V_0^2\sin 2\theta}{g}$ | Level-ground flight time and range | Max $R$ at $\theta = 45^\circ$ |
| $R_{\text{up/down}} = \dfrac{2V_0^2\sin(\alpha \mp \beta)\cos\alpha}{g\cos^2\beta}$ | Slant range on incline $\beta$ | $\alpha$ from horizontal ($-$ up, $+$ down) |

### Curvilinear, Circular & Relative Motion

| Formula | Meaning | Units / Notes |
|---|---|---|
| $a_t = dv/dt = r\alpha$ | Tangential acceleration | Changes speed |
| $a_n = v^2/\rho = r\omega^2$ | Normal (centripetal) acceleration | Always inward; changes direction |
| $a = \sqrt{a_t^2 + a_n^2}$ | Total acceleration magnitude | $\text{m/s}^2$ ($\text{ft/s}^2$) |
| $s = r\theta$, $v = r\omega$, $\omega = 2\pi N/60$ | Linear–angular relations | $\theta$ in $\text{rad}$, $N$ in $\text{rpm}$ |
| $\omega_f = \omega_0 + \alpha t$, $\theta = \omega_0 t + \frac{1}{2}\alpha t^2$, $\omega_f^2 = \omega_0^2 + 2\alpha\theta$ | Constant angular acceleration | $\alpha$ in $\text{rad/s}^2$ |
| $\mathbf{v}_A = \mathbf{v}_B + \mathbf{v}_{A/B}$, $\mathbf{v}_{A/B} = \mathbf{v}_A - \mathbf{v}_B$ | Relative velocity | $\mathbf{v}_A = \mathbf{v}_{A/W} + \mathbf{v}_W$ |

---

## Appendix B. Board Traps

1. **Vector subtraction sign and order:** $\mathbf{A} - \mathbf{B} \neq \mathbf{B} - \mathbf{A}$; reversing order flips the vector by $180^\circ$ (Capote p. 338 misprints `A - B = A - B`)[^capote-sub].
2. **Quadrant error in $\tan^{-1}(R_y/R_x)$:** Calculators return angles only in $(-90^\circ, +90^\circ)$. If $R_x < 0$ (Quadrant II or III), add $180^\circ$ to the calculator output[^capote-tan].
3. **Compass bearing vs. mathematical angle:** Standard math angles measure counterclockwise from $+x$ (East), so $v_x = v\cos\theta$. Compass bearings ($\text{N}\,\theta\,\text{E}$) measure clockwise from $+y$ (North), so $v_x = v\sin\theta$ and $v_y = v\cos\theta$.
4. **Wind "from" vs. "toward":** A wind blowing *from* the NW ($315^\circ$) travels *toward* the SE ($135^\circ$). Always use the *toward* direction in $\mathbf{v}_{\text{ground}} = \mathbf{v}_{\text{air}} + \mathbf{v}_{\text{wind}}$.
5. **Degree vs. radian mode in calculus kinematics:** When differentiating or evaluating $\mathbf{r}(t) = (2\sin t)\hat{\mathbf{i}} + (4\cos t)\hat{\mathbf{j}}$, $t$ is in radians; evaluating $\sin(\pi)$ in Degree mode gives $\sin(3.1416^\circ)$ instead of $0$.
6. **Braking past the stopping time:** In deceleration problems asking "how far in $t$ seconds?", check $t_{\text{stop}} = v_0/|a|$ first. If $t > t_{\text{stop}}$, the object stops at $t_{\text{stop}}$ and stays stopped.
7. **Distance vs. displacement when velocity reverses:** Total distance is $\int |v|\,dt$, not $|\int v\,dt|$. Always check for roots of $v(t) = 0$ inside the time interval.
8. **Zero velocity vs. zero acceleration at peak height:** At the apex of a vertical throw ($v_y = 0$), acceleration is still $g$ downward, never zero *(Lesson 14, slide 143)*.
9. **Time to peak vs. total flight time:** $t_{\text{peak}} = V_0\sin\theta / g$ is half the level-ground flight time; plugging $t_{\text{peak}}$ into $R = V_{0x}t$ gives half the range ($R/2$), not $R$[^capote-t].
10. **Level-range formula on elevated targets:** $R = V_0^2\sin 2\theta / g$ holds **only** when launch and landing elevations are equal ($y = 0$). Cliff shots require the full trajectory equation or solving the quadratic in $t$ with $y = -h$.
11. **Inclined-plane angle reference ($\alpha$ vs. $\theta_{\text{slope}}$):** Capote's $R = 2V_0^2\sin\theta\cos(\theta \mp \beta)/(g\cos^2\beta)$ requires $\theta$ measured from the **incline**, whereas horizontal-angle problems give $\alpha$ from the **horizontal**[^capote-incline].
12. **Tangential acceleration typo ($a_t = V/t$) and uniform circular acceleration:** Tangential acceleration is $a_t = dv/dt = r\alpha$, not $V/t$ (Capote p. 364)[^capote-at]; even when $a_t = 0$ (constant speed), normal acceleration $a_n = v^2/r$ is nonzero.

---

## Appendix C. Source Index

### Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13

| Page | Title / Topic | Mapped Section | Notes |
|---|---|---|---|
| 337 | Mechanics branches; Scalar & Vector quantities | Section 1 | Kinematics vs. kinetics; scalar/vector examples |
| 338 | Vector operations; 3D vector in space | Sections 1.1–1.3 | Misprints `A - B = A - B` and `z B_z` footnoted |
| 339 | — | Not used (not in prepared page range) | Between pp. 338 and 340 |
| 340 | Geometric addition; Analytical component method | Section 1.2, Example 1 | Misprint `ΣFx` on second sum row footnoted |
| 341 | Direction of resultant; Static force definitions | Section 1.2 | Force systems deferred to Statics / Pack 3 |
| 342–343 | Coplanar & non-coplanar force resultants; direction cosines | Section 1.2 | Direction cosines used; `tan θ = ΣFx/ΣFy` swap noted |
| 344–355 | Friction, centroids, moments of inertia | Not used (Statics / Pack 3–5) | Outside kinematics scope |
| 356 | C.1 Dynamics (Kinematics): Rectilinear motion | Section 2.2 | Uniform motion & uniform acceleration equations |
| 357 | Free falling body | Section 2.2, Example 5 | Standard $g$ values and sign rules |
| 358 | 2D Kinematics (Projectile); maximum height | Section 3.1 | Misprint `V_o cos θ - 1/2 g t^2` footnoted |
| 359 | Peak time, range, general trajectory equation | Section 3.1 | Overloaded $t$, `(±) y`, and `θ = 0°` note footnoted |
| 360 | Range on inclined plane $\beta$; Rotational motion | Sections 3.2, 4.1 | Angle reference ($\alpha$ vs. $\theta_{\text{slope}}$) clarified |
| 361 | Rotational equations; Linear-angular relations; Newton's 1st Law | Section 4.1 | Newton's laws deferred to Pack 3 |
| 362 | Newton's 2nd, 3rd Laws, Universal Gravitation | Not used (Pack 3) | Dynamics / kinetics scope |
| 363 | D'Alembert's Principle; Normal centripetal acceleration $a_n$ | Section 4 | $a_n = v^2/r = r\omega^2$ used; D'Alembert to Pack 3 |
| 364 | Tangential acceleration $a_t$; Conical pendulum | Section 4 | Misprint $a_t = V/t$ footnoted; pendulum to Pack 3 |

### Lesson 14 Physics Deck & Lesson 13 Mechanics Deck (Selected Slides)

| Source & Slide | Topic | Mapped Section | Notes |
|---|---|---|---|
| Lesson 14, slide 9 | Free fall as constant acceleration | Section 2.2 | Quick fact |
| Lesson 14, slides 60–61, 64 | Scalar vs. vector identification | Section 1 | Acceleration, mass, and direction check |
| Lesson 14, slide 62 | Definition of a vector segment | Section 1 | Length, direction, and sense |
| Lesson 14, slide 63 | Scalar product = dot product | Section 1.3 | Definition block |
| Lesson 14, slide 65 | Vector difference via negative vector | Section 1.1 | $\mathbf{A} - \mathbf{B} = \mathbf{A} + (-\mathbf{B})$ |
| Lesson 14, slides 66–67 | Speed vs. velocity definitions | Section 2 | Distance/time vs. displacement/time |
| Lesson 14, slide 138 | Projectile range dependencies | Section 3.1 | Depends on $V_0$ and $\theta$ (not weight) |
| Lesson 14, slide 139 | Effect of air resistance on trajectory | Section 3.1 | Decreases speed, height, and range |
| Lesson 14, slides 140–142 | Range formula, time of flight, parabolic path | Section 3.1 | Core projectile relations |
| Lesson 14, slide 143 | Vertical throw acceleration (up vs. down) | Section 2.2, Trap 8 | Equal constant $g$ throughout |
| Lesson 14, slides 145–146 | Terminal speed and falling in air | Section 2.2 | Drag increases with speed up to terminal speed |
| Lesson 13, slide 9 | Maximizing horizontal projectile range | Section 3.1 | $\theta = 45^\circ$ ($\tan\theta = 1$) footnoted |

[^capote-sub]: Capote & Mandawe p. 338 prints `2. Subtraction: A - B = A - B`, a typographical tautology. Vector subtraction is non-commutative and is defined by adding the opposite vector: $\mathbf{A} - \mathbf{B} = \mathbf{A} + (-\mathbf{B}) = -(\mathbf{B} - \mathbf{A})$. *(Capote & Mandawe p. 338)*

[^capote-kvec]: The 3D space diagram on Capote & Mandawe p. 338 labels vector $\mathbf{B}$ as `B = i B_x + j B_y + z B_z`. The third unit vector is $\mathbf{k}$ (along the $z$-axis), not $z$: $\mathbf{B} = B_x\hat{\mathbf{i}} + B_y\hat{\mathbf{j}} + B_z\hat{\mathbf{k}}$. *(Capote & Mandawe p. 338)*

[^capote-fy]: On Capote & Mandawe p. 340, the second summation line under the resultant formula prints `ΣFx = Ay + By + (- Cy)`, where `ΣFx` appears in place of `ΣFy`. The correct vertical sum is $\Sigma F_y = A_y + B_y + (-C_y)$. *(Capote & Mandawe p. 340)*

[^capote-tan]: Capote & Mandawe p. 341 gives $\theta = \tan^{-1}(\Sigma F_y / \Sigma F_x)$ without noting quadrant correction when $\Sigma F_x < 0$; additionally, p. 342 prints $\tan\theta = \Sigma F_x / \Sigma F_y$ (measuring $\theta$ from the vertical axis without labeling $\theta$ on the adjacent sketch). Always state the reference axis and use $\operatorname{atan2}(R_y, R_x)$. *(Capote & Mandawe pp. 341–342)*

[^capote-sign]: Capote & Mandawe pp. 356–357 write $\pm a$ and $\pm g$ in the kinematic formulas, taking $+$ when speeding up (or moving downward) and $-$ when slowing down (or moving upward). That convention works only if a single unidirectional phase is analyzed; a signed coordinate axis with fixed $+a$ (and $a_y = -g$ for $+y$ upward) handles upward-then-downward flight in a single equation without splitting phases. *(Capote & Mandawe pp. 356–357)*

[^capote-ymax]: Capote & Mandawe p. 358 Equation 7 prints `y_max = (V_o sin θ)^2 / (2g) = V_o cos θ - 1/2 g t^2`. The right-hand side contains two misprints: `V_o cos θ` should be `(V_o sin θ)t` (vertical component, not horizontal, multiplied by time $t = V_0\sin\theta / g$). *(Capote & Mandawe p. 358)*

[^capote-t]: Capote & Mandawe p. 359 uses the same symbol $t$ for both time to peak ($t = V_0\sin\theta/g$) and total time of flight in $R = (V_0\cos\theta)t$. It also prints `(±) y = x tan θ - g x^2/(2 V_o^2 cos^2 θ)` (where putting a minus sign on the LHS while setting $y < 0$ would double-negate) and `when θ = 0°; then y = y_max` (which should refer to the local flight-path angle $\theta_{\text{path}} = 0^\circ$ at the apex, not launch angle $\theta = 0^\circ$). *(Capote & Mandawe p. 359)*

[^capote-incline]: Capote & Mandawe p. 360 prints $R = 2V_0^2\sin\theta\cos(\theta + \beta)/(g\cos^2\beta)$ upslope and $R = 2V_0^2\sin\theta\cos(\theta - \beta)/(g\cos^2\beta)$ downslope, with a note to substitute $x = R\cos\beta,\ y = R\sin\beta$. Both formulas hold only when $\theta$ is measured from the **inclined plane** (even though the downslope sketch draws the $\theta$ arc near the horizontal), and downslope substitution uses $y = -R\sin\beta$. *(Capote & Mandawe p. 360)*

[^capote-at]: Capote & Mandawe p. 364 prints `a_t = V / t = r α` and describes `a_t` as `tangential (centrifugal) acceleration`. The correct relation is $a_t = dV/dt = r\alpha$ (or $(V_f - V_0)/t$ when constant); $V/t$ holds only from rest ($V_0 = 0$), and centrifugal acceleration is radial outward rather than tangential. *(Capote & Mandawe p. 364)*

[^deck-range-max]: Lesson 13, slide 9 prints choice D as `"The tangent function of the angle and velocity of trajectory must be equal to 1"`. The intended physical condition for maximum level-ground range is $\theta = 45^\circ$ (where $\tan\theta = 1$), independent of $V_0$; the phrase `"and velocity"` is a corrupted transcription in that reviewer deck. *(Lesson 13, slide 9)*
