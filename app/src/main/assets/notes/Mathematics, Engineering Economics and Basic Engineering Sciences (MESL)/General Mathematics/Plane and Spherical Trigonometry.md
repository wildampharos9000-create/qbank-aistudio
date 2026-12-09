---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: General Mathematics
semester: 1st Year - 1st Semester
topic: "Trigonometry"
subtopic: ["Angles & measure", "Functions & identities", "Triangle solution & spherical trigonometry"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 2: Plane & Spherical Trigonometry (PDF pp. 34-45; book pp. 46-67)"
tags:
  - Trigonometry
  - Angles-and-measure
  - Functions-and-identities
  - Triangle-solution-and-spherical-trigonometry
needs:
  - "[[Algebra and Equations]]"
---

# Plane and spherical trigonometry

> [!abstract] Overview
> - **Section 1 (Angle measure, functions, and identities):** degree, radian, grad, and mil conversions; arc length and nautical miles; angle pairs; right-triangle ratios and unit-circle quadrant signs; fundamental, compound-angle, multiple-angle, power-reduction, and sum-to-product identities; inverse trigonometric functions and logarithm identities.
> - **Section 2 (Plane oblique triangles and surveying):** Law of Sines and the ambiguous SSA case; Law of Cosines, Law of Tangents, and Mollweide's equations; elevation, depression, and two-station height problems.
> - **Section 3 (Spherical trigonometry and terrestrial navigation):** great circles, quadrantal and trirectangular triangles, spherical excess and defect; right spherical triangles via Napier's rules and species checks; oblique spherical triangles; latitude, longitude, colatitude, great-circle distance, and Earth-rotation time differences.
> - **Worked examples and review tools:** 11 worked examples, 7 folded self-checks, the 3-minute solving guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index).

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 2 *Plane & Spherical Trigonometry* (book pp. 46–67, PDF pp. 34–45; cited as Capote & Mandawe p. NN using printed book page numbers). Supplementary board-calculation conventions for unit conversions, ambiguous SSA triangles, two-station surveying, and terrestrial navigation are layered into the matching sections.

**How to read this pack.** Section 1 builds the unit-circle, identity, and logarithm machinery needed to manipulate angles and equations. Section 2 applies plane triangle laws to force polygons and ground surveying. Section 3 extends those laws onto the surface of a sphere for spherical triangles and Earth navigation. Use the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Algebraic manipulation, linear and quadratic equations ([[Algebra & equations]]), basic triangle properties ([[Plane & solid geometry (mensuration)]]), and the topic index in [[Trigonometry]].

---

## 1. Angle measure, trigonometric functions, and identities

### 1.1 Angular units, arc length, and angle classifications

An angle measures rotation about a vertex from an initial side to a terminal side. Counterclockwise rotation is positive; clockwise rotation is negative. Four angular systems appear in engineering mathematics and board examinations *(Capote & Mandawe p. 58)*:

> [!info] Angular units (degree, radian, grad, mil)
> One complete revolution ($1\ \text{rev}$) equals $360^\circ$ (sexagesimal degrees), $2\pi\ \text{rad}$ (radians), $400\ \text{grad}$ (gradians or gons), or $6400\ \text{mils}$ (artillery mils).
>
> - **Degree ($^\circ$):** $1/360$ of a revolution; subdivided into $1^\circ = 60'$ (arcminutes) and $1' = 60''$ (arcseconds).
> - **Radian ($\text{rad}$):** the central angle that subtends an arc equal in length to the circle's radius ($s = r$ when $\theta = 1\ \text{rad}$).
> - **Grad ($\text{grad}$):** $1/400$ of a revolution ($100\ \text{grad} = 90^\circ$).
> - **Mil ($\text{mil}$):** $1/6400$ of a revolution ($1600\ \text{mils} = 90^\circ$), used in surveying and artillery.[^mil-def]
>
> Formula: $\dfrac{\theta_{\text{deg}}}{360^\circ} = \dfrac{\theta_{\text{rad}}}{2\pi} = \dfrac{\theta_{\text{grad}}}{400} = \dfrac{\theta_{\text{mil}}}{6400}$
>
> Units: degrees ($^\circ$), radians ($\text{rad}$, dimensionless ratio), gradians ($\text{grad}$), mils ($\text{mil}$).

Because the radian is defined by the arc-to-radius ratio, circular arc length $s$ and sector area $A_{\text{sec}}$ take clean forms only when $\theta$ is in **radians**:

$$s = r\theta, \qquad A_{\text{sec}} = \frac{1}{2}r^2\theta$$

> [!tip] Quick fact
> - $1\ \text{rev} = 360^\circ = 2\pi\ \text{rad} = 400\ \text{grad} = 6400\ \text{mils}$; $\;1\ \text{rad} \approx 57.2958^\circ \approx 1018.59\ \text{mils}$ *(Capote & Mandawe p. 58 prints $1018.60\ \text{mils}$)*; $\;1^\circ \approx 17.778\ \text{mils}$; $\;1\ \text{mil} = 3.375'$.
> - A **nautical mile** is the arc length along a great circle of Earth subtended by $1'$ ($1/60^\circ$) of central angle: with $R \approx 3960\ \text{mi}$, $1\ \text{nmi} \approx 1.15\ \text{statute miles}$ ($1852\ \text{m}$ international standard).

Board problems also test two groups of angle names: classifications by size and named pairs that sum to a fixed benchmark.

> [!info] Angle classifications (reflex and oblique)
> - **Acute angle:** $0^\circ < \theta < 90^\circ$.
> - **Right angle:** $\theta = 90^\circ$ ($\pi/2\ \text{rad}$).
> - **Obtuse angle:** $90^\circ < \theta < 180^\circ$.
> - **Straight angle:** $\theta = 180^\circ$ ($\pi\ \text{rad}$).
> - **Reflex angle:** $180^\circ < \theta < 360^\circ$ ($\pi < \theta < 2\pi\ \text{rad}$).
> - **Oblique angle:** any angle that is not a multiple of $90^\circ$ (neither right nor straight), so acute, obtuse, and reflex angles are oblique.[^oblique-term]

> [!info] Complementary, supplementary, and explementary angles
> - **Complementary angles:** two angles whose sum is $90^\circ$ ($\pi/2\ \text{rad}$); the complement of $\theta$ is $90^\circ - \theta$.
> - **Supplementary angles:** two angles whose sum is $180^\circ$ ($\pi\ \text{rad}$); the supplement of $\theta$ is $180^\circ - \theta$.
> - **Explementary (conjugate) angles:** two angles whose sum is $360^\circ$ ($2\pi\ \text{rad}$); the explement of $\theta$ is $360^\circ - \theta$.

> [!example] Worked Example 1. Angle ratios and conversions to radians and mils *(Capote & Mandawe pp. 58–59)*
> The interior angles of a triangle are in the ratio $3:5:7$. Express each angle in radians and in mils.
>
> **Basis.** Interior angles of a plane triangle sum to $180^\circ$; $180^\circ = \pi\ \text{rad}$; $360^\circ = 6400\ \text{mils}$ ($1^\circ = 160/9\ \text{mils} \approx 17.778\ \text{mils}$).
>
> **Step 1. Solve for the scale factor $x$**
>
> $3x + 5x + 7x = 180^\circ \implies 15x = 180^\circ \implies x = 12^\circ$
>
> **Step 2. First angle ($3x = 36^\circ$)**
>
> $\theta_1 = 36^\circ \left(\dfrac{\pi\ \text{rad}}{180^\circ}\right) = \dfrac{\pi}{5}\ \text{rad} \approx 0.6283\ \text{rad}$
>
> $\theta_1 = 36^\circ \left(\dfrac{6400\ \text{mils}}{360^\circ}\right) = 640\ \text{mils}$
>
> **Step 3. Second angle ($5x = 60^\circ$)**
>
> $\theta_2 = 60^\circ \left(\dfrac{\pi\ \text{rad}}{180^\circ}\right) = \dfrac{\pi}{3}\ \text{rad} \approx 1.0472\ \text{rad}$
>
> $\theta_2 = 60^\circ \left(\dfrac{6400\ \text{mils}}{360^\circ}\right) = 1066.67\ \text{mils}$ *(rounded conversion factor $17.778$ gives $1066.68\ \text{mils}$)*
>
> **Step 4. Third angle ($7x = 84^\circ$)**
>
> $\theta_3 = 84^\circ \left(\dfrac{\pi\ \text{rad}}{180^\circ}\right) = \dfrac{7\pi}{15}\ \text{rad} \approx 1.4661\ \text{rad}$
>
> $\theta_3 = 84^\circ \left(\dfrac{6400\ \text{mils}}{360^\circ}\right) = 1493.33\ \text{mils}$ *(using $17.778$ gives $1493.35\ \text{mils}$)*
>
> > [!success] Answer
> > Radians: $\dfrac{\pi}{5},\;\dfrac{\pi}{3},\;\dfrac{7\pi}{15}\ \text{rad}$; mils: $640,\;1066.67,\;1493.33\ \text{mils}$ (sum $= 3200\ \text{mils} = 180^\circ$).

> [!example] Worked Example 2. Supplement–complement algebra and nautical-mile arc
> **(a)** Find the angle whose supplement is five times its complement. **(b)** Taking the radius of Earth as $R = 3960\ \text{mi}$, compute the arc length subtended by a central angle of $1'$ ($1/60^\circ$).
>
> **Basis.** Supplement $= 180^\circ - \theta$; complement $= 90^\circ - \theta$; arc length $s = R\theta_{\text{rad}}$.
>
> **Part (a). Angle relation**
>
> $180^\circ - \theta = 5(90^\circ - \theta) = 450^\circ - 5\theta$
>
> $4\theta = 450^\circ - 180^\circ = 270^\circ \implies \theta = 67.5^\circ$
>
> **Part (b). Arc length for $\theta = 1'$**
>
> $\theta_{\text{rad}} = \left(\dfrac{1}{60}^\circ\right)\left(\dfrac{\pi\ \text{rad}}{180^\circ}\right) = 2.90888 \times 10^{-4}\ \text{rad}$
>
> $s = R\theta_{\text{rad}} = (3960\ \text{mi})(2.90888 \times 10^{-4}\ \text{rad}) = 1.1519\ \text{mi}$
>
> > [!success] Answer
> > **(a)** $\theta = 67.5^\circ$ (complement $22.5^\circ$, supplement $112.5^\circ = 5 \times 22.5^\circ$); **(b)** $s = 1.15\ \text{statute miles}$ ($1\ \text{nautical mile}$).

---

### 1.2 Right-triangle ratios, unit circle, and quadrant signs

For an acute angle $\theta$ in a right triangle with opposite leg $a$, adjacent leg $b$, and hypotenuse $c$ *(Capote & Mandawe pp. 46–47)*:

$$\sin\theta = \frac{a}{c}, \qquad \cos\theta = \frac{b}{c}, \qquad \tan\theta = \frac{a}{b}$$

$$\csc\theta = \frac{c}{a} = \frac{1}{\sin\theta}, \qquad \sec\theta = \frac{c}{b} = \frac{1}{\cos\theta}, \qquad \cot\theta = \frac{b}{a} = \frac{1}{\tan\theta} = \frac{\cos\theta}{\sin\theta}$$

By the **Pythagorean theorem**, $c^2 = a^2 + b^2$. Because the second acute angle of a right triangle is $90^\circ - \theta$ (its complement), the opposite side for $\theta$ is the adjacent side for $90^\circ - \theta$. That geometry gives the **cofunction relations** *(Capote & Mandawe pp. 46–47)*:

$$\sin(90^\circ - \theta) = \cos\theta, \qquad \cos(90^\circ - \theta) = \sin\theta, \qquad \tan(90^\circ - \theta) = \cot\theta$$

$$\cot(90^\circ - \theta) = \tan\theta, \qquad \sec(90^\circ - \theta) = \csc\theta, \qquad \csc(90^\circ - \theta) = \sec\theta$$

To extend these ratios to any angle $\theta$ (obtuse, reflex, or negative), place the vertex at the origin and draw the **unit circle** $x^2 + y^2 = 1$ ($r = 1$). The terminal side intersects the circle at $P(x, y) = (\cos\theta, \sin\theta)$, so the signs of all six functions follow the signs of $x$ and $y$ in each quadrant:

![[3-01-unit-circle-quadrant-signs.png|480]]
*Unit circle ($r = 1$) showing coordinate signs and positive trigonometric functions by quadrant (ASTC), paired with the standard right-triangle reference and cofunction angles. Based on Capote & Mandawe pp. 46–47.*

| Quadrant | Angle range | $(x, y)$ signs | Positive functions | Memory rule |
|---|---|---|---|---|
| Q I | $0^\circ < \theta < 90^\circ$ | $(+, +)$ | All six | **A**ll |
| Q II | $90^\circ < \theta < 180^\circ$ | $(-, +)$ | $\sin\theta,\;\csc\theta$ | **S**tudents |
| Q III | $180^\circ < \theta < 270^\circ$ | $(-, -)$ | $\tan\theta,\;\cot\theta$ | **T**ake |
| Q IV | $270^\circ < \theta < 360^\circ$ | $(+, -)$ | $\cos\theta,\;\sec\theta$ | **C**alculus |

Reflecting an angle across the $x$-axis replaces $(x, y)$ with $(x, -y)$, which gives the **negative-angle (even/odd) identities** *(Capote & Mandawe p. 49)*: $\cos(-\theta) = \cos\theta$ and $\sec(-\theta) = \sec\theta$ are even; $\sin(-\theta) = -\sin\theta$, $\csc(-\theta) = -\csc\theta$, $\tan(-\theta) = -\tan\theta$, and $\cot(-\theta) = -\cot\theta$ are odd.

**Special right triangles** give exact ratios without a calculator *(Capote & Mandawe p. 47)*:

| Triangle | Legs | Hypotenuse | Exact ratios |
|---|---|---|---|
| $45^\circ\text{-}45^\circ\text{-}90^\circ$ | $1,\;1$ | $\sqrt{2}$ | $\sin 45^\circ = \cos 45^\circ = \frac{\sqrt{2}}{2}$, $\;\tan 45^\circ = 1$ |
| $30^\circ\text{-}60^\circ\text{-}90^\circ$ | $1,\;\sqrt{3}$ | $2$ | $\sin 30^\circ = \cos 60^\circ = \frac{1}{2}$, $\;\cos 30^\circ = \sin 60^\circ = \frac{\sqrt{3}}{2}$, $\;\tan 30^\circ = \frac{\sqrt{3}}{3}$ |
| $3\text{-}4\text{-}5$ | $3,\;4$ | $5$ | $\sin\theta = \frac{3}{5}$ ($\theta \approx 36.87^\circ$), $\;\cos\theta = \frac{4}{5}$ ($\approx 53.13^\circ$ complement) |

---

### 1.3 Trigonometric identities and equations

Dividing $x^2 + y^2 = 1$ ($r = 1$) by $1$, $\cos^2\theta$, and $\sin^2\theta$ produces the three **Pythagorean identities** *(Capote & Mandawe p. 49)*:

$$\sin^2\theta + \cos^2\theta = 1, \qquad 1 + \tan^2\theta = \sec^2\theta, \qquad 1 + \cot^2\theta = \csc^2\theta$$

> [!tip] Quick fact
> When a board problem gives $\sin\theta$ (or $\csc\theta$) and asks for $\tan 2\theta$ or $\cos\theta$, you must know or assume the **quadrant** of $\theta$ because $\cos\theta = \pm\sqrt{1 - \sin^2\theta}$ carries a sign choice.

**Addition and subtraction formulas** *(Capote & Mandawe pp. 49–50)*:

$$\sin(\alpha \pm \beta) = \sin\alpha\cos\beta \pm \cos\alpha\sin\beta$$

$$\cos(\alpha \pm \beta) = \cos\alpha\cos\beta \mp \sin\alpha\sin\beta$$

$$\tan(\alpha \pm \beta) = \frac{\tan\alpha \pm \tan\beta}{1 \mp \tan\alpha\tan\beta}, \qquad \cot(\alpha \pm \beta) = \frac{\cot\alpha\cot\beta \mp 1}{\cot\beta \pm \cot\alpha}$$

Setting $\beta = \alpha = \theta$ yields the **double-angle formulas**, and substituting $\theta \to \theta/2$ yields the **half-angle formulas** *(Capote & Mandawe pp. 50–51)*:

$$\sin 2\theta = 2\sin\theta\cos\theta, \qquad \cos 2\theta = \cos^2\theta - \sin^2\theta = 2\cos^2\theta - 1 = 1 - 2\sin^2\theta$$

$$\tan 2\theta = \frac{2\tan\theta}{1 - \tan^2\theta}, \qquad \cot 2\theta = \frac{1 - \tan^2\theta}{2\tan\theta}$$

$$\sin\frac{\theta}{2} = \pm\sqrt{\frac{1 - \cos\theta}{2}}, \qquad \cos\frac{\theta}{2} = \pm\sqrt{\frac{1 + \cos\theta}{2}}$$

$$\tan\frac{\theta}{2} = \pm\sqrt{\frac{1 - \cos\theta}{1 + \cos\theta}} = \frac{\sin\theta}{1 + \cos\theta} = \frac{1 - \cos\theta}{\sin\theta} = \csc\theta - \cot\theta$$

The sign on the half-angle radicals depends on the quadrant of $\theta/2$, while the rational forms $\frac{\sin\theta}{1+\cos\theta}$ and $\frac{1-\cos\theta}{\sin\theta}$ give the correct sign automatically whenever their denominators are nonzero.

**Multiple-angle and power-reduction formulas** *(Capote & Mandawe pp. 51–53)*:

$$\sin 3\theta = 3\sin\theta - 4\sin^3\theta, \qquad \cos 3\theta = 4\cos^3\theta - 3\cos\theta, \qquad \tan 3\theta = \frac{3\tan\theta - \tan^3\theta}{1 - 3\tan^2\theta}$$

$$\cos 4\theta = 8\cos^4\theta - 8\cos^2\theta + 1, \qquad \tan 4\theta = \frac{4\tan\theta - 4\tan^3\theta}{1 - 6\tan^2\theta + \tan^4\theta}$$[^tan4-typo]

$$\sin^2\theta = \frac{1 - \cos 2\theta}{2}, \qquad \cos^2\theta = \frac{1 + \cos 2\theta}{2}, \qquad \tan^2\theta = \frac{1 - \cos 2\theta}{1 + \cos 2\theta}$$

Higher-order formulas ($5\theta$ expansions and powers up to $\sin^5\theta, \cos^5\theta, \tan^5\theta$) are listed in Appendix A.

**Sum-to-product and product-to-sum formulas** *(Capote & Mandawe pp. 53–54)*:

$$\sin\alpha + \sin\beta = 2\sin\left(\frac{\alpha+\beta}{2}\right)\cos\left(\frac{\alpha-\beta}{2}\right), \qquad \sin\alpha - \sin\beta = 2\cos\left(\frac{\alpha+\beta}{2}\right)\sin\left(\frac{\alpha-\beta}{2}\right)$$

$$\cos\alpha + \cos\beta = 2\cos\left(\frac{\alpha+\beta}{2}\right)\cos\left(\frac{\alpha-\beta}{2}\right), \qquad \cos\alpha - \cos\beta = -2\sin\left(\frac{\alpha+\beta}{2}\right)\sin\left(\frac{\alpha-\beta}{2}\right)$$

$$\tan\alpha \pm \tan\beta = \frac{\sin(\alpha \pm \beta)}{\cos\alpha\cos\beta}$$

$$\sin\alpha\sin\beta = \frac{1}{2}\left[\cos(\alpha-\beta) - \cos(\alpha+\beta)\right], \qquad \cos\alpha\cos\beta = \frac{1}{2}\left[\cos(\alpha-\beta) + \cos(\alpha+\beta)\right]$$

$$\sin\alpha\cos\beta = \frac{1}{2}\left[\sin(\alpha+\beta) + \sin(\alpha-\beta)\right]$$

> [!example] Worked Example 3. Quadrant-constrained ratio and solving a trigonometric equation
> **(a)** For an angle $\theta$ in Q IV with $\csc\theta = -8/5$, compute $\tan 2\theta$. **(b)** Solve $2\sin\theta - \cos\theta = 1$ for $0^\circ \le \theta < 360^\circ$.
>
> **Basis.** $\sin\theta = 1/\csc\theta$; in Q IV, $\sin\theta < 0$ and $\cos\theta > 0$. Squaring an equation can introduce extraneous roots, so every candidate must be substituted back into the original equation.
>
> **Part (a). Double-angle tangent from $\csc\theta = -8/5$**
>
> $\sin\theta = -\dfrac{5}{8}, \qquad \cos\theta = +\sqrt{1 - \left(-\dfrac{5}{8}\right)^2} = \dfrac{\sqrt{39}}{8}$
>
> $\tan\theta = \dfrac{\sin\theta}{\cos\theta} = -\dfrac{5}{\sqrt{39}} \approx -0.80064$
>
> $\tan 2\theta = \dfrac{2\tan\theta}{1 - \tan^2\theta} = \dfrac{2(-5/\sqrt{39})}{1 - 25/39} = \dfrac{-10/\sqrt{39}}{14/39} = -\dfrac{5\sqrt{39}}{7} \approx -4.4607$
>
> **Part (b). Solve $2\sin\theta - \cos\theta = 1$**
>
> Isolate $\cos\theta$ and square: $\cos\theta = 2\sin\theta - 1 \implies \cos^2\theta = 4\sin^2\theta - 4\sin\theta + 1$
>
> Substitute $\cos^2\theta = 1 - \sin^2\theta$: $1 - \sin^2\theta = 4\sin^2\theta - 4\sin\theta + 1$
>
> $5\sin^2\theta - 4\sin\theta = 0 \implies \sin\theta\,(5\sin\theta - 4) = 0$
>
> Candidate 1 ($\sin\theta = 0$): $\theta = 0^\circ$ gives $2(0) - 1 = -1 \neq 1$ (reject); $\theta = 180^\circ$ gives $2(0) - (-1) = 1$ (valid).
>
> Candidate 2 ($\sin\theta = 4/5 = 0.8$): $\cos\theta = 2(0.8) - 1 = +0.6 > 0$, so $\theta$ lies in Q I: $\theta = \arcsin(0.8) = 53.13^\circ$ ($\approx 53^\circ 08'$); Q II ($126.87^\circ$) gives $\cos\theta = -0.6 \neq +0.6$ (reject).
>
> > [!success] Answer
> > **(a)** $\tan 2\theta = -4.46$ (Note: if $\theta$ were in Q III, $\tan 2\theta = +4.46$); **(b)** $\theta = 53.13^\circ\;\text{and}\;180^\circ$.

---

### 1.4 Inverse trigonometric functions and logarithmic review

If $x = \sin y$, then $y = \sin^{-1} x$ (or $\arcsin x$) is the inverse sine. Because trigonometric functions are periodic, **principal value** branches restrict the range to make each inverse single-valued *(Capote & Mandawe pp. 54–55)*:

| Function | Domain | Principal value range | Negative-argument identity |
|---|---|---|---|
| $\sin^{-1} x$ | $[-1, 1]$ | $[-\pi/2,\;\pi/2]$ | $\sin^{-1}(-x) = -\sin^{-1} x$ |
| $\cos^{-1} x$ | $[-1, 1]$ | $[0,\;\pi]$ | $\cos^{-1}(-x) = \pi - \cos^{-1} x$ |
| $\tan^{-1} x$ | $(-\infty, \infty)$ | $(-\pi/2,\;\pi/2)$ | $\tan^{-1}(-x) = -\tan^{-1} x$ |
| $\cot^{-1} x$ | $(-\infty, \infty)$ | $(0,\;\pi)$ | $\cot^{-1}(-x) = \pi - \cot^{-1} x$ |
| $\sec^{-1} x$ | $\lvert x\rvert \ge 1$ | $[0,\;\pi]\setminus\{\pi/2\}$ | $\sec^{-1}(-x) = \pi - \sec^{-1} x$ |
| $\csc^{-1} x$ | $\lvert x\rvert \ge 1$ | $[-\pi/2,\;\pi/2]\setminus\{0\}$ | $\csc^{-1}(-x) = -\csc^{-1} x$ |

> [!tip] Quick fact
> Principal-value cofunction identities *(Capote & Mandawe p. 55)*: $\sin^{-1} x + \cos^{-1} x = \dfrac{\pi}{2}$, $\;\tan^{-1} x + \cot^{-1} x = \dfrac{\pi}{2}$, $\;\sec^{-1} x + \csc^{-1} x = \dfrac{\pi}{2}$. For $x > 0$, $\cot^{-1} x = \tan^{-1}(1/x)$, $\sec^{-1} x = \cos^{-1}(1/x)$, and $\csc^{-1} x = \sin^{-1}(1/x)$.

> [!example] Worked Example 4. Proving an inverse trigonometric identity *(Capote & Mandawe pp. 55–56)*
> Prove that $\arctan\dfrac{1}{3} + \arctan\dfrac{1}{5} = \arctan\dfrac{4}{7}$.
>
> **Basis.** Principal values of $\arctan(1/3)$ and $\arctan(1/5)$ both lie in $(0, \pi/4)$, so their sum lies in $(0, \pi/2)$ and matches the principal value of $\arctan$ directly.
>
> **Step 1. Assign acute angles**
>
> Let $A = \arctan\dfrac{1}{3}$ and $B = \arctan\dfrac{1}{5}$, so $\tan A = \dfrac{1}{3}$ and $\tan B = \dfrac{1}{5}$.
>
> **Step 2. Apply the tangent addition formula**
>
> $\tan(A + B) = \dfrac{\tan A + \tan B}{1 - \tan A\tan B} = \dfrac{\frac{1}{3} + \frac{1}{5}}{1 - \left(\frac{1}{3}\right)\left(\frac{1}{5}\right)} = \dfrac{\frac{8}{15}}{\frac{14}{15}} = \dfrac{4}{7}$
>
> **Step 3. Invert back within $(0, \pi/2)$**
>
> $A + B = \arctan\dfrac{4}{7}$
>
> > [!success] Answer
> > Proven: $\arctan\dfrac{1}{3} + \arctan\dfrac{1}{5} = \arctan\dfrac{4}{7}$.

**Logarithmic functions** appear alongside trigonometry in older engineering compendia because logarithmic-trigonometric tables were used before electronic calculators *(Capote & Mandawe pp. 56–58)*. By definition, $y = \log_a x$ if and only if $x = a^y$ (for $a > 0, a \neq 1, x > 0$; negative numbers have no real logarithms). Common (Briggsian) logarithms use base $10$ ($\log x$); natural (Napierian) logarithms use base $e \approx 2.71828$ ($\ln x$).

$$\log_a(xy) = \log_a x + \log_a y, \qquad \log_a\left(\frac{x}{y}\right) = \log_a x - \log_a y, \qquad \log_a(x^n) = n\log_a x$$

$$\log_a a = 1, \qquad \log_a 1 = 0, \qquad \log_b x = \frac{\log_a x}{\log_a b} = \frac{\ln x}{\ln b}$$

The modulus connecting natural and common logarithms is $M = \log_{10} e \approx 0.43429$:

$$\log x = M\ln x = (\log_{10} e)\ln x, \qquad \ln x = (\ln 10)\log x \approx 2.30259\log x$$[^log-m]

> [!example] Worked Example 5. Expressing a logarithm in terms of variables *(Capote & Mandawe pp. 57–58)*
> Given $\log 2 = x$ and $\log 3 = y$, express $\log 1.2$ in terms of $x$ and $y$.
>
> **Basis.** Common logarithm product, quotient, and power rules; $\log 10 = 1$.
>
> **Step 1. Rewrite $1.2$ as a fraction of $2$, $3$, and $10$**
>
> $\log 1.2 = \log\left(\dfrac{12}{10}\right) = \log 12 - \log 10 = \log(2^2 \cdot 3) - 1$
>
> **Step 2. Expand using logarithm laws**
>
> $\log 1.2 = 2\log 2 + \log 3 - 1 = 2x + y - 1$
>
> > [!success] Answer
> > $\log 1.2 = 2x + y - 1$.

---

## 2. Plane oblique triangles and surveying applications

### 2.1 Triangle Inequality and the Law of Sines (Ambiguous SSA Case)

An **oblique triangle** contains no right angle. Its three interior angles sum to $180^\circ$ ($\alpha + \beta + \theta = 180^\circ$, or $A + B + C = 180^\circ$), and every triple of side lengths must satisfy the **triangle inequality**: any side is strictly greater than the difference of the other two sides and strictly less than their sum ($|b - c| < a < b + c$).

> [!tip] Quick fact
> If two sides of a triangle are $3\ \text{m}$ and $5\ \text{m}$, the third side $c$ must satisfy $5 - 3 < c < 5 + 3$, i.e., $2\ \text{m} < c < 8\ \text{m}$.

In any plane triangle with sides $a, b, c$ opposite angles $A, B, C$ *(Capote & Mandawe p. 48)*:

$$\frac{a}{\sin A} = \frac{b}{\sin B} = \frac{c}{\sin C} = 2R$$

where $R$ is the radius of the circumscribed circle. The Law of Sines solves **ASA**, **AAS**, and **SSA** triangles.

When given two sides and a non-included angle (**SSA**: $a, b, A$), the triangle is **ambiguous** because swinging side $a$ from vertex $C$ can miss, touch, or cross the opposite baseline twice. Compute the perpendicular altitude $h = b\sin A$ from $C$ to the baseline:

![[3-02-ambiguous-ssa-triangle.png|480]]
*Ambiguous SSA geometry ($A < 90^\circ$ and $h = b\sin A < a < b$): swinging side $a = 150\ \text{m}$ from vertex $C$ intersects the horizontal baseline at $B_2$ (obtuse angle, shorter base $c_2$) and $B_1$ (acute angle, longer base $c_1$).*

| Angle $A$ | Side condition | Number of triangles | Resulting angles for $B$ |
|---|---|---|---|
| $A < 90^\circ$ | $a < h = b\sin A$ ($\sin B > 1$) | $0$ | No solution |
| $A < 90^\circ$ | $a = h = b\sin A$ ($\sin B = 1$) | $1$ (right) | $B = 90^\circ$ |
| $A < 90^\circ$ | $h < a < b$ ($\sin B < 1$) | **$2$** | $B_1 = \arcsin\left(\frac{b\sin A}{a}\right)$ and $B_2 = 180^\circ - B_1$ |
| $A < 90^\circ$ | $a \ge b$ | $1$ | $B_1 = \arcsin\left(\frac{b\sin A}{a}\right)$ only ($B_2 + A \ge 180^\circ$) |
| $A \ge 90^\circ$ | $a \le b$ | $0$ | No solution ($a$ cannot be longest side) |
| $A \ge 90^\circ$ | $a > b$ | $1$ | $B_1 = \arcsin\left(\frac{b\sin A}{a}\right)$ only |

> [!example] Worked Example 6. Ambiguous SSA triangle
> Two sides of a triangle are $300\ \text{m}$ and $150\ \text{m}$. The angle opposite the $150\ \text{m}$ side is $26^\circ$. Find all possible lengths of the third side.
>
> **Basis.** Assign $a = 150\ \text{m}$, $b = 300\ \text{m}$, $A = 26^\circ$; apply the SSA test with $h = b\sin A$ and the Law of Sines.
>
> **Step 1. Check the altitude $h$**
>
> $h = b\sin A = (300\ \text{m})\sin 26^\circ = 131.51\ \text{m}$
>
> Since $A = 26^\circ < 90^\circ$ and $h = 131.51\ \text{m} < a = 150\ \text{m} < b = 300\ \text{m}$, **two** valid triangles exist.
>
> **Step 2. Solve for the two possible angles at $B$**
>
> $\sin B = \dfrac{b\sin A}{a} = \dfrac{300\sin 26^\circ}{150} = 0.87674$
>
> $B_1 = \arcsin(0.87674) = 61.25^\circ, \qquad B_2 = 180^\circ - 61.25^\circ = 118.75^\circ$
>
> **Step 3. Find the third angle $C$ and third side $c$ for each case**
>
> Case 1 (acute $B_1$): $C_1 = 180^\circ - 26^\circ - 61.25^\circ = 92.75^\circ$
>
> $c_1 = \dfrac{a\sin C_1}{\sin A} = \dfrac{(150\ \text{m})\sin 92.75^\circ}{\sin 26^\circ} = 341.78\ \text{m}$
>
> Case 2 (obtuse $B_2$): $C_2 = 180^\circ - 26^\circ - 118.75^\circ = 35.25^\circ$
>
> $c_2 = \dfrac{a\sin C_2}{\sin A} = \dfrac{(150\ \text{m})\sin 35.25^\circ}{\sin 26^\circ} = 197.49\ \text{m}$
>
> > [!success] Answer
> > Two third-side solutions exist: $c_1 = 341.78\ \text{m}$ (with $B_1 = 61.25^\circ$) and $c_2 = 197.49\ \text{m}$ (with $B_2 = 118.75^\circ$).

---

### 2.2 Law of Cosines, Law of Tangents, and Mollweide's equations

When given three sides (**SSS**) or two sides and their included angle (**SAS**), the **Law of Cosines** solves the triangle without ambiguity *(Capote & Mandawe p. 48)*:

$$a^2 = b^2 + c^2 - 2bc\cos A, \qquad b^2 = a^2 + c^2 - 2ac\cos B, \qquad c^2 = a^2 + b^2 - 2ab\cos C$$

Solving for the angle in an SSS problem gives $\cos A = \dfrac{b^2 + c^2 - a^2}{2bc}$. Because $\cos\theta$ is unique on $(0^\circ, 180^\circ)$, a negative cosine immediately flags an **obtuse angle** (whereas $\arcsin$ would miss it). Always solve for the angle opposite the **largest side** first when using the Law of Cosines, then use the Law of Sines for the remaining acute angles.

The **Law of Tangents** *(Capote & Mandawe p. 48)* and **Mollweide's equations** *(Capote & Mandawe p. 49)* relate all sides and angles symmetrically:

$$\frac{a - b}{a + b} = \frac{\tan\left(\frac{A - B}{2}\right)}{\tan\left(\frac{A + B}{2}\right)}$$

$$\frac{a - b}{c} = \frac{\sin\left(\frac{A - B}{2}\right)}{\cos\left(\frac{C}{2}\right)}, \qquad \frac{a + b}{c} = \frac{\cos\left(\frac{A - B}{2}\right)}{\sin\left(\frac{C}{2}\right)}$$[^mollweide-typo]

Because both Mollweide equations contain all six parts of the triangle ($a, b, c, A, B, C$), substituting your final computed answers into either equation checks the entire solution at once.

> [!example] Worked Example 7. SAS oblique triangle and Mollweide verification
> An oblique triangle has sides $a = 6\ \text{cm}$, $b = 9\ \text{cm}$, and included angle $C = 32^\circ$. Find side $c$ and angles $A$ and $B$, then verify with Mollweide's equation.
>
> **Basis.** SAS given: apply the Law of Cosines for $c$, then find the largest remaining angle $B$ via the Law of Cosines (to prevent quadrant ambiguity), then $A = 180^\circ - B - C$.
>
> **Step 1. Compute side $c$**
>
> $c = \sqrt{a^2 + b^2 - 2ab\cos C} = \sqrt{6^2 + 9^2 - 2(6)(9)\cos 32^\circ} = \sqrt{117 - 91.5892} = 5.0409\ \text{cm}$
>
> **Step 2. Compute angle $A$ and angle $B$**
>
> $\cos A = \dfrac{b^2 + c^2 - a^2}{2bc} = \dfrac{9^2 + 5.0409^2 - 6^2}{2(9)(5.0409)} = \dfrac{70.4108}{90.7365} = 0.77599 \implies A = 39.1049^\circ = 39^\circ\,06'\,18''$
>
> $B = 180^\circ - 32^\circ - 39.1049^\circ = 108.8951^\circ = 108^\circ\,53'\,42''$
>
> **Step 3. Check all six parts via Mollweide's equation**
>
> $\text{LHS} = \dfrac{b - a}{c} = \dfrac{9 - 6}{5.0409} = 0.59513$
>
> $\text{RHS} = \dfrac{\sin\left(\frac{B - A}{2}\right)}{\cos\left(\frac{C}{2}\right)} = \dfrac{\sin(34.8951^\circ)}{\cos(16^\circ)} = \dfrac{0.57207}{0.96126} = 0.59513$
>
> > [!success] Answer
> > $c = 5.04\ \text{cm}$, $\;A = 39^\circ\,06'\,18''$ ($39.10^\circ$), $\;B = 108^\circ\,53'\,42''$ ($108.90^\circ$); Mollweide check matches to 5 significant figures.

---

### 2.3 Angles of elevation, depression, and two-station surveying

> [!info] Angle of elevation and angle of depression
> Both angles are measured vertically from the **horizontal line of sight** at the observer's eye, never from the vertical or from a sloped hillside.
>
> - **Angle of elevation:** angle above the horizontal to an object higher than the observer.
> - **Angle of depression:** angle below the horizontal to an object lower than the observer. By alternate interior angles between parallel horizontal lines, the angle of depression from the top of a tower to a point on level ground equals the angle of elevation from that ground point to the top of the tower.

When the horizontal distance $x$ from an observer to the base of a vertical tower or mountain is unknown, surveyors measure the angle of elevation $\theta_1$ at station 1, walk a known horizontal distance $d$ directly away along the same line to station 2, and measure $\theta_2$ ($\theta_2 < \theta_1$). Because $x = h\cot\theta_1$ and $x + d = h\cot\theta_2$, subtracting gives the standard two-station height formula:

$$h = \frac{d}{\cot\theta_2 - \cot\theta_1} = \frac{d\sin\theta_1\sin\theta_2}{\sin(\theta_1 - \theta_2)}$$

> [!example] Worked Example 8. Two-station elevation problem
> From a ground point $A$, the angle of elevation to the top of a vertical flagpole is $37^\circ\,11'$. An observer walks $21\ \text{m}$ directly away along level ground to point $C$ and measures an angle of elevation of $25^\circ\,43'$. Find the height of the flagpole.
>
> **Basis.** Level horizontal ground; flagpole perpendicular to ground; let $x$ be the horizontal distance from $A$ to the flagpole base.
>
> **Step 1. Convert angles to decimal degrees**
>
> $\theta_1 = 37 + \dfrac{11}{60} = 37.1833^\circ, \qquad \theta_2 = 25 + \dfrac{43}{60} = 25.7167^\circ$
>
> **Step 2. Apply the two-station cotangent difference**
>
> $x = h\cot\theta_1, \qquad x + 21\ \text{m} = h\cot\theta_2$
>
> $h = \dfrac{21\ \text{m}}{\cot(25.7167^\circ) - \cot(37.1833^\circ)} = \dfrac{21\ \text{m}}{2.07639 - 1.31823} = \dfrac{21\ \text{m}}{0.75816} = 27.70\ \text{m}$
>
> **Step 3. Sanity check with $x$**
>
> $x = (27.70\ \text{m})\cot(37.1833^\circ) = 36.51\ \text{m}; \quad (36.51 + 21)\tan(25.7167^\circ) = 27.70\ \text{m}$
>
> > [!success] Answer
> > $h = 27.70\ \text{m}$ (about $28\ \text{m}$).

---

## 3. Spherical trigonometry and terrestrial navigation

### 3.1 Great circles, quadrantal and trirectangular triangles, and spherical excess

A **great circle** is the intersection of a sphere with any plane passing through the sphere's center; its radius equals the sphere's radius $R$. The shortest surface path between two points on a sphere lies along the minor arc of the great circle through them. A **spherical triangle** is bounded by three great-circle arcs (sides $a, b, c$ measured as central angles in degrees or radians, each $< 180^\circ$) meeting at three interior spherical angles $A, B, C$ (measured between the tangent lines to the arcs at each vertex).

> [!info] Spherical triangle bounds, excess, and defect
> - **Sum of angles:** $180^\circ < A + B + C < 540^\circ$ *(Capote & Mandawe p. 60)*.
> - **Sum of sides:** $0^\circ < a + b + c < 360^\circ$.
> - **Spherical excess ($E$):** the amount by which the sum of the interior angles exceeds $180^\circ$: $E = A + B + C - 180^\circ$ (proportional to surface area).
> - **Spherical defect ($D$):** the amount by which the sum of the sides falls short of $360^\circ$: $D = 360^\circ - (a + b + c)$.

> [!info] Special spherical triangles (quadrantal, birectangular, trirectangular)
> - **Quadrantal spherical triangle:** a spherical triangle having at least one side equal to $90^\circ$ (one quarter of a great circle).
> - **Birectangular spherical triangle:** a spherical triangle with two right angles ($90^\circ$).
> - **Trirectangular spherical triangle:** a spherical triangle with all three interior angles equal to $90^\circ$ (and therefore all three sides equal to $90^\circ$; such a triangle covers $1/8$ of the sphere's surface with $E = 90^\circ$).

> [!info] Same species and celestial/terrestrial terms
> - **Same species:** two parts (angles or sides) are of the **same species** (same quadrant) when both lie in $(0^\circ, 90^\circ)$ or both lie in $(90^\circ, 180^\circ)$.
> - **Colatitude ($\psi$):** the angular distance of a point on the terrestrial sphere from the North Pole, equal to $90^\circ - \phi$ (where north latitude $\phi$ is positive and south latitude is negative).
> - **Colure:** either of the two great circles on the celestial sphere that pass through the celestial poles at right angles to each other, dividing the equinoctial and ecliptic into four parts (equinoctial colure and solstitial colure).

> [!tip] Quick fact
> - Sum of angles of a spherical triangle: **$180^\circ < A + B + C < 540^\circ$**.
> - Area of a spherical triangle on a sphere of radius $R$: $A_{\text{sph}} = \dfrac{\pi R^2 E^\circ}{180^\circ} = R^2 E_{\text{rad}}$.

---

### 3.2 Right spherical triangles and Napier's rules

In a **right spherical triangle**, one angle equals $90^\circ$ (by convention $C = 90^\circ$, opposite hypotenuse $c$). Note that **any** triangle formed by a parallel of latitude and a meridian of longitude intersects at $90^\circ$ *(Capote & Mandawe p. 60)*, though only a meridian and the Equator are both great circles.

To solve any right spherical triangle without memorizing ten separate formulas, arrange the five remaining parts around **Napier's five-sector circle** in cyclic order around the triangle, replacing hypotenuse $c$ and angles $A, B$ by their **complements** ($c^c = 90^\circ - c$, $A^c = 90^\circ - A$, $B^c = 90^\circ - B$) *(Capote & Mandawe p. 61)*:

![[3-03-napier-circle-spherical-triangle.png|480]]
*Left: right spherical triangle ($C = 90^\circ$) with legs $a, b$ and hypotenuse $c$. Right: Napier's five-sector circle in cyclic order ($c^c, A^c, b, a, B^c$). Middle part $a$ is shown in green with adjacent parts $b, B^c$ and opposite parts $A^c, c^c$. Based on Capote & Mandawe p. 61.*

> [!info] Napier's rules (SIN-TAN-AD and SIN-COS-OP)
> Choose any three parts (two given, one unknown) on Napier's circle: one is the **middle part**, and the other two are either both **adjacent** to it or both **opposite** to it *(Capote & Mandawe pp. 62–63)*.
>
> - **SIN-TAN-AD:** $\sin(\text{middle}) = \tan(\text{adjacent}_1)\,\tan(\text{adjacent}_2)$
> - **SIN-COS-OP:** $\sin(\text{middle}) = \cos(\text{opposite}_1)\,\cos(\text{opposite}_2)$
>
> Remember $\sin(X^c) = \cos X$, $\;\cos(X^c) = \sin X$, $\;\tan(X^c) = \cot X$.

Applying both rules to each of the five sectors gives all 10 right-spherical-triangle equations *(Capote & Mandawe pp. 62–63)*:

| Middle part | SIN-TAN-AD (adjacent parts) | SIN-COS-OP (opposite parts) |
|---|---|---|
| $a$ | $\sin a = \tan b \cot B$ | $\sin a = \sin c \sin A$ |
| $b$ | $\sin b = \tan a \cot A$ | $\sin b = \sin c \sin B$ |
| $A^c$ | $\cos A = \cot c \tan b$ | $\cos A = \sin B \cos a$ |
| $B^c$ | $\cos B = \cot c \tan a$ | $\cos B = \sin A \cos b$ |
| $c^c$ | $\cos c = \cot A \cot B$ | $\cos c = \cos a \cos b$ |

Because $\sin$ is positive in both Q I and Q II, **species (quadrant) rules** resolve sign ambiguities in right spherical triangles:
1. From $\cos A = \cot c\tan b$ and $\sin b = \tan a\cot A$, **each leg and its opposite angle are always of the same species** ($a$ and $A$ are both $< 90^\circ$ or both $> 90^\circ$; $b$ and $B$ likewise).
2. From $\cos c = \cos a\cos b$: when hypotenuse $c < 90^\circ$ ($\cos c > 0$), **legs $a$ and $b$ are in the same quadrant (same species)**; when $c > 90^\circ$ ($\cos c < 0$), legs $a$ and $b$ are in opposite quadrants.

> [!example] Worked Example 9. Right spherical triangle via Napier's rules
> Solve for side $b$ and angles $A$ and $B$ of a right spherical triangle $ABC$ with $a = 46^\circ$, $c = 75^\circ$, and $C = 90^\circ$.
>
> **Basis.** $C = 90^\circ$; use Napier's circle ($c^c, A^c, b, a, B^c$) and check species. Since $c = 75^\circ < 90^\circ$, $a$ and $b$ must be of the same species; since $a = 46^\circ < 90^\circ$, $b < 90^\circ$ and $A < 90^\circ$ (same species as $a$).
>
> **Step 1. Solve for side $b$ (middle part $c^c$, opposite parts $a, b$)**
>
> $\sin c^c = \cos a\cos b \implies \cos c = \cos a\cos b$
>
> $\cos b = \dfrac{\cos 75^\circ}{\cos 46^\circ} = \dfrac{0.25882}{0.69466} = 0.37258 \implies b = 68.12^\circ = 68^\circ\,07'\,30''$
>
> **Step 2. Solve for angle $A$ (middle part $a$, opposite parts $c^c, A^c$)**
>
> $\sin a = \cos c^c\cos A^c \implies \sin a = \sin c\sin A$
>
> $\sin A = \dfrac{\sin 46^\circ}{\sin 75^\circ} = \dfrac{0.71934}{0.96593} = 0.74471 \implies A = 48.13^\circ$ *(Q I, same species as $a = 46^\circ$)*
>
> **Step 3. Solve for angle $B$ (middle part $B^c$, adjacent parts $c^c, a$)**
>
> $\sin B^c = \tan c^c\tan a \implies \cos B = \cot c\tan a$
>
> $\cos B = \dfrac{\tan 46^\circ}{\tan 75^\circ} = \dfrac{1.03553}{3.73205} = 0.27747 \implies B = 73.89^\circ$ *(same species as $b$)*
>
> **Step 4. Sanity check**
>
> Angle sum $= 48.13^\circ + 73.89^\circ + 90^\circ = 212.02^\circ$, which lies strictly between $180^\circ$ and $540^\circ$.
>
> > [!success] Answer
> > $b = 68.12^\circ$ ($68^\circ\,07'\,30''$), $\;A = 48.13^\circ$, $\;B = 73.89^\circ$.

---

### 3.3 Oblique spherical triangles

For a general (oblique) spherical triangle with sides $a, b, c$ and opposite angles $A, B, C$ *(Capote & Mandawe pp. 63–67)*:

**Law of Sines:**

$$\frac{\sin a}{\sin A} = \frac{\sin b}{\sin B} = \frac{\sin c}{\sin C}$$

**Law of Cosines for sides:**

$$\cos a = \cos b\cos c + \sin b\sin c\cos A, \qquad \cos b = \cos a\cos c + \sin a\sin c\cos B, \qquad \cos c = \cos a\cos b + \sin a\sin b\cos C$$

**Law of Cosines for angles** (note the leading minus sign):

$$\cos A = -\cos B\cos C + \sin B\sin C\cos a, \qquad \cos B = -\cos A\cos C + \sin A\sin C\cos b, \qquad \cos C = -\cos A\cos B + \sin A\sin B\cos c$$

**Law of Tangents and Napier's Analogies** *(Capote & Mandawe pp. 64–65)*:

$$\frac{\tan\left(\frac{A+B}{2}\right)}{\tan\left(\frac{A-B}{2}\right)} = \frac{\tan\left(\frac{a+b}{2}\right)}{\tan\left(\frac{a-b}{2}\right)}$$

$$\frac{\sin\left(\frac{A-B}{2}\right)}{\sin\left(\frac{A+B}{2}\right)} = \frac{\tan\left(\frac{a-b}{2}\right)}{\tan\left(\frac{c}{2}\right)}, \qquad \frac{\cos\left(\frac{A-B}{2}\right)}{\cos\left(\frac{A+B}{2}\right)} = \frac{\tan\left(\frac{a+b}{2}\right)}{\tan\left(\frac{c}{2}\right)}$$

$$\frac{\sin\left(\frac{a-b}{2}\right)}{\sin\left(\frac{a+b}{2}\right)} = \frac{\tan\left(\frac{A-B}{2}\right)}{\cot\left(\frac{C}{2}\right)}, \qquad \frac{\cos\left(\frac{a-b}{2}\right)}{\cos\left(\frac{a+b}{2}\right)} = \frac{\tan\left(\frac{A+B}{2}\right)}{\cot\left(\frac{C}{2}\right)}$$

**Half-angle and half-side formulas** with $s = \dfrac{a+b+c}{2}$ and $S = \dfrac{A+B+C}{2}$ *(Capote & Mandawe pp. 65–66)*:

$$\sin\frac{A}{2} = \sqrt{\frac{\sin(s-b)\sin(s-c)}{\sin b\sin c}}, \qquad \cos\frac{A}{2} = \sqrt{\frac{\sin s\sin(s-a)}{\sin b\sin c}}$$[^halfangle-typo]

$$\cos\frac{a}{2} = \sqrt{\frac{\cos(S-B)\cos(S-C)}{\sin B\sin C}}$$

(Cyclic permutation gives $B/2$, $C/2$, $b/2$, $c/2$.)

**Gauss's (Delambre's) Analogies** *(Capote & Mandawe pp. 66–67)*:

$$\sin\left(\frac{A+B}{2}\right) = \frac{\cos\left(\frac{a-b}{2}\right)}{\cos\left(\frac{c}{2}\right)}\cos\left(\frac{C}{2}\right), \qquad \sin\left(\frac{A-B}{2}\right) = \frac{\sin\left(\frac{a-b}{2}\right)}{\sin\left(\frac{c}{2}\right)}\cos\left(\frac{C}{2}\right)$$

$$\cos\left(\frac{A+B}{2}\right) = \frac{\cos\left(\frac{a+b}{2}\right)}{\cos\left(\frac{c}{2}\right)}\sin\left(\frac{C}{2}\right), \qquad \cos\left(\frac{A-B}{2}\right) = \frac{\sin\left(\frac{a+b}{2}\right)}{\sin\left(\frac{c}{2}\right)}\sin\left(\frac{C}{2}\right)$$

**Spherical Excess $E$ (L'Huilier's Theorem)** *(Capote & Mandawe p. 67)*:

$$E = A + B + C - 180^\circ, \qquad \tan\frac{E}{4} = \sqrt{\tan\left(\frac{s}{2}\right)\tan\left(\frac{s-a}{2}\right)\tan\left(\frac{s-b}{2}\right)\tan\left(\frac{s-c}{2}\right)}$$[^lhuilier-typo]

> [!example] Worked Example 10. Oblique spherical triangle (SAS) and spherical excess
> In oblique spherical triangle $ABC$, $a = 106^\circ\,25'$, $c = 42^\circ\,16'$, and $B = 114^\circ\,53'$. Find side $b$, angles $A$ and $C$, and the spherical excess $E$.
>
> **Basis.** SAS given: use the Law of Cosines for side $b$, then use the Law of Cosines for $A$ and $C$ (avoiding $\arcsin$ quadrant ambiguity since $a > 90^\circ$).
>
> **Step 1. Convert to decimal degrees**
>
> $a = 106.4167^\circ, \qquad c = 42.2667^\circ, \qquad B = 114.8833^\circ$
>
> **Step 2. Find side $b$ using the Law of Cosines for sides**
>
> $\cos b = \cos a\cos c + \sin a\sin c\cos B$
>
> $\cos b = (-0.28262)(0.74002) + (0.95923)(0.67258)(-0.42077) = -0.20915 - 0.27147 = -0.48062$
>
> $b = \arccos(-0.48062) = 118.7254^\circ = 118^\circ\,43'\,31''$
>
> **Step 3. Find angles $A$ and $C$**
>
> $\cos A = \dfrac{\cos a - \cos b\cos c}{\sin b\sin c} = \dfrac{-0.28262 - (-0.48062)(0.74002)}{(0.87693)(0.67258)} = \dfrac{0.07305}{0.58980} = 0.12385$
>
> $A = \arccos(0.12385) = 82.8861^\circ = 82^\circ\,53'\,10''$
>
> $\cos C = \dfrac{\cos c - \cos a\cos b}{\sin a\sin b} = \dfrac{0.74002 - (-0.28262)(-0.48062)}{(0.95923)(0.87693)} = \dfrac{0.60419}{0.84118} = 0.71826$
>
> $C = \arccos(0.71826) = 44.0886^\circ = 44^\circ\,05'\,19''$
>
> **Step 4. Compute spherical excess $E$**
>
> $E = A + B + C - 180^\circ = 82.8861^\circ + 114.8833^\circ + 44.0886^\circ - 180^\circ = 61.8580^\circ = 61^\circ\,51'\,29''$
>
> > [!success] Answer
> > $b = 118^\circ\,43'\,31''$, $\;A = 82^\circ\,53'\,10''$, $\;C = 44^\circ\,05'\,19''$, $\;E = 61^\circ\,51'\,29''$.

---

### 3.4 The terrestrial sphere: latitude, longitude, great-circle distance, and time

Earth is modeled as a sphere for board navigation problems *(Capote & Mandawe pp. 60–61)*:
- **Latitude ($\phi$)** runs from the Equator ($0^\circ$) northward to $90^\circ\ \text{N}$ (positive) or southward to $90^\circ\ \text{S}$ (negative).
- **Longitude ($\lambda$)** runs from the Prime Meridian at Greenwich, London ($0^\circ$) eastward to $180^\circ\ \text{E}$ or westward to $180^\circ\ \text{W}$.

Form the **navigation spherical triangle** with vertices at the **North Pole ($N$)**, Point 1 ($P_1$), and Point 2 ($P_2$):
- The two meridian arcs from the pole are the colatitudes $N P_1 = 90^\circ - \phi_1$ and $N P_2 = 90^\circ - \phi_2$.
- The polar angle at $N$ is the longitude difference $\Delta\lambda = |\lambda_2 - \lambda_1|$ (subtract if both longitudes are in the same hemisphere E/E or W/W; add if in opposite hemispheres E/W, and subtract from $360^\circ$ if that sum exceeds $180^\circ$).

Because $\cos(90^\circ - \phi) = \sin\phi$ and $\sin(90^\circ - \phi) = \cos\phi$, the spherical Law of Cosines gives the great-circle central angle $d$ directly from the latitudes:

$$\cos d = \sin\phi_1\sin\phi_2 + \cos\phi_1\cos\phi_2\cos(\Delta\lambda)$$

By definition, **$1'$ of great-circle arc equals $1\ \text{nautical mile (nmi)}$**, so the shortest surface distance is $D_{\text{nmi}} = 60\,d^\circ$ (or $D_{\text{km}} = R_{\text{km}}\,d_{\text{rad}}$ with $R \approx 6371\ \text{km}$; $1\ \text{nmi} = 1.852\ \text{km}$). Earth completes $360^\circ$ of rotation in $24\ \text{h}$, so $15^\circ$ of longitude equals $1\ \text{h}$ ($1^\circ = 4\ \text{min}$ of local solar time).

> [!example] Worked Example 11. Terrestrial great-circle distance and time difference
> Find the solar time difference and the shortest great-circle distance (in nautical miles and kilometers) between Manila ($14^\circ\,36'\ \text{N},\;121^\circ\,05'\ \text{E}$) and Tokyo ($35^\circ\,39'\ \text{N},\;139^\circ\,45'\ \text{E}$).
>
> **Basis.** Spherical Earth model; $1'\text{ arc} = 1\ \text{nmi}$; $1\ \text{nmi} = 1.852\ \text{km}$; Earth rotates $15^\circ/\text{h}$ ($4\ \text{min}/1^\circ$).
>
> **Step 1. Convert coordinates and find $\Delta\lambda$**
>
> $\phi_1 = 14 + \dfrac{36}{60} = 14.60^\circ\ \text{N}, \qquad \phi_2 = 35 + \dfrac{39}{60} = 35.65^\circ\ \text{N}$
>
> Both longitudes are East, so $\Delta\lambda = 139^\circ\,45' - 121^\circ\,05' = 18^\circ\,40' = 18.6667^\circ$
>
> **Step 2. Solar time difference**
>
> $\Delta t = (18.6667^\circ)\left(\dfrac{4\ \text{min}}{1^\circ}\right) = 74.67\ \text{min} = 1\ \text{h}\;14.67\ \text{min}$ *(Tokyo is ahead of Manila)*
>
> **Step 3. Great-circle central angle $d$ and surface distance**
>
> $\cos d = \sin(14.60^\circ)\sin(35.65^\circ) + \cos(14.60^\circ)\cos(35.65^\circ)\cos(18.6667^\circ)$
>
> $\cos d = (0.25207)(0.58283) + (0.96771)(0.81259)(0.94740) = 0.14691 + 0.74500 = 0.89191$
>
> $d = \arccos(0.89191) = 26.8867^\circ = 26^\circ\,53'\,12''$
>
> $D = (26.8867^\circ)(60\ \text{nmi}/^\circ) = 1613.2\ \text{nmi} = (1613.2\ \text{nmi})(1.852\ \text{km/nmi}) = 2987.7\ \text{km}$
>
> > [!success] Answer
> > Solar time difference $= 1\ \text{h}\;14.7\ \text{min}$; great-circle distance $\approx 1613\ \text{nmi}$ ($2988\ \text{km}$).

---

## 4. Self-checks

> [!question]- 1. Why must $\theta$ be converted to radians before computing $s = r\theta$, whereas $\theta$ in degrees works inside $\sin\theta$?
> > [!success]- Answer
> > Trigonometric functions take an angle in whatever unit the calculator mode is set to, because the ratio of triangle sides is independent of the angular unit. The arc-length formula $s = r\theta$ has no trigonometric function in it; it uses the geometric definition of a radian ($\theta_{\text{rad}} = s/r$). Plugging degrees into $r\theta$ overstates the arc length by a factor of $180/\pi \approx 57.3$.

> [!question]- 2. When solving $2\sin\theta - \cos\theta = 1$ by squaring both sides, why did $\theta = 0^\circ$ appear as an algebraic root even though it fails the original equation?
> > [!success]- Answer
> > Squaring $\cos\theta = 2\sin\theta - 1$ introduces the solutions of $\cos\theta = -(2\sin\theta - 1)$, i.e., $2\sin\theta + \cos\theta = 1$. At $\theta = 0^\circ$, $2(0) - 1 = -1$ and $2(0) + 1 = +1$, so $\theta = 0^\circ$ satisfies the negated-sign equation rather than the original one. Every root obtained after squaring must be substituted back into the unsquared equation.

> [!question]- 3. Given an SSA triangle with $A = 30^\circ$, $b = 20\ \text{m}$, and $a = 24\ \text{m}$, how many triangles exist?
> > [!success]- Answer
> > Exactly **one** triangle. Although $a > h = 20\sin 30^\circ = 10\ \text{m}$, here $a = 24\ \text{m} \ge b = 20\ \text{m}$. Swinging side $a$ backward passes past vertex $A$, so the obtuse supplement $B_2 = 180^\circ - B_1$ gives $A + B_2 > 180^\circ$ and cannot form a closed triangle.

> [!question]- 4. In an SSS problem with sides $20\ \text{N}$, $30\ \text{N}$, and $40\ \text{N}$, why should you find the angle opposite $40\ \text{N}$ using the Law of Cosines before applying the Law of Sines?
> > [!success]- Answer
> > Only the largest side can face an obtuse angle. The Law of Cosines gives $\cos\theta = (20^2 + 30^2 - 40^2)/(2\cdot 20\cdot 30) = -0.25 < 0$, which yields $\theta = 104.48^\circ$ unambiguously. Had you found an acute angle first and then applied the Law of Sines to the $40\ \text{N}$ side, $\arcsin$ would return $75.52^\circ$ instead of $104.48^\circ$.

> [!question]- 5. Distinguish between a quadrantal, a birectangular, and a trirectangular spherical triangle.
> > [!success]- Answer
> > A **quadrantal** spherical triangle has at least one **side** equal to $90^\circ$ (a quarter of a great circle). A **birectangular** triangle has two **angles** equal to $90^\circ$, and a **trirectangular** triangle has all three **angles** equal to $90^\circ$ (which also forces all three sides to be $90^\circ$; it is therefore both quadrantal and trirectangular).

> [!question]- 6. In a right spherical triangle ($C = 90^\circ$) with $a = 110^\circ$ and $c = 80^\circ$, what quadrant (species) must side $b$ and angle $A$ lie in?
> > [!success]- Answer
> > Since $c = 80^\circ < 90^\circ$, $\cos c = \cos a\cos b > 0$, so $a$ and $b$ are of the **same species**; because $a = 110^\circ > 90^\circ$, side $b$ must also lie in $(90^\circ, 180^\circ)$. By the same-species rule between each leg and its opposite angle, $A$ must lie in $(90^\circ, 180^\circ)$ as well.

> [!question]- 7. Why is the terrestrial distance between $(14^\circ\,36'\ \text{N},\;121^\circ\,05'\ \text{E})$ and $(35^\circ\,39'\ \text{N},\;139^\circ\,45'\ \text{E})$ shorter along a great circle than along a rhumb line or latitude circle?
> > [!success]- Answer
> > On a sphere, the geodesic (shortest surface path between two points) is always the minor arc of the unique great circle passing through both points. Parallels of latitude (other than the Equator) are small circles with smaller radii of curvature than Earth's radius $R$, so following them bends further away from the chord through Earth.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Angle Conversions & Nautical-Mile Arcs
- **Spot it:** Keywords like `mils`, `grad`, `complement`, `supplement`, `explement`, `nautical mile`, or `arc subtended by 1'`.
- **3-Minute Steps:**
  1. Write the master ratio $\dfrac{\theta^\circ}{360} = \dfrac{\theta_{\text{rad}}}{2\pi} = \dfrac{\theta_{\text{grad}}}{400} = \dfrac{\theta_{\text{mil}}}{6400}$ (or solve linear equations using $90^\circ - x$ and $180^\circ - x$).
  2. For arc length $s = R\theta$, convert $\theta$ to radians: $\theta_{\text{rad}} = \theta^\circ \times \frac{\pi}{180}$.
- **Traps & conventions:** Never plug degrees or arcminutes directly into $s = R\theta$. Remember $1\ \text{mil} = 1/6400\ \text{rev}$ ($90^\circ = 1600\ \text{mils}$), not $1/1000\ \text{rad}$.
- **Sanity check:** $1^\circ \approx 17.78\ \text{mils}$; $1\ \text{nmi} \approx 1.15\ \text{mi} \approx 1.852\ \text{km}$.

### Pattern 2: Trig Identities, Equations & Quadrant Ratios
- **Spot it:** Given one trig ratio (e.g., $\csc\theta = -8/5$) asking for $\tan 2\theta$ or $\cos\theta$, or a trig equation on $[0, 2\pi)$.
- **3-Minute Steps:**
  1. Sketch a reference triangle in the stated quadrant (ASTC) to lock the signs of $\sin\theta, \cos\theta, \tan\theta$.
  2. Apply double/half-angle or Pythagorean identities directly.
  3. For equations, rewrite in a single trig function (factoring quadratics like $\sin^2\theta + 3\sin\theta - 4 = 0$); if you squared both sides, plug every candidate root back into the original equation.
- **Traps & conventions:** Reject impossible values ($|\sin\theta| > 1$, $|\cos\theta| > 1$) and extraneous roots created by squaring. If no quadrant is given for a negative sine/cosine, check both valid quadrants against the MCQ choices.
- **Sanity check:** Verify your final angle directly on the calculator by substituting into the original LHS and RHS.

### Pattern 3: Plane Oblique Triangles & Ambiguous SSA
- **Spot it:** Three triangle parts given without a $90^\circ$ angle (SSS, SAS, ASA, AAS, or SSA), or three concurrent forces in equilibrium.
- **3-Minute Steps:**
  1. Identify the triangle case: ASA/AAS $\to$ Law of Sines; SAS/SSS $\to$ Law of Cosines; SSA $\to$ check $h = b\sin A$ first.
  2. For SSS, solve for the angle opposite the **largest** side first via Law of Cosines so $\arccos$ catches any obtuse angle.
  3. For SSA with $h < a < b$, compute both $B_1 = \arcsin(\frac{b\sin A}{a})$ and $B_2 = 180^\circ - B_1$, then solve both third sides $c_1, c_2$.
- **Traps & conventions:** For forces in equilibrium, draw the closed force triangle **tip-to-tail**; the angle inside the triangle between $F_1$ and $F_2$ is $180^\circ - \theta_{\text{tail-to-tail}}$.
- **Sanity check:** Largest angle always faces the longest side; smallest angle faces the shortest side; angles sum to $180^\circ$.

### Pattern 4: Elevation, Depression & Two-Station Surveying
- **Spot it:** Tower, flagpole, hill, or ship moving horizontally toward/away with two angles of elevation $\theta_1, \theta_2$, or leaning pole with shadow length.
- **3-Minute Steps:**
  1. Sketch a clean cross-section marking the **horizontal** at eye level and every given length.
  2. If two level-ground stations on the same side give $\theta_1 > \theta_2$ separated by $d$, use $h = \dfrac{d}{\cot\theta_2 - \cot\theta_1}$ directly (for opposite sides of the tower, the denominator becomes $\cot\theta_2 + \cot\theta_1$).
  3. For leaning poles or hills, use Law of Sines in the oblique triangle formed by the ground, line of sight, and pole.
- **Traps & conventions:** Watch knots/time conversions ($d = v t$, $1\ \text{knot} = 6080\ \text{ft/h} \approx 1.852\ \text{km/h}$), and check whether a rangefinder distance is horizontal or slant (line-of-sight).
- **Sanity check:** $h$ must be smaller than the farther horizontal distance if $\theta_2 < 45^\circ$.

### Pattern 5: Right Spherical Triangles (Napier's Rules)
- **Spot it:** Spherical triangle with $C = 90^\circ$ (or $B = 90^\circ$) and two other parts given.
- **3-Minute Steps:**
  1. Draw Napier's 5-sector circle in cyclic order: $c^c, A^c, b, a, B^c$ (complements on $c, A, B$ only).
  2. Pick the relation connecting the 2 givens and 1 unknown: $\sin(\text{mid}) = \tan(\text{adj}_1)\tan(\text{adj}_2)$ or $\cos(\text{opp}_1)\cos(\text{opp}_2)$.
  3. If $\sin(\text{unknown})$ is solved, lock the quadrant using the species rules ($a \leftrightarrow A$ same species; $c < 90^\circ \implies a, b$ same species).
- **Traps & conventions:** Do not forget the complements on $c^c, A^c, B^c$, and never assume $A + B + C = 180^\circ$.
- **Sanity check:** Angle sum $A + B + 90^\circ$ must fall in $(180^\circ, 540^\circ)$.

### Pattern 6: Oblique Spherical Triangles & Terrestrial Navigation
- **Spot it:** Two cities with latitude/longitude asking for distance (nmi) and time difference, or oblique spherical triangle asking for a side, angle, or spherical excess $E$.
- **3-Minute Steps:**
  1. For two cities $(\phi_1, \lambda_1)$ and $(\phi_2, \lambda_2)$: set $\phi$ negative if South; compute $\Delta\lambda$ (subtract if same E/W, add if opposite E/W).
  2. Time difference: $\Delta t\ (\text{min}) = 4\,\Delta\lambda^\circ$.
  3. Great-circle angle $d$: $\cos d = \sin\phi_1\sin\phi_2 + \cos\phi_1\cos\phi_2\cos(\Delta\lambda)$, then $D_{\text{nmi}} = 60\,d^\circ$.
  4. For general oblique spherical triangles (SSS/SAS), use Law of Cosines for sides and solve spherical excess via $E = A + B + C - 180^\circ$ or L'Huilier's $\tan(E/4)$.
- **Traps & conventions:** Use $\tan(E/4)$ in L'Huilier's theorem (not the misprinted $\tan(E/2)$), and include the minus sign on $-\cos B\cos C$ in the spherical Law of Cosines for angles.
- **Sanity check:** Every $15^\circ$ of longitude is $1\ \text{h}$; $1^\circ$ of great-circle arc is $60\ \text{nmi}$.

---

## Appendix A. Formula sheet

### Angular measure and basic relations

| Quantity | Formula | Units / notes |
|---|---|---|
| Angle conversions | $\dfrac{\theta^\circ}{360} = \dfrac{\theta_{\text{rad}}}{2\pi} = \dfrac{\theta_{\text{grad}}}{400} = \dfrac{\theta_{\text{mil}}}{6400}$ | $1\ \text{mil} = 3.375'$ |
| Arc length & sector area | $s = r\theta$, $\;A_{\text{sec}} = \frac{1}{2}r^2\theta$ | $\theta$ in $\text{rad}$ |
| Pythagorean identities | $\sin^2\theta + \cos^2\theta = 1$, $\;1+\tan^2\theta = \sec^2\theta$, $\;1+\cot^2\theta = \csc^2\theta$ | Dimensionless |
| Cofunctions | $\sin(90^\circ-\theta)=\cos\theta$, $\;\tan(90^\circ-\theta)=\cot\theta$, $\;\sec(90^\circ-\theta)=\csc\theta$ | $\theta$ in degrees |

### Compound, multiple-angle, power, and sum/product identities

| Group | Formulas |
|---|---|
| Addition / subtraction | $\sin(\alpha\pm\beta) = \sin\alpha\cos\beta \pm \cos\alpha\sin\beta$; $\;\cos(\alpha\pm\beta) = \cos\alpha\cos\beta \mp \sin\alpha\sin\beta$ |
| Tangent sum / diff | $\tan(\alpha\pm\beta) = \dfrac{\tan\alpha\pm\tan\beta}{1\mp\tan\alpha\tan\beta}$; $\;\cot(\alpha\pm\beta) = \dfrac{\cot\alpha\cot\beta\mp 1}{\cot\beta\pm\cot\alpha}$ |
| Double angle | $\sin 2\theta = 2\sin\theta\cos\theta$; $\;\cos 2\theta = \cos^2\theta-\sin^2\theta = 2\cos^2\theta-1 = 1-2\sin^2\theta$; $\;\tan 2\theta = \dfrac{2\tan\theta}{1-\tan^2\theta}$ |
| Half angle | $\sin\frac{\theta}{2} = \pm\sqrt{\dfrac{1-\cos\theta}{2}}$; $\;\cos\frac{\theta}{2} = \pm\sqrt{\dfrac{1+\cos\theta}{2}}$; $\;\tan\frac{\theta}{2} = \dfrac{\sin\theta}{1+\cos\theta} = \dfrac{1-\cos\theta}{\sin\theta} = \csc\theta - \cot\theta$ |
| Multiple angles ($3\theta, 4\theta, 5\theta$) | $\sin 3\theta = 3\sin\theta - 4\sin^3\theta$; $\;\cos 3\theta = 4\cos^3\theta - 3\cos\theta$; $\;\tan 3\theta = \dfrac{3\tan\theta - \tan^3\theta}{1 - 3\tan^2\theta}$; $\;\cos 4\theta = 8\cos^4\theta - 8\cos^2\theta + 1$; $\;\tan 4\theta = \dfrac{4\tan\theta - 4\tan^3\theta}{1 - 6\tan^2\theta + \tan^4\theta}$; $\;\sin 5\theta = 5\sin\theta - 20\sin^3\theta + 16\sin^5\theta$; $\;\cos 5\theta = 16\cos^5\theta - 20\cos^3\theta + 5\cos\theta$; $\;\tan 5\theta = \dfrac{\tan^5\theta - 10\tan^3\theta + 5\tan\theta}{1 - 10\tan^2\theta + 5\tan^4\theta}$ |
| Power reduction | $\sin^2\theta = \dfrac{1-\cos 2\theta}{2}$; $\;\cos^2\theta = \dfrac{1+\cos 2\theta}{2}$; $\;\sin^3\theta = \dfrac{3\sin\theta-\sin 3\theta}{4}$; $\;\cos^3\theta = \dfrac{3\cos\theta+\cos 3\theta}{4}$; $\;\sin^4\theta = \dfrac{3-4\cos 2\theta+\cos 4\theta}{8}$; $\;\cos^4\theta = \dfrac{3+4\cos 2\theta+\cos 4\theta}{8}$; $\;\sin^5\theta = \dfrac{10\sin\theta-5\sin 3\theta+\sin 5\theta}{16}$; $\;\cos^5\theta = \dfrac{10\cos\theta+5\cos 3\theta+\cos 5\theta}{16}$ |
| Sum to product | $\sin\alpha\pm\sin\beta = 2\sin\frac{\alpha\pm\beta}{2}\cos\frac{\alpha\mp\beta}{2}$; $\;\cos\alpha+\cos\beta = 2\cos\frac{\alpha+\beta}{2}\cos\frac{\alpha-\beta}{2}$; $\;\cos\alpha-\cos\beta = -2\sin\frac{\alpha+\beta}{2}\sin\frac{\alpha-\beta}{2}$ |
| Product to sum | $\sin\alpha\sin\beta = \frac{1}{2}[\cos(\alpha-\beta)-\cos(\alpha+\beta)]$; $\;\cos\alpha\cos\beta = \frac{1}{2}[\cos(\alpha-\beta)+\cos(\alpha+\beta)]$; $\;\sin\alpha\cos\beta = \frac{1}{2}[\sin(\alpha+\beta)+\sin(\alpha-\beta)]$ |
| Inverse & logarithms | $\sin^{-1} x + \cos^{-1} x = \frac{\pi}{2}$; $\;\tan^{-1} x + \cot^{-1} x = \frac{\pi}{2}$; $\;\log x = M\ln x$ with $M = \log_{10} e \approx 0.43429$; $\;\log_b x = \frac{\ln x}{\ln b}$ |

### Plane and spherical triangles

| System | Formula | Notes |
|---|---|---|
| Plane Law of Sines | $\dfrac{a}{\sin A} = \dfrac{b}{\sin B} = \dfrac{c}{\sin C} = 2R$ | $A + B + C = 180^\circ$ |
| Plane Law of Cosines | $a^2 = b^2 + c^2 - 2bc\cos A$ | Cyclic for $b, c$ |
| Plane Law of Tangents | $\dfrac{a - b}{a + b} = \dfrac{\tan\frac{A-B}{2}}{\tan\frac{A+B}{2}}$ | Cyclic for $b,c$ and $c,a$ |
| Mollweide's equations | $\dfrac{a-b}{c} = \dfrac{\sin\frac{A-B}{2}}{\cos\frac{C}{2}}$, $\;\dfrac{a+b}{c} = \dfrac{\cos\frac{A-B}{2}}{\sin\frac{C}{2}}$ | Full 6-part check |
| Two-station height | $h = \dfrac{d}{\cot\theta_2 - \cot\theta_1}$ | Same-side level ground ($\theta_1 > \theta_2$) |
| Right spherical ($C=90^\circ$) | $\sin(\text{mid}) = \tan(\text{adj}_1)\tan(\text{adj}_2) = \cos(\text{opp}_1)\cos(\text{opp}_2)$ | Circle: $c^c, A^c, b, a, B^c$ |
| Spherical Law of Sines | $\dfrac{\sin a}{\sin A} = \dfrac{\sin b}{\sin B} = \dfrac{\sin c}{\sin C}$ | Sides in degrees or radians |
| Spherical Cosines (sides) | $\cos a = \cos b\cos c + \sin b\sin c\cos A$ | Plus sign on second term |
| Spherical Cosines (angles) | $\cos A = -\cos B\cos C + \sin B\sin C\cos a$ | Leading minus sign |
| Spherical excess & area | $E = A+B+C-180^\circ$; $\;\tan\frac{E}{4} = \sqrt{\tan\frac{s}{2}\tan\frac{s-a}{2}\tan\frac{s-b}{2}\tan\frac{s-c}{2}}$ | $A_{\text{sph}} = \dfrac{\pi R^2 E^\circ}{180^\circ} = R^2 E_{\text{rad}}$ |
| Terrestrial great circle | $\cos d = \sin\phi_1\sin\phi_2 + \cos\phi_1\cos\phi_2\cos(\Delta\lambda)$ | $D_{\text{nmi}} = 60\,d^\circ$; $\Delta t = 4\,\Delta\lambda^\circ\ \text{min}$ |

---

## Appendix B. Board traps

1. **Degrees inside $s = r\theta$.** Arc length $s = r\theta$ and sector area $A = \frac{1}{2}r^2\theta$ require $\theta$ in **radians**; convert arcminutes ($1' = 1/60^\circ$) to radians before multiplying by Earth's radius.
2. **Artillery mil vs. milliradian.** Philippine board problems use $1\ \text{rev} = 6400\ \text{mils}$ ($90^\circ = 1600\ \text{mils}$, $1^\circ \approx 17.778\ \text{mils}$), not $1/1000$ of a radian ($6283.2\ \text{mrad/rev}$).
3. **Gradians are $1/400$ of a circle.** Do not confuse $\text{grad}$ ($90^\circ = 100\ \text{grad}$) with degrees ($90^\circ$) or mils ($1600\ \text{mils}$), and ensure your calculator is in `DEG` or `RAD` rather than `GRAD` mode.
4. **Angle of elevation/depression reference.** Both are measured from the **horizontal**, never from a vertical tower wall or a tilted ground slope.
5. **Missing the second triangle in SSA.** Whenever $A < 90^\circ$ and $b\sin A < a < b$, $\arcsin$ gives only the acute angle $B_1$; always test the obtuse supplement $B_2 = 180^\circ - B_1$ unless the problem restricts the triangle to be acute.
6. **Using Law of Sines on the largest angle in SSS/SAS.** $\arcsin$ cannot return an obtuse angle. Always solve the largest angle via the Law of Cosines, where $\cos\theta < 0$ flags an obtuse angle automatically.
7. **Extraneous roots after squaring.** Solving $a\sin\theta + b\cos\theta = c$ by squaring always risks introducing roots that satisfy the flipped-sign equation. Check every root in the original equation.
8. **Principal value of $\cos^{-1}(-x)$ and $\cot^{-1}(-x)$.** $\sin^{-1}(-x) = -\sin^{-1} x$, whereas $\cos^{-1}(-x) = \pi - \cos^{-1} x$ (which lies in Q II).
9. **$\log_{10} e$ vs. $\ln 10$.** In $M\ln x = \log x$, the modulus is $M = \log_{10} e \approx 0.43429$, while $\ln 10 = 1/M \approx 2.30259$.
10. **Spherical triangle bounds vs. plane triangles.** Spherical angles sum strictly between $180^\circ$ and $540^\circ$ (never $180^\circ$), and spherical sides sum strictly below $360^\circ$.
11. **Quadrantal vs. trirectangular vs. birectangular.** Quadrantal means at least one **side** $= 90^\circ$; birectangular means two **angles** $= 90^\circ$; trirectangular means all three **angles** $= 90^\circ$.
12. **Spherical excess vs. spherical defect.** Excess is $E = A + B + C - 180^\circ$ (angles); defect is $D = 360^\circ - (a + b + c)$ (sides). And L'Huilier's theorem solves for $\tan(E/4)$, **not** $\tan(E/2)$ as misprinted in Capote & Mandawe p. 67.
13. **South latitude sign and longitude combination.** South latitudes enter $\sin\phi$ as negative angles; longitude difference $\Delta\lambda$ subtracts same-hemisphere coordinates (E/E or W/W) and adds opposite-hemisphere coordinates (E/W), with $1^\circ = 4\ \text{min}$ of solar time.

---

## Appendix C. Source index

**Capote & Mandawe, *Engineering Mathematics & Sciences*, Chapter 2: Plane & Spherical Trigonometry (book pp. 46–67; PDF pp. 34–45)**

| Book pages (PDF pages) | Content | Placed in |
|---|---|---|
| pp. 46–47 (PDF pp. 34–35) | Right-triangle ratios, reciprocal, tangent/cotangent, cofunction relations, Pythagorean theorem, special right triangles | §1.2, Figure 3-01, Appendix A |
| pp. 48–49 (PDF pp. 35–36) | Oblique triangles: Law of Sines, Law of Cosines, Law of Tangents, Mollweide's equations | §2.1–§2.2, Figure 3-02, Appendix A; footnote `mollweide-typo` |
| pp. 49–54 (PDF pp. 36–38) | Trigonometric identities: negative, Pythagorean, addition/subtraction, double/half/multiple angle, powers, sum/difference/product | §1.2–§1.3, Appendix A; footnote `tan4-typo` |
| pp. 54–56 (PDF pp. 38–39) | Inverse trigonometric functions, principal values, Worked Example ($\arctan 1/3 + \arctan 1/5$) | §1.4, Worked Example 4, Appendix A |
| pp. 56–58 (PDF pp. 39–40) | Logarithmic functions, common/natural log laws, modulus $M$, Worked Example ($\log 1.2$) | §1.4, Worked Example 5, Appendix A; footnote `log-m` |
| pp. 58–59 (PDF pp. 40–41) | Radian, degree, and mil conversions; Worked Example ($3:5:7$ triangle) | §1.1, Worked Example 1, Appendix A; footnote `mil-def` |
| pp. 60–61 (PDF pp. 40–41) | Terrestrial sphere, latitude/longitude, angle sum bounds, right spherical triangle, Napier's circle | §3.1–§3.2, §3.4, Figure 3-03 |
| pp. 62–63 (PDF pp. 41–42) | Napier's rules (SIN-TAN-AD, SIN-COS-OP), 10 right-triangle relations | §3.2, Appendix A |
| pp. 63–67 (PDF pp. 42–45) | Oblique spherical triangles: Law of Sines, Cosines (sides & angles), Law of Tangents, Napier's Analogies, half-angle/half-side, Gauss's formulas, Spherical Excess $E$ | §3.3, Appendix A; footnotes `halfangle-typo`, `lhuilier-typo` |

---

[^mil-def]: Capote & Mandawe (p. 58) print $1\ \text{rad} = 1018.60\ \text{mils}$ and $1^\circ = 17.778\ \text{mils}$. Using the exact definition $2\pi\ \text{rad} = 360^\circ = 6400\ \text{mils}$, $1\ \text{rad} = 3200/\pi = 1018.5916\ \text{mils}$ and $1^\circ = 160/9 = 17.7778\ \text{mils}$. Worked Example 1 shows both the exact values and the rounded-factor results printed on p. 59.
[^oblique-term]: Standard geometry defines an oblique angle as any angle not a multiple of $90^\circ$ (acute, obtuse, or reflex). In some older Philippine board terminology lists, "oblique angle" is occasionally used specifically to mean an angle between $\pi$ and $2\pi$ radians (reflex angle).
[^tan4-typo]: Capote & Mandawe (p. 51) print the denominator of $\tan 4\theta$ as $1 - 6\tan^2\theta\tan^4\theta$ (missing the plus sign). The correct identity is $\dfrac{4\tan\theta - 4\tan^3\theta}{1 - 6\tan^2\theta + \tan^4\theta}$, verified numerically at $\theta = 0.2\ \text{rad}$ ($\tan 0.8 = 1.02964$, whereas the misprint gives $0.77785$).
[^mollweide-typo]: Capote & Mandawe (p. 49) print the numerator of the second Mollweide equation as $\cos\left(\frac{\alpha+\beta}{2}\right)$. Because $\frac{\alpha+\beta}{2} = 90^\circ - \frac{\theta}{2}$, $\cos\left(\frac{\alpha+\beta}{2}\right) = \sin\left(\frac{\theta}{2}\right)$, which would force $\frac{a+b}{c} = 1$ and violate the triangle inequality. The true numerator is $\cos\left(\frac{\alpha-\beta}{2}\right)$.
[^log-m]: Capote & Mandawe (p. 57) write $M\ln x = \log x$ with $M = \log_{10} e = 0.434\dots$, which is exact ($M \approx 0.43429$). Be careful not to read $M$ as $\ln 10 \approx 2.30259$, which is $1/M$.
[^halfangle-typo]: Capote & Mandawe print $\sin(s-c)$ inside the numerator of both $\cos(A/2)$ (p. 65, formula 6) and $\cos(B/2)$ (p. 66, formula 9), and print a minus sign in place of $=$ in $\sin(C/2)$ (p. 66, formula 10). By cyclic symmetry, $\cos(A/2)$ requires $\sin(s-a)$ and $\cos(B/2)$ requires $\sin(s-b)$.
[^lhuilier-typo]: Capote & Mandawe (p. 67) print $\tan(E/2)$ on the left-hand side of L'Huilier's theorem. Testing a trirectangular triangle ($a=b=c=90^\circ$, $E=90^\circ$, $s=135^\circ$) gives $\sqrt{\tan(67.5^\circ)\tan^3(22.5^\circ)} = \tan(22.5^\circ) = \tan(E/4)$. That test confirms the standard formula uses $E/4$ rather than $E/2$.
