---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: General Mathematics
semester: 1st Year - 1st Semester
topic: "Algebra & equations"
subtopic: ["Word problems", "Equations, roots & polynomials", "Numbers & number theory", "Ratio, proportion & variation", "Logarithms & exponents", "Binomial expansion", "Axioms, laws & mathematical terms", "Sets, intervals & inequalities", "Approximation, errors & significant figures"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 1 (pp. 1-44; PDF pp. 12-33)"
tags:
  - General-Mathematics
  - Algebra-and-equations
  - MESL
---

# Algebra and Equations

> [!abstract] Overview
> - **Section 1** covers real-number axioms, number theory, significant figures, exponents, logarithms, infinite power towers, polynomial theorems, binomial expansion, quadratic/cubic/quartic equations, linear and homogeneous systems, and partial fraction decomposition.
> - **Section 2** covers set operations, Venn diagrams, interval notation, inequality rules, piecewise domain/range, proportion laws, and variation.
> - **Section 3** works the board word-problem families in full: age, work and man-hours, mixtures, clock hands, uniform motion with delays, harmonic-mean speed, investment/discount, digits, fractions, and Diophantine equations.
> - **Section 4** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C. Progressions (book pp. 11–14) belong to Pack 2, and Permutations and Combinations (book pp. 14–16) belong to Engineering Data Analysis.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 1: Algebra (book pp. 1–44; PDF pp. 12–33), cited throughout by book page and PDF page.
**How to read this pack.** Read Section 1 and Section 2 for governing definitions, sign conventions, and algebraic decompositions, then study Section 3 by problem family so you recognize the setup equation of each word problem immediately.
**Assumed background.** Elementary arithmetic and basic coordinate graphing; see [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/General Mathematics/M1A.0 Course Overview]] and [[Algebra & equations]] for the subject topic map.

---

## 1. Numbers, exponents, logarithms, and polynomial equations

### 1.1 Mathematical terms, axioms, number theory, and significant figures

> [!info] Mathematical Reasoning Terms
> An **axiom** (or **postulate**) is an unproved statement accepted as true as the starting point for deduction. A **theorem** is a statement proved from axioms and earlier theorems. A **lemma** is an auxiliary theorem proved to help prove a larger theorem, and a **corollary** is a result that follows directly from a proved theorem. A **hypothesis** is the assumed ("if") clause of a conditional statement.
>
> *(Standard mathematical logic definitions)*

> [!info] Identity vs. Conditional Equation
> An **identity** is an equation satisfied by all values of the variable for which both sides are defined (for example, $(x + y)^2 = x^2 + 2xy + y^2$). A **conditional equation** holds only for specific values of the variable (for example, $2x - 6 = 0$, satisfied only at $x = 3$).
>
> *(Standard algebraic classification)*

Algebraic manipulation rests on the ten field axioms of real numbers under addition and multiplication *(Capote & Mandawe, book p. 1; PDF p. 12)*.

| Property | Addition Form | Multiplication Form | Restriction |
|---|---|---|---|
| Commutative | $a + b = b + a$ | $ab = ba$ | None |
| Associative | $a + (b + c) = (a + b) + c$ | $a(bc) = (ab)c$ | None |
| Distributive (Left / Right) | $a(b + c) = ab + ac$ | $(a + b)c = ac + bc$ | None |
| Identity | $a + 0 = a$ | $a(1) = a$ | $0$ additive, $1$ multiplicative |
| Inverse | $a + (-a) = 0$ | $a(1/a) = 1$ | $a \ne 0$ for reciprocal |

*(Capote & Mandawe, book p. 1; PDF p. 12)*

Numbers form nested sets inside the **complex numbers** $\mathbb{C} = \{a + bi \mid a, b \in \mathbb{R},\ i = \sqrt{-1}\}$ *(Capote & Mandawe, book p. 2; PDF p. 12)*.

| Set | Definition | Examples |
|---|---|---|
| **Imaginary / Non-real complex** | $a + bi$ with $b \ne 0$ (pure imaginary if $a = 0$) | $3i,\ 2 - 5i$ |
| **Real numbers ($\mathbb{R}$)** | $a + bi$ with $b = 0$; union of rationals and irrationals | $-4,\ 0,\ \frac{3}{7},\ \pi$ |
| **Irrational numbers** | Non-terminating, non-repeating decimals; cannot be written as $p/q$ | $\sqrt{2},\ \pi,\ e$ |
| **Rational numbers ($\mathbb{Q}$)** | Ratios $p/q$ ($p, q \in \mathbb{Z},\ q \ne 0$); terminating or repeating decimals | $-\frac{5}{2},\ 0.75,\ 0.\overline{3},\ 8$ |
| **Integers ($\mathbb{Z}$)** | $\{\dots, -2, -1, 0, 1, 2, \dots\}$ | $-3,\ 0,\ 12$ |
| **Natural numbers ($\mathbb{N}$)** | Positive counting integers $\{1, 2, 3, \dots\}$ (some texts include $0$) | $1,\ 2,\ 3,\ \dots$ |

*(Capote & Mandawe, book p. 2; PDF p. 12, corrected)*[^prime-tree]

> [!info] Prime, Composite, and Square-Free Integers
> A **prime number** is an integer greater than $1$ whose only positive divisors are $1$ and itself ($2, 3, 5, 7, 11, \dots$). A **composite number** is an integer greater than $1$ that has a positive divisor other than $1$ and itself ($4, 6, 8, 9, \dots$). The integer $1$ is neither prime nor composite. A **square-free integer** is a positive integer divisible by no perfect square greater than $1$ (for example, $30 = 2 \cdot 3 \cdot 5$ is square-free, whereas $12 = 2^2 \cdot 3$ is not).
>
> *(Standard number theory definitions)*

> [!tip] Quick fact
> - **$2$ is the only even prime number**; every other prime is odd, and **$1$ is neither prime nor composite**.
> - **Greatest Common Factor (GCF / GCD)** of two or more integers is the product of all common prime factors raised to their **smallest** exponent in the factorizations. **Least Common Multiple (LCM)** is the product of all prime factors raised to their **largest** exponent, and for two positive integers $a$ and $b$, $\text{GCF}(a,b) \times \text{LCM}(a,b) = ab$.
> - **Lowest common factor (LCF)** of two integers that share a divisor greater than $1$ is **the smallest common factor greater than $1$** when $1$ is excluded in board MCQs (for $10$ and $32$, common factors are $1$ and $2$, so board MCQs key $2$ when $1$ is omitted from the choices). *(Capote & Mandawe, book pp. 5–7; PDF pp. 14–15)*

> [!example] Worked Example 1. GCF and LCM by Prime Factorization (Capote & Mandawe, book p. 6)
> Find the Greatest Common Factor (GCF) and Least Common Multiple (LCM) of $108$ and $60$.
>
> **Basis.** Express each integer in canonical prime-power form. *(Note: the source diagram misprints the top circle of $108$ as `10`.)*[^gcf-tree]
>
> **Step 1. Write the prime factorizations.**
> $$108 = 2^2 \times 3^3$$
> $$60 = 2^2 \times 3^1 \times 5^1$$
>
> **Step 2. Take the minimum exponent on each shared prime for GCF.**
> $$\text{GCF}(108, 60) = 2^{\min(2,2)} \times 3^{\min(3,1)} = 2^2 \times 3 = 12$$
>
> **Step 3. Take the maximum exponent on every prime present for LCM.**
> $$\text{LCM}(108, 60) = 2^2 \times 3^3 \times 5^1 = 4 \times 27 \times 5 = 540$$
>
> **Check.** $\text{GCF} \times \text{LCM} = 12 \times 540 = 6480$, and $108 \times 60 = 6480$.
>
> > [!success] Answer
> > $\text{GCF} = 12$, $\text{LCM} = 540$

> [!info] Significant Figures and Approximation Errors
> **Significant figures** are the meaningful digits in a measured or rounded value:
> 1. All nonzero digits are significant ($24.7$ has $3$).
> 2. Zeros between nonzero digits are significant ($1004$ has $4$).
> 3. Leading zeros to the left of the first nonzero digit are **not** significant ($0.0052$ has $2$).
> 4. Trailing zeros **after a decimal point** are significant ($12.40$ has $4$); trailing zeros in a whole number without a decimal point ($4500$) are ambiguous unless written in scientific notation ($4.50 \times 10^3$ has $3$).
>
> For a true value $x_{\text{true}}$ and an approximate value $x_{\text{approx}}$:
> $$\varepsilon_a = |x_{\text{true}} - x_{\text{approx}}|, \qquad \varepsilon_r = \frac{|x_{\text{true}} - x_{\text{approx}}|}{|x_{\text{true}}|}, \qquad \%\text{Error} = \varepsilon_r \times 100\%$$
>
> *(Standard engineering metrology and numerical error definitions)*

> [!example] Worked Example 2. Significant Figures and Percentage Error
> A shaft diameter is measured as $12.40\text{ cm}$ against a reference gauge length of $12.45\text{ cm}$. State the number of significant figures in the measurement and compute the absolute and percentage errors.
>
> **Basis.** Count digits using the trailing-zero decimal rule and divide absolute error by the true reference value.
>
> **Step 1. Count significant figures.**
> $12.40$ has $4$ significant figures because the trailing zero lies after the decimal point.
>
> **Step 2. Compute absolute error.**
> $$\varepsilon_a = |12.45\text{ cm} - 12.40\text{ cm}| = 0.05\text{ cm}$$
>
> **Step 3. Compute percentage error.**
> $$\%\text{Error} = \frac{0.05\text{ cm}}{12.45\text{ cm}} \times 100\% = 0.4016\% \approx 0.40\%$$
>
> > [!success] Answer
> > $4$ significant figures; $\varepsilon_a = 0.05\text{ cm}$; $\%\text{Error} = 0.40\%$

---

### 1.2 Exponents, radicals, and logarithms

The laws of exponents and radicals govern algebraic simplification across powers, roots, and logarithms *(Capote & Mandawe, book p. 3; PDF p. 13)*.

| Law | Exponent Form | Radical Form ($m, n \in \mathbb{Z}^+$) | Domain / Condition |
|---|---|---|---|
| Product | $x^m x^n = x^{m+n}$ | $\sqrt[n]{x}\sqrt[n]{y} = \sqrt[n]{xy}$ | $x, y > 0$ when $n$ even |
| Quotient | $\frac{x^m}{x^n} = x^{m-n}$ | $\frac{\sqrt[n]{x}}{\sqrt[n]{y}} = \sqrt[n]{\frac{x}{y}}$ | $x \ne 0,\ y \ne 0$ |
| Power of power | $(x^m)^n = x^{mn}$ | $\sqrt[n]{\sqrt[m]{x}} = \sqrt[mn]{x} = x^{1/(mn)}$ | $x \ge 0$ when $mn$ even |
| Fractional exponent | $x^{m/n} = \sqrt[n]{x^m}$ | $\sqrt[n]{x^n} = x\ (n\text{ odd}),\ |x|\ (n\text{ even})$ | Real-valued convention[^even-radical] |
| Zero & negative | $x^0 = 1,\ x^{-m} = \frac{1}{x^m}$ | $x^{-1/n} = \frac{1}{\sqrt[n]{x}}$ | $x \ne 0$ |
| Nested / mixed roots | $\sqrt[n]{x\sqrt[m]{x}} = x^{(m+1)/(mn)}$ | $\sqrt[n]{x}\sqrt[m]{x} = x^{(m+n)/(mn)}$ | $x > 0$ |

*(Capote & Mandawe, book p. 3; PDF p. 13)*

> [!info] Logarithm, Characteristic, and Mantissa
> The **logarithm** $y = \log_b x$ is the inverse of the exponential $b^y = x$ for base $b > 0,\ b \ne 1$, and argument $x > 0$. In common logarithms ($\log_{10} x$), writing $x$ in scientific notation $x = M \times 10^c$ ($1 \le M < 10$, $c \in \mathbb{Z}$) gives $\log_{10} x = c + \log_{10} M$, where the integer $c$ is the **characteristic** and the nonnegative fractional part $\log_{10} M \in [0, 1)$ is the **mantissa**.
>
> *(Standard logarithmic definitions)*

> [!tip] Quick fact
> - **Logarithm rules:** $\log_b(xy) = \log_b x + \log_b y$; $\log_b(x/y) = \log_b x - \log_b y$; $\log_b(x^k) = k \log_b x$; change of base $\log_b x = \frac{\ln x}{\ln b} = \frac{\log_{10} x}{\log_{10} b}$.
> - **Negative-argument logarithms:** in the real domain, $\log_b x$ is undefined for $x \le 0$; in the complex domain, $\ln(-N) = \ln N + i\pi$ (a **complex number**).
> - **Characteristic shortcut:** the characteristic of $\log_{10} x$ equals the exponent of $10$ when $x$ is written in scientific notation.

> [!example] Worked Example 3. Logarithmic Equation with Domain Filtering
> Solve for $x$: $\log_2 x + \log_2(x - 2) = 3$.
>
> **Basis.** Combine logarithms of the same base, convert to exponential form, and test every candidate root against the domain $x > 0$ and $x - 2 > 0$ (so $x > 2$).
>
> **Step 1. Combine the logarithms.**
> $$\log_2\big[x(x - 2)\big] = 3$$
>
> **Step 2. Rewrite in exponential form and solve the quadratic.**
> $$x(x - 2) = 2^3 = 8$$
> $$x^2 - 2x - 8 = 0 \implies (x - 4)(x + 2) = 0$$
> $$x = 4 \quad \text{or} \quad x = -2$$
>
> **Step 3. Check the logarithm domain ($x > 2$).**
> At $x = -2$, $\log_2(-2)$ and $\log_2(-4)$ are undefined in $\mathbb{R}$, so $x = -2$ is extraneous. At $x = 4$, $\log_2(4) + \log_2(2) = 2 + 1 = 3$.
>
> > [!success] Answer
> > $x = 4$

> [!warning] Authority and Convention Flag: Infinite Power Towers
> On Philippine engineering board exams, the infinite power tower equation $x^{x^{x^{\dots}}} = k$ is solved formally by substituting $k$ for the infinite exponent above the base $x$: $x^k = k \implies x = k^{1/k}$. For $k = 10$, this gives $x = 10^{1/10} \approx 1.258925$.
>
> Mathematically, Euler proved that the real infinite power tower $x^{x^{x^{\dots}}}$ converges **only** for $e^{-e} \le x \le e^{1/e}$ ($0.06599 \le x \le 1.44467$), and its convergent limit $L$ satisfies $e^{-1} \le L \le e \approx 2.71828$. Because $10 > e$, $x = 10^{1/10} \approx 1.258925$ actually converges to the **smaller** fixed point $L_1 \approx 1.371289$ of $x^L = L$, while $L_2 = 10$ is an unstable fixed point.[^power-tower] On the board exam, compute $x = k^{1/k}$ when the stem specifies an infinite tower, and read the exponent grouping carefully so you do not confuse infinite $x^{x^{x^{\dots}}} = 10$ with finite $x^{(x^x)} = 10$.

> [!example] Worked Example 4. Infinite Power Tower vs. Finite Three-Term Tower
> Compare the solutions for $x > 0$ of: (a) the infinite power tower $x^{x^{x^{\dots}}} = 10$ (board convention), and (b) the finite tower $x^{(x^x)} = 10$.
>
> **Basis.** Use the board self-substitution $x^k = k$ for part (a), and numerical bracketing/Newton iteration for part (b).
>
> **Step 1. Solve the infinite power tower under the board convention.**
> Replace the infinite tower exponent above the base $x$ with $10$:
> $$x^{10} = 10$$
> $$x = 10^{1/10} = 1.258925$$
>
> **Step 2. Solve the finite tower $x^{(x^x)} = 10$.**
> Test $x = 1.9$: $1.9^{1.9^{1.9}} = 1.9^{3.3854} \approx 8.80 < 10$.
> Test $x = 1.95$: $1.95^{1.95^{1.95}} = 1.95^{3.6793} \approx 11.67 > 10$.
> Refining by bisection gives $x = 1.923584$, where $1.923584^{1.923584^{1.923584}} = 10.0000$.
>
> > [!success] Answer
> > (a) Infinite tower (board convention): $x = 1.258925$; (b) Finite tower $x^{(x^x)} = 10$: $x = 1.923584$

> [!example] Worked Example 5. Radical Equation with an Extraneous Root
> Solve for $x$: $\sqrt{20 - x} = x$.
>
> **Basis.** By convention, $\sqrt{\cdot}$ denotes the **principal (nonnegative) square root**, so any solution must satisfy $x \ge 0$ and $20 - x \ge 0$.
>
> **Step 1. Square both sides and collect terms.**
> $$20 - x = x^2 \implies x^2 + x - 20 = 0$$
>
> **Step 2. Factor the quadratic.**
> $$(x - 4)(x + 5) = 0 \implies x = 4 \quad \text{or} \quad x = -5$$
>
> **Step 3. Check against the principal-root condition $x \ge 0$.**
> At $x = -5$, the left side is $\sqrt{25} = +5 \ne -5$, so $x = -5$ is extraneous. At $x = 4$, $\sqrt{20 - 4} = \sqrt{16} = 4$.
>
> > [!success] Answer
> > $x = 4$ only

---

### 1.3 Special products, factoring, and polynomial theorems

Standard algebraic identities turn multi-term expansions and polynomial divisions into one-line substitutions *(Capote & Mandawe, book pp. 3–5; PDF pp. 13–14)*.

| Identity Type | Formula |
|---|---|
| Difference of squares | $x^2 - y^2 = (x - y)(x + y)$ |
| Perfect square trinomial | $(x \pm y)^2 = x^2 \pm 2xy + y^2$ |
| Binomial cube | $(x \pm y)^3 = x^3 \pm 3x^2y + 3xy^2 \pm y^3$ |
| Sum / difference of cubes | $x^3 \pm y^3 = (x \pm y)(x^2 \mp xy + y^2)$ |
| Sum / difference of 5th powers | $x^5 \pm y^5 = (x \pm y)(x^4 \mp x^3y + x^2y^2 \mp xy^3 + y^4)$ |
| Sophie Germain identity | $x^4 + 4y^4 = (x^2 + 2xy + 2y^2)(x^2 - 2xy + 2y^2)$ |
| Quartic trinomial | $x^4 + x^2y^2 + y^4 = (x^2 + xy + y^2)(x^2 - xy + y^2)$ |
| Four-term square | $(x + y + z + w)^2 = x^2 + y^2 + z^2 + w^2 + 2(xy + xz + xw + yz + yw + zw)$ |

*(Capote & Mandawe, book pp. 4–5; PDF pp. 13–14)*

> [!info] Factor Theorem and Remainder Theorem
> For any polynomial $f(x)$ divided by a linear divisor $(x - r)$:
> - **Remainder Theorem:** the remainder is the constant $R = f(r)$. For a general linear divisor $(ax - b)$, the remainder is $R = f(b/a)$.
> - **Factor Theorem:** $(x - r)$ is an exact factor of $f(x)$ if and only if $f(r) = 0$ (equivalently, $r$ is a root of $f(x) = 0$).
>
> *(Capote & Mandawe, book p. 25; PDF p. 24)*

> [!example] Worked Example 6. Factor Theorem and Two-Remainder System (Capote & Mandawe, book p. 25)
> (a) Find $k$ so that $(x + 4)$ is a factor of $f(x) = x^3 + 2x^2 - 7x + k$.
> (b) When $g(x) = x^4 + ax^3 + 5x^2 + bx + 6$ is divided by $(x - 2)$, the remainder is $16$; when divided by $(x + 1)$, the remainder is $10$. Find $a$ and $b$.
>
> **Basis.** Apply the Factor Theorem ($f(-4) = 0$) to (a) and the Remainder Theorem ($g(2) = 16,\ g(-1) = 10$) to (b).
>
> **Step 1. Solve part (a) using $r = -4$.**
> $$f(-4) = (-4)^3 + 2(-4)^2 - 7(-4) + k = 0$$
> $$-64 + 32 + 28 + k = 0 \implies -4 + k = 0 \implies k = 4$$
>
> **Step 2. Form two linear equations for part (b).**
> $$g(2) = 2^4 + a(2^3) + 5(2^2) + b(2) + 6 = 16 \implies 42 + 8a + 2b = 16 \implies 4a + b = -13$$
> $$g(-1) = (-1)^4 + a(-1)^3 + 5(-1)^2 + b(-1) + 6 = 10 \implies 12 - a - b = 10 \implies a + b = 2$$
>
> **Step 3. Subtract the second equation from the first.**
> $$(4a + b) - (a + b) = -13 - 2 \implies 3a = -15 \implies a = -5$$
> $$b = 2 - (-5) = 7$$
>
> > [!success] Answer
> > (a) $k = 4$; (b) $a = -5,\ b = 7$

> [!example] Worked Example 7. Remainder Theorem and Synthetic Division (Capote & Mandawe, book p. 26)
> (a) Find the remainder when $f(x) = x^4 - 10x^2 - 9x - 20$ is divided by $(x - 4)$.
> (b) Find the quotient and remainder when $3x^3 + 3x^2 - 4x - 13$ is divided by $(x - 2)$ using synthetic division.
>
> **Basis.** Evaluate $f(4)$ directly for (a), and carry every coefficient (including any zero placeholders) into the synthetic division array for (b).
>
> **Step 1. Evaluate $f(4)$ for part (a).**
> $$R = f(4) = 4^4 - 10(4^2) - 9(4) - 20 = 256 - 160 - 36 - 20 = 40$$
>
> **Step 2. Perform synthetic division at $r = 2$ for part (b).**
>
> | Multiplier $r = 2$ | $x^3$ | $x^2$ | $x^1$ | $x^0$ |
> |---|---|---|---|---|
> | Coefficients | $3$ | $3$ | $-4$ | $-13$ |
> | Multiply & carry | | $6$ | $18$ | $28$ |
> | **Sum** | **$3$** | **$9$** | **$14$** | **$15$** |
>
> The bottom row gives quotient coefficients $3, 9, 14$ (degree $2$) and remainder $15$.
>
> > [!success] Answer
> > (a) Remainder $= 40$; (b) Quotient $= 3x^2 + 9x + 14$, Remainder $= 15$

---

### 1.4 The binomial theorem

Expanding $(x + y)^n$ for positive integer $n$ produces $n + 1$ terms whose coefficients follow **Pascal's Triangle** *(Capote & Mandawe, book pp. 7–8; PDF p. 15)*.

| Power $n$ | Binomial Coefficients $\binom{n}{k}$ | Expansion Example |
|---|---|---|
| $0$ | $1$ | $1$ |
| $1$ | $1,\ 1$ | $x + y$ |
| $2$ | $1,\ 2,\ 1$ | $x^2 + 2xy + y^2$ |
| $3$ | $1,\ 3,\ 3,\ 1$ | $x^3 + 3x^2y + 3xy^2 + y^3$ |
| $4$ | $1,\ 4,\ 6,\ 4,\ 1$ | $x^4 + 4x^3y + 6x^2y^2 + 4xy^3 + y^4$ |
| $5$ | $1,\ 5,\ 10,\ 10,\ 5,\ 1$ | $x^5 + 5x^4y + 10x^3y^2 + 10x^2y^3 + 5xy^4 + y^5$ |

> [!info] General Binomial Term Formulas
> In the expansion of $(A + B)^n$:
> - **Term involving $B^k$ ($0 \le k \le n$):** $T_{k+1} = \binom{n}{k} A^{n-k} B^k$, where $\binom{n}{k} = \frac{n!}{(n-k)!\,k!}$.
> - **$r$-th term ($1 \le r \le n + 1$):** $T_r = \binom{n}{r-1} A^{n-r+1} B^{r-1}$.
> - **Middle term (when $n$ is even):** $r = \frac{n}{2} + 1$.
> - **Next-coefficient step rule:** $D = \frac{A_{\text{coeff}} \cdot E_x}{E_y + 1}$, where $A_{\text{coeff}}$ is the previous term's numerical coefficient, $E_x$ is the exponent of the first term there, and $E_y$ is the exponent of the second term there.
>
> *(Capote & Mandawe, book pp. 8–9; PDF pp. 15–16)*

> [!tip] Quick fact
> - **Sum of all numerical coefficients** of any polynomial or binomial expansion $P(x, y, z, \dots)$: **substitute $1$ for every variable**. If a constant term is present inside the parenthesis (for example $(x + 2)^6$), subtracting $P(0)$ removes the constant term only when the problem specifically asks for the sum of variable-term coefficients; standard board questions ask for the total sum of coefficients including the constant term, which is $P(1)$.
> - **Sum of exponents in $(x^a + y^b)^n$:** the book formula $S = n(n+1)$ holds **only when both variables carry exponent $1$** (for example $(x + 2y)^{14}$). In general, across the $n + 1$ terms of $(c_1 x^a + c_2 x^b)^n$, each variable's exponents form an arithmetic progression, giving $S = \frac{n(n+1)}{2}(a + b)$ (for two distinct variables $x^a$ and $y^b$, the sum of all exponents on $x$ and $y$ is also $\frac{n(n+1)}{2}(a + b)$).

> [!example] Worked Example 8. Specific Term in a Binomial Expansion (Capote & Mandawe, book pp. 9–10)
> (a) Find the term involving $x^6$ in $\left(x^2 + \frac{1}{x}\right)^{12}$.
> (b) Find the $6\text{th}$ term of $\left(\frac{1}{2a} - 3\right)^{16}$.
>
> **Basis.** Set $A$ and $B$ to the first and second terms inside the parenthesis (carrying signs) and solve for the index $k$ or $r - 1$.
>
> **Step 1. Solve for the index $k$ giving $x^6$ in part (a).**
> $$T_{k+1} = \binom{12}{k} (x^2)^{12-k} (x^{-1})^k = \binom{12}{k} x^{24 - 3k}$$
> Set $24 - 3k = 6 \implies 3k = 18 \implies k = 6$.
> $$T_7 = \binom{12}{6} x^6 = \frac{12!}{6!\,6!} x^6 = 924x^6$$
>
> **Step 2. Compute the $6\text{th}$ term ($r = 6,\ k = r - 1 = 5$) for part (b).**
> $$T_6 = \binom{16}{5} \left(\frac{1}{2a}\right)^{16-5} (-3)^5 = 4368 \cdot \frac{1}{2^{11} a^{11}} \cdot (-243)$$
> $$T_6 = \frac{4368 \times (-243)}{2048\,a^{11}} = -\frac{66339}{128\,a^{11}}$$
>
> > [!success] Answer
> > (a) $924x^6$; (b) $-\frac{66339}{128\,a^{11}}$

> [!example] Worked Example 9. Sum of Coefficients and Sum of Exponents (Capote & Mandawe, book pp. 10–11)
> (a) Find the sum of the coefficients in $(x + y - z)^8$ and in $(x + 2)^6$.
> (b) Find the sum of the exponents in $(x + 2y)^{14}$ and in $\left(5x^2 - \frac{1}{\sqrt{x}}\right)^8$.
>
> **Basis.** Set every variable equal to $1$ for the sum of coefficients; use $S = \frac{n(n+1)}{2}(a + b)$ for the sum of exponents.
>
> **Step 1. Evaluate the sum of coefficients.**
> For $(x + y - z)^8$: set $x = y = z = 1$:
> $$(1 + 1 - 1)^8 = 1^8 = 1$$
> For $(x + 2)^6$: set $x = 1$:
> $$(1 + 2)^6 = 3^6 = 729$$
>
> **Step 2. Evaluate the sum of exponents for $(x + 2y)^{14}$ ($a = 1,\ b = 1,\ n = 14$).**
> $$S = \frac{14(14 + 1)}{2}(1 + 1) = 14(15) = 210$$
>
> **Step 3. Evaluate the sum of exponents for $\left(5x^2 - x^{-1/2}\right)^8$ ($a = 2,\ b = -\frac{1}{2},\ n = 8$).**
> The exponent of $x$ in term $k$ ($k = 0 \dots 8$) is $2(8 - k) - \frac{k}{2} = 16 - \frac{5}{2}k$; it decreases linearly from $16$ down to $-4$.
> $$S = \frac{8(8 + 1)}{2}\left(2 - \frac{1}{2}\right) = 36 \times \frac{3}{2} = 54$$
>
> > [!success] Answer
> > (a) $1$ and $729$; (b) $210$ and $54$

---

### 1.5 Quadratic, cubic, and quartic equations

The general **quadratic equation** $Ax^2 + Bx + C = 0$ ($A \ne 0$) has roots given by the **quadratic formula** *(Capote & Mandawe, book p. 21; PDF p. 22)*:
$$x = \frac{-B \pm \sqrt{B^2 - 4AC}}{2A}$$

The **discriminant** $\Delta = B^2 - 4AC$ determines both the algebraic nature of the roots and the position of the parabola $y = Ax^2 + Bx + C$ relative to the $x$-axis.

![[1-01-quadratic-discriminant.png|480]]
*Three discriminant regimes for $y = Ax^2 + Bx + C$ ($A > 0$), with vertex and axis of symmetry at $x = -B/(2A)$.*

| Discriminant $\Delta = B^2 - 4AC$ | Nature of Roots | Graph ($y = Ax^2 + Bx + C$) |
|---|---|---|
| $\Delta > 0$ | Two distinct real roots | Crosses the $x$-axis twice |
| $\Delta = 0$ | One repeated real root ($x = -\frac{B}{2A}$) | Tangent to the $x$-axis at the vertex |
| $\Delta < 0$ | Two complex conjugate roots | Never intersects the $x$-axis |

*(Capote & Mandawe, book p. 21; PDF p. 22)*

> [!info] Vieta's Root-Coefficient Relations (Degree 2, 3, and 4)
> For a **quadratic** $Ax^2 + Bx + C = 0$ with roots $x_1, x_2$:
> $$x_1 + x_2 = -\frac{B}{A}, \qquad x_1 x_2 = \frac{C}{A}$$
> For a **monic cubic** $x^3 + ax^2 + bx + c = 0$ with roots $x_1, x_2, x_3$:
> $$x_1 + x_2 + x_3 = -a, \qquad x_1 x_2 + x_2 x_3 + x_1 x_3 = b, \qquad x_1 x_2 x_3 = -c$$
> For a **monic quartic** $x^4 + ax^3 + bx^2 + cx + d = 0$ with roots $x_1, x_2, x_3, x_4$:
> $$\sum x_i = -a, \qquad \sum_{i<j} x_i x_j = b, \qquad \sum_{i<j<k} x_i x_j x_k = -c, \qquad x_1 x_2 x_3 x_4 = d$$
>
> *(Capote & Mandawe, book pp. 21, 23–24; PDF pp. 22–23)*

> [!tip] Quick fact
> - **Symmetric / opposite roots in a quadratic:** if one root is the negative of the other ($x_2 = -x_1$), then $x_1 + x_2 = 0 \implies B = 0$. If one root is the reciprocal of the other ($x_2 = 1/x_1$), then $x_1 x_2 = 1 \implies C = A$.
> - **Degree-5 barrier (Abel-Ruffini Theorem):** for polynomial equations of degree $n \ge 5$ ($ax^5 + bx^4 + \dots + f = 0$), no general algebraic formula using only arithmetic operations and radicals exists in terms of the coefficients. *(Capote & Mandawe, book pp. 24–25; PDF pp. 23–24)*

> [!example] Worked Example 10. Constructing a Quadratic Equation from Its Roots
> The roots of a quadratic equation are $\frac{1}{3}$ and $\frac{3}{2}$. Write the quadratic equation with integer coefficients.
>
> **Basis.** Use $x^2 - (\text{sum of roots})x + (\text{product of roots}) = 0$ or multiply $(3x - 1)(2x - 3) = 0$.
>
> **Step 1. Compute sum and product of roots.**
> $$S = \frac{1}{3} + \frac{3}{2} = \frac{2 + 9}{6} = \frac{11}{6}$$
> $$P = \left(\frac{1}{3}\right)\left(\frac{3}{2}\right) = \frac{1}{2}$$
>
> **Step 2. Substitute into $x^2 - Sx + P = 0$ and clear denominators.**
> $$x^2 - \frac{11}{6}x + \frac{1}{2} = 0 \implies 6x^2 - 11x + 3 = 0$$
>
> > [!success] Answer
> > $6x^2 - 11x + 3 = 0$

For the general monic **cubic equation** $x^3 + ax^2 + bx + c = 0$, **Cardan's Method** defines *(Capote & Mandawe, book pp. 22–23; PDF pp. 22–23)*:
$$Q = \frac{3b - a^2}{9}, \qquad R = \frac{9ab - 27c - 2a^3}{54}, \qquad D = Q^3 + R^2$$

1. **If $D > 0$** (one real root and two complex conjugates): compute real cube roots $S = \sqrt[3]{R + \sqrt{D}}$ and $T = \sqrt[3]{R - \sqrt{D}}$ (using real cube-root branches).[^cardan-cuberoot] Then:
   $$x_1 = S + T - \frac{a}{3}, \qquad x_{2,3} = -\frac{1}{2}(S + T) - \frac{a}{3} \pm i\frac{\sqrt{3}}{2}(S - T)$$
2. **If $D = 0$**: all roots are real and at least two are equal (set $\sqrt{D} = 0$, so $S = T = \sqrt[3]{R}$).
3. **If $D < 0$** (*casus irreducibilis*: three distinct real roots): use the **trigonometric form** to avoid complex intermediate cube roots:
   $$\cos\theta = \frac{-R}{\sqrt{-Q^3}} \quad (\theta \in [0^\circ, 180^\circ])$$[^cardan-theta]
   $$x_k = 2\sqrt{-Q}\cos\left(\frac{\theta}{3} + (k - 1)\cdot 120^\circ\right) - \frac{a}{3}, \qquad k = 1, 2, 3$$

For the monic **quartic equation** $x^4 + ax^3 + bx^2 + cx + d = 0$, **Ferrari's Method** solves a real root $y$ of the resolvent cubic $y^3 - by^2 + (ac - 4d)y + (4bd - c^2 - a^2d) = 0$ and factors the quartic into two quadratics *(Capote & Mandawe, book p. 24; PDF p. 23)*:
$$x^2 + \frac{1}{2}\left(a \pm \sqrt{a^2 - 4b + 4y}\right)x + \frac{1}{2}\left(y \pm \sqrt{y^2 - 4d}\right) = 0$$
where the two $\pm$ signs inside a single quadratic factor are paired so that the product of the $x$-coefficient and constant term yields $\frac{ay}{2} - c$ when subtracted from $\frac{ay}{2}$.[^ferrari-sign]

> [!example] Worked Example 11. Cubic Equations by Cardan's Formula and Trigonometric Form
> Solve: (a) $x^3 + 3x - 4 = 0$ ($D > 0$), and (b) $x^3 - 6x^2 + 11x - 6 = 0$ ($D < 0$).
>
> **Basis.** Compute $Q, R, D = Q^3 + R^2$ for each monic cubic and choose the algebraic ($D > 0$) or trigonometric ($D < 0$) branch.
>
> **Step 1. Solve part (a) with $a = 0,\ b = 3,\ c = -4$.**
> $$Q = \frac{3(3) - 0}{9} = 1, \qquad R = \frac{0 - 27(-4) - 0}{54} = 2, \qquad D = 1^3 + 2^2 = 5 > 0$$
> $$S = \sqrt[3]{2 + \sqrt{5}} = 1.618034, \qquad T = \sqrt[3]{2 - \sqrt{5}} = -0.618034$$
> $$x_1 = 1.618034 + (-0.618034) - 0 = 1$$
> Dividing out $(x - 1)$ leaves $x^2 + x + 4 = 0$, which yields $x_{2,3} = \frac{-1 \pm i\sqrt{15}}{2}$.
>
> **Step 2. Solve part (b) with $a = -6,\ b = 11,\ c = -6$.**
> $$Q = \frac{3(11) - 36}{9} = -\frac{1}{3}, \qquad R = \frac{9(-6)(11) - 27(-6) - 2(-216)}{54} = \frac{-594 + 162 + 432}{54} = 0$$
> $$D = \left(-\frac{1}{3}\right)^3 + 0^2 = -\frac{1}{27} < 0$$
> $$\cos\theta = \frac{0}{\sqrt{1/27}} = 0 \implies \theta = 90^\circ, \qquad 2\sqrt{-Q} = \frac{2}{\sqrt{3}}$$
> $$x_1 = \frac{2}{\sqrt{3}}\cos 30^\circ + 2 = 1 + 2 = 3, \quad x_2 = \frac{2}{\sqrt{3}}\cos 150^\circ + 2 = -1 + 2 = 1, \quad x_3 = \frac{2}{\sqrt{3}}\cos 270^\circ + 2 = 0 + 2 = 2$$
>
> > [!success] Answer
> > (a) $x_1 = 1,\ x_{2,3} = \frac{-1 \pm i\sqrt{15}}{2}$; (b) $x \in \{1, 2, 3\}$

---

### 1.6 Systems of equations and partial fraction decomposition

Linear systems of $n$ equations in $n$ unknowns are solved by **substitution**, **comparison**, **elimination by addition or subtraction**, or **determinants (Cramer's Rule)** *(Capote & Mandawe, book pp. 26–28; PDF pp. 24–25)*. For three equations in three unknowns, eliminate **the same chosen variable** from two different pairs to obtain two equations in two unknowns, solve that $2 \times 2$ subsystem, and back-substitute.

For a **homogeneous system** where every variable term in both equations has the **same total degree** (for example $x^2 + y^2 = c_1$ and $xy = c_2$), substitute **$y = vx$** to eliminate $x^2$ and reduce the system to a single equation in $v$ *(Capote & Mandawe, book pp. 28–29; PDF pp. 25–26)*.

> [!example] Worked Example 12. Three-Variable Linear System (Capote & Mandawe, book pp. 27–28)
> Solve for $x$, $y$, and $z$:
> $$(1)\ 2x - y + 3z = -3, \qquad (2)\ 3x + 3y - z = 10, \qquad (3)\ x - y + z = -4$$
>
> **Basis.** Eliminate $y$ from pairs $(1, 2)$ and $(2, 3)$ to reduce to two equations in $x$ and $z$.
>
> **Step 1. Eliminate $y$ from $(1)$ and $(2)$ by computing $3 \times (1) + (2)$.**
> $$(6x - 3y + 9z) + (3x + 3y - z) = -9 + 10 \implies 9x + 8z = 1 \quad (A)$$
>
> **Step 2. Eliminate $y$ from $(2)$ and $(3)$ by computing $(2) + 3 \times (3)$.**
> $$(3x + 3y - z) + (3x - 3y + 3z) = 10 - 12 \implies 6x + 2z = -2 \quad (B)$$
>
> **Step 3. Eliminate $z$ by computing $4 \times (B) - (A)$ and back-substitute.**[^elim-label]
> $$(24x + 8z) - (9x + 8z) = -8 - 1 \implies 15x = -9 \implies x = -\frac{3}{5}$$
> From $(B)$: $2z = -2 - 6(-3/5) = \frac{8}{5} \implies z = \frac{4}{5}$.
> From $(3)$: $y = x + z + 4 = -\frac{3}{5} + \frac{4}{5} + 4 = \frac{21}{5}$.
>
> > [!success] Answer
> > $x = -\frac{3}{5},\quad y = \frac{21}{5},\quad z = \frac{4}{5}$

> [!example] Worked Example 13. Homogeneous Nonlinear System (Capote & Mandawe, book pp. 28–29)
> Solve for $x$ and $y$: $x^2 + y^2 = 82$ and $xy = 9$.
>
> **Basis.** Both left sides have degree $2$; substitute $y = vx$, equate expressions for $x^2$, and solve for $v$.
>
> **Step 1. Substitute $y = vx$ into both equations.**
> $$x^2(1 + v^2) = 82 \implies x^2 = \frac{82}{1 + v^2}$$
> $$x(vx) = 9 \implies x^2 = \frac{9}{v}$$
>
> **Step 2. Equate the two expressions for $x^2$ and solve for $v$.**
> $$\frac{82}{1 + v^2} = \frac{9}{v} \implies 9v^2 - 82v + 9 = 0 \implies (9v - 1)(v - 9) = 0$$
> $$v = \frac{1}{9} \quad \text{or} \quad v = 9$$
>
> **Step 3. Recover $(x, y)$ pairs.**
> For $v = \frac{1}{9}$: $x^2 = \frac{9}{1/9} = 81 \implies x = \pm 9,\ y = \pm 1$ (same sign).
> For $v = 9$: $x^2 = \frac{9}{9} = 1 \implies x = \pm 1,\ y = \pm 9$ (same sign).
>
> > [!success] Answer
> > $(x, y) \in \{(9, 1),\ (-9, -1),\ (1, 9),\ (-1, -9)\}$

> [!info] Partial Fraction Decomposition Templates
> A proper rational function $\frac{P(x)}{Q(x)}$ ($\deg P < \deg Q$; divide first by long division if $\deg P \ge \deg Q$) splits according to the real factorization of $Q(x)$:
>
> | Factor in $Q(x)$ | Partial Fraction Terms Contributed |
> |---|---|
> | Distinct linear $(x - r)$ | $\frac{A}{x - r}$ |
> | Repeated linear $(x - r)^k$ | $\frac{A_1}{x - r} + \frac{A_2}{(x - r)^2} + \dots + \frac{A_k}{(x - r)^k}$ |
> | Irreducible quadratic $(ax^2 + bx + c)$ | $\frac{Bx + C}{ax^2 + bx + c}$ |
> | Repeated irreducible quadratic $(ax^2 + bx + c)^k$ | $\sum_{j=1}^{k} \frac{B_j x + C_j}{(ax^2 + bx + c)^j}$ |
>
> *(Standard algebraic decomposition)*

> [!example] Worked Example 14. Partial Fractions with Repeated Linear Factors
> Resolve into partial fractions: $\frac{4x^3 + 16x^2 - 5x + 3}{(x - 1)^2 (x + 2)^2}$.
>
> **Basis.** Write $\frac{A}{x - 1} + \frac{B}{(x - 1)^2} + \frac{C}{x + 2} + \frac{D}{(x + 2)^2}$, clear denominators, find the highest-power coefficients $B$ and $D$ by cover-up, and find $A$ and $C$ by matching coefficients.
>
> **Step 1. Clear denominators.**
> $$4x^3 + 16x^2 - 5x + 3 = A(x - 1)(x + 2)^2 + B(x + 2)^2 + C(x - 1)^2(x + 2) + D(x - 1)^2$$
>
> **Step 2. Use Heaviside cover-up at $x = 1$ and $x = -2$.**
> At $x = 1$: $4(1) + 16(1) - 5(1) + 3 = B(3)^2 \implies 18 = 9B \implies B = 2$.
> At $x = -2$: $4(-8) + 16(4) - 5(-2) + 3 = D(-3)^2 \implies 45 = 9D \implies D = 5$.
>
> **Step 3. Match the $x^3$ coefficient and evaluate at $x = 0$.**
> Coefficient of $x^3$: $A + C = 4$.
> At $x = 0$: $3 = A(-1)(4) + 2(4) + C(1)(2) + 5(1) \implies -4A + 2C = -10 \implies -2A + C = -5$.
> Subtracting: $3A = 9 \implies A = 3$, and $C = 4 - 3 = 1$.
>
> > [!success] Answer
> > $\frac{3}{x - 1} + \frac{2}{(x - 1)^2} + \frac{1}{x + 2} + \frac{5}{(x + 2)^2}$

> [!example] Worked Example 15. Partial Fractions with Repeated Irreducible Quadratic Factors
> Resolve into partial fractions: $\frac{x^4 + x^3 + 2x^2 - 7}{(x + 2)(x^2 + x + 1)^2}$.
>
> **Basis.** Write $\frac{A}{x + 2} + \frac{Bx + C}{x^2 + x + 1} + \frac{Dx + E}{(x^2 + x + 1)^2}$, determine $A$ by cover-up at $x = -2$, subtract $\frac{A}{x + 2}$ or match coefficients of $x^4$ down to $x^0$.
>
> **Step 1. Clear denominators and evaluate at $x = -2$.**
> $$x^4 + x^3 + 2x^2 - 7 = A(x^2 + x + 1)^2 + (Bx + C)(x + 2)(x^2 + x + 1) + (Dx + E)(x + 2)$$
> At $x = -2$: $16 - 8 + 8 - 7 = A(4 - 2 + 1)^2 \implies 9 = 9A \implies A = 1$.
>
> **Step 2. Subtract $A(x^2 + x + 1)^2 = x^4 + 2x^3 + 3x^2 + 2x + 1$ from both sides.**
> $$(x^4 + x^3 + 2x^2 - 7) - (x^4 + 2x^3 + 3x^2 + 2x + 1) = -x^3 - x^2 - 2x - 8$$
> Factor out $(x + 2)$ on the left side by division: $-x^3 - x^2 - 2x - 8 = (x + 2)(-x^2 + x - 4)$.
> Canceling $(x + 2)$ leaves:
> $$-x^2 + x - 4 = (Bx + C)(x^2 + x + 1) + (Dx + E)$$
>
> **Step 3. Match coefficients of $x^3, x^2, x^1, x^0$.**
> Coefficient of $x^3$: $B = 0$.
> Coefficient of $x^2$: $C = -1$.
> With $Bx + C = -1$: $-x^2 + x - 4 = -(x^2 + x + 1) + Dx + E \implies Dx + E = 2x - 3$, so $D = 2,\ E = -3$.
>
> > [!success] Answer
> > $\frac{1}{x + 2} - \frac{1}{x^2 + x + 1} + \frac{2x - 3}{(x^2 + x + 1)^2}$

---

## 2. Sets, inequalities, ratio, proportion, and variation

### 2.1 Sets, operations, and Venn diagrams

> [!info] Set Operations
> A **set** is a well-defined collection of distinct elements. Given sets $A$ and $B$ inside universal set $U$ *(Capote & Mandawe, book pp. 17–19; PDF pp. 19–20)*:
> - **Union ($A \cup B$):** elements in $A$, in $B$, or in both.
> - **Intersection ($A \cap B$):** elements in both $A$ and $B$.
> - **Difference ($A - B$ or $A \setminus B$):** elements in $A$ that are not in $B$.
> - **Complement ($A^c$ or $A'$):** elements in $U$ that are not in $A$ ($U - A$).

> [!tip] Quick fact
> - **Two-set Inclusion-Exclusion:** $n(A \cup B) = n(A) + n(B) - n(A \cap B)$.
> - **Three-set Inclusion-Exclusion:** $n(A \cup B \cup C) = n(A) + n(B) + n(C) - n(A \cap B) - n(B \cap C) - n(A \cap C) + n(A \cap B \cap C)$.
> - **Always fill a Venn diagram from the innermost intersection outward** so shared elements are never double-counted.

![[1-02-venn-three-sets.png|480]]
*Three-set Venn diagram for the ME board survey problem showing the four-step inside-out filling sequence. Based on Capote & Mandawe, book p. 20 (PDF p. 21).*

> [!example] Worked Example 16. Two-Set and Three-Set Venn Diagrams (Capote & Mandawe, book pp. 19–20)
> (a) In a class of $40$ students, $27$ like Calculus and $25$ like Chemistry (and every student likes at least one). How many like both?
> (b) In a survey of $130$ students enrolled in Mathematics subjects: $30$ are in Algebra, Calculus, and Trigonometry; $40$ in Algebra and Trigonometry; $45$ in Trigonometry and Calculus; $50$ in Algebra and Calculus; $80$ in Algebra; and $70$ in Calculus. How many are enrolled in Trigonometry only?
>
> **Basis.** Subtract intersections from totals working from the center outward.
>
> **Step 1. Solve part (a) by two-set Inclusion-Exclusion.**
> $$40 = 27 + 25 - x \implies x = 52 - 40 = 12$$
>
> **Step 2. Fill the pairwise overlaps (excluding the $30$ in all three) for part (b).**
> - Algebra & Calculus only: $50 - 30 = 20$
> - Algebra & Trigonometry only: $40 - 30 = 10$
> - Trigonometry & Calculus only: $45 - 30 = 15$
>
> **Step 3. Fill the single-subject regions and subtract from $130$.**
> - Algebra only: $80 - (20 + 30 + 10) = 20$
> - Calculus only: $70 - (20 + 30 + 15) = 5$
> - Let $x$ be Trigonometry only. Total students: $20 + 20 + 5 + 10 + 30 + 15 + x = 130 \implies 100 + x = 130 \implies x = 30$.
>
> > [!success] Answer
> > (a) $12$ students; (b) $30$ students

---

### 2.2 Intervals, inequalities, and piecewise domain and range

Real-number inequalities obey order preservation under addition and positive scaling, and **reverse direction** when multiplied or divided by a **negative** number *(Capote & Mandawe, book p. 32; PDF p. 27)*:
- If $a > b$, then $a \pm c > b \pm c$ for any $c \in \mathbb{R}$.
- Positive factor $c > 0$ preserves order: if $a > b$, then $ac > bc$ and $\frac{a}{c} > \frac{b}{c}$.
- Negative factor $c < 0$ reverses order: if $a > b$, then $ac < bc$ and $\frac{a}{c} < \frac{b}{c}$.

In interval notation, parentheses $(a, b)$ denote strict endpoints ($a < x < b$, excluded), brackets $[a, b]$ denote inclusive endpoints ($a \le x \le b$), and $\pm\infty$ always takes a parenthesis.

> [!example] Worked Example 17. Domain and Range of a Piecewise Function
> Let $f(x)$ be defined by $f(x) = x - 1$ for $x < 3$, $f(3) = 5$, and $f(x) = 2x + 1$ for $x > 3$. Find the domain and range of $f$.
>
> **Basis.** Take the union of the $x$-intervals for the domain and the union of image intervals across each branch for the range.
>
> **Step 1. Determine the domain.**
> The three conditions $x < 3$, $x = 3$, and $x > 3$ cover all real numbers, so $D = (-\infty, +\infty)$.
>
> **Step 2. Determine the image of each branch.**
> - For $x < 3$: $x - 1 < 3 - 1 = 2$, so this branch maps to $(-\infty, 2)$.
> - For $x = 3$: the single point $\{5\}$.
> - For $x > 3$: $2x + 1 > 2(3) + 1 = 7$, so this branch maps to $(7, +\infty)$.
>
> **Step 3. Take the union of the branch ranges.**
> $$R = (-\infty, 2) \cup \{5\} \cup (7, +\infty)$$
>
> > [!success] Answer
> > Domain: $(-\infty, +\infty)$; Range: $(-\infty, 2) \cup \{5\} \cup (7, +\infty)$

---

### 2.3 Ratio, proportion, and variation

A **proportion** is an equality of two ratios, $a : b = c : d$ or $\frac{a}{b} = \frac{c}{d}$, where $a$ and $d$ are the **extremes** and $b$ and $c$ are the **means** *(Capote & Mandawe, book pp. 29–31; PDF pp. 26–27)*.

| Property Name | Transformation from $\frac{a}{b} = \frac{c}{d}$ | Notes |
|---|---|---|
| Product of means and extremes | $ad = bc$ | Cross-multiplication |
| Inversion | $\frac{b}{a} = \frac{d}{c}$ | $a, c \ne 0$ |
| Alternation[^prop-alt] | $\frac{a}{c} = \frac{b}{d}$ | $c \ne 0$ |
| Composition | $\frac{a + b}{b} = \frac{c + d}{d}$ | Add $1$ to both sides |
| Division | $\frac{a - b}{b} = \frac{c - d}{d}$ | Subtract $1$ from both sides |
| Composition and division | $\frac{a + b}{a - b} = \frac{c + d}{c - d}$ | $a \ne b,\ c \ne d$ |
| Joint proportion | If $\frac{a}{b} = \frac{c}{d}$ and $\frac{e}{f} = \frac{g}{h}$, then $\frac{ae}{bf} = \frac{cg}{dh}$ | Multiply ratios |

*(Capote & Mandawe, book pp. 30–31; PDF pp. 26–27)*

Variation statements translate directly into equations using a nonzero **constant of proportionality** $k$ *(Capote & Mandawe, book pp. 31–32; PDF p. 27)*:
- **Direct variation** ($y \propto x$, "$y$ varies directly as $x$"): $y = kx$.
- **Inverse variation** ($y \propto \frac{1}{x}$, "$y$ varies inversely as $x$"): $y = \frac{k}{x}$.
- **Joint / combined variation**: "$z$ varies jointly as $x$ and $y$" gives $z = kxy$; "$z$ varies directly as $x$ and inversely as $y$" gives $z = \frac{kx}{y}$.

> [!example] Worked Example 18. Joint and Inverse Variation Ratio
> The quantity $z$ varies directly as $x$ and inversely as the square of $y$. If $x$ increases by $20\%$ and $y$ decreases by $20\%$, by what percentage does $z$ change?
>
> **Basis.** Express $z_2 / z_1$ directly without solving for $k$, since $k$ cancels in a ratio of states.
>
> **Step 1. Write the governing variation relation.**
> $$z = \frac{kx}{y^2} \implies \frac{z_2}{z_1} = \left(\frac{x_2}{x_1}\right)\left(\frac{y_1}{y_2}\right)^2$$
>
> **Step 2. Substitute $x_2 = 1.20x_1$ and $y_2 = 0.80y_1$.**
> $$\frac{z_2}{z_1} = \frac{1.20}{0.80^2} = \frac{1.20}{0.64} = 1.875$$
>
> **Step 3. Convert to percent change.**
> $$\%\text{Change} = (1.875 - 1) \times 100\% = +87.5\%$$
>
> > [!success] Answer
> > $z$ increases by $87.5\%$

---

## 3. Algebraic word problems

### 3.1 Age Problems

In age problems, anchor every person's variable at **present age**, add $+t$ for future tenses ("in $t$ years", "will be"), and subtract $-t$ for past tenses ("$t$ years ago", "was") *(Capote & Mandawe, book pp. 32–33; PDF pp. 27–28)*. Common time-word markers: decade $= 10$ yr, score $= 20$ yr, silver $= 25$ yr, golden $= 50$ yr, diamond $= 75$ yr, century $= 100$ yr.

> [!example] Worked Example 19. Present-Anchor Age Systems (Capote & Mandawe, book p. 33)
> (a) The sum of Kim's and Kevin's ages is $18$. In $3$ years, Kim will be twice as old as Kevin. Find their ages now.
> (b) Pedro is as old as Juan was when Juan was twice as old as Pedro was. When Pedro is as old as Juan is now, the difference of their ages will be $6$ years. Find their present ages.
>
> **Basis.** Anchor present ages $P, J$ (or $x, y$) and preserve the invariant age difference $J - P$ across all time shifts.
>
> **Step 1. Solve part (a) with $x =$ Kim now and $y =$ Kevin now.**
> $$x + y = 18$$
> $$x + 3 = 2(y + 3) \implies x = 2y + 3$$
> Substitute into the sum equation: $(2y + 3) + y = 18 \implies 3y = 15 \implies y = 5$, and $x = 13$.
>
> **Step 2. Solve part (b) using age shift $k$ years ago.**
> Let $P$ and $J$ be Pedro's and Juan's present ages. Since the difference between two people's ages never changes with time, "when Pedro is as old as Juan is now, their age difference is $6$ years" fixes $J - P = 6$.
> Let $k$ years ago be the time when Juan's age ($J - k$) equaled Pedro's age now ($P$), and at that same time Juan was twice Pedro's age then ($P - k$):
> $$J - k = P \implies k = J - P = 6$$
> $$P = 2(P - k) \implies P = 2(P - 6) \implies P = 12, \qquad J = 12 + 6 = 18$$
>
> > [!success] Answer
> > (a) Kevin $= 5\text{ yr}$, Kim $= 13\text{ yr}$; (b) Pedro $= 12\text{ yr}$, Juan $= 18\text{ yr}$

---

### 3.2 Work and man-hour rate problems

Work problems fall into two formulations *(Capote & Mandawe, book pp. 34–35; PDF pp. 28–29)*:
- **Unit-rate (fraction of job per unit time):** if worker $i$ completes $1$ job alone in time $t_i$, their rate is $1/t_i$. Working together for $T$ completes the job: $\sum \frac{1}{t_i} = \frac{1}{T}$. Staged teams work as $\left(\sum \frac{1}{t_a}\right)t_A + \left(\sum \frac{1}{t_b}\right)t_B = 1$.
- **Man-hour (crew-output) balance:** $\text{Work} = (\text{Workers}) \times (\text{Time}) \times (\text{Rate per man-hour})$.

> [!example] Worked Example 20. Pairwise Work Rates (Capote & Mandawe, book pp. 34–35)
> $A$ and $B$ can finish a piece of work in $42$ days, $B$ and $C$ in $31$ days, and $C$ and $A$ in $20$ days. In how many days can all three finish the work together?
>
> **Basis.** Add the three pairwise daily rates; each individual rate appears twice in the sum.
>
> **Step 1. Write the pairwise rate equations ($\text{job/day}$).**
> $$\frac{1}{A} + \frac{1}{B} = \frac{1}{42}, \qquad \frac{1}{B} + \frac{1}{C} = \frac{1}{31}, \qquad \frac{1}{C} + \frac{1}{A} = \frac{1}{20}$$
>
> **Step 2. Add all three equations and divide by $2$.**
> $$2\left(\frac{1}{A} + \frac{1}{B} + \frac{1}{C}\right) = \frac{1}{42} + \frac{1}{31} + \frac{1}{20} = \frac{1381}{13020}$$
> $$\frac{1}{T_{ABC}} = \frac{1}{A} + \frac{1}{B} + \frac{1}{C} = \frac{1381}{26040}\ \text{job/day}$$
>
> **Step 3. Invert to obtain total time.**
> $$T_{ABC} = \frac{26040}{1381} = 18.8559\ \text{days} \approx 19\ \text{days}$$
>
> > [!success] Answer
> > $18.86\ \text{days}$ (about $19\ \text{days}$)

> [!example] Worked Example 21. Man-Hour Excavation and Backfill Rate
> Eight men can excavate $15\text{ m}^3$ of an open canal in $7\text{ hours}$. Three men can backfill $10\text{ m}^3$ in $4\text{ hours}$. How long will it take $10$ men to excavate and backfill $20\text{ m}^3$ on the same project?
>
> **Basis.** Compute exact man-hours required per cubic meter for each sequential task, then divide total man-hours by the $10$-man crew size.
>
> **Step 1. Find the man-hour requirement per $\text{m}^3$ for each task.**
> $$\text{Excavation unit effort} = \frac{8\text{ men} \times 7\text{ h}}{15\text{ m}^3} = \frac{56}{15}\ \frac{\text{man}\cdot\text{h}}{\text{m}^3}$$
> $$\text{Backfill unit effort} = \frac{3\text{ men} \times 4\text{ h}}{10\text{ m}^3} = \frac{12}{10} = \frac{6}{5}\ \frac{\text{man}\cdot\text{h}}{\text{m}^3}$$
>
> **Step 2. Compute total man-hours for $20\text{ m}^3$ of both tasks and divide by $10\text{ men}$.**
> $$\text{Total man}\cdot\text{h} = 20\text{ m}^3 \left(\frac{56}{15} + \frac{18}{15}\right) = 20 \times \frac{74}{15} = \frac{296}{3}\ \text{man}\cdot\text{h}$$
> $$t = \frac{296/3\ \text{man}\cdot\text{h}}{10\text{ men}} = \frac{148}{15}\text{ h} = 9.8667\text{ h} \approx 9.87\text{ h}$$
>
> > [!success] Answer
> > $9.87\ \text{hours}$

---

### 3.3 Mixture Problems

Mixture balances conserve both **total quantity** and **solute (or value) quantity** *(Capote & Mandawe, book pp. 35–36; PDF p. 29)*:
$$Q_1 + Q_2 + \dots = Q_{\text{mix}}, \qquad c_1 Q_1 + c_2 Q_2 + \dots = c_{\text{mix}} Q_{\text{mix}}$$
where $Q_i$ is mass or volume and $c_i$ is fractional concentration (decimal) or unit cost.

> [!example] Worked Example 22. Three-Solution Salt Mixture (Capote & Mandawe, book p. 36)
> Ten liters of $25\%$ salt solution and $15\text{ liters}$ of $35\%$ salt solution are poured into a drum containing $30\text{ liters}$ of $10\%$ salt solution. Find the percent concentration of the resulting mixture.
>
> **Basis.** Express all concentrations as decimals during the salt balance, then multiply the resulting decimal fraction $c_{\text{mix}}$ by $100\%$.[^mixture-pct]
>
> **Step 1. Sum the total mixture volume.**
> $$V_{\text{mix}} = 10\text{ L} + 15\text{ L} + 30\text{ L} = 55\text{ L}$$
>
> **Step 2. Write the salt balance and solve for $c_{\text{mix}}$.**
> $$0.25(10\text{ L}) + 0.35(15\text{ L}) + 0.10(30\text{ L}) = 55\text{ L} \cdot c_{\text{mix}}$$
> $$2.50 + 5.25 + 3.00 = 55\,c_{\text{mix}} \implies c_{\text{mix}} = \frac{10.75}{55} = 0.195455$$
>
> **Step 3. Express as a percentage.**
> $$\%\text{Salt} = 0.195455 \times 100\% = 19.55\%$$
>
> > [!success] Answer
> > $19.55\%$

---

### 3.4 Clock Problems

On a standard $12$-hour dial divided into $60$ **minute spaces** ($1\text{ space} = 6^\circ$) *(Capote & Mandawe, book pp. 36–38; PDF p. 30)*:
- When the **minute hand** moves $x$ minute spaces ($6x$ degrees), the **hour hand** moves $\frac{x}{12}$ minute spaces ($0.5x$ degrees), and the **second hand** moves $60x$ minute spaces.
- Relative catch-up rate of minute hand over hour hand is $1 - \frac{1}{12} = \frac{11}{12}\text{ space/min}$ ($5.5^\circ/\text{min}$).
- Common targets: hands **together** ($0$ spaces / $0^\circ$), **perpendicular** ($15$ spaces / $90^\circ$), **opposite** ($30$ spaces / $180^\circ$).

![[1-03-clock-angle-geometry.png|480]]
*Clock-hand geometry showing minute-hand travel $x$ and hour-hand travel $x/12$ for (A) opposite hands after 7:00 and (B) $60^\circ$ separation for the second time after 3:00. Panel A based on Capote & Mandawe, book pp. 37–38 (PDF p. 30).*

> [!example] Worked Example 23. Clock Hand Alignment Problems (Capote & Mandawe, book pp. 37–38)
> (a) How many minutes after 7:00 will the hands of the clock be directly opposite each other for the first time?
> (b) What time after 3:00 will the hands of the clock be $60^\circ$ apart for the second time?
>
> **Basis.** Measure positions clockwise from $12:00$ in minute spaces ($1\text{ space} = 6^\circ$).
>
> **Step 1. Solve part (a) starting from 7:00 (hour hand at $35$ spaces, minute hand at $0$).**
> Before the minute hand passes the hour hand, the hour hand remains ahead by $30$ spaces ($180^\circ$):
> $$\left(35 + \frac{x}{12}\right) - x = 30 \implies \frac{11}{12}x = 5$$
> $$x = \frac{60}{11} = 5.4545\ \text{min} \approx 5.45\ \text{min}$$
>
> **Step 2. Solve part (b) starting from 3:00 (hour hand at $15$ spaces, $60^\circ = 10$ spaces).**
> First $60^\circ$ gap occurs while the hour hand is ahead ($15 + \frac{x}{12} - x = 10$). The **second** $60^\circ$ gap occurs after the minute hand overtakes the hour hand and leads by $10$ spaces:
> $$x - \left(15 + \frac{x}{12}\right) = 10 \implies \frac{11}{12}x = 25$$
> $$x = \frac{300}{11} = 27.2727\ \text{min} \approx 27.27\ \text{min}$$
>
> > [!success] Answer
> > (a) $5.45\ \text{min}$ after 7:00 (at 7:05.45); (b) $3:27.27$

---

### 3.5 Uniform motion, delay, and average-speed problems

For uniform motion at rate $V$, distance $D = Vt$, and actual elapsed time with delays is $t_{\text{actual}} = t_{\text{planned}} + t_{\text{delayed}}$ *(Capote & Mandawe, book pp. 38–41; PDF pp. 30–32)*. When a vehicle travels **equal distances** at speeds $v_1$ and $v_2$, its average speed is the **harmonic mean**, not the arithmetic mean:
$$v_{\text{avg}} = \frac{D_{\text{total}}}{t_{\text{total}}} = \frac{2d}{\frac{d}{v_1} + \frac{d}{v_2}} = \frac{2v_1 v_2}{v_1 + v_2}$$

> [!example] Worked Example 24. Train Accident Rate and Journey Length (Capote & Mandawe, book pp. 38–41)
> A train an hour after starting meets with an accident that detains it for $1\text{ hour}$, after which it proceeds at $\frac{3}{5}$ of its former rate and arrives $3\text{ hours}$ after its scheduled time. Had the accident happened $50\text{ miles}$ farther along the line, it would have arrived $1.5\text{ hours}$ sooner. Find the length of the journey.[^train-m]
>
> **Basis.** Let $V_1$ ($\text{mph}$) be the normal speed, $t_p$ ($\text{h}$) the scheduled duration, and $D = V_1 t_p$ ($\text{miles}$) the total journey length.
>
> **Step 1. Analyze Case I (accident at $1\text{ h}$, delayed $3\text{ h}$ total).**
> Travel time before accident $= 1\text{ h}$; detention $= 1\text{ h}$; remaining distance $D - V_1(1)$ at $\frac{3}{5}V_1$:
> $$1 + 1 + \frac{V_1(t_p - 1)}{\frac{3}{5}V_1} = t_p + 3$$
> Notice $V_1$ cancels:
> $$2 + \frac{5}{3}(t_p - 1) = t_p + 3 \implies \frac{2}{3}t_p = 1 + \frac{5}{3} = \frac{8}{3} \implies t_p = 4\text{ h}$$
>
> **Step 2. Analyze Case II (accident $50\text{ miles}$ farther along the line, so arrival is $3 - 1.5 = 1.5\text{ h}$ late).**
> The train travels $1\text{ h}$ plus $50\text{ miles}$ at $V_1$, stops $1\text{ h}$, and covers $4V_1 - V_1 - 50 = 3V_1 - 50$ at $\frac{3}{5}V_1$:
> $$1 + \frac{50}{V_1} + 1 + \frac{3V_1 - 50}{\frac{3}{5}V_1} = 4 + \frac{3}{2}$$
> $$2 + \frac{50}{V_1} + 5 - \frac{250}{3V_1} = \frac{11}{2} \implies 7 - \frac{11}{2} = \frac{250 - 150}{3V_1}$$
> $$\frac{3}{2} = \frac{100}{3V_1} \implies V_1 = \frac{200}{9}\ \text{mph} = 22.22\ \text{mph}$$
>
> **Step 3. Compute total journey distance $D = V_1 t_p$.**
> $$D = \left(\frac{200}{9}\ \text{mph}\right)(4\text{ h}) = \frac{800}{9}\ \text{miles} \approx 88.89\ \text{miles}$$
>
> > [!success] Answer
> > $D = \frac{800}{9}\ \text{miles} \approx 88.89\ \text{miles}$

> [!example] Worked Example 25. Harmonic Mean Average Speed
> A driver travels half the distance from $A$ to $B$ at $40\text{ mph}$ and the second half at $60\text{ mph}$. Find the average speed for the entire trip.
>
> **Basis.** Total distance divided by total time gives the harmonic mean for equal distance halves.
>
> **Step 1. Compute average speed.**
> $$v_{\text{avg}} = \frac{2(40\text{ mph})(60\text{ mph})}{40\text{ mph} + 60\text{ mph}} = \frac{4800}{100} = 48\text{ mph}$$
>
> > [!success] Answer
> > $48\ \text{mph}$

---

### 3.6 Cost, investment, digit, fraction, and Diophantine problems

Three recurring short templates appear across engineering board exams *(Capote & Mandawe, book pp. 41–44; PDF pp. 32–33)*:
- **Cost, profit, and discount:** $\text{Capital} + \text{Profit} = \text{Selling Price} - \text{Discount}$, where profit is normally a percentage of capital (cost) unless stated as a percentage of selling price, and discount is a percentage of the marked selling price.
- **Digit problems:** represent a two-digit integer as $10t + u$ (reversed $10u + t$) and a three-digit integer as $100h + 10t + u$ (reversed $100u + 10t + h$), with $t, h \in \{1 \dots 9\}$ and $u \in \{0 \dots 9\}$.
- **Diophantine equations:** systems with **fewer equations than unknowns** where solutions are restricted to **nonnegative (or positive) integers**. Eliminate one variable to relate the remaining two, then test modular divisibility within the domain bounds.

> [!example] Worked Example 26. Selling Price with Discount and Profit (Capote & Mandawe, book p. 41)
> A book is bought by a company for PHP 200 per copy. What marked selling price should it set if a $20\%$ discount is given and a $30\%$ profit on cost is to be made?
>
> **Basis.** Equate net proceeds $(1 - 0.20)x$ to target revenue $(1 + 0.30)\times \text{PHP } 200$.
>
> **Step 1. Set up and solve the pricing equation.**
> $$\text{PHP } 200 + 0.30(\text{PHP } 200) = x - 0.20x$$
> $$\text{PHP } 260 = 0.80x \implies x = \frac{260}{0.80} = \text{PHP } 325$$
>
> > [!success] Answer
> > $\text{PHP } 325$

> [!example] Worked Example 27. Digit, Fraction, and Diophantine Problems (Capote & Mandawe, book pp. 42–44)
> (a) The difference of the squares of the digits of a two-digit positive number is $27$. When the digits are reversed and subtracted from the original number, the difference is also $27$. Find the original number.
> (b) The denominator of a fraction is $3$ more than twice its numerator. Adding $7$ to both numerator and denominator produces $\frac{3}{5}$. Find the original fraction.
> (c) A merchant sells radios at PHP 50, clocks at PHP 30, and flashlights at PHP 1. He sells $100$ items in all for exactly PHP 1,000. How many radios did he sell?
>
> **Basis.** Enforce integer digit bounds ($0 \le u \le 9$, $1 \le t \le 9$) in (a) and nonnegative integer counts in (c).
>
> **Step 1. Solve the digit problem (a).**
> Let $10t + u$ be the original number. Reversing gives $(10t + u) - (10u + t) = 27 \implies 9(t - u) = 27 \implies t - u = 3$.
> Then $t^2 - u^2 = (t - u)(t + u) = 27 \implies 3(t + u) = 27 \implies t + u = 9$.
> Adding $t - u = 3$ and $t + u = 9$: $2t = 12 \implies t = 6$, $u = 3$. Original number $= 63$.
>
> **Step 2. Solve the fraction problem (b).**
> Let $N$ be the numerator and $D = 2N + 3$ the denominator.
> $$\frac{N + 7}{(2N + 3) + 7} = \frac{3}{5} \implies 5(N + 7) = 3(2N + 10) \implies 5N + 35 = 6N + 30 \implies N = 5$$
> $$D = 2(5) + 3 = 13 \implies \text{Fraction} = \frac{5}{13}$$
>
> **Step 3. Solve the Diophantine system (c).**
> Let $x =$ radios, $y =$ clocks, $z =$ flashlights ($x, y, z \in \mathbb{Z}_{\ge 0}$):
> $$x + y + z = 100 \quad (1), \qquad 50x + 30y + z = 1000 \quad (2)$$
> Subtract $(1)$ from $(2)$ to eliminate $z$:
> $$49x + 29y = 900 \implies x = \frac{900 - 29y}{49}$$
> Notice $900 = 49(18) + 18$, so $18 - 29y \equiv 0 \pmod{49}$. Testing $y \ge 1$ gives $y = 4$:
> $$x = \frac{900 - 29(4)}{49} = \frac{784}{49} = 16, \qquad z = 100 - 16 - 4 = 80$$
> Check upper bound: the next candidate for $y$ is $y = 4 + 49 = 53$, for which $29(53) = 1537 > 900$ and $x < 0$. So $(16, 4, 80)$ is unique.
>
> > [!success] Answer
> > (a) $63$; (b) $\frac{5}{13}$; (c) $16$ radios ($4$ clocks, $80$ flashlights)

---

## 4. Self-checks

> [!question]- 1. Why does $\sqrt{20 - x} = x$ reject $x = -5$, whereas $(20 - x) = x^2$ admits both $4$ and $-5$?
> > [!success]- Answer
> > Squaring is not a reversible operation: both $+5$ and $-5$ square to $25$. The radical symbol $\sqrt{\cdot}$ denotes the principal (nonnegative) root, requiring $x \ge 0$; thus $x = -5$ satisfies $20 - x = x^2$ but fails $\sqrt{25} = +5 \ne -5$.

> [!question]- 2. When does the shortcut $S = n(n+1)$ for the sum of exponents in a binomial expansion fail?
> > [!success]- Answer
> > $S = n(n+1)$ fails whenever the terms inside the binomial carry exponents other than $1$ on their variables (or contain a constant term). For $(c_1 x^a + c_2 y^b)^n$ or $(c_1 x^a + c_2 x^b)^n$, you must use the general arithmetic-series formula $S = \frac{n(n+1)}{2}(a + b)$.

> [!question]- 3. What is the difference between setting $x = 1$ in $(3x - 2)^5$ and setting $x = 0$?
> > [!success]- Answer
> > Setting $x = 1$ evaluates the sum of **all** coefficients (including the constant term $(-2)^5 = -32$): $(3(1) - 2)^5 = 1$. Setting $x = 0$ isolates the constant term $(-2)^5 = -32$. If a question asks strictly for the sum of coefficients of terms containing $x$, subtract $P(0)$ from $P(1)$: $1 - (-32) = 33$.

> [!question]- 4. A quadratic $Ax^2 + Bx + C = 0$ ($A > 0$) has vertex $(h, k)$ with $k > 0$. What are the sign of its discriminant and the nature of its roots?
> > [!success]- Answer
> > Since $A > 0$ and the minimum value $k > 0$, the parabola opens upward above the $x$-axis and never crosses it. Therefore $\Delta = B^2 - 4AC < 0$, and the two roots are complex conjugates.

> [!question]- 5. In a three-set Venn diagram with $n(A) = 50$, $n(B) = 45$, $n(A \cap B) = 15$, and $n(A \cap B \cap C) = 6$, why is it wrong to place $15$ in the $A$-and-$B$ overlap region?
> > [!success]- Answer
> > The total $15$ includes the $6$ elements that are also in $C$. Placing $15$ in the outer $A \cap B \setminus C$ crescent double-counts those $6$ elements; the crescent value is $15 - 6 = 9$.

> [!question]- 6. A pump fills a tank at $30\text{ L/min}$ for the first half of the tank volume and $60\text{ L/min}$ for the second half. Is its average filling rate $45\text{ L/min}$?
> > [!success]- Answer
> > No. Because the two rates apply over equal **volumes** rather than equal **times**, the average rate is the harmonic mean: $\frac{2(30)(60)}{30 + 60} = 40\text{ L/min}$.

> [!question]- 7. Why does multiplying an inequality $a > b$ by a variable expression $x - 2$ require splitting into two cases?
> > [!success]- Answer
> > The sign of $x - 2$ is unknown: for $x > 2$, multiplication preserves the inequality direction; for $x < 2$, multiplication reverses the inequality direction. Multiplying without splitting cases loses sign flips and produces false solution intervals.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Remainder, Factor, and Partial Fraction Decomposition
- **Spot it:** Polynomial divided by $(x - r)$ or $(ax - b)$ with unknown coefficients $a, b, k$; or rational function $\frac{P(x)}{Q(x)}$ to split into $A/(x-r) + \dots$.
- **3-Minute Steps:**
  1. Remainder / Factor: set divisor $= 0$ to get $x = r$; set $f(r) = R$ (or $0$ for a factor).
  2. Partial fractions: check $\deg P < \deg Q$; get every **non-repeated** factor and **highest power** of repeated factors by Heaviside cover-up at each root.
  3. Find remaining constants by matching the highest-degree coefficient ($x^{n-1}$) and evaluating at $x = 0$ or $x = 1$.
- **Traps & conventions:** For $(x + a)$, the root is $x = -a$, not $+a$. For an irreducible quadratic $(ax^2 + bx + c)^k$, the numerator is linear ($Bx + C$), never just $B$.
- **Sanity check:** Plug a non-root value like $x = 0$ or $x = 2$ into both the original fraction and your decomposed sum; they must match identically.

### Pattern 2: Binomial Expansion (Specific Term, Sum of Coefficients, Sum of Exponents)
- **Spot it:** $(Ax^a + By^b)^n$ asking for the $r$-th term, term with $x^m$, middle term, sum of coefficients, or sum of exponents.
- **3-Minute Steps:**
  1. $r$-th term: write $T_r = \binom{n}{r-1} A^{n-r+1} B^{r-1}$; for term with $x^m$, write the $x$-exponent as a linear function of $k = r - 1$ and solve for $k$.
  2. Sum of coefficients: set **every variable $= 1$**.
  3. Sum of exponents: compute $S = \frac{n(n+1)}{2}(a + b)$ (carrying negative sign on denominator exponents).
- **Traps & conventions:** Using $r$ instead of $r - 1$ in $\binom{n}{r-1}$ shifts the answer by one term; using $n(n+1)$ when variable exponents are not $1$ fails on fractional/higher powers like $(5x^2 - 1/\sqrt{x})^8$.
- **Sanity check:** Coefficient count is $n + 1$, and $k$ must be an integer in $0 \le k \le n$.

### Pattern 3: Extraneous Roots in Logarithmic and Radical Equations
- **Spot it:** $\log_b(\dots) + \log_b(\dots) = c$, $\sqrt{f(x)} = g(x)$, or $x^{x^{x^{\dots}}} = k$.
- **3-Minute Steps:**
  1. Combine logs or isolate the radical, transform to polynomial form, and solve all roots.
  2. Reject any root making a log argument $\le 0$ or making a principal square root equal a negative RHS.
  3. For infinite power towers $x^{x^{x^{\dots}}} = k$ on the board exam, apply $x^k = k \implies x = k^{1/k}$.
- **Traps & conventions:** Answer choices almost always include the extraneous root (e.g., `"4 and -5"` vs `"4 only"`). For infinite power towers, note the mathematical convergence bound $L \le e$ vs the board formal shortcut $x = k^{1/k}$.
- **Sanity check:** Plug each surviving root directly back into the **original** un-squared, un-combined equation.

### Pattern 4: Clock Hands and Relative-Rate Motion / Harmonic Mean
- **Spot it:** "hands opposite / perpendicular / $60^\circ$ apart after $H$:00" or "half distance at $v_1$, half at $v_2$".
- **3-Minute Steps:**
  1. Clock: let $x$ be minutes after $H$:00 ($0 < x < 60$). Hour hand sits at $5H + \frac{x}{12}$ spaces; minute hand at $x$ spaces; target separation $\Delta = \text{deg}/6$ spaces.
  2. Solve $\left|x - \left(5H + \frac{x}{12}\right)\right| = \Delta$, picking the sign matching "first time" (hour ahead if $5H > \Delta$) vs "second time" (minute ahead).
  3. Equal-distance two-speed trip: apply $v_{\text{avg}} = \frac{2v_1 v_2}{v_1 + v_2}$.
- **Traps & conventions:** Never divide by $12$ and forget the $11/12$ denominator ($t = \frac{12}{11}(5H \pm \Delta)$); never take $(v_1 + v_2)/2$ for equal distances.
- **Sanity check:** Clock time differences between successive alignments are $\frac{720}{11} \approx 65.45\text{ min}$, and harmonic mean is always strictly less than the arithmetic mean when $v_1 \ne v_2$.

### Pattern 5: Work, Mixture, and Venn Diagrams
- **Spot it:** Crew rates / joint completion times; mixing concentrations; survey overlaps across 2 or 3 categories.
- **3-Minute Steps:**
  1. Work: sum rates $\sum \frac{1}{t_i} = \frac{1}{T}$ (divide pairwise sums by $2$), or convert to $\text{man}\cdot\text{hours}/\text{unit output}$.
  2. Mixture: write $V_{\text{total}} = \sum V_i$ and $\sum c_i V_i = c_{\text{mix}} V_{\text{total}}$ with $c_i$ in decimals.
  3. Venn: fill $A \cap B \cap C$ first, subtract it from all three pairwise intersections, subtract inner pieces from each set total, and equate sum of all 7 regions to $U$ (minus "neither").
- **Traps & conventions:** Mixing decimal and percentage forms on opposite sides of a mixture equation causes a $100\times$ factor slip; adding pairwise Venn overlaps without subtracting the triple overlap double-counts the center.
- **Sanity check:** Mixture concentration must lie strictly between the lowest and highest input concentrations; combined work time must be shorter than the fastest single worker's time.

---

## Appendix A. Formula sheet

| Category | Formula | Symbols & Units |
|---|---|---|
| **Errors** | $\varepsilon_a = |x_t - x_a|,\quad \%\text{Err} = \frac{\varepsilon_a}{|x_t|}\times 100\%$ | $x_t$ true, $x_a$ approx (same units) |
| **GCF & LCM** | $\text{GCF}(a,b)\cdot\text{LCM}(a,b) = ab$ | $a, b \in \mathbb{Z}^+$ |
| **Exponents** | $x^m x^n = x^{m+n},\ (x^m)^n = x^{mn},\ x^{m/n} = \sqrt[n]{x^m}$ | $x > 0$ for even $n$ |
| **Logarithms** | $\log_b(xy) = \log_b x + \log_b y,\quad \log_b x = \frac{\ln x}{\ln b}$ | $b > 0,\ b \ne 1,\ x, y > 0$ |
| **Binomial $r$-th term** | $T_r = \binom{n}{r-1} A^{n-r+1} B^{r-1}$ | $n \in \mathbb{Z}^+,\ 1 \le r \le n+1$ |
| **Binomial sums** | $\text{Sum coeff} = P(1);\quad \text{Sum exp} = \frac{n(n+1)}{2}(a+b)$ | $(c_1 x^a + c_2 y^b)^n$ |
| **Quadratic** | $x = \frac{-B \pm \sqrt{B^2 - 4AC}}{2A},\quad \Delta = B^2 - 4AC$ | $A \ne 0$ |
| **Quadratic Vieta** | $x_1 + x_2 = -\frac{B}{A},\quad x_1 x_2 = \frac{C}{A}$ | Roots $x_1, x_2$ |
| **Cardan's Cubic** | $Q = \frac{3b-a^2}{9},\ R = \frac{9ab-27c-2a^3}{54},\ D = Q^3+R^2$ | $x^3 + ax^2 + bx + c = 0$ |
| **Cardan Trig ($D<0$)** | $x_k = 2\sqrt{-Q}\cos\left(\frac{\theta}{3} + (k-1)120^\circ\right) - \frac{a}{3},\ \cos\theta = \frac{-R}{\sqrt{-Q^3}}$ | $k = 1, 2, 3$ |
| **Venn (3 sets)** | $n(A\cup B\cup C) = \sum n(A) - \sum n(A\cap B) + n(A\cap B\cap C)$ | Cardinalities (counts) |
| **Variation** | Direct $y = kx$;\ Inverse $y = k/x$;\ Joint $z = kxy$ | $k \ne 0$ proportionality const |
| **Work rate** | $\sum \frac{1}{t_i} = \frac{1}{T}$ | $t_i, T$ in same time unit |
| **Mixture** | $\sum c_i Q_i = c_{\text{mix}}\sum Q_i$ | $c_i$ decimal, $Q_i$ vol/mass |
| **Clock hands** | $\left|x - \left(5H + \frac{x}{12}\right)\right| = \frac{\Delta\theta^\circ}{6^\circ}$ | $x$ min after $H$:00 |
| **Harmonic mean** | $v_{\text{avg}} = \frac{2v_1 v_2}{v_1 + v_2}$ | Equal-distance segments |

---

## Appendix B. Board traps

1. **Treating $1$ as a prime number:** $1$ is neither prime nor composite; $2$ is the smallest and only even prime *(Section 1.1; corrected from Capote & Mandawe p. 2)*.
2. **Even-root sign slip ($\sqrt{x^2} = x$):** For real $x$, $\sqrt[n]{x^n} = |x|$ whenever $n$ is even; writing $x$ loses the sign when $x < 0$ *(Section 1.2)*.
3. **Retaining extraneous roots from squaring or combining logs:** Always substitute roots back into the un-squared radical equation or check every original log argument $> 0$ *(Worked Examples 3 and 5)*.
4. **Infinite vs. finite power tower confusion:** Board problems evaluate infinite $x^{x^{x^{\dots}}} = k$ via $x^k = k$, whereas finite $x^{(x^x)} = k$ requires numerical solution, and mathematically true convergence requires $L \le e$ *(Worked Example 4)*.
5. **Leading-zero and whole-number trailing-zero sig-fig errors:** Leading zeros ($0.0052 \to 2$ sig figs) are never significant; trailing zeros after a decimal point ($12.40 \to 4$ sig figs) are always significant *(Section 1.1)*.
6. **Logarithm of a negative number:** Undefined in $\mathbb{R}$, **complex number** in $\mathbb{C}$ ($\ln(-N) = \ln N + i\pi$), not "zero" or "negative" *(Section 1.2)*.
7. **Sum of exponents formula $n(n+1)$ applied to general powers:** $n(n+1)$ works only when both variables have exponent $1$; use $\frac{n(n+1)}{2}(a + b)$ for $(c_1 x^a + c_2 y^b)^n$ *(Worked Example 9)*.
8. **Sum of coefficients vs. variable-term coefficients:** Setting $x = 1$ includes the constant term $P(0)$; subtract $P(0)$ only if the problem excludes the constant term *(Section 1.4)*.
9. **Missing cube-root index in Cardan's $S$ and $T$:** $S$ and $T$ are **cube roots** $\sqrt[3]{R \pm \sqrt{Q^3 + R^2}}$, not square roots *(Section 1.5; corrected from Capote & Mandawe p. 22)*.
10. **Partial fraction numerator for irreducible quadratics:** A factor $(ax^2 + bx + c)$ takes a linear numerator $Bx + C$, not a constant $B$, and $\deg P \ge \deg Q$ requires polynomial long division first *(Section 1.6)*.
11. **Multiplying an inequality by a negative or variable factor:** Multiplying or dividing by a negative number flips the inequality sign; variable denominators require sign-case splitting *(Section 2.2)*.
12. **Arithmetic mean on equal-distance speed problems:** Equal distances use the **harmonic mean** $\frac{2v_1 v_2}{v_1 + v_2}$, whereas equal time intervals use the arithmetic mean $\frac{v_1 + v_2}{2}$ *(Worked Example 25)*.
13. **Clock-hand relative speed denominator:** The minute hand gains $\frac{11}{12}$ minute spaces per minute ($5.5^\circ/\text{min}$), not $1$ space/min; divide by $11$, not $12$ *(Worked Example 23)*.
14. **Profit on cost vs. profit on selling price:** Standard Philippine board pricing problems compute profit as a percentage of **capital (cost)** and discount as a percentage of **selling price** unless explicitly stated otherwise *(Worked Example 26)*.

---

## Appendix C. Source index

**Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 1: Algebra (PDF pp. 12–33 / Book pp. 1–44)**

| PDF Page | Book Pages | Source Content | Where Covered in Pack |
|---|---|---|---|
| 12 | 1–2 | Properties of Real Numbers; Sets of Numbers hierarchy | Section 1.1 (Axioms & Number Classification; `1` prime error footnoted) |
| 13 | 3–4 | Laws of Exponents; Laws of Radicals; Special Products; Grouping; Factoring (1–5) | Sections 1.2, 1.3 |
| 14 | 5–6 | Factoring (6–16); Common Factor; GCF (108 & 60); Multiple of a Number | Sections 1.1, 1.3; Worked Example 1 |
| 15 | 7–8 | Common Multiple example; Pascal's Triangle; Binomial Properties; $y^r$ Term | Sections 1.1, 1.4 |
| 16 | 9–10 | Term with $x^6$; $r$-th term; 6th term of $(1/2a - 3)^{16}$; Sum of Exponents; Sum of Coefficients | Section 1.4; Worked Examples 8, 9 |
| 17 | 11–12 | Sum of Coefficients $(x+y-z)^8$; Arithmetic Progression | Worked Example 9; AP skipped (Pack 2: Sequences & Progressions) |
| 18 | 13–14 | Geometric Progression; Infinite GP; Harmonic Progression; Permutations | Skipped (GP/HP in Pack 2; Permutations in Engineering Data Analysis) |
| 19 | 15–16 | Permutations with alike objects; Cyclic permutations; Combinations | Skipped (Engineering Data Analysis: Permutations & Combinations) |
| 20 | 17–18 | Theory of Sets; Union, Intersection, Difference, Complement; Venn-Euler diagrams | Section 2.1 |
| 21 | 19–20 | Venn-Euler Difference & Complement; 2-Set & 3-Set ME Board Venn Examples | Section 2.1; Figure `1-02-venn-three-sets.png`; Worked Example 16 |
| 22 | 21–22 | Quadratic Equation, Discriminant, Sum/Product of Roots; Cardan's Method | Section 1.5; Figure `1-01-quadratic-discriminant.png`; Cardan cube-root fix footnoted |
| 23 | 23–24 | Cardan $D<0$ Trig Form & Vieta; Ferrari's Quartic Method; Quintic Note | Section 1.5; Worked Example 11 |
| 24 | 25–26 | Abel-Ruffini Note; Factor & Remainder Theorems; Synthetic Division; Linear Systems | Sections 1.3, 1.5, 1.6; Worked Examples 6, 7 |
| 25 | 27–28 | 3x3 Linear System Elimination & Flowchart; Homogeneous System $y = vx$ | Section 1.6; Worked Examples 12, 13 |
| 26 | 29–30 | Homogeneous System solution; Proportion & 7 Properties of Proportions | Sections 1.6, 2.3; Worked Example 13 |
| 27 | 31–32 | Joint Proportion; Direct/Inverse/Joint Variation; Inequalities; Age Modifiers | Sections 2.2, 2.3, 3.1; Worked Example 18 |
| 28 | 33–34 | Age Problem (Kim & Kevin); Work Problems (Cases 1–3, A & B / B & C / C & A start) | Sections 3.1, 3.2; Worked Examples 19, 20 |
| 29 | 35–36 | Work Problem solution (19 days); Mixture Balance & Salt Solution Problem; Clock Intro | Sections 3.2, 3.3, 3.4; Worked Examples 20, 22 |
| 30 | 37–38 | Clock Hand Travel & 7:00 Opposite Problem; Rate Formula & Train Problem statement | Sections 3.4, 3.5; Figure `1-03-clock-angle-geometry.png`; Worked Example 23 |
| 31 | 39–40 | Train Problem Case I ($t_{\text{planned}} = 4\text{ h}$) and Case II ($V_1 = 200/9\text{ mph}$) | Section 3.5; Worked Example 24 |
| 32 | 41–42 | Train Distance ($800/9\text{ mi}$); Cost & Investment (PHP 325); Digit Problem (63) | Sections 3.5, 3.6; Worked Examples 24, 26, 27 |
| 33 | 43–44 | Fraction Problem ($5/13$); Diophantine Equations ($16$ radios, $4$ clocks, $80$ flashlights) | Section 3.6; Worked Example 27 |

---

[^prime-tree]: Capote & Mandawe (book p. 2; PDF p. 12) places `1, 3, 5, ..., 2n+1` under "Prime odd" in the Sets of Numbers diagram. By standard definition, $1$ is neither prime nor composite, and $2n+1$ generates all positive odd integers (including odd composites such as $9, 15, 21$).
[^gcf-tree]: Capote & Mandawe (book p. 6; PDF p. 14) truncates the top circle of the $108$ factor tree as `10` (the downward branches $54 \times 2 \to 27 \times 2 \to 9 \times 3 \to 3 \times 3$ confirm $108$) and states "the smallest factor common to both" instead of common prime factors with the **smallest exponent**.
[^even-radical]: Capote & Mandawe (book p. 3; PDF p. 13) prints $\sqrt[n]{x^n} = x$ unconditionally. Over the reals, this identity holds when $n$ is odd or $x \ge 0$, whereas even $n$ requires $\sqrt[n]{x^n} = |x|$.
[^power-tower]: Standard Euler convergence analysis shows $x^{x^{x^{\dots}}}$ converges on $\mathbb{R}$ only for $e^{-e} \le x \le e^{1/e}$, with limit $L \in [e^{-1}, e]$. When $x = 10^{1/10} \approx 1.258925$ is iterated as $x_{n+1} = x^{x_n}$, the sequence converges to $L_1 \approx 1.371289$ rather than $10$; Philippine board problems nonetheless treat $x^{10} = 10 \implies x = 1.258925$ as the standard answer.
[^cardan-cuberoot]: Capote & Mandawe (book p. 22; PDF p. 22) omits the cube-root index in $S$ and $T$, printing square roots $\sqrt{R \pm \sqrt{Q^3 + R^2}}$ instead of the required cube roots $\sqrt[3]{R \pm \sqrt{Q^3 + R^2}}$.
[^cardan-theta]: Capote & Mandawe (book p. 23; PDF p. 23) omits the angle symbol $\theta$ in $\cos = \frac{-R}{\sqrt{-Q^3}}$; the intended relation is $\cos\theta = \frac{-R}{\sqrt{-Q^3}}$.
[^ferrari-sign]: Capote & Mandawe (book p. 24; PDF p. 23) writes $\pm$ independently in both parenthetical terms of the factored quadratics. The two $\pm$ signs are coupled: if the $x$-coefficient uses $+\sqrt{a^2 - 4b + 4y}$, the constant term uses $+\sqrt{y^2 - 4d}$ when $ay - 2c > 0$ and $-\sqrt{y^2 - 4d}$ when $ay - 2c < 0$.
[^elim-label]: Capote & Mandawe (book p. 28; PDF p. 25) writes "eliminate z: (subtraction)" and then negates equation $A$ (`-9x - 8z = -1`) and adds `24x + 8z = -8` to obtain $15x = -9$. Both $4(B) - (A)$ and $-A + 4B$ give the same exact result $x = -3/5$.
[^prop-alt]: Capote & Mandawe (book p. 30; PDF p. 26) prints "Proportion by alteration" for the standard English term **alternation** ($\frac{a}{c} = \frac{b}{d}$).
[^mixture-pct]: Capote & Mandawe (book p. 36; PDF p. 29) writes $0.25(10) + 0.35(15) + 0.10(30) = 55x$ and states $x = 19.55\%$, mixing decimal coefficients on the left with a percent value on the right; solving for decimal $c_{\text{mix}} = 0.195455$ and converting to $19.55\%$ keeps units consistent.
[^train-m]: Capote & Mandawe (book p. 40; PDF p. 31) labels the $50$-mile interval in the Case II diagram as `50 m` and `V1 = V2` (the text on book p. 38 confirms $50\text{ miles}$ traveled at normal speed $V_1$ before the reduced-speed segment).
