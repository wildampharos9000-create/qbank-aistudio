---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Materials Science and Engineering
topic: "Material properties & testing"
subtopic:
  - Crystal imperfections
  - Microstructure and grain size
  - Diffusion in solids
concepts:
  - Vacancies, equilibrium vacancy concentration, solid solutions, Hume-Rothery rules
  - Weight percent and atom percent
  - Edge, screw and mixed dislocations, Burgers vector
  - Grain boundaries, twin boundaries, bulk defects
  - Microscopy and the ASTM grain size number
  - Vacancy and interstitial diffusion, Fick's first and second laws
  - Arrhenius dependence of diffusion, carburizing and other case-hardening treatments
sources:
  - "Callister and Rethwisch, Materials Science and Engineering: An Introduction, chapters on Imperfections in Solids and on Diffusion"
  - "Askeland, The Science and Engineering of Materials, chapters on Imperfections and on Atom Movements"
  - "Smith and Hashemi, Foundations of Materials Science and Engineering"
  - "Faires, Design of Machine Elements, materials chapter"
status: unread
board-subject: MD
tags:
  - materials-science
  - dislocations
  - diffusion
semester: 3rd Year - 2nd Semester
needs:
  - "[[Atomic Structure, Bonding and Crystallography]]"
  - "[[Energy, Thermochemistry, and Chemical Thermodynamics]]"
---

# Imperfections and Diffusion in Solids

> [!abstract] Overview
> - **Sections 1 to 4:** point defects (vacancies, solid solutions, Hume-Rothery rules, weight and atom percent), line defects (dislocations and the Burgers vector), interfacial and bulk defects.
> - **Section 5:** microscopy and the ASTM grain size number.
> - **Sections 6 to 8:** diffusion mechanisms, Fick's first and second laws, and the Arrhenius temperature dependence.
> - **Section 9:** industrial diffusion treatments: carburizing, nitriding, cyaniding, carbonitriding, calorizing, decarburization, homogenizing.
> - **Worked examples:** nine, every number recomputed in Python.

**Sources.** Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, chapters on imperfections in solids and on diffusion, cited *(Callister, Imperfections)* and *(Callister, Diffusion)*. Askeland, *The Science and Engineering of Materials*, cited *(Askeland, Imperfections)* and *(Askeland, Atom Movements)*. Smith and Hashemi, *Foundations of Materials Science and Engineering*, cited *(Smith and Hashemi)* by chapter title. Faires, *Design of Machine Elements*, materials chapter, cited *(Faires, Materials)* for case-hardening definitions. Chapter numbers and page numbers vary with the edition and are not given. Worked examples are board-style problems built on the relations of the section they sit in; data tables are the commonly printed textbook values and differ in the third digit between editions.

**How to read this pack.** Sections 1 to 5 are description: what each defect is, how it looks, what it does to properties, and how it is seen. Section 5 ends with the one grain-size calculation the board asks. Sections 6 to 9 are calculation: flux, profile, temperature dependence, and heat treatment times. Every diffusion problem reduces to one of four forms: **Fick's first law** (constant flux), **the error-function profile** (case depth or time), **the two-temperature Arrhenius pair** (find $Q_d$ and $D_0$ or $D$ at a new temperature), and **equal $Dt$** (convert one heat treatment into another). The next pack, [[Mechanical Properties, Dislocations and Strengthening]], uses the dislocation picture of Section 3 for slip and strengthening; the iron-carbon system in which carburizing takes place is in [[Phase Diagrams, Phase Transformations and Heat Treatment]].

**Assumed background.** Atomic bonding, crystal structures, atomic packing and Miller indices ([[Atomic Structure, Bonding and Crystallography]]); atomic mass, moles and Avogadro's number ([[Chemistry for Engineers Overview]]); the shear-stress idea used for slip ([[Stress, Strain and Mechanical Properties]]).

---

## 1. Why imperfections matter

A **perfect crystal** has every atom on its proper lattice site, with no foreign atoms, from one surface to the other. No real solid is like this. Even the purest metal made contains a number of defects that is fixed by thermodynamics and cannot be reduced to zero, and every engineering metal is purposely alloyed and deformed, which adds more *(Callister, Imperfections)*.

> [!info] Crystalline imperfection
> A **crystalline imperfection** (defect) is a departure from the regular periodic arrangement of atoms in a crystal. Imperfections are classified by their geometry:
>
> | Class | Dimension | Examples |
> |---|---|---|
> | Point defects | 0 | vacancy, self-interstitial, impurity atom (substitutional or interstitial) |
> | Line defects | 1 | dislocations (edge, screw, mixed) |
> | Interfacial (planar) defects | 2 | external surface, grain boundary, twin boundary, stacking fault, phase boundary |
> | Bulk (volume) defects | 3 | voids (pores), cracks, inclusions, precipitates |
>
> *(Callister, Imperfections; Askeland, Imperfections)*

![[4.2-14-defect-classes.png|620]]
*Fig. 1. Defect classes by dimension: a point defect, a dislocation line, a planar boundary and a bulk void. Schematic. (Callister, Imperfections)*

Three facts explain why the subject matters to a mechanical engineer.

1. **Strength is a defect property.** The theoretical shear strength of a perfect metal crystal is roughly one-tenth to one-thirtieth of the shear modulus. The measured yield strength of a pure annealed metal is about a thousand times lower than the shear modulus, because plastic flow occurs by the motion of dislocations, not by the shearing of whole planes. Every strengthening method treated in [[Mechanical Properties, Dislocations and Strengthening]] works by obstructing dislocation motion with other defects: solute atoms, grain boundaries, precipitates, other dislocations.
2. **Heat treatment is controlled diffusion.** Carburizing, nitriding, homogenizing, annealing, precipitation hardening and sintering all rely on atoms moving through a solid. Such motion is possible because defects exist, and its rate follows the temperature law of Section 8.
3. **Terms are board items.** The question "the imperfection in the crystal structure of a metal is known as" has the answer *dislocation*; "an individual crystal in a metal" is a *grain*. Recognition of these terms is as important as the equations.


---

## 2. Point defects

### 2.1 Vacancies and self-interstitials

> [!info] Vacancy
> A **vacancy** is a lattice site from which an atom is missing.
>
> Every crystalline solid above absolute zero contains vacancies. They are made when atoms near the surface or a grain boundary gain enough thermal energy to leave their sites and the lattice closes up behind them; they are also made during plastic deformation and by rapid cooling from a high temperature.
>
> Symbol: $N_v$, number of vacancies per unit volume. Units: m$^{-3}$ (or cm$^{-3}$).
>
> *(Callister, Imperfections)*

> [!info] Self-interstitial
> A **self-interstitial** is an atom of the crystal itself that sits in a position between normal lattice sites.
>
> In metals the interstitial space is small compared with the atom, so the lattice is strongly distorted around a self-interstitial. Its formation energy is several times that of a vacancy (in copper a few electron-volts against 0.9 eV), so the equilibrium concentration of self-interstitials is negligible compared with that of vacancies *(Callister, Imperfections)*.

![[4.2-01-point-defects.png|480]]
*Fig. 2. Point defects in a close-packed plane: a vacancy (the neighbours relax toward it), a larger substitutional atom (the neighbours move away), an interstitial impurity (small atom in a hole) and a self-interstitial (host atom squeezed between sites, strong distortion). Schematic. (Callister, Imperfections)*

**Equilibrium concentration of vacancies.** Creating a vacancy costs an energy $Q_v$ (the energy to break the bonds and move the atom), but it raises the entropy of the crystal because the vacancy can occupy any of the $N$ lattice sites. The balance gives an exponential law:

$$N_v = N\exp\left(-\frac{Q_v}{kT}\right)$$

where $N$ is the number of atomic sites per unit volume, $Q_v$ is the energy for vacancy formation (J/atom or eV/atom), $T$ is the absolute temperature (K), and $k$ is Boltzmann's constant. For a mole-based activation energy use $R=8.314$ J/(mol$\cdot$K) with $Q_v$ in J/mol.

$$k = 1.38\times10^{-23}\ \text{J/(atom}\cdot\text{K)} = 8.62\times10^{-5}\ \text{eV/(atom}\cdot\text{K)}$$

The number of sites follows from the density $\rho$ and atomic weight $A$:

$$N = \frac{N_A\,\rho}{A}$$

with $N_A = 6.022\times10^{23}$ atoms/mol. Because the temperature is in the exponent, the vacancy fraction rises steeply with $T$.

![[4.2-02-vacancy-concentration.png|620]]
*Fig. 3. Vacancy fraction of copper from $N_v/N=\exp(-Q_v/kT)$ with $Q_v=0.90$ eV. (a) On linear temperature, (b) as an Arrhenius plot. Computed.*

> [!tip] Quick fact
> - Near the melting point a metal holds about **one vacancy per 10$^4$ sites** (copper at 1000 deg C: 2.7 in 10$^4$).
> - Raising $T$ from 500 to 1000 deg C raises the copper vacancy fraction about 200 times (Example 1).
> - A vacancy is the **point defect that makes substitutional diffusion possible** (Section 6).

> [!example] Worked Example 1. Vacancies in copper at 1000 deg C (board-style, relation of Callister, Imperfections)
> Calculate the equilibrium number of vacancies per cubic metre in copper at 1000 deg C. The energy for vacancy formation is 0.90 eV/atom, the atomic weight is 63.5 g/mol, and the density at 1000 deg C is 8.4 g/cm$^3$. Then compare with 500 deg C.
>
> **Basis.** Copper at 1000 deg C: $T = 1273$ K; $k = 8.62\times10^{-5}$ eV/K.
>
> **Step 1. Number of atom sites per volume.**
>
> $N=\dfrac{N_A\rho}{A}=\dfrac{(6.022\times10^{23}\ \text{atoms/mol})(8.4\ \text{g/cm}^3)}{63.5\ \text{g/mol}}$
>
> $N=7.97\times10^{22}\ \text{atoms/cm}^3=7.97\times10^{28}\ \text{m}^{-3}$
>
> **Step 2. Vacancy fraction.**
>
> $\dfrac{N_v}{N}=\exp\left[-\dfrac{0.90\ \text{eV}}{(8.62\times10^{-5}\ \text{eV/K})(1273\ \text{K})}\right]=\exp(-8.20)=2.73\times10^{-4}$
>
> **Step 3. Number of vacancies.**
>
> $N_v=(7.97\times10^{28}\ \text{m}^{-3})(2.73\times10^{-4})=2.18\times10^{25}\ \text{m}^{-3}$
>
> **Step 4. Comparison with 500 deg C ($T = 773$ K).** The fraction is $\exp[-0.90/(8.62\times10^{-5}\times773)]=1.36\times10^{-6}$, so the ratio of the two fractions is $2.73\times10^{-4}/1.36\times10^{-6}\approx 2\times10^{2}$.
>
> > [!success] Answer
> > $N_v \approx 2.2\times10^{25}$ vacancies/m$^3$ at 1000 deg C (one in about 3,700 sites); about 200 times more than at 500 deg C.

### 2.2 Impurities in solids and solid solutions

No metal is pure. Commercial "pure" metals carry about 0.01 % impurity, and engineering alloys add elements on purpose. Atoms of a second element enter the host lattice in one of two ways.

> [!info] Solid solution
> A **solid solution** is a crystalline phase in which the added (solute) atoms are dispersed in the host (solvent) lattice without changing its crystal structure and without forming a new phase. It is a single phase, homogeneous, like a liquid solution.
>
> - **Substitutional solid solution:** solute atoms replace solvent atoms on lattice sites.
> - **Interstitial solid solution:** solute atoms occupy the holes (interstices) between solvent atoms.
>
> *(Callister, Imperfections; Askeland, Imperfections)*

**Interstitial sites.** The holes in a close-packed metal are small. Treating atoms as hard spheres of radius $R$, the largest sphere that fits is $0.414R$ in an octahedral hole, $0.225R$ in a tetrahedral hole of an FCC lattice, $0.155R$ in the octahedral and $0.291R$ in the tetrahedral hole of a BCC lattice.

![[4.2-12-interstitial-holes.png|480]]
*Fig. 4. Hole radii in iron compared with the carbon atom (0.071 nm). Iron radii: 0.1289 nm for FCC $\gamma$-Fe ($a=0.3646$ nm, $R=a\sqrt2/4$) and 0.1241 nm for BCC $\alpha$-Fe. Computed.*

Even the largest hole, the octahedral hole of FCC iron, is 0.053 nm, smaller than a carbon atom, so carbon dissolves by pushing the iron atoms apart. The larger FCC hole explains the large difference in carbon solubility: at most about **2.14 wt% C in austenite (FCC, at 1147 deg C)** against **0.022 wt% C in ferrite (BCC, at 727 deg C)**, a ratio near 100 (see [[Phase Diagrams, Phase Transformations and Heat Treatment]]). Solute atoms that dissolve interstitially are therefore small: **H, C, N, O** (radius below about 0.1 nm). The iron-carbon case is the board's standard example of an interstitial solid solution.

> [!tip] Quick fact
> - **Interstitial solutes** in metals: **H, C, N, O** (small atoms). Carbon in iron is the standard example.
> - **Substitutional solutes:** atoms of similar size, such as Ni, Cr, Mn in iron, or Zn in copper (brass), or Cu with Ni (complete solubility).
> - Carbon in **FCC iron** is about 100 times more soluble than in **BCC iron**, because the FCC octahedral hole (0.053 nm) is bigger than the BCC hole (0.036 nm).

### 2.3 Hume-Rothery rules

Extensive substitutional solid solubility is favoured when four conditions hold. The conditions are empirical guides, and the board asks for them as a list.

> [!info] Hume-Rothery rules for substitutional solid solubility
> 1. **Atomic size factor:** the atomic radii of solute and solvent differ by **less than about 15 %**.
> 2. **Crystal structure:** the two elements have the **same crystal structure**.
> 3. **Electronegativity:** similar electronegativities; a large difference favours a compound instead.
> 4. **Valence:** the solute has the same or a **higher valence** than the solvent; a metal tends to dissolve a metal of higher valence more readily than one of lower valence.
>
> **Complete solubility** (a solution at every composition) needs all four rules to be met. Copper and nickel are the classic pair.
>
> *(Callister, Imperfections; Askeland, Imperfections)*

> [!example] Worked Example 2. Solid-solubility screening of copper (board-style, rules of Callister, Imperfections)
> Which of the following elements should show extensive, perhaps complete, solid solubility in copper: Ag, Al, Co, Cr, Fe, Ni, Pd, Pt, Zn? Use the data table below.
>
> **Basis.** Atomic radii, crystal structures, common valences and electronegativities are the values tabulated in Callister. Copper: $r = 0.128$ nm, FCC, valence +2, electronegativity 1.9.
>
> | Element | Radius (nm) | Size difference from Cu (%) | Structure | Valence | Electroneg. | Verdict |
> |---|---|---|---|---|---|---|
> | Ag | 0.144 | +12.5 | FCC | +1 | 1.9 | size inside 15 %, valence lower: limited |
> | Al | 0.143 | +11.7 | FCC | +3 | 1.5 | electronegativity differs: limited |
> | Co | 0.125 | -2.3 | HCP | +2 | 1.8 | structure differs: limited |
> | Cr | 0.125 | -2.3 | BCC | +3 | 1.6 | structure differs: limited |
> | Fe | 0.124 | -3.1 | BCC | +2 | 1.8 | structure differs: limited |
> | **Ni** | 0.125 | -2.3 | FCC | +2 | 1.8 | **all rules met** |
> | **Pd** | 0.138 | +7.8 | FCC | +2 | 2.2 | **all rules met** |
> | **Pt** | 0.139 | +8.6 | FCC | +2 | 2.2 | **all rules met** |
> | Zn | 0.133 | +3.9 | HCP | +2 | 1.6 | structure differs: limited |
>
> Size difference $=(r-r_{\text{Cu}})/r_{\text{Cu}}\times100$.
>
> > [!success] Answer
> > **Ni, Pd and Pt** satisfy all four rules and are the candidates for complete solubility in copper. The others fail at least one rule: Co, Cr, Fe and Zn on crystal structure, Al on electronegativity, Ag on valence.[^hr-limits]

### 2.4 Composition: weight percent and atom percent

Alloy composition is given as weight percent (mass fraction) or atom percent (mole fraction). Board problems switch between them, so both conversions are memorized. For a two-element alloy with elements 1 and 2, atomic weights $A_1$, $A_2$:

$$C_1=\frac{m_1}{m_1+m_2}\times100 \qquad C_1'=\frac{n_{m1}}{n_{m1}+n_{m2}}\times100,\quad n_{m1}=\frac{m_1}{A_1}$$

$$C_1'=\frac{C_1A_2}{C_1A_2+C_2A_1}\times100 \qquad C_1=\frac{C_1'A_1}{C_1'A_1+C_2'A_2}\times100$$

> [!example] Worked Example 3. Weight percent to atom percent (board-style)
> (a) Convert a 0.80 wt% C steel (99.20 wt% Fe) to atom percent. (b) Convert a 3.0 wt% Cu, 97.0 wt% Al alloy to atom percent. (c) Convert 10 at% Cr in iron to weight percent.
>
> **Basis.** $A_{\text{C}}=12.011$, $A_{\text{Fe}}=55.845$, $A_{\text{Cu}}=63.546$, $A_{\text{Al}}=26.982$, $A_{\text{Cr}}=51.996$ g/mol.
>
> **(a)** Take 100 g: $n_{\text{C}}=0.80/12.011=0.0666$ mol, $n_{\text{Fe}}=99.20/55.845=1.7764$ mol.
>
> $C'_{\text{C}}=\dfrac{0.0666}{0.0666+1.7764}\times100=3.61\ \text{at\%}$
>
> **(b)** $n_{\text{Cu}}=3.0/63.546=0.04721$ mol, $n_{\text{Al}}=97.0/26.982=3.5950$ mol.
>
> $C'_{\text{Cu}}=\dfrac{0.04721}{0.04721+3.5950}\times100=1.30\ \text{at\%}$
>
> **(c)** Take 100 atoms: 10 Cr and 90 Fe. $m_{\text{Cr}}=10(51.996)=519.96$, $m_{\text{Fe}}=90(55.845)=5026.05$.
>
> $C_{\text{Cr}}=\dfrac{519.96}{519.96+5026.05}\times100=9.38\ \text{wt\%}$
>
> > [!success] Answer
> > (a) 3.61 at% C, so a steel at the eutectoid composition (0.8 wt%) has about 1 carbon atom in 28; (b) 1.30 at% Cu; (c) 9.38 wt% Cr. A light solute has a much larger atom percent than weight percent; a heavy one the opposite.

### 2.5 Point defects in ionic solids

An ionic crystal must stay electrically neutral, so its point defects come in charge-balanced groups.

> [!info] Frenkel and Schottky defects
> A **Frenkel defect** is a **cation vacancy paired with a cation interstitial**: the small cation leaves its site for a nearby hole, and the number of ions is unchanged.
>
> A **Schottky defect** is a **cation vacancy paired with an anion vacancy** (a missing ion pair in the ratio that keeps neutrality, for example one Na$^+$ and one Cl$^-$ in NaCl).
>
> *(Callister, Imperfections; Askeland, Imperfections)*

> [!tip] Quick fact
> **Frenkel** = vacancy plus interstitial of the same ion. **Schottky** = a pair of cation and anion vacancies. Missing ion pairs are defects of **ionic** crystals; a pure metal has none.

---

## 3. Line defects: dislocations

### 3.1 Edge, screw and mixed types

> [!info] Dislocation
> A **dislocation** is a one-dimensional (linear) defect around which some atoms are misaligned. It is the boundary between the part of a slip plane that has slipped and the part that has not. Dislocations are produced during solidification, during plastic deformation, and by the thermal stresses of rapid cooling.
>
> The dislocation is identified by two vectors: the **dislocation line** direction $\mathbf{t}$ (a line along the core) and the **Burgers vector** $\mathbf{b}$ (the magnitude and direction of the lattice distortion).
>
> *(Callister, Imperfections; Askeland, Imperfections)*

**Edge dislocation.** Imagine an extra half-plane of atoms inserted into the crystal, ending inside it. The edge of the half-plane is the dislocation line. Above the line the lattice is in compression, below it in tension. The symbol is $\perp$ (the vertical stroke points to the extra half-plane). The Burgers vector is **perpendicular to the dislocation line**.

![[4.2-03-edge-dislocation.png|520]]
*Fig. 5. Edge dislocation computed from the isotropic-elasticity displacement field of a dislocation with $b$ equal to one lattice spacing: the extra half-plane enters from above, ending at $\perp$. A Burgers circuit (red, equal number of atom steps on each side) fails to close in the crystal containing the dislocation; the closing vector is $\mathbf{b}$. (Callister, Imperfections)*

**Screw dislocation.** Cut a crystal partway along a plane and shear one side by one lattice vector parallel to the cut edge. The planes spiral around the dislocation line like a ramp. The Burgers vector is **parallel to the dislocation line**.

**Mixed dislocation.** In a real crystal the dislocation line is a curve. Where it is perpendicular to $\mathbf{b}$ the segment is pure edge, where parallel to $\mathbf{b}$ pure screw, and in between **mixed**, with edge and screw components. A dislocation line cannot end inside the crystal; it terminates at a surface, at a grain boundary, at another dislocation, or closes on itself as a loop.

![[4.2-04-dislocation-line-mixed.png|480]]
*Fig. 6. Slip plane from above. The slipped region (shaded) is bounded by one dislocation line, red. At the edge it meets the front face perpendicular to $\mathbf{b}$ (edge character), at the side face parallel to $\mathbf{b}$ (screw character), and between them is mixed. (Callister, Imperfections)*

| | Edge | Screw | Mixed |
|---|---|---|---|
| Line relative to $\mathbf{b}$ | perpendicular | parallel | any angle between |
| Lattice distortion | extra half-plane, compression above, tension below | planes spiral about the line | both |
| Motion by slip | in the direction of $\mathbf{b}$, in the plane containing $\mathbf{b}$ and the line | perpendicular to $\mathbf{b}$, in any plane containing the line (cross-slip) | both |
| Can leave the slip plane by climb | yes (vacancy diffusion adds or removes atoms of the half-plane) | no (cross-slip instead) | the edge part |

> [!tip] Quick fact
> - **Edge:** $\mathbf{b}\perp$ line. **Screw:** $\mathbf{b}\parallel$ line. **Mixed:** neither.
> - In every case the dislocation moves in the plane of slip under a **shear** stress, and the crystal above the plane shifts by $\mathbf{b}$ relative to the crystal below.
> - A dislocation is the board answer for "a crystal imperfection of severe atomic misfit along a line".

### 3.2 The Burgers vector

> [!info] Burgers vector and Burgers circuit
> The **Burgers circuit** is a closed loop of equal numbers of lattice steps in each direction drawn around a dislocation line in the imperfect crystal. Traced in the same way through a perfect crystal it fails to close. The vector joining the end to the start of the circuit is the **Burgers vector** $\mathbf{b}$.
>
> $\mathbf{b}$ is a **lattice vector**: it joins two equivalent atoms. It is the same all along one dislocation line and sets how far the crystal slips each time the dislocation passes. Units: length (nm).
>
> *(Callister, Imperfections; Askeland, Imperfections)*

The slip direction in a metal is the close-packed direction, so $\mathbf{b}$ lies along the shortest lattice vector:

| Structure | Burgers vector | Magnitude $b$ | Slip plane family |
|---|---|---|---|
| FCC | $\dfrac{a}{2}\langle110\rangle$ | $\dfrac{a}{\sqrt2}$ = 0.707$a$ | {111} |
| BCC | $\dfrac{a}{2}\langle111\rangle$ | $\dfrac{a\sqrt3}{2}$ = 0.866$a$ | {110} (also {112}, {123}) |
| HCP | $\dfrac{a}{3}\langle11\bar20\rangle$ | $a$ | basal (0001) |

(The slip systems are treated in [[Mechanical Properties, Dislocations and Strengthening]].)

### 3.3 Dislocation density and energy

> [!info] Dislocation density
> The **dislocation density** $\rho_d$ is the total length of dislocation line per unit volume of crystal, equivalently the number of dislocation lines that intersect a unit area of a random cut.
>
> Units: m/m$^3$ = m$^{-2}$ (also written mm/mm$^3$ or cm$^{-2}$).
>
> Typical values *(Callister, Imperfections)*: carefully solidified metal crystals as low as $10^{3}$ mm$^{-2}$ ($10^{9}$ m$^{-2}$); annealed polycrystalline metals about $10^{10}$ to $10^{12}$ m$^{-2}$ ($10^4$ to $10^6$ mm$^{-2}$); heavily cold-worked metals up to about $10^{14}$ to $10^{16}$ m$^{-2}$ ($10^8$ to $10^{10}$ mm$^{-2}$).

Annealing lowers the density; cold work raises it by several orders of magnitude, which is why the metal gets harder ([[Mechanical Properties, Dislocations and Strengthening]]).

The strain field around the line stores elastic energy per unit length of the order

$$E_{\ell}\approx\frac{1}{2}Gb^{2}\ \text{(to}\ Gb^{2})$$

with $G$ the shear modulus. Because the energy is proportional to $b^2$, a long dislocation tends to split into dislocations with a shorter Burgers vector, and nature keeps $b$ as short as the lattice permits.

> [!example] Worked Example 4. Burgers vectors and line energy (board-style)
> Copper is FCC with $a=0.3615$ nm and shear modulus $G=48$ GPa. Iron (BCC) has $a=0.2866$ nm. (a) Find the magnitude of the Burgers vector of each. (b) Estimate the energy per metre of a dislocation line in copper using $E_\ell=\tfrac12Gb^2$. (c) Find the length of dislocation line in 1 cm$^3$ of a metal at a density of $10^{10}$ m$^{-2}$ and at $10^{15}$ m$^{-2}$.
>
> **(a) Burgers vectors.**
>
> $b_{\text{Cu}}=\dfrac{a}{\sqrt2}=\dfrac{0.3615}{1.4142}=0.2556\ \text{nm}$
>
> $b_{\text{Fe}}=\dfrac{a\sqrt3}{2}=\dfrac{0.2866(1.7321)}{2}=0.2482\ \text{nm}$
>
> **(b) Line energy of copper.**
>
> $E_\ell=\dfrac12(48\times10^{9}\ \text{Pa})(0.2556\times10^{-9}\ \text{m})^2=1.57\times10^{-9}\ \text{J/m}$
>
> Per atom length $b$ this is $E_\ell b=4.0\times10^{-19}$ J $=2.5$ eV: a few electron-volts for each atomic spacing of line.
>
> **(c) Length in 1 cm$^3$ = $10^{-6}$ m$^3$.**
>
> $L=\rho_dV=(10^{10}\ \text{m}^{-2})(10^{-6}\ \text{m}^3)=10^{4}\ \text{m}=10\ \text{km}$ (annealed)
>
> $L=(10^{15}\ \text{m}^{-2})(10^{-6}\ \text{m}^3)=10^{9}\ \text{m}=10^{6}\ \text{km}$ (heavily cold-worked)
>
> > [!success] Answer
> > (a) $b_{\text{Cu}}=0.256$ nm, $b_{\text{Fe}}=0.248$ nm, each about one nearest-neighbour distance. (b) About $1.6\times10^{-9}$ J/m (2.5 eV per $b$). (c) 10 km of line in a cubic centimetre of annealed metal; $10^6$ km after heavy cold work, more than twice the distance to the Moon.

---

## 4. Interfacial and bulk defects

### 4.1 External surfaces

The atoms at a free surface have fewer neighbours than those inside, so they carry a higher energy (the **surface energy**, J/m$^2$). Materials reduce surface area when they can: liquid drops are round, and the small crystals in a sintered compact coarsen and fuse. Surface energy is also why a surface is the favoured place for vacancy formation and for the start of corrosion and fatigue cracks.

### 4.2 Grain boundaries

> [!info] Grain and grain boundary
> A **grain** is one single crystal inside a polycrystalline solid: a region in which the lattice has one orientation. A **grain boundary** is the interface, a few atomic diameters thick, between two grains of different crystallographic orientation. A metal cast from the melt solidifies as many grains, each nucleated separately.
>
> *(Callister, Imperfections)*

Atoms at the boundary are not in a regular lattice relative to either grain: there are fewer bonds, open space and a boundary energy. Three consequences follow.

- **Strength.** A grain boundary is a barrier to dislocation motion, so a **fine-grained** metal is stronger and harder at ordinary temperatures. The quantitative law, the Hall-Petch equation, is in [[Mechanical Properties, Dislocations and Strengthening]].
- **Diffusion.** Atoms migrate faster along a boundary than through the lattice (Section 8.3).

![[4.2-05-grain-and-twin-boundaries.png|640]]
*Fig. 7. (a) Low-angle tilt boundary: a small misorientation, with the lattices on either side of the dashed line joined by an array of edge dislocations. (b) High-angle boundary: a large misorientation, a disordered thin region. (c) Twin boundary: the lattice on one side is the mirror image of the other. Atom positions generated by rotating or mirroring a square lattice; schematic. (Callister, Imperfections)*

- A **low-angle** boundary (misorientation below about 10 degrees) is a wall of edge dislocations. For a tilt boundary of misorientation $\theta$ (radians), the spacing between dislocations is $D\approx b/\theta$.
- A **high-angle** boundary has a larger misorientation, a wider disordered zone, and a higher energy.

At high temperature the boundary slides, so **fine grain is poor for creep** and a coarse-grained or single-crystal material is preferred for turbine blades; this is why the answer to "which property is adversely affected by grain refinement" is **creep resistance** (see [[Mechanical Properties, Dislocations and Strengthening]]).

> [!tip] Quick fact
> - **Fine grain:** higher yield strength and hardness, better toughness, **lower creep resistance**.
> - Heat-treated steel is kept **fine-grained** for strength and toughness; heating well above the A$_3$ line coarsens the grain, and cooling back does **not** make the grains smaller again.

### 4.3 Twin boundaries

> [!info] Twin boundary
> A **twin boundary** is a special grain boundary across which the atoms on one side are the **mirror image** of those on the other, with respect to the boundary plane. The region between two such boundaries is a **twin**.
>
> - **Annealing twins** form during recrystallization and grain growth of an FCC metal (copper, brass).
> - **Deformation (mechanical) twins** form by shear when a BCC or HCP metal is loaded rapidly or at low temperature; they are lens-shaped.
>
> *(Callister, Imperfections; Smith and Hashemi)*

Twinning also deforms the crystal, as an alternative to slip; the topic belongs to [[Mechanical Properties, Dislocations and Strengthening]].

### 4.4 Stacking faults, phase boundaries, bulk defects

A **stacking fault** is an error in the stacking sequence of close-packed planes (FCC stacks ABCABC; a missing or extra plane leaves a thin HCP-like layer). A **phase boundary** separates two phases of different structure or composition, as between ferrite and cementite in pearlite.

**Bulk (volume) defects** are three-dimensional and arise in processing: **pores and voids** (gas evolved on solidification, incomplete sintering), **cracks**, and **inclusions** (oxides, sulfides, slag), all of which concentrate stress and cut strength and fatigue life; and **precipitates**, small second-phase particles that obstruct dislocations and so strengthen the metal (age hardening).

> [!tip] Quick fact
> Not every defect is harmful. **Precipitates** and **solute atoms** are added on purpose to strengthen a metal; **voids, cracks and large inclusions** are the harmful ones.

---

## 5. Microscopy and grain size

### 5.1 Microscopes

**Microstructure** is the arrangement of grains, phases and defects visible under a microscope. The properties of a metal depend on it as much as on its composition, so metallography (the examination of polished and etched sections) is the routine test for heat treatment, grain size, decarburization depth, inclusions and failure origin.

![[4.2-11-microscopy-resolution.png|560]]
*Fig. 8. Smallest feature each instrument resolves, against the sizes of the structural features. The eye cannot see grains below about 0.1 mm; the optical microscope sees grains and phases; the SEM sees fracture surfaces and fine precipitates; only the TEM resolves dislocations and atom columns. Representative values. (Callister, Imperfections)*

| Instrument | Principle | Typical limit and use |
|---|---|---|
| **Optical (light) microscope** | reflected light from a polished, etched surface | magnification to about 2,000 times, resolution about 0.2 micrometre; grains, phases, inclusions |
| **Scanning electron microscope (SEM)** | a focused electron beam scans the surface; emitted electrons form the image | large depth of field; **fracture surfaces**, surface topography |
| **Transmission electron microscope (TEM)** | an electron beam passes through a **thin foil** | highest resolution, to atomic scale; **dislocations, precipitates, stacking faults** |

> [!tip] Quick fact
> - **Light microscope:** polished and etched opaque surface, grains and phases. **SEM:** surface and fracture topography. **TEM:** thin foil, sees **dislocations**.
> - An electron microscope's resolution is better than a light microscope's because the **wavelength** of the electrons is far shorter than that of visible light.
> - Optical metallography: the specimen is **cut, mounted, ground, polished, etched** and then viewed.

### 5.2 Etching

A polished metal surface is a featureless mirror. An **etchant** attacks the surface selectively, and the contrast makes the structure visible.

- **Grain boundaries** are attacked faster (higher energy), so they appear as dark lines.
- **Different grains** are attacked at different rates according to their orientation, so they differ in brightness.
- **Different phases** are attacked at different rates or take different colors.

Common etchants for steel are **nital** (2 % nitric acid in ethyl alcohol) and **picral** (5 % picric acid in ethyl alcohol); both are used for medium- and high-carbon steel, pearlitic steel and cast iron, and picral resolves the pearlite lamellae best. Typical appearances under the light microscope: **ferrite is the light phase**, **pearlite** shows a fine lamellar fingerprint pattern in which the thin cementite layers mostly appear dark, **massive cementite** (white cast iron) appears white, and **graphite** in gray cast iron is seen as dark flakes even in the unetched section.[^appearance]

### 5.3 The ASTM grain size number

Grain size is reported as the **ASTM grain size number** $n$ (also written $G$), set by the standard ASTM E112. The definition counts grains on a micrograph.

> [!info] ASTM grain size number
> $$N=2^{\,n-1}$$
>
> $N$ is the number of grains per **square inch** in a micrograph taken at a magnification of **100 times** (100X), of the picture. $n$ is the ASTM grain size number, a whole number for the specification and a decimal when computed from a count.
>
> **A larger $n$ means more, smaller grains.** $n$ runs from 1 (coarse) to about 10 or more (fine).
>
> If the picture is taken at another magnification $M$, the count in 1 in$^2$ of the picture is converted to the 100X count by
>
> $$N_{100}=N_M\left(\frac{M}{100}\right)^2 \qquad\text{then}\qquad n=1+\frac{\ln N_{100}}{\ln 2}=1+3.322\log_{10}N_{100}$$
>
> *(Callister, Imperfections; ASTM E112)*

Each increase of $n$ by one **doubles** the number of grains per unit area. The grain diameter then falls by $\sqrt2$, so a rise of four numbers halves the diameter. Because 1 in$^2$ at 100X is $10^{-4}$ in$^2$ of real specimen, one grain per square inch at 100X is $10^4$ grains per in$^2$ on the specimen or $15.5$ grains/mm$^2$.

![[4.2-06-astm-grain-size.png|480]]
*Fig. 9. ASTM grain size number against the 100X count (left axis) and the approximate mean grain diameter (right axis, $d\approx1/\sqrt{\text{grains per mm}^2}$). Computed.*

| ASTM $n$ | $N$ at 100X (grains/in$^2$) | Grains per mm$^2$ on the specimen | Mean diameter (mm), approx. |
|---|---|---|---|
| 1 | 1 | 15.5 | 0.254 |
| 2 | 2 | 31.0 | 0.180 |
| 3 | 4 | 62.0 | 0.127 |
| 4 | 8 | 124 | 0.090 |
| 5 | 16 | 248 | 0.064 |
| 6 | 32 | 496 | 0.045 |
| 7 | 64 | 992 | 0.032 |
| 8 | 128 | 1,984 | 0.022 |

> [!example] Worked Example 5. ASTM grain size from a count (board-style, definition of ASTM E112 as in Callister, Imperfections)
> (a) A micrograph taken at 100X shows 45 grains in 1 in$^2$. Find the ASTM grain size number. (b) A micrograph at 85X shows 50 grains in 1 in$^2$. Find $n$. (c) A steel has a mean grain diameter of 0.050 mm. Estimate $n$ from the area per grain.
>
> **(a)** $N=2^{n-1}$, so $n=1+\ln 45/\ln 2=1+3.807/0.6931=1+5.492=6.49$.
>
> **(b)** Convert to 100X: $N_{100}=50(85/100)^2=50(0.7225)=36.1$ grains/in$^2$.
>
> $n=1+\ln36.1/\ln2=1+5.175=6.17$
>
> **(c)** Treat each grain as occupying $d^2$: grains per mm$^2$ on the specimen $=1/d^2=1/0.050^2=400$. Convert to the 100X count per in$^2$ of picture: $N_{100}=400\times645.16/10^4=25.8$ (since $1\ \text{in}^2=645.16\ \text{mm}^2$ and the picture is magnified $10^2$ in each direction).
>
> $n=1+\ln25.8/\ln2=1+4.69=5.69$
>
> > [!success] Answer
> > (a) $n=6.5$. (b) $n=6.2$. (c) $n\approx5.7$. The estimate in (c) is approximate; the standard also allows the intercept method (mean number of grains crossed by a test line) and a comparison chart.

---

## 6. Diffusion mechanisms

> [!info] Diffusion
> **Diffusion** is the transport of atoms (or molecules) through a material by thermally activated atomic motion, in solid, liquid or gas. In a solid the net motion is from a region of high concentration to one of low, tending to remove the concentration difference.
>
> - **Self-diffusion:** atoms of a pure metal change places with their own kind (observed with a radioactive tracer). No net mass moves.
> - **Interdiffusion (impurity diffusion):** atoms of one metal diffuse into another; the concentration profile smooths.
>
> *(Callister, Diffusion; Askeland, Atom Movements)*

**Two atomic mechanisms** operate in crystals.

> [!info] Vacancy (substitutional) diffusion
> An atom moves from its lattice site into an **adjacent vacancy**. The vacancy moves the other way. Therefore the rate depends on (i) the number of vacancies and (ii) the energy to move an atom, which includes pushing between neighbours. Self-diffusion and the diffusion of **substitutional** impurities in metals take place this way.

> [!info] Interstitial diffusion
> A small atom jumps from one **interstitial site** to a neighbouring one without displacing a host atom and without needing a vacancy. Carbon, nitrogen, hydrogen and oxygen in metals diffuse in this way.
>
> *(Callister, Diffusion)*

![[4.2-07-diffusion-mechanisms.png|620]]
*Fig. 10. (a) Vacancy diffusion: the atom and the vacancy exchange places. (b) Interstitial diffusion: a small atom hops between interstitial sites. Schematic. (Callister, Diffusion)*

**Interstitial diffusion is much faster than vacancy diffusion**, for two reasons. There are many more empty interstitial sites than vacancies, and a small atom needs less energy to move. The effect is large: at 700 deg C in BCC iron the diffusion coefficient of carbon is about **3 million times** that of iron (Section 8.2). That is why carbon can be added to a steel surface in hours (Section 9) while the iron atoms stay where they are.

> [!tip] Quick fact
> - **Vacancy mechanism:** substitutional atoms, self-diffusion, needs vacancies, slower.
> - **Interstitial mechanism:** small atoms (C, N, H, O), no vacancy needed, **faster**.
> - Vacancy concentration rises exponentially with temperature, so **substitutional diffusion is very strongly temperature dependent**.

---

## 7. Fick's laws

### 7.1 Fick's first law: steady-state diffusion

> [!info] Diffusion flux and Fick's first law
> The **diffusion flux** $J$ is the mass (or number of atoms) crossing unit area perpendicular to the direction of motion per unit time.
>
> Units: kg/(m$^2\cdot$s) or atoms/(m$^2\cdot$s).
>
> **Steady state** means the flux does not change with time, so the concentration profile does not change either. **Fick's first law:**
>
> $$J=-D\frac{dC}{dx}$$
>
> $D$ is the **diffusion coefficient** (diffusivity), m$^2$/s; $C$ is concentration, kg/m$^3$ or atoms/m$^3$; $dC/dx$ is the **concentration gradient**. The minus sign says the flux runs **down** the gradient, from high to low concentration. For a linear profile between two faces a distance $\Delta x$ apart,
>
> $$J=-D\frac{C_2-C_1}{x_2-x_1}=D\frac{C_1-C_2}{\Delta x}$$
>
> *(Callister, Diffusion; Askeland, Atom Movements)*


![[4.2-08-steady-state-profile.png|480]]
*Fig. 11. Steady-state diffusion through a wall: a straight concentration profile, a constant flux down the gradient. Numbers of Example 6. Computed.*

> [!example] Worked Example 6. Steady-state flux of carbon through an iron wall (board-style, relation of Callister, Diffusion)
> A 5.0 mm thick wall of BCC ($\alpha$) iron separates a carbon-rich gas from a carbon-poor gas at 500 deg C. The carbon concentration in the iron is 1.2 kg/m$^3$ at one face and 0.8 kg/m$^3$ at the other. At 500 deg C the diffusion coefficient of carbon in $\alpha$-iron is $D=D_0\exp(-Q_d/RT)$ with $D_0=6.2\times10^{-7}$ m$^2$/s and $Q_d=80$ kJ/mol. Find the flux and the mass of carbon passing through 2.0 m$^2$ of wall in one day.
>
> **Basis.** Steady state; linear profile; $T=773$ K; $R=8.314$ J/(mol$\cdot$K).
>
> **Step 1. Diffusion coefficient.**
>
> $D=(6.2\times10^{-7}\ \text{m}^2/\text{s})\exp\left[-\dfrac{80{,}000\ \text{J/mol}}{(8.314\ \text{J/mol}\cdot\text{K})(773\ \text{K})}\right]=(6.2\times10^{-7})\exp(-12.45)$
>
> $D=2.43\times10^{-12}\ \text{m}^2/\text{s}$
>
> **Step 2. Flux.**
>
> $J=D\dfrac{C_1-C_2}{\Delta x}=(2.43\times10^{-12})\dfrac{1.2-0.8\ \text{kg/m}^3}{0.0050\ \text{m}}=1.95\times10^{-10}\ \text{kg/(m}^2\cdot\text{s)}$
>
> **Step 3. Mass in one day through 2.0 m$^2$.**
>
> $m=JAt=(1.95\times10^{-10})(2.0\ \text{m}^2)(86{,}400\ \text{s})=3.37\times10^{-5}\ \text{kg}$
>
> > [!success] Answer
> > $J\approx1.95\times10^{-10}$ kg/(m$^2\cdot$s); about 0.034 g of carbon per day through 2 m$^2$. Doubling the wall thickness halves the flux.

### 7.2 Fick's second law: non-steady-state diffusion

In nearly all practical cases (carburizing a gear, homogenizing a casting) the concentration at a point changes with time. The rate of change of concentration is set by the **second law**:

> [!info] Fick's second law
> $$\frac{\partial C}{\partial t}=D\frac{\partial^2C}{\partial x^2}\qquad\text{(for }D\text{ independent of composition)}$$
>
> It follows from the first law and conservation of mass. Its solution depends on the boundary conditions. For a **semi-infinite solid** whose surface is held at a **constant surface concentration** $C_s$ from $t=0$, with a uniform initial concentration $C_0$, the solution is
>
> $$\frac{C_x-C_0}{C_s-C_0}=1-\operatorname{erf}\left(\frac{x}{2\sqrt{Dt}}\right)$$
>
> $C_x$ is the concentration at depth $x$ after time $t$; $\operatorname{erf}$ is the **Gaussian error function**. Equivalently $\dfrac{C_s-C_x}{C_s-C_0}=\operatorname{erf}\left(\dfrac{x}{2\sqrt{Dt}}\right)$.
>
> *(Callister, Diffusion; Askeland, Atom Movements)*

**Using the error function.** The function $\operatorname{erf}(z)$ is tabulated; it rises from 0 at $z=0$ to 1 at large $z$ (0.99 at $z=1.8$). The board uses a short table with interpolation.

| $z$ | 0 | 0.10 | 0.20 | 0.30 | 0.35 | 0.40 | 0.50 | 0.60 | 0.70 | 0.80 | 0.90 | 1.0 | 1.5 | 2.0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| erf $z$ | 0 | 0.1125 | 0.2227 | 0.3286 | 0.3794 | 0.4284 | 0.5205 | 0.6039 | 0.6778 | 0.7421 | 0.7969 | 0.8427 | 0.9661 | 0.9953 |

**The one fact that makes the law useful.** Everything in the solution depends on the single combination $x/(2\sqrt{Dt})$. Therefore **any fixed concentration $C_x$ is found at a depth where $x/(2\sqrt{Dt})$ has a fixed value**, so

$$\frac{x^{2}}{Dt}=\text{constant}\qquad\Rightarrow\qquad x\propto\sqrt{Dt}$$

For a given composition target, the depth of the case grows as the **square root of time**: four times the time doubles the depth, and a case of half the depth needs a quarter of the time. The same relation says that to achieve the same result by diffusion, $Dt$ must be the same, which is how one heat treatment is converted into another (Example 10).

![[4.2-09-carburizing-profiles.png|560]]
*Fig. 12. Carbon profiles in a 0.25 wt% C steel carburized at 950 deg C with the surface held at 1.20 wt% C, from the error-function solution with $D=1.10\times10^{-11}$ m$^2$/s. The target of 0.80 wt% at 0.5 mm is reached after 10.3 h (Example 8). Computed.*

> [!tip] Quick fact
> - **Fick's 1st law:** $J=-D\,dC/dx$ (steady state, constant flux). **Fick's 2nd law:** $\partial C/\partial t=D\,\partial^2C/\partial x^2$ (profile changing with time).
> - The error-function solution applies to a **semi-infinite solid with constant surface composition**, the case of carburizing and decarburizing.
> - Depth for a given concentration: **$x\propto\sqrt{Dt}$**. Four times as long gives twice the depth.

---

## 8. Temperature dependence of diffusion

### 8.1 The Arrhenius law

> [!info] Diffusion coefficient and activation energy
> The diffusion coefficient depends exponentially on temperature:
>
> $$D=D_0\exp\left(-\frac{Q_d}{RT}\right)$$
>
> $D_0$ is a temperature-independent **pre-exponential constant** (m$^2$/s); $Q_d$ is the **activation energy for diffusion** (J/mol or eV/atom); $R=8.314$ J/(mol$\cdot$K) (or $k=8.62\times10^{-5}$ eV/(atom$\cdot$K) with $Q_d$ in eV); $T$ is the **absolute** temperature (K).
>
> Taking logarithms gives a straight line in $1/T$:
>
> $$\ln D=\ln D_0-\frac{Q_d}{R}\left(\frac{1}{T}\right)\qquad\log_{10}D=\log_{10}D_0-\frac{Q_d}{2.303R}\left(\frac{1}{T}\right)$$
>
> The slope of $\ln D$ against $1/T$ is $-Q_d/R$; the intercept is $\ln D_0$. From two measurements at $T_1$ and $T_2$:
>
> $$Q_d=R\,\frac{\ln(D_2/D_1)}{1/T_1-1/T_2}$$
>
> *(Callister, Diffusion; Askeland, Atom Movements)*

$Q_d$ is the energy barrier an atom must clear to jump. It is larger for substitutional than for interstitial diffusion, since a substitutional atom needs a vacancy as well as the energy to move into it. A **large $Q_d$ means a steep Arrhenius line**.

Diffusion data of common systems (values of Callister's table, rounded; other editions differ slightly):

| Diffusing species | Host | $D_0$ (m$^2$/s) | $Q_d$ (kJ/mol) | Temperature (deg C) | $D$ at that temperature (m$^2$/s) |
|---|---|---|---|---|---|
| C | $\alpha$-Fe (BCC) | $6.2\times10^{-7}$ | 80 | 700 | $3.1\times10^{-11}$ |
| C | $\gamma$-Fe (FCC) | $2.3\times10^{-5}$ | 148 | 900 | $5.9\times10^{-12}$ |
| Fe | $\alpha$-Fe (BCC) | $2.8\times10^{-4}$ | 251 | 700 | $9.4\times10^{-18}$ |
| Fe | $\gamma$-Fe (FCC) | $5.0\times10^{-5}$ | 284 | 900 | $1.1\times10^{-17}$ |
| Cu | Cu | $7.8\times10^{-5}$ | 211 | 700 | $3.7\times10^{-16}$ |
| Zn | Cu | $2.4\times10^{-5}$ | 189 | 700 | $1.7\times10^{-15}$ |
| Al | Al | $2.3\times10^{-4}$ | 144 | 500 | $4.3\times10^{-14}$ |
| Cu | Al | $6.5\times10^{-5}$ | 136 | 500 | $4.2\times10^{-14}$ |

The $\alpha$ phase of iron exists below 912 deg C and the $\gamma$ phase between 912 and 1394 deg C, so each iron value is given inside its own range.

![[4.2-10-arrhenius-diffusivity.png|560]]
*Fig. 13. Arrhenius plot of the data above, each system drawn only over the range in which that host phase exists. Computed from the tabulated $D_0$ and $Q_d$. (Callister, Diffusion)*

### 8.2 Trends in the diffusion data

- **Interstitial against substitutional.** Carbon in $\alpha$-iron has $Q_d=80$ kJ/mol, iron in $\alpha$-iron has 251 kJ/mol. At 700 deg C (973 K) the carbon coefficient is about 3 million times larger (about $3\times10^{-11}$ against $9\times10^{-18}$ m$^2$/s at 700 deg C).
- **BCC against FCC.** The same species moves faster in the open BCC lattice: carbon in BCC iron against carbon in FCC iron, and $Q_d=80$ against 148 kJ/mol. Per Fig. 13 the curves for the two phases do not join at 912 deg C, since the lattices are different.
- **Melting temperature.** A material with a high melting point (strong bonds) has a high $Q_d$ for self-diffusion. Aluminium (low melting point) self-diffuses with 144 kJ/mol, copper with 211, $\gamma$-iron with 284.
- **Sensitivity.** Near 900 deg C a rise of 50 K raises $D$ for carbon in $\gamma$-iron by about 86 % (Example 9); carburizing times are therefore very sensitive to furnace temperature.

### 8.3 Other factors that raise the diffusion rate

Besides higher temperature, diffusion is faster for a small atom that moves interstitially, in an open structure (BCC against FCC), and in a host of low melting point. **Grain boundaries, dislocations and free surfaces** are "short-circuit paths" along which atoms move faster than through the lattice; they matter most at low temperature, where lattice diffusion is very slow, so a fine-grained metal has more fast paths than a coarse one.

> [!example] Worked Example 7. Activation energy and $D_0$ from two measurements (board-style, Arrhenius relation of Callister, Diffusion)
> The diffusion coefficient of a substitutional solute in a metal is $1.05\times10^{-15}$ m$^2$/s at 1000 K and $5.9\times10^{-14}$ m$^2$/s at 1200 K. Find $Q_d$ and $D_0$, then $D$ at 1100 K and the temperature at which $D=1\times10^{-13}$ m$^2$/s.
>
> **Basis.** $R=8.314$ J/(mol$\cdot$K).
>
> **Step 1. Activation energy.**
>
> $Q_d=R\dfrac{\ln(D_2/D_1)}{1/T_1-1/T_2}=8.314\dfrac{\ln(5.9\times10^{-14}/1.05\times10^{-15})}{1/1000-1/1200}$
>
> $\ln(56.19)=4.029$; $\ 1/1000-1/1200=1.667\times10^{-4}\ \text{K}^{-1}$
>
> $Q_d=8.314\times\dfrac{4.029}{1.667\times10^{-4}}=2.010\times10^{5}\ \text{J/mol}=201\ \text{kJ/mol}\ (2.08\ \text{eV/atom})$
>
> **Step 2. Pre-exponential.**
>
> $D_0=\dfrac{D_1}{\exp(-Q_d/RT_1)}=\dfrac{1.05\times10^{-15}}{\exp\left[-\dfrac{201{,}000}{8.314(1000)}\right]}=\dfrac{1.05\times10^{-15}}{3.18\times10^{-11}}=3.3\times10^{-5}\ \text{m}^2/\text{s}$
>
> **Step 3. $D$ at 1100 K.**
>
> $D=3.3\times10^{-5}\exp\left[-\dfrac{201{,}000}{8.314(1100)}\right]=3.3\times10^{-5}\exp(-21.98)=9.5\times10^{-15}\ \text{m}^2/\text{s}$
>
> **Step 4. Temperature for $D=10^{-13}$ m$^2$/s.**
>
> $T=\dfrac{-Q_d/R}{\ln(D/D_0)}=\dfrac{-24{,}170}{\ln(10^{-13}/3.3\times10^{-5})}=\dfrac{-24{,}170}{-19.61}=1232\ \text{K}=959\ \text{deg C}$
>
> > [!success] Answer
> > $Q_d\approx201$ kJ/mol (2.08 eV), $D_0\approx3.3\times10^{-5}$ m$^2$/s, $D(1100\ \text{K})\approx9.5\times10^{-15}$ m$^2$/s, and $D=10^{-13}$ m$^2$/s at about 1232 K (959 deg C).

---

## 9. Diffusion in industry: case hardening and related treatments

### 9.1 Carburizing

> [!info] Carburizing (case carburizing, cementation)
> **Carburizing** is a case-hardening process in which the **carbon content of the surface layer of a low-carbon steel is increased** by heating it, in the austenite range, in contact with a carbon-rich medium. The part is then quenched and tempered: the high-carbon case becomes hard martensite; the low-carbon core stays tough.
>
> - **Steel:** low-carbon, typically 0.10 to 0.25 % C.
> - **Temperature:** about **900 to 950 deg C (1650 to 1750 deg F)**, above the A$_3$, where the steel is austenite (FCC) and dissolves more than 1 % carbon.
> - **Media:** pack (charcoal and energizer, in a closed box), **gas** (hydrocarbon atmosphere, most common today), **liquid** (molten salt bath, a thinner case than pack or gas; with sodium cyanide the process is cyaniding, Section 9.3).
> - **Case depth:** typically 0.5 to 2 mm, set by time; **case hardness** after quench and temper is about **55 to 60 HRC** (about 550 to 650 HB).
>
> *(Faires, Materials; Callister, Diffusion)*

The furnace atmosphere fixes the **surface carbon** $C_s$ (typically 0.8 to 1.2 wt%), the steel starts at $C_0$, and the case profile is the error-function solution of Section 7.2. **Time and temperature** are the controls; the case depth grows as $\sqrt{Dt}$.

> [!example] Worked Example 8. Carburizing time (board-style, error-function solution of Callister, Diffusion)
> A steel gear with 0.25 wt% C is carburized at 950 deg C in an atmosphere that holds the surface at 1.20 wt% C. How long does it take for the carbon at 0.50 mm depth to reach 0.80 wt%? Use $D_0=2.3\times10^{-5}$ m$^2$/s and $Q_d=148$ kJ/mol for carbon in $\gamma$-iron.
>
> **Basis.** Semi-infinite solid, constant surface concentration; $T=1223$ K; $C_0=0.25$, $C_s=1.20$, $C_x=0.80$ wt% C; $x=0.50\times10^{-3}$ m.
>
> **Step 1. Diffusion coefficient.**
>
> $D=(2.3\times10^{-5})\exp\left[-\dfrac{148{,}000}{8.314(1223.15)}\right]=(2.3\times10^{-5})\exp(-14.555)=1.10\times10^{-11}\ \text{m}^2/\text{s}$
>
> **Step 2. Error-function argument.**
>
> $\dfrac{C_s-C_x}{C_s-C_0}=\dfrac{1.20-0.80}{1.20-0.25}=0.4211=\operatorname{erf}(z)$
>
> Table values bracket $z$:
>
> | $z$ | erf $z$ |
> |---|---|
> | 0.35 | 0.3794 |
> | **$z$** | **0.4211** |
> | 0.40 | 0.4284 |
>
> $z=0.35+\dfrac{0.4211-0.3794}{0.4284-0.3794}(0.40-0.35)=0.35+0.851(0.05)=0.392$
>
> **Step 3. Solve for time.**
>
> $\dfrac{x}{2\sqrt{Dt}}=z\ \Rightarrow\ t=\dfrac{x^2}{4Dz^2}=\dfrac{(0.50\times10^{-3}\ \text{m})^2}{4(1.10\times10^{-11}\ \text{m}^2/\text{s})(0.392)^2}$
>
> $t=\dfrac{2.5\times10^{-7}}{6.76\times10^{-12}}=3.70\times10^{4}\ \text{s}=10.3\ \text{h}$
>
> > [!success] Answer
> > About **10.3 h** at 950 deg C. The sensitivity to temperature is large: at 925 deg C the same case needs 13.9 h, and at 900 deg C 19.1 h.

> [!example] Worked Example 9. Equivalent heat treatments, equal $Dt$ (board-style)
> A carburizing cycle gives the required case in 10 h at 900 deg C. How long at 950 deg C gives the same carbon profile? Use $Q_d=148$ kJ/mol.
>
> **Basis.** The same profile requires the same $x/(2\sqrt{Dt})$, so $D_1t_1=D_2t_2$ and $t_2=t_1D_1/D_2$.
>
> $\dfrac{D_{950}}{D_{900}}=\exp\left[\dfrac{Q_d}{R}\left(\dfrac1{1173.15}-\dfrac1{1223.15}\right)\right]=\exp\left[17{,}802(3.485\times10^{-5})\right]=\exp(0.6204)=1.859$
>
> $t_2=\dfrac{10\ \text{h}}{1.859}=5.38\ \text{h}$
>
> > [!success] Answer
> > 5.4 h at 950 deg C. The 50 K increase raises $D$ by 86 %, so the time falls by 46 %. The case depth in both cases is the same, because $x\propto\sqrt{Dt}$ is unchanged.

### 9.2 Nitriding

> [!info] Nitriding
> **Nitriding** is a case-hardening process in which **nitrogen** is diffused into the surface of a finished steel part at about **500 to 550 deg C (about 930 to 1020 deg F)** in an atmosphere of **ammonia gas** (dissociating on the steel surface). The nitrogen forms very hard **nitrides** with alloying elements, particularly Al, Cr, Mo and V.
>
> - The temperature is **below the A$_1$**: the steel does not transform, so **no quench is needed**. Distortion is therefore small, and the part can be machined and heat-treated to final strength first.
> - The case is thin (about 0.1 to 0.7 mm) and very hard (about 900 to 1100 HV), and it raises fatigue (endurance) strength and wear resistance.
> - Steels developed for nitriding contain about 0.2 to 0.4 % C with 0.9 to 1.5 % Cr, aluminum and molybdenum (the **Nitralloy** grades). Tools for light cuts and high-speed steel are also nitrided.
>
> *(Faires, Materials)*

Nitrogen is an interstitial solute, so its diffusion is fast, but the low temperature and the long time (many hours, up to about 100 h for deep cases) mean the case is shallow.

### 9.3 Other diffusion treatments

![[4.2-13-case-hardening-temperatures.png|560]]
*Fig. 14. Typical temperature windows of the case-hardening treatments against the eutectoid temperature. Only carburizing is carried out wholly in the austenite range; nitriding is far below it. (Faires, Materials)*

| Treatment | What diffuses in | Medium and temperature | Key points |
|---|---|---|---|
| **Cyaniding** | C and N together | molten **cyanide** salt bath (NaCN), about 760 to 870 deg C (typically 845 deg C, 1550 deg F) | thin, hard case; quenched after; a case-hardening process for low-carbon steel |
| **Carbonitriding** | C and N together | gas atmosphere of carburizing gas and ammonia, about 700 to 900 deg C | carburizing and nitriding at the same time; lower temperature than carburizing; hardens a thin case |
| **Calorizing** | **aluminum** | diffusion of Al into steel, forming a protective alumina scale | resistance to oxidation at high temperature |
| **Chromizing**, **siliconizing** | Cr, Si | diffusion from a pack | corrosion and wear resistance |
| **Decarburization** | carbon **out** of the surface | hot rolling, forging or heat treating in an oxidizing atmosphere | **loss of carbon from the surface**; soft skin, lower fatigue strength; an undesirable diffusion |
| **Homogenizing** | solute atoms within a casting | long hold at high temperature (below the melting point) | **eliminates or reduces chemical segregation (coring) by diffusion** |
| **Stress-relief and recrystallization anneals** | vacancy and dislocation rearrangement | below A$_1$ | diffusion-controlled recovery (see [[Mechanical Properties, Dislocations and Strengthening]]) |
| Sintering | atoms across particle contacts | powder compact below the melting point | diffusion fuses the particles and removes pores |

> [!tip] Quick fact
> - **Carburizing:** carbon, low-carbon steel, 900 to 950 deg C, austenite, **quench after**. **Nitriding:** nitrogen, ammonia, 500 to 550 deg C, **no quench**, nitride-forming alloy steel. **Cyaniding:** cyanide salt bath, carbon plus nitrogen. **Carbonitriding:** gas, carbon plus nitrogen. **Calorizing:** aluminum.
> - **Case hardening** is the general name for making the outer skin of a steel part harder while the core stays soft and tough; the usual case hardness is 55 to 60 HRC (about 550 to 650 HB).
> - **Decarburization** is the opposite of carburizing: carbon is lost from the surface. **Homogenizing** removes segregation by diffusion.

> [!warning] Temperature conventions
> Reviewers quote case-hardening temperatures in degrees Fahrenheit: carburizing 1650 to 1750 deg F is 899 to 954 deg C; nitriding "900 to 1150 deg F" is 482 to 621 deg C and "500 to 550 deg C" is 932 to 1022 deg F; cyaniding at 1550 deg F is 843 deg C. The quantities agree within the range of practice; the choice that matches the unit given in the question is the one intended.

---

## 10. Self-checks

> [!question]- 1. Copper at 1000 deg C has about one vacant site in 3,700. Why can the equilibrium vacancy concentration never be reduced to zero by careful processing, and what happens to it on slow cooling?
> > [!success]- Answer
> > A vacancy costs energy but raises the entropy, so the free energy of the crystal is lowest at a non-zero concentration $N_v/N=\exp(-Q_v/kT)$ at every temperature above 0 K. On slow cooling the equilibrium value falls with temperature (about $1.4\times10^{-6}$ at 500 deg C), and the excess vacancies leave at surfaces, grain boundaries and dislocations. Quenching **retains** the high-temperature concentration, which is why quenched metals have a large excess of vacancies.

> [!question]- 2. A dislocation line has been drawn on a slip plane. A segment is found to lie parallel to the Burgers vector and another perpendicular to it. What type is each, and can the line end inside the crystal?
> > [!success]- Answer
> > The segment parallel to $\mathbf{b}$ is **screw**; the perpendicular one is **edge**; in between the line is **mixed**. A dislocation line cannot end within a perfect crystal. It closes on itself as a loop, branches into other dislocations, or ends at a free surface or a grain boundary.

> [!question]- 3. Two micrographs of one steel are taken, one at 100X and one at 200X. Each square inch of the 200X picture holds 10 grains. What is the ASTM number?
> > [!success]- Answer
> > Convert to 100X: $N_{100}=N_M(M/100)^2=10(200/100)^2=40$ grains/in$^2$. Then $n=1+\ln40/\ln2=1+5.32=6.32$. At twice the magnification, a square inch shows one quarter as much of the specimen, so the count in it is multiplied by four, not by two.

> [!question]- 4. Which of $\alpha$-iron or $\gamma$-iron has the higher solubility for carbon, and which the higher diffusion coefficient for carbon? Why do the two orders differ?
> > [!success]- Answer
> > $\gamma$-iron (FCC) dissolves far more carbon (2.14 wt% against 0.022 wt%), since its octahedral hole is larger, but $\alpha$-iron (BCC) has the larger $D$ for carbon (lower $Q_d$, 80 against 148 kJ/mol), since the BCC lattice is more open and the path between holes is easier. Solubility depends on **hole size**; diffusion rate depends on **the barrier to a jump**, and the two are not the same property.

> [!question]- 5. Why does a nitrided part need no quench, while a carburized part does?
> > [!success]- Answer
> > Nitriding is done below A$_1$ (500 to 550 deg C), so the steel never becomes austenite and hardness comes from nitrides formed during diffusion. Carburizing is done in the austenite range and adds carbon only; the hard martensitic case appears when the part is quenched.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Most items here are identification (Pattern 9); the calculations are of eight types (Patterns 1 to 8).

**Pattern 1. Vacancy concentration ($N_v=N\exp(-Q_v/kT)$)**

- **Spot it:** "equilibrium number of vacancies", a vacancy formation energy, density and atomic weight, temperature in deg C.
- **3-Minute Steps:**
  1. $T$ in kelvin.
  2. $N=N_A\rho/A$ (per cm$^3$ for $\rho$ in g/cm$^3$; times $10^6$ for m$^{-3}$).
  3. $k=8.62\times10^{-5}$ eV/K for $Q_v$ in eV; $R=8.314$ J/(mol$\cdot$K) for J/mol.
  4. $N_v=N\exp(-Q_v/kT)$.
- **Traps & conventions:** Celsius in the exponent; eV with $R$; cm$^{-3}$ against m$^{-3}$.
- **Sanity check:** near the melting point the fraction is about $10^{-4}$ to $10^{-3}$. Copper at 1000 deg C: $2.7\times10^{-4}$, $2.2\times10^{25}$ m$^{-3}$.

**Pattern 2. Weight percent against atom percent**

- **Spot it:** "convert to atom percent", atomic weights given.
- **3-Minute Steps:**
  1. Take 100 g (from wt%) or 100 atoms (from at%).
  2. Moles = mass$/A$ (or mass = atoms $\times A$).
  3. Percent of the total moles (or of the total mass).
- **Traps & conventions:** dividing by $A$ twice; a light solute has a large atom percent (0.8 wt% C is 3.6 at% C).
- **Sanity check:** the lighter element's percent rises on converting to atom percent.

**Pattern 3. Hume-Rothery and interstitial or substitutional**

- **Spot it:** "complete solubility in", radii, valences and structures given.
- **3-Minute Steps:**
  1. Size difference below 15 %.
  2. Same crystal structure as the host.
  3. Similar electronegativity; valence equal or higher.
  4. All met: complete substitutional solubility. A solute far smaller than the host (H, C, N, O) is interstitial.
- **Traps & conventions:** the rules are guides; "complete" needs all four.
- **Sanity check:** a different crystal structure fails the test whatever the size.

**Pattern 4. Burgers vector and dislocation length**

- **Spot it:** "magnitude of the Burgers vector", edge or screw, density in m$^{-2}$.
- **3-Minute Steps:**
  1. FCC $b=a/\sqrt2$; BCC $b=a\sqrt3/2$; HCP $b=a$.
  2. Edge: $\mathbf{b}\perp$ line; screw: $\mathbf{b}\parallel$ line.
  3. Length $L=\rho_dV$; line energy $\approx\tfrac12Gb^2$.
- **Traps & conventions:** $a$ is the lattice parameter, not the radius (FCC $a=2\sqrt2R$, BCC $a=4R/\sqrt3$).
- **Sanity check:** $b$ is about 0.25 nm for the common metals.

**Pattern 5. ASTM grain size**

- **Spot it:** "ASTM grain size number", grains per square inch at 100X or at another magnification, or a mean diameter.
- **3-Minute Steps:**
  1. $N_{100}=N_M(M/100)^2$.
  2. $n=1+\log_2N_{100}=1+3.322\log_{10}N_{100}$.
  3. From a diameter $d$ in mm: grains/mm$^2=1/d^2$, then $N_{100}=(\text{grains/mm}^2)(645.16)/10^4$.
- **Traps & conventions:** larger $n$ is a finer grain; the magnification factor is squared (at 50X the factor is 0.25).
- **Sanity check:** $n=5$ is 16 grains/in$^2$ at 100X, about 0.06 mm.

**Pattern 6. Steady-state diffusion (Fick's first law)**

- **Spot it:** "flux", "steady state", two face concentrations, a thickness.
- **3-Minute Steps:**
  1. $D$ given, or $D=D_0\exp(-Q_d/RT)$ with $T$ in kelvin.
  2. $J=D(C_1-C_2)/\Delta x$.
  3. $m=JAt$.
- **Traps & conventions:** thickness in metres; concentration in kg/m$^3$ (convert wt% first).
- **Sanity check:** halving the thickness doubles the flux.

**Pattern 7. Carburizing, the error function (Fick's second law)**

- **Spot it:** "carburized", "surface carbon held at", time or depth to reach a carbon level, $D_0$ and $Q_d$ given.
- **3-Minute Steps:**
  1. $D=D_0\exp(-Q_d/RT)$ at the furnace temperature.
  2. $(C_s-C_x)/(C_s-C_0)=\operatorname{erf}(z)$, then interpolate $z$ (erf $z=0.4211$ gives $z=0.392$).
  3. $t=x^2/(4Dz^2)$ or $x=2z\sqrt{Dt}$.
- **Traps & conventions:** $x$ in metres; $C_s-C_x$ goes with erf, $C_x-C_0$ with $1-$erf; time in seconds, then hours.
- **Sanity check:** $D$ for carbon in austenite at 900 to 950 deg C is about $6\times10^{-12}$ to $1\times10^{-11}$ m$^2$/s; four times the time gives twice the depth.

**Pattern 8. Arrhenius pairs and equal $Dt$**

- **Spot it:** "$D$ at two temperatures, find $Q_d$", "how long at the higher temperature", "same case depth".
- **3-Minute Steps:**
  1. $Q_d=R\ln(D_2/D_1)/(1/T_1-1/T_2)$.
  2. $D_0=D_1/\exp(-Q_d/RT_1)$.
  3. New temperature: $D_2=D_1\exp[(Q_d/R)(1/T_1-1/T_2)]$.
  4. Same profile: $t_2=t_1D_1/D_2$.
- **Traps & conventions:** kelvin throughout; $\ln$ against $\log_{10}$ (slope $-Q_d/2.303R$); kJ/mol to J/mol.
- **Sanity check:** the higher temperature gives the larger $D$ and the shorter time (50 K near 900 deg C: about 1.9 times for $Q_d=148$ kJ/mol).

**Pattern 9. Recognition of terms (the bulk of the board items)**

| The question describes | The answer is |
|---|---|
| A crystal imperfection of severe atomic misfit along a line | **dislocation** (line defect) |
| A missing atom on a lattice site | **vacancy** |
| Missing cation-anion pair in an ionic crystal | **Schottky defect** |
| Cation leaves site for an interstitial position, ion count unchanged | **Frenkel defect** |
| A small atom (C, N, H, O) in the holes of the host lattice | **interstitial** solid solution |
| Solute replaces host atoms on lattice sites, similar size | **substitutional** solid solution |
| Rules: size within 15 %, same structure, similar electronegativity, valence | **Hume-Rothery rules** |
| An individual crystal in a metal | **grain**; the interface between grains is a **grain boundary** |
| Mirror-image atom arrangement across a plane | **twin boundary** |
| Extra half-plane of atoms; $\mathbf{b}\perp$ line | **edge dislocation** |
| Planes spiral about the line; $\mathbf{b}\parallel$ line | **screw dislocation** |
| Increasing the carbon content of the surface of low-carbon steel, 900 to 950 deg C | **carburizing** (also called cementation, pack or gas) |
| Steel heated in ammonia at 500 to 550 deg C, no quench, very hard thin case | **nitriding** (Nitralloy steels) |
| Carbon and nitrogen absorbed from a molten cyanide bath | **cyaniding** |
| Carbon and nitrogen absorbed from a gas atmosphere | **carbonitriding** |
| Diffusing aluminum into steel for high-temperature oxidation resistance | **calorizing** |
| Loss of carbon from the surface during hot working or heat treatment | **decarburization** |
| High-temperature treatment to remove segregation by diffusion | **homogenizing** |
| Making the outer part of a steel harder, core tough | **case hardening** (case 55 to 60 HRC) |
| Introducing elements into the surface by high-temperature diffusion | **cementation** |
| Microscope: etched metal surface, grains and phases | **optical (light) microscope**; thin foil, dislocations: **TEM**; fracture surface: **SEM** |
| Etchant for steel: 2 % nitric acid in alcohol | **nital** (5 % picric acid in alcohol: **picral**) |
| Property harmed by grain refinement | **creep resistance** |

---

## Appendix A. Formula sheet

**Point defects and composition**

| Quantity | Relation | Symbols and units |
|---|---|---|
| Atom sites per volume | $N=N_A\rho/A$ | $N_A=6.022\times10^{23}$ mol$^{-1}$; $\rho$ g/cm$^3$; $A$ g/mol; $N$ in cm$^{-3}$ |
| Equilibrium vacancies | $N_v=N\exp(-Q_v/kT)$ | $Q_v$ eV/atom with $k=8.62\times10^{-5}$ eV/K; or J/mol with $R=8.314$; $T$ in K |
| wt% to at% | $C_1'=\dfrac{C_1A_2}{C_1A_2+C_2A_1}\times100$ | $C$ wt%, $C'$ at%, $A$ atomic weights |
| at% to wt% | $C_1=\dfrac{C_1'A_1}{C_1'A_1+C_2'A_2}\times100$ | |
| Hume-Rothery size factor | $\dfrac{\lvert r_{\text{solute}}-r_{\text{host}}\rvert}{r_{\text{host}}}<0.15$ | $r$ in nm |
| Largest interstitial sphere | FCC oct $0.414R$, FCC tet $0.225R$, BCC oct $0.155R$, BCC tet $0.291R$ | $R$ host atom radius |

**Dislocations and boundaries**

| Quantity | Relation | Symbols and units |
|---|---|---|
| Burgers vector magnitude | FCC $a/\sqrt2$; BCC $a\sqrt3/2$; HCP $a$ | $a$ lattice parameter, nm |
| Dislocation density | $\rho_d=L/V$ | m$^{-2}$ |
| Line energy | $E_\ell\approx\tfrac12Gb^2$ | $G$ shear modulus, Pa; $b$ m; $E_\ell$ J/m |
| Low-angle boundary spacing | $D\approx b/\theta$ | $\theta$ radians |

**Grain size**

| Quantity | Relation | Symbols and units |
|---|---|---|
| ASTM number | $N=2^{n-1}$ at 100X, per in$^2$ | $n$ grain size number |
| Other magnification | $N_{100}=N_M(M/100)^2$ | $M$ magnification used |
| From mean diameter | grains/mm$^2=1/d^2$; $N_{100}=(\text{grains/mm}^2)\,645.16/10^4$ | $d$ mm |

**Diffusion**

| Quantity | Relation | Symbols and units |
|---|---|---|
| Fick's first law | $J=-D\,dC/dx$; linear: $J=D(C_1-C_2)/\Delta x$ | $J$ kg/(m$^2$s); $D$ m$^2$/s |
| Mass transferred | $m=JAt$ | |
| Fick's second law | $\partial C/\partial t=D\,\partial^2C/\partial x^2$ | |
| Semi-infinite, constant $C_s$ | $\dfrac{C_s-C_x}{C_s-C_0}=\operatorname{erf}\dfrac{x}{2\sqrt{Dt}}$ | $x$ m, $t$ s |
| Case depth, time | $x=2z\sqrt{Dt}$; $t=x^2/(4Dz^2)$; $x\propto\sqrt{Dt}$ | $z$ from erf table |
| Arrhenius | $D=D_0\exp(-Q_d/RT)$; $\ln D=\ln D_0-(Q_d/R)(1/T)$ | $Q_d$ J/mol; $R=8.314$ J/(mol$\cdot$K) |
| Two-point $Q_d$ | $Q_d=R\ln(D_2/D_1)/(1/T_1-1/T_2)$ | |
| Equal treatment | $D_1t_1=D_2t_2$ | |

**Error-function table:** see Section 7.2.

**Constants.** $k=1.38\times10^{-23}$ J/K $=8.62\times10^{-5}$ eV/K; $R=8.314$ J/(mol$\cdot$K); 1 eV $=1.602\times10^{-19}$ J $=96.5$ kJ/mol; 1 in$^2$ $=645.16$ mm$^2$.

---

## Appendix B. Board traps

1. **Celsius in the exponent.** $T$ in every Arrhenius expression is absolute. 1000 deg C is 1273 K, not 1000.
2. **Units of $k$ and $R$.** $Q$ in eV pairs with $k=8.62\times10^{-5}$ eV/K, $Q$ in J/mol with $R=8.314$. A $Q_d$ given in kJ/mol must be multiplied by 1000 before using $R$.
3. **Vacancy count per cm$^3$ against m$^3$.** $N$ from density in g/cm$^3$ is per cm$^3$.
4. **Interstitial against substitutional.** Interstitial solutes are small (H, C, N, O); the board's standard case is carbon in iron. Carbon dissolves far more in FCC iron (2.14 wt%) than in BCC iron (0.022 wt%).
5. **Hume-Rothery is a rule of thumb.** Meeting all four rules gives complete solubility; failing one gives limited solubility. Cu-Ni is complete; Cu-Zn is extensive but limited.
6. **Schottky against Frenkel.** A Schottky defect is a missing ion **pair**; a Frenkel defect is a **vacancy-interstitial** pair of the same ion. The two are not interchangeable.
7. **Grain size number.** Larger $n$ is finer grain; the count is at 100X per square inch; the magnification correction is squared.
8. **Error-function form.** $C_s-C_x$ goes with $\operatorname{erf}$; $C_x-C_0$ goes with $1-\operatorname{erf}$. Take $x$ in metres.
9. **Case hardening names.** Carburizing and nitriding are not alternatives in temperature: carburizing is in the austenite range (900 to 950 deg C, quench needed), nitriding below A$_1$ (500 to 550 deg C, no quench). Cyaniding uses a cyanide salt bath; carbonitriding a gas.[^temps]
10. **Microscope appearance.** Ferrite is light; the fine cementite plates of pearlite look dark, and massive cementite in white iron looks white; the answer depends on which picture the question has in mind.

---

## Appendix C. Source index

The pack was written from standard materials-science textbooks, cited by chapter title. Page numbers were not checked in the cloud and none is given.

| Source | Part used | Section |
|---|---|---|
| Callister and Rethwisch, Imperfections in Solids | point defects, solid solutions, dislocations, interfacial defects, microscopy, ASTM grain size | 1 to 5 |
| Callister and Rethwisch, Diffusion | mechanisms, Fick's laws, Arrhenius dependence, data table | 6 to 9 |
| Askeland, Imperfections; Atom Movements | defect classes, Hume-Rothery rules, Burgers vector, diffusion | 1 to 8 |
| Smith and Hashemi | twins, stacking faults, diffusion | 4, 6 |
| Faires, materials chapter | case-hardening definitions and temperatures | 9 |
| ASTM E112 | grain size number | 5 |

Data (atomic radii, electronegativities, $D_0$, $Q_d$, shear modulus) are the commonly printed textbook values, rounded; the books differ in the third digit.

[^hr-limits]: The "limited" verdicts in the table are the outcome of the rules as listed; they are not exact. Aluminium dissolves up to about 9 wt% in copper (at 565 deg C) and silver in copper is limited to a few weight percent even at the eutectic temperature, so "limited" means short of complete solubility, not "no solubility". Only the pairs that meet all four rules (Cu with Ni, Pd and Pt) form solutions at every composition in the solid state. *(Callister, Imperfections)*

[^appearance]: The photographic appearance of a phase depends on etchant, illumination and magnification. A standard textbook micrograph of pearlite labels ferrite as the light phase and the thin cementite layers as mostly dark; at high magnification the cementite plates themselves can appear light against a darker ferrite. A question that asks for "the appearance of cementite" is answered from the source the question follows: dark for the lamellae of pearlite, white for the massive cementite of white cast iron. *(Callister, microstructure of iron-carbon alloys; reviewer convention)*

[^temps]: Case-hardening temperatures are quoted by Philippine reviewers in deg F: carburizing 1650 to 1750 deg F (899 to 954 deg C), nitriding about 900 to 1150 deg F (482 to 621 deg C) or 500 to 550 deg C, cyaniding about 1550 deg F (843 deg C). The ranges overlap with the textbook values in deg C. *(Faires, Materials)*
