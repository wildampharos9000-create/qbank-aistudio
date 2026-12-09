---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 1
semester: 1st Year - 1st Semester
topic: "Differential calculus"
subtopic: ["Derivatives & rules", "Maxima, minima & applications"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 173-176: tangents, normals, subtangent, subnormal, curvature, radius of curvature, circle of curvature)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (problems 8, 39, 42, 71, 81, 89, 102)"
  - "DAY 11 Differential Calculus 2, Lecture Problems (problems 1-3, 28-29)"
  - "DAY 11 Differential Calculus 2, Take-Home Problems (problems 15, 17, 25, 27, 32-33, 44, 46-47, 57, 68, 83, 90)"
tags:
  - Differential-calculus
  - Differential-geometry
  - Curvature
  - Mean-value-theorem
needs:
  - "[[Differentiation Fundamentals and Techniques]]"
---

# Differential geometry of plane curves and foundational theorems

> [!abstract] Overview
> - **Section 1 (Tangents, normals, subtangent, and subnormal):** equations of tangent and normal lines (explicit, implicit, and external-point tangents), tangency conditions between two curves, and the geometric segment lengths $S_T$, $S_N$, $L_T$, and $L_N$.
> - **Section 2 (Angle of intersection):** inclination with the coordinate axes, the acute angle between two intersecting curves, and the orthogonality condition $m_1 m_2 = -1$.
> - **Section 3 (Curvature and circle of curvature):** curvature $\kappa$, radius of curvature $R$ in Cartesian, parametric, and polar forms, center of curvature $(a, b)$, and the osculating circle.
> - **Section 4 (Evolutes, involutes, and envelopes):** the evolute as locus of centers of curvature and envelope of normals, involutes by string unwinding, and the partial-derivative method for envelopes of one-parameter curve families.
> - **Section 5 (Foundational theorems):** Extreme Value Theorem (EVT), Fermat's Theorem on stationary points, Rolle's Theorem, Lagrange's Mean Value Theorem (MVT), and Cauchy's Generalized Mean Value Theorem.
> - **Worked examples and review tools:** 8 multi-part worked examples, 6 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Curve sketching, related rates, and optimization belong to Calculus 1 Pack 4; differentials, Newton-Raphson, and L'Hôpital's rule belong to Pack 5; partial differentiation belongs to Pack 6; space curves, torsion, and Frenet-Serret formulas belong to Advanced Engineering Mathematics.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 173–176, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Take-Home Problems and DAY 11 *Differential Calculus 2* Lecture and Take-Home Problems (cited by day and problem number). Sections 2, 4, and 5 follow standard first-calculus-course theory where the Philippine reviewer omits derivations or theorem statements; the board problems fix the calculation depth.

**How to read this pack.** Sections 1 through 3 carry the heaviest board calculation load (tangent/normal equations, orthogonal curves, and radius of curvature). Section 4 connects curvature to evolutes, involutes, and envelopes, which appear both as conceptual MCQs and as algebraic locus problems. Section 5 establishes the five existence theorems that justify curve sketching (Pack 4) and L'Hôpital's rule (Pack 5).

**Assumed background.** Limit evaluation and continuity on closed intervals ([[Limits and Continuity]]); explicit, implicit, and parametric differentiation and second derivatives ([[Differentiation Fundamentals and Techniques]]); slopes, point-slope lines, and conic sections ([[Analytic Geometry]]); radian measure and trigonometric identities ([[Plane and Spherical Trigonometry]]).

---

## 1. Tangents, normals, subtangent, and subnormal

### 1.1 Equations of tangent and normal lines

From [[Differentiation Fundamentals and Techniques]], the derivative evaluated at a point $P_1(x_1, y_1)$ on a smooth curve gives the **slope of the tangent line** at $P_1$. Because the normal line is perpendicular to the tangent line at the same point of contact, its slope is the negative reciprocal *(Capote & Mandawe pp. 173–174, Section XI)*.

> [!info] Tangent line and normal line at $P_1(x_1, y_1)$
> Let $y = f(x)$ (or an implicit curve $F(x, y) = 0$) be differentiable at $P_1(x_1, y_1)$ with tangent slope $m_t = m_1 = \left.\dfrac{dy}{dx}\right|_{(x_1, y_1)}$.
>
> - **Tangent line:** the straight line passing through $P_1(x_1, y_1)$ with slope $m_t$:
> $$y - y_1 = m_t(x - x_1)$$
> - **Normal line:** the straight line passing through $P_1(x_1, y_1)$ perpendicular to the tangent line, with slope $m_n = -\dfrac{1}{m_t}$ (for $m_t \neq 0$):
> $$y - y_1 = -\frac{1}{m_t}(x - x_1)$$
>
> **Special cases:**
> - If $m_t = 0$, the tangent is **horizontal** ($y = y_1$) and the normal is **vertical** ($x = x_1$).
> - If $\left.\dfrac{dx}{dy}\right|_{(x_1, y_1)} = 0$, the tangent is **vertical** ($x = x_1$) and the normal is **horizontal** ($y = y_1$).

> [!tip] Quick fact
> - **Verify the point first:** before differentiating, check whether the given coordinates $(x_1, y_1)$ actually satisfy the curve equation. If they do, $(x_1, y_1)$ is the **point of tangency**. If they do not, $(x_1, y_1)$ is an **external point**, and you must introduce an unknown tangency point $(a, b)$ on the curve.
> - **Two curves are tangent** to each other at $(x_0, y_0)$ when they **share the point** ($f_1(x_0) = f_2(x_0)$) **and share the slope** ($f_1'(x_0) = f_2'(x_0)$).

Two board variations extend the basic point-slope formula:
1. **Tangent with a prescribed slope (parallel or perpendicular to a given line):** set $f'(x) = m_{\text{target}}$, solve for the abscissa $x_1$, and recover $y_1$ from the curve equation.
2. **Tangent from an external point $P_0(x_0, y_0)$ not on the curve:** assign an unknown point of contact $Q(a, f(a))$ on the curve, equate the secant slope $\dfrac{f(a) - y_0}{a - x_0}$ to the derivative $f'(a)$, solve for $a$, and write one tangent equation for each real root $a$.

> [!example] Worked Example 1. Tangent and normal lines at a point on a curve
> Find the requested tangent or normal line equations:  
> **(a)** Tangent and normal to $y^2 = 5x - 1$ at $(1, -2)$ *(DAY 11 Lecture #3)*;  
> **(b)** Normal to $y = \sin x$ at $(0, 0)$ *(DAY 11 Take-Home #17)*;  
> **(c)** Normal to $y = x^5 - x^4 + 1$ at $x = 2$ *(DAY 11 Take-Home #68)*.[^th68-typo]
>
> **Basis.** Confirm the point lies on the curve, differentiate (implicitly in (a), explicitly in (b) and (c)), and apply point-slope form.
>
> **(a) Implicit curve $y^2 = 5x - 1$ at $(1, -2)$:**
> Check the point: $(-2)^2 = 4$ and $5(1) - 1 = 4$, so $(1, -2)$ lies on the parabola.
> Differentiate both sides with respect to $x$:
> $$2y\frac{dy}{dx} = 5 \implies \frac{dy}{dx} = \frac{5}{2y}$$
> Evaluate at $(1, -2)$:
> $$m_t = \frac{5}{2(-2)} = -\frac{5}{4}, \qquad m_n = -\frac{1}{m_t} = \frac{4}{5}$$
> Tangent line:
> $$y - (-2) = -\frac{5}{4}(x - 1) \implies 4y + 8 = -5x + 5 \implies 5x + 4y + 3 = 0$$
> Normal line:
> $$y - (-2) = \frac{4}{5}(x - 1) \implies 5y + 10 = 4x - 4 \implies 4x - 5y - 14 = 0$$
>
> **(b) $y = \sin x$ at $(0, 0)$:**
> $$y' = \cos x \implies m_t = \cos 0 = 1 \implies m_n = -\frac{1}{1} = -1$$
> Normal line:
> $$y - 0 = -1(x - 0) \implies x + y = 0$$
>
> **(c) $y = x^5 - x^4 + 1$ at $x = 2$:**
> Find the ordinate at $x = 2$:
> $$y_1 = 2^5 - 2^4 + 1 = 32 - 16 + 1 = 17$$
> Differentiate and evaluate at $x = 2$:
> $$y' = 5x^4 - 4x^3 \implies m_t = 5(16) - 4(8) = 80 - 32 = 48 \implies m_n = -\frac{1}{48}$$
> Normal line:
> $$y - 17 = -\frac{1}{48}(x - 2)$$
>
> > [!success] Answer
> > (a) Tangent: $\boxed{5x + 4y + 3 = 0}$; Normal: $\boxed{4x - 5y - 14 = 0}$  
> > (b) $\boxed{x + y = 0}$  
> > (c) $\boxed{y - 17 = -\dfrac{1}{48}(x - 2)}$

> [!example] Worked Example 2. Tangency conditions and external-point tangents
> **(a)** Given $y_1 = 4x + 3$ and $y_2 = x^2 + C$, find $C$ such that $y_2$ is tangent to $y_1$ *(DAY 11 Lecture #1, Take-Home #32)*.  
> **(b)** Find the equations of the lines passing through the external point $P_0(3, 1)$ that are tangent to the hyperbola $xy = 4$ *(board-format example)*.  
> **(c)** At what value(s) of $x$ is the slope of $x^3 - 9x - y = 0$ equal to $18$ *(DAY 10 Take-Home #89)*?
>
> **Basis.** Equalize slopes first; in (a) enforce equal ordinates at the contact abscissa, and in (b) equate the secant slope from $P_0$ to the tangent slope at $(a, 4/a)$.
>
> **(a) Tangency constant $C$:**
> Equate slopes $y_1' = y_2'$:
> $$4 = 2x \implies x = 2$$
> At $x = 2$, the line has $y_1(2) = 4(2) + 3 = 11$. For the parabola to pass through $(2, 11)$:
> $$11 = 2^2 + C \implies C = 11 - 4 = 7$$
>
> **(b) Tangents from $P_0(3, 1)$ to $xy = 4$:**
> Check: $(3)(1) = 3 \neq 4$, so $P_0$ is outside the curve. Let $(a, 4/a)$ be a point of tangency ($a \neq 0$). Since $y = 4x^{-1}$, $y' = -4/x^2$, so the tangent slope at $x = a$ is $-4/a^2$.
> Equate this to the slope from $(3, 1)$ to $(a, 4/a)$:
> $$\frac{\frac{4}{a} - 1}{a - 3} = -\frac{4}{a^2}$$
> Multiply both sides by $a^2(a - 3)$:
> $$a(4 - a) = -4(a - 3) \implies 4a - a^2 = -4a + 12 \implies a^2 - 8a + 12 = 0$$
> Factoring $(a - 2)(a - 6) = 0$ yields $a = 2$ or $a = 6$.
> - At $a = 2$: contact point $(2, 2)$, slope $m_t = -4/4 = -1$:
> $$y - 2 = -1(x - 2) \implies x + y - 4 = 0$$
> - At $a = 6$: contact point $(6, 2/3)$, slope $m_t = -4/36 = -1/9$:
> $$y - \frac{2}{3} = -\frac{1}{9}(x - 6) \implies 9y - 6 = -x + 6 \implies x + 9y - 12 = 0$$
>
> **(c) Slope of $y = x^3 - 9x$ equal to $18$:**
> $$y' = 3x^2 - 9 = 18 \implies 3x^2 = 27 \implies x^2 = 9 \implies x = \pm 3$$
>
> > [!success] Answer
> > (a) $\boxed{C = 7}$  
> > (b) $\boxed{x + y - 4 = 0}$ and $\boxed{x + 9y - 12 = 0}$  
> > (c) $\boxed{x = 3 \text{ and } x = -3}$ ($x = 3$ in the positive-abscissa choice)

### 1.2 Subtangent, subnormal, tangent length, and normal length

Drop a perpendicular from $P(x_1, y_1)$ to $M(x_1, 0)$ on the $x$-axis, and let the tangent and normal lines meet the $x$-axis at $T$ and $N$, respectively *(Capote & Mandawe pp. 173–174)*.

![[c1-3-01-tangent-normal-subtangent-subnormal.png|520]]
*Geometry of the tangent segment $TP$, normal segment $PN$, subtangent $TM$, and subnormal $MN$ at $P(x_1, y_1)$.*

In the right triangle $\triangle TPN$ (right-angled at $P$), segment $PM$ of length $|y_1|$ is the altitude to the hypotenuse $TN$. If $\theta$ is the inclination angle of the tangent ($\tan\theta = m_t$):

- In $\triangle TMP$: $\tan\theta = \dfrac{y_1}{x_1 - x_T}$, so the signed horizontal projection from $T$ to $M$ is $\dfrac{y_1}{m_t}$.
- In $\triangle PMN$: because $\angle MPN = \theta$, $\tan\theta = \dfrac{x_N - x_1}{y_1}$, so the signed horizontal projection from $M$ to $N$ is $m_t y_1$.
- By the right-triangle altitude theorem on $\triangle TPN$, $(PM)^2 = (TM)(MN)$, so $S_T \cdot S_N = y_1^2$.

> [!info] Subtangent, subnormal, tangent length, and normal length
> At a point $P_1(x_1, y_1)$ on $y = f(x)$ where $m_1 = \left.\dfrac{dy}{dx}\right|_{(x_1, y_1)} \neq 0$:
>
> - **Subtangent ($S_T$):** the projection of the tangent segment $TP$ onto the $x$-axis:
> $$S_T = \left|\frac{y_1}{m_1}\right| \quad \left(\text{signed: } \frac{y_1}{m_1}\right)$$
> - **Subnormal ($S_N$):** the projection of the normal segment $PN$ onto the $x$-axis:
> $$S_N = \left|m_1 y_1\right| \quad \left(\text{signed: } m_1 y_1\right)$$
> - **Length of tangent ($L_T = |TP|$):**
> $$L_T = \sqrt{S_T^2 + y_1^2} = \left|\frac{y_1}{m_1}\right|\sqrt{1 + m_1^2}$$
> - **Length of normal ($L_N = |PN|$):**
> $$L_N = \sqrt{S_N^2 + y_1^2} = \left|y_1\right|\sqrt{1 + m_1^2}$$
> - **Altitude identity:**
> $$S_T \cdot S_N = y_1^2$$
> *(Capote & Mandawe p. 174, Section XI.3–5)*

> [!tip] Quick fact
> - **Sign convention:** Capote and Mandawe (p. 174) prints $S_T = \dfrac{y_1}{m_1}$ and $S_N = m_1 y_1$ without absolute value bars. When a problem asks for **length**, take the magnitude $|S_T|$ and $|S_N|$ so the result is nonnegative.
> - **Polar subtangent and subnormal** *(for polar curves $r = f(\theta)$)*: the polar subtangent is $\dfrac{r^2}{dr/d\theta}$ and the polar subnormal is $\dfrac{dr}{d\theta}$, measured along the line through the pole perpendicular to the radius vector.
> - **Geometric check:** in a parabola $y^2 = 4px$, the subnormal $S_N = y\,y' = 2p$ is **constant** at every point on the curve (half the latus rectum).

> [!example] Worked Example 3. Subtangent, subnormal, and segment lengths
> **(a)** For the parabola $y = \dfrac{x^2}{4}$ at $P(4, 4)$, find the lengths of the subtangent, subnormal, tangent segment, and normal segment, and verify $S_T \cdot S_N = y_1^2$ *(board-format example)*.  
> **(b)** Show that the parabola $y^2 = 12x$ has constant subnormal length equal to $6$ at every point (except the vertex), and compute $S_T$ and $S_N$ at $(3, 6)$ *(board-format example)*.
>
> **Basis.** Compute $m_1 = y'(x_1, y_1)$ and substitute into the segment formulas.
>
> **(a) $y = x^2/4$ at $(4, 4)$:**
> $$y' = \frac{2x}{4} = \frac{x}{2} \implies m_1 = \frac{4}{2} = 2$$
> $$S_T = \left|\frac{y_1}{m_1}\right| = \frac{4}{2} = 2$$
> $$S_N = |m_1 y_1| = 2(4) = 8$$
> Check altitude identity:
> $$S_T \cdot S_N = 2 \cdot 8 = 16 = 4^2 = y_1^2$$
> Tangent and normal lengths:
> $$L_T = \sqrt{S_T^2 + y_1^2} = \sqrt{2^2 + 4^2} = \sqrt{20} = 2\sqrt{5} \approx 4.472$$
> $$L_N = \sqrt{S_N^2 + y_1^2} = \sqrt{8^2 + 4^2} = \sqrt{80} = 4\sqrt{5} \approx 8.944$$
>
> **(b) $y^2 = 12x$:**
> Differentiate implicitly with respect to $x$:
> $$2y\,y' = 12 \implies y' = \frac{6}{y}$$
> Therefore, at any point $(x, y)$ with $y \neq 0$:
> $$S_N = |y\,y'| = \left|y\cdot\frac{6}{y}\right| = 6$$
> At $(3, 6)$, $m_1 = \dfrac{6}{6} = 1$, so $S_T = \dfrac{6}{1} = 6$ and $S_N = 1(6) = 6$.
>
> > [!success] Answer
> > (a) $S_T = \boxed{2}$, $S_N = \boxed{8}$, $L_T = \boxed{2\sqrt{5}}$, $L_N = \boxed{4\sqrt{5}}$; $S_T \cdot S_N = 16 = y_1^2$  
> > (b) $S_N = \boxed{6}$ everywhere ($y \neq 0$); at $(3, 6)$, $S_T = \boxed{6}$ and $S_N = \boxed{6}$

---

## 2. Angle of intersection between two curves

### 2.1 Angle with an axis and angle between intersecting curves

The **angle of intersection** of two plane curves at a common point $P(x_0, y_0)$ is defined as the **acute angle** $\phi$ ($0^\circ \le \phi \le 90^\circ$) between their tangent lines at $P$. Similarly, the angle at which a curve cuts the $x$-axis is the acute angle $\theta$ between its tangent line at the $x$-intercept and the $x$-axis, so $\tan\theta = |f'(x_{\text{int}})|$.

![[c1-3-02-angle-of-intersection.png|560]]
*Angle of intersection between two curves: (a) general intersection angle $\phi \approx 36.87^\circ$ for $y = x^2$ and $y^2 = x$ at $(1, 1)$; (b) orthogonal intersection ($\phi = 90^\circ$) for $x^2 - y^2 = 3$ and $xy = 2$ at $(2, 1)$.*

> [!info] Angle of intersection formula
> Let curves $C_1$ and $C_2$ intersect at $P(x_0, y_0)$, with finite tangent slopes $m_1 = f_1'(x_0)$ and $m_2 = f_2'(x_0)$. The acute angle $\phi$ between the two curves at $P$ satisfies:
> $$\tan\phi = \left|\frac{m_1 - m_2}{1 + m_1 m_2}\right|, \qquad 0^\circ \le \phi \le 90^\circ$$
>
> **Special cases:**
> - **Tangent curves ($\phi = 0^\circ$):** $m_1 = m_2$.
> - **Orthogonal / perpendicular curves ($\phi = 90^\circ$):** $1 + m_1 m_2 = 0$, i.e., $m_1 m_2 = -1$ (or one curve has a horizontal tangent $m_1 = 0$ and the other has a vertical tangent at $P$).

> [!tip] Quick fact
> - **Vertical tangent special case:** if $C_1$ has a vertical tangent at $P$ and $C_2$ has slope $m_2$, then $\alpha_1 = 90^\circ$ and $\tan\phi = \dfrac{1}{|m_2|}$ (or $\phi = 90^\circ - \arctan|m_2|$).
> - **Always solve the system first:** before computing $m_1$ and $m_2$, solve the two curve equations simultaneously to find the exact coordinates $(x_0, y_0)$ of every intersection point; the angle can differ at different intersection points.

> [!example] Worked Example 4. Angle with an axis, general intersection, and orthogonal curves
> **(a)** Find the acute angle at which the curve $y = 1 - 3x^2$ cuts the $x$-axis *(DAY 10 Take-Home #39)*.  
> **(b)** Find the acute angle of intersection between $y = x^2$ and $y^2 = x$ at $(1, 1)$ *(board-format example)*.  
> **(c)** What is the value of $k$ such that the curve $y_1$, whose derivative is $\dfrac{dy_1}{dx} = \dfrac{2}{13}\left(1 + \dfrac{5}{2}x - \dfrac{3}{2} - \dfrac{3}{4}k\right)$, is perpendicular to $y_2 = 2x$ at $(1, 1)$ *(DAY 11 Lecture #2, Take-Home #33)*?[^lec2-typo]
>
> **Basis.** Find the intersection coordinates, evaluate both slopes at the intersection, and apply $\tan\phi = \left|\dfrac{m_1 - m_2}{1 + m_1 m_2}\right|$ or $m_1 m_2 = -1$.
>
> **(a) Curve $y = 1 - 3x^2$ cutting the $x$-axis:**
> Set $y = 0$:
> $$1 - 3x^2 = 0 \implies x = \pm\frac{1}{\sqrt{3}}$$
> Differentiate: $y' = -6x$. At $x = \dfrac{1}{\sqrt{3}}$:
> $$m = -6\left(\frac{1}{\sqrt{3}}\right) = -2\sqrt{3}$$
> (By symmetry, $x = -1/\sqrt{3}$ gives $m = +2\sqrt{3}$.) The acute angle with the $x$-axis ($m_{\text{axis}} = 0$) is:
> $$\theta = \arctan(|m|) = \arctan(2\sqrt{3}) \approx \arctan(3.4641) \approx 73.90^\circ \approx 74^\circ$$
>
> **(b) Angle between $y = x^2$ and $y^2 = x$ at $(1, 1)$:**
> For $C_1: y = x^2$, $m_1 = 2x|_{x=1} = 2$.  
> For $C_2: y^2 = x$, $2y\,y' = 1 \implies m_2 = \dfrac{1}{2y}\Big|_{y=1} = \dfrac{1}{2}$.
> $$\tan\phi = \left|\frac{2 - \frac{1}{2}}{1 + 2\left(\frac{1}{2}\right)}\right| = \frac{3/2}{2} = \frac{3}{4}$$
> $$\phi = \arctan\left(\frac{3}{4}\right) \approx 36.87^\circ$$
> (Note: the two curves also intersect at $(0, 0)$, where $m_1 = 0$ and $C_2$ has a vertical tangent, so $\phi = 90^\circ$ at the origin.)
>
> **(c) Orthogonality condition for $k$:**
> At $x = 1$, $y_2 = 2x$ has slope $m_2 = 2$. Perpendicularity requires $m_1 = -\dfrac{1}{m_2} = -\dfrac{1}{2}$.
> Evaluate $\dfrac{dy_1}{dx}$ at $x = 1$:
> $$\frac{2}{13}\left(1 + \frac{5}{2}(1) - \frac{3}{2} - \frac{3}{4}k\right) = -\frac{1}{2}$$
> $$\frac{2}{13}\left(2 - \frac{3}{4}k\right) = -\frac{1}{2} \implies 2 - \frac{3}{4}k = -\frac{13}{4} \implies \frac{3}{4}k = \frac{21}{4} \implies k = 7$$
>
> > [!success] Answer
> > (a) $\boxed{73.90^\circ}$ (rounded to $74^\circ$)  
> > (b) $\boxed{36.87^\circ}$ at $(1, 1)$  
> > (c) $\boxed{k = 7}$

---

## 3. Curvature, radius of curvature, and circle of curvature

### 3.1 Curvature ($\kappa$) and radius of curvature ($R$)

Slope measures how fast a curve rises or falls; **curvature** measures how fast the curve **bends**. Let $\phi$ be the inclination angle of the tangent line ($\tan\phi = dy/dx$) and let $s$ be arc length along the curve. As a point moves along the curve by $\Delta s$, the tangent direction rotates by $\Delta\phi$.

> [!info] Curvature ($\kappa$) and radius of curvature ($R$)
> **Curvature** $\kappa$ (denoted $K$ in Capote & Mandawe) is the magnitude of the rate of change of the tangent inclination angle $\phi$ with respect to arc length $s$:
> $$\kappa = \left|\frac{d\phi}{ds}\right|$$
>
> The **radius of curvature** $R$ (sometimes denoted $\rho$) is the reciprocal of nonzero curvature:
> $$R = \frac{1}{\kappa} \qquad (\kappa \neq 0)$$
>
> Units: $\kappa$ has units $\text{m}^{-1}$ ($\text{rad/m}$); $R$ has units of length ($\text{m}$, $\text{ft}$, etc.). For a straight line, $\kappa = 0$ ($R = \infty$). For a circle of radius $r$, $\kappa = 1/r$ and $R = r$ everywhere.

To express $\kappa$ in Cartesian coordinates $y = f(x)$, use $\phi = \arctan(y')$ and $ds = \sqrt{1 + (y')^2}\,dx$:
$$\frac{d\phi}{ds} = \frac{d\phi/dx}{ds/dx} = \frac{\dfrac{y''}{1 + (y')^2}}{\sqrt{1 + (y')^2}} = \frac{y''}{\left[1 + (y')^2\right]^{3/2}}$$

Taking the absolute value gives the standard unsigned curvature. When a curve has a vertical tangent ($y'$ undefined), treat $x$ as a function of $y$, $x = g(y)$, and swap $x$ and $y$ in the formula. Substituting parametric derivatives $y' = \dot{y}/\dot{x}$ and $y'' = (\dot{x}\ddot{y} - \dot{y}\ddot{x})/(\dot{x})^3$ yields the parametric form; transforming $x = r\cos\theta$, $y = r\sin\theta$ yields the polar form.

| Coordinate form | Curvature $\kappa$ | Radius of curvature $R = 1/\kappa$ |
|---|---|---|
| **Cartesian $y = f(x)$** | $\kappa = \dfrac{\lvert y'' \rvert}{\left[1 + (y')^2\right]^{3/2}}$ | $R = \dfrac{\left[1 + (y')^2\right]^{3/2}}{\lvert y'' \rvert}$ |
| **Cartesian $x = g(y)$** | $\kappa = \dfrac{\lvert x'' \rvert}{\left[1 + (x')^2\right]^{3/2}}$ | $R = \dfrac{\left[1 + (x')^2\right]^{3/2}}{\lvert x'' \rvert}$ |
| **Parametric $x(t), y(t)$** | $\kappa = \dfrac{\lvert \dot{x}\ddot{y} - \dot{y}\ddot{x} \rvert}{\left[(\dot{x})^2 + (\dot{y})^2\right]^{3/2}}$ | $R = \dfrac{\left[(\dot{x})^2 + (\dot{y})^2\right]^{3/2}}{\lvert \dot{x}\ddot{y} - \dot{y}\ddot{x} \rvert}$ |
| **Polar $r = f(\theta)$** | $\kappa = \dfrac{\left\lvert r^2 + 2(r')^2 - r r'' \right\rvert}{\left[r^2 + (r')^2\right]^{3/2}}$ | $R = \dfrac{\left[r^2 + (r')^2\right]^{3/2}}{\left\lvert r^2 + 2(r')^2 - r r'' \right\rvert}$ |

*(Capote & Mandawe pp. 174–176, Sections XII–XIII)*[^curv-abs]

> [!tip] Quick fact
> - **Exact power $3/2$:** the denominator of $\kappa$ (and numerator of $R$) always carries the exponent **$3/2$**, never $1/2$ or $2$.
> - **Inflection points:** wherever $y'' = 0$, $\kappa = 0$ and the curve is instantaneously flat ($R \to \infty$), so no finite circle of curvature exists there.
> - **Vertex shortcut for conics:** at the vertex of parabola $y^2 = 4px$, $R = 2p$ (half the latus rectum). At the vertices of ellipse $\frac{x^2}{a^2} + \frac{y^2}{b^2} = 1$, $R = \frac{b^2}{a}$ at $(\pm a, 0)$ and $R = \frac{a^2}{b}$ at $(0, \pm b)$.

> [!example] Worked Example 5. Radius of curvature in Cartesian coordinates
> Find the radius of curvature $R$ for each curve:  
> **(a)** $f(x) = x^2 + 6x - 96$ at $(8, 16)$ *(DAY 11 Lecture #28)*;[^lec28-th83]  
> **(b)** $y + \ln(\cos x) = 0$ at any point on the curve ($\cos x > 0$) *(DAY 11 Lecture #29)*;  
> **(c)** $y = x^2 - 3x + 1$ at $(1, -1)$ *(DAY 11 Take-Home #15)*;  
> **(d)** $3x^2 + y^2 = 12$ at $(1, 3)$ *(DAY 11 Take-Home #90)*;  
> **(e)** $y = \ln x$ at $(1, 0)$ *(DAY 11 Take-Home #27)*.
>
> **Basis.** Compute $y'$ and $y''$ at the given point and substitute into $R = \dfrac{[1 + (y')^2]^{3/2}}{|y''|}$.
>
> **(a) $f(x) = x^2 + 6x - 96$ at $(8, 16)$:**
> Check: $f(8) = 64 + 48 - 96 = 16$.
> $$y' = 2x + 6 \implies y'(8) = 2(8) + 6 = 22$$
> $$y'' = 2$$
> $$R = \frac{(1 + 22^2)^{3/2}}{|2|} = \frac{485^{3/2}}{2} = \frac{485\sqrt{485}}{2} \approx 5340.51$$
>
> **(b) $y + \ln(\cos x) = 0$ ($\cos x > 0$):**
> Rewrite as $y = -\ln(\cos x)$:
> $$y' = -\frac{-\sin x}{\cos x} = \tan x, \qquad y'' = \sec^2 x$$
> $$R = \frac{(1 + \tan^2 x)^{3/2}}{|\sec^2 x|} = \frac{(\sec^2 x)^{3/2}}{\sec^2 x} = \frac{|\sec x|^3}{\sec^2 x} = \sec x \quad (\text{since } \cos x > 0)$$
>
> **(c) $y = x^2 - 3x + 1$ at $(1, -1)$:**
> $$y' = 2x - 3 \implies y'(1) = -1, \qquad y'' = 2$$
> $$R = \frac{[1 + (-1)^2]^{3/2}}{|2|} = \frac{2\sqrt{2}}{2} = \sqrt{2} \approx 1.414$$
>
> **(d) Implicit ellipse $3x^2 + y^2 = 12$ at $(1, 3)$:**
> Differentiate once:
> $$6x + 2y\,y' = 0 \implies y' = -\frac{3x}{y} \implies y'(1, 3) = -\frac{3(1)}{3} = -1$$
> Differentiate $3x + y\,y' = 0$ a second time:
> $$3 + (y')^2 + y\,y'' = 0 \implies 3 + (-1)^2 + 3\,y'' = 0 \implies y'' = -\frac{4}{3}$$
> $$R = \frac{[1 + (-1)^2]^{3/2}}{\lvert -4/3 \rvert} = \frac{2\sqrt{2}}{4/3} = \frac{3\sqrt{2}}{2} \approx 2.121$$
>
> **(e) $y = \ln x$ at $(1, 0)$:**
> $$y' = \frac{1}{x} \implies y'(1) = 1, \qquad y'' = -\frac{1}{x^2} \implies y''(1) = -1$$
> $$R = \frac{(1 + 1^2)^{3/2}}{|-1|} = 2\sqrt{2} \approx 2.828$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{485\sqrt{485}}{2} \approx 5340.5}$ (printed as $5340$ in options)  
> > (b) $\boxed{\sec x}$  
> > (c) $\boxed{\sqrt{2} \approx 1.414}$  
> > (d) $\boxed{\dfrac{3\sqrt{2}}{2} \approx 2.121}$  
> > (e) $\boxed{2\sqrt{2} \approx 2.828}$

### 3.2 Center of curvature and circle of curvature

At any point $P(x, y)$ where $\kappa \neq 0$, moving a distance $R$ from $P$ along the **inward normal** (the normal pointing toward the concave side of the curve) locates the **center of curvature** $C(a, b)$. The circle centered at $C(a, b)$ with radius $R$ is the **circle of curvature** (or **osculating circle**): it shares the same point, tangent slope, and second derivative (curvature) as the curve at $P$.

![[c1-3-03-curvature-osculating-circle.png|520]]
*Circle of curvature of $4x - y^2 = 0$ at $P(1, 2)$, centered at $C(5, -2)$ with radius $R = 4\sqrt{2}$, compared against the tighter osculating circle at the vertex $(0, 0)$ where $R_0 = 2$.*

> [!info] Center of curvature and circle of curvature
> At a point $(x, y)$ on $y = f(x)$ where $y'' \neq 0$, the coordinates $(a, b)$ of the **center of curvature** are:
> $$a = x - \frac{y'\left[1 + (y')^2\right]}{y''}, \qquad b = y + \frac{1 + (y')^2}{y''}$$
>
> The **circle of curvature** (osculating circle) at $(x, y)$ has equation:
> $$(X - a)^2 + (Y - b)^2 = R^2$$
> where $R = \dfrac{[1 + (y')^2]^{3/2}}{|y''|}$ *(Capote & Mandawe p. 176, Section XIII.5)*.

Check the signs in $(a, b)$ geometrically: when the curve is concave upward ($y'' > 0$), the center of curvature lies **above** the curve ($b > y$, which matches the $+$ sign on $b$), and when $y' > 0$, the inward normal tilts **left** ($a < x$, which matches the $-$ sign on $a$). Because $y''$ is **not** inside absolute value bars in the formulas for $a$ and $b$, the sign of $y''$ automatically flips the direction to the concave side when $y'' < 0$.

> [!example] Worked Example 6. Center of curvature, parametric curvature, and polar curvature
> **(a)** Compute the curvature $\kappa$, radius of curvature $R$, center of curvature $(a, b)$, and equation of the circle of curvature for $4x - y^2 = 0$ at $P(1, 2)$ *(board-format example)*.  
> **(b)** Find the radius of curvature of the cycloid $x = 2(t - \sin t)$, $y = 2(1 - \cos t)$ at $t = \pi/2$ *(board-format example)*.  
> **(c)** Find the curvature and radius of curvature of the cardioid $r = 4(1 + \cos\theta)$ at $\theta = 0$ *(board-format example)*.
>
> **Basis.** Use implicit differentiation and the center-of-curvature formulas in (a), parametric curvature in (b), and polar curvature in (c).
>
> **(a) $4x - y^2 = 0$ at $(1, 2)$:**
> Differentiate $y^2 = 4x$:
> $$2y\,y' = 4 \implies y' = \frac{2}{y} \implies y'(1, 2) = \frac{2}{2} = 1$$
> Differentiate $y\,y' = 2$ again:
> $$(y')^2 + y\,y'' = 0 \implies y'' = -\frac{(y')^2}{y} = -\frac{1^2}{2} = -\frac{1}{2}$$
> Curvature and radius of curvature:
> $$\kappa = \frac{|-1/2|}{(1 + 1^2)^{3/2}} = \frac{1/2}{2\sqrt{2}} = \frac{1}{4\sqrt{2}} = \frac{\sqrt{2}}{8} \approx 0.1768$$
> $$R = \frac{1}{\kappa} = 4\sqrt{2} \approx 5.657$$
> Center of curvature $(a, b)$ (keep the minus sign of $y'' = -1/2$):
> $$a = 1 - \frac{1(1 + 1^2)}{-1/2} = 1 - \frac{2}{-1/2} = 1 + 4 = 5$$
> $$b = 2 + \frac{1 + 1^2}{-1/2} = 2 + \frac{2}{-1/2} = 2 - 4 = -2$$
> Circle of curvature: $(X - 5)^2 + (Y + 2)^2 = (4\sqrt{2})^2 = 32$.
>
> **(b) Cycloid $x = 2(t - \sin t)$, $y = 2(1 - \cos t)$ at $t = \pi/2$:**
> $$\dot{x} = 2(1 - \cos t), \qquad \ddot{x} = 2\sin t$$
> $$\dot{y} = 2\sin t, \qquad \ddot{y} = 2\cos t$$
> Evaluate at $t = \pi/2$: $\dot{x} = 2$, $\ddot{x} = 2$, $\dot{y} = 2$, $\ddot{y} = 0$.
> $$R = \frac{(\dot{x}^2 + \dot{y}^2)^{3/2}}{|\dot{x}\ddot{y} - \dot{y}\ddot{x}|} = \frac{(2^2 + 2^2)^{3/2}}{|2(0) - 2(2)|} = \frac{8^{3/2}}{4} = \frac{16\sqrt{2}}{4} = 4\sqrt{2} \approx 5.657$$
>
> **(c) Cardioid $r = 4(1 + \cos\theta)$ at $\theta = 0$:**
> $$r' = -4\sin\theta, \qquad r'' = -4\cos\theta$$
> At $\theta = 0$: $r = 8$, $r' = 0$, $r'' = -4$.
> $$\kappa = \frac{|8^2 + 2(0)^2 - 8(-4)|}{(8^2 + 0^2)^{3/2}} = \frac{|64 + 32|}{64^{3/2}} = \frac{96}{512} = \frac{3}{16} = 0.1875$$
> $$R = \frac{1}{\kappa} = \frac{16}{3} \approx 5.333$$
>
> > [!success] Answer
> > (a) $\kappa = \boxed{\dfrac{\sqrt{2}}{8}}$, $R = \boxed{4\sqrt{2}}$, center $\boxed{(5, -2)}$, circle $\boxed{(X - 5)^2 + (Y + 2)^2 = 32}$  
> > (b) $R = \boxed{4\sqrt{2} \approx 5.657}$  
> > (c) $\kappa = \boxed{\dfrac{3}{16}}$, $R = \boxed{\dfrac{16}{3} \approx 5.333}$

---

## 4. Evolutes, involutes, and envelopes of families of curves

### 4.1 Evolutes and involutes

As the point $P(x, y)$ traces a curve $C$, its center of curvature $C(a, b)$ moves through the plane and traces a second curve $E$ called the **evolute** of $C$.

> [!info] Evolute and involute
> - **Evolute:** the locus of all centers of curvature $(a, b)$ of a given plane curve $C$. Equivalently, the evolute of $C$ is the **envelope of all normal lines** to $C$: every normal line to $C$ is tangent to the evolute $E$ at the corresponding center of curvature.
> - **Involute:** if curve $E$ is the evolute of curve $C$, then $C$ is an **involute** of $E$. Physically, an involute is traced by the free end of a taut, inextensible string as it unwinds from (or wraps onto) the evolute $E$; equivalently, an involute is an **orthogonal trajectory** of the tangent lines to $E$.

Two geometric properties make evolutes and involutes staples of gear-tooth design (involute gear profiles) and board conceptual questions:
1. **Normal-tangent duality:** the normal to $C$ at $P$ is tangent to the evolute $E$ at $C(a, b)$.
2. **Arc length change:** if $R$ varies monotonically along an arc $P_1 P_2$ of $C$, the arc length of the evolute between the corresponding centers $C_1$ and $C_2$ equals $|R_2 - R_1|$ (this is the exact amount of string wound or unwound).

> [!tip] Quick fact: classic evolute pairs tested on the board
> - **Parabola** $y^2 = 4px \longrightarrow$ **semicubical parabola** $27p\,b^2 = 4(a - 2p)^3$.
> - **Ellipse** $\dfrac{x^2}{A^2} + \dfrac{y^2}{B^2} = 1 \longrightarrow$ **astroid (four-cusped hypocycloid / stretched Lamé curve)** $(A a)^{2/3} + (B b)^{2/3} = (A^2 - B^2)^{2/3}$.
> - **Cycloid** $\longrightarrow$ a congruent shifted **cycloid**.
> - **Circle** $\longrightarrow$ degenerates to a **single point** (its center); the involute of a circle is the spiral curve used for modern spur-gear teeth.

### 4.2 Envelopes of one-parameter families of curves

Consider a family of curves $F(x, y, c) = 0$ indexed by a single real parameter $c$ (for example, the family of straight normal lines to an ellipse, or the positions of a ladder of fixed length sliding down a wall).

![[c1-3-04-evolute-involute-envelope.png|560]]
*Evolutes and envelopes: (a) the evolute of an ellipse is the four-cusped astroid formed as the envelope of its normal lines; (b) the envelope of a sliding rod of length $L$ against perpendicular axes is the astroid $x^{2/3} + y^{2/3} = L^{2/3}$.*

> [!info] Envelope of a family of curves
> An **envelope** of a one-parameter family of curves $F(x, y, c) = 0$ is a curve $E$ that is **tangent to every member** of the family at some point (and is the locus of ultimate intersections of neighboring curves in the family).
>
> **Algebraic method to find the envelope:** eliminate the parameter $c$ between the two equations:
> $$F(x, y, c) = 0 \qquad \text{and} \qquad \frac{\partial F}{\partial c}(x, y, c) = 0$$
> *(If the family is written in terms of an auxiliary angle $t$ or constrained parameters $a, b$, express one parameter in terms of the other before differentiating.)*

In optics, light rays reflected or refracted from a curved mirror form a family of lines whose envelope is a bright curve called a **caustic** (catacaustic for reflection, diacaustic for refraction).

> [!example] Worked Example 7. Finding an evolute and an envelope
> **(a)** Derive the Cartesian equation of the evolute of the parabola $y^2 = 4px$ ($p > 0$) by using the parameterization $x = pt^2$, $y = 2pt$ *(board-format example)*.  
> **(b)** A rigid rod of fixed length $L$ slides with one end on the positive $x$-axis at $(a, 0)$ and the other end on the positive $y$-axis at $(0, b)$, so $a^2 + b^2 = L^2$. Find the envelope of the family of lines traced by the rod *(board-format example)*.
>
> **Basis.** In (a) evaluate $(a, b)$ in terms of $t$ and eliminate $t$; in (b) parameterize $(a, b) = (L\cos t, L\sin t)$, set $F = 0$ and $\partial F/\partial t = 0$, and eliminate $t$.
>
> **(a) Evolute of $y^2 = 4px$ ($x = pt^2$, $y = 2pt$):**
> Compute $y'$ and $y''$ with respect to $x$:
> $$\dot{x} = 2pt, \quad \dot{y} = 2p \implies y' = \frac{\dot{y}}{\dot{x}} = \frac{1}{t}$$
> $$y'' = \frac{\frac{d}{dt}(1/t)}{\dot{x}} = \frac{-1/t^2}{2pt} = -\frac{1}{2pt^3}$$
> Substitute into the center-of-curvature coordinates $(a, b)$:
> $$a = pt^2 - \frac{\frac{1}{t}\left(1 + \frac{1}{t^2}\right)}{-\frac{1}{2pt^3}} = pt^2 + 2p(t^2 + 1) = 3pt^2 + 2p$$
> $$b = 2pt + \frac{1 + \frac{1}{t^2}}{-\frac{1}{2pt^3}} = 2pt - 2pt(t^2 + 1) = -2pt^3$$
> Eliminate $t$ using $t^2 = \dfrac{a - 2p}{3p}$ and $t^3 = -\dfrac{b}{2p}$:
> $$\left(t^2\right)^3 = \left(t^3\right)^2 \implies \left(\frac{a - 2p}{3p}\right)^3 = \left(-\frac{b}{2p}\right)^2$$
> Multiply by $108p^3$:
> $$27p\,b^2 = 4(a - 2p)^3$$
>
> **(b) Envelope of the sliding rod:**
> Parameterize the intercepts by $a = L\cos t$ and $b = L\sin t$ ($0 < t < \pi/2$). The intercept form of the rod's line is:
> $$F(x, y, t) = \frac{x}{L\cos t} + \frac{y}{L\sin t} - 1 = 0$$
> Differentiate partially with respect to $t$ and set to zero:
> $$\frac{\partial F}{\partial t} = \frac{x\sin t}{L\cos^2 t} - \frac{y\cos t}{L\sin^2 t} = 0 \implies x\sin^3 t = y\cos^3 t \implies \tan^3 t = \frac{y}{x}$$
> Hence $\tan t = (y/x)^{1/3}$, which gives a right triangle with $\sin t = \dfrac{y^{1/3}}{\sqrt{x^{2/3} + y^{2/3}}}$ and $\cos t = \dfrac{x^{1/3}}{\sqrt{x^{2/3} + y^{2/3}}}$.
> Substitute $\cos t$ and $\sin t$ back into $F(x, y, t) = 0$:
> $$\frac{x}{L}\cdot\frac{\sqrt{x^{2/3} + y^{2/3}}}{x^{1/3}} + \frac{y}{L}\cdot\frac{\sqrt{x^{2/3} + y^{2/3}}}{y^{1/3}} = 1$$
> $$\left(x^{2/3} + y^{2/3}\right)\sqrt{x^{2/3} + y^{2/3}} = L \implies \left(x^{2/3} + y^{2/3}\right)^{3/2} = L \implies x^{2/3} + y^{2/3} = L^{2/3}$$
>
> > [!success] Answer
> > (a) $\boxed{27p\,b^2 = 4(a - 2p)^3}$ (with $a, b$ renamed $x, y$ on the coordinate plane)  
> > (b) $\boxed{x^{2/3} + y^{2/3} = L^{2/3}}$ (the first-quadrant arc of an astroid)

---

## 5. Foundational theorems of differential calculus

### 5.1 Extreme Value Theorem and Fermat's Theorem on stationary points

Before optimizing any engineering quantity (Pack 4), calculus guarantees *when* a global maximum and minimum must exist and *where* they can hide.

> [!info] Extreme Value Theorem (EVT)
> If $f$ is **continuous** on a **closed, bounded interval** $[a, b]$, then $f$ attains both an **absolute maximum value** $f(c_1)$ and an **absolute minimum value** $f(c_2)$ at some numbers $c_1, c_2 \in [a, b]$.

Both hypotheses of the EVT are essential:
- If the interval is **open** $(a, b)$ instead of closed $[a, b]$, an extremum can be missing (for instance, $f(x) = x$ on $(0, 1)$ has neither a minimum nor a maximum).
- If $f$ has a **discontinuity** on $[a, b]$, it can jump past its supremum without attaining it.

> [!info] Fermat's Theorem on stationary points
> If $f$ has a **local maximum or local minimum** at an **interior** point $c \in (a, b)$, and if $f$ is **differentiable** at $c$, then:
> $$f'(c) = 0$$

Fermat's Theorem tells us where interior differentiable extrema must occur, **not** the converse:
- $f'(c) = 0$ does **not** guarantee an extremum (for $f(x) = x^3$, $f'(0) = 0$ even though $x = 0$ is a horizontal inflection point).
- A local extremum can still occur where $f'(c)$ **does not exist** (for $f(x) = |x|$, $x = 0$ is a minimum where $f'(0)$ fails to exist) or at an **endpoint** $a$ or $b$ of $[a, b]$.

### 5.2 Rolle's Theorem and Lagrange's Mean Value Theorem

> [!info] Rolle's Theorem
> Suppose $f$ satisfies all three hypotheses:
> 1. $f$ is **continuous** on the closed interval $[a, b]$;
> 2. $f$ is **differentiable** on the open interval $(a, b)$;
> 3. $f(a) = f(b)$.
>
> Then there exists at least one number $c \in (a, b)$ such that:
> $$f'(c) = 0$$

Geometrically, a smooth curve that starts and ends at the same height must have at least one horizontal tangent strictly between $a$ and $b$. In practice, Rolle's Theorem is combined with the Intermediate Value Theorem ([[Limits and Continuity]]) to prove **uniqueness of roots**: if a differentiable function had two distinct roots $r_1 < r_2$, Rolle's Theorem would force $f'(c) = 0$ between them; therefore, if $f'(x) \neq 0$ on an interval, $f$ can have **at most one root** there.

Tilting the endpoints so that $f(a) \neq f(b)$ turns Rolle's Theorem into **Lagrange's Mean Value Theorem (MVT)**, the workhorse theorem of single-variable calculus.

![[c1-3-05-rolle-and-mvt.png|560]]
*Foundational derivative theorems: (a) Rolle's Theorem guarantees a horizontal tangent at some $c \in (a, b)$ when $f(a) = f(b)$; (b) the Mean Value Theorem guarantees a tangent parallel to the secant line connecting $(a, f(a))$ and $(b, f(b))$.*

> [!info] Mean Value Theorem (Lagrange's MVT)
> Suppose $f$ satisfies both hypotheses:
> 1. $f$ is **continuous** on the closed interval $[a, b]$;
> 2. $f$ is **differentiable** on the open interval $(a, b)$.
>
> Then there exists at least one number $c \in (a, b)$ such that:
> $$f'(c) = \frac{f(b) - f(a)}{b - a} \qquad \Longleftrightarrow \qquad f(b) - f(a) = f'(c)(b - a)$$

Physically, if a vehicle averages $70\text{ km/h}$ between two toll gates, its instantaneous speedometer reading must hit $70\text{ km/h}$ at least once during the trip (assuming smooth position $s(t)$). Three core consequences follow immediately from the MVT:
- **Zero-derivative theorem:** if $f'(x) = 0$ on $(a, b)$, then $f$ is constant on $(a, b)$.
- **Constant-difference theorem:** if $f'(x) = g'(x)$ on $(a, b)$, then $f(x) = g(x) + C$ (which underpins the $+C$ in indefinite integration).
- **Monotonicity test:** if $f'(x) > 0$ on $(a, b)$, $f$ is strictly increasing on $[a, b]$; if $f'(x) < 0$, $f$ is strictly decreasing.

### 5.3 Cauchy's Generalized Mean Value Theorem

Replacing the horizontal variable $x$ with a second function $g(x)$ yields **Cauchy's Mean Value Theorem**, which compares the instantaneous rates of two functions over $[a, b]$.

> [!info] Cauchy's Generalized Mean Value Theorem
> Suppose $f$ and $g$ are both **continuous** on $[a, b]$ and **differentiable** on $(a, b)$, with $g'(x) \neq 0$ for all $x \in (a, b)$ (which also ensures $g(b) \neq g(a)$ by Rolle's Theorem). Then there exists at least one $c \in (a, b)$ such that:
> $$\frac{f'(c)}{g'(c)} = \frac{f(b) - f(a)}{g(b) - g(a)}$$

Setting $g(x) = x$ recovers Lagrange's MVT directly. Geometrically, if $(g(t), f(t))$ defines a smooth parametric curve from $t = a$ to $t = b$, there is a parameter $c \in (a, b)$ at which the tangent vector $(g'(c), f'(c))$ is parallel to the chord from $(g(a), f(a))$ to $(g(b), f(b))$. Cauchy's MVT is the exact theorem used in Pack 5 to prove **L'Hôpital's Rule**.

| Theorem | Hypotheses on $[a, b]$ / $(a, b)$ | Guaranteed conclusion | Typical failure mode |
|---|---|---|---|
| **EVT** | $f$ continuous on closed $[a, b]$ | $\exists c_1, c_2 \in [a, b]$ attaining global min and max | Open interval $(a, b)$ or jump/infinite discontinuity |
| **Fermat** | Local extremum at interior $c$, $f'(c)$ exists | $f'(c) = 0$ | Extrema at corners ($|x|$) or endpoints |
| **Rolle** | Continuous $[a, b]$, diff. $(a, b)$, $f(a) = f(b)$ | $\exists c \in (a, b)$ with $f'(c) = 0$ | Corner inside $(a, b)$ (e.g., $f(x) = |x|$ on $[-1, 1]$) |
| **Lagrange MVT** | Continuous $[a, b]$, diff. $(a, b)$ | $\exists c \in (a, b)$ with $f'(c) = \dfrac{f(b)-f(a)}{b-a}$ | Discontinuity or cusp inside $(a, b)$ (e.g., $x^{2/3}$ on $[-1, 1]$) |
| **Cauchy MVT** | $f, g$ continuous $[a, b]$, diff. $(a, b)$, $g' \neq 0$ on $(a, b)$ | $\exists c \in (a, b)$ with $\dfrac{f'(c)}{g'(c)} = \dfrac{f(b)-f(a)}{g(b)-g(a)}$ | $g'(x) = 0$ inside $(a, b)$ or $g(a) = g(b)$ |

> [!tip] Quick fact
> - **Interior requirement:** in Rolle, MVT, and Cauchy MVT, $c$ must lie strictly inside the **open** interval $(a, b)$. If solving $f'(c) = \frac{f(b)-f(a)}{b-a}$ gives two roots and one falls outside $(a, b)$ (or at an endpoint), discard the root outside $(a, b)$.
> - **Do not equate MVT with $\frac{f'(c)}{g'(c)}$ carelessly:** applying Lagrange's MVT separately to $f$ and $g$ gives $f'(c_1)/g'(c_2)$ with *different* points $c_1 \neq c_2$; Cauchy's MVT guarantees a **single shared** $c$.

> [!example] Worked Example 8. Rolle's Theorem, MVT, and Cauchy's MVT
> **(a)** Verify that $f(x) = x^3 - 3x^2 + 2x$ satisfies Rolle's Theorem on $[0, 2]$ and find all $c \in (0, 2)$ such that $f'(c) = 0$ *(board-format example)*.  
> **(b)** Prove that $g(x) = x^3 + 3x + 1 = 0$ has **exactly one** real root *(board-format example)*.  
> **(c)** Find $c$ guaranteed by the Mean Value Theorem for $f(x) = \sqrt{x}$ on $[1, 9]$ *(board-format example)*.  
> **(d)** Find $c$ guaranteed by Cauchy's Mean Value Theorem for $f(x) = x^2$ and $g(x) = x^3$ on $[1, 2]$ *(board-format example)*.
>
> **Basis.** Check continuity on $[a, b]$ and differentiability on $(a, b)$ first, then solve for $c \in (a, b)$.
>
> **(a) Rolle's Theorem on $f(x) = x^3 - 3x^2 + 2x$ over $[0, 2]$:**
> As a polynomial, $f$ is continuous on $[0, 2]$ and differentiable on $(0, 2)$. Check endpoints:
> $$f(0) = 0, \qquad f(2) = 8 - 12 + 4 = 0 \implies f(0) = f(2)$$
> Set $f'(c) = 0$:
> $$3c^2 - 6c + 2 = 0 \implies c = \frac{6 \pm \sqrt{36 - 24}}{6} = 1 \pm \frac{\sqrt{3}}{3}$$
> Numerically $c_1 \approx 0.4226$ and $c_2 \approx 1.5774$; both lie in $(0, 2)$.
>
> **(b) Uniqueness of root of $g(x) = x^3 + 3x + 1 = 0$:**
> 1. *Existence (IVT):* $g(-1) = -1 - 3 + 1 = -3 < 0$ and $g(0) = 1 > 0$. Since $g$ is continuous, the Intermediate Value Theorem guarantees at least one root in $(-1, 0)$.
> 2. *Uniqueness (Rolle):* Suppose $g$ had two roots $r_1 < r_2$. By Rolle's Theorem there would be some $c \in (r_1, r_2)$ with $g'(c) = 0$. However,
> $$g'(x) = 3x^2 + 3 \ge 3 > 0 \quad \text{for all real } x$$
> Contradiction. Therefore, $g(x) = 0$ has **exactly one** real root.
>
> **(c) MVT for $f(x) = \sqrt{x}$ on $[1, 9]$:**
> $f$ is continuous on $[1, 9]$ and differentiable on $(1, 9)$ with $f'(x) = \dfrac{1}{2\sqrt{x}}$:
> $$\frac{f(9) - f(1)}{9 - 1} = \frac{3 - 1}{8} = \frac{1}{4}$$
> Set $f'(c) = \dfrac{1}{4}$:
> $$\frac{1}{2\sqrt{c}} = \frac{1}{4} \implies \sqrt{c} = 2 \implies c = 4 \in (1, 9)$$
>
> **(d) Cauchy's MVT for $f(x) = x^2$ and $g(x) = x^3$ on $[1, 2]$:**
> Both are continuous on $[1, 2]$ and differentiable on $(1, 2)$, with $g'(x) = 3x^2 \neq 0$ on $(1, 2)$:
> $$\frac{f(2) - f(1)}{g(2) - g(1)} = \frac{4 - 1}{8 - 1} = \frac{3}{7}$$
> Set $\dfrac{f'(c)}{g'(c)} = \dfrac{3}{7}$:
> $$\frac{2c}{3c^2} = \frac{2}{3c} = \frac{3}{7} \implies 9c = 14 \implies c = \frac{14}{9} \approx 1.556 \in (1, 2)$$
>
> > [!success] Answer
> > (a) $\boxed{c = 1 - \dfrac{\sqrt{3}}{3},\; 1 + \dfrac{\sqrt{3}}{3}}$ ($\approx 0.423,\; 1.577$)  
> > (b) Exactly one real root in $(-1, 0)$ (IVT gives existence; $g'(x) \ge 3 > 0$ rules out a second root by Rolle's Theorem)  
> > (c) $\boxed{c = 4}$  
> > (d) $\boxed{c = \dfrac{14}{9} \approx 1.556}$

---

## 6. Self-checks

> [!question]- 1. A question asks for the equation of the tangent line to $y = x^2$ "passing through $(1, -3)$." Why is $m_t = 2(1) = 2$ wrong?
> > [!success]- Answer
> > Because $(1, -3)$ does **not** lie on $y = x^2$ ($1^2 = 1 \neq -3$). It is an external point, not the point of tangency. You must let the point of tangency be $(a, a^2)$, solve $\dfrac{a^2 - (-3)}{a - 1} = 2a$ for $a$ ($a^2 - 2a - 3 = 0 \implies a = 3$ or $a = -1$), and then write the two tangent lines.

> [!question]- 2. At a point $(x_1, y_1)$ on a smooth curve, $S_T = 3$ and $y_1 = 6$. Without finding the curve equation, what is the length of the subnormal $S_N$?
> > [!success]- Answer
> > By the altitude identity $S_T \cdot S_N = y_1^2$, we have $3\,S_N = 6^2 = 36$, so $S_N = 12$.

> [!question]- 3. Two curves intersect at $(0, 0)$, where $C_1$ has slope $m_1 = 0$ and $C_2$ has an undefined (vertical) slope. What is their angle of intersection?
> > [!success]- Answer
> > $90^\circ$ (they are orthogonal). Do not plug $m_2 = \infty$ into $\dfrac{m_1 - m_2}{1 + m_1 m_2}$; a horizontal line and a vertical line are perpendicular directly by geometry.

> [!question]- 4. At an inflection point where $y'' = 0$, what happens to the curvature $\kappa$ and radius of curvature $R$?
> > [!success]- Answer
> > $\kappa = 0$ and $R \to \infty$. The curve has zero instantaneous bending at that point, and the center-of-curvature formulas $(a, b)$ divide by $y'' = 0$, so no finite circle of curvature exists there.

> [!question]- 5. Does $f(x) = |x - 2|$ on $[0, 4]$ satisfy Rolle's Theorem? Note that $f(0) = 2 = f(4)$.
> > [!success]- Answer
> > No. Although $f$ is continuous on $[0, 4]$ and $f(0) = f(4) = 2$, $f$ has a sharp corner at $x = 2 \in (0, 4)$ where $f'(2)$ does not exist. Indeed, $f'(x) = \pm 1 \neq 0$ everywhere else, so no $c$ has $f'(c) = 0$.

> [!question]- 6. DAY 11 Take-Home #7 asks for the minimum and maximum values of $f(x) = 5x^3 - 2x^2 + 1$ on $(-2, 2)$ and lists $-47, 33$ (which are $f(-2)$ and $f(2)$) as the answer. What foundational theorem governs this convention?
> > [!success]- Answer
> > The **Extreme Value Theorem** guarantees global extrema only on a **closed** interval $[-2, 2]$. On a strictly open interval $(-2, 2)$, $f(-2) = -47$ and $f(2) = 33$ are infimum and supremum bounds that are never attained; board reviewers occasionally write parentheses $(-2, 2)$ loosely when they mean $[-2, 2]$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Tangent or normal line at a given point $(x_1, y_1)$
- **Spot it:** "equation of the tangent/normal line to [curve] at $(x_1, y_1)$" or "at $x = x_1$".
- **3-Minute Steps:**
  1. Plug $x_1$ into the curve equation to verify $y_1$ (or find $y_1$ if only $x_1$ is given).
  2. Differentiate (explicitly or implicitly) and evaluate $m_t = y'(x_1, y_1)$.
  3. Use $y - y_1 = m_t(x - x_1)$ for the tangent, or $y - y_1 = -\dfrac{1}{m_t}(x - x_1)$ for the normal, and rearrange into $Ax + By + C = 0$ to match the options.
- **Traps & conventions:** forgetting the negative sign in $m_n = -1/m_t$; dividing by $0$ when $m_t = 0$ (normal is $x = x_1$, not $y = \dots$); mistaking a given external point for a point on the curve.
- **Sanity check:** plug $(x_1, y_1)$ into your final line equation $Ax + By + C = 0$ to verify it equals $0$, and check that $m_t \cdot m_n = -1$.

### Pattern 2: Tangency constant $C$ or external-point tangent
- **Spot it:** "find $C$ such that $y_1$ is tangent to $y_2$", or "line through $(x_0, y_0)$ tangent to [curve]" where $(x_0, y_0)$ fails the curve equation.
- **3-Minute Steps:**
  1. For two curves: equate $f_1'(x) = f_2'(x)$ to find the contact abscissa $x_c$, then equate $f_1(x_c) = f_2(x_c)$ to solve for $C$.
  2. For an external point $(x_0, y_0)$: write the unknown contact point $(a, f(a))$, equate $\dfrac{f(a) - y_0}{a - x_0} = f'(a)$, solve for $a$, and write one tangent line per root.
- **Traps & conventions:** setting $f_1(x) = f_2(x)$ first without matching slopes finds secant intersections instead of tangency.
- **Sanity check:** substitute your solved $C$ back and verify the discriminant $\Delta = b^2 - 4ac$ of the intersection quadratic is $0$.

### Pattern 3: Subtangent, subnormal, and angle of intersection
- **Spot it:** asks for "subtangent", "subnormal", "angle at which curve cuts the $x$-axis", "angle between two curves", or "orthogonal / perpendicular curves".
- **3-Minute Steps:**
  1. For $S_T, S_N$: compute $m_1 = y'(x_1, y_1)$, then $S_T = |y_1/m_1|$ and $S_N = |m_1 y_1|$.
  2. For two curves: solve them simultaneously to get $(x_0, y_0)$, evaluate $m_1$ and $m_2$ there, and compute $\phi = \arctan\left|\dfrac{m_1 - m_2}{1 + m_1 m_2}\right|$.
  3. For orthogonal curves: set $m_1 m_2 = -1$ directly.
- **Traps & conventions:** using **radian mode** when options are in degrees ($\arctan$ outputs radians unless the calculator is in `DEG` mode); swapping $S_T = y_1/m_1$ and $S_N = m_1 y_1$.
- **Sanity check:** check $S_T \cdot S_N = y_1^2$; for acute angles between curves, verify $0^\circ \le \phi \le 90^\circ$.

### Pattern 4: Radius of curvature $R$ and center of curvature $(a, b)$
- **Spot it:** asks for "curvature", "radius of curvature", "center of curvature", or "circle of curvature" at $(x_1, y_1)$ or parameter $t$ / angle $\theta$.
- **3-Minute Steps:**
  1. Compute $y'$ and $y''$ at the point (for implicit curves, differentiate once to get $y'(x_1, y_1)$ numerically, then differentiate again and plug in $x_1, y_1, y'$ immediately).
  2. Compute $R = \dfrac{[1 + (y')^2]^{3/2}}{|y''|}$ and $\kappa = 1/R$.
  3. If center $(a, b)$ is asked, keep the **actual sign** of $y''$ in $a = x_1 - \dfrac{y'[1 + (y')^2]}{y''}$ and $b = y_1 + \dfrac{1 + (y')^2}{y''}$.
- **Traps & conventions:** using exponent $1/2$ instead of $3/2$ in the numerator of $R$; plugging $y' = 0$ into $(a, b)$ is fine, but $y'' = 0$ means infinite $R$; forgetting the chain term $y'$ when finding $y''$ implicitly.
- **Sanity check:** verify $\sqrt{(x_1 - a)^2 + (y_1 - b)^2} = R$.

### Pattern 5: Rolle's Theorem, MVT, and Cauchy's MVT
- **Spot it:** "verify Rolle's Theorem / MVT and find $c$", "show the equation has exactly one root", or "which theorem guarantees $f'(c) = \dots$".
- **3-Minute Steps:**
  1. Check continuity on $[a, b]$ and differentiability on $(a, b)$ (watch for $|x - k|$, $x^{2/3}$, or denominators zero inside $(a, b)$).
  2. For Rolle: also verify $f(a) = f(b)$, then solve $f'(c) = 0$.
  3. For MVT: solve $f'(c) = \dfrac{f(b) - f(a)}{b - a}$. For Cauchy MVT: solve $\dfrac{f'(c)}{g'(c)} = \dfrac{f(b) - f(a)}{g(b) - g(a)}$.
  4. Keep **only** values of $c$ strictly inside $(a, b)$.
- **Traps & conventions:** keeping a root $c$ that lies outside $(a, b)$ or on an endpoint; applying Rolle/MVT across a cusp or discontinuity.
- **Sanity check:** check $a < c < b$ and compare $f'(c)$ numerically with $\dfrac{f(b)-f(a)}{b-a}$.

---

## Appendix A. Formula sheet

**Tangents, normals, subtangent, and subnormal** *(Capote & Mandawe pp. 173–174)*:
- Tangent line at $P_1(x_1, y_1)$: $y - y_1 = m_t(x - x_1)$, where $m_t = \left.\dfrac{dy}{dx}\right|_{(x_1, y_1)}$.
- Normal line at $P_1(x_1, y_1)$: $y - y_1 = -\dfrac{1}{m_t}(x - x_1)$ ($m_t \neq 0$).
- Subtangent length: $S_T = \left|\dfrac{y_1}{m_t}\right|$; Subnormal length: $S_N = |m_t y_1|$; Identity: $S_T \cdot S_N = y_1^2$.
- Tangent segment length: $L_T = \sqrt{S_T^2 + y_1^2} = \left|\dfrac{y_1}{m_t}\right|\sqrt{1 + m_t^2}$; Normal segment length: $L_N = \sqrt{S_N^2 + y_1^2} = |y_1|\sqrt{1 + m_t^2}$.

**Angle of intersection:**
- Acute angle between two curves at $(x_0, y_0)$: $\tan\phi = \left|\dfrac{m_1 - m_2}{1 + m_1 m_2}\right|$ ($0^\circ \le \phi \le 90^\circ$).
- Tangent curves: $m_1 = m_2$; Orthogonal curves: $m_1 m_2 = -1$.

**Curvature, radius of curvature, and center of curvature** *(Capote & Mandawe pp. 174–176)*:
- Cartesian $y = f(x)$: $\kappa = \dfrac{|y''|}{\left[1 + (y')^2\right]^{3/2}}$, $\;R = \dfrac{1}{\kappa} = \dfrac{\left[1 + (y')^2\right]^{3/2}}{|y''|}$.
- Parametric $x(t), y(t)$: $\kappa = \dfrac{|\dot{x}\ddot{y} - \dot{y}\ddot{x}|}{\left[(\dot{x})^2 + (\dot{y})^2\right]^{3/2}}$, $\;R = \dfrac{1}{\kappa}$.
- Polar $r = f(\theta)$: $\kappa = \dfrac{\left|r^2 + 2(r')^2 - r r''\right|}{\left[r^2 + (r')^2\right]^{3/2}}$, $\;R = \dfrac{1}{\kappa}$.
- Center of curvature $(a, b)$: $a = x - \dfrac{y'\left[1 + (y')^2\right]}{y''}$, $\;b = y + \dfrac{1 + (y')^2}{y''}$.
- Circle of curvature: $(X - a)^2 + (Y - b)^2 = R^2$.

**Evolutes, involutes, and envelopes:**
- Evolute: locus of $(a, b)$ obtained by eliminating $x$ (or parameter $t$) from $a(t)$ and $b(t)$; arc length of evolute $= |R_2 - R_1|$.
- Envelope of $F(x, y, c) = 0$: eliminate $c$ from $F(x, y, c) = 0$ and $\dfrac{\partial F}{\partial c}(x, y, c) = 0$.

**Foundational theorems** *(on continuous $[a, b]$, differentiable $(a, b)$)*:
- **EVT:** continuous $f$ on closed $[a, b]$ attains global max and min on $[a, b]$.
- **Fermat:** interior local extremum where $f'(c)$ exists $\implies f'(c) = 0$.
- **Rolle:** $f(a) = f(b) \implies \exists c \in (a, b)$ with $f'(c) = 0$.
- **Lagrange MVT:** $\exists c \in (a, b)$ with $f'(c) = \dfrac{f(b) - f(a)}{b - a}$.
- **Cauchy MVT:** with $g'(x) \neq 0$ on $(a, b)$, $\exists c \in (a, b)$ with $\dfrac{f'(c)}{g'(c)} = \dfrac{f(b) - f(a)}{g(b) - g(a)}$.

---

## Appendix B. Board traps

1. **External point treated as a point of tangency.** Always plug $(x_1, y_1)$ into the curve equation first; if it does not satisfy the curve, solve $\frac{f(a) - y_0}{a - x_0} = f'(a)$ for the true contact abscissa $a$.
2. **Signed vs. length convention in subtangent and subnormal.** Capote & Mandawe (p. 174) prints $S_T = y_1/m_1$ and $S_N = m_1 y_1$ without absolute value bars; lengths are positive magnitudes $|y_1/m_1|$ and $|m_1 y_1|$.
3. **Swapping subtangent and subnormal.** Remember: **subtangent divides** by slope ($y_1/m_1$), while **subnormal multiplies** by slope ($m_1 y_1$).
4. **Calculator in radian mode during angle-of-intersection problems.** $\arctan(3/4)$ in radians is $0.6435$, not $36.87^\circ$; switch to degrees when board choices are in degrees.
5. **Omitting absolute value bars in polar and parametric curvature.** Capote & Mandawe (pp. 175–176) omits $| \cdot |$ in the numerators of the polar and parametric $\kappa$ formulas; standard unsigned curvature and $R > 0$ require absolute values.
6. **Using exponent $1/2$ instead of $3/2$ in curvature.** The arc-length differential contributes $[1 + (y')^2]^{1/2}$ and differentiating $\arctan(y')$ contributes $[1 + (y')^2]^1$, so their product carries total exponent **$3/2$**.
7. **Taking $|y''|$ inside center-of-curvature formulas.** Dropping the sign of $y''$ in $a = x - \frac{y'[1+(y')^2]}{y''}$ and $b = y + \frac{1+(y')^2}{y''}$ places the center on the convex side instead of the concave side.
8. **Implicit second derivative errors in curvature.** When computing $y''$ at a point, substitute numerical $(x_1, y_1, y'_1)$ immediately after differentiating once rather than carrying bulky symbolic fractions.
9. **Infinite radius of curvature at $y'' = 0$.** Where $y'' = 0$ (inflection points or straight lines), $\kappa = 0$ and $R$ is infinite; do not report $R = 0$.
10. **Applying Rolle's Theorem or MVT across a corner or vertical asymptote.** Functions like $|x|$ or $1/x$ on $[-1, 1]$ violate differentiability or continuity inside $(-1, 1)$, so $f'(c) = 0$ or $f'(c) = \frac{f(b)-f(a)}{b-a}$ need not hold.
11. **Keeping $c$ outside $(a, b)$ in MVT/Rolle solutions.** Only roots strictly inside the open interval $(a, b)$ satisfy the theorem conclusion.
12. **Capote & Mandawe section numbering quirk.** Book p. 174 ends with `XII. Radius and Circle of Curvature: 1. Curves in Cartesian Coordinates` and p. 175 repeats the heading as `XIII. Radius and Circle of Curvature: 2. Curves in Cartesian Coordinates`; the formulas themselves are identical.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book pp. 173–176 (PDF pp. 98–99: Sections XI–XIII) | Sections 1, 3; Appendices A, B |
| Capote & Mandawe, Ch. 7 | book pp. 164–173, 177–184 | not used here (differentiation rules in Pack 2; curve sketching, rates, optimization in Pack 4; differentials, Newton, L'Hôpital in Pack 5; series in Calculus 2; partials in Pack 6) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 8, 39, 42, 71, 81, 89, 102 | Section 1, 2; Examples 2, 4 |
| DAY 10 Differential Calculus 1, Lecture & Take-Home | remaining problems | not used here (limits in Pack 1; rules in Pack 2; rates/extrema/partials in Packs 4–6) |
| DAY 11 Differential Calculus 2, Lecture Problems | problems 1–3, 28–29 | Section 1, 2, 3; Examples 1, 2, 4, 5; Appendix B |
| DAY 11 Differential Calculus 2, Take-Home Problems | problems 15, 17, 25, 27, 32–33, 44, 46–47, 57, 68, 83, 90 | Section 1, 2, 3; Examples 1, 2, 4, 5; Appendix B |
| DAY 11 Differential Calculus 2, Lecture & Take-Home | remaining problems | not used here (related rates & optimization in Pack 4; differentials in Pack 5) |
| Standard first-calculus-course theory | standard definitions and proofs | Section 2 (angle of intersection), Section 4 (evolutes, involutes, envelopes), Section 5 (EVT, Fermat, Rolle, MVT, Cauchy MVT); Examples 3, 4, 6, 7, 8 |

[^th68-typo]: DAY 11 Take-Home #68 prints the normal-line choices with $y - 7 = \dots$ instead of $y - 17 = \dots$; evaluating $y = x^5 - x^4 + 1$ at $x = 2$ gives $32 - 16 + 1 = 17$, and $y'(2) = 48$, so the exact normal line is $y - 17 = -\frac{1}{48}(x - 2)$. *(DAY 11 Take-Home #68)*
[^lec2-typo]: DAY 11 Lecture #2 and Take-Home #33 state that $y_1$ is perpendicular to $y_2 = 2x$ at $(1, 1)$, although $(1, 1)$ does not lie on $y_2 = 2x$ (which passes through $(1, 2)$); using the slope $y_2' = 2$ gives $m_1 = -1/2$. In addition, Lecture #2 prints $\frac{2}{13}\left(1 + \frac{5}{2}x - \frac{3}{2} - \frac{3}{4}k\right) = -\frac{1}{2}$, which solves to $k = 7$ (Option D), whereas Take-Home #33 prints $x^{-3/2}$ in the middle term, which at $x = 1$ gives $\frac{2}{13}\left(1 + \frac{5}{2} - \frac{3}{4}k\right) = -\frac{1}{2}$ and solves to $k = 9$ (not among the printed options). *(DAY 11 Lecture #2, Take-Home #33)*
[^curv-abs]: Capote & Mandawe (pp. 175–176, Section XIII.3–4) prints the Cartesian curvature with absolute value $|y''|$ in the numerator, but omits absolute value bars in the polar formula $\frac{r^2 + 2(r')^2 - r r''}{[r^2 + (r')^2]^{3/2}}$ and parametric formula $\frac{x' y'' - y' x''}{[(x')^2 + (y')^2]^{3/2}}$. Standard unsigned curvature $\kappa \ge 0$ and radius of curvature $R > 0$ require absolute value bars on all three numerators; without bars, the formulas return *signed* curvature whose sign tracks orientation. *(Capote & Mandawe pp. 175–176)*
[^lec28-th83]: DAY 11 Lecture #28 gives $f(x) = x^2 + 6x - 96$ at $(8, 16)$, where $f(8) = 16$ and $R = 485\sqrt{485}/2 \approx 5340.5$ (printed as $5340$ in Option B). DAY 11 Take-Home #83 misprints the constant as $-92$ instead of $-96$ (so $f(8) = 20 \neq 16$) while retaining $5340$ as Option C. *(DAY 11 Lecture #28, Take-Home #83)*
