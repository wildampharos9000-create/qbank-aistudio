---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Mechanics of Deformable Bodies
topic: "Torsion"
subtopic:
  - Torsional shear stress & angle of twist
  - Hollow vs. solid shafts & indeterminate torsion
concepts:
  - Torsion formula, tau = Tc/J, and the assumptions behind it
  - Polar moment of inertia and polar section modulus, solid and hollow
  - Angle of twist, phi = TL/GJ, torsional rigidity and stiffness
  - Power transmission, P = T omega, kW, hp and rpm
  - Shaft sizing by strength and by stiffness
  - Replacing a solid shaft by a hollow shaft, equal strength and equal weight
  - Shafts in series and in parallel, composite shafts
  - Statically indeterminate torsion members
  - Stress concentration at shoulder fillets
  - Inelastic torsion, limit torque and residual stress
  - Non-circular sections, rectangular and elliptical bars
  - Thin-walled closed tubes, shear flow and Bredt's formula
  - Close-coiled helical spring as a torsion member
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 5 Torsional and Bending Stresses in Machine Parts, pp. 120-128 and Exercises 1-5, p. 175"
  - "Hibbeler, Mechanics of Materials, chapter on torsion (cited by chapter only)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - torsion
  - shafts
semester: 3rd Year - 1st Semester
needs:
  - "[[Stress, Strain and Mechanical Properties]]"
  - "[[Centroids, Center of Gravity, and Moments of Inertia]]"
---
# Torsion

> [!abstract] Overview
> - **Section 1:** the torsion formula $\tau = T\rho/J$ for a circular shaft, its assumptions, the polar moment of inertia of solid and hollow sections, and the pure-shear state on the 45 degree planes.
> - **Section 2:** the angle of twist $\phi = TL/GJ$, torsional rigidity, stepped shafts with several torques, and the strain energy of a twisted bar.
> - **Section 3:** power transmission $P = T\omega$ in kW, hp and rpm, with the working constants 9549, 63,025 and 5252, and the torque-speed trade at a gear pair.
> - **Section 4:** sizing a shaft for strength and for stiffness, the larger diameter governs, and the solid-to-hollow replacement problems that the board repeats.
> - **Section 5:** shafts in series (same torque, twists add) and in parallel (same twist, torques add), with Khurmi's shaft ABCD.
> - **Section 6:** statically indeterminate torsion members, a shaft fixed at both ends and a bonded core and tube.
> - **Section 7:** stress concentration at a shoulder fillet.
> - **Sections 8 to 10:** inelastic torsion and residual stress, non-circular bars (rectangular and elliptical), and thin-walled closed tubes (shear flow, Bredt's formula).
> - **Section 11:** the close-coiled helical spring as a bar in torsion, as the link to [[Mechanical Springs]].
> - **Worked examples:** Khurmi Examples 5.1 to 5.5 and Exercises 1 to 5 (all re-solved, with the book errors footnoted), plus board-style problems in SI and English units. Twenty-two numbered examples in all.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 5, cited *(Khurmi p. n)* with the printed page. Khurmi covers the torsion equation, the power relation, shafts in series and in parallel and five worked examples; his treatment is for machine shafts. Statically indeterminate torsion, stress concentration, inelastic torsion, non-circular sections, thin-walled tubes and the spring derivation follow the standard treatment in Hibbeler, *Mechanics of Materials*, cited by chapter only *(Hibbeler, Ch. n)*. Board-style problems are built on the relations of the section they sit in.

**How to read this pack.** Sections 1 and 2 are the theory that everything else uses. Sections 3 and 4 are the calculations the board asks most often. Sections 5 and 6 add a second member, and Sections 7 to 11 are shorter treatments of special cases. The calculation patterns are collected in the Board-Exam Solving Guide near the end. Combined torsion, bending and axial load on a shaft is in [[Combined Loadings and Thin-Walled Pressure Vessels]] and its machine-design form in [[Shaft Design]]; the stress element on an arbitrary plane is in [[Stress and Strain Transformation]].

**Assumed background.** Free-body diagrams and moments about an axis ([[Statics of Rigid Bodies Overview|Statics of Rigid Bodies]]); stress, strain, Hooke's law and the shear modulus $G$ ([[Stress, Strain and Mechanical Properties]]); the axial analogues of Sections 5 and 6 are in [[Axial Loading]]. The course map is [[Mechanics of Deformable Bodies Overview]].

**Notation.** The pack uses $G$ for the shear modulus and $\phi$ for the angle of twist in radians, as the roadmap and Hibbeler do. Khurmi writes $C$ for the modulus of rigidity and $\theta$ for the twist, and the board uses all four symbols. $T$ is torque, $J$ the polar moment of inertia, $c$ the outer radius, $\rho$ the radius at which stress is evaluated, $k = d_i/d_o$ the diameter ratio of a hollow shaft.

**Unit basis.** In N and mm the stress is in N/mm$^2$ = MPa, $G$ in N/mm$^2$ (80 GPa = 80,000 N/mm$^2$) and $T$ in N$\cdot$mm. The board also uses lb with in (stress in psi, torque in lb-in or lb-ft) and kW or hp with rpm. Each example carries its units through every substitution.

---

## 1. Torsion of a circular shaft

### 1.1 The torsion formula

> [!info] Torsion and torsional shear stress
> A member is in **torsion** when it is loaded by two equal and opposite couples in parallel planes (a torque, or twisting moment). The stress set up is a **torsional shear stress**: zero on the axis of a circular shaft and largest at the outer surface.
>
> Formula: $\dfrac{T}{J} = \dfrac{\tau}{\rho} = \dfrac{G\phi}{L}$
>
> At the surface $\rho = c = d/2$ and $\tau_{\max} = Tc/J$. Khurmi writes the same relation as $T/J = \tau/r = C\theta/l$.
>
> *(Khurmi p. 121)*

The formula rests on five assumptions *(Khurmi p. 121)*:

1. The material is uniform throughout.
2. The twist is uniform along the length (constant torque and section).
3. Plane circular cross-sections remain plane and circular after twisting.
4. Diameters remain straight and keep their length.
5. The maximum shear stress stays below the elastic (proportional) limit.

The third and fourth assumptions hold for **circular** sections only, solid or hollow. Any other section **warps**, plane sections do not stay plane, and the formula below fails (Section 9).

**Derivation.** Fix one end of a shaft of length $L$ and twist the other through $\phi$ (radians). A surface line parallel to the axis becomes a helix. A fibre at radius $\rho$ moves a circumferential distance $\rho\phi$ along length $L$, so its shear strain is

$$\gamma = \frac{\rho\,\phi}{L}$$

![[3.3-01-twist-geometry.png|620]]
*Twist of a circular shaft and the shear strain of a surface strip. After Khurmi Fig. 5.1, p. 121, redrawn.*

The strain is **linear in the radius**. Within the elastic range Hooke's law $\tau = G\gamma$ gives the stress

$$\tau = G\frac{\rho\,\phi}{L}$$

also linear in $\rho$, zero at the centre and $\tau_{\max}$ at $\rho = c$. The shear stress on a thin ring of area $dA$ at radius $\rho$ exerts a moment $\rho\,\tau\,dA$ about the axis, and the sum over the section must equal the applied torque:

$$T = \int_A \rho\,\tau\,dA = \frac{G\phi}{L}\int_A \rho^2\,dA = \frac{G\phi}{L}\,J$$

The integral $\int \rho^2 dA$ is the **polar moment of inertia** $J$. Eliminating $G\phi/L$ gives $\tau = T\rho/J$ and $\phi = TL/GJ$.

![[3.3-02-shear-stress-distribution.png|620]]
*Linear shear stress distribution in a solid and a hollow shaft. The inner fibre of the hollow shaft carries $k\tau_{\max}$. Hibbeler, Ch. 5, redrawn.*

> [!tip] Quick fact
> - $\tau = T\rho/J$ is linear in the radius: zero at the centre, maximum at the surface.
> - A hollow shaft has $\tau_{\text{inner}} = k\,\tau_{\max}$ with $k = d_i/d_o$.
> - The formula holds only for circular sections and elastic stress. The stress does not depend on the material, because the modulus cancels; the twist does.
> - Torque is a moment about the shaft axis: in N$\cdot$mm give stress in MPa.

### 1.2 Polar moment of inertia and section modulus

For a circular section the polar moment of inertia is the sum of the two diametral moments, $J = I_{xx} + I_{yy} = 2I$, with $I = \pi d^4/64$ *(Khurmi p. 121)*. Dividing $J$ by the outer radius gives the **polar section modulus** $Z_p = J/c$, so that $T = \tau_{\max} Z_p$.

| Section | $J$ (mm$^4$) | $Z_p = J/c$ (mm$^3$) | $T = \tau_{\max} Z_p$ |
|---|---|---|---|
| Solid, diameter $d$ | $\dfrac{\pi d^4}{32}$ | $\dfrac{\pi d^3}{16}$ | $\dfrac{\pi}{16}\tau d^3$ |
| Hollow, $d_o$ and $d_i$ | $\dfrac{\pi}{32}\left(d_o^4 - d_i^4\right) = \dfrac{\pi d_o^4}{32}(1-k^4)$ | $\dfrac{\pi d_o^3}{16}(1-k^4)$ | $\dfrac{\pi}{16}\tau d_o^3(1-k^4)$ |

*(Khurmi pp. 121-122)*

> [!warning] Trap
> $J_{\text{hollow}} = \tfrac{\pi}{32}(d_o^4 - d_i^4)$, **not** $\tfrac{\pi}{32}(d_o - d_i)^4$ and not $(d_o^2 - d_i^2)^2$. The fourth powers are subtracted, then multiplied by $\pi/32$. Khurmi's objective question 8 tests exactly this (answer (a), p. 179).

For a **thin-walled** tube of mean radius $r_m$ and wall $t$, $J \approx 2\pi r_m^3 t$ and the stress is nearly uniform across the wall, $\tau \approx T/(2\pi r_m^2 t)$; Section 10 shows this is the same as Bredt's formula.

### 1.3 Pure shear and the 45 degree planes

The element at the surface of a twisted shaft is in **pure shear**: shear stress $\tau$ on the faces normal to and parallel to the axis, no normal stress. Rotated 45 degrees, the same element carries **no shear** and normal stresses $\sigma_1 = +\tau$ (tension) and $\sigma_2 = -\tau$ (compression). This is the special case $\sigma_x = \sigma_y = 0$ of the transformation equations in [[Stress and Strain Transformation]].

![[3.3-03-pure-shear-45-planes.png|620]]
*Pure shear element, the same element rotated 45 degrees, and the helical fracture of a brittle shaft. Hibbeler, Ch. 5, redrawn.*

Ductile steel fails by shearing across the section (the planes of maximum shear, at 0 and 90 degrees). A **brittle** material such as cast iron or chalk is weaker in tension than in shear and cracks along a 45 degree **helix**, the plane normal to $\sigma_1$. Twisting a piece of chalk shows this.

> [!tip] Quick fact
> - Shaft in torsion: maximum shear $\tau$ on the cross-section; principal stresses $\pm\tau$ at 45 degrees.
> - Ductile shafts fail in shear on the cross-section; brittle shafts fail in tension on a 45 degree helix.
> - Design against $\tau_{\max}$ of the shear stress (Tresca) is the usual machine-design basis, see [[Shaft Design]].

### 1.4 Worked example

> [!example] Worked Example 1. Solid and hollow shafts under the same torque (board-style)
> A torque of 3 kN$\cdot$m acts on (a) a solid shaft of 60 mm diameter and (b) a hollow shaft of 60 mm outside and 40 mm inside diameter. Find $J$, $\tau_{\max}$, the stress at the inner surface of the hollow shaft and the polar section modulus of each. (c) A solid shaft of 2 in diameter carries 20 kip-in; find its stress.
>
> **(a) Solid.**
> $J = \dfrac{\pi}{32}(60\ \text{mm})^4 = 1.2723\times10^{6}\ \text{mm}^4$
> $\tau_{\max} = \dfrac{16T}{\pi d^3} = \dfrac{16(3\times10^6\ \text{N}\cdot\text{mm})}{\pi(60\ \text{mm})^3} = 70.74\ \text{N/mm}^2$
> $Z_p = \dfrac{\pi(60)^3}{16} = 42{,}412\ \text{mm}^3$
>
> **(b) Hollow.**
> $J = \dfrac{\pi}{32}\left[(60)^4 - (40)^4\right] = 1.0210\times10^{6}\ \text{mm}^4$
> $\tau_{\max} = \dfrac{Tc}{J} = \dfrac{(3\times10^6\ \text{N}\cdot\text{mm})(30\ \text{mm})}{1.0210\times10^{6}\ \text{mm}^4} = 88.15\ \text{N/mm}^2$
> $\tau_{\text{inner}} = \dfrac{T(20\ \text{mm})}{J} = 58.76\ \text{N/mm}^2 = k\tau_{\max}$ with $k = 40/60$
> $Z_p = J/c = 1.0210\times10^{6}/30 = 34{,}034\ \text{mm}^3$
>
> **(c) English units.**
> $\tau = \dfrac{16T}{\pi d^3} = \dfrac{16(20\ \text{kip-in})}{\pi(2\ \text{in})^3} = 12.73\ \text{ksi}$
>
> > [!success] Answer
> > Solid: 70.7 MPa. Hollow: 88.1 MPa outside, 58.8 MPa inside. (c) 12.7 ksi. At the **same stress** the hollow shaft carries $1-k^4 = 80.2\%$ of the solid shaft's torque with only $1-k^2 = 55.6\%$ of its material; Section 4.3 uses this.

---

## 2. Angle of twist

### 2.1 Twist of a uniform shaft

Substituting $\tau = T\rho/J$ into $\tau = G\rho\phi/L$ gives the **angle of twist**

$$\phi = \frac{T\,L}{G\,J}\ \text{(radians)}$$

which is Khurmi's $\theta = Tl/CJ$ *(Khurmi p. 121)*. The product $GJ$ is the **torsional rigidity** of the shaft *(Khurmi p. 122)*; $k_t = T/\phi = GJ/L$ is the **torsional stiffness** (N$\cdot$mm per radian), the rotational analogue of $AE/L$ for an axial bar. For a given torque and length, twist varies as $1/J$, so in a solid shaft it falls as $1/d^4$, while the maximum stress falls only as $1/d^3$. Doubling the diameter cuts twist to 1/16 and stress to 1/8.

> [!warning] Trap
> $\phi = TL/GJ$ is in **radians**. Convert with $\phi^\circ = \phi\cdot 180/\pi$ only at the end; Khurmi Example 5.2 prints a radian value with a degree sign (footnote). Boards give twist in degrees, in degrees per metre or per foot, and even in radians per metre; check which.

> [!tip] Quick fact
> - $\phi = TL/GJ$; $J = \pi d^4/32$ for a solid shaft, so $\phi \propto 1/d^4$ and $\tau \propto 1/d^3$.
> - Torsional rigidity $= GJ$; torsional stiffness $= GJ/L$.
> - Specific twist (per unit length) $\phi/L = T/GJ$; used when the limit is given in degrees per metre.
> - Steel $G \approx 80$ GPa (11.5 to $12\times10^6$ psi); the board usually gives $G$.

### 2.2 Torque that changes along the shaft

When the shaft has several segments with constant torque and section, or when torques are applied at intermediate points, each segment twists by $T_iL_i/G_iJ_i$ and the **twist of one end relative to the other is the algebraic sum** over the segments:

$$\phi_{C/A} = \sum \frac{T_i\,L_i}{G_i\,J_i}$$

For a continuously varying torque or section the sum becomes $\phi = \int_0^L T(x)\,dx/(GJ(x))$ *(Hibbeler, Ch. 5)*. A uniformly distributed torque $t$ (N$\cdot$mm per mm) on a shaft fixed at one end gives $T(x) = t(L-x)$ and $\phi = tL^2/(2GJ)$.

**Sign convention.** Use the right-hand rule: a torque vector pointing away from the cut surface is positive. Take the internal torque in each segment by cutting the shaft and balancing the part on one side. Different signs mean the segments twist in opposite senses, and the twists subtract.

![[3.3-04-stepped-shaft-torque-diagram.png|620]]
*Stepped shaft with two applied torques, and its internal torque diagram (Worked Example 3). Hibbeler, Ch. 5, redrawn.*

### 2.3 Strain energy in torsion

The work of the torque on the twist is $U = \tfrac12 T\phi$, so for a uniform shaft

$$U = \frac{T^2L}{2GJ} = \frac{GJ\phi^2}{2L}$$

and for the elastic solid shaft the stored energy per unit volume is $u = \tau_{\max}^2/(4G)$, a quarter of the axial value because the stress is not uniform *(Hibbeler, Ch. 5)*. The strain energy is proportional to $1/GJ$ at a given torque, which is the form a board multiple-choice question usually takes.

### 2.4 Worked examples

> [!example] Worked Example 2. Hand wheel on a fixed shaft (Khurmi Example 5.2, p. 123)
> A steel shaft 35 mm in diameter and 1.2 m long is held rigidly at one end and has a hand wheel 500 mm in diameter keyed to the other end. $G = 80$ GPa. (1) What load applied tangent to the rim produces a torsional shear stress of 60 MPa? (2) How many degrees does the wheel turn?
>
> **Polar moment of inertia.**
> $J = \dfrac{\pi}{32}(35\ \text{mm})^4 = 147{,}324\ \text{mm}^4$
>
> **(1) Load.** $T = W R = W(250\ \text{mm})$, and $T/J = \tau/r$:
> $W = \dfrac{\tau J}{r R} = \dfrac{(60\ \text{N/mm}^2)(147{,}324\ \text{mm}^4)}{(17.5\ \text{mm})(250\ \text{mm})} = 2020\ \text{N}$
>
> **(2) Rotation.**
> $T = (2020.4\ \text{N})(250\ \text{mm}) = 505{,}109\ \text{N}\cdot\text{mm}$
> $\phi = \dfrac{TL}{GJ} = \dfrac{(505{,}109\ \text{N}\cdot\text{mm})(1200\ \text{mm})}{(80{,}000\ \text{N/mm}^2)(147{,}324\ \text{mm}^4)} = 0.05143\ \text{rad}$
> $\phi = 0.05143\times\dfrac{180}{\pi} = 2.95^\circ$
>
> > [!success] Answer
> > $W = 2020$ N; the wheel turns **2.95 degrees** (0.0514 rad).[^ex52-twist]

> [!example] Worked Example 3. Stepped shaft with two torques (board-style, SI)
> A steel shaft $ABC$ ($G = 80$ GPa) is fixed at $A$. Segment $AB$ is 0.9 m long and 60 mm in diameter; segment $BC$ is 0.6 m long and 45 mm in diameter. Torques of 2.0 kN$\cdot$m at $B$ and 0.8 kN$\cdot$m at $C$ act in the same sense. Find the maximum shear stress in each segment and the rotation of $C$.
>
> **Internal torques** (section $BC$, then section $AB$):
> $T_{BC} = 0.8\ \text{kN}\cdot\text{m}$, $T_{AB} = 0.8 + 2.0 = 2.8\ \text{kN}\cdot\text{m}$
>
> **Polar moments.**
> $J_{AB} = \dfrac{\pi}{32}(60)^4 = 1.2723\times10^{6}\ \text{mm}^4$, $J_{BC} = \dfrac{\pi}{32}(45)^4 = 4.0258\times10^{5}\ \text{mm}^4$
>
> **Stresses.**
> $\tau_{AB} = \dfrac{16(2.8\times10^6)}{\pi(60)^3} = 66.02\ \text{MPa}$
> $\tau_{BC} = \dfrac{16(0.8\times10^6)}{\pi(45)^3} = 44.71\ \text{MPa}$
>
> **Twists** (same sense, so they add):
> $\phi_{B/A} = \dfrac{(2.8\times10^6)(900)}{(80{,}000)(1.2723\times10^6)} = 0.02476\ \text{rad} = 1.418^\circ$
> $\phi_{C/B} = \dfrac{(0.8\times10^6)(600)}{(80{,}000)(4.0258\times10^5)} = 0.01490\ \text{rad} = 0.854^\circ$
> $\phi_C = 0.02476 + 0.01490 = 0.03966\ \text{rad}$
>
> > [!success] Answer
> > $\tau_{AB} = 66.0$ MPa (governs), $\tau_{BC} = 44.7$ MPa; rotation of $C$ = **2.27 degrees**. The thinner segment carries less torque and a lower stress here, so the larger diameter at the root is not wasted.

---

## 3. Power transmission

### 3.1 Power, torque and speed

A shaft turning at angular speed $\omega$ under torque $T$ transmits power $P = T\omega$. With the speed in revolutions per minute $N$ ($\omega = 2\pi N/60$) *(Khurmi p. 122)*:

$$P = \frac{2\pi N T}{60}\quad\text{(P in W, T in N}\cdot\text{m, N in rpm)}$$

Solving for the torque gives the working constants of the board:

| Power | Speed | Torque | Constant |
|---|---|---|---|
| P in kW | N in rpm | $T$ in N$\cdot$m | $T = 9549\,P/N$ |
| P in W | $f$ in rev/s (Hz) | $T$ in N$\cdot$m | $T = P/(2\pi f)$ |
| P in hp | N in rpm | $T$ in lb-in | $T = 63{,}025\,P/N$ |
| P in hp | N in rpm | $T$ in lb-ft | $T = 5252\,P/N$ |

The kW constant is $60{,}000/2\pi = 9549.3$. The hp constants follow from 1 hp $= 33{,}000$ ft-lb/min: $33{,}000/2\pi = 5252.1$ lb-ft and $\times 12 = 63{,}025$ lb-in. One hp is 745.7 W (the board commonly uses 0.746 kW); a **metric** horsepower (PS, 735.5 W) is a different unit and appears only when the problem says so.

![[3.3-06-power-torque-speed.png|620]]
*Left: a gear pair trades speed for torque at constant power. Right: torque falls as $1/N$ at constant power. Worked Example 4 data.*

> [!tip] Quick fact
> - $T$ (N$\cdot$m) $= 9549\,P_{\text{kW}}/N_{\text{rpm}}$; $T$ (lb-in) $= 63{,}025\,P_{\text{hp}}/N_{\text{rpm}}$.
> - At the same power, **low-speed shafts carry high torque**, so need larger diameters.
> - Through a gear pair, power is constant (less losses), speed ratio is inverse to the tooth-count ratio, torque ratio is the tooth-count ratio.
> - Pump or fan power: $P = \gamma Q H/\eta$ (water $\gamma = 9.81$ kN/m$^3$); the shaft power is the pump's input, so divide by efficiency.

### 3.2 Mean and maximum torque

Machine shafts do not deliver a perfectly steady torque. Khurmi sizes the shaft on the **maximum** torque, taken as a stated multiple of the mean torque computed from the power: $T_{\max} = 1.25\,T_{\text{mean}}$ in Example 5.1 and $1.2\,T_{\text{mean}}$ in Example 5.4 *(Khurmi pp. 122-124)*. Take the multiple from the problem; if none is given, use the mean torque.

### 3.3 Worked examples

> [!example] Worked Example 4. Pinion and gear shafts (board-style, SI)
> A motor delivers 75 kW at 1200 rpm to a pinion shaft. A gear pair reduces the speed to 300 rpm on the output shaft. Losses are neglected and the allowable shear stress is 50 MPa for both shafts. Find the torque and the minimum solid diameter of each shaft.
>
> **Torques.**
> $T_1 = \dfrac{60P}{2\pi N_1} = \dfrac{60(75{,}000\ \text{W})}{2\pi(1200\ \text{rpm})} = 596.8\ \text{N}\cdot\text{m}$
> $T_2 = T_1\dfrac{N_1}{N_2} = 596.8(4) = 2387.3\ \text{N}\cdot\text{m}$
>
> **Diameters**, $d = \sqrt[3]{16T/(\pi\tau)}$:
> $d_1 = \sqrt[3]{\dfrac{16(596{,}831\ \text{N}\cdot\text{mm})}{\pi(50\ \text{N/mm}^2)}} = 39.32\ \text{mm}$
> $d_2 = \sqrt[3]{\dfrac{16(2{,}387{,}324)}{\pi(50)}} = 62.42\ \text{mm}$
>
> > [!success] Answer
> > $T_1 = 597$ N$\cdot$m, $d_1 = 39.3$ mm; $T_2 = 2387$ N$\cdot$m, $d_2 = 62.4$ mm. The ratio $d_2/d_1 = 4^{1/3} = 1.587$: a fourfold torque needs 1.59 times the diameter at the same stress.

> [!example] Worked Example 5. Horsepower and rpm in English units (board-style)
> A shaft transmits 50 hp at 1750 rpm. The allowable shear stress is 8000 psi. Find the torque and the minimum diameter.
>
> $T = \dfrac{63{,}025\,P}{N} = \dfrac{63{,}025(50)}{1750} = 1800.7\ \text{lb-in}$
> $d = \sqrt[3]{\dfrac{16T}{\pi\tau}} = \sqrt[3]{\dfrac{16(1800.7\ \text{lb-in})}{\pi(8000\ \text{lb/in}^2)}} = 1.047\ \text{in}$
>
> > [!success] Answer
> > $T = 1801$ lb-in (203.5 N$\cdot$m, since 50 hp = 37.3 kW at 1750 rpm); $d = 1.05$ in, so a standard 1-1/16 in shaft or larger.

---

## 4. Design of shafts

### 4.1 Strength and stiffness

A shaft is designed against two limits and the **larger** diameter satisfies both *(Khurmi Example 5.3, p. 124)*:

| Limit | Condition | Solid shaft | Hollow shaft ($k$ known) |
|---|---|---|---|
| Strength | $\tau_{\max} \le \tau_{\text{all}}$ | $d = \sqrt[3]{\dfrac{16T}{\pi\tau}}$ | $d_o = \sqrt[3]{\dfrac{16T}{\pi\tau(1-k^4)}}$ |
| Stiffness | $\phi \le \phi_{\text{all}}$ | $d = \sqrt[4]{\dfrac{32TL}{\pi G\phi}}$ | $d_o = \sqrt[4]{\dfrac{32TL}{\pi G\phi(1-k^4)}}$ |

Stiffness governs for **long** or **lightly stressed** shafts (machine-tool spindles, line shafts with a twist limit of the order of a degree per metre or less); strength governs for short, highly stressed shafts. A shaft is normally rounded **up** to a standard size. Keys, keyways and couplings, and the combination of torsion with bending, are in [[Shaft Design]] and [[Keys and Couplings]].

### 4.2 Worked examples (Khurmi)

> [!example] Worked Example 6. Shaft for 100 kW at 160 rpm (Khurmi Example 5.1, p. 122)
> A shaft transmits 100 kW at 160 rpm. The maximum torque exceeds the mean by 25 percent. The allowable shear stress is 70 MPa. Find the diameter.
>
> $T_{\text{mean}} = \dfrac{60P}{2\pi N} = \dfrac{60(100{,}000\ \text{W})}{2\pi(160\ \text{rpm})} = 5968\ \text{N}\cdot\text{m}$
> $T_{\max} = 1.25(5968) = 7460\ \text{N}\cdot\text{m} = 7.460\times10^{6}\ \text{N}\cdot\text{mm}$
> $d^3 = \dfrac{16T_{\max}}{\pi\tau} = \dfrac{16(7.460\times10^6\ \text{N}\cdot\text{mm})}{\pi(70\ \text{N/mm}^2)} = 5.428\times10^{5}\ \text{mm}^3$
> $d = 81.6\ \text{mm}$
>
> > [!success] Answer
> > $d = 81.6$ mm (use 85 mm standard). Khurmi prints 81.5 mm.[^ex51-round]

> [!example] Worked Example 7. Strength and stiffness (Khurmi Example 5.3, pp. 123-124)
> A shaft transmits 97.5 kW at 180 rpm. The allowable shear stress is 60 MPa; the shaft must not twist more than 1 degree in 3 m. $G = 80$ GPa. Find the diameter.
>
> $T = \dfrac{60(97{,}500\ \text{W})}{2\pi(180)} = 5172.5\ \text{N}\cdot\text{m} = 5.1725\times10^{6}\ \text{N}\cdot\text{mm}$
>
> **Strength.**
> $d = \sqrt[3]{\dfrac{16(5.1725\times10^6)}{\pi(60)}} = \sqrt[3]{4.390\times10^{5}} = 76.0\ \text{mm}$
>
> **Stiffness**, $\phi = 1^\circ = 0.017453$ rad:
> $d = \sqrt[4]{\dfrac{32TL}{\pi G\phi}} = \sqrt[4]{\dfrac{32(5.1725\times10^6)(3000)}{\pi(80{,}000)(0.017453)}} = \sqrt[4]{1.132\times10^{8}} = 103.1\ \text{mm}$
>
> > [!success] Answer
> > Strength 76.0 mm, stiffness 103.1 mm. The larger governs: **$d = 105$ mm** (the book's standard size). Stiffness, not strength, controls, so the stress in the 105 mm shaft is far below 60 MPa.

> [!example] Worked Example 8. Hollow shaft, 600 kW at 110 rpm (Khurmi Example 5.4, pp. 124-125)
> A hollow shaft transmits 600 kW at 110 rpm, the maximum torque being 20 percent greater than the mean. The shear stress must not exceed 63 MPa and the twist must not exceed 1.4 degrees in 3 m. $k = d_i/d_o = 3/8$, $G = 84$ GPa. Find the external diameter.
>
> $T_{\text{mean}} = \dfrac{60(600{,}000)}{2\pi(110)} = 52{,}087\ \text{N}\cdot\text{m}$, $T_{\max} = 1.2(52{,}087) = 62{,}504\ \text{N}\cdot\text{m}$
> $1-k^4 = 1-(3/8)^4 = 0.98022$
>
> **Strength.**
> $d_o^3 = \dfrac{16T_{\max}}{\pi\tau(1-k^4)} = \dfrac{16(6.2504\times10^7)}{\pi(63)(0.98022)} = 5.155\times10^{6}\ \text{mm}^3$, $d_o = 172.7\ \text{mm}$
>
> **Stiffness**, $\phi = 1.4^\circ = 0.024435$ rad:
> $d_o^4 = \dfrac{32T_{\max}L}{\pi G\phi(1-k^4)} = \dfrac{32(6.2504\times10^7)(3000)}{\pi(84{,}000)(0.024435)(0.98022)} = 9.494\times10^{8}\ \text{mm}^4$, $d_o = 175.5\ \text{mm}$
>
> > [!success] Answer
> > $d_o = 175.5$ mm by stiffness (governs over 172.7 mm by strength); use **180 mm**, as the book does. $d_i = 3d_o/8 = 67.5$ mm. Khurmi gets 176.2 mm from rounded intermediate values.[^ex54-round]

### 4.3 Replacing a solid shaft by a hollow shaft

For the same material and the same length, the **weight** is proportional to the cross-sectional area and the **strength** (torque at a given stress) to $Z_p$. Replacing a solid shaft of diameter $d$ by a hollow shaft of the same strength requires

$$d_o^3(1-k^4) = d^3\quad\text{(equal strength)}\qquad d_o^2(1-k^2) = w\,d^2\quad\text{(weight ratio } w\text{)}$$

Dividing the first by the second and using $1-k^4 = (1-k^2)(1+k^2)$ gives $d_o(1+k^2) = d/w$. Eliminating $d_o$ leaves a quadratic in $k^2$. For half the weight ($w = 1/2$) it is $k^4 + 10k^2 - 7 = 0$, so $k^2 = -5 + \sqrt{32} = 0.6569$ and $d_o = 2d/(1+k^2)$; Worked Example 9 carries this through. For a weight ratio of 3/4 the same steps give a 6 in solid shaft replaced by a hollow shaft of $d_o = 6.18$ in and $d_i = 3.35$ in.

![[3.3-07-hollow-vs-solid.png|620]]
*Left: torque capacity and weight of a hollow shaft of the same outer diameter, relative to the solid shaft. Right: torque capacity of a hollow shaft of equal weight and material. Computed from $1-k^4$ and $1-k^2$.*

Removing the core costs little strength because the core carries the **lowest stress** (the stress is zero on the axis). At $k = 0.5$ the weight falls 25 percent and the torque capacity falls only 6.25 percent (a 4 in shaft with a 2 in hole). At equal weight a hollow shaft with $k = 0.6$ carries **1.70 times** the torque of the solid shaft, because the metal is moved to a larger radius where it works at a higher lever arm.

> [!example] Worked Example 9. Hollow shaft of equal strength and half the weight (board-style)
> A solid transmission shaft is 3.5 in in diameter. It is replaced by a hollow shaft of the same material and the same torsional strength, weighing half as much. Find the outside and inside diameters of the hollow shaft.
>
> Equal strength: $d_o^3(1-k^4) = d^3$. Half the weight: $d_o^2(1-k^2) = 0.5\,d^2$. Divide the first by the second:
> $d_o(1+k^2) = 2d$, so $d_o = \dfrac{2d}{1+k^2}$
> Substitute in the weight relation: $\dfrac{4(1-k^2)}{(1+k^2)^2} = 0.5$, so $(1+k^2)^2 = 8(1-k^2)$, $k^4 + 10k^2 - 7 = 0$
> $k^2 = \dfrac{-10+\sqrt{128}}{2} = 0.6569$, $k = 0.8105$
> $d_o = \dfrac{2(3.5\ \text{in})}{1.6569} = 4.225\ \text{in}$
> $d_i = k\,d_o = 0.8105(4.225) = 3.424\ \text{in}$
>
> > [!success] Answer
> > $d_o = 4.22$ in and $d_i = 3.42$ in. Check: $d_o^3(1-k^4) = 42.875 = (3.5)^3$ and $(d_o^2-d_i^2)/d^2 = 0.500$.

> [!example] Worked Example 10. Weight saved with a given outside diameter (board-style)
> A 68 mm solid shaft is replaced by a hollow shaft of equal torsional strength with an outside diameter of 90 mm. Find the inside diameter and the percentage of weight saved.
>
> Equal strength: $d_o^4 - d_i^4 = d^3 d_o$
> $d_i^4 = (90)^4 - (68)^3(90) = 65{,}610{,}000 - 28{,}299{,}000 \ \text{mm}^4$, hence $d_i = 78.16\ \text{mm}$
> Weight ratio $= \dfrac{d_o^2 - d_i^2}{d^2} = \dfrac{8100 - 6108.0}{4624} = 0.4307$
>
> > [!success] Answer
> > $d_i = 78.2$ mm; the hollow shaft weighs 43.1 percent of the solid one, a saving of **56.9 percent**.

> [!note] Weight only, or strength and weight?
> A problem that says "replace with a hollow shaft of **half the weight**" and also names the strength is the Worked Example 9 pair. A problem that gives only the weight and an outside diameter (for example a 25 mm solid shaft replaced by a 38 mm hollow shaft weighing half as much) fixes $d_i$ from the area alone: $d_i = \sqrt{38^2 - 0.5(25)^2} = 33.64$ mm. Read which conditions are given.


---

## 5. Shafts in series and in parallel

### 5.1 Series

When two shafts of different diameters are joined end to end and the driving torque acts at one end and the resisting torque at the other, they are **in series**. Each shaft transmits the **same torque**, and the **twists add** *(Khurmi p. 125)*:

$$\phi = \phi_1 + \phi_2 = \frac{T L_1}{G_1J_1} + \frac{T L_2}{G_2J_2}$$

For the same material $\phi = \dfrac{T}{G}\left(\dfrac{L_1}{J_1} + \dfrac{L_2}{J_2}\right)$. The stresses differ: the smaller shaft is the more highly stressed.

### 5.2 Parallel

When the driving torque $T$ is applied at the junction and the resisting torques $T_1$ and $T_2$ act at the far ends, the shafts are **in parallel** *(Khurmi p. 126)*. They share one twist and divide the torque:

$$\phi_1 = \phi_2,\qquad T = T_1 + T_2,\qquad \frac{T_1}{T_2} = \frac{G_1J_1/L_1}{G_2J_2/L_2}$$

The stiffer shaft ($GJ/L$ larger) takes the larger share. For the same material, $T_1/T_2 = (L_2/L_1)(J_1/J_2)$. This is a statically indeterminate arrangement and is the same problem as a shaft fixed at both ends (Section 6).

![[3.3-05-series-parallel-shafts.png|620]]
*Shafts in series (same torque, twists add) and in parallel (same twist, torques add). Khurmi Fig. 5.2, p. 126, redrawn.*

> [!tip] Quick fact
> - **Series:** same $T$, $\phi = \sum\phi_i$. Two shafts of equal length and material with a diameter ratio of 2 carry the same torque and their twists are in the ratio $2^4 = 16$.
> - **Parallel:** same $\phi$, $T = \sum T_i$, torque shared in proportion to $GJ/L$.
> - Gear-connected shafts: the twist of the driven shaft at the gear is the twist of the driver shaft at the gear multiplied by the inverse tooth ratio. Apply $\phi = TL/GJ$ to each shaft, then convert through the gear ratio.

### 5.3 Worked examples

> [!example] Worked Example 11. Steel shaft $ABCD$ with equal twist in each section (Khurmi Example 5.5, pp. 125-128)
> A steel shaft $ABCD$ of total length 3.5 m has three sections. $AB$ is hollow, 100 mm outside and 62.5 mm inside diameter; $BC$ is solid, 100 mm; $CD$ is solid, 87.5 mm. The twist is the same in each section. Find the length of each section, then the applied torque and the total twist when the maximum shear stress in the hollow portion is 47.5 MPa. $G = 82.5$ GPa.
>
> **Polar moments.**
> $J_1 = \dfrac{\pi}{32}\left[(100)^4 - (62.5)^4\right] = 8.319\times10^{6}\ \text{mm}^4$
> $J_2 = \dfrac{\pi}{32}(100)^4 = 9.817\times10^{6}\ \text{mm}^4$, $J_3 = \dfrac{\pi}{32}(87.5)^4 = 5.755\times10^{6}\ \text{mm}^4$
>
> **Equal twist, same $T$ and $G$**: $L/J$ is the same in every section, so $L_i \propto J_i$:
> $\dfrac{L_2}{L_1} = \dfrac{J_2}{J_1} = 1.1801$, $\dfrac{L_3}{L_1} = \dfrac{J_3}{J_1} = 0.6918$
> $L_1(1 + 1.1801 + 0.6918) = 3500\ \text{mm}$, so $L_1 = 1218.8\ \text{mm}$
> $L_2 = 1.1801(1218.8) = 1438.2\ \text{mm}$, $L_3 = 0.6918(1218.8) = 843.0\ \text{mm}$
>
> **Applied torque** from the hollow portion:
> $T = \dfrac{\pi}{16}\tau\,\dfrac{d_o^4 - d_i^4}{d_o} = \dfrac{\pi}{16}(47.5)\dfrac{(100)^4 - (62.5)^4}{100} = 7.903\times10^{6}\ \text{N}\cdot\text{mm}$
>
> **Twist of each section and total:**
> $\phi_1 = \dfrac{TL_1}{GJ_1} = \dfrac{(7.903\times10^6)(1218.8)}{(82{,}500)(8.319\times10^6)} = 0.01403\ \text{rad}$ (same in each section)
> $\phi = 3(0.01403) = 0.04210\ \text{rad} = 2.41^\circ$
>
> > [!success] Answer
> > $L_{AB} = 1219$ mm, $L_{BC} = 1438$ mm, $L_{CD} = 843$ mm; $T = 7903$ N$\cdot$m; total twist **2.41 degrees**. Khurmi prints 1439 mm, 842.2 mm, 7900 N$\cdot$m and 2.406 degrees from rounded ratios.[^ex55-round]

> [!example] Worked Example 12. Two shafts in parallel (board-style)
> A torque of 3 kN$\cdot$m is applied at the junction of two steel shafts whose far ends are fixed. Shaft 1 is 50 mm in diameter and 1.0 m long; shaft 2 is 40 mm in diameter and 0.8 m long. Find the torque in each shaft, the shear stresses and the twist at the junction. $G = 80$ GPa.
>
> **Stiffness ratio**, $J = \pi d^4/32$:
> $\dfrac{J_1}{L_1} = \dfrac{613{,}592\ \text{mm}^4}{1000\ \text{mm}} = 613.6\ \text{mm}^3$, $\dfrac{J_2}{L_2} = \dfrac{251{,}327}{800} = 314.2\ \text{mm}^3$
> $\dfrac{T_1}{T_2} = \dfrac{613.6}{314.2} = 1.953$
>
> **Shares**, $T_1 + T_2 = 3.0$ kN$\cdot$m:
> $T_2 = \dfrac{3.0}{1 + 1.953} = 1.016\ \text{kN}\cdot\text{m}$, $T_1 = 1.984\ \text{kN}\cdot\text{m}$
>
> **Stresses and twist.**
> $\tau_1 = \dfrac{16(1.984\times10^6)}{\pi(50)^3} = 80.84\ \text{MPa}$, $\tau_2 = \dfrac{16(1.016\times10^6)}{\pi(40)^3} = 80.84\ \text{MPa}$
> $\phi = \dfrac{T_1L_1}{GJ_1} = \dfrac{(1.984\times10^6)(1000)}{(80{,}000)(613{,}592)} = 0.04042\ \text{rad} = 2.32^\circ$
>
> > [!success] Answer
> > $T_1 = 1.98$ kN$\cdot$m, $T_2 = 1.02$ kN$\cdot$m; $\tau = 80.8$ MPa in both shafts; junction twist 2.32 degrees. The two stresses are equal because $L/d$ is the same (20) for both; in general they differ.

---

## 6. Statically indeterminate torsion members

A torsion member is **statically indeterminate** when the torque equilibrium equations alone cannot give the internal torques: a shaft fixed at both ends, or a core and tube joined so that they twist together. The method is the one used for axial members in [[Axial Loading]], with torque for force and twist for elongation *(Hibbeler, Ch. 5)*:

1. **Equilibrium.** Write the moment balance about the shaft axis. It gives one equation with two unknown reactions.
2. **Compatibility.** State the geometric condition: the total twist between the supports is zero (fixed ends), or the twist of the core equals the twist of the tube (bonded members).
3. **Torque-twist.** Write each twist as $TL/GJ$ and solve the two equations together.

### 6.1 Shaft fixed at both ends

A uniform shaft of length $L$ is fixed at $A$ and $B$ and carries a torque $T$ at a section distance $a$ from $A$ and $b = L-a$ from $B$. Equilibrium: $T_A + T_B = T$. Compatibility: the twist of $AC$ ($T_Aa/GJ$) equals the twist of $CB$ in the opposite sense ($T_Bb/GJ$). Hence

$$T_A = \frac{T\,b}{L},\qquad T_B = \frac{T\,a}{L}$$

The **nearer** support takes the **larger** share, since the shorter segment is stiffer. At the mid-point each support takes $T/2$.

![[3.3-08-fixed-fixed-shaft.png|620]]
*Shaft fixed at both ends with a torque at an intermediate section, and its internal torque diagram (Worked Example 13). Hibbeler, Ch. 5, redrawn.*

> [!example] Worked Example 13. Fixed-fixed shaft (board-style)
> A steel shaft ($G = 80$ GPa) 50 mm in diameter and 2.4 m long is fixed at both ends. A torque of 3 kN$\cdot$m is applied 0.9 m from end $A$. Find the end reactions, the maximum shear stress and the rotation of the load section.
>
> $a = 0.9$ m, $b = 1.5$ m
> $T_A = \dfrac{Tb}{L} = \dfrac{3(1.5)}{2.4} = 1.875\ \text{kN}\cdot\text{m}$, $T_B = \dfrac{3(0.9)}{2.4} = 1.125\ \text{kN}\cdot\text{m}$
> $J = \dfrac{\pi}{32}(50)^4 = 6.136\times10^{5}\ \text{mm}^4$
> $\tau_{AC} = \dfrac{16(1.875\times10^6)}{\pi(50)^3} = 76.39\ \text{MPa}$, $\tau_{CB} = \dfrac{16(1.125\times10^6)}{\pi(50)^3} = 45.84\ \text{MPa}$
> $\phi_C = \dfrac{T_Aa}{GJ} = \dfrac{(1.875\times10^6)(900)}{(80{,}000)(6.136\times10^5)} = 0.03438\ \text{rad}$
>
> > [!success] Answer
> > $T_A = 1.875$ kN$\cdot$m, $T_B = 1.125$ kN$\cdot$m (sum 3.0, check); $\tau_{\max} = 76.4$ MPa in $AC$; the load section turns **1.97 degrees**.

### 6.2 Core and tube bonded together

If a bar of one material is inside a tube of another and they are bonded, the two carry torques $T_1$ and $T_2$ with $T_1 + T_2 = T$ and have the **same twist**: $T_1L/G_1J_1 = T_2L/G_2J_2$. The torque divides in proportion to the **torsional rigidity** $GJ$:

$$T_1 = T\,\frac{G_1J_1}{G_1J_1 + G_2J_2}$$

The shear **strain** $\gamma = \rho\phi/L$ is continuous across the interface and linear in $\rho$ for the whole section. The shear **stress** $\tau = G\gamma$ jumps at the interface by the ratio of the moduli: the stiffer material is the more highly stressed.

![[3.3-09-composite-shaft.png|620]]
*Bonded steel core and aluminium tube: continuous strain, discontinuous stress (Worked Example 14). Hibbeler, Ch. 5, redrawn.*

> [!example] Worked Example 14. Steel core in an aluminium tube (board-style)
> A solid steel shaft of 40 mm diameter ($G_s = 80$ GPa) is bonded inside an aluminium tube of 40 mm inside and 60 mm outside diameter ($G_a = 26$ GPa). A torque of 2 kN$\cdot$m acts on the composite. Find the stress in each material and the twist per metre.
>
> $J_s = \dfrac{\pi}{32}(40)^4 = 2.513\times10^{5}\ \text{mm}^4$, $J_a = \dfrac{\pi}{32}\left[(60)^4-(40)^4\right] = 1.0210\times10^{6}\ \text{mm}^4$
> $G_sJ_s = 2.011\times10^{10}$, $G_aJ_a = 2.655\times10^{10}\ \text{N}\cdot\text{mm}^2$
> $T_s = 2\ \text{kN}\cdot\text{m}\,\dfrac{2.011\times10^{10}}{2.011\times10^{10} + 2.655\times10^{10}} = 0.862\ \text{kN}\cdot\text{m}$, $T_a = 1.138\ \text{kN}\cdot\text{m}$
> $\tau_{s,\max} = \dfrac{T_s(20)}{J_s} = \dfrac{(0.862\times10^6)(20)}{2.513\times10^5} = 68.59\ \text{MPa}$
> $\tau_{a,\text{inner}} = \dfrac{T_a(20)}{J_a} = 22.29\ \text{MPa}$, $\tau_{a,\max} = \dfrac{T_a(30)}{J_a} = 33.44\ \text{MPa}$
> $\dfrac{\phi}{L} = \dfrac{T_s}{G_sJ_s} = \dfrac{0.862\times10^6}{2.011\times10^{10}} = 4.287\times10^{-5}\ \text{rad/mm} = 2.46^\circ/\text{m}$
>
> **Check.** At $\rho = 20$ mm the strains agree: $68.59/80{,}000 = 22.29/26{,}000 = 8.57\times10^{-4}$.
>
> > [!success] Answer
> > Steel 68.6 MPa (maximum), aluminium 33.4 MPa (maximum, outer surface) and 22.3 MPa at the interface; twist 2.46 degrees per metre.

---

## 7. Stress concentration at a shoulder fillet

The torsion formula assumes a uniform section. Near a **shoulder fillet**, a keyway, a cross hole or a groove the stress flow is disturbed and the stress rises locally above the nominal value. The ratio is the **stress concentration factor**

$$K_t = \frac{\tau_{\max}}{\tau_{\text{nom}}},\qquad \tau_{\text{nom}} = \frac{T c}{J}\ \text{ evaluated on the smaller section}$$

For a stepped shaft $K_t$ depends on the diameter ratio $D/d$ and on the fillet radius ratio $r/d$; it **falls as $r/d$ rises** and is read from published charts *(Hibbeler, Ch. 5)*. The effect is local (it dies out about one diameter from the step, Saint-Venant's principle, see [[Axial Loading]]) and is applied for **fatigue and brittle** materials. In a ductile material under a **static** load the local yield redistributes the stress and the nominal stress is usually used. Fatigue design and the effect of keyways are in [[Shaft Design]] and [[Variable Stresses and Fatigue]].

![[3.3-10-shoulder-fillet-concentration.png|620]]
*Stepped shaft with a fillet, and a schematic of the local stress peak. The peak height $K_t = 1.4$ is the value used in Worked Example 15. Hibbeler, Ch. 5, redrawn.*

> [!tip] Quick fact
> - $\tau_{\max} = K_t\,Tc/J$, with $c$ and $J$ of the **smaller** diameter.
> - $K_t$ rises as the fillet radius shrinks and as $D/d$ rises; a larger fillet radius is the cheapest remedy.
> - Static ductile design usually ignores $K_t$; fatigue and brittle design apply it.

> [!example] Worked Example 15. Shoulder fillet (board-style; the factor is given)
> A stepped shaft has $D = 60$ mm and $d = 40$ mm with a fillet of radius $r = 4$ mm ($D/d = 1.5$, $r/d = 0.1$). It carries 1.2 kN$\cdot$m. Using a chart value $K_t = 1.4$, find the nominal and maximum stress and the torque the shaft can carry if the allowable stress is 90 MPa.
>
> $\tau_{\text{nom}} = \dfrac{16T}{\pi d^3} = \dfrac{16(1.2\times10^6)}{\pi(40)^3} = 95.49\ \text{MPa}$
> $\tau_{\max} = K_t\tau_{\text{nom}} = 1.4(95.49) = 133.7\ \text{MPa}$
> $T_{\text{all}} = \dfrac{\pi d^3\tau_{\text{all}}}{16K_t} = \dfrac{\pi(40)^3(90)}{16(1.4)} = 8.08\times10^{5}\ \text{N}\cdot\text{mm}$
>
> > [!success] Answer
> > Nominal 95.5 MPa, peak 133.7 MPa. With the concentration the allowable torque is **0.808 kN$\cdot$m**, against 1.131 kN$\cdot$m if $K_t$ were ignored. The value $K_t = 1.4$ is read approximately from a chart and is taken as given here.

---

## 8. Inelastic torsion and residual stress

Above the yield shear stress $\tau_Y$ the outer fibres yield and the stress distribution is no longer linear. For an **elastic, perfectly plastic** material the shear strain is still linear in the radius (plane sections remain plane), but the stress stops at $\tau_Y$ for $\rho \ge \rho_Y$, the radius of the **elastic core** *(Hibbeler, Ch. 5)*. For a solid shaft of radius $c$:

| Stage | Torque |
|---|---|
| Yield torque, $\rho_Y = c$ | $T_Y = \dfrac{\pi}{2}\tau_Yc^3 = \tau_Y J/c$ |
| Elastic-plastic | $T = \dfrac{\pi\tau_Y}{6}\left(4c^3 - \rho_Y^3\right) = \dfrac{4}{3}T_Y\left(1 - \dfrac{\rho_Y^3}{4c^3}\right)$ |
| Fully plastic, $\rho_Y \to 0$ | $T_p = \dfrac{2\pi}{3}\tau_Yc^3 = \dfrac{4}{3}T_Y$ |

The **shape factor** for a solid circular shaft is $T_p/T_Y = 4/3$; for a hollow shaft it is smaller (about 1.17 for $k = 2/3$) because less material lies near the axis. If the torque is removed, the shaft recovers **elastically**: the stress change is linear, $T\rho/J$, and subtracting it from the loaded distribution leaves a **residual stress** pattern that is self-equilibrating (zero net torque). The surface residual stress is of **opposite sign** to the loading stress.

![[3.3-11-elastic-plastic-residual.png|620]]
*Stress distribution at the yield torque, in the elastic-plastic range, at the limit torque, and the residual stress after unloading from $T_p$ (Worked Example 16). Hibbeler, Ch. 5, redrawn.*

> [!example] Worked Example 16. Elastic-plastic shaft (board-style)
> A solid shaft of 50 mm diameter has $\tau_Y = 150$ MPa. Find $T_Y$ and $T_p$. Then find the torque that leaves an elastic core of radius 15 mm, and the residual stresses after that torque is removed.
>
> $J = \dfrac{\pi}{32}(50)^4 = 6.136\times10^{5}\ \text{mm}^4$, $c = 25$ mm
> $T_Y = \dfrac{\tau_YJ}{c} = \dfrac{(150)(6.136\times10^5)}{25} = 3.682\times10^{6}\ \text{N}\cdot\text{mm}$
> $T_p = \dfrac{4}{3}T_Y = 4.909\times10^{6}\ \text{N}\cdot\text{mm}$
> $T = \dfrac{\pi(150)}{6}\left[4(25)^3 - (15)^3\right] = 4.644\times10^{6}\ \text{N}\cdot\text{mm}$, which is $1.261\,T_Y$
>
> **Residual stress** after removal of $T = 4.644$ kN$\cdot$m, $\tau_{\text{rec}} = T\rho/J$:
> at $\rho = 15$ mm: $150 - 113.5 = +36.5$ MPa; at $\rho = 25$ mm: $150 - 189.2 = -39.2$ MPa; at the centre: 0.
>
> > [!success] Answer
> > $T_Y = 3.68$ kN$\cdot$m, $T_p = 4.91$ kN$\cdot$m, $T = 4.64$ kN$\cdot$m for a 15 mm core. Residual stress is $-39.2$ MPa at the surface and $+36.5$ MPa at the edge of the former core. The unloading is elastic because the stress change, at most 189.2 MPa, is below $2\tau_Y = 300$ MPa. After unloading from $T_p$ the surface residual stress is $-\tau_Y/3$.

---

## 9. Non-circular sections

### 9.1 Warping

A shaft of non-circular section does not keep plane sections plane: the cross-section **warps** and the stress is **not** proportional to the distance from the centre. The corners of a rectangle are unstressed (a stress at the corner would need a stress on the free faces), and the maximum stress occurs at the **middle of the longest side**. The torsion formula $Tc/J$ must not be applied. The exact solution comes from the theory of elasticity (St. Venant) and is given in tables *(Hibbeler, Ch. 5; Timoshenko, Strength of Materials)*.

### 9.2 Rectangular bar

For a rectangle of long side $b$ and short side $t$:

$$\tau_{\max} = \frac{T}{\alpha\,b\,t^2}\ \text{(at the middle of the long side)},\qquad \phi = \frac{TL}{\beta\,b\,t^3\,G}$$

| $b/t$ | 1 | 1.5 | 2 | 3 | 4 | 5 | 10 | $\infty$ |
|---|---|---|---|---|---|---|---|---|
| $\alpha$ | 0.208 | 0.231 | 0.246 | 0.267 | 0.282 | 0.292 | 0.312 | 0.333 |
| $\beta$ | 0.141 | 0.196 | 0.229 | 0.263 | 0.281 | 0.291 | 0.312 | 0.333 |

The values (computed here from the series solution) agree with the standard tables. For a square ($b = t = a$), $\tau_{\max} = T/(0.208\,a^3) = 4.8T/a^3$ and $\phi = 7.1\,TL/(Ga^4)$. For a thin strip ($b/t$ large) $\alpha = \beta = 1/3$, so $\tau_{\max} = 3T/(bt^2)$ and $J_{\text{eff}} = bt^3/3$.

![[3.3-12-rectangular-bar-torsion.png|620]]
*Shear flow in a rectangular bar, and the coefficients $\alpha$ and $\beta$ against $b/t$, computed from the series solution.*

### 9.3 Elliptical and other sections

For an elliptical section of semi-axes $a$ (major) and $b$ (minor):

$$\tau_{\max} = \frac{2T}{\pi a b^2}\ \text{(at the ends of the minor axis)},\qquad \phi = \frac{TL\left(a^2+b^2\right)}{\pi a^3b^3G}$$

For an equilateral triangle of side $a$, $\tau_{\max} = 20T/a^3$ and $\phi = 46\,TL/(a^4G)$ *(Hibbeler, Ch. 5)*. For **thin-walled open sections** made of strips of length $b_i$ and thickness $t_i$:

$$J_{\text{eff}} = \sum \frac{b_i\,t_i^3}{3},\qquad \tau_{\max} = \frac{T\,t_{\max}}{J_{\text{eff}}},\qquad \phi = \frac{TL}{GJ_{\text{eff}}}$$

which is very weak and flexible compared with a closed section of the same material (Section 10).

> [!example] Worked Example 17. Rectangular bar against a round bar of equal area (board-style)
> A steel bar ($G = 80$ GPa) of 60 mm by 20 mm carries a torque of 1 kN$\cdot$m. Find the maximum stress and the twist per metre, and compare with a round bar of the same cross-sectional area. Also find the stress in an elliptical bar of semi-axes 30 mm and 15 mm under the same torque.
>
> **Rectangle**, $b/t = 3$, $\alpha = 0.2672$, $\beta = 0.2633$:
> $\tau_{\max} = \dfrac{T}{\alpha bt^2} = \dfrac{10^6}{(0.2672)(60)(20)^2} = 155.9\ \text{MPa}$
> $\dfrac{\phi}{L} = \dfrac{T}{\beta bt^3G} = \dfrac{10^6}{(0.2633)(60)(20)^3(80{,}000)} = 9.89\times10^{-5}\ \text{rad/mm} = 5.67^\circ/\text{m}$
>
> **Round bar of area 1200 mm$^2$**, $d = \sqrt{4(1200)/\pi} = 39.09$ mm:
> $\tau = \dfrac{16T}{\pi d^3} = 85.3\ \text{MPa}$, $\dfrac{\phi}{L} = \dfrac{T}{GJ} = 3.13^\circ/\text{m}$
>
> **Ellipse**, $a = 30$, $b = 15$:
> $\tau_{\max} = \dfrac{2T}{\pi ab^2} = \dfrac{2(10^6)}{\pi(30)(15)^2} = 94.3\ \text{MPa}$, $\dfrac{\phi}{L} = 2.81^\circ/\text{m}$
>
> > [!success] Answer
> > Rectangle: 155.9 MPa and 5.67 degrees per metre. The round bar of equal area has 85.3 MPa and 3.13 degrees per metre: the rectangle is about **1.8 times** as highly stressed and 1.8 times as flexible. The thin-strip formula ($3T/bt^2 = 125$ MPa) underestimates the stress because $b/t = 3$ is not thin.

---

## 10. Thin-walled closed tubes

### 10.1 Shear flow and Bredt's formula

A **closed** thin-walled tube of any shape and varying wall thickness $t$ carries torque by a circulating **shear flow** $q$, the shear force per unit length of the wall:

$$q = \tau\,t$$

Equilibrium of a short element of wall shows that $q$ is **constant around the tube**, so the stress is **largest where the wall is thinnest**. Taking moments of $q\,ds$ about any point gives $T = 2A_mq$, where $A_m$ is the area enclosed by the **mid-line** of the wall *(Hibbeler, Ch. 5)*:

$$q = \frac{T}{2A_m},\qquad \tau = \frac{T}{2\,t\,A_m}\ \text{(Bredt-Batho)}$$

The strain energy gives the twist

$$\phi = \frac{T\,L}{4A_m^2G}\oint\frac{ds}{t}\ \underset{t\ \text{const}}{=}\ \frac{T\,L\,p_m}{4A_m^2\,G\,t}$$

where $p_m$ is the length of the mid-line.

![[3.3-13-thin-walled-shear-flow.png|620]]
*Constant shear flow around a closed thin-walled tube, and an open (slit) section of the same wall for comparison. Hibbeler, Ch. 5, redrawn.*

> [!tip] Quick fact
> - $q = \tau t$ is constant around a single-cell tube; $\tau_{\max}$ is at the **thinnest** wall: $\tau_{\max} = T/(2t_{\min}A_m)$.
> - $A_m$ is the area enclosed by the **mid-line**, not the outer outline.
> - A closed section is far stiffer and stronger in torsion than the same section with a slit; open sections follow $J = \sum bt^3/3$ (Section 9.3).
> - For a thin circular tube, $A_m = \pi r_m^2$ and $\tau = T/(2\pi r_m^2t)$, the same as $Tc/J$ with $J \approx 2\pi r_m^3t$.

> [!example] Worked Example 18. Rectangular tube, closed and slit (board-style)
> A tube of rectangular section has a mid-line measuring 90 mm by 40 mm and a uniform wall of 4 mm. It carries 3 kN$\cdot$m over a length of 1.5 m. $G = 80$ GPa. Find the shear stress and the twist. Compare with the same tube slit along its length.
>
> $A_m = 90(40) = 3600\ \text{mm}^2$, $p_m = 2(90+40) = 260\ \text{mm}$
> $q = \dfrac{T}{2A_m} = \dfrac{3\times10^6\ \text{N}\cdot\text{mm}}{2(3600\ \text{mm}^2)} = 416.7\ \text{N/mm}$
> $\tau = \dfrac{q}{t} = \dfrac{416.7}{4} = 104.2\ \text{MPa}$
> $\phi = \dfrac{TLp_m}{4A_m^2Gt} = \dfrac{(3\times10^6)(1500)(260)}{4(3600)^2(80{,}000)(4)} = 0.07053\ \text{rad} = 4.04^\circ$
>
> **Slit tube** (a strip of length 260 mm and thickness 4 mm): $J = \dfrac{260(4)^3}{3} = 5547\ \text{mm}^4$
> $\tau_{\text{slit}} = \dfrac{Tt}{J} = \dfrac{(3\times10^6)(4)}{5547} = 2163\ \text{MPa}$ and $\phi_{\text{slit}} = \dfrac{TL}{GJ}$, which is 144 times the closed value.
>
> > [!success] Answer
> > Closed tube: $q = 416.7$ N/mm, $\tau = 104.2$ MPa, twist 4.04 degrees. Slitting the tube multiplies the stress by **20.8** and the twist by **144**. The slit stress is far beyond any yield stress; it is quoted only as the elastic ratio.

> [!example] Worked Example 19. Tube with two wall thicknesses (board-style)
> The same tube has the two 90 mm walls 4 mm thick and the two 40 mm walls 6 mm thick. Find the maximum stress and the twist for $T = 3$ kN$\cdot$m and $L = 1.5$ m.
>
> $\oint\dfrac{ds}{t} = 2\dfrac{90}{4} + 2\dfrac{40}{6} = 45 + 13.33 = 58.33$
> $\tau_{\max} = \dfrac{q}{t_{\min}} = \dfrac{416.7}{4} = 104.2\ \text{MPa}$ (thin wall), $\tau = \dfrac{416.7}{6} = 69.4\ \text{MPa}$ (thick wall)
> $\phi = \dfrac{TL}{4A_m^2G}\oint\dfrac{ds}{t} = \dfrac{(3\times10^6)(1500)(58.33)}{4(3600)^2(80{,}000)} = 0.06330\ \text{rad} = 3.63^\circ$
>
> > [!success] Answer
> > $\tau_{\max} = 104.2$ MPa in the 4 mm walls; twist 3.63 degrees. Thickening the short walls lowered the twist by 10 percent but left the maximum stress unchanged, since the thinnest wall still governs.

> [!note] How accurate is Bredt's formula?
> Bredt's formula gives the **average** stress across the wall. For a circular tube of 25 mm mean radius and 3 mm wall under 3 kN$\cdot$m it gives 254.6 MPa; the exact $Tc/J$ at the outer surface (radius 26.5 mm) is 269.0 MPa, 5.6 percent higher. The thinner the wall, the smaller the difference.

---

## 11. The close-coiled helical spring as a torsion member

A close-coiled helical spring of mean coil diameter $D = 2R$, wire diameter $d$ and $n$ active coils carries an axial load $P$. A section cut through the wire is acted on by a torque $T = PR$ about the wire axis and a transverse shear $P$. To a first approximation the wire is a **straight bar in torsion** of length $\pi D n$ *(Hibbeler, Ch. 5)*:

$$\tau = \frac{16\,T}{\pi d^3} = \frac{8\,P\,D}{\pi d^3}$$

The twist of the wire is $\phi = TL_w/GJ$ with $L_w = \pi D n$, and the axial deflection is that rotation times the arm $R$:

$$\delta = \phi R = \frac{(PR)(\pi Dn)}{G\,(\pi d^4/32)}\,R = \frac{8\,P\,D^3\,n}{G\,d^4}$$

![[3.3-14-helical-spring-wire-torsion.png|620]]
*A coil of a close-coiled spring: the wire carries a torque $PR$ and is a bar in torsion. Hibbeler, Ch. 5, redrawn.*

The direct shear $P/A$ and the curvature of the wire raise the stress at the inside of the coil; they are included by the **Wahl factor** $K_w = \dfrac{4C-1}{4C-4} + \dfrac{0.615}{C}$ with the spring index $C = D/d$, or by the shear factor $K_s = 1 + 0.5/C$ for direct shear only. Spring materials, ends, buckling and design are in [[Mechanical Springs]].

> [!example] Worked Example 20. Torsion in a spring wire (board-style)
> A close-coiled helical spring has $d = 10$ mm, $D = 80$ mm and $n = 8$ active coils, $G = 80$ GPa. Find the wire stress and the deflection under $P = 200$ N, and the spring rate.
>
> $\tau = \dfrac{8PD}{\pi d^3} = \dfrac{8(200\ \text{N})(80\ \text{mm})}{\pi(10\ \text{mm})^3} = 40.74\ \text{MPa}$
> $\delta = \dfrac{8PD^3n}{Gd^4} = \dfrac{8(200)(80)^3(8)}{(80{,}000)(10)^4} = 8.192\ \text{mm}$
> $k = \dfrac{P}{\delta} = \dfrac{200}{8.192} = 24.41\ \text{N/mm}$
>
> **As a torsion member:** $T = PR = (200)(40) = 8000$ N$\cdot$mm, $L_w = \pi(80)(8) = 2010.6$ mm, $\phi = \dfrac{(8000)(2010.6)}{(80{,}000)(\pi/32)(10)^4} = 0.2048$ rad, and $\phi R = 0.2048(40) = 8.192$ mm, the same.
>
> **Corrected stress**: $C = 8$, $K_w = 1.184$, so $\tau = 1.184(40.74) = 48.2$ MPa; with $K_s = 1.0625$ it is 43.3 MPa.
>
> > [!success] Answer
> > $\tau = 40.7$ MPa (48.2 MPa with the Wahl factor), $\delta = 8.19$ mm, $k = 24.4$ N/mm.

---

## 12. Khurmi exercises and board-style problems


![[3.3-15-strength-vs-stiffness-diameter.png|560]]
*Stress and twist against diameter for the shaft of Worked Example 7: the diameter must satisfy both limits.*

> [!example] Worked Example 21. Khurmi Exercises 1, 3, 4 and 5 (p. 175)
> **Exercise 1.** A steel shaft of 50 mm diameter and 500 mm length is twisted by 1100 N$\cdot$m through a total angle of 0.6 degrees. Find the maximum shear stress and the modulus of rigidity.
> $\tau = \dfrac{16T}{\pi d^3} = \dfrac{16(1.1\times10^6)}{\pi(50)^3} = 44.82\ \text{MPa}$
> $G = \dfrac{TL}{J\phi} = \dfrac{(1.1\times10^6)(500)}{(6.136\times10^5)(0.010472)} = 85{,}596\ \text{N/mm}^2 = 85.6\ \text{GPa}$
>
> **Exercise 3.** Shaft for 90 kW at 180 rpm, $\tau \le 70$ MPa, maximum torque 40 percent above the mean; $G = 90$ GPa. Twist over 2 m.
> $T_{\max} = 1.4\left(\dfrac{60(90{,}000)}{2\pi(180)}\right) = 1.4(4774.6) = 6684\ \text{N}\cdot\text{m}$
> $d = \sqrt[3]{\dfrac{16(6.684\times10^6)}{\pi(70)}} = 78.6\ \text{mm}$, use 80 mm
> $\phi = \dfrac{(6.684\times10^6)(2000)}{(90{,}000)(\pi/32)(80)^4} = 0.03694\ \text{rad} = 2.117^\circ$
>
> **Exercise 4.** Hollow shaft for 11.2 MW at 300 rpm, $\tau \le 80$ MPa, $k = 3/4$.
> $T = \dfrac{60(11.2\times10^6)}{2\pi(300)} = 356.5\ \text{kN}\cdot\text{m}$
> $d_o = \sqrt[3]{\dfrac{16(3.565\times10^8)}{\pi(80)(1-0.75^4)}} = 321.4\ \text{mm}$, $d_i = 241.1\ \text{mm}$
>
> **Exercise 5.** Compare the weights of a hollow shaft ($d_i = \tfrac23 d_o$) and a solid shaft that carry the same torque at the same stress.
> $d_o^3(1-k^4) = d^3$, $k = 2/3$: $d_o/d = 1.0759$
> Weight ratio $= \dfrac{d_o^2(1-k^2)}{d^2} = (1.1576)(0.5556) = 0.643$
>
> > [!success] Answer
> > 1: 44.8 MPa, 85.6 GPa.[^ex1-units] 3: 78.6 mm, use 80 mm; 2.12 degrees. 4: $d_o = 321$ mm, $d_i = 241$ mm (book 320 and 240 mm). 5: **0.643**.[^ex5-weight] Exercise 2 (100 kW at 180 rpm, 60 MPa, 1 degree in 3 m, $G = 80$ GPa) gives 76.6 mm by strength and 103.8 mm by stiffness, so 105 mm as in Worked Example 7.

> [!example] Worked Example 22. Board-style problems with answers
> The relations of Sections 1 to 4, one line each.
>
> | Problem | Working | Answer |
> |---|---|---|
> | A centrifugal pump delivers 3000 L/min at a head of 10 m, efficiency 68 percent, 600 rpm. Shear stress in a 35 mm shaft? | $P = 9.81(0.05)(10)/0.68 = 7.213$ kW; $T = 9549(7.213)/600 = 114.8$ N$\cdot$m; $\tau = 16T/\pi d^3$ | 13.64 MPa |
> | A force of 5 kN acts tangent to a 60 cm pulley on a 5 cm steel shaft, $G = 83$ GPa. Twist per metre? | $T = 5000(0.3) = 1500$ N$\cdot$m; $\phi/L = T/GJ = 1500/[(83\times10^9)(\pi/32)(0.05)^4]$ | 1.69 deg/m |
> | A tubular shaft (30 mm inside, 42 mm outside) transmits 80 kW; $\tau \le 50$ MPa. Frequency of rotation? | $T = \tau J/c = 538.0$ N$\cdot$m; $f = P/(2\pi T)$ | 23.67 Hz (1420 rpm) |
> | A 100 mm shaft, 1.75 m long, has a twisting moment of $5.5\times10^6$ N$\cdot$mm, $G = 85{,}000$ N/mm$^2$. Twist? | $\phi = TL/GJ$ | 0.661 deg |
> | A hollow shaft is 5 in outside and 3 in inside diameter. Polar section modulus? | $\dfrac{\pi}{16}\dfrac{5^4-3^4}{5}$ | 21.36 in$^3$ |
> | A 1.5 in shaft carries 10 hp at 150 rpm. Stress? | $T = 63{,}025(10)/150 = 4202$ lb-in; $16T/\pi d^3$ | 6340 psi |
> | A 4 in shaft has a 2 in hole. Weight and torque lost? | $1-k^2 = 0.75$, $1-k^4 = 0.9375$ | 25 percent weight, 6.25 percent torque |
> | A 6 in solid shaft is replaced by a hollow shaft of 3/4 the weight and the same strength. Outside diameter? | $(1-k^2) = 0.75^3(1+k^2)^2$, $k^2 = 0.2938$, $d_o = d/[0.75(1+k^2)]$ | 6.18 in ($d_i = 3.35$ in) |
> | A 3 in solid shaft replaces a hollow shaft of 4 in outside diameter at equal strength. Inside diameter of the hollow shaft? | $d_i^4 = d_o^4 - d^3d_o = 256 - 108$ | 3.49 in |
> | A solid shaft turns at 100 rpm and carries 110 N$\cdot$m at 40 MPa. Minimum diameter? | $d = \sqrt[3]{16T/\pi\tau}$ | 24.1 mm |
> | A shaft carries 38,000 lb-in at 10,000 psi. Diameter? | $\sqrt[3]{16(38{,}000)/(\pi)(10{,}000)} = 2.685$ in | 2-3/4 in standard |

---

## 13. Self-checks

> [!question]- 1. Why does a hollow shaft carry almost as much torque as a solid shaft of the same outside diameter?
> > [!success]- Answer
> > The stress varies linearly from zero on the axis, so the core is nearly unstressed and contributes little to the torque: $T = \tau_{\max}Z_p$ with $Z_p \propto (1-k^4)$, against $1-k^2$ for the weight. At $k = 0.5$ the torque falls 6.25 percent and the weight 25 percent. For equal weight the hollow shaft is stronger by $(1-k^4)/(1-k^2)^{3/2}$, which is 1.70 at $k = 0.6$.

> [!question]- 2. A solid shaft's diameter is doubled. How do the stress, the twist and the strain energy at the same torque change?
> > [!success]- Answer
> > $\tau \propto 1/d^3$ falls to 1/8. $\phi \propto 1/d^4$ falls to 1/16. $U = T^2L/2GJ$ also falls to 1/16. The maximum torque at the same stress rises eightfold.

> [!question]- 3. Can $\tau = Tc/J$ be used for a square bar if $J$ is replaced by $a^4/6$ (the polar moment of the square)?
> > [!success]- Answer
> > No. The square warps, the stress is zero at the corners and largest at the middle of each side, and the stress is not proportional to the distance from the centre. Use $\tau_{\max} = T/(0.208a^3)$ and $\phi = TL/(0.141a^4G)$.

> [!question]- 4. A torque is applied at the junction of two shafts whose far ends are fixed. Which shaft takes the larger share?
> > [!success]- Answer
> > The one with the larger $GJ/L$. Both twist by the same angle, so $T_i = \phi\,G_iJ_i/L_i$. A shorter or larger-diameter shaft takes more; the stress is not necessarily larger in the stiffer shaft, since $\tau = T_i/Z_{p,i}$.

> [!question]- 5. In a bonded steel core and aluminium tube, is the shear stress or the shear strain continuous at the interface?
> > [!success]- Answer
> > The strain, because the surfaces stay bonded and move together. The stress $\tau = G\gamma$ jumps by the ratio $G_s/G_a$ (80/26 = 3.08 in Worked Example 14), so the stiffer material at the same radius carries the larger stress.

> [!question]- 6. Why does a slit thin-walled tube twist so much more than the closed tube?
> > [!success]- Answer
> > In the closed tube the shear flow circulates around the whole enclosed area $A_m$ and the stiffness scales with $A_m^2$; the slit tube can only develop shear flow inside the thin wall, $J = \sum bt^3/3$, which scales with $t^3$. Worked Example 18 gives 21 times the stress and 144 times the twist.

> [!question]- 7. A cast-iron shaft breaks in torsion along a helix at 45 degrees. Which stress failed it?
> > [!success]- Answer
> > The principal tensile stress $\sigma_1 = \tau$, acting normal to the 45 degree helix. Cast iron is much weaker in tension than in shear. A ductile steel shaft shears across the section instead.

> [!question]- 8. Two shafts of the same material, length and weight have a hollow and a solid section. Which carries more torque at the same stress, and which twists less per unit torque?
> > [!success]- Answer
> > The hollow one in both respects: more $Z_p$ and more $J$ for the same area, because the area is farther from the axis (Khurmi objective question 9, p. 180).

---

## Board-Exam Solving Guide (Under 3 Minutes)

The recurring torsion problems fall into six patterns. The bank mixes SI (kW, N$\cdot$m, MPa, GPa, mm) and English units (hp, lb-in, psi, in) about evenly, and about half the problems involve a hollow shaft or a replacement.

### Pattern 1. Shaft diameter from power, speed and allowable stress

**Spot it.** "transmits ... kW (hp) at ... rpm", "allowable (design, working) shear stress", "minimum diameter".

**3-Minute Steps.**
1. Torque: $T = 9549\,P_{\text{kW}}/N$ (N$\cdot$m) or $T = 63{,}025\,P_{\text{hp}}/N$ (lb-in). Multiply by any stated maximum-to-mean factor (Khurmi 1.2, 1.25, 1.4).
2. Convert $T$ to N$\cdot$mm (times 1000) with $\tau$ in N/mm$^2$.
3. Solid: $d = \sqrt[3]{16T/(\pi\tau)}$. Hollow: $d_o = \sqrt[3]{16T/[\pi\tau(1-k^4)]}$.
4. Round up to a standard size if asked.

**Traps and conventions.** kW with N$\cdot$m but N$\cdot$mm in the stress formula (factor 1000). A pump or fan shaft power is the hydraulic power divided by efficiency. A frequency in Hz needs $\times 60$ for rpm. Metric horsepower is not 745.7 W.

**Sanity check.** A 100 kW shaft at 1000 rpm is about 955 N$\cdot$m and a 40 to 50 mm shaft at 50 MPa; halving the speed doubles the torque and raises the diameter by 1.26.

### Pattern 2. Angle of twist

**Spot it.** "twist", "angular deflection", "torsional deflection", "degrees per metre (foot)".

**3-Minute Steps.**
1. $J = \pi d^4/32$ (hollow: $\pi(d_o^4-d_i^4)/32$).
2. $\phi = TL/(GJ)$ in radians, with $T$ in N$\cdot$mm, $L$ in mm, $G$ in N/mm$^2$ (GPa $\times 1000$).
3. Degrees: $\times 57.296$. Per unit length: drop $L$.
4. With a pulley force: $T = F\times$ radius.

**Traps and conventions.** Radians versus degrees (Khurmi Example 5.2 prints radians as degrees). Mixed units: $G$ in psi with $T$ in lb-in and $L$ in in. A power-and-speed problem needs the torque first.

**Sanity check.** A 50 mm steel shaft under 1 kN$\cdot$m twists about 1.17 degrees per metre; twist per unit torque scales as $1/d^4$.

### Pattern 3. Solid shaft replaced by a hollow shaft

**Spot it.** "replace", "same material and strength", "weight only half", "percentage of weight saved", "inside diameter".

**3-Minute Steps.**
1. Equal strength: $d_o^3(1-k^4) = d^3$ or $d_o^4 - d_i^4 = d^3d_o$.
2. Weight (same material, length): ratio $= (d_o^2 - d_i^2)/d^2$.
3. Given the weight ratio only: $d_i^2 = d_o^2 - w\,d^2$. Given both strength and weight ratio: $d_o(1+k^2) = d/w$, then $k$.
4. Saving $= 1 - $ ratio.

**Traps and conventions.** Which conditions are stated: weight alone fixes $d_i$ from the area; strength alone does not fix $d_o$. The fourth powers ($d_o^4-d_i^4$) are subtracted, not the diameters. The hollow shaft is **larger** in outside diameter than the solid one.

**Sanity check.** At the same outside diameter, $k = 0.5$ loses 6.25 percent of the torque for 25 percent of the weight. A 3.5 in solid shaft replaced at half weight and equal strength gives $d_o = 4.22$ in and $d_i = 3.42$ in.

### Pattern 4. Strength against stiffness

**Spot it.** "must not twist more than ... in ... m", with an allowable stress also given.

**3-Minute Steps.**
1. Diameter from strength (Pattern 1).
2. Diameter from stiffness: $d = \sqrt[4]{32TL/(\pi G\phi)}$ with $\phi$ in radians; hollow, divide by $(1-k^4)$ inside the root.
3. Take the **larger**; round up.

**Traps and conventions.** Degrees to radians before the formula. For long shafts the stiffness diameter nearly always governs (Khurmi Example 5.3: 76 mm against 103 mm).

**Sanity check.** After sizing, the actual stress at the chosen $d$ must be at most the allowable.

### Pattern 5. Series, parallel, composite and fixed-end shafts

**Spot it.** "joined in series", "both ends fixed", "torque applied at the junction (at a section)", "bonded", "tube over a bar", "ratio of the angles of twist".

**3-Minute Steps.**
1. Series: $T$ is common, $\phi = \sum T_iL_i/G_iJ_i$. Equal-twist sections: $L_i \propto J_i$.
2. Parallel or fixed-fixed: equal twist, $T_1 + T_2 = T$, $T_1/T_2 = (G_1J_1/L_1)/(G_2J_2/L_2)$. Uniform shaft with a torque at $a$ from $A$: $T_A = Tb/L$.
3. Composite: $T_i = T\,G_iJ_i/\sum G_jJ_j$, then $\tau_i = T_i\rho/J_i$.

**Traps and conventions.** The nearer support takes the larger share in a fixed-fixed shaft. Twist signs: opposite-sense torques subtract. A composite shaft's **stress** jumps at the interface; the strain stays continuous.

**Sanity check.** Reactions add to the applied torque; for series shafts of equal length and material with a diameter ratio of 2, twist ratio is 16.

### Pattern 6. Conceptual and ratio questions

**Spot it.** "proportional to", "ratio", "zero at the centre", "torsional rigidity", "strain energy".

**3-Minute Steps.**
1. Strength $\propto d^3$ (8 times for a doubled diameter); torsional rigidity and stiffness $\propto d^4$; twist $\propto 1/d^4$.
2. Stress is zero at the centre and maximum at the surface. Rigidity is $GJ$. Strain energy $\propto 1/GJ$.
3. Non-circular sections warp, so $Tc/J$ does not apply.

**Traps and conventions.** "Strength" means torque capacity at a fixed stress; "rigidity" means resistance to twist.

**Sanity check.** Reduce a ratio problem to powers of the diameter ratio before touching a calculator.

> [!note] Other patterns
> Thin-walled tubes ($\tau = T/2tA_m$), rectangular bars (coefficients $\alpha$, $\beta$) and spring wire ($\tau = 8PD/\pi d^3$) are rare on the board and are asked as formula recalls. Shafts carrying bending as well as torsion and keys are in [[Shaft Design]] and [[Keys and Couplings]].

---

## Appendix A. Formula sheet

| Item | Formula |
|---|---|
| Torsion equation | $\dfrac{T}{J} = \dfrac{\tau}{\rho} = \dfrac{G\phi}{L}$ |
| Shear stress | $\tau = T\rho/J$; $\tau_{\max} = Tc/J = T/Z_p$ |
| Solid shaft | $J = \dfrac{\pi d^4}{32}$, $Z_p = \dfrac{\pi d^3}{16}$, $T = \dfrac{\pi}{16}\tau d^3$ |
| Hollow shaft | $J = \dfrac{\pi}{32}(d_o^4-d_i^4)$, $T = \dfrac{\pi}{16}\tau d_o^3(1-k^4)$, $k = d_i/d_o$, $\tau_{\text{inner}} = k\tau_{\max}$ |
| Angle of twist | $\phi = \dfrac{TL}{GJ}$; $\phi = \sum T_iL_i/G_iJ_i$; $\phi = \int T\,dx/GJ$ |
| Rigidity, stiffness | $GJ$; $k_t = GJ/L$ |
| Strain energy | $U = \dfrac{T^2L}{2GJ}$; $u = \tau_{\max}^2/4G$ (solid) |
| Power | $P = T\omega = \dfrac{2\pi NT}{60}$ |
| Torque from power | $T = 9549\,P_{\text{kW}}/N$ (N$\cdot$m); $T = 63{,}025\,P_{\text{hp}}/N$ (lb-in); $T = 5252\,P_{\text{hp}}/N$ (lb-ft) |
| Design diameter | $d = \sqrt[3]{16T/\pi\tau}$ (strength); $d = \sqrt[4]{32TL/\pi G\phi}$ (stiffness); divide by $(1-k^4)$ inside the root for hollow |
| Equal strength | $d_o^3(1-k^4) = d^3$ |
| Weight ratio | $(d_o^2-d_i^2)/d^2 = d_o^2(1-k^2)/d^2$ |
| Series | $T$ equal; $\phi = \phi_1+\phi_2$ |
| Parallel | $\phi_1=\phi_2$; $T = T_1+T_2$; $T_1/T_2 = (G_1J_1/L_1)/(G_2J_2/L_2)$ |
| Fixed-fixed | $T_A = Tb/L$, $T_B = Ta/L$ |
| Composite | $T_1 = T\,G_1J_1/(G_1J_1+G_2J_2)$ |
| Stress concentration | $\tau_{\max} = K_t\,Tc/J$ |
| Inelastic, solid | $T_Y = \pi\tau_Yc^3/2$; $T = \dfrac{\pi\tau_Y}{6}(4c^3-\rho_Y^3)$; $T_p = \dfrac{4}{3}T_Y$ |
| Rectangle | $\tau_{\max} = T/(\alpha bt^2)$; $\phi = TL/(\beta bt^3G)$ |
| Ellipse | $\tau_{\max} = 2T/(\pi ab^2)$; $\phi = TL(a^2+b^2)/(\pi a^3b^3G)$ |
| Open thin-walled | $J = \sum bt^3/3$; $\tau_{\max} = Tt_{\max}/J$ |
| Closed thin-walled | $q = T/2A_m$; $\tau = T/(2tA_m)$; $\phi = \dfrac{TL}{4A_m^2G}\oint ds/t$ |
| Helical spring | $\tau = 8PD/\pi d^3$; $\delta = 8PD^3n/Gd^4$; $K_w = \dfrac{4C-1}{4C-4}+\dfrac{0.615}{C}$ |

Symbols: $T$ torque; $\tau$ shear stress; $\rho$ radius; $c$ outer radius; $J$ polar moment of inertia; $Z_p$ polar section modulus; $G$ shear modulus (Khurmi $C$); $\phi$ twist in rad (Khurmi $\theta$); $L$ length; $P$ power (or load for the spring); $N$ rpm; $k$ diameter ratio; $K_t$ stress concentration factor; $A_m$ area inside the mid-line; $q$ shear flow.

## Appendix B. Board traps

1. **Torque units.** kW and rpm give N$\cdot$m; the stress formula needs N$\cdot$mm with MPa. Missing the factor of 1000 is the most common slip.
2. **Radians in $\phi = TL/GJ$.** The result is radians; a printed "degrees" value must be checked (Khurmi Example 5.2).
3. **$J$ for a hollow shaft** is $\pi(d_o^4-d_i^4)/32$, never $\pi(d_o-d_i)^4/32$.
4. **Strength goes as $d^3$ and stiffness as $d^4$.** A diameter doubled gives 8 and 16.
5. **Check both strength and stiffness**, then take the larger diameter.
6. **A hollow replacement is larger in outside diameter** than the solid shaft it replaces; "weight only" and "strength and weight" problems are different.
7. **Maximum versus mean torque.** Use the stated multiple (Khurmi 1.2, 1.25, 1.4); with no multiple, use the mean.
8. **Horsepower.** 1 hp = 745.7 W (0.746 kW); a metric horsepower is 735.5 W. $T$ in lb-in $= 63{,}025\,\text{hp}/N$.
9. **Series versus parallel.** Series: same torque, twists add. Parallel: same twist, torques add.
10. **Nearer support, larger share** for a torque on a shaft fixed at both ends.
11. **Composite shafts:** equal strain, not equal stress, at the interface.
12. **Non-circular sections warp.** $Tc/J$ gives wrong answers; use the $\alpha$ and $\beta$ coefficients.
13. **Thin-walled tubes:** $A_m$ is the area inside the mid-line, and the thinnest wall carries the highest stress.
14. **$G$, $C$ and $N$** all denote the shear modulus; $\phi$, $\theta$ and $\alpha$ may all denote the twist.
15. **Stress concentration** is applied with the smaller diameter, mainly for fatigue or brittle materials.

## Appendix C. Source index

| Source | Pages | Used in |
|---|---|---|
| Khurmi and Gupta, *Machine Design*, Ch. 5 | pp. 120-121 | Sec. 1.1 (torsional shear stress, assumptions, torsion equation, Fig. 5.1) |
| | pp. 121-122 | Secs. 1.2, 2.1, 3.1 (solid and hollow $J$, torsional rigidity, power relation) |
| | pp. 122-123 | Worked Examples 6 and 2 (Examples 5.1 and 5.2) |
| | pp. 123-125 | Worked Examples 7 and 8 (Examples 5.3 and 5.4) |
| | pp. 125-126 | Secs. 5.1 and 5.2 (shafts in series and parallel, Fig. 5.2) |
| | pp. 126-128 | Worked Example 11 (Example 5.5, Fig. 5.3) |
| | p. 175 | Worked Example 21 (Exercises 1 to 5) |
| | pp. 179-180 | Objective questions 1, 2, 7, 8, 9, 10 (Sec. 1.2 trap, Self-check 8) |
| Hibbeler, *Mechanics of Materials*, Ch. 5 (Torsion) | chapter only | Secs. 1.1 (derivation), 1.3, 2.2, 2.3, 6, 7, 8, 9, 10, 11 |
| Timoshenko, *Strength of Materials* | chapter on torsion, chapter only | Sec. 9.1 |

Hibbeler and Timoshenko are cited by chapter; page numbers were not checked against a copy. Khurmi page numbers are the printed numbers in the running heads. Khurmi's chapter treats torsion only for circular machine shafts; the helical spring is Khurmi's spring chapter and is not used here. Rectangular-bar coefficients were computed from the series solution and agree with the standard tables; the triangle coefficients 20 and 46 are quoted from the standard references and were not recomputed. The shoulder-fillet value $K_t = 1.4$ is an approximate chart reading.

[^ex52-twist]: Khurmi Example 5.2 prints the rotation as "0.05 degrees". The value $0.0514$ is the angle in **radians**; in degrees it is $0.0514\times180/\pi = 2.95^\circ$. Khurmi also prints $J = 147.34\times10^3$ mm$^4$; the exact value is $147.32\times10^3$ mm$^4$. *(Khurmi p. 123)*
[^ex51-round]: Khurmi rounds $2\pi N/60$ to 16.76 and obtains $T_{\text{mean}} = 5966.6$ N$\cdot$m and $d = 81.5$ mm; with exact values $T_{\text{mean}} = 5968.3$ N$\cdot$m and $d = 81.57$ mm. *(Khurmi pp. 122-123)*
[^ex54-round]: Khurmi uses $T_{\text{mean}} = 52\times10^3$ N$\cdot$m (exact 52.09), $\phi = 0.024$ rad (exact $1.4^\circ = 0.02443$ rad) and obtains 172.7 mm by strength and 176.2 mm by stiffness. With exact values the stiffness diameter is 175.5 mm; the standard size 180 mm is the same. *(Khurmi pp. 124-125)*
[^ex55-round]: Khurmi rounds the polar-moment ratios to 0.847 and 1.447 (exact 0.8474 and 1.4456 for $J_1/J_2$ and $J_1/J_3$) and so prints $L_2 = 1439$ mm, $L_3 = 842.2$ mm, $T = 7900$ N$\cdot$m and $\phi = 2.406^\circ$. The exact values are 1438.2 mm, 843.0 mm, 7903 N$\cdot$m and $2.412^\circ$. *(Khurmi pp. 126-128)*
[^ex1-units]: The book's answer is printed as "85.6 kN/m$^2$"; the modulus is 85.6 GPa (85.6 kN/mm$^2$). *(Khurmi p. 175)*
[^ex5-weight]: Khurmi's answer is 0.56, which is $1-k^2 = 5/9$, the ratio of the cross-sectional areas at the **same outside diameter**. At equal torque and stress the hollow shaft needs a larger outside diameter ($d_o/d = 1.076$), and the weight ratio is 0.643. *(Khurmi p. 175)*
