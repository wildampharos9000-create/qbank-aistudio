---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Statics: force systems & equilibrium"
subtopic:
  - "Equilibrium & supports"
  - "Resultants & components"
concepts:
  - "Internal normal force, shear force, and bending moment"
  - "Shear force and bending moment diagrams (SFD/BMD)"
  - "Differential load-shear-moment relations"
  - "Cables under concentrated loads"
  - "Parabolic and catenary cables"
board-subject: MESL
status: unread
sources:
  - "Hibbeler, Engineering Mechanics: Statics (14th ed.), Chapter 7 (pp. 343–398; PDF pp. 367–424)"
  - "Capote & Mandawe, Engineering Sciences Formulas, Chapter 13 Physics - Mechanics (pp. 346–350; PDF pp. 184–186)"
  - "DAY 19 Mechanics 1 (Statics) Lecture Problems (#21–24) and Take-Home Problems (#3–4, #23–24, #27–28, #32, #43, #50–51, #61, #87)"
tags:
  - internal-forces
  - shear-and-moment-diagrams
  - beams
  - parabolic-cable
  - catenary-cable
---

# Internal Forces, Beams, and Cables

> [!abstract] Overview
> - **Internal loadings in structural members (§1):** passing an imaginary section to expose internal normal force $N$, shear force $V$, bending moment $M$, and 3D torsional moment $M_y$; applying the beam sign convention in Worked Examples 1–3 (Hibbeler Examples 7.1–7.3).
> - **Shear and moment equations and diagrams (§2):** writing piecewise $V(x)$ and $M(x)$ functions between load discontinuities and locating zero shear for maximum bending moment in Worked Examples 4–5 (Hibbeler Examples 7.6–7.7).
> - **Differential and graphical SFD/BMD methods (§3):** using $dV/dx = w(x)$, $dM/dx = V$, jump rules ($\Delta V = F$, $\Delta M = M_0$), and standard beam formulas in Worked Example 6 (Hibbeler Examples 7.8–7.9) and Take-Home concepts (#23, #24, #43).
> - **Concentrated-load and parabolic cables (§4):** solving multi-segment cables with constant horizontal force $F_H$, parabolic suspension cables under uniform horizontal load $w_0$, and pole-spacing problems in Worked Examples 7–9 (Hibbeler Example 7.11; DAY 19 Lecture #21–22 / Take-Home #61, #87).
> - **Catenary cables (§5):** analyzing cables carrying self-weight $w$ per unit arc length, applying the board span-to-sag ratio rule ($L/d \le 10$), and solving both iterative and closed-form catenary problems in Worked Examples 10–12 (Hibbeler Example 7.13; DAY 19 Lecture #23–24 / Take-Home #3–4).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics* (14th ed., Prentice Hall, 2016), Chapter 7 *Internal Forces* (pp. 343–398; PDF pp. 367–424), cited as *Hibbeler*; R. S. Capote & J. A. Mandawe, *Engineering Sciences Formulas*, Chapter 13 *Physics - Mechanics* (pp. 346–350; PDF pp. 184–186), cited as *Capote & Mandawe*; and *DAY 19 Mechanics 1 (Statics)* Lecture Problems (#21–24) and Take-Home Problems (#3–4, #23–24, #27–28, #32, #43, #50–51, #61, #87), cited as *DAY 19*.

**How to read this pack.** Sections 1 through 3 build beam internal analysis from a single cut (method of sections) to full-length shear and bending-moment diagrams. Sections 4 and 5 apply rigid-body equilibrium to flexible cables under point loads, uniform horizontal loads, and self-weight. The Solving Guide summarizes five exam workflows before Appendix A's formula sheet and Appendix B's trap register.

**Assumed background.** Support reactions, free-body diagrams, two-force members, and distributed-load resultants from [[Statics- force systems & equilibrium]], [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]], and the [[M3B.0 Course Overview|Statics of Rigid Bodies]] sequence.

---

## 1. Internal loadings in structural members

### 1.1 Method of sections and the four internal resultants

Designing a structural or mechanical member requires knowing the forces and moments carried inside its cross section, because material failure depends on internal stress rather than external loads alone *(Hibbeler p. 343)*. Passing an imaginary plane perpendicular to the member's longitudinal axis at a chosen point divides the body into two segments and turns the internal stress distribution across the cut into external resultant forces and couple moments on each segment's free-body diagram *(Hibbeler p. 343)*.

By Newton's third law, the internal resultants acting on the two matching cut faces are **equal in magnitude and opposite in direction**. Any segment in equilibrium satisfies $\sum \mathbf{F} = \mathbf{0}$ and $\sum \mathbf{M} = \mathbf{0}$, so cutting once exposes up to **three internal unknowns in 2D** ($N, V, M$) or **six components in 3D** ($N_y, V_x, V_z, M_y, M_x, M_z$) acting at the cross-section centroid $C$ *(Hibbeler pp. 344–345)*.

> [!info] Normal Force ($N$)
> The **normal force** is the internal force component perpendicular to the cut cross section. It prevents relative axial translation between the two segments *(Hibbeler p. 344)*.
>
> Formula: $\sum F_{\perp} = 0$ on the isolated segment
>
> Units: $\text{N}$, $\text{kN}$ ($\text{lb}$, $\text{kip}$)

> [!info] Shear Force ($V$)
> The **shear force** is the internal force component tangent to the cut cross section. It prevents relative transverse sliding between the two segments *(Hibbeler p. 344)*.
>
> Formula: $\sum F_{\parallel} = 0$ on the isolated segment ($V_x, V_z$ in 3D)
>
> Units: $\text{N}$, $\text{kN}$ ($\text{lb}$, $\text{kip}$)

> [!info] Bending Moment ($M$) and Torsional Moment ($M_y$ or $T$)
> The **bending moment** $M$ is the internal couple moment about an axis in the cross-section plane that prevents relative bending rotation between segments, whereas a **torsional moment** (torque $M_y$ in 3D) acts about the axis perpendicular to the cross section to resist twisting *(Hibbeler pp. 344–345)*.
>
> Formula: $\sum M_{\text{section}} = 0$ about the centroid $C$ of the cut
>
> Units: $\text{N}\cdot\text{m}$, $\text{kN}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$, $\text{kip}\cdot\text{ft}$)

![[stat-5-01.png|480]]
*Left: standard 2D beam sign convention showing positive normal force $N$ (tension), positive shear $V$ (clockwise segment rotation), and positive bending moment $M$ (concave upward). Right: 3D cross-section resultant components at centroid $C$. (Adapted from Hibbeler Figs. 7–2 and 7–3, pp. 344–345.)*

> [!tip] Quick fact
> - There are **four physical types** of internal loading in a member: normal force, shear force, bending moment, and torsional moment *(Hibbeler p. 345)*.
> - Straight two-force members carry **only** an axial normal force $N$ ($V = 0$, $M = 0$), whereas curved or transversely loaded members develop bending and shear as well *(Hibbeler p. 344)*.

### 1.2 Beam sign convention and sectioning procedure

To make shear and moment values unambiguous regardless of whether you keep the left or right segment, engineers fix a **standard 2D beam sign convention** *(Hibbeler p. 345)*:

- **Positive normal force ($+N$):** pulls away from the cut face and places the member in **tension**.
- **Positive shear force ($+V$):** acts **downward on a right-hand cut face** (left segment kept) or **upward on a left-hand cut face** (right segment kept) and tends to rotate the segment **clockwise**.
- **Positive bending moment ($+M$):** acts **counterclockwise on a right-hand cut face** or **clockwise on a left-hand cut face** so the beam bends **concave upward** ("sagging," compression on the top fiber and tension on the bottom fiber).

Three rules prevent sign and geometry mistakes during sectioning *(Hibbeler p. 345)*:

1. **Compute support reactions first** only if neither segment can be freed from all supports. When one end is free (as on a cantilever), isolating the free-end segment skips support reactions altogether.
2. **Keep every distributed load and couple moment in its exact position** before making the cut. Replace a distributed load with its single resultant *only after* the segment is isolated, because cutting through a distributed load leaves only part of it on the free-body diagram.
3. **Draw $N, V, M$ in their positive directions** on the cut face and sum moments directly about the cut centroid $C$ so $N$ and $V$ drop out of the moment equation. A negative scalar answer simply means the physical vector points opposite to the positive convention.

> [!example] Worked Example 1. Internal loadings just left and just right of a point load (Hibbeler Example 7.1)
> Determine the normal force, shear force, and bending moment acting just to the left (point $B$) and just to the right (point $C$) of the $6\text{-kN}$ vertical load on the $9\text{-m}$ simply supported beam, which carries a $6\text{-kN}$ downward force $3\text{ m}$ from pin $A$ and a $9\text{-kN}\cdot\text{m}$ counterclockwise couple moment at roller $D$. *(Hibbeler p. 346)*
>
> **Basis.** Rigid-body equilibrium in 2D; treat the $9\text{-kN}\cdot\text{m}$ couple as a free vector when finding external reactions, then isolate left segments $AB$ and $AC$ with $x \approx 3\text{ m}$.
>
> **Step 1: Find the left vertical support reaction $A_y$**
> $$\sum M_D = 0: \quad 9\ \text{kN}\cdot\text{m} + (6\ \text{kN})(6\ \text{m}) - A_y(9\ \text{m}) = 0$$
> $$A_y = \frac{9\ \text{kN}\cdot\text{m} + 36\ \text{kN}\cdot\text{m}}{9\ \text{m}} = 5.00\ \text{kN}$$
>
> **Step 2: Section at $B$ (just left of the $6\text{-kN}$ load; keep left segment $AB$)**
> $$\sum F_x = 0: \quad N_B = 0\ \text{kN}$$
> $$\sum F_y = 0: \quad 5.00\ \text{kN} - V_B = 0 \implies V_B = 5.00\ \text{kN}$$
> $$\sum M_B = 0: \quad M_B - (5.00\ \text{kN})(3\ \text{m}) = 0 \implies M_B = 15.0\ \text{kN}\cdot\text{m}$$
>
> **Step 3: Section at $C$ (just right of the $6\text{-kN}$ load; keep left segment $AC$)**
> $$\sum F_x = 0: \quad N_C = 0\ \text{kN}$$
> $$\sum F_y = 0: \quad 5.00\ \text{kN} - 6\ \text{kN} - V_C = 0 \implies V_C = -1.00\ \text{kN}$$
> $$\sum M_C = 0: \quad M_C - (5.00\ \text{kN})(3\ \text{m}) = 0 \implies M_C = 15.0\ \text{kN}\cdot\text{m}$$
>
> > [!success] Answer
> > Just left of the load ($B$): $N_B = 0$, $V_B = 5.00\ \text{kN}$, $M_B = 15.0\ \text{kN}\cdot\text{m}$. Just right of the load ($C$): $N_C = 0$, $V_C = -1.00\ \text{kN}$, $M_C = 15.0\ \text{kN}\cdot\text{m}$.

Notice how crossing the $6\text{-kN}$ downward point load drops shear by exactly $6\text{ kN}$ ($5\text{ kN} \to -1\text{ kN}$) while leaving the bending moment unchanged at $15.0\ \text{kN}\cdot\text{m}$, because an idealized point load has zero moment arm across an infinitesimal slice around itself *(Hibbeler p. 346)*.

> [!example] Worked Example 2. Internal loadings under a triangular distributed load (Hibbeler Example 7.2)
> A $3\text{-m}$ cantilever beam $AB$ is fixed at $A$ and free at $B$, carrying a downward triangular distributed load that varies linearly from $1200\ \text{N/m}$ at $A$ to $0$ at $B$. Determine $N_C$, $V_C$, and $M_C$ at midpoint $C$ ($1.5\text{ m}$ from $B$). *(Hibbeler p. 347)*
>
> **Basis.** Isolate the free right segment $BC$ ($1.5\text{ m}$ long) so the wall reactions at $A$ are not needed; draw $N_C$ to the left, $V_C$ upward, and $M_C$ clockwise on the left cut face per the positive sign convention.
>
> **Step 1: Find load intensity at $C$ by similar triangles**
> $$w_C = (1200\ \text{N/m})\left(\frac{1.5\ \text{m}}{3\ \text{m}}\right) = 600\ \text{N/m}$$
>
> **Step 2: Replace the triangular load on $BC$ by its resultant force**
> $$R_{BC} = \frac{1}{2}(600\ \text{N/m})(1.5\ \text{m}) = 450\ \text{N}$$
> Its centroid lies at $\frac{1}{3}(1.5\ \text{m}) = 0.5\ \text{m}$ to the right of $C$.
>
> **Step 3: Apply equilibrium to segment $BC$**
> $$\sum F_x = 0: \quad -N_C = 0 \implies N_C = 0\ \text{N}$$
> $$\sum F_y = 0: \quad V_C - 450\ \text{N} = 0 \implies V_C = 450\ \text{N}$$
> $$\sum M_C = 0: \quad -M_C - (450\ \text{N})(0.5\ \text{m}) = 0 \implies M_C = -225\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $N_C = 0$, $V_C = 450\ \text{N}$, and $M_C = -225\ \text{N}\cdot\text{m}$ (concave downward at $C$).[^hib-ex72-unit]

> [!example] Worked Example 3. Internal loadings in a multi-member frame (Hibbeler Example 7.3)
> Horizontal beam $AC$ ($8\text{ ft}$ long) is pin-connected at $A$, carries a downward uniform load of $50\ \text{lb/ft}$ over its full span, and is braced at $C$ by inclined two-force strut $CD$ ($4\text{ ft}$ horizontal to the left, $3\text{ ft}$ vertical down, $5\text{ ft}$ long, pinned at $D$). Determine $N_B$, $V_B$, and $M_B$ at midpoint $B$ ($4\text{ ft}$ from $A$). *(Hibbeler p. 348)*
>
> **Basis.** Strut $CD$ is a straight two-force member acting along a $3\text{–}4\text{–}5$ slope; analyze member $AC$ for reactions, then cut at $B$ and keep segment $AB$.
>
> **Step 1: Find external reactions on member $AC$**
> Total distributed load on $AC$: $W_{AC} = (50\ \text{lb/ft})(8\ \text{ft}) = 400\ \text{lb}$ acting at $4\text{ ft}$ from $A$.
> $$\sum M_A = 0: \quad -(400\ \text{lb})(4\ \text{ft}) + \left(\frac{3}{5}F_{DC}\right)(8\ \text{ft}) = 0 \implies F_{DC} = 333.33\ \text{lb}$$
> $$\sum F_x = 0: \quad -A_x + \frac{4}{5}(333.33\ \text{lb}) = 0 \implies A_x = 266.67\ \text{lb}$$
> $$\sum F_y = 0: \quad A_y - 400\ \text{lb} + \frac{3}{5}(333.33\ \text{lb}) = 0 \implies A_y = 200.0\ \text{lb}$$
>
> **Step 2: Isolate left segment $AB$ ($4\text{ ft}$ long; half of UDL $= 50\ \text{lb/ft} \times 4\text{ ft} = 200\ \text{lb}$ at $2\text{ ft}$)**
> $$\sum F_x = 0: \quad N_B - 266.67\ \text{lb} = 0 \implies N_B = 266.7\ \text{lb}\ (\text{tension})$$
> $$\sum F_y = 0: \quad 200.0\ \text{lb} - 200.0\ \text{lb} - V_B = 0 \implies V_B = 0\ \text{lb}$$
> $$\sum M_B = 0: \quad M_B - (200.0\ \text{lb})(4\ \text{ft}) + (200.0\ \text{lb})(2\ \text{ft}) = 0 \implies M_B = 400.0\ \text{lb}\cdot\text{ft}$$
>
> > [!success] Answer
> > $N_B = 267\ \text{lb}$ (tension), $V_B = 0$, and $M_B = 400\ \text{lb}\cdot\text{ft}$.

---

## 2. Shear and moment equations and diagrams

### 2.1 Piecewise regions and the algebraic method of sections

Beams are slender structural members designed mainly to resist transverse loads through internal shear $V$ and bending moment $M$ *(Hibbeler p. 361)*. Rather than evaluating $V$ and $M$ at one isolated point, beam sizing requires plotting $V(x)$ and $M(x)$ across the entire length $L$ so the designer can read peak values and their locations immediately *(Hibbeler pp. 361–362)*.

> [!info] Shear Force Diagram (SFD) and Bending Moment Diagram (BMD)
> The **shear force diagram** plots internal shear $V$ versus axial coordinate $x$, and the **bending moment diagram** plots internal bending moment $M$ versus $x$. Positive values plot above the $x$-axis and negative values plot below *(Hibbeler pp. 361–362)*.
>
> Formula: $V = V(x)$ and $M = M(x)$ derived on each continuous load interval
>
> Units: $V$ in $\text{N}, \text{kN}$ ($\text{lb}, \text{kip}$); $M$ in $\text{N}\cdot\text{m}, \text{kN}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}, \text{kip}\cdot\text{ft}$)

Whenever a concentrated force, concentrated couple moment, or change in distributed load intensity occurs along the beam, either $V(x)$, $M(x)$, or its slope changes discontinuously. You must therefore define a **separate $x$ interval between every pair of load discontinuities** and apply the method of sections within each open interval *(Hibbeler pp. 361–362)*.

![[stat-5-02.png|480]]
*Shear force and bending moment diagrams for Worked Example 4 (left, central $5\text{-kN}$ load giving constant shear and linear moment) and Worked Example 5 (right, triangular load giving parabolic shear and cubic moment peaking at $V = 0$). (Adapted from Hibbeler Figs. 7–11 and 7–12, pp. 363–364.)*

> [!tip] Quick fact
> - Measure the section coordinate $x$ from the **left end** of the beam for every interval so $dV/dx$ and $dM/dx$ signs stay consistent across all segments *(Hibbeler p. 362)*.
> - At a **free end** or **simple pin/roller end** carrying no external point load or couple, $V = 0$ and $M = 0$. At a **fixed wall**, internal shear and moment match the wall's reaction force and reaction couple (with sign checked against the cut-face convention).

> [!example] Worked Example 4. Shear and moment equations for a central point load (Hibbeler Example 7.6)
> Draw the shear and moment diagrams for a $4\text{-m}$ simply supported shaft $AC$ carrying a downward concentrated load of $5\text{ kN}$ at midpoint $B$ ($x = 2\text{ m}$). *(Hibbeler p. 363)*
>
> **Basis.** Symmetric simple supports give $A_y = C_y = 2.5\text{ kN}$. Two intervals exist: $AB$ ($0 \le x < 2\text{ m}$) and $BC$ ($2\text{ m} < x \le 4\text{ m}$).
>
> **Step 1: Region $AB$ ($0 \le x < 2\text{ m}$)**
> Section at distance $x$ from $A$ and keep the left segment:
> $$\sum F_y = 0: \quad 2.5\ \text{kN} - V = 0 \implies V = 2.50\ \text{kN}$$
> $$\sum M_{\text{cut}} = 0: \quad M - (2.5\ \text{kN})x = 0 \implies M = 2.5x\ \text{kN}\cdot\text{m}$$
> At $x = 2\text{ m}^-$: $M = (2.5\ \text{kN})(2\ \text{m}) = 5.00\ \text{kN}\cdot\text{m}$.
>
> **Step 2: Region $BC$ ($2\text{ m} < x \le 4\text{ m}$)**
> Section at distance $x$ from $A$ (past $B$, keeping the $5\text{-kN}$ load at $2\text{ m}$):
> $$\sum F_y = 0: \quad 2.5\ \text{kN} - 5\ \text{kN} - V = 0 \implies V = -2.50\ \text{kN}$$
> $$\sum M_{\text{cut}} = 0: \quad M + (5\ \text{kN})(x - 2\ \text{m}) - (2.5\ \text{kN})x = 0 \implies M = (10 - 2.5x)\ \text{kN}\cdot\text{m}$$
> At $x = 4\text{ m}$: $M = 10 - 2.5(4) = 0\ \text{kN}\cdot\text{m}$.
>
> > [!success] Answer
> > $V(x) = +2.50\ \text{kN}$ on $[0, 2\text{ m})$ and $-2.50\ \text{kN}$ on $(2\text{ m}, 4\text{ m}]$; $M(x)$ increases linearly from $0$ to $M_{\max} = 5.00\ \text{kN}\cdot\text{m}$ at $x = 2\text{ m}$ and returns linearly to $0$ at $x = 4\text{ m}$.

> [!example] Worked Example 5. Shear and moment equations for a triangular load (Hibbeler Example 7.7)
> A $9\text{-m}$ simply supported beam $AB$ carries a downward triangular load varying linearly from $0$ at $A$ ($x = 0$) to $6\text{ kN/m}$ at $B$ ($x = 9\text{ m}$). Derive $V(x)$ and $M(x)$ and find the maximum bending moment. *(Hibbeler p. 364)*
>
> **Basis.** Single continuous loading over $0 \le x \le 9\text{ m}$. Total load $W = \frac{1}{2}(9\ \text{m})(6\ \text{kN/m}) = 27\ \text{kN}$ acts at $\frac{2}{3}(9\ \text{m}) = 6\text{ m}$ from $A$.
>
> **Step 1: Support reactions**
> $$\sum M_A = 0: \quad B_y(9\ \text{m}) - (27\ \text{kN})(6\ \text{m}) = 0 \implies B_y = 18.0\ \text{kN}$$
> $$\sum F_y = 0: \quad A_y = 27\ \text{kN} - 18.0\ \text{kN} = 9.00\ \text{kN}$$
>
> **Step 2: Section at $x$ ($0 \le x \le 9\text{ m}$)**
> Load intensity at $x$: $w(x) = \frac{6\ \text{kN/m}}{9\ \text{m}}x = \frac{2}{3}x\ \text{kN/m}$.
> Resultant on left segment $[0, x]$: $F_{\text{seg}} = \frac{1}{2}(x)\left(\frac{2}{3}x\right) = \frac{1}{3}x^2\ \text{kN}$ at distance $\frac{x}{3}$ left of the cut.
> $$\sum F_y = 0: \quad 9.00 - \frac{1}{3}x^2 - V = 0 \implies V(x) = \left(9 - \frac{x^2}{3}\right)\ \text{kN}$$
> $$\sum M_{\text{cut}} = 0: \quad M + \left(\frac{1}{3}x^2\right)\left(\frac{x}{3}\right) - 9x = 0 \implies M(x) = \left(9x - \frac{x^3}{9}\right)\ \text{kN}\cdot\text{m}$$
>
> **Step 3: Locate zero shear and compute $M_{\max}$**
> $$V(x_0) = 9 - \frac{x_0^2}{3} = 0 \implies x_0 = \sqrt{27} = 5.196\ \text{m} \approx 5.20\ \text{m}$$
> $$M_{\max} = 9(5.196\ \text{m}) - \frac{(5.196\ \text{m})^3}{9} = 31.18\ \text{kN}\cdot\text{m} \approx 31.2\ \text{kN}\cdot\text{m}$$
>
> > [!success] Answer
> > $V(x) = 9 - x^2/3\ \text{kN}$, $M(x) = 9x - x^3/9\ \text{kN}\cdot\text{m}$, and $M_{\max} = 31.2\ \text{kN}\cdot\text{m}$ at $x = 5.20\ \text{m}$.

---

## 3. Differential relations between load, shear, and moment

### 3.1 Differential and integral rules for $w(x)$, $V(x)$, and $M(x)$

Writing and re-cutting algebraic equations across three or four beam segments is slow and error-prone. Equilibrium of a differential element $\Delta x$ between concentrated loads yields direct calculus links among load intensity $w(x)$, shear $V(x)$, and bending moment $M(x)$ *(Hibbeler pp. 370–372)*:

$$\frac{dV}{dx} = w(x) \quad \Longleftrightarrow \quad \Delta V = V_2 - V_1 = \int_{x_1}^{x_2} w(x)\,dx$$

$$\frac{dM}{dx} = V(x) \quad \Longleftrightarrow \quad \Delta M = M_2 - M_1 = \int_{x_1}^{x_2} V(x)\,dx$$

Here $w(x)$ is **positive when acting upward**. Because nearly all gravity loads act **downward**, a downward uniform load of magnitude $w_0$ gives $w(x) = -w_0$, so the shear diagram slopes **downward** at rate $-w_0$ *(Hibbeler pp. 370–372)*.

> [!info] Sign-Conscious Differential & Jump Rules (Upward $w(x) > 0$)
> At any point free of concentrated loads or couples, the slope of the SFD equals the load intensity and the slope of the BMD equals the shear; integrating across an interval adds the corresponding diagram area *(Hibbeler pp. 370–372)*.
>
> Formula: $\dfrac{dV}{dx} = w(x)$, $\quad \dfrac{dM}{dx} = V$, $\quad \Delta V_{\text{point}} = +F_{\uparrow}$, $\quad \Delta M_{\text{couple}} = +M_{0,\text{CW}}$
>
> Units: $w$ in $\text{N/m}, \text{kN/m}$; $V$ in $\text{N}, \text{kN}$; $M$ in $\text{N}\cdot\text{m}, \text{kN}\cdot\text{m}$

![[stat-5-03.png|480]]
*Left: differential beam element of length $\Delta x$ establishing $dV/dx = w(x)$, $dM/dx = V$, and concentrated jump rules. Right: graphical construction of SFD and BMD by areas for Worked Example 6b. (Adapted from Hibbeler Figs. 7–13, 7–14, and 7–16, pp. 370–374.)*

> [!tip] Quick fact
> - **Polynomial degree ladder:** if distributed load $w(x)$ has degree $n$, then $V(x)$ has degree $n + 1$ and $M(x)$ has degree $n + 2$ ($w = 0 \to V$ constant $\to M$ linear; $w$ constant $\to V$ linear $\to M$ parabolic; $w$ linear $\to V$ parabolic $\to M$ cubic) *(Hibbeler p. 372)*.
> - **Point-load jump:** an upward force $F$ jumps $V$ **up** by $+F$; a downward force jumps $V$ **down** by $-F$ *(Hibbeler p. 371)*.
> - **Couple-moment jump:** a **clockwise** external couple $M_0$ jumps $M$ **up** by $+M_0$ while leaving $V$ unaffected; a **counterclockwise** couple jumps $M$ **down** by $-M_0$ *(Hibbeler p. 372)*.
> - **Local extrema:** $M$ attains a local maximum or minimum wherever $V = 0$ (or crosses zero) *(Hibbeler p. 371)*.

### 3.2 Standard beam formulas for board speed

Many MESL board MCQs ask directly for the location or magnitude of maximum shear and bending moment on standard beams *(DAY 19 TH #23, #24, #43)*. Every entry in the table below follows directly from integrating $V$ and $M$ once.

| Beam & Loading (Span $L$) | Wall / End Reactions | Max Shear $\lvert V_{\max}\rvert$ & Location | Max Moment $\lvert M_{\max}\rvert$ & Location |
|---|---|---|---|
| Simply supported, UDL $w$ | $R_A = R_B = \dfrac{wL}{2}$ | $\dfrac{wL}{2}$ at supports | $+\dfrac{wL^2}{8}$ at midspan ($x = L/2$) |
| Simply supported, center load $P$ | $R_A = R_B = \dfrac{P}{2}$ | $\dfrac{P}{2}$ everywhere | $+\dfrac{PL}{4}$ at midspan ($x = L/2$) |
| Simply supported, offset load $P$ at $(a, b)$ | $R_A = \dfrac{Pb}{L},\ R_B = \dfrac{Pa}{L}$ | $\max(R_A, R_B)$ | $+\dfrac{Pab}{L}$ under load $P$ |
| Cantilever, tip load $P$ | $R_{\text{wall}} = P$, $M_{\text{wall}} = PL$ | $P$ everywhere | $-PL$ at fixed wall |
| Cantilever, full UDL $w$ | $R_{\text{wall}} = wL$, $M_{\text{wall}} = \dfrac{wL^2}{2}$ | $wL$ at fixed wall | $-\dfrac{wL^2}{2}$ at fixed wall |
| Cantilever, triangular ($0$ free $\to w_0$ wall) | $R_{\text{wall}} = \dfrac{w_0 L}{2}$, $M_{\text{wall}} = \dfrac{w_0 L^2}{6}$ | $\dfrac{w_0 L}{2}$ at fixed wall | $-\dfrac{w_0 L^2}{6}$ at fixed wall |

> [!example] Worked Example 6. Graphical SFD and BMD by areas (Hibbeler Examples 7.8 & 7.9)
> Using the graphical (area) method, construct the shear and moment values at key stations for:
> (a) **Cantilever beam** $AB$ ($4\text{ m}$ long, free at $A$ at $x=0$, fixed at $B$ at $x=4\text{ m}$) carrying a downward $2\text{-kN}$ load at $A$ and a downward $1.5\text{-kN/m}$ UDL on $2\text{ m} \le x \le 4\text{ m}$. *(Hibbeler p. 373)*
> (b) **Overhanging beam** $ABC$ ($6\text{ m}$ total: pin at $A$ at $x=0$, roller at $B$ at $x=4\text{ m}$, free tip $C$ at $x=6\text{ m}$) carrying a downward $4\text{-kN/m}$ UDL on overhang $BC$ ($4\text{ m} \le x \le 6\text{ m}$). *(Hibbeler p. 374)*
>
> **Basis.** Track $\Delta V = \int w\,dx$ and $\Delta M = \int V\,dx$ from left to right after finding reactions.
>
> **Part (a): Cantilever beam**
> **Step 1 (a): Wall reactions at $B$ and SFD values**
> $$B_y = 2\ \text{kN} + (1.5\ \text{kN/m})(2\ \text{m}) = 5.00\ \text{kN}\ (\uparrow)$$
> At $x = 0^+$: $2\text{ kN}$ downward jumps $V$ to $-2.00\ \text{kN}$. On $0 < x < 2\text{ m}$, $w = 0$, so $V = -2.00\ \text{kN}$ (constant).
> On $2\text{ m} \le x \le 4\text{ m}$, $w = -1.5\ \text{kN/m}$:
> $$V(4^-) = -2.00\ \text{kN} - (1.5\ \text{kN/m})(2\ \text{m}) = -5.00\ \text{kN}$$
> Support $B_y = +5.00\ \text{kN}$ closes $V$ back to $0$.
>
> **Step 2 (a): BMD by shear areas ($M(0) = 0$)**
> $$M(2\ \text{m}) = 0 + (-2.00\ \text{kN})(2\ \text{m}) = -4.00\ \text{kN}\cdot\text{m}$$
> $$M(4\ \text{m}) = -4.00\ \text{kN}\cdot\text{m} + \frac{-2.00 + (-5.00)}{2}\ \text{kN}\cdot(2\ \text{m}) = -11.00\ \text{kN}\cdot\text{m}$$
>
> **Part (b): Overhanging beam**
> **Step 1 (b): Support reactions and SFD values**
> Resultant on $BC$: $W_{BC} = (4\ \text{kN/m})(2\ \text{m}) = 8.00\ \text{kN}$ at $x = 5\text{ m}$.
> $$\sum M_A = 0: \quad B_y(4\ \text{m}) - (8.00\ \text{kN})(5\ \text{m}) = 0 \implies B_y = 10.0\ \text{kN}\ (\uparrow)$$
> $$\sum F_y = 0: \quad A_y + 10.0\ \text{kN} - 8.00\ \text{kN} = 0 \implies A_y = -2.00\ \text{kN}\ (2.00\ \text{kN}\ \downarrow)$$
> At $x = 0^+$: $V = -2.00\ \text{kN}$ (constant to $x = 4^-$). At $x = 4\text{ m}$, $B_y = +10.0\ \text{kN}$ jumps $V$ from $-2.00$ to $+8.00\ \text{kN}$. Over $4\text{ m} \le x \le 6\text{ m}$, $V$ drops linearly to $8.00 - 4(2) = 0$.
>
> **Step 2 (b): BMD by shear areas ($M(0) = 0$)**
> $$M(4\ \text{m}) = 0 + (-2.00\ \text{kN})(4\ \text{m}) = -8.00\ \text{kN}\cdot\text{m}$$
> $$M(6\ \text{m}) = -8.00\ \text{kN}\cdot\text{m} + \frac{1}{2}(+8.00\ \text{kN})(2\ \text{m}) = 0\ \text{kN}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $V_{\max} = -5.00\ \text{kN}$ and $M_{\max} = -11.0\ \text{kN}\cdot\text{m}$ at wall $B$ ($M = -4.00\ \text{kN}\cdot\text{m}$ at $x = 2\text{ m}$). (b) $V$ jumps from $-2.00\ \text{kN}$ to $+8.00\ \text{kN}$ at $B$; $M_{\min} = -8.00\ \text{kN}\cdot\text{m}$ at roller $B$ and closes parabolically to $0$ at free tip $C$.

---

## 4. Cables under concentrated loads and parabolic cables

### 4.1 Cables supporting concentrated loads

A **flexible, inextensible cable** offers zero bending resistance ($M = 0$) and keeps a constant length under load, so the internal force at every point is purely **axial tension $T$ tangent to the cable curve** *(Hibbeler p. 381)*. When cable self-weight is negligible compared to discrete suspended point loads $P_1, P_2, \dots$, the cable forms straight-line segments with uniform tension inside each segment.

> [!info] Constant Horizontal Tension Component ($F_H$)
> When all intermediate loads on a flexible cable act vertically, horizontal equilibrium of every joint and every cut segment forces the horizontal component of cable tension to stay constant across the entire span *(Hibbeler pp. 382–385)*.
>
> Formula: $T \cos\theta = F_H = \text{constant} = A_x = E_x$, $\quad T = \dfrac{F_H}{\cos\theta} = \sqrt{F_H^2 + F_V^2}$
>
> Units: $\text{N}$, $\text{kN}$ ($\text{lb}$, $\text{kg}_f$)

Because $T = F_H / \cos\theta$ and $F_H$ is constant, **maximum tension always occurs in the steepest segment** (largest slope angle $\theta$ from horizontal), typically next to the higher support *(Hibbeler p. 383)*. Knowing one sag (such as $y_C$) supplies the extra geometric equation needed to solve $F_H$ by taking moments about that joint, after which every segment angle and tension follows from joint equilibrium.

![[stat-5-04.png|480]]
*Left: multi-segment cable carrying discrete vertical loads (Worked Example 7, Hibbeler Fig. 7–19) with constant $F_H = 6.33\ \text{kN}$. Right: parabolic suspension cable under uniform horizontal load $w_0$, showing span $L$, sag $d$ ($h$), lowest-point horizontal tension $H$, and maximum support tension $T_{\max}$.*

> [!example] Worked Example 7. Cable subjected to concentrated loads (Hibbeler Example 7.11)
> A cable anchored at level supports $A$ and $E$ ($18\text{ m}$ apart) carries vertical downward loads of $4\text{ kN}$ at $B$ ($3\text{ m}$ from $A$), $15\text{ kN}$ at $C$ ($5\text{ m}$ right of $B$, with known sag $y_C = 12\text{ m}$), and $3\text{ kN}$ at $D$ ($8\text{ m}$ right of $C$, $2\text{ m}$ left of $E$). Determine the tension in every segment and the sags $y_B$ and $y_D$. *(Hibbeler pp. 382–383)*
>
> **Basis.** Weightless straight cable segments; global equilibrium finds $A_y, E_y$, then cutting at $C$ finds $F_H = A_x = E_x$.
>
> **Step 1: Global equilibrium for vertical support reactions $A_y, E_y$**
> $$\sum M_E = 0: \quad -A_y(18\ \text{m}) + (4\ \text{kN})(15\ \text{m}) + (15\ \text{kN})(10\ \text{m}) + (3\ \text{kN})(2\ \text{m}) = 0$$
> $$A_y = \frac{60 + 150 + 6}{18} = 12.00\ \text{kN}$$
> $$\sum F_y = 0: \quad 12.00 - 4 - 15 - 3 + E_y = 0 \implies E_y = 10.00\ \text{kN}$$
>
> **Step 2: Cut at $C$ ($y_C = 12\text{ m}$ below $A$) to find constant horizontal force $F_H$**
> Keep left free-body $ABC$ ($x_C = 8\text{ m}$, $4\text{ kN}$ at $5\text{ m}$ left of $C$):
> $$\sum M_C = 0: \quad F_H(12\ \text{m}) - (12.00\ \text{kN})(8\ \text{m}) + (4\ \text{kN})(5\ \text{m}) = 0 \implies F_H = \frac{96 - 20}{12} = 6.333\ \text{kN}$$
>
> **Step 3: Solve each segment via $T = \sqrt{F_H^2 + V_{\text{seg}}^2}$ and $\theta = \tan^{-1}(V_{\text{seg}}/F_H)$**
> - **Segment $AB$** ($V_{AB} = A_y = 12.00\ \text{kN}$):
>   $$T_{AB} = \sqrt{(6.333\ \text{kN})^2 + (12.00\ \text{kN})^2} = 13.57\ \text{kN}, \quad \theta_{AB} = \tan^{-1}\left(\frac{12.00}{6.333}\right) = 62.18^\circ$$
> - **Segment $BC$** ($V_{BC} = 12.00 - 4 = 8.00\ \text{kN}$):
>   $$T_{BC} = \sqrt{(6.333\ \text{kN})^2 + (8.00\ \text{kN})^2} = 10.20\ \text{kN}, \quad \theta_{BC} = \tan^{-1}\left(\frac{8.00}{6.333}\right) = 51.63^\circ$$
> - **Segment $CD$** ($V_{CD} = E_y - 3 = 7.00\ \text{kN}$):
>   $$T_{CD} = \sqrt{(6.333\ \text{kN})^2 + (7.00\ \text{kN})^2} = 9.44\ \text{kN}, \quad \theta_{CD} = \tan^{-1}\left(\frac{7.00}{6.333}\right) = 47.86^\circ$$
> - **Segment $ED$** ($V_{ED} = E_y = 10.00\ \text{kN}$):
>   $$T_{ED} = \sqrt{(6.333\ \text{kN})^2 + (10.00\ \text{kN})^2} = 11.84\ \text{kN}, \quad \theta_{ED} = \tan^{-1}\left(\frac{10.00}{6.333}\right) = 57.65^\circ$$
>
> **Step 4: Compute unknown sags $y_B$ and $y_D$**
> $$y_B = (3\ \text{m})\tan(62.18^\circ) = 5.68\ \text{m}, \qquad y_D = (2\ \text{m})\tan(57.65^\circ) = 3.16\ \text{m}$$
>
> > [!success] Answer
> > $T_{AB} = 13.6\ \text{kN}$ (maximum, steepest segment), $T_{BC} = 10.2\ \text{kN}$, $T_{CD} = 9.44\ \text{kN}$, $T_{ED} = 11.8\ \text{kN}$; sags $y_B = 5.68\ \text{m}$ and $y_D = 3.16\ \text{m}$.

### 4.2 Parabolic cables (uniform horizontal load)

When a weightless cable supports a load distributed uniformly **along the horizontal projection $x$** ($w(x) = w_0$, such as a suspension-bridge roadway or suspended horizontal pipe), equilibrium of a differential segment gives *(Hibbeler pp. 384–387)*:

$$\frac{d(T\cos\theta)}{dx} = 0 \implies T\cos\theta = F_H = H, \qquad \frac{dy}{dx} = \tan\theta = \frac{1}{H}\int w_0\,dx$$

Placing the origin $(0,0)$ at the lowest point ($dy/dx = 0$ at $x=0$) and integrating twice yields the **parabolic cable profile** *(Hibbeler p. 386)*:

$$y = \frac{w_0}{2H}x^2 = \frac{4d}{L^2}x^2$$

Notice the notation pair across our two sources: *Hibbeler* denotes sag by $h$, horizontal tension by $F_H$, and arc length by $\mathcal{L}$, whereas *Capote & Mandawe* (pp. 346–347) and Philippine board problems denote sag by $d$, lowest-point tension by $H$, load intensity by $w$ (or printed $W$), and total parabolic cable length by $S$. Both notations represent the exact same equations:

- **Symmetrical supports (span $L$, sag $d$, lowest point at midspan $x = L/2$):**
  $$H = \frac{w_0 L^2}{8d}, \qquad T_{\max} = \sqrt{H^2 + \left(\frac{w_0 L}{2}\right)^2} = \frac{w_0 L}{2}\sqrt{1 + \left(\frac{L}{4d}\right)^2}$$
- **Cable length for symmetrical supports (exact vs. board series approximation):**
  $$S_{\text{exact}} = \frac{L}{2}\left[\sqrt{1 + m^2} + \frac{1}{m}\ln\left(m + \sqrt{1 + m^2}\right)\right], \quad m = \frac{4d}{L} = \tan\theta_{\max} = \frac{w_0 L}{2H}$$
  $$S_{\text{approx}} \approx L + \frac{8d^2}{3L} - \frac{32d^4}{5L^3} \quad \text{(accurate to } < 0.01\%\text{ when } d/L \le 0.1\text{)}$$
  Note that $\ln(m + \sqrt{1+m^2}) = \sinh^{-1}(m)$, so Capote's exact formula (p. 346) is algebraically identical to Hibbeler's Eq. in Example 7.12 (p. 387).[^capote-parabolic-symbols]
- **Unsymmetrical supports (horizontal distances $x_1, x_2$ from lowest point, sags $d_1, d_2$, with $x_1 + x_2 = L$):**
  $$H = \frac{w_0 x_1^2}{2d_1} = \frac{w_0 x_2^2}{2d_2} \implies \frac{x_1}{\sqrt{d_1}} = \frac{x_2}{\sqrt{d_2}}$$
  $$T_A = \sqrt{(w_0 x_1)^2 + H^2}, \qquad T_B = \sqrt{(w_0 x_2)^2 + H^2}, \qquad S = S_1 + S_2$$
  where each half-span $S_i$ uses the symmetrical formula evaluated with $L_i = 2x_i$ and $d_i$ *(Capote & Mandawe pp. 346–347)*.

> [!tip] Quick fact
> - **Parabolic quick check:** for symmetrical supports, $H = w_0 L^2/(8d)$, maximum vertical shear at each support is $V_{\max} = w_0 L/2$, and $T_{\max} = \sqrt{H^2 + V_{\max}^2}$ *(Capote & Mandawe pp. 346–347)*.
> - **Span-to-sag board rule:** if the load is distributed along the cable's **own length** rather than horizontally, use the parabolic model only when $L/d > 10$; whenever $L/d \le 10$, use the **catenary** equations in §5 *(Capote & Mandawe p. 347)*.

> [!example] Worked Example 8. Parabolic cable carrying a suspended river pipeline (DAY 19 Lecture #21 / Take-Home #61)
> A pipeline crossing a river is suspended from a steel cable stretched between posts $100\text{ m}$ apart. The weight of the pipe and cable is $15\text{ kg}_f/\text{m}$ assumed to be uniformly distributed horizontally, and the allowed sag is $2\text{ m}$. Find the tension at the posts and the length of steel cable required between posts. *(DAY 19 Lecture #21)*
>
> **Basis.** Uniform horizontal load ($w_0 = 15\ \text{kg}_f/\text{m}$) on symmetrical supports ($L = 100\text{ m}$, $d = 2\text{ m}$) defines a parabolic cable; Philippine board convention retains kilogram-force ($\text{kg}$ or $\text{kg}_f$) directly.[^board-kgf]
>
> **Step 1: Compute lowest-point horizontal tension $H$ and end vertical shear $V_{\max}$**
> $$H = \frac{w_0 L^2}{8d} = \frac{(15\ \text{kg}_f/\text{m})(100\ \text{m})^2}{8(2\ \text{m})} = 9375\ \text{kg}_f$$
> $$V_{\max} = \frac{w_0 L}{2} = \frac{(15\ \text{kg}_f/\text{m})(100\ \text{m})}{2} = 750\ \text{kg}_f$$
>
> **Step 2: Compute maximum tension at the posts**
> $$T_{\max} = \sqrt{H^2 + V_{\max}^2} = \sqrt{(9375\ \text{kg}_f)^2 + (750\ \text{kg}_f)^2} = 9404.95\ \text{kg}_f \approx 9{,}405\ \text{kg}_f$$
>
> **Step 3: Compute required cable length**
> Using the series approximation (since $d/L = 0.02 \ll 0.1$):
> $$S \approx L + \frac{8d^2}{3L} - \frac{32d^4}{5L^3} = 100\ \text{m} + \frac{8(2\ \text{m})^2}{3(100\ \text{m})} - \frac{32(2\ \text{m})^4}{5(100\ \text{m})^3} = 100 + 0.10667 - 0.00010 = 100.11\ \text{m}$$
> Exact check with $m = 4(2)/100 = 0.08$: $S_{\text{exact}} = \frac{100}{0.16}[0.08\sqrt{1+0.08^2} + \ln(0.08 + \sqrt{1+0.08^2})] = 100.1066\ \text{m}$.
>
> > [!success] Answer
> > Tension at the posts $T_{\max} = 9{,}405\ \text{kg}_f$ ($92.26\ \text{kN}$); required cable length $S = 100.11\ \text{m}$.

> [!example] Worked Example 9. Allowable pole spacing with factor of safety (DAY 19 Lecture #22 / Take-Home #87)
> Determine the allowable spacing of poles designed to carry an aluminum cable weighing $0.03\ \text{kg}_f/\text{m}$ distributed horizontally if the maximum allowable tension at the lowest point before applying safety factor is $1250\ \text{kg}_f$ (with $\text{FS} = 2$) and the allowable sag is $0.5\text{ m}$. *(DAY 19 Lecture #22)*
>
> **Basis.** Parabolic cable with symmetrical supports. Divide the limiting lowest-point tension by $\text{FS} = 2$ to get allowable horizontal tension $H_{\text{allow}}$, then solve $H_{\text{allow}} = w_0 L^2/(8d)$ for span $L$.[^day19-th50-typo]
>
> **Step 1: Determine allowable horizontal tension $H_{\text{allow}}$**
> $$H_{\text{allow}} = \frac{1250\ \text{kg}_f}{2} = 625\ \text{kg}_f$$
>
> **Step 2: Solve the parabolic tension relation for allowable span $L$**
> $$L = \sqrt{\frac{8 d H_{\text{allow}}}{w_0}} = \sqrt{\frac{8(0.5\ \text{m})(625\ \text{kg}_f)}{0.03\ \text{kg}_f/\text{m}}} = \sqrt{83{,}333.33\ \text{m}^2} = 288.68\ \text{m}$$
>
> > [!success] Answer
> > Allowable pole spacing $L = 288.68\ \text{m}$ (board choice $288.67\ \text{m}$).

---

## 5. Catenary cables (self-weight along arc length)

### 5.1 Governing equations and Capote's directrix coordinate

When a uniform heavy cable (such as a power transmission line, mooring chain, or deep-sag steel rope) carries **only its own weight $w$ per unit arc length $s$**, vertical equilibrium along differential arc length $ds$ replaces $w(x)\,dx$ with $w_0\,ds$ *(Hibbeler pp. 388–391)*:

$$T\cos\theta = F_H = H, \qquad T\sin\theta = \int w_0\,ds = w_0 s, \qquad \frac{dy}{dx} = \frac{w_0 s}{H}$$

Integrating $ds = \sqrt{dx^2 + dy^2}$ with origin $(0,0)$ at the lowest point gives *Hibbeler*'s **catenary equations** *(Hibbeler pp. 390–391)*:

$$s = c\sinh\left(\frac{x}{c}\right), \qquad y_{\text{Hib}} = c\left[\cosh\left(\frac{x}{c}\right) - 1\right], \qquad c \equiv \frac{H}{w_0}$$

Philippine board reviewers (*Capote & Mandawe*, pp. 347–350) shift the $y$-axis downward by distance $c = H/w$ so $y = 0$ sits on a horizontal **directrix** at distance $c$ ("minimum clearance") below the lowest point of the cable.[^catenary-origin] Under that directrix convention:

> [!info] Catenary Relations (Directrix Origin, Capote & Mandawe)
> Define the catenary parameter (minimum clearance below lowest point) as $c = H/w$, and measure support height $y = c + d$ upward from the directrix ($d$ = sag below the support). Then every catenary variable obeys hyperbolic or Pythagorean identities *(Capote & Mandawe pp. 348–349; Hibbeler pp. 390–391)*:
>
> Formula: $H = wc$, $\quad T = wy = w(c + d)$, $\quad y = c\cosh\!\left(\dfrac{x}{c}\right)$, $\quad s = c\sinh\!\left(\dfrac{x}{c}\right)$, $\quad s^2 = y^2 - c^2$, $\quad x = c\ln\!\left(\dfrac{s + y}{c}\right)$
>
> Units: $c, d, x, y, s$ in $\text{m}$ ($\text{ft}$); $w$ in $\text{N/m}, \text{kg}_f/\text{m}$ ($\text{lb/ft}$); $H, T$ in $\text{N}, \text{kg}_f$ ($\text{lb}$)

For **unsymmetrical supports** at heights $y_1 = c + d_1$ and $y_2 = c + d_2$ above the directrix, apply the same equations separately to each side of the lowest point: $s_1^2 = y_1^2 - c^2$, $s_2^2 = y_2^2 - c^2$, total length $S_{\text{total}} = s_1 + s_2$, and total span $L = x_1 + x_2$ with $x_i = c\ln\bigl((s_i + y_i)/c\bigr)$ *(Capote & Mandawe p. 349)*.

![[stat-5-05.png|480]]
*Left: catenary geometry showing Capote's directrix coordinate $y = c + d$ vs. Hibbeler's vertex origin ($y_{\text{Hib}} = y - c$), minimum clearance $c = H/w$, and half-arc length $s = c\sinh(x/c)$. Right: percentage deviation in $T_{\max}$ and cable length $S$ between parabolic and catenary models versus span-to-sag ratio $L/d$.*

> [!tip] Quick fact
> - **Board criterion ($L/d \le 10$):** use the **catenary** equations whenever self-weight is uniform along the cable length and the span-to-sag ratio is $L/d \le 10$ *(Capote & Mandawe p. 347)*.
> - **Closed-form algebraic shortcuts (zero iteration!):**
>   1. Given total length $2s$ and maximum tension $T_{\max}$: $y = T_{\max}/w$, then $c = \sqrt{y^2 - s^2}$, $d = y - c$, $H = wc$, and $L = 2c\ln\bigl((s+y)/c\bigr)$.
>   2. Given total length $2s$ and sag $d$: substitute $y = c + d$ into $s^2 = y^2 - c^2$ to get $c = \dfrac{s^2 - d^2}{2d}$ directly!

> [!example] Worked Example 10. Catenary deflection curve, length, and maximum tension (Hibbeler Example 7.13)
> A uniform cable with weight per unit length $w_0 = 5\ \text{N/m}$ hangs between level supports $L = 20\text{ m}$ apart with sag $h = 6\text{ m}$. Find the deflection curve $y(x)$, total cable length $\mathcal{L}$, and maximum tension $T_{\max}$. *(Hibbeler pp. 390–391)*
>
> **Basis.** Span-to-sag ratio $L/h = 20/6 = 3.33 \le 10$, so catenary analysis applies. Symmetrical supports give $x = L/2 = 10\text{ m}$ at the support.
>
> **Step 1: Solve the transcendental catenary equation for $F_H$ (and $c = F_H/w_0$)**
> $$h = \frac{F_H}{w_0}\left[\cosh\left(\frac{w_0 x}{F_H}\right) - 1\right] \implies 6\ \text{m} = \frac{F_H}{5\ \text{N/m}}\left[\cosh\left(\frac{50\ \text{N}}{F_H}\right) - 1\right]$$
> Solving numerically (or by calculator `SOLVE` / trial): $F_H = 45.95\ \text{N}$, so $c = \frac{45.95\ \text{N}}{5\ \text{N/m}} = 9.189\ \text{m}$.
>
> **Step 2: Write the vertex-origin deflection curve and find total length $\mathcal{L}$**
> $$y_{\text{Hib}}(x) = 9.19\left[\cosh(0.109 x) - 1\right]\ \text{m}$$
> $$\frac{\mathcal{L}}{2} = c\sinh\left(\frac{x}{c}\right) = (9.189\ \text{m})\sinh\left(\frac{10\ \text{m}}{9.189\ \text{m}}\right) = 12.094\ \text{m} \implies \mathcal{L} = 24.19\ \text{m} \approx 24.2\ \text{m}$$
>
> **Step 3: Compute maximum tension at the support**
> $$T_{\max} = w_0(c + h) = (5\ \text{N/m})(9.189\ \text{m} + 6\ \text{m}) = 75.95\ \text{N} \approx 75.9\ \text{N}$$
> (Equivalently, $\tan\theta_{\max} = \frac{w_0(\mathcal{L}/2)}{F_H} = \frac{5(12.094)}{45.95} = 1.316 \implies \theta_{\max} = 52.8^\circ$, $T_{\max} = \frac{45.95}{\cos 52.8^\circ} = 75.9\ \text{N}$.)
>
> > [!success] Answer
> > $y_{\text{Hib}} = 9.19[\cosh(0.109 x) - 1]\ \text{m}$, total length $\mathcal{L} = 24.2\ \text{m}$, and $T_{\max} = 75.9\ \text{N}$.

> [!example] Worked Example 11. Catenary tension and length from span and sag (DAY 19 Lecture #23 / Take-Home #3)
> A cable weighing $150\ \text{N/m}$ has a span of $180\text{ m}$ and a sag of $45\text{ m}$ between level supports. Find the maximum tension and the total length of the cable. *(DAY 19 Lecture #23 / Take-Home #3)*
>
> **Basis.** Span-to-sag ratio $L/d = 180/45 = 4.0 \le 10$, so catenary analysis applies with $x = L/2 = 90\text{ m}$ and $y = c + 45$.
>
> **Step 1: Solve for catenary parameter $c$**
> $$y - c = d \implies c\left[\cosh\left(\frac{90\ \text{m}}{c}\right) - 1\right] = 45\ \text{m}$$
> Testing $c = 95\text{ m}$ gives $95[\cosh(0.9474) - 1] = 45.92\ \text{m}$; testing $c = 97\text{ m}$ gives $44.83\ \text{m}$; refining gives $c = 96.689\ \text{m}$.
>
> **Step 2: Compute maximum tension at the supports**
> $$y = c + d = 96.689\ \text{m} + 45\ \text{m} = 141.689\ \text{m}$$
> $$T_{\max} = w y = (150\ \text{N/m})(141.689\ \text{m}) = 21{,}253.3\ \text{N}$$
>
> **Step 3: Compute total cable length $S_{\text{total}} = 2s$**
> $$s = \sqrt{y^2 - c^2} = \sqrt{(141.689\ \text{m})^2 - (96.689\ \text{m})^2} = 103.571\ \text{m}$$
> $$S_{\text{total}} = 2s = 2(103.571\ \text{m}) = 207.14\ \text{m}$$
>
> > [!success] Answer
> > $T_{\max} = 21{,}253\ \text{N}$ (board option $21{,}253.5\ \text{N}$) and total cable length $S_{\text{total}} = 207.14\ \text{m}$.

> [!example] Worked Example 12. Closed-form catenary from total length and maximum tension (DAY 19 Lecture #24 / Take-Home #4)
> A uniform cable $180\text{ m}$ long, weighing $60\ \text{N}$ per linear meter, is suspended between supports at the same elevation. If the maximum tension in the cable is $9000\ \text{N}$, determine the sag, tension at the lowest point, and horizontal distance between supports. *(DAY 19 Lecture #24 / Take-Home #4)*
>
> **Basis.** Total length $2s = 180\text{ m}$ ($s = 90\text{ m}$), $w = 60\ \text{N/m}$, and $T_{\max} = 9000\ \text{N}$ allow an exact algebraic solution with no iteration.
>
> **Step 1: Find support directrix height $y$ and parameter $c$**
> $$y = \frac{T_{\max}}{w} = \frac{9000\ \text{N}}{60\ \text{N/m}} = 150.0\ \text{m}$$
> $$c = \sqrt{y^2 - s^2} = \sqrt{(150.0\ \text{m})^2 - (90.0\ \text{m})^2} = 120.0\ \text{m}$$
>
> **Step 2: Find sag $d$ and lowest-point tension $H$**
> $$d = y - c = 150.0\ \text{m} - 120.0\ \text{m} = 30.0\ \text{m}$$
> $$H = w c = (60\ \text{N/m})(120.0\ \text{m}) = 7200\ \text{N}$$
>
> **Step 3: Find horizontal span $L = 2x$**
> $$x = c\ln\left(\frac{s + y}{c}\right) = (120.0\ \text{m})\ln\left(\frac{90.0\ \text{m} + 150.0\ \text{m}}{120.0\ \text{m}}\right) = (120.0\ \text{m})\ln(2) = 83.178\ \text{m}$$
> $$L = 2x = 2(83.178\ \text{m}) = 166.36\ \text{m}$$
>
> > [!success] Answer
> > Sag $d = 30.0\ \text{m}$, tension at lowest point $H = 7200\ \text{N}$, and span $L = 166.36\ \text{m}$ (board choice $166.355\ \text{m}$).

---

## 6. Self-checks

> [!question]- 1. On a simply supported beam carrying a uniformly distributed load $w$, where do the maximum shear force and maximum bending moment occur? (DAY 19 TH #24, #43)
> > [!success]- Answer
> > Maximum shear $\lvert V_{\max}\rvert = wL/2$ occurs at the **supports**, where the support reactions act. Maximum bending moment $M_{\max} = wL^2/8$ occurs at the **center** ($x = L/2$), where $V = 0$ so $dM/dx = 0$.

> [!question]- 2. A cantilever beam carries a triangular load increasing linearly from zero at the free end to $w_0$ at the fixed wall. What is the vertical wall reaction compared to the total load, and where is $M_{\max}$? (DAY 19 TH #23)
> > [!success]- Answer
> > By vertical equilibrium ($\sum F_y = 0$), the wall's vertical reaction **equals the entire total load** $W = \frac{1}{2}w_0 L$ (never half the load). Maximum bending moment $\lvert M_{\max}\rvert = w_0 L^2/6$ occurs at the **fixed end** rather than at midspan.

> [!question]- 3. A beam passes across a concentrated counterclockwise couple $M_0 = 12\ \text{kN}\cdot\text{m}$ at midspan. How do the SFD and BMD change as you cross $M_0$ from left to right?
> > [!success]- Answer
> > The shear diagram $V(x)$ is **continuous** across a pure couple ($\Delta V = 0$), whereas the bending moment diagram jumps **downward** by $12\ \text{kN}\cdot\text{m}$ ($\Delta M = -12\ \text{kN}\cdot\text{m}$ for a CCW couple; $+M_0$ for a CW couple).

> [!question]- 4. A flexible cable supports two unequal vertical loads $P_1$ and $P_2$ at different heights between supports at the same elevation. Which segment carries the largest tension, and why?
> > [!success]- Answer
> > Because horizontal tension $F_H = T\cos\theta$ is constant across all segments, $T = F_H/\cos\theta$ is largest in the segment with the **steepest slope angle $\theta$**, which is the segment with the largest vertical shear force ($V_{\text{seg}}$) adjacent to the higher support reaction.

> [!question]- 5. A uniform cable $800\text{ m}$ long weighing $0.4\ \text{kg}_f/\text{m}$ hangs symmetrically with a sag of $80\text{ m}$ (DAY 19 TH #51). Can you find $T_{\max}$ without solving a transcendental $\cosh$ equation?
> > [!success]- Answer
> > Yes. With half-length $s = 400\text{ m}$ and sag $d = 80\text{ m}$, substitute $y = c + d$ into $s^2 = y^2 - c^2$: $c = \dfrac{s^2 - d^2}{2d} = \dfrac{400^2 - 80^2}{2(80)} = 960\ \text{m}$; then $y = 960 + 80 = 1040\ \text{m}$ and $T_{\max} = wy = (0.4)(1040) = 416\ \text{kg}_f$.

> [!question]- 6. If a uniform self-weighted cable has span $L = 120\text{ m}$ and sag $d = 4\text{ m}$, which cable model is appropriate for a quick board calculation, and why?
> > [!success]- Answer
> > Because the span-to-sag ratio is $L/d = 120/4 = 30 > 10$, the shallow-sag **parabolic** approximation agrees with the exact catenary within well under $1\%$ and avoids $\cosh$ iteration while giving $H = wL^2/(8d)$ directly.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Internal $N$, $V$, $M$ at one cross section
- **Spot it:** gives a beam, cantilever, or frame and asks for $N, V, M$ at a named point $C$ (or just left/right of a load).
- **3-Minute Steps:**
  1. Check if the free-end segment avoids reactions; otherwise find reactions on the whole member first.
  2. Cut at $C$, replace distributed loads on the kept segment *only after* cutting, and draw $N, V, M$ in their positive sign-convention directions.
  3. Solve $\sum F_x = 0 \to N$, $\sum F_y = 0 \to V$, and $\sum M_C = 0 \to M$.
- **Traps & conventions:** Never replace a distributed load across the whole beam before cutting through it. Keep free-vector couples in their exact positions once you cut.
- **Sanity check:** $N = 0$ on straight beams with only vertical loads; $M$ is continuous across point loads while $V$ jumps by $-P$.

### Pattern 2: Shear and bending-moment diagrams (SFD/BMD) & $M_{\max}$
- **Spot it:** asks for $V_{\max}$, $M_{\max}$, or the position $x$ of zero shear or maximum moment on a loaded beam.
- **3-Minute Steps:**
  1. For standard symmetric/cantilever cases, pull directly from the §3.2 table ($wL^2/8$, $PL/4$, $wL^2/2$, $w_0 L^2/6$).
  2. Otherwise compute left reaction $A_y$, march left-to-right adding point jumps ($\Delta V = F$) and load areas ($\Delta V = \int w\,dx$) to locate where $V(x) = 0$.
  3. Integrate the positive SFD area up to that zero-shear station to get $M_{\max}$.
- **Traps & conventions:** Remember $dV/dx = w(x)$ treats **upward** $w$ as positive, so downward gravity load slopes $V$ downward. A CW couple jumps $M$ **upward**; a CCW couple jumps $M$ **downward**.
- **Sanity check:** $M$ must close back to $0$ at any free or simply supported end without an end couple.

### Pattern 3: Cable with discrete point loads
- **Spot it:** gives 2–4 point loads along a weightless cable and one sag (e.g., $y_C$) or one segment angle.
- **3-Minute Steps:**
  1. Treat the whole cable as a rigid body; solve $\sum M_{\text{right}} = 0$ and $\sum F_y = 0$ for end vertical reactions $A_y$ and $E_y$.
  2. Cut at the point with known sag $y_C$ and take $\sum M_C = 0$ on the left side to get constant horizontal force $F_H$.
  3. Compute each segment tension as $T_i = \sqrt{F_H^2 + V_i^2}$ where $V_i$ is the cumulative vertical shear in segment $i$.
- **Traps & conventions:** Do not confuse horizontal component $F_H$ with total tension $T_i$; $F_H$ is constant across all segments, never $T_i$.
- **Sanity check:** Every $T_i > F_H$, and the steepest segment carries the largest tension.

### Pattern 4: Parabolic cable (span $L$, sag $d$, horizontal load $w_0$)
- **Spot it:** says "uniformly distributed horizontally" (bridge deck, suspended pipe) or gives a shallow sag with $L/d > 10$.
- **3-Minute Steps:**
  1. Compute lowest-point tension $H = \dfrac{w_0 L^2}{8d}$ (or solve $L = \sqrt{8d H_{\text{allow}}/w_0}$ when spacing is asked).
  2. Support tension: $T_{\max} = \sqrt{H^2 + (w_0 L/2)^2}$.
  3. Cable length: $S \approx L + \dfrac{8d^2}{3L} - \dfrac{32d^4}{5L^3}$ (or exact $m = 4d/L$ formula).
- **Traps & conventions:** Apply any factor of safety $\text{FS}$ to the specified stress/tension ($H_{\text{allow}} = T_{\text{lowest}}/\text{FS}$ or $T_{\text{allow}} = T_{\text{ult}}/\text{FS}$). Watch $\text{kg}_f$ vs. $\text{N}$ units and decimal places on $w_0$ ($0.03$ vs. $0.3\ \text{kg}_f/\text{m}$).
- **Sanity check:** Cable length $S$ is slightly greater than span $L$, and $T_{\max}$ is only slightly above $H$ for shallow sags ($d \ll L$).

### Pattern 5: Catenary cable (self-weight along arc length, $L/d \le 10$)
- **Spot it:** gives self-weight $w$ per unit cable length and $L/d \le 10$, or gives cable length $2s$ with $T_{\max}$ or $d$.
- **3-Minute Steps:**
  1. **If $2s$ and $T_{\max}$ given:** $y = T_{\max}/w$, $c = \sqrt{y^2 - s^2}$, $d = y - c$, $H = wc$, $L = 2c\ln\bigl((s+y)/c\bigr)$.
  2. **If $2s$ and $d$ given:** $c = \dfrac{s^2 - d^2}{2d}$, $y = c + d$, $T_{\max} = wy$.
  3. **If $L$ and $d$ given:** solve $c[\cosh((L/2)/c) - 1] = d$ by calculator `SOLVE` or two-bracket guess, then $y = c + d$, $T_{\max} = wy$, $2s = 2\sqrt{y^2 - c^2}$.
- **Traps & conventions:** In Capote's formulas, $y = c + d$ is measured from the **directrix**, not the vertex, and $S$ denotes **half-length** $s$ in symmetrical catenary equations ($S^2 = y^2 - c^2$). Always verify $L/d \le 10$ before choosing catenary over parabolic.
- **Sanity check:** $T_{\max} = w(c + d) > H = wc$, and total cable length $2s$ must exceed span $L$ (specifically $s > L/2$).

---

## Appendix A. Formula sheet

| Quantity / Case | Formula | Units (SI / Board / English) | Source |
|---|---|---|---|
| 2D internal equilibrium | $\sum F_x = 0 \to N$; $\sum F_y = 0 \to V$; $\sum M_C = 0 \to M$ | $\text{N}, \text{kN}, \text{N}\cdot\text{m}$ / $\text{lb}, \text{lb}\cdot\text{ft}$ | Hibbeler §7.1 |
| Differential beam relations | $\dfrac{dV}{dx} = w(x)$ ($+w$ up); $\dfrac{dM}{dx} = V(x)$ | $\text{kN/m}, \text{kN}, \text{kN}\cdot\text{m}$ | Hibbeler §7.3 |
| Integral & jump relations | $\Delta V = \int w\,dx$, $\Delta M = \int V\,dx$; $\Delta V = F_{\uparrow}$, $\Delta M = M_{0,\text{CW}}$ | $\text{kN}, \text{kN}\cdot\text{m}$ | Hibbeler §7.3 |
| Simply supported UDL $w$ | $V_{\max} = \dfrac{wL}{2}$ (supports); $M_{\max} = \dfrac{wL^2}{8}$ (center) | $\text{N}, \text{N}\cdot\text{m}$ | Mechanics |
| Simply supported point $P$ | $V_{\max} = \dfrac{P}{2}$ (center $P$); $M_{\max} = \dfrac{PL}{4}$ (center) / $\dfrac{Pab}{L}$ | $\text{N}, \text{N}\cdot\text{m}$ | Mechanics |
| Cantilever standard cases | Tip $P$: $M_{\max} = -PL$; UDL $w$: $-\dfrac{wL^2}{2}$; Tri. $w_0$: $-\dfrac{w_0 L^2}{6}$ | $\text{N}, \text{N}\cdot\text{m}$ | Mechanics |
| Cable horizontal component | $T\cos\theta = F_H = H = \text{const.}$; $T = \sqrt{H^2 + V_{\text{seg}}^2}$ | $\text{N}, \text{kN}, \text{kg}_f$ / $\text{lb}$ | Hibbeler §7.4 |
| Parabolic profile & tension | $y = \dfrac{4d}{L^2}x^2$; $H = \dfrac{w_0 L^2}{8d}$; $T_{\max} = \sqrt{H^2 + \left(\dfrac{w_0 L}{2}\right)^2}$ | $\text{m}, \text{N}, \text{kg}_f$ / $\text{ft}, \text{lb}$ | Hibbeler p. 387; Capote p. 346 |
| Parabolic length (approx.) | $S \approx L + \dfrac{8d^2}{3L} - \dfrac{32d^4}{5L^3}$ | $\text{m}$ / $\text{ft}$ | Capote p. 346 |
| Parabolic length (exact) | $S = \dfrac{L}{2}\left[\sqrt{1+m^2} + \dfrac{1}{m}\ln\left(m + \sqrt{1+m^2}\right)\right]$, $m = \dfrac{4d}{L}$ | $\text{m}$ / $\text{ft}$ | Capote p. 346; Hibbeler p. 387 |
| Unsymmetrical parabolic | $H = \dfrac{w_0 x_1^2}{2d_1} = \dfrac{w_0 x_2^2}{2d_2}$; $T_{A,B} = \sqrt{(w_0 x_{1,2})^2 + H^2}$ | $\text{m}, \text{N}, \text{kg}_f$ | Capote pp. 346–347 |
| Catenary criterion | Use catenary when uniform along arc and $L/d \le 10$ | dimensionless | Capote p. 347 |
| Catenary (directrix origin) | $y = c + d = c\cosh\!\left(\dfrac{x}{c}\right)$; $s = c\sinh\!\left(\dfrac{x}{c}\right)$; $s^2 = y^2 - c^2$ | $\text{m}$ / $\text{ft}$ | Capote pp. 348–349 |
| Catenary tensions & span | $H = wc$; $T = wy$; $x = c\ln\!\left(\dfrac{s + y}{c}\right)$; $L = 2x$ (sym.) | $\text{N}, \text{kg}_f, \text{m}$ | Capote pp. 348–349 |

---

## Appendix B. Board traps

1. **Replacing a distributed load before sectioning:** Converting a UDL or triangular load to a single resultant across the whole beam and then cutting through the middle of the load produces the wrong moment arm and force; always cut first, then reduce only the portion acting on the kept segment.
2. **Dropping or mis-moving a free-vector couple:** A couple moment $M_0$ can be moved anywhere on the FBD of the *entire* beam to solve external reactions, but during internal sectioning it must remain at its true physical coordinate.
3. **Sign error on $dV/dx = w(x)$:** Hibbeler defines upward distributed loading as positive ($+w$), so downward gravity loads carry a negative $w(x)$ and give a negative shear slope.
4. **Reversing the couple-moment jump on the BMD:** A clockwise external couple $M_0$ jumps the bending moment diagram **upward** by $+M_0$, whereas a counterclockwise external couple jumps it **downward** by $-M_0$.
5. **Thinking $M_{\max}$ is always at $V = 0$ on cantilevers or overhangs:** Zero shear locates *interior smooth extrema*, whereas fixed walls and overhang rollers often produce the largest $\lvert M\rvert$ at a point where $V \ne 0$ (as in Worked Examples 6a and 6b).
6. **Missing moment unit in Hibbeler Example 7.2 (p. 347):** Hibbeler prints $M_C = -225\ \text{N}$; dimensional analysis confirms $-225\ \text{N}\cdot\text{m}$.
7. **Confusing constant $F_H$ with segment tension $T$:** In a multi-load cable, the horizontal component $T\cos\theta = F_H$ stays constant across all segments, while total tension $T$ changes in every segment and peaks where $\theta$ is steepest.
8. **Using parabolic formulas when $L/d \le 10$ on self-weighted cables:** When load is distributed along arc length with deep sag ($L/d \le 10$), parabolic formulas underestimate $T_{\max}$ (by $\sim 17\%$ at $L/d = 3$); switch to catenary.
9. **Mixing Capote's vertex vs. directrix $y$ in catenary problems:** Capote measures $y = c + d$ from the directrix ($c = H/w$ below the lowest point), whereas Hibbeler measures $y_{\text{Hib}} = c[\cosh(x/c) - 1]$ upward from the vertex.
10. **Symbol overloading of $S$ in Capote & Mandawe (pp. 346–349):** On p. 346 (parabolic), $S$ is the **total** cable length; on p. 348 (symmetrical catenary), $S$ is **half** the cable length ($S^2 = y^2 - c^2$), so total length is $2S$.
11. **Capote's printed $W$ and $\tan\theta = W/H$ (pp. 346–347):** Capote labels `W = intensity of the load` ($w_0$) inside $H = Wx_1^2/(2d_1)$, yet writes $\tan\theta = W/H$ on p. 346 where $W$ must be the half-span vertical load $w_0 L/2$.
12. **Board `kg` force unit and decimal typos in DAY 19:** Board cable problems routinely state load in $\text{kg/m}$ and tension in $\text{kg}$ (meaning $\text{kg}_f$); do not multiply by $9.81$ unless the choices are in Newtons. Also note DAY 19 Take-Home #50 prints $0.3\ \text{kg/m}$ while keeping the $0.03\ \text{kg/m}$ answer ($288.67\ \text{m}$).

---

## Appendix C. Source index

**Hibbeler, *Engineering Mechanics: Statics* (14th ed., Chapter 7, PDF pp. 367–424 / book pp. 343–398)**

| Book pages (PDF pp.) | Content | Placed in |
|---|---|---|
| 343–345 (367–370) | Internal loadings ($N, V, M, T$), 2D/3D resultants, beam sign convention, sectioning procedure | §1.1–§1.2, Figure `stat-5-01` |
| 346–350 (371–375) | Worked Examples 7.1–7.5 (7.1–7.3 worked; 7.4–7.5 3D/frame extensions noted) | Worked Examples 1–3, footnote `hib-ex72-unit` |
| 351–360 (376–385) | Preliminary, Fundamental, and Section 7.1 practice problems | Practice basis (not reproduced; textbook problems) |
| 361–365 (386–390) | Section 7.2 shear/moment functions & diagrams; Examples 7.6–7.7; Fundamental problems | §2.1, Figure `stat-5-02`, Worked Examples 4–5 |
| 366–369 (391–394) | Section 7.2 practice problems | Practice basis |
| 370–375 (395–400) | Section 7.3 differential relations ($dV/dx = w$, $dM/dx = V$, jumps); Examples 7.8–7.10 | §3.1, Figure `stat-5-03`, Worked Example 6 (7.8–7.9; 7.10 cubic moment mirrors Ex. 5) |
| 376–380 (401–405) | Fundamental and Section 7.3 practice problems | Practice basis |
| 381–383 (406–408) | Section 7.4 cables under concentrated loads; Example 7.11 | §4.1, Figure `stat-5-04`, Worked Example 7 |
| 384–387 (409–412) | Parabolic cables under distributed horizontal load $w(x)$; Example 7.12 | §4.2, Figure `stat-5-04` |
| 388–391 (413–416) | Catenary cables under self-weight $w(s)$; Example 7.13 | §5.1, Figure `stat-5-05`, Worked Example 10 |
| 392–398 (417–424) | Section 7.4 cable problems, Chapter 7 Review summary, Review problems | Practice basis & summary cross-check |

**Capote & Mandawe, *Engineering Sciences Formulas* (Chapter 13, PDF pp. 184–186 / book pp. 346–350)**

| Book pages (PDF pp.) | Content | Placed in |
|---|---|---|
| 345 (missing in scan) | Start of B.4 Parabolic Cable (symmetrical $H, T$ formulas; absent between pp. 344 and 346 in scanned file) | Supplemented from Hibbeler §7.4 in §4.2 |
| 346–347 (184–185) | Parabolic approximate/exact length ($S$), unsymmetrical parabolic ($H, T_A, T_B$), B.5 Catenary criterion ($L/d \le 10$) | §4.2, §5.1, Appendix A, footnote `capote-parabolic-symbols` |
| 348–350 (185–186) | Symmetrical and unsymmetrical catenary equations ($T = wy$, $H = wc$, $S^2 = y^2 - c^2$, $x = c\ln[(s+y)/c]$) | §5.1, Figure `stat-5-05`, Appendix A, footnote `catenary-origin` |

**DAY 19 Mechanics 1 (Statics) Lecture & Take-Home Problems**

| Item | Topic | Placed in |
|---|---|---|
| Lec #21 / TH #61 | Parabolic pipeline cable ($100\text{ m}$, $15\text{ kg}_f/\text{m}$, $2\text{ m}$ sag) | Worked Example 8, footnote `board-kgf` |
| Lec #22 / TH #50, #87 | Allowable pole spacing ($0.03\text{ kg}_f/\text{m}$, $1250\ \text{kg}_f$, $\text{FS} = 2$) | Worked Example 9, footnote `day19-th50-typo` |
| Lec #23 / TH #3 | Catenary cable from span & sag ($180\text{ m}$, $45\text{ m}$, $150\ \text{N/m}$) | Worked Example 11 |
| Lec #24 / TH #4 | Closed-form catenary from length & $T_{\max}$ ($180\text{ m}$, $60\ \text{N/m}$, $9000\ \text{N}$) | Worked Example 12 |
| TH #23, #24, #43 | Cantilever triangular reaction/moment; simply supported UDL max shear & moment locations | §3.2 table, Self-checks 1–2 |
| TH #27, #28, #32, #51 | Additional parabolic cable length/tension practice & closed-form catenary ($800\text{ m}$, $80\text{ m}$ sag) | Self-check 5, Solving Guide Pattern 5 |

---

[^hib-ex72-unit]: Hibbeler (14th ed., p. 347) prints the final answer of Example 7.2 as $M_C = -225\ \text{N}$ and omits the meter unit; multiplying $\frac{1}{2}(600\ \text{N/m})(1.5\text{ m}) = 450\ \text{N}$ by the $0.5\text{ m}$ lever arm gives $-225\ \text{N}\cdot\text{m}$.

[^capote-parabolic-symbols]: Capote & Mandawe (p. 346) write $\tan\theta = W/H$ alongside $m = 4d/L$, and on p. 347 define `W = intensity of the load` inside $H = W x_1^2/(2d_1)$. Keep lowercase $w_0$ for load per unit length ($\text{N/m}$ or $\text{kg}_f/\text{m}$) and $W_{\text{half}} = w_0 L/2$ for the half-span vertical load so $\tan\theta_{\max} = (w_0 L/2)/H = 4d/L = m$ remains dimensionally consistent.

[^board-kgf]: Philippine board problems routinely state distributed loads in $\text{kg/m}$ and cable tensions in $\text{kg}$, treating $\text{kg}$ as kilogram-force ($\text{kg}_f$, where $1\ \text{kg}_f = 9.80665\ \text{N}$). Leave answers in $\text{kg}_f$ when the choices are in $\text{kg}$.

[^day19-th50-typo]: DAY 19 Lecture #22 and Take-Home #87 print $w = 0.03\ \text{kg/m}$, which gives $L = 288.68\ \text{m}$ (choice A: $288.67\ \text{m}$). Take-Home #50 prints $w = 0.3\ \text{kg/m}$ (missing a zero after the decimal point) while retaining the same $288.67\ \text{m}$ choice; using $w = 0.3\ \text{kg/m}$ yields $L = \sqrt{8(0.5)(625)/0.3} = 91.29\ \text{m}$.

[^catenary-origin]: Hibbeler (pp. 390–391) sets $y = 0$ at the cable's lowest point so $y_{\text{Hib}} = c[\cosh(x/c) - 1]$. Capote & Mandawe (pp. 348–350) set $y = 0$ at the directrix $c = H/w$ below the lowest point so $y = y_{\text{Hib}} + c = c\cosh(x/c)$ and support height $y = c + d$. Additionally, Capote uses $S$ for total parabolic length on p. 346 but for **half** catenary length on p. 348 ($S^2 = y^2 - c^2$).
