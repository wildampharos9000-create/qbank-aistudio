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
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 178-179: Section XVII Partial Differentiation)"
  - "DAY 10 Differential Calculus 1, Lecture Problems (problems 7-9)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (problems 60, 79, 84)"
  - "DAY 11 Differential Calculus 2, Lecture Problems (problem 27, multivariable error context)"
tags:
  - Differential-calculus
  - Partial-differentiation
  - Total-differential
  - Multivariable-chain-rule
  - Gradient-and-directional-derivative
  - Tangent-planes
  - Second-partials-test
---

# Partial differentiation

> [!abstract] Overview
> - **Section 1 (Functions of several variables and partial derivatives):** multivariable domains, level curves and surfaces, path-dependent limits in $\mathbb{R}^2$, first-order partial derivatives and their trace-slope geometry, higher-order mixed partials with Clairaut's Theorem, and direct implicit partial differentiation.
> - **Section 2 (Total differential, linear approximation, and error propagation):** differentiability vs. existence of partials, total differentials $dz$ and $dw$, tangent-plane linearization $L(x, y)$, and absolute and percentage error bounds in multivariable engineering formulas.
> - **Section 3 (Multivariable chain rule and implicit differentiation):** dependency tree diagrams, single-parameter rates $dz/dt$, multi-parameter transforms $\partial z/\partial u$ and $\partial z/\partial v$ (including polar coordinates), and implicit partial formulas $-F_x/F_y$ and $-F_x/F_z$.
> - **Section 4 (Gradient vector, directional derivatives, tangent planes, and normal lines):** the gradient $\nabla f$, unit-vector directional derivatives $D_{\mathbf{u}} f = \nabla f \cdot \mathbf{u}$, steepest ascent and descent, orthogonality to level curves and level surfaces, and tangent planes and normal lines to $z = f(x, y)$ and $F(x, y, z) = c$.
> - **Section 5 (Two-variable extrema and the Second Partials Test):** stationary critical points where $f_x = f_y = 0$, the Hessian discriminant $D = f_{xx}f_{yy} - f_{xy}^2$ for classifying local maxima, local minima, and saddle points, and unconstrained multivariable box optimization.
> - **Worked examples and review tools:** 11 multi-part worked examples, 6 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Full vector calculus (line and surface integrals, divergence, curl, and Green's, Stokes', and Gauss's theorems) belongs to Advanced Engineering Mathematics (roadmap 8.2).

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 178–179, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Lecture Problems #7–#9 and Take-Home Problems #60, #79, and #84; and DAY 11 *Differential Calculus 2* Lecture Problem #27 (cited by day and problem number). Standard multivariable calculus theory supplies level-set geometry, Clairaut's Theorem, total differentials, the multivariable chain rule, gradients, tangent planes, and the Second Partials Test where the Philippine reviewer gives only the two-line definition of first-order partial derivatives.

**How to read this pack.** Section 1 extends single-variable differentiation from [[M1B.2 Differentiation Fundamentals and Techniques]] to functions of two or more variables and covers every partial-derivative question in DAY 10. Section 2 generalizes [[M1B.5 Differentials, Newton-Raphson and Indeterminate Forms]] from $dy = f'(x)\,dx$ to multivariable error propagation. Section 3 builds the chain-rule machinery needed for coupled time rates and implicit surfaces. Sections 4 and 5 develop the directional geometry of $\nabla f$, tangent planes, and two-variable optimization. Read the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Limit evaluation and path existence ([[M1B.1 Limits and Continuity]]); explicit, chain, and implicit single-variable differentiation ([[M1B.2 Differentiation Fundamentals and Techniques]]); plane tangent and normal lines ([[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]]); single-variable extrema and related rates ([[M1B.4 Curve Sketching, Rates and Optimization]]); single-variable differentials and error bounds ([[M1B.5 Differentials, Newton-Raphson and Indeterminate Forms]]).

---

## 1. Functions of several variables and partial derivatives

### 1.1 Multivariable functions, level sets, and limits in $\mathbb{R}^2$

Engineering quantities rarely depend on a single input. Ideal-gas pressure $P(V, T) = nRT/V$ depends on volume and temperature; cylindrical tank volume $V(r, h) = \pi r^2 h$ depends on radius and height; steady-state plate temperature $T(x, y)$ depends on two position coordinates.

> [!info] Function of two variables and level sets
> A **function of two variables** $z = f(x, y)$ assigns a unique real number $z$ to each ordered pair $(x, y)$ in a domain $D \subseteq \mathbb{R}^2$.
> - A **level curve** (contour) of $f$ is the set of points in the $xy$-plane where $f(x, y) = c$ for a constant $c$ (isotherms, isobars, or elevation contours).
> - For a function of three variables $w = F(x, y, z)$, the set $F(x, y, z) = c$ forms a **level surface** in $\mathbb{R}^3$ (such as an isothermal surface or an ellipsoid).

To check the domain of $f(x, y)$, apply the single-variable restrictions simultaneously: denominators cannot equal zero, expressions under even roots must be non-negative, and arguments of logarithms must be strictly positive. For example, $f(x, y) = \frac{\sqrt{x + y - 1}}{\ln(x)}$ requires $x + y \ge 1$, $x > 0$, and $x \neq 1$.

A limit $\lim_{(x, y) \to (a, b)} f(x, y) = L$ exists only if $f(x, y)$ approaches the **same** value $L$ along **every** path in $D$ approaching $(a, b)$. Testing two paths cannot prove that a limit exists, because infinitely many curved paths remain unchecked, yet finding two paths that yield different values proves immediately that the limit **does not exist**.

### 1.2 First-order partial derivatives and trace-slope geometry

When all independent variables except one are held constant, a multivariable function reduces to a single-variable function whose ordinary derivative measures the directional rate of change parallel to that coordinate axis *(Capote & Mandawe p. 178)*.

> [!info] First-order partial derivatives
> Let $z = f(x, y)$ be defined on an open disk containing $(x, y)$.
> - The **partial derivative with respect to $x$** holds $y$ constant and differentiates with respect to $x$:
> $$f_x(x, y) = \frac{\partial f}{\partial x} = \frac{\partial z}{\partial x} = \lim_{h \to 0}\frac{f(x + h, y) - f(x, y)}{h}$$
> - The **partial derivative with respect to $y$** holds $x$ constant and differentiates with respect to $y$:
> $$f_y(x, y) = \frac{\partial f}{\partial y} = \frac{\partial z}{\partial y} = \lim_{h \to 0}\frac{f(x, y + h) - f(x, y)}{h}$$
>
> *(Capote & Mandawe p. 178)*

| Derivative | Standard notations | What is held constant | Geometric meaning at $(x_0, y_0, z_0)$ |
|---|---|---|---|
| Partial w.r.t. $x$ | $\dfrac{\partial f}{\partial x}$, $\dfrac{\partial z}{\partial x}$, $f_x$, $z_x$, $D_x f$ | $y$ is constant | Slope of the trace $z = f(x, y_0)$ in the plane $y = y_0$ |
| Partial w.r.t. $y$ | $\dfrac{\partial f}{\partial y}$, $\dfrac{\partial z}{\partial y}$, $f_y$, $z_y$, $D_y f$ | $x$ is constant | Slope of the trace $z = f(x_0, y)$ in the plane $x = x_0$ |
| Partial w.r.t. $T$ (for $P(R, S, T)$) | $\dfrac{\partial P}{\partial T}$, $P_T$ | $R$ and $S$ are constant | Rate of change of $P$ as $T$ varies with $R, S$ fixed |

Geometrically, slicing the surface $z = f(x, y)$ with the vertical plane $y = y_0$ produces a space curve (the **$x$-trace**) through $P(x_0, y_0, z_0)$. Its tangent slope in the positive $x$-direction is $f_x(x_0, y_0)$. Slicing with the plane $x = x_0$ produces the **$y$-trace**, whose tangent slope in the positive $y$-direction is $f_y(x_0, y_0)$.

> [!tip] Quick fact
> - **Treat non-target variables like numerical constants:** when taking $\partial/\partial x$, a standalone term such as $-5y + 6$ differentiates to $0$, whereas a coefficient $y^2$ in $xy^2$ acts like a constant multiplier and stays as $y^2$.
> - **Three or more variables follow the same rule:** to find $\partial u/\partial x$ for $u(x, y, z)$, hold both $y$ and $z$ constant; any term built purely from $y$ and $z$ differentiates to $0$.

![[c1-6-01.png|600]]
*(a) Surface $z = 5 - 0.35x^2 - 0.5y^2$ sliced by $y = y_0$ (red trace, tangent slope $f_x$) and $x = x_0$ (blue trace, tangent slope $f_y$) at $P(x_0, y_0, z_0)$. (b) Level curves $x^2 + 2y^2 = c$ showing horizontal ($y = 1$) and vertical ($x = 1.5$) constant-variable slices.*

> [!example] Worked Example 1. First-order partial derivatives from Philippine board sources
> Compute the requested partial derivative in each problem:  
> **(a)** Given $z = x^2 + y^3$, find $\dfrac{\partial z}{\partial x}$ and $\dfrac{\partial z}{\partial y}$ *(Capote & Mandawe pp. 178–179)*;[^capote-fz]  
> **(b)** Determine $\dfrac{\partial P}{\partial y}$ and $\dfrac{\partial P}{\partial x}$ for $P = x y^2 - 5x + 6$ *(DAY 10 Lecture #7, #8; Take-Home #84)*;  
> **(c)** Find the partial derivative with respect to $x$ of $f(x, y) = x y^2 - 5y + 6$ *(DAY 10 Take-Home #79)*;  
> **(d)** Find $\dfrac{\partial u}{\partial x}$ for $u = xy + yz + zx$ *(DAY 10 Take-Home #60)*;  
> **(e)** Given $P = 2R^2 S^3 T^{1/2} + R^{1/3} S \sin(2T)$, determine $\dfrac{\partial P}{\partial T}$ *(DAY 10 Lecture #9)*.
>
> **Basis.** Apply single-variable differentiation rules with respect to the named variable while treating every other independent variable as a constant.
>
> **(a) $z = x^2 + y^3$ *(Capote & Mandawe pp. 178–179)*:**
> Differentiate with respect to $x$ ($y^3$ is constant):
> $$\frac{\partial z}{\partial x} = 2x + 0 = 2x$$
> Differentiate with respect to $y$ ($x^2$ is constant):
> $$\frac{\partial z}{\partial y} = 0 + 3y^2 = 3y^2$$
>
> **(b) $P = xy^2 - 5x + 6$ *(DAY 10 Lecture #7, #8; Take-Home #84)*:**
> For $\dfrac{\partial P}{\partial y}$, hold $x$ constant (so $-5x + 6$ is constant and differentiates to $0$):
> $$\frac{\partial P}{\partial y} = x(2y) - 0 + 0 = 2xy$$
> For $\dfrac{\partial P}{\partial x}$, hold $y$ constant (so $y^2$ is the constant coefficient of $x$):
> $$\frac{\partial P}{\partial x} = (1)y^2 - 5 + 0 = y^2 - 5$$
>
> **(c) $f(x, y) = xy^2 - 5y + 6$ *(DAY 10 Take-Home #79)*:**
> Hold $y$ constant (note the $-5y$ term here contains no $x$, unlike part (b), so it vanishes):
> $$\frac{\partial f}{\partial x} = y^2 - 0 + 0 = y^2$$
>
> **(d) $u = xy + yz + zx$ *(DAY 10 Take-Home #60)*:**
> Hold $y$ and $z$ constant (so $yz$ differentiates to $0$):
> $$\frac{\partial u}{\partial x} = y + 0 + z = y + z$$
>
> **(e) $P = 2R^2 S^3 T^{1/2} + R^{1/3} S \sin(2T)$ *(DAY 10 Lecture #9)*:**
> Hold $R$ and $S$ constant, and apply the power rule to $T^{1/2}$ and the chain rule to $\sin(2T)$:
> $$\frac{\partial P}{\partial T} = 2R^2 S^3 \left(\frac{1}{2}T^{-1/2}\right) + R^{1/3} S \bigl(\cos(2T) \cdot 2\bigr)$$
> $$\frac{\partial P}{\partial T} = R^2 S^3 T^{-1/2} + 2R^{1/3} S \cos(2T) = \frac{R^2 S^3}{\sqrt{T}} + 2R^{1/3} S \cos(2T)$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{\partial z}{\partial x} = 2x,\;\dfrac{\partial z}{\partial y} = 3y^2}$  
> > (b) $\boxed{\dfrac{\partial P}{\partial y} = 2xy,\;\dfrac{\partial P}{\partial x} = y^2 - 5}$ (Option C in Take-Home #84)  
> > (c) $\boxed{\dfrac{\partial f}{\partial x} = y^2}$ (Option C in Take-Home #79)  
> > (d) $\boxed{\dfrac{\partial u}{\partial x} = y + z}$ (Option C in Take-Home #60)  
> > (e) $\boxed{\dfrac{\partial P}{\partial T} = \dfrac{R^2 S^3}{\sqrt{T}} + 2R^{1/3} S \cos(2T)}$

### 1.3 Higher-order partial derivatives and Clairaut's Theorem

Because $f_x(x, y)$ and $f_y(x, y)$ are functions of $(x, y)$, each can be differentiated partially again. This yields four second-order partial derivatives:

- **Pure second partials:**
  $$f_{xx} = \frac{\partial}{\partial x}\!\left(\frac{\partial f}{\partial x}\right) = \frac{\partial^2 f}{\partial x^2}, \qquad f_{yy} = \frac{\partial}{\partial y}\!\left(\frac{\partial f}{\partial y}\right) = \frac{\partial^2 f}{\partial y^2}$$
- **Mixed second partials (watch the notation order):**
  $$f_{xy} = (f_x)_y = \frac{\partial}{\partial y}\!\left(\frac{\partial f}{\partial x}\right) = \frac{\partial^2 f}{\partial y\,\partial x}, \qquad f_{yx} = (f_y)_x = \frac{\partial}{\partial x}\!\left(\frac{\partial f}{\partial y}\right) = \frac{\partial^2 f}{\partial x\,\partial y}$$

Notice the opposite reading directions: subscript notation $f_{xy}$ differentiates **left to right** ($x$ first, then $y$), whereas Leibniz fraction notation $\frac{\partial^2 f}{\partial y\,\partial x}$ differentiates **right to left** ($x$ first, then $y$, as in $\frac{\partial}{\partial y}\frac{\partial f}{\partial x}$). For smooth functions in engineering calculus, both orders match.

> [!info] Clairaut's (Schwarz's) Theorem and harmonic functions
> If $f$ is defined on an open disk $D$ containing $(a, b)$ and both mixed partial derivatives $f_{xy}$ and $f_{yx}$ are **continuous** on $D$, then:
> $$f_{xy}(a, b) = f_{yx}(a, b)$$
>
> A twice-continuously-differentiable function $u(x, y)$ is **harmonic** if it satisfies the two-dimensional **Laplace's equation** (governing steady-state heat conduction and irrotational potential flow):
> $$\frac{\partial^2 u}{\partial x^2} + \frac{\partial^2 u}{\partial y^2} = u_{xx} + u_{yy} = 0$$

> [!example] Worked Example 2. Second-order partials, Clairaut's Theorem, and Laplace's equation
> **(a)** Find all four second-order partial derivatives of $f(x, y) = x^3 y^2 - 4x e^y + \sin(2x - y)$ and verify that $f_{xy} = f_{yx}$.  
> **(b)** Show that $u(x, y) = e^x \cos y + x^3 - 3xy^2$ is harmonic ($u_{xx} + u_{yy} = 0$).
>
> **Basis.** Differentiate one variable at a time while holding the other fixed, and compare $f_{xy}$ with $f_{yx}$.
>
> **(a) First-order partials of $f(x, y) = x^3 y^2 - 4x e^y + \sin(2x - y)$:**
> $$f_x = 3x^2 y^2 - 4e^y + 2\cos(2x - y)$$
> $$f_y = 2x^3 y - 4x e^y - \cos(2x - y)$$
> Differentiate $f_x$ with respect to $x$ and $y$:
> $$f_{xx} = \frac{\partial}{\partial x}(f_x) = 6xy^2 - 4\sin(2x - y)$$
> $$f_{xy} = \frac{\partial}{\partial y}(f_x) = 6x^2 y - 4e^y + 2\sin(2x - y)$$
> Differentiate $f_y$ with respect to $y$ and $x$:
> $$f_{yy} = \frac{\partial}{\partial y}(f_y) = 2x^3 - 4x e^y - \sin(2x - y)$$
> $$f_{yx} = \frac{\partial}{\partial x}(f_y) = 6x^2 y - 4e^y + 2\sin(2x - y)$$
> Both mixed partials are identical ($f_{xy} = f_{yx}$), which satisfies Clairaut's Theorem.
>
> **(b) Laplacian of $u(x, y) = e^x \cos y + x^3 - 3xy^2$:**
> Compute $x$-partials (holding $y$ constant):
> $$u_x = e^x \cos y + 3x^2 - 3y^2 \implies u_{xx} = e^x \cos y + 6x$$
> Compute $y$-partials (holding $x$ constant):
> $$u_y = -e^x \sin y - 6xy \implies u_{yy} = -e^x \cos y - 6x$$
> Add the pure second partials:
> $$u_{xx} + u_{yy} = (e^x \cos y + 6x) + (-e^x \cos y - 6x) = 0$$
>
> > [!success] Answer
> > (a) $\boxed{f_{xx} = 6xy^2 - 4\sin(2x - y),\; f_{yy} = 2x^3 - 4x e^y - \sin(2x - y),\; f_{xy} = f_{yx} = 6x^2 y - 4e^y + 2\sin(2x - y)}$  
> > (b) $\boxed{u_{xx} + u_{yy} = 0\text{ identically, so }u\text{ is harmonic}}$

### 1.4 Direct implicit partial differentiation

When $z$ is defined implicitly as a function of $x$ and $y$ by an equation $F(x, y, z) = 0$, you can find $\partial z/\partial x$ directly by differentiating the entire equation with respect to $x$, treating $y$ as a **constant** and treating $z = z(x, y)$ as a **function of $x$** via the single-variable chain rule ($\frac{\partial}{\partial x}(z^n) = n z^{n-1}\frac{\partial z}{\partial x}$). To find $\partial z/\partial y$, repeat while treating $x$ as a constant. Section 3.3 derives the faster $-F_x/F_z$ shortcut from the multivariable chain rule; both methods give identical results.

> [!example] Worked Example 3. Direct implicit partial differentiation
> Find $\dfrac{\partial z}{\partial x}$ and $\dfrac{\partial z}{\partial y}$ at the given point by differentiating implicitly:  
> **(a)** $x^2 + 2y^2 + 3z^2 = 12$ at $(1, 2, 1)$;  
> **(b)** $x^2 z + y z^2 + xy = 3$ at $(1, 1, 1)$.
>
> **Basis.** Verify that the point satisfies the surface equation, then differentiate directly while treating the non-differentiated independent variable as constant and applying the chain rule to $z(x, y)$.
>
> **(a) $x^2 + 2y^2 + 3z^2 = 12$ at $(1, 2, 1)$:**
> Point check: $1^2 + 2(2)^2 + 3(1)^2 = 1 + 8 + 3 = 12$.
> Differentiate w.r.t. $x$ ($y$ constant, so $\partial(2y^2)/\partial x = 0$):
> $$2x + 0 + 6z\frac{\partial z}{\partial x} = 0 \implies \frac{\partial z}{\partial x} = -\frac{x}{3z}$$
> At $(1, 2, 1)$:
> $$\left.\frac{\partial z}{\partial x}\right|_{(1,2,1)} = -\frac{1}{3(1)} = -\frac{1}{3}$$
> Differentiate w.r.t. $y$ ($x$ constant, so $\partial(x^2)/\partial y = 0$):
> $$0 + 4y + 6z\frac{\partial z}{\partial y} = 0 \implies \frac{\partial z}{\partial y} = -\frac{2y}{3z}$$
> At $(1, 2, 1)$:
> $$\left.\frac{\partial z}{\partial y}\right|_{(1,2,1)} = -\frac{2(2)}{3(1)} = -\frac{4}{3}$$
>
> **(b) $x^2 z + y z^2 + xy = 3$ at $(1, 1, 1)$:**
> Point check: $1^2(1) + 1(1)^2 + (1)(1) = 3$.
> Differentiate w.r.t. $x$ ($y$ constant, using the product rule on $x^2 z$):
> $$2xz + x^2\frac{\partial z}{\partial x} + 2yz\frac{\partial z}{\partial x} + y = 0$$
> Collect terms containing $\partial z/\partial x$:
> $$(x^2 + 2yz)\frac{\partial z}{\partial x} = -(2xz + y) \implies \frac{\partial z}{\partial x} = -\frac{2xz + y}{x^2 + 2yz}$$
> Evaluate at $(1, 1, 1)$:
> $$\left.\frac{\partial z}{\partial x}\right|_{(1,1,1)} = -\frac{2(1)(1) + 1}{1^2 + 2(1)(1)} = -\frac{3}{3} = -1$$
> Differentiate w.r.t. $y$ ($x$ constant, using the product rule on $y z^2$):
> $$x^2\frac{\partial z}{\partial y} + z^2 + 2yz\frac{\partial z}{\partial y} + x = 0$$
> Collect terms containing $\partial z/\partial y$:
> $$(x^2 + 2yz)\frac{\partial z}{\partial y} = -(x + z^2) \implies \frac{\partial z}{\partial y} = -\frac{x + z^2}{x^2 + 2yz}$$
> Evaluate at $(1, 1, 1)$:
> $$\left.\frac{\partial z}{\partial y}\right|_{(1,1,1)} = -\frac{1 + 1^2}{1^2 + 2(1)(1)} = -\frac{2}{3}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{\partial z}{\partial x} = -\dfrac{1}{3},\;\dfrac{\partial z}{\partial y} = -\dfrac{4}{3}}$ at $(1, 2, 1)$  
> > (b) $\boxed{\dfrac{\partial z}{\partial x} = -1,\;\dfrac{\partial z}{\partial y} = -\dfrac{2}{3}}$ at $(1, 1, 1)$

---

## 2. Total differential, linear approximation, and error propagation

### 2.1 Differentiability versus existence of partial derivatives

In single-variable calculus, a derivative $f'(a)$ guarantees both continuity and a tangent line at $a$. In two variables, knowing that $f_x(a, b)$ and $f_y(a, b)$ exist along the coordinate axes does not constrain how $f$ behaves along diagonal paths, so $f$ can still be discontinuous or lack a tangent plane at $(a, b)$.

A function $z = f(x, y)$ is **differentiable** at $(a, b)$ when the surface is locally flat enough that $\Delta z$ matches the tangent-plane increment $f_x(a, b)\,\Delta x + f_y(a, b)\,\Delta y$ up to an error that vanishes faster than $\sqrt{(\Delta x)^2 + (\Delta y)^2}$. By the **Differentiability Theorem**, if $f_x$ and $f_y$ exist on an open disk around $(a, b)$ and are **continuous** at $(a, b)$, then $f$ is differentiable at $(a, b)$ and has a tangent plane there.

### 2.2 Total differential and linear approximation

Just as $dy = f'(x)\,dx$ measures the rise along a 2D tangent line in [[M1B.5 Differentials, Newton-Raphson and Indeterminate Forms]], the **total differential** $dz$ measures the rise along the 3D tangent plane over independent increments $dx = \Delta x$ and $dy = \Delta y$.

> [!info] Total differential and multivariable linear approximation
> Let $z = f(x, y)$ be differentiable at $(a, b)$, with independent differentials $dx = \Delta x$ and $dy = \Delta y$.
> - The **total differential** of $z$ is:
> $$dz = f_x(x, y)\,dx + f_y(x, y)\,dy = \frac{\partial z}{\partial x}\,dx + \frac{\partial z}{\partial y}\,dy$$
> - For three variables $w = f(x, y, z)$, the total differential extends directly:
> $$dw = \frac{\partial w}{\partial x}\,dx + \frac{\partial w}{\partial y}\,dy + \frac{\partial w}{\partial z}\,dz$$
> - The **linear approximation (linearization)** of $f$ at $(a, b)$ is the tangent-plane function:
> $$L(x, y) = f(a, b) + f_x(a, b)(x - a) + f_y(a, b)(y - b)$$
> - Exact change vs. differential approximation:
> $$\Delta z = f(a + \Delta x, b + \Delta y) - f(a, b) \approx dz$$

> [!tip] Quick fact
> - **Independent increments first:** for small $\Delta x$ and $\Delta y$, $dz$ sums the separate linear contributions along the $x$-direction ($f_x\,dx$) and the $y$-direction ($f_y\,dy$).
> - **Sign preservation in $L(x, y)$:** when approximating $f(x, y)$ near a clean integer anchor $(a, b)$, keep the exact sign on $dx = x - a$ and $dy = y - b$; if $x < a$, $dx$ is negative.

![[c1-6-02.png|560]]
*Geometric meaning of the total differential $dz$: starting at $P(a, b, f(a, b))$, moving by $\Delta x = dx$ and $\Delta y = dy$ raises the tangent plane by $dz = f_x\,dx + f_y\,dy$, leaving a small curvature gap $|\Delta z - dz|$ to the curved surface $z = f(x, y)$.*

> [!example] Worked Example 4. Total differential, exact increment, and linear approximation
> **(a)** For $z = x^2 - xy + 3y^2$, compute the total differential $dz$ and compare it with the exact change $\Delta z$ as $(x, y)$ moves from $(3, -1)$ to $(3.02, -1.01)$.  
> **(b)** Use multivariable linear approximation near $(3, 4)$ to estimate $\sqrt{(3.02)^2 + (3.97)^2}$.
>
> **Basis.** Evaluate the function and both first partials at the anchor point $(a, b)$, then compute $dz = f_x(a, b)\,dx + f_y(a, b)\,dy$.
>
> **(a) $z = x^2 - xy + 3y^2$ from $(3, -1)$ to $(3.02, -1.01)$:**
> Compute the increments and anchor value:
> $$dx = \Delta x = 3.02 - 3 = 0.02, \qquad dy = \Delta y = -1.01 - (-1) = -0.01$$
> $$z_0 = 3^2 - (3)(-1) + 3(-1)^2 = 9 + 3 + 3 = 15$$
> Compute the first partial derivatives and evaluate at $(3, -1)$:
> $$\frac{\partial z}{\partial x} = 2x - y \implies z_x(3, -1) = 2(3) - (-1) = 7$$
> $$\frac{\partial z}{\partial y} = -x + 6y \implies z_y(3, -1) = -3 + 6(-1) = -9$$
> Compute the total differential $dz$:
> $$dz = 7(0.02) + (-9)(-0.01) = 0.14 + 0.09 = 0.23$$
> Compare with the exact increment $\Delta z$:
> $$z_{\text{new}} = (3.02)^2 - (3.02)(-1.01) + 3(-1.01)^2 = 9.1204 + 3.0502 + 3.0603 = 15.2309$$
> $$\Delta z = 15.2309 - 15 = 0.2309$$
> The linear approximation $dz = 0.23$ misses $\Delta z = 0.2309$ by only $0.0009$.
>
> **(b) Estimate $\sqrt{(3.02)^2 + (3.97)^2}$ using $f(x, y) = \sqrt{x^2 + y^2}$ at $(a, b) = (3, 4)$:**
> Evaluate the anchor and increments:
> $$f(3, 4) = \sqrt{3^2 + 4^2} = \sqrt{25} = 5$$
> $$\Delta x = 3.02 - 3 = 0.02, \qquad \Delta y = 3.97 - 4 = -0.03$$
> Compute the partial derivatives at $(3, 4)$:
> $$f_x = \frac{x}{\sqrt{x^2 + y^2}} \implies f_x(3, 4) = \frac{3}{5} = 0.6$$
> $$f_y = \frac{y}{\sqrt{x^2 + y^2}} \implies f_y(3, 4) = \frac{4}{5} = 0.8$$
> Evaluate $L(3.02, 3.97)$:
> $$L(3.02, 3.97) = 5 + 0.6(0.02) + 0.8(-0.03) = 5 + 0.012 - 0.024 = 4.988$$
> (Exact calculator value: $\sqrt{9.1204 + 15.7609} = \sqrt{24.8813} \approx 4.988116$.)
>
> > [!success] Answer
> > (a) $\boxed{dz = 0.23,\;\Delta z = 0.2309\text{ (error } 0.0009\text{)}}$  
> > (b) $\boxed{\sqrt{(3.02)^2 + (3.97)^2} \approx 4.988}$

### 2.3 Multivariable error propagation

When an engineering quantity $Q = f(x_1, x_2, \dots, x_n)$ is calculated from measured inputs carrying tolerances $\pm |\Delta x_i|$, measurement errors can combine in the same direction to produce a worst-case total error. Using the total differential $dQ = \sum \frac{\partial Q}{\partial x_i}\,dx_i$ with absolute values on every term prevents positive and negative sensitivities from canceling out:

$$|\Delta Q|_{\max} \approx |dQ|_{\max} = \sum_{i=1}^{n} \left|\frac{\partial Q}{\partial x_i}\right| |\Delta x_i|$$

For any **product or power-law formula** $Q = C\,x_1^{p_1} x_2^{p_2} \cdots x_n^{p_n}$, taking the natural logarithm $\ln Q = \ln C + \sum p_i \ln x_i$ and differentiating gives the fastest route to **relative** and **percentage** errors:

$$\left|\frac{dQ}{Q}\right|_{\max} = \sum_{i=1}^{n} |p_i| \left|\frac{\Delta x_i}{x_i}\right|, \qquad \text{Max \% error} = \left|\frac{dQ}{Q}\right|_{\max} \times 100\%$$

Pack 5 ([[M1B.5 Differentials, Newton-Raphson and Indeterminate Forms]]) applied this rule to the closed rectangular box $V = xyz$ in DAY 11 Lecture #27 ($3\text{ ft} \times 4\text{ ft} \times 5\text{ ft}$, $\pm \frac{1}{16}\text{ in}$ tolerance). Worked Example 5 extends the method to conic volume and electrical power where negative exponents appear.

> [!warning] Worst-case sign rule for denominators
> > In $P = V^2 / R$, $\frac{\partial P}{\partial R} = -\frac{V^2}{R^2}$ is **negative**. When finding the **maximum possible error** from tolerances $\pm \Delta V$ and $\pm \Delta R$, an overestimate in $V$ ($+ \Delta V$) combined with an underestimate in $R$ ($- \Delta R$) drives $P$ upward in the same direction. Always take **absolute values** of every term so errors **add**, never subtract.

> [!example] Worked Example 5. Multivariable absolute and percentage error propagation
> **(a)** The base radius and height of a right circular cone are measured as $r = 10\text{ cm}$ ($\pm 0.05\text{ cm}$) and $h = 24\text{ cm}$ ($\pm 0.1\text{ cm}$). Estimate the maximum possible absolute error and percentage error in the computed volume $V = \frac{1}{3}\pi r^2 h$.  
> **(b)** Electrical power dissipated in a resistor is $P = \dfrac{V^2}{R}$, with measured voltage $V = 120 \pm 1.5\text{ V}$ and resistance $R = 24 \pm 0.3\ \Omega$. Find the nominal power, the maximum possible absolute error $dP_{\max}$, and the maximum percentage error.
>
> **Basis.** Apply $|dQ|_{\max} = \sum |Q_{x_i}||\Delta x_i|$ for absolute errors and logarithmic differentials with absolute values for percentage errors.
>
> **(a) Cone volume $V = \frac{1}{3}\pi r^2 h$ at $r = 10\text{ cm}$, $h = 24\text{ cm}$:**
> Nominal volume:
> $$V_0 = \frac{1}{3}\pi (10\text{ cm})^2 (24\text{ cm}) = 800\pi \approx 2513.27\text{ cm}^3$$
> Partial derivatives of $V$ at $(10, 24)$:
> $$\frac{\partial V}{\partial r} = \frac{2}{3}\pi r h = \frac{2}{3}\pi (10\text{ cm})(24\text{ cm}) = 160\pi \approx 502.65\text{ cm}^2$$
> $$\frac{\partial V}{\partial h} = \frac{1}{3}\pi r^2 = \frac{1}{3}\pi (10\text{ cm})^2 = \frac{100\pi}{3} \approx 104.72\text{ cm}^2$$
> Maximum absolute error in volume:
> $$|dV|_{\max} = (160\pi\text{ cm}^2)(0.05\text{ cm}) + \left(\frac{100\pi}{3}\text{ cm}^2\right)(0.1\text{ cm}) = 8\pi + \frac{10\pi}{3} = \frac{34\pi}{3} \approx 35.60\text{ cm}^3$$
> Maximum percentage error via logarithmic differential ($\ln V = \ln(\pi/3) + 2\ln r + \ln h$):
> $$\left|\frac{dV}{V}\right|_{\max} = 2\frac{0.05\text{ cm}}{10\text{ cm}} + 1\frac{0.1\text{ cm}}{24\text{ cm}} = 0.0100 + 0.004167 = 0.014167 \implies 1.42\%$$
>
> **(b) Electrical power $P = V^2 R^{-1}$ at $V = 120\text{ V}$, $R = 24\ \Omega$:**
> Nominal power:
> $$P_0 = \frac{(120\text{ V})^2}{24\ \Omega} = 600\text{ W}$$
> Partial derivatives at $(120, 24)$:
> $$\frac{\partial P}{\partial V} = \frac{2V}{R} = \frac{2(120\text{ V})}{24\ \Omega} = 10\text{ W/V}$$
> $$\frac{\partial P}{\partial R} = -\frac{V^2}{R^2} = -\frac{(120\text{ V})^2}{(24\ \Omega)^2} = -25\text{ W}/\Omega$$
> Maximum absolute error (taking absolute values so both tolerances add):
> $$|dP|_{\max} = |10\text{ W/V}|(1.5\text{ V}) + |-25\text{ W}/\Omega|(0.3\ \Omega) = 15.0\text{ W} + 7.5\text{ W} = 22.5\text{ W}$$
> Maximum percentage error ($\ln P = 2\ln V - \ln R$):
> $$\left|\frac{dP}{P}\right|_{\max} = 2\frac{1.5\text{ V}}{120\text{ V}} + 1\frac{0.3\ \Omega}{24\ \Omega} = 2(0.0125) + 0.0125 = 0.0375 \implies 3.75\%$$
> Check: $3.75\% \times 600\text{ W} = 22.5\text{ W}$, which equals $|dP|_{\max}$.
>
> > [!success] Answer
> > (a) $\boxed{|dV|_{\max} = \dfrac{34\pi}{3} \approx 35.60\text{ cm}^3\quad (1.42\%)}$  
> > (b) $\boxed{P_0 = 600\text{ W},\;|dP|_{\max} = 22.5\text{ W}\quad (3.75\%)}$

---

## 3. Multivariable chain rule and implicit differentiation

### 3.1 Tree diagrams and the single-parameter chain rule ($dz/dt$)

When the inputs $x$ and $y$ of a differentiable function $z = f(x, y)$ are themselves functions of a single parameter $t$ (such as time along a trajectory), $z$ becomes a composite function of $t$ alone. Dividing the total differential $dz = \frac{\partial z}{\partial x}\,dx + \frac{\partial z}{\partial y}\,dy$ by $dt$ yields the **single-parameter multivariable chain rule**:

$$\frac{dz}{dt} = \frac{\partial z}{\partial x}\frac{dx}{dt} + \frac{\partial z}{\partial y}\frac{dy}{dt}$$

For three intermediate variables $w = f(x, y, z)$ with $x(t), y(t), z(t)$, the sum adds one more term: $\frac{dw}{dt} = \frac{\partial w}{\partial x}\frac{dx}{dt} + \frac{\partial w}{\partial y}\frac{dy}{dt} + \frac{\partial w}{\partial z}\frac{dz}{dt}$.

A **dependency tree diagram** prevents missed terms: place the dependent variable at the top, intermediate variables in the middle, and independent variables at the bottom. Multiply derivatives along every path from top to target bottom variable, then sum all paths leading to that bottom variable.

> [!tip] Quick fact
> - **Straight $d$ vs. curly $\partial$:** in $\frac{dz}{dt} = \frac{\partial z}{\partial x}\frac{dx}{dt} + \frac{\partial z}{\partial y}\frac{dy}{dt}$, $z$ ultimately depends on **one** independent variable $t$ (hence ordinary $\frac{dz}{dt}$), and $x(t), y(t)$ each depend on $t$ alone (hence $\frac{dx}{dt}, \frac{dy}{dt}$), while $z(x, y)$ depends on two intermediate variables (hence $\frac{\partial z}{\partial x}, \frac{\partial z}{\partial y}$).
> - **Related rates connection:** any multi-variable related-rates problem (such as $V = \pi r^2 h$ where both $r(t)$ and $h(t)$ vary) is an instance of $\frac{dV}{dt} = \frac{\partial V}{\partial r}\frac{dr}{dt} + \frac{\partial V}{\partial h}\frac{dh}{dt}$.

![[c1-6-03.png|600]]
*Dependency tree diagrams for the multivariable chain rule: (a) single-parameter $z(x(t), y(t))$ summing two paths to $t$; (b) multi-parameter $w(x(u,v), y(u,v), z(u,v))$ summing the three paths leading to $u$ (green) or to $v$ (purple).*

> [!example] Worked Example 6. Single-parameter chain rule ($dz/dt$ and coupled rates)
> **(a)** Given $z = x^2 y + 3xy^4$, where $x = \sin(2t)$ and $y = \cos t$, use the multivariable chain rule to find $\dfrac{dz}{dt}$ at $t = 0$.  
> **(b)** A right circular cylinder has radius $r = 20\text{ in}$ increasing at $1\text{ in/s}$ and height $h = 50\text{ in}$ decreasing at $4\text{ in/s}$. Use the multivariable chain rule to find $\dfrac{dV}{dt}$ at that instant.
>
> **Basis.** Evaluate the intermediate values $x(t_0), y(t_0)$ first, compute all partial and ordinary derivatives, and sum the path products.
>
> **(a) $z = x^2 y + 3xy^4$ with $x = \sin(2t)$, $y = \cos t$ at $t = 0$:**
> At $t = 0$: $x(0) = \sin 0 = 0$ and $y(0) = \cos 0 = 1$.
> Compute partial derivatives of $z$ and ordinary derivatives of $x, y$:
> $$\frac{\partial z}{\partial x} = 2xy + 3y^4, \qquad \frac{\partial z}{\partial y} = x^2 + 12xy^3$$
> $$\frac{dx}{dt} = 2\cos(2t), \qquad \frac{dy}{dt} = -\sin t$$
> Evaluate each factor at $t = 0$ ($x = 0, y = 1$):
> $$\left.\frac{\partial z}{\partial x}\right|_{(0,1)} = 2(0)(1) + 3(1)^4 = 3, \qquad \left.\frac{dx}{dt}\right|_{t=0} = 2\cos 0 = 2$$
> $$\left.\frac{\partial z}{\partial y}\right|_{(0,1)} = 0^2 + 12(0)(1)^3 = 0, \qquad \left.\frac{dy}{dt}\right|_{t=0} = -\sin 0 = 0$$
> Combine via the chain rule:
> $$\left.\frac{dz}{dt}\right|_{t=0} = (3)(2) + (0)(0) = 6$$
>
> **(b) Cylinder volume $V(r, h) = \pi r^2 h$ at $r = 20\text{ in}$, $h = 50\text{ in}$, $\dfrac{dr}{dt} = +1\text{ in/s}$, $\dfrac{dh}{dt} = -4\text{ in/s}$:**
> Apply the chain rule to $V(r(t), h(t))$:
> $$\frac{dV}{dt} = \frac{\partial V}{\partial r}\frac{dr}{dt} + \frac{\partial V}{\partial h}\frac{dh}{dt} = (2\pi r h)\frac{dr}{dt} + (\pi r^2)\frac{dh}{dt}$$
> Substitute the instantaneous dimensions and rates:
> $$\frac{dV}{dt} = 2\pi(20\text{ in})(50\text{ in})(1\text{ in/s}) + \pi(20\text{ in})^2(-4\text{ in/s}) = 2000\pi - 1600\pi = 400\pi \approx 1256.64\text{ in}^3/\text{s}$$
> Because $\frac{dV}{dt} > 0$, the cylinder volume is increasing.
>
> > [!success] Answer
> > (a) $\boxed{\left.\dfrac{dz}{dt}\right|_{t=0} = 6}$  
> > (b) $\boxed{\dfrac{dV}{dt} = 400\pi \approx 1256.64\text{ in}^3/\text{s}}$ (increasing)

### 3.2 Multi-parameter chain rule ($\partial z/\partial u$, $\partial z/\partial v$) and polar coordinates

When $z = f(x, y)$ depends on intermediate variables $x = g(u, v)$ and $y = h(u, v)$ that each depend on **two** independent parameters $u$ and $v$, every derivative in the chain rule becomes partial:

$$\frac{\partial z}{\partial u} = \frac{\partial z}{\partial x}\frac{\partial x}{\partial u} + \frac{\partial z}{\partial y}\frac{\partial y}{\partial u}, \qquad \frac{\partial z}{\partial v} = \frac{\partial z}{\partial x}\frac{\partial x}{\partial v} + \frac{\partial z}{\partial y}\frac{\partial y}{\partial v}$$

A frequent engineering application is converting Cartesian partial derivatives to **polar coordinates** ($x = r\cos\theta$, $y = r\sin\theta$):

$$\frac{\partial z}{\partial r} = \frac{\partial z}{\partial x}\cos\theta + \frac{\partial z}{\partial y}\sin\theta, \qquad \frac{\partial z}{\partial \theta} = \frac{\partial z}{\partial x}(-r\sin\theta) + \frac{\partial z}{\partial y}(r\cos\theta)$$

> [!example] Worked Example 7. Multi-parameter chain rule and polar coordinate derivatives
> **(a)** Let $z = e^x \sin y$, where $x = u v^2$ and $y = u^2 - v$. Find $\dfrac{\partial z}{\partial u}$ and $\dfrac{\partial z}{\partial v}$ at $(u, v) = (1, 1)$.  
> **(b)** For $z = x^2 - y^2$ with $x = r\cos\theta$ and $y = r\sin\theta$, compute $\dfrac{\partial z}{\partial r}$ and $\dfrac{\partial z}{\partial \theta}$ using the chain rule and express the results in terms of $r$ and $\theta$.
>
> **Basis.** Trace the dependency tree $z \to (x, y) \to (u, v)$ (or $(r, \theta)$) and sum the $x$-branch and $y$-branch for each target parameter.
>
> **(a) $z = e^x \sin y$ with $x = uv^2$, $y = u^2 - v$ at $(u, v) = (1, 1)$:**
> First find the intermediate coordinates at $(u, v) = (1, 1)$:
> $$x = (1)(1)^2 = 1, \qquad y = 1^2 - 1 = 0$$
> Compute the first partials of $z$ and evaluate at $(x, y) = (1, 0)$:
> $$\frac{\partial z}{\partial x} = e^x \sin y \implies \left.\frac{\partial z}{\partial x}\right|_{(1,0)} = e^1 \sin 0 = 0$$
> $$\frac{\partial z}{\partial y} = e^x \cos y \implies \left.\frac{\partial z}{\partial y}\right|_{(1,0)} = e^1 \cos 0 = e$$
> Compute the parameter partials at $(u, v) = (1, 1)$:
> $$\frac{\partial x}{\partial u} = v^2 = 1, \qquad \frac{\partial y}{\partial u} = 2u = 2$$
> $$\frac{\partial x}{\partial v} = 2uv = 2, \qquad \frac{\partial y}{\partial v} = -1$$
> Combine along the $u$-branches and $v$-branches:
> $$\left.\frac{\partial z}{\partial u}\right|_{(1,1)} = (0)(1) + (e)(2) = 2e$$
> $$\left.\frac{\partial z}{\partial v}\right|_{(1,1)} = (0)(2) + (e)(-1) = -e$$
>
> **(b) Polar transform of $z = x^2 - y^2$ ($x = r\cos\theta$, $y = r\sin\theta$):**
> Compute Cartesian partials and polar coordinate partials:
> $$\frac{\partial z}{\partial x} = 2x = 2r\cos\theta, \qquad \frac{\partial z}{\partial y} = -2y = -2r\sin\theta$$
> $$\frac{\partial x}{\partial r} = \cos\theta, \quad \frac{\partial y}{\partial r} = \sin\theta, \qquad \frac{\partial x}{\partial \theta} = -r\sin\theta, \quad \frac{\partial y}{\partial \theta} = r\cos\theta$$
> Apply the chain rule and double-angle trig identities:
> $$\frac{\partial z}{\partial r} = (2r\cos\theta)(\cos\theta) + (-2r\sin\theta)(\sin\theta) = 2r(\cos^2\theta - \sin^2\theta) = 2r\cos(2\theta)$$
> $$\frac{\partial z}{\partial \theta} = (2r\cos\theta)(-r\sin\theta) + (-2r\sin\theta)(r\cos\theta) = -4r^2\sin\theta\cos\theta = -2r^2\sin(2\theta)$$
> Check by direct substitution: $z = r^2(\cos^2\theta - \sin^2\theta) = r^2\cos(2\theta)$, whose $r$- and $\theta$-partials match $2r\cos(2\theta)$ and $-2r^2\sin(2\theta)$.
>
> > [!success] Answer
> > (a) $\boxed{\left.\dfrac{\partial z}{\partial u}\right|_{(1,1)} = 2e,\;\left.\dfrac{\partial z}{\partial v}\right|_{(1,1)} = -e}$  
> > (b) $\boxed{\dfrac{\partial z}{\partial r} = 2r\cos(2\theta),\;\dfrac{\partial z}{\partial \theta} = -2r^2\sin(2\theta)}$

### 3.3 Implicit differentiation via partial derivatives ($-F_x/F_y$ and $-F_x/F_z$)

The multivariable chain rule turns implicit differentiation from a multi-line algebraic solve into a one-line ratio.

- **Two variables, $F(x, y) = 0$:** Suppose $y = f(x)$ is defined implicitly by $F(x, y) = 0$. Differentiating $w = F(x, y)$ with respect to $x$ via the chain rule gives:
  $$\frac{dw}{dx} = F_x \frac{dx}{dx} + F_y \frac{dy}{dx} = 0 \implies \frac{dy}{dx} = -\frac{F_x}{F_y} \qquad (F_y \neq 0)$$
- **Three variables, $F(x, y, z) = 0$:** Suppose $z = f(x, y)$ is defined implicitly by $F(x, y, z) = 0$. Differentiating with respect to $x$ (holding $y$ constant, so $\partial y/\partial x = 0$) and with respect to $y$ (holding $x$ constant, so $\partial x/\partial y = 0$) gives:
  $$F_x(1) + F_y(0) + F_z\frac{\partial z}{\partial x} = 0 \implies \frac{\partial z}{\partial x} = -\frac{F_x}{F_z} \qquad (F_z \neq 0)$$
  $$F_x(0) + F_y(1) + F_z\frac{\partial z}{\partial y} = 0 \implies \frac{\partial z}{\partial y} = -\frac{F_y}{F_z} \qquad (F_z \neq 0)$$

> [!note] Euler's cyclic relation (thermodynamics trap)
> For an equation of state $F(P, V, T) = 0$ (such as the ideal gas law $PV - nRT = 0$), applying the $-F_i/F_j$ formula to each pair gives:
> $$\left(\frac{\partial P}{\partial V}\right)_T \left(\frac{\partial V}{\partial T}\right)_P \left(\frac{\partial T}{\partial P}\right)_V = \left(-\frac{F_V}{F_P}\right)\left(-\frac{F_T}{F_V}\right)\left(-\frac{F_P}{F_T}\right) = -1$$
> Partial derivatives do **not** cancel like ordinary fractions; three minus signs survive, so the product equals **$-1$** rather than $+1$.

> [!example] Worked Example 8. Implicit differentiation with $-F_x/F_y$ and $-F_x/F_z$
> **(a)** Find $\dfrac{dy}{dx}$ for the folium of Descartes $x^3 + y^3 = 6xy$ and evaluate the slope at $(3, 3)$.  
> **(b)** Find $\dfrac{\partial z}{\partial x}$ and $\dfrac{\partial z}{\partial y}$ for $x^3 + y^3 + z^3 - 6xyz = 7$ at $(1, 1, -1)$.
>
> **Basis.** Move all terms to one side to form $F = 0$ first, then apply $\frac{dy}{dx} = -\frac{F_x}{F_y}$ or $\frac{\partial z}{\partial x} = -\frac{F_x}{F_z}, \frac{\partial z}{\partial y} = -\frac{F_y}{F_z}$.
>
> **(a) $x^3 + y^3 = 6xy$ at $(3, 3)$:**
> Rewrite in zero form: $F(x, y) = x^3 + y^3 - 6xy = 0$ (check: $27 + 27 - 54 = 0$).
> Compute $F_x$ and $F_y$:
> $$F_x = 3x^2 - 6y, \qquad F_y = 3y^2 - 6x$$
> Apply the implicit formula:
> $$\frac{dy}{dx} = -\frac{3x^2 - 6y}{3y^2 - 6x} = \frac{2y - x^2}{y^2 - 2x}$$
> Evaluate at $(3, 3)$:
> $$\left.\frac{dy}{dx}\right|_{(3,3)} = \frac{2(3) - 3^2}{3^2 - 2(3)} = \frac{6 - 9}{9 - 6} = \frac{-3}{3} = -1$$
>
> **(b) $x^3 + y^3 + z^3 - 6xyz = 7$ at $(1, 1, -1)$:**
> Rewrite in zero form: $F(x, y, z) = x^3 + y^3 + z^3 - 6xyz - 7 = 0$ (check: $1 + 1 - 1 - 6(1)(1)(-1) - 7 = 7 - 7 = 0$).
> Compute the three first partials:
> $$F_x = 3x^2 - 6yz, \qquad F_y = 3y^2 - 6xz, \qquad F_z = 3z^2 - 6xy$$
> Apply the 3D implicit formulas (factoring out $3$):
> $$\frac{\partial z}{\partial x} = -\frac{3x^2 - 6yz}{3z^2 - 6xy} = \frac{2yz - x^2}{z^2 - 2xy}$$
> $$\frac{\partial z}{\partial y} = -\frac{3y^2 - 6xz}{3z^2 - 6xy} = \frac{2xz - y^2}{z^2 - 2xy}$$
> Evaluate at $(1, 1, -1)$:
> $$\left.\frac{\partial z}{\partial x}\right|_{(1,1,-1)} = \frac{2(1)(-1) - 1^2}{(-1)^2 - 2(1)(1)} = \frac{-3}{-1} = 3$$
> $$\left.\frac{\partial z}{\partial y}\right|_{(1,1,-1)} = \frac{2(1)(-1) - 1^2}{(-1)^2 - 2(1)(1)} = \frac{-3}{-1} = 3$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{dy}{dx} = \dfrac{2y - x^2}{y^2 - 2x},\;\left.\dfrac{dy}{dx}\right|_{(3,3)} = -1}$  
> > (b) $\boxed{\left.\dfrac{\partial z}{\partial x}\right|_{(1,1,-1)} = 3,\;\left.\dfrac{\partial z}{\partial y}\right|_{(1,1,-1)} = 3}$

---

## 4. Gradient vector, directional derivatives, tangent planes, and normal lines

### 4.1 The gradient vector and directional derivative

Partial derivatives $f_x$ and $f_y$ measure rates of change only along the coordinate directions $\mathbf{i} = \langle 1, 0 \rangle$ and $\mathbf{j} = \langle 0, 1 \rangle$. To find the rate of change along **any** unit direction $\mathbf{u} = \langle u_1, u_2 \rangle$ ($\|\mathbf{u}\| = \sqrt{u_1^2 + u_2^2} = 1$), move along the line $x(s) = x_0 + s u_1$, $y(s) = y_0 + s u_2$ and differentiate $g(s) = f(x(s), y(s))$ at $s = 0$ using the chain rule:

$$\left.\frac{dg}{ds}\right|_{s=0} = f_x(x_0, y_0)\frac{dx}{ds} + f_y(x_0, y_0)\frac{dy}{ds} = f_x(x_0, y_0)u_1 + f_y(x_0, y_0)u_2$$

This dot product packages the two first partials into a single vector called the **gradient**.

> [!info] Gradient vector and directional derivative
> For a differentiable function $f(x, y)$, the **gradient vector** is:
> $$\nabla f(x, y) = \langle f_x(x, y),\; f_y(x, y) \rangle = \frac{\partial f}{\partial x}\mathbf{i} + \frac{\partial f}{\partial y}\mathbf{j}$$
> (In three variables, $\nabla F(x, y, z) = \langle F_x, F_y, F_z \rangle = F_x\,\mathbf{i} + F_y\,\mathbf{j} + F_z\,\mathbf{k}$.)
>
> The **directional derivative** of $f$ at $(x_0, y_0)$ in the direction of a **unit vector** $\mathbf{u} = \langle u_1, u_2 \rangle$ ($\|\mathbf{u}\| = 1$) is:
> $$D_{\mathbf{u}} f(x_0, y_0) = \nabla f(x_0, y_0) \cdot \mathbf{u} = f_x(x_0, y_0)u_1 + f_y(x_0, y_0)u_2$$

> [!warning] Always normalize the direction vector first
> If a problem specifies direction using a non-unit vector $\mathbf{v}$ (for example, "in the direction of $\mathbf{v} = 3\mathbf{i} + 4\mathbf{j}$" or "from $P$ toward $Q$"), you **must** divide by $\|\mathbf{v}\|$ to get $\mathbf{u} = \mathbf{v}/\|\mathbf{v}\|$ before taking the dot product $\nabla f \cdot \mathbf{u}$. Using $\mathbf{v}$ directly multiplies the true directional derivative by $\|\mathbf{v}\|$.

### 4.2 Steepest ascent, steepest descent, and orthogonality to level sets

Writing the dot product in geometric form reveals why $\nabla f$ controls every directional rate at $(x_0, y_0)$:

$$D_{\mathbf{u}} f = \nabla f \cdot \mathbf{u} = \|\nabla f\|\,\|\mathbf{u}\|\cos\theta = \|\nabla f\|\cos\theta$$

where $\theta$ is the angle between $\nabla f$ and the unit vector $\mathbf{u}$ (since $\|\mathbf{u}\| = 1$). Because $-1 \le \cos\theta \le 1$:

| Angle $\theta$ | Unit direction $\mathbf{u}$ | Value of $D_{\mathbf{u}} f$ | Physical / geometric meaning |
|---|---|---|---|
| $\theta = 0^\circ$ | $\mathbf{u} = \dfrac{\nabla f}{\|\nabla f\|}$ | $+\|\nabla f\|$ (maximum) | **Steepest ascent** (fastest rate of increase) |
| $\theta = 180^\circ$ | $\mathbf{u} = -\dfrac{\nabla f}{\|\nabla f\|}$ | $-\|\nabla f\|$ (minimum) | **Steepest descent** (fastest rate of decrease) |
| $\theta = 90^\circ$ | $\mathbf{u} \perp \nabla f$ | $0$ | **Tangent to the level curve/surface** $f = c$ |

Consider a smooth curve $\mathbf{r}(t) = \langle x(t), y(t) \rangle$ lying inside a level curve $f(x, y) = c$. Differentiating $f(x(t), y(t)) = c$ with respect to $t$ gives $\nabla f \cdot \mathbf{r}'(t) = 0$. Therefore, **whenever $\nabla f \neq \mathbf{0}$, the gradient $\nabla f$ is orthogonal (normal) to the level curve $f(x, y) = c$ in 2D and normal to the level surface $F(x, y, z) = c$ in 3D**.

![[c1-6-04.png|600]]
*(a) Level curves of $T(x, y) = 100 - x^2 - 2y^2$ at $P(3, 2)$: $\nabla T = \langle -6, -8 \rangle$ points normal to $T = 83$ toward higher values, $-\nabla T$ gives steepest descent, and the tangent direction gives zero rate of change. (b) On $F(x, y, z) = x^2 + 2y^2 + 3z^2 = 12$, $\nabla F(1, 2, -1) = \langle 2, 8, -6 \rangle$ is the normal vector to the tangent plane.*

> [!example] Worked Example 9. Gradient, directional derivative, and steepest ascent
> The temperature on a metal plate is $T(x, y) = 100 - x^2 - 2y^2$ (in ${}^\circ\text{C}$, with $x, y$ in meters). At the point $P(3, 2)$:  
> **(a)** Find the gradient $\nabla T(3, 2)$.  
> **(b)** Find the directional derivative $D_{\mathbf{u}} T$ at $P(3, 2)$ in the direction toward $Q(8, 14)$.  
> **(c)** Find the direction (unit vector) and magnitude of the maximum rate of temperature increase (steepest ascent) and steepest decrease from $P(3, 2)$.
>
> **Basis.** Compute $\nabla T = \langle T_x, T_y \rangle$ at $P(3, 2)$, normalize the displacement vector $\overrightarrow{PQ}$ to obtain $\mathbf{u}$, and compute $D_{\mathbf{u}} T = \nabla T \cdot \mathbf{u}$.
>
> **(a) Gradient at $P(3, 2)$:**
> $$T_x = -2x \implies T_x(3, 2) = -6, \qquad T_y = -4y \implies T_y(3, 2) = -8$$
> $$\nabla T(3, 2) = \langle -6,\; -8 \rangle = -6\mathbf{i} - 8\mathbf{j}\ {}^\circ\text{C/m}$$
>
> **(b) Directional derivative toward $Q(8, 14)$:**
> Displacement vector from $P(3, 2)$ to $Q(8, 14)$:
> $$\mathbf{v} = \langle 8 - 3,\; 14 - 2 \rangle = \langle 5,\; 12 \rangle \implies \|\mathbf{v}\| = \sqrt{5^2 + 12^2} = \sqrt{169} = 13$$
> Unit vector in the direction of $\mathbf{v}$:
> $$\mathbf{u} = \frac{\mathbf{v}}{\|\mathbf{v}\|} = \left\langle \frac{5}{13},\; \frac{12}{13} \right\rangle$$
> Dot product with $\nabla T(3, 2)$:
> $$D_{\mathbf{u}} T(3, 2) = \langle -6, -8 \rangle \cdot \left\langle \frac{5}{13}, \frac{12}{13} \right\rangle = \frac{-30 - 96}{13} = -\frac{126}{13} \approx -9.692\ {}^\circ\text{C/m}$$
>
> **(c) Steepest ascent and steepest descent:**
> Magnitude of the gradient at $P(3, 2)$:
> $$\|\nabla T(3, 2)\| = \sqrt{(-6)^2 + (-8)^2} = \sqrt{36 + 64} = 10\ {}^\circ\text{C/m}$$
> - Maximum rate of increase: **$+10\ {}^\circ\text{C/m}$** in the unit direction $\mathbf{u}_{\text{max}} = \dfrac{\nabla T}{\|\nabla T\|} = \left\langle -\dfrac{3}{5}, -\dfrac{4}{5} \right\rangle$ (toward the origin $(0, 0)$ where $T = 100\ {}^\circ\text{C}$ is hottest).
> - Maximum rate of decrease (steepest descent): **$-10\ {}^\circ\text{C/m}$** in the unit direction $\mathbf{u}_{\text{min}} = \left\langle \dfrac{3}{5}, \dfrac{4}{5} \right\rangle$.
> Note that $|D_{\mathbf{u}} T| = 9.692 < 10$, as required because $\mathbf{u}$ is not aligned with $\pm \nabla T$.
>
> > [!success] Answer
> > (a) $\boxed{\nabla T(3, 2) = \langle -6,\; -8 \rangle\ {}^\circ\text{C/m}}$  
> > (b) $\boxed{D_{\mathbf{u}} T = -\dfrac{126}{13} \approx -9.692\ {}^\circ\text{C/m}}$  
> > (c) $\boxed{\text{Max increase: } 10\ {}^\circ\text{C/m along }\left\langle -\tfrac{3}{5}, -\tfrac{4}{5} \right\rangle;\quad\text{Max decrease: } -10\ {}^\circ\text{C/m along }\left\langle \tfrac{3}{5}, \tfrac{4}{5} \right\rangle}$

### 4.3 Tangent planes and normal lines to surfaces

Because $\nabla F(P_0)$ is normal to the level surface $F(x, y, z) = c$ at $P_0(x_0, y_0, z_0)$, it directly provides the normal vector needed to write both the **tangent plane** and the **normal line** at $P_0$ (whenever $\nabla F(P_0) \neq \mathbf{0}$):

- **Implicit surface $F(x, y, z) = c$ at $P_0(x_0, y_0, z_0)$:**
  - Normal vector: $\mathbf{n} = \nabla F(P_0) = \langle F_x(P_0), F_y(P_0), F_z(P_0) \rangle$.
  - **Tangent plane:**
    $$F_x(P_0)(x - x_0) + F_y(P_0)(y - y_0) + F_z(P_0)(z - z_0) = 0$$
  - **Normal line** (parametric and symmetric forms):
    $$x = x_0 + F_x(P_0)t, \quad y = y_0 + F_y(P_0)t, \quad z = z_0 + F_z(P_0)t \qquad \Longleftrightarrow \qquad \frac{x - x_0}{F_x(P_0)} = \frac{y - y_0}{F_y(P_0)} = \frac{z - z_0}{F_z(P_0)}$$
- **Explicit surface $z = f(x, y)$ at $(x_0, y_0, z_0)$:**
  Setting $F(x, y, z) = f(x, y) - z = 0$ gives $\nabla F = \langle f_x, f_y, -1 \rangle$, so the tangent plane and normal line become:
  $$z - z_0 = f_x(x_0, y_0)(x - x_0) + f_y(x_0, y_0)(y - y_0), \qquad \frac{x - x_0}{f_x(x_0, y_0)} = \frac{y - y_0}{f_y(x_0, y_0)} = \frac{z - z_0}{-1}$$

Notice that the explicit tangent plane equation $z = f(x_0, y_0) + f_x(x_0, y_0)(x - x_0) + f_y(x_0, y_0)(y - y_0)$ is identical to the linear approximation $L(x, y)$ from Section 2.2. Full vector-field operators ($\nabla \cdot \mathbf{F}$ divergence, $\nabla \times \mathbf{F}$ curl) and line/surface integrals belong to Advanced Engineering Mathematics (roadmap 8.2).

> [!example] Worked Example 10. Tangent planes and normal lines to explicit and implicit surfaces
> **(a)** Find the equation of the tangent plane to the explicit surface $z = x^2 + 3xy - y^2$ at $(2, 1, 9)$.  
> **(b)** Find the tangent plane and symmetric normal line to the ellipsoid $x^2 + 2y^2 + 3z^2 = 12$ at $P_0(1, 2, -1)$.
>
> **Basis.** Use $z - z_0 = f_x(x - x_0) + f_y(y - y_0)$ for an explicit surface $z = f(x, y)$ and $\nabla F(P_0)$ as the normal vector for an implicit level surface $F(x, y, z) = c$.
>
> **(a) Explicit surface $z = x^2 + 3xy - y^2$ at $(2, 1, 9)$:**
> Point check: $z(2, 1) = 2^2 + 3(2)(1) - 1^2 = 4 + 6 - 1 = 9$.
> Compute first partials at $(2, 1)$:
> $$f_x = 2x + 3y \implies f_x(2, 1) = 2(2) + 3(1) = 7$$
> $$f_y = 3x - 2y \implies f_y(2, 1) = 3(2) - 2(1) = 4$$
> Write the tangent plane equation:
> $$z - 9 = 7(x - 2) + 4(y - 1) \implies 7x + 4y - z = 9$$
>
> **(b) Implicit ellipsoid $F(x, y, z) = x^2 + 2y^2 + 3z^2 - 12 = 0$ at $P_0(1, 2, -1)$:**
> Point check: $1^2 + 2(2)^2 + 3(-1)^2 = 1 + 8 + 3 = 12$.
> Compute $\nabla F(1, 2, -1)$:
> $$F_x = 2x \implies F_x(P_0) = 2(1) = 2$$
> $$F_y = 4y \implies F_y(P_0) = 4(2) = 8$$
> $$F_z = 6z \implies F_z(P_0) = 6(-1) = -6$$
> Tangent plane using $\mathbf{n} = \langle 2, 8, -6 \rangle$:
> $$2(x - 1) + 8(y - 2) - 6(z + 1) = 0 \implies 2x + 8y - 6z = 24 \implies x + 4y - 3z = 12$$
> Symmetric equations of the normal line through $(1, 2, -1)$:
> $$\frac{x - 1}{2} = \frac{y - 2}{8} = \frac{z + 1}{-6} \qquad \left(\text{or equivalently }\frac{x - 1}{1} = \frac{y - 2}{4} = \frac{z + 1}{-3}\right)$$
>
> > [!success] Answer
> > (a) $\boxed{7x + 4y - z = 9}$  
> > (b) $\boxed{\text{Tangent plane: } x + 4y - 3z = 12;\quad\text{Normal line: }\dfrac{x - 1}{1} = \dfrac{y - 2}{4} = \dfrac{z + 1}{-3}}$

---

## 5. Two-variable extrema and the Second Partials Test

### 5.1 Critical points of $f(x, y)$

In [[M1B.4 Curve Sketching, Rates and Optimization]], an interior local extremum of a single-variable function required $f'(c) = 0$ (horizontal tangent line) or $f'(c)$ undefined. For a surface $z = f(x, y)$, an interior local maximum or minimum must have a horizontal tangent plane, which forces both slope components to vanish simultaneously.

> [!info] Critical points in two variables
> A point $(a, b)$ in the domain of $f(x, y)$ is a **critical point** if either:
> $$f_x(a, b) = 0 \quad \text{and} \quad f_y(a, b) = 0$$
> or at least one of $f_x(a, b)$ or $f_y(a, b)$ does not exist.

To find all stationary critical points, solve the coupled system $f_x(x, y) = 0$ and $f_y(x, y) = 0$ simultaneously. Watch out for spurious solutions created by dividing by a variable that could equal zero; factor instead of dividing.

### 5.2 The Second Partials Test (Hessian discriminant)

A stationary point where $f_x = f_y = 0$ can be a **local minimum** (cupping upward in all directions, like $z = x^2 + y^2$), a **local maximum** (cupping downward in all directions, like $z = -x^2 - y^2$), or a **saddle point** (cupping upward along one cross-section and downward along another, like $z = x^2 - y^2$). Checking only $f_{xx}$ and $f_{yy}$ is not enough because cross-curvature $f_{xy}$ can twist a surface along a diagonal into a saddle.

> [!info] Second Partials Test
> Suppose the second partial derivatives of $f$ are continuous on an open disk centered at $(a, b)$, and $f_x(a, b) = 0$ and $f_y(a, b) = 0$. Define the **Hessian discriminant** $D$:
> $$D(a, b) = f_{xx}(a, b)\,f_{yy}(a, b) - \bigl[f_{xy}(a, b)\bigr]^2 = \begin{vmatrix} f_{xx} & f_{xy} \\ f_{xy} & f_{yy} \end{vmatrix}$$
>
> - If $D > 0$ and $f_{xx}(a, b) > 0$, then $f(a, b)$ is a **local minimum**.
> - If $D > 0$ and $f_{xx}(a, b) < 0$, then $f(a, b)$ is a **local maximum**.
> - If $D < 0$, then $(a, b)$ is a **saddle point** (neither a local max nor a local min).
> - If $D = 0$, the test is **inconclusive**; inspect $f(x, y) - f(a, b)$ directly near $(a, b)$.

> [!tip] Quick fact
> - **Instant saddle shortcut:** if $f_{xx}$ and $f_{yy}$ have **opposite signs** ($f_{xx} f_{yy} < 0$), then $D = f_{xx} f_{yy} - f_{xy}^2$ is automatically negative, so $(a, b)$ is a **saddle point** without even computing $f_{xy}$.
> - **Why $f_{xx}$ alone suffices when $D > 0$:** since $D = f_{xx} f_{yy} - f_{xy}^2 > 0$ forces $f_{xx} f_{yy} > f_{xy}^2 \ge 0$, $f_{xx}$ and $f_{yy}$ must have the same sign.

![[c1-6-05.png|600]]
*(a) Contours of $f(x, y) = x^3 - 3xy + y^3$ showing the saddle point at $(0, 0)$ where the zero-level curve crosses itself ($D = -9 < 0$) and the closed elliptic contours surrounding the local minimum at $(1, 1)$ ($D = 27 > 0, f_{xx} = 6 > 0$). (b) Classic saddle $z = x^2 - y^2$ curving upward along $y = 0$ and downward along $x = 0$.*

> [!example] Worked Example 11. Classifying critical points and optimizing an open box
> **(a)** Find and classify all critical points of $f(x, y) = x^3 - 3xy + y^3$.  
> **(b)** An open-top rectangular tank must hold a fixed volume of $32\text{ m}^3$. Use two-variable optimization and the Second Partials Test to find the dimensions $(x, y, z)$ that minimize the total inner surface area $S$ (base plus four walls).
>
> **Basis.** Set both first partials equal to zero to locate critical points, then evaluate $D = f_{xx} f_{yy} - f_{xy}^2$ and $f_{xx}$ at each candidate.
>
> **(a) Critical points of $f(x, y) = x^3 - 3xy + y^3$:**
> Set first partials to zero:
> $$f_x = 3x^2 - 3y = 0 \implies y = x^2$$
> $$f_y = 3y^2 - 3x = 0 \implies x = y^2$$
> Substitute $y = x^2$ into $x = y^2$:
> $$x = (x^2)^2 = x^4 \implies x(x^3 - 1) = 0 \implies x = 0 \text{ or } x = 1$$
> Since $y = x^2$, the two real critical points are $(0, 0)$ and $(1, 1)$.
> Compute the second partials:
> $$f_{xx} = 6x, \qquad f_{yy} = 6y, \qquad f_{xy} = -3$$
> So $D(x, y) = (6x)(6y) - (-3)^2 = 36xy - 9$.
> - At $(0, 0)$: $D(0, 0) = 36(0)(0) - 9 = -9 < 0 \implies$ **saddle point** with $f(0, 0) = 0$.
> - At $(1, 1)$: $D(1, 1) = 36(1)(1) - 9 = 27 > 0$ and $f_{xx}(1, 1) = 6 > 0 \implies$ **local minimum** with $f(1, 1) = 1 - 3 + 1 = -1$.
>
> **(b) Minimum surface area of an open tank ($V = xyz = 32\text{ m}^3$, $x, y, z > 0$):**
> Eliminate $z = \dfrac{32}{xy}$ in the surface area $S = xy + 2xz + 2yz$:
> $$S(x, y) = xy + 2x\left(\frac{32}{xy}\right) + 2y\left(\frac{32}{xy}\right) = xy + \frac{64}{y} + \frac{64}{x}$$
> Set first partials to zero:
> $$S_x = y - \frac{64}{x^2} = 0 \implies y = \frac{64}{x^2}$$
> $$S_y = x - \frac{64}{y^2} = 0 \implies x = \frac{64}{y^2}$$
> Substitute $y = 64/x^2$ into $x y^2 = 64$:
> $$x\left(\frac{64}{x^2}\right)^2 = 64 \implies \frac{4096}{x^3} = 64 \implies x^3 = 64 \implies x = 4\text{ m}$$
> Then $y = \dfrac{64}{4^2} = 4\text{ m}$ and $z = \dfrac{32}{(4)(4)} = 2\text{ m}$.
> Verify via the Second Partials Test at $(4, 4)$:
> $$S_{xx} = \frac{128}{x^3} = \frac{128}{64} = 2 > 0, \qquad S_{yy} = \frac{128}{y^3} = 2, \qquad S_{xy} = 1$$
> $$D(4, 4) = (2)(2) - 1^2 = 3 > 0$$
> Since $D > 0$ and $S_{xx} > 0$, $(4, 4)$ gives the minimum surface area $S_{\min} = 4(4) + 2(4)(2) + 2(4)(2) = 48\text{ m}^2$.
>
> > [!success] Answer
> > (a) $\boxed{(0, 0)\text{ is a saddle point }(f = 0);\quad (1, 1)\text{ is a local minimum }(f = -1)}$  
> > (b) $\boxed{4\text{ m} \times 4\text{ m} \times 2\text{ m}\text{ high},\; S_{\min} = 48\text{ m}^2}$

---

## 6. Self-checks

> [!question]- 1. Evaluate $\lim_{(x, y) \to (0, 0)} \dfrac{xy}{x^2 + y^2}$ along $y = 0$ and along $y = x$. What does the comparison prove?
> > [!success]- Answer
> > Along $y = 0$ ($x \neq 0$), the quotient equals $\dfrac{0}{x^2} = 0$, so the path limit is $0$. Along $y = x$ ($x \neq 0$), the quotient equals $\dfrac{x^2}{2x^2} = \dfrac{1}{2}$, so the path limit is $\frac{1}{2}$. Because two paths approaching $(0, 0)$ produce different limits ($0 \neq \frac{1}{2}$), the two-variable limit **does not exist**.

> [!question]- 2. Compute $f_{xy}$ and $f_{yx}$ for $f(x, y) = x\sin y + y^2 e^x$ and explain why they agree.
> > [!success]- Answer
> > $f_x = \sin y + y^2 e^x \implies f_{xy} = \cos y + 2y e^x$. Similarly, $f_y = x\cos y + 2y e^x \implies f_{yx} = \cos y + 2y e^x$. Because both mixed partials are continuous everywhere on $\mathbb{R}^2$, Clairaut's Theorem guarantees $f_{xy} = f_{yx}$.

> [!question]- 3. Why can two variables measured with tolerances $\pm \Delta r$ and $\pm \Delta h$ in $V = \pi r^2 h$ produce a larger worst-case error than adding $\Delta r$ and subtracting $\Delta h$, and why do negative partial derivatives still add in $|dQ|_{\max}$?
> > [!success]- Answer
> > Measurement tolerances allow each variable to be off in either sign. In $Q = V^2/R$, overestimating $V$ ($+\Delta V$) and underestimating $R$ ($-\Delta R$) both increase $Q$, because $\frac{\partial Q}{\partial R} < 0$ multiplied by $-\Delta R$ is positive. Taking absolute values in $|dQ|_{\max} = \sum \left|\frac{\partial Q}{\partial x_i}\right||\Delta x_i|$ captures the worst-case combination of signs.

> [!question]- 4. For the ideal gas relation $PV = nRT$ ($nR$ constant), compute $\left(\dfrac{\partial P}{\partial V}\right)_T \left(\dfrac{\partial V}{\partial T}\right)_P \left(\dfrac{\partial T}{\partial P}\right)_V$. Why is the product not $+1$?
> > [!success]- Answer
> > Using $P = nRT/V$, $V = nRT/P$, and $T = PV/(nR)$: $\left(-\dfrac{nRT}{V^2}\right)\left(\dfrac{nR}{P}\right)\left(\dfrac{V}{nR}\right) = -\dfrac{nRT}{PV} = -1$. Each partial holds a different third variable constant, so the denominators and numerators do not represent the same increments; Euler's cyclic identity always equals $-1$, not $+1$.

> [!question]- 5. A student computes the directional derivative of $f(x, y) = x^2 + y^2$ at $(1, 2)$ in the direction of $\mathbf{v} = \langle 3, 4 \rangle$ as $\nabla f \cdot \mathbf{v} = 2(3) + 4(4) = 22$. What is the mistake, and what is the true value?
> > [!success]- Answer
> > $\mathbf{v} = \langle 3, 4 \rangle$ is not a unit vector ($\|\mathbf{v}\| = 5$). Dividing by $\|\mathbf{v}\| = 5$ gives $\mathbf{u} = \langle 3/5, 4/5 \rangle$, so the true directional derivative is $D_{\mathbf{u}} f(1, 2) = \dfrac{22}{5} = 4.4$. (Note also that $22$ exceeds $\|\nabla f(1, 2)\| = \sqrt{2^2 + 4^2} = \sqrt{20} \approx 4.472$, which is impossible for any directional derivative.)

> [!question]- 6. For $f(x, y) = x^4 + y^4$, compute $D(0, 0)$. Does the Second Partials Test classify $(0, 0)$?
> > [!success]- Answer
> > $f_x = 4x^3 = 0$ and $f_y = 4y^3 = 0$ at $(0, 0)$, with $f_{xx}(0, 0) = 0$, $f_{yy}(0, 0) = 0$, and $f_{xy}(0, 0) = 0$, so $D(0, 0) = 0$ and the Second Partials Test is **inconclusive**. Direct inspection shows $f(x, y) = x^4 + y^4 > 0 = f(0, 0)$ for all $(x, y) \neq (0, 0)$, so $(0, 0)$ is a **local (and global) minimum**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Direct partial derivatives of polynomial, trig, or multi-letter expressions
- **Spot it:** "partial derivative with respect to $x$" (or $y$, or $T$), $\dfrac{\partial P}{\partial T}$, $f_x$, $f_y$ *(DAY 10 Lecture #7–#9, Take-Home #60, #79, #84)*.
- **3-Minute Steps:**
  1. Circle the target variable (e.g., $x$ or $T$); treat every other letter as a fixed constant number.
  2. Delete standalone terms that do not contain the target variable (they differentiate to $0$).
  3. Apply ordinary single-variable rules (power, product, trig chain rule) to the remaining terms.
- **Traps & conventions:** dropping a constant factor like $y^2$ in $xy^2$ (its $x$-derivative is $y^2$, not $0$) or failing to drop a standalone $-5y$ when differentiating w.r.t. $x$; forgetting the inner factor $2$ when differentiating $\sin(2T)$ w.r.t. $T$.
- **Sanity check:** plug a quick numerical point (e.g., $x=1, y=2$) and verify that increasing the target variable by $0.001$ changes $f$ by roughly $f_x \times 0.001$.

### Pattern 2: Total differential, linear approximation, and multivariable error bounds
- **Spot it:** "total differential $dz$", "approximate change", "maximum error", or "percentage error" involving 2+ measured variables ($r, h$, $V, R$, $x, y, z$).
- **3-Minute Steps:**
  1. Write $Q(x_1, \dots, x_n)$ in consistent units.
  2. For absolute error: compute each partial $Q_{x_i}$ at the nominal point and sum $|dQ|_{\max} = \sum |Q_{x_i}||\Delta x_i|$.
  3. For percentage error on $Q = C x^a y^b z^{-c}$: sum $|a|\frac{|\Delta x|}{x} + |b|\frac{|\Delta y|}{y} + |c|\frac{|\Delta z|}{z}$ and multiply by $100\%$.
- **Traps & conventions:** letting negative partials (from denominators like $1/R$) subtract from the error bound; mixing inches and feet or cm and m.
- **Sanity check:** check that $|dQ|_{\max} / Q_0$ equals the percentage-error decimal obtained from logarithmic differentiation.

### Pattern 3: Multivariable chain rule ($dz/dt$, $\partial z/\partial u$) and implicit partials ($-F_x/F_z$)
- **Spot it:** $z = f(x, y)$ with $x(t), y(t)$ or $x(u, v), y(u, v)$, OR an equation $F(x, y, z) = 0$ asking for $\partial z/\partial x$ or $\partial z/\partial y$.
- **3-Minute Steps:**
  1. For explicit intermediate variables: draw the two-level tree, find the intermediate values $(x_0, y_0)$ at the given $(t_0)$ or $(u_0, v_0)$, then sum $\sum \frac{\partial z}{\partial x_i}\frac{\partial x_i}{\partial t}$.
  2. For implicit $F(x, y, z) = 0$: move all terms to one side ($F = \text{LHS} - \text{RHS} = 0$) and evaluate $\frac{\partial z}{\partial x} = -\frac{F_x}{F_z}$ and $\frac{\partial z}{\partial y} = -\frac{F_y}{F_z}$.
- **Traps & conventions:** forgetting the minus sign in $-F_x/F_z$; leaving terms on the RHS instead of forming $F = 0$ (which flips the sign if both sides depend on $x$ or $z$); mixing up $f_{xy}$ (x first) vs $\frac{\partial^2 f}{\partial y \partial x}$ (x first).
- **Sanity check:** on $F(x,y,z) = 0$, verify that moving a tiny step $(dx, 0, dz)$ keeps $F_x\,dx + F_z\,dz = 0$.

### Pattern 4: Gradient, directional derivative, tangent plane, and normal line
- **Spot it:** "gradient $\nabla f$", "directional derivative in the direction of...", "maximum rate of increase", "tangent plane", or "normal line" at $P_0$.
- **3-Minute Steps:**
  1. Compute $\nabla f(P_0)$ (or $\nabla F(P_0)$ for $F(x,y,z)=c$).
  2. Normalize any direction vector $\mathbf{v} \to \mathbf{u} = \mathbf{v}/\|\mathbf{v}\|$, then compute $D_{\mathbf{u}} f = \nabla f(P_0) \cdot \mathbf{u}$. Max increase $= +\|\nabla f(P_0)\|$.
  3. For tangent plane to $F = c$: dot $\nabla F(P_0)$ with $\langle x - x_0, y - y_0, z - z_0 \rangle = 0$; use $\nabla F(P_0)$ as the direction ratios of the normal line.
- **Traps & conventions:** forgetting to divide $\mathbf{v}$ by $\|\mathbf{v}\|$; using $\langle f_x, f_y, +1 \rangle$ instead of $\langle f_x, f_y, -1 \rangle$ as the normal to $z = f(x, y)$ (rewrite as $f(x, y) - z = 0$ so the $-1$ is automatic).
- **Sanity check:** $|D_{\mathbf{u}} f| \le \|\nabla f(P_0)\|$ must always hold; plug $P_0$ back into the tangent plane equation to verify it gives $0 = 0$.

### Pattern 5: Two-variable local extrema and saddle points
- **Spot it:** "find and classify critical points", "relative maximum/minimum or saddle point" of $f(x, y)$.
- **3-Minute Steps:**
  1. Solve $f_x = 0$ and $f_y = 0$ simultaneously (factor rather than dividing by variables).
  2. Compute $f_{xx}, f_{yy}, f_{xy}$ and evaluate $D = f_{xx} f_{yy} - f_{xy}^2$ at each critical point.
  3. Classify: $D < 0 \to$ saddle; $D > 0, f_{xx} > 0 \to$ local min; $D > 0, f_{xx} < 0 \to$ local max.
- **Traps & conventions:** dropping $(0, 0)$ by dividing an equation by $x$ or $y$; forgetting to subtract $f_{xy}^2$ in $D$; concluding $D = 0$ means "no extremum" (it is inconclusive).
- **Sanity check:** if $f_{xx}$ and $f_{yy}$ have opposite signs, $D < 0$ is guaranteed (saddle point).

---

## Appendix A. Formula sheet

**First- and second-order partial derivatives** *(Capote & Mandawe p. 178)*:
- First partials of $z = f(x, y)$: $f_x = \dfrac{\partial z}{\partial x}$ ($y$ constant); $f_y = \dfrac{\partial z}{\partial y}$ ($x$ constant).
- Second partials: $f_{xx} = \dfrac{\partial^2 f}{\partial x^2}$, $f_{yy} = \dfrac{\partial^2 f}{\partial y^2}$, $f_{xy} = \dfrac{\partial}{\partial y}\!\left(\dfrac{\partial f}{\partial x}\right) = \dfrac{\partial^2 f}{\partial y\,\partial x}$, $f_{yx} = \dfrac{\partial}{\partial x}\!\left(\dfrac{\partial f}{\partial y}\right) = \dfrac{\partial^2 f}{\partial x\,\partial y}$.
- Clairaut's Theorem (when $f_{xy}, f_{yx}$ continuous): $f_{xy} = f_{yx}$.
- 2D Laplace's equation (harmonic function): $u_{xx} + u_{yy} = 0$.

**Total differential, linearization, and error propagation**:
- Total differential: $dz = f_x\,dx + f_y\,dy$; $dw = f_x\,dx + f_y\,dy + f_z\,dz$.
- Linearization at $(a, b)$: $L(x, y) = f(a, b) + f_x(a, b)(x - a) + f_y(a, b)(y - b)$.
- Maximum absolute error bound: $|dQ|_{\max} = \displaystyle\sum_{i=1}^n \left|\frac{\partial Q}{\partial x_i}\right| |\Delta x_i|$.
- Power-law percentage error ($Q = C\prod x_i^{p_i}$): $\left|\dfrac{dQ}{Q}\right|_{\max} = \displaystyle\sum_{i=1}^n |p_i|\left|\frac{\Delta x_i}{x_i}\right| \times 100\%$.

**Multivariable chain rule and implicit differentiation**:
- Single parameter $t$: $\dfrac{dz}{dt} = \dfrac{\partial z}{\partial x}\dfrac{dx}{dt} + \dfrac{\partial z}{\partial y}\dfrac{dy}{dt}$.
- Multi-parameter $(u, v)$: $\dfrac{\partial z}{\partial u} = \dfrac{\partial z}{\partial x}\dfrac{\partial x}{\partial u} + \dfrac{\partial z}{\partial y}\dfrac{\partial y}{\partial u}$, $\dfrac{\partial z}{\partial v} = \dfrac{\partial z}{\partial x}\dfrac{\partial x}{\partial v} + \dfrac{\partial z}{\partial y}\dfrac{\partial y}{\partial v}$.
- Polar transform ($x = r\cos\theta, y = r\sin\theta$): $z_r = z_x\cos\theta + z_y\sin\theta$, $z_\theta = -r\sin\theta\,z_x + r\cos\theta\,z_y$.
- Implicit 2D ($F(x, y) = 0$): $\dfrac{dy}{dx} = -\dfrac{F_x}{F_y}$ ($F_y \neq 0$).
- Implicit 3D ($F(x, y, z) = 0$): $\dfrac{\partial z}{\partial x} = -\dfrac{F_x}{F_z}$, $\dfrac{\partial z}{\partial y} = -\dfrac{F_y}{F_z}$ ($F_z \neq 0$).
- Euler's cyclic relation: $\left(\dfrac{\partial x}{\partial y}\right)_z \left(\dfrac{\partial y}{\partial z}\right)_x \left(\dfrac{\partial z}{\partial x}\right)_y = -1$.

**Gradient, directional derivative, tangent planes, and normal lines**:
- Gradient: $\nabla f(x, y) = \langle f_x, f_y \rangle$; $\nabla F(x, y, z) = \langle F_x, F_y, F_z \rangle$.
- Unit direction vector: $\mathbf{u} = \dfrac{\mathbf{v}}{\|\mathbf{v}\|}$ ($\|\mathbf{u}\| = 1$).
- Directional derivative: $D_{\mathbf{u}} f = \nabla f \cdot \mathbf{u} = \|\nabla f\|\cos\theta$.
- Max/min rates: $+\|\nabla f\|$ along $+\nabla f/\|\nabla f\|$; $-\|\nabla f\|$ along $-\nabla f/\|\nabla f\|$; $0$ tangent to level set.
- Tangent plane to $z = f(x, y)$ at $(x_0, y_0, z_0)$: $z - z_0 = f_x(x_0, y_0)(x - x_0) + f_y(x_0, y_0)(y - y_0)$.
- Tangent plane to $F(x, y, z) = c$ at $P_0$: $F_x(P_0)(x - x_0) + F_y(P_0)(y - y_0) + F_z(P_0)(z - z_0) = 0$.
- Normal line to $F(x, y, z) = c$ at $P_0$: $\dfrac{x - x_0}{F_x(P_0)} = \dfrac{y - y_0}{F_y(P_0)} = \dfrac{z - z_0}{F_z(P_0)}$.

**Two-variable extrema (Second Partials Test)**:
- Critical points: $f_x(a, b) = 0$ and $f_y(a, b) = 0$ (or partials DNE).
- Discriminant: $D(a, b) = f_{xx}(a, b)\,f_{yy}(a, b) - [f_{xy}(a, b)]^2$.
- Classification ($D \neq 0$): $D > 0, f_{xx} > 0 \to$ local min; $D > 0, f_{xx} < 0 \to$ local max; $D < 0 \to$ saddle point; $D = 0 \to$ inconclusive.

---

## Appendix B. Board traps

1. **Treating a standalone non-target term as a coefficient (or vice versa).** In $f(x, y) = xy^2 - 5y + 6$ (DAY 10 Take-Home #79), $\partial f/\partial x = y^2$ because $-5y$ has no $x$; in $P = xy^2 - 5x + 6$ (DAY 10 Take-Home #84, Lecture #8), $\partial P/\partial x = y^2 - 5$ because $-5x$ differentiates to $-5$.
2. **Mixing up variable names when reading Capote & Mandawe's formula page.** Capote & Mandawe (pp. 178–179) state $z = x^2 + y^3$ and write $\partial f/\partial x = 2x$ alongside $\partial z/\partial y = 3y^2$; keep the dependent symbol consistent ($z$ or $f$).
3. **Confusing mixed-partial order.** $f_{xy}$ means $\frac{\partial}{\partial y}\!\left(\frac{\partial f}{\partial x}\right) = \frac{\partial^2 f}{\partial y\,\partial x}$ ($x$ first, then $y$); subscript order runs left-to-right while Leibniz denominator order runs right-to-left.
4. **Testing two limit paths and concluding a 2D limit exists.** Matching values along $y = 0$ and $y = x$ do not prove a multivariable limit exists; only differing values along two paths settle the limit as DNE.
5. **Letting negative partials cancel tolerances in $|dQ|_{\max}$.** Always take absolute values of every term in $|dQ|_{\max} = \sum |Q_{x_i}||\Delta x_i|$ so uncertainties add in the worst case.
6. **Using ordinary $d$ instead of $\partial$, or forgetting intermediate evaluations, in the multivariable chain rule.** Evaluate $(x_0, y_0)$ at $t_0$ or $(u_0, v_0)$ before substituting into $f_x$ and $f_y$.
7. **Forgetting the minus sign or failing to collect all terms into $F = 0$ before using $-F_x/F_z$.** Always set $F = \text{LHS} - \text{RHS} = 0$ before computing $F_x, F_y, F_z$.
8. **Assuming $\left(\frac{\partial x}{\partial y}\right)\left(\frac{\partial y}{\partial z}\right)\left(\frac{\partial z}{\partial x}\right) = +1$.** By Euler's cyclic relation, the product of the three cyclic partial derivatives equals **$-1$**.
9. **Computing $D_{\mathbf{u}} f = \nabla f \cdot \mathbf{v}$ without normalizing $\mathbf{v}$.** Always divide $\mathbf{v}$ by $\|\mathbf{v}\|$ first; any answer larger in magnitude than $\|\nabla f\|$ proves $\mathbf{v}$ was not normalized.
10. **Using $\langle f_x, f_y, +1 \rangle$ as the normal vector to $z = f(x, y)$.** Rewriting $z = f(x, y)$ as $F(x, y, z) = f(x, y) - z = 0$ makes the $z$-component $-1$, so the normal vector is $\mathbf{n} = \langle f_x, f_y, -1 \rangle$.
11. **Dividing by $x$ or $y$ when solving $f_x = 0, f_y = 0$.** Dividing drops valid critical points on the coordinate axes (such as $(0, 0)$ in $x^3 - 3xy + y^3$); factor instead.
12. **Forgetting $-f_{xy}^2$ in $D = f_{xx} f_{yy} - f_{xy}^2$, or treating $D = 0$ as "no extremum."** $D = 0$ is inconclusive (e.g., $x^4 + y^4$ has a minimum at $(0, 0)$ with $D = 0$), and large $f_{xy}^2$ can turn $f_{xx} > 0, f_{yy} > 0$ into a saddle point.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book pp. 178–179 (PDF pp. 100–101: Section XVII, Partial Differentiation) | Sections 1.2; Example 1; Appendix A, B |
| Capote & Mandawe, Ch. 7 | book pp. 164–177, 180–184 (PDF pp. 93–100, 101–103) | not used here (rules/geom/extrema/rates/differentials in Packs 2–5; series in Calculus 2) |

| Source | Problems | Used in |
|---|---|---|
| DAY 10 Differential Calculus 1, Lecture Problems | problems 7–9 | Section 1.2; Example 1; Appendix B |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 1–6, 10–28 | not used here (rules/limits/slopes/extrema/Newton in Packs 1–5) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 60, 79, 84 | Section 1.2; Example 1; Appendix B |
| DAY 10 Differential Calculus 1, Take-Home Problems | remaining problems | not used here (limits/rules/slopes/extrema/differentials in Packs 1–5) |
| DAY 11 Differential Calculus 2, Lecture Problems | problem 27 (error-propagation context) | Section 2.3 (cross-linked to Pack 5) |
| DAY 11 Differential Calculus 2, Lecture & Take-Home Problems | remaining problems | not used here (tangents/curvature/rates/optimization/differentials in Packs 3–5) |
| Standard multivariable calculus theory | limits in $\mathbb{R}^2$, Clairaut's Theorem, total differentials, chain rule, gradient, directional derivatives, tangent planes, Second Partials Test | Sections 1.1, 1.3–1.4, 2.1–2.3, 3.1–3.3, 4.1–4.3, 5.1–5.2; Examples 2–11 |

[^capote-fz]: Capote & Mandawe (pp. 178–179, Section XVII) state `Given : z = x^2 + y^3` and then write `then; \partial f / \partial x = 2x and \partial z / \partial y = 3y^2`, mixing the function symbol $f$ and dependent variable $z$ in the same example. Both refer to the same function $z = f(x, y) = x^2 + y^3$. *(Capote & Mandawe pp. 178–179)*
