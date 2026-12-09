---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Simple stress & strain"
subtopic:
  - Axial stress & deformation
concepts:
  - Saint-Venant's principle
  - axial deformation PL/AE with varying load and section
  - superposition
  - compound (parallel) bars and modular ratio
  - statically indeterminate axial members, force method and displacement method
  - rigid bar supported by rods
  - gap and lack-of-fit problems
  - thermal expansion and thermal stress, restrained and composite bars
  - shrink fit of a tyre
  - stress concentration factor Kt
  - elastic-perfectly plastic axial members and residual stress
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 4 Simple Stresses in Machine Parts, pp. 92-111 (Examples 4.5, 4.11 to 4.15)"
  - "Hibbeler, Mechanics of Materials, Ch. 4 Axial Load (theory of Saint-Venant, superposition, indeterminate members, thermal stress, stress concentration, inelastic deformation, residual stress)"
  - "Pytel and Singer, Strength of Materials, Ch. 2 Simple Strains"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - axial-loading
  - thermal-stress
  - statically-indeterminate
semester: 3rd Year - 1st Semester
needs:
  - "[[Stress, Strain and Mechanical Properties]]"
---

# Axial Loading

> [!abstract] Overview
> - **Section 1:** how an axial load spreads through a member, Saint-Venant's principle, and the sign conventions used for axial force, stress and elongation.
> - **Section 2:** elastic axial deformation $\delta=\int N\,dx/AE$ for a member of constant section, a stepped member, a member with a varying load (own weight) and a member with a varying section (tapered rod, cone), with the strength-versus-stiffness design check.
> - **Section 3:** superposition, and the compound (parallel) bar that shares a load by stiffness.
> - **Section 4:** statically indeterminate axial members by the force (flexibility) method and the displacement (stiffness) method, rigid bars on rods, and gaps.
> - **Section 5:** thermal expansion, thermal stress in restrained, partly restrained and composite bars, and the shrink-fitted tyre.
> - **Section 6:** stress concentration factor $K_t$.
> - **Section 7:** elastic-perfectly plastic axial members, limit load, permanent set and residual stress.
> - **Worked examples:** seventeen, six of them Khurmi and Gupta's own (Examples 4.5, 4.11, 4.12, 4.13, 4.14, 4.15 of the text), every number recomputed in Python.

**Sources.** S. Khurmi and J. K. Gupta, *A Textbook of Machine Design*, Chapter 4, *Simple Stresses in Machine Parts*, cited *(Khurmi p. n)* with the printed page. Hibbeler, *Mechanics of Materials*, Chapter 4, *Axial Load*, and Pytel and Singer, *Strength of Materials*, Chapter 2, *Simple Strains*, supply the theory Khurmi omits (Saint-Venant, indeterminate members by compatibility, stress concentration, plastic action) and are cited by chapter. The other worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 and 2 are the single-member relations and are needed by every later section. Sections 3 to 5 are the three ways a member's deformation is **prevented**, by a neighbouring member, by a support or by a gap, and each is solved by the same three statements: **equilibrium**, **compatibility of deformation** and **force-deformation relation**. Sections 6 and 7 are shorter and describe where the linear theory stops working. Every problem in this pack is a version of $\delta=PL/AE$.

**Assumed background.** Axial force from a free-body diagram ([[Statics of Rigid Bodies Overview|Statics of Rigid Bodies]]), normal stress, normal strain and Hooke's law $\sigma=E\varepsilon$, which are defined in [[Stress, Strain and Mechanical Properties]], together with the elastic constants $E$, $G$, $\nu$ and the stress-strain diagram. This pack does not define them again. Torsion of shafts, which repeats the same compatibility argument for twist, is [[Torsion]]; thin-walled pressure vessels, whose hoop stress also governs a shrink fit, are in [[Combined Loadings and Thin-Walled Pressure Vessels]]; buckling of slender compression members is [[Columns and Struts]]. The course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

---

## 1. Axial members, stress and sign convention

An **axial member** carries a load whose line of action coincides with the centroidal axis of the member, so that every cross-section is acted on by a single internal force $N$ normal to the section. Bars, rods, wires, hangers, piston rods, bolts and the members of a pin-jointed truss are axial members.

> [!info] Axial force and average normal stress
> The **axial force** $N$ at a section is the resultant of the internal normal stresses. It is found by cutting the member at the section and applying equilibrium to either part. Tension is positive and compression is negative.
>
> The **average normal stress** is
>
> $$\sigma=\frac{N}{A}$$
>
> Units: $N$ in newtons and $A$ in mm$^2$ give $\sigma$ in MPa (N/mm$^2$); $N$ in lb and $A$ in in.$^2$ give psi.
>
> *(Khurmi p. 88; Hibbeler Ch. 4)*

The formula $\sigma=N/A$ gives the stress exactly only where the stress is uniform over the section. The next subsection says where that holds.

### 1.1 Saint-Venant's principle

The load on a real member is applied through a pin, a weld, a bolt or a plate, not as a uniform pressure over the end face. Near the load the stress is far from uniform, and the formula $\sigma=P/A$ does not describe it.

> [!info] Saint-Venant's principle
> The stress and strain produced at points of a body **sufficiently far from the region where a load is applied** are the same for any two **statically equivalent** load systems. Replacing a distributed load by its resultant force changes the stress only **locally**, within a distance of about the **largest cross-section dimension** of the point of application.
>
> *(Hibbeler Ch. 4; Pytel and Singer Ch. 2)*

![[3.2-01-saint-venant.png|560]]
*Fig. 1. Stress across the section of a bar loaded at one point at its centre. The peak at the load flattens within about one width of the end; sections 4 and 5 carry a uniform stress $P/A$. Schematic of the principle, not computed.*

The principle is an observation confirmed by elasticity solutions and tests; it is **not a theorem** and is not exact. It justifies three habits of the board exam:

1. A concentrated end load is treated as uniform stress $P/A$ at any section more than about one width from the end.
2. A load applied through a pin hole or a weld is replaced by its statically equivalent resultant when finding stress in the main body of the member.
3. The stress **at** a hole, a shoulder or the point of load application is not $P/A$; it is raised by the stress concentration factor of Section 6.

> [!tip] Quick fact
> - The principle holds for members that are **long compared with their width**. In a short stubby block or close to a notch the local zone is not small and $P/A$ fails.
> - Saint-Venant's principle is the reason **end conditions are ignored** in the elementary axial formulas, and the reason **$K_t$ is needed** near load points and geometric changes.
> - A change of **section** is a change of loading in the sense of the principle: at a shoulder, the stress is uniform again about one step-width away on each side.

### 1.2 Sign convention

Throughout this pack:

- Axial force $N$: **tension positive**, compression negative.
- Elongation $\delta$: positive when the member lengthens. A **negative** result means the member shortens.
- Displacement $u$ of a point: positive in the chosen $+x$ direction; the elongation of a segment is the displacement of its far end minus the displacement of its near end.
- The **internal** force is found by a cut. An **external** load is not an internal force; the axial force diagram changes by the amount of an external load wherever one acts.

> [!warning] Trap
> A problem that says "the bar is compressed 0.3 mm" gives $\delta=-0.3$ mm. Using $+0.3$ in a compatibility equation reverses the sign of every internal force found from it. Write each elongation with its sign before equating anything.

---

## 2. Elastic axial deformation

### 2.1 Member of constant section and constant force

A bar of length $L$, area $A$ and modulus $E$ carrying a constant axial force $P$ has stress $\sigma=P/A$ and strain $\varepsilon=\sigma/E$ by Hooke's law. Strain is elongation per unit length, so

$$\delta=\varepsilon L=\frac{PL}{AE}$$

> [!info] Axial deformation of a prismatic bar
> $$\delta=\frac{PL}{AE}$$
>
> $P$ is the axial force, $L$ the length, $A$ the cross-sectional area, $E$ the modulus of elasticity. The product $AE$ is the **axial rigidity**; the **axial stiffness** is $k=AE/L=P/\delta$ (force per unit elongation), and the **flexibility** is $1/k=L/AE$.
>
> The relation holds only below the **proportional limit**, for a uniform bar, and where $P/A$ is the true stress (more than about one width from the loads, Section 1.1).
>
> Units: N, mm, MPa give mm; kN, m, GPa and $A$ in m$^2$ give m. Mixing is the usual source of a factor of $10^3$.
>
> *(Khurmi pp. 89-90; Hibbeler Ch. 4)*

> [!tip] Quick fact
> - Steel: $E\approx200$ GPa $(29$ to $30\times10^{6}$ psi$)$; aluminium: about 70 GPa $(10\times10^{6}$ psi$)$; copper about 105 to 120 GPa. Khurmi's examples use 210 GPa for steel and 105 GPa for copper; the problem always gives the value to use.
> - Two bars of the same $E$ and $A$ carrying the same load elongate in proportion to their lengths; of the same $L$ and $P$, in proportion to $1/AE$.
> - The elongation of an axial member does **not** depend on the shape of the cross-section, only on its area.

> [!example] Worked Example 1. Compression of a steam-engine piston rod (Khurmi Example 4.5, p. 92)
> The piston rod of a steam engine is 50 mm in diameter and 600 mm long. The piston diameter is 400 mm and the maximum steam pressure is 0.9 N/mm$^2$. Find the compression of the rod if $E=210$ kN/mm$^2$.
>
> **Basis:** the whole steam force acts through the rod; the rod's own stress is uniform (the load is applied through the piston, well away from the section studied); the rod is below its proportional limit.
>
> **Step 1. Load.**
>
> $A_p=\dfrac{\pi}{4}(400\ \text{mm})^2=125\,664\ \text{mm}^2$
>
> $P=pA_p=0.9\ \text{N/mm}^2\times125\,664\ \text{mm}^2=113\,097\ \text{N}$
>
> **Step 2. Rod area.**
>
> $A=\dfrac{\pi}{4}(50\ \text{mm})^2=1963.5\ \text{mm}^2$
>
> **Step 3. Shortening.**
>
> $\delta=\dfrac{PL}{AE}=\dfrac{113\,097\ \text{N}\times600\ \text{mm}}{1963.5\ \text{mm}^2\times210\,000\ \text{N/mm}^2}=0.1646\ \text{mm}$
>
> > [!success] Answer
> > $\delta=0.165$ mm shortening (the rod is in compression).
>
> Khurmi prints $P=113\,110$ N from a rounded piston area and the same 0.165 mm. *(Khurmi pp. 92-93)*

### 2.2 Stepped member and several segments

When the axial force or the section changes along the member, the deformation of each **segment** of constant $N$, $A$ and $E$ is found separately and the results are added **algebraically**:

$$\delta=\sum_i\frac{N_iL_i}{A_iE_i}$$

The sum is over segments, and each $N_i$ is the internal force in segment $i$ taken from a cut, with its sign. A new segment begins at every external load, every change of area and every change of material. The elongation of one end relative to the other is the algebraic sum.

![[3.2-02-stepped-bar-axial-force.png|560]]
*Fig. 2. The stepped bar of Worked Example 2 and its axial force diagram. $N$ changes by the value of the external load at B and C and is constant between loads.*

> [!example] Worked Example 2. Displacement at the free end of a stepped bar (board-style problem built on Section 2.2)
> A steel bar ABCD ($E=200$ GPa) is fixed at A. AB is 500 mm long with $A=600$ mm$^2$, BC is 600 mm long with $A=400$ mm$^2$ and CD is 400 mm long with $A=250$ mm$^2$. Axial loads: 60 kN to the right at B, 20 kN to the left at C and 30 kN to the right at D. Find the stress in each segment and the displacement of D.
>
> **Basis:** tension positive; $E=200\,000$ N/mm$^2$; load directions as in Fig. 2.
>
> **Step 1. Internal forces by cutting from the free end.**
>
> $N_{CD}=+30$ kN
>
> $N_{BC}=30-20=+10$ kN
>
> $N_{AB}=10+60=+70$ kN
>
> Check: the reaction at A is 70 kN to the left, which balances $60-20+30=70$ kN.
>
> **Step 2. Stresses.**
>
> $\sigma_{AB}=70\,000/600=116.7$ MPa
>
> $\sigma_{BC}=10\,000/400=25.0$ MPa
>
> $\sigma_{CD}=30\,000/250=120.0$ MPa
>
> **Step 3. Elongation of each segment.**
>
> $\delta_{AB}=\dfrac{70\,000\times500}{600\times200\,000}=0.2917$ mm
>
> $\delta_{BC}=\dfrac{10\,000\times600}{400\times200\,000}=0.0750$ mm
>
> $\delta_{CD}=\dfrac{30\,000\times400}{250\times200\,000}=0.2400$ mm
>
> **Step 4. Displacement of D** (A is fixed, so $u_A=0$).
>
> $u_D=\delta_{AB}+\delta_{BC}+\delta_{CD}=0.2917+0.0750+0.2400=0.6067$ mm
>
> > [!success] Answer
> > $\sigma=116.7,\ 25.0,\ 120.0$ MPa in AB, BC, CD; $u_D=0.607$ mm to the right. The largest stress is in CD, the smallest section, not in AB, which carries the largest force.

### 2.3 Varying axial force: own weight

When the force changes continuously, as in a vertical hanger loaded by its own weight, the segment relation is applied to a slice of length $dx$ and integrated.

> [!info] General axial deformation
> $$\delta=\int_0^L\frac{N(x)}{A(x)E(x)}\,dx$$
>
> $N(x)$, $A(x)$ and $E(x)$ are the internal force, area and modulus at the section a distance $x$ from the origin. For constant $A$ and $E$ the integral reduces to $\dfrac{1}{AE}\int N\,dx$, the area under the axial force diagram divided by $AE$.
>
> *(Hibbeler Ch. 4; roadmap 3.2)*

For a **prismatic bar of weight density** $\gamma$ (force per unit volume, N/mm$^3$) hanging from its top with a load $P$ at its free end, the force at distance $x$ from the support is the load plus the weight of the part **below** the section:

$$N(x)=P+\gamma A(L-x)$$

$$\delta=\int_0^L\frac{P+\gamma A(L-x)}{AE}\,dx=\frac{PL}{AE}+\frac{\gamma L^2}{2E}=\frac{PL}{AE}+\frac{WL}{2AE}$$

where $W=\gamma AL$ is the total weight. The second term is the elongation produced by **half the weight acting at the free end**. The maximum stress is at the support:

$$\sigma_{\max}=\frac{P+W}{A}$$

> [!tip] Quick fact
> - **Own weight is equivalent to half of itself added at the free end.** $\delta_{\text{weight}}=\dfrac{(W/2)L}{AE}$, a result that appears in board problems as "the weight of the wire is not neglected".
> - For a hanging bar the axial force is **largest at the support** and zero at the free end (if no load $P$).
> - $W=\gamma AL$ with $\gamma=\rho g$; steel $\gamma\approx76.5$ to 77 kN/m$^3$ ($0.283$ lb/in.$^3$).

![[3.2-03-varying-load-bars.png|620]]
*Fig. 3. Hanging bar of Worked Example 3 with its axial force $N(x)=P+W(1-x/L)$ (left, centre), and the cone of Worked Example 4 (right).*

> [!example] Worked Example 3. Hanging steel rod with its own weight (board-style problem built on Section 2.3)
> A vertical steel rod 30 m long and 20 mm in diameter hangs from a support and carries a 10 kN load at its lower end. Take $E=200$ GPa and $\gamma=76.5$ kN/m$^3$. Find the total elongation and the maximum stress, including the weight of the rod.
>
> **Basis:** the load is applied at the end of the rod only; $\gamma$ is uniform; below the proportional limit.
>
> **Step 1. Area and weight.**
>
> $A=\dfrac{\pi}{4}(20)^2=314.16\ \text{mm}^2$
>
> $W=\gamma AL=76.5\times10^{-6}\ \text{N/mm}^3\times314.16\ \text{mm}^2\times30\,000\ \text{mm}=721.0\ \text{N}$
>
> **Step 2. Elongation from the end load.**
>
> $\delta_P=\dfrac{10\,000\times30\,000}{314.16\times200\,000}=4.775\ \text{mm}$
>
> **Step 3. Elongation from own weight.**
>
> $\delta_W=\dfrac{WL}{2AE}=\dfrac{721.0\times30\,000}{2\times314.16\times200\,000}=0.172\ \text{mm}$
>
> **Step 4. Total and maximum stress.**
>
> $\delta=4.775+0.172=4.947\ \text{mm}$
>
> $\sigma_{\max}=\dfrac{10\,000+721.0}{314.16}=34.13\ \text{MPa}$ at the support
>
> > [!success] Answer
> > $\delta=4.95$ mm; $\sigma_{\max}=34.1$ MPa. The weight adds 0.17 mm, 3.5 % of the total.

### 2.4 Varying section: tapered rod and cone

When the area varies, $A(x)$ enters the integral. For a **circular rod whose diameter varies linearly** from $d_1$ at one end to $d_2$ at the other, carrying a constant axial load $P$:

$$A(x)=\frac{\pi}{4}\left[d_1+\frac{(d_2-d_1)x}{L}\right]^2\qquad\delta=\int_0^L\frac{P\,dx}{A(x)E}=\frac{4PL}{\pi Ed_1d_2}$$

The result is the same whichever end carries the smaller diameter. If the section is a **cone** hanging from its base under **its own weight** only, the force at a section is the weight of the cone below it, and

$$\delta_{\text{cone}}=\frac{\gamma L^2}{6E}=\frac{1}{3}\left(\frac{\gamma L^2}{2E}\right)$$

> [!tip] Quick fact
> - **A cone hanging from its base elongates one third as much under its own weight as a prismatic bar of the same length, material and base**: $\delta=\gamma L^2/6E$ against $\gamma L^2/2E$. The factor 1/3 is a recurring board question.
> - **Tapered round rod under end load:** $\delta=4PL/(\pi Ed_1d_2)$, a product of the two end diameters in the denominator. If $d_1=d_2=d$ it reduces to $4PL/(\pi Ed^2)=PL/AE$.
> - For a rectangular tapered bar of constant thickness $t$ and widths $b_1$, $b_2$: $\delta=\dfrac{PL}{Et(b_2-b_1)}\ln\dfrac{b_2}{b_1}$.

> [!example] Worked Example 4. Tapered round rod under an end load (board-style problem built on Section 2.4)
> A steel rod of length 1 m tapers uniformly from 20 mm diameter at one end to 40 mm at the other and carries a 50 kN tensile load. $E=200$ GPa. Find the elongation and the stresses at the two ends.
>
> **Basis:** the self-weight is neglected and the taper is gradual enough that the stress at a section is $P/A(x)$.
>
> **Step 1. Elongation.**
>
> $\delta=\dfrac{4PL}{\pi Ed_1d_2}=\dfrac{4\times50\,000\ \text{N}\times1000\ \text{mm}}{\pi\times200\,000\ \text{N/mm}^2\times20\ \text{mm}\times40\ \text{mm}}=0.3979\ \text{mm}$
>
> A numerical integration of $P/(A(x)E)$ over 200 000 points gives the same 0.3979 mm.
>
> **Step 2. End stresses.**
>
> $\sigma_{20}=\dfrac{50\,000}{\pi\,(20)^2/4}=159.2\ \text{MPa}$
>
> $\sigma_{40}=\dfrac{50\,000}{\pi\,(40)^2/4}=39.8\ \text{MPa}$
>
> > [!success] Answer
> > $\delta=0.398$ mm; $\sigma=159.2$ MPa at the small end and 39.8 MPa at the large end. A uniform 20 mm rod under the same load would elongate $PL/AE=0.796$ mm, twice as much.

### 2.5 Strength and stiffness together

A member in tension must satisfy two independent requirements. **Strength** limits the stress, $\sigma=P/A\le\sigma_{\text{allow}}$, and gives a minimum area $A\ge P/\sigma_{\text{allow}}$. **Stiffness** limits the elongation, $\delta=PL/AE\le\delta_{\text{allow}}$, and gives $A\ge PL/(E\,\delta_{\text{allow}})$. The required area is the **larger** of the two.

> [!example] Worked Example 5. Minimum area of a steel hanger (board-style problem built on Section 2.5)
> A steel hanger 1.5 m long carries a 24 kN axial load. The tensile stress must not exceed 120 MPa and the elongation must not exceed 0.6 mm. $E=200$ GPa. Find the minimum area and the diameter of a solid round hanger.
>
> **Basis:** weight of the hanger neglected.
>
> **Step 1. Area for strength.**
>
> $A_\sigma=\dfrac{P}{\sigma_{\text{allow}}}=\dfrac{24\,000}{120}=200\ \text{mm}^2$
>
> **Step 2. Area for stiffness.**
>
> $A_\delta=\dfrac{PL}{E\,\delta_{\text{allow}}}=\dfrac{24\,000\times1500}{200\,000\times0.6}=300\ \text{mm}^2$
>
> **Step 3. Governing requirement.** The larger value governs: $A=300$ mm$^2$.
>
> $d=\sqrt{\dfrac{4A}{\pi}}=\sqrt{\dfrac{4\times300}{\pi}}=19.54\ \text{mm}$
>
> > [!success] Answer
> > $A_{\min}=300$ mm$^2$ (stiffness governs); $d=19.5$ mm, and the stress is then $24\,000/300=80$ MPa, well under 120 MPa.

> [!warning] Trap
> In a "strength and elongation" problem always compute **both** areas. Stiffness governs when $\delta_{\text{allow}}/L<\sigma_{\text{allow}}/E$, here $0.6/1500=4.0\times10^{-4}$ against $120/200\,000=6.0\times10^{-4}$. For a long, lightly stressed bar stiffness almost always governs; for a short bar at high stress, strength does.

---

## 3. Superposition and compound bars

### 3.1 Principle of superposition

> [!info] Principle of superposition
> The stress or deformation produced in a member by a **combination of loads** equals the **algebraic sum** of the stresses or deformations produced by each load acting **separately**.
>
> It is valid only when (1) the load is **linearly related** to the stress and deformation (Hooke's law, below the proportional limit) and (2) the loads do **not change the geometry** appreciably, so that equilibrium written on the undeformed member remains accurate.
>
> *(Hibbeler Ch. 4)*

The principle replaces one complicated loading by several simple ones. For the stepped bar of Worked Example 2 the displacement of D is found load by load, each load acting alone on the fixed-at-A bar, using $\delta=\sum N_iL_i/A_iE_i$ over the segments **between A and the load**:

| Load acting alone | Segments stressed | $u_D$, mm |
|---|---|---|
| 60 kN at B | AB: $60\,000\times500/(600\times200\,000)$ | +0.2500 |
| 20 kN to the left at C | AB: $-20\,000\times500/(600\times200\,000)=-0.0833$; BC: $-20\,000\times600/(400\times200\,000)=-0.1500$ | $-0.2333$ |
| 30 kN at D | AB: 0.1250; BC: 0.2250; CD: 0.2400 | +0.5900 |
| **Sum** | | **+0.6067** |

The total, 0.6067 mm, matches Worked Example 2. The same device is the basis of every indeterminate method of Section 4: the redundant reaction is treated as one more load, found afterwards from a displacement condition. Superposition also combines **mechanical load and temperature** (Section 5), since thermal strain adds to elastic strain.

> [!warning] Trap
> Superposition adds **deformations and stresses**, not stress **ratios** or safety factors. It fails once any part yields (Section 7), because stress and strain are no longer proportional.

### 3.2 Compound (parallel) bars

A **compound bar** (composite bar) is made of two or more members of different materials or sections joined so that they deform **together**, usually by rigid end plates or by pins *(Khurmi p. 102)*. Examples: a steel bolt inside a copper sleeve, a steel rod in a concrete or brass tube, and reinforced concrete.

![[3.2-04-compound-bar.png|520]]
*Fig. 4. Parallel compound bar. The two members share the load $P$ and have the same elongation because the end plates are rigid.*

Two conditions determine the load sharing *(Khurmi p. 102)*:

1. **Equilibrium:** the total load equals the sum of the loads in the members, $P=P_1+P_2$.
2. **Compatibility:** the members have the same elongation, $\delta_1=\delta_2$, and therefore the same strain $\varepsilon$.

With $\delta_i=P_iL_i/A_iE_i$ and equal lengths, $P_1/A_1E_1=P_2/A_2E_2$, which gives

$$P_1=P\,\frac{A_1E_1}{A_1E_1+A_2E_2}\qquad P_2=P\,\frac{A_2E_2}{A_1E_1+A_2E_2}\qquad \frac{\sigma_1}{E_1}=\frac{\sigma_2}{E_2}\qquad \delta=\frac{PL}{A_1E_1+A_2E_2}$$

> [!info] Modular ratio and load sharing
> The ratio $E_1/E_2$ is the **modular ratio**. Because $\sigma_1/E_1=\sigma_2/E_2$, the **stiffer material carries the larger stress**: $\sigma_1=(E_1/E_2)\sigma_2$. Each member takes a share of the load proportional to its **axial rigidity** $AE$ (its stiffness for equal lengths).
>
> *(Khurmi p. 103)*

> [!tip] Quick fact
> - Load sharing is by **$AE$**, not by area alone. Equal areas of steel and copper ($E_s=2E_c$) put two thirds of the load in the steel.
> - The elongation of the compound bar equals that of **one** member carrying its own share; equivalently $\delta=PL/\sum A_iE_i$. The rigidities of parallel members **add**; the flexibilities of members in series add.
> - Members are in **parallel** (same elongation, loads add) when they are side by side between rigid plates and in **series** (same load, elongations add) when they are joined end to end, as in a stepped bar.

> [!example] Worked Example 6. Compound steel and copper bar (Khurmi Example 4.11, pp. 103-104)
> A bar 3 m long is made of two bars, one of copper ($E=105$ GN/m$^2$) and one of steel ($E=210$ GN/m$^2$), each 25 mm broad and 12.5 mm thick, side by side. The compound bar is stretched by a 50 kN load. Find the increase in length and the stress in each.
>
> **Basis:** the lengths are 3 m each and the end connections are rigid, so $\delta_c=\delta_s$; $E_c=105$ kN/mm$^2$, $E_s=210$ kN/mm$^2$.
>
> **Step 1. Areas.** $A_c=A_s=25\times12.5=312.5$ mm$^2$.
>
> **Step 2. Load shared.** With equal areas the share is by $E$ alone.
>
> $P_c=P\dfrac{E_c}{E_c+E_s}=50\times\dfrac{105}{315}=16.67\ \text{kN}$
>
> $P_s=50-16.67=33.33\ \text{kN}$
>
> **Step 3. Increase in length.**
>
> $\delta=\dfrac{P_cL}{A_cE_c}=\dfrac{16\,670\ \text{N}\times3000\ \text{mm}}{312.5\ \text{mm}^2\times105\,000\ \text{N/mm}^2}=1.524\ \text{mm}$
>
> Check with the steel bar: $33\,330\times3000/(312.5\times210\,000)=1.524$ mm.
>
> **Step 4. Stresses.**
>
> $\sigma_c=\dfrac{P_c}{A_c}=\dfrac{16\,667}{312.5}=53.3\ \text{MPa}$
>
> $\sigma_s=\dfrac{P_s}{A_s}=\dfrac{33\,333}{312.5}=106.7\ \text{MPa}=2\sigma_c$
>
> > [!success] Answer
> > $\delta=1.52$ mm; $\sigma_{\text{copper}}=53.3$ MPa; $\sigma_{\text{steel}}=106.7$ MPa (Khurmi prints 53 and 106 MPa from rounding).

### 3.3 Members of different length: a tube and rod tightened together

When two parallel members are loaded **by each other**, as when a nut is tightened on a rod inside a tube, they carry **equal and opposite forces** (the rod in tension, the tube in compression), because the assembly is in equilibrium with no external load. If the cross-section of one member is then reduced over part of its length, the stiffness of the assembly changes and the forces change. Compatibility is written for the **change** in length of each member from its previous state *(Khurmi pp. 104-105)*.

> [!example] Worked Example 7. Steel rod in a copper tube, tube turned down over half its length (Khurmi Example 4.12, pp. 104-105)
> A central steel rod 18 mm in diameter passes through a copper tube of 24 mm inside and 40 mm outside diameter, with nuts and washers at each end. The nuts are tightened until the steel stress is 10 MPa. The assembly is then turned in a lathe along half the length of the tube, removing 1.5 mm of copper from the outside. Find the stress in the steel now. Take $E_s=2E_c$.
>
> **Basis:** the nuts are not touched while turning, so the end-to-end distance is fixed by the nuts; the rod and tube remain in equal and opposite force.
>
> **Step 1. Areas.**
>
> $A_s=\dfrac{\pi}{4}(18)^2=254.5\ \text{mm}^2$
>
> $A_c=\dfrac{\pi}{4}(40^2-24^2)=804.2\ \text{mm}^2$ (the reduced half: outside diameter $40-2\times1.5=37$ mm, $A_{c1}=\dfrac{\pi}{4}(37^2-24^2)=622.8\ \text{mm}^2$)
>
> **Step 2. Initial stress in the tube.** Equal and opposite loads:
>
> $\sigma_cA_c=\sigma_sA_s\ \Rightarrow\ \sigma_c=\dfrac{10\times254.5}{804.2}=3.164\ \text{MPa}$
>
> **Step 3. After turning.** Let $\sigma_{s1}$ be the new steel stress. The force $F=\sigma_{s1}A_s$ is common, so in the reduced half $\sigma_{c1}=\sigma_{s1}A_s/A_{c1}=0.4086\,\sigma_{s1}$ and in the full half $\sigma_{c2}=\sigma_{s1}A_s/A_c=0.3164\,\sigma_{s1}$.
>
> **Step 4. Compatibility.** The steel rod shortens by $(10-\sigma_{s1})L/E_s$. The tube shortens by $\dfrac{L}{2E_c}[(\sigma_{c1}-3.164)+(\sigma_{c2}-3.164)]$: the reduced half takes more stress and the other half less. These shortenings are equal. With $E_s=2E_c$:
>
> $\dfrac{10-\sigma_{s1}}{2}=\dfrac{(0.4086\sigma_{s1}-3.164)+(0.3164\sigma_{s1}-3.164)}{2}$
>
> $10-\sigma_{s1}=0.7250\,\sigma_{s1}-6.328$
>
> $\sigma_{s1}=\dfrac{16.328}{1.7250}=9.466\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_{\text{steel}}=9.47$ MPa after turning (stress in the reduced tube half $3.87$ MPa, in the full half $3.00$ MPa). Khurmi prints 9.43 MPa.[^khurmi-412]

---

## 4. Statically indeterminate axial members

A member or system is **statically indeterminate** when the equations of equilibrium are **not enough** to find all the forces, because there are more unknown reactions or member forces than independent equilibrium equations. The excess unknowns are the **redundants** and their number is the **degree of indeterminacy**. An axial bar fixed at **both** ends under an axial load has two reactions and one equilibrium equation: one redundant. Equilibrium alone does not determine how the load divides between supports; the **deformation** of the member does.

> [!info] The three statements
> Every indeterminate axial problem is solved by writing three kinds of statement and combining them:
>
> 1. **Equilibrium:** free-body diagrams, $\sum F=0$ and $\sum M=0$.
> 2. **Compatibility:** the geometric relation among the deformations that the supports and connections force. For a fixed-fixed bar, the total elongation is zero; for parallel members, equal elongation.
> 3. **Force-deformation relation:** $\delta=PL/AE$ (or $\delta=\alpha\,\Delta T\,L$ for a temperature change), which turns the compatibility equation into an equation in forces.
>
> *(Hibbeler Ch. 4; Pytel and Singer Ch. 2)*

### 4.1 Force method (flexibility method)

Choose one reaction as the redundant. Remove the support that provides it, so the member becomes **determinate**; find the displacement at the removed support produced by the **applied loads** alone; then apply the redundant force as a load and require that the **total** displacement at the removed support equals what the true support allows (usually zero).

$$\delta_{\text{(load)}}+\delta_{\text{(redundant)}}=\delta_{\text{(support)}}$$

The force method is natural when the member has few redundants and each can be removed cleanly.

### 4.2 Displacement method (stiffness method)

Choose the unknown **displacement** of the point where the load acts. Write the force in each member as stiffness times elongation, $F_i=k_i\delta_i$ with $k_i=A_iE_i/L_i$, and require that the member forces **balance the applied load** at that point.

For a load $P$ applied at the junction of two members attached to fixed supports:

$$P=(k_1+k_2)\,u\qquad u=\frac{P}{k_1+k_2}\qquad F_1=k_1u,\quad F_2=k_2u$$

The load divides **in proportion to the stiffness** of each member: the stiffer path carries more. This is the same rule as for the compound bar, written for members in parallel.

> [!tip] Quick fact
> - For a bar fixed at both ends with a load $P$ at an interior point C, with segments of length $a$ (A to C) and $b$ (C to B) and **equal $AE$**: $R_A=Pb/L$ and $R_B=Pa/L$. The **shorter** segment carries the **larger** force. With unequal areas the rule is stiffness, $R_A\propto k_{AC}$.
> - Both methods give the **same answer**; the force method needs a free-body diagram with one support removed, the displacement method needs the junction displacement.
> - The check on any indeterminate answer: $R_A+R_B$ must equal the applied load, and the elongations of the two segments must add to zero.

![[3.2-05-indeterminate-bar.png|520]]
*Fig. 5. Bar fixed at both ends, loaded at C (Worked Example 8): geometry (top), axial force diagram (centre), axial displacement (bottom).*

> [!example] Worked Example 8. Stepped bar fixed at both ends by the force method and the displacement method (board-style problem built on Section 4)
> A steel bar ($E=200$ GPa) is fixed rigidly at A and B. Segment AC has $A_1=600$ mm$^2$ and length 300 mm; segment CB has $A_2=400$ mm$^2$ and length 500 mm. A 100 kN axial load acts at C towards B. Find the reactions, the stress in each segment and the displacement of C.
>
> **Basis:** tension positive; the supports are rigid; the load is applied at the junction.
>
> **Force method.** Remove the support at B. The load alone then stretches AC only, so B would move by
>
> $\delta_{B,P}=\dfrac{PL_1}{A_1E}=\dfrac{100\,000\times300}{600\times200\,000}=0.2500\ \text{mm}$
>
> Apply the redundant $R_B$ (towards A) to pull B back. It compresses both segments:
>
> $\delta_{B,R}=R_B\left(\dfrac{L_1}{A_1E}+\dfrac{L_2}{A_2E}\right)=R_B\left(2.5\times10^{-6}+6.25\times10^{-6}\right)=8.75\times10^{-6}R_B\ \text{mm}$
>
> Compatibility, $\delta_{B,P}=\delta_{B,R}$ (B cannot move):
>
> $R_B=\dfrac{0.2500}{8.75\times10^{-6}}=28\,571\ \text{N}=28.57\ \text{kN}$
>
> Equilibrium: $R_A=P-R_B=100-28.57=71.43$ kN.
>
> **Displacement method (check).** Segment stiffnesses:
>
> $k_1=\dfrac{A_1E}{L_1}=\dfrac{600\times200\,000}{300}=400\ \text{kN/mm}$
>
> $k_2=\dfrac{A_2E}{L_2}=\dfrac{400\times200\,000}{500}=160\ \text{kN/mm}$
>
> $u_C=\dfrac{P}{k_1+k_2}=\dfrac{100}{560}=0.1786\ \text{mm}$
>
> $R_A=k_1u_C=400\times0.1786=71.43\ \text{kN}\qquad R_B=k_2u_C=160\times0.1786=28.57\ \text{kN}$
>
> **Stresses.**
>
> $\sigma_{AC}=+\dfrac{71\,429}{600}=+119.0\ \text{MPa}$ (tension)
>
> $\sigma_{CB}=-\dfrac{28\,571}{400}=-71.4\ \text{MPa}$ (compression)
>
> > [!success] Answer
> > $R_A=71.43$ kN, $R_B=28.57$ kN; $\sigma_{AC}=119.0$ MPa T, $\sigma_{CB}=71.4$ MPa C; $u_C=0.179$ mm towards B. Elongations: AC $+0.1786$ mm, CB $-0.1786$ mm, sum zero.

### 4.3 Rigid bar supported by two or more rods

A **rigid bar** does not bend; it only translates and rotates. When it is hung from two rods of different stiffness, the **rod elongations are proportional to their distances from the pivot**, which is the compatibility condition. Equilibrium (moments) gives one equation in the rod forces and compatibility gives the other.

![[3.2-06-rigid-bar-two-rods.png|560]]
*Fig. 6. Rigid bar pinned at A and hung from two rods (Worked Example 9). Compatibility: $\delta_2/\delta_1=x_2/x_1=2.5$.*

> [!example] Worked Example 9. Rigid bar hung from a steel rod and an aluminium rod (board-style problem built on Section 4.3)
> A rigid horizontal bar is pinned at A and hangs from two vertical rods: rod 1 (steel, $A_1=300$ mm$^2$, $L_1=2$ m, $E_1=200$ GPa) attached 1.0 m from A and rod 2 (aluminium, $A_2=500$ mm$^2$, $L_2=1.5$ m, $E_2=70$ GPa) attached 2.5 m from A. A 60 kN load hangs at 3.5 m from A. Find the force and stress in each rod and the vertical pin reaction at A.
>
> **Basis:** the bar remains straight and rotates through a small angle; rod forces are tension; the bar's weight is neglected.
>
> **Step 1. Equilibrium (moments about A).**
>
> $1.0F_1+2.5F_2=3.5\times60=210\ \text{kN}\cdot\text{m}$
>
> **Step 2. Compatibility.** The bar rotates rigidly, so $\delta_2=(2.5/1.0)\,\delta_1=2.5\,\delta_1$.
>
> **Step 3. Force-deformation.**
>
> $\delta_1=\dfrac{F_1L_1}{A_1E_1}=\dfrac{F_1\times2000}{300\times200\,000}=3.333\times10^{-5}F_1\ \text{mm}$
>
> $\delta_2=\dfrac{F_2L_2}{A_2E_2}=\dfrac{F_2\times1500}{500\times70\,000}=4.286\times10^{-5}F_2\ \text{mm}$
>
> $4.286\times10^{-5}F_2=2.5\times3.333\times10^{-5}F_1\ \Rightarrow\ F_2=1.944\,F_1$
>
> **Step 4. Solve.**
>
> $F_1\left(1.0+2.5\times1.944\right)=210\ \Rightarrow\ F_1=35.83\ \text{kN}$
>
> $F_2=1.944\times35.83=69.67\ \text{kN}$
>
> **Step 5. Stresses and checks.**
>
> $\sigma_1=\dfrac{35\,829}{300}=119.4\ \text{MPa}\qquad\sigma_2=\dfrac{69\,668}{500}=139.3\ \text{MPa}$
>
> $\delta_1=1.194\ \text{mm},\ \delta_2=2.986\ \text{mm},\ \delta_2/\delta_1=2.50$
>
> Vertical pin reaction: $\sum F_y=0$ gives $R_A=60-35.83-69.67=-45.50$ kN, so the pin pushes the bar **down** with 45.5 kN, because the two rods lie nearer the pivot than the load and together carry more than the load.
>
> > [!success] Answer
> > $F_1=35.83$ kN, $F_2=69.67$ kN; $\sigma_{\text{steel}}=119.4$ MPa, $\sigma_{\text{Al}}=139.3$ MPa; pin reaction 45.5 kN downward. The aluminium rod, though only $70/200$ as stiff per unit area, takes more force because it is farther from the pivot and deflects more.

### 4.4 Gaps and lack of fit

A **gap** or **clearance** $\Delta$ between a member and a support, or a rod made too long or too short (**lack of fit**), changes the compatibility condition without changing the method. **No force develops until the deformation closes the gap.** Afterwards the restraining force follows from the remaining deformation:

$$\delta_{\text{imposed}}-\Delta=\text{deformation that must be produced by the restraining force}$$

The imposed deformation may come from load or from temperature (Section 5; Worked Example 11 is a gap problem). If the imposed deformation is **less than** the gap, the force is zero.

> [!warning] Trap
> Always test whether the gap closes **before** writing a stress equation. Many board problems give a gap and a temperature rise so small that the member never touches the support; the answer is then **zero stress**.

---

## 5. Thermal expansion and thermal stress

### 5.1 Free thermal deformation

A change in temperature makes a body expand or contract. If the body is **free** to deform, **no stress** is produced *(Khurmi p. 105)*. The thermal strain is proportional to the temperature change and independent of stress:

> [!info] Thermal strain and thermal elongation
> $$\varepsilon_T=\alpha\,\Delta T\qquad\delta_T=\alpha\,\Delta T\,L$$
>
> $\alpha$ is the **coefficient of linear thermal expansion** (per $^\circ$C or per $^\circ$F), $\Delta T$ the change in temperature (final minus initial; positive for heating) and $L$ the original length. A uniform temperature change produces no shear strain.
>
> $\alpha$ per $^\circ$F equals $\alpha$ per $^\circ$C divided by 1.8; **$\Delta T$ in kelvin and in $^\circ$C are the same size**, in $^\circ$F and $^\circ$R the same size.
>
> *(Khurmi p. 106; Hibbeler Ch. 4)*

> [!tip] Quick fact
> - Typical values: steel $11$ to $12\times10^{-6}$ per $^\circ$C ($6.5\times10^{-6}$ per $^\circ$F); aluminium $23\times10^{-6}$ per $^\circ$C ($13\times10^{-6}$ per $^\circ$F); copper $17\times10^{-6}$ per $^\circ$C. Khurmi's examples use $\alpha_s=11.7\times10^{-6}$ and $11.5\times10^{-6}$, $\alpha_a=23.4\times10^{-6}$, $\alpha_c=17\times10^{-6}$ per $^\circ$C *(Khurmi pp. 107-110)*.
> - A rail 10 m long heated 40 $^\circ$C lengthens by about $11.7\times10^{-6}\times10\,000\times40=4.7$ mm. Free expansion is millimetres; the force needed to prevent it is tens of kN.
> - A hole in a plate **expands** when the plate is heated, as if made of the same material (the thermal enlargement of a hole is the same as that of the material removed).

When a member is subject to **both** load and temperature change, the strains add (superposition):

$$\delta=\frac{PL}{AE}+\alpha\,\Delta T\,L$$

### 5.2 Fully restrained bar

If both ends are fixed to rigid supports, the bar cannot change length. The free thermal elongation $\alpha\Delta T L$ is cancelled by an equal elastic deformation produced by the support reactions. For a uniform bar between rigid walls the **restoring strain** is $\alpha\Delta T$ and

$$\sigma_{th}=E\varepsilon=E\,\alpha\,\Delta T\qquad F=AE\alpha\,\Delta T$$

*(Khurmi p. 106)*. The stress is **compressive for a temperature rise** and **tensile for a drop**.

> [!tip] Quick fact
> - **The thermal stress in a restrained uniform bar does not depend on length or on area**: $\sigma=E\alpha\Delta T$. The **force** does depend on area but not on length.
> - A temperature change of 1 $^\circ$C in a fully restrained steel bar produces about **2.3 MPa** ($200\,000\times11.7\times10^{-6}$). In psi units 1 $^\circ$F gives about 195 psi.
> - A temperature change produces **no stress** if the bar can expand freely or if it is a determinate member; it produces stress only where compatibility is prevented, that is, only in **indeterminate** members.

> [!example] Worked Example 10. Steel bar between rigid walls (board-style problem built on Section 5.2)
> (a) A steel bar of 25 mm diameter is rigidly fixed at both ends at 20 $^\circ$C and then heated to 80 $^\circ$C. $E=200$ GPa, $\alpha=11.7\times10^{-6}$ per $^\circ$C. Find the stress and the force on the walls. (b) A steel bar between rigid walls is heated 100 $^\circ$F. $E=30\times10^{6}$ psi, $\alpha=6.5\times10^{-6}$ per $^\circ$F. Find the stress.
>
> **Basis:** no buckling; supports fully rigid; stress remains below the proportional limit.
>
> **(a)**
>
> $\sigma=E\alpha\Delta T=200\,000\ \text{N/mm}^2\times11.7\times10^{-6}\times60=140.4\ \text{MPa}$ (compression)
>
> $F=\sigma A=140.4\times\dfrac{\pi}{4}(25)^2=140.4\times490.87=68\,919\ \text{N}$
>
> **(b)**
>
> $\sigma=30\times10^{6}\ \text{psi}\times6.5\times10^{-6}\times100=19\,500\ \text{psi}$ (compression)
>
> > [!success] Answer
> > (a) $\sigma=140.4$ MPa compression, $F=68.9$ kN. (b) $\sigma=19\,500$ psi compression.

### 5.3 Partly restrained bar and gaps

If a small gap $\Delta$ exists between the end of a heated bar and its support, the bar expands freely until it touches. Only the expansion **beyond the gap** is prevented. Compatibility is

$$\delta_{\text{elastic}}=\alpha\,\Delta T\,L-\Delta\ \Rightarrow\ \sigma=E\,\frac{\alpha\Delta T\,L-\Delta}{L}\quad(\text{if }\alpha\Delta TL>\Delta,\text{ else }\sigma=0)$$

![[3.2-07-thermal-free-restrained-gap.png|560]]
*Fig. 7. Free expansion (no stress), full restraint ($\sigma=E\alpha\Delta T$) and restraint after a gap closes.*

> [!example] Worked Example 11. Rails with expansion gaps (board-style problem built on Section 5.3)
> Steel rails 12 m long are laid at 10 $^\circ$C with a 4 mm gap between ends. $\alpha=11.7\times10^{-6}$ per $^\circ$C, $E=200$ GPa. Find the stress if the temperature rises to 55 $^\circ$C, and the temperature at which the rails just touch.
>
> **Basis:** the 4 mm is the clearance that the expansion of one 12 m rail must close; the rails do not buckle.[^rail-gap]
>
> **Step 1. Free expansion.**
>
> $\delta_T=\alpha\Delta TL=11.7\times10^{-6}\times45\times12\,000=6.318\ \text{mm}$
>
> **Step 2. Test the gap.** $6.318>4$: the gap closes. Expansion prevented: $6.318-4=2.318$ mm.
>
> **Step 3. Stress.**
>
> $\sigma=E\dfrac{2.318}{12\,000}=200\,000\times1.932\times10^{-4}=38.6\ \text{MPa}$ (compression)
>
> **Step 4. Temperature at which the rails just touch.**
>
> $\Delta T=\dfrac{4}{11.7\times10^{-6}\times12\,000}=28.49\ ^\circ\text{C}\ \Rightarrow\ T=10+28.5=38.5\ ^\circ\text{C}$
>
> > [!success] Answer
> > $\sigma=38.6$ MPa compression at 55 $^\circ$C; the gap closes at 38.5 $^\circ$C. Below that temperature the stress is zero.

### 5.4 Composite members under temperature change

When two or more materials of **different** $\alpha$ are joined, each tries to expand a different amount. The members that expand less are stretched and those that expand more are compressed. The **material with the higher coefficient** is in compression on heating and the one with the lower coefficient in tension *(Khurmi p. 106)*. The compatibility condition depends on how the members are joined.

**Members in series between rigid walls** (bars end to end, Fig. 8a). The total free thermal change, $\sum\alpha_iL_i\Delta T$, minus any support movement $\Delta$, must be produced by the common force $P$:

$$P\sum\frac{L_i}{A_iE_i}=\sum\alpha_iL_i\,\Delta T-\Delta$$

**Members in parallel** (concentric bar and tube, pinned together at the ends, Fig. 8b). The members carry equal and opposite forces $P$, and their **final lengths are equal**:

$$\alpha_1\Delta T\,L-\frac{P\,L}{A_1E_1}=\alpha_2\Delta T\,L+\frac{P\,L}{A_2E_2}\ \Rightarrow\ P=\frac{(\alpha_1-\alpha_2)\,\Delta T}{\dfrac{1}{A_1E_1}+\dfrac{1}{A_2E_2}}$$

where member 1 has the larger $\alpha$ (compressed) and member 2 the smaller (tensioned). The length $L$ cancels.

![[3.2-08-composite-thermal.png|520]]
*Fig. 8. Parallel composite: copper bar in a steel tube, pinned at both ends (Khurmi Example 4.15, Worked Example 13). Copper has the larger $\alpha$ and ends in compression.*

> [!example] Worked Example 12. Aluminium and steel bars between rigid supports, cooled (Khurmi Example 4.14, pp. 107-109)
> A composite bar of steel (50 mm diameter, 600 mm long) and aluminium (25 mm diameter, 300 mm long) is held between supports, stress free at 37 $^\circ$C. Find the stress in each bar at 20 $^\circ$C if (a) the supports are unyielding and (b) the supports move 0.10 mm towards each other. $E_s=210$ GPa, $E_a=74$ GPa, $\alpha_s=11.7\times10^{-6}$ and $\alpha_a=23.4\times10^{-6}$ per $^\circ$C.
>
> **Basis:** the bars are in series; the temperature drops $\Delta T=17\ ^\circ$C uniformly; cooling tends to shorten the assembly, so the supports pull it back to length and both bars are in tension.
>
> **Step 1. Free contraction.**
>
> $\delta_s=\alpha_sL_s\Delta T=11.7\times10^{-6}\times600\times17=0.11934\ \text{mm}$
>
> $\delta_a=\alpha_aL_a\Delta T=23.4\times10^{-6}\times300\times17=0.11934\ \text{mm}$
>
> Total free contraction: $0.23868$ mm.
>
> **Step 2. Areas and flexibility.**
>
> $A_s=\dfrac{\pi}{4}(50)^2=1963.5\ \text{mm}^2\qquad A_a=\dfrac{\pi}{4}(25)^2=490.9\ \text{mm}^2$
>
> $\dfrac{L_s}{A_sE_s}+\dfrac{L_a}{A_aE_a}=\dfrac{600}{1963.5\times210\,000}+\dfrac{300}{490.9\times74\,000}=1.455\times10^{-6}+8.258\times10^{-6}=9.714\times10^{-6}\ \text{mm/N}$
>
> **(a) Unyielding supports.** The force must stretch the bars by the whole free contraction.
>
> $P=\dfrac{0.23868}{9.714\times10^{-6}}=24\,571\ \text{N}$
>
> $\sigma_s=\dfrac{24\,571}{1963.5}=12.51\ \text{MPa}\qquad\sigma_a=\dfrac{24\,571}{490.9}=50.06\ \text{MPa}$
>
> **(b) Supports move 0.10 mm together.** The restrained part is $0.23868-0.10=0.13868$ mm.
>
> $P=\dfrac{0.13868}{9.714\times10^{-6}}=14\,276\ \text{N}$
>
> $\sigma_s=\dfrac{14\,276}{1963.5}=7.27\ \text{MPa}\qquad\sigma_a=\dfrac{14\,276}{490.9}=29.08\ \text{MPa}$
>
> > [!success] Answer
> > (a) $\sigma_s=12.51$ MPa, $\sigma_a=50.06$ MPa (tension). (b) $\sigma_s=7.27$ MPa, $\sigma_a=29.08$ MPa. Khurmi prints 12.58, 50.33, 7.34 and 29.36 MPa.[^khurmi-414]

> [!example] Worked Example 13. Copper bar inside a steel tube, temperature raised (Khurmi Example 4.15, pp. 109-111)
> A copper bar 50 mm in diameter is placed in a steel tube of 75 mm outside and 50 mm inside diameter, of the same length. They are fixed together by two 18 mm pins, one at each end, passing through bar and tube. Find the stress in the copper, steel and pins if the temperature rises 50 $^\circ$C. $E_s=210$ GN/m$^2$, $E_c=105$ GN/m$^2$, $\alpha_s=11.5\times10^{-6}$ and $\alpha_c=17\times10^{-6}$ per $^\circ$C.
>
> **Basis:** members in parallel; each pin is in **double shear** (it passes through the bar and the tube and is sheared at two planes) and carries the full force $P$ as shear across two planes.
>
> **Step 1. Areas.**
>
> $A_c=\dfrac{\pi}{4}(50)^2=1963.5\ \text{mm}^2\qquad A_s=\dfrac{\pi}{4}(75^2-50^2)=2454.4\ \text{mm}^2$
>
> **Step 2. Difference in free expansion** (per unit length of $L$).
>
> $(\alpha_c-\alpha_s)\Delta T=(17-11.5)\times10^{-6}\times50=275\times10^{-6}$ (copper would grow more; it is held back by the steel)
>
> **Step 3. Compatibility and force.** Equal final lengths:
>
> $P\left(\dfrac{1}{A_cE_c}+\dfrac{1}{A_sE_s}\right)=275\times10^{-6}$
>
> $\dfrac{1}{1963.5\times105\,000}+\dfrac{1}{2454.4\times210\,000}=4.850\times10^{-9}+1.940\times10^{-9}=6.790\times10^{-9}\ \text{N}^{-1}$
>
> $P=\dfrac{275\times10^{-6}}{6.790\times10^{-9}}=40\,497\ \text{N}\approx40.5\ \text{kN}$
>
> **Step 4. Stresses.**
>
> $\sigma_c=\dfrac{40\,497}{1963.5}=20.62\ \text{MPa}$ (compression)
>
> $\sigma_s=\dfrac{40\,497}{2454.4}=16.50\ \text{MPa}$ (tension)
>
> $\tau_p=\dfrac{P}{2\times\frac{\pi}{4}(18)^2}=\dfrac{40\,497}{2\times254.47}=79.57\ \text{MPa}$ (double shear)
>
> > [!success] Answer
> > $\sigma_{\text{copper}}=20.6$ MPa C; $\sigma_{\text{steel}}=16.5$ MPa T; $\tau_{\text{pin}}=79.6$ MPa. The values agree with Khurmi's 20.62, 16.5 and 79.57 MPa.

### 5.5 Shrink fit of a thin tyre

A **shrink fit** joins two parts by making the inner diameter of the outer part slightly **smaller** than the outer diameter of the inner part. The outer part is heated until it expands enough to slip over, and on cooling it grips the inner part with a **hoop stress** and a contact pressure *(Khurmi p. 106)*. If the tyre of inner diameter $d$ is fitted on a rigid wheel of diameter $D$ (circumference $\pi D$), its circumference must stretch from $\pi d$ to $\pi D$:

$$\varepsilon=\frac{\pi D-\pi d}{\pi d}=\frac{D-d}{d}\qquad\sigma=E\varepsilon=\frac{E(D-d)}{d}$$

and the **temperature rise** needed to slip the tyre over is the one that makes its free expansion equal to the interference, $\alpha\Delta T=\dfrac{D-d}{d}$. The circumferential strain is the same as the diametral strain, so only diameters are needed.

> [!tip] Quick fact
> - The interference $D-d$ and the required heating are related by $\Delta T=(D-d)/(\alpha d)$; the tyre must be heated by **at least** this much above the wheel.
> - The tyre stress $E(D-d)/d$ assumes a **thin** tyre and a **rigid** wheel. A thick hub on a shaft requires the Lamé thick-cylinder equations, which give the contact pressure; the board's tolerance and interference-fit treatment is in [[Tolerances and Manufacturing Allowances]], and the hoop stress in a thin ring in [[Combined Loadings and Thin-Walled Pressure Vessels]].

> [!example] Worked Example 14. Steel tyre shrunk on a locomotive wheel (Khurmi Example 4.13, pp. 106-107)
> A thin steel tyre is shrunk onto a locomotive wheel 1.2 m in diameter. Find the internal diameter of the tyre if the hoop stress after shrinking is 100 MPa, and the least temperature above the wheel's to which the tyre must be heated to slip on. $E=200$ kN/mm$^2$, $\alpha=6.5\times10^{-6}$ per $^\circ$C.
>
> **Basis:** wheel rigid; tyre thin.
>
> **Step 1. Internal diameter.**
>
> $\sigma=\dfrac{E(D-d)}{d}\ \Rightarrow\ \dfrac{D-d}{d}=\dfrac{100}{200\,000}=5\times10^{-4}$
>
> $d=\dfrac{D}{1.0005}=\dfrac{1200}{1.0005}=1199.40\ \text{mm}$
>
> **Step 2. Temperature rise.**
>
> $\alpha\Delta T=\dfrac{D-d}{d}=5\times10^{-4}\ \Rightarrow\ \Delta T=\dfrac{5\times10^{-4}}{6.5\times10^{-6}}=76.9\ ^\circ\text{C}$
>
> > [!success] Answer
> > $d=1199.4$ mm $=1.1994$ m; the tyre must be heated at least $77\ ^\circ$C above the wheel.

---

## 6. Stress concentration

The relation $\sigma=P/A$ gives the **average** stress. Wherever the section changes abruptly, at a hole, a notch, a groove, a shoulder fillet or a keyway, the stress lines crowd together and the stress at the edge of the discontinuity is **higher than the average**. The local peak is described by the **stress concentration factor**.

> [!info] Theoretical stress concentration factor
> $$K_t=\frac{\sigma_{\max}}{\sigma_{\text{nom}}}$$
>
> $\sigma_{\max}$ is the peak stress at the discontinuity and $\sigma_{\text{nom}}$ the **nominal stress** computed from the elementary formula, $P/A$, using the **net** section at the discontinuity (the section with the hole or notch removed) for axial loading, unless a chart states otherwise. $K_t$ depends on **geometry and type of loading only**; it is independent of the material and of the size of the member, and it applies to **linear-elastic** behaviour.
>
> Units: dimensionless.
>
> *(Hibbeler Ch. 4; Pytel and Singer Ch. 2)*

For a plate of width $w$ and thickness $t$ with a **central circular hole** of diameter $d$, loaded in tension, the stress on the net section $\sigma_{\text{nom}}=P/[(w-d)t]$ and a standard curve fit to Peterson's chart is

$$K_t=3.00-3.14\left(\frac{d}{w}\right)+3.667\left(\frac{d}{w}\right)^2-1.527\left(\frac{d}{w}\right)^3$$

which gives 3.00 for a small hole in a wide plate and falls to about 2.1 at $d/w=0.6$.[^kt-fit]

![[3.2-09-stress-concentration-hole.png|620]]
*Fig. 9. Plate with a central hole in tension: the peak stress at the hole edge (centre, schematic), and $K_t$ against $d/w$ by the curve fit above (right, computed).*

> [!tip] Quick fact
> - $K_t$ is $\ge1$; a **small hole in a wide plate** has $K_t\approx3$, whatever the load. Reducing the hole to a narrow slot across the load raises $K_t$; a slot **along** the load lowers it.
> - $K_t$ **rises as the radius of a fillet or notch falls**: a sharp re-entrant corner has the highest $K_t$ of any feature, which is why fillet radii are specified.
> - **Ductile material, static load:** local yielding redistributes the peak stress, so $K_t$ is **usually neglected** in the strength check of a ductile member under steady load. **Brittle material** (cast iron, glass, ceramics) fails at the peak, so $K_t$ is applied even for static loads. For **fatigue** it is always applied, as the fatigue stress concentration factor $K_f=1+q(K_t-1)$ with the notch sensitivity $q$ ([[Variable Stresses and Fatigue]]).
> - The disturbance of a notch dies out about one width away (Saint-Venant, Section 1.1); a section at that distance carries the nominal stress.

> [!example] Worked Example 15. Stress at a hole in a plate (board-style problem built on Section 6)
> A steel plate 100 mm wide and 10 mm thick has a central 30 mm hole and carries a 40 kN tensile load. Find the maximum stress at the hole and the load at which a brittle plate with allowable stress 150 MPa reaches that stress.
>
> **Basis:** $K_t$ from the curve fit above on the net section; elastic behaviour.
>
> **Step 1. Nominal stress on the net section.**
>
> $\sigma_{\text{nom}}=\dfrac{P}{(w-d)t}=\dfrac{40\,000}{(100-30)\times10}=57.14\ \text{MPa}$
>
> **Step 2. Stress concentration factor.** $d/w=0.30$:
>
> $K_t=3.00-3.14(0.30)+3.667(0.30)^2-1.527(0.30)^3=3.00-0.942+0.330-0.041=2.347$
>
> **Step 3. Maximum stress.**
>
> $\sigma_{\max}=K_t\,\sigma_{\text{nom}}=2.347\times57.14=134.1\ \text{MPa}$
>
> **Step 4. Load for $\sigma_{\max}=150$ MPa.**
>
> $P=\dfrac{\sigma_{\text{allow}}(w-d)t}{K_t}=\dfrac{150\times70\times10}{2.347}=44\,744\ \text{N}$
>
> > [!success] Answer
> > $K_t=2.35$ and $\sigma_{\max}=134.1$ MPa, which is 3.35 times the gross-section stress of 40 MPa. A brittle plate with $\sigma_{\text{allow}}=150$ MPa carries 44.7 kN.

---

## 7. Elastoplastic axial deformation and residual stress

### 7.1 The elastic-perfectly plastic idealization

Real ductile metals yield and then strain-harden. For calculations beyond the elastic range it is common to idealize the stress-strain diagram as **elastic-perfectly plastic**: stress is proportional to strain up to the yield stress $\sigma_Y$, and then **remains constant at $\sigma_Y$** however large the strain *(Hibbeler Ch. 4)*. The proportional limit, elastic limit and yield point are taken as one point. The yield stress and strain-hardening are defined in [[Stress, Strain and Mechanical Properties]].

**Unloading is elastic.** When a member loaded past yield is unloaded, the stress-strain path **returns along a line parallel to the elastic line**, with slope $E$. The strain does not return to zero; the part that remains is the **permanent set** (permanent or plastic strain):

$$\varepsilon_{\text{permanent}}=\varepsilon_{\max}-\frac{\sigma_{\max}}{E}$$

![[3.2-11-elastoplastic-unloading.png|440]]
*Fig. 10. Loading to a strain beyond yield and unloading along a line parallel to the elastic line (Worked Example 17). The elastic part $\sigma_Y/E$ is recovered; the rest is permanent.*

For a **determinate** member the stress is $P/A$ at every section, so the member yields along its whole length when $P=\sigma_YA$ (the **yield load**, which is also the **plastic limit load**), and nothing more can be carried.

> [!example] Worked Example 17. Permanent set of a bar loaded beyond yield (board-style problem built on Section 7.1)
> A steel bar 2 m long, $E=200$ GPa and $\sigma_Y=250$ MPa (elastic-perfectly plastic), is stretched to a strain of 0.004 and then unloaded completely. Find the permanent elongation and the elastic recovery.
>
> **Step 1. Yield strain.** $\varepsilon_Y=\sigma_Y/E=250/200\,000=0.00125$. The strain 0.004 exceeds it, so the stress is $\sigma_Y=250$ MPa at the largest load.
>
> **Step 2. Elastic recovery.** On unloading the stress falls by 250 MPa, so the strain falls by $250/200\,000=0.00125$ and the bar shortens by $0.00125\times2000=2.5$ mm.
>
> **Step 3. Permanent set.**
>
> $\varepsilon_{\text{permanent}}=0.004-0.00125=0.00275$
>
> $\delta_{\text{permanent}}=0.00275\times2000=5.5\ \text{mm}$
>
> > [!success] Answer
> > Permanent elongation 5.5 mm; elastic recovery 2.5 mm. The maximum elongation was 8.0 mm.

### 7.2 Indeterminate member: sequence of yielding and limit load

In an indeterminate member the load does **not** make every part yield at once. The member with the largest stress yields first and **stops taking additional load** (its force stays at $\sigma_YA$), and the extra load goes to the parts still elastic. The member as a whole reaches its limit when enough parts have yielded that further deformation requires no additional load; that load is the **limit load** $P_p$ and is **larger** than the load at first yield $P_Y$.

> [!example] Worked Example 16. Bar fixed at both ends, loaded into the plastic range and unloaded (board-style problem built on Section 7.2)
> A uniform steel bar 1 m long, $A=500$ mm$^2$, $E=200$ GPa and $\sigma_Y=250$ MPa (elastic-perfectly plastic) is fixed at A and B. A load $P$ acts at C, 400 mm from A (segment AC = 400 mm, CB = 600 mm). Find the load at first yield, the limit load, the displacement of C at limit load, and the residual stresses and permanent displacement of C after the load is removed from the limit load.
>
> **Basis:** tension positive; equal $A$ and $E$ throughout; unloading is elastic and does not cause reverse yielding (checked below).
>
> **Stage 1. Elastic.** With equal $AE$ the reactions divide inversely as the segment lengths:
>
> $R_A=P\,\dfrac{600}{1000}=0.6P\ \text{(tension in AC)}\qquad R_B=0.4P\ \text{(compression in CB)}$
>
> The shorter segment AC carries the larger force and yields first, when $R_A=\sigma_YA=250\times500=125$ kN:
>
> $P_Y=\dfrac{125}{0.6}=208.3\ \text{kN}$
>
> At that load $u_C=\dfrac{\sigma_Y\,a}{E}=\dfrac{250\times400}{200\,000}=0.500\ \text{mm}$.
>
> **Stage 2. AC yielded, CB elastic.** The force in AC stays at 125 kN, so $R_B=P-125$ and CB takes all the additional load. CB reaches $\sigma_YA=125$ kN (compression) when
>
> $P_p=125+125=250\ \text{kN}$ (limit load, $=2\sigma_YA$)
>
> At that load the displacement of C is that of the elastic segment CB:
>
> $u_C=\dfrac{125\,000\times600}{500\times200\,000}=0.750\ \text{mm}$
>
> Beyond $P=250$ kN both segments yield and C moves without additional load. The limit load is $250/208.3=1.20$ times the load at first yield.
>
> **Stage 3. Unloading from 250 kN.** Unloading is the elastic response to $\Delta P=-250$ kN, found by the elastic reaction rule of Stage 1:
>
> $\Delta N_{AC}=-0.6(250)=-150\ \text{kN}\qquad\Delta N_{CB}=+0.4(250)=+100\ \text{kN}$
>
> The forces at the end of loading were $N_{AC}=+125$ kN and $N_{CB}=-125$ kN, so the **residual forces** are
>
> $N_{AC}=125-150=-25\ \text{kN}\qquad N_{CB}=-125+100=-25\ \text{kN}$
>
> $\sigma_{\text{res}}=\dfrac{-25\,000}{500}=-50\ \text{MPa}$ in **both** segments.
>
> Reverse yielding check: $|-50|<250$ MPa, so unloading is elastic. The residual forces are equal, as required with no external load at C.
>
> **Permanent displacement of C.** The elastic recovery of C is $150\,000\times400/(500\times200\,000)=0.600$ mm (AC), so
>
> $u_{C,\text{res}}=0.750-0.600=0.150\ \text{mm}$
>
> Check from CB: its elastic change on unloading is $100\,000\times600/(500\times200\,000)=0.600$ mm, the same 0.600 mm recovery of C.
>
> > [!success] Answer
> > $P_Y=208.3$ kN; limit load $P_p=250$ kN with $u_C=0.75$ mm; after unloading from $P_p$ the bar carries a residual compressive stress of **50 MPa in both segments** and C is displaced **0.15 mm** towards B.

![[3.2-10-elastoplastic-load-deflection.png|620]]
*Fig. 11. Load against displacement of C in Worked Example 16: elastic up to 208.3 kN, a reduced slope while AC yields, a plateau at the 250 kN limit load, and unloading parallel to the elastic line to a permanent displacement of 0.15 mm.*

### 7.3 Residual stress

> [!info] Residual stress
> **Residual stresses** are the stresses that remain in a member after all external loads are removed. They are produced when part of a member yields while the rest remains elastic, so that the elastic part cannot return to its original shape and holds the yielded part in a stressed state. They are **self-equilibrated**: with no external load, the residual forces satisfy equilibrium among themselves.
>
> The residual stress is found by **superposition**: the stress at the end of the plastic loading plus the **elastic** stress change on unloading, calculated as if the member were elastic throughout (Worked Example 16, Stage 3).
>
> *(Hibbeler Ch. 4)*

> [!tip] Quick fact
> - Residual stresses occur only if **plastic action took place**; in an elastic member unloading returns all stresses to zero.
> - **Overloading a member once into the plastic range** can leave beneficial compressive residual stress where the next service load is tensile (shot peening and autofrettage of cylinders exploit this; outside the sources of this pack), but tensile residual stress at a notch is detrimental to fatigue life.
> - The unloading line is **parallel to the elastic line**, so the elastic recovery equals the elastic stress change divided by $E$, whatever the plastic strain.
> - **Limit load against yield load.** For a determinate member $P_p=P_Y$. For an indeterminate member $P_p>P_Y$ because the load re-distributes after first yield; the margin is the **reserve of strength** that plastic design uses.

---

## 8. Self-checks

> [!question]- 1. Two bars, one steel and one aluminium, have equal length and equal cross-sectional area and are loaded in parallel between rigid end plates. Which carries more load and which has the larger stress?
> > [!success]- Answer
> > Both elongate equally, so strains are equal and $\sigma=E\varepsilon$ makes the **stress proportional to $E$**. The steel ($E\approx200$ GPa) has about 2.9 times the stress of the aluminium ($E\approx70$ GPa) and, with equal area, carries 2.9 times the load. Load sharing is in proportion to $AE$.

> [!question]- 2. A steel rod between two rigid walls is heated. A designer proposes doubling its length "to reduce the thermal stress". Does it help? What does help?
> > [!success]- Answer
> > No. For full restraint $\sigma=E\alpha\Delta T$, independent of length and of area. Stress falls only by changing $E$, $\alpha$ or $\Delta T$, or by **allowing movement**: a gap, an expansion joint or a yielding support, since the stress depends on the restrained part of the expansion, $(\alpha\Delta TL-\Delta)/L$.

> [!question]- 3. An aluminium rod is fixed in a steel tube of the same length and the pair is heated. Which is in tension? Which is in compression? What if the pair is cooled?
> > [!success]- Answer
> > On heating, aluminium ($\alpha\approx23\times10^{-6}$) wants to grow more than steel ($\alpha\approx12\times10^{-6}$) and is held back by the steel: aluminium is in **compression**, the steel tube in **tension**. On cooling, aluminium wants to shrink more, so aluminium is in **tension** and steel in compression. The force is the same in both members.

> [!question]- 4. A prismatic bar hangs from a ceiling and carries only its own weight $W$. The same material is cut into a cone of the same length and base hung from the base. Compare the elongations and the maximum stresses.
> > [!success]- Answer
> > Prismatic bar: $\delta=\gamma L^2/2E$ and $\sigma_{\max}=\gamma L$ at the support. Cone: $\delta=\gamma L^2/6E$, one third as much, and $\sigma_{\max}=\gamma L/3$ at the support (the cone's volume and weight are one third of the cylinder on the same base, with the same support area).

> [!question]- 5. A bar is loaded into the plastic range and unloaded. A student says the bar returns to its original length because "the load is zero". What is wrong, and what is the unloading slope?
> > [!success]- Answer
> > Plastic strain is permanent. Unloading follows a line of slope $E$ **parallel to the elastic line** from the point reached, and the strain it ends at, $\varepsilon_{\max}-\sigma_{\max}/E$, is the permanent set. In an indeterminate member part of the structure stays stressed (residual stress) even at zero load.

> [!question]- 6. A ductile steel plate with a hole carries a steady tension. Should the stress concentration factor be applied? What if the plate is cast iron? What if the load is fatigue?
> > [!success]- Answer
> > Ductile and static: usually **not** applied, because local yielding redistributes the peak and the net-section stress $P/A_{\text{net}}$ governs. Cast iron (brittle) and static: **apply $K_t$**, since there is no yielding to relieve it. Fatigue: apply it in the form $K_f=1+q(K_t-1)$, whatever the material.

> [!question]- 7. Why is a gap problem solved by first asking whether the gap closes? Give the numerical test.
> > [!success]- Answer
> > No restraining force exists until the member touches the support. Compare the free deformation with the gap: $\alpha\Delta T L$ against $\Delta$ (or the elastic elongation from the load against $\Delta$). If the free deformation is smaller, the stress is zero; if larger, only the **excess** is restrained and produces stress through $E\cdot\text{excess}/L$.

> [!question]- 8. In the force method, Worked Example 8 removes support B. Could support A be removed instead? Would the answer change?
> > [!success]- Answer
> > Yes it could, and the answer would not change. The choice of redundant is arbitrary; the compatibility condition changes ($u_A=0$ instead of $u_B=0$) but the unique solution of the equilibrium and compatibility equations is the same ($R_A=71.43$ kN, $R_B=28.57$ kN).

---

## Board-Exam Solving Guide (Under 3 Minutes)

The board problems on this topic are mixtures of SI and English units (MPa, kN, mm; psi, ksi, lb, in.) and fall into a few recurring types. Every one begins with the same two questions: **which members share the deformation**, and **is anything prevented from moving**.

### Pattern 1. Elongation of a rod, wire or stepped bar

**Spot it:** "find the elongation / the shortening / the displacement of the end" with $P$, $L$, $d$ or $A$, and $E$; also the reverse, "find the load for a maximum elongation of 1 mm".

**3-Minute Steps:**
1. Convert to one system: N, mm, MPa (so $E=200\,000$ N/mm$^2$), or lb, in., psi ($E=30\times10^{6}$ psi).
2. Cut at every load and area change; write $N_i$ for each segment with its sign.
3. $\delta=\sum N_iL_i/(A_iE_i)$; for the reverse problem, solve $\delta=PL/AE$ for $P$ or $A$ and **round the diameter up**.
4. $A=\pi d^2/4$; for a tube $\pi(d_o^2-d_i^2)/4$.

**Traps and conventions:** $E$ for steel is **200, 207 or 210 GPa** depending on the source ($29$ or $30\times10^{6}$ psi); use the value stated. kN with m$^2$ and GPa gives m, kN with mm$^2$ and GPa gives a factor of 1000 error. An elongation "per metre of length" is $PL/AE$ with $L=1$ m.

**Sanity check:** steel at 100 MPa strains by $5\times10^{-4}$ (0.5 mm per metre).

### Pattern 2. Size a rod for stress and elongation

**Spot it:** "determine the minimum diameter / area so that the stress does not exceed ... and the elongation does not exceed ...".

**3-Minute Steps:**
1. $A_\sigma=P/\sigma_{\text{allow}}$.
2. $A_\delta=PL/(E\delta_{\text{allow}})$.
3. Take the **larger**; $d=\sqrt{4A/\pi}$.
4. Add the weight of a long hanging wire if the problem says not to neglect it: $\delta=PL/AE+WL/2AE$.

**Traps and conventions:** the pair of requirements always yields two numbers; quoting the first one is the standard wrong answer. Hollow tube by one-tenth wall: the area is $0.2827D^2$ for $t=D/10$.

**Sanity check:** long lightly stressed members are governed by elongation.

### Pattern 3. Hanging bar, own weight, cone and taper

**Spot it:** "hanging", "own weight", "weight of the cable", "conical", "tapered".

**3-Minute Steps:**
1. $W=\gamma AL$; the extra elongation is $WL/(2AE)$, half the weight at the end.
2. Cone from its base: $\delta=\gamma L^2/6E$ (one third of the prismatic bar).
3. Taper round rod under load: $\delta=4PL/(\pi Ed_1d_2)$.
4. If the strain varies linearly from $\varepsilon_0$ at the top to zero at the bottom: $\delta=\varepsilon_0L/2$.

**Traps and conventions:** $\gamma$ in kN/m$^3$ with $L$ in m gives kN/m$^2$; convert before dividing by $E$ in MPa. A prismatic bar of length $L$ and the same bar with the load at mid-length are different problems.

**Sanity check:** the own-weight elongation is always less than the elongation from a load equal to the full weight.

### Pattern 4. Load sharing in parallel members (compound bar, bolt and sleeve, nut tightened on tube)

**Spot it:** "two materials", "tube and rod", "concrete and steel", "compound bar", "nut tightened".

**3-Minute Steps:**
1. $P=P_1+P_2$ and $\delta_1=\delta_2$ (equal strain).
2. $P_1=P\,A_1E_1/(A_1E_1+A_2E_2)$; $\sigma_1/E_1=\sigma_2/E_2$.
3. $\delta=PL/(A_1E_1+A_2E_2)$.
4. For a tightened assembly (no external load): $P_{\text{rod}}=P_{\text{tube}}$, opposite signs.

**Traps and conventions:** the share is by $AE$, not by area. A pin through both members has **two** shear planes.

**Sanity check:** the stiffer material carries the larger stress, in the ratio of the $E$'s.

### Pattern 5. Statically indeterminate members: fixed at both ends, load at an intermediate point, or rigid bar on rods

**Spot it:** "fixed at both ends", "rigidly attached", "rigid bar", "find the reactions".

**3-Minute Steps:**
1. Equilibrium (one equation for an axial bar; moments about the pin for a rigid bar).
2. Compatibility: total elongation zero (fixed ends); $\delta_2/\delta_1=x_2/x_1$ (rigid bar).
3. Substitute $\delta=PL/AE$; solve for the redundant.
4. Check: $R_A+R_B=P$ (bar) or the rod elongations are in proportion to their distances.

**Traps and conventions:** the shorter segment of a uniform bar carries the larger force, $R_A=Pb/L$. A rigid bar's rods may carry more total force than the applied load, with the pin reaction in the opposite direction.

**Sanity check:** the forces in the two segments of a bar fixed at both ends are opposite in sign (one tension, one compression) when the load is applied at an intermediate point.

### Pattern 6. Thermal stress: restrained bar, rails with a gap, composite bar, tyre

**Spot it:** "temperature rise", "prevented from expanding", "rigid walls", "rails", "clearance", "composite", "shrunk on".

**3-Minute Steps:**
1. Free expansion $\delta_T=\alpha\Delta TL$.
2. Fully restrained: $\sigma=E\alpha\Delta T$, $F=AE\alpha\Delta T$. With a gap: $\sigma=E(\alpha\Delta TL-\Delta)/L$ if positive, else zero.
3. Series members between rigid walls: $P\sum L_i/A_iE_i=\sum\alpha_iL_i\Delta T-\Delta$.
4. Parallel members: $P=(\alpha_1-\alpha_2)\Delta T/(1/A_1E_1+1/A_2E_2)$; the larger-$\alpha$ member is in compression on heating.
5. Tyre: $\sigma=E(D-d)/d$, $\Delta T=(D-d)/(\alpha d)$.

**Traps and conventions:** $\alpha$ per $^\circ$F is $\alpha$ per $^\circ$C divided by 1.8, and a Fahrenheit $\Delta T$ times a per-Celsius $\alpha$ is a factor-of-1.8 error. The temperature at which rails "just touch" uses $\Delta T=\Delta/(\alpha L)$ and the **stress at the final temperature** is a second step. Use **temperature change**, not temperature. Check the gap first.

**Sanity check:** 2.3 MPa per $^\circ$C (steel, $E\alpha$) or 195 psi per $^\circ$F.

### Pattern 7. Stress concentration and plastic action

**Spot it:** "hole", "fillet", "stress concentration factor $K_t$ = ...", "elastic-perfectly plastic", "yield", "unloaded", "permanent".

**3-Minute Steps:**
1. $\sigma_{\text{nom}}=P/A_{\text{net}}$; $\sigma_{\max}=K_t\sigma_{\text{nom}}$ (only if the problem or material calls for it).
2. Determinate member: yields at $P_Y=\sigma_YA$.
3. Indeterminate member: find the first member to yield, hold its force at $\sigma_YA$, find the load at which the next yields (limit load); unloading is elastic, slope $E$.
4. Residual stress = stress at maximum load plus the **elastic** stress change on unloading.

**Traps and conventions:** the net section, not the gross, for a hole (check what $\sigma_{\text{nom}}$ the chart uses); unloading line is parallel to the elastic line.

**Sanity check:** the limit load of an indeterminate member is at least the first-yield load; residual forces must satisfy equilibrium with zero external load.

---

## Appendix A. Formula sheet

**Axial stress and deformation**

| Quantity | Relation | Notes |
|---|---|---|
| Normal stress | $\sigma=N/A$ | $N$ internal force, tension +; uniform away from loads |
| Prismatic bar | $\delta=PL/AE$ | $AE$ axial rigidity; $k=AE/L$ stiffness |
| Stepped bar | $\delta=\sum N_iL_i/A_iE_i$ | one term per segment |
| General | $\delta=\int N(x)\,dx/[A(x)E(x)]$ | varying force or section |
| Hanging bar, own weight | $\delta=PL/AE+\gamma L^2/2E$ | $W=\gamma AL$; $\sigma_{\max}=(P+W)/A$ at support |
| Cone from base, own weight | $\delta=\gamma L^2/6E$ | one third of prismatic |
| Tapered round rod | $\delta=4PL/(\pi Ed_1d_2)$ | linear taper, end load |
| Tapered flat bar | $\delta=\dfrac{PL}{Et(b_2-b_1)}\ln\dfrac{b_2}{b_1}$ | constant thickness $t$ |
| Design | $A\ge\max\{P/\sigma_{\text{allow}},\ PL/E\delta_{\text{allow}}\}$ | |

**Parallel members and indeterminate bars**

| Quantity | Relation |
|---|---|
| Parallel load sharing | $P_1=P\,A_1E_1/(A_1E_1+A_2E_2)$ |
| Equal strain | $\sigma_1/E_1=\sigma_2/E_2$; modular ratio $E_1/E_2$ |
| Parallel rigidity | $\delta=PL/\sum A_iE_i$ |
| Fixed-fixed, equal $AE$, load at C | $R_A=Pb/L,\ R_B=Pa/L$ |
| Force method | $\delta_{\text{load}}+\delta_{\text{redundant}}=\delta_{\text{support}}$ |
| Displacement method | $u=P/\sum k_i$, $F_i=k_iu$, $k_i=A_iE_i/L_i$ |
| Rigid bar | $\delta_i/x_i=\text{constant}$ (rotation about the pin) |

**Thermal**

| Quantity | Relation |
|---|---|
| Free elongation | $\delta_T=\alpha\Delta TL$ |
| Load plus temperature | $\delta=PL/AE+\alpha\Delta TL$ |
| Fully restrained | $\sigma=E\alpha\Delta T$; $F=AE\alpha\Delta T$ |
| With gap $\Delta$ | $\sigma=E(\alpha\Delta TL-\Delta)/L$ |
| Series, rigid walls | $P\sum L_i/A_iE_i=\sum\alpha_iL_i\Delta T-\Delta$ |
| Parallel composite | $P=(\alpha_1-\alpha_2)\Delta T/(1/A_1E_1+1/A_2E_2)$ |
| Thin tyre shrunk on wheel | $\sigma=E(D-d)/d$; $\Delta T=(D-d)/(\alpha d)$ |
| Unit conversion | $\alpha_{/^\circ\text{F}}=\alpha_{/^\circ\text{C}}/1.8$ |

**Stress concentration and plasticity**

| Quantity | Relation |
|---|---|
| Stress concentration | $K_t=\sigma_{\max}/\sigma_{\text{nom}}$; plate with central hole $K_t=3.00-3.14\frac{d}{w}+3.667\left(\frac{d}{w}\right)^2-1.527\left(\frac{d}{w}\right)^3$, $\sigma_{\text{nom}}=P/[(w-d)t]$ |
| Fatigue factor | $K_f=1+q(K_t-1)$ |
| Yield load | $P_Y=\sigma_YA$ |
| Permanent set | $\varepsilon_p=\varepsilon_{\max}-\sigma_{\max}/E$ |
| Residual stress | $\sigma_{\text{res}}=\sigma_{\text{loaded}}+\Delta\sigma_{\text{elastic unloading}}$ |

---

## Appendix B. Board traps

1. **Own weight is half a weight at the tip.** $\delta_W=WL/2AE$, not $WL/AE$; the factor 2 is the commonest omission.
2. **Strength and stiffness give two areas.** The required area is the larger; a problem asking only for "minimum diameter to limit the elongation" may have a stress requirement hidden in a later part.
3. **Unit mixing in $\delta=PL/AE$.** N with mm and MPa gives mm; kN with m and GPa needs $A$ in m$^2$. A result of the order of $10^{-3}$ of the expected means a missed factor of 1000.
4. **$E$ varies by source.** 200 GPa (rounded), 207 GPa and 210 GPa are all used for steel; Khurmi uses 210. Use the problem's stated value.
5. **A rigid-bar problem is a ratio-of-elongations problem.** Elongations scale with distance from the pivot; forces do not.
6. **The shorter segment of a fixed-fixed bar carries the larger reaction** when the sections are equal; with unequal sections the stiffness $AE/L$ decides.
7. **Gap before stress.** Free thermal growth below the gap gives zero stress.
8. **Thermal stress is independent of length and area** ($E\alpha\Delta T$); the thermal force depends on area.
9. **$\alpha$ in per $^\circ$F against per $^\circ$C.** A factor of 1.8; and $\Delta T$ must be a change, not a temperature.
10. **Material with the higher $\alpha$ goes into compression on heating** in a restrained parallel assembly and into tension on cooling.
11. **A pin through a bar and a tube is in double shear.** The shear area is twice the cross-section of the pin.
12. **Net section for a hole.** Whether $K_t$ multiplies $P/A_{\text{net}}$ or $P/A_{\text{gross}}$ depends on the chart; Peterson's central-hole chart is on the net section, and a chart on the gross section gives a different, larger $K_t$.
13. **Plastic unloading is elastic.** The line is parallel to the loading line; the strain left at zero stress is the permanent set.
14. **Limit load exceeds first-yield load only for indeterminate members**; for a determinate bar they are equal.
15. **Superposition fails after yield.** Residual stress is built by superposing an elastic unloading on the plastic state, which is valid, but the plastic loading itself cannot be superposed.

---

## Appendix C. Source index

**Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 4 (printed pages; PDF page = printed page + 13)**

| Printed pages | Content | Used in |
|---|---|---|
| 88-90 | Tensile stress and strain; Young's modulus; $\delta=Pl/AE$ | 1, 2.1 |
| 92-93 | Example 4.5, piston rod | Worked Example 1 |
| 102-103 | 4.15 Stresses in composite bars | 3.2 |
| 103-104 | Example 4.11 | Worked Example 6 |
| 104-105 | Example 4.12 | Worked Example 7 |
| 105-106 | 4.16 Thermal stresses; shrink-on tyre | 5.1, 5.2, 5.5 |
| 106-107 | Example 4.13 | Worked Example 14 |
| 107-109 | Example 4.14 | Worked Example 12 |
| 109-111 | Example 4.15 | Worked Example 13 |
| 93-101, 112-120 | Shear and bearing stress, factor of safety, impact and other topics of the chapter | not used here (see [[Stress, Strain and Mechanical Properties]]) |

**Hibbeler, *Mechanics of Materials*, Chapter 4, Axial Load.** Saint-Venant's principle, elastic deformation of an axially loaded member, superposition, statically indeterminate members (force and compatibility methods), thermal stress, stress concentration, inelastic axial deformation and residual stress: used in Sections 1.1, 3, 4, 5, 6 and 7. The chapter is cited by chapter only; page and equation numbers were not checked against the book.

**Pytel and Singer, *Strength of Materials*, Chapter 2, Simple Strains.** Axial deformation, indeterminate members and thermal stress: used in Sections 2 to 5. Cited by chapter only; page numbers were not checked.

**Not drawn from a source.** Worked Examples 2, 3, 4, 5, 8, 9, 10, 11, 15, 16 and 17 are board-style problems built on the relations of the section they sit in; their numbers are the pack's own and were recomputed in Python.

[^khurmi-412]: Khurmi's solution rounds the area ratios to 0.41 and 0.32 and reaches 9.43 MPa. With the unrounded ratios $A_s/A_{c1}=0.4086$ and $A_s/A_{c2}=0.3164$ (and $A_c=804.2$ mm$^2$, not the printed 804.4 mm$^2$) the same equation gives 9.466 MPa, a difference of 0.4 %. *(Khurmi pp. 104-105)*

[^khurmi-414]: Khurmi rounds the free contraction of each bar to 0.12 mm, so the total is 0.24 mm instead of 0.23868 mm, which makes the force 24 706 N instead of 24 571 N and the printed stresses 12.58 and 50.33 MPa instead of 12.51 and 50.06 MPa (0.5 % high); part (b) prints 7.34 and 29.36 MPa against 7.27 and 29.08 MPa (1 % high). The pack uses the unrounded contraction. *(Khurmi pp. 107-109)*

[^rail-gap]: Rail problems differ in whether the stated gap is the clearance one rail's expansion must close or is shared between two adjacent rails. The pack reads the gap as the clearance that one rail's free expansion must close, the usual board reading; if a problem states that two rails each expand toward the gap, the free expansion is that of both together.

[^kt-fit]: The cubic is the usual curve fit to Peterson's chart for a central circular hole in a plate in tension, with $K_t$ based on the **net** section. The coefficients are quoted from the standard fit (Peterson; reproduced in Shigley's appendix) and were not checked against the chart itself in the preparation of this pack. A chart based on the gross section gives $K_{tg}=K_t(1-d/w)$ and so a smaller value.
