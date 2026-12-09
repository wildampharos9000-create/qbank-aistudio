---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Advanced Mathematics for ME
topic: "Advanced math: matrices, vectors & complex numbers"
subtopic:
  - "Matrices & determinants"
  - "Vectors"
  - "Complex numbers"
  - "Hyperbolic & special functions"
concepts:
  - matrix types, operations, transpose and non-commutative multiplication
  - determinants, minors, cofactors, Sarrus's rule and pivotal condensation
  - classical adjoint, matrix inverse and Cramer's rule
  - eigenvalues, eigenvectors, characteristic polynomial, Spectral Theorem and Jordan Canonical Form
  - 3D vector algebra, unit vectors, dot product, cross product, projections and triple products
  - vector-valued functions, gradient, divergence, curl, Laplacian and conservative line integrals
  - complex numbers in rectangular, polar and exponential forms on the Argand diagram
  - De Moivre's theorem, nth roots, complex logarithms, complex powers and complex trigonometry
  - analytic functions, Cauchy-Riemann equations, complex power series, Cauchy's integral formula and residue calculus
  - hyperbolic functions, inverse hyperbolic logarithms, Gamma function, Beta function and error functions
sources:
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 10, pp. 244-290 (PDF pp. 133-155)"
  - "AERC Review Handout, Day 01 (Matrices), pp. 3-4"
  - "AERC Review Handout, Day 02 (Complex Numbers & Vectors), pp. 1-3"
  - "MESL Formula Summary (Secret.pdf), pp. 2-3"
status: unread
board-subject: MESL
tags:
  - advanced-mathematics
  - linear-algebra
  - matrices
  - vectors
  - complex-numbers
  - hyperbolic-functions
  - reading-pack
semester: 2nd Year - 2nd Semester
needs:
  - "[[Algebra and Equations]]"
  - "[[Plane and Spherical Trigonometry]]"
---

# Advanced math: matrices, vectors and complex numbers

> [!abstract] Overview
> - **Section 1** builds matrix algebra, matrix classifications, determinant theorems, cofactor expansion, pivotal element condensation, the classical adjoint, and matrix inversion (Worked Examples 1 and 2).
> - **Section 2** develops vector spaces, rank, eigenvalues and eigenvectors, diagonalization, the Spectral Theorem for symmetric and Hermitian matrices, and Jordan Canonical Form for defective matrices (Worked Example 3).
> - **Section 3** covers 3D vector algebra, unit vectors, dot and cross products, projections, scalar and vector triple products, differential operators ($\nabla f$, $\nabla \cdot \mathbf{F}$, $\nabla \times \mathbf{F}$), and line integrals of conservative fields (Worked Examples 4 and 5).
> - **Section 4** develops complex numbers in rectangular, polar, and exponential forms, De Moivre's theorem for powers and $n$-th roots, complex logarithms, complex powers, and trigonometric functions of complex variables (Worked Examples 6 and 7).
> - **Section 5** covers analytic functions, Cauchy-Riemann equations, complex power series, isolated singularities, Cauchy's Integral Theorem and Formula, and Residue Calculus for contour and real improper integrals (Worked Example 8).
> - **Section 6** covers hyperbolic functions, inverse hyperbolic logarithmic identities, the Gamma and Beta functions, and special engineering integrals including the error function and Fresnel integrals (Worked Example 9).
> - **Section 7**, the **Board-Exam Solving Guide (Under 3 Minutes)**, and **Appendices A through C** provide seven folded self-checks, fast exam templates, a consolidated formula sheet, board traps, and the source and figure index.

**Sources.** Core board formulas and worked problems come from Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences: Formulas & Principles*, Chapter 10 (cited as *(Capote & Mandawe Ch. 10, p. x)*), Alcorcon Engineering Review Center handouts (cited as *(AERC Day 01, p. x)* and *(AERC Day 02, p. x)*), and the MESL formula sheet (cited as *(Secret.pdf, p. x)*). Where a review source omits a theoretical condition or prints a convention that differs from standard engineering mathematics texts (such as Erwin Kreyszig, *Advanced Engineering Mathematics*), the standard mathematical statement appears in the text and the source discrepancy is recorded in a footnote.

**How to read this pack.** Sections 1 through 3 cover linear algebra and vector methods, moving from matrix arithmetic to eigenvalues and vector calculus. Sections 4 and 5 develop complex numbers from Argand geometry through residue integration. Section 6 connects exponential identities to hyperbolic functions and the Gamma and Beta integrals. Work through the nine examples sequentially; later sections reuse determinant expansions, polar conversions, and Euler's identity.

**Assumed background.** Simultaneous linear equations and basic determinants from [[Algebra and Equations]], trigonometric identities and inverse functions from [[Plane and Spherical Trigonometry]], and partial differentiation from [[Partial Differentiation]] for the differential vector operators in Section 3.4 and the Cauchy-Riemann equations in Section 5.1. Laplace transforms are covered in [[Laplace Transforms]], and Fourier series, partial differential equations, and numerical methods continue in [[Fourier analysis, PDEs & numerical methods]].

## 1. Matrices, determinants and inverses

> [!tip] Quick fact
> - Matrix multiplication is **not commutative**: in general, $AB \neq BA$, and $AB$ is defined only when the number of columns of $A$ equals the number of rows of $B$.
> - A square matrix $A$ is invertible (nonsingular) if and only if $\det(A) \neq 0$.
> - Scaling a single row or column by $k$ multiplies the determinant by $k$; scaling an entire $n \times n$ matrix $A$ by $k$ gives $\det(kA) = k^n \det(A)$.
> - The classical adjoint $\operatorname{adj}(A)$ is the **transpose** of the cofactor matrix, and $A^{-1} = \operatorname{adj}(A) / \det(A)$.

### 1.1 Matrix structure and classification

A **matrix** is a rectangular array of real or complex entries arranged in $m$ rows and $n$ columns, written $A = [a_{ij}]$ of order (dimension) $m \times n$, where $i$ indexes the row and $j$ indexes the column *(Capote & Mandawe Ch. 10, p. 279)*.

> [!info] Transpose and conjugate transpose
> The **transpose** $A^T$ of an $m \times n$ matrix $A$ is the $n \times m$ matrix obtained by interchanging rows and columns, so $(A^T)_{ij} = a_{ji}$. For complex matrices, the **conjugate transpose** (Hermitian adjoint) is $A^* = A^H = \overline{A}^T$.
>
> Key property: $(AB)^T = B^T A^T$ and $(AB)^* = B^* A^*$.
>
> *(AERC Day 01, p. 3; Capote & Mandawe Ch. 10, p. 285)*

| Matrix Type | Defining Condition | Structural Example / Property |
|---|---|---|
| **Row / Column matrix** | Order $1 \times n$ (row) or $m \times 1$ (column) | Represents row or column vectors |
| **Square matrix** | Order $n \times n$ ($m = n$) | Possesses a main (principal) diagonal $a_{11}, a_{22}, \dots, a_{nn}$ |
| **Upper / Lower triangular** | $a_{ij} = 0$ for $i > j$ (upper) or $i < j$ (lower) | Determinant equals the product of main diagonal entries |
| **Diagonal matrix** | Square matrix with $a_{ij} = 0$ for all $i \neq j$[^diag-def] | Both above and below the principal diagonal are zero |
| **Scalar / Identity ($I_n$)** | Diagonal matrix with equal diagonal entries $c$ (or $c = 1$ for $I_n$) | $A I_n = I_n A = A$ |
| **Null (Zero) matrix** | $a_{ij} = 0$ for all $i, j$ | Additive identity: $A + 0 = A$ |
| **Symmetric / Skew-symmetric** | $A^T = A$ (symmetric) or $A^T = -A$ (skew-symmetric) | Diagonal entries of a real skew-symmetric matrix are all $0$ |
| **Hermitian / Skew-Hermitian** | $A^* = A$ (Hermitian) or $A^* = -A$ (skew-Hermitian) | Complex generalizations of symmetric and skew-symmetric matrices |
| **Orthogonal / Unitary** | $A^T A = I$ (real orthogonal) or $A^* A = I$ (complex unitary) | $A^{-1} = A^T$ (or $A^*$); preserves vector lengths; $|\det(A)| = 1$ |

*(Capote & Mandawe Ch. 10, pp. 280-282)*

### 1.2 Matrix operations

Two matrices $A$ and $B$ are **equal** if they have the same order $m \times n$ and $a_{ij} = b_{ij}$ for every entry. **Addition and subtraction** require matching orders and proceed entry by entry: $(A \pm B)_{ij} = a_{ij} \pm b_{ij}$ *(Capote & Mandawe Ch. 10, pp. 282-284)*.

For **matrix multiplication** $C = AB$, the inner dimensions must match: if $A$ is $m \times p$ and $B$ is $p \times n$, then $C$ is $m \times n$ with entries:

$$c_{ij} = \sum_{k=1}^{p} a_{ik} b_{kj}$$

Matrix multiplication is associative, $(AB)C = A(BC)$, and distributive over addition, $A(B + C) = AB + AC$, but **not commutative**: $AB \neq BA$ in general, and $AB = 0$ does not imply $A = 0$ or $B = 0$ *(Capote & Mandawe Ch. 10, pp. 284-285)*.

### 1.3 Determinants, cofactors and pivotal condensation

A **determinant** $\det(A)$ or $|A|$ maps every $n \times n$ square matrix to a single scalar that measures the signed volume scaling factor of the linear transformation $A$ *(Capote & Mandawe Ch. 10, p. 271)*.

- **Order 2 ($2 \times 2$):** $\det(A) = a_{11}a_{22} - a_{12}a_{21}$ (2 terms).
- **Order 3 ($3 \times 3$, Sarrus's rule):** repeat the first two columns to the right, sum the three downward diagonal products, and subtract the three upward diagonal products (6 terms). Sarrus's rule works **only** for $3 \times 3$ matrices; never apply it to $4 \times 4$ matrices.
- **General order $n$ (Laplace / cofactor expansion):** expanding along any row $i$ or any column $j$:

$$\det(A) = \sum_{j=1}^{n} a_{ij} C_{ij} = \sum_{i=1}^{n} a_{ij} C_{ij}$$

where the **minor** $M_{ij}$ is the $(n-1) \times (n-1)$ determinant formed by deleting row $i$ and column $j$, and the **cofactor** is the signed minor $C_{ij} = (-1)^{i+j} M_{ij}$ *(Capote & Mandawe Ch. 10, pp. 272-274, 277; AERC Day 01, p. 4)*.

The checkerboard sign pattern $(-1)^{i+j}$ starts with $+$ at $(1,1)$ and alternates horizontally and vertically. For $3 \times 3$, the signs are $+, -, +$ on row 1; $-, +, -$ on row 2; and $+, -, +$ on row 3.

**Eight core theorems of determinants** *(Capote & Mandawe Ch. 10, pp. 274-277; AERC Day 01, p. 3)*:
1. A determinant of order $n$ expands into $n!$ elementary product terms.
2. $\det(A^T) = \det(A)$ (interchanging rows and columns leaves the value unchanged).
3. Swapping any two rows or any two columns multiplies the determinant by $-1$.
4. If any row or column consists entirely of zeros, $\det(A) = 0$.
5. If two rows or two columns are identical or proportional, $\det(A) = 0$.
6. Multiplying one row or one column by a scalar $k$ multiplies the determinant by $k$. Consequently, for an $n \times n$ matrix, $\det(kA) = k^n \det(A)$.
7. Adding a scalar multiple of one row (or column) to another row (or column) leaves $\det(A)$ **unchanged**.
8. $\det(AB) = \det(A)\det(B)$, and $\det(A^{-1}) = 1 / \det(A)$.

**Pivotal element condensation (Chio's method)** reduces an $n \times n$ determinant (especially $4 \times 4$) to order $n - 1$ by choosing a convenient nonzero pivot $a_{pq}$ (ideally $a_{pq} = 1$) and forming $(n-1) \times (n-1)$ determinants of $2 \times 2$ blocks *(Capote & Mandawe Ch. 10, pp. 278-279; Secret.pdf, p. 2)*:

$$\det(A) = \frac{(-1)^{p+q}}{a_{pq}^{n-2}} \det\left[\, a_{pq} a_{ij} - a_{iq} a_{pj} \,\right]_{i \neq p,\; j \neq q}$$

When $a_{pq} = 1$, the denominator $a_{pq}^{n-2}$ equals $1$, so each reduced entry is simply $a_{ij} - a_{iq} a_{pj}$ multiplied by the single sign factor $(-1)^{p+q}$.

### 1.4 Adjoint, matrix inverse and Cramer's rule

> [!info] Classical adjoint and inverse matrix
> The **classical adjoint** (or **adjugate**) of a square matrix $A$ is the transpose of its cofactor matrix: $\operatorname{adj}(A) = C^T$. If $\det(A) \neq 0$, the unique **inverse matrix** $A^{-1}$ satisfying $A A^{-1} = A^{-1} A = I$ is:
>
> Formula: $A^{-1} = \frac{1}{\det(A)} \operatorname{adj}(A)$
>
> Special $2 \times 2$ shortcut: for $A = \begin{pmatrix} a & b \\ c & d \end{pmatrix}$, $A^{-1} = \frac{1}{ad - bc} \begin{pmatrix} d & -b \\ -c & a \end{pmatrix}$ (swap main diagonal, negate off-diagonal, divide by determinant).
>
> *(AERC Day 01, p. 4; Capote & Mandawe Ch. 10, p. 285; Secret.pdf, p. 2)*

A square matrix with $\det(A) = 0$ is **singular** and has no inverse. Because matrix multiplication is not commutative, there is no single "matrix division" $A/B$: right-multiplication by $B^{-1}$ gives $A B^{-1}$, whereas left-multiplication gives $B^{-1} A$, and these are generally distinct.[^mat-div]

For a square linear system $A\mathbf{x} = \mathbf{b}$ with $\det(A) \neq 0$, **Cramer's rule** solves for each unknown directly as $x_k = \det(A_k) / \det(A)$, where $A_k$ is formed by replacing column $k$ of $A$ with $\mathbf{b}$.

> [!example] Worked Example 1. Determinants, matrix product, adjoint, inverse and pivotal condensation (AERC Day 01, p. 4; Capote & Mandawe Ch. 10, p. 279)
> **(a)** Given $A = \begin{pmatrix} 1 & 6 & 0 \\ 4 & 2 & 7 \\ 0 & 5 & 3 \end{pmatrix}$ and $B = \begin{pmatrix} 1 & -2 & -4 \\ -3 & 6 & -7 \\ 4 & -4 & -6 \end{pmatrix}$, find $\det(A)$, $\det(B)$, $AB$, $B^T$, $\operatorname{adj}(A)$, and $A^{-1}$.
> **(b)** Evaluate the $4 \times 4$ determinant $D = \begin{vmatrix} 4 & -1 & 2 & 3 \\ 2 & 0 & 2 & 1 \\ 10 & 3 & 0 & 1 \\ 14 & 2 & 4 & 5 \end{vmatrix}$ by pivotal condensation.
> **(c)** Given $\det(A_4) = -40$ for a $4 \times 4$ matrix $A_4$, find $\det(B_4)$ if $B_4$ is identical to $A_4$ except that row 1 is divided by $2$.
>
> **Basis:** Exact cofactor expansion, $A^{-1} = \operatorname{adj}(A)/\det(A)$, and pivotal condensation about a unit entry.
>
> **Part (a): Determinants of $A$ and $B$**
> Expand $\det(A)$ along row 1 (which contains a zero at $a_{13}$):
> $\det(A) = 1\begin{vmatrix} 2 & 7 \\ 5 & 3 \end{vmatrix} - 6\begin{vmatrix} 4 & 7 \\ 0 & 3 \end{vmatrix} + 0$
> $\det(A) = 1(6 - 35) - 6(12 - 0) = -29 - 72 = -101$
>
> Expand $\det(B)$ along row 1:
> $\det(B) = 1\begin{vmatrix} 6 & -7 \\ -4 & -6 \end{vmatrix} - (-2)\begin{vmatrix} -3 & -7 \\ 4 & -6 \end{vmatrix} + (-4)\begin{vmatrix} -3 & 6 \\ 4 & -4 \end{vmatrix}$
> $\det(B) = 1(-36 - 28) + 2(18 + 28) - 4(12 - 24) = -64 + 92 + 48 = 76$
>
> **Part (a): Matrix product $AB$ and transpose $B^T$**
> Compute each entry $(AB)_{ij}$ by row-times-column dot products:
> Row 1: $1(1)+6(-3)+0(4) = -17$; $1(-2)+6(6)+0(-4) = 34$; $1(-4)+6(-7)+0(-6) = -46$
> Row 2: $4(1)+2(-3)+7(4) = 26$; $4(-2)+2(6)+7(-4) = -24$; $4(-4)+2(-7)+7(-6) = -72$
> Row 3: $0(1)+5(-3)+3(4) = -3$; $0(-2)+5(6)+3(-4) = 18$; $0(-4)+5(-7)+3(-6) = -53$
> $AB = \begin{pmatrix} -17 & 34 & -46 \\ 26 & -24 & -72 \\ -3 & 18 & -53 \end{pmatrix}$ and $B^T = \begin{pmatrix} 1 & -3 & 4 \\ -2 & 6 & -4 \\ -4 & -7 & -6 \end{pmatrix}$
>
> **Part (a): Cofactor matrix $C$, classical adjoint $\operatorname{adj}(A)$, and inverse $A^{-1}$**
> $C_{11} = +(6 - 35) = -29$, $C_{12} = -(12 - 0) = -12$, $C_{13} = +(20 - 0) = 20$
> $C_{21} = -(18 - 0) = -18$, $C_{22} = +(3 - 0) = 3$, $C_{23} = -(5 - 0) = -5$
> $C_{31} = +(42 - 0) = 42$, $C_{32} = -(7 - 0) = -7$, $C_{33} = +(2 - 24) = -22$
> $\operatorname{adj}(A) = C^T = \begin{pmatrix} -29 & -18 & 42 \\ -12 & 3 & -7 \\ 20 & -5 & -22 \end{pmatrix}$
> $A^{-1} = \frac{1}{-101}\begin{pmatrix} -29 & -18 & 42 \\ -12 & 3 & -7 \\ 20 & -5 & -22 \end{pmatrix} \approx \begin{pmatrix} 0.2871 & 0.1782 & -0.4158 \\ 0.1188 & -0.0297 & 0.0693 \\ -0.1980 & 0.0495 & 0.2178 \end{pmatrix}$
>
> **Part (b): $4 \times 4$ pivotal condensation**
> Select pivot $a_{34} = 1$ (row $p = 3$, column $q = 4$). The sign factor is $(-1)^{3+4} = -1$:
> $D = (-1) \begin{vmatrix} 4 - 3(10) & -1 - 3(3) & 2 - 3(0) \\ 2 - 1(10) & 0 - 1(3) & 2 - 1(0) \\ 14 - 5(10) & 2 - 5(3) & 4 - 5(0) \end{vmatrix} = -\begin{vmatrix} -26 & -10 & 2 \\ -8 & -3 & 2 \\ -36 & -13 & 4 \end{vmatrix}$
> Apply Sarrus's rule to the $3 \times 3$ determinant:
> Downward sum $= (-26)(-3)(4) + (-10)(2)(-36) + (2)(-8)(-13) = 312 + 720 + 208 = 1{,}240$
> Upward sum $= (-36)(-3)(2) + (-13)(2)(-26) + (4)(-8)(-10) = 216 + 676 + 320 = 1{,}212$
> $D = -(1{,}240 - 1{,}212) = -28$
>
> **Part (c): Single-row scaling**
> Multiplying row 1 of $A_4$ by $k = 1/2$ multiplies the determinant by $1/2$:
> $\det(B_4) = \frac{1}{2}(-40) = -20$
>
> > [!success] Answer
> > **(a)** $\det(A) = -101$; $\det(B) = 76$; $AB = \begin{pmatrix} -17 & 34 & -46 \\ 26 & -24 & -72 \\ -3 & 18 & -53 \end{pmatrix}$; $\operatorname{adj}(A) = \begin{pmatrix} -29 & -18 & 42 \\ -12 & 3 & -7 \\ 20 & -5 & -22 \end{pmatrix}$; $A^{-1} = -\frac{1}{101}\operatorname{adj}(A)$.
> > **(b)** $D = -28$.
> > **(c)** $\det(B_4) = -20$.

> [!example] Worked Example 2. $2 \times 2$ matrix quotient and orthogonal inverse (Capote & Mandawe Ch. 10, pp. 285-287; AERC Day 01, p. 4)
> **(a)** Given $A = \begin{pmatrix} 1 & 3 \\ 4 & 2 \end{pmatrix}$ and $B = \begin{pmatrix} 1 & 2 \\ 1 & 3 \end{pmatrix}$, compute $AB^{-1}$ (printed as $A/B$ in the board exam) and verify that $B^{-1}A \neq AB^{-1}$.
> **(b)** Find the inverse of the 2D rotation matrix $R(\theta) = \begin{pmatrix} \cos\theta & -\sin\theta \\ \sin\theta & \cos\theta \end{pmatrix}$.
>
> **Basis:** $2 \times 2$ inverse shortcut and orthogonal matrix identity $R^{-1} = R^T$.
>
> **Part (a): Inverse of $B$ and products**
> $\det(B) = (1)(3) - (2)(1) = 1$
> $B^{-1} = \frac{1}{1}\begin{pmatrix} 3 & -2 \\ -1 & 1 \end{pmatrix} = \begin{pmatrix} 3 & -2 \\ -1 & 1 \end{pmatrix}$
> $A B^{-1} = \begin{pmatrix} 1 & 3 \\ 4 & 2 \end{pmatrix}\begin{pmatrix} 3 & -2 \\ -1 & 1 \end{pmatrix} = \begin{pmatrix} 3 - 3 & -2 + 3 \\ 12 - 2 & -8 + 2 \end{pmatrix} = \begin{pmatrix} 0 & 1 \\ 10 & -6 \end{pmatrix}$
> $B^{-1} A = \begin{pmatrix} 3 & -2 \\ -1 & 1 \end{pmatrix}\begin{pmatrix} 1 & 3 \\ 4 & 2 \end{pmatrix} = \begin{pmatrix} 3 - 8 & 9 - 4 \\ -1 + 4 & -3 + 2 \end{pmatrix} = \begin{pmatrix} -5 & 5 \\ 3 & -1 \end{pmatrix} \neq AB^{-1}$
>
> **Part (b): Inverse of $R(\theta)$**
> $\det(R) = \cos^2\theta - (-\sin\theta)(\sin\theta) = \cos^2\theta + \sin^2\theta = 1$
> $R^{-1} = \frac{1}{1}\begin{pmatrix} \cos\theta & \sin\theta \\ -\sin\theta & \cos\theta \end{pmatrix} = R(\theta)^T = R(-\theta)$
>
> > [!success] Answer
> > **(a)** $AB^{-1} = \begin{pmatrix} 0 & 1 \\ 10 & -6 \end{pmatrix}$ (whereas $B^{-1}A = \begin{pmatrix} -5 & 5 \\ 3 & -1 \end{pmatrix}$).
> > **(b)** $R(\theta)^{-1} = \begin{pmatrix} \cos\theta & \sin\theta \\ -\sin\theta & \cos\theta \end{pmatrix}$.

## 2. Vector spaces, eigenvalues and spectral theory

> [!tip] Quick fact
> - **Trace and determinant checks:** for any $n \times n$ matrix $A$, the sum of its eigenvalues equals the trace ($\sum \lambda_i = \operatorname{tr}(A)$) and the product of its eigenvalues equals the determinant ($\prod \lambda_i = \det(A)$).
> - **Triangular and diagonal shortcut:** the eigenvalues of any triangular or diagonal matrix sit directly on its main diagonal.
> - **Spectral Theorem:** every real symmetric matrix ($A^T = A$) or complex Hermitian matrix ($A^* = A$) has purely **real** eigenvalues and a complete set of **orthogonal** eigenvectors.
> - **Defective matrices:** a matrix that lacks $n$ linearly independent eigenvectors cannot be diagonalized; its simplest similar form is the **Jordan Canonical Form**.

### 2.1 Vector spaces, linear independence and rank

A **vector space** $V$ over $\mathbb{R}$ (or $\mathbb{C}$) is a set closed under vector addition and scalar multiplication that obeys the standard linearity axioms. A set of vectors $\{\mathbf{v}_1, \dots, \mathbf{v}_k\}$ is **linearly independent** if $c_1\mathbf{v}_1 + \dots + c_k\mathbf{v}_k = \mathbf{0}$ holds only when every scalar $c_i = 0$. A linearly independent set that spans $V$ is a **basis**, and the number of basis vectors is the **dimension** $\dim(V)$.

For an $m \times n$ matrix $A$, the **rank** $r = \operatorname{rank}(A)$ is the number of linearly independent rows (equivalently, the number of nonzero pivot rows after Gaussian elimination). The **Rank-Nullity Theorem** links the column space and null space:

$$\operatorname{rank}(A) + \operatorname{nullity}(A) = n$$

where $\operatorname{nullity}(A) = \dim(\ker A)$ is the number of free variables in $A\mathbf{x} = \mathbf{0}$. A nonhomogeneous system $A\mathbf{x} = \mathbf{b}$ is consistent if and only if $\operatorname{rank}(A) = \operatorname{rank}([A \mid \mathbf{b}])$ (Rouché-Capelli Theorem).

### 2.2 Eigenvalues, eigenvectors and diagonalization

> [!info] Eigenvalue and eigenvector
> A scalar $\lambda$ (real or complex) is an **eigenvalue** of an $n \times n$ matrix $A$, and a nonzero vector $\mathbf{x} \neq \mathbf{0}$ is its corresponding **eigenvector**, if multiplying $\mathbf{x}$ by $A$ only scales $\mathbf{x}$ without rotating it off its line:
>
> Formula: $A\mathbf{x} = \lambda\mathbf{x} \iff (A - \lambda I)\mathbf{x} = \mathbf{0}$
>
> Characteristic equation: $\det(A - \lambda I) = 0$
>
> *(Capote & Mandawe Ch. 10, pp. 287-288)*

For a $2 \times 2$ matrix $A = \begin{pmatrix} a & b \\ c & d \end{pmatrix}$, the characteristic equation expands immediately using the trace $\operatorname{tr}(A) = a + d$ and determinant $\det(A) = ad - bc$:

$$\lambda^2 - \operatorname{tr}(A)\,\lambda + \det(A) = 0$$

By the **Cayley-Hamilton Theorem**, every square matrix satisfies its own characteristic polynomial: $p(A) = 0$. For $2 \times 2$, $A^2 - \operatorname{tr}(A) A + \det(A) I = 0$, which lets you compute high powers $A^k$ or $A^{-1}$ without repeated multiplication.

If $A$ has $n$ linearly independent eigenvectors $\mathbf{v}_1, \dots, \mathbf{v}_n$, forming $P = [\mathbf{v}_1 \;\cdots\; \mathbf{v}_n]$ and $D = \operatorname{diag}(\lambda_1, \dots, \lambda_n)$ yields the **diagonalization** $A = P D P^{-1}$, so $A^k = P D^k P^{-1}$.

![[am-01-matrix-eigenvalues-transform.webp|480]]
*Geometric action of $A = \begin{pmatrix} 1 & 2 \\ 3 & 2 \end{pmatrix}$: the unit square maps to a parallelogram of area $|\det(A)| = 4$ (left), while the two eigenvector directions $(2,3)$ and $(-1,1)$ remain invariant and scale by $\lambda_1 = 4$ and $\lambda_2 = -1$ (right).*

### 2.3 Spectral Theorem and Jordan Canonical Form

The **algebraic multiplicity** $m_a(\lambda)$ is the multiplicity of $\lambda$ as a root of $\det(A - \lambda I) = 0$. The **geometric multiplicity** $m_g(\lambda) = \dim\ker(A - \lambda I)$ is the number of linearly independent eigenvectors for $\lambda$, always satisfying $1 \le m_g(\lambda) \le m_a(\lambda)$.

- **Spectral Theorem (Symmetric and Hermitian matrices):** If $A$ is real symmetric ($A^T = A$) or complex Hermitian ($A^* = A$), then: (1) all eigenvalues are **real**; (2) eigenvectors belonging to distinct eigenvalues are **orthogonal** ($\mathbf{v}_i \cdot \mathbf{v}_j = 0$); and (3) $m_g(\lambda) = m_a(\lambda)$ for every eigenvalue, so $A$ is orthogonally (or unitarily) diagonalizable as $A = Q \Lambda Q^T$ (or $U \Lambda U^*$) with $Q^T Q = I$. In mechanical engineering, this guarantees real natural frequencies and orthogonal mode shapes in vibration analysis and real principal stresses on orthogonal planes.
- **Jordan Canonical Form (Non-diagonalizable / defective matrices):** When $m_g(\lambda) < m_a(\lambda)$ for at least one eigenvalue, $A$ is **defective** and cannot be diagonalized. Instead, there exists an invertible matrix $P$ of eigenvectors and **generalized eigenvectors** (satisfying $(A - \lambda I)\mathbf{v}_2 = \mathbf{v}_1$) such that $P^{-1} A P = J$, where $J$ is block-diagonal with **Jordan blocks** of the form:

$$J_k(\lambda) = \begin{pmatrix} \lambda & 1 & 0 \\ 0 & \lambda & 1 \\ 0 & 0 & \lambda \end{pmatrix}$$

having $\lambda$ on the main diagonal and $1$s on the superdiagonal. A $2 \times 2$ defective matrix with repeated eigenvalue $\lambda$ has Jordan form $J = \begin{pmatrix} \lambda & 1 \\ 0 & \lambda \end{pmatrix}$ and matrix exponential $e^{Jt} = e^{\lambda t}\begin{pmatrix} 1 & t \\ 0 & 1 \end{pmatrix}$, which produces the $t e^{\lambda t}$ secular term in critically damped ODEs.

> [!example] Worked Example 3. Eigenvalues, eigenvectors, diagonalization and Spectral Theorem (Capote & Mandawe Ch. 10, pp. 287-288)
> **(a)** Find the eigenvalues of the upper triangular matrix $T = \begin{pmatrix} 5 & 3 \\ 0 & 2 \end{pmatrix}$.
> **(b)** Find the eigenvalues, eigenvectors, and diagonalization $P D P^{-1}$ of $A = \begin{pmatrix} 1 & 2 \\ 3 & 2 \end{pmatrix}$.
> **(c)** Find the orthogonal diagonalization of the symmetric matrix $S = \begin{pmatrix} 4 & 2 \\ 2 & 1 \end{pmatrix}$.
>
> **Basis:** Characteristic equation $\det(A - \lambda I) = 0$ and trace/determinant verification.
>
> **Part (a): Upper triangular matrix $T$**
> $\det(T - \lambda I) = (5 - \lambda)(2 - \lambda) - 0 = 0$
> $\lambda_1 = 5$, $\lambda_2 = 2$ (directly off the main diagonal).
>
> **Part (b): Eigenvalues and eigenvectors of $A$**
> $\operatorname{tr}(A) = 1 + 2 = 3$, $\det(A) = (1)(2) - (2)(3) = -4$
> Characteristic equation: $\lambda^2 - 3\lambda - 4 = 0 \implies (\lambda - 4)(\lambda + 1) = 0$
> $\lambda_1 = 4$, $\lambda_2 = -1$ (check: $4 + (-1) = 3 = \operatorname{tr}(A)$ and $4(-1) = -4 = \det(A)$).
>
> For $\lambda_1 = 4$: $(A - 4I)\mathbf{v}_1 = \begin{pmatrix} -3 & 2 \\ 3 & -2 \end{pmatrix}\begin{pmatrix} x_1 \\ x_2 \end{pmatrix} = \begin{pmatrix} 0 \\ 0 \end{pmatrix} \implies -3x_1 + 2x_2 = 0$
> Choose $x_1 = 2 \implies x_2 = 3$, so $\mathbf{v}_1 = \begin{pmatrix} 2 \\ 3 \end{pmatrix}$.
>
> For $\lambda_2 = -1$: $(A + I)\mathbf{v}_2 = \begin{pmatrix} 2 & 2 \\ 3 & 3 \end{pmatrix}\begin{pmatrix} x_1 \\ x_2 \end{pmatrix} = \begin{pmatrix} 0 \\ 0 \end{pmatrix} \implies x_1 + x_2 = 0$
> Choose $x_1 = -1 \implies x_2 = 1$, so $\mathbf{v}_2 = \begin{pmatrix} -1 \\ 1 \end{pmatrix}$.
>
> Diagonalization: $P = \begin{pmatrix} 2 & -1 \\ 3 & 1 \end{pmatrix}$, $D = \begin{pmatrix} 4 & 0 \\ 0 & -1 \end{pmatrix}$, $A = P D P^{-1}$.
>
> **Part (c): Symmetric matrix $S$ (Spectral Theorem)**
> $\operatorname{tr}(S) = 5$, $\det(S) = 4 - 4 = 0 \implies \lambda^2 - 5\lambda = 0 \implies \lambda_1 = 5$, $\lambda_2 = 0$.
> For $\lambda_1 = 5$: $(S - 5I)\mathbf{v} = \begin{pmatrix} -1 & 2 \\ 2 & -4 \end{pmatrix}\mathbf{v} = \mathbf{0} \implies \mathbf{v}_1 = (2, 1)^T$, unit vector $\mathbf{q}_1 = \frac{1}{\sqrt{5}}(2, 1)^T$.
> For $\lambda_2 = 0$: $S\mathbf{v} = \mathbf{0} \implies \mathbf{v}_2 = (-1, 2)^T$, unit vector $\mathbf{q}_2 = \frac{1}{\sqrt{5}}(-1, 2)^T$.
> Orthogonality check: $\mathbf{q}_1 \cdot \mathbf{q}_2 = \frac{1}{5}(-2 + 2) = 0$.
>
> > [!success] Answer
> > **(a)** $\lambda_1 = 5$, $\lambda_2 = 2$.
> > **(b)** $\lambda_1 = 4$ with $\mathbf{v}_1 = (2, 3)^T$; $\lambda_2 = -1$ with $\mathbf{v}_2 = (-1, 1)^T$.
> > **(c)** $\lambda_1 = 5, \lambda_2 = 0$ with orthogonal matrix $Q = \frac{1}{\sqrt{5}}\begin{pmatrix} 2 & -1 \\ 1 & 2 \end{pmatrix}$.

## 3. Vectors and vector calculus foundations

> [!tip] Quick fact
> - Two nonzero vectors $\mathbf{A}$ and $\mathbf{B}$ are **orthogonal** (perpendicular) if and only if $\mathbf{A} \cdot \mathbf{B} = 0$, and **parallel** if and only if $\mathbf{A} \times \mathbf{B} = \mathbf{0}$.
> - $|\mathbf{A} \times \mathbf{B}|$ equals the area of the parallelogram spanned by $\mathbf{A}$ and $\mathbf{B}$; half of it is the triangle area.
> - $|\mathbf{A} \cdot (\mathbf{B} \times \mathbf{C})|$ equals the volume of the parallelepiped spanned by $\mathbf{A}, \mathbf{B}, \mathbf{C}$; the three vectors are **coplanar** if and only if $\mathbf{A} \cdot (\mathbf{B} \times \mathbf{C}) = 0$.
> - A smooth vector field $\mathbf{F}$ on a simply connected domain is **conservative** (path-independent line integral) if and only if $\nabla \times \mathbf{F} = \mathbf{0}$.

### 3.1 Vectors in $\mathbb{R}^3$, magnitude and unit vectors

A 3D Cartesian vector is written in terms of the orthogonal unit basis vectors $\mathbf{i}, \mathbf{j}, \mathbf{k}$ along $x, y, z$ as $\mathbf{A} = a_1\mathbf{i} + a_2\mathbf{j} + a_3\mathbf{k} = \langle a_1, a_2, a_3 \rangle$ *(AERC Day 02, p. 2; Secret.pdf, p. 3)*.

- **Magnitude (Euclidean norm):** $|\mathbf{A}| = \sqrt{a_1^2 + a_2^2 + a_3^2}$.
- **Unit vector in the direction of $\mathbf{A}$:** $\hat{\mathbf{u}}_A = \frac{\mathbf{A}}{|\mathbf{A}|} = \frac{a_1}{|\mathbf{A}|}\mathbf{i} + \frac{a_2}{|\mathbf{A}|}\mathbf{j} + \frac{a_3}{|\mathbf{A}|}\mathbf{k}$.
- **Direction cosines:** $\cos\alpha = a_1 / |\mathbf{A}|$, $\cos\beta = a_2 / |\mathbf{A}|$, $\cos\gamma = a_3 / |\mathbf{A}|$, satisfying $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$.
- **Sum and difference:** $\mathbf{A} \pm \mathbf{B} = (a_1 \pm b_1)\mathbf{i} + (a_2 \pm b_2)\mathbf{j} + (a_3 \pm b_3)\mathbf{k}$.

### 3.2 Dot product, projections and cross product

> [!info] Dot product (scalar product)
> The **dot product** of $\mathbf{A} = \langle a_1, a_2, a_3 \rangle$ and $\mathbf{B} = \langle b_1, b_2, b_3 \rangle$ is a scalar equal to the product of their magnitudes and the cosine of the angle $\theta \in [0, \pi]$ between them.
>
> Formula: $\mathbf{A} \cdot \mathbf{B} = a_1 b_1 + a_2 b_2 + a_3 b_3 = |\mathbf{A}||\mathbf{B}|\cos\theta$
>
> Angle: $\cos\theta = \frac{\mathbf{A} \cdot \mathbf{B}}{|\mathbf{A}||\mathbf{B}|}$
>
> *(AERC Day 02, p. 2; Secret.pdf, p. 3)*

From the dot product follow the **scalar projection** (component) and **vector projection** of $\mathbf{A}$ onto $\mathbf{B}$:

$$\operatorname{comp}_{\mathbf{B}}(\mathbf{A}) = \frac{\mathbf{A} \cdot \mathbf{B}}{|\mathbf{B}|}, \qquad \operatorname{proj}_{\mathbf{B}}(\mathbf{A}) = \left(\frac{\mathbf{A} \cdot \mathbf{B}}{|\mathbf{B}|^2}\right)\mathbf{B}$$

> [!info] Cross product (vector product)
> The **cross product** $\mathbf{A} \times \mathbf{B}$ is a vector perpendicular to both $\mathbf{A}$ and $\mathbf{B}$ oriented by the right-hand rule, with magnitude $|\mathbf{A} \times \mathbf{B}| = |\mathbf{A}||\mathbf{B}|\sin\theta$. It is **anti-commutative**: $\mathbf{B} \times \mathbf{A} = -(\mathbf{A} \times \mathbf{B})$.
>
> Formula: $\mathbf{A} \times \mathbf{B} = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ a_1 & a_2 & a_3 \\ b_1 & b_2 & b_3 \end{vmatrix} = (a_2 b_3 - a_3 b_2)\mathbf{i} - (a_1 b_3 - a_3 b_1)\mathbf{j} + (a_1 b_2 - a_2 b_1)\mathbf{k}$
>
> *(AERC Day 02, p. 2; Secret.pdf, p. 3)*

### 3.3 Triple products

- **Scalar triple product (box product):** $\mathbf{A} \cdot (\mathbf{B} \times \mathbf{C}) = \begin{vmatrix} a_1 & a_2 & a_3 \\ b_1 & b_2 & b_3 \\ c_1 & c_2 & c_3 \end{vmatrix}$. Cyclic permutations leave the value unchanged: $\mathbf{A}\cdot(\mathbf{B}\times\mathbf{C}) = \mathbf{B}\cdot(\mathbf{C}\times\mathbf{A}) = \mathbf{C}\cdot(\mathbf{A}\times\mathbf{B})$. Its absolute value gives the volume of the parallelepiped formed by $\mathbf{A}, \mathbf{B}, \mathbf{C}$.
- **Vector triple product (BAC-CAB rule):** $\mathbf{A} \times (\mathbf{B} \times \mathbf{C}) = \mathbf{B}(\mathbf{A}\cdot\mathbf{C}) - \mathbf{C}(\mathbf{A}\cdot\mathbf{B})$. Note that the cross product is **not associative**: $\mathbf{A} \times (\mathbf{B} \times \mathbf{C}) \neq (\mathbf{A} \times \mathbf{B}) \times \mathbf{C}$ in general.

![[am-02-vector-dot-cross-projection.webp|480]]
*3D representation of $\mathbf{A} = 2\mathbf{i}+4\mathbf{j}+8\mathbf{k}$, $\mathbf{B} = -2\mathbf{i}+\mathbf{j}-4\mathbf{k}$, and their orthogonal cross product $\mathbf{A}\times\mathbf{B} = -24\mathbf{i}-8\mathbf{j}+10\mathbf{k}$ (left), together with the plane spanned by $\mathbf{A}$ and $\mathbf{B}$ showing the obtuse angle $\theta = 139.63^\circ$ and negative scalar projection $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = -6.98$ (right).*

> [!example] Worked Example 4. 3D vector algebra, angle, projection and triple product (AERC Day 02, p. 3)
> Given $\mathbf{A} = 2\mathbf{i} + 4\mathbf{j} + 8\mathbf{k}$ and $\mathbf{B} = -2\mathbf{i} + \mathbf{j} - 4\mathbf{k}$, find: **(a)** resultant $\mathbf{A} + \mathbf{B}$; **(b)** dot product $\mathbf{A}\cdot\mathbf{B}$; **(c)** cross product $\mathbf{A}\times\mathbf{B}$; **(d)** unit vector $\hat{\mathbf{u}}_A$; **(e)** angle $\theta$ between $\mathbf{A}$ and $\mathbf{B}$ and scalar projection $\operatorname{comp}_{\mathbf{B}}\mathbf{A}$; and **(f)** volume of the parallelepiped spanned by $\mathbf{A}$, $\mathbf{B}$, and $\mathbf{C} = \mathbf{i} + 2\mathbf{k}$.[^aerc-vec-c]
>
> **Basis:** Standard right-handed Cartesian basis $\{\mathbf{i}, \mathbf{j}, \mathbf{k}\}$.
>
> **Parts (a) and (b): Resultant and dot product**
> $\mathbf{A} + \mathbf{B} = (2 - 2)\mathbf{i} + (4 + 1)\mathbf{j} + (8 - 4)\mathbf{k} = 5\mathbf{j} + 4\mathbf{k}$
> $\mathbf{A} \cdot \mathbf{B} = (2)(-2) + (4)(1) + (8)(-4) = -4 + 4 - 32 = -32$
>
> **Part (c): Cross product**
> $\mathbf{A} \times \mathbf{B} = \begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ 2 & 4 & 8 \\ -2 & 1 & -4 \end{vmatrix}$
> $\mathbf{A} \times \mathbf{B} = [4(-4) - 8(1)]\mathbf{i} - [2(-4) - 8(-2)]\mathbf{j} + [2(1) - 4(-2)]\mathbf{k}$
> $\mathbf{A} \times \mathbf{B} = (-16 - 8)\mathbf{i} - (-8 + 16)\mathbf{j} + (2 + 8)\mathbf{k} = -24\mathbf{i} - 8\mathbf{j} + 10\mathbf{k}$
>
> **Parts (d) and (e): Magnitudes, unit vector, angle and projection**
> $|\mathbf{A}| = \sqrt{2^2 + 4^2 + 8^2} = \sqrt{4 + 16 + 64} = \sqrt{84} \approx 9.1652$
> $|\mathbf{B}| = \sqrt{(-2)^2 + 1^2 + (-4)^2} = \sqrt{4 + 1 + 16} = \sqrt{21} \approx 4.5826$
> $\hat{\mathbf{u}}_A = \frac{2\mathbf{i} + 4\mathbf{j} + 8\mathbf{k}}{\sqrt{84}} \approx 0.2182\mathbf{i} + 0.4364\mathbf{j} + 0.8729\mathbf{k}$
> $\cos\theta = \frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{A}||\mathbf{B}|} = \frac{-32}{\sqrt{84}\sqrt{21}} = \frac{-32}{\sqrt{1764}} = \frac{-32}{42} = -\frac{16}{21} \approx -0.7619$
> $\theta = \arccos(-16/21) \approx 139.63^\circ$
> $\operatorname{comp}_{\mathbf{B}}(\mathbf{A}) = \frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{B}|} = \frac{-32}{\sqrt{21}} \approx -6.9830$
>
> **Part (f): Volume via scalar triple product**
> Notice $\mathbf{A}\cdot(\mathbf{B}\times\mathbf{C}) = \mathbf{C}\cdot(\mathbf{A}\times\mathbf{B})$ by cyclic invariance:
> $\mathbf{C} \cdot (\mathbf{A} \times \mathbf{B}) = (1)(-24) + (0)(-8) + (2)(10) = -24 + 20 = -4$
> $V = |\mathbf{C}\cdot(\mathbf{A}\times\mathbf{B})| = 4\text{ cubic units}$
>
> > [!success] Answer
> > **(a)** $5\mathbf{j} + 4\mathbf{k}$; **(b)** $-32$; **(c)** $-24\mathbf{i} - 8\mathbf{j} + 10\mathbf{k}$; **(d)** $\frac{1}{\sqrt{21}}(\mathbf{i} + 2\mathbf{j} + 4\mathbf{k}) \approx 0.218\mathbf{i} + 0.436\mathbf{j} + 0.873\mathbf{k}$; **(e)** $\theta = 139.63^\circ$, $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = -6.983$; **(f)** $V = 4\text{ cubic units}$.

### 3.4 Vector-valued functions, differential operators and line integrals

A **vector-valued function** $\mathbf{r}(t) = x(t)\mathbf{i} + y(t)\mathbf{j} + z(t)\mathbf{k}$ traces a space curve in $\mathbb{R}^3$. Its derivative $\mathbf{r}'(t)$ is the velocity (tangent) vector, $\mathbf{T}(t) = \mathbf{r}'(t)/|\mathbf{r}'(t)|$ is the unit tangent, arc length is $s = \int_a^b |\mathbf{r}'(t)|\,dt$, and curvature is $\kappa = |\mathbf{r}'(t) \times \mathbf{r}''(t)| / |\mathbf{r}'(t)|^3$.

The vector differential operator **del** ($\nabla$) in Cartesian coordinates is $\nabla = \frac{\partial}{\partial x}\mathbf{i} + \frac{\partial}{\partial y}\mathbf{j} + \frac{\partial}{\partial z}\mathbf{k}$. Applying $\nabla$ to a scalar field $f(x,y,z)$ or a vector field $\mathbf{F} = P\mathbf{i} + Q\mathbf{j} + R\mathbf{k}$ defines four core operations of engineering field theory:

| Operator | Formula | Output Type & Physical Meaning |
|---|---|---|
| **Gradient** ($\nabla f$) | $\frac{\partial f}{\partial x}\mathbf{i} + \frac{\partial f}{\partial y}\mathbf{j} + \frac{\partial f}{\partial z}\mathbf{k}$ | **Vector** pointing in the direction of steepest ascent of $f$; directional derivative $D_{\hat{\mathbf{u}}}f = \nabla f \cdot \hat{\mathbf{u}}$ |
| **Divergence** ($\nabla \cdot \mathbf{F}$) | $\frac{\partial P}{\partial x} + \frac{\partial Q}{\partial y} + \frac{\partial R}{\partial z}$ | **Scalar** measuring net outward flux per unit volume; $\nabla \cdot \mathbf{F} = 0$ defines an **incompressible (solenoidal)** field |
| **Curl** ($\nabla \times \mathbf{F}$) | $\begin{vmatrix} \mathbf{i} & \mathbf{j} & \mathbf{k} \\ \partial_x & \partial_y & \partial_z \\ P & Q & R \end{vmatrix}$ | **Vector** measuring local rotation (vorticity); $\nabla \times \mathbf{F} = \mathbf{0}$ defines an **irrotational** field |
| **Laplacian** ($\nabla^2 f$) | $\nabla \cdot (\nabla f) = \frac{\partial^2 f}{\partial x^2} + \frac{\partial^2 f}{\partial y^2} + \frac{\partial^2 f}{\partial z^2}$ | **Scalar** governing steady heat conduction, electrostatics, and potential flow ($\nabla^2 f = 0$ is Laplace's equation) |

Two universal identities hold for any smooth fields: **curl of a gradient is zero**, $\nabla \times (\nabla f) = \mathbf{0}$, and **divergence of a curl is zero**, $\nabla \cdot (\nabla \times \mathbf{F}) = 0$.

![[am-03-vector-fields-grad-div-curl.webp|480]]
*Geometric meaning of the del operators in 2D: the gradient $\nabla f$ stands normal to level curves toward steepest increase (left), positive divergence $\nabla\cdot\mathbf{F} > 0$ marks a source with net outward flux (center), and nonzero curl $\nabla\times\mathbf{F} = 2\mathbf{k}$ marks counterclockwise rotation (right).*

The **work line integral** of a vector field $\mathbf{F}$ along a smooth curve $C$ parameterized by $\mathbf{r}(t)$ for $a \le t \le b$ is $W = \int_C \mathbf{F} \cdot d\mathbf{r} = \int_a^b \mathbf{F}(\mathbf{r}(t)) \cdot \mathbf{r}'(t)\,dt$. When $\mathbf{F}$ is **conservative** ($\nabla \times \mathbf{F} = \mathbf{0}$ on a simply connected domain), there exists a scalar potential $\phi$ such that $\mathbf{F} = \nabla \phi$, and the **Fundamental Theorem for Line Integrals** evaluates the integral from endpoints alone:

$$\int_C \mathbf{F} \cdot d\mathbf{r} = \phi(\mathbf{r}(b)) - \phi(\mathbf{r}(a))$$

> [!example] Worked Example 5. Gradient, directional derivative, divergence, curl and conservative line integral
> **(a)** For $f(x,y,z) = x^2 y + y z^3$, find $\nabla f$ at $P(1, -2, 1)$ and the directional derivative of $f$ at $P$ in the direction of $\mathbf{v} = 2\mathbf{i} - \mathbf{j} + 2\mathbf{k}$.
> **(b)** For $\mathbf{F}(x,y,z) = (2xy + z^3)\mathbf{i} + x^2\mathbf{j} + 3xz^2\mathbf{k}$, compute $\nabla \cdot \mathbf{F}$ at $P(1, -2, 1)$, test whether $\mathbf{F}$ is conservative via $\nabla \times \mathbf{F}$, and evaluate the work $\int_C \mathbf{F} \cdot d\mathbf{r}$ along any smooth path from $(0,0,0)$ to $(1, -2, 1)$.
>
> **Basis:** Cartesian del operator and Fundamental Theorem for Line Integrals.
>
> **Part (a): Gradient and directional derivative**
> $\nabla f = (2xy)\mathbf{i} + (x^2 + z^3)\mathbf{j} + (3yz^2)\mathbf{k}$
> At $P(1, -2, 1)$: $\nabla f(1,-2,1) = 2(1)(-2)\mathbf{i} + (1^2 + 1^3)\mathbf{j} + 3(-2)(1^2)\mathbf{k} = -4\mathbf{i} + 2\mathbf{j} - 6\mathbf{k}$
> Unit direction vector: $|\mathbf{v}| = \sqrt{2^2 + (-1)^2 + 2^2} = \sqrt{9} = 3$, so $\hat{\mathbf{u}} = \frac{1}{3}(2\mathbf{i} - \mathbf{j} + 2\mathbf{k})$
> $D_{\hat{\mathbf{u}}} f(P) = \nabla f(P) \cdot \hat{\mathbf{u}} = \frac{(-4)(2) + (2)(-1) + (-6)(2)}{3} = \frac{-8 - 2 - 12}{3} = -\frac{22}{3} \approx -7.333$
>
> **Part (b): Divergence, curl and potential function**
> $\nabla \cdot \mathbf{F} = \frac{\partial}{\partial x}(2xy + z^3) + \frac{\partial}{\partial y}(x^2) + \frac{\partial}{\partial z}(3xz^2) = 2y + 0 + 6xz$
> At $P(1, -2, 1)$: $\nabla \cdot \mathbf{F} = 2(-2) + 6(1)(1) = -4 + 6 = 2$
> $\nabla \times \mathbf{F} = \left(\frac{\partial(3xz^2)}{\partial y} - \frac{\partial(x^2)}{\partial z}\right)\mathbf{i} - \left(\frac{\partial(3xz^2)}{\partial x} - \frac{\partial(2xy+z^3)}{\partial z}\right)\mathbf{j} + \left(\frac{\partial(x^2)}{\partial x} - \frac{\partial(2xy+z^3)}{\partial y}\right)\mathbf{k}$
> $\nabla \times \mathbf{F} = (0 - 0)\mathbf{i} - (3z^2 - 3z^2)\mathbf{j} + (2x - 2x)\mathbf{k} = \mathbf{0}$ (conservative everywhere on $\mathbb{R}^3$).
>
> Integrate $\phi_x = 2xy + z^3$ with respect to $x$: $\phi(x,y,z) = x^2 y + x z^3 + g(y,z)$.
> Match $\phi_y = x^2 + g_y = x^2 \implies g_y = 0$, and $\phi_z = 3xz^2 + g_z = 3xz^2 \implies g_z = 0$, so $\phi(x,y,z) = x^2 y + x z^3$.
> $W = \phi(1, -2, 1) - \phi(0, 0, 0) = [(1)^2(-2) + (1)(1)^3] - 0 = -2 + 1 = -1$
>
> > [!success] Answer
> > **(a)** $\nabla f(P) = -4\mathbf{i} + 2\mathbf{j} - 6\mathbf{k}$; $D_{\hat{\mathbf{u}}} f(P) = -\frac{22}{3} \approx -7.333$.
> > **(b)** $\nabla \cdot \mathbf{F}(P) = 2$; $\nabla \times \mathbf{F} = \mathbf{0}$ (conservative); $W = -1$.

## 4. Complex numbers, De Moivre's theorem and elementary complex functions

> [!tip] Quick fact
> - Powers of $i = \sqrt{-1}$ cycle every $4$: $i^1 = i$, $i^2 = -1$, $i^3 = -i$, $i^4 = 1$. Divide the exponent by $4$ and keep the remainder.
> - Use **rectangular form** ($x + iy$) for addition and subtraction; use **polar or exponential form** ($r\angle\theta = r e^{i\theta}$) for multiplication, division, powers, roots, and logarithms.
> - Every nonzero complex number has exactly **$n$ distinct $n$-th roots**, spaced evenly around a circle of radius $r^{1/n}$ by $360^\circ / n$ ($2\pi / n\text{ rad}$).
> - In exponential form $r e^{i\theta}$ and complex logarithms $\ln z = \ln r + i\theta$, the angle $\theta$ **must be in radians**.

### 4.1 Rectangular, polar and exponential forms

A **complex number** $z = x + iy$ (electrical engineering texts write $j = \sqrt{-1}$) pairs a real part $x = \operatorname{Re}(z)$ with an imaginary part $y = \operatorname{Im}(z)$ on the 2D **Argand plane** *(Capote & Mandawe Ch. 10, pp. 244-245; AERC Day 02, p. 1)*.

> [!info] Complex conjugate, modulus and argument
> For $z = x + iy$, the **complex conjugate** is $\bar{z} = x - iy$ (reflection across the real axis), satisfying $z\bar{z} = x^2 + y^2 = r^2$. The **modulus** (absolute value) is $r = |z| = \sqrt{x^2 + y^2}$, and the **argument** (angle) $\theta = \arg(z)$ satisfies $x = r\cos\theta$, $y = r\sin\theta$, and $\tan\theta = y/x$ adjusted for the quadrant of $(x, y)$.
>
> Three equivalent forms: $z = x + iy = r(\cos\theta + i\sin\theta) = r\angle\theta = r e^{i\theta}$ (Euler's formula, $\theta$ in radians).
>
> *(Capote & Mandawe Ch. 10, pp. 244-246; AERC Day 02, pp. 1-2)*

Two complex numbers are equal if and only if both their real parts and their imaginary parts match ($x_1 + iy_1 = x_2 + iy_2 \iff x_1 = x_2$ and $y_1 = y_2$). Arithmetic obeys:
- **Addition / subtraction:** $(x_1 + iy_1) \pm (x_2 + iy_2) = (x_1 \pm x_2) + i(y_1 \pm y_2)$.
- **Multiplication:** in rectangular form, $(x_1 + iy_1)(x_2 + iy_2) = (x_1 x_2 - y_1 y_2) + i(x_1 y_2 + x_2 y_1)$; in polar/exponential form, $(r_1 e^{i\theta_1})(r_2 e^{i\theta_2}) = r_1 r_2 e^{i(\theta_1 + \theta_2)}$ (multiply moduli, add angles).
- **Division:** in rectangular form, multiply numerator and denominator by the conjugate of the denominator:

$$\frac{x_1 + iy_1}{x_2 + iy_2} = \frac{(x_1 + iy_1)(x_2 - iy_2)}{x_2^2 + y_2^2} = \frac{(x_1 x_2 + y_1 y_2) + i(y_1 x_2 - x_1 y_2)}{x_2^2 + y_2^2}$$

In polar/exponential form, $\frac{r_1 e^{i\theta_1}}{r_2 e^{i\theta_2}} = \frac{r_1}{r_2} e^{i(\theta_1 - \theta_2)}$ (divide moduli, subtract angles) *(Capote & Mandawe Ch. 10, pp. 244-246; AERC Day 02, p. 1)*.

### 4.2 De Moivre's theorem and $n$-th roots

Raising $z = r e^{i\theta}$ to an integer power $n$ gives **De Moivre's theorem** *(Capote & Mandawe Ch. 10, pp. 246-247; AERC Day 02, p. 2)*:

$$z^n = [r(\cos\theta + i\sin\theta)]^n = r^n [\cos(n\theta) + i\sin(n\theta)] = r^n \angle (n\theta)$$

Because adding integer multiples of $360^\circ$ ($2\pi\text{ rad}$) to $\theta$ returns the same complex number, taking the $n$-th root produces exactly **$n$ distinct roots** for $k = 0, 1, 2, \dots, n - 1$:

$$z^{1/n} = r^{1/n} \left[\cos\left(\frac{\theta + 360^\circ k}{n}\right) + i\sin\left(\frac{\theta + 360^\circ k}{n}\right)\right] = r^{1/n} \angle \left(\frac{\theta + 360^\circ k}{n}\right)$$

The $k = 0$ root is the principal root when $\theta$ is taken as the principal argument. All $n$ roots lie at the vertices of a regular $n$-gon inscribed in the circle $|w| = r^{1/n}$.

![[am-04-argand-demoivre-roots.webp|480]]
*Argand diagram of the four fourth roots of $z = -4\sqrt{3} + 4i = 8\angle 150^\circ$: all four roots lie on the circle of radius $8^{1/4} \approx 1.682$ spaced by $90^\circ$ at $37.5^\circ, 127.5^\circ, 217.5^\circ$, and $307.5^\circ$ (Worked Example 6d).*

> [!example] Worked Example 6. Complex quotient, exponential product, De Moivre powers and fourth roots (AERC Day 02, p. 2; Capote & Mandawe Ch. 10, pp. 247-248)
> **(a)** Rationalize $\frac{6 + 2.5i}{3 + 4i}$.
> **(b)** Compute the product $(2 - 2i)\left(\sqrt{32}\,e^{i\pi/4}\right)$.
> **(c)** Evaluate $(2 - 2\sqrt{3}\,i)^6$ and $(2 - 3i)^6$.
> **(d)** Find all four fourth roots of $z = -4\sqrt{3} + 4i$.
>
> **Basis:** Conjugate rationalization, polar/exponential multiplication, and De Moivre's theorem.
>
> **Part (a): Rationalizing a quotient**
> $\frac{6 + 2.5i}{3 + 4i} \cdot \frac{3 - 4i}{3 - 4i} = \frac{(18 + 10) + (-24 + 7.5)i}{3^2 + 4^2} = \frac{28 - 16.5i}{25} = 1.12 - 0.66i$
>
> **Part (b): Product in exponential form**
> Convert $2 - 2i$ (Quadrant IV) to exponential form: $r_1 = \sqrt{2^2 + (-2)^2} = \sqrt{8} = 2\sqrt{2}$, $\theta_1 = -\pi/4$.
> $(2\sqrt{2}\,e^{-i\pi/4})(\sqrt{32}\,e^{i\pi/4}) = (2\sqrt{2})(4\sqrt{2})\,e^{i(-\pi/4 + \pi/4)} = 16\,e^{0} = 16$
>
> **Part (c): Powers by De Moivre's theorem**
> For $2 - 2\sqrt{3}\,i$ (Quadrant IV): $r = \sqrt{4 + 12} = 4$, $\theta = \arctan(-\sqrt{3}) = -60^\circ$.
> $(2 - 2\sqrt{3}\,i)^6 = 4^6 \angle (6 \times (-60^\circ)) = 4{,}096 \angle (-360^\circ) = 4{,}096$
>
> For $2 - 3i$ (Quadrant IV): $r = \sqrt{2^2 + (-3)^2} = \sqrt{13}$, $\theta = \arctan(-3/2) = -56.3099^\circ$.
> $(2 - 3i)^6 = (\sqrt{13})^6 \angle (6 \times (-56.3099^\circ)) = 2{,}197 \angle (-337.8596^\circ) = 2{,}197 \angle 22.1404^\circ$
> Rectangular form: $2{,}197\cos(22.1404^\circ) + i\,2{,}197\sin(22.1404^\circ) = 2{,}035 + 828i$ (exact integers).
>
> **Part (d): Four fourth roots of $-4\sqrt{3} + 4i$**
> Convert $z = -4\sqrt{3} + 4i$ (Quadrant II) to polar form:
> $r = \sqrt{(-4\sqrt{3})^2 + 4^2} = \sqrt{48 + 16} = \sqrt{64} = 8$
> $\theta = 180^\circ - \arctan(4 / (4\sqrt{3})) = 180^\circ - 30^\circ = 150^\circ$
> Root modulus: $r^{1/4} = 8^{1/4} \approx 1.6818$; spacing: $360^\circ / 4 = 90^\circ$; starting angle: $150^\circ / 4 = 37.5^\circ$.
> $k = 0$: $w_0 = 1.6818\angle 37.5^\circ = 1.3343 + 1.0238i$
> $k = 1$: $w_1 = 1.6818\angle 127.5^\circ = -1.0238 + 1.3343i$
> $k = 2$: $w_2 = 1.6818\angle 217.5^\circ = -1.3343 - 1.0238i$
> $k = 3$: $w_3 = 1.6818\angle 307.5^\circ = 1.0238 - 1.3343i$
>
> > [!success] Answer
> > **(a)** $1.12 - 0.66i$; **(b)** $16$; **(c)** $4{,}096$ and $2{,}035 + 828i$; **(d)** $1.682\angle 37.5^\circ,\; 1.682\angle 127.5^\circ,\; 1.682\angle 217.5^\circ,\; 1.682\angle 307.5^\circ$.

### 4.3 Complex logarithms, powers and trigonometric functions

Taking the natural logarithm of $z = r e^{i(\theta + 2\pi k)}$ produces the multi-valued **complex logarithm**:

$$\ln z = \ln r + i(\theta + 2\pi k), \qquad k \in \mathbb{Z}$$

The **principal value** $\operatorname{Ln} z = \ln r + i\operatorname{Arg} z$ fixes a single branch by restricting the principal argument to $-\pi < \operatorname{Arg} z \le \pi$ (with a **branch cut** along the negative real axis and a **branch point** at $z = 0$).[^log-branch]

General **complex powers** $z^c$ (for complex base $z \neq 0$ and complex exponent $c$) are defined through the complex exponential and logarithm:

$$z^c = e^{c \ln z} \quad (\text{principal value: } e^{c \operatorname{Ln} z})$$

From Euler's identities $e^{i\theta} = \cos\theta + i\sin\theta$ and $e^{-i\theta} = \cos\theta - i\sin\theta$, solving for $\cos z$ and $\sin z$ extends all trigonometric functions to complex arguments $z = x + iy$ *(Capote & Mandawe Ch. 10, pp. 250-251)*:

$$\sin z = \frac{e^{iz} - e^{-iz}}{2i}, \qquad \cos z = \frac{e^{iz} + e^{-iz}}{2}$$

Expanding $\sin(x + iy)$ and $\cos(x + iy)$ using $\cos(iy) = \cosh y$ and $\sin(iy) = i\sinh y$ yields the direct evaluation formulas:

$$\sin(x + iy) = \sin x \cosh y + i\cos x \sinh y$$

$$\cos(x + iy) = \cos x \cosh y - i\sin x \sinh y$$

where $x$ is in **radians**. Unlike real sine and cosine, $|\sin z|$ and $|\cos z|$ are **unbounded** in the complex plane because $\cosh y$ and $\sinh y$ grow exponentially with $|y|$. Inverse complex trigonometric functions are expressed via logarithms *(Capote & Mandawe Ch. 10, p. 251)*:

$$\arcsin z = -i\ln\!\left(iz \pm \sqrt{1 - z^2}\right), \qquad \arccos z = -i\ln\!\left(z \pm \sqrt{z^2 - 1}\right), \qquad \arctan z = \frac{i}{2}\ln\!\left(\frac{1 - iz}{1 + iz}\right)$$

> [!example] Worked Example 7. Complex logarithm, complex power $i^i$, and complex sine (Capote & Mandawe Ch. 10, pp. 249-251)
> **(a)** Find the principal value of $\operatorname{Ln}(1 - i\sqrt{3})$.
> **(b)** Find the principal value of $i^i$.
> **(c)** Evaluate $\sin(0.94 + 0.43i)$.
>
> **Basis:** Standard principal branch $-\pi < \operatorname{Arg} z \le \pi$ and radian measure for trigonometric arguments.
>
> **Part (a): Principal value of $\operatorname{Ln}(1 - i\sqrt{3})$**
> $r = \sqrt{1^2 + (-\sqrt{3})^2} = 2$; $(1, -\sqrt{3})$ lies in Quadrant IV, so $\operatorname{Arg}(1 - i\sqrt{3}) = -\pi/3\text{ rad}$.
> $\operatorname{Ln}(1 - i\sqrt{3}) = \ln 2 + i(-\pi/3) = 0.6931 - 1.0472i$
>
> **Part (b): Principal value of $i^i$**
> Write $i = 1 \cdot e^{i\pi/2}$, so $\operatorname{Ln}(i) = \ln 1 + i(\pi/2) = i\pi/2$.
> $i^i = e^{i \operatorname{Ln}(i)} = e^{i(i\pi/2)} = e^{-\pi/2} \approx 0.2079$ (purely real).
>
> **Part (c): Evaluating $\sin(0.94 + 0.43i)$**
> $\sin(0.94 + 0.43i) = \sin(0.94)\cosh(0.43) + i\cos(0.94)\sinh(0.43)$
> With $0.94$ in radians: $\sin(0.94) = 0.8076$, $\cos(0.94) = 0.5898$, $\cosh(0.43) = 1.0939$, $\sinh(0.43) = 0.4434$.
> $\sin(0.94 + 0.43i) = (0.8076)(1.0939) + i(0.5898)(0.4434) = 0.8834 + 0.2615i$
>
> > [!success] Answer
> > **(a)** $\operatorname{Ln}(1 - i\sqrt{3}) = 0.6931 - 1.0472i$ (on $-\pi < \theta \le \pi$; see footnote for the $[0, 2\pi)$ branch).
> > **(b)** $i^i = e^{-\pi/2} \approx 0.2079$.
> > **(c)** $\sin(0.94 + 0.43i) = 0.8834 + 0.2615i$.

## 5. Analytic functions, complex integration and residue calculus

> [!tip] Quick fact
> - A complex function $f(z) = u(x,y) + iv(x,y)$ with continuous first partials is **analytic** on a domain if and only if it satisfies the **Cauchy-Riemann equations**: $u_x = v_y$ and $u_y = -v_x$.
> - Both the real part $u$ and the imaginary part $v$ of an analytic function are **harmonic** ($\nabla^2 u = 0$ and $\nabla^2 v = 0$), and their level curves intersect orthogonally.
> - **Cauchy's Integral Theorem:** if $f(z)$ is analytic on and inside a simple closed contour $C$, then $\oint_C f(z)\,dz = 0$.
> - **Cauchy's Residue Theorem:** for isolated singularities $z_1, \dots, z_k$ strictly inside a positively oriented simple closed contour $C$, $\oint_C f(z)\,dz = 2\pi i \sum \operatorname{Res}(f, z_j)$.

### 5.1 Analytic functions, Cauchy-Riemann equations and conformal mapping

A complex function $w = f(z) = u(x,y) + iv(x,y)$ is **differentiable** at $z_0$ if the limit $f'(z_0) = \lim_{\Delta z \to 0} [f(z_0 + \Delta z) - f(z_0)] / \Delta z$ gives the same value regardless of the direction in which $\Delta z$ approaches $0$. A function is **analytic** (holomorphic) at $z_0$ if it is differentiable throughout some open disk centered at $z_0$, and **entire** if it is analytic everywhere on $\mathbb{C}$ (for example, polynomials, $e^z$, $\sin z$, $\cos z$).

> [!info] Cauchy-Riemann equations
> Requiring the complex derivative along the real axis ($\Delta z = \Delta x$) and along the imaginary axis ($\Delta z = i\Delta y$) to agree yields the **Cauchy-Riemann equations**:
>
> Formula: $\frac{\partial u}{\partial x} = \frac{\partial v}{\partial y}$ and $\frac{\partial u}{\partial y} = -\frac{\partial v}{\partial x}$
>
> Derivative formula when analytic: $f'(z) = u_x + iv_x = v_y - iu_y$.

Differentiating the Cauchy-Riemann equations shows that $u_{xx} + u_{yy} = 0$ and $v_{xx} + v_{yy} = 0$; $u$ and $v$ are **harmonic conjugates**. Geometrically, an analytic mapping $w = f(z)$ with $f'(z_0) \neq 0$ is **conformal** at $z_0$: it preserves both the magnitude and sense of angles between intersecting curves, which underpins 2D potential flow (streamlines and equipotentials) and Möbius (linear fractional) transformations $w = (az + b)/(cz + d)$.

### 5.2 Complex power series, Laurent series and singularities

A complex **power series** $\sum_{n=0}^{\infty} a_n (z - z_0)^n$ converges absolutely inside its **circle of convergence** $|z - z_0| < R$, where the radius of convergence is found by the ratio test $R = \lim_{n \to \infty} |a_n / a_{n+1}|$ or root test $1/R = \limsup_{n \to \infty} |a_n|^{1/n}$. Around a point $z_0$ where $f(z)$ is not analytic, $f(z)$ expands on an annulus $r_1 < |z - z_0| < r_2$ as a **Laurent series** containing both positive and negative powers of $(z - z_0)$:

$$f(z) = \sum_{n=0}^{\infty} a_n (z - z_0)^n + \sum_{n=1}^{\infty} \frac{b_n}{(z - z_0)^n}$$

The negative-power sum (the **principal part**) classifies any isolated singularity at $z_0$, and the single coefficient $b_1$ of $(z - z_0)^{-1}$ is the **residue** $\operatorname{Res}(f, z_0)$:

| Singularity Type at $z_0$ | Principal Part of Laurent Series | Prototype Example |
|---|---|---|
| **Removable singularity** | No negative powers ($b_n = 0$ for all $n \ge 1$) | $\frac{\sin z}{z}$ at $z = 0$ (limit exists and is finite) |
| **Pole of order $m$** | Finite number of negative powers ending at $b_m \neq 0$ | $\frac{e^z}{(z - 1)^2}$ at $z = 1$ (double pole, $m = 2$) |
| **Essential singularity** | Infinitely many nonzero negative-power terms | $e^{1/z} = 1 + \frac{1}{z} + \frac{1}{2! z^2} + \cdots$ at $z = 0$ |

### 5.3 Cauchy's integral theorems and residue calculus

For a piecewise smooth curve $C$ of length $L$ where $|f(z)| \le M$ on $C$, the **ML-inequality** (estimation lemma) bounds the contour integral: $\left|\int_C f(z)\,dz\right| \le M L$. Three linked theorems evaluate closed contour integrals oriented counterclockwise:

1. **Cauchy-Goursat Integral Theorem:** if $f(z)$ is analytic on and inside a simple closed contour $C$, then $\oint_C f(z)\,dz = 0$. Contours may be deformed continuously without changing the integral as long as they do not cross any singularity.
2. **Cauchy's Integral Formula (and for Derivatives):** if $f(z)$ is analytic on and inside $C$ and $z_0$ lies strictly inside $C$:

$$\oint_C \frac{f(z)}{z - z_0}\,dz = 2\pi i\,f(z_0), \qquad \oint_C \frac{f(z)}{(z - z_0)^{n+1}}\,dz = \frac{2\pi i}{n!}\,f^{(n)}(z_0)$$

From this follow **Liouville's Theorem** (every bounded entire function is constant) and the **Fundamental Theorem of Algebra** (every non-constant polynomial has a complex root).

3. **Cauchy's Residue Theorem:** if $f(z)$ is analytic on and inside $C$ except at isolated singularities $z_1, \dots, z_k$ strictly inside $C$:

$$\oint_C f(z)\,dz = 2\pi i \sum_{j=1}^{k} \operatorname{Res}(f, z_j)$$

**Fast residue formulas:**
- **Simple pole ($m = 1$):** $\operatorname{Res}(f, z_0) = \lim_{z \to z_0} (z - z_0) f(z)$. For a quotient $f(z) = p(z)/q(z)$ with $p(z_0) \neq 0$, $q(z_0) = 0$, $q'(z_0) \neq 0$: $\operatorname{Res}(f, z_0) = p(z_0) / q'(z_0)$.
- **Pole of order $m$:** $\operatorname{Res}(f, z_0) = \frac{1}{(m - 1)!} \lim_{z \to z_0} \frac{d^{m-1}}{dz^{m-1}}\!\left[(z - z_0)^m f(z)\right]$.

**Evaluating real integrals by residues:**
- **Improper rational integrals** $\int_{-\infty}^{\infty} f(x)\,dx$ (where $\deg(\text{denom}) \ge \deg(\text{num}) + 2$ and no poles lie on the real axis): close the contour with a large upper-half-plane semicircle $\Gamma_R$; as $R \to \infty$, $\int_{\Gamma_R} f(z)\,dz \to 0$, giving $\int_{-\infty}^{\infty} f(x)\,dx = 2\pi i \sum_{\operatorname{Im}(z_j) > 0} \operatorname{Res}(f, z_j)$.
- **Definite trigonometric integrals** $\int_0^{2\pi} F(\cos\theta, \sin\theta)\,d\theta$: substitute $z = e^{i\theta}$ on the unit circle $|z| = 1$, with $d\theta = \frac{dz}{iz}$, $\cos\theta = \frac{z + z^{-1}}{2}$, and $\sin\theta = \frac{z - z^{-1}}{2i}$, then sum residues strictly inside $|z| < 1$.
- **Argument Principle and Nyquist stability:** for a meromorphic function $f(z)$ with $Z$ zeros and $P$ poles inside $C$ (none on $C$), $\frac{1}{2\pi i}\oint_C \frac{f'(z)}{f(z)}\,dz = Z - P$, which equals the net counterclockwise encirclements of the origin by the image curve $f(C)$. In [[Control systems]], applying this to $1 + G(s)H(s)$ around the right half-plane yields the **Nyquist stability criterion**.

![[am-05-complex-contour-poles-residues.webp|480]]
*Left: positively oriented circle $C: |z| = 2$ enclosing the double pole $z_0 = 1$ for Cauchy's Integral Formula. Right: upper-half-plane semicircular contour enclosing $z = i$ and $z = 2i$ (while excluding $-i$ and $-2i$) to evaluate $\int_{-\infty}^{\infty} \frac{dx}{(x^2+1)(x^2+4)} = \frac{\pi}{6}$ (Worked Example 8).*

> [!example] Worked Example 8. Cauchy's Integral Formula and real improper integral via Residue Theorem
> **(a)** Evaluate $\oint_{|z|=2} \frac{e^z}{(z - 1)^2}\,dz$ (counterclockwise).
> **(b)** Evaluate the real improper integral $I = \int_{-\infty}^{\infty} \frac{dx}{(x^2 + 1)(x^2 + 4)}$ using the Residue Theorem.
>
> **Basis:** Positive (counterclockwise) contour orientation and upper-half-plane closure.
>
> **Part (a): Cauchy's Integral Formula for Derivatives**
> Identify $f(z) = e^z$ (entire), $z_0 = 1$ (satisfies $|1| < 2$, so strictly inside $C$), and $n + 1 = 2 \implies n = 1$.
> $\oint_{|z|=2} \frac{e^z}{(z - 1)^2}\,dz = \frac{2\pi i}{1!} f'(1)$
> Since $f'(z) = e^z$, $f'(1) = e$:
> $\oint_{|z|=2} \frac{e^z}{(z - 1)^2}\,dz = 2\pi e\,i \approx 17.0795\,i$
>
> **Part (b): Real improper integral via UHP residues**
> Let $f(z) = \frac{1}{(z^2 + 1)(z^2 + 4)} = \frac{1}{(z - i)(z + i)(z - 2i)(z + 2i)}$.
> The degree of the denominator is $4 \ge 0 + 2$, so the integral over the upper semicircle $\Gamma_R$ vanishes as $R \to \infty$.
> Simple poles strictly in the upper half-plane ($\operatorname{Im}(z) > 0$): $z_1 = i$ and $z_2 = 2i$.
> $\operatorname{Res}(f, i) = \lim_{z \to i} \frac{1}{(z + i)(z^2 + 4)} = \frac{1}{(2i)(-1 + 4)} = \frac{1}{6i}$
> $\operatorname{Res}(f, 2i) = \lim_{z \to 2i} \frac{1}{(z^2 + 1)(z + 2i)} = \frac{1}{(-4 + 1)(4i)} = -\frac{1}{12i}$
> $I = 2\pi i \left(\frac{1}{6i} - \frac{1}{12i}\right) = 2\pi i \left(\frac{2 - 1}{12i}\right) = 2\pi i \left(\frac{1}{12i}\right) = \frac{\pi}{6} \approx 0.5236$
>
> > [!success] Answer
> > **(a)** $2\pi e\,i \approx 17.0795\,i$.
> > **(b)** $\frac{\pi}{6} \approx 0.5236$.

## 6. Hyperbolic and special functions

> [!tip] Quick fact
> - **Osborn's Rule:** to convert any standard trigonometric identity into a hyperbolic identity, replace $\sin \to \sinh$ and $\cos \to \cosh$, and **flip the sign of every term containing a product (or square) of two sines** (so $\cos^2 x + \sin^2 x = 1$ becomes $\cosh^2 x - \sinh^2 x = 1$).
> - **Gamma function:** $\Gamma(n + 1) = n\Gamma(n) = n!$ for positive integers, and $\Gamma(1/2) = \sqrt{\pi}$. $\Gamma(n)$ has vertical asymptotes (diverges) at $n = 0, -1, -2, \dots$
> - **Beta-Gamma link:** $B(m, n) = \int_0^1 x^{m-1}(1 - x)^{n-1}\,dx = \frac{\Gamma(m)\Gamma(n)}{\Gamma(m + n)}$.
> - **Error function boundaries:** $\operatorname{erf}(0) = 0$, $\operatorname{erf}(\infty) = 1$, and $\operatorname{erfc}(x) = 1 - \operatorname{erf}(x)$, so $\operatorname{erfc}(0) = 1$ and $\operatorname{erfc}(\infty) = 0$.

### 6.1 Hyperbolic functions and inverse hyperbolic logarithms

The six **hyperbolic functions** are combinations of real exponentials $e^x$ and $e^{-x}$ that parameterize the unit hyperbola $x^2 - y^2 = 1$ (and describe hanging catenary cables, cooling fin temperature profiles, and transmission line equations) *(Capote & Mandawe Ch. 10, pp. 252-254)*:

$$\sinh x = \frac{e^x - e^{-x}}{2}, \qquad \cosh x = \frac{e^x + e^{-x}}{2}, \qquad \tanh x = \frac{\sinh x}{\cosh x} = \frac{e^x - e^{-x}}{e^x + e^{-x}}$$

with reciprocals $\coth x = 1/\tanh x$, $\operatorname{sech} x = 1/\cosh x$, and $\operatorname{csch} x = 1/\sinh x$. Notice $\sinh(-x) = -\sinh x$ (odd), $\cosh(-x) = \cosh x \ge 1$ (even), and $-1 < \tanh x < 1$.

**Core hyperbolic identities** *(Capote & Mandawe Ch. 10, pp. 253-258)*:
- **Fundamental squared relations:** $\cosh^2 x - \sinh^2 x = 1$, $1 - \tanh^2 x = \operatorname{sech}^2 x$, $\coth^2 x - 1 = \operatorname{csch}^2 x$.
- **Addition and double-angle:** $\sinh(x \pm y) = \sinh x\cosh y \pm \cosh x\sinh y$, $\cosh(x \pm y) = \cosh x\cosh y \pm \sinh x\sinh y$, $\sinh 2x = 2\sinh x\cosh x$, $\cosh 2x = \cosh^2 x + \sinh^2 x = 2\cosh^2 x - 1 = 1 + 2\sinh^2 x$.
- **Complex arguments:** $\sinh(x + iy) = \sinh x\cos y + i\cosh x\sin y$ and $\cosh(x + iy) = \cosh x\cos y + i\sinh x\sin y$.
- **Link to trigonometric functions:** $\sin(ix) = i\sinh x$, $\cos(ix) = \cosh x$, $\sinh(ix) = i\sin x$, $\cosh(ix) = \cos x$.

**Inverse hyperbolic functions** convert directly into natural logarithms *(Capote & Mandawe Ch. 10, pp. 258-259)*:

$$\operatorname{arcsinh} x = \ln\!\left(x + \sqrt{x^2 + 1}\right), \qquad \operatorname{arccosh} x = \ln\!\left(x + \sqrt{x^2 - 1}\right)\ (x \ge 1), \qquad \operatorname{arctanh} x = \frac{1}{2}\ln\!\left(\frac{1 + x}{1 - x}\right)\ (|x| < 1)$$

### 6.2 Gamma and Beta functions

> [!info] Gamma function $\Gamma(n)$
> The **Gamma function** extends the factorial to real and complex numbers via the improper integral (convergent for $\operatorname{Re}(n) > 0$):
>
> Formula: $\Gamma(n) = \int_0^{\infty} x^{n-1} e^{-x}\,dx$
>
> Key values: $\Gamma(n+1) = n\Gamma(n)$, $\Gamma(n+1) = n!$ for $n \in \{0, 1, 2, \dots\}$, and $\Gamma(1/2) = \sqrt{\pi}$.
>
> *(Capote & Mandawe Ch. 10, pp. 261-263)*

For **negative non-integers** $n < 0$ ($n \notin \{0, -1, -2, \dots\}$), the Gamma function is defined analytically by inverting the recursion formula:

$$\Gamma(n) = \frac{\Gamma(n + 1)}{n}$$

At $n = 0, -1, -2, \dots$, the denominator hits zero, so $\Gamma(n)$ has simple poles and is **undefined** (diverges to $\pm\infty$).[^gamma-pole] Two useful identities are **Euler's reflection formula** $\Gamma(n)\Gamma(1 - n) = \frac{\pi}{\sin(n\pi)}$ (non-integer $n$) and the half-integer formula $\Gamma\!\left(m + \frac{1}{2}\right) = \frac{1 \cdot 3 \cdot 5 \cdots (2m - 1)}{2^m}\sqrt{\pi}$.

> [!info] Beta function $B(m, n)$
> For $m > 0$ and $n > 0$, the **Beta function** evaluates polynomial and trigonometric definite integrals directly through Gamma values:
>
> Formula: $B(m, n) = \int_0^1 x^{m-1}(1 - x)^{n-1}\,dx = 2\int_0^{\pi/2} \sin^{2m-1}\theta \cos^{2n-1}\theta\,d\theta = \frac{\Gamma(m)\Gamma(n)}{\Gamma(m + n)}$
>
> Symmetry: $B(m, n) = B(n, m)$.
>
> *(Capote & Mandawe Ch. 10, pp. 263-264)*

### 6.3 Error function and special engineering integrals

In transient heat conduction (semi-infinite solid) and normal probability, the **error function** $\operatorname{erf}(x)$ and **complementary error function** $\operatorname{erfc}(x)$ are defined by *(Capote & Mandawe Ch. 10, p. 268)*:

$$\operatorname{erf}(x) = \frac{2}{\sqrt{\pi}} \int_0^x e^{-t^2}\,dt = \frac{2}{\sqrt{\pi}}\left(x - \frac{x^3}{3 \cdot 1!} + \frac{x^5}{5 \cdot 2!} - \frac{x^7}{7 \cdot 3!} + \cdots\right)$$

$$\operatorname{erfc}(x) = 1 - \operatorname{erf}(x) = \frac{2}{\sqrt{\pi}} \int_x^{\infty} e^{-t^2}\,dt$$

At the boundaries, $\operatorname{erf}(0) = 0$, $\operatorname{erf}(\infty) = 1$, $\operatorname{erfc}(0) = 1$,[^erfc-zero] and $\operatorname{erfc}(\infty) = 0$. Other non-elementary integrals tabulated in engineering handbooks include the **Sine Integral** $\operatorname{Si}(x) = \int_0^x \frac{\sin t}{t}\,dt$ ($\operatorname{Si}(\infty) = \pi/2$), the **Exponential Integral** $\operatorname{Ei}(x)$, and the **Fresnel integrals** $S(x) = \int_0^x \sin(t^2)\,dt$ and $C(x) = \int_0^x \cos(t^2)\,dt$ *(Capote & Mandawe Ch. 10, pp. 269-271)*.

![[am-06-hyperbolic-and-gamma-curves.webp|480]]
*Left: graphs of $\sinh x$, $\cosh x \ge 1$, and $\tanh x \in (-1, 1)$. Right: the Gamma function $\Gamma(x)$ across $(-3.5, 4.4)$, with marked values at $\Gamma(1/2) = \sqrt{\pi}$, $\Gamma(4) = 3! = 6$, and $\Gamma(-1/2) = -2\sqrt{\pi}$, plus vertical asymptotes at $x = 0, -1, -2, -3$.*

> [!example] Worked Example 9. Complex hyperbolic value, inverse hyperbolic, Gamma and Beta integrals (Capote & Mandawe Ch. 10, pp. 258, 262-264)
> **(a)** Evaluate $\cosh(0.94 + 0.43i)$ and $\operatorname{arcsinh}(2)$.
> **(b)** Evaluate $\Gamma(7/2)$ and $\Gamma(-1/2)$.
> **(c)** Evaluate $I = \int_0^1 x^5 (1 - x)^4\,dx$ using the Beta and Gamma functions.
>
> **Basis:** Radian arguments for complex trig/hyperbolic identities and exact Gamma/Beta relations.
>
> **Part (a): Complex hyperbolic and inverse hyperbolic**
> $\cosh(0.94 + 0.43i) = \cosh(0.94)\cos(0.43) + i\sinh(0.94)\sin(0.43)$
> With $\cosh(0.94) = 1.4755$, $\cos(0.43) = 0.9090$, $\sinh(0.94) = 1.0847$, $\sin(0.43) = 0.4169$:
> $\cosh(0.94 + 0.43i) = (1.4755)(0.9090) + i(1.0847)(0.4169) = 1.3410 + 0.4522i$
>
> $\operatorname{arcsinh}(2) = \ln(2 + \sqrt{2^2 + 1}) = \ln(2 + \sqrt{5}) = \ln(4.2361) \approx 1.4436$
>
> **Part (b): Gamma function at positive and negative half-integers**
> $\Gamma(7/2) = \frac{5}{2} \cdot \frac{3}{2} \cdot \frac{1}{2} \cdot \Gamma(1/2) = \frac{15}{8}\sqrt{\pi} \approx 3.3234$
> From $\Gamma(n) = \Gamma(n+1)/n$ with $n = -1/2$:
> $\Gamma(-1/2) = \frac{\Gamma(1/2)}{-1/2} = -2\sqrt{\pi} \approx -3.5449$
>
> **Part (c): Beta integral**
> Match $\int_0^1 x^{m-1}(1 - x)^{n-1}\,dx$ with $m - 1 = 5 \implies m = 6$ and $n - 1 = 4 \implies n = 5$:
> $I = B(6, 5) = \frac{\Gamma(6)\Gamma(5)}{\Gamma(6 + 5)} = \frac{5!\,4!}{10!} = \frac{120 \times 24}{3{,}628{,}800} = \frac{1}{1{,}260} \approx 7.9365 \times 10^{-4}$
>
> > [!success] Answer
> > **(a)** $\cosh(0.94 + 0.43i) = 1.3410 + 0.4522i$; $\operatorname{arcsinh}(2) = 1.4436$.
> > **(b)** $\Gamma(7/2) = \frac{15}{8}\sqrt{\pi} \approx 3.3234$; $\Gamma(-1/2) = -2\sqrt{\pi} \approx -3.5449$.
> > **(c)** $I = \frac{1}{1{,}260} \approx 7.9365 \times 10^{-4}$.

## 7. Self-checks

> [!question]- 1. A $3 \times 3$ matrix $A$ has $\det(A) = 5$. What is $\det(2A)$?
> > [!success]- Answer
> > $40$. Multiplying the entire $3 \times 3$ matrix by $2$ multiplies each of the three rows by $2$, so $\det(2A) = 2^3 \det(A) = 8(5) = 40$.

> [!question]- 2. Without expanding a quadratic, what are the eigenvalues, trace, and determinant of $M = \begin{pmatrix} 3 & 1 \\ 0 & 5 \end{pmatrix}$?
> > [!success]- Answer
> > Eigenvalues $\lambda_1 = 3$ and $\lambda_2 = 5$ (main diagonal of an upper triangular matrix); $\operatorname{tr}(M) = 3 + 5 = 8$; $\det(M) = 3 \times 5 = 15$.

> [!question]- 3. For what value of $k$ are the vectors $\mathbf{u} = 3\mathbf{i} - 2\mathbf{j} + k\mathbf{k}$ and $\mathbf{v} = 4\mathbf{i} + 6\mathbf{j} - 2\mathbf{k}$ orthogonal?
> > [!success]- Answer
> > $k = 0$. Orthogonality requires $\mathbf{u} \cdot \mathbf{v} = (3)(4) + (-2)(6) + k(-2) = 12 - 12 - 2k = 0 \implies k = 0$.

> [!question]- 4. Simplify $i^{2027}$.
> > [!success]- Answer
> > $-i$. Divide $2027$ by $4$: $2027 = 4(506) + 3$, so $i^{2027} = i^3 = -i$.

> [!question]- 5. Find all three cube roots of $z = 8\angle 60^\circ$ in polar form.
> > [!success]- Answer
> > $2\angle 20^\circ$, $2\angle 140^\circ$, and $2\angle 260^\circ$. Modulus is $8^{1/3} = 2$, initial angle is $60^\circ / 3 = 20^\circ$, and angular spacing is $360^\circ / 3 = 120^\circ$.

> [!question]- 6. Evaluate $\sinh(\ln 3)$ exactly without a calculator.
> > [!success]- Answer
> > $\frac{4}{3}$. Using $\sinh x = \frac{e^x - e^{-x}}{2}$, $\sinh(\ln 3) = \frac{e^{\ln 3} - e^{-\ln 3}}{2} = \frac{3 - 1/3}{2} = \frac{8/3}{2} = \frac{4}{3}$.

> [!question]- 7. Evaluate $\int_0^{\pi/2} \sin^3\theta \cos^5\theta\,d\theta$ using the Beta function.
> > [!success]- Answer
> > $\frac{1}{24}$. Match $2m - 1 = 3 \implies m = 2$ and $2n - 1 = 5 \implies n = 3$. Then $\int_0^{\pi/2} \sin^3\theta \cos^5\theta\,d\theta = \frac{1}{2} B(2, 3) = \frac{1}{2}\frac{\Gamma(2)\Gamma(3)}{\Gamma(5)} = \frac{1}{2}\frac{1!\,2!}{4!} = \frac{1}{2}\cdot\frac{2}{24} = \frac{1}{24}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: $3 \times 3$ and $4 \times 4$ determinants, inverses and scaling
- **Spot it:** Given a $3 \times 3$ or $4 \times 4$ matrix and asked for $\det(A)$, $\operatorname{adj}(A)$, $A^{-1}$, or $\det(B)$ after row operations.
- **3-Minute Steps:**
  1. For $3 \times 3$, enter the matrix in calculator Matrix Mode (`MatA`) to read $\det(A)$ and $A^{-1}$ directly; multiply $A^{-1}$ by $\det(A)$ to obtain $\operatorname{adj}(A)$ without computing nine cofactors by hand.
  2. For $4 \times 4$, pick a pivot entry equal to $1$ (or create one by a row addition), apply pivotal condensation to drop to $3 \times 3$, and evaluate the $3 \times 3$ in calculator Matrix Mode.
  3. For row-operation problems, track only the scaling factor ($k$ per row, $k^n$ for whole matrix) and row swaps ($-1$ per swap); row additions change nothing.
- **Traps and conventions:** Never apply Sarrus's rule to a $4 \times 4$ determinant. Do not forget to **transpose** the cofactor matrix when forming $\operatorname{adj}(A)$.
- **Sanity check:** For $A^{-1}$, multiply row 1 of $A$ by column 1 of $A^{-1}$; the dot product must equal $1$.

### Pattern 2: Eigenvalues and eigenvectors of $2 \times 2$ matrices
- **Spot it:** "Find the eigenvalues / eigenvectors" of a $2 \times 2$ matrix $A$.
- **3-Minute Steps:**
  1. Compute $\operatorname{tr}(A) = a_{11} + a_{22}$ and $\det(A) = a_{11}a_{22} - a_{12}a_{21}$.
  2. Solve $\lambda^2 - \operatorname{tr}(A)\lambda + \det(A) = 0$ (or read off the diagonal immediately if $A$ is triangular).
  3. Substitute each $\lambda$ into $(A - \lambda I)\mathbf{x} = \mathbf{0}$; from row 1 ($p x_1 + q x_2 = 0$), read an eigenvector directly as $(-q, p)^T$.
- **Traps and conventions:** Any nonzero scalar multiple of an eigenvector is also a valid eigenvector, so check whether the answer choices normalize it to unit length or scale to integers.
- **Sanity check:** $\lambda_1 + \lambda_2 = \operatorname{tr}(A)$ and $\lambda_1 \lambda_2 = \det(A)$.

### Pattern 3: 3D vectors (dot product, angle, cross product, volume)
- **Spot it:** Vectors given in $\mathbf{i}, \mathbf{j}, \mathbf{k}$ form asking for angle $\theta$, unit vector, perpendicular vector, triangle area, or parallelepiped volume.
- **3-Minute Steps:**
  1. Use calculator Vector Mode (`VctA`, `VctB`) for dot product $\mathbf{A}\cdot\mathbf{B}$, cross product $\mathbf{A}\times\mathbf{B}$, and magnitudes $|\mathbf{A}|$, $|\mathbf{B}|$.
  2. Compute $\theta = \arccos\!\left(\frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{A}||\mathbf{B}|}\right)$; area of parallelogram $= |\mathbf{A}\times\mathbf{B}|$ (divide by $2$ for triangle); volume $= |\det[\mathbf{A}, \mathbf{B}, \mathbf{C}]|$.
- **Traps and conventions:** Watch the minus sign on the $\mathbf{j}$-component of $\mathbf{A}\times\mathbf{B}$ when expanding by hand. Remember $\mathbf{B}\times\mathbf{A} = -(\mathbf{A}\times\mathbf{B})$.
- **Sanity check:** $\mathbf{A}\cdot(\mathbf{A}\times\mathbf{B})$ must equal $0$.

### Pattern 4: Complex powers, roots, logarithms and complex trig
- **Spot it:** Expressions like $(a + bi)^n$, $(a + bi)^{1/n}$, $\ln(a + bi)$, $i^i$, or $\sin(x + iy)$.
- **3-Minute Steps:**
  1. Convert $a + bi$ to polar $r\angle\theta$ (check quadrant for $\theta$).
  2. For powers, compute $r^n \angle (n\theta)$; for $n$-th roots, compute $r^{1/n} \angle \frac{\theta + 360^\circ k}{n}$ for $k = 0, \dots, n-1$.
  3. For $\ln(a + bi)$, convert $\theta$ to **radians** first, then write $\ln r + i\theta$.
  4. For $\sin(x + iy)$ or $\cos(x + iy)$, put calculator in **RAD** mode and expand via $\sin x\cosh y + i\cos x\sinh y$.
- **Traps and conventions:** Leaving $\theta$ in degrees inside $\ln z = \ln r + i\theta$ or inside $\sin(x + iy)$ is the most common error. Check whether an older reviewer uses $[0, 2\pi)$ instead of $(-\pi, \pi]$ for $\operatorname{Ln} z$.
- **Sanity check:** Every $n$-th root raised to the $n$-th power must return the original modulus $r$ and angle $\theta \pmod{360^\circ}$.

### Pattern 5: Contour integrals, residues and Gamma/Beta integrals
- **Spot it:** Closed contour integral $\oint_C f(z)\,dz$, real integral $\int_{-\infty}^{\infty} f(x)\,dx$, or $\int_0^1 x^p(1-x)^q\,dx$ / $\int_0^{\pi/2} \sin^p\theta\cos^q\theta\,d\theta$.
- **3-Minute Steps:**
  1. For $\oint_C f(z)\,dz$, list all poles of the denominator and keep **only** those strictly inside $C$ (or in the upper half-plane $\operatorname{Im}(z) > 0$ for $\int_{-\infty}^{\infty} f(x)\,dx$).
  2. Compute each residue (use $p(z_0)/q'(z_0)$ for simple poles or Cauchy's derivative formula for order-$m$ poles) and multiply the sum by $2\pi i$.
  3. For Beta/Gamma integrals, shift exponents by $+1$ ($m = p + 1$, $n = q + 1$) and simplify factorials using $\Gamma(k+1) = k!$ before multiplying.
- **Traps and conventions:** Never include poles lying outside the contour $C$. In $\int_0^{\pi/2} \sin^p\theta\cos^q\theta\,d\theta = \frac{1}{2}B\!\left(\frac{p+1}{2}, \frac{q+1}{2}\right)$, do not drop the leading factor of $\frac{1}{2}$.
- **Sanity check:** For a positive real integrand like $\int_{-\infty}^{\infty} \frac{dx}{(x^2+1)(x^2+4)}$, all factors of $i$ must cancel to leave a positive real answer.

## Appendix A. Formula Sheet

| Topic | Equation | Symbols and Notes |
|---|---|---|
| Matrix multiplication | $(AB)_{ij} = \sum_{k=1}^p a_{ik} b_{kj}$ | $A$ ($m \times p$), $B$ ($p \times n$); $AB \neq BA$ in general |
| Determinant scaling | $\det(kA) = k^n \det(A)$, $\det(AB) = \det(A)\det(B)$ | $n$ = order of square matrix $A$; $\det(A^T) = \det(A)$ |
| Cofactor & inverse | $C_{ij} = (-1)^{i+j} M_{ij}$, $A^{-1} = \frac{1}{\det(A)} C^T$ | $\operatorname{adj}(A) = C^T$; invertible iff $\det(A) \neq 0$ |
| Pivotal condensation | $\det(A) = \frac{(-1)^{p+q}}{a_{pq}^{n-2}} \det[a_{pq}a_{ij} - a_{iq}a_{pj}]$ | Reduces $n \times n$ to $(n-1) \times (n-1)$ about pivot $a_{pq}$ |
| Eigenvalue equation | $\det(A - \lambda I) = 0$, $A\mathbf{x} = \lambda\mathbf{x}$ | $\sum \lambda_i = \operatorname{tr}(A)$, $\prod \lambda_i = \det(A)$ |
| 3D dot product | $\mathbf{A}\cdot\mathbf{B} = a_1 b_1 + a_2 b_2 + a_3 b_3 = |\mathbf{A}||\mathbf{B}|\cos\theta$ | Orthogonal iff $\mathbf{A}\cdot\mathbf{B} = 0$; $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = \frac{\mathbf{A}\cdot\mathbf{B}}{|\mathbf{B}|}$ |
| 3D cross product | $\mathbf{A}\times\mathbf{B} = \det[\mathbf{i},\mathbf{j},\mathbf{k};\, \mathbf{A};\, \mathbf{B}]$, $|\mathbf{A}\times\mathbf{B}| = |\mathbf{A}||\mathbf{B}|\sin\theta$ | Parallelogram area $= |\mathbf{A}\times\mathbf{B}|$; $\mathbf{B}\times\mathbf{A} = -\mathbf{A}\times\mathbf{B}$ |
| Triple products | $V = |\mathbf{A}\cdot(\mathbf{B}\times\mathbf{C})|$, $\mathbf{A}\times(\mathbf{B}\times\mathbf{C}) = \mathbf{B}(\mathbf{A}\cdot\mathbf{C}) - \mathbf{C}(\mathbf{A}\cdot\mathbf{B})$ | Coplanar iff $\mathbf{A}\cdot(\mathbf{B}\times\mathbf{C}) = 0$ |
| Del operators | $\nabla f$, $\nabla\cdot\mathbf{F} = P_x + Q_y + R_z$, $\nabla\times\mathbf{F}$ | Conservative iff $\nabla\times\mathbf{F} = \mathbf{0}$; $\int_C \nabla\phi\cdot d\mathbf{r} = \phi(b) - \phi(a)$ |
| Complex forms | $z = x + iy = r(\cos\theta + i\sin\theta) = r e^{i\theta}$ | $r = \sqrt{x^2 + y^2}$, $z\bar{z} = r^2$, $\theta$ in rad for $e^{i\theta}$ |
| De Moivre & roots | $z^n = r^n \angle(n\theta)$, $z^{1/n} = r^{1/n} \angle\left(\frac{\theta + 360^\circ k}{n}\right)$ | $k = 0, 1, \dots, n - 1$ ($n$ distinct roots) |
| Complex log & power | $\ln z = \ln r + i(\theta + 2\pi k)$, $z^c = e^{c \ln z}$ | Principal branch $\operatorname{Ln} z$: $-\pi < \theta \le \pi$ (rad) |
| Complex trig | $\sin(x+iy) = \sin x\cosh y + i\cos x\sinh y$ | $\cos(x+iy) = \cos x\cosh y - i\sin x\sinh y$ ($x$ in rad) |
| Cauchy-Riemann | $u_x = v_y$, $u_y = -v_x$ | Necessary and sufficient (with continuous partials) for analyticity |
| Cauchy integral & residues | $\oint_C \frac{f(z)}{(z-z_0)^{n+1}}dz = \frac{2\pi i}{n!}f^{(n)}(z_0)$, $\oint_C f(z)dz = 2\pi i \sum \operatorname{Res}$ | Sum residues strictly inside positively oriented $C$ |
| Hyperbolic identities | $\sinh x = \frac{e^x - e^{-x}}{2}$, $\cosh x = \frac{e^x + e^{-x}}{2}$, $\cosh^2 x - \sinh^2 x = 1$ | $\operatorname{arcsinh} x = \ln(x + \sqrt{x^2+1})$, $\operatorname{arccosh} x = \ln(x + \sqrt{x^2-1})$ |
| Gamma & Beta | $\Gamma(n+1) = n\Gamma(n) = n!$, $\Gamma(1/2) = \sqrt{\pi}$, $B(m,n) = \frac{\Gamma(m)\Gamma(n)}{\Gamma(m+n)}$ | $\Gamma(n) = \frac{\Gamma(n+1)}{n}$ for negative non-integers; poles at $0, -1, -2, \dots$ |
| Error function | $\operatorname{erf}(x) = \frac{2}{\sqrt{\pi}}\int_0^x e^{-t^2}dt$, $\operatorname{erfc}(x) = 1 - \operatorname{erf}(x)$ | $\operatorname{erf}(0) = 0, \operatorname{erf}(\infty) = 1, \operatorname{erfc}(0) = 1$ |

## Appendix B. Board Traps

1. **Forgetting to transpose the cofactor matrix.** $\operatorname{adj}(A) = C^T$, not $C$. Omitting the transpose scrambles all off-diagonal entries of $A^{-1}$.
2. **Applying Sarrus's rule to a $4 \times 4$ determinant.** Sarrus's diagonal shortcut works **only** for $3 \times 3$ matrices; for $4 \times 4$ and larger, use cofactor expansion or pivotal condensation.
3. **Confusing single-row scaling with full-matrix scaling.** Multiplying one row by $k$ gives $k\det(A)$, whereas multiplying an entire $n \times n$ matrix $A$ by $k$ gives $k^n \det(A)$.
4. **Assuming matrix division is commutative.** $A B^{-1}$ and $B^{-1} A$ are generally different matrices; check whether a system is $XB = A$ ($X = AB^{-1}$) or $BX = A$ ($X = B^{-1}A$).
5. **Forgetting the negative sign on the $\mathbf{j}$ cofactor in $\mathbf{A}\times\mathbf{B}$.** The middle component of a $3 \times 3$ cross-product determinant is $-(a_1 b_3 - a_3 b_1) = a_3 b_1 - a_1 b_3$.
6. **Using degrees inside $\ln z = \ln r + i\theta$ or $e^{i\theta}$.** Euler's identity and complex logarithms require $\theta$ in **radians**, never degrees.
7. **Quadrant errors in $\theta = \arctan(y/x)$.** A calculator's $\arctan(y/x)$ returns angles only in $(-90^\circ, 90^\circ)$; for Quadrant II ($x < 0, y > 0$) add $180^\circ$, and for Quadrant III ($x < 0, y < 0$) add or subtract $180^\circ$.
8. **Branch-cut disagreement on principal $\operatorname{Ln} z$.** Modern complex analysis uses $-\pi < \operatorname{Arg} z \le \pi$, whereas some older Philippine board reviewers use $0 \le \theta < 2\pi$ (see footnote `[^log-branch]`).
9. **Forgetting that $\sin z$ and $\cos z$ are unbounded for complex $z$.** Unlike real trigonometry, $\cos(iy) = \cosh y \ge 1$ can exceed $1$ without limit.
10. **Counting poles outside the contour in Residue Calculus.** Only singularities strictly inside $C$ (or in the upper half-plane $\operatorname{Im}(z) > 0$ for standard semicircular closure) contribute to $\oint_C f(z)\,dz$.
11. **Missing the sign flip in hyperbolic identities.** $\cosh^2 x - \sinh^2 x = 1$ carries a minus sign between the squared terms.
12. **Evaluating $\Gamma(n)$ at zero or negative integers.** $\Gamma(0), \Gamma(-1), \Gamma(-2)$ do not exist (they diverge to $\pm\infty$); the negative recursion applies only to negative **non-integers** like $-1/2$.
13. **Dropping the $\frac{1}{2}$ in the trigonometric Beta integral.** $\int_0^{\pi/2} \sin^{2m-1}\theta \cos^{2n-1}\theta\,d\theta = \frac{1}{2}B(m, n)$, not $B(m, n)$.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Pages | Placement in Pack |
|---|---|---|
| Capote & Mandawe, Ch. 10 | pp. 244-248 (PDF pp. 133-135) | Section 4.1, 4.2 (complex unit $j$, powers, rectangular/polar/exponential forms, De Moivre powers and fourth roots; Worked Example 6) |
| Capote & Mandawe, Ch. 10 | pp. 249-252 (PDF pp. 136-137) | Section 4.3 (complex logarithms, complex trig and inverse trig functions; Worked Example 7) |
| Capote & Mandawe, Ch. 10 | pp. 252-261 (PDF pp. 137-142) | Section 6.1 (hyperbolic functions, identities, complex hyperbolic values, inverse hyperbolic logarithms; Worked Example 9a) |
| Capote & Mandawe, Ch. 10 | pp. 261-265 (PDF pp. 142-144) | Section 6.2 (Gamma function, recursion, reflection, Beta function and relation to Gamma; Worked Example 9b-c) |
| Capote & Mandawe, Ch. 10 | pp. 265-268 (PDF pp. 144-145) | Not used here (arithmetic, geometric, and power series of constants live in [[Sequences, Series, and Progressions]]) |
| Capote & Mandawe, Ch. 10 | pp. 268-271 (PDF pp. 145-147) | Section 6.3 (error function, complementary error function, exponential/sine/cosine and Fresnel integrals) |
| Capote & Mandawe, Ch. 10 | pp. 271-279 (PDF pp. 147-151) | Section 1.3 (determinants, minors, cofactors, 8 determinant theorems, pivotal element condensation; Worked Example 1b) |
| Capote & Mandawe, Ch. 10 | pp. 279-287 (PDF pp. 151-155) | Section 1.1, 1.2, 1.4 (matrix types, operations, adjoint, inverse and matrix quotient; Worked Example 2a) |
| Capote & Mandawe, Ch. 10 | pp. 287-288 (PDF pp. 155-156) | Section 2.2 (eigenvalues and eigenvectors of $2 \times 2$ matrices; Worked Example 3a-b) |
| Capote & Mandawe, Ch. 10 | pp. 288-298 (PDF pp. 156-160) | Not used here (Laplace transforms live in [[Laplace Transforms]]; Fourier series live in [[Fourier analysis, PDEs & numerical methods]]) |
| AERC Day 01 | pp. 3-4 | Section 1.1-1.4 (transpose, determinant properties, cofactor, classical adjoint, $3 \times 3$ and $4 \times 4$ matrix problems; Worked Examples 1a, 1c, 2b) |
| AERC Day 02 | pp. 1-3 | Section 3.1-3.3 and Section 4.1-4.2 (complex arithmetic, polar/exponential forms, De Moivre powers/roots, 3D vectors, dot/cross products; Worked Examples 4 and 6) |
| Secret.pdf | pp. 2-3 | Section 1.3-1.4 and Section 3.1-3.2 (minors, cofactors, adjoint, pivotal condensation, inverse steps, 3D dot and cross products) |

### Figure Specifications (`Images/`)

| Filename | Section | Content and Data Basis |
|---|---|---|
| `am-01-matrix-eigenvalues-transform.webp` | Section 2.2 | 2D linear transformation of the unit square ($|\det A| = 4$) and invariant eigenvector directions $\mathbf{v}_1 \parallel (2,3)$, $\mathbf{v}_2 \parallel (-1,1)$ for $A = \begin{pmatrix} 1 & 2 \\ 3 & 2 \end{pmatrix}$ (Worked Example 3b) |
| `am-02-vector-dot-cross-projection.webp` | Section 3.3 | 3D plot of $\mathbf{A}=(2,4,8)$, $\mathbf{B}=(-2,1,-4)$, and $\mathbf{A}\times\mathbf{B}=(-24,-8,10)$, plus 2D spanned plane showing $\theta = 139.63^\circ$ and $\operatorname{comp}_{\mathbf{B}}\mathbf{A} = -6.98$ (Worked Example 4) |
| `am-03-vector-fields-grad-div-curl.webp` | Section 3.4 | Three-panel 2D field visualization of gradient $\nabla(x^2+y^2)$, positive divergence $\nabla\cdot\langle x,y\rangle = 2$, and counterclockwise curl $\nabla\times\langle -y,x\rangle = 2\mathbf{k}$ |
| `am-04-argand-demoivre-roots.webp` | Section 4.2 | Argand diagram of the four fourth roots of $z = -4\sqrt{3}+4i = 8\angle 150^\circ$ inscribed on the circle $r = 8^{1/4} \approx 1.682$ at $37.5^\circ, 127.5^\circ, 217.5^\circ, 307.5^\circ$ (Worked Example 6d) |
| `am-05-complex-contour-poles-residues.webp` | Section 5.3 | Positively oriented circle $|z|=2$ enclosing double pole $z=1$ (left) and upper-half-plane semicircular contour enclosing $z=i, 2i$ for $\int_{-\infty}^{\infty} \frac{dx}{(x^2+1)(x^2+4)} = \frac{\pi}{6}$ (right, Worked Example 8) |
| `am-06-hyperbolic-and-gamma-curves.webp` | Section 6.3 | Graphs of $\sinh x$, $\cosh x$, $\tanh x$ (left) and $\Gamma(x)$ on $(-3.5, 4.4)$ marking $\Gamma(1/2)=\sqrt{\pi}$, $\Gamma(4)=6$, $\Gamma(-1/2)=-2\sqrt{\pi}$, and vertical asymptotes at $0, -1, -2, -3$ (right) |

[^diag-def]: Capote & Mandawe defines a diagonal matrix as "any matrix whose elements above or below the principal diagonal are zeros." Using "or" describes a triangular matrix; a diagonal matrix requires all off-diagonal entries **both** above and below the principal diagonal to be zero. *(Capote & Mandawe Ch. 10, p. 281)*
[^mat-div]: Capote & Mandawe writes matrix "division" as $A/B = AB^{-1}$. Because matrix multiplication is non-commutative, $AB^{-1} \neq B^{-1}A$ in general; standard linear algebra avoids the slash notation $A/B$ and writes right-multiplication ($AB^{-1}$) or left-multiplication ($B^{-1}A$) explicitly. *(Capote & Mandawe Ch. 10, pp. 285-287)*
[^aerc-vec-c]: AERC Day 02, p. 3 Problem 1D asks for $(\mathbf{A}+\mathbf{B})\cdot(\mathbf{B}+\mathbf{C})$ while omitting any definition of vector $\mathbf{C}$ from the problem statement. Worked Example 4f supplies $\mathbf{C} = \mathbf{i} + 2\mathbf{k}$ to demonstrate the scalar triple product and volume calculation. *(AERC Day 02, p. 3)*
[^log-branch]: Capote & Mandawe evaluates the principal value of $\ln(1 - j\sqrt{3})$ using $\theta = 300^\circ = 5\pi/3$ on the branch $0 \le \theta < 2\pi$ to obtain $0.693 + j5.236$. Standard complex analysis defines the principal branch $\operatorname{Ln} z$ on $-\pi < \operatorname{Arg} z \le \pi$, where $\theta = -\pi/3$ and the value is $0.6931 - 1.0472i$. On Philippine board exam MCQs, check which branch matches the printed options. *(Capote & Mandawe Ch. 10, pp. 249-250)*
[^gamma-pole]: Capote & Mandawe prints an example evaluating $\int_0^{\infty} e^{-x} x^{-3}\,dx$ as $\Gamma(-2)$. Both the integral and $\Gamma(-2)$ diverge because $\Gamma(n)$ has simple poles at $n = 0, -1, -2, \dots$; the recursion $\Gamma(n) = \Gamma(n+1)/n$ extends $\Gamma(n)$ only to negative non-integers (such as $n = -1/2$). *(Capote & Mandawe Ch. 10, p. 262)*
[^erfc-zero]: Capote & Mandawe prints $EC(0) = 0$ for the complementary error function $\operatorname{erfc}(x) = 1 - \operatorname{erf}(x)$. Because $\operatorname{erf}(0) = 0$, the correct boundary value is $\operatorname{erfc}(0) = 1 - 0 = 1$ (and $\operatorname{erfc}(\infty) = 0$). *(Capote & Mandawe Ch. 10, p. 268)*
