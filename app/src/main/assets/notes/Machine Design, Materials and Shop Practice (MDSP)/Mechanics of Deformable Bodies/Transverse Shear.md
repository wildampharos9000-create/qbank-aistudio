---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Beams & bending"
subtopic:
  - Shear in beams
concepts:
  - shear formula tau = VQ/(It)
  - first moment of area Q
  - shear stress distribution in rectangular, circular, I and T sections
  - maximum to average shear stress ratios 3/2 and 4/3
  - shear in webs and flanges
  - shear flow q = VQ/I in built-up members
  - nail, bolt and weld spacing
  - shear flow in thin-walled open sections
  - shear center
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 5, Art. 5.16 Shear Stresses in Beams, pp. 172-175 (Example 5.27)"
  - "Hibbeler, Mechanics of Materials, Ch. 7 Transverse Shear (shear formula, shear in beams, shear flow in built-up members, shear flow in thin-walled members, shear center)"
  - "Pytel and Singer, Strength of Materials, Ch. 5 Stresses in Beams (horizontal shearing stress, spacing of rivets or bolts in built-up beams)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - transverse-shear
  - shear-flow
  - shear-center
semester: 3rd Year - 1st Semester
needs:
  - "[[Bending]]"
---

# Transverse Shear

> [!abstract] Overview
> - **Section 1:** why a beam carrying a shear force $V$ develops shear stress on horizontal planes, and the derivation of the shear formula $\tau=VQ/(It)$ with the first moment $Q$.
> - **Section 2:** the shear stress distribution in a rectangular section (parabola, $\tau_{\max}=1.5\,V/A$) and a solid circular section ($\tau_{\max}=4V/3A$), with the thin tube.
> - **Section 3:** the I-section and T-section, the jump in stress at the web-flange junction, why the web carries almost all of $V$, and the validity limits of the formula.
> - **Section 4:** shear flow $q=VQ/I$ in built-up members, and the spacing of nails, bolts, rivets, glue and welds.
> - **Section 5:** shear flow in thin-walled open sections (flanges and web of a channel) and the shear center.
> - **Section 6:** strength design where shear governs (short and timber beams).
> - **Worked examples:** eight, one of them Khurmi and Gupta's own (Example 5.27), every number recomputed in Python.

**Sources.** S. Khurmi and J. K. Gupta, *A Textbook of Machine Design*, Chapter 5, *Torsional and Bending Stresses in Machine Parts*, Art. 5.16, cited *(Khurmi p. n)* with the printed page. Hibbeler, *Mechanics of Materials*, Chapter 7, *Transverse Shear*, and Pytel and Singer, *Strength of Materials*, Chapter 5, supply the derivation, built-up members and shear center that Khurmi omits; they are cited by chapter only. The other worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 to 3 give the stress at a point: read Section 1 for the formula and the meaning of $Q$, which every later section reuses. Section 4 turns the same formula into a force per unit length, which is what a fastener resists. Section 5 is a short account of an open thin-walled section and is descriptive, with one calculation. The shear stress is small beside the bending stress in a long beam (Section 6 says when it is not).

**Assumed background.** Shear force and bending moment diagrams ([[Internal Forces, Beams, and Cables|Statics of Rigid Bodies, internal forces and beams]]), the centroid and the moment of inertia ([[Centroids, Center of Gravity, and Moments of Inertia]]), the flexure formula $\sigma=My/I$ ([[Bending]]) and shear stress and shear strain ([[Stress, Strain and Mechanical Properties]]). Single and double shear of pins and rivets is in [[Stress, Strain and Mechanical Properties]] and [[Axial Loading]]; the shear stress of a twisted shaft is [[Torsion]]; the state of stress at a point in the web, where bending and shear act together, is [[Stress and Strain Transformation]]; the deflection added by shear is mentioned in [[Deflection of Beams]]. Shafts and keys, where the shear formula reappears, are [[Shaft Design]] and [[Keys and Couplings]]. The course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

---

## 1. Shear stress in a beam

A beam carrying transverse loads has, at each section, a bending moment $M$ and a shear force $V$. The bending moment produces the normal stress $\sigma=My/I$ ([[Bending]]). The shear force $V$ is the resultant of **shear stresses on the cross-section**, and the problem here is how those stresses are distributed.

### 1.1 Why horizontal planes carry shear

Stack several loose planks on two supports and load them at midspan. Each plank bends by itself and the planks **slide over one another**, the ends stepping out unevenly. Glue or nail the planks together and the sliding is resisted: the fasteners carry a force along the interface. In a solid beam the same sliding is resisted by shear stress on every horizontal plane. The tendency is the same whether or not the beam is built up.

The shear stress on a **vertical** cross-section and the shear stress on a **horizontal** plane at the same point are equal, because the shear stresses on perpendicular faces of an element are equal in magnitude (**complementary shear**). The horizontal shear $\tau$ at a point is therefore also the vertical shear stress of the section at that point.

> [!tip] Quick fact
> - Shear stress in a beam acts on **vertical sections and on horizontal planes** at once, with the same value at a point; the loose-plank picture is the way to remember it.
> - It is zero at the top and bottom surfaces, where the faces are free and no shear can act, and is largest at the neutral axis for the usual solid and I-sections. At the neutral axis the bending stress is zero, so a point there is in **pure shear**.
> - Timber is weak along the grain, so a wooden beam is the member that splits horizontally; steel beams rarely fail in shear.

### 1.2 Derivation of the shear formula

Take a beam in which $V$ and $M$ vary from section to section, with $dM/dx=V$. Cut out a slice of length $dx$ and then cut that slice horizontally at a distance $y$ from the neutral axis, keeping the part of the section **above the cut** (Fig. 1).

![[3.5-01-shear-element-derivation.png|600]]
*Fig. 1. Slice of length $dx$ cut at height $y$. The difference of the end forces on the upper part is balanced by the shear on the cut face. Derivation after Hibbeler Ch. 7.*

The normal force on the left face of the upper part is $F_1=\int (M y'/I)\,dA'$ and on the right face $F_2=\int ((M+dM) y'/I)\,dA'$, integrated over the area $A'$ above the cut. Their difference is

$$dF=F_2-F_1=\frac{dM}{I}\int y'\,dA'=\frac{dM}{I}\,Q$$

where $Q=\int_{A'} y'\,dA'$ is the first moment of $A'$ about the neutral axis. Equilibrium of the upper part requires a shear force on the cut face of width $t$ and length $dx$, equal to $\tau\,t\,dx$. Setting $\tau t\,dx=dM\,Q/I$ and $dM=V\,dx$:

> [!info] Shear formula
> $$\tau=\frac{VQ}{It}$$
>
> $V$ is the **shear force at the section** (internal), $I$ the moment of inertia of the **whole section** about the neutral axis, $t$ the **width of the section at the level where $\tau$ is wanted** (the length of the cut), and $Q$ the first moment, about the neutral axis, of the part of the area **on one side of the cut**.
>
> Units: $V$ in N, $Q$ in mm$^3$, $I$ in mm$^4$, $t$ in mm give $\tau$ in MPa; in lb and in. the result is psi.
>
> *(Khurmi pp. 172-173 in the form $\tau=F A\bar y/Ib$; Hibbeler Ch. 7; Pytel and Singer Ch. 5)*

Khurmi writes the formula $\tau=\dfrac{F}{Ib}A\bar y$ with $A$ the area above the level considered and $\bar y$ the distance of its centroid from the neutral axis *(Khurmi pp. 172-173)*; $A\bar y$ is the same quantity as $Q$.

### 1.3 The first moment Q

> [!info] First moment of area Q
> $Q$ is the **first moment of the part of the cross-section lying beyond the level where the stress is wanted**, taken about the neutral axis:
> $$Q=A'\,\bar y'$$
> $A'$ is the area beyond the cut and $\bar y'$ the distance from the neutral axis to the centroid of $A'$. Units: mm$^3$ or in.$^3$.
>
> *(Hibbeler Ch. 7)*

Three rules make $Q$ reliable:

1. $Q$ is for the **area on one side of the cut, either side**. The areas above and below the neutral axis give the same $Q$ at the neutral axis because the whole-section first moment about the centroid is zero. Choose the side with the simpler shape.
2. $Q$ is **zero** at the top and bottom edges (no area beyond the cut) and **largest at the neutral axis**, so the neutral axis is where $\tau$ peaks unless $t$ changes sharply.
3. $t$ is the width **at the cut**. If the width changes at the cut (the web-flange junction), $\tau$ is calculated twice, once with each width, and the two answers differ by the ratio of the widths (Section 3).

> [!warning] Trap
> $Q$ is not the moment of inertia, and $I$ in $VQ/It$ is that of the **entire** section, not only of the part beyond the cut. Using the part's own $I$, or the area times the distance from the cut instead of from the neutral axis, are the two usual slips.

### 1.4 Assumptions

The formula assumes that the beam is straight and linearly elastic, that plane sections remain plane in bending (the flexure formula holds), that $\tau$ is **uniform across the width $t$** of the cut, and that the section changes slowly along the beam. The shear stress then obtained agrees with the exact elasticity solution closely for a section that is **deep compared with its width** (a rectangle with $h\ge 2b$, an I-beam web). It is less accurate in a wide short section and near the tips of flanges, which Section 3 notes.

---

## 2. Rectangular and circular sections

### 2.1 Rectangular section

For a rectangle $b\times h$, $I=bh^3/12$. At a distance $y$ above the neutral axis the part beyond the cut is a rectangle of width $b$ and height $h/2-y$, whose centroid is $(h/2+y)/2$ from the neutral axis, so

$$Q=b\left(\frac h2-y\right)\frac{h/2+y}{2}=\frac b2\left(\frac{h^2}{4}-y^2\right)$$

and with $t=b$,

$$\tau=\frac{V}{2I}\left(\frac{h^2}{4}-y^2\right)$$

The distribution is a **parabola** that is zero at $y=\pm h/2$ and has its maximum at $y=0$:

$$\tau_{\max}=\frac{Vh^2}{8I}=\frac{3V}{2bh}=\frac32\,\tau_{\text{avg}},\qquad \tau_{\text{avg}}=\frac VA$$

*(Khurmi p. 173; Hibbeler Ch. 7)*

![[3.5-02-rectangular-shear-distribution.png|600]]
*Fig. 2. Parabolic shear stress in a 100 x 200 mm section carrying 60 kN. Computed from $\tau=V(h^2/4-y^2)/2I$.*

> [!tip] Quick fact
> - Rectangle: $\tau_{\max}=\tfrac32 V/A$ at the neutral axis; **distribution parabolic**; zero at the top and bottom edges.
> - The shear stress equals the average $V/A$ at $y=\pm h/(2\sqrt3)=\pm0.289h$.
> - The shear stress at half the half-depth ($y=h/4$) is $\tfrac{3}{4}$ of the maximum, not one half.
> - Doubling the depth at the same $V$ and width halves $\tau_{\max}$; the stress is not a function of the span.

> [!example] Worked Example 1. Shear stress at several depths of a rectangular beam
> A rectangular beam, $b=100$ mm and $h=200$ mm, carries a shear force $V=60$ kN. Find $\tau$ at the neutral axis and at 25, 50 and 75 mm above it, and the ratio of the maximum to the average.
>
> **Basis:** formula of Section 2.1; elastic; $t=b=100$ mm at every level.
>
> **Step 1. Section properties.**
>
> $I=\dfrac{100(200)^3}{12}=66.667\times10^{6}\ \text{mm}^4$, $A=100\times200=20\,000\ \text{mm}^2$
>
> **Step 2. First moment and stress at each level**, $Q=b(h/2-y)(h/2+y)/2$ and $\tau=VQ/(It)$.
>
> | $y$ (mm) | $Q$ (mm$^3$) | $\tau$ (MPa) |
> |---|---|---|
> | 0 | 500 000 | **4.500** |
> | 25 | 468 750 | 4.219 |
> | 50 | 375 000 | 3.375 |
> | 75 | 218 750 | 1.969 |
> | 100 | 0 | 0 |
>
> Check at the neutral axis: $\tau=\dfrac{60\,000\times500\,000}{66.667\times10^{6}\times100}=4.50$ MPa.
>
> **Step 3. Ratio.** $\tau_{\text{avg}}=60\,000/20\,000=3.00$ MPa, $\tau_{\max}/\tau_{\text{avg}}=4.5/3.0=1.5$.
>
> > [!success] Answer
> > $\tau=4.50,\ 4.22,\ 3.38,\ 1.97$ MPa at $y=0,25,50,75$ mm; $\tau_{\max}=4.50$ MPa $=1.5\,\tau_{\text{avg}}$.

### 2.2 Solid circular section

For a circle of diameter $d$ the width of the cut at distance $y$ is the chord $t=2\sqrt{r^2-y^2}$, and the first moment of the circular segment beyond the cut is $Q=\tfrac23\,(r^2-y^2)^{3/2}$. With $I=\pi d^4/64$,

$$\tau=\frac{V\,\tfrac23(r^2-y^2)^{3/2}}{I\cdot2\sqrt{r^2-y^2}}=\frac{V}{3I}\left(r^2-y^2\right)=\frac{16V}{3\pi d^4}\left(d^2-4y^2\right)$$

$\tau$ is again **parabolic in $y$** and largest at the neutral axis, $y=0$, where $Q=d^3/12$ and $t=d$:

$$\tau_{\max}=\frac{V(d^3/12)}{(\pi d^4/64)\,d}=\frac{16V}{3\pi d^2}=\frac43\,\frac{V}{\pi d^2/4}=\frac43\,\tau_{\text{avg}}$$

*(Khurmi p. 173; Hibbeler Ch. 7)*

![[3.5-03-circular-shear-distribution.png|600]]
*Fig. 3. Chord $t$ and the segment beyond it (left); shear stress for $d=80$ mm and $V=40$ kN (right). Computed from $\tau=VQ/It$.*

> [!tip] Quick fact
> - Solid circle: $\tau_{\max}=\dfrac43\dfrac{V}{A}=\dfrac{16V}{3\pi d^2}$ at the neutral axis. Ratio max/average $=4/3$; average/max $=3/4$.
> - Rectangle 3/2, circle 4/3: the circle's ratio is lower because its width shrinks away from the neutral axis and less area sits far from it.
> - The exact solution for a circle gives a stress that is not uniform across the chord; the formula's 4/3 is the board value.

> [!example] Worked Example 2. Solid shaft in transverse shear and a thin tube
> (a) A solid round bar, $d=80$ mm, carries a transverse shear force $V=40$ kN. Find the maximum shear stress. (b) A thin tube, outside diameter 100 mm and wall 5 mm, carries $V=30$ kN. Find the maximum shear stress.
>
> **Basis:** formula of Section 2.2; part (b) by the full formula and by the thin-wall approximation $2V/A$.
>
> **Step 1. (a) Solid bar.**
>
> $A=\dfrac{\pi}{4}(80)^2=5026.5\ \text{mm}^2$, $I=\dfrac{\pi(80)^4}{64}=2.0106\times10^{6}\ \text{mm}^4$, $Q=\dfrac{d^3}{12}=42\,667\ \text{mm}^3$
>
> $\tau_{\max}=\dfrac{40\,000\times42\,667}{2.0106\times10^{6}\times80}=10.61\ \text{MPa}$
>
> Check: $\tau_{\text{avg}}=40\,000/5026.5=7.96$ MPa and $\tfrac43(7.96)=10.61$ MPa.
>
> **Step 2. (b) Thin tube.** $d_o=100$, $d_i=90$ mm.
>
> $A=\dfrac{\pi}{4}(100^2-90^2)=1492.3\ \text{mm}^2$, $I=\dfrac{\pi}{64}(100^4-90^4)=1.6881\times10^{6}\ \text{mm}^4$, $Q=\dfrac{d_o^3-d_i^3}{12}=22\,583\ \text{mm}^3$, $t=2(5)=10$ mm
>
> $\tau_{\max}=\dfrac{30\,000\times22\,583}{1.6881\times10^{6}\times10}=40.13\ \text{MPa}$
>
> Thin-wall approximation: $\tau_{\max}\approx2V/A=2(30\,000)/1492.3=40.21$ MPa.
>
> > [!success] Answer
> > (a) $\tau_{\max}=10.61$ MPa. (b) $\tau_{\max}=40.1$ MPa at the neutral axis, within 0.2 % of $2V/A$.

### 2.3 Hollow circular sections

For a thin-walled tube the area beyond the neutral axis sits at the same distance from it as the whole half ring and the section width is $2t$, which gives $\tau_{\max}\approx2V/A$, **twice the average**. For a thick tube of outer radius $r_o$ and inner radius $r_i$ the exact formula from $Q$ is

$$\tau_{\max}=\frac43\frac VA\cdot\frac{r_o^2+r_or_i+r_i^2}{r_o^2+r_i^2}$$

which reduces to $4V/3A$ for $r_i=0$ and to $2V/A$ as $r_i\to r_o$ *(derived from the first moment of the half ring; checked for the 100/80 mm tube, where it gives $1.98\,V/A$)*. A hollow shaft is therefore, like a hollow bar, in a higher ratio of maximum to average than a solid bar of the same material.

![[3.5-09-max-avg-ratios.png|520]]
*Fig. 4. $\tau_{\max}/\tau_{\text{avg}}$ by section: rectangle 1.5, solid circle 1.33, thin tube 2.0, I-beam web about 1.1 (based on the web area, Section 3). Computed or taken from the relations of Sections 2 and 3.*

> [!tip] Quick fact
> - $\tau_{\max}/\tau_{\text{avg}}$: **rectangle 3/2**, **solid circle 4/3**, **thin-walled tube 2**, I-beam web slightly over 1 when $\tau_{\text{avg}}=V/(\text{web area})$.
> - The inverse ratios $\tau_{\text{avg}}/\tau_{\max}$ are $2/3$ and $3/4$; read which one the question asks for.
> - Formulas: rectangle $\dfrac{3V}{2bh}$; circle $\dfrac{16V}{3\pi d^2}=\dfrac{4V}{3A}$; thin tube $\dfrac{2V}{A}$.

---

## 3. I-sections, T-sections, webs and flanges

### 3.1 The I-section

In a wide-flange or I-section the width of the cut changes from $B$ (flange) to $b$ (web) at the junction. The shear stress is found from $VQ/It$ in each part.

- **In the web**, at a distance $y$ from the neutral axis, $Q$ is the first moment of the flange plus the part of the web beyond $y$; $\tau$ is **parabolic**, with the peak at the neutral axis.
- **In the flange**, $t=B$ is large, so $\tau$ is small (the vertical shear stress in the outstanding flange is a few percent of the web value).
- At the web-flange junction, $Q$ is the same on either side but $t$ jumps from $b$ to $B$, so $\tau$ **jumps down by the factor $b/B$** as the cut moves from the web into the flange.

For an I-section of overall depth $H$, flange width $B$, web thickness $b$ and web depth $h$ (between flanges), Khurmi gives *(Khurmi p. 173)*

$$\tau_{\max}=\frac{V}{Ib}\left[\frac{B}{8}(H^2-h^2)+\frac{bh^2}{8}\right]\ \text{at the neutral axis}$$

$$\tau_{\text{flange, at the joint}}=\frac{V}{8I}(H^2-h^2),\qquad \tau_{\text{web, at the joint}}=\frac{V}{8I}\frac Bb(H^2-h^2)$$

These are the formula $VQ/It$ evaluated with $Q=\tfrac B8(H^2-h^2)$ at the junction and $Q=\tfrac B8(H^2-h^2)+\tfrac{bh^2}{8}$ at the neutral axis.

> [!example] Worked Example 3. Shear stress in an I-section (Khurmi Example 5.27, p. 174)
> A beam of I-section 500 mm deep and 200 mm wide has flanges 25 mm thick and a web 15 mm thick. It carries a shearing force of 400 kN. Find the maximum intensity of shear stress, and the shear stress at the joint of the web and flange and at the junction of the top of the web and the bottom of the flange. Take $I=645\times10^{6}$ mm$^4$ as stated.
>
> **Basis:** Khurmi's given $I$ is used so that the book's answers can be compared; $H=500$, $B=200$, $h=450$, $b=15$ mm, $V=400$ kN.
>
> **Step 1. Maximum shear stress at the neutral axis.**
>
> $\tau_{\max}=\dfrac{400\,000}{645\times10^{6}\times15}\left[\dfrac{200}{8}(500^2-450^2)+\dfrac{15\times450^2}{8}\right]=64.8\ \text{MPa}$
>
> By the first-moment form: $A'=200(25)+225(15)=8375$ mm$^2$ above the neutral axis, $\bar y=\dfrac{5000(237.5)+3375(112.5)}{8375}=187.1$ mm, $Q=8375\times187.1=1.5671\times10^{6}$ mm$^3$ and $\tau_{\max}=\dfrac{400\,000\times1.5671\times10^{6}}{645\times10^{6}\times15}=64.8$ MPa.
>
> **Step 2. At the joint (in the flange).**
>
> $\tau=\dfrac{400\,000}{8(645\times10^{6})}(500^2-450^2)=3.68\ \text{MPa}$
>
> **Step 3. At the top of the web.**
>
> $\tau=\dfrac{400\,000\times200}{8(645\times10^{6})(15)}(500^2-450^2)=49.1\ \text{MPa}$, which is $3.68\times200/15$.
>
> > [!success] Answer
> > $\tau_{\max}=64.8$ MPa at the neutral axis; 3.7 MPa in the flange and 49 MPa in the web at the junction, as printed. With the exact $I=678.5\times10^{6}$ mm$^4$ of this section the values are 61.6, 3.50 and 46.7 MPa.[^khurmi-527]

![[3.5-04-i-section-shear-distribution.png|600]]
*Fig. 5. Shear stress distribution of Worked Example 3 with Khurmi's data: the web carries the parabola and the flange stress is small. Computed from $VQ/It$.*

### 3.2 The web carries the shear

Integrating $\tau$ over the web alone for the section of Example 3 gives 382 kN of the 400 kN, or **95.5 %** of $V$. Hence the engineering shortcut for an I-beam: **average the shear force over the web area**, $\tau\approx V/(b\,h)$, which gives 59.3 MPa in the example against a true maximum of 61.6 MPa (4 % low) with the exact $I$. Over the full depth $V/(bH)$ would be 53.3 MPa, a poorer estimate.

> [!tip] Quick fact
> - **The web carries about 90 to 98 % of the shear force; the flanges carry the bending.** The stress is nearly uniform in the web, between about $0.75$ and $1.0\,\tau_{\max}$.
> - **Jump at the junction:** $\tau_{\text{web}}/\tau_{\text{flange}}=B/b$ for the same $Q$. Do not average or interpolate across the junction.
> - **Shortcut for I-beams:** $\tau_{\max}\approx V/A_{\text{web}}$, $A_{\text{web}}=$ web thickness $\times$ full depth (rolled sections) or web depth between flanges (plate girders).

### 3.3 T-sections and unsymmetrical sections

For a T-section or any unsymmetrical section the neutral axis is the centroid, found first, and $I$ is taken about it. $Q$ is then computed for the part **beyond the cut**, and either side may be used. The maximum $\tau$ is again at the neutral axis if the width there is the smallest on the cut path; if the section is wide at the neutral axis and narrow elsewhere, the maximum can lie away from the neutral axis.

![[3.5-05-t-section-q.png|520]]
*Fig. 6. T-section of Worked Example 4. At the neutral axis $Q$ is taken from the web area below it; at the junction $Q$ is the flange alone. Computed.*

> [!example] Worked Example 4. T-section: shear at the neutral axis and at the junction
> A T-section has a flange 200 mm wide by 30 mm thick on top of a web 30 mm wide and 170 mm deep (overall depth 200 mm). It carries a shear force of 50 kN. Find $\tau$ at the neutral axis, in the web just below the flange, and in the flange just above the web.
>
> **Basis:** formula $VQ/It$; the neutral axis is the centroid.
>
> **Step 1. Centroid from the bottom.**
>
> $A=200(30)+30(170)=11\,100\ \text{mm}^2$, $\bar y=\dfrac{6000(185)+5100(85)}{11\,100}=139.05\ \text{mm}$ (60.95 mm from the top)
>
> **Step 2. Moment of inertia.**
>
> $I=\dfrac{200(30)^3}{12}+6000(185-139.05)^2+\dfrac{30(170)^3}{12}+5100(85-139.05)^2=40.30\times10^{6}\ \text{mm}^4$
>
> **Step 3. At the neutral axis**, $Q$ from the web part below it: $Q=30(139.05)\dfrac{139.05}{2}=290\,040$ mm$^3$.
>
> $\tau=\dfrac{50\,000\times290\,040}{40.30\times10^{6}\times30}=11.99\ \text{MPa}$
>
> **Step 4. At the junction.** $Q$ of the flange $=6000(185-139.05)=275\,676$ mm$^3$.
>
> $\tau_{\text{web}}=\dfrac{50\,000\times275\,676}{40.30\times10^{6}\times30}=11.40\ \text{MPa}$ and $\tau_{\text{flange}}=\dfrac{50\,000\times275\,676}{40.30\times10^{6}\times200}=1.71\ \text{MPa}$
>
> > [!success] Answer
> > $\tau_{\text{NA}}=12.0$ MPa (maximum); $11.4$ MPa in the web and $1.71$ MPa in the flange at the junction (ratio $200/30=6.67$). The average $V/A_{\text{web}}$ over the full depth is 8.33 MPa.

### 3.4 Limits of the formula

> [!warning] Where $VQ/It$ is not reliable
> - **Wide, short sections** (a square, a flat plate loaded on its wide face): the stress is not uniform across the width; the formula underestimates the peak.
> - **Outstanding flanges**: $\tau$ computed from $VQ/It$ for a vertical shear in the flange tips is not the real distribution; the flange carries its shear as horizontal flow (Section 5).
> - **At re-entrant corners and where the load is applied**, there is stress concentration, as for any abrupt change of section ([[Axial Loading]], Section 6).
> - **Sections whose boundary is not vertical** near the cut (circle, diamond): the formula gives the **average** vertical component over the chord, which is what the board answers use.
>
> *(Hibbeler Ch. 7; Pytel and Singer Ch. 5)*

### 3.5 Shear stress and bending stress together

At the neutral axis a point is in pure shear: the principal stresses are $\pm\tau$ on planes at $45^\circ$. At the top of the web of an I-beam, where $\sigma=My/I$ is large and $\tau$ is still nearly at its maximum, both stresses act and the principal stress may exceed the value at the extreme fibre. This is the **weak point of a deep girder under high shear and high moment** (the support of a continuous beam, for instance), and it is treated with the transformation equations of [[Stress and Strain Transformation]].

---

## 4. Shear flow and built-up members

### 4.1 Shear flow

Many beams are assembled from parts: planks nailed into a box or I, a girder of plates welded to a web, a timber with cover plates bolted on. The fasteners are not in the beam's neutral plane, but they hold the parts together against **longitudinal sliding**, the same tendency that Section 1.1 described. What the designer needs is the **force the joint must carry per unit length of beam**.

> [!info] Shear flow
> **Shear flow** $q$ is the longitudinal shear force transmitted across a joint (or a cut) per unit length of the beam:
> $$q=\tau\,t=\frac{VQ}{I}$$
> $Q$ is the first moment, about the neutral axis of the **whole built-up section**, of the area that lies **on the far side of the interface** from the neutral axis (the area attached by the fasteners). Units: N/mm, kN/m, lb/in.
>
> *(Hibbeler Ch. 7; Pytel and Singer Ch. 5)*

The width $t$ cancels, so $q$ depends only on $V$, $I$ and $Q$ of the attached area. The values $V$, $I$ and $Q$ are those of the **assembled** section, assumed to act as a unit: the fasteners are taken to be **rigid enough that there is no slip**. A real nailed beam slips slightly and is less stiff than the calculation.

![[3.5-06-built-up-fasteners.png|600]]
*Fig. 7. Built-up beam: the fasteners at spacing $s$ carry the shear flow of the flange-web interface. Schematic.*

### 4.2 Fastener spacing

If each fastener (a nail, bolt or rivet) can carry an allowable force $F$ in shear and **$n$ fasteners** are placed in a row across the width at each station spaced $s$ along the beam, the force carried per unit length is $nF/s$. This must equal or exceed $q$:

> [!info] Spacing of nails, bolts and rivets
> $$s\le\frac{nF}{q}=\frac{nF\,I}{VQ}$$
> $F$ is the allowable shear force on one fastener (allowable stress times its shear area, or the nail's rated lateral load). $n$ is the number of fasteners carrying the interface at one station.
>
> **The spacing grows where $V$ is small.** At the supports, where $V$ is largest, the spacing is smallest; nails are often spaced at two or three values in different zones of the span. **Round the spacing down.**

> [!tip] Quick fact
> - $q=VQ/I$; spacing $s=F/q$ per fastener, or $s=nF/q$ for $n$ in a row. **Two interfaces carrying the same $Q$** (a flange nailed on each side of a web) each have their own row, and each is designed for the full $q$ of that interface, not shared.
> - Only the **area attached by the fastener** enters $Q$. For a nail through the top flange, $Q$ is the flange's; for a nail through a flange and a cover plate together, $Q$ is the combined area beyond the nailed line.
> - A fastener in single shear has one shear plane; one through a web between two flanges or plates is in double shear and carries twice the force of one plane ([[Stress, Strain and Mechanical Properties]]).

> [!example] Worked Example 5. Nail spacing in a built-up wooden I-beam, and the glue stress
> A beam is built from three boards: a web 1.5 in. thick and 8 in. deep, and a top and a bottom flange, each 6 in. wide by 1.5 in. thick, nailed to the web with one row of nails through each flange. The shear force is $V=1200$ lb. Each nail may carry 150 lb. Find (a) the nail spacing, (b) the spacing where $V=600$ lb, and (c) the shear stress on the glue line if the flange were glued instead.
>
> **Basis:** no slip between boards; overall depth $H=8+2(1.5)=11$ in.; each interface is designed for $q$ with one nail per station.
>
> **Step 1. Moment of inertia** of the assembled section.
>
> $I=\dfrac{6(11)^3}{12}-\dfrac{(6-1.5)(8)^3}{12}=665.5-192.0=473.5\ \text{in.}^4$
>
> **Step 2. First moment of the flange** about the neutral axis (the flange centroid is $4+0.75=4.75$ in. from it).
>
> $Q_f=6(1.5)(4.75)=42.75\ \text{in.}^3$
>
> **Step 3. Shear flow.**
>
> $q=\dfrac{VQ_f}{I}=\dfrac{1200\times42.75}{473.5}=108.3\ \text{lb/in.}$
>
> **Step 4. (a) Spacing.** $s=\dfrac{F}{q}=\dfrac{150}{108.3}=1.38\ \text{in.}$, so use 1 1/4 in. (rounded down).
>
> **Step 5. (b)** For $V=600$ lb, $q=54.2$ lb/in. and $s=150/54.2=2.77$ in., which is twice the spacing since $q\propto V$.
>
> **Step 6. (c) Glue.** The glue line is 6 in. wide: $\tau_{\text{glue}}=\dfrac{q}{6}=\dfrac{108.3}{6}=18.06\ \text{psi}$.
>
> > [!success] Answer
> > $q=108.3$ lb/in.; nail spacing 1.38 in. (use 1 1/4 in.) where $V=1200$ lb and 2.77 in. where $V=600$ lb; glue shear stress 18.1 psi.

### 4.3 Welds and rivets in plate girders

In a plate girder the flange plates are welded to the web by **fillet welds** (or riveted by angles). The shear flow $q=VQ_f/I$ is carried by the welds on both sides of the web, each taking $q/2$. A fillet weld of leg $a$ has a throat of $0.707a$, and the allowable shear stress on the throat times the throat gives the strength per unit length of weld.

> [!example] Worked Example 6. Fillet welds in a welded plate girder
> A plate girder has two flanges 200 mm wide by 20 mm thick and a web 10 mm thick and 600 mm deep. Each flange is joined to the web by two continuous fillet welds. The shear force is $V=300$ kN and the allowable shear stress on the weld throat is 100 MPa. Find the shear flow and the required leg of the weld.
>
> **Basis:** no slip; overall depth $H=600+2(20)=640$ mm.
>
> **Step 1. Moment of inertia.**
>
> $I=\dfrac{200(640)^3}{12}-\dfrac{(200-10)(600)^3}{12}=949.07\times10^{6}\ \text{mm}^4$
>
> **Step 2. First moment of one flange.** Its centroid is $300+10=310$ mm from the neutral axis.
>
> $Q_f=200(20)(310)=1.240\times10^{6}\ \text{mm}^3$
>
> **Step 3. Shear flow and load per weld.**
>
> $q=\dfrac{300\,000\times1.240\times10^{6}}{949.07\times10^{6}}=391.96\ \text{N/mm}$, so each of the two welds carries $196.0$ N/mm
>
> **Step 4. Weld leg.** Throat $=\dfrac{196.0}{100}=1.96$ mm and $a=\dfrac{1.96}{0.707}=2.77$ mm.
>
> > [!success] Answer
> > $q=392$ N/mm, 196 N/mm per weld, calculated leg 2.77 mm. The **minimum fillet size set by the structural code for plate of this thickness** governs in practice; the strength calculation only fixes the load per unit length.

![[3.5-07-welded-girder.png|480]]
*Fig. 8. Welded plate girder of Worked Example 6: two fillet welds at each flange-web joint. Schematic.*

> [!warning] Trap
> Using the **web** moment of inertia or $Q$ of the whole upper half instead of the flange alone gives the shear flow at the neutral axis, not at the flange-web joint. A joint between the flange and web uses **only the flange's $Q$**. The same $V/I$ gives a smaller $q$ at the weld than at the neutral axis.

---

## 5. Thin-walled open sections and the shear center

### 5.1 Shear flow in thin-walled open sections

A **thin-walled open section** (channel, angle, tee, Z, open box) has a wall thickness small against its other dimensions and a section that does not close on itself. The shear stress is taken **parallel to the wall** and uniform through the thickness, so only the shear flow $q=\tau t$ along the wall is needed:

$$q=\frac{VQ}{I},\qquad Q=\int_{0}^{s} t\,y\,ds'\ \text{(from the free edge)}$$

with $s$ measured from a **free edge**, where $q=0$. Rules for a thin-walled section:

- $q$ is **zero at the free edge**. In a flange of constant thickness, $Q$ grows **linearly** with the distance $s$ from the edge, so $q$ rises linearly toward the web.
- $q$ is **parabolic in the web** (as in the web of an I-beam), and continuous at corners.
- The flow follows the wall; at a junction the flows add or split like water in pipes: the flow entering equals the flow leaving.
- The resultant of $q$ over the web is $V$ (the web carries all of the vertical force), the flange flows resolve into **equal and opposite horizontal forces** that produce a **torque**, so the shear center needs locating.

### 5.2 The shear center

> [!info] Shear center
> The **shear center** $S$ of a section is the point through which the transverse load must act for the beam to **bend without twisting**. A load applied elsewhere is statically equivalent to the same load through $S$ together with a **torque**, which twists the beam ([[Torsion]]).
>
> *(Hibbeler Ch. 7; Pytel and Singer Ch. 5)*

Location rules:

1. The shear center lies **on any axis of symmetry**. A section with two axes of symmetry (rectangle, I-beam, circle, closed tube) has $S$ at the **centroid**.
2. For a **channel** it lies on the axis of symmetry, **outside the section, on the side of the web away from the flanges**.
3. For an angle or tee made of two thin rectangles whose centerlines meet at a point, $S$ is **at that point** (the junction of the legs), since the shear flows of both legs pass through it.
4. A section with no axis of symmetry has its shear center by the general method (moment of the shear flows about a chosen point equated to the load times its position).

### 5.3 Shear center of a channel

Let the channel have equal flanges of width $b$, web depth $h$ (all measured to the **centerline of the walls**) and constant thickness $t$. The moment of inertia is $I=\dfrac{th^3}{12}+2bt\left(\dfrac h2\right)^2$. At the distance $s$ from the free edge of the upper flange, $Q=s\,t\,h/2$, so

$$q=\frac{V s t h}{2I}$$

The shear flow rises linearly to $q_{\max}=\dfrac{Vbth}{2I}$ at the web, so the force in each flange is $F_f=\tfrac12 q_{\max}b=\dfrac{Vb^2th}{4I}$. The two flange forces are equal and opposite and form a couple $F_fh$; the web force is $V$. Moments about the web centerline require the load $V$ to act at a distance $e$ from the web where $Ve=F_fh$, hence

$$e=\frac{b^2h^2t}{4I}=\frac{3b^2}{h+6b}$$

(the second form for uniform $t$) *(Hibbeler Ch. 7)*.

![[3.5-08-channel-shear-flow-and-center.png|620]]
*Fig. 9. Shear flow in a channel (left) and the shear center $S$ outside the web (right). Computed for Worked Example 7.*

> [!example] Worked Example 7. Shear flow and shear center of a channel
> A thin-walled channel has flanges 60 mm wide, a web 120 mm deep, measured to the centerlines, and a thickness $t=4$ mm. It carries a vertical shear force $V=10$ kN. Find the maximum shear flow in the flange and in the web, the flange force, and the distance $e$ of the shear center from the web centerline.
>
> **Basis:** thin-wall idealization; $b=60$, $h=120$, $t=4$ mm.
>
> **Step 1. Moment of inertia.**
>
> $I=\dfrac{4(120)^3}{12}+2(60)(4)(60)^2=0.576\times10^{6}+1.728\times10^{6}=2.304\times10^{6}\ \text{mm}^4$
>
> **Step 2. Shear flow at the web-flange corner.**
>
> $q_{\text{corner}}=\dfrac{Vbth}{2I}=\dfrac{10\,000\times60\times4\times120}{2(2.304\times10^{6})}=62.5\ \text{N/mm}$
>
> **Step 3. Flange force.** $F_f=\tfrac12(62.5)(60)=1875$ N, and $\tau_{\text{flange,max}}=62.5/4=15.6$ MPa.
>
> **Step 4. Shear flow at the neutral axis of the web.** $Q=bt\dfrac h2+t\dfrac{(h/2)^2}{2}=60(4)(60)+4\dfrac{3600}{2}=21\,600$ mm$^3$.
>
> $q=\dfrac{10\,000\times21\,600}{2.304\times10^{6}}=93.75\ \text{N/mm}$, $\tau=93.75/4=23.4$ MPa (average over the web: $V/ht=20.8$ MPa)
>
> **Step 5. Shear center.**
>
> $e=\dfrac{F_fh}{V}=\dfrac{1875\times120}{10\,000}=22.5\ \text{mm}$, check $\dfrac{3b^2}{h+6b}=\dfrac{3(3600)}{480}=22.5\ \text{mm}$
>
> > [!success] Answer
> > $q=62.5$ N/mm at the corner of each flange, $93.75$ N/mm at the neutral axis of the web, flange force 1875 N, and $e=22.5$ mm from the web centerline, on the side away from the flanges. Integrating $q$ over the web returns the full $10$ kN.

> [!tip] Quick fact
> - Load through the **centroid** of a channel, or in the plane of the web, **twists** the section; load through the shear center only bends it.
> - Twist from an off-center load is the torque $V\times(\text{distance from }S)$ acting on a thin open section, which is much weaker in torsion than a closed section ([[Torsion]]).
> - $e$ for a channel depends on the section only, not on $V$.

---

## 6. Design where shear matters

### 6.1 Which governs, shear or bending

For a **rectangular beam** the ratio of the maximum bending stress to the maximum shear stress depends only on the span-to-depth ratio and the loading:

| Load | $\sigma_{\max}/\tau_{\max}$ |
|---|---|
| simply supported, uniform load $w$ | $L/h$ |
| simply supported, midspan point load | $2L/h$ |
| cantilever, end point load | $4L/h$ |

(derived from $\sigma=6M/bh^2$ and $\tau=3V/2bh$; checked numerically). A beam with $L/h$ larger than about 10 to 20 is **strength-limited by bending**; a **short** beam, or a timber beam, may be limited by shear since timber's allowable shear parallel to the grain is far below its allowable bending stress. For an I-beam the web shear stress is rarely critical except near heavy concentrated loads.

> [!example] Worked Example 8. Timber beam: shear against bending
> A timber beam 100 mm wide by 250 mm deep spans 3 m simply supported with a uniform load $w$. The allowable bending stress is 10 MPa and the allowable shear stress parallel to the grain is 0.8 MPa. Find the greatest $w$.
>
> **Basis:** $\tau_{\max}=\dfrac{3V}{2A}$ with $V=wL/2$; $M=wL^2/8$.
>
> **Step 1. Bending.** $Z=\dfrac{100(250)^2}{6}=1.0417\times10^{6}$ mm$^3$, $M=10\times1.0417\times10^{6}=10.417\times10^{6}$ N-mm.
>
> $w=\dfrac{8M}{L^2}=\dfrac{8(10.417\times10^{6})}{3000^2}=9.26\ \text{N/mm}=9.26\ \text{kN/m}$
>
> **Step 2. Shear.** $V=\dfrac{2}{3}\tau A=\dfrac23(0.8)(25\,000)=13\,333$ N, so $w=\dfrac{2V}{L}=\dfrac{2(13\,333)}{3000}=8.89\ \text{N/mm}=8.89\ \text{kN/m}$.
>
> **Step 3. Governing value.** The smaller of the two controls (Fig. 10).
>
> > [!success] Answer
> > $w=8.89$ kN/m; **shear governs**, at a span $L/h=12$, below the crossover $L/h=(10/0.8)=12.5$ (span 3.125 m) at which the two limits coincide.

![[3.5-10-bending-versus-shear-limit.png|520]]
*Fig. 10. Allowable uniform load of the beam of Worked Example 8 against span: the shear limit is below the bending limit for spans under 3.125 m. Computed.*

### 6.2 Deflection and failure notes

- A shear force also shears the beam through the **shear strain** $\gamma=\tau/G$; the extra deflection is small for slender beams and is neglected in the methods of [[Deflection of Beams]] unless the beam is deep and short.
- **Timber** fails by horizontal splitting along the grain at the neutral axis; **steel beams** rarely do, but thin webs of deep girders buckle in shear (plate-girder design, outside this pack).
- The shear flow at a **bolted or riveted** joint is the fastener design problem of Section 4; the pin itself is in direct shear, handled in [[Stress, Strain and Mechanical Properties]].

---

## 7. Self-checks

> [!question]- 1. A rectangular beam and a solid circular beam have the same area and carry the same $V$. Which has the larger maximum shear stress, and by what ratio?
> > [!success]- Answer
> > The rectangle: $\tau_{\max}=1.5V/A$ against $\tfrac43V/A$ for the circle, a ratio of $1.5/1.333=1.125$.

> [!question]- 2. Why is the shear stress zero at the top and bottom of a rectangular beam, and what is the state of stress at the neutral axis?
> > [!success]- Answer
> > At the extreme fibre $Q=0$ because no area lies beyond the cut, and equally the face is free so no shear acts on a horizontal plane there (complementary shear). At the neutral axis $\sigma=0$ and $\tau$ is largest: **pure shear**, with principal stresses $\pm\tau$ at $45^\circ$.

> [!question]- 3. In an I-section, $\tau$ in the web at the junction is 49 MPa. What is it in the flange just across the junction (flange 200 mm, web 15 mm)?
> > [!success]- Answer
> > $Q$ is the same, $t$ changes: $\tau_{\text{flange}}=49\times15/200=3.7$ MPa, a drop by the width ratio.

> [!question]- 4. A simply supported built-up beam carries one point load at midspan. Where may the nails be spaced widest, and why?
> > [!success]- Answer
> > $q=VQ/I$ is proportional to $V$. For a midspan load $V=\pm P/2$ is constant over both halves, so one spacing serves the whole span. For a uniform load $V$ falls linearly from the supports to zero at midspan and the spacing may be widened toward the middle.

> [!question]- 5. A channel is loaded through its centroid. Does it only bend?
> > [!success]- Answer
> > No. The centroid is not the shear center; the load is equivalent to the same load at $S$ plus a torque $V\times$ (distance between centroid and $S$), so the channel twists as it bends. To prevent it the load has to pass through $S$, outside the web.

> [!question]- 6. A short deep timber beam fails along the neutral plane before it fails in bending. What does that say about the ratio $\sigma_{\max}/\tau_{\max}$ and the material?
> > [!success]- Answer
> > For a rectangle $\sigma_{\max}/\tau_{\max}=L/h$ (uniform load); a small $L/h$ raises $\tau$ relative to $\sigma$. Timber's strength along the grain is a small fraction of its bending strength, so the ratio of allowables (12.5 in Example 8) exceeds $L/h$ and shear governs.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Board questions on shear in beams are of two kinds: **conceptual** (the ratio of maximum to average, the shape of the distribution, where it is zero) and a short list of **calculations** ($\tau$ from $V$; fastener spacing; shear against bending). Both start from the same formula.

### Pattern 1. Distribution and ratio questions

**Spot it:** "ratio of maximum to average shear stress", "distribution of shear stress over the depth", "shear stress at the top fibre", "at the neutral axis the shear stress is".

**3-Minute Steps:**
1. Rectangle: parabolic, $\tau_{\max}=\tfrac32\tau_{\text{avg}}$ at the neutral axis, zero at the top and bottom fibres.
2. Solid circle: $\tau_{\max}=\tfrac43\tau_{\text{avg}}=\dfrac{16V}{3\pi d^2}$; thin tube: $2\tau_{\text{avg}}$.
3. If the question gives the **inverse** (average over maximum), invert: circle $3/4$, rectangle $2/3$.
4. Horizontal shear exists on every horizontal plane; it is the plane on which timber splits.

**Traps and conventions:** "average over maximum" versus "maximum over average"; the circular answer is **4/3, not 3/2**; the **upper fibres** have **zero** shear stress; at the neutral axis the shear stress is **maximum** while the bending stress is zero.

**Sanity check:** the ratio is always above 1; a section that concentrates material away from the neutral axis (tube) has the higher ratio.

### Pattern 2. Shear stress from $V$ in a given section

**Spot it:** "determine the maximum shear stress", "shear stress at the neutral axis", "at the junction of web and flange", with $V$ and the section dimensions.

**3-Minute Steps:**
1. Rectangle or circle: $\tau_{\max}=1.5V/(bh)$ or $16V/(3\pi d^2)$; stop.
2. Otherwise find the centroid and $I$ about it.
3. $Q$ of the area beyond the cut (the simple side); $t$ at the cut.
4. $\tau=VQ/(It)$; at a width change calculate on both sides.
5. I-beam shortcut: $\tau\approx V/(\text{web area})$.

**Traps and conventions:** units, $V$ in N with mm and MPa, or lb with in. and psi; $Q$ is about the **neutral axis of the whole section**; the stress in the flange is **much smaller** than in the web at the same level; Khurmi's printed $I$ for Example 5.27 does not match the section (footnote).

**Sanity check:** $\tau_{\max}$ lies between $V/A$ and about $3V/A$ for solid sections; for a web it is within 5 to 10 % of $V/A_{\text{web}}$.

### Pattern 3. Allowable load or size, shear against bending

**Spot it:** "timber beam", "allowable shear stress parallel to the grain", "short beam", "find the greatest load / width / depth".

**3-Minute Steps:**
1. Bending: $M_{\text{allow}}=\sigma Z$, then the load from the moment diagram.
2. Shear: $V_{\text{allow}}=\tfrac23\tau A$ (rectangle), then the load from $V$.
3. Take the **smaller**. The two coincide at $L/h=\sigma_{\text{allow}}/\tau_{\text{allow}}$ (uniform load).
4. For sizing, compute from bending, then check shear with $1.5V/A$.

**Traps and conventions:** the maximum $V$ is **at the support**, not at midspan (the maximum $M$ is at midspan for a symmetric load); a cantilever has its maximum $V$ at the fixed end.

**Sanity check:** a beam with $L/h>20$ is nearly always bending-governed.

### Pattern 4. Nail, bolt, rivet, glue or weld spacing in a built-up member

**Spot it:** "nailed", "bolted", "welded", "spacing", "built up", "glued", "each bolt can carry".

**3-Minute Steps:**
1. Find $I$ of the **assembled** section about its neutral axis.
2. $Q$ of the **attached part only** (the area on the far side of the fastened interface).
3. $q=VQ/I$ (force per unit length).
4. Spacing $s=nF/q$ for $n$ fasteners per station; weld: each weld $q/2$ if two welds; glue: $\tau=q/(\text{glue width})$.
5. Round the spacing **down**; the spacing may increase where $V$ is smaller.

**Traps and conventions:** $Q$ of the **flange** for a flange-web joint, not of the upper half; a fastener in double shear carries twice one plane; two flanges means two interfaces, each with its own row.

**Sanity check:** when the flanges supply most of $I$, $q\approx V/(2\times\text{arm})$ with the arm from the neutral axis to the flange centroid (126 lb/in. against 108 lb/in. in Example 5).

### Pattern 5. Shear center and thin-walled flow (descriptive)

**Spot it:** "shear center", "channel", "does not twist", "load through the web".

**3-Minute Steps:**
1. Axis of symmetry: $S$ lies on it. Double symmetry: $S$ at the centroid.
2. Channel: $e=\dfrac{3b^2}{h+6b}$ (uniform thickness, centerline dimensions) from the web centerline, **outside** the web.
3. Angle or tee: at the junction of the two legs.

**Traps and conventions:** the load through the **centroid** produces torsion; $e$ is measured from the **web centerline**, not the back of the web (the difference is half the web thickness).

**Sanity check:** $e$ is always between 0 and about $b/2$ for ordinary channels.

---

## Appendix A. Formula sheet

**Shear in beams**

| Quantity | Relation | Notes |
|---|---|---|
| Shear formula | $\tau=\dfrac{VQ}{It}$ | $Q$ beyond the cut about the neutral axis of the whole section |
| First moment | $Q=A'\bar y'$ | either side of the cut |
| Shear flow | $q=\tau t=\dfrac{VQ}{I}$ | force per unit length |
| Complementary shear | $\tau_{xy}=\tau_{yx}$ | equal at a point |

**Standard sections**

| Section | $\tau_{\max}$ | Ratio to $V/A$ |
|---|---|---|
| Rectangle $b\times h$ | $\dfrac{3V}{2bh}$ | 3/2 |
| Solid circle $d$ | $\dfrac{16V}{3\pi d^2}$ | 4/3 |
| Thin tube | $\dfrac{2V}{A}$ | 2 |
| Thick tube | $\dfrac43\dfrac VA\dfrac{r_o^2+r_or_i+r_i^2}{r_o^2+r_i^2}$ | between 4/3 and 2 |
| I-section (Khurmi) | $\dfrac{V}{Ib}\left[\dfrac B8(H^2-h^2)+\dfrac{bh^2}{8}\right]$ | about $1.04$ to $1.1$ of $V/A_{\text{web}}$ |
| Rectangle at $y$ | $\dfrac{V}{2I}\left(\dfrac{h^2}{4}-y^2\right)$ | zero at $y=\pm h/2$ |
| Circle at $y$ | $\dfrac{16V}{3\pi d^4}(d^2-4y^2)$ | |
| I-section joint, flange | $\dfrac{V}{8I}(H^2-h^2)$ | |
| I-section joint, web | $\dfrac{V}{8I}\dfrac Bb(H^2-h^2)$ | |

**Built-up members**

| Quantity | Relation |
|---|---|
| Fastener spacing | $s=\dfrac{nF}{q}=\dfrac{nFI}{VQ}$ |
| Glue shear stress | $\tau=q/b_{\text{glue}}$ |
| Fillet weld, two sides | $q/2$ per weld; throat $0.707a$ |

**Thin-walled open sections**

| Quantity | Relation |
|---|---|
| Shear flow | $q=VQ/I$, zero at a free edge |
| Channel flange force | $F_f=\dfrac{Vb^2th}{4I}$ |
| Channel shear center from web centerline | $e=\dfrac{b^2h^2t}{4I}=\dfrac{3b^2}{h+6b}$ (uniform $t$) |

**Strength comparison, rectangular beam** $\sigma_{\max}/\tau_{\max}$: $L/h$ (simple, uniform), $2L/h$ (simple, midspan load), $4L/h$ (cantilever, end load).

---

## Appendix B. Board traps

1. **Max over average versus average over max.** Rectangle 3/2 and 2/3; circle 4/3 and 3/4.
2. **Circle is 4/3, not 3/2.** The rectangle's number does not carry over.
3. **Shear stress at the top and bottom fibres is zero**, not maximum; at the neutral axis it is maximum.
4. **$Q$ is about the neutral axis of the whole section** and is for the area beyond the cut, not the area of the whole section.
5. **$t$ is the width at the cut**; at a web-flange junction there are two answers.
6. **$I$ is the moment of inertia of the entire section**, even when $Q$ is for a part.
7. **Flange-web joint uses the flange's $Q$**, not the half-section's.
8. **Fastener spacing rounds down**, and a double-shear fastener carries two planes.
9. **Maximum $V$ is at the supports** for a simple beam under symmetric load; do not use the midspan $V$.
10. **Timber shear governs in short beams**: check $1.5V/A$ against the allowable parallel to the grain.
11. **Centroid is not the shear center** for a channel; the load must pass through $S$ to avoid twist.
12. **Printed $I$ of Khurmi Example 5.27 is not the section's $I$**; the corrected stress is 61.6 MPa, not 64.8.[^khurmi-527]
13. **Shear flow units are force per length** (N/mm); the stress is $q/t$.
14. **$V/A$ over the full depth of an I-beam** understates the web stress; use the web area.

---

## Appendix C. Source index

**Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 5 (printed pages; PDF page = printed page + 13)**

| Printed pages | Content | Used in |
|---|---|---|
| 172-173 | Art. 5.16 Shear stresses in beams; formula $\tau=FA\bar y/Ib$; rectangle, circle, I-section maxima | 1.2, 2, 3.1 |
| 174-175 | Example 5.27, I-section 500 mm by 200 mm, 400 kN | Worked Example 3 |
| 178 | Exercises 19 (T-section, answers 11.64, 11 and 2.76 MPa) and 20 (channel, ratio 2.22) | not used (figure dimensions are not in the text) |
| other pages of the chapter | Bending stress, combined stresses and exercises of the chapter | not used here (see [[Bending]] and [[Combined Loadings and Thin-Walled Pressure Vessels]]) |

**Hibbeler, *Mechanics of Materials*, Chapter 7, Transverse Shear.** Shear in straight members, shear formula, shear flow in built-up members, shear flow in thin-walled members, shear center of open thin-walled members: used in Sections 1, 3, 4 and 5. Cited by chapter only; page and equation numbers were not checked against the book in the cloud.

**Pytel and Singer, *Strength of Materials*, Chapter 5, Stresses in Beams.** Horizontal shearing stress, spacing of rivets and bolts in built-up beams: used in Sections 1, 4 and 6. Cited by chapter only; page numbers were not checked.

**Not drawn from a source.** Worked Examples 1, 2, 4, 5, 6, 7 and 8 are board-style problems built on the relations of the section they sit in; their numbers are the pack's own and were recomputed in Python.

[^khurmi-527]: Khurmi states $I=645\times10^{6}$ mm$^4$ for Example 5.27. The section (200 mm by 500 mm outer, with the 185 mm by 450 mm cavity between the flanges) has $I=(200\cdot500^3-185\cdot450^3)/12=678.5\times10^{6}$ mm$^4$, 5 % larger. The printed 64.8, 3.7 and 49 MPa follow the stated $I$; the exact values are 61.6, 3.50 and 46.7 MPa. The book's formulas are correct. *(Khurmi pp. 174-175)*
