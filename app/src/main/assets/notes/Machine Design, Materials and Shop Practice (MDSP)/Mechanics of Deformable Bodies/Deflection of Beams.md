---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Beams & bending"
subtopic:
  - Beam deflection & slope
concepts:
  - elastic curve and the moment-curvature relation
  - double integration, boundary and continuity conditions
  - Macaulay (discontinuity) functions
  - moment-area theorems
  - standard deflection and slope formulas
  - superposition
  - conjugate beam method
  - statically indeterminate beams (propped cantilever, fixed-fixed, continuous)
  - three-moment equation
  - strain energy, Castigliano's theorem, impact on beams
sources:
  - "Hibbeler, Mechanics of Materials, Ch. 12 Deflection of Beams and Shafts, Ch. 14 Energy Methods"
  - "Pytel and Singer, Strength of Materials, Ch. 6 Beam Deflections, Ch. 7 Restrained Beams"
  - "Gere and Goodno, Mechanics of Materials, Ch. 9 Deflections of Beams"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 4, Art. 4.23 Impact Stress (the only related material)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - beam-deflection
  - elastic-curve
  - double-integration
  - moment-area
  - superposition
  - castigliano
semester: 3rd Year - 1st Semester
needs:
  - "[[Bending]]"
  - "[[Foundations of Integration]]"
  - "[[Techniques of Integration]]"
---

# Deflection of Beams

> [!abstract] Overview
> - **Section 1:** the elastic curve, the moment-curvature relation $EI\,v''=M$ and the sign convention that goes with it; how to sketch the curve from the moment diagram.
> - **Section 2:** double integration with boundary and continuity conditions (Worked Example 1).
> - **Section 3:** discontinuity (Macaulay) functions, which write one equation for the whole beam (Worked Example 2).
> - **Section 4:** the two moment-area theorems (Worked Example 3, a beam of stepped stiffness).
> - **Section 5:** the standard table of slopes and deflections for cantilevers and simply supported beams, each entry derived and checked.
> - **Section 6:** superposition (Worked Examples 4 and 5: an overhang, and a section sized for a deflection limit).
> - **Section 7:** the conjugate beam method, briefly.
> - **Section 8:** statically indeterminate beams: propped cantilever, fixed-fixed beam, continuous beam and the three-moment equation (Worked Examples 6 to 8).
> - **Section 9:** strain energy and Castigliano's theorem, a helical spring by energy, impact on a beam, and the deflection that shear adds (Worked Examples 9 to 11).
> - **Section 10:** links to Euler buckling and to shaft design.
> - **Worked examples:** eleven, every number recomputed in Python.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, do not treat beam deflection in Chapter 4 or 5; only the impact-stress article (Art. 4.23, cited *(Khurmi pp. 113-114)*) bears on Section 9. The methods and formulas come from Hibbeler, *Mechanics of Materials*, Chapter 12 (deflection) and Chapter 14 (energy); Pytel and Singer, *Strength of Materials*, Chapters 6 and 7; and Gere and Goodno, *Mechanics of Materials*, Chapter 9. They are cited by chapter only. Every table entry was derived again by integration and checked in Python, and the worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 to 4 are the three general methods and explain where every deflection formula comes from. Section 5 is the table the board uses: most deflection problems at the board are a lookup in it, a superposition of two entries, or an inverse use of one entry. Section 8 is the table's main extension, to beams with more supports than statics can handle. Section 9 is separate: it reaches the same deflections from work and energy, and it is the route to impact loads and to springs.

**Assumed background.** Shear and moment diagrams and the flexure formula, including $M/I=E/\rho$ ([[Bending]]); second moments of area ([[Centroids, Center of Gravity, and Moments of Inertia]]); support reactions ([[Internal Forces, Beams, and Cables]]); Hooke's law ([[Stress, Strain and Mechanical Properties]]); the twist formula for the helical spring of Section 9 ([[Torsion]]). The shear deflection mentioned in Section 9 uses the shear stress of [[Transverse Shear]]; bending combined with axial load is [[Combined Loadings and Thin-Walled Pressure Vessels]]. Buckling, which uses the same differential equation, is [[Columns and Struts]]. Machine-design uses are in [[Shaft Design]] and [[Mechanical Springs]]. The course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

---

## 1. The elastic curve and the moment-curvature relation

A beam that carries a transverse load bends. The **elastic curve** is the shape taken by the axis of the beam after loading; the **deflection** $v(x)$ is the displacement of the axis, perpendicular to its original line, and the **slope** $\theta(x)=dv/dx$ is the angle of the tangent to the elastic curve. This pack takes $v$ **positive upward**, $x$ to the right, and the bending moment $M$ **positive when it makes the beam sag** (concave upward), the convention of [[Bending]].

![[3.8-01-elastic-curve-curvature.png|660]]
*Fig. 1. Deflection, slope and the curvature of an element of the elastic curve. Hibbeler Ch. 12; Gere Ch. 9.*

### 1.1 The moment-curvature relation

The flexure analysis of [[Bending]] gave $1/\rho=M/EI$ for pure bending of a linear elastic beam, with $\rho$ the radius of curvature. An element of length $ds$ turns through $d\theta$ across its length, so $1/\rho=d\theta/ds$. For the small slopes of a stiff beam, $ds\approx dx$ and $\theta\approx\tan\theta=dv/dx$, hence

$$\frac{1}{\rho}\approx\frac{d^2v}{dx^2}\qquad\Rightarrow\qquad EI\,\frac{d^2v}{dx^2}=M(x)$$

> [!info] Flexural rigidity
> The product $EI$ is the **flexural rigidity** of the beam: $E$ is the modulus of elasticity of the material and $I$ the second moment of area of the section about the neutral axis. It has the units kN$\cdot$m$^2$ or N$\cdot$mm$^2$ (and lb$\cdot$in.$^2$). Deflection varies inversely with it, so doubling $E$ or $I$ halves every deflection of the beam.
>
> Differentiating twice with the load relations $dM/dx=V$ and $dV/dx=-w$ gives the family
>
> $$EI\,v''=M\qquad EI\,v'''=V\qquad EI\,v''''=-w$$
>
> *(Hibbeler Ch. 12; Pytel and Singer Ch. 6)*

> [!tip] Quick fact
> - **Sign convention.** With $v$ up and $M$ positive for sagging, $EI\,v''=M$. A sagging moment makes the curve concave upward, so $v''>0$. Textbooks that take $y$ **downward** write $EI\,y''=-M$; the physics is the same[^sign-conv].
> - The relation holds **point by point**: where $M=0$ the curve has zero curvature (an **inflection point** if $M$ changes sign).
> - The **slope is zero and the deflection is a maximum** where $dv/dx=0$, which is generally **not** at the point of maximum moment.
> - Deflection grows with a **high power of the span**: $L^3$ for a point load, $L^4$ for a distributed load. The depth enters through $I$, so deflection falls as $h^{-3}$ for a given width.

The linear equation needs small slopes: the exact curvature is $v''/(1+v'^2)^{3/2}$, and for slopes below 0.02 rad ignoring $v'^2$ costs under $0.1\,\%$. The same assumption makes superposition valid (Section 6).

### 1.2 Sketching the elastic curve from the moment diagram

Before computing, sketch. The moment diagram tells the curvature at every point:

- $M>0$: curve **concave up**; $M<0$: **concave down**; $M=0$: **inflection** (where $M$ changes sign).
- The supports fix the position: $v=0$ at a pin or roller; $v=0$ **and** $\theta=0$ at a fixed end.
- Draw a smooth curve through those constraints with the right curvature signs. The sketch gives the **direction** of the answer and catches sign errors.

A beam of constant $EI$ carrying a downward load on a simple span sags (concave up) everywhere; an overhang forces a hogging (concave down) region over the support (Worked Example 4).

> [!note] What the equation leaves out
> The relation $EI\,v''=M$ includes only the **bending** strain. Transverse shear also deflects the beam, by an amount that is small for slender beams and is estimated in Section 9.4. Support settlement, temperature gradients through the depth, and plastic action are outside it.

---

## 2. Double integration

Substituting $M(x)$ into $EI\,v''=M$ and integrating twice gives

$$EI\,\theta=EI\,v'=\int M\,dx+C_1\qquad EI\,v=\iint M\,dx\,dx+C_1x+C_2$$

The two constants $C_1$ and $C_2$ come from the conditions at the supports. If $M(x)$ has a different expression in each interval between loads, each interval has its own pair of constants, and **continuity conditions** at the interval boundaries supply the extra equations.

![[3.8-02-boundary-continuity-conditions.png|660]]
*Fig. 2. The conditions that fix the constants: boundary conditions at supports and ends, continuity conditions at interior points. Hibbeler Ch. 12.*

> [!tip] Quick fact
> **Procedure.**
> 1. Find the reactions; write $M(x)$ for each interval (one expression per interval between loads, supports and changes of $EI$).
> 2. Integrate twice, introducing two constants per interval.
> 3. Apply the boundary conditions of Fig. 2 at the ends and supports, and the continuity of $v$ and $\theta$ at each junction between intervals.
> 4. Solve for the constants; then read the slope and deflection anywhere. For the maximum deflection find where $\theta=0$.
>
> *(Hibbeler Ch. 12; Pytel and Singer Ch. 6)*

If the beam has $n$ intervals, there are $2n$ constants and $2n$ conditions: two per interval boundary (continuity of $v$ and $\theta$) and the support conditions. For one point load there are two intervals, so four constants, and the equations are two continuity conditions and two support conditions. A uniform load that covers the whole beam needs only one interval, which is why the uniform-load entries of Section 5 are easy to derive.

> [!example] Worked Example 1. Simply supported beam with an off-centre load (board-style problem built on Section 2)
> A simply supported beam has span $L=6$ m and carries $P=24$ kN at $a=2$ m from the left support $A$ ($b=4$ m from $B$). $EI=20\,000$ kN$\cdot$m$^2$. Find the slope at each support, the deflection under the load and the maximum deflection.
>
> **Basis:** weight neglected; $EI$ constant; $v$ positive upward, so the downward deflections are negative.
>
> **Step 1. Reactions.**
>
> $R_A=Pb/L=24(4)/6=16$ kN, $R_B=8$ kN
>
> **Step 2. Moment in each interval.**
>
> $0\le x\le2$: $EI\,v_1''=16x$
>
> $2\le x\le6$: $EI\,v_2''=16x-24(x-2)$
>
> **Step 3. Integrate.**
>
> $EI\,v_1'=8x^2+C_1$ and $EI\,v_1=\tfrac{8}{3}x^3+C_1x+C_2$
>
> $EI\,v_2'=8x^2-12(x-2)^2+C_3$ and $EI\,v_2=\tfrac{8}{3}x^3-4(x-2)^3+C_3x+C_4$
>
> **Step 4. Conditions.** $v_1(0)=0\Rightarrow C_2=0$. At $x=2$ the slopes agree: $8(4)+C_1=8(4)+C_3\Rightarrow C_3=C_1$. The deflections agree: $\tfrac{8}{3}(8)+2C_1=\tfrac{8}{3}(8)+2C_3+C_4\Rightarrow C_4=0$. At $x=6$, $v_2=0$:
>
> $\tfrac{8}{3}(216)-4(64)+6C_1=0\Rightarrow 576-256+6C_1=0\Rightarrow C_1=-53.33\ \text{kN}\cdot\text{m}^2$
>
> **Step 5. Slopes.**
>
> $\theta_A=C_1/EI=-53.33/20\,000=-0.002667$ rad (the beam turns clockwise at $A$)
>
> At $x=6$: $EI\,\theta_B=8(36)-12(16)-53.33=42.67$, so $\theta_B=+0.002133$ rad.
>
> **Step 6. Deflection under the load** ($x=2$).
>
> $EI\,v=\tfrac{8}{3}(8)-53.33(2)=-85.33$ kN$\cdot$m$^3$, so $v=-85.33/20\,000=-4.267$ mm
>
> **Step 7. Maximum deflection.** The longer interval is $2\le x\le6$. Set $\theta=0$ there: $8x^2-12(x-2)^2-53.33=0\Rightarrow-4x^2+48x-101.33=0\Rightarrow x=2.734$ m. Then
>
> $EI\,v=\tfrac{8}{3}(20.44)-4(0.734)^3-53.33(2.734)=54.50-1.58-145.8=-92.9$ kN$\cdot$m$^3$, so $v_{\max}=-92.9/20\,000=-4.645$ mm.
>
> ![[3.8-03-double-integration-simple-beam.png|560]]
> *Fig. 3. Worked Example 1: loading, moment diagram and elastic curve.*
>
> > [!success] Answer
> > $\theta_A=-0.002667$ rad, $\theta_B=+0.002133$ rad; $v=-4.267$ mm under the load; $v_{\max}=-4.645$ mm (downward) at $x=2.734$ m, **not** under the load.

The maximum lies in the **longer** segment, 0.73 m from the load, and the deflection under the load is 8 % smaller. Section 5.2 gives the closed form for one off-centre load.

> [!warning] Trap
> The maximum deflection of a beam with an off-centre load is **not** under the load. It is at the point of zero slope, in the longer segment, never farther than $0.077L$ from the midspan. Using the deflection under the load is an error of 8 % in this example.

---

## 3. Discontinuity (Macaulay) functions

Double integration with one expression per interval needs $2n$ constants. **Macaulay's method** writes a single expression for $M$ that is valid along the whole beam, so only $C_1$ and $C_2$ remain.

> [!info] Macaulay (singularity) bracket
> $\langle x-a\rangle^n$ equals $(x-a)^n$ when $x\ge a$ and is **zero** when $x<a$. It is integrated like an ordinary power, **keeping the bracket**:
>
> $$\int\langle x-a\rangle^n\,dx=\frac{\langle x-a\rangle^{n+1}}{n+1}\quad(n\ge0)$$
>
> A concentrated load $P$ at $a$ contributes $-P\langle x-a\rangle$ to $M$. A couple $M_0$ applied at $a$ contributes $M_0\langle x-a\rangle^0$ (it is zero before $a$ and $M_0$ after it, with the sign of the couple in the convention of this pack). A uniform load $w$ that **begins** at $a$ contributes $-\tfrac{w}{2}\langle x-a\rangle^2$.
>
> A uniform load that **ends** before the end of the beam is continued to the end of the beam, and an equal and opposite load is added from the point where the real load ends: $-\tfrac{w}{2}\langle x-a\rangle^2+\tfrac{w}{2}\langle x-c\rangle^2$.
>
> *(Hibbeler Ch. 12, discontinuity functions; Pytel and Singer Ch. 6)*

> [!tip] Quick fact
> - Write $M$ from the **left end**, using the reactions already found, with **one term per load**.
> - Integrate twice, keep the brackets, add $C_1x$ and $C_2$ **once**.
> - At the left end every bracket is zero, so a **pin or fixed end at $x=0$** gives $C_2=0$ at once.
> - To evaluate at a given $x$, **drop every bracket whose $x-a$ is negative**.

> [!example] Worked Example 2. Partial uniform load and a point load, one equation for the whole beam (board-style problem built on Section 3)
> A simply supported beam, $L=8$ m, carries a uniform load of 12 kN/m from $x=0$ to $x=4$ m and a 20 kN load at $x=6$ m. $EI=40\,000$ kN$\cdot$m$^2$. Find the slope at $A$, the deflection at $x=4$ m and $x=6$ m, and the maximum deflection.
>
> **Step 1. Reactions.** Moments about $B$:
>
> $R_A(8)=12(4)(6)+20(2)=328\Rightarrow R_A=41$ kN, $R_B=68-41=27$ kN
>
> **Step 2. One moment equation** (the 12 kN/m load continued to the right end and cancelled from $x=4$):
>
> $M=41x-6x^2+6\langle x-4\rangle^2-20\langle x-6\rangle$
>
> **Step 3. Integrate twice.**
>
> $EI\,\theta=20.5x^2-2x^3+2\langle x-4\rangle^3-10\langle x-6\rangle^2+C_1$
>
> $EI\,v=6.8333x^3-0.5x^4+0.5\langle x-4\rangle^4-3.3333\langle x-6\rangle^3+C_1x+C_2$
>
> **Step 4. Constants.** $v(0)=0\Rightarrow C_2=0$. At $x=8$ all brackets are active:
>
> $6.8333(512)-0.5(4096)+0.5(256)-3.3333(8)+8C_1=0\Rightarrow1552.0+8C_1=0\Rightarrow C_1=-194.0$ kN$\cdot$m$^2$
>
> **Step 5. Slope at $A$.**
>
> $\theta_A=-194.0/40\,000=-0.004850$ rad
>
> **Step 6. Deflections.**
>
> $x=4$: $EI\,v=6.8333(64)-0.5(256)-194(4)=-466.7\Rightarrow v=-11.67$ mm
>
> $x=6$: $EI\,v=6.8333(216)-0.5(1296)+0.5(16)-194(6)=-328.0\Rightarrow v=-8.20$ mm
>
> **Step 7. Maximum.** Try $\theta=0$ in the first interval: $20.5x^2-2x^3-194=0\Rightarrow x=3.912$ m ($<4$, so the first interval is right). Then
>
> $EI\,v=6.8333(59.87)-0.5(234.2)-194(3.912)=-466.9\Rightarrow v_{\max}=-11.67$ mm
>
> ![[3.8-04-macaulay-beam.png|560]]
> *Fig. 4. Worked Example 2: loading, moment diagram and elastic curve.*
>
> > [!success] Answer
> > $\theta_A=-0.00485$ rad; $v(4\ \text{m})=-11.67$ mm; $v(6\ \text{m})=-8.20$ mm; $v_{\max}=-11.67$ mm at $x=3.91$ m.

---

## 4. Moment-area theorems

Double integration needs $M(x)$ in closed form. The **moment-area theorems** read slope and deflection **from the area of the $M/EI$ diagram**. They are fastest for point-load beams, for stepped $EI$, and for finding one deflection at one point.

Integrating $d\theta=(M/EI)\,dx$ between two points $A$ and $B$ gives the first theorem; taking the moment of that area about $B$ gives the second.

![[3.8-05-moment-area-theorems.png|620]]
*Fig. 5. The two moment-area theorems. Hibbeler Ch. 12; Pytel and Singer Ch. 6.*

> [!info] Moment-area theorems
> **Theorem I.** The change of slope between two points of the elastic curve equals the area of the $M/EI$ diagram between them:
>
> $$\theta_{B/A}=\theta_B-\theta_A=\int_A^B\frac{M}{EI}\,dx$$
>
> **Theorem II.** The vertical deviation $t_{B/A}$ of point $B$ from the **tangent drawn at $A$** equals the moment about $B$ of the $M/EI$ area between $A$ and $B$:
>
> $$t_{B/A}=\int_A^B\frac{M}{EI}\,\bar x_B\,dx=A_M\,\bar x_B$$
>
> A positive area (sagging $M$) means $B$ lies **above** the tangent at $A$. $t_{B/A}$ is **not** the deflection of $B$; it is measured from a tangent. $t_{B/A}\ne t_{A/B}$.
>
> *(Hibbeler Ch. 12; Pytel and Singer Ch. 6)*

Areas and centroids needed for the $M/EI$ diagram (the distance is from the stated end):

| Shape of $M/EI$ | Area | Centroid |
|---|---|---|
| Rectangle, base $b$, height $h$ | $bh$ | $b/2$ |
| Triangle (zero at one end, $h$ at the other) | $bh/2$ | $b/3$ from the end of height $h$ |
| Parabola, zero slope at the vertex (uniform load), height $h$ at the other end | $bh/3$ | $3b/4$ from the vertex ($b/4$ from the end of height $h$) |
| Full parabola, symmetric (uniform load on a simple span) | $2bh/3$ | $b/2$ |

> [!tip] Quick fact
> - **Cantilever:** the tangent at the fixed end is the original axis, so the deflection of the tip equals $t_{\text{tip}/\text{wall}}$ and the tip slope equals $\theta_{\text{tip}/\text{wall}}$, directly from the area of $M/EI$.
> - **Symmetric beam, symmetric load:** the slope at midspan is zero; use the midspan tangent as the reference.
> - **Simply supported beam:** find $\theta_A$ from $\theta_A=t_{B/A}/L$ (both supports have $v=0$), then $v$ at any point is $\theta_A x-t_{x/A}$.
> - Where $EI$ changes, divide $M$ by the local $EI$ before taking areas; the $M/EI$ diagram then **jumps** at the change of section.

**Simply supported beam, central load.** The $M/EI$ diagram is a triangle of peak $PL/4EI$. Its area is $\tfrac12L\cdot PL/4EI=PL^2/8EI$ with centroid $L/2$ from $B$, so $t_{B/A}=PL^3/16EI$ and $\theta_A=t_{B/A}/L=PL^2/16EI$. For midspan $C$, the left half triangle has area $PL^2/16EI$ and its centroid is $L/6$ from $C$, so $t_{C/A}=PL^3/96EI$. Then $\delta_C=\theta_A\,L/2-t_{C/A}=PL^3/32EI-PL^3/96EI=PL^3/48EI$, the table entry S1.

> [!example] Worked Example 3. Cantilever of stepped section by the moment-area theorems (board-style problem built on Section 4)
> A cantilever is 4 m long with a 15 kN load at the free end. For the half next to the wall the flexural rigidity is $2EI$, and for the outer half it is $EI$, with $EI=12\,000$ kN$\cdot$m$^2$. Find the deflection and the slope at the free end.
>
> **Basis:** the tangent at the wall is horizontal, so the tip slope is $\theta_{\text{tip}/\text{wall}}$ and the tip deflection is $t_{\text{tip}/\text{wall}}$. Take $s$ from the tip; $M=15s$.
>
> **Step 1. The $M/EI$ diagram in three pieces.**
>
> | Piece | Range of $s$ (m) | $M/EI$ (rad/m) | Area (rad) | Centroid from the tip (m) |
> |---|---|---|---|---|
> | Triangle, section $EI$ | 0 to 2 | 0 to $30/12\,000=0.0025$ | $\tfrac12(2)(0.0025)=0.00250$ | $2(2)/3=1.3333$ |
> | Rectangle, section $2EI$ | 2 to 4 | $30/24\,000=0.00125$ | $0.00125(2)=0.00250$ | $3.000$ |
> | Triangle on top, section $2EI$ | 2 to 4 | 0 to $0.00125$ | $\tfrac12(2)(0.00125)=0.00125$ | $2+2(2)/3=3.3333$ |
>
> **Step 2. Theorem I.**
>
> $\theta_{\text{tip}}=0.00250+0.00250+0.00125=0.00625$ rad
>
> **Step 3. Theorem II** (moments about the tip):
>
> $\delta_{\text{tip}}=0.00250(1.3333)+0.00250(3.000)+0.00125(3.3333)=0.003333+0.007500+0.004167=0.01500$ m
>
> ![[3.8-08-moment-area-stepped-cantilever.png|560]]
> *Fig. 6. Worked Example 3: the $M/EI$ diagram jumps where the stiffness changes.*
>
> > [!success] Answer
> > Tip slope $0.00625$ rad; tip deflection $15.0$ mm downward. The uniform cantilever of rigidity $EI$ would deflect $PL^3/3EI=24$ mm: the stiffer half saves 9 mm.

---

## 5. Standard slopes and deflections

Most of the deflections asked at the board are table entries. Each entry below was derived by double integration (Section 2) and rechecked numerically; the derivations differ only in $M(x)$. The notation: $\delta$ is the magnitude of the downward deflection, $\theta$ the magnitude of the end slope, $L$ the span.

### 5.1 Cantilevers (fixed at the left, free at the right)

![[3.8-06-standard-cantilever-cases.png|660]]
*Fig. 7. Cantilever cases C1 to C6: slope and deflection at the free end. Hibbeler Ch. 12 inside cover; Pytel and Singer Ch. 6.*

For the load at $a$ from the wall in case C2, the deflection **under** the load is $Pa^3/3EI$; beyond the load the beam stays straight, so $\delta_{\text{tip}}=Pa^3/3EI+\theta(L-a)=Pa^2(3L-a)/6EI$.

### 5.2 Simply supported beams

![[3.8-07-standard-simply-supported-cases.png|660]]
*Fig. 8. Simply supported cases S1 to S6. Hibbeler Ch. 12 inside cover; Pytel and Singer Ch. 6.*

For case S2 let $c$ be the **shorter** distance from the load to a support. The maximum deflection lies on the longer side, at $x_m=\sqrt{(L^2-c^2)/3}$ from the **far** support, and

$$\delta_{\max}=\frac{Pc\,(L^2-c^2)^{3/2}}{9\sqrt3\,LEI}$$

In Worked Example 1, $c=2$ m and $x_m=3.266$ m from $B$ (2.734 m from $A$).

**Overhanging beam, load $P$ at the free end** (span $L$, overhang $a$), the case that follows from S5 (Worked Example 4):

$$\theta_B=\frac{PaL}{3EI}\qquad\delta_{\text{tip}}=\frac{Pa^2(L+a)}{3EI}\qquad\theta_{\text{tip}}=\frac{Pa(2L+3a)}{6EI}\qquad\delta_{\text{mid-span (up)}}=\frac{PaL^2}{16EI}$$

### 5.3 Maximum slope and deflection at a glance

| Beam and load | Maximum slope | Maximum deflection |
|---|---|---|
| Cantilever, end load $P$ | $PL^2/2EI$ | $PL^3/3EI$ |
| Cantilever, uniform load $w$ | $wL^3/6EI$ | $wL^4/8EI$ |
| Cantilever, triangular load ($w_0$ at wall) | $w_0L^3/24EI$ | $w_0L^4/30EI$ |
| Simple beam, central load $P$ | $PL^2/16EI$ | $PL^3/48EI$ |
| Simple beam, uniform load $w$ | $wL^3/24EI$ | $5wL^4/384EI$ |
| Simple beam, triangular load (zero at $A$, $w_0$ at $B$) | $w_0L^3/45EI$ at $B$ | $0.00652\,w_0L^4/EI$ at $0.519L$ |
| Simple beam, couple $M_0$ at one end | $M_0L/3EI$ at that end | $M_0L^2/(9\sqrt3\,EI)$ at $0.577L$ from the other end |
| Fixed-fixed beam, central load $P$ | 0 at the ends | $PL^3/192EI$ |
| Fixed-fixed beam, uniform load $w$ | 0 at the ends | $wL^4/384EI$ |
| Propped cantilever, uniform load $w$ (Section 8.1) | $wL^3/48EI$ at the prop | $\approx wL^4/185EI$ ($0.00542\,wL^4/EI$) at $0.4215L$ from the prop |

Compare the cases on the **same total load** $W$ and span:

| Support | Load | $\delta_{\max}$ | Ratio to the point-load case |
|---|---|---|---|
| Cantilever | $W$ at the tip | $WL^3/3EI$ | 1 |
| Cantilever | $W$ uniform | $WL^3/8EI$ | $3/8$ |
| Simple | $W$ central | $WL^3/48EI$ | 1 |
| Simple | $W$ uniform | $5WL^3/384EI$ | $5/8$ |
| Fixed-fixed | $W$ central | $WL^3/192EI$ | 1 |
| Fixed-fixed | $W$ uniform | $WL^3/384EI$ | $1/2$ |

Fixing both ends cuts the central-load deflection to $1/4$ of the simple beam's ($WL^3/192$ against $WL^3/48$), and the uniform-load deflection to $1/5$ ($1/384$ against $5/384$). A simply supported beam with a central load deflects $8/5$ as much as with the same load spread uniformly.

> [!tip] Quick fact
> - **Scaling:** $\delta\propto PL^3/EI$ for a point load and $wL^4/EI$ for a uniform load. For a rectangle $I=bh^3/12$: **doubling the depth divides the deflection by 8; doubling the width halves it**. For a round bar, doubling the diameter divides it by 16.
> - A cantilever carrying a load $W$ spread over its length deflects **$3/8$** of what it does with $W$ at the tip.
> - The **centre** deflection of a simply supported beam differs from the maximum by under 1 % for any ordinary load ($5w_0L^4/768EI$ against $0.00652\,w_0L^4/EI$ for the triangular load).
> - **Unit pairs:** with $EI$ in kN$\cdot$m$^2$ use kN and m (answer in m); with N and mm, $EI$ in N$\cdot$mm$^2$. **1 kN$\cdot$m$^2=10^9$ N$\cdot$mm$^2$.** In English units, $E\approx30\times10^6$ psi for steel, loads in lb, lengths in in.

> [!note] Slope in radians
> Every slope formula gives radians. A board answer asked in degrees needs $\times180/\pi$; the small-angle approximation $\tan\theta\approx\theta$ is built in.

---

## 6. Superposition

For a linear elastic beam with small slopes, the slope or deflection produced by several loads acting together is the **sum of the values produced by each load alone**, acting on the same beam with the same supports. The reason is the linearity of $EI\,v''=M$: $M$ is the sum of the moments of the separate loads, so $v$ is the sum of their curves.

![[3.8-10-superposition-udl-plus-load.png|560]]
*Fig. 9. A uniform load and a central load on a simple span: the deflections at midspan add. Hibbeler Ch. 12.*

> [!tip] Quick fact
> - Superposition needs: **linear** material ($\sigma\le$ proportional limit), **small** slopes, and the **same supports** in every case.
> - Add values **at the same point and in the same direction**. The maxima add only if they occur at the same point (for a uniform load plus a central load on a simple beam they do: both at midspan).
> - A beam can also be **divided** into parts: an overhang acts as a cantilever fixed at the support, **rotated** by the slope of the main span there. The tip deflection is the rotation times the overhang plus the cantilever deflection.
> - Superposition does **not** apply to deflection that depends on the load squared, such as a beam under a large axial load (beam-columns, [[Columns and Struts]]).

> [!example] Worked Example 4. Overhanging beam with a tip load (board-style problem built on Section 6)
> A beam rests on supports $A$ and $B$ 4 m apart and overhangs $B$ by $a=1.5$ m to the tip $C$, where a 10 kN load acts downward. $EI=8000$ kN$\cdot$m$^2$. Find the slope at $A$ and $B$, the deflection at $C$, and the deflection at midspan.
>
> **Basis:** weight neglected; $EI$ constant.
>
> **Step 1. Moment over the support.** The overhang transfers $M_B=Pa=10(1.5)=15$ kN$\cdot$m (hogging) to the span $AB$.
>
> **Step 2. Span $AB$ alone**, a simple beam loaded by the couple $M_B$ at $B$ (case S5):
>
> $\theta_A=M_BL/6EI=15(4)/6(8000)=0.001250$ rad
>
> $\theta_B=M_BL/3EI=15(4)/3(8000)=0.002500$ rad
>
> Midspan: $M_BL^2/16EI=15(16)/16(8000)=1.875$ mm, **upward**.
>
> **Step 3. Overhang $BC$** as a cantilever fixed at $B$ and rotated by $\theta_B$ (case C1):
>
> $\delta_C=\theta_Ba+Pa^3/3EI=0.0025(1.5)+10(3.375)/3(8000)=3.750+1.406=5.156$ mm
>
> Check with the formula of Section 5.2: $Pa^2(L+a)/3EI=10(2.25)(5.5)/24\,000=5.156$ mm.
>
> ![[3.8-09-overhang-beam.png|560]]
> *Fig. 10. Worked Example 4: the span lifts between the supports while the tip drops.*
>
> > [!success] Answer
> > $\theta_A=0.001250$ rad, $\theta_B=0.002500$ rad; tip deflection $5.16$ mm down; midspan deflection $1.88$ mm **up**.

> [!example] Worked Example 5. Section sized for a deflection limit (board-style problem built on Section 6)
> A simply supported steel beam of span $L=5$ m carries a uniform load of 8 kN/m (including its own weight) and a 20 kN load at midspan. The deflection must not exceed $L/360$. $E=200$ GPa. Find the least second moment of area.
>
> **Basis:** both loads give their maximum deflection at midspan, so the two values add.
>
> **Step 1. Allowable deflection.** $\delta_{\text{all}}=5000/360=13.89$ mm
>
> **Step 2. Superpose** (cases S3 and S1), with $EI$ factored out:
>
> $\delta=\dfrac{5wL^4}{384EI}+\dfrac{PL^3}{48EI}=\dfrac{1}{EI}\left[\dfrac{5(8)(625)}{384}+\dfrac{20(125)}{48}\right]=\dfrac{65.10+52.08}{EI}=\dfrac{117.19}{EI}$ (kN$\cdot$m$^3$)
>
> **Step 3. Solve for the rigidity.**
>
> $EI=117.19/0.01389=8437.5$ kN$\cdot$m$^2$
>
> **Step 4. Second moment of area.** $E=200\times10^6$ kN/m$^2$:
>
> $I=8437.5/200\times10^6=4.219\times10^{-5}\ \text{m}^4=4219\ \text{cm}^4$
>
> > [!success] Answer
> > $I\ge4219$ cm$^4$ ($4.22\times10^7$ mm$^4$). The section is then checked for bending stress with the moment of the combined loading, $wL^2/8+PL/4=25+25=50$ kN$\cdot$m.

A deflection limit often fixes the section where stress alone would allow a smaller one; the longer the span, the more likely it governs.

---

## 7. The conjugate beam method

The conjugate beam method is the moment-area theorems restated as statics. Compare $EI\,v''=M$ with $dV/dx=-w$ and $dM/dx=V$: if a fictitious beam, the **conjugate beam**, is loaded with the real beam's $M/EI$ diagram as its distributed load (with the sign that makes the load act upward where $M$ is positive), then its shear is the real **slope** and its moment is the real **deflection**.

![[3.8-11-conjugate-beam-supports.png|620]]
*Fig. 11. Support conversions that make the conjugate beam consistent with the real beam. Hibbeler Ch. 12; Pytel and Singer Ch. 6.*

> [!info] Conjugate beam rules
> 1. The conjugate beam has the **same length** as the real beam and is loaded with $M/EI$.
> 2. **Slope** at a point of the real beam $=$ **shear** at that point of the conjugate beam; **deflection** $=$ **bending moment** of the conjugate beam.
> 3. Supports are converted as in Fig. 11: pin and roller ends stay pins and rollers; a **fixed end becomes a free end** and a **free end becomes a fixed end**; an interior support becomes an internal hinge, and the reverse.
>
> *(Hibbeler Ch. 12)*

**Simply supported beam, central load.** The conjugate beam is the same simple span with a triangular load of peak $PL/4EI$. Its reactions are each half the triangle's area, $PL^2/16EI$, which is $\theta_A$ (case S1). Its moment at midspan is $\dfrac{PL^2}{16EI}\dfrac{L}{2}-\dfrac{PL^2}{16EI}\dfrac{L}{6}=\dfrac{PL^3}{48EI}$, the midspan deflection.

**Cantilever, end load.** The conjugate beam is **fixed at the real free end** and free at the wall, with a triangular load that grows from zero at the fixed end to $PL/EI$ at the free end. The shear at the fixed end of the conjugate beam is the triangle's area, $PL^2/2EI$ (the real tip slope); its moment there is that area times $2L/3$, giving $PL^3/3EI$ (the real tip deflection).

> [!note] Which method to use
> Double integration suits a single closed-form $M(x)$; Macaulay functions suit several loads on one beam; moment-area and conjugate beam suit **one deflection at one point**, and handle stepped $EI$ without extra constants. For the board, the **standard table with superposition** is faster than any of them.

---

## 8. Statically indeterminate beams

A beam with more reactions than the equations of statics provide is **statically indeterminate**: a propped cantilever (one extra reaction), a fixed-fixed beam (two extra), a continuous beam over three or more supports. The deflection supplies the missing equations: the supports **constrain** the elastic curve, so the **compatibility conditions** on slope and deflection at the redundant supports are written and solved together with statics.

> [!tip] Quick fact
> **Superposition method.**
> 1. Choose the redundant reaction (a support force or a fixed-end moment) and **remove** it; the beam is now determinate.
> 2. Find the deflection (or slope) **at the redundant** caused by the real load, from the table.
> 3. Apply the redundant as a load on the determinate beam; find the deflection it produces at its own point.
> 4. **Compatibility:** the two add to the **actual** deflection (zero for a rigid support, $-R/k$ on a spring).
> 5. Solve for the redundant, then find the other reactions by statics.
>
> *(Hibbeler Ch. 12; Pytel and Singer Ch. 7)*

### 8.1 Propped cantilever

Remove the prop at $B$. The cantilever under $w$ deflects $wL^4/8EI$ at $B$; the prop force $R_B$ pushes it back by $R_BL^3/3EI$. Compatibility, $v_B=0$:

$$\frac{wL^4}{8EI}=\frac{R_BL^3}{3EI}\Rightarrow R_B=\frac{3wL}{8}\qquad R_A=\frac{5wL}{8}\qquad M_A=\frac{wL^2}{2}-R_BL=\frac{wL^2}{8}$$

The moment along the beam, $M=-wL^2/8+5wLx/8-wx^2/2$ from the wall, is zero at $x=L/4$ and has its maximum positive value $9wL^2/128$ at $x=5L/8$ from the wall ($3L/8$ from the prop). The maximum deflection is at $x=L(1+\sqrt{33})/16=0.4215L$ from the prop.

> [!example] Worked Example 6. Propped cantilever under a uniform load (board-style problem built on Section 8.1)
> A cantilever of span $L=6$ m is propped at its free end. It carries $w=20$ kN/m over the whole span, $EI=60\,000$ kN$\cdot$m$^2$. Find the reactions, the points of zero moment, and the maximum deflection.
>
> **Step 1. Prop reaction** (compatibility, $v_B=0$).
>
> $R_B=3wL/8=3(20)(6)/8=45$ kN
>
> **Step 2. Wall reactions** (statics).
>
> $R_A=wL-R_B=120-45=75$ kN
>
> $M_A=wL^2/8=20(36)/8=90$ kN$\cdot$m (hogging)
>
> **Step 3. Moment and its zero.** $M(x)=-90+75x-10x^2$; $M=0$ at $x=\dfrac{75-\sqrt{75^2-4(10)(90)}}{20}=\dfrac{75-45}{20}=1.5$ m ($=L/4$). Maximum positive moment: at $x=75/20=3.75$ m, $M=-90+75(3.75)-10(14.06)=50.6$ kN$\cdot$m.
>
> **Step 4. Deflection.** Integrating twice with $\theta=v=0$ at the wall gives a maximum at $x=3.47$ m from the wall (2.53 m from the prop):
>
> $v_{\max}=0.005416\,wL^4/EI=0.005416(20)(1296)/60\,000=2.34$ mm
>
> Check at midspan: $v=wL^4/192EI=2.25$ mm. The slope at the prop is $wL^3/48EI=20(216)/48(60\,000)=0.001500$ rad.
>
> ![[3.8-12-propped-cantilever.png|560]]
> *Fig. 12. Worked Example 6: moment diagram and elastic curve of the propped cantilever.*
>
> > [!success] Answer
> > $R_A=75$ kN, $R_B=45$ kN, $M_A=90$ kN$\cdot$m; $M=0$ at 1.5 m from the wall; $M_{\max}^+=50.6$ kN$\cdot$m; $v_{\max}=2.34$ mm downward.

Without the prop the deflection would be $wL^4/8EI=432$ mm and the wall moment $wL^2/2=360$ kN$\cdot$m.

### 8.2 Fixed-fixed beam

With both ends fixed, $\theta_A=\theta_B=0$, so by the first moment-area theorem **the area of the $M/EI$ diagram between $A$ and $B$ is zero**. Treat the beam as a simple beam (the free moment diagram, positive) plus end moments $M_A$, $M_B$ (negative). For the central load the free-moment area is $\tfrac12L(PL/4)=PL^2/8$; the end moments are equal and constant, with area $M_AL$:

$$M_AL=\frac{PL^2}{8}\Rightarrow M_A=M_B=\frac{PL}{8}\qquad\delta_{\max}=\frac{PL^3}{192EI}$$

![[3.8-13-fixed-fixed-moment-diagrams.png|560]]
*Fig. 13. Fixed-fixed beam: the free moment diagram minus the constant end moments gives the resultant diagram.*

| Fixed-fixed beam, load | End moments (magnitude) | Moment at the load or midspan | Maximum deflection |
|---|---|---|---|
| Central load $P$ | $PL/8$ at both ends | $+PL/8$ | $PL^3/192EI$ |
| Load $P$ at $a$ from $A$ ($b=L-a$) | $M_A=Pab^2/L^2$, $M_B=Pa^2b/L^2$ | $+2Pa^2b^2/L^3$ (under the load) | not tabulated; use superposition |
| Uniform load $w$ | $wL^2/12$ at both ends | $+wL^2/24$ | $wL^4/384EI$ |

The larger end moment is at the support **nearer** the load. The points of contraflexure for the central load are at $L/4$ and $3L/4$.

> [!example] Worked Example 7. Fixed-fixed beam, central load, compared with the simple beam (board-style problem built on Section 8.2)
> A beam of span $L=6$ m has both ends built in and carries a 40 kN load at midspan. $EI=15\,000$ kN$\cdot$m$^2$. Find the end moment, the moment at midspan and the maximum deflection; compare the simply supported beam. For a second load case, find the end moments when a 30 kN load acts 2 m from $A$.
>
> **Step 1. End moment.** $M_A=M_B=PL/8=40(6)/8=30$ kN$\cdot$m (hogging).
>
> **Step 2. Midspan moment.** $PL/4-PL/8=60-30=+30$ kN$\cdot$m (sagging).
>
> **Step 3. Deflection.**
>
> $\delta_{\max}=PL^3/192EI=40(216)/192(15\,000)=3.00$ mm
>
> The simply supported beam: $PL^3/48EI=12.0$ mm, four times as much; its moment is $PL/4=60$ kN$\cdot$m, twice as much.
>
> **Step 4. Off-centre load** ($P=30$ kN, $a=2$ m, $b=4$ m):
>
> $M_A=Pab^2/L^2=30(2)(16)/36=26.67$ kN$\cdot$m
>
> $M_B=Pa^2b/L^2=30(4)(4)/36=13.33$ kN$\cdot$m (the support nearer the load takes more)
>
> > [!success] Answer
> > $M_A=M_B=30$ kN$\cdot$m, midspan $+30$ kN$\cdot$m, $\delta_{\max}=3.00$ mm. Off-centre: $M_A=26.67$ kN$\cdot$m, $M_B=13.33$ kN$\cdot$m.

### 8.3 Continuous beams

A continuous beam rests on three or more supports. Two ways solve it.

**Superposition.** For two equal spans $L$ under a uniform load, remove the middle support. The beam of length $2L$ deflects $5w(2L)^4/384EI=5wL^4/24EI$ at the middle; the reaction $R_B$ gives $R_B(2L)^3/48EI=R_BL^3/6EI$. Equating gives

$$R_B=\frac{5wL}{4}\qquad R_A=R_C=\frac{3wL}{8}\qquad M_B=-\frac{wL^2}{8}$$

**Three-moment equation** (constant $EI$, rigid supports, hogging moment negative). For three consecutive supports $A$, $B$, $C$ with spans $L_1$ and $L_2$:

$$M_AL_1+2M_B(L_1+L_2)+M_CL_2=-\frac{6A_1\bar a_1}{L_1}-\frac{6A_2\bar b_2}{L_2}$$

Here $A_1$ and $A_2$ are the areas of the **free** (simply supported) moment diagrams of the two spans; $\bar a_1$ is the distance from $A$ to the centroid of $A_1$ and $\bar b_2$ the distance from $C$ to that of $A_2$. For a span under a uniform load $6A\bar a/L=wL^3/4$; under a central load $P$ it is $3PL^2/8$.

![[3.8-14-continuous-beam-three-moment.png|560]]
*Fig. 14. Worked Example 8: moment diagram of the two-span continuous beam, with the hogging peak over the interior support.*

> [!example] Worked Example 8. Two-span continuous beam, unequal spans (board-style problem built on Section 8.3)
> A beam rests on three simple supports $A$, $B$, $C$ with spans $L_1=6$ m and $L_2=4$ m and carries a uniform load of 10 kN/m over both spans. Find the interior moment and the three reactions.
>
> **Step 1. Three-moment equation** with $M_A=M_C=0$:
>
> $2M_B(6+4)=-\dfrac{10(6)^3}{4}-\dfrac{10(4)^3}{4}=-540-160=-700$
>
> $M_B=-35.0$ kN$\cdot$m
>
> **Step 2. End reactions** (each span as a simple beam, with the moment $M_B$ at its right or left end):
>
> $R_A=\dfrac{wL_1}{2}+\dfrac{M_B}{L_1}=30-\dfrac{35}{6}=24.17$ kN
>
> $R_C=\dfrac{wL_2}{2}+\dfrac{M_B}{L_2}=20-\dfrac{35}{4}=11.25$ kN
>
> **Step 3. Interior reaction.**
>
> $R_B=w(L_1+L_2)-R_A-R_C=100-24.17-11.25=64.58$ kN
>
> **Check by superposition.** Remove $B$ from the 10 m beam. The uniform load deflects the point 6 m from $A$ by $1240/EI$ (kN$\cdot$m$^3$), and a force $R_B$ at that point lifts it by $19.2R_B/EI$ (case S2: $a^2b^2/3L=36(16)/30=19.2$). Equating gives $R_B=1240/19.2=64.58$ kN.
>
> **Step 4. Span moments.** In $AB$, $M_{\max}=R_A^2/2w=29.2$ kN$\cdot$m at $x=2.42$ m from $A$; in $BC$, $R_C^2/2w=6.33$ kN$\cdot$m at 1.125 m from $C$.
>
> > [!success] Answer
> > $M_B=-35.0$ kN$\cdot$m; $R_A=24.17$ kN, $R_B=64.58$ kN, $R_C=11.25$ kN.

> [!warning] Trap
> A continuous beam does **not** have $R_B=wL_{\text{total}}/2$. The interior support carries more than its tributary share (64.6 kN against 50 kN here), and the end supports carry less. Taking the tributary share is an error of up to 25 %.

---

## 9. Energy methods

The deflections so far came from the **differential equation** of the beam. They can also come from **work and energy**, which is the natural route for impact loads, for springs and for deflections at a point where no load acts.

### 9.1 Strain energy and Castigliano's theorem

> [!info] Strain energy of a member
> The **strain energy** $U$ stored in a linear elastic member equals the work done on it by the loads that were applied slowly. For a member under a single internal action:
>
> $$U_{\text{axial}}=\int\frac{N^2}{2AE}\,dx\qquad U_{\text{bending}}=\int\frac{M^2}{2EI}\,dx\qquad U_{\text{torsion}}=\int\frac{T^2}{2GJ}\,dx\qquad U_{\text{shear}}=\int\frac{\kappa V^2}{2GA}\,dx$$
>
> where $\kappa$ is the shape factor for shear ($6/5$ for a rectangle). For a single load $P$ that moves through $\Delta$ in its own direction, $U=\tfrac12P\Delta$.
>
> **Castigliano's second theorem.** The deflection at a load, in the direction of the load, is the partial derivative of the strain energy with respect to that load:
>
> $$\Delta_i=\frac{\partial U}{\partial P_i}\qquad\text{for bending: }\ \Delta_i=\int\frac{M}{EI}\,\frac{\partial M}{\partial P_i}\,dx$$
>
> A **slope** is the derivative with respect to a couple applied at the point. *(Hibbeler Ch. 14; Pytel and Singer Ch. 6)*

> [!tip] Quick fact
> - **No load at the point wanted?** Apply a **dummy load** $Q$ there, in the direction of the desired deflection, write $M$ with $Q$ included, differentiate, then set $Q=0$.
> - Differentiate **before** integrating, so that only $\partial M/\partial Q$ (a simple function) is integrated against $M/EI$.
> - Castigliano's theorem gives the deflection **of the point and in the direction of the load**; it cannot give the deflection at a point of a single load in another direction without a dummy load.
> - The work equation $U=\tfrac12P\Delta$ gives the deflection under a **single** load only.

> [!example] Worked Example 9. Cantilever tip deflection by Castigliano, with a dummy load (board-style problem built on Section 9.1)
> A cantilever of length $L$ carries a uniform load $w$. Find the deflection of the free end.
>
> **Step 1. Dummy load.** No concentrated load acts at the tip, so apply $Q$ there. With $s$ measured from the tip, the moment (taken positive for hogging in this working) is
>
> $M=Qs+\tfrac{w}{2}s^2$
>
> **Step 2. Derivative.** $\partial M/\partial Q=s$.
>
> **Step 3. Set $Q=0$ and integrate.**
>
> $\delta=\dfrac{1}{EI}\displaystyle\int_0^L\tfrac{w}{2}s^2\,(s)\,ds=\dfrac{w}{2EI}\dfrac{L^4}{4}=\dfrac{wL^4}{8EI}$
>
> > [!success] Answer
> > $\delta_{\text{tip}}=wL^4/8EI$, which is case C3 of Section 5.1. The end-load case $M=Ps$ gives $\int Ps\cdot s\,ds/EI=PL^3/3EI$ in the same way.

### 9.2 The helical spring by energy

The wire of a close-coiled helical spring under an axial load $P$ carries mainly a **torque** $T=PD/2$ ($D$ the mean coil diameter). The $N$ active coils have a wire length $l=\pi DN$, and the polar moment of the wire section is $J=\pi d^4/32$.

> [!example] Worked Example 10. Axial deflection of a close-coiled helical spring (board-style problem built on Section 9.2)
> A spring has mean coil diameter $D=50$ mm, wire diameter $d=6$ mm and $N=10$ active coils; $G=80$ GPa. Find the deflection and the spring rate under $P=500$ N.
>
> **Basis:** only the torsion of the wire is counted; direct shear and curvature of the wire are neglected ([[Mechanical Springs]] carries the full treatment).
>
> **Step 1. Energy.**
>
> $U=\dfrac{T^2l}{2GJ}=\dfrac{(PD/2)^2(\pi DN)}{2G(\pi d^4/32)}=\dfrac{4P^2D^3N}{Gd^4}$
>
> **Step 2. Castigliano.**
>
> $\delta=\dfrac{\partial U}{\partial P}=\dfrac{8PD^3N}{Gd^4}$
>
> **Step 3. Numbers** ($G=80\,000$ N/mm$^2$):
>
> $\delta=\dfrac{8(500)(50)^3(10)}{80\,000(6)^4}=\dfrac{5.0\times10^9}{1.0368\times10^8}=48.2$ mm
>
> $k=P/\delta=500/48.2=10.37$ N/mm
>
> > [!success] Answer
> > $\delta=48.2$ mm; spring rate $10.4$ N/mm. In terms of the spring index $C=D/d$ the result is $\delta=8PC^3N/(Gd)$.

### 9.3 Impact on a beam

A weight $W$ dropped through a height $h$ onto a beam does work $W(h+\Delta)$, with $\Delta$ the deflection it causes at the point of impact. The beam stores $\tfrac12k\Delta^2$ with $k=W/\Delta_{st}$ its stiffness at that point, where $\Delta_{st}$ is the deflection the same weight would cause **if applied gradually**. Khurmi derives the same energy balance for a bar, giving $\sigma_i=\dfrac{W}{A}\left(1+\sqrt{1+\dfrac{2hAE}{Wl}}\right)$ *(Khurmi pp. 113-114)*; for a beam the stiffness $AE/l$ is replaced by $W/\Delta_{st}$:

$$W(h+\Delta)=\frac{W}{2\Delta_{st}}\Delta^2\ \Rightarrow\ \Delta=\Delta_{st}\left[1+\sqrt{1+\frac{2h}{\Delta_{st}}}\right]\qquad\sigma_{\max}=n\,\sigma_{st},\quad n=\frac{\Delta}{\Delta_{st}}$$

![[3.8-15-impact-on-beam.png|560]]
*Fig. 15. A falling weight on a beam: the dynamic deflection is the static one times the impact factor. Khurmi pp. 113-114 (bar); the beam form follows from the same energy balance.*

> [!tip] Quick fact
> - For $h=0$ (load **suddenly applied**, no fall) $n=2$: the deflection and stress are **double** the static values.
> - When $h\gg\Delta_{st}$, $n\approx\sqrt{2h/\Delta_{st}}$.
> - The method neglects the mass of the beam, which makes the result conservative (high).
> - Stress is scaled by the same factor as deflection, because both are proportional to the load.

> [!example] Worked Example 11. Weight dropped on the midpoint of a simply supported steel beam (board-style problem built on Section 9.3)
> A 250 N weight falls 50 mm onto the midpoint of a simply supported steel beam of span 1.5 m. The section is 40 mm wide by 60 mm deep (the depth is vertical), $E=200$ GPa. Find the maximum deflection and bending stress.
>
> **Basis:** beam mass neglected; $I=bh^3/12$.
>
> **Step 1. Section properties.**
>
> $I=40(60)^3/12=7.2\times10^5$ mm$^4$, $S=40(60)^2/6=2.4\times10^4$ mm$^3$
>
> **Step 2. Static deflection and stress** (case S1):
>
> $\Delta_{st}=\dfrac{WL^3}{48EI}=\dfrac{250(1500)^3}{48(200\,000)(7.2\times10^5)}=0.1221$ mm
>
> $\sigma_{st}=\dfrac{WL/4}{S}=\dfrac{250(1500)/4}{24\,000}=3.906$ MPa
>
> **Step 3. Impact factor.**
>
> $n=1+\sqrt{1+\dfrac{2(50)}{0.1221}}=1+\sqrt{819.9}=29.64$
>
> **Step 4. Dynamic values.**
>
> $\Delta=29.64(0.1221)=3.62$ mm
>
> $\sigma_{\max}=29.64(3.906)=115.8$ MPa
>
> > [!success] Answer
> > $\Delta_{\max}=3.62$ mm; $\sigma_{\max}=115.8$ MPa, 29.6 times the static stress.

### 9.4 Deflection added by shear

The shear force strains the beam as well. For a cantilever of rectangular section with an end load, the shear deflection is $\delta_s=\kappa PL/GA$ with $\kappa=6/5$, against the bending deflection $\delta_b=PL^3/3EI$. Their ratio is $\delta_s/\delta_b=0.3\,(E/G)(h/L)^2$ for depth $h$ and length $L$. This is a standard result from shear strain energy that the sources of this pack do not derive[^shear-defl]. With $E/G=2.6$ (steel), the ratio is $0.78(h/L)^2$: about **0.8 %** when the span is ten times the depth, **4.9 %** when it is four times. The methods of Sections 2 to 8 neglect it, which is why they are limited to **slender** beams ($L/h\gtrsim10$); a deep short beam needs the shear term added. The shear stress itself is in [[Transverse Shear]].

---

## 10. Links to columns and shafts

![[3.8-16-column-and-shaft-links.png|560]]
*Fig. 16. The same equation governs the column and the shaft; in the column the moment depends on the deflection. Hibbeler Ch. 12 and 13.*

**Columns.** The same equation $EI\,v''=M$ gives Euler's buckling load. For a pin-ended column, with the load $P$ compressing the bar, the moment at a section is $M=-Pv$, so $EI\,v''+Pv=0$. A non-trivial solution $v=B\sin(\pi x/L)$ exists when $P=\pi^2EI/L^2$, the Euler load of [[Columns and Struts]]. In that problem the moment depends on the deflection, so superposition **fails**; a buckling load is not the sum of loads.

**Shafts.** A shaft between bearings is a beam. The lateral deflection and the slope at a bearing are read from the table of Section 5 (with superposition for gears in more than one plane); the **torsional** rigidity check ($\theta=TL/GJ$) is in [[Shaft Design]] and [[Torsion]]. Limits on twist and on bearing slope are data given in the problem.

**Springs.** Helical-spring deflection is a torsion problem (Worked Example 10); leaf springs are beams of uniform strength and their deflection follows from $EI\,v''=M$ ([[Mechanical Springs]]).

---

## 11. Self-checks

> [!question]- 1. The bending moment of a simple beam is greatest under an off-centre load. Is the deflection greatest at the same point?
> > [!success]- Answer
> > No. The deflection is greatest where the **slope is zero**, in the longer segment on the side away from the load, at $x=\sqrt{(L^2-c^2)/3}$ from the far support. In Worked Example 1 the maximum moment is under the load at 2 m, and the maximum deflection is at 2.73 m. The two are close but never equal unless the load is central.

> [!question]- 2. A rectangular beam is replaced by one of half the width and double the depth. What happens to the deflection and to the bending stress?
> > [!success]- Answer
> > $I=bh^3/12$ becomes $(b/2)(2h)^3/12=4I$, so the deflection falls to **one-quarter**. $S=bh^2/6$ becomes $(b/2)(2h)^2/6=2S$, so the stress falls to **one-half**. Depth acts in cube for stiffness and in square for strength, so a deep section gains more in deflection than in stress.

> [!question]- 3. Why can the deflections of two loads be added, while the maximum deflection of the sum need not be the sum of the maxima?
> > [!success]- Answer
> > $v(x)$ is linear in the load, so $v_{\text{total}}(x)=v_1(x)+v_2(x)$ at **every** $x$. The maxima add only if both occur at the same $x$ (a uniform load and a central load on a simple beam, both at midspan). For an off-centre load and a uniform load the maxima are at different points and the sum of the maxima **overestimates** the true maximum.

> [!question]- 4. In Macaulay's method, why must a uniform load that stops before the end of the beam be continued to the end and then cancelled?
> > [!success]- Answer
> > A bracket $\langle x-a\rangle^n$ switches **on** at $a$ and stays on to the end of the beam. A load that is on at $x=0$ and off at $x=c$ is the sum of a load that starts at 0 and a load of the opposite sign that starts at $c$. Worked Example 2 has the term $+6\langle x-4\rangle^2$ for this reason.

> [!question]- 5. A cantilever is propped at the free end. The deflection of the unpropped beam is $wL^4/8EI$. How does the prop force follow?
> > [!success]- Answer
> > The prop must cancel the deflection at $B$: $R_BL^3/3EI=wL^4/8EI$, so $R_B=3wL/8$. The prop carries 37.5 % of the load, not 50 %; the fixed end keeps 62.5 % and a moment $wL^2/8$.

> [!question]- 6. Why does Castigliano's theorem need a dummy load at the tip of a cantilever carrying only a uniform load, and why can the dummy load be set to zero?
> > [!success]- Answer
> > The theorem differentiates the energy with respect to a **load at the point**; with no load there the derivative has nothing to act on. The dummy load $Q$ is added so that the derivative exists, and since the real structure has no such load, $Q$ is set to zero **after** differentiating. $\partial M/\partial Q$ is the moment arm; $Q$ itself does not remain.

> [!question]- 7. A drop of 100 mm lands on a beam whose static deflection is 1 mm. How many times the static stress does it feel? What if it is dropped from zero height?
> > [!success]- Answer
> > $n=1+\sqrt{1+2(100)/1}=1+\sqrt{201}=15.2$. From zero height ($h=0$, the load released at the contact) $n=1+\sqrt{1}=2$, so the suddenly applied load gives **twice** the static values. The beam's own mass is neglected in both.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The recurring board problems on beam deflection fall into seven types. They mix SI (kN, m, mm, GPa) and English units (lb, kip, in., psi), and the rigidity $EI$ is usually given in **kN$\cdot$m$^2$** or in **N$\cdot$mm$^2$** ($1\ \text{kN}\cdot\text{m}^2=10^9\ \text{N}\cdot\text{mm}^2$). Convert first: **kN with m and kN$\cdot$m$^2$ (answer in m)**, or **N with mm and N$\cdot$mm$^2$ (answer in mm)**, never a mixture.

### Pattern 1. One beam, one standard load: maximum slope or deflection

**Spot it:** "$EI=\ldots$", "find the maximum deflection (slope)", a cantilever, simple or fixed-fixed beam with a point, uniform or triangular load.

**3-Minute Steps:**
1. Name the beam (cantilever, simple, fixed-fixed) and the load; find the row of Section 5.3.
2. Insert $P$ or $w$, $L$ and $EI$ in matching units.
3. Convert to mm. Slope stays in radians unless degrees are asked.
4. Example: simple beam, $L=8$ m, $P=24$ kN central, $EI=5000$ kN$\cdot$m$^2$: $\delta=PL^3/48EI=24(512)/48(5000)=0.0512$ m $=51.2$ mm. Cantilever, $L=6$ m, $w=3$ kN/m, $EI=9000$: $\delta=wL^4/8EI=54.0$ mm and $\theta=wL^3/6EI=0.0120$ rad.

**Traps and conventions:** a cantilever with the load at a distance $a$ from the wall has $\delta_{\text{tip}}=Pa^2(3L-a)/6EI$, not $Pa^3/3EI$ (which is the deflection **under** the load). For an off-centre load on a simple beam, the larger slope is at the support **nearer the load**, and the maximum deflection is **not** under the load.

**Sanity check:** a sensible beam deflects less than about $L/100$; a result of the order of $L$ is a unit slip.

### Pattern 2. Several loads on one beam: superpose

**Spot it:** "uniform load **and** a concentrated load", "including its own weight", a cantilever with a load at the tip plus a uniform load.

**3-Minute Steps:**
1. Split into single loads, each a table entry on the **same** supports.
2. Add the slopes and the deflections at the **same point** (maxima add only when they occur at one point).
3. Add the self-weight as a uniform $w=\gamma A$.
4. Example: cantilever, $L=5$ m, $w=2$ kN/m, $P=8$ kN at the tip, $EI=10\,000$: $\delta=wL^4/8EI+PL^3/3EI=15.6+33.3=48.96$ mm; $\theta=wL^3/6EI+PL^2/2EI=0.00417+0.01000=0.01417$ rad.

**Traps and conventions:** for an **overhang**, the tip deflection includes the **rotation** of the span over the support times the overhang length (Worked Example 4). Do not superpose across **different supports**.

**Sanity check:** the combined deflection exceeds each part and is less than the sum only if the maxima are at different points.

### Pattern 3. Ratio and scaling questions (no numbers)

**Spot it:** "compared with", "the ratio of the deflections", "if the depth is doubled", "fixed at both ends instead of simply supported".

**3-Minute Steps:**
1. Write $\delta\propto PL^3/EI$ (point load) or $wL^4/EI$ (uniform load), with the **coefficient** of the support case.
2. Replace $I$ by $bh^3/12$ or $\pi d^4/64$ and scale each change.
3. Standard ratios: simple beam, central load against the same load spread uniformly, $8/5$; cantilever, uniform load against tip load, $3/8$; fixed-fixed against simple, central load $1/4$, uniform load $1/5$; fixed-fixed central against uniform, $2$.
4. Example: depth doubled and load halved on a cantilever: $\delta\propto W/h^3$, so $\tfrac12/8=1/16$.

**Traps and conventions:** deflection scales with $h^{-3}$ but stress with $h^{-2}$; "same load" and "same load per unit length" are different comparisons.

**Sanity check:** a fixed end always **reduces** the deflection; a ratio above 1 for it is an inversion.

### Pattern 4. Size a member for a deflection limit

**Spot it:** "the deflection must not exceed ... mm (or $L/360$)", "what diameter (what dimensions, what $I$)".

**3-Minute Steps:**
1. Solve the table formula for $I$: $I=\dfrac{PL^3}{3E\,\delta_{\text{all}}}$ (cantilever tip load), $\dfrac{PL^3}{48E\,\delta_{\text{all}}}$ (simple, central).
2. Put $\delta_{\text{all}}=L/360$ if the limit is a fraction of the span.
3. Round bar: $d=(64I/\pi)^{1/4}$; rectangle $h=3b$: $I=2.25b^4$.
4. Example: cantilever, $L=2$ m, $P=5$ kN, $\delta_{\text{all}}=5$ mm, $E=200$ GPa: $I=5(8)/[3(200\times10^6)(0.005)]=1.333\times10^{-5}$ m$^4$ $=1333$ cm$^4$; round bar $d=128.4$ mm; rectangle with $h=3b$: $b=49.3$ mm, $h=148.0$ mm.

**Traps and conventions:** $E$ in kN/m$^2$ is $200\times10^6$ (GPa$\times10^6$). The stress check is a **second** step ([[Bending]]); deflection usually governs for long spans.

**Sanity check:** $d$ comes from a **fourth** root, so a 16 times smaller $I$ means a diameter half as large.

### Pattern 5. Restrained (fixed-fixed) and propped beams

**Spot it:** "both ends fixed", "restrained beam", "built-in", "propped cantilever", "fixed at one end and simply supported at the other".

**3-Minute Steps:**
1. Fixed-fixed, central load: $M_{\text{end}}=PL/8$, $\delta=PL^3/192EI$. Uniform load: $M_{\text{end}}=wL^2/12$, $\delta=wL^4/384EI$.
2. Propped cantilever, uniform load: $R_{\text{prop}}=3wL/8$, $M_{\text{wall}}=wL^2/8$, $\delta_{\max}\approx wL^4/185EI$.
3. Check units of $EI$ (kN$\cdot$m$^2$ with $L$ in m, or N$\cdot$mm$^2$ with $L$ in mm).
4. Example: fixed-fixed, $L=10$ m, $w=4$ kN/m, $EI=15\,000$: $\delta=4(10^4)/384(15\,000)=6.94$ mm. Central $P=30$ kN, $L=9$ m, $EI=8000$: $\delta=30(729)/192(8000)=14.24$ mm.

**Traps and conventions:** the **units of $EI$** are the common slip; with $E=200\,000$ N/mm$^2$ and $I$ in mm$^4$, $L$ goes in mm and $w$ in N/mm (the answer is then in mm; writing 0.0069 where 6.94 mm is meant is the same mistake in metres).

**Sanity check:** the fixed-fixed deflection is $1/4$ (central load) or $1/5$ (uniform load) of the simple beam's.

### Pattern 6. Triangular and partial loads

**Spot it:** "triangular (varying) load, zero at one end", "load over the middle third", two equal loads at the third points.

**3-Minute Steps:**
1. Simple beam, triangular load (peak $w_0$): $\delta_{\max}=0.00652\,w_0L^4/EI$ at $0.519L$; the midspan value $5w_0L^4/768EI$ is within 0.2 %.
2. Cantilever, triangular, peak at the wall: $\delta=w_0L^4/30EI$; peak at the tip: $11w_0L^4/120EI$.
3. Two loads $P$ at the third points of a simple beam: $\delta_{\text{mid}}=23PL^3/648EI$, $\theta_{\max}=PL^2/9EI$; in general for symmetric loads at $a$ from each support, $\delta_{\text{mid}}=Pa(3L^2-4a^2)/24EI$.
4. Example: simple beam $L=6$ m, peak 12 kN/m, $EI=9000$: $\delta_{\max}=0.00652(12)(1296)/9000=11.3$ mm.

**Traps and conventions:** read **where** the peak of the load is (wall or tip, left or right support) before choosing the entry; the **total** load is $w_0L/2$.

**Sanity check:** the triangular load has the same total as a uniform load of $w_0/2$; its deflection is slightly more than the uniform case, $0.00652$ against $5/384\times\tfrac12=0.00651$ of $w_0L^4/EI$.

### Pattern 7. Falling weight (impact) on a beam

**Spot it:** "falls from a height", "dropped on", "suddenly applied", "impact stress".

**3-Minute Steps:**
1. Static deflection $\Delta_{st}$ under $W$ at the point of impact (table).
2. $n=1+\sqrt{1+2h/\Delta_{st}}$; $\Delta_{\max}=n\Delta_{st}$, $\sigma_{\max}=n\sigma_{st}$.
3. Suddenly applied, $h=0$: $n=2$.
4. Example: $\Delta_{st}=0.5$ mm, $h=20$ mm: $n=1+\sqrt{1+80}=10.0$.

**Traps and conventions:** $h$ is the free fall **before** contact; the extra fall $\Delta$ is already in the formula. Use consistent units (mm throughout).

**Sanity check:** $n\ge2$ always; $n\approx\sqrt{2h/\Delta_{st}}$ for large drops.

---

## Appendix A. Formula sheet

**Symbols.** $v$ deflection (up positive); $\theta=dv/dx$ slope (rad); $M$ bending moment (sagging positive); $EI$ flexural rigidity; $\rho$ radius of curvature; $L$ span; $a$, $b$ distances to a load; $\delta$ magnitude of deflection; $U$ strain energy; $n$ impact factor; $R$ reaction.

**Elastic curve.**

$$\frac1\rho=\frac{M}{EI}\approx v''\qquad EI\,v''=M\qquad EI\,v'''=V\qquad EI\,v''''=-w$$

**Macaulay brackets.**

$$\langle x-a\rangle^n=\begin{cases}(x-a)^n&x\ge a\\0&x<a\end{cases}\qquad\int\langle x-a\rangle^n\,dx=\frac{\langle x-a\rangle^{n+1}}{n+1}$$

**Moment-area.**

$$\theta_{B/A}=\int_A^B\frac{M}{EI}\,dx\qquad t_{B/A}=\int_A^B\frac{M}{EI}\,\bar x_B\,dx$$

**Cantilever** (fixed at one end; slope, deflection at the free end):

$$\frac{PL^2}{2EI},\ \frac{PL^3}{3EI}\quad\text{(end load)}\qquad\frac{wL^3}{6EI},\ \frac{wL^4}{8EI}\quad\text{(uniform)}\qquad\frac{w_0L^3}{24EI},\ \frac{w_0L^4}{30EI}\quad\text{(triangular, peak at wall)}$$

$$\frac{Pa^2}{2EI},\ \frac{Pa^2(3L-a)}{6EI}\quad\text{(load at }a\text{)}\qquad\frac{M_0L}{EI},\ \frac{M_0L^2}{2EI}\quad\text{(end couple)}\qquad\frac{w_0L^3}{8EI},\ \frac{11w_0L^4}{120EI}\quad\text{(triangular, peak at tip)}$$

**Simply supported:**

$$\frac{PL^2}{16EI},\ \frac{PL^3}{48EI}\quad\text{(central)}\qquad\frac{wL^3}{24EI},\ \frac{5wL^4}{384EI}\quad\text{(uniform)}\qquad\theta_A=\frac{Pb(L^2-b^2)}{6LEI}\qquad\theta_B=\frac{Pa(L^2-a^2)}{6LEI}$$

$$\delta_{\text{load}}=\frac{Pa^2b^2}{3LEI}\qquad\delta_{\max}=\frac{Pc(L^2-c^2)^{3/2}}{9\sqrt3\,LEI}\quad(c\text{ the shorter distance})\qquad\theta_A=\frac{M_0L}{6EI},\ \theta_B=\frac{M_0L}{3EI}$$

$$\delta_{\max}=0.00652\frac{w_0L^4}{EI}\ \text{(triangular)}\qquad\delta_{\text{mid}}=\frac{23PL^3}{648EI}\ \text{(two loads at thirds)}\qquad\delta_{\text{tip}}=\frac{Pa^2(L+a)}{3EI}\ \text{(overhang)}$$

**Restrained:**

$$M_{\text{end}}=\frac{PL}{8},\ \delta=\frac{PL^3}{192EI}\ \text{(fixed-fixed, central)}\qquad M_{\text{end}}=\frac{wL^2}{12},\ \delta=\frac{wL^4}{384EI}\ \text{(fixed-fixed, uniform)}$$

$$M_A=\frac{Pab^2}{L^2},\ M_B=\frac{Pa^2b}{L^2}\ \text{(fixed-fixed, load at }a\text{)}\qquad R_B=\frac{3wL}{8},\ M_A=\frac{wL^2}{8}\ \text{(propped cantilever)}$$

**Three-moment equation** (constant $EI$, hogging negative):

$$M_AL_1+2M_B(L_1+L_2)+M_CL_2=-\frac{6A_1\bar a_1}{L_1}-\frac{6A_2\bar b_2}{L_2}\qquad\frac{6A\bar a}{L}=\frac{wL^3}{4}\ \text{(uniform)},\ \frac{3PL^2}{8}\ \text{(central load)}$$

**Energy.**

$$U=\int\frac{M^2}{2EI}\,dx\qquad\Delta_i=\frac{\partial U}{\partial P_i}=\int\frac{M}{EI}\frac{\partial M}{\partial P_i}\,dx\qquad\delta_{\text{spring}}=\frac{8PD^3N}{Gd^4}$$

**Impact.**

$$\Delta=\Delta_{st}\left[1+\sqrt{1+\frac{2h}{\Delta_{st}}}\right]\qquad n=\frac{\Delta}{\Delta_{st}}\qquad\sigma_{\max}=n\sigma_{st}$$

**Shear deflection** (rectangular cantilever, end load): $\delta_s=\dfrac{6PL}{5GA}$.

**Buckling link.** $EI\,v''+Pv=0\Rightarrow P_{cr}=\dfrac{\pi^2EI}{L^2}$.

---

## Appendix B. Board traps

1. **Maximum deflection is where $\theta=0$**, not where $M$ is greatest and not under an off-centre load.
2. **Units of $EI$.** kN$\cdot$m$^2$ with m, or N$\cdot$mm$^2$ with mm; $1\ \text{kN}\cdot\text{m}^2=10^9\ \text{N}\cdot\text{mm}^2$. An answer off by $10^3$ is a unit slip.
3. **Sign convention split.** $EI\,v''=M$ with $v$ up and sagging $M$ positive; texts with $y$ down write $EI\,y''=-M$. Magnitudes agree; compare signs only within one convention[^sign-conv].
4. **Cantilever load at $a$.** Deflection **under** the load is $Pa^3/3EI$; at the tip it is $Pa^2(3L-a)/6EI$ (the beam is straight beyond the load).
5. **Slope in radians**, not degrees; the small-angle approximation is built into every formula.
6. **Depth enters as $h^3$** in the deflection and $h^2$ in the stress: a deflection limit and a stress limit give different sections.
7. **Superposition needs the same supports and linear behaviour.** It fails for buckling and for large deflections.
8. **Overhang tip deflection** includes the rotation of the span over the support times the overhang length; the span itself lifts between the supports.
9. **$t_{B/A}$ is a deviation from a tangent**, not a deflection; $t_{B/A}\neq t_{A/B}$.
10. **Fixed ends take the larger moment near the load** (off-centre load); with a central load both ends are $PL/8$.
11. **Interior supports of a continuous beam carry more than the tributary load**: $R_B=5wL/4$ for two equal spans, not $wL$.
12. **Dummy load in Castigliano's theorem** is set to zero **after** differentiating.
13. **Impact factor** uses the **free-fall height** $h$ before contact; $h=0$ gives $n=2$, not $n=1$.
14. **The standard table assumes constant $EI$.** A stepped or tapered beam needs moment-area or Macaulay with the local $EI$.
15. **Shear deflection** is neglected for slender beams ($L/h\gtrsim10$); a short deep beam needs it (Section 9.4).

---

## Appendix C. Source index

**Khurmi and Gupta, *A Textbook of Machine Design*.** Chapters 4 and 5 contain no beam deflection, slope or elastic-curve treatment and no spring deflection; they were searched in full.

| Printed pages | Content | Used in |
|---|---|---|
| 113-114 | 4.23 Impact stress: energy balance for a falling weight on a bar, $\sigma_i=\tfrac{W}{A}\bigl(1+\sqrt{1+2hAE/Wl}\bigr)$ | 9.3 (the beam form follows from the same balance) |

**Hibbeler, *Mechanics of Materials*, Chapter 12 (Deflection of Beams and Shafts) and Chapter 14 (Energy Methods).** Elastic curve, double integration, discontinuity functions, moment-area and conjugate-beam methods, superposition, indeterminate beams, Castigliano's theorem and impact: used in Sections 1 to 9. Cited by chapter only; page and equation numbers were not checked against the book in preparation.

**Pytel and Singer, *Strength of Materials*, Chapters 6 and 7 (Beam Deflections, Restrained Beams).** Double integration, moment-area, superposition, the three-moment equation: used in Sections 2 to 8. Cited by chapter only; chapter numbers follow the standard edition and were not checked.

**Gere and Goodno, *Mechanics of Materials*, Chapter 9 (Deflections of Beams).** The tabulated deflection formulas and the sign convention $EI\,v''=M$: used in Sections 1 and 5. Cited by chapter only; page numbers were not checked.

**Not drawn from a source.** Every worked example (1 to 11) is a board-style problem built on the relations of its section; the numbers are the pack's own and were recomputed in Python, which also derived every entry of the standard table again by double integration.

---

[^sign-conv]: Hibbeler and Gere take $v$ positive upward and write $EI\,v''=M$ with $M$ positive when it sags the beam. Texts that take the deflection $y$ positive downward write $EI\,y''=-M$. The two forms describe the same curve; only the signs of $v$ and $\theta$ differ. This pack follows the first form throughout and states deflections in words (up or down) in the answers.

[^shear-defl]: The shear shape factor $\kappa=6/5$ and the ratio $\delta_s/\delta_b=0.3(E/G)(h/L)^2$ are standard results of shear strain energy (Timoshenko beam theory). They are outside the sources named in this pack and were not checked against them; they are given for the order of magnitude only.
