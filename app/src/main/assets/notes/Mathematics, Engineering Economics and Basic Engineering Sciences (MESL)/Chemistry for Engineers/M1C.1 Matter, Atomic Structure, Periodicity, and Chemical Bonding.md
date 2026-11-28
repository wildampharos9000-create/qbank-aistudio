---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Atomic structure & elements"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 17 Chemistry (book pp. 477-482, 487-488, 505-509)"
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.1)"
tags:
  - Chemistry
  - Atomic-structure-and-elements
  - Periodicity
  - Chemical-bonding
  - VSEPR
---

# Matter, Atomic Structure, Periodicity, and Chemical Bonding

> [!abstract] Overview
> - **Section 1** classifies matter into pure substances and mixtures, contrasts physical versus chemical and intensive versus extensive properties, and states the four classical conservation and combination laws.
> - **Section 2** covers subatomic particles, nuclear versus atomic length scales, isotopes, atomic weight versus mass number, Standard Model fermions, ionization, and the transition from Bohr orbits to quantum orbitals.
> - **Section 3** builds electron configurations from the four quantum numbers, Pauli exclusion, Aufbau ordering, and Hund's rule, then connects them to periodic families and periodic trends.
> - **Section 4** develops ionic, covalent, coordinate covalent, and metallic bonding alongside Lewis structures, formal charge, and VSEPR molecular geometry.
> - **Section 5** covers $sp/sp^2/sp^3$ hybridization, $\sigma$ and $\pi$ bonding, molecular orbitals, dipole symmetry, constitutional isomers, intermolecular forces, and surface attractions.
> - **Section 6** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Chapter 17: Chemistry (book pp. 477–482, 487–488, 505–509); Chemistry for Engineers Curriculum Spine (MESL Roadmap Section 10.1).

**How to read this pack.** Sections 1 and 3 are primarily conceptual and classification-heavy, while Sections 2, 4, and 5 pair structural models with quantitative worked examples. Work through Examples 1–7 step by step before attempting the self-checks in Section 6, and use the 3-Minute Solving Guide to drill rapid board recognition.

**Assumed background.** Basic algebra, scientific notation, and SI unit prefixes from [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Chemistry for Engineers/M1C.0 Course Overview|Chemistry for Engineers]]. Stoichiometry, mole calculations, chemical equations, gas laws, and solution concentrations continue in [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]].

---

## 1. Matter, properties, and conservation laws

Chemistry is the branch of science that investigates the composition, structure, properties, and transformations of matter *(Capote & Mandawe p. 477)*. Engineering practice divides the discipline into five principal branches *(Capote & Mandawe p. 477)*:

- **Organic chemistry:** study of carbon-containing compounds (hydrocarbons, polymers, fuels, lubricants, and synthetic organics).
- **Inorganic chemistry:** study of all non-organic compounds (metals, minerals, salts, ceramics, and industrial acids and bases).
- **Physical chemistry:** study of the thermodynamic, kinetic, and quantum-mechanical laws governing chemical systems.
- **Analytical chemistry:** qualitative identification and quantitative measurement of chemical composition.
- **Biochemistry:** study of chemical processes inside living organisms and biological waste systems.

> [!info] Matter
> **Matter** is anything that occupies space (has volume) and possesses mass (inertia). All ordinary matter is built from discrete chemical units called atoms.
>
> *(Capote & Mandawe p. 477)*

> [!tip] Quick fact
> Chemistry treats **mass** (quantity of matter, invariant with location) and **weight** (gravitational force $W = mg$) as distinct properties; a sample has the same mass on Earth and in orbit, whereas its weight changes with $g$. *(Capote & Mandawe p. 477)*

### 1.1 Properties and changes of matter

Properties used to identify and analyze a material are grouped along two independent axes: dependence on sample size, and whether chemical identity changes during observation *(Capote & Mandawe pp. 477–478)*.

> [!warning] Terminology Flag: Intrinsic/Extrinsic vs. Intensive/Extensive
> Capote & Mandawe (pp. 477–478) classify size-independent properties as **intrinsic** and size-dependent properties as **extrinsic**. Modern chemistry and engineering thermodynamics use **intensive** (independent of amount: temperature, pressure, density, boiling point) and **extensive** (proportional to amount: mass, volume, weight, total enthalpy). Both pairs appear on Philippine board exams; treat *intrinsic = intensive* and *extrinsic = extensive*[^intrinsic-intensive].

| Classification Axis | Category | Definition | Engineering Examples |
|---|---|---|---|
| **Sample size** | **Intensive** (*Capote: intrinsic*) | Independent of mass or sample dimensions | Temperature ($T$), pressure ($P$), density ($\rho$), boiling point, color |
| **Sample size** | **Extensive** (*Capote: extrinsic*) | Directly proportional to sample quantity | Mass ($m$), volume ($V$), weight ($W$), total internal energy ($U$) |
| **Identity change** | **Physical property / change** | Observed or altered without changing chemical composition | Melting, boiling, density, hardness, thermal conductivity, crushing |
| **Identity change** | **Chemical property / change** | Describes or produces conversion into one or more new substances | Combustion, rusting (oxidation), acid corrosion, neutralization |
| **Heat direction** | **Exothermic change** | Releases energy to the surroundings ($\Delta H < 0$) | Fuel combustion, condensation, hydration of cement |
| **Heat direction** | **Endothermic change** | Absorbs energy from the surroundings ($\Delta H > 0$) | Melting ice, vaporization, thermal decomposition of $\text{CaCO}_3$ |

*(Capote & Mandawe pp. 477–478)*

### 1.2 Pure Substances versus Mixtures

Every sample of matter is either a **pure substance** or a **mixture**, distinguished by compositional uniformity, fixed phase-change temperatures, and the method required to separate its components *(Capote & Mandawe pp. 478–479)*.

![[chem-1-01-matter-classification.png|520]]
*Classification of matter into pure substances (elements and compounds) and mixtures (homogeneous and heterogeneous), redrawn and expanded from Capote & Mandawe (p. 479).*

> [!info] Pure substance
> A **pure substance** is matter with a fixed, invariant chemical composition and sharp, reproducible physical constants such as boiling point and melting point at a given pressure. Pure water boils at $100.0\ ^\circ\text{C}$ at $1\text{ atm}$ regardless of sample size.
>
> *(Capote & Mandawe pp. 478–479)*

Pure substances divide into two classes *(Capote & Mandawe pp. 478–479)*:

1. **Elements:** substances composed of only one kind of atom (all atoms sharing the same atomic number $Z$), which cannot be broken down into simpler substances by chemical reactions. Elements divide broadly into **metals** (lustrous, ductile, malleable, high electrical and thermal conductivity, lose electrons readily to act as reducing agents), **nonmetals** (poor conductors, brittle solids or gases at ambient conditions, gain or share electrons to act as oxidizing agents), and **metalloids** (semimetals such as $\text{B, Si, Ge, As, Sb, Te}$ with intermediate electrical properties).
2. **Compounds:** pure substances formed when two or more elements combine chemically in a definite, fixed mass and mole ratio. Physical filtration or distillation cannot break compounds into elements; only chemical or electrochemical reactions can decompose them.

> [!info] Mixture
> A **mixture** is a physical blend of two or more pure substances in variable proportions, where each component retains its own chemical identity and the blend exhibits no single sharp boiling or melting point. Mixtures can be separated by physical methods (filtration, distillation, decantation, chromatography).
>
> *(Capote & Mandawe p. 479)*

Mixtures divide into two classes *(Capote & Mandawe p. 479)*:

- **Homogeneous mixture (solution):** uniform composition and properties throughout a single phase down to the molecular or ionic level ($< 1\text{ nm}$), such as aqueous $\text{NaCl}$ brine, dry air, or brass alloy.
- **Heterogeneous mixture:** non-uniform composition with visibly or microscopically distinct phases, such as sand in water or a **suspension** in which solid solute particles suspended in a liquid are larger than molecules ($> 1\ \mu\text{m}$) and settle under gravity on standing.

> [!tip] Quick fact
> **Alloys** (steel, brass, bronze) are homogeneous solid mixtures (solid solutions) or multiphase metallic mixtures, not chemical compounds; their composition can be varied continuously across engineering grades. *(Curriculum Spine 10.1)*

### 1.3 Classical conservation and combination laws

Four empirical laws establish the mass and energy accounting behind every chemical equation *(Capote & Mandawe p. 480)*:

1. **Law of Conservation of Mass (Lavoisier):** In any ordinary chemical reaction, total mass is neither created nor destroyed; the combined mass of all reactants equals the combined mass of all products.
2. **Law of Conservation of Energy:** Energy is neither created nor destroyed in a chemical or physical process, only converted between forms (such as chemical potential energy into thermal energy).
3. **Law of Definite Composition (Law of Constant Proportions, Proust):** A given pure chemical compound always contains the exact same elements in the exact same mass proportions, regardless of source or preparation method. Pure $\text{H}_2\text{O}$ is always $11.19\%$ hydrogen and $88.81\%$ oxygen by mass.
4. **Law of Multiple Proportions (Dalton):** When two elements $A$ and $B$ form more than one distinct compound, the masses of $B$ that combine with a fixed mass of $A$ stand in a ratio of small whole numbers. For example, $12\text{ g}$ of carbon combines with $16\text{ g}$ of oxygen in carbon monoxide ($\text{CO}$) and with $32\text{ g}$ of oxygen in carbon dioxide ($\text{CO}_2$), which yields a mass ratio of $16:32 = 1:2$.

---

## 2. Atomic structure, subatomic particles, and isotopes

### 2.1 Atoms, molecules, ions, and electrodes

> [!info] Atom and Molecule
> An **atom** is the smallest chemically indivisible particle of an element that can enter into a chemical reaction. A **molecule** is the smallest electrically neutral particle of a compound (or diatomic element such as $\text{O}_2$) that retains the chemical properties of that substance in the free state.
>
> *(Capote & Mandawe p. 480)*

An **ion** is an atom or covalently bonded group of atoms carrying a net electric charge caused by the loss or gain of one or more electrons. Losing electrons yields a positively charged **cation** (for example, $\text{Na}^+, \text{Fe}^{3+}$), whereas gaining electrons yields a negatively charged **anion** (for example, $\text{Cl}^-, \text{SO}_4^{2-}$). **Ionization** occurs when a substance is heated to high temperature, exposed to ionizing radiation, or placed in an intense electric field strong enough to strip electrons from neutral atoms *(Curriculum Spine 10.1)*.

> [!warning] Authority Flag: Anode and Cathode Polarity
> Capote & Mandawe (p. 480) define the **anode** as the positive electrode and the **cathode** as the negative electrode. That polarity applies only to **electrolytic cells** driven by an external power supply. In **galvanic (voltaic) cells** that generate electricity spontaneously, the anode is negative and the cathode is positive. The universal definition across all electrochemical cells is chemical: **oxidation always occurs at the anode, and reduction always occurs at the cathode**[^anode-cathode].

### 2.2 Subatomic particles, scale, and elementary fermions

Every ordinary atom consists of a dense central **nucleus** containing positively charged **protons** ($p^+$) and electrically neutral **neutrons** ($n^0$), surrounded by negatively charged **electrons** ($e^-$) occupying the surrounding space *(Capote & Mandawe p. 481)*.

![[chem-1-02-atom-nucleus-scale.png|520]]
*Atomic versus nuclear scale, subatomic particles, 12 Standard Model fermions, and Bohr orbits contrasted with quantum mechanical orbitals. (Capote & Mandawe p. 481; Curriculum Spine 10.1).*

| Particle | Symbol | Relative Charge | Charge ($\text{C}$) | Mass ($\text{amu}$ or $\text{u}$) | Mass ($\text{kg}$) | Constituent Structure |
|---|---|---|---|---|---|---|
| **Electron** | $e^-$ | $-1$ | $-1.602 \times 10^{-19}$ | $0.0005486$ ($\approx 0.00055$)[^arnu-typo] | $9.109 \times 10^{-31}$ | Fundamental lepton |
| **Proton** | $p^+$[^proton-symbol] | $+1$ | $+1.602 \times 10^{-19}$ | $1.0073$ | $1.673 \times 10^{-27}$ | Composite hadron ($uud$ quarks) |
| **Neutron** | $n^0$ | $0$ | $0$ | $1.0087$ | $1.675 \times 10^{-27}$ | Composite hadron ($udd$ quarks) |

*(Capote & Mandawe p. 481, corrected for `amu` unit typo; CODATA 2018 values)*

> [!tip] Quick fact
> An atom has a typical diameter of $1\text{–}5\ \text{\AA}$ ($1\text{–}5 \times 10^{-10}\text{ m}$), whereas its nucleus measures roughly $10^{-5}\ \text{\AA}$ ($10^{-15}\text{ m} = 1\text{ fm}$). Nearly $99.95\%$ of an atom's mass sits in a core about $100{,}000$ times smaller in diameter than the atom itself. *(Capote & Mandawe p. 481)*

In modern particle physics (the Standard Model), protons and neutrons are not elementary; each nucleon is built from three **quarks**, whereas electrons belong to the **lepton** family. Matter consists of **12 true elementary fermions**: **6 quarks** (up, down, charm, strange, top, bottom) and **6 leptons** (electron, muon, tau, and their three corresponding neutrinos $\nu_e, \nu_\mu, \nu_\tau$).

### 2.3 Atomic number, mass number, isotopes, and atomic weight

> [!info] Atomic Number ($Z$) and Mass Number ($A$)
> - **Atomic number ($Z$):** the number of protons in the nucleus of an atom. In a neutral atom, $Z$ also equals the number of orbital electrons. $Z$ uniquely defines the chemical element.
> - **Mass number ($A$):** the total integer count of nucleons (protons plus neutrons) in a specific nucleus:
> $$A = Z + N$$
> where $N$ is the neutron number. Nuclide notation writes ${}^A_Z\text{X}^q$, where $q$ is the net ionic charge.
>
> *(Capote & Mandawe p. 481)*

> [!warning] Conflict Flag: Mass Number vs. Atomic Weight
> Capote & Mandawe (p. 481) label $A$ as `"MASS NUMBER OR ATOMIC WEIGHT"`. Strictly, **mass number ($A$)** is an exact dimensionless integer for a single nuclide (for instance, $A = 12$ for $^{12}\text{C}$ and $A = 13$ for $^{13}\text{C}$). **Atomic weight** (standard atomic mass) is the **natural-abundance weighted average** of all stable isotopes of an element on the carbon-12 scale ($1\text{ amu} = \frac{1}{12}\text{ mass of a }^{12}\text{C}\text{ atom} = 1.66054 \times 10^{-27}\text{ kg}$). That isotopic averaging is why periodic-table atomic weights (such as $\text{Cl} = 35.45\text{ amu}$ or $\text{C} = 12.011\text{ amu}$) are **non-integers**[^mass-number-conflation].

> [!info] Isotopes
> **Isotopes** are atoms of the same element (identical atomic number $Z$ and nearly identical chemical behavior) that contain different numbers of neutrons $N$ and therefore have different mass numbers $A$ and atomic masses. For example, natural hydrogen consists of protium ($^1_1\text{H}$), deuterium ($^2_1\text{H}$), and trace tritium ($^3_1\text{H}$).
>
> *(Curriculum Spine 10.1)*

The average **atomic weight** ($AW$) of an element with $k$ naturally occurring isotopes of masses $m_i$ and fractional abundances $f_i$ ($\sum f_i = 1$) is:

$$AW = \sum_{i=1}^{k} f_i m_i$$

For molecules and ionic compounds, **molecular weight** ($MW$, for covalent molecules such as $\text{CO}$ or $\text{C}_2\text{H}_5\text{OH}$) and **formula weight** ($FW$, for any formula unit including ionic lattices such as $\text{NaCl}$ or $\text{Ca(NO}_3)_2$) equal the sum of the atomic weights of all atoms in the formula *(Capote & Mandawe pp. 481–482)*.

> [!example] Worked Example 1. Subatomic Particle Counts in Ions (Board-Format Example)
> Determine the number of protons ($p^+$), neutrons ($n^0$), and electrons ($e^-$) in (a) an iron(III) ion ${}^{56}_{26}\text{Fe}^{3+}$ and (b) a chloride ion ${}^{35}_{17}\text{Cl}^-$.
>
> **Basis:** Standard nuclide notation ${}^A_Z\text{X}^q$, where $A = Z + N$ and $q = Z - n_{e^-}$.
>
> **Step 1: Analyze ${}^{56}_{26}\text{Fe}^{3+}$ ($Z = 26$, $A = 56$, $q = +3$).**
> $$p^+ = Z = 26$$
> $$n^0 = A - Z = 56 - 26 = 30$$
> $$e^- = Z - q = 26 - (+3) = 23$$
>
> **Step 2: Analyze ${}^{35}_{17}\text{Cl}^-$ ($Z = 17$, $A = 35$, $q = -1$).**
> $$p^+ = Z = 17$$
> $$n^0 = A - Z = 35 - 17 = 18$$
> $$e^- = Z - q = 17 - (-1) = 18$$
>
> > [!success] Answer
> > (a) ${}^{56}_{26}\text{Fe}^{3+}$ contains **$26\ p^+$, $30\ n^0$, and $23\ e^-$**.
> > (b) ${}^{35}_{17}\text{Cl}^-$ contains **$17\ p^+$, $18\ n^0$, and $18\ e^-$**.

> [!example] Worked Example 2. Mass of a Single Hydrogen Atom (Board-Format Example)
> Using the board-standard atomic weight of hydrogen ($1\text{ g/mol}$) and Avogadro's constant ($N_A = 6.022 \times 10^{23}\text{ atoms/mol}$), compute the mass of a single hydrogen atom in grams, and compare it against the exact atomic weight $1.008\text{ g/mol}$ and the proton-to-electron mass ratio.
>
> **Basis:** 1 mole of atoms contains $N_A$ atoms and has a mass in grams numerically equal to the atomic weight in $\text{amu}$ *(Capote & Mandawe pp. 481–482)*.
>
> **Step 1: Mass using the rounded board value $M_{\text{H}} = 1.0\text{ g/mol}$.**
> $$m_{\text{H}} = \frac{M_{\text{H}}}{N_A}$$
> $$m_{\text{H}} = \frac{1.0\ \text{g/mol}}{6.022 \times 10^{23}\ \text{atoms/mol}} = 1.6605 \times 10^{-24}\ \text{g/atom}$$
>
> **Step 2: Check with exact atomic weight $M_{\text{H}} = 1.00794\text{ g/mol}$ and proton-electron ratio.**
> $$m_{\text{H, exact}} = \frac{1.00794\ \text{g/mol}}{6.02214 \times 10^{23}\ \text{atoms/mol}} = 1.6737 \times 10^{-24}\ \text{g/atom}$$
> $$\frac{m_p}{m_e} = \frac{1.0073\ \text{amu}}{0.0005486\ \text{amu}} = 1836$$
>
> > [!success] Answer
> > Using the rounded atomic weight $1\text{ g/mol}$, one hydrogen atom has a mass of **$1.66 \times 10^{-24}\ \text{g/atom}$** (exact isotopic average: $1.67 \times 10^{-24}\ \text{g/atom}$), with the proton accounting for $1836$ times the electron's mass.

> [!example] Worked Example 3. Isotopic Average Atomic Weight and Abundance (Board-Format Example)
> (a) Naturally occurring chlorine consists of $75.77\%$ $^{35}\text{Cl}$ ($34.9689\text{ amu}$) and $24.23\%$ $^{37}\text{Cl}$ ($36.9659\text{ amu}$). Calculate the atomic weight of chlorine.
> (b) Copper has a standard atomic weight of $63.546\text{ amu}$ and two stable isotopes: $^{63}\text{Cu}$ ($62.9296\text{ amu}$) and $^{65}\text{Cu}$ ($64.9278\text{ amu}$). Find the percent natural abundance of each isotope.
>
> **Basis:** $AW = \sum f_i m_i$ with $\sum f_i = 1$.
>
> **Step 1: Compute weighted average atomic weight of chlorine.**
> $$AW_{\text{Cl}} = (0.7577)(34.9689\ \text{amu}) + (0.2423)(36.9659\ \text{amu})$$
> $$AW_{\text{Cl}} = 26.4959\ \text{amu} + 8.9568\ \text{amu} = 35.4528\ \text{amu}$$
>
> **Step 2: Solve for fractional abundance $f_{63}$ of $^{63}\text{Cu}$ ($f_{65} = 1 - f_{63}$).**
> $$63.546\ \text{amu} = f_{63}(62.9296\ \text{amu}) + (1 - f_{63})(64.9278\ \text{amu})$$
> $$f_{63} = \frac{63.546 - 64.9278}{62.9296 - 64.9278} = \frac{-1.3818}{-1.9982} = 0.69152$$
> $$f_{65} = 1 - 0.69152 = 0.30848$$
>
> > [!success] Answer
> > (a) The atomic weight of chlorine is **$35.45\ \text{amu}$**.
> > (b) Copper consists of **$69.15\%$ $^{63}\text{Cu}$** and **$30.85\%$ $^{65}\text{Cu}$**.

### 2.4 Bohr Postulates versus the Quantum Mechanical Model

In 1913, Niels Bohr explained the discrete emission line spectrum of hydrogen using three postulates *(Curriculum Spine 10.1)*:

1. **Quantized stationary orbits:** An electron moves around the proton only in discrete circular orbits whose angular momentum is an integer multiple of $\hbar = h/(2\pi)$, i.e., $L = m_e v r = n\hbar$ ($n = 1, 2, 3, \dots$).
2. **Radiation-free stationary states:** While remaining in a stationary orbit, the electron does not radiate electromagnetic energy despite centripetal acceleration.
3. **Quantum transitions:** Radiation is emitted or absorbed only when an electron jumps between orbits of energies $E_i$ and $E_f$, which releases or absorbs a photon of energy $\Delta E = h\nu = |E_i - E_f|$.

Bohr's model predicts hydrogen's spectral lines accurately, but it fails for multi-electron atoms, cannot explain chemical bonding geometry, and contradicts the **Heisenberg uncertainty principle** ($\Delta x\,\Delta p \ge \hbar/2$), which prohibits simultaneous exact knowledge of an electron's path and momentum. The modern **Schrödinger quantum mechanical model** treats the electron as a matter wave ($\lambda = h/p$) described by a wavefunction $\psi$; $|\psi|^2$ gives the 3D probability density of finding the electron inside a region of space called an **orbital** *(Curriculum Spine 10.1)*.

> [!tip] Quick fact
> Light waves do **not** exist in Bohr's theory as a classical postulate of electron stability; rather, discrete photon emission occurs only during transitions $\Delta E = h\nu$ between stationary states. *(Curriculum Spine 10.1)*

---

## 3. Quantum numbers, electron configurations, and periodicity

### 3.1 The four quantum numbers and orbital capacity

Each electron in an atom is uniquely addressed by four quantum numbers $(n, l, m_l, m_s)$ arising from the Schrödinger equation and electron spin *(Curriculum Spine 10.1)*:

| Symbol | Name | Allowed Values | Physical Meaning |
|---|---|---|---|
| $n$ | **Principal** | $1, 2, 3, 4, \dots$ | Main energy shell and average radial distance from nucleus |
| $l$ | **Azimuthal (angular momentum)** | $0, 1, 2, \dots, n-1$ | Subshell shape: $0 = s$, $1 = p$, $2 = d$, $3 = f$ |
| $m_l$ | **Magnetic** | $-l, \dots, 0, \dots, +l$ | 3D orbital orientation; gives $2l + 1$ orbitals per subshell |
| $m_s$ | **Spin** | $+\frac{1}{2}$ or $-\frac{1}{2}$ | Intrinsic electron spin orientation ($\uparrow$ or $\downarrow$) |

Counting orbitals and electrons per subshell and shell follows directly from these limits:
- **$s$ subshell ($l=0$):** $2(0)+1 = 1$ orbital $\implies$ max $2$ electrons.
- **$p$ subshell ($l=1$):** $2(1)+1 = 3$ orbitals $\implies$ max $6$ electrons.
- **$d$ subshell ($l=2$):** $2(2)+1 = 5$ orbitals $\implies$ max $10$ electrons.
- **$f$ subshell ($l=3$):** $2(3)+1 = 7$ orbitals $\implies$ max $14$ electrons.
- **Full shell $n$:** $\sum_{l=0}^{n-1}(2l+1) = n^2$ orbitals $\implies$ max **$2n^2$ electrons**.

### 3.2 Pauli exclusion, Aufbau ordering, and Hund's rule

Three rules govern ground-state electron configurations *(Curriculum Spine 10.1)*:

1. **Pauli Exclusion Principle:** No two electrons in the same atom can have the identical set of all four quantum numbers $(n, l, m_l, m_s)$. Because $m_s$ takes only two values ($+\frac{1}{2}$ and $-\frac{1}{2}$), **every orbital can hold a maximum of two electrons** (with opposite spins)[^orbital-trap].
2. **Aufbau Principle:** Electrons populate orbitals from lowest energy to highest energy according to the Madelung $(n + l)$ rule (lower $n+l$ fills first; at equal $n+l$, lower $n$ fills first):
   $$1s < 2s < 2p < 3s < 3p < 4s < 3d < 4p < 5s < 4d < 5p < 6s < 4f < 5d < 6p$$
   Two well-known board exceptions occur in the $3d$ block because half-filled ($d^5$) and completely filled ($d^{10}$) subshells gain extra exchange stability: $\text{Cr}$ ($Z=24$) is $[\text{Ar}]\,4s^1\,3d^5$ rather than $4s^2\,3d^4$, and $\text{Cu}$ ($Z=29$) is $[\text{Ar}]\,4s^1\,3d^{10}$ rather than $4s^2\,3d^9$.
3. **Hund's Rule:** Within degenerate orbitals of the same subshell (such as the three $2p$ orbitals), electrons occupy separate orbitals singly with parallel spins before any orbital receives a second electron. This arrangement minimizes electron-electron repulsion.

> [!info] Valence Electrons
> **Valence electrons** are the outer-shell electrons (highest principal quantum number $n$ for main-group elements, plus unfilled $d$ electrons for transition metals) that participate in chemical bonding and govern group reactivity.
>
> *(Curriculum Spine 10.1)*

> [!example] Worked Example 4. Quantum Numbers and Electron Configurations (Board-Format Example)
> (a) Determine whether each quantum number set $(n, l, m_l, m_s)$ is valid, and explain why if invalid: (i) $(3, 2, -2, +\frac{1}{2})$ and (ii) $(2, 2, 0, -\frac{1}{2})$.
> (b) How many total orbitals and electrons can the $n = 3$ shell hold?
> (c) Write the ground-state electron configuration and count the unpaired electrons in $\text{Fe}$ ($Z=26$) and the $\text{Fe}^{3+}$ cation.
>
> **Basis:** $0 \le l \le n-1$, $-l \le m_l \le +l$, $m_s = \pm\frac{1}{2}$; Aufbau order with $4s$ emptying before $3d$ upon ionization.
>
> **Step 1: Check quantum number validity.**
> - Set (i) $(3, 2, -2, +\frac{1}{2})$: $n=3 \implies l \in \{0,1,2\}$ (valid); $l=2 \implies m_l \in \{-2,-1,0,1,2\}$ (valid); $m_s = +\frac{1}{2}$ (valid). Describes a $3d$ electron.
> - Set (ii) $(2, 2, 0, -\frac{1}{2})$: $n=2 \implies l_{\max} = n - 1 = 1$, so $l = 2$ is **invalid** (there is no $2d$ subshell).
>
> **Step 2: Count orbitals and electrons in shell $n = 3$.**
> $$\text{Orbitals} = n^2 = 3^2 = 9\quad (\text{one }3s + \text{three }3p + \text{five }3d)$$
> $$\text{Max electrons} = 2n^2 = 2(3^2) = 18$$
>
> **Step 3: Configure $\text{Fe}$ ($26\ e^-$) and $\text{Fe}^{3+}$ ($23\ e^-$).**
> $$\text{Fe: } 1s^2\,2s^2\,2p^6\,3s^2\,3p^6\,4s^2\,3d^6 = [\text{Ar}]\,4s^2\,3d^6$$
> By Hund's rule across five $3d$ orbitals, six $d$-electrons occupy $[\uparrow\downarrow][\uparrow][\uparrow][\uparrow][\uparrow] \implies 4\text{ unpaired }e^-$.
> Removing $3$ electrons takes the outermost $4s^2$ electrons first, then one $3d$ electron:
> $$\text{Fe}^{3+}\text{: } [\text{Ar}]\,3d^5\quad \longrightarrow \quad [\uparrow][\uparrow][\uparrow][\uparrow][\uparrow] \implies 5\text{ unpaired }e^-$$
>
> > [!success] Answer
> > (a) (i) **Valid** ($3d$ orbital); (ii) **Invalid** ($l$ cannot equal $n$).
> > (b) **$9$ orbitals** and **$18$ electrons**.
> > (c) $\text{Fe}$: **$[\text{Ar}]\,4s^2\,3d^6$** ($4$ unpaired $e^-$); $\text{Fe}^{3+}$: **$[\text{Ar}]\,3d^5$** ($5$ unpaired $e^-$).

### 3.3 Periodic table families and Capote groupings

The periodic table organizes the **118 currently recognized elements** (94 naturally occurring and 24 synthetic up to $Z = 118$) by increasing atomic number $Z$, placing elements with matching valence electron configurations into vertical groups *(Capote & Mandawe pp. 477, 505–509)*[^elem-106].

![[chem-1-03-periodic-trends.png|520]]
*Periodic table blocks, Capote & Mandawe families, hydrogen placement flag, lanthanide contraction, and directional periodic trends. (Capote & Mandawe pp. 505–509; Curriculum Spine 10.1).*

| Group / Block | Capote Family Name | Representative Elements | Valence Config & Key Behavior |
|---|---|---|---|
| **Group IA** | **Alkali Metals** | $\text{Li, Na, K, Rb, Cs, Fr}$ *(excl. $\text{H}$)* | $ns^1$; soft, highly reactive metals, unstable in pure elemental form in air/water, form $+1$ cations *(p. 505)* |
| **Group IIA** | **Alkaline Earth Metals** | $\text{Be, Mg, Ca, Sr, Ba, Ra}$ | $ns^2$; reactive metals, form $+2$ cations *(p. 505)* |
| **Group VA** | **Nitrogen Family** *(Pnictogens)* | $\text{N, P, As, Sb, Bi}$[^capote-typos] | $ns^2\,np^3$; transition from nonmetal ($\text{N, P}$) to metalloid to metal ($\text{Bi}$) *(p. 505)* |
| **Group VIA** | **Chalcogens** | $\text{O, S, Se, Te, Po}$ | $ns^2\,np^4$; form $-2$ anions ($\text{O}^{2-}, \text{S}^{2-}$) with metals *(p. 506)* |
| **Group VIIA** | **Halogens** | $\text{F, Cl, Br, I, At}$[^capote-typos] | $ns^2\,np^5$; reactive nonmetals ("salt formers"), form $-1$ halides and diatomic molecules ($\text{F}_2, \text{Cl}_2, \text{Br}_2, \text{I}_2$) *(p. 506)* |
| **Group VIIIA** | **Noble (Inert) Gases** | $\text{He, Ne, Ar, Kr, Xe, Rn}$ | $1s^2$ ($\text{He}$) or $ns^2\,np^6$; closed valence shell, minimal chemical reactivity *(p. 506)* |
| **$d$-block** | **Transition Metals** | Families A–G: $\text{Sc, Ti, V, Cr, Mn, Fe, Co, Ni, Rh, Pt}$[^capote-typos] | Partially filled $d$ orbitals; multiple oxidation states, colored ions, alloys *(pp. 508–509)* |
| **Neighbors** | **Post-transition & Metalloids** | $\text{Cu, Zn, Al, Ga, In, Tl, Ge, Sn, Pb}$[^capote-typos] | Filled $d^{10}$ subshells beneath $s/p$ valence shells *(p. 509)* |
| **$4f$-block** | **Lanthanide Series** | $\text{La}$ ($Z=57$) through $\text{Lu}$ ($Z=71$) | Inner $4f$ filling beneath $6s^2$; properties change very gradually across the series |

*(Capote & Mandawe pp. 505–509)*

> [!warning] Authority Flag: Hydrogen Placement in Group IA
> Capote & Mandawe (p. 505) list Hydrogen ($\text{H}$) under Group IA (Alkali Metals). Although hydrogen has a $1s^1$ configuration, **hydrogen is a nonmetal gas, not an alkali metal**, and its high ionization energy ($1312\text{ kJ/mol}$) and ability to form both $\text{H}^+$ and covalent/hydride bonds separate it chemically from $\text{Li–Fr}$[^h-placement].

> [!tip] Quick fact
> Gradations in chemical and physical properties from one element to the next are **least pronounced in the lanthanide series** ($4f$ block), because each added electron enters an inner $4f$ subshell while the outer $6s^2$ valence electrons remain unchanged. Poor $4f$ shielding produces steady **lanthanide contraction** across the row. *(Curriculum Spine 10.1)*

### 3.4 Periodic trends

Four major periodic properties follow directly from two competing effects: **effective nuclear charge ($Z_{\text{eff}}$)** pulling valence electrons inward (increasing left-to-right across a period) and **principal shell number ($n$)** pushing valence electrons outward (increasing top-to-bottom down a group).

1. **Atomic radius:** **Increases down a group** (new shells added) and **decreases left-to-right across a period** (higher $Z_{\text{eff}}$ pulls the same shell closer). Cations are smaller than their parent neutral atoms; anions are larger.
2. **First ionization energy ($IE_1$):** Minimum energy required to remove one mole of electrons from gaseous atoms, $\text{X}(g) \to \text{X}^+(g) + e^-$. Generally **increases up and to the right** (peak at $\text{He}$), with small dips at Group IIIA ($ns^2 np^1$, easier to remove the lone $p$ electron) and Group VIA ($ns^2 np^4$, electron-pair repulsion in the doubly occupied $p$ orbital).
3. **Electron affinity ($EA$):** Energy change when a gaseous atom gains an electron, $\text{X}(g) + e^- \to \text{X}^-(g)$. Generally becomes **more exothermic (more negative) up and to the right**, peaking at the halogens ($\text{Cl}$ has the most negative $EA$, slightly exceeding $\text{F}$ because $\text{F}$'s compact $2p$ shell increases repulsion).
4. **Electronegativity ($\chi$):** Dimensionless tendency of a bonded atom to attract shared electrons toward itself (Pauling scale). **Increases up and to the right**, and reaches its maximum at fluorine ($\chi_{\text{F}} = 3.98$) and minimum at francium/cesium ($\chi \approx 0.79$). Noble gases are normally omitted because they rarely form covalent bonds.
5. **Metallic versus nonmetallic character:** **Increases down and to the left** (low $IE$, strong reducing agents) and decreases up and to the right toward reactive oxidizing nonmetals ($\text{F, O, Cl}$).

---

## 4. Chemical bonding, Lewis structures, and VSEPR geometry

Atoms form chemical bonds to lower their total potential energy, typically attaining a filled valence shell (an **octet** of 8 valence electrons for second-period elements, or a duet of 2 for $\text{H}$ and $\text{He}$). Primary chemical bonds fall into three classes: **ionic**, **covalent**, and **metallic** *(Capote & Mandawe pp. 487–488)*[^bond-types].

### 4.1 Ionic (electrovalent), covalent, and metallic bonds

> [!info] Ionic (Electrovalent) Bond
> An **ionic bond** is the strong non-directional electrostatic attraction between oppositely charged ions formed by complete electron transfer from a metal of low ionization energy to a nonmetal of high electron affinity (typically $\Delta\chi \gtrsim 1.7\text{–}2.0$, such as $\text{NaCl}$ or $\text{SrF}_2$).
>
> *(Capote & Mandawe p. 487)*

In an ionic crystal, ions settle at an **equilibrium interionic spacing $r_0$** where long-range Coulombic attraction balances short-range Pauli electron-cloud repulsion (Born–Landé potential):

$$U(r) = -\frac{k_e N_A M |Z_+ Z_-| e^2}{r} + \frac{B}{r^n}$$

At equilibrium ($\mathrm{d}U/\mathrm{d}r = 0$), the equilibrium spacing $r_0$ and lattice strength depend on the **ionic charges ($Z_+, Z_-$), ionic radii (electron shell size), and crystal packing geometry (Madelung constant $M$)**—and **never on atomic weight**, because neutrons add mass without changing electrostatic forces.

> [!info] Covalent and Coordinate Covalent Bonds
> A **covalent bond** forms when two atoms share one or more pairs of valence electrons (typically $\Delta\chi < 1.7$, as between nonmetals and in diatomic gases $\text{H}_2, \text{N}_2, \text{O}_2, \text{F}_2, \text{Cl}_2$).
> - **Single bond:** 1 shared electron pair ($2\ e^-$), e.g., $\text{H-H}$, $\text{Cl-Cl}$.
> - **Double bond:** 2 shared electron pairs ($4\ e^-$), e.g., $\text{O=O}$, $\text{O=C=O}$.
> - **Triple bond:** 3 shared electron pairs ($6\ e^-$), e.g., $\text{N}\equiv\text{N}$, $\text{H-C}\equiv\text{C-H}$.
> - **Coordinate (dative) covalent bond:** a covalent bond in which **both** shared electrons originate from the same donor atom (Lewis base), such as $\text{NH}_3 + \text{H}^+ \to \text{NH}_4^+$ or $\text{H}_3\text{O}^+$. Once formed, it is indistinguishable from other covalent bonds in the ion.
>
> *(Capote & Mandawe pp. 487–488)*

> [!info] Metallic Bond
> A **metallic bond** binds metal atoms together via a delocalized "sea" of mobile valence electrons shared across the entire lattice of positive metal ion cores. This delocalization explains metals' high electrical and thermal conductivity, ductility, and malleability (ion planes can slide without shattering like ionic crystals).
>
> *(Curriculum Spine 10.1)*

> [!tip] Quick fact
> Common elemental gases that exist in the free state as diatomic molecules ($\text{H}_2, \text{N}_2, \text{O}_2, \text{F}_2, \text{Cl}_2$) are held together by **covalent bonds** (specifically nonpolar covalent bonds). *(Curriculum Spine 10.1)*

> [!example] Worked Example 5. Ionic Equilibrium Spacing and Lattice Attraction (Board-Format Example)
> Compare the electrostatic attraction force and relative lattice-energy scaling between an ion pair in $\text{NaCl}$ ($Z_+ = +1, Z_- = -1, r_0 = 0.282\text{ nm}$) and an ion pair in $\text{MgO}$ ($Z_+ = +2, Z_- = -2, r_0 = 0.210\text{ nm}$). Both crystals adopt the same rock-salt ($M = 1.748$) geometry.
>
> **Basis:** Coulomb's law $F = k_e |Z_+ Z_-| e^2 / r_0^2$ with $k_e = 8.988 \times 10^9\ \text{N}\cdot\text{m}^2/\text{C}^2$ and $e = 1.602 \times 10^{-19}\ \text{C}$; lattice energy scales as $|Z_+ Z_-|/r_0$.
>
> **Step 1: Compute the point-charge Coulombic attraction force at equilibrium spacing $r_0$.**
> $$F_{\text{NaCl}} = \frac{(8.988 \times 10^9\ \text{N}\cdot\text{m}^2/\text{C}^2)(1)(1)(1.602 \times 10^{-19}\ \text{C})^2}{(0.282 \times 10^{-9}\ \text{m})^2} = 2.90 \times 10^{-9}\ \text{N}$$
> $$F_{\text{MgO}} = \frac{(8.988 \times 10^9\ \text{N}\cdot\text{m}^2/\text{C}^2)(2)(2)(1.602 \times 10^{-19}\ \text{C})^2}{(0.210 \times 10^{-9}\ \text{m})^2} = 2.09 \times 10^{-8}\ \text{N}$$
> $$\frac{F_{\text{MgO}}}{F_{\text{NaCl}}} = \frac{2.09 \times 10^{-8}}{2.90 \times 10^{-9}} = 7.21$$
>
> **Step 2: Compare lattice energy scaling $|Z_+ Z_-|/r_0$ (same Madelung constant $M$).**
> $$\frac{U_{\text{MgO}}}{U_{\text{NaCl}}} \approx \frac{|(+2)(-2)| / 0.210\ \text{nm}}{|(+1)(-1)| / 0.282\ \text{nm}} = \frac{4 \times 0.282}{1 \times 0.210} = 5.37$$
>
> > [!success] Answer
> > $\text{MgO}$ experiences **$7.21\times$ stronger** pairwise Coulombic force and roughly **$5.37\times$ higher** lattice energy than $\text{NaCl}$ (explaining why $\text{MgO}$ melts at $2852\ ^\circ\text{C}$ vs. $801\ ^\circ\text{C}$ for $\text{NaCl}$).

### 4.2 Lewis structures, formal charge, and octet exceptions

To construct a valid **Lewis dot structure** for any molecule or polyatomic ion:
1. Sum total valence electrons (add $1$ per negative charge; subtract $1$ per positive charge).
2. Place the least electronegative non-hydrogen atom in the center and connect outer atoms with single bonds ($2\ e^-$ each).
3. Complete octets on outer atoms first (duet on $\text{H}$), then place remaining electrons on the central atom as lone pairs.
4. If the central atom lacks an octet, convert lone pairs from outer atoms into double or triple bonds.
5. Verify **formal charge ($FC$)** on every atom, favoring structures with minimal $|FC|$ and negative $FC$ on the more electronegative atom:

$$FC = V - N_{\text{nonbonding}} - \frac{1}{2}N_{\text{bonding}}$$

where $V$ is the group valence electron count, $N_{\text{nonbonding}}$ is unshared lone-pair electrons, and $N_{\text{bonding}}$ is shared bonding electrons. Three standard exceptions to the octet rule exist: **incomplete octets** ($\text{BeCl}_2$ with $4\ e^-$, $\text{BF}_3$ with $6\ e^-$), **odd-electron radicals** ($\text{NO}$ with $11$ valence $e^-$), and **expanded octets** on Period $3+$ central atoms using $3d$ availability ($\text{PCl}_5$ with $10\ e^-$, $\text{SF}_6$ with $12\ e^-$).

### 4.3 VSEPR Electron-Domain and Molecular Geometry

**Valence Shell Electron Pair Repulsion (VSEPR)** theory predicts 3D molecular shape by minimizing electrostatic repulsion among all **electron domains** (each single, double, or triple bond counts as **one** bonding domain, plus each lone pair counts as one nonbonding domain) around the central atom. Because lone pairs occupy a wider angular volume than bonding pairs ($\text{LP–LP} > \text{LP–BP} > \text{BP–BP}$ repulsion), lone pairs compress adjacent bond angles below the ideal electron-domain angle *(Curriculum Spine 10.1)*.

![[chem-1-04-vsepr-geometries.png|520]]
*Core VSEPR electron-domain and molecular geometries showing ideal and lone-pair-compressed bond angles. (Curriculum Spine 10.1).*

| Total Domains | Bonding Pairs | Lone Pairs | Electron-Domain Geometry | Molecular Geometry | Ideal / Typical Bond Angle | Examples |
|---|---|---|---|---|---|---|
| **2** | 2 | 0 | Linear | **Linear** | $180^\circ$ | $\text{CO}_2$, $\text{BeCl}_2$, $\text{C}_2\text{H}_2$ |
| **3** | 3 | 0 | Trigonal planar | **Trigonal planar** | $120^\circ$ | $\text{BF}_3$, $\text{CO}_3^{2-}$, $\text{C}_2\text{H}_4$ |
| **3** | 2 | 1 | Trigonal planar | **Bent** | $< 120^\circ$ ($\sim 119^\circ$) | $\text{SO}_2$, $\text{O}_3$ |
| **4** | 4 | 0 | Tetrahedral | **Tetrahedral** | $109.5^\circ$ | $\text{CH}_4$, $\text{CCl}_4$, $\text{NH}_4^+$ |
| **4** | 3 | 1 | Tetrahedral | **Trigonal pyramidal** | $\sim 107^\circ$ | $\text{NH}_3$, $\text{PCl}_3$, $\text{H}_3\text{O}^+$ |
| **4** | 2 | 2 | Tetrahedral | **Bent** | $\sim 104.5^\circ$ | $\text{H}_2\text{O}$, $\text{H}_2\text{S}$ |
| **5** | 5 | 0 | Trigonal bipyramidal | **Trigonal bipyramidal** | $90^\circ\text{ (ax)},\ 120^\circ\text{ (eq)}$ | $\text{PCl}_5$ |
| **6** | 6 | 0 | Octahedral | **Octahedral** | $90^\circ$ | $\text{SF}_6$ |

> [!tip] Quick fact
> Methane ($\text{CH}_4$) has a **tetrahedral** molecular geometry with $109.5^\circ$ bond angles, **not** square planar ($90^\circ$). Ammonia ($\text{NH}_3$) also has 4 electron domains, but one lone pair gives it a **trigonal pyramidal** shape ($\sim 107^\circ$). *(Curriculum Spine 10.1)*

> [!example] Worked Example 6. Formal Charge, VSEPR Shape, and Polarity (Board-Format Example)
> For $\text{CO}_2$, $\text{NH}_3$, and $\text{H}_2\text{O}$, determine the formal charges on all atoms, the electron-domain and molecular geometries, the approximate bond angles, and whether each molecule has a net dipole moment. Given Pauling electronegativities: $\chi_{\text{H}} = 2.20$, $\chi_{\text{C}} = 2.55$, $\chi_{\text{N}} = 3.04$, $\chi_{\text{O}} = 3.44$.
>
> **Basis:** $FC = V - N_{\text{nb}} - \frac{1}{2}N_{\text{b}}$; molecular polarity requires both polar bonds ($\Delta\chi > 0.4$) and non-canceling geometry.
>
> **Step 1: $\text{CO}_2$ ($4 + 2(6) = 16$ valence $e^-$; structure $\ddot{\text{O}}=\text{C}=\ddot{\text{O}}$).**
> $$FC_{\text{C}} = 4 - 0 - \tfrac{1}{2}(8) = 0, \qquad FC_{\text{O}} = 6 - 4 - \tfrac{1}{2}(4) = 0$$
> $$\Delta\chi_{\text{C=O}} = |3.44 - 2.55| = 0.89\quad (\text{polar bonds})$$
> C has 2 bonding domains, 0 lone pairs $\implies$ **linear ($180^\circ$)**; opposing equal dipoles cancel ($\mu_{\text{net}} = 0$) $\implies$ **nonpolar molecule**.
>
> **Step 2: $\text{NH}_3$ ($5 + 3(1) = 8$ valence $e^-$; 3 N–H bonds + 1 lone pair on N).**
> $$FC_{\text{N}} = 5 - 2 - \tfrac{1}{2}(6) = 0, \qquad FC_{\text{H}} = 1 - 0 - \tfrac{1}{2}(2) = 0$$
> $$\Delta\chi_{\text{N–H}} = |3.04 - 2.20| = 0.84\quad (\text{polar bonds})$$
> N has 4 domains (3 BP, 1 LP) $\implies$ tetrahedral electron geometry, **trigonal pyramidal ($\sim 107^\circ$)** molecular geometry; dipoles sum toward N $\implies$ **polar molecule**.
>
> **Step 3: $\text{H}_2\text{O}$ ($6 + 2(1) = 8$ valence $e^-$; 2 O–H bonds + 2 lone pairs on O).**
> $$FC_{\text{O}} = 6 - 4 - \tfrac{1}{2}(4) = 0, \qquad FC_{\text{H}} = 1 - 0 - \tfrac{1}{2}(2) = 0$$
> $$\Delta\chi_{\text{O–H}} = |3.44 - 2.20| = 1.24\quad (\text{polar bonds})$$
> O has 4 domains (2 BP, 2 LP) $\implies$ tetrahedral electron geometry, **bent ($\sim 104.5^\circ$)** molecular geometry; dipoles reinforce toward O $\implies$ **polar molecule** ($\mu_{\text{net}} = 1.85\text{ D}$).
>
> > [!success] Answer
> > All three molecules have $FC = 0$ on every atom. $\text{CO}_2$ is **linear ($180^\circ$) and nonpolar**; $\text{NH}_3$ is **trigonal pyramidal ($\sim 107^\circ$) and polar**; $\text{H}_2\text{O}$ is **bent ($\sim 104.5^\circ$) and strongly polar**.

---

## 5. Hybridization, polarity, molecular orbitals, and intermolecular forces

### 5.1 Hybridization, $\sigma$ vs. $\pi$ bonds, and molecular orbitals

Atomic $s$ and $p$ orbitals on a central atom mix mathematically to form **hybrid orbitals** aligned along the VSEPR electron-domain directions *(Curriculum Spine 10.1)*:

- **$sp$ hybridization** (1 $s$ + 1 $p$ $\to$ two $sp$ orbitals at $180^\circ$, leaving two unhybridized $p$ orbitals): matches **2 electron domains** (linear, e.g., $\text{CO}_2$, $\text{C}_2\text{H}_2$).
- **$sp^2$ hybridization** (1 $s$ + 2 $p$ $\to$ three $sp^2$ orbitals at $120^\circ$, leaving one unhybridized $p$ orbital): matches **3 electron domains** (trigonal planar, e.g., $\text{BF}_3$, $\text{C}_2\text{H}_4$).
- **$sp^3$ hybridization** (1 $s$ + 3 $p$ $\to$ four $sp^3$ orbitals at $109.5^\circ$): matches **4 electron domains** (tetrahedral, e.g., $\text{CH}_4$, $\text{NH}_3$, $\text{H}_2\text{O}$).

Two distinct orbital overlap symmetries appear in covalent bonds:
- **Sigma ($\sigma$) bond:** head-on overlap along the internuclear axis with cylindrical symmetry, which allows free bond rotation. Every single covalent bond is $1\sigma$.
- **Pi ($\pi$) bond:** side-by-side overlap of parallel unhybridized $p$ orbitals above and below the internuclear axis, which creates a nodal plane and **prevents free rotation**. A double bond consists of **$1\sigma + 1\pi$**; a triple bond consists of **$1\sigma + 2\pi$**.

> [!info] Molecular Orbitals (MO Theory)
> When two atomic orbitals combine across a molecule, they form a lower-energy **bonding molecular orbital** ($\sigma$ or $\pi$, high electron density between nuclei) and a higher-energy **antibonding molecular orbital** ($\sigma^*$ or $\pi^*$, nodal plane between nuclei) *(Capote & Mandawe p. 488)*. Bond stability is measured by **bond order**:
> $$\text{Bond order} = \frac{n_{\text{bonding}} - n_{\text{antibonding}}}{2}$$
> For $\text{He}_2$, $\text{BO} = (2-2)/2 = 0$ (unstable); for $\text{O}_2$, $\text{BO} = 2$ with two unpaired electrons in $\pi^*$ orbitals, which explains why liquid oxygen is paramagnetic.
>
> *(Capote & Mandawe p. 488; Curriculum Spine 10.1)*

### 5.2 Bond polarity, molecular dipoles, and constitutional isomers

Electronegativity difference ($\Delta\chi$) classifies individual bonds along a continuous spectrum *(Capote & Mandawe p. 488)*:
- **Nonpolar covalent bond** ($\Delta\chi < 0.4$): equal or nearly equal electron sharing (e.g., $\text{H}_2, \text{N}_2, \text{C-H}$ with $\Delta\chi = 0.35$).
- **Polar covalent bond** ($0.4 \le \Delta\chi \le 1.7$): unequal sharing where electrons spend more time near the more electronegative atom ($\delta^-$) than the other ($\delta^+$) (e.g., $\text{H-Cl}, \text{O-H}$).
- **Ionic bond** ($\Delta\chi > 1.7\text{–}2.0$): near-complete transfer to discrete ions (e.g., $\text{NaCl}$ with $\Delta\chi = 2.23$).

A molecule is **polar** only when its individual bond dipoles have a nonzero vector sum ($\mu_{\text{net}} \ne 0$). Highly symmetric geometries ($\text{CO}_2$ linear, $\text{BF}_3$ trigonal planar, $\text{CCl}_4$ tetrahedral) cancel identical bond dipoles completely and produce **nonpolar molecules** despite polar bonds.

![[chem-1-05-intermolecular-forces.png|520]]
*Left: bond polarity cancellation in linear CO2 versus net dipole in bent H2O, with hybridization summary. Right: intermolecular force energy hierarchy and cohesion, adhesion, and adsorption at a surface.*

> [!info] Isomers (Constitutional / Structural)
> **Isomers** are distinct chemical compounds that share the exact same molecular formula (composition) but differ in the connectivity or spatial arrangement of their atoms. For example, $\text{C}_2\text{H}_6\text{O}$ represents both ethanol ($\text{CH}_3\text{CH}_2\text{OH}$, liquid boiling at $78.4\ ^\circ\text{C}$) and dimethyl ether ($\text{CH}_3\text{OCH}_3$, gas boiling at $-24.0\ ^\circ\text{C}$).
>
> *(Curriculum Spine 10.1)*

### 5.3 Intermolecular forces and surface attractions

Whereas covalent and ionic bonds bind atoms *within* a molecule or crystal ($150\text{–}1000+\text{ kJ/mol}$), **intermolecular forces (IMFs)**—often grouped broadly as **Van der Waals forces** in older board phrasing—are much weaker secondary attractions *between* separate molecules ($0.05\text{–}40\text{ kJ/mol}$) that control boiling point, vapor pressure, viscosity, and solubility *(Curriculum Spine 10.1)*:

1. **Ion–dipole forces** ($\sim 40\text{–}600\text{ kJ/mol}$): attraction between an ion and a polar solvent molecule (e.g., hydration of $\text{Na}^+$ and $\text{Cl}^-$ in water).
2. **Hydrogen bonding** ($\sim 10\text{–}40\text{ kJ/mol}$): strong dipole–dipole interaction occurring specifically when hydrogen is covalently bonded to highly electronegative **$\text{F}$, $\text{O}$, or $\text{N}$** and interacts with a lone pair on a neighboring $\text{F}$, $\text{O}$, or $\text{N}$ atom (responsible for water's anomalously high $100\ ^\circ\text{C}$ boiling point).
3. **Dipole–dipole forces** ($\sim 5\text{–}25\text{ kJ/mol}$): electrostatic alignment between permanent molecular dipoles in polar compounds (e.g., $\text{HCl}$, $\text{CH}_3\text{OCH}_3$).
4. **London dispersion forces** ($\sim 0.05\text{–}40\text{ kJ/mol}$): temporary induced-dipole attractions present in **all** atoms and molecules (and the *only* IMF in nonpolar molecules such as $\text{CH}_4$, $\text{CO}_2$, and noble gases). Dispersion strength increases with total electron count, **molar mass**, and surface area (explaining why $\text{C}_1\text{–C}_4$ alkanes are gases, $\text{C}_5\text{–C}_{15}$ are volatile liquids, and $\text{C}_{16}\text{–C}_{26}$ are heavy oils at ambient conditions).

Three surface-attraction terms frequently tested on engineering exams distinguish where the attraction acts *(Curriculum Spine 10.1)*:
- **Cohesion:** intermolecular attraction between **like** molecules (e.g., water molecules holding together in a droplet).
- **Adhesion:** molecular attraction between layers of **unlike** matter (e.g., water wetting glass).
- **Adsorption:** physical adhesion of gas, vapor, or dissolved molecules onto the **surface** of a solid without chemical reaction (e.g., activated carbon removing odors; distinct from *absorption*, where molecules penetrate into the bulk volume).

> [!example] Worked Example 7. Ranking Boiling Points Using IMFs and Isomers (Board-Format Example)
> Rank the following five substances in order of **increasing normal boiling point**, identifying the strongest attractive force that must be overcome to vaporize or melt each: $\text{CH}_4$ ($16.0\text{ g/mol}$), dimethyl ether $\text{CH}_3\text{OCH}_3$ ($46.07\text{ g/mol}$), ethanol $\text{C}_2\text{H}_5\text{OH}$ ($46.07\text{ g/mol}$), $\text{H}_2\text{O}$ ($18.0\text{ g/mol}$), and $\text{NaCl}$ ($58.44\text{ g/mol}$).
>
> **Basis:** Normal boiling point rises with the strength of intermolecular (or interionic) attractions.
>
> **Step 1: Classify each compound's dominant attraction.**
> - $\text{CH}_4$: nonpolar tetrahedral molecule $\implies$ **London dispersion only** ($-161.5\ ^\circ\text{C}$).
> - $\text{CH}_3\text{OCH}_3$: polar $\text{C–O–C}$ bent linkage, no $\text{O–H}$ bond $\implies$ **dipole–dipole** + dispersion ($-24.0\ ^\circ\text{C}$).
> - $\text{C}_2\text{H}_5\text{OH}$ (isomer of $\text{CH}_3\text{OCH}_3$ at identical $46.07\text{ g/mol}$): has one $\text{O–H}$ group $\implies$ **hydrogen bonding** ($78.4\ ^\circ\text{C}$).
> - $\text{H}_2\text{O}$: two $\text{O–H}$ bonds and two O lone pairs form a dense 3D **hydrogen-bonding network** ($100.0\ ^\circ\text{C}$).
> - $\text{NaCl}$: 3D **ionic lattice** (primary electrostatic bonds, not weak IMFs; boils at $1465\ ^\circ\text{C}$).
>
> > [!success] Answer
> > Increasing boiling point: **$\text{CH}_4 < \text{CH}_3\text{OCH}_3 < \text{C}_2\text{H}_5\text{OH} < \text{H}_2\text{O} < \text{NaCl}$**. Even at identical molar mass ($46.07\text{ g/mol}$), ethanol boils over $100\ ^\circ\text{C}$ higher than its isomer dimethyl ether because of hydrogen bonding.

---

## 6. Self-checks

> [!question]- 1. Why are density and boiling point called intensive (Capote: intrinsic) properties, whereas mass and volume are extensive (extrinsic)?
> > [!success]- Answer
> > Dividing a homogeneous sample in half halves both its mass and its volume (extensive), so their ratio $\rho = m/V$ and the boiling temperature remain unchanged (intensive).

> [!question]- 2. A nuclide of uranium is written ${}^{235}_{92}\text{U}$. Give its number of protons, neutrons, and electrons, and explain why the periodic table lists uranium's atomic weight as $238.03\text{ amu}$ rather than an integer.
> > [!success]- Answer
> > ${}^{235}_{92}\text{U}$ has $92$ protons, $235 - 92 = 143$ neutrons, and $92$ electrons (neutral atom). The periodic table entry $238.03\text{ amu}$ is the abundance-weighted average of natural uranium isotopes (predominantly $^{238}\text{U}$ at $\sim 99.27\%$ and $^{235}\text{U}$ at $\sim 0.72\%$) rather than a single nuclide mass number.

> [!question]- 3. Is the statement *"Each orbital can contain one electron"* true or false? Explain using the Pauli Exclusion Principle.
> > [!success]- Answer
> > **False.** By the Pauli Exclusion Principle, two electrons can occupy the same orbital $(n, l, m_l)$ provided they have opposite spins ($m_s = +\frac{1}{2}$ and $-\frac{1}{2}$); thus each orbital holds a maximum of **two** electrons.

> [!question]- 4. Why does changing the atomic weight of an isotope not alter the equilibrium interionic distance $r_0$ in an ionic crystal?
> > [!success]- Answer
> > Equilibrium spacing $r_0$ balances electrostatic Coulomb attraction against short-range electron-cloud repulsion, which depend on **ionic charge, ionic radius, and crystal geometry**, independent of nuclear neutron count or atomic weight.

> [!question]- 5. Both $\text{CO}_2$ and $\text{H}_2\text{O}$ have two polar bonds to oxygen ($\Delta\chi > 0.8$). Why is $\text{CO}_2$ nonpolar while $\text{H}_2\text{O}$ has a strong dipole moment?
> > [!success]- Answer
> > $\text{CO}_2$ has 2 electron domains on carbon ($sp$, linear $180^\circ$), so its two equal $\text{C=O}$ bond dipoles point in opposite directions and cancel to $\mu_{\text{net}} = 0$. $\text{H}_2\text{O}$ has 4 domains on oxygen ($sp^3$, bent $104.5^\circ$ due to 2 lone pairs), so its two $\text{O–H}$ dipoles add constructively.

> [!question]- 6. Which element group shows the smallest step-by-step property change from one atomic number to the next: Alkali Metals, Halogens, or the Lanthanide Series? Why?
> > [!success]- Answer
> > **The Lanthanide Series ($4f$ block).** Added electrons enter the buried inner $4f$ subshell while the outer $6s^2$ valence shell stays essentially unchanged across all 14 elements.

> [!question]- 7. Distinguish **adsorption** from **adhesion** and **cohesion** in one sentence each.
> > [!success]- Answer
> > **Cohesion** is attraction between like molecules (water-to-water); **adhesion** is attraction between layers of unlike substances (water-to-glass); **adsorption** is physical sticking of gas or solute molecules onto a solid surface without chemical reaction.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Nuclide Counting & Single-Atom / Isotopic Mass
- **Spot it:** Gives ${}^A_Z\text{X}^q$, asks for $p^+, n^0, e^-$, isotopic average atomic weight, or mass of one atom from gram-atomic weight.
- **3-Minute Steps:**
  1. Read $p^+ = Z$, $n^0 = A - Z$, and $e^- = Z - q$ (watch sign of $q$: subtract $+q$, add $|{-q}|$).
  2. For single-atom mass: $m_{\text{atom}} = AW / N_A$ with $N_A = 6.022 \times 10^{23}\ \text{mol}^{-1}$.
  3. For two-isotope atomic weight: $AW = f_1 m_1 + (1 - f_1)m_2$; solve linearly for $f_1$.
- **Traps & conventions:** Capote p. 481 calls $A$ "Mass Number or Atomic Weight"—remember $A$ is an integer for one isotope whereas periodic-table atomic weight is an isotopic average; electron mass is $0.000549\text{ amu}$ (not `0.00055 arnu`).
- **Sanity check:** $m_{\text{atom}}$ for light elements is always $\sim 10^{-24}\text{ to }10^{-22}\text{ g}$; $e^-$ is smaller than $Z$ for cations and larger than $Z$ for anions.

### Pattern 2: Quantum Numbers & Electron Configuration
- **Spot it:** Asks which $(n, l, m_l, m_s)$ tuple is invalid, max electrons in a shell/orbital, or valence/unpaired electrons of an atom or transition-metal ion.
- **3-Minute Steps:**
  1. Check boundaries in strict order: $n \ge 1 \to 0 \le l \le n-1 \to -l \le m_l \le +l \to m_s = \pm\frac{1}{2}$.
  2. Max orbitals in shell $n$ is $n^2$; max electrons is $2n^2$ ($2$ per orbital).
  3. Fill via $1s\,2s\,2p\,3s\,3p\,4s\,3d$; for transition-metal cations ($\text{Fe}^{3+}$), remove $4s$ electrons *before* $3d$.
- **Traps & conventions:** Reject "each orbital holds 1 electron" (max is 2); watch $\text{Cr}$ ($4s^1 3d^5$) and $\text{Cu}$ ($4s^1 3d^{10}$); never remove $3d$ before $4s$ when forming cations.
- **Sanity check:** Sum of superscripts in neutral configuration must equal $Z$.

### Pattern 3: Periodic Trends & Capote Family Identification
- **Spot it:** Ranks radius, ionization energy, electronegativity, or asks for the family name/exception (alkali, alkaline earth, halogens, noble gases, lanthanides).
- **3-Minute Steps:**
  1. Locate elements by period ($n$) and group ($1\text{–}18$ or $\text{IA–VIIIA}$).
  2. Apply arrows: **Up & Right** increases $IE$, $EA$, $\chi$; **Down & Left** increases atomic radius and metallic character.
- **Traps & conventions:** $\text{H}$ sits above Group IA by electron count ($1s^1$) but is a nonmetal, not an alkali metal; noble gases are excluded from electronegativity maxima ($\text{F}$ is highest); lanthanides show the most gradual step-by-step property change.
- **Sanity check:** Cations are always smaller than their parent atom; anions are always larger.

### Pattern 4: VSEPR Geometry, Hybridization & Polarity
- **Spot it:** Gives a chemical formula ($\text{CH}_4, \text{NH}_3, \text{H}_2\text{O}, \text{CO}_2, \text{BF}_3, \text{SF}_6$) and asks for shape, bond angle, hybridization, or polarity.
- **3-Minute Steps:**
  1. Draw Lewis structure and count central **electron domains** (bonded atoms + lone pairs).
  2. Map domain count $\to$ electron geometry & hybridization ($2 \to \text{linear}/sp$, $3 \to \text{trigonal planar}/sp^2$, $4 \to \text{tetrahedral}/sp^3$, $5 \to \text{TBP}$, $6 \to \text{octahedral}$).
  3. Read molecular geometry from bonded atoms only; compress ideal angle by $\sim 2\text{–}2.5^\circ$ per lone pair.
  4. Check symmetry: identical outer atoms with zero lone pairs (or linear/square-planar symmetric lone pairs) cancel dipoles $\to$ **nonpolar**.
- **Traps & conventions:** Do not confuse **electron-domain geometry** (tetrahedral for $\text{NH}_3$ and $\text{H}_2\text{O}$) with **molecular geometry** (trigonal pyramidal for $\text{NH}_3$, bent for $\text{H}_2\text{O}$).
- **Sanity check:** Single bond = $1\sigma$, double = $1\sigma + 1\pi$, triple = $1\sigma + 2\pi$.

### Pattern 5: Intermolecular Forces & Boiling-Point Ranking
- **Spot it:** Asks which compound has the highest/lowest boiling point, identifies Van der Waals / H-bonding, or distinguishes isomers, cohesion, adhesion, and adsorption.
- **3-Minute Steps:**
  1. Check for ionic lattice first (highest melting/boiling point).
  2. Among molecular compounds, check **$\text{H}$ directly bonded to $\text{F, O, or N}$** (hydrogen bonding).
  3. Next check permanent dipole (dipole–dipole), then molar mass (London dispersion).
- **Traps & conventions:** Molecules with $\text{O}$ or $\text{N}$ but no $\text{H—O}$ or $\text{H—N}$ bond (e.g., $\text{CH}_3\text{OCH}_3$) have dipole–dipole forces, **not** pure-liquid hydrogen bonding.
- **Sanity check:** Between constitutional isomers of equal molar mass, the H-bonding isomer always boils substantially higher.

---

## Appendix A. Formula sheet

| Quantity / Rule | Formula / Relation | Symbols & Units |
|---|---|---|
| **Mass number** | $A = Z + N$ | $Z$ = protons, $N$ = neutrons (integer) |
| **Net ionic charge** | $q = Z - n_{e^-}$ | $n_{e^-}$ = electron count |
| **Average atomic weight** | $AW = \sum_{i=1}^k f_i m_i$ | $f_i$ = fractional abundance ($\sum f_i = 1$), $m_i$ in $\text{amu}$ |
| **Mass of one atom** | $m_{\text{atom}} = \dfrac{AW}{N_A}$ | $N_A = 6.02214 \times 10^{23}\ \text{mol}^{-1}$; $1\ \text{amu} = 1.66054 \times 10^{-27}\ \text{kg}$ |
| **Photon energy (Bohr)** | $\Delta E = h\nu = |E_i - E_f|$ | $h = 6.626 \times 10^{-34}\ \text{J}\cdot\text{s}$, $\nu$ in $\text{Hz}$ |
| **Shell orbital & $e^-$ capacity** | $N_{\text{orb}} = n^2,\quad N_{e^-,\max} = 2n^2$ | $n$ = principal quantum number ($1,2,3,\dots$) |
| **Subshell orbital count** | $N_{\text{orb, sub}} = 2l + 1$ | $l = 0, 1, \dots, n-1$ ($s, p, d, f$) |
| **Formal charge** | $FC = V - N_{\text{nb}} - \frac{1}{2}N_{\text{b}}$ | $V$ = valence $e^-$, $N_{\text{nb}}$ = lone-pair $e^-$, $N_{\text{b}}$ = shared $e^-$ |
| **MO bond order** | $\text{BO} = \frac{1}{2}(n_{\text{bonding}} - n_{\text{antibonding}})$ | Dimensionless ($\text{BO} > 0 \implies$ stable bond) |
| **Coulombic attraction** | $F = \dfrac{k_e |Z_+ Z_-| e^2}{r_0^2}$ | $k_e = 8.988 \times 10^9\ \text{N}\cdot\text{m}^2/\text{C}^2$, $e = 1.602 \times 10^{-19}\ \text{C}$, $r_0$ in $\text{m}$ |

---

## Appendix B. Board traps

1. **Intrinsic/extrinsic vs. intensive/extensive:** Capote uses *intrinsic* and *extrinsic*, whereas modern chemistry and thermodynamics use *intensive* and *extensive* for size-independent and size-dependent properties.
2. **Mass number vs. atomic weight:** Mass number ($A$) is an exact integer nucleon count for one isotope; periodic-table atomic weights are non-integers because they average natural isotopes.
3. **Capote `0.00055 arnu` typo:** The electron mass is $0.0005486\text{ amu}$ (atomic mass units), rather than `arnu`.
4. **Element count ($106$ vs. $118$):** Capote prints 106 known elements; IUPAC recognizes **118** confirmed elements (94 natural, 24 synthetic).
5. **Hydrogen in Group IA:** Hydrogen sits above Group IA due to its $1s^1$ electron, yet it is a **nonmetal gas** rather than an alkali metal.
6. **Anode/cathode sign flip:** Capote states anode = positive, cathode = negative, which holds only in electrolytic cells; universally, **anode = oxidation** and **cathode = reduction**.
7. **Orbital electron capacity:** Each orbital holds up to **2 electrons** (with opposite spins) rather than 1.
8. **Transition-metal ionization order:** When ionizing $d$-block metals (e.g., $\text{Fe} \to \text{Fe}^{3+}$), remove the outer **$4s$** electrons *before* $3d$ electrons.
9. **Ionic equilibrium spacing:** Equilibrium distance $r_0$ depends on ionic charge, ionic radius, and crystal geometry rather than atomic weight.
10. **Methane & ammonia shapes:** $\text{CH}_4$ is **tetrahedral** ($109.5^\circ$) rather than square planar; $\text{NH}_3$ is **trigonal pyramidal** ($\sim 107^\circ$) rather than trigonal planar.
11. **Polar bonds in a nonpolar molecule:** $\text{CO}_2$, $\text{BF}_3$, and $\text{CCl}_4$ have polar covalent bonds ($\Delta\chi > 0.4$) whose symmetric geometry cancels the net dipole moment to zero.
12. **Adsorption vs. absorption vs. adhesion:** **Adsorption** is physical sticking onto a solid *surface* without chemical reaction; **absorption** penetrates the bulk; **adhesion** is attraction between unlike layers; **cohesion** is attraction between like molecules.

---

## Appendix C. Source index

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Ch. 17: Chemistry

| Book Pages | Content on Pages | Pack Section |
|---|---|---|
| pp. 477–478 | Chemistry definition, 5 branches, matter, intrinsic vs. extrinsic, physical vs. chemical, exothermic vs. endothermic | Section 1.1, 1.2 |
| p. 479 | Pure substances (elements: metals/nonmetals; compounds), mixtures (homogeneous/heterogeneous), schematic diagram | Section 1.2, Fig. 1 |
| p. 480 | Conservation of Mass & Energy, Definite Composition, Multiple Proportions; atom, molecule, anode/cathode | Section 1.3, 2.1 |
| p. 481–482 | Subatomic particles ($e^-, p^+, n^0$), nuclear vs. atomic diameter, $Z$, $A$, formula & molecular weight, $\text{H}_2\text{O}$ | Section 2.2, 2.3, Ex. 2 |
| pp. 483–486 | Mole concept, Avogadro's number, percent concentration, molarity | *Deferred to Pack 2 (Stoichiometry & Solutions)* |
| pp. 487–488 | Chemical bonding: ionic/electrovalent, covalent, coordinate covalent, multiple bonds, polar/nonpolar, molecular orbitals | Section 4.1, 5.1, 5.2 |
| pp. 489–504 | Chemical formulas, balancing, reaction types, activity series, stoichiometry, limiting reactant, percent yield | *Deferred to Pack 2 (Equations & Stoichiometry)* |
| pp. 505–506 | Groups IA, IIA, VA, VIA, VIIA, VIIIA; start of hydrocarbon series (alkanes $\text{C}_n\text{H}_{2n+2}$) | Section 3.3 *(hydrocarbons in Pack 3)* |
| pp. 507–509 | Alkanes/alkenes/alkynes/aromatics *(Pack 3)*; Transition metals Families A–G and neighbor metals | Section 3.3 |

### Chemistry for Engineers Curriculum Spine (MESL Roadmap Section 10.1)

| Roadmap Item | Topics Covered | Pack Section |
|---|---|---|
| 10.1 (Part 1) | Atomic structure, isotopes, Standard Model 12 fermions, ionization, Bohr vs. quantum model | Section 2.2–2.4, Ex. 1–3 |
| 10.1 (Part 2) | Quantum numbers $(n, l, m_l, m_s)$, Pauli/Aufbau/Hund, electron configurations, periodicity & trends | Section 3.1–3.4, Ex. 4 |
| 10.1 (Part 3) | Ionic, covalent, metallic bonds, ionic spacing, Lewis/FC, VSEPR, hybridization, $\sigma/\pi$, polarity, isomers, IMFs, surface forces | Section 4.1–5.3, Ex. 5–7 |

[^intrinsic-intensive]: Capote & Mandawe (pp. 477–478) use **intrinsic** and **extrinsic** for size-independent and size-dependent properties. Standard international chemistry and engineering thermodynamics texts (IUPAC, Cengel & Boles) use **intensive** and **extensive**; both pairs are treated identically on board exams.
[^anode-cathode]: Capote & Mandawe (p. 480) state that the anode is positive and the cathode is negative, which holds only for electrolytic cells. In galvanic cells, the anode is negative and the cathode is positive; universally, **oxidation occurs at the anode and reduction occurs at the cathode**.
[^arnu-typo]: Capote & Mandawe (p. 481) print the electron mass as `0.00055 arnu`, a typographical error for `amu` (exact CODATA value: $0.00054858\text{ u}$).
[^proton-symbol]: Capote & Mandawe (p. 481) write the proton symbol as `$e^+$ or $p^+$`. Modern notation reserves $e^+$ exclusively for the positron and writes $p^+$ or ${}^1_1\text{H}^+$ for the proton.
[^mass-number-conflation]: Capote & Mandawe (p. 481) head the mass-number paragraph `"MASS NUMBER OR ATOMIC WEIGHT"`. Mass number ($A = Z + N$) is an integer count for a single isotope, whereas atomic weight is the abundance-weighted isotopic average in $\text{amu}$ (hence non-integer on the periodic table).
[^orbital-trap]: Watch for the classic board distractor claiming *"each orbital can contain one electron"*: by the Pauli Exclusion Principle, each orbital accommodates up to **two** electrons with opposite spins ($m_s = +\frac{1}{2}, -\frac{1}{2}$).
[^elem-106]: Capote & Mandawe (p. 477) print `106 different kinds of atoms (elements) known`. As of IUPAC 2016, **118** elements are confirmed (94 naturally occurring and 24 synthetic up to Oganesson, $Z=118$).
[^capote-typos]: Capote & Mandawe (pp. 505–509) print four minor element-spelling/symbol typos: `Phosphorous` (for **Phosphorus**, $\text{P}$), `Flourine` (for **Fluorine**, $\text{F}$), `Rodium` (for **Rhodium**, $\text{Rh}$), and `Indium, Tn` (for **Indium, $\text{In}$**).
[^h-placement]: Capote & Mandawe (p. 505) list Hydrogen under Group IA (Alkali Metals). Although hydrogen has a $1s^1$ valence electron, it is a nonmetal gas rather than an alkali metal.
[^bond-types]: Note that **nuclear bonds** (strong nuclear forces binding protons and neutrons inside the nucleus) are not chemical bonds; chemical bonding involves only valence electrons.
