# Complete Engineering Mathematics Roadmap

> **Note (2026-11-26):** The curated master MESL spine—including Engineering Mathematics, Sciences, Statics, Dynamics, Allied EE/ECE, Economics, Management, BOSH, and ME Laws—now lives in `READINGS\Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)\MESL ROADMAP.md`. This file is preserved as the original Engineering Mathematics reference.

A comprehensive, topic-by-topic collegiate curriculum guide designed for engineering students, spanning foundational prerequisites through Advanced Engineering Mathematics.

---

# Part I: Prerequisite Mathematics

## 1. College and Advanced Algebra

### 1.1 Number Systems and Algebraic Foundations
*   **Real and Complex Number Systems:** Natural, whole, integer, rational, irrational, real, imaginary, and complex numbers; field axioms and properties of equality/inequality
*   **Exponents and Radicals:** Laws of integral, zero, negative, and rational exponents; simplifying radicals, rationalizing denominators/numerators, operations with radicals
*   **Polynomials:** Degree, classification, algebraic operations, special products (binomial squares/cubes, difference of squares, sum/difference of cubes)
*   **Factoring Techniques:** Greatest common factor (GCF), grouping, quadratic trinomials, completing the square, sum/difference of $n$-th powers, Sophie Germain identity
*   **Rational Expressions:** Simplification, operations, complex fractions

### 1.2 Equations and Inequalities
*   **Linear Equations:** Single-variable equations, literal equations, absolute value equations
*   **Quadratic Equations:** Factoring, completing the square, quadratic formula, discriminant and nature of roots, Vieta's formulas (sum and product of roots), equations reducible to quadratic form
*   **Higher-Degree Polynomial Equations:** Polynomial long division, synthetic division, Remainder Theorem, Factor Theorem, Rational Root Theorem, Descartes' Rule of Signs, Upper and Lower Bound Theorems, Fundamental Theorem of Algebra, Conjugate Root Theorem
*   **Radical and Rational Equations:** Extraneous solutions and domain restrictions
*   **Inequalities:** Linear, compound, absolute value, quadratic, polynomial, and rational inequalities (sign chart / critical value method)

### 1.3 Functions and Relations
*   **Fundamentals:** Relations vs. functions, vertical line test, domain and range, function notation, piecewise-defined functions
*   **Properties:** Even, odd, and neither functions; increasing, decreasing, and constant intervals; one-to-one (injective), onto (surjective), and bijective functions (horizontal line test)
*   **Operations:** Algebra of functions, composition of functions ($f \circ g$), inverse functions ($f^{-1}$)
*   **Graphing and Transformations:** Parent functions, vertical/horizontal shifts, reflections, stretches/compressions

### 1.4 Exponential and Logarithmic Functions
*   **Exponential Functions:** Graphs, asymptotic behavior, natural base $e$, compound and continuous interest models
*   **Logarithmic Functions:** Common ($\log_{10}$) and natural ($\ln$) logarithms, laws of logarithms, change-of-base formula
*   **Equations:** Solving exponential and logarithmic equations, extraneous roots

### 1.5 Systems of Equations and Introductory Matrices
*   **Linear Systems:** Graphical, substitution, elimination, Gaussian elimination, and Gauss-Jordan elimination
*   **Determinants:** $2 \times 2$ and $3 \times 3$ determinants (Sarrus's Rule, cofactor expansion), Cramer's Rule
*   **Nonlinear Systems:** Intersections of lines and conics, substitution and elimination methods

### 1.6 Partial Fraction Decomposition
*   **Case 1:** Distinct linear factors
*   **Case 2:** Repeated linear factors
*   **Case 3:** Distinct irreducible quadratic factors
*   **Case 4:** Repeated irreducible quadratic factors
*   **Improper Rational Functions:** Polynomial long division prior to decomposition

### 1.7 Sequences, Series, and Combinatorics
*   **Progressions:** Arithmetic Progression (AP), Geometric Progression (GP), infinite geometric series, Harmonic Progression (HP), arithmetic/geometric/harmonic means
*   **Binomial Theorem:** Pascal's Triangle, binomial expansion $(a+b)^n$, finding specific terms, multinomial expansion
*   **Counting Principles:** Fundamental Counting Principle, permutations (linear, circular, with repetition), combinations
*   **Mathematical Induction:** Base case, inductive hypothesis, and inductive step proofs

### 1.8 Classical Engineering Word Problems
*   **Applied Models:** Direct, inverse, joint, and combined variation; rate/motion problems; work-rate problems; mixture and dilution problems; age, digit, coin, and clock problems

---

## 2. Plane and Spherical Trigonometry

### 2.1 Angles and Trigonometric Functions
*   **Angle Measurement:** Degrees, radians, gradians, mils; coterminal angles, reference angles, arc length ($s = r\theta$), area of a circular sector
*   **Right Triangle Trigonometry:** Six trigonometric ratios ($\sin, \cos, \tan, \csc, \sec, \cot$), cofunction identities, special angles ($0^\circ, 30^\circ, 45^\circ, 60^\circ, 90^\circ$)
*   **Unit Circle:** Circular functions, signs of trigonometric functions by quadrant (ASTC), exact values for quadrantal angles

### 2.2 Trigonometric Identities
*   **Fundamental Identities:** Reciprocal, quotient, Pythagorean, and even/odd (negative angle) identities
*   **Compound Angle Identities:** Sum and difference formulas for sine, cosine, and tangent
*   **Multiple and Sub-Multiple Angles:** Double-angle, half-angle, triple-angle, and power-reducing identities
*   **Conversion Formulas:** Product-to-sum and sum-to-product identities
*   **Auxiliary Angle Method:** Expressing $a\sin\theta + b\cos\theta$ in the form $R\sin(\theta \pm \phi)$

### 2.3 Graphing and Inverse Trigonometric Functions
*   **Graphing:** Amplitude, period, frequency, phase shift, vertical shift, asymptotes of all six functions
*   **Inverse Trigonometric Functions:** Restricted domains and principal value ranges of $\arcsin, \arccos, \arctan, \operatorname{arccsc}, \operatorname{arcsec}, \operatorname{arccot}$; evaluating composite trig-inverse trig expressions

### 2.4 Trigonometric Equations
*   **Solution Techniques:** Factoring, using identities, squaring both sides, multiple-angle equations, general solutions vs. interval solutions

### 2.5 Solutions of Oblique Triangles
*   **Laws:** Law of Sines (including the ambiguous SSA case), Law of Cosines, Law of Tangents, Mollweide's Equations
*   **Area Formulas:** $\frac{1}{2}ab\sin C$, Heron's formula, areas in terms of inscribed ($r$) and circumscribed ($R$) radii
*   **Applications:** Angles of elevation and depression, bearings and azimuths, navigation, surveying, vector resolution

### 2.6 Introductory Hyperbolic Functions
*   **Definitions:** $\sinh x, \cosh x, \tanh x, \operatorname{csch} x, \operatorname{sech} x, \coth x$ in terms of $e^x$
*   **Identities:** Osborne's Rule, fundamental hyperbolic identities, inverse hyperbolic functions in logarithmic form

### 2.7 Spherical Trigonometry
*   **Spherical Geometry Basics:** Great circles, small circles, poles, spherical angles, spherical triangles, spherical excess ($E$), area of a spherical triangle
*   **Right Spherical Triangles:** Napier's Circle and Napier's Rules for circular parts, quadrant rules
*   **Oblique Spherical Triangles:** Law of Sines, Law of Cosines for sides, Law of Cosines for angles, Napier's Analogies, half-angle and half-side formulas
*   **Applications:** Terrestrial sphere, latitude and longitude, great-circle distance, nautical miles, astronomical triangle (celestial navigation)

---

## 3. Plane and Solid Geometry (Mensuration)

### 3.1 Plane Geometry
*   **Lines and Angles:** Complementary, supplementary, vertical, and transversal-parallel line angles
*   **Triangles:** Classification, congruence (SSS, SAS, ASA, AAS, HL), similarity, Pythagorean Theorem, medians, altitudes, angle bisectors, perpendicular bisectors; centers (centroid, orthocenter, incenter, circumcenter, Euler line)
*   **Quadrilaterals:** Properties and areas of squares, rectangles, parallelograms, rhombuses, trapezoids, kites, cyclic quadrilaterals (Brahmagupta's formula, Ptolemy's Theorem)
*   **Polygons:** Interior and exterior angle sums, diagonals, regular polygons, apothem, inscribed and circumscribed polygons
*   **Circles:** Arcs, chords, secants, tangents, central/inscribed/interior/exterior angles, Power of a Point Theorem (intersecting chords, secants, tangent-secant), segments, sectors, annuli
*   **Composite Areas:** Shaded regions, Simpson's rule for irregular plane areas

### 3.2 Solid Geometry
*   **Polyhedra and Prisms:** Right and oblique prisms, truncated prisms, lateral/total surface area, volume
*   **Cylinders:** Right circular, oblique, hollow, and truncated cylinders
*   **Pyramids and Cones:** Right and oblique pyramids/cones, frustums of pyramids and cones, slant height
*   **Spheres and Spherical Parts:** Surface area and volume of spheres, hollow spheres, spherical zones (one and two bases), spherical segments, spherical sectors, spherical wedges, spherical lunes, torus
*   **General Solids:** Prismatoids and the Prismoidal Formula, Cavalieri's Principle, Platonic solids (tetrahedron, hexahedron, octahedron, dodecahedron, icosahedron), similar solids (linear, area, and volume ratios)

---

## 4. Analytic Geometry (2D and 3D)

### 4.1 Cartesian Plane Fundamentals
*   **Basic Formulas:** Distance between two points, midpoint, division of a line segment in a given ratio
*   **Lines and Angles:** Inclination, slope, parallel and perpendicular conditions, angle between two intersecting lines
*   **Polygons:** Area of a triangle and general polygon by coordinates (Shoelace Formula)

### 4.2 The Straight Line
*   **Equations of a Line:** Point-slope, slope-intercept, two-point, intercept, general ($Ax + By + C = 0$), and normal form ($x\cos\omega + y\sin\omega - p = 0$)
*   **Distances:** Directed and undirected distance from a point to a line, distance between parallel lines, equations of angle bisectors
*   **Families of Lines:** Systems of lines passing through an intersection point, parallel/perpendicular families

### 4.3 Conic Sections
*   **General Theory:** General second-degree equation $Ax^2 + Bxy + Cy^2 + Dx + Ey + F = 0$, discriminant ($B^2 - 4AC$), eccentricity ($e$), focus-directrix definition
*   **Circle:** Standard and general forms, center and radius, circle through three points, radical axis, tangents and normals to a circle
*   **Parabola:** Vertex, focus, directrix, axis of symmetry, latus rectum, standard and general forms (horizontal and vertical), reflective property
*   **Ellipse:** Center, vertices, co-vertices, foci, major/minor axes, eccentricity, directrices, latus rectum, standard and general forms
*   **Hyperbola:** Center, vertices, foci, transverse/conjugate axes, asymptotes, eccentricity, equilateral/rectangular hyperbola, conjugate hyperbola

### 4.4 Transformation of Coordinates
*   **Translation of Axes:** Shifting the origin to $(h, k)$ to simplify equations
*   **Rotation of Axes:** Rotating by angle $\theta$ using $\cot(2\theta) = \frac{A - C}{B}$ to eliminate the $xy$-term
*   **Invariants:** Identification of conics using invariants under rotation and translation

### 4.5 Curve Tracing, Polar, and Parametric Equations
*   **Algebraic Curve Tracing:** Intercepts, symmetry, extent (domain/range), horizontal/vertical/slant asymptotes, behavior at infinity
*   **Polar Coordinates:** Conversions between $(x, y)$ and $(r, \theta)$, distance formula in polar form, standard polar curves (circles, lines, limaçons, cardioids, rose curves, lemniscates, spirals, conics in polar form)
*   **Parametric Equations:** Graphing parametric curves, eliminating the parameter, cycloids, epicycloids, hypocycloids

### 4.6 Solid Analytic Geometry (3D)
*   **3D Coordinate System:** Octants, distance formula, midpoint, division of a segment in 3D
*   **Direction Cosines and Numbers:** Direction angles ($\alpha, \beta, \gamma$), $\cos^2\alpha + \cos^2\beta + \cos^2\gamma = 1$, angle between two lines in space
*   **Planes:** General equation ($Ax + By + Cz + D = 0$), intercept form, normal form, plane through three points, angle between planes, distance from a point to a plane
*   **Lines in Space:** Vector, parametric, and symmetric equations of a line; intersection of lines and planes; skew lines and shortest distance between skew lines
*   **Surfaces:** Spheres, cylinders (circular, parabolic, elliptic, hyperbolic), surfaces of revolution, quadric surfaces (ellipsoids, elliptic/hyperbolic paraboloids, hyperboloids of one and two sheets, elliptic cones)
*   **Alternative 3D Coordinate Systems:** Cylindrical coordinates $(r, \theta, z)$ and spherical coordinates $(\rho, \theta, \phi)$ and their conversions

---

# Part II: Core Collegiate Calculus & Differential Equations

## 5. Calculus 1 (Differential Calculus)

### 5.1 Functions, Limits, and Continuity
*   **Functions Review:** Algebraic, transcendental (trigonometric, inverse trigonometric, exponential, logarithmic, hyperbolic, inverse hyperbolic), and piecewise functions
*   **Concept of a Limit:** Graphical and numerical estimation, existence of limits
*   **Formal Limit Definitions:** Rigorous $\varepsilon$-$\delta$ proofs for finite limits, infinite limits, and limits at infinity
*   **Limit Evaluation:** Limit laws, direct substitution, factoring, rationalizing, trigonometric limits ($\lim_{x\to 0} \frac{\sin x}{x} = 1$, $\lim_{x\to 0} \frac{1-\cos x}{x} = 0$), exponential limits ($\lim_{x\to \infty} (1 + \frac{1}{x})^x = e$)
*   **Special Limits:** One-sided limits, infinite limits (vertical asymptotes), limits at infinity (horizontal and slant/oblique asymptotes), Squeeze (Sandwich) Theorem
*   **Continuity:** Continuity at a point, one-sided continuity, continuity on an interval, types of discontinuities (removable, jump, infinite, oscillating), Intermediate Value Theorem (IVT), Bisection method concept

### 5.2 Differentiation Fundamentals and Techniques
*   **Foundations:** Limit definition of the derivative (difference quotient / four-step rule), geometric interpretation (slope of tangent line), physical interpretation (instantaneous velocity and rate of change), differentiability vs. continuity
*   **Basic Rules:** Constant, power, constant multiple, sum, difference, product, and quotient rules
*   **Transcendental Derivatives:** Trigonometric, inverse trigonometric, exponential ($e^x, a^x$), logarithmic ($\ln x, \log_a x$), hyperbolic, and inverse hyperbolic functions
*   **Advanced Differentiation:**
    *   Chain Rule (composite functions)
    *   Implicit differentiation
    *   Logarithmic differentiation (for $f(x)^{g(x)}$ and complex products/quotients)
    *   Parametric differentiation ($\frac{dy}{dx}, \frac{d^2y}{dx^2}$)
    *   Higher-order derivatives and $n$-th derivative formulas
    *   **Leibniz's Formula:** $n$-th derivative of a product $(uv)^{(n)} = \sum_{k=0}^n \binom{n}{k} u^{(n-k)} v^{(k)}$

### 5.3 Applications of Differentiation
*   **Differential Geometry of Plane Curves:**
    *   Equations of tangent and normal lines, subtangent and subnormal
    *   Angle of intersection between two curves
    *   Curvature ($\kappa$), radius of curvature ($R$), center of curvature, circle of curvature
    *   Evolutes, involutes, and envelopes of families of curves
*   **Foundational Theorems:** Extreme Value Theorem (EVT), Fermat's Theorem on stationary points, Rolle's Theorem, Mean Value Theorem (MVT), Cauchy's Generalized Mean Value Theorem
*   **Curve Sketching and Analysis:**
    *   Critical numbers, local and absolute extrema
    *   First Derivative Test (monotonicity: increasing/decreasing)
    *   Second Derivative Test (concavity and points of inflection)
    *   Complete curve tracing for algebraic and transcendental functions
*   **Rates and Optimization:**
    *   Related rates (geometric, kinematic, fluid flow, and shadow problems)
    *   Optimization problems (maxima/minima in geometry, economics, structural design, and physics)
*   **Approximations and Indeterminate Forms:**
    *   Differentials ($dy = f'(x)\,dx$), linear approximation, error propagation (absolute, relative, percentage error)
    *   Newton-Raphson Method for root-finding
    *   L'Hôpital's Rule for $\frac{0}{0}$ and $\frac{\infty}{\infty}$
    *   Algebraic/logarithmic transformations for indeterminate products ($0 \cdot \infty$), differences ($\infty - \infty$), and powers ($0^0, 1^\infty, \infty^0$)

### 5.4 Introductory Multivariable / Partial Differentiation *(Engineering Calculus 1)*
*   **Functions of Several Variables:** Domain, range, level curves (contours), level surfaces, limits and continuity in $\mathbb{R}^2$
*   **Partial Derivatives:** First-order and higher-order partial derivatives, mixed partials, Clairaut's (Schwarz's) Theorem
*   **Differentials and Chain Rule:** Total differential ($dz$), linear approximation in 3D (tangent planes), multivariable chain rule (tree diagrams), implicit partial differentiation
*   **Directional Derivatives and Gradients:** Gradient vector ($\nabla f$), directional derivative ($D_{\mathbf{u}} f$), direction of steepest ascent/descent, normal to level surfaces

---

## 6. Calculus 2 (Integral Calculus & Series)

### 6.1 Foundations of Integration
*   **Indefinite Integrals:** Antiderivatives, constant of integration, linearity, table of standard algebraic, trigonometric, exponential, logarithmic, inverse trig, and hyperbolic integrals
*   **Definite Integrals:** Sigma notation, Riemann sums (left, right, midpoint), Darboux sums, definition of the Riemann integral, properties of definite integrals
*   **Fundamental Theorems:** Fundamental Theorem of Calculus (Parts 1 and 2), Net Change Theorem, Mean Value Theorem for Integrals, average value of a function
*   **Basic Substitution:** Integration by $u$-substitution for indefinite and definite integrals (changing limits), symmetry rules (even/odd functions)

### 6.2 Techniques of Integration
*   **Integration by Parts:** Standard formula ($\int u\,dv = uv - \int v\,du$), LIATE heuristic, tabular integration, cyclic integration by parts, reduction formulas
*   **Trigonometric Integrals:**
    *   Powers of $\sin x$ and $\cos x$
    *   Powers of $\sec x$ and $\tan x$; $\csc x$ and $\cot x$
    *   Product-to-sum integrals ($\sin mx \cos nx$, etc.)
    *   **Wallis's Formula:** Rapid evaluation of $\int_0^{\pi/2} \sin^m x \cos^n x \, dx$
*   **Trigonometric Substitution:** Integrands containing $\sqrt{a^2 - x^2}$, $\sqrt{a^2 + x^2}$, $\sqrt{x^2 - a^2}$, and completing the square for general quadratics
*   **Rational Functions:** Partial fraction decomposition (all four cases), long division for improper rational integrands
*   **Special Substitutions:**
    *   Weierstrass substitution ($t = \tan(x/2)$) for rational functions of $\sin x$ and $\cos x$
    *   Algebraic / rationalizing substitutions ($\sqrt[n]{ax+b}$), Euler substitutions
*   **Improper Integrals:**
    *   Type 1: Infinite intervals of integration
    *   Type 2: Integrands with infinite discontinuities
    *   Cauchy Principal Value, Direct and Limit Comparison Tests for convergence
*   **Advanced Integration Methods & Special Functions:**
    *   **Leibniz Integral Rule:** Differentiation under the integral sign (Feynman's trick)
    *   **Gamma Function ($\Gamma(n)$) and Beta Function ($B(m,n)$):** Definitions, recursion properties, reflection formula, relationship between Beta and Gamma functions
    *   **Elliptic Integrals:** Introductory forms of complete and incomplete elliptic integrals of the first and second kind
*   **Numerical Integration:** Midpoint Rule, Trapezoidal Rule, Simpson's $1/3$ Rule, Simpson's $3/8$ Rule, and error bound estimates

### 6.3 Applications of Integration
*   **Plane Areas:** Area under a curve, area between curves (vertical $dx$ and horizontal $dy$ strips)
*   **Volumes of Solids:**
    *   Volumes of revolution: Disk method, Washer method, Cylindrical Shell method (about coordinate axes and arbitrary lines)
    *   Volumes of solids with known cross-sections (squares, triangles, semicircles)
*   **Arc Length and Surface Area:** Arc length of smooth plane curves, area of a surface of revolution
*   **Physics and Engineering Mechanics:**
    *   Work: Variable forces, Hooke's Law (springs), pumping liquids out of tanks, lifting chains/cables
    *   Hydrostatic fluid pressure and force on submerged vertical/inclined plates
    *   Moments, centroids, and center of mass of wires, plane laminas, and solids of revolution
    *   Theorems of Pappus-Guldinus (First and Second Centroid Theorems)
    *   **Moments of Inertia:** Second moments of area ($I_x, I_y, I_0$), Parallel-Axis Theorem (Steiner's Theorem), radius of gyration ($k$)

### 6.4 Parametric and Polar Calculus
*   **Parametric Curves:** First and second derivatives ($\frac{dy}{dx}, \frac{d^2y}{dx^2}$), horizontal/vertical tangents, area under parametric curves, arc length, surface area of revolution
*   **Polar Coordinates:** Slope of tangent lines in polar form, area inside a polar curve and between polar curves, polar arc length, surface area of revolution in polar form

### 6.5 Sequences and Infinite Series
*   **Sequences:** Limit of a sequence, convergence/divergence, monotonic and bounded sequences, Monotonic Sequence Theorem, Squeeze Theorem for sequences
*   **Infinite Series Fundamentals:** Partial sums, geometric series, telescoping series, harmonic series, $p$-series
*   **Convergence Tests:**
    *   $n$-th Term Test for Divergence
    *   Integral Test (and remainder estimates)
    *   Direct Comparison Test and Limit Comparison Test
    *   Alternating Series Test (Leibniz Criterion) and alternating series remainder bound
    *   Absolute vs. conditional convergence, Riemann Rearrangement Theorem
    *   Ratio Test and Root Test
*   **Power Series:** Radius of convergence ($R$), interval of convergence (endpoint testing), term-by-term differentiation and integration of power series
*   **Taylor and Maclaurin Series:** Standard expansions ($e^x, \sin x, \cos x, \ln(1+x), \arctan x, \frac{1}{1-x}$), Taylor's Theorem with Lagrange Remainder, Binomial Series $(1+x)^k$, applications to evaluating limits and non-elementary integrals

### 6.6 Multiple Integrals *(Engineering Calculus 2 / Calc 3 Bridge)*
*   **Double Integrals:** Iterated integrals over rectangular and general regions (Type I and Type II), Fubini's Theorem, reversing the order of integration, double integrals in polar coordinates
*   **Change of Variables:** General transformations and the Jacobian determinant $\frac{\partial(x,y)}{\partial(u,v)}$
*   **Triple Integrals:** Iterated integrals in rectangular, cylindrical, and spherical coordinates
*   **Applications of Multiple Integrals:** Area, volume, mass of variable-density laminas/solids, center of mass, moments of inertia, surface area of $z = f(x,y)$

---

## 7. Ordinary Differential Equations (ODEs)

### 7.1 Fundamentals and Qualitative Analysis
*   **Classification:** ODE vs. PDE, order, degree, linear vs. nonlinear, homogeneous vs. non-homogeneous
*   **Solutions:** General, particular, and singular solutions; explicit vs. implicit solutions; Initial Value Problems (IVPs) and Boundary Value Problems (BVPs); elimination of arbitrary constants
*   **Qualitative Theory:** Direction fields (slope fields), isoclines, Picard-Lindelöf Existence and Uniqueness Theorem
*   **Autonomous Equations:** Equilibrium solutions (critical points), phase lines, stability (asymptotically stable/sink, unstable/source, semi-stable/node), bifurcation basics

### 7.2 First-Order Ordinary Differential Equations
*   **Standard Solvable Forms:**
    *   Separable equations
    *   Homogeneous equations (of degree $n$, using $y = vx$ or $x = vy$)
    *   Exact equations ($\frac{\partial M}{\partial y} = \frac{\partial N}{\partial x}$)
*   **Integrating Factors:** Finding integrating factors dependent on $x$ alone, $y$ alone, or $x^m y^n$ to make non-exact equations exact; First-order linear ODEs ($y' + P(x)y = Q(x)$)
*   **Special First-Order Equations:**
    *   Bernoulli's equation ($y' + P(x)y = Q(x)y^n$)
    *   Riccati's equation ($y' = P(x) + Q(x)y + R(x)y^2$)
    *   Clairaut's equation ($y = xy' + f(y')$) and Lagrange's (d'Alembert's) equation
    *   Equations with linear coefficients $(a_1x + b_1y + c_1)dx + (a_2x + b_2y + c_2)dy = 0$
    *   General substitutions ($v = ax + by + c$)

### 7.3 Applications of First-Order ODEs
*   **Geometry:** Orthogonal trajectories and isogonal trajectories (in Cartesian and polar coordinates)
*   **Growth, Decay, and Thermal Systems:** Exponential growth/decay, radioactive half-life, carbon dating, Newton's Law of Cooling and Heating (constant and variable ambient temperature)
*   **Chemical and Biological Systems:** Compartmental mixing/dilution problems (constant and variable volume), first- and second-order chemical reaction kinetics, logistic and Gompertz population models
*   **Mechanics, Fluids, and Circuits:** Falling bodies with linear ($kv$) and quadratic ($kv^2$) air resistance, escape velocity, Torricelli's Law (draining tanks), hanging cables (catenary), RL and RC series electrical circuits

### 7.4 Higher-Order Linear Differential Equations
*   **Linear Theory:** Linear dependence/independence, Wronskian determinant, Abel's Identity, Principle of Superposition, fundamental set of solutions, reduction of order
*   **Homogeneous Equations with Constant Coefficients:** Characteristic/auxiliary equation (distinct real roots, repeated real roots, complex conjugate roots, repeated complex roots)
*   **Non-Homogeneous Equations:**
    *   Method of Undetermined Coefficients (superposition and annihilator approaches)
    *   Method of Variation of Parameters (second-order and $n$-th order Wronskian form)
    *   Differential Operator ($D$-operator) and Inverse Operator ($1/f(D)$) methods
*   **Variable-Coefficient Equations:** Cauchy-Euler (equidimensional) equations ($x = e^t$ substitution)
*   **Reducible Nonlinear Higher-Order ODEs:** Equations with dependent variable $y$ missing ($p = y'$), equations with independent variable $x$ missing ($p = y', y'' = p\frac{dp}{dy}$)

### 7.5 Applications of Higher-Order ODEs
*   **Mechanical Vibrations:** Free undamped motion (simple harmonic), free damped motion (overdamped, critically damped, underdamped), forced vibrations (steady-state vs. transient response), beats, pure and practical resonance
*   **Electrical Systems:** RLC series circuits, electromechanical analogies
*   **Structural Mechanics:** Deflection of beams (Euler-Bernoulli elastic curve equation $EI y^{(4)} = w(x)$), buckling of columns
*   **Dynamics:** Simple and physical pendulum (linearized small-angle approximation)

### 7.6 Laplace Transforms
*   **Foundations:** Integral definition, piecewise continuity, exponential order, existence theorem, transforms of elementary functions, linearity
*   **Operational Properties:**
    *   First Shifting Theorem ($s$-shifting: $e^{at}f(t)$)
    *   Second Shifting Theorem ($t$-shifting: Unit Step / Heaviside function $u(t-a)$)
    *   Transforms of derivatives and integrals
    *   Derivatives and integrals of transforms ($t^n f(t)$ and $f(t)/t$)
    *   Transforms of periodic functions
    *   Dirac Delta (unit impulse) function $\delta(t-a)$
    *   Gamma function connection for non-integer powers $t^p$
*   **Inverse Laplace Transforms:** Linearity, partial fractions, completing the square, shifting theorems, Convolution Theorem ($(f * g)(t)$)
*   **Solving Differential Equations:** IVPs with piecewise continuous, periodic, and impulsive forcing functions; systems of ODEs; Volterra integro-differential equations

### 7.7 Systems of Differential Equations
*   **Linear Systems:**
    *   Operator / elimination method
    *   Matrix formulation ($\mathbf{x}' = A\mathbf{x} + \mathbf{g}(t)$)
    *   Eigenvalue-eigenvector method (distinct real, complex conjugate, and repeated/defective eigenvalues using generalized eigenvectors)
    *   Fundamental matrix $\Phi(t)$ and the Matrix Exponential ($e^{At}$)
    *   Variation of parameters and undetermined coefficients for non-homogeneous systems
    *   Laplace transform method for systems
*   **Nonlinear Systems & Qualitative Analysis:**
    *   Autonomous planar systems, trajectories, and phase portraits
    *   Classification of equilibrium points (nodes, saddles, spirals, centers)
    *   Linearization via the Jacobian matrix (Hartman-Grobman Theorem)
    *   Lyapunov's Direct Method for stability, limit cycles, Poincaré-Bendixson Theorem
*   **Applications:** Coupled spring-mass systems (normal modes), multi-loop electrical networks, interconnected mixing tanks, predator-prey (Lotka-Volterra) and competing species models

### 7.8 Series Solutions, Special Functions, and Boundary Value Problems
*   **Power Series Solutions:** Analytic functions, solutions about ordinary points, recurrence relations
*   **Singular Points:** Regular vs. irregular singular points, Method of Frobenius, indicial equation (three cases of indicial roots)
*   **Special Equations and Functions:**
    *   Bessel's equation, Bessel functions of the first ($J_\nu$) and second ($Y_\nu$) kind, modified Bessel functions
    *   Legendre's equation, Legendre polynomials ($P_n(x)$), Rodrigues' formula
    *   Chebyshev, Hermite, and Laguerre equations (introductory properties)
*   **Boundary Value Problems:** Eigenvalues and eigenfunctions, Sturm-Liouville theory (regular and singular), orthogonality of eigenfunctions with respect to weight functions

### 7.9 Numerical Methods for ODEs
*   **Single-Step Methods:** Euler's Method, Improved Euler's (Heun's) Method, Midpoint Method, Taylor Series Method, Fourth-Order Runge-Kutta (RK4) Method
*   **Multi-Step and System Methods:** Predictor-corrector methods (Adams-Bashforth-Moulton), solving higher-order ODEs and systems numerically, local vs. global truncation error, stiffness basics

---

# Part III: Advanced Engineering Mathematics

## 8. Advanced Engineering Mathematics

### 8.1 Linear Algebra and Matrix Theory
*   **Matrix Algebra and Systems:** Matrix operations, transpose, conjugate transpose, inverse, elementary row operations, Gauss-Jordan elimination, LU decomposition, Cholesky decomposition, rank and consistency (Rouché-Capelli Theorem)
*   **Determinants:** Properties, cofactor expansion, adjugate matrix, Cramer's Rule
*   **Vector Spaces:** Real and complex vector spaces, subspaces, linear combinations, span, linear independence, basis, dimension, change of basis
*   **Fundamental Subspaces:** Row space, column space, null space, left null space, Rank-Nullity Theorem
*   **Inner Product Spaces:** Dot product, norms, Cauchy-Schwarz and Triangle inequalities, orthogonality, orthogonal projections, Gram-Schmidt orthogonalization, QR decomposition, least-squares approximations
*   **Linear Transformations:** Kernel (null space), range, matrix representation of linear transformations
*   **Eigenvalue Problems:** Characteristic polynomial, eigenvalues, eigenvectors, algebraic vs. geometric multiplicity, Cayley-Hamilton Theorem, similarity transformations, diagonalization
*   **Special Matrices and Decompositions:**
    *   Symmetric, skew-symmetric, orthogonal, Hermitian, skew-Hermitian, unitary, and normal matrices
    *   Spectral Theorem for symmetric/Hermitian matrices
    *   Quadratic forms, definiteness (positive/negative definite, indefinite), Principal Axis Theorem
    *   Jordan Canonical Form (for non-diagonalizable matrices)
    *   Singular Value Decomposition (SVD) and pseudoinverse

### 8.2 Vector Calculus (Multivariable Calculus / Calculus 3)
*   **Vector Algebra:** Vectors in $\mathbb{R}^2$ and $\mathbb{R}^3$, dot product, cross product, scalar and vector triple products, projections
*   **Vector-Valued Functions:** Space curves, limits, derivatives, integrals, arc length, unit tangent ($\mathbf{T}$), principal normal ($\mathbf{N}$), binormal ($\mathbf{B}$), Frenet-Serret formulas, curvature ($\kappa$), torsion ($\tau$), tangential and normal components of acceleration
*   **Differential Vector Calculus:**
    *   Scalar fields and vector fields
    *   Del operator ($\nabla$), gradient ($\nabla f$), divergence ($\nabla \cdot \mathbf{F}$), curl ($\nabla \times \mathbf{F}$), Laplacian ($\nabla^2 f$)
    *   Vector calculus identities (e.g., $\nabla \times (\nabla f) = \mathbf{0}$, $\nabla \cdot (\nabla \times \mathbf{F}) = 0$)
    *   Irrotational (conservative) and solenoidal (incompressible) fields
    *   Gradient, divergence, curl, and Laplacian in curvilinear coordinates (cylindrical and spherical)
*   **Line Integrals:** Line integrals of scalar and vector fields (work, circulation), Fundamental Theorem for Line Integrals, path independence, finding scalar potential functions
*   **Surface Integrals:** Parametric surfaces, tangent planes, surface area, surface integrals of scalar fields, flux integrals of vector fields across oriented surfaces
*   **Integral Theorems:**
    *   **Green's Theorem** (circulation-curl and flux-divergence forms in the plane)
    *   **Stokes' Theorem** (relating surface integral of curl to closed line integral)
    *   **Gauss's Divergence Theorem** (relating volume integral of divergence to closed surface flux)

### 8.3 Fourier Analysis
*   **Fourier Series:**
    *   Periodic functions, orthogonality of trigonometric systems
    *   Euler-Fourier formulas for period $2\pi$ and arbitrary period $2L$
    *   Dirichlet conditions for convergence, Gibbs phenomenon
    *   Even and odd functions, half-range cosine and sine expansions
    *   Complex (exponential) form of Fourier series, amplitude and phase spectra
    *   Parseval's Identity (power theorem)
    *   Forced oscillations with general periodic forcing functions
*   **Fourier Integrals:** Transition from series to non-periodic functions, Fourier Cosine and Sine Integrals
*   **Fourier Transforms:**
    *   Continuous Fourier Transform, Inverse Fourier Transform, Fourier Sine and Cosine Transforms
    *   Properties: Linearity, time/frequency shifting, scaling, differentiation, integration, duality, Convolution Theorem, Plancherel/Parseval's Theorem
    *   Discrete Fourier Transform (DFT) and Fast Fourier Transform (FFT) fundamentals

### 8.4 Partial Differential Equations (PDEs)
*   **Fundamentals:** Order, linearity, superposition, classification of second-order linear PDEs (elliptic, parabolic, hyperbolic) via discriminant
*   **First-Order PDEs:** Method of characteristics, transport equation
*   **Method of Separation of Variables:** Eigenfunction expansions, homogeneous and non-homogeneous boundary conditions (Dirichlet, Neumann, Robin)
*   **The Wave Equation (Hyperbolic):**
    *   1D vibrating string (fixed ends, plucked/struck string), D'Alembert's traveling wave solution
    *   2D vibrating membrane (rectangular and circular/polar coordinates using Bessel functions)
*   **The Heat / Diffusion Equation (Parabolic):**
    *   1D heat conduction in a bar (zero ends, insulated ends, non-zero steady-state vs. transient solutions)
    *   2D heat conduction and cooling in rectangular/cylindrical domains
*   **Laplace's and Poisson's Equations (Elliptic):**
    *   Steady-state temperature and electrostatic potential in rectangular domains (Dirichlet/Neumann problems)
    *   Laplace's equation in polar coordinates (disk/annulus, Poisson's integral formula)
    *   Laplace's equation in cylindrical (Bessel functions) and spherical coordinates (Legendre polynomials and spherical harmonics)
*   **Transform Methods for PDEs:** Solving PDEs on infinite and semi-infinite domains using Fourier Transforms and Laplace Transforms; introductory Green's functions

### 8.5 Complex Analysis
*   **Complex Numbers and Geometry:** Rectangular, polar, and exponential forms; Argand diagram; De Moivre's Theorem; $n$-th roots of complex numbers; regions, curves, and topology in $\mathbb{C}$
*   **Analytic Functions:** Complex functions $w = f(z) = u(x,y) + iv(x,y)$, limits, continuity, complex differentiability, Cauchy-Riemann equations (Cartesian and polar), analytic/holomorphic functions, entire functions, harmonic functions and harmonic conjugates
*   **Elementary Complex Functions:** Exponential ($e^z$), trigonometric, hyperbolic, complex logarithm ($\operatorname{Ln} z$, principal branch, branch points and branch cuts), complex powers ($z^c$), inverse trig/hyperbolic functions
*   **Conformal Mapping:** Geometric interpretation of analytic functions, linear fractional (Möbius / bilinear) transformations, cross-ratio, standard mappings ($w = z^2$, $w = 1/z$, Joukowski transformation), applications to 2D potential flow and electrostatics
*   **Complex Integration:**
    *   Contour integrals, ML-inequality (estimation lemma)
    *   Cauchy's Integral Theorem (Cauchy-Goursat), deformation of contours, multiply connected domains
    *   Cauchy's Integral Formula and Cauchy's Integral Formula for Derivatives
    *   Cauchy's Inequality, Liouville's Theorem, Morera's Theorem, Fundamental Theorem of Algebra, Maximum Modulus Principle
*   **Complex Series and Singularities:**
    *   Sequences and series of complex numbers, power series, circle of convergence
    *   Taylor series and Laurent series (annular regions of convergence)
    *   Zeros of analytic functions, classification of isolated singularities (removable singularities, poles of order $m$, essential singularities)
*   **Residue Calculus:**
    *   Calculating residues at simple poles, higher-order poles, and via Laurent series
    *   Cauchy's Residue Theorem
    *   Evaluation of real integrals: definite trigonometric integrals ($\int_0^{2\pi} F(\cos\theta, \sin\theta)\,d\theta$), improper rational integrals ($\int_{-\infty}^{\infty} f(x)\,dx$), Fourier integrals (Jordan's Lemma), indented contours (poles on the real axis), branch-cut integrals
    *   Argument Principle, Rouché's Theorem, Nyquist stability criterion connection

### 8.6 Discrete Transforms (Z-Transforms)
*   **Fundamentals:** Discrete-time signals/sequences, unilateral and bilateral Z-transform, Region of Convergence (ROC), transforms of standard discrete signals (unit impulse, unit step, ramp, exponential, sinusoids)
*   **Properties:** Linearity, right-shifting (delay) and left-shifting (advance), scaling in the $z$-domain, time reversal, differentiation in the $z$-domain, Initial Value Theorem, Final Value Theorem, Discrete Convolution Theorem
*   **Inverse Z-Transform:** Inspection, partial fraction expansion, power series (long division), contour integration (residue method)
*   **Applications:** Solving linear constant-coefficient difference equations, discrete-time transfer functions $H(z)$, stability analysis (poles inside the unit circle)

### 8.7 Numerical Methods for Engineers
*   **Error Analysis:** Floating-point arithmetic, round-off error, truncation error, absolute/relative error, condition numbers, stability
*   **Root-Finding (Nonlinear Equations):** Bisection, False Position (Regula Falsi), Fixed-Point Iteration, Newton-Raphson (single and multivariable systems), Secant Method, order of convergence
*   **Numerical Linear Algebra:** Direct methods (Gaussian elimination with partial/scaled pivoting, LU/Cholesky, Thomas algorithm for tridiagonal systems), iterative methods (Jacobi, Gauss-Seidel, Successive Over-Relaxation / SOR), numerical eigenvalues (Power Method, Inverse Power Method, QR algorithm)
*   **Interpolation and Curve Fitting:** Newton's divided-difference interpolating polynomials, Lagrange polynomials, cubic spline interpolation, linear and nonlinear least-squares regression
*   **Numerical Differentiation and Integration:** Forward, backward, and central finite difference formulas; Richardson extrapolation; Romberg integration; Gaussian quadrature
*   **Numerical PDEs:** Finite difference approximations for elliptic (Liebmann's method), parabolic (Explicit, Implicit/Backward Euler, Crank-Nicolson), and hyperbolic PDEs; Courant-Friedrichs-Lewy (CFL) stability condition