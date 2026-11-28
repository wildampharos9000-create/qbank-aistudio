---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Multiple integrals & parametric/polar calculus"
subtopic: ["Double/triple integrals & polar/parametric areas"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Calculus (book pp. 208-209, 216-220)"
  - "DAY 12 Integral Calculus 1, Lecture Problems (problems 8, 9, Double Integration Sample 1-2, Polar/Centroid context)"
  - "DAY 12 Integral Calculus 1, Take-Home Problems (problems 4, 8, 15, 18, 92, 97-98 context)"
  - "DAY 13 Integral Calculus 2, Lecture Problems (problems 15-20) & Take-Home Problems (problems 11, 16, 28, 30, 36, 43, 65-70, 93)"
tags:
  - Integral-calculus
  - Multiple-integrals
  - Double-integrals
  - Triple-integrals
  - Polar-coordinates
  - Cylindrical-and-spherical-coordinates
  - Jacobian
  - Surface-area
---

# Multiple integrals

> [!abstract] Overview
> - **Section 1 (Double integrals over rectangular and general regions):** double Riemann sums, Fubini's Theorem on rectangles, Type I ($dy\,dx$) and Type II ($dx\,dy$) regions, and reversing the order of integration when an inner antiderivative has no elementary closed form.
> - **Section 2 (Double integrals in polar coordinates):** deriving the polar area element $dA = r\,dr\,d\theta$, unifying single-integral polar area formulas with iterated polar integrals, and converting circular Cartesian domains to polar coordinates.
> - **Section 3 (Change of variables and the Jacobian determinant):** the 2D Jacobian $\frac{\partial(x,y)}{\partial(u,v)}$, local area scaling, and affine or hyperbolic substitutions that turn skewed or curved boundaries into rectangles.
> - **Section 4 (Triple integrals in rectangular, cylindrical, and spherical coordinates):** six rectangular integration orders, cylindrical coordinates ($dV = r\,dz\,dr\,d\theta$), spherical coordinates ($dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$), and math vs. physics angle conventions.
> - **Section 5 (Applications of multiple integrals):** volume under $z = f(x, y)$, mass and center of mass of variable-density laminas and solids, 2D and 3D moments of inertia, and surface area of $z = f(x, y)$.
> - **Worked examples and review tools:** 10 Python-verified worked examples (covering Capote & Mandawe, DAY 12, DAY 13, and standard multivariable board problems), 6 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Line, surface, and flux integrals belong to Advanced Engineering Mathematics.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 8 (book pp. 208–209, 216–220, cited as Capote & Mandawe p. NN); DAY 12 *Integral Calculus 1* Lecture Problems #8, #9, Double Integration Sample (1)–(2), Polar Sample (2)–(3), #17–#19, and Take-Home Problems #4, #8, #15, #18, #92; DAY 13 *Integral Calculus 2* Lecture Problems #15–#20 and Take-Home Problems #11, #16, #28, #30, #36, #43, #65–#70, and #93 (cited by day and problem number). Standard multivariable calculus theory supplies Fubini's Theorem, Type I/II regions, order reversal, the Jacobian determinant, cylindrical and spherical triple integrals, variable-density mass and inertia integrals, and surface area of $z = f(x, y)$ where Philippine board reviewers present only constant-limit double and triple examples alongside strip-based area, centroid, and inertia formulas.

**How to read this pack.** Section 1 builds iterated integration from rectangles to curved regions and covers all rectangular double integrals in DAY 12. Section 2 links the polar double integral $\iint r\,dr\,d\theta$ directly to Capote & Mandawe's polar area formula. Section 3 generalizes coordinate changes through the Jacobian, and Section 4 extends that machinery to 3D rectangular, cylindrical, and spherical domains. Section 5 applies double and triple integrals to volume, mass, centroids, moments of inertia (including DAY 13 inertia problems), and surface area. Use the 3-Minute Solving Guide before Appendix A during timed drills.

**Assumed background.** Partial differentiation and the multivariable chain rule ([[M1B.6 Partial Differentiation]]); single-variable definite integration, trigonometric substitution, integration by parts, and Wallis's formula; plane polar equations and quadric surfaces in 3D space.

---

## 1. Double integrals over rectangular and general regions

### 1.1 Double Riemann sums and Fubini's Theorem on rectangles

When a function $z = f(x, y) \ge 0$ sits above a closed rectangle $R = [a, b] \times [c, d]$ in the $xy$-plane, partitioning $[a, b]$ into $m$ subintervals of width $\Delta x$ and $[c, d]$ into $n$ subintervals of height $\Delta y$ divides $R$ into $mn$ subrectangles of area $\Delta A = \Delta x\,\Delta y$. Erecting a column of height $f(x_{ij}^*, y_{ij}^*)$ above each subrectangle produces an approximating volume $\sum_{i=1}^m \sum_{j=1}^n f(x_{ij}^*, y_{ij}^*)\,\Delta A$.

> [!info] Double integral over a rectangle
> The **double integral** of $f(x, y)$ over the rectangle $R = [a, b] \times [c, d]$ is the limit of the double Riemann sum as the subrectangle mesh shrinks to zero:
> $$\iint_R f(x, y)\,dA = \lim_{m, n \to \infty} \sum_{i=1}^{m} \sum_{j=1}^{n} f(x_{ij}^*, y_{ij}^*)\,\Delta A$$
> When $f(x, y) \ge 0$ on $R$, $\iint_R f(x, y)\,dA$ equals the **signed volume** between the surface $z = f(x, y)$ and the $xy$-plane (counting regions where $f < 0$ as negative).

Computing a double integral directly from Riemann sums is impractical, so **iterated integration** evaluates one variable at a time while holding the other variable constant, exactly reversing partial differentiation from [[M1B.6 Partial Differentiation]]. In an iterated integral, the **inner differential matches the inner integral limits**, and the **outer differential matches the outer integral limits**:

$$\int_a^b \int_c^d f(x, y)\,dy\,dx = \int_a^b \left[ \int_c^d f(x, y)\,dy \right] dx$$

> [!info] Fubini's Theorem (rectangular domains)
> If $f(x, y)$ is continuous on the rectangle $R = [a, b] \times [c, d]$, then both orders of iterated integration give the same value:
> $$\iint_R f(x, y)\,dA = \int_a^b \int_c^d f(x, y)\,dy\,dx = \int_c^d \int_a^b f(x, y)\,dx\,dy$$

When the integrand factors cleanly as $f(x, y) = g(x)\,h(y)$ on a **rectangle with constant limits**, the double integral splits into the product of two single-variable definite integrals:

$$\int_a^b \int_c^d g(x)\,h(y)\,dy\,dx = \left(\int_a^b g(x)\,dx\right)\left(\int_c^d h(y)\,dy\right)$$

> [!tip] Quick fact
> - **Constant limits + product integrand = instant split:** if $R = [a, b] \times [c, d]$ and $f(x, y) = g(x)h(y)$, evaluate $\int_a^b g(x)\,dx$ and $\int_c^d h(y)\,dy$ separately and multiply; never expand an inner antiderivative that already factors out.
> - **Integration order reads inside-out:** in $\int_a^b \int_c^d f(x, y)\,dy\,dx$, $y$ runs from $c$ to $d$ first (holding $x$ constant), and $x$ runs from $a$ to $b$ second.

> [!example] Worked Example 1. Iterated double integrals over rectangles *(Capote & Mandawe p. 220; DAY 12 Lecture #8, #9, Double Integration Sample 1)*
> Evaluate each iterated double integral:  
> **(a)** $\displaystyle \int_0^1 \int_0^4 x^2\,dy\,dx$ *(Capote & Mandawe p. 220)*;  
> **(b)** $\displaystyle \int_0^1 \int_0^4 x^3\,dy\,dx$ *(DAY 12 Lecture #8)*;  
> **(c)** $\displaystyle \int_0^1 \int_0^\pi x\sin y\,dy\,dx$ *(DAY 12 Lecture #9)*;  
> **(d)** $\displaystyle \int_0^3 \int_0^2 (3x + x^2 y)\,dy\,dx$ *(DAY 12 Lecture, Double Integration Sample 1)*.
>
> **Basis.** Evaluate the inner integral with respect to $y$ while treating $x$ as constant, then integrate the resulting single-variable function of $x$ over the outer limits. Parts (a)–(c) also factor over constant limits.
>
> **(a) $\displaystyle \int_0^1 \int_0^4 x^2\,dy\,dx$ *(Capote & Mandawe p. 220)*:**
> Integrate with respect to $y$ holding $x^2$ constant:
> $$\int_0^1 \left[x^2 y\right]_{y=0}^{y=4} dx = \int_0^1 4x^2\,dx$$
> Integrate with respect to $x$:
> $$\left[\frac{4x^3}{3}\right]_0^1 = \frac{4}{3}(1^3 - 0) = \frac{4}{3}$$
>
> **(b) $\displaystyle \int_0^1 \int_0^4 x^3\,dy\,dx$ *(DAY 12 Lecture #8)*:**
> Integrate with respect to $y$ holding $x^3$ constant:
> $$\int_0^1 \left[x^3 y\right]_{y=0}^{y=4} dx = \int_0^1 4x^3\,dx$$
> Integrate with respect to $x$:
> $$\left[4\cdot \frac{x^4}{4}\right]_0^1 = \left[x^4\right]_0^1 = 1$$
>
> **(c) $\displaystyle \int_0^1 \int_0^\pi x\sin y\,dy\,dx$ *(DAY 12 Lecture #9)*:**
> Separate the product over the rectangle $[0, 1] \times [0, \pi]$:
> $$\left(\int_0^1 x\,dx\right)\left(\int_0^\pi \sin y\,dy\right) = \left[\frac{x^2}{2}\right]_0^1 \left[-\cos y\right]_0^\pi$$
> Substitute the limits:
> $$\left(\frac{1}{2} - 0\right)\bigl(-\cos\pi + \cos 0\bigr) = \frac{1}{2}\bigl(-(-1) + 1\bigr) = \frac{1}{2}(2) = 1$$
>
> **(d) $\displaystyle \int_0^3 \int_0^2 (3x + x^2 y)\,dy\,dx$ *(DAY 12 Lecture, Double Integration Sample 1)*:**
> Evaluate the inner $y$-integral holding $x$ constant:
> $$\int_0^3 \left[3xy + \frac{x^2 y^2}{2}\right]_{y=0}^{y=2} dx = \int_0^3 \left(3x(2) + \frac{x^2(4)}{2}\right)dx = \int_0^3 (6x + 2x^2)\,dx$$
> Evaluate the outer $x$-integral:
> $$\left[3x^2 + \frac{2x^3}{3}\right]_0^3 = 3(9) + \frac{2(27)}{3} = 27 + 18 = 45$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{4}{3}}$; (b) $\boxed{1}$; (c) $\boxed{1}$; (d) $\boxed{45}$

### 1.2 General regions: Type I ($dy\,dx$) and Type II ($dx\,dy$)

Most engineering boundaries are curves rather than rectangles. To integrate over a bounded region $D$ in the $xy$-plane, enclose $D$ in either vertical slices or horizontal slices—mirroring the vertical and horizontal strips used for plane area in single-variable calculus *(Capote & Mandawe p. 208)*.

> [!info] Type I and Type II plane regions
> - A **Type I (vertically simple)** region $D$ lies between two continuous functions of $x$:
> $$D = \{(x, y) \mid a \le x \le b,\; g_1(x) \le y \le g_2(x)\}, \qquad \iint_D f(x, y)\,dA = \int_a^b \int_{g_1(x)}^{g_2(x)} f(x, y)\,dy\,dx$$
> - A **Type II (horizontally simple)** region $D$ lies between two continuous functions of $y$:
> $$D = \{(x, y) \mid c \le y \le d,\; h_1(y) \le x \le h_2(y)\}, \qquad \iint_D f(x, y)\,dA = \int_c^d \int_{h_1(y)}^{h_2(y)} f(x, y)\,dx\,dy$$

In a Type I setup ($dy\,dx$), trace a vertical arrow upward through $D$: it enters at the bottom curve $y = g_1(x)$ and exits at the top curve $y = g_2(x)$, while $x$ sweeps from the leftmost constant $a$ to the rightmost constant $b$. In a Type II setup ($dx\,dy$), trace a horizontal arrow rightward through $D$: it enters at the left curve $x = h_1(y)$ and exits at the right curve $x = h_2(y)$, while $y$ sweeps from $c$ to $d$. **Outer limits must always be constants**; if a variable remains in the outer limits, the final answer would still depend on that variable instead of producing a number.

### 1.3 Reversing the order of integration

An iterated integral written in one order may be impossible to evaluate in elementary functions—for instance, $\int e^{y^2}\,dy$, $\int \frac{\sin x}{x}\,dx$, or $\int \cos(x^2)\,dx$—even though the opposite order integrates cleanly after one algebraic step. **Reversing the order of integration** never changes the region $D$; it only swaps vertical slicing ($dy\,dx$) for horizontal slicing ($dx\,dy$), or vice versa.

To reverse the order safely in four steps:
1. **Read the bounds** from the given integral as inequalities (for example, $x \le y \le 1$ and $0 \le x \le 1$).
2. **Sketch the region $D$** by plotting the bounding curves and locating their intersection corners.
3. **Reslice $D$** in the perpendicular direction (horizontal arrows for $dx\,dy$, vertical arrows for $dy\,dx$) to read the new inner entry/exit curves and the constant outer limits.
4. **Integrate** in the new order.

> [!tip] Quick fact
> - **Never swap limits mechanically:** swapping $\int_0^1 \int_x^1 f\,dy\,dx$ to $\int_x^1 \int_0^1 f\,dx\,dy$ leaves a variable $x$ on the outer integral and is always wrong. Sketch the region first so the outer limits stay pure constants.
> - **Trigger for order reversal:** whenever the inner integrand has no elementary antiderivative ($e^{y^2}$, $\sin(x^2)$, $\frac{\sin x}{x}$, $\sqrt{1 + y^3}$), reverse the order before attempting substitution or parts.

![[c2-6-01.png|600]]
*(a) Vertical Type I slice ($dy\,dx$, $x^2 \le y \le x$) versus horizontal Type II slice ($dx\,dy$, $y \le x \le \sqrt{y}$) over the lens between $y = x$ and $y = x^2$. (b) Triangular region $0 \le x \le y \le 1$ for reversing $\int_0^1 \int_x^1 e^{y^2}\,dy\,dx$ into $\int_0^1 \int_0^y e^{y^2}\,dx\,dy$ (Worked Example 2b).*

> [!example] Worked Example 2. General regions and reversing the order of integration
> **(a)** Evaluate $\displaystyle \int_0^2 \int_0^y (3x^2 + 9y^2)\,dx\,dy$ directly, and verify by reversing the order of integration *(board-format Type II triangular domain)*.  
> **(b)** Reverse the order of integration to evaluate $\displaystyle \int_0^1 \int_x^1 e^{y^2}\,dy\,dx$.
>
> **Basis.** Evaluate Type II limits ($dx$ first, $dy$ second) in (a), then sketch the bounding triangle $0 \le x \le y \le 2$ to verify with Type I limits. In (b), sketch $0 \le x \le 1$, $x \le y \le 1$ (Figure 1b) and switch to horizontal slicing $dx\,dy$.
>
> **(a) $\displaystyle \int_0^2 \int_0^y (3x^2 + 9y^2)\,dx\,dy$:**
> Integrate with respect to $x$ from $0$ to $y$ (holding $y$ constant):
> $$\int_0^2 \left[x^3 + 9y^2 x\right]_{x=0}^{x=y} dy = \int_0^2 (y^3 + 9y^3)\,dy = \int_0^2 10y^3\,dy$$
> Integrate with respect to $y$:
> $$\left[\frac{10y^4}{4}\right]_0^2 = \frac{5}{2}(16 - 0) = 40$$
> Check by reversing to $dy\,dx$: the region $0 \le x \le y \le 2$ is bounded below by $y = x$ and above by $y = 2$ for $0 \le x \le 2$:
> $$\int_0^2 \int_x^2 (3x^2 + 9y^2)\,dy\,dx = \int_0^2 \left[3x^2 y + 3y^3\right]_{y=x}^{y=2} dx = \int_0^2 (6x^2 + 24 - 6x^3)\,dx = \left[2x^3 + 24x - \frac{3}{2}x^4\right]_0^2 = 16 + 48 - 24 = 40$$
>
> **(b) $\displaystyle \int_0^1 \int_x^1 e^{y^2}\,dy\,dx$:**
> The given inequalities are $0 \le x \le 1$ and $x \le y \le 1$, which describe the upper triangle bounded by $x = 0$, $y = 1$, and $y = x$.
> Slicing horizontally ($dx\,dy$), $x$ enters at $x = 0$ and exits at $x = y$, while $y$ runs from $0$ to $1$:
> $$\int_0^1 \int_x^1 e^{y^2}\,dy\,dx = \int_0^1 \int_0^y e^{y^2}\,dx\,dy$$
> Evaluate the inner $x$-integral (treating $e^{y^2}$ as constant):
> $$\int_0^1 e^{y^2}\left[x\right]_{x=0}^{x=y} dy = \int_0^1 y e^{y^2}\,dy$$
> Substitute $u = y^2$, $du = 2y\,dy$ ($y = 0 \implies u = 0$, $y = 1 \implies u = 1$):
> $$\frac{1}{2}\int_0^1 e^u\,du = \frac{1}{2}\left[e^u\right]_0^1 = \frac{e - 1}{2} \approx 0.8591$$
>
> > [!success] Answer
> > (a) $\boxed{40}$; (b) $\boxed{\dfrac{e - 1}{2} \approx 0.8591}$

---

## 2. Double integrals in polar coordinates

### 2.1 The polar area element $dA = r\,dr\,d\theta$

Regions bounded by circles, cardioids, roses, or lemniscates—and integrands containing $x^2 + y^2$—become awkward in Cartesian coordinates because square roots like $\sqrt{a^2 - x^2}$ enter the limits. Switching to **polar coordinates** $(r, \theta)$ via

$$x = r\cos\theta, \qquad y = r\sin\theta, \qquad r^2 = x^2 + y^2, \qquad \tan\theta = \frac{y}{x}$$

replaces circular boundaries with constant radii or simple trigonometric curves.

> [!info] Polar double integral and area element
> Let $R$ be a polar region $R = \{(r, \theta) \mid \alpha \le \theta \le \beta,\; r_1(\theta) \le r \le r_2(\theta)\}$ with $r_1(\theta) \ge 0$ and $\beta - \alpha \le 2\pi$. Partitioning $R$ along radial rays spaced by $\Delta\theta$ and concentric arcs spaced by $\Delta r$ creates a polar subrectangle whose radial length is $\Delta r$ and whose mean arc width is $r\,\Delta\theta$. Its area is therefore $\Delta A \approx r\,\Delta r\,\Delta\theta$, which leads to:
> $$\iint_R f(x, y)\,dA = \int_\alpha^\beta \int_{r_1(\theta)}^{r_2(\theta)} f(r\cos\theta,\,r\sin\theta)\,r\,dr\,d\theta$$

Setting $f(x, y) = 1$ and $r_1(\theta) = 0$ immediately yields the single-integral polar area formula used in Philippine board problems *(Capote & Mandawe p. 209)*:[^capote-polar]

$$A = \iint_R dA = \int_\alpha^\beta \int_0^{r(\theta)} r\,dr\,d\theta = \int_\alpha^\beta \left[\frac{r^2}{2}\right]_0^{r(\theta)} d\theta = \frac{1}{2}\int_\alpha^\beta \bigl[r(\theta)\bigr]^2\,d\theta$$

> [!tip] Quick fact
> - **Never drop the factor $r$ in $dA = r\,dr\,d\theta$:** $dr\,d\theta$ has dimensions of length times angle (not area); multiplying by $r$ scales the arc differential $r\,d\theta$ to length.
> - **Check the trace period before integrating:** $r = a\cos n\theta$ or $r = a\sin n\theta$ has $n$ petals if $n$ is **odd** (traced once on $[0, \pi]$) and $2n$ petals if $n$ is **even** (traced once on $[0, 2\pi]$). A circle $r = a\sin\theta + b\cos\theta$ through the origin has period **$\pi$**, not $2\pi$.

### 2.2 Polar regions and Cartesian-to-polar conversion

When sketching a polar region $r = f(\theta)$ for area or double integration, identify the angles $\theta$ where $r = 0$ (where the curve enters and leaves the pole) and verify where $r^2 \ge 0$ for implicit curves such as $r^2 = a^2\cos\theta$ or $r^2 = a^2\cos 2\theta$. Integrating over angles where $r^2 < 0$ produces spurious imaginary branches or incorrect cancellations.

![[c2-6-02.png|600]]
*(a) Polar subrectangle of radial thickness $dr$ and arc width $r\,d\theta$, so $dA \approx r\,dr\,d\theta$. (b) Four-leaved rose $r = 8\cos 2\theta$ (blue, half-petal $0 \le \theta \le \pi/4$ shaded) and shifted circle $r = 2(\sin\theta + \cos\theta)$ (red, traced once over a period of $\pi$) from Worked Example 3.*

> [!example] Worked Example 3. Plane areas in polar coordinates via double integrals *(Capote & Mandawe p. 209; DAY 12 Lecture Sample 2–3, #17, #18)*
> Set up and evaluate the polar double integral $\iint_R r\,dr\,d\theta$ for the area enclosed by each curve:  
> **(a)** $r = 8\cos 2\theta$ *(DAY 12 Lecture Sample 2; Take-Home #92)*;  
> **(b)** $r = 2(\sin\theta + \cos\theta)$ *(DAY 12 Lecture Sample 3)*;  
> **(c)** $r^2 = 16\cos\theta$ *(DAY 12 Lecture #17)*.
>
> **Basis.** Determine the angular sweep $\theta$ of one symmetric lobe or one full traversal where $r$ (or $r^2$) is valid, integrate $r\,dr$ from $0$ to $r(\theta)$, and multiply by the number of congruent symmetric pieces.
>
> **(a) Four-leaved rose $r = 8\cos 2\theta$ *(DAY 12 Lecture Sample 2; Take-Home #92)*:**
> Here $n = 2$ (even), so the rose has $2n = 4$ identical petals, or $8$ congruent half-petals. One half-petal lies in $0 \le \theta \le \pi/4$ (where $2\theta$ goes from $0$ to $\pi/2$ and $r$ drops from $8$ to $0$):
> $$A = 8 \int_0^{\pi/4} \int_0^{8\cos 2\theta} r\,dr\,d\theta = 8 \int_0^{\pi/4} \left[\frac{r^2}{2}\right]_0^{8\cos 2\theta} d\theta = 4 \int_0^{\pi/4} 64\cos^2(2\theta)\,d\theta$$
> Apply $\cos^2(2\theta) = \dfrac{1 + \cos 4\theta}{2}$:
> $$A = 256 \int_0^{\pi/4} \frac{1 + \cos 4\theta}{2}\,d\theta = 128 \left[\theta + \frac{\sin 4\theta}{4}\right]_0^{\pi/4} = 128\left(\frac{\pi}{4} + 0\right) = 32\pi$$
>
> **(b) Circle $r = 2(\sin\theta + \cos\theta)$ *(DAY 12 Lecture Sample 3)*:**
> Rewrite $r = 2\sqrt{2}\sin(\theta + \pi/4)$. Since $r = 0$ at $\theta = -\pi/4$ and returns to $0$ at $\theta = 3\pi/4$, the entire circle is traced **once** on $[-\pi/4, 3\pi/4]$ (a span of $\pi$):
> $$A = \int_{-\pi/4}^{3\pi/4} \int_0^{2(\sin\theta + \cos\theta)} r\,dr\,d\theta = \frac{1}{2}\int_{-\pi/4}^{3\pi/4} 4(\sin\theta + \cos\theta)^2\,d\theta$$
> Expand $(\sin\theta + \cos\theta)^2 = \sin^2\theta + \cos^2\theta + 2\sin\theta\cos\theta = 1 + \sin 2\theta$:
> $$A = 2 \int_{-\pi/4}^{3\pi/4} (1 + \sin 2\theta)\,d\theta = 2 \left[\theta - \frac{\cos 2\theta}{2}\right]_{-\pi/4}^{3\pi/4}$$
> Since $\cos(3\pi/2) = 0$ and $\cos(-\pi/2) = 0$:
> $$A = 2\left[\left(\frac{3\pi}{4} - 0\right) - \left(-\frac{\pi}{4} - 0\right)\right] = 2(\pi) = 2\pi$$
> *(Check: $r = 2\sin\theta + 2\cos\theta \implies r^2 = 2y + 2x \implies (x-1)^2 + (y-1)^2 = 2$, a circle of radius $\sqrt{2}$ with area $\pi(\sqrt{2})^2 = 2\pi$.)*
>
> **(c) $r^2 = 16\cos\theta$ *(DAY 12 Lecture #17)*:**
> Require $\cos\theta \ge 0$, which restricts $\theta$ to $[-\pi/2, \pi/2]$ (a single loop symmetric about the polar axis, unlike the two-loop lemniscate $r^2 = 2a^2\cos 2\theta$ in DAY 12 Lecture #18). Using symmetry about $\theta = 0$:
> $$A = 2 \int_0^{\pi/2} \int_0^{4\sqrt{\cos\theta}} r\,dr\,d\theta = 2 \int_0^{\pi/2} \left[\frac{r^2}{2}\right]_0^{4\sqrt{\cos\theta}} d\theta = \int_0^{\pi/2} 16\cos\theta\,d\theta$$
> Integrate over $[0, \pi/2]$:
> $$A = 16\left[\sin\theta\right]_0^{\pi/2} = 16(1 - 0) = 16$$
>
> > [!success] Answer
> > (a) $\boxed{32\pi\text{ sq. units}}$; (b) $\boxed{2\pi\text{ sq. units}}$; (c) $\boxed{16\text{ sq. units}}$

> [!example] Worked Example 4. Converting Cartesian double integrals to polar coordinates
> Convert each Cartesian integral to polar coordinates and evaluate:  
> **(a)** $\displaystyle \iint_D e^{-(x^2 + y^2)}\,dA$, where $D$ is the first-quadrant disk sector $x^2 + y^2 \le 4$, $x \ge 0$, $y \ge 0$;  
> **(b)** $\displaystyle \int_0^2 \int_0^{\sqrt{4 - x^2}} \sqrt{x^2 + y^2}\,dy\,dx$.
>
> **Basis.** Replace $x^2 + y^2 = r^2$, $dA = r\,dr\,d\theta$, and express the first-quadrant disk of radius $2$ as $0 \le r \le 2$, $0 \le \theta \le \pi/2$.
>
> **(a) $\displaystyle \iint_D e^{-(x^2 + y^2)}\,dA$ over $x^2 + y^2 \le 4,\; x \ge 0,\; y \ge 0$:**
> In polar coordinates, the integrand is $e^{-r^2}$ and the area element is $r\,dr\,d\theta$:
> $$\iint_D e^{-(x^2 + y^2)}\,dA = \int_0^{\pi/2} \int_0^2 e^{-r^2}\,r\,dr\,d\theta = \left(\int_0^{\pi/2} d\theta\right)\left(\int_0^2 r e^{-r^2}\,dr\right)$$
> Substitute $u = -r^2$, $du = -2r\,dr$ in the $r$-integral:
> $$\frac{\pi}{2}\left[-\frac{1}{2}e^{-r^2}\right]_0^2 = \frac{\pi}{2}\cdot \frac{1}{2}\left(1 - e^{-4}\right) = \frac{\pi}{4}\left(1 - e^{-4}\right) \approx 0.7710$$
>
> **(b) $\displaystyle \int_0^2 \int_0^{\sqrt{4 - x^2}} \sqrt{x^2 + y^2}\,dy\,dx$:**
> The Cartesian limits $0 \le x \le 2$ and $0 \le y \le \sqrt{4 - x^2}$ cover the same first-quadrant quarter-disk $0 \le r \le 2$, $0 \le \theta \le \pi/2$. Since $\sqrt{x^2 + y^2} = r$:
> $$\int_0^{\pi/2} \int_0^2 (r)\cdot r\,dr\,d\theta = \left(\int_0^{\pi/2} d\theta\right)\left(\int_0^2 r^2\,dr\right) = \left(\frac{\pi}{2}\right)\left[\frac{r^3}{3}\right]_0^2 = \frac{\pi}{2}\cdot\frac{8}{3} = \frac{4\pi}{3} \approx 4.1888$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{\pi}{4}(1 - e^{-4}) \approx 0.7710}$; (b) $\boxed{\dfrac{4\pi}{3} \approx 4.1888}$

---

## 3. Change of variables and the Jacobian determinant

### 3.1 General 2D transformations and the Jacobian

Polar coordinates succeed because circular boundaries turn into constant limits $r = a$ and $\theta = \alpha$. When a region is bounded by slanted parallel lines ($x - y = c_1$, $x + 2y = c_2$) or hyperbolas ($xy = c_1$, $y/x = c_2$), a custom substitution $(x, y) = T(u, v)$ turns the boundary into a simple rectangle $S$ in the $uv$-plane. Because $T$ stretches, shears, or rotates small rectangles of area $\Delta u\,\Delta v$, we must multiply by the local area magnification factor.

> [!info] The 2D Jacobian determinant and Change of Variables Theorem
> Let $T(u, v) = \bigl(x(u, v),\, y(u, v)\bigr)$ be a $C^1$ one-to-one transformation mapping a region $S$ in the $uv$-plane onto a region $R$ in the $xy$-plane. The **Jacobian** of $T$ is the $2 \times 2$ determinant of first partial derivatives:
> $$\frac{\partial(x, y)}{\partial(u, v)} = \begin{vmatrix} \dfrac{\partial x}{\partial u} & \dfrac{\partial x}{\partial v} \\ \dfrac{\partial y}{\partial u} & \dfrac{\partial y}{\partial v} \end{vmatrix} = \frac{\partial x}{\partial u}\frac{\partial y}{\partial v} - \frac{\partial x}{\partial v}\frac{\partial y}{\partial u}$$
> The area elements are related by $dA = \left|\dfrac{\partial(x, y)}{\partial(u, v)}\right| du\,dv$, and the **Change of Variables formula** states:
> $$\iint_R f(x, y)\,dx\,dy = \iint_S f\bigl(x(u, v),\, y(u, v)\bigr)\left|\frac{\partial(x, y)}{\partial(u, v)}\right| du\,dv$$

Notice the **absolute value bars** around the Jacobian determinant: area scaling is always non-negative even if a substitution reverses orientation and produces a negative determinant.

### 3.2 Inverse Jacobian shortcut

Often the problem hands you $u(x, y)$ and $v(x, y)$ directly from the boundary equations (for example, $u = xy$ and $v = y/x$), whereas the integral formula needs $\frac{\partial(x, y)}{\partial(u, v)}$. When $T$ is invertible with nonzero Jacobian, the matrix of partials of $(u, v)$ with respect to $(x, y)$ is the inverse matrix of the partials of $(x, y)$ with respect to $(u, v)$, so their determinants are reciprocals:

$$\frac{\partial(x, y)}{\partial(u, v)} = \left[\frac{\partial(u, v)}{\partial(x, y)}\right]^{-1} = \frac{1}{\begin{vmatrix} u_x & u_y \\ v_x & v_y \end{vmatrix}}$$

> [!tip] Quick fact
> - **Inverse Jacobian saves algebra:** if you define $u = g(x, y)$ and $v = h(x, y)$ from the boundary lines, compute $\frac{\partial(u, v)}{\partial(x, y)}$ first and take its reciprocal. You do not need to solve for $x(u, v)$ and $y(u, v)$ just to get the scaling factor.
> - **Forgetting the absolute value flips signs:** if $u = x - y$ and $v = x + y$, $\frac{\partial(u, v)}{\partial(x, y)} = 2$, whereas swapping $u$ and $v$ gives $-2$; always take $\left|\frac{\partial(x, y)}{\partial(u, v)}\right|$.

![[c2-6-03.png|600]]
*(a) Simple rectangle $S = [1, 4] \times [1, 4]$ in the $uv$-plane under $u = xy$, $v = y/x$. (b) Corresponding curved first-quadrant region $R$ bounded by $xy = 1$, $xy = 4$, $y = x$, and $y = 4x$, where $dA = \left|\frac{\partial(x,y)}{\partial(u,v)}\right|du\,dv = \frac{1}{2v}\,du\,dv$ (Worked Example 5c).*

> [!example] Worked Example 5. Jacobian determinants and change of variables
> **(a)** Verify that the polar transformation $x = r\cos\theta$, $y = r\sin\theta$ has Jacobian magnitude $r$.  
> **(b)** Evaluate $\displaystyle \iint_R (x + y)\,dA$, where $R$ is the parallelogram bounded by $x - y = 0$, $x - y = 2$, $x + 2y = 0$, and $x + 2y = 3$.  
> **(c)** Evaluate $\displaystyle \iint_R xy\,dA$, where $R$ is the first-quadrant region bounded by $xy = 1$, $xy = 4$, $y = x$, and $y = 4x$.
>
> **Basis.** Compute $\left|\frac{\partial(x, y)}{\partial(u, v)}\right|$ directly (or via $\left|\frac{\partial(u, v)}{\partial(x, y)}\right|^{-1}$), transform the integrand into $(u, v)$, and integrate over the resulting constant-limit rectangle $S$.
>
> **(a) Polar Jacobian ($x = r\cos\theta$, $y = r\sin\theta$, $r \ge 0$):**
> Compute the determinant of first partials with respect to $(r, \theta)$:
> $$\frac{\partial(x, y)}{\partial(r, \theta)} = \begin{vmatrix} \cos\theta & -r\sin\theta \\ \sin\theta & r\cos\theta \end{vmatrix} = r\cos^2\theta - (-r\sin^2\theta) = r(\cos^2\theta + \sin^2\theta) = r$$
> Because $r \ge 0$, $|J| = r$ and $dA = r\,dr\,d\theta$.
>
> **(b) Parallelogram region ($u = x - y \in [0, 2]$, $v = x + 2y \in [0, 3]$):**
> Solve the linear system for $(x, y)$: subtracting $u = x - y$ from $v = x + 2y$ gives $3y = v - u$, so
> $$y = \frac{v - u}{3}, \qquad x = u + y = \frac{2u + v}{3}$$
> Then $x + y = \frac{u + 2v}{3}$, and the Jacobian is
> $$\frac{\partial(x, y)}{\partial(u, v)} = \begin{vmatrix} 2/3 & 1/3 \\ -1/3 & 1/3 \end{vmatrix} = \frac{2}{9} - \left(-\frac{1}{9}\right) = \frac{3}{9} = \frac{1}{3}$$
> Integrate over the rectangle $0 \le u \le 2$, $0 \le v \le 3$:
> $$\iint_R (x + y)\,dA = \int_0^3 \int_0^2 \left(\frac{u + 2v}{3}\right)\left|\frac{1}{3}\right|\,du\,dv = \frac{1}{9}\int_0^3 \left[\frac{u^2}{2} + 2vu\right]_{u=0}^{u=2} dv$$
> $$\frac{1}{9}\int_0^3 (2 + 4v)\,dv = \frac{1}{9}\left[2v + 2v^2\right]_0^3 = \frac{1}{9}(6 + 18) = \frac{24}{9} = \frac{8}{3}$$
>
> **(c) Hyperbolic-ray region ($u = xy \in [1, 4]$, $v = y/x \in [1, 4]$ in Q1):**
> Note $y = x \implies v = 1$ and $y = 4x \implies v = 4$. Use the inverse Jacobian first:
> $$\frac{\partial(u, v)}{\partial(x, y)} = \begin{vmatrix} y & x \\ -y/x^2 & 1/x \end{vmatrix} = \frac{y}{x} - \left(-\frac{y}{x}\right) = \frac{2y}{x} = 2v$$
> Taking the reciprocal gives $\left|\dfrac{\partial(x, y)}{\partial(u, v)}\right| = \dfrac{1}{2v}$ (since $v > 0$ in Q1). Transform the integrand $xy = u$ and integrate over $S = [1, 4] \times [1, 4]$:
> $$\iint_R xy\,dA = \int_1^4 \int_1^4 u\left(\frac{1}{2v}\right) du\,dv = \frac{1}{2}\left(\int_1^4 u\,du\right)\left(\int_1^4 \frac{1}{v}\,dv\right)$$
> Evaluate both factors:
> $$\frac{1}{2}\left[\frac{u^2}{2}\right]_1^4 \left[\ln v\right]_1^4 = \frac{1}{2}\left(\frac{16 - 1}{2}\right)(\ln 4 - 0) = \frac{15}{4}\ln 4 \approx 5.1986$$
>
> > [!success] Answer
> > (a) $\boxed{\left|\dfrac{\partial(x, y)}{\partial(r, \theta)}\right| = r}$; (b) $\boxed{\dfrac{8}{3}}$; (c) $\boxed{\dfrac{15}{4}\ln 4 \approx 5.1986}$

---

## 4. Triple integrals in rectangular, cylindrical, and spherical coordinates

### 4.1 Rectangular triple integrals

Extending double integrals to three dimensions partitions a bounded solid $E \subset \mathbb{R}^3$ into small boxes of volume $\Delta V = \Delta x\,\Delta y\,\Delta z$. There are **$3! = 6$ possible integration orders** ($dz\,dy\,dx$, $dz\,dx\,dy$, $dx\,dz\,dy$, etc.).

> [!info] Triple integral in rectangular coordinates
> If $f(x, y, z)$ is continuous over a $z$-simple solid $E = \{(x, y, z) \mid (x, y) \in D,\; u_1(x, y) \le z \le u_2(x, y)\}$, then:
> $$\iiint_E f(x, y, z)\,dV = \iint_D \left[\int_{u_1(x, y)}^{u_2(x, y)} f(x, y, z)\,dz\right] dA$$
> Over a rectangular box $B = [a, b] \times [c, d] \times [p, q]$ with continuous $f$, all six integration orders yield the same value; if $f(x, y, z) = g(x)h(y)k(z)$, the integral factors into three 1D definite integrals.

Setting $f(x, y, z) = 1$ gives the **volume** of the solid $E$: $V = \iiint_E dV$. When setting up a non-box region such as a tetrahedron, integrate the first variable ($z$) from its bottom surface to its top surface, then project the shadow of $E$ onto the $xy$-plane to read the remaining 2D limits for $(x, y)$.

> [!tip] Quick fact
> - **Match differentials to limits inside-out:** in $\int_{-1}^2 \int_0^3 \int_0^1 xyz^2\,dx\,dz\,dy$, the innermost differential $dx$ pairs with $[0, 1]$, the middle $dz$ pairs with $[0, 3]$, and the outermost $dy$ pairs with $[-1, 2]$.
> - **Project to the coordinate plane:** for $z$-simple solids ($z_{\text{bot}}(x,y) \le z \le z_{\text{top}}(x,y)$), set $z = 0$ (or equate $z_{\text{top}} = z_{\text{bot}}$) to find the 2D boundary of the shadow $D$ in the $xy$-plane.

> [!example] Worked Example 6. Rectangular triple integrals *(Capote & Mandawe p. 220; DAY 12 Lecture Double Integration Sample 2)*
> Evaluate each triple integral:  
> **(a)** $\displaystyle \int_0^1 \int_0^2 \int_0^3 xyz\,dz\,dy\,dx$ *(Capote & Mandawe p. 220)*;[^capote-triple]  
> **(b)** $\displaystyle \int_{-1}^2 \int_0^3 \int_0^1 xyz^2\,dx\,dz\,dy$ *(DAY 12 Lecture, Double Integration Sample 2)*;  
> **(c)** Find the volume of the tetrahedron in the first octant bounded by the plane $2x + 3y + z = 6$ and the three coordinate planes *(board-format)*.
>
> **Basis.** Evaluate constant-limit boxes from the inside out (or factor separable products). For the tetrahedron in (c), express $z$ from $0$ to $6 - 2x - 3y$ and integrate over its triangular footprint in the $xy$-plane.
>
> **(a) $\displaystyle \int_0^1 \int_0^2 \int_0^3 xyz\,dz\,dy\,dx$ *(Capote & Mandawe p. 220)*:**
> Integrate with respect to $z$ from $0$ to $3$:
> $$\int_0^1 \int_0^2 \left[xy\frac{z^2}{2}\right]_{z=0}^{z=3} dy\,dx = \frac{9}{2}\int_0^1 \int_0^2 xy\,dy\,dx$$
> Integrate with respect to $y$ from $0$ to $2$:
> $$\frac{9}{2}\int_0^1 x\left[\frac{y^2}{2}\right]_{y=0}^{y=2} dx = \frac{9}{2}\int_0^1 2x\,dx = 9\int_0^1 x\,dx$$
> Integrate with respect to $x$ from $0$ to $1$:
> $$9\left[\frac{x^2}{2}\right]_0^1 = \frac{9}{2}$$
>
> **(b) $\displaystyle \int_{-1}^2 \int_0^3 \int_0^1 xyz^2\,dx\,dz\,dy$ *(DAY 12 Lecture, Double Integration Sample 2)*:**
> Factor the separable product over the rectangular box:
> $$\left(\int_{-1}^2 y\,dy\right)\left(\int_0^3 z^2\,dz\right)\left(\int_0^1 x\,dx\right) = \left[\frac{y^2}{2}\right]_{-1}^2 \left[\frac{z^3}{3}\right]_0^3 \left[\frac{x^2}{2}\right]_0^1$$
> Evaluate each factor:
> $$\left(\frac{4 - 1}{2}\right)\left(\frac{27 - 0}{3}\right)\left(\frac{1 - 0}{2}\right) = \left(\frac{3}{2}\right)(9)\left(\frac{1}{2}\right) = \frac{27}{4}$$
>
> **(c) Volume of the first-octant tetrahedron $2x + 3y + z = 6$:**
> In the first octant ($x, y, z \ge 0$), $z$ runs from $0$ to $6 - 2x - 3y$. Setting $z = 0$ gives the $xy$-shadow bounded by $2x + 3y = 6$, $x = 0$, and $y = 0$, so $0 \le y \le \frac{6 - 2x}{3}$ for $0 \le x \le 3$:
> $$V = \int_0^3 \int_0^{(6 - 2x)/3} \int_0^{6 - 2x - 3y} dz\,dy\,dx = \int_0^3 \int_0^{(6 - 2x)/3} (6 - 2x - 3y)\,dy\,dx$$
> Evaluate the $y$-integral:
> $$\int_0^3 \left[(6 - 2x)y - \frac{3}{2}y^2\right]_{y=0}^{y=(6-2x)/3} dx = \int_0^3 \left[\frac{(6 - 2x)^2}{3} - \frac{(6 - 2x)^2}{6}\right] dx = \frac{1}{6}\int_0^3 (6 - 2x)^2\,dx$$
> Evaluate the outer $x$-integral ($u = 6 - 2x$, $du = -2\,dx$):
> $$\frac{1}{6}\left[-\frac{(6 - 2x)^3}{6}\right]_0^3 = \frac{0 - (-216)}{36} = 6$$
> *(Sanity check: a tetrahedron with intercepts $a = 3, b = 2, c = 6$ has volume $\frac{1}{6}abc = \frac{1}{6}(3)(2)(6) = 6$.)*
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{9}{2}}$; (b) $\boxed{\dfrac{27}{4}}$; (c) $\boxed{6\text{ cu. units}}$

### 4.2 Cylindrical coordinates $(r, \theta, z)$

**Cylindrical coordinates** extend 2D polar coordinates $(r, \theta)$ straight upward along the $z$-axis:

$$x = r\cos\theta, \qquad y = r\sin\theta, \qquad z = z, \qquad r^2 = x^2 + y^2$$

Because $z$ maps identically to itself, the 3D Jacobian determinant equals the 2D polar Jacobian:

$$\frac{\partial(x, y, z)}{\partial(r, \theta, z)} = \begin{vmatrix} \cos\theta & -r\sin\theta & 0 \\ \sin\theta & r\cos\theta & 0 \\ 0 & 0 & 1 \end{vmatrix} = r \implies dV = r\,dz\,dr\,d\theta$$

> [!info] Triple integral in cylindrical coordinates
> If $E$ lies between $u_1(r, \theta) \le z \le u_2(r, \theta)$ over a polar footprint $D = \{(r, \theta) \mid \alpha \le \theta \le \beta,\; r_1(\theta) \le r \le r_2(\theta)\}$, then:
> $$\iiint_E f(x, y, z)\,dV = \int_\alpha^\beta \int_{r_1(\theta)}^{r_2(\theta)} \int_{u_1(r, \theta)}^{u_2(r, \theta)} f(r\cos\theta,\,r\sin\theta,\,z)\,r\,dz\,dr\,d\theta$$

Use cylindrical coordinates whenever $E$ or the integrand has **axial symmetry about the $z$-axis**, such as circular cylinders ($r = a$), paraboloids ($z = r^2$), and cones ($z = kr$).

### 4.3 Spherical coordinates $(\rho, \phi, \theta)$

**Spherical coordinates** locate a point $P$ by its radial distance $\rho \ge 0$ from the origin, its polar (colatitude) angle $\phi \in [0, \pi]$ measured **downward from the positive $z$-axis**, and its azimuthal angle $\theta \in [0, 2\pi)$ measured counterclockwise from the positive $x$-axis in the $xy$-plane. Projecting $\rho$ onto the $xy$-plane gives the cylindrical radius $r = \rho\sin\phi$, while its $z$-component is $z = \rho\cos\phi$:

$$x = \rho\sin\phi\cos\theta, \qquad y = \rho\sin\phi\sin\theta, \qquad z = \rho\cos\phi, \qquad x^2 + y^2 + z^2 = \rho^2$$

The 3D Jacobian of the spherical transformation has magnitude $\rho^2\sin\phi$:

$$\left|\frac{\partial(x, y, z)}{\partial(\rho, \phi, \theta)}\right| = \rho^2\sin\phi \implies dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$$

> [!info] Triple integral in spherical coordinates
> Over a spherical wedge $E = \{(\rho, \phi, \theta) \mid \alpha \le \theta \le \beta,\; \phi_1 \le \phi \le \phi_2,\; \rho_1(\phi, \theta) \le \rho \le \rho_2(\phi, \theta)\}$:
> $$\iiint_E f(x, y, z)\,dV = \int_\alpha^\beta \int_{\phi_1}^{\phi_2} \int_{\rho_1}^{\rho_2} f(\rho\sin\phi\cos\theta,\,\rho\sin\phi\sin\theta,\,\rho\cos\phi)\,\rho^2\sin\phi\,d\rho\,d\phi\,d\theta$$

> [!note] Math vs. physics/ISO spherical notation
> Engineering mathematics textbooks (and the Philippine ME board curriculum) write $(\rho, \phi, \theta)$ with $\phi \in [0, \pi]$ from the $+z$-axis and $\theta \in [0, 2\pi)$ in the $xy$-plane. Physics and ISO 80000-2 texts often swap the two Greek letters, using $(r, \theta, \phi)$ where $\theta$ is the polar angle from $+z$ and $\phi$ is the azimuth. Always check which angle goes from $0$ to $\pi$ before writing $\sin\phi\,d\phi$ vs. $\sin\theta\,d\theta$.

> [!tip] Quick fact
> - **Don't forget the coordinate-specific $dV$ factor:** rectangular uses $1$, cylindrical uses **$r$**, and spherical uses **$\rho^2\sin\phi$**.
> - **Quick spherical surface equations:** a sphere of radius $a$ centered at the origin is $\rho = a$; the upper half of the cone $z = \sqrt{x^2 + y^2}$ is $\phi = \pi/4$; the $xy$-plane is $\phi = \pi/2$.

![[c2-6-04.png|600]]
*(a) Cylindrical volume element $dV = r\,dz\,dr\,d\theta$ built from radial thickness $dr$, arc length $r\,d\theta$, and height $dz$. (b) Spherical coordinates $(\rho, \phi, \theta)$ showing $\rho$ from the origin, $\phi \in [0, \pi]$ from the $+z$-axis, and $\theta \in [0, 2\pi)$ in the $xy$-plane, with $dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$.*

> [!example] Worked Example 7. Cylindrical and spherical triple integrals
> **(a) Cylindrical:** Find the volume of the solid $E$ bounded below by the paraboloid $z = x^2 + y^2$ and above by the plane $z = 4$.  
> **(b) Spherical:** Find the volume of the solid $E$ lying inside the sphere $x^2 + y^2 + z^2 = 16$ and above the cone $z = \sqrt{x^2 + y^2}$.
>
> **Basis.** Match the symmetry of each solid: paraboloid + plane ($z = r^2$ to $z = 4$) uses cylindrical coordinates with $dV = r\,dz\,dr\,d\theta$; sphere + cone ($\rho = 4$, $\phi = \pi/4$) uses spherical coordinates with $dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$.
>
> **(a) Paraboloid $z = x^2 + y^2$ below $z = 4$ (cylindrical):**
> Equating $z = r^2$ and $z = 4$ gives the rim $r^2 = 4 \implies r = 2$. Thus $E$ has $0 \le \theta \le 2\pi$, $0 \le r \le 2$, and $r^2 \le z \le 4$:
> $$V = \int_0^{2\pi} \int_0^2 \int_{r^2}^4 r\,dz\,dr\,d\theta = \left(\int_0^{2\pi} d\theta\right)\int_0^2 r(4 - r^2)\,dr$$
> Integrate over $r$ and $\theta$:
> $$V = 2\pi \int_0^2 (4r - r^3)\,dr = 2\pi \left[2r^2 - \frac{r^4}{4}\right]_0^2 = 2\pi(8 - 4) = 8\pi \approx 25.1327$$
>
> **(b) Inside $x^2 + y^2 + z^2 = 16$ and above $z = \sqrt{x^2 + y^2}$ (spherical):**
> In spherical coordinates, $x^2 + y^2 + z^2 = 16$ becomes $\rho = 4$, and $z = \sqrt{x^2 + y^2}$ becomes $\rho\cos\phi = \rho\sin\phi \implies \tan\phi = 1 \implies \phi = \pi/4$. Above the cone means $0 \le \phi \le \pi/4$, with $0 \le \rho \le 4$ and $0 \le \theta \le 2\pi$:
> $$V = \int_0^{2\pi} \int_0^{\pi/4} \int_0^4 \rho^2\sin\phi\,d\rho\,d\phi\,d\theta = \left(\int_0^{2\pi} d\theta\right)\left(\int_0^{\pi/4} \sin\phi\,d\phi\right)\left(\int_0^4 \rho^2\,d\rho\right)$$
> Evaluate the three separated integrals:
> $$V = (2\pi)\left[-\cos\phi\right]_0^{\pi/4}\left[\frac{\rho^3}{3}\right]_0^4 = 2\pi\left(1 - \frac{\sqrt{2}}{2}\right)\left(\frac{64}{3}\right) = \frac{64\pi}{3}\left(2 - \sqrt{2}\right) \approx 39.2598$$
>
> > [!success] Answer
> > (a) $\boxed{8\pi \approx 25.1327\text{ cu. units}}$; (b) $\boxed{\dfrac{64\pi}{3}(2 - \sqrt{2}) \approx 39.2598\text{ cu. units}}$

---

## 5. Applications of multiple integrals

### 5.1 Area and volume under $z = f(x, y)$

Multiple integrals compute area ($A = \iint_D dA$) and volume ($V = \iint_D [f_{\text{top}}(x,y) - f_{\text{bot}}(x,y)]\,dA$) without needing rotational symmetry. When a surface $z = f(x, y) \ge 0$ caps a region $D$ in the $xy$-plane, each differential column of footprint $dA = dx\,dy$ and height $f(x, y)$ contributes $dV = f(x, y)\,dA$.

### 5.2 Mass and center of mass of variable-density laminas and solids

A thin flat plate (**lamina**) occupying a region $D$ with surface mass density $\delta(x, y)$ (mass per unit area) has differential mass $dm = \delta(x, y)\,dA$. Summing $dm$ and its first moments about the $y$- and $x$-axes gives total mass and center of mass; setting $\delta = 1$ reduces directly to the **geometric centroid** of a plane area *(Capote & Mandawe p. 216; DAY 12 Lecture #19, Sample 1–2)*.

> [!info] Mass and center of mass (2D lamina and 3D solid)
> **For a 2D lamina $D$ with area density $\delta(x, y)$:**
> $$M = \iint_D \delta(x, y)\,dA, \qquad M_y = \iint_D x\,\delta(x, y)\,dA, \qquad M_x = \iint_D y\,\delta(x, y)\,dA, \qquad (\bar{x}, \bar{y}) = \left(\frac{M_y}{M},\; \frac{M_x}{M}\right)$$
> **For a 3D solid $E$ with volume density $\delta(x, y, z)$:**
> $$M = \iiint_E \delta(x, y, z)\,dV, \qquad \bar{x} = \frac{1}{M}\iiint_E x\,\delta\,dV, \qquad \bar{y} = \frac{1}{M}\iiint_E y\,\delta\,dV, \qquad \bar{z} = \frac{1}{M}\iiint_E z\,\delta\,dV$$

Notice the subscript convention: **$M_y$ is the moment about the $y$-axis**, so its lever arm is **$x$** ($\iint x\,\delta\,dA$), while **$M_x$ is the moment about the $x$-axis**, so its lever arm is **$y$** ($\iint y\,\delta\,dA$).

> [!example] Worked Example 8. Volume under a surface and plane-area centroid *(board-format; DAY 12 Lecture #19)*
> **(a)** Find the volume of the solid bounded by the surface $f(x, y) = 4 - \frac{1}{9}x^2 - \frac{1}{16}y^2$, the planes $x = 3$ and $y = 2$, and the three coordinate planes *(board-format)*.  
> **(b)** Find the centroid $(\bar{x}, \bar{y})$ of the first-quadrant area bounded by the parabola $x^2 = 4 - y$, the $x$-axis, and the $y$-axis using double integrals *(DAY 12 Lecture #19)*.
>
> **Basis.** In (a), integrate $f(x, y)$ over the rectangle $0 \le x \le 3$, $0 \le y \le 2$ (noting $f > 0$ everywhere on $[0, 3] \times [0, 2]$, since $f_{\min} = 4 - 1 - 1/4 = 2.75 > 0$). In (b), set $\delta = 1$ over $0 \le x \le 2$, $0 \le y \le 4 - x^2$ and evaluate $A$, $M_y$, and $M_x$.
>
> **(a) Volume under $f(x, y) = 4 - \frac{1}{9}x^2 - \frac{1}{16}y^2$ over $[0, 3] \times [0, 2]$:**
> Set up the double integral (shown in Figure 5a):
> $$V = \int_0^3 \int_0^2 \left(4 - \frac{x^2}{9} - \frac{y^2}{16}\right) dy\,dx$$
> Evaluate the inner $y$-integral:
> $$\int_0^3 \left[4y - \frac{x^2 y}{9} - \frac{y^3}{48}\right]_{y=0}^{y=2} dx = \int_0^3 \left(8 - \frac{2x^2}{9} - \frac{8}{48}\right) dx = \int_0^3 \left(\frac{47}{6} - \frac{2}{9}x^2\right) dx$$
> Evaluate the outer $x$-integral:
> $$\left[\frac{47}{6}x - \frac{2}{27}x^3\right]_0^3 = \frac{47}{2} - 2 = \frac{43}{2} = 21.5$$
>
> **(b) Centroid of $x^2 = 4 - y$ ($y = 4 - x^2$) in the first quadrant *(DAY 12 Lecture #19)*:**
> In the first quadrant, $y = 4 - x^2$ meets the axes at $(0, 4)$ and $(2, 0)$, so $0 \le x \le 2$ and $0 \le y \le 4 - x^2$:
> $$A = \int_0^2 \int_0^{4 - x^2} dy\,dx = \int_0^2 (4 - x^2)\,dx = \left[4x - \frac{x^3}{3}\right]_0^2 = 8 - \frac{8}{3} = \frac{16}{3}$$
> Compute the first moment about the $y$-axis ($M_y$):
> $$M_y = \int_0^2 \int_0^{4 - x^2} x\,dy\,dx = \int_0^2 x(4 - x^2)\,dx = \left[2x^2 - \frac{x^4}{4}\right]_0^2 = 8 - 4 = 4$$
> Compute the first moment about the $x$-axis ($M_x$):
> $$M_x = \int_0^2 \int_0^{4 - x^2} y\,dy\,dx = \int_0^2 \frac{(4 - x^2)^2}{2}\,dx = \frac{1}{2}\int_0^2 (16 - 8x^2 + x^4)\,dx = \frac{1}{2}\left[16x - \frac{8}{3}x^3 + \frac{x^5}{5}\right]_0^2 = \frac{1}{2}\left(32 - \frac{64}{3} + \frac{32}{5}\right) = \frac{128}{15}$$
> Divide by $A = 16/3$:
> $$\bar{x} = \frac{M_y}{A} = \frac{4}{16/3} = \frac{3}{4}, \qquad \bar{y} = \frac{M_x}{A} = \frac{128/15}{16/3} = \frac{8}{5}$$
>
> > [!success] Answer
> > (a) $\boxed{21.5\text{ cu. units}}$; (b) $\boxed{\left(\dfrac{3}{4},\; \dfrac{8}{5}\right)}$

### 5.3 Moments of inertia and radius of gyration

The **second moment (moment of inertia)** measures resistance to angular acceleration or bending by weighting each mass element $dm$ (or area element $dA$) by the **square of its perpendicular distance** to the reference axis.

> [!info] Moments of inertia (2D lamina/area and 3D solid)
> **2D lamina $D$ with density $\delta(x, y)$ (set $\delta = 1$ for plane area $I_x, I_y$):**
> $$I_x = \iint_D y^2\,\delta(x, y)\,dA, \qquad I_y = \iint_D x^2\,\delta(x, y)\,dA, \qquad I_0 = I_x + I_y = \iint_D (x^2 + y^2)\,\delta(x, y)\,dA$$
> **Radius of gyration:** $k_x = \sqrt{I_x / M}$ (or $\sqrt{I_x / A}$ for a plane area), $k_y = \sqrt{I_y / M}$.
>
> **3D solid $E$ with volume density $\delta(x, y, z)$:**[^capote-inertia3d]
> $$I_x = \iiint_E (y^2 + z^2)\,\delta\,dV, \qquad I_y = \iiint_E (x^2 + z^2)\,\delta\,dV, \qquad I_z = \iiint_E (x^2 + y^2)\,\delta\,dV$$

For any plane area in DAY 13, double integration computes $I_x = \iint y^2\,dA$ and $I_y = \iint x^2\,dA$ directly without needing to remember the $\frac{1}{3}y^3\,dx$ vertical-strip rule for $I_x$ vs. $x^2 y\,dx$ for $I_y$—the inner integral $\int_0^{y(x)} y^2\,dy = \frac{1}{3}y(x)^3$ generates that factor automatically. For axes parallel to a centroidal axis at distance $d$, the **Parallel Axis Theorem** gives $I = \bar{I} + A d^2$ (for example, DAY 13 Lecture #15–#18).

> [!tip] Quick fact
> - **Lever arm swaps axis letter:** $I_x$ integrates **$y^2$** (distance from the $x$-axis is $|y|$); $I_y$ integrates **$x^2$** (distance from the $y$-axis is $|x|$).
> - **3D axis distance uses two coordinates:** a point $(x, y, z)$ in 3D lies at distance $\sqrt{y^2 + z^2}$ from the $x$-axis, so 3D $I_x$ integrates $(y^2 + z^2)\,dm$, not $y^2\,dm$ alone.

> [!example] Worked Example 9. Moments of inertia and variable-density lamina *(DAY 13 Lecture #19, #20; Take-Home #11, #69, #70)*
> **(a)** Determine the moment of inertia $I_x$ about the $x$-axis of the plane area bounded by $x^2 = 4y$, the line $x = -4$, and the $x$-axis *(DAY 13 Lecture #19; Take-Home #11, #69)*.  
> **(b)** Find the moment of inertia $I_y$ with respect to the $y$-axis of the first-quadrant area bounded by $y^2 = 8x$ and $x = 2$ *(DAY 13 Lecture #20; Take-Home #70)*.  
> **(c)** A thin semicircular plate occupies $x^2 + y^2 \le a^2$, $y \ge 0$ ($a > 0$) and has variable area density $\delta(x, y) = k\sqrt{x^2 + y^2}$. Find its mass $M$ and center of mass $(\bar{x}, \bar{y})$.
>
> **Basis.** Set $\delta = 1$ in (a) and (b) and integrate $y^2\,dA$ and $x^2\,dA$ over the bounded regions. In (c), convert the semicircular plate to polar coordinates ($0 \le r \le a$, $0 \le \theta \le \pi$) so $\delta = kr$ and $dA = r\,dr\,d\theta$.
>
> **(a) $I_x$ for $x^2 = 4y$ ($y = x^2/4$), $x = -4$, and $y = 0$ *(DAY 13 Lecture #19)*:**
> Over $-4 \le x \le 0$, $y$ runs from $0$ to $x^2/4$:
> $$I_x = \int_{-4}^0 \int_0^{x^2/4} y^2\,dy\,dx = \int_{-4}^0 \left[\frac{y^3}{3}\right]_0^{x^2/4} dx = \frac{1}{192}\int_{-4}^0 x^6\,dx$$
> Integrate with respect to $x$:
> $$I_x = \frac{1}{192}\left[\frac{x^7}{7}\right]_{-4}^0 = \frac{0 - (-4)^7}{1344} = \frac{16\,384}{1344} = \frac{256}{21} \approx 12.1905$$
>
> **(b) $I_y$ for $y^2 = 8x$ ($x = y^2/8$) and $x = 2$ in Q1 *(DAY 13 Lecture #20)*:**
> At $x = 2$ in Q1, $y = \sqrt{16} = 4$, so using horizontal slices $dx\,dy$ gives $0 \le y \le 4$ and $y^2/8 \le x \le 2$:
> $$I_y = \int_0^4 \int_{y^2/8}^2 x^2\,dx\,dy = \int_0^4 \left[\frac{x^3}{3}\right]_{y^2/8}^2 dy = \frac{1}{3}\int_0^4 \left(8 - \frac{y^6}{512}\right) dy$$
> Integrate with respect to $y$:
> $$I_y = \frac{1}{3}\left[8y - \frac{y^7}{3584}\right]_0^4 = \frac{1}{3}\left(32 - \frac{16\,384}{3584}\right) = \frac{1}{3}\left(32 - \frac{32}{7}\right) = \frac{64}{7} \approx 9.1429$$
>
> **(c) Semicircular plate $r \le a$, $0 \le \theta \le \pi$ with $\delta = kr$:**
> By symmetry about the $y$-axis ($\delta$ is an even function of $x$), $\bar{x} = 0$. Compute total mass $M$:
> $$M = \int_0^\pi \int_0^a (kr)\,r\,dr\,d\theta = k\left(\int_0^\pi d\theta\right)\left(\int_0^a r^2\,dr\right) = k(\pi)\left(\frac{a^3}{3}\right) = \frac{k\pi a^3}{3}$$
> Compute the first moment $M_x = \iint y\,\delta\,dA$ using $y = r\sin\theta$:
> $$M_x = \int_0^\pi \int_0^a (r\sin\theta)(kr)\,r\,dr\,d\theta = k\left(\int_0^\pi \sin\theta\,d\theta\right)\left(\int_0^a r^3\,dr\right) = k(2)\left(\frac{a^4}{4}\right) = \frac{k a^4}{2}$$
> Divide $M_x$ by $M$:
> $$\bar{y} = \frac{M_x}{M} = \frac{k a^4 / 2}{k\pi a^3 / 3} = \frac{3a}{2\pi}$$
>
> > [!success] Answer
> > (a) $\boxed{I_x = \dfrac{256}{21} \approx 12.19}$; (b) $\boxed{I_y = \dfrac{64}{7} \approx 9.143}$; (c) $\boxed{M = \dfrac{1}{3}k\pi a^3,\; (\bar{x}, \bar{y}) = \left(0,\; \dfrac{3a}{2\pi}\right)}$

### 5.4 Surface area of $z = f(x, y)$

When a smooth surface $z = f(x, y)$ sits over a region $D$ in the $xy$-plane, a small rectangle of sides $dx$ and $dy$ in $D$ lifts to an approximately planar parallelogram on the tangent plane spanned by $\mathbf{u} = \langle dx,\, 0,\, f_x\,dx \rangle$ and $\mathbf{v} = \langle 0,\, dy,\, f_y\,dy \rangle$. Taking the cross product $\mathbf{u} \times \mathbf{v} = \langle -f_x,\, -f_y,\, 1 \rangle\,dx\,dy$ gives the differential surface patch area $dS = \|\mathbf{u} \times \mathbf{v}\|$:

> [!info] Surface area of a graph $z = f(x, y)$
> If $f$ and its first partial derivatives $f_x$ and $f_y$ are continuous on a closed bounded region $D$, the **surface area** of the portion of $z = f(x, y)$ over $D$ is:
> $$S = \iint_D \sqrt{1 + \left(\frac{\partial z}{\partial x}\right)^2 + \left(\frac{\partial z}{\partial y}\right)^2}\,dA$$

Note the distinction between two board formulas: **surface area of revolution** (a 1D curve $y = f(x)$ rotated about an axis, $S = 2\pi\int y\sqrt{1 + (y')^2}\,dx$, or Pappus's First Theorem *(Capote & Mandawe p. 219)*) applies only to axisymmetric surfaces, whereas $\iint_D \sqrt{1 + f_x^2 + f_y^2}\,dA$ handles any smooth surface $z = f(x, y)$ over any footprint $D$.

![[c2-6-05.png|600]]
*(a) Solid volume $V = 21.5$ under $z = 4 - \frac{x^2}{9} - \frac{y^2}{16}$ above the rectangle $[0, 3] \times [0, 2]$ (Worked Example 8a). (b) Tangent-plane parallelogram patch $dS = \sqrt{1 + f_x^2 + f_y^2}\,dx\,dy$ projected onto $dA = dx\,dy$ in the $xy$-plane.*

> [!example] Worked Example 10. Surface area of $z = f(x, y)$
> **(a)** Find the surface area of the part of the plane $2x + 2y + z = 6$ that lies in the first octant.  
> **(b)** Find the surface area of the paraboloid $z = x^2 + y^2$ that lies below the plane $z = 4$.
>
> **Basis.** Solve for $z = f(x, y)$, compute $f_x$ and $f_y$, determine the $xy$-projection $D$ where the surface exists, and evaluate $\iint_D \sqrt{1 + f_x^2 + f_y^2}\,dA$ (switching to polar coordinates in (b) because $D$ is a disk).
>
> **(a) Plane $z = 6 - 2x - 2y$ in the first octant:**
> Compute the first partials: $f_x = -2$ and $f_y = -2$, so
> $$\sqrt{1 + f_x^2 + f_y^2} = \sqrt{1 + (-2)^2 + (-2)^2} = \sqrt{9} = 3$$
> In the first octant ($z \ge 0$), $D$ is the triangle bounded by $2x + 2y = 6$ ($x + y = 3$), $x = 0$, and $y = 0$, which has area $A(D) = \frac{1}{2}(3)(3) = \frac{9}{2}$:
> $$S = \iint_D 3\,dA = 3\int_0^3 \int_0^{3 - x} dy\,dx = 3\left(\frac{9}{2}\right) = \frac{27}{2} = 13.5$$
>
> **(b) Paraboloid $z = x^2 + y^2$ below $z = 4$:**
> Here $f_x = 2x$ and $f_y = 2y$, so
> $$\sqrt{1 + f_x^2 + f_y^2} = \sqrt{1 + 4x^2 + 4y^2} = \sqrt{1 + 4r^2}$$
> The cut $z = 4$ gives $x^2 + y^2 = 4$, so $D$ is the disk $0 \le r \le 2$, $0 \le \theta \le 2\pi$. Convert to polar coordinates with $dA = r\,dr\,d\theta$:
> $$S = \int_0^{2\pi} \int_0^2 \sqrt{1 + 4r^2}\,r\,dr\,d\theta = 2\pi \int_0^2 r(1 + 4r^2)^{1/2}\,dr$$
> Substitute $u = 1 + 4r^2$, $du = 8r\,dr$ ($r = 0 \implies u = 1$, $r = 2 \implies u = 17$):
> $$S = 2\pi \cdot \frac{1}{8}\int_1^{17} u^{1/2}\,du = \frac{\pi}{4}\left[\frac{2}{3}u^{3/2}\right]_1^{17} = \frac{\pi}{6}\left(17\sqrt{17} - 1\right) \approx 36.1769$$
>
> > [!success] Answer
> > (a) $\boxed{13.5\text{ sq. units}}$; (b) $\boxed{\dfrac{\pi}{6}\left(17\sqrt{17} - 1\right) \approx 36.1769\text{ sq. units}}$

---

## 6. Self-checks

> [!question]- 1. Why cannot $\displaystyle \int_0^\pi \int_y^\pi \frac{\sin x}{x}\,dx\,dy$ be evaluated directly in $dx\,dy$ order, and what is its exact value after reversing the order?
> > [!success]- Answer
> > $\int \frac{\sin x}{x}\,dx$ has no elementary antiderivative. The inequality $0 \le y \le x \le \pi$ describes the triangle below $y = x$ for $0 \le x \le \pi$; reversing to $dy\,dx$ gives $\int_0^\pi \int_0^x \frac{\sin x}{x}\,dy\,dx = \int_0^\pi \frac{\sin x}{x}(x)\,dx = \int_0^\pi \sin x\,dx = \left[-\cos x\right]_0^\pi = 2$.

> [!question]- 2. A student converts $\iint_{x^2+y^2 \le 1} (x^2 + y^2)\,dx\,dy$ to polar coordinates as $\int_0^{2\pi} \int_0^1 r^2\,dr\,d\theta = \frac{2\pi}{3}$. What factor was omitted, and what is the true value?
> > [!success]- Answer
> > The Jacobian factor $r$ in $dA = r\,dr\,d\theta$ was omitted. The integrand $(x^2 + y^2)\,dA$ becomes $r^2 \cdot (r\,dr\,d\theta) = r^3\,dr\,d\theta$, giving $\int_0^{2\pi} \int_0^1 r^3\,dr\,d\theta = 2\pi \left[\frac{r^4}{4}\right]_0^1 = \frac{\pi}{2}$.

> [!question]- 3. When using the change of variables $u = x + y$, $v = y - x$ over a region $R$, a student computes $\frac{\partial(u, v)}{\partial(x, y)} = 2$ and therefore multiplies the transformed integral by $2\,du\,dv$. Identify both errors.
> > [!success]- Answer
> > First, $\frac{\partial(u, v)}{\partial(x, y)} = \begin{vmatrix} 1 & 1 \\ -1 & 1 \end{vmatrix} = 2$, so the required inverse factor is $\left|\frac{\partial(x, y)}{\partial(u, v)}\right| = \frac{1}{2}$, not $2$. Second, multiplying by $2$ instead of $\frac{1}{2}$ makes the result four times too large.

> [!question]- 4. A circular cylinder of radius $R$ and height $H$ centered on the $z$-axis ($0 \le z \le H$) is set up in cylindrical vs. spherical coordinates. Why is cylindrical integration faster here?
> > [!success]- Answer
> > In cylindrical coordinates, all three limits are constants: $0 \le \theta \le 2\pi$, $0 \le r \le R$, and $0 \le z \le H$. In spherical coordinates, the curved side wall $r = R$ becomes $\rho = R\csc\phi$ while the flat cap $z = H$ becomes $\rho = H\sec\phi$. Because the upper $\rho$-limit changes formula at the rim, the integral must split at $\phi = \arctan(R/H)$.

> [!question]- 5. Why does the polar area integral for $r = 2(\sin\theta + \cos\theta)$ use limits of span $\pi$ rather than $[0, 2\pi]$, whereas $r = 8\cos 2\theta$ uses $8$ half-petals over $[0, \pi/4]$?
> > [!success]- Answer
> > $r = 2(\sin\theta + \cos\theta)$ traces a circle passing through the pole, which closes after $\Delta\theta = \pi$ (integrating over $[0, 2\pi]$ sweeps the circle twice and doubles the area to $4\pi$). By contrast, $r = 8\cos 2\theta$ has even $n = 2$, producing $2n = 4$ petals ($8$ half-petals) over a full $2\pi$ period, each half-petal spanning $\Delta\theta = \pi/4$.

> [!question]- 6. What is the difference between $I_x$ for a flat plate in the $xy$-plane and $I_x$ for a 3D solid cylinder $x^2 + y^2 \le R^2$, $0 \le z \le H$?
> > [!success]- Answer
> > Every point in a flat plate in the $xy$-plane has $z = 0$, so its squared distance to the $x$-axis is $y^2 + 0^2 = y^2$ ($I_x = \iint y^2\delta\,dA$). In a 3D solid, points have nonzero $z$-coordinates, so the squared distance to the $x$-axis is $y^2 + z^2$ ($I_x = \iiint (y^2 + z^2)\delta\,dV$); omitting $z^2$ underestimates the 3D moment of inertia.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Rectangular double and triple iterated integrals
- **Spot it:** $\int_a^b \int_c^d f(x,y)\,dy\,dx$ or $\int_a^b \int_c^d \int_p^q f(x,y,z)\,dz\,dy\,dx$ with constant limits *(Capote & Mandawe p. 220; DAY 12 Lecture #8, #9, Sample 1–2)*.
- **3-Minute Steps:**
  1. Check if the integrand factors as $g(x)h(y)$ (or $g(x)h(y)k(z)$) over constant limits; if so, evaluate each 1D integral independently and multiply.
  2. Otherwise, integrate strictly inside-out, holding outer variables as constants and substituting the inner limits into the **inner** variable only.
  3. Sum/integrate the remaining 1D polynomial or trig terms over the outer limits.
- **Traps & conventions:** substituting the inner limits into the wrong variable; dropping the minus sign in $\int_0^\pi \sin y\,dy = [-\cos y]_0^\pi = +2$.
- **Sanity check:** for constant-limit $f > 0$, verify $f_{\min}\cdot\text{Area} \le I \le f_{\max}\cdot\text{Area}$.

### Pattern 2: Type I/II regions, volume under $z = f(x, y)$, and order reversal
- **Spot it:** variable inner limits ($0 \le x \le y$), "volume bounded by $z = f(x,y)$ and coordinate planes", or an inner integral with no elementary antiderivative ($e^{y^2}$, $\sin(x^2)$, $\frac{\sin x}{x}$).
- **3-Minute Steps:**
  1. Sketch the 2D shadow $D$ in the $xy$-plane and mark corner intersections.
  2. If the inner integral is elementary, integrate curve-to-curve inside, then constant-to-constant outside.
  3. If the inner integral is non-elementary, write the region inequalities from the sketch, reslice in the perpendicular direction ($dx\,dy \leftrightarrow dy\,dx$), and integrate.
- **Traps & conventions:** leaving a variable in the outer limits when reversing order; subtracting $f_{\text{bot}} - f_{\text{top}}$ instead of $f_{\text{top}} - f_{\text{bot}}$ for volume.
- **Sanity check:** check dimensions and sign—a volume integral with $z \ge 0$ must be strictly positive, and reversing order on a solvable integrand must give the identical number.

### Pattern 3: Polar double integrals and polar plane areas
- **Spot it:** circular/annular domains $x^2 + y^2 \le R^2$, integrand containing $x^2 + y^2$, or polar curves $r = a\cos n\theta$, $r = a(\sin\theta + \cos\theta)$, $r^2 = a^2\cos\theta$, $r^2 = a^2\cos 2\theta$ *(DAY 12 Lecture #17–#18, Sample 2–3)*.
- **3-Minute Steps:**
  1. Substitute $x = r\cos\theta$, $y = r\sin\theta$, $x^2 + y^2 = r^2$, and **$dA = r\,dr\,d\theta$**.
  2. For area of $r(\theta)$, solve $r(\theta) = 0$ (or $r^2 \ge 0$) to find one lobe's angular span $\theta \in [\theta_1, \theta_2]$, evaluate $\frac{1}{2}\int_{\theta_1}^{\theta_2} r^2\,d\theta$, and multiply by the number of lobes.
- **Traps & conventions:** forgetting the extra $r$ in $r\,dr\,d\theta$; integrating $r = a(\sin\theta + \cos\theta)$ or $r = a\cos\theta$ over $[0, 2\pi]$ instead of period $\pi$ (doubles the area); integrating $r^2 = a^2\cos\theta$ outside $[-\pi/2, \pi/2]$ where $r^2 < 0$.
- **Sanity check:** compare a rose or circle area against the enclosing disk $\pi R_{\max}^2$ (a 4-petal rose $r = a\cos 2\theta$ always occupies half the disk: $\frac{1}{2}\pi a^2$).

### Pattern 4: Jacobian change of variables and cylindrical/spherical 3D volumes
- **Spot it:** parallelogram/hyperbolic bounds ($u = x - y$, $v = x + 2y$; $xy = c$), or 3D solids involving cylinders, paraboloids, cones, and spheres.
- **3-Minute Steps:**
  1. For 2D substitution: define $u, v$ from the boundary equations, compute $\left|\frac{\partial(x,y)}{\partial(u,v)}\right| = \left|\frac{\partial(u,v)}{\partial(x,y)}\right|^{-1}$, and integrate over the constant $uv$-rectangle.
  2. For 3D: choose **cylindrical** ($dV = r\,dz\,dr\,d\theta$) for paraboloids/cylinders ($z = r^2$); choose **spherical** ($dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$) for spheres ($\rho = a$) and cones ($\phi = \text{const}$).
- **Traps & conventions:** using $\frac{\partial(u,v)}{\partial(x,y)}$ directly instead of its reciprocal; omitting $\sin\phi$ in spherical $dV$; mixing math $(\rho, \phi, \theta)$ with physics $(r, \theta, \phi)$.
- **Sanity check:** check units—Jacobian $\times du\,dv$ must have units of area, and $dV$ must have units of length$^3$ ($r\,dz\,dr\,d\theta$ and $\rho^2\sin\phi\,d\rho\,d\phi\,d\theta$ both have dimension $L^3$).

### Pattern 5: Centroids, moments of inertia, variable-density mass, and surface area
- **Spot it:** "centroid", "moment of inertia $I_x$ or $I_y$", "density $\delta(x,y)$", or "surface area of $z = f(x, y)$" *(DAY 12 Lecture #19; DAY 13 Lecture #19–#20)*.
- **3-Minute Steps:**
  1. Sketch the region $D$ and pick $dy\,dx$, $dx\,dy$, or polar $r\,dr\,d\theta$.
  2. Integrate $M = \iint \delta\,dA$, $M_y = \iint x\delta\,dA$, $M_x = \iint y\delta\,dA$ (for centroid, $\delta = 1$); for inertia, integrate $I_x = \iint y^2\delta\,dA$ and $I_y = \iint x^2\delta\,dA$.
  3. For surface area of $z = f(x,y)$, evaluate $f_x, f_y$ and integrate $\iint_D \sqrt{1 + f_x^2 + f_y^2}\,dA$.
- **Traps & conventions:** swapping $x^2$ and $y^2$ between $I_x$ and $I_y$; forgetting to divide $M_y, M_x$ by $M$ (or $A$); omitting the $1$ inside $\sqrt{1 + f_x^2 + f_y^2}$.
- **Sanity check:** the centroid $(\bar{x}, \bar{y})$ must lie inside the convex hull of $D$, and $I_x, I_y > 0$ always.

---

## Appendix A. Formula sheet

**Double integrals and Fubini's Theorem** *(Capote & Mandawe p. 220)*:
- Rectangular domain $R = [a, b] \times [c, d]$: $\displaystyle \iint_R f(x, y)\,dA = \int_a^b \int_c^d f(x, y)\,dy\,dx = \int_c^d \int_a^b f(x, y)\,dx\,dy$.
- Separable product on rectangle: $\displaystyle \int_a^b \int_c^d g(x)h(y)\,dy\,dx = \left(\int_a^b g(x)\,dx\right)\left(\int_c^d h(y)\,dy\right)$.
- Type I ($dy\,dx$): $\displaystyle \int_a^b \int_{g_1(x)}^{g_2(x)} f(x, y)\,dy\,dx$.
- Type II ($dx\,dy$): $\displaystyle \int_c^d \int_{h_1(y)}^{h_2(y)} f(x, y)\,dx\,dy$.

**Polar double integrals and Change of Variables** *(Capote & Mandawe p. 209)*:
- Polar coordinates: $x = r\cos\theta$, $y = r\sin\theta$, $x^2 + y^2 = r^2$, $dA = r\,dr\,d\theta$.
- Polar area: $\displaystyle A = \int_\alpha^\beta \int_0^{r(\theta)} r\,dr\,d\theta = \frac{1}{2}\int_\alpha^\beta r^2\,d\theta$.
- 2D Jacobian: $\displaystyle \frac{\partial(x, y)}{\partial(u, v)} = \frac{\partial x}{\partial u}\frac{\partial y}{\partial v} - \frac{\partial x}{\partial v}\frac{\partial y}{\partial u} = \left[\frac{\partial(u, v)}{\partial(x, y)}\right]^{-1}$.
- Change of variables: $\displaystyle \iint_R f(x, y)\,dx\,dy = \iint_S f\bigl(x(u, v), y(u, v)\bigr)\left|\frac{\partial(x, y)}{\partial(u, v)}\right| du\,dv$.

**Triple integrals (rectangular, cylindrical, spherical)** *(Capote & Mandawe p. 220)*:
- Rectangular volume element: $dV = dz\,dy\,dx$ (or any of the $6$ permutations).
- Cylindrical ($x = r\cos\theta$, $y = r\sin\theta$, $z = z$): $dV = r\,dz\,dr\,d\theta$.
- Spherical ($x = \rho\sin\phi\cos\theta$, $y = \rho\sin\phi\sin\theta$, $z = \rho\cos\phi$, $x^2+y^2+z^2 = \rho^2$): $dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$, with $0 \le \phi \le \pi$, $0 \le \theta < 2\pi$.

**Applications (area, volume, mass, centroid, inertia, surface area)** *(Capote & Mandawe pp. 208, 216–217)*:
- Plane area and solid volume: $A = \iint_D dA$, $V = \iint_D [f_{\text{top}}(x,y) - f_{\text{bot}}(x,y)]\,dA = \iiint_E dV$.
- 2D lamina mass and center of mass: $M = \iint_D \delta\,dA$, $\bar{x} = \dfrac{1}{M}\iint_D x\delta\,dA$, $\bar{y} = \dfrac{1}{M}\iint_D y\delta\,dA$ (set $\delta = 1$ for plane-area centroid).
- 3D solid mass and center of mass: $M = \iiint_E \delta\,dV$, $(\bar{x}, \bar{y}, \bar{z}) = \frac{1}{M}\iiint_E (x, y, z)\delta\,dV$.
- 2D moments of inertia: $I_x = \iint_D y^2\delta\,dA$, $I_y = \iint_D x^2\delta\,dA$, $I_0 = I_x + I_y = \iint_D (x^2 + y^2)\delta\,dA$, $k_x = \sqrt{I_x/M}$.
- 3D moments of inertia: $I_x = \iiint_E (y^2 + z^2)\delta\,dV$, $I_y = \iiint_E (x^2 + z^2)\delta\,dV$, $I_z = \iiint_E (x^2 + y^2)\delta\,dV$.
- Surface area of $z = f(x, y)$: $\displaystyle S = \iint_D \sqrt{1 + \left(\frac{\partial z}{\partial x}\right)^2 + \left(\frac{\partial z}{\partial y}\right)^2}\,dA$.

---

## Appendix B. Board traps

1. **Swapping limits without reslicing the region.** Reversing $\int_0^1 \int_x^1 f\,dy\,dx$ to $\int_x^1 \int_0^1 f\,dx\,dy$ puts a variable in the outer integral; always sketch $D$ and keep outer limits constant.
2. **Omitting the $r$ factor in polar $dA = r\,dr\,d\theta$.** Replacing $dx\,dy$ with $dr\,d\theta$ misses a factor of $r$ and gives the wrong area, volume, and moments.
3. **Integrating a period-$\pi$ polar curve over $[0, 2\pi]$.** Circles through the pole such as $r = 2(\sin\theta + \cos\theta)$ (DAY 12 Sample 3) or $r = a\cos\theta$, and odd-petal roses like $r = a\sin 3\theta$, close in $\Delta\theta = \pi$; using $[0, 2\pi]$ doubles the true area.
4. **Confusing one-loop $r^2 = 16\cos\theta$ with two-loop lemniscate $r^2 = a^2\cos 2\theta$.** In $r^2 = 16\cos\theta$ (DAY 12 Lecture #17), $\cos\theta \ge 0$ holds only on $[-\pi/2, \pi/2]$ (one loop, $A = 16$); $r^2 = 2a^2\cos 2\theta$ (#18) has two loops where $\cos 2\theta \ge 0$ ($A = 2a^2$).
5. **Treating Capote & Mandawe's $A = \frac{1}{2}\int_0^{\pi/2} r^2\,d\theta$ as universal.** That formula (p. 209) applies only to a single first-quadrant sector from $\theta = 0$ to $\pi/2$; general polar areas use $\frac{1}{2}\int_\alpha^\beta r^2\,d\theta$ over the true angular sweep.
6. **Using $\frac{\partial(u, v)}{\partial(x, y)}$ instead of its reciprocal, or dropping $|\cdot|$.** The $xy$-integral requires $\left|\frac{\partial(x, y)}{\partial(u, v)}\right| = \left|\frac{\partial(u, v)}{\partial(x, y)}\right|^{-1}$, always positive.
7. **Mispairing differentials and limits in triple integrals.** In $\int_{-1}^2 \int_0^3 \int_0^1 xyz^2\,dx\,dz\,dy$ (DAY 12 Sample 2), the innermost limits $[0, 1]$ belong to $dx$, not $dy$; Capote & Mandawe (p. 220) also print a middle-limit typo $\int_0^1\int_0^1$ on line 2 of their triple-integral example before recovering $2$ on line 3.
8. **Omitting $\sin\phi$ in spherical $dV = \rho^2\sin\phi\,d\rho\,d\phi\,d\theta$.** Writing $\rho^2\,d\rho\,d\phi\,d\theta$ omits the parallel-circle radius factor $\sin\phi$ and breaks sphere and cone volumes.
9. **Mixing math $(\rho, \phi, \theta)$ with physics $(r, \theta, \phi)$ angle names.** In calculus, $\phi \in [0, \pi]$ is measured from the $+z$-axis and $\theta \in [0, 2\pi)$ is in the $xy$-plane; check which angle carries the $\sin$ in $dV$.
10. **Swapping $x$ and $y$ in $M_x, M_y$ and $I_x, I_y$.** Moments *about the $x$-axis* measure perpendicular distance $y$ ($M_x = \iint y\delta\,dA$, $I_x = \iint y^2\delta\,dA$), whereas moments *about the $y$-axis* measure distance $x$.
11. **Applying the 2D $y^2$ inertia integrand to a 3D solid about the $x$-axis.** As flagged in Capote & Mandawe (p. 217), writing $I_x = \int y_c^2\,dV$ omits the $z$-coordinate; a 3D solid requires $I_x = \iiint (y^2 + z^2)\delta\,dV$.
12. **Forgetting the $1$ inside $\sqrt{1 + f_x^2 + f_y^2}$ for surface area.** Omitting $1$ turns surface area of a horizontal plane $z = c$ ($f_x = f_y = 0$) into $0$ instead of $A(D)$.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 8 | book p. 209 (PDF p. 116: XVI. Plane Areas in Polar Form) | Section 2.1; Example 3; Appendix A, B |
| Capote & Mandawe, Ch. 8 | book pp. 216–217 (PDF pp. 119–120: Centroids and Moment of Inertia) | Sections 5.2–5.3; Appendix A, B |
| Capote & Mandawe, Ch. 8 | book p. 220 (PDF p. 121: Definite Double Integrals & Definite Triple Integrals) | Sections 1.1, 4.1; Examples 1a, 6a; Appendix A, B |
| Capote & Mandawe, Ch. 8 | book pp. 195–208, 210–215, 218–219 (PDF pp. 109–116, 117–120) | not used here (antiderivatives, Wallis, 1D areas/volumes, pumping work, arc length, and Pappus belong to Packs 1–3) |

| Source | Problems | Used in |
|---|---|---|
| DAY 12 Integral Calculus 1, Lecture Problems | problems 8, 9; Double Integration Sample 1–2 | Sections 1.1, 4.1; Examples 1b–1d, 6b; Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | Polar Sample 2–3, problems 17–19 | Sections 2.2, 5.2; Examples 3a–3c, 8b; Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | remaining problems (1–7, 10–16, 20–21, centroid samples) | not used here (techniques, 1D area, arc length belong to Packs 1–3) |
| DAY 12 Integral Calculus 1, Take-Home Problems | problems 4, 8, 15, 18, 92, 97–98 (polar/centroid context) | Sections 2.2, 5.2; Examples 3a, 3c, 8b |
| DAY 13 Integral Calculus 2, Lecture Problems | problems 15–20 (moments of inertia) | Section 5.3; Examples 9a–9b |
| DAY 13 Integral Calculus 2, Take-Home Problems | problems 11, 16, 28, 30, 36, 43, 65–70, 93 (moments of inertia) | Section 5.3; Examples 9a–9b |
| DAY 13 Integral Calculus 2, Lecture & Take-Home Problems | remaining problems (volumes of revolution, surface of revolution, work, fluid force) | not used here (single-variable applications belong to Pack 3) |
| Standard multivariable calculus theory | Fubini's Theorem, Type I/II regions, order reversal, Jacobian determinant, cylindrical & spherical triple integrals, variable-density mass/COM/inertia, surface area $z = f(x, y)$ | Sections 1.1–1.3, 2.1–2.2, 3.1–3.2, 4.1–4.3, 5.1–5.4; Examples 2, 4, 5, 7, 8a, 9c, 10 |

[^capote-polar]: Capote & Mandawe (p. 209, Section XVI) print $A = \frac{1}{2}\int_0^{\pi/2} r^2\,d\theta$, which holds only for a single first-quadrant sector from $\theta = 0$ to $\pi/2$ as sketched beside the box. General polar regions require $A = \frac{1}{2}\int_\alpha^\beta r^2\,d\theta$ over the actual angular interval where $r(\theta)$ bounds the region. *(Capote & Mandawe p. 209)*

[^capote-triple]: Capote & Mandawe (p. 220, Definite Triple Integrals) correctly state the problem $\int_0^1 \int_0^2 \int_0^3 xyz\,dz\,dy\,dx$ and reach the correct answer $\frac{9}{2}$, but their second line misprints the middle upper limit as $\int_0^1 \int_0^1 \left[\frac{xyz^2}{2}\right]_0^3 dy\,dx$ before reverting to the true upper limit $2$ on the following line. *(Capote & Mandawe p. 220)*

[^capote-inertia3d]: Capote & Mandawe (p. 217, Moment of Inertia — Volume) write $I_x = \int_0^a y_c^2\,dV$ and $I_y = \int_0^a x_c^2\,dV$ by analogy with plane area strips. For a general 3D solid $E$, the squared distance from $(x, y, z)$ to the $x$-axis is $y^2 + z^2$ (not $y^2$ alone) and to the $y$-axis is $x^2 + z^2$, so the exact volume moments of inertia are $I_x = \iiint_E (y^2 + z^2)\delta\,dV$ and $I_y = \iiint_E (x^2 + z^2)\delta\,dV$. *(Capote & Mandawe p. 217)*
