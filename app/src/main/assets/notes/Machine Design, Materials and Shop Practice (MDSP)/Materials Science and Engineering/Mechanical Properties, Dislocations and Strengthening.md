---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Materials Science and Engineering
topic: "Material properties & testing"
subtopic:
  - Mechanical properties
  - "Hardness & destructive testing"
concepts:
  - Engineering and true stress-strain, necking, ductility, resilience and toughness
  - Brinell, Rockwell, Vickers, Knoop, Shore and Mohs hardness
  - Charpy and Izod impact tests, ductile-to-brittle transition temperature
  - Ductile and brittle fracture, stress concentration, Griffith criterion, fracture toughness
  - Fatigue, S-N curve, endurance limit, Goodman relation, Paris law
  - Creep, Larson-Miller parameter, stress rupture
  - Slip systems, critical resolved shear stress, Schmid's law, twinning
  - Strengthening by grain size (Hall-Petch), solid solution, strain hardening
  - Recovery, recrystallization, grain growth, cold and hot working
sources:
  - "Callister and Rethwisch, Materials Science and Engineering: An Introduction, chapters on Mechanical Properties of Metals, Dislocations and Strengthening Mechanisms, and Failure"
  - "Askeland, The Science and Engineering of Materials, chapters on Mechanical Properties, Strain Hardening and Annealing, and Fracture, Fatigue and Creep"
  - "Smith and Hashemi, Foundations of Materials Science and Engineering"
  - "Faires, Design of Machine Elements, materials chapter"
status: unread
board-subject: MD
tags:
  - materials-science
  - mechanical-properties
  - hardness
  - fatigue
  - creep
  - strengthening
semester: 3rd Year - 2nd Semester
needs:
  - "[[Imperfections and Diffusion in Solids]]"
  - "[[Stress, Strain and Mechanical Properties]]"
---

# Mechanical Properties, Dislocations and Strengthening

> [!abstract] Overview
> - **Section 1:** the tensile test read as a materials property: engineering and true stress and strain, necking, ductility, resilience and toughness, with the typical values the board quotes.
> - **Section 2:** hardness: Brinell, Rockwell, Vickers, Knoop, Shore and Mohs, and the hardness-to-strength relation.
> - **Sections 3 and 4:** impact testing and the ductile-to-brittle transition, then fracture: ductile and brittle surfaces, stress concentration, the Griffith criterion and fracture toughness.
> - **Sections 5 and 6:** fatigue (S-N curve, endurance limit, mean stress, crack growth) and creep (three stages, Arrhenius rate, Larson-Miller).
> - **Section 7:** plastic deformation at the crystal level: slip, slip systems, Schmid's law and twinning.
> - **Sections 8 and 9:** the strengthening mechanisms (grain size, solid solution, strain hardening) and what annealing does to a cold-worked metal (recovery, recrystallization, grain growth).
> - **Worked examples:** fourteen, every number recomputed in Python.

**Sources.** Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, cited *(Callister, Mechanical Properties)*, *(Callister, Strengthening)* and *(Callister, Failure)* by chapter title. Askeland, *The Science and Engineering of Materials*, cited *(Askeland, Mechanical Properties)*, *(Askeland, Strain Hardening)* and *(Askeland, Fracture)*. Smith and Hashemi, *Foundations of Materials Science and Engineering*, cited *(Smith and Hashemi)*. Faires, *Design of Machine Elements*, materials chapter, cited *(Faires, Materials)* for the definitions the Philippine board follows. Chapter numbers and page numbers vary with the edition and are not given. Property values are commonly printed textbook values, rounded; the books differ in the third digit. Worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 to 4 are the mechanical tests and what they measure; Sections 5 and 6 cover failure under repeated and sustained load; Sections 7 to 9 explain why metals deform the way they do and how that is controlled. Most board items are identification (which test, which property, which treatment); the calculations fall into a few types, each collected in the Solving Guide: true stress and strain, hardness numbers, Charpy energy, critical flaw size, S-N and Goodman, creep rate and Larson-Miller, Schmid factor, Hall-Petch, percent cold work, and recrystallization temperature. The stress-strain basics (Hooke's law, offset yield, factor of safety) are in [[Stress, Strain and Mechanical Properties]]; this pack adds what the materials side needs on top of them. The dislocation itself is described in [[Imperfections and Diffusion in Solids]], and the heat treatments that use these mechanisms (hardening, tempering, precipitation hardening) are in [[Phase Diagrams, Phase Transformations and Heat Treatment]].

**Assumed background.** Crystal structures, close-packed planes and directions, and Miller indices ([[Atomic Structure, Bonding and Crystallography]]); edge and screw dislocations, the Burgers vector, grain boundaries and the ASTM grain size number ([[Imperfections and Diffusion in Solids]]); stress, strain and Hooke's law ([[Stress, Strain and Mechanical Properties]]); the logarithm and exponential functions ([[Chemistry for Engineers Overview]] for the chemistry background).

---

## 1. The tensile test as a materials property

A standard specimen is pulled at a slow, steady rate while the load and the extension of a gauge length are recorded. The result is the engineering stress-strain curve; the definitions and the named points (proportional limit, elastic limit, yield, ultimate, rupture) are in [[Stress, Strain and Mechanical Properties#7. The tensile test and the stress-strain diagram|Section 7 of D3B.2]]. This section adds the **materials** viewpoint: why the curves differ between material classes, what the true curve is, and which numbers describe a material rather than a specimen.

![[4.3-02-material-curve-shapes.png|640]]
*Tensile curves of the four classes the board contrasts: a ductile steel with a yield point, an aluminium alloy with none, gray cast iron, and glass (schematic). Callister, Mechanical Properties; Askeland, Mechanical Properties.*

> [!tip] Quick fact
> - **Stiffness** (resistance to elastic deformation) is the modulus $E$, set by the **bonding**, not by heat treatment or alloying. Steel is stiff at 207 GPa whether it is soft or hardened *(Faires, Materials)*.
> - **Strength** (stress to cause plastic flow or fracture) is structure-sensitive: it changes with grain size, cold work, alloying and heat treatment.
> - **Ductility** is the plastic strain at fracture; **malleability** is the ability to be hammered or rolled into sheet; **plasticity** is permanent deformation without fracture; **brittleness** is fracture with no appreciable deformation.
> - **Elasticity** is the ability to return to the original shape on unloading; a material may be elastic but not linear (rubber).
> - A rule of thumb: a metal with **less than about 5 % elongation** in a tensile test is regarded as brittle *(Faires, Materials)*.

### 1.1 Typical elastic constants

| Material | $E$, GPa | $E$, $10^6$ psi | Poisson's ratio $\nu$ |
|---|---|---|---|
| Steel (all grades) | 207 | 30 | 0.30 |
| Gray cast iron | 70 to 140 | 10 to 20 | 0.25 to 0.27 |
| Copper | 110 | 16 | 0.34 |
| Brass (70-30) | 97 | 14 | 0.34 |
| Titanium | 107 | 15.5 | 0.34 |
| Aluminium | 69 | 10 | 0.33 |
| Magnesium | 45 | 6.5 | 0.29 |
| Tungsten | 407 | 59 | 0.28 |

*(rounded textbook values; Callister, Mechanical Properties; Faires, Materials)*

The board quotes the modulus of ordinary steel as 28 to 31 million psi (29 to 30 is the usual design value) and Poisson's ratio as 0.27 to 0.30 for steel, 0.25 to 0.27 for cast iron, 0.30 to 0.33 for aluminium and titanium, and 0.35 to 0.45 for materials such as lead and many polymers *(Faires, Materials)*. For an isotropic solid $\nu$ lies between 0 and 0.5; $\nu=0.5$ means no volume change in the elastic range.

### 1.2 Engineering and true stress and strain

The engineering quantities divide by the **original** area $A_0$ and length $L_0$. Once the specimen starts to neck, these no longer describe what the metal itself experiences, because the area at the neck is smaller than $A_0$. The **true** quantities use the instantaneous area $A$ and length $L$.

> [!info] True stress and true strain
> **True stress** is the load divided by the instantaneous cross-sectional area; **true strain** is the integral of $dL/L$:
>
> $$\sigma_T=\frac{F}{A}\qquad \varepsilon_T=\ln\frac{L}{L_0}=\ln\frac{A_0}{A}$$
>
> Up to the onset of necking the volume is constant ($A_0L_0=AL$), which gives
>
> $$\sigma_T=\sigma(1+e)\qquad \varepsilon_T=\ln(1+e)$$
>
> with $\sigma=F/A_0$ and $e=\Delta L/L_0$ the engineering stress and strain. These conversions fail after necking begins, because the strain is no longer uniform along the gauge length.
>
> *(Callister, Mechanical Properties)*

Two consequences are worth remembering. First, $\sigma_T>\sigma$ always, and $\varepsilon_T<e$ always, in tension. Second, the true stress keeps **rising** all the way to fracture, while the engineering stress falls after the ultimate point; the apparent "weakening" of the engineering curve is a result of dividing by the wrong area. For small strains (below about 0.02) the two sets of numbers agree within 2 %.

![[4.3-01-engineering-vs-true-curve.png|640]]
*Engineering and true curves of a ductile steel (schematic, $K$ = 900 MPa, $n$ = 0.22). The two curves separate as strain grows; the true stress rises monotonically while the engineering stress passes a maximum at the neck.*

In the plastic range up to necking, the true curve of many metals follows a power law:

$$\sigma_T=K\varepsilon_T^{\,n}$$

where $K$ is the **strength coefficient** (the true stress at $\varepsilon_T=1$) and $n$ is the **strain-hardening exponent**, typically 0.1 to 0.5 for metals. A high $n$ means the metal hardens rapidly as it is deformed. Setting the slope of the load curve to zero shows that **necking begins when the true strain equals $n$**:

$$\varepsilon_T(\text{at UTS})=n$$

> [!example] Worked Example 1. Engineering to true stress and strain (board-style, Callister Mechanical Properties relations)
> A round bar of 12.8 mm diameter and 50.0 mm gauge length carries 76 kN. The gauge length has increased to 53.0 mm and the bar has not yet necked. Find the engineering and true stress and strain, and the elastic strain recovered if the load is removed ($E=207$ GPa).
>
> **Basis:** volume constant before necking; the elastic recovery on unloading is $\sigma/E$ (unloading follows a line parallel to the elastic line).
>
> **Engineering values.**
>
> $A_0=\dfrac{\pi}{4}(12.8)^2=128.68\ \text{mm}^2$
>
> $\sigma=\dfrac{F}{A_0}=\dfrac{76\,000\ \text{N}}{128.68\ \text{mm}^2}=590.6\ \text{MPa}$
>
> $e=\dfrac{53.0-50.0}{50.0}=0.060$
>
> **True values.**
>
> $\sigma_T=\sigma(1+e)=590.6(1.060)=626.1\ \text{MPa}$
>
> $\varepsilon_T=\ln(1.060)=0.0583$
>
> Check by the area: $A=A_0L_0/L=128.68(50/53)=121.4\ \text{mm}^2$, $F/A=626.1$ MPa.
>
> **Elastic recovery.** $\varepsilon_{el}=\sigma/E=590.6/207\,000=0.00285$
>
> > [!success] Answer
> > $\sigma=590.6$ MPa, $e=0.060$; $\sigma_T=626.1$ MPa, $\varepsilon_T=0.0583$; elastic strain recovered 0.00285 (0.285 %), the rest of the extension is permanent.

> [!example] Worked Example 2. Necking and the ultimate strength from $K$ and $n$ (board-style)
> A steel has $K=900$ MPa and $n=0.22$. Find the true strain and the engineering strain at the onset of necking, the true and the engineering ultimate tensile strength, and the true stress at $\varepsilon_T=0.15$.
>
> **Basis:** $\sigma_T=K\varepsilon_T^{\,n}$ up to necking; necking at $\varepsilon_T=n$.
>
> $\varepsilon_T=n=0.22$
>
> $e=e^{\varepsilon_T}-1=e^{0.22}-1=0.246$
>
> $\sigma_{T}=K n^{\,n}=900(0.22)^{0.22}=900(0.7167)=645.0\ \text{MPa}$
>
> $\sigma_{UTS}=\dfrac{\sigma_T}{1+e}=\dfrac{645.0}{1.246}=517.6\ \text{MPa}$
>
> $\sigma_T(0.15)=900(0.15)^{0.22}=900(0.6588)=592.9\ \text{MPa}$
>
> > [!success] Answer
> > Necking at $\varepsilon_T=0.22$ ($e=24.6$ %); true UTS 645 MPa; engineering UTS **518 MPa**; $\sigma_T$ at $\varepsilon_T=0.15$ is 593 MPa.

### 1.3 Ductility, resilience and toughness

> [!info] Ductility
> **Ductility** is the degree of plastic deformation at fracture, measured two ways:
>
> $$\%EL=\frac{L_f-L_0}{L_0}\times100\qquad \%RA=\frac{A_0-A_f}{A_0}\times100$$
>
> $\%EL$ is the permanent extension of the gauge length after fracture (it depends on the gauge length used, so the gauge length is quoted: "20 % in 2 in."); $\%RA$ is the **reduction of area** at the fracture section and does not depend on gauge length. Cast iron has a $\%RA$ of about 0; mild steel's is over 50 %.
>
> *(Callister, Mechanical Properties; Faires, Materials)*

Elongation includes the local extension in the neck, which is why a short gauge length gives a larger percentage than a long one. Reduction of area is the better measure of the metal itself.

> [!info] Resilience and toughness
> **Resilience** is the capacity of a material to absorb energy when deformed **elastically** and to release it on unloading. The **modulus of resilience** is the strain energy per unit volume up to yield:
>
> $$U_r=\int_0^{\varepsilon_y}\sigma\,d\varepsilon=\frac{\sigma_y^2}{2E}$$
>
> **Toughness** is the energy per unit volume absorbed **up to fracture**, the whole area under the stress-strain curve. For a ductile metal it is approximately the average of yield and ultimate strength times the strain at fracture. A tough material is both strong and ductile; a brittle ceramic can be strong but is not tough.
>
> *(Callister, Mechanical Properties)*

"Toughness" is also used for the energy absorbed in an impact test (Section 3), which is a different quantity measured at a high strain rate on a notched specimen.

> [!example] Worked Example 3. Ductility and resilience (board-style)
> A 12.8 mm diameter steel specimen with 50.8 mm gauge length breaks with a final gauge length of 65.0 mm and a fracture diameter of 8.2 mm. Its yield strength is 350 MPa and $E=207$ GPa. Find $\%EL$, $\%RA$, the true fracture strain and the modulus of resilience.
>
> $\%EL=\dfrac{65.0-50.8}{50.8}\times100=27.95\ \%$
>
> $\%RA=\dfrac{12.8^2-8.2^2}{12.8^2}\times100=\dfrac{163.84-67.24}{163.84}\times100=58.96\ \%$
>
> $\varepsilon_{T,f}=\ln\dfrac{A_0}{A_f}=\ln\dfrac{12.8^2}{8.2^2}=0.891$
>
> $U_r=\dfrac{\sigma_y^2}{2E}=\dfrac{(350\ \text{MPa})^2}{2(207\,000\ \text{MPa})}=0.296\ \text{MJ/m}^3$
>
> > [!success] Answer
> > $\%EL=28.0$ %, $\%RA=59.0$ %, $\varepsilon_{T,f}=0.891$, $U_r=0.296$ MJ/m$^3$ (296 kJ/m$^3$). The true fracture strain (0.891) is far larger than the engineering elongation (0.28), because most of the plastic strain is concentrated in the neck.

> [!tip] Quick fact
> - Resilience $=\sigma_y^2/2E$: **raising the yield strength raises resilience**; raising $E$ lowers it. Spring steel is chosen for high $\sigma_y$.
> - Hardness, strength and ductility are **not** the same property; **hardened steel is strong but has lower ductility and toughness**.
> - Temperature and rate: lowering the temperature **raises** the yield and ultimate strength of most metals (0 to $-150$ deg C); a higher strain rate **raises** the ultimate strength of low-carbon steel *(Faires, Materials)*.
> - Ultimate **compressive** strength of ductile metals is not a meaningful value (the specimen bulges); of brittle metals (cast iron) it is **much larger** than the tensile strength, and a brittle prism fails by **shear along an oblique plane**.

---

## 2. Hardness

**Hardness** is the resistance of a material to localized plastic deformation, usually by an indenter. It is cheap to measure, nearly non-destructive, and tracks the tensile strength of steels closely, which is why it is the routine check on heat-treated parts. All the indentation tests press a hard indenter into the surface under a fixed load and measure either the size or the depth of the impression.

> [!tip] Quick fact
> - **Brinell** (HB or BHN): hardened steel or carbide **ball**, 10 mm, 3000 kgf for steel, 500 kgf for soft metals; read the **diameter** of the impression.
> - **Rockwell** (HR): **depth** of penetration under a major load after a minor load; read directly on a dial. Faster than Brinell and the usual commercial test. Scales: **B** (1/16 in ball, 100 kgf) for soft steel and brass; **C** (diamond cone, 150 kgf) for hardened steel.
> - **Vickers** (HV), also **diamond pyramid hardness (DPH)**: square diamond pyramid, **136 deg** between faces, loads 1 to 120 kgf; read the **diagonal**.
> - **Knoop** (HK): elongated rhombic diamond, **172.5 deg and 130 deg**, loads under 1 kgf; **microhardness**, thin layers, brittle materials.
> - **Shore scleroscope**: height of **rebound** of a diamond-tipped hammer dropped from a fixed height (drop and rebound method).
> - **Mohs scale**: scratch hardness of minerals, 1 (talc) to 10 (diamond): talc 1, gypsum 2, calcite 3, fluorite 4, **apatite 5**, orthoclase 6, quartz 7, topaz 8, corundum 9, diamond 10.
> - **Charpy and Izod are impact tests, not hardness tests.**

![[4.3-03-hardness-indenters.png|700]]
*Indenters and the quantity each test reads: Brinell (impression diameter $d$), Vickers (diagonals), Knoop (long diagonal), Rockwell (net depth $t$). Callister, Mechanical Properties.*

### 2.1 Brinell hardness

The Brinell number is the load divided by the **curved area** of the spherical impression:

$$HB=\frac{P}{\pi Dh}=\frac{2P}{\pi D\left(D-\sqrt{D^2-d^2}\right)}$$

with $P$ in kgf and $D$, $d$ in mm, so $HB$ is in kgf/mm$^2$ (the unit is usually dropped). The test is valid only if $d$ lies between $0.25D$ and $0.5D$; otherwise change the load. Standard practice holds the load 10 to 15 s for steel and about 30 s for soft metals, and the specimen thickness must be at least ten times the depth of the impression. The ball flattens on very hard steel, so Brinell is limited to about 450 HB with a steel ball (650 with carbide).

**Hardness and tensile strength.** For **steels**, the ultimate tensile strength is nearly proportional to the Brinell number:

$$\text{UTS (MPa)}\approx3.45\,HB\qquad \text{UTS (psi)}\approx500\,HB$$

*(Callister, Mechanical Properties; Faires, Materials)*. The relation is an empirical fit for steels and is not a law; other metals follow different constants.

![[4.3-04-hardness-tensile-strength.png|560]]
*Steel tensile strength from Brinell hardness with the two units of the relation; the marked point is Worked Example 4.*

> [!example] Worked Example 4. Brinell number and tensile strength (board-style)
> A 10 mm ball under a 3000 kgf load leaves an impression of 4.20 mm diameter on a steel part. Find the Brinell number, check that the test is valid, and estimate the tensile strength. What impression diameter corresponds to HB 250?
>
> **Basis:** $HB=2P/[\pi D(D-\sqrt{D^2-d^2})]$, UTS $\approx3.45\,HB$ MPa for steel.
>
> $d/D=4.20/10=0.42$, inside 0.25 to 0.5, valid.
>
> $\sqrt{D^2-d^2}=\sqrt{100-17.64}=9.0752\ \text{mm}$
>
> $HB=\dfrac{2(3000)}{\pi(10)(10-9.0752)}=\dfrac{6000}{29.05}=206.5$
>
> $\text{UTS}\approx3.45(206.5)=712.5\ \text{MPa}\qquad(500(206.5)=103\,300\ \text{psi})$
>
> For $HB=250$: $D-\sqrt{D^2-d^2}=\dfrac{2P}{\pi D\,HB}=\dfrac{6000}{\pi(10)(250)}=0.7639$, so $\sqrt{D^2-d^2}=9.2361$ and $d=\sqrt{100-85.31}=3.83$ mm.
>
> > [!success] Answer
> > $HB=206.5$ (valid, $d/D=0.42$); UTS $\approx$ **713 MPa** (103 ksi); $HB$ 250 corresponds to $d=3.83$ mm.

### 2.2 Rockwell, Vickers and Knoop

**Rockwell.** A minor load of 10 kgf seats the indenter and sets the zero; the major load is then applied and removed, and the **permanent increase in depth** $t$ under the minor load again is converted to a number. For the diamond-cone scales (A, C, D) $HR=100-t/0.002$ mm, and for the ball scales (B, F, G and the like) $HR=130-t/0.002$ mm; one Rockwell point is 0.002 mm of depth. The scale letters fix the indenter and the major load:

| Scale | Indenter | Major load, kgf | Typical use |
|---|---|---|---|
| A | diamond cone | 60 | cemented carbides, thin hard steel |
| B | 1/16 in ball | 100 | soft steel, brass, aluminium alloys |
| C | diamond cone | 150 | hardened steel, tempered martensite |
| D | diamond cone | 100 | thin hardened steel, case-hardened |
| E | 1/8 in ball | 100 | cast iron, aluminium, bearing metals |
| 15N, 30N, 45N | diamond cone | 15, 30, 45 (minor 3) | superficial: thin sheet, thin cases |

*(Callister, Mechanical Properties; ASTM E18)*

A Rockwell C reading is meaningful from about 20 to 70; below about HRC 20 use the B scale. Cases produced by carburizing are normally specified as HRC 55 to 60.

**Vickers.** $HV=1.854\,P/d^2$ with $P$ in kgf and $d$ the **mean of the two diagonals** in mm. The 136 degree angle was chosen so that the Vickers number agrees with Brinell for loads that give $d/D=0.375$; below about 350 the two numbers are nearly equal. The impression is geometrically similar at every load, so the number does not depend on load, and one scale spans soft and hard materials.

**Knoop.** $HK=14.229\,P/L^2$ with $P$ in kgf and $L$ the long diagonal in mm. The impression is shallow (depth about 1/30 of the long diagonal), suited to thin sections, coatings, case depth traverses and brittle materials.

> [!example] Worked Example 5. Vickers, Knoop and Rockwell numbers (board-style)
> (a) A 30 kgf Vickers load gives diagonals averaging 0.40 mm. (b) A 0.5 kgf Knoop load gives a long diagonal of 0.150 mm. (c) A Rockwell C test shows a permanent depth increase $t=0.080$ mm. (d) A Rockwell B test shows $t=0.100$ mm. (e) What mean diagonal does HV 300 give at 10 kgf?
>
> (a) $HV=\dfrac{1.854(30)}{(0.40)^2}=\dfrac{55.62}{0.16}=347.6$
>
> (b) $HK=\dfrac{14.229(0.5)}{(0.150)^2}=\dfrac{7.1145}{0.0225}=316.2$
>
> (c) $HRC=100-\dfrac{0.080}{0.002}=100-40=60$
>
> (d) $HRB=130-\dfrac{0.100}{0.002}=130-50=80$
>
> (e) $d=\sqrt{\dfrac{1.854(10)}{300}}=0.2486$ mm
>
> > [!success] Answer
> > $HV$ 347.6; $HK$ 316; HRC 60; HRB 80; $d=0.249$ mm.

### 2.3 Conversion and the hardness of microstructures

The scales are not related by formula but by empirical tables for each material class. Approximate conversions for non-austenitic steels *(ASTM E140, rounded)*:

| HRC | HV | HB (3000 kgf) |
|---|---|---|
| 20 | 238 | 226 |
| 30 | 302 | 286 |
| 40 | 392 | 371 |
| 50 | 513 | 481 |
| 60 | 697 | (beyond the Brinell range) |

The hardness of the steel microstructures rises in the order **ferrite < pearlite < bainite < tempered martensite < martensite**, and **martensite is the hardest of the structures obtained by heat treating steel** (about HRC 65 at high carbon). Cementite is harder than any of them but is brittle. The reasons, and how to produce each structure, are in [[Phase Diagrams, Phase Transformations and Heat Treatment]].[^microhardness]

> [!question] Theory check
> A hardness value is a **composite** response: it measures resistance to indentation, which combines yield strength, strain hardening and elastic recovery, not any single property. That is why the rule UTS $\approx3.45\,HB$ holds for steels of similar work-hardening behaviour and fails for metals that harden differently.

---

## 3. Impact testing and the ductile-to-brittle transition

A metal that stretches 30 % in a slow tensile test can shatter with little plastic deformation when struck suddenly at low temperature in the presence of a notch. **Impact testing** measures the energy absorbed when a notched bar is broken by a single blow from a swinging pendulum. It measures **toughness** under high strain rate and triaxial notch stress.

> [!tip] Quick fact
> - **Charpy** and **Izod** are impact tests (distinct from hardness tests).
> - **Charpy:** 10 $\times$ 10 $\times$ 55 mm bar, **simply supported** horizontally, 2 mm deep **45 deg V-notch**; pendulum strikes **opposite** the notch *(ASTM E23; Callister, Failure)*.
> - **Izod:** 10 $\times$ 10 $\times$ 75 mm bar, **cantilever** clamped vertically; pendulum strikes the **notched side**, 22 mm above the vise *(Askeland, Mechanical Properties)*.
> - **Nil-ductility temperature (NDT) / DBTT:** temperature at which absorbed energy falls below a threshold, commonly **15 ft-lb (about 20 J)** or **27 J**, or the **mid-energy** between upper and lower shelves.
> - **BCC steels** show a sharp DBTT; **FCC metals** (Al, Cu, austenitic stainless steel) stay ductile at cryogenic temperatures *(Callister, Failure)*.

### 3.1 Charpy and Izod pendulum impact tests

A pendulum of mass $m$ and arm length $L$ drops from angle $\alpha$ (from the downward vertical), breaks the specimen, and rises to follow-through angle $\beta$. Neglecting friction, the absorbed energy equals the potential energy loss:

$$E_{\text{abs}} = m g L (\cos\beta - \cos\alpha)$$

with $m$ in kg, $g = 9.81\ \text{m/s}^2$, $L$ in m, and $E_{\text{abs}}$ in J. A tough bar stops the pendulum early (small $\beta$); a brittle bar lets $\beta$ approach $\alpha$.

![[4.3-05-charpy-izod-test.png|640]]
*Pendulum machine angles $\alpha$ and $\beta$, with Charpy (simple beam, struck behind the notch) and Izod (cantilever, struck on the notched side) mountings. Callister, Failure.*

A V-notch concentrates axial stress and constrains transverse contraction, which creates **triaxial tension**. Combined with the high strain rate of impact, this raises the tensile stress needed for cleavage relative to the shear stress for slip.

### 3.2 The ductile-to-brittle transition temperature (DBTT)

Charpy curves for low-strength BCC steels show three regimes as temperature drops:
1. **Upper shelf:** high absorbed energy, dull fibrous fracture with microvoid dimples.
2. **Transition region:** steep drop in absorbed energy; mixed fibrous and cleavage facets.
3. **Lower shelf:** low absorbed energy (often under 20 J), bright granular cleavage fracture. At $-75\ ^\circ\text{C}$, the impact value of carbon steel drops sharply.

![[4.3-06-dbtt-curves.png|540]]
*Impact energy against temperature for low-strength BCC steel (sharp DBTT), high-strength steel (low upper shelf) and FCC metals (no transition). Callister, Failure.*

In **BCC** metals, lattice resistance to dislocation glide rises steeply at low temperature, so cleavage precedes yielding below the DBTT. In **FCC** metals, close-packed $\{111\}$ planes keep low glide resistance down to cryogenic temperatures. Raising carbon in steel **raises** DBTT; adding nickel or refining grain size **lowers** DBTT *(Callister, Failure)*.

> [!example] Worked Example 6. Charpy impact energy and DBTT (board-style)
> A Charpy pendulum ($m = 25.0\ \text{kg}$, $L = 0.80\ \text{m}$) drops from $\alpha = 140^\circ$ and swings to $\beta = 100^\circ$. Separately, Charpy tests on a steel give the table below. Find (a) $E_{\text{abs}}$, (b) the mid-energy DBTT, and (c) the 27 J transition temperature.
>
> | $T$ ($^\circ\text{C}$) | $-80$ | $-60$ | $-40$ | $-20$ | $0$ | $20$ | $40$ |
> |---|---|---|---|---|---|---|---|
> | $E$ (J) | $8$ | $10$ | $18$ | $42$ | $74$ | $110$ | $120$ |
>
> **Basis:** $E_{\text{abs}} = m g L (\cos\beta - \cos\alpha)$; linear interpolation.
>
> **(a) Pendulum energy.**
>
> $E_{\text{abs}} = (25.0\ \text{kg})(9.81\ \text{m/s}^2)(0.80\ \text{m})(\cos 100^\circ - \cos 140^\circ) = 196.2(0.59240) = 116.2\ \text{J}$
>
> **(b) Mid-energy DBTT.** $E_{\text{mid}} = (8 + 120)/2 = 64.0\ \text{J}$.
>
> | $T$ ($^\circ\text{C}$) | $E$ (J) |
> |---|---|
> | $-20$ | $42$ |
> | **$T_{\text{DBTT}}$** | **$64.0$** |
> | $0$ | $74$ |
>
> $f = \dfrac{64.0 - 42}{74 - 42} = 0.6875 \implies T_{\text{DBTT}} = -20 + 0.6875(20) = -6.25\ ^\circ\text{C}$
>
> **(c) 27 J temperature.**
>
> | $T$ ($^\circ\text{C}$) | $E$ (J) |
> |---|---|
> | $-40$ | $18$ |
> | **$T_{27\text{J}}$** | **$27$** |
> | $-20$ | $42$ |
>
> $f = \dfrac{27 - 18}{42 - 18} = 0.375 \implies T_{27\text{J}} = -40 + 0.375(20) = -32.5\ ^\circ\text{C}$
>
> > [!success] Answer
> > (a) $E_{\text{abs}} = 116.2\ \text{J}$; (b) mid-energy DBTT $= -6.3\ ^\circ\text{C}$; (c) $T_{27\text{J}} = -32.5\ ^\circ\text{C}$.

---

## 4. Fracture and fracture mechanics

**Fracture** is the separation of a solid into two or more pieces under stress. Fracture mechanics relates nominal stress, flaw size and material toughness.

> [!tip] Quick fact
> - **Ductile fracture:** appreciable plastic deformation, slow tearing, necking, **cup-and-cone** profile and dimpled surface *(Callister, Failure)*.
> - **Brittle fracture:** negligible deformation, rapid propagation, flat face, **cleavage** with **chevron markings** pointing to the origin.
> - **Transgranular** fracture cuts across grains; **intergranular** fracture follows grain boundaries.
> - **Plane-strain fracture toughness** $K_{Ic}$ ($\text{MPa}\sqrt{\text{m}}$) sets the critical flaw size for brittle fracture.

### 4.1 Ductile and brittle fracture

Ductile tension fracture proceeds in four steps: necking, microvoid nucleation at inclusions in the neck, void coalescence into an internal crack, and **45 deg shear-lip** separation into a **cup and cone**. Brittle fracture skips necking and propagates rapidly along cleavage planes (such as $\{100\}$ in BCC iron) with V-shaped **chevron markings** that point back to the crack origin.

![[4.3-07-fracture-modes.png|640]]
*Ductile cup-and-cone fracture stages (a to d) and flat brittle cleavage fracture with chevron markings. Callister, Failure.*

### 4.2 Stress concentration and the Griffith criterion

At the tip of an elliptical flaw of half-length $a$ (or edge length $a$) and tip radius $\rho_t$ under remote tension $\sigma_0$:

$$\sigma_m = 2\sigma_0\left(\frac{a}{\rho_t}\right)^{1/2} = K_t\,\sigma_0 \qquad K_t = 1 + 2\sqrt{\frac{a}{\rho_t}}$$

Ductile metals blunt sharp tips by local yielding, whereas brittle glasses retain atomically sharp tips. Griffith showed that a brittle crack propagates when released elastic energy exceeds the surface energy $2\gamma_s$ of the two new faces:

$$\sigma_f = \sqrt{\frac{2 E \gamma_s}{\pi a}}$$

### 4.3 Linear elastic fracture mechanics (LEFM)

Of the three crack modes (**Mode I** opening, **Mode II** sliding, **Mode III** tearing), Mode I governs most designs.

> [!info] Stress intensity factor and fracture toughness
> For Mode I loading, the near-tip elastic field is governed by the **stress intensity factor**:
>
> $$K_I = Y \sigma \sqrt{\pi a}$$
>
> where $a$ is the half-length of an internal crack (or full length of an edge crack) in metres, and $Y$ is a geometry factor ($Y \approx 1.0$ center, $1.12$ edge). Unstable fracture occurs at $K_I = K_{Ic}$:
>
> $$a_c = \frac{1}{\pi}\left(\frac{K_{Ic}}{Y\sigma}\right)^2 \qquad B \ge 2.5\left(\frac{K_{Ic}}{\sigma_y}\right)^2$$
>
> *(Callister, Failure; Askeland, Fracture)*

Thick plates ($B \ge 2.5(K_{Ic}/\sigma_y)^2$) enforce plane strain and yield the lower-bound toughness $K_{Ic}$. Ultra-high-strength alloys have lower $K_{Ic}$ and smaller critical flaw sizes $a_c$.

![[4.3-08-fracture-stress-crack-length.png|540]]
*Fracture stress $\sigma_c = K_{Ic}/(Y\sqrt{\pi a})$ against crack length ($Y = 1$) for 4340 steel ($K_{Ic} = 50\ \text{MPa}\sqrt{\text{m}}$) and 7075-T651 Al ($K_{Ic} = 24\ \text{MPa}\sqrt{\text{m}}$), with yield strengths dotted.*

> [!example] Worked Example 7. Critical flaw size, Griffith strength and stress concentration (board-style)
> (a) Find $a_c$ ($Y = 1.0$) at $\sigma = 0.5\sigma_y$ for 4340 steel ($K_{Ic} = 50\ \text{MPa}\sqrt{\text{m}}$, $\sigma_y = 1640\ \text{MPa}$) and 7075-T651 Al ($K_{Ic} = 24\ \text{MPa}\sqrt{\text{m}}$, $\sigma_y = 495\ \text{MPa}$).
> (b) For $a = 2.0\ \text{mm}$ and $Y = 1.1$, find $\sigma_c$ of both alloys.
> (c) Find the Griffith fracture stress of glass ($E = 70\ \text{GPa}$, $\gamma_s = 0.30\ \text{J/m}^2$) at $a = 1\ \mu\text{m}$ and $10\ \mu\text{m}$.
> (d) Find $K_t$ for a notch with $a = 0.50\ \text{mm}$ and $\rho_t = 0.005\ \text{mm}$.
>
> **Basis:** $a_c = (K_{Ic}/(Y\sigma))^2/\pi$; $\sigma_c = K_{Ic}/(Y\sqrt{\pi a})$; $\sigma_f = \sqrt{2E\gamma_s/(\pi a)}$; $K_t = 1 + 2\sqrt{a/\rho_t}$.
>
> **(a) Critical crack length.**
>
> 4340 ($\sigma = 820\ \text{MPa}$): $a_c = \dfrac{1}{\pi}\left(\dfrac{50}{1.0(820)}\right)^2 = 1.183\times 10^{-3}\ \text{m} = 1.18\ \text{mm}$
>
> 7075-T651 ($\sigma = 247.5\ \text{MPa}$): $a_c = \dfrac{1}{\pi}\left(\dfrac{24}{1.0(247.5)}\right)^2 = 2.993\times 10^{-3}\ \text{m} = 2.99\ \text{mm}$
>
> **(b) Fracture stress at $a = 0.002\ \text{m}$, $Y = 1.1$.**
>
> 7075-T651: $\sigma_c = \dfrac{24}{1.1\sqrt{\pi(0.002)}} = 275.3\ \text{MPa}$
>
> 4340: $\sigma_c = \dfrac{50}{1.1\sqrt{\pi(0.002)}} = 573.4\ \text{MPa}$
>
> **(c) Griffith glass strength.**
>
> $a = 1\ \mu\text{m}$: $\sigma_f = \sqrt{\dfrac{2(70\times 10^9\ \text{Pa})(0.30\ \text{J/m}^2)}{\pi(1\times 10^{-6}\ \text{m})}} = 115.6\ \text{MPa}$
>
> $a = 10\ \mu\text{m}$: $\sigma_f = \dfrac{115.6}{\sqrt{10}} = 36.6\ \text{MPa}$
>
> **(d) Stress concentration.** $K_t = 1 + 2\sqrt{0.50/0.005} = 21.0$ (or $2\sqrt{a/\rho_t} = 20.0$).
>
> > [!success] Answer
> > (a) $a_c = 1.18\ \text{mm}$ (4340) and $2.99\ \text{mm}$ (7075); (b) $\sigma_c = 275\ \text{MPa}$ (Al) and $573\ \text{MPa}$ (steel); (c) $115.6\ \text{MPa}$ ($1\ \mu\text{m}$) and $36.6\ \text{MPa}$ ($10\ \mu\text{m}$); (d) $K_t = 21.0$.

---

## 5. Fatigue

**Fatigue** is progressive failure under cyclic stresses below the static yield strength; it accounts for roughly 90 % of metallic service failures.

> [!tip] Quick fact
> - **Endurance limit ($S_e$):** stress amplitude below which **ferrous** alloys (steels) survive infinite cycles ($10^6$ to $10^7$ knee); for steels ($S_{ut} \le 1400\ \text{MPa}$), $S_e' \approx 0.5\,S_{ut}$ *(Callister, Failure)*.
> - **Nonferrous alloys** (Al, Cu, Mg) have **no endurance limit**; quote **fatigue strength** at $5\times 10^8$ cycles.
> - **Beachmarks** are macroscopic load-change bands; **striations** are microscopic single-cycle ridges seen in SEM.
> - **Low-cycle fatigue:** $N < 10^4$ to $10^5$ (plastic strain). **High-cycle fatigue:** $N > 10^5$ (elastic nominal strain).

### 5.1 Stress cycles and $S$-$N$ behavior

A cyclic stress between $\sigma_{\max}$ and $\sigma_{\min}$ has:

$$\sigma_m = \frac{\sigma_{\max} + \sigma_{\min}}{2} \qquad \sigma_a = \frac{\sigma_{\max} - \sigma_{\min}}{2} \qquad \Delta\sigma = 2\sigma_a \qquad R = \frac{\sigma_{\min}}{\sigma_{\max}}$$

Standard cycles are **completely reversed** ($R = -1$, $\sigma_m = 0$), **repeated** ($R = 0$, $\sigma_{\min} = 0$), and **general fluctuating** ($\sigma_m \ne 0$).

![[4.3-10-stress-cycles.png|640]]
*Cyclic stress types: (a) reversed ($R = -1$), (b) repeated ($R = 0$), and (c) general fluctuating cycle (Worked Example 8).*

In the finite-life regime, the log-log $S$-$N$ line follows **Basquin's relation**: $\sigma_a = \sigma_f'(2N_f)^b$.

![[4.3-09-sn-curves.png|540]]
*Ferrous $S$-$N$ curve with endurance limit $S_e = 280\ \text{MPa}$ against nonferrous $S$-$N$ curve with no plateau.*

### 5.2 Mean stress criteria

Tensile mean stress ($\sigma_m > 0$) lowers allowable $\sigma_a$:

| Criterion | Equation | Intercept | Use |
|---|---|---|---|
| **Soderberg** | $\dfrac{\sigma_a}{S_e} + \dfrac{\sigma_m}{S_y} = \dfrac{1}{n}$ | $S_y$ | Most conservative |
| **Modified Goodman** | $\dfrac{\sigma_a}{S_e} + \dfrac{\sigma_m}{S_{ut}} = \dfrac{1}{n}$ | $S_{ut}$ | Standard design line |
| **Gerber** | $\dfrac{n\sigma_a}{S_e} + \left(\dfrac{n\sigma_m}{S_{ut}}\right)^2 = 1$ | $S_{ut}$ | Best fit to ductile data |

### 5.3 Surface effects and Paris crack growth

Fatigue cracks nucleate at free surfaces. Polishing raises $S_e$; notches and corrosion lower it; **shot peening**, **carburizing** and **nitriding** induce compressive surface stresses that delay crack growth. Stable crack propagation follows **Paris's law**:

$$\frac{da}{dN} = A(\Delta K)^m \qquad \Delta K = Y\Delta\sigma\sqrt{\pi a} \qquad N_f = \frac{a_f^{1-m/2} - a_0^{1-m/2}}{(1 - m/2) A (Y\Delta\sigma\sqrt{\pi})^m}$$

for constant $Y$ and $m \ne 2$ *(Callister, Failure)*.

> [!example] Worked Example 8. Stress cycles, Basquin $S$-$N$ fit and mean stress (board-style)
> (a) A part cycles between $\sigma_{\max} = 210\ \text{MPa}$ and $\sigma_{\min} = -70\ \text{MPa}$. Find $\sigma_m$, $\sigma_a$, $\Delta\sigma$ and $R$.
> (b) A steel $S$-$N$ curve passes through $(10^4, 480\ \text{MPa})$ and $(10^6, 280\ \text{MPa})$. Find $b$, $\sigma_f'$ ($2N_f$ form), and $N$ at $\sigma_a = 350\ \text{MPa}$.
> (c) A steel ($S_{ut} = 800\ \text{MPa}$, $S_y = 600\ \text{MPa}$, $S_e = 300\ \text{MPa}$) has $\sigma_m = 200\ \text{MPa}$. Find allowable $\sigma_a$ ($n = 1$) by Goodman, Gerber and Soderberg, and the Goodman $n$ at $\sigma_a = 150\ \text{MPa}$.
>
> **Basis:** Basquin power law; Goodman, Gerber and Soderberg equations.
>
> **(a) Cycle values.** $\sigma_m = (210-70)/2 = 70.0\ \text{MPa}$, $\sigma_a = (210+70)/2 = 140.0\ \text{MPa}$, $\Delta\sigma = 280\ \text{MPa}$, $R = -70/210 = -0.333$.
>
> **(b) Basquin fit.**
>
> $b = \dfrac{\ln(280/480)}{\ln(10^6/10^4)} = -0.11704 \qquad \sigma_f' = \dfrac{480}{(2\times 10^4)^{-0.11704}} = 1529.8\ \text{MPa}$
>
> $N = 10^4\left(\dfrac{350}{480}\right)^{1/(-0.11704)} = 148\,595\ \text{cycles}$
>
> **(c) Mean stress.**
>
> Goodman: $\sigma_a = 300(1 - 200/800) = 225.0\ \text{MPa}$
>
> Gerber: $\sigma_a = 300[1 - (200/800)^2] = 281.3\ \text{MPa}$
>
> Soderberg: $\sigma_a = 300(1 - 200/600) = 200.0\ \text{MPa}$
>
> Goodman $n$ at $\sigma_a = 150\ \text{MPa}$: $n = \dfrac{1}{150/300 + 200/800} = 1.33$
>
> > [!success] Answer
> > (a) $\sigma_m = 70\ \text{MPa}$, $\sigma_a = 140\ \text{MPa}$, $\Delta\sigma = 280\ \text{MPa}$, $R = -0.333$; (b) $b = -0.117$, $\sigma_f' = 1530\ \text{MPa}$, $N = 1.49\times 10^5\ \text{cycles}$; (c) $225$, $281$, $200\ \text{MPa}$; $n = 1.33$.

> [!example] Worked Example 9. Fatigue crack growth life by Paris's law (board-style)
> A steel plate ($K_{Ic} = 50\ \text{MPa}\sqrt{\text{m}}$) with $a_0 = 0.50\ \text{mm}$ cycles from $0$ to $200\ \text{MPa}$ ($\Delta\sigma = \sigma_{\max} = 200\ \text{MPa}$). With $Y = 1.0$, $A = 1.0\times 10^{-11}\ \text{m/cycle}\cdot(\text{MPa}\sqrt{\text{m}})^{-3}$ and $m = 3$, find $a_f$ and $N_f$.
>
> **Basis:** constant $Y = 1.0$; $a_f = (K_{Ic}/(Y\sigma_{\max}))^2/\pi$.
>
> $a_f = \dfrac{1}{\pi}\left(\dfrac{50}{1.0(200)}\right)^2 = 0.01989\ \text{m} = 19.89\ \text{mm}$
>
> $N_f = \dfrac{(0.01989)^{-0.5} - (0.00050)^{-0.5}}{(-0.5)(1.0\times 10^{-11})(1.0\times 200\sqrt{\pi})^3} = \dfrac{-37.631}{-2.227\times 10^{-4}} = 168\,954\ \text{cycles}$
>
> > [!success] Answer
> > $a_f = 19.9\ \text{mm}$; $N_f = 1.69\times 10^5\ \text{cycles}$.

---

## 6. Creep and high-temperature deformation

**Creep** is time-dependent permanent strain under constant stress at elevated temperature ($T > 0.4\,T_m$ in K). At constant strain (such as a tightened bolt), creep causes **stress relaxation**, a drop in stress over time.

> [!tip] Quick fact
> - Creep becomes significant above **$0.4\,T_m$ (K)**; ordinary steel loses strength and stiffness noticeably around **600 to 700 deg F (315 to 370 deg C)**.
> - **Grain refinement harms creep resistance:** grain-boundary sliding and diffusion accelerate creep, so **coarse-grained** or **single-crystal** alloys perform best *(Callister, Failure)*.

### 6.1 The three stages of creep

After instantaneous strain $\varepsilon_0$, a creep curve shows: **Stage I (primary)** where strain hardening slows the rate; **Stage II (secondary)** where hardening balances recovery at a constant minimum rate $\dot{\varepsilon}_s$; and **Stage III (tertiary)** where grain-boundary voids and loss of remaining cross-section accelerate strain to **creep rupture**.

![[4.3-11-creep-curves.png|640]]
*Creep stages I, II and III at constant stress and temperature (left), and effect of higher $\sigma$ or $T$ on creep rate and rupture life (right). Callister, Failure.*

### 6.2 Steady-state creep rate and the Larson-Miller parameter

In the dislocation-climb regime:

$$\dot{\varepsilon}_s = K_2\,\sigma^n\,\exp\left(-\frac{Q_c}{RT}\right) \qquad \text{LMP} = T\,(C + \log_{10} t_r)$$

where $Q_c$ is the creep activation energy, $R = 8.314\ \text{J/(mol}\cdot\text{K)}$, $T$ is in K, $t_r$ is rupture time in hours, and $C \approx 20$. At a fixed stress, $\text{LMP}$ is constant and trades temperature for test time.

![[4.3-12-larson-miller.png|540]]
*Larson-Miller curve for $\text{LMP} = 19\,800\ \text{K}$ ($C = 20$) for Worked Example 10.*

> [!example] Worked Example 10. Creep rate, activation energy and Larson-Miller life (board-style)
> (a) At constant stress, $\dot{\varepsilon}_s$ increases $25\times$ from $800\ \text{K}$ to $900\ \text{K}$. Find $Q_c$.
> (b) At constant $T$, $\dot{\varepsilon}_s$ rises from $2.0\times 10^{-8}\ \text{s}^{-1}$ at $70\ \text{MPa}$ to $1.0\times 10^{-7}\ \text{s}^{-1}$ at $100\ \text{MPa}$. Find $n$.
> (c) At $\dot{\varepsilon}_s = 2.5\times 10^{-5}\ \text{h}^{-1}$, find the time to $1\ \%$ steady-state strain.
> (d) A specimen ruptures in $100\ \text{h}$ at $900\ \text{K}$. Using $C = 20$, find $t_r$ at $800\ \text{K}$ and $T$ for $t_r = 10\,000\ \text{h}$ at the same stress.
>
> **Basis:** $\dot{\varepsilon}_s = K_2\sigma^n\exp(-Q_c/RT)$; $\text{LMP} = T(20 + \log_{10} t_r)$.
>
> **(a) Activation energy.** $Q_c = \dfrac{8.314\ln(25)}{1/800 - 1/900} = 192\,684\ \text{J/mol} = 192.7\ \text{kJ/mol}$.
>
> **(b) Stress exponent.** $n = \dfrac{\ln(1.0\times 10^{-7}/2.0\times 10^{-8})}{\ln(100/70)} = \dfrac{\ln 5}{\ln 1.4286} = 4.51$.
>
> **(c) Time to 1 % strain.** $t = \dfrac{0.01}{2.5\times 10^{-5}\ \text{h}^{-1}} = 400\ \text{h}$.
>
> **(d) Larson-Miller.** $\text{LMP} = 900(20 + \log_{10} 100) = 19\,800\ \text{K}$.
>
> At $800\ \text{K}$: $t_r = 10^{19\,800/800 - 20} = 10^{4.75} = 56\,234\ \text{h}\ (6.42\ \text{yr})$.
>
> For $10\,000\ \text{h}$: $T = \dfrac{19\,800}{20 + 4} = 825\ \text{K}\ (552\ ^\circ\text{C})$.
>
> > [!success] Answer
> > (a) $192.7\ \text{kJ/mol}$; (b) $n = 4.51$; (c) $400\ \text{h}$; (d) $56\,234\ \text{h}$ at $800\ \text{K}$, and $825\ \text{K}$ for $10\,000\ \text{h}$.

---

## 7. Plastic deformation by slip and twinning

Metals deform plastically mainly by **slip** (dislocation glide), which breaks bonds one row at a time and lowers the required shear stress far below the theoretical lattice strength ($\sim G/30$).

> [!tip] Quick fact
> - **Slip system:** densest plane (**slip plane**) + closest-packed direction (**slip direction**, parallel to $\mathbf{b}$).
> - **FCC:** $\{111\}\langle 110\rangle$ (**12 systems**, ductile); **BCC:** $\{110\}\langle 111\rangle$ plus $\{112\},\{123\}$ (up to **48 systems**); **HCP:** basal $(0001)\langle 11\bar{2}0\rangle$ (**3 systems**, limited ductility) *(Callister, Strengthening)*.
> - **Schmid's law:** $\tau_R = \sigma\cos\phi\cos\lambda$; maximum Schmid factor is **$0.5$** at $\phi = \lambda = 45^\circ$.

### 7.1 Dislocation glide and slip systems

A perfect copper lattice ($G = 48\ \text{GPa}$) has theoretical shear strength $G/30 = 1600\ \text{MPa}$, whereas pure single-crystal copper yields at $\tau_{\text{crss}} = 0.48\ \text{MPa}$.

![[4.3-13-slip-and-dislocation-glide.png|640]]
*Slip by one Burgers vector $b$ (a), step-by-step dislocation glide (b1 to b3), and theoretical vs. measured shear strength of copper (c).*

Polycrystals require at least **five independent slip systems** (von Mises criterion) for grains to deform together without cracking. FCC and BCC metals satisfy this requirement, whereas HCP metals with only 3 basal systems lack enough independent slip modes.

![[4.3-14-slip-systems.png|640]]
*Primary slip planes and directions in FCC, BCC and HCP unit cells (Callister, Strengthening).*

### 7.2 Resolved shear stress and Schmid's law

For a tensile stress $\sigma$ applied at angle $\phi$ to the slip-plane normal and $\lambda$ to the slip direction, the **resolved shear stress** is:

$$\tau_R = \sigma \cos\phi \cos\lambda = m\,\sigma \qquad \sigma_y = \frac{\tau_{\text{crss}}}{(\cos\phi\cos\lambda)_{\max}}$$

Because the normal and slip direction are perpendicular, $\phi + \lambda \ge 90^\circ$ in 3-D, which caps the Schmid factor $m$ at **$0.5$**.

![[4.3-15-schmid-geometry.png|640]]
*Angles $\phi$ and $\lambda$ on a slip system (left), and Schmid factor contour map showing $\phi + \lambda < 90^\circ$ excluded and the peak $m = 0.5$ at $\phi = \lambda = 45^\circ$ (right).*

### 7.3 Deformation twinning

**Twinning** shears every plane above a **twin plane** by a fraction of an atomic spacing so the sheared region forms a mirror image of the parent lattice. It produces small total strain but reorients HCP and low-temperature BCC crystals so further slip can occur.

![[4.3-16-slip-versus-twinning.png|640]]
*Undeformed lattice (a), slip leaving surface steps (b), and twinning forming a mirror image across the twin plane (c) (Callister, Strengthening).*

> [!example] Worked Example 11. Schmid's law, FCC slip systems and Taylor dislocation stress (board-style)
> (a) Zinc ($\tau_{\text{crss}} = 0.18\ \text{MPa}$) is pulled with $\phi = 60^\circ$ and $\lambda = 35^\circ$. Find $m$ and $\sigma_y$.
> (b) Copper ($\tau_{\text{crss}} = 0.48\ \text{MPa}$) is pulled along $[001]$. Find $m$ and $\sigma_y$ on $(111)[\bar{1}01]$.
> (c) Using $\Delta\tau \approx 0.5\,Gb\sqrt{\rho_d}$ for copper ($G = 48\ \text{GPa}$, $b = 0.256\ \text{nm}$), compare $\Delta\tau$ at $\rho_d = 10^{10}\ \text{m}^{-2}$ and $10^{15}\ \text{m}^{-2}$.
>
> **Basis:** $\tau_R = \sigma\cos\phi\cos\lambda$; vector dot products.
>
> **(a) Zinc.** $m = \cos 60^\circ\cos 35^\circ = 0.4096 \implies \sigma_y = \dfrac{0.18\ \text{MPa}}{0.4096} = 0.439\ \text{MPa}$.
>
> **(b) Copper along $[001]$.**
>
> $\cos\phi = \dfrac{1}{\sqrt{3}}\ (54.74^\circ) \qquad \cos\lambda = \dfrac{1}{\sqrt{2}}\ (45.0^\circ) \qquad m = \dfrac{1}{\sqrt{6}} = 0.4082$
>
> $\sigma_y = \dfrac{0.48\ \text{MPa}}{0.4082} = 1.176\ \text{MPa}$
>
> **(c) Taylor stress.**
>
> $\rho_d = 10^{10}\ \text{m}^{-2}$: $\Delta\tau = 0.5(48\times 10^9)(0.256\times 10^{-9})\sqrt{10^{10}} = 0.614\ \text{MPa}$
>
> $\rho_d = 10^{15}\ \text{m}^{-2}$: $\Delta\tau = 0.614\sqrt{10^5} = 194.3\ \text{MPa}$
>
> > [!success] Answer
> > (a) $m = 0.410$, $\sigma_y = 0.439\ \text{MPa}$; (b) $m = 0.4082$, $\sigma_y = 1.18\ \text{MPa}$; (c) $0.61\ \text{MPa}$ vs. $194\ \text{MPa}$.

---

## 8. Strengthening mechanisms in metals

Single-phase strengthening raises yield strength by **impeding dislocation motion** through grain boundaries, solute atoms, or tangled dislocations.

> [!tip] Quick fact
> - **Hall-Petch:** $\sigma_y = \sigma_0 + k_y d^{-1/2}$; fine grains raise **both** strength and toughness (lower DBTT), though they hurt creep resistance.
> - **Solid solution:** solute strain fields pin dislocations; strength rises while ductility and conductivity drop.
> - **Cold work:** $\%CW = (A_0 - A_d)/A_0 \times 100$; strength rises, ductility drops.
> - **Strain aging:** low-temperature heating after cold work lets C and N pin dislocations; this raises strength and lowers ductility *(Faires, Materials)*.

### 8.1 Grain-size reduction (Hall-Petch)

Grain boundaries block slip because crystal orientation changes across the boundary. Dislocation pile-ups give the **Hall-Petch equation**:

$$\sigma_y = \sigma_0 + k_y\,d^{-1/2}$$

![[4.3-17-hall-petch.png|540]]
*Hall-Petch line for low-carbon steel ($\sigma_0 = 70\ \text{MPa}$, $k_y = 0.74\ \text{MPa}\cdot\text{m}^{1/2}$) with ASTM grain size numbers $G = 4$ to $12$ marked.*

### 8.2 Solid-solution strengthening

Larger substitutional atoms create compressive lattice strains; smaller substitutional atoms create tensile strains; interstitials (C, N) create strong asymmetric distortions. These strain fields interact with edge dislocations and raise the stress needed for glide.

![[4.3-18-solid-solution-strengthening.png|640]]
*Solute strain fields (left) and effect of solute content on strength, ductility and conductivity (right) (Callister, Strengthening).*

### 8.3 Strain hardening (cold working)

Plastic deformation below $T_R$ multiplies dislocations ($\rho_d$ up to $10^{15}\ \text{m}^{-2}$). Unloading and reloading yields at the prior flow stress. Percent cold work maps to true strain by volume conservation:

$$\%CW = \left(\frac{A_0 - A_d}{A_0}\right)\times 100 \qquad \varepsilon_T = \ln\left(\frac{1}{1 - CW}\right) \qquad \sigma_y \approx K\varepsilon_T^n$$

![[4.3-19-strain-hardening.png|640]]
*Reloading yields at prior flow stress (a), and yield strength vs. $\%CW$ for 70-30 brass ($K = 700\ \text{MPa}$, $n = 0.5$) (b).*

> [!example] Worked Example 12. Hall-Petch relation and ASTM grain size (board-style)
> A steel has $\sigma_0 = 70\ \text{MPa}$ and $k_y = 0.74\ \text{MPa}\cdot\text{m}^{1/2}$. Find $\sigma_y$ at (a) $d = 50\ \mu\text{m}$ and $10\ \mu\text{m}$, and (b) ASTM $G = 8$, $10$ and $12$.
>
> **Basis:** $\sigma_y = \sigma_0 + k_y d^{-1/2}$; $d \approx 0.254/\sqrt{2^{G-1}}$ mm.
>
> **(a)** $50\ \mu\text{m}$: $\sigma_y = 70 + 0.74/\sqrt{50\times 10^{-6}} = 174.7\ \text{MPa}$; $10\ \mu\text{m}$: $\sigma_y = 70 + 0.74/\sqrt{10\times 10^{-6}} = 304.0\ \text{MPa}$.
>
> **(b)** $G = 8$: $d = 22.45\ \mu\text{m}$, $\sigma_y = 226.2\ \text{MPa}$; $G = 10$: $d = 11.23\ \mu\text{m}$, $\sigma_y = 290.9\ \text{MPa}$; $G = 12$: $d = 5.61\ \mu\text{m}$, $\sigma_y = 382.4\ \text{MPa}$.
>
> > [!success] Answer
> > (a) $175\ \text{MPa}$ ($50\ \mu\text{m}$), $304\ \text{MPa}$ ($10\ \mu\text{m}$); (b) $226\ \text{MPa}$ ($G=8$), $291\ \text{MPa}$ ($G=10$), $382\ \text{MPa}$ ($G=12$).

> [!example] Worked Example 13. Percent cold work and strain hardening (board-style)
> (a) Find $\%CW$ for a rod drawn from $15.2\ \text{mm}$ to $12.2\ \text{mm}$ and a sheet rolled from $4.0\ \text{mm}$ to $2.8\ \text{mm}$.
> (b) Find $\sigma_y$ of 70-30 brass ($K = 700\ \text{MPa}$, $n = 0.50$) at $20\ \%$ CW.
> (c) Find the $\%CW$ and final diameter (from $d_0 = 11.3\ \text{mm}$) to reach $\sigma_y = 400\ \text{MPa}$.
>
> **Basis:** $\%CW = (A_0-A_d)/A_0\times 100$; $\varepsilon_T = \ln(1/(1-CW))$.
>
> **(a)** Rod: $[1 - (12.2/15.2)^2]\times 100 = 35.6\ \%$. Sheet: $(4.0-2.8)/4.0 \times 100 = 30.0\ \%$.
>
> **(b)** $\varepsilon_T = \ln(1/0.80) = 0.2231 \implies \sigma_y = 700(0.2231)^{0.50} = 330.7\ \text{MPa}$.
>
> **(c)** $\varepsilon_T = (400/700)^2 = 0.3265 \implies CW = 1 - e^{-0.3265} = 27.86\ \% \implies d_f = 11.3\sqrt{1-0.2786} = 9.60\ \text{mm}$.
>
> > [!success] Answer
> > (a) $35.6\ \%$ (rod), $30.0\ \%$ (sheet); (b) $331\ \text{MPa}$; (c) $27.9\ \%$ CW, $d_f = 9.60\ \text{mm}$.

---

## 9. Annealing of cold-worked metals

Heating a cold-worked metal restores ductility through **recovery**, **recrystallization** and **grain growth**.

> [!tip] Quick fact
> - **Recovery:** relieves **residual stresses** with little change in strength or grain shape.
> - **Recrystallization:** new **strain-free equiaxed grains** replace deformed grains; **strength drops** and **ductility rises**.
> - **$T_R \approx 0.3\text{ to }0.5\,T_m$ (K):** higher prior cold work **lowers** $T_R$ (minimum ~5 % CW needed); alloying **raises** $T_R$.
> - **Cold working** is below $T_R$; **hot working** is above $T_R$.

### 9.1 Recovery, recrystallization and grain growth

During **recovery**, dislocations climb into subgrain walls and residual stress relaxes. Above $T_R$, **recrystallization** nucleates strain-free equiaxed grains. Lead ($T_m = 601\ \text{K}$) has $T_R < 25\ ^\circ\text{C}$ and hot-works at room temperature; tungsten ($T_m = 3695\ \text{K}$) cold-works even at $1000\ ^\circ\text{C}$. Holding above $T_R$ drives **grain growth**:

$$d^n - d_0^n = K\,t \qquad K = K_0\exp\left(-\frac{Q_g}{RT}\right)$$

with $n \approx 2$ for ideal pure metals *(Callister, Strengthening)*.

![[4.3-20-recovery-recrystallization-grain-growth.png|640]]
*Property and microstructure evolution across recovery, recrystallization and grain growth (Callister, Strengthening).*

![[4.3-21-grain-growth.png|540]]
*Parabolic grain growth ($d^2 - d_0^2 = Kt$, $d_0 = 0.010\ \text{mm}$) at 873 K and 923 K for Worked Example 14.*

> [!example] Worked Example 14. Recrystallization temperature and grain growth (board-style)
> (a) Estimate $T_R \approx 0.4\,T_m$ ($0.3$ to $0.5\,T_m$ range) in deg C for Cu ($1357.8\ \text{K}$), Al ($933.5\ \text{K}$), Pb ($600.6\ \text{K}$), Fe ($1811\ \text{K}$) and W ($3695\ \text{K}$).
> (b) At $873\ \text{K}$, $d_0 = 0.010\ \text{mm}$ grows to $0.050\ \text{mm}$ in $40\ \text{min}$ ($n = 2$). Find $K$, time to $0.100\ \text{mm}$, and $d$ at $120\ \text{min}$.
> (c) If $Q_g = 130\ \text{kJ/mol}$, find the ratio $K_{923}/K_{873}$.
>
> **Basis:** $T(^\circ\text{C}) = T(\text{K}) - 273.15$; $d^2 - d_0^2 = Kt$.
>
> **(a) Recrystallization temperatures.**
>
> | Metal | $T_m$ (K) | $0.3\,T_m$ ($^\circ\text{C}$) | $0.4\,T_m$ ($^\circ\text{C}$) | $0.5\,T_m$ ($^\circ\text{C}$) |
> |---|---|---|---|---|
> | Pb | $600.6$ | $-93$ | **$-33$** | $27$ |
> | Al | $933.5$ | $7$ | **$100$** | $194$ |
> | Cu | $1357.8$ | $134$ | **$270$** | $406$ |
> | Fe | $1811$ | $270$ | **$451$** | $632$ |
> | W | $3695$ | $835$ | **$1205$** | $1574$ |
>
> **(b) Grain growth at $873\ \text{K}$.**
>
> $K = \dfrac{0.050^2 - 0.010^2}{40} = 6.0\times 10^{-5}\ \text{mm}^2/\text{min}$
>
> $t(0.100\ \text{mm}) = \dfrac{0.100^2 - 0.010^2}{6.0\times 10^{-5}} = 165\ \text{min} \qquad d(120\ \text{min}) = \sqrt{0.010^2 + 6.0\times 10^{-5}(120)} = 0.0854\ \text{mm}$
>
> **(c) Ratio.** $\dfrac{K_{923}}{K_{873}} = \exp\left[\dfrac{130\,000}{8.314}\left(\dfrac{1}{873} - \dfrac{1}{923}\right)\right] = 2.64$.
>
> > [!success] Answer
> > (a) $0.4\,T_m$: Pb $-33\ ^\circ\text{C}$, Al $100\ ^\circ\text{C}$, Cu $270\ ^\circ\text{C}$, Fe $451\ ^\circ\text{C}$, W $1205\ ^\circ\text{C}$; (b) $K = 6.0\times 10^{-5}\ \text{mm}^2/\text{min}$, $165\ \text{min}$, $0.0854\ \text{mm}$; (c) $2.64$.

---

## 10. Self-checks

> [!question]- 1. Will replacing 1020 steel with quenched-and-tempered 4340 steel cut the elastic deflection of a beam in half?
> > [!success]- Answer
> > No. Elastic deflection depends on $E$, which is set by atomic bonding. All steels share $E \approx 207\ \text{GPa}$; heat treatment raises strength and hardness only.

> [!question]- 2. Why does engineering stress fall after UTS while true stress keeps rising?
> > [!success]- Answer
> > Engineering stress divides load by $A_0$. After necking starts at $\varepsilon_T = n$, local area $A$ shrinks faster than $\sigma_T$ rises, so load $F = \sigma_T A$ drops.

> [!question]- 3. How does a ferritic carbon steel differ from 304 austenitic stainless steel in a Charpy test at $-75\ ^\circ\text{C}$?
> > [!success]- Answer
> > Ferritic (BCC) steel is below its DBTT and fractures by brittle cleavage at low energy; 304 stainless (FCC) has no sharp DBTT and stays ductile.

> [!question]- 4. A steel plate ($K_{Ic} = 50\ \text{MPa}\sqrt{\text{m}}$) is replaced by one with $K_{Ic} = 35\ \text{MPa}\sqrt{\text{m}}$ at double the stress. What happens to $a_c$?
> > [!success]- Answer
> > Since $a_c \propto (K_{Ic}/\sigma)^2$, $a_c$ shrinks by $(35/50)^2/2^2 = 0.1225$ (to 12 % of the original flaw size).

> [!question]- 5. Why is a fine-grained alloy ($G = 12$) a poor choice for a 900 deg C turbine blade?
> > [!success]- Answer
> > Above $0.4\,T_m$, grain boundaries slide and speed up diffusion, which accelerates creep. Coarse-grained or single-crystal alloys resist creep best.

> [!question]- 6. Can slip occur on a system with $\phi = 90^\circ$ and $\lambda = 0^\circ$?
> > [!success]- Answer
> > No. $\tau_R = \sigma\cos 90^\circ\cos 0^\circ = 0$ because the slip plane is parallel to the load axis.

> [!question]- 7. Is rolling pure lead 40 % thinner at 25 deg C cold working or hot working?
> > [!success]- Answer
> > Hot working. Lead's $T_R \approx -33\ ^\circ\text{C}$ is below room temperature, so it recrystallizes continuously during rolling.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Identification patterns

| Board cue | Key answer |
|---|---|
| Elastic energy stored and returned on unloading | **Resilience** ($U_r = \sigma_y^2/2E$) |
| Total energy per unit volume up to fracture | **Toughness** |
| Plastic deformation before fracture; $< 5\ \%$ in 2 in. | **Ductility**; $< 5\ \%$ = **brittle** |
| Rolled or hammered into thin sheets | **Malleability** |
| Permanent deformation without fracture | **Plasticity** |
| Glass tensile stress-strain curve | **Straight line** (sudden break) |
| Steel $E$ and $\nu$; cheapest for stiffness | **28 to 31 million psi** (**207 GPa**), $\nu = 0.27\text{ to }0.30$; **SAE 1020** |
| Brittle prism in compression; mild steel in tension | **Oblique shear plane**; **cup-and-cone** |
| Drop-and-rebound hardness tester | **Shore scleroscope** |
| 136 deg diamond pyramid; fast depth test | **Vickers** (DPH); **Rockwell** (B ball, C cone) |
| Mohs scale number 5 | **Apatite** |
| Impact tests; Izod notch angle | **Charpy** (simple beam) and **Izod** (cantilever, **45 deg**) |
| Temperature where impact energy drops below 15 ft-lb | **Nil-ductility temperature (NDT)** / DBTT |
| Ordinary steel loses strength noticeably | **600 to 700 deg F** (315 to 370 deg C) |
| Brittleness at hot vs. cold temperature | **Red shortness** vs. **cold shortness** |
| Continuous strain below $\sigma_y$; stress drop at fixed strain | **Creep**; **stress relaxation** |
| Property harmed by grain refinement | **Creep resistance** |
| Strength rises, ductility drops on low-$T$ heating after CW | **Strain aging** |

### Quantitative patterns

| Pattern | Trigger | 3-Minute steps and traps |
|---|---|---|
| **1. True stress-strain** | $F, A_0, L_0, L$ or $K, n$ | $\sigma_T = \sigma(1+e)$, $\varepsilon_T = \ln(1+e)$ before necking; necking at $\varepsilon_T = n$, $\sigma_{UTS} = K n^n/e^n$. Never use $(1+e)$ after necking. |
| **2. Hardness & UTS** | $P, D, d, L, t$ | $HB = 2P/[\pi D(D-\sqrt{D^2-d^2})]$ ($0.25 \le d/D \le 0.50$), steel $\text{UTS} \approx 3.45\,HB$ MPa; $HV = 1.854 P/d^2$; $HK = 14.229 P/L^2$; $HRC = 100 - t/0.002$. $P$ in kgf, lengths in mm. |
| **3. LEFM flaw size** | $K_{Ic}, Y, \sigma, a$ | Convert $a$ to **metres**; $a_c = (K_{Ic}/(Y\sigma))^2/\pi$ or $\sigma_c = K_{Ic}/(Y\sqrt{\pi a})$. Center crack uses half-length $a$. |
| **4. Fatigue & Paris** | $\sigma_{\max}, \sigma_{\min}, S_e, S_{ut}$ | $\sigma_m = (\sigma_{\max}+\sigma_{\min})/2$, $\sigma_a = (\sigma_{\max}-\sigma_{\min})/2$. Goodman: $\sigma_a/S_e + \sigma_m/S_{ut} = 1/n$. Gerber squares only $(\sigma_m/S_{ut})$. |
| **5. Creep & LMP** | $\dot{\varepsilon}_s, T, \sigma, t_r$ | $Q_c = R\ln(\dot{\varepsilon}_2/\dot{\varepsilon}_1)/(1/T_1 - 1/T_2)$; $\text{LMP} = T(20+\log_{10} t_r)$. Always use **K** and **hours**. |
| **6. Slip, Hall-Petch, CW** | $\phi, \lambda, \tau_{\text{crss}}, d, \%CW$ | $\sigma_y = \tau_{\text{crss}}/(\cos\phi\cos\lambda)$; $\sigma_y = \sigma_0 + k_y d^{-1/2}$ ($d$ in m); $\varepsilon_T = \ln(1/(1-CW))$; $d^2 - d_0^2 = Kt$; $T_R \approx 0.4\,T_m$ (K). |

---

## Appendix A. Formula sheet

| Group | Relation | Symbols and units |
|---|---|---|
| True stress-strain | $\sigma_T = F/A = \sigma(1+e)$, $\varepsilon_T = \ln(L/L_0) = \ln(1+e)$ | $\sigma_T = K\varepsilon_T^n$; necking at $\varepsilon_T = n$ |
| Ductility & resilience | $\%EL = \frac{L_f-L_0}{L_0}\times 100$, $\%RA = \frac{A_0-A_f}{A_0}\times 100$, $U_r = \frac{\sigma_y^2}{2E}$ | $U_r$ in MJ/m$^3$ |
| Hardness | $HB = \frac{2P}{\pi D(D-\sqrt{D^2-d^2})}$, $HV = \frac{1.854 P}{d^2}$, $HK = \frac{14.229 P}{L^2}$ | $P$ kgf; $D, d, L, t$ mm; $HRC = 100 - t/0.002$, $HRB = 130 - t/0.002$ |
| Steel UTS | $\text{UTS (MPa)} \approx 3.45\,HB \approx 500\,HB\text{ (psi)}$ | steels only |
| Impact & fracture | $E_{\text{abs}} = mgL(\cos\beta - \cos\alpha)$; $K_t = 1 + 2\sqrt{a/\rho_t}$ | $\sigma_f = \sqrt{2E\gamma_s/(\pi a)}$; $K_I = Y\sigma\sqrt{\pi a}$; $a_c = \frac{1}{\pi}(K_{Ic}/(Y\sigma))^2$ |
| Fatigue | $\sigma_a = \sigma_f'(2N_f)^b$; $\frac{\sigma_a}{S_e} + \frac{\sigma_m}{S_{ut}} = \frac{1}{n}$ (Goodman) | Gerber: $\frac{n\sigma_a}{S_e} + (\frac{n\sigma_m}{S_{ut}})^2 = 1$; Soderberg uses $S_y$; $da/dN = A(\Delta K)^m$ |
| Creep | $\dot{\varepsilon}_s = K_2\sigma^n\exp(-Q_c/RT)$; $\text{LMP} = T(C + \log_{10} t_r)$ | $R = 8.314\ \text{J/(mol}\cdot\text{K)}$, $T$ K, $t_r$ h, $C \approx 20$ |
| Slip & strengthening | $\tau_R = \sigma\cos\phi\cos\lambda$; $\Delta\tau \approx 0.5Gb\sqrt{\rho_d}$; $\sigma_y = \sigma_0 + k_y d^{-1/2}$ | $\%CW = \frac{A_0-A_d}{A_0}\times 100$, $\varepsilon_T = \ln\frac{1}{1-CW}$ |
| Annealing | $T_R \approx 0.3\text{ to }0.5\,T_m$ (K); $d^n - d_0^n = Kt$ | $K = K_0\exp(-Q_g/RT)$, $n \approx 2$ |

---

## Appendix B. Board traps

1. **Stiffness vs. strength.** Heat-treating steel raises strength and hardness while $E$ stays near $207\ \text{GPa}$ ($30\times 10^6\ \text{psi}$).
2. **True stress after necking.** $\sigma(1+e)$ and $\ln(1+e)$ fail once necking starts; use $F/A_f$ and $\ln(A_0/A_f)$.
3. **Brinell validity.** $P$ in kgf, $D, d$ in mm, $0.25 \le d/D \le 0.50$; carbide ball above 450 HB.
4. **Impact vs. hardness.** Charpy and Izod measure notch-impact toughness, never hardness.
5. **BCC vs. FCC at low $T$.** Ferritic BCC steels have a sharp DBTT, whereas FCC metals (Al, Cu, 304 SS) stay ductile at cryogenic temperatures.
6. **Crack length in LEFM.** $a$ is half-length for an internal crack, full length for an edge crack, in **metres**.
7. **Ferrous vs. nonferrous $S$-$N$.** Steel has an endurance limit $S_e$; Al and Cu quote fatigue strength at $5\times 10^8$ cycles.
8. **Gerber vs. Goodman.** Gerber squares only $(\sigma_m/S_{ut})$ and keeps $(\sigma_a/S_e)$ linear. Goodman is linear in both; Soderberg uses $S_y$.
9. **Grain refinement and creep.** Fine grains raise room-temperature yield strength and lower DBTT, but **harm** creep resistance.
10. **Schmid angles.** $\phi$ and $\lambda$ are 3-D angles ($\phi + \lambda \ge 90^\circ$); $\lambda = 90^\circ - \phi$ holds only if coplanar.
11. **Hall-Petch units.** Convert $d$ to **metres** when $k_y$ is in $\text{MPa}\cdot\text{m}^{1/2}$.
12. **Absolute temperature.** Convert deg C to **kelvin** in creep, Larson-Miller and $T_R \approx 0.4\,T_m$.

---

## Appendix C. Source index

The pack was written from standard materials-science and machine-design textbooks, cited by chapter title. Page numbers were not checked in the cloud and none is given.

| Source | Part used | Section |
|---|---|---|
| Callister and Rethwisch, Mechanical Properties of Metals | elastic constants, true stress-strain, Hollomon law, ductility, resilience, toughness, hardness | 1, 2 |
| Callister and Rethwisch, Failure | Charpy/Izod, DBTT, fracture, Griffith, LEFM, $S$-$N$, Goodman, Paris law, creep, Larson-Miller | 3 to 6 |
| Callister and Rethwisch, Dislocations and Strengthening Mechanisms | slip systems, Schmid's law, twinning, Hall-Petch, solid solution, cold work, annealing | 7 to 9 |
| Askeland, Mechanical Properties; Strain Hardening; Fracture, Fatigue and Creep | curve shapes, indenters, DBTT, fatigue crack growth, recrystallization | 1 to 9 |
| Smith and Hashemi, Foundations of Materials Science and Engineering | slip systems, cold/hot working, annealing | 7 to 9 |
| Faires, Design of Machine Elements, materials chapter | board definitions, steel $E$ and $\nu$, temperature/strain-rate trends, strain aging | 1, 2, 5, 8 |
| ASTM E18, E23, E112, E140 | Rockwell scales, Charpy V-notch, ASTM grain size, steel hardness conversion | 2, 3, 8 |

Property values are rounded textbook values; editions differ in the third digit.

[^microhardness]: Knoop and low-load Vickers (loads of 1 kgf or less) are **microhardness** tests used for thin layers, individual microconstituents and brittle ceramics; Brinell and standard Rockwell are macrohardness tests. *(Callister, Mechanical Properties)*
