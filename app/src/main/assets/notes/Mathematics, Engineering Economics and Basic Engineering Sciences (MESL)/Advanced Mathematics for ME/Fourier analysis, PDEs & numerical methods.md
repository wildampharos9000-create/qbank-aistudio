---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Advanced Mathematics for ME
semester: 2nd Year - 2nd Semester
topic: "Fourier analysis, PDEs & numerical methods"
subtopic:
  - "Fourier series & transforms"
  - "Wave, heat & Laplace PDEs"
  - "Numerical root-finding, interpolation & finite differences"
concepts:
  - trigonometric orthogonality and Euler-Fourier coefficients for period 2L
  - Dirichlet convergence conditions and the Gibbs phenomenon
  - even and odd symmetry and half-range sine and cosine expansions
  - complex exponential Fourier series, amplitude spectra, and Parseval's identity
  - forced mechanical oscillations under general periodic forcing
  - continuous Fourier transform, properties, convolution, and Plancherel theorem
  - discrete Fourier transform (DFT), fast Fourier transform (FFT), and Nyquist frequency
  - unilateral Z-transform, region of convergence (ROC), and unit-circle pole stability
  - classification of second-order linear PDEs (elliptic, parabolic, hyperbolic)
  - first-order PDEs and the method of characteristics
  - separation of variables for 1D heat, 1D wave, and 2D Laplace equations
  - D'Alembert traveling-wave solution and polar Laplace harmonic expansion
  - floating-point error, condition number, Bisection, Newton-Raphson, and Secant methods
  - Gaussian elimination, LU/Thomas tridiagonal solvers, Gauss-Seidel, and the Power Method
  - Lagrange and Newton divided-difference interpolation, cubic splines, and least squares
  - finite-difference derivatives, Richardson extrapolation, Trapezoidal, Simpson's, Romberg, and Gauss-Legendre quadrature
  - finite-difference PDE stencils (5-point Laplace, FTCS, Crank-Nicolson) and CFL/Fourier stability
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Ch. 9 (book pp. 565-658, PDF pp. 582-675) and Ch. 10 (book pp. 659-680, PDF pp. 676-697)"
  - "Holman, Heat Transfer (10th ed., 2009), Sec. 3-2, 3-5, 3-7 (book pp. 77-102, PDF pp. 102-127) and Sec. 4-6 (book pp. 168-173, PDF pp. 193-198)"
  - "Standard collegiate engineering mathematics and numerical analysis references (Kreyszig, Advanced Engineering Mathematics; Chapra & Canale, Numerical Methods for Engineers) for Fourier transforms, DFT/FFT, Z-transforms, root-finding, interpolation, and quadrature"
status: unread
board-subject: MESL
tags:
  - advanced-mathematics
  - fourier-series
  - fourier-transform
  - z-transform
  - partial-differential-equations
  - numerical-methods
  - finite-differences
  - reading-pack
needs:
  - "[[Higher-Order Linear ODEs]]"
  - "[[Advanced math- matrices, vectors & complex numbers]]"
---

# Fourier analysis, PDEs & numerical methods

> [!abstract] Overview
> - **Section 1 (Fourier series and orthogonal expansions):** trigonometric orthogonality on $[-L, L]$, Euler-Fourier coefficients, Dirichlet convergence and Gibbs overshoot, even/odd half-range expansions, complex exponential series, Parseval's identity, and periodic forced vibrations (Worked Examples 1 and 2).
> - **Section 2 (Fourier transforms, DFT/FFT, and Z-transforms):** continuous Fourier integrals and transforms, normalization conventions, core transform properties, DFT and Cooley-Tukey FFT complexity, unilateral Z-transforms, Regions of Convergence, and unit-circle stability for difference equations (Worked Examples 3 and 4).
> - **Section 3 (PDE classification, characteristics, and separation of variables):** discriminant classification of second-order linear PDEs into elliptic, parabolic, and hyperbolic regimes, first-order transport equations via the method of characteristics, and Dirichlet, Neumann, and Robin boundary conditions (Worked Example 5).
> - **Section 4 (The heat, wave, and Laplace equations):** separation-of-variables series solutions for 1D heat conduction, 1D vibrating strings with D'Alembert's formula, and 2D steady-state Laplace problems in rectangular and polar disk domains (Worked Examples 6, 7, and 8).
> - **Section 5 (Numerical error, root-finding, and linear algebra):** round-off versus truncation error, matrix conditioning, Bisection, False Position, Fixed-Point, Newton-Raphson, and Secant root solvers, plus LU/Thomas direct methods, Gauss-Seidel/SOR iteration, and the Power Method (Worked Examples 9 and 10).
> - **Section 6 (Interpolation, regression, numerical differentiation, and quadrature):** Lagrange and Newton divided differences, cubic splines, linear least squares, finite-difference derivatives with Richardson extrapolation, Trapezoidal, Simpson's 1/3 and 3/8, Romberg, and Gauss-Legendre quadrature (Worked Examples 11 and 12).
> - **Section 7 (Finite-difference methods for PDEs):** 5-point Laplace stencils with Liebmann iteration, explicit FTCS heat marching and the $r \le 1/2$ stability bound, implicit Backward Euler and Crank-Nicolson schemes, and the hyperbolic CFL condition (Worked Examples 13 and 14).
> - **Practice and reference tools:** 7 folded self-checks (Section 8), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index).

**Sources.** Fourier series, separation of variables, heat/wave/Laplace PDEs, and first-order characteristics follow Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Chapters 9 and 10 (cited as *(Kohler & Johnson Sec. 9.5, p. 608)* using book page numbers; PDF page = book page + 17). Finite-difference steady-state and transient conduction stencils follow Jack P. Holman, *Heat Transfer* (10th ed., McGraw-Hill, 2009), Chapters 3 and 4 (cited as *(Holman Sec. 3-5, p. 88)*). Continuous/discrete Fourier transforms, Z-transforms, and general numerical methods follow standard collegiate engineering mathematics conventions (Erwin Kreyszig, *Advanced Engineering Mathematics*; Steven C. Chapra and Raymond P. Canale, *Numerical Methods for Engineers*), with convention differences explicitly flagged.

**How to read this pack.** Sections 1 and 2 build frequency-domain decompositions for periodic, non-periodic, and discrete signals. Sections 3 and 4 apply those orthogonal series to solve the three canonical PDEs of mechanical engineering. Sections 5, 6, and 7 shift to numerical algorithms for equations that lack closed-form solutions. Work through the 14 worked examples with a calculator; Sections 4 and 7 directly reuse the orthogonal coefficients from Section 1 and the iterative matrix solvers from Section 5.

**Assumed background.** Constant-coefficient second-order ODEs, characteristic roots, and superposition from [[Higher-Order Linear ODEs]]; matrix operations, eigenvalues, vector differential operators ($\nabla^2 u$), Euler's identity $e^{i\theta} = \cos\theta + i\sin\theta$, hyperbolic functions ($\sinh, \cosh$), and residues from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]]; basic Newton-Raphson tangent steps from [[Differentials, Newton-Raphson and Indeterminate Forms]]; and ODE time-marching concepts from [[Numerical Methods for ODEs]].

## 1. Fourier series and orthogonal expansions

### 1.1 Periodicity and orthogonality of trigonometric functions

In [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]], any vector in $\mathbb{R}^3$ was decomposed along mutually perpendicular unit vectors $\mathbf{i}, \mathbf{j}, \mathbf{k}$ by taking dot products. **Fourier analysis** extends that exact geometric idea to functions. Instead of summing component products, we define the **inner product** of two functions $f$ and $g$ on $[-L, L]$ as the definite integral $\langle f, g \rangle = \int_{-L}^{L} f(x)g(x)\,dx$. Two functions are **orthogonal** on $[-L, L]$ when this integral equals zero *(Kohler & Johnson Sec. 9.4, p. 590; Sec. 9.5, p. 600)*.

> [!info] Periodic function and fundamental period
> A function $f(x)$ is **periodic** with period $T > 0$ if $f(x + T) = f(x)$ for every $x$ in its domain.
>
> The smallest positive $T$ satisfying this relation is the **fundamental period**. Any integer multiple $kT$ is also a period, and integrating a periodic function over any interval of length $T$ yields the same value regardless of where the interval starts.
>
> Formula: $\int_{a}^{a+T} f(x)\,dx = \int_{-T/2}^{T/2} f(x)\,dx$
>
> Units: $T$ carries the unit of the independent variable (m for space, s for time).
>
> Example: $\cos(\omega_0 t)$ has fundamental period $T = 2\pi / \omega_0$ and fundamental angular frequency $\omega_0 = 2\pi / T$.
>
> *(Kohler & Johnson Sec. 9.5, p. 600)*

The trigonometric set $\{1, \cos(n\pi x/L), \sin(n\pi x/L)\}_{n=1}^{\infty}$ is mutually orthogonal on $[-L, L]$. For positive integers $m$ and $n$:

$$\int_{-L}^{L} \cos\!\left(\frac{m\pi x}{L}\right)\cos\!\left(\frac{n\pi x}{L}\right)dx = \begin{cases} 0, & m \ne n \\ L, & m = n \end{cases}$$

$$\int_{-L}^{L} \sin\!\left(\frac{m\pi x}{L}\right)\sin\!\left(\frac{n\pi x}{L}\right)dx = \begin{cases} 0, & m \ne n \\ L, & m = n \end{cases}$$

$$\int_{-L}^{L} \cos\!\left(\frac{m\pi x}{L}\right)\sin\!\left(\frac{n\pi x}{L}\right)dx = 0 \quad \text{for all } m, n \ge 0$$

Each integral follows from the product-to-sum identities (such as $\cos A \cos B = \frac{1}{2}[\cos(A-B) + \cos(A+B)]$) integrated over complete cycles *(Kohler & Johnson Sec. 9.5, p. 601)*. Because every cross-term integrates to zero, projecting a periodic function $f(x)$ onto any single basis harmonic isolates that harmonic's coefficient without solving a coupled system of equations.

> [!tip] Quick fact
> On the half-interval $[0, L]$, the sine family $\{\sin(n\pi x/L)\}$ and the cosine family $\{1, \cos(n\pi x/L)\}$ are each internally orthogonal with norm squared $\int_0^L \sin^2(n\pi x/L)\,dx = \int_0^L \cos^2(n\pi x/L)\,dx = L/2$ for $n \ge 1$, while $\int_0^L 1^2\,dx = L$.

### 1.2 Euler-Fourier formulas, Dirichlet convergence, and the Gibbs phenomenon

Suppose $f(x)$ is periodic with period $T = 2L$. Expanding $f(x)$ in the orthogonal trigonometric basis gives the **Fourier series**:

$$f(x) \sim \frac{a_0}{2} + \sum_{n=1}^{\infty} \left[ a_n \cos\!\left(\frac{n\pi x}{L}\right) + b_n \sin\!\left(\frac{n\pi x}{L}\right) \right]$$

Multiplying both sides by $1$, $\cos(k\pi x/L)$, or $\sin(k\pi x/L)$ and integrating over $[-L, L]$ reduces the infinite sum to a single term and gives the **Euler-Fourier formulas** *(Kohler & Johnson Sec. 9.5, p. 602)*:

$$a_0 = \frac{1}{L}\int_{-L}^{L} f(x)\,dx, \qquad a_n = \frac{1}{L}\int_{-L}^{L} f(x)\cos\!\left(\frac{n\pi x}{L}\right)dx, \qquad b_n = \frac{1}{L}\int_{-L}^{L} f(x)\sin\!\left(\frac{n\pi x}{L}\right)dx$$

Notice why the constant term is written $a_0/2$: it allows the single formula for $a_n$ to hold at $n = 0$ as well, because $\int_{-L}^{L} 1\,dx = 2L$ rather than $L$. The quantity $a_0/2 = \frac{1}{2L}\int_{-L}^{L} f(x)\,dx$ is the **DC component** (mean value) of $f(x)$ over one full period. Setting $L = \pi$ gives the classical $2\pi$-periodic formulas with $1/\pi$ in front of each integral.

> [!info] Dirichlet convergence conditions
> If $f(x)$ is periodic with period $2L$ and on $[-L, L]$ is **piecewise smooth** (both $f$ and $f'$ are piecewise continuous, with at most finitely many jump discontinuities and finite extrema), then its Fourier series converges at every point $x$:
>
> 1. At every point where $f$ is continuous, the series converges to $f(x)$.
> 2. At every jump discontinuity $x_0$, the series converges to the **midpoint average** of the left-hand and right-hand limits.
>
> Formula: $S(x_0) = \frac{1}{2}\left[f(x_0^-) + f(x_0^+)\right]$
>
> *(Kohler & Johnson Sec. 9.5, Theorem 9.1, p. 609)*

Near a jump discontinuity of height $\Delta f = f(x_0^+) - f(x_0^-)$, partial sums $S_N(x)$ do not converge uniformly. Instead, they exhibit the **Gibbs phenomenon**: an oscillatory overshoot and undershoot on each side of the jump whose peak amplitude approaches approximately **8.95% (often rounded to 9%) of the total jump height $\Delta f$** as $N \to \infty$ *(Kohler & Johnson Sec. 9.5, p. 616)*. Increasing the number of harmonics $N$ squeezes the overshoot closer to the discontinuity, but the overshoot height itself never disappears.

![[advmath-fouriernum-01-gibbs-convergence.webp|480]]
*Square-wave Fourier partial sums showing midpoint convergence at $x = 0$ and the ~9% Gibbs overshoot (left), paired with the two-sided discrete amplitude spectrum $|c_n|$ (right). Computed from Python verification of a period-2 square wave.*

> [!tip] Quick fact
> Smoothness controls decay rate: a function with jump discontinuities has Fourier coefficients decaying like $O(1/n)$; a continuous function with corners (like a triangle wave) decays like $O(1/n^2)$; a $C^1$ function with jumps in $f''$ decays like $O(1/n^3)$.

### 1.3 Even/odd symmetry and half-range expansions

Symmetry cuts integration work in half *(Kohler & Johnson Sec. 9.5, p. 605)*:

- **Even function** ($f(-x) = f(x)$): the product $f(x)\sin(n\pi x/L)$ is odd, so **$b_n = 0$ for all $n$**. The Fourier series is a pure cosine series with $a_n = \frac{2}{L}\int_0^L f(x)\cos(n\pi x/L)\,dx$ for $n \ge 0$.
- **Odd function** ($f(-x) = -f(x)$): the product $f(x)\cos(n\pi x/L)$ is odd, so **$a_n = 0$ for all $n \ge 0$**. The Fourier series is a pure sine series with $b_n = \frac{2}{L}\int_0^L f(x)\sin(n\pi x/L)\,dx$ for $n \ge 1$.

When a physical problem (such as a finite metal bar or vibrating string on $0 \le x \le L$) defines $f(x)$ only on $[0, L]$, we can extend $f(x)$ artificially to $[-L, 0)$ in two ways:

1. **Half-range cosine expansion** (even periodic extension): set $b_n = 0$ and compute $a_n = \frac{2}{L}\int_0^L f(x)\cos(n\pi x/L)\,dx$. This satisfies zero-slope (insulated) boundary conditions $u_x(0) = u_x(L) = 0$.
2. **Half-range sine expansion** (odd periodic extension): set $a_n = 0$ and compute $b_n = \frac{2}{L}\int_0^L f(x)\sin(n\pi x/L)\,dx$. This satisfies zero-value (fixed) boundary conditions $u(0) = u(L) = 0$.

> [!example] Worked Example 1. Full Fourier series, Dirichlet convergence, and Parseval check *(Kohler & Johnson Sec. 9.5, Example 3, p. 608)*
> Find the Fourier series of the period-2 function defined on $[-1, 1)$ by
> $$f(x) = \begin{cases} 1, & -1 < x < 0 \\ x, & 0 \le x < 1 \end{cases}$$
> Determine the value to which the series converges at $x = 0$ and $x = 1$, and verify Parseval's identity numerically.
>
> **Basis.** Period $2L = 2$ gives $L = 1$. The function is neither even nor odd, so both $a_n$ and $b_n$ must be computed.
>
> **Step 1: Compute $a_0$.**
> $$a_0 = \frac{1}{1}\int_{-1}^{1} f(x)\,dx = \int_{-1}^{0} 1\,dx + \int_{0}^{1} x\,dx = 1 + \frac{1}{2} = \frac{3}{2}$$
> Thus the mean value is $a_0 / 2 = 3/4 = 0.75$.
>
> **Step 2: Compute $a_n$ for $n \ge 1$.**
> $$a_n = \int_{-1}^{0} \cos(n\pi x)\,dx + \int_{0}^{1} x\cos(n\pi x)\,dx$$
> The first integral is $\left[\frac{\sin(n\pi x)}{n\pi}\right]_{-1}^{0} = 0$. Integrating the second by parts ($u = x$, $dv = \cos(n\pi x)\,dx$):
> $$a_n = \left[\frac{x\sin(n\pi x)}{n\pi} + \frac{\cos(n\pi x)}{n^2\pi^2}\right]_{0}^{1} = \frac{\cos(n\pi) - 1}{n^2\pi^2} = \frac{(-1)^n - 1}{n^2\pi^2}$$
> For odd $n$, $a_n = -2 / (n^2\pi^2)$; for even $n$, $a_n = 0$. Specifically, $a_1 = -2/\pi^2 \approx -0.20264$, $a_2 = 0$, $a_3 = -2/(9\pi^2) \approx -0.02252$.
>
> **Step 3: Compute $b_n$ for $n \ge 1$.**
> $$b_n = \int_{-1}^{0} \sin(n\pi x)\,dx + \int_{0}^{1} x\sin(n\pi x)\,dx$$
> $$b_n = \left[-\frac{\cos(n\pi x)}{n\pi}\right]_{-1}^{0} + \left[-\frac{x\cos(n\pi x)}{n\pi} + \frac{\sin(n\pi x)}{n^2\pi^2}\right]_{0}^{1} = \frac{-1 + (-1)^n}{n\pi} - \frac{(-1)^n}{n\pi} = -\frac{1}{n\pi}$$
> Specifically, $b_1 = -1/\pi \approx -0.31831$, $b_2 = -1/(2\pi) \approx -0.15915$, $b_3 = -1/(3\pi) \approx -0.10610$.
>
> **Step 4: Assemble series and check Dirichlet convergence.**
> $$f(x) \sim \frac{3}{4} + \sum_{n=1}^{\infty} \left[ \frac{(-1)^n - 1}{n^2\pi^2}\cos(n\pi x) - \frac{1}{n\pi}\sin(n\pi x) \right]$$
> At $x = 0$, $f(0^-) = 1$ and $f(0^+) = 0$, so the series converges to $\frac{1}{2}(1 + 0) = 0.5$. At $x = 1$, $f(1^-) = 1$ and by periodicity $f(1^+) = f(-1^+) = 1$, so $f$ is continuous at $x = 1$ and the series converges to $1$.
>
> **Step 5: Parseval's identity check.**
> $$\frac{1}{L}\int_{-L}^{L} [f(x)]^2\,dx = \int_{-1}^{0} 1\,dx + \int_{0}^{1} x^2\,dx = 1 + \frac{1}{3} = \frac{4}{3} \approx 1.33333$$
> Summing $\frac{a_0^2}{2} + \sum_{n=1}^{200}(a_n^2 + b_n^2) = \frac{9}{8} + 0.20783 = 1.33283$, converging monotonically to $4/3$.
>
> > [!success] Answer
> > $f(x) \sim \frac{3}{4} - \frac{2}{\pi^2}\sum_{m=1}^{\infty} \frac{\cos((2m-1)\pi x)}{(2m-1)^2} - \frac{1}{\pi}\sum_{n=1}^{\infty} \frac{\sin(n\pi x)}{n}$; converges to $0.5$ at $x = 0$ and $1$ at $x = 1$; mean-square power satisfies $\frac{1}{L}\int_{-L}^L f^2\,dx = 4/3$.

### 1.4 Complex Fourier series, Parseval's identity, and periodic forced vibrations

Substituting Euler's identities $\cos\theta = \frac{1}{2}(e^{i\theta} + e^{-i\theta})$ and $\sin\theta = \frac{1}{2i}(e^{i\theta} - e^{-i\theta})$ from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] combines the sine and cosine sums into one **complex (exponential) Fourier series**:

$$f(x) \sim \sum_{n=-\infty}^{\infty} c_n e^{i n \pi x / L}, \qquad c_n = \frac{1}{2L}\int_{-L}^{L} f(x) e^{-i n \pi x / L}\,dx$$

For a real-valued function $f(x)$, the complex coefficients satisfy **conjugate symmetry** $c_{-n} = \overline{c_n}$, with $c_0 = a_0/2$ and $c_n = \frac{1}{2}(a_n - i b_n)$ for $n \ge 1$. Plotting $|c_n|$ versus $n$ gives the **two-sided amplitude spectrum**, and plotting $\arg(c_n)$ gives the **phase spectrum**.

**Parseval's identity (power theorem)** states that the average power of a periodic signal equals the sum of the powers of its individual harmonics:

$$\frac{1}{2L}\int_{-L}^{L} |f(x)|^2\,dx = \sum_{n=-\infty}^{\infty} |c_n|^2 = \left(\frac{a_0}{2}\right)^2 + \frac{1}{2}\sum_{n=1}^{\infty} (a_n^2 + b_n^2)$$

In mechanical vibrations, a linear damped spring-mass system $m\ddot{x} + c\dot{x} + kx = F(t)$ driven by a non-sinusoidal periodic force $F(t)$ (such as a cam profile or reciprocating engine torque pulse) is solved by **superposition** from [[Higher-Order Linear ODEs]]. Expand $F(t)$ in a Fourier series with fundamental frequency $\omega_0 = 2\pi/T$, compute the steady-state response to each harmonic $\omega_n = n\omega_0$, and sum the responses. If **any** harmonic frequency $n\omega_0$ matches the undamped natural frequency $\omega_n = \sqrt{k/m}$, that harmonic hits resonance even if the fundamental forcing frequency $\omega_0$ is well below $\omega_n$.

> [!example] Worked Example 2. Complex Fourier series and forced vibration under a square wave *(Board-format synthesis on Kohler & Johnson Sec. 3.10 & Sec. 9.5)*
> A damped spring-mass system ($m = 2\text{ kg}$, $c = 4\text{ N}\cdot\text{s/m}$, $k = 50\text{ N/m}$) is driven by an odd square-wave force of period $T = 2\text{ s}$ with $F(t) = +10\text{ N}$ on $(0, 1)$ and $F(t) = -10\text{ N}$ on $(-1, 0)$. Find (a) the complex coefficients $c_n$ and real coefficients $b_n$, and (b) the steady-state displacement amplitudes $X_1$, $X_3$, and $X_5$ of the first three nonzero harmonics.
>
> **Basis.** $T = 2\text{ s}$ gives $L = T/2 = 1\text{ s}$ and fundamental angular frequency $\omega_0 = 2\pi / T = \pi\text{ rad/s}$. System natural frequency $\omega_{\text{nat}} = \sqrt{k/m} = \sqrt{50/2} = 5\text{ rad/s}$ and damping ratio $\zeta = c/(2\sqrt{km}) = 4/(2\sqrt{100}) = 0.20$.
>
> **Step 1: Fourier coefficients of the square wave.**
> Because $F(t)$ is odd, $a_n = 0$ for all $n \ge 0$, and
> $$b_n = \frac{2}{1}\int_{0}^{1} 10\sin(n\pi t)\,dt = \frac{20}{n\pi}[1 - (-1)^n] = \begin{cases} \dfrac{40}{n\pi}\text{ N}, & n \text{ odd} \\ 0, & n \text{ even} \end{cases}$$
> For odd $n \ge 1$, $c_n = \frac{1}{2}(a_n - i b_n) = -i\frac{20}{n\pi}\text{ N}$, so $|c_n| = \frac{20}{|n|\pi}\text{ N}$ ($|c_{\pm 1}| = 6.366\text{ N}$, $|c_{\pm 3}| = 2.122\text{ N}$, $|c_{\pm 5}| = 1.273\text{ N}$).
>
> **Step 2: Steady-state response amplitude for each harmonic.**
> For a harmonic force $b_n \sin(n\omega_0 t)$, the steady-state displacement amplitude is $X_n = \dfrac{b_n}{\sqrt{(k - m(n\omega_0)^2)^2 + (c\,n\omega_0)^2}}$ and phase lag is $\phi_n = \operatorname{atan2}(c\,n\omega_0,\, k - m(n\omega_0)^2)$.
>
> - **$n = 1$ ($\omega_1 = \pi = 3.1416\text{ rad/s}$, $b_1 = 12.7324\text{ N}$):**
> $$X_1 = \frac{12.7324}{\sqrt{(50 - 2\pi^2)^2 + (4\pi)^2}} = \frac{12.7324}{\sqrt{(30.2608)^2 + (12.5664)^2}} = \frac{12.7324}{32.7663} = 0.3886\text{ m}$$
> Phase lag $\phi_1 = \arctan(12.5664 / 30.2608) = 22.55^\circ$.
>
> - **$n = 3$ ($\omega_3 = 3\pi = 9.4248\text{ rad/s}$, $b_3 = 4.2441\text{ N}$):**
> $$X_3 = \frac{4.2441}{\sqrt{(50 - 18\pi^2)^2 + (12\pi)^2}} = \frac{4.2441}{\sqrt{(-127.6528)^2 + (37.6991)^2}} = \frac{4.2441}{133.1032} = 0.0319\text{ m}$$
> Phase lag $\phi_3 = 163.55^\circ$.
>
> - **$n = 5$ ($\omega_5 = 5\pi = 15.7080\text{ rad/s}$, $b_5 = 2.5465\text{ N}$):**
> $$X_5 = \frac{2.5465}{\sqrt{(50 - 50\pi^2)^2 + (20\pi)^2}} = \frac{2.5465}{447.9074} = 0.00569\text{ m}$$
> Phase lag $\phi_5 = 171.94^\circ$.
>
> > [!success] Answer
> > For odd $n$, $b_n = 40/(n\pi)\text{ N}$ and $c_n = -i\,20/(n\pi)\text{ N}$ ($c_n = 0$ for even $n$). Steady-state displacement amplitudes: $X_1 = 388.6\text{ mm}$ ($\phi_1 = 22.55^\circ$), $X_3 = 31.9\text{ mm}$ ($\phi_3 = 163.55^\circ$), and $X_5 = 5.69\text{ mm}$ ($\phi_5 = 171.94^\circ$).

## 2. Fourier transforms, DFT/FFT, and Z-transforms

### 2.1 From Fourier series to Fourier integrals and continuous Fourier transforms

A non-periodic pulse (such as a hammer impact on a beam or an isolated pressure transient) has no repeating period $T$. Letting $L \to \infty$ in the complex Fourier series causes the spacing between adjacent harmonics $\Delta\omega = \pi/L$ to shrink to a differential $d\omega$. In that limit, the discrete sum becomes the **Continuous Fourier Transform (CFT)** pair.

> [!warning] Normalization convention split across textbooks
> Engineering and physics books use three different conventions for the $2\pi$ factor in the Continuous Fourier Transform. Always check the definition in the problem statement before substituting:
>
> | Convention | Forward transform $\hat{f}(\omega)$ or $F(f)$ | Inverse transform $f(t)$ | Common sources |
> |---|---|---|---|
> | **Non-unitary angular ($\omega$)** (used here) | $\int_{-\infty}^{\infty} f(t)e^{-i\omega t}\,dt$ | $\frac{1}{2\pi}\int_{-\infty}^{\infty} \hat{f}(\omega)e^{i\omega t}\,d\omega$ | Oppenheim, signals/controls, vibration engineering |
> | **Unitary angular ($\omega$)** | $\frac{1}{\sqrt{2\pi}}\int_{-\infty}^{\infty} f(t)e^{-i\omega t}\,dt$ | $\frac{1}{\sqrt{2\pi}}\int_{-\infty}^{\infty} \hat{f}(\omega)e^{i\omega t}\,d\omega$ | Kreyszig Ch. 11, quantum mechanics |
> | **Cyclic frequency ($f$ in Hz)** | $\int_{-\infty}^{\infty} f(t)e^{-i 2\pi f t}\,dt$ | $\int_{-\infty}^{\infty} F(f)e^{i 2\pi f t}\,df$ | Bracewell, vibration analyzers / FFT instruments |

Under the non-unitary angular convention, an absolutely integrable function ($\int_{-\infty}^{\infty} |f(t)|\,dt < \infty$) has transform $\hat{f}(\omega) = \mathcal{F}\{f(t)\}$. For functions defined only on $[0, \infty)$ (semi-infinite spatial domains in PDEs), even or odd extension produces the **Fourier Cosine Transform** $\hat{f}_c(\omega) = \int_0^\infty f(x)\cos(\omega x)\,dx$ and **Fourier Sine Transform** $\hat{f}_s(\omega) = \int_0^\infty f(x)\sin(\omega x)\,dx$, each inverted with factor $2/\pi$.

| Property | Time domain | Frequency domain (non-unitary $\omega$) |
|---|---|---|
| Linearity | $\alpha f(t) + \beta g(t)$ | $\alpha \hat{f}(\omega) + \beta \hat{g}(\omega)$ |
| Time shifting | $f(t - t_0)$ | $e^{-i\omega t_0}\hat{f}(\omega)$ |
| Frequency shifting (modulation) | $e^{i\omega_0 t} f(t)$ | $\hat{f}(\omega - \omega_0)$ |
| Time scaling ($a \ne 0$) | $f(at)$ | $\frac{1}{|a|}\hat{f}(\omega/a)$ |
| Time differentiation | $f^{(n)}(t)$ | $(i\omega)^n \hat{f}(\omega)$ |
| Duality | $\hat{f}(t)$ | $2\pi f(-\omega)$ |
| Convolution | $(f * g)(t) = \int_{-\infty}^{\infty} f(\tau)g(t-\tau)\,d\tau$ | $\hat{f}(\omega)\hat{g}(\omega)$ |
| Plancherel / Parseval energy | $\int_{-\infty}^{\infty} |f(t)|^2\,dt$ | $\frac{1}{2\pi}\int_{-\infty}^{\infty} |\hat{f}(\omega)|^2\,d\omega$ |

The **time-scaling property** expresses a fundamental physical trade-off: compressing a pulse in time ($|a| > 1$) widens its frequency spectrum by the same factor, and vice versa. The **differentiation property** turns differential operators $d/dt$ into algebraic multiplication by $i\omega$, which solves linear ODEs and infinite-domain PDEs by algebra alone (parallel to [[Laplace Transforms]]).

### 2.2 Discrete Fourier Transform (DFT) and Fast Fourier Transform (FFT)

Digital accelerometers and data-acquisition systems record $N$ discrete samples $x[0], x[1], \dots, x[N-1]$ taken at uniform sampling interval $\Delta t$ (sampling frequency $f_s = 1/\Delta t$). The **Discrete Fourier Transform (DFT)** maps those $N$ time samples to $N$ frequency bins:

$$X[k] = \sum_{n=0}^{N-1} x[n]\,e^{-i 2\pi k n / N}, \qquad x[n] = \frac{1}{N}\sum_{k=0}^{N-1} X[k]\,e^{i 2\pi k n / N}, \qquad k, n = 0, 1, \dots, N-1$$

> [!tip] Quick fact
> **Nyquist-Shannon sampling theorem:** to capture a signal with highest frequency $f_{\max}$ without **aliasing** (high frequencies folding back as false low frequencies), sample at $f_s > 2 f_{\max}$. The Nyquist frequency is $f_N = f_s / 2$, and DFT frequency resolution is $\Delta f = f_s / N = 1 / T_{\text{record}}$.

Evaluating the DFT directly from its summation requires $N^2$ complex multiplications. The **Cooley-Tukey Fast Fourier Transform (FFT)** exploits the periodicity and symmetry of the twiddle factor $W_N = e^{-i 2\pi / N}$ to split an $N$-point DFT (for $N = 2^m$) recursively into even-indexed and odd-indexed halves. That split reduces the operation count from **$O(N^2)$ to $O(N \log_2 N)$**. For $N = 1024$, direct DFT needs $1.05 \times 10^6$ operations whereas FFT needs about $1.02 \times 10^4$, a speedup exceeding 100x.

![[advmath-fouriernum-02-fourier-z-domain.webp|480]]
*Left: Continuous Fourier Transform $\hat{f}(\omega) = 2a/(a^2 + \omega^2)$ illustrating time-frequency scaling ($a = 1$ vs. $a = 2$). Right: Z-plane pole-zero plot and Region of Convergence $|z| > 0.5$ containing the unit circle $|z| = 1$ for Worked Example 4.*

> [!example] Worked Example 3. Continuous Fourier Transform and 4-point DFT *(Standard collegiate engineering mathematics)*
> (a) Compute the Continuous Fourier Transform of the two-sided exponential $f(t) = e^{-a|t|}$ ($a > 0$), evaluate it at $a = 2$ for $\omega = 0$ and $\omega = 2\text{ rad/s}$, and verify the signal energy.
> (b) Compute the 4-point DFT of the sampled sequence $x = [1, 2, 0, -1]$ and verify Parseval's relation $\sum_{n=0}^{3} |x[n]|^2 = \frac{1}{4}\sum_{k=0}^{3} |X[k]|^2$.
>
> **Basis.** Non-unitary angular CFT convention $\hat{f}(\omega) = \int_{-\infty}^{\infty} f(t)e^{-i\omega t}\,dt$; 4-point DFT twiddle factor $W_4 = e^{-i 2\pi / 4} = -i$.
>
> **Step 1: Split the CFT integral at $t = 0$.**
> $$\hat{f}(\omega) = \int_{-\infty}^{0} e^{(a - i\omega)t}\,dt + \int_{0}^{\infty} e^{-(a + i\omega)t}\,dt = \frac{1}{a - i\omega} + \frac{1}{a + i\omega} = \frac{2a}{a^2 + \omega^2}$$
> For $a = 2$: $\hat{f}(0) = 4/4 = 1.000$ and $\hat{f}(2) = 4/(4 + 4) = 0.500$. Signal energy is $E = \int_{-\infty}^{\infty} e^{-2a|t|}\,dt = 2\int_0^\infty e^{-2at}\,dt = 1/a = 0.500$.
>
> **Step 2: Evaluate the 4-point DFT using $W_4^k = (-i)^k$.**
> - $k = 0$: $X[0] = 1 + 2 + 0 + (-1) = 2$
> - $k = 1$: $X[1] = 1(1) + 2(-i) + 0(-1) + (-1)(i) = 1 - 3i$, so $|X[1]| = \sqrt{1 + 9} = \sqrt{10} \approx 3.1623$
> - $k = 2$: $X[2] = 1(1) + 2(-1) + 0(1) + (-1)(-1) = 0$
> - $k = 3$: $X[3] = 1(1) + 2(i) + 0(-1) + (-1)(-i) = 1 + 3i = \overline{X[1]}$, so $|X[3]| = \sqrt{10} \approx 3.1623$
>
> **Step 3: Check discrete Parseval's identity.**
> $$\sum_{n=0}^{3} |x[n]|^2 = 1^2 + 2^2 + 0^2 + (-1)^2 = 6$$
> $$\frac{1}{4}\sum_{k=0}^{3} |X[k]|^2 = \frac{1}{4}(4 + 10 + 0 + 10) = \frac{24}{4} = 6$$
>
> > [!success] Answer
> > (a) $\hat{f}(\omega) = \dfrac{2a}{a^2 + \omega^2}$; at $a = 2$, $\hat{f}(0) = 1$, $\hat{f}(2) = 0.5$, and total energy $E = 0.5$. (b) $X = [2,\; 1 - 3i,\; 0,\; 1 + 3i]$, with discrete energy $6$ confirmed in both domains.

### 2.3 The Z-transform and discrete-time system stability

Just as the Laplace transform converts continuous-time differential equations into algebraic equations in $s$, the **unilateral Z-transform** converts discrete-time **difference equations** (used in digital controllers and sampled-data systems) into algebraic equations in the complex variable $z$:

$$X(z) = \mathcal{Z}\{x[n]\} = \sum_{n=0}^{\infty} x[n]\,z^{-n}$$

The set of complex values $z$ for which this Laurent series converges is the **Region of Convergence (ROC)**. For causal right-sided sequences ($x[n] = 0$ for $n < 0$), the ROC is the exterior of a circle $|z| > R$, where $R$ is the magnitude of the outermost pole.

| Discrete signal $x[n]$ ($n \ge 0$) | Unilateral Z-transform $X(z)$ | ROC |
|---|---|---|
| Unit impulse $\delta[n]$ | $1$ | all $z$ |
| Unit step $u[n]$ | $\dfrac{z}{z - 1}$ | $|z| > 1$ |
| Ramp $n\,u[n]$ | $\dfrac{z}{(z - 1)^2}$ | $|z| > 1$ |
| Geometric $a^n u[n]$ | $\dfrac{z}{z - a}$ | $|z| > |a|$ |
| Right shift (delay) $x[n-1]$ | $z^{-1} X(z) + x[-1]$ | same as $X(z)$ |
| Left shift (advance) $x[n+1]$ | $z X(z) - z\,x[0]$ | same as $X(z)$ |

Two theorems mirror Laplace analysis: the **Initial Value Theorem** $x[0] = \lim_{z \to \infty} X(z)$, and the **Final Value Theorem** $\lim_{n \to \infty} x[n] = \lim_{z \to 1} (1 - z^{-1})X(z)$, valid only if all poles of $(1 - z^{-1})X(z)$ lie strictly inside the unit circle $|z| < 1$.

> [!tip] Quick fact
> **Discrete stability criterion:** a causal discrete-time transfer function $H(z) = Y(z)/U(z)$ is bounded-input bounded-output (BIBO) stable if and only if **every pole of $H(z)$ lies strictly inside the unit circle** ($|z_p| < 1$), which corresponds to the left half-plane $\operatorname{Re}(s) < 0$ via $z = e^{s\Delta t}$.

> [!example] Worked Example 4. Difference equation, inverse Z-transform, and stability *(Standard collegiate discrete-time analysis)*
> A digital filter obeys $y[n] - 0.7 y[n-1] + 0.1 y[n-2] = u[n]$ with zero initial conditions $y[-1] = y[-2] = 0$, where $u[n]$ is the unit step. Find (a) the transfer function $H(z)$ and its poles (is the system stable?), (b) the closed-form step response $y[n]$ for $n \ge 0$, and (c) the steady-state value $y[\infty]$ via the Final Value Theorem.
>
> **Basis.** Unilateral Z-transform with zero initial rest conditions ($y[-1] = y[-2] = 0$), so $\mathcal{Z}\{y[n-k]\} = z^{-k}Y(z)$.
>
> **Step 1: Transform the difference equation and find poles.**
> $$(1 - 0.7 z^{-1} + 0.1 z^{-2}) Y(z) = U(z)$$
> $$H(z) = \frac{Y(z)}{U(z)} = \frac{1}{1 - 0.7 z^{-1} + 0.1 z^{-2}} = \frac{z^2}{z^2 - 0.7z + 0.1} = \frac{z^2}{(z - 0.5)(z - 0.2)}$$
> The poles are $z_1 = 0.5$ and $z_2 = 0.2$. Since $|0.5| < 1$ and $|0.2| < 1$, both poles lie inside the unit circle and the system is **BIBO stable** (ROC: $|z| > 0.5$).
>
> **Step 2: Substitute $U(z) = z/(z - 1)$ and expand $Y(z)/z$ in partial fractions.**
> $$Y(z) = \frac{z^3}{(z - 1)(z - 0.5)(z - 0.2)} \implies \frac{Y(z)}{z} = \frac{z^2}{(z - 1)(z - 0.5)(z - 0.2)} = \frac{A}{z - 1} + \frac{B}{z - 0.5} + \frac{C}{z - 0.2}$$
> Computing each residue by cover-up:
> $$A = \frac{1^2}{(1 - 0.5)(1 - 0.2)} = \frac{1}{0.4} = \frac{5}{2} = 2.500$$
> $$B = \frac{(0.5)^2}{(0.5 - 1)(0.5 - 0.2)} = \frac{0.25}{-0.15} = -\frac{5}{3} \approx -1.667$$
> $$C = \frac{(0.2)^2}{(0.2 - 1)(0.2 - 0.5)} = \frac{0.04}{0.24} = \frac{1}{6} \approx 0.167$$
>
> **Step 3: Multiply back by $z$ and invert term by term.**
> $$Y(z) = \frac{5}{2}\frac{z}{z - 1} - \frac{5}{3}\frac{z}{z - 0.5} + \frac{1}{6}\frac{z}{z - 0.2} \implies y[n] = \left[\frac{5}{2} - \frac{5}{3}(0.5)^n + \frac{1}{6}(0.2)^n\right] u[n]$$
> Verification: $y[0] = 2.5 - 1.6667 + 0.1667 = 1.000$; $y[1] = 2.5 - 0.8333 + 0.0333 = 1.700$ (matches recursion $1 + 0.7(1) = 1.7$); $y[2] = 2.090$ (matches $1 + 0.7(1.7) - 0.1(1) = 2.09$).
>
> **Step 4: Final Value Theorem.**
> $$\lim_{n \to \infty} y[n] = \lim_{z \to 1} \frac{z - 1}{z}\,Y(z) = \lim_{z \to 1} \frac{z^2}{(z - 0.5)(z - 0.2)} = \frac{1}{(0.5)(0.8)} = 2.500$$
>
> > [!success] Answer
> > (a) $H(z) = \dfrac{z^2}{(z - 0.5)(z - 0.2)}$; poles at $0.5$ and $0.2$ (both inside $|z| = 1$, BIBO stable). (b) $y[n] = \left[\frac{5}{2} - \frac{5}{3}(0.5)^n + \frac{1}{6}(0.2)^n\right]u[n]$. (c) Steady-state value $y[\infty] = 2.5$.

## 3. PDE classification, characteristics, and separation of variables

### 3.1 Classification of second-order linear PDEs

A general second-order linear partial differential equation in two independent variables $(x, y)$ has the form:

$$A(x,y)u_{xx} + B(x,y)u_{xy} + C(x,y)u_{yy} + D u_x + E u_y + F u = G(x,y)$$

Only the principal part ($A, B, C$) governs how disturbances propagate through the domain. Exactly like the conic-section discriminant in analytic geometry, the **PDE discriminant** $\Delta = B^2 - 4AC$ splits second-order linear PDEs into three physical families:

| Class | Discriminant $B^2 - 4AC$ | Canonical ME equation | Physical behavior |
|---|---|---|---|
| **Elliptic** | $< 0$ | Laplace's equation $u_{xx} + u_{yy} = 0$ | Steady-state equilibrium; boundary changes affect the entire interior immediately; no real characteristics |
| **Parabolic** | $= 0$ | Heat equation $u_t = \kappa u_{xx}$ | Irreversible diffusion; sharp discontinuities smooth out instantly; one real characteristic family |
| **Hyperbolic** | $> 0$ | Wave equation $u_{tt} = c^2 u_{xx}$ | Finite-speed wave propagation; sharp corners persist and travel at speed $c$; two real characteristic families |

> [!tip] Quick fact
> When classifying $u_t = \kappa u_{xx}$ (variables $x$ and $t$), rewrite it as $\kappa u_{xx} + 0\cdot u_{xt} + 0\cdot u_{tt} - u_t = 0$: here $A = \kappa$, $B = 0$, $C = 0$, so $B^2 - 4AC = 0$ (**parabolic**). For $u_{tt} = c^2 u_{xx}$, $A = c^2$, $B = 0$, $C = -1$, so $B^2 - 4AC = 4c^2 > 0$ (**hyperbolic**).

### 3.2 First-order PDEs and the method of characteristics

Consider the first-order linear homogeneous PDE $a(x,t)u_x + b(x,t)u_t = 0$ with initial data prescribed along a curve $\gamma$: $(x, t) = (\phi(\tau), \psi(\tau))$ *(Kohler & Johnson Sec. 10.4, p. 672)*. Geometrically, this PDE says the directional derivative of $u$ along the vector field $(a, b)$ is zero. Therefore, if we trace curves $(x(s,\tau), t(s,\tau))$ tangent to $(a, b)$ by solving the **characteristic ODE system**:

$$\frac{dx}{ds} = a(x, t), \qquad \frac{dt}{ds} = b(x, t), \qquad \frac{du}{ds} = 0$$

then **$u$ remains constant along every characteristic curve** *(Kohler & Johnson Sec. 10.4, p. 674)*. For the 1D linear transport (advection) equation $u_t + c u_x = 0$ with $u(x, 0) = f(x)$, the characteristics are parallel straight lines $x - ct = x_0$, giving the exact traveling profile $u(x, t) = f(x - ct)$ moving to the right at speed $c$ without distortion.

![[advmath-fouriernum-03-characteristics-pde.webp|480]]
*Left: Straight characteristic lines $x - ct = x_0$ for constant-speed advection ($c = 1.5$). Right: Hyperbolic characteristic curves $x = \tau/(t+1)$ for the variable-coefficient Cauchy problem in Worked Example 5; the curve $\tau = 1$ through $(0.5, 1)$ is marked in red.*

> [!example] Worked Example 5. PDE classification and the method of characteristics *(Kohler & Johnson Sec. 10.4, Example 2, p. 673)*
> (a) Classify the PDE $u_{xx} + 2u_{xy} + 5u_{yy} - 3u_x = 0$.
> (b) Solve the first-order Cauchy problem $x u_x - (t + 1) u_t = 0$ with initial condition $u(x, 0) = e^{-x^2}$ for $-\infty < x < \infty$, and evaluate $u(0.5, 1)$.
>
> **Basis.** Discriminant $\Delta = B^2 - 4AC$ for part (a); characteristic parameterization $(s, \tau)$ with initial curve $x(0, \tau) = \tau$, $t(0, \tau) = 0$ for part (b).
>
> **Step 1: Classify the second-order PDE.**
> Reading coefficients: $A = 1$, $B = 2$, $C = 5$.
> $$\Delta = B^2 - 4AC = 2^2 - 4(1)(5) = 4 - 20 = -16 < 0$$
> Because $\Delta < 0$, the PDE is **elliptic** everywhere in the $xy$-plane.
>
> **Step 2: Set up and integrate the characteristic ODEs.**
> Here $a(x, t) = x$ and $b(x, t) = -(t + 1)$, so:
> $$\frac{\partial x}{\partial s} = x, \quad x(0, \tau) = \tau \implies x(s, \tau) = \tau e^s$$
> $$\frac{\partial t}{\partial s} = -(t + 1), \quad t(0, \tau) = 0 \implies t(s, \tau) + 1 = e^{-s} \implies e^s = \frac{1}{t + 1}$$
>
> **Step 3: Invert for $\tau(x, t)$ and evaluate $u(x, t)$.**
> Substituting $e^s = 1/(t + 1)$ into $x = \tau e^s$ gives $x = \tau / (t + 1)$, so $\tau = x(t + 1)$.
> Since $\partial u / \partial s = 0$, $u$ is constant along each characteristic curve and equals its initial value at $s = 0$:
> $$u(x, t) = u(\tau, 0) = e^{-\tau^2} = e^{-x^2(t + 1)^2}$$
> Checking the PDE: $x u_x - (t+1)u_t = x[-2x(t+1)^2 u] - (t+1)[-2x^2(t+1)u] = 0$.
>
> **Step 4: Evaluate at $(x, t) = (0.5, 1)$.**
> $$\tau = (0.5)(1 + 1) = 1.0 \implies u(0.5, 1) = e^{-(1.0)^2} = e^{-1} \approx 0.3679$$
>
> > [!success] Answer
> > (a) Elliptic ($\Delta = -16 < 0$). (b) $u(x, t) = e^{-x^2(t+1)^2}$, with $u(0.5, 1) = e^{-1} \approx 0.3679$.

### 3.3 Boundary conditions and the separation-of-variables workflow

Linear homogeneous PDEs on bounded geometries (bars, strings, rectangular plates, circular disks) are solved by **separation of variables**: assume a product solution $u(x, t) = X(x)T(t)$, divide the PDE by $XT$ so each side depends on only one variable, and set both sides equal to a **separation constant** $\sigma$ (or $-\lambda$) *(Kohler & Johnson Sec. 9.2, p. 574)*.

The boundary conditions on $X(x)$ fall into three standard physical types:

- **Dirichlet (Type 1):** value prescribed on the boundary, e.g., $u(0, t) = T_0$ (fixed temperature or pinned string end).
- **Neumann (Type 2):** normal derivative (flux) prescribed on the boundary, e.g., $u_x(0, t) = 0$ (perfectly insulated bar end or free string end).
- **Robin / Mixed (Type 3):** linear combination of value and flux, e.g., $-k u_x(L, t) = h[u(L, t) - T_\infty]$ (convective heat transfer at a surface).

Testing the three sign cases for the separation constant ($\sigma > 0$, $\sigma = 0$, $\sigma < 0$) using the second-order ODE roots from [[Higher-Order Linear ODEs]] picks out the discrete **eigenvalues** $\lambda_n$ and **eigenfunctions** $X_n(x)$ that give nontrivial solutions. Superposing all modes $u(x, t) = \sum_n c_n X_n(x) T_n(t)$ and matching the initial condition produces a Fourier expansion from Section 1.

## 4. The heat, wave, and Laplace equations

### 4.1 One-dimensional heat (diffusion) equation

Heat conduction along a thin uniform bar of length $L$ with thermal diffusivity $\kappa = k / (\rho c_p)$ obeys the **1D heat equation** $u_t = \kappa u_{xx}$ *(Kohler & Johnson Sec. 9.2, p. 570)*. Substituting $u(x, t) = X(x)T(t)$ yields $T' / (\kappa T) = X'' / X = -\lambda$. Separating the two equations gives $T(t) = e^{-\lambda \kappa t}$ and $X'' + \lambda X = 0$.

- **Zero Dirichlet ends** ($u(0, t) = u(L, t) = 0$): nontrivial solutions occur only for $\lambda_n = (n\pi/L)^2$ ($n = 1, 2, \dots$) and produces sine eigenfunctions *(Kohler & Johnson Sec. 9.3, p. 583; Sec. 9.4, p. 591)*:
$$u(x, t) = \sum_{n=1}^{\infty} a_n e^{-(n\pi/L)^2 \kappa t} \sin\!\left(\frac{n\pi x}{L}\right), \qquad a_n = \frac{2}{L}\int_0^L f(x)\sin\!\left(\frac{n\pi x}{L}\right)dx$$

- **Insulated Neumann ends** ($u_x(0, t) = u_x(L, t) = 0$): $\lambda_0 = 0$ is now an eigenvalue with constant eigenfunction $X_0(x) = 1$, plus $\lambda_n = (n\pi/L)^2$ with cosine eigenfunctions *(Kohler & Johnson Sec. 9.4, p. 595)*:
$$u(x, t) = a_0 + \sum_{n=1}^{\infty} a_n e^{-(n\pi/L)^2 \kappa t} \cos\!\left(\frac{n\pi x}{L}\right), \qquad a_0 = \frac{1}{L}\int_0^L f(x)\,dx, \quad a_n = \frac{2}{L}\int_0^L f(x)\cos\!\left(\frac{n\pi x}{L}\right)dx$$

- **Non-zero constant end temperatures** ($u(0, t) = T_1$, $u(L, t) = T_2$): split the temperature into a linear steady-state part plus a homogeneous transient part, $u(x, t) = v(x) + w(x, t)$, where $v(x) = T_1 + \frac{T_2 - T_1}{L}x$ satisfies $v'' = 0$ and the boundary values, leaving $w(x, t)$ to solve the zero-end problem with initial profile $w(x, 0) = f(x) - v(x)$ *(Kohler & Johnson Sec. 9.8, p. 649)*.

> [!tip] Quick fact
> In the 1D heat equation, the $n$-th mode decays as $e^{-(n\pi/L)^2 \kappa t}$, so the third harmonic decays **9 times faster** than the fundamental mode ($n = 1$). After a short time, the fundamental $n = 1$ term alone captures almost the entire temperature profile (the mathematical basis of one-term Heisler charts in heat transfer).

> [!example] Worked Example 6. 1D heat conduction with a triangular initial profile *(Kohler & Johnson Sec. 9.4, Example 1, pp. 591–592)*
> Solve the initial-boundary value problem for a bar of length $L = 2$ with $\kappa = 1/10$:
> $$u_t = \frac{1}{10}u_{xx}, \quad 0 < x < 2, \quad u(0, t) = u(2, t) = 0, \quad u(x, 0) = \begin{cases} x, & 0 \le x \le 1 \\ 2 - x, & 1 < x \le 2 \end{cases}$$
> Find the series solution and evaluate the midpoint temperature $u(1, t)$ at $t = 1.0\text{ s}$ and $t = 2.0\text{ s}$. Compare the full sum with the 1-term approximation.
>
> **Basis.** Zero Dirichlet ends with $L = 2$ and $\kappa = 0.1$, so the spatial expansion is a half-range sine series.
>
> **Step 1: Write the general sine-series form.**
> $$u(x, t) = \sum_{n=1}^{\infty} a_n e^{-(n\pi/2)^2(0.1)t} \sin\!\left(\frac{n\pi x}{2}\right)$$
>
> **Step 2: Compute the Fourier sine coefficients $a_n$.**
> $$a_n = \frac{2}{2}\left[\int_0^1 x\sin\!\left(\frac{n\pi x}{2}\right)dx + \int_1^2 (2 - x)\sin\!\left(\frac{n\pi x}{2}\right)dx\right]$$
> Integrating both parts by parts simplifies cleanly to:
> $$a_n = \frac{8\sin(n\pi/2)}{n^2\pi^2} = \begin{cases} \dfrac{8(-1)^{(n-1)/2}}{n^2\pi^2}, & n \text{ odd} \\ 0, & n \text{ even} \end{cases}$$
> Numerical values: $a_1 = 8/\pi^2 = 0.81057$, $a_3 = -8/(9\pi^2) = -0.09006$, $a_5 = 8/(25\pi^2) = 0.03242$.
>
> **Step 3: Evaluate midpoint temperature $u(1, t)$ using $n = 2m - 1$.**
> At $x = 1$, $\sin((2m-1)\pi/2) = (-1)^{m-1}$, which cancels the sign of $a_{2m-1}$ so all terms add positively. The decay rates are $\lambda_1 \kappa = (\pi/2)^2(0.1) = 0.24674\text{ s}^{-1}$, $\lambda_3 \kappa = 2.22066\text{ s}^{-1}$, and $\lambda_5 \kappa = 6.16850\text{ s}^{-1}$.
>
> - At $t = 1.0\text{ s}$: 1-term gives $0.81057\,e^{-0.24674} = 0.63333$; adding $n = 3$ ($0.09006\,e^{-2.22066} = 0.00977$) and higher terms gives $u(1, 1.0) = 0.64318$ (1-term error only $1.5\%$).
> - At $t = 2.0\text{ s}$: 1-term gives $0.81057\,e^{-0.49348} = 0.49485$; full sum gives $u(1, 2.0) = 0.49591$ (1-term error only $0.21\%$).
>
> > [!success] Answer
> > $u(x, t) = \dfrac{8}{\pi^2}\sum_{m=1}^{\infty} \dfrac{(-1)^{m-1}}{(2m-1)^2} e^{-((2m-1)\pi/2)^2(0.1)t}\sin\!\left(\dfrac{(2m-1)\pi x}{2}\right)$; $u(1, 1.0) = 0.6432$ and $u(1, 2.0) = 0.4959$.

### 4.2 One-dimensional wave equation and D'Alembert's solution

Transverse vibration of a taut flexible string of length $L$, tension $T_0$, and linear mass density $\rho$ obeys the **1D wave equation** $u_{tt} = c^2 u_{xx}$, where the wave speed is $c = \sqrt{T_0 / \rho}$ *(Kohler & Johnson Sec. 9.6, p. 616)*. For fixed ends $u(0, t) = u(L, t) = 0$, separation of variables produces standing-wave normal modes with natural frequencies $\omega_n = n\pi c / L$:

$$u(x, t) = \sum_{n=1}^{\infty} \left[ a_n \cos\!\left(\frac{n\pi c t}{L}\right) + b_n \sin\!\left(\frac{n\pi c t}{L}\right) \right] \sin\!\left(\frac{n\pi x}{L}\right)$$

Matching initial displacement $u(x, 0) = f(x)$ and initial velocity $u_t(x, 0) = g(x)$ gives *(Kohler & Johnson Sec. 9.6, p. 619)*:

$$a_n = \frac{2}{L}\int_0^L f(x)\sin\!\left(\frac{n\pi x}{L}\right)dx, \qquad b_n = \frac{2}{n\pi c}\int_0^L g(x)\sin\!\left(\frac{n\pi x}{L}\right)dx$$

On an infinite string ($-\infty < x < \infty$), changing to characteristic coordinates $\xi = x - ct$ and $\eta = x + ct$ transforms $u_{tt} = c^2 u_{xx}$ into $u_{\xi\eta} = 0$, giving **D'Alembert's traveling-wave solution**:

$$u(x, t) = \frac{1}{2}\big[f(x - ct) + f(x + ct)\big] + \frac{1}{2c}\int_{x - ct}^{x + ct} g(s)\,ds$$

Unlike heat conduction, the wave equation does not damp high frequencies: a plucked string with a sharp corner retains that corner as two half-amplitude waves travel in opposite directions and reflect inverted at the fixed ends *(Kohler & Johnson Sec. 9.6, p. 623)*. In 2D vibrating membranes, rectangular drums separate into double sine series $\sin(m\pi x/a)\sin(n\pi y/b)$, whereas circular drums in polar coordinates lead to Bessel's ODE whose radial modes are Bessel functions $J_m(\alpha_{mn} r/R)$ *(Kohler & Johnson Sec. 9.8, p. 643)*.

> [!example] Worked Example 7. 1D vibrating string with nonzero initial velocity *(Kohler & Johnson Sec. 9.6, Example 1, pp. 619–620)*
> Solve the vibrating string problem $u_{tt} = 9 u_{xx}$ on $0 < x < 4$ with fixed ends $u(0, t) = u(4, t) = 0$, initial displacement $u(x, 0) = \frac{1}{2}\sin(\pi x/4)$, and initial velocity $u_t(x, 0) = -\sin(\pi x/2)$. Find the fundamental period $T_1$ and evaluate $u(2, 1)$ and $u(1, 0.5)$.
>
> **Basis.** Wave speed $c = \sqrt{9} = 3$, length $L = 4$. Both initial profiles are already single eigenfunctions, so coefficients are read by inspection.
>
> **Step 1: Match coefficients to the eigenfunction expansion.**
> With $L = 4$ and $c = 3$, the spatial modes are $\sin(n\pi x/4)$ and temporal frequencies are $\omega_n = 3n\pi / 4$.
> - From $u(x, 0) = \sum_{n=1}^{\infty} a_n \sin(n\pi x/4) = \frac{1}{2}\sin(\pi x/4)$: $a_1 = 1/2$, and $a_n = 0$ for $n \ne 1$.
> - From $u_t(x, 0) = \sum_{n=1}^{\infty} \left(\frac{3n\pi}{4}\right) b_n \sin(n\pi x/4) = -\sin(2\pi x/4)$: only $n = 2$ is nonzero, so $\frac{6\pi}{4} b_2 = -1 \implies b_2 = -\frac{2}{3\pi}$, and $b_n = 0$ for $n \ne 2$.
>
> **Step 2: Write the exact solution and fundamental period.**
> $$u(x, t) = \frac{1}{2}\cos\!\left(\frac{3\pi t}{4}\right)\sin\!\left(\frac{\pi x}{4}\right) - \frac{2}{3\pi}\sin\!\left(\frac{3\pi t}{2}\right)\sin\!\left(\frac{\pi x}{2}\right)$$
> Fundamental period: $T_1 = \frac{2L}{c} = \frac{2(4)}{3} = \frac{8}{3} \approx 2.667\text{ s}$ ($f_1 = 0.375\text{ Hz}$).
>
> **Step 3: Evaluate at $(2, 1)$ and $(1, 0.5)$.**
> $$u(2, 1) = \frac{1}{2}\cos\!\left(\frac{3\pi}{4}\right)\sin\!\left(\frac{\pi}{2}\right) - \frac{2}{3\pi}\sin\!\left(\frac{3\pi}{2}\right)\sin(\pi) = \frac{1}{2}\!\left(-\frac{\sqrt{2}}{2}\right)(1) - 0 = -0.3536$$
> $$u(1, 0.5) = \frac{1}{2}\cos\!\left(\frac{3\pi}{8}\right)\sin\!\left(\frac{\pi}{4}\right) - \frac{2}{3\pi}\sin\!\left(\frac{3\pi}{4}\right)\sin\!\left(\frac{\pi}{4}\right) = 0.13530 - 0.15005 = -0.01475$$
>
> > [!success] Answer
> > $u(x, t) = \frac{1}{2}\cos\!\left(\frac{3\pi t}{4}\right)\sin\!\left(\frac{\pi x}{4}\right) - \frac{2}{3\pi}\sin\!\left(\frac{3\pi t}{2}\right)\sin\!\left(\frac{\pi x}{2}\right)$; $T_1 = 2.667\text{ s}$, $u(2, 1) = -0.3536$, and $u(1, 0.5) = -0.01475$.

### 4.3 Laplace's equation in rectangular and polar domains

When transient heat conduction reaches steady state ($u_t = 0$) with no internal heat generation, the temperature satisfies **Laplace's equation** $\nabla^2 u = 0$ (and **Poisson's equation** $\nabla^2 u = -\dot{q}/k$ when a source $\dot{q}$ is present). Solutions of Laplace's equation are **harmonic functions** and obey the **Maximum Principle**: a nonconstant harmonic function attains its maximum and minimum strictly on the boundary of the domain, never at an interior point *(Kohler & Johnson Sec. 9.7, p. 638)*.

1. **Rectangle ($0 < x < a$, $0 < y < b$):** split a general four-sided Dirichlet problem into four subproblems, each with three zero sides and one nonzero side. On the homogeneous direction, $X'' + \lambda X = 0$ produces sines; on the perpendicular direction, $Y'' - \lambda Y = 0$ produces hyperbolic functions $\sinh(n\pi y/a)$ and $\cosh(n\pi y/a)$ from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] *(Kohler & Johnson Sec. 9.7, pp. 631–633)*.
2. **Circular disk ($0 \le r \le R$, $0 \le \theta \le 2\pi$):** in polar coordinates, $u_{rr} + \frac{1}{r}u_r + \frac{1}{r^2}u_{\theta\theta} = 0$. Requiring $2\pi$-periodicity in $\theta$ gives $\cos(n\theta)$ and $\sin(n\theta)$, while the radial Cauchy-Euler ODE $r^2 R'' + r R' - n^2 R = 0$ from [[Higher-Order Linear ODEs]] has solutions $r^n$ and $r^{-n}$. Boundedness at the origin $r = 0$ discards $r^{-n}$ (and $\ln r$ for $n = 0$). The interior solution is *(Kohler & Johnson Sec. 9.7, p. 637)*:
$$u(r, \theta) = \frac{a_0}{2} + \sum_{n=1}^{\infty} \left(\frac{r}{R}\right)^n \left(a_n \cos n\theta + b_n \sin n\theta\right)$$
where $a_n, b_n$ are the ordinary $2\pi$-periodic Fourier coefficients of the boundary temperature $f(\theta) = u(R, \theta)$. Notice that at the center $r = 0$, all $n \ge 1$ terms vanish, so **$u(0, \theta) = a_0/2$ equals the exact average of the boundary temperature** (the Mean Value Property). In 3D spherical coordinates, radial separation yields Legendre polynomials $P_n(\cos\phi)$ and spherical harmonics; on infinite or semi-infinite domains, Fourier or Laplace transforms replace discrete Fourier series.

![[advmath-fouriernum-04-heat-wave-laplace.webp|480]]
*Canonical PDE solutions: 1D parabolic heat decay of the triangular profile (Worked Example 6, left), 1D hyperbolic vibrating string snapshots (Worked Example 7, center), and 2D elliptic Laplace contour map on the disk $r \le 2$ (Worked Example 8, right).*

> [!example] Worked Example 8. Laplace's equation on a circular disk *(Kohler & Johnson Sec. 9.7, Example 2, pp. 637–638)*
> Find the steady-state temperature $u(r, \theta)$ inside a circular disk of radius $R = 2$ satisfying $\nabla^2 u = 0$ with boundary temperature $u(2, \theta) = \sin^2\theta + \sin(4\theta)$. Evaluate the temperature at the center $(r = 0)$ and at $(r = 1, \theta = 0)$ and $(r = 1, \theta = \pi/8)$.
>
> **Basis.** Boundedness at $r = 0$ selects the interior polar Fourier expansion with $R = 2$.
>
> **Step 1: Rewrite the boundary condition as a Fourier series in $\theta$.**
> Using the half-angle identity $\sin^2\theta = \frac{1}{2} - \frac{1}{2}\cos(2\theta)$:
> $$u(2, \theta) = \frac{1}{2} - \frac{1}{2}\cos(2\theta) + \sin(4\theta)$$
> By inspection: $a_0/2 = 1/2$, $a_2 = -1/2$, $b_4 = 1$, and all other Fourier coefficients are zero.
>
> **Step 2: Multiply each $n$-th harmonic by $(r/R)^n = (r/2)^n$.**
> $$u(r, \theta) = \frac{1}{2} - \frac{1}{2}\left(\frac{r}{2}\right)^2 \cos(2\theta) + \left(\frac{r}{2}\right)^4 \sin(4\theta)$$
>
> **Step 3: Evaluate at the requested interior points.**
> - Center ($r = 0$): $u(0, \theta) = 0.5000$ (mean boundary temperature).
> - At $(r = 1, \theta = 0)$: $u(1, 0) = 0.5 - 0.5(0.25)(1) + (0.0625)(0) = 0.3750$.
> - At $(r = 1, \theta = \pi/8)$: $\cos(\pi/4) = \frac{\sqrt{2}}{2} = 0.70711$ and $\sin(\pi/2) = 1$, so
> $$u(1, \pi/8) = 0.5 - 0.5(0.25)(0.70711) + (0.0625)(1) = 0.5 - 0.08839 + 0.06250 = 0.4741$$
>
> > [!success] Answer
> > $u(r, \theta) = \frac{1}{2} - \frac{1}{2}\left(\frac{r}{2}\right)^2\cos(2\theta) + \left(\frac{r}{2}\right)^4\sin(4\theta)$; $u(0, \theta) = 0.5000$, $u(1, 0) = 0.3750$, and $u(1, \pi/8) = 0.4741$.


## 5. Numerical error analysis, root-finding, and linear algebra

### 5.1 Error analysis, floating-point arithmetic, and conditioning

Real engineering equations (such as the Colebrook friction-factor equation, nonlinear thermal radiation balances, or 3D stress meshes) rarely admit closed-form solutions. Numerical algorithms replace exact calculus with finite arithmetic, introducing two distinct error sources:

1. **Truncation error:** error from cutting off an infinite mathematical process (dropping higher-order Taylor terms or using a finite step size $h$). Reducing $h$ reduces truncation error.
2. **Round-off error:** error from representing real numbers with finite binary precision (IEEE 754 double precision carries 53 bits of significand, so machine epsilon is $\varepsilon_{\text{mach}} \approx 2.22 \times 10^{-16}$, roughly 15 to 17 decimal digits). Subtracting two nearly equal numbers causes **catastrophic cancellation** and amplifies round-off error.

For a true value $x_{\text{true}}$ and approximation $x_{\text{approx}}$, the **absolute error** is $E_t = |x_{\text{true}} - x_{\text{approx}}|$ and the **relative error** is $\varepsilon_t = |x_{\text{true}} - x_{\text{approx}}| / |x_{\text{true}}|$. During iterative algorithms where $x_{\text{true}}$ is unknown, stopping criteria use the **approximate relative error** $\varepsilon_a = |x_{k+1} - x_k| / |x_{k+1}| \times 100\%$.

For a linear system $A\mathbf{x} = \mathbf{b}$, sensitivity to small perturbations in $\mathbf{b}$ is governed by the **matrix condition number** $\kappa(A) = \|A\|\,\|A^{-1}\| \ge 1$. When $\kappa(A) \approx 10^k$, solving the system can lose up to $k$ significant digits regardless of the solver algorithm; a matrix with very large $\kappa(A)$ is **ill-conditioned**.

> [!tip] Quick fact
> **Conditioning vs. stability:** conditioning is a property of the *mathematical problem* (how sensitive the answer is to input noise); stability is a property of the *numerical algorithm* (whether round-off errors stay bounded or blow up during execution).

### 5.2 Root-finding methods for nonlinear equations

To solve $f(x) = 0$, numerical root-finders divide into **bracketing methods** (which trap a sign change $f(a)f(b) < 0$ and always converge) and **open methods** (which converge faster but can diverge from a poor starting guess).

| Method | Iteration formula | Convergence order $p$ | Key requirement / risk |
|---|---|---|---|
| **Bisection** | $c = \frac{a + b}{2}$ | $1$ (linear, halves bracket) | Needs $f(a)f(b) < 0$; guaranteed convergence; exact step bound $n \ge \lceil\log_2((b-a)/\varepsilon)\rceil$ |
| **False Position (Regula Falsi)** | $c = b - \frac{f(b)(b - a)}{f(b) - f(a)}$ | $1$ (often faster than bisection) | Can stagnate on one side if $f$ has strong curvature |
| **Fixed-Point Iteration** | $x_{k+1} = g(x_k)$ | $1$ (linear) | Converges locally iff $|g'(r)| < 1$ |
| **Newton-Raphson** | $x_{k+1} = x_k - \frac{f(x_k)}{f'(x_k)}$ | $2$ (quadratic for simple roots) | Needs $f'(x)$; fails if $f'(x_k) \approx 0$; drops to linear ($p=1$) at multiple roots |
| **Secant Method** | $x_{k+1} = x_k - \frac{f(x_k)(x_k - x_{k-1})}{f(x_k) - f(x_{k-1})}$ | $\phi \approx 1.618$ (superlinear) | Derivative-free finite-difference version of Newton; needs two starting points |

For a coupled nonlinear system $\mathbf{F}(\mathbf{x}) = \mathbf{0}$ (such as pipe-network head balances), **multivariable Newton-Raphson** replaces $1/f'(x_k)$ with the inverse of the **Jacobian matrix** $J_{ij} = \partial F_i / \partial x_j$: solve $J(\mathbf{x}_k)\,\Delta\mathbf{x}_k = -\mathbf{F}(\mathbf{x}_k)$ and update $\mathbf{x}_{k+1} = \mathbf{x}_k + \Delta\mathbf{x}_k$.

![[advmath-fouriernum-05-root-convergence.webp|480]]
*Log-scale true error $|x_k - r|$ versus iteration count for Bisection (linear), Secant (superlinear, order 1.618), and Newton-Raphson (quadratic, order 2) on $f(x) = x^3 - 2x - 5 = 0$ (Worked Example 9).*

> [!example] Worked Example 9. Bisection, Newton-Raphson, and Secant convergence *(Standard collegiate numerical methods)*
> Locate the real root of $f(x) = x^3 - 2x - 5 = 0$ on $[2, 3]$ (exact root $r = 2.09455148$).
> (a) Perform 3 iterations of Bisection and find the minimum number of steps required to guarantee absolute error $\le 10^{-4}$.
> (b) Perform 3 iterations of Newton-Raphson starting from $x_0 = 2.0$.
> (c) Perform 2 iterations of the Secant Method starting from $x_0 = 2.0$, $x_1 = 2.2$.
>
> **Basis.** $f(2) = 8 - 4 - 5 = -1 < 0$ and $f(3) = 27 - 6 - 5 = +16 > 0$, which guarantees a root in $(2, 3)$. Derivative $f'(x) = 3x^2 - 2$.
>
> **Step 1: Bisection iterations and step bound.**
> - $k = 1$: $c_1 = (2 + 3)/2 = 2.5000$, $f(2.5) = 5.6250 > 0 \implies$ new bracket $[2, 2.5]$.
> - $k = 2$: $c_2 = (2 + 2.5)/2 = 2.2500$, $f(2.25) = 1.8906 > 0 \implies$ new bracket $[2, 2.25]$.
> - $k = 3$: $c_3 = (2 + 2.25)/2 = 2.1250$, $f(2.125) = 0.3457 > 0 \implies$ new bracket $[2, 2.125]$ (true error $0.03045$).
> - Minimum steps for $|e| \le 10^{-4}$:
> $$n \ge \left\lceil \log_2\!\left(\frac{3 - 2}{10^{-4}}\right) \right\rceil = \lceil \log_2(10^4) \rceil = \lceil 13.288 \rceil = 14\text{ iterations}$$
>
> **Step 2: Newton-Raphson from $x_0 = 2.0$.**
> - $k = 1$: $x_1 = 2.0 - \dfrac{-1}{3(2.0)^2 - 2} = 2.0 - \dfrac{-1}{10} = 2.10000000$ ($|e_t| = 5.45 \times 10^{-3}$, $\varepsilon_a = 4.76\%$).
> - $k = 2$: $x_2 = 2.1 - \dfrac{0.0610}{11.2300} = 2.09456812$ ($|e_t| = 1.66 \times 10^{-5}$, $\varepsilon_a = 0.259\%$).
> - $k = 3$: $x_3 = 2.09456812 - \dfrac{1.86 \times 10^{-4}}{11.16165} = 2.09455148$ ($|e_t| = 1.56 \times 10^{-10}$, $\varepsilon_a = 0.0008\%$).
> Notice how the number of correct digits roughly doubles at every step (quadratic convergence).
>
> **Step 3: Secant Method from $x_0 = 2.0$ ($f = -1.0$) and $x_1 = 2.2$ ($f = 1.248$).**
> - $k = 2$: $x_2 = 2.2 - \dfrac{1.248(2.2 - 2.0)}{1.248 - (-1.0)} = 2.2 - 0.111032 = 2.08896797$ ($|e_t| = 5.58 \times 10^{-3}$).
> - $k = 3$: with $f(x_2) = -0.062189$, $x_3 = 2.08896797 - \dfrac{(-0.062189)(2.08896797 - 2.2)}{-0.062189 - 1.248} = 2.09423296$ ($|e_t| = 3.19 \times 10^{-4}$).
>
> > [!success] Answer
> > (a) Bisection $c_3 = 2.1250$; $14$ iterations needed for error $\le 10^{-4}$. (b) Newton-Raphson reaches $x_3 = 2.09455148$ (error $1.56 \times 10^{-10}$). (c) Secant reaches $x_3 = 2.09423296$ (error $3.19 \times 10^{-4}$).

### 5.3 Numerical linear algebra: direct, iterative, and eigenvalue solvers

In [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]], small $2 \times 2$ and $3 \times 3$ linear systems were solved by Cramer's rule and matrix inverses. For large $n \times n$ engineering systems ($n \sim 10^2$ to $10^6$), Cramer's rule requires $O(n!)$ operations and is completely unusable.

- **Direct methods (exact up to round-off):**
  1. **Gaussian elimination with partial pivoting:** swaps rows so the largest-magnitude entry in the current column sits on the pivot diagonal. This avoids division by zero and limits round-off growth. Cost: $O(\frac{2}{3}n^3)$ flops.
  2. **LU and Cholesky factorization:** factor $A = LU$ once ($O(\frac{2}{3}n^3)$), then solve for any new load vector $\mathbf{b}$ in $O(n^2)$ via forward and backward substitution. When $A$ is symmetric positive definite (such as finite-element stiffness matrices), **Cholesky factorization** $A = L L^T$ cuts the cost in half.
  3. **Thomas algorithm (TDMA):** for **tridiagonal** matrices (which arise in cubic splines and 1D implicit PDEs in Section 7), Gaussian elimination without pivoting runs in **$O(n)$ linear time**.
- **Iterative methods (preferred for large sparse systems):**
  1. **Jacobi iteration:** solves the $i$-th equation for $x_i^{(k+1)}$ using *only* old values $x_j^{(k)}$ from the previous sweep.
  2. **Gauss-Seidel iteration:** substitutes each newly updated value $x_j^{(k+1)}$ immediately within the same sweep, roughly doubling the convergence speed of Jacobi *(Holman Sec. 3-7, p. 99)*.
  3. **Successive Over-Relaxation (SOR):** takes a weighted blend $x_i^{\text{new}} = (1 - \omega)x_i^{\text{old}} + \omega x_i^{\text{GS}}$, with $1 < \omega < 2$ accelerating convergence on elliptic PDE grids.
  A sufficient condition guaranteeing convergence for both Jacobi and Gauss-Seidel from any initial guess is **strict diagonal dominance**: $|a_{ii}| > \sum_{j \ne i} |a_{ij}|$ in every row.
- **Numerical eigenvalues:**
  The **Power Method** finds the **dominant eigenvalue** $\lambda_1$ (largest $|\lambda|$) and its eigenvector by repeatedly multiplying $\mathbf{w}^{(k)} = A\mathbf{v}^{(k-1)}$ and normalizing $\mathbf{v}^{(k)} = \mathbf{w}^{(k)} / \|\mathbf{w}^{(k)}\|_\infty$, where the scaling factor converges to $\lambda_1$ at rate $|\lambda_2 / \lambda_1|^k$. Applying the Power Method to $A^{-1}$ (the **Inverse Power Method**) finds the smallest-magnitude eigenvalue (such as the fundamental buckling load or lowest natural frequency), while the **QR algorithm** computes all eigenvalues simultaneously.

> [!example] Worked Example 10. Gauss-Seidel iteration and the Power Method *(Standard collegiate numerical linear algebra)*
> (a) Check diagonal dominance and perform 2 Gauss-Seidel iterations from $\mathbf{x}^{(0)} = [0, 0, 0]^T$ for:
> $$4x_1 - x_2 + x_3 = 7, \qquad -x_1 + 5x_2 - 2x_3 = -8, \qquad x_1 - 2x_2 + 6x_3 = 15$$
> (b) Perform 3 iterations of the Power Method on $A = \begin{bmatrix} 4 & 1 \\ 2 & 3 \end{bmatrix}$ starting from $\mathbf{v}^{(0)} = [1, 0]^T$ to estimate the dominant eigenvalue.
>
> **Basis.** Exact solution of part (a) is $[1.0825, -0.5258, 2.1443]^T$; exact eigenvalues of $A$ in part (b) are $\lambda_1 = 5$ (eigenvector $[1, 1]^T$) and $\lambda_2 = 2$.
>
> **Step 1: Verify strict diagonal dominance and isolate each variable.**
> - Row 1: $|4| > |-1| + |1| = 2$ (holds).
> - Row 2: $|5| > |-1| + |-2| = 3$ (holds).
> - Row 3: $|6| > |1| + |-2| = 3$ (holds).
> Rearranging: $x_1 = (7 + x_2 - x_3)/4$, $x_2 = (-8 + x_1 + 2x_3)/5$, $x_3 = (15 - x_1 + 2x_2)/6$.
>
> **Step 2: Execute 2 Gauss-Seidel sweeps.**
> - **Sweep 1:**
> $$x_1^{(1)} = \frac{7 + 0 - 0}{4} = 1.7500$$
> $$x_2^{(1)} = \frac{-8 + 1.7500 + 2(0)}{5} = -1.2500$$
> $$x_3^{(1)} = \frac{15 - 1.7500 + 2(-1.2500)}{6} = \frac{10.7500}{6} = 1.7917$$
> - **Sweep 2:**
> $$x_1^{(2)} = \frac{7 + (-1.2500) - 1.7917}{4} = 0.9896$$
> $$x_2^{(2)} = \frac{-8 + 0.9896 + 2(1.7917)}{5} = -0.6854$$
> $$x_3^{(2)} = \frac{15 - 0.9896 + 2(-0.6854)}{6} = 2.1066$$
> (By sweep 4, Gauss-Seidel reaches $[1.0777, -0.5275, 2.1446]^T$, within $0.5\%$ of the exact vector.)
>
> **Step 3: Execute 3 Power Method iterations on $A$ from $\mathbf{v}^{(0)} = [1, 0]^T$.**
> - $k = 1$: $\mathbf{w}^{(1)} = A[1, 0]^T = [4, 2]^T \implies \lambda^{(1)} = 4.000$, $\mathbf{v}^{(1)} = [1.0000, 0.5000]^T$.
> - $k = 2$: $\mathbf{w}^{(2)} = A[1, 0.5]^T = [4.5, 3.5]^T \implies \lambda^{(2)} = 4.500$, $\mathbf{v}^{(2)} = [1.0000, 0.7778]^T$.
> - $k = 3$: $\mathbf{w}^{(3)} = A[1, 0.7778]^T = [4.7778, 4.3333]^T \implies \lambda^{(3)} = 4.778$, $\mathbf{v}^{(3)} = [1.0000, 0.9070]^T$.
> The estimate approaches the exact dominant eigenvalue $\lambda_1 = 5$ and eigenvector $[1, 1]^T$.
>
> > [!success] Answer
> > (a) Strictly diagonally dominant; after 2 Gauss-Seidel sweeps, $\mathbf{x}^{(2)} = [0.9896,\; -0.6854,\; 2.1066]^T$. (b) After 3 Power Method iterations, $\lambda^{(3)} = 4.778$ with $\mathbf{v}^{(3)} = [1.0000,\; 0.9070]^T$ (converging to $\lambda_1 = 5$).

## 6. Interpolation, curve fitting, numerical differentiation, and quadrature

### 6.1 Polynomial interpolation, cubic splines, and least-squares regression

When engineering data arrive as discrete table rows (such as steam tables or lab test points), choose between **interpolation** (passing *exactly* through every data point, appropriate for high-precision tables) and **least-squares regression** (fitting a smooth trend that minimizes squared residuals $\sum (y_i - \hat{y}_i)^2$, appropriate for noisy experimental data).

Through $n + 1$ distinct points $(x_0, y_0), \dots, (x_n, y_n)$ passes a **unique** polynomial $P_n(x)$ of degree at most $n$. Two standard ways build that same polynomial:

1. **Lagrange form:** $P_n(x) = \sum_{i=0}^{n} y_i L_i(x)$, where $L_i(x) = \prod_{j \ne i} \dfrac{x - x_j}{x_i - x_j}$ equals $1$ at $x_i$ and $0$ at every other node.
2. **Newton's divided-difference form:**
$$P_n(x) = b_0 + b_1(x - x_0) + b_2(x - x_0)(x - x_1) + \dots + b_n\prod_{j=0}^{n-1}(x - x_j)$$
where $b_0 = f[x_0] = y_0$, $b_1 = f[x_1, x_0] = \frac{y_1 - y_0}{x_1 - x_0}$, and $b_2 = f[x_2, x_1, x_0] = \frac{f[x_2, x_1] - f[x_1, x_0]}{x_2 - x_0}$. Newton's form makes it trivial to add another data point without recomputing earlier terms.

High-degree polynomials through equally spaced points suffer from severe end-interval oscillations (**Runge's phenomenon**). Instead of a single degree-$n$ polynomial, **natural cubic splines** fit a separate cubic polynomial on each subinterval $[x_i, x_{i+1}]$ while enforcing continuity of $S$, $S'$, and $S''$ at every interior knot (plus $S''(x_0) = S''(x_n) = 0$ at the ends). Those continuity conditions form a tridiagonal linear system that the Thomas algorithm solves in $O(n)$ time.

For **linear least-squares regression** $\hat{y} = a_0 + a_1 x$ on $n$ experimental points, setting $\partial S_r / \partial a_0 = 0$ and $\partial S_r / \partial a_1 = 0$ gives the **normal equations**:

$$a_1 = \frac{n\sum x_i y_i - (\sum x_i)(\sum y_i)}{n\sum x_i^2 - (\sum x_i)^2}, \qquad a_0 = \bar{y} - a_1 \bar{x}$$

Nonlinear power laws ($y = \alpha x^\beta$) or exponentials ($y = \alpha e^{\beta x}$) are linearized by taking logarithms ($\ln y = \ln\alpha + \beta \ln x$ or $\ln y = \ln\alpha + \beta x$) before applying the same normal equations.

> [!example] Worked Example 11. Newton divided-difference interpolation and linear least squares *(Standard collegiate numerical methods)*
> (a) Using tabulated specific heat of air $c_p(T)$ at $(300\text{ K}, 1.005)$, $(400\text{ K}, 1.013)$, and $(500\text{ K}, 1.029)$ (in $\text{kJ/kg}\cdot\text{K}$), construct the quadratic Newton divided-difference polynomial and estimate $c_p(350\text{ K})$.
> (b) Fit a least-squares line $\hat{y} = a_0 + a_1 x$ to the four experimental points $(1, 2.1)$, $(2, 3.9)$, $(3, 6.2)$, and $(4, 7.8)$, and compute the coefficient of determination $R^2$.
>
> **Basis.** Three exact table nodes give a unique degree-2 polynomial; four noisy lab measurements use linear regression normal equations.
>
> **Step 1: Divided-difference table for $c_p(T)$.**
> - $b_0 = f[300] = 1.005$
> - $b_1 = f[400, 300] = \dfrac{1.013 - 1.005}{400 - 300} = 8.00 \times 10^{-5}\text{ kJ/(kg}\cdot\text{K}^2)$
> - $f[500, 400] = \dfrac{1.029 - 1.013}{500 - 400} = 1.60 \times 10^{-4}\text{ kJ/(kg}\cdot\text{K}^2)$
> - $b_2 = f[500, 400, 300] = \dfrac{1.60 \times 10^{-4} - 8.00 \times 10^{-5}}{500 - 300} = 4.00 \times 10^{-7}\text{ kJ/(kg}\cdot\text{K}^3)$
>
> **Step 2: Evaluate $P_2(350)$.**
> $$P_2(350) = 1.005 + (8.00 \times 10^{-5})(350 - 300) + (4.00 \times 10^{-7})(350 - 300)(350 - 400)$$
> $$P_2(350) = 1.005 + 0.00400 - 0.00100 = 1.0080\text{ kJ/(kg}\cdot\text{K)}$$
> (Linear interpolation between 300 and 400 K would give $1.0090$; the upward curvature pulls $c_p(350)$ down to $1.0080$.)
>
> **Step 3: Compute least-squares sums and normal equations ($n = 4$).**
> - $\sum x_i = 1 + 2 + 3 + 4 = 10.0$ ($\bar{x} = 2.5$)
> - $\sum y_i = 2.1 + 3.9 + 6.2 + 7.8 = 20.0$ ($\bar{y} = 5.0$)
> - $\sum x_i^2 = 1 + 4 + 9 + 16 = 30.0$
> - $\sum x_i y_i = 2.1 + 7.8 + 18.6 + 31.2 = 59.7$
> $$a_1 = \frac{4(59.7) - (10.0)(20.0)}{4(30.0) - (10.0)^2} = \frac{238.8 - 200.0}{120.0 - 100.0} = \frac{38.8}{20.0} = 1.940$$
> $$a_0 = 5.0 - (1.940)(2.5) = 0.150$$
> Checking $R^2$: predicted $\hat{y} = [2.09, 4.03, 5.97, 7.91]$, $S_r = \sum(y_i - \hat{y}_i)^2 = 0.0820$, $S_t = \sum(y_i - \bar{y})^2 = 18.90$, so $R^2 = 1 - 0.0820 / 18.90 = 0.9957$.
>
> > [!success] Answer
> > (a) $c_p(350\text{ K}) = 1.0080\text{ kJ/(kg}\cdot\text{K)}$. (b) $\hat{y} = 0.150 + 1.940 x$ with $R^2 = 0.9957$.

### 6.2 Numerical differentiation, Richardson extrapolation, and numerical integration

Expanding $f(x \pm h)$ in Taylor series yields the standard **finite-difference derivative formulas**:

- **Forward difference ($O(h)$):** $f'(x) \approx \dfrac{f(x + h) - f(x)}{h}$
- **Backward difference ($O(h)$):** $f'(x) \approx \dfrac{f(x) - f(x - h)}{h}$
- **Central first difference ($O(h^2)$):** $f'(x) \approx \dfrac{f(x + h) - f(x - h)}{2h}$
- **Central second difference ($O(h^2)$):** $f''(x) \approx \dfrac{f(x + h) - 2f(x) + f(x - h)}{h^2}$

Because the central-difference error expands in even powers ($E = c_1 h^2 + c_2 h^4 + \dots$), computing two estimates $D(h)$ and $D(h/2)$ and forming **Richardson extrapolation** $D_{\text{Rich}} = \dfrac{4 D(h/2) - D(h)}{3}$ cancels the $O(h^2)$ error term and raises the accuracy to **$O(h^4)$**.

For definite integrals $I = \int_a^b f(x)\,dx$ over $n$ equal panels of width $h = (b - a)/n$ with $y_i = f(a + ih)$:

1. **Composite Trapezoidal Rule ($O(h^2)$):** $I_T = \dfrac{h}{2}\left[y_0 + 2\sum_{i=1}^{n-1} y_i + y_n\right]$ (exact for degree $\le 1$).
2. **Composite Simpson's 1/3 Rule ($O(h^4)$, requires even $n$):**
$$I_{S1/3} = \dfrac{h}{3}\left[y_0 + 4\sum_{i\text{ odd}} y_i + 2\sum_{i\text{ even},\, 0<i<n} y_i + y_n\right]$$
(exact for polynomials up to degree 3). Applying Richardson extrapolation to two Trapezoidal estimates $T(h)$ and $T(h/2)$ produces **Romberg integration** $R = \frac{4 T(h/2) - T(h)}{3}$, which matches Simpson's 1/3 rule at the first level and systematically reaches $O(h^6), O(h^8), \dots$ at higher levels.
3. **Simpson's 3/8 Rule ($O(h^4)$, requires $n$ a multiple of 3):** $I_{S3/8} = \frac{3h}{8}(y_0 + 3y_1 + 3y_2 + y_3)$ for one 3-panel block.
4. **Gauss-Legendre Quadrature:** instead of using equally spaced nodes, chooses both the $n$ nodes $t_i \in [-1, 1]$ and weights $w_i$ optimally so that an $n$-point formula integrates polynomials up to **degree $2n - 1$ exactly** (for $n = 2$: $t = \pm 1/\sqrt{3}$, $w_1 = w_2 = 1$, exact for cubics!). Any interval $[a, b]$ maps to $[-1, 1]$ via $x = \frac{b+a}{2} + \frac{b-a}{2}t$ and $dx = \frac{b-a}{2}\,dt$.

> [!tip] Quick fact
> Simpson's 1/3 rule requires an **even number of panels $n$** (an odd number of data points $n + 1$). If a problem gives an odd number of panels, apply Simpson's 1/3 to the even portion and Simpson's 3/8 to the remaining 3 panels (never mix in Trapezoidal unless $n = 1$, or you degrade the entire integral to $O(h^2)$).

![[advmath-fouriernum-06-quadrature-error.webp|480]]
*Log-log error scaling versus step size $h$: Forward $O(h)$ vs. Central $O(h^2)$ differentiation on $\sin x$ (left), and Composite Trapezoidal $O(h^2)$ vs. Composite Simpson's 1/3 $O(h^4)$ quadrature on Worked Example 12 (right).*

> [!example] Worked Example 12. Trapezoidal, Simpson's 1/3, Romberg, and Gauss-Legendre quadrature *(Standard collegiate numerical methods)*
> Approximate $I = \int_0^2 \dfrac{dx}{1 + x^2}$ (exact value $\arctan(2) = 1.107149$) using:
> (a) Composite Trapezoidal Rule with $n = 2$ ($h = 1$) and $n = 4$ ($h = 0.5$),
> (b) Romberg extrapolation and Composite Simpson's 1/3 Rule with $n = 4$, and
> (c) 2-point Gauss-Legendre quadrature.
>
> **Basis.** Function values at $h = 0.5$: $f(0) = 1.0$, $f(0.5) = 0.8$, $f(1.0) = 0.5$, $f(1.5) = 0.307692$, $f(2.0) = 0.2$.
>
> **Step 1: Composite Trapezoidal Rule.**
> - $n = 2$ ($h = 1.0$): $T_2 = \dfrac{1.0}{2}[1.0 + 2(0.5) + 0.2] = 1.100000$ (relative error $0.646\%$).
> - $n = 4$ ($h = 0.5$): $T_4 = \dfrac{0.5}{2}[1.0 + 2(0.8 + 0.5 + 0.307692) + 0.2] = 0.25(4.415385) = 1.103846$ (relative error $0.298\%$).
>
> **Step 2: Romberg extrapolation and Simpson's 1/3 ($n = 4$).**
> $$R_{2,1} = \frac{4 T_4 - T_2}{3} = \frac{4(1.103846) - 1.100000}{3} = \frac{3.315385}{3} = 1.105128$$
> Direct Simpson's 1/3 check:
> $$I_{S1/3} = \frac{0.5}{3}[1.0 + 4(0.8 + 0.307692) + 2(0.5) + 0.2] = \frac{0.5}{3}(6.630769) = 1.105128$$
> Relative error drops to $0.182\%$. This matches the identity between first-level Romberg and Simpson's 1/3.
>
> **Step 3: 2-point Gauss-Legendre quadrature.**
> Mapping $[0, 2] \to [-1, 1]$: $x = 1 + t$, $dx = dt$. Evaluating at $t = \pm 1/\sqrt{3} = \pm 0.577350$:
> $$G_2 = f(1 - 0.577350) + f(1 + 0.577350) = \frac{1}{1 + (0.422650)^2} + \frac{1}{1 + (1.577350)^2} = 0.848436 + 0.286699 = 1.135135$$
> Using only 2 function evaluations achieves $2.53\%$ error.
>
> > [!success] Answer
> > $T_2 = 1.100000$ ($0.646\%$ err), $T_4 = 1.103846$ ($0.298\%$ err), Romberg / Simpson's 1/3 ($n = 4$) $= 1.105128$ ($0.182\%$ err), and 2-point Gauss-Legendre $= 1.135135$ ($2.53\%$ err) versus exact $\arctan(2) = 1.107149$.

## 7. Finite-difference methods for partial differential equations

### 7.1 Elliptic PDEs: 5-point Laplace stencil and Liebmann's method

When a 2D plate has an irregular shape or mixed boundary conditions, separation of variables from Section 4 fails. Instead, we overlay a uniform grid of spacing $\Delta x = \Delta y = h$ and replace both second partial derivatives in $T_{xx} + T_{yy} = 0$ with central differences from Section 6 *(Holman Sec. 3-5, p. 88)*:

$$\frac{T_{i+1,j} - 2T_{i,j} + T_{i-1,j}}{h^2} + \frac{T_{i,j+1} - 2T_{i,j} + T_{i,j-1}}{h^2} = 0 \implies T_{i,j} = \frac{1}{4}\left(T_{i+1,j} + T_{i-1,j} + T_{i,j+1} + T_{i,j-1}\right)$$

This **5-point Laplace stencil** is the discrete version of the Mean Value Property: every interior node temperature is the arithmetic average of its four nearest neighbors. Solving the resulting sparse linear system across all interior nodes using Gauss-Seidel (or SOR) is called **Liebmann's method** *(Holman Sec. 3-7, p. 99)*. Because the diagonal entry is $4$ and the sum of off-diagonal magnitudes is at most $4$ (strictly $< 4$ at boundary-adjacent nodes), the matrix is irreducibly diagonally dominant and Gauss-Seidel always converges.

> [!example] Worked Example 13. 2D steady-state Laplace finite-difference grid *(Adapted from Holman Sec. 3-5 & 3-7, pp. 88–102)*
> A square metal plate has fixed edge temperatures: top $= 100^\circ\text{C}$, left $= 75^\circ\text{C}$, right $= 50^\circ\text{C}$, and bottom $= 0^\circ\text{C}$. Discretize the interior with a uniform $3 \times 3$ grid (4 interior nodes: $T_1$ top-left, $T_2$ top-right, $T_3$ bottom-left, $T_4$ bottom-right). Write the finite-difference linear system, perform 2 Liebmann (Gauss-Seidel) sweeps from $T_i^{(0)} = 0^\circ\text{C}$, and state the exact discrete solution.
>
> **Basis.** Uniform square grid ($\Delta x = \Delta y$), 5-point Laplace stencil $4T_{i,j} - \sum T_{\text{neighbors}} = 0$.
>
> **Step 1: Write the 4 nodal equations.**
> - Node 1 (neighbors: top $100$, left $75$, right $T_2$, bottom $T_3$): $4T_1 - T_2 - T_3 = 175 \implies T_1 = (175 + T_2 + T_3)/4$
> - Node 2 (neighbors: top $100$, right $50$, left $T_1$, bottom $T_4$): $-T_1 + 4T_2 - T_4 = 150 \implies T_2 = (150 + T_1 + T_4)/4$
> - Node 3 (neighbors: left $75$, bottom $0$, top $T_1$, right $T_4$): $-T_1 + 4T_3 - T_4 = 75 \implies T_3 = (75 + T_1 + T_4)/4$
> - Node 4 (neighbors: right $50$, bottom $0$, top $T_2$, left $T_3$): $-T_2 - T_3 + 4T_4 = 50 \implies T_4 = (50 + T_2 + T_3)/4$
>
> **Step 2: Execute 2 Liebmann (Gauss-Seidel) sweeps from $0^\circ\text{C}$.**
> - **Sweep 1:**
> $$T_1^{(1)} = \frac{175 + 0 + 0}{4} = 43.750^\circ\text{C}, \qquad T_2^{(1)} = \frac{150 + 43.750 + 0}{4} = 48.438^\circ\text{C}$$
> $$T_3^{(1)} = \frac{75 + 43.750 + 0}{4} = 29.688^\circ\text{C}, \qquad T_4^{(1)} = \frac{50 + 48.438 + 29.688}{4} = 32.031^\circ\text{C}$$
> - **Sweep 2:**
> $$T_1^{(2)} = \frac{175 + 48.438 + 29.688}{4} = 63.281^\circ\text{C}, \qquad T_2^{(2)} = \frac{150 + 63.281 + 32.031}{4} = 61.328^\circ\text{C}$$
> $$T_3^{(2)} = \frac{75 + 63.281 + 32.031}{4} = 42.578^\circ\text{C}, \qquad T_4^{(2)} = \frac{50 + 61.328 + 42.578}{4} = 38.477^\circ\text{C}$$
>
> **Step 3: Exact discrete solution.**
> Solving the $4 \times 4$ linear system directly yields $T_1 = 71.875^\circ\text{C}$, $T_2 = 65.625^\circ\text{C}$, $T_3 = 46.875^\circ\text{C}$, and $T_4 = 40.625^\circ\text{C}$. (Every interior value lies strictly between $0^\circ\text{C}$ and $100^\circ\text{C}$, consistent with the Maximum Principle.)
>
> > [!success] Answer
> > Sweep 2 gives $T_1 = 63.28^\circ\text{C}$, $T_2 = 61.33^\circ\text{C}$, $T_3 = 42.58^\circ\text{C}$, $T_4 = 38.48^\circ\text{C}$; exact 4-node solution is $T_1 = 71.875^\circ\text{C}$, $T_2 = 65.625^\circ\text{C}$, $T_3 = 46.875^\circ\text{C}$, $T_4 = 40.625^\circ\text{C}$.

### 7.2 Parabolic and hyperbolic PDEs: FTCS, Crank-Nicolson, and CFL stability

For the 1D heat equation $u_t = \kappa u_{xx}$ on spatial grid $\Delta x$ and time step $\Delta t$, define the **mesh Fourier number** $r = \dfrac{\kappa \Delta t}{(\Delta x)^2}$ *(Holman Sec. 4-6, p. 168)*:

1. **Explicit FTCS (Forward-Time, Central-Space):**
$$u_i^{n+1} = u_i^n + r\left(u_{i+1}^n - 2u_i^n + u_{i-1}^n\right) = r u_{i-1}^n + (1 - 2r)u_i^n + r u_{i+1}^n$$
Accuracy is $O(\Delta t, \Delta x^2)$. Notice the coefficient $(1 - 2r)$ multiplying $u_i^n$: if $r > 1/2$, that weight becomes negative, violating the Second Law of Thermodynamics (a hotter node would cause its own temperature at the next step to drop below its colder neighbors!) and triggering violent oscillating blowup *(Holman Sec. 4-6, p. 170)*. Thus FTCS is **conditionally stable** only for **$r = \dfrac{\kappa\Delta t}{(\Delta x)^2} \le \dfrac{1}{2}$** (in 2D, $r \le 1/4$; in 3D, $r \le 1/6$).
2. **Implicit Backward Euler (BTCS):** evaluates the spatial second difference at the new time level $n + 1$:
$$-r u_{i-1}^{n+1} + (1 + 2r)u_i^{n+1} - r u_{i+1}^{n+1} = u_i^n$$
Accuracy is $O(\Delta t, \Delta x^2)$, it is **unconditionally stable** for any $r > 0$, and each time step requires one fast $O(N)$ Thomas tridiagonal solve.
3. **Crank-Nicolson method:** averages the spatial difference equally between levels $n$ and $n + 1$:
$$-\frac{r}{2}u_{i-1}^{n+1} + (1 + r)u_i^{n+1} - \frac{r}{2}u_{i+1}^{n+1} = \frac{r}{2}u_{i-1}^n + (1 - r)u_i^n + \frac{r}{2}u_{i+1}^n$$
It is **unconditionally stable** and achieves **second-order accuracy in both time and space**, $O(\Delta t^2, \Delta x^2)$. Because of that stability and accuracy, it is the standard scheme for 1D parabolic problems.

For the **hyperbolic 1D wave equation** $u_{tt} = c^2 u_{xx}$, central differences in both time and space give:

$$u_i^{n+1} = 2(1 - C^2)u_i^n + C^2\left(u_{i+1}^n + u_{i-1}^n\right) - u_i^{n-1}, \qquad C = \frac{c\,\Delta t}{\Delta x}$$

This explicit scheme is stable if and only if the **Courant-Friedrichs-Lewy (CFL) condition** holds: **$C = \dfrac{c\,\Delta t}{\Delta x} \le 1$**. Physically, $C \le 1$ means the numerical domain of dependence must contain the physical domain of dependence: a wave traveling at speed $c$ cannot cross more than one spatial cell $\Delta x$ in a single time step $\Delta t$.

> [!tip] Quick fact
> Compare the time-step penalty when halving $\Delta x$: for an explicit hyperbolic wave solver ($C = c\Delta t/\Delta x \le 1$), halving $\Delta x$ halves $\Delta t$; for an explicit parabolic heat solver ($r = \kappa\Delta t/\Delta x^2 \le 1/2$), halving $\Delta x$ forces $\Delta t$ to shrink by a factor of **4**, which is why implicit Crank-Nicolson dominates fine-grid heat transfer.

![[advmath-fouriernum-07-fdm-stencils-stability.webp|480]]
*Left: Computational stencils for the 5-point elliptic Laplace operator and the explicit parabolic FTCS scheme. Right: Midpoint temperature on the bar of Worked Example 14 showing smooth decay for $r = 0.25 \le 0.5$ versus oscillatory instability for $r = 0.65 > 0.5$.*

> [!example] Worked Example 14. 1D transient heat conduction: FTCS vs. Crank-Nicolson *(Adapted from Holman Sec. 4-6, pp. 168–173)*
> A thin bar of length $L = 0.4\text{ m}$ with thermal diffusivity $\kappa = 0.001\text{ m}^2/\text{s}$ has ends fixed at $0^\circ\text{C}$ and initial temperatures $[0, 50, 100, 50, 0]^\circ\text{C}$ at nodes spaced by $\Delta x = 0.1\text{ m}$ ($i = 0, 1, 2, 3, 4$). Using $\Delta t = 2.5\text{ s}$:
> (a) Compute the mesh Fourier number $r$ and verify explicit FTCS stability.
> (b) Advance 2 steps ($t = 2.5\text{ s}$ and $t = 5.0\text{ s}$) with explicit FTCS.
> (c) Advance 1 step ($t = 2.5\text{ s}$) with Crank-Nicolson and compare the midpoint temperature.
>
> **Basis.** Three interior nodes ($u_1, u_2, u_3$) with homogeneous boundaries $u_0 = u_4 = 0^\circ\text{C}$.
>
> **Step 1: Compute $r$ and verify stability.**
> $$r = \frac{\kappa\,\Delta t}{(\Delta x)^2} = \frac{(0.001\text{ m}^2/\text{s})(2.5\text{ s})}{(0.1\text{ m})^2} = \frac{0.0025}{0.01} = 0.25$$
> Because $r = 0.25 \le 0.5$, explicit FTCS is stable.
>
> **Step 2: Explicit FTCS time steps ($u_i^{n+1} = 0.25 u_{i-1}^n + 0.50 u_i^n + 0.25 u_{i+1}^n$).**
> - **Step 1 ($t = 2.5\text{ s}$):**
> $$u_1^1 = 0.25(0) + 0.50(50) + 0.25(100) = 50.00^\circ\text{C}$$
> $$u_2^1 = 0.25(50) + 0.50(100) + 0.25(50) = 75.00^\circ\text{C}$$
> $$u_3^1 = 0.25(100) + 0.50(50) + 0.25(0) = 50.00^\circ\text{C}$$
> - **Step 2 ($t = 5.0\text{ s}$):**
> $$u_1^2 = 0.25(0) + 0.50(50) + 0.25(75) = 43.75^\circ\text{C}$$
> $$u_2^2 = 0.25(50) + 0.50(75) + 0.25(50) = 62.50^\circ\text{C}$$
> $$u_3^2 = 0.25(75) + 0.50(50) + 0.25(0) = 43.75^\circ\text{C}$$
>
> **Step 3: Crank-Nicolson single step ($t = 2.5\text{ s}$).**
> With $r/2 = 0.125$, $1 + r = 1.25$, and $1 - r = 0.75$, the tridiagonal system is:
> $$\begin{bmatrix} 1.25 & -0.125 & 0 \\ -0.125 & 1.25 & -0.125 \\ 0 & -0.125 & 1.25 \end{bmatrix} \begin{bmatrix} u_1^1 \\ u_2^1 \\ u_3^1 \end{bmatrix} = \begin{bmatrix} 0.125(0) + 0.75(50) + 0.125(100) \\ 0.125(50) + 0.75(100) + 0.125(50) \\ 0.125(100) + 0.75(50) + 0.125(0) \end{bmatrix} = \begin{bmatrix} 50.0 \\ 87.5 \\ 50.0 \end{bmatrix}$$
> By symmetry $u_1^1 = u_3^1$, which reduces the system to $1.25 u_1^1 - 0.125 u_2^1 = 50$ and $-0.25 u_1^1 + 1.25 u_2^1 = 87.5$. Substituting $u_1^1 = 40 + 0.1 u_2^1$ gives $1.225 u_2^1 = 97.5 \implies u_2^1 = 79.59^\circ\text{C}$ and $u_1^1 = u_3^1 = 47.96^\circ\text{C}$.
>
> > [!success] Answer
> > (a) $r = 0.25 \le 0.5$ (stable). (b) FTCS gives $[50.00,\; 75.00,\; 50.00]^\circ\text{C}$ at $t = 2.5\text{ s}$ and $[43.75,\; 62.50,\; 43.75]^\circ\text{C}$ at $t = 5.0\text{ s}$. (c) Crank-Nicolson gives $[47.96,\; 79.59,\; 47.96]^\circ\text{C}$ at $t = 2.5\text{ s}$.

## 8. Self-checks

> [!question]- 1. A period-$4$ function satisfies $f(x) = -2$ for $-2 < x < 0$ and $f(x) = 6$ for $0 < x < 2$. Without computing any integrals, what value does its Fourier series converge to at $x = 0$, $x = 1$, and $x = 2$, and what is its constant term $a_0/2$?
> > [!success]- Answer
> > At $x = 1$, $f$ is continuous, so the series converges to $6$. At $x = 0$ and $x = 2$, $f$ jumps between $-2$ and $6$, so by Dirichlet's theorem the series converges to the midpoint $\frac{1}{2}(-2 + 6) = 2$. The constant term $a_0/2$ is the average over one period: $\frac{1}{4}[(-2)(2) + (6)(2)] = 2$.

> [!question]- 2. Why does a periodic square-wave force of frequency $10\text{ Hz}$ cause large resonant vibration in a lightly damped machine whose natural frequency is $30\text{ Hz}$, even though $10\text{ Hz}$ is far from $30\text{ Hz}$?
> > [!success]- Answer
> > A square wave contains all odd harmonics ($f_n = n f_0$ for $n = 1, 3, 5, \dots$). Its third harmonic sits at $3 \times 10\text{ Hz} = 30\text{ Hz}$ with amplitude $4F_0/(3\pi)$. That harmonic matches the machine's natural frequency and drives resonance.

> [!question]- 3. A digital system has transfer function $H(z) = \dfrac{z}{z^2 - 1.5z + 0.56}$. Is this system BIBO stable, and does the Final Value Theorem apply to its unit-step response?
> > [!success]- Answer
> > Factoring the denominator gives $(z - 0.7)(z - 0.8)$, so the poles are at $z = 0.7$ and $z = 0.8$. Both lie strictly inside the unit circle $|z| < 1$, so the system is **BIBO stable**. Because $(1 - z^{-1})Y(z) = H(z)$ has all poles inside $|z| < 1$, the Final Value Theorem applies and gives $y[\infty] = H(1) = 1/(1 - 1.5 + 0.56) = 1/0.06 = 16.67$.

> [!question]- 4. Classify the Tricomi equation $y\,u_{xx} + u_{yy} = 0$ across the $xy$-plane.
> > [!success]- Answer
> > Here $A = y$, $B = 0$, $C = 1$, so $\Delta = B^2 - 4AC = -4y$. The PDE is **elliptic** in the upper half-plane ($y > 0$), **parabolic** along the $x$-axis ($y = 0$), and **hyperbolic** in the lower half-plane ($y < 0$). (This models transonic airflow transitioning across Mach 1.)

> [!question]- 5. A thin insulated metal bar of length $L$ has $u_x(0, t) = u_x(L, t) = 0$ and initial temperature $u(x, 0) = 100\sin(\pi x/L)$. What is the steady-state temperature as $t \to \infty$?
> > [!success]- Answer
> > Because both ends are insulated, no heat can escape. Every $n \ge 1$ cosine mode decays to zero, leaving only the $n = 0$ average temperature $a_0 = \frac{1}{L}\int_0^L 100\sin(\pi x/L)\,dx = \frac{200}{\pi} \approx 63.66^\circ\text{C}$ uniformly along the bar.

> [!question]- 6. If Newton-Raphson is applied to $f(x) = (x - 3)^2 = 0$, why does its convergence drop from quadratic ($p = 2$) to linear ($p = 1$)?
> > [!success]- Answer
> > At a double root $r = 3$, both $f(r) = 0$ and $f'(r) = 0$. The Newton iteration simplifies to $x_{k+1} = x_k - \frac{(x_k - 3)^2}{2(x_k - 3)} = \frac{x_k + 3}{2}$, which only halves the error at each step ($|e_{k+1}| = \frac{1}{2}|e_k|$), so convergence is linear.

> [!question]- 7. You halve the spatial grid size $\Delta x$ in an explicit FTCS 1D heat simulation that was running at its maximum stable time step $\Delta t_{\max}$. How must you change $\Delta t$ to maintain stability?
> > [!success]- Answer
> > Stability requires $\Delta t \le \frac{(\Delta x)^2}{2\kappa}$. Halving $\Delta x$ reduces $(\Delta x)^2$ by a factor of 4, so you must divide $\Delta t$ by **4** (requiring 4 times as many time steps, and 8 times the total work).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Fourier series coefficient or Dirichlet point-value lookup
- **Spot it:** Piecewise periodic function on $[-L, L]$ or $[0, 2L]$ asking for $a_0$, $a_n$, $b_n$, or the value the series converges to at a jump $x_0$.
- **3-Minute Steps:**
  1. Identify half-period $L = T/2$.
  2. Check symmetry first: even $\implies b_n = 0$; odd $\implies a_n = 0$.
  3. If asked for convergence at $x_0$, skip all integrals: compute $\frac{1}{2}[f(x_0^-) + f(x_0^+)]$.
  4. If asked for the DC/average term, compute $a_0/2 = \frac{1}{2L}\int_{-L}^L f(x)\,dx$ (just average area divided by period $2L$).
- **Traps & conventions:** Confusing $a_0$ with the constant term $a_0/2$; forgetting to wrap periodic boundaries when checking continuity at $x = \pm L$.
- **Sanity check:** For an even square wave between $0$ and $A$, $a_0/2$ must sit strictly between $0$ and $A$.

### Pattern 2: Continuous Fourier Transform, DFT, or Z-transform stability check
- **Spot it:** Impulse/exponential signal asking for $\hat{f}(\omega)$, a short 4-point sample vector $[x_0, x_1, x_2, x_3]$, or a discrete difference equation / transfer function $H(z)$.
- **3-Minute Steps:**
  1. For CFT: check the problem's normalization factor ($1$, $1/\sqrt{2\pi}$, or $f = \omega/2\pi$); apply time-shift ($e^{-i\omega t_0}$) or scaling ($\frac{1}{|a|}\hat{f}(\omega/a)$) rather than integrating from scratch.
  2. For 4-point DFT: use the exact twiddle powers $W_4^0 = 1$, $W_4^1 = -i$, $W_4^2 = -1$, $W_4^3 = i$.
  3. For Z-transform: convert $y[n-k] \to z^{-k}Y(z)$, multiply top and bottom by $z^m$, factor denominator to find poles, and check $|z_p| < 1$ for BIBO stability.
- **Traps & conventions:** Checking $\operatorname{Re}(z_p) < 0$ (the continuous $s$-plane rule!) instead of $|z_p| < 1$ (the discrete $z$-plane rule).
- **Sanity check:** For a real input sequence $x[n]$, $X[0] = \sum x[n]$ is always real, and $X[N-k] = \overline{X[k]}$.

### Pattern 3: Second-order PDE classification and separation-of-variables mode lookup
- **Spot it:** $A u_{xx} + B u_{xy} + C u_{yy} + \dots = 0$ asking for type (elliptic/parabolic/hyperbolic), or heat/wave/Laplace PDE with single-sine initial or boundary data.
- **3-Minute Steps:**
  1. Compute $\Delta = B^2 - 4AC$: $<0$ elliptic, $=0$ parabolic, $>0$ hyperbolic.
  2. For heat ($u_t = \kappa u_{xx}$) with zero ends: match $u(x,0) = \sum a_n \sin(n\pi x/L)$ and attach $e^{-(n\pi/L)^2\kappa t}$ to each mode.
  3. For wave ($u_{tt} = c^2 u_{xx}$) with fixed ends: natural frequency is $\omega_n = n\pi c / L$ and fundamental period is $T_1 = 2L/c$.
  4. For Laplace on a disk of radius $R$: expand boundary $f(\theta)$ in $\cos(n\theta), \sin(n\theta)$ and attach $(r/R)^n$; center value is always the boundary average $a_0/2$.
- **Traps & conventions:** Forgetting $C = 0$ in $u_t = \kappa u_{xx}$; confusing $c^2$ with $c$ in $u_{tt} = 9u_{xx}$ ($c = 3$, not $9$).
- **Sanity check:** Heat solutions must decay monotonically toward steady state; Laplace interior values must lie between the boundary min and max.

### Pattern 4: Root-finding (Bisection step count, Newton-Raphson, Secant)
- **Spot it:** "Find the root after 2 iterations of Newton-Raphson" or "How many Bisection steps for accuracy $\varepsilon$?"
- **3-Minute Steps:**
  1. Bisection step count: $n = \lceil \log_2((b - a)/\varepsilon) \rceil$.
  2. Newton-Raphson: compute $f(x_k)$ and $f'(x_k)$ cleanly, then $x_{k+1} = x_k - f(x_k)/f'(x_k)$.
  3. Secant: replace $f'(x_k)$ by $[f(x_k) - f(x_{k-1})]/(x_k - x_{k-1})$.
- **Traps & conventions:** Calculator in degree mode when $f(x)$ contains $\sin x$ or $\cos x$ (calculus derivatives require **radians**!); forgetting to round $\log_2$ **up** to the next integer for Bisection.
- **Sanity check:** Plug the final $x_k$ back into $f(x)$; $|f(x_k)|$ should shrink rapidly toward zero.

### Pattern 5: Numerical integration (Trapezoidal, Simpson's 1/3, Gauss-Legendre)
- **Spot it:** Tabulated $(x_i, y_i)$ pairs or a non-elementary integral $\int_a^b f(x)\,dx$ with a stated panel count $n$.
- **3-Minute Steps:**
  1. Compute $h = (b - a)/n$ and list $y_0, y_1, \dots, y_n$.
  2. Trapezoidal weights: $1, 2, 2, \dots, 2, 1$ multiplied by $h/2$.
  3. Simpson's 1/3 weights (even $n$ only): $1, 4, 2, 4, \dots, 4, 1$ multiplied by $h/3$.
  4. 2-point Gauss-Legendre: map $x = \frac{b+a}{2} + \frac{b-a}{2}t$, multiply sum $f(x(-1/\sqrt{3})) + f(x(+1/\sqrt{3}))$ by $\frac{b-a}{2}$.
- **Traps & conventions:** Counting data points instead of panels ($5$ points $= 4$ panels); using Simpson's 1/3 with odd $n$; forgetting the Jacobian factor $(b-a)/2$ in Gauss-Legendre.
- **Sanity check:** Compare against a quick rectangle estimate $(b - a) \times y_{\text{mid}}$.

### Pattern 6: Finite-difference PDE nodal temperature or stability step limit
- **Spot it:** Square plate with 1 to 4 interior nodes, or 1D transient conduction asking for $\Delta t_{\max}$ or one explicit step.
- **3-Minute Steps:**
  1. Elliptic 5-point Laplace: each interior node equals the average of its 4 orthogonal neighbors.
  2. Explicit 1D heat (FTCS): check $r = \kappa\Delta t/(\Delta x)^2 \le 0.5$ (so $\Delta t_{\max} = (\Delta x)^2 / (2\kappa)$); update $u_i^{n+1} = r u_{i-1}^n + (1 - 2r)u_i^n + r u_{i+1}^n$.
  3. Explicit 1D wave: check CFL $C = c\Delta t/\Delta x \le 1$ (so $\Delta t_{\max} = \Delta x / c$).
- **Traps & conventions:** Mixing mm and m between $\Delta x$ and $\kappa$; applying 1D limit $r \le 1/2$ to a 2D explicit grid (which requires $r \le 1/4$).
- **Sanity check:** In stable FTCS with $r \le 0.5$, the weights $r, (1-2r), r$ are all non-negative and sum to $1$, so $u_i^{n+1}$ cannot exceed the max or drop below the min of its neighbors.

## Appendix A. Formula sheet

### Fourier series and transforms
| Quantity / Relation | Formula | Notes / Units |
|---|---|---|
| Real Fourier series (period $2L$) | $f(x) \sim \dfrac{a_0}{2} + \sum_{n=1}^{\infty}\!\left[a_n\cos\!\left(\dfrac{n\pi x}{L}\right) + b_n\sin\!\left(\dfrac{n\pi x}{L}\right)\right]$ | $L = T/2$ |
| Euler-Fourier coefficients | $a_n = \dfrac{1}{L}\int_{-L}^L f(x)\cos\!\left(\dfrac{n\pi x}{L}\right)dx$, $\; b_n = \dfrac{1}{L}\int_{-L}^L f(x)\sin\!\left(\dfrac{n\pi x}{L}\right)dx$ | $a_0$ uses $n = 0$ |
| Complex Fourier series | $f(x) \sim \sum_{n=-\infty}^{\infty} c_n e^{in\pi x/L}$, $\; c_n = \dfrac{1}{2L}\int_{-L}^L f(x)e^{-in\pi x/L}\,dx$ | $c_n = \frac{1}{2}(a_n - ib_n)$ |
| Parseval's identity (series) | $\dfrac{1}{2L}\int_{-L}^L |f(x)|^2\,dx = \sum_{n=-\infty}^{\infty} |c_n|^2 = \left(\dfrac{a_0}{2}\right)^2 + \dfrac{1}{2}\sum_{n=1}^{\infty}(a_n^2 + b_n^2)$ | Average signal power |
| Continuous Fourier Transform | $\hat{f}(\omega) = \int_{-\infty}^{\infty} f(t)e^{-i\omega t}\,dt$, $\; f(t) = \dfrac{1}{2\pi}\int_{-\infty}^{\infty} \hat{f}(\omega)e^{i\omega t}\,d\omega$ | Non-unitary $\omega$ convention |
| Discrete Fourier Transform (DFT) | $X[k] = \sum_{n=0}^{N-1} x[n]e^{-i2\pi kn/N}$, $\; x[n] = \dfrac{1}{N}\sum_{k=0}^{N-1} X[k]e^{i2\pi kn/N}$ | FFT cost: $O(N\log_2 N)$ |
| Unilateral Z-transform | $X(z) = \sum_{n=0}^{\infty} x[n]z^{-n}$ | BIBO stable iff all $|z_p| < 1$ |

### Partial differential equations
| Equation / Method | Formula | Notes |
|---|---|---|
| 2nd-order PDE discriminant | $\Delta = B^2 - 4AC$ for $Au_{xx} + Bu_{xy} + Cu_{yy} + \dots = 0$ | $<0$ elliptic, $=0$ parabolic, $>0$ hyperbolic |
| 1D Heat (zero ends) | $u(x,t) = \sum_{n=1}^{\infty} a_n e^{-(n\pi/L)^2\kappa t}\sin(n\pi x/L)$ | $\kappa = k/(\rho c_p)$ ($\text{m}^2/\text{s}$) |
| 1D Heat (insulated ends) | $u(x,t) = a_0 + \sum_{n=1}^{\infty} a_n e^{-(n\pi/L)^2\kappa t}\cos(n\pi x/L)$ | $a_0 = \frac{1}{L}\int_0^L f(x)\,dx$ |
| 1D Wave (fixed ends) | $u(x,t) = \sum_{n=1}^{\infty}\!\left[a_n\cos\!\left(\dfrac{n\pi ct}{L}\right) + b_n\sin\!\left(\dfrac{n\pi ct}{L}\right)\right]\sin\!\left(\dfrac{n\pi x}{L}\right)$ | $c = \sqrt{T_0/\rho}$, $T_1 = 2L/c$ |
| D'Alembert's formula | $u(x,t) = \dfrac{1}{2}[f(x-ct) + f(x+ct)] + \dfrac{1}{2c}\int_{x-ct}^{x+ct} g(s)\,ds$ | Infinite string |
| Laplace on disk ($r \le R$) | $u(r,\theta) = \dfrac{a_0}{2} + \sum_{n=1}^{\infty}\left(\dfrac{r}{R}\right)^n(a_n\cos n\theta + b_n\sin n\theta)$ | $u(0,\theta) = a_0/2$ |

### Numerical methods and finite differences
| Method | Formula | Order / Stability |
|---|---|---|
| Bisection step bound | $n \ge \left\lceil\log_2\!\left(\dfrac{b - a}{\varepsilon}\right)\right\rceil$ | Order $1$ (linear) |
| Newton-Raphson | $x_{k+1} = x_k - \dfrac{f(x_k)}{f'(x_k)}$ | Order $2$ (simple root) |
| Secant Method | $x_{k+1} = x_k - \dfrac{f(x_k)(x_k - x_{k-1})}{f(x_k) - f(x_{k-1})}$ | Order $\phi \approx 1.618$ |
| Central differences | $f'(x) \approx \dfrac{f(x+h)-f(x-h)}{2h}$, $\; f''(x) \approx \dfrac{f(x+h)-2f(x)+f(x-h)}{h^2}$ | $O(h^2)$ |
| Richardson / Romberg | $R = \dfrac{4 I(h/2) - I(h)}{3}$ | Upgrades $O(h^2) \to O(h^4)$ |
| Composite Trapezoidal | $I_T = \dfrac{h}{2}\!\left[y_0 + 2\sum_{i=1}^{n-1} y_i + y_n\right]$ | $O(h^2)$, any $n \ge 1$ |
| Composite Simpson's 1/3 | $I_{S1/3} = \dfrac{h}{3}\!\left[y_0 + 4\sum_{\text{odd}} y_i + 2\sum_{\text{even}} y_i + y_n\right]$ | $O(h^4)$, even $n$ only |
| 2-pt Gauss-Legendre | $\int_a^b f(x)\,dx \approx \dfrac{b-a}{2}\!\left[f\!\left(\dfrac{b+a}{2} - \dfrac{b-a}{2\sqrt{3}}\right) + f\!\left(\dfrac{b+a}{2} + \dfrac{b-a}{2\sqrt{3}}\right)\right]$ | Exact up to degree $3$ |
| 5-point Laplace FDM | $T_{i,j} = \dfrac{1}{4}(T_{i+1,j} + T_{i-1,j} + T_{i,j+1} + T_{i,j-1})$ | $O(h^2)$, Liebmann |
| Explicit FTCS (1D Heat) | $u_i^{n+1} = r u_{i-1}^n + (1 - 2r)u_i^n + r u_{i+1}^n$, $\; r = \dfrac{\kappa\Delta t}{(\Delta x)^2}$ | Stable iff $r \le 1/2$ |
| Crank-Nicolson (1D Heat) | $-\dfrac{r}{2}u_{i-1}^{n+1} + (1+r)u_i^{n+1} - \dfrac{r}{2}u_{i+1}^{n+1} = \dfrac{r}{2}u_{i-1}^n + (1-r)u_i^n + \dfrac{r}{2}u_{i+1}^n$ | Unconditionally stable, $O(\Delta t^2, \Delta x^2)$ |
| Explicit 1D Wave CFL | $C = \dfrac{c\,\Delta t}{\Delta x} \le 1$ | Necessary & sufficient in 1D |

## Appendix B. Board traps

1. **Factor of $1/2$ on $a_0$:** The constant term in the real Fourier series is $a_0/2$, not $a_0$. Some textbooks (such as Kohler & Johnson Sec. 9.4 for cosine series) absorb the $1/2$ into the definition of $a_0$ as $\frac{1}{L}\int_0^L f(x)\,dx$ instead of $\frac{2}{L}\int_0^L f(x)\,dx$.[^a0-conv] Always check whether the series header writes $a_0$ or $a_0/2$.
2. **Continuous Fourier Transform $2\pi$ placement:** Non-unitary angular ($\omega$), unitary ($1/\sqrt{2\pi}$), and cyclic ($f$) definitions scale $\hat{f}(\omega)$ differently. Match the convention stated in the problem.
3. **Aliasing vs. Nyquist rate:** Sampling at $f_s = 1.5 f_{\max}$ does not simply lose high frequencies; it folds them down into false lower frequencies (aliasing). Always enforce $f_s > 2 f_{\max}$.
4. **$z$-plane vs. $s$-plane stability:** Continuous Laplace poles must satisfy $\operatorname{Re}(s) < 0$ (left half-plane), whereas discrete Z-transform poles must satisfy $|z| < 1$ (inside the unit circle). A pole at $z = -0.8$ is stable; a pole at $z = -1.2$ is unstable.
5. **Forgetting $C = 0$ in parabolic PDEs:** In $u_t = \kappa u_{xx}$, there is no $u_{tt}$ term, so $C = 0$ and $B^2 - 4AC = 0$ (parabolic). Never confuse $u_t$ with $u_{tt}$.
6. **Using $c^2$ instead of $c$ in the wave equation:** In $u_{tt} = 9 u_{xx}$, the wave speed is $c = \sqrt{9} = 3$, not $9$. Every frequency $\omega_n = n\pi c/L$ and period $T_1 = 2L/c$ uses $c$.
7. **Forgetting the $n = 0$ eigenvalue for insulated ends:** Zero Dirichlet ends ($u = 0$) have no $n = 0$ mode because $\sin(0) = 0$. Insulated Neumann ends ($u_x = 0$) *do* include $n = 0$ ($\cos 0 = 1$), which represents the conserved average temperature.
8. **Degree mode in Newton-Raphson:** Trigonometric derivatives ($\frac{d}{dx}\sin x = \cos x$) hold only in **radians**. Leaving a calculator in DEG mode ruins every Newton or Secant step on transcendental equations.
9. **Counting points instead of panels in Simpson's 1/3:** Five tabulated data points define $n = 4$ panels (even, valid for Simpson's 1/3); four data points define $n = 3$ panels (odd, requires Simpson's 3/8).
10. **Gauss-Legendre interval mapping:** Standard Gauss-Legendre nodes $\pm 1/\sqrt{3}$ apply on $[-1, 1]$. On $[a, b]$, you must transform $x(t)$ *and* multiply the weighted sum by the Jacobian $(b - a)/2$.
11. **Unit mismatch in the mesh Fourier number $r$:** Thermal diffusivity $\kappa$ is usually in $\text{m}^2/\text{s}$ while node spacing $\Delta x$ is given in mm or cm. Convert $\Delta x$ to meters before computing $r = \kappa\Delta t / (\Delta x)^2$.
12. **1D vs. 2D explicit heat stability bound:** The explicit FTCS bound is $r \le 1/2$ in 1D, but tightens to $r \le 1/4$ in 2D and $r \le 1/6$ in 3D.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)
| Book pages (PDF pages) | Chapter / Section | Pack section |
|---|---|---|
| pp. 565–588 (PDF pp. 582–605) | Sec. 9.1–9.3: Heat flow in a thin bar, separation of variables, series solutions | Sections 3.3, 4.1 |
| pp. 589–599 (PDF pp. 606–616) | Sec. 9.4: Orthogonality, sine/cosine series, Examples 1 and 2 | Sections 1.1, 4.1 (Worked Example 6) |
| pp. 600–616 (PDF pp. 617–633) | Sec. 9.5: Fourier series, even/odd symmetry, Dirichlet theorem, Gibbs phenomenon, Example 3 | Sections 1.1–1.4 (Worked Examples 1 and 2) |
| pp. 616–628 (PDF pp. 633–645) | Sec. 9.6: The wave equation, vibrating string, Example 1 | Section 4.2 (Worked Example 7) |
| pp. 628–640 (PDF pp. 645–657) | Sec. 9.7: Laplace's equation in rectangles and circular disks, Examples 1 and 2 | Section 4.3 (Worked Example 8) |
| pp. 641–654 (PDF pp. 658–671) | Sec. 9.8: Higher-dimensional problems and nonhomogeneous steady-state splitting | Sections 4.1, 4.2 |
| pp. 659–676 (PDF pp. 676–693) | Ch. 10, Sec. 10.1–10.4: First-order PDEs and the method of characteristics, Example 2 | Section 3.2 (Worked Example 5) |

### Holman, *Heat Transfer* (10th ed., 2009)
| Book pages (PDF pages) | Chapter / Section | Pack section |
|---|---|---|
| pp. 77–102 (PDF pp. 102–127) | Sec. 3-2, 3-5, 3-7: 2D steady conduction, 5-point numerical stencil, Gauss-Seidel iteration | Sections 5.3, 7.1 (Worked Example 13) |
| pp. 168–173 (PDF pp. 193–198) | Sec. 4-6: Transient numerical method and explicit Fourier stability criterion | Section 7.2 (Worked Example 14) |

### Supplementary collegiate references
| Source | Coverage | Pack section |
|---|---|---|
| Kreyszig, *Advanced Engineering Mathematics*; Oppenheim, *Signals & Systems* | Continuous Fourier Transform conventions, DFT/FFT complexity, unilateral Z-transform and ROC | Section 2 (Worked Examples 3 and 4) |
| Chapra & Canale, *Numerical Methods for Engineers* | Floating-point error, conditioning, root-finding, LU/Thomas/Power Method, interpolation, splines, quadrature, Crank-Nicolson, CFL | Sections 5, 6, 7.2 (Worked Examples 9, 10, 11, 12) |

### Figure inventory (`Images/`)
| Figure file | Pack section | Basis / description |
|---|---|---|
| `advmath-fouriernum-01-gibbs-convergence.webp` | Section 1.2 | Square-wave Fourier partial sums ($S_1, S_5, S_{15}$), midpoint convergence, ~9% Gibbs overshoot, and two-sided spectrum $|c_n|$ |
| `advmath-fouriernum-02-fourier-z-domain.webp` | Section 2.2 | CFT Lorentzian scaling ($a=1$ vs. $a=2$) and Z-plane pole-zero/ROC plot for Worked Example 4 |
| `advmath-fouriernum-03-characteristics-pde.webp` | Section 3.2 | Characteristic lines for linear advection and hyperbolic curves $x = \tau/(t+1)$ for Worked Example 5 |
| `advmath-fouriernum-04-heat-wave-laplace.webp` | Section 4.3 | 3-panel plot of 1D heat decay (Ex. 6), 1D string vibration (Ex. 7), and 2D Laplace disk contours (Ex. 8) |
| `advmath-fouriernum-05-root-convergence.webp` | Section 5.2 | Semilog convergence error $|x_k - r|$ for Bisection, Secant, and Newton-Raphson on Worked Example 9 |
| `advmath-fouriernum-06-quadrature-error.webp` | Section 6.2 | Log-log error vs. step size $h$ for Forward/Central differences and Trapezoidal/Simpson's 1/3 quadrature (Ex. 12) |
| `advmath-fouriernum-07-fdm-stencils-stability.webp` | Section 7.2 | 5-point Laplace and FTCS computational stencils plus stable ($r=0.25$) vs. unstable ($r=0.65$) midpoint temperature |

[^a0-conv]: In Section 9.4 (p. 595), Kohler and Johnson write the half-range cosine series as $\sum_{n=0}^{\infty} a_n \cos(n\pi x/L)$ with $a_0 = \frac{1}{L}\int_0^L f(x)\,dx$, whereas in Section 9.5 (p. 602) they write the full Fourier series with $a_0/2$ and $a_0 = \frac{1}{L}\int_{-L}^L f(x)\,dx$. Both give the identical constant term equal to the mean value of $f(x)$.
