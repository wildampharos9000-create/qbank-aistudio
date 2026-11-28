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
  - "Hibbeler, Engineering Mechanics: Statics (14th ed.), Ch. 5 (pp. 207–271; PDF pp. 231–296)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 13 (p. 343)"
  - "DAY 19 — Mechanics 1 (Statics) Lecture Problems (#14–15) and Take-Home Problems (#5–6, #14, #17)"
tags:
  - statics
  - equilibrium
  - free-body-diagram
  - support-reactions
  - two-force-members
  - three-force-members
  - static-determinacy
---

# Equilibrium of Rigid Bodies

> [!abstract] Overview
> - **Conditions and 2D free-body diagrams (Section 1):** necessary and sufficient vector conditions ($\sum\mathbf{F}=\mathbf{0}$, $\sum\mathbf{M}_O=\mathbf{0}$), why internal forces cancel, the ten 2D support idealizations, and the free-body diagram procedure (*Hibbeler Example 5.5*).
> - **2D equilibrium equations and board beam/lever systems (Section 2):** standard and alternative moment-based equation sets, distributed-load beam reactions (*DAY 19 Lecture #14–15*, *Take-Home #5*), fixed-support reactions (*Hibbeler Example 5.8*), fulcrum beams and levers (*DAY 19 Take-Home #6, #17*), and rolling a cylinder over a step.
> - **Two-force and three-force members (Section 3):** collinearity of two-force links and concurrency or parallelism of three-force members (*Hibbeler Example 5.13*).
> - **3D equilibrium (Section 4):** ten 3D support idealizations, the bearing-alignment rule, scalar axis moments (*Hibbeler Example 5.15*), and Cartesian vector cross-product solutions (*Hibbeler Example 5.18*).
> - **Constraints and static determinacy (Section 5):** counting unknowns against independent equations, redundancy, partial constraints, and geometric instability (concurrent or parallel reactions).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics* (14th ed., Prentice Hall, 2016), Chapter 5 *Equilibrium of a Rigid Body* (pp. 207–271, PDF pp. 231–296), cited as *Hibbeler*; R. S. Capote and J. A. Mandawe, *Engineering Sciences Formulas* (Ch. 13 *Physics - Mechanics*, p. 343), cited as *Capote & Mandawe*; and *DAY 19 — Mechanics 1 (Statics)* Lecture Problems (#14–15) and Take-Home Problems (#5–6, #14, #17), cited as *DAY 19 Lec* and *DAY 19 TH*.

**How to read this pack.** Sections 1 and 2 establish 2D free-body diagrams, support reactions, and beam and lever calculations. Section 3 covers the two-force and three-force shortcuts used in frames and mechanisms. Sections 4 and 5 extend equilibrium to three dimensions and classify determinacy and stability. For timed MESL practice, work Examples 1–6 and review the Board-Exam Solving Guide before attempting the folded self-checks in Section 6.

**Assumed background.** Vector operations and Newton's Laws from [[M2B.2 Vectors and Kinematics]] and [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]; rotational inertia and introductory torque balance from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]; and moments, couples, and distributed-load centroids from the preceding Statics topics filed under [[Statics- force systems & equilibrium]].

---

## 1. Conditions for Rigid-Body Equilibrium and 2D Free-Body Diagrams

### 1.1 Necessary and sufficient equilibrium conditions

A rigid body subjected to external forces and couple moments can always be reduced at an arbitrary point $O$ to a single resultant force $\mathbf{F}_R = \sum\mathbf{F}$ and a single resultant couple moment $(\mathbf{M}_R)_O = \sum\mathbf{M}_O$ *(Hibbeler p. 208)*. When both resultants vanish, the body has zero linear acceleration and zero angular acceleration, so it remains at rest or translates at constant velocity.

> [!info] Equations of rigid-body equilibrium
> A rigid body is in **static equilibrium** if and only if both the net external force and the net external moment about any arbitrary point $O$ are zero *(Hibbeler p. 208; DAY 19 TH #14)*.
>
> Formula: $\sum\mathbf{F} = \mathbf{0}, \qquad \sum\mathbf{M}_O = \mathbf{0}$
>
> Units: Force in $\text{N}$ ($\text{lb}$); moment in $\text{N}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$).

Those two equations are both necessary and sufficient. If $\sum\mathbf{F} = \mathbf{0}$ and $\sum\mathbf{M}_O = \mathbf{0}$ hold at point $O$, the resultant moment about any other point $A$ separated from $O$ by $\mathbf{r}$ is

$$\sum\mathbf{M}_A = \mathbf{r} \times \mathbf{F}_R + (\mathbf{M}_R)_O = \mathbf{r} \times \mathbf{0} + \mathbf{0} = \mathbf{0}$$

so moment equilibrium holds everywhere in space *(Hibbeler p. 208)*.

> [!tip] Quick fact
> In Philippine board formula sheets, equilibrium is written as a directional balance: $\sum F_x = 0 \implies F_R = F_L$ (right equals left), $\sum F_y = 0 \implies F_U = F_D$ (up equals down), $\sum F_z = 0 \implies F_1 = F_2$, and $\sum M = 0 \implies M_A = M_B$ *(Capote & Mandawe p. 343)*. For any system to be in equilibrium, the sum of external forces equals zero *(DAY 19 TH #14)*.

Three modeling assumptions govern every rigid-body equilibrium calculation *(Hibbeler pp. 208, 212)*:

1. **Rigid-body idealization.** Real structural members deform slightly under load, yet steel and concrete deflections are small enough that line-of-action angles and moment arms remain unchanged before and after loading.
2. **Internal forces cancel.** Forces between adjacent particles inside the body occur in equal, opposite, collinear pairs by Newton's Third Law, so internal forces never appear on a free-body diagram of the whole body.
3. **Weight acts at the center of gravity $G$.** Gravity distributes weight across every particle of the body, reducing to a single external force $W = mg$ acting downward through $G$ (which coincides with the geometric centroid for uniform bodies).

> [!info] Free-body diagram (FBD)
> A **free-body diagram** is an isolated sketch of the body's outline with all supports and contacting bodies removed and replaced by the reactive forces and couple moments they exert on the body, together with all applied loads, weight, coordinate axes, and moment-arm dimensions *(Hibbeler pp. 209, 214)*.

---

### 1.2 Support idealizations in two dimensions

A support reaction obeys two mechanical rules *(Hibbeler p. 209)*:

- If a support **prevents translation** in a given direction, it exerts a **force** on the body in that direction.
- If a support **prevents rotation** about an axis, it exerts a **couple moment** on the body about that axis.

Table 1 summarizes the ten standard 2D connections from Hibbeler Table 5–1 *(Hibbeler pp. 210–211)*.

| Connection type | Motion prevented | Reaction unknowns | Line of action / direction |
|---|---|---|---|
| 1. Cable | Translation away along cable | 1 ($T$) | Tension only, directed away from member along cable |
| 2. Weightless link | Translation along link axis | 1 ($F$) | Directed along the straight line joining the two pins (tension or compression) |
| 3. Roller | Translation $\perp$ surface | 1 ($F$) | Perpendicular to contacting surface toward the body |
| 4. Rocker | Translation $\perp$ surface | 1 ($F$) | Perpendicular to contacting surface |
| 5. Smooth contacting surface | Translation $\perp$ surface | 1 ($F$) | Normal to tangent plane at the contact point |
| 6. Roller or pin in smooth slot | Translation $\perp$ slot | 1 ($F$) | Perpendicular to the slot centerline (can push either side) |
| 7. Member pin-connected to collar on smooth rod | Translation $\perp$ rod | 1 ($F$) | Perpendicular to the rod axis |
| 8. Smooth pin or hinge | Translation in any in-plane direction | 2 ($F_x, F_y$ or $F, \phi$) | Two orthogonal force components; free to rotate |
| 9. Member fixed-connected to collar on smooth rod | Translation $\perp$ rod and rotation | 2 ($F, M$) | Force perpendicular to rod plus one couple moment |
| 10. Fixed (cantilever) support | All in-plane translation and rotation | 3 ($F_x, F_y, M$) | Two force components plus one couple moment |

*(Hibbeler Table 5–1, pp. 210–211)*

> [!tip] Quick fact
> A smooth pin in 2D carries **two** unknowns ($A_x, A_y$) and zero moment; a fixed wall support carries **three** unknowns ($A_x, A_y, M_A$); and a roller, rocker, cable, or smooth surface carries **one** unknown along a known line of action *(Hibbeler pp. 210–211)*.

![[stat-3-01.png|480]]
*Common 2D support reaction idealizations and the free-body diagram of the beam in Hibbeler Example 5.5. Data basis: Hibbeler Table 5–1 and Fig. 5–12b (pp. 210–211, 222).*

---

### 1.3 Constructing a 2D free-body diagram and solving a supported beam

Follow three steps before writing any equation *(Hibbeler p. 214)*:

1. **Draw the outlined shape** isolated from all supports and surrounding structures, and establish $x$-$y$ axes.
2. **Show all external forces and couple moments:** applied loads, support reactions (from Table 1), and body weight $W$ at $G$. Assume a sense for each unknown reaction.
3. **Label magnitudes, directions, and dimensions** needed for moment arms. Forces behave as sliding vectors along their lines of action, while couple moments behave as free vectors that can be placed anywhere on the diagram.

> [!example] Worked Example 1. Beam reactions with an offset inclined load (Hibbeler Example 5.5)
> Determine the horizontal and vertical components of reaction on the beam caused by the pin at $B$ and the rocker at $A$ as shown in the diagram above (`stat-3-01.png`). Neglect the weight of the beam. *(Hibbeler p. 222)*
>
> **Basis:** Coplanar rigid body; rocker at $A$ exerts vertical normal force $A_y$; pin at $B$ exerts $B_x$ and $B_y$; the $600\ \text{N}$ load acts $0.2\ \text{m}$ above the beam centerline at $2\ \text{m}$ from $A$; $100\ \text{N}$ acts down at $D$ ($5\ \text{m}$ from $A$); $200\ \text{N}$ acts down at $B$ ($7\ \text{m}$ from $A$).
>
> **Step 1. Sum horizontal forces to find $B_x$.**
> $$\xrightarrow{+} \sum F_x = 0: \quad 600\cos 45^\circ\ \text{N} - B_x = 0$$
> $$B_x = 600\cos 45^\circ\ \text{N} = 424.26\ \text{N} \approx 424\ \text{N}\ (\leftarrow)$$
>
> **Step 2. Sum moments about pin $B$ to isolate $A_y$.**
> Taking counterclockwise moments as positive, the horizontal component $600\cos 45^\circ\ \text{N}$ acts $0.2\ \text{m}$ above $B$ and creates a clockwise moment about $B$:
> $$\circlearrowleft+ \sum M_B = 0: \quad (100\ \text{N})(2\ \text{m}) + (600\sin 45^\circ\ \text{N})(5\ \text{m}) - (600\cos 45^\circ\ \text{N})(0.2\ \text{m}) - A_y(7\ \text{m}) = 0$$
> $$A_y = \frac{200\ \text{N}\cdot\text{m} + 2121.32\ \text{N}\cdot\text{m} - 84.85\ \text{N}\cdot\text{m}}{7\ \text{m}} = 319.50\ \text{N} \approx 319\ \text{N}\ (\uparrow)$$
>
> **Step 3. Sum vertical forces to find $B_y$.**
> $$+\uparrow \sum F_y = 0: \quad 319.50\ \text{N} - 600\sin 45^\circ\ \text{N} - 100\ \text{N} - 200\ \text{N} + B_y = 0$$
> $$B_y = 424.26\ \text{N} + 300\ \text{N} - 319.50\ \text{N} = 404.77\ \text{N} \approx 405\ \text{N}\ (\uparrow)$$
>
> **Step 4. Independent check via $\sum M_A = 0$.**
> $$-(600\sin 45^\circ\ \text{N})(2\ \text{m}) - (600\cos 45^\circ\ \text{N})(0.2\ \text{m}) - (100\ \text{N})(5\ \text{m}) - (200\ \text{N})(7\ \text{m}) + (404.77\ \text{N})(7\ \text{m}) = 0.0\ \text{N}\cdot\text{m}$$
>
> > [!success] Answer
> > $B_x = 424\ \text{N}$ (left), $A_y = 319\ \text{N}$ (up), $B_y = 405\ \text{N}$ (up).

---

## 2. Two-dimensional equations of equilibrium and board beam/lever systems

### 2.1 Standard and alternative 2D equation sets

When all forces lie in the $x$-$y$ plane and all couple moments are perpendicular to that plane ($z$-axis), the vector equilibrium conditions reduce to three independent scalar equations *(Hibbeler p. 220)*:

$$\sum F_x = 0, \qquad \sum F_y = 0, \qquad \sum M_O = 0$$

Two alternative independent sets of three equations are equally valid and often faster on exams *(Hibbeler pp. 220–221)*:

1. **One force equation and two moment equations:**
   $$\sum F_x = 0, \qquad \sum M_A = 0, \qquad \sum M_B = 0$$
   provided the line through $A$ and $B$ is **not perpendicular to the $x$-axis** (not parallel to the $y$-axis). If $\sum M_A = 0$ and $\sum F_x = 0$, any remaining resultant force at $A$ must lie along the $y$-axis; requiring $\sum M_B = 0$ forces that resultant to zero unless $AB$ lies along $y$.
2. **Three moment equations:**
   $$\sum M_A = 0, \qquad \sum M_B = 0, \qquad \sum M_C = 0$$
   provided points $A, B,$ and $C$ are **not collinear**.

> [!tip] Quick fact
> Sum moments about the intersection of two unknown forces first (usually a pin support) to solve for the third unknown directly in one line. If a scalar unknown evaluates to a negative number, its true direction is opposite to the arrow drawn on the FBD; keep that negative sign when substituting into later equations *(Hibbeler pp. 221, 227)*.

---

### 2.2 Simply supported beams with distributed and concentrated loads

When a continuous distributed load $w(x)$ acts over part or all of a beam, replace it on the FBD by its single equivalent resultant $R = \int w(x)\,dx$ acting through the **centroid** of the load-intensity diagram before taking moments *(Hibbeler p. 224)*:

- **Uniformly distributed load (UDL)** of intensity $w$ over span $L$: $R = wL$ at $L/2$.
- **Triangular distributed load** tapering from $w_o$ to $0$ over length $L$: $R = \frac{1}{2}w_o L$ at $\frac{1}{3}L$ from the tall end ($\frac{2}{3}L$ from the zero end).

![[stat-3-02.png|480]]
*Equivalent concentrated resultants and support reactions for (a) a uniform load plus point load (DAY 19 Lec #14 / TH #5) and (b) a partial triangular load plus midspan point load (DAY 19 Lec #15).*

> [!example] Worked Example 2. Simply supported beam with uniform and point loads (DAY 19 Lecture #14 / Take-Home #5)
> A simply supported beam is $5\ \text{m}$ in length. It carries a uniformly distributed load including its own weight of $300\ \text{N/m}$ and a concentrated load of $100\ \text{N}$, $2\ \text{m}$ from the left end. Find the reactions $R_A$ at the left end and $R_B$ at the right end. *(DAY 19 Lec #14; DAY 19 TH #5)*
>
> **Basis:** Planar beam of span $5\ \text{m}$; UDL weight $W_{\text{UDL}} = wL$ acts at midspan ($2.5\ \text{m}$ from $A$ and $2.5\ \text{m}$ from $B$); $100\ \text{N}$ load acts $2\ \text{m}$ from $A$ ($3\ \text{m}$ from $B$).
>
> **Step 1. Replace the uniformly distributed load by its equivalent resultant.**
> $$W_{\text{UDL}} = w L = (300\ \text{N/m})(5\ \text{m}) = 1500\ \text{N} \quad \text{at } \bar{x} = \frac{5\ \text{m}}{2} = 2.5\ \text{m} \text{ from } A$$
>
> **Step 2. Sum moments about right support $B$ to find $R_A$.**
> $$\circlearrowleft+ \sum M_B = 0: \quad -R_A(5\ \text{m}) + (1500\ \text{N})(2.5\ \text{m}) + (100\ \text{N})(5\ \text{m} - 2\ \text{m}) = 0$$
> $$R_A = \frac{3750\ \text{N}\cdot\text{m} + 300\ \text{N}\cdot\text{m}}{5\ \text{m}} = \frac{4050\ \text{N}\cdot\text{m}}{5\ \text{m}} = 810\ \text{N}\ (\uparrow)$$
>
> **Step 3. Sum vertical forces to find $R_B$.**
> $$+\uparrow \sum F_y = 0: \quad R_A + R_B - 1500\ \text{N} - 100\ \text{N} = 0$$
> $$R_B = 1600\ \text{N} - 810\ \text{N} = 790\ \text{N}\ (\uparrow)$$
>
> > [!success] Answer
> > $R_A = 810\ \text{N}$, $R_B = 790\ \text{N}$ (Option A in both *DAY 19 Lec #14* and *DAY 19 TH #5*).

> [!example] Worked Example 3. Simply supported beam with triangular load and midspan load (DAY 19 Lecture #15)
> Find the reaction at point $A$ for the simply supported beam of total span $2L$ carrying a triangular distributed load of peak intensity $W_o$ at $A$ tapering linearly to zero at midspan ($x = L$), together with a concentrated downward load $F = W_o L / 6$ at midspan ($x = L$). *(DAY 19 Lec #15)*
>
> **Basis:** Pin at $A$ ($x = 0$), roller at $B$ ($x = 2L$); triangular load acts over $[0, L]$ only; no horizontal applied loads ($A_x = 0$).
>
> **Step 1. Compute the triangular load resultant and its line of action.**
> $$R_{\text{tri}} = \frac{1}{2} W_o L \quad \text{acting at } \bar{x}_A = \frac{L}{3} \text{ from } A$$
> Its distance from support $B$ is:
> $$d_B = 2L - \frac{L}{3} = \frac{5L}{3}$$
>
> **Step 2. Sum moments about support $B$ to find $R_A$.**
> $$\circlearrowleft+ \sum M_B = 0: \quad -R_A(2L) + \left(\frac{1}{2} W_o L\right)\left(\frac{5L}{3}\right) + \left(\frac{W_o L}{6}\right)(L) = 0$$
> $$2L\, R_A = \frac{5}{6} W_o L^2 + \frac{1}{6} W_o L^2 = W_o L^2$$
> $$R_A = \frac{W_o L}{2}\ (\uparrow)$$
>
> > [!success] Answer
> > $R_A = \dfrac{W_o L}{2}$ (Option A in *DAY 19 Lec #15*).

---

### 2.3 Fixed supports, fulcrums and smooth obstacles

Fixed supports resist both translation and rotation, whereas pulleys and fulcrums isolate specific force directions or moment balances *(Hibbeler pp. 223, 225)*. For a frictionless pulley of radius $r$ with negligible friction at the axle pin, summing moments about the pulley center yields $T_1 r - T_2 r = 0$, proving that **cord tension stays constant across a frictionless pulley** regardless of wrap angle *(Hibbeler Example 5.6, p. 223)*.

> [!example] Worked Example 4. Fixed-support reactions on a box wrench (Hibbeler Example 5.8)
> A box wrench is used to tighten a bolt at $A$, with arm lengths $AB = 300\ \text{mm}$ and $BC = 400\ \text{mm}$. At $B$, a $52\ \text{N}$ force pulls downward and left along a $5\text{--}12\text{--}13$ slope ($5$ horizontal, $12$ vertical). At $C$, a $30\ \text{N}$ force pulls downward and right at $60^\circ$ below the horizontal. If the wrench does not turn, determine the force components and torque applied at bolt $A$. *(Hibbeler p. 225)*
>
> **Basis:** Bolt $A$ is a fixed support exerting $A_x, A_y$, and couple moment $M_A$ on the wrench; $AB = 0.3\ \text{m}$, $AC = 0.7\ \text{m}$.
>
> **Step 1. Sum horizontal forces to find $A_x$.**
> $$\xrightarrow{+} \sum F_x = 0: \quad A_x - (52\ \text{N})\left(\frac{5}{13}\right) + (30\ \text{N})\cos 60^\circ = 0$$
> $$A_x = 20.0\ \text{N} - 15.0\ \text{N} = 5.00\ \text{N}\ (\rightarrow)$$
>
> **Step 2. Sum vertical forces to find $A_y$.**
> $$+\uparrow \sum F_y = 0: \quad A_y - (52\ \text{N})\left(\frac{12}{13}\right) - (30\ \text{N})\sin 60^\circ = 0$$
> $$A_y = 48.0\ \text{N} + 25.981\ \text{N} = 73.98\ \text{N} \approx 74.0\ \text{N}\ (\uparrow)$$
>
> **Step 3. Sum moments about bolt $A$ to find reaction torque $M_A$.**
> Assuming $M_A$ acts counterclockwise on the wrench:
> $$\circlearrowleft+ \sum M_A = 0: \quad M_A - \left[(52\ \text{N})\left(\frac{12}{13}\right)\right](0.3\ \text{m}) - (30\sin 60^\circ\ \text{N})(0.7\ \text{m}) = 0$$
> $$M_A = 14.40\ \text{N}\cdot\text{m} + 18.187\ \text{N}\cdot\text{m} = 32.59\ \text{N}\cdot\text{m} \approx 32.6\ \text{N}\cdot\text{m}\ (\circlearrowleft)$$
>
> **Step 4. Compute resultant pin force and verify via $\sum M_C = 0$.**
> $$F_A = \sqrt{(5.00\ \text{N})^2 + (73.98\ \text{N})^2} = 74.15\ \text{N} \approx 74.1\ \text{N}$$
> Checking moments about $C$:
> $$\circlearrowleft+ \sum M_C = (48.0\ \text{N})(0.4\ \text{m}) + 32.59\ \text{N}\cdot\text{m} - (73.98\ \text{N})(0.7\ \text{m}) = 51.79 - 51.79 = 0.0\ \text{N}\cdot\text{m}$$
> By Newton's Third Law, the wrench exerts $74.1\ \text{N}$ and $32.6\ \text{N}\cdot\text{m}$ clockwise onto the bolt.
>
> > [!success] Answer
> > $A_x = 5.00\ \text{N}$, $A_y = 74.0\ \text{N}$ ($F_A = 74.1\ \text{N}$), and $M_A = 32.6\ \text{N}\cdot\text{m}$.

> [!example] Worked Example 5. Unknown-weight beam on a fulcrum and lever mechanical advantage (DAY 19 Take-Home #6 & #17)
> **Part (a):** A uniform beam rests on a fulcrum $1.2\ \text{m}$ from one end. A load of $350\ \text{kg}$ suspended from this end causes the beam to balance. If the $350\ \text{kg}$ load is moved to the opposite end, it is necessary to suspend $1000\ \text{kg}$ on the first end to achieve balance. Find the length $L$ of the beam. *(DAY 19 TH #6)*
>
> **Part (b):** A man can exert a maximum pull of $1000\ \text{N}$ and wishes to lift a stone door weighing $20{,}000\ \text{N}$ using a lever. How much closer must the fulcrum be to the stone than to his hand? *(DAY 19 TH #17)*
>
> **Basis:** Uniform beam has weight $W_b$ acting at midpoint $L/2$, located $(L/2 - 1.2\ \text{m})$ on the opposite side of the fulcrum from the $1.2\ \text{m}$ end; Part (a) uses Philippine board mass-as-force (`kg` $\equiv \text{kgf}$) convention directly because $g$ cancels from every term.[^kgf-convention]
>
> **Step 1 (Part a). Write moment balance about the fulcrum for the first loading.**
> $$(350\ \text{kg})(1.2\ \text{m}) = W_b\left(\frac{L}{2} - 1.2\ \text{m}\right)$$
> $$W_b\left(\frac{L}{2} - 1.2\ \text{m}\right) = 420\ \text{kg}\cdot\text{m}$$
>
> **Step 2 (Part a). Write moment balance for the second loading and substitute.**
> $$(1000\ \text{kg})(1.2\ \text{m}) = (350\ \text{kg})(L - 1.2\ \text{m}) + W_b\left(\frac{L}{2} - 1.2\ \text{m}\right)$$
> $$1200\ \text{kg}\cdot\text{m} = (350\ \text{kg})(L - 1.2\ \text{m}) + 420\ \text{kg}\cdot\text{m}$$
> $$350(L - 1.2\ \text{m}) = 780\ \text{m} \implies L = 1.2\ \text{m} + \frac{780}{350}\ \text{m} = 1.2\ \text{m} + 2.2286\ \text{m} = 3.4286\ \text{m} \approx 3.43\ \text{m}$$
> *(Check: $W_b = 420 / (1.7143 - 1.2) = 816.7\ \text{kg}$.)*
>
> **Step 3 (Part b). Balance moments about the lever fulcrum.**
> $$F_{\text{man}}\, d_{\text{man}} = W_{\text{stone}}\, d_{\text{stone}}$$
> $$\frac{d_{\text{man}}}{d_{\text{stone}}} = \frac{W_{\text{stone}}}{F_{\text{man}}} = \frac{20{,}000\ \text{N}}{1000\ \text{N}} = 20$$
> Thus $d_{\text{stone}} = d_{\text{man}}/20$: the fulcrum must be $20$ times nearer to the stone than to his hand.
>
> > [!success] Answer
> > (a) $L = 3.43\ \text{m}$ (Option D in *DAY 19 TH #6*); (b) $20$ times nearer to the stone (Option C in *DAY 19 TH #17*).

A frequent MESL board problem asks for the force required to pull a circular roller or wheel over a step or brick. At the instant the roller loses contact with the floor, only three forces act on it: its weight $W$ through the center, the applied pull $P$, and the corner reaction $R_C$ at the step edge. Summing moments directly about the **step corner** eliminates $R_C$ without finding its angle.

> [!example] Worked Example 6. Board Pattern: Pulling a roller over a brick step
> A roller whose diameter is $20\ \text{in}$ weighs $32\ \text{lb}$. What horizontal force $P$ applied at the top of the roller is necessary to start pulling the roller over a brick $2\ \text{in}$ high?
>
> **Basis:** At impending lift-off, floor normal reaction drops to zero ($N_{\text{floor}} = 0$); roller radius $r = 10\ \text{in}$; brick height $h = 2\ \text{in}$.
>
> **Step 1. Find the horizontal and vertical moment arms from the brick corner.**
> The roller center is $r - h = 10\ \text{in} - 2\ \text{in} = 8\ \text{in}$ above the brick corner. By the Pythagorean theorem, the horizontal lever arm of weight $W$ from the brick corner is:
> $$x_W = \sqrt{r^2 - (r - h)^2} = \sqrt{(10\ \text{in})^2 - (8\ \text{in})^2} = \sqrt{100 - 64}\ \text{in} = 6.00\ \text{in}$$
> The horizontal pull $P$ at the top of the roller sits $2r - h$ above the brick corner:
> $$y_P = 2r - h = 20\ \text{in} - 2\ \text{in} = 18.0\ \text{in}$$
>
> **Step 2. Sum moments about the brick corner.**
> $$\circlearrowleft+ \sum M_{\text{corner}} = 0: \quad W\, x_W - P\, y_P = 0$$
> $$P = \frac{(32\ \text{lb})(6.00\ \text{in})}{18.0\ \text{in}} = 10.67\ \text{lb}$$
>
> > [!success] Answer
> > $P = 10.67\ \text{lb}$.

---

## 3. Two-force and three-force members

Recognizing whether a member carries loads at only two or three points eliminates unnecessary component unknowns before writing equilibrium equations *(Hibbeler p. 230)*.

### 3.1 Two-force members

> [!info] Two-force member
> A **two-force member** is a rigid body (of negligible weight) subjected to forces at only two points, $A$ and $B$, with no applied couple moments *(Hibbeler p. 230)*.
>
> Equilibrium rule: $\mathbf{F}_A = -\mathbf{F}_B$, collinear along the straight line joining $A$ and $B$.

The proof follows directly from the two conditions of equilibrium. Force balance $\sum\mathbf{F} = \mathbf{0}$ requires $\mathbf{F}_A$ and $\mathbf{F}_B$ to be equal in magnitude and opposite in direction. Moment balance $\sum M_A = 0$ requires the line of action of $\mathbf{F}_B$ to pass through $A$, so both forces must share the **straight line connecting $A$ and $B$**, even when the physical member itself is curved or L-shaped *(Hibbeler p. 230)*.

### 3.2 Three-force members

> [!info] Three-force member
> A **three-force member** is a rigid body subjected to exactly three non-zero forces $\mathbf{F}_1, \mathbf{F}_2,$ and $\mathbf{F}_3$ with no external couple moments *(Hibbeler p. 230)*.
>
> Equilibrium rule: The lines of action of $\mathbf{F}_1, \mathbf{F}_2,$ and $\mathbf{F}_3$ must either be **concurrent** at a single point $O$ or **all parallel**.

If the lines of action of $\mathbf{F}_1$ and $\mathbf{F}_2$ intersect at point $O$, taking moments about $O$ gives $\sum M_O = 0$; since $\mathbf{F}_1$ and $\mathbf{F}_2$ create zero moment about $O$, the line of action of $\mathbf{F}_3$ must also pass through $O$. When $\mathbf{F}_1$ and $\mathbf{F}_2$ are parallel, $O$ lies at infinity and $\mathbf{F}_3$ must be parallel to them *(Hibbeler p. 230)*.

> [!tip] Quick fact
> For a two-force link with pins at $A$ and $B$, never align the force along the tangent of a bent or curved arm; the force always acts along the straight chord from pin $A$ to pin $B$ *(Hibbeler p. 231)*.

![[stat-3-03.png|480]]
*Two-force bent link $BD$ with collinear chord forces and three-force lever $ABC$ whose forces meet at concurrency point $O$. Data basis: Hibbeler Example 5.13, Fig. 5–22 (p. 231).*

> [!example] Worked Example 7. Two-force link and three-force lever (Hibbeler Example 5.13)
> Lever $ABC$ is pin-supported at $A$ and connected to a short bent link $BD$. Point $B$ is $0.2\ \text{m}$ above and $0.1\ \text{m}$ left of $A$; point $C$ is $0.5\ \text{m}$ directly above $B$ and carries a $400\ \text{N}$ horizontal pull to the right; pin $D$ sits $0.2\ \text{m}$ left and $0.2\ \text{m}$ below $B$. Neglecting member weights, determine the force of the pin on the lever at $A$ and the force $F$ in link $BD$. *(Hibbeler p. 231)*
>
> **Basis:** Bent link $BD$ is pinned at both ends with no intermediate load, making it a two-force member; lever $ABC$ is a three-force member subjected to $400\ \text{N}$ at $C$, link force $F$ at $B$, and pin reaction $F_A$ at $A$.
>
> **Step 1. Establish the line of action of link force $F$.**
> From the coordinates of $D$ and $B$ ($0.2\ \text{m}$ horizontal by $0.2\ \text{m}$ vertical), line $DB$ slopes at:
> $$\alpha = \tan^{-1}\left(\frac{0.2\ \text{m}}{0.2\ \text{m}}\right) = 45^\circ$$
>
> **Step 2. Locate concurrency point $O$ and angle $\theta$ of $F_A$.**
> Extending the horizontal $400\ \text{N}$ line from $C$ and the $45^\circ$ line from $B$ (a vertical rise of $0.5\ \text{m}$ requires a horizontal run of $0.5\ \text{m}$) intersects at $O$, which lies $0.5\ \text{m}$ right of $C$ and $0.4\ \text{m}$ right of $A$, at height $0.7\ \text{m}$ above $A$. For $\sum M_O = 0$, $\mathbf{F}_A$ must pass through $O$:
> $$\theta = \tan^{-1}\left(\frac{0.7\ \text{m}}{0.4\ \text{m}}\right) = 60.255^\circ \approx 60.3^\circ$$
>
> **Step 3. Solve $\sum F_x = 0$ and $\sum F_y = 0$ simultaneously.**
> $$\xrightarrow{+} \sum F_x = 0: \quad F_A \cos 60.255^\circ - F \cos 45^\circ + 400\ \text{N} = 0$$
> $$+\uparrow \sum F_y = 0: \quad F_A \sin 60.255^\circ - F \sin 45^\circ = 0 \implies F \sin 45^\circ = F_A \sin 60.255^\circ$$
> Because $\cos 45^\circ = \sin 45^\circ$, subtracting the second equation from the first eliminates $F$ directly:
> $$F_A (\cos 60.255^\circ - \sin 60.255^\circ) = -400\ \text{N}$$
> $$F_A = \frac{-400\ \text{N}}{0.49614 - 0.86824} = \frac{400\ \text{N}}{0.37211} = 1074.97\ \text{N} \approx 1.07\ \text{kN}$$
> $$F = \frac{(1074.97\ \text{N})\sin 60.255^\circ}{\sin 45^\circ} = 1319.93\ \text{N} \approx 1.32\ \text{kN}$$
>
> **Step 4. Independent check using $A_x, A_y$ components and $\sum M_A = 0$.**
> $$\circlearrowleft+ \sum M_A = 0: \quad (F\cos 45^\circ)(0.2\ \text{m}) + (F\sin 45^\circ)(0.1\ \text{m}) - (400\ \text{N})(0.7\ \text{m}) = 0$$
> $$F = \frac{280\ \text{N}\cdot\text{m}}{(0.3\ \text{m})/\sqrt{2}} = 1319.93\ \text{N}, \quad A_x = 1319.93\cos 45^\circ - 400 = 533.3\ \text{N}, \quad A_y = 933.3\ \text{N}$$
> $$F_A = \sqrt{(533.3\ \text{N})^2 + (933.3\ \text{N})^2} = 1074.97\ \text{N}$$
>
> > [!success] Answer
> > $F_A = 1.07\ \text{kN}$ at $60.3^\circ$ (toward $O$), $F = 1.32\ \text{kN}$.

---

## 4. Three-dimensional rigid-body equilibrium

### 4.1 3D support idealizations and the bearing-alignment rule

In three dimensions, a rigid body has six degrees of freedom: translation along $x, y, z$ and rotation about $x, y, z$. Each constrained translation produces a reactive force component, and each constrained rotation produces a reactive couple-moment component *(Hibbeler p. 245)*. Table 2 lists the ten standard 3D connections from Hibbeler Table 5–2 *(Hibbeler pp. 246–247)*.

| Connection type | Unknowns (isolated) | Reaction components | Alignment / redundancy note |
|---|---|---|---|
| 1. Cable | 1 | $F$ along cable | Tension only, away from body |
| 2. Smooth surface support | 1 | $F$ ($\perp$ surface) | Normal reaction at contact |
| 3. Roller | 1 | $F$ ($\perp$ surface) | Normal reaction at contact |
| 4. Ball-and-socket joint | 3 | $F_x, F_y, F_z$ | Free to rotate about all three axes |
| 5. Single journal bearing | 4 | $F_x, F_z, M_x, M_z$ (shaft along $y$) | Omit $M_x, M_z$ when properly aligned with other supports |
| 6. Journal bearing with square shaft | 5 | $F_x, F_z, M_x, M_y, M_z$ (shaft along $y$) | Resists axial twist $M_y$; omit $M_x, M_z$ if aligned elsewhere |
| 7. Single thrust bearing | 5 | $F_x, F_y, F_z, M_x, M_z$ (shaft along $y$) | Resists axial thrust $F_y$; omit $M_x, M_z$ if aligned elsewhere |
| 8. Single smooth pin | 5 | $F_x, F_y, F_z, M_x, M_z$ (pin along $y$) | Omit couple moments when used with other aligned supports |
| 9. Single hinge | 5 | $F_x, F_y, F_z, M_x, M_z$ (axis along $y$) | Omit couple moments when used with other aligned supports |
| 10. Fixed support | 6 | $F_x, F_y, F_z, M_x, M_y, M_z$ | Prevents all translation and rotation |

*(Hibbeler Table 5–2, pp. 246–247)*

> [!warning] Bearing and hinge couple-moment rule
> A single journal bearing, thrust bearing, pin, or hinge resists lateral couple moments when acting alone. When that bearing or hinge is **properly aligned with other bearings, hinges, or supports** that already prevent rotation of the shaft or plate through force couples, the local couple moments at the bearing are omitted from the free-body diagram *(Hibbeler pp. 245, 249)*.

---

### 4.2 Scalar and vector 3D equilibrium equations

Setting the Cartesian components of $\sum\mathbf{F} = \mathbf{0}$ and $\sum\mathbf{M}_O = \mathbf{0}$ to zero gives **six scalar equations** *(Hibbeler p. 250)*:

$$\sum F_x = 0, \quad \sum F_y = 0, \quad \sum F_z = 0, \qquad \sum M_x = 0, \quad \sum M_y = 0, \quad \sum M_z = 0$$

For orthogonal geometries where forces and moment arms align with $x, y, z$, apply the scalar equations directly, choosing moment axes (including shifted axes $x', y'$) that intersect as many unknown forces as possible. For skewed 3D cables and rods, use Cartesian vectors: write each force $\mathbf{F} = F\,\mathbf{u}$, evaluate $\sum\mathbf{M}_O = \sum(\mathbf{r} \times \mathbf{F}) + \sum\mathbf{M}_C = \mathbf{0}$, or isolate a single unknown directly by summing moments about an axis $a$ passing through other unknowns *(Hibbeler pp. 254, 259)*:

$$\sum M_a = \mathbf{u}_a \cdot \sum(\mathbf{r} \times \mathbf{F}) = 0$$

![[stat-3-04.png|480]]
*Three-dimensional free-body diagrams for (a) scalar equilibrium of a supported rectangular plate (Hibbeler Example 5.15) and (b) vector cross-product equilibrium of rod $AB$ (Hibbeler Example 5.18). Data basis: Hibbeler Figs. 5–28b and 5–31b (pp. 255, 258).*

> [!example] Worked Example 8. Scalar 3D analysis of a horizontal plate (Hibbeler Example 5.15)
> A homogeneous $100\ \text{kg}$ rectangular plate ($3\ \text{m}$ along $x$, $2\ \text{m}$ along $y$) lies in the horizontal $x$-$y$ plane with one corner at the origin $O(0,0,0)$. It is supported by a roller at $A(3,0,0)$, a ball-and-socket joint at $B(3,2,0)$, and a vertical cord at $C(0,2,0)$. A vertical $300\ \text{N}$ load acts downward at $(1.5,0,0)$ and a $200\ \text{N}\cdot\text{m}$ couple moment acts about the $+y$ axis along edge $BC$. Determine all support reactions. *(Hibbeler p. 255)*
>
> **Basis:** Plate weight $W = mg = (100\ \text{kg})(9.81\ \text{m/s}^2) = 981\ \text{N}$ acts downward at centroid $G(1.5,1,0)$; roller at $A$ gives $A_z$; ball-and-socket at $B$ gives $B_x, B_y, B_z$; cord at $C$ gives $T_C$.
>
> **Step 1. Sum horizontal forces along $x$ and $y$.**
> $$\sum F_x = 0: \quad B_x = 0\ \text{N}$$
> $$\sum F_y = 0: \quad B_y = 0\ \text{N}$$
>
> **Step 2. Sum moments about shifted axes $x'$ ($y = 2\ \text{m}$) and $y'$ ($x = 3\ \text{m}$) passing through $B(3,2,0)$.**
> Summing about $x'$ eliminates $B_z$ and $T_C$, and summing about $y'$ eliminates $B_z$ and $A_z$:
> $$\sum M_{x'} = 0: \quad (981\ \text{N})(1\ \text{m}) + (300\ \text{N})(2\ \text{m}) - A_z(2\ \text{m}) = 0$$
> $$A_z = \frac{981\ \text{N}\cdot\text{m} + 600\ \text{N}\cdot\text{m}}{2\ \text{m}} = 790.5\ \text{N}$$
> $$\sum M_{y'} = 0: \quad -(300\ \text{N})(1.5\ \text{m}) - (981\ \text{N})(1.5\ \text{m}) - 200\ \text{N}\cdot\text{m} + T_C(3\ \text{m}) = 0$$
> $$T_C = \frac{450\ \text{N}\cdot\text{m} + 1471.5\ \text{N}\cdot\text{m} + 200\ \text{N}\cdot\text{m}}{3\ \text{m}} = \frac{2121.5\ \text{N}\cdot\text{m}}{3\ \text{m}} = 707.17\ \text{N}$$
>
> **Step 3. Sum vertical forces along $z$ to find $B_z$.**
> $$\sum F_z = 0: \quad A_z + B_z + T_C - 300\ \text{N} - 981\ \text{N} = 0$$
> $$B_z = 1281\ \text{N} - 790.5\ \text{N} - 707.17\ \text{N} = -216.67\ \text{N}$$
> *(The negative sign indicates that $B_z$ acts downward; Hibbeler rounds these to three significant figures as $A_z = 790\ \text{N}$, $T_C = 707\ \text{N}$, $B_z = -217\ \text{N}$.)*
>
> **Step 4. Independent check via $\sum M_x = 0$ and $\sum M_y = 0$.**
> $$\sum M_x = (707.17\ \text{N})(2\ \text{m}) - (981\ \text{N})(1\ \text{m}) + (-216.67\ \text{N})(2\ \text{m}) = 0.0\ \text{N}\cdot\text{m}$$
> $$\sum M_y = (300\ \text{N})(1.5\ \text{m}) + (981\ \text{N})(1.5\ \text{m}) - (-216.67\ \text{N})(3\ \text{m}) - (790.5\ \text{N})(3\ \text{m}) - 200\ \text{N}\cdot\text{m} = 0.0\ \text{N}\cdot\text{m}$$
> Notice that $\sum M_z = 0$ is unused because all vertical forces and the $+y$ couple produce zero moment about $z$; the plate is partially constrained against $z$-axis rotation if an $x$-$y$ horizontal force were applied.
>
> > [!success] Answer
> > $B_x = 0\ \text{N}$, $B_y = 0\ \text{N}$, $A_z = 790.5\ \text{N}$ ($790\ \text{N}$), $T_C = 707.2\ \text{N}$ ($707\ \text{N}$), $B_z = -216.7\ \text{N}$ ($217\ \text{N}$ downward).

> [!example] Worked Example 9. Vector 3D analysis of a ball-and-socket rod (Hibbeler Example 5.18)
> Rod $AB$ runs from a ball-and-socket joint at $A(0,0,0)$ to $B(1, 2, -2)\ \text{m}$ and carries a vertical load $\mathbf{F} = \{-200\mathbf{k}\}\ \text{N}$ at its midpoint collar $C(0.5, 1, -1)\ \text{m}$. At $B$, two horizontal cables pull along $+x$ ($\mathbf{T}_E = T_E\mathbf{i}$) and $+y$ ($\mathbf{T}_D = T_D\mathbf{j}$). Determine the cable tensions and the reaction components at $A$. *(Hibbeler p. 258)*
>
> **Basis:** Ball-and-socket at $A$ supplies $\mathbf{F}_A = A_x\mathbf{i} + A_y\mathbf{j} + A_z\mathbf{k}$; cable tensions are positive along $+x$ and $+y$; rod weight is neglected.
>
> **Step 1. Sum moments about $A$ using position vectors $\mathbf{r}_C$ and $\mathbf{r}_B$.**
> $$\sum\mathbf{M}_A = \mathbf{0}: \quad \mathbf{r}_C \times \mathbf{F} + \mathbf{r}_B \times (\mathbf{T}_E + \mathbf{T}_D) = \mathbf{0}$$
> $$(0.5\mathbf{i} + 1\mathbf{j} - 1\mathbf{k})\ \text{m} \times (-200\mathbf{k}\ \text{N}) + (1\mathbf{i} + 2\mathbf{j} - 2\mathbf{k})\ \text{m} \times (T_E\mathbf{i} + T_D\mathbf{j}) = \mathbf{0}$$
> Expanding both cross products:
> $$\mathbf{r}_C \times \mathbf{F} = (-200\mathbf{i} + 100\mathbf{j})\ \text{N}\cdot\text{m}$$
> $$\mathbf{r}_B \times (\mathbf{T}_E + \mathbf{T}_D) = (2T_D)\mathbf{i} - (2T_E)\mathbf{j} + (T_D - 2T_E)\mathbf{k}\ \text{m}$$
> Setting each component of $\sum\mathbf{M}_A = \mathbf{0}$ to zero:
> $$\sum M_x = 0: \quad 2T_D - 200 = 0 \implies T_D = 100\ \text{N}$$
> $$\sum M_y = 0: \quad -2T_E + 100 = 0 \implies T_E = 50\ \text{N}$$
> $$\sum M_z = 0: \quad T_D - 2T_E = 100 - 2(50) = 0\ \text{(satisfied)}$$
>
> **Step 2. Sum forces $\sum\mathbf{F} = \mathbf{0}$ to find $A_x, A_y, A_z$.**
> $$(A_x + T_E)\mathbf{i} + (A_y + T_D)\mathbf{j} + (A_z - 200\ \text{N})\mathbf{k} = \mathbf{0}$$
> $$A_x = -T_E = -50\ \text{N}, \qquad A_y = -T_D = -100\ \text{N}, \qquad A_z = 200\ \text{N}$$
>
> > [!success] Answer
> > $T_D = 100\ \text{N}$, $T_E = 50\ \text{N}$, $A_x = -50\ \text{N}$, $A_y = -100\ \text{N}$, $A_z = 200\ \text{N}$.

---

## 5. Constraints, redundancy and static determinacy

### 5.1 Counting unknowns against equilibrium equations

Satisfying $\sum\mathbf{F} = \mathbf{0}$ and $\sum\mathbf{M} = \mathbf{0}$ is necessary for equilibrium, yet a body must also be **properly constrained** by its supports so it cannot move under arbitrary external loads *(Hibbeler p. 251)*. Let $r$ be the number of independent support reaction unknowns and $n_{\text{eq}}$ be the number of independent scalar equilibrium equations ($n_{\text{eq}} = 3$ in 2D; $n_{\text{eq}} = 6$ in 3D):

| Condition | Classification | Physical and mathematical meaning |
|---|---|---|
| $r = n_{\text{eq}}$ and proper geometry | **Statically determinate** | Equations of statics uniquely determine all reactions and keep the body stable. |
| $r > n_{\text{eq}}$ | **Statically indeterminate (redundant)** | More supports than needed; statics alone cannot solve all reactions without deformation compatibility equations from Strength of Materials. |
| $r < n_{\text{eq}}$ | **Partially constrained** | Missing constraints leave at least one degree of freedom unrestrained; equilibrium holds only for special loadings. |
| $r \ge n_{\text{eq}}$ with geometric degeneracy | **Improperly constrained (unstable)** | Reactions are all concurrent (2D), intersect a common axis (3D), or are all parallel; the body can accelerate or rotate under general loads. |

*(Hibbeler pp. 251–253)*

---

### 5.2 Improper constraints: concurrency and parallelism

Having $r = n_{\text{eq}}$ does not guarantee stability. Two geometric traps create an **improper constraint** *(Hibbeler pp. 252–253)*:

1. **All reactive forces are concurrent (2D) or intersect a common axis (3D).** In 2D, if a pin at $A$ ($A_x, A_y$) is paired with a roller at $B$ whose normal passes straight through $A$, then $r = 3$, yet every reaction passes through $A$. Any external force not passing through $A$ produces $\sum M_A \neq 0$ and rotates the body about $A$. In 3D, two ball-and-socket joints at $A$ and $B$ supply $r = 6$ unknowns, yet all six reactions intersect line $AB$ so the body can still spin about axis $AB$ ($\sum M_{AB} \neq 0$).
2. **All reactive forces are parallel (2D or 3D).** Three vertical rollers on a horizontal beam supply $r = 3$, yet all three reactions act along $y$; any horizontal force $P_x$ violates $\sum F_x = 0$ and slides the body laterally.

> [!tip] Quick fact
> Before writing equations for a problem with $r = 3$ (2D) or $r = 6$ (3D), check two things: (1) do all reaction lines meet at one point or one axis? (2) are all reaction lines parallel? If either is true, the body is **improperly constrained** *(Hibbeler p. 253)*.

![[stat-3-05.png|480]]
*Classification of 2D support arrangements: (a) statically determinate, (b) statically indeterminate with two redundant reactions, (c) improper concurrent constraint, and (d) improper parallel constraint. Data basis: Hibbeler Figs. 5–24 through 5–27 (pp. 251–253).*

> [!example] Worked Example 10. Diagnostic classification of 2D and 3D support arrangements
> Classify each rigid-body support configuration as statically determinate, statically indeterminate (state degree of redundancy), partially constrained, or improperly constrained, and state why *(Hibbeler pp. 251–255)*:
> 1. A 2D horizontal beam with a fixed support at $A$ and two rollers at $B$ and $C$.
> 2. A 3D rigid rod supported by two ball-and-socket joints at $A$ and $B$ under a transverse load $P$ offset from line $AB$.
> 3. A 2D beam supported by three parallel vertical rollers at $A, B,$ and $C$ under an inclined load.
> 4. A 3D horizontal plate supported by a roller at $A$, a ball-and-socket at $B$, and a vertical cord at $C$ (Example 8).
>
> **Basis:** Compare reaction count $r$ against $n_{\text{eq}} = 3$ (2D) or $n_{\text{eq}} = 6$ (3D), then test for concurrency, common-axis intersection, or parallelism.
>
> **Step 1. Case 1 (2D fixed support + 2 rollers).**
> $r = 3 + 1 + 1 = 5 > 3$. The body is **statically indeterminate** to the $5 - 3 = 2\text{nd}$ degree (two redundant reactions).
>
> **Step 2. Case 2 (3D rod on two ball-and-socket joints).**
> $r = 3 + 3 = 6 = n_{\text{eq}}$, yet every reaction component at $A$ and $B$ intersects the single axis $AB$. Any transverse load offset from $AB$ creates an unresisted torque $\sum M_{AB} \neq 0$, so the rod is **improperly constrained**.
>
> **Step 3. Case 3 (2D beam on three parallel vertical rollers).**
> $r = 1 + 1 + 1 = 3 = n_{\text{eq}}$, yet all three reactions act along $y$. The horizontal component of an inclined load violates $\sum F_x = 0$, so the beam is **improperly constrained**.
>
> **Step 4. Case 4 (3D plate on roller + ball-and-socket + vertical cord).**
> $r = 1 + 3 + 1 = 5 < 6$. It is **partially constrained** (missing one horizontal constraint perpendicular to $B$ in the $x$-$y$ plane to resist $\sum M_z$), though it remains in equilibrium under purely vertical loads and a $+y$ couple.
>
> > [!success] Answer
> > (1) Statically indeterminate ($2\text{nd}$ degree, $r = 5$); (2) Improperly constrained (all reactions intersect axis $AB$); (3) Improperly constrained (all reactions parallel); (4) Partially constrained ($r = 5 < 6$, free to rotate about $z$).

---

## 6. Self-checks

> [!question]- 1. A uniform beam is supported by a pin at $A$ and a roller on a $30^\circ$ incline at $B$. How many unknown scalar reactions exist on the beam's FBD, and can $B$'s line of action pass through $A$?
> > [!success]- Answer
> > There are **3** scalar unknowns: $A_x, A_y$ at pin $A$, and normal force $N_B$ perpendicular to the $30^\circ$ incline at $B$ (its direction is known, so its magnitude $N_B$ is the single unknown at $B$). If the normal line through $B$ passes directly through pin $A$, all three reactions become concurrent at $A$, making the beam **improperly constrained** ($\sum M_A \neq 0$ for loads not passing through $A$).

> [!question]- 2. When solving $\sum M_B = 0$ for a rocker reaction $A_y$ on a beam, your algebra gives $A_y = -150\ \text{N}$. What does the negative sign mean physically, and what must you do if $A$ is a unilateral roller resting on top of a ledge?
> > [!success]- Answer
> > The negative sign means the reaction acts **opposite** to the direction assumed on the FBD (downward instead of upward). Keep the negative value ($-150\ \text{N}$) in subsequent force equations ($\sum F_y = 0$). Physically, a unilateral roller resting on top of a ledge cannot pull downward; a negative $A_y$ warns that the beam lifts off support $A$ unless constrained by a top roller or double-sided slot.

> [!question]- 3. An L-shaped link $BD$ of negligible weight is pin-connected at $B$ and $D$ with no external loads between the pins. Must the reaction force at $B$ run along the vertical leg of the L?
> > [!success]- Answer
> > **No.** $BD$ is a **two-force member**, so the forces at $B$ and $D$ are equal in magnitude, opposite in direction, and collinear along the **straight line connecting pins $B$ and $D$**, regardless of whether the member is straight, bent, or curved.

> [!question]- 4. Can you use $\sum M_A = 0$, $\sum M_B = 0$, and $\sum M_C = 0$ as your three 2D equilibrium equations on a rectangular truss if points $A, B,$ and $C$ all lie along the bottom chord?
> > [!success]- Answer
> > **No.** Points $A, B,$ and $C$ are **collinear** along the bottom chord, so a resultant force acting along that chord produces zero moment about all three points and cannot be detected by those three equations. The three moment centers must be non-collinear.

> [!question]- 5. A horizontal shaft is supported by two properly aligned smooth journal bearings at $A$ and $B$. How many unknown reaction components do you draw on the shaft's FBD at each bearing?
> > [!success]- Answer
> > **Two** perpendicular radial force components at each bearing (e.g., $A_x, A_z$ and $B_x, B_z$ for a shaft along $y$), **with zero couple moments** ($M_x = M_z = 0$). Although an isolated single journal bearing resists four unknowns ($F_x, F_z, M_x, M_z$), properly aligned paired bearings resist shaft bending through separated force couples so local bearing moments are redundant.

> [!question]- 6. A 2D beam has a pin at the left end and a roller at the right end, plus a horizontal roller on a vertical wall at the right end ($r = 4$). Why is it statically indeterminate even though it is completely stable?
> > [!success]- Answer
> > In 2D only **three** independent equilibrium equations exist ($\sum F_x = 0, \sum F_y = 0, \sum M_O = 0$). Four unknown reaction components ($A_x, A_y, B_y, B_x$) leave one redundant reaction that cannot be solved without elastic deformation compatibility equations.

> [!question]- 7. A $50\ \text{kg}$ cylinder of radius $10\ \text{in}$ is pulled horizontally at its **center** rather than at its top over a $2\ \text{in}$ high brick. Does the required pull increase or decrease compared to pulling at the top?
> > [!success]- Answer
> > **It increases.** The weight moment arm about the brick corner stays $x_W = \sqrt{10^2 - 8^2} = 6\ \text{in}$, while the horizontal pull's lever arm above the corner shrinks from $2r - h = 18\ \text{in}$ (at the top) to $r - h = 8\ \text{in}$ (at the center). Because $P = W x_W / y_P$, reducing $y_P$ from $18\ \text{in}$ to $8\ \text{in}$ multiplies the required pull by $18/8 = 2.25$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Use these five recurring MESL patterns to set up and compute answers without redrawing unnecessary geometry.

### Pattern 1: Simply Supported Beams with Distributed + Point Loads
- **Spot it:** "simply supported beam", "uniformly distributed load" ($w$ in $\text{N/m}$ or $\text{lb/ft}$), "triangular load", "including its own weight", "find reaction $R_A$ or $R_B$".
- **3-Minute Steps:**
  1. Convert each distributed load to a single resultant at its centroid: rectangle $R = wL$ at $L/2$; triangle $R = \frac{1}{2}w_o L$ at $\frac{1}{3}L$ from the peak end.
  2. Sum moments about the **opposite** support ($B$ when solving for $R_A$): $R_A L_{\text{span}} = \sum F_i d_{B,i}$.
  3. Compute the other support by vertical balance: $R_B = \sum F_{\text{down}} - R_A$.
- **Traps & conventions:** Do not add beam self-weight twice if the problem says "including its own weight" (*DAY 19 Lec #14*); verify whether a partial load stops at midspan ($L$ out of $2L$ in *DAY 19 Lec #15*).
- **Sanity check:** $R_A + R_B$ must equal the total downward load, and the heavier-loaded side must have the larger reaction.

### Pattern 2: Unknown-Weight Beams on Fulcrums & Lever Mechanical Advantage
- **Spot it:** "beam rests on a fulcrum", "suspended from this end... opposite end... even balance", "lever... how much closer must the fulcrum be".
- **3-Minute Steps:**
  1. Place unknown beam weight $W_b$ at $L/2$, at distance $(L/2 - d_{\text{fulcrum}})$ from the fulcrum.
  2. Write Case 1 moment balance about the fulcrum to get $W_b(L/2 - d_{\text{fulcrum}}) = W_1 d_{\text{fulcrum}}$ as a single numerical product.
  3. Substitute that numerical product directly into Case 2's moment balance to eliminate $W_b$ in one line and solve for $L$. For pure levers, take $d_{\text{effort}}/d_{\text{load}} = W_{\text{load}}/F_{\text{effort}}$.
- **Traps & conventions:** Philippine MESL problems frequently state loads in `kg` instead of `N` or `kgf`; keep `kg` consistently across all terms because $g$ cancels in $\sum M = 0$.
- **Sanity check:** $L/2$ must exceed the fulcrum offset $d_{\text{fulcrum}}$ when the beam overhangs to balance a load on the short side.

### Pattern 3: Pulling a Roller or Cylinder Over a Step
- **Spot it:** "roller of diameter $D$ (or radius $r$)", "weighs $W$", "pull over a brick / curb of height $h$", "applied at the top / center".
- **3-Minute Steps:**
  1. Compute vertical center height above step corner: $y_c = r - h$.
  2. Compute horizontal weight lever arm: $x_W = \sqrt{r^2 - (r - h)^2}$.
  3. Identify pull lever arm $y_P$ about the corner ($y_P = 2r - h$ if horizontal at top; $y_P = r - h$ if horizontal at center).
  4. Solve $P = W x_W / y_P$ directly from $\sum M_{\text{corner}} = 0$.
- **Traps & conventions:** Problems often give **diameter** $D$ instead of radius $r$ ($r = D/2$); check whether the pull is applied at the **top** ($2r - h$) or at the **axle** ($r - h$), and watch for `3-4-5` triangles (e.g., $r = 10, r-h = 8 \implies x_W = 6$).
- **Sanity check:** $P < W$ whenever $y_P > x_W$; as $h \to 0$, $x_W \to 0$ and $P \to 0$.

### Pattern 4: Two-Force Links, Smooth Contacts & Three-Force Members
- **Spot it:** "short link pinned at both ends", "smooth wall / smooth sphere / smooth peg", "neglect weight of member".
- **3-Minute Steps:**
  1. Replace every weightless link pinned at both ends with a single axial force along the straight chord joining its two pins (even if the link is curved or bent).
  2. Replace every smooth contact with a single normal force perpendicular to the tangent surface (or passing through the sphere center for smooth cylinders/spheres).
  3. When only three forces act on a member, either intersect two known lines at $O$ to fix the third force's angle, or use $\sum M_{\text{pin}} = 0$ directly.
- **Traps & conventions:** Never draw a force tangent to a curved two-force link, and never put a couple moment on a smooth pin or roller.
- **Sanity check:** In a 3-force concurrency diagram, all three arrows projected back or forward must intersect at one single point $O$.

### Pattern 5: 3D Support Reactions & Quick Axis-Moment Elimination
- **Spot it:** "ball-and-socket", "journal bearing", "thrust bearing", "properly aligned", "3D rod / plate", "determine tension in cables".
- **3-Minute Steps:**
  1. Count unknowns carefully: cable/roller/smooth surface $= 1$, ball-and-socket $= 3$, properly aligned journal bearing $= 2$ (radial only, no moments), properly aligned thrust bearing $= 3$ (radial + axial, no moments), fixed $= 6$.
  2. For orthogonal loads, write scalar $\sum M_{\text{axis}} = 0$ about an axis passing through the ball-and-socket or multiple bearings to solve one unknown at a time.
  3. For skewed cables, write $\mathbf{F} = F\,\mathbf{u}$, take $\sum\mathbf{M}_O = \sum(\mathbf{r} \times \mathbf{F}) = \mathbf{0}$ about the ball-and-socket $O$, equate $\mathbf{i}, \mathbf{j}, \mathbf{k}$ coefficients to zero for tensions, then find $O_x, O_y, O_z$ from $\sum\mathbf{F} = \mathbf{0}$.
- **Traps & conventions:** Including couple moments $M_x, M_z$ on aligned multi-bearing shafts inflates the unknown count above 6 and makes a determinate shaft look indeterminate.
- **Sanity check:** Verify an unused axis moment ($\sum M_a = 0$) or check whether the system is partially constrained ($\sum M_z$ zero identically when no $x$-$y$ forces exist).

---

## Appendix A. Formula sheet

| Category | Equation / relation | Symbols and units |
|---|---|---|
| General 3D equilibrium (vector) | $\sum\mathbf{F} = \mathbf{0}, \qquad \sum\mathbf{M}_O = \mathbf{0}$ | $\mathbf{F}$ in $\text{N}$ ($\text{lb}$); $\mathbf{M}_O$ in $\text{N}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$) |
| 2D scalar equilibrium (standard) | $\sum F_x = 0, \quad \sum F_y = 0, \quad \sum M_O = 0$ | Coplanar forces in $x$-$y$ plane; $M_O$ about $z$-axis |
| 2D alternative set 1 | $\sum F_x = 0, \quad \sum M_A = 0, \quad \sum M_B = 0$ | Valid if line $AB$ is not parallel to $y$-axis |
| 2D alternative set 2 | $\sum M_A = 0, \quad \sum M_B = 0, \quad \sum M_C = 0$ | Valid if $A, B, C$ are non-collinear |
| Board directional balance | $F_R = F_L, \quad F_U = F_D, \quad F_1 = F_2, \quad M_A = M_B$ | Capote & Mandawe directional balance forms |
| 3D scalar equilibrium | $\sum F_x = \sum F_y = \sum F_z = 0, \quad \sum M_x = \sum M_y = \sum M_z = 0$ | Six independent scalar equations ($n_{\text{eq}} = 6$) |
| Moment about skew axis $a$ | $\sum M_a = \mathbf{u}_a \cdot \sum(\mathbf{r} \times \mathbf{F}) = 0$ | $\mathbf{u}_a$ unit vector along axis $a$; $\mathbf{r}$ from axis to force |
| Uniform load resultant | $R = wL \quad \text{at } \bar{x} = L/2$ | $w$ intensity ($\text{N/m}$); $L$ loaded length ($\text{m}$) |
| Triangular load resultant | $R = \frac{1}{2}w_o L \quad \text{at } \bar{x} = L/3 \text{ from peak}$ | $w_o$ peak intensity ($\text{N/m}$); $L$ triangle base ($\text{m}$) |
| Roller over step (horiz. pull at top) | $P = W \dfrac{\sqrt{r^2 - (r-h)^2}}{2r - h}$ | $W$ weight; $r$ roller radius; $h$ step height ($h < r$) |
| Lever mechanical balance | $F_1 d_1 = F_2 d_2$ | $d_1, d_2$ perpendicular distances to fulcrum |
| Static determinacy criterion | $r = n_{\text{eq}}$ (det.); $r > n_{\text{eq}}$ (indet.); $r < n_{\text{eq}}$ (partial) | $n_{\text{eq}} = 3$ (2D) or $6$ (3D); requires non-concurrent, non-parallel reactions |

---

## Appendix B. Board traps

1. **Pin vs. fixed support reactions:** A 2D smooth pin exerts two force components ($A_x, A_y$) and zero moment; only a fixed (cantilever) support exerts a third unknown $M_A$.
2. **Bent two-force link line of action:** Forces on a curved or L-shaped two-force link act along the straight chord joining the two pins, never along the bent arm's tangent.
3. **Including internal forces on a whole-body FBD:** Contact forces between two stacked cylinders or connected parts cancel when drawing the combined system FBD; keep them only when isolating one body.
4. **Adding self-weight twice:** When a beam problem states "a uniformly distributed load *including its own weight* of $300\ \text{N/m}$" (*DAY 19 Lec #14*), do not add a separate beam weight.
5. **Offset horizontal force moment arm:** A horizontal force applied above or below the beam centerline (such as the $0.2\ \text{m}$ bracket in *Hibbeler Example 5.5*) still creates a moment about a pin on the centerline.
6. **Negative reaction sign retention:** If $\sum M_B = 0$ returns a negative reaction, retain that negative sign when plugging into $\sum F_y = 0$, or reverse the arrow on the FBD before continuing.
7. **Unilateral contact lift-off:** Rollers resting on a ledge and cables in tension are one-way constraints; a negative roller normal reaction or negative cable tension signals lift-off or slack unless confined in a slot.
8. **Diameter vs. radius in step-climbing:** Step-climbing formulas require radius $r = D/2$, and horizontal pulls at the **top** use lever arm $2r - h$, whereas pulls at the **axle** use $r - h$.
9. **Improper constraint at $r = n_{\text{eq}}$:** Having 3 unknowns in 2D or 6 in 3D does not guarantee stability; if all reactions are concurrent (or hit one 3D axis) or all are parallel, the system is unstable.
10. **Couples at paired 3D bearings:** A single journal bearing can resist $M_x, M_z$, yet when paired and properly aligned with other bearings or hinges, omit those local couple moments from the FBD.
11. **Collinear three-moment points:** Using $\sum M_A = \sum M_B = \sum M_C = 0$ fails if $A, B, C$ lie on one straight line.
12. **Mass-as-force (`kg`) in Philippine MESL problems:** Board reviewers routinely quote loads in `kg` (meaning $\text{kgf}$) in beam and fulcrum problems (*DAY 19 TH #6*); convert to newtons only when mixed with SI newtons or pascals.

---

## Appendix C. Source index

### Hibbeler, *Engineering Mechanics: Statics* (14th ed., Ch. 5)

| PDF pp. | Book pp. | Content | Where placed in pack |
|---|---|---|---|
| 231–233 | 207–209 | Chapter opening; §5.1 conditions for rigid-body equilibrium; 2D symmetry | Section 1.1 |
| 234–236 | 210–212 | §5.2 2D support reactions (Table 5–1); internal forces; weight & center of gravity | Sections 1.1, 1.2; Fig. `stat-3-01.png` |
| 237–244 | 213–219 | Idealized models; FBD procedure; Examples 5.1–5.4; §5.2 FBD problem set | Section 1.3 (FBD procedure) |
| 245–246 | 220–221 | §5.3 2D equilibrium equations & alternative sets; solution procedure | Section 2.1 |
| 247–254 | 222–229 | Examples 5.5–5.12 (beam, pulley, distributed load, wrench, collar, ramp) | Ex. 5.5 -> Ex. 1; Ex. 5.6 -> §2.3; Ex. 5.8 -> Ex. 4; Ex. 5.7/5.9–5.12 not duplicated |
| 255–256 | 230–231 | §5.4 Two-force & three-force members; Example 5.13 | Section 3; Ex. 7; Fig. `stat-3-03.png` |
| 257–269 | 232–244 | End-of-section 2D problem sets | Not used (end-of-section problem sets) |
| 270–274 | 245–249 | §5.5 3D support reactions (Table 5–2); bearing alignment; Example 5.14 | Section 4.1 |
| 275 | 250 | §5.6 Vector and scalar 3D equilibrium equations | Section 4.2 |
| 276–279 | 251–254 | §5.7 Redundant, improper and partial constraints; 3D procedure | Section 5; Fig. `stat-3-05.png` |
| 280–284 | 255–259 | Examples 5.15–5.19 (3D scalar, vector, axis moment) | Ex. 5.15 -> Ex. 8; Ex. 5.18 -> Ex. 9; axis moment -> §4.2; Fig. `stat-3-04.png` |
| 285–296 | 260–271 | 3D problem sets and chapter review | Review concepts integrated in Appendix A & B |

### Capote & Mandawe (Ch. 13) and DAY 19 Problem Sets

| Source item | Topic | Where placed in pack |
|---|---|---|
| Capote & Mandawe p. 343 (§B.2) | Directional equilibrium balances ($F_R = F_L$, $F_U = F_D$, $F_1 = F_2$, $M_A = M_B$) | Section 1.1 Quick fact; Appendix A |
| DAY 19 Lecture #14 / Take-Home #5 | 5 m simply supported beam with UDL ($300\ \text{N/m}$) + $100\ \text{N}$ point load | Worked Example 2; Fig. `stat-3-02.png` |
| DAY 19 Lecture #15 | $2L$ simply supported beam with triangular load + midspan point load | Worked Example 3; Fig. `stat-3-02.png` |
| DAY 19 Take-Home #6 | Unknown-weight beam balanced on fulcrum $1.2\ \text{m}$ from end | Worked Example 5a |
| DAY 19 Take-Home #14 | Sum of external forces for static equilibrium | Section 1.1 Quick fact |
| DAY 19 Take-Home #17 | Lever fulcrum placement ($1000\ \text{N}$ effort vs. $20{,}000\ \text{N}$ load) | Worked Example 5b |

[^kgf-convention]: Philippine MESL review sets frequently express forces and weights directly in kilograms (`kg`, i.e., kilogram-force $\text{kgf}$, where $1\ \text{kgf} = 9.80665\ \text{N}$). In pure moment-balance problems where every force is in `kg` and no stress or newton unit appears (such as *DAY 19 Take-Home #6*), $g$ cancels cleanly; when combining with newtons or pascals, multiply `kg` by $9.81\ \text{m/s}^2$ first.
