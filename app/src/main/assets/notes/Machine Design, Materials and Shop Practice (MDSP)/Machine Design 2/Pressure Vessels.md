---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Pressure vessels & thick cylinders"
subtopic:
  - Thin-walled vessels
  - Thick cylinders
  - Pressure vessels & thick cylinders
  - Vessel supports & design
concepts:
  - thin and thick shells
  - hoop and longitudinal stress
  - joint efficiency and ASME thin-wall convention
  - thin spherical shell
  - change in diameter and volume
  - Lame equations with internal and external pressure
  - Lame, maximum shear, distortion energy, Birnie, Clavarino and Barlow equations
  - compound cylinders and shrink fit
  - flat, rectangular and dished heads
  - pipe design and pipe joints
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 7 Pressure Vessels, pp. 224-260"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 8 Pipes and Pipe Joints, pp. 261-280"
  - "Llovido, Machine Design Reviewer (Lecture), Sec. A Pressure Vessels, pp. 1-4"
  - "MDSP References, Lec07 Pressure Vessels, p. 36"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - pressure-vessels
semester: 4th Year - 2nd Semester
needs:
  - "[[Combined Loadings and Thin-Walled Pressure Vessels]]"
  - "[[Introduction to Machine Design]]"
---
# Pressure Vessels

> [!abstract] Overview
> - **Section 1** classifies pressure vessels by wall thickness ratio and end construction and sets the boundary between thin-shell and thick-shell analysis.
> - **Section 2** applies hoop and longitudinal stress to thin cylindrical shells, adds the boiler-code thickness table and ASME convention split, and works Examples 7.1 to 7.3.
> - **Section 3** derives radial, axial, and volumetric growth of a pressurized thin cylinder under biaxial stress (Example 7.4).
> - **Section 4** covers thin spherical shells, storage sizing, and volume expansion (Examples 7.5 and 7.6).
> - **Section 5** develops thick-walled cylinders: general Lamé stress distributions (internal and external pressure), maximum shear, distortion energy (von Mises), Birnie, Clavarino, and Barlow thickness equations (Examples 7.7 to 7.10 plus a ductile-theory comparison).
> - **Section 6** covers compound shrink-fit cylinders and superposition of shrink and fluid stresses (Examples 7.13 and 7.14).
> - **Section 7** covers flat circular, rectangular, unstayed, dished, and hemispherical cylinder heads and cover plates (Examples 7.15 to 7.19).
> - **Section 8** covers pipes and pipe joints: pipe materials, sizing for flow and pressure, threaded and spigot joints, expansion bends, and circular, oval, and square flanged joints (Examples 8.1 to 8.6).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapters 7 and 8, cited as *(Khurmi Ch. 7, p. n)* and *(Khurmi Ch. 8, p. n)* using printed page numbers; Agerico U. Llovido, *Machine Design Reviewer (Lecture)* (2012), Section A, cited as *(Llovido Sec. A, p. n)*; and *MDSP References*, Lecture 07, cited as *(MDSP Ref, p. 36)*. Example numbers follow Khurmi except where marked board-style.

**How to read this pack.** Every thin-wall vessel problem rests on one equilibrium check: set fluid pressure times projected area equal to allowable stress times resisting wall area. Sections 2 and 4 apply that check to cylinders and spheres, while Section 5 explains why uniform-stress equilibrium fails in thick walls and introduces Lamé's radial stress gradient. If review time is tight, focus on Sections 2, 4, and 5 and the Board-Exam Solving Guide.

**Assumed background.** Membrane stress equilibrium, seam efficiency, volumetric strain, and the introductory Lamé equations are established in [[Combined Loadings and Thin-Walled Pressure Vessels]]. Static failure theories for ductile and brittle metals (Rankine, Tresca/Guest, von Mises/distortion energy, and Saint-Venant) and Poisson's ratio come from [[Introduction to Machine Design]]. Notation bridge: Khurmi writes $\sigma_{t1}$ and $\sigma_{t2}$ for hoop and longitudinal stress (matching $\sigma_h$ and $\sigma_L$ in [[Combined Loadings and Thin-Walled Pressure Vessels]]) and writes $\mu$ for Poisson's ratio (matching $\nu$ in [[Introduction to Machine Design]]).

## 1. Pressure vessels and their classes

Walk through any power plant, refinery, or factory floor and you see steel boiler drums, compressed-air receivers, spherical LPG storage tanks, and heavy cast-iron hydraulic press barrels. Each container holds a pressurized gas or liquid against atmospheric surroundings, and the shell wall is the sole barrier keeping that stored energy contained. Because pressurized gas expands violently when a wall tears, a ruptured vessel behaves like a bomb rather than a slow leak, so wall sizing and material selection carry higher safety margins than ordinary structural members.

> [!info] Pressure vessel
> A **pressure vessel** is a **cylinder or tank that stores a fluid under pressure**. Rupture means an explosion, so the design requires high safety factors and careful material selection. Vessels are built from brittle metals (such as cast iron for heavy hydraulic barrels) or ductile metals (such as mild or alloy steel for boilers and receivers).
>
> *(Khurmi Ch. 7, p. 224; MDSP Ref, p. 36)*

Engineers classify pressure vessels along two physical axes *(Khurmi Ch. 7, pp. 224-225)*:

1. **By wall thickness ratio.** A **thin shell** has wall thickness $t$ **less than $1/10$ of the inside diameter** $d$ ($t/d < 0.1$), which corresponds to an internal pressure below roughly $\sigma_t/6$. Because the wall is slender compared to the bore, the hoop stress is nearly uniform from the inner face to the outer face, and radial compression is small enough to ignore. A **thick shell** has $t > d/10$; here the inner bore stretches far more than the outer surface, so a steep stress gradient develops across the wall thickness.
2. **By end construction.** An **open-end** vessel has a movable closure such as a piston or ram (as in a hydraulic press or engine cylinder), so the axial fluid thrust passes through the piston rod rather than pulling on the cylinder wall. Its shell carries circumferential stress only. A **closed-end** vessel has fixed heads welded, riveted, or cast onto the shell (as in a steam boiler or air receiver), so the end pressure pulls the shell axially as well as radially. That end pull creates both circumferential and longitudinal stress.

![[15.1-00-vessel-classification.webp|560]]
*Classification of pressure vessels: (a) thin shell vs. (b) thick shell by wall-to-diameter ratio; (c) open-end cylinder vs. (d) closed-end vessel by axial load path. Drawn from Khurmi Ch. 7, pp. 224-225.*

> [!tip] Quick fact
> Board sources disagree on the exact thin-wall cutoff. Khurmi and Llovido use $t/d \le 0.10$ ($t < d/10$); Vallance and several reviewers use $t/d \le 0.07$ or $t/d < 1/20$ ($r/t \ge 10$); other texts switch to thick-cylinder theory at $r_o/r_i > 1.2$. Follow the limit stated in the problem, and check whether the pressure-to-stress ratio $p/\sigma_t$ exceeds $1/6$. *(Khurmi Ch. 7, p. 224; Llovido Sec. A, p. 1; MDSP Ref, p. 36)*

## 2. Thin cylindrical shell under internal pressure

A steam boiler drum or compressed-air receiver is rolled from flat steel plate into a cylinder and joined along a lengthwise seam, with domed or flat heads attached around the circular ends. Internal fluid pressure pushes outward normal to every square millimetre of the inner wall. That pressure can burst the drum in two perpendicular ways *(Khurmi Ch. 7, p. 225)*:

1. splitting **along a longitudinal section** into two half-cylinder troughs (Fig. 7.1 a), which stretches the metal around the circumference and is resisted by **hoop stress**;
2. tearing **across a transverse section** into two shorter cylinders (Fig. 7.1 b), which pulls the metal along the axis and is resisted by **longitudinal stress**.

![[15.1-01-thin-shell-failure.webp|500]]
*Fig. 7.1. The two failure modes of a thin cylinder: splitting along its length (hoop stress) and tearing across its section (longitudinal stress). (Khurmi Ch. 7, p. 225)*

### 2.1 Circumferential or hoop stress

> [!info] Hoop stress
> The **hoop (circumferential or tangential) stress** $\sigma_{t1}$ is the **tensile stress acting on a longitudinal section** of the cylinder wall, directed around the circumference.
>
> Formula: $\sigma_{t1} = \dfrac{p\,d}{2t}$ (solid wall) or $\sigma_{t1} = \dfrac{p\,d}{2t\eta_l}$ (with longitudinal seam efficiency $\eta_l$)
>
> Units: MPa ($\text{N/mm}^2$) with $p$ in MPa and $d, t$ in mm; psi with $p$ in psi and $d, t$ in in.
>
> *(Khurmi Ch. 7, p. 226; Llovido Sec. A, pp. 1-2)*

As derived by free-body equilibrium in [[Combined Loadings and Thin-Walled Pressure Vessels]], slicing a cylinder of inside diameter $d$, wall thickness $t$, and length $l$ along a diametral plane balances the bursting force $p\,d\,l$ on the projected rectangle against the tensile resistance $\sigma_{t1}(2\,t\,l)$ of the two cut wall strips:

$$p\,d\,l = \sigma_{t1}\,(2\,t\,l) \implies \sigma_{t1} = \frac{p\,d}{2t}, \qquad t = \frac{p\,d}{2\sigma_{t1}}$$

When the shell is fabricated by riveting or welding, the **longitudinal seam** lies directly across the hoop stress path and is weaker than the parent plate. Dividing by the longitudinal joint efficiency $\eta_l$ (the ratio of minimum joint strength to solid-plate strength) scales the required wall thickness upward:

$$t = \frac{p\,d}{2\sigma_{t1}\eta_l}$$

![[15.1-02-hoop-stress.webp|480]]
*Fig. 7.2. Hoop stress equilibrium: internal pressure on the projected area $d\,l$ is resisted by the two wall strips $t\,l$. (Khurmi Ch. 7, p. 226)*

Practical wall design adds three rules on top of the bare hoop equation *(Khurmi Ch. 7, pp. 226-227)*:

1. **Corrosion and reboring allowances.** Add a corrosion allowance to $t$ so rust or chemical attack over the vessel's service life never thins the wall below the stress minimum. For cast cylinders that will be rebored during overhaul (such as steam or engine cylinders), add 6 mm to 12 mm of extra wall metal.
2. **Allowable stress basis.** When no factor of safety is specified in Khurmi's design method, take $\sigma_{t1} = 0.8\,\sigma_y$ for ductile steel and $\sigma_{t1} = 0.125\,\sigma_u$ for brittle cast iron. Brittle iron carries a much lower fraction of its ultimate strength because it snaps without yielding at local casting flaws.
3. **Boiler-code minimum plate thickness.** Thin calculated walls buckle when rolled, handled, or caulked. For steam boilers, compare the calculated thickness with Table 7.1 and adopt whichever is larger.

| Boiler diameter | Minimum plate thickness |
|---|---|
| 0.9 m or less | 6 mm |
| above 0.9 m up to 1.35 m | 7.5 mm |
| above 1.35 m up to 1.8 m | 9 mm |
| over 1.8 m | 12 mm |

*Table 7.1. Minimum plate thickness for steam boilers. (Khurmi Ch. 7, p. 227)*

> [!tip] Quick fact
> **Boiler code and ASME convention.** Khurmi and Llovido specify a **factor of safety of at least 5** for boilers, with minimum steel plate and rivet ultimate strengths of **385 MPa tension, 665 MPa compression, and 308 MPa shear**. When a board problem explicitly invokes the **ASME Boiler and Pressure Vessel Code (Section VIII, Div. 1)** instead of simple thin-shell equilibrium, use $t = \dfrac{p\,r_i}{S\,E - 0.6\,p} + C$ for cylinders and $t = \dfrac{p\,r_i}{2\,S\,E - 0.2\,p} + C$ for spheres, where $S$ is allowable stress, $E$ is joint efficiency, and $C$ is corrosion allowance. *(Khurmi Ch. 7, p. 227; Llovido Sec. A, p. 2)*

### 2.2 Longitudinal stress

> [!info] Longitudinal stress
> The **longitudinal (axial) stress** $\sigma_{t2}$ is the **tensile stress acting on a transverse section** of the cylinder wall, parallel to the cylinder axis. It arises only when the ends of the vessel are closed and attached to the shell.
>
> Formula: $\sigma_{t2} = \dfrac{p\,d}{4t}$ (solid wall) or $\sigma_{t2} = \dfrac{p\,d}{4t\eta_c}$ (with circumferential seam efficiency $\eta_c$)
>
> *(Khurmi Ch. 7, p. 227; Llovido Sec. A, pp. 1-2)*

Cutting the closed cylinder perpendicular to its axis exposes a circular fluid area $\frac{\pi}{4}d^2$ pushing the end cap away, resisted by the annular metal ring of approximate area $\pi d\,t$:

$$p\,\frac{\pi}{4}d^2 = \sigma_{t2}\,\pi\,d\,t \implies \sigma_{t2} = \frac{p\,d}{4t}, \qquad t = \frac{p\,d}{4\sigma_{t2}\eta_c}$$

Here $\eta_c$ is the efficiency of the **circumferential (girth)** joint that rings the vessel.

![[15.1-03-longitudinal-stress.webp|480]]
*Fig. 7.3. Longitudinal stress equilibrium: end thrust $p\frac{\pi}{4}d^2$ is resisted by the annular wall ring $\pi d\,t$. (Khurmi Ch. 7, p. 227)*

Because **hoop stress is exactly twice longitudinal stress** ($\sigma_{t1} = 2\sigma_{t2}$), a uniform wall sized for hoop stress always has a 2:1 safety margin along its axis. That physical ratio explains two shop-floor facts: a bursting thin cylinder rips lengthwise first, and circumferential seams need only half the joint efficiency of longitudinal seams to carry the same working pressure.

> [!example] Worked Example 1. Thickness from either stress (Khurmi Example 7.1)
> A thin cylindrical pressure vessel of 1.2 m diameter generates steam at 1.75 MPa. Find the minimum wall thickness if (a) the longitudinal stress does not exceed 28 MPa, and (b) the circumferential stress does not exceed 42 MPa. *(Khurmi Ch. 7, p. 228)*
>
> *Basis:* Solid wall ($\eta = 1$); $d = 1200$ mm, $p = 1.75$ MPa.
>
> **(a) From longitudinal stress**
>
> $t = \dfrac{p\,d}{4\sigma_{t2}} = \dfrac{(1.75\ \text{N/mm}^2)(1200\ \text{mm})}{4(28\ \text{N/mm}^2)} = 18.75\ \text{mm}$ (book rounds up to **20 mm**)
>
> **(b) From hoop stress**
>
> $t = \dfrac{p\,d}{2\sigma_{t1}} = \dfrac{(1.75\ \text{N/mm}^2)(1200\ \text{mm})}{2(42\ \text{N/mm}^2)} = 25.0\ \text{mm}$
>
> > [!success] Answer
> > (a) 18.75 mm (adopt 20 mm); (b) **25 mm**. The vessel requires the larger thickness, **25 mm**, so neither stress limit is exceeded.

> [!example] Worked Example 2. Stresses for a given thickness (Khurmi Example 7.2)
> A thin cylinder of 500 mm diameter has internal pressure 2 MPa and wall thickness 20 mm. Find the hoop stress, longitudinal stress, and maximum shear stress. *(Khurmi Ch. 7, pp. 228-229)*
>
> *Basis:* Closed-end thin cylinder; $p = 2$ MPa, $d = 500$ mm, $t = 20$ mm.
>
> **Hoop stress**
>
> $\sigma_{t1} = \dfrac{p\,d}{2t} = \dfrac{(2\ \text{N/mm}^2)(500\ \text{mm})}{2(20\ \text{mm})} = 25\ \text{MPa}$
>
> **Longitudinal stress**
>
> $\sigma_{t2} = \dfrac{p\,d}{4t} = \dfrac{(2\ \text{N/mm}^2)(500\ \text{mm})}{4(20\ \text{mm})} = 12.5\ \text{MPa}$
>
> **In-plane maximum shear stress**
>
> $\tau_{\max} = \dfrac{\sigma_{t1} - \sigma_{t2}}{2} = \dfrac{25 - 12.5}{2} = 6.25\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_{t1} = 25$ MPa, $\sigma_{t2} = 12.5$ MPa, $\tau_{\max} = 6.25$ MPa (in-plane).

The 6.25 MPa figure is the in-plane shear stress that Khurmi reports. Including the third principal stress in the radial direction (0 on the outer face, $-p$ on the inner face) gives the absolute maximum shear stress $\tau_{\text{abs}} = \sigma_{t1}/2 = 12.5$ MPa on the outer face, as shown in [[Combined Loadings and Thin-Walled Pressure Vessels]]. Board answer keys use both conventions, so check the choices before locking an answer.

> [!example] Worked Example 3. Hydraulic tank and cylinder (Khurmi Example 7.3)
> A spherical tank 800 mm in diameter is kept at 3 MPa; allowable stress 50 MPa, joint efficiency 100%. It feeds a cast-iron working cylinder that must produce $F = 25$ kN, with 10% added for friction and a 0.2 MPa pressure drop; safe stress for cast iron 30 MPa. Stroke 450 mm in 5 s; cycle every 30 s; hydraulic efficiency 80%, pump efficiency 60%. Find the tank thickness, cylinder diameter and thickness, output power, and motor power. *(Khurmi Ch. 7, pp. 229-231)*
>
> *Basis:* Thin spherical tank, thin open-end working cylinder, cyclic hydraulic power balance.
>
> **1. Tank thickness**
>
> For a spherical shell, $t = \dfrac{p\,d}{4\sigma_t\eta} = \dfrac{(3\ \text{N/mm}^2)(800\ \text{mm})}{4(50\ \text{N/mm}^2)(1)} = 12.0\ \text{mm}$
>
> Khurmi substitutes the cylinder formula $p\,d/(2\sigma_t\eta)$ and prints **24 mm**.[^ex73]
>
> **2. Cylinder diameter**
>
> $F_1 = 1.1 \times 25\,000\ \text{N} = 27\,500\ \text{N}$; $p_1 = 3 - 0.2 = 2.8\ \text{MPa}$
>
> $27\,500 = \dfrac{\pi}{4}D^2(2.8) \implies D = 111.8\ \text{mm}$; adopt **112 mm**
>
> **3. Cylinder wall thickness**
>
> $t_1 = \dfrac{p_1 D}{2\sigma_c} = \dfrac{(2.8\ \text{N/mm}^2)(112\ \text{mm})}{2(30\ \text{N/mm}^2)} = 5.23\ \text{mm}$
>
> **4. Output power during working stroke**
>
> $v = \dfrac{0.45\ \text{m}}{5\ \text{s}} = 0.09\ \text{m/s}$; $P = F_1 v = (27\,500\ \text{N})(0.09\ \text{m/s}) = 2475\ \text{W}$
>
> **5. Motor power averaged over the 30 s cycle**
>
> Energy per cycle $= 2475\ \text{W} \times 5\ \text{s} = 12\,375\ \text{J}$
>
> $P_m = \dfrac{12\,375\ \text{J} / 30\ \text{s}}{0.80 \times 0.60} = 859.4\ \text{W}$
>
> > [!success] Answer
> > Tank $t = 12$ mm by the sphere formula (book prints 24 mm); cylinder $D = 112$ mm, $t_1 = 5.23$ mm; output power 2.475 kW; motor power 0.86 kW.

## 3. Change in dimensions of a thin cylinder

When a thin cylindrical vessel is hydrostatically tested with water or pressurized in service, the metal wall stretches elastically around the circumference and along the length. Because a closed-end wall is pulled in both directions at once, Poisson contraction couples the two strains: the longitudinal tension pulls inward on the circumference and slightly restrains radial growth, while the larger hoop tension pulls inward on the length and reduces axial elongation. Measuring how much extra fluid must be pumped into a vessel during a hydrostatic test directly reflects this combined volumetric expansion.

With Young's modulus $E$ and Poisson's ratio $\mu$, generalized Hooke's law for the biaxial stress state ($\sigma_{t1} = pd/2t$, $\sigma_{t2} = pd/4t$) gives the circumferential strain $\varepsilon_1$ and longitudinal strain $\varepsilon_2$ *(Khurmi Ch. 7, pp. 230-231)*:

$$\varepsilon_1 = \frac{\sigma_{t1}}{E} - \mu\frac{\sigma_{t2}}{E} = \frac{p\,d}{2tE}\left(1 - \frac{\mu}{2}\right), \qquad \varepsilon_2 = \frac{\sigma_{t2}}{E} - \mu\frac{\sigma_{t1}}{E} = \frac{p\,d}{2tE}\left(\frac{1}{2} - \mu\right)$$

Multiplying $\varepsilon_1$ by $d$ and $\varepsilon_2$ by $l$ gives the changes in diameter and length:

$$\delta d = \frac{p\,d^2}{2tE}\left(1 - \frac{\mu}{2}\right), \qquad \delta l = \frac{p\,d\,l}{2tE}\left(\frac{1}{2} - \mu\right)$$

For small elastic strains, the fractional change in internal volume (volumetric strain) adds twice the diametral strain to the axial strain:

$$\varepsilon_V = \frac{\delta V}{V} = 2\varepsilon_1 + \varepsilon_2 = \frac{p\,d}{4tE}\left(5 - 4\mu\right)$$

![[15.1-03b-thin-cylinder-deformation.webp|560]]
*Elastic growth of a pressurized closed-end thin cylinder: (a) radial expansion $\delta d$ and axial elongation $\delta l$; (b) biaxial wall stress element showing Poisson coupling between $\sigma_{t1}$ and $\sigma_{t2}$.*

> [!tip] Quick fact
> Never compute hoop strain as $\sigma_{t1}/E$ in a closed-end cylinder. Because $\sigma_{t2} = \sigma_{t1}/2$ pulls at right angles, the factor $(1 - \mu/2)$ reduces diametral growth to **0.85** of the uniaxial value for steel ($\mu = 0.3$). Also note that for a closed steel cylinder, $\varepsilon_V = 2\varepsilon_1 + \varepsilon_2 = \dfrac{pd}{4tE}(5 - 4\mu)$. *(Khurmi Ch. 7, p. 231)*

> [!example] Worked Example 4. Thickness and diameter growth (Khurmi Example 7.4)
> A tube of internal diameter 100 mm carries an internal pressure equal to $5/8$ of the permissible hoop stress. Find the wall thickness, and the increase in diameter when $p = 90$ MPa. Take $E = 205$ GPa and $\mu = 0.29$; neglect longitudinal strain. *(Khurmi Ch. 7, pp. 231-232)*
>
> *Basis:* Thin-cylinder equations as applied by Khurmi; $d = 100$ mm, $p/\sigma_t = 5/8 = 0.625$, $E = 205\,000$ MPa, $\mu = 0.29$.
>
> **1. Wall thickness**
>
> $t = \dfrac{p\,d}{2\sigma_t} = \dfrac{0.625\,\sigma_t \times 100\ \text{mm}}{2\sigma_t} = 31.25\ \text{mm}$
>
> **2. Increase in diameter**
>
> $\delta d = \dfrac{p\,d^2}{2tE}\left(1 - \dfrac{\mu}{2}\right) = \dfrac{(90\ \text{N/mm}^2)(100\ \text{mm})^2}{2(31.25\ \text{mm})(205\,000\ \text{N/mm}^2)}\left(1 - \dfrac{0.29}{2}\right) = 0.07024 \times 0.855 = 0.0601\ \text{mm}$
>
> > [!success] Answer
> > $t = 31.25$ mm; $\delta d = 0.060$ mm.

## 4. Thin spherical shells

Large-volume liquefied petroleum gas (LPG) and ammonia storage facilities use giant spherical Horton spheres mounted on equatorial legs rather than long cylinders. Every plane passing through the centre of a sphere cuts the exact same great circle, so a spherical shell has no weak longitudinal direction: internal pressure stretches the metal equally in all tangent directions. That geometric symmetry makes the sphere the most efficient shape for storing high-pressure fluid per kilogram of steel plate.

Cutting a thin sphere of inside diameter $d$ and wall thickness $t$ across a great circle balances the pressure force $p\frac{\pi}{4}d^2$ against the ring of wall metal $\pi d\,t$. The equilibrium matches the longitudinal stress of a cylinder *(Khurmi Ch. 7, p. 232)*:

$$\sigma_t = \frac{p\,d}{4t}, \qquad t = \frac{p\,d}{4\sigma_t\eta}$$

When storage volume $V$ is specified instead of diameter, invert $V = \frac{\pi}{6}d^3$ to get $d = (6V/\pi)^{1/3}$.

![[15.1-04-thin-sphere.webp|380]]
*Fig. 7.5. Thin spherical shell cut across a great circle. (Khurmi Ch. 7, p. 232)*

> [!tip] Quick fact
> At equal diameter, pressure, and allowable stress, **a spherical shell needs half the wall thickness of a cylindrical shell** ($pd/4\sigma_t$ vs. $pd/2\sigma_t$). That is why hemispherical end heads on cylindrical vessels are made half as thick as the cylindrical shell (Worked Example 16).

Because the two perpendicular membrane stresses in a sphere are both equal to $\sigma_t = pd/4t$, the strain in every tangent direction is $\varepsilon = \frac{\sigma_t}{E}(1 - \mu) = \frac{pd}{4tE}(1 - \mu)$. The diametral growth $\delta d = d\,\varepsilon$ and volumetric growth $\delta V = V(3\varepsilon) = \frac{\pi}{6}d^3(3\varepsilon)$ follow directly *(Khurmi Ch. 7, p. 233)*:

$$\delta d = \frac{p\,d^2}{4tE}(1 - \mu), \qquad \delta V = \frac{\pi\,p\,d^4}{8tE}(1 - \mu)$$

> [!example] Worked Example 5. Spherical vessel thickness (Khurmi Example 7.5)
> A spherical vessel 3 m in diameter holds internal pressure 1.5 MPa. Find the thickness if the stress must not exceed 90 MPa and the joint efficiency is 75%. *(Khurmi Ch. 7, pp. 232-233)*
>
> *Basis:* Thin spherical shell; $d = 3000$ mm, $p = 1.5$ MPa, $\sigma_t = 90$ MPa, $\eta = 0.75$.
>
> $t = \dfrac{p\,d}{4\sigma_t\eta} = \dfrac{(1.5\ \text{N/mm}^2)(3000\ \text{mm})}{4(90\ \text{N/mm}^2)(0.75)} = 16.67\ \text{mm}$
>
> > [!success] Answer
> > $t = 16.7$ mm (adopt 18 mm standard plate).

> [!example] Worked Example 6. Pressure from a volume change (Khurmi Example 7.6)
> A solid-drawn spherical shell with $d = 900$ mm and $t = 10$ mm is filled until its internal volume grows by $150 \times 10^3\ \text{mm}^3$. Take $E = 200$ GPa and $\mu = 0.3$. Find the internal pressure. *(Khurmi Ch. 7, p. 233)*
>
> *Basis:* Elastic volumetric expansion of a thin sphere; $E = 200\,000$ MPa, $\mu = 0.3$.
>
> $\delta V = \dfrac{\pi\,p\,(900\ \text{mm})^4}{8(10\ \text{mm})(200\,000\ \text{N/mm}^2)}(1 - 0.3) = 90\,177.5\,p$
>
> $p = \dfrac{150\,000\ \text{mm}^3}{90\,177.5\ \text{mm}^3/\text{MPa}} = 1.663\ \text{MPa}$
>
> > [!success] Answer
> > $p = 1.66$ MPa.

## 5. Thick cylindrical shells

Hydraulic press cylinders, high-pressure forging jacks, cannon barrels, and high-pressure reciprocating pump barrels operate at tens of megapascals, so their walls are a substantial fraction of the bore diameter ($t > d/10$). In a thick wall, the thin-shell assumption of uniform hoop stress breaks down: the inner rings of metal near the bore stretch much more than the outer rings, so the bore carries the peak tensile hoop stress while the outer layers are lightly loaded. At the same time, the fluid squeezes the inner wall directly with a radial compressive stress equal to $-p$, which decays to zero at the free outer surface *(Khurmi Ch. 7, p. 233)*:

- **Tangential (hoop) stress $\sigma_t$** is **maximum at the inner bore** ($x = r_i$) and falls nonlinearly to a minimum at the outer surface ($x = r_o$).
- **Radial stress $\sigma_r$** is **compressive and equal to $-p_i$ at the bore** and rises smoothly to zero at the outside when external pressure is zero.

![[15.1-05-thick-cylinder-stresses.webp|560]]
*Fig. 7.6. Stress distribution across a thick cylindrical shell under internal pressure: (a) cross-section, (b) tangential stress peaking at the bore, and (c) radial compressive stress running from $-p$ at the bore to zero outside. (Khurmi Ch. 7, p. 234)*

### 5.1 Lamé's equations (stress at any radius)

When a thick cylinder of inner radius $r_i$ and outer radius $r_o$ carries **both** internal pressure $p_i$ and external pressure $p_o$ (as in a deep-sea hull or the inner tube of a shrink-fit assembly), Lamé's general equations give the tangential, radial, and closed-end longitudinal stresses at any radius $x$ *(Llovido Sec. A, pp. 2-4; MDSP Ref, p. 36)*:

$$\sigma_t = \frac{p_i r_i^2 - p_o r_o^2}{r_o^2 - r_i^2} + \frac{r_i^2 r_o^2 (p_i - p_o)}{(r_o^2 - r_i^2)\,x^2}, \qquad \sigma_r = \frac{p_i r_i^2 - p_o r_o^2}{r_o^2 - r_i^2} - \frac{r_i^2 r_o^2 (p_i - p_o)}{(r_o^2 - r_i^2)\,x^2}$$

$$\sigma_l = \frac{p_i r_i^2 - p_o r_o^2}{r_o^2 - r_i^2} \quad \text{(closed ends)}, \qquad \tau_{\max(x=r_i)} = \frac{r_o^2 (p_i - p_o)}{r_o^2 - r_i^2}$$

Setting $p_o = 0$ and writing $p = p_i$ gives Khurmi's working form for internal pressure alone *(Khurmi Ch. 7, pp. 234-235; Ch. 8, p. 262)*:

$$\sigma_t = \frac{p\,r_i^2}{r_o^2 - r_i^2}\left[1 + \frac{r_o^2}{x^2}\right], \qquad \sigma_r = \frac{p\,r_i^2}{r_o^2 - r_i^2}\left[1 - \frac{r_o^2}{x^2}\right]$$

At the bore ($x = r_i$), the stresses reach their peak magnitudes:[^llovido-typo]

$$\sigma_{t(\max)} = p\,\frac{r_o^2 + r_i^2}{r_o^2 - r_i^2}, \qquad \sigma_{r(\max)} = -p$$

At the outer surface ($x = r_o$):

$$\sigma_{t(\min)} = \frac{2p\,r_i^2}{r_o^2 - r_i^2}, \qquad \sigma_r = 0$$

> [!tip] Quick fact
> Across the entire wall thickness, Lamé's two stresses have a **constant sum** $\sigma_t + \sigma_r = \dfrac{2p\,r_i^2}{r_o^2 - r_i^2}$. In a closed-end thick cylinder, the uniform longitudinal stress $\sigma_l = \dfrac{p\,r_i^2}{r_o^2 - r_i^2}$ equals half that sum, which keeps plane cross-sections flat under pressure. At every point inside the wall, hoop stress is tensile, radial stress is compressive, and longitudinal stress (if closed) is tensile.

### 5.2 Thickness equations

Because the bore carries triaxial or biaxial principal stresses ($\sigma_1 = \sigma_{t(\max)} > 0$, $\sigma_3 = -p < 0$, and $\sigma_2 = \sigma_l$ if closed or $0$ if open), the required wall thickness $t = r_o - r_i$ depends on which static failure theory from [[Introduction to Machine Design]] governs the material *(Khurmi Ch. 7, pp. 235-237; Llovido Sec. A, p. 4; MDSP Ref, p. 36)*:

| Equation | Failure theory & application | Wall thickness formula |
|---|---|---|
| **Lamé (normal stress)** | Maximum principal stress (Rankine); **brittle** materials (cast iron) | $t = r_i\left[\sqrt{\dfrac{\sigma_t + p}{\sigma_t - p}} - 1\right]$ |
| **Lamé (max shear)** | Maximum shear stress (Tresca / Guest); **ductile** materials (conservative) | $t = r_i\left[\sqrt{\dfrac{\tau}{\tau - p}} - 1\right]$, with $\tau = \sigma_t/2$ |
| **Distortion energy** | Octahedral shear / von Mises; **ductile** closed-end cylinders | $t = r_i\left[\sqrt{\dfrac{\sigma_t}{\sigma_t - \sqrt{3}\,p}} - 1\right]$ |
| **Birnie** | Maximum principal strain (Saint-Venant); **ductile open-end** cylinders (rams, pump barrels, gun barrels) | $t = r_i\left[\sqrt{\dfrac{\sigma_t + (1 - \mu)p}{\sigma_t - (1 + \mu)p}} - 1\right]$ |
| **Clavarino** | Maximum principal strain (Saint-Venant); **ductile closed-end** cylinders | $t = r_i\left[\sqrt{\dfrac{\sigma_t + (1 - 2\mu)p}{\sigma_t - (1 + \mu)p}} - 1\right]$ |
| **Barlow** | Empirical thin/thick pipe bridge; high-pressure oil and gas pipelines | $t = \dfrac{p\,r_o}{\sigma_t}$ |

When allowable stress is not stated directly, Khurmi takes $\sigma_t = 0.125\,\sigma_u$ for brittle materials and $\sigma_t = 0.8\,\sigma_y$ for ductile materials *(Khurmi Ch. 7, p. 236)*.

> [!tip] Quick fact
> **Pressure ceiling of a single-wall cylinder.** In Lamé's brittle formula, the denominator $\sigma_t - p$ vanishes at $p = \sigma_t$; in the maximum-shear ductile formula, $\tau - p$ vanishes at $p = \tau = \sigma_t/2$; in distortion energy, $\sigma_t - \sqrt{3}\,p$ vanishes at $p = \sigma_t/\sqrt{3}$. Once internal pressure reaches that ceiling, **no single-wall thickness can hold it**, because even an infinitely thick wall has bore stress $\sigma_{t(\max)} \to p$. Past that ceiling, you must either switch to a stronger alloy or build a **compound shrink-fit cylinder** (Section 6). *(Khurmi Ch. 7, p. 236; Llovido Sec. A, p. 4)*

> [!example] Worked Example 7. Lamé stresses across the wall (Khurmi Example 7.7)
> A cast-iron cylinder has internal diameter 200 mm, wall thickness 50 mm, and internal pressure 5 MPa. Find the tangential and radial stresses at the inner, middle ($x = 125$ mm), and outer surfaces. *(Khurmi Ch. 7, pp. 237-238)*
>
> *Basis:* Thick cylinder with $p_o = 0$; $r_i = 100$ mm, $r_o = 150$ mm, $p = 5$ MPa.
>
> **Common factor**
>
> $A = \dfrac{p\,r_i^2}{r_o^2 - r_i^2} = \dfrac{(5\ \text{MPa})(100\ \text{mm})^2}{(150\ \text{mm})^2 - (100\ \text{mm})^2} = 4.00\ \text{MPa}$
>
> **Inner surface ($x = 100$ mm)**
>
> $\sigma_t = 4.00\left(1 + \dfrac{150^2}{100^2}\right) = 4.00(1 + 2.25) = 13.00\ \text{MPa}$
>
> $\sigma_r = 4.00(1 - 2.25) = -5.00\ \text{MPa}$
>
> **Middle surface ($x = 125$ mm)**
>
> $\sigma_t = 4.00\left(1 + \dfrac{150^2}{125^2}\right) = 4.00(1 + 1.44) = 9.76\ \text{MPa}$
>
> $\sigma_r = 4.00(1 - 1.44) = -1.76\ \text{MPa}$
>
> **Outer surface ($x = 150$ mm)**
>
> $\sigma_t = 4.00(1 + 1) = 8.00\ \text{MPa}$; $\sigma_r = 4.00(1 - 1) = 0\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_t = 13.00,\ 9.76,\ 8.00$ MPa; $\sigma_r = -5.00,\ -1.76,\ 0$ MPa (inner, middle, outer).

> [!example] Worked Example 8. Hydraulic press cylinder by Lamé (Khurmi Example 7.8)
> A hydraulic press of 1000 kN capacity has a 250 mm piston. Find the wall thickness for a brittle material with permissible stress 80 MPa. *(Khurmi Ch. 7, pp. 238-239)*
>
> *Basis:* Brittle thick cylinder (Lamé maximum normal stress); $r_i = 125$ mm, $\sigma_t = 80$ MPa.
>
> **1. Fluid pressure**
>
> $p = \dfrac{F}{\frac{\pi}{4}D^2} = \dfrac{1\,000\,000\ \text{N}}{\frac{\pi}{4}(250\ \text{mm})^2} = 20.37\ \text{MPa}$
>
> **2. Wall thickness by Lamé**
>
> $t = r_i\left[\sqrt{\dfrac{\sigma_t + p}{\sigma_t - p}} - 1\right] = 125\left[\sqrt{\dfrac{80 + 20.37}{80 - 20.37}} - 1\right] = 125(1.2975 - 1) = 37.2\ \text{mm}$
>
> > [!success] Answer
> > $p = 20.37$ MPa; $t = 37.2$ mm (adopt 37 mm or 38 mm).

> [!example] Worked Example 9. When the maximum-shear form has no real solution (Khurmi Example 7.9)
> A closed-end cast-iron cylinder of 200 mm inside diameter carries 10 MPa with permissible tensile stress 18 MPa. Find $t$ by Lamé's equation and by the maximum-shear equation. *(Khurmi Ch. 7, p. 239)*
>
> *Basis:* $r_i = 100$ mm, $p = 10$ MPa, $\sigma_t = 18$ MPa.
>
> **1. Lamé (maximum normal stress)**
>
> $t = 100\left[\sqrt{\dfrac{18 + 10}{18 - 10}} - 1\right] = 100(1.8708 - 1) = 87.1\ \text{mm}$[^ex79]
>
> **2. Maximum shear stress equation**
>
> $\tau = \sigma_t / 2 = 9\ \text{MPa} < p = 10\ \text{MPa}$, so $\dfrac{\tau}{\tau - p} = \dfrac{9}{-1} < 0$. The square root is imaginary, so no wall thickness satisfies the shear criterion.
>
> > [!success] Answer
> > Use Lamé's result, $t = 87.1$ mm (cast iron is brittle, so maximum principal stress governs).

> [!example] Worked Example 10. Riveter cylinder by Birnie (Khurmi Example 7.10)
> A portable hydraulic riveter cylinder is 220 mm in bore and carries 14 MPa. Maximum permissible tensile stress is 105 MPa for steel with $\mu = 0.3$. Find the wall thickness. *(Khurmi Ch. 7, p. 239)*
>
> *Basis:* Open-ended ductile ram cylinder (Birnie's equation); $r_i = 110$ mm, $p = 14$ MPa, $\sigma_t = 105$ MPa, $\mu = 0.3$.
>
> $t = 110\left[\sqrt{\dfrac{105 + (1 - 0.3)(14)}{105 - (1 + 0.3)(14)}} - 1\right] = 110\left[\sqrt{\dfrac{114.8}{86.8}} - 1\right] = 110(1.1500 - 1) = 16.5\ \text{mm}$
>
> > [!success] Answer
> > $t = 16.5$ mm.

> [!example] Worked Example 10b. Comparing ductile thick-cylinder theories (board-style)
> A closed-end ductile steel cylinder has an inner radius of 100 mm and holds an internal pressure of 25 MPa. The allowable tensile stress is 100 MPa and Poisson's ratio is $\mu = 0.3$. Find the required wall thickness using (a) Clavarino's equation, (b) distortion-energy (von Mises) theory, and (c) maximum-shear (Tresca) theory. *(Llovido Sec. A, p. 4; MDSP Ref, p. 36)*
>
> *Basis:* Closed-end ductile thick cylinder; $r_i = 100$ mm, $p = 25$ MPa, $\sigma_t = 100$ MPa, $\mu = 0.3$.
>
> **(a) Clavarino (maximum principal strain, closed ends)**
>
> $t = 100\left[\sqrt{\dfrac{100 + (1 - 2 \times 0.3)(25)}{100 - (1 + 0.3)(25)}} - 1\right] = 100\left[\sqrt{\dfrac{110.0}{67.5}} - 1\right] = 27.66\ \text{mm}$
>
> **(b) Distortion energy (von Mises / octahedral shear)**
>
> $t = 100\left[\sqrt{\dfrac{100}{100 - \sqrt{3}(25)}} - 1\right] = 100\left[\sqrt{\dfrac{100}{56.699}} - 1\right] = 32.80\ \text{mm}$
>
> **(c) Maximum shear stress (Tresca, $\tau = \sigma_t/2 = 50$ MPa)**
>
> $t = 100\left[\sqrt{\dfrac{50}{50 - 25}} - 1\right] = 100(\sqrt{2} - 1) = 41.42\ \text{mm}$
>
> > [!success] Answer
> > (a) Clavarino: **27.7 mm**; (b) Distortion energy: **32.8 mm**; (c) Maximum shear: **41.4 mm** (most conservative).

Examples 7.11 and 7.12 in Khurmi apply these same thick-cylinder formulas to a full hydraulic cylinder and hydraulic press drawing assembly *(Khurmi Ch. 7, pp. 239-249)*.

## 6. Compound cylindrical shells

In a single thick-walled cylinder, the inner bore approaches yield while the outer skin carries far less tension. That uneven load distribution wastes metal and caps the maximum holdable pressure. A **compound cylinder** solves this mechanically by building the barrel from two concentric tubes: the outer jacket is bored slightly smaller than the outside diameter of the inner tube, heated until it expands, slipped over the inner tube, and allowed to cool and shrink tightly in place *(Khurmi Ch. 7, p. 241)*.

![[15.1-06-compound-cylinder.webp|300]]
*Fig. 7.8. Compound cylindrical shell formed by shrinking an outer jacket onto an inner cylinder. (Khurmi Ch. 7, p. 241)*

Once cooled, the radial **contact (shrinkage) pressure** $p$ at the mating radius $r_2$ squeezes the inner tube into **initial hoop compression** and pulls the outer jacket into **initial hoop tension**. When pressurized working fluid enters the bore, the fluid hoop tension must first cancel the built-in compression at the inner surface before the metal even goes into net tension. Superposing the two profiles flattens the final stress curve across the combined wall (Fig. 7.9 e) so the same steel holds a much higher operating pressure.

![[15.1-07-compound-stress-distribution.webp|560]]
*Fig. 7.9. Stresses in a compound cylinder: (b) inner tube compressed by shrink pressure, (c) outer tube stretched, (d) individual shrink and fluid stress curves, and (e) flatter resultant tangential stress across the wall. (Khurmi Ch. 7, p. 242)*

For two cylinders of the same material (modulus $E$) with inner radius $r_1$, mating junction radius $r_2$, outer radius $r_3$, and **radial interference** $\delta_r$ (the difference in radii at the junction before shrinking), matching the radial displacements at $r_2$ gives the contact pressure *(Khurmi Ch. 7, pp. 243-245)*:

$$p = \frac{E\,\delta_r}{r_2}\left[\frac{(r_3^2 - r_2^2)(r_2^2 - r_1^2)}{2\,r_2^2\,(r_3^2 - r_1^2)}\right]$$

Applying Lamé's equations separately to the inner tube (under external pressure $p$ at $r_2$) and the outer tube (under internal pressure $p$ at $r_2$) gives the four initial shrink stresses:

| Location | Initial shrink hoop stress |
|---|---|
| Inner tube, inner surface ($r_1$) | $-\dfrac{2p\,r_2^2}{r_2^2 - r_1^2}$ |
| Inner tube, outer surface ($r_2$) | $-p\,\dfrac{r_2^2 + r_1^2}{r_2^2 - r_1^2}$ |
| Outer tube, inner surface ($r_2$) | $+p\,\dfrac{r_3^2 + r_2^2}{r_3^2 - r_2^2}$ |
| Outer tube, outer surface ($r_3$) | $+\dfrac{2p\,r_2^2}{r_3^2 - r_2^2}$ |

> [!tip] Quick fact
> **Radius vs. diameter interference trap.** Khurmi's contact-pressure formula uses $\delta_r$, the difference of **radii** at the mating surface. Problem statements frequently give the difference of **diameters** ($\delta_d = 2\delta_r$). Always divide diametral interference by 2 before substituting, or you will double $p$ and every shrink stress.

> [!example] Worked Example 11. Shrink-fit stresses (Khurmi Example 7.13)
> A steel tube of 240 mm outside diameter is shrunk onto another tube of 80 mm inside diameter; the junction diameter is 160 mm. Before shrinking, the difference of **diameters** at the junction was 0.08 mm. Take $E = 200$ GPa. Find the tangential stress at the outer surface of the inner tube, the tangential stress at the inner surface of the outer tube, and the radial stress at the junction. *(Khurmi Ch. 7, pp. 250-251)*
>
> *Basis:* Same-material compound steel cylinder; $r_1 = 40$ mm, $r_2 = 80$ mm, $r_3 = 120$ mm, $\delta_r = 0.08/2 = 0.04$ mm, $E = 200\,000$ MPa.
>
> **1. Contact pressure at the junction**
>
> $p = \dfrac{(200\,000\ \text{MPa})(0.04\ \text{mm})}{80\ \text{mm}}\left[\dfrac{(120^2 - 80^2)(80^2 - 40^2)}{2(80^2)(120^2 - 40^2)}\right] = 100 \times 0.234375 = 23.44\ \text{MPa}$
>
> **2. Inner tube, outer surface ($r_2$)**
>
> $\sigma_{t(\text{in}, r_2)} = -23.44 \times \dfrac{80^2 + 40^2}{80^2 - 40^2} = -23.44 \times \dfrac{8000}{4800} = -39.06\ \text{MPa}$
>
> **3. Outer tube, inner surface ($r_2$)**
>
> $\sigma_{t(\text{out}, r_2)} = +23.44 \times \dfrac{120^2 + 80^2}{120^2 - 80^2} = 23.44 \times \dfrac{20\,800}{8000} = +60.94\ \text{MPa}$
>
> > [!success] Answer
> > Inner tube outer surface: **$-39.1$ MPa** (compression); outer tube inner surface: **$+60.9$ MPa** (tension); radial stress at junction: **$-23.4$ MPa**.

> [!example] Worked Example 12. Shrink fit plus internal fluid pressure (Khurmi Example 7.14)
> A shrink-fit assembly with inner diameter 120 mm, junction diameter 160 mm, and outer diameter 200 mm has a contact pressure of 8 MPa after shrinking. Fluid at 60 MPa is then admitted. Find the resultant hoop stresses at the inner surface, at the mating surface, and at the outer surface. *(Khurmi Ch. 7, pp. 251-252)*
>
> *Basis:* Superposition of shrink-fit Lamé stresses ($p = 8$ MPa) and full-wall fluid Lamé stresses ($p_f = 60$ MPa); $r_1 = 60$ mm, $r_2 = 80$ mm, $r_3 = 100$ mm.
>
> **1. Shrink stresses ($p = 8$ MPa)**
>
> Inner tube, bore: $-\dfrac{2(8)(80^2)}{80^2 - 60^2} = -36.57\ \text{MPa}$
>
> Inner tube, junction: $-8\dfrac{80^2 + 60^2}{80^2 - 60^2} = -28.57\ \text{MPa}$
>
> Outer tube, junction: $+8\dfrac{100^2 + 80^2}{100^2 - 80^2} = +36.44\ \text{MPa}$
>
> Outer tube, outside: $+\dfrac{2(8)(80^2)}{100^2 - 80^2} = +28.44\ \text{MPa}$
>
> **2. Fluid stresses (whole wall $r_1 = 60$ to $r_3 = 100$, $p_f = 60$ MPa)**
>
> $A = \dfrac{60 \times 60^2}{100^2 - 60^2} = 33.75\ \text{MPa}$
>
> At $x = 60$ mm: $33.75\left(1 + \dfrac{100^2}{60^2}\right) = 127.50\ \text{MPa}$
>
> At $x = 80$ mm: $33.75\left(1 + \dfrac{100^2}{80^2}\right) = 86.48\ \text{MPa}$
>
> At $x = 100$ mm: $33.75(1 + 1) = 67.50\ \text{MPa}$
>
> **3. Resultant hoop stresses**
>
> Inner surface: $127.50 - 36.57 = 90.93\ \text{MPa}$
>
> Inner tube at junction: $86.48 - 28.57 = 57.91\ \text{MPa}$
>
> Outer tube at junction: $86.48 + 36.44 = 122.93\ \text{MPa}$
>
> Outer surface: $67.50 + 28.44 = 95.94\ \text{MPa}$
>
> > [!success] Answer
> > **90.9 MPa** at the bore; **57.9 MPa** (inner tube) and **122.9 MPa** (outer tube) at the mating surface; **95.9 MPa** at the outer surface.[^ex714]

Without the shrink fit, the bore alone would carry 127.5 MPa while the outer surface carried only 67.5 MPa; with it, peak stress drops to 122.9 MPa and the wall carries the load more uniformly.

## 7. Cylinder heads and cover plates

Every closed pressure vessel, steam chest, and hydraulic press cylinder must be capped at its ends with a head or removable cover plate. A **flat head** spans the bore like a circular or rectangular beam plate supported around its rim, so internal pressure bends it outward and produces high bending stress proportional to $(d/t_1)^2$. A **dished or hemispherical head** curves into the pressure like a dome, converting the load into membrane tension so it can be far thinner and lighter than a flat plate of the same diameter *(Khurmi Ch. 7, pp. 252-255)*.

**Circular flat plate.** Thickness $t_1 = k_1\,d\sqrt{p/\sigma_t}$, with empirical constant $k_1$ from Table 7.2 (rigidly fixed edges share bending moment at the rim and therefore need thinner plates than freely supported covers):

| Material | Freely supported | Fixed (cast integral) |
|---|---|---|
| Cast iron | 0.54 | 0.44 |
| Mild steel | 0.42 | 0.35 |

*Table 7.2. Constant $k_1$ for circular flat plates. (Khurmi Ch. 7, p. 253)*

**Rectangular flat plate ($a \times b$).** For steam-chest covers and inspection doors:

$$t_1 = a\,b\,k_2\sqrt{\frac{p}{\sigma_t(a^2 + b^2)}}$$

Here $k_2 = 0.75$ (cast iron, freely supported), $0.62$ (cast iron, fixed), $0.60$ (mild steel, freely supported), and $0.49$ (mild steel, fixed) *(Khurmi Ch. 7, p. 253)*.

**Riveted or welded dished head.** For a spherical-segment dished head with inside crown radius $R$ (not exceeding $d$) and ultimate tensile strength $\sigma_u$:

$$t_1 = \frac{4.16\,p\,R}{\sigma_u} \quad (\text{solid head}), \qquad t_1 = \frac{4.8\,p\,R}{\sigma_u} \quad (\text{with manhole or opening})$$

An opening cuts away load-carrying metal near the crown, so the coefficient increases from 4.16 to 4.8. A full **hemispherical head** welded or cast integrally reduces directly to the thin-sphere equation $t_1 = pd/(4\sigma_t)$.

**Unstayed flat head or cover (Fig. 7.13).** Thickness $t_1 = d\sqrt{k\,p/\sigma_t}$, where $k$ from Table 7.3 reflects edge restraint *(Khurmi Ch. 7, p. 255)*: $k = 0.162$ for a plate riveted or rigidly bolted to a shell flange or an integral flat head up to 600 mm diameter; $0.25$ for a butt-welded or integral forged head; $0.30$ for a flanged plate lap-jointed to the shell; and $0.50$ for a flat plate attached by a fillet weld.

![[15.1-08-flat-and-dished-heads.webp|560]]
*Fig. 7.13. Types of unstayed flat heads and covers; each attachment geometry corresponds to its own empirical coefficient $k$ in Table 7.3. (Khurmi Ch. 7, p. 255)*

> [!tip] Quick fact
> **Head strength ranking for equal thickness:** hemispherical (strongest, $t_1 = pd/4\sigma_t$, half the cylinder shell) > ellipsoidal / torispherical dished ($t_1 = 4.16pR/\sigma_u$) > flat circular plate ($t_1 = k_1 d\sqrt{p/\sigma_t}$, thickest because it works in bending). Always verify whether the dished-head formula uses **ultimate** stress $\sigma_u$ (4.16 or 4.8) rather than allowable stress $\sigma_t$.

> [!example] Worked Example 13. Thick wall and integral flat head (Khurmi Example 7.15)
> A cast-iron cylinder of 160 mm inside diameter carries 15 MPa with permissible stress 25 MPa and a flat head cast integrally. Find the wall and head thicknesses. *(Khurmi Ch. 7, p. 256)*
>
> *Basis:* Brittle thick cylinder (Lamé) and fixed cast-iron circular flat plate ($k_1 = 0.44$); $r_i = 80$ mm, $d = 160$ mm.
>
> **1. Cylinder wall (Lamé)**
>
> $t = 80\left[\sqrt{\dfrac{25 + 15}{25 - 15}} - 1\right] = 80(2 - 1) = 80.0\ \text{mm}$
>
> **2. Integral flat head ($k_1 = 0.44$)**
>
> $t_1 = 0.44(160\ \text{mm})\sqrt{\dfrac{15\ \text{MPa}}{25\ \text{MPa}}} = 54.5\ \text{mm}$
>
> > [!success] Answer
> > Wall thickness **80 mm**; head thickness **54.5 mm** (Khurmi adopts 60 mm).

> [!example] Worked Example 14. Rectangular steam-chest cover (Khurmi Example 7.16)
> A freely supported cast-iron steam-chest cover measures 240 mm by 380 mm and holds steam at 1.2 MPa with allowable stress 35 MPa. Find the cover thickness. *(Khurmi Ch. 7, p. 256)*
>
> *Basis:* Rectangular flat plate, cast iron freely supported ($k_2 = 0.75$).
>
> $t_1 = (380)(240)(0.75)\sqrt{\dfrac{1.2}{35(380^2 + 240^2)}} = 68\,400 \times 0.0004120 = 28.2\ \text{mm}$
>
> > [!success] Answer
> > $t_1 = 28.2$ mm (adopt 30 mm).

> [!example] Worked Example 15. Welded drum and dished head (Khurmi Example 7.17)
> A 500 mm fusion-welded steel drum holds ammonia at 6 MPa with a dished head of crown radius 450 mm. Material is steel Fe 360 ($\sigma_u = 360$ MPa) with a factor of safety of 6. Find the shell and head thicknesses. *(Khurmi Ch. 7, pp. 256-257)*
>
> *Basis:* $\sigma_t = 360/6 = 60$ MPa; thin shell and solid dished head.
>
> **1. Cylindrical wall**
>
> $t = \dfrac{p\,d}{2\sigma_t} = \dfrac{(6\ \text{MPa})(500\ \text{mm})}{2(60\ \text{MPa})} = 25.0\ \text{mm}$
>
> **2. Dished head (uses $\sigma_u$)**
>
> $t_1 = \dfrac{4.16\,p\,R}{\sigma_u} = \dfrac{4.16(6\ \text{MPa})(450\ \text{mm})}{360\ \text{MPa}} = 31.2\ \text{mm}$
>
> > [!success] Answer
> > Wall **25 mm**; head **31.2 mm** (adopt 32 mm).

> [!example] Worked Example 16. Hemispherical ends (Khurmi Example 7.18)
> A cylinder of 1 m inside diameter has hemispherical ends and carries 2 MPa. Take $\sigma_u = 420$ MPa and F.S. = 6. Find the shell and end thicknesses. *(Khurmi Ch. 7, p. 257)*
>
> *Basis:* $\sigma_t = 420/6 = 70$ MPa; $d = 1000$ mm.
>
> **1. Cylindrical shell**
>
> $t = \dfrac{(2\ \text{MPa})(1000\ \text{mm})}{2(70\ \text{MPa})} = 14.29\ \text{mm}$
>
> **2. Hemispherical ends**
>
> $t_1 = \dfrac{(2\ \text{MPa})(1000\ \text{mm})}{4(70\ \text{MPa})} = 7.14\ \text{mm}$
>
> > [!success] Answer
> > Cylinder **14.3 mm** (adopt 15 mm); hemispherical ends **7.15 mm** (adopt 8 mm).

> [!example] Worked Example 17. Thick wall and bolted cover (Khurmi Example 7.19)
> A cast-steel cylinder of 350 mm inside diameter holds 13.5 MPa with hoop stress limited to 55 MPa. Alloy-steel bolted cover plates have a working stress of 65 MPa. Find the wall and cover thicknesses. *(Khurmi Ch. 7, p. 257)*
>
> *Basis:* Thick cylinder (Lamé, $r_i = 175$ mm) and unstayed rigidly bolted flat cover ($k = 0.162$).
>
> **1. Cylinder wall (Lamé)**
>
> $t = 175\left[\sqrt{\dfrac{55 + 13.5}{55 - 13.5}} - 1\right] = 175(1.2848 - 1) = 49.8\ \text{mm}$
>
> **2. Bolted cover plate ($k = 0.162$)**
>
> $t_1 = 350\sqrt{\dfrac{0.162 \times 13.5}{65}} = 64.2\ \text{mm}$
>
> > [!success] Answer
> > Wall **49.8 mm** (adopt 50 mm); cover plates **64.2 mm** (adopt 65 mm).

## 8. Pipes and pipe joints

### 8.1 Pipe materials and stresses

A pipe is simply a long cylindrical pressure vessel used to convey steam, water, oil, air, or gas between plant equipment. Pipes run across plant racks, underground trenches, and pump connections, so the wall must survive internal pressure together with handling loads, threading cuts, corrosion, and pressure surges. **Cast-iron pipes are limited to about 0.7 MPa** because brittle cast iron fractures under the shock waves of water hammer; they are used mainly for underground water and sewage mains. Ductile wrought-iron and steel pipes handle steam, compressed air, and oil, while high-pressure petroleum lines above 4 MPa and 440 °C use solid-drawn chrome-molybdenum alloy steel to resist creep and oxidation *(Khurmi Ch. 8, p. 261)*.

Stress analysis follows Lamé's equations (Section 5.1). Khurmi uses the **thick-pipe** formula when $D/t < 20$ or $\sigma_t/p < 6$, and the **thin-pipe** formula when $D/t > 20$ and $\sigma_t/p > 6$ *(Khurmi Ch. 8, pp. 262, 265)*.

| Pipe material and service | Allowable tensile stress (MPa) |
|---|---|
| Cast-iron steam or water pipes | 14 |
| Cast-iron steam-engine cylinders | 12.5 |
| Lap-welded wrought-iron tubes | 60 |
| Solid-drawn steel tubes | 140 |
| Copper steam pipes | 25 |
| Lead pipes | 1.6 |

*Table 8.1. Allowable tensile stress for pipes. (Khurmi Ch. 8, p. 263)*

Example 8.1 in Khurmi repeats Example 7.7 (the same 200 mm bore, 50 mm wall cast-iron cylinder at 5 MPa) across six radii; tangential stress drops from 13 MPa at the bore to 8 MPa outside while radial stress rises from $-5$ MPa to 0 *(Khurmi Ch. 8, pp. 263-264)*.

### 8.2 Design of a pipe

Pipe sizing happens in two steps *(Khurmi Ch. 8, p. 265)*:

1. **Inside diameter from continuity.** From $Q = \frac{\pi}{4}D^2 v$, the bore diameter is $D = \sqrt{4Q/(\pi v)} = 1.13\sqrt{Q/v}$, with volumetric flow rate $Q$ and fluid velocity $v$ in consistent length and time units.
2. **Wall thickness with Weisbach's allowance.** Add an empirical constant $C$ to the thin-shell hoop thickness so the finished pipe survives casting eccentricity, thread cutting, handling, and corrosion:

$$t = \frac{p\,D}{2\sigma_t} + C$$

Weisbach's constant $C$ is **9 mm for cast iron**, **3 mm for mild steel**, **4 mm for zinc and lead**, and **5 mm for copper** *(Khurmi Ch. 8, p. 265)*. Cast iron requires the largest allowance (9 mm) to cover core shift during sand casting.

> [!tip] Quick fact
> Always convert $Q$ (often given in $\text{m}^3/\text{h}$) and $v$ (given in $\text{m/s}$) to the **same time unit** before applying $D = 1.13\sqrt{Q/v}$, and add Weisbach's constant $C$ **after** evaluating $pD/(2\sigma_t)$.

> [!example] Worked Example 18. Steam pipe sizing (Khurmi Example 8.2)
> A solid-drawn steel pipe carries $2400\ \text{m}^3/\text{h}$ of steam at 1.4 MPa with a velocity of 30 m/s. Allowable tensile stress is 40 MPa. Find the inside diameter and wall thickness. *(Khurmi Ch. 8, p. 266)*
>
> *Basis:* Continuity equation and thin-pipe formula with steel constant $C = 3$ mm.
>
> **1. Inside diameter**
>
> $Q = \dfrac{2400\ \text{m}^3/\text{h}}{3600\ \text{s/h}} = 0.6667\ \text{m}^3/\text{s}$ (or $40\ \text{m}^3/\text{min}$ with $v = 1800\ \text{m/min}$)
>
> $D = 1.13\sqrt{\dfrac{0.6667\ \text{m}^3/\text{s}}{30\ \text{m/s}}} = 0.1685\ \text{m}$; adopt **170 mm**
>
> **2. Wall thickness ($C = 3$ mm for mild steel)**
>
> $t = \dfrac{(1.4\ \text{MPa})(170\ \text{mm})}{2(40\ \text{MPa})} + 3\ \text{mm} = 2.98 + 3 = 5.98\ \text{mm}$
>
> > [!success] Answer
> > $D = 170$ mm; $t = 6$ mm.

### 8.3 Pipe joints

Pipes are manufactured in standard transportable lengths and joined on site to form continuous runs. The choice of joint depends on pressure, fluid temperature, bore size, and whether the line must be dismantled for maintenance *(Khurmi Ch. 8, pp. 266-267)*:

1. **Socket or coupler joint.** An internally threaded collar screws half onto each externally threaded pipe end, sealed with hemp or jute. Used on low-pressure small-bore water lines.
2. **Nipple joint.** A short externally threaded sleeve screws inside two internally threaded pipe ends. Its main drawback is that the internal sleeve **reduces the flow area** and increases head loss.
3. **Union joint.** A three-piece fitting with a captive coupler nut lets technicians disconnect a pipeline without rotating either pipe run.
4. **Spigot and socket joint.** The plain end (spigot) of one cast-iron pipe slips into the flared bell (socket) of the next, and the annular gap is caulked with tarred rope and poured molten lead. Used for underground cast-iron water mains because the flexible lead seal tolerates slight ground settlement and angular deflection.
5. **Expansion joints and bends.** Long steam mains expand thermally as they warm up; if restrained rigidly, thermal compression would buckle the line or crack cast-iron fittings. A curved **expansion bend** (U-loop) or a sliding/corrugated **expansion joint** absorbs the axial growth safely.

![[15.1-09a-socket-joint.webp|360]]
*Fig. 8.2. Socket or coupler joint for small low-pressure pipes. (Khurmi Ch. 8, p. 266)*

![[15.1-09-pipe-joints.webp|520]]
*Figs. 8.3 and 8.4. Nipple joint (left, note reduced bore) and union joint with captive coupler nut (right). (Khurmi Ch. 8, p. 266)*

![[15.1-10-spigot-socket.webp|420]]
*Fig. 8.5. Spigot and socket joint caulked with rope and molten lead for underground mains. (Khurmi Ch. 8, p. 267)*

![[15.1-11-expansion-bends-joints.webp|520]]
*Figs. 8.6 and 8.7. Expansion bends and sliding/corrugated expansion joints for thermal growth in steam lines. (Khurmi Ch. 8, p. 267)*

### 8.4 Flanged pipe joints

For medium and high pressures where threaded fittings would leak or strip, **flanged joints** bolt two wide collars face-to-face with a compressible gasket (soft rubber or canvas for low pressure; a gutta-percha ring in a spigot recess for high hydraulic pressure) clamped between them *(Khurmi Ch. 8, pp. 268-279)*. Cast-iron pipes use integral cast flanges, reinforced with radial ribs between bolt holes at higher pressures, whereas larger steel pipes use loose screwed or welded steel flanges.

![[15.1-12-flanged-joint.webp|520]]
*Fig. 8.8. Cast-iron circular flanged pipe joint showing flange thickness $t_f$, pitch circle diameter $D_p$, bolt-hole circle $D_1$, and bending section X–X. (Khurmi Ch. 8, p. 268)*

![[15.1-13-ribbed-screwed-flange.webp|520]]
*Fig. 8.10. (a) Integral cast-iron flange strengthened by radial ribs between bolt holes; (b) loose screwed flange for larger steel pipes. (Khurmi Ch. 8, p. 268)*

> [!tip] Quick fact
> Indian Boiler Regulations (IBR) divide steam pipe flanges into five pressure classes: Class I ($\le 0.35$ MPa), Class II (0.35 to 0.7 MPa), Class III (0.7 to 1.05 MPa), Class IV (1.05 to 1.75 MPa), and Class V (1.75 to 2.45 MPa). Bolt counts are multiples of 4 so the flange can be oriented symmetrically in 90° steps. Never use bolts smaller than 16 mm on a circular leak-tight joint, because smaller bolts are easily twisted off during wrench tightening. *(Khurmi Ch. 8, pp. 269, 271)*

#### Circular flanged pipe joint

At the verge of leaking, fluid seeps across the gasket right up to the inner edge of the bolt holes on diameter $D_1 = D_p - d_1$. The resulting separating force $F = \frac{\pi}{4} D_1^2 p$ is resisted by $n$ bolts in tension ($\frac{\pi}{4} d_c^2 \sigma_t n$). Each bolt pulls on the flange ring at lever arm $y = [D_p - (D + 2t)]/2$ from bending section X–X tangent to the pipe outer wall, creating bending moment $M = (F/n) y$ across segment width $x$ with section modulus $Z = \frac{1}{6} x t_f^2$. Standard empirical proportions *(Khurmi Ch. 8, pp. 271-272)*:

- Nominal bolt diameter: $d = 0.75 t + 10\ \text{mm}$
- Number of bolts (even): $n = 0.0275 D + 1.6$ ($D$ in mm)
- Flange thickness and width: $t_f = 1.5 t + 3\ \text{mm}$; $B = 2.3 d$
- Outside and pitch circle diameters: $D_o = D + 2t + 2B$; $D_p = D + 2t + 2d + 12\ \text{mm}$
- Circumferential pitch check for leak-tightness: $p_c = \dfrac{\pi D_p}{n}$ should lie between $20\sqrt{d_1}$ and $30\sqrt{d_1}$ mm (where $d_1$ is the bolt-hole diameter). If bolts sit farther apart than $30\sqrt{d_1}$, the flange bows between bolts and the gasket leaks.

> [!example] Worked Example 19. Circular flanged joint proportions (Khurmi Example 8.3)
> Find the dimensions of a circular flanged joint for a cast-iron pipe of 250 mm bore carrying $0.7\ \text{N/mm}^2$. *(Khurmi Ch. 8, p. 272)*
>
> *Basis:* Cast-iron pipe from Table 8.1 ($\sigma_t = 14$ MPa) and Weisbach $C = 9$ mm.
>
> $t = \dfrac{(0.7)(250)}{2(14)} + 9 = 15.25\ \text{mm} \implies 16\ \text{mm}$
>
> $d = 0.75(16) + 10 = 22\ \text{mm}$; $n = 0.0275(250) + 1.6 = 8.475 \implies 10$ bolts
>
> $t_f = 1.5(16) + 3 = 27\ \text{mm}$; $B = 2.3(22) = 50.6\ \text{mm} \implies 52\ \text{mm}$
>
> $D_o = 250 + 2(16) + 2(52) = 386\ \text{mm}$; $D_p = 250 + 2(16) + 2(22) + 12 = 338\ \text{mm}$
>
> $p_c = \dfrac{\pi(338)}{10} = 106.2\ \text{mm}$ (with $d_1 = 22 + 3 = 25$ mm, $20\sqrt{d_1} = 100$ mm to $30\sqrt{d_1} = 150$ mm, satisfactory).[^ex83]
>
> > [!success] Answer
> > $t = 16$ mm, $d = 22$ mm, $n = 10$ bolts, $t_f = 27$ mm, $B = 52$ mm, $D_o = 386$ mm, $D_p = 338$ mm.

> [!example] Worked Example 20. Bending stress in a circular flange (Khurmi Example 8.4)
> A 200 mm cast-iron pipe carries $0.35\ \text{N/mm}^2$ with eight M16 bolts on $D_p = 290$ mm and flange thickness $t_f = 20$ mm. Segment width is $x = 90$ mm. Find the working bending stress in the flange. *(Khurmi Ch. 8, pp. 273-274)*
>
> *Basis:* Cast-iron pipe ($\sigma_t = 14$ MPa, $C = 9$ mm); bolt hole $d_1 = 16 + 2 = 18$ mm.
>
> $t = \dfrac{(0.35)(200)}{2(14)} + 9 = 11.5\ \text{mm} \implies 12\ \text{mm}$; $D_1 = 290 - 18 = 272\ \text{mm}$
>
> $F = \dfrac{\pi}{4}(272)^2(0.35) = 20\,337\ \text{N}$ (book rounds to $20\,340$ N)
>
> $y = \dfrac{D_p - (D + 2t)}{2} = \dfrac{290 - 224}{2} = 33\ \text{mm}$
>
> $M = \dfrac{20\,337}{8} \times 33 = 83\,892\ \text{N}\cdot\text{mm}$
>
> $Z = \dfrac{1}{6}(90)(20)^2 = 6000\ \text{mm}^3 \implies \sigma_b = \dfrac{83\,892}{6000} = 13.98\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_b = 13.98$ MPa.

#### Hydraulic pipe joints (oval and square flanges)

At high hydraulic pressures, flat gaskets blow out and thin-pipe formulas fail. Cast-iron **oval two-bolt (Armstrong) flanges** serve 5 to 14 MPa up to 175 mm bore, while forged-steel **square four-bolt flanges** serve 8.4 to 47.5 MPa for bores up to 50 mm *(Khurmi Ch. 8, pp. 269-271, 274-279)*. Both trap a gutta-percha packing ring of outside diameter $D_1$ inside a machined spigot-and-socket recess so fluid pressure energizes the seal instead of extruding it.

![[15.1-14-hydraulic-oval-flange.webp|520]]
*Fig. 8.11. Oval hydraulic pipe joint (two-bolt Armstrong design) with spigot-and-socket packing recess. (Khurmi Ch. 8, p. 269)*

![[15.1-15-square-flanged-joint.webp|520]]
*Fig. 8.14. Square four-bolt flanged pipe joint for high hydraulic pressures and bending section A–A. (Khurmi Ch. 8, p. 277)*

Design equations for hydraulic flanged joints:

1. Size the pipe wall using Lamé's thick-cylinder formula $t = R\left[\sqrt{(\sigma_t + p)/(\sigma_t - p)} - 1\right]$.
2. Compute total separating force $F = \frac{\pi}{4} D_1^2 p$ (fluid load on bore plus packing compression). Each bolt carries $F_b = F/2$ (oval) or $F_b = F/4$ (square), with nominal bolt diameter $d \approx d_c / 0.84$ (minimum 12 mm).
3. For an oval flange, $D_o = D + 2t + 4.6 d$ and $D_p = D_o - (3t + 20\ \text{mm})$, and flange thickness follows from $M_{xx} = F_b e = \frac{1}{6} b t_f^2 \sigma_b$.
4. For a square flange, bolt-circle diagonal $L = D + 2t + 2d$, bolt spacing $L_1 = L/\sqrt{2}$, flange side $L_2 = L_1 + 2d$, and net bending moment across section A–A is $M = M_1 - M_2$ where $M_1 = 2 F_b (L_1/2)$ and $M_2 = 2 F_b (0.6366\, r_m)$.

> [!example] Worked Example 21. Oval and square hydraulic flanged joints (Khurmi Examples 8.5 and 8.6)
> Design (1) an oval two-bolt flange and (2) a square four-bolt flange for a 50 mm bore hydraulic pipe carrying $p = 7\ \text{N/mm}^2$ with a 10 mm wide packing ring ($D_1 = 70$ mm). For the oval joint, $\sigma_t = 20$ MPa and $\sigma_{tb} = 60$ MPa. For the square joint, $\sigma_t = 21$ MPa and $\sigma_{tb} = 28$ MPa. *(Khurmi Ch. 8, pp. 275-279)*
>
> **1. Oval flange (Example 8.5)**
>
> $t = 25\left[\sqrt{\dfrac{20 + 7}{20 - 7}} - 1\right] = 11.03\ \text{mm} \implies 12\ \text{mm}$
>
> $F = \dfrac{\pi}{4}(70)^2(7) = 26\,939\ \text{N}$; $F_b = \dfrac{26\,939}{2} = 13\,470\ \text{N}$
>
> $d_c = \sqrt{\dfrac{13\,470}{\frac{\pi}{4}(60)}} = 16.91\ \text{mm} \implies d = 22\ \text{mm}$
>
> $D_o = 50 + 24 + 4.6(22) = 175.2\ \text{mm} \implies 180\ \text{mm}$; $D_p = 180 - [3(12) + 20] = 124\ \text{mm}$
>
> With layout width $b = 89$ mm and lever arm $e = 33$ mm: $t_f = \sqrt{\dfrac{6(13\,470)(33)}{20 \times 89}} = 38.7\ \text{mm} \implies 40\ \text{mm}$
>
> **2. Square flange (Example 8.6)**
>
> $t = 25\left[\sqrt{\dfrac{21 + 7}{21 - 7}} - 1\right] = 10.36\ \text{mm} \implies 12\ \text{mm}$
>
> $F_b = \dfrac{26\,939}{4} = 6735\ \text{N}$; $d_c = \sqrt{\dfrac{6735}{\frac{\pi}{4}(28)}} = 17.50\ \text{mm} \implies d = 22\ \text{mm}$
>
> $L = 50 + 24 + 44 = 118\ \text{mm}$; $L_1 = 118/\sqrt{2} = 83.4\ \text{mm}$ (book: 83.5 mm); $L_2 = 83.5 + 44 = 127.5\ \text{mm}$
>
> Net $M = 2(6735)(83.5/2 - 23.1) = 251\,208\ \text{N}\cdot\text{mm}$; with $b = 127.5 - 74 = 53.5$ mm, $t_f = \sqrt{\dfrac{6(251\,208)}{21 \times 53.5}} = 36.6\ \text{mm} \implies 38\ \text{mm}$
>
> > [!success] Answer
> > Oval flange: $t = 12$ mm, $d = 22$ mm, $D_o = 180$ mm, $t_f = 40$ mm. Square flange: $t = 12$ mm, $d = 22$ mm, $L_2 = 127.5$ mm, $t_f = 38$ mm.

## 9. Self-checks

> [!question]- 1. Why is a thin cylindrical pressure vessel designed on hoop stress rather than longitudinal stress?
> > [!success]- Answer
> > For the same $p$, $d$, and $t$, the hoop stress $pd/2t$ is twice the longitudinal stress $pd/4t$. A wall sized for hoop stress is automatically safe on the transverse section unless the circumferential seam efficiency is less than half the longitudinal seam efficiency.

> [!question]- 2. A cylinder and a sphere have the same diameter, internal pressure, and allowable stress. Compare their required wall thicknesses.
> > [!success]- Answer
> > The sphere needs half the wall thickness: $t = pd/4\sigma_t$ compared to $pd/2\sigma_t$, because every diametral cut of a sphere behaves like the transverse section of a cylinder.

> [!question]- 3. Where is the tangential stress largest in a thick cylinder under internal pressure, and what is the radial stress there?
> > [!success]- Answer
> > Both peak at the inner bore ($x = r_i$). The radial stress equals $-p$ (compressive) at the bore and drops to zero at the outer surface ($x = r_o$).

> [!question]- 4. Which thick-cylinder thickness equation applies to (a) a cast-iron cylinder, (b) a ductile open-ended ram cylinder, (c) a closed-end ductile steel vessel, and (d) a high-pressure oil pipeline?
> > [!success]- Answer
> > (a) Lamé's maximum normal stress equation; (b) Birnie's equation; (c) Clavarino's equation, distortion-energy (von Mises), or Lamé's maximum-shear equation; (d) Barlow's equation.

> [!question]- 5. In Worked Example 9, why did adding wall thickness fail to produce a solution under the maximum-shear equation?
> > [!success]- Answer
> > The allowable shear stress ($\tau = 9$ MPa) was smaller than the internal pressure ($p = 10$ MPa). Because $\tau - p$ sits in the denominator under the square root, no real thickness exists; even an infinitely thick single wall has bore hoop stress approaching $p$ and radial stress $-p$, so the bore shear stress never drops below $p$.

> [!question]- 6. How does shrinking an outer jacket onto an inner cylinder raise its pressure capacity?
> > [!success]- Answer
> > The shrink fit puts the inner bore into initial hoop compression before fluid enters. Operating fluid pressure must overcome that compression first, which lowers peak bore tension and evens out stress across the combined wall.

> [!question]- 7. Why are flat cylinder heads much thicker than the cylindrical shell they close?
> > [!success]- Answer
> > A flat plate carries fluid pressure by plate bending, where stress scales with $(d/t_1)^2$, whereas a curved shell or hemispherical dome carries pressure by direct membrane tension.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Thin cylinder thickness or stress**
- **Spot it:** "tank", "air receiver", "boiler shell", or "cylindrical vessel" with wall thickness small compared to diameter ($t/d < 0.1$).
- **3-Minute Steps:** 1) Find allowable stress $\sigma_t$ (given, $\sigma_y/N$, or $\sigma_u/N$). 2) Compute $t = pd/(2\sigma_t\eta_l)$, or $t = pr_i/(SE - 0.6p) + C$ if ASME Section VIII is explicitly named. 3) Compute $\sigma_{t2} = pd/(4t\eta_c)$ only if longitudinal stress is asked.
- **Traps & conventions:** Forgetting joint efficiency $\eta_l$; plugging radius where diameter belongs; using $pd/4t$ for the governing wall stress; ignoring boiler-code minimum plate thickness (Table 7.1).
- **Sanity check:** $t/d$ stays well below 0.1; if $t/d > 0.1$, switch to Pattern 3.

**Pattern 2. Spherical vessel or hemispherical head**
- **Spot it:** "spherical tank", "LPG sphere", "hemispherical head", or "bursting pressure of a sphere".
- **3-Minute Steps:** 1) Apply $\sigma_t = pd/(4t\eta)$. 2) For bursting pressure, substitute ultimate strength $\sigma_u$ so $p_{\text{burst}} = 4t\eta\sigma_u/d$.
- **Traps & conventions:** Using $pd/2t$ (cylinder formula) doubles the required thickness (Khurmi's own Example 7.3 makes this slip).
- **Sanity check:** A sphere's wall is half that of a cylinder with identical $p$, $d$, and $\sigma_t$.

**Pattern 3. Thick cylinder wall thickness**
- **Spot it:** High pressure (tens of MPa), "hydraulic press", "ram", "jack", "gun barrel", or $t/d > 0.1$.
- **3-Minute Steps:** 1) If force $F$ is given, find $p = F/(\frac{\pi}{4}D^2)$. 2) Match the theory to the material and ends: brittle uses Lamé; ductile uses max shear ($\tau = \sigma_t/2$), distortion energy ($\sigma_t - \sqrt{3}p$), Birnie (open ends), or Clavarino (closed ends). 3) Evaluate $t = r_i[\sqrt{\cdots} - 1]$.
- **Traps & conventions:** Using diameter $d$ instead of inner radius $r_i$ outside the bracket doubles $t$; Faires-based keys often use max shear ($\tau = S_y/2N$) while Khurmi uses Lamé $\sigma_t$; the two choices give very different thicknesses.
- **Sanity check:** As $p$ approaches the allowable ceiling ($\sigma_t$, $\tau$, or $\sigma_t/\sqrt{3}$), $t$ grows sharply; past the ceiling, no single-wall solution exists.

**Pattern 4. Stress at a radius in a thick cylinder**
- **Spot it:** "tangential and radial stress at radius $x$", "outer surface", "middle of the wall", or both $p_i$ and $p_o$ given.
- **3-Minute Steps:** 1) For $p_o = 0$, compute $A = p r_i^2/(r_o^2 - r_i^2)$. 2) Evaluate $\sigma_t = A(1 + r_o^2/x^2)$ and $\sigma_r = A(1 - r_o^2/x^2)$. 3) If $p_o > 0$, use the general two-term Lamé formulas from Section 5.1.
- **Traps & conventions:** Confusing diameters with radii; dropping the negative sign on compressive radial stress.
- **Sanity check:** With $p_o = 0$, $\sigma_r = -p$ at the bore and $\sigma_r = 0$ outside, and $\sigma_t + \sigma_r = 2A$ is constant everywhere in the wall.

**Pattern 5. Pipe bore and wall thickness**
- **Spot it:** "pipe carries ... $\text{m}^3/\text{h}$ at ... m/s velocity", with pressure and allowable stress given.
- **3-Minute Steps:** 1) Convert $Q$ and $v$ to the same time unit (seconds or minutes). 2) Compute $D = 1.13\sqrt{Q/v}$. 3) Compute $t = pD/(2\sigma_t) + C$ using Weisbach's $C$.
- **Traps & conventions:** Mixing $\text{m}^3/\text{h}$ with m/s; omitting constant $C$ when the problem specifies a standard pipe material.
- **Sanity check:** Steam velocities of 20 to 40 m/s for flow rates of a few thousand $\text{m}^3/\text{h}$ yield pipe bores of roughly 150 to 300 mm.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Hoop stress, thin cylinder | $\sigma_{t1} = pd/(2t\eta_l)$ |
| Longitudinal stress, thin cylinder | $\sigma_{t2} = pd/(4t\eta_c)$ |
| ASME Section VIII thin cylinder | $t = p r_i/(S E - 0.6 p) + C$ |
| Thin sphere stress | $\sigma_t = pd/(4t\eta)$ |
| ASME Section VIII thin sphere | $t = p r_i/(2 S E - 0.2 p) + C$ |
| Sphere diameter from volume | $d = (6V/\pi)^{1/3}$ |
| Change in diameter, thin cylinder | $\delta d = \frac{pd^2}{2tE}(1 - \mu/2)$ |
| Change in length, thin cylinder | $\delta l = \frac{pdl}{2tE}(1/2 - \mu)$ |
| Volumetric strain, thin cylinder | $\varepsilon_V = 2\varepsilon_1 + \varepsilon_2 = \frac{pd}{4tE}(5 - 4\mu)$ |
| Change in diameter and volume, sphere | $\delta d = \frac{pd^2}{4tE}(1 - \mu)$; $\delta V = \frac{\pi p d^4}{8tE}(1 - \mu)$ |
| General Lamé stresses ($p_i, p_o$) | $\sigma_{t,r} = \frac{p_i r_i^2 - p_o r_o^2}{r_o^2 - r_i^2} \pm \frac{r_i^2 r_o^2(p_i - p_o)}{(r_o^2 - r_i^2)x^2}$ |
| Lamé stresses ($p_o = 0$) | $\sigma_{t,r} = \frac{p r_i^2}{r_o^2 - r_i^2}(1 \pm r_o^2/x^2)$ |
| Max hoop stress at bore ($p_o = 0$) | $\sigma_{t(\max)} = p(r_o^2 + r_i^2)/(r_o^2 - r_i^2)$ |
| Lamé thickness (brittle) | $t = r_i[\sqrt{(\sigma_t + p)/(\sigma_t - p)} - 1]$ |
| Max shear thickness (ductile, Tresca) | $t = r_i[\sqrt{\tau/(\tau - p)} - 1]$, $\tau = \sigma_t/2$ |
| Distortion energy thickness (von Mises) | $t = r_i[\sqrt{\sigma_t/(\sigma_t - \sqrt{3}\,p)} - 1]$ |
| Birnie thickness (open end, ductile) | $t = r_i[\sqrt{(\sigma_t + (1 - \mu)p)/(\sigma_t - (1 + \mu)p)} - 1]$ |
| Clavarino thickness (closed end, ductile) | $t = r_i[\sqrt{(\sigma_t + (1 - 2\mu)p)/(\sigma_t - (1 + \mu)p)} - 1]$ |
| Barlow pipe thickness | $t = p r_o/\sigma_t$ |
| Khurmi default allowable stress | Brittle $0.125\sigma_u$; ductile $0.8\sigma_y$ |
| Shrink-fit contact pressure | $p = \frac{E\delta_r}{r_2}\frac{(r_3^2 - r_2^2)(r_2^2 - r_1^2)}{2r_2^2(r_3^2 - r_1^2)}$ |
| Circular flat plate | $t_1 = k_1 d\sqrt{p/\sigma_t}$ ($k_1$: 0.54/0.44 CI, 0.42/0.35 MS) |
| Rectangular flat plate | $t_1 = abk_2\sqrt{p/(\sigma_t(a^2 + b^2))}$ |
| Dished head | $t_1 = 4.16pR/\sigma_u$ (4.8 with manhole) |
| Unstayed flat cover | $t_1 = d\sqrt{kp/\sigma_t}$ |
| Pipe inside diameter | $D = 1.13\sqrt{Q/v}$ |
| Pipe wall thickness | $t = pD/(2\sigma_t) + C$ ($C$: CI 9, MS 3, Zn/Pb 4, Cu 5 mm) |
| Circular flange bolt load | $F = \frac{\pi}{4}(D_p - d_1)^2 p = n\frac{\pi}{4}d_c^2\sigma_t$ |
| Circular flange sizing | $d = 0.75t + 10$, $n = 0.0275D + 1.6$, $t_f = 1.5t + 3$ (mm) |
| Hydraulic flange load | $F = \frac{\pi}{4}D_1^2 p$; $F_b = F/2$ (oval) or $F/4$ (square) |

## Appendix B. Board traps

1. **Hoop stress is twice longitudinal stress**, so cylindrical shell thickness is governed by hoop stress unless $\eta_c < \eta_l/2$.
2. **Joint efficiency goes in the denominator**: $\eta_l$ (longitudinal seam) pairs with hoop stress, and $\eta_c$ (circumferential seam) pairs with longitudinal stress.
3. **Spheres use $pd/4t$**, not $pd/2t$; substituting the cylinder formula doubles the wall thickness.
4. **Thin-wall cutoff varies by source**: Khurmi and Llovido use $t/d \le 0.10$, Vallance uses $t/d \le 0.07$, and other mechanics texts use $t/d < 1/20$ ($r/t \ge 10$) or $r_o/r_i < 1.2$.
5. **Thick-cylinder peak location**: tangential tension is largest at the inner bore, and radial stress equals $-p$ at the bore and 0 at the outer surface.
6. **Maximum-shear ceiling**: $\tau = \sigma_t/2$, and no single-wall thickness works once $p \ge \tau$.
7. **Distortion-energy vs. max-shear vs. Clavarino**: all three apply to closed ductile thick cylinders, but Tresca gives the thickest wall, von Mises sits in the middle, and Clavarino gives the thinnest wall.
8. **Birnie vs. Clavarino**: Birnie is for open ends (rams, pistons), and Clavarino is for closed ends; both derive from maximum principal strain.
9. **Shrink-fit radial interference**: the contact-pressure equation takes the difference of **radii** $\delta_r = \delta_d/2$ rather than the difference of diameters.
10. **Boiler-code minimum plate thickness** (Table 7.1) overrides a smaller calculated thickness.
11. **ASME Section VIII convention**: $t = pr_i/(SE - 0.6p) + C$ yields a slightly thicker wall than $pd/(2\sigma\eta)$; apply it only when ASME code design is specified.
12. **Weisbach pipe constant $C$** is added after the hoop calculation $pD/2\sigma_t$, never inside the fraction.
13. **In-plane vs. absolute maximum shear**: Khurmi reports in-plane shear $(\sigma_{t1} - \sigma_{t2})/2 = pd/8t$, whereas 3D Mohr's circle (including $\sigma_3 = 0$ on the outer face) gives absolute maximum shear $\sigma_{t1}/2 = pd/4t$.

## Appendix C. Source index

### 1. Khurmi and Gupta Chapters 7 and 8

Printed pages are the book's own; the PDF page is 13 higher.

| Printed page | Book content | Pack section |
|---|---|---|
| 224-225 | 7.1, 7.2 introduction and classification; 7.3 failure of thin shells; Fig. 7.1 | 1, 2 |
| 226-227 | 7.4 hoop stress; Fig. 7.2; notes; Table 7.1; 7.5 longitudinal stress; Fig. 7.3 | 2.1, 2.2 |
| 228-231 | Examples 7.1 to 7.3; Fig. 7.4 | 2 |
| 231-232 | 7.6 change in dimensions; Example 7.4 | 3 |
| 232-233 | 7.7, 7.8 thin spheres; Fig. 7.5; Examples 7.5, 7.6 | 4 |
| 233-237 | 7.9 thick cylinders; Fig. 7.6; Lamé, Birnie, Clavarino, Barlow | 5 |
| 237-239 | Examples 7.7 to 7.10 | 5 |
| 239-249 | Examples 7.11, 7.12 (complete hydraulic cylinder and press) | not used (design-drawing exercises built on Section 5) |
| 241-245 | 7.10, 7.11 compound cylinders; Figs. 7.8, 7.9 | 6 |
| 250-252 | Examples 7.13, 7.14 | 6 |
| 252-255 | 7.12 heads and covers; Tables 7.2, 7.3; Figs. 7.12, 7.13 | 7 |
| 256-257 | Examples 7.15 to 7.19 | 7 |
| 258-260 | Exercises, questions, objective questions | not used (chapter-end questions) |
| 261-262 | 8.1 introduction; 8.2 stresses in pipes | 8.1 |
| 263-264 | Table 8.1; Example 8.1; Fig. 8.1 | 8.1 |
| 265-266 | 8.3 design of pipes; Table 8.2; Example 8.2 | 8.2 |
| 266-267 | 8.4 pipe joints; Figs. 8.2 to 8.7 | 8.3 |
| 268-279 | 8.4(6,7) to 8.9 flanged, IBR steam, hydraulic oval and square joints; Examples 8.3 to 8.6 | 8.4 |
| 279-280 | Exercises, questions, objective questions | not used (chapter-end questions) |

### 2. Llovido Section A and MDSP References

| Source & page | Content | Pack section |
|---|---|---|
| Llovido Sec. A, pp. 1-2 (PDF pp. 3-4) | Thin-wall cutoff ($t/D_i \le 0.1$), hoop/longitudinal/sphere stress, joint efficiency, boiler F.S. = 5 | 1, 2 |
| Llovido Sec. A, pp. 2-4 (PDF pp. 4-6) | General Lamé equations ($p_i$ and $p_o$), bore max shear, longitudinal thick-wall stress, distortion-energy (von Mises) thickness equation | 5.1, 5.2 |
| MDSP Ref, Lec07, p. 36 | Pressure vessel material classes, Vallance thin-wall cutoff ($t/d_i \le 0.07$), general Lamé, distortion-energy, Birnie, Clavarino, Barlow summary | 1, 5.1, 5.2 |

### 3. Figure list (`.webp` in `Images/`)

| File | Source / basis | Pack section |
|---|---|---|
| `15.1-00-vessel-classification.webp` | Redrawn schematic from Khurmi Ch. 7, pp. 224-225 | 1 |
| `15.1-01-thin-shell-failure.webp` | Khurmi Ch. 7, p. 225, Fig. 7.1 | 2 |
| `15.1-02-hoop-stress.webp` | Khurmi Ch. 7, p. 226, Fig. 7.2 | 2.1 |
| `15.1-03-longitudinal-stress.webp` | Khurmi Ch. 7, p. 227, Fig. 7.3 | 2.2 |
| `15.1-03b-thin-cylinder-deformation.webp` | Redrawn schematic from Khurmi Ch. 7, pp. 230-231 | 3 |
| `15.1-04-thin-sphere.webp` | Khurmi Ch. 7, p. 232, Fig. 7.5 | 4 |
| `15.1-05-thick-cylinder-stresses.webp` | Khurmi Ch. 7, p. 234, Fig. 7.6 | 5 |
| `15.1-06-compound-cylinder.webp` | Khurmi Ch. 7, p. 241, Fig. 7.8 | 6 |
| `15.1-07-compound-stress-distribution.webp` | Khurmi Ch. 7, p. 242, Fig. 7.9 | 6 |
| `15.1-08-flat-and-dished-heads.webp` | Khurmi Ch. 7, p. 255, Fig. 7.13 | 7 |
| `15.1-09a-socket-joint.webp` | Khurmi Ch. 8, p. 266, Fig. 8.2 | 8.3 |
| `15.1-09-pipe-joints.webp` | Khurmi Ch. 8, p. 266, Figs. 8.3 and 8.4 | 8.3 |
| `15.1-10-spigot-socket.webp` | Khurmi Ch. 8, p. 267, Fig. 8.5 | 8.3 |
| `15.1-11-expansion-bends-joints.webp` | Khurmi Ch. 8, p. 267, Figs. 8.6 and 8.7 | 8.3 |
| `15.1-12-flanged-joint.webp` | Khurmi Ch. 8, p. 268, Fig. 8.8 | 8.4 |
| `15.1-13-ribbed-screwed-flange.webp` | Khurmi Ch. 8, p. 268, Fig. 8.10 | 8.4 |
| `15.1-14-hydraulic-oval-flange.webp` | Khurmi Ch. 8, p. 269, Fig. 8.11 | 8.4 |
| `15.1-15-square-flanged-joint.webp` | Khurmi Ch. 8, p. 277, Fig. 8.14 | 8.4 |

[^ex83]: Khurmi prints $20\,d_1 = 20 \times 25 = 100$ mm and $30\,d_1 = 30 \times 25 = 150$ mm, which actually uses $\sqrt{d_1} = 5$ (the standard leak-tightness rule $20\sqrt{d_1}$ to $30\sqrt{d_1}$ mm).

[^ex73]: Example 7.3 asks for a **spherical** tank, but the book's solution applies the cylinder formula $t = pd/(2\sigma_t\eta)$ and prints 24 mm. The sphere formula from Art. 7.7 gives $3 \times 800/(4 \times 50) = 12$ mm. A board key built from this example could hold either value; the physics supports 12 mm.

[^ex79]: In Example 7.9, the book's printed substitution shows 80 in place of the given permissible stress of 18 MPa. With 18 MPa, the result is $100(\sqrt{28/8} - 1) = 87.1$ mm, which matches the book's final answer, so only the printed intermediate number is wrong.

[^ex714]: The book also adds 57.9 and 122.9 and reports a "total" of 180.8 MPa at the mating surface. Those two stresses act in two separate tubes at the same radius, so their sum is not a stress anywhere in the assembly. Keep the two separate values.

[^llovido-typo]: Llovido *(Sec. A, p. 3)* prints $\sigma_{t(\max)} = p_i(r_o^2 - r_i^2)/(r_o^2 - r_i^2)$ for zero external pressure, a sign misprint in the numerator. The correct expression from Lamé's equation at $x = r_i$ has a plus sign: $p_i(r_o^2 + r_i^2)/(r_o^2 - r_i^2)$.
