---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Statics: force systems & equilibrium"
subtopic:
  - "Moments & couples"
  - "Resultants & components"
board-subject: MESL
status: unread
sources:
  - "Hibbeler, Engineering Mechanics: Statics, 14th ed., Ch. 4 Force System Resultants (pp. 121–205)"
  - "Capote & Mandawe, Engineering Sciences Formulas, Ch. 13 Physics - Mechanics (pp. 342–343)"
  - "DAY 19 — Mechanics 1 (Statics): Lecture Problems (#5, #12, #13) & Take-Home Problems (#13, #41)"
tags:
  - statics
  - force-system-resultants
  - moments-and-couples
  - resultants-and-components
  - distributed-loads
---

# Force System Resultants

> [!abstract] Overview
> - **Scalar and 3D vector moments (Section 1):** scalar moment $M_O = Fd$, sign conventions, the cross product $\mathbf{r} \times \mathbf{F}$, the Principle of Transmissibility, and Varignon's Theorem for resolving 2D and 3D moments into components (Hibbeler §§4.1–4.4; Examples 4.1–4.4, 4.6).
> - **Moment about a specified axis (Section 2):** scalar perpendicular distance $M_a = Fd_a$ and the scalar triple product $M_a = \mathbf{u}_a \cdot (\mathbf{r} \times \mathbf{F})$ for arbitrary 3D hinge and diagonal axes (Hibbeler §4.5; Example 4.8 and DAY 19 Lecture #5).
> - **Couples and equivalent couples (Section 3):** pure rotational action of equal, opposite, non-collinear forces, the free-vector property of couple moments, and 3D couple addition (Hibbeler §4.6; Examples 4.11, 4.13 and DAY 19 Lecture #12 / Take-Home #13).
> - **System simplification and wrench reduction (Section 4):** reducing arbitrary 2D and 3D force-couple systems to an equivalent force and couple at point $O$, further reduction to a single resultant for concurrent, coplanar, and parallel systems, and reduction to a wrench for general 3D systems (Hibbeler §§4.7–4.8; Capote & Mandawe pp. 342–343; Examples 4.15–4.17, 4.19 and DAY 19 Lecture #13 / Take-Home #41).
> - **Distributed loadings (Section 5):** replacing uniform, triangular, trapezoidal, and integrable loading curves $w(x)$ with a single resultant force equal to the area under the load diagram acting through its centroid (Hibbeler §4.9; Examples 4.21–4.23).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics*, 14th ed. (Prentice Hall, 2016), Chapter 4: *Force System Resultants* (pp. 121–205), cited as *Hibbeler*; R. S. Capote and J. A. Mandawe, *Engineering Sciences Formulas*, Chapter 13: *Physics - Mechanics* (pp. 342–343), cited as *Capote & Mandawe*; and Estoque Review Center, *DAY 19 — Mechanics 1 (Statics)* Lecture Problems (#5, #12, #13) and Take-Home Problems (#13, #41), cited as *DAY 19 Lec* and *DAY 19 TH*.

**How to read this pack.** Sections 1 through 3 develop moments about points, axes, and couples from 2D scalars up to 3D Cartesian determinants. Section 4 combines forces and couples into equivalent systems, single resultants, and wrenches. Section 5 extends the same equivalence rules to continuous distributed loads. Worked examples sit directly beneath the formulas they use, followed by folded self-checks and a timed solving guide.

**Assumed background.** Vector components, dot products, and unit vectors in 2D and 3D from [[M2B.2 Vectors and Kinematics]], rotational torque basics from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]], and the topic index in [[Statics- force systems & equilibrium]].

---

## 1. Scalar and 3D vector moments with Varignon's Theorem

### 1.1 Scalar formulation of moment about a point

When a force acts on a rigid body along a line of action that does not pass through point $O$, it creates a tendency for the body to rotate about an axis passing through $O$ and perpendicular to the plane containing $O$ and the force *(Hibbeler p. 122)*.

> [!info] Moment of a Force (Scalar)
> **Moment of a force** about a point $O$ measures the rotational tendency produced by the force magnitude acting at the perpendicular distance from $O$ to its line of action *(Hibbeler pp. 122–123)*.
>
> Formula: $M_O = F\,d$
>
> Units: $\text{N}\cdot\text{m}$ or $\text{kN}\cdot\text{m}$ (SI); $\text{lb}_f\cdot\text{ft}$ or $\text{lb}_f\cdot\text{in.}$ (English)
>
> Example: a $100\ \text{N}$ vertical force acting $2\ \text{m}$ to the right of pin $O$ produces $M_O = (100\ \text{N})(2\ \text{m}) = 200\ \text{N}\cdot\text{m}$ clockwise.

> [!info] Moment Arm ($d$)
> The **moment arm** $d$ is the shortest (perpendicular) distance from the moment center $O$ to the extended line of action of force $\mathbf{F}$ *(Hibbeler p. 122)*.
>
> Formula: $d = r \sin\theta$, where $r$ is the distance from $O$ to the point of application and $\theta$ is the angle between $\mathbf{r}$ and $\mathbf{F}$.
>
> Units: $\text{m}$, $\text{mm}$, $\text{ft}$, or $\text{in.}$

In two-dimensional ($x$-$y$ plane) problems, all moments point perpendicular to the plane along the $z$-axis. By the right-hand rule, **counterclockwise (CCW) rotation corresponds to the $+k$ direction and is taken as positive**, while clockwise (CW) rotation is negative *(Hibbeler p. 123)*. For a system of coplanar forces, the scalar resultant moment about $O$ is the algebraic sum:

$$(M_R)_O = \sum F\,d$$

> [!tip] Quick fact
> - Any force whose extended line of action passes directly through point $O$ has $d = 0$ and produces **zero moment** about $O$ *(Hibbeler p. 124)*.
> - Extending the line of action as a dashed line before dropping a perpendicular from $O$ prevents using slanted member lengths instead of true moment arms *(Hibbeler p. 123)*.

> [!example] Worked Example 1. Scalar moments for five planar geometries (Hibbeler Example 4.1, p. 123)
> Determine the moment of the force about point $O$ for each of the five cases: (a) a $100\ \text{N}$ downward force at the end of a $2\ \text{m}$ horizontal bar pinned at $O$; (b) a $50\ \text{N}$ force pointing left along a bottom leg $0.75\ \text{m}$ below a $2\ \text{m}$ horizontal bar from $O$; (c) a $40\ \text{lb}$ downward force at the tip of a crank whose horizontal leg is $4\ \text{ft}$ and whose $2\ \text{ft}$ inclined tip rises at $30^\circ$ above horizontal; (d) a $60\ \text{lb}$ force pointing left at the bottom of a $1\ \text{ft}$ leg angled at $45^\circ$ below horizontal, attached $3\ \text{ft}$ right of $O$; and (e) a $7\ \text{kN}$ force pointing left at the end of a $1\ \text{m}$ downward hook hanging from the top of a $4\ \text{m}$ vertical post above $O$.
>
> **Basis.** Right-hand rule scalar formulation $M_O = F\,d$, locating the perpendicular distance $d$ from $O$ to each extended line of action.
>
> **Case (a): $100\ \text{N}$ vertical force at $d = 2\ \text{m}$**
> $$M_O = F\,d = (100\ \text{N})(2\ \text{m}) = 200\ \text{N}\cdot\text{m}\ \text{(clockwise)}$$
>
> **Case (b): $50\ \text{N}$ horizontal force at $d = 0.75\ \text{m}$**
> $$M_O = F\,d = (50\ \text{N})(0.75\ \text{m}) = 37.5\ \text{N}\cdot\text{m}\ \text{(clockwise)}$$
>
> **Case (c): $40\ \text{lb}$ vertical force with horizontal offset $d = 4\ \text{ft} + 2\cos 30^\circ\ \text{ft}$**
> $$M_O = (40\ \text{lb})\left(4\ \text{ft} + 2\cos 30^\circ\ \text{ft}\right) = (40\ \text{lb})(5.7321\ \text{ft}) = 229.3\ \text{lb}\cdot\text{ft}\ \text{(clockwise)}$$
>
> **Case (d): $60\ \text{lb}$ horizontal force with vertical offset $d = 1\sin 45^\circ\ \text{ft}$**
> $$M_O = (60\ \text{lb})\left(1\sin 45^\circ\ \text{ft}\right) = (60\ \text{lb})(0.7071\ \text{ft}) = 42.4\ \text{lb}\cdot\text{ft}\ \text{(counterclockwise)}$$
>
> **Case (e): $7\ \text{kN}$ horizontal force with vertical offset $d = 4\ \text{m} - 1\ \text{m}$**
> $$M_O = (7\ \text{kN})(4\ \text{m} - 1\ \text{m}) = (7\ \text{kN})(3\ \text{m}) = 21.0\ \text{kN}\cdot\text{m}\ \text{(counterclockwise)}$$
>
> > [!success] Answer
> > (a) $200\ \text{N}\cdot\text{m}\ \text{CW}$; (b) $37.5\ \text{N}\cdot\text{m}\ \text{CW}$; (c) $229\ \text{lb}\cdot\text{ft}\ \text{CW}$; (d) $42.4\ \text{lb}\cdot\text{ft}\ \text{CCW}$; (e) $21.0\ \text{kN}\cdot\text{m}\ \text{CCW}$.

> [!example] Worked Example 2. Resultant moment of four coplanar forces (Hibbeler Example 4.2, p. 124)
> A bent rod anchored at $O$ extends $4\ \text{m}$ right along the $+x$ axis, then bends $3\ \text{m}$ downward-right at $30^\circ$ below $+x$. Four forces act on it: $50\ \text{N}$ downward at $x = 2\ \text{m}$, $60\ \text{N}$ acting horizontally left along the $x$-axis through $O$, $20\ \text{N}$ horizontally right at the tip, and $40\ \text{N}$ vertically downward at the tip. Determine the resultant moment about $O$.
>
> **Basis.** Take CCW moments as positive ($+\curvearrowleft$); the $60\ \text{N}$ horizontal force lies directly on the $x$-axis through $O$, so its moment arm is zero.
>
> **Step 1: Compute each force's perpendicular moment arm from $O$**
> $$d_{50} = 2\ \text{m}, \qquad d_{60} = 0\ \text{m}, \qquad d_{20} = 3\sin 30^\circ\ \text{m} = 1.50\ \text{m}, \qquad d_{40} = 4\ \text{m} + 3\cos 30^\circ\ \text{m} = 6.5981\ \text{m}$$
>
> **Step 2: Sum signed moments about $O$ (CCW $+$)**
> $$(M_R)_O = -(50\ \text{N})(2\ \text{m}) + (60\ \text{N})(0\ \text{m}) + (20\ \text{N})(1.50\ \text{m}) - (40\ \text{N})(6.5981\ \text{m})$$
> $$(M_R)_O = -100.0\ \text{N}\cdot\text{m} + 0 + 30.0\ \text{N}\cdot\text{m} - 263.92\ \text{N}\cdot\text{m} = -333.92\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $(M_R)_O = 334\ \text{N}\cdot\text{m}$ clockwise ($\{-334\mathbf{k}\}\ \text{N}\cdot\text{m}$).

### 1.2 Principle of Moments (Varignon's Theorem)

Computing the perpendicular distance $d$ directly from $O$ to an angled force often requires awkward trigonometry. **Varignon's Theorem** replaces one angled force with its orthogonal components at the point of application; this replaces slant geometry with horizontal and vertical coordinates *(Hibbeler p. 132)*.

> [!info] Principle of Moments (Varignon's Theorem)
> The **moment of a force about a point** equals the sum of the moments of the force's rectangular components about that same point *(Hibbeler p. 132)*.
>
> Formula: $\mathbf{M}_O = \mathbf{r} \times (\mathbf{F}_1 + \mathbf{F}_2) = \mathbf{r} \times \mathbf{F}_1 + \mathbf{r} \times \mathbf{F}_2$; in 2D scalar form (CCW $+$), $M_O = F_y x - F_x y$
>
> Units: $\text{N}\cdot\text{m}$ or $\text{lb}_f\cdot\text{ft}$
>
> Example: a force $\mathbf{F} = \{200\mathbf{i} - 346.4\mathbf{j}\}\ \text{N}$ at $(0.4\ \text{m}, -0.2\ \text{m})$ gives $M_O = (-346.4\ \text{N})(0.4\ \text{m}) - (200\ \text{N})(-0.2\ \text{m}) = -98.6\ \text{N}\cdot\text{m}$.

Note the sign in the 2D component formula $M_O = F_y x - F_x y$: a positive $+F_y$ acting at $+x$ tends to turn CCW ($+$), whereas a positive $+F_x$ acting at $+y$ tends to turn CW ($-$), matching the $\mathbf{k}$-component of $(x\mathbf{i} + y\mathbf{j}) \times (F_x\mathbf{i} + F_y\mathbf{j})$ *(Hibbeler p. 132)*.

![[stat-2-01.png|480]]
*Moment representations: (a) scalar moment arm $d = r\sin\theta$, (b) 3D cross product $\mathbf{M}_O = \mathbf{r}\times\mathbf{F}$ perpendicular to the plane of $\mathbf{r}$ and $\mathbf{F}$, and (c) Varignon's Theorem resolving $\mathbf{F}$ into $F_x$ and $F_y$ at $(x, y)$. (Based on Hibbeler §§4.1–4.4, pp. 122–132.)*

> [!example] Worked Example 3. Moment by Varignon's Theorem (Hibbeler Example 4.6, p. 134)
> A $400\ \text{N}$ force acts downward-right at $30^\circ$ from the vertical at the tip of an angle bracket located $0.4\ \text{m}$ right of $O$ and $0.2\ \text{m}$ below $O$. Determine the moment of the force about $O$ using both scalar components and vector cross product.
>
> **Basis.** Place origin at $O$ with $+x$ right and $+y$ up, so the point of application is $(0.4\ \text{m}, -0.2\ \text{m})$.
>
> **Step 1: Resolve the force into rectangular components**
> $$F_x = +(400\ \text{N})\sin 30^\circ = +200.0\ \text{N} \rightarrow$$
> $$F_y = -(400\ \text{N})\cos 30^\circ = -346.41\ \text{N} \downarrow$$
>
> **Step 2: Scalar moment summation about $O$ (CCW $+$)**
> $$M_O = (200.0\ \text{N})(0.2\ \text{m}) - (346.41\ \text{N})(0.4\ \text{m}) = 40.00\ \text{N}\cdot\text{m} - 138.56\ \text{N}\cdot\text{m} = -98.56\ \text{N}\cdot\text{m}$$
>
> **Step 3: Vector check using $\mathbf{r} \times \mathbf{F}$**
> $$\mathbf{M}_O = (0.4\mathbf{i} - 0.2\mathbf{j})\ \text{m} \times (200.0\mathbf{i} - 346.41\mathbf{j})\ \text{N} = [(0.4)(-346.41) - (-0.2)(200.0)]\mathbf{k}\ \text{N}\cdot\text{m} = \{-98.6\mathbf{k}\}\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $M_O = 98.6\ \text{N}\cdot\text{m}$ clockwise ($\mathbf{M}_O = \{-98.6\mathbf{k}\}\ \text{N}\cdot\text{m}$).

### 1.3 Cross product and 3D vector moment formulation

In three dimensions, geometric calculation of a perpendicular distance $d$ is error-prone. The **vector cross product** computes magnitude and rotation axis automatically from coordinates *(Hibbeler pp. 125–129)*.

> [!info] Cross Product ($\mathbf{A} \times \mathbf{B}$)
> The **cross product** of two vectors $\mathbf{A}$ and $\mathbf{B}$ is a vector $\mathbf{C}$ perpendicular to the plane containing $\mathbf{A}$ and $\mathbf{B}$, with magnitude $C = AB\sin\theta$ and sense given by curling the fingers of the right hand from $\mathbf{A}$ toward $\mathbf{B}$ *(Hibbeler p. 125)*.
>
> Formula: $\mathbf{C} = \mathbf{A} \times \mathbf{B} = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ A_x & A_y & A_z \\ B_x & B_y & B_z \end{vmatrix}$
>
> Units: product of the units of $\mathbf{A}$ and $\mathbf{B}$.

Two algebraic rules govern every 3D moment determinant *(Hibbeler pp. 126–129)*:
- Cross products are anti-commutative ($\mathbf{A} \times \mathbf{B} = -\mathbf{B} \times \mathbf{A}$), so the moment equation is always $\mathbf{r} \times \mathbf{F}$ rather than $\mathbf{F} \times \mathbf{r}$.
- Cyclic unit vector products satisfy $\mathbf{i} \times \mathbf{j} = \mathbf{k}$, $\mathbf{j} \times \mathbf{k} = \mathbf{i}$, and $\mathbf{k} \times \mathbf{i} = \mathbf{j}$; reversing any pair flips its sign, and any vector crossed with itself is zero.

> [!info] Moment Vector ($\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$)
> In 3D, the **moment vector about point $O$** is the cross product of any position vector $\mathbf{r}$ directed from $O$ to a point on the line of action of $\mathbf{F}$, crossed with $\mathbf{F}$ *(Hibbeler pp. 128–129)*.
>
> Formula: $\mathbf{M}_O = \mathbf{r} \times \mathbf{F} = (r_y F_z - r_z F_y)\mathbf{i} - (r_x F_z - r_z F_x)\mathbf{j} + (r_x F_y - r_y F_x)\mathbf{k}$
>
> Units: $\text{N}\cdot\text{m}$ or $\text{lb}_f\cdot\text{ft}$

Because a force is a **sliding vector** (Principle of Transmissibility), $\mathbf{r}$ may terminate at **any convenient point** on the line of action of $\mathbf{F}$—picking a point with two zero coordinates eliminates most terms in the determinant *(Hibbeler pp. 128, 130)*. For multiple forces, the resultant moment is $(\mathbf{M}_R)_O = \sum (\mathbf{r} \times \mathbf{F})$.

> [!tip] Quick fact
> - Always write position vector $\mathbf{r}$ in **Row 2** and force $\mathbf{F}$ in **Row 3** of the $3 \times 3$ determinant; swapping rows reverses the sign of all three moment components *(Hibbeler p. 129)*.
> - Do not forget the **minus sign** on the $\mathbf{j}$ cofactor when expanding a $3 \times 3$ determinant *(Hibbeler p. 127)*.

> [!example] Worked Example 4. 3D moment of a single force using transmissibility (Hibbeler Example 4.3, p. 130)
> A tractor pulls on a tree with a cable force $F = 2\ \text{kN}$ directed from point $A(0, 0, 12\ \text{m})$ on the trunk to hitch point $B(4\ \text{m}, 12\ \text{m}, 0)$ on the ground. Determine the moment $\mathbf{M}_O$ about the base $O(0, 0, 0)$ as a Cartesian vector.
>
> **Basis.** Express $\mathbf{F} = F\,\mathbf{u}_{AB}$, then select the simplest position vector from $O$ to the line of action ($\mathbf{r}_A$ has two zero components).
>
> **Step 1: Compute the unit vector $\mathbf{u}_{AB}$ and force vector $\mathbf{F}$**
> $$\mathbf{r}_{AB} = \mathbf{r}_B - \mathbf{r}_A = (4 - 0)\mathbf{i} + (12 - 0)\mathbf{j} + (0 - 12)\mathbf{k} = \{4\mathbf{i} + 12\mathbf{j} - 12\mathbf{k}\}\ \text{m}$$
> $$r_{AB} = \sqrt{(4\ \text{m})^2 + (12\ \text{m})^2 + (-12\ \text{m})^2} = \sqrt{304\ \text{m}^2} = 17.4356\ \text{m}$$
> $$\mathbf{F} = (2\ \text{kN})\left(\frac{4\mathbf{i} + 12\mathbf{j} - 12\mathbf{k}}{17.4356}\right) = \{0.45883\mathbf{i} + 1.37649\mathbf{j} - 1.37649\mathbf{k}\}\ \text{kN}$$
>
> **Step 2: Evaluate $\mathbf{M}_O = \mathbf{r}_A \times \mathbf{F}$ with $\mathbf{r}_A = \{12\mathbf{k}\}\ \text{m}$**
> $$\mathbf{M}_O = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 0 & 0 & 12\ \text{m} \\ 0.45883\ \text{kN} & 1.37649\ \text{kN} & -1.37649\ \text{kN} \end{vmatrix}$$
> $$\mathbf{M}_O = [0 - (12\ \text{m})(1.37649\ \text{kN})]\mathbf{i} - [0 - (12\ \text{m})(0.45883\ \text{kN})]\mathbf{j} + [0 - 0]\mathbf{k}$$
> $$\mathbf{M}_O = \{-16.518\mathbf{i} + 5.506\mathbf{j}\}\ \text{kN}\cdot\text{m}$$
>
> > [!success] Answer
> > $\mathbf{M}_O = \{-16.5\mathbf{i} + 5.51\mathbf{j}\}\ \text{kN}\cdot\text{m}$ (choosing $\mathbf{r}_B = \{4\mathbf{i} + 12\mathbf{j}\}\ \text{m}$ gives the identical vector).

> [!example] Worked Example 5. Resultant 3D moment of two forces on a bent rod (Hibbeler Example 4.4, p. 131)
> Two forces act on a bent rod attached to a flange at $O(0,0,0)$: $\mathbf{F}_1 = \{-60\mathbf{i} + 40\mathbf{j} + 20\mathbf{k}\}\ \text{lb}$ acts at $A(0, 5, 0)\ \text{ft}$, and $\mathbf{F}_2 = \{80\mathbf{i} + 40\mathbf{j} - 30\mathbf{k}\}\ \text{lb}$ acts at $B(4, 5, -2)\ \text{ft}$. Determine the resultant moment $(\mathbf{M}_R)_O$ about the flange at $O$.
>
> **Basis.** Sum individual cross products $(\mathbf{M}_R)_O = \mathbf{r}_A \times \mathbf{F}_1 + \mathbf{r}_B \times \mathbf{F}_2$.
>
> **Step 1: Compute $\mathbf{r}_A \times \mathbf{F}_1$ with $\mathbf{r}_A = \{5\mathbf{j}\}\ \text{ft}$**
> $$\mathbf{r}_A \times \mathbf{F}_1 = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 0 & 5\ \text{ft} & 0 \\ -60\ \text{lb} & 40\ \text{lb} & 20\ \text{lb} \end{vmatrix} = [(5)(20) - 0]\mathbf{i} - [0 - 0]\mathbf{j} + [0 - (5)(-60)]\mathbf{k} = \{100\mathbf{i} + 300\mathbf{k}\}\ \text{lb}\cdot\text{ft}$$
>
> **Step 2: Compute $\mathbf{r}_B \times \mathbf{F}_2$ with $\mathbf{r}_B = \{4\mathbf{i} + 5\mathbf{j} - 2\mathbf{k}\}\ \text{ft}$**
> $$\mathbf{r}_B \times \mathbf{F}_2 = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 4\ \text{ft} & 5\ \text{ft} & -2\ \text{ft} \\ 80\ \text{lb} & 40\ \text{lb} & -30\ \text{lb} \end{vmatrix}$$
> $$\mathbf{r}_B \times \mathbf{F}_2 = [5(-30) - (-2)(40)]\mathbf{i} - [4(-30) - (-2)(80)]\mathbf{j} + [4(40) - 5(80)]\mathbf{k} = \{-70\mathbf{i} - 40\mathbf{j} - 240\mathbf{k}\}\ \text{lb}\cdot\text{ft}$$
>
> **Step 3: Add the two moment vectors**
> $$(\mathbf{M}_R)_O = (100 - 70)\mathbf{i} + (0 - 40)\mathbf{j} + (300 - 240)\mathbf{k} = \{30\mathbf{i} - 40\mathbf{j} + 60\mathbf{k}\}\ \text{lb}\cdot\text{ft}$$
>
> > [!success] Answer
> > $(\mathbf{M}_R)_O = \{30\mathbf{i} - 40\mathbf{j} + 60\mathbf{k}\}\ \text{lb}\cdot\text{ft}$ (magnitude $78.1\ \text{lb}\cdot\text{ft}$).

---

## 2. Moment of a force about a specified axis

A hinge, shaft, or pipe elbow can rotate only about its physical axis $a$-$a'$, not freely in 3D space. Determining the turning tendency about that constrained line requires projecting the point moment $\mathbf{M}_O$ onto the unit vector $\mathbf{u}_a$ along the axis *(Hibbeler p. 145)*.

> [!info] Moment About a Specified Axis (Scalar Triple Product)
> The **moment $M_a$ of a force about an arbitrary axis $a$** is the orthogonal projection of $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$ (taken about any point $O$ on the $a$-axis) onto the unit vector $\mathbf{u}_a$ defining the axis direction *(Hibbeler pp. 145–146)*.
>
> Formula: $M_a = F\,d_a = \mathbf{u}_a \cdot (\mathbf{r} \times \mathbf{F}) = \begin{vmatrix} u_{ax} & u_{ay} & u_{az} \\ r_x & r_y & r_z \\ F_x & F_y & F_z \end{vmatrix}$
>
> Units: $\text{N}\cdot\text{m}$ or $\text{lb}_f\cdot\text{ft}$
>
> Example: if $\mathbf{u}_B = 0.8944\mathbf{i} + 0.4472\mathbf{j}$, $\mathbf{r}_D = 0.6\mathbf{i}\ \text{m}$, and $\mathbf{F} = -300\mathbf{k}\ \text{N}$, the determinant yields $M_{AB} = +80.5\ \text{N}\cdot\text{m}$.

Three rules govern the scalar triple product determinant *(Hibbeler pp. 146–147)*:
- Row 1 holds the dimensionless unit vector $\mathbf{u}_a$ (not an unnormalized direction vector), Row 2 holds $\mathbf{r}$ from **any point on axis $a$** to **any point on the line of action of $\mathbf{F}$**, and Row 3 holds $\mathbf{F}$.
- Once the signed scalar $M_a$ is found, the Cartesian vector along the axis is $\mathbf{M}_a = M_a\,\mathbf{u}_a$, where a negative scalar indicates a sense opposite to $\mathbf{u}_a$.
- If a force is **parallel to an axis** or **intersects the axis**, its moment about that axis is identically zero because Row 1 and Row 3 are parallel or $\mathbf{r}$ and $\mathbf{F}$ are collinear.

![[stat-2-02.png|480]]
*Moment about a specified axis: (a) projecting $\mathbf{M}_O = \mathbf{r}\times\mathbf{F}$ onto unit vector $\mathbf{u}_a$ gives $\mathbf{M}_a$, and (b) geometry of the cube diagonal axis $AB$ and force $\mathbf{F}$ in DAY 19 Lecture #5.*

> [!tip] Quick fact
> - Never skip normalizing the axis vector: using $\mathbf{r}_{AB}$ instead of $\mathbf{u}_{AB} = \mathbf{r}_{AB}/r_{AB}$ in Row 1 inflates $M_a$ by a factor of $L_{AB}$ *(Hibbeler p. 146)*.
> - For forces parallel to coordinate axes ($x, y, z$), scalar inspection $M_x = \sum F\,d_x$ is often faster than a $3\times 3$ determinant *(Hibbeler p. 147)*.

> [!example] Worked Example 6. Moment about an oblique rod axis (Hibbeler Example 4.8, p. 148)
> A bent pipe assembly lies on hinges along axis $AB$, where $A$ is at the origin $(0, 0, 0)$ and $B$ is at $(0.4\ \text{m}, 0.2\ \text{m}, 0)$. The pipe arm rises $0.3\ \text{m}$ along $+z$ from $A$ and extends $0.6\ \text{m}$ in $+x$ to $C(0.6\ \text{m}, 0, 0.3\ \text{m})$, where a vertical downward force $\mathbf{F} = \{-300\mathbf{k}\}\ \text{N}$ acts toward $D(0.6\ \text{m}, 0, 0)$. Determine the moment $\mathbf{M}_{AB}$ as a Cartesian vector.
>
> **Basis.** Use $M_{AB} = \mathbf{u}_B \cdot (\mathbf{r}_D \times \mathbf{F})$ with $\mathbf{r}_D$ directed from $A(0,0,0)$ on the $AB$ axis to $D(0.6,0,0)$ on the line of action of $\mathbf{F}$.
>
> **Step 1: Compute the unit vector $\mathbf{u}_B$ along axis $AB$**
> $$\mathbf{r}_B = \{0.4\mathbf{i} + 0.2\mathbf{j}\}\ \text{m}, \qquad r_B = \sqrt{(0.4\ \text{m})^2 + (0.2\ \text{m})^2} = \sqrt{0.20\ \text{m}^2} = 0.44721\ \text{m}$$
> $$\mathbf{u}_B = \frac{0.4\mathbf{i} + 0.2\mathbf{j}}{0.44721} = 0.89443\mathbf{i} + 0.44721\mathbf{j}$$
>
> **Step 2: Evaluate the scalar triple product**
> $$M_{AB} = \begin{vmatrix} 0.89443 & 0.44721 & 0 \\ 0.6\ \text{m} & 0 & 0 \\ 0 & 0 & -300\ \text{N} \end{vmatrix}$$
> $$M_{AB} = 0.89443(0) - 0.44721[(0.6\ \text{m})(-300\ \text{N}) - 0] + 0 = +80.498\ \text{N}\cdot\text{m}$$
>
> **Step 3: Express as a Cartesian vector along $AB$**
> $$\mathbf{M}_{AB} = M_{AB}\,\mathbf{u}_B = (80.498\ \text{N}\cdot\text{m})(0.89443\mathbf{i} + 0.44721\mathbf{j}) = \{72.00\mathbf{i} + 36.00\mathbf{j}\}\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $\mathbf{M}_{AB} = \{72.0\mathbf{i} + 36.0\mathbf{j}\}\ \text{N}\cdot\text{m}$.

> [!example] Worked Example 7. Moment about a cube body diagonal (DAY 19 Lec #5)
> A cube of side $a$ has its back-bottom-left corner at $A(0, 0, 0)$ with coordinate unit vectors $\mathbf{i}$ right, $\mathbf{j}$ up, and $\mathbf{k}$ forward. Body diagonal $AB$ runs from $A(0, 0, 0)$ to the front-top-right corner $B(a, a, a)$. A force of magnitude $F$ acts along the top-face diagonal from $(a, a, 0)$ toward $(0, a, a)$. Determine the magnitude of the moment of $F$ about diagonal $AB$.[^day19-cube-typo]
>
> **Basis.** Evaluate $M_{AB} = \mathbf{u}_{AB} \cdot (\mathbf{r} \times \mathbf{F})$ with $\mathbf{r}$ from $A(0,0,0)$ to the point $(a, a, 0)$ on the line of action of $\mathbf{F}$.
>
> **Step 1: Write $\mathbf{u}_{AB}$, $\mathbf{r}$, and $\mathbf{F}$**
> $$\mathbf{u}_{AB} = \frac{a\mathbf{i} + a\mathbf{j} + a\mathbf{k}}{\sqrt{a^2 + a^2 + a^2}} = \frac{1}{\sqrt{3}}(\mathbf{i} + \mathbf{j} + \mathbf{k})$$
> $$\mathbf{r} = a\mathbf{i} + a\mathbf{j}$$
> $$\mathbf{F} = F\,\frac{(0 - a)\mathbf{i} + (a - a)\mathbf{j} + (a - 0)\mathbf{k}}{\sqrt{(-a)^2 + 0 + a^2}} = \frac{F}{\sqrt{2}}(-\mathbf{i} + \mathbf{k})$$
>
> **Step 2: Evaluate the scalar triple product**
> $$M_{AB} = \frac{aF}{\sqrt{6}} \begin{vmatrix} 1 & 1 & 1 \\ 1 & 1 & 0 \\ -1 & 0 & 1 \end{vmatrix} = \frac{aF}{\sqrt{6}}\left[1(1 - 0) - 1(1 - 0) + 1(0 - (-1))\right] = \frac{aF}{\sqrt{6}}(1 - 1 + 1) = \frac{1}{\sqrt{6}}\,aF$$
>
> > [!success] Answer
> > $|M_{AB}| = \dfrac{1}{\sqrt{6}}\,aF \approx 0.408\,aF$ (Option B in DAY 19 Lec #5).

---

## 3. Moment of a couple and equivalent couples

Two parallel forces of equal magnitude and opposite direction separated by a perpendicular distance $d$ have a zero net force ($\mathbf{F} + (-\mathbf{F}) = \mathbf{0}$) yet create pure rotational tendency *(Hibbeler p. 154; Capote & Mandawe p. 342)*.

> [!info] Couple Moment ($\mathbf{M} = \mathbf{r} \times \mathbf{F}$)
> A **couple** consists of two parallel forces equal in magnitude, opposite in sense, and non-collinear *(Hibbeler p. 154)*. Because the sum of their moments about any arbitrary point $O$ depends only on the relative position vector $\mathbf{r}$ from the line of action of $-\mathbf{F}$ to $\mathbf{F}$, a couple moment is a **free vector** that can be applied anywhere on the rigid body *(Hibbeler pp. 154–155)*.
>
> Formula: $M = F\,d$ (scalar); $\mathbf{M} = \mathbf{r} \times \mathbf{F}$ (vector)
>
> Units: $\text{N}\cdot\text{m}$ or $\text{lb}_f\cdot\text{ft}$
>
> Example: two $40\ \text{N}$ forces acting in opposite horizontal directions across an $8\ \text{cm}$ disk diameter create $M = (40\ \text{N})(0.08\ \text{m}) = 3.20\ \text{N}\cdot\text{m}$.

Because a couple moment is a free vector, **two couples are equivalent** whenever they produce the same moment vector $\mathbf{M}$ (same magnitude, same sense, and parallel planes / axes), regardless of the individual force sizes or spacing *(Hibbeler p. 155)*. When multiple couples act on a body, their resultant is simply the vector sum:

$$\mathbf{M}_R = \sum (\mathbf{r} \times \mathbf{F}) = \sum \mathbf{M}_i$$

![[stat-2-03.png|480]]
*Couple moments: (a) parallel equal-opposite pair separated by $d$ producing a free couple vector $M$, (b) replacing a central force and a couple with a single shifted force in DAY 19 #12, and (c) vector addition of 3D couples in Hibbeler Example 4.13.*

> [!tip] Quick fact
> - A couple produces **zero translational effect** ($\sum \mathbf{F} = \mathbf{0}$); no single force can ever replace a couple, and no single couple can alter the resultant force of a system *(Hibbeler pp. 154, 169)*.
> - Moving a couple moment from one corner of a bracket to another does **not** change its value or require adding any extra moment *(Hibbeler p. 155)*.

> [!example] Worked Example 8. Couple moment on a gear by component resolution (Hibbeler Example 4.11, p. 157)
> Two opposite forces of magnitude $F = 600\ \text{N}$ act on a gear of radius $r = 0.2\ \text{m}$ centered at $O$: one pushes downward-left at $30^\circ$ below horizontal at the rightmost point $A(0.2\ \text{m}, 0)$, and the other pushes upward-right at $30^\circ$ above horizontal at the bottom point $(0, -0.2\ \text{m})$. Determine the magnitude and sense of the couple moment.
>
> **Basis.** Resolve each force into horizontal and vertical components and sum moments about $O$ (CCW $+$). At $A(0.2\ \text{m}, 0)$, the horizontal component passes through $O$; at $(0, -0.2\ \text{m})$, the vertical component passes through $O$.
>
> **Step 1: Sum moments of the active components about $O$ (CCW $+$)**
> $$M = +(600\cos 30^\circ\ \text{N})(0.2\ \text{m}) - (600\sin 30^\circ\ \text{N})(0.2\ \text{m})$$
> $$M = (519.62\ \text{N})(0.2\ \text{m}) - (300.0\ \text{N})(0.2\ \text{m}) = 103.92\ \text{N}\cdot\text{m} - 60.00\ \text{N}\cdot\text{m} = +43.92\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $M = 43.9\ \text{N}\cdot\text{m}$ counterclockwise.

> [!example] Worked Example 9. Resultant of two 3D couples on a pipe column (Hibbeler Example 4.13, p. 159)
> A pipe column carries two couples: (1) two vertical $150\ \text{N}$ forces at $A$ ($+x$ side) and $B$ ($-x$ side) separated by $0.4\ \text{m}$ along the $y$-axis (causing rotation about $+x$), and (2) two $125\ \text{N}$ forces at $C$ and $D$ separated by $0.3\ \text{m}$ along the $x$-axis ($\mathbf{r}_{DC} = \{0.3\mathbf{i}\}\ \text{m}$), where $\mathbf{F}_C$ lies in the $y$-$z$ plane along a $3$-$4$-$5$ slope ($+y$ and $-z$). Find the resultant couple moment $\mathbf{M}_R$.
>
> **Basis.** Compute $\mathbf{M}_1$ by scalar $Fd$ + right-hand rule and $\mathbf{M}_2 = \mathbf{r}_{DC} \times \mathbf{F}_C$, then add as free vectors.
>
> **Step 1: Determine $\mathbf{M}_1$ for the $150\ \text{N}$ couple**
> $$M_1 = (150\ \text{N})(0.4\ \text{m}) = 60.0\ \text{N}\cdot\text{m} \implies \mathbf{M}_1 = \{60\mathbf{i}\}\ \text{N}\cdot\text{m}$$
>
> **Step 2: Determine $\mathbf{M}_2$ for the $125\ \text{N}$ couple**
> $$\mathbf{F}_C = 125\ \text{N}\left(\frac{4}{5}\mathbf{j} - \frac{3}{5}\mathbf{k}\right) = \{100\mathbf{j} - 75\mathbf{k}\}\ \text{N}$$
> $$\mathbf{M}_2 = (0.3\mathbf{i}\ \text{m}) \times (100\mathbf{j} - 75\mathbf{k})\ \text{N} = 30.0(\mathbf{i}\times\mathbf{j}) - 22.5(\mathbf{i}\times\mathbf{k}) = \{22.5\mathbf{j} + 30.0\mathbf{k}\}\ \text{N}\cdot\text{m}$$
>
> **Step 3: Add the two couple vectors**
> $$\mathbf{M}_R = \mathbf{M}_1 + \mathbf{M}_2 = \{60.0\mathbf{i} + 22.5\mathbf{j} + 30.0\mathbf{k}\}\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $\mathbf{M}_R = \{60\mathbf{i} + 22.5\mathbf{j} + 30\mathbf{k}\}\ \text{N}\cdot\text{m}$ (magnitude $70.8\ \text{N}\cdot\text{m}$).

> [!example] Worked Example 10. Shifting a central force to absorb a couple (DAY 19 Lec #12 / Take-Home #13)
> A circular disk of radius $r = 4\ \text{cm}$ has a $320\ \text{N}$ force acting through its center $O$ at an unknown angle $\theta$ above the horizontal axis $AB$, together with a couple formed by two horizontal $40\ \text{N}$ forces: the top force acts left at $(0, +4\ \text{cm})$ and the bottom force acts right at $(0, -4\ \text{cm})$. All forces are replaced by a single $320\ \text{N}$ force $F_B$ acting at the right edge $B(4\ \text{cm}, 0)$, parallel to the original $320\ \text{N}$ force. Find $\theta$.
>
> **Basis.** For equivalence, both systems must produce the same moment about center $O$ (taking CCW as positive).
>
> **Step 1: Compute the original moment about $O$**
> The $320\ \text{N}$ force passes through $O$ ($M = 0$). The two $40\ \text{N}$ forces form a CCW couple separated by the diameter $d = 2r = 8\ \text{cm}$:
> $$M_{O,\text{orig}} = (40\ \text{N})(8\ \text{cm}) = +320\ \text{N}\cdot\text{cm} \quad (+3.20\ \text{N}\cdot\text{m})$$
>
> **Step 2: Equate to the moment of the shifted force $F_B = 320\ \text{N}$ at $B(4\ \text{cm}, 0)$**
> The horizontal component $320\cos\theta$ passes through $O$; only the upward vertical component $320\sin\theta$ produces a CCW moment about $O$:
> $$M_{O,\text{eq}} = (320\sin\theta\ \text{N})(4\ \text{cm}) = 320\ \text{N}\cdot\text{cm}$$
> $$\sin\theta = \frac{320\ \text{N}\cdot\text{cm}}{(320\ \text{N})(4\ \text{cm})} = 0.2500 \implies \theta = \arcsin(0.2500) = 14.4775^\circ$$
>
> > [!success] Answer
> > $\theta = 14.48^\circ$ (Option A in DAY 19 TH #13).

---

## 4. Simplification of force-couple systems and wrench reduction

### 4.1 Equivalent force-couple system at a reference point $O$

When a force $\mathbf{F}$ acts at point $A$ at perpendicular distance $d$ from a chosen reference point $O$, adding equal and opposite forces $\mathbf{F}$ and $-\mathbf{F}$ at $O$ preserves external equilibrium and reveals that moving $\mathbf{F}$ off its line of action to $O$ requires introducing a **couple moment** $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$ *(Hibbeler pp. 166–167)*. Extending this across all forces and couples yields the general equivalence relations:

$$\mathbf{F}_R = \sum \mathbf{F}, \qquad (\mathbf{M}_R)_O = \sum \mathbf{M}_O + \sum \mathbf{M}$$

For a coplanar system in the $x$-$y$ plane, these become three scalar equations *(Hibbeler p. 167; Capote & Mandawe p. 342)*:

$$(F_R)_x = \sum F_x, \qquad (F_R)_y = \sum F_y, \qquad (M_R)_O = \sum M_O + \sum M$$

with resultant magnitude $R = F_R = \sqrt{(\sum F_x)^2 + (\sum F_y)^2}$ and direction $\theta = \tan^{-1}\!\left(\dfrac{\sum F_y}{\sum F_x}\right)$ adjusted for the proper quadrant.[^capote-resultant-print] In 3D, Capote & Mandawe (p. 343) express the resultant direction through its direction cosines $\cos\alpha = \sum F_x / R$, $\cos\beta = \sum F_y / R$, and $\cos\gamma = \sum F_z / R$.

> [!info] Equivalent Force-Couple System
> A **force-couple system at point $O$** replaces any collection of forces and free couples with a single resultant force $\mathbf{F}_R$ applied at $O$ and a single resultant couple moment $(\mathbf{M}_R)_O$ that produce the exact same external translation, rotation, and support reactions *(Hibbeler pp. 166–167)*.
>
> Formula: $\mathbf{F}_R = \sum \mathbf{F}$, $\quad (\mathbf{M}_R)_O = \sum (\mathbf{r}\times\mathbf{F}) + \sum \mathbf{M}$
>
> Units: $\text{N}$ or $\text{lb}_f$ for $\mathbf{F}_R$; $\text{N}\cdot\text{m}$ or $\text{lb}_f\cdot\text{ft}$ for $(\mathbf{M}_R)_O$.

![[stat-2-04.png|480]]
*System reduction: (a) moving a force off its line of action to $O$ introduces a couple $M = Fd$, (b) angle bracket of DAY 19 #13, and (c) reducing a 3D system to a wrench at point $P$ offset by $d = M_\perp / F_R$.*

> [!tip] Quick fact
> - Moving an existing **free couple** to $O$ keeps its moment unchanged; **only forces** that do not pass through $O$ generate $\mathbf{r} \times \mathbf{F}$ moments about $O$ *(Hibbeler p. 167)*.
> - Equal and opposite forces forming a couple cancel out in $\sum \mathbf{F}$ ($\mathbf{F}_R$ contribution $= 0$), so they contribute **only** to $(\mathbf{M}_R)_O$ *(Hibbeler p. 170)*.

> [!example] Worked Example 11. Coplanar force-couple reduction (Hibbeler Example 4.15, p. 170)
> A horizontal beam anchored at $O$ carries a $750\ \text{N}$ downward force at $x = 1.25\ \text{m}$, a $500\ \text{N}$ force at $x = 2.5\ \text{m}$, $y = 1\ \text{m}$ acting upward-right at a $3$-$4$-$5$ slope ($3$ horizontal, $4$ vertical), and a $200\ \text{N}$ CCW couple on a $1\ \text{m}$ vertical crossbar at the right end. Replace this system by an equivalent resultant force and couple moment at $O$.
>
> **Basis.** Resolve the $500\ \text{N}$ force, sum $x$ and $y$ forces (ignoring the balanced $200\ \text{N}$ couple in $\sum \mathbf{F}$), and sum moments about $O$ (CCW $+$).
>
> **Step 1: Force summation**
> $$(F_R)_x = \left(\frac{3}{5}\right)(500\ \text{N}) = +300.0\ \text{N} \rightarrow$$
> $$(F_R)_y = \left(\frac{4}{5}\right)(500\ \text{N}) - 750\ \text{N} = 400.0\ \text{N} - 750\ \text{N} = -350.0\ \text{N} \downarrow$$
> $$F_R = \sqrt{(300.0\ \text{N})^2 + (-350.0\ \text{N})^2} = 460.98\ \text{N}, \qquad \theta = \tan^{-1}\left(\frac{350.0\ \text{N}}{300.0\ \text{N}}\right) = 49.40^\circ\ \text{below }+x$$
>
> **Step 2: Moment summation about $O$ (CCW $+$)**
> $$(M_R)_O = (400.0\ \text{N})(2.5\ \text{m}) - (300.0\ \text{N})(1.0\ \text{m}) - (750\ \text{N})(1.25\ \text{m}) + (200\ \text{N})(1.0\ \text{m})$$
> $$(M_R)_O = 1000.0 - 300.0 - 937.5 + 200.0 = -37.5\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $F_R = 461\ \text{N}$ at $49.4^\circ$ below $+x$ ($\searrow$); $(M_R)_O = 37.5\ \text{N}\cdot\text{m}$ clockwise.

> [!example] Worked Example 12. Angle bracket equivalent system at pin $A$ (DAY 19 Lec #13 / Take-Home #41)
> A U-shaped angle bracket has pin $A$ at its bottom-left corner $(0, 0)$. Three forces and a couple act on it: $200\ \text{N}$ pointing left at $(0, 13\ \text{cm})$; $150\ \text{N}$ acting downward-left at a $3$-$4$-$5$ slope ($3$ left, $4$ down) at $(15\ \text{cm}, 0)$; $150\ \text{N}$ pointing upward at $(30\ \text{cm}, 6\ \text{cm})$; and a $50\ \text{N}\cdot\text{m}$ counterclockwise free couple at $(30\ \text{cm}, 0)$. Determine the equivalent force-couple system at point $A$.[^day19-bracket-couple]
>
> **Basis.** Convert all centimeter arms to meters ($1\ \text{cm} = 0.01\ \text{m}$), sum forces along $+x$ right and $+y$ up, and sum moments about $A$ (CCW $+$).
>
> **Step 1: Force summation**
> $$(F_R)_x = -200\ \text{N} - (150\ \text{N})\left(\frac{3}{5}\right) = -200\ \text{N} - 90\ \text{N} = -290.0\ \text{N}$$
> $$(F_R)_y = -(150\ \text{N})\left(\frac{4}{5}\right) + 150\ \text{N} = -120\ \text{N} + 150\ \text{N} = +30.0\ \text{N}$$
> $$F_R = \sqrt{(-290.0\ \text{N})^2 + (30.0\ \text{N})^2} = 291.55\ \text{N}$$
> Because $(F_R)_x < 0$ and $(F_R)_y > 0$, $\mathbf{F}_R$ lies in Quadrant II:
> $$\theta = 180^\circ - \tan^{-1}\left(\frac{30.0\ \text{N}}{290.0\ \text{N}}\right) = 180^\circ - 5.91^\circ = 174.09^\circ$$
>
> **Step 2: Moment summation about $A$ (CCW $+$)**
> $$(M_R)_A = +(200\ \text{N})(0.13\ \text{m}) - (120\ \text{N})(0.15\ \text{m}) + (150\ \text{N})(0.30\ \text{m}) + 50\ \text{N}\cdot\text{m}$$
> $$(M_R)_A = 26.0\ \text{N}\cdot\text{m} - 18.0\ \text{N}\cdot\text{m} + 45.0\ \text{N}\cdot\text{m} + 50.0\ \text{N}\cdot\text{m} = +103.0\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $F_R = 292\ \text{N}$ at $174.1^\circ$; $(M_R)_A = +103\ \text{N}\cdot\text{m}$ CCW (Option B in DAY 19 Lec #13 / TH #41).

> [!example] Worked Example 13. 3D force-couple reduction at column base (Hibbeler Example 4.16, p. 171)
> A vertical column anchored at $O(0,0,0)$ rises $1\ \text{m}$ along $+z$ to $C(0, 0, 1\ \text{m})$ and carries an arm to $B(-0.15\ \text{m}, 0.1\ \text{m}, 1\ \text{m})$. It is subjected to $\mathbf{F}_1 = \{-800\mathbf{k}\}\ \text{N}$ at $C$, $F_2 = 300\ \text{N}$ acting along line $CB$, and a couple moment $\mathbf{M} = \{-400\mathbf{j} + 300\mathbf{k}\}\ \text{N}\cdot\text{m}$ (magnitude $500\ \text{N}\cdot\text{m}$ at a $3$-$4$-$5$ slope in the $y$-$z$ plane). Replace the loading by an equivalent system at $O$.
>
> **Basis.** Express $\mathbf{F}_2 = 300\,\mathbf{u}_{CB}$ as a Cartesian vector, then evaluate $\mathbf{F}_R = \sum \mathbf{F}$ and $(\mathbf{M}_R)_O = \mathbf{M} + \mathbf{r}_C \times \mathbf{F}_1 + \mathbf{r}_B \times \mathbf{F}_2$.
>
> **Step 1: Resolve $\mathbf{F}_2$ and sum forces**
> $$\mathbf{r}_{CB} = \{-0.15\mathbf{i} + 0.1\mathbf{j}\}\ \text{m}, \qquad r_{CB} = \sqrt{(-0.15\ \text{m})^2 + (0.1\ \text{m})^2} = 0.18028\ \text{m}$$
> $$\mathbf{F}_2 = (300\ \text{N})\left(\frac{-0.15\mathbf{i} + 0.1\mathbf{j}}{0.18028}\right) = \{-249.62\mathbf{i} + 166.41\mathbf{j}\}\ \text{N}$$
> $$\mathbf{F}_R = \mathbf{F}_1 + \mathbf{F}_2 = \{-249.6\mathbf{i} + 166.4\mathbf{j} - 800\mathbf{k}\}\ \text{N}$$
>
> **Step 2: Sum moments about $O$**
> Since $\mathbf{r}_C = \{1\mathbf{k}\}\ \text{m}$ is parallel to $\mathbf{F}_1 = \{-800\mathbf{k}\}\ \text{N}$, $\mathbf{r}_C \times \mathbf{F}_1 = \mathbf{0}$.
> $$\mathbf{r}_B \times \mathbf{F}_2 = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ -0.15\ \text{m} & 0.1\ \text{m} & 1\ \text{m} \\ -249.62\ \text{N} & 166.41\ \text{N} & 0 \end{vmatrix} = \{-166.41\mathbf{i} - 249.62\mathbf{j}\}\ \text{N}\cdot\text{m}$$
> $$(\mathbf{M}_R)_O = (-400\mathbf{j} + 300\mathbf{k}) + (-166.41\mathbf{i} - 249.62\mathbf{j}) = \{-166.4\mathbf{i} - 649.6\mathbf{j} + 300\mathbf{k}\}\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $\mathbf{F}_R = \{-250\mathbf{i} + 166\mathbf{j} - 800\mathbf{k}\}\ \text{N}$; $(\mathbf{M}_R)_O = \{-166\mathbf{i} - 650\mathbf{j} + 300\mathbf{k}\}\ \text{N}\cdot\text{m}$.

### 4.2 Further reduction to a single resultant force or a wrench

An equivalent force-couple system $(\mathbf{F}_R, (\mathbf{M}_R)_O)$ can be simplified further to a **single resultant force $\mathbf{F}_R$** (with zero couple) **if and only if $\mathbf{F}_R$ and $(\mathbf{M}_R)_O$ are mutually perpendicular** ($\mathbf{F}_R \cdot (\mathbf{M}_R)_O = 0$) *(Hibbeler p. 177)*. Three standard force systems automatically satisfy this condition *(Hibbeler pp. 177–179)*:

1. **Concurrent force system:** All lines of action meet at $O$, so $(\mathbf{M}_R)_O = \mathbf{0}$ and $\mathbf{F}_R = \sum \mathbf{F}$ acts at $O$.
2. **Coplanar force system:** $\mathbf{F}_R$ lies in the $x$-$y$ plane while $(\mathbf{M}_R)_O$ points along $\pm\mathbf{k}$, perpendicular to the plane. Shifting $\mathbf{F}_R$ a perpendicular distance $d = |(M_R)_O|/F_R$ from $O$ eliminates the couple (Capote & Mandawe p. 342: $R\,d = \sum M$).
3. **Parallel force system (in 3D):** All forces align along one axis (say $z$), so $\mathbf{F}_R$ is along $z$ while $(\mathbf{M}_R)_O$ lies in the $x$-$y$ plane. Matching moments about $x$ and $y$ fixes the point $P(x, y)$ where $\mathbf{F}_R$ acts: $F_R\,y = \sum M_x$ and $F_R\,x = \sum M_y$ (sign-checked via the right-hand rule).

When a general 3D system has $(\mathbf{M}_R)_O$ **not perpendicular** to $\mathbf{F}_R$ (for instance, Worked Example 13 above), it cannot reduce to a single force. Instead, decompose $(\mathbf{M}_R)_O$ into a **parallel (collinear) component** $\mathbf{M}_\parallel$ and a **perpendicular component** $\mathbf{M}_\perp$ *(Hibbeler p. 179)*:[^hibbeler-wrench-notation]

$$M_\parallel = (\mathbf{M}_R)_O \cdot \mathbf{u}_{F_R}, \qquad \mathbf{M}_\parallel = M_\parallel\,\mathbf{u}_{F_R}, \qquad \mathbf{M}_\perp = (\mathbf{M}_R)_O - \mathbf{M}_\parallel$$

Shifting $\mathbf{F}_R$ by $d = \|\mathbf{M}_\perp\| / F_R$ along the axis perpendicular to both $\mathbf{F}_R$ and $\mathbf{M}_\perp$ absorbs $\mathbf{M}_\perp$, leaving only $\mathbf{F}_R$ and the collinear couple $\mathbf{M}_\parallel$ acting along the same line through $P$.

> [!info] Wrench (or Screw)
> A **wrench** is the simplest possible equivalent representation of any general 3D force and couple system, consisting of a single resultant force $\mathbf{F}_R$ and a collinear couple moment $\mathbf{M}_\parallel$ acting along the same axis through point $P$ *(Hibbeler p. 179)*.
>
> Formula: $M_\parallel = (\mathbf{M}_R)_O \cdot \mathbf{u}_{F_R}$, $\quad d = \dfrac{\|\mathbf{M}_\perp\|}{F_R}$
>
> Units: $M_\parallel$ in $\text{N}\cdot\text{m}$ ($\text{lb}_f\cdot\text{ft}$); $d$ in $\text{m}$ ($\text{ft}$).

> [!example] Worked Example 14. Reducing a coplanar beam system to a single resultant (Hibbeler Example 4.17, p. 180)
> A $6\ \text{m}$ horizontal beam pinned at $O$ ($x = 0$) carries a $4\ \text{kN}$ downward force at $x = 1.5\ \text{m}$, a $15\ \text{kN}\cdot\text{m}$ clockwise free couple, and an $8\ \text{kN}$ upward-right force at a $3$-$4$-$5$ slope ($3$ right, $4$ up) applied $0.5\ \text{m}$ above the beam centerline at $x = 4.5\ \text{m}$. Replace this system by an equivalent single resultant force and find where its line of action crosses the beam centerline from $O$.
>
> **Basis.** Compute $(F_R)_x$ and $(F_R)_y$, then equate the moment of $\mathbf{F}_R$ placed at $(d, 0)$ about $O$ to $\sum M_O$ (CCW $+$).
>
> **Step 1: Force summation**
> $$(F_R)_x = (8\ \text{kN})\left(\frac{3}{5}\right) = 4.80\ \text{kN} \rightarrow$$
> $$(F_R)_y = -4\ \text{kN} + (8\ \text{kN})\left(\frac{4}{5}\right) = -4.00\ \text{kN} + 6.40\ \text{kN} = +2.40\ \text{kN} \uparrow$$
> $$F_R = \sqrt{(4.80\ \text{kN})^2 + (2.40\ \text{kN})^2} = 5.367\ \text{kN}, \qquad \theta = \tan^{-1}\left(\frac{2.40\ \text{kN}}{4.80\ \text{kN}}\right) = 26.57^\circ\ \text{above }+x$$
>
> **Step 2: Locate the $x$-intercept $d$ along the beam centerline**
> Because $(F_R)_x$ passes through $O$, only $(F_R)_y$ creates a moment about $O$:
> $$(2.40\ \text{kN})\,d = -(4\ \text{kN})(1.5\ \text{m}) - 15\ \text{kN}\cdot\text{m} - (4.80\ \text{kN})(0.5\ \text{m}) + (6.40\ \text{kN})(4.5\ \text{m})$$
> $$(2.40\ \text{kN})\,d = -6.00 - 15.00 - 2.40 + 28.80 = +5.40\ \text{kN}\cdot\text{m}$$
> $$d = \frac{5.40\ \text{kN}\cdot\text{m}}{2.40\ \text{kN}} = 2.25\ \text{m}$$
>
> > [!success] Answer
> > $F_R = 5.37\ \text{kN}$ at $26.6^\circ$ above $+x$; its line of action crosses the beam $2.25\ \text{m}$ right of $O$.

> [!example] Worked Example 15. Parallel 3D forces on a slab (Hibbeler Example 4.19, p. 182)
> A horizontal slab in the $x$-$y$ plane carries four vertical forces along $z$: $500\ \text{N}$ downward at $(0, 0)$, $600\ \text{N}$ downward at $(8\ \text{m}, 0)$, $100\ \text{N}$ upward at $(6\ \text{m}, 5\ \text{m})$, and $400\ \text{N}$ downward at $(0, 10\ \text{m})$. Determine the equivalent single resultant force and its $(x, y)$ point of application.
>
> **Basis.** Sum vertical forces along $+z$ upward, then apply the right-hand rule for moments about the $x$ and $y$ axes.
>
> **Step 1: Resultant force magnitude and sense**
> $$F_R = -500\ \text{N} - 600\ \text{N} + 100\ \text{N} - 400\ \text{N} = -1400\ \text{N} \quad (1400\ \text{N}\ \text{downward})$$
>
> **Step 2: Equate moments about the $x$-axis to locate $y$**
> A downward force of $1400\ \text{N}$ at $+y$ creates a negative $x$-axis moment $-(1400\ \text{N})y$:
> $$-(1400\ \text{N})y = (500\ \text{N})(0) + (600\ \text{N})(0) + (100\ \text{N})(5\ \text{m}) - (400\ \text{N})(10\ \text{m})$$
> $$-(1400\ \text{N})y = -3500\ \text{N}\cdot\text{m} \implies y = 2.50\ \text{m}$$
>
> **Step 3: Equate moments about the $y$-axis to locate $x$**
> A downward force of $1400\ \text{N}$ at $+x$ creates a positive $y$-axis moment $+(1400\ \text{N})x$:
> $$+(1400\ \text{N})x = +(600\ \text{N})(8\ \text{m}) - (100\ \text{N})(6\ \text{m}) + (400\ \text{N})(0) + (500\ \text{N})(0)$$
> $$+(1400\ \text{N})x = 4200\ \text{N}\cdot\text{m} \implies x = 3.00\ \text{m}$$
>
> > [!success] Answer
> > $F_R = 1400\ \text{N}$ downward acting at $P(3.00\ \text{m}, 2.50\ \text{m}, 0)$.

---

## 5. Reduction of a simple distributed loading

Beams and retaining walls often carry fluid pressure, soil pressure, or dead weight across a surface as pressure $p(x)$ ($\text{Pa} = \text{N/m}^2$ or $\text{lb}_f/\text{ft}^2$). Multiplying $p(x)$ by a constant member width $b$ yields a **line-load intensity** $w(x) = p(x)\,b$ in $\text{N/m}$ or $\text{lb}_f/\text{ft}$ *(Hibbeler p. 190)*.

> [!info] Coplanar Distributed Loading Resultant
> Any coplanar distributed load $w(x)$ over length $L$ reduces to a **single equivalent resultant force $F_R$** equal in magnitude to the total area under the load curve $w(x)$, acting along a line passing through the **centroid $\bar{x}$ of that area** *(Hibbeler pp. 190–191)*.
>
> Formula: $F_R = \displaystyle\int_0^L w(x)\,dx = A, \qquad \bar{x} = \dfrac{\displaystyle\int_0^L x\,w(x)\,dx}{\displaystyle\int_0^L w(x)\,dx} = \dfrac{\displaystyle\int_A x\,dA}{A}$
>
> Units: $F_R$ in $\text{N}$ or $\text{lb}_f$; $\bar{x}$ in $\text{m}$ or $\text{ft}$

For standard load profiles that recur on board exams, memorize the area and centroid formulas below instead of re-integrating every time *(Hibbeler pp. 191–194)*:

| Load shape ($0 \le x \le L$) | Load equation $w(x)$ | Resultant $F_R$ (Area) | Centroid $\bar{x}$ from $x=0$ |
|---|---|---|---|
| Uniform (rectangular) | $w_0$ | $w_0 L$ | $\dfrac{L}{2}$ |
| Triangular (zero at $x=0$, $w_0$ at $x=L$) | $w_0 \dfrac{x}{L}$ | $\dfrac{1}{2} w_0 L$ | $\dfrac{2}{3} L$ ($\dfrac{1}{3} L$ from tall end) |
| Trapezoidal ($w_1$ at $x=0$, $w_2$ at $x=L$) | $w_1 + (w_2 - w_1)\dfrac{x}{L}$ | $\dfrac{w_1 + w_2}{2} L$ | $\dfrac{L}{3}\left(\dfrac{w_1 + 2w_2}{w_1 + w_2}\right)$ |
| Parabolic spandrel ($w=0$ tangent at $x=0$) | $w_{\max}\left(\dfrac{x}{L}\right)^2$ | $\dfrac{1}{3} w_{\max} L$ | $\dfrac{3}{4} L$ |

![[stat-2-05.png|480]]
*Distributed loading reduction library: (a) uniform rectangular load, (b) triangular load, (c) trapezoidal load split into rectangular and triangular parts, and (d) parabolic spandrel load.*

> [!tip] Quick fact
> - Always locate the resultant of a **triangle** at $\frac{1}{3}$ of the base measured **from the tall (90-degree) side**, which is $\frac{2}{3}$ of the base measured from the pointed vertex *(Hibbeler p. 193)*.
> - A **trapezoidal load** requires no memorized formula if you split it horizontally into a rectangle ($F_2$) plus a triangle ($F_1$), then take moments $\bar{x} F_R = \bar{x}_1 F_1 + \bar{x}_2 F_2$ *(Hibbeler p. 194)*.

> [!example] Worked Example 16. Parabolic distributed loading by integration (Hibbeler Example 4.21, p. 192)
> A horizontal shaft of length $L = 2\ \text{m}$ carries a downward parabolic distributed load $w(x) = 60x^2\ \text{N/m}$ with peak intensity $w = 240\ \text{N/m}$ at $x = 2\ \text{m}$. Determine the magnitude and location $\bar{x}$ (from $O$ at $x = 0$) of the equivalent resultant force.
>
> **Basis.** Integrate $dA = w(x)\,dx$ from $0$ to $2\ \text{m}$ for $F_R$ and $x\,dA$ for the first moment.
>
> **Step 1: Compute the resultant force $F_R$**
> $$F_R = \int_0^{2\ \text{m}} 60x^2\,dx = \left[60\left(\frac{x^3}{3}\right)\right]_0^{2\ \text{m}} = 20\left[(2\ \text{m})^3 - 0\right] = 160.0\ \text{N}\ \text{(downward)}$$
>
> **Step 2: Compute the centroidal coordinate $\bar{x}$**
> $$\bar{x} = \frac{\int_0^{2\ \text{m}} x(60x^2)\,dx}{160.0\ \text{N}} = \frac{\left[60\left(\frac{x^4}{4}\right)\right]_0^{2\ \text{m}}}{160.0\ \text{N}} = \frac{15(2\ \text{m})^4\ \text{N}\cdot\text{m}}{160.0\ \text{N}} = \frac{240\ \text{N}\cdot\text{m}}{160.0\ \text{N}} = 1.50\ \text{m}$$
> (Cross-check by table: $F_R = \frac{1}{3}(240\ \text{N/m})(2\ \text{m}) = 160\ \text{N}$ and $\bar{x} = \frac{3}{4}(2\ \text{m}) = 1.50\ \text{m}$.)
>
> > [!success] Answer
> > $F_R = 160\ \text{N}$ downward at $\bar{x} = 1.50\ \text{m}$ from $O$.

> [!example] Worked Example 17. Surface pressure reduced to triangular line load (Hibbeler Example 4.22, p. 193)
> A linear surface pressure $p(x) = 800x\ \text{Pa}$ acts downward across the top face of a beam of width $b = 0.2\ \text{m}$ and length $L = 9\ \text{m}$ (reaching $7200\ \text{Pa}$ at $x = 9\ \text{m}$). Find the magnitude and location of the equivalent resultant force.
>
> **Basis.** Multiply pressure $p(x)$ by beam width $b$ to obtain the 2D triangular load intensity $w(x)$.
>
> **Step 1: Convert surface pressure to line load $w(x)$**
> $$w(x) = p(x)\,b = (800x\ \text{N/m}^2)(0.2\ \text{m}) = (160x)\ \text{N/m}$$
> At $x = 9\ \text{m}$, $w_{\max} = 160(9) = 1440\ \text{N/m}$.
>
> **Step 2: Compute resultant magnitude and centroid location**
> $$F_R = \frac{1}{2}(9\ \text{m})(1440\ \text{N/m}) = 6480\ \text{N} = 6.48\ \text{kN}$$
> $$\bar{x} = 9\ \text{m} - \frac{1}{3}(9\ \text{m}) = 6.00\ \text{m}\ \text{(from the pointed end at }x=0\text{)}$$
>
> > [!success] Answer
> > $F_R = 6.48\ \text{kN}$ downward at $\bar{x} = 6.00\ \text{m}$.

> [!example] Worked Example 18. Trapezoidal distributed load by composite areas (Hibbeler Example 4.23, p. 194)
> Granular material exerts a downward trapezoidal distributed load along a $9\ \text{ft}$ cantilever beam, varying linearly from $100\ \text{lb/ft}$ at the fixed wall $A$ ($x = 0$) to $50\ \text{lb/ft}$ at the free tip $B$ ($x = 9\ \text{ft}$). Find the resultant force and its distance $\bar{x}$ from $A$.
>
> **Basis.** Split the trapezoid into a $50\ \text{lb/ft}$ uniform rectangle and a $50\ \text{lb/ft}$-peak triangle with its tall side at $A$.
>
> **Step 1: Compute component loads and their centroids from $A$**
> $$F_1\ \text{(triangle)} = \frac{1}{2}(9\ \text{ft})(100 - 50\ \text{lb/ft}) = 225.0\ \text{lb}, \qquad \bar{x}_1 = \frac{1}{3}(9\ \text{ft}) = 3.00\ \text{ft}$$
> $$F_2\ \text{(rectangle)} = (9\ \text{ft})(50\ \text{lb/ft}) = 450.0\ \text{lb}, \qquad \bar{x}_2 = \frac{1}{2}(9\ \text{ft}) = 4.50\ \text{ft}$$
>
> **Step 2: Sum forces and equate moments about $A$**
> $$F_R = F_1 + F_2 = 225.0\ \text{lb} + 450.0\ \text{lb} = 675.0\ \text{lb}$$
> $$F_R\,\bar{x} = F_1\,\bar{x}_1 + F_2\,\bar{x}_2 \implies (675.0\ \text{lb})\,\bar{x} = (225.0\ \text{lb})(3.00\ \text{ft}) + (450.0\ \text{lb})(4.50\ \text{ft}) = 2700\ \text{lb}\cdot\text{ft}$$
> $$\bar{x} = \frac{2700\ \text{lb}\cdot\text{ft}}{675.0\ \text{lb}} = 4.00\ \text{ft}$$
>
> > [!success] Answer
> > $F_R = 675\ \text{lb}$ downward at $\bar{x} = 4.00\ \text{ft}$ from wall $A$.

---

## 6. Self-checks

> [!question]- 1. In $\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$, why can $\mathbf{r}$ point from $O$ to *any* point along the infinite line of action of $\mathbf{F}$ without changing $\mathbf{M}_O$?
> > [!success]- Answer
> > Any two points $A$ and $B$ on the line of action differ by a vector $\mathbf{r}_{AB} = c\,\mathbf{F}$ parallel to $\mathbf{F}$. Because $\mathbf{F} \times \mathbf{F} = \mathbf{0}$, $\mathbf{r}_B \times \mathbf{F} = (\mathbf{r}_A + c\mathbf{F}) \times \mathbf{F} = \mathbf{r}_A \times \mathbf{F}$, which is the Principle of Transmissibility.

> [!question]- 2. A student computes the moment of a force about axis $AB$ using $\det[\mathbf{r}_{AB};\,\mathbf{r}_C;\,\mathbf{F}]$ without dividing $\mathbf{r}_{AB}$ by its length $L_{AB}$. How is the answer wrong?
> > [!success]- Answer
> > The determinant scales linearly with Row 1, so using $\mathbf{r}_{AB}$ instead of the unit vector $\mathbf{u}_{AB}$ multiplies the true moment $M_{AB}$ by $L_{AB}$ (and turns the units into $\text{N}\cdot\text{m}^2$ instead of $\text{N}\cdot\text{m}$).

> [!question]- 3. When reducing a force-couple system from point $O$ to a new point $P$, which quantities stay invariant and which change?
> > [!success]- Answer
> > The resultant force $\mathbf{F}_R = \sum \mathbf{F}$ and any free couple vectors $\mathbf{M}$ stay invariant, whereas the resultant moment changes to $(\mathbf{M}_R)_P = (\mathbf{M}_R)_O + \mathbf{r}_{PO} \times \mathbf{F}_R$ because shifting $\mathbf{F}_R$ changes its moment arm.

> [!question]- 4. Suppose $\sum \mathbf{F} = \mathbf{0}$ for a set of four coplanar forces, yet $(\mathbf{M}_R)_O = +50\ \text{N}\cdot\text{m}$. Can you reduce this system to a single resultant force at some distance $d$ from $O$?
> > [!success]- Answer
> > No. Because $F_R = 0$, $d = M_O / F_R$ is undefined; a system with zero resultant force and nonzero moment is a **pure couple** whose moment is $+50\ \text{N}\cdot\text{m}$ about every point in the plane.

> [!question]- 5. In general 3D loading, when does a force-couple system $(\mathbf{F}_R, (\mathbf{M}_R)_O)$ reduce to a single force instead of a wrench?
> > [!success]- Answer
> > It reduces to a single force whenever $\mathbf{F}_R \cdot (\mathbf{M}_R)_O = 0$ (meaning $M_\parallel = 0$, so $\mathbf{F}_R$ and $(\mathbf{M}_R)_O$ are perpendicular), which always holds for concurrent, coplanar, and parallel force systems.

> [!question]- 6. Two beams carry the same peak load $w_0$ over span $L$: Beam 1 has a linear triangular load $w = w_0(x/L)$ and Beam 2 has a parabolic load $w = w_0(x/L)^2$. Which beam has the larger resultant force, and whose resultant acts closer to the loaded end $x = L$?
> > [!success]- Answer
> > Beam 1 (triangular) has the larger resultant force ($\frac{1}{2}w_0 L$ vs. $\frac{1}{3}w_0 L$), whereas Beam 2's resultant acts closer to $x = L$ ($\bar{x} = \frac{3}{4}L$ vs. $\frac{2}{3}L$) because the quadratic curve concentrates more area near $x = L$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: 2D Scalar Moment & Varignon's Theorem
- **Spot it:** asks for the moment about pin $O$ of inclined forces on a bracket, crank, or beam with horizontal and vertical dimensions.
- **3-Minute Steps:**
  1. Fix a sign convention first ($\text{CCW} = +$).
  2. Resolve every angled force into $F_x$ and $F_y$ at its exact point of application $(x, y)$ relative to $O$.
  3. Sum $M_O = \sum (F_y x - F_x y)$ (or visually sum $\pm F_x d_y \pm F_y d_x$ by checking each component's rotation curl around $O$).
- **Traps & conventions:** Never multiply a force component by a parallel coordinate ($F_x$ uses vertical distance $y$; $F_y$ uses horizontal distance $x$). Check if any force line of action passes through $O$ ($M = 0$).
- **Sanity check:** Does the sign of your largest term match the physical curl of the largest force component around $O$?

### Pattern 2: 3D Moment About a Point ($\mathbf{M}_O = \mathbf{r} \times \mathbf{F}$)
- **Spot it:** gives 3D $(x, y, z)$ coordinates of a pipe, boom, or cable and asks for $\mathbf{M}_O$ in $\mathbf{i}, \mathbf{j}, \mathbf{k}$ form.
- **3-Minute Steps:**
  1. Pick the simplest point $P$ on the line of action of $\mathbf{F}$ (prefer an endpoint on a coordinate axis so $\mathbf{r}$ has zeros).
  2. Build $\mathbf{F} = F\,\mathbf{u}_{AB}$ from head-minus-tail coordinates.
  3. Expand the $3\times 3$ determinant with Row 2 $= \mathbf{r}$ and Row 3 $= \mathbf{F}$: $\mathbf{i}(r_y F_z - r_z F_y) - \mathbf{j}(r_x F_z - r_z F_x) + \mathbf{k}(r_x F_y - r_y F_x)$.
- **Traps & conventions:** Putting $\mathbf{F}$ in Row 2 and $\mathbf{r}$ in Row 3 negates every component; dropping the minus sign on the $\mathbf{j}$ cofactor is the second most common error.
- **Sanity check:** $\mathbf{M}_O$ must be orthogonal to both $\mathbf{r}$ and $\mathbf{F}$, so verify $\mathbf{M}_O \cdot \mathbf{F} = 0$.

### Pattern 3: Moment About a Specified Axis ($M_a = \mathbf{u}_a \cdot (\mathbf{r} \times \mathbf{F})$)
- **Spot it:** asks for the moment about a hinge line, pipe segment $AB$, or cube diagonal $AB$.
- **3-Minute Steps:**
  1. Compute the **unit vector** $\mathbf{u}_a = \mathbf{r}_{AB} / |\mathbf{r}_{AB}|$ along the axis.
  2. Form $\mathbf{r}$ from **any point on axis $a$** to **any point on $\mathbf{F}$** (pick the origin or an axis endpoint if possible).
  3. Evaluate the $3\times 3$ determinant with Row 1 $= \mathbf{u}_a$, Row 2 $= \mathbf{r}$, Row 3 $= \mathbf{F}$; multiply $M_a \mathbf{u}_a$ only if asked for a vector.
- **Traps & conventions:** Forgetting to normalize Row 1 inflates $M_a$ by $|\mathbf{r}_{AB}|$. In DAY 19 Lec #5, verify the axis sense and force direction directly from the cube axes $\mathbf{i}, \mathbf{j}, \mathbf{k}$.
- **Sanity check:** $|M_a|$ cannot exceed $|\mathbf{M}_O| = |\mathbf{r} \times \mathbf{F}|$, and equals zero if $\mathbf{F}$ intersects or runs parallel to axis $a$.

### Pattern 4: Couples & Equivalent Force-Couple Systems
- **Spot it:** gives parallel equal-opposite forces or asks to replace loads and free couples by an equivalent force-couple at $A$ or $O$ (e.g., DAY 19 Lec #12, #13).
- **3-Minute Steps:**
  1. Sum all net forces (excluding equal-opposite couple pairs): $R_x = \sum F_x$, $R_y = \sum F_y$, $R = \sqrt{R_x^2 + R_y^2}$, $\theta = \operatorname{atan2}(R_y, R_x)$.
  2. Sum moments of all forces about $A$ plus all free couple moments: $(M_R)_A = \sum M_A + \sum M_{\text{couple}}$.
  3. If shifting a force to absorb a couple (DAY 19 #12), equate $(F_{\text{shifted}})(d_{\perp}) = M_{\text{couple}}$.
- **Traps & conventions:** Convert $\text{cm}$ or $\text{mm}$ arms to meters before adding to couples in $\text{N}\cdot\text{m}$! Check quadrant angle ($180^\circ - \theta_{\text{ref}}$ when $R_x < 0, R_y > 0$) and free-couple curl sense (CCW $+$ vs. CW $-$).
- **Sanity check:** In DAY 19 #13, $(200)(0.13) + (150)(0.30) + 50 - (120)(0.15) = +103\ \text{N}\cdot\text{m}$; a negative sign signals reversed couple curl or clockwise positive convention.

### Pattern 5: Reduction to a Single Resultant or Wrench
- **Spot it:** asks *where* the resultant line of action crosses a beam ($d$), $(x, y)$ on a slab, or the wrench pitch/axis point $P$.
- **3-Minute Steps:**
  1. Find $\mathbf{F}_R$ and $(M_R)_O$ as in Pattern 4.
  2. Coplanar beam: $d = (M_R)_O / (F_R)_y$ (if $x$-axis lies along the beam). Parallel 3D slab: $y = \sum M_x / F_R$, $x = \sum M_y / F_R$ (check sign with RHR).
  3. General 3D wrench: $M_\parallel = (\mathbf{M}_R)_O \cdot \mathbf{u}_{F_R}$, $\mathbf{M}_\perp = (\mathbf{M}_R)_O - M_\parallel \mathbf{u}_{F_R}$, and offset $d = \|\mathbf{M}_\perp\| / F_R$.
- **Traps & conventions:** Only the component of $\mathbf{F}_R$ perpendicular to the beam creates a moment about $O$ on the centerline. Do not divide by $F_R$ total when finding the beam $x$-intercept; divide $(M_R)_O$ by $(F_R)_y$.
- **Sanity check:** For all downward loads on a slab or beam, the resultant location $(x, y)$ must lie inside the convex hull of the load points.

### Pattern 6: Distributed Load Reduction
- **Spot it:** shows a uniform, triangular, trapezoidal, or functional load $w(x)$ ($\text{N/m}$, $\text{lb/ft}$) or surface pressure $p(x)$ ($\text{Pa}$).
- **3-Minute Steps:**
  1. If given pressure $p(x)$ over width $b$, multiply first: $w(x) = p(x)\,b$.
  2. Compute $F_R = \text{Area}$ (rectangle $w_0 L$, triangle $\frac{1}{2}w_0 L$, parabola $\frac{1}{3}w_{\max} L$, or split trapezoid into rectangle + triangle).
  3. Place $F_R$ at the area centroid $\bar{x}$ ($\frac{1}{2}L$ rectangle, $\frac{2}{3}L$ from triangle apex, $\frac{3}{4}L$ from parabolic vertex, or $\bar{x} = \sum \bar{x}_i F_i / \sum F_i$).
- **Traps & conventions:** Confusing $\frac{1}{3}L$ from the tall end with $\frac{1}{3}L$ from the pointed tip reverses the moment arm on triangular loads. Always check whether the wall/support $O$ sits at the tall end or the pointed tip.
- **Sanity check:** $F_R$ for a trapezoid must always fall strictly between $w_{\min} L$ and $w_{\max} L$, and $\bar{x}$ must lean toward the heavier end.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units (SI / English) | Source |
|---|---|---|---|
| Moment of a force (scalar) | $M_O = F\,d = F(r\sin\theta)$ | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler p. 122 |
| Resultant 2D moment | $(M_R)_O = \sum F\,d$ (CCW $+$) | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler p. 123 |
| Cross product magnitude | $\|\mathbf{A}\times\mathbf{B}\| = AB\sin\theta$ | product of units | Hibbeler p. 125 |
| Moment of a force (3D vector) | $\mathbf{M}_O = \mathbf{r}\times\mathbf{F} = \det[\mathbf{i}\ \mathbf{j}\ \mathbf{k};\,\mathbf{r};\,\mathbf{F}]$ | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler pp. 128–129 |
| Varignon's Theorem (2D) | $M_O = F_y x - F_x y$ | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler p. 132 |
| Moment about specified axis | $M_a = F\,d_a = \mathbf{u}_a\cdot(\mathbf{r}\times\mathbf{F})$; $\mathbf{M}_a = M_a\,\mathbf{u}_a$ | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler pp. 145–146 |
| Moment of a couple | $M = F\,d$; $\mathbf{M} = \mathbf{r}\times\mathbf{F}$ | $\text{N}\cdot\text{m}$ / $\text{lb}_f\cdot\text{ft}$ | Hibbeler pp. 154–155 |
| Equivalent force-couple system | $\mathbf{F}_R = \sum\mathbf{F}$; $(\mathbf{M}_R)_O = \sum(\mathbf{r}\times\mathbf{F}) + \sum\mathbf{M}$ | $\text{N}, \text{N}\cdot\text{m}$ / $\text{lb}_f, \text{lb}_f\cdot\text{ft}$ | Hibbeler p. 167 |
| Resultant magnitude & 2D angle | $R = \sqrt{(\sum F_x)^2 + (\sum F_y)^2}$; $\tan\theta = \dfrac{\sum F_y}{\sum F_x}$ | $\text{N}$ / $\text{lb}_f$, $\deg$ | Capote p. 342 |
| Resultant 3D direction cosines | $\cos\alpha = \dfrac{\sum F_x}{R}$, $\cos\beta = \dfrac{\sum F_y}{R}$, $\cos\gamma = \dfrac{\sum F_z}{R}$ | dimensionless | Capote p. 343 |
| Coplanar / parallel reduction | $R\,d = \sum M_O$ ($d = |(M_R)_O| / F_R$) | $\text{m}$ / $\text{ft}$ | Capote p. 342; Hibbeler p. 177 |
| Wrench reduction | $M_\parallel = (\mathbf{M}_R)_O\cdot\mathbf{u}_{F_R}$; $\mathbf{M}_\perp = (\mathbf{M}_R)_O - M_\parallel\mathbf{u}_{F_R}$; $d = \dfrac{\|\mathbf{M}_\perp\|}{F_R}$ | $\text{N}\cdot\text{m}$, $\text{m}$ | Hibbeler p. 179 |
| Distributed load resultant | $w(x) = p(x)\,b$; $F_R = \int_0^L w(x)\,dx$; $\bar{x} = \dfrac{\int_0^L x\,w(x)\,dx}{F_R}$ | $\text{N/m}$, $\text{N}$, $\text{m}$ / $\text{lb}_f/\text{ft}$, $\text{lb}_f$, $\text{ft}$ | Hibbeler pp. 190–191 |

---

## Appendix B. Board traps

1. **Garbled summation formulas in Capote & Mandawe (p. 342):** The printed formula block displays `R = (2Fx)+(2F)F` and `Rd = 2M` due to symbol substitution for $\Sigma$ and dropped square roots/exponents; always compute $R = \sqrt{(\sum F_x)^2 + (\sum F_y)^2}$ and $Rd = \sum M$.
2. **Reversing $\mathbf{r} \times \mathbf{F}$ into $\mathbf{F} \times \mathbf{r}$:** Swapping rows 2 and 3 in the determinant negates all three moment components because cross products are anti-commutative.
3. **Direction of $\mathbf{r}$ in $\mathbf{M}_O$:** Position vector $\mathbf{r}$ always runs **from** the moment center $O$ **to** the line of action of $\mathbf{F}$, never the reverse.
4. **Unnormalized axis vector in $M_a$:** Using $\mathbf{r}_{AB}$ instead of $\mathbf{u}_{AB} = \mathbf{r}_{AB}/L_{AB}$ in Row 1 of the scalar triple product scales the answer incorrectly by $L_{AB}$.
5. **Forgetting the minus sign on the $\mathbf{j}$ cofactor:** In $3\times 3$ determinant expansion, the middle term is $-(r_x F_z - r_z F_x)\mathbf{j}$; flipping that sign is a frequent board MCQ distractor.
6. **Counting a couple's forces in $\sum \mathbf{F}$:** Equal and opposite parallel forces contribute zero net force to $\mathbf{F}_R$; include couples only in $\sum \mathbf{M}$.
7. **Mixing $\text{cm}$ or $\text{mm}$ moment arms with $\text{N}\cdot\text{m}$ couples:** In bracket problems like DAY 19 #13 ($13\ \text{cm}, 15\ \text{cm}, 30\ \text{cm}$ with a $50\ \text{N}\cdot\text{m}$ couple), convert all lengths to meters before summing moments.
8. **Quadrant error in $\tan^{-1}(R_y/R_x)$:** A calculator returns $-5.9^\circ$ for $R_x = -290\ \text{N}, R_y = +30\ \text{N}$; check signs to place the resultant in Quadrant II ($174.1^\circ$), not Quadrant IV ($-5.9^\circ$).
9. **Dividing $(M_R)_O$ by $F_R$ instead of $(F_R)_y$ for beam intercept:** When a force system crosses a horizontal beam along the $x$-axis at $(d, 0)$, the horizontal component $(F_R)_x$ creates zero moment about $O$, so $d = (M_R)_O / (F_R)_y$.
10. **Assuming every 3D force-couple system reduces to a single force:** Only systems where $\mathbf{F}_R \perp (\mathbf{M}_R)_O$ ($M_\parallel = 0$) reduce to a single force; general 3D systems require a **wrench**.
11. **Hibbeler's shorthand in wrench projection (p. 179):** Hibbeler prints $\mathbf{M}_\parallel = (\mathbf{M}_R)\cdot \mathbf{u}_{F_R}$ before subtracting $\mathbf{M}_\perp = \mathbf{M}_R - \mathbf{M}_\parallel$; multiply the scalar dot product by $\mathbf{u}_{F_R}$ to obtain the vector $\mathbf{M}_\parallel$.
12. **Triangular load centroid measured from the wrong end:** The centroid lies $\frac{1}{3}L$ from the **tall side** and $\frac{2}{3}L$ from the **pointed vertex**; swapping these doubles or halves the lever arm error.
13. **Forgetting beam width $b$ on surface pressure $p(x)$:** Pressure in $\text{Pa}$ ($\text{N/m}^2$) must be multiplied by beam width $b$ ($\text{m}$) to get line-load intensity $w(x)$ ($\text{N/m}$) before integrating over length.
14. **DAY 19 Lec #5 wording typo:** The handout prints "moment of F about the diagram AB"; read this as "diagonal $AB$" matching the cube figure.

---

## Appendix C. Source index

**Hibbeler, *Engineering Mechanics: Statics*, 14th ed., Chapter 4 (pp. 121–205)**

| Book pages | Content | Placed in |
|---|---|---|
| 121–124 | §4.1 Scalar moment $M_O = Fd$, right-hand rule, Examples 4.1–4.2 | §1.1, Fig. `stat-2-01`, Worked Examples 1–2 |
| 125–131 | §§4.2–4.3 Cross product, $\mathbf{M}_O = \mathbf{r}\times\mathbf{F}$, Principle of Transmissibility, Examples 4.3–4.4 | §1.3, Fig. `stat-2-01`, Worked Examples 4–5 |
| 132–144 | §4.4 Principle of Moments (Varignon's Theorem), Examples 4.5–4.6, practice problems | §1.2, Fig. `stat-2-01`, Worked Example 3; problem bank excluded |
| 145–153 | §4.5 Moment about a specified axis $M_a = \mathbf{u}_a\cdot(\mathbf{r}\times\mathbf{F})$, Examples 4.7–4.9 | §2, Fig. `stat-2-02`, Worked Example 6 |
| 154–165 | §4.6 Couple moments, free vectors, equivalent couples, Examples 4.10–4.13 | §3, Fig. `stat-2-03`, Worked Examples 8–9 |
| 166–176 | §4.7 Equivalent force-couple system at $O$, Examples 4.14–4.16 | §4.1, Fig. `stat-2-04`, Worked Examples 11, 13 |
| 177–189 | §4.8 Single resultant reduction (concurrent, coplanar, parallel), wrench reduction, Examples 4.17–4.20 | §4.2, Fig. `stat-2-04`, Worked Examples 14–15, footnote `hibbeler-wrench-notation` |
| 190–200 | §4.9 Distributed loading reduction $w(x) = p(x)b$, Examples 4.21–4.23 | §5, Fig. `stat-2-05`, Worked Examples 16–18 |
| 201–205 | Chapter 4 Review and Review Problems R4-1 to R4-8 | Formulas consolidated in §1–§5 and Appendix A; review problems omitted |

**Capote & Mandawe, *Engineering Sciences Formulas*, Chapter 13 (pp. 342–343)**

| Pages | Content | Placed in |
|---|---|---|
| 342 | Coplanar concurrent ($R = \sqrt{(\sum F_x)^2 + (\sum F_y)^2}$, $\tan\theta$) and coplanar parallel ($R = \sum F$, $Rd = \sum M$) resultant formulas | §4.1–§4.2, Appendix A, footnote `capote-resultant-print` |
| 343 | Non-coplanar 3D resultant magnitude $R$ and direction cosines ($\cos\alpha, \cos\beta, \cos\gamma$) | §4.1, Appendix A |

**DAY 19 — Mechanics 1 (Statics) Lecture & Take-Home Problems**

| Problem | Content | Placed in |
|---|---|---|
| Lec #5 | Moment of force $F$ along top diagonal of cube of side $a$ about body diagonal $AB$ ($\frac{1}{\sqrt{6}}aF$) | §2, Fig. `stat-2-02`, Worked Example 7, footnote `day19-cube-typo` |
| Lec #12 / TH #13 | Disk of radius $4\ \text{cm}$ with $320\ \text{N}$ central force and $40\ \text{N}$ couple replaced by $320\ \text{N}$ at $B$ ($\theta = 14.48^\circ$) | §3, Fig. `stat-2-03`, Worked Example 10 |
| Lec #13 / TH #41 | Angle bracket equivalent force-couple system at pin $A$ ($292\ \text{N}$ at $174.1^\circ$, $103\ \text{N}\cdot\text{m}$ CCW) | §4.1, Fig. `stat-2-04`, Worked Example 12, footnote `day19-bracket-couple` |
| Lec #1–4, #6–11, #14–24 | Vector algebra, particle equilibrium, trusses/beams/friction/cables | Belongs to Pack 1 (Force Vectors) and Packs 3–6 |

---

[^capote-resultant-print]: Capote & Mandawe (p. 342) misprint the summation symbol $\Sigma$ and exponents in `R = (2Fx) + (2F)F` and `Rd = 2M` (and `ZFy` for $\sum F_y$ in $\tan\theta$). The exact relations are $R = \sqrt{(\sum F_x)^2 + (\sum F_y)^2}$, $\tan\theta = \sum F_y / \sum F_x$, and $Rd = \sum M$.

[^hibbeler-wrench-notation]: Hibbeler (14th ed., p. 179) writes $\mathbf{M}_\parallel = (\mathbf{M}_R)\cdot \mathbf{u}_{F_R}$ (mixing a scalar dot product with vector notation) before subtracting $\mathbf{M}_\perp = \mathbf{M}_R - \mathbf{M}_\parallel$. Rigorously, the scalar projection is $M_\parallel = (\mathbf{M}_R)_O \cdot \mathbf{u}_{F_R}$ and the parallel vector component is $\mathbf{M}_\parallel = [(\mathbf{M}_R)_O \cdot \mathbf{u}_{F_R}]\,\mathbf{u}_{F_R}$.

[^day19-cube-typo]: DAY 19 Lecture Problem #5 prints "moment of F about the diagram AB," a typographical error for "diagonal $AB$," as shown by the bold body diagonal $AB$ in the accompanying figure.

[^day19-bracket-couple]: In DAY 19 Lecture Problem #13 and Take-Home Problem #41, the curved arrow at the bottom-right corner directs $50\ \text{N}\cdot\text{m}$ counterclockwise ($+50\ \text{N}\cdot\text{m}$); this yields $+103\ \text{N}\cdot\text{m}$ with $292\ \text{N}$ at $174.1^\circ$ (Option B). Reversing the angle to $185.9^\circ$ and flipping the moment to $-103\ \text{N}\cdot\text{m}$ corresponds to Option C.
