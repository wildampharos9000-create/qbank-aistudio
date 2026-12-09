---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Materials Science and Engineering
topic: "Material properties & testing"
subtopic:
  - Mechanical properties
concepts:
  - Atomic number, atomic mass, mole, Avogadro's number
  - Electron configuration, valence electrons, electronegativity
  - Ionic, covalent, metallic, van der Waals and hydrogen bonds
  - Bond energy curve, equilibrium spacing, bond stiffness
  - Bond energy versus melting point, elastic modulus and thermal expansion
  - Crystalline and amorphous solids, space lattice, unit cell, seven crystal systems
  - SC, BCC, FCC and HCP, coordination number, atomic packing factor
  - Theoretical density of metals and ionic ceramics
  - Radius ratio rules, NaCl, CsCl and zinc blende structures
  - Interstitial sites, polymorphism and allotropy of iron
  - Point coordinates, directions [uvw], planes (hkl), families
  - Miller-Bravais indices for hexagonal crystals
  - Linear and planar density, close-packed directions and planes, slip systems
  - X-ray diffraction, Bragg's law, reflection rules, structure identification
sources:
  - "Callister and Rethwisch, Materials Science and Engineering: An Introduction, chapters 2 and 3 (cited by chapter only)"
  - "Askeland, The Science and Engineering of Materials, chapters 2 and 3 (cited by chapter only)"
  - "Smith and Hashemi, Foundations of Materials Science and Engineering, chapters 2 and 3 (cited by chapter only)"
  - "Faires, Design of Machine Elements, materials chapter (cited by chapter only)"
status: unread
board-subject: MD
tags:
  - materials-science
  - atomic-bonding
  - crystal-structures
  - miller-indices
  - x-ray-diffraction
semester: 3rd Year - 2nd Semester
needs:
  - "[[Matter, Atomic Structure, Periodicity, and Chemical Bonding]]"
  - "[[Plane and Solid Geometry (Mensuration)]]"
---

# Atomic Structure, Bonding and Crystallography

> [!abstract] Overview
> - **Sections 1 and 2:** the atom as the board needs it (atomic number, atomic mass, the mole, electron shells and valence electrons) and the primary bonds (ionic, covalent, metallic), with the percent ionic character of a bond computed from electronegativity.
> - **Sections 3 and 4:** the bond energy curve, which explains melting point, stiffness and thermal expansion from one picture, and the secondary bonds (van der Waals, hydrogen) that hold polymer chains and molecular solids together.
> - **Sections 5 and 6:** crystalline versus amorphous solids, the space lattice, the seven crystal systems, and the three cubic metal structures (SC, BCC, FCC) and HCP with coordination number, atomic packing factor and theoretical density.
> - **Sections 7 and 8:** ionic ceramic structures (radius ratio rule, NaCl, CsCl, zinc blende), interstitial holes, and polymorphism, with the allotropes of iron.
> - **Section 9:** point coordinates, directions, planes and Miller indices (including the four-index hexagonal form), linear and planar density, slip systems.
> - **Section 10:** X-ray diffraction, Bragg's law and the identification of BCC and FCC from peak positions.
> - **Section 11:** self-checks, followed by the Board-Exam Solving Guide.
> - **Worked examples:** fourteen calculations built on the textbook relations, every number recomputed in Python. Later packs reuse the results: [[Imperfections and Diffusion in Solids]] (vacancies, solid solutions, diffusion), [[Mechanical Properties, Dislocations and Strengthening]] (slip), [[Phase Diagrams, Phase Transformations and Heat Treatment]] (Fe-C system) and [[Engineering Materials and Corrosion]].

**Sources.** Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, chapters 2 (atomic structure and bonding) and 3 (crystal structures), cited *(Callister ch. 2)* and *(Callister ch. 3)*; Askeland, *The Science and Engineering of Materials*, chapters 2 and 3, cited *(Askeland ch. 2)*; Smith and Hashemi, *Foundations of Materials Science and Engineering*, chapters 2 and 3, cited *(Smith ch. 3)*; Faires, *Design of Machine Elements*, materials chapter. These are the standard texts the Philippine board questions are drawn from. The pack is built from those chapters by topic, not from a single lecture deck. Worked examples are built on the relations of the section that holds them and say so in the header.

**How to read this pack.** Sections 1 to 4 are description with two short calculations. Sections 5 to 8 are the crystal geometry the board turns into numbers (**APF, density, coordination number**) and into identification items (**BCC alpha iron, FCC gamma iron, allotropy**). Sections 9 and 10 are index and diffraction arithmetic. Each quantitative section ends in a worked example; the Board-Exam Solving Guide near the end reduces them to a three-minute routine.

**Assumed background.** Atomic structure and the periodic table from [[Chemistry for Engineers Overview|Chemistry for Engineers]], and stress, strain and the modulus of elasticity from [[Stress, Strain and Mechanical Properties]].

**Constants used throughout.** Avogadro's number $N_A = 6.022\times10^{23}\ \text{atoms/mol}$; $1\ \text{nm}=10^{-7}\ \text{cm}$, so $1\ \text{nm}^3=10^{-21}\ \text{cm}^3$; $1\ \text{eV}=1.602\times10^{-19}\ \text{J}$; $1\ \text{\AA}=0.1\ \text{nm}$.

---

## 1. Atoms and electrons

### 1.1 Atomic number, atomic mass and the mole

An atom is a nucleus of protons and neutrons surrounded by electrons. The **atomic number** $Z$ is the number of protons, which equals the number of electrons in the neutral atom and fixes the element. The **mass number** is protons plus neutrons. Atoms of one element with different neutron counts are **isotopes**.

> [!info] Atomic mass and the mole
> The **atomic mass unit** (amu) is one twelfth of the mass of a carbon-12 atom. The **atomic weight** $A$ of an element is the abundance-weighted average of its isotope masses, in amu per atom or equivalently **grams per mole**. One **mole** is $N_A=6.022\times10^{23}$ atoms, so
>
> $$A=\sum f_i A_i \qquad N=\frac{m\,N_A}{A}$$
>
> where $f_i$ is the fractional abundance of isotope $i$, $m$ is the sample mass in g and $N$ the number of atoms.
>
> *(Callister ch. 2)*

> [!tip] Quick fact
> **1 amu per atom = 1 g/mol.** The unit trap in crystal density problems is the volume: lattice parameters come in nm or Angstrom, density in g/cm$^3$. Convert once: $1\ \text{nm}^3=10^{-21}\ \text{cm}^3$.

> [!example] Worked Example 1. Atomic weight from isotopes (built on Callister ch. 2)
> Natural copper is 69.15 % Cu-63 (62.9296 amu) and 30.85 % Cu-65 (64.9278 amu). Find the atomic weight and the number of atoms in 10 g.
>
> **Basis.** Abundances as number fractions.
>
> **Step 1. Atomic weight.**
>
> $A = 0.6915(62.9296) + 0.3085(64.9278)$
>
> $A = 43.5164 + 20.0300 = 63.546\ \text{g/mol}$
>
> **Step 2. Atoms in 10 g.**
>
> $N = \dfrac{(10\ \text{g})(6.022\times10^{23})}{63.546\ \text{g/mol}} = 9.48\times10^{22}\ \text{atoms}$
>
> > [!success] Answer
> > $A = 63.55\ \text{g/mol}$; 10 g of Cu contains $9.48\times10^{22}$ atoms.

### 1.2 Electron shells and the periodic table

Electrons occupy discrete energy levels. The Bohr model of hydrogen gives the energy of level $n$ as

$$E_n=-\frac{13.6}{n^2}\ \text{eV}$$

and the photon emitted in a jump from level $n_i$ to $n_f$ carries $\Delta E=13.6\left(\dfrac{1}{n_f^2}-\dfrac{1}{n_i^2}\right)$ eV, with wavelength $\lambda\,(\text{nm})=1239.84/\Delta E\,(\text{eV})$. The Bohr model fails for atoms with more than one electron; wave mechanics replaces fixed orbits by **quantum numbers** that describe where an electron is likely to be found *(Callister ch. 2)*.

![[4.1-14-hydrogen-energy-levels.png|420]]
*Fig. 1. Energy levels of hydrogen from $E_n=-13.6/n^2$. The n = 3 to 2 jump gives the red Balmer line at 656 nm; n = 2 to 1 lies in the ultraviolet. Computed in Python.*

> [!info] Quantum numbers
> | Symbol | Name | Values | Fixes |
> |---|---|---|---|
> | $n$ | principal | 1, 2, 3, ... (K, L, M shells) | shell size and energy |
> | $l$ | azimuthal | 0 to $n-1$ (s, p, d, f) | subshell shape |
> | $m_l$ | magnetic | $-l$ to $+l$ | orbital orientation |
> | $m_s$ | spin | $\pm\tfrac12$ | electron spin |
>
> The **Pauli exclusion principle** allows at most two electrons, of opposite spin, in each orbital. A shell of principal number $n$ holds $2n^2$ electrons. *(Callister ch. 2)*

Filling order follows 1s, 2s, 2p, 3s, 3p, 4s, 3d, 4p, 5s, 4d, ... . The **valence electrons** are those in the outermost shell; they take part in bonding. Iron is $[\text{Ar}]3d^64s^2$, copper is $[\text{Ar}]3d^{10}4s^1$ and chromium $[\text{Ar}]3d^54s^1$; the last two break the simple filling order because a half-filled or filled d subshell is lower in energy.

> [!tip] Quick fact
> The **outermost (valence) electrons** control most electrical, thermal, chemical and bonding behavior of a material. The inert gases (full outer shell, 8 electrons except He) form no bonds, and elements in the same periodic-table group have the same valence and similar chemistry. *(Callister ch. 2)*

### 1.3 Electronegativity

> [!info] Electronegativity
> **Electronegativity** is the tendency of an atom to attract electrons to itself in a bond. On the Pauling scale it runs from about 0.7 (Cs) to 4.0 (F). It **rises from left to right across a period and falls down a group**: metals at the left and bottom are **electropositive** (they give up electrons), nonmetals at the upper right are **electronegative** (they accept them).
>
> | Element | Cs | K | Na | Ca | Mg | Al | Zn | Fe | Cu | Si | C | S | H | Cl | N | O | F |
> |---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
> | $X$ (Pauling, rounded) | 0.7 | 0.8 | 0.9 | 1.0 | 1.2 | 1.5 | 1.6 | 1.8 | 1.9 | 1.8 | 2.5 | 2.5 | 2.1 | 3.0 | 3.0 | 3.5 | 4.0 |
>
> *(Callister ch. 2; the rounded values used by that text)*

---

## 2. Primary bonds

Three types of primary (strong) interatomic bond exist. Each is a different way of arranging the valence electrons so that the bonded atoms reach a lower energy than the free atoms.

![[4.1-02-primary-bond-types.png|560]]
*Fig. 2. The three primary bonds: electron transfer (ionic), electron sharing (covalent) and a delocalized electron sea (metallic). Schematic.*

### 2.1 Ionic bond

> [!info] Ionic bond
> An **ionic bond** forms between a strongly electropositive and a strongly electronegative element (Group I or II with Group VI or VII). The metal atom **transfers** its valence electrons to the nonmetal; the resulting positive and negative ions attract by Coulomb force. The bond is **nondirectional**: each ion is surrounded by as many opposite ions as geometry allows.
>
> Bond energy is large, 600 to 1500 kJ/mol typically, so ionic solids have **high melting points, are hard and brittle, and are electrical insulators** because the electrons are held on ions. *(Callister ch. 2)*

Typical: NaCl, MgO, CaF$_2$, Al$_2$O$_3$. Brittleness comes from the geometry: a slip of one plane by half a repeat brings like ions face to face, and the crystal cleaves.

### 2.2 Covalent bond

> [!info] Covalent bond
> A **covalent bond** shares valence electrons between atoms of similar electronegativity so that each reaches a stable outer shell. For elements in Groups IVA to VIIA the **8 minus N rule** gives the number of covalent bonds an atom can form, where $N$ is the group number: C and Si (N = 4) form 4, N and P form 3, O and S form 2, and the halogens form 1.
>
> The bond is **directional**, which fixes bond angles (109.5 degrees in diamond). Energy ranges from about 150 kJ/mol to over 700 kJ/mol; diamond has 713 kJ/mol. *(Callister ch. 2)*

Covalent solids range from very hard (diamond) to brittle and moderate (silicon), and are poor conductors. Polymers have covalent bonds along the chain and weak secondary bonds between chains (section 4).

### 2.3 Metallic bond

> [!info] Metallic bond
> In a **metallic bond** the valence electrons are not bound to any one atom but form a "sea" of free electrons shared by the lattice of positive ion cores. The bond is **nondirectional**. It explains the high electrical and thermal conductivity of metals, their opacity and luster, and their **ductility**: planes of ions can glide past one another while the electron sea keeps them bonded. *(Callister ch. 2)*

Bond energies run from 68 kJ/mol (mercury) to 850 kJ/mol (tungsten), so melting points of metals vary widely. Transition metals with partly filled d subshells (Fe, W, Mo) have the strongest metallic bonds.

### 2.4 Mixed character and percent ionic character

Most real bonds are partly ionic and partly covalent. The larger the electronegativity difference, the more ionic the bond.

> [!info] Percent ionic character
> $$\%\,\text{IC}=\left\{1-\exp\left[-0.25\,(X_A-X_B)^2\right]\right\}\times100$$
>
> where $X_A$ and $X_B$ are the electronegativities of the two elements. *(Callister ch. 2)*

> [!example] Worked Example 2. Percent ionic character (built on Callister ch. 2)
> Compare NaCl, MgO, CaF$_2$ and SiC using the rounded electronegativities of section 1.3.
>
> **Basis.** Na 0.9, Cl 3.0, Mg 1.2, O 3.5, Ca 1.0, F 4.0, Si 1.8, C 2.5.
>
> **NaCl.** $\Delta X = 3.0-0.9 = 2.1$
>
> $\%\text{IC}=[1-\exp(-0.25\times2.1^2)]\times100=[1-\exp(-1.1025)]\times100 = 66.8\ \%$
>
> **MgO.** $\Delta X = 2.3$: $[1-\exp(-1.3225)]\times100 = 73.4\ \%$
>
> **CaF$_2$.** $\Delta X = 3.0$: $[1-\exp(-2.25)]\times100 = 89.5\ \%$
>
> **SiC.** $\Delta X = 0.7$: $[1-\exp(-0.1225)]\times100 = 11.5\ \%$
>
> > [!success] Answer
> > NaCl 66.8 %, MgO 73.4 %, CaF$_2$ 89.5 %, SiC 11.5 %. SiC is predominantly **covalent** (about 89 % covalent), while the oxide and halides are ionic-dominated, though none of them is 100 % ionic.

> [!note] What the board tests
> Identification, not arithmetic. **Ionic** = transfer, nondirectional, brittle, insulator. **Covalent** = sharing, directional, diamond. **Metallic** = electron sea, conductive, ductile. A **diamond** is a covalent crystal of pure carbon; the bank also asks "single crystal grown by vapor deposition" (a **whisker**) and "what do the outermost electrons determine" (electrical and thermal properties).

---

## 3. Bond energy and the properties it controls

### 3.1 Force and energy curves

Two atoms at large separation do not interact. As they approach, an attractive force draws them together; when their electron clouds begin to overlap, a repulsive force rises steeply. The **net force** is the sum, and the **net potential energy** is the sum of an attractive and a repulsive term:

$$E(r)=-\frac{A}{r^{m}}+\frac{B}{r^{n}}\qquad F(r)=\frac{dE}{dr}$$

with $n>m$ so that repulsion wins at short range. For an ion pair $m=1$ (Coulomb attraction) and $n$ is about 8 to 12. The **equilibrium spacing** $r_0$ is where $F=0$ and $E$ is a minimum; the **bond energy** $E_0$ is the depth of that minimum, the work needed to separate the atoms to infinity *(Callister ch. 2)*.

![[4.1-01-bond-energy-force-curves.png|460]]
*Fig. 3. Net energy $E(r)$ (top) and net force $F=dE/dr$ (bottom) for an Na-Cl ion pair with $A=1.436$ eV nm, $B=7.32\times10^{-6}$ eV nm$^8$, $n=8$. The energy minimum and the zero of force coincide at $r_0$. Computed in Python.*

> [!example] Worked Example 3. Equilibrium spacing and bond energy of an ion pair (built on the ion-pair relation of Callister ch. 2)
> An Na$^+$-Cl$^-$ pair has $E(r)=-\dfrac{1.436}{r}+\dfrac{7.32\times10^{-6}}{r^{8}}$ with $E$ in eV and $r$ in nm. Find $r_0$, $E_0$ and the bond stiffness.
>
> **Basis.** The constants are the ion-pair values quoted in the textbook; $r_0$ and $E_0$ follow by calculus.
>
> **Step 1. Equilibrium spacing** ($dE/dr=0$).
>
> $\dfrac{dE}{dr}=\dfrac{A}{r^2}-\dfrac{nB}{r^{n+1}}=0 \;\Rightarrow\; r_0=\left(\dfrac{nB}{A}\right)^{1/(n-1)}$
>
> $r_0=\left(\dfrac{8\times7.32\times10^{-6}}{1.436}\right)^{1/7}=(4.078\times10^{-5})^{1/7}=0.2360\ \text{nm}$
>
> **Step 2. Bond energy.**
>
> $E_0=-\dfrac{1.436}{0.2360}+\dfrac{7.32\times10^{-6}}{0.2360^{8}}=-6.085+0.761=-5.32\ \text{eV}$
>
> **Step 3. Stiffness** (curvature of $E$ at $r_0$).
>
> $k=\dfrac{d^2E}{dr^2}=-\dfrac{2A}{r_0^3}+\dfrac{n(n+1)B}{r_0^{n+2}}=765\ \text{eV/nm}^2$
>
> $k=765\times\dfrac{1.602\times10^{-19}\ \text{J}}{10^{-18}\ \text{m}^2}=122.5\ \text{N/m}$
>
> > [!success] Answer
> > $r_0 = 0.236\ \text{nm}$, $E_0 = -5.32\ \text{eV}$ (about 514 kJ/mol), $k \approx 123\ \text{N/m}$.

(Conversion: $5.32\ \text{eV}\times96.485\ \text{kJ/mol per eV}\approx514\ \text{kJ/mol}$ for an isolated ion pair. The tabulated crystal values in section 3.2 are per mole of solid and are a different quantity.)

### 3.2 Bond energy against melting point, stiffness and expansion

The shape of the curve explains three measured properties.

- **Melting point.** A deep, narrow well holds atoms together at high thermal energy, so $T_m$ rises with $E_0$.
- **Elastic modulus.** The slope of the force curve at $r_0$, the stiffness $k=d^2E/dr^2$, is the force needed per unit stretch. The macroscopic modulus $E$ is proportional to it ([[Stress, Strain and Mechanical Properties]] introduced $E$ as the slope of the elastic line). Steep, narrow wells give a high modulus.
- **Thermal expansion.** The well is **asymmetric**: it rises steeply on the compression side and gently on the extension side. As temperature rises the atom vibrates over wider amplitude, and its mean position moves to larger $r$. A deep, narrow, nearly symmetric well therefore gives a **small** coefficient of expansion.

![[4.1-03-bond-energy-vs-melting-point.png|480]]
*Fig. 4. Melting point against bond energy for the bond types, using the bond energies and melting points tabulated in Callister ch. 2 (values as recalled for this pack; not checked against the book in the cloud).*

| Bond | Substance | Bond energy (kJ/mol) | Melting point (deg C) | Character |
|---|---|---|---|---|
| Ionic | NaCl | 640 | 801 | hard, brittle |
| Ionic | MgO | 1000 | 2800 | refractory |
| Covalent | Diamond | 713 | above 3550 | hardest |
| Covalent | Si | 450 | 1410 | semiconductor |
| Metallic | Hg | 68 | -39 | liquid metal |
| Metallic | Al | 324 | 660 | ductile |
| Metallic | Fe | 406 | 1538 | strong, ductile |
| Metallic | W | 849 | 3410 | highest $T_m$ of metals |
| van der Waals | Ar | 7.7 | -189 | |
| van der Waals | Cl$_2$ | 31 | -101 | |
| Hydrogen | NH$_3$ | 35 | -78 | |
| Hydrogen | H$_2$O | 51 | 0 | |

*(Callister ch. 2, Table 2.3 values; see Fig. 4 note)*

Typical handbook values show the same trend in the metals the board uses:

| Metal | $E$ (GPa) | $T_m$ (deg C) | $\alpha$ ($10^{-6}$/deg C) |
|---|---|---|---|
| Pb | 14 | 327 | 29 |
| Mg | 45 | 650 | 25 |
| Al | 69 | 660 | 23.6 |
| Cu | 110 | 1085 | 17 |
| Ti | 107 | 1668 | 8.6 |
| Ni | 207 | 1455 | 13 |
| Fe (steel) | 207 | 1538 | 11.8 |
| W | 407 | 3410 | 4.5 |

*(Callister property tables, mechanical and thermal chapters; rounded handbook values)*

> [!tip] Quick fact
> **High bond energy goes with high melting point, high modulus and low thermal expansion**, all three together. Tungsten (849 kJ/mol) has the highest melting point of the metals, a modulus of about 407 GPa and an expansion coefficient near $4.5\times10^{-6}$/deg C; lead is the opposite on all three counts.

> [!note] What the board tests
> The classic recognition item: "A material with a high melting point also has" (a high modulus and a low expansion coefficient). A material that is **ductile** but strong at high temperature is a metal; **ceramics** (ionic and covalent) have high $T_m$, high stiffness and low ductility.

---

## 4. Secondary bonds and the classes of materials

### 4.1 van der Waals and hydrogen bonds

**Secondary bonds** are weak (below about 40 kJ/mol) and arise from **dipoles**, separations of positive and negative charge in an atom or molecule. They exist between all atoms and molecules but are hidden when primary bonds are present.

> [!info] van der Waals bond
> A **fluctuating dipole** (dispersion) bond arises because the electron cloud of an atom is instantaneously off-center and induces a dipole in a neighbor. A **permanent dipole** bond acts between polar molecules such as HCl. Both are **van der Waals** bonds. They bind the inert gases in the liquid and solid state, and the long molecules of a polymer to each other. *(Callister ch. 2)*

> [!info] Hydrogen bond
> A **hydrogen bond** is the strongest secondary bond, a special permanent-dipole bond in which a hydrogen atom, covalently bonded to a very electronegative atom (F, O, N), is attracted to the same type of atom of a neighboring molecule. It is why water (51 kJ/mol), HF and NH$_3$ melt and boil at much higher temperatures than their size predicts and why ice floats. *(Callister ch. 2)*

![[4.1-15-secondary-bonds.png|560]]
*Fig. 5. A hydrogen bond between two water molecules (dashed) and van der Waals bonds between polymer chains. Schematic.*

### 4.2 Bonding and the three classes of materials

| Class | Dominant bonding | Typical properties |
|---|---|---|
| Metals | metallic | strong, ductile, conductors, opaque |
| Ceramics | ionic and covalent | hard, brittle, insulators, high $T_m$ |
| Polymers | covalent chains, van der Waals (and H-bond) between chains | light, low $T_m$, flexible, insulators |
| Semiconductors | covalent | conductivity controlled by dopants |

Cross-linking, the strong primary bonds that tie chains of epoxies and vulcanized rubber together, is the one case where polymer chains are joined by covalent bonds. A **composite** combines two or more of the classes. These materials are treated in [[Engineering Materials and Corrosion]].

> [!tip] Quick fact
> **Weak secondary bonds between chains** explain why thermoplastics soften on heating; **covalent cross-links** explain why thermosets and rubber do not melt.


---

## 5. The crystalline state

### 5.1 Crystalline and amorphous solids

> [!info] Crystalline and amorphous
> A **crystalline** solid has its atoms arranged in a pattern that repeats over long distances (long-range order). An **amorphous** (noncrystalline) solid, such as glass or most polymers in the molten state, has order over only a few atomic distances. All metals are crystalline under normal conditions; cooling a metal fast enough (about $10^{6}$ deg C/s or more) can freeze it as a metallic glass. A **single crystal** is a piece in which the pattern is unbroken; a **polycrystalline** material is an aggregate of many small **grains**, each a single crystal with its own orientation, separated by **grain boundaries**. *(Callister ch. 3)*

> [!tip] Quick fact
> **Single crystal**: one continuous lattice (silicon wafers, turbine blades, whiskers). **Whisker**: a tiny, nearly perfect single crystal grown from vapor, so strong that it is used to reinforce composites. **Grain**: an individual crystal in a metal. **Anisotropy**: properties that differ with crystal direction; a polycrystal with randomly oriented grains is nearly **isotropic** overall.

![[4.1-16-crystal-amorphous-polycrystal.png|560]]
*Fig. 6. A single crystal, an amorphous solid and a polycrystal of three grains, in two dimensions. Schematic.*

### 5.2 Space lattice, unit cell and crystal systems

A **space lattice** is an infinite array of points in which every point has identical surroundings. Placing one atom, or a group of atoms (the **basis**), on every lattice point gives the crystal. The **unit cell** is the smallest block that, repeated by translation in three directions, fills the crystal. Its shape is fixed by six **lattice parameters**: the edge lengths $a,b,c$ and the interaxial angles $\alpha,\beta,\gamma$.

> [!info] The seven crystal systems and 14 Bravais lattices
> | System | Edges | Angles | Bravais lattices | Example |
> |---|---|---|---|---|
> | Cubic | $a=b=c$ | $\alpha=\beta=\gamma=90^\circ$ | P, I, F (3) | Fe, Cu, Al |
> | Tetragonal | $a=b\neq c$ | all $90^\circ$ | P, I (2) | white tin, martensite |
> | Orthorhombic | $a\neq b\neq c$ | all $90^\circ$ | P, C, I, F (4) | cementite Fe$_3$C |
> | Hexagonal | $a=b\neq c$ | $\alpha=\beta=90^\circ,\ \gamma=120^\circ$ | P (1) | Mg, Zn, Ti ($\alpha$) |
> | Rhombohedral | $a=b=c$ | $\alpha=\beta=\gamma\neq90^\circ$ | P (1) | Bi, Sb |
> | Monoclinic | $a\neq b\neq c$ | $\alpha=\gamma=90^\circ\neq\beta$ | P, C (2) | sulfur ($\beta$) |
> | Triclinic | $a\neq b\neq c$ | all different, none $90^\circ$ | P (1) | K$_2$Cr$_2$O$_7$ |
>
> P = primitive (corner points only), I = body-centered, F = face-centered, C = base-centered. *(Callister ch. 3; Smith ch. 3)*

> [!tip] Quick fact
> **Seven crystal systems, fourteen Bravais lattices** (Bravais, 1848). The **cubic** system has three lattices (simple, body-centered, face-centered), and **hexagonal has only one**. Most engineering metals are **BCC, FCC or HCP**. Cementite (Fe$_3$C) is orthorhombic and martensite is body-centered tetragonal.

---

## 6. Crystal structures of metals

Metallic bonding is nondirectional, so atoms pack as tightly as geometry allows. Treat atoms as **hard spheres of radius $R$** touching along the closest-packed direction. Three structures account for almost all metals.

![[4.1-04-cubic-unit-cells.png|600]]
*Fig. 7. Simple cubic, body-centered cubic and face-centered cubic unit cells. Corner atoms are shared by eight cells; face-centered atoms by two. Atom counts, coordination numbers and APF from the derivations of section 6.2.*

### 6.1 Definitions

> [!info] Coordination number and atomic packing factor
> The **coordination number** (CN) is the number of nearest neighbors touching a given atom. The **atomic packing factor** (APF, packing fraction) is the fraction of the cell volume occupied by atoms:
>
> $$\text{APF}=\frac{n\cdot\tfrac43\pi R^3}{V_c}$$
>
> where $n$ is the number of atoms per unit cell and $V_c$ the cell volume. Atoms are counted by how much of each lies inside the cell: a corner atom contributes $\tfrac18$, a face atom $\tfrac12$, an edge atom $\tfrac14$ and an interior atom 1. *(Callister ch. 3)*

### 6.2 SC, BCC, FCC and HCP

| Structure | Atoms per cell $n$ | Contact direction | $a$ in terms of $R$ | CN | APF | Examples |
|---|---|---|---|---|---|---|
| Simple cubic (SC) | $8\times\tfrac18=1$ | cube edge | $a=2R$ | 6 | 0.52 | Po only |
| Body-centered cubic (BCC) | $8\times\tfrac18+1=2$ | body diagonal | $a=4R/\sqrt3$ | 8 | 0.68 | $\alpha$-Fe, $\delta$-Fe, Cr, W, Mo, V, Na, K |
| Face-centered cubic (FCC) | $8\times\tfrac18+6\times\tfrac12=4$ | face diagonal | $a=2\sqrt2\,R=4R/\sqrt2$ | 12 | 0.74 | $\gamma$-Fe, Al, Cu, Ni, Ag, Au, Pb, Pt |
| Hexagonal close-packed (HCP) | 6 (see below) | basal edge | $a=2R$, ideal $c/a=1.633$ | 12 | 0.74 | Mg, Zn, Cd, Be, Co, Zr, Ti ($\alpha$) |
| Diamond cubic | 8 | body diagonal quarter | $a=8R/\sqrt3$ | 4 | 0.34 | C (diamond), Si, Ge |

*(Callister ch. 3; Askeland ch. 3)*

> [!example] Worked Example 4. Derive $n$, $a$, CN and APF of the cubic metals and HCP (built on Callister ch. 3)
> **Basis.** Hard spheres of radius $R$ touching along the contact direction of the table. Set $R=1$ to see the numbers; the ratios do not depend on $R$.
>
> **SC.** Atoms touch along the edge: $a=2R$.
>
> $\text{APF}=\dfrac{1\cdot\frac43\pi R^3}{(2R)^3}=\dfrac{\pi}{6}=0.524$
>
> **BCC.** Atoms touch along the body diagonal, of length $a\sqrt3=4R$, so $a=4R/\sqrt3=2.309R$.
>
> $\text{APF}=\dfrac{2\cdot\frac43\pi R^3}{(4R/\sqrt3)^3}=\dfrac{\sqrt3\,\pi}{8}=0.680$
>
> **FCC.** Atoms touch along the face diagonal, of length $a\sqrt2=4R$, so $a=4R/\sqrt2=2.828R$.
>
> $\text{APF}=\dfrac{4\cdot\frac43\pi R^3}{(4R/\sqrt2)^3}=\dfrac{\pi}{3\sqrt2}=0.740$
>
> **HCP.** The cell is a hexagonal prism of base edge $a=2R$ and height $c$, holding $6$ atoms: $12$ corners $\times\tfrac16$, $2$ face centers $\times\tfrac12$, and $3$ interior atoms. Its volume is the area of the hexagon times $c$:
>
> $V_c=6\cdot\dfrac{\sqrt3}{4}a^2\cdot c=\dfrac{3\sqrt3}{2}a^2c$
>
> The ideal close-packed ratio from the geometry of three touching spheres in layer B above layer A is $c/a=\sqrt{8/3}=1.633$, so $c=3.266R$ and
>
> $V_c=\dfrac{3\sqrt3}{2}(2R)^2(3.266R)=33.94R^3\qquad \text{APF}=\dfrac{6\cdot\frac43\pi R^3}{33.94R^3}=0.740$
>
> > [!success] Answer
> > SC: $n=1$, CN 6, APF 0.52. BCC: $n=2$, CN 8, APF 0.68. FCC: $n=4$, CN 12, APF 0.74. HCP: $n=6$, CN 12, APF 0.74 (ideal $c/a=1.633$). FCC and HCP are the two densest possible packings of equal spheres.

> [!tip] Quick fact
> **APF: SC 0.52, BCC 0.68, FCC = HCP 0.74.** Number of atoms per cell: SC 1, BCC 2, FCC 4, HCP 6. The bank asks the SC value directly (0.52 from $\pi/6$) and "a unit cell that contains nine atoms", for which the answer is the BCC cell (8 corners plus the body center, counted as whole atoms, though only 2 belong to the cell).[^nine-atoms] **A BCC cell is not close packed (CN 8, APF 0.68)**; it still deforms by slip, but on a larger number of less dense planes.

### 6.3 HCP and the stacking of close-packed planes

![[4.1-05-hcp-unit-cell.png|520]]
*Fig. 8. HCP unit cell (left) and one close-packed basal plane in plan view (right). Schematic; the cell holds 6 atoms.*

A **close-packed plane** is a layer in which each atom touches six neighbors. A second layer sits in the hollows of the first (position B), and the third layer has two choices:

- directly over the first layer (position A): sequence **ABAB...**, the **HCP** structure with basal planes (0001);
- over the remaining hollows (position C): sequence **ABCABC...**, the **FCC** structure, whose close-packed planes are the {111} planes.

![[4.1-06-close-packed-stacking.png|520]]
*Fig. 9. Stacking of close-packed layers seen edge-on. HCP repeats every two layers; FCC every three. Schematic.*

Both structures have CN 12 and APF 0.74; they differ only in the second neighbors. The **c/a ratio** of real HCP metals departs from 1.633: Mg 1.62, Ti 1.59, Zn 1.86 (computed from the lattice parameters in Worked Example 7), which changes which planes slip easily (section 9.5).

### 6.4 Theoretical density of a metal

Mass in one cell divided by its volume gives the density, which can be compared with measured values to confirm the structure or detect vacancies.

> [!info] Theoretical density
> $$\rho=\frac{nA}{V_c\,N_A}$$
>
> Units: $n$ atoms/cell, $A$ g/mol, $V_c$ cm$^3$/cell (convert from nm$^3$ with $10^{-21}$), $N_A$ atoms/mol, $\rho$ g/cm$^3$. For cubic cells $V_c=a^3$. *(Callister ch. 3)*

| Metal | Structure | $R$ (nm) | $A$ (g/mol) | Lattice parameter (nm) |
|---|---|---|---|---|
| Al | FCC | 0.143 | 26.98 | $a=0.4050$ |
| Cu | FCC | 0.128 | 63.55 | $a=0.3615$ |
| Fe | BCC | 0.124 | 55.85 | $a=0.2866$ |
| Cr | BCC | 0.125 | 52.00 | $a=0.2884$ |
| W | BCC | 0.137 | 183.84 | $a=0.3165$ |
| Mg | HCP | 0.160 | 24.31 | $a=0.3209,\ c=0.5211$ |
| Ti ($\alpha$) | HCP | 0.147 | 47.87 | $a=0.2950,\ c=0.4686$ |
| Zn | HCP | 0.133 | 65.38 | $a=0.2665,\ c=0.4947$ |

*(atomic radii and lattice parameters, rounded handbook values; Callister ch. 3 and Appendix tables)*

> [!example] Worked Example 5. Density of FCC copper and BCC iron from the atomic radius (built on Callister ch. 3)
> Compute the theoretical density of Cu ($R=0.128$ nm, $A=63.55$ g/mol) and of Fe ($R=0.124$ nm, $A=55.85$ g/mol).
>
> **Basis.** Hard-sphere cell from $R$; measured densities for comparison are 8.94 g/cm$^3$ (Cu) and 7.87 g/cm$^3$ (Fe).
>
> **Copper (FCC, $n=4$).**
>
> $a=\dfrac{4R}{\sqrt2}=\dfrac{4(0.128)}{1.4142}=0.3620\ \text{nm}$
>
> $V_c=a^3=(0.3620)^3=0.04745\ \text{nm}^3=4.745\times10^{-23}\ \text{cm}^3$
>
> $\rho=\dfrac{4(63.55)}{(4.745\times10^{-23})(6.022\times10^{23})}=8.90\ \text{g/cm}^3$
>
> **Iron (BCC, $n=2$).**
>
> $a=\dfrac{4R}{\sqrt3}=\dfrac{4(0.124)}{1.7321}=0.2864\ \text{nm}$
>
> $V_c=(0.2864)^3=0.02348\ \text{nm}^3=2.348\times10^{-23}\ \text{cm}^3$
>
> $\rho=\dfrac{2(55.85)}{(2.348\times10^{-23})(6.022\times10^{23})}=7.90\ \text{g/cm}^3$
>
> > [!success] Answer
> > Cu 8.90 g/cm$^3$ (measured 8.94); Fe 7.90 g/cm$^3$ (measured 7.87). The theoretical value comes out slightly low or high by well under 1 %, as it should for an equal-sphere model.

> [!example] Worked Example 6. Identify the crystal structure from density (built on Callister ch. 3)
> A metal has $R=0.125$ nm, $A=52.00$ g/mol and $\rho=7.19$ g/cm$^3$. Is it SC, BCC or FCC?
>
> **Basis.** Solve $\rho=nA/(V_cN_A)$ for $n$ and round to an integer.
>
> **Step 1.** Test BCC: $a=4R/\sqrt3=4(0.125)/1.7321=0.2887$ nm.
>
> **Step 2.** $V_c=(0.2887)^3=0.02406\ \text{nm}^3=2.406\times10^{-23}\ \text{cm}^3$.
>
> **Step 3.** $n=\dfrac{\rho V_cN_A}{A}=\dfrac{(7.19)(2.406\times10^{-23})(6.022\times10^{23})}{52.00}=2.003$
>
> > [!success] Answer
> > $n=2$, so the structure is **BCC** (the metal is chromium).

> [!example] Worked Example 7. Density of an HCP metal, magnesium (built on Callister ch. 3)
> Mg has $a=0.3209$ nm, $c=0.5211$ nm, $A=24.31$ g/mol. Find $c/a$ and $\rho$.
>
> **Step 1.** $c/a=0.5211/0.3209=1.624$ (ideal 1.633).
>
> **Step 2.** $V_c=\dfrac{3\sqrt3}{2}a^2c=2.598(0.3209)^2(0.5211)=0.1394\ \text{nm}^3=1.394\times10^{-22}\ \text{cm}^3$
>
> **Step 3.** $\rho=\dfrac{6(24.31)}{(1.394\times10^{-22})(6.022\times10^{23})}=1.74\ \text{g/cm}^3$
>
> > [!success] Answer
> > $c/a=1.624$ and $\rho=1.74\ \text{g/cm}^3$, close to the handbook value of magnesium. Titanium from the table, $c/a=1.588$ and $\rho=4.50\ \text{g/cm}^3$; zinc $c/a=1.856$, $\rho=7.14\ \text{g/cm}^3$.

### 6.5 Interstitial sites

The voids between the packed atoms are **interstitial sites**. Small foreign atoms (C, N, H, B) can sit in them, which is how carbon dissolves in iron.

| Structure | Site | Sites per cell | Hole radius (as fraction of host $R$) |
|---|---|---|---|
| FCC | octahedral (CN 6) | 4 | $\sqrt2-1=0.414$ |
| FCC | tetrahedral (CN 4) | 8 | $\sqrt{3/2}-1=0.225$ |
| BCC | octahedral (distorted) | 6 | $2/\sqrt3-1=0.155$ |
| BCC | tetrahedral (CN 4) | 12 | $\sqrt{5/3}-1=0.291$ |

*(Callister ch. 3; Smith ch. 3; derived here)*

> [!example] Worked Example 8. Why austenite dissolves more carbon than ferrite (built on the hole radii above)
> Take $R_{\text{Fe}}=0.129$ nm in FCC $\gamma$-iron and $R_{\text{Fe}}=0.124$ nm in BCC $\alpha$-iron. A carbon atom has radius about 0.077 nm. Compare the holes.
>
> **FCC octahedral hole.** $0.414\times0.129=0.0534$ nm.
>
> **BCC tetrahedral hole** (the larger BCC hole). $0.291\times0.124=0.0361$ nm; BCC octahedral $0.155\times0.124=0.0192$ nm.
>
> **Ratio to carbon.** FCC hole/carbon $=0.0534/0.077=0.69$; BCC hole/carbon $=0.0361/0.077=0.47$.
>
> > [!success] Answer
> > Carbon is bigger than every hole, so it strains the lattice either way, but the FCC hole is about one and a half times larger in radius than the BCC hole. This accounts for the much higher solubility of carbon in austenite (maximum about 2.14 mass % C) than in ferrite (about 0.022 mass % C); see [[Phase Diagrams, Phase Transformations and Heat Treatment]].

---

## 7. Ceramic crystal structures

In an ionic crystal the ions are of two sizes and opposite charge. The structure is controlled by two rules: the crystal must stay **electrically neutral**, and each ion packs with as many oppositely charged neighbors as it can while **all of them still touch it**. The number of neighbors, the CN, depends on the **radius ratio** $r_C/r_A$ (cation radius over anion radius, cations being the smaller).

> [!info] Radius ratio rule
> | $r_C/r_A$ | CN | Arrangement of anions around the cation |
> |---|---|---|
> | below 0.155 | 2 | linear |
> | 0.155 to 0.225 | 3 | triangular |
> | 0.225 to 0.414 | 4 | tetrahedral |
> | 0.414 to 0.732 | 6 | octahedral |
> | 0.732 to 1.0 | 8 | cubic |
>
> The limits come from geometry: at $r_C/r_A=0.414$ a cation just touches six anions that also touch each other; a smaller cation would rattle. *(Callister ch. 12; Askeland ch. 3)*

![[4.1-10-nacl-cscl-cells.png|520]]
*Fig. 10. The NaCl (rock salt) and CsCl structures. In NaCl each ion sits in an octahedron of six opposite ions. In CsCl each ion has eight. Schematic.*

| Type | Structure | Example | CN | Cell content |
|---|---|---|---|---|
| AX | **Rock salt** (NaCl): FCC lattice of anions with cations in the octahedral holes | NaCl, MgO, FeO, LiF | 6 : 6 | 4 cations + 4 anions |
| AX | **Cesium chloride** | CsCl | 8 : 8 | 1 + 1 |
| AX | **Zinc blende** (sphalerite): FCC anions, cations in half the tetrahedral holes | ZnS, SiC, GaAs | 4 : 4 | 4 + 4 |
| AX$_2$ | **Fluorite** | CaF$_2$, ZrO$_2$ (cubic) | 8 : 4 | 4 + 8 |
| AmXp | **Corundum** | Al$_2$O$_3$ | 6 : 4 | hexagonal |

*(Callister ch. 12)*

> [!info] Theoretical density of an ionic compound
> $$\rho=\frac{n'\left(\sum A_C+\sum A_A\right)}{V_c\,N_A}$$
>
> where $n'$ is the number of formula units per cell, $\sum A_C$ and $\sum A_A$ the atomic weights of the cations and anions in one formula unit. *(Callister ch. 12)*

> [!example] Worked Example 9. Coordination number and density of NaCl and MgO (built on Callister ch. 12)
> Ionic radii (nm): Na$^+$ 0.102, Cl$^-$ 0.181, Mg$^{2+}$ 0.072, O$^{2-}$ 0.140, Cs$^+$ 0.170, Zn$^{2+}$ 0.074, S$^{2-}$ 0.184. Atomic weights: Na 22.99, Cl 35.45, Mg 24.31, O 16.00.
>
> **Radius ratios.**
>
> NaCl $0.102/0.181=0.564$ (CN 6); MgO $0.072/0.140=0.514$ (CN 6); CsCl $0.170/0.181=0.939$ (CN 8); ZnS $0.074/0.184=0.402$ (CN 4).
>
> **NaCl density.** Cations and anions touch along the cell edge, so $a=2(r_C+r_A)=2(0.102+0.181)=0.566$ nm.
>
> $V_c=(0.566\times10^{-7}\ \text{cm})^3=1.813\times10^{-22}\ \text{cm}^3$
>
> $\rho=\dfrac{4(22.99+35.45)}{(1.813\times10^{-22})(6.022\times10^{23})}=2.14\ \text{g/cm}^3$
>
> **MgO density** (same structure, $a=2(0.072+0.140)=0.424$ nm):
>
> $\rho=\dfrac{4(24.31+16.00)}{(0.424\times10^{-7})^3(6.022\times10^{23})}=3.51\ \text{g/cm}^3$
>
> > [!success] Answer
> > NaCl, MgO: CN 6, rock salt. CsCl: CN 8. ZnS: CN 4. Densities from the ionic radii: NaCl 2.14 g/cm$^3$ and MgO 3.51 g/cm$^3$, both within 2 % of the measured values (about 2.16 and 3.58 g/cm$^3$).

---

## 8. Polymorphism and allotropy

> [!info] Polymorphism and allotropy
> **Polymorphism** is the ability of a solid to exist in more than one crystal structure. When the substance is an element it is called **allotropy** and the forms are **allotropes**. The structure that is stable depends on temperature and pressure; the change is reversible and occurs at a fixed temperature. In steel the reversible change in atomic structure with a change in properties is the **allotropic change**. *(Callister ch. 3)*

Examples that recur on the board:

| Element or compound | Forms | Change |
|---|---|---|
| **Iron** | $\alpha$ (BCC), $\gamma$ (FCC), $\delta$ (BCC) | 912 and 1394 deg C |
| Carbon | diamond (covalent cubic), graphite (hexagonal layers) | pressure and temperature |
| Titanium | $\alpha$ (HCP), $\beta$ (BCC) | about 880 deg C |
| Tin | white $\beta$ (body-centered tetragonal), grey $\alpha$ (diamond cubic) | 13.2 deg C |
| Silica | quartz, cristobalite, tridymite, glass | temperature |

### 8.1 Allotropes of iron

![[4.1-13-iron-allotropes.png|480]]
*Fig. 11. Allotropes of pure iron at atmospheric pressure. The 768 deg C Curie point is a magnetic change with no change in crystal structure. Temperatures from Callister ch. 9 (912 and 1394 deg C); see the footnote on the 910 and 1390 deg C values used in reviewers.*

- **$\alpha$-iron (ferrite)**: BCC, stable from room temperature to about 912 deg C, ferromagnetic below 768 deg C (the **Curie point**, also called the A2 point).
- **$\gamma$-iron (austenite when carbon is dissolved)**: FCC, stable from about 912 to 1394 deg C, nonmagnetic. The A3 point is the $\alpha$ to $\gamma$ change; A4 is $\gamma$ to $\delta$.
- **$\delta$-iron**: BCC again, stable from about 1394 deg C to the melting point at 1538 deg C.

> [!note] Temperature conventions
> The two ways of quoting the iron transformation temperatures differ by a few degrees: textbooks (Callister, Askeland, ASM) give **912 deg C** and **1394 deg C**; many Philippine reviewers round to **910 deg C** and **1390 deg C**. Use the textbook values in a calculation and the reviewer values when an item quotes them.[^fe-temps]

> [!tip] Quick fact
> **$\alpha$-Fe BCC (below 910), $\gamma$-Fe FCC (910 to 1390), $\delta$-Fe BCC (1390 to 1538 deg C).** Mild steel at room temperature is BCC; austenite is FCC and nonmagnetic; **$\beta$-iron** is only the old name for nonmagnetic $\alpha$-iron between 768 and 910 deg C, the structure is still BCC, so "beta iron" is never a new lattice. **Points of arrest** are the temperatures at which a cooling curve of iron halts because the allotropic change releases latent heat.

> [!example] Worked Example 10. Volume change on the $\gamma$ to $\alpha$ transformation, hard-sphere estimate (built on section 6)
> Estimate the volume change when FCC iron transforms to BCC iron, first assuming the atomic radius stays the same.
>
> **Basis.** Same $R$ in both structures, volume per atom $=V_c/n$.
>
> **BCC.** $V/\text{atom}=\dfrac{(4R/\sqrt3)^3}{2}=6.158R^3$
>
> **FCC.** $V/\text{atom}=\dfrac{(4R/\sqrt2)^3}{4}=5.657R^3$
>
> **Change on FCC to BCC.** $\dfrac{6.158-5.657}{5.657}\times100=+8.9\ \%$ expansion (on heating the BCC to FCC change is a $-8.1\ \%$ contraction).
>
> > [!success] Answer
> > The equal-sphere model gives an expansion of about 9 % on cooling through $\gamma\to\alpha$, far above the experimental volume change of about one percent or less. The atomic radius is not constant: an atom in an 8-coordinated site is smaller than in a 12-coordinated one, and the magnetic ordering of $\alpha$-iron adds a further effect. The direction is right (the BCC form is less dense, which is why steel expands when austenite transforms on cooling) but the magnitude shows the limits of the hard-sphere model.


---

## 9. Points, directions and planes in a crystal

### 9.1 Point coordinates

A position inside a unit cell is given as fractions of the lattice parameters along the three axes, written $x\,y\,z$ without commas. The body center is $\tfrac12\,\tfrac12\,\tfrac12$, the face centers are $\tfrac12\,\tfrac12\,0$ and its permutations, and the origin corner is $0\,0\,0$. An FCC cell therefore has atoms at $000$, $\tfrac12\tfrac120$, $\tfrac120\tfrac12$ and $0\tfrac12\tfrac12$ (and corner translates).

![[4.1-08-directions-and-points.png|560]]
*Fig. 12. Directions drawn from the origin of a cubic cell (left) and a set of point coordinates (right). Schematic.*

### 9.2 Directions $[uvw]$

> [!info] Rules for a crystallographic direction
> 1. Place the tail of the direction vector at the origin (or subtract tail coordinates from head coordinates, in units of $a$, $b$, $c$).
> 2. Read the projections on the three axes, in lattice parameters.
> 3. Multiply or divide by a common factor to get the **smallest integers**.
> 4. Write them in square brackets without commas, $[uvw]$. A negative index carries a bar above it.
>
> A **family** of equivalent directions is written $\langle uvw\rangle$: $\langle100\rangle$ holds all six cube-edge directions. Parallel directions have the same indices. *(Callister ch. 3)*

### 9.3 Planes $(hkl)$ and Miller indices

> [!info] Rules for Miller indices
> 1. If the plane passes through the origin, move the origin (or choose a parallel plane).
> 2. Find the **intercepts** with the $x,y,z$ axes in units of $a,b,c$. A plane parallel to an axis has intercept $\infty$.
> 3. Take the **reciprocals** of the three intercepts.
> 4. Clear fractions by multiplying through by the smallest common multiple. Write $(hkl)$ in parentheses, with a bar over any negative index.
>
> A **family** of equivalent planes is written $\{hkl\}$: in cubic crystals $\{100\}$ is the six faces of the cube. Planes $(hkl)$ and $(\bar h\bar k\bar l)$ are parallel and equivalent. *(Callister ch. 3)*

![[4.1-07-miller-planes-cubic.png|600]]
*Fig. 13. The planes (100), (110), (111) and (210) in a cubic cell with their intercepts. Schematic.*

> [!tip] Quick fact
> In **cubic** crystals the direction $[hkl]$ is **perpendicular** to the plane $(hkl)$; this fails in every other system. The spacing of planes in a cubic crystal is
>
> $$d_{hkl}=\frac{a}{\sqrt{h^2+k^2+l^2}}$$
>
> **Miller indices** specify planes; **Burgers vectors** specify dislocations (bank answer for "planes of a crystalline lattice can be specified by": Miller indices).

> [!example] Worked Example 11. Indices of planes and directions (built on Callister ch. 3)
> **(a)** A plane cuts the axes at $\tfrac12 a$, $b$ and parallel to $c$. **(b)** A plane cuts at $\tfrac13 a$, $\tfrac23 b$, $c$. **(c)** A direction runs from $(\tfrac14,0,\tfrac12)$ to $(\tfrac34,\tfrac12,\tfrac12)$. **(d)** A direction runs from $(1,0,0)$ to $(0,\tfrac12,1)$. **(e)** Find the spacing of the (111) and (200) planes of aluminum, $a=0.4050$ nm.
>
> **(a) Intercepts** $\tfrac12,\ 1,\ \infty$. **Reciprocals** $2,\ 1,\ 0$. No fractions: **(210)**.
>
> **(b) Intercepts** $\tfrac13,\ \tfrac23,\ 1$. **Reciprocals** $3,\ \tfrac32,\ 1$. Multiply by 2: $6,\ 3,\ 2$: **(632)**.
>
> **(c) Head minus tail** $=(\tfrac34-\tfrac14,\ \tfrac12-0,\ \tfrac12-\tfrac12)=(\tfrac12,\ \tfrac12,\ 0)$. Multiply by 2: **[110]**.
>
> **(d) Head minus tail** $=(0-1,\ \tfrac12-0,\ 1-0)=(-1,\ \tfrac12,\ 1)$. Multiply by 2: $(-2,\ 1,\ 2)$: **[$\bar2$12]**.
>
> **(e) Spacing.**
>
> $d_{111}=\dfrac{0.4050}{\sqrt{1+1+1}}=0.2338\ \text{nm}$
>
> $d_{200}=\dfrac{0.4050}{\sqrt{4+0+0}}=0.2025\ \text{nm}$
>
> > [!success] Answer
> > (a) (210); (b) (632); (c) [110]; (d) [$\bar2$12]; (e) $d_{111}=0.2338$ nm, $d_{200}=0.2025$ nm.

### 9.4 Hexagonal crystals: Miller-Bravais indices

A hexagonal cell uses **four axes**: $a_1$, $a_2$ and $a_3$ in the basal plane at 120 degrees to one another, and $c$ perpendicular. Because $a_3=-(a_1+a_2)$, the third index of a plane is fixed by the first two.

![[4.1-09-hcp-miller-bravais.png|560]]
*Fig. 14. Axes of the hexagonal cell and the conversion rules for four-index planes and directions. Schematic.*

> [!info] Miller-Bravais indices
> A plane is written $(hkil)$ with
>
> $$i=-(h+k)$$
>
> The basal plane is $(0001)$. A direction $[uvw]$ converts to four indices $[UVTW]$ by $U=(2u-v)/3$, $V=(2v-u)/3$, $T=-(U+V)$, $W=w$, then clearing fractions; for instance $[100]\to[2\bar1\bar10]$ and $[010]\to[\bar12\bar10]$. Planes of one family then show equivalent indices (all six prism faces are $\{10\bar10\}$). *(Callister ch. 3)*

### 9.5 Linear density, planar density and close-packed directions

> [!info] Linear and planar density
> **Linear density** (LD) is the number of atom centers per unit length of a direction; **planar density** (PD) is the number of atoms per unit area of a plane, counting the fraction of each atom (by its center) that lies in the area:
>
> $$\text{LD}=\frac{\text{atoms centered on the vector}}{\text{length of the vector}}\qquad \text{PD}=\frac{\text{atoms centered in the plane}}{\text{area of the plane in the cell}}$$
>
> The **close-packed directions** have the largest LD and the **close-packed planes** the largest PD. *(Callister ch. 3)*

| Structure | Close-packed direction | Close-packed plane | Slip systems |
|---|---|---|---|
| FCC | $\langle110\rangle$ | $\{111\}$ | 12 ($4\times3$) |
| BCC | $\langle111\rangle$ | $\{110\}$ | 12 on $\{110\}$, plus planes $\{112\}$, $\{123\}$ at higher temperature |
| HCP | $\langle11\bar20\rangle$ | $(0001)$ basal | 3 at room temperature; more at elevated temperature |

*(Callister, dislocations and strengthening chapter; Askeland ch. 4)*

> [!tip] Quick fact
> **FCC slips on {111} along <110>; BCC slips on {110} along <111>.** FCC is the most **ductile** structure because it has 12 well-spaced close-packed slip systems; HCP metals at room temperature, with a single slip plane, are less ductile; BCC strength is more sensitive to temperature. The full treatment of slip, dislocations and critical resolved shear stress is in [[Mechanical Properties, Dislocations and Strengthening]].

> [!example] Worked Example 12. Linear and planar density of copper and iron (built on Callister ch. 3)
> Find LD of $[110]$ and PD of (100), (110) and (111) in FCC Cu ($R=0.128$ nm), and PD of (110) and (100) in BCC Fe ($R=0.124$ nm).
>
> **Basis.** Cell edges from the contact condition: Cu $a=4R/\sqrt2=0.3620$ nm; Fe $a=4R/\sqrt3=0.2864$ nm.
>
> **Cu $[110]$.** The face diagonal has length $a\sqrt2=4R=0.512$ nm and carries 2 atoms (the two ends, each $\tfrac12$, plus the face center). Equivalent to one atom per $2R$:
>
> $\text{LD}=\dfrac{2}{a\sqrt2}=\dfrac{2}{0.512}=3.91\ \text{nm}^{-1}$
>
> **Cu (100)**, the cell face: $\text{atoms}=4\times\tfrac14+1=2$, area $a^2$.
>
> $\text{PD}=\dfrac{2}{(0.3620)^2}=15.3\ \text{nm}^{-2}$
>
> **Cu (110)**, rectangle $a\times a\sqrt2$: $\text{atoms}=4\times\tfrac14+2\times\tfrac12=2$.
>
> $\text{PD}=\dfrac{2}{\sqrt2\,(0.3620)^2}=10.8\ \text{nm}^{-2}$
>
> **Cu (111)**, equilateral triangle of side $a\sqrt2$: area $=\dfrac{\sqrt3}{4}(a\sqrt2)^2=\dfrac{\sqrt3}{2}a^2$; atoms $=3\times\tfrac16+3\times\tfrac12=2$.
>
> $\text{PD}=\dfrac{2}{\frac{\sqrt3}{2}(0.3620)^2}=\dfrac{4}{\sqrt3\,(0.3620)^2}=17.6\ \text{nm}^{-2}$
>
> **Fe (110)**, rectangle $a\times a\sqrt2$: atoms $=4\times\tfrac14+1=2$.
>
> $\text{PD}=\dfrac{2}{\sqrt2\,(0.2864)^2}=17.2\ \text{nm}^{-2}$
>
> **Fe (100)**: atoms $=4\times\tfrac14=1$, $\text{PD}=\dfrac{1}{(0.2864)^2}=12.2\ \text{nm}^{-2}$
>
> > [!success] Answer
> > Cu: LD$_{[110]}=3.91$ nm$^{-1}$; PD (100) 15.3, (110) 10.8, (111) **17.6** nm$^{-2}$, so {111} is the close-packed plane. Fe: PD (110) **17.2**, (100) 12.2 nm$^{-2}$, so {110} is the densest plane of BCC. Fe $\langle111\rangle$ has LD $=2/(a\sqrt3)=4.03$ nm$^{-1}$.

---

## 10. X-ray diffraction

X-rays have wavelengths of about 0.05 to 0.25 nm, the same order as the spacing of atomic planes, so a crystal diffracts them like a grating. The atoms scatter the incident beam in all directions; scattered waves from parallel planes reinforce only at particular angles.

![[4.1-11-bragg-geometry.png|480]]
*Fig. 15. Bragg diffraction from two atomic planes of spacing $d$. The lower beam travels an extra distance $2d\sin\theta$. Schematic.*

> [!info] Bragg's law
> $$n\lambda=2d_{hkl}\sin\theta$$
>
> $n$ is the order of reflection (an integer, normally 1), $\lambda$ the wavelength, $d_{hkl}$ the interplanar spacing and $\theta$ the **Bragg angle**, measured between the beam and the planes. The detector records the angle $2\theta$ between the incident and diffracted beams. For a cubic crystal combine with $d_{hkl}=a/\sqrt{h^2+k^2+l^2}$:
>
> $$\sin^2\theta=\frac{\lambda^2}{4a^2}\left(h^2+k^2+l^2\right)$$
>
> *(Callister ch. 3)*

Not every plane produces a peak. For a lattice with atoms at more than the corners the scattering from the extra atoms cancels some reflections (**extinction**):

| Lattice | Allowed reflections | First four allowed $(hkl)$ | Ratio of $\sin^2\theta$ |
|---|---|---|---|
| SC | all | 100, 110, 111, 200 | 1 : 2 : 3 : 4 |
| BCC | $h+k+l$ even | 110, 200, 211, 220 | 2 : 4 : 6 : 8 (1 : 2 : 3 : 4) |
| FCC | $h,k,l$ all odd or all even | 111, 200, 220, 311 | 3 : 4 : 8 : 11 |

*(Callister ch. 3; Smith ch. 3)*

![[4.1-12-xrd-peak-patterns.png|520]]
*Fig. 16. Allowed diffraction peaks for SC, BCC and FCC lattices of the same lattice parameter ($a=0.300$ nm) with Cu K$\alpha$ radiation. Computed in Python from the reflection rules.*

> [!tip] Quick fact
> **BCC: first two peaks have $\sin^2\theta$ in ratio 0.5 (2 : 4), FCC: 0.75 (3 : 4).** The rest of the pattern (BCC 1 : 2 : 3, FCC 3 : 4 : 8 : 11) fixes the lattice; the first peak position then gives $a$. **Electron and neutron beams** diffract by the same law, with wavelengths set by their energy.

> [!example] Worked Example 13. Diffraction angles of BCC iron (built on Bragg's law, Callister ch. 3)
> Iron is BCC with $a=0.2866$ nm. With Cu K$\alpha$ radiation ($\lambda=0.15406$ nm) find the first three diffraction angles $2\theta$, first order.
>
> **Basis.** $n=1$. Allowed planes are those with $h+k+l$ even: (110), (200), (211).
>
> **(110).** $d=\dfrac{0.2866}{\sqrt2}=0.2027\ \text{nm}$
>
> $\sin\theta=\dfrac{\lambda}{2d}=\dfrac{0.15406}{2(0.2027)}=0.3801\qquad\theta=22.34^\circ\qquad 2\theta=44.68^\circ$
>
> **(200).** $d=\dfrac{0.2866}{2}=0.1433\ \text{nm}$; $\sin\theta=0.5375$; $\theta=32.52^\circ$; $2\theta=65.03^\circ$
>
> **(211).** $d=\dfrac{0.2866}{\sqrt6}=0.1170\ \text{nm}$; $\sin\theta=0.6584$; $\theta=41.17^\circ$; $2\theta=82.35^\circ$
>
> > [!success] Answer
> > $2\theta=44.68^\circ,\ 65.03^\circ,\ 82.35^\circ$ for (110), (200), (211). $\sin^2\theta$ values $0.1445,\ 0.2890,\ 0.4334$ are in the ratio $1:2.00:3.00$, the BCC signature.

> [!example] Worked Example 14. Identify the lattice and the metal from peak positions (built on Bragg's law)
> Two cubic metals are scanned with Cu K$\alpha$ ($\lambda=0.15406$ nm). Metal X shows peaks at $2\theta=38.47^\circ$ and $44.72^\circ$. Metal Y shows $2\theta=40.26^\circ,\ 58.27^\circ,\ 73.19^\circ$. Find the lattice and $a$ of each.
>
> **Metal X.**
>
> $\sin^2(19.235^\circ)=0.1085\qquad\sin^2(22.36^\circ)=0.1447$
>
> $\dfrac{0.1085}{0.1447}=0.750$, the FCC ratio 3 : 4, so the peaks are (111) and (200).
>
> $d_{111}=\dfrac{0.15406}{2\sin19.235^\circ}=0.2338\ \text{nm}\qquad a=d_{111}\sqrt3=0.4050\ \text{nm}$
>
> **Metal Y.**
>
> $\sin^2\theta=0.1184,\ 0.2370,\ 0.3554$, ratios $1:2.00:3.00$, so BCC with peaks (110), (200), (211).
>
> $d_{110}=\dfrac{0.15406}{2\sin20.13^\circ}=0.2238\ \text{nm}\qquad a=d_{110}\sqrt2=0.3165\ \text{nm}$
>
> > [!success] Answer
> > X is **FCC** with $a=0.4050$ nm (aluminum). Y is **BCC** with $a=0.3165$ nm (tungsten).

---

## 11. Self-checks

> [!question]- 1. Why does a high bond energy give both a high melting point and a low coefficient of thermal expansion?
> > [!success]- Answer
> > A deep energy well needs a large thermal energy to pull the atoms apart, so $T_m$ is high. A deep well is also narrower and more nearly symmetric about $r_0$, so increasing the vibration amplitude shifts the mean spacing by less. The same curvature $d^2E/dr^2$ at $r_0$ is the stiffness, so the modulus is high too.

> [!question]- 2. FCC and HCP both have an APF of 0.74. Why does FCC metal tend to be more ductile than HCP metal at room temperature?
> > [!success]- Answer
> > Both are close packed, but FCC has four non-parallel {111} planes each with three close-packed <110> directions (12 slip systems). HCP has one family of close-packed planes (the basal planes, three slip systems), so a general stress is less likely to have a resolved component on an active system.

> [!question]- 3. A cubic metal gives diffraction peaks whose first two $\sin^2\theta$ values are in ratio 0.50. What structure is it, and why are there no (100) or (111) peaks?
> > [!success]- Answer
> > 2 : 4 is the BCC ratio, planes (110) and (200). The body-centered atom scatters exactly out of phase with the corner atoms for planes where $h+k+l$ is odd, so (100) and (111) cancel.

> [!question]- 4. Why is the theoretical density of a hard-sphere model a good check but never exact?
> > [!success]- Answer
> > The hard-sphere calculation uses a single atomic radius and a perfect lattice. Real crystals contain vacancies (lowering density) and the atomic radius changes with coordination number and bond type, so the measured value differs by a fraction of a percent.

> [!question]- 5. In a cubic crystal, why can you use $[hkl]\perp(hkl)$ but not in a hexagonal crystal?
> > [!success]- Answer
> > The orthogonal axes of the cubic cell make the plane normal equal in indices to the reciprocal-lattice vector, which has the same components. For other systems the axes are not orthogonal or of equal length, so the normal to $(hkl)$ is not $[hkl]$.

> [!question]- 6. Silicon carbide has an electronegativity difference of only 0.7 but is nearly as hard as diamond. How do these facts fit?
> > [!success]- Answer
> > A small $\Delta X$ means the bond is mostly **covalent** (about 11 % ionic). Covalent bonds are strong, directional and high in energy, and SiC has the zinc blende structure with CN 4, the same geometry as diamond cubic with two kinds of atom.

> [!question]- 7. FCC is more densely packed than BCC, yet $\gamma$-iron dissolves far more carbon than $\alpha$-iron. Why?
> > [!success]- Answer
> > What matters is the size of the largest single hole, not the average free volume. BCC has more empty volume per atom, but it is spread over many small holes (largest 0.291$R$). FCC concentrates its smaller free volume into larger octahedral holes (0.414$R$), so a carbon atom is strained less.

> [!question]- 8. A plane has intercepts $-1,\ 1,\ \tfrac12$ along $a,b,c$. What are its Miller indices, and are $(112)$ and $(\bar1\bar1\bar2)$ different planes?
> > [!success]- Answer
> > Reciprocals $-1,\ 1,\ 2$ give $(\bar112)$. Reversing every sign of $(112)$ gives $(\bar1\bar1\bar2)$, which is a parallel plane of the same family and has the same spacing; the two are not different planes in any structural sense, only different choices of origin.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Atoms per cell, coordination number and APF**

- **Spot it:** "unit cell", "atoms per cell", "coordination number", "packing factor", "SC / BCC / FCC / HCP".
- **3-Minute Steps:**
  1. Recall the table: SC (1, 6, 0.52), BCC (2, 8, 0.68), FCC (4, 12, 0.74), HCP (6, 12, 0.74).
  2. If asked to derive: write the contact condition ($a=2R$, $\sqrt3a=4R$, $\sqrt2a=4R$), then $\text{APF}=nV_{\text{atom}}/a^3$.
  3. Void fraction $=1-\text{APF}$.
- **Traps and conventions:** the "9-atom cell" in reviewers is the **BCC** picture (8 corners + 1 center drawn whole), while the cell actually owns 2 atoms.[^nine-atoms] FCC CN is 12, **not** 14; BCC CN is 8, not 9.
- **Sanity check:** APF cannot exceed 0.74 for equal spheres; BCC is between SC and FCC.

**Pattern 2. Theoretical density and "what structure is it?"**

- **Spot it:** radius, atomic weight and density given; "find $n$" or "find the density".
- **3-Minute Steps:**
  1. Guess the structure; $a=2R,\ 4R/\sqrt3,\ 4R/\sqrt2$ for SC, BCC, FCC.
  2. $V_c=a^3$ in nm$^3$, then $\times10^{-21}$ to get cm$^3$.
  3. $\rho=nA/(V_cN_A)$, or $n=\rho V_cN_A/A$ and round to 1, 2, 4.
  4. HCP: $V_c=2.598a^2c$ with $n=6$; ionic: $n'(A_C+A_A)$ in the numerator, $a=2(r_C+r_A)$ for rock salt.
- **Traps and conventions:** nm to cm cubed is $10^{-21}$, not $10^{-7}$ (the edge converts with $10^{-7}$, the volume with its cube). Use $A$ in g/mol; kg/mol breaks the units of $\rho$.
- **Sanity check:** the result must fall within about 1 to 2 % of the handbook value (Al 2.70, Fe 7.87, Cu 8.94, W 19.3).

**Pattern 3. Miller indices of a plane or a direction**

- **Spot it:** "intercepts", "plane (hkl)", "direction [uvw]", "family".
- **3-Minute Steps:**
  1. Plane: intercepts, then reciprocals, then clear fractions; a parallel axis gives 0.
  2. Direction: head minus tail, clear fractions.
  3. Hexagonal: $i=-(h+k)$.
  4. Spacing: $d=a/\sqrt{h^2+k^2+l^2}$.
- **Traps and conventions:** take reciprocals **before** clearing fractions, never the reverse. A negative index gets a bar in print; an intercept of $\infty$ gives index 0.
- **Sanity check:** $(100)$, $(110)$, $(111)$ intercept respectively one, two and three axes.

**Pattern 4. Linear and planar density**

- **Spot it:** "atoms per unit area", "per unit length", "most densely packed plane".
- **3-Minute Steps:**
  1. Sketch the plane inside the cell and find its area ($a^2$, $\sqrt2a^2$, $\tfrac{\sqrt3}{2}a^2$).
  2. Count atoms by the fraction of each that lies in the plane.
  3. Divide.
- **Traps and conventions:** count only atoms **centered** on the plane or vector; densest plane is {111} in FCC and {110} in BCC.
- **Sanity check:** FCC (111) is higher than (100), which is higher than (110).

**Pattern 5. Bragg's law and diffraction patterns**

- **Spot it:** "$\lambda$", "$2\theta$", "$d$-spacing", "first reflection".
- **3-Minute Steps:**
  1. $d_{hkl}=a/\sqrt{h^2+k^2+l^2}$.
  2. $\sin\theta=\lambda/(2d)$, then double $\theta$ for the detector angle.
  3. Identify: $\sin^2\theta_1/\sin^2\theta_2=0.50$ (BCC) or $0.75$ (FCC); then $a=\lambda\sqrt{h^2+k^2+l^2}/(2\sin\theta)$.
- **Traps and conventions:** the diffractometer reads $2\theta$; Bragg's law needs $\theta$. Keep the calculator in degree mode.
- **Sanity check:** $\sin\theta<1$ means $\lambda<2d$; $\lambda=0.154$ nm gives at most a few peaks for $a=0.3$ nm.

**Pattern 6. Bond type and property recognition**

- **Spot it:** "type of bond", "melting point", "which is the hardest / most ductile / insulator".
- **3-Minute Steps:**
  1. Ionic (metal + nonmetal, large $\Delta X$) = hard, brittle, insulator, high $T_m$.
  2. Covalent (similar $X$) = directional, very hard (diamond) or semiconducting.
  3. Metallic = electron sea, ductile, conductive.
  4. Secondary (van der Waals, hydrogen) = polymers between chains, low $T_m$.
  5. $\%\text{IC}=[1-e^{-0.25\Delta X^2}]\times100$.
- **Traps and conventions:** the hydrogen bond is a **secondary** bond, not a primary one; metallic bond energy ranges from very low (Hg) to very high (W), so "metallic = weak" is false.
- **Sanity check:** $\Delta X=2$ gives about 63 % ionic; $\Delta X=0$ gives 0.

**Pattern 7. Recognition items the bank repeats (no calculation)**

| Question asks | Answer |
|---|---|
| Lattice of alpha iron / mild steel at room temperature | BCC |
| Lattice of gamma iron, austenite | FCC |
| Delta iron | BCC, stable above about 1390 deg C |
| Ability to exist in more than one lattice form | Allotropy (polymorphism) |
| Most ductile lattice | FCC |
| Atomic packing factor of simple cubic | 0.52 |
| Slip planes of FCC, BCC | (111), (110) |
| Planes of a crystalline lattice specified by | Miller indices |
| Most metals crystallize as | BCC, FCC or HCP |
| Individual crystal in a metal | Grain |
| Imperfection in a crystal | Dislocation (and vacancies, interstitials) |
| Single crystal grown from vapor | Whisker |
| What determines electrical and thermal properties | Outermost (valence) electrons |
| Different properties in different directions | Anisotropy |

---

## Appendix A. Formula sheet

**Atoms and moles**

$$A=\sum f_iA_i\qquad N=\frac{mN_A}{A}\qquad N_A=6.022\times10^{23}$$

$$E_n=-\frac{13.6}{n^2}\ \text{eV}\qquad \lambda\,(\text{nm})=\frac{1239.84}{\Delta E\,(\text{eV})}$$

**Bonding**

$$\%\text{IC}=\left[1-e^{-0.25(X_A-X_B)^2}\right]\times100$$

$$E(r)=-\frac{A}{r}+\frac{B}{r^n}\qquad r_0=\left(\frac{nB}{A}\right)^{1/(n-1)}\qquad k=\left.\frac{d^2E}{dr^2}\right|_{r_0}$$

**Cubic geometry**

| | $n$ | $a$ | CN | APF |
|---|---|---|---|---|
| SC | 1 | $2R$ | 6 | $\pi/6=0.524$ |
| BCC | 2 | $4R/\sqrt3$ | 8 | $\sqrt3\pi/8=0.680$ |
| FCC | 4 | $4R/\sqrt2$ | 12 | $\pi/(3\sqrt2)=0.740$ |
| HCP | 6 | $2R$, $c/a=1.633$ | 12 | 0.740 |
| Diamond cubic | 8 | $8R/\sqrt3$ | 4 | $\sqrt3\pi/16=0.340$ |

$$\text{APF}=\frac{n\frac43\pi R^3}{V_c}\qquad V_{\text{HCP}}=\frac{3\sqrt3}{2}a^2c$$

**Density**

$$\rho=\frac{nA}{V_cN_A}\qquad \rho_{\text{ionic}}=\frac{n'(\sum A_C+\sum A_A)}{V_cN_A}\qquad 1\ \text{nm}^3=10^{-21}\ \text{cm}^3$$

**Interstitial holes** (fraction of host $R$): FCC octahedral 0.414, tetrahedral 0.225; BCC octahedral 0.155, tetrahedral 0.291. Radius ratio limits: 0.155, 0.225, 0.414, 0.732 for CN 3, 4, 6, 8.

**Indices**

$$d_{hkl}=\frac{a}{\sqrt{h^2+k^2+l^2}}\qquad i=-(h+k)\qquad U=\frac{2u-v}{3},\ V=\frac{2v-u}{3},\ T=-(U+V),\ W=w$$

$$\text{LD}=\frac{\text{atoms}}{\text{length}}\qquad \text{PD}=\frac{\text{atoms}}{\text{area}}$$

**Diffraction**

$$n\lambda=2d\sin\theta\qquad \sin^2\theta=\frac{\lambda^2}{4a^2}(h^2+k^2+l^2)$$

Reflection rules: BCC needs $h+k+l$ even; FCC needs $h,k,l$ all odd or all even.

---

## Appendix B. Board traps

1. **BCC is not close packed.** CN 8 and APF 0.68; the close-packed structures are FCC and HCP (0.74).
2. **Cell count versus picture count.** A BCC cell owns 2 atoms, but is drawn with 9 spheres; an item that says "nine atoms" means BCC.[^nine-atoms]
3. **Nanometer to centimeter.** Volume conversion is $10^{-21}$ cm$^3$ per nm$^3$, not $10^{-7}$.
4. **Planes from reciprocals.** Intercept $\infty$ gives index 0; intercept $\tfrac12$ gives 2.
5. **$[hkl]\perp(hkl)$ only in cubic crystals.**
6. **Iron transformation temperatures** are 912 and 1394 deg C in textbooks; reviewers quote 910 and 1390.[^fe-temps]
7. **"Beta iron"** names nonmagnetic $\alpha$-iron (BCC), so it never denotes a separate lattice.
8. **Hydrogen bonds are secondary bonds**, about ten times weaker than primary bonds.
9. **Ionic bonds are not 100 % ionic.** MgO is about 73 % ionic and SiC about 11 %.
10. **Diffractometer angle is $2\theta$.** Bragg's law uses $\theta$.
11. **HCP uses four indices**: $(hkil)$ with $i=-(h+k)$; direction conversion needs thirds.
12. **FCC (111) versus BCC (110)** are the close-packed planes, FCC (110) and BCC (111) have lower planar density.
13. **APF versus density.** Equal APF (FCC and HCP, 0.74) does not mean equal density; density depends on atomic mass.
14. **A tabulated lattice parameter is for the pure element at room temperature**; carbon in $\gamma$-iron enlarges $a$.

---

## Appendix C. Source index

Sources are the named standard texts, cited by chapter (chapter numbers follow recent editions and shift between them). The cloud copy did not hold the books, so **page numbers were not checked**; no page is cited. The chapters and tables named below are those a reader should open.

| Source | Chapter or table | Pack section |
|---|---|---|
| Callister and Rethwisch | ch. 2 Atomic structure and interatomic bonding; Table 2.3 bonding energies and melting points | 1 to 4 |
| Callister and Rethwisch | ch. 3 Structures of metals and ceramics (unit cells, APF, density, Miller indices, linear and planar density, XRD) | 5, 6, 8 to 10 |
| Callister and Rethwisch | ch. 12 ceramic structures (radius ratio, AX structures, density formula) | 7 |
| Callister and Rethwisch | mechanical-properties and thermal-properties chapters (modulus, expansion tables) | 3 |
| Askeland | ch. 2 and 3 atomic structure, bonding, crystal geometry | 1 to 10 |
| Smith and Hashemi | ch. 2 and 3 | 1 to 10 |
| Faires | materials chapter (qualitative properties) | 8 |

Quantities used in the worked examples (electronegativities, ionic radii, atomic radii, lattice parameters, bond energies, handbook modulus and expansion values) are quoted as rounded handbook values from memory of those texts; none was checked against a printed table. Every calculated result was recomputed in Python.

[^fe-temps]: Callister, Askeland and ASM data give the $\alpha\to\gamma$ and $\gamma\to\delta$ equilibrium temperatures of pure iron as 912 and 1394 deg C. Philippine reviewer question sets (for example items stating "stable below about 910 deg C" and "stable above 1390 deg C") round these to 910 and 1390. Both describe the same transformations; in a numerical or diagram question use whichever figure the item states.
[^nine-atoms]: A unit cell "that contains nine atoms" is keyed as body-centered cubic in the question sets. The BCC cell shows nine atom positions (eight corners and the center), but by the sharing rule of section 6.1 it holds $8\times\tfrac18+1=2$ atoms. The key is right for the picture-counting reading, which is the only reading under which the question has an answer.
