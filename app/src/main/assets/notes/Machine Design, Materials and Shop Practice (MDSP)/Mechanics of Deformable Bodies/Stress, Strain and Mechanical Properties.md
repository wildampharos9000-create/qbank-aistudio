---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Mechanics of Deformable Bodies
topic: "Simple stress & strain"
subtopic:
  - Stress states
  - Shear & bearing stress
  - Axial stress & strain
  - Elastic constants & material response
concepts:
  - Normal stress, shear stress, bearing stress and bearing pressure
  - Single shear, double shear, punching
  - Allowable stress and factor of safety
  - Normal strain and shear strain
  - Hooke's law and modulus of elasticity
  - Stress-strain diagram, proportional and elastic limits, yield, 0.2 percent offset, ultimate, rupture
  - Percent elongation and percent reduction in area
  - Modulus of resilience and modulus of toughness
  - Poisson's ratio, volumetric strain, bulk modulus, shear modulus, G = E/2(1+nu)
  - Generalized Hooke's law
  - Thermal strain
  - Suddenly applied and impact loads
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 4 Simple Stresses in Machine Parts, pp. 87-119"
  - "Hibbeler, Mechanics of Materials, chapters on stress, strain and mechanical properties (cited by chapter only)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - stress-strain
  - factor-of-safety
semester: 3rd Year - 1st Semester
needs:
  - "[[Equilibrium of Rigid Bodies]]"
  - "[[Internal Forces, Beams, and Cables]]"
---
# Stress, Strain and Mechanical Properties

> [!abstract] Overview
> - **Sections 1 and 2:** load types, normal stress $\sigma = P/A$, normal strain $\epsilon = \delta/L$, Hooke's law, the modulus of elasticity and the elongation of a uniform bar.
> - **Sections 3 and 4:** shear stress, single and double shear, punching, bearing stress versus bearing pressure, and pin and rivet checks with a full clevis example.
> - **Section 5:** stress on an inclined section of an axially loaded bar, and why the maximum shear stress is half the axial stress.
> - **Section 6:** working (allowable) stress and the factor of safety, with the yield-versus-ultimate rule.
> - **Sections 7 and 8:** the tensile test, the stress-strain diagram, the named limits, the 0.2 percent offset method, ductility measures, resilience and toughness.
> - **Sections 9 and 10:** Poisson's ratio, shear strain, shear modulus, volumetric strain, bulk modulus, the relations among $E$, $G$, $K$ and $\nu$, and the generalized Hooke's law.
> - **Sections 11 and 12:** thermal strain (the single formula; indeterminate bars are in [[Axial Loading]]) and impact and suddenly applied loads.
> - **Worked examples:** fifteen examples from Khurmi and Gupta (Examples 4.1 to 4.10, 4.13, 4.16 to 4.19 and Exercises 10, 14, 15), all re-solved, and fifteen board-style problems in SI and English units.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 4, cited *(Khurmi p. n)* with the printed page. Material that Khurmi does not carry (stress on an inclined plane, generalized Hooke's law, the offset method, toughness, bearing and tear-out checks) follows the standard treatment in Hibbeler, *Mechanics of Materials*, cited by chapter only *(Hibbeler, Ch. n)*. Board-style problems are built on the relations of the section they sit in.

**How to read this pack.** Sections 1 to 4 are static equilibrium of a cut section, the same method as [[Statics of Rigid Bodies Overview|Statics of Rigid Bodies]], followed by one division by an area. Sections 7 to 10 are definitions and relations among material constants. Sections 11 and 12 add two special loadings. The calculation patterns are collected in the Board-Exam Solving Guide near the end. The follow-on packs are [[Axial Loading]] (deformation of members, indeterminate and thermal bars), [[Torsion]], [[Bending]], [[Stress and Strain Transformation]] (Mohr's circle, which generalizes Section 5) and [[Columns and Struts]]. Pins, keys and cotters in design practice are in [[Keys and Couplings]] and [[Cotter and Knuckle Joints]].

**Assumed background.** Free-body diagrams, equilibrium of a section, centroids and areas ([[Statics of Rigid Bodies Overview|Statics of Rigid Bodies]]); the SI prefixes and the English units pound, kip and psi.

**Unit basis.** Khurmi works in N and mm, so stress comes out directly in N/mm$^2$ = MPa. The board also gives $\text{kN}$ with $\text{mm}^2$ (stress in GPa if careless), kg-force, and $\text{lb}$ with $\text{in}^2$ (stress in psi, with 1 ksi = 1000 psi). Every worked example below carries its units through each substitution.

---

## 1. Load and normal stress

### 1.1 Types of load

> [!info] Load
> A **load** is any external force acting on a machine part. Khurmi distinguishes four types: **dead (steady)** load, constant in magnitude and direction; **live (variable)** load, which changes continually; **suddenly applied (shock)** load, applied or removed suddenly; and **impact** load, applied with an initial velocity. A part resists a dead load more easily than a live load, and a live load more easily than a shock load. *(Khurmi pp. 87-88)*

The factor of safety in Section 6 is tied to these types: the same material is given a larger factor under shock than under steady load.

### 1.2 Normal stress

> [!info] Normal stress
> **Stress** is the internal force per unit area at a section of a body: **internal forces set up in the body to resist the external loads**. When the area is perpendicular to the force the stress is a **normal stress**, tensile if the part is pulled and compressive if it is pushed.
>
> Formula: $\sigma = \dfrac{P}{A}$
>
> Units: Pa = N/m$^2$; 1 MPa = 1 N/mm$^2$; 1 GPa = 1 kN/mm$^2$; psi = lb/in$^2$; 1 ksi = 1000 psi.
>
> *(Khurmi p. 88)*

The result $\sigma = P/A$ is an **average** over the section. It is the true stress only when the load acts through the centroid and the section is away from the load points, a condition the later packs refine (Saint-Venant's principle, stress concentration in [[Axial Loading]]).

![[3.1-01-normal-stress-section.png|620]]
*Cutting a bar in tension: the internal stress on the cut face balances P. Khurmi Fig. 4.1, redrawn, p. 88.*

> [!tip] Quick fact
> - **The area is the one perpendicular to the force** for tension and compression; for shear it is parallel to the force *(Khurmi pp. 89, 94)*.
> - **1 MPa = 1 N/mm$^2$**, so with load in N and area in mm$^2$ the answer is already in MPa.
> - **Net area** governs: subtract holes at the section being checked.
> - Tension and compression both use $\sigma = P/A$; only the sign and the failure mode differ (buckling in compression is in [[Columns and Struts]]).

> [!tip] Quick fact
> Conversions the board uses: 1 psi = 6.895 kPa; 1 ksi = 6.895 MPa; 1 kgf = 9.807 N; 1 in = 25.4 mm; 1 kip = 1000 lb = 4.448 kN.

### 1.3 Worked examples

> [!example] Worked Example 1. Link stock of a crane chain (Khurmi Example 4.1, p. 90)
> A coil chain of a crane carries a maximum load of 50 kN. Find the diameter of the link stock if the permissible tensile stress is 75 MPa.
>
> **Basis.** The stock is a round bar in simple tension.
>
> **Required area.**
> $A = \dfrac{P}{\sigma_t} = \dfrac{50\,000\ \text{N}}{75\ \text{N/mm}^2} = 666.7\ \text{mm}^2$
>
> **Diameter.**
> $d = \sqrt{\dfrac{4A}{\pi}} = \sqrt{\dfrac{4(666.7\ \text{mm}^2)}{\pi}} = 29.13\ \text{mm}$
>
> > [!success] Answer
> > $d = 29.13\ \text{mm}$, use **30 mm** stock (rounded up to the next standard size).

> [!example] Worked Example 2. Cast iron link, two sections (Khurmi Example 4.2, p. 90-91)
> A cast iron link transmits a steady tensile load of 45 kN. Find the tensile stress at section A-A (45 mm by 20 mm) and at section B-B (20 mm thick, 75 mm wide with a 40 mm hole).
>
> **Basis.** The stress is computed on the **net** area at each section.
>
> **Section A-A.**
> $A_1 = 45\ \text{mm}\times 20\ \text{mm} = 900\ \text{mm}^2$
> $\sigma_{t1} = \dfrac{45\,000\ \text{N}}{900\ \text{mm}^2} = 50\ \text{MPa}$
>
> **Section B-B.**
> $A_2 = 20\ \text{mm}\,(75 - 40)\ \text{mm} = 700\ \text{mm}^2$
> $\sigma_{t2} = \dfrac{45\,000\ \text{N}}{700\ \text{mm}^2} = 64.3\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_{A\text{-}A} = 50\ \text{MPa}$; $\sigma_{B\text{-}B} = 64.3\ \text{MPa}$. The section through the hole governs.

![[3.1-02-link-sections.png|560]]
*Schematic of the two sections of Example 2 (geometry taken from the areas in the worked solution). Khurmi Fig. 4.4, p. 90.*

> [!example] Worked Example 3. Washers under four bolts (Khurmi Example 4.4, p. 91-92)
> A rectangular base plate is held at each corner by a 20 mm bolt. The plate rests on lower washers of 22 mm inside and 50 mm outside diameter; copper washers of 22 mm inside and 44 mm outside diameter sit between nut and plate. The plate carries 120 kN. Find the stress on the lower washers before the nuts are tightened, and the stress in the upper and lower washers when each bolt is tightened to 5 kN.
>
> **Basis.** The 120 kN is shared equally by four corners; the annular area is the compressed area.
>
> **Areas.**
> $A_1 = \dfrac{\pi}{4}(50^2 - 22^2)\ \text{mm}^2 = 1583\ \text{mm}^2$ (lower)
> $A_2 = \dfrac{\pi}{4}(44^2 - 22^2)\ \text{mm}^2 = 1140\ \text{mm}^2$ (upper)
>
> **Before tightening.**
> $P_1 = 120/4 = 30\ \text{kN}$, $\sigma_{c1} = \dfrac{30\,000}{1583} = 18.95\ \text{MPa}$
>
> **After tightening.** Upper washer carries the bolt tension; the lower washer carries load plus bolt tension.
> $\sigma_{c2} = \dfrac{5000\ \text{N}}{1140\ \text{mm}^2} = 4.38\ \text{MPa}$
> $\sigma_{c3} = \dfrac{30\,000 + 5000\ \text{N}}{1583\ \text{mm}^2} = 22.11\ \text{MPa}$
>
> > [!success] Answer
> > 18.95 MPa (lower, untightened); 4.38 MPa (upper) and 22.11 MPa (lower) after tightening.

> [!example] Worked Example 4. Tube and sizing in English units (board-style, built on Section 1)
> (a) A round tie rod must carry 12,000 lb at an allowable stress of 20 ksi. Find the diameter. (b) A hollow steel tube carries a tensile load of 600 kN at 150 MPa, the outside diameter being 1.25 times the inside diameter. Find both diameters.
>
> **Basis.** $A = P/\sigma$ in each case. 20 ksi = 20,000 psi.
>
> **(a)**
> $A = \dfrac{12\,000\ \text{lb}}{20\,000\ \text{lb/in}^2} = 0.600\ \text{in}^2$
> $d = \sqrt{\dfrac{4(0.600\ \text{in}^2)}{\pi}} = 0.874\ \text{in}$
>
> **(b)**
> $A = \dfrac{600\,000\ \text{N}}{150\ \text{N/mm}^2} = 4000\ \text{mm}^2$
> $A = \dfrac{\pi}{4}D_o^2\left(1 - \dfrac{1}{1.25^2}\right) = \dfrac{\pi}{4}D_o^2(0.36)$
> $D_o = \sqrt{\dfrac{4(4000\ \text{mm}^2)}{0.36\pi}} = 118.9\ \text{mm}$, $D_i = 118.9/1.25 = 95.2\ \text{mm}$
>
> > [!success] Answer
> > (a) $d = 0.874\ \text{in}$, use **7/8 in**. (b) $D_o = 118.9\ \text{mm}$, $D_i = 95.2\ \text{mm}$.

> [!example] Worked Example 5. Rod size for three cross-sections (Khurmi Example 4.16, p. 112-113)
> A mild steel rod carries 50 kN at a limit stress of 100 MPa. Find the size if the section is (1) circular, (2) square, (3) rectangular with width = 3 x thickness.
>
> **Basis.** Same required area, 500 mm$^2$, shaped three ways.
>
> $A = P/\sigma = 50\,000/100 = 500\ \text{mm}^2$
> (1) $d = \sqrt{4(500)/\pi} = 25.23\ \text{mm}$
> (2) $x = \sqrt{500} = 22.36\ \text{mm}$
> (3) $3t^2 = 500$, $t = 12.91\ \text{mm}$, $b = 3t = 38.73\ \text{mm}$
>
> > [!success] Answer
> > Circle 25.23 mm; square 22.4 mm; rectangle 12.9 mm by 38.7 mm.

---

## 2. Normal strain, Hooke's law and axial deformation

### 2.1 Normal strain

> [!info] Normal strain
> **Strain** is the deformation per unit length of a loaded body. It is dimensionless; engineers write it as in/in, mm/mm, microstrain ($10^{-6}$) or percent.
>
> Formula: $\epsilon = \dfrac{\delta}{L}$, so $\delta = \epsilon L$
>
> Tensile strain is the increase in length over the original length; compressive strain is the decrease over the original length.
>
> *(Khurmi pp. 88-89)*

Strain is a geometric quantity. It is measured, never derived from forces, until a material law (Section 2.2) connects the two.

### 2.2 Hooke's law and the modulus of elasticity

> [!info] Hooke's law
> Within the elastic range **stress is directly proportional to strain**. The constant is the **modulus of elasticity** (Young's modulus) $E$, the slope of the straight part of the stress-strain diagram.
>
> Formula: $\sigma = E\,\epsilon$, so $E = \dfrac{\sigma}{\epsilon} = \dfrac{P\,L}{A\,\delta}$
>
> Units: GPa = GN/m$^2$ = kN/mm$^2$ (SI); psi or ksi (English).
>
> *(Khurmi pp. 89-90)*[^hooke-limit]

Combining the three equations gives the **elongation of a uniform bar**:

$$\delta = \frac{PL}{AE}$$

![[3.1-03-axial-deformation.png|560]]
*Elongation of a bar of length L under axial load P. Khurmi Fig. 4.1, redrawn.*

| Material | $E$ (GPa) | Material | $E$ (GPa) |
|---|---|---|---|
| Steel and nickel | 200 to 220 | Brass | 80 to 90 |
| Wrought iron | 190 to 200 | Aluminium | 60 to 80 |
| Cast iron | 100 to 160 | Timber | 10 |
| Copper | 90 to 110 | | |

*(Khurmi Table 4.1, p. 90)*

> [!tip] Quick fact
> - **Steel: $E \approx 200$ GPa $= 29\text{ to }30\times10^6$ psi; aluminium: $E \approx 70$ GPa $\approx 10\times10^6$ psi; copper about 110 GPa.**
> - **$E$ is a stiffness, not a strength.** Heat treatment changes the yield stress of steel but barely changes $E$.
> - Hooke's law holds in tension and compression.
> - $\delta = PL/AE$ assumes constant $P$, $A$ and $E$ along the length; otherwise split into segments (stepped bars, [[Axial Loading]]).

### 2.3 Worked examples

> [!example] Worked Example 6. Hydraulic press rods (Khurmi Example 4.3, p. 91)
> A hydraulic press exerts a total load of 3.5 MN carried by two steel rods. The safe stress is 85 MPa and $E = 210$ GPa. Find (1) the rod diameter and (2) the extension in each rod over a length of 2.5 m.
>
> **Basis.** Each rod carries half the load.
>
> **Diameter.**
> $P_1 = 3.5\times10^6\ \text{N}/2 = 1.75\times10^6\ \text{N}$
> $A = \dfrac{P_1}{\sigma} = \dfrac{1.75\times10^6\ \text{N}}{85\ \text{N/mm}^2} = 20\,588\ \text{mm}^2$
> $d = \sqrt{\dfrac{4(20\,588\ \text{mm}^2)}{\pi}} = 161.9\ \text{mm}\approx 162\ \text{mm}$
>
> **Extension.**
> $\delta = \dfrac{\sigma L}{E} = \dfrac{(85\ \text{N/mm}^2)(2500\ \text{mm})}{210\,000\ \text{N/mm}^2} = 1.012\ \text{mm}$
>
> > [!success] Answer
> > $d = 162\ \text{mm}$; $\delta = 1.012\ \text{mm}$ per rod.

> [!example] Worked Example 7. Piston rod compression (Khurmi Example 4.5, p. 92-93)
> The piston rod of a steam engine is 50 mm in diameter and 600 mm long. The piston diameter is 400 mm and the maximum steam pressure is 0.9 N/mm$^2$. Find the compression of the rod, $E = 210$ GPa.
>
> **Basis.** Rod load = steam pressure times piston area; the rod is a short axial member.
>
> $A_p = \dfrac{\pi}{4}(400\ \text{mm})^2 = 125\,664\ \text{mm}^2$
> $P = (125\,664\ \text{mm}^2)(0.9\ \text{N/mm}^2) = 113\,097\ \text{N}$
> $A_r = \dfrac{\pi}{4}(50\ \text{mm})^2 = 1963.5\ \text{mm}^2$
> $\delta = \dfrac{PL}{A_rE} = \dfrac{(113\,097\ \text{N})(600\ \text{mm})}{(1963.5\ \text{mm}^2)(210\,000\ \text{N/mm}^2)} = 0.165\ \text{mm}$
>
> > [!success] Answer
> > $\delta = 0.165\ \text{mm}$ (shortening). The stress is $113\,097/1963.5 = 57.6\ \text{MPa}$.

> [!example] Worked Example 8. Modulus from a wire test and strain in English units (board-style)
> A copper wire 10 m long and 1.5 mm in diameter supports 350 N and stretches 18.6 mm. Find $E$. Then find the strain of a bar 1.90 m long that lengthens 0.038 cm.
>
> $A = \dfrac{\pi}{4}(1.5\ \text{mm})^2 = 1.767\ \text{mm}^2$
> $\sigma = \dfrac{350\ \text{N}}{1.767\ \text{mm}^2} = 198.1\ \text{MPa}$, $\epsilon = \dfrac{18.6\ \text{mm}}{10\,000\ \text{mm}} = 1.86\times10^{-3}$
> $E = \dfrac{\sigma}{\epsilon} = \dfrac{198.1\ \text{MPa}}{1.86\times10^{-3}} = 106.5\ \text{GPa}$
>
> Second part: $\epsilon = \dfrac{0.038\ \text{cm}}{190\ \text{cm}} = 2.0\times10^{-4}$.
>
> > [!success] Answer
> > $E = 106.5\ \text{GPa}$ (copper-range); strain $= 2.0\times10^{-4}$.

---

## 3. Shear stress

### 3.1 Definition, single shear and double shear

> [!info] Shear stress
> **Shear stress** is the force acting tangentially across a resisting section, divided by the area of that section: the area is **parallel** to the force.
>
> Formula: $\tau = \dfrac{V}{A}$ (average)
>
> The number of resisting sections sets the area. A fastener loaded so that one cross-section resists is in **single shear**: $A = \pi d^2/4$. A fastener loaded so that two cross-sections resist (a pin through a clevis, a rivet in a double-cover butt joint) is in **double shear**: $A = 2\cdot\pi d^2/4$.
>
> *(Khurmi pp. 93-94)*

All lap joints and single-cover butt joints are in single shear; double-cover butt joints are in double shear *(Khurmi p. 94)*.

![[3.1-04-single-double-shear.png|620]]
*Single and double shear of a pin. Khurmi Figs. 4.6 and 4.7, redrawn, pp. 93-94.*

> [!tip] Quick fact
> - **Single shear:** $\tau = \dfrac{4P}{\pi d^2}$. **Double shear:** $\tau = \dfrac{2P}{\pi d^2}$ (each plane carries $P/2$).
> - A pin in double shear needs only $1/\sqrt{2} = 0.707$ of the diameter of the same pin in single shear for the same stress.
> - Shear stress is not uniform in a pin; $V/A$ is the board's average.
> - Check the **number of shear planes** before anything else: it is the most common slip.

### 3.2 Punching and shearing a plate

> [!info] Punching
> To punch a hole of diameter $d$ in a plate of thickness $t$, the tool must overcome the **ultimate shear strength** over the cylindrical surface of the slug: area $= \pi d\,t$ (perimeter times thickness).
>
> Formula: $P = \pi d\,t\,\tau_u$; for a non-circular hole, replace $\pi d$ by the perimeter.
>
> *(Khurmi p. 94)*

![[3.1-05-punching-bearing.png|620]]
*Left: the sheared surface in punching (perimeter times thickness). Right: the projected area that carries bearing stress (Section 4). Khurmi pp. 94 and 96, redrawn.*

For the punch to survive, its compressive stress must be at most its own allowable value: $P/(\pi d^2/4) \le \sigma_c$. Setting $\pi d t\tau_u = \sigma_c\,\pi d^2/4$ gives the **smallest hole** that can be punched:

$$d_{\min} = \frac{4\,t\,\tau_u}{\sigma_c}$$

### 3.3 Worked examples

> [!example] Worked Example 9. Force to punch a blank (Khurmi Example 4.6, p. 95)
> Find the force to punch a 60 mm circular blank in a plate 5 mm thick; $\tau_u = 350\ \text{N/mm}^2$.
>
> $A = \pi d t = \pi(60\ \text{mm})(5\ \text{mm}) = 942.5\ \text{mm}^2$
> $P = A\,\tau_u = (942.5\ \text{mm}^2)(350\ \text{N/mm}^2) = 329\,870\ \text{N}$
>
> > [!success] Answer
> > $P = 329.9\ \text{kN}$.[^ex46-pi]

> [!example] Worked Example 10. Bars and pin in a pull (Khurmi Example 4.7, p. 95)
> A pull of 80 kN passes from bar X to bar Y through a pin (double shear). The permissible tensile stress in the bars is 100 N/mm$^2$ and the permissible shear stress in the pin is 80 N/mm$^2$. Find the bar and pin diameters.
>
> **Bars.**
> $A_b = \dfrac{80\,000\ \text{N}}{100\ \text{N/mm}^2} = 800\ \text{mm}^2$, $D_b = \sqrt{\dfrac{4(800)}{\pi}} = 31.9\ \text{mm}$
>
> **Pin, double shear.**
> $\tau = \dfrac{P}{2(\pi/4)D_p^2}$, so $D_p^2 = \dfrac{80\,000\ \text{N}}{(1.5708)(80\ \text{N/mm}^2)} = 636.6\ \text{mm}^2$, $D_p = 25.2\ \text{mm}$
>
> > [!success] Answer
> > Bars 32 mm (31.9 mm computed); pin 25.2 mm.

> [!example] Worked Example 11. Pin in single versus double shear with a factor of safety (board-style)
> A test pin of 20 mm diameter is loaded in double shear to failure at 300 kN. Using a factor of safety of 3 on the ultimate shear stress, find the diameter of a pin designed for 30 kN in single shear. Then find the double-shear diameter for 40 kN with $\tau_u = 320$ MPa and a factor of safety of 3.5.
>
> **Ultimate shear stress from the test.**
> $\tau_u = \dfrac{300\,000\ \text{N}}{2(\pi/4)(20\ \text{mm})^2} = 477.5\ \text{MPa}$
> $\tau_{all} = \dfrac{477.5}{3} = 159.2\ \text{MPa}$
>
> **Single-shear pin, 30 kN.**
> $d = \sqrt{\dfrac{4P}{\pi\,\tau_{all}}} = \sqrt{\dfrac{4(30\,000\ \text{N})}{\pi(159.2\ \text{N/mm}^2)}} = 15.49\ \text{mm}$
>
> **Second pin, double shear.**
> $\tau_{all} = 320/3.5 = 91.4\ \text{MPa}$
> $d = \sqrt{\dfrac{2P}{\pi\,\tau_{all}}}= \sqrt{\dfrac{2(40\,000\ \text{N})}{\pi(91.43\ \text{N/mm}^2)}} = 16.69\ \text{mm}$
>
> > [!success] Answer
> > 15.5 mm (single shear, 30 kN); 16.7 mm, use 17 mm (double shear, 40 kN). The same 40 kN in single shear would need 23.6 mm.

> [!example] Worked Example 12. Smallest hole and rectangular hole (Khurmi Exercise 8, p. 117; board-style)
> (a) Find the smallest hole that can be punched in a 20 mm mild steel plate of ultimate shear strength 300 N/mm$^2$ if the punch material can take 1200 N/mm$^2$ in compression. (b) Find the force to punch a 30 mm by 50 mm rectangular hole in a 6 mm plate with $\tau_u = 320$ MPa. (c) Find the force to punch a 0.75 in hole in a 5/16 in plate with $\tau_u = 38{,}000$ psi.
>
> **(a)**
> $d_{\min} = \dfrac{4t\tau_u}{\sigma_c} = \dfrac{4(20\ \text{mm})(300\ \text{N/mm}^2)}{1200\ \text{N/mm}^2} = 20\ \text{mm}$
>
> **(b)** Perimeter $= 2(30 + 50) = 160\ \text{mm}$
> $P = (160\ \text{mm})(6\ \text{mm})(320\ \text{N/mm}^2) = 307\,200\ \text{N} = 307.2\ \text{kN}$
>
> **(c)**
> $P = \pi(0.75\ \text{in})(0.3125\ \text{in})(38\,000\ \text{lb/in}^2) = 27\,980\ \text{lb} = 13.99\ \text{short tons}$
>
> > [!success] Answer
> > (a) 20 mm; (b) 307.2 kN; (c) 27,980 lb (about 14 tons of 2000 lb).

---

## 4. Bearing stress and pin connections

### 4.1 Bearing stress and bearing pressure

> [!info] Bearing stress
> **Bearing (crushing) stress** is the localized compressive stress at the surface of contact between two members that are relatively at rest, such as a rivet and the plate it presses on. It is computed on the **projected area** of the contact.
>
> Formula: $\sigma_b = \dfrac{P}{d\,t\,n}$
>
> $d$ = rivet or pin diameter, $t$ = plate thickness, $n$ = number of rivets (or contact surfaces) sharing the load.
>
> *(Khurmi p. 96)*

> [!info] Bearing pressure
> **Bearing pressure** is the same compressive action when the two members are in relative motion (a journal in its bearing, a crank pin, a clutch lining). The average value is the load over the projected area: $p_b = P/(l\,d)$, with $l$ the length of the journal in contact and $d$ its diameter. The actual distribution is not uniform; the average is the design figure.
>
> *(Khurmi p. 96)*

The projected area is the diameter times the contact length because the curved surface presses in the direction of the load; the pressure across it varies, but the resultant over the flat projection is the load $P$.

> [!tip] Quick fact
> - Stress on the **projected** area: $d\,t$, not $\pi d t$.
> - A single rivet in a plate of thickness $t$: $\sigma_b = P/(dt)$; for $n$ rivets sharing the load: $P/(ndt)$.
> - Pin in a clevis: the eye bears on $d\,t_e$; each clevis plate bears on $d\,t_c$ and carries $P/2$.
> - In a lap joint the **plate thickness in bearing** is the thinner plate.

### 4.2 Worked examples

> [!example] Worked Example 13. Crushing stress in a lap joint (Khurmi Example 4.8, p. 97)
> Two 16 mm plates are joined by a double-riveted lap joint with 25 mm rivets. Find the crushing stress between plates and rivets for a tensile load of 48 kN.
>
> **Basis.** Two rivets share the load in bearing ($n = 2$).
>
> $\sigma_c = \dfrac{P}{d\,t\,n} = \dfrac{48\,000\ \text{N}}{(25\ \text{mm})(16\ \text{mm})(2)} = 60\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_c = 60\ \text{MPa}$.

> [!example] Worked Example 14. Length of a journal bearing (Khurmi Example 4.9, p. 97)
> A 25 mm journal has a maximum end reaction of 2500 N. Allowable bearing pressure is 5 N/mm$^2$. Find the length of the bearing.
>
> $p_b = \dfrac{P}{l\,d}$, so $l = \dfrac{P}{p_b\,d} = \dfrac{2500\ \text{N}}{(5\ \text{N/mm}^2)(25\ \text{mm})} = 20\ \text{mm}$
>
> > [!success] Answer
> > $l = 20\ \text{mm}$.

> [!example] Worked Example 15. Clevis-pin joint, all four checks (board-style, built on Sections 1, 3 and 4)
> A rod with an eye (thickness 25 mm) is connected by a pin through a clevis of two plates, 12 mm each, to carry a pull of 60 kN. Allowable stresses: tension 110 MPa, shear 70 MPa, bearing 150 MPa. Size the rod and the pin, then check bearing on the eye and on the clevis plates.
>
> **Basis.** The pin is in double shear; each clevis plate carries $P/2$.
>
> **Rod.**
> $d_r = \sqrt{\dfrac{4P}{\pi\,\sigma_t}} = \sqrt{\dfrac{4(60\,000\ \text{N})}{\pi(110\ \text{N/mm}^2)}} = 26.35\ \text{mm}$, use **27 mm**
> Actual: $\sigma_t = \dfrac{60\,000}{(\pi/4)(27)^2} = 104.8\ \text{MPa}$
>
> **Pin.**
> $d_p = \sqrt{\dfrac{P}{2(\pi/4)\,\tau}} = \sqrt{\dfrac{60\,000\ \text{N}}{1.5708(70\ \text{N/mm}^2)}} = 23.36\ \text{mm}$, use **24 mm**
> Actual: $\tau = \dfrac{60\,000}{2(\pi/4)(24)^2} = 66.3\ \text{MPa}$
>
> **Bearing, 24 mm pin.**
> Eye: $\sigma_b = \dfrac{P}{d\,t_e} = \dfrac{60\,000\ \text{N}}{(24\ \text{mm})(25\ \text{mm})} = 100.0\ \text{MPa}$
> Clevis plates: $\sigma_b = \dfrac{P}{2\,d\,t_c} = \dfrac{60\,000\ \text{N}}{2(24\ \text{mm})(12\ \text{mm})} = 104.2\ \text{MPa}$
>
> > [!success] Answer
> > Rod 27 mm (104.8 MPa); pin 24 mm (66.3 MPa shear); bearing 100.0 MPa on the eye and 104.2 MPa on the clevis plates, both below 150 MPa. The minimum eye thickness for bearing alone would be $60\,000/(24\cdot150) = 16.7\ \text{mm}$.

![[3.1-06-clevis-pin-joint.png|560]]
*The clevis-pin joint of Example 15: pin in double shear, eye bearing on d x t_e, clevis plates bearing on d x t_c each.*

> [!note] Other failure planes
> Real pin joints also fail by **tear-out** (the end of the plate shears out in front of the pin, on two planes of area $2\,a\,t$, with $a$ the edge distance) and by **net-section tension** through the hole. Both are standard checks in [[Cotter and Knuckle Joints]] and in riveted-joint design. *(Hibbeler, Ch. 1 on connections)*

---

## 5. Stress on an inclined section

A uniform bar in tension $P$ has stress $\sigma_0 = P/A$ on the cross-section. A plane through the same bar whose **normal makes an angle $\theta$ with the axis** has a larger area, $A/\cos\theta$. Resolve $P$ into a component normal to the plane and a component tangent to it:

$$\sigma_\theta = \sigma_0\cos^2\theta \qquad \tau_\theta = \sigma_0\sin\theta\cos\theta = \frac{\sigma_0}{2}\sin 2\theta$$

*(Hibbeler, Ch. 1 and the stress-transformation chapter)*

![[3.1-07-inclined-plane-stress.png|620]]
*Normal and shear stress on an inclined plane of a bar in tension. The shear stress peaks at 45 degrees.*

> [!tip] Quick fact
> - **Maximum shear stress in axial loading is $\sigma_0/2$, on planes at 45 degrees.**
> - So a material whose shear strength is less than **half** its tensile strength fails by shear at 45 degrees before it fails in tension; this is why a ductile steel specimen shows 45-degree slip lines.
> - On the two perpendicular planes the normal stresses add to $\sigma_0$: $\sigma_\theta + \sigma_{\theta+90} = \sigma_0$.
> - The full treatment (Mohr's circle, principal planes) is in [[Stress and Strain Transformation]].

> [!example] Worked Example 16. Stresses on a bonded joint (board-style)
> A 20 mm by 20 mm bar carries 40 kN. Find the normal and shear stress on planes whose normal makes 30 degrees and 45 degrees with the bar axis.
>
> $\sigma_0 = \dfrac{40\,000\ \text{N}}{400\ \text{mm}^2} = 100\ \text{MPa}$
>
> **30 degrees.**
> $\sigma = 100\cos^2 30^\circ = 75.0\ \text{MPa}$, $\tau = 100\sin30^\circ\cos30^\circ = 43.3\ \text{MPa}$
>
> **45 degrees.**
> $\sigma = 100\cos^2 45^\circ = 50.0\ \text{MPa}$, $\tau = 100\sin45^\circ\cos45^\circ = 50.0\ \text{MPa}$
>
> > [!success] Answer
> > 30 degrees: 75.0 MPa normal, 43.3 MPa shear. 45 degrees: 50.0 MPa normal and 50.0 MPa shear (the maximum shear).

---

## 6. Allowable stress and factor of safety

### 6.1 Definitions

> [!info] Working stress and factor of safety
> The **working (design, allowable, safe) stress** is the stress deliberately kept below the failure stress of the material. The **factor of safety** $N$ (also $FS$) is the ratio of the failure stress to the working stress.
>
> Formula: $N = \dfrac{\text{maximum stress}}{\text{working stress}}$, so $\sigma_{all} = \dfrac{\sigma_{fail}}{N}$
>
> **Ductile materials** (mild steel, a clear yield point): base $N$ on the **yield stress**. **Brittle materials** (cast iron): base $N$ on the **ultimate stress**. The ultimate basis may also be used for ductile materials. These relations are for static loading.
>
> *(Khurmi p. 101)*

"Failure" does not mean breaking: a part fails when plastic deformation sets in and it no longer does its job *(Khurmi p. 101)*. Khurmi lists nine considerations in choosing $N$: reliability of material properties, of the test results, of the applied load, certainty of the failure mode, simplifying assumptions, localized stresses, initial stresses from manufacture, and the loss of life and of property if the part fails *(Khurmi p. 101)*.

![[3.1-08-allowable-stress-scale.png|560]]
*Allowable stress is a fraction of yield (ductile) or ultimate (brittle) stress on the stress axis.*

| Material | Steady load | Live load | Shock load |
|---|---|---|---|
| Cast iron | 5 to 6 | 8 to 12 | 16 to 20 |
| Wrought iron | 4 | 7 | 10 to 15 |
| Steel | 4 | 8 | 12 to 16 |
| Soft materials and alloys | 6 | 9 | 15 |
| Leather | 9 | 12 | 15 |
| Timber | 7 | 10 to 15 | 20 |

*(Khurmi Table 4.3, p. 102; factors based on ultimate strength)*

> [!tip] Quick fact
> - **Yield basis for ductile, ultimate basis for brittle.** A problem that gives only $\sigma_u$ for a ductile part means the ultimate basis; one that gives $\sigma_y$ means the yield basis.
> - **Steel under steady load: $N = 4$ on ultimate** (Khurmi); under shock, 12 to 16.
> - $N$ is a dimensionless ratio of stresses. The same ratio holds for loads when load is proportional to stress (axial, shear), so $N = P_{fail}/P_{allow}$.
> - **Actual factor of safety** of an existing part $= \sigma_{fail}/\sigma_{actual}$.
> - For aluminium and other alloys with no distinct yield point, the yield stress used is the 0.2 percent offset value (Section 7.3).[^al-yield]

### 6.2 Worked examples

> [!example] Worked Example 17. Tie rod from yield stress (board-style)
> A steel tie rod carries 4500 lb; the yield stress is 36 ksi and the factor of safety on yield is 4. Find the diameter.
>
> $\sigma_{all} = \dfrac{36\,000\ \text{psi}}{4} = 9000\ \text{psi}$
> $A = \dfrac{4500\ \text{lb}}{9000\ \text{lb/in}^2} = 0.500\ \text{in}^2$
> $d = \sqrt{\dfrac{4(0.500)}{\pi}} = 0.798\ \text{in}$
>
> > [!success] Answer
> > $d = 0.798\ \text{in}$, use **13/16 in** (0.8125 in).

> [!example] Worked Example 18. Cast iron on the ultimate basis, live load (board-style, Khurmi Table 4.3)
> A cast iron bar with $\sigma_u = 200$ MPa carries a live tensile load of 30 kN. Take the middle of the Table 4.3 range for live load. Find the area, and the actual factor of safety if a 20 mm round bar is used instead and its yield (or ultimate) stress is taken as 250 MPa.
>
> $N = 10$, $\sigma_{all} = \dfrac{200}{10} = 20\ \text{MPa}$
> $A = \dfrac{30\,000\ \text{N}}{20\ \text{N/mm}^2} = 1500\ \text{mm}^2$
> For the 20 mm bar: $\sigma = \dfrac{30\,000}{(\pi/4)(20)^2} = 95.5\ \text{MPa}$, $N_{actual} = \dfrac{250}{95.5} = 2.62$
>
> > [!success] Answer
> > Required area 1500 mm$^2$; the 20 mm round bar (314 mm$^2$) gives only $N = 2.62$ and is not acceptable.

---

## 7. The tensile test and the stress-strain diagram

### 7.1 The test

A standard specimen is loaded gradually in a testing machine while load and elongation between two gauge marks are recorded. **Stress is load divided by the original area; strain is elongation divided by the original gauge length.** The plotted points give the stress-strain diagram *(Khurmi p. 97)*. These are **engineering** (nominal) values; after necking the actual stress on the narrow neck is higher, and the true stress-strain curve rises along the dotted line in Khurmi's Fig. 4.12 *(Khurmi p. 99)*.

![[3.1-09-stress-strain-mild-steel.png|640]]
*Stress-strain diagram of mild steel in tension (schematic, strain axis exaggerated at the yield region). Khurmi Fig. 4.12, p. 98.*

### 7.2 The named points

| Point | Name | Definition |
|---|---|---|
| A | **Proportional limit** | Highest stress at which the curve is still a straight line; Hooke's law holds up to A |
| B | **Elastic limit** | Highest stress with no permanent set on unloading |
| C, D | **Upper and lower yield points** | Mild steel strains appreciably at nearly constant stress; the load drops slightly from C to D |
| E | **Ultimate stress** | Largest load divided by the original area |
| F | **Breaking (rupture) stress** | Stress at fracture, lower than E on the engineering curve because the neck has reduced the area |

*(Khurmi pp. 98-99)*

Khurmi notes that the proportional and elastic limits lie so close together that for practical purposes they are taken as equal *(Khurmi p. 98)*. Beyond the elastic limit the material is in the **plastic** range: strain remains after unloading.

> [!tip] Quick fact
> - **Hooke's law holds to the proportional limit; the elastic limit is the larger (or equal) stress below which there is no permanent set.**[^hooke-limit]
> - Yield strength is the working-stress anchor for ductile metals; ultimate strength anchors brittle ones.
> - Unloading from the plastic range follows a line **parallel to the elastic line**; the strain left over is the permanent set.
> - The ultimate point is the **maximum** of the engineering curve; the rupture stress is less, but the true stress at rupture is greater.

### 7.3 Offset yield strength

Aluminium alloys, high-strength steels and many other metals show no distinct yield point. A **yield strength** is defined by the **offset method**: draw a line parallel to the elastic line through a strain of 0.002 (0.2 percent) on the strain axis. The stress where this line crosses the curve is the **0.2 percent offset yield strength**, the stress that leaves 0.2 percent permanent strain when the load is removed. *(Hibbeler, Ch. 3)*

![[3.1-10-offset-yield-ductile-brittle.png|640]]
*Left: the offset construction on the data of Example 19. Right: a ductile material has a large rupture strain, a brittle one very little (schematic).*

> [!info] Ductile and brittle
> A **ductile** material (mild steel, aluminium, copper) undergoes large plastic strain before rupture and has a clear yield or offset yield. A **brittle** material (cast iron, concrete, glass) fractures with little plastic strain; it has no useful yield point, and its tensile and compressive strengths usually differ (cast iron is much stronger in compression).
>
> Measures of ductility: percent elongation $= \dfrac{L - l}{l}\times100$ and percent reduction in area $= \dfrac{A - a}{A}\times100$, with $l$ the gauge length, $L$ the final length, $A$ the original area and $a$ the area at the neck. A material is often called ductile if its elongation exceeds about 5 percent.
>
> *(Khurmi p. 99; the 5 percent rule of thumb from Hibbeler, Ch. 3)*

### 7.4 Worked examples

> [!example] Worked Example 19. Offset yield from test data (board-style, offset method of Hibbeler Ch. 3)
> A tensile test on an aluminium alloy ($E = 70$ GPa) gave the following points. Find the 0.2 percent offset yield strength.
>
> | $\sigma$ (MPa) | 0 | 100 | 200 | 250 | 280 | 300 | 310 | 320 |
> |---|---|---|---|---|---|---|---|---|
> | $\epsilon$ | 0 | 0.00143 | 0.00289 | 0.00389 | 0.00500 | 0.00629 | 0.00721 | 0.00839 |
>
> **Basis.** The offset line is $\sigma = E(\epsilon - 0.002)$.
>
> At $\epsilon = 0.00500$: line stress $= 70\,000(0.00500 - 0.002) = 210$ MPa, below the curve (280 MPa).
> At $\epsilon = 0.00629$: line stress $= 70\,000(0.00629 - 0.002) = 300.3$ MPa, above the curve (300 MPa).
> The crossing lies between 280 and 300 MPa, very close to 300 MPa by interpolation.
>
> > [!success] Answer
> > $\sigma_{0.2} \approx 300\ \text{MPa}$.

> [!example] Worked Example 20. Tensile test of a mild steel rod (Khurmi Example 4.10, p. 100-101)
> A 12 mm mild steel rod, gauge length 60 mm, gave: final length 80 mm; final neck diameter 7 mm; yield load 3.4 kN; ultimate load 6.1 kN. Find yield stress, ultimate stress, percent reduction in area and percent elongation.
>
> **Areas.**
> $A = \dfrac{\pi}{4}(12\ \text{mm})^2 = 113.1\ \text{mm}^2$, $a = \dfrac{\pi}{4}(7\ \text{mm})^2 = 38.5\ \text{mm}^2$
>
> **Stresses.**
> $\sigma_y = \dfrac{3400\ \text{N}}{113.1\ \text{mm}^2} = 30.1\ \text{MPa}$
> $\sigma_u = \dfrac{6100\ \text{N}}{113.1\ \text{mm}^2} = 53.9\ \text{MPa}$
>
> **Ductility.**
> $\text{RA} = \dfrac{113.1 - 38.5}{113.1}\times100 = 66.0\ \%$
> $\text{Elongation} = \dfrac{80 - 60}{60}\times100 = 33.3\ \%$
>
> > [!success] Answer
> > 30.1 MPa; 53.9 MPa (Khurmi prints 54); reduction in area 66 percent; elongation **33.3 percent**.[^ex410-elong]

> [!example] Worked Example 21. Full test record (Khurmi Exercise 10, p. 117)
> A mild steel specimen of 20 mm diameter and 40 mm gauge length: load at proportional limit 80 kN with 0.048 mm extension; yield load 85 kN; maximum load 150 kN; final gauge length 55.6 mm; neck diameter 15.8 mm. Find $E$, yield stress, ultimate stress, percent elongation and percent reduction in area.
>
> $A = \dfrac{\pi}{4}(20\ \text{mm})^2 = 314.16\ \text{mm}^2$
> $\sigma_{pl} = \dfrac{80\,000\ \text{N}}{314.16\ \text{mm}^2} = 254.6\ \text{MPa}$, $\epsilon_{pl} = \dfrac{0.048}{40} = 1.2\times10^{-3}$
> $E = \dfrac{254.6}{1.2\times10^{-3}} = 212\,200\ \text{MPa} = 212\ \text{GPa}$
> $\sigma_y = \dfrac{85\,000}{314.16} = 270.6\ \text{MPa}$, $\sigma_u = \dfrac{150\,000}{314.16} = 477.5\ \text{MPa}$
> $\text{Elongation} = \dfrac{55.6 - 40}{40}\times100 = 39.0\ \%$
> $\text{RA} = \dfrac{314.16 - (\pi/4)(15.8)^2}{314.16}\times100 = 37.6\ \%$
>
> > [!success] Answer
> > $E = 212$ GPa; $\sigma_y = 270.6$ MPa; $\sigma_u = 477.5$ MPa; elongation 39 percent; reduction in area 37.6 percent. Khurmi gives 213 GPa, 270, 478, 39 and 38 percent.

---

## 8. Strain energy, resilience and toughness

### 8.1 Definitions

> [!info] Strain energy, resilience, modulus of resilience
> **Strain energy** is the energy stored in a body strained within the elastic limit; it is recovered on unloading. Khurmi calls the stored energy **resilience**. The maximum energy that can be stored up to the elastic limit is the **proof resilience**; per unit volume it is the **modulus of resilience**, a measure of the capacity to absorb shock without permanent deformation.
>
> Axial: $U = \dfrac{\sigma^2}{2E}V$, modulus $u_r = \dfrac{\sigma_{pl}^2}{2E}$ (at the proportional or yield limit)
> Shear: $u = \dfrac{\tau^2}{2G}$ per unit volume
> Torsion (solid circular shaft, Khurmi): $u = \dfrac{\tau^2}{4G}$ per unit volume
>
> Units: N$\cdot$m = J for $U$; J/m$^3$ (= Pa) for the moduli.
>
> *(Khurmi p. 115)*

The axial form comes from the area under the linear $\sigma$-$\epsilon$ line, $\frac12\sigma\epsilon$ per unit volume, with $\epsilon = \sigma/E$. For gradual loading the work done by the force, $\frac12 P\delta$, equals the strain energy $\sigma^2 V/2E$.

> [!info] Modulus of toughness
> The **modulus of toughness** $u_t$ is the **energy per unit volume absorbed up to rupture**, the entire area under the stress-strain curve. It measures the ability to absorb energy by plastic deformation without fracture. For a ductile metal it is roughly the average of the yield and ultimate stresses times the strain at rupture. *(Hibbeler, Ch. 3)*

![[3.1-11-resilience-toughness.png|620]]
*Modulus of resilience (elastic triangle up to yield) and modulus of toughness (area to rupture).*

> [!tip] Quick fact
> - **Resilience is about elastic energy; toughness is about energy to fracture.** A spring steel has a high modulus of resilience; a mild steel has the higher toughness.
> - **Modulus of resilience** $= \sigma_y^2/2E$: high for high yield stress and low modulus.
> - Impact strength is an index of toughness. Resilience matters in **shock loading** of members that must remain elastic.
> - Shear form: $\tau^2/2G$; Khurmi's torsion-of-a-shaft form is $\tau^2/4G$ per unit volume, because the stress varies with radius.

### 8.2 Worked example

> [!example] Worked Example 22. Resilience of a steel bar (board-style)
> A steel with $E = 200$ GPa has a yield stress of 250 MPa. Find the strain at yield, its modulus of resilience, and the energy a 25 mm round bar 1 m long can absorb elastically in tension.
>
> $\epsilon_y = \dfrac{250}{200\,000} = 1.25\times10^{-3}$
> $u_r = \dfrac{\sigma_y^2}{2E} = \dfrac{(250\ \text{N/mm}^2)^2}{2(200\,000\ \text{N/mm}^2)} = 0.15625\ \text{N}\cdot\text{mm/mm}^3 = 156.25\ \text{kJ/m}^3$
> $V = \dfrac{\pi}{4}(25\ \text{mm})^2(1000\ \text{mm}) = 490\,874\ \text{mm}^3$
> $U = u_r V = (0.15625)(490\,874) = 76\,699\ \text{N}\cdot\text{mm} = 76.7\ \text{J}$
>
> > [!success] Answer
> > $\epsilon_y = 1.25\times10^{-3}$; $u_r = 156\ \text{kJ/m}^3$; $U = 76.7\ \text{J}$.

---

## 9. Poisson's ratio, shear strain and shear modulus

### 9.1 Lateral strain and Poisson's ratio

> [!info] Poisson's ratio
> Every direct stress produces a **linear strain** in its own direction and an opposite **lateral strain** at right angles to it: a bar in tension lengthens and thins. Within the elastic range the ratio of lateral to linear strain is constant, **Poisson's ratio** $\nu$ (Khurmi writes $1/m$ or $\mu$).
>
> Formula: $\nu = -\dfrac{\epsilon_{lat}}{\epsilon_{long}}$, so $\epsilon_{lat} = -\nu\,\dfrac{\sigma}{E}$
>
> *(Khurmi p. 111)*

![[3.1-12-poisson-lateral-strain.png|560]]
*A bar in tension lengthens and contracts laterally by $\nu$ times the axial strain. Khurmi Fig. 4.19, redrawn, p. 111.*

| Material | $\nu$ | Material | $\nu$ |
|---|---|---|---|
| Steel | 0.25 to 0.33 | Aluminium | 0.32 to 0.36 |
| Cast iron | 0.23 to 0.27 | Concrete | 0.08 to 0.18 |
| Copper | 0.31 to 0.34 | Rubber | 0.45 to 0.50 |
| Brass | 0.32 to 0.42 | | |

*(Khurmi Table 4.4, p. 111)*

> [!tip] Quick fact
> - **For an isotropic elastic solid, $-1 < \nu \le 0.5$; for ordinary materials $0 < \nu \le 0.5$.** A value of 0.57 is impossible.
> - **$\nu \approx 0.3$ for steel; 0.33 for aluminium; about 0.5 for rubber** (incompressible).
> - The two strains have opposite signs: a tension bar thins.
> - Poisson's ratio is a ratio of **strains**, not of stresses.

### 9.2 Shear strain and shear modulus

> [!info] Shear strain and shear modulus
> **Shear strain** $\gamma$ is the angular distortion (in radians) of an element subjected to shear stress, the change in the right angle between two initially perpendicular faces. Khurmi denotes it by $\phi$. Within the elastic range shear stress is proportional to shear strain; the constant is the **shear modulus** $G$ (the **modulus of rigidity**, also written $C$ or $N$).
>
> Formula: $\gamma = \dfrac{\delta_s}{h}$ (small angle), $\tau = G\,\gamma$
>
> *(Khurmi pp. 93, 94)*

![[3.1-13-shear-strain-element.png|560]]
*Shear strain of an element: the top face slides by $\delta_s$ over height $h$, rotating the vertical side through the angle $\gamma$.*

| Material | $G$ (GPa) | Material | $G$ (GPa) |
|---|---|---|---|
| Steel | 80 to 100 | Copper, brass | 30 to 50 |
| Wrought iron | 80 to 90 | Timber | 10 |
| Cast iron | 40 to 50 | | |

*(Khurmi Table 4.2, p. 94)*

### 9.3 Worked examples

> [!example] Worked Example 23. Lateral contraction of a steel bar (board-style)
> A square steel bar 50 mm on a side and 1 m long carries an axial tension of 250 kN. $E = 200$ GPa and $\nu = 0.30$. Find the decrease in lateral dimension.
>
> $\sigma = \dfrac{250\,000\ \text{N}}{2500\ \text{mm}^2} = 100\ \text{MPa}$
> $\epsilon_{long} = \dfrac{100}{200\,000} = 5.0\times10^{-4}$
> $\epsilon_{lat} = -\nu\epsilon_{long} = -0.30(5.0\times10^{-4}) = -1.5\times10^{-4}$
> $\delta_{lat} = (1.5\times10^{-4})(50\ \text{mm}) = 0.0075\ \text{mm}$
>
> > [!success] Answer
> > Each side decreases by **0.0075 mm**.

> [!example] Worked Example 24. Shear strain of a bonded pad (board-style)
> A block 50 mm high is bonded between two plates and carries a shear stress of 40 MPa; $G = 80$ GPa. Find the shear strain and the lateral displacement of the top face.
>
> $\gamma = \dfrac{\tau}{G} = \dfrac{40\ \text{MPa}}{80\,000\ \text{MPa}} = 5.0\times10^{-4}\ \text{rad}$
> $\delta_s = \gamma\,h = (5.0\times10^{-4})(50\ \text{mm}) = 0.025\ \text{mm}$
>
> > [!success] Answer
> > $\gamma = 5.0\times10^{-4}$ rad; the top face moves 0.025 mm.

---

## 10. Volumetric strain, bulk modulus and the elastic constants

### 10.1 Volumetric strain and bulk modulus

> [!info] Volumetric strain
> **Volumetric strain** is the change in volume divided by the original volume, $\epsilon_v = \delta V/V$. Also called **dilatation**. For small strains it equals the sum of the three normal strains:
>
> $\epsilon_v = \epsilon_x + \epsilon_y + \epsilon_z$
>
> For a bar under a single axial load, $\epsilon_v = \epsilon\,(1 - 2\nu)$ where $\epsilon$ is the linear strain.
>
> *(Khurmi p. 112)*

> [!info] Bulk modulus
> The **bulk modulus** $K$ is the ratio of the equal normal stress on all faces (the hydrostatic stress) to the resulting volumetric strain:
>
> Formula: $K = \dfrac{\sigma}{\delta V/V}$
>
> *(Khurmi p. 112)*

Under a hydrostatic stress $\sigma$ on all faces each linear strain is $\frac{\sigma}{E}(1 - 2\nu)$, so $\epsilon_v = 3\frac{\sigma}{E}(1 - 2\nu)$ and $K = E/[3(1 - 2\nu)]$. A solid cube under equal pressure on all faces therefore has the ratio of volumetric to linear strain equal to 3.

### 10.2 Relations among the constants

An isotropic, homogeneous, linearly elastic material has **two independent** elastic constants; $E$, $G$, $K$ and $\nu$ are all connected.

$$G = \frac{E}{2(1+\nu)} \qquad K = \frac{E}{3(1-2\nu)}$$

Khurmi writes these with $m = 1/\nu$: $G = mE/[2(m+1)]$ and $K = mE/[3(m-2)]$ *(Khurmi p. 112)*. Solving the pair for the unknowns gives

$$E = \frac{9KG}{3K+G} \qquad \nu = \frac{3K-2G}{2(3K+G)}$$

![[3.1-14-elastic-constants-vs-poisson.png|520]]
*$G/E$ and $K/E$ against Poisson's ratio. $K$ becomes infinite as $\nu \to 0.5$ (incompressible).*

> [!tip] Quick fact
> - **$G = E/2(1+\nu)$**: for steel ($\nu = 0.3$), $G = 0.385\,E \approx 77$ GPa.
> - **$K = E/3(1-2\nu)$**: for steel, $K = 0.833\,E \approx 167$ GPa. $K = E/3$ at $\nu = 0$ and $K \to \infty$ at $\nu = 0.5$.
> - $G$ is always less than $E/2$ when $\nu > 0$; $G = E/3$ at $\nu = 0.5$.
> - Given any two of $E$, $G$, $K$, $\nu$, the other two follow.

### 10.3 Generalized Hooke's law

For a stress state with normal stresses $\sigma_x$, $\sigma_y$, $\sigma_z$ (no shear), superposing the effect of each stress with its Poisson contraction gives

$$\epsilon_x = \frac{1}{E}\left[\sigma_x - \nu(\sigma_y+\sigma_z)\right],\quad \epsilon_y = \frac{1}{E}\left[\sigma_y - \nu(\sigma_x+\sigma_z)\right],\quad \epsilon_z = \frac{1}{E}\left[\sigma_z - \nu(\sigma_x+\sigma_y)\right]$$

Shear stresses act separately: $\gamma_{xy} = \tau_{xy}/G$. Adding the three equations gives $\epsilon_v = \dfrac{1-2\nu}{E}(\sigma_x+\sigma_y+\sigma_z)$. For **plane stress** ($\sigma_z = 0$): $\epsilon_z = -\dfrac{\nu}{E}(\sigma_x+\sigma_y)$, not zero. *(Hibbeler, Ch. 3 and the strain-transformation chapter)*

> [!warning] Biaxial stress does not mean biaxial strain
> A plate in plane stress ($\sigma_z = 0$) still thins: $\epsilon_z \ne 0$. A **plane strain** state has $\epsilon_z = 0$ and then $\sigma_z = \nu(\sigma_x+\sigma_y) \ne 0$. Do not mix the two. Plane stress is the thin-plate and thin-shell case in [[Combined Loadings and Thin-Walled Pressure Vessels]].

### 10.4 Worked examples

> [!example] Worked Example 25. Volume change of a bar in tension (Khurmi Example 4.17, p. 113)
> A steel bar 2.4 m long and 30 mm square is stretched by 500 kN. $\nu = 0.25$ and $E = 0.2\times10^6$ N/mm$^2$. Find the increase in volume.
>
> $V = (900\ \text{mm}^2)(2400\ \text{mm}) = 2.16\times10^6\ \text{mm}^3$
> $\epsilon = \dfrac{P}{AE} = \dfrac{500\,000\ \text{N}}{(900\ \text{mm}^2)(200\,000\ \text{N/mm}^2)} = 2.778\times10^{-3}$
> $\epsilon_v = \epsilon(1 - 2\nu) = 2.778\times10^{-3}(1 - 0.5) = 1.389\times10^{-3}$
> $\delta V = V\epsilon_v = (2.16\times10^6)(1.389\times10^{-3}) = 3000\ \text{mm}^3$
>
> > [!success] Answer
> > $\delta V = 3000\ \text{mm}^3$.[^ex417-round]

> [!example] Worked Example 26. Final volume of a bar (Khurmi Exercise 14, p. 118)
> A bar 2 m long, 20 mm by 15 mm, carries 30 kN. $\nu = 0.25$, $E = 200$ GPa. Find the final volume.
>
> $\sigma = \dfrac{30\,000}{300} = 100\ \text{MPa}$, $\epsilon = \dfrac{100}{200\,000} = 5.0\times10^{-4}$
> $\epsilon_v = 5.0\times10^{-4}(1 - 0.5) = 2.5\times10^{-4}$
> $V = 300\times2000 = 600\,000\ \text{mm}^3$, $\delta V = 150\ \text{mm}^3$
>
> > [!success] Answer
> > Final volume $= 600\,150\ \text{mm}^3$.

> [!example] Worked Example 27. Elastic constants from two known (board-style)
> (a) For steel with $E = 200$ GPa and $\nu = 0.30$, find $G$ and $K$. (b) A material has $K = 160$ GPa and $G = 80$ GPa; find $E$ and $\nu$.
>
> **(a)**
> $G = \dfrac{E}{2(1+\nu)} = \dfrac{200}{2(1.30)} = 76.9\ \text{GPa}$
> $K = \dfrac{E}{3(1-2\nu)} = \dfrac{200}{3(0.40)} = 166.7\ \text{GPa}$
>
> **(b)**
> $E = \dfrac{9KG}{3K+G} = \dfrac{9(160)(80)}{3(160)+80} = 205.7\ \text{GPa}$
> $\nu = \dfrac{3K-2G}{2(3K+G)} = \dfrac{480-160}{2(560)} = 0.286$
>
> > [!success] Answer
> > (a) $G = 76.9$ GPa, $K = 166.7$ GPa. (b) $E = 205.7$ GPa, $\nu = 0.286$.

> [!example] Worked Example 28. Strains from a generalized Hooke's law (board-style)
> A steel element ($E = 200$ GPa, $\nu = 0.30$) has $\sigma_x = 120$ MPa, $\sigma_y = -60$ MPa and $\sigma_z = 0$. Find $\epsilon_x$, $\epsilon_y$, $\epsilon_z$ and the volumetric strain.
>
> $\epsilon_x = \dfrac{120 - 0.30(-60)}{200\,000} = \dfrac{138}{200\,000} = 6.90\times10^{-4}$
> $\epsilon_y = \dfrac{-60 - 0.30(120)}{200\,000} = -4.80\times10^{-4}$
> $\epsilon_z = \dfrac{-0.30(120 - 60)}{200\,000} = -0.90\times10^{-4}$
> $\epsilon_v = 6.90 - 4.80 - 0.90 = 1.20\times10^{-4}$, which matches $\dfrac{1-2\nu}{E}(60) = 1.20\times10^{-4}$
>
> > [!success] Answer
> > $\epsilon_x = 6.90\times10^{-4}$, $\epsilon_y = -4.80\times10^{-4}$, $\epsilon_z = -0.90\times10^{-4}$, $\epsilon_v = 1.20\times10^{-4}$.

> [!example] Worked Example 29. Axial, lateral and volume change of an aluminium rod (board-style)
> An aluminium rod, 20 mm in diameter and 1.2 m long, carries 60 kN. $E = 70$ GPa, $\nu = 0.33$. Find the elongation, the change in diameter and the change in volume.
>
> $\sigma = \dfrac{60\,000\ \text{N}}{314.16\ \text{mm}^2} = 190.99\ \text{MPa}$
> $\epsilon = \dfrac{190.99}{70\,000} = 2.728\times10^{-3}$
> $\delta = \epsilon L = (2.728\times10^{-3})(1200\ \text{mm}) = 3.274\ \text{mm}$
> $\delta_d = -\nu\epsilon d = -(0.33)(2.728\times10^{-3})(20\ \text{mm}) = -0.0180\ \text{mm}$
> $\epsilon_v = \epsilon(1 - 2\nu) = 2.728\times10^{-3}(0.34) = 9.276\times10^{-4}$
> $\delta V = \epsilon_v\,(314.16)(1200) = 349.7\ \text{mm}^3$
>
> > [!success] Answer
> > $\delta = 3.27\ \text{mm}$; diameter decreases 0.0180 mm; volume increases 349.7 mm$^3$.

---

## 11. Thermal strain

> [!info] Thermal strain and stress
> A body that is free to expand changes length by $\delta_T = \alpha\,L\,\Delta T$ and carries **no stress**. If the expansion is prevented, a stress is induced: $\epsilon = \alpha\Delta T$ and
>
> Formula: $\sigma_{th} = E\,\alpha\,\Delta T$
>
> with $\alpha$ the coefficient of linear expansion (per $^\circ$C). A heated restrained bar is in compression; a cooled one is in tension.
>
> *(Khurmi p. 106)*

![[3.1-15-fixed-end-thermal-bar.png|560]]
*A bar fixed between rigid walls and heated: the walls push back with $R = EA\alpha\Delta T$.*

> [!tip] Quick fact
> - Steel $\alpha \approx 11.7\times10^{-6}$ per $^\circ$C ($6.5\times10^{-6}$ per $^\circ$F); aluminium about twice that; copper $17\times10^{-6}$.
> - **Free expansion produces no stress; restraint produces it.** The stress does not depend on the length.
> - With partial yielding supports, subtract the support movement from the free expansion before computing stress ([[Axial Loading]]).
> - A shrunk-on tyre or ring: hoop strain $\epsilon = (D - d)/d$, $\sigma = E\,(D - d)/d$ *(Khurmi p. 106)*.

> [!example] Worked Example 30. Shrunk-on tyre (Khurmi Example 4.13, p. 106-107)
> A thin steel tyre is shrunk onto a 1.2 m locomotive wheel. The hoop stress after shrinking is 100 MPa, $E = 200$ GPa, $\alpha = 6.5\times10^{-6}$ per $^\circ$C. Find the tyre's inside diameter and the least temperature rise above the wheel before it can be slipped on.
>
> **Basis.** Strain $= (D - d)/d = \sigma/E$.
>
> $\dfrac{D-d}{d} = \dfrac{100}{200\,000} = 5.0\times10^{-4}$
> $d = \dfrac{D}{1.0005} = \dfrac{1200\ \text{mm}}{1.0005} = 1199.4\ \text{mm}$
> $\alpha\,\Delta T = \dfrac{D-d}{d} = 5.0\times10^{-4}$, so $\Delta T = \dfrac{5.0\times10^{-4}}{6.5\times10^{-6}\ /^\circ\text{C}} = 76.9^\circ\text{C}$
>
> > [!success] Answer
> > $d = 1199.4\ \text{mm}$; heat the tyre about **77 $^\circ$C** above the wheel.

> [!example] Worked Example 31. Fixed steel rod (board-style)
> A 25 mm steel rod ($E = 200$ GPa, $\alpha = 11.7\times10^{-6}$ per $^\circ$C) is held between rigid walls and its temperature rises 60 $^\circ$C. Find the stress and the wall force, and the free expansion of a 1 m length.
>
> $\sigma = E\alpha\Delta T = (200\,000\ \text{N/mm}^2)(11.7\times10^{-6})(60) = 140.4\ \text{MPa}$ (compression)
> $R = \sigma A = (140.4\ \text{N/mm}^2)(490.87\ \text{mm}^2) = 68\,919\ \text{N} = 68.9\ \text{kN}$
> $\delta_T = (11.7\times10^{-6})(1000\ \text{mm})(60) = 0.702\ \text{mm}$
>
> > [!success] Answer
> > $\sigma = 140.4$ MPa compressive; $R = 68.9$ kN; free expansion 0.702 mm per metre.

---

## 12. Suddenly applied and impact loads

### 12.1 Energy balance

A load $W$ falling through height $h$ onto a collar at the end of a bar stretches the bar by $\delta$. The strain energy gained, $\frac12 P\delta$ (with $P = \sigma_i A$ and $\delta = \sigma_i L/E$), equals the potential energy lost by the weight, $W(h + \delta)$:

$$\frac{1}{2}\,\sigma_i A\,\frac{\sigma_i L}{E} = W\left(h + \frac{\sigma_i L}{E}\right)$$

Rearranged as a quadratic in $\sigma_i$ and taking the positive root,

$$\sigma_i = \frac{W}{A}\left(1 + \sqrt{1 + \frac{2\,h\,A\,E}{W\,L}}\right)$$

*(Khurmi pp. 113-114)*

With $\delta_{st} = WL/AE$ (the static deflection under $W$) and $\sigma_{st} = W/A$, this reads $\sigma_i = \sigma_{st}\left(1 + \sqrt{1 + 2h/\delta_{st}}\right)$. The bracket is the **impact factor**.

> [!tip] Quick fact
> - **Suddenly applied load ($h = 0$): $\sigma_i = 2W/A$, twice the stress of the same load applied gradually**, and the strain energy at maximum extension is four times that of the same weight applied gradually.[^sudden-energy]
> - **Impact factor** $n = 1 + \sqrt{1 + 2h/\delta_{st}}$, so large drops give $n \approx \sqrt{2h/\delta_{st}}$.
> - Strain energy absorbed $U = \sigma_i^2 V/2E$; for a moving mass, $U = \tfrac12 mv^2$ (when $h$ is small, ignoring the extra drop $\delta$).
> - **A long, flexible bar (large $\delta_{st}$) is better against impact** than a short stiff one: lower stress for the same energy.
> - Khurmi's objective questions: suddenly applied stress is double; the strain energy stored when suddenly loaded is four times that of the gradual load *(Khurmi p. 119)*.

![[3.1-16-impact-factor.png|620]]
*Left: weight W dropped through h onto the collar. Right: the impact factor against $h/\delta_{st}$. Khurmi Fig. 4.20, p. 113, redrawn.*

### 12.2 Worked examples

> [!example] Worked Example 32. Unknown falling weight (Khurmi Example 4.18, p. 114-115)
> A weight falls 10 mm onto a collar on the lower end of a vertical bar 3 m long and 600 mm$^2$ in section. The maximum instantaneous extension is 2 mm. Find the stress and the weight. $E = 200$ GPa.
>
> **Stress.**
> $\sigma = \dfrac{E\,\delta}{L} = \dfrac{(200\,000\ \text{N/mm}^2)(2\ \text{mm})}{3000\ \text{mm}} = 133.3\ \text{MPa}$
>
> **Weight.** Substitute into $\sigma = \dfrac{W}{A}\left[1 + \sqrt{1 + 2hAE/(WL)}\right]$. Let $k = 2hAE/L = 2(10)(600)(200\,000)/3000 = 800\,000$ N and $\sigma A = (133.3)(600) = 80\,000$ N:
> $\dfrac{\sigma A}{W} - 1 = \sqrt{1 + k/W}$, which squares to $W = \dfrac{(\sigma A)^2}{k + 2\sigma A}$
> $W = \dfrac{(80\,000\ \text{N})^2}{800\,000\ \text{N} + 2(80\,000\ \text{N})} = 6666.7\ \text{N}$
>
> Check: $\delta_{st} = \dfrac{WL}{AE} = \dfrac{(6666.7)(3000)}{(600)(200\,000)} = 0.1667\ \text{mm}$; $n = 1 + \sqrt{1 + 2(10)/0.1667} = 12.0$; $\sigma = \dfrac{6666.7}{600}(12.0) = 133.3\ \text{MPa}$.
>
> > [!success] Answer
> > $\sigma = 133.3\ \text{MPa}$; $W = 6667\ \text{N}$.

> [!example] Worked Example 33. Shock energy on a wrought iron bar (Khurmi Example 4.19, p. 116)
> A wrought iron bar, 50 mm in diameter and 2.5 m long, absorbs a shock energy of 100 N$\cdot$m. $E = 200$ GPa. Find the maximum instantaneous stress and the elongation.
>
> $V = \dfrac{\pi}{4}(50\ \text{mm})^2(2500\ \text{mm}) = 4.909\times10^6\ \text{mm}^3$
> $U = 100\ \text{N}\cdot\text{m} = 100\,000\ \text{N}\cdot\text{mm} = \dfrac{\sigma^2 V}{2E}$
> $\sigma = \sqrt{\dfrac{2EU}{V}} = \sqrt{\dfrac{2(200\,000\ \text{N/mm}^2)(100\,000\ \text{N}\cdot\text{mm})}{4.909\times10^6\ \text{mm}^3}} = 90.3\ \text{MPa}$
> $\delta = \dfrac{\sigma L}{E} = \dfrac{(90.3\ \text{N/mm}^2)(2500\ \text{mm})}{200\,000\ \text{N/mm}^2} = 1.13\ \text{mm}$
>
> > [!success] Answer
> > $\sigma = 90.3\ \text{MPa}$; $\delta = 1.13\ \text{mm}$.

> [!example] Worked Example 34. Falling weight on a stretching rod (Khurmi Exercise 15, p. 118)
> A 12 mm bar stretches 3 mm under a steady load of 8 kN. What stress does a 800 N weight produce if it falls 80 mm before the stretching begins? $E = 200$ GPa.
>
> **Basis.** The static test gives the bar's length: $\delta = PL/AE$.
> $A = \dfrac{\pi}{4}(12)^2 = 113.1\ \text{mm}^2$, $L = \dfrac{\delta A E}{P} = \dfrac{(3)(113.1)(200\,000)}{8000} = 8482\ \text{mm}$
> $\sigma_{st} = \dfrac{800}{113.1} = 7.074\ \text{MPa}$, $\delta_{st} = \dfrac{800(8482)}{113.1(200\,000)} = 0.300\ \text{mm}$
> $\sigma_i = 7.074\left(1 + \sqrt{1 + \dfrac{2(80)}{0.300}}\right) = 170.6\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_i = 170.6\ \text{MPa}$ (matches Khurmi).

> [!example] Worked Example 35. Impact in English units and by kinetic energy (board-style)
> (a) A 200 lb weight falls 2 in onto the collar of a steel rod ($E = 30\times10^6$ psi) 40 in long and 0.75 in in diameter. Find the maximum stress and compare with the static and sudden-load stresses. (b) A 150 lb carriage moving at 2 ft/s strikes a rigid stop connected to a 1 in diameter, 24 in long rod of the same steel. Find the stress, ignoring the extra drop.
>
> **(a)**
> $A = \dfrac{\pi}{4}(0.75)^2 = 0.4418\ \text{in}^2$, $\sigma_{st} = \dfrac{200}{0.4418} = 452.7\ \text{psi}$
> $\delta_{st} = \dfrac{WL}{AE} = \dfrac{(200)(40)}{(0.4418)(30\times10^6)} = 6.04\times10^{-4}\ \text{in}$
> $n = 1 + \sqrt{1 + 2(2)/6.04\times10^{-4}} = 82.4$
> $\sigma_i = 82.4(452.7) = 37\,308\ \text{psi}$ (sudden load, $h = 0$: $2\sigma_{st} = 905\ \text{psi}$)
>
> **(b)**
> $U = \tfrac12\dfrac{W}{g}v^2 = \tfrac12\dfrac{150}{32.2}(2)^2 = 9.317\ \text{ft}\cdot\text{lb} = 111.8\ \text{in}\cdot\text{lb}$
> $V = \dfrac{\pi}{4}(1)^2(24) = 18.85\ \text{in}^3$
> $\sigma = \sqrt{\dfrac{2EU}{V}} = \sqrt{\dfrac{2(30\times10^6)(111.8)}{18.85}} = 18\,865\ \text{psi}$
>
> > [!success] Answer
> > (a) 37,300 psi, 82 times the static stress; (b) about 18,900 psi.

---

## 13. Self-checks

> [!question]- 1. A pin joins a clevis to a rod. Does a pin of a given diameter carry the same load at the same shear stress in single and in double shear?
> > [!success]- Answer
> > No. In double shear two cross-sections resist, so the area doubles and the pin carries twice the load at the same $\tau$, or needs $1/\sqrt2 = 0.707$ of the diameter for the same load and stress. Always count the planes first.

> [!question]- 2. Why is the bearing area $d\times t$ and not $\pi d\times t$?
> > [!success]- Answer
> > The pressure acts on the curved half-surface of the hole, but its resultant, in the direction of the load, is balanced by stress over the projected rectangle $d\times t$. The average bearing stress is defined on that projection. The area $\pi d t$ is the **shear** area in punching, where the slug is cut out along its perimeter.

> [!question]- 3. A cast iron part has $\sigma_u = 180$ MPa; a steel part has $\sigma_y = 250$ MPa and $\sigma_u = 400$ MPa. On what basis is each factor of safety taken?
> > [!success]- Answer
> > Cast iron is brittle: ultimate basis, $\sigma_{all} = 180/N$. The steel is ductile with a clear yield: yield basis, $\sigma_{all} = 250/N$. Khurmi's Table 4.3 gives ultimate-basis factors (steel steady load 4), so the same steel on the ultimate basis would be $400/4 = 100$ MPa, a different and more conservative value than $250/N$ at $N$ near 2.

> [!question]- 4. A bar in uniaxial tension has $\sigma_x = 100$ MPa and $\nu = 0.3$. Is $\epsilon_y$ zero? What is the volumetric strain in terms of $E$?
> > [!success]- Answer
> > No: $\epsilon_y = \epsilon_z = -\nu\sigma_x/E = -0.3(100)/E$. The strain $\epsilon_x = 100/E$ and $\epsilon_v = \epsilon_x(1 - 2\nu) = 40/E$, positive because $\nu < 0.5$. If $\nu$ were 0.5 the volume would not change.

> [!question]- 5. Two steels have the same $E$ and yield stresses of 250 and 500 MPa. Compare their moduli of resilience and the energy to rupture.
> > [!success]- Answer
> > $u_r = \sigma_y^2/2E$, so doubling $\sigma_y$ multiplies $u_r$ by 4. Toughness depends on the whole curve: the stronger steel may have the lower elongation, so its toughness is not necessarily larger.

> [!question]- 6. A weight is dropped onto a bar. Why does a longer bar of the same area carry a lower impact stress?
> > [!success]- Answer
> > The static deflection $\delta_{st} = WL/AE$ grows with $L$, so the impact factor $1+\sqrt{1+2h/\delta_{st}}$ falls. In energy terms the same energy $U$ is spread over a larger volume, $\sigma = \sqrt{2EU/V}$. A longer, more flexible member is better against shock.

> [!question]- 7. State the practical difference between proportional limit, elastic limit and yield point.
> > [!success]- Answer
> > Proportional limit: end of the linear region. Elastic limit: no permanent set on unloading. Yield point: start of appreciable plastic strain at constant stress (mild steel) or the 0.2 percent offset stress (other metals). In practice the first two nearly coincide.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The recurring simple-stress problems fall into seven patterns. The bank mixes SI and English units about evenly (kN, MPa and GPa against lb, psi and ksi) and many answers are in mixed forms (mm for a diameter given in inches).

### Pattern 1. Size a member from load and allowable stress

**Spot it.** "Find the diameter / area / size ... allowable (safe, working) stress"; tie rod, hanger, hollow tube, cross-section shapes.

**3-Minute Steps.**
1. Convert the load to N (or lb) and the stress to N/mm$^2$ (or psi): kN x 1000, MPa = N/mm$^2$, ksi x 1000.
2. $A = P/\sigma_{all}$.
3. Round: $d = \sqrt{4A/\pi}$; square side $\sqrt{A}$; tube $A = \tfrac{\pi}{4}(D_o^2 - D_i^2)$ with the stated ratio.
4. Round **up** to a standard size when asked.

**Traps and conventions.** Net area at a hole. The stress is tensile or compressive; use the weaker allowable if two apply. Kips versus pounds. "MN/m$^2$" is MPa.

**Sanity check.** Steel at 100 MPa takes 100 N per mm$^2$; 12,000 lb at 20 ksi needs 0.6 in$^2$.

### Pattern 2. Pins, rivets, bolts and punching in shear

**Spot it.** "single / double shear", "rivet", "pin", "punch a hole", "ultimate shear strength".

**3-Minute Steps.**
1. Count the shear planes: $A = n\,\pi d^2/4$ (n = 1, 2).
2. $\tau = P/A$ or $P = A\tau_{allow}$; with a factor of safety $\tau_{allow} = \tau_u/N$.
3. Punching: $P = \pi d\,t\,\tau_u$ (use perimeter for non-circular holes).
4. Smallest punchable hole: $d = 4t\tau_u/\sigma_{c,punch}$.
5. Bearing check: $\sigma_b = P/(d\,t\,n)$ on the projected area.

**Traps and conventions.** Number of rivets sharing load; tons are 2000 lb (short) unless "metric ton"; plate thickness in bearing is the thinner plate; "bearing" stress and "bearing pressure" (relative motion) use the same arithmetic.

**Sanity check.** Double shear needs 0.707 of the single-shear diameter.

### Pattern 3. Factor of safety and allowable load

**Spot it.** "Factor of safety", "based on yield / ultimate", "working stress".

**3-Minute Steps.**
1. Identify the basis: yield for ductile, ultimate for brittle or if "ultimate" is given.
2. $\sigma_{all} = \sigma_{fail}/N$ and then Pattern 1 or 2.
3. Actual factor: $N = \sigma_{fail}/\sigma_{actual}$.
4. Shear allowable if not given: $\tau_y \approx 0.5$ to 0.6 $\sigma_y$ as stated in the problem (use only if given).

**Traps and conventions.** Do not apply a factor of safety twice. Load factor and stress factor are equal only for linear members.

**Sanity check.** $N$ for steel at steady load is 2 to 4 on yield, 4 on ultimate (Khurmi).

### Pattern 4. Axial deformation and strain

**Spot it.** "elongation", "strain", "Young's modulus", "deformation", "wire stretches".

**3-Minute Steps.**
1. $\sigma = P/A$; $\epsilon = \sigma/E$; $\delta = \epsilon L = PL/AE$.
2. Match units: N and mm with E in N/mm$^2$ (GPa x 1000); lb, in and psi.
3. If $E$ is wanted: $E = PL/(A\delta)$.

**Traps and conventions.** E in GPa versus N/mm$^2$; diameter versus radius; lateral deformation needs $\nu$ (Pattern 5). Unit deformation is strain.

**Sanity check.** Steel at 100 MPa strains $5\times10^{-4}$; a 1 m bar stretches 0.5 mm.

### Pattern 5. Poisson's ratio, G, K and volume change

**Spot it.** "Poisson's ratio", "decrease in diameter", "bulk modulus", "modulus of rigidity", "change in volume".

**3-Minute Steps.**
1. $\epsilon_{lat} = -\nu\epsilon_{long}$, $\delta_d = \nu\epsilon d$ (contraction).
2. $\epsilon_v = \epsilon(1 - 2\nu)$ for one axial stress; $\epsilon_v = \epsilon_x+\epsilon_y+\epsilon_z$ in general.
3. $G = E/2(1+\nu)$, $K = E/3(1-2\nu)$.
4. $\tau = G\gamma$ for shear strain.

**Traps and conventions.** $\nu$ (or $1/m$) is dimensionless; $\nu$ cannot exceed 0.5; Khurmi's $C$ and $N$ are $G$. Plane stress has nonzero $\epsilon_z$.

**Sanity check.** Steel: $G \approx 77$ GPa, $K \approx 167$ GPa.

### Pattern 6. Stress-strain data, yield and ductility

**Spot it.** Test data (loads and gauge lengths), "proportional limit", "percent elongation", "reduction in area", "0.2 percent offset", "modulus of resilience".

**3-Minute Steps.**
1. Stress = load / **original** area.
2. $E = \sigma_{pl}/\epsilon_{pl}$.
3. Elongation $= (L - l)/l$ (gauge length in the denominator); RA $= (A - a)/A$.
4. Offset yield: $\sigma = E(\epsilon - 0.002)$ against the data.
5. Resilience: $\sigma_y^2/2E$ per unit volume; multiply by $V$ for energy.

**Traps and conventions.** Khurmi Example 4.10 divided by the final length ([[#Appendix B. Board traps|Appendix B]]). Engineering versus true stress.

**Sanity check.** Mild steel: yield 250 MPa, ultimate 400 to 500 MPa, elongation 20 to 40 percent.

### Pattern 7. Impact and shock loads

**Spot it.** "falls through", "suddenly applied", "dropped", "shock energy", "velocity on impact".

**3-Minute Steps.**
1. Suddenly applied: $\sigma = 2W/A$.
2. Dropped weight: $\delta_{st} = WL/AE$; $n = 1 + \sqrt{1 + 2h/\delta_{st}}$; $\sigma = n\,W/A$.
3. Given energy or velocity: $U = \tfrac12 mv^2 = \sigma^2 V/2E$, so $\sigma = \sqrt{2EU/V}$.
4. Given the final extension $\delta$: $\sigma = E\delta/L$, then solve for $W$ (Example 32).

**Traps and conventions.** $h$ is the free fall before contact; if the problem says $h$ includes the stretch use $W(h)$ in place of $W(h + \delta)$. Convert ft-lb to in-lb. Mass in lb-force needs $g = 386.4$ in/s$^2$.

**Sanity check.** $n \ge 2$ always; for $h \gg \delta_{st}$, $n \approx \sqrt{2h/\delta_{st}}$.

---

## Appendix A. Formula sheet

| Quantity | Relation | Notes |
|---|---|---|
| Normal stress | $\sigma = P/A$ | A perpendicular to P |
| Shear stress | $\tau = V/A$ | single shear $A = \pi d^2/4$; double shear $A = 2\pi d^2/4$ |
| Punching | $P = \pi d\,t\,\tau_u$ | non-circular: perimeter x t |
| Smallest punched hole | $d = 4t\tau_u/\sigma_c$ | |
| Bearing stress | $\sigma_b = P/(d\,t\,n)$ | projected area |
| Bearing pressure | $p_b = P/(l\,d)$ | journal, relative motion |
| Inclined plane | $\sigma_\theta = \sigma_0\cos^2\theta$, $\tau_\theta = \tfrac{\sigma_0}{2}\sin2\theta$ | $\tau_{max} = \sigma_0/2$ at 45 degrees |
| Normal strain | $\epsilon = \delta/L$ | |
| Hooke's law | $\sigma = E\epsilon$ | |
| Elongation | $\delta = PL/AE$ | |
| Shear strain, Hooke | $\gamma = \delta_s/h$, $\tau = G\gamma$ | |
| Factor of safety | $N = \sigma_{fail}/\sigma_{all}$ | yield (ductile), ultimate (brittle) |
| Elongation, RA | $\dfrac{L-l}{l}$, $\dfrac{A-a}{A}$ | percent x 100 |
| Offset yield | $\sigma = E(\epsilon - 0.002)$ | |
| Strain energy | $U = \sigma^2V/2E$ | resilience |
| Modulus of resilience | $u_r = \sigma_y^2/2E$ | |
| Shear strain energy | $u = \tau^2/2G$ | per unit volume |
| Poisson's ratio | $\nu = -\epsilon_{lat}/\epsilon_{long}$ | |
| Volumetric strain | $\epsilon_v = \epsilon_x+\epsilon_y+\epsilon_z$; $\epsilon(1-2\nu)$ axial | |
| Bulk modulus | $K = \sigma/\epsilon_v = E/3(1-2\nu)$ | |
| Shear modulus | $G = E/2(1+\nu)$ | |
| Inverse relations | $E = 9KG/(3K+G)$, $\nu = (3K-2G)/2(3K+G)$ | |
| Generalized Hooke | $\epsilon_x = [\sigma_x - \nu(\sigma_y+\sigma_z)]/E$ | cyclic in x, y, z |
| Thermal | $\delta_T = \alpha L\Delta T$; $\sigma = E\alpha\Delta T$ | restrained |
| Impact stress | $\sigma_i = \dfrac{W}{A}\left(1+\sqrt{1+\dfrac{2hAE}{WL}}\right)$ | sudden: $h = 0$, $\sigma = 2W/A$ |
| Impact by energy | $\sigma = \sqrt{2EU/V}$ | |

Symbols: $P$ load (N, lb); $A$ area (mm$^2$, in$^2$); $E$, $G$, $K$ moduli (GPa, psi); $\nu$ Poisson's ratio; $\alpha$ per $^\circ$C; $N$ factor of safety.

## Appendix B. Board traps

1. **Count the shear planes.** Double shear doubles the area; lap joints are single shear, double-cover butt joints double shear.
2. **Bearing area is $d\,t$**, shear area in punching is $\pi d\,t$. They are different areas.
3. **MPa = N/mm$^2$ = MN/m$^2$; GPa = kN/mm$^2$.** Mixing N with m$^2$ gives answers off by $10^6$.
4. **ksi versus psi; kip versus lb.** 1 kip = 1000 lb; 1 ksi = 1000 psi. Tons are normally 2000 lb.
5. **Yield basis for ductile, ultimate basis for brittle.** Khurmi's Table 4.3 is on the ultimate basis.
6. **Hooke's law holds to the proportional limit.** Khurmi's objective question marks "elastic limit" correct; flagged in a footnote.
7. **Percent elongation divides by the original gauge length**, not the final length (Khurmi Example 4.10 prints the wrong division).
8. **Engineering stress uses the original area**; the rupture stress is below the ultimate stress on that basis.
9. **Poisson's ratio cannot exceed 0.5**; a quoted 0.57 is impossible. $\nu = 1/m$ in Khurmi.
10. **Plane stress still has $\epsilon_z$**; plane strain still has $\sigma_z$.
11. **Suddenly applied load: stress doubles, energy quadruples.** Not the same as "dropped from a height".
12. **Impact: $h$ plus $\delta$.** Use $W(h+\delta)$ unless the problem states otherwise.
13. **Modulus of resilience at the proportional or yield limit**, not at rupture; toughness is the full area.
14. **$G$, $C$ and $N$ all denote the shear modulus** (Khurmi uses $C$; the board often $G$).
15. **Thermal stress does not depend on length**; free expansion does.

## Appendix C. Source index

| Source | Pages | Used in |
|---|---|---|
| Khurmi and Gupta, *Machine Design*, Ch. 4 | pp. 87-88 | Sec. 1 (load, stress, strain) |
| | pp. 88-90 | Secs. 1, 2 (Hooke, Table 4.1, Examples 4.1, 4.2) |
| | pp. 91-93 | Examples 4.3, 4.4, 4.5 (Secs. 1, 2) |
| | pp. 93-95 | Sec. 3 (shear, punching, Table 4.2, Examples 4.6, 4.7) |
| | pp. 96-97 | Sec. 4 (bearing, Examples 4.8, 4.9) |
| | pp. 97-101 | Sec. 7 (stress-strain diagram, Example 4.10) |
| | pp. 101-102 | Sec. 6 (working stress, factor of safety, Table 4.3) |
| | pp. 102-105, 107-110 | composite bars and thermal examples: in [[Axial Loading]] |
| | pp. 106-107 | Sec. 11 (thermal stress, Example 4.13) |
| | pp. 111-113 | Secs. 9, 10 (Poisson, volumetric strain, K, G, Examples 4.16, 4.17) |
| | pp. 113-116 | Sec. 12 and Sec. 8 (impact, resilience, Examples 4.18, 4.19) |
| | pp. 116-119 | Exercises 8, 10, 14, 15; objective questions |
| Hibbeler, *Mechanics of Materials* | Ch. 1, 3 (and the strain-transformation chapter) | Sec. 5 (inclined plane), 7.3 (offset), 8 (toughness), 10.3 (generalized Hooke), tear-out note |

Hibbeler is cited by chapter; page numbers were not checked against a copy. Khurmi page numbers are the printed numbers in the running heads.

[^hooke-limit]: Khurmi's text says Hooke's law holds up to the **proportional limit** (p. 98) but also states in the introduction to Hooke's law that it holds "within elastic limit" (p. 89), and marks "elastic limit" as the answer to the objective question on where Hooke's law holds (p. 118, answer 1(b)). Strictly, the linear relation ends at the proportional limit; since the two limits are close, the board treats them as equal.
[^ex46-pi]: Khurmi prints 942.6 mm$^2$ and 329.91 kN, using $\pi \approx 3.142$; with $\pi$ exact the area is 942.48 mm$^2$ and the force 329.87 kN. *(Khurmi p. 95)*
[^al-yield]: Khurmi's objective question 8 gives "yield stress" as the design basis for aluminium (answer (a)). Aluminium has no sharp yield point, so the stress used is the 0.2 percent offset yield strength. *(Khurmi p. 119; Hibbeler, Ch. 3)*
[^ex410-elong]: Khurmi Example 4.10 computes percent elongation as $(80-60)/80 = 25\%$, dividing by the final length. His own definition (p. 99) and the standard one divide by the original gauge length: $(80-60)/60 = 33.3\%$. *(Khurmi p. 101)*
[^ex417-round]: Khurmi rounds the strain to $2.8\times10^{-3}$ and prints 3024 mm$^3$; with the exact strain $2.778\times10^{-3}$ the result is 3000 mm$^3$. *(Khurmi p. 113)*
[^sudden-energy]: With $h = 0$ the stress is $2W/A$ and the extension is twice the static extension, so the strain energy at maximum extension is four times the energy that would be stored if the same weight were applied gradually. The energy balance holds: the work $W(2\delta_{st})$ equals the strain energy $\tfrac12(2W)(2\delta_{st})$. *(Khurmi p. 114)*
