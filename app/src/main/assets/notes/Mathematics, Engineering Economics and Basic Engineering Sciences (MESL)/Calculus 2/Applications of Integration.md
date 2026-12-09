---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Integral calculus"
subtopic: ["Applications of integration"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Formulas (book pp. 207-220, PDF pp. 115-121)"
  - "DAY 13 Integral Calculus 2, Lecture Problems (problems 1-32)"
  - "DAY 13 Integral Calculus 2, Take-Home Problems (problems 1-100)"
  - "AERC Mathematics Handout, Day 18 (Integral Calculus, pp. 1-4)"
  - "AERC Mathematics Handout, Day 19 (Volumes of Solids of Revolution, p. 1)"
tags:
  - Integral-calculus
  - Applications-of-integration
  - Volumes-of-revolution
  - Pappus-Guldinus
  - Moments-of-inertia
  - Hydrostatic-force
needs:
  - "[[Foundations of Integration]]"
  - "[[Techniques of Integration]]"
---

# Applications of Integration

> [!abstract] Overview
> - **Section 1 (Plane areas):** area under a curve and between two curves using vertical ($dx$) and horizontal ($dy$) strips, signed integrals versus geometric area, and choosing the orientation that avoids splitting the domain *(Worked Example 1)*.
> - **Section 2 (Volumes of solids):** solids of revolution by the Disk, Washer (circular ring), and Cylindrical Shell methods about coordinate axes and shifted lines $x = k$ or $y = k$, plus solids with known cross-sections *(Worked Examples 2–4)*.
> - **Section 3 (Arc length and surface area):** differential arc length $ds$, exact parabolic arc length, Euler's ellipse perimeter bound versus the elliptic integral, and surfaces of revolution including the catenoid *(Worked Examples 5–6)*.
> - **Section 4 (Work):** Hooke's Law spring deformation, pumping liquids out of tanks, and lifting cables or leaking loads *(Worked Examples 7–9)*.
> - **Section 5 (Hydrostatic fluid force):** pressure-depth integration on submerged vertical plates and the centroidal shortcut $F = \gamma \bar{h} A$ *(Worked Example 10)*.
> - **Section 6 (Centroids, Pappus-Guldinus, and moments of inertia):** first moments and centroids of areas and solids of revolution, First and Second Theorems of Pappus-Guldinus (including oblique axes), second moments of area ($I_x, I_y$), the Parallel-Axis Theorem, and radius of gyration *(Worked Examples 11–12)*.
> - **Review tools:** 7 folded self-checks (Section 7), the 3-Minute Solving Guide, Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Integration techniques belong to Calculus 2 Packs 1 and 2; polar and parametric areas and arc lengths belong to Pack 4; multiple integrals belong to Pack 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 8 (book pp. 207–220, PDF pp. 115–121, cited as Capote & Mandawe p. NN); DAY 13 *Integral Calculus 2* Lecture Problems (1–32) and Take-Home Problems (1–100); and Alcorcon Engineering Review Center (AERC) Mathematics Handouts Day 18 (pp. 1–4) and Day 19 (p. 1). Standard calculus and engineering mechanics derivations supply the hydrostatic plate theory, known cross-section volumes, and corrections to source misprints.

**How to read this pack.** Every section builds from one physical or geometric element: a thin strip ($dA$), slice ($dV$), arc segment ($ds$), work increment ($dW$), or force strip ($dF$). Sections 1, 2, and 6 carry the heaviest Philippine ME board calculation frequency, while Sections 4 and 5 require strict unit discipline ($\text{N/m}^3$ vs. $\text{kg/m}^3$, $\text{lb/ft}^3$ vs. $\text{ft-tons}$, and stretch $x$ vs. total spring length $L$).

**Assumed background.** Definite integration, $u$-substitution, and integration by parts (Calculus 2 Packs 1 and 2); explicit and implicit derivatives ([[Differentiation Fundamentals and Techniques]]); mensuration formulas for cones, spheres, triangles, and circles ([[Plane and Solid Geometry (Mensuration)]]); conic equations and point-to-line distance ([[Analytic Geometry]]); basic hydrostatics and spring work concepts ([[Fluid Mechanics (Physics Level)]], [[Work, Energy, Power, and Linear Momentum]], [[Centroids & moments of inertia]]).

---

## 1. Plane areas by integration

### 1.1 Vertical ($dx$) and horizontal ($dy$) differential strips

A definite integral sums infinitesimal rectangles across an interval. For a plane region bounded by curves, choosing the strip orientation determines how simple the limits and integrands are *(Capote & Mandawe pp. 208–209; AERC Day 18, p. 3)*.[^aerc-swap]

> [!info] Plane area elements (Cartesian coordinates)
> - **Vertical strip (width $dx$):** used when the top boundary $y_U = f(x)$ and bottom boundary $y_L = g(x)$ stay the same single pair of functions from $x = a$ to $x = b$:
> $$dA = (y_U - y_L)\,dx \implies A = \int_a^b [f(x) - g(x)]\,dx$$
> - **Horizontal strip (thickness $dy$):** used when the right boundary $x_R = p(y)$ and left boundary $x_L = q(y)$ stay the same single pair of functions from $y = c$ to $y = d$:
> $$dA = (x_R - x_L)\,dy \implies A = \int_c^d [p(y) - q(y)]\,dy$$

> [!tip] Quick fact
> - **One-integral test:** slice the region mentally with your chosen strip. If the strip enters on one curve and exits on one curve across the entire region, one integral suffices. If the bounding curve switches mid-region, either switch strip direction ($dx \leftrightarrow dy$) or split the integral at the transition coordinate.
> - **Signed integral vs. geometric area:** $\int_a^b f(x)\,dx$ subtracts areas below the $x$-axis from areas above it. Physical plane area always requires $\int_a^b |f(x)|\,dx$, so find every zero of $f(x)$ inside $(a, b)$ and integrate piece by piece with positive height.

![[c2-3-01.png|560]]
*Choosing the strip orientation: (a) a vertical $dx$ strip integrates top minus bottom between $x = 0$ and the intersection $(16/23, 73/23)$; (b) a horizontal $dy$ strip covers $x = y^2$ to $x = y + 2$ in one integral from $y = -1$ to $y = 2$, whereas a vertical strip would split at $x = 1$.*

When two curves cross inside the interval of interest, solve them simultaneously first to locate all intersection coordinates. For a vertical strip, verify $y_U \ge y_L$ at a test abscissa inside $(a, b)$; for a horizontal strip, verify $x_R \ge x_L$ at a test ordinate inside $(c, d)$.

> [!example] Worked Example 1. Plane areas using $dx$ strips, $dy$ strips, and sign splits
> **(a)** Find the area bounded by the curve $y = 1/x$, the $y$-axis, and the horizontal lines $y = 2$ and $y = 10$ *(AERC Day 18, p. 4, Plane Areas #1)*.  
> **(b)** Find the area of the region bounded by $y = 6x - 1$, $y = \frac{1}{4}x + 3$, and $x = 0$ up to their intersection *(AERC Day 18, p. 4, Plane Areas #3)*.  
> **(c)** Find the total geometric area bounded by $y = \sin x$ and the $x$-axis over $0 \le x \le 2\pi$ *(AERC Day 18, p. 4, Plane Areas #4)*.[^aerc-sin]  
> **(d)** Find the area bounded by the parabola $x = y^2$ and the line $y = x - 2$ *(board-format $dy$-strip comparison)*.
>
> **Basis.** Sketch or test boundary dominance on each interval, set up $dA$ with a single strip direction that avoids unnecessary splitting, and evaluate the definite integral.
>
> **(a) Region $y = 1/x$ between $y = 2$ and $y = 10$:**
> Rewrite the curve in terms of $y$: $x = 1/y$. Because the bounds are $y = 2$ and $y = 10$ to the $y$-axis ($x_L = 0$), use horizontal strips $dA = x\,dy$:
> $$A = \int_{2}^{10} \frac{1}{y}\,dy$$
> $$A = \left[\ln|y|\right]_{2}^{10} = \ln 10 - \ln 2 = \ln\left(\frac{10}{2}\right) = \ln 5 \approx 1.6094\text{ sq. units}$$
>
> **(b) Region between $y = \frac{1}{4}x + 3$ and $y = 6x - 1$ from $x = 0$ to their intersection:**
> Solve for the intersection abscissa:
> $$6x - 1 = \frac{1}{4}x + 3 \implies \frac{23}{4}x = 4 \implies x = \frac{16}{23}$$
> At $x = 0$, $\frac{1}{4}(0) + 3 = 3 > 6(0) - 1 = -1$, so $y_U = \frac{1}{4}x + 3$ and $y_L = 6x - 1$ on $[0, 16/23]$:
> $$A = \int_{0}^{16/23} \left[\left(\frac{1}{4}x + 3\right) - (6x - 1)\right] dx = \int_{0}^{16/23} \left(4 - \frac{23}{4}x\right) dx$$
> $$A = \left[4x - \frac{23}{8}x^2\right]_{0}^{16/23} = 4\left(\frac{16}{23}\right) - \frac{23}{8}\left(\frac{256}{529}\right) = \frac{64}{23} - \frac{32}{23} = \frac{32}{23} \approx 1.3913\text{ sq. units}$$
>
> **(c) Total geometric area of $y = \sin x$ on $[0, 2\pi]$:**
> On $[0, \pi]$, $\sin x \ge 0$; on $[\pi, 2\pi]$, $\sin x \le 0$. Split at $x = \pi$:
> $$A = \int_{0}^{\pi} \sin x\,dx + \int_{\pi}^{2\pi} (0 - \sin x)\,dx$$
> $$A = \left[-\cos x\right]_{0}^{\pi} + \left[\cos x\right]_{\pi}^{2\pi} = \left[-(-1) - (-1)\right] + \left[1 - (-1)\right] = 2 + 2 = 4\text{ sq. units}$$
> *(Note: the unsplit definite integral gives $\int_0^{2\pi} \sin x\,dx = 0$, which is net signed area, not geometric area.)*
>
> **(d) Parabola $x = y^2$ and line $y = x - 2$:**
> Rewrite the line as $x = y + 2$ and find intersections:
> $$y^2 = y + 2 \implies y^2 - y - 2 = 0 \implies (y - 2)(y + 1) = 0 \implies y = -1,\; 2$$
> Using horizontal strips from $y = -1$ to $y = 2$, $x_R = y + 2$ and $x_L = y^2$ (test $y = 0$: $2 > 0$):
> $$A = \int_{-1}^{2} \left[(y + 2) - y^2\right] dy = \left[\frac{y^2}{2} + 2y - \frac{y^3}{3}\right]_{-1}^{2}$$
> $$A = \left(2 + 4 - \frac{8}{3}\right) - \left(\frac{1}{2} - 2 + \frac{1}{3}\right) = \frac{10}{3} - \left(-\frac{7}{6}\right) = \frac{27}{6} = \frac{9}{2} = 4.5\text{ sq. units}$$
>
> > [!success] Answer
> > (a) $\boxed{\ln 5 \approx 1.61\text{ sq. units}}$  
> > (b) $\boxed{\dfrac{32}{23} \approx 1.39\text{ sq. units}}$  
> > (c) $\boxed{4\text{ sq. units}}$  
> > (d) $\boxed{\dfrac{9}{2} = 4.5\text{ sq. units}}$

---

## 2. Volumes of solids

### 2.1 Disk, Washer (circular ring), and Cylindrical Shell methods

Revolving a plane region about an axis in its plane generates a solid of revolution. Every method slices the region into strips and tracks the 3D element swept by a single strip *(Capote & Mandawe pp. 210–211; AERC Day 19, p. 1)*:[^mandawe-vv]

- **Strip perpendicular ($\perp$) to the axis of revolution** sweeps a **Disk** (if flush against the axis) or a **Washer / Circular Ring** (if separated from the axis).
- **Strip parallel ($\parallel$) to the axis of revolution** sweeps a **Cylindrical Shell** of circumference $2\pi r$, height $h$, and wall thickness $dr$.

> [!info] Volume formulas for solids of revolution
> Let $R(u)$ be the outer distance and $r(u)$ be the inner distance from the **axis of revolution** to the strip boundaries (where $u$ is $x$ for vertical strips or $y$ for horizontal strips).
>
> - **Disk method (strip $\perp$ axis, touching axis):**
> $$V = \pi \int_a^b [R(u)]^2\,du$$
> - **Washer / Circular Ring method (strip $\perp$ axis, gap to axis):**
> $$V = \pi \int_a^b \left([R(u)]^2 - [r(u)]^2\right) du$$
> - **Cylindrical Shell method (strip $\parallel$ axis):**
> $$V = 2\pi \int_a^b r(u)\,h(u)\,du$$
> where $r(u) \ge 0$ is the distance from the strip to the axis of revolution and $h(u)$ is the length of the strip.

> [!tip] Quick fact
> - **Radius rule for shifted axes ($x = k$ or $y = k$):** never substitute $R = y$ or $r = x$ blindly when the axis is not a coordinate axis. Always write radius as **(larger coordinate) $-$ (smaller coordinate)** so the radius stays positive:
>   - Strip to the **right** of $x = k$: $r = x - k$. Strip to the **left** of $x = k$: $r = k - x$.
>   - Strip **above** $y = k$: $R = y - k$. Strip **below** $y = k$: $R = k - y$.
> - **Common washer blunder:** $\pi(R^2 - r^2) \neq \pi(R - r)^2$. Square the outer and inner radii **individually** before subtracting.

![[c2-3-02.png|580]]
*Three volume methods: (a) Washer method with horizontal strips perpendicular to the $y$-axis; (b) Cylindrical Shell method with vertical strips parallel to the shifted axis $x = -2$; (c) Known cross-section method integrating square slice areas $A(x) = s^2$ across the circular base.*

> [!example] Worked Example 2. Disk and Washer methods about coordinate axes
> **(a)** The region bounded by $y = x^2$, the $x$-axis, and $x = 1$ is rotated about the $x$-axis. Find the volume generated *(DAY 13 Lecture #1; Take-Home #34, #51)*.[^th51-typo]  
> **(b)** The area common to the parabolas $y^2 = x$ and $x^2 = y$ is revolved about the $y$-axis. Find the volume generated *(DAY 13 Lecture #3; Take-Home #53)*.  
> **(c)** Find the volume generated when the region under $y = 2x^2$ from $x = 0$ to $x = 3/2$ (bounded by the $x$-axis and $x = 3/2$) is revolved about the $y$-axis *(AERC Day 19, p. 1, Volumes #1)*.[^aerc19-region]
>
> **Basis.** Match strip orientation to the method: vertical $dx$ strips give disks about the $x$-axis in (a) and shells about the $y$-axis in (c); horizontal $dy$ strips give washers about the $y$-axis in (b).
>
> **(a) Disk method about the $x$-axis ($y = x^2$ on $[0, 1]$):**
> Strip $\perp$ $x$-axis has thickness $dx$ and radius $R(x) = y = x^2$:
> $$V = \pi \int_{0}^{1} (x^2)^2\,dx = \pi \int_{0}^{1} x^4\,dx$$
> $$V = \pi \left[\frac{x^5}{5}\right]_{0}^{1} = \frac{\pi}{5} \approx 0.6283\text{ cu. units}$$
>
> **(b) Washer method about the $y$-axis (between $y^2 = x$ and $x^2 = y$):**
> Solve for intersections: substituting $x = y^2$ into $x^2 = y$ gives $y^4 = y \implies y(y^3 - 1) = 0 \implies y = 0,\; 1$. The curves meet at $(0,0)$ and $(1,1)$.
> For a horizontal strip ($\perp$ $y$-axis) at $y \in (0, 1)$, test $y = 1/4$: on $x^2 = y$, $x_O = \sqrt{y} = 1/2$; on $y^2 = x$, $x_I = y^2 = 1/16$. Thus $R(y) = \sqrt{y}$ and $r(y) = y^2$:
> $$V = \pi \int_{0}^{1} \left[(\sqrt{y})^2 - (y^2)^2\right] dy = \pi \int_{0}^{1} (y - y^4)\,dy$$
> $$V = \pi \left[\frac{y^2}{2} - \frac{y^5}{5}\right]_{0}^{1} = \pi \left(\frac{1}{2} - \frac{1}{5}\right) = \frac{3\pi}{10} \approx 0.9425\text{ cu. units}$$
>
> **(c) $y = 2x^2$ from $x = 0$ to $x = 3/2$ revolved about the $y$-axis:**
> Using vertical shell strips ($\parallel$ $y$-axis) with radius $r = x$ and height $h = y = 2x^2$:
> $$V = 2\pi \int_{0}^{3/2} x\,(2x^2)\,dx = 4\pi \int_{0}^{3/2} x^3\,dx$$
> $$V = 4\pi \left[\frac{x^4}{4}\right]_{0}^{3/2} = \pi \left(\frac{3}{2}\right)^4 = \frac{81\pi}{16}\text{ cu. units}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{\pi}{5} \approx 0.628\text{ cu. units}}$  
> > (b) $\boxed{\dfrac{3\pi}{10} \approx 0.94\text{ cu. units}}$  
> > (c) $\boxed{\dfrac{81\pi}{16}\text{ cu. units}}$

> [!example] Worked Example 3. Cylindrical Shell method and shifted axes
> **(a)** Find the volume formed by revolving about the $y$-axis the first-quadrant area bounded by $y = \cos x$ and the two coordinate axes *(DAY 13 Lecture #2; Take-Home #52)*.  
> **(b)** Find the volume generated by rotating the area bounded by $y = x^2 + 1$ and the $x$-axis from $x = 0$ to $x = 2$ about the line $x = -2$ *(DAY 13 Lecture #4; Take-Home #54)*.  
> **(c)** The area bounded by the parabola $x^2 = 4y$ and the line $x = 4 - 2y$ revolves about the line $x = 3$. Find the volume generated *(DAY 13 Lecture #5; Take-Home #31, #55)*.[^lec5-typo]
>
> **Basis.** Use vertical $dx$ strips parallel to the vertical rotation axes so every integral stays in $x$; carry out integration by parts for (a) and track the shifted radius $(x - k)$ or $(k - x)$ in (b) and (c).
>
> **(a) $y = \cos x$ on $[0, \pi/2]$ about the $y$-axis:**
> Note $\cos x$ hits $0$ at $x = \pi/2$. With shell radius $r = x$ and height $h = \cos x$:
> $$V = 2\pi \int_{0}^{\pi/2} x\cos x\,dx$$
> Integrate by parts with $u = x$, $dv = \cos x\,dx$ ($du = dx$, $v = \sin x$):
> $$V = 2\pi \left(\left[x\sin x\right]_{0}^{\pi/2} - \int_{0}^{\pi/2} \sin x\,dx\right) = 2\pi \left(\frac{\pi}{2}(1) - 0 + \left[\cos x\right]_{0}^{\pi/2}\right)$$
> $$V = 2\pi \left(\frac{\pi}{2} + (0 - 1)\right) = \pi(\pi - 2) \approx 3.5864\text{ cu. units}$$
>
> **(b) $y = x^2 + 1$ on $[0, 2]$ about $x = -2$:**
> The region lies to the right of $x = -2$, so the shell radius is $r(x) = x - (-2) = x + 2$ and the height is $h(x) = x^2 + 1$:
> $$V = 2\pi \int_{0}^{2} (x + 2)(x^2 + 1)\,dx = 2\pi \int_{0}^{2} (x^3 + 2x^2 + x + 2)\,dx$$
> $$V = 2\pi \left[\frac{x^4}{4} + \frac{2x^3}{3} + \frac{x^2}{2} + 2x\right]_{0}^{2} = 2\pi \left(4 + \frac{16}{3} + 2 + 4\right) = 2\pi \left(\frac{46}{3}\right) = \frac{92\pi}{3} \approx 96.342\text{ cu. units}$$
>
> **(c) $x^2 = 4y$ and $x = 4 - 2y$ about $x = 3$:**
> Write both curves as $y(x)$: parabola $y_L = x^2/4$ and line $y_U = (4 - x)/2$. Solve for intersections:
> $$\frac{x^2}{4} = \frac{4 - x}{2} \implies x^2 = 8 - 2x \implies x^2 + 2x - 8 = 0 \implies (x + 4)(x - 2) = 0$$
> So $x \in [-4, 2]$. Since the entire interval $[-4, 2]$ lies to the **left** of the axis $x = 3$, the shell radius is $r(x) = 3 - x$, and the strip height is $h(x) = \frac{4 - x}{2} - \frac{x^2}{4}$:
> $$V = 2\pi \int_{-4}^{2} (3 - x)\left(2 - \frac{x}{2} - \frac{x^2}{4}\right) dx = \frac{\pi}{2} \int_{-4}^{2} (3 - x)(8 - 2x - x^2)\,dx$$
> Expand the integrand: $(3 - x)(8 - 2x - x^2) = x^3 - x^2 - 14x + 24$. Integrate:
> $$V = \frac{\pi}{2} \left[\frac{x^4}{4} - \frac{x^3}{3} - 7x^2 + 24x\right]_{-4}^{2}$$
> Evaluate at $x = 2$: $4 - \frac{8}{3} - 28 + 48 = 24 - \frac{8}{3} = \frac{64}{3}$.
> Evaluate at $x = -4$: $64 - \left(-\frac{64}{3}\right) - 112 - 96 = -144 + \frac{64}{3} = -\frac{368}{3}$.
> $$V = \frac{\pi}{2} \left[\frac{64}{3} - \left(-\frac{368}{3}\right)\right] = \frac{\pi}{2} \left(\frac{432}{3}\right) = \frac{\pi}{2}(144) = 72\pi \approx 226.195\text{ cu. units}$$
>
> > [!success] Answer
> > (a) $\boxed{\pi(\pi - 2) \approx 3.586\text{ cu. units}}$  
> > (b) $\boxed{\dfrac{92\pi}{3}\text{ cu. units}}$  
> > (c) $\boxed{72\pi\text{ cu. units}}$

### 2.2 Solids with known cross-sections

Not every solid comes from rotation. If the base lies in the $xy$-plane and every slice perpendicular to a coordinate axis has a known geometric shape (square, triangle, semicircle, or rectangle) whose cross-sectional area $A(x)$ can be written in terms of the chord length $s(x)$, integrate $A(x)$ directly across the base.

> [!info] Known cross-section volume formula
> For cross-sections perpendicular to the $x$-axis on $[a, b]$ with area $A(x)$:
> $$V = \int_a^b A(x)\,dx$$
> Common area formulas in terms of base chord length $s = y_U - y_L$:
> - **Square of side $s$:** $A = s^2$
> - **Equilateral triangle of side $s$:** $A = \dfrac{\sqrt{3}}{4}s^2$
> - **Semicircle of diameter $s$:** $A = \dfrac{\pi}{8}s^2$ (since $r = s/2$ and $A = \frac{1}{2}\pi r^2$)
> - **Isosceles right triangle (hypotenuse $s$):** $A = \dfrac{1}{4}s^2$; **(leg $s$):** $A = \dfrac{1}{2}s^2$

> [!tip] Quick fact
> - **Circular-slice check:** if a solid with cross-sections on $[a, b]$ has area $A(x) = c\,[s(x)]^2$, compute $\int_a^b [s(x)]^2\,dx$ **once** and multiply by the shape factor $c$ ($1$, $\sqrt{3}/4$, $\pi/8$, or $1/4$).

> [!example] Worked Example 4. Volumes of solids with known cross-sections *(board-format textbook example)*
> A solid has as its base the circular disk $x^2 + y^2 \le 4$. Find its volume if every cross-section perpendicular to the $x$-axis is:  
> **(a)** a square;  
> **(b)** an equilateral triangle;  
> **(c)** a semicircle with diameter in the $xy$-plane.
>
> **Basis.** Express the chord length $s(x)$ across the circle $x^2 + y^2 = 4$ on $x \in [-2, 2]$, integrate $s(x)^2\,dx$ once, and apply each shape constant.
>
> **Step 1. Chord length and base integral:**
> On $x^2 + y^2 = 4$, $y_U = \sqrt{4 - x^2}$ and $y_L = -\sqrt{4 - x^2}$, so the chord length is:
> $$s(x) = y_U - y_L = 2\sqrt{4 - x^2}$$
> Integrate $[s(x)]^2$ from $x = -2$ to $x = 2$ (using even symmetry):
> $$I_s = \int_{-2}^{2} 4(4 - x^2)\,dx = 8 \int_{0}^{2} (4 - x^2)\,dx = 8\left[4x - \frac{x^3}{3}\right]_{0}^{2} = 8\left(8 - \frac{8}{3}\right) = \frac{128}{3}$$
>
> **(a) Square cross-sections ($A = s^2$):**
> $$V_a = 1 \cdot I_s = \frac{128}{3} \approx 42.67\text{ cu. units}$$
>
> **(b) Equilateral triangle cross-sections ($A = \frac{\sqrt{3}}{4}s^2$):**
> $$V_b = \frac{\sqrt{3}}{4}\left(\frac{128}{3}\right) = \frac{32\sqrt{3}}{3} \approx 18.48\text{ cu. units}$$
>
> **(c) Semicircular cross-sections ($A = \frac{\pi}{8}s^2$):**
> $$V_c = \frac{\pi}{8}\left(\frac{128}{3}\right) = \frac{16\pi}{3} \approx 16.76\text{ cu. units}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{128}{3} \approx 42.67\text{ cu. units}}$  
> > (b) $\boxed{\dfrac{32\sqrt{3}}{3} \approx 18.48\text{ cu. units}}$  
> > (c) $\boxed{\dfrac{16\pi}{3} \approx 16.76\text{ cu. units}}$

---

## 3. Arc length and surface area of revolution

### 3.1 Arc length of smooth plane curves

A smooth curve segment $ds$ acts locally as the hypotenuse of an infinitesimal right triangle with legs $dx$ and $dy$: $ds = \sqrt{(dx)^2 + (dy)^2}$ *(Capote & Mandawe pp. 217–218)*.[^mandawe-dydy]

> [!info] Arc length formulas (Cartesian coordinates)
> - **Integrating with respect to $x$ ($y = f(x)$, smooth on $[x_1, x_2]$):**
> $$s = \int_{x_1}^{x_2} \sqrt{1 + \left(\frac{dy}{dx}\right)^2}\,dx$$
> - **Integrating with respect to $y$ ($x = g(y)$, smooth on $[y_1, y_2]$):**
> $$s = \int_{y_1}^{y_2} \sqrt{1 + \left(\frac{dx}{dy}\right)^2}\,dy$$
> - **Exact parabolic arc length (span $b$, sag/rise $a$):** for a symmetric parabolic arc $y = \dfrac{4a}{b^2}x^2$ over $[-b/2, b/2]$:
> $$L_{\text{parabola}} = \frac{C}{2} + \frac{b^2}{8a}\ln\left(\frac{4a + C}{b}\right), \qquad C = \sqrt{16a^2 + b^2}$$

> [!tip] Quick fact
> - **Exact vs. approximate ellipse perimeter:** Capote & Mandawe (p. 218) prints $P = 2\pi\sqrt{\dfrac{a^2 + b^2}{2}}$ for an ellipse with semi-axes $a, b$. That formula is **Euler's upper-bound approximation**, not exact; the true perimeter is the complete elliptic integral of the second kind $P = 4a \int_0^{\pi/2} \sqrt{1 - e^2\sin^2\theta}\,d\theta$ (where $e = \sqrt{1 - b^2/a^2}$). Use the radical shortcut only for quick estimates or when a board question specifically expects it.[^mandawe-ellipse]
> - **Switch $dx \leftrightarrow dy$ if $y'$ blows up:** if a curve has a vertical tangent at an endpoint (such as $y = x^{2/3}$ at $x = 0$), rewrite it as $x = y^{3/2}$ and integrate with respect to $y$ so the integrand remains bounded.

![[c2-3-03.png|560]]
*Arc length and surface area elements: (a) the differential hypotenuse $ds = \sqrt{dx^2 + dy^2}$ along $y = x^{3/2}$; (b) rotating $ds$ at radius $r$ sweeps a frustum band of area $dS = 2\pi r\,ds$.*

> [!example] Worked Example 5. Arc length of curves, parabolic segments, and ellipse comparison
> **(a)** Find the exact arc length of $y = x^{3/2}$ from $x = 0$ to $x = 4$ *(board-format textbook example)*.  
> **(b)** A parabolic arch has span $b = 12\text{ m}$ and central rise $a = 4\text{ m}$. Find its arc length using Capote & Mandawe's closed-form formula *(Capote & Mandawe p. 218)*.  
> **(c)** For an ellipse with semi-major axis $a = 5\text{ m}$ and semi-minor axis $b = 3\text{ m}$, compare Euler's approximation $P_{\text{approx}} = 2\pi\sqrt{(a^2 + b^2)/2}$ against the exact elliptic integral perimeter.
>
> **Basis.** Apply $s = \int \sqrt{1 + (y')^2}\,dx$ in (a), evaluate the closed-form parabola expression in (b), and compare the closed-form approximation against numerical integration of the exact elliptic integral in (c).
>
> **(a) Semicubical parabola $y = x^{3/2}$ on $[0, 4]$:**
> Differentiate: $y' = \frac{3}{2}x^{1/2}$, so $(y')^2 = \frac{9}{4}x$:
> $$s = \int_{0}^{4} \sqrt{1 + \frac{9}{4}x}\,dx$$
> Let $u = 1 + \frac{9}{4}x$, so $du = \frac{9}{4}\,dx \implies dx = \frac{4}{9}\,du$; limits become $u(0) = 1$ and $u(4) = 10$:
> $$s = \frac{4}{9}\int_{1}^{10} u^{1/2}\,du = \frac{4}{9}\left[\frac{2}{3}u^{3/2}\right]_{1}^{10} = \frac{8}{27}\left(10\sqrt{10} - 1\right) \approx 9.0734\text{ units}$$
>
> **(b) Parabolic segment ($b = 12\text{ m}$, $a = 4\text{ m}$):**
> Compute the auxiliary radical $C$:
> $$C = \sqrt{16a^2 + b^2} = \sqrt{16(4)^2 + 12^2} = \sqrt{256 + 144} = \sqrt{400} = 20\text{ m}$$
> Substitute into the parabolic arc length formula:
> $$L = \frac{20}{2} + \frac{12^2}{8(4)}\ln\left(\frac{4(4) + 20}{12}\right) = 10 + \frac{144}{32}\ln(3) = 10 + 4.5\ln 3 \approx 14.944\text{ m}$$
>
> **(c) Ellipse perimeter ($a = 5\text{ m}$, $b = 3\text{ m}$):**
> Euler's approximation *(Capote & Mandawe p. 218)*:
> $$P_{\text{approx}} = 2\pi\sqrt{\frac{5^2 + 3^2}{2}} = 2\pi\sqrt{17} \approx 25.906\text{ m}$$
> Exact integral $P_{\text{exact}} = 4\int_0^{\pi/2}\sqrt{25\sin^2\theta + 9\cos^2\theta}\,d\theta \approx 25.527\text{ m}$.
> Euler's bound overestimates the exact perimeter by $0.379\text{ m}$ ($+1.49\%$).
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{8}{27}\left(10\sqrt{10} - 1\right) \approx 9.073\text{ units}}$  
> > (b) $\boxed{10 + 4.5\ln 3 \approx 14.94\text{ m}}$  
> > (c) $\boxed{P_{\text{approx}} \approx 25.91\text{ m}}$ vs. exact $\boxed{25.53\text{ m}}$ ($+1.49\%$)

### 3.2 Surface area of revolution and the catenoid

When a small arc $ds$ rotates about a non-intersecting axis at perpendicular distance $r$, it sweeps a frustum of a cone of slant length $ds$ and average circumference $2\pi r$. Summing those bands gives the surface area of revolution.

> [!info] Surface area of revolution
> Let $r \ge 0$ be the perpendicular distance from the curve point to the axis of revolution:
> $$S = \int 2\pi r\,ds$$
> - **About the $x$-axis:** $r = |y|$, so $S = 2\pi \int |y|\,ds$.
> - **About the $y$-axis:** $r = |x|$, so $S = 2\pi \int |x|\,ds$.
> - **About a shifted line ($x = k$ or $y = k$):** $r = |x - k|$ or $r = |y - k|$.
>
> *(You may use either $ds = \sqrt{1 + (y')^2}\,dx$ or $ds = \sqrt{1 + (x')^2}\,dy$ independently of which axis the curve revolves around!)*

> [!tip] Quick fact
> - **Never drop the radical in $ds$:** a common board error is integrating $2\pi \int y\,dx$, which carries units of area rather than surface area and omits the slope factor. Always carry $\sqrt{1 + (y')^2}\,dx$ or $\sqrt{1 + (x')^2}\,dy$.
> - **Catenary and catenoid:** a uniform flexible cable hanging under its own weight forms a **catenary**, $y = a\cosh(x/a)$ *(DAY 13 Take-Home #37)*. Rotating a catenary about its symmetry axis ($x$-axis for $y = \cosh x$) generates a **catenoid**, the only non-planar minimal surface of revolution *(DAY 13 Take-Home #39)*.

> [!example] Worked Example 6. Surface area of revolution
> **(a)** Find the surface area generated by rotating the first-quadrant arc of $x^2 + y^2 = 100$ about the $x$-axis *(DAY 13 Lecture #8; Take-Home #15, #58)*.  
> **(b)** Find the surface area generated by revolving the parabola $y = x^2$ from $x = 0$ to $x = \sqrt{2}$ about the $y$-axis *(DAY 13 Lecture #9; Take-Home #9, #25, #59)*.  
> **(c)** A parabolic automobile headlight reflector is $12\text{ cm}$ in diameter and $4\text{ cm}$ deep. Find its surface area in $\text{cm}^2$ *(DAY 13 Lecture #10; Take-Home #60)*.  
> **(d)** The portion of the parabola $x = y^2$ from $(0, 0)$ to $(1, 1)$ is revolved about the $x$-axis. Find the surface area generated *(DAY 13 Take-Home #21)*.[^th87-mismatch]
>
> **Basis.** Choose $ds$ in whichever variable ($dx$ or $dy$) matches $r$ cleanly so the radical simplifies by $u$-substitution, and carry $\text{cm}^2$ in (c).
>
> **(a) First-quadrant circle arc $x^2 + y^2 = 100$ ($r_0 = 10$) about the $x$-axis:**
> On $y = \sqrt{100 - x^2}$ for $x \in [0, 10]$, differentiate: $y' = \dfrac{-x}{\sqrt{100 - x^2}}$, so:
> $$\sqrt{1 + (y')^2} = \sqrt{1 + \frac{x^2}{100 - x^2}} = \frac{10}{\sqrt{100 - x^2}}$$
> Substitute $r = y = \sqrt{100 - x^2}$:
> $$S = 2\pi \int_{0}^{10} \sqrt{100 - x^2}\left(\frac{10}{\sqrt{100 - x^2}}\right) dx = 20\pi \int_{0}^{10} dx = 200\pi\text{ sq. units}$$
> *(Check: a hemisphere of radius $10$ has curved surface area $\frac{1}{2}(4\pi R^2) = 2\pi(10)^2 = 200\pi$.)*
>
> **(b) $y = x^2$ from $x = 0$ to $x = \sqrt{2}$ about the $y$-axis:**
> Here $r = x$ and $y' = 2x$, so $ds = \sqrt{1 + 4x^2}\,dx$:
> $$S = 2\pi \int_{0}^{\sqrt{2}} x\sqrt{1 + 4x^2}\,dx$$
> Let $u = 1 + 4x^2$, $du = 8x\,dx \implies x\,dx = \frac{1}{8}\,du$; limits become $u(0) = 1$, $u(\sqrt{2}) = 9$:
> $$S = \frac{2\pi}{8}\int_{1}^{9} u^{1/2}\,du = \frac{\pi}{4}\left[\frac{2}{3}u^{3/2}\right]_{1}^{9} = \frac{\pi}{6}(27 - 1) = \frac{13\pi}{3} \approx 13.61\text{ sq. units}$$
>
> **(c) Parabolic headlight reflector (diameter $12\text{ cm} \implies R = 6\text{ cm}$, depth $h = 4\text{ cm}$):**
> Place the vertex at the origin opening upward along $+y$: $x^2 = 4py$. Since $(6, 4)$ lies on the rim, $36 = 4p(4) \implies 4p = 9$, so $y = \dfrac{x^2}{9}$ for $x \in [0, 6]$.
> Differentiate: $y' = \dfrac{2x}{9}$. Revolve about the $y$-axis ($r = x$):
> $$S = 2\pi \int_{0}^{6} x\sqrt{1 + \frac{4x^2}{81}}\,dx$$
> Let $u = 1 + \frac{4x^2}{81}$, $du = \frac{8x}{81}\,dx \implies x\,dx = \frac{81}{8}\,du$; limits become $u(0) = 1$, $u(6) = 1 + \frac{144}{81} = \frac{25}{9}$:
> $$S = 2\pi\left(\frac{81}{8}\right)\int_{1}^{25/9} u^{1/2}\,du = \frac{81\pi}{4}\left[\frac{2}{3}u^{3/2}\right]_{1}^{25/9} = \frac{27\pi}{2}\left(\frac{125}{27} - 1\right) = \frac{27\pi}{2}\left(\frac{98}{27}\right) = 49\pi\text{ cm}^2$$
>
> **(d) $x = y^2$ from $(0, 0)$ to $(1, 1)$ about the $x$-axis:**
> Because $r = y$ and $x' = \frac{dx}{dy} = 2y$, integrate in $y$ over $[0, 1]$:
> $$S = 2\pi \int_{0}^{1} y\sqrt{1 + 4y^2}\,dy = \frac{\pi}{4}\left[\frac{2}{3}(1 + 4y^2)^{3/2}\right]_{0}^{1} = \frac{\pi}{6}\left(5\sqrt{5} - 1\right) \approx 5.33\text{ sq. units}$$
>
> > [!success] Answer
> > (a) $\boxed{200\pi\text{ sq. units}}$  
> > (b) $\boxed{\dfrac{13\pi}{3} \approx 13.61\text{ sq. units}}$  
> > (c) $\boxed{49\pi\text{ cm}^2 \approx 153.94\text{ cm}^2}$  
> > (d) $\boxed{\dfrac{\pi}{6}\left(5\sqrt{5} - 1\right) \approx 5.33\text{ sq. units}}$

---

## 4. Work (springs, pumping liquids, and lifting cables)

### 4.1 Variable forces and Hooke's Law for springs

When a force $F(x)$ acts along the line of displacement from $x_1$ to $x_2$, total mechanical work equals the area under the force-displacement curve. For an elastic spring obeying Hooke's Law, the restoring force is proportional to the **elongation or compression $x$ measured from its natural (unstressed) length $L_0$** *(Capote & Mandawe p. 216)*.[^mandawe-spring]

> [!info] Work by a variable force and Hooke's Law
> - **General variable force:** $W = \int_{x_1}^{x_2} F(x)\,dx$.
> - **Hooke's Law:** $F(x) = k x$, where $k$ is the **spring modulus (stiffness)** in $\text{N/m}$, $\text{N/mm}$, or $\text{lb/in}$, and $x = L - L_0$ is the deformation from natural length $L_0$.
> - **Spring work from deformation $x_1$ to $x_2$:**
> $$W = \int_{x_1}^{x_2} kx\,dx = \frac{1}{2}k\left(x_2^2 - x_1^2\right)$$
> Units: $\text{J} = \text{N}\cdot\text{m}$, $\text{N}\cdot\text{mm}$ ($= 10^{-3}\text{ J}$), $\text{in}\cdot\text{lb}$, or $\text{ft}\cdot\text{lb}$ ($1\text{ ft}\cdot\text{lb} = 12\text{ in}\cdot\text{lb}$).

> [!tip] Quick fact
> - **Stretch vs. total length:** always subtract the natural length $L_0$ before substituting into $F = kx$ or $W = \frac{1}{2}k(x_2^2 - x_1^2)$. Stretching from $13\text{ in}$ to $15\text{ in}$ on a $10\text{ in}$ spring uses $x_1 = 3\text{ in}$ and $x_2 = 5\text{ in}$, **not** $13$ and $15$, and **not** $(5 - 3)^2 = 4$.
> - **Unit match on $k$:** if $k$ is given in $\text{lb/in}$ and answers are in $\text{ft}\cdot\text{lb}$, either convert $x$ to feet first or compute $W$ in $\text{in}\cdot\text{lb}$ and divide by $12$.

> [!example] Worked Example 7. Hooke's Law spring work
> **(a)** A spring has a natural length of $10\text{ in}$ at rest. If a force of $10\text{ lb}$ stretches it $1\text{ in}$, find the work required to stretch the spring from a total length of $13\text{ in}$ to $15\text{ in}$ *(DAY 13 Lecture #27; Take-Home #77)*.  
> **(b)** Find the work done in stretching a spring of natural length $8\text{ cm}$ from $10\text{ cm}$ to $13\text{ cm}$ if $6\text{ N}$ holds it at $11\text{ cm}$ *(DAY 13 Lecture #28; Take-Home #4, #78)*.  
> **(c)** A spring with modulus $k = 8.8\text{ N/mm}$ has a natural length of $250\text{ mm}$. Work equal to $90{,}000\text{ N}\cdot\text{mm}$ stretches it from $300\text{ mm}$ to a final length $L$. Find $L$ *(DAY 13 Lecture #29; Take-Home #26, #79)*.
>
> **Basis.** Measure every deformation $x = L - L_0$ from the unstressed length, solve for $k$ where needed, and apply $W = \frac{1}{2}k(x_2^2 - x_1^2)$.
>
> **(a) Spring from $13\text{ in}$ to $15\text{ in}$ ($L_0 = 10\text{ in}$):**
> Find $k$: $k = \dfrac{10\text{ lb}}{1\text{ in}} = 10\text{ lb/in}$.
> Deformations: $x_1 = 13 - 10 = 3\text{ in}$, $x_2 = 15 - 10 = 5\text{ in}$.
> $$W = \int_{3}^{5} (10\text{ lb/in})\,x\,dx = \frac{1}{2}(10\text{ lb/in})\left[(5\text{ in})^2 - (3\text{ in})^2\right] = 5(25 - 9) = 80\text{ in}\cdot\text{lb}$$
> Convert to $\text{ft}\cdot\text{lb}$:
> $$W = \frac{80\text{ in}\cdot\text{lb}}{12\text{ in/ft}} = 6.667\text{ ft}\cdot\text{lb}$$
>
> **(b) Spring from $10\text{ cm}$ to $13\text{ cm}$ ($L_0 = 8\text{ cm}$):**
> Holding at $11\text{ cm}$ gives $x_{\text{hold}} = 11 - 8 = 3\text{ cm} = 0.03\text{ m}$, so:
> $$k = \frac{6\text{ N}}{0.03\text{ m}} = 200\text{ N/m}$$
> Deformations: $x_1 = 10 - 8 = 2\text{ cm} = 0.02\text{ m}$, $x_2 = 13 - 8 = 5\text{ cm} = 0.05\text{ m}$.
> $$W = \frac{1}{2}(200\text{ N/m})\left[(0.05\text{ m})^2 - (0.02\text{ m})^2\right] = 100(0.0025 - 0.0004) = 0.21\text{ N}\cdot\text{m}$$
>
> **(c) Solving for final length $L$ ($L_0 = 250\text{ mm}$, $k = 8.8\text{ N/mm}$):**
> Initial deformation: $x_1 = 300 - 250 = 50\text{ mm}$. Let $x_2 = L - 250\text{ mm}$:
> $$90{,}000\text{ N}\cdot\text{mm} = \frac{1}{2}(8.8\text{ N/mm})\left(x_2^2 - 50^2\right) = 4.4\left(x_2^2 - 2500\right)$$
> $$x_2^2 - 2500 = \frac{90{,}000}{4.4} = 20{,}454.55 \implies x_2^2 = 22{,}954.55 \implies x_2 = 151.51\text{ mm}$$
> Recover the total length $L$:
> $$L = L_0 + x_2 = 250 + 151.51 = 401.51\text{ mm}$$
>
> > [!success] Answer
> > (a) $\boxed{6.667\text{ ft}\cdot\text{lb}}$  
> > (b) $\boxed{0.21\text{ N}\cdot\text{m}}$  
> > (c) $\boxed{401.51\text{ mm}}$

### 4.2 Pumping liquids out of tanks

Each thin horizontal layer of liquid of cross-sectional area $A(y)$ and thickness $dy$ has volume $dV = A(y)\,dy$ and weight $dW_{\text{wt}} = \gamma\,A(y)\,dy$, where $\gamma = \rho g$ is the **specific weight** of the liquid. Lifting that single layer from height $y$ to the discharge level $y_{\text{out}}$ requires work $dW = \gamma\,A(y)\,(y_{\text{out}} - y)\,dy$ *(Capote & Mandawe pp. 211–216)*.[^mandawe-gamma]

> [!info] Work done pumping liquid from a tank
> - **Slice integration:** for a tank filled from $y = a$ to $y = b$ and discharged at height $y_{\text{out}} \ge b$:
> $$W = \gamma \int_a^b A(y)\,(y_{\text{out}} - y)\,dy$$
> - **Centroid shortcut (exact for any tank shape):**
> $$W = \gamma\,V_{\text{liq}}\,\bar{d}$$
> where $V_{\text{liq}}$ is the total volume of liquid pumped and $\bar{d} = y_{\text{out}} - \bar{y}$ is the vertical distance from the liquid's **center of gravity** to the discharge point.
> - **Standard specific weights:** water $\gamma_w = 9810\text{ N/m}^3 = 9.81\text{ kN/m}^3$ ($\rho_w = 1000\text{ kg/m}^3$), or $\gamma_w = 62.4\text{ lb/ft}^3$ ($1\text{ short ton} = 2000\text{ lb}$).

> [!tip] Quick fact
> - **Quick closed forms (discharged at the top rim):**
>   - **Full cylinder** (radius $r$, height $h$): $\bar{d} = h/2 \implies W = \frac{1}{2}\pi\gamma r^2 h^2$ *(Capote & Mandawe p. 213)*.
>   - **Full inverted cone** (top radius $r$, height $h$): $\bar{d} = h/4 \implies W = \frac{1}{12}\pi\gamma r^2 h^2$ *(Capote & Mandawe p. 212)*.
>   - **Full hemisphere** (radius $r$): $\bar{d} = \frac{3}{8}r \implies W = \frac{1}{4}\pi\gamma r^4$ *(Capote & Mandawe pp. 214–215)*.
> - **Warning on partially filled hemispheres:** Capote & Mandawe (p. 216) prints $\bar{y} = \frac{3}{8}\sqrt{2rh - h^2}$ for the centroid of a spherical segment, which is wrong whenever $h \neq r$. Use direct slice integration $\pi\gamma\int_0^h (2ry - y^2)(y_{\text{out}} - y)\,dy$, or the exact spherical-cap centroid distance $\bar{d}_{\text{center}} = \dfrac{3(2r - h)^2}{4(3r - h)}$ below the sphere center.[^mandawe-cap]

![[c2-3-04.png|580]]
*Work setups: (a) spring work equals the area under $F = kx$ between stretches $x_1$ and $x_2$; (b) pumping an inverted cone to $3\text{ m}$ above its rim lifts slice radius $x = \frac{2}{5}y$ through $8 - y$; (c) pumping a partially filled hemisphere lifts slice $x^2 = 2ry - y^2$ through $r - y$.*

> [!example] Worked Example 8. Pumping liquids from cylindrical, conical, and hemispherical tanks
> **(a)** A right circular cylindrical tank of radius $2\text{ m}$ and height $8\text{ m}$ is full of water ($\gamma = 9.81\text{ kN/m}^3$). Find the work done in pumping all the water to the top of the tank *(DAY 13 Lecture #25; Take-Home #24, #75)*.  
> **(b)** A conical tank $5\text{ m}$ high has a top radius of $2\text{ m}$ and is filled with a liquid of density $\rho = 800\text{ kg/m}^3$. How much work is done in discharging all the liquid at a point $3\text{ m}$ above the top of the tank *(DAY 13 Lecture #24; Take-Home #74)*?  
> **(c)** A hemispherical tank of radius $6\text{ ft}$ is filled with water ($\gamma = 62.4\text{ lb/ft}^3$) to a depth of $4\text{ ft}$. Find the work done in pumping the water to the top of the tank in $\text{ft}\cdot\text{tons}$ *(DAY 13 Take-Home #1)*.
>
> **Basis.** Place $y = 0$ at the tank bottom, convert $\rho$ to $\gamma = \rho g$ with $g = 9.81\text{ m/s}^2$, integrate horizontal circular slices $dV = \pi x^2\,dy$, and convert $\text{ft}\cdot\text{lb}$ to $\text{ft}\cdot\text{tons}$ using $1\text{ ton} = 2000\text{ lb}$.
>
> **(a) Full cylindrical tank ($r = 2\text{ m}$, $h = 8\text{ m}$):**
> Slice radius is constant $x = 2\text{ m}$, lift distance is $8 - y$:
> $$W = (9.81\text{ kN/m}^3)\pi(2\text{ m})^2 \int_{0}^{8} (8 - y)\,dy$$
> $$W = 39.24\pi \left[8y - \frac{y^2}{2}\right]_{0}^{8} = 39.24\pi(64 - 32) = 1255.68\pi \approx 3944.84\text{ kN}\cdot\text{m}$$
> *(Rounds to $3945\text{ kN}\cdot\text{m}$. Centroid check: $V = 32\pi\text{ m}^3$, $\bar{d} = 4\text{ m}$, $W = 9.81(32\pi)(4) = 3944.84\text{ kN}\cdot\text{m}$.)*
>
> **(b) Inverted conical tank ($R = 2\text{ m}$, $H = 5\text{ m}$, discharge $3\text{ m}$ above top):**
> Specific weight: $\gamma = \rho g = (800\text{ kg/m}^3)(9.81\text{ m/s}^2) = 7848\text{ N/m}^3$.
> By similar triangles from the bottom vertex ($y = 0$), slice radius is $x = \dfrac{2}{5}y$. Lift distance to $3\text{ m}$ above the rim is $y_{\text{out}} - y = (5 + 3) - y = 8 - y$:
> $$W = 7848\pi \int_{0}^{5} \left(\frac{2}{5}y\right)^2 (8 - y)\,dy = 7848\pi\left(\frac{4}{25}\right)\int_{0}^{5} (8y^2 - y^3)\,dy$$
> $$W = 1255.68\pi \left[\frac{8y^3}{3} - \frac{y^4}{4}\right]_{0}^{5} = 1255.68\pi \left(\frac{1000}{3} - \frac{625}{4}\right) = 1255.68\pi\left(\frac{2125}{12}\right) \approx 698{,}565\text{ N}\cdot\text{m}$$
> *(Centroid check: $V = \frac{1}{3}\pi(2)^2(5) = \frac{20\pi}{3}\text{ m}^3$, centroid is $5/4 = 1.25\text{ m}$ below the rim so $\bar{d} = 1.25 + 3 = 4.25\text{ m}$, and $W = 7848\left(\frac{20\pi}{3}\right)(4.25) = 698{,}565\text{ N}\cdot\text{m}$.)*
>
> **(c) Partially filled hemispherical tank ($r = 6\text{ ft}$, depth $h = 4\text{ ft}$):**
> Circle equation centered at $(0, 6)$ gives $x^2 + (6 - y)^2 = 6^2 \implies x^2 = 12y - y^2$. For $y \in [0, 4]$, lift distance to the rim ($y = 6$) is $6 - y$:
> $$W = 62.4\pi \int_{0}^{4} (12y - y^2)(6 - y)\,dy = 62.4\pi \int_{0}^{4} (72y - 18y^2 + y^3)\,dy$$
> $$W = 62.4\pi \left[36y^2 - 6y^3 + \frac{y^4}{4}\right]_{0}^{4} = 62.4\pi(576 - 384 + 64) = 62.4\pi(256) \approx 50{,}185.1\text{ ft}\cdot\text{lb}$$
> Convert to $\text{ft}\cdot\text{tons}$:
> $$W = \frac{50{,}185.1\text{ ft}\cdot\text{lb}}{2000\text{ lb/ton}} \approx 25.09\text{ ft}\cdot\text{tons}\; (\approx 25.1\text{ ft}\cdot\text{tons})$$
>
> > [!success] Answer
> > (a) $\boxed{3945\text{ kN}\cdot\text{m}}$  
> > (b) $\boxed{698{,}565\text{ N}\cdot\text{m}}$  
> > (c) $\boxed{25.1\text{ ft}\cdot\text{tons}}$

### 4.3 Lifting cables, chains, and variable-mass loads

When a hanging rope or cable of linear weight density $w$ ($\text{lb/ft}$ or $\text{kgf/m}$) is wound up, the suspended length shrinks continuously, so the required upward force $F(y)$ decreases as the lift proceeds. Likewise, a leaking bucket or sack loses weight as a function of elevation $y$.

> [!info] Work done lifting a cable or variable-mass load
> - **Cable of linear weight $w$ with hanging length $L(y)$ and attached end load $P$:**
> $$W = \int_{y_1}^{y_2} [P + w\,L(y)]\,dy$$
> - **Leaking load with weight $w(y)$ at elevation $y$:**
> $$W = \int_0^H w(y)\,dy$$

> [!tip] Quick fact
> - **"First $d$ meters" vs. "last $d$ meters":** winding up the **first** $20\text{ m}$ of a $60\text{ m}$ cable reduces the hanging length from $60\text{ m}$ down to $40\text{ m}$ (average cable length $50\text{ m}$). Winding up the **last** $20\text{ m}$ pulls the remaining $20\text{ m}$ down to $0\text{ m}$ (average cable length $10\text{ m}$). Read the wording carefully!
> - **Gravitational units on Philippine board problems:** when linear density is written as $\text{kg/m}$ and answers are in $\text{kg}\cdot\text{m}$ ($\text{kgf}\cdot\text{m}$), do **not** multiply by $9.81$; if answers are in $\text{J}$ or $\text{N}\cdot\text{m}$, multiply by $g = 9.81\text{ m/s}^2$.

> [!example] Worked Example 9. Lifting cables and variable-mass loads
> **(a)** A $60\text{ m}$ cable weighing $4\text{ kg/m}$ has a $500\text{ kg}$ weight attached at its end. How much work is done in winding up the **last $20\text{ m}$** of the cable *(DAY 13 Lecture #21; Take-Home #14, #71)*?  
> **(b)** A $5\text{ lb}$ monkey climbs a $20\text{ ft}$ hanging rope weighing $0.3\text{ lb/ft}$ and carries the rope up with it to the top. How much work has it done *(DAY 13 Lecture #22; Take-Home #72)*?[^th72-dup]  
> **(c)** A small hole in a $50\text{ kg}$ sack of rice leaks while the sack is lifted vertically $10\text{ m}$. If the weight loss is proportional to the cube root of the distance traversed and total loss is $16\text{ kg}$, find the work done in $\text{kg}\cdot\text{m}$ *(DAY 13 Lecture #23; Take-Home #73)*.
>
> **Basis.** Integrate the instantaneous suspended weight $F(y)$ over the active lift interval in $\text{kgf}\cdot\text{m}$ or $\text{ft}\cdot\text{lb}$.
>
> **(a) Winding up the last $20\text{ m}$ of the cable:**
> During the last $20\text{ m}$, the remaining hanging length $L$ drops from $20\text{ m}$ to $0\text{ m}$ (equivalently $x$ wound from $0$ to $20\text{ m}$ with hanging length $20 - x$):
> $$W = \int_{0}^{20} [500 + 4(20 - x)]\,dx = \int_{0}^{20} (580 - 4x)\,dx$$
> $$W = \left[580x - 2x^2\right]_{0}^{20} = 11{,}600 - 800 = 10{,}800\text{ kg}\cdot\text{m}$$
>
> **(b) Monkey climbing a $20\text{ ft}$ rope while carrying it up:**
> The monkey raises its own $5\text{ lb}$ weight through $20\text{ ft}$ ($W_{\text{monkey}} = 5 \times 20 = 100\text{ ft}\cdot\text{lb}$).
> Each rope element $0.3\,ds$ at height $s \in [0, 20]$ above the bottom rises $(20 - s)\text{ ft}$ to the top:
> $$W_{\text{rope}} = \int_{0}^{20} 0.3(20 - s)\,ds = 0.3\left[20s - \frac{s^2}{2}\right]_{0}^{20} = 0.3(200) = 60\text{ ft}\cdot\text{lb}$$
> $$W_{\text{total}} = 100 + 60 = 160\text{ ft}\cdot\text{lb}$$
>
> **(c) Leaking $50\text{ kg}$ rice sack lifted $10\text{ m}$:**
> Model the weight at elevation $y \in [0, 10]$ as $w(y) = 50 - k y^{1/3}$. At $y = 10\text{ m}$, the total loss is $k(10^{1/3}) = 16\text{ kg}$, so $k = \dfrac{16}{10^{1/3}}$:
> $$W = \int_{0}^{10} \left(50 - \frac{16}{10^{1/3}}y^{1/3}\right) dy = \left[50y - \frac{16}{10^{1/3}}\cdot\frac{3}{4}y^{4/3}\right]_{0}^{10}$$
> $$W = 50(10) - 12\left(\frac{10^{4/3}}{10^{1/3}}\right) = 500 - 12(10) = 500 - 120 = 380\text{ kg}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $\boxed{10{,}800\text{ kg}\cdot\text{m}}$  
> > (b) $\boxed{160\text{ ft}\cdot\text{lb}}$  
> > (c) $\boxed{380\text{ kg}\cdot\text{m}}$

---

## 5. Hydrostatic fluid pressure and force on submerged plates

### 5.1 Pressure-depth law, strip integration, and the centroid shortcut

In a stationary incompressible liquid of specific weight $\gamma$, gauge pressure at depth $h$ below the free surface is $p = \gamma h$ (Pascal's law). Because pressure increases linearly with depth, the force on a submerged **vertical** plate is obtained by slicing the plate into horizontal strips of uniform depth $h(y)$ and width $w(y)$.

> [!info] Hydrostatic force on a submerged plane plate
> - **Horizontal strip integral (vertical plate):**
> $$F = \int_a^b \gamma\,h(y)\,w(y)\,dy$$
> - **Inclined plate at angle $\theta$ from the horizontal** (strip along slant coordinate $s$, depth $h(s) = s\sin\theta$):
> $$F = \int_a^b \gamma\,(s\sin\theta)\,w(s)\,ds$$
> - **Centroid shortcut (valid for any flat submerged plate at any orientation):**
> $$F = \gamma\,\bar{h}\,A$$
> where $A$ is the total area of the submerged face and $\bar{h}$ is the **vertical depth of the plate's centroid** below the free liquid surface.

> [!tip] Quick fact
> - **Why $F = \gamma \bar{h} A$ works:** by definition of the centroid, $\int h\,dA = \bar{h} A$, so $\int \gamma h\,dA = \gamma \bar{h} A$. Whenever you already know the plate's area $A$ and centroid depth $\bar{h}$ (rectangles, triangles, circles, semicircles), use $F = \gamma \bar{h} A$ directly to solve in under 30 seconds.
> - **Check triangle orientation:** for a triangle of altitude $H$ submerged vertically with its **base at the surface**, $\bar{h} = \frac{1}{3}H$; with its **vertex at the surface and base at depth $H$**, $\bar{h} = \frac{2}{3}H$.

![[c2-3-05.png|560]]
*Hydrostatic force on vertical submerged faces: (a) right triangle with base at the water surface, giving centroid depth $\bar{h} = 1\text{ m}$; (b) parabolic trough end plate ($y = x^2/4$) using horizontal strips of width $2x = 4\sqrt{y}$ at depth $4 - y$.*

> [!example] Worked Example 10. Hydrostatic force on rectangular, triangular, circular, and parabolic plates
> **(a)** Find the hydrostatic force on a $1.5\text{ m} \times 3\text{ m}$ vertical rectangular gate whose centroid is $0.75\text{ m}$ below the water surface *(DAY 13 Lecture #30; Take-Home #80)*.  
> **(b)** Find the force on one face of a right triangle of base $4\text{ m}$ and altitude $3\text{ m}$, submerged vertically with the $4\text{ m}$ side at the water surface *(DAY 13 Lecture #31; Take-Home #6, #81)*.  
> **(c)** A circular water main $4\text{ m}$ in diameter is closed by a vertical bulkhead whose center is $40\text{ m}$ below the water surface. Find the total force on the bulkhead *(DAY 13 Take-Home #22)*.  
> **(d)** The cross-section of a trough is a parabolic segment $8\text{ ft}$ wide at the top and $4\text{ ft}$ deep. If the trough is full of liquid weighing $45\text{ lb/ft}^3$, find the total force on one end *(DAY 13 Lecture #32; Take-Home #82)*.
>
> **Basis.** Use $\gamma_w = 9.81\text{ kN/m}^3$ for water in (a)–(c), apply $F = \gamma \bar{h} A$ where the centroid is known by geometry, and integrate horizontal strips in (d) (also verifying via parabolic centroid).
>
> **(a) Rectangular gate ($1.5\text{ m} \times 3\text{ m}$, $\bar{h} = 0.75\text{ m}$):**
> $$A = (1.5\text{ m})(3\text{ m}) = 4.5\text{ m}^2$$
> $$F = \gamma_w \bar{h} A = (9.81\text{ kN/m}^3)(0.75\text{ m})(4.5\text{ m}^2) = 33.11\text{ kN}\; (\approx 33\text{ kN})$$
>
> **(b) Right triangular plate ($b = 4\text{ m}$ at surface, $H = 3\text{ m}$ vertical):**
> Area $A = \frac{1}{2}(4\text{ m})(3\text{ m}) = 6\text{ m}^2$. Since the base sits on the surface, the centroid lies $\bar{h} = \frac{1}{3}H = \frac{1}{3}(3\text{ m}) = 1\text{ m}$ below the surface:
> $$F = (9.81\text{ kN/m}^3)(1\text{ m})(6\text{ m}^2) = 58.86\text{ kN}$$
>
> **(c) Circular bulkhead ($D = 4\text{ m} \implies r = 2\text{ m}$, $\bar{h} = 40\text{ m}$):**
> $$A = \pi(2\text{ m})^2 = 4\pi\text{ m}^2$$
> $$F = (9.81\text{ kN/m}^3)(40\text{ m})(4\pi\text{ m}^2) = 1569.6\pi \approx 4931.04\text{ kN}$$
>
> **(d) Parabolic trough end ($8\text{ ft}$ wide, $4\text{ ft}$ deep, $\gamma = 45\text{ lb/ft}^3$):**
> Place the vertex at $(0, 0)$ opening upward: $x^2 = 4py$. Passing through $(4, 4)$ gives $16 = 4p(4) \implies 4p = 4$, so $y = x^2/4$ and $x = 2\sqrt{y}$.
> A horizontal strip at height $y \in [0, 4]$ has width $w(y) = 2x = 4\sqrt{y}$ and depth $h(y) = 4 - y$:
> $$F = 45 \int_{0}^{4} (4 - y)\left(4\sqrt{y}\right) dy = 180 \int_{0}^{4} \left(4y^{1/2} - y^{3/2}\right) dy$$
> $$F = 180\left[\frac{8}{3}y^{3/2} - \frac{2}{5}y^{5/2}\right]_{0}^{4} = 180\left(\frac{8}{3}(8) - \frac{2}{5}(32)\right) = 180\left(\frac{64}{3} - \frac{64}{5}\right) = 180\left(\frac{128}{15}\right) = 1536\text{ lb}$$
> *(Centroid check: parabolic segment area is $A = \frac{2}{3}bh = \frac{2}{3}(8)(4) = \frac{64}{3}\text{ ft}^2$, and its centroid sits $\bar{h} = \frac{2}{5}(4) = 1.6\text{ ft}$ below the flat top; thus $F = 45(1.6)(64/3) = 1536\text{ lb}$.)*
>
> > [!success] Answer
> > (a) $\boxed{33.11\text{ kN}}$  
> > (b) $\boxed{58.86\text{ kN}}$  
> > (c) $\boxed{4931\text{ kN}}$  
> > (d) $\boxed{1536\text{ lb}}$

---

## 6. Centroids, Theorems of Pappus-Guldinus, and moments of inertia

### 6.1 Centroids of plane areas and solids of revolution

The centroid $(\bar{x}, \bar{y})$ is the geometric balance point of a homogeneous region or solid, found by dividing the first moment by the total measure ($A$ or $V$) *(Capote & Mandawe p. 216)* (Varignon's theorem for moments, *DAY 13 Take-Home #46*).

> [!info] Centroids of plane areas and solids of revolution
> - **Plane area $A$** (element strip centroid $(x_c, y_c)$):
> $$\bar{x} = \frac{M_y}{A} = \frac{\int x_c\,dA}{A}, \qquad \bar{y} = \frac{M_x}{A} = \frac{\int y_c\,dA}{A}$$
> For a vertical strip ($dA = (y_U - y_L)\,dx$): $x_c = x$ and $y_c = \frac{1}{2}(y_U + y_L)$.
> - **Solid of revolution** (uniform density, revolved about the $y$-axis): by symmetry $\bar{x} = 0$, and:
> $$\bar{y} = \frac{\int y_c\,dV}{V}$$
> *(For a cylindrical shell slice about the $y$-axis: $dV = 2\pi x\,y\,dx$ and $y_c = y/2$. For a horizontal disk slice about the $y$-axis: $dV = \pi x^2\,dy$ and $y_c = y$.)*

> [!tip] Quick fact
> - **Symmetry comes first:** any axis of symmetry of a region or solid automatically contains its centroid. Before integrating, check whether $\bar{x} = 0$ or $\bar{y} = 0$ (or $\bar{x} = \bar{y}$ on $x^2 = ky$ vs. $y^2 = kx$) by symmetry.
> - **Standard board centroids (from flat base):** rectangle $h/2$; triangle $h/3$; semicircle $\frac{4r}{3\pi}$; parabolic spandrel $A = \frac{1}{3}bh$ ($\bar{x} = \frac{3}{4}b$, $\bar{y} = \frac{3}{10}h$); parabolic segment $A = \frac{2}{3}bh$ ($\bar{y} = \frac{3}{5}h$ from vertex, $\frac{2}{5}h$ from chord).

### 6.2 Theorems of Pappus-Guldinus

When a plane arc or plane region revolves completely ($2\pi$ radians) about a **non-intersecting** line in its plane, its surface area or volume depends only on the curve length (or area) and the circular path length $2\pi\bar{r}$ traveled by its centroid *(Capote & Mandawe p. 219; DAY 13 Take-Home #48, #50, #99)*.[^pappus-fruit]

> [!info] First and Second Theorems of Pappus-Guldinus
> - **First Proposition of Pappus (Surface Area):**
> $$S = 2\pi\,\bar{r}\,L$$
> where $L$ is the total length of the generating plane curve and $\bar{r}$ is the perpendicular distance from the curve's centroid to the axis of revolution.
> - **Second Proposition of Pappus (Volume):**
> $$V = 2\pi\,\bar{r}\,A$$
> where $A$ is the generating plane area and $\bar{r}$ is the perpendicular distance from the area's centroid to the axis of revolution.
> - **Distance from centroid $(x_0, y_0)$ to an oblique axis $Ax + By + C = 0$:**
> $$\bar{r} = d = \frac{|Ax_0 + By_0 + C|}{\sqrt{A^2 + B^2}}$$

> [!tip] Quick fact
> - **Total vs. lateral surface area of a revolved closed polygon:** when revolving a rectangle of sides $a \times b$ about side $a$ *(DAY 13 Lecture #7)*, rotating the entire perimeter gives $S_{\text{total}} = 2\pi b(a + b)$ (including both circular end caps), which matches the board key $42\pi\text{ cm}^2$ for $4\text{ cm} \times 3\text{ cm}$ about the $4\text{ cm}$ side, whereas rotating only the outer $4\text{ cm}$ edge gives the lateral area $24\pi\text{ cm}^2$.[^lec7-total]
> - **Oblique-axis shortcut:** never tilt axes with rotation matrices to find volume about $Ax + By + C = 0$. Find area $A$ and centroid $(x_0, y_0)$ in standard $xy$-coordinates, compute $d = |Ax_0 + By_0 + C|/\sqrt{A^2 + B^2}$, and multiply $V = 2\pi d A$.

![[c2-3-06.png|580]]
*Centroids, Pappus-Guldinus, and moments of inertia: (a) centroid of a bounded region via vertical strip midpoint $(x, \frac{y_U+y_L}{2})$; (b) Pappus volume via perpendicular distance $d = 6$ from circle center $(2, 3)$ to $3x + 4y = 48$; (c) Parallel-Axis shifts of a triangle from centroidal $\bar{I}_x$ to base and vertex.*

> [!example] Worked Example 11. Centroids and Theorems of Pappus-Guldinus
> **(a)** Find (i) the centroid of the plane area bounded by $y = x^2$ and $y = 2x + 3$ *(DAY 13 Take-Home #85)*, and (ii) the centroid $\bar{y}$ of the solid generated by revolving the area bounded by $y = 4x - x^2$ and $y = 0$ about $x = 0$ *(DAY 13 Lecture #14; Take-Home #64)*.  
> **(b)** Find the volume generated by revolving the triangle with vertices $(1, 1)$, $(2, 4)$, and $(3, 1)$ about the line $2x - 5y = 10$ *(DAY 13 Lecture #12; Take-Home #13, #62)*.  
> **(c)** Find the volume generated by revolving the circle $x^2 + y^2 - 4x - 6y - 12 = 0$ about the line $3x + 4y - 48 = 0$ *(DAY 13 Lecture #13; Take-Home #42, #63)*.  
> **(d)** Find the total surface area generated by revolving a $4\text{ cm} \times 3\text{ cm}$ rectangle about its $4\text{ cm}$ side *(DAY 13 Lecture #7; Take-Home #57)*.
>
> **Basis.** Use strip first moments in (a) and Pappus-Guldinus with exact centroid coordinates and point-to-line distance in (b)–(d).
>
> **(a-i) Centroid of area between $y = 2x + 3$ and $y = x^2$:**
> Intersections: $x^2 = 2x + 3 \implies (x - 3)(x + 1) = 0 \implies x = -1,\; 3$.
> $$A = \int_{-1}^{3} (2x + 3 - x^2)\,dx = \left[x^2 + 3x - \frac{x^3}{3}\right]_{-1}^{3} = 9 - \left(-\frac{5}{3}\right) = \frac{32}{3}$$
> $$M_y = \int_{-1}^{3} x(2x + 3 - x^2)\,dx = \left[\frac{2x^3}{3} + \frac{3x^2}{2} - \frac{x^4}{4}\right]_{-1}^{3} = \frac{45}{4} - \frac{7}{12} = \frac{32}{3} \implies \bar{x} = \frac{32/3}{32/3} = 1$$
> $$M_x = \frac{1}{2}\int_{-1}^{3} \left[(2x + 3)^2 - (x^2)^2\right] dx = \frac{1}{2}\int_{-1}^{3} (4x^2 + 12x + 9 - x^4)\,dx = \frac{1}{2}\left[\frac{4x^3}{3} + 6x^2 + 9x - \frac{x^5}{5}\right]_{-1}^{3} = \frac{544}{15}$$
> $$\bar{y} = \frac{544/15}{32/3} = \frac{17}{5} = 3.4$$
>
> **(a-ii) Centroid of solid from $y = 4x - x^2$ ($x \in [0, 4]$) revolved about $x = 0$:**
> Using cylindrical shells ($dV = 2\pi x y\,dx$, $y_c = y/2$):
> $$V = 2\pi \int_{0}^{4} x(4x - x^2)\,dx = 2\pi\left[\frac{4x^3}{3} - \frac{x^4}{4}\right]_{0}^{4} = 2\pi\left(\frac{256}{3} - 64\right) = \frac{128\pi}{3}$$
> $$\int y_c\,dV = \pi \int_{0}^{4} x(4x - x^2)^2\,dx = \pi \int_{0}^{4} \left(16x^3 - 8x^4 + x^5\right) dx = \pi\left[4x^4 - \frac{8x^5}{5} + \frac{x^6}{6}\right]_{0}^{4} = \frac{1024\pi}{15}$$
> $$\bar{y} = \frac{1024\pi/15}{128\pi/3} = \frac{8}{5}$$
>
> **(b) Triangle $(1, 1), (2, 4), (3, 1)$ about $2x - 5y - 10 = 0$:**
> Base from $(1,1)$ to $(3,1)$ has length $b = 2$ and height $h = 4 - 1 = 3$, so $A = \frac{1}{2}(2)(3) = 3$.
> Triangle centroid: $(\bar{x}, \bar{y}) = \left(\dfrac{1+2+3}{3}, \dfrac{1+4+1}{3}\right) = (2, 2)$.
> Distance to $2x - 5y - 10 = 0$:
> $$d = \frac{|2(2) - 5(2) - 10|}{\sqrt{2^2 + (-5)^2}} = \frac{|-16|}{\sqrt{29}} = \frac{16}{\sqrt{29}} \approx 2.9711$$
> $$V = 2\pi d A = 2\pi\left(\frac{16}{\sqrt{29}}\right)(3) = \frac{96\pi}{\sqrt{29}} \approx 56.00\text{ cu. units}$$
>
> **(c) Circle $x^2 + y^2 - 4x - 6y - 12 = 0$ about $3x + 4y - 48 = 0$:**
> Complete the square: $(x - 2)^2 + (y - 3)^2 = 12 + 4 + 9 = 25 \implies$ center $(2, 3)$, radius $r = 5$, area $A = 25\pi$.
> Distance from $(2, 3)$ to $3x + 4y - 48 = 0$:
> $$d = \frac{|3(2) + 4(3) - 48|}{\sqrt{3^2 + 4^2}} = \frac{|6 + 12 - 48|}{5} = \frac{30}{5} = 6$$
> Because $d = 6 > r = 5$, the axis does not intersect the circle (torus):
> $$V = 2\pi d A = 2\pi(6)(25\pi) = 300\pi^2 \approx 2960.88\text{ cu. units}$$
>
> **(d) Surface area of $4\text{ cm} \times 3\text{ cm}$ rectangle revolved about the $4\text{ cm}$ side:**
> The outer perimeter of the rectangle consists of one $4\text{ cm}$ edge at $\bar{r}_1 = 3\text{ cm}$ and two $3\text{ cm}$ end edges each with centroid at $\bar{r}_2 = 1.5\text{ cm}$:
> $$S = 2\pi\left[(4)(3) + 2(3)(1.5)\right] = 2\pi(12 + 9) = 42\pi\text{ cm}^2$$
>
> > [!success] Answer
> > (a) $\boxed{(1, 17/5)}$; solid centroid $\boxed{\bar{y} = 8/5}$  
> > (b) $\boxed{\dfrac{96\pi}{\sqrt{29}} \approx 56.00\text{ cu. units}}$  
> > (c) $\boxed{300\pi^2\text{ cu. units}}$  
> > (d) $\boxed{42\pi\text{ cm}^2}$

### 6.3 Moments of inertia, Parallel-Axis Theorem, and radius of gyration

The **second moment of area** (area moment of inertia) measures how area is distributed relative to an axis and governs beam bending stiffness and column buckling.

> [!info] Second moments of area, Parallel-Axis Theorem, and radius of gyration
> - **Definitions (double-integral form):**
> $$I_x = \int y^2\,dA, \qquad I_y = \int x^2\,dA, \qquad J_0 = I_x + I_y = \int (x^2 + y^2)\,dA$$
> - **Single-strip formulas (strip touching the coordinate axis, $0 \le y \le y(x)$ or $0 \le x \le x(y)$):**
>   - **Vertical strip ($dx$):** $dI_x = \dfrac{1}{3}y^3\,dx$, $\;dI_y = x^2 y\,dx$ (for $y$ from $0$ to $y$).
>   - **Horizontal strip ($dy$):** $dI_x = y^2 x\,dy$, $\;dI_y = \dfrac{1}{3}x^3\,dy$ (for $x$ from $0$ to $x$).
> - **Parallel-Axis Theorem (Steiner's Theorem):** for an axis parallel to a **centroidal** axis at perpendicular distance $d$:
> $$I = \bar{I} + A d^2$$
> - **Radius of gyration ($k$):**
> $$k = \sqrt{\frac{I}{A}}$$

> [!tip] Quick fact
> - **Single-strip inertia trap:** Capote & Mandawe (p. 217) prints $I_x = \int y_c^2\,dA$ alongside a **vertical** strip diagram. That formula is wrong for a vertical strip: by the Parallel-Axis Theorem, a vertical rectangle of height $y$ and width $dx$ has $\bar{I}_x = \frac{1}{12}y^3\,dx$ plus $A(y/2)^2 = \frac{1}{4}y^3\,dx$; their sum is $dI_x = \frac{1}{3}y^3\,dx$ (not $y_c^2\,dA = \frac{1}{4}y^3\,dx$). Use $dI_x = y^2\,dA$ **only** with a horizontal strip (parallel to the $x$-axis), and $dI_y = x^2\,dA$ **only** with a vertical strip (parallel to the $y$-axis).[^mandawe-ix]
> - **Standard centroidal and base inertias:**
>   - **Rectangle ($b \times h$):** $\bar{I}_x = \dfrac{bh^3}{12}$, $\;I_{\text{base}} = \dfrac{bh^3}{3}$.
>   - **Triangle (base $b$, height $h$):** $\bar{I}_x = \dfrac{bh^3}{36}$, $\;I_{\text{base}} = \dfrac{bh^3}{12}$, $\;I_{\text{vertex}} = \dfrac{bh^3}{4}$.
>   - **Circle (radius $r$):** $\bar{I}_x = \bar{I}_y = \dfrac{\pi r^4}{4}$, $\;\bar{J}_0 = \dfrac{\pi r^4}{2}$, $\;I_{\text{tangent}} = \dfrac{5\pi r^4}{4}$.

> [!example] Worked Example 12. Moments of inertia, Parallel-Axis Theorem, and strip integration
> **(a)** A triangle has base $b = 10\text{ cm}$ and altitude $h = 16.2\text{ cm}$. Find its moment of inertia (i) about its centroidal axis parallel to the base *(DAY 13 Lecture #15; Take-Home #65)*,[^lec15-axis] (ii) about its base *(DAY 13 Lecture #16; Take-Home #66)*, (iii) about a line through its vertex parallel to the base *(DAY 13 Lecture #17; Take-Home #67)*, and (iv) its centroidal radius of gyration $k_c$.  
> **(b)** Find the moment of inertia of a circle of radius $r = 5\text{ cm}$ with respect to a tangent line *(DAY 13 Lecture #18; Take-Home #68)*.  
> **(c)** Find $I_x$ of the area bounded by $x^2 = 4y$, $x = -4$, and the $x$-axis *(DAY 13 Lecture #19; Take-Home #11, #69)*, and $I_y$ of the first-quadrant area bounded by $y^2 = 8x$, $x = 2$, and the $x$-axis *(DAY 13 Lecture #20; Take-Home #70)*.
>
> **Basis.** Apply the Parallel-Axis Theorem $I = \bar{I} + A d^2$ always relative to the **centroidal** axis $\bar{I}$ in (a)–(b), and integrate $dI_x = \frac{1}{3}y^3\,dx$ and $dI_y = x^2 y\,dx$ in (c).
>
> **(a) Triangle ($b = 10\text{ cm}$, $h = 16.2\text{ cm}$, $A = \frac{1}{2}(10)(16.2) = 81\text{ cm}^2$):**
> (i) Centroidal axis parallel to base:
> $$\bar{I}_x = \frac{bh^3}{36} = \frac{(10\text{ cm})(16.2\text{ cm})^3}{36} = \frac{42{,}515.28}{36} = 1180.98\text{ cm}^4\; (\approx 1181\text{ cm}^4)$$
> (ii) Base axis ($d_1 = h/3 = 5.4\text{ cm}$ from centroid):
> $$I_{\text{base}} = \bar{I}_x + A\left(\frac{h}{3}\right)^2 = \frac{bh^3}{36} + \frac{bh}{2}\cdot\frac{h^2}{9} = \frac{bh^3}{12} = \frac{(10)(16.2)^3}{12} = 3542.94\text{ cm}^4\; (\approx 3543\text{ cm}^4)$$
> (iii) Vertex axis parallel to base ($d_2 = 2h/3$ from centroid):
> $$I_{\text{vertex}} = \bar{I}_x + A\left(\frac{2h}{3}\right)^2 = \frac{bh^3}{36} + \frac{bh}{2}\cdot\frac{4h^2}{9} = \frac{bh^3}{4} = \frac{(10)(16.2)^3}{4} = 10{,}628.82\text{ cm}^4$$
> (iv) Centroidal radius of gyration:
> $$k_c = \sqrt{\frac{\bar{I}_x}{A}} = \sqrt{\frac{1180.98\text{ cm}^4}{81\text{ cm}^2}} = \sqrt{14.58} \approx 3.818\text{ cm}$$
>
> **(b) Circle ($r = 5\text{ cm}$) about a tangent line ($d = r = 5\text{ cm}$):**
> $$I_{\text{tangent}} = \bar{I} + A r^2 = \frac{\pi r^4}{4} + (\pi r^2)r^2 = \frac{5}{4}\pi r^4$$
> $$I_{\text{tangent}} = \frac{5}{4}\pi (5\text{ cm})^4 = \frac{3125\pi}{4} \approx 2454.37\text{ cm}^4$$
>
> **(c) Strip integration for $I_x$ and $I_y$:**
> - $I_x$ of $x^2 = 4y$, $x = -4$, $y = 0$: on $x \in [-4, 0]$, $y = x^2/4$. Using vertical strips touching the $x$-axis ($dI_x = \frac{1}{3}y^3\,dx$):
> $$I_x = \int_{-4}^{0} \frac{1}{3}\left(\frac{x^2}{4}\right)^3 dx = \frac{1}{192}\int_{-4}^{0} x^6\,dx = \frac{1}{192}\left[\frac{x^7}{7}\right]_{-4}^{0} = \frac{4^7}{192 \cdot 7} = \frac{16{,}384}{1344} = \frac{256}{21} \approx 12.1905$$
> - $I_y$ of $y^2 = 8x$, $x = 2$, $y = 0$ (first quadrant): on $x \in [0, 2]$, $y = \sqrt{8x}$. Using vertical strips parallel to the $y$-axis ($dI_y = x^2 y\,dx$):
> $$I_y = \int_{0}^{2} x^2\sqrt{8x}\,dx = 2\sqrt{2}\int_{0}^{2} x^{5/2}\,dx = 2\sqrt{2}\left[\frac{2}{7}x^{7/2}\right]_{0}^{2} = \frac{4\sqrt{2}}{7}(8\sqrt{2}) = \frac{64}{7} \approx 9.1429$$
>
> > [!success] Answer
> > (a) $\bar{I}_x = \boxed{1181\text{ cm}^4}$, $\;I_{\text{base}} = \boxed{3543\text{ cm}^4}$, $\;I_{\text{vertex}} = \boxed{\dfrac{bh^3}{4} = 10{,}629\text{ cm}^4}$, $\;k_c = \boxed{3.82\text{ cm}}$  
> > (b) $\boxed{2454.37\text{ cm}^4}$  
> > (c) $I_x = \boxed{\dfrac{256}{21} \approx 12.19}$; $\;I_y = \boxed{\dfrac{64}{7} \approx 9.143}$

---

## 7. Self-checks

> [!question]- 1. Why is $\int_0^{2\pi} \sin x\,dx = 0$ wrong when a problem asks for the "total area bounded by $y = \sin x$ and $y = 0$ on $[0, 2\pi]$"?
> > [!success]- Answer
> > The definite integral measures **net signed area**, so the positive arch on $[0, \pi]$ ($+2$) cancels the negative arch on $[\pi, 2\pi]$ ($-2$). Geometric area requires integrating $|\sin x|$ by splitting at $x = \pi$; the sum is $2 + 2 = 4$ sq. units.

> [!question]- 2. If you revolve the region between $y = x^2$ and $y = x$ on $[0, 1]$ about the $x$-axis, why does $\pi\int_0^1 (x - x^2)^2\,dx$ give the wrong volume?
> > [!success]- Answer
> > Because $(R - r)^2 \neq R^2 - r^2$. Each slice is an annulus (washer) of area $\pi(R^2 - r^2) = \pi(x^2 - x^4)$, whose integral is $2\pi/15$, whereas $\pi(x - x^2)^2$ revolves the height as a solid disk and returns $\pi/30$ (off by a factor of $4$).

> [!question]- 3. When finding the surface area of $y = x^2$ from $x = 0$ to $x = \sqrt{2}$ revolved about the $y$-axis, why is $2\pi\int_0^{\sqrt{2}} x\,dx$ wrong even though the curve is integrated in $x$?
> > [!success]- Answer
> > A surface band uses the **arc-length differential** $ds = \sqrt{1 + (y')^2}\,dx$, not $dx$. Dropping $\sqrt{1 + 4x^2}$ replaces the sloped frustum band with a flat ring projection and gives $2\pi$, instead of $\frac{13\pi}{3} \approx 13.61$.

> [!question]- 4. A spring has natural length $10\text{ in}$ and requires $10\text{ lb}$ per inch of stretch. Why is the work to stretch it from $13\text{ in}$ to $15\text{ in}$ equal to $\frac{1}{2}(10)(5^2 - 3^2)$, not $\frac{1}{2}(10)(5 - 3)^2$?
> > [!success]- Answer
> > The spring is already under a $30\text{ lb}$ tension at $13\text{ in}$ ($x_1 = 3\text{ in}$) and rises linearly to $50\text{ lb}$ at $15\text{ in}$ ($x_2 = 5\text{ in}$). The work is the trapezoidal area under $F = 10x$ from $3$ to $5$, which is $\frac{30 + 50}{2}(2) = 80\text{ in}\cdot\text{lb}$, whereas $\frac{1}{2}(10)(2)^2 = 20\text{ in}\cdot\text{lb}$ assumes the spring started from zero force at $13\text{ in}$.

> [!question]- 5. In pumping water out of a partially filled hemispherical tank ($r = 6\text{ ft}$, depth $h = 4\text{ ft}$), why does Capote & Mandawe's formula $\bar{y} = \frac{3}{8}\sqrt{2rh - h^2}$ fail?
> > [!success]- Answer
> > That radical matches the exact centroid distance $\frac{3}{8}r$ only when $h = r$ (a full hemisphere). For $h = 4\text{ ft}$ and $r = 6\text{ ft}$, $\frac{3}{8}\sqrt{32} \approx 2.12\text{ ft}$, whereas the true spherical-cap centroid distance below the sphere center is $\frac{3(2r-h)^2}{4(3r-h)} = \frac{192}{56} \approx 3.43\text{ ft}$. Slice integration $\pi\gamma\int_0^h (2ry - y^2)(r - y)\,dy$ gives the exact work without relying on memorized cap centroids.

> [!question]- 6. Why can a vertical strip $dA = y\,dx$ be used in $I_y = \int x^2\,dA$ directly, whereas in $I_x$ it requires $dI_x = \frac{1}{3}y^3\,dx$ instead of $y_c^2\,dA$?
> > [!success]- Answer
> > Every point on a thin vertical strip sits at practically the same $x$, so its centroidal inertia about a vertical axis through itself is negligible ($O(dx^3)$). With respect to the $x$-axis, the strip spans from $0$ to $y$, so its own centroidal inertia $\bar{I}_x = \frac{1}{12}y^3\,dx$ is finite and combines with $A(y/2)^2$ to give $\frac{1}{3}y^3\,dx$.

> [!question]- 7. A student shifts a moment of inertia from a triangle's base ($I_{\text{base}} = bh^3/12$) to its parallel vertex line ($d = h$) by writing $I_{\text{vertex}} = I_{\text{base}} + A h^2$. Why is the resulting $\frac{7}{12}bh^3$ wrong?
> > [!success]- Answer
> > The Parallel-Axis Theorem $I = \bar{I} + Ad^2$ **must start from the centroidal axis $\bar{I}$**, never from a non-centroidal axis like the base. Starting from $\bar{I} = bh^3/36$ with $d = 2h/3$ gives $I_{\text{vertex}} = \frac{bh^3}{36} + \frac{bh}{2}\left(\frac{4h^2}{9}\right) = \frac{bh^3}{4}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Plane area between two curves ($dx$ vs. $dy$)
- **Spot it:** "area bounded by [curve 1] and [curve 2]" or "area under $y = f(x)$ between $y = c$ and $y = d$".
- **3-Minute Steps:**
  1. Solve the two curve equations simultaneously to get intersection limits.
  2. Pick $dx$ if both equations solve cleanly for $y(x)$ and one curve stays on top; pick $dy$ if both solve cleanly for $x(y)$ (such as $x = y^2$ and $x = y + 2$).
  3. Integrate $\int (y_U - y_L)\,dx$ or $\int (x_R - x_L)\,dy$ (split at any zeros if asked for total geometric area bounded by the $x$-axis).
- **Traps & conventions:** forgetting to split sign changes (such as $\sin x$ on $[0, 2\pi]$); subtracting lower minus upper and getting a negative area.
- **Sanity check:** check that the bounding integrand is $\ge 0$ at the midpoint of the interval, and compare against a bounding triangle/rectangle area.

### Pattern 2: Volume of revolution (Disk, Washer, Shell, and Shifted Axes)
- **Spot it:** "volume generated when [region] is rotated/revolved about [axis $x = k$, $y = k$, $x$-axis, or $y$-axis]".
- **3-Minute Steps:**
  1. Choose strip orientation: **$\parallel$ axis $\implies$ Shell ($2\pi\int r\,h\,du$)**; **$\perp$ axis $\implies$ Disk/Washer ($\pi\int (R^2 - r^2)\,du$)**. Pick whichever keeps a single integral without solving awkward inverse functions.
  2. Write each radius positively as `(larger coord) - (smaller coord)` relative to the axis line.
  3. Evaluate the polynomial or integration-by-parts definite integral cleanly.
- **Traps & conventions:** computing $\pi(R - r)^2$ instead of $\pi(R^2 - r^2)$; substituting $r = x$ when the axis is $x = -2$ or $x = 3$; forgetting the factor of $2\pi$ in shells vs. $\pi$ in disks.
- **Sanity check:** estimate the region's area $A$ and centroid distance $\bar{r}$ to the axis and compare $V \approx 2\pi \bar{r} A$ (Pappus check).

### Pattern 3: Arc length and surface area of revolution
- **Spot it:** "arc length", "perimeter of cardioid/curve", or "surface area generated by revolving [arc] about [axis]".
- **3-Minute Steps:**
  1. Differentiate $y'(x)$ (or $x'(y)$ if $r$ is simpler in $y$ or $y'$ blows up) and form $ds = \sqrt{1 + (y')^2}\,dx$.
  2. For arc length, integrate $\int ds$; for surface area, multiply by $2\pi r$ where $r$ is the perpendicular distance to the axis.
  3. Look for $u = 1 + a x^2$ (when $r = x$) or perfect squares under the radical.
- **Traps & conventions:** dropping $\sqrt{1 + (y')^2}$ inside $ds$; rotating a **closed rectangle** about one side (board problems key *total* cylinder surface area $2\pi r h + 2\pi r^2$, not lateral alone); confusing $y = x^2$ about the $x$-axis ($3.81$) with $x = y^2$ about the $x$-axis ($5.33$).
- **Sanity check:** arc length must exceed the straight-line chord $\sqrt{\Delta x^2 + \Delta y^2}$, and surface area of a revolved arc must exceed the frustum lateral area $2\pi \bar{r}\,L_{\text{chord}}$.

### Pattern 4: Work (springs, pumping tanks, and cables)
- **Spot it:** "spring of natural length $L_0$", "pumping water/liquid to [height] above top", or "winding up [cable/rope]".
- **3-Minute Steps:**
  1. **Springs:** compute $k = F/x$ using $x = L - L_0$, then $W = \frac{1}{2}k(x_2^2 - x_1^2)$ (converting $\text{in}\cdot\text{lb} \to \text{ft}\cdot\text{lb}$ by $\div 12$, or $\text{cm} \to \text{m}$).
  2. **Pumping tanks:** if the liquid fills a standard shape (full cylinder, cone, or hemisphere), use $W = \gamma V \bar{d}$ immediately; for partial fills or arbitrary shapes, integrate $\gamma\pi \int x^2(y_{\text{out}} - y)\,dy$.
  3. **Cables:** integrate $\int (P + w L(y))\,dy$ over the actual wound segment ("first" vs. "last").
- **Traps & conventions:** using total spring lengths instead of $L - L_0$; using $\gamma_w = 9.81\text{ kg/m}^3$ instead of $9.81\text{ kN/m}^3$ (or $9810\text{ N/m}^3$); forgetting $1\text{ ton} = 2000\text{ lb}$ for $\text{ft}\cdot\text{tons}$; using Mandawe's wrong spherical-cap $\bar{y}$ formula when $h < r$.
- **Sanity check:** verify $W \approx (\text{total weight of liquid})\times(\text{approximate center lift})$ lies strictly between $(\text{weight})(\text{min lift})$ and $(\text{weight})(\text{max lift})$.

### Pattern 5: Hydrostatic fluid force on submerged plates
- **Spot it:** "submerged vertically", "rectangular gate", "triangular plate", "circular bulkhead", or "parabolic trough".
- **3-Minute Steps:**
  1. Check if the plate's area $A$ and centroid depth $\bar{h}$ are standard geometry (rectangle, triangle, circle, parabola). If yes, compute $F = \gamma \bar{h} A$ directly.
  2. Otherwise set up horizontal strips $F = \gamma \int h(y)\,w(y)\,dy$.
- **Traps & conventions:** measuring $\bar{h}$ from the tank bottom instead of down from the **liquid surface**; using $\bar{h} = \frac{2}{3}H$ when the triangle's base is at the surface ($\bar{h} = \frac{1}{3}H$).
- **Sanity check:** $F$ must equal $\gamma A$ times a depth strictly between $h_{\min}$ and $h_{\max}$.

### Pattern 6: Centroids, Pappus-Guldinus, and moments of inertia
- **Spot it:** "centroid of area/solid", "revolved about oblique line $Ax + By + C = 0$", "moment of inertia about base / vertex / tangent", or "radius of gyration".
- **3-Minute Steps:**
  1. **Pappus:** find $A$ and $(\bar{x}, \bar{y})$, compute $d = |A\bar{x} + B\bar{y} + C|/\sqrt{A^2 + B^2}$, and multiply $V = 2\pi d A$ (or $S = 2\pi d L$).
  2. **Moments of inertia (standard shapes):** start from $\bar{I}$, then apply $I = \bar{I} + Ad^2$.
  3. **Moments of inertia (curves):** use $dI_x = \frac{1}{3}y^3\,dx$ and $dI_y = x^2 y\,dx$ for vertical strips resting on the $x$-axis.
- **Traps & conventions:** applying Parallel-Axis Theorem from a non-centroidal axis; using $y_c^2\,dA$ on a vertical strip for $I_x$; forgetting to complete the square on a general circle equation before finding $(h, k)$ and $r$.
- **Sanity check:** any non-centroidal moment of inertia must exceed $\bar{I}$, and $k = \sqrt{I/A}$ must lie inside the characteristic dimension of the shape (smaller than total height or radius).

---

## Appendix A. Formula sheet

**Plane areas** *(Capote & Mandawe pp. 208–209)*:
- Vertical strip: $A = \int_a^b (y_U - y_L)\,dx$; Horizontal strip: $A = \int_c^d (x_R - x_L)\,dy$ (sq. units).

**Volumes of solids**:
- Disk ($\perp$ axis): $V = \pi \int_a^b [R(u)]^2\,du$; Washer ($\perp$ axis): $V = \pi \int_a^b \left([R(u)]^2 - [r(u)]^2\right) du$ *(Capote & Mandawe pp. 210–211)*.
- Cylindrical Shell ($\parallel$ axis): $V = 2\pi \int_a^b r(u)\,h(u)\,du$ *(Capote & Mandawe p. 210)*.
- Known cross-sections: $V = \int_a^b A(x)\,dx$, with $A_{\text{sq}} = s^2$, $A_{\text{eq. tri}} = \frac{\sqrt{3}}{4}s^2$, $A_{\text{semi}} = \frac{\pi}{8}s^2$ (cu. units).

**Arc length and surface area of revolution** *(Capote & Mandawe pp. 217–218)*:
- Arc length: $s = \int_{x_1}^{x_2} \sqrt{1 + (y')^2}\,dx = \int_{y_1}^{y_2} \sqrt{1 + (x')^2}\,dy$.
- Parabolic segment (span $b$, rise $a$): $L = \frac{C}{2} + \frac{b^2}{8a}\ln\left(\frac{4a + C}{b}\right)$, $C = \sqrt{16a^2 + b^2}$.
- Ellipse perimeter (Euler approximation): $P \approx 2\pi\sqrt{\frac{a^2 + b^2}{2}}$.
- Surface area of revolution: $S = 2\pi \int r\,ds$ (where $r = |y - k|$ about $y = k$, or $r = |x - k|$ about $x = k$).

**Work** *(Capote & Mandawe pp. 211–216)*:
- Hooke's Law spring: $F = kx$, $W = \int_{x_1}^{x_2} kx\,dx = \frac{1}{2}k(x_2^2 - x_1^2)$, with $x = L - L_0$ ($\text{J}$, $\text{ft}\cdot\text{lb}$).
- Pumping liquid: $W = \gamma \int_a^b A(y)\,(y_{\text{out}} - y)\,dy = \gamma\,V_{\text{liq}}\,\bar{d}$, where $\gamma_w = 9.81\text{ kN/m}^3 = 62.4\text{ lb/ft}^3$ ($1\text{ ton} = 2000\text{ lb}$).
- Full tank rim-discharge shortcuts: Cylinder $\frac{1}{2}\pi\gamma r^2 h^2$; Cone $\frac{1}{12}\pi\gamma r^2 h^2$; Hemisphere $\frac{1}{4}\pi\gamma r^4$.
- Lifting cable / variable load: $W = \int_{y_1}^{y_2} [P + w\,L(y)]\,dy$.

**Hydrostatic fluid force**:
- Horizontal strip integral: $F = \gamma \int_a^b h(y)\,w(y)\,dy$; Centroid formula: $F = \gamma\,\bar{h}\,A$ ($\text{kN}$ or $\text{lb}$).

**Centroids, Pappus-Guldinus, and moments of inertia** *(Capote & Mandawe pp. 216–219)*:
- Centroids: $\bar{x} = \frac{1}{A}\int x_c\,dA$, $\;\bar{y} = \frac{1}{A}\int y_c\,dA$; solid of revolution $\bar{y} = \frac{1}{V}\int y_c\,dV$.
- Pappus First (surface area): $S = 2\pi \bar{r} L$; Pappus Second (volume): $V = 2\pi \bar{r} A$; oblique axis $d = \frac{|Ax_0 + By_0 + C|}{\sqrt{A^2 + B^2}}$.
- Vertical-strip inertias (on $0 \le y \le y(x)$): $I_x = \frac{1}{3}\int y^3\,dx$, $\;I_y = \int x^2 y\,dx$.
- Parallel-Axis Theorem: $I = \bar{I} + Ad^2$; Radius of gyration: $k = \sqrt{I/A}$.
- Standard $\bar{I}_x$: Rectangle $\frac{bh^3}{12}$; Triangle $\frac{bh^3}{36}$ ($I_{\text{base}} = \frac{bh^3}{12}$, $I_{\text{vertex}} = \frac{bh^3}{4}$); Circle $\frac{\pi r^4}{4}$ ($I_{\text{tan}} = \frac{5\pi r^4}{4}$).

---

## Appendix B. Board traps

1. **Integrating signed area instead of geometric area.** Always split at roots where $f(x)$ crosses the $x$-axis (for instance, $y = \sin x$ on $[0, 2\pi]$ gives $4$, not $0$).
2. **Squaring the difference in Washer volumes.** $\pi(R - r)^2$ is never equal to $\pi(R^2 - r^2)$; square each radius before subtracting.
3. **Using $x$ or $y$ directly as radius for a shifted axis.** Always write $r = x - k$ (right of $x = k$) or $r = k - x$ (left of $x = k$) so $r \ge 0$.
4. **Swapped vertical/horizontal labels in AERC Day 18.** AERC Day 18 (p. 3) labels the horizontal-strip diagram as "vertical strip" and vice versa; follow the strip direction ($dy$ vs. $dx$), not the printed label.[^aerc-swap]
5. **Omitting $\sqrt{1 + (y')^2}$ in surface area integrals.** Surface area uses $2\pi r\,ds$, not $2\pi r\,dx$.
6. **Treating Euler's ellipse perimeter formula as exact.** $P = 2\pi\sqrt{(a^2 + b^2)/2}$ *(Capote & Mandawe p. 218)* is an upper-bound approximation (error grows with eccentricity $e$), not an exact identity.[^mandawe-ellipse]
7. **Plugging total spring lengths into Hooke's Law.** Subtract natural length $L_0$ first ($x = L - L_0$), and remember $W = \frac{1}{2}k(x_2^2 - x_1^2)$, not $\frac{1}{2}k(x_2 - x_1)^2$.
8. **Missing $x$ inside Capote & Mandawe's spring integral.** Book p. 216 omits $x$ in $W = k\int_{x_1}^{x_2} dx$; Hooke's law requires $kx\,dx$.[^mandawe-spring]
9. **Wrong water specific weight unit in Capote & Mandawe.** Book p. 213 prints $\gamma_w = 9.81\text{ kg/m}^3$; true specific weight is $9.81\text{ kN/m}^3$ ($9810\text{ N/m}^3$), while density is $1000\text{ kg/m}^3$.[^mandawe-gamma]
10. **Faulty spherical-cap centroid formula in Capote & Mandawe.** Book p. 216 prints $\bar{y} = \frac{3}{8}\sqrt{2rh - h^2}$, which fails whenever $h \neq r$; integrate horizontal slices directly for partial hemispheres.[^mandawe-cap]
11. **Confusing "first $20\text{ m}$" with "last $20\text{ m}$" in cable winding.** Winding the last $20\text{ m}$ moves $L$ from $20\text{ m}$ to $0\text{ m}$ ($10{,}800\text{ kg}\cdot\text{m}$), whereas the first $20\text{ m}$ moves $L$ from $60\text{ m}$ to $40\text{ m}$ ($14{,}000\text{ kg}\cdot\text{m}$).
12. **Measuring hydrostatic depth $\bar{h}$ from the tank floor.** Depth $\bar{h}$ in $F = \gamma \bar{h} A$ is always measured downward from the free liquid surface.
13. **Using $I_x = \int y_c^2\,dA$ with a vertical strip.** Capote & Mandawe (p. 217) prints this next to a vertical strip; vertical strips require $dI_x = \frac{1}{3}y^3\,dx$.[^mandawe-ix]
14. **Applying the Parallel-Axis Theorem between two non-centroidal axes.** Always shift from $\bar{I}$ to the target axis ($I = \bar{I} + A d^2$), never directly from base to vertex.
15. **Total vs. lateral surface area of a revolved polygon.** Board problem DAY 13 Lecture #7 keys the **total** cylinder surface area ($42\pi\text{ cm}^2$) when revolving a $4\text{ cm} \times 3\text{ cm}$ rectangle about its $4\text{ cm}$ side and includes both circular ends.[^lec7-total]

---

## Appendix C. Source index

### Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 8

| Source page | Book page | Topic | Used in |
|---|---|---|---|
| PDF p. 115 | p. 207 | Definite integrals & Wallis formula | not used here (Calculus 2 Packs 1–2) |
| PDF p. 115 | p. 208 | Plane areas: vertical and horizontal strips | Section 1; Fig. `c2-3-01`; Appendix A |
| PDF p. 116 | p. 209 | Two plane curves; polar area | Section 1 (two curves); polar area in Pack 4 |
| PDF p. 116 | p. 210 | Volumes: Circular Disk & Cylindrical Shell | Section 2; Fig. `c2-3-02`; Appendix A |
| PDF p. 117 | p. 211 | Circular Ring (`VV` typo); Conical cistern (full) | Sections 2, 4; Appendix A; footnote `[^mandawe-vv]` |
| PDF p. 117 | p. 212 | Conical cistern (full & partial) work | Section 4; Appendix A |
| PDF p. 118 | p. 213 | Liquid properties (`9.81 kg/m^3` typo); Cylindrical container (full) | Section 4; Appendix B; footnote `[^mandawe-gamma]` |
| PDF p. 118 | p. 214 | Cylindrical (partial) & Hemisphere (full) work | Section 4; Appendix A |
| PDF p. 119 | p. 215 | Hemisphere (full & partial) work | Section 4; Fig. `c2-3-04`; footnote `[^mandawe-cap]` |
| PDF p. 119 | p. 216 | Spherical cap centroid, Spring work, Centroids | Sections 4, 6; Appendix B; footnotes `[^mandawe-cap]`, `[^mandawe-spring]` |
| PDF p. 120 | p. 217 | Moments of inertia (`y_c^2 dA` error); Curve length | Sections 3, 6; Figs. `c2-3-03`, `c2-3-06`; footnote `[^mandawe-ix]` |
| PDF p. 120 | p. 218 | Arc length (`dy/dy` typo), Parabolic segment, Ellipse perimeter | Section 3; Example 5; footnotes `[^mandawe-dydy]`, `[^mandawe-ellipse]` |
| PDF p. 121 | p. 219 | First & Second Theorems of Pappus | Section 6; Fig. `c2-3-06`; Appendix A |
| PDF p. 121 | p. 220 | Definite double and triple integrals | not used here (Calculus 2 Pack 6) |

### DAY 13 *Integral Calculus 2* — Lecture Problems

| Problems | Topic | Used in |
|---|---|---|
| #1–6 | Volumes of revolution (Disk, Washer, Shell, shifted axes) | Examples 2, 3; footnote `[^lec5-typo]` |
| #7–10 | Surface area of revolution (rectangle, circle, parabola, reflector) | Examples 6, 11; footnote `[^lec7-total]` |
| #11–13 | Pappus-Guldinus volumes (equilateral triangle, oblique lines) | Section 6; Example 11 |
| #14 | Centroid of solid of revolution | Section 6; Example 11 |
| #15–20 | Moments of inertia (triangle centroidal/base/vertex, circle tangent, parabolas) | Section 6; Example 12; footnote `[^lec15-axis]` |
| #21–23 | Work: winding cable, monkey climbing rope, leaking rice sack | Section 4; Example 9 |
| #24–26 | Work: pumping conical, cylindrical, and hemispherical tanks | Section 4; Example 8 |
| #27–29 | Work: Hooke's Law springs | Section 4; Example 7 |
| #30–32 | Hydrostatic force: rectangular gate, right triangle, parabolic trough | Section 5; Example 10 |

### DAY 13 *Integral Calculus 2* — Take-Home Problems

| Problems | Topic | Used in |
|---|---|---|
| #1, 4, 14, 19, 24, 26, 32, 44, 71–79 | Work (pumping tanks, springs, cables, leaking sack) | Examples 7, 8, 9; footnote `[^th72-dup]` |
| #2–3, 10, 12, 20, 23, 27, 29, 31, 34, 45, 51–56, 83–84, 90–92 | Volumes of revolution | Examples 2, 3; footnote `[^th51-typo]` |
| #5–6, 22, 33, 80–82 | Hydrostatic force on submerged plates | Example 10 |
| #7–8, 17–18, 35, 38, 40, 47, 49, 94, 96–98, 100 | Calculus 1 & integration methods theory MCQs | not used here (Calculus 1 / Calc 2 Packs 1–2) |
| #9, 15, 21, 25, 37, 39, 57–60, 87 | Surface area of revolution, catenary, catenoid | Section 3; Examples 6, 11; footnote `[^th87-mismatch]` |
| #11, 16, 28, 30, 36, 43, 65–70, 93 | Moments of inertia | Example 12 |
| #13, 41–42, 46, 48, 50, 61–64, 85–86, 88–89, 95, 99 | Centroids, Varignon's theorem, Pappus-Guldinus | Section 6; Example 11; footnote `[^pappus-fruit]` |

### AERC Handouts — Day 18 and Day 19

| Source | Pages / items | Used in |
|---|---|---|
| AERC Day 18 | pp. 1–3 (I–III: Maxima/Minima, Time Rates, Basic Integrals) | not used here (Calculus 1 Pack 4; Calc 2 Pack 1) |
| AERC Day 18 | pp. 3–4 (IV: Plane areas strips & Problems #1–5) | Section 1; Example 1; footnotes `[^aerc-swap]`, `[^aerc-sin]` |
| AERC Day 19 | p. 1 (I: Disk & Ring methods, Volume Problem #1) | Section 2; Example 2; footnote `[^aerc19-region]` |
| AERC Day 19 | pp. 1–3 (II–V: Differential Equations) | not used here (Differential Equations) |

### Standard calculus and mechanics theory

| Source | Scope | Used in |
|---|---|---|
| Standard engineering calculus & statics | Known cross-section volumes, exact elliptic integral comparison, hydrostatic plate theory ($F = \gamma \bar{h} A$), parallel-axis derivation | Sections 2.2, 3.1, 5.1, 6.3; Examples 4, 5, 10 |

[^aerc-swap]: AERC Day 18 (p. 3, "Area Under Two Curves") swaps its two subheadings: heading `A. Using vertical strip:` sits above the horizontal-strip diagram and $A = \int_a^b (x_2 - x_1)\,dy$, while `B. Using horizontal strip:` sits above the vertical-strip diagram and $A = \int_a^b (y_2 - y_1)\,dx$. *(AERC Day 18, p. 3)*
[^aerc-sin]: AERC Day 18 (p. 4, Plane Areas #4) misprints Option B as `n/2` instead of $\pi/2$. The true total geometric area bounded by $y = \sin x$ and $y = 0$ on $[0, 2\pi]$ is $4$ (Option D), whereas the unsplit signed integral gives $0$ (Option A). *(AERC Day 18, p. 4)*
[^mandawe-vv]: Capote & Mandawe (p. 211, Section XVII.3) prints `VV = π ∫_0^b [(x_2)^2 - (x_1)^2] dy`; the doubled letter `VV` is a typographical error for $V$. *(Capote & Mandawe p. 211)*
[^th51-typo]: DAY 13 Take-Home #51 prints $\pi/2$ three times (Options A, B, and D) and $\pi/4$ (Option C), omitting the correct volume $\pi/5$ (which DAY 13 Lecture #1 prints correctly as Option B). *(DAY 13 Lecture #1, Take-Home #51)*
[^aerc19-region]: AERC Day 19 (p. 1, Volumes #1) asks for the volume from $x = 0$ to $x = 3/2$ when $f(x) = 2x^2$ is revolved around the $y$-axis without naming the horizontal closing boundary. Both the region under the curve to the $x$-axis ($2\pi\int_0^{3/2} x(2x^2)\,dx$) and the complementary region between the curve and the $y$-axis up to $y = 9/2$ ($\pi\int_0^{9/2} (y/2)\,dy$) yield the exact same keyed volume $\frac{81\pi}{16}$ (Option D). *(AERC Day 19, p. 1)*
[^lec5-typo]: DAY 13 Lecture #5 and Take-Home #31 and #55 print "revolves above the line $x = 3$"; "above" is a misprint for "about". *(DAY 13 Lecture #5)*
[^mandawe-dydy]: Capote & Mandawe (p. 218) prints `Note: dy/dy = y'`; the intended notation is $dy/dx = y'$. *(Capote & Mandawe p. 218)*
[^mandawe-ellipse]: Capote & Mandawe (p. 218) presents $P = 2\pi\sqrt{(a^2 + b^2)/2}$ without qualification as the perimeter of an ellipse. In fact, it is Euler's upper-bound approximation; the exact perimeter is $4a E(e)$, where $E(e)$ is the complete elliptic integral of the second kind. *(Capote & Mandawe p. 218)*
[^th87-mismatch]: DAY 13 Take-Home #87 asks for the surface area of $y = x^2$ about the $x$-axis from $x = 0$ to $x = 1$ (true value $2\pi\int_0^1 x^2\sqrt{1+4x^2}\,dx \approx 3.81$), while its printed choices (`5.33, 4.98, 5.73, 4.73`) match $x = y^2$ about the $x$-axis ($5.33$, which is Take-Home #21). *(DAY 13 Take-Home #21, #87)*
[^mandawe-spring]: Capote & Mandawe (p. 216, Spring Work) prints $W = k\int_{x_1}^{x_2} dx$; the integrand omits the variable $x$. Hooke's Law $F = kx$ requires $W = \int_{x_1}^{x_2} kx\,dx = \frac{1}{2}k(x_2^2 - x_1^2)$. *(Capote & Mandawe p. 216)*
[^mandawe-gamma]: Capote & Mandawe (p. 213) prints $\gamma_w = 9.81\text{ kg/m}^3$ alongside $\rho_w = 1000\text{ kg/m}^3$. The correct specific weight of water is $\gamma_w = 9.81\text{ kN/m}^3 = 9810\text{ N/m}^3$ (or $1000\text{ kgf/m}^3$ in gravitational units). *(Capote & Mandawe p. 213)*
[^mandawe-cap]: Capote & Mandawe (p. 216) prints $\bar{y} = \frac{3}{8}\sqrt{2rh - h^2}$ as the centroid of a spherical segment. That expression reduces to $\frac{3}{8}r$ when $h = r$ (a full hemisphere) but is incorrect for $h \neq r$, where the true centroid distance below the sphere center is $\frac{3(2r - h)^2}{4(3r - h)}$. *(Capote & Mandawe pp. 215–216)*
[^th72-dup]: DAY 13 Take-Home #72 prints `160 ft-lb` identically for both Options A and B; the true work is $160\text{ ft}\cdot\text{lb}$. *(DAY 13 Lecture #22, Take-Home #72)*
[^pappus-fruit]: DAY 13 Take-Home #95 asks what fruits inspired Pappus's propositions (`Apple and pear` in outside trivia keys), and Take-Home #99 spells Guldinus as "Guldrin's first rule"; these are unverified board-trivia items rather than historical citations. *(DAY 13 Take-Home #95, #99)*
[^lec7-total]: DAY 13 Lecture #7 and Take-Home #57 ask for the "surface area generated by revolving a rectangle of side $4\text{ cm} \times 3\text{ cm}$ about the $4\text{ cm}$ side" and key $42\pi\text{ cm}^2$ (Option C), which corresponds to the **total** surface area of the solid cylinder ($2\pi r h + 2\pi r^2 = 24\pi + 18\pi = 42\pi$) rather than the lateral surface area alone ($24\pi$). *(DAY 13 Lecture #7, Take-Home #57)*
[^mandawe-ix]: Capote & Mandawe (p. 217, Moment of Inertia: Plane Area) prints $I_x = \int_0^a y_c^2\,dA$ alongside a vertical-strip diagram. For a vertical strip from $y = 0$ to $y$, $y_c = y/2$ gives $y_c^2\,dA = \frac{1}{4}y^3\,dx$, omitting the strip's centroidal inertia $\bar{I}_{x,\text{strip}} = \frac{1}{12}y^3\,dx$; the true vertical-strip differential is $dI_x = \frac{1}{3}y^3\,dx$. *(Capote & Mandawe p. 217)*
[^lec15-axis]: DAY 13 Lecture #15 and Take-Home #65 ask for the moment of inertia of a $10\text{ cm} \times 16.2\text{ cm}$ triangle without naming the reference axis; the keyed value $1181\text{ cm}^4$ (Option B) is the **centroidal** moment of inertia $bh^3/36 = 1180.98\text{ cm}^4$. *(DAY 13 Lecture #15, Take-Home #65)*
