---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Mechanics of Deformable Bodies
topic: "Combined loadings and thin-walled pressure vessels"
subtopic:
  - Thin-walled cylinders and spheres
  - Eccentric axial loading and the kern
  - Combined bending and torsion of shafts
  - Superposition of stresses at a point
concepts:
  - Superposition of axial, bending, torsional and pressure stresses at a point
  - Hoop and longitudinal stress in a thin cylinder, stress in a thin sphere
  - Joint (seam) efficiency and bursting pressure
  - Change in diameter, length and volume of a pressurized vessel
  - Hydrostatic loading of a tank, ring-by-ring wall thickness
  - Lame equations for thick cylinders, as the limit of the thin-wall formula
  - Eccentric axial load, core (kern) of a section, no-tension condition
  - Axial plus bending in offset links, hooks, clamps and brackets
  - Shaft under axial load, bending and torque, principal and maximum shear stress
  - Equivalent twisting moment and equivalent bending moment
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 5 Torsional and Bending Stresses in Machine Parts, Secs. 5.8 and 5.15, pp. 148-152 and 160-171, Exercises 11 and 13-18, pp. 176-178"
  - "Hibbeler, Mechanics of Materials, chapter on combined loadings (cited by chapter only)"
  - "Pytel and Singer, Strength of Materials, chapters on simple stress (thin-walled cylinders) and combined stresses (cited by chapter only)"
  - "Timoshenko, Strength of Materials, thick-walled cylinders (cited by topic)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - combined-loading
  - pressure-vessels
  - eccentric-load
  - kern
semester: 3rd Year - 1st Semester
needs:
  - "[[Axial Loading]]"
  - "[[Torsion]]"
  - "[[Bending]]"
  - "[[Transverse Shear]]"
---
# Combined Loadings and Thin-Walled Pressure Vessels

> [!abstract] Overview
> - **Section 1:** the superposition method. Find the internal resultants at a section, compute the stress each produces at the chosen point, add them with their signs, and then treat the resulting stress element.
> - **Section 2:** thin-walled cylinders and spheres. Hoop stress $\sigma_h = pr/t$, longitudinal stress $\sigma_L = pr/2t$, sphere $\sigma = pr/2t$, joint efficiency, the change in diameter, length and volume, and a tank loaded by water pressure.
> - **Section 3:** thick-walled cylinders, briefly: the Lame equations, the limit of the thin-wall formula, and the link to [[Pressure Vessels]].
> - **Sections 4 to 6:** axial load plus bending. The eccentric load, the kern (core) of a section, and offset links, hooks, clamps and brackets (Khurmi Examples 5.19 to 5.24).
> - **Sections 7 and 8:** the shaft under axial load, bending and torque. Principal and maximum shear stress at a point (Khurmi Examples 5.13 to 5.15 and Exercise 11), then the equivalent twisting and bending moments that feed [[Shaft Design]].
> - **Section 9:** a pressurized tube that also carries torque, the full combination.
> - **Worked examples:** Khurmi Examples 5.13, 5.14, 5.15, 5.19, 5.21, 5.22, 5.24 and Exercise 11 (all re-solved, the book rounding footnoted), plus board-style problems in SI and English units. Seventeen numbered examples in all.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 5, cited *(Khurmi p. n)* with the printed page number. Khurmi treats combined axial, bending and torsional stress and eccentric loading; it has no section on pressure vessels, so thin-walled vessels, the kern and the Lame equations come from Hibbeler (*Mechanics of Materials*, chapter on combined loadings), Pytel and Singer and Timoshenko, cited by chapter or topic only.

**How to read this pack.** Sections 1 and 2 are the theory and the first calculations. Sections 4 and 5 are the eccentric-load method, which the board asks as "maximum stress at the outer fibre" and "greatest eccentricity with no tension". Sections 7 and 8 are the shaft problems. Section 3 is a bridge to Machine Design. The recurring problem types are collected in the Board-Exam Solving Guide.

**Assumed background.** Normal stress, strain and Hooke's law ([[Stress, Strain and Mechanical Properties]]); the axial and thermal members of [[Axial Loading]]; the torsion formula $\tau = Tc/J$ of [[Torsion]]; the flexure formula $\sigma = My/I$ and shear and moment diagrams of [[Bending]]; transverse shear $\tau = VQ/It$ ([[Transverse Shear]]). The principal stresses and Mohr's circle that complete a combined-loading problem are derived in [[Stress and Strain Transformation]]; here the two-dimensional result is quoted and used. Eccentric loading of a long column, where the deflection adds to the eccentricity, is in [[Columns and Struts]]. The course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

**Notation.** $\sigma_h$ is the hoop (circumferential, tangential) stress and $\sigma_L$ the longitudinal (axial) stress in a vessel wall; Hibbeler writes $\sigma_1$ and $\sigma_2$ and Philippine reviewers often write $\sigma_t$ for the tangential stress. $p$ is **gauge** pressure, $r$ the inside radius, $D = 2r$, $t$ the wall thickness. $\sigma_o = P/A$ is the direct stress and $\sigma_b = M/Z$ the bending stress (Khurmi's symbols), $e$ the eccentricity, $\eta$ the joint efficiency. $T_e$ and $M_e$ are the equivalent twisting and bending moments.

**Unit basis.** In N and mm, stress is in N/mm$^2$ = MPa. The board also uses lb and in (psi, ksi, lb-in) and the kPa of Khurmi's masonry pier. Each example carries its units through the substitutions.

---

## 1. Superposition of stresses at a point

### 1.1 The method

A member that carries an axial force, a bending moment, a torque, a shear force and an internal pressure at once is analysed one effect at a time. The method rests on **superposition**: in a linear elastic member with small deformation, the stress caused by several loads is the sum of the stresses each load causes alone *(Hibbeler, combined loadings)*. The material must obey Hooke's law, and the deformation must not change the geometry the other loads act on. A long, slender column fails the second condition (the bending moment grows with the deflection) and is treated in [[Columns and Struts]].

The procedure is the same for every problem in this pack:

1. **Cut a section** through the member and find the internal resultants there from equilibrium: axial force $N$, shear force $V$, bending moment $M$, torque $T$ (and the pressure $p$ where there is a vessel).
2. **Choose the critical section and point**: where the resultants are largest and their stresses add, usually the two outer fibres or the top and bottom of a shaft surface.
3. **Compute the stress each resultant produces at that point**, with its sign: $N/A$, $My/I$, $Tc/J$, $VQ/It$, $pr/t$.
4. **Add the normal stresses to each other and the shear stresses to each other.** Normal stress and shear stress are never added; they are components on the same element.
5. **Draw the stress element** at the point with $\sigma_x$, $\sigma_y$ and $\tau_{xy}$, and from it find the principal stresses and the maximum shear stress ([[Stress and Strain Transformation]]), or compare with an allowable value.

![[3.6-14-superposition-at-a-point.png|700]]
*Stresses from $N$, $M$ and $T$ at one point, added on one element. Hibbeler, combined loadings.*

> [!tip] Quick fact
> - Add **normal stresses** to normal stresses, **shear** to shear, on the same face and at the same point.
> - A normal stress from $N$ is uniform; from $M$ it is linear and zero at the neutral axis; from $T$ (circular shaft) the shear is linear and zero on the axis.
> - Transverse shear $V$ is largest at the neutral axis, where the bending stress is zero, and zero at the outer fibre, where the bending stress is largest. Its effect on a slender member is usually small and often neglected *(Khurmi p. 171)*.

### 1.2 Signs and the two common stress states

Tension is positive. An eccentric link or bracket has one normal stress $\sigma = N/A \pm M/Z$ and no shear. A shaft has $\sigma$ along the axis and $\tau = Tc/J$. A thin vessel has $\sigma_h$ and $\sigma_L$, and a shear $\tau$ if it also carries a torque. For the last two the maximum normal and shear stresses come from rotating the element. For a point with one normal stress $\sigma$ and a shear stress $\tau$ (the shaft), the principal stresses are

$$\sigma_{1,2} = \frac{\sigma}{2} \pm \sqrt{\left(\frac{\sigma}{2}\right)^2 + \tau^2}, \qquad \tau_{\max} = \sqrt{\left(\frac{\sigma}{2}\right)^2 + \tau^2}$$

which Khurmi writes $\sigma_{t(\max)} = \frac{\sigma_t}{2} + \frac12\sqrt{\sigma_t^2 + 4\tau^2}$ and $\tau_{\max} = \frac12\sqrt{\sigma_t^2 + 4\tau^2}$ *(Khurmi p. 148)*. The derivation is in [[Stress and Strain Transformation]]. For a point with two normal stresses and a shear stress (the pressurized shaft of Section 9) the general form is used:

$$\sigma_{1,2} = \frac{\sigma_x+\sigma_y}{2} \pm \sqrt{\left(\frac{\sigma_x-\sigma_y}{2}\right)^2 + \tau_{xy}^2}$$

---

## 2. Thin-walled pressure vessels

### 2.1 What "thin-walled" means

> [!info] Thin-walled pressure vessel
> A **thin-walled vessel** has a wall thickness small against its radius, $r/t \ge 10$ (some texts use $t \le r/10$). The stress is then taken as **uniform through the thickness** and the radial stress, which runs from $-p$ at the inner face to 0 at the outer face, is neglected against the other two stresses.
>
> Formula: $\sigma_h = \dfrac{pr}{t}$ and $\sigma_L = \dfrac{pr}{2t}$ for a cylinder; $\sigma = \dfrac{pr}{2t}$ for a sphere.
>
> Here $p$ is the **gauge** pressure, the pressure above the surroundings. The vessel is gas or liquid filled with a pressure that is uniform and the same in every direction.
>
> *(Hibbeler, combined loadings; Khurmi p. 148, Note 1, uses the thin cylinder as the case $\tau = 0$)*

With $p$ in MPa and $r$, $t$ in mm the stress is in MPa; with $p$ in psi and $r$, $t$ in in. it is in psi.

### 2.2 The cylinder: hoop and longitudinal stress

Take a cylindrical shell of inside radius $r$, wall thickness $t$ and closed ends, loaded by internal pressure $p$.

**Hoop stress.** Cut the cylinder along a diametral plane and keep one half of a length $L$ (Fig. 3.6-01a). The pressure acts on the inside of the half-shell. The vertical component of the pressure force equals $p$ times the **projected area** $2rL$, because the horizontal components cancel in pairs. The wall resists with two cut faces, each of area $tL$ carrying $\sigma_h$:

$$2\,\sigma_h\,(tL) = p\,(2rL) \quad\Rightarrow\quad \sigma_h = \frac{pr}{t}$$

**Longitudinal stress.** Cut the cylinder normal to its axis (Fig. 3.6-01b). The pressure acts on the end cap over the area $\pi r^2$, and the wall resists over the ring area $2\pi r t$ (for a thin wall, $\pi[(r+t)^2 - r^2] \approx 2\pi r t$):

$$\sigma_L\,(2\pi r t) = p\,(\pi r^2) \quad\Rightarrow\quad \sigma_L = \frac{pr}{2t}$$

![[3.6-01-cylinder-free-bodies.png|700]]
*Free bodies of a thin cylinder. (a) Diametral cut: $\sigma_h = pr/t$. (b) Cut normal to the axis: $\sigma_L = pr/2t$. Derived from equilibrium; Hibbeler, combined loadings.*

The **hoop stress is twice the longitudinal stress**. The two are principal stresses (no shear acts on the faces of the element of Fig. 3.6-02b), so a closed cylinder fails first by splitting along a **longitudinal** line. In a vessel with open ends, or one in which the pressure force on the ends is carried by something else (a piston rod, a tie), $\sigma_L = 0$ and only $\sigma_h$ remains.

> [!tip] Quick fact
> - Closed cylinder: $\sigma_h = pr/t$, $\sigma_L = pr/2t = \sigma_h/2$.
> - The wall thickness for a given allowable stress is set by the **hoop** stress: $t = pr/\sigma_{\text{all}} = pD/2\sigma_{\text{all}}$.

### 2.3 The sphere

Cut the sphere through its centre (Fig. 3.6-02a). The pressure force on the hemisphere is $p\pi r^2$ and the wall resists over $2\pi r t$:

$$\sigma\,(2\pi r t) = p\,(\pi r^2) \quad\Rightarrow\quad \sigma = \frac{pr}{2t}$$

The stress is the same in every direction in the wall, equal to the longitudinal stress of a cylinder of the same $r$ and $t$. A sphere therefore needs **half the wall thickness** of a cylinder of the same radius, which is why gas bulbs and large storage spheres are spherical.

![[3.6-02-sphere-and-wall-element.png|700]]
*(a) Hemisphere free body, $\sigma = pr/2t$. (b) Surface element of a cylinder wall with $\sigma_h$ and $\sigma_L$ and no shear on its faces. Hibbeler, combined loadings.*

### 2.4 Maximum shear stress in a vessel wall

At the **outer** surface the radial stress is zero, so the three principal stresses of a cylinder are $\sigma_1 = \sigma_h$, $\sigma_2 = \sigma_L = \sigma_h/2$ and $\sigma_3 = 0$. Two shear stresses can be quoted:

- **In-plane** maximum shear (rotation about the radial axis): $\tau_{\text{in-plane}} = (\sigma_h - \sigma_L)/2 = pr/4t$.
- **Absolute** maximum shear: $\tau_{\text{abs}} = (\sigma_1 - \sigma_3)/2 = \sigma_h/2 = pr/2t$, on planes at 45 degrees about the longitudinal axis.

A maximum-shear (Tresca) criterion uses the absolute value, twice the in-plane value. For a sphere the in-plane shear is zero and the absolute maximum is $\sigma/2 = pr/4t$. [[Stress and Strain Transformation]] develops the three-dimensional Mohr's circle.

### 2.5 Joint efficiency

A riveted or welded vessel is weaker at its seams than the solid plate. The **joint (seam) efficiency** $\eta$ is the ratio of the strength of the joint to the strength of the solid plate. The stress in the plate away from the seams is still $pr/t$; at the seam the stress is $\sigma/\eta$ in effect, so the design relation is

$$t = \frac{pD}{2\,\sigma_{\text{all}}\,\eta_l} \qquad \text{(longitudinal seam, carries } \sigma_h\text{)}$$

$$t = \frac{pD}{4\,\sigma_{\text{all}}\,\eta_c} \qquad \text{(circumferential seam, carries } \sigma_L\text{)}$$

and the bursting or working pressure is the **smaller** of $p = 2t\sigma\eta_l/D$ and $p = 4t\sigma\eta_c/D$ (Fig. 3.6-03). The allowable stress $\sigma$ is the yield or ultimate strength divided by the factor of safety. For a boiler plate it is customary to use the ultimate strength with a factor of safety near 5; the board states the factor in the problem.

![[3.6-03-seam-efficiency.png|700]]
*Which seam carries which stress, and the pressure each seam allows. Hibbeler and Pytel and Singer, thin-walled vessels; efficiencies as defined for riveted joints in [[Riveted Joints]].*

> [!note] Which diameter
> For $r/t \ge 10$ the choice of inside or mean diameter changes the answer by less than 5 percent (Section 3 gives the figures); use the diameter the problem states. The pressure-vessel codes use $t = pR/(\sigma\eta - 0.6p)$ (outside context, not from a checked source) with a corrosion allowance; see [[Pressure Vessels]].

### 2.6 Change in dimensions

The stress state of the wall is biaxial, so Hooke's law for the two principal directions (radial stress neglected) gives the strains

$$\varepsilon_h = \frac{1}{E}\left(\sigma_h - \nu\sigma_L\right) = \frac{pr}{2tE}\left(2 - \nu\right), \qquad \varepsilon_L = \frac{1}{E}\left(\sigma_L - \nu\sigma_h\right) = \frac{pr}{2tE}\left(1 - 2\nu\right)$$

For a sphere, $\varepsilon = \dfrac{1}{E}(\sigma - \nu\sigma) = \dfrac{pr}{2tE}(1 - \nu)$ in every direction.

The hoop strain is the strain of the circumference, which is the strain of the radius. Therefore

$$\delta D = D\,\varepsilon_h, \qquad \delta L = L\,\varepsilon_L$$

and the volume strain is the sum of the three normal strains (small strains): for a cylinder $\dfrac{\delta V}{V} = 2\varepsilon_h + \varepsilon_L = \dfrac{pr}{2tE}\,(5 - 4\nu)$, and for a sphere $\dfrac{\delta V}{V} = 3\varepsilon = \dfrac{3pr}{2tE}\,(1 - \nu)$.

> [!warning] Trap
> The hoop strain is **not** $\sigma_h/E$. The longitudinal stress contributes through Poisson's ratio. With $\nu = 0.3$ the correct hoop strain is $(\sigma_h - 0.3\sigma_L)/E = 0.85\,\sigma_h/E$, so the shortcut overstates the expansion by about 18 percent.

### 2.7 Worked examples

> [!example] Worked Example 1. Cylinder and sphere of the same radius and thickness (board-style)
> A closed steel cylindrical tank has an inside diameter of 1.5 m and a wall 12 mm thick. It is 4 m long and carries an internal gauge pressure of 1.6 MPa. $E = 200$ GPa and $\nu = 0.3$. Find (a) the hoop and longitudinal stresses, (b) the in-plane and absolute maximum shear stresses at the outer surface, (c) the changes in diameter, length and volume, and (d) the stress in a sphere of the same radius and thickness at the same pressure.
>
> **(a) Stresses.**
> $\sigma_h = \dfrac{pr}{t} = \dfrac{(1.6\ \text{N/mm}^2)(750\ \text{mm})}{12\ \text{mm}} = 100\ \text{N/mm}^2$
> $\sigma_L = \dfrac{pr}{2t} = 50\ \text{N/mm}^2$
>
> **(b) Shear stresses.**
> $\tau_{\text{in-plane}} = \dfrac{100 - 50}{2} = 25\ \text{N/mm}^2$
> $\tau_{\text{abs}} = \dfrac{100 - 0}{2} = 50\ \text{N/mm}^2$
>
> **(c) Strains and dimension changes.**
> $\varepsilon_h = \dfrac{100 - 0.3(50)}{200\,000} = 425\times10^{-6}$
> $\varepsilon_L = \dfrac{50 - 0.3(100)}{200\,000} = 100\times10^{-6}$
> $\delta D = 1500\ \text{mm}\,(425\times10^{-6}) = 0.6375\ \text{mm}$
> $\delta L = 4000\ \text{mm}\,(100\times10^{-6}) = 0.400\ \text{mm}$
> $\dfrac{\delta V}{V} = 2(425\times10^{-6}) + 100\times10^{-6} = 950\times10^{-6}$, which agrees with $\dfrac{pr}{2tE}(5 - 4\nu) = (0.00025)(3.8)$.
>
> **(d) Sphere.**
> $\sigma = \dfrac{pr}{2t} = 50\ \text{N/mm}^2$, $\varepsilon = \dfrac{50 - 0.3(50)}{200\,000} = 175\times10^{-6}$, $\delta D = 0.2625$ mm.
>
> > [!success] Answer
> > $\sigma_h = 100$ MPa, $\sigma_L = 50$ MPa; $\tau_{\text{in-plane}} = 25$ MPa, $\tau_{\text{abs}} = 50$ MPa; $\delta D = 0.638$ mm, $\delta L = 0.400$ mm, $\delta V/V = 9.5\times10^{-4}$; sphere $\sigma = 50$ MPa, $\delta D = 0.263$ mm.

> [!example] Worked Example 2. Pressure allowed by the two seams (board-style)
> A boiler shell of 2.0 m inside diameter and 20 mm plate has a tensile strength of 420 MPa. The efficiency of the longitudinal seams is 80 percent and that of the circumferential seams is 65 percent. Find the safe working pressure for a factor of safety of 4.
>
> **Allowable stress.** $\sigma_{\text{all}} = 420/4 = 105$ N/mm$^2$.
>
> **Longitudinal seam (hoop stress).**
> $p = \dfrac{2t\sigma\eta_l}{D} = \dfrac{2(20\ \text{mm})(105\ \text{N/mm}^2)(0.80)}{2000\ \text{mm}} = 1.68\ \text{N/mm}^2$
>
> **Circumferential seam (longitudinal stress).**
> $p = \dfrac{4t\sigma\eta_c}{D} = \dfrac{4(20)(105)(0.65)}{2000} = 2.73\ \text{N/mm}^2$
>
> > [!success] Answer
> > $p = 1.68$ MPa, set by the longitudinal seam. The circumferential seam could carry 2.73 MPa; its lower efficiency does not govern because it carries only half the stress of the longitudinal seam.

> [!example] Worked Example 3. Wall thickness of an air receiver (board-style, English units)
> An air receiver of 48 in. inside diameter is to hold 150 psi. The steel has an ultimate strength of 60 ksi, the factor of safety is 4 and the welded seams have an efficiency of 85 percent. Find the plate thickness.
>
> **Allowable stress.** $\sigma_{\text{all}} = 60\,000/4 = 15\,000$ psi.
>
> **Hoop requirement.**
> $t = \dfrac{pD}{2\sigma_{\text{all}}\eta} = \dfrac{(150\ \text{psi})(48\ \text{in.})}{2(15\,000\ \text{psi})(0.85)} = 0.2824\ \text{in.}$
>
> **Longitudinal requirement.**
> $t = \dfrac{pD}{4\sigma_{\text{all}}\eta} = 0.1412\ \text{in.}$
>
> > [!success] Answer
> > $t = 0.282$ in. (hoop governs), so a $\tfrac{5}{16}$-in. (0.3125 in.) plate is the next standard size.

### 2.8 Pressure that varies with depth: a tank of liquid

A liquid of unit weight $\gamma$ exerts gauge pressure $p = \gamma h$ at depth $h$. A vertical cylindrical tank open at the top has **no** longitudinal stress from the liquid (the top is open and the base is supported), and the hoop stress at depth $h$ is $\sigma_h = \gamma h D/2t$. The required thickness grows linearly with depth, so a tank is built in rings, each ring sized for the pressure at **its lower edge** (Fig. 3.6-05):

$$t_{\min} = \frac{\gamma h D}{2\,\sigma_{\text{all}}\,\eta}$$

For water $\gamma = 9.81$ kN/m$^3$ (62.4 lb/ft$^3$, which is 0.433 psi per foot of depth). Problems that say "without reinforcing rods or angle bars" ask only for the bottom-ring thickness by this formula.

![[3.6-05-hydrostatic-tank-rings.png|700]]
*A 20-m diameter, 12-m tank in four rings, each sized for the pressure at its lower edge, and the linear pressure distribution. Computed from $t = \gamma h D/2\sigma_{\text{all}}$.*

> [!example] Worked Example 4. Rings of a water tank (board-style)
> A vertical cylindrical steel tank 20 m in diameter and 12 m high is filled with water. The allowable stress is 100 MPa and the joint efficiency is taken as 1. Find the plate thickness for four rings of equal height (3 m).
>
> *Basis:* $\gamma = 9.81$ kN/m$^3 = 9.81\times10^{-6}$ N/mm$^3$, so $p = \gamma h$ in MPa is $9.81\times10^{-3}\,h$ with $h$ in m.
>
> **Pressure and thickness at the bottom of each ring** ($D = 20\,000$ mm):
>
> | Ring | $h$ at lower edge, m | $p = \gamma h$, MPa | $t = pD/2\sigma$, mm |
> |---|---|---|---|
> | 1 (top) | 3 | 0.02943 | 2.94 |
> | 2 | 6 | 0.05886 | 5.89 |
> | 3 | 9 | 0.08829 | 8.83 |
> | 4 (bottom) | 12 | **0.11772** | **11.77** |
>
> **Check for the bottom ring.**
> $t = \dfrac{(0.11772\ \text{N/mm}^2)(20\,000\ \text{mm})}{2(100\ \text{N/mm}^2)} = 11.77\ \text{mm}$
>
> > [!success] Answer
> > 2.94, 5.89, 8.83 and 11.77 mm from the top down. A single-thickness tank needs 11.77 mm throughout.

---

## 3. Thick-walled cylinders (a bridge to Machine Design)

When $r/t$ falls below about 10 the stress is no longer uniform through the wall and the radial stress is no longer negligible. The **Lame equations** give the exact stresses in a thick cylinder of inner radius $r_i$ and outer radius $r_o$ under internal pressure $p_i$ (external pressure zero), at radius $r$ *(Timoshenko, Strength of Materials, thick-walled cylinders; cited by topic)*:

$$\sigma_h = \frac{p_i r_i^2}{r_o^2 - r_i^2}\left(1 + \frac{r_o^2}{r^2}\right), \qquad \sigma_r = \frac{p_i r_i^2}{r_o^2 - r_i^2}\left(1 - \frac{r_o^2}{r^2}\right)$$

The hoop stress is tensile and greatest at the **inner** surface, where it equals $p_i\dfrac{r_o^2 + r_i^2}{r_o^2 - r_i^2}$; the radial stress is compressive and equals $-p_i$ at the inner surface and zero at the outer. Their sum $\sigma_h + \sigma_r$ is constant through the wall for the internal-pressure case.

![[3.6-04-lame-stress-distribution.png|620]]
*Lame stresses for $r_i = 50$ mm, $r_o = 100$ mm and $p_i = 40$ MPa, with the two thin-wall estimates for comparison. Computed from the equations above.*

> [!example] Worked Example 5. Thin-wall error in a thick pipe
> A pipe has $r_i = 50$ mm and $r_o = 100$ mm and carries $p_i = 40$ MPa. Compare the Lame inner hoop stress with the thin-wall formula.
>
> **Lame, inner surface.**
> $\sigma_h = 40\,\dfrac{(100)^2 + (50)^2}{(100)^2 - (50)^2} = 40\,\dfrac{12\,500}{7500} = 66.67\ \text{MPa}$
> $\sigma_r = -40$ MPa; at the outer surface $\sigma_h = 40\,\dfrac{2(50)^2}{7500} = 26.67$ MPa.
>
> **Thin-wall, inside radius.** $\sigma_h = p r_i/t = 40(50)/50 = 40$ MPa, **40 percent low**. With the mean radius (75 mm) it gives 60 MPa, 10 percent low.
>
> > [!success] Answer
> > Inner hoop stress is 66.7 MPa against 40 MPa by the thin-wall formula. The thin-wall formula is unsafe here; use Lame.

The error of the thin-wall formula against Lame falls as the wall thins, as the table (computed at the inner surface) shows:

| $r_o/r_i$ | $r_i/t$ | Lame inner $\sigma_h/p$ | $pr_i/t$ error | mean-radius error |
|---|---|---|---|---|
| 1.05 | 20 | 20.51 | 2.5 % low | 0.1 % |
| 1.10 | 10 | 10.52 | 5.0 % low | 0.2 % |
| 1.20 | 5 | 5.55 | 9.8 % low | 0.8 % |
| 1.50 | 2 | 2.60 | 23 % low | 3.8 % |
| 2.00 | 1 | 1.67 | 40 % low | 10 % |

> [!tip] Quick fact
> - The $r/t = 10$ rule is the point where $pr_i/t$ is about 5 percent below the exact inner hoop stress; the **mean-radius** form is within about 0.2 percent there.
> - In a thick cylinder the largest stress is the inner hoop stress, and the stress through the wall is not uniform.
> - Compound cylinders and shrink fits are in [[Pressure Vessels]]; interference fits are in [[Tolerances and Manufacturing Allowances]].

---

## 4. Axial load plus bending: the eccentric load

### 4.1 The stress formula

A load whose line of action is parallel to the axis of a member but does not pass through the centroid is an **eccentric load**, and the distance between the line of action and the centroidal axis is the **eccentricity** $e$. C-clamps, punch-press frames, brackets, offset links and short columns carrying a bracket load are eccentric *(Khurmi p. 160)*.

Add two equal and opposite forces $P$ on the centroidal axis (Fig. 3.6-06). The original load and one of the added forces form a couple $M = Pe$; the other is a **centred load** $P$. The eccentric load is therefore equal to a centred load plus a bending moment, and the stresses superpose:

$$\sigma_o = \frac{P}{A}, \qquad \sigma_b = \frac{M}{Z} = \frac{Pe\,c}{I}, \qquad \sigma = \sigma_o \pm \sigma_b$$

For a compressive load $P$ the stress at the edge nearer the load is $\sigma_o + \sigma_b$ (compressive) and at the far edge $\sigma_o - \sigma_b$, which is compressive when $\sigma_o > \sigma_b$ and **tensile** when $\sigma_b > \sigma_o$ *(Khurmi p. 161)*. For a tensile load the signs reverse. $c$ is the distance from the centroidal axis to the edge, $I$ the second moment of area about the bending axis, and $Z = I/c$ the section modulus; an unsymmetrical section has a different $Z$ on each side.

![[3.6-06-eccentric-load-superposition.png|760]]
*Eccentric load as a centred load plus a couple, and the stress diagrams added. Khurmi Fig. 5.19, p. 160; the diagrams are redrawn.*

> [!tip] Quick fact
> - $\sigma = \dfrac{P}{A} \pm \dfrac{Pe\,c}{I}$; for a rectangle of depth $h$ in the plane of bending, $\sigma = \dfrac{P}{A}\left(1 \pm \dfrac{6e}{h}\right)$.
> - Both stresses compressive across the section when $\sigma_o \ge \sigma_b$, that is $e \le Z/A$.
> - Eccentricity about **two** axes: $\sigma = \dfrac{P}{A} \pm \dfrac{P e_x\,x}{I_{yy}} \pm \dfrac{P e_y\,y}{I_{xx}}$, a sum of three terms *(Khurmi p. 161)*.

If the member is long and slender the deflection under the load increases the eccentricity, and the secant formula of [[Columns and Struts]] applies. The formulas of this section are for short members.

### 4.2 Worked examples

> [!example] Worked Example 6. Eccentric pull on a tie bar (board-style)
> A rectangular tie bar 120 mm wide and 30 mm thick carries a pull of 250 kN applied 8 mm from the centre of the thickness, in the plane of the thickness. Find the maximum and minimum stress in the section.
>
> *Basis:* bending about the axis parallel to the 120 mm side, so the depth in the plane of bending is 30 mm.
>
> **Direct stress.** $A = 120(30) = 3600\ \text{mm}^2$; $\sigma_o = \dfrac{250\,000\ \text{N}}{3600\ \text{mm}^2} = 69.44\ \text{N/mm}^2$
>
> **Bending stress.**
> $M = Pe = 250\,000\ \text{N}(8\ \text{mm}) = 2.0\times10^6\ \text{N}\cdot\text{mm}$
> $Z = \dfrac{bh^2}{6} = \dfrac{120(30)^2}{6} = 18\,000\ \text{mm}^3$
> $\sigma_b = \dfrac{2.0\times10^6}{18\,000} = 111.1\ \text{N/mm}^2$
>
> **Extreme fibres.**
> $\sigma_{\max} = 69.44 + 111.1 = 180.6\ \text{N/mm}^2$ (tension)
> $\sigma_{\min} = 69.44 - 111.1 = -41.7\ \text{N/mm}^2$ (compression)
>
> > [!success] Answer
> > $\sigma_{\max} = 180.6$ MPa tension at the edge away from the load line, and 41.7 MPa **compression** at the near edge. The pull is eccentric by $e = 8$ mm, more than $h/6 = 5$ mm, so the stress reverses; the bending stress is 1.6 times the direct stress.

> [!example] Worked Example 7. Rectangular strut (Khurmi Example 5.19)
> A rectangular strut is 150 mm wide and 120 mm thick. It carries a load of 180 kN at an eccentricity of 10 mm in a plane bisecting the thickness. Find the maximum and minimum intensities of stress in the section. *(Khurmi p. 162)*
>
> *Basis:* eccentricity measured along the 150 mm width; bending about the axis through the centroid parallel to the 120 mm side.
>
> **Direct stress.** $A = 150(120) = 18\,000\ \text{mm}^2$; $\sigma_o = \dfrac{180\,000}{18\,000} = 10\ \text{N/mm}^2$
>
> **Bending stress.**
> $Z = \dfrac{120(150)^2}{6} = 450\times10^3\ \text{mm}^3$
> $M = 180\,000(10) = 1.8\times10^6\ \text{N}\cdot\text{mm}$
> $\sigma_b = \dfrac{1.8\times10^6}{450\times10^3} = 4\ \text{N/mm}^2$
>
> **Extreme edges.** $\sigma_o > \sigma_b$, so the whole section is in compression.
>
> > [!success] Answer
> > $\sigma_{\max} = 10 + 4 = 14$ MPa and $\sigma_{\min} = 10 - 4 = 6$ MPa, both compressive. Check: $e = 10$ mm $< b/6 = 25$ mm, so the load lies inside the middle third.

---

## 5. The kern and the no-tension condition

### 5.1 The core of a section

Masonry, cast iron and concrete are weak in tension, and a bolted base plate or a footing must not lift off. For these the requirement is that **no tensile stress** appear in the section. The condition is $\sigma_b \le \sigma_o$:

$$\frac{Pe}{Z} \le \frac{P}{A} \quad\Rightarrow\quad e \le \frac{Z}{A}$$

> [!info] Kern (core) of a section
> The **kern**, or core, of a cross-section is the region within which a compressive load can be applied without producing tension anywhere in the section.
>
> Formula: $e_{\max} = Z/A = I/(Ac)$ for each direction of eccentricity.
>
> Rectangle $b\times h$: $e_{\max} = h/6$ along the depth $h$ (the middle third). Solid circle of diameter $d$: $e_{\max} = d/8$ (the middle fourth). Hollow circle $D$ and $d$: $e_{\max} = \dfrac{D^2 + d^2}{8D}$.
>
> The kern of a rectangle is a rhombus with semi-diagonals $b/6$ and $h/6$; that of a circle is a circle of radius $d/8$ (Fig. 3.6-07).
>
> *(Hibbeler and Pytel and Singer, combined stresses; Khurmi p. 161, Note 2, states the same condition as $\sigma_o \ge \sigma_b$)*

![[3.6-07-kern-of-section.png|760]]
*The kern of a rectangle, a solid circle and a hollow circle. Derived from $e_{\max} = Z/A$.*

The results follow from $Z/A$: rectangle $\dfrac{bh^2/6}{bh} = \dfrac{h}{6}$; circle $\dfrac{\pi d^3/32}{\pi d^2/4} = \dfrac{d}{8}$; hollow circle $\dfrac{D^2 + d^2}{8D}$, the factor $D^2 - d^2$ cancelling.

When the load is eccentric about **both** axes of a rectangle, the stress at the corners is

$$\sigma = \frac{P}{A}\left(1 \pm \frac{6e_x}{b} \pm \frac{6e_y}{h}\right)$$

and no tension requires $\dfrac{6e_x}{b} + \dfrac{6e_y}{h} \le 1$, which is the rhombus of the kern.

### 5.2 Where the neutral axis lies

With an eccentricity $e$ in one direction the stress is zero where $\dfrac{P}{A} - \dfrac{Pe\,y}{I} = 0$, that is at a distance

$$y_0 = \frac{I}{Ae} = \frac{r_g^2}{e}$$

from the centroid on the side **away** from the load ($r_g$ is the radius of gyration). The neutral axis lies outside the section exactly when $e$ is inside the kern, and it moves toward the centroid as $e$ grows. For a rectangle $y_0 = h^2/12e$.

### 5.3 Worked examples

> [!example] Worked Example 8. Post under an off-centre load (board-style)
> A short post of 300 mm $\times$ 400 mm section carries a compressive load of 600 kN in the plane of the 400 mm side. Find the stresses at the edges for $e = 50$ mm and $e = 100$ mm, the largest eccentricity that avoids tension, and the position of the zero-stress line for $e = 100$ mm.
>
> **Section properties** (bending in the 400 mm direction):
> $A = 0.30(0.40) = 0.12\ \text{m}^2$; $Z = \dfrac{0.30(0.40)^2}{6} = 0.008\ \text{m}^3$; $\sigma_o = \dfrac{600\ \text{kN}}{0.12\ \text{m}^2} = 5000\ \text{kPa} = 5.0\ \text{MPa}$.
>
> **$e = 50$ mm.** $\sigma_b = \dfrac{600(0.05)}{0.008} = 3750\ \text{kPa}$; edges $5.0 \pm 3.75$, so **8.75 MPa and 1.25 MPa**, both compressive.
>
> **$e = 100$ mm.** $\sigma_b = \dfrac{600(0.10)}{0.008} = 7500\ \text{kPa}$; edges $5.0 \pm 7.5$, so **12.5 MPa compression and 2.5 MPa tension**.
>
> **Kern limit.** $e_{\max} = h/6 = 400/6 = 66.7$ mm. At that eccentricity $\sigma_b = \sigma_o = 5.0$ MPa, the stresses are 10.0 MPa and 0.
>
> **Zero line for $e = 100$ mm.** $y_0 = \dfrac{h^2}{12e} = \dfrac{(400)^2}{12(100)} = 133.3$ mm from the centroid, so a strip $200 - 133.3 = 66.7$ mm wide at the far edge is in tension.
>
> > [!success] Answer
> > 8.75 and 1.25 MPa at $e = 50$ mm; 12.5 MPa compression and 2.5 MPa tension at $e = 100$ mm; no tension up to $e = 66.7$ mm. Khurmi Example 5.20 (hollow column $D = 250$ mm, $d = 200$ mm, $P = 20$ kN at $e = 500$ mm) has $\sigma_o = 1.13$ MPa, $\sigma_b = 11.04$ MPa and 9.91 MPa tension on the far side; its kern radius is 51.25 mm *(Khurmi pp. 162-163)*.

> [!example] Worked Example 9. Masonry pier, eccentricity about two axes (Khurmi Example 5.21)
> A masonry pier of width 4 m and thickness 3 m supports a load of 30 kN, applied 0.5 m from the centroid across the 3 m thickness and 1 m across the 4 m width, as in Fig. 5.23. Find the stresses at each corner. *(Khurmi pp. 163-164)*
>
> *Basis:* the plan is a 4 m $\times$ 3 m rectangle; the load point is at $e = 0.5$ m in the 3 m direction and $1$ m in the 4 m direction. The book labels the two eccentricities $e_x = 0.5$ m and $e_y = 1$ m.[^ex521-axes]
>
> **Properties.** $A = 12\ \text{m}^2$; $I_{XX} = \dfrac{4(3)^3}{12} = 9\ \text{m}^4$; $I_{YY} = \dfrac{3(4)^3}{12} = 16\ \text{m}^4$; the corners are $1.5$ m and $2$ m from the two axes.
>
> **Terms.**
> $\dfrac{P}{A} = \dfrac{30}{12} = 2.5\ \text{kN/m}^2$
> $\dfrac{P e_x x}{I_{XX}} = \dfrac{30(0.5)(1.5)}{9} = 2.5\ \text{kN/m}^2$
> $\dfrac{P e_y y}{I_{YY}} = \dfrac{30(1)(2)}{16} = 3.75\ \text{kN/m}^2$
>
> **Corners** (all compression positive; signs of the two bending terms follow the corner):
> $\sigma_A = 2.5 + 2.5 + 3.75 = 8.75$, $\sigma_B = 2.5 + 2.5 - 3.75 = 1.25$, $\sigma_C = 2.5 - 2.5 + 3.75 = 3.75$, $\sigma_D = 2.5 - 2.5 - 3.75 = -3.75$ kN/m$^2$.
>
> ![[3.6-08-pier-corner-stresses.png|560]]
> *Corner stresses and zero-stress line of the pier. Khurmi Example 5.21, Fig. 5.23, p. 163; recomputed.*
>
> > [!success] Answer
> > 8.75, 1.25 and 3.75 kPa compression and 3.75 kPa **tension** at the fourth corner. Kern test: $6e/d + 6e/b = 6(0.5)/3 + 6(1)/4 = 1 + 1.5 = 2.5 > 1$, so the load is outside the kern and tension appears, as found.

---

## 6. Offset links, hooks, clamps and brackets

### 6.1 Finding the critical section

In a link, bracket or frame the axial force and the bending moment at a section come from statics (Section 1). Two cases occur:

- **Offset section.** The load line passes outside the section centroid by an offset $e$, as in a bent link or the inner face of a C-clamp. The section carries $N = P$ and $M = Pe$ together.
- **Oblique load.** The load $P$ at an angle $\theta$ to the member axis gives an axial component $P\cos\theta$, a transverse component $P\sin\theta$ and a bending moment about the section that is the sum of the moments of both components. Each is added separately; the transverse component also causes shear, usually small.

The section modulus for an unsymmetrical section (a T, a channel) differs on the two sides; the **tension** side and the **compression** side are checked each against its own allowable stress, and the neutral axis is at the centroid, not at mid-depth.

> [!tip] Quick fact
> - For a link with a rectangular section of depth $b_1$ whose load line lies along one face, $e = b_1/2$ and $\sigma = \dfrac{P}{A}(1 + 3) = \dfrac{4P}{A}$: **four times** the stress of the same section loaded centrally.
> - Bending moment about the centroid = load $\times$ perpendicular distance from the **centroid** (not from the face).

### 6.2 Worked examples

> [!example] Worked Example 10. Offset link (Khurmi Example 5.22)
> A mild steel link transmits a pull of 80 kN. Find $b$ and $t$ if $b = 3t$ and the permissible tensile stress is 70 MPa. If the link is replaced by an unsymmetrical one of the same thickness $t$ whose load line lies along one edge, find the depth $b_1$. *(Khurmi pp. 164-165)*
>
> **Symmetrical link.**
> $80\,000 = 70(3t^2) \Rightarrow t^2 = 380.95$, $t = 19.52$ mm, taken as **20 mm**; $b = 60$ mm.[^ex522-round]
>
> **Unsymmetrical link.** Depth $b_1$, thickness $t = 20$ mm, load on the edge, so $e = b_1/2$:
> $\sigma_o = \dfrac{P}{b_1 t}$, $\sigma_b = \dfrac{6Pe}{t\,b_1^2} = \dfrac{3P}{t\,b_1}$
> $\sigma = \dfrac{4P}{t\,b_1} = \dfrac{4(80\,000)}{20\,b_1} = 70 \Rightarrow b_1 = \dfrac{16\,000}{70} = 228.6\ \text{mm}$
>
> > [!success] Answer
> > $b = 60$ mm, $t = 20$ mm; unsymmetrical link $b_1 = 228.6$ mm, say 230 mm.

> [!example] Worked Example 11. T-section bracket (Khurmi Example 5.24)
> A horizontal pull $P = 5$ kN from a belt acts on a cast-iron wall bracket. At a point 75 mm from the wall the bracket has a T-section, a flange 60 mm $\times$ 12 mm over a web 9 mm thick, overall depth 90 mm. The line of the pull is 50 mm above the top of the flange. Find the maximum stresses in the flange and the web. *(Khurmi pp. 166-168)*
>
> **Area.** $A = 60(12) + 78(9) = 720 + 702 = 1422\ \text{mm}^2$; $\sigma_o = \dfrac{5000}{1422} = 3.52\ \text{N/mm}^2$ tension.
>
> **Centroid from the top of the flange.**
> $\bar y = \dfrac{720(6) + 702(51)}{1422} = 28.2\ \text{mm}$; the web side is $90 - 28.2 = 61.8$ mm from the axis.
>
> **Second moment of area.**
> $I = \dfrac{60(12)^3}{12} + 720(22.2)^2 + \dfrac{9(78)^3}{12} + 702(22.8)^2 = 1.084\times10^{6}\ \text{mm}^4$
>
> **Bending.**
> $e = 50 + 28.2 = 78.2$ mm; $M = 5000(78.2) = 391\times10^3\ \text{N}\cdot\text{mm}$
> $\sigma_{b,\text{flange}} = \dfrac{M y_t}{I} = \dfrac{391\times10^3(28.2)}{1.084\times10^6} = 10.18\ \text{N/mm}^2$ (tension)
> $\sigma_{b,\text{web}} = \dfrac{391\times10^3(61.8)}{1.084\times10^6} = 22.28\ \text{N/mm}^2$ (compression)
>
> ![[3.6-09-t-bracket-stress.png|700]]
> *Section and resultant stress diagram of the T-bracket. Khurmi Example 5.24, Fig. 5.27, p. 167; recomputed.*
>
> > [!success] Answer
> > Flange (top): $3.52 + 10.18 = 13.7$ MPa tension. Web (bottom): $22.28 - 3.52 = 18.8$ MPa compression.[^ex524-label] Cast iron is much stronger in compression than in tension, so the 13.7 MPa tension in the flange is the figure to compare with the allowable stress, although the web carries the larger numerical stress.

---

## 7. Shafts under axial load, bending and torque

### 7.1 The stress state at the surface

A shaft or crank that carries an axial force $P$, a bending moment $M$ and a torque $T$ is a case of Section 1 with three resultants at the same section. At a point on the surface (Fig. 3.6-10):

- the axial force gives a uniform normal stress $\sigma_o = P/A$ (tension for a pull, compression for a thrust);
- bending gives a normal stress $\sigma_b = M/Z$, tensile on one side of the neutral axis and compressive on the other, so the **top** and **bottom** points have opposite signs;
- torsion gives a shear stress $\tau = Tc/J$, which is the same at both points.

For a solid shaft $\sigma_b = 32M/\pi d^3$ and $\tau = 16T/\pi d^3$; for a hollow shaft $\tau = T/(2Z)$ with $Z = \pi(d_o^4 - d_i^4)/32d_o$. The normal stresses add: $\sigma = \sigma_o + \sigma_b$ at the tension side and $\sigma_o - \sigma_b$ at the other. The element has one normal stress $\sigma$ and the shear $\tau$, and Section 1.2 gives the principal stresses and the maximum shear stress *(Khurmi p. 148)*:

$$\sigma_{t(\max)} = \frac{\sigma}{2} + \frac12\sqrt{\sigma^2 + 4\tau^2}, \qquad \tau_{\max} = \frac12\sqrt{\sigma^2 + 4\tau^2}$$

The same relation applies to compression with $\sigma_c$ in place of $\sigma_t$. The second principal stress has the **opposite sign** to the first, so a point in tension with shear also carries a compressive principal stress *(Khurmi p. 148, Note 2)*.

![[3.6-10-shaft-points-a-and-b.png|700]]
*Shaft under bending, torque and axial pull, with the two critical points on the surface at the wall. Khurmi Example 5.14, Fig. 5.17, p. 149; the numbers are recomputed.*

> [!tip] Quick fact
> - Test the **top and bottom** points; the shear is the same at both, the bending stress changes sign, and the larger $|\sigma|$ governs. An axial **pull** makes the tension point worse; an axial **thrust** makes the compression point worse.
> - Transverse shear from a force $V$ across the shaft is greatest at the neutral axis, where $\sigma_b = 0$. It adds to the torsional shear on one side and subtracts on the other, and is small for a slender shaft (Worked Example 13 checks it).

### 7.2 Worked examples

> [!example] Worked Example 12. Hollow shaft with thrust, bending and torque (Khurmi Example 5.13)
> A hollow shaft of 40 mm outer and 25 mm inner diameter is subjected to a twisting moment of 120 N$\cdot$m, an axial thrust of 10 kN and a bending moment of 80 N$\cdot$m at the same time. Calculate the maximum compressive and shear stresses. *(Khurmi pp. 148-149)*
>
> **Area and modulus.**
> $A = \dfrac{\pi}{4}\left(40^2 - 25^2\right) = 765.8\ \text{mm}^2$
> $Z = \dfrac{\pi\left(40^4 - 25^4\right)}{32(40)} = 5324\ \text{mm}^3$
>
> **Stresses.**
> $\sigma_o = \dfrac{10\,000}{765.8} = 13.06\ \text{N/mm}^2$ (compression)
> $\sigma_b = \dfrac{80\,000}{5324} = 15.03\ \text{N/mm}^2$ (compression at the critical point)
> $\sigma_c = 13.06 + 15.03 = 28.08\ \text{N/mm}^2$
> $\tau = \dfrac{T}{2Z} = \dfrac{120\,000}{10\,649} = 11.27\ \text{N/mm}^2$
>
> **Maximum stresses.**
> $\sigma_{c(\max)} = \dfrac{28.08}{2} + \dfrac12\sqrt{28.08^2 + 4(11.27)^2} = 14.04 + 18.00 = 32.05\ \text{N/mm}^2$
> $\tau_{\max} = \dfrac12\sqrt{28.08^2 + 4(11.27)^2} = 18.00\ \text{N/mm}^2$
>
> > [!success] Answer
> > Maximum compressive stress 32.05 MPa (Khurmi 32.035) and maximum shear stress 18.0 MPa.[^ex513-round]

> [!example] Worked Example 13. Shaft with bending, torque and axial pull (Khurmi Example 5.14)
> The shaft of Fig. 3.6-10 is subjected to a bending load $W = 3$ kN at $x = 250$ mm from the wall, a pure torque of 1000 N$\cdot$m and an axial pull of 15 kN. The diameter is 50 mm. Calculate the stresses at points A (top) and B (bottom). *(Khurmi pp. 149-151)*
>
> **Direct and bending stress.**
> $A = \dfrac{\pi}{4}(50)^2 = 1963.5\ \text{mm}^2$; $\sigma_o = \dfrac{15\,000}{1963.5} = 7.64\ \text{N/mm}^2$
> $M = 3000(250) = 750\times10^3\ \text{N}\cdot\text{mm}$; $Z = \dfrac{\pi(50)^3}{32} = 12.27\times10^3\ \text{mm}^3$; $\sigma_b = \dfrac{750\times10^3}{12.27\times10^3} = 61.12\ \text{N/mm}^2$
>
> **Shear stress.** $\tau = \dfrac{16T}{\pi d^3} = \dfrac{16(1\times10^6)}{\pi(50)^3} = 40.74\ \text{N/mm}^2$
>
> **Normal stress at each point.**
> A (tension side): $\sigma_A = 61.12 + 7.64 = 68.75\ \text{N/mm}^2$ (tension)
> B (compression side): $\sigma_B = 61.12 - 7.64 = 53.48\ \text{N/mm}^2$ (compression)
>
> **Point A.**
> $\sigma_{\max} = \dfrac{68.75}{2} + \dfrac12\sqrt{68.75^2 + 4(40.74)^2} = 34.38 + 53.31 = 87.69\ \text{N/mm}^2$ (tension)
> $\sigma_{\min} = 34.38 - 53.31 = -18.93\ \text{N/mm}^2$ (compression)
> $\tau_{\max} = 53.31\ \text{N/mm}^2$
>
> **Point B.** With $\sigma = -53.48$: $\sigma_{\min} = -26.74 - 48.73 = -75.47\ \text{N/mm}^2$ (compression), $\sigma_{\max} = -26.74 + 48.73 = +21.99\ \text{N/mm}^2$ (tension), $\tau_{\max} = 48.73\ \text{N/mm}^2$.[^ex514-label]
>
> **Transverse shear $V = 3$ kN.** At the neutral axis $\sigma_b = 0$, the shear is $\tfrac43 V/A = 2.04$ N/mm$^2$ and $\tau_{\max} = \sqrt{3.82^2 + (40.74 + 2.04)^2} = 42.95$ N/mm$^2$, less than at A or B.
>
> > [!success] Answer
> > A: 87.7 MPa tension, $-18.9$ MPa, $\tau_{\max} = 53.3$ MPa. B: $-75.5$ MPa compression, $+22.0$ MPa, $\tau_{\max} = 48.7$ MPa. Point A has the larger principal and shear stress, and the transverse shear does not change which point is critical.

> [!example] Worked Example 14. Overhang crank (Khurmi Example 5.15)
> A tangential load of 15 kN acts on the pin of the overhang crank of Fig. 3.6-11, with $d = 80$ mm, $y = 140$ mm and $x = 120$ mm. Find the maximum principal stress and the maximum shear stress at the centre of the crankshaft bearing. *(Khurmi pp. 151-152)*
>
> ![[3.6-11-overhang-crank.png|620]]
> *Crank pin load and the bending moment and torque it produces at the bearing. Khurmi Fig. 5.18, p. 151.*
>
> **Resultants at the bearing centre.**
> $M = Wx = 15\,000(120) = 1.8\times10^6\ \text{N}\cdot\text{mm}$
> $T = Wy = 15\,000(140) = 2.1\times10^6\ \text{N}\cdot\text{mm}$
>
> **Stresses.**
> $\sigma_b = \dfrac{32M}{\pi d^3} = \dfrac{32(1.8\times10^6)}{\pi(80)^3} = 35.81\ \text{N/mm}^2$
> $\tau = \dfrac{16T}{\pi d^3} = \dfrac{16(2.1\times10^6)}{\pi(80)^3} = 20.89\ \text{N/mm}^2$
>
> **Maximum stresses.**
> $\sigma_{t(\max)} = \dfrac{35.81}{2} + \dfrac12\sqrt{35.81^2 + 4(20.89)^2} = 17.90 + 27.51 = 45.42\ \text{N/mm}^2$
> $\tau_{\max} = 27.51\ \text{N/mm}^2$
>
> > [!success] Answer
> > Maximum principal stress 45.4 MPa; maximum shear stress 27.5 MPa.

> [!example] Worked Example 15. Shaft with axial load, bending and torque and a factor of safety (Khurmi Exercise 11)
> A rotating shaft of 16 mm diameter carries an axial load of 5000 N, a steady torque of 50 N$\cdot$m and a maximum bending moment of 75 N$\cdot$m. The yield strength is 400 MPa. Find the factor of safety by (1) the maximum normal stress theory and (2) the maximum shear stress theory. *(Khurmi p. 176, answer 1.752 for the first)*
>
> **Stresses** ($d = 16$ mm, $A = 201.1\ \text{mm}^2$):
> $\sigma_o = \dfrac{5000}{201.1} = 24.87\ \text{N/mm}^2$
> $\sigma_b = \dfrac{32(75\,000)}{\pi(16)^3} = 186.5\ \text{N/mm}^2$
> $\sigma = 24.87 + 186.5 = 211.4\ \text{N/mm}^2$ (tension side)
> $\tau = \dfrac{16(50\,000)}{\pi(16)^3} = 62.17\ \text{N/mm}^2$
>
> **Principal stress and maximum shear.**
> $\tau_{\max} = \dfrac12\sqrt{211.4^2 + 4(62.17)^2} = 122.6\ \text{N/mm}^2$
> $\sigma_1 = \dfrac{211.4}{2} + 122.6 = 228.3\ \text{N/mm}^2$
>
> **Factors of safety.**
> Maximum normal stress: $N = \dfrac{400}{228.3} = 1.752$
> Maximum shear stress: $N = \dfrac{\sigma_y/2}{\tau_{\max}} = \dfrac{200}{122.6} = 1.631$
>
> > [!success] Answer
> > $N = 1.75$ by the maximum normal stress theory and $N = 1.63$ by the maximum shear stress theory. The shear theory is the more conservative for a ductile shaft.

---

## 8. Equivalent twisting and bending moments

### 8.1 Replacing $M$ and $T$ by one moment

The design of a shaft under bending and torsion is simpler when the two moments are combined into one. Put $\sigma = 32M/\pi d^3$ and $\tau = 16T/\pi d^3$ in the expressions of Section 7:

$$\tau_{\max} = \frac12\sqrt{\sigma^2 + 4\tau^2} = \frac{16}{\pi d^3}\sqrt{M^2 + T^2}, \qquad \sigma_{1} = \frac{\sigma}{2} + \frac12\sqrt{\sigma^2 + 4\tau^2} = \frac{16}{\pi d^3}\left(M + \sqrt{M^2 + T^2}\right)$$

> [!info] Equivalent twisting moment and equivalent bending moment
> The **equivalent twisting moment** $T_e = \sqrt{M^2 + T^2}$ is the torque that alone would produce the same maximum shear stress as $M$ and $T$ together: $\tau_{\max} = 16T_e/\pi d^3$.
>
> The **equivalent bending moment** $M_e = \tfrac12\left(M + T_e\right) = \tfrac12\left(M + \sqrt{M^2 + T^2}\right)$ is the bending moment that alone would produce the same maximum normal stress: $\sigma_{1} = 32M_e/\pi d^3$.
>
> Formula: $d = \sqrt[3]{\dfrac{16T_e}{\pi\tau_{\text{all}}}}$ (shear) and $d = \sqrt[3]{\dfrac{32M_e}{\pi\sigma_{\text{all}}}}$ (normal stress). For a hollow shaft divide the inside of the root by $(1 - k^4)$ with $k = d_i/d_o$.
>
> *(Khurmi Secs. 5.10 and 5.11, pp. 152-153, for the theories; the equivalent moments are developed in [[Shaft Design]])*

Khurmi's two failure criteria give the choice of moment: the **maximum shear stress** (Guest, Tresca) theory is for ductile steel shafts and uses $T_e$; the **maximum normal stress** (Rankine) theory is for brittle materials and uses $M_e$ *(Khurmi pp. 152-153)*.

![[3.6-12-equivalent-moments.png|560]]
*$T_e/M$ and $M_e/M$ against $T/M$. For $T/M = 4/3$, $T_e = 5M/3$. Computed from the definitions.*

> [!tip] Quick fact
> - $T_e \ge M_e \ge M$ and $T_e \ge T$; in pure torsion $M_e = T/2$.
> - Neither is a sum: $T_e \ne M + T$. The 3-4-5 triple ($M = 3$, $T = 4$, $T_e = 5$) is common in board data.
> - **ASME code form** (shock and fatigue factors $K_b$ or $K_m$ and $K_t$): $T_e = \sqrt{(K_mM)^2 + (K_tT)^2}$. The code factors belong to [[Shaft Design]]; in this pack all loads are static and $K = 1$.

### 8.2 Worked examples

> [!example] Worked Example 16. Equivalent moments and diameter of a shaft (board-style)
> A solid shaft carries a bending moment of 1.8 kN$\cdot$m and a torque of 2.4 kN$\cdot$m. Find $T_e$ and $M_e$, and the required diameter if $\tau_{\text{all}} = 60$ MPa and $\sigma_{\text{all}} = 100$ MPa. For a 60 mm shaft find the maximum shear and principal stresses.
>
> **Equivalent moments.**
> $T_e = \sqrt{1.8^2 + 2.4^2} = 3.0\ \text{kN}\cdot\text{m}$
> $M_e = \tfrac12(1.8 + 3.0) = 2.4\ \text{kN}\cdot\text{m}$
>
> **Diameter.**
> By shear: $d = \sqrt[3]{\dfrac{16(3.0\times10^6)}{\pi(60)}} = \sqrt[3]{254\,648} = 63.4\ \text{mm}$
> By normal stress: $d = \sqrt[3]{\dfrac{32(2.4\times10^6)}{\pi(100)}} = \sqrt[3]{244\,456} = 62.5\ \text{mm}$
>
> **Stresses in a 60 mm shaft.**
> $\sigma = \dfrac{32(1.8\times10^6)}{\pi(60)^3} = 84.88\ \text{N/mm}^2$; $\tau = \dfrac{16(2.4\times10^6)}{\pi(60)^3} = 56.59\ \text{N/mm}^2$
> $\tau_{\max} = \dfrac{16T_e}{\pi d^3} = 70.74\ \text{N/mm}^2$; $\sigma_1 = \dfrac{32M_e}{\pi d^3} = 113.2\ \text{N/mm}^2$; $\sigma_2 = 42.44 - 70.74 = -28.3\ \text{N/mm}^2$
>
> > [!success] Answer
> > $T_e = 3.0$ kN$\cdot$m, $M_e = 2.4$ kN$\cdot$m; $d = 63.4$ mm by shear (governs) and 62.5 mm by normal stress, so use 64 mm or the next standard size. In the 60 mm shaft $\tau_{\max} = 70.7$ MPa and $\sigma_1 = 113.2$ MPa, which agree with Section 7.

---

## 9. Pressure vessel with torque: the full combination

A thin-walled tube carrying internal pressure and a torque has **two** normal stresses and a shear stress on the same element, the general case of Section 1. The torsional shear of a thin tube of mean radius $r$ and thickness $t$ is $\tau = T/(2\pi r^2 t)$ *(torsion of a thin-walled tube, [[Torsion]], Section 10)*, and the hoop and longitudinal stresses come from Section 2. With the radial stress zero at the outer surface the third principal stress is $\sigma_3 = 0$, and the maximum-shear criterion uses the largest of $|\sigma_1 - \sigma_2|/2$, $|\sigma_1|/2$, $|\sigma_2|/2$ (Fig. 3.6-13).

![[3.6-13-pressure-and-torque-element.png|700]]
*Closed thin tube under pressure and torque, and the stresses on a surface element. Computed from Sections 2 and 9; the principal stresses follow from the general formula of Section 1.2.*

> [!example] Worked Example 17. Pressurized tube with torque (board-style)
> A closed thin steel tube has a mean radius $r = 60$ mm and wall thickness $t = 3$ mm. It carries an internal pressure of 2.4 MPa and a torque of 2.0 kN$\cdot$m. The yield stress is 250 MPa. Find the principal stresses at the outer surface, the absolute maximum shear stress and the factor of safety by the maximum shear stress theory.
>
> **Stresses on the element.**
> $\sigma_h = \dfrac{pr}{t} = \dfrac{2.4(60)}{3} = 48.0\ \text{N/mm}^2$; $\sigma_L = \dfrac{pr}{2t} = 24.0\ \text{N/mm}^2$
> $\tau = \dfrac{T}{2\pi r^2 t} = \dfrac{2.0\times10^6}{2\pi(60)^2(3)} = 29.47\ \text{N/mm}^2$
>
> **Principal stresses (in the surface plane).**
> $\sigma_{\text{avg}} = \dfrac{48 + 24}{2} = 36.0$; $R = \sqrt{\left(\dfrac{48 - 24}{2}\right)^2 + 29.47^2} = \sqrt{12^2 + 29.47^2} = 31.82$
> $\sigma_1 = 36.0 + 31.82 = 67.82\ \text{N/mm}^2$, $\sigma_2 = 36.0 - 31.82 = 4.18\ \text{N/mm}^2$, $\sigma_3 = 0$.
>
> **Absolute maximum shear.** $\tau_{\text{abs}} = \dfrac{\sigma_1 - \sigma_3}{2} = \dfrac{67.82}{2} = 33.91\ \text{N/mm}^2$ (larger than the in-plane value $R = 31.82$).
>
> **Factor of safety.** $N = \dfrac{\sigma_y/2}{\tau_{\text{abs}}} = \dfrac{125}{33.91} = 3.69$
>
> > [!success] Answer
> > $\sigma_1 = 67.8$ MPa, $\sigma_2 = 4.2$ MPa; $\tau_{\text{abs}} = 33.9$ MPa; $N = 3.69$ by the maximum shear stress theory. If a thin tube has principal stresses of 80 and 20 MPa and a yield stress of 240 MPa, then with $\sigma_3 = 0$, $\tau_{\text{abs}} = 80/2 = 40$ MPa and $N = 120/40 = 3$.

---

## 10. Self-checks

> [!question]- 1. A closed cylindrical boiler drum and a spherical bulb have the same radius, wall thickness and pressure. Compare their largest stresses and say which fails first by splitting.
> > [!success]- Answer
> > The cylinder has $\sigma_h = pr/t$ and $\sigma_L = pr/2t$; the sphere has $\sigma = pr/2t$ in every direction. The cylinder's largest stress is **twice** the sphere's, so the cylinder needs twice the wall for the same stress. It splits along a **longitudinal** line because the hoop stress, which acts across that line, is the larger one.

> [!question]- 2. Why is the longitudinal seam of a boiler shell made stronger than the circumferential seam?
> > [!success]- Answer
> > It carries the hoop stress $pr/t$, twice the longitudinal stress $pr/2t$ that the circumferential seam carries. Equal efficiency would leave the longitudinal seam at twice the stress; its allowed pressure is $2t\sigma\eta_l/D$ against $4t\sigma\eta_c/D$ for the circumferential seam.

> [!question]- 3. In Worked Example 1 a student writes the hoop strain as $\sigma_h/E = 500\times10^{-6}$. What is missing?
> > [!success]- Answer
> > The Poisson term $-\nu\sigma_L/E = -75\times10^{-6}$; the shortcut overstates the strain by 18 percent ($\delta D = 0.75$ mm, not 0.64 mm).

> [!question]- 4. A short rectangular column of depth $h$ carries a compressive load at eccentricity $h/4$. Is there tension, and where is the zero-stress line?
> > [!success]- Answer
> > Yes: $e = h/4 > h/6$, outside the kern. $\sigma = \dfrac{P}{A}(1 \pm 6e/h) = \dfrac{P}{A}(1 \pm 1.5)$, so $2.5\,P/A$ compression at the near edge and $0.5\,P/A$ tension at the far edge. The zero line is $h^2/12e = h/3$ from the centroid, that is $h/6$ inside the far edge.

> [!question]- 5. A shaft carries a bending moment and a torque. A student adds $\sigma_b = 85$ MPa and $\tau = 57$ MPa to get 142 MPa. What is wrong, and what is the right maximum shear stress?
> > [!success]- Answer
> > Normal and shear stress are components on one element and cannot be added. $\tau_{\max} = \sqrt{(\sigma/2)^2 + \tau^2} = \sqrt{42.5^2 + 57^2} = 71.1$ MPa, equal to $16T_e/\pi d^3$ with $T_e = \sqrt{M^2 + T^2}$.

> [!question]- 6. For a ductile shaft the allowable shear stress and the allowable tensile stress give two diameters. Which is used, and which equivalent moment goes with each?
> > [!success]- Answer
> > The **larger** of the two diameters. The shear (Guest, Tresca) criterion uses $T_e = \sqrt{M^2 + T^2}$ with $d = \sqrt[3]{16T_e/\pi\tau}$; the normal-stress (Rankine) criterion uses $M_e = \tfrac12(M + T_e)$ with $d = \sqrt[3]{32M_e/\pi\sigma}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The combined-loading problems on the board fall into a few types. The bank mixes SI (MPa, kN, mm, N$\cdot$m) and English units (psi, ksi, lb, lb-in). Vessel, tank and equivalent-moment shaft problems sit mostly in Machine Design 1; eccentric-link and offset-section problems sit in the Mechanics of Deformable Bodies combined-loading group.

### Pattern 1. Thin-walled cylinder or sphere: thickness, pressure or stress

**Spot it.** "boiler shell", "tank", "receiver", "internal pressure", "efficiency of the longitudinal (circumferential) seams", "factor of safety".

**3-Minute Steps.**
1. Allowable stress $\sigma = \sigma_u/\text{FS}$ (or $\sigma_y/\text{FS}$).
2. Cylinder, longitudinal seam: $t = pD/2\sigma\eta_l$ or $p = 2t\sigma\eta_l/D$.
3. Cylinder, circumferential seam: $p = 4t\sigma\eta_c/D$. Take the **smaller** pressure.
4. Sphere: $t = pD/4\sigma\eta$.
5. Round up to a standard plate and check $r/t \ge 10$.

**Traps and conventions.** $D$ inside diameter unless stated; gauge pressure; if only one efficiency is given use it in the hoop formula.

**Sanity check.** A sphere needs half the wall of the cylinder; at 100 MPa and 1.5 m diameter the plate needs about 7.5 mm per MPa of pressure.

### Pattern 2. Change in diameter, length or volume

**Spot it.** "increase in diameter", "elongation of the cylinder", "volume change", "$E$ and $\nu$ given".

**3-Minute Steps.**
1. Compute $\sigma_h = pr/t$ and $\sigma_L = pr/2t$.
2. $\varepsilon_h = (\sigma_h - \nu\sigma_L)/E$, $\varepsilon_L = (\sigma_L - \nu\sigma_h)/E$.
3. $\delta D = D\varepsilon_h$, $\delta L = L\varepsilon_L$; $\delta V/V = 2\varepsilon_h + \varepsilon_L$.
4. Sphere: $\varepsilon = pr(1 - \nu)/2tE$, $\delta V/V = 3\varepsilon$.

**Traps and conventions.** Do not use $\sigma_h/E$ alone. Open-ended cylinder: $\sigma_L = 0$. Convert $E$ to the same units as $p$.

**Sanity check.** $\varepsilon_h \approx 0.85\,\sigma_h/E$ for $\nu = 0.3$.

### Pattern 3. Liquid tank wall

**Spot it.** "vertical tank", "water", "height", "thickness of the steel plate", "without reinforcing angle bars and rods".

**3-Minute Steps.**
1. $p = \gamma h$ at the bottom (9.81 kN/m$^3$, or 62.4 lb/ft$^3$ = 0.433 psi/ft).
2. $t = pD/2\sigma\eta$, with the same units for $p$ and $\sigma$.
3. For rings, repeat with $h$ at the lower edge of each.

**Traps and conventions.** Metric-technical problems give $\sigma$ in kg/cm$^2$ and water at 0.1 kg/cm$^2$ per metre of depth; the answer is the same as in SI. Using the mean height gives an unsafe thickness.

**Sanity check.** A 30 m, 45 m tank at 120 MPa gives about 55 mm; $t \propto hD$.

### Pattern 4. Eccentric load: maximum and minimum stress

**Spot it.** "pull applied $x$ mm off the centre", "offset", "eccentricity", "outer skin", "C-clamp", "bracket", "link".

**3-Minute Steps.**
1. $\sigma_o = P/A$.
2. $M = Pe$ about the **centroid** ($e$ from the centroid, not the face).
3. $Z = I/c$ on each side; $\sigma_b = M/Z$.
4. Tension and compression sides: $\sigma_o \pm \sigma_b$ with signs for a pull or push.
5. Oblique load: resolve it; add $P\cos\theta/A$ and the bending moments of both components.
6. For an unknown dimension, solve $\sigma_o + \sigma_b = \sigma_{\text{all}}$ by trial.

**Traps and conventions.** $Z = bh^2/6$ uses the depth **in the plane of bending**. An unsymmetrical section has two section moduli. A pull gives tension at the side away from the load line.

**Sanity check.** At $e = h/2$ a rectangle's edge stress is $4P/A$.

### Pattern 5. No tension and the kern

**Spot it.** "no tension", "middle third", "maximum eccentricity", "base of a column", "masonry".

**3-Minute Steps.**
1. $e_{\max} = Z/A$: rectangle $h/6$, solid circle $d/8$, hollow circle $(D^2 + d^2)/8D$.
2. Two axes: $6e_x/b + 6e_y/h \le 1$.
3. Zero-stress line at $y_0 = r_g^2/e$ (rectangle $h^2/12e$) from the centroid.

**Traps and conventions.** Middle **third** for a rectangle, middle **fourth** (of the diameter) for a circle; beyond the kern the tensile strip is $h/2 - y_0$ wide.

**Sanity check.** At $e_{\max}$ the far edge is at zero and the near edge at $2P/A$.

### Pattern 6. Shaft with $M$ and $T$: equivalent moment and diameter

**Spot it.** "bending moment and torque", "equivalent twisting moment", "allowable shear stress", "diameter of the shaft", "maximum shear stress".

**3-Minute Steps.**
1. $M$ from the load and span (a central load on a simply supported shaft: $PL/4$); $T$ from power or the given torque, in N$\cdot$mm or lb-in.
2. $T_e = \sqrt{M^2 + T^2}$; $M_e = (M + T_e)/2$.
3. $d = \sqrt[3]{16T_e/\pi\tau}$ or $\sqrt[3]{32M_e/\pi\sigma}$; take the larger.
4. Stress check: $\tau_{\max} = 16T_e/\pi d^3$.
5. Code problems with $K_m$ and $K_t$: $T_e = \sqrt{(K_mM)^2 + (K_tT)^2}$.

**Traps and conventions.** Do not add $M$ and $T$. The factor 16 goes with $T_e$ and 32 with $M_e$ or $M$. A given diameter turns the problem into a stress or factor-of-safety check. For a hollow shaft use $(1 - k^4)$.

**Sanity check.** $T_e$ lies between the larger of $M$, $T$ and their sum (900 and 500 N$\cdot$m give 1030 N$\cdot$m); a 50 mm shaft with $T_e = 1.41$ kN$\cdot$m has $\tau_{\max} = 57.5$ MPa.

### Pattern 7. Axial, bending and torque, or pressure and torque: principal stress, shear and factor of safety

**Spot it.** "axial load and torque", "maximum tensile stress", "principal stresses", "thin tube with internal pressure and a torque", "factor of safety by the maximum shear theory".

**3-Minute Steps.**
1. Normal stress $\sigma = P/A + M/Z$ (or $\sigma_h$ and $\sigma_L$); shear $\tau = 16T/\pi d^3$ (solid) or $T/2\pi r^2t$ (thin tube).
2. One normal stress: $\sigma_{1,2} = \sigma/2 \pm \sqrt{(\sigma/2)^2 + \tau^2}$. Two normal stresses: use the general formula.
3. $\tau_{\max}$ is the radical (or $\sigma_1/2$ if $\sigma_3 = 0$ and $\sigma_2 > 0$).
4. FS by Tresca: $(\sigma_y/2)/\tau_{\max}$; by maximum normal stress: $\sigma_y/\sigma_1$.

**Traps and conventions.** A pull makes the tension point govern. Take $\sigma_3 = 0$ at the outer surface of a vessel.

**Sanity check.** A 1-in. shaft with 500 lb and 600 lb-in gives $\sigma = 637$ psi, $\tau = 3056$ psi and $\sigma_1 \approx 3390$ psi, just above $\tau$.

---

## Appendix A. Formula sheet

| Item | Formula |
|---|---|
| Thin cylinder | $\sigma_h = pr/t$, $\sigma_L = pr/2t$; $t = pD/2\sigma\eta_l$ |
| Thin sphere | $\sigma = pr/2t$; $t = pD/4\sigma\eta$ |
| Seams | $p = 2t\sigma\eta_l/D$ (longitudinal), $p = 4t\sigma\eta_c/D$ (circumferential) |
| Wall shear | $\tau_{\text{in-plane}} = pr/4t$, $\tau_{\text{abs}} = pr/2t$ (cylinder); $\tau_{\text{abs}} = pr/4t$ (sphere) |
| Strains | $\varepsilon_h = \dfrac{pr}{2tE}(2 - \nu)$, $\varepsilon_L = \dfrac{pr}{2tE}(1 - 2\nu)$; sphere $\varepsilon = \dfrac{pr}{2tE}(1 - \nu)$ |
| Dimension changes | $\delta D = D\varepsilon_h$, $\delta L = L\varepsilon_L$; $\delta V/V = 2\varepsilon_h + \varepsilon_L$ (cyl.), $3\varepsilon$ (sphere) |
| Tank ring | $p = \gamma h$; $t = \gamma hD/2\sigma\eta$ |
| Lame (internal $p_i$) | $\sigma_h = \dfrac{p_ir_i^2}{r_o^2 - r_i^2}\left(1 + \dfrac{r_o^2}{r^2}\right)$, $\sigma_r = \dfrac{p_ir_i^2}{r_o^2 - r_i^2}\left(1 - \dfrac{r_o^2}{r^2}\right)$ |
| Eccentric load | $\sigma = \dfrac{P}{A} \pm \dfrac{Pec}{I}$; rectangle $\dfrac{P}{A}\left(1 \pm \dfrac{6e}{h}\right)$ |
| Two axes | $\sigma = \dfrac{P}{A}\left(1 \pm \dfrac{6e_x}{b} \pm \dfrac{6e_y}{h}\right)$ (rectangle) |
| Kern | $e = Z/A$: $h/6$, $d/8$, $(D^2 + d^2)/8D$; neutral axis $y_0 = r_g^2/e$ |
| Shaft surface | $\sigma = P/A + 32M/\pi d^3$, $\tau = 16T/\pi d^3$ |
| Principal and shear | $\sigma_{1,2} = \dfrac{\sigma}{2} \pm \sqrt{\left(\dfrac{\sigma}{2}\right)^2 + \tau^2}$, $\tau_{\max} = \sqrt{\left(\dfrac{\sigma}{2}\right)^2 + \tau^2}$ |
| General plane | $\sigma_{1,2} = \dfrac{\sigma_x + \sigma_y}{2} \pm \sqrt{\left(\dfrac{\sigma_x - \sigma_y}{2}\right)^2 + \tau_{xy}^2}$ |
| Equivalent moments | $T_e = \sqrt{M^2 + T^2}$; $M_e = \tfrac12(M + T_e)$ |
| Diameter | $d = \sqrt[3]{16T_e/\pi\tau}$; $d = \sqrt[3]{32M_e/\pi\sigma}$ |
| Thin tube torsion | $\tau = T/2\pi r^2t$ |
| Factor of safety | Tresca $N = \sigma_y/2\tau_{\max}$; max normal $N = \sigma_y/\sigma_1$ |

Symbols as in the Notation paragraph; $r_g$ is the radius of gyration and $\sigma_y$ the yield stress.

## Appendix B. Board traps

1. **Hoop is twice axial.** $\sigma_h = pr/t$, $\sigma_L = pr/2t$. The thickness comes from the hoop stress.
2. **Sphere is half the cylinder.** Same $r$, $t$, $p$: the sphere's stress equals the cylinder's longitudinal stress.
3. **Gauge pressure.** The wall carries the pressure above the outside, not the absolute pressure.
4. **Which seam.** The longitudinal seam carries $\sigma_h$ (formula with 2); the circumferential seam carries $\sigma_L$ (formula with 4). Take the lower pressure.
5. **Inside, outside or mean diameter.** Inside is the default; the error against Lame is under 5 percent only for $r/t \ge 10$.
6. **Hoop strain is not $\sigma_h/E$.** Subtract $\nu\sigma_L/E$.
7. **Eccentricity is from the centroid.** The moment arm for an offset link is the distance from the centroid, not from the loaded face.
8. **Section modulus on the right side.** $Z = bh^2/6$ with $h$ in the plane of bending; an unsymmetrical section has two.
9. **Middle third and middle fourth.** Rectangle $h/6$ each way, circle $d/8$; for two axes the condition is $6e_x/b + 6e_y/h \le 1$.
10. **Do not add normal and shear stress.** They are components; combine with $\sqrt{(\sigma/2)^2 + \tau^2}$.
11. **Equivalent moments.** $T_e = \sqrt{M^2 + T^2}$, never $M + T$; 16 goes with $T_e$, 32 with $M_e$.
12. **Convention flag.** Khurmi writes "maximum principal stress" for the larger magnitude even when it is compressive; Hibbeler's $\sigma_1$ is the algebraically larger value. The factor of safety by the maximum shear theory is the same either way.

## Appendix C. Source index

| Source | Pages | Used in |
|---|---|---|
| Khurmi and Gupta, *Machine Design*, Ch. 5 | p. 148 | Secs. 1.2 and 7.1 (principal and maximum shear stress, Note 1 on the thin cylinder) |
| | pp. 148-149 | Worked Example 12 (Example 5.13) |
| | pp. 149-151 | Worked Example 13 (Example 5.14, Fig. 5.17) |
| | pp. 151-152 | Worked Example 14 (Example 5.15, Fig. 5.18) |
| | pp. 152-153 | Sec. 8.1 (Rankine and Guest theories, Secs. 5.10 and 5.11) |
| | pp. 160-161 | Sec. 4.1 (eccentric loading, Figs. 5.19 and 5.20) |
| | pp. 162-164 | Worked Examples 7 and 9 and the Example 5.20 note (Examples 5.19, 5.21, 5.20) |
| | pp. 164-165 | Worked Example 10 (Example 5.22) |
| | pp. 166-168 | Worked Example 11 (Example 5.24, Fig. 5.27) |
| | p. 176 | Worked Example 15 (Exercise 11) |
| Hibbeler, *Mechanics of Materials*, chapter on combined loadings | chapter only | Secs. 1, 2, 5 |
| Pytel and Singer, *Strength of Materials*, chapters on simple stress (thin-walled cylinders) and combined stresses | chapter only | Secs. 2, 5 |
| Timoshenko, *Strength of Materials*, thick-walled cylinders | topic only | Sec. 3 |

Hibbeler, Pytel and Singer and Timoshenko are cited by chapter or topic; chapter assignments and page numbers were not checked against a copy. Khurmi page numbers are the printed numbers in the running heads. Khurmi's chapter has no section on thin-walled pressure vessels or on the kern. Khurmi Examples 5.16 to 5.18, 5.23, 5.25, 5.26 and Exercises 13 to 18 are not worked here.

[^ex521-axes]: Khurmi labels the eccentricities $e_x = 0.5$ m and $e_y = 1$ m but pairs $e_x$ with the 1.5 m distance and $I_{XX} = bd^3/12$ (the 3 m side) and $e_y$ with 2 m and $I_{YY}$ (the 4 m side). The pack states the pairing in words; the corner stresses 8.75, 1.25, 3.75 and $-3.75$ kN/m$^2$ are the book's and are reproduced exactly. *(Khurmi pp. 163-164)*
[^ex522-round]: Khurmi rounds $t = 19.5$ mm up to 20 mm and $b_1 = 228.6$ mm up to 230 mm; the exact $t$ is 19.52 mm. *(Khurmi pp. 164-165)*
[^ex524-label]: Khurmi calls the 18.77 MPa stress the "maximum compressive stress in the flange"; it occurs at the bottom of the **web** (the flange is in tension). The pack uses 18.77 MPa (rounded 18.8) at the web. *(Khurmi p. 168)*
[^ex513-round]: Khurmi rounds $A$ to 766 mm$^2$ and $Z$ to 5325 mm$^3$ and prints 28.07 MPa and 32.035 MPa; the exact values are 28.08 and 32.05 MPa. *(Khurmi pp. 148-149)*
[^ex514-label]: Khurmi calls $-75.46$ MPa the "maximum principal (or normal) stress" at B and $+22$ MPa the "minimum"; he ranks by magnitude. The pack gives $\sigma_{\max} = +22.0$ MPa and $\sigma_{\min} = -75.5$ MPa in the algebraic order. The 53.46 MPa at B is the book's rounding of 53.48 MPa. *(Khurmi pp. 150-151)*
