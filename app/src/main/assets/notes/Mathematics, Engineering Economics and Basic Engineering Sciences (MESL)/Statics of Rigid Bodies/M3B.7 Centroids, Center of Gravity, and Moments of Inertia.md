---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Centroids & moments of inertia"
subtopic:
  - "Centroids — fundamentals"
  - "Centroids & moments of inertia"
board-subject: MESL
status: unread
sources:
  - "Hibbeler, R. C., Engineering Mechanics: Statics, 14th ed. (Prentice Hall, 2016), Ch. 9–10 (book pp. 465–580, PDF pp. 489–604)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 13 Physics - Mechanics (book pp. 350–355, PDF pp. 186–189)"
tags:
  - Centroids-and-moments-of-inertia
  - Centroids-fundamentals
  - Pappus-Guldinus
  - Hydrostatic-pressure
  - Parallel-axis-theorem
  - Mohrs-circle
  - Mass-moment-of-inertia
---

# Centroids, Center of Gravity, and Moments of Inertia

> [!abstract] Overview
> - **Section 1 (Center of gravity, center of mass, and centroids by integration):** parallel-force balance for $G$, mass center $C_m$, geometric centroid $C$, differential elements ($dL, dA, dV$), and integration examples *(Hibbeler Examples 9.1, 9.3, 9.4, 9.5, 9.6, 9.8)*.
> - **Section 2 (Composite bodies and Theorems of Pappus and Guldinus):** tabular centroid sums with negative cutouts, non-homogeneous assemblies, and surface area and volume of revolution *(Hibbeler Examples 9.10, 9.11, 9.12, 9.13; square-plus-semicircle board composite)*.
> - **Section 3 (General distributed loadings and hydrostatic fluid pressure):** pressure-volume equivalence, Pascal's law $p = \gamma z$, trapezoidal loading on constant-width walls, curved-wall component split ($F_h, F_v$), and $F_R = \gamma\bar{z}A$ *(Hibbeler Examples 9.14, 9.15, 9.16)*.
> - **Section 4 (Area moments of inertia, Parallel-Axis Theorem, product of inertia, and Mohr's Circle):** $I_x, I_y, J_O$, Steiner's transfer theorem, radius of gyration $k$, standard geometric shape table, composite beams, $I_{xy}$, principal axes, and Mohr's Circle *(Hibbeler Examples 10.1, 10.2, 10.4, 10.5, 10.6, 10.7, 10.8, 10.9; board rod and wheel shortcuts)*.
> - **Section 5 (Mass moment of inertia):** $I = \int r^2\,dm$, shell and disk elements, parallel-axis transfer $I = I_G + md^2$, mass radius of gyration, standard solid inertias, and composite rigid bodies *(Hibbeler Examples 10.10, 10.11, 10.12, 10.13)*.
> - **Review tools:** 7 folded self-checks (Section 6), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index).

**Sources.** Hibbeler, *Engineering Mechanics: Statics*, 14th ed. (2016), Chapter 9 *Center of Gravity and Centroid* (book pp. 465–527, PDF pp. 489–551) and Chapter 10 *Moments of Inertia* (book pp. 529–580, PDF pp. 553–604), cited as Hibbeler; and Capote & Mandawe, *Engineering Mathematics & Sciences*, Chapter 13 *Physics - Mechanics* (book pp. 350–355, PDF pp. 186–189), cited as Capote & Mandawe.

**How to read this pack.** Sections 1 and 2 establish first-moment locations ($\bar{x}, \bar{y}, \bar{z}$) by calculus and composite-part tables. Section 3 applies centroids directly to distributed loads and submerged gates. Sections 4 and 5 extend the method to second moments of area ($I_x, I_y, I_{xy}$, principal axes, Mohr's Circle) and second moments of mass ($I_m$). Worked examples follow each derivation, with every numerical step verified in Python.

**Assumed background.** Definite integration of polynomials, radicals, and trigonometric functions from [[M2A.3 Applications of Integration]]; force-moment equivalence from [[Statics- force systems & equilibrium]]; and rotational inertia and hydrostatic basics from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] and [[M2B.6 Fluid Mechanics (Physics Level)]]. Topic index links live in [[Centroids & moments of inertia]].

---

## 1. Center of gravity, center of mass, and centroids by integration

### 1.1 Physical definitions and when $G$, $C_m$, and $C$ coincide

Every rigid body consists of differential particles, each experiencing a downward gravitational weight $dW$. Because these weights form a parallel force system in a uniform gravitational field, their resultant equals the total body weight $W = \int dW$, acting through a single fixed point called the **center of gravity** $G$ *(Hibbeler, Sec. 9.1, pp. 465–466)*.

> [!info] Center of gravity ($G$), center of mass ($C_m$), and centroid ($C$)
> - **Center of gravity ($G$)** is the point through which the resultant weight of a body acts for any orientation in a uniform gravity field:
> $$\bar{x} = \frac{\int \tilde{x}\,dW}{\int dW}, \qquad \bar{y} = \frac{\int \tilde{y}\,dW}{\int dW}, \qquad \bar{z} = \frac{\int \tilde{z}\,dW}{\int dW}$$
> - **Center of mass ($C_m$)** is obtained by substituting $dW = g\,dm$ with constant $g$:
> $$\bar{x} = \frac{\int \tilde{x}\,dm}{\int dm}, \qquad \bar{y} = \frac{\int \tilde{y}\,dm}{\int dm}, \qquad \bar{z} = \frac{\int \tilde{z}\,dm}{\int dm}$$
> - **Centroid ($C$)** (also termed the **barycenter**) is the purely geometric center of a volume, area, or line obtained when density $\rho$ is constant ($dm = \rho\,dV$):
> $$\bar{x}_V = \frac{\int_V \tilde{x}\,dV}{\int_V dV}, \qquad \bar{x}_A = \frac{\int_A \tilde{x}\,dA}{\int_A dA}, \qquad \bar{x}_L = \frac{\int_L \tilde{x}\,dL}{\int_L dL}$$
> *(with matching expressions for $\bar{y}$ and $\bar{z}$)*
>
> Units: $\bar{x}, \bar{y}, \bar{z}$ in $\text{m}, \text{mm}, \text{ft}, \text{in.}$ *(Hibbeler, pp. 466–468)*

Here $\tilde{x}, \tilde{y}, \tilde{z}$ denote the coordinates of the **centroid of the differential element** itself, whereas $\bar{x}, \bar{y}, \bar{z}$ denote the coordinates of the centroid of the entire body. Keeping $\tilde{x}$ distinct from $\bar{x}$ prevents substitution errors when setting up vertical or horizontal strips *(Hibbeler, p. 466)*.

> [!tip] Quick fact
> - **$G$ vs. $C_m$ vs. $C$:** $G$ and $C_m$ coincide whenever the gravitational field $g$ is uniform over the body. Both coincide with the geometric centroid $C$ **only when the material is homogeneous** (constant $\rho$).
> - **Symmetry rule:** If a geometric object has an axis or plane of symmetry, its centroid $C$ lies on that axis or plane. If it has two planes of symmetry (such as a cone or cylinder), $C$ lies on their line of intersection *(Hibbeler, pp. 467, 469)*.
> - **Centroid outside the body:** A centroid need not lie on physical material; for a circular ring, L-angle, or hollow cylinder, $C$ sits in the open space at the geometric center *(Hibbeler, p. 469)*.
> - **Board definition:** An alternative board term for centroid is **barycenter**; the point from which a body can be suspended in any orientation without tending to rotate is the **center of gravity**.

### 1.2 Differential elements for lines, areas, and volumes

Single integration replaces double or triple integration whenever the differential element has finite extent in one or two dimensions and differential thickness in only one direction *(Hibbeler, pp. 467–470)*:

- **Line element ($dL$):** For a thin wire or curve $y = f(x)$, the arc length is $dL = \sqrt{(dx)^2 + (dy)^2}$, giving either $dL = \sqrt{1 + (dy/dx)^2}\,dx$ or $dL = \sqrt{(dx/dy)^2 + 1}\,dy$, with element centroid $(\tilde{x}, \tilde{y}) = (x, y)$. In polar coordinates for a circular arc of radius $R$, $dL = R\,d\theta$ and $(\tilde{x}, \tilde{y}) = (R\cos\theta, R\sin\theta)$ *(Hibbeler, pp. 468–469, 472)*.
- **Area element ($dA$):**
  - *Vertical strip ($dx$):* $dA = (y_U - y_L)\,dx$, with $\tilde{x} = x$ and $\tilde{y} = \frac{1}{2}(y_U + y_L)$ (reduces to $dA = y\,dx$ and $\tilde{y} = y/2$ when bounded below by $y = 0$).
  - *Horizontal strip ($dy$):* $dA = (x_R - x_L)\,dy$, with $\tilde{x} = \frac{1}{2}(x_R + x_L)$ and $\tilde{y} = y$.
  - *Polar sector ($d\theta$):* $dA = \frac{1}{2}R^2\,d\theta$ (a differential triangle of base $R\,d\theta$ and height $R$), with $\tilde{x} = \frac{2}{3}R\cos\theta$ and $\tilde{y} = \frac{2}{3}R\sin\theta$ *(Hibbeler, pp. 468, 474)*.
- **Volume element ($dV$):** For a solid of revolution about the $y$-axis (radius $r = z$ or $x$), a thin circular disk of thickness $dy$ has $dV = \pi r^2\,dy$ and $\tilde{y} = y$ *(Hibbeler, p. 467)*.

![[stat-7-01.png|540]]
*(a) Vertical differential strip on $y = x^2$ with element centroid $(x, y/2)$ and full-region centroid $C(0.75, 0.30)\ \text{m}$ (Hibbeler Ex. 9.5); (b) standard geometric centroids for a triangle, quarter circle, Parabola Type 1 spandrel, and Parabola Type 2 half-segment (Hibbeler inside cover; Capote & Mandawe pp. 352–355).*

> [!example] Worked Example 1. Centroid of a parabolic wire and a circular wire arc (Hibbeler Examples 9.1 & 9.2)
> **(a)** Locate the centroid $(\bar{x}, \bar{y})$ of the wire bent into the parabolic arc $x = y^2$ from $(0,0)$ to $(1\ \text{m}, 1\ \text{m})$ *(Hibbeler, Ex. 9.1, p. 471)*.  
> **(b)** Derive the centroid $(\bar{x}, \bar{y})$ of a quarter-circular wire arc of radius $R$ in the first quadrant *(Hibbeler, Ex. 9.2, p. 472)*.
>
> **Basis.** Apply $\bar{x} = \int \tilde{x}\,dL / \int dL$ and $\bar{y} = \int \tilde{y}\,dL / \int dL$ with $\tilde{x} = x, \tilde{y} = y$ in Cartesian form and $dL = R\,d\theta$ in polar form.
>
> **Part (a): Parabolic arc $x = y^2$ from $y = 0$ to $y = 1\ \text{m}$**
>
> **Step 1. Express $dL$ in terms of $y$ and $dy$**
> $$\frac{dx}{dy} = 2y \implies dL = \sqrt{\left(\frac{dx}{dy}\right)^2 + 1}\,dy = \sqrt{4y^2 + 1}\,dy$$
>
> **Step 2. Integrate total arc length and first moments**
> $$L = \int_{0}^{1\ \text{m}} \sqrt{4y^2 + 1}\,dy = 1.4789\ \text{m}$$
> $$\int_L \tilde{x}\,dL = \int_{0}^{1\ \text{m}} y^2\sqrt{4y^2 + 1}\,dy = 0.6063\ \text{m}^2$$
> $$\int_L \tilde{y}\,dL = \int_{0}^{1\ \text{m}} y\sqrt{4y^2 + 1}\,dy = \left[\frac{1}{12}(4y^2 + 1)^{3/2}\right]_{0}^{1\ \text{m}} = \frac{5\sqrt{5} - 1}{12} = 0.8484\ \text{m}^2$$
>
> **Step 3. Divide by total length $L$**
> $$\bar{x} = \frac{0.6063\ \text{m}^2}{1.4789\ \text{m}} = 0.410\ \text{m}$$
> $$\bar{y} = \frac{0.8484\ \text{m}^2}{1.4789\ \text{m}} = 0.574\ \text{m}$$
>
> **Part (b): Quarter-circular arc of radius $R$ ($0 \le \theta \le \pi/2$)**
>
> **Step 4. Substitute $dL = R\,d\theta$, $\tilde{x} = R\cos\theta$, $\tilde{y} = R\sin\theta$**
> $$\bar{x} = \frac{\int_{0}^{\pi/2} (R\cos\theta)(R\,d\theta)}{\int_{0}^{\pi/2} R\,d\theta} = \frac{R^2\left[\sin\theta\right]_{0}^{\pi/2}}{R(\pi/2)} = \frac{2R}{\pi}$$
> $$\bar{y} = \frac{\int_{0}^{\pi/2} (R\sin\theta)(R\,d\theta)}{\int_{0}^{\pi/2} R\,d\theta} = \frac{R^2\left[-\cos\theta\right]_{0}^{\pi/2}}{R(\pi/2)} = \frac{2R}{\pi}$$
>
> > [!success] Answer
> > (a) $\boxed{\bar{x} = 0.410\ \text{m},\; \bar{y} = 0.574\ \text{m}}$  
> > (b) $\boxed{\bar{x} = \bar{y} = \frac{2R}{\pi}}$

> [!example] Worked Example 2. Centroids of triangular, quarter-circular, parabolic, and semi-elliptical areas (Hibbeler Examples 9.3–9.6)
> **(a)** Find $\bar{y}$ from the base of a triangle of base $b$ and height $h$ *(Hibbeler, Ex. 9.3, p. 473)*.  
> **(b)** Locate $(\bar{x}, \bar{y})$ of a quarter-circular area of radius $R$ *(Hibbeler, Ex. 9.4, p. 474)*.  
> **(c)** Locate $(\bar{x}, \bar{y})$ of the area bounded by $y = x^2$, $x = 1\ \text{m}$, and $y = 0$ *(Hibbeler, Ex. 9.5, p. 475)*.  
> **(d)** Locate $(\bar{x}, \bar{y})$ of the upper semi-ellipse $\frac{x^2}{4} + y^2 = 1$ ($x, y$ in $\text{ft}$, $y \ge 0$) *(Hibbeler, Ex. 9.6, p. 476)*.
>
> **Basis.** Choose the single-strip or polar-sector element that minimizes algebraic complexity; verify that $\tilde{x}, \tilde{y}$ mark the element centroid.
>
> **Part (a): Triangle via horizontal strip $dy$**
> By similar triangles at height $y$, strip width is $x = \frac{b}{h}(h - y)$, so $dA = \frac{b}{h}(h - y)\,dy$ and $\tilde{y} = y$:
> $$\bar{y} = \frac{\int_{0}^{h} y\left[\frac{b}{h}(h - y)\right]dy}{\int_{0}^{h} \frac{b}{h}(h - y)\,dy} = \frac{\frac{b}{h}\left[\frac{1}{2}hy^2 - \frac{1}{3}y^3\right]_{0}^{h}}{\frac{1}{2}bh} = \frac{\frac{1}{6}bh^2}{\frac{1}{2}bh} = \frac{h}{3}$$
>
> **Part (b): Quarter circle via polar sector ($dA = \frac{1}{2}R^2\,d\theta$)**
> Using $\tilde{x} = \frac{2}{3}R\cos\theta$ and $\tilde{y} = \frac{2}{3}R\sin\theta$ (since the sector is a differential triangle):
> $$\bar{x} = \frac{\int_{0}^{\pi/2} \left(\frac{2}{3}R\cos\theta\right)\left(\frac{1}{2}R^2\,d\theta\right)}{\int_{0}^{\pi/2} \frac{1}{2}R^2\,d\theta} = \frac{\frac{2}{3}R\left[\sin\theta\right]_{0}^{\pi/2}}{\pi/2} = \frac{4R}{3\pi}$$
> By symmetry, $\bar{y} = \dfrac{4R}{3\pi}$.
>
> **Part (c): Parabolic spandrel $y = x^2$ ($0 \le x \le 1\ \text{m}$) via vertical strip $dx$**
> Element area $dA = y\,dx = x^2\,dx$ with $\tilde{x} = x$ and $\tilde{y} = y/2 = x^2/2$:
> $$A = \int_{0}^{1\ \text{m}} x^2\,dx = \frac{1}{3}\ \text{m}^2 = 0.3333\ \text{m}^2$$
> $$\bar{x} = \frac{\int_{0}^{1\ \text{m}} x(x^2)\,dx}{1/3\ \text{m}^2} = \frac{1/4\ \text{m}^3}{1/3\ \text{m}^2} = 0.75\ \text{m}$$
> $$\bar{y} = \frac{\int_{0}^{1\ \text{m}} (x^2/2)(x^2)\,dx}{1/3\ \text{m}^2} = \frac{1/10\ \text{m}^3}{1/3\ \text{m}^2} = 0.30\ \text{m}$$
> *(Horizontal-strip check: $dA = (1 - \sqrt{y})\,dy$, $\tilde{x} = (1 + \sqrt{y})/2$, $\tilde{y} = y$ gives $\int_0^1 \frac{1-y}{2}\,dy = 0.25\ \text{m}^3$ and $\bar{x} = 0.75\ \text{m}$.)*
>
> **Part (d): Semi-ellipse $x^2/4 + y^2 = 1$ ($a = 2\ \text{ft}, b = 1\ \text{ft}$)**
> By symmetry about the $y$-axis, $\bar{x} = 0$. Using a horizontal strip $dA = 2x\,dy = 4\sqrt{1 - y^2}\,dy$ with $\tilde{y} = y$:
> $$A = \int_{0}^{1\ \text{ft}} 4\sqrt{1 - y^2}\,dy = \pi\ \text{ft}^2$$
> $$\bar{y} = \frac{\int_{0}^{1\ \text{ft}} y\left(4\sqrt{1 - y^2}\right)dy}{\pi\ \text{ft}^2} = \frac{\left[-\frac{4}{3}(1 - y^2)^{3/2}\right]_{0}^{1\ \text{ft}}}{\pi\ \text{ft}^2} = \frac{4/3\ \text{ft}^3}{\pi\ \text{ft}^2} = \frac{4}{3\pi}\ \text{ft} \approx 0.424\ \text{ft}$$
>
> > [!success] Answer
> > (a) $\boxed{\bar{y} = \frac{h}{3}}$ from base  
> > (b) $\boxed{\bar{x} = \bar{y} = \frac{4R}{3\pi}}$  
> > (c) $\boxed{\bar{x} = 0.75\ \text{m},\; \bar{y} = 0.30\ \text{m}}$  
> > (d) $\boxed{\bar{x} = 0,\; \bar{y} = \frac{4}{3\pi}\ \text{ft} \approx 0.424\ \text{ft}}$

> [!example] Worked Example 3. Center of mass of a variable-density cylinder (Hibbeler Example 9.8)
> A solid cylinder of radius $R = 0.5\ \text{m}$ and height $h = 1\ \text{m}$ has a density that varies linearly with height $z$ from its base, $\rho = 200z\ \text{kg/m}^3$. Locate its center of mass $(\bar{x}, \bar{y}, \bar{z})$ *(Hibbeler, Ex. 9.8, p. 478)*.
>
> **Basis.** Use a thin circular disk slice of thickness $dz$ perpendicular to the $z$-axis so density $\rho(z)$ is uniform across each differential disk; $dm = \rho\,dV$.
>
> **Step 1. Apply material and geometric symmetry**
> Because $\rho$ depends only on $z$ and the cylinder is symmetric about the $z$-axis, $\bar{x} = \bar{y} = 0$.
>
> **Step 2. Formulate $dm$ and moment integral**
> $$dV = \pi(0.5\ \text{m})^2\,dz, \qquad \tilde{z} = z$$
> $$dm = \rho\,dV = (200z)\left[\pi(0.5)^2\,dz\right]$$
>
> **Step 3. Evaluate $\bar{z}$**
> $$\bar{z} = \frac{\int_{0}^{1\ \text{m}} z(200z)\pi(0.5)^2\,dz}{\int_{0}^{1\ \text{m}} (200z)\pi(0.5)^2\,dz} = \frac{\int_{0}^{1\ \text{m}} z^2\,dz}{\int_{0}^{1\ \text{m}} z\,dz} = \frac{1/3}{1/2} = \frac{2}{3}\ \text{m} \approx 0.667\ \text{m}$$
> *(Compare with a uniform-density cylinder, whose centroid is at $h/2 = 0.500\ \text{m}$; the heavier top pulls $C_m$ upward to $0.667\ \text{m}$.)*
>
> > [!success] Answer
> > $\boxed{\bar{x} = 0,\; \bar{y} = 0,\; \bar{z} = 0.667\ \text{m}}$

---

## 2. Composite bodies and the Theorems of Pappus and Guldinus

### 2.1 Composite-body summation and reference table

When a complex line, area, or volume decomposes into standard geometric shapes (rectangles, triangles, circles, cones, hemispheres), integration reduces to a discrete weighted average *(Hibbeler, Sec. 9.2, pp. 488–489; Capote & Mandawe, p. 350)*:

$$\bar{x} = \frac{\sum \tilde{x} W}{\sum W}, \qquad \bar{y} = \frac{\sum \tilde{y} W}{\sum W}, \qquad \bar{z} = \frac{\sum \tilde{z} W}{\sum W}$$

For homogeneous bodies, replace $W$ with $m$ (for non-uniform composite densities), $V$ (volume), $A$ (area), or $L$ (length). Cutouts, holes, or notches are entered as **negative** weights, areas, or volumes, with their corresponding moment products $\tilde{x}A$ or $\tilde{z}m$ keeping the algebraic sign of both the coordinate and the negative area *(Hibbeler, p. 489)*.

| Shape | Measure ($L$, $A$, or $V$) | Centroid Location from Reference | Source |
|---|---|---|---|
| **Circular arc** (half-angle $\theta$ rad from symmetry axis) | $L = 2r\theta$ | $\bar{x} = \dfrac{r\sin\theta}{\theta}$ ($\dfrac{2r}{\pi}$ for semicircle, $\dfrac{2r}{\pi}$ along $x$ and $y$ for quarter arc) | Hibbeler cover; Ex. 9.2 |
| **Triangle** (base $b$, altitude $h$) | $A = \dfrac{1}{2}bh$ | $\bar{y} = \dfrac{h}{3}$ from base | Capote & Mandawe p. 352 |
| **Rectangle** (base $b$, height $h$) | $A = bh$ | $\bar{x} = \dfrac{b}{2},\;\bar{y} = \dfrac{h}{2}$ from corner | Capote & Mandawe p. 353 |
| **Semicircle** (radius $r$) | $A = \dfrac{1}{2}\pi r^2$ | $\bar{y} = \dfrac{4r}{3\pi}$ from base diameter | Capote & Mandawe p. 353 |
| **Quarter circle** (radius $r$) | $A = \dfrac{1}{4}\pi r^2$ | $\bar{x} = \bar{y} = \dfrac{4r}{3\pi}$ from straight edges | Capote & Mandawe p. 354 |
| **Circular sector** (half-angle $\theta$ rad from symmetry axis) | $A = r^2\theta$ | $\bar{x} = \dfrac{2r\sin\theta}{3\theta}$ from center | Capote & Mandawe p. 354 |
| **Semi-ellipse** (base $2a$, height $b$) | $A = \dfrac{1}{2}\pi a b$ | $\bar{y} = \dfrac{4b}{3\pi}$ from major-axis base | Hibbeler Ex. 9.6 |
| **Parabola Type 1 (spandrel)** ($y = \frac{h}{b^2}x^2$, below curve) | $A = \dfrac{1}{3}bh$ | $\bar{x} = \dfrac{3}{4}b,\;\bar{y} = \dfrac{3}{10}h$ from vertex $(0,0)$ | Capote & Mandawe p. 355 |
| **Parabola Type 2 (half-segment)** (above $y = \frac{h}{b^2}x^2$, below $y = h$) | $A = \dfrac{2}{3}bh$ | $\bar{x} = \dfrac{3}{8}b,\;\bar{y} = \dfrac{3}{5}h$ from vertex $(0,0)$ | Capote & Mandawe p. 355 |
| **Right circular cone** (base radius $r$, height $h$) | $V = \dfrac{1}{3}\pi r^2 h$ | $\bar{z} = \dfrac{h}{4}$ from circular base | Hibbeler cover; Ex. 9.11 |
| **Hemisphere** (radius $r$) | $V = \dfrac{2}{3}\pi r^3$ | $\bar{z} = \dfrac{3}{8}r$ from flat circular face | Hibbeler cover; Ex. 9.11 |
| **Paraboloid of revolution** (base radius $r$, height $h$) | $V = \dfrac{1}{2}\pi r^2 h$ | $\bar{y} = \dfrac{2}{3}h$ from vertex ($\dfrac{1}{3}h$ from base) | Hibbeler Ex. 9.7 |

> [!tip] Quick fact
> - **Negative-area sign rule:** A hole of area $-A_h$ centered at negative coordinate $\tilde{x}_h < 0$ produces a **positive** first-moment term $\tilde{x}_h (-A_h) > 0$, which shifts the composite centroid away from the hole.
> - **Parabola Type 1 vs. Type 2:** The thin **spandrel** under $y = kx^2$ has $A = \frac{1}{3}bh$ and centroid $(\frac{3}{4}b, \frac{3}{10}h)$ from the vertex; the fuller **half-segment** inside the parabola has $A = \frac{2}{3}bh$ and centroid $(\frac{3}{8}b, \frac{3}{5}h)$ from the vertex *(Capote & Mandawe, p. 355)*.

![[stat-7-02.png|560]]
*(a) Composite plate of Hibbeler Example 9.10 decomposed into Triangle 1, Square 2, and negative Cutout 3 with resultant centroid $C(-0.348, 1.22)\ \text{ft}$; (b) generating profile and centroidal radii $\bar{r}$ rotated $2\pi$ about the $z$-axis in Hibbeler Example 9.13.*

> [!example] Worked Example 4. Composite plane area and composite-density 3D assembly (Hibbeler Examples 9.10 & 9.11 + board square-semicircle)
> **(a)** Locate the centroid $(\bar{x}, \bar{y})$ of the plate area in Fig. (a) above: right triangle from $(0,0)$ to $(3,0)$ to $(0,3)\ \text{ft}$, square from $(-3,0)$ to $(0,3)\ \text{ft}$, minus a $1\ \text{ft} \times 2\ \text{ft}$ cutout in the upper-left corner ($x \in [-3, -2]$, $y \in [1, 3]$) *(Hibbeler, Ex. 9.10, p. 491)*.  
> **(b)** Locate the center of mass $\bar{z}$ of an assembly made of a conical frustum of density $\rho_c = 8\ \text{Mg/m}^3$ (bottom radius $50\ \text{mm}$ at $z = 0$, top radius $25\ \text{mm}$ at $z = 100\ \text{mm}$, apex of full cone at $z = 200\ \text{mm}$), a bottom hemisphere of radius $50\ \text{mm}$ and density $\rho_h = 4\ \text{Mg/m}^3$ below $z = 0$, and a $25\text{-mm-radius}$ concentric cylindrical hole bored from $z = 0$ to $z = 100\ \text{mm}$ *(Hibbeler, Ex. 9.11, p. 492)*.  
> **(c)** Find the centroid $\bar{y}$ from the bottom of a $10\text{-in.}$ square surmounted by a semicircle of diameter $10\ \text{in.}$ *(Board composite pattern)*.
>
> **Basis.** Tabulate each positive and negative component with its signed centroid coordinate relative to the common origin, then divide $\sum \tilde{x}A$ (or $\sum \tilde{z}m$) by $\sum A$ (or $\sum m$).
>
> **Part (a): Composite plate area**
>
> | Segment | $A\ (\text{ft}^2)$ | $\tilde{x}\ (\text{ft})$ | $\tilde{y}\ (\text{ft})$ | $\tilde{x}A\ (\text{ft}^3)$ | $\tilde{y}A\ (\text{ft}^3)$ |
> |---|---|---|---|---|---|
> | 1 (Triangle) | $\frac{1}{2}(3\ \text{ft})(3\ \text{ft}) = 4.5$ | $+1.0$ | $+1.0$ | $+4.5$ | $+4.5$ |
> | 2 (Square) | $(3\ \text{ft})(3\ \text{ft}) = 9.0$ | $-1.5$ | $+1.5$ | $-13.5$ | $+13.5$ |
> | 3 (Cutout) | $-(1\ \text{ft})(2\ \text{ft}) = -2.0$ | $-2.5$ | $+2.0$ | $+5.0$ | $-4.0$ |
> | **Total** | $\sum A = 11.5$ | — | — | $\sum \tilde{x}A = -4.0$ | $\sum \tilde{y}A = 14.0$ |
>
> $$\bar{x} = \frac{\sum \tilde{x}A}{\sum A} = \frac{-4.0\ \text{ft}^3}{11.5\ \text{ft}^2} = -0.348\ \text{ft}$$
> $$\bar{y} = \frac{\sum \tilde{y}A}{\sum A} = \frac{14.0\ \text{ft}^3}{11.5\ \text{ft}^2} = 1.22\ \text{ft}$$
>
> **Part (b): Composite 3D assembly with differing densities**
> Convert densities using $1\ \text{Mg/m}^3 = 10^{-6}\ \text{kg/mm}^3$. By axial symmetry, $\bar{x} = \bar{y} = 0$. Decompose into full cone (1, $r = 50\ \text{mm}, h = 200\ \text{mm}$), hemisphere (2, $r = 50\ \text{mm}$ below $z = 0$), negative upper cone (3, $r = 25\ \text{mm}, h = 100\ \text{mm}$ starting at $z = 100\ \text{mm}$), and negative cylindrical hole (4, $r = 25\ \text{mm}, h = 100\ \text{mm}$):
>
> | Segment | Mass $m = \rho V\ (\text{kg})$ | $\tilde{z}\ (\text{mm})$ | $\tilde{z}m\ (\text{kg}\cdot\text{mm})$ |
> |---|---|---|---|
> | 1 (Full cone) | $(8\times 10^{-6}\ \text{kg/mm}^3)\left[\frac{1}{3}\pi(50\ \text{mm})^2(200\ \text{mm})\right] = 4.1888$ | $\frac{200\ \text{mm}}{4} = 50.00$ | $+209.440$ |
> | 2 (Hemisphere) | $(4\times 10^{-6}\ \text{kg/mm}^3)\left[\frac{2}{3}\pi(50\ \text{mm})^3\right] = 1.0472$ | $-\frac{3}{8}(50\ \text{mm}) = -18.75$ | $-19.635$ |
> | 3 (Top cone cut) | $-(8\times 10^{-6}\ \text{kg/mm}^3)\left[\frac{1}{3}\pi(25\ \text{mm})^2(100\ \text{mm})\right] = -0.5236$ | $100 + \frac{100}{4} = 125.00$ | $-65.450$ |
> | 4 (Cylinder hole) | $-(8\times 10^{-6}\ \text{kg/mm}^3)\left[\pi(25\ \text{mm})^2(100\ \text{mm})\right] = -1.5708$ | $50.00$ | $-78.540$ |
> | **Total** | $\sum m = 3.1416$ | — | $\sum \tilde{z}m = 45.815$ |
>
> $$\bar{z} = \frac{\sum \tilde{z}m}{\sum m} = \frac{45.815\ \text{kg}\cdot\text{mm}}{3.1416\ \text{kg}} = 14.58\ \text{mm} \approx 14.6\ \text{mm}$$
>
> **Part (c): $10\text{-in.}$ square surmounted by a $5\text{-in.}$ radius semicircle**
> $$A_1 = (10\ \text{in.})(10\ \text{in.}) = 100.0\ \text{in.}^2, \qquad \tilde{y}_1 = \frac{10\ \text{in.}}{2} = 5.00\ \text{in.}$$
> $$A_2 = \frac{1}{2}\pi(5\ \text{in.})^2 = 39.2699\ \text{in.}^2, \qquad \tilde{y}_2 = 10\ \text{in.} + \frac{4(5\ \text{in.})}{3\pi} = 12.1221\ \text{in.}$$
> $$\bar{y} = \frac{(100.0\ \text{in.}^2)(5.00\ \text{in.}) + (39.2699\ \text{in.}^2)(12.1221\ \text{in.})}{100.0\ \text{in.}^2 + 39.2699\ \text{in.}^2} = \frac{976.033\ \text{in.}^3}{139.270\ \text{in.}^2} = 7.01\ \text{in.}$$
>
> > [!success] Answer
> > (a) $\boxed{\bar{x} = -0.348\ \text{ft},\; \bar{y} = 1.22\ \text{ft}}$  
> > (b) $\boxed{\bar{x} = \bar{y} = 0,\; \bar{z} = 14.6\ \text{mm}}$  
> > (c) $\boxed{\bar{y} = 7.01\ \text{in.} \approx 7.0\ \text{in.}}$ from the bottom

### 2.2 Theorems of Pappus and Guldinus

Revolving a plane curve or plane area through an angle $\theta$ (in radians, $\theta \le 2\pi$) about a **non-intersecting coplanar axis** sweeps out a surface area or volume of revolution proportional to the arc traveled by its centroid *(Hibbeler, Sec. 9.3, pp. 502–503)*.

> [!info] First and Second Theorems of Pappus and Guldinus
> - **First Theorem (Surface Area of Revolution):** The area of a surface of revolution equals the length $L$ of the generating plane curve multiplied by the distance $\theta\bar{r}$ traveled by the curve's centroid:
> $$A = \theta\,\bar{r}\,L = \theta\sum (\bar{r}_i L_i)$$
> - **Second Theorem (Volume of Revolution):** The volume of a body of revolution equals the generating plane area $A$ multiplied by the distance $\theta\bar{r}$ traveled by the area's centroid:
> $$V = \theta\,\bar{r}\,A = \theta\sum (\bar{r}_i A_i)$$
>
> Units: $A$ in $\text{m}^2, \text{in.}^2$; $V$ in $\text{m}^3, \text{in.}^3$; $\theta$ in $\text{rad}$ ($\theta = 2\pi$ for a full revolution); $\bar{r} \ge 0$ perpendicular distance from axis of revolution to centroid *(Hibbeler, pp. 502–503)*.

> [!tip] Quick fact
> - **Non-intersecting axis condition:** The axis of revolution must not cut across the interior of the generating curve or area (touching an edge or vertex is allowed). If a line crosses the region, split the region or take only one side.
> - **Sphere verification (Hibbeler Ex. 9.12):** Revolving a semicircular arc ($L = \pi R$, $\bar{r} = 2R/\pi$) through $2\pi$ gives $A = 2\pi(2R/\pi)(\pi R) = 4\pi R^2$; revolving a semicircular area ($A = \frac{1}{2}\pi R^2$, $\bar{r} = 4R/(3\pi)$) gives $V = 2\pi\left(\frac{4R}{3\pi}\right)\left(\frac{1}{2}\pi R^2\right) = \frac{4}{3}\pi R^3$.
> - **Oblique-axis shortcut:** For revolution about a slanted line $ax + by + c = 0$ (covered with calculus applications in [[M2A.3 Applications of Integration]]), compute $\bar{r} = \frac{|a\bar{x} + b\bar{y} + c|}{\sqrt{a^2 + b^2}}$ directly rather than rotating axes.

> [!example] Worked Example 5. Surface area and volume of a composite revolved profile (Hibbeler Example 9.13)
> Determine the total surface area and volume of the solid generated by revolving the closed profile in Fig. (b) above ($r \in [2.5, 3.5]\ \text{in.}$, bottom at $z = 0$, inner vertical wall height $2\ \text{in.}$, slanted top from $(2.5, 2)$ to $(3.5, 3)$, outer vertical wall height $3\ \text{in.}$) through $360^\circ$ ($\theta = 2\pi$) about the $z$-axis *(Hibbeler, Ex. 9.13, p. 505)*.
>
> **Basis.** Sum $\bar{r}L$ over the four bounding line segments for total surface area $A$, and sum $\bar{r}A$ over the rectangle and right triangle for volume $V$.
>
> **Step 1. Compute total surface area ($A = 2\pi\sum\bar{r}_i L_i$)**
> The four perimeter segments have lengths and centroidal radii: inner wall $L_1 = 2\ \text{in.}$ at $\bar{r}_1 = 2.5\ \text{in.}$; slanted top $L_2 = \sqrt{(1\ \text{in.})^2 + (1\ \text{in.})^2} = \sqrt{2}\ \text{in.}$ at $\bar{r}_2 = 3.0\ \text{in.}$; outer wall $L_3 = 3\ \text{in.}$ at $\bar{r}_3 = 3.5\ \text{in.}$; bottom edge $L_4 = 1\ \text{in.}$ at $\bar{r}_4 = 3.0\ \text{in.}$:
> $$A = 2\pi\left[(2.5\ \text{in.})(2\ \text{in.}) + (3.0\ \text{in.})(\sqrt{2}\ \text{in.}) + (3.5\ \text{in.})(3\ \text{in.}) + (3.0\ \text{in.})(1\ \text{in.})\right]$$
> $$A = 2\pi(5.000 + 4.2426 + 10.500 + 3.000)\ \text{in.}^2 = 2\pi(22.7426\ \text{in.}^2) = 142.9\ \text{in.}^2 \approx 143\ \text{in.}^2$$
>
> **Step 2. Compute volume ($V = 2\pi\sum\bar{r}_i A_i$)**
> Divide the cross-section into a $1\ \text{in.} \times 2\ \text{in.}$ rectangle ($\bar{r}_1 = 3.0\ \text{in.}$) and a $1\ \text{in.} \times 1\ \text{in.}$ right triangle ($\bar{r}_2 = 2.5 + \frac{2}{3}(1) = 3.1667\ \text{in.}$):
> $$V = 2\pi\left[(3.1667\ \text{in.})\left(\frac{1}{2}(1\ \text{in.})(1\ \text{in.})\right) + (3.0\ \text{in.})\left((1\ \text{in.})(2\ \text{in.})\right)\right]$$
> $$V = 2\pi(1.5833 + 6.0000)\ \text{in.}^3 = 2\pi(7.5833\ \text{in.}^3) = 47.65\ \text{in.}^3 \approx 47.6\ \text{in.}^3$$
>
> > [!success] Answer
> > $\boxed{A = 143\ \text{in.}^2,\quad V = 47.6\ \text{in.}^3}$

---

## 3. General distributed loadings and hydrostatic fluid pressure

### 3.1 Resultant of a general surface pressure $p(x, y)$

When a flat plate is subjected to a distributed surface pressure $p = p(x, y)$ ($\text{Pa} = \text{N/m}^2$ or $\text{lb/ft}^2$), the differential force on $dA$ is $dF = p(x, y)\,dA = dV$, where $dV$ is a differential volume element under the 3D loading surface $p(x, y)$. Integrating over the plate area shows that **the resultant force magnitude equals the total volume under the loading diagram, and its line of action passes through the centroid of that loading volume** *(Hibbeler, Sec. 9.4, p. 511)*:

$$F_R = \int_A p(x, y)\,dA = \int_V dV = V, \qquad \bar{x} = \frac{\int_V x\,dV}{\int_V dV}, \qquad \bar{y} = \frac{\int_V y\,dV}{\int_V dV}$$

### 3.2 Hydrostatic fluid pressure on flat and curved submerged surfaces

By Pascal's law, an incompressible stationary liquid of specific weight $\gamma = \rho g$ produces isotropic gauge pressure increasing linearly with vertical depth $z$ below the free surface *(Hibbeler, Sec. 9.5, p. 512)*:

$$p = \gamma z = \rho g z$$

> [!info] Hydrostatic resultant on a flat plate ($F_R$) and center of pressure ($P$)
> For any submerged flat plate of area $A$ whose centroid $C'$ lies at vertical depth $\bar{z}$ below the free liquid surface:
> $$F_R = \gamma\,\bar{z}\,A$$
> The resultant force acts normal to the plate at the **center of pressure** $P$, which is the projection of the pressure-volume centroid onto the plate. Because pressure increases with depth, **$P$ always lies deeper than the plate centroid $C'$** (coinciding with $C'$ only for a horizontal plate, where pressure is uniform) *(Hibbeler, pp. 513–515)*.

- **Flat plate of constant width $b$:** Reduce the 3D pressure volume to a 2D distributed load $w(z) = b p(z) = b\gamma z$ ($\text{kN/m}$ or $\text{lb/ft}$). Over an inclined or vertical span $L$ between depths $z_1$ and $z_2$, the trapezoidal load diagram splits neatly into a rectangle ($w_1$) and a triangle ($w_2 - w_1$), or uses the trapezoidal centroid formula $h = \frac{1}{3}\left(\frac{2w_1 + w_2}{w_1 + w_2}\right)L$ measured upward from the deeper end *(Hibbeler, pp. 513, 516)*.
- **Curved plate of constant width $b$:** Do not integrate changing normal directions directly. Isolate the liquid block bounded by the curved surface, a vertical plane, and a horizontal plane *(Hibbeler, p. 514)*:
  - **Horizontal component $F_h$:** equals the hydrostatic force on the **vertical projection** of the curved surface.
  - **Vertical component $F_v$:** equals the resultant of the uniform horizontal-plane pressure force plus (or minus) the **weight of the enclosed liquid block** $W_f = \gamma b (\text{Area})$.
  - **Resultant:** $F_R = \sqrt{F_h^2 + F_v^2}$, with its line of action found by summing moments $\sum M$ of the components about a convenient point.

> [!note] Water unit-weight conventions (Textbook vs. Philippine Board)
> Hibbeler uses $\gamma_w = 9810\ \text{N/m}^3 = 9.81\ \text{kN/m}^3$ ($\rho_w = 1000\ \text{kg/m}^3$, $g = 9.81\ \text{m/s}^2$) in SI and $\gamma_w = 62.4\ \text{lb/ft}^3$ in English units *(Hibbeler, p. 512)*. Philippine ME board problems frequently use $\gamma_w = 9.81\ \text{kN/m}^3$ (or $9.8066\ \text{kN/m}^3$) when forces are requested in $\text{kN}$, and $\gamma_w = 1000\ \text{kgf/m}^3$ when forces are requested in $\text{kg}$ ($\text{kgf}$). Always check the target force unit before multiplying by $g$.

![[stat-7-03.png|560]]
*(a) Trapezoidal pressure loading on the vertical plate $AB$ of Hibbeler Example 9.14 showing plate centroid $C'$ at $3.50\ \text{m}$ depth and center of pressure $h = 1.29\ \text{m}$ above $B$; (b) horizontal pressure prism $F_h$ and liquid-block weight $F_v$ on the parabolic seawall of Hibbeler Example 9.15.*

> [!example] Worked Example 6. Hydrostatic force on vertical rectangular, curved parabolic, and triangular submerged gates (Hibbeler Examples 9.14–9.16)
> **(a)** Find the magnitude and location (above $B$) of the resultant hydrostatic force on a submerged vertical rectangular plate $AB$ of height $L = 3\ \text{m}$ and width $b = 1.5\ \text{m}$, with top edge $A$ at $2\ \text{m}$ depth and bottom edge $B$ at $5\ \text{m}$ depth ($\rho_w = 1000\ \text{kg/m}^3$) *(Hibbeler, Ex. 9.14, p. 516)*.[^hibbeler-914]  
> **(b)** A $5\text{-m-long}$ parabolic seawall rises $3\ \text{m}$ above its toe $B$ over a $1\text{-m}$ horizontal curve to crest $A$ at the water surface ($\rho_w = 1020\ \text{kg/m}^3$). Find the resultant hydrostatic force $F_R$ *(Hibbeler, Ex. 9.15, p. 517)*.  
> **(c)** A water trough has symmetric triangular end plates $1\ \text{m}$ wide at the water surface ($z = 0$) and $1\ \text{m}$ deep ($z = 1\ \text{m}$ vertex at bottom), with $\rho_w = 1000\ \text{kg/m}^3$. Find $F_R$ and its depth $\bar{z}_P$ by integration and verify with $F_R = \gamma\bar{z}A$ *(Hibbeler, Ex. 9.16, p. 518)*.
>
> **Basis.** Take $g = 9.81\ \text{m/s}^2$; apply trapezoidal decomposition in (a), horizontal/vertical liquid-block equilibrium in (b), and strip integration plus centroid check in (c).
>
> **Part (a): Vertical rectangular plate $AB$**
>
> **Step 1. Compute pressures and linear load intensities**
> $$p_A = (1000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(2\ \text{m}) = 19.62\ \text{kPa} \implies w_A = (1.5\ \text{m})(19.62\ \text{kPa}) = 29.43\ \text{kN/m}$$
> $$p_B = (1000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(5\ \text{m}) = 49.05\ \text{kPa} \implies w_B = (1.5\ \text{m})(49.05\ \text{kPa}) = 73.575\ \text{kN/m}$$
>
> **Step 2. Resultant force and center of pressure above $B$**
> $$F_R = \frac{1}{2}(3\ \text{m})(29.43 + 73.575\ \text{kN/m}) = 154.5\ \text{kN}$$
> *(Check via $F_R = \gamma\bar{z}A = (9.81\ \text{kN/m}^3)(3.5\ \text{m})(3\ \text{m}\times 1.5\ \text{m}) = 154.5\ \text{kN}$.)*
> $$h = \frac{1}{3}\left(\frac{2(29.43\ \text{kN/m}) + 73.575\ \text{kN/m}}{29.43 + 73.575\ \text{kN/m}}\right)(3\ \text{m}) = 1.286\ \text{m} \approx 1.29\ \text{m above } B$$
>
> **Part (b): Curved parabolic seawall ($b = 5\ \text{m}$, $\rho_w = 1020\ \text{kg/m}^3$)**
>
> **Step 3. Horizontal pressure force on vertical projection $BC$ ($3\ \text{m}$ high)**
> $$p_B = (1020\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(3\ \text{m}) = 30.019\ \text{kPa} \implies w_B = (5\ \text{m})(30.019\ \text{kPa}) = 150.09\ \text{kN/m}$$
> $$F_h = \frac{1}{2}(3\ \text{m})(150.09\ \text{kN/m}) = 225.14\ \text{kN}$$
>
> **Step 4. Vertical weight of water block $ABC$ ($A_{\text{spandrel}} = \frac{1}{3}(1\ \text{m})(3\ \text{m}) = 1.0\ \text{m}^2$)**
> $$F_v = (1020\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(5\ \text{m})\left[\frac{1}{3}(1\ \text{m})(3\ \text{m})\right] = 50.03\ \text{kN}$$
> $$F_R = \sqrt{(225.14\ \text{kN})^2 + (50.03\ \text{kN})^2} = 230.6\ \text{kN} \approx 231\ \text{kN}$$
>
> **Part (c): Triangular trough end plate**
>
> **Step 5. Integrate horizontal strip $dA = 2x\,dz$ where $x = 0.5(1 - z)$ for $z \in [0, 1\ \text{m}]$**
> $$F_R = \int_{0}^{1\ \text{m}} (9810\ \text{N/m}^3)\,z\,\left[2\cdot 0.5(1 - z)\right]dz = 9810\int_{0}^{1\ \text{m}} (z - z^2)\,dz = 9810\left(\frac{1}{2} - \frac{1}{3}\right) = 1635\ \text{N} = 1.635\ \text{kN}$$
> *(Check via $F_R = \gamma\bar{z}A = (9.81\ \text{kN/m}^3)(1/3\ \text{m})(0.5\ \text{m}^2) = 1.635\ \text{kN}$.)*
> $$\bar{z}_P = \frac{\int_{0}^{1\ \text{m}} z\left[9810 z(1 - z)\right]dz}{1635\ \text{N}} = \frac{9810\left(\frac{1}{3} - \frac{1}{4}\right)}{1635} = \frac{817.5}{1635} = 0.500\ \text{m}$$
>
> > [!success] Answer
> > (a) $\boxed{F_R = 154.5\ \text{kN}}$ acting at $\boxed{h = 1.29\ \text{m}}$ above $B$  
> > (b) $\boxed{F_R = 231\ \text{kN}}$  
> > (c) $\boxed{F_R = 1.64\ \text{kN}}$ at $\boxed{\bar{x}_P = 0,\; \bar{z}_P = 0.500\ \text{m}}$

---

## 4. Area moments of inertia, Parallel-Axis Theorem, product of inertia, and Mohr's Circle

### 4.1 Definitions, Parallel-Axis Theorem, and radius of gyration

Just as linear hydrostatic pressure produces a moment $\int \gamma y^2\,dA$ about the surface line, elastic beam bending and column buckling depend on the **second moment of area** (area moment of inertia) *(Hibbeler, Sec. 10.1–10.3, pp. 529–531)*.

> [!info] Area moments of inertia ($I_x, I_y$), polar moment ($J_O$), and radius of gyration ($k$)
> - **Rectangular and polar area moments of inertia:**
> $$I_x = \int_A y^2\,dA, \qquad I_y = \int_A x^2\,dA, \qquad J_O = \int_A r^2\,dA = I_x + I_y$$
> - **Parallel-Axis Theorem (Steiner's Theorem):** transfers inertia **from a centroidal axis** ($x', y'$) to a parallel axis separated by perpendicular distance $d_y$ or $d_x$:
> $$I_x = \bar{I}_{x'} + A d_y^2, \qquad I_y = \bar{I}_{y'} + A d_x^2, \qquad J_O = \bar{J}_C + A d^2$$
> - **Radius of gyration:** distance $k$ from an axis at which the entire area $A$ could be concentrated as a thin strip without changing $I$:
> $$k_x = \sqrt{\frac{I_x}{A}}, \qquad k_y = \sqrt{\frac{I_y}{A}}, \qquad k_O = \sqrt{\frac{J_O}{A}}$$
>
> Units: $I_x, I_y, J_O$ in $\text{m}^4, \text{mm}^4, \text{ft}^4, \text{in.}^4$ (always positive); $k$ in $\text{m}, \text{mm}, \text{ft}, \text{in.}$ *(Hibbeler, pp. 530–531; Capote & Mandawe, p. 352)*.

> [!tip] Quick fact
> - **Always start at the centroidal axis:** The term $A d^2$ transfers *only* between a **centroidal** axis and a parallel axis—never directly between two non-centroidal axes. To go from axis 1 to axis 2, first subtract $A d_1^2$ to recover $\bar{I}$, then add $A d_2^2$.
> - **Minimum inertia property:** Because $A d^2 \ge 0$, the centroidal moment of inertia $\bar{I}$ is strictly the **minimum** moment of inertia among all parallel axes in that direction.
> - **Board wheel & rod shortcuts:** For a thin-walled annular wheel (neglecting arms/hub) of outside diameter $D_o$ and inside diameter $D_i$, $I_z = \frac{\pi}{32}(D_o^4 - D_i^4)$ and $A = \frac{\pi}{4}(D_o^2 - D_i^2)$ give the polar radius of gyration $k_O = \sqrt{\frac{D_o^2 + D_i^2}{8}}$; for bending about a **diametral** axis ($I_x = \frac{\pi}{64}(D_o^4 - D_i^4)$), $k_x = \sqrt{\frac{D_o^2 + D_i^2}{16}}$ *(see Worked Example 8c)*.

### 4.2 Centroidal and base area moments of inertia of common shapes

Every standard formula below was verified by integration in Python against Hibbeler (inside cover) and Capote & Mandawe *(pp. 352–355)*:

| Shape | Centroidal $\bar{I}_{x'}, \bar{I}_{y'}$ | Reference / Base $I_x, I_y$ | Source |
|---|---|---|---|
| **Rectangle** (width $b$, height $h$) | $\bar{I}_{x'} = \dfrac{bh^3}{12},\;\bar{I}_{y'} = \dfrac{hb^3}{12}$ | $I_{x,\text{base}} = \dfrac{bh^3}{3},\;I_{y,\text{edge}} = \dfrac{hb^3}{3}$ | Hibbeler Ex. 10.1; C&M p. 353 |
| **Triangle** (base $b$, altitude $h$) | $\bar{I}_{x'} = \dfrac{bh^3}{36}$ | $I_{x,\text{base}} = \dfrac{bh^3}{12},\;I_{x,\text{apex}} = \dfrac{bh^3}{4}$ | Capote & Mandawe p. 352 |
| **Circle** (radius $r$, diameter $d$) | $\bar{I}_x = \bar{I}_y = \dfrac{\pi r^4}{4} = \dfrac{\pi d^4}{64}$ | $\bar{J}_C = \dfrac{\pi r^4}{2} = \dfrac{\pi d^4}{32}$ | Hibbeler Ex. 10.3; C&M p. 353 |
| **Semicircle** (radius $r$, flat base on $x$-axis) | $\bar{I}_{x'} = \left(\dfrac{\pi}{8} - \dfrac{8}{9\pi}\right)r^4 \approx 0.1098 r^4$ | $I_x = I_y = \dfrac{\pi r^4}{8}$ | Capote & Mandawe p. 353 |
| **Quarter circle** (radius $r$, edges on $x, y$) | $\bar{I}_{x'} = \bar{I}_{y'} = \left(\dfrac{\pi}{16} - \dfrac{4}{9\pi}\right)r^4 \approx 0.0549 r^4$ | $I_x = I_y = \dfrac{\pi r^4}{16}$ | Capote & Mandawe p. 354 |
| **Circular sector** (half-angle $\theta$ rad from $x$-axis) | $I_y$ shifted via $\bar{x} = \frac{2r\sin\theta}{3\theta}$ | $I_x = \dfrac{r^4}{4}\left(\theta - \dfrac{\sin 2\theta}{2}\right),\;I_y = \dfrac{r^4}{4}\left(\theta + \dfrac{\sin 2\theta}{2}\right)$ | Capote & Mandawe p. 354 |
| **Ellipse** ($x$-semi-axis $a$, $y$-semi-axis $b$) | $\bar{I}_x = \dfrac{\pi a b^3}{4},\;\bar{I}_y = \dfrac{\pi a^3 b}{4}$ | $\bar{J}_C = \dfrac{\pi a b}{4}(a^2 + b^2)$ | Capote & Mandawe p. 355 |
| **Parabola Type 1** (spandrel, $A = \frac{1}{3}bh$) | Shift via $(\frac{3}{4}b, \frac{3}{10}h)$ | $I_x = \dfrac{bh^3}{21},\;I_y = \dfrac{b^3 h}{5}$ | Capote & Mandawe p. 355 |
| **Parabola Type 2** (half-segment, $A = \frac{2}{3}bh$) | Shift via $(\frac{3}{8}b, \frac{3}{5}h)$ | $I_x = \dfrac{2bh^3}{7},\;I_y = \dfrac{2b^3 h}{15}$ | Capote & Mandawe p. 355 |

> [!example] Worked Example 7. Moments of inertia by integration (Hibbeler Examples 10.1, 10.2 & 10.3)
> **(a)** Derive $\bar{I}_{x'}$, base inertia $I_{x_b}$, and centroidal polar inertia $\bar{J}_C$ for a rectangle of base $b$ and height $h$ *(Hibbeler, Ex. 10.1, p. 533)*.  
> **(b)** Compute $I_x$ for the area bounded by $y^2 = 400x$, $x = 100\ \text{mm}$, and $y = 0$ ($0 \le y \le 200\ \text{mm}$) *(Hibbeler, Ex. 10.2, p. 534)*.  
> **(c)** Derive $I_x$ for a circle of radius $a$ centered at the origin *(Hibbeler, Ex. 10.3, p. 535)*.
>
> **Basis.** Use a strip parallel to the target axis (Case 1) so all points on the strip share the same distance $y$ from the $x$-axis; verify (b) with a perpendicular strip (Case 2) using $dI_x = \frac{1}{3}y^3\,dx$.
>
> **Part (a): Rectangle ($b \times h$)**
> Horizontal strip $dA = b\,dy'$ at distance $y'$ from $x'$:
> $$\bar{I}_{x'} = \int_{-h/2}^{h/2} y'^2 (b\,dy') = b\left[\frac{y'^3}{3}\right]_{-h/2}^{h/2} = \frac{1}{12}bh^3$$
> Transfer to base $x_b$ ($d_y = h/2$):
> $$I_{x_b} = \frac{1}{12}bh^3 + (bh)\left(\frac{h}{2}\right)^2 = \frac{1}{3}bh^3$$
> Interchanging $b$ and $h$ gives $\bar{I}_{y'} = \frac{1}{12}hb^3$, so:
> $$\bar{J}_C = \bar{I}_{x'} + \bar{I}_{y'} = \frac{1}{12}bh(h^2 + b^2)$$
>
> **Part (b): Parabolic spandrel $y^2 = 400x$ ($0 \le x \le 100\ \text{mm}, 0 \le y \le 200\ \text{mm}$)**
> Horizontal strip $dA = (100 - x)\,dy = \left(100 - \frac{y^2}{400}\right)dy$:
> $$I_x = \int_{0}^{200\ \text{mm}} y^2\left(100 - \frac{y^2}{400}\right)dy = \left[\frac{100y^3}{3} - \frac{y^5}{2000}\right]_{0}^{200\ \text{mm}}$$
> $$I_x = \frac{100(8\times 10^6)}{3} - \frac{3.2\times 10^{11}}{2000} = (266.67 - 160.00)\times 10^6 = 106.7\times 10^6\ \text{mm}^4 \approx 107\times 10^6\ \text{mm}^4$$
> *(Case 2 check with vertical strip $dA = y\,dx$: $I_x = \int_0^{100} \frac{1}{3}(400x)^{3/2}\,dx = \frac{8000}{3}\cdot\frac{2}{5}(100)^{5/2} = 106.7\times 10^6\ \text{mm}^4$.)*
>
> **Part (c): Circular area $x^2 + y^2 = a^2$**
> Horizontal strip $dA = 2x\,dy = 2\sqrt{a^2 - y^2}\,dy$:
> $$I_x = \int_{-a}^{a} 2y^2\sqrt{a^2 - y^2}\,dy = \frac{\pi a^4}{4}$$
> *(Substitution $y = a\sin\theta$, $dy = a\cos\theta\,d\theta$ yields $2a^4\int_{-\pi/2}^{\pi/2}\sin^2\theta\cos^2\theta\,d\theta = \frac{1}{2}a^4\int_{-\pi/2}^{\pi/2}\sin^2(2\theta)\,d\theta = \frac{\pi a^4}{4}$.)*
>
> > [!success] Answer
> > (a) $\boxed{\bar{I}_{x'} = \frac{1}{12}bh^3,\; I_{x_b} = \frac{1}{3}bh^3,\; \bar{J}_C = \frac{1}{12}bh(h^2+b^2)}$  
> > (b) $\boxed{I_x = 107\times 10^6\ \text{mm}^4}$  
> > (c) $\boxed{I_x = \frac{\pi a^4}{4}}$

> [!example] Worked Example 8. Composite area moments of inertia and board radius-of-gyration problems (Hibbeler Example 10.4 + board rod & wheel)
> **(a)** Find $I_x$ of a $100\ \text{mm} \times 150\ \text{mm}$ rectangle standing on the $x$-axis ($y \in [0, 150\ \text{mm}]$) with a circular hole of radius $25\ \text{mm}$ centered at $y = 75\ \text{mm}$ *(Hibbeler, Ex. 10.4, p. 541)*.  
> **(b)** Find the moment of inertia, in $\text{in.}^4$, of a rod $\frac{1}{4}\ \text{in.}$ in diameter and $14\ \text{in.}$ long *(Board pattern: `MDSP IBONG #276`)*.  
> **(c)** A wheel has outside diameter $D_o = 1\ \text{m}$ and inside diameter $D_i = 0.75\ \text{m}$. Neglecting arms and hub, find its diametral radius of gyration *(Board pattern: `MDSP IBONG #282`)*.
>
> **Basis.** Apply $I_x = \sum (\bar{I}_{x'} + A d_y^2)$ subtracting holes in (a); use cross-sectional area inertia in (b)–(c).
>
> **Part (a): Perforated rectangle about $x$-axis**
> $$I_{x,\text{rect}} = \frac{1}{12}(100\ \text{mm})(150\ \text{mm})^3 + (100\ \text{mm})(150\ \text{mm})(75\ \text{mm})^2 = (28.125 + 84.375)\times 10^6 = 112.500\times 10^6\ \text{mm}^4$$
> $$I_{x,\text{hole}} = \frac{1}{4}\pi(25\ \text{mm})^4 + \pi(25\ \text{mm})^2(75\ \text{mm})^2 = (0.3068 + 11.0447)\times 10^6 = 11.352\times 10^6\ \text{mm}^4$$
> $$I_x = 112.500\times 10^6 - 11.352\times 10^6 = 101.15\times 10^6\ \text{mm}^4 \approx 101\times 10^6\ \text{mm}^4$$
>
> **Part (b): Circular rod ($d = 0.25\ \text{in.}$, $L = 14\ \text{in.}$)**
> Because the target unit is $\text{in.}^4$, the problem asks for the **cross-sectional bending moment of inertia** (the $14\ \text{in.}$ length is unused):
> $$I = \frac{\pi d^4}{64} = \frac{\pi (0.25\ \text{in.})^4}{64} = 1.917\times 10^{-4}\ \text{in.}^4$$
>
> **Part (c): Annular wheel ($D_o = 1\ \text{m}, D_i = 0.75\ \text{m}$)**
> Using $I_x = \frac{\pi}{64}(D_o^4 - D_i^4)$ and $A = \frac{\pi}{4}(D_o^2 - D_i^2)$:
> $$k_x = \sqrt{\frac{I_x}{A}} = \sqrt{\frac{(D_o^2 - D_i^2)(D_o^2 + D_i^2)/64}{(D_o^2 - D_i^2)/4}} = \sqrt{\frac{D_o^2 + D_i^2}{16}} = \sqrt{\frac{(1.0\ \text{m})^2 + (0.75\ \text{m})^2}{16}} = 0.3125\ \text{m}$$
>
> > [!success] Answer
> > (a) $\boxed{I_x = 101\times 10^6\ \text{mm}^4}$  
> > (b) $\boxed{I = 1.917\times 10^{-4}\ \text{in.}^4}$  
> > (c) $\boxed{k_x = 0.3125\ \text{m}}$

### 4.3 Product of inertia ($I_{xy}$), principal axes, and Mohr's Circle

Unlike $I_x$ and $I_y$, the **product of inertia** $I_{xy}$ measures asymmetry across the coordinate axes and can be positive, negative, or zero *(Hibbeler, Sec. 10.5–10.7, pp. 548–557)*.

> [!info] Product of inertia ($I_{xy}$), axis rotation, and principal moments ($I_{\max,\min}$)
> - **Product of inertia:**
> $$I_{xy} = \int_A xy\,dA, \qquad I_{xy} = \bar{I}_{x'y'} + A d_x d_y$$
> *(If **either** $x$ or $y$ is an axis of symmetry of the area, $I_{xy} = 0$. Always preserve the algebraic signs of $d_x = \bar{x}$ and $d_y = \bar{y}$.)*
> - **Inclined axes ($u, v$ rotated counterclockwise by $\theta$ from $x, y$):**
> $$I_u = \frac{I_x + I_y}{2} + \frac{I_x - I_y}{2}\cos 2\theta - I_{xy}\sin 2\theta, \qquad I_{uv} = \frac{I_x - I_y}{2}\sin 2\theta + I_{xy}\cos 2\theta$$
> - **Principal axes ($\theta_p$) and principal moments of inertia ($I_{\max}, I_{\min}$):**
> $$\tan 2\theta_p = \frac{-I_{xy}}{(I_x - I_y)/2}, \qquad I_{\max,\min} = \frac{I_x + I_y}{2} \pm \sqrt{\left(\frac{I_x - I_y}{2}\right)^2 + I_{xy}^2}$$
> *(On the principal axes, $I_{uv} = 0$. Any axis of symmetry is automatically a principal axis.)*
> - **Mohr's Circle:** Plot $I$ horizontally and $I_{xy}$ vertically; center $O = \left(\frac{I_x + I_y}{2}, 0\right)$, reference point $A = (I_x, I_{xy})$, and radius $R = \sqrt{\left(\frac{I_x - I_y}{2}\right)^2 + I_{xy}^2}$. Rotating the radius from $OA$ to the $+I$ axis through angle $2\theta_{p1}$ (CCW or CW) rotates the physical $x$-axis to the $I_{\max}$ ($u$) axis through $\theta_{p1}$ in the **same rotational sense** *(Hibbeler, pp. 555–557)*.

> [!note] Right-triangle product of inertia sign rule
> For a right triangle of base $b$ and height $h$ with legs parallel to $x$ and $y$, the magnitude of the centroidal product of inertia is always $|\bar{I}_{x'y'}| = \frac{b^2 h^2}{72}$. Its sign is **positive** ($+\frac{b^2 h^2}{72}$) when the right angle sits at $(b, 0)$ or $(0, h)$ (as in Hibbeler Example 10.6, where $I_{xy} = \frac{b^2 h^2}{8}$ about the origin at the acute tip), and **negative** ($-\frac{b^2 h^2}{72}$) when the right angle sits at $(0, 0)$ or $(b, h)$ (giving $I_{xy} = +\frac{b^2 h^2}{24}$ about the legs).

![[stat-7-04.png|560]]
*(a) Z-section of Hibbeler Examples 10.5, 10.7, and 10.8 decomposed into rectangles $A, B, D$ with principal axes $u, v$ rotated $57.1^\circ$ CCW; (b) Mohr's Circle (Hibbeler Example 10.9) plotting $O(4.25, 0)$, reference point $A(2.90, -3.00)$, radius $R = 3.29$, and principal moments $I_{\min} = 0.960$ and $I_{\max} = 7.54\ (\times 10^9\ \text{mm}^4)$.*

> [!example] Worked Example 9. Complete Z-section analysis: $I_x$, $I_y$, $I_{xy}$, principal moments, and Mohr's Circle (Hibbeler Examples 10.5, 10.7, 10.8 & 10.9)
> The symmetric Z-section in Fig. (a) above consists of a horizontal web $B$ ($600\ \text{mm} \times 100\ \text{mm}$ centered at origin $C$) and two vertical flanges $A$ (top left, $100\ \text{mm} \times 300\ \text{mm}$, centroid at $(-250\ \text{mm}, +200\ \text{mm})$) and $D$ (bottom right, $100\ \text{mm} \times 300\ \text{mm}$, centroid at $(+250\ \text{mm}, -200\ \text{mm})$). Determine: **(a)** $I_x$ and $I_y$ about the centroidal $x, y$ axes; **(b)** product of inertia $I_{xy}$; and **(c)** principal moments $I_{\max}, I_{\min}$ and principal-axis angles $\theta_{p1}, \theta_{p2}$ via both equations and Mohr's Circle *(Hibbeler, Ex. 10.5, 10.7, 10.8, 10.9, pp. 542, 551, 554, 557)*.
>
> **Basis.** Each component rectangle is symmetric about its own centroid, so $\bar{I}_{x'y'} = 0$ for every part; apply $I = \bar{I} + Ad^2$ and $I_{xy} = 0 + A d_x d_y$ with signed offsets.
>
> **Step 1. Compute $I_x$ and $I_y$ (Example 10.5)**
> For flange $A$ ($b = 100\ \text{mm}, h = 300\ \text{mm}, A_A = 30{,}000\ \text{mm}^2, d_y = 200\ \text{mm}, d_x = -250\ \text{mm}$), and identically for flange $D$:
> $$I_{x,A} = I_{x,D} = \frac{1}{12}(100\ \text{mm})(300\ \text{mm})^3 + (30{,}000\ \text{mm}^2)(200\ \text{mm})^2 = (0.225 + 1.200)\times 10^9 = 1.425\times 10^9\ \text{mm}^4$$
> $$I_{y,A} = I_{y,D} = \frac{1}{12}(300\ \text{mm})(100\ \text{mm})^3 + (30{,}000\ \text{mm}^2)(-250\ \text{mm})^2 = (0.025 + 1.875)\times 10^9 = 1.900\times 10^9\ \text{mm}^4$$
> For web $B$ ($b = 600\ \text{mm}, h = 100\ \text{mm}, d_x = d_y = 0$):
> $$I_{x,B} = \frac{1}{12}(600\ \text{mm})(100\ \text{mm})^3 = 0.050\times 10^9\ \text{mm}^4, \qquad I_{y,B} = \frac{1}{12}(100\ \text{mm})(600\ \text{mm})^3 = 1.800\times 10^9\ \text{mm}^4$$
> Summing the three parts:
> $$I_x = 2(1.425\times 10^9) + 0.050\times 10^9 = 2.90\times 10^9\ \text{mm}^4$$
> $$I_y = 2(1.900\times 10^9) + 1.800\times 10^9 = 5.60\times 10^9\ \text{mm}^4$$
>
> **Step 2. Compute product of inertia $I_{xy}$ (Example 10.7)**
> $$I_{xy,A} = 0 + (30{,}000\ \text{mm}^2)(-250\ \text{mm})(+200\ \text{mm}) = -1.50\times 10^9\ \text{mm}^4$$
> $$I_{xy,B} = 0 + 0 = 0$$
> $$I_{xy,D} = 0 + (30{,}000\ \text{mm}^2)(+250\ \text{mm})(-200\ \text{mm}) = -1.50\times 10^9\ \text{mm}^4$$
> $$I_{xy} = -1.50\times 10^9 + 0 - 1.50\times 10^9 = -3.00\times 10^9\ \text{mm}^4$$
>
> **Step 3. Mohr's Circle center, radius, and principal moments (Examples 10.8 & 10.9)**
> $$a = \frac{I_x + I_y}{2} = \frac{2.90\times 10^9 + 5.60\times 10^9}{2} = 4.25\times 10^9\ \text{mm}^4$$
> $$R = \sqrt{\left(\frac{2.90\times 10^9 - 5.60\times 10^9}{2}\right)^2 + (-3.00\times 10^9)^2} = \sqrt{(-1.35)^2 + (-3.00)^2}\times 10^9 = 3.2898\times 10^9\ \text{mm}^4$$
> $$I_{\max} = a + R = (4.25 + 3.2898)\times 10^9 = 7.54\times 10^9\ \text{mm}^4$$
> $$I_{\min} = a - R = (4.25 - 3.2898)\times 10^9 = 0.960\times 10^9\ \text{mm}^4$$
>
> **Step 4. Principal axis orientation**
> On Mohr's Circle in Fig. (b), $A(2.90, -3.00)$ lies in the lower-left quadrant relative to center $O(4.25, 0)$ (horizontal leg $1.35$, vertical leg $3.00$). Rotating CCW from $OA$ to the $+I$ axis ($I_{\max}$) sweeps:
> $$2\theta_{p1} = 180^\circ - \sin^{-1}\left(\frac{3.00}{3.2898}\right) = 180^\circ - 65.77^\circ = 114.23^\circ\ \text{CCW} \implies \theta_{p1} = +57.1^\circ\ \text{CCW}$$
> The minor principal axis ($I_{\min}$) lies $90^\circ$ away at $\theta_{p2} = 57.1^\circ - 90^\circ = -32.9^\circ$ (CW).
> *(Sanity check: $I_{\max} + I_{\min} = 7.54 + 0.960 = 8.50\times 10^9\ \text{mm}^4 = I_x + I_y$, and $u$ lies within $45^\circ$ of the $y$-axis because $I_y > I_x$.)*
>
> > [!success] Answer
> > (a) $\boxed{I_x = 2.90\times 10^9\ \text{mm}^4,\; I_y = 5.60\times 10^9\ \text{mm}^4}$  
> > (b) $\boxed{I_{xy} = -3.00\times 10^9\ \text{mm}^4}$  
> > (c) $\boxed{I_{\max} = 7.54\times 10^9\ \text{mm}^4\ (\theta_{p1} = 57.1^\circ\ \text{CCW}),\; I_{\min} = 0.960\times 10^9\ \text{mm}^4\ (\theta_{p2} = -32.9^\circ)}$

---

## 5. Mass moment of inertia

### 5.1 Integration by shells and disks, Parallel-Axis Theorem, and standard solids

The **mass moment of inertia** $I_m$ (often written simply $I$) measures a rigid body's resistance to angular acceleration about a specified rotation axis *(Hibbeler, Sec. 10.8, pp. 563–568)*:

> [!info] Mass moment of inertia ($I$), Parallel-Axis Theorem, and mass radius of gyration ($k$)
> - **Integral definition:**
> $$I = \int_m r^2\,dm = \int_V r^2 \rho\,dV$$
> - **Parallel-Axis Theorem (from mass-center axis $G$ to parallel axis at distance $d$):**
> $$I = I_G + m d^2$$
> - **Mass radius of gyration:**
> $$I = m k^2 \implies k = \sqrt{\frac{I}{m}}$$
>
> Units: $\text{kg}\cdot\text{m}^2$ (SI); $\text{slug}\cdot\text{ft}^2 = \text{lb}_f\cdot\text{ft}\cdot\text{s}^2$ (English, where $m = W/g$ with $g = 32.2\ \text{ft/s}^2$ or $32.174\ \text{ft/s}^2$) *(Hibbeler, pp. 563, 567–568)*.

For axially symmetric solids, single integration uses either:
- **Shell element** (radius $r$, height $h$, thickness $dr$): all mass lies at the same distance $r$ from the symmetry axis, so $dI = r^2\,dm = \rho(2\pi r h\,dr)r^2$ *(Hibbeler, pp. 564–565)*.
- **Disk element** (radius $R(z)$, thickness $dz$): points do not share one radius, so apply the cylinder formula $dI = \frac{1}{2}(dm)R(z)^2 = \frac{1}{2}\rho\pi R(z)^4\,dz$ before integrating *(Hibbeler, pp. 564, 566)*.

| Homogeneous Rigid Body (mass $m$) | Axis Location | Mass Moment of Inertia $I$ |
|---|---|---|
| **Slender rod** (length $L$) | Through center $G$, $\perp$ rod | $\dfrac{1}{12}mL^2$ |
| **Slender rod** (length $L$) | Through end $O$, $\perp$ rod | $\dfrac{1}{3}mL^2$ |
| **Thin rectangular plate** ($a \times b$) | Through $G$, $\perp$ plate | $\dfrac{1}{12}m(a^2 + b^2)$ |
| **Solid cylinder / circular disk** (radius $R$) | Central longitudinal axis $z$ | $\dfrac{1}{2}mR^2$ |
| **Solid cylinder** (radius $R$, length $L$) | Central transverse axis through $G$ | $\dfrac{1}{12}m(3R^2 + L^2)$ |
| **Thin hoop / cylindrical shell** (radius $R$) | Central axis $z$ | $mR^2$ |
| **Hollow cylinder / annular disk** ($R_i, R_o$) | Central axis $z$ | $\dfrac{1}{2}m(R_o^2 + R_i^2)$ |
| **Solid sphere** (radius $R$) | Any diameter through $G$ | $\dfrac{2}{5}mR^2$ |
| **Hemisphere** (radius $R$) | Symmetry axis or base diameter | $\dfrac{2}{5}mR^2$ |
| **Right circular cone** (base radius $R$, height $h$) | Symmetry axis $z$ | $\dfrac{3}{10}mR^2$ |

*(Hibbeler, inside cover & Sec. 10.8, pp. 565–570; [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]])*

> [!tip] Quick fact
> - **Mass $m$ from weight $W$ in English problems:** Never plug $W$ in $\text{lb}_f$ directly as mass $m$. Divide $m = W/g$ ($g = 32.2\ \text{ft/s}^2$ in Hibbeler; $32.174\ \text{ft/s}^2$ in strict board tables) so that $I$ has units $\text{slug}\cdot\text{ft}^2$.
> - **Area vs. mass units:** Area inertia ($I_x$, in $\text{mm}^4$ or $\text{in.}^4$) and mass inertia ($I_m$, in $\text{kg}\cdot\text{m}^2$ or $\text{slug}\cdot\text{ft}^2$) obey parallel formulas, and for a flat plate of uniform thickness $t$ and density $\rho$, $I_{\text{mass}} = \rho t\,J_{\text{area}}$.

![[stat-7-05.png|560]]
*(a) Perforated circular steel plate pinned at rim point $O$ ($r_d = 0.25\ \text{m}, r_h = 0.125\ \text{m}, d = 0.25\ \text{m}$) in Hibbeler Example 10.12; (b) two-rod T-pendulum pinned at $O$ showing individual rod centers and composite mass center $G$ at $\bar{y} = 1.50\ \text{ft}$ in Hibbeler Example 10.13.*

> [!example] Worked Example 10. Mass moment of inertia by integration and composite bodies (Hibbeler Examples 10.10–10.13)
> **(a)** Derive $I_z$ of a uniform cylinder of radius $R$, height $h$, and density $\rho$ using a shell element *(Hibbeler, Ex. 10.10, p. 565)*.  
> **(b)** Compute $I_y$ of the paraboloid formed by revolving $x = y^2$ ($0 \le y \le 1\ \text{ft}$) about the $y$-axis if $\rho = 5\ \text{slug/ft}^3$ *(Hibbeler, Ex. 10.11, p. 566)*.  
> **(c)** A steel circular plate ($\rho = 8000\ \text{kg/m}^3$, thickness $t = 10\ \text{mm}$, outer radius $r_d = 0.25\ \text{m}$) has a concentric circular hole of radius $r_h = 0.125\ \text{m}$. Find its mass moment of inertia $I_O$ about an axis perpendicular to the plate at rim pin $O$ ($d = 0.25\ \text{m}$ from $G$) *(Hibbeler, Ex. 10.12, p. 569)*.  
> **(d)** A pendulum consists of two uniform thin rods $OA$ and $BC$, each $2\ \text{ft}$ long and weighing $10\ \text{lb}$, joined in an inverted T and pinned at $O$. Find $I_O$ about the pin $O$ and $I_G$ about the pendulum's mass center $G$ *(Hibbeler, Ex. 10.13, p. 570)*.
>
> **Basis.** Use shell integration in (a), disk integration in (b), composite subtraction with $I = I_G + md^2$ in (c), and $m = W/g$ ($g = 32.2\ \text{ft/s}^2$) with reverse parallel-axis transfer in (d).
>
> **Part (a): Solid cylinder via shell element**
> $$dm = \rho(2\pi r h\,dr) \implies I_z = \int_{0}^{R} r^2(\rho 2\pi h r\,dr) = 2\pi\rho h \left[\frac{r^4}{4}\right]_{0}^{R} = \frac{1}{2}\rho\pi R^4 h = \frac{1}{2}(\rho\pi R^2 h)R^2 = \frac{1}{2}mR^2$$
>
> **Part (b): Paraboloid $x = y^2$ about $y$-axis via disk element**
> Disk radius at height $y$ is $x = y^2$, disk mass $dm = \rho(\pi x^2)\,dy$:
> $$dI_y = \frac{1}{2}(dm)x^2 = \frac{1}{2}\rho\pi x^4\,dy = \frac{1}{2}(5\ \text{slug/ft}^3)\pi (y^2)^4\,dy = \frac{5\pi}{2}y^8\,dy$$
> $$I_y = \frac{5\pi}{2}\int_{0}^{1\ \text{ft}} y^8\,dy = \frac{5\pi}{2}\left[\frac{y^9}{9}\right]_{0}^{1\ \text{ft}} = \frac{5\pi}{18}\ \text{slug}\cdot\text{ft}^2 = 0.873\ \text{slug}\cdot\text{ft}^2$$
>
> **Part (c): Perforated plate pinned at $O$**
> $$m_d = (8000\ \text{kg/m}^3)\left[\pi(0.25\ \text{m})^2(0.01\ \text{m})\right] = 15.708\ \text{kg}$$
> $$(I_O)_d = \frac{1}{2}(15.708\ \text{kg})(0.25\ \text{m})^2 + (15.708\ \text{kg})(0.25\ \text{m})^2 = 0.4909 + 0.9817 = 1.4726\ \text{kg}\cdot\text{m}^2$$
> $$m_h = (8000\ \text{kg/m}^3)\left[\pi(0.125\ \text{m})^2(0.01\ \text{m})\right] = 3.927\ \text{kg}$$
> $$(I_O)_h = \frac{1}{2}(3.927\ \text{kg})(0.125\ \text{m})^2 + (3.927\ \text{kg})(0.25\ \text{m})^2 = 0.0307 + 0.2454 = 0.2761\ \text{kg}\cdot\text{m}^2$$
> $$I_O = (I_O)_d - (I_O)_h = 1.4726 - 0.2761 = 1.1965\ \text{kg}\cdot\text{m}^2 \approx 1.20\ \text{kg}\cdot\text{m}^2$$
>
> **Part (d): Two-rod pendulum ($m_{\text{rod}} = 10\ \text{lb} / 32.2\ \text{ft/s}^2 = 0.31056\ \text{slug}$)**
> About pin $O$:
> $$(I_{OA})_O = \frac{1}{3}(0.31056\ \text{slug})(2\ \text{ft})^2 = 0.4141\ \text{slug}\cdot\text{ft}^2$$
> $$(I_{BC})_O = \frac{1}{12}(0.31056\ \text{slug})(2\ \text{ft})^2 + (0.31056\ \text{slug})(2\ \text{ft})^2 = 0.1035 + 1.2422 = 1.3458\ \text{slug}\cdot\text{ft}^2$$
> $$I_O = 0.4141 + 1.3458 = 1.7598\ \text{slug}\cdot\text{ft}^2 \approx 1.76\ \text{slug}\cdot\text{ft}^2$$
> Mass center distance $\bar{y}$ below $O$ (total mass $m_{\text{tot}} = 20\ \text{lb} / 32.2\ \text{ft/s}^2 = 0.62112\ \text{slug}$):
> $$\bar{y} = \frac{(1\ \text{ft})(m_{\text{rod}}) + (2\ \text{ft})(m_{\text{rod}})}{2 m_{\text{rod}}} = 1.50\ \text{ft}$$
> Reverse parallel-axis transfer to $G$ ($I_G = I_O - m_{\text{tot}}\bar{y}^2$):
> $$I_G = 1.7598\ \text{slug}\cdot\text{ft}^2 - (0.62112\ \text{slug})(1.50\ \text{ft})^2 = 1.7598 - 1.3975 = 0.3623\ \text{slug}\cdot\text{ft}^2 \approx 0.362\ \text{slug}\cdot\text{ft}^2$$
>
> > [!success] Answer
> > (a) $\boxed{I_z = \frac{1}{2}mR^2}$  
> > (b) $\boxed{I_y = 0.873\ \text{slug}\cdot\text{ft}^2}$  
> > (c) $\boxed{I_O = 1.20\ \text{kg}\cdot\text{m}^2}$  
> > (d) $\boxed{I_O = 1.76\ \text{slug}\cdot\text{ft}^2,\quad I_G = 0.362\ \text{slug}\cdot\text{ft}^2}$

---

## 6. Self-checks

> [!question]- 1. When do the center of gravity $G$, center of mass $C_m$, and geometric centroid $C$ all coincide at the exact same point?
> > [!success]- Answer
> > $G$ and $C_m$ coincide whenever gravitational acceleration $g$ is uniform across the body; all three coincide with the geometric centroid $C$ only when the material is also homogeneous (constant density $\rho$).

> [!question]- 2. A student transfers an area moment of inertia from the bottom edge of a triangle ($I_b = \frac{1}{12}bh^3$) to an axis at the apex ($d = h$) by writing $I_{\text{apex}} = I_b + A h^2$. Why is that wrong, and what is the true value?
> > [!success]- Answer
> > The Parallel-Axis Theorem ($I = \bar{I} + Ad^2$) applies only starting from a **centroidal** axis, never between two non-centroidal axes. First recover $\bar{I} = \frac{1}{36}bh^3$, then shift by $d = \frac{2}{3}h$ to the apex: $I_{\text{apex}} = \frac{1}{36}bh^3 + \left(\frac{1}{2}bh\right)\left(\frac{2}{3}h\right)^2 = \frac{1}{4}bh^3$, not $\frac{7}{12}bh^3$.

> [!question]- 3. Why does the center of pressure $P$ on a submerged vertical rectangular gate always sit below the gate's centroid $C'$, and when do $P$ and $C'$ coincide?
> > [!success]- Answer
> > Hydrostatic pressure $p = \gamma z$ increases linearly with depth, placing more load on the lower half of the plate and pulling the loading-volume centroid downward below $C'$. $P$ coincides with $C'$ only when the plate is horizontal (constant depth, uniform pressure).

> [!question]- 4. How can a board problem give the diameter AND the length of a steel rod (for example, $d = 0.25\ \text{in.}, L = 14\ \text{in.}$) and ask for "moment of inertia" with an answer near $1.92\times 10^{-4}\ \text{in.}^4$?
> > [!success]- Answer
> > The unit $\text{in.}^4$ identifies an **area** moment of inertia for bending of the circular cross-section ($I = \frac{\pi d^4}{64}$), so the $14\ \text{in.}$ axial length is extraneous. A mass moment of inertia would carry units of $\text{slug}\cdot\text{ft}^2$ or $\text{kg}\cdot\text{m}^2$.

> [!question]- 5. For a right-angled triangle with legs $b$ and $h$ placed in the first quadrant with its right angle at the origin $(0,0)$, is its centroidal product of inertia $\bar{I}_{x'y'}$ positive, negative, or zero?
> > [!success]- Answer
> > Negative ($\bar{I}_{x'y'} = -\frac{b^2 h^2}{72}$). Relative to the centroidal axes $x', y'$, more area lies in the second and fourth quadrants ($x'y' < 0$) than in the first and third quadrants.

> [!question]- 6. On Mohr's Circle for moments of inertia, why is $I_{uv} = 0$ at $I_{\max}$ and $I_{\min}$, and how does the rotation angle on the circle compare to the physical cross-section?
> > [!success]- Answer
> > $I_{\max}$ and $I_{\min}$ occur where the circle crosses the horizontal $I$-axis, where the vertical coordinate $I_{xy}$ equals zero—meaning principal axes always have zero product of inertia. Any rotation angle $2\theta_p$ measured on Mohr's Circle corresponds to half that angle ($\theta_p$) in the **same direction** (CCW or CW) on the physical cross-section.

> [!question]- 7. A disk and a thin hoop have equal mass $m$ and outer radius $R$. Which has the larger radius of gyration about its central axis, and by what factor?
> > [!success]- Answer
> > The thin hoop has $I = mR^2 \implies k = R$, whereas the solid disk has $I = \frac{1}{2}mR^2 \implies k = \frac{R}{\sqrt{2}} \approx 0.707R$. The hoop's radius of gyration is larger by a factor of $\sqrt{2}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Composite area centroid (with cutouts or mixed shapes)
- **Spot it:** Givens list a polygon, T-beam, L-angle, channel, or square-plus-semicircle/hole; asks for $\bar{x}$ or $\bar{y}$ from a named edge.
- **3-Minute Steps:**
  1. Place the origin $(0,0)$ at the named reference edge (usually bottom-left) so $\bar{y}$ or $\bar{x}$ reads directly off the final ratio.
  2. Split into standard shapes (rectangle, triangle, semicircle, quarter circle) plus negative holes; write a 3-column scratch table: $A_i$, $\tilde{y}_i$ (with signs), and $A_i\tilde{y}_i$.
  3. Compute $\bar{y} = \frac{\sum A_i \tilde{y}_i}{\sum A_i}$.
- **Traps & conventions:** Using $4r/(3\pi)$ from the curved tip instead of from the flat diameter of a semicircle; forgetting to apply a minus sign to both $A_i$ and $A_i\tilde{y}_i$ for a hole.
- **Sanity check:** $\bar{y}$ must lie inside the bounding envelope of the solid parts and shift slightly away from any cutout.

### Pattern 2: Surface area or volume of revolution (Pappus-Guldinus)
- **Spot it:** Gives a cross-section (or curve/line segments) revolved $360^\circ$ (or $\theta^\circ$) about an axis (often an oblique line $ax+by+c=0$).
- **3-Minute Steps:**
  1. Verify the axis does not cross the interior of the curve or area.
  2. Compute total $L$ (for surface area) or $A$ (for volume) and its centroid $(\bar{x}, \bar{y})$.
  3. Find perpendicular distance $\bar{r}$ to the axis ($\bar{r} = |a\bar{x}+b\bar{y}+c|/\sqrt{a^2+b^2}$ for oblique lines) and multiply $S = \theta\bar{r}L$ or $V = \theta\bar{r}A$ (with $\theta = 2\pi$ for full turn).
- **Traps & conventions:** Using $\theta$ in degrees instead of radians; confusing generating arc length $L$ (for surface area) with generating area $A$ (for volume).
- **Sanity check:** Check the dimension ($[\text{length}]^2$ for $A$, $[\text{length}]^3$ for $V$) and verify a single revolved rectangle gives $\pi(r_o^2 - r_i^2)h$.

### Pattern 3: Hydrostatic force and center of pressure on submerged gates
- **Spot it:** Gives water/fluid density ($\rho$ or $\gamma$), gate dimensions, and depth below surface (vertical, inclined, or curved wall).
- **3-Minute Steps:**
  1. For a flat plate, find total area $A$ and centroid depth $\bar{z}$ vertically below the free surface.
  2. Compute $F_R = \gamma\bar{z}A$ (check unit: $\gamma_w = 9.81\ \text{kN/m}^3$ for $\text{kN}$; $1000\ \text{kgf/m}^3$ for $\text{kgf}$; $62.4\ \text{lb/ft}^3$ for $\text{lb}_f$).
  3. For location on a constant-width flat wall, use trapezoidal centroid $h = \frac{1}{3}\left(\frac{2w_1+w_2}{w_1+w_2}\right)L$ from the deeper edge (or $y_P = \bar{y} + \bar{I}_{x'}/(\bar{y}A)$ along the plate slant). For curved walls, split into $F_h$ (vertical projection) and $F_v$ (liquid block weight).
- **Traps & conventions:** Using slant length instead of vertical depth $\bar{z}$ in $p = \gamma\bar{z}$; placing $F_R$ at the plate centroid instead of below it.
- **Sanity check:** Center of pressure depth $\bar{z}_P$ must satisfy $\bar{z} < \bar{z}_P \le z_{\text{bottom}}$.

### Pattern 4: Composite area moment of inertia, radius of gyration, and principal axes
- **Spot it:** Asks for $I_x, I_y, k$, or $I_{\max}/I_{\min}$ of a T-beam, channel, Z-section, hollow tube, or rod.
- **3-Minute Steps:**
  1. Check units first: $\text{mm}^4$ or $\text{in.}^4$ means area inertia ($\frac{\pi d^4}{64}$ for circular rod, $\frac{1}{12}bh^3$ for rectangle).
  2. If the axis is **centroidal** and the shape is asymmetric (T-beam), locate $\bar{y}$ first!
  3. Sum $I = \sum (\bar{I}_i + A_i d_i^2)$ across parts (subtracting holes), then $k = \sqrt{I/A_{\text{net}}}$. For principal axes, evaluate $I_{xy} = \sum (\bar{I}_{x'y',i} + A_i d_{x,i} d_{y,i})$ with signed $d_x, d_y$, then $I_{\max,\min} = \frac{I_x+I_y}{2} \pm \sqrt{\left(\frac{I_x-I_y}{2}\right)^2 + I_{xy}^2}$.
- **Traps & conventions:** Applying $Ad^2$ from a non-centroidal base instead of the part centroid; dropping signs on $d_x, d_y$ in $I_{xy}$.
- **Sanity check:** $I_{\max} + I_{\min}$ must equal $I_x + I_y$; for an annular wheel, $k_x = \sqrt{(D_o^2 + D_i^2)/16}$ must sit between $D_i/4$ and $D_o/2$.

### Pattern 5: Mass moment of inertia and rotational dynamics bridge
- **Spot it:** Gives mass (or weight in $\text{lb}$ or tons) and radius/length; asks for $I_m$ ($\text{kg}\cdot\text{m}^2$ or $\text{slug}\cdot\text{ft}^2$), $k$, or braking/acceleration time ($T = I\alpha$).
- **3-Minute Steps:**
  1. Convert mass strictly to SI ($\text{kg}$; $1\ \text{metric ton} = 1000\ \text{kg}$) or slugs ($m = W / 32.2\ \text{ft/s}^2$).
  2. Compute $I_G$ of each simple solid (cylinder $\frac{1}{2}mR^2$, rod $\frac{1}{12}mL^2$, sphere $\frac{2}{5}mR^2$) or use $I = mk^2$ when $k$ is given.
  3. Apply $I_O = \sum (I_{G,i} + m_i d_i^2)$ about the pivot; if $I_G$ of the composite is needed, find $\bar{y}$ and subtract $m_{\text{tot}}\bar{y}^2$.
- **Traps & conventions:** Entering weight $W$ ($\text{lb}_f$) as mass without dividing by $g$; using $\text{lb}_m\cdot\text{ft}^2$ without dividing by $g_c = 32.174$ when coupling to torque ($\text{lb}_f\cdot\text{ft}$).
- **Sanity check:** $I_O$ about any off-center pin is always strictly larger than $I_G$; $k$ is always smaller than the body's outer radius $R$ (equal to $R$ only for a thin hoop).

---

## Appendix A. Formula sheet

### A.1 Center of gravity, mass, and centroids
- **General integration:**
  $$\bar{x} = \frac{\int \tilde{x}\,dM}{\int dM}, \quad \bar{y} = \frac{\int \tilde{y}\,dM}{\int dM}, \quad \bar{z} = \frac{\int \tilde{z}\,dM}{\int dM} \qquad (dM \in \{dW, dm, dV, dA, dL\})$$
- **Composite bodies:**
  $$\bar{x} = \frac{\sum \tilde{x}_i M_i}{\sum M_i}, \quad \bar{y} = \frac{\sum \tilde{y}_i M_i}{\sum M_i}, \quad \bar{z} = \frac{\sum \tilde{z}_i M_i}{\sum M_i}$$
- **Line arc element:** $dL = \sqrt{(dx)^2 + (dy)^2} = R\,d\theta$ (circular arc).

### A.2 Theorems of Pappus and Guldinus ($\theta \le 2\pi$ rad, non-intersecting axis)
- **Surface area of revolution:** $A = \theta\,\bar{r}\,L = \theta\sum \bar{r}_i L_i$
- **Volume of revolution:** $V = \theta\,\bar{r}\,A = \theta\sum \bar{r}_i A_i$
- **Point-to-line distance:** $\bar{r} = \dfrac{|a\bar{x} + b\bar{y} + c|}{\sqrt{a^2 + b^2}}$

### A.3 Distributed loading and hydrostatics
- **General distributed load:** $F_R = \int_A p(x,y)\,dA = V$, $\quad \bar{x} = \frac{\int_V x\,dV}{V}$, $\quad \bar{y} = \frac{\int_V y\,dV}{V}$
- **Hydrostatic pressure:** $p = \gamma z = \rho g z$ ($\gamma_w = 9810\ \text{N/m}^3 = 62.4\ \text{lb/ft}^3$)
- **Flat submerged plate:** $F_R = \gamma\,\bar{z}\,A$; trapezoidal center of pressure $h = \dfrac{1}{3}\left(\dfrac{2w_1 + w_2}{w_1 + w_2}\right)L$ from deeper edge.
- **Curved submerged wall:** $F_h = F_{\text{vertical proj.}}$, $\;F_v = W_{\text{fluid block}}$, $\;F_R = \sqrt{F_h^2 + F_v^2}$.

### A.4 Area moments of inertia, product of inertia, and Mohr's Circle
- **Definitions:** $I_x = \int_A y^2\,dA$, $\;I_y = \int_A x^2\,dA$, $\;J_O = \int_A r^2\,dA = I_x + I_y$, $\;I_{xy} = \int_A xy\,dA$
- **Parallel-Axis Theorem:** $I_x = \bar{I}_{x'} + A d_y^2$, $\;I_y = \bar{I}_{y'} + A d_x^2$, $\;J_O = \bar{J}_C + A d^2$, $\;I_{xy} = \bar{I}_{x'y'} + A d_x d_y$
- **Radius of gyration:** $k_x = \sqrt{I_x/A}$, $\;k_y = \sqrt{I_y/A}$, $\;k_O = \sqrt{J_O/A}$
- **Axis rotation & principal values:**
  $$I_u = \frac{I_x + I_y}{2} + \frac{I_x - I_y}{2}\cos 2\theta - I_{xy}\sin 2\theta, \qquad I_{uv} = \frac{I_x - I_y}{2}\sin 2\theta + I_{xy}\cos 2\theta$$
  $$\tan 2\theta_p = \frac{-I_{xy}}{(I_x - I_y)/2}, \qquad I_{\max,\min} = \frac{I_x + I_y}{2} \pm \sqrt{\left(\frac{I_x - I_y}{2}\right)^2 + I_{xy}^2}$$
- **Common shapes:**
  - Rectangle ($b\times h$): $\bar{I}_x = \frac{bh^3}{12}$, $I_{x,\text{base}} = \frac{bh^3}{3}$
  - Triangle ($b\times h$): $\bar{I}_x = \frac{bh^3}{36}$, $I_{x,\text{base}} = \frac{bh^3}{12}$
  - Circle ($r, d$): $\bar{I}_x = \frac{\pi r^4}{4} = \frac{\pi d^4}{64}$, $\bar{J}_C = \frac{\pi r^4}{2} = \frac{\pi d^4}{32}$
  - Semicircle ($r$): $I_x = I_y = \frac{\pi r^4}{8}$; Quarter circle ($r$): $I_x = I_y = \frac{\pi r^4}{16}$
  - Circular sector (half-angle $\theta$): $I_x = \frac{r^4}{4}\left(\theta - \frac{\sin 2\theta}{2}\right)$, $I_y = \frac{r^4}{4}\left(\theta + \frac{\sin 2\theta}{2}\right)$
  - Ellipse ($a, b$): $I_x = \frac{\pi a b^3}{4}$, $I_y = \frac{\pi a^3 b}{4}$
  - Parabola Type 1 ($A=\frac{1}{3}bh$): $I_x = \frac{bh^3}{21}$, $I_y = \frac{b^3h}{5}$; Type 2 ($A=\frac{2}{3}bh$): $I_x = \frac{2bh^3}{7}$, $I_y = \frac{2b^3h}{15}$

### A.5 Mass moment of inertia
- **Definition & transfer:** $I = \int_m r^2\,dm$, $\;I = I_G + md^2$, $\;k = \sqrt{I/m}$
- **Common solids:** slender rod $\frac{1}{12}mL^2$ (center) or $\frac{1}{3}mL^2$ (end); solid cylinder/disk $\frac{1}{2}mR^2$; hollow cylinder $\frac{1}{2}m(R_o^2 + R_i^2)$; thin hoop $mR^2$; solid sphere $\frac{2}{5}mR^2$; cone $\frac{3}{10}mR^2$.

---

## Appendix B. Board traps

1. **Applying $I = I_1 + Ad^2$ from a non-centroidal axis.** $I = \bar{I} + Ad^2$ is valid *only* when starting from the centroidal axis $\bar{I}$. Shifting directly from a base to an apex produces large errors.
2. **Confusing area moment of inertia ($\text{in.}^4, \text{mm}^4$) with mass moment of inertia ($\text{kg}\cdot\text{m}^2, \text{slug}\cdot\text{ft}^2$).** When a board problem asks for the "moment of inertia" of a $\frac{1}{4}\text{-in.}$ rod $14\ \text{in.}$ long in $\text{in.}^4$, it wants $\frac{\pi d^4}{64}$, not $\frac{1}{12}mL^2$.
3. **Forgetting $m = W/g$ in English mass moment of inertia.** Entering weight in $\text{lb}_f$ directly as mass inflates $I$ by a factor of $32.2$ ($g = 32.2\ \text{ft/s}^2$ or $32.174\ \text{ft/s}^2$).
4. **Measuring semicircle or triangle centroid from the wrong edge.** A triangle's centroid is $\frac{h}{3}$ from the **base** ($\frac{2h}{3}$ from the apex); a semicircle's centroid is $\frac{4r}{3\pi}$ from the **flat diameter** ($r - \frac{4r}{3\pi}$ from the crown).
5. **Omitting the sign on hole areas or coordinates in composite tables.** A hole in the negative quadrant ($\tilde{x} < 0$) has negative area ($-A_h$) and therefore a **positive** contribution $(-A_h)\tilde{x} > 0$ to $\sum \tilde{x}A$.
6. **Dropping signs on $d_x, d_y$ in the product of inertia.** Unlike $d_x^2$ in $I_y$, the transfer term $A d_x d_y$ in $I_{xy} = \bar{I}_{x'y'} + A d_x d_y$ changes sign across quadrants.
7. **Mixing up Parabola Type 1 and Type 2 formulas.** Capote & Mandawe Type 1 ($A = \frac{1}{3}bh$, exterior spandrel) uses $I_x = \frac{bh^3}{21}$, whereas Type 2 ($A = \frac{2}{3}bh$, interior half-segment) uses $I_x = \frac{2bh^3}{7}$.
8. **Using degrees instead of radians in Pappus-Guldinus and circular-sector formulas.** Both $A = \theta\bar{r}L$ ($V = \theta\bar{r}A$) and $\bar{x} = \frac{2r\sin\theta}{3\theta}$ require $\theta$ in **radians**.
9. **Revolving an area about an axis that cuts through it.** Pappus-Guldinus fails if the axis passes through the interior of the generating region because opposite sides sweep overlapping volumes.
10. **Rotating the wrong sense or missing the factor of 2 in Mohr's Circle.** The circle angle $2\theta_p$ must be halved to $\theta_p$ and swept in the **exact same direction** (CCW or CW) from the $x$-axis to the $u$-axis.
11. **Evaluating centroidal $I$ of a composite T-beam before finding $\bar{y}$.** You cannot compute centroidal $\bar{I}_x$ of an asymmetric section until you first locate $\bar{y}$ of the composite section.
12. **Mixing $\text{kgf}$ and $\text{kN}$ in hydrostatic pressure.** Use $\gamma_w = 9.81\ \text{kN/m}^3$ for $\text{kN}$ answers and $\gamma_w = 1000\ \text{kg/m}^3$ ($\text{kgf/m}^3$) only when the board problem asks for force in $\text{kg}$ ($\text{kgf}$).

---

## Appendix C. Source index

### Hibbeler, *Engineering Mechanics: Statics*, 14th ed. (Ch. 9–10, book pp. 465–580 / PDF pp. 489–604)

| Book pp. (PDF pp.) | Section / Content | Pack Section |
|---|---|---|
| 465–479 (489–503) | Sec. 9.1 Center of gravity, center of mass, centroids; Examples 9.1–9.8 | Section 1 |
| 480–487 (504–511) | Sec. 9.1 Fundamental & practice problems | Not used (exercise bank) |
| 488–492 (512–516) | Sec. 9.2 Composite bodies; Examples 9.9–9.11 | Section 2.1 |
| 493–501 (517–525) | Sec. 9.2 Fundamental & practice problems | Not used (exercise bank) |
| 502–505 (526–529) | Sec. 9.3 Theorems of Pappus and Guldinus; Examples 9.12–9.13 | Section 2.2 |
| 506–510 (530–534) | Sec. 9.3 Fundamental & practice problems | Not used (exercise bank) |
| 511–518 (535–542) | Sec. 9.4 Distributed loading & Sec. 9.5 Fluid pressure; Examples 9.14–9.16 | Section 3 |
| 519–526 (543–550) | Sec. 9.5 Problems & Ch. 9 Review | Not used (exercise bank / review) |
| 529–535 (553–559) | Sec. 10.1–10.3 Area moments of inertia, Parallel-Axis Theorem, radius of gyration; Examples 10.1–10.3 | Sections 4.1–4.2 |
| 536–539 (560–563) | Sec. 10.3 Fundamental & practice problems | Not used (exercise bank) |
| 540–542 (564–566) | Sec. 10.4 Composite areas; Examples 10.4–10.5 | Sections 4.2–4.3 |
| 543–547 (567–571) | Sec. 10.4 Fundamental & practice problems | Not used (exercise bank) |
| 548–557 (572–581) | Sec. 10.5–10.7 Product of inertia, inclined axes, principal axes, Mohr's Circle; Examples 10.6–10.9 | Section 4.3 |
| 558–562 (582–586) | Sec. 10.5–10.7 Practice problems | Not used (exercise bank) |
| 563–570 (587–594) | Sec. 10.8 Mass moment of inertia; Examples 10.10–10.13 | Section 5 |
| 571–580 (595–604) | Sec. 10.8 Practice problems & Ch. 10 Review | Not used (exercise bank / review) |

### Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 13 (book pp. 350–355 / PDF pp. 186–189)

| Book p. (PDF p.) | Content | Pack Section |
|---|---|---|
| 350 (186) | Sec. B.6 Centroid of volume and area composite formulas | Section 2.1 |
| 352 (187) | Transfer inertia ($I_x = I_{gx} + Ad^2$); Sec. B.8 Triangle properties | Sections 4.1–4.2 |
| 353 (188) | Rectangle, Circle, Semi-Circle centroid and inertia formulas | Sections 2.1, 4.2 |
| 354 (188) | Quarter Circle, Sector of a Circle centroid and inertia formulas | Sections 2.1, 4.2 |
| 355 (189) | Ellipse and Parabola (Type 1 and Type 2) centroid and inertia formulas | Sections 2.1, 4.2 |

[^hibbeler-914]: Hibbeler (14th ed., p. 516) prints "measured upward from B, Fig. 9–31b" in Example 9.14; the accompanying diagram on that page is Fig. 9–28b.
