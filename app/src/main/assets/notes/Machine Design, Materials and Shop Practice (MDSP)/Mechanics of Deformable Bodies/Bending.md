---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Beams & bending"
subtopic:
  - Shear & moment diagrams
  - Flexural stress (Mc/I) & section modulus
concepts:
  - shear force and bending moment, sign convention
  - load-shear-moment relations and the area method
  - flexure formula and neutral axis
  - section modulus of rectangle, circle, hollow, I and T sections
  - parallel-axis theorem
  - economical sections and beams of uniform strength
  - composite beams, transformed section
  - unsymmetric bending
  - curved beams, Winkler-Bach formula
  - plastic moment and shape factor
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 5, Art. 5.4 and 5.5, pp. 128-142 (Examples 5.6, 5.8, 5.9, 5.10)"
  - "Hibbeler, Mechanics of Materials, Ch. 6 Bending (shear and moment diagrams, flexure formula, unsymmetric bending, composite beams, curved beams, inelastic bending)"
  - "Pytel and Singer, Strength of Materials, Ch. 4 Stresses in Beams"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - bending
  - shear-moment-diagram
  - flexure-formula
  - section-modulus
semester: 3rd Year - 1st Semester
needs:
  - "[[Internal Forces, Beams, and Cables]]"
  - "[[Centroids, Center of Gravity, and Moments of Inertia]]"
  - "[[Stress, Strain and Mechanical Properties]]"
---

# Bending

> [!abstract] Overview
> - **Section 1:** beams, supports and loads, the internal shear force $V$ and bending moment $M$, and the sign convention used in this pack.
> - **Section 2:** shear and moment diagrams by the equilibrium method and by the relations $dV/dx=-w$, $dM/dx=V$ (the area method), with the standard load shapes and three worked diagrams.
> - **Section 3:** the flexure formula $\sigma=My/I$ from the geometry of bending, the neutral axis, the section modulus $S=I/c$, and Khurmi's sizing problems.
> - **Section 4:** section properties of the rectangle, circle, hollow circle, I and T, the parallel-axis theorem, and a cast-iron T-beam with different allowable stresses in tension and compression.
> - **Section 5:** economical sections and beams of uniform strength.
> - **Section 6:** composite beams by the transformed-section method.
> - **Section 7:** unsymmetric bending.
> - **Section 8:** curved beams (Winkler-Bach), with Khurmi's punch-press frame.
> - **Section 9:** inelastic bending, plastic moment and shape factor.
> - **Worked examples:** fourteen, four of them Khurmi and Gupta's own (Examples 5.6, 5.8, 5.9, 5.10), every number recomputed in Python.

**Sources.** S. Khurmi and J. K. Gupta, *A Textbook of Machine Design*, Chapter 5, *Torsional and Bending Stresses in Machine Parts*, Articles 5.4 and 5.5, cited *(Khurmi p. n)* with the printed page. Hibbeler, *Mechanics of Materials*, Chapter 6, *Bending*, and Pytel and Singer, *Strength of Materials*, Chapter 4, supply the diagrams, unsymmetric bending, composite beams and inelastic bending that Khurmi omits; they are cited by chapter. The remaining worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 and 2 are statics and are the only part that needs a free-body diagram. Sections 3 and 4 give the one stress formula the board uses most, $\sigma=M/S$, and the properties that feed it. Sections 5 to 9 extend that formula to design choices and to the cases where its assumptions change. Transverse shear stress is **not** treated here: the shear force $V$ of Section 2 is only used to find $M$. The shear stress it causes is in [[Transverse Shear]], and the deflection that goes with the same $M$ is in [[Deflection of Beams]].

**Assumed background.** Support reactions and the method of sections ([[Internal Forces, Beams, and Cables]]); centroids and moments of inertia ([[Centroids, Center of Gravity, and Moments of Inertia]]); stress, strain and Hooke's law ([[Stress, Strain and Mechanical Properties]]). Bending combined with axial load, torsion or pressure is [[Combined Loadings and Thin-Walled Pressure Vessels]]; the principal stresses at a point of a bent beam are [[Stress and Strain Transformation]]. The same bending formulas size shafts in [[Shaft Design]]. The earlier packs in this course are [[Axial Loading]] and [[Torsion]]; the course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

---

## 1. Beams, supports and internal forces

A **beam** is a slender member loaded **transversely**, that is, perpendicular to its axis, so that it carries the load by bending. Shafts between bearings, axles, levers, rocker arms, machine frames and the arms of pulleys are beams in the machine-design sense.

![[3.4-01-beam-types-sign-convention.png|640]]
*Fig. 1. The three statically determinate beam types, and the sign convention for the internal shear force $V$ and bending moment $M$ on a beam element. Hibbeler Ch. 6; Pytel and Singer Ch. 4.*

> [!info] Beam types and loads
> A **simply supported** beam rests on a pin and a roller. A **cantilever** is fixed at one end and free at the other. An **overhanging** beam is simply supported with one or both ends extending past a support. Each is **statically determinate**: the reactions follow from $\Sigma F=0$ and $\Sigma M=0$. A beam with extra supports (fixed-fixed, propped cantilever, continuous) is **statically indeterminate** and needs the deflection equations of [[Deflection of Beams]].
>
> Loads are **concentrated** (kN, lb), **distributed** $w(x)$ (kN/m, lb/ft, lb/in.) or an applied **couple** (kN$\cdot$m, lb$\cdot$ft). A uniform load $w$ over a length $a$ is replaced, for reactions only, by $wa$ at the midpoint of that length; for a triangular load the resultant is the area, acting at one third of the base from the larger end.
>
> *(Hibbeler Ch. 6; Statics: [[Internal Forces, Beams, and Cables]])*

Cut the beam at a section. To keep the part on one side in equilibrium, the other part must exert a **shear force** $V$ (a force in the plane of the section, transverse to the axis) and a **bending moment** $M$ (a couple that turns the section). Their values at the section are

$$V=\Sigma F_y\ \text{(of the forces on the left, up positive)}\qquad M=\Sigma M_{\text{section}}\ \text{(of the forces on the left, clockwise positive)}$$

> [!tip] Quick fact
> - **Sign convention of this pack:** $V$ is positive when the left face of an element is pushed up and the right face down, a clockwise turning of the element. $M$ is positive when it bends the beam **concave upward** (sagging), putting the **top fibres in compression** and the bottom in tension. A negative $M$ (hogging) reverses this.
> - Taking the forces on the **left** gives the same $V$ and $M$ as taking the right, with the signs of the convention.
> - **The bending moment is greatest where $V$ passes through zero**, at a concentrated load, or at a support (a cantilever's wall).

---

## 2. Shear and moment diagrams

### 2.1 Relations between load, shear and moment

Take an element of length $dx$ loaded by a downward distributed load $w(x)$ (positive downward) and cut from a beam as in Fig. 2.

![[3.4-02-load-shear-moment-element.png|520]]
*Fig. 2. Element $dx$ with its internal forces; equilibrium gives $dV=-w\,dx$ and $dM=V\,dx$. Hibbeler Ch. 6.*

Summing vertical forces gives $V-w\,dx-(V+dV)=0$, so $dV=-w\,dx$. Taking moments about the right face, and dropping the second-order term $w\,dx^2/2$, gives $dM=V\,dx$. Hence

$$\frac{dV}{dx}=-w\qquad\frac{dM}{dx}=V\qquad\frac{d^2M}{dx^2}=-w$$

and, integrating between sections 1 and 2,

$$V_2-V_1=-\int_{x_1}^{x_2}w\,dx\ \ (\text{area under the load})\qquad M_2-M_1=\int_{x_1}^{x_2}V\,dx\ \ (\text{area under the shear diagram})$$

> [!info] Area method
> The **area method** builds the diagrams by reading these relations in words.
>
> 1. The **slope** of the shear diagram equals the load per unit length, with the sign changed; the **slope** of the moment diagram equals the shear.
> 2. The **change** in $V$ between two points is $-$(area under the load diagram); the change in $M$ is the area under the shear diagram, signs included.
> 3. A **concentrated force** makes $V$ jump by the force (a downward force drops $V$); a **concentrated couple** makes $M$ jump by the couple (a clockwise couple raises $M$). $M$ has a **kink** (a change of slope) at a concentrated force.
> 4. The **degree** rises by one at each integration: uniform load gives linear $V$ and parabolic $M$; linearly varying load gives parabolic $V$ and cubic $M$.
> 5. $M$ has a **maximum or minimum where $V=0$**, and an **inflection** (change of curvature) where $M$ itself is zero and changes sign.
>
> *(Hibbeler Ch. 6; Pytel and Singer Ch. 4)*

![[3.4-06-standard-load-shapes.png|640]]
*Fig. 3. Shapes of the shear and moment diagrams of a simply supported beam under one load type at a time (qualitative). Hibbeler Ch. 6.*

> [!tip] Quick fact
> Maximum moments the board expects from memory (all positive, $L$ = span):
>
> | Beam and load | $M_{\max}$ | Where |
> |---|---|---|
> | Simply supported, central point load $P$ | $PL/4$ | midspan |
> | Simply supported, uniform load $w$ | $wL^2/8$ | midspan |
> | Cantilever, end load $P$ | $PL$ | at the wall |
> | Cantilever, uniform load $w$ | $wL^2/2$ | at the wall |
> | Fixed-fixed, central load $P$ | $PL/8$ | at the walls and at midspan |
> | Fixed-fixed, uniform load $w$ | $wL^2/12$ | at the walls |
>
> Fixing both ends of a simply supported beam under a central load cuts the moment from $PL/4$ to $PL/8$, so the **same section carries twice the load**. The moment in the fixed-fixed case is zero a quarter of the span from each wall. The fixed-end results are derived in [[Deflection of Beams]].

### 2.2 Procedure and worked diagrams

**Procedure.** (1) Find the reactions. (2) Mark the sections at every concentrated load, couple, support and change of $w$. (3) Draw $V$ from left to right: jump at forces, slope $-w$ between. (4) Draw $M$ from the areas of $V$, starting from $M=0$ at a free or pinned end. (5) Locate where $V=0$ and compute $M$ there. (6) Check that $M$ closes to zero at the far end (a pin or free end), a test of the arithmetic.

> [!example] Worked Example 1. Simply supported beam with a point load and a part-span uniform load (board-style problem built on Section 2)
> A simply supported beam of 10 m span carries a 20 kN load 3 m from the left support A and a uniform load of 5 kN/m from $x=5$ m to the right support B at $x=10$ m. Draw the shear and moment diagrams and find the maximum bending moment.
>
> **Basis:** weight of the beam neglected; $x$ measured from A.
>
> **Step 1. Reactions.** The uniform load is $5\times5=25$ kN acting at $x=7.5$ m.
>
> $R_B=\dfrac{20(3)+25(7.5)}{10}=24.75\ \text{kN}$
>
> $R_A=20+25-24.75=20.25\ \text{kN}$
>
> **Step 2. Shear.**
>
> $0<x<3$: $V=20.25$ kN. At $x=3$ the 20 kN load drops it to $V=0.25$ kN, which holds to $x=5$. For $x>5$: $V=0.25-5(x-5)$, reaching $-24.75$ kN at B, equal to $-R_B$ as it must.
>
> $V=0$ at $x=5+0.25/5=5.05$ m.
>
> **Step 3. Moment (areas under $V$).**
>
> $M(3)=20.25(3)=60.75$ kN$\cdot$m
>
> $M(5)=60.75+0.25(2)=61.25$ kN$\cdot$m
>
> $M(5.05)=61.25+\tfrac12(0.25)(0.05)=61.256$ kN$\cdot$m
>
> $M(10)=61.256-\tfrac12(24.75)(4.95)=0$ (closes, check)
>
> ![[3.4-03-sfd-bmd-simple-beam.png|560]]
> *Fig. 4. Worked Example 1.*
>
> > [!success] Answer
> > $R_A=20.25$ kN, $R_B=24.75$ kN, $M_{\max}=61.26$ kN$\cdot$m at $x=5.05$ m, where $V=0$.

The moment is almost flat between $x=3$ and 5 m because the shear there is nearly zero. The maximum lies at the **zero of the shear**, which is a different point from the load.

> [!example] Worked Example 2. Cantilever with a part-span uniform load and a tip load (board-style problem built on Section 2)
> A cantilever 6 m long is fixed at $x=0$. It carries a uniform load of 8 kN/m over the first 4 m (from the wall) and a 12 kN load at the free end. Find the shear and moment at the wall and at $x=4$ m.
>
> **Basis:** weight neglected; the reaction at the wall is a force and a moment.
>
> **Step 1. Shear.** The load to the right of a section is carried by the wall.
>
> $V(0)=8(4)+12=44$ kN
>
> $V(4)=12$ kN, constant to the tip.
>
> **Step 2. Moment from the free end** (areas under $V$, $M=0$ at the tip).
>
> $M(4)=-12(2)=-24$ kN$\cdot$m
>
> $M(0)=-24-\tfrac12(12+44)(4)=-136$ kN$\cdot$m
>
> **Check by statics:** $-(32\times2+12\times6)=-136$ kN$\cdot$m.
>
> ![[3.4-04-sfd-bmd-cantilever.png|560]]
> *Fig. 5. Worked Example 2.*
>
> > [!success] Answer
> > At the wall $V=44$ kN and $M=-136$ kN$\cdot$m (hogging, top in tension); at $x=4$ m $V=12$ kN and $M=-24$ kN$\cdot$m.

> [!example] Worked Example 3. Overhanging beam, inflection point (board-style problem built on Section 2)
> Support A is at $x=0$ and B at $x=6$ m; the beam extends to $x=9$ m. A uniform load of 10 kN/m covers 0 to 6 m and a 15 kN load acts downward at the tip. Find the reactions, the maximum positive and negative moments and the point where $M=0$.
>
> **Step 1. Reactions.** Moments about A:
>
> $R_B(6)=60(3)+15(9)\Rightarrow R_B=52.5\ \text{kN}$
>
> $R_A=75-52.5=22.5\ \text{kN}$
>
> **Step 2. Shear.** $V(0)=22.5$; $V(6^-)=22.5-60=-37.5$; at B it jumps by $+52.5$ to $15$ kN, constant to the tip (it equals the tip load, so $V$ closes to zero there).
>
> **Step 3. Moment.** $V=0$ at $x=22.5/10=2.25$ m.
>
> $M(2.25)=22.5(2.25)-5(2.25)^2=25.31$ kN$\cdot$m
>
> $M(6)=22.5(6)-5(36)=-45.0$ kN$\cdot$m
>
> $M(9)=-45.0+15(3)=0$ (closes)
>
> Inflection: $22.5x-5x^2=0\Rightarrow x=4.5$ m.
>
> ![[3.4-05-sfd-bmd-overhang.png|560]]
> *Fig. 6. Worked Example 3.*
>
> > [!success] Answer
> > $R_A=22.5$ kN, $R_B=52.5$ kN; $M_{\max}^+=25.31$ kN$\cdot$m at $x=2.25$ m; $M_{\max}^-=-45$ kN$\cdot$m at B (the **larger magnitude governs** the stress); $M=0$ at $x=4.5$ m.

> [!warning] Trap
> The beam with the **overhang** has its largest $|M|$ at the support, not in the span. A simple-span check ($wL^2/8=45$ kN$\cdot$m here, a coincidence of these numbers) is not a substitute for drawing the diagram.

A couple behaves differently from a force. For a 6 m beam on pin supports with a 30 kN$\cdot$m **clockwise** couple at $x=2$ m, moments about A give $R_B=+5$ kN and $R_A=-5$ kN (downward). $V=-5$ kN is constant all along, $M=-5x$ falls to $-10$ kN$\cdot$m just left of the couple, jumps by $+30$ to $+20$, then falls linearly to $0$ at $x=6$: **the shear shows no sign of the couple, the moment jumps by its value.**

---

## 3. The flexure formula

### 3.1 Bending of a straight beam

Khurmi states the assumptions on which the elementary theory rests: the material is homogeneous and isotropic; it obeys Hooke's law; transverse sections that are plane before bending **remain plane** after it; each layer is free to expand or contract independently of the layers above and below; $E$ is the same in tension and compression; and the loads act in the plane of bending. *(Khurmi p. 128)* A further requirement, from the derivation, is that the beam is **straight and slender** and that the plane of loading contains a principal axis of the section (Section 7 removes this last condition).

![[3.4-07-bending-strain-stress.png|640]]
*Fig. 7. A bent element: the top fibres shorten, the bottom fibres lengthen, and the neutral surface keeps its length. Strain and stress vary linearly with the distance $y$ from the neutral axis. Hibbeler Ch. 6; Khurmi Fig. 5.4, p. 128.*

Let the neutral surface bend to a radius of curvature $\rho$. A fibre at distance $y$ from it (positive upward) has length $(\rho-y)\,d\theta$ against the unchanged $\rho\,d\theta$, so

$$\varepsilon=-\frac{y}{\rho}$$

and Hooke's law gives $\sigma=E\varepsilon=-Ey/\rho$. Two equilibrium conditions fix the rest. No axial force acts on the section, $\int\sigma\,dA=0$, which requires $\int y\,dA=0$: **the neutral axis passes through the centroid**. The moment of the stresses must equal $M$, $-\int y\sigma\,dA=M$, which gives $M=EI/\rho$. Eliminating $\rho$:

$$\boxed{\frac{M}{I}=\frac{\sigma}{y}=\frac{E}{\rho}}\qquad\sigma=-\frac{My}{I}\qquad\sigma_{\max}=\frac{Mc}{I}=\frac{M}{S}$$

with $I$ the second moment of area about the neutral axis, $c$ the distance from the neutral axis to the extreme fibre and $S=I/c$ the **section modulus**. *(Khurmi p. 128-129, writing $Z$ for $S$)*

> [!info] Section modulus
> The **section modulus** $S=I/c$ (written $Z$ by Khurmi) measures the bending strength of a section: the moment it carries at a given extreme-fibre stress is $M=\sigma S$. Units: mm$^3$ or in.$^3$.
>
> If the neutral axis is not a centre of symmetry (T, L and channel sections), there are two section moduli, $S_{\text{top}}=I/c_{\text{top}}$ and $S_{\text{bot}}=I/c_{\text{bot}}$. Khurmi directs the larger $c$ to be used in the bending equation, which gives the larger stress. *(Khurmi p. 129)*

> [!tip] Quick fact
> - **The stress is linear in $y$ and zero on the neutral axis**; the section is in tension on one side and compression on the other, and the maximum is at the extreme fibre.
> - **Units that work:** $M$ in N$\cdot$mm, $S$ in mm$^3$, $\sigma$ in MPa. In English units $M$ in lb$\cdot$in., $S$ in in.$^3$, $\sigma$ in psi. A moment in lb$\cdot$ft or kip$\cdot$ft must be **multiplied by 12** first.
> - **Bending strength is proportional to $S$, not to area.** For a rectangle $S=bh^2/6$: doubling the depth multiplies $S$ by **4**, doubling the width by 2.
> - The curvature, $1/\rho=M/EI$, is the starting point of the deflection equation in [[Deflection of Beams]]; $EI$ is the **flexural rigidity**.
> - Where the formula stops being exact: near concentrated loads and supports (Saint-Venant, see [[Axial Loading]]), at holes, notches and shoulders (stress concentration), and in deep beams or sharply curved beams (Section 8).

> [!question] Theory check
> The assumption that sections remain plane is exact for pure bending ($V=0$) and is retained as an excellent approximation when $V\neq0$ and the span is more than about ten times the depth; the warping caused by shear slightly alters the stress and is examined in [[Transverse Shear]].

### 3.2 Sizing a beam from the flexure formula

Design uses the formula backwards: $S_{\text{required}}=M_{\max}/\sigma_{\text{allow}}$, then a section is chosen with at least that $S$. The allowable stress is the yield or ultimate strength divided by the factor of safety stated in the problem. Self-weight adds a uniform load $w=\gamma A$ and is included when the problem says so.

> [!example] Worked Example 4. Pump-lever rocking shaft (Khurmi Example 5.6, p. 135)
> A pump lever rocking shaft exerts forces of 25 kN and 35 kN at 150 mm from the left bearing A and 200 mm from the right bearing B; the bearings are 950 mm apart. Find the diameter of the shaft, if the stress is not to exceed 100 MPa. *(Khurmi p. 135)*
>
> **Basis:** shaft treated as a simply supported beam; $\sigma_b=100$ N/mm$^2$.
>
> ![[3.4-08-khurmi-pump-shaft.png|560]]
> *Fig. 8. Worked Example 4: loads, reactions and bending moment. Khurmi Fig. 5.5, p. 135.*
>
> **Step 1. Reactions.**
>
> $R_B=\dfrac{35(750)+25(150)}{950}=31.58\ \text{kN}$
>
> $R_A=60-31.58=28.42\ \text{kN}$
>
> **Step 2. Moments.**
>
> $M_C=28.42\times10^3\times150=4.263\times10^6$ N$\cdot$mm
>
> $M_D=31.58\times10^3\times200=6.316\times10^6$ N$\cdot$mm
>
> Check by the area method: $M_D=M_C+(28.42-25)(600)=6.316\times10^6$ N$\cdot$mm. The larger value governs.
>
> **Step 3. Diameter.** For a solid circle $S=\pi d^3/32=0.0982d^3$.
>
> $\sigma=\dfrac{M}{S}\Rightarrow d^3=\dfrac{32M}{\pi\sigma}=\dfrac{32(6.316\times10^6)}{\pi(100)}=6.433\times10^5\ \text{mm}^3$
>
> $d=86.3\ \text{mm}$
>
> > [!success] Answer
> > $d=86.3$ mm; Khurmi rounds up to **90 mm**, the usual standard size.

> [!example] Worked Example 5. Timber beam with its own weight (board-style problem built on Section 3.2)
> A rectangular timber 150 mm wide and 300 mm deep spans 5 m between simple supports and carries a 12 kN load at midspan. Its unit weight is 7.5 kN/m$^3$. Find the maximum bending stress with the weight included and the percentage the weight adds.
>
> **Step 1. Weight per metre.**
>
> $w=\gamma A=7.5\times10^3\ \text{N/m}^3\times(0.15\times0.30)\ \text{m}^2=337.5\ \text{N/m}$
>
> **Step 2. Maximum moment (midspan).**
>
> $M=\dfrac{PL}{4}+\dfrac{wL^2}{8}=\dfrac{12\,000(5)}{4}+\dfrac{337.5(5)^2}{8}=15\,000+1054.7=16\,054.7\ \text{N}\cdot\text{m}$
>
> **Step 3. Stress.**
>
> $S=\dfrac{bh^2}{6}=\dfrac{150(300)^2}{6}=2.25\times10^6\ \text{mm}^3$
>
> $\sigma=\dfrac{M}{S}=\dfrac{16.0547\times10^6\ \text{N}\cdot\text{mm}}{2.25\times10^6\ \text{mm}^3}=7.14\ \text{MPa}$
>
> Without the weight, $\sigma=15\times10^6/2.25\times10^6=6.67$ MPa.
>
> > [!success] Answer
> > $\sigma_{\max}=7.14$ MPa; the self-weight adds 7.0 %.

> [!example] Worked Example 6. Cantilever of rectangular section, depth twice the width (Khurmi Example 5.8, p. 136)
> A cantilever of uniform rectangular section is fixed at one end and carries an electric motor weighing 400 N at 300 mm from the fixed end. The maximum bending stress is 40 MPa. Find the width and depth if the depth is twice the width. *(Khurmi p. 136)*
>
> **Step 1. Moment and section modulus.**
>
> $M=WL=400(300)=1.2\times10^5\ \text{N}\cdot\text{mm}$
>
> $S=\dfrac{bh^2}{6}=\dfrac{b(2b)^2}{6}=\dfrac{2b^3}{3}$
>
> **Step 2. Solve for $b$.**
>
> $40=\dfrac{M}{S}=\dfrac{3(1.2\times10^5)}{2b^3}\Rightarrow b^3=\dfrac{3(1.2\times10^5)}{2(40)}=4500\ \text{mm}^3$
>
> $b=16.51\ \text{mm},\qquad h=2b=33.02\ \text{mm}$
>
> > [!success] Answer
> > $b=16.5$ mm, $h=33$ mm.

> [!example] Worked Example 7. Pulley arm of elliptical section (Khurmi Example 5.9, pp. 136-137)
> A cast-iron pulley transmits 10 kW at 400 r.p.m. The pulley diameter is 1.2 m and it has four straight arms of elliptical section whose major axis is twice the minor axis. Determine the arm dimensions if the allowable bending stress is 15 MPa. *(Khurmi pp. 136-137)*
>
> **Basis:** the torque is shared equally by the four arms; each arm is a cantilever of length $R=600$ mm loaded at its end, as Khurmi takes it; the major axis lies in the plane of bending.
>
> **Step 1. Torque and arm load.**
>
> $T=\dfrac{P}{\omega}=\dfrac{10\,000}{2\pi(400)/60}=238.7\ \text{N}\cdot\text{m}$ [^khurmi-59]
>
> $W=\dfrac{T}{4R}=\dfrac{238\,732\ \text{N}\cdot\text{mm}}{4(600)}=99.47\ \text{N}$
>
> $M=WR=99.47(600)=59\,683\ \text{N}\cdot\text{mm}$
>
> **Step 2. Section modulus.** With semi-axes $a$ (in the plane of bending) and $b$, $I=\pi a^3b/4$ and $S=\pi a^2b/4$. With $a=2b$: $S=\pi(2b)^2b/4=\pi b^3$.
>
> **Step 3. Solve.**
>
> $15=\dfrac{59\,683}{\pi b^3}\Rightarrow b^3=\dfrac{59\,683}{15\pi}=1266.4\ \text{mm}^3\Rightarrow b=10.82\ \text{mm}$
>
> > [!success] Answer
> > Minor axis $2b=21.6$ mm and major axis $2a=4b=43.3$ mm (Khurmi: 21.6 mm and 43.2 mm).

---

## 4. Section properties

![[3.4-09-section-modulus-shapes.png|640]]
*Fig. 9. Common sections with their neutral axes (dash-dot) and the second moment of area and section modulus about them. Khurmi Table 5.1, pp. 130-134; Hibbeler Appendix.*

| Section | $I$ about the neutral axis | $S=I/c$ | Area |
|---|---|---|---|
| Rectangle $b\times h$ | $bh^3/12$ | $bh^2/6$ | $bh$ |
| Square $a$ (axis through the centre, sides horizontal) | $a^4/12$ | $a^3/6$ | $a^2$ |
| Square on its diagonal (axis through a corner) | $a^4/12$ | $a^3/(6\sqrt2)=0.1179a^3$ | $a^2$ |
| Solid circle $d$ | $\pi d^4/64$ | $\pi d^3/32=0.0982d^3$ | $\pi d^2/4$ |
| Hollow circle $D$, $d$ | $\pi(D^4-d^4)/64$ | $\pi(D^4-d^4)/(32D)$ | $\pi(D^2-d^2)/4$ |
| Triangle, base $b$, height $h$ | $bh^3/36$ | $bh^2/24$ (base fibre), $bh^2/12$ (apex) | $bh/2$ |
| Ellipse, semi-axes $a$ (depth) and $b$ | $\pi a^3b/4$ | $\pi a^2b/4$ | $\pi ab$ |
| I-section, depth $H$, flange width $b$, web thickness $t$, clear web depth $h$ | $[bH^3-(b-t)h^3]/12$ | $I/(H/2)$ | $bH-(b-t)h$ |

*(Khurmi Table 5.1, pp. 130-134, which also lists the radii of gyration, $k=\sqrt{I/A}$; the entries above were checked against the standard expressions and Hibbeler's inside-cover table.)* [^khurmi-table]

> [!info] Parallel-axis theorem
> The second moment of area of a composite or off-centre area about an axis parallel to its own centroidal axis is
>
> $$I=\bar I+Ad^2$$
>
> where $\bar I$ is the centroidal value, $A$ the area and $d$ the distance between the axes. For a built-up section (T, L, channel, box) first locate the **centroid**, $\bar y=\Sigma A_iy_i/\Sigma A_i$, then sum $\bar I_i+A_id_i^2$ for each part about that axis.
>
> *(Hibbeler Ch. 6, Appendix A; [[Centroids, Center of Gravity, and Moments of Inertia]])*

> [!tip] Quick fact
> - **A hollow circle** is stronger per kilogram: a tube of $D=100$ mm, $d=80$ mm has $S=57\,962$ mm$^3$, 59 % of the solid 100 mm bar's $98\,175$ mm$^3$, with only 36 % of its area.
> - **Rotating a square by 45 degrees** (a diagonal vertical) lowers $S$ by the factor $1/\sqrt2$, so the same moment gives a stress larger by $\sqrt2=1.414$.
> - **A square beats a circle of equal area** by 18 %: with $a=0.886d$, $S_{\text{sq}}=0.1160d^3$ against $0.0982d^3$.
> - A thin-walled section has $c$ fixed by its depth, so the area **far from** the axis is what counts; the web of an I-beam adds little to $S$.

### 4.1 T-section with unequal tension and compression limits

Brittle materials such as cast iron are much weaker in tension than in compression. For a section whose neutral axis is not at mid-depth the stress that governs depends on **which side the tension falls**, and so on the sign of the moment.

> [!example] Worked Example 8. Cast-iron T-beam, sagging and hogging (board-style problem built on Section 4.1)
> A cast-iron T-section has a flange 120 mm wide by 20 mm thick on top of a stem 20 mm wide by 140 mm deep (overall depth 160 mm). The allowable stresses are 40 MPa in tension and 120 MPa in compression. Find the largest bending moment the section can carry when the moment is (a) positive (sagging) and (b) negative (hogging).
>
> **Step 1. Centroid** (measured from the bottom of the stem).
>
> $A_1=120(20)=2400\ \text{mm}^2$ at $y_1=150$ mm; $A_2=20(140)=2800\ \text{mm}^2$ at $y_2=70$ mm.
>
> $\bar y=\dfrac{2400(150)+2800(70)}{5200}=106.92\ \text{mm}$
>
> $c_{\text{top}}=160-106.92=53.08\ \text{mm}$
>
> **Step 2. Second moment of area** (parallel-axis theorem).
>
> $I=\dfrac{120(20)^3}{12}+2400(43.08)^2+\dfrac{20(140)^3}{12}+2800(36.92)^2=12.924\times10^6\ \text{mm}^4$
>
> ![[3.4-10-t-section-stress.png|620]]
> *Fig. 10. Worked Example 8: the centroid and the stress distributions at the two limiting moments.*
>
> **Step 3. (a) Sagging.** Top in compression, bottom (stem tip) in tension at $c=106.92$ mm.
>
> Tension limit: $M=\dfrac{\sigma_tI}{\bar y}=\dfrac{40(12.924\times10^6)}{106.92}=4.835\ \text{kN}\cdot\text{m}$
>
> Compression limit: $M=\dfrac{120(12.924\times10^6)}{53.08}=29.22\ \text{kN}\cdot\text{m}$
>
> The smaller governs: $M^+=4.83$ kN$\cdot$m, and the top stress is then $4.835\times10^6(53.08)/12.924\times10^6=19.9$ MPa in compression.
>
> **Step 4. (b) Hogging.** Top in tension at $c=53.08$ mm, bottom in compression at $106.92$ mm.
>
> Tension limit: $M=\dfrac{40(12.924\times10^6)}{53.08}=9.740\ \text{kN}\cdot\text{m}$
>
> Compression limit: $M=\dfrac{120(12.924\times10^6)}{106.92}=14.50\ \text{kN}\cdot\text{m}$
>
> $M^-=9.74$ kN$\cdot$m.
>
> > [!success] Answer
> > $I=12.92\times10^6$ mm$^4$. Sagging: $M_{\max}=4.83$ kN$\cdot$m (tension in the stem tip governs). Hogging: $M_{\max}=9.74$ kN$\cdot$m (tension in the flange governs). The same T carries **twice** the moment when its flange is on the tension side, so a cast-iron T-beam is placed so that its flange, the side far from the stem tip, takes the tension.

---

## 5. Economical sections and beams of uniform strength

### 5.1 Economical sections

The stress in a beam is $M/S$, so for a given moment the lightest beam is the one that supplies the required $S$ with the least area. The stresses in a section are largest at the extreme fibres and vanish at the neutral axis, so material placed **far from the neutral axis** works hardest. A solid circle wastes material at the centre; a rectangle improves on it; an I-section puts most of its area in two flanges.

> [!info] Shape efficiency
> The dimensionless ratio $S/A^{3/2}$ compares sections of different size on an equal footing (it is independent of scale). Larger is better.
>
> | Section | $S/A^{3/2}$ |
> |---|---|
> | Solid circle | 0.141 |
> | Rectangle, $h=2b$ | 0.236 |
> | Square | 0.167 |
> | Typical I-section of Worked Example 9 | 0.91 |
>
> *(computed from the section formulas of Section 4; the I-section is the one in Worked Example 9)*

![[3.4-11-economical-sections.png|640]]
*Fig. 11. Three sections of equal moment capacity in Worked Example 9, and the area each needs.*

> [!example] Worked Example 9. Comparing a rectangle, a round bar and an I-section (board-style problem built on Section 5.1)
> A simply supported steel beam of 14 ft span carries a 9 kip load at midspan. The yield strength is 50 ksi and the factor of safety on yield is 2.5. Find the required section modulus and compare the area of (a) a rectangle with $h=2b$, (b) a solid round bar, (c) a built-up I-section with flanges 4.5 in. by 0.5 in. and a web 7.5 in. by 0.25 in.
>
> **Basis:** weight of the beam neglected; the compression flange is braced against buckling.
>
> **Step 1. Moment and required $S$.**
>
> $M=\dfrac{PL}{4}=\dfrac{9(14)}{4}=31.5\ \text{kip}\cdot\text{ft}=31.5\times12=378\ \text{kip}\cdot\text{in.}$
>
> $\sigma_{\text{allow}}=\dfrac{50}{2.5}=20\ \text{ksi}$
>
> $S_{\text{req}}=\dfrac{M}{\sigma_{\text{allow}}}=\dfrac{378}{20}=18.9\ \text{in.}^3$
>
> **Step 2. Rectangle** ($S=bh^2/6=2b^3/3$).
>
> $b=\left(\dfrac{3S}{2}\right)^{1/3}=\left(\dfrac{3(18.9)}{2}\right)^{1/3}=3.05\ \text{in.},\quad h=6.10\ \text{in.},\quad A=18.6\ \text{in.}^2$
>
> **Step 3. Round bar.**
>
> $d=\left(\dfrac{32S}{\pi}\right)^{1/3}=\left(\dfrac{32(18.9)}{\pi}\right)^{1/3}=5.77\ \text{in.},\quad A=26.2\ \text{in.}^2$
>
> **Step 4. I-section** (depth $H=0.5+7.5+0.5=8.5$ in.).
>
> $I=\dfrac{4.5(8.5)^3-(4.5-0.25)(7.5)^3}{12}=80.88\ \text{in.}^4$
>
> $S=\dfrac{I}{H/2}=\dfrac{80.88}{4.25}=19.03\ \text{in.}^3\ge18.9$
>
> $A=2(4.5)(0.5)+7.5(0.25)=6.375\ \text{in.}^2$
>
> > [!success] Answer
> > $S_{\text{req}}=18.9$ in.$^3$. Areas: rectangle 18.6 in.$^2$, round bar 26.2 in.$^2$, I-section 6.4 in.$^2$. The I-section weighs **34 %** of the rectangle and 24 % of the round bar for the same moment.

> [!warning] Trap
> The I-section's economy is limited by buckling of the thin web and flanges and by the **shear stress in the web**, which is checked in [[Transverse Shear]]. A "minimum weight" answer is the lightest section that also satisfies shear, bearing and deflection ([[Deflection of Beams]]).

### 5.2 Beams of uniform strength

In a beam of constant section the stress $M/S$ reaches the allowable value only where $M$ is largest, and the rest of the beam is under-used. A **beam of uniform strength** has a section that varies so that $\sigma=M(x)/S(x)$ equals the allowable stress **at every section**. Leaf springs, crane jibs and the arms of rocker levers are shaped this way.

For a cantilever of rectangular section with a load $P$ at the free end and $x$ measured from the free end, $M=Px$ and $S=bh^2/6$, so $\sigma_{\text{allow}}=6Px/(bh^2)$. **Constant width**: $h=\sqrt{6Px/(b\sigma_{\text{allow}})}$, a parabola. **Constant depth**: $b=6Px/(h^2\sigma_{\text{allow}})$, linear in $x$ (a triangular plan, the idealized leaf spring).

![[3.4-12-uniform-strength-cantilever.png|600]]
*Fig. 12. Cantilever of uniform strength with constant width: the depth varies as $\sqrt x$. Worked Example 10.*

| Beam and load | Constant width $b$ | Constant depth $h$ |
|---|---|---|
| Cantilever, end load $P$ | $h\propto\sqrt x$ | $b\propto x$ |
| Cantilever, uniform load $w$ | $h\propto x$ | $b\propto x^2$ |
| Simply supported, central load $P$ (each half, $x$ from the support) | $h\propto\sqrt x$ | $b\propto x$ |

> [!example] Worked Example 10. Cantilever of uniform strength, constant width (board-style problem built on Section 5.2)
> A cantilever 750 mm long, 50 mm wide throughout, carries a 4 kN load at the free end. The allowable stress is 120 MPa. Design the depth $h(x)$ and compare the volume with that of a prismatic beam of the greatest depth.
>
> **Step 1. Depth law.** With $x$ from the free end,
>
> $h(x)=\sqrt{\dfrac{6Px}{b\sigma_{\text{allow}}}}=\sqrt{\dfrac{6(4000)x}{50(120)}}=\sqrt{4x}\ \text{mm}\ (x\ \text{in mm})$
>
> **Step 2. Depth at the wall** ($x=750$ mm).
>
> $h_0=\sqrt{4(750)}=54.77\ \text{mm}$
>
> **Step 3. Volume.** The area of a parabola $h\propto\sqrt x$ is $\tfrac23h_0L$, so the volume is two thirds of the prismatic beam of depth $h_0$:
>
> $V_{\text{prism}}=50(54.77)(750)=2.054\times10^6\ \text{mm}^3$
>
> $V=\tfrac23V_{\text{prism}}=1.369\times10^6\ \text{mm}^3$
>
> At $x=375$ mm, $h=38.73$ mm, and the stress there is $6(4000)(375)/(50\times38.73^2)=120$ MPa, the same as at the wall.
>
> > [!success] Answer
> > $h(x)=\sqrt{4x}$ mm, $h_0=54.8$ mm at the wall; the beam needs **one third less material** than a prismatic beam of depth $h_0$.

> [!note]
> The depth law gives $h\to0$ at the free end, which cannot carry the shear force. A minimum depth is fixed by the shear stress $\tau=1.5V/(bh)$ (rectangular section, [[Transverse Shear]]); here $h\ge1.5(4000)/(50\times\tau_{\text{allow}})$. The deflection of such a beam is larger than that of the prismatic one, per [[Deflection of Beams]].

---

## 6. Composite beams

A **composite beam** is built of two or more materials bonded so that they bend together, for example a steel plate bolted under a timber, or a steel-reinforced concrete slab. The plane-sections assumption still holds, so the **strain** varies linearly across the whole depth, but the stress does not: $\sigma=E\varepsilon$ takes a different $E$ in each material, and the stress has a **jump at the interface**.

> [!info] Transformed-section method
> Choose a **base material** with modulus $E_1$. The other material, of modulus $E_2$, is replaced by an imaginary strip of the base material whose **width is multiplied by the modular ratio**
>
> $$n=\frac{E_2}{E_1}$$
>
> with its **depth unchanged** (strains depend on distance from the neutral axis, so only the width scales). The result is a homogeneous beam. The **neutral axis passes through the centroid of the transformed section**, and $I_{\text{tr}}$ is computed about it. The stresses are then
>
> $$\sigma_1=-\frac{My}{I_{\text{tr}}}\ \ \text{(base material)}\qquad\sigma_2=-n\frac{My}{I_{\text{tr}}}\ \ \text{(transformed material)}$$
>
> *(Hibbeler Ch. 6; Pytel and Singer Ch. 4)*

![[3.4-13-composite-transformed-section.png|660]]
*Fig. 13. Worked Example 11: the actual section, the timber-equivalent section and the stress in the real beam. Hibbeler Ch. 6.*

> [!example] Worked Example 11. Timber beam reinforced with a steel plate (board-style problem built on Section 6)
> A timber beam 100 mm wide and 200 mm deep has a steel plate 80 mm wide and 10 mm thick bonded to its underside. $E_{\text{timber}}=10$ GPa and $E_{\text{steel}}=200$ GPa. For a positive moment of 12 kN$\cdot$m find the maximum stress in each material, and the largest moment if the allowable stresses are 10 MPa (timber) and 140 MPa (steel).
>
> **Basis:** perfect bond; timber chosen as the base material; $y$ measured from the underside of the plate.
>
> **Step 1. Transform.**
>
> $n=\dfrac{200}{10}=20$, so the steel strip becomes $20\times80=1600$ mm wide by 10 mm deep.
>
> **Step 2. Centroid.**
>
> $A_s=1600(10)=16\,000\ \text{mm}^2$ at $y=5$ mm; $A_w=100(200)=20\,000\ \text{mm}^2$ at $y=110$ mm.
>
> $\bar y=\dfrac{16\,000(5)+20\,000(110)}{36\,000}=63.33\ \text{mm}$
>
> **Step 3. Transformed second moment of area.**
>
> $I_{\text{tr}}=\dfrac{1600(10)^3}{12}+16\,000(58.33)^2+\dfrac{100(200)^3}{12}+20\,000(46.67)^2=164.8\times10^6\ \text{mm}^4$
>
> **Step 4. Stresses at $M=12\times10^6$ N$\cdot$mm.**
>
> Timber top ($y=146.67$ mm above the axis): $\sigma=\dfrac{12\times10^6(146.67)}{164.8\times10^6}=10.68\ \text{MPa}$ (compression)
>
> Timber at the interface ($53.33$ mm below the axis): $\sigma=3.88$ MPa (tension)
>
> Steel, bottom of the plate ($63.33$ mm below the axis): $\sigma=n\dfrac{My}{I_{\text{tr}}}=20\dfrac{12\times10^6(63.33)}{164.8\times10^6}=92.2\ \text{MPa}$ (tension)
>
> **Step 5. Allowable moment.**
>
> Timber: $M=\dfrac{10(164.8\times10^6)}{146.67}=11.24\ \text{kN}\cdot\text{m}$
>
> Steel: $M=\dfrac{140(164.8\times10^6)}{20(63.33)}=18.21\ \text{kN}\cdot\text{m}$
>
> > [!success] Answer
> > $\bar y=63.33$ mm, $I_{\text{tr}}=164.8\times10^6$ mm$^4$; $\sigma_{\text{timber,max}}=10.68$ MPa, $\sigma_{\text{steel,max}}=92.2$ MPa. The timber governs: $M_{\text{allow}}=11.24$ kN$\cdot$m. The unreinforced timber alone would see $12\times10^6(100)/(100\times200^3/12)=18.0$ MPa.

> [!note]
> **Reinforced concrete** uses the same transformation, with two changes. The concrete is assumed **cracked in tension**, so only the compression zone counts, and the steel area $A_s$ is replaced by $nA_s$ concentrated at the bar centroid. The neutral-axis depth $kd$ then follows from the first moment about the axis: $b(kd)^2/2=nA_s(d-kd)$. This pack gives only the principle; the design of concrete sections belongs to a structures course.

---

## 7. Unsymmetric bending

The flexure formula $\sigma=-My/I$ assumes that the moment vector lies along a **principal axis** of the section, and that the load plane contains the other principal axis. When the moment is applied about an axis that is not principal (a rectangular section loaded off its axis of symmetry, or an L-section loaded in any plane), the neutral axis is **no longer perpendicular to the plane of loading** and the beam deflects sideways as well as downward.

Resolve the moment into components about the principal axes $z$ (horizontal) and $y$ (vertical), with $\theta$ the angle of the moment vector from the $z$ axis:

$$M_z=M\cos\theta,\quad M_y=M\sin\theta$$

$$\sigma=-\frac{M_zy}{I_z}+\frac{M_yz}{I_y}\qquad\tan\alpha=\frac{I_z}{I_y}\tan\theta$$

where $\alpha$ is the angle of the neutral axis from the $z$ axis. The neutral axis still passes through the centroid, and the maximum stress is at the corner or fibre farthest from it. *(Hibbeler Ch. 6)*

![[3.4-14-unsymmetric-bending.png|620]]
*Fig. 14. A $100\times200$ mm section loaded 15 degrees off the strong axis: the neutral axis turns to 47 degrees (Worked Example 12). Hibbeler Ch. 6.*

> [!tip] Quick fact
> The formula applies only with **principal** axes. For a section with no axis of symmetry (an unequal-leg angle) the principal axes must first be found by Mohr's circle for second moments of area, or the product of inertia must be included. The neutral axis is turned **farther from the strong axis than the load is** ($\alpha>\theta$ whenever $I_z>I_y$): the larger the ratio $I_z/I_y$, the more a small tilt of the load matters.

> [!example] Worked Example 12. Rectangular beam loaded 15 degrees from its strong axis (board-style problem built on Section 7)
> A $100\times200$ mm rectangular section (100 mm wide, 200 mm deep) carries a moment of 15 kN$\cdot$m whose vector is 15 degrees from the horizontal $z$ axis. Find the position of the neutral axis and the maximum bending stress.
>
> **Step 1. Second moments of area.**
>
> $I_z=\dfrac{100(200)^3}{12}=66.67\times10^6\ \text{mm}^4$
>
> $I_y=\dfrac{200(100)^3}{12}=16.67\times10^6\ \text{mm}^4$
>
> **Step 2. Components.**
>
> $M_z=15\cos15^\circ=14.489\ \text{kN}\cdot\text{m}$
>
> $M_y=15\sin15^\circ=3.882\ \text{kN}\cdot\text{m}$
>
> **Step 3. Neutral axis.**
>
> $\tan\alpha=\dfrac{66.67}{16.67}\tan15^\circ=1.0718\Rightarrow\alpha=46.98^\circ$
>
> **Step 4. Maximum stress** at the corner $y=100$ mm, $z=50$ mm.
>
> $\sigma=\dfrac{14.489\times10^6(100)}{66.67\times10^6}+\dfrac{3.882\times10^6(50)}{16.67\times10^6}=21.73+11.65=33.38\ \text{MPa}$
>
> > [!success] Answer
> > Neutral axis 46.98 degrees from the horizontal; $\sigma_{\max}=33.4$ MPa (tension at one corner, compression at the opposite). Had the load acted in the plane of symmetry, the stress would be $M c/I=22.5$ MPa: a 15 degree misalignment raises it by **48 %**.

---

## 8. Curved beams

When a beam is **initially curved** (crane hooks, chain links, the frames of punch presses, presses and planers, clamps) the fibres on the inside of the curve are shorter than those on the outside. Under a bending moment the same plane-sections assumption holds, but the strain is proportional to the **change of angle over the fibre's own length**, and the stress distribution is **hyperbolic**, not linear. The neutral axis shifts from the centroidal axis toward the **centre of curvature**. *(Khurmi p. 137)*

![[3.4-15-curved-beam-stress.png|660]]
*Fig. 15. Curved-beam radii (left) and the stress distribution of a rectangular section with $R/h=2$, compared with the straight-beam line (right). Khurmi Fig. 5.8, p. 137; Hibbeler Ch. 6.*

> [!info] Winkler-Bach formula
> For a section of area $A$ whose centroidal axis has radius $R$ and whose neutral axis has radius $R_n$,
>
> $$e=R-R_n\qquad\sigma_b=\frac{M}{Ae}\cdot\frac{y}{R_n-y}$$
>
> where $y$ is measured from the neutral axis, **positive toward the centre of curvature**, so that $R_n-y$ is the radius $r$ of the fibre. The stress at the inside fibre ($y_i=R_n-R_i$) and outside fibre ($y_o=R_o-R_n$) is
>
> $$\sigma_{bi}=\frac{M\,y_i}{A\,e\,R_i}\qquad\sigma_{bo}=\frac{M\,y_o}{A\,e\,R_o}$$
>
> $M$ is the moment about the **centroidal axis**. The fibre at the inside is in tension and that at the outside in compression when the moment tends to straighten the beam, and the reverse when it tends to increase the curvature.[^khurmi-tension] An axial load adds the direct stress algebraically: $\sigma=\sigma_d\pm\sigma_b$.
>
> *(Khurmi pp. 137-138; Hibbeler Ch. 6)*

The radius of the neutral axis is $R_n=A/\int dA/r$. Closed forms for common sections follow from the integral. *(Khurmi Table 5.2, pp. 138-139)*

| Section | $R_n$ | $R$ |
|---|---|---|
| Rectangle, depth $h$ | $h/\ln(R_o/R_i)$ | $R_i+h/2$ |
| Circle, diameter $d$ | $\left(\sqrt{R_o}+\sqrt{R_i}\right)^2/4$ | $R_i+d/2$ |
| Trapezoid, width $b_i$ at the inside, $b_o$ at the outside | $\dfrac{(b_i+b_o)h/2}{\frac{b_iR_o-b_oR_i}{h}\ln\frac{R_o}{R_i}-(b_i-b_o)}$ | $R_i+\dfrac{h(b_i+2b_o)}{3(b_i+b_o)}$ |

> [!tip] Quick fact
> - **The maximum stress in a symmetrical curved section is always at the inside fibre.** In an unsymmetrical section it can occur at either fibre, so both are computed. *(Khurmi p. 138)*
> - $e=R-R_n$ is a small difference of two large numbers; **keep four significant figures** in $R_n$ or the stress is badly in error.
> - The straight-beam formula is nearly right when $R/h$ is large. For a rectangular section the Winkler-Bach inside-fibre stress exceeds $Mc/I$ by 52 % at $R/h=1$, 20 % at $R/h=2$, 12 % at 3, 7 % at 5 and 3 % at 10; the outside-fibre stress is smaller than $Mc/I$ by 27 %, 15 %, 10 %, 6 % and 3 %.

![[3.4-17-punch-press-section.png|520]]
*Fig. 16. Section X-X of Worked Example 13 (Khurmi Fig. 5.9, p. 140): a trapezoid with its wide side on the inside of the curve.*

> [!example] Worked Example 13. Punch-press frame (Khurmi Example 5.10, pp. 140-142)
> The frame of a punch press has a trapezoidal section X-X, 18 mm wide on the inside, 6 mm wide on the outside and 40 mm deep, with inside radius $R_i=25$ mm. The load $W=5000$ N acts at a distance $x=100+R$ from the centroidal axis of the section, the 100 mm being read from Khurmi's figure. Find the stresses at the inner and outer surfaces. *(Khurmi pp. 140-142)*
>
> **Basis:** the section carries a direct tensile load $W$ and a bending moment $M=Wx$ about the centroidal axis; $R_o=25+40=65$ mm.
>
> **Step 1. Section properties.**
>
> $A=\dfrac{18+6}{2}(40)=480\ \text{mm}^2$
>
> $R=R_i+\dfrac{h(b_i+2b_o)}{3(b_i+b_o)}=25+\dfrac{40(18+12)}{3(24)}=41.67\ \text{mm}$
>
> $R_n=\dfrac{(b_i+b_o)h/2}{\frac{b_iR_o-b_oR_i}{h}\ln\frac{R_o}{R_i}-(b_i-b_o)}=\dfrac{480}{\frac{18(65)-6(25)}{40}\ln\frac{65}{25}-12}=38.82\ \text{mm}$
>
> $e=R-R_n=41.67-38.82=2.849\ \text{mm}$
>
> **Step 2. Moment and direct stress.**
>
> $x=100+R=141.67\ \text{mm}$
>
> $M=Wx=5000(141.67)=708\,333\ \text{N}\cdot\text{mm}$
>
> $\sigma_d=\dfrac{W}{A}=\dfrac{5000}{480}=10.42\ \text{MPa}$ (tension)
>
> **Step 3. Bending stresses.**
>
> $y_i=R_n-R_i=13.82\ \text{mm}$, $y_o=R_o-R_n=26.18\ \text{mm}$
>
> $\sigma_{bi}=\dfrac{My_i}{AeR_i}=\dfrac{708\,333(13.82)}{480(2.849)(25)}=286.3\ \text{MPa}$ (tension)
>
> $\sigma_{bo}=\dfrac{My_o}{AeR_o}=\dfrac{708\,333(26.18)}{480(2.849)(65)}=208.6\ \text{MPa}$ (compression)
>
> **Step 4. Resultant.**
>
> inside: $10.42+286.3=296.7$ MPa (tension)
>
> outside: $10.42-208.6=-198.2$ MPa (compression)
>
> **Check against the straight-beam formula.** For the trapezoid $I=\dfrac{h^3(b_i^2+4b_ib_o+b_o^2)}{36(b_i+b_o)}=58\,667$ mm$^4$, giving $Mc/I=201$ MPa inside and $282$ MPa outside. The curved-beam formula **raises** the inside stress by 42 % and lowers the outside stress by 26 %, because the neutral axis has moved inward.
>
> > [!success] Answer
> > Inner surface 296.7 MPa tension; outer surface 198.2 MPa compression (Khurmi: 297.82 and 198.78 MPa).[^khurmi-510]

---

## 9. Inelastic bending and the plastic moment

The flexure formula holds while the extreme fibre stress is below the yield strength. For a **ductile** material idealized as **elastic-perfectly plastic** (stress $\sigma_Y$ beyond yield, no strain hardening), the beam can carry more moment after the extreme fibres yield, because the interior fibres can still take more stress. *(Hibbeler Ch. 6)*

![[3.4-18-inelastic-stress-distribution.png|640]]
*Fig. 17. Stress across a rectangular section at four stages: elastic; first yield ($M_Y$); yield spreading inward; fully plastic ($M_p$). Hibbeler Ch. 6.*

> [!info] Yield moment, plastic moment and shape factor
> The **yield moment** is the moment at first yield, $M_Y=\sigma_YS$. When the whole section yields, tension half at $+\sigma_Y$ and compression half at $-\sigma_Y$, the **plastic moment** is
>
> $$M_p=\sigma_YZ\qquad Z=\text{plastic modulus}=\tfrac12A\,(\bar y_t+\bar y_c)$$
>
> where $\bar y_t$ and $\bar y_c$ are the centroidal distances of the two halves (equal-area division). The **shape factor** is
>
> $$f=\frac{M_p}{M_Y}=\frac{Z}{S}$$
>
> Rectangle: $Z=bh^2/4$, $f=1.5$. Solid circle: $Z=d^3/6$, $f=16/(3\pi)=1.70$. Thin round tube: $f=4/\pi=1.27$. Rolled I-sections: about 1.1 to 1.2. A section with $M=M_p$ is a **plastic hinge**: it rotates at constant moment.
>
> For a rectangle with an elastic core of half-depth $y_Y$ in a section of half-depth $c$: $M=M_Y\left[\tfrac32-\tfrac12(y_Y/c)^2\right]$.
>
> *(Hibbeler Ch. 6)*

> [!example] Worked Example 14. Yield and plastic moment of a rectangular section (board-style problem built on Section 9)
> A $100\times200$ mm section has $\sigma_Y=250$ MPa. Find $M_Y$, $M_p$, the shape factor and the moment when the elastic core is half the depth.
>
> **Step 1. Yield moment.**
>
> $S=\dfrac{100(200)^2}{6}=6.667\times10^5\ \text{mm}^3$
>
> $M_Y=250(6.667\times10^5)=166.7\ \text{kN}\cdot\text{m}$
>
> **Step 2. Plastic moment.**
>
> $Z=\dfrac{100(200)^2}{4}=1.0\times10^6\ \text{mm}^3$
>
> $M_p=250(1.0\times10^6)=250\ \text{kN}\cdot\text{m}$
>
> $f=\dfrac{250}{166.7}=1.5$
>
> **Step 3. Half-depth core** ($y_Y/c=0.5$).
>
> $M=166.7\left[1.5-0.5(0.5)^2\right]=229.2\ \text{kN}\cdot\text{m}$
>
> > [!success] Answer
> > $M_Y=166.7$ kN$\cdot$m, $M_p=250$ kN$\cdot$m, $f=1.5$; with the core at half depth the beam carries $229.2$ kN$\cdot$m, $1.375M_Y$.

> [!note]
> Designs governed by the **allowable-stress** method (as in the problems of this pack) stop at $M_Y/n$. The reserve strength between $M_Y$ and $M_p$ is used in limit design. After a moment above $M_Y$ is removed, the elastic unloading ($\sigma=My/I$) superposed on the plastic distribution leaves **residual stresses**, tensile where the fibres yielded in compression, as in the axial case of [[Axial Loading]].

---

## 10. Self-checks

> [!question]- 1. A simply supported beam carries two equal loads $P$ placed symmetrically. Where is the shear zero, and what is the moment between the loads?
> > [!success]- Answer
> > Between the loads, $V=0$ (the left reaction $P$ is cancelled by the first load), so the moment is **constant** at $Pa$ ($a$ the distance from a support to its nearest load). This region of **pure bending** is why such a loading is used in beam tests: the flexure formula is exact there.

> [!question]- 2. Why must the neutral axis pass through the centroid of the section?
> > [!success]- Answer
> > Pure bending produces no net axial force, so $\int\sigma\,dA=0$. With $\sigma\propto y$ measured from the neutral axis, this gives $\int y\,dA=0$, which is the definition of the centroid. The statement fails for a composite beam, where the axis passes through the centroid of the **transformed** section, and for a curved beam, where $R_n<R$.

> [!question]- 3. A square beam is turned so that a diagonal is vertical. Does it carry more or less moment? A designer says the corner is "farther from the axis, so it must be stronger".
> > [!success]- Answer
> > Less. $S$ falls from $a^3/6$ to $a^3/(6\sqrt2)$, so the allowable moment drops by $1/\sqrt2$ (the stress rises by 41 %). The extreme fibre is farther away ($c$ grows by $\sqrt2$), but $I$ is unchanged, so $S=I/c$ **falls**. Strength follows $S$, which depends on both $I$ and $c$.

> [!question]- 4. In a beam of uniform strength the depth goes to zero at the free end. What stops the design from being used?
> > [!success]- Answer
> > The shear force at the free end is not zero and needs area to carry it. A minimum depth set by the shear stress is applied ([[Transverse Shear]]); the thin tip is also very flexible, so deflection is checked ([[Deflection of Beams]]).

> [!question]- 5. In a steel-timber beam the stress jumps at the interface although the strain does not. Explain, and say which material is stressed more.
> > [!success]- Answer
> > The strain is continuous because the sections stay plane and the materials are bonded; $\sigma=E\varepsilon$, so the stress is larger in the stiffer material by exactly $n=E_s/E_t$. In Worked Example 11 the steel at the interface sees 77.7 MPa while the timber beside it sees 3.9 MPa.

> [!question]- 6. Why is the stress at the inside of a crane hook larger than the straight-beam formula predicts?
> > [!success]- Answer
> > The inside fibres are shorter, so the same angle of rotation of the section produces a larger strain in them; equilibrium shifts the neutral axis toward the centre of curvature, and the inside fibre is farther in relative terms from it. The Winkler-Bach stress exceeds $Mc/I$ there and the outside stress is smaller.

> [!question]- 7. A rectangular beam yields at the extreme fibres at 100 kN$\cdot$m. Roughly what is the collapse (plastic-hinge) moment? Would the answer be the same for a circular beam?
> > [!success]- Answer
> > Rectangle: $M_p=1.5M_Y=150$ kN$\cdot$m. Circle: $f=1.70$, so about $170$ kN$\cdot$m. An I-section would give only 110 to 120 kN$\cdot$m because most of its area is already near the extreme fibre.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The recurring board problems on beams fall into six types. They mix SI (kN, m, mm, MPa) and English units (lb, kip, ft, in., psi, ksi), and some use kg and cm (kg$\cdot$cm over cm$^3$ gives kg/cm$^2$). Always convert the moment to the unit pair of the stress first: **N$\cdot$mm with mm$^3$**, or **lb$\cdot$in. with in.$^3$**.

### Pattern 1. Maximum bending moment of a simple, cantilever or overhanging beam

**Spot it:** "find the maximum moment", "draw the diagram", "where is the moment zero", with point loads, a uniform load or a couple.

**3-Minute Steps:**
1. Reactions from $\Sigma M=0$ about one support, then $\Sigma F_y=0$. A cantilever needs none: take the free end.
2. Write $V$ section by section; find where $V=0$ ($x=R_A/w$ for a uniform load starting at the left support).
3. $M=\int V\,dx$ (area), starting from $M=0$ at a pin or free end. Check that it closes to zero at the far end.
4. For a standard case use the table of Section 2.1 ($PL/4$, $wL^2/8$, $PL$, $wL^2/2$).
5. Add the weight of the beam, $wL^2/8$ at midspan of a simple beam, when the problem gives a unit weight.

**Traps and conventions:** an **overhang** moves the maximum to a support. A couple changes $M$ but not $V$. A triangular load has the resultant at one third of the base.

**Sanity check:** the maximum moment cannot exceed (total load)$\times$(span)/4 for a simple beam.

### Pattern 2. Bending stress at a given load

**Spot it:** "find the maximum bending (flexural) stress", given a beam with dimensions and loads, often with the unit weight of the beam.

**3-Minute Steps:**
1. $M_{\max}$ from Pattern 1, **including self-weight** if stated: $w=\gamma A$.
2. $S=bh^2/6$ (rectangle, $h$ in the plane of bending), $\pi d^3/32$ (circle), $\pi(D^4-d^4)/32D$ (tube).
3. $\sigma=M/S$ with matched units ($M$ in lb$\cdot$ft$\times12$; kN$\cdot$m$\times10^6$ to N$\cdot$mm).
4. For an I or T section, compute $I$ about the **centroid** and use the **farther** fibre.

**Traps and conventions:** the **orientation** of a rectangular beam is stated by "bends about the axis parallel to the 25 mm face": then $h=50$, $b=25$ for $S=bh^2/6$. Use the dimensions as stated. Kilogram-force answers come out in kg/cm$^2$.

**Sanity check:** for steel beams of ordinary proportions the stress is of the order 100 MPa (15 ksi); 10$^3$ MPa means a unit slip.

### Pattern 3. Size a section or find the allowable load

**Spot it:** "determine the diameter, depth or width", "what load can the beam carry", given an allowable stress or yield with a factor of safety.

**3-Minute Steps:**
1. $\sigma_{\text{allow}}=S_y/n$ (or $S_u/n$): use the strength the problem names (**yield** or **ultimate**).
2. $S_{\text{req}}=M_{\max}/\sigma_{\text{allow}}$.
3. Solve the shape for its dimension: round $d=(32S/\pi)^{1/3}$; rectangle with $h=kb$: $b=(6S/k^2)^{1/3}$ (for $k=2$, $b=(3S/2)^{1/3}$); square $a=(6S)^{1/3}$.
4. **Round up** to a standard size. For the allowable load, reverse: $M_{\text{allow}}=\sigma S$ then convert to $P$ with the moment formula.
5. Include the beam's own weight if the load is large compared with it; a bank problem that says "also weighs X lb/ft" does.

**Traps and conventions:** factor of safety on yield versus ultimate. "Design factor 4 on ultimate" with $S_u=65$ ksi gives 16.25 ksi, not 65/2. Do not size a shaft by this alone when torsion also acts ([[Combined Loadings and Thin-Walled Pressure Vessels]]).

**Sanity check:** a rectangular beam with $h=2b$ in the same load as a round bar of the same area is much stronger in bending (Worked Example 9).

### Pattern 4. Comparison and ratio questions

**Spot it:** "how does the stress change if...", "the strength of the double-depth beam", "same cross-section turned", "fixed ends".

**3-Minute Steps:**
1. Write the answer as a ratio: $\sigma\propto M/S$ and $S\propto bh^2$ (rectangle) or $d^3$ (circle).
2. Substitute the change. Depth $\times2$: $S\times4$, stress $\div4$, allowable moment $\times4$. Width $\times2$: $S\times2$. Diameter $\times2$: $S\times8$.
3. Square turned on its diagonal: stress $\times\sqrt2$. Square and circle of equal area: the square is 18 % stronger.
4. Fixed ends instead of simple supports, central load: the allowable load **doubles** ($PL/8$ against $PL/4$).

**Traps and conventions:** the **strength** of a beam is its moment capacity, not its deflection; the load capacity goes with $S$, the deflection with $I$. "Elastic strength" is the moment at first yield, $M_Y=\sigma_YS$.

**Sanity check:** a capacity that grows only in proportion to the depth is an area effect; bending strength grows as the square of the depth.

### Pattern 5. Unsymmetric sections, composite beams and unequal limits

**Spot it:** "T-section", "cast iron, tension 30 MPa, compression 90 MPa", "wood beam reinforced with a steel plate", "modular ratio".

**3-Minute Steps:**
1. Locate the centroid, $\bar y=\Sigma Ay/\Sigma A$, then $I=\Sigma(\bar I+Ad^2)$.
2. Find the two distances $c_t$ and $c_c$ to the tension and compression fibres for the **given sign** of $M$.
3. $M_{\text{allow}}=\min(\sigma_tI/c_t,\ \sigma_cI/c_c)$. Repeat for the opposite sign if asked.
4. Composite: $n=E_2/E_1$, widen the second material by $n$ (depth unchanged), centroid and $I_{\text{tr}}$ of the transformed section, then multiply the stress in the second material by $n$.

**Traps and conventions:** the **tension side flips with the sign of $M$**. The widening applies to the width only. Stress in the transformed material is $n$ times the stress read from the transformed section.

**Sanity check:** in a composite beam the stiffer material carries the larger stress; the neutral axis moves toward the stiffer material.

### Pattern 6. Beams of uniform strength, curved beams, plastic moment

**Spot it:** "uniform strength", "crane hook", "frame of a press", "ring", "fully plastic".

**3-Minute Steps:**
1. Uniform strength: set $\sigma_{\text{allow}}=M(x)/S(x)$ and solve for the free dimension. Cantilever, end load, constant width: $h=\sqrt{6Px/(b\sigma)}$.
2. Curved: find $A$, $R$ and $R_n$ (Table of Section 8), $e=R-R_n$, take $M$ about the **centroidal** axis, then $\sigma=My_i/(AeR_i)$ at the inside and $My_o/(AeR_o)$ at the outside; add $W/A$ for a direct load.
3. Plastic: $M_p=\sigma_YZ$ with $Z=bh^2/4$ (rectangle), $d^3/6$ (circle); shape factor 1.5 and 1.70.

**Traps and conventions:** a curved-beam moment is about the centroid, not the neutral axis. The maximum is **inside** for symmetric sections. $e$ is a difference of nearly equal numbers; carry extra digits.

**Sanity check:** the curved-beam inside stress should exceed the straight-beam $Mc/I$ and the outside stress fall below it.

> [!note]
> No drill file exists for this topic (not a drill subject). The six patterns above are the content to mirror into the `solvingGuide` of a Drill topic for Mechanics of Deformable Bodies when one is created.

---

## Appendix A. Formula sheet

**Symbols.** $M$ bending moment; $V$ shear force; $w$ load per unit length; $I$ second moment of area about the neutral axis; $S$ section modulus; $c$ distance to the extreme fibre; $\rho$ radius of curvature; $\sigma$ bending stress; $n$ modular ratio; $Z$ plastic modulus; $R$, $R_n$, $R_i$, $R_o$ curved-beam radii.

**Diagrams.**

$$\frac{dV}{dx}=-w\qquad\frac{dM}{dx}=V\qquad\Delta V=-\int w\,dx\qquad\Delta M=\int V\,dx$$

**Flexure.**

$$\frac{M}{I}=\frac{\sigma}{y}=\frac{E}{\rho}\qquad\sigma=\frac{My}{I}\qquad\sigma_{\max}=\frac{Mc}{I}=\frac{M}{S}\qquad S=\frac{I}{c}$$

**Sections.**

$$S_{\text{rect}}=\frac{bh^2}{6}\quad S_{\text{circ}}=\frac{\pi d^3}{32}\quad S_{\text{tube}}=\frac{\pi(D^4-d^4)}{32D}\quad S_{\text{tri}}=\frac{bh^2}{24}\quad S_{\text{ellipse}}=\frac{\pi a^2b}{4}$$

$$I=\bar I+Ad^2\qquad\bar y=\frac{\Sigma A_iy_i}{\Sigma A_i}\qquad k=\sqrt{I/A}$$

**Maximum moments.** $PL/4$, $wL^2/8$ (simple); $PL$, $wL^2/2$ (cantilever); $PL/8$, $wL^2/12$ (fixed ends).

**Uniform strength (cantilever, end load).** $h=\sqrt{6Px/(b\sigma)}$ (constant $b$); $b=6Px/(h^2\sigma)$ (constant $h$).

**Composite.** $n=E_2/E_1$; $\sigma_1=-My/I_{\text{tr}}$; $\sigma_2=-nMy/I_{\text{tr}}$.

**Unsymmetric.** $\sigma=-M_zy/I_z+M_yz/I_y$; $\tan\alpha=(I_z/I_y)\tan\theta$.

**Curved.** $e=R-R_n$; $\sigma=\dfrac{M\,y}{A\,e\,(R_n-y)}$; $\sigma_{bi}=\dfrac{My_i}{AeR_i}$; $\sigma_{bo}=\dfrac{My_o}{AeR_o}$; rectangle $R_n=h/\ln(R_o/R_i)$; circle $R_n=(\sqrt{R_o}+\sqrt{R_i})^2/4$.

**Plastic.** $M_Y=\sigma_YS$; $M_p=\sigma_YZ$; $f=Z/S$; rectangle $f=1.5$; circle $f=1.70$.

---

## Appendix B. Board traps

1. **The maximum moment is where $V=0$.** In Worked Example 1 the point load is at 3 m and the maximum is at 5.05 m.
2. **Overhangs** move the largest $|M|$ to the support; draw the diagram.
3. **$\sigma=M/S$ with unlike units.** A moment in lb$\cdot$ft needs $\times12$; kN$\cdot$m needs $\times10^6$.
4. **Rectangle orientation.** $S=bh^2/6$ with $h$ the dimension **in the plane of bending**. A "25 mm x 50 mm beam bending about an axis parallel to the 25 mm face" has $h=50$.
5. **Strength goes with $S$, not area.** Double the depth: four times the moment capacity.
6. **Yield versus ultimate basis.** Read which strength the factor of safety multiplies.
7. **Self-weight** is a uniform load $\gamma A$; add it when the problem gives a unit weight.
8. **Neutral axis at the centroid**, not at mid-depth, for T and L sections; the outer fibre with the **larger** $c$ governs unless the material has unequal tension and compression limits.
9. **Tension side flips with the sign of $M$**; check both signs for a cast-iron T.
10. **Composite beams:** widen the second material, not deepen; stress in that material is $n$ times the value read.
11. **Curved beams:** inside fibre governs for symmetric sections; $M$ is about the centroid; the neutral axis shifts toward the centre of curvature. Khurmi's remark that the inside fibre is tensile holds for a moment that straightens the beam.
12. **Unsymmetric bending:** $\tan\alpha\neq\tan\theta$ unless $I_z=I_y$.
13. **Square versus diamond:** the diamond is weaker by $1/\sqrt2$.
14. **The flexure formula is not valid** in the plastic range: past $M_Y$ use $M_p=\sigma_YZ$.
15. **Transverse shear and deflection are separate checks** ([[Transverse Shear]], [[Deflection of Beams]]); an economical section can pass bending and fail either.

---

## Appendix C. Source index

**Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 5 (printed pages; PDF page = printed page + 13)**

| Printed pages | Content | Used in |
|---|---|---|
| 128-129 | 5.4 Bending stress in straight beams; assumptions; $M/I=\sigma/y=E/R$; section modulus; neutral axis | 3.1 |
| 130-134 | Table 5.1 properties of common cross-sections | 4 (checked against standard expressions) |
| 135 | Example 5.6 pump-lever shaft | Worked Example 4 |
| 135-136 | Example 5.7 axle with flywheel ($d=108.3$ mm from $M=WL/4$, $S=\pi d^3/32$) | not worked; same method as Example 4 |
| 136 | Example 5.8 cantilever, $h=2b$ | Worked Example 6 |
| 136-137 | Example 5.9 pulley arm, ellipse | Worked Example 7 |
| 137-139 | 5.5 Bending stress in curved beams; Table 5.2 | 8 |
| 140-142 | Example 5.10 punch-press frame | Worked Example 13 |
| 143-153 | Further examples of 5.5 (hooks, shafts under combined loads, principal stresses) | not used here (see [[Combined Loadings and Thin-Walled Pressure Vessels]], [[Stress and Strain Transformation]]) |

**Hibbeler, *Mechanics of Materials*, Chapter 6, Bending.** Shear and moment diagrams, area method, flexure formula, composite beams, unsymmetric bending, curved beams, inelastic bending and plastic moment: used in Sections 1, 2, 3, 6, 7, 8 and 9. Cited by chapter only; page and equation numbers were not checked against the book in preparation.

**Pytel and Singer, *Strength of Materials*, Chapter 4, Stresses in Beams.** Flexure formula, economic sections, beams of uniform strength, composite beams: used in Sections 3, 5 and 6. Cited by chapter only; page numbers were not checked.

**Not drawn from a source.** Worked Examples 1, 2, 3, 5, 8, 9, 10, 11, 12 and 14 are board-style problems built on the relations of the section they sit in; their numbers are the pack's own and were recomputed in Python.

---

[^khurmi-59]: Khurmi writes $P=2\pi NT/60=42T$ (rounding $2\pi\cdot400/60=41.89$ to 42), so his $T=238$ N$\cdot$m and $M=59\,520$ N$\cdot$mm. The unrounded values are $T=238.7$ N$\cdot$m and $M=59\,683$ N$\cdot$mm; the arm size differs by less than 0.1 mm. *(Khurmi p. 136)*

[^khurmi-table]: Table 5.1 of the book was not legible in the text copy used to prepare this pack; the entries are the standard expressions for the section, checked against the worked examples that use them (for example $S=\pi d^3/32=0.0982d^3$ in Examples 5.6 and 5.7). *(Khurmi pp. 130-134)*

[^khurmi-tension]: Khurmi states that the bending stress at the inside fibre is tensile and at the outside fibre compressive, which is the case for the loading of his frame (a moment that tends to open or straighten the section). The sign reverses if the moment increases the curvature. *(Khurmi p. 138)*

[^khurmi-510]: Khurmi rounds $e$ to 2.84 mm (unrounded 2.849 mm) and $y_i$ to 13.83 mm, and so prints 287.4 and 209.2 MPa for the bending stresses and 297.82 and $-198.78$ MPa for the resultants. With unrounded values the pack gets 286.3, 208.6, 296.7 and $-198.2$ MPa, a difference of 0.4 % at the inside. The result is sensitive to $e$ because $e$ is the difference of two nearly equal radii. *(Khurmi pp. 140-142)*
