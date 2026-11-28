---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: General Mathematics
semester: 1st Year - 1st Semester
topic: "Analytic geometry"
subtopic: ["Conic sections", "Lines & slopes", "Coordinates & distance", "Polar & special curves", "Solid analytic geometry"]
board-subject: MESL
status: unread
---

# Analytic Geometry

> [!abstract] Overview
> - **Section 1 (Plane coordinates and straight lines):** Cartesian distance, segment division, shoelace area, locus equations, slopes, line forms, point-to-line distance, and acute vs. obtuse angle bisectors.
> - **Section 2 (Conic classification, circles, and parabolas):** Eccentricity, cone-cutting planes, the $B^2 - 4AC$ discriminant, circle center-radius equations, tangent circles, and parabola geometry.
> - **Section 3 (Central conics, tangents, and diameters):** Standard and shifted ellipses and hyperbolas, foci, directrices, latus rectum, asymptotes, ellipse area and perimeter, tangent substitution rules, and chord-midpoint diameters.
> - **Section 4 (Transformations and polar curves):** Axis translation and rotation, rectangular-to-polar conversions, polar distance, radius and center of curvature, and named board curves.
> - **Section 5 (Solid analytic geometry):** 3D distance, direction cosines, 3D lines and planes, point-to-plane distance, spheres, quadric surfaces, and cylindrical or spherical coordinates.
> - **Sections 6 onward:** Six folded self-checks, the 3-Minute Board-Exam Solving Guide, Formula Sheet (Appendix A), Board Traps (Appendix B), and Source Index (Appendix C).

**Sources.** Mandawe and Capote, *Engineering Mathematics Formulas*, Chapter 5 (Plane Analytic Geometry, pp. 105–144; PDF pp. 64–83) and Chapter 6 (Solid Analytic Geometry, pp. 145–163; PDF pp. 84–93).

**How to read this pack.** Sections 1 through 3 carry the main calculation load for plane conics and straight lines. Section 4 covers coordinate transformations and polar curve recognition. Section 5 condenses 3D planes, spheres, and quadric surfaces into reference tables. Work through the boxed examples in sequence, then test yourself on Section 6 before reviewing the 3-Minute Solving Guide.

**Assumed background.** Linear and quadratic algebra ([[Algebra & equations]]), right-triangle and double-angle identities ([[Trigonometry]]), and basic areas and solids ([[Plane & solid geometry (mensuration)]]); see [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/General Mathematics/M1A.0 Course Overview]] for the subject map.

---

## 1. Plane coordinates and straight lines

Analytic geometry translates geometric figures into algebraic equations on a coordinate plane so that intersections, distances, and tangencies reduce to solving equations.

> [!tip] Quick fact
> Two non-vertical lines with slopes $m_1$ and $m_2$ are **parallel** when $m_1 = m_2$ and **perpendicular** when $m_1 m_2 = -1$. A line descending from left to right has $m < 0$. *(Mandawe & Capote, pp. 106–107)*

### 1.1 Distance and segment division with locus

> [!info] Cartesian distance
> **Cartesian distance** is the straight-line separation between two points $P_1(x_1, y_1)$ and $P_2(x_2, y_2)$ obtained from the Pythagorean theorem.
>
> Formula: $d = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$
>
> Units: length
>
> *(Mandawe & Capote, p. 105)*

To divide the directed segment $P_1 P_2$ at $P(x, y)$ in the ratio $r_1 : r_2 = P_1 P : P P_2$, or by the fraction $k = \frac{P_1 P}{P_1 P_2}$, write:

$$x = \frac{r_2 x_1 + r_1 x_2}{r_1 + r_2} = x_1 + k(x_2 - x_1), \qquad y = \frac{r_2 y_1 + r_1 y_2}{r_1 + r_2} = y_1 + k(y_2 - y_1)$$

*(Mandawe & Capote, p. 105)*

Setting $r_1 = r_2 = 1$ (or $k = \frac{1}{2}$) gives the **midpoint** $\left(\frac{x_1 + x_2}{2}, \frac{y_1 + y_2}{2}\right)$. Notice the cross-pairing: $r_1$ (the segment next to $P_1$) multiplies $x_2$, not $x_1$.

For a triangle with vertices $(x_1, y_1)$, $(x_2, y_2)$, and $(x_3, y_3)$, or any simple polygon of $n$ vertices listed in counterclockwise order, the area by the **determinant (shoelace) method** is:

$$A_{\triangle} = \frac{1}{2} \begin{vmatrix} x_1 & y_1 & 1 \\ x_2 & y_2 & 1 \\ x_3 & y_3 & 1 \end{vmatrix} = \frac{1}{2}\Big[(x_1 y_2 + x_2 y_3 + x_3 y_1) - (y_1 x_2 + y_2 x_3 + y_3 x_1)\Big]$$

$$A_n = \frac{1}{2}\Big[(x_1 y_2 + x_2 y_3 + \dots + x_n y_1) - (y_1 x_2 + y_2 x_3 + \dots + y_n x_1)\Big]$$

*(Mandawe & Capote, p. 108)*

If vertices are ordered clockwise, the bracketed difference is negative; take its absolute value for area. When $A_{\triangle} = 0$, the three points are **collinear** (the area form of a line). *(Mandawe & Capote, p. 111)*

> [!info] Locus of a point
> **Locus** is the path traced by a moving point $P(x, y)$ that satisfies a stated geometric condition.
>
> *(Mandawe & Capote, p. 109)*

> [!example] Worked Example 1. Equation of a Locus (ECE Board April 1998)
> A point moves such that its distance from $(0, 1)$ is one-half of its distance from the line $y = 4$. Find the equation of its locus. *(Mandawe & Capote, p. 109)*
>
> **Basis.** Let $P(x, y)$ be the moving point, $d_1$ its distance to $(0, 1)$, and $d_2$ its perpendicular distance to $y = 4$.
>
> **Step 1. Translate the geometric condition into distances.**
> $$d_1 = \frac{1}{2} d_2$$
> $$\sqrt{(x - 0)^2 + (y - 1)^2} = \frac{1}{2}|y - 4|$$
>
> **Step 2. Square both sides and simplify.**
> $$2\sqrt{x^2 + (y - 1)^2} = |y - 4|$$
> $$4(x^2 + y^2 - 2y + 1) = y^2 - 8y + 16$$
> $$4x^2 + 4y^2 - 8y + 4 = y^2 - 8y + 16$$
> $$4x^2 + 3y^2 - 12 = 0$$
>
> > [!success] Answer
> > $4x^2 + 3y^2 - 12 = 0$ (an ellipse with eccentricity $e = \frac{1}{2}$).

### 1.2 Slope and straight-line forms with angle bisectors

The **slope** $m$ of a line through $P_1(x_1, y_1)$ and $P_2(x_2, y_2)$ making inclination angle $\theta$ with the positive $x$-axis is:

$$m = \tan\theta = \frac{y_2 - y_1}{x_2 - x_1}$$

*(Mandawe & Capote, p. 106)*

The acute or directed angle $\theta$ measured counterclockwise from line $L_1$ (slope $m_1$) to line $L_2$ (slope $m_2$) satisfies:

$$\tan\theta = \frac{m_2 - m_1}{1 + m_1 m_2}$$

*(Mandawe & Capote, p. 107)*

| Form | Equation | Known parameters |
|---|---|---|
| General | $Ax + By + C = 0$ | Coefficients $A, B, C$; slope $m = -A/B$ |
| Point-slope | $y - y_1 = m(x - x_1)$ | Point $(x_1, y_1)$, slope $m$ |
| Slope-intercept | $y = mx + b$ | Slope $m$, $y$-intercept $(0, b)$ |
| Two-point | $\dfrac{y - y_1}{x - x_1} = \dfrac{y_2 - y_1}{x_2 - x_1}$ | Two points $(x_1, y_1), (x_2, y_2)$ |
| Intercept | $\dfrac{x}{a} + \dfrac{y}{b} = 1$ | $x$-intercept $(a, 0)$, $y$-intercept $(0, b)$ |
| Area (determinant) | $\begin{vmatrix} x & y & 1 \\ x_1 & y_1 & 1 \\ x_2 & y_2 & 1 \end{vmatrix} = 0$ | Collinearity with two points |
| Normal | $x\cos\theta + y\sin\theta = p$ | Normal angle $\theta$, distance $p$ from origin |

*(Mandawe & Capote, pp. 110–111)*

In the normal form, $\cos\theta = \frac{A}{\pm\sqrt{A^2 + B^2}}$, $\sin\theta = \frac{B}{\pm\sqrt{A^2 + B^2}}$, and $p = \frac{-C}{\pm\sqrt{A^2 + B^2}}$, where the sign matches $-C$ so that $p \ge 0$. For two intersecting lines $A_1 x + B_1 y + C_1 = 0$ and $A_2 x + B_2 y + C_2 = 0$, Cramer's rule gives the intersection point:

$$x = \frac{B_2 C_1 - B_1 C_2}{A_2 B_1 - A_1 B_2}, \qquad y = \frac{A_1 C_2 - A_2 C_1}{A_2 B_1 - A_1 B_2}$$

*(Mandawe & Capote, p. 111)*

> [!info] Point-to-line distance
> **Point-to-line distance** is the perpendicular length from $P_1(x_1, y_1)$ to the line $Ax + By + C = 0$.
>
> Formula: $d = \dfrac{|Ax_1 + By_1 + C|}{\sqrt{A^2 + B^2}}$ (unsigned), or $d = \dfrac{Ax_1 + By_1 + C}{\pm\sqrt{A^2 + B^2}}$ (directed)
>
> Units: length
>
> *(Mandawe & Capote, p. 112)*

In the directed convention, choosing the denominator sign to match $B$ makes $d > 0$ when $P_1$ lies above the line (or to the right when $B = 0$ and the sign matches $A$). Between two parallel lines $Ax + By + C_1 = 0$ and $Ax + By + C_2 = 0$, the perpendicular separation is $d = \frac{|C_1 - C_2|}{\sqrt{A^2 + B^2}}$. *(Mandawe & Capote, p. 112)*

> [!tip] Quick fact
> The two **angle bisectors** of $A_1 x + B_1 y + C_1 = 0$ and $A_2 x + B_2 y + C_2 = 0$ satisfy $\dfrac{A_1 x + B_1 y + C_1}{\sqrt{A_1^2 + B_1^2}} = \pm \dfrac{A_2 x + B_2 y + C_2}{\sqrt{A_2^2 + B_2^2}}$. If $A_1 A_2 + B_1 B_2 > 0$, the $+$ sign gives the **obtuse** bisector and the $-$ sign gives the **acute** bisector; if $A_1 A_2 + B_1 B_2 < 0$, the signs reverse.

> [!example] Worked Example 2. Acute and Obtuse Angle Bisectors
> Find the equations of the acute and obtuse angle bisectors between the lines $L_1: 11x + 2y - 7 = 0$ and $L_2: x + 2y + 2 = 0$.
>
> **Basis.** Equate perpendicular distances from a point $(x, y)$ to $L_1$ and $L_2$, then verify which bisector makes an angle under $45^\circ$ with $L_1$.
>
> **Step 1. Compute the normal lengths and dot product.**
> $$\sqrt{A_1^2 + B_1^2} = \sqrt{11^2 + 2^2} = \sqrt{125} = 5\sqrt{5}$$
> $$\sqrt{A_2^2 + B_2^2} = \sqrt{1^2 + 2^2} = \sqrt{5}$$
> $$A_1 A_2 + B_1 B_2 = (11)(1) + (2)(2) = 15 > 0$$
>
> **Step 2. Write the two candidate bisectors.**
> $$\frac{11x + 2y - 7}{5\sqrt{5}} = \pm\frac{x + 2y + 2}{\sqrt{5}} \implies 11x + 2y - 7 = \pm 5(x + 2y + 2)$$
> Using the $+$ sign: $11x + 2y - 7 = 5x + 10y + 10 \implies 6x - 8y - 17 = 0$ ($m_+ = 3/4$).
> Using the $-$ sign: $11x + 2y - 7 = -5x - 10y - 10 \implies 16x + 12y + 3 = 0$ ($m_- = -4/3$).
>
> **Step 3. Verify acute vs. obtuse using $\tan\phi$.**
> With $m_2 = -1/2$ for $L_2$ and $m_- = -4/3$:
> $$\tan\phi_- = \left|\frac{-4/3 - (-1/2)}{1 + (-4/3)(-1/2)}\right| = \left|\frac{-5/6}{5/3}\right| = 0.5 < 1 \implies \phi_- = 26.57^\circ < 45^\circ$$
> With $m_+ = 3/4$: $\tan\phi_+ = \left|\frac{3/4 - (-1/2)}{1 + (3/4)(-1/2)}\right| = \frac{5/4}{5/8} = 2 > 1 \implies \phi_+ = 63.43^\circ > 45^\circ$.
>
> > [!success] Answer
> > Acute bisector: $16x + 12y + 3 = 0$; Obtuse bisector: $6x - 8y - 17 = 0$.

---

## 2. Conic classification with circles and parabolas

A **conic section** is the intersection curve of a plane with a double right circular cone, or equivalently the locus of a point whose distance to a focus divided by its distance to a directrix equals a constant **eccentricity** $e$. *(Mandawe & Capote, pp. 113–114)*

> [!tip] Quick fact
> Four eccentricity regimes classify all non-degenerate conics: $e \to 0$ (**circle**), $0 < e < 1$ (**ellipse**), $e = 1$ (**parabola**), and $e > 1$ (**hyperbola**). *(Mandawe & Capote, p. 114)*

### 2.1 General second-degree equation and discriminant

Any conic section in the plane has the general equation:

$$Ax^2 + Bxy + Cy^2 + Dx + Ey + F = 0$$

*(Mandawe & Capote, p. 113)*

When the conic's axes are parallel to the coordinate axes, the cross-term vanishes ($B = 0$) and the equation reduces to $Ax^2 + Cy^2 + Dx + Ey + F = 0$. When $B \neq 0$, use the **discriminant** $B^2 - 4AC$ to classify the curve before rotating axes:

| Conic | Cutting plane (vs. cone) | Eccentricity $e$ | Discriminant ($B^2 - 4AC$) | Axis-aligned test ($B = 0$) |
|---|---|---|---|---|
| Circle | Parallel to base | $e = 0$ | $< 0$ with $A = C, B = 0$ | $A = C \neq 0$ |
| Ellipse | Oblique, cuts one nappe | $0 < e < 1$ | $< 0$ (not a circle) | $A \neq C$, same sign ($AC > 0$) |
| Parabola | Parallel to a generator | $e = 1$ | $= 0$ | Either $A = 0$ or $C = 0$ (not both) |
| Hyperbola | Cuts both nappes (parallel to axis or steeper than element) | $e > 1$ | $> 0$ | $A$ and $C$ opposite signs ($AC < 0$) |

*(Mandawe & Capote, pp. 113–114)*

### 2.2 Circle

> [!info] Circle
> **Circle** is the locus of a point moving at a constant distance (radius $r$) from a fixed point called the center $(h, k)$.
>
> Formula: $(x - h)^2 + (y - k)^2 = r^2$
>
> Units: coordinates in length; $r^2$ in $\text{length}^2$
>
> *(Mandawe & Capote, pp. 115–116)*

From the general form $Ax^2 + Ay^2 + Dx + Ey + F = 0$ (with $A \neq 0$), the center and radius are:

$$h = \frac{-D}{2A}, \qquad k = \frac{-E}{2A}, \qquad r^2 = \frac{D^2 + E^2 - 4AF}{4A^2}$$

*(Mandawe & Capote, pp. 116–117)*

If $r^2 > 0$, the equation defines a real circle; if $r^2 = 0$, a point circle; if $r^2 < 0$, an imaginary circle. To test how two circles with centers $C_1, C_2$ (separated by distance $d$) and radii $r_1, r_2$ interact, compare $d$ against $r_1 + r_2$ and $|r_1 - r_2|$: they are **externally tangent** when $d = r_1 + r_2$ and **internally tangent** when $d = |r_1 - r_2|$. Subtracting their normalized equations ($A = 1$) cancels $x^2 + y^2$ and produces the **radical axis**, which is the common tangent line at the point of tangency.

> [!example] Worked Example 3. Tangent Circles and Common Tangent Line
> Show that the circles $x^2 + y^2 = 20$ and $(x - 6)^2 + (y - 3)^2 = 5$ are tangent, and find the equation of their common tangent line at the point of contact.
>
> **Basis.** Compare center separation $d$ with $r_1 + r_2$, then subtract the expanded circle equations to eliminate $x^2 + y^2$.
>
> **Step 1. Find centers, radii, and center separation.**
> $$C_1 = (0, 0),\ r_1 = \sqrt{20} = 2\sqrt{5}; \qquad C_2 = (6, 3),\ r_2 = \sqrt{5}$$
> $$d = \sqrt{(6 - 0)^2 + (3 - 0)^2} = \sqrt{36 + 9} = \sqrt{45} = 3\sqrt{5}$$
> Since $d = 3\sqrt{5} = 2\sqrt{5} + \sqrt{5} = r_1 + r_2$, the circles are externally tangent.
>
> **Step 2. Subtract the two equations to obtain the common tangent line.**
> $$C_1:\ x^2 + y^2 - 20 = 0$$
> $$C_2:\ x^2 - 12x + 36 + y^2 - 6y + 9 - 5 = 0 \implies x^2 + y^2 - 12x - 6y + 40 = 0$$
> $$(x^2 + y^2 - 20) - (x^2 + y^2 - 12x - 6y + 40) = 0 \implies 12x + 6y - 60 = 0$$
> $$2x + y - 10 = 0 \implies y = -2x + 10$$
>
> > [!success] Answer
> > Externally tangent; common tangent line is $y = -2x + 10$ (touching at $(4, 2)$).

### 2.3 Parabola

> [!info] Parabola
> **Parabola** is the locus of a point equidistant from a fixed point (the focus $F$) and a fixed line (the directrix).
>
> Formula: $(y - k)^2 = 4a(x - h)$ (horizontal axis) or $(x - h)^2 = 4a(y - k)$ (vertical axis)
>
> *(Mandawe & Capote, pp. 124–126)*

Here $|a|$ is the **focal distance** from the vertex $V(h, k)$ to the focus $F$ (and from $V$ to the directrix), and the **latus rectum** (the focal chord perpendicular to the axis) has total length $\text{LR} = |4a|$. *(Mandawe & Capote, p. 128)*

| Axis orientation | General form | Standard form | Vertex $(h, k)$ | Signed $a$ & opening |
|---|---|---|---|---|
| Vertical | $Ax^2 + Dx + Ey + F = 0$ | $(x - h)^2 = 4a(y - k)$ | $h = \dfrac{-D}{2A},\ k = \dfrac{D^2 - 4AF}{4AE}$ | $a = \dfrac{-E}{4A}$; up if $a > 0$, down if $a < 0$ |
| Horizontal | $Cy^2 + Dx + Ey + F = 0$ | $(y - k)^2 = 4a(x - h)$ | $h = \dfrac{E^2 - 4CF}{4CD},\ k = \dfrac{-E}{2C}$ | $a = \dfrac{-D}{4C}$; right if $a > 0$, left if $a < 0$ |

*(Mandawe & Capote, pp. 125–128)*

> [!tip] Quick fact
> The tangents drawn at the two endpoints of the latus rectum of any parabola intersect on the directrix at an angle of **$90^\circ$**.

> [!example] Worked Example 4. Reducing a Parabola to Standard Form
> Reduce the parabola $y^2 - 4y - 12x - 32 = 0$ to standard form and identify its vertex, focus, directrix, and latus rectum. *(Mandawe & Capote, pp. 127, 129)*
>
> **Basis.** Complete the square in $y$ and check with the coefficient formulas ($C = 1, D = -12, E = -4, F = -32$).
>
> **Step 1. Complete the square.**
> $$y^2 - 4y = 12x + 32$$
> $$(y^2 - 4y + 4) = 12x + 32 + 4$$
> $$(y - 2)^2 = 12(x + 3)$$
>
> **Step 2. Extract vertex, focal distance, focus, directrix, and latus rectum.**
> Comparing with $(y - k)^2 = 4a(x - h)$ gives $h = -3$, $k = 2$, and $4a = 12 \implies a = 3 > 0$ (opens right).[^parabola-h-typo]
> Focus: $F(h + a, k) = (-3 + 3, 2) = (0, 2)$.
> Directrix: $x = h - a = -3 - 3 = -6$.
> Latus rectum: $\text{LR} = 4a = 12\text{ units}$.
>
> > [!success] Answer
> > $(y - 2)^2 = 12(x + 3)$; $V(-3, 2)$, $F(0, 2)$, directrix $x = -6$, $\text{LR} = 12$.

---

## 3. Central conics: ellipses and hyperbolas

Ellipses and hyperbolas are **central conics** centered at $(h, k)$ with two foci, two vertices, two directrices, and a defining semi-axis pair $(a, b)$.

![[5-01-ellipse-hyperbola-geometry.png|480]]
*Geometry of the ellipse ($e < 1$, left) and hyperbola ($e > 1$, right) showing center $C$, vertices $V$, foci $F$, directrices $x = \pm a/e$, latus rectum $\text{LR} = 2b^2/a$, and hyperbola asymptotes $y = \pm (b/a)x$.*

### 3.1 Ellipse

> [!info] Ellipse
> **Ellipse** is the locus of a point moving so that the sum of its distances from two fixed points (foci) is constant and equals the major-axis length $2a$.
>
> Formula: $\dfrac{(x - h)^2}{a^2} + \dfrac{(y - k)^2}{b^2} = 1$ (horizontal major axis) or $\dfrac{(x - h)^2}{b^2} + \dfrac{(y - k)^2}{a^2} = 1$ (vertical major axis), with $a > b$
>
> *(Mandawe & Capote, pp. 118–119)*

For an ellipse with general equation $Ax^2 + Cy^2 + Dx + Ey + F = 0$ ($A, C > 0$), the center sits at $h = \dfrac{-D}{2A}$ and $k = \dfrac{-E}{2C}$. Moving $F$ to the right side and completing the square yields $A(x - h)^2 + C(y - k)^2 = M$, where $M = -F + \dfrac{D^2}{4A} + \dfrac{E^2}{4C}$. Dividing by $M$ gives $\dfrac{(x - h)^2}{M/A} + \dfrac{(y - k)^2}{M/C} = 1$, so the squared semi-axes are $M/A$ and $M/C$ (with $a^2$ as the larger denominator).[^ellipse-shortcut] From $a$ and $b$, the focal distance is $c = \sqrt{a^2 - b^2}$, the eccentricity is $e = \dfrac{c}{a} = \dfrac{a}{d} < 1$, and each directrix lies at distance $d = \dfrac{a}{e} = \dfrac{a^2}{c}$ from the center. The latus rectum, area, and approximate perimeter are:

$$\text{LR} = \frac{2b^2}{a}, \qquad A_{\text{ellipse}} = \pi a b, \qquad P_{\text{ellipse}} \approx 2\pi \sqrt{\frac{a^2 + b^2}{2}}$$

*(Mandawe & Capote, pp. 120–122)*

> [!tip] Quick fact
> When an ellipse problem gives closest distance $r_{\min} = a - c$ and farthest distance $r_{\max} = a + c$ from a focus (such as perihelion and aphelion in orbital questions), eccentricity follows directly from $e = \dfrac{r_{\max} - r_{\min}}{r_{\max} + r_{\min}}$.

> [!example] Worked Example 5. Ellipse Center, Axes, Area, and Perimeter
> **(a)** Find the center, semi-axes, area, and approximate perimeter of $9x^2 + 25y^2 + 18x - 100y = 116$. *(Mandawe & Capote, pp. 120–122)*
> **(b)** Find the area enclosed by $9x^2 + 18x + 25y^2 - 100y = 16$.
>
> **Basis.** Complete the square in both parts rather than relying on the $M = AC$ shortcut.
>
> **Step 1. Part (a): Complete the square.**[^ellipse-sign-typo]
> $$9(x^2 + 2x + 1) + 25(y^2 - 4y + 4) = 116 + 9 + 100 = 225$$
> $$\frac{(x + 1)^2}{25} + \frac{(y - 2)^2}{9} = 1$$
> Center $C(-1, 2)$, $a = \sqrt{25} = 5$, $b = \sqrt{9} = 3$.
>
> **Step 2. Part (a): Area and approximate perimeter.**
> $$A = \pi a b = \pi (5)(3) = 15\pi \approx 47.12\text{ sq. units}$$
> $$P \approx 2\pi \sqrt{\frac{5^2 + 3^2}{2}} = 2\pi\sqrt{17} = \sqrt{68}\pi \approx 25.91\text{ units}$$
>
> **Step 3. Part (b): Complete the square when $M \neq AC$.**
> $$9(x^2 + 2x + 1) + 25(y^2 - 4y + 4) = 16 + 9 + 100 = 125$$
> $$\frac{(x + 1)^2}{125/9} + \frac{(y - 2)^2}{5} = 1$$
> Here $a = \sqrt{125/9} = \frac{5\sqrt{5}}{3}$ and $b = \sqrt{5}$, so:
> $$A = \pi a b = \pi \left(\frac{5\sqrt{5}}{3}\right)\sqrt{5} = \frac{25\pi}{3} \approx 26.18\text{ sq. units}$$
> (Applying $\pi\sqrt{AC}$ directly would wrongly give $15\pi$.)
>
> > [!success] Answer
> > **(a)** $C(-1, 2)$, $a = 5, b = 3$, $A = 15\pi$, $P \approx \sqrt{68}\pi$; **(b)** $A = \dfrac{25\pi}{3}\text{ sq. units}$.

> [!example] Worked Example 6. Latus Rectum from Eccentricity and Focus Distance
> An ellipse has eccentricity $e = 0.65$ and one focus $2\text{ units}$ from the center. Find the length of its latus rectum.
>
> **Basis.** Use $c = ea$, $b^2 = a^2 - c^2$, and $\text{LR} = 2b^2/a$.
>
> **Step 1. Solve for $a$ and $b^2$.**
> $$a = \frac{c}{e} = \frac{2}{0.65} = 3.0769\text{ units}$$
> $$b^2 = a^2 - c^2 = (3.0769)^2 - 2^2 = 9.4675 - 4 = 5.4675\text{ units}^2$$
>
> **Step 2. Compute latus rectum.**
> $$\text{LR} = \frac{2b^2}{a} = \frac{2(5.4675)}{3.0769} = 3.554\text{ units}$$
>
> > [!success] Answer
> > $\text{LR} \approx 3.55\text{ units}$.

### 3.2 Hyperbola

> [!info] Hyperbola
> **Hyperbola** is the locus of a point moving so that the absolute difference of its distances from two fixed points (foci) is constant and equals the transverse-axis length $2a$.
>
> Formula: $\dfrac{(x - h)^2}{a^2} - \dfrac{(y - k)^2}{b^2} = 1$ (horizontal transverse axis) or $\dfrac{(y - k)^2}{a^2} - \dfrac{(x - h)^2}{b^2} = 1$ (vertical transverse axis)
>
> *(Mandawe & Capote, pp. 130–132)*

In a hyperbola, $a$ is always the square root of the denominator under the **positive** squared term, and $a$ can be larger than, smaller than, or equal to $b$ (when $a = b$, the hyperbola is **equilateral** or rectangular, with perpendicular asymptotes). *(Mandawe & Capote, p. 132)*

For a hyperbola $Ax^2 + Cy^2 + Dx + Ey + F = 0$ (where $A$ and $C$ have opposite signs), the center is $h = \dfrac{-D}{2A}$ and $k = \dfrac{-E}{2C}$. Its focal distance, eccentricity, directrix offset, and latus rectum follow:

$$c = \sqrt{a^2 + b^2}, \qquad e = \frac{c}{a} = \frac{a}{d} > 1, \qquad d = \frac{a}{e} = \frac{a^2}{c}, \qquad \text{LR} = \frac{2b^2}{a}$$

Its two asymptotes pass through $(h, k)$ with slopes $\pm m$:

$$y - k = \pm\frac{b}{a}(x - h) \text{ (horizontal transverse)}, \qquad y - k = \pm\frac{a}{b}(x - h) \text{ (vertical transverse)}$$

*(Mandawe & Capote, pp. 133–134)*[^hyperbola-asymptote-sign]

> [!example] Worked Example 7. Hyperbola Standard Form, Asymptotes, and Directrix Distance
> Reduce $16x^2 - 9y^2 - 128x - 90y - 113 = 0$ to standard form and find the distance of the right directrix from the origin. *(Mandawe & Capote, pp. 135–136)*
>
> **Basis.** Complete the square to extract $(h, k)$ and $(a, b)$, then locate the right directrix at $x = h + a/e$.[^hyperbola-shortcut]
>
> **Step 1. Complete the square.**
> $$16(x^2 - 8x + 16) - 9(y^2 + 10y + 25) = 113 + 256 - 225 = 144$$
> $$\frac{(x - 4)^2}{9} - \frac{(y + 5)^2}{16} = 1$$
> Center is $(4, -5)$ with horizontal transverse axis, $a = 3$, and $b = 4$.
>
> **Step 2. Compute $c$, $e$, asymptotes, and right directrix.**
> $$c = \sqrt{3^2 + 4^2} = 5, \qquad e = \frac{c}{a} = \frac{5}{3}$$
> Asymptotes: $y + 5 = \pm\frac{4}{3}(x - 4)$.
> Distance from center to each directrix: $d = \frac{a}{e} = \frac{3}{5/3} = 1.8$.
> Right directrix line: $x = h + d = 4 + 1.8 = 5.8$.
>
> > [!success] Answer
> > $\dfrac{(x - 4)^2}{9} - \dfrac{(y + 5)^2}{16} = 1$; right directrix is at $x = 5.8$, a distance of $5.8\text{ units}$ from the origin.

### 3.3 Tangents and diameters of conics

To find the tangent line to any second-degree conic $Ax^2 + Bxy + Cy^2 + Dx + Ey + F = 0$ at a known point of tangency $P(x_1, y_1)$ on the curve (or the chord of contact from an exterior point), apply the **symmetric substitution rule**:

$$x^2 \to x x_1, \quad y^2 \to y y_1, \quad xy \to \frac{x y_1 + y x_1}{2}, \quad x \to \frac{x + x_1}{2}, \quad y \to \frac{y + y_1}{2}$$

*(Mandawe & Capote, p. 137)*

When the slope $m$ of the tangent line is given instead of the tangency point, substitute $y = mx + b_0$ into the conic equation to obtain a quadratic in $x$ and set its discriminant $b_{\text{quad}}^2 - 4a_{\text{quad}}c_{\text{quad}} = 0$ to solve for $b_0$. *(Mandawe & Capote, p. 137)*

> [!example] Worked Example 8. Tangent Line to an Ellipse
> Find the equation of the line tangent to the ellipse $9x^2 + 25y^2 - 225 = 0$ at $(0, 3)$. *(Mandawe & Capote, pp. 137–138)*
>
> **Basis.** Confirm $(0, 3)$ lies on the curve ($0 + 25(9) - 225 = 0$), then substitute $(x_1, y_1) = (0, 3)$ via the tangent rule.
>
> **Step 1. Apply $x^2 \to xx_1$ and $y^2 \to yy_1$.**
> $$9x(0) + 25y(3) - 225 = 0$$
> $$75y - 225 = 0 \implies y - 3 = 0$$
>
> > [!success] Answer
> > $y - 3 = 0$ (horizontal tangent at the upper covertex).

> [!info] Diameter of a conic
> **Diameter of a conic** is the locus of the midpoints of a system of parallel chords of slope $m$.
>
> | Conic (center/vertex at origin) | Diameter equation |
> |---|---|
> | Ellipse $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} = 1$ | $y = \dfrac{-b^2 x}{a^2 m}$ |
> | Ellipse $\dfrac{x^2}{b^2} + \dfrac{y^2}{a^2} = 1$ | $y = \dfrac{-a^2 x}{b^2 m}$ |
> | Parabola $y^2 = 4ax$ | $y = \dfrac{2a}{m}$ |
> | Parabola $x^2 = 4ay$ | $x = 2am$ |
> | Hyperbola $\dfrac{x^2}{a^2} - \dfrac{y^2}{b^2} = 1$ | $y = \dfrac{b^2 x}{a^2 m}$ |
> | Hyperbola $\dfrac{y^2}{a^2} - \dfrac{x^2}{b^2} = 1$ | $y = \dfrac{a^2 x}{b^2 m}$ |
>
> *(Mandawe & Capote, pp. 138–141)*

---

## 4. Coordinate transformations and polar curves

### 4.1 Translation and rotation of axes

To shift the origin from $(0, 0)$ to $(h, k)$ without changing axis directions (**translation of axes**), substitute:

$$x = x' + h, \qquad y = y' + k$$

*(Mandawe & Capote, p. 141)*

> [!example] Worked Example 9. Translation of Axes
> Transform $2x^2 - 4xy + 3y^2 + 16x - 18y + 27 = 0$ by translating the axes to $(-3, 1)$. *(Mandawe & Capote, pp. 141–142)*
>
> **Basis.** Substitute $x = x' - 3$ and $y = y' + 1$ and expand.
>
> **Step 1. Substitute and collect like terms.**
> $$2(x' - 3)^2 - 4(x' - 3)(y' + 1) + 3(y' + 1)^2 + 16(x' - 3) - 18(y' + 1) + 27 = 0$$
> $$2(x'^2 - 6x' + 9) - 4(x'y' + x' - 3y' - 3) + 3(y'^2 + 2y' + 1) + 16x' - 48 - 18y' - 18 + 27 = 0$$
> $$2x'^2 - 4x'y' + 3y'^2 + (-12 - 4 + 16)x' + (12 + 6 - 18)y' + (18 + 12 + 3 - 48 - 18 + 27) = 0$$
> $$2(x')^2 - 4x'y' + 3(y')^2 - 6 = 0$$
> *(Notice that the new constant term equals the original left-hand side evaluated at $(h, k) = (-3, 1)$, which gives $-6$, whereas Mandawe & Capote p. 142 misprints $+12$.)*[^translation-typo]
>
> > [!success] Answer
> > $2(x')^2 - 4x'y' + 3(y')^2 - 6 = 0$.

To rotate the coordinate axes **counterclockwise** through an angle $\theta$ about the origin (**rotation of axes**), substitute:

$$x = x'\cos\theta - y'\sin\theta, \qquad y = x'\sin\theta + y'\cos\theta$$

*(Mandawe & Capote, p. 142)*

![[5-02-rotation-of-axes.png|480]]
*Counterclockwise rotation of axes by $\theta$ (left) and the hyperbola $xy = 1$ rotated $45^\circ$ CCW into $(x')^2 - (y')^2 = 2$ (right).*

> [!tip] Quick fact
> To eliminate the $xy$ term from $Ax^2 + Bxy + Cy^2 + Dx + Ey + F = 0$, choose $\theta$ satisfying $\tan 2\theta = \dfrac{B}{A - C}$ (with $\theta = 45^\circ$ when $A = C$). If the problem specifies **clockwise** rotation by $\alpha$, substitute $\theta = -\alpha$, so $x = x'\cos\alpha + y'\sin\alpha$ and $y = -x'\sin\alpha + y'\cos\alpha$.

> [!example] Worked Example 10. Rotation of Axes (EE Board March 1998 & $60^\circ$ Rotation)
> **(a)** Find the transformed equation of $xy = 1$ when the axes are rotated $45^\circ$ counterclockwise. *(Mandawe & Capote, p. 142)*
> **(b)** Find the transformed equation of the hyperbola $x^2 - 3y^2 = 4$ when the axes are rotated $60^\circ$ counterclockwise.
>
> **Basis.** Apply $x = x'\cos\theta - y'\sin\theta$ and $y = x'\sin\theta + y'\cos\theta$.
>
> **Step 1. Part (a): Substitute $\theta = 45^\circ$ ($\cos 45^\circ = \sin 45^\circ = \frac{1}{\sqrt{2}}$).**
> $$\left(\frac{x' - y'}{\sqrt{2}}\right)\left(\frac{x' + y'}{\sqrt{2}}\right) = 1$$
> $$\frac{(x')^2 - (y')^2}{2} = 1 \implies (x')^2 - (y')^2 = 2$$[^rotation-rhs-typo]
>
> **Step 2. Part (b): Substitute $\theta = 60^\circ$ ($\cos 60^\circ = \frac{1}{2}, \sin 60^\circ = \frac{\sqrt{3}}{2}$).**
> $$x = \frac{x' - \sqrt{3}y'}{2}, \qquad y = \frac{\sqrt{3}x' + y'}{2}$$
> $$\frac{(x')^2 - 2\sqrt{3}x'y' + 3(y')^2}{4} - 3\cdot\frac{3(x')^2 + 2\sqrt{3}x'y' + (y')^2}{4} = 4$$
> $$\frac{-8(x')^2 - 8\sqrt{3}x'y'}{4} = 4 \implies -2(x')^2 - 2\sqrt{3}x'y' = 4$$
> $$(x')^2 + \sqrt{3}x'y' + 2 = 0$$
>
> > [!success] Answer
> > **(a)** $(x')^2 - (y')^2 = 2$; **(b)** $(x')^2 + \sqrt{3}x'y' + 2 = 0$.

### 4.2 Polar coordinates with curvature and special curves

In **polar coordinates** $(r, \theta)$, a point is located by its signed radius vector $r$ from the pole $O$ and polar angle $\theta$ measured counterclockwise from the polar axis $Ox$. Conversion between rectangular and polar coordinates uses:

$$x = r\cos\theta, \quad y = r\sin\theta, \quad r^2 = x^2 + y^2, \quad \tan\theta = \frac{y}{x}$$

*(Mandawe & Capote, p. 143)*

The distance between two polar points $P_1(r_1, \theta_1)$ and $P_2(r_2, \theta_2)$ follows the **law of cosines**:

$$d = \sqrt{r_1^2 + r_2^2 - 2r_1 r_2 \cos(\theta_2 - \theta_1)}$$

*(Mandawe & Capote, p. 144)*

A circle of radius $a$ passing through the pole with center at $(a, \theta_0)$ has the polar equation $r = 2a\cos(\theta - \theta_0)$; in particular, $r = 2a\cos\theta$ is centered at $(a, 0)$ and $r = 2a\sin\theta$ is centered at $(a, \pi/2)$.

> [!info] Curvature and radius of curvature
> **Curvature** $\kappa$ measures how fast a plane curve turns per unit arc length; the **radius of curvature** $\rho = 1/\kappa$ is the radius of the osculating circle at $(x, y)$.
>
> Formula: $\kappa = \dfrac{|y''|}{\big[1 + (y')^2\big]^{3/2}}$, $\rho = \dfrac{\big[1 + (y')^2\big]^{3/2}}{|y''|}$
>
> Center of curvature: $x_c = x - \dfrac{y'\big[1 + (y')^2\big]}{y''}$, $y_c = y + \dfrac{1 + (y')^2}{y''}$
>
> Units: $\rho$ in length, $\kappa$ in $\text{length}^{-1}$

Several named plane curves appear regularly in board multiple-choice items and polar-area questions:

| Curve | Defining equation | Key geometric property |
|---|---|---|
| Lemniscate of Bernoulli | $r^2 = a^2 \cos 2\theta$ (or $\sin 2\theta$) | Two-loop figure-eight; defined where $\cos 2\theta \ge 0$ |
| Cardioid | $r = a(1 \pm \cos\theta)$ or $a(1 \pm \sin\theta)$ | Heart-shaped limaçon with cusp at the pole ($b = a$) |
| Rose curve | $r = a\cos n\theta$ or $a\sin n\theta$ | $n$ petals if $n$ is odd; $2n$ petals if $n$ is even |
| Polar circle (through pole) | $r = 2a\cos\theta$ or $2a\sin\theta$ | Circle of radius $a$ centered at $(a, 0)$ or $(a, \pi/2)$ |
| Cycloid | $x = a(t - \sin t),\ y = a(1 - \cos t)$ | Traced by a point on a circle of radius $a$ rolling on a line |
| Trochoid | $x = at - b\sin t,\ y = a - b\cos t$ | Traced by a point at radius $b \neq a$ on a rolling circle |
| Catenary | $y = a\cosh(x/a)$ | Shape of a uniform flexible cable hanging under its own weight |
| Circular helix (3D) | $x = a\cos t,\ y = a\sin t,\ z = ct$ | Uniform circular motion combined with constant axial speed |

![[5-03-polar-special-curves.png|480]]
*Four classic board curves: (a) lemniscate of Bernoulli $r^2 = a^2\cos 2\theta$, (b) cardioid $r = a(1+\cos\theta)$ overlaid with polar circle $r = 2a\cos\theta$, (c) cycloid generated by a rolling circle of radius $a$, and (d) catenary $y = a\cosh(x/a)$ vs. osculating parabola.*

> [!tip] Quick fact
> Symmetry tests for an algebraic curve: if every term in $x$ has even degree (or replacing $x \to -x$ leaves the equation unchanged), it is symmetric about the **$y$-axis**; if all terms have even total degree or all terms have odd degree (replacing $(x, y) \to (-x, -y)$ leaves it unchanged), it is symmetric about the **origin**.

> [!example] Worked Example 11. Polar Conversion, Polar Distance, and Curvature
> **(a)** Convert $x^2 - y^2 = 4$ to polar form. *(Mandawe & Capote, p. 143)*
> **(b)** Write the polar equation of the circle of points at distance $4$ from $(3, 30^\circ)$. *(Mandawe & Capote, pp. 143–144)*
> **(c)** Compute the radius of curvature, curvature, and center of curvature of $4x - y^2 = 0$ at $(1, 2)$.
>
> **Basis.** Use $x = r\cos\theta, y = r\sin\theta$ for (a), polar cosine law for (b), and implicit differentiation for (c).
>
> **Step 1. Part (a): Convert $x^2 - y^2 = 4$.**
> $$(r\cos\theta)^2 - (r\sin\theta)^2 = 4 \implies r^2(\cos^2\theta - \sin^2\theta) = 4 \implies r^2\cos 2\theta = 4$$
>
> **Step 2. Part (b): Apply polar cosine law.**
> $$4^2 = 3^2 + r^2 - 2(3)(r)\cos(\theta - 30^\circ) \implies r^2 - 6r\cos(\theta - 30^\circ) = 7$$
>
> **Step 3. Part (c): Differentiate $y^2 = 4x$ at $(1, 2)$.**
> $$2y y' = 4 \implies y' = \frac{2}{y} = \frac{2}{2} = 1$$
> $$y'' = -\frac{2 y'}{y^2} = -\frac{2(1)}{2^2} = -\frac{1}{2}$$
> $$\rho = \frac{(1 + 1^2)^{3/2}}{|-1/2|} = \frac{2\sqrt{2}}{0.5} = 4\sqrt{2} \approx 5.66\text{ units}, \qquad \kappa = \frac{1}{4\sqrt{2}} \approx 0.177\text{ units}^{-1}$$
> $$x_c = 1 - \frac{1(1 + 1^2)}{-1/2} = 1 + 4 = 5, \qquad y_c = 2 + \frac{1 + 1^2}{-1/2} = 2 - 4 = -2$$
>
> > [!success] Answer
> > **(a)** $r^2\cos 2\theta = 4$ (or $r = 2\sqrt{\sec 2\theta}$); **(b)** $r^2 - 6r\cos(\theta - 30^\circ) = 7$; **(c)** $\rho = 5.66$, $\kappa = 0.177$, center $(5, -2)$.

---

## 5. Solid analytic geometry

Extending analytic geometry to $(x, y, z)$ replaces slopes with **direction cosines** and replaces lines with **planes** and **quadric surfaces**.

### 5.1 3D lines and planes

Given $P_1(x_1, y_1, z_1)$ and $P_2(x_2, y_2, z_2)$:
The Euclidean distance is $d = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2 + (z_2 - z_1)^2}$, and the **direction cosines** are $l = \cos\alpha = \frac{x_2 - x_1}{d}$, $m = \cos\beta = \frac{y_2 - y_1}{d}$, and $n = \cos\gamma = \frac{z_2 - z_1}{d}$, which satisfy $l^2 + m^2 + n^2 = 1$. Any triple of **direction numbers** $(L, M, N)$ proportional to $(l, m, n)$ satisfies $l = \frac{L}{\sqrt{L^2 + M^2 + N^2}}$ (with analogous forms for $m$ and $n$). The angle $\theta$ between two 3D lines obeys $\cos\theta = l_1 l_2 + m_1 m_2 + n_1 n_2$, and segment division at fraction $k = P_1 P / P_1 P_2$ or ratio $r_1 : r_2$ uses $x = x_1 + k(x_2 - x_1) = \frac{r_2 x_1 + r_1 x_2}{r_1 + r_2}$ along each axis. *(Mandawe & Capote, pp. 145–148)*

A **3D straight line** through $(x_1, y_1, z_1)$ with direction numbers $(L, M, N)$ is written in **symmetric form** $\dfrac{x - x_1}{L} = \dfrac{y - y_1}{M} = \dfrac{z - z_1}{N}$ or **parametric form** $x = x_1 + Lt,\ y = y_1 + Mt,\ z = z_1 + Nt$. If the line is perpendicular to the plane $Ax + By + Cz + D = 0$, its direction numbers are $(A, B, C)$. *(Mandawe & Capote, pp. 148–149)*

A **plane** has general equation $Ax + By + Cz + D = 0$, point-normal form $A(x - x_1) + B(y - y_1) + C(z - z_1) = 0$, intercept form $\dfrac{x}{a} + \dfrac{y}{b} + \dfrac{z}{c} = 1$, normal form $x\cos\alpha + y\cos\beta + z\cos\gamma = P$ (where $P$ is perpendicular distance from origin to the plane),[^plane-normal-typo] and four-point determinant form $\det\begin{bmatrix} x & y & z & 1 \\ x_1 & y_1 & z_1 & 1 \\ x_2 & y_2 & z_2 & 1 \\ x_3 & y_3 & z_3 & 1 \end{bmatrix} = 0$. *(Mandawe & Capote, pp. 149–152)*

The perpendicular distance from $P_1(x_1, y_1, z_1)$ to the plane $Ax + By + Cz + D = 0$ is $d = \dfrac{|Ax_1 + By_1 + Cz_1 + D|}{\sqrt{A^2 + B^2 + C^2}}$ (with directed sign opposite to the sign of $D$). The angle $\theta$ between two planes satisfies $\cos\theta = \dfrac{A_1 A_2 + B_1 B_2 + C_1 C_2}{\sqrt{A_1^2 + B_1^2 + C_1^2}\sqrt{A_2^2 + B_2^2 + C_2^2}}$; they are perpendicular when $A_1 A_2 + B_1 B_2 + C_1 C_2 = 0$ and parallel when $\dfrac{A_1}{A_2} = \dfrac{B_1}{B_2} = \dfrac{C_1}{C_2}$.

*(Mandawe & Capote, pp. 152–153)*

### 5.2 Spheres and quadric surfaces with 3D coordinates

A **quadric surface** has second-degree general equation $Ax^2 + By^2 + Cz^2 + Dxy + Exz + Fyz + Gx + Hy + Iz + K = 0$. *(Mandawe & Capote, pp. 153–154)*

| Surface | Standard equation (centered/opening along $z$-axis) | Geometric generation / trace |
|---|---|---|
| Sphere | $(x - h)^2 + (y - k)^2 + (z - l)^2 = r^2$ | Circle rotated about a diameter |
| Ellipsoid | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} + \dfrac{z^2}{c^2} = 1$ | All three cross-sections are ellipses |
| Prolate spheroid | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} + \dfrac{z^2}{b^2} = 1$ ($a > b$) | Ellipse rotated about its **major** axis ($x$-axis) |
| Oblate spheroid | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} + \dfrac{z^2}{a^2} = 1$ ($a > b$) | Ellipse rotated about its **minor** axis ($y$-axis) |
| Circular cylinder | $x^2 + y^2 = r^2$ | Line parallel to $z$-axis translated along a circle |
| Elliptic cylinder | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} = 1$ | Line parallel to $z$-axis with elliptical cross-section |
| Circular cone | $\dfrac{x^2}{a^2} + \dfrac{y^2}{a^2} - \dfrac{z^2}{c^2} = 0$ | Intersecting line rotated about $z$-axis |
| Elliptic cone | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} - \dfrac{z^2}{c^2} = 0$ | Vertex at origin; elliptical slices for $z \neq 0$ |
| Hyperboloid of one sheet | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} - \dfrac{z^2}{c^2} = 1$ | One minus sign; continuous single surface |
| Hyperboloid of two sheets | $-\dfrac{x^2}{a^2} - \dfrac{y^2}{b^2} + \dfrac{z^2}{c^2} = 1$ | Two minus signs; two separate branches along positive term |
| Elliptic paraboloid | $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} = \dfrac{z}{c}$ | One linear variable; bowl opening along $z$-axis |
| Hyperbolic paraboloid | $\dfrac{x^2}{a^2} - \dfrac{y^2}{b^2} = \dfrac{z}{c}$ | One linear variable, opposite squared signs; saddle shape |

*(Mandawe & Capote, pp. 154–160)*[^spheroid-sheet-notes]

For 3D coordinate conversions, cylindrical coordinates $(r, \theta, z)$ use $x = r\cos\theta$, $y = r\sin\theta$, and $z = z$ with $r = \sqrt{x^2 + y^2}$ and $\theta = \arctan(y/x)$. Spherical coordinates $(r, \theta, \phi)$ use $x = r\sin\theta\cos\phi$, $y = r\sin\theta\sin\phi$, and $z = r\cos\theta$, where $r = \sqrt{x^2 + y^2 + z^2}$, $\phi = \arctan(y/x)$ is the azimuth in the $xy$-plane, and $\theta = \arccos(z/r)$ is the polar angle from the $+z$-axis.[^spherical-convention] *(Mandawe & Capote, pp. 160–161)*

> [!example] Worked Example 12. Sphere Radius and Point-to-Plane Distance
> **(a)** Find the radius of a sphere centered at the origin passing through $(5, 7, 10)$.
> **(b)** Find the perpendicular distance from $P(2, -1, 4)$ to the plane $2x - 2y + z - 5 = 0$.
>
> **Basis.** Apply 3D Euclidean distance for (a) and point-to-plane distance for (b).
>
> **Step 1. Part (a): Sphere radius.**
> $$r = \sqrt{5^2 + 7^2 + 10^2} = \sqrt{25 + 49 + 100} = \sqrt{174} \approx 13.19\text{ units}$$
>
> **Step 2. Part (b): Point-to-plane distance.**
> $$d = \frac{|2(2) - 2(-1) + 1(4) - 5|}{\sqrt{2^2 + (-2)^2 + 1^2}} = \frac{|4 + 2 + 4 - 5|}{\sqrt{9}} = \frac{5}{3} \approx 1.67\text{ units}$$
>
> > [!success] Answer
> > **(a)** $r \approx 13.19\text{ units}$; **(b)** $d = \dfrac{5}{3} \approx 1.67\text{ units}$.

---

## 6. Self-checks

> [!question]- 1. Why does the shortcut $A_{\text{ellipse}} = \pi\sqrt{AC}$ fail on $9x^2 + 18x + 25y^2 - 100y = 16$?
> > [!success]- Answer
> > Completing the square gives $9(x + 1)^2 + 25(y - 2)^2 = 125$, so $M = 125 \neq AC = 225$. The true semi-axes are $a = \sqrt{125/9}$ and $b = \sqrt{125/25}$, giving $A = \pi ab = \pi M / \sqrt{AC} = 25\pi/3$, whereas $\pi\sqrt{AC}$ wrongly yields $15\pi$.

> [!question]- 2. How can you tell whether $4x^2 - 9y^2 + 16x + 18y - 29 = 0$ has a horizontal or vertical transverse axis without completing the square?
> > [!success]- Answer
> > Beware: you must check the sign of $M$ on the right-hand side after completing the square! Here $4(x + 2)^2 - 9(y - 1)^2 = 29 + 16 - 9 = 36 > 0$, so the positive term is $(x + 2)^2$ and the transverse axis is horizontal. If the right-hand side had been negative ($M < 0$), then dividing by $M$ would flip the signs and make the transverse axis vertical.

> [!question]- 3. Two intersecting lines have $A_1 A_2 + B_1 B_2 > 0$. Which sign in the distance-equating bisector formula gives the acute bisector, and how do you double-check in 5 seconds?
> > [!success]- Answer
> > Taking the minus ($-$) sign gives the acute bisector when $A_1 A_2 + B_1 B_2 > 0$. As a 5-second sanity check, compute $\tan\phi = |(m_b - m_1)/(1 + m_b m_1)|$ between one given line and your candidate bisector: if $\tan\phi < 1$ ($\phi < 45^\circ$), it is the acute bisector.

> [!question]- 4. A quadratic equation $3x^2 - 2xy + 4y^2 + 2x - 4y + 12 = 0$ represents which type of conic?
> > [!success]- Answer
> > Compute $B^2 - 4AC = (-2)^2 - 4(3)(4) = 4 - 48 = -44 < 0$. With $B \neq 0$ and $B^2 - 4AC < 0$, the non-degenerate conic is an ellipse (or empty/point locus if $M \le 0$ after translation and rotation).

> [!question]- 5. A flexible uniform cable hangs freely between two poles. Is its exact curve a parabola or a catenary, and why do the two look similar at mid-span?
> > [!success]- Answer
> > Its exact curve is a **catenary** ($y = a\cosh(x/a)$) because load is uniform per unit arc length of cable, not per horizontal unit length. Expanding $\cosh(x/a) = 1 + \frac{x^2}{2a^2} + \dots$ shows the catenary matches the osculating parabola $y = a + x^2/(2a)$ near the vertex $x = 0$.

> [!question]- 6. Which quadric surface is $x^2 - 4y^2 - 9z^2 = 36$, and which axis does it open along?
> > [!success]- Answer
> > Dividing by $36$ gives $\frac{x^2}{36} - \frac{y^2}{9} - \frac{z^2}{4} = 1$. Two squared terms are negative and one is positive, so it is a **hyperboloid of two sheets** opening along the positive term's axis (the **$x$-axis**).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Acute vs. Obtuse Angle Bisector
- **Spot it:** Two lines $A_1 x + B_1 y + C_1 = 0$ and $A_2 x + B_2 y + C_2 = 0$; asks for "acute angle bisector" or "obtuse angle bisector."
- **3-Minute Steps:**
  1. Form $\frac{A_1 x + B_1 y + C_1}{\sqrt{A_1^2 + B_1^2}} = \pm\frac{A_2 x + B_2 y + C_2}{\sqrt{A_2^2 + B_2^2}}$ and clear denominators.
  2. Check $A_1 A_2 + B_1 B_2$: if $> 0$, $(-)$ is acute and $(+)$ is obtuse; if $< 0$, $(+)$ is acute and $(-)$ is obtuse.
- **Traps & conventions:** Never forget the square-root denominators; do not assume $(+)$ is always acute.
- **Sanity check:** Pick the slope $m_b$ of your chosen bisector and $m_1$ of line 1; verify $\left|\frac{m_b - m_1}{1 + m_b m_1}\right| < 1$ for acute ($> 1$ for obtuse).

### Pattern 2: Conic reduction and parameters
- **Spot it:** General quadratic $Ax^2 + Cy^2 + Dx + Ey + F = 0$; asks for foci distance $2c$, latus rectum, area, or directrix location.
- **3-Minute Steps:**
  1. Complete the square: $A(x - h)^2 + C(y - k)^2 = M$.
  2. Divide by $M$ to read $a^2$ and $b^2$ directly.
  3. Compute $c = \sqrt{a^2 - b^2}$ (ellipse) or $\sqrt{a^2 + b^2}$ (hyperbola), then $e = c/a$, $\text{LR} = 2b^2/a$, directrix offset $d = a/e$, or ellipse area $\pi ab$.
- **Traps & conventions:** Never use $a = \sqrt{C}$ or $A = \pi\sqrt{AC}$ unless $M = AC$. On hyperbolas, $a^2$ is under whichever squared term is **positive** after dividing by $M$ (not necessarily the larger denominator).
- **Sanity check:** Ellipse always has $0 < e < 1$ and $d > a > c$; hyperbola always has $e > 1$ and $c > a > d$.

### Pattern 3: Tangent Line to a Circle or Conic / Tangent Circles
- **Spot it:** Circle or conic equation with a point on the curve $(x_1, y_1)$, or two circles described as "tangent" asking for the common tangent line.
- **3-Minute Steps:**
  1. For one conic at $(x_1, y_1)$: replace $x^2 \to x x_1$, $y^2 \to y y_1$, $x \to (x + x_1)/2$, $y \to (y + y_1)/2$.
  2. For two tangent circles: normalize $x^2 + y^2$ coefficients to $1$ and subtract the two equations to cancel the squared terms.
- **Traps & conventions:** Confirm $(x_1, y_1)$ lies on the conic before using the substitution rule; if it lies outside, the formula gives the chord of contact rather than a tangent.
- **Sanity check:** For two tangent circles, verify $d_{\text{centers}} = r_1 + r_2$ (external) or $|r_1 - r_2|$ (internal) and check that the point of tangency satisfies the resulting line.

### Pattern 4: Rotation of Axes and Polar/Curvature Calculations
- **Spot it:** Curve rotated by $\theta$ (often $45^\circ$ or $60^\circ$), rectangular-to-polar equation, or curvature / center of curvature at $(x, y)$.
- **3-Minute Steps:**
  1. Rotation CCW by $\theta$: substitute $x = x'\cos\theta - y'\sin\theta$ and $y = x'\sin\theta + y'\cos\theta$ (negate $\theta$ if clockwise).
  2. Curvature: compute $y'$ and $y''$ at the point, then $\rho = (1 + y'^2)^{3/2}/|y''|$ and $\kappa = 1/\rho$.
- **Traps & conventions:** Clockwise rotation flips the sign of $\sin\theta$. Radius of curvature $\rho$ is always positive even when $y'' < 0$.
- **Sanity check:** Test one point $(x', y')$ by converting back to $(x, y)$ and confirming it satisfies the original curve equation.

---

## Appendix A. Formula sheet

### Coordinates and straight lines

| Quantity | Formula | Symbols and units |
|---|---|---|
| Distance (2D) | $d = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$ | $(x_i, y_i)$ coordinates; $d$ length |
| Segment division | $x = \dfrac{r_2 x_1 + r_1 x_2}{r_1 + r_2} = x_1 + k(x_2 - x_1)$ | $r_1:r_2 = P_1 P:PP_2$; $k = P_1 P/P_1 P_2$ |
| Slope & angle | $m = \tan\theta = \dfrac{y_2 - y_1}{x_2 - x_1}$, $\tan\phi = \dfrac{m_2 - m_1}{1 + m_1 m_2}$ | $m$ dimensionless; $\theta, \phi$ angle |
| Point-to-line distance | $d = \dfrac{\|Ax_1 + By_1 + C\|}{\sqrt{A^2 + B^2}}$ | $Ax + By + C = 0$; $d$ length |
| Parallel lines distance | $d = \dfrac{\|C_1 - C_2\|}{\sqrt{A^2 + B^2}}$ | $Ax + By + C_{1,2} = 0$; $d$ length |
| Polygon area | $A = \frac{1}{2}\big\|\sum(x_i y_{i+1} - y_i x_{i+1})\big\|$ | Vertices in order ($x_{n+1}=x_1$) |

### Conic Sections ($B = 0$ Standard Forms)

| Conic | Standard equation (horizontal) | Focus / eccentricity / LR | Notes |
|---|---|---|---|
| Circle | $(x - h)^2 + (y - k)^2 = r^2$ | $e = 0$ | $h = -D/(2A),\ k = -E/(2A)$ |
| Parabola | $(y - k)^2 = 4a(x - h)$ | $e = 1$, $\text{LR} = \|4a\|$ | Directrix $x = h - a$ |
| Ellipse | $\dfrac{(x - h)^2}{a^2} + \dfrac{(y - k)^2}{b^2} = 1$ | $c = \sqrt{a^2 - b^2},\ e = \dfrac{c}{a} < 1$, $\text{LR} = \dfrac{2b^2}{a}$ | $A = \pi ab$, $d = a/e$ |
| Hyperbola | $\dfrac{(x - h)^2}{a^2} - \dfrac{(y - k)^2}{b^2} = 1$ | $c = \sqrt{a^2 + b^2},\ e = \dfrac{c}{a} > 1$, $\text{LR} = \dfrac{2b^2}{a}$ | Asymptotes $y - k = \pm\frac{b}{a}(x - h)$ |

### Transformations and polar or 3D geometry

| Topic | Formula | Symbols and units |
|---|---|---|
| Rotation (CCW by $\theta$) | $x = x'\cos\theta - y'\sin\theta$, $y = x'\sin\theta + y'\cos\theta$ | $\tan 2\theta = \dfrac{B}{A - C}$ eliminates $xy$ |
| Polar conversion | $x = r\cos\theta,\ y = r\sin\theta,\ r^2 = x^2 + y^2$ | $r$ length; $\theta$ polar angle |
| Polar distance | $d = \sqrt{r_1^2 + r_2^2 - 2r_1 r_2 \cos(\theta_2 - \theta_1)}$ | Cosine law in polar plane |
| Radius of curvature | $\rho = \dfrac{[1 + (y')^2]^{3/2}}{\|y''\|}$, $\kappa = \dfrac{1}{\rho}$ | $\rho$ length; $\kappa\ \text{length}^{-1}$ |
| 3D direction cosines | $l^2 + m^2 + n^2 = 1$, $\cos\theta = l_1 l_2 + m_1 m_2 + n_1 n_2$ | $(l, m, n)$ unit direction vector |
| Point-to-plane distance | $d = \dfrac{\|Ax_1 + By_1 + Cz_1 + D\|}{\sqrt{A^2 + B^2 + C^2}}$ | $Ax + By + Cz + D = 0$ |
| Cylindrical / Spherical | $x = r\cos\theta,\ y = r\sin\theta$ / $x = r\sin\theta\cos\phi,\ y = r\sin\theta\sin\phi,\ z = r\cos\theta$ | $\theta$ polar from $+z$; $\phi$ azimuth |

---

## Appendix B. Board traps

1. **Reversed ratio weights in segment division.** Writing $\frac{r_1 x_1 + r_2 x_2}{r_1 + r_2}$ instead of $\frac{r_2 x_1 + r_1 x_2}{r_1 + r_2}$ places the point near the wrong end whenever $r_1 \neq r_2$.
2. **Assuming $A_{\text{ellipse}} = \pi\sqrt{AC}$ always holds.** Mandawe & Capote's $\pi\sqrt{AC}$ and $a = \sqrt{C}$ shortcuts hold only when the completed-square RHS equals $AC$ ($M = AC$); always use $A = \pi ab = \pi M/\sqrt{AC}$.
3. **Confusing $a$ and $b$ in a hyperbola.** Unlike an ellipse (where $a > b$ always), in a hyperbola $a$ belongs to the **positive** squared term and may be smaller than, equal to, or larger than $b$.
4. **Assuming the hyperbola orientation before dividing by $M$.** In $Ax^2 - Cy^2 + Dx + Ey + F = 0$, if completing the square leaves a negative constant $M < 0$ on the RHS, then dividing by $M$ reverses the signs and makes the transverse axis vertical.
5. **Clockwise vs. counterclockwise rotation signs.** Standard rotation formulas $x = x'\cos\theta - y'\sin\theta$ assume counterclockwise rotation; a clockwise rotation by $\alpha$ requires $\theta = -\alpha$.
6. **Negative distance or negative radius of curvature.** Board problems asking for distance from a point to a line/plane or radius of curvature $\rho$ expect non-negative magnitudes even when the numerator or $y''$ is negative.
7. **Blindly picking $(+)$ for the acute angle bisector.** Whether $(+)$ or $(-)$ bisects the acute angle depends on the sign of $A_1 A_2 + B_1 B_2$; always check $\tan\phi < 1$ on the candidate bisector.
8. **Substituting an exterior point into the tangent-line rule.** Replacing $x^2 \to x x_1$ only produces a tangent line when $(x_1, y_1)$ lies on the conic; if $(x_1, y_1)$ lies outside, it produces the chord of contact.
9. **Assuming a hanging cable is a parabola.** A flexible cable carrying its own uniform weight forms a **catenary** ($y = a\cosh(x/a)$), whereas a cable carrying a uniform *horizontal* load (such as a suspension-bridge deck) forms a parabola.
10. **Confusing cardioid and polar circle equations.** $r = 2a\cos\theta$ is a **circle** of radius $a$ through the pole, while $r = a(1 + \cos\theta)$ is a **cardioid** with cusp at the pole and maximum extent $2a$.
11. **Missing the $\pm$ on hyperbola asymptotes.** Both asymptotes $y - k = \pm\frac{b}{a}(x - h)$ pass through $(h, k)$; dropping the minus sign omits half the asymptote pair.
12. **Mixing math and physics spherical angle labels.** Mandawe & Capote use $\theta$ from the $+z$-axis and $\phi$ in the $xy$-plane; some physics and calculus texts swap $\theta$ and $\phi$.

---

## Appendix C. Source index

Source: Mandawe & Capote, *Engineering Mathematics Formulas*, Chapters 5–6 (book pp. 105–163; PDF pp. 64–93).

| Book pages | PDF pages | Source topic | Pack section |
|---|---|---|---|
| 105–108 | 64–65 | Rectangular coordinates, distance, segment division, slopes, parallel/perpendicular lines, angle between lines, triangle/polygon area | Section 1.1, Section 1.2 |
| 109–112 | 66–67 | Equation of locus, straight-line forms, normal form, intersection, point-to-line & parallel-line distance | Section 1.1, Section 1.2 |
| 113–114 | 68 | Conics: general equation, cutting planes, eccentricity, discriminant $B^2 - 4AC$ | Section 2.1 |
| 115–118 | 69–70 | Circle: general and standard equations, center, radius, reduction | Section 2.2 |
| 119–123 | 71–73 | Ellipse: standard forms, center, semi-axes, area, perimeter, LR, focal distance, eccentricity | Section 3.1 |
| 124–129 | 73–76 | Parabola: 4 orientations, vertex, focal distance, LR, eccentricity, reduction | Section 2.3 |
| 130–136 | 76–79 | Hyperbola: horizontal/vertical transverse axis, center, $a, b$, LR, eccentricity, asymptotes, reduction | Section 3.2 |
| 136–141 | 79–82 | Tangents and normals to conics, diameters of ellipse/parabola/hyperbola | Section 3.3 |
| 141–142 | 82 | Translation of axes, rotation of axes | Section 4.1 |
| 143–144 | 83 | Polar coordinates, polar distance, parametric equations | Section 4.2 |
| 145–153 | 84–88 | Solid analytic geometry: 3D distance, direction cosines/numbers, segment division, 3D lines, planes, point-to-plane distance, angle between planes | Section 5.1 |
| 153–160 | 88–91 | Quadric surfaces: cylinders, cones, sphere, ellipsoid, spheroids, hyperboloids, paraboloids | Section 5.2 |
| 160–163 | 91–93 | Cylindrical coordinates, spherical coordinates, 3D translation and rotation | Section 5.2 (3D transformation formulas noted in Appendix A scope; pure 3D rotation matrices omitted as rare on MESL) |

---

[^parabola-h-typo]: Mandawe & Capote (p. 127) prints $h = \frac{(-4)^2 - 4(1)(-32)}{4(1)(-12)} = +3$ because it drops the negative sign in $-48$. Recomputing gives $h = 144/(-48) = -3$, which matches the same book's completing-the-square solution on p. 129.
[^ellipse-shortcut]: Mandawe & Capote (pp. 120–121) states $a = \sqrt{C},\ b = \sqrt{A}$ and $A = \pi\sqrt{AC}$ when $M = -F + \frac{D^2}{4A} + \frac{E^2}{4C}$ is divisible by $A$ and $C$. Algebraically, $a = \sqrt{M/A}$ and $b = \sqrt{M/C}$ equal $\sqrt{C}$ and $\sqrt{A}$ only when $M = AC$.
[^ellipse-sign-typo]: Mandawe & Capote (p. 120) prints $9(x^2 - 2x + 1)$ on the intermediate line before $9(x + 1)^2$; the correct expansion of $9x^2 + 18x$ requires $+2x$.
[^hyperbola-asymptote-sign]: Mandawe & Capote (p. 134) writes $y - k = m(x - h)$ with $m = b/a$ (or $a/b$) and omits the $\pm$ sign for the second asymptote.
[^hyperbola-shortcut]: As with the ellipse, Mandawe & Capote's alternate shortcut $a = \sqrt{-C},\ b = \sqrt{A}$ on p. 136 holds only when the completed-square RHS $M$ equals $|AC|$ (here $144 = 16 \times 9$).
[^translation-typo]: Mandawe & Capote (p. 142) prints $2(x')^2 - 4x'y' + 3(y')^2 + 12 = 0$; evaluating $2(-3)^2 - 4(-3)(1) + 3(1)^2 + 16(-3) - 18(1) + 27$ gives $18 + 12 + 3 - 48 - 18 + 27 = -6$.
[^rotation-rhs-typo]: Mandawe & Capote (p. 142) prints $= 4$ on the second expanded line of the $xy = 1$ rotation example before restoring $= 1$ on the third line and arriving at $(x')^2 - (y')^2 = 2$.
[^plane-normal-typo]: Mandawe & Capote (p. 151) defines $P$ in the normal form of a plane as "distance from the origin to the given point," a misprint for "to the given plane."
[^spheroid-sheet-notes]: Mandawe & Capote (p. 157) labels both prolate and oblate spheroids with the orientation along $x$ vs. $y$; in the book's p. 155 circular cone opening on $x$, $y^2$ and $z^2$ share equal coefficient $b^2$. On p. 159, the hyperboloid of two sheets opens along whichever variable carries the single positive squared term ($+1$ on RHS).
[^spherical-convention]: Mandawe & Capote (p. 161) uses $\theta$ for the polar (zenith) angle from the $+z$-axis and $\phi$ for the azimuthal angle in the $xy$-plane (physics/ISO convention); mathematics textbooks often swap $\theta$ and $\phi$.
