---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Design stress, factor of safety & fatigue"
subtopic:
  - Simple stresses
  - Elastic constants
  - Thermal and impact stress
  - Torsion and bending
  - Fatigue and cyclic stress
  - Engineering materials
  - Static failure theories and fracture mechanics
concepts:
  - normal, shear and bearing stress
  - factor of safety and working stress
  - Poisson's ratio, E, G and K
  - impact factor
  - modulus of resilience
  - shafts in series and parallel
  - mean and alternating stress
  - SAE/AISI steel designation
  - Tresca (maximum shear stress) and von Mises (distortion energy) theories
  - Rankine (maximum normal stress) and Coulomb-Mohr brittle theories
  - linear elastic fracture mechanics (stress intensity factor and critical crack length)
sources:
  - "Mallare, Lesson 01 Introduction to Machine Design v1.5, slides 1-53"
  - "Mallare, Lesson 01 Lecture Notes Examples, Problems 1-5"
  - "Budynas & Nisbett, Shigley's Mechanical Engineering Design (11th ed.), Ch. 5 Failures Resulting from Static Loading, cited by chapter"
  - "Khurmi & Gupta, A Textbook of Machine Design, Ch. 5 Theories of Failure, cited by chapter"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Stress and Strain Transformation]]"
  - "[[Engineering Materials and Corrosion]]"
---
# Introduction to Machine Design

> [!abstract] Overview
> - **Sections 1 to 3** rebuild the strength-of-materials base the rest of the course stands on: the kinds of stress, the elastic constants and how they are linked, and the stress-strain diagram with the factor of safety.
> - **Sections 4 and 5** cover the loadings that are not simple static ones: restrained thermal expansion, impact, and stored strain energy.
> - **Sections 6 and 7** give the torsion and bending formulas that Lesson 03 (shafts) uses directly, including shafts in series and in parallel.
> - **Section 8** treats fatigue: the endurance limit and how a cyclic stress is split into a mean and an alternating part.
> - **Section 9** is the materials survey: ferrous metals and the SAE/AISI numbering, heat treatment, non-ferrous metals, polymers, composites and ceramics.
> - **Section 10** works all five lecture problems in full.
> - **Lecture additions** cover static failure theories for ductile and brittle materials (Tresca, von Mises, Rankine, Coulomb-Mohr, Saint-Venant), linear elastic fracture mechanics (Mode I stress intensity and critical crack length), and Worked Examples 6 to 9.
> - **Board-Exam Solving Guide (Under 3 Minutes)** maps the six recurring board problem setups to fast calculator sequences.

**Sources.** Mallare, *Introduction to Machine Design* v1.5, 53 slides, cited as *(Mallare L01, slide n)*; the lecture-notes example file, cited as *(Mallare L01 Examples, Problem n)*.

**How to read this pack.** Sections 1 to 8 are definitions and formulas, each followed by the reason it holds. Section 9 is descriptive and is tested as terms. Section 10 is calculation; every problem there uses only what Sections 1 to 8 set up.

**Assumed background.** Statics (free-body diagrams) and Mechanics of Deformable Bodies. The related question-bank note is [[Design stress, factor of safety & fatigue]].

## 1. Stress

### 1.1 What stress is

> [!info] Stress
> **Stress** is the internal resistance, per unit area, that a material offers against deformation when an external load acts on it.
>
> Formula: $\sigma = \dfrac{F}{A}$
>
> Units: Pa (N/m²) in SI, with MPa = N/mm² the working unit; psi in English units.
>
> *(Mallare L01, slide 6)*

**Stress and pressure have the same units but are not the same thing.** Pressure is an external load spread over a surface. Stress is the internal reaction of the material to whatever loads act on it. *(Mallare L01, slide 6)*

The useful working identity is **1 MPa = 1 N/mm²**. With forces in newtons and dimensions in millimetres, every stress comes out directly in MPa.

> [!tip] Quick fact
> Stress and pressure have the same units but are different things: pressure is an external load on a surface, stress is the material's internal reaction.

### 1.2 Classification

| Group | Kind | Force direction relative to the resisting area |
|---|---|---|
| **Direct (simple) stress** | **Tensile** (normal) | Perpendicular, pulling the part apart |
| | **Compressive** (normal) | Perpendicular, pushing the part together |
| | **Shear** | Parallel, sliding one layer over the next |
| **Indirect stress** | **Torsional** | Twisting moment about the axis; produces shear |
| | **Bending** | Moment about a transverse axis; produces tension on one side and compression on the other |
| **Combined stress** | | Two or more of the above acting together |

*(Mallare L01, slides 7 and 8)*

![[14.1-04-classification-of-stress.png|440]]
*Classification of stress: direct (simple) stress, indirect stress and combined stress. Slide 8.*

> [!info] Normal stress
> **Normal stress** acts when the force is perpendicular to the cross-section. It is **tensile** when the force stretches the part and **compressive** when the force shortens it.
>
> Formula: $\sigma = \dfrac{F}{A}$, with $A$ the cross-sectional area perpendicular to the force.
>
> *(Mallare L01, slides 6 and 7)*

> [!info] Shear stress
> **Shear stress** acts when the force is parallel to the resisting area, so that layers of the material tend to slide past one another.
>
> Formula: $\tau = \dfrac{V}{A}$, with $V$ the shear force and $A$ the area parallel to it.
>
> Example: a pin in single shear carries the load on one cross-section, $A = \tfrac{\pi}{4}d^2$; in double shear on two, $A = 2\cdot\tfrac{\pi}{4}d^2$.
>
> *(Mallare L01, slide 7)*

![[14.1-03-compressive-tensile-shear-forces.png|320]]
*Compressive force, tensile force and shear force on a member. Slide 7.*

**Materials do not resist the three equally.** Concrete and cast iron are strong in compression and weak in tension; steel carries both well. This is why the kind of stress has to be identified before a material is chosen. *(Mallare L01, slide 7)*

> [!tip] Quick fact
> Single shear: one section, $A = \tfrac{\pi}{4}d^2$. Double shear (a pin through a clevis): two sections, so the stress is halved.
> Concrete and cast iron are strong in compression and weak in tension; steel carries both well.

### 1.3 Bearing stress

> [!info] Bearing stress
> **Bearing stress** is the localized compressive stress at the contact surface between two parts, such as a bolt against the wall of its hole.
>
> It is compressive, but it is computed on the **projected contact area**, not on the cross-section of either part.
>
> Formula: $\sigma_b = \dfrac{P}{A_b} = \dfrac{P}{d\,t}$, with $d$ the fastener diameter and $t$ the plate thickness.
>
> Example: 30 kN on a 20 mm bolt through a 12 mm plate gives $\sigma_b = 30\,000/(20 \times 12) = 125\ \text{MPa}$.
>
> *(Mallare L01, slides 10 and 11)*

![[14.1-07-bearing-stress-lap-joint.png|420]]
*Bearing stress in a pinned lap joint: the projected area A_b = d × t of the hole carries P_b. Slide 10.*

![[14.1-08-bearing-stress-pin-and-plate.png|420]]
*Pin bearing on the plate: the contact area is the projected rectangle d × t. Slide 10.*

The true contact is a half cylinder with a pressure that varies around it. Using the rectangle $d \times t$ replaces that distribution with one average value, which is the value design codes and board problems use. **Excessive bearing stress elongates the hole** into an oval slot. *(Mallare L01, slide 10)*

> [!note] One joint, three different areas
> The same bolt load $P$ gives three different stresses because three different areas resist it: **shear** on the bolt cross-section $\tfrac{\pi}{4}d^2$, **bearing** on the projected area $d\,t$, and **tension** on the net plate section. Naming the area first prevents most errors in this lesson.

> [!tip] Quick fact
> Bearing area is the projected rectangle $d\,t$, not half the cylinder surface.

## 2. Strain and the elastic constants

### 2.1 Hooke's law, Young's modulus and the shear modulus

> [!info] Hooke's law
> **Hooke's law** states that, within the elastic limit, stress is directly proportional to the strain it produces.
>
> Formulas: $\sigma = E\,\varepsilon$ for normal stress; $\tau = G\,\gamma$ for shear stress.
>
> *(Mallare L01, slide 9)*

> [!info] Young's modulus
> **Young's modulus** $E$, the modulus of elasticity, is the ratio of normal stress to linear strain. It measures **stiffness**: the resistance to stretching.
>
> Units: GPa. Steel is about 200 GPa.
>
> *(Mallare L01, slide 9)*

![[14.1-05-hookes-law-elastic-region.png|420]]
*Elastic region of the stress-strain curve: its slope is Young's modulus E. Slide 9.*

> [!info] Shear modulus
> **Shear modulus** $G$, the modulus of rigidity, is the ratio of shear stress to shear strain. It measures resistance to shearing distortion, and it is the modulus that governs twist in shafts.
>
> Units: GPa. Steel is about 80 GPa.
>
> *(Mallare L01, slide 9)*

![[14.1-06-shear-modulus-block.png|380]]
*Shear deformation of a block: shear stress over shear strain gives the shear modulus G. Slide 9.*

**Stiffness is not strength.** A higher modulus means less deformation for the same stress; it says nothing about the stress at which the part fails. All steels, weak or strong, have nearly the same $E$.

> [!tip] Quick fact
> Stiffness is not strength. All steels, weak or strong, have nearly the same $E$.

### 2.2 Linear strain, lateral strain and Poisson's ratio

> [!info] Linear strain
> **Linear strain** is the change in length divided by the original length under an axial load.
>
> Formula: $\varepsilon = \dfrac{\Delta L}{L}$
>
> Units: none (mm/mm).
>
> *(Mallare L01, slide 15)*

Combining $\sigma = F/A$, $\varepsilon = \Delta L / L$ and $\sigma = E\varepsilon$ gives the axial deformation formula used throughout the course:

$$\delta = \frac{F\,L}{A\,E}$$

> [!info] Poisson's ratio
> **Poisson's ratio** $\nu$ is the ratio of lateral strain to linear strain. A bar that is stretched gets thinner; a bar that is compressed gets thicker.
>
> Formula: $\nu = -\dfrac{\varepsilon_{\text{lateral}}}{\varepsilon_{\text{linear}}}$
>
> The negative sign makes $\nu$ positive, because the two strains always have opposite signs.
>
> Typical values: **0.25 to 0.35** for engineering metals; steel is about 0.30.
>
> *(Mallare L01, slide 15)*

![[14.1-11-poissons-ratio.png|320]]
*A bar stretched along its length gets thinner: Poisson's ratio is lateral strain over longitudinal strain. Slide 15.*

> [!tip] Quick fact
> Poisson's ratio is 0.25 to 0.35 for engineering metals; steel is about 0.30.
> It relates strains, not stresses: the change in diameter is $\nu\varepsilon d$, not $\nu\varepsilon L$.

### 2.3 Volumetric strain and bulk modulus

> [!info] Bulk modulus
> **Bulk modulus** $K$ is the resistance of a material to uniform compression: the direct (hydrostatic) stress divided by the volumetric strain $\varepsilon_v = \Delta V / V$.
>
> Formula: $K = \dfrac{\sigma}{\varepsilon_v} = \dfrac{-p}{\Delta V / V}$
>
> A high $K$ means a nearly incompressible material. Unlike $E$, the bulk modulus also applies to **liquids**, which is why hydraulic fluid is modelled as incompressible.
>
> *(Mallare L01, slide 16)*

![[14.1-12-bulk-modulus-cube.png|300]]
*Cube under equal stress σ on all faces (hydrostatic): the bulk modulus links that stress to the volume change. Slide 16.*

### 2.4 Relations among E, G, K and ν

For an isotropic material only two of the four constants are independent. *(Mallare L01, slide 17)*

| Relation | Links |
|---|---|
| $E = 2G(1 + \nu)$ | tension and shear |
| $E = 3K(1 - 2\nu)$ | tension and volume change |
| $E = \dfrac{9KG}{3K + G}$ | $E$, $K$, $G$ directly, without $\nu$ |

**Knowing any two constants gives the other two.** Worked Example 3 uses the third relation to get $E$, then the first to get $\nu$.

![[14.1-13-four-elastic-constants.png|440]]
*Young's modulus, shear modulus, bulk modulus and Poisson's ratio: the deformation each one describes. Slide 17.*

A quick check on the second relation: as $\nu \to 0.5$ the factor $(1 - 2\nu) \to 0$, so $K \to \infty$. A material with $\nu = 0.5$ does not change volume; rubber is close to this.

> [!tip] Quick fact
> Any two elastic constants give the other two: $E = 2G(1+\nu) = 3K(1-2\nu)$.

## 3. The stress-strain diagram and the factor of safety

### 3.1 Reading the diagram

The diagram is the record of a standard tensile test: stress plotted against strain as a specimen is pulled to fracture. *(Mallare L01, slide 12)*

![[14.1-01-stress-strain-diagram-mild-steel.png|520]]
*Stress-strain diagram for mild steel, schematic. The points follow the labelling of slide 12.*

| Point | Name | Meaning |
|---|---|---|
| P | **Proportional limit** | End of the straight line; Hooke's law holds up to here |
| E | **Elastic limit** | Largest stress that leaves no permanent deformation on unloading |
| Y | **Yield point**, $\sigma_y$ | The material begins to deform permanently (plastically) |
| U | **Ultimate tensile strength**, $\sigma_{\text{uts}}$ | Maximum stress the material can carry; necking starts here |
| R | **Rupture strength** | Stress at fracture |

The slope of the straight portion is Young's modulus.

> [!tip] Quick fact
> The slope of the straight portion is Young's modulus. Necking starts at the ultimate tensile strength.

### 3.2 Factor of safety and working stress

> [!info] Working stress
> **Working stress** $\sigma_w$, also called the allowable or design stress, is the maximum stress a part is designed to carry in actual operation.
>
> *(Mallare L01, slide 13)*

> [!info] Factor of safety
> **Factor of safety** $N$ is the ratio of the material's failure stress to the working stress.
>
> Formula: $N = \dfrac{\sigma_y}{\sigma_w}$ for ductile materials under static load, where failure means yielding. For brittle materials, which have no yield point, the ultimate strength takes the place of $\sigma_y$.
>
> Example: a steel with $\sigma_y = 250\ \text{MPa}$ and $N = 2.5$ has $\sigma_w = 250/2.5 = 100\ \text{MPa}$.
>
> *(Mallare L01, slide 13)*

**The factor of safety covers what the calculation cannot know:** material defects, shock loads that were not predicted, and uncertainty in the analysis itself. Its size follows the consequence of failure and the cost of weight. The lecture's two examples are aerospace parts at about **1.5**, where weight is critical and loads and materials are tightly controlled, and elevators at **10 or more**, where human life depends on the part. *(Mallare L01, slide 13)*

> [!tip] Quick fact
> Factor of safety is based on yield for ductile materials and on ultimate strength for brittle ones, which have no yield point.

## 4. Thermal expansion and thermal stress

> [!info] Thermal deformation
> **Thermal deformation** is the change in length of a part caused by a temperature change.
>
> Formula: $\delta_T = \alpha\,L\,\Delta T$, with $\alpha$ the coefficient of thermal expansion.
>
> Units: $\alpha$ in 1/°C; $\delta_T$ in the units of $L$.
>
> *(Mallare L01, slide 14)*

> [!info] Thermal stress
> **Thermal stress** is the stress produced when thermal expansion or contraction is prevented.
>
> Formula, **fully restrained** part: $\sigma_{\text{thermal}} = E\,\alpha\,\Delta T$
>
> Example: a steel bar ($E = 200\ \text{GPa}$, $\alpha = 11.7 \times 10^{-6}$/°C) held rigidly and heated 40 °C: $\sigma = 200\,000 \times 11.7 \times 10^{-6} \times 40 = 93.6\ \text{MPa}$, compressive.
>
> *(Mallare L01, slide 14)*

![[14.1-10-pipe-expansion-bellows.png|300]]
*Bellows expansion joint: it lets a pipe grow with temperature so that no thermal stress builds up. Slide 14.*

**A part that is free to expand has no thermal stress.** Stress appears only for the portion of the expansion that the supports block. The formula follows from that idea: the wall must push the bar back by the blocked amount $\delta$, and the stress needed to shorten a bar by $\delta$ is $E\,\delta/L$. With full restraint $\delta = \alpha L \Delta T$, so $L$ cancels and $\sigma = E\alpha\Delta T$.

**Partial restraint** (a gap, or a yielding support) is handled the same way, with only the blocked deformation:

$$\sigma = \frac{E\,(\alpha L \Delta T - \text{gap})}{L}$$

This is the method of Worked Example 2. Expansion loops in long pipelines and expansion joints in bridges exist to keep the blocked deformation at zero. *(Mallare L01, slide 14)*

> [!tip] Quick fact
> A bar free to expand has no thermal stress at any temperature. With a gap, subtract the gap first.
> With full restraint the thermal stress does not depend on the length; with a gap it does.

## 5. Impact stress, strain energy and resilience

### 5.1 Impact stress

> [!info] Impact stress
> **Impact stress** is the magnified stress produced when a moving load strikes a part, because the kinetic energy of the load has to be absorbed as strain energy.
>
> Formula: $\sigma' = \sigma_{st}\left(1 + \sqrt{1 + \dfrac{2h}{\delta_{st}}}\right)$
>
> $\sigma_{st}$ is the stress the same weight would cause if applied gradually, $\delta_{st}$ the corresponding static deflection, and $h$ the height of fall.
>
> *(Mallare L01, slides 18 and 19)*

![[14.1-14-impact-on-collar.png|300]]
*Weight W dropped through h onto a collar at the end of a bar of length l, stretching it by δl. Slide 19.*

The setting of slide 19 is a vertical bar of length $L$ fixed at the top with a collar at the bottom; a weight $W$ falls through $h$ onto the collar and stretches the bar by $\delta_i$. Equating the work done by the weight, $W(h + \delta_i)$, to the strain energy stored in the bar, $\tfrac{1}{2}P\,\delta_i$, and solving the resulting quadratic gives the formula above. Here $\sigma_{st} = W/A$ and $\delta_{st} = WL/(AE)$.

The bracketed term is the **impact factor**. Two results follow from it:

- **Suddenly applied load, $h = 0$:** the factor is $1 + \sqrt{1} = 2$. A load applied instantly, with no drop at all, produces **twice** the stress of the same load applied gradually. *(Mallare L01, slide 18)*
- **A stiffer bar suffers more.** A small $\delta_{st}$ makes $2h/\delta_{st}$ large. Parts meant to take impact are therefore made flexible, so that they absorb the energy over a larger deflection.

> [!tip] Quick fact
> A suddenly applied load ($h = 0$) produces twice the stress of the same load applied gradually.

### 5.2 Strain energy and resilience

> [!info] Strain energy
> **Strain energy** $U$ is the energy stored in a material when it is deformed. For a bar loaded gradually within the elastic range, $U = \tfrac{1}{2}P\,\delta$, or per unit volume $u = \dfrac{\sigma^2}{2E}$.
>
> *(Mallare L01, slide 20)*

> [!info] Resilience
> **Resilience** is the capacity of a material to absorb energy when deformed elastically and to release it on unloading.
>
> *(Mallare L01, slide 20)*

> [!info] Modulus of resilience
> **Modulus of resilience** $U_r$ is the largest strain energy per unit volume that a material can absorb without permanent deformation.
>
> Formula: $U_r = \dfrac{\sigma_y^2}{2E}$
>
> Units: MPa = MJ/m³.
>
> Example: $\sigma_y = 350\ \text{MPa}$, $E = 200\ \text{GPa}$: $U_r = 350^2 / (2 \times 200\,000) = 0.306\ \text{MJ/m}^3$.
>
> *(Mallare L01, slide 20)*

![[14.1-15-toughness-and-resilience.png|400]]
*Toughness is the whole area under the stress-strain curve; resilience is the area of the elastic part only. Slide 20.*

$U_r$ is the area under the straight part of the stress-strain diagram, up to yield. **Toughness** is the area under the whole curve, up to fracture. A high modulus of resilience needs a **high yield strength and a low modulus of elasticity**, which is the specification for spring materials. *(Mallare L01, slide 20)*

> [!tip] Quick fact
> Resilience is energy to yield; toughness is energy to fracture.

## 6. Torsion

### 6.1 Shear stress and angle of twist

> [!info] Torsion formula
> **Torsion** is the twisting of a member under a torque about its own axis. The shear stress is zero at the centre and largest at the outer surface.
>
> Formula: $\tau_{max} = \dfrac{T\,r}{J}$, with $T$ the torque, $r$ the outer radius and $J$ the polar moment of inertia.
>
> *(Mallare L01, slide 21)*

![[14.1-16-torsion-shear-element.png|400]]
*Shaft under torque T, a surface element in pure shear, and the shear stress growing linearly to τ_max at the surface. Slide 21.*

| Section | $J$ | $\tau_{max}$ |
|---|---|---|
| Solid, diameter $d$ | $\dfrac{\pi d^4}{32}$ | $\dfrac{16\,T}{\pi d^3}$ |
| Hollow, $d_o$ and $d_i$ | $\dfrac{\pi (d_o^4 - d_i^4)}{32}$ | $\dfrac{16\,T\,d_o}{\pi (d_o^4 - d_i^4)}$ |

> [!info] Angle of twist
> **Angle of twist** $\theta$ is the rotation of one end of a shaft relative to the other.
>
> Formula: $\theta = \dfrac{T\,L}{J\,G}$
>
> Units: radians. Multiply by $180/\pi$ for degrees.
>
> Example: 500 N·m on a solid 40 mm steel shaft 1.5 m long, $G = 80\ \text{GPa}$: $J = \pi(40)^4/32 = 251\,327\ \text{mm}^4$; $\theta = \dfrac{(500\,000)(1500)}{(251\,327)(80\,000)} = 0.0373\ \text{rad} = 2.14^\circ$.
>
> *(Mallare L01, slide 21)*

![[14.1-17-twisted-shaft-stress.png|360]]
*Shear stress on a twisted shaft: zero at the centre, highest at the surface. Slide 21.*

**Hollow shafts use material efficiently.** Because the stress grows with radius, the material near the centre of a solid shaft carries little of the torque. A 50 mm shaft bored to 30 mm keeps 87 % of its $J$ with only 64 % of the material. *(Mallare L01, slide 21)*

> [!tip] Quick fact
> Angle of twist comes out in radians. A 50 mm shaft bored to 30 mm keeps 87 % of its $J$ with 64 % of the material.

### 6.2 Shafts in series and in parallel

| | **Series** (end to end) | **Parallel** (twisting together) |
|---|---|---|
| Torque | Same in every section: $T = T_1 = T_2$ | Shared: $T = T_1 + T_2$ |
| Angle of twist | Adds: $\theta = \theta_1 + \theta_2 = \dfrac{T_1 L_1}{J_1 G_1} + \dfrac{T_2 L_2}{J_2 G_2}$ | Same: $\theta_1 = \theta_2$ |
| Typical case | Stepped shaft | Rod inside a sleeve; shaft fixed at both ends |

*(Mallare L01, slide 22)*

![[14.1-18-shafts-in-series.png|420]]
*Two shafts in series between a free end and a fixed end: the same torque passes through both, and the twists add. Slide 22.*

For shafts in parallel of the same length, $\theta_1 = \theta_2$ gives

$$\frac{T_1}{T_2} = \frac{J_1 G_1}{J_2 G_2}$$

so **each member takes torque in proportion to its torsional stiffness $JG$**. The stiffer member carries more of the load. Worked Example 4 uses this.

> [!tip] Quick fact
> Series: the same torque in every section, and the twists add.
> Parallel: the same twist, and the torque is shared in proportion to $JG$, not equally and not by area.

## 7. Bending stress in straight beams

> [!info] Flexure formula
> **Bending stress** is the normal stress produced by a bending moment: tension on one side of the beam, compression on the other.
>
> Formula: $\sigma_b = \dfrac{M\,c}{I}$, with $M$ the bending moment, $c$ the distance from the neutral axis to the outermost fibre, and $I$ the area moment of inertia about the neutral axis.
>
> For a solid round section, $I = \dfrac{\pi d^4}{64}$ and $c = d/2$, so $\sigma_b = \dfrac{32\,M}{\pi d^3}$.
>
> Example: $M = 2\ \text{kN·m}$ on a 40 mm round bar: $\sigma_b = 32(2 \times 10^6)/(\pi \times 40^3) = 318\ \text{MPa}$.
>
> *(Mallare L01, slide 23)*

> [!info] Neutral axis
> **Neutral axis** is the line through the centroid of the cross-section along which the bending stress is zero; the fibres there are neither stretched nor compressed.
>
> *(Mallare L01, slide 23)*

![[14.1-19-bending-stress-in-beam.png|420]]
*Bending stress in a beam: compression on one side, tension on the other, zero at the neutral axis. Slide 23.*

The stress varies linearly from zero at the neutral axis to its maximum at the outer fibre. **Material far from the neutral axis does the most work**, which is why an I-beam puts most of its steel in the flanges. *(Mallare L01, slide 23)*

Note the parallel with torsion: $\tau = Tr/J$ and $\sigma = Mc/I$ have the same form, and for a round section $J = 2I$.

> [!tip] Quick fact
> Bending stress is zero at the neutral axis and largest at the outer fibre. Solid round bar: $\sigma_b = 32M/(\pi d^3)$; for a round section $J = 2I$.

## 8. Fatigue and cyclic stress

### 8.1 Fatigue failure and the endurance limit

> [!info] Fatigue failure
> **Fatigue failure** is a sudden, brittle-looking fracture under repeated or cyclic loading, at a maximum stress that can be **below the yield strength**.
>
> Mechanism: microscopic imperfections become small cracks; each load cycle extends them until the remaining section breaks.
>
> *(Mallare L01, slides 24 and 32)*

> [!info] Fatigue strength
> **Fatigue strength** is the maximum stress a material can endure for a **specified number of cycles** without failing.
>
> *(Mallare L01, slide 32)*

> [!info] Endurance limit
> **Endurance limit** $S_e$ is the stress level below which a material can withstand an **unlimited number of cycles** without failing. In testing it is taken at $10^6$ to $10^7$ cycles.
>
> *(Mallare L01, slides 24 and 32)*

![[14.1-25-s-n-curve-steel-aluminium.png|420]]
*S-N curves: the steel curve flattens at the endurance limit; the aluminium curve has none. Slide 32.*

| Material group | Endurance limit |
|---|---|
| **Ferrous metals** (steel, iron) | **Have a distinct endurance limit**: the S-N curve becomes horizontal |
| **Non-ferrous metals** (aluminium, copper) | **No true endurance limit**: fatigue strength keeps falling as cycles increase |

*(Mallare L01, slide 24)*

![[14.1-20-s-n-curves-materials.png|440]]
*S-N curves: steel levels off at the endurance limit; aluminium keeps falling; fibre-reinforced plastic shown for comparison. Slide 24.*

The second row has a design consequence: an aluminium part under cyclic load has a finite life at any stress, so it is designed for a stated number of cycles. *(Mallare L01, slide 37)*

> [!tip] Quick fact
> The endurance limit is taken at $10^6$ to $10^7$ cycles in testing.
> It belongs to ferrous metals; aluminium and copper have a fatigue strength at a stated life only.

### 8.2 Describing a cyclic stress

Any cyclic stress between $\sigma_{max}$ and $\sigma_{min}$ is described by two numbers. *(Mallare L01, slide 25)*

| Quantity | Formula |
|---|---|
| **Mean stress** | $\sigma_m = \dfrac{\sigma_{max} + \sigma_{min}}{2}$ |
| **Alternating stress** (amplitude) | $\sigma_a = \dfrac{\sigma_{max} - \sigma_{min}}{2}$ |

Tension is positive and compression negative.

| Type of cycle | $\sigma_{max}$, $\sigma_{min}$ | $\sigma_m$ | $\sigma_a$ |
|---|---|---|---|
| **Completely reversed** | $+S$, $-S$ | 0 | $S$ |
| **Repeated** | $+S$, 0 | $S/2$ | $S/2$ |
| **Fluctuating** | any, unequal | not 0 | less than $\sigma_{max}$ |

![[14.1-21-fluctuating-stress-types.png|480]]
*Kinds of cyclic stress against time: reversed, repeated and fluctuating, with mean and alternating parts. Slide 25.*

**A loaded rotating shaft is the standard case of completely reversed stress.** The load direction is fixed while the shaft turns, so each fibre passes from the tension side to the compression side and back once per revolution. *(Mallare L01, slide 25)*

> [!tip] Quick fact
> A loaded rotating shaft is the standard case of completely reversed stress.

## 9. Engineering materials

### 9.1 Selecting a material

Every selection balances three things: **performance** (strength, fatigue limit, corrosion resistance), **cost** (against budget and production volume), and **manufacturability** (how readily the material can be machined, cast, forged or welded). *(Mallare L01, slide 26)*

![[14.1-22-material-and-process-records.png|400]]
*Materials and processes classified kingdom, family, class, member, with the attributes recorded for each. Slide 26.*

### 9.2 Hardness, toughness and strength

| Property | Meaning | Measured by | Needed for |
|---|---|---|---|
| **Strength** | Withstands load without failing | Tensile test (yield, UTS) | Load-carrying parts |
| **Hardness** | Resists localized surface deformation: indentation, scratching, abrasion | Rockwell, Brinell, Vickers | Wear surfaces: bearings, gear teeth |
| **Toughness** | Absorbs energy and deforms plastically before fracturing | Charpy and Izod impact tests | Impact and shock loads |

*(Mallare L01, slide 31)*

![[14.1-24-strength-hardness-toughness.png|420]]
*Strength resists force, hardness resists surface indentation, toughness absorbs energy, with the test for each. Slide 31.*

**Hardness and toughness trade against each other.** Raising the hardness of a metal almost always lowers its toughness. **Case hardening** answers this by producing a hard, wear-resistant surface over a tough core. *(Mallare L01, slide 31)*

> [!tip] Quick fact
> Hardness resists indentation; toughness absorbs energy. Raising hardness almost always lowers toughness, and case hardening gives a hard surface over a tough core.

### 9.3 Ferrous metals

**Carbon is the main modifier of iron.** Pure iron is too soft for machine parts. As carbon content rises, **hardness and tensile strength rise and ductility and weldability fall**. *(Mallare L01, slides 27 and 33)*

| Class | Carbon content | Character | Typical use |
|---|---|---|---|
| **Low-carbon (mild) steel** | below about 0.3 % | Ductile, easily welded and machined | General fabrication, brackets, structural panels |
| **Medium-carbon steel** | about 0.3 to 0.6 % | Stronger, responds to heat treatment | Shafts, axles, gears |
| **High-carbon and tool steel** | 0.6 to 1.5 % | Very hard and wear-resistant, brittle | Cutting tools, springs, high-strength wire |
| **Cast iron** | above 2 % (2 to 4 %) | Carbon forms graphite flakes; brittle in tension, strong in compression, castable, damps vibration | Machine bases, engine blocks |

*(Mallare L01, slides 27 and 33)*[^carbon-ranges]

![[14.1-26-plain-carbon-steel-classes.png|440]]
*Plain carbon steel by carbon content: low, medium and high carbon, with their microstructures. Slide 33.*

![[14.1-27-stress-strain-by-carbon-content.png|340]]
*More carbon: higher strength, less ductility. Slide 33.*

**SAE/AISI designation.** Steels are named by a four-digit number so that the same specification means the same chemistry everywhere. *(Mallare L01, slide 34)*

- **First two digits: alloy type.** 10 is plain carbon steel; 41 is chromium-molybdenum steel.
- **Last two digits: carbon content in hundredths of a percent.** 20 means 0.20 % C; 30 means 0.30 % C.

So **1020** is plain carbon steel with 0.20 % C, and **4130** is chromium-molybdenum steel with 0.30 % C.

| Series | Steel |
|---|---|
| 10XX | Plain carbon, Mn 1.00 % max |
| 11XX | Resulfurized (free-machining) |
| 12XX | Resulfurized and rephosphorized (free-machining) |
| 13XX | Manganese |
| 15XX | Plain carbon, Mn 1.00 to 1.65 % |
| 2XXX (23XX, 25XX) | Nickel (3.50 %, 5.00 %) |
| 3XXX (31XX to 34XX) | Nickel-chromium |
| 40XX | Molybdenum |
| 41XX | Chromium-molybdenum |
| 43XX | Nickel-chromium-molybdenum |
| 46XX, 48XX | Nickel-molybdenum |
| 5XXX (51XX, 52XXX) | Chromium |
| 6XXX | Chromium-vanadium |
| 7XXX | Tungsten |
| 9XXX (92XX) | Silicon-manganese |

*(Mallare L01, slides 28 and 34)*

![[14.1-28-sae-number-1144.png|400]]
*Reading SAE 1144: first digit steel type (1, carbon), second digit modification (1, resulphurised), last two the carbon in hundredths of a percent (0.44 %). Slide 34.*

**Alloying elements** such as chromium and nickel improve toughness and hardenability. *(Mallare L01, slide 27)*

**Heat treatment** is controlled heating and cooling that changes the internal microstructure, and therefore the mechanical properties, **without changing the chemical composition**. *(Mallare L01, slide 35)*

| Process | What is done | Result |
|---|---|---|
| **Annealing** | Heat, then cool very slowly | Softest, stress-free condition; for heavy machining or forming |
| **Quenching** | Heat to red heat, then cool rapidly in oil or water | Hard structure retained; brittle |
| **Tempering** | Reheat the quenched part slightly | Brittleness removed, some hardness given up |
| **Case hardening** | Chemical and heat treatment of the surface | Very hard surface, soft tough core |

![[14.1-29-cooling-transformation-diagram.png|440]]
*Cooling transformation diagram: slow cooling (furnace, air) gives pearlite, fast quenching gives martensite. Slide 35.*

**Matching material to load** *(Mallare L01, slide 36)*:

- **Gray cast iron:** machine bases (lathe beds, milling machines) and engine blocks. Heavy and brittle, but it damps vibration and casts into complex shapes.
- **Forged alloy steel:** crankshafts, axles, connecting rods. Forging aligns the grain with the shape of the part, which raises fatigue strength and toughness.
- **Structural plain steel:** I-beams, frames, chassis, where rigidity is needed and weight matters less.

> [!tip] Quick fact
> SAE/AISI: the first two digits give the alloy type, the last two the carbon in hundredths of a percent.
> 1020 is plain carbon steel with 0.20 % C, not 20 %; 4130 is chromium-molybdenum steel with 0.30 % C.

### 9.4 Non-ferrous metals

Non-ferrous metals are used where steel is **too heavy, magnetic, or prone to rust**. *(Mallare L01, slide 29)*

| Metal | Key facts | Typical use |
|---|---|---|
| **Aluminium alloys** | About **one third the weight of steel**; pure aluminium is too soft, so it is alloyed with copper, zinc or magnesium (6061, 7075); forms a protective oxide layer at once; **no true endurance limit** | Aircraft fuselage and wing skin, suspension control arms |
| **Copper** | Highest electrical and thermal conductivity apart from silver | Conductors, heat exchangers |
| **Brass** (copper + zinc) | Highly machinable, corrosion-resistant | Valves, fittings, electrical terminals |
| **Bronze** (copper + tin) | Harder and tougher than brass; low friction | Heavy-duty bushings, worm gears |
| **Babbitt** (tin- or lead-based) | Very soft bearing metal | Lining of heavy journal bearings |
| **Titanium** | Steel-like strength at about half the weight, very corrosion-resistant, costly | High-stress aerospace parts |

*(Mallare L01, slides 29, 37 to 40)*

![[14.1-30-aluminium-alloy-series.png|380]]
*Aluminium alloy series by main alloying element: 1xxx pure, 3xxx Mn, 5xxx Mg (strain-hardening); 2xxx Cu, 6xxx Mg-Si, 7xxx Zn (age-hardening). Slide 37.*

**Copper alloys do not spark when struck**, so tools for explosive or flammable atmospheres are made from them. *(Mallare L01, slide 38)*

**Babbitt is a sacrificial material by design:** the cheap, replaceable bearing lining is meant to wear or fail before the expensive shaft does. Two properties make it suitable. *(Mallare L01, slide 39)*

> [!info] Embeddability
> **Embeddability** is the ability of a soft bearing metal to let a hard particle (dirt, a metal chip in the oil) sink into it instead of scoring the shaft.
>
> *(Mallare L01, slide 39)*

> [!info] Conformability
> **Conformability** is the ability of a soft bearing metal to mould itself to small misalignments of the shaft, so that the load is spread evenly.
>
> *(Mallare L01, slide 39)*

![[14.1-31-babbitt-journal-bearing.png|380]]
*Journal bearing: support housing, Babbitt lining on its shell, and the journal of the shaft. Slide 40.*

Large ship engines and industrial turbines use Babbitt-lined journal bearings because rolling-element bearings cannot carry such heavy continuous loads. **Unsprung mass** is the mass of the wheels and suspension not carried by the springs; forged aluminium control arms reduce it, which improves ride and tyre grip. *(Mallare L01, slide 40)*

> [!tip] Quick fact
> Brass is copper-zinc; bronze is copper-tin. Copper alloys do not spark when struck.

### 9.5 Polymers

Polymers give properties metals do not: **chemical resistance, electrical insulation and vibration damping**. *(Mallare L01, slide 41)*

| | **Thermoplastic** | **Thermoset** |
|---|---|---|
| On heating | Softens and can be melted and reshaped repeatedly | Cannot be remelted |
| Structure | Linear or branched chains held by weak forces | Cross-linked network of permanent chemical bonds |
| Example | Nylon | Epoxy |

*(Mallare L01, slide 41)*

![[14.1-23-plastics-pyramid.png|420]]
*Plastics ranked by performance and cost: standard, engineering and advanced engineering plastics. Slide 30.*

![[14.1-32-thermoplastic-vs-thermoset.png|480]]
*Thermoplastics (linear chains, can be remelted) against thermosets (cross-linked, cannot). Slide 41.*

**Engineering plastics** (nylon, Delrin, polyurethane) replace metal in lightly loaded parts: quiet gears, flexible hinges, and sliding surfaces that need no lubrication. *(Mallare L01, slides 30 and 41)*

> [!info] Creep
> **Creep** is slow, permanent deformation under a **constant** load over time, even when the stress is below the yield strength. It is a critical failure mode of plastics.
>
> *(Mallare L01, slide 42)*

![[14.1-33-creep-of-plastics.png|380]]
*Creep of plastics: a constant load slowly stretches the test pieces until they fail. Slide 42.*

**3D-printed (FDM) parts are anisotropic:** they are much weaker across the layer lines, along the build (Z) axis. *(Mallare L01, slide 42)*

> [!tip] Quick fact
> 3D-printed (FDM) parts are much weaker across the layer lines, along the build (Z) axis.

### 9.6 Composites

> [!info] Composite
> A **composite** is a material made of two or more distinct constituents. In carbon fibre reinforced polymer (CFRP), the **fibres are the reinforcement and carry the load**; the **epoxy resin is the matrix**, which holds the fibres in position and transfers load between them.
>
> *(Mallare L01, slides 43 and 44)*

![[14.1-35-composite-matrix-and-fibres.png|400]]
*Composite: reinforcement fibres carry the load, the matrix holds them in place. Slide 44.*

> [!info] Anisotropy
> A material is **isotropic** when its properties are the same in every direction (steel) and **anisotropic** when they depend on direction. Composites are very strong along the fibres and weak across them.
>
> *(Mallare L01, slide 43)*

![[14.1-34-laminate-fibre-orientation.png|400]]
*A laminate built from plies at different fibre angles: strong along the fibres, weak across them. Slide 43.*

Composites have an outstanding **stiffness-to-weight ratio** but **lack ductility**: they do not yield before failing, they fracture suddenly. A carbon-fibre driveshaft has less rotating mass and is stiff enough to need no centre support bearing. Composite airliner fuselages (Boeing 787) are used for weight and because composites do not suffer metal fatigue as aluminium does. *(Mallare L01, slides 44 and 45)*

### 9.7 Ceramics

Engineering ceramics (silicon carbide, alumina) are made by **sintering**: fusing powders under heat and pressure. They are **extremely hard and heat-resistant**, keeping their strength at temperatures that melt steel, and they are **brittle**, with almost no toughness under impact or tensile shock. Uses: furnace linings, unlubricated high-performance ball bearings, brake rotors, and thermal barrier coatings on turbine blades. *(Mallare L01, slides 30, 46 and 47)*

![[14.1-36-ceramic-ball-bearings.png|320]]
*Full ceramic ball bearings: hard, wear-resistant, need no lubrication. Slide 47.*

**Non-metals are rarely the bulk structure.** They are applied where they solve one specific problem, and their gains have to be weighed against complex manufacture, difficult repair and high material cost. *(Mallare L01, slide 45)*

## 10. Worked examples

> [!example] Worked Example 1. Punching force and punch stress (Problem 1)
> A punch press stamps a 20 mm diameter hole in a 10 mm thick steel plate. The ultimate shear strength of the plate is 300 MPa. The punch has an allowable compressive stress of 400 MPa. Find the minimum punching force, and decide whether the punch survives. *(Mallare L01, slide 48; Examples, Problem 1)*
>
> **Basis.** The plate fails in shear around the edge of the slug. The punch is in compression on its end face. The two stresses act on different areas.
>
> **Sheared area** (the cylindrical wall of the slug)
>
> $A_s = \pi\,d\,t$
>
> $A_s = \pi (20\ \text{mm})(10\ \text{mm}) = 628.32\ \text{mm}^2$
>
> **Punching force**
>
> $F = \tau_{ult}\,A_s$
>
> $F = (300\ \text{N/mm}^2)(628.32\ \text{mm}^2) = 188\,496\ \text{N} = 188.5\ \text{kN}$
>
> **Punch face area**
>
> $A_p = \dfrac{\pi}{4}d^2 = \dfrac{\pi}{4}(20\ \text{mm})^2 = 314.16\ \text{mm}^2$
>
> **Compressive stress in the punch**
>
> $\sigma_c = \dfrac{F}{A_p} = \dfrac{188\,496\ \text{N}}{314.16\ \text{mm}^2} = 600\ \text{MPa}$
>
> > [!success] Answer
> > $F = 188.5\ \text{kN}$. The punch stress is **600 MPa, above the 400 MPa allowable**, so the punch fails in compression before it cuts the hole.

![[14.1-37-bar-with-gap-between-walls.png|300]]
*Bar fixed to the left wall with a small gap to the right wall, for Worked Example 2. Slide 49.*

For a round hole the two results combine into $\sigma_c = \tau_{ult}\,\dfrac{\pi d t}{\pi d^2/4} = \tau_{ult}\,\dfrac{4t}{d}$. The punch stress exceeds the plate's shear strength whenever $t > d/4$. Here $4t/d = 2$.

> [!example] Worked Example 2. Thermal stress with a gap (Problem 2)
> A 2 m bronze bar sits between two rigid walls. At 20 °C there is a 0.5 mm gap between the bar and the right wall. $E = 100\ \text{GPa}$, $\alpha = 18 \times 10^{-6}$/°C. Find the stress in the bar at 80 °C. *(Mallare L01, slide 49; Examples, Problem 2)*
>
> **Basis.** The walls do not move. Only the expansion beyond the gap is blocked.
>
> **Free expansion**
>
> $\delta_T = \alpha\,L\,\Delta T$
>
> $\delta_T = (18 \times 10^{-6}\ /^\circ\text{C})(2000\ \text{mm})(80 - 20)\ ^\circ\text{C} = 2.16\ \text{mm}$
>
> **Blocked deformation**
>
> $\delta = \delta_T - \text{gap} = 2.16 - 0.5 = 1.66\ \text{mm}$
>
> **Stress**
>
> $\sigma = \dfrac{E\,\delta}{L}$
>
> $\sigma = \dfrac{(100\,000\ \text{N/mm}^2)(1.66\ \text{mm})}{2000\ \text{mm}} = 83\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma = 83\ \text{MPa}$, compressive.[^gap-length]

Had the gap been ignored, $\sigma = E\alpha\Delta T = 108\ \text{MPa}$. Had the gap been 2.16 mm or more, the stress would be zero.

> [!example] Worked Example 3. Diameter change from K and G (Problem 3)
> An isotropic metal rod 50 mm in diameter has bulk modulus $K = 140\ \text{GPa}$ and shear modulus $G = 80\ \text{GPa}$. It carries an axial tensile load of 150 kN. Find the reduction in diameter. *(Mallare L01, slide 50; Examples, Problem 3)*
>
> **Basis.** Elastic, isotropic material; two constants given, so $E$ and $\nu$ follow from the relations of Section 2.4.
>
> **Young's modulus**
>
> $E = \dfrac{9KG}{3K + G}$
>
> $E = \dfrac{9(140)(80)}{3(140) + 80} = \dfrac{100\,800}{500} = 201.6\ \text{GPa}$
>
> **Poisson's ratio**, from $E = 2G(1 + \nu)$
>
> $\nu = \dfrac{E}{2G} - 1 = \dfrac{201.6}{2(80)} - 1 = 0.26$
>
> **Axial stress**
>
> $A = \dfrac{\pi}{4}(50\ \text{mm})^2 = 1963.5\ \text{mm}^2$
>
> $\sigma = \dfrac{F}{A} = \dfrac{150\,000\ \text{N}}{1963.5\ \text{mm}^2} = 76.39\ \text{MPa}$
>
> **Linear strain**
>
> $\varepsilon = \dfrac{\sigma}{E} = \dfrac{76.39\ \text{MPa}}{201\,600\ \text{MPa}} = 3.789 \times 10^{-4}$
>
> **Lateral strain**
>
> $\varepsilon_{\text{lateral}} = -\nu\,\varepsilon = -(0.26)(3.789 \times 10^{-4}) = -9.852 \times 10^{-5}$
>
> **Change in diameter**
>
> $\Delta d = \varepsilon_{\text{lateral}}\,d = (-9.852 \times 10^{-5})(50\ \text{mm}) = -0.00493\ \text{mm}$
>
> > [!success] Answer
> > The diameter decreases by **0.00493 mm** (about 4.9 µm).

![[14.1-38-composite-shaft-steel-core-brass-jacket.png|340]]
*Composite shaft: steel core inside a brass jacket, twisted together by T, for Worked Example 4. Slide 51.*

Check: $E = 3K(1 - 2\nu) = 3(140)(1 - 0.52) = 201.6\ \text{GPa}$, the same value.

> [!example] Worked Example 4. Composite shaft in parallel (Problem 4)
> A solid steel core, $d = 20\ \text{mm}$, $G = 80\ \text{GPa}$, is pressed into a brass sleeve with inner diameter 20 mm, outer diameter 30 mm, $G = 40\ \text{GPa}$. The two act as one shaft carrying 1000 N·m. Find the maximum shear stress in the brass sleeve. *(Mallare L01, slide 51; Examples, Problem 4)*
>
> **Basis.** The parts are locked together, so they twist through the same angle over the same length: shafts in parallel.
>
> **Polar moments of inertia**
>
> $J_s = \dfrac{\pi}{32}(20)^4 = 15\,708\ \text{mm}^4$
>
> $J_b = \dfrac{\pi}{32}(30^4 - 20^4) = \dfrac{\pi}{32}(650\,000) = 63\,814\ \text{mm}^4$
>
> **Torque split**, from $\theta_s = \theta_b$
>
> $\dfrac{T_s}{T_b} = \dfrac{J_s G_s}{J_b G_b} = \dfrac{(15\,708)(80)}{(63\,814)(40)} = 0.4923$
>
> **Torque in the brass**, from $T_s + T_b = 1000\ \text{N·m}$
>
> $T_b = \dfrac{1000}{1 + 0.4923} = 670.1\ \text{N·m}$
>
> $T_s = 1000 - 670.1 = 329.9\ \text{N·m}$
>
> **Maximum shear stress in the brass**, at its outer radius $r = 15\ \text{mm}$
>
> $\tau_b = \dfrac{T_b\,r}{J_b} = \dfrac{(670\,100\ \text{N·mm})(15\ \text{mm})}{63\,814\ \text{mm}^4} = 157.5\ \text{MPa}$
>
> > [!success] Answer
> > $\tau_{max,\ \text{brass}} = 157.5\ \text{MPa}$

![[14.1-39-rotating-axle.png|360]]
*Rotating axle carried on its wheels, for Worked Example 5. Slide 52.*

The sleeve carries two thirds of the torque although its modulus is half that of the steel, because its $J$ is four times larger. The steel core is nevertheless the more highly stressed part: $\tau_s = (329\,900)(10)/15\,708 = 210\ \text{MPa}$. With equal twist, shear strain is proportional to radius and stress is strain times $G$, so at the 10 mm interface the steel, with twice the modulus, carries twice the stress of the brass beside it.

> [!example] Worked Example 5. Cyclic stress with a static stress added (Problem 5)
> A rotating axle under a steady transverse load has a completely reversed bending stress of ±150 MPa at its outer fibres. A constant axial tension is then added, giving a uniform static stress of +40 MPa. Find the new maximum, minimum, mean and alternating stresses at the outer fibres. *(Mallare L01, slide 52; Examples, Problem 5)*
>
> **Basis.** Both stresses are normal stresses on the same cross-section, so they add algebraically (superposition).
>
> **Maximum stress**
>
> $\sigma_{max} = +150 + 40 = +190\ \text{MPa}$
>
> **Minimum stress**
>
> $\sigma_{min} = -150 + 40 = -110\ \text{MPa}$
>
> **Mean stress**
>
> $\sigma_m = \dfrac{\sigma_{max} + \sigma_{min}}{2} = \dfrac{190 + (-110)}{2} = 40\ \text{MPa}$
>
> **Alternating stress**
>
> $\sigma_a = \dfrac{\sigma_{max} - \sigma_{min}}{2} = \dfrac{190 - (-110)}{2} = 150\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_{max} = 190\ \text{MPa}$, $\sigma_{min} = -110\ \text{MPa}$, $\sigma_m = 40\ \text{MPa}$, $\sigma_a = 150\ \text{MPa}$

![[14.1-02-fluctuating-stress-worked-example-5.png|520]]
*Stress at an outer fibre of the axle in Worked Example 5. The static tension raises the whole cycle by 40 MPa and leaves its amplitude unchanged.*

**The static stress becomes the mean stress, and the alternating stress is unchanged.** The cycle is no longer completely reversed; it is a fluctuating stress.

> [!tip] Quick fact
> Punching shears the wall of the slug, area $\pi d t$, not the punch face $\pi d^2/4$. The punch stress exceeds the plate's shear strength whenever $t > d/4$.

## Lecture additions: Machine Design 1 Static Failure Theories and Fracture Mechanics

Uniaxial tension tests give a single yield strength $S_y$ or ultimate strength $S_u$, whereas machine parts carry combined normal and shear stresses in two or three dimensions. **Static failure theories** translate a multiaxial stress state into one equivalent number that can be compared directly against $S_y$ (for ductile materials) or $S_u$ (for brittle materials). *(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

### Principal stresses and absolute maximum shear stress

Every plane-stress state $(\sigma_x, \sigma_y, \tau_{xy})$ can be rotated to principal planes where **the shear stress is zero**. The two in-plane principal stresses and the in-plane maximum shear stress (radius of Mohr's circle) are:

$$\sigma_{1,2} = \frac{\sigma_x + \sigma_y}{2} \pm \sqrt{\left(\frac{\sigma_x - \sigma_y}{2}\right)^2 + \tau_{xy}^2}, \qquad R = \tau_{\max,\text{in-plane}} = \sqrt{\left(\frac{\sigma_x - \sigma_y}{2}\right)^2 + \tau_{xy}^2}$$

For a shaft or beam carrying one normal stress $\sigma$ (bending or axial) and torsional shear $\tau$ (so $\sigma_y = 0$), these simplify to:

$$\sigma_{1,2} = \frac{\sigma}{2} \pm \frac{1}{2}\sqrt{\sigma^2 + 4\tau^2}, \qquad \tau_{\max} = \frac{1}{2}\sqrt{\sigma^2 + 4\tau^2}$$

In three dimensions, order the three principal stresses $\sigma_A \ge \sigma_B \ge \sigma_C$ (for plane stress, include $\sigma_3 = 0$ in the ordered list). The **absolute maximum shear stress** is always half the difference between the algebraically largest and smallest principal stresses:

$$\tau_{\max,\text{abs}} = \frac{\sigma_A - \sigma_C}{2}$$

> [!tip] Quick fact
> Principal stresses act on planes of zero shear stress. In plane stress, do not forget the third principal stress $\sigma_3 = 0$: when $\sigma_1$ and $\sigma_2$ have the same sign, the absolute maximum shear stress is $\max(|\sigma_1|, |\sigma_2|)/2$, not $|\sigma_1 - \sigma_2|/2$.

### Static failure theories for ductile materials

A material is classed as **ductile** when its fracture strain in tension exceeds about $0.05$ ($5\ \%$) and its yield strengths in tension and compression are roughly equal ($S_{yt} \approx S_{yc} = S_y$). Failure is defined as the onset of yielding. *(Budynas & Nisbett, Ch. 5)*

> [!info] Maximum shear stress theory (Tresca / Guest's theory)
> Yielding begins when the absolute maximum shear stress in the part reaches the maximum shear stress at yielding in a simple tension test ($S_y/2$).
>
> Formula: $\tau_{\max,\text{abs}} = \dfrac{\sigma_A - \sigma_C}{2} = \dfrac{S_y}{2N}$, or $\sigma_A - \sigma_C = \dfrac{S_y}{N}$
>
> Pure shear yield strength: $S_{ys} = 0.50\,S_y$
>
> *(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

> [!info] Distortion energy theory (von Mises / octahedral shear stress theory)
> Yielding begins when the shear distortion strain energy per unit volume reaches that at yielding in simple tension. The **octahedral shear stress theory** yields the exact same equation.
>
> Formula (plane stress): $\sigma' = \sqrt{\sigma_1^2 - \sigma_1\sigma_2 + \sigma_2^2} = \sqrt{\sigma_x^2 - \sigma_x\sigma_y + \sigma_y^2 + 3\tau_{xy}^2} = \dfrac{S_y}{N}$
>
> Formula (bending/axial $\sigma$ + torsion $\tau$): $\sigma' = \sqrt{\sigma^2 + 3\tau^2} = \dfrac{S_y}{N}$
>
> Pure shear yield strength: $S_{ys} = \dfrac{S_y}{\sqrt{3}} \approx 0.577\,S_y$
>
> *(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

> [!tip] Quick fact
> **Tresca (Guest's) theory** is always more conservative than **von Mises (Distortion Energy)** for ductile metals: in pure shear, Tresca predicts $S_{ys} = 0.500\,S_y$ whereas von Mises predicts $S_{ys} = 0.577\,S_y$ (about $15.5\ \%$ higher).

For ductile materials whose compressive yield strength differs from their tensile yield strength ($S_{yt} \ne S_{yc}$), the **Ductile Coulomb-Mohr theory** uses:

$$\frac{\sigma_A}{S_{yt}} - \frac{\sigma_C}{S_{yc}} = \frac{1}{N} \qquad (\sigma_A \ge 0 \ge \sigma_C)$$

### Static failure theories for brittle materials

A material is classed as **brittle** when its fracture strain is under $0.05$ ($5\ \%$), such as gray cast iron and ceramics. Brittle parts fracture without appreciable yielding, so the failure strength is the ultimate strength ($S_{ut}$ in tension, $S_{uc}$ in compression, typically with $S_{uc} \gg S_{ut}$). *(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

> [!info] Maximum normal stress theory (Rankine's theory)
> Fracture occurs when the largest principal tensile stress reaches $S_{ut}$ or the largest principal compressive stress reaches $S_{uc}$.
>
> Formula: $\sigma_1 = \dfrac{S_{ut}}{N}$ (tension) or $|\sigma_3| = \dfrac{S_{uc}}{N}$ (compression)
>
> For combined normal stress $\sigma$ and shear $\tau$: $\sigma_{\max} = \dfrac{\sigma}{2} + \dfrac{1}{2}\sqrt{\sigma^2 + 4\tau^2}$
>
> *(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

> [!info] Brittle Coulomb-Mohr theory (BCM)
> Accounts for unequal tensile and compressive strengths ($S_{uc} > S_{ut}$) in the fourth quadrant ($\sigma_A \ge 0 \ge \sigma_C$), where Rankine is non-conservative against test data.
>
> Formula (fourth quadrant): $\dfrac{\sigma_A}{S_{ut}} - \dfrac{\sigma_C}{S_{uc}} = \dfrac{1}{N}$
>
> First quadrant ($\sigma_A \ge \sigma_B \ge 0$): $\sigma_A = S_{ut}/N$. Third quadrant ($0 \ge \sigma_B \ge \sigma_C$): $\sigma_C = -S_{uc}/N$.
>
> *(Budynas & Nisbett, Ch. 5)*

The **Modified Mohr theory** follows Rankine until $|\sigma_C| > S_{ut}$ in the fourth quadrant, giving closer agreement with cast-iron data while staying slightly less conservative than Brittle Coulomb-Mohr. One additional historical criterion tested in board definitions is **Saint-Venant's maximum principal strain theory**, which predicts failure when the largest principal strain $\varepsilon_1 = [\sigma_1 - \nu(\sigma_2 + \sigma_3)]/E$ reaches the uniaxial yield strain $S_y/E$. *(Khurmi & Gupta, Ch. 5)*

![[14.1-18-static-failure-envelopes.webp|480]]
*Plane-stress static failure envelopes normalized by $S_y$: Tresca hexagon (conservative ductile), von Mises ellipse (accurate ductile), and Rankine square (symmetric brittle reference), with the pure-shear intersections at $0.500\,S_y$ and $0.577\,S_y$. Computed from governing equations (Budynas & Nisbett, Ch. 5).*

| Theory | Alternate names | Material class | Pure shear limit | Typical use |
|---|---|---|---|---|
| **Maximum shear stress** | Tresca, Guest's theory | Ductile | $0.500\,S_y$ | Conservative ductile design, ASME shafting |
| **Distortion energy** | von Mises, Octahedral shear stress | Ductile | $0.577\,S_y$ | Best match to ductile test data |
| **Ductile Coulomb-Mohr** | Internal friction (ductile) | Ductile ($S_{yt} \ne S_{yc}$) | $S_{yt}S_{yc}/(S_{yt}+S_{yc})$ | Uneven tension/compression ductile alloys |
| **Maximum normal stress** | Rankine's theory | Brittle | $S_{ut}$ | Brittle shafts and members (first/third quadrant) |
| **Brittle Coulomb-Mohr** | Internal friction (brittle) | Brittle ($S_{uc} > S_{ut}$) | $S_{ut}S_{uc}/(S_{ut}+S_{uc})$ | Cast iron under combined tension and compression |
| **Maximum principal strain** | Saint-Venant's theory | Brittle (historical) | $S_y/(1+\nu)$ | Board terminology and thick-cylinder strain checks |

*(Budynas & Nisbett, Ch. 5; Khurmi & Gupta, Ch. 5)*

### Linear elastic fracture mechanics (LEFM)

A part with a sharp crack can fracture suddenly at nominal stresses well below $S_y$. **Linear elastic fracture mechanics** characterizes the stress field at a crack tip through the **stress intensity factor** $K$ rather than a geometric stress concentration factor $K_t$. *(Budynas & Nisbett, Ch. 5)*

Three independent loading modes act on a crack: **Mode I (opening / tensile)** pulls the crack faces apart perpendicular to the crack plane and is the most critical mode in design; **Mode II (sliding / in-plane shear)** slides the faces in the plane of the crack; **Mode III (tearing / out-of-plane shear)** shears the faces parallel to the crack front.

> [!info] Mode I stress intensity factor and fracture toughness
> The **Mode I stress intensity factor** $K_I$ measures the intensity of the elastic stress field near the tip of a sharp crack under tensile opening load. Rapid brittle fracture occurs when $K_I$ reaches the material's plane-strain **fracture toughness** $K_{Ic}$.
>
> Formula: $K_I = \beta\,\sigma\sqrt{\pi a}$, safety factor $n_f = \dfrac{K_{Ic}}{K_I}$, critical crack length $a_c = \dfrac{1}{\pi}\left(\dfrac{K_{Ic}}{\beta\,\sigma}\right)^2$
>
> Units: $K_I$ and $K_{Ic}$ in $\text{MPa}\sqrt{\text{m}}$ ($\text{ksi}\sqrt{\text{in}}$); $a$ in m (in); $\sigma$ in MPa (ksi).
>
> Geometry factor $\beta$: $\beta = 1.0$ for a central crack of total length $2a$ in a wide plate; $\beta \approx 1.12$ for an edge crack of length $a$ in a wide plate.
>
> *(Budynas & Nisbett, Ch. 5)*

> [!tip] Quick fact
> In $K_I = \beta\sigma\sqrt{\pi a}$, **$a$ is the half-length** for a central internal crack (total length $2a$) and the **full length** for an edge crack, always converted to metres when $K_{Ic}$ is in $\text{MPa}\sqrt{\text{m}}$.

### Worked examples: static failure theories and fracture mechanics

> [!example] Worked Example 6. Ductile plane-stress elements (Tresca vs. von Mises)
> **(a)** A closed thin-walled cylindrical tube carries internal pressure and torque, producing principal stresses $\sigma_1 = 80$ MPa and $\sigma_2 = 20$ MPa (with $\sigma_3 = 0$). The material yield strength is $S_y = 240$ MPa. Find the factor of safety by both Tresca and von Mises theories.
> **(b)** A ductile steel shaft element ($S_y = 360$ MPa) carries a bending normal stress $\sigma_x = 120$ MPa ($\sigma_y = 0$) and a torsional shear stress $\tau_{xy} = 70$ MPa. Find the factor of safety by Tresca and by von Mises. *(Budynas & Nisbett, Ch. 5)*
>
> **Basis.** Plane stress ($\sigma_3 = 0$), ductile isotropic material ($S_{yt} = S_{yc} = S_y$).
>
> **Part (a): Ordered principal stresses and Tresca**
>
> $\sigma_A = 80\ \text{MPa}, \quad \sigma_B = 20\ \text{MPa}, \quad \sigma_C = 0\ \text{MPa}$
>
> $\tau_{\max,\text{abs}} = \dfrac{\sigma_A - \sigma_C}{2} = \dfrac{80 - 0}{2} = 40.00\ \text{MPa}$
>
> $N_{\text{Tresca}} = \dfrac{S_y}{\sigma_A - \sigma_C} = \dfrac{240\ \text{MPa}}{80\ \text{MPa} - 0\ \text{MPa}} = 3.00$
>
> **Part (a): von Mises**
>
> $\sigma' = \sqrt{\sigma_1^2 - \sigma_1\sigma_2 + \sigma_2^2} = \sqrt{80^2 - (80)(20) + 20^2} = \sqrt{6400 - 1600 + 400} = 72.11\ \text{MPa}$
>
> $N_{\text{vM}} = \dfrac{S_y}{\sigma'} = \dfrac{240\ \text{MPa}}{72.11\ \text{MPa}} = 3.33$
>
> **Part (b): Principal stresses and Tresca**
>
> $\sigma_{\text{avg}} = \dfrac{120 + 0}{2} = 60.00\ \text{MPa}$
>
> $R = \sqrt{\left(\dfrac{120 - 0}{2}\right)^2 + 70^2} = \sqrt{3600 + 4900} = 92.20\ \text{MPa}$
>
> $\sigma_1 = 60.00 + 92.20 = 152.20\ \text{MPa}, \qquad \sigma_2 = 60.00 - 92.20 = -32.20\ \text{MPa}, \qquad \sigma_3 = 0$
>
> Since $\sigma_1 > 0 > \sigma_2$, $\sigma_A = 152.20$ MPa and $\sigma_C = -32.20$ MPa.
>
> $N_{\text{Tresca}} = \dfrac{S_y}{\sigma_A - \sigma_C} = \dfrac{360\ \text{MPa}}{152.20 - (-32.20)\ \text{MPa}} = \dfrac{360}{184.39} = 1.95$
>
> **Part (b): von Mises**
>
> $\sigma' = \sqrt{\sigma_x^2 + 3\tau_{xy}^2} = \sqrt{120^2 + 3(70)^2} = \sqrt{14{,}400 + 14{,}700} = 170.59\ \text{MPa}$
>
> $N_{\text{vM}} = \dfrac{S_y}{\sigma'} = \dfrac{360\ \text{MPa}}{170.59\ \text{MPa}} = 2.11$
>
> > [!success] Answer
> > **(a)** $N_{\text{Tresca}} = 3.00$, $N_{\text{vM}} = 3.33$. **(b)** $N_{\text{Tresca}} = 1.95$, $N_{\text{vM}} = 2.11$.
>
> In part (a), omitting $\sigma_3 = 0$ gives $240/(80 - 20) = 4.00$. That result overstates safety by $33\ \%$.

> [!example] Worked Example 7. Brittle member under combined tension, compression and shear
> A gray cast-iron machine frame element ($S_{ut} = 180$ MPa, $S_{uc} = 540$ MPa) is subjected to $\sigma_x = +65$ MPa, $\sigma_y = -40$ MPa, and $\tau_{xy} = 32$ MPa. Determine the principal stresses and the factor of safety using (a) Rankine's maximum normal stress theory and (b) the Brittle Coulomb-Mohr theory. *(Budynas & Nisbett, Ch. 5)*
>
> **Basis.** Plane stress ($\sigma_3 = 0$), brittle material with $S_{uc} > S_{ut}$.
>
> **Principal stresses**
>
> $\sigma_{\text{avg}} = \dfrac{\sigma_x + \sigma_y}{2} = \dfrac{65 + (-40)}{2} = 12.50\ \text{MPa}$
>
> $R = \sqrt{\left(\dfrac{\sigma_x - \sigma_y}{2}\right)^2 + \tau_{xy}^2} = \sqrt{\left(\dfrac{65 - (-40)}{2}\right)^2 + 32^2} = \sqrt{52.5^2 + 32^2} = 61.48\ \text{MPa}$
>
> $\sigma_A = 12.50 + 61.48 = +73.98\ \text{MPa}, \qquad \sigma_B = 0, \qquad \sigma_C = 12.50 - 61.48 = -48.98\ \text{MPa}$
>
> **(a) Rankine's maximum normal stress theory**
>
> $N_{\text{tension}} = \dfrac{S_{ut}}{\sigma_A} = \dfrac{180\ \text{MPa}}{73.98\ \text{MPa}} = 2.43$
>
> $N_{\text{comp}} = \dfrac{S_{uc}}{|\sigma_C|} = \dfrac{540\ \text{MPa}}{48.98\ \text{MPa}} = 11.02$
>
> The smaller value governs: $N_{\text{Rankine}} = 2.43$.
>
> **(b) Brittle Coulomb-Mohr theory (fourth quadrant, $\sigma_A > 0 > \sigma_C$)**
>
> $\dfrac{1}{N_{\text{BCM}}} = \dfrac{\sigma_A}{S_{ut}} - \dfrac{\sigma_C}{S_{uc}} = \dfrac{73.98\ \text{MPa}}{180\ \text{MPa}} - \dfrac{-48.98\ \text{MPa}}{540\ \text{MPa}} = 0.4110 + 0.0907 = 0.5017$
>
> $N_{\text{BCM}} = \dfrac{1}{0.5017} = 1.99$
>
> > [!success] Answer
> > $\sigma_1 = +73.98\ \text{MPa}$, $\sigma_3 = -48.98\ \text{MPa}$; $N_{\text{Rankine}} = 2.43$; $N_{\text{BCM}} = 1.99$.

> [!example] Worked Example 8. Allowable pure shear stress by Tresca and Distortion Energy
> A steel pin connecting a shaft and sleeve has a tensile yield strength of $S_y = 510$ MPa and is designed with a factor of safety $N = 2.5$ under pure shear. Find the allowable shear stress using (a) Tresca's theory and (b) the Distortion Energy theory. *(Budynas & Nisbett, Ch. 5)*
>
> **Basis.** Pure shear loading ($\sigma_1 = -\sigma_2 = \tau$, $\sigma_3 = 0$), ductile steel.
>
> **(a) Tresca (maximum shear stress theory)**
>
> $S_{ys} = 0.50\,S_y = 0.50(510\ \text{MPa}) = 255.0\ \text{MPa}$
>
> $\tau_{\text{allow}} = \dfrac{S_{ys}}{N} = \dfrac{255.0\ \text{MPa}}{2.5} = 102.0\ \text{MPa}$
>
> **(b) Distortion energy theory (von Mises)**
>
> $S_{ys} = \dfrac{S_y}{\sqrt{3}} = 0.57735(510\ \text{MPa}) = 294.45\ \text{MPa}$
>
> $\tau_{\text{allow}} = \dfrac{S_{ys}}{N} = \dfrac{294.45\ \text{MPa}}{2.5} = 117.8\ \text{MPa}$ (using $0.577\,S_y$ gives $117.7\ \text{MPa}$)
>
> > [!success] Answer
> > **(a)** $\tau_{\text{allow}} = 102.0\ \text{MPa}$ (Tresca); **(b)** $\tau_{\text{allow}} = 117.8\ \text{MPa}$ (Distortion Energy).

> [!example] Worked Example 9. Mode I stress intensity factor and critical crack length
> A wide steel plate ($\beta = 1.0$) with a plane-strain fracture toughness of $K_{Ic} = 55\ \text{MPa}\sqrt{\text{m}}$ contains a central through-thickness crack of total length $2a = 16$ mm. The plate carries a uniform nominal tensile stress of $\sigma = 220$ MPa perpendicular to the crack. Find (a) the Mode I stress intensity factor $K_I$, (b) the fracture safety factor $n_f$, and (c) the critical total crack length $2a_c$ at which sudden brittle fracture occurs. *(Budynas & Nisbett, Ch. 5)*
>
> **Basis.** Mode I linear elastic fracture mechanics; central crack has half-length $a = (2a)/2$.
>
> **(a) Stress intensity factor $K_I$**
>
> $a = \dfrac{16\ \text{mm}}{2} = 8\ \text{mm} = 0.0080\ \text{m}$
>
> $K_I = \beta\,\sigma\sqrt{\pi a} = (1.0)(220\ \text{MPa})\sqrt{\pi(0.0080\ \text{m})} = 220 \times 0.15853 = 34.88\ \text{MPa}\sqrt{\text{m}}$
>
> **(b) Fracture safety factor $n_f$**
>
> $n_f = \dfrac{K_{Ic}}{K_I} = \dfrac{55\ \text{MPa}\sqrt{\text{m}}}{34.88\ \text{MPa}\sqrt{\text{m}}} = 1.58$
>
> **(c) Critical crack length**
>
> $a_c = \dfrac{1}{\pi}\left(\dfrac{K_{Ic}}{\beta\,\sigma}\right)^2 = \dfrac{1}{\pi}\left(\dfrac{55\ \text{MPa}\sqrt{\text{m}}}{(1.0)(220\ \text{MPa})}\right)^2 = \dfrac{0.25^2}{\pi} = 0.01989\ \text{m} = 19.89\ \text{mm}$
>
> $2a_c = 2(19.89\ \text{mm}) = 39.79\ \text{mm}$
>
> > [!success] Answer
> > **(a)** $K_I = 34.88\ \text{MPa}\sqrt{\text{m}}$; **(b)** $n_f = 1.58$; **(c)** $2a_c = 39.8\ \text{mm}$ ($a_c = 19.9\ \text{mm}$).

## 11. Self-checks

> [!question]- 1. A bolt in a lap joint carries 30 kN in single shear. The bolt is 20 mm in diameter and the plates are 12 mm thick. Which is larger, the shear stress in the bolt or the bearing stress on the plate?
> > [!success]- Answer
> > Shear: $\tau = 30\,000 / (\tfrac{\pi}{4} \times 20^2) = 95.5\ \text{MPa}$. Bearing: $\sigma_b = 30\,000 / (20 \times 12) = 125\ \text{MPa}$. The bearing stress is larger, because the projected area $d\,t = 240\ \text{mm}^2$ is smaller than the bolt cross-section, 314 mm².

> [!question]- 2. Two steels have yield strengths of 250 MPa and 700 MPa. A bar of each, with the same dimensions, carries the same load within the elastic range. Which stretches more?
> > [!success]- Answer
> > Neither. Elastic deformation is $\delta = FL/(AE)$, and $E$ is about 200 GPa for both. Yield strength sets where elastic behaviour ends, not how stiff the bar is.

> [!question]- 3. A weight of 500 N falls 50 mm onto the collar of a steel bar 2 m long with a cross-section of 400 mm², $E = 200\ \text{GPa}$. Find the impact stress and compare it with the static stress.
> > [!success]- Answer
> > $\sigma_{st} = 500/400 = 1.25\ \text{MPa}$. $\delta_{st} = (500)(2000)/[(400)(200\,000)] = 0.0125\ \text{mm}$. Impact factor $= 1 + \sqrt{1 + 2(50)/0.0125} = 1 + \sqrt{8001} = 90.45$. $\sigma' = 1.25 \times 90.45 = 113\ \text{MPa}$, about 90 times the static stress.

> [!question]- 4. A load is placed on a bar suddenly, without any drop. A student claims the stress equals the static value because $h = 0$. Is that correct?
> > [!success]- Answer
> > No. With $h = 0$ the impact factor is $1 + \sqrt{1} = 2$, so the stress is twice the static value. Only a gradually applied load gives $\sigma_{st}$.

> [!question]- 5. A steel bar and an aluminium bar are each stressed cyclically at a level far below yield. Which one can be given an unlimited life, and why?
> > [!success]- Answer
> > The steel bar, provided the stress is below its endurance limit. Ferrous metals have a distinct endurance limit; aluminium has none, so its fatigue strength keeps falling with the number of cycles and it will eventually fail.

> [!question]- 6. A stress cycles between 0 and +200 MPa. Find the mean and alternating stresses and name the type of cycle.
> > [!success]- Answer
> > $\sigma_m = (200 + 0)/2 = 100\ \text{MPa}$; $\sigma_a = (200 - 0)/2 = 100\ \text{MPa}$. This is a repeated stress.

> [!question]- 7. State the alloy type and carbon content of SAE 1045 and SAE 4140.
> > [!success]- Answer
> > 1045: plain carbon steel, 0.45 % C. 4140: chromium-molybdenum steel, 0.40 % C.

> [!question]- 8. A material has $E = 200\ \text{GPa}$ and $\nu = 0.30$. Find $G$ and $K$.
> > [!success]- Answer
> > $G = E/[2(1 + \nu)] = 200/2.6 = 76.9\ \text{GPa}$. $K = E/[3(1 - 2\nu)] = 200/1.2 = 166.7\ \text{GPa}$.


> [!question]- 9. A ductile plate is in plane stress with $\sigma_1 = 90$ MPa and $\sigma_2 = 50$ MPa. Why does Tresca give the same safety factor as if $\sigma_2$ were zero?
> > [!success]- Answer
> > Because the third principal stress is $\sigma_3 = 0$, the ordered principal stresses are $90, 50, 0$ MPa. Tresca uses $\sigma_A - \sigma_C = 90 - 0 = 90$ MPa, so the intermediate stress $\sigma_2 = 50$ MPa drops out.

> [!question]- 10. A shaft carries bending stress $\sigma$ and torsional shear $\tau$. Which theory gives the lower required diameter for a ductile steel shaft: Tresca or von Mises?
> > [!success]- Answer
> > **von Mises** gives the smaller required diameter. Under pure shear it allows $0.577\,S_y$ compared with $0.500\,S_y$ for Tresca, so for any combined $\sigma$ and $\tau$ the von Mises equivalent stress $\sqrt{\sigma^2 + 3\tau^2}$ is less than or equal to the Tresca equivalent stress $\sqrt{\sigma^2 + 4\tau^2}$.

> [!question]- 11. If a central crack in a wide tension plate doubles in length from $2a$ to $4a$, by what factor does the Mode I stress intensity factor $K_I$ increase?
> > [!success]- Answer
> > By $\sqrt{2} \approx 1.414$, because $K_I = \beta\sigma\sqrt{\pi a}$ scales with the square root of the crack length.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Punching shear vs. punch compression and bearing stress
- **Spot it:** "punch a hole / square in a plate of thickness $t$", "ultimate shear strength $\tau_u$", or "bearing stress on pin/plate".
- **3-Minute Steps:**
  1. Compute the sheared perimeter area: $A_s = \pi d t$ (round hole) or $A_s = 4 s t$ (square hole of side $s$).
  2. Find punching force: $F = \tau_u A_s$ (N, with $\tau_u$ in MPa and $A_s$ in mm$^2$).
  3. If asked for compressive stress on the punch: $\sigma_c = F / A_{\text{face}}$, where $A_{\text{face}} = \pi d^2/4$ (round) or $s^2$ (square).
  4. For bearing stress on a pin: $\sigma_b = F / (d\,t)$ using the projected rectangle.
- **Traps & conventions:** Do not use $\pi d^2/4$ as the sheared area. If punch energy $U$ is given (e.g., $U = F_{\text{avg}} t$ or $U = \tfrac{1}{2} F_{\max} t$), read whether the problem treats force as constant or triangular over thickness $t$.
- **Sanity check:** For a round hole with $d > 4t$, the punch compressive stress $\sigma_c = 4\tau_u t/d$ is smaller than $\tau_u$.

### Pattern 2: Thermal stress (fully restrained vs. partial gap)
- **Spot it:** "bar heated from $T_1$ to $T_2$", "fixed walls", "clearance / gap", "$\alpha$ and $E$".
- **3-Minute Steps:**
  1. Compute free expansion: $\delta_T = \alpha L \Delta T$.
  2. Subtract any initial gap: $\delta_{\text{restrained}} = \delta_T - \text{gap}$ (if $\delta_T \le \text{gap}$, stress is zero).
  3. Find thermal stress: $\sigma = E(\delta_{\text{restrained}} / L)$. For zero gap, jump straight to $\sigma = E\alpha\Delta T$.
- **Traps & conventions:** Keep $\delta_T$, gap, and $L$ in the same length unit (mm). Heating against fixed walls produces **compression**; cooling produces **tension**.
- **Sanity check:** Steel ($E \approx 200$ GPa, $\alpha \approx 12 \times 10^{-6}/^\circ\text{C}$) develops about $2.4$ MPa per °C when fully restrained.

### Pattern 3: Impact loading and suddenly applied load
- **Spot it:** "weight dropped from height $h$", "collar on rod", or "load applied suddenly" ($h = 0$).
- **3-Minute Steps:**
  1. Compute static stress $\sigma_{\text{st}} = W/A$ and static deflection $\delta_{\text{st}} = WL/(AE)$.
  2. Compute the impact factor: $\text{IF} = 1 + \sqrt{1 + 2h/\delta_{\text{st}}}$.
  3. Multiply: $\sigma' = \sigma_{\text{st}} \times \text{IF}$. For a suddenly applied load ($h = 0$), $\text{IF} = 2$ immediately.
- **Traps & conventions:** Convert $h$ and $\delta_{\text{st}}$ to the same unit (mm). Because $\delta_{\text{st}}$ is tiny (fractions of a mm), even a small drop height gives a large impact factor.
- **Sanity check:** $\text{IF}$ must always be $\ge 2$ for any drop height $h \ge 0$.

### Pattern 4: Composite shafts in series vs. parallel
- **Spot it:** "two shafts coupled end-to-end" (series) or "concentric sleeve / coaxial shaft bonded at ends" (parallel).
- **3-Minute Steps:**
  1. **Series:** Same torque $T$ in both sections; total twist $\theta = \theta_1 + \theta_2 = \sum T L_i / (J_i G_i)$.
  2. **Parallel:** Same twist $\theta_1 = \theta_2$; torques add $T = T_1 + T_2$. Solve the ratio $T_1/T_2 = (J_1 G_1 / L_1) / (J_2 G_2 / L_2)$ to split $T$.
  3. Compute max shear stress in each component: $\tau_i = T_i r_i / J_i$.
- **Traps & conventions:** Remember $J_{\text{solid}} = \pi d^4/32$ and $J_{\text{hollow}} = \pi(d_o^4 - d_i^4)/32$. Angle of twist $\theta$ is in radians; multiply by $180/\pi$ for degrees.
- **Sanity check:** In parallel shafts of equal length, the stiffer ($JG$) shaft carries the larger share of torque.

### Pattern 5: Static failure theories (Tresca, von Mises, Rankine, Coulomb-Mohr)
- **Spot it:** "factor of safety", "ductile / brittle", "Tresca / Guest / maximum shear", "von Mises / distortion energy / octahedral", "Rankine / maximum normal stress", or principal stresses given.
- **3-Minute Steps:**
  1. If $(\sigma_x, \sigma_y, \tau_{xy})$ are given, find principal stresses $\sigma_{1,2} = \sigma_{\text{avg}} \pm R$ and include $\sigma_3 = 0$ for plane stress. Order them $\sigma_A \ge \sigma_B \ge \sigma_C$.
  2. **Ductile + Tresca:** $N = S_y / (\sigma_A - \sigma_C)$. In pure shear: $S_{ys} = 0.50\,S_y$.
  3. **Ductile + von Mises:** $\sigma' = \sqrt{\sigma_1^2 - \sigma_1\sigma_2 + \sigma_2^2}$ (or $\sqrt{\sigma^2 + 3\tau^2}$ for bending + torsion), then $N = S_y / \sigma'$. In pure shear: $S_{ys} = 0.577\,S_y$.
  4. **Brittle + Rankine:** $N = \min(S_{ut}/\sigma_A,\ S_{uc}/|\sigma_C|)$. For combined tension and shear: $\sigma_{\max} = \tfrac{1}{2}(\sigma + \sqrt{\sigma^2 + 4\tau^2})$.
  5. **Brittle + Coulomb-Mohr (fourth quadrant):** $1/N = \sigma_A/S_{ut} - \sigma_C/S_{uc}$.
- **Traps & conventions:** Never drop $\sigma_3 = 0$ when $\sigma_1$ and $\sigma_2$ have the same sign under Tresca. In Brittle Coulomb-Mohr, $\sigma_C$ is negative, so $-\sigma_C/S_{uc}$ adds to $\sigma_A/S_{ut}$.
- **Sanity check:** For any ductile stress state, $N_{\text{Tresca}} \le N_{\text{vM}} \le 1.155\,N_{\text{Tresca}}$.

### Pattern 6: Mode I fracture toughness (LEFM)
- **Spot it:** "crack length $2a$ or $a$", "fracture toughness $K_{Ic}$", "stress intensity factor $K_I$", "critical crack length".
- **3-Minute Steps:**
  1. Identify $a$: half-length for a central crack, full length for an edge crack; convert $a$ to metres (if $K_{Ic}$ is in $\text{MPa}\sqrt{\text{m}}$).
  2. Compute $K_I = \beta \sigma \sqrt{\pi a}$ and $n_f = K_{Ic}/K_I$.
  3. For critical crack size: $a_c = (1/\pi)(K_{Ic}/(\beta\sigma))^2$; double it for a central crack ($2a_c$).
- **Traps & conventions:** Mixing mm and m inside $\sqrt{\pi a}$ causes a $\sqrt{1000} \approx 31.6\times$ error.
- **Sanity check:** Typical structural steels have $K_{Ic}$ between $30$ and $150\ \text{MPa}\sqrt{\text{m}}$; critical crack lengths at working stresses are usually a few millimetres to tens of millimetres.

## Appendix A. Formula sheet

**Stress**

| Quantity | Formula | Notes |
|---|---|---|
| Normal stress | $\sigma = F/A$ | $A$ perpendicular to $F$ |
| Shear stress | $\tau = V/A$ | $A$ parallel to $V$ |
| Bearing stress | $\sigma_b = P/(d\,t)$ | projected area |
| Punching force | $F = \tau_{ult}\,\pi d\,t$ | round hole |
| Factor of safety | $N = \sigma_y/\sigma_w$ | ultimate strength for brittle materials |

**Strain and elastic constants**

| Quantity | Formula |
|---|---|
| Hooke's law | $\sigma = E\varepsilon$, $\tau = G\gamma$ |
| Linear strain | $\varepsilon = \Delta L/L$ |
| Axial deformation | $\delta = FL/(AE)$ |
| Poisson's ratio | $\nu = -\varepsilon_{\text{lateral}}/\varepsilon_{\text{linear}}$ |
| Bulk modulus | $K = \sigma/\varepsilon_v$ |
| Relations | $E = 2G(1+\nu) = 3K(1-2\nu) = 9KG/(3K+G)$ |

**Thermal, impact, energy**

| Quantity | Formula |
|---|---|
| Thermal deformation | $\delta_T = \alpha L \Delta T$ |
| Thermal stress, fully restrained | $\sigma = E\alpha\Delta T$ |
| Thermal stress, with a gap | $\sigma = E(\alpha L\Delta T - \text{gap})/L$ |
| Impact stress | $\sigma' = \sigma_{st}\left(1 + \sqrt{1 + 2h/\delta_{st}}\right)$ |
| Modulus of resilience | $U_r = \sigma_y^2/(2E)$ |

**Torsion and bending**

| Quantity | Formula |
|---|---|
| Torsional shear stress | $\tau = Tr/J$; solid: $16T/(\pi d^3)$ |
| Polar moment | solid $\pi d^4/32$; hollow $\pi(d_o^4 - d_i^4)/32$ |
| Angle of twist | $\theta = TL/(JG)$, radians |
| Series shafts | $T$ equal, $\theta$ adds |
| Parallel shafts | $\theta$ equal, $T$ adds, $T_1/T_2 = J_1G_1/(J_2G_2)$ for equal lengths |
| Bending stress | $\sigma_b = Mc/I$; solid round: $32M/(\pi d^3)$ |

**Cyclic stress**

| Quantity | Formula |
|---|---|
| Mean stress | $\sigma_m = (\sigma_{max} + \sigma_{min})/2$ |
| Alternating stress | $\sigma_a = (\sigma_{max} - \sigma_{min})/2$ |

**Static failure theories and fracture mechanics**

| Quantity | Formula |
|---|---|
| Principal stresses (2D) | $\sigma_{1,2} = \dfrac{\sigma_x + \sigma_y}{2} \pm \sqrt{\left(\dfrac{\sigma_x - \sigma_y}{2}\right)^2 + \tau_{xy}^2}$ |
| Absolute max shear stress (3D) | $\tau_{\max,\text{abs}} = (\sigma_A - \sigma_C)/2$, with $\sigma_A \ge \sigma_B \ge \sigma_C$ |
| Tresca (MSST, ductile) | $\sigma_A - \sigma_C = S_y/N$; pure shear $S_{ys} = 0.500\,S_y$ |
| von Mises (DET, ductile) | $\sigma' = \sqrt{\sigma_1^2 - \sigma_1\sigma_2 + \sigma_2^2} = \sqrt{\sigma^2 + 3\tau^2} = S_y/N$; pure shear $S_{ys} = 0.577\,S_y$ |
| Rankine (MNST, brittle) | $\sigma_1 = S_{ut}/N$ or $|\sigma_3| = S_{uc}/N$; shaft $\sigma_{\max} = \tfrac{1}{2}(\sigma + \sqrt{\sigma^2 + 4\tau^2})$ |
| Brittle Coulomb-Mohr (4th quad.) | $\sigma_A/S_{ut} - \sigma_C/S_{uc} = 1/N$ ($\sigma_A \ge 0 \ge \sigma_C$) |
| Saint-Venant (max strain) | $\sigma_1 - \nu(\sigma_2 + \sigma_3) = S_y/N$ |
| Mode I stress intensity factor | $K_I = \beta\,\sigma\sqrt{\pi a}$; $n_f = K_{Ic}/K_I$; $a_c = (1/\pi)[K_{Ic}/(\beta\sigma)]^2$ |

## Appendix B. Board traps

1. **Shear area in punching is $\pi d t$**, the wall of the slug, not the face of the punch $\pi d^2/4$.
2. **Bearing area is the projected rectangle $d\,t$**, not half the cylinder surface.
3. **Single and double shear:** a pin through a clevis is sheared on two sections; halve the stress.
4. **N and mm give MPa.** Convert kN to N and m to mm before substituting; torque in N·m must become N·mm.
5. **Thermal stress needs restraint.** A free bar has zero stress at any temperature. With a gap, subtract the gap first.
6. **Thermal stress does not depend on length** when the restraint is complete; with a gap it does.
7. **Suddenly applied load gives twice the static stress**, not the static stress.
8. **Factor of safety is based on yield for ductile materials and on ultimate strength for brittle ones.** Read which strength the problem gives.
9. **Poisson's ratio relates strains, not stresses**, and the diameter change is $\nu\varepsilon d$, not $\nu\varepsilon L$.
10. **Angle of twist comes out in radians.**
11. **Parallel shafts share torque by $JG$**, not equally and not by area.
12. **In SAE numbers the last two digits are hundredths of a percent of carbon:** 1020 has 0.20 % C, not 20 %.
13. **Endurance limit belongs to ferrous metals.** Aluminium and copper have fatigue strength at a stated life only.
14. **Resilience is energy to yield; toughness is energy to fracture.**
15. **Brass is copper-zinc; bronze is copper-tin.**
16. **Hardness resists indentation; toughness absorbs energy.** A hard material is usually not tough.
17. **Never omit $\sigma_3 = 0$ in plane-stress Tresca checks.** When $\sigma_1$ and $\sigma_2$ have the same sign, $\tau_{\max,\text{abs}} = \max(|\sigma_1|, |\sigma_2|)/2$.
18. **Pure shear yield limit depends on the theory:** Tresca uses $S_{ys} = 0.500\,S_y$; von Mises (Distortion Energy / Octahedral Shear) uses $S_{ys} = 0.577\,S_y$.
19. **Match the failure theory to the material:** Tresca and von Mises belong to ductile materials ($S_y$); Rankine and Brittle Coulomb-Mohr belong to brittle materials ($S_{ut}, S_{uc}$).
20. **Sign in Brittle Coulomb-Mohr:** because $\sigma_C < 0$ in the fourth quadrant, $-\sigma_C/S_{uc}$ is positive and adds to $\sigma_A/S_{ut}$.
21. **Crack length $a$ in $K_I = \beta\sigma\sqrt{\pi a}$:** use half-length for a central crack, full length for an edge crack, and convert millimetres to metres when $K_{Ic}$ is in $\text{MPa}\sqrt{\text{m}}$.

## Appendix C. Source index

**Mallare, Lesson 01 Introduction to Machine Design v1.5**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Faires quotation | not used (decorative) |
| 3 to 4 | Why study machine design; FEA needs fundamentals | not used (course context) |
| 5 | Grading system and final project | not used (course administration) |
| 6 | Concept of stress, normal stress, stress and pressure | 1.1, 1.2 |
| 7 to 8 | Tensile, compressive and shear stress; classification | 1.2 |
| 9 | Hooke's law, Young's modulus, shear modulus | 2.1 |
| 10 to 11 | Bearing stress | 1.3 |
| 12 | Stress-strain diagram | 3.1 |
| 13 | Factor of safety and working stress | 3.2 |
| 14 | Thermal expansion and stress | 4 |
| 15 | Linear and lateral strain, Poisson's ratio | 2.2 |
| 16 | Volumetric strain and bulk modulus | 2.3 |
| 17 | Relations among E, G, K | 2.4 |
| 18 to 19 | Impact stress | 5.1 |
| 20 | Resilience and strain energy | 5.2 |
| 21 | Torsional shear stress and angle of twist | 6.1 |
| 22 | Shafts in series and parallel | 6.2 |
| 23 | Bending stress in straight beams | 7 |
| 24 | Fatigue and endurance limit | 8.1 |
| 25 | Completely reversed stress | 8.2 |
| 26 | Material selection strategy | 9.1 |
| 27 to 28 | Ferrous metals; SAE numbering chart | 9.3 |
| 29 | Non-ferrous metals overview | 9.4 |
| 30 | Non-metallic materials overview | 9.5, 9.7 |
| 31 | Hardness and toughness | 9.2 |
| 32 | Fatigue strength | 8.1 |
| 33 | Carbon spectrum of steels | 9.3 |
| 34 | SAE/AISI designation | 9.3 |
| 35 | Heat treatment | 9.3 |
| 36 | Ferrous applications | 9.3 |
| 37 | Aluminium alloys | 9.4, 8.1 |
| 38 | Copper, brass and bronze | 9.4 |
| 39 | Bearing metals (Babbitt) | 9.4 |
| 40 | Non-ferrous applications | 9.4 |
| 41 to 42 | Polymers, creep, 3D printing | 9.5 |
| 43 to 44 | Composites | 9.6 |
| 45 | Non-metallic applications | 9.6, 9.7 |
| 46 to 47 | Ceramics | 9.7 |
| 48 | Problem 1 | Worked Example 1 |
| 49 | Problem 2 | Worked Example 2 |
| 50 | Problem 3 | Worked Example 3 |
| 51 | Problem 4 | Worked Example 4 |
| 52 | Problem 5 | Worked Example 5 |
| 53 | End slide | not used (title) |

**Mallare, Lesson 01 Lecture Notes Examples**

| Problem | Content | Section |
|---|---|---|
| 1 | Punch press, solution steps | Worked Example 1 |
| 2 | Partially restrained thermal stress | Worked Example 2 |
| 3 | Elastic constants | Worked Example 3 |
| 4 | Composite shaft in parallel | Worked Example 4 |
| 5 | Superimposed cyclic and static stress | Worked Example 5 |

**Additional textbook references (Static Failure Theories and Fracture Mechanics)**

| Reference | Content | Section |
|---|---|---|
| Budynas & Nisbett, *Shigley's Mechanical Engineering Design* (11th ed.), Ch. 5 | Principal stresses, Tresca, von Mises, Coulomb-Mohr, Rankine, LEFM ($K_I, K_{Ic}, a_c$) | Lecture additions, Worked Examples 6 to 9 |
| Khurmi & Gupta, *A Textbook of Machine Design*, Ch. 5 | Theories of failure (Guest, Rankine, Saint-Venant, Hencky-von Mises) | Lecture additions |

**Added figure specification**

| File | Basis | Placement |
|---|---|---|
| `14.1-18-static-failure-envelopes.webp` | Normalized plane-stress yield/fracture loci ($\sigma_1/S_y$ vs. $\sigma_2/S_y$): von Mises ellipse, Tresca hexagon, Rankine square, and pure-shear line $\sigma_2 = -\sigma_1$ marking $0.500\,S_y$ and $0.577\,S_y$ | Lecture additions (Static failure theories) |

[^carbon-ranges]: The lecture gives two sets of limits. The text of slide 33 uses below 0.3 % for low-carbon and 0.6 to 1.5 % for high-carbon and tool steel, and does not give a range for medium-carbon steel. The classification chart pictured on the same slide uses 0.05 to 0.25 % (low), 0.25 to 0.55 % (medium) and 0.55 to 1.0 % (high). Both are in common use; the boundaries are conventions, not physical limits. The table here follows the slide text and places medium-carbon steel in the gap between its two stated ranges. *(Mallare L01, slide 33)*

[^gap-length]: The solution divides by the original length, 2000 mm. Strictly, the bar is compressed back from its free expanded length to 2000.5 mm, which gives 82.98 MPa. The difference is 0.02 %, and 83 MPa is the expected answer. *(Mallare L01 Examples, Problem 2)*
