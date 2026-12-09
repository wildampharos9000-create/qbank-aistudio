---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: General Mathematics
semester: 1st Year - 1st Semester
topic: "Plane & solid geometry (mensuration)"
subtopic: ["Plane figures", "Solids & volumes"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences (Ch. 3 Plane Geometry, pp. 68-89; Ch. 4 Solid Geometry, pp. 90-104)"
tags:
  - Plane-and-solid-geometry
  - Plane-figures
  - Solids-and-volumes
needs:
  - "[[Algebra and Equations]]"
  - "[[Plane and Spherical Trigonometry]]"
---
# Plane and Solid Geometry (Mensuration)

> [!abstract] Overview
> - **Section 1** covers triangles (medians, angle bisectors, altitudes, centers, Heron's formula, incircle, circumcircle, excircle), quadrilaterals (parallelogram, rhombus, trapezoid, Bretschneider, Brahmagupta, Ptolemy, and bicentric figures), and regular polygons.
> - **Section 2** covers circle angle theorems, power-of-a-point relations, circular sectors and segments (partially filled horizontal pipes), grazing-rope sweeps, ellipses, parabolic segments, and special plane curves.
> - **Section 3** covers polyhedra and the five Platonic solids, prisms and truncated prisms, cylinders, pyramids, sector-rolled cones, frustums, the prismatoidal formula, similar-solid scaling, spherical sections, the torus, and the Theorems of Pappus-Guldinus.
> - **Section 4** provides six folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote & Mandawe, *Engineering Mathematics & Sciences*, Chapter 3 (Plane Geometry, pp. 68–89) and Chapter 4 (Solid Geometry, pp. 90–104), cited as `(Capote & Mandawe, p. NN)`.

**How to read this pack.** Sections 1 through 3 follow the textbook sequence from 2D plane figures to 3D solids, pairing quick-scan facts with full derivations, Python-verified worked examples, and flagged textbook misprints. Use the **Board-Exam Solving Guide** before timed drills to match givens to a three-minute solution path.

**Assumed background.** Basic triangle trigonometry, radian-degree conversions, and the laws of sines and cosines from [[Trigonometry]], together with algebraic manipulation from [[Algebra & equations]].

---

## 1. Triangles, quadrilaterals and polygons

Every mensuration problem in plane geometry reduces to decomposing a figure into triangles or applying an invariant relation (semiperimeter, cyclic angle sum, or central-triangle symmetry). Keep track of whether an equation uses the **semiperimeter** $s$ or a single side length before substituting.

![[4-01-triangle-circles.png|480]]
*Triangle $ABC$ with sides $a, b, c$, altitude $h_b$, inscribed circle of radius $r = A_T / s$ centered at $I$, and circumscribed circle of radius $R = abc / (4A_T)$ centered at $O$. (Basis: Capote & Mandawe, pp. 69–72)*

### 1.1 Triangle centers and area relations

> [!tip] Quick fact
> For any triangle with sides $a, b, c$, the **triangle inequality** requires $a + b > c$ (equivalently, $|a - b| < c < a + b$). An **exterior angle** equals the sum of the two remote interior angles: $\theta = \alpha + \beta$. *(Capote & Mandawe, pp. 72–73)*

Four classical points of concurrency govern triangle geometry on the ME board, each defined by a distinct set of lines.

> [!info] Triangle Centers (Centroid, Orthocenter, Incenter, Circumcenter)
> **Centroid ($G$):** The intersection of the three **medians** (segments from each vertex to the midpoint of the opposite side). The centroid divides each median in a $2:1$ ratio measured from the vertex and is the triangle's uniform-lamina center of mass.
> **Orthocenter ($H$):** The intersection of the three **altitudes** (perpendiculars dropped from each vertex to the opposite side or its extension). It lies inside acute triangles, at the right-angle vertex of right triangles, and outside obtuse triangles.
> **Incenter ($I$):** The intersection of the three **interior angle bisectors**. It is equidistant from all three sides, so it is the center of the **inscribed circle (incircle)** of radius $r$.
> **Circumcenter ($O$):** The intersection of the three **perpendicular bisectors** of the sides. It is equidistant from all three vertices, so it is the center of the **circumscribed circle (circumcircle)** of radius $R$.
> *(Capote & Mandawe, pp. 68–72)*

For a triangle with vertices $A, B, C$ and opposite sides $a, b, c$, the **semiperimeter** is $s = (a+b+c)/2$. The lengths of the **medians** ($m_a, m_b, m_c$; denoted $h_a, h_b, h_c$ in Capote & Mandawe), **interior angle bisectors** ($l_a, l_b, l_c$), **altitudes** ($h_a, h_b, h_c$), and **midsegments** ($L_a, L_b, L_c$ joining side midpoints) follow directly from Stewart's theorem and similar triangles *(Capote & Mandawe, pp. 68–70)*:

$$m_a = \frac{1}{2}\sqrt{2b^2 + 2c^2 - a^2}, \qquad l_a = \frac{2}{b+c}\sqrt{bcs(s-a)}, \qquad h_a = \frac{2A_T}{a}, \qquad L_a = \frac{a}{2}$$

Note an important property of an interior angle bisector $l_b$ drawn from vertex $B$ to side $b$: if it divides side $b$ into adjacent segments $x$ (next to $c$) and $b - x$ (next to $a$), then by the angle-bisector theorem $x / c = (b - x) / a$, and its squared length satisfies $l_b^2 = ac - x(b-x)$ *(Capote & Mandawe, p. 69)*.

Five standard forms give the triangle area $A_T$ depending on which data are known *(Capote & Mandawe, pp. 70–72)*:

1. **Base and altitude:** $A_T = \frac{1}{2}bh$.
2. **Two sides and included angle (SAS):** $A_T = \frac{1}{2}ab\sin\theta$.
3. **One side and two adjacent angles (ASA):** $A_T = \frac{b^2 \sin\alpha \sin\gamma}{2\sin\beta}$ (where $\beta$ is opposite side $b$).
4. **Three sides (Heron's formula):** $A_T = \sqrt{s(s-a)(s-b)(s-c)}$.
5. **Circle radii:** $A_T = rs$ for the **incircle** radius $r$; $A_T = \frac{abc}{4R}$ (and $d = 2R = \frac{ab}{h_c}$) for the **circumcircle** radius $R$; and $A_T = r_a(s-a)$ for the **excircle** (escribed circle) tangent externally to side $a$ and the extensions of sides $b$ and $c$.

> [!tip] Quick fact
> In Capote & Mandawe (p. 68), the symbol $h_a$ is reused for medians, angle bisectors, and altitudes on consecutive pages. In calculation work, write $m_a$ for median, $l_a$ for angle bisector, and $h_a$ strictly for altitude so you never mix them up.

> [!example] Worked Example 1. Inscribed and Circumscribed Radii of a Triangle
> A triangle has sides $a = 13\text{ cm}$, $b = 14\text{ cm}$, and $c = 15\text{ cm}$. Find (a) its area, (b) the radius $r$ of the inscribed circle, (c) the radius $R$ of the circumscribed circle, and (d) the altitude, median, and angle bisector drawn to the $14\text{ cm}$ side. *(Board pattern; method from Capote & Mandawe, pp. 68–72)*
>
> **Basis.** Euclidean plane triangle; Heron's formula gives exact area, from which $r$, $R$, and the cevians to side $b$ follow directly.
>
> **Step 1. Compute the semiperimeter $s$ and area $A_T$.**
> $$s = \frac{a + b + c}{2} = \frac{13\text{ cm} + 14\text{ cm} + 15\text{ cm}}{2} = 21\text{ cm}$$
> $$A_T = \sqrt{s(s-a)(s-b)(s-c)} = \sqrt{21(21-13)(21-14)(21-15)\text{ cm}^4} = \sqrt{21 \times 8 \times 7 \times 6\text{ cm}^4} = 84\text{ cm}^2$$
>
> **Step 2. Compute the incircle radius $r$ and circumcircle radius $R$.**
> $$r = \frac{A_T}{s} = \frac{84\text{ cm}^2}{21\text{ cm}} = 4.00\text{ cm}$$
> $$R = \frac{abc}{4A_T} = \frac{(13\text{ cm})(14\text{ cm})(15\text{ cm})}{4(84\text{ cm}^2)} = \frac{2730}{336}\text{ cm} = 8.125\text{ cm}$$
>
> **Step 3. Compute the altitude $h_b$, median $m_b$, and angle bisector $l_b$ to side $b = 14\text{ cm}$.**
> $$h_b = \frac{2A_T}{b} = \frac{2(84\text{ cm}^2)}{14\text{ cm}} = 12.00\text{ cm}$$
> $$m_b = \frac{1}{2}\sqrt{2a^2 + 2c^2 - b^2} = \frac{1}{2}\sqrt{2(13)^2 + 2(15)^2 - 14^2}\text{ cm} = \frac{1}{2}\sqrt{592}\text{ cm} = 12.17\text{ cm}$$
> $$l_b = \frac{2}{a+c}\sqrt{acs(s-b)} = \frac{2}{13+15}\sqrt{(13)(15)(21)(21-14)}\text{ cm} = \frac{2}{28}\sqrt{28\,665}\text{ cm} = 12.09\text{ cm}$$
>
> > [!success] Answer
> > $A_T = 84\text{ cm}^2$, $r = 4.00\text{ cm}$, $R = 8.125\text{ cm}$, $h_b = 12.00\text{ cm}$, $m_b = 12.17\text{ cm}$, and $l_b = 12.09\text{ cm}$. Notice the natural ordering $h_b \le l_b \le m_b$.

### 1.2 Quadrilaterals and cyclic figures

Standard quadrilaterals (square, rectangle, parallelogram, rhombus, trapezoid) share a unified area pattern: $A = (\text{average base})(\text{altitude})$, or $A = \frac{1}{2} d_1 d_2 \sin\theta$ in terms of diagonals $d_1, d_2$ intersecting at angle $\theta$. For a **rhombus**, the diagonals are perpendicular ($\theta = 90^\circ$); therefore $A = \frac{1}{2} d_1 d_2$. For a **trapezoid** with parallel bases $a, b$, altitude $h$, and base angles $\alpha, \theta$, the area is $A = \frac{1}{2}(a+b)h$, the median is $M = (a+b)/2$, and the perimeter is $P = a + b + h(\csc\alpha + \csc\theta)$ *(Capote & Mandawe, pp. 73–75)*.

For a **general quadrilateral** with consecutive sides $a, b, c, d$, semiperimeter $s = (a+b+c+d)/2$, and interior angles $A, B, C, D$, **Bretschneider's formula** gives the area from the four sides and the half-sum of either pair of opposite angles $\theta = \frac{A+C}{2}$ (or $\frac{B+D}{2}$) *(Capote & Mandawe, p. 76)*:

$$A_q = \sqrt{(s-a)(s-b)(s-c)(s-d) - abcd\cos^2\theta}$$

When all four vertices lie on a single circle, the figure gains special symmetry.

> [!info] Cyclic Quadrilateral, Brahmagupta's Formula, and Ptolemy's Theorem
> A **cyclic quadrilateral** is a four-sided polygon whose vertices all lie on a common circle. Because opposite angles are supplementary ($A + C = 180^\circ$ and $B + D = 180^\circ$), $\theta = 90^\circ$ and $\cos\theta = 0$, reducing Bretschneider's formula to **Brahmagupta's formula**:
> Formula: $A = \sqrt{(s-a)(s-b)(s-c)(s-d)}$ | Units: $\text{length}^2$
> Its circumcircle radius (Parameshvara's formula) is $R = \frac{\sqrt{(ab+cd)(ac+bd)(ad+bc)}}{4A}$.
> **Ptolemy's theorem** relates the diagonals $d_1, d_2$ of a cyclic quadrilateral to its consecutive sides $a, b, c, d$:
> Formula: $d_1 d_2 = ac + bd$ | Units: $\text{length}^2$
> *(Capote & Mandawe, p. 77)*

A separate condition governs when a circle can be inscribed *inside* a quadrilateral so that it is tangent to all four sides (**tangential quadrilateral**). By equal tangent segments from each vertex, a tangential quadrilateral exists if and only if the sums of opposite sides are equal: $a + c = b + d = s$, in which case $A = rs$. When a quadrilateral is **both cyclic and tangential** (a **bicentric quadrilateral**), substituting $s - a = c$, $s - c = a$, $s - b = d$, and $s - d = b$ into Brahmagupta's formula yields *(Capote & Mandawe, p. 78)*[^bicentric]

$$A = rs = \sqrt{abcd}$$

> [!tip] Quick fact
> Never apply $A = \sqrt{abcd}$ blindly to four given sides. Check two things first: (1) opposite sides must sum equally ($a+c = b+d$), and (2) the quadrilateral must be cyclic (maximum area for those four sides, which the board problem states as "inscribed in a circle").

> [!example] Worked Example 2. Bicentric Quadrilateral (Inscribed and Circumscribed Circles)
> A quadrilateral with consecutive sides $a = 8\text{ in}$, $b = 10\text{ in}$, $c = 14\text{ in}$, and $d = 12\text{ in}$ is inscribed in a circle. A second circle is inscribed inside the quadrilateral tangent to all four sides. Find (a) the area of the quadrilateral, (b) the diameter of the inscribed circle, (c) the radius of the circumscribing circle, and (d) the lengths of the two diagonals. *(Board pattern; method from Capote & Mandawe, pp. 77–78)*
>
> **Basis.** Opposite side sums are $a + c = 8 + 14 = 22\text{ in}$ and $b + d = 10 + 12 = 22\text{ in}$, so a tangential incircle exists; because the quadrilateral is also cyclic, it is bicentric.
>
> **Step 1. Compute semiperimeter $s$ and area $A$.**
> $$s = \frac{a+b+c+d}{2} = \frac{8 + 10 + 14 + 12}{2}\text{ in} = 22\text{ in}$$
> $$A = \sqrt{abcd} = \sqrt{(8)(10)(14)(12)\text{ in}^4} = \sqrt{13\,440\text{ in}^4} = 115.93\text{ in}^2$$
>
> **Step 2. Compute the inscribed circle diameter $d_{\text{in}}$.**
> $$r = \frac{A}{s} = \frac{115.931\text{ in}^2}{22\text{ in}} = 5.270\text{ in}$$
> $$d_{\text{in}} = 2r = 2(5.270\text{ in}) = 10.54\text{ in}$$
>
> **Step 3. Compute the circumcircle radius $R$.**
> $$R = \frac{\sqrt{(ab+cd)(ac+bd)(ad+bc)}}{4A} = \frac{\sqrt{(8\cdot 10 + 14\cdot 12)(8\cdot 14 + 10\cdot 12)(8\cdot 12 + 10\cdot 14)}}{4(115.931)}\text{ in}$$
> $$R = \frac{\sqrt{(248)(232)(236)}}{463.724}\text{ in} = \frac{3684.88}{463.724}\text{ in} = 7.95\text{ in}$$
>
> **Step 4. Find diagonals $d_1$ and $d_2$ via Ptolemy's theorem and the cyclic diagonal identity.**
> $$d_1 = \sqrt{\frac{(ac+bd)(ad+bc)}{ab+cd}} = \sqrt{\frac{(232)(236)}{248}}\text{ in} = 14.86\text{ in}$$
> $$d_2 = \frac{ac + bd}{d_1} = \frac{232\text{ in}^2}{14.8585\text{ in}} = 15.61\text{ in}$$
>
> > [!success] Answer
> > $A = 115.93\text{ in}^2$, inscribed diameter $d_{\text{in}} = 10.54\text{ in}$, circumradius $R = 7.95\text{ in}$, and diagonals $d_1 = 14.86\text{ in}$, $d_2 = 15.61\text{ in}$.

### 1.3 Regular polygons and angle sums

For any simple $n$-sided **convex polygon**, every interior angle is less than $180^\circ$ and every vertex points outward. Summing the interior angles over $n - 2$ triangles gives the interior sum, while walking once around the perimeter turns through $360^\circ$ regardless of $n$ *(Capote & Mandawe, pp. 78–79)*:

$$\text{Interior sum } S_i = (n - 2)180^\circ, \qquad \text{Exterior sum } S_e = 360^\circ, \qquad \text{Diagonals } N = \frac{n(n - 3)}{2}$$

When the polygon is **regular** (all sides equal to $b$ and all angles equal), dividing by $n$ gives one interior angle $\theta = \frac{(n-2)180^\circ}{n}$ and one exterior (central) angle $\beta = \frac{360^\circ}{n}$. Splitting a regular $n$-gon from its center into $n$ congruent isosceles triangles (and bisecting each into $2n$ right triangles with central half-angle $\frac{180^\circ}{n}$) yields all three standard area and perimeter sets *(Capote & Mandawe, pp. 79–80)*:

| Given parameter | Perimeter $P$ | Area $A$ |
|---|---|---|
| Side length $b$ | $nb$ | $\frac{1}{4} n b^2 \cot\left(\frac{180^\circ}{n}\right)$ |
| Circumradius $R$ (inscribed in circle) | $2 n R \sin\left(\frac{180^\circ}{n}\right)$ | $\frac{1}{2} n R^2 \sin\left(\frac{360^\circ}{n}\right)$ |
| Apothem / inradius $r$ (circumscribing circle) | $2 n r \tan\left(\frac{180^\circ}{n}\right)$ | $n r^2 \tan\left(\frac{180^\circ}{n}\right)$ |

> [!tip] Quick fact
> Standard polygon names tested in board terminology: heptagon (7), nonagon/enneagon (9), decagon (10), undecagon (11), dodecagon (12), pentadecagon (15), icosagon (20), chiliagon (1000), and myriagon (10,000). *(Capote & Mandawe, p. 78)*

> [!example] Worked Example 3. Regular Polygon Inscribed in a Circle
> A regular dodecagon ($n = 12$) is inscribed in a circle of radius $R = 15\text{ cm}$. Compute (a) each interior angle, (b) the total number of diagonals, (c) the perimeter, and (d) the area. *(Board pattern; method from Capote & Mandawe, pp. 79–80)*
>
> **Basis.** Regular $n$-gon ($n = 12$) with vertices on a circle of radius $R = 15\text{ cm}$; calculator in degree mode.
>
> **Step 1. Find the interior angle $\theta$ and number of diagonals $N$.**
> $$\theta = \frac{(n - 2)180^\circ}{n} = \frac{(12 - 2)180^\circ}{12} = 150^\circ$$
> $$N = \frac{n(n-3)}{2} = \frac{12(12-3)}{2} = 54\text{ diagonals}$$
>
> **Step 2. Find the side length $b$ and perimeter $P$.**
> $$b = 2R\sin\left(\frac{180^\circ}{n}\right) = 2(15\text{ cm})\sin 15^\circ = 7.7646\text{ cm}$$
> $$P = n b = 12(7.7646\text{ cm}) = 93.17\text{ cm}$$
>
> **Step 3. Find the area $A$.**
> $$A = \frac{1}{2} n R^2 \sin\left(\frac{360^\circ}{n}\right) = \frac{1}{2}(12)(15\text{ cm})^2 \sin 30^\circ = 6(225)(0.5)\text{ cm}^2 = 675\text{ cm}^2$$
>
> > [!success] Answer
> > Interior angle $= 150^\circ$, diagonals $N = 54$, perimeter $P = 93.17\text{ cm}$, and area $A = 675\text{ cm}^2$.

---

## 2. Circles and special plane curves

Circular mensuration combines arc-angle theorems with the distinction between a wedge (**sector**) and a chord-bounded cap (**segment**). On engineering exams, circular segments show up inside horizontal cylindrical pipes, storage tanks, and overlapping-circle sweeps.

![[4-02-sector-vs-segment.png|480]]
*Left: circular sector of radius $r$, central angle $\theta$ (rad), and arc length $s = r\theta$. Right: minor circular segment ($h < r$) showing water depth $h$, chord length $L$, and central distance $r - h$. (Basis: Capote & Mandawe, pp. 83–84)*

### 2.1 Circle angle theorems and power of a point

Angles formed by chords, secants, and tangents depend linearly on the intercepted arcs, while segment lengths obey the **power-of-a-point** product rules *(Capote & Mandawe, pp. 81–83)*:

| Configuration | Angle relation (degrees or arc measure) | Segment-length relation |
|---|---|---|
| Central angle $\theta$ | $\theta = \widehat{AB}$ | — |
| Inscribed angle $\beta$ | $\beta = \frac{1}{2}\widehat{AB} = \frac{1}{2}\theta$ | — |
| Two chords intersecting inside | $\theta = \frac{1}{2}(\widehat{AC} + \widehat{BD})$ | $ab = cd$ |
| Tangent and chord at contact point | $\theta = \frac{1}{2}\widehat{AB}$ | — |
| Two secants intersecting at $P$ outside | $\theta = \frac{1}{2}(\widehat{AB} - \widehat{CD})$ | $(PC)(PB) = (PD)(PA)$ |
| Tangent $PA$ and secant $PBC$ outside | $\theta = \frac{1}{2}(\widehat{AB} - \widehat{AC})$ | $(PA)^2 = (PC)(PB)$ |
| Two tangents intersecting outside | $\theta = \frac{1}{2}(\widehat{ABC} - \widehat{ADC})$ | Equal tangent lengths from $P$ |

### 2.2 Circular sectors and segments

> [!info] Circular Sector and Circular Segment
> **Circular sector:** The region bounded by two radii of length $r$ and the intercepted arc of length $s = r\theta$ (with $\theta$ in radians):
> Formula: $A_{\text{sector}} = \frac{1}{2}r^2\theta = \frac{1}{2}rs$ | Units: $\text{length}^2$
> **Circular segment:** The region bounded by a chord of length $L$ and the subtended arc of height (sagitta) $h$. Subtracting or adding the central triangle gives:
> Formula: $A_{\text{segment}} = \frac{1}{2}r^2(\theta - \sin\theta)$ (for any $\theta \in [0, 2\pi]$ in radians) | Units: $\text{length}^2$
> *(Capote & Mandawe, pp. 83–84)*

Watch how $\frac{1}{2}r^2(\theta - \sin\theta)$ behaves across the semicircle boundary:
- When the segment is **minor** ($h < r$, so $\theta < \pi$), $\sin\theta > 0$ and the triangle lies inside the sector, so you subtract $\frac{1}{2}r^2\sin\theta$.
- When the segment is **major** ($h > r$, so $\theta > \pi$), $\sin\theta < 0$ (or equivalently, writing the complementary acute/obtuse angle $\beta = 2\pi - \theta$, $\sin\theta = -\sin\beta$), so $\frac{1}{2}r^2(\theta - \sin\theta) = \frac{1}{2}r^2(\theta + \sin\beta)$ automatically adds the central triangle *(Capote & Mandawe, p. 84)*.
- In terms of arc length $s_{\text{arc}} = r\theta$, chord $L = 2\sqrt{r^2 - (r-h)^2}$, and height $h$, the exact identity is $A = \frac{1}{2}[r s_{\text{arc}} - L(r - h)]$ for *all* $0 \le h \le 2r$ (because $r - h$ turns negative when $h > r$ and flips the sign automatically)[^segment-sign].

> [!tip] Quick fact
> For a horizontal pipe of radius $r$ filled to depth $h > r$, the fastest error-free move is to compute the **dry minor segment** at the top with height $h_{\text{dry}} = 2r - h$, then subtract from $\pi r^2$: $A_{\text{wet}} = \pi r^2 - A_{\text{dry}}$.

> [!example] Worked Example 4. Partially Filled Horizontal Pipe (Minor and Major Segments)
> A horizontal cylindrical pipe has an inside diameter of $30\text{ cm}$ ($r = 15\text{ cm}$). Calculate the cross-sectional flow area when the water depth is (a) $h_1 = 10\text{ cm}$ and (b) $h_2 = 22\text{ cm}$. *(Board pattern; method from Capote & Mandawe, p. 84)*
>
> **Basis.** Circular cross-section of radius $r = 15\text{ cm}$; angles computed in radians.
>
> **Part (a): $h_1 = 10\text{ cm} < r$ (minor segment).**
> **Step 1. Find the central angle $\theta_1$ in radians.**
> $$\theta_1 = 2\arccos\left(\frac{r - h_1}{r}\right) = 2\arccos\left(\frac{15\text{ cm} - 10\text{ cm}}{15\text{ cm}}\right) = 2\arccos\left(\frac{1}{3}\right) = 2.4619\text{ rad}\ (141.06^\circ)$$
> **Step 2. Compute the wetted area $A_1$.**
> $$A_1 = \frac{1}{2}r^2(\theta_1 - \sin\theta_1) = \frac{1}{2}(15\text{ cm})^2(2.4619 - \sin 2.4619) = 112.5(2.4619 - 0.6285)\text{ cm}^2 = 206.26\text{ cm}^2$$
>
> **Part (b): $h_2 = 22\text{ cm} > r$ (major segment via complementary dry segment).**
> **Step 1. Find the dry height $h_{\text{dry}}$ and dry central angle $\theta_{\text{dry}}$.**
> $$h_{\text{dry}} = 2r - h_2 = 30\text{ cm} - 22\text{ cm} = 8\text{ cm}$$
> $$\theta_{\text{dry}} = 2\arccos\left(\frac{15\text{ cm} - 8\text{ cm}}{15\text{ cm}}\right) = 2\arccos\left(\frac{7}{15}\right) = 2.1705\text{ rad}\ (124.36^\circ)$$
> **Step 2. Subtract the dry segment from the full pipe area.**
> $$A_{\text{dry}} = \frac{1}{2}(15\text{ cm})^2(2.1705 - \sin 2.1705) = 112.5(2.1705 - 0.8255)\text{ cm}^2 = 151.32\text{ cm}^2$$
> $$A_2 = \pi(15\text{ cm})^2 - 151.32\text{ cm}^2 = 706.86\text{ cm}^2 - 151.32\text{ cm}^2 = 555.54\text{ cm}^2$$
>
> > [!success] Answer
> > (a) $A_1 = 206.26\text{ cm}^2$ at $10\text{ cm}$ depth; (b) $A_2 = 555.54\text{ cm}^2$ at $22\text{ cm}$ depth.

> [!example] Worked Example 5. Grazing Goat Problem (Composite Circular Sectors)
> A goat is tethered by a $12\text{ m}$ rope to one corner of an equilateral triangular platform whose sides are each $8\text{ m}$ long on an open lawn. What is the maximum grazing area available to the goat? *(Board pattern; sector formula from Capote & Mandawe, p. 83)*
>
> **Basis.** The goat cannot enter the triangular platform; the $12\text{ m}$ rope sweeps the exterior angle around the tethered vertex, and the $12 - 8 = 4\text{ m}$ excess wraps around the two remaining corners.
>
> **Step 1. Compute the primary sweep around the tethered $60^\circ$ corner.**
> $$\theta_1 = 360^\circ - 60^\circ = 300^\circ = \frac{5\pi}{3}\text{ rad}$$
> $$A_1 = \frac{1}{2}L^2\theta_1 = \frac{1}{2}(12\text{ m})^2\left(\frac{5\pi}{3}\right) = 120\pi\text{ m}^2 = 376.99\text{ m}^2$$
>
> **Step 2. Compute the two wrap-around sectors past the adjacent corners.**
> Each adjacent exterior angle (from the extended side to the next side) is $180^\circ - 60^\circ = 120^\circ = \frac{2\pi}{3}\text{ rad}$, with remaining rope radius $r_{\text{ex}} = 12\text{ m} - 8\text{ m} = 4\text{ m}$. Because $4\text{ m} < 8\text{ m}$, the two wrap sectors do not overlap.
> $$A_{\text{wrap}} = 2 \times \frac{1}{2}r_{\text{ex}}^2\left(\frac{2\pi}{3}\right) = (4\text{ m})^2\left(\frac{2\pi}{3}\right) = \frac{32\pi}{3}\text{ m}^2 = 33.51\text{ m}^2$$
>
> **Step 3. Sum the sectors.**
> $$A_{\text{total}} = 120\pi + \frac{32\pi}{3} = \frac{392\pi}{3}\text{ m}^2 = 410.50\text{ m}^2$$
>
> > [!success] Answer
> > $A_{\text{total}} = \frac{392\pi}{3}\text{ m}^2 \approx 410.50\text{ m}^2$.

### 2.3 Ellipses, parabolic segments and special curves

For an **ellipse** with semi-major axis $a$ and semi-minor axis $b$, the exact area is $A = \pi a b$ *(Capote & Mandawe, p. 84)*. Its perimeter has no elementary closed form (it requires a complete elliptic integral of the second kind); Capote & Mandawe (p. 85) give the common engineering approximation $P \approx 2\pi\sqrt{\frac{a^2+b^2}{2}}$[^ellipse-perim].

For a **parabolic segment** of chord base $b$ and altitude (sagitta) $a$, the area is exactly two-thirds of the enclosing rectangle, $A = \frac{2}{3}ab$, and the exact perimeter (arc plus base) is *(Capote & Mandawe, p. 85)*:

$$\text{Perimeter} = \frac{c}{2} + \frac{b^2}{8a}\ln\left(\frac{4a+c}{b}\right) + b, \qquad c = \sqrt{b^2 + 16a^2}$$

Standard polar and parametric plane curves tested for area and arc length are summarized below *(Capote & Mandawe, pp. 85–89)*:

| Curve | Equation | Area | Arc length / note |
|---|---|---|---|
| Lemniscate | $r^2 = a^2\cos 2\theta$ or $(x^2+y^2)^2 = a^2(x^2-y^2)$ | One loop: $a^2$ (both: $2a^2$) | Tangents at origin make $45^\circ$ with $x$-axis |
| Cardioid | $r = a(1+\cos\theta)$ | $\frac{3}{2}\pi a^2$ | $P = 8a$ |
| Cycloid (one arch) | $x = a(\theta-\sin\theta)$, $y = a(1-\cos\theta)$ | $3\pi a^2$ | $P = 8a$ |
| Astroid (4-cusp hypocycloid) | $x^{2/3}+y^{2/3}=a^{2/3}$ ($x=a\cos^3\theta, y=a\sin^3\theta$) | $\frac{3}{8}\pi a^2$ | Total $P = 6a$ |
| Folium of Descartes | $x^3+y^3=3axy$ | Loop: $\frac{3}{2}a^2$ | Asymptote: $x+y+a=0$ |
| Rose curves | $r = a\cos n\theta$ or $r = a\sin n\theta$ | One petal: $\frac{\pi a^2}{4n}$ | $n$ petals if $n$ odd ($n=3 \Rightarrow \frac{1}{12}\pi a^2$); $2n$ petals if $n$ even ($n=2 \Rightarrow \frac{1}{8}\pi a^2$) |

---

## 3. Polyhedra and solids of revolution

Three-dimensional mensuration classifies solids into **flat-faced polyhedra**, **extruded/tapered solids** (prisms, cylinders, pyramids, cones, frustums, and prismatoids), **spherical sections**, and **solids of revolution**. Nearly every tapered or quadratic-cross-section volume formula in Chapter 4 is a special case of the prismatoidal rule.

![[4-03-frustum-prismatoid-torus.png|480]]
*Left: general prismatoid / frustum showing upper base $A_1$, mid-section $A_m$ at $h/2$, lower base $A_2$, and slant height $L$. Right: torus generated by revolving a circle of radius $r$ at centroid distance $R$ about an axis, with inner radius $a = R - r$ and outer radius $b = R + r$. (Basis: Capote & Mandawe, pp. 93–95, 99)*

### 3.1 Polyhedra and the five Platonic solids

> [!info] Polyhedron and Platonic Solids
> A **polyhedron** is a three-dimensional solid bounded entirely by flat polygonal faces; it is **convex** if every plane section is a convex polygon. Every simple convex polyhedron satisfies **Euler's formula**: $V - E + F = 2$, where $V$ is vertices, $E$ is edges, and $F$ is faces.
> A **regular polyhedron (Platonic solid)** has congruent regular polygonal faces and identical vertex arrangements. Exactly five exist in Euclidean 3-space: **tetrahedron** (4 triangles), **hexahedron / cube** (6 squares), **octahedron** (8 triangles), **dodecahedron** (12 regular pentagons), and **icosahedron** (20 triangles). *(Capote & Mandawe, pp. 90, 102–104)*

For a rectangular parallelepiped (box) with edges $a, b, c$, the volume is $V = abc$, total surface area is $A_s = 2(ab+bc+ac)$, and space diagonal is $d = \sqrt{a^2+b^2+c^2}$ *(Capote & Mandawe, p. 90)*. For the five Platonic solids of edge length $a$, all metric properties are fixed multiples of $a$, $a^2$, and $a^3$ *(Capote & Mandawe, pp. 90, 102–104)*:

| Platonic solid | Face shape | $F$ | $V$ | $E$ | Total surface area $A_s$ | Volume $V_{\text{vol}}$ | Inscribed sphere radius $r_{\text{in}}$ |
|---|---|---|---|---|---|---|---|
| Tetrahedron | Equilateral triangle | 4 | 4 | 6 | $\sqrt{3}\,a^2 \approx 1.732\,a^2$ | $\frac{\sqrt{2}}{12}a^3 \approx 0.1179\,a^3$ | $\frac{\sqrt{6}}{12}a \approx 0.204\,a$ |
| Hexahedron (Cube) | Square | 6 | 8 | 12 | $6a^2$ | $a^3$ | $\frac{1}{2}a = 0.500\,a$ |
| Octahedron | Equilateral triangle | 8 | 6 | 12 | $2\sqrt{3}\,a^2 \approx 3.464\,a^2$ | $\frac{\sqrt{2}}{3}a^3 \approx 0.4714\,a^3$ | $\frac{1}{\sqrt{6}}a \approx 0.408\,a$ |
| Dodecahedron | Regular pentagon | 12 | 20 | 30 | $3\sqrt{25+10\sqrt{5}}\,a^2 \approx 20.65\,a^2$ | $\frac{15+7\sqrt{5}}{4}a^3 \approx 7.66\,a^3$ | $1.11\,a$ |
| Icosahedron | Equilateral triangle | 20 | 12 | 30 | $5\sqrt{3}\,a^2 \approx 8.66\,a^2$ | $\frac{5(3+\sqrt{5})}{12}a^3 \approx 2.18\,a^3$ | $0.76\,a$ |

*(Note: for a cube, space diagonal $d = \sqrt{3}\,a$ and doubling the edge quadruples surface area and multiplies volume by $8$.)*

### 3.2 Prisms, cylinders, pyramids and cones

For any **prism** (right or oblique) with base area $A_b$, perpendicular altitude $h$, right cross-section area $A_\perp$, right cross-section perimeter $P_k$, and lateral edge (slant) length $L$, the volume and lateral area are *(Capote & Mandawe, p. 91)*:

$$V = A_b h = A_\perp L, \qquad A_L = P_k L$$

For a **right prism** or **right circular cylinder**, $L = h$ and $A_\perp = A_b$, so $V = A_b h$ and $A_L = P h$ (for a cylinder, $V = \pi r^2 h$ and $A_L = 2\pi r h$). A **cylindroid** is a cylinder with an elliptical cross-section.

When a prism is cut by an inclined plane (a **truncated prism**) whose lateral edges perpendicular to the right section $A_\perp$ have lengths $h_1, h_2, \dots$, the volume equals the right cross-section area times the average edge length *(Capote & Mandawe, p. 92)*:

For a **truncated triangular prism**, $V = \frac{A_\perp}{3}(h_1 + h_2 + h_3)$ (where $A_\perp = A_b$ if the base is a right section). For a **truncated right rectangular prism**, $V = \frac{A_b}{4}(h_1 + h_2 + h_3 + h_4)$, where opposite edges satisfy $h_1 + h_3 = h_2 + h_4$.

For any **pyramid** or **cone** tapering to a point at perpendicular height $h$, the volume is always one-third of the enclosing prism or cylinder *(Capote & Mandawe, pp. 93–94)*:

$$V = \frac{1}{3}A_b h$$

For a **regular pyramid** with base perimeter $P$ and slant height $L$, the lateral area is $A_L = \frac{1}{2}PL$. For a **right circular cone** of radius $r$, height $h$, and slant height $L = \sqrt{r^2 + h^2}$, the lateral area is $A_L = \frac{1}{2}(2\pi r)L = \pi r L$ *(Capote & Mandawe, p. 94)*.

> [!tip] Quick fact
> When a thin circular sector of radius $R_s$ and central angle $\theta$ is rolled into a right circular cone, the sector radius becomes the cone's **slant height** ($L = R_s$), not its vertical height, and the sector arc length becomes the cone's base circumference ($2\pi r = R_s \theta$).

> [!example] Worked Example 6. Cone Rolled from a Circular Sector
> A thin sheet of metal in the shape of a circular sector $60\text{ cm}$ in diameter ($R_s = 30\text{ cm}$) with a central angle of $216^\circ$ is rolled to form a right circular cone. Find (a) the base radius, (b) the vertical altitude, (c) the lateral surface area, and (d) the volume of the cone. *(Board pattern; cone relations from Capote & Mandawe, pp. 83, 94)*
>
> **Basis.** Rolling preserves arc length and surface area; sector radius $R_s = 30\text{ cm}$ becomes the slant height $L$ of the cone.
>
> **Step 1. Equate the sector arc length to the cone base circumference to find $r$.**
> $$s_{\text{arc}} = R_s \theta = (30\text{ cm})\left(216^\circ \times \frac{\pi}{180^\circ}\right) = 36\pi\text{ cm}$$
> $$2\pi r = 36\pi\text{ cm} \implies r = 18.00\text{ cm}$$
>
> **Step 2. Find the vertical height $h$ from $L^2 = r^2 + h^2$.**
> $$h = \sqrt{L^2 - r^2} = \sqrt{(30\text{ cm})^2 - (18\text{ cm})^2} = \sqrt{900 - 324}\text{ cm} = 24.00\text{ cm}$$
>
> **Step 3. Compute the lateral surface area $A_L$ and volume $V$.**
> $$A_L = \pi r L = \pi (18\text{ cm})(30\text{ cm}) = 540\pi\text{ cm}^2 = 1696.46\text{ cm}^2$$
> $$V = \frac{1}{3}\pi r^2 h = \frac{1}{3}\pi (18\text{ cm})^2 (24\text{ cm}) = 2592\pi\text{ cm}^3 = 8143.01\text{ cm}^3$$
>
> > [!success] Answer
> > $r = 18.00\text{ cm}$, $h = 24.00\text{ cm}$, $A_L = 1696.46\text{ cm}^2$, and $V = 8143.01\text{ cm}^3$.

### 3.3 Frustums, prismatoids and similar solids

> [!info] Prismatoid and Frustum
> **Prismatoid:** Any polyhedron (or generalized solid with quadratic cross-sectional area) whose vertices all lie in two parallel planes separated by altitude $h$, with upper base area $A_1$, lower base area $A_2$, and mid-section area $A_m$ at $h/2$:
> Formula: $V = \frac{h}{6}\left(A_1 + A_2 + 4A_m\right)$ | Units: $\text{length}^3$
> **Frustum:** The portion of a pyramid or cone lying between the base and a plane parallel to the base. Its lateral faces are trapezoids (for a pyramid) or a conical strip (for a cone), and its volume simplifies to:
> Formula: $V = \frac{h}{3}\left(A_1 + A_2 + \sqrt{A_1 A_2}\right)$ | Units: $\text{length}^3$
> *(Capote & Mandawe, pp. 93–95)*

For the lateral surface area of a frustum of slant height $L$, use $A_L = \frac{P_1 + P_2}{2}L$ for a regular pyramid frustum and $A_L = \frac{C_1 + C_2}{2}L = \pi(r_1 + r_2)L$ with $L = \sqrt{h^2 + (r_2 - r_1)^2}$ for a right circular cone frustum[^frustum-typo].

> [!tip] Quick fact
> The prismatoidal formula $V = \frac{h}{6}(A_1 + A_2 + 4A_m)$ is exact for prisms, cylinders, pyramids, cones, frustums, spheres, spherical segments, paraboloids, and hyperboloids. Note carefully that $A_m$ is the area of the **mid-section** (using the average linear dimensions, *not* the average of $A_1$ and $A_2$).

> [!example] Worked Example 7. Frustum Volume by Both the Frustum and Prismatoidal Formulas
> A frustum of a regular square pyramid has an upper base edge $b_1 = 6\text{ cm}$, lower base edge $b_2 = 12\text{ cm}$, and perpendicular altitude $h = 8\text{ cm}$. Compute its volume using both the frustum formula and the prismatoidal formula, and find its lateral surface area. *(Board pattern; method from Capote & Mandawe, pp. 93, 95)*
>
> **Basis.** Parallel square bases of areas $A_1 = b_1^2$ and $A_2 = b_2^2$; mid-section side equals the arithmetic mean $b_m = (b_1 + b_2)/2$.
>
> **Step 1. Compute base areas and mid-section area.**
> $$A_1 = (6\text{ cm})^2 = 36\text{ cm}^2, \qquad A_2 = (12\text{ cm})^2 = 144\text{ cm}^2$$
> $$b_m = \frac{6\text{ cm} + 12\text{ cm}}{2} = 9\text{ cm} \implies A_m = (9\text{ cm})^2 = 81\text{ cm}^2$$
>
> **Step 2. Compute volume by the frustum formula and verify by the prismatoidal formula.**
> $$V_{\text{frustum}} = \frac{h}{3}\left(A_1 + A_2 + \sqrt{A_1 A_2}\right) = \frac{8\text{ cm}}{3}\left(36 + 144 + \sqrt{36 \times 144}\right)\text{ cm}^2 = \frac{8}{3}(252)\text{ cm}^3 = 672\text{ cm}^3$$
> $$V_{\text{prismatoid}} = \frac{h}{6}\left(A_1 + A_2 + 4A_m\right) = \frac{8\text{ cm}}{6}\left(36 + 144 + 4(81)\right)\text{ cm}^2 = \frac{8}{6}(504)\text{ cm}^3 = 672\text{ cm}^3$$
>
> **Step 3. Find the slant height $L$ and lateral area $A_L$.**
> The horizontal offset between base half-edges is $(b_2 - b_1)/2 = (12 - 6)/2 = 3\text{ cm}$.
> $$L = \sqrt{h^2 + \left(\frac{b_2 - b_1}{2}\right)^2} = \sqrt{8^2 + 3^2}\text{ cm} = \sqrt{73}\text{ cm} = 8.544\text{ cm}$$
> $$A_L = \frac{P_1 + P_2}{2}L = \frac{4(6\text{ cm}) + 4(12\text{ cm})}{2}(8.544\text{ cm}) = 36(8.544)\text{ cm}^2 = 307.58\text{ cm}^2$$
>
> > [!success] Answer
> > $V = 672\text{ cm}^3$ by both methods; $A_L = 307.58\text{ cm}^2$.

For **similar solids** (including a pyramid or cone cut parallel to its base, or two spheres), every area scales as the **square** of the linear ratio and every volume scales as the **cube** of the linear ratio *(Capote & Mandawe, p. 95)*:

$$\frac{A_2}{A_1} = \left(\frac{h_2}{h_1}\right)^2, \qquad \frac{V_2}{V_1} = \left(\frac{h_2}{h_1}\right)^3$$

> [!example] Worked Example 8. Scaling of Similar Solids
> (a) The volumes of two spheres are in the ratio $64:343$ and the sum of their radii is $22\text{ cm}$. Find the radii of both spheres.
> (b) A right circular conical tank of total height $H = 12\text{ m}$ stands vertex-down. To what depth $h_w$ is it filled when it holds one-third of its full volume? *(Board patterns; scaling laws from Capote & Mandawe, p. 95)*
>
> **Basis.** Similar 3D solids satisfy $V_1/V_2 = (L_1/L_2)^3$.
>
> **Part (a): Two spheres.**
> $$\frac{r_1}{r_2} = \left(\frac{V_1}{V_2}\right)^{1/3} = \left(\frac{64}{343}\right)^{1/3} = \frac{4}{7}$$
> With $r_1 + r_2 = 22\text{ cm}$, set $r_1 = 4k$ and $r_2 = 7k$:
> $$11k = 22\text{ cm} \implies k = 2\text{ cm} \implies r_1 = 8\text{ cm},\ r_2 = 14\text{ cm}$$
>
> **Part (b): Partially filled vertex-down cone.**
> The wet cone is similar to the full cone, so $\frac{V_w}{V_{\text{full}}} = \left(\frac{h_w}{H}\right)^3 = \frac{1}{3}$:
> $$h_w = H \left(\frac{1}{3}\right)^{1/3} = (12\text{ m})(0.69336) = 8.320\text{ m}$$
>
> > [!success] Answer
> > (a) $r_1 = 8\text{ cm}$ and $r_2 = 14\text{ cm}$; (b) $h_w = 8.320\text{ m}$.

### 3.4 Spheres and spherical sections

A **sphere** of radius $r$ has surface area $A_s = 4\pi r^2$ and volume $V = \frac{4}{3}\pi r^3$ *(Capote & Mandawe, p. 96)*. Slicing or wedging a sphere produces four standard board regions:

> [!info] Spherical Zone, Spherical Segment, and Spherical Sector (Cone)
> **Spherical zone:** The curved **surface** of a sphere bounded by one or two parallel planes separated by altitude $h$. Its curved lateral area depends only on the zone height $h$: $A_s = 2\pi r h$.
> **Spherical segment:** The **solid** bounded by a spherical zone and the circular plane base(s) of radii $a$ and $b$:
> - One base (spherical cap of height $h$): $V = \frac{\pi h^2}{3}(3r - h)$
> - Two bases (radii $a, b$, height $h$): $V = \frac{\pi h}{6}\left[3(a^2 + b^2) + h^2\right]$
> **Spherical sector (spherical cone):** The solid bounded by a one-base spherical zone of area $Z = 2\pi r h$ and a conical surface whose apex is the center of the sphere: $V = \frac{1}{3} Z r = \frac{2}{3}\pi r^2 h$.
> *(Capote & Mandawe, pp. 96–97)*

Watch out for the total surface area of a two-base spherical zone: adding the two circular flat bases of radii $a$ and $b$ to the curved zone $2\pi r h$ gives $A_t = 2\pi r h + \pi a^2 + \pi b^2 = \pi(2rh + a^2 + b^2)$ (or $\frac{\pi}{4}(8rh + d_1^2 + d_2^2)$ in terms of base diameters)[^zone-area].

Other spherical fractions use the dihedral angle $\theta$ (in degrees) or the **spherical excess** $E$ *(Capote & Mandawe, pp. 98–99)*:

- **Spherical lune** (surface between two great semicircles at angle $\theta^\circ$): $A_s = \frac{\pi r^2 \theta}{90}$
- **Spherical wedge** (solid bounded by a lune and two great semicircular planes): $V = \frac{\pi r^3 \theta}{270}$
- **Spherical pyramid / spherical polygon** ($n$ sides, spherical excess $E^\circ = \sum \text{angles} - 180^\circ(n-2)$):
  $$A_s = \frac{\pi r^2 E}{180}, \qquad V = \frac{\pi r^3 E}{540}$$
- **Spherical triangle** (angles $A, B, C$ in radians): $A_s = (A + B + C - \pi)r^2$

### 3.5 Torus, Pappus-Guldinus and quadric solids

> [!info] Torus and the Theorems of Pappus-Guldinus
> **Torus:** A doughnut-shaped solid generated by revolving a circle of radius $r$ around a coplanar axis at distance $R > r$ from its center. Equivalently, if $a = R - r$ is the inner radius and $b = R + r$ is the outer radius, $R = (a+b)/2$ and $r = (b-a)/2$.
> **First Theorem of Pappus-Guldinus (Surface Area):** The surface area generated by revolving a plane curve of length $L$ about a non-intersecting coplanar axis equals $L$ times the circumference traced by the curve's centroid ($\bar{r}$):
> Formula: $A_s = 2\pi \bar{r} L$ | Units: $\text{length}^2$
> **Second Theorem of Pappus-Guldinus (Volume):** The volume generated by revolving a plane area $A$ about a non-intersecting coplanar axis equals $A$ times the circumference traced by the area's centroid ($\bar{r}$):
> Formula: $V = 2\pi \bar{r} A$ | Units: $\text{length}^3$
> *(Torus formulas: Capote & Mandawe, p. 99; Pappus-Guldinus linkage standard)*

Applying Pappus-Guldinus directly to a circle of radius $r$ (circumference $L = 2\pi r$, area $A = \pi r^2$, centroid distance $\bar{r} = R$) immediately reproduces both torus formulas given in Capote & Mandawe (p. 99):

$$A_s = 2\pi R (2\pi r) = 4\pi^2 R r = \pi^2(b^2 - a^2), \qquad V = 2\pi R (\pi r^2) = 2\pi^2 R r^2 = \frac{\pi^2}{4}(a + b)(b - a)^2$$

> [!example] Worked Example 9. Torus Surface Area and Volume
> A torus has a mean diameter of $20\text{ cm}$ ($R = 10\text{ cm}$) and a circular cross-section diameter of $6\text{ cm}$ ($r = 3\text{ cm}$). Compute (a) its surface area and (b) its volume, and verify both using the inner/outer radius forms. *(Board pattern; Capote & Mandawe, p. 99)*
>
> **Basis.** Generating circle radius $r = 3\text{ cm}$ revolved at centroid radius $R = 10\text{ cm}$; inner radius $a = R - r = 7\text{ cm}$, outer radius $b = R + r = 13\text{ cm}$.
>
> **Step 1. Compute surface area $A_s$ via $4\pi^2 R r$ (Pappus-Guldinus First Theorem).**
> $$A_s = 4\pi^2 R r = 4\pi^2 (10\text{ cm})(3\text{ cm}) = 120\pi^2\text{ cm}^2 = 1184.35\text{ cm}^2$$
> Check via inner/outer radii:
> $$A_s = \pi^2(b^2 - a^2) = \pi^2(13^2 - 7^2)\text{ cm}^2 = 120\pi^2\text{ cm}^2 = 1184.35\text{ cm}^2$$
>
> **Step 2. Compute volume $V$ via $2\pi^2 R r^2$ (Pappus-Guldinus Second Theorem).**
> $$V = 2\pi^2 R r^2 = 2\pi^2 (10\text{ cm})(3\text{ cm})^2 = 180\pi^2\text{ cm}^3 = 1776.53\text{ cm}^3$$
> Check via inner/outer radii:
> $$V = \frac{\pi^2}{4}(a + b)(b - a)^2 = \frac{\pi^2}{4}(7 + 13)(13 - 7)^2\text{ cm}^3 = \frac{\pi^2}{4}(20)(36)\text{ cm}^3 = 180\pi^2\text{ cm}^3 = 1776.53\text{ cm}^3$$
>
> > [!success] Answer
> > Surface area $A_s = 120\pi^2 \approx 1184.35\text{ cm}^2$; volume $V = 180\pi^2 \approx 1776.53\text{ cm}^3$.

Remaining quadric and curved solids in Chapter 4 *(Capote & Mandawe, pp. 100–102)*:

| Solid | Volume | Surface area / notes |
|---|---|---|
| Ellipsoid (semi-axes $a, b, c$) | $V = \frac{4}{3}\pi a b c$ | Reduces to sphere when $a = b = c = r$ |
| Prolate spheroid (ellipse revolved about major axis $a$) | $V = \frac{4}{3}\pi a b^2$ | $A_s = 2\pi b L$, $L = b + \frac{a^2}{\sqrt{a^2-b^2}}\sin^{-1}\!\left(\frac{\sqrt{a^2-b^2}}{a}\right)$ |
| Oblate spheroid (ellipse revolved about minor axis $b$) | $V = \frac{4}{3}\pi a^2 b$ | $A_s = 2\pi a L$, $L = a + \frac{b^2}{2\sqrt{a^2-b^2}}\ln\!\left(\frac{a+\sqrt{a^2-b^2}}{a-\sqrt{a^2-b^2}}\right)$ |
| Paraboloid of revolution (one base: radius $r$, height $h$) | $V = \frac{1}{2}\pi r^2 h$ | $A_s = \frac{4\pi r}{3h^2}\left[\left(\frac{r^2}{4}+h^2\right)^{3/2} - \frac{r^3}{8}\right]$ |
| Paraboloid frustum (two bases: radii $R, r$, height $h$) | $V = \frac{\pi h}{2}(R^2 + r^2)$ | Average of end circular areas times $h$ |
| Hyperboloid bowl (base radius $R$, mid-radius $r$ at $h/2$) | $V = \frac{\pi h}{6}(R^2 + 4r^2)$ | Follows from prismatoidal rule with $A_1 = \pi R^2$, $A_m = \pi r^2$, $A_2 = 0$ |
| Right circular conoid (circular base $r$, straight top edge $2r$, height $h$) | $V = \frac{1}{2}\pi r^2 h$ | Equal to half the enclosing cylinder |

---

## 4. Self-checks

> [!question]- 1. Two sides of a triangle measure $7\text{ cm}$ and $10\text{ cm}$. What is the strict range of the third side $c$, and what is the maximum possible area of the triangle?
> > [!success]- Answer
> > By the triangle inequality, $10 - 7 < c < 10 + 7$, so $3\text{ cm} < c < 17\text{ cm}$ (strictly between $3$ and $17$; endpoints give degenerate collinear segments). From $A_T = \frac{1}{2}(7)(10)\sin\theta$, the area is maximized when $\sin\theta = 1$ ($\theta = 90^\circ$); this gives $A_{\max} = 35\text{ cm}^2$.

> [!question]- 2. A quadrilateral has sides $6\text{ m}$, $8\text{ m}$, $12\text{ m}$, and $10\text{ m}$ in order. Can a circle be inscribed inside it? If it is also cyclic, what is the radius of that inscribed circle?
> > [!success]- Answer
> > Check opposite side sums: $6 + 12 = 18\text{ m}$ and $8 + 10 = 18\text{ m}$. Because the sums are equal, a tangential circle can be inscribed, with $s = 18\text{ m}$. If it is also cyclic (bicentric), $A = \sqrt{6 \times 8 \times 12 \times 10} = \sqrt{5760} = 75.89\text{ m}^2$, so $r = A / s = 75.89 / 18 = 4.22\text{ m}$.

> [!question]- 3. Each interior angle of a regular polygon is $156^\circ$. How many sides and how many diagonals does it have?
> > [!success]- Answer
> > The fastest route uses the exterior angle: $\beta = 180^\circ - 156^\circ = 24^\circ$, so $n = 360^\circ / 24^\circ = 15$ sides (pentadecagon). Number of diagonals $N = \frac{15(15-3)}{2} = 90$.

> [!question]- 4. If the radius of a right circular cone increases by $20\%$ while its vertical height decreases by $10\%$, by what percentage does its volume change?
> > [!success]- Answer
> > $V = \frac{1}{3}\pi r^2 h$, so $V_{\text{new}}/V_{\text{old}} = (1.20)^2(0.90) = 1.44 \times 0.90 = 1.296$, a **29.6% increase**. (Increasing only the radius by $20\%$ would increase $V$ by $44\%$.)

> [!question]- 5. A truncated triangular prism has a right cross-section of area $24\text{ cm}^2$ and parallel lateral edges of lengths $10\text{ cm}$, $12\text{ cm}$, and $14\text{ cm}$. What is its volume? What if the given $24\text{ cm}^2$ were an oblique base area instead?
> > [!success]- Answer
> > Because $24\text{ cm}^2$ is the right cross-section $A_\perp$, $V = A_\perp \frac{h_1 + h_2 + h_3}{3} = 24\left(\frac{10 + 12 + 14}{3}\right) = 24(12) = 288\text{ cm}^3$. If $24\text{ cm}^2$ were an oblique base area, you could not multiply directly without knowing the tilt angle to convert $A_b$ into $A_\perp$ (or edge lengths into perpendicular heights from the base).

> [!question]- 6. For a sphere of radius $R = 10\text{ cm}$ sliced at height $h = 4\text{ cm}$ from the top, compare the volume of the one-base spherical segment (cap) against the spherical sector (cone) subtending the same cap.
> > [!success]- Answer
> > Spherical segment (cap): $V_{\text{seg}} = \frac{\pi h^2}{3}(3R - h) = \frac{\pi(16)}{3}(30 - 4) = \frac{416\pi}{3} \approx 435.63\text{ cm}^3$. Spherical sector (cap plus internal cone to the sphere center): $V_{\text{sector}} = \frac{2}{3}\pi R^2 h = \frac{2}{3}\pi(100)(4) = \frac{800\pi}{3} \approx 837.76\text{ cm}^3$. The difference $\frac{384\pi}{3} = 128\pi\text{ cm}^3$ is the volume of the inner cone of radius $\sqrt{10^2 - 6^2} = 8\text{ cm}$ and height $6\text{ cm}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Triangle radii and cevians
- **Spot it:** Three sides $a, b, c$ are given; the problem asks for inradius $r$, circumradius $R$, altitude, median, or angle bisector.
- **3-Minute Steps:**
  1. Compute $s = (a+b+c)/2$ and $A_T = \sqrt{s(s-a)(s-b)(s-c)}$.
  2. Inradius $r = A_T / s$; circumradius $R = abc / (4A_T)$.
  3. If asking for a cevian to side $a$: altitude $2A_T/a$, median $\frac{1}{2}\sqrt{2b^2+2c^2-a^2}$, bisector $\frac{2}{b+c}\sqrt{bcs(s-a)}$.
- **Traps & conventions:** Do not confuse circumdiameter $d = 2R = abc/(2A_T)$ with radius $R$, and verify the triangle inequality before starting.
- **Sanity check:** Always $r < R$ (in fact $R \ge 2r$), and $h_a \le l_a \le m_a$.

### Pattern 2. Cyclic & Bicentric Quadrilaterals
- **Spot it:** Four consecutive sides $a, b, c, d$ given with "inscribed in a circle" (cyclic) and possibly "a circle is inscribed in the quadrilateral" (bicentric).
- **3-Minute Steps:**
  1. Verify $a + c = b + d$ if an incircle is involved; compute $s = (a+b+c+d)/2$.
  2. Area: $A = \sqrt{(s-a)(s-b)(s-c)(s-d)}$ (which simplifies to $\sqrt{abcd}$ when bicentric).
  3. Inradius $r = A/s$ (double for diameter); circumradius $R = \frac{\sqrt{(ab+cd)(ac+bd)(ad+bc)}}{4A}$; diagonals via $d_1 d_2 = ac + bd$.
- **Traps & conventions:** Never use $A = \sqrt{abcd}$ unless the figure is *both* cyclic and tangential ($a+c=b+d$). Watch radius vs. diameter in the final answer.
- **Sanity check:** Area must be strictly less than $\frac{1}{2}(a+c)(b+d)$ (the bounding rectangle of opposite-side averages).

### Pattern 3. Partially Filled Horizontal Pipes & Circular Segments
- **Spot it:** Pipe diameter $D$ (or circle area) and either water depth $h$ or chord distance $d_c$ from center; asks for wetted area or bigger/smaller segment.
- **3-Minute Steps:**
  1. Find $r = D/2$ (or $r = \sqrt{A/\pi}$). If $h > r$, solve the complementary minor dry segment with $h_{\text{dry}} = 2r - h$ and subtract from $\pi r^2$.
  2. For a minor segment of central distance $y = r - h$ (or given chord distance $d_c$ from center), find half-angle $\alpha = \arccos(y/r)$ in **radians**, so $\theta = 2\alpha$.
  3. Compute $A_{\text{seg}} = \frac{1}{2}r^2(\theta - \sin\theta)$.
- **Traps & conventions:** Calculator **must be in radian mode** for the leading $\theta$ term. Ignore the sign flip in Capote & Mandawe's $\pm L(r-h)$ rule by using the complementary dry segment whenever $h > r$.
- **Sanity check:** At $h = r$, area is $\frac{1}{2}\pi r^2$; for $h < r$, area is strictly less than $\frac{1}{2}\pi r^2$.

### Pattern 4. Grazing Goat / Composite Circular Sectors
- **Spot it:** Animal tethered to a corner of a polygonal building or platform of known sides with rope length $L$.
- **3-Minute Steps:**
  1. Compute the primary sweep outside the corner angle $\phi$: $\theta_1 = 360^\circ - \phi$, area $\frac{1}{2}L^2\theta_1$ ($\theta_1$ in radians).
  2. For each side adjacent to the corner that is shorter than $L$, find excess rope $r_{\text{ex}} = L - s_{\text{side}}$ and sweep angle $180^\circ - \phi_{\text{next}}$ (for a rectangle, $90^\circ$).
  3. Sum all non-overlapping sector areas; check if the two wrap-around arcs meet behind the building (only possible if $L$ exceeds half the perimeter).
- **Traps & conventions:** If the problem says "the goat can reach $1\text{ ft}$ farther than the rope," add $1\text{ ft}$ to $L$ before computing any sector.
- **Sanity check:** Total area must be strictly less than $\pi L^2$ (the unobstructed full circle).

### Pattern 5. Regular Polygons & Angle Sums
- **Spot it:** Number of sides $n$, interior angle, exterior angle, diagonals, or polygon inscribed in/circumscribing a circle of radius $r$.
- **3-Minute Steps:**
  1. When given an interior angle $\theta$, compute exterior angle $\beta = 180^\circ - \theta$ first, then $n = 360^\circ/\beta$.
  2. Diagonals $N = n(n-3)/2$.
  3. Pick the matching circle formula: inscribed ($A = \frac{1}{2}nr^2\sin(360^\circ/n)$, $P = 2nr\sin(180^\circ/n)$) vs. circumscribed ($A = nr^2\tan(180^\circ/n)$, $P = 2nr\tan(180^\circ/n)$).
- **Traps & conventions:** Mixing up inscribed ($\sin$) vs. circumscribed ($\tan$) polygons, or reporting perimeter in $\text{cm}^2$.
- **Sanity check:** As $n$ grows, inscribed area approaches $\pi r^2$ from below and circumscribed area approaches $\pi r^2$ from above.

### Pattern 6. Sector-Rolled Cones & Truncated Prisms
- **Spot it:** Circular sector rolled into a cone, OR prism/truncated prism with given right cross-section and edge lengths.
- **3-Minute Steps:**
  1. For sector-rolled cone: set $L = R_{\text{sector}}$, $r = R_{\text{sector}}\frac{\theta^\circ}{360^\circ}$, $h = \sqrt{L^2 - r^2}$, then $V = \frac{1}{3}\pi r^2 h$.
  2. For oblique or truncated prisms: check whether $A_\perp$ (right cross-section) or $A_b$ (base) is given; multiply $A_\perp$ by the mean edge length $\bar{h}$.
- **Traps & conventions:** Treating the sector radius as the cone height $h$ instead of slant height $L$, or reading cone lateral area $\pi r L$ as total area $\pi r^2 + \pi r L$ (check whether $L > r$; a cone with $L \le r$ is impossible).
- **Sanity check:** In any right cone, slant height $L$ must be strictly larger than both $r$ and $h$.

### Pattern 7. Frustums, prismatoids and similar solids
- **Spot it:** Two parallel bases ($A_1, A_2$, optionally $A_m$), OR percentage change in radius/height, OR sphere/cone volume-to-radius ratios.
- **3-Minute Steps:**
  1. Frustum: $V = \frac{h}{3}(A_1 + A_2 + \sqrt{A_1 A_2})$; general prismatoid: $V = \frac{h}{6}(A_1 + A_2 + 4A_m)$.
  2. Scaling: form the product of dimension scale factors (e.g., $V_{\text{new}}/V_{\text{old}} = (r_{\text{new}}/r_{\text{old}})^2 (h_{\text{new}}/h_{\text{old}})$ for cones/cylinders).
  3. Similar solids: $L_2/L_1 = (A_2/A_1)^{1/2} = (V_2/V_1)^{1/3}$.
- **Traps & conventions:** Never average $A_1$ and $A_2$ to get $A_m$; average the linear dimensions (side or radius) first, then square. Never use Mandawe's misprinted $\sqrt{A_1 A_1}$ under the radical.
- **Sanity check:** Frustum volume must lie between $h A_1$ and $h A_2$ and slightly below $h(A_1+A_2)/2$.

### Pattern 8. Torus & Pappus-Guldinus
- **Spot it:** Torus with mean diameter and tube diameter (or inner/outer radii), or any custom 2D profile revolved about an axis.
- **3-Minute Steps:**
  1. Convert diameters to radii: $R = D_{\text{mean}}/2$ and $r = d_{\text{tube}}/2$ (or $R = (a+b)/2$, $r = (b-a)/2$).
  2. Surface area: $A_s = 4\pi^2 R r$ ($= 2\pi R \cdot L$); Volume: $V = 2\pi^2 R r^2$ ($= 2\pi R \cdot A$).
- **Traps & conventions:** Watch diameter vs. radius inputs ($4\pi^2 R r = \pi^2 D d$, while $2\pi^2 R r^2 = \frac{1}{4}\pi^2 D d^2$) and missing the $\pi^2$ factor.
- **Sanity check:** Check units ($[L^2]$ for area, $[L^3]$ for volume) and verify $R > r$ so the torus does not self-intersect.

---

## Appendix A. Formula sheet

### Plane figures

*(Capote & Mandawe, pp. 68–89)*

| Figure / Property | Governing Formula | Symbols & Units |
|---|---|---|
| Triangle area (Heron / SAS / ASA) | $A_T = \sqrt{s(s-a)(s-b)(s-c)} = \frac{1}{2}ab\sin\theta = \frac{b^2\sin\alpha\sin\gamma}{2\sin\beta}$ | $s = \frac{a+b+c}{2}$ [$\text{L}$]; $A_T$ [$\text{L}^2$] |
| Triangle incircle, circumcircle, excircle | $r = \frac{A_T}{s}$, $\ R = \frac{abc}{4A_T}$, $\ d = \frac{ab}{h_c}$, $\ r_a = \frac{A_T}{s-a}$ | $r, R, r_a$ [$\text{L}$] |
| Triangle median, bisector, altitude | $m_a = \frac{1}{2}\sqrt{2b^2+2c^2-a^2}$, $\ l_a = \frac{2}{b+c}\sqrt{bcs(s-a)}$, $\ h_a = \frac{2A_T}{a}$ | $m_a, l_a, h_a$ [$\text{L}$] |
| Parallelogram, rhombus, trapezoid | $A_{\text{para}} = bh = ab\sin\theta$, $\ A_{\text{rhom}} = \frac{1}{2}d_1 d_2$, $\ A_{\text{trap}} = \frac{a+b}{2}h$ | $d_1, d_2$ diagonals [$\text{L}$] |
| General & cyclic quadrilateral | $A_q = \sqrt{(s-a)(s-b)(s-c)(s-d) - abcd\cos^2\theta}$; cyclic: $\cos\theta = 0$ | $\theta = \frac{A+C}{2}$; $s = \frac{a+b+c+d}{2}$ |
| Cyclic circumradius & Ptolemy | $R = \frac{\sqrt{(ab+cd)(ac+bd)(ad+bc)}}{4A}$, $\ d_1 d_2 = ac + bd$ | $d_1, d_2$ diagonals [$\text{L}$] |
| Bicentric quadrilateral | $A = rs = \sqrt{abcd}$ (requires $a+c=b+d$ and cyclic) | $r$ inradius [$\text{L}$] |
| Regular $n$-gon angles & diagonals | $S_i = (n-2)180^\circ$, $\ S_e = 360^\circ$, $\ N = \frac{n(n-3)}{2}$ | $n$ sides [dimensionless] |
| Regular $n$-gon area (side $b$ / $R$ / $r$) | $A = \frac{1}{4}nb^2\cot\frac{180^\circ}{n} = \frac{1}{2}nR^2\sin\frac{360^\circ}{n} = nr^2\tan\frac{180^\circ}{n}$ | $R$ circumradius, $r$ apothem [$\text{L}$] |
| Circle, sector, segment | $A_\circ = \pi r^2$, $\ A_{\text{sec}} = \frac{1}{2}r^2\theta$, $\ A_{\text{seg}} = \frac{1}{2}r^2(\theta - \sin\theta)$ | $\theta$ [$\text{rad}$]; $s_{\text{arc}} = r\theta$ [$\text{L}$] |
| Ellipse & parabolic segment | $A_{\text{ell}} = \pi ab$, $\ P_{\text{ell}} \approx 2\pi\sqrt{\frac{a^2+b^2}{2}}$; $\ A_{\text{par}} = \frac{2}{3}ab$ | $a, b$ semi-axes or height/base [$\text{L}$] |

### Solid figures

*(Capote & Mandawe, pp. 90–104)*

| Solid | Volume $V$ | Surface Area ($A_L$ lateral, $A_s$ total) |
|---|---|---|
| Cube / Box ($a, b, c$) | $a^3$ / $abc$ | $A_s = 6a^2$ / $2(ab+bc+ac)$; $d = \sqrt{a^2+b^2+c^2}$ |
| Prism / Cylinder | $V = A_b h = A_\perp L$ / $\pi r^2 h$ | $A_L = P_k L$ / $2\pi r h$ |
| Truncated prism (tri. / rect.) | $V = \frac{A_\perp}{3}\sum_{i=1}^3 h_i$ / $\frac{A_b}{4}\sum_{i=1}^4 h_i$ | Sum of trapezoidal lateral faces |
| Pyramid / Right circular cone | $V = \frac{1}{3}A_b h$ / $\frac{1}{3}\pi r^2 h$ | $A_L = \frac{1}{2}PL$ / $\pi r L$ ($L = \sqrt{r^2+h^2}$) |
| Frustum (pyramid / cone) | $V = \frac{h}{3}(A_1 + A_2 + \sqrt{A_1 A_2})$ | $A_L = \frac{P_1+P_2}{2}L$ / $\pi(r_1+r_2)L$ |
| Prismatoid | $V = \frac{h}{6}(A_1 + A_2 + 4A_m)$ | $A_m$ = area at $h/2$ |
| Sphere | $V = \frac{4}{3}\pi r^3 = \frac{\pi}{6}d^3$ | $A_s = 4\pi r^2 = \pi d^2$ |
| Spherical zone & segment | 1-base: $\frac{\pi h^2}{3}(3r-h)$; 2-base: $\frac{\pi h}{6}[3(a^2+b^2)+h^2]$ | Zone $A_L = 2\pi r h$; 2-base $A_t = \pi(2rh+a^2+b^2)$ |
| Spherical sector / lune / wedge | Sector: $\frac{2}{3}\pi r^2 h$; Wedge: $\frac{\pi r^3\theta^\circ}{270}$ | Lune: $\frac{\pi r^2\theta^\circ}{90}$ |
| Spherical polygon / triangle | $V = \frac{\pi r^3 E^\circ}{540}$ | $A_s = \frac{\pi r^2 E^\circ}{180} = E_{\text{rad}} r^2$ |
| Torus ($R, r$ or $a, b$) | $V = 2\pi^2 R r^2 = \frac{\pi^2}{4}(a+b)(b-a)^2$ | $A_s = 4\pi^2 R r = \pi^2(b^2-a^2)$ |
| Pappus-Guldinus Theorems | $V = 2\pi \bar{r} A$ | $A_s = 2\pi \bar{r} L$ |

---

## Appendix B. Board traps

1. **Radian vs. degree mix-up in sectors and segments.** In $A = \frac{1}{2}r^2\theta$, $s = r\theta$, and $A = \frac{1}{2}r^2(\theta - \sin\theta)$, the standalone $\theta$ *must* be in radians, even if your calculator stays in degree mode for $\sin\theta$. *(Capote & Mandawe, pp. 83–84)*
2. **Sign error in chord-height circular segment formula.** Using $+ L(r - h)$ literally when $h > r$ subtracts the central triangle because $(r - h)$ is already negative. Always keep $- L(r - h)$ or compute the minor dry segment $\pi r^2 - A_{\text{dry}}$ when $h > r$. *(Capote & Mandawe, p. 84)*
3. **Applying $A = \sqrt{abcd}$ to a non-bicentric quadrilateral.** Four sides alone do not fix area; $A = \sqrt{abcd}$ holds *only* when the quadrilateral is both cyclic and tangential ($a + c = b + d$).
4. **Misusing $A_m$ in the prismatoidal formula.** $A_m$ is the cross-sectional area at mid-height (built from averaged linear dimensions $\frac{b_1+b_2}{2}$ or $\frac{r_1+r_2}{2}$), *not* the arithmetic average $\frac{A_1+A_2}{2}$.
5. **Conical frustum radical typo in the textbook.** Capote & Mandawe (p. 94) prints $\sqrt{A_1 A_1}$ inside $V = \frac{h}{3}[A_1 + A_2 + \sqrt{A_1 A_1}]$; the correct geometric mean is $\sqrt{A_1 A_2}$.
6. **Two-base spherical zone total area typo in the textbook.** Capote & Mandawe (p. 96) prints $A_t = \frac{\pi}{4}(8\pi r h + a^2 + b^2)$ with an extra factor of $\pi$ and $\frac{\pi}{4}$ on radii $a, b$; the true total area is $A_t = \pi(2rh + a^2 + b^2)$ when $a, b$ are base radii.
7. **Inscribed vs. circumscribed regular polygons.** A polygon *inscribed* in a circle of radius $R$ uses $\sin$: $A = \frac{1}{2}nR^2\sin(360^\circ/n)$. A polygon *circumscribing* a circle of radius $r$ uses $\tan$: $A = nr^2\tan(180^\circ/n)$. *(Capote & Mandawe, p. 80)*
8. **Cone lateral area vs. total area impossibility.** When given $A_L = 15\pi$ and $r = 3$, treating $15\pi$ as total area ($\pi r^2 + \pi r L$) yields $L = 2 < r$, which is geometrically impossible; $15\pi$ must be the lateral area ($L = 5, h = 4$).
9. **Sector rolled into a cone.** The radius of the flat metal sector becomes the **slant height** $L$ of the cone, never the vertical height $h$.
10. **Diameter vs. radius in spheres and tori.** The torus formulas $4\pi^2 Rr$ and $2\pi^2 Rr^2$ take *radii* ($R, r$). Board problems frequently state *mean diameter* and *tube diameter*; halve both before substituting.
11. **Oblique prism area vs. right cross-section.** Multiplying $A_b \times L$ for an oblique prism overstates volume; multiply base area by perpendicular altitude $h$, or right cross-section $A_\perp$ by slant edge $L$. *(Capote & Mandawe, p. 91)*
12. **Ellipse perimeter exactness.** $P = 2\pi\sqrt{(a^2+b^2)/2}$ is an approximation (exact only for a circle $a=b$); do not treat it as an exact identity when checking precision beyond ~1–2% at moderate eccentricity. *(Capote & Mandawe, p. 85)*

---

## Appendix C. Source index

Source: Capote & Mandawe, *Engineering Mathematics & Sciences*, Chapters 3–4 (book pp. 68–104; PDF pp. 45–63). Note: PDF pp. 64–66 cover Chapter 5 (Plane Analytic Geometry) and belong to Pack 5.

| Book pages | PDF pages | Source section | Packed in |
|---|---|---|---|
| 68–72 | 45–47 | Ch. 3, I. Triangles (medians, angle bisectors, altitudes, midsegments, areas, circumcircle, incircle, excircle, inequality) | Section 1.1 |
| 73 | 48 | Ch. 3, I.10 Exterior angle & II.1–2 Square, Rectangle | Sections 1.1–1.2 |
| 74–78 | 48–50 | Ch. 3, II.3–9 Parallelogram, Rhombus, Trapezoid, Bretschneider, Ptolemy, Brahmagupta, Inscribed Circle in Quad | Section 1.2 |
| 78–80 | 50–51 | Ch. 3, III. Polygons (names, angle sums, diagonals, regular polygon area/perimeter) | Section 1.3 |
| 81–83 | 52–53 | Ch. 3, IV.1–3 Circle angle/secant/tangent theorems, circle area/circumference, sector | Sections 2.1–2.2 |
| 84 | 53 | Ch. 3, IV.4 Circular segment (minor, major, chord-height) & V. Ellipse area | Sections 2.2–2.3 |
| 85–89 | 54–56 | Ch. 3, V–VII Ellipse perimeter, Parabolic segment, Lemniscate, Cardioid, Cycloid, Astroid, Folium, Roses | Section 2.3 |
| 90 | 56 | Ch. 4, 1–2 Cube & Rectangular Parallelepiped | Section 3.1 |
| 91–94 | 57–58 | Ch. 4, 3–10 Prism, Cylinder, Truncated Prisms, Pyramid, Cone, Frustums | Sections 3.2–3.3 |
| 95 | 59 | Ch. 4, 11–12 Similar solids scaling & Prismatoid | Section 3.3 |
| 96–99 | 59–61 | Ch. 4, 13–20 Sphere, Spherical Zone, Segment, Sector, Lune, Wedge, Pyramid, Triangle | Section 3.4 |
| 99–102 | 61–62 | Ch. 4, 21–25 Torus, Ellipsoid, Prolate/Oblate Spheroids, Paraboloid, Hyperboloid, Conoid | Section 3.5 |
| 102–104 | 62–63 | Ch. 4, 26–30 Kinds of Polyhedrons (Tetrahedron, Hexahedron, Octahedron, Dodecahedron, Icosahedron) | Section 3.1 |

[^bicentric]: Capote & Mandawe (p. 78) print $A = rs = \sqrt{abcd}$ under "Circle inscribed in a quadrilateral." Strictly, $A = rs$ holds for every tangential quadrilateral ($a+c=b+d$), whereas $A = \sqrt{abcd}$ requires the quadrilateral to be *both* tangential and cyclic (bicentric).

[^segment-sign]: Capote & Mandawe (p. 84) print $A = \frac{1}{2}[rc \pm L(r-h)]$ with the note "use $+$ if $h>r$, $-$ if $h<r$." Because $(r - h)$ is already negative when $h > r$, applying a $+$ sign literally subtracts the triangle and yields the wrong area (e.g., for $r=10, \theta=240^\circ, h=15$, literal $+$ gives $166.14$ instead of the true $252.74$). Always write $A = \frac{1}{2}[r s_{\text{arc}} - L(r-h)]$ (or $\frac{1}{2}[r s_{\text{arc}} \pm L|r-h|]$).

[^ellipse-perim]: Capote & Mandawe (p. 85) list $P = 2\pi\sqrt{(a^2+b^2)/2}$ without noting it is an approximation. It is exact for $a=b$, accurate within $1.1\%$ for $a/b \le 2$, and underestimates high-eccentricity ellipses (at $b \to 0$, $P_{\text{approx}} = \sqrt{2}\pi a \approx 4.443a$ versus the true $4a$).

[^frustum-typo]: Capote & Mandawe (p. 94, item 10) misprint the frustum-of-a-cone volume formula as $V = \frac{h}{3}[A_1 + A_2 + \sqrt{A_1 A_1}]$ (repeating $A_1$ under the radical) and spell "Frustrum" with an extra `r` in items 8 and 10. The correct geometric-mean term is $\sqrt{A_1 A_2}$.

[^zone-area]: Capote & Mandawe (p. 96, item 14b) print $A_t = \frac{\pi}{4}(8\pi r h + a^2 + b^2)$ for a two-base spherical zone whose diagram labels $a$ and $b$ as radii. That formula carries an erroneous extra factor of $\pi$ on $8rh$ and applies the diameter factor $\frac{\pi}{4}$ to radii. The exact total surface area is $A_t = 2\pi r h + \pi a^2 + \pi b^2 = \pi(2rh + a^2 + b^2)$ for base radii $a, b$ (or $\frac{\pi}{4}(8rh + d_1^2 + d_2^2)$ for base diameters $d_1, d_2$).
