---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Statics: force systems & equilibrium"
subtopic: ["Equilibrium & supports"]
board-subject: MESL
status: unread
sources:
  - "Hibbeler, R. C., Engineering Mechanics: Statics, 14th ed. (Pearson/Prentice Hall, 2016), Ch. 11 Virtual Work (book pp. 581–615; PDF pp. 605–640)"
  - "MESL Roadmap §9.8 Virtual Work"
tags:
  - Statics-force-systems-and-equilibrium
  - Equilibrium-and-supports
  - Principle-of-Virtual-Work
  - Potential-Energy
  - Stability-of-Equilibrium
---

# Principle of virtual work and stability

> [!abstract] Overview
> - **Section 1 (Work and virtual work):** differential work of a force and a couple moment, imaginary virtual displacements ($\delta r, \delta\theta$), the Principle of Virtual Work ($\delta U = 0$), and why internal forces and fixed support reactions drop out.
> - **Section 2 (Connected rigid-body systems):** single-degree-of-freedom mechanisms, generalized coordinates $q$, the four-step virtual-work procedure, and six worked examples covering linkages, scissors mechanisms, slider-crank presses, and screw jacks.
> - **Section 3 (Conservative forces and potential energy):** path-independent work of weight and linear springs, gravitational and elastic potential energy ($V_g$ and $V_e$), datum conventions, and the equilibrium criterion $dV/dq = 0$.
> - **Section 4 (Stability of equilibrium):** physical behavior of stable, unstable, and neutral configurations, the second-derivative and higher-order derivative tests, and four worked stability examples.
> - **Section 5 and appendices:** 7 folded self-checks, a 3-Minute Solving Guide for board-style mechanism and stability problems, a formula sheet (Appendix A), 12 board traps (Appendix B), and a page-by-page source index (Appendix C).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics*, 14th edition (Pearson/Prentice Hall, 2016), Chapter 11 *Virtual Work* (book pp. 581–615, corresponding to PDF pp. 605–640, cited by book page and section); and the *MESL Roadmap*, Section 9.8 *Virtual Work*.

**How to read this pack.** Sections 1 and 2 develop the virtual-work equation $\delta U = 0$, which finds unknown forces, couple moments, or equilibrium angles in pin-connected mechanisms without dismembering the links. Sections 3 and 4 reformulate equilibrium through scalar potential energy $V(q)$ when only conservative forces act, which also classifies whether the equilibrium is stable, unstable, or neutral. Use the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Derivatives of trigonometric and algebraic functions from [[M1B.2 Differentiation Fundamentals and Techniques]]; triangle trigonometry from [[M1A.3 Plane and Spherical Trigonometry]]; work, Hooke's law, and potential energy concepts from [[M2B.4 Work, Energy, Power, and Linear Momentum]]; and rigid-body static equilibrium conditions ($\sum \mathbf{F} = \mathbf{0}$, $\sum \mathbf{M}_O = \mathbf{0}$) from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]].

---

## 1. Work and the principle of virtual work

Equilibrium of a single particle or rigid body can always be solved directly from $\sum \mathbf{F} = \mathbf{0}$ and $\sum \mathbf{M}_O = \mathbf{0}$. The virtual-work method, introduced by Jean Bernoulli in the eighteenth century, replaces those vector balance equations with a single scalar energy statement based on an imaginary displacement *(Hibbeler §11.1, p. 581)*.

### 1.1 Differential work of a force and a couple moment

> [!info] Work of a Force
> A force $\mathbf{F}$ performs differential work **$dU$** when its point of application moves through an actual differential displacement $d\mathbf{r}$. If $\theta$ is the angle between the tails of $\mathbf{F}$ and $d\mathbf{r}$, only the component of $\mathbf{F}$ parallel to $d\mathbf{r}$ does work.
>
> Formula: $dU = \mathbf{F}\cdot d\mathbf{r} = F\cos\theta\,dr$
>
> Units: $\text{J}$ ($\text{1 J} = 1\text{ N}\cdot\text{m}$) in SI; $\text{ft}\cdot\text{lb}$ in FPS.
>
> *(Hibbeler §11.1, pp. 581–582)*

Work is a **scalar** with a sign: positive when the force component and the displacement share the same sense ($0^\circ \le \theta < 90^\circ$), negative when they oppose ($90^\circ < \theta \le 180^\circ$), and zero when $\mathbf{F} \perp d\mathbf{r}$ ($\theta = 90^\circ$) *(Hibbeler p. 582)*. Although work and moment of a force share the unit combination $\text{N}\cdot\text{m}$ or $\text{ft}\cdot\text{lb}$, a moment is a vector whereas work is a scalar; to keep them distinct in FPS units, moments are commonly written $\text{lb}\cdot\text{ft}$ while work is written $\text{ft}\cdot\text{lb}$.

> [!info] Work of a Couple Moment
> A couple moment $\mathbf{M}$ (magnitude $M = Fr$) acting on a rigid body does differential work **$dU$** when the body rotates through a differential angle $d\theta$ in the plane of the couple.
>
> During a general planar displacement $d\mathbf{r}_B = d\mathbf{r}_A + d\mathbf{r}'$, the translation $d\mathbf{r}_A$ moves both forces $\mathbf{F}$ and $-\mathbf{F}$ equally, so their translational works cancel; only the relative rotation $dr' = r\,d\theta$ produces net work $F(r\,d\theta) = M\,d\theta$.
>
> Formula: $dU = M\,d\theta$
>
> Units: $\text{J}$ in SI ($M$ in $\text{N}\cdot\text{m}$, $d\theta$ in $\text{rad}$); $\text{ft}\cdot\text{lb}$ in FPS ($M$ in $\text{lb}\cdot\text{ft}$, $d\theta$ in $\text{rad}$).
>
> *(Hibbeler §11.1, p. 582)*

> [!tip] Quick fact
> - Work is a scalar; positive work occurs when force and displacement (or couple moment and rotation) have the same sense, and negative work occurs when they oppose *(Hibbeler pp. 582–585)*.
> - Always insert angular displacements $d\theta$ and $\delta\theta$ in **radians**, never degrees, so $M\,\delta\theta$ carries units of energy ($\text{N}\cdot\text{m} = \text{J}$ or $\text{ft}\cdot\text{lb}$).

### 1.2 Virtual displacements and the principle of virtual work

> [!info] Virtual Displacement and Virtual Work
> A **virtual displacement** ($\delta\mathbf{r}$) or **virtual rotation** ($\delta\theta$) is an imaginary, infinitesimal, geometrically admissible movement assumed to occur while the body is in static equilibrium. It does not happen in reality and takes zero elapsed time.
>
> Formula: $\delta U = F\cos\theta\,\delta r = \mathbf{F}\cdot\delta\mathbf{r}$ (force); $\delta U = M\,\delta\theta$ (couple moment)
>
> *(Hibbeler §11.1, p. 583)*

> [!info] Principle of Virtual Work
> If a particle, rigid body, or system of connected rigid bodies is in static equilibrium, the algebraic sum of the virtual work done by all external active and reactive forces and couple moments is zero for **any** geometrically compatible virtual displacement.
>
> Formula: $\delta U = 0$
>
> *(Hibbeler §11.2, p. 583)*

![[stat-8-01.png|480]]
*Virtual work of a force and couple moment, and virtual rotation of a simply supported beam about pin B; redrawn from Hibbeler Figures 11–1, 11–2, and 11–4 (pp. 582, 584).*

Consider a ball of weight $W$ resting on a floor under normal force $N$ *(Hibbeler Fig. 11–3, p. 583)*. If the ball is given a downward virtual displacement $\delta y$, the total virtual work is $\delta U = W\,\delta y - N\,\delta y = (W - N)\,\delta y = 0$. Because $\delta y \ne 0$, equilibrium requires $N = W$.

For a single rigid body in planar equilibrium, three independent virtual movements (translations $\delta x, \delta y$ and rotation $\delta\theta$ about an arbitrary point $O$) yield $\sum F_x = 0$, $\sum F_y = 0$, and $\sum M_O = 0$ *(Hibbeler §11.2, p. 584)*. **Internal forces inside a rigid body do zero net virtual work** because the body does not deform and every internal action-reaction pair consists of equal, opposite, collinear forces undergoing identical virtual displacement. Similarly, **support reactions at fixed pins and smooth guides do zero virtual work** when the virtual displacement respects the physical constraints:
- Fixed pin reactions ($B_x, B_y$): zero displacement at the pin ($\delta r_B = 0 \implies \delta U = 0$).
- Smooth roller or collar normal reactions ($N$): displacement occurs parallel to the guide surface, perpendicular to $N$ ($\cos 90^\circ = 0 \implies \delta U = 0$).
- Frictionless internal pin reactions: equal and opposite forces on connected links undergo the same pin displacement and cancel in the system sum.

For a single rigid body, $\delta U = 0$ offers no shortcut over $\sum M_B = 0$, because the common factor $\delta\theta$ cancels out to leave the exact moment equation.

> [!example] Worked Example 1. Simply Supported Beam Reaction by Virtual Work *(Hibbeler §11.2, p. 584; numerical values added)*
> A uniform rigid beam $AB$ of span $L = 6.0\text{ m}$ rests on a roller at $A$ and a pin at $B$, and carries a vertical downward load $P = 12.0\text{ kN}$ at its midpoint. Using the principle of virtual work, find the vertical reaction $A_y$ at roller $A$.
>
> **Basis.** Neglect the beam weight; give the rigid beam a virtual clockwise rotation $\delta\theta$ about the fixed pin $B$ consistent with the pin constraint ($\delta x_B = \delta y_B = 0$), while releasing roller $A$ to move upward.
>
> **Step 1. Virtual displacements of active forces**
> At roller $A$ (distance $L$ from $B$), the upward virtual displacement is
> $$\delta y_A = L\,\delta\theta = (6.0\text{ m})\,\delta\theta$$
> At the midpoint load $P$ (distance $L/2$ from $B$), the upward virtual displacement is
> $$\delta y' = \frac{L}{2}\,\delta\theta = (3.0\text{ m})\,\delta\theta$$
> Fixed reactions $B_x$ and $B_y$ undergo zero displacement and do zero virtual work.
>
> **Step 2. Virtual-work equation**
> Reaction $A_y$ acts upward (same sense as $\delta y_A$), while load $P$ acts downward (opposite to $\delta y'$). Setting $\delta U = 0$:
> $$\delta U = A_y\,\delta y_A - P\,\delta y' = 0$$
> $$A_y(6.0\text{ m})\,\delta\theta - (12.0\text{ kN})(3.0\text{ m})\,\delta\theta = 0$$
>
> **Step 3. Factor out $\delta\theta \ne 0$ and solve for $A_y$**
> $$(6.0 A_y - 36.0\text{ kN})\,\delta\theta = 0 \implies A_y = \frac{36.0\text{ kN}}{6.0} = 6.00\text{ kN}$$
>
> > [!success] Answer
> > $A_y = 6.00\text{ kN}$ upward (identical to $\sum M_B = 0$).

---

## 2. Virtual work for connected rigid-body systems

The virtual-work method saves substantial algebra on **multi-link mechanisms** because internal pin reactions and non-working external reactions never enter the equation, eliminating the need to draw separate free-body diagrams for each link *(Hibbeler §11.3, p. 585)*.

### 2.1 Single-Degree-of-Freedom Systems

> [!info] Degree of Freedom (DOF)
> The number of **degrees of freedom** of a mechanism is the minimum number of independent generalized coordinates ($q_1, q_2, \dots$) required to specify the geometric position of every member in the system uniquely.
>
> For a **single-degree-of-freedom (1-DOF) system**, one coordinate $q$ (typically an angle $\theta$ or a linear distance $x$) fixes the location of every force and couple moment.
>
> *(Hibbeler §11.3, p. 585)*

> [!tip] Quick fact
> - Only **active forces** (weights, external loads, spring forces) and **external couple moments** that displace along their lines of action appear in $\delta U = 0$; frictionless pin joints and rigid internal links cancel automatically *(Hibbeler pp. 584–585)*.
> - The method used here is the **method of virtual displacements** (assume a virtual $\delta q$ to find a real force or equilibrium angle), distinct from the **method of virtual forces** used in Mechanics of Materials to find structural deflections *(Hibbeler footnote, p. 585)*.

### 2.2 Four-Step Procedure for 1-DOF Mechanisms

Follow Hibbeler's coordinate-differentiation method strictly so signs never depend on guesswork *(Hibbeler §11.3, p. 586)*:

1. **System Free-Body Diagram and Generalized Coordinate:** Draw the FBD of the **entire assembled mechanism** (do not dismember links). Identify the independent coordinate $q$ (usually $\theta$) and sketch a dashed displaced configuration corresponding to a **positive** increment $+\delta q$.
2. **Position Coordinates from a Fixed Origin:** Establish a fixed origin (typically at a fixed pin support) and define position coordinates $s_i$ locating every force that does work. Orient each $s_i$ **parallel to the line of action** of its force, and define the positive sense of $s_i$ clearly.
3. **Differentiate Position Relations:** Express each $s_i$ in terms of $q$ using trigonometry, then differentiate to obtain $\delta s_i = (ds_i/dq)\,\delta q$. Keep the algebraic sign produced by differentiation (for example, $\delta(\cos\theta) = -\sin\theta\,\delta\theta$).
4. **Virtual-Work Equation:** Write $\delta U = \sum F_i\,\delta s_i + \sum M_j\,\delta\theta_j = 0$, where $+F_i\,\delta s_i$ is used if $\mathbf{F}_i$ points in the $+s_i$ direction and $-F_i\,\delta s_i$ is used if $\mathbf{F}_i$ opposes $+s_i$. Substitute $\delta s_i(q)\,\delta q$, factor out $\delta q \ne 0$, and solve for the unknown force, couple moment, or angle $q$.

![[stat-8-02.png|480]]
*Position coordinates and virtual displacements for (a) the two-member linkage in Example 11.1 and (b) the scissors linkage in Example 11.2; redrawn from Hibbeler Figures 11–6 and 11–7 (pp. 587–588).*

> [!note] Sign Consistency Check
> Writing $\delta U$ in terms of positive coordinate increments ($+F_i\,\delta s_i$ when $\mathbf{F}_i$ aligns with $+s_i$) and letting calculus supply the negative sign on $\delta s_i$ prevents double-negation errors. If a coordinate $x_B = 2\cos\theta$ decreases as $\theta$ increases, $\delta x_B = -2\sin\theta\,\delta\theta$ automatically supplies the minus sign when $F$ points in the $+x_B$ direction.

### 2.3 Worked examples on connected linkages

> [!example] Worked Example 2. Two-Member Linkage Equilibrium Angle *(Hibbeler Example 11.1, p. 587)*
> Determine the angle $\theta$ for equilibrium of the two-member linkage shown in Figure (a) above. Each uniform link $DC$ and $CB$ has a length of $1\text{ m}$ and a mass of $10\text{ kg}$, and a horizontal force $F = 25\text{ N}$ pulls pin $B$ to the right.
>
> **Basis.** Pin $D$ is fixed; roller $B$ slides on a smooth horizontal guide; $g = 9.81\text{ m/s}^2$; neglect friction.
>
> **Step 1. Active weights and generalized coordinate**
> Each link weight is:
> $$W = mg = (10\text{ kg})(9.81\text{ m/s}^2) = 98.1\text{ N}$$
> Let $\theta$ (measured clockwise downward from horizontal $DB$ to link $DC$) be the single generalized coordinate $q = \theta$. Under a positive virtual increase $+\delta\theta$, only the two weights $W$ and force $F$ do work ($D_x, D_y$ do not move; $B_y$ is perpendicular to the horizontal guide).
>
> **Step 2. Position coordinates and virtual displacements**
> Place the origin at fixed pin $D$, with $x_B$ measured positively to the right and $y_w$ (locating both link centers of gravity) measured positively downward:
> $$x_B = 2(1\text{ m})\cos\theta = 2\cos\theta\text{ m} \implies \delta x_B = -2\sin\theta\,\delta\theta\text{ m}$$
> $$y_w = \frac{1}{2}(1\text{ m})\sin\theta = 0.5\sin\theta\text{ m} \implies \delta y_w = 0.5\cos\theta\,\delta\theta\text{ m}$$
>
> **Step 3. Virtual-work equation**
> Both $W$ (downward, along $+y_w$) and $F$ (rightward, along $+x_B$) act in the positive direction of their respective coordinates:
> $$\delta U = W\,\delta y_w + W\,\delta y_w + F\,\delta x_B = 0$$
> $$(98.1\text{ N})(0.5\cos\theta\,\delta\theta\text{ m}) + (98.1\text{ N})(0.5\cos\theta\,\delta\theta\text{ m}) + (25\text{ N})(-2\sin\theta\,\delta\theta\text{ m}) = 0$$
> $$(98.1\cos\theta - 50\sin\theta)\,\delta\theta = 0$$
>
> **Step 4. Solve for $\theta$ ($\delta\theta \ne 0$)**
> $$\tan\theta = \frac{98.1\text{ N}}{50\text{ N}} = 1.9620 \implies \theta = \tan^{-1}(1.9620) = 62.99^\circ \approx 63.0^\circ$$
>
> > [!success] Answer
> > $\theta = 63.0^\circ$ (verified: $98.1\cos 62.99^\circ - 50\sin 62.99^\circ = 0$).

> [!example] Worked Example 3. Scissors Linkage with a Linear Spring *(Hibbeler Example 11.2, p. 588)*
> Determine the required horizontal force $P$ needed to maintain equilibrium of the scissors linkage in Figure (b) above when $\theta = 60^\circ$. Each link half-segment has length $0.3\text{ m}$, the spring has stiffness $k = 5\text{ kN/m}$ and is unstretched when $\theta = 30^\circ$, and link masses are negligible.
>
> **Basis.** Pin $A$ is fixed; collar $G$ slides smoothly on the vertical shaft ($G_x$ is perpendicular to motion); link segments are $AC = GE = 0.6\text{ m}$ and $CD = ED = 0.3\text{ m}$.
>
> **Step 1. Spring force at arbitrary angle $\theta$**
> Measuring horizontally rightward from the vertical shaft at $A$, pin $B$ is at $x_B = (0.3\text{ m})\sin\theta$. At the unstretched angle $\theta_0 = 30^\circ$, $x_{B,0} = (0.3\text{ m})\sin 30^\circ = 0.15\text{ m}$. Thus the spring stretch is:
> $$s = x_B - x_{B,0} = (0.3\text{ m})(\sin\theta - \sin 30^\circ)$$
> $$F_s = ks = (5000\text{ N/m})(0.3\text{ m})(\sin\theta - 0.5) = (1500\sin\theta - 750)\text{ N}$$
> At $\theta = 60^\circ$:
> $$s = (0.3\text{ m})(\sin 60^\circ - 0.5) = (0.3\text{ m})(0.86603 - 0.5) = 0.10981\text{ m}$$
> $$F_s = (5000\text{ N/m})(0.10981\text{ m}) = 549.04\text{ N}$$
>
> **Step 2. Position coordinates and virtual displacements**
> Measured rightward from the vertical shaft:
> $$x_B = (0.3\text{ m})\sin\theta \implies \delta x_B = (0.3\text{ m})\cos\theta\,\delta\theta$$
> $$x_D = 3(0.3\text{ m})\sin\theta = (0.9\text{ m})\sin\theta \implies \delta x_D = (0.9\text{ m})\cos\theta\,\delta\theta$$
>
> **Step 3. Virtual-work equation**
> Force $P$ acts rightward (same sense as $+x_D$), while spring force $F_s$ pulls leftward on pin $B$ (opposite to $+x_B$):
> $$\delta U = -F_s\,\delta x_B + P\,\delta x_D = 0$$
> $$-F_s(0.3\text{ m}\cos\theta\,\delta\theta) + P(0.9\text{ m}\cos\theta\,\delta\theta) = 0$$
> Factoring out $\cos\theta\,\delta\theta \ne 0$ (for $\theta \ne 90^\circ$):
> $$-0.3 F_s + 0.9 P = 0 \implies P = \frac{F_s}{3} = \frac{549.04\text{ N}}{3} = 183.01\text{ N}$$
>
> > [!success] Answer
> > $P = 183\text{ N}$ (exact: $183.0\text{ N}$).

> [!example] Worked Example 4. Four-Bar Parallel Linkage with Couple Moment *(Hibbeler Example 11.3, p. 589)*
> A box of mass $10\text{ kg}$ rests on a horizontal tray supported by two parallel equal links $AB$ and $CD$, each $0.45\text{ m}$ long and inclined at $\theta = 60^\circ$ to the horizontal. Determine the counterclockwise couple moment $M$ applied to link $AB$ needed to maintain equilibrium when $\theta = 60^\circ$. Neglect the mass of the links and tray.
>
> **Basis.** Pins $B$ and $D$ are fixed; $AB$ and $CD$ form a parallelogram ($AB = CD = 0.45\text{ m}$), so the tray translates without rotating; $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Weight and generalized coordinate**
> $$W = mg = (10\text{ kg})(9.81\text{ m/s}^2) = 98.1\text{ N}$$
> Take $\theta$ (measured counterclockwise from the horizontal at fixed pin $B$) as the generalized coordinate, so $+\delta\theta$ is counterclockwise (same sense as $M$).
>
> **Step 2. Elevation coordinate of the box**
> Measuring $y_E$ positively upward from the fixed pin line $BD$, with constant tray-to-center-of-gravity offset $b$:
> $$y_E = (0.45\text{ m})\sin\theta + b \implies \delta y_E = (0.45\text{ m})\cos\theta\,\delta\theta$$
>
> **Step 3. Virtual-work equation**
> Couple $M$ acts in the $+\delta\theta$ sense (positive work $+M\,\delta\theta$), while weight $W$ acts downward (opposite to $+y_E$, negative work $-W\,\delta y_E$):
> $$\delta U = M\,\delta\theta - W\,\delta y_E = 0$$
> $$M\,\delta\theta - (98.1\text{ N})(0.45\text{ m})\cos\theta\,\delta\theta = 0$$
> $$(M - 44.145\cos\theta\text{ N}\cdot\text{m})\,\delta\theta = 0$$
>
> **Step 4. Evaluate at $\theta = 60^\circ$**
> $$M = (44.145\text{ N}\cdot\text{m})\cos 60^\circ = (44.145\text{ N}\cdot\text{m})(0.5) = 22.07\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > $M = 22.1\text{ N}\cdot\text{m}$ counterclockwise.

> [!example] Worked Example 5. Spring-Supported V-Linkage (Numerical Root Finding) *(Hibbeler Example 11.4, p. 590)*
> Two symmetrical rods $AB$ and $CB$ (each $2\text{ ft}$ long, pinned at $B$, with $A$ pinned to a fixed wall and $C$ resting on a horizontal roller support at the same elevation as $A$) support a $50\text{-lb}$ cylinder suspended from $B$. A horizontal spring of stiffness $k = 200\text{ lb/ft}$ connects midpoints $D$ and $E$ ($AD = CE = 1\text{ ft}$). The spring has an unstretched length of $2\text{ ft}$ when $\theta = 0^\circ$ (both rods horizontal). Neglecting rod weights, find the equilibrium angle $\theta$.
>
> **Basis.** Symmetry maintains equal angles $\theta$ (measured downward from horizontal $AC$) at $A$ and $C$. Pin $A$ is fixed; roller $C$ moves horizontally without friction.
>
> **Step 1. Spring force as a function of $\theta$**
> At angle $\theta$, the horizontal distance between $A$ and $C$ is $4\cos\theta\text{ ft}$, and the spring length $DE$ is $2(1\text{ ft})\cos\theta = 2\cos\theta\text{ ft}$. Because the spring is compressed from its unstretched length of $2\text{ ft}$:
> $$s = 2\text{ ft} - 2\cos\theta\text{ ft} = 2(1 - \cos\theta)\text{ ft}$$
> $$F_s = ks = (200\text{ lb/ft})[2(1 - \cos\theta)\text{ ft}] = (400 - 400\cos\theta)\text{ lb}$$
> Because the spring is in compression, it pushes **leftward** on $D$ and **rightward** on $E$.
>
> **Step 2. Position coordinates from fixed pin $A$**
> Take $+x$ rightward and $+y$ downward from $A$:
> $$x_D = (1\text{ ft})\cos\theta \implies \delta x_D = -\sin\theta\,\delta\theta\text{ ft}$$
> $$x_E = (3\text{ ft})\cos\theta \implies \delta x_E = -3\sin\theta\,\delta\theta\text{ ft}$$
> $$y_B = (2\text{ ft})\sin\theta \implies \delta y_B = 2\cos\theta\,\delta\theta\text{ ft}$$
>
> **Step 3. Virtual-work equation**
> Force $F_s$ on $E$ acts in $+x$, the $50\text{-lb}$ weight at $B$ acts in $+y$, and $F_s$ on $D$ acts in $-x$:
> $$\delta U = F_s\,\delta x_E + (50\text{ lb})\,\delta y_B - F_s\,\delta x_D = 0$$
> $$(400 - 400\cos\theta)(-3\sin\theta\,\delta\theta) + 50(2\cos\theta\,\delta\theta) - (400 - 400\cos\theta)(-\sin\theta\,\delta\theta) = 0$$
> Factoring $\delta\theta \ne 0$ and combining the spring terms ($\delta x_E - \delta x_D = -2\sin\theta\,\delta\theta$, which equals the change in spring length):
> $$(400 - 400\cos\theta)(-2\sin\theta) + 100\cos\theta = 0$$
> $$800\sin\theta\cos\theta - 800\sin\theta + 100\cos\theta = 0$$
>
> **Step 4. Solve the transcendental equation**
> Testing values around $35^\circ$:
> - At $\theta = 34.8^\circ$: $800\sin 34.8^\circ\cos 34.8^\circ - 800\sin 34.8^\circ + 100\cos 34.8^\circ = -0.71\text{ lb}\cdot\text{ft}$.
> - At $\theta = 34.9^\circ$: $800\sin 34.9^\circ\cos 34.9^\circ - 800\sin 34.9^\circ + 100\cos 34.9^\circ = +0.46\text{ lb}\cdot\text{ft}$.
> Linear interpolation gives $\theta \approx 34.86^\circ$.
>
> > [!success] Answer
> > $\theta = 34.9^\circ$ (verified to $34.86^\circ$ with residual $0$).

> [!example] Worked Example 6. Punch Press Slider-Crank Force *(Hibbeler Problem 11–5, p. 593)*
> A punch press consists of a flywheel crank $OB$ of radius $r = 200\text{ mm} = 0.200\text{ m}$, a connecting rod $AB$ of length $L = 600\text{ mm} = 0.600\text{ m}$, and a horizontally guided ram $R$ at pin $A$. A **clockwise** torque $M = 75\text{ N}\cdot\text{m}$ acts on the flywheel. Using virtual work, determine the leftward horizontal compressive force $F$ exerted on ram $R$ required to hold the mechanism in equilibrium at crank angle $\theta = 60^\circ$ (measured counterclockwise from the horizontal axis $OA$).
>
> **Basis.** Crank center $O$ is fixed; ram $R$ slides without friction along the horizontal axis through $O$; neglect member weights.
>
> **Step 1. Position of ram $A$ along $+x$ (rightward from $O$)**
> Let $\phi$ be the acute angle of connecting rod $AB$ with the horizontal. Since $B$ sits at height $r\sin\theta = L\sin\phi$:
> $$\cos\phi = \sqrt{1 - \left(\frac{r}{L}\right)^2\sin^2\theta} = \frac{1}{L}\sqrt{L^2 - r^2\sin^2\theta}$$
> The horizontal position of ram pin $A$ is:
> $$x_A = r\cos\theta + L\cos\phi = r\cos\theta + \sqrt{L^2 - r^2\sin^2\theta}$$
>
> **Step 2. Differentiate to find $\delta x_A$ for positive counterclockwise $\delta\theta$**
> $$\delta x_A = \left(-r\sin\theta - \frac{r^2\sin\theta\cos\theta}{\sqrt{L^2 - r^2\sin^2\theta}}\right)\delta\theta$$
> Evaluate the bracket at $r = 0.200\text{ m}$, $L = 0.600\text{ m}$, $\theta = 60^\circ$:
> $$\sqrt{L^2 - r^2\sin^2\theta} = \sqrt{(0.600\text{ m})^2 - (0.200\text{ m})^2\sin^2 60^\circ} = \sqrt{0.360 - 0.030} = \sqrt{0.330}\text{ m} = 0.57446\text{ m}$$
> $$\frac{dx_A}{d\theta} = -(0.200\text{ m})\sin 60^\circ - \frac{(0.200\text{ m})^2\sin 60^\circ\cos 60^\circ}{0.57446\text{ m}} = -0.17321\text{ m} - 0.03015\text{ m} = -0.20336\text{ m/rad}$$
>
> **Step 3. Virtual-work equation**
> Torque $M$ acts clockwise (opposite to $+\delta\theta$, so $-M\,\delta\theta$) and force $F$ acts leftward (opposite to $+x_A$, so $-F\,\delta x_A$):
> $$\delta U = -M\,\delta\theta - F\,\delta x_A = 0$$
> $$-(75\text{ N}\cdot\text{m})\,\delta\theta - F(-0.20336\text{ m/rad})\,\delta\theta = 0$$
> $$F = \frac{75\text{ N}\cdot\text{m}}{0.20336\text{ m}} = 368.81\text{ N}$$
>
> > [!success] Answer
> > $F = 369\text{ N}$ (exact: $368.8\text{ N}$).

> [!example] Worked Example 7. Scissors Jack Screw Force *(Hibbeler Problem 11–2, p. 592; numerical board case added)*
> A scissors jack supports a vertical downward load $P$ at its top platform and uses four identical links of length $L$, arranged in two stacked X-tiers (lower tier $A$-$B$ to mid-pins, upper tier mid-pins to $C$-$D$). Pins $A$ and $C$ are aligned vertically above one another, while pins $B$ and $D$ move horizontally. Each link makes angle $\theta$ with the horizontal. Find (a) the axial tensile force $F_{\text{screw}}$ in the horizontal screw $AB$ in terms of $P$ and $\theta$, and (b) its value when $P = 4.0\text{ kN}$ and $\theta = 30^\circ$.
>
> **Basis.** Pin $A$ is fixed; pin $C$ moves vertically along the centerline above $A$; each tier has vertical height $L\sin\theta$, so total jack height is $2L\sin\theta$.
>
> **Step 1. Position coordinates from fixed pin $A$**
> Take $+x$ rightward along screw $AB$ and $+y$ upward from $A$ to $C$:
> $$x_B = L\cos\theta \implies \delta x_B = -L\sin\theta\,\delta\theta$$
> $$y_C = 2L\sin\theta \implies \delta y_C = 2L\cos\theta\,\delta\theta$$
>
> **Step 2. Virtual-work equation**
> Screw tension $F_{\text{screw}}$ pulls pin $B$ toward $A$ (in the $-x$ direction, opposite to $+x_B$), and load $P$ acts downward at $C$ (in the $-y$ direction, opposite to $+y_C$):
> $$\delta U = -F_{\text{screw}}\,\delta x_B - P\,\delta y_C = 0$$
> $$-F_{\text{screw}}(-L\sin\theta\,\delta\theta) - P(2L\cos\theta\,\delta\theta) = 0$$
> Factoring $L\,\delta\theta \ne 0$:
> $$F_{\text{screw}}\sin\theta = 2P\cos\theta \implies F_{\text{screw}} = 2P\cot\theta$$
>
> **Step 3. Numerical substitution ($P = 4.0\text{ kN}$, $\theta = 30^\circ$)**
> $$F_{\text{screw}} = 2(4.0\text{ kN})\cot 30^\circ = (8.0\text{ kN})(1.73205) = 13.86\text{ kN}$$
>
> > [!success] Answer
> > (a) $F_{\text{screw}} = 2P\cot\theta$; (b) $F_{\text{screw}} = 13.86\text{ kN}$.

---

## 3. Conservative forces and potential energy

When all active forces acting on a frictionless 1-DOF system are **conservative**, differentiating a single scalar potential-energy function $V(q)$ replaces the coordinate-by-coordinate virtual-work setup and prepares the stability test directly *(Hibbeler §§11.4–11.6, pp. 597–600)*.

### 3.1 Conservative vs. Non-Conservative Forces

> [!info] Conservative Force
> A force is **conservative** if the work it performs in moving a body between two positions depends **only on the initial and final positions** and is completely independent of the path taken between them.
>
> The two conservative forces encountered in rigid-body statics are **weight** ($W$) and **linearly elastic spring force** ($F_s = ks$). Dry **friction** is **non-conservative** because its work depends on the total path length traveled and dissipates mechanical energy as heat.
>
> *(Hibbeler §11.4, pp. 597–598)*

Integrating the differential work $dU = \mathbf{F}\cdot d\mathbf{r}$ confirms path independence for weight and springs *(Hibbeler §11.4, p. 597)*:
- **Weight:** Lifting a weight $W$ along any curved path through vertical rise $h$ gives $U = -\int_0^h W\,dy = -Wh$, independent of horizontal travel.
- **Elastic spring:** Displacing a linear spring of stiffness $k$ from deformation $s_1$ to $s_2$ (measured from the unstretched length) gives $U = -\int_{s_1}^{s_2} ks\,ds = -\left(\frac{1}{2}ks_2^2 - \frac{1}{2}ks_1^2\right)$.

### 3.2 Gravitational and elastic potential energy

> [!info] Gravitational Potential Energy
> Relative to an arbitrary fixed horizontal reference plane (**datum**, where $y = 0$ and $V_g = 0$), the **gravitational potential energy** $V_g$ of a body of weight $W$ whose center of gravity is at vertical coordinate $y$ (measured **positive upward**) is:
>
> Formula: $V_g = Wy$ (or $mgy$)
>
> Units: $\text{J}$ ($\text{N}\cdot\text{m}$) in SI; $\text{ft}\cdot\text{lb}$ in FPS.
>
> *(Hibbeler §11.5, p. 598)*

> [!info] Elastic Potential Energy
> When a linearly elastic spring of stiffness $k$ is either stretched ($s > 0$) or compressed ($s < 0$) by amount $s$ from its unstretched configuration (the spring datum $s = 0$), the **elastic potential energy** stored in the spring is:
>
> Formula: $V_e = \frac{1}{2}ks^2$
>
> Units: $\text{J}$ ($k$ in $\text{N/m}$, $s$ in $\text{m}$) in SI; $\text{ft}\cdot\text{lb}$ ($k$ in $\text{lb/ft}$, $s$ in $\text{ft}$) in FPS.
>
> *(Hibbeler §11.5, p. 598)*

![[stat-8-03.png|480]]
*Gravitational potential energy sign relative to a fixed horizontal datum (a), and elastic potential energy parabola $V_e = \frac{1}{2}ks^2$ showing $V_e \ge 0$ for both compression and tension (b); redrawn from Hibbeler Figures 11–12 and 11–13 (p. 598).*

> [!tip] Quick fact
> - $V_g = Wy$ can be **positive, zero, or negative** depending on whether the weight sits above, on, or below the datum, whereas $V_e = \frac{1}{2}ks^2$ is **always positive or zero** for both tension and compression *(Hibbeler p. 598, p. 602)*.
> - Moving the gravitational datum vertically only adds a constant to $V(q)$, which vanishes upon differentiation ($dV/dq = 0$) *(Hibbeler footnote, p. 603)*.

### 3.3 Potential function and equilibrium criterion

For a system subject only to gravity and linear springs, the total **potential function** is the scalar sum *(Hibbeler §11.5, p. 599)*:
$$V(q) = V_g(q) + V_e(q)$$
Moving from $q_1$ to $q_2$ changes the work of all conservative forces according to $U_{1\text{–}2} = V(q_1) - V(q_2)$. For an infinitesimal virtual displacement $\delta q$, the virtual work of conservative forces is $\delta U = -\delta V = -(dV/dq)\,\delta q$. Applying $\delta U = 0$ with $\delta q \ne 0$ gives the **potential-energy criterion for equilibrium** *(Hibbeler §11.6, p. 600)*:

> [!info] Potential-Energy Criterion for Equilibrium
> A frictionless 1-DOF system under conservative forces is in static equilibrium at coordinate $q_{\text{eq}}$ if and only if the first derivative of its potential function $V(q)$ is zero at $q_{\text{eq}}$:
>
> Formula: $\frac{dV}{dq} = 0$
>
> *(Hibbeler §11.6, Eq. 11–9, p. 600)*

For example, a block of weight $W$ hanging at distance $y$ below a datum located at the spring's unstretched end has $V(y) = -Wy + \frac{1}{2}ky^2$. Setting $dV/dy = -W + ky = 0$ gives $y_{\text{eq}} = W/k$ and matches $\sum F_y = 0$ *(Hibbeler p. 600)*.

If an **external non-conservative force or couple** (such as an applied constant force $P$ or moment $M$ with no spring) acts alongside conservative forces, you may either use the direct virtual-work equation $\delta U = -\delta V + \delta U_{\text{nc}} = 0$ or assign a linear potential $-Ps$ (or $-M\theta$) only when $P$ or $M$ stays constant in magnitude and direction.

---

## 4. Stability of equilibrium configuration

Once $dV/dq = 0$ identifies one or more equilibrium positions $q_{\text{eq}}$, the curvature of $V(q)$ reveals whether the system returns to $q_{\text{eq}}$ or departs from it after a small disturbance *(Hibbeler §11.7, pp. 601–603)*.

### 4.1 Physical classification of equilibrium states

Consider a circular disk pinned at three different points relative to its center of gravity $G$ *(Hibbeler Fig. 11–15, p. 601)*:
1. **Stable equilibrium** (pin above $G$): Giving the disk a small rotation raises $G$ and increases $V$. Gravity pulls $G$ back down toward the lowest point, so the disk tends to **return** to its original position.
2. **Neutral equilibrium** (pin at $G$): Rotating the disk leaves the height of $G$ unchanged, so $V$ remains **constant**. The disk neither returns nor runs away; it stays in equilibrium at every displaced angle.
3. **Unstable equilibrium** (pin below $G$): Any small rotation lowers $G$ and decreases $V$. Gravity accelerates $G$ further downward, so the disk **moves away** from the upright equilibrium position.

### 4.2 Derivative tests for stability

> [!info] Stability Criteria for a 1-DOF Conservative System
> At an equilibrium configuration $q = q_{\text{eq}}$ satisfying $dV/dq = 0$:
>
> 1. **Stable equilibrium:** $\dfrac{d^2V}{dq^2} > 0$ (potential energy $V$ is a local **minimum**).
> 2. **Unstable equilibrium:** $\dfrac{d^2V}{dq^2} < 0$ (potential energy $V$ is a local **maximum**).
> 3. **Inconclusive second derivative ($\dfrac{d^2V}{dq^2} = 0$):** Evaluate higher derivatives $d^nV/dq^n$ at $q_{\text{eq}}$ until the first nonzero derivative of order $n$ is found:
>    - If $n$ is **even** and $V^{(n)}(q_{\text{eq}}) > 0$, equilibrium is **stable** (local minimum).
>    - If $n$ is **odd**, or $n$ is **even** and $V^{(n)}(q_{\text{eq}}) < 0$, equilibrium is **unstable**.
>    - If **all** derivatives vanish ($V(q) = \text{constant}$ in a neighborhood of $q_{\text{eq}}$), equilibrium is **neutral**.
>
> *(Hibbeler §11.7, Eqs. 11–10 to 11–12, p. 602)*

![[stat-8-04.png|480]]
*Second-derivative stability classification and higher-order rules (a), and computed potential-energy curve $V(\theta)$ for Example 11.5 showing the unstable maximum at $\theta = 0^\circ$ and the stable minimum at $\theta = 53.8^\circ$ (b); based on Hibbeler Figures 11–16 and 11–17 (pp. 602, 604).*

> [!tip] Quick fact
> - Think of a ball on a surface shaped like $V(q)$: **valley ($V'' > 0$) = stable**, **hilltop ($V'' < 0$) = unstable**, **flat shelf ($V = \text{const}$) = neutral** *(Hibbeler p. 602)*.
> - Do **not** declare equilibrium neutral just because $d^2V/dq^2 = 0$; test higher derivatives ($d^3V/dq^3, d^4V/dq^4, \dots$) first *(Hibbeler p. 602)*.

### 4.3 Worked examples on potential energy and stability

> [!example] Worked Example 8. Uniform Link with Spring: Equilibrium and Stability *(Hibbeler Example 11.5, p. 604)*
> A uniform slender link $AB$ of length $l = 0.6\text{ m}$ and mass $m = 10\text{ kg}$ has rollers at $A$ (vertical wall) and $B$ (horizontal floor), and is inclined at angle $\theta$ to the vertical wall. A vertical spring of stiffness $k = 200\text{ N/m}$ attached to $A$ is unstretched when $\theta = 0^\circ$ (link standing vertically along the wall). Determine all equilibrium angles $\theta \in [0^\circ, 90^\circ]$ and classify the stability of each.
>
> **Basis.** Place the horizontal datum along the floor at $B$; neglect friction and roller mass; $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Potential function $V(\theta)$**
> Link weight is $W = mg = (10\text{ kg})(9.81\text{ m/s}^2) = 98.1\text{ N}$.
> At arbitrary angle $\theta$, the height of $A$ above the floor is $l\cos\theta$, so the spring stretch is $s = l - l\cos\theta = l(1 - \cos\theta)$. The height of the link's center of gravity above the datum is $y = (l/2)\cos\theta$. Thus:
> $$V(\theta) = V_e + V_g = \frac{1}{2}kl^2(1 - \cos\theta)^2 + W\left(\frac{l}{2}\cos\theta\right)$$
>
> **Step 2. Equilibrium positions ($dV/d\theta = 0$)**
> $$\frac{dV}{d\theta} = kl^2(1 - \cos\theta)\sin\theta - \frac{Wl}{2}\sin\theta = l\left[kl(1 - \cos\theta) - \frac{W}{2}\right]\sin\theta = 0$$
> This vanishes when either:
> 1. $\sin\theta = 0 \implies \theta_1 = 0^\circ$, or
> 2. $kl(1 - \cos\theta) = \dfrac{W}{2} \implies \cos\theta_2 = 1 - \dfrac{W}{2kl} = 1 - \dfrac{98.1\text{ N}}{2(200\text{ N/m})(0.6\text{ m})} = 1 - 0.40875 = 0.59125$
> $$\theta_2 = \cos^{-1}(0.59125) = 53.75^\circ \approx 53.8^\circ$$
>
> **Step 3. Stability via $d^2V/d\theta^2$**
> Differentiating $dV/d\theta$ with respect to $\theta$ (using $\cos^2\theta - \sin^2\theta = \cos 2\theta$):
> $$\frac{d^2V}{d\theta^2} = kl^2(1 - \cos\theta)\cos\theta + kl^2\sin^2\theta - \frac{Wl}{2}\cos\theta = kl^2(\cos\theta - \cos 2\theta) - \frac{Wl}{2}\cos\theta$$
> Evaluate at $\theta_1 = 0^\circ$:
> $$\left.\frac{d^2V}{d\theta^2}\right|_{\theta = 0^\circ} = (200\text{ N/m})(0.6\text{ m})^2(\cos 0^\circ - \cos 0^\circ) - \frac{(98.1\text{ N})(0.6\text{ m})}{2}\cos 0^\circ = -29.43\text{ J/rad}^2 < 0$$
> Evaluate at $\theta_2 = 53.754^\circ$ (rounded $53.8^\circ$ gives $46.9\text{ J/rad}^2$):
> $$\left.\frac{d^2V}{d\theta^2}\right|_{\theta = 53.75^\circ} = (200\text{ N/m})(0.6\text{ m})^2(\cos 53.75^\circ - \cos 107.51^\circ) - \frac{(98.1\text{ N})(0.6\text{ m})}{2}\cos 53.75^\circ = +46.83\text{ J/rad}^2 > 0$$
>
> > [!success] Answer
> > $\theta_1 = 0^\circ$ is **unstable** ($V'' = -29.4\text{ J/rad}^2 < 0$); $\theta_2 = 53.8^\circ$ is **stable** ($V'' = +46.8\text{ J/rad}^2 > 0$).

> [!example] Worked Example 9. Scissors Lift Platform Stability *(Hibbeler Example 11.6, p. 605)*
> A scissors lift supports a load of mass $m = 1.5\text{ Mg} = 1500\text{ kg}$ on its horizontal platform $CB$. Two equal crossed links $AB$ and $CD$ of total length $4\text{ m}$ each (pinned at midpoint $E$) sit at angle $\theta$ to the base $AD$. A horizontal spring along base $AD$ has stiffness $k = 18\text{ kN/m}$ and is unstretched when $\theta = 60^\circ$. Neglect link weights, find all equilibrium angles $\theta \in (0^\circ, 90^\circ)$, and classify the stability of each.
>
> **Basis.** Place the datum along base $AD$; pin $A$ is fixed while $D$ rolls horizontally; $h$ is the constant vertical offset from pin $B$ to the load center of gravity $G$; $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Potential function $V(\theta)$**
> The load weight is $W = (1500\text{ kg})(9.81\text{ m/s}^2) = 14\,715\text{ N}$, and its height above the datum is $y = (4\text{ m})\sin\theta + h$:
> $$V_g = Wy = (14\,715\text{ N})[(4\text{ m})\sin\theta + h] = (58\,860\sin\theta + 14\,715h)\text{ J}$$
> Base length is $AD = (4\text{ m})\cos\theta$, and at unstretched $\theta_0 = 60^\circ$ it is $(4\text{ m})\cos 60^\circ = 2\text{ m}$, so spring elongation is $s = (4\cos\theta - 2)\text{ m}$:
> $$V_e = \frac{1}{2}ks^2 = \frac{1}{2}(18\,000\text{ N/m})(4\cos\theta - 2\text{ m})^2 = 9000(4\cos\theta - 2)^2\text{ J}$$
> $$V(\theta) = 58\,860\sin\theta + 14\,715h + 9000(4\cos\theta - 2)^2\text{ J}$$
>
> **Step 2. Equilibrium positions ($dV/d\theta = 0$)**
> $$\frac{dV}{d\theta} = 58\,860\cos\theta + 18\,000(4\cos\theta - 2)(-4\sin\theta) = 0$$
> Using $\sin 2\theta = 2\sin\theta\cos\theta$:
> $$58\,860\cos\theta - 144\,000\sin 2\theta + 144\,000\sin\theta = 0$$
> Solving numerically on $(0^\circ, 60^\circ)$ gives two roots:
> $$\theta_1 = 28.18^\circ, \qquad \theta_2 = 45.51^\circ$$
>
> **Step 3. Stability via $d^2V/d\theta^2$**
> $$\frac{d^2V}{d\theta^2} = -58\,860\sin\theta - 288\,000\cos 2\theta + 144\,000\cos\theta$$
> - At $\theta_1 = 28.18^\circ$: $\dfrac{d^2V}{d\theta^2} = -58\,860\sin 28.18^\circ - 288\,000\cos 56.36^\circ + 144\,000\cos 28.18^\circ = -60\,402\text{ J/rad}^2 < 0$ (**unstable**).
> - At $\theta_2 = 45.51^\circ$: $\dfrac{d^2V}{d\theta^2} = -58\,860\sin 45.51^\circ - 288\,000\cos 91.03^\circ + 144\,000\cos 45.51^\circ = +64\,073\text{ J/rad}^2 > 0$ (**stable**).
>
> > [!success] Answer
> > $\theta_1 = 28.18^\circ$ is **unstable**; $\theta_2 = 45.51^\circ$ is **stable**.

> [!example] Worked Example 10. Block Rolling on a Half-Cylinder *(Hibbeler Example 11.7, p. 606)*
> A uniform rectangular block of height $h$ and mass $m$ rests symmetrically on the top of a fixed rough circular half-cylinder of radius $R$. Show that the upright equilibrium position ($\theta = 0^\circ$) is unstable if $h > 2R$ (and stable if $h < 2R$).
>
> **Basis.** Place the datum at the base of the half-cylinder; assume pure rolling without slipping when the block tilts through a small angle $\theta$ (in radians), so the contact point shifts along the cylinder arc by $R\theta$.
>
> **Step 1. Height of center of gravity $G$ at tilt angle $\theta$**
> After tilting by angle $\theta$, the radial normal from the cylinder center to the contact point has vertical projection $R\cos\theta$. From the contact point to the block's center of gravity $G$, one walks a distance $R\theta$ along the tilted bottom face (vertical rise $R\theta\sin\theta$) and $h/2$ along the tilted centerline (vertical rise $(h/2)\cos\theta$):
> $$y(\theta) = \left(R + \frac{h}{2}\right)\cos\theta + R\theta\sin\theta$$
> $$V(\theta) = mgy(\theta) = mg\left[\left(R + \frac{h}{2}\right)\cos\theta + R\theta\sin\theta\right]$$
>
> **Step 2. Equilibrium check at $\theta = 0^\circ$**
> $$\frac{dV}{d\theta} = mg\left[-\left(R + \frac{h}{2}\right)\sin\theta + R\sin\theta + R\theta\cos\theta\right] = mg\left(-\frac{h}{2}\sin\theta + R\theta\cos\theta\right) = 0$$
> At $\theta = 0^\circ$, $\sin 0 = 0$ and $\theta = 0$, so $dV/d\theta = 0$.
>
> **Step 3. Stability criterion from $d^2V/d\theta^2$**
> $$\frac{d^2V}{d\theta^2} = mg\left(-\frac{h}{2}\cos\theta + R\cos\theta - R\theta\sin\theta\right)$$
> At $\theta = 0^\circ$:
> $$\left.\frac{d^2V}{d\theta^2}\right|_{\theta = 0} = mg\left(R - \frac{h}{2}\right) = -mg\left(\frac{h}{2} - R\right)$$
> Thus $d^2V/d\theta^2 < 0$ whenever $h/2 > R$, i.e., $h > 2R$ (**unstable**), and $d^2V/d\theta^2 > 0$ whenever $h < 2R$ (**stable**).
>
> > [!success] Answer
> > Upright equilibrium is **unstable** when $h > 2R$ ($d^2V/d\theta^2 < 0$) and **stable** when $h < 2R$.

> [!example] Worked Example 11. Polynomial Potential Function *(Hibbeler Problem 11–26, p. 607)*
> The potential energy of a conservative one-degree-of-freedom system is $V(x) = (20x^3 - 10x^2 - 25x - 10)\text{ ft}\cdot\text{lb}$, where $x$ is in feet. Find all equilibrium positions and determine the stability at each position.
>
> **Basis.** Apply $dV/dx = 0$ for equilibrium and $d^2V/dx^2$ for stability.
>
> **Step 1. First derivative and equilibrium roots**
> $$\frac{dV}{dx} = 60x^2 - 20x - 25 = 0$$
> Dividing by $5$: $12x^2 - 4x - 5 = 0$, or $(6x - 5)(2x + 1) = 0$.
> $$x_1 = \frac{5}{6}\text{ ft} = 0.833\text{ ft}, \qquad x_2 = -\frac{1}{2}\text{ ft} = -0.500\text{ ft}$$
>
> **Step 2. Second derivative test**
> $$\frac{d^2V}{dx^2} = 120x - 20$$
> - At $x_1 = \frac{5}{6}\text{ ft}$: $\dfrac{d^2V}{dx^2} = 120\left(\frac{5}{6}\right) - 20 = +80.0\text{ lb/ft} > 0$ (**stable**).
> - At $x_2 = -\frac{1}{2}\text{ ft}$: $\dfrac{d^2V}{dx^2} = 120\left(-\frac{1}{2}\right) - 20 = -80.0\text{ lb/ft} < 0$ (**unstable**).
>
> > [!success] Answer
> > $x_1 = 0.833\text{ ft}$ (**stable**); $x_2 = -0.500\text{ ft}$ (**unstable**).

---

## 5. Self-checks

> [!question]- 1. Why do fixed pin reactions, smooth surface normal forces, and internal link forces drop out of the virtual-work equation $\delta U = 0$?
> > [!success]- Answer
> > Fixed pin reactions undergo zero displacement ($\delta\mathbf{r} = \mathbf{0}$), smooth surface normal forces act perpendicular to the allowed virtual displacement ($\mathbf{F}\cdot\delta\mathbf{r} = 0$), and internal forces between rigid links occur in equal, opposite, collinear pairs acting through the same joint displacement so their virtual works sum to zero.

> [!question]- 2. A spring of stiffness $k$ is compressed by $0.2\text{ m}$ from its unstretched length. Is its elastic potential energy $V_e$ negative or positive, and why?
> > [!success]- Answer
> > Positive: $V_e = \frac{1}{2}ks^2 > 0$ for both elongation ($s > 0$) and compression ($s < 0$). As the spring returns toward its undeformed position, its restoring force pushes in the direction of return motion and does positive work.

> [!question]- 3. A disk of radius $r = 0.5\text{ m}$ has a spring of stiffness $k = 4\text{ kN/m}$ wrapped around its rim (initially unstretched at $\theta = 0$). What rotation $\theta$ (in radians and degrees) balances an applied clockwise couple $M = 300\text{ N}\cdot\text{m}$? *(Hibbeler Problem 11–12, p. 594)*
> > [!success]- Answer
> > Spring stretch is $s = r\theta$, so $F_s = kr\theta$ and $\delta s = r\,\delta\theta$. From $\delta U = M\,\delta\theta - F_s r\,\delta\theta = (M - kr^2\theta)\,\delta\theta = 0$: $\theta = \dfrac{M}{kr^2} = \dfrac{300\text{ N}\cdot\text{m}}{(4000\text{ N/m})(0.5\text{ m})^2} = 0.300\text{ rad} = 17.19^\circ$.

> [!question]- 4. A system has $V(x) = 3x^4\text{ J}$, so at $x = 0$ both $dV/dx = 0$ and $d^2V/dx^2 = 0$. Is $x = 0$ neutral equilibrium?
> > [!success]- Answer
> > No. Checking higher derivatives at $x = 0$: $V'''(0) = 0$ and $V^{(4)}(0) = 72\text{ J/m}^4 > 0$. Because the first nonzero derivative is of **even** order ($n = 4$) and **positive**, $x = 0$ is a strict minimum of $V$ and the equilibrium is **stable**. Neutral equilibrium requires $V$ to be constant in a neighborhood of $x_{\text{eq}}$ (all derivatives zero).

> [!question]- 5. A uniform wooden cube of side $a$ rests on top of a fixed rough hemisphere of radius $R$. For what values of $a/R$ is the upright position stable?
> > [!success]- Answer
> > Setting $h = a$ in Example 10 ($d^2V/d\theta^2|_{\theta=0} = mg(R - a/2)$), stability requires $d^2V/d\theta^2 > 0$, so $a/2 < R$, or $a < 2R$ ($a/R < 2$).

> [!question]- 6. If you move the horizontal gravitational datum $10\text{ m}$ downward in a potential-energy problem, how do the equilibrium position $q_{\text{eq}}$ and the stability test $d^2V/dq^2$ change?
> > [!success]- Answer
> > Neither changes. Lowering the datum by $h_0$ adds a constant $+Wh_0$ to $V(q)$; because derivatives of a constant are zero, $dV/dq$ and $d^2V/dq^2$ remain identical.

> [!question]- 7. Is it valid to ignore dry friction at the slider when writing $\delta U = 0$ for a slider-crank mechanism?
> > [!success]- Answer
> > No. Dry friction acts parallel to the sliding displacement $\delta x_A$, so friction does nonzero non-conservative virtual work ($-\mu_s N\,|\delta x_A|$) and cannot be omitted from $\delta U = 0$ or folded into a potential function $V$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Single-DOF Linkage Equilibrium (Virtual Work $\delta U = 0$)

- **Spot it:** Multi-bar mechanism, scissors linkage, toggle, or parallel-bar tray with pin/roller supports, one angle $\theta$ or coordinate $q$, and a requested force $P$, moment $M$, or equilibrium angle $\theta$.
- **3-Minute Steps:**
  1. List all **working** loads (weights, external $P$ or $M$, spring force $F_s = k|s - s_0|$). Cross out fixed pins and smooth normals perpendicular to motion.
  2. Pick a fixed pin as origin and write $x_i(\theta), y_i(\theta)$ parallel to each working force's line of action.
  3. Differentiate every coordinate: $\delta x_i = (dx_i/d\theta)\,\delta\theta$, $\delta y_i = (dy_i/d\theta)\,\delta\theta$.
  4. Assemble $\delta U = \sum F_i\,\delta s_i + \sum M_j\,\delta\theta_j = 0$ (watch sign alignment between force arrow and $+s_i$), cancel $\delta\theta$, and solve.
- **Traps & conventions:** Do not mix radians and degrees inside $M\,\delta\theta$ or $s = r\theta$ (always use radians in differentiation). Check whether the spring is unstretched at $\theta = 0^\circ$ or at a non-zero angle $\theta_0$.
- **Sanity check:** As $\theta \to 0^\circ$ or $90^\circ$ (dead-center positions), a mechanism's mechanical advantage often blows up or drops to zero; verify your formula matches that limit.

### Pattern 2: Scissors / Toggle / Screw Jack Mechanical Advantage

- **Spot it:** Symmetric X-frames, toggle clamps, or bottle/car jacks where an axial screw force $F$ holds a vertical load $P$ at link angle $\theta$.
- **3-Minute Steps:**
  1. Write the screw span $x(\theta) = n_x L\cos\theta$ (or $\sin\theta$ depending on angle definition) and the load height $y(\theta) = n_y L\sin\theta$, where $n_y$ counts stacked tiers.
  2. Differentiate: $\delta x = -n_x L\sin\theta\,\delta\theta$, $\delta y = n_y L\cos\theta\,\delta\theta$.
  3. Set $F\,\delta x + P\,\delta y = 0$ (with opposing senses) to get $F = (n_y/n_x)P\cot\theta$ directly.
- **Traps & conventions:** Count the number of tiers ($n_y$) carefully before differentiating (a two-tier scissors jack doubles $y(\theta)$ compared with a single X-frame).
- **Sanity check:** At $\theta = 45^\circ$, $\cot 45^\circ = 1$, so the force ratio equals $n_y/n_x$.

### Pattern 3: Equilibrium & Stability from a Potential Function $V(q)$

- **Spot it:** Given $V(x)$ or $V(\theta)$ explicitly, or a conservative weight + spring mechanism asking for equilibrium positions and whether each is stable, unstable, or neutral.
- **3-Minute Steps:**
  1. Formulate $V(q) = \sum W_i y_i(q) + \sum \frac{1}{2}k_j s_j(q)^2$ with $+y$ measured **upward** from a fixed horizontal datum.
  2. Solve $dV/dq = 0$ for all physically valid roots $q_{\text{eq}}$ in the mechanism's range.
  3. Evaluate $d^2V/dq^2$ at each root: $> 0 \implies$ **stable**; $< 0 \implies$ **unstable**.
  4. If $d^2V/dq^2 = 0$, compute $V'''(q_{\text{eq}}), V^{(4)}(q_{\text{eq}}), \dots$; first nonzero odd derivative $\implies$ unstable, first nonzero even $>0 \implies$ stable, all zero $\implies$ neutral.
- **Traps & conventions:** Never drop a negative sign on $V_g$ for weights below the datum; remember $V_e = \frac{1}{2}ks^2$ is always positive even when $s < 0$ (compression).
- **Sanity check:** For a polynomial $V(x)$ with two real critical points (cubic $V$), one critical point must be a local minimum (stable) and the other a local maximum (unstable).

### Pattern 4: Tipping / Rolling Stability on a Curved Surface

- **Spot it:** A block, cone, or composite cylinder resting on top of a cylinder or sphere of radius $R$, asking for the maximum height $h$ or center-of-gravity distance for stability.
- **3-Minute Steps:**
  1. Write the vertical height $y(\theta)$ of the center of gravity $G$ after rolling without slipping by small angle $\theta$ (in radians): $y(\theta) = (R + h_{\text{CG}})\cos\theta + R\theta\sin\theta$ for a flat-bottomed body on a cylinder of radius $R$.
  2. Expand or differentiate twice at $\theta = 0$: $V''(0) = mg(R - h_{\text{CG}})$.
  3. Set $V''(0) > 0 \implies h_{\text{CG}} < R$ for stability.
- **Traps & conventions:** $h_{\text{CG}}$ is the height of $G$ above the **contact point**, which is $h/2$ for a uniform rectangular block of height $h$ (giving $h < 2R$), not $h$.
- **Sanity check:** A very thin plate ($h \to 0$) on top of a cylinder is always stable ($0 < 2R$), whereas a tall narrow rod ($h \gg 2R$) tips immediately.

---

## Appendix A. Formula sheet

| Quantity / Law | Equation | Symbols & Units | Source |
|---|---|---|---|
| Work of a force | $dU = \mathbf{F}\cdot d\mathbf{r} = F\cos\theta\,dr$ | $F$ ($\text{N, lb}$), $dr$ ($\text{m, ft}$), $dU$ ($\text{J, ft}\cdot\text{lb}$) | Hibbeler §11.1, p. 581 |
| Work of a couple moment | $dU = M\,d\theta$ | $M$ ($\text{N}\cdot\text{m, lb}\cdot\text{ft}$), $d\theta$ ($\text{rad}$) | Hibbeler §11.1, p. 582 |
| Virtual work (force) | $\delta U = F\cos\theta\,\delta r = \mathbf{F}\cdot\delta\mathbf{r}$ | $\delta r$: virtual displacement ($\text{m, ft}$) | Hibbeler Eq. 11–1, p. 583 |
| Virtual work (couple) | $\delta U = M\,\delta\theta$ | $\delta\theta$: virtual rotation ($\text{rad}$) | Hibbeler Eq. 11–2, p. 583 |
| Principle of Virtual Work | $\delta U = 0$ | Sum over all working external/active loads | Hibbeler Eq. 11–3, p. 583 |
| Linear spring force | $F_s = k s = k|l - l_0|$ | $k$ ($\text{N/m, lb/ft}$), $s$ ($\text{m, ft}$) | Hibbeler §11.3, p. 588 |
| Work of weight ($+y$ up) | $U_{1\text{–}2} = -W(y_2 - y_1) = -Wh$ | $W$ ($\text{N, lb}$), $h$ ($\text{m, ft}$) | Hibbeler §11.4, p. 597 |
| Work of a linear spring | $U_{1\text{–}2} = -\left(\frac{1}{2}ks_2^2 - \frac{1}{2}ks_1^2\right)$ | $s_1, s_2$ from unstretched position | Hibbeler §11.4, p. 597 |
| Gravitational potential energy | $V_g = Wy = mgy$ | $y > 0$ above datum, $y < 0$ below datum | Hibbeler Eq. 11–4, p. 598 |
| Elastic potential energy | $V_e = \frac{1}{2}ks^2$ | Always $\ge 0$ (tension or compression) | Hibbeler Eq. 11–5, p. 598 |
| Total potential function | $V(q) = V_g(q) + V_e(q)$ | $q$: single generalized coordinate | Hibbeler Eq. 11–6, p. 599 |
| Conservative work-potential relation | $U_{1\text{–}2} = V(q_1) - V(q_2)$ | Path-independent work | Hibbeler Eq. 11–7, p. 599 |
| Potential equilibrium criterion | $\dfrac{dV}{dq} = 0$ | Stationary point $q_{\text{eq}}$ | Hibbeler Eq. 11–9, p. 600 |
| Stable equilibrium | $\dfrac{dV}{dq} = 0,\quad \dfrac{d^2V}{dq^2} > 0$ | Local minimum of $V(q)$ | Hibbeler Eq. 11–10, p. 602 |
| Unstable equilibrium | $\dfrac{dV}{dq} = 0,\quad \dfrac{d^2V}{dq^2} < 0$ | Local maximum of $V(q)$ | Hibbeler Eq. 11–11, p. 602 |
| Neutral equilibrium | $\dfrac{dV}{dq} = \dfrac{d^2V}{dq^2} = \dfrac{d^3V}{dq^3} = \dots = 0$ | $V(q) = \text{const}$ near $q_{\text{eq}}$ | Hibbeler Eq. 11–12, p. 602 |

---

## Appendix B. Board traps

1. **Degrees vs. radians in $M\,\delta\theta$ or $s = r\theta$.** Substituting $\theta$ in degrees into $s = r\theta$ (as in wrapped-cable disk problems) overstates spring stretch by $180/\pi \approx 57.3$. Always differentiate and compute arc lengths in radians, then convert angles to degrees only at the final step.
2. **Confusing work and moment units.** Both have dimensions $\text{N}\cdot\text{m}$ or $\text{ft}\cdot\text{lb}$, yet moment is a vector ($\mathbf{r}\times\mathbf{F}$) and work is a scalar ($\mathbf{F}\cdot d\mathbf{r}$). Never add a static moment value directly to energy without multiplying by $\delta\theta$ in radians.
3. **Including non-working support reactions.** Fixed pin forces ($D_x, D_y$) and normal forces at frictionless rollers/collars ($B_y, G_x$) produce zero virtual work for compatible displacements. Writing them into $\delta U = 0$ introduces false unknowns.
4. **Measuring position coordinates from a moving pin.** Every coordinate $s_i$ must be measured from a **fixed point** (or fixed reference axis) and oriented **parallel** to its force's line of action. Measuring $x_D$ from a moving joint drops part of the displacement.
5. **Double-negating $\delta U$ when differentiating $\cos\theta$.** Because $\delta(L\cos\theta) = -L\sin\theta\,\delta\theta$, if a force $\mathbf{F}$ points in $+x$ you write $+F\,\delta x$, NOT $-F|\delta x|$ and then substitute $-L\sin\theta\,\delta\theta$ again.
6. **Forgetting the non-zero unstretched angle $\theta_0$ of a spring.** Spring deformation is $s = l(\theta) - l(\theta_0)$, not simply $l(\theta)$. When $\theta_0 = 30^\circ$ or $60^\circ$, check the sign of $s$ at the operating angle.
7. **Making $V_e$ negative under spring compression.** Elastic potential energy $V_e = \frac{1}{2}ks^2$ squares $s$, so compressed springs store **positive** potential energy just like stretched springs.
8. **Putting $+y$ downward in $V_g = Wy$.** Hibbeler's $V_g = Wy$ requires $+y$ **upward** from the datum; if a coordinate $y$ is defined downward (as in Fig. 11–14), $V_g = -Wy$. Always check that lowering a weight reduces $V_g$.
9. **Assuming $d^2V/dq^2 = 0$ always means neutral equilibrium.** A quartic well $V(x) = cx^4$ ($c > 0$) has $V''(0) = 0$ yet is stable ($V^{(4)}(0) > 0$), while $V(x) = cx^3$ is unstable ($V'''(0) \ne 0$). Neutral equilibrium requires $V$ to be constant across a finite neighborhood.
10. **Applying $V(q)$ when dry friction or a non-conservative force is present.** Friction depends on path length and has no potential function; either return to $\delta U = 0$ with friction included explicitly, or verify surfaces are smooth.
11. **Multiplying spring force by $2$ when a spring connects two moving pins.** A single spring between two moving pins $D$ and $E$ exerts force $F_s$ on both pins, which is equivalent to one energy term $V_e = \frac{1}{2}k(x_E - x_D - l_0)^2$. Do not count $\frac{1}{2}ks^2$ twice.
12. **Mixing up block height $h$ and center-of-gravity height $h/2$ on a curved support.** In stability of a block on a cylinder of radius $R$, the critical height is $h_{\text{CG}} < R$, which for a uniform rectangular block ($h_{\text{CG}} = h/2$) means $h < 2R$, not $h < R$.

---

## Appendix C. Source index

| Source & Pages / Section | Content Covered | Reading Pack Section |
|---|---|---|
| Hibbeler §11.1 (book pp. 581–583; PDF pp. 606–608) | Work of a force, work of a couple moment, virtual displacement, virtual work | Section 1.1, 1.2 |
| Hibbeler §11.2 (book pp. 583–584; PDF pp. 608–609) | Principle of Virtual Work ($\delta U = 0$) for particles and single rigid bodies; beam illustration | Section 1.2, Worked Example 1 |
| Hibbeler §11.3 (book pp. 585–586; PDF pp. 610–611) | 1-DOF connected rigid-body systems, four-step procedure | Section 2.1, 2.2 |
| Hibbeler Examples 11.1–11.4 (book pp. 587–590; PDF pp. 612–615) | Two-member linkage, scissors linkage with spring, four-bar box lift, V-linkage with cylinder | Worked Examples 2–5 |
| Hibbeler Problems F11–1 to F11–6, 11–1 to 11–25 (book pp. 591–596; PDF pp. 616–621) | Scissors jack (11–2), punch press slider-crank (11–5), wrapped-spring disk (11–12) | Worked Examples 6–7, Self-check 3 |
| Hibbeler §11.4 (book pp. 597–598; PDF pp. 622–623) | Conservative forces (weight, spring) vs. non-conservative friction | Section 3.1 |
| Hibbeler §11.5 (book pp. 598–599; PDF pp. 623–624) | Gravitational and elastic potential energy, potential function $V = V_g + V_e$ | Section 3.2, 3.3 |
| Hibbeler §11.6 (book p. 600; PDF p. 625) | Potential-energy criterion for equilibrium ($dV/dq = 0$) | Section 3.3 |
| Hibbeler §11.7 (book pp. 601–603; PDF pp. 626–628) | Stable, unstable, and neutral equilibrium; second and higher-order derivative tests | Section 4.1, 4.2 |
| Hibbeler Examples 11.5–11.7 (book pp. 604–606; PDF pp. 629–631) | Slender link + spring, scissors lift platform, block on half-cylinder | Worked Examples 8–10 |
| Hibbeler Problems 11–26 to 11–49 (book pp. 607–611; PDF pp. 632–636) | Polynomial $V(x)$ stability (11–26) and curved-surface stability | Worked Example 11 |
| Hibbeler Ch. 11 Review & R11–1 to R11–8 (book pp. 612–615; PDF pp. 637–640) | Chapter summary and review problems | Solving Guide, Appendix A |
| *MESL Roadmap* §9.8 | Curriculum scope: virtual displacement, connected rigid bodies, potential energy, stability | Overview, Sections 1–4 |
