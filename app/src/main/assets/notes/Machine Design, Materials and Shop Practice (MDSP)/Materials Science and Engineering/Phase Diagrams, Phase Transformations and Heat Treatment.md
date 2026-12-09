---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Materials Science and Engineering
topic: "Heat treatment"
subtopic:
  - "Structures & phase transformations"
  - "Annealing & normalizing"
  - "Hardening & quenching"
  - "Tempering & case hardening"
concepts:
  - Phases, solubility limit, Gibbs phase rule, lever rule, coring
  - Isomorphous and eutectic systems, invariant reactions
  - Iron-iron carbide diagram, ferrite, austenite, cementite, pearlite, ledeburite, hypoeutectoid and hypereutectoid steel
  - Nucleation and growth, Avrami equation
  - TTT and CCT diagrams, pearlite, bainite, martensite, tempered martensite, spheroidite
  - Annealing, normalizing, hardening, quenching, tempering, martempering, austempering
  - Hardenability and the Jominy end-quench test
  - Carburizing, nitriding, cyaniding, carbonitriding, flame and induction hardening
  - Precipitation (age) hardening, maraging
sources:
  - "Callister and Rethwisch, Materials Science and Engineering: An Introduction, chapters on Phase Diagrams and on Phase Transformations in Metals"
  - "Askeland, The Science and Engineering of Materials, chapters on Phase Diagrams, Dispersion Strengthening and Eutectic, Heat Treatment of Steels and Cast Irons"
  - "Smith and Hashemi, Foundations of Materials Science and Engineering, chapters on Equilibrium Phase Diagrams and Solid-State Heat Treatment"
  - "Faires, Design of Machine Elements, materials chapter"
  - "ASM Handbook, Heat Treating (Volume 4), for process temperatures"
status: unread
board-subject: MD
tags:
  - phase-diagrams
  - iron-carbon
  - heat-treatment
  - ttt
  - hardenability
semester: 3rd Year - 2nd Semester
needs:
  - "[[Imperfections and Diffusion in Solids]]"
  - "[[Mechanical Properties, Dislocations and Strengthening]]"
---

# Phase Diagrams, Phase Transformations and Heat Treatment

> [!abstract] Overview
> - **Sections 1 to 3:** phases and the Gibbs phase rule, the isomorphous (Cu-Ni) and eutectic (Pb-Sn) diagrams, the lever rule, coring, and the invariant reactions.
> - **Section 4:** the iron-iron carbide diagram: its phases, its three invariant reactions, the critical-temperature names, the slow-cooled microstructures and the phase fractions of steels and cast irons.
> - **Section 5:** how a phase change starts and proceeds: nucleation, growth and the Avrami equation.
> - **Section 6:** the TTT and CCT diagrams and every product of austenite: coarse and fine pearlite, bainite, martensite, tempered martensite, spheroidite.
> - **Section 7:** industrial heat treatment: the annealing family, normalizing, hardening and quenching media, tempering, martempering and austempering.
> - **Sections 8 to 10:** hardenability and the Jominy test, surface hardening (carburizing, nitriding, cyaniding, carbonitriding, flame, induction) and precipitation hardening.
> - **Worked examples:** thirteen, every number recomputed in Python. The **Board-Exam Solving Guide** gives the recognition tables (which process, which structure, which temperature) and the calculation patterns.

**Sources.** Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, chapters on phase diagrams and phase transformations, cited *(Callister, Phase Diagrams)* and *(Callister, Transformations)*. Askeland, *The Science and Engineering of Materials*, cited *(Askeland, Phase Diagrams)* and *(Askeland, Heat Treatment)*. Smith and Hashemi, *Foundations of Materials Science and Engineering*, cited *(Smith and Hashemi)* by chapter title. Faires, *Design of Machine Elements*, materials chapter, cited *(Faires, Materials)* for the Philippine-board definitions of the heat-treatment terms. *ASM Handbook*, Volume 4, cited *(ASM, Heat Treating)* for process temperatures. Chapter numbers and page numbers vary with edition and are not given. Worked examples are board-style problems built on the relations of the section they sit in; the diagram coordinates are the commonly printed values and differ in the last digit between books (Appendix B).

**How to read this pack.** Sections 1 to 4 are the equilibrium half: read a diagram, apply the lever rule, name the structure. Sections 5 and 6 are the kinetic half: a diagram says what is stable, a TTT diagram says what actually forms in a given time. Sections 7 to 10 are the industrial processes, each tied back to a diagram. The board asks this topic mostly as **identification**: a one-line definition and a process name, a structure name and the cooling that makes it, a temperature range. Those are collected as tables, and the Solving Guide at the end turns them into a trigger-to-answer list. The calculations are four: **lever rule on a two-phase field**, **phase and microconstituent fractions in steel**, **carbon content from a micrograph**, and the **Avrami** time. The properties that heat treatment changes are in [[Mechanical Properties, Dislocations and Strengthening]]; the steels, cast irons and nonferrous alloys that are heat treated are in [[Engineering Materials and Corrosion]].

**Assumed background.** Crystal structures and packing (BCC, FCC, [[Atomic Structure, Bonding and Crystallography]]), solid solutions, interstitial and substitutional atoms, and diffusion with its Arrhenius temperature dependence ([[Imperfections and Diffusion in Solids]]); weight percent and moles ([[Chemistry for Engineers Overview]]); stress and strain ([[Stress, Strain and Mechanical Properties]]).

---

## 1. Phase equilibrium

### 1.1 Components, phases and the solubility limit

> [!info] Component
> A **component** is a pure metal or compound that makes up an alloy. In Cu-Ni the components are Cu and Ni; in steel they are Fe and C (or Fe and Fe$_3$C). A **system** is the set of all alloys of the same components, whatever their composition. A **binary** system has two components.
>
> *(Callister, Phase Diagrams)*

> [!info] Phase
> A **phase** is a homogeneous portion of a system with uniform physical and chemical characteristics and a definite boundary against the rest. Liquid water and ice are two phases; so are a liquid metal and its solid solution, or ferrite and cementite in a steel. A single-phase solid can have many grains; they are still one phase.
>
> A **microstructure** is the set of phases present together with their amounts and arrangement, seen under the microscope. A **microconstituent** is a recognizable feature of the microstructure, for example pearlite, which is one constituent but two phases (ferrite and cementite).
>
> *(Callister, Phase Diagrams; Askeland, Phase Diagrams)*

> [!info] Solubility limit and equilibrium
> The **solubility limit** is the maximum concentration of solute that dissolves in the host at a given temperature to give a single phase; any more forms a second phase. A system is in **equilibrium** when its free energy is at a minimum for the given temperature, pressure and composition, so its characteristics do not change with time. A **phase diagram** (equilibrium diagram, constitutional diagram) maps the equilibrium phases against temperature and composition at constant pressure (normally 1 atm).
>
> *(Callister, Phase Diagrams)*

> [!tip] Quick fact
> - Reading a diagram needs only two coordinates, temperature and overall composition. Fix the point, and the diagram gives **which phases** are present, **their compositions** (by the tie line) and **their amounts** (by the lever rule).
> - Alloy diagrams are drawn at constant pressure. Pressure has almost no effect on equilibrium between condensed phases.
> - A real alloy follows the diagram only when it is cooled slowly enough for diffusion to keep up. Fast cooling gives nonequilibrium structures (coring, martensite).

### 1.2 The Gibbs phase rule

For a system at equilibrium, the number of phases $P$, the number of components $C$ and the degrees of freedom $F$ obey the **Gibbs phase rule**. The degrees of freedom are the number of variables (temperature, pressure, composition of a phase) that can be changed independently without changing the number of phases.

$$P + F = C + N$$

Here $N$ is the number of non-compositional variables. With temperature and pressure both free, $N=2$. For condensed alloy systems at constant pressure, $N=1$ and the rule becomes the **condensed phase rule**:

$$P + F = C + 1$$

Written as $F = C - P + 2$ in the thermodynamics form and $F = C - P + 1$ at constant pressure; the three forms are the same statement. A diagram is almost always at fixed pressure, so **use $N=1$ unless the question gives temperature and pressure as both variable**.

> [!example] Worked Example 1. Degrees of freedom on a binary diagram
> **Problem.** A binary alloy is at (a) a point inside a single-phase field, (b) a point inside a two-phase field, (c) the eutectic temperature with liquid, $\alpha$ and $\beta$ all present. Find $F$ at constant pressure. *(board-style, Callister, Phase Diagrams)*
>
> **Basis.** $C=2$, $N=1$ (pressure fixed), so $F=C+1-P=3-P$.
>
> **(a)** $P=1$: $F=3-1=2$. Temperature and composition may both be changed within the field.
>
> **(b)** $P=2$: $F=3-2=1$. Only one variable is free: if the temperature is chosen, the two phase compositions are fixed (they are the ends of the tie line).
>
> **(c)** $P=3$: $F=3-3=0$. Nothing can change: the temperature and all three compositions are fixed. That is why a eutectic reaction happens at **one temperature**, shown as a horizontal line (an **invariant** point).
>
> > [!success] Answer
> > $F=2$, $F=1$, $F=0$. In a single-component system at fixed pressure ($C=1$), $F=0$ in a two-phase region, so pure metals melt at one temperature.

![[4.4-06-cooling-curves.png|640]]
*Fig. 1. Cooling curves: a pure metal and a eutectic composition freeze at a constant temperature (a plateau, $F=0$); a solid-solution alloy freezes over a range, with a slope change at the start and end. Schematic. (Callister, Phase Diagrams)*

> [!tip] Quick fact
> - $F=0$ at a plateau on a cooling curve: pure metal ($C=1$, two phases) and eutectic, eutectoid or peritectic alloy (three phases, $C=2$).
> - Freezing over a **range** of temperature means two phases coexist with $F=1$: the alloy is not at an invariant composition.

---

## 2. Binary isomorphous systems

### 2.1 The Cu-Ni diagram

An **isomorphous** system is one in which the two components are completely soluble in each other in both liquid and solid states: only one solid phase exists. Copper and nickel qualify by the Hume-Rothery rules ([[Imperfections and Diffusion in Solids]]): both FCC, radii 0.128 and 0.125 nm, near-equal electronegativity and valence. The diagram has three regions.

- **Liquid (L)** above the **liquidus**: a homogeneous liquid solution.
- **$\alpha$** below the **solidus**: a substitutional FCC solid solution of Cu and Ni.
- **L + $\alpha$** between the two curves: the liquid and solid solution coexist.

![[4.4-01-isomorphous-cu-ni.png|560]]
*Fig. 2. Cu-Ni isomorphous diagram with the tie line for a 35 wt% Ni alloy at 1250 deg C. Curve shapes are drawn from the commonly printed tie-line data (31.5 and 42.5 wt% Ni at 1250 deg C), not digitized from a source figure. (Callister, Phase Diagrams)*

> [!info] Liquidus, solidus, tie line
> The **liquidus** is the curve above which the alloy is wholly liquid; the **solidus** is the curve below which it is wholly solid. A **tie line** is the horizontal line through the alloy's point across a two-phase field, extended to the phase boundaries on each side. The compositions where it meets the boundaries are the compositions of the two phases at that temperature.
>
> *(Callister, Phase Diagrams)*

### 2.2 Compositions and amounts: the lever rule

At a point inside a two-phase field, draw the tie line at that temperature.

1. **Composition of each phase:** read it where the tie line meets the phase boundary on its own side.
2. **Amount of each phase:** by the **lever rule**. The tie line is a lever with its fulcrum at the alloy composition $C_0$. The fraction of one phase is the length of the **opposite** lever arm divided by the full tie-line length.

$$W_L=\frac{C_\alpha-C_0}{C_\alpha-C_L}\qquad W_\alpha=\frac{C_0-C_L}{C_\alpha-C_L}\qquad W_L+W_\alpha=1$$

The mass fractions come out of a mass balance on the solute: $C_0=W_LC_L+W_\alpha C_\alpha$. **Volume fractions** require densities:

$$V_\alpha=\frac{W_\alpha/\rho_\alpha}{W_\alpha/\rho_\alpha+W_\beta/\rho_\beta}$$

> [!warning] Trap: which arm
> The fraction of a phase is the arm on the **far** side of the alloy point from that phase, over the whole lever. An alloy close to the liquid boundary has mostly liquid, and the long arm is the one touching the **solid** boundary. If your liquid fraction rises as the alloy moves toward the solid side, the arms are swapped.

> [!example] Worked Example 2. Cu-Ni at 1250 deg C
> **Problem.** A Cu-35 wt% Ni alloy is held at 1250 deg C. Find the phases present, their compositions, and their mass fractions. *(Callister, Phase Diagrams)*
>
> **Basis.** The 1250 deg C tie line meets the liquidus at 31.5 wt% Ni and the solidus at 42.5 wt% Ni.
>
> **Phases.** The point (35 wt% Ni, 1250 deg C) lies in the L + $\alpha$ field, so both are present with $C_L=31.5$ wt% Ni and $C_\alpha=42.5$ wt% Ni.
>
> **Fractions.**
>
> $W_L=\dfrac{42.5-35}{42.5-31.5}=\dfrac{7.5}{11.0}=0.682$
>
> $W_\alpha=\dfrac{35-31.5}{42.5-31.5}=\dfrac{3.5}{11.0}=0.318$
>
> **Check.** $0.682(31.5)+0.318(42.5)=21.5+13.5=35.0$ wt% Ni.
>
> > [!success] Answer
> > L (31.5 wt% Ni) 68.2 %, $\alpha$ (42.5 wt% Ni) 31.8 %.

### 2.3 Equilibrium and nonequilibrium solidification

On slow cooling, every grain of $\alpha$ keeps changing composition (it must become richer in the higher-melting element as the temperature falls), and this needs diffusion in the solid. Solid-state diffusion is slow. At practical cooling rates the centre of each grain stays richer in the **higher-melting** component (nickel in Cu-Ni) than the edge, which freezes last. The result is a **cored** structure: a composition gradient from the centre to the edge of each grain, seen as dendritic or banded patterns after etching.

Two consequences matter in practice. First, the **solidus is effectively lowered**: the last liquid is richer in the lower-melting component, so melting begins below the equilibrium solidus on reheating (hot shortness, incipient melting). Second, coring leaves a brittle grain-boundary region. It is removed by **homogenizing** (diffusion annealing), a long hold just below the solidus (section 7.2 and [[Imperfections and Diffusion in Solids]]).

> [!tip] Quick fact
> - **Coring:** nonuniform composition inside each grain from fast cooling, because diffusion in the solid cannot follow the changing equilibrium composition. The grain **core** is rich in the **higher-melting** component.
> - **Cure:** homogenizing anneal (diffusion annealing), 1100 to 1200 deg C for steels, long time, just below the solidus.
> - **Dendrite:** the tree-like crystal of a cast metal that freezes with rejection of solute between its arms.

---

## 3. Eutectic systems and invariant reactions

### 3.1 The Pb-Sn diagram

Most alloy pairs have **limited** solid solubility. A **eutectic** system has a composition at which the liquid freezes at a single, low temperature into a mixture of two solid phases. In lead-tin, the **eutectic point** is at 61.9 wt% Sn and 183 deg C, below the melting points of both lead (327 deg C) and tin (232 deg C), which is why eutectic compositions are used for solders and castings.

![[4.4-02-eutectic-pb-sn.png|600]]
*Fig. 3. Pb-Sn eutectic diagram. $\alpha$ is Sn dissolved in Pb (maximum 18.3 wt% Sn at 183 deg C); $\beta$ is Pb dissolved in Sn (97.8 wt% Sn at 183 deg C). The dotted vertical line marks the 40 wt% Sn alloy of Worked Examples 3 and 4. Curves are schematic, drawn through the quoted invariant points. (Callister, Phase Diagrams)*

The diagram has three single-phase fields (L, $\alpha$, $\beta$) and three two-phase fields (L + $\alpha$, L + $\beta$, $\alpha$ + $\beta$). The line bounding the $\alpha$ field from the $\alpha$ + $\beta$ field is the **solvus**: the solubility limit of the solid solution, which falls with temperature. That falling solubility is what makes precipitation hardening possible (section 10).

> [!info] Eutectic reaction
> On cooling at the eutectic temperature the liquid of eutectic composition transforms isothermally into two solid phases:
>
> $$L(61.9\ \text{wt\%}\ \text{Sn})\ \xrightarrow{\ \text{cool}\ }\ \alpha(18.3)+\beta(97.8)$$
>
> The two phases form side by side as fine **lamellae** (plates) because both must grow together, and short diffusion distances (the solute rejected by one is taken up by the other) favour a fine alternating structure. The mixture is the **eutectic microconstituent**.
>
> *(Callister, Phase Diagrams; Askeland, Phase Diagrams)*

### 3.2 Microstructures on slow cooling

| Alloy (wt% Sn) | Name | Structure just above 183 deg C | Structure below 183 deg C |
|---|---|---|---|
| 0 to 18.3 | solid-solution alloy | $\alpha$ only (after freezing) | $\alpha$, with $\beta$ precipitates if beyond the solvus |
| 18.3 to 61.9 | **hypoeutectic** | proeutectic $\alpha$ + liquid | proeutectic $\alpha$ + eutectic ($\alpha+\beta$) |
| 61.9 | **eutectic** | all liquid | 100 % eutectic |
| 61.9 to 97.8 | **hypereutectic** | proeutectic $\beta$ + liquid | proeutectic $\beta$ + eutectic |
| 97.8 to 100 | solid-solution alloy | $\beta$ only | $\beta$ |

*(Callister, Phase Diagrams)*

> [!info] Hypoeutectic, hypereutectic, proeutectic
> A **hypoeutectic** alloy has a composition to the **left** (lower solute) of the eutectic point; a **hypereutectic** alloy, to the **right**. The **proeutectic** phase (primary phase) is the phase that freezes first, before the eutectic temperature is reached, as relatively large crystals; the remaining liquid then has exactly the eutectic composition and freezes as the eutectic mixture.
>
> *(Callister, Phase Diagrams; reviewer definitions of hypo- and hypereutectic alloy)*

### 3.3 Amounts below the eutectic temperature

Just above 183 deg C the proeutectic $\alpha$ and the liquid (of eutectic composition) coexist. Apply the lever rule on the tie line between $\alpha$ (18.3) and the liquid (61.9). Just below 183 deg C, the same proeutectic $\alpha$ remains, and the liquid has become eutectic. So the fraction of **proeutectic $\alpha$** equals the fraction computed on that line, and the fraction of **eutectic microconstituent** is its complement. The **total** $\alpha$ phase (proeutectic plus that inside the eutectic) is computed on the longer tie line between $\alpha$ (18.3) and $\beta$ (97.8).

> [!example] Worked Example 3. Pb-Sn at 150 deg C
> **Problem.** A 40 wt% Sn-60 wt% Pb alloy is slow cooled to 150 deg C. Find the phases, their compositions, mass fractions and volume fractions. Densities: Pb 11.23 g/cm$^3$, Sn 7.24 g/cm$^3$. *(after Callister, Phase Diagrams)*
>
> **Basis.** At 150 deg C the 40 wt% Sn point lies in the $\alpha+\beta$ field; the tie line meets the $\alpha$ solvus at 11 wt% Sn and the $\beta$ solvus at 99 wt% Sn.
>
> **Mass fractions.**
>
> $W_\alpha=\dfrac{99-40}{99-11}=\dfrac{59}{88}=0.670$
>
> $W_\beta=\dfrac{40-11}{99-11}=\dfrac{29}{88}=0.330$
>
> **Phase densities (rule of mixtures on wt%).**
>
> $\rho_\alpha=\dfrac{100}{11/7.24+89/11.23}=\dfrac{100}{1.519+7.925}=10.59\ \text{g/cm}^3$
>
> $\rho_\beta=\dfrac{100}{99/7.24+1/11.23}=\dfrac{100}{13.674+0.089}=7.27\ \text{g/cm}^3$
>
> **Volume fractions.**
>
> $V_\alpha=\dfrac{0.670/10.59}{0.670/10.59+0.330/7.27}=\dfrac{0.0633}{0.0633+0.0453}=0.583$
>
> $V_\beta=1-0.583=0.417$
>
> > [!success] Answer
> > $\alpha$ (11 wt% Sn) 67.0 % by mass, 58.3 % by volume; $\beta$ (99 wt% Sn) 33.0 % by mass, 41.7 % by volume. The lighter, tin-rich $\beta$ occupies a larger share of the volume than of the mass.

> [!example] Worked Example 4. Pb-Sn just below the eutectic temperature
> **Problem.** The same 40 wt% Sn alloy is cooled to just below 183 deg C. Find the fractions of proeutectic $\alpha$, eutectic microconstituent, total $\alpha$ and total $\beta$. *(after Callister, Phase Diagrams)*
>
> **Basis.** $\alpha$ at 18.3, eutectic liquid at 61.9, $\beta$ at 97.8 wt% Sn.
>
> **Proeutectic $\alpha$ (tie line $\alpha$ to liquid just above 183 deg C).**
>
> $W_{\alpha'}=\dfrac{61.9-40}{61.9-18.3}=\dfrac{21.9}{43.6}=0.502$
>
> **Eutectic microconstituent.** $W_e=1-0.502=0.498$.
>
> **Total $\alpha$ and $\beta$ (tie line $\alpha$ to $\beta$ just below 183 deg C).**
>
> $W_\alpha=\dfrac{97.8-40}{97.8-18.3}=\dfrac{57.8}{79.5}=0.727$ $\qquad$ $W_\beta=1-0.727=0.273$
>
> **Check.** $\alpha$ in the eutectic is $0.727-0.502=0.225$ of the alloy, which is $0.225/0.498=0.452$ of the eutectic, equal to $(97.8-61.9)/(97.8-18.3)=0.452$.
>
> > [!success] Answer
> > Proeutectic $\alpha$ 50.2 %, eutectic 49.8 %; total $\alpha$ 72.7 %, $\beta$ 27.3 %.

> [!warning] Trap: phase against microconstituent
> "Fraction of $\alpha$" and "fraction of proeutectic $\alpha$" are different numbers (72.7 % against 50.2 % above). A **phase** is counted wherever it sits, including inside the eutectic; a **microconstituent** is a pattern in the microstructure. The tie line that gives the first is the **full** $\alpha$ to $\beta$ line; for the second, it is the $\alpha$ to eutectic-liquid line.

### 3.4 Invariant reactions

An **invariant reaction** is a three-phase equilibrium in a binary system: $F=0$ at constant pressure, so it takes place at one temperature and one composition for each phase, shown as a horizontal line on the diagram. The board names them by their reaction form.

| Reaction | On cooling | Where it appears |
|---|---|---|
| **Eutectic** | liquid $\to$ solid$_1$ + solid$_2$ | Pb-Sn (183 deg C); Fe-Fe$_3$C (1147 deg C, 4.30 wt% C) |
| **Eutectoid** | solid$_1$ $\to$ solid$_2$ + solid$_3$ | Fe-Fe$_3$C (727 deg C, 0.76 wt% C): $\gamma\to\alpha+\text{Fe}_3\text{C}$ |
| **Peritectic** | liquid + solid$_1$ $\to$ solid$_2$ | Fe-Fe$_3$C (1493 deg C): $L+\delta\to\gamma$ |
| **Peritectoid** | solid$_1$ + solid$_2$ $\to$ solid$_3$ | some Cu alloys |
| **Monotectic** | liquid$_1$ $\to$ solid + liquid$_2$ | Cu-Pb |
| **Syntectic** | liquid$_1$ + liquid$_2$ $\to$ solid | rare |
| **Congruent transformation** | a phase changes to another **without** a change in composition | melting of a pure metal; a compound at a temperature maximum |

*(Callister, Phase Diagrams; Askeland, Phase Diagrams)*

> [!tip] Quick fact
> - **Eutectic:** one liquid gives two solids; shape of the line on the diagram is a V pointing down (a minimum in the liquidus).
> - **Eutectoid:** one **solid** gives two other solids; same geometry, entirely in the solid state. The word means "eutectic-like".
> - **Peritectic:** a liquid and a solid react to form one new solid.
> - The suffix **-oid** means the same reaction in the solid state.
> - A **eutectic alloy** has the lowest melting temperature of its system and freezes like a pure metal, at constant temperature.

---

## 4. The iron-iron carbide (Fe-Fe$_3$C) system

Pure iron is **allotropic**: it changes crystal structure with temperature at 1 atm. Because BCC and FCC lattices have different interstitial hole sizes ([[Atomic Structure, Bonding and Crystallography]]), each allotrope dissolves a different amount of carbon. The iron-carbon diagram stops at **6.70 wt% C**, corresponding to stoichiometric **cementite (Fe$_3$C)**; commercial steels lie below 2.14 wt% C and cast irons between 2.14 and 4.5 wt% C.

![[4.4-03-fe-fe3c-diagram.png|640]]
*Fig. 4. Fe-Fe$_3$C metastable diagram up to 6.70 wt% C. (Callister, Phase Diagrams)*

> [!note] Metastable diagram
> Cementite (Fe$_3$C) is metastable and decomposes into ferrite and graphite only after extremely long holds at high temperature. Under ordinary steel and white cast iron heat treatments, Fe$_3$C persists and the Fe-Fe$_3$C diagram predicts the equilibrium phases. *(Callister, Phase Diagrams)*

### 4.1 Pure iron allotropes and the four phases

| Temperature (deg C) | Allotrope | Lattice | Magnetic state | Notes |
|---|---|---|---|---|
| Below 768 | $\alpha$-iron | BCC | Ferromagnetic | Loses ferromagnetism at the **Curie temperature** (768 to 770 deg C)[^curie-723] |
| 768 to 912 | $\alpha$-iron | BCC | Paramagnetic | Same BCC lattice; formerly called $\beta$-iron |
| 912 to 1394 | $\gamma$-iron | FCC | Nonmagnetic | BCC to FCC at 912 deg C (910 deg C in older texts) |
| 1394 to 1538 | $\delta$-iron | BCC | Nonmagnetic | High-temperature BCC phase up to melting at 1538 deg C |

*(Callister, Phase Diagrams; Askeland, Heat Treatment)*

On heating through the eutectoid temperature, pearlite transforms endothermically to austenite; this brief thermal pause is the **decalescence point**. On cooling, austenite transforms exothermically back to pearlite and releases latent heat; this momentary temperature rise is the **recalescence point**.

> [!info] Phases of the Fe-Fe$_3$C diagram
> **Ferrite ($\alpha$-iron):** interstitial solid solution of carbon in **BCC** iron; soft, ductile, ferromagnetic below 768 deg C (~50 to 80 HB); maximum solubility **0.022 wt% C** at 727 deg C.
>
> **Austenite ($\gamma$-iron):** interstitial solid solution of carbon in **FCC** iron; soft and nonmagnetic; dissolves up to **2.14 wt% C** at 1147 deg C because the FCC octahedral hole is larger than the BCC hole.
>
> **Cementite ($\text{Fe}_3\text{C}$):** hard, brittle orthorhombic intermetallic compound with **6.70 wt% C** ($12.011 / (3 \times 55.845 + 12.011) = 6.69\ \text{wt\% C}$); hardness 800 to 1400 HB.
>
> **$\delta$-ferrite:** high-temperature BCC phase (1394 to 1538 deg C), max **0.09 wt% C** at 1493 deg C.
>
> *(Callister, Phase Diagrams; Askeland, Heat Treatment)*

### 4.2 Invariant reactions and critical lines

The Fe-Fe$_3$C diagram contains three invariant reactions ($F = 0$ at constant pressure):

1. **Peritectic (1493 deg C):** $L(0.53\ \text{wt\% C}) + \delta(0.09\ \text{wt\% C}) \rightleftharpoons \gamma(0.17\ \text{wt\% C})$.
2. **Eutectic (1147 deg C):** $L(4.30\ \text{wt\% C}) \rightleftharpoons \gamma(2.14\ \text{wt\% C}) + \text{Fe}_3\text{C}(6.70\ \text{wt\% C})$. The resulting two-phase eutectic mixture is **ledeburite**.
3. **Eutectoid (727 deg C):** $\gamma(0.76\ \text{wt\% C}) \rightleftharpoons \alpha(0.022\ \text{wt\% C}) + \text{Fe}_3\text{C}(6.70\ \text{wt\% C})$. The resulting lamellar mixture of alternating ferrite and cementite plates is **pearlite**.[^pearlite-c]

![[4.4-04-steel-corner-fe-fe3c.png|560]]
*Fig. 5. The steel corner of the Fe-Fe$_3$C diagram (0 to 2.5 wt% C), showing the critical lines $A_1$ (727 deg C), $A_3$ (ferrite-austenite boundary) and $A_{\text{cm}}$ (austenite-cementite boundary), together with the room-temperature microconstituents. (Callister, Phase Diagrams)*

> [!info] Critical temperatures ($A_1$, $A_3$, $A_{\text{cm}}$)
> - **$A_1$ (lower critical temperature, 727 deg C):** the eutectoid horizontal; below $A_1$, austenite is unstable under equilibrium cooling and transforms completely to ferrite and cementite.
> - **$A_3$ (upper critical temperature for hypoeutectoid steels):** the boundary between $\alpha + \gamma$ and $\gamma$; it drops from 912 deg C at pure iron to 727 deg C at 0.76 wt% C. Heating above $A_3$ converts the steel completely to austenite.
> - **$A_{\text{cm}}$ (upper critical temperature for hypereutectoid steels):** the solubility limit of carbon in austenite; it rises from 727 deg C at 0.76 wt% C to 1147 deg C at 2.14 wt% C.
> - Suffixes **$c$** (*chauffage*, heating) and **$r$** (*refroidissement*, cooling) denote the actual temperatures measured on heating ($A_{c1}$, $A_{c3}$) and cooling ($A_{r1}$, $A_{r3}$), which are shifted slightly by thermal hysteresis.
>
> *(Askeland, Heat Treatment; ASM, Heat Treating)*

> [!tip] Quick fact
> - **Alloying elements** (Ni, Mn, Cr, Mo, Si, W, Ti) change the eutectoid point: almost every common alloying element **lowers the eutectoid carbon content** below 0.76 wt% C.
> - Austenite stabilizers (Ni, Mn) lower $A_1$; ferrite stabilizers (Cr, Mo, Si, W, Ti) raise $A_1$.
> - **Combined carbon** is carbon chemically combined as Fe$_3$C (or other carbides), as opposed to **free carbon** (graphite).

### 4.3 Slow-cooled microstructures and lever rule in steels

On slow cooling from austenite across 727 deg C:
- **Eutectoid steel (0.76 wt% C):** transforms at 727 deg C to 100 % **pearlite**.
- **Hypoeutectoid steel ($0.022 < C_0 < 0.76$ wt% C):** forms **proeutectoid ferrite** at austenite grain boundaries below $A_3$; at 727 deg C the remaining 0.76 wt% C austenite forms pearlite.
- **Hypereutectoid steel ($0.76 < C_0 < 2.14$ wt% C):** forms a brittle **proeutectoid cementite** grain-boundary network below $A_{\text{cm}}$; at 727 deg C the remaining austenite forms pearlite.

![[4.4-05-slow-cooled-microstructures.png|640]]
*Fig. 6. Slow-cooled microstructures: hypoeutectoid (ferrite + pearlite), eutectoid (100 % pearlite), hypereutectoid (pearlite + cementite network). (Callister, Phase Diagrams)*

Under 2 % nital etching, **ferrite** appears light, **pearlite** shows a fingerprint/lamellar pattern, fine **cementite** lamellae appear dark, and massive cementite in white cast iron appears white.[^cementite-appearance]

> [!example] Worked Example 5. Phase and microconstituent fractions in slow-cooled steels
> **Problem.** Using $C_\alpha = 0.022$, $C_p = 0.76$, and $C_{\text{Fe}_3\text{C}} = 6.70$ wt% C, find just below 727 deg C: (a) $\alpha$ and $\text{Fe}_3\text{C}$ in pearlite; (b) proeutectoid $\alpha$, pearlite, total $\alpha$, and total $\text{Fe}_3\text{C}$ for 0.40 wt% C steel; (c) proeutectoid $\text{Fe}_3\text{C}$, pearlite, total $\alpha$, and total $\text{Fe}_3\text{C}$ for 1.00 wt% C steel. *(after Callister, Phase Diagrams)*
>
> **Basis.** Microconstituents use the tie line ending at 0.76 wt% C; total phases use 0.022 to 6.70 wt% C.
>
> **(a) Pearlite ($C_0 = 0.76$ wt% C).**
>
> $W_\alpha = \dfrac{6.70 - 0.76}{6.70 - 0.022} = 0.8895\ (88.9\ \%),\quad W_{\text{Fe}_3\text{C}} = 1 - 0.8895 = 0.1105\ (11.1\ \%)$
>
> **(b) 0.40 wt% C steel.**
>
> $W_{\alpha'} = \dfrac{0.76 - 0.40}{0.76 - 0.022} = 0.4878\ (48.8\ \%),\quad W_p = 1 - 0.4878 = 0.5122\ (51.2\ \%)$
>
> $W_\alpha = \dfrac{6.70 - 0.40}{6.70 - 0.022} = 0.9434\ (94.3\ \%),\quad W_{\text{Fe}_3\text{C}} = 1 - 0.9434 = 0.0566\ (5.66\ \%)$
>
> **(c) 1.00 wt% C steel.**
>
> $W_{\text{Fe}_3\text{C}'} = \dfrac{1.00 - 0.76}{6.70 - 0.76} = 0.0404\ (4.04\ \%),\quad W_p = 1 - 0.0404 = 0.9596\ (96.0\ \%)$
>
> $W_\alpha = \dfrac{6.70 - 1.00}{6.70 - 0.022} = 0.8535\ (85.4\ \%),\quad W_{\text{Fe}_3\text{C}} = 1 - 0.8535 = 0.1465\ (14.6\ \%)$
>
> > [!success] Answer
> > (a) Pearlite: **88.9 % $\alpha$**, **11.1 % $\text{Fe}_3\text{C}$**. (b) 0.40 % C: **48.8 % $\alpha'$**, **51.2 % pearlite** (total **94.3 % $\alpha$**, **5.66 % $\text{Fe}_3\text{C}$**). (c) 1.00 % C: **4.04 % $\text{Fe}_3\text{C}'$**, **96.0 % pearlite** (total **85.4 % $\alpha$**, **14.6 % $\text{Fe}_3\text{C}$**).

> [!example] Worked Example 6. Carbon content from a micrograph
> **Problem.** Find $C_0$ for a slow-cooled plain carbon steel with (a) 25 % proeutectoid ferrite, (b) 50 % pearlite. *(board-style, Callister, Phase Diagrams)*
>
> **Basis.** $C_0 = 0.76 - W_{\alpha'}(0.76 - 0.022) = 0.022 + W_p(0.76 - 0.022)$.
>
> **(a)** $C_0 = 0.76 - 0.25(0.738) = 0.5755\ \text{wt\% C}$.
>
> **(b)** $C_0 = 0.022 + 0.50(0.738) = 0.391\ \text{wt\% C}$.
>
> > [!success] Answer
> > (a) **0.58 wt% C**; (b) **0.39 wt% C**.

### 4.4 Cast irons on the Fe-Fe$_3$C diagram

Alloys with **2.14 to 6.70 wt% C** (commercially 2.5 to 4.5 wt% C) are **cast irons**; they melt at lower temperatures (1147 to 1300 deg C) than steels.
- **White cast iron:** low Si (< 1 wt%) and fast cooling keep carbon as $\text{Fe}_3\text{C}$ (primary $\gamma$ + **ledeburite**), giving a hard, brittle white fracture.
- **Gray, ductile and malleable cast irons:** slow cooling and 1 to 3 wt% Si form graphite ([[Engineering Materials and Corrosion]]). **Malleabilizing** decomposes $\text{Fe}_3\text{C}$ in white iron into **temper carbon** nodules; **graphitizing** precipitates free graphite.

> [!example] Worked Example 7. Hypoeutectic white cast iron at 1147 deg C
> **Problem.** A 3.0 wt% C white cast iron cools to just below 1147 deg C. Find primary $\gamma$, ledeburite, and the $\gamma$ and $\text{Fe}_3\text{C}$ fractions inside ledeburite. *(after Callister, Phase Diagrams)*
>
> **Basis.** At 1147 deg C: $\gamma = 2.14$, eutectic $L = 4.30$, $\text{Fe}_3\text{C} = 6.70$ wt% C.
>
> **Step 1.** $W_{\gamma'} = \dfrac{4.30 - 3.00}{4.30 - 2.14} = 0.6019\ (60.2\ \%),\quad W_{\text{ledeb}} = 0.3981\ (39.8\ \%)$.
>
> **Step 2.** $W_{\gamma,\text{ledeb}} = \dfrac{6.70 - 4.30}{6.70 - 2.14} = 0.5263\ (52.6\ \%),\quad W_{\text{Fe}_3\text{C},\text{ledeb}} = 0.4737\ (47.4\ \%)$.
>
> > [!success] Answer
> > **60.2 % primary $\gamma$**, **39.8 % ledeburite**; ledeburite is **52.6 % $\gamma$** and **47.4 % $\text{Fe}_3\text{C}$**.

---

## 5. Kinetics of phase transformations: nucleation and growth

An equilibrium diagram predicts which phases are stable, not **how fast** they form. Most solid-state transformations proceed by **nucleation** and **growth**.

### 5.1 Driving force and homogeneous nucleation

Below the equilibrium temperature $T_m$ by undercooling $\Delta T = T_m - T$, the bulk free-energy change per unit volume is $\Delta G_v \approx -\Delta H_f \Delta T / T_m$. Forming a spherical embryo of radius $r$ with interfacial energy $\gamma$ gives:

$$\Delta G(r) = \frac{4}{3}\pi r^3\,\Delta G_v + 4\pi r^2\,\gamma$$

Setting $d(\Delta G)/dr = 0$ yields the **critical radius** $r^*$ (above which nuclei grow) and **activation barrier** $\Delta G^*$:

$$r^* = -\frac{2\gamma}{\Delta G_v} = \frac{2\gamma T_m}{\Delta H_f\,\Delta T}\qquad \Delta G^* = \frac{16\pi\gamma^3}{3(\Delta G_v)^2} = \frac{16\pi\gamma^3 T_m^2}{3(\Delta H_f)^2(\Delta T)^2}$$

*(Callister, Transformations; Askeland, Solidification)*

![[4.4-12-nucleation-and-avrami.png|640]]
*Fig. 7. Left: homogeneous nucleation $\Delta G(r)$, critical radius $r^*$ and barrier $\Delta G^*$. Right: Avrami curves $y = 1 - \exp(-kt^n)$ for $n = 1$ to $4$. (Callister, Transformations)*

### 5.2 Heterogeneous nucleation

Real solids nucleate **heterogeneously** on mold walls, inclusions, grain boundaries and dislocations. Wetting with contact angle $\theta$ reduces the barrier by the shape factor $S(\theta)$:

$$\Delta G^*_{\text{het}} = \Delta G^*_{\text{hom}}\,S(\theta)\qquad S(\theta) = \frac{(2+\cos\theta)(1-\cos\theta)^2}{4}$$

Because $S(\theta) \ll 1$ at small $\theta$ (e.g., $0.013$ at $30^\circ$), heterogeneous nucleation requires far less undercooling than homogeneous nucleation.

> [!tip] Quick fact
> - Larger undercooling $\Delta T$ gives smaller $r^*$ and $\Delta G^*$, producing more nuclei and a finer grain size.

> [!example] Worked Example 8. Critical radius and nucleation barrier in copper
> **Problem.** For Cu ($T_m = 1356\ \text{K}$, $\Delta H_f = 1.77 \times 10^9\ \text{J/m}^3$, $\gamma = 0.200\ \text{J/m}^2$, FCC $a = 0.3615\ \text{nm}$) at $\Delta T = 236\ \text{K}$ ($T = 1120\ \text{K}$), find (a) $r^*$, (b) $\Delta G^*$ and $\Delta G^*/(kT)$, and (c) atoms in a critical nucleus. *(Callister, Transformations)*
>
> **Basis.** $k = 1.3806 \times 10^{-23}\ \text{J/K}$; FCC cell has 4 atoms in $a^3$.
>
> **(a)** $r^* = \dfrac{2(0.200\ \text{J/m}^2)(1356\ \text{K})}{(1.77 \times 10^9\ \text{J/m}^3)(236\ \text{K})} = 1.298 \times 10^{-9}\ \text{m} = 1.30\ \text{nm}$.
>
> **(b)** $\Delta G^* = \dfrac{16\pi(0.200)^3(1356)^2}{3(1.77 \times 10^9)^2(236)^2} = 1.412 \times 10^{-18}\ \text{J}$; $\quad \dfrac{\Delta G^*}{kT} = \dfrac{1.412 \times 10^{-18}}{(1.3806 \times 10^{-23})(1120)} = 91.3$.
>
> **(c)** $V^* = \dfrac{4}{3}\pi (1.298 \times 10^{-9}\ \text{m})^3 = 9.17 \times 10^{-27}\ \text{m}^3$; $\quad V_{\text{atom}} = \dfrac{(0.3615 \times 10^{-9}\ \text{m})^3}{4} = 1.181 \times 10^{-29}\ \text{m}^3$; $\quad N_{\text{atoms}} = \dfrac{9.17 \times 10^{-27}}{1.181 \times 10^{-29}} \approx 776$.
>
> > [!success] Answer
> > $r^* = 1.30\ \text{nm}$, $\Delta G^* = 1.41 \times 10^{-18}\ \text{J}$ ($\Delta G^*/kT = 91.3$), and the critical nucleus contains about **776 atoms**.

### 5.3 Growth and the Avrami equation

At constant temperature, the fraction transformed $y$ follows the **Avrami equation**, and the transformation **rate** $r = 1/t_{0.5}$ obeys an Arrhenius relation:

$$y = 1 - \exp(-kt^n)\qquad r = \frac{1}{t_{0.5}} = A\exp\left(-\frac{Q}{RT}\right)$$

*(Callister, Transformations)*

> [!example] Worked Example 9. Avrami kinetics and Arrhenius transformation rate
> **Problem.** (a) With $n = 2.0$ and $t_{0.5} = 100\ \text{s}$, find $k$, $y$ at 50, 150 and 200 s, and $t_{0.90}$. (b) With $n = 3.0$ and $y = 0.20$ at 50 s, find $t_{0.5}$ and $t_{0.99}$. (c) If $t_{0.5} = 1000\ \text{s}$ at 500 deg C and $100\ \text{s}$ at 600 deg C, find $Q$ and $t_{0.5}$ at 550 deg C. *(board-style, Callister, Transformations)*
>
> **Basis.** $kt^n = -\ln(1-y)$.
>
> **(a)** $k = \dfrac{-\ln(0.5)}{(100\ \text{s})^2} = 6.931 \times 10^{-5}\ \text{s}^{-2}$; $y(50) = 0.159$, $y(150) = 0.790$, $y(200) = 0.9375$; $t_{0.90} = \left[\dfrac{-\ln(0.10)}{6.931 \times 10^{-5}}\right]^{1/2} = 182.3\ \text{s}$.
>
> **(b)** $k = \dfrac{-\ln(0.80)}{50^3} = 1.785 \times 10^{-6}\ \text{s}^{-3}$; $t_{0.5} = \left(\dfrac{\ln 2}{1.785 \times 10^{-6}}\right)^{1/3} = 73.0\ \text{s}$; $t_{0.99} = \left(\dfrac{\ln 100}{1.785 \times 10^{-6}}\right)^{1/3} = 137.1\ \text{s}$.
>
> **(c)** $Q = 8.314\,\dfrac{\ln(1000/100)}{1/773.15 - 1/873.15} = 129.2\ \text{kJ/mol}$; $t_{0.5}(550\ \text{deg C}) = 1000\exp\left[\dfrac{129{,}234}{8.314}\left(\dfrac{1}{823.15} - \dfrac{1}{773.15}\right)\right] = 295\ \text{s}$.
>
> > [!success] Answer
> > (a) $k = 6.93 \times 10^{-5}\ \text{s}^{-2}$; $y = 15.9\ \%, 79.0\ \%, 93.8\ \%$; $t_{0.90} = 182.3\ \text{s}$. (b) $t_{0.5} = 73.0\ \text{s}$, $t_{0.99} = 137.1\ \text{s}$. (c) $Q = 129.2\ \text{kJ/mol}$, $t_{0.5}(550\ \text{deg C}) = 295\ \text{s}$.

---

## 6. Isothermal (TTT) and continuous-cooling (CCT) diagrams

### 6.1 Reading the TTT diagram

An **isothermal transformation diagram**, also called a **time-temperature-transformation (TTT)** or **S-curve / C-curve**, plots temperature against logarithmic time for a fixed alloy composition. Each point is measured by austenitizing small specimens above $A_3$ (or $A_1$), quenching rapidly into a molten salt bath at a constant subcritical temperature, holding for time $t$, and quenching to room temperature to measure the fraction transformed.

![[4.4-07-ttt-eutectoid-steel.png|560]]
*Fig. 8. Schematic TTT diagram for a eutectoid plain carbon steel (0.76 wt% C), showing the pearlite and bainite C-curves with the nose near 540 deg C (~1 s), the $A_1$ line (727 deg C) and the $M_s$, 50 % M and 90 % M horizontal lines. (Callister, Transformations)*

The C-shape reflects the competition between nucleation and diffusion:
- **Just below $A_1$ (650 to 727 deg C):** diffusion is fast, but undercooling $\Delta T$ is small, so nucleation is slow.
- **At the nose (~540 deg C):** both nucleation and diffusion are appreciable; the incubation time is shortest there (~1 s).
- **Below the nose (250 to 500 deg C):** undercooling is large, but diffusion is slow, so transformation times increase again.

### 6.2 Transformation products of austenite

| Microconstituent | Formation temperature / cooling | Mechanism | Microstructure and properties |
|---|---|---|---|
| **Coarse pearlite** | 650 to 727 deg C, furnace cool | Diffusion | Thick alternating $\alpha$ and $\text{Fe}_3\text{C}$ lamellae; soft, ductile |
| **Fine pearlite** | 540 to 650 deg C, air cool | Diffusion | Thin $\alpha$ and $\text{Fe}_3\text{C}$ lamellae; harder and stronger than coarse pearlite |
| **Upper (feathery) bainite** | ~350 to 540 deg C | C diffusion + shear | Elongated $\alpha$ laths with $\text{Fe}_3\text{C}$ needles between laths |
| **Lower (acicular) bainite** | ~250 to 350 deg C (400 to 800 deg F) | C diffusion + shear | Fine $\alpha$ plates with tiny carbides inside; high strength and toughness |
| **Spheroidite** | Hold below $A_1$ (~700 deg C), 18 to 24 h | Diffusion | Globular $\text{Fe}_3\text{C}$ in $\alpha$ matrix; **softest**, most machinable high-C structure |
| **Martensite** | Rapid quench past nose below $M_s$ ($\le 200$ deg C / 400 deg F) | **Diffusionless** shear | **BCT** supersaturated solid solution of C in $\alpha$-Fe; hardest and most brittle constituent |
| **Tempered martensite** | Reheat martensite below $A_1$ (150 to 650 deg C) | Carbide precipitation | Fine $\text{Fe}_3\text{C}$ in $\alpha$-Fe; high strength with restored toughness |

*(Callister, Transformations; Askeland, Heat Treatment; Faires, Materials)*

> [!info] Martensite
> **Martensite** forms when austenite is cooled fast enough to miss the TTT nose and suppress carbon diffusion. The FCC lattice shears almost instantaneously into a **body-centered tetragonal (BCT)** lattice with carbon trapped in supersaturated solution.
>
> - **Athermal:** the martensite fraction depends **only on the temperature reached** between $M_s$ and $M_f$ and is independent of holding time.
> - **Volume expansion:** FCC to BCT causes ~3 to 4 % net volume expansion (ideal FCC/BCC atomic volume ratio $5.657/6.158 = 0.919$) and creates residual stresses and quench-cracking risk.
> - **Older terms:** tempered martensite formed at 200 to 400 deg C was called **troostite**; that at 375 to 650 deg C was called **sorbite**.
>
> *(Callister, Transformations; Askeland, Heat Treatment)*

The martensite start temperature $M_s$ drops with carbon and alloying additions (Andrews' equation, wt%):

$$M_s\ (\text{deg C}) = 539 - 423\,\text{C} - 30.4\,\text{Mn} - 17.7\,\text{Ni} - 12.1\,\text{Cr} - 7.5\,\text{Mo}$$

*(Askeland, Heat Treatment)*

> [!example] Worked Example 10. Martensite start temperature ($M_s$) by Andrews' equation
> **Problem.** Estimate $M_s$ for (a) 0.80 wt% C plain steel, (b) AISI 1040 (0.40 C, 0.75 Mn), and (c) AISI 4340 (0.40 C, 0.70 Mn, 1.80 Ni, 0.80 Cr, 0.25 Mo). *(Askeland, Heat Treatment)*
>
> **Basis.** $M_s = 539 - 423\,\text{C} - 30.4\,\text{Mn} - 17.7\,\text{Ni} - 12.1\,\text{Cr} - 7.5\,\text{Mo}$.
>
> **(a)** $M_s = 539 - 423(0.80) = 200.6\ \text{deg C}$.
>
> **(b)** $M_s = 539 - 423(0.40) - 30.4(0.75) = 347.0\ \text{deg C}$.
>
> **(c)** $M_s = 539 - 423(0.40) - 30.4(0.70) - 17.7(1.80) - 12.1(0.80) - 7.5(0.25) = 305.1\ \text{deg C}$.
>
> > [!success] Answer
> > (a) **201 deg C**, (b) **347 deg C**, (c) **305 deg C** ($M_f$ in high-C/alloy steels can drop below room temperature and leave **retained austenite**).

### 6.3 Continuous-cooling transformation (CCT) diagrams

Industrial heat treatments cool parts **continuously** rather than holding them in a salt bath. Because the steel spends less time at any given temperature during continuous cooling, the transformation curves on a **CCT diagram** are shifted **down and to the right** (to lower temperatures and longer times) relative to the isothermal TTT diagram.

![[4.4-08-cct-cooling-paths.png|560]]
*Fig. 9. Schematic CCT diagram for a eutectoid steel with four continuous cooling paths: furnace cool (coarse pearlite), air cool / normalizing (fine pearlite), oil quench (martensite plus some pearlite/bainite), and water quench (100 % martensite, faster than the critical cooling rate). (Callister, Transformations)*

> [!info] Critical cooling rate ($CR_M$)
> The **critical cooling rate** is the minimum continuous cooling rate that just misses the CCT nose and converts 100 % of the austenite into **martensite** without forming pearlite or bainite. Alloying elements (Cr, Mo, Ni, Mn) slow down diffusion and shift the CCT nose to the right, which **lowers** the critical cooling rate and makes the steel easier to harden in oil or air.
>
> *(Callister, Transformations; Askeland, Heat Treatment)*

---
## 7. Industrial heat treatment of steels

### 7.1 Overview of temperature windows

**Heat treatment** is a controlled sequence of heating and cooling operations applied to a solid metal or alloy to alter its microstructure and mechanical properties. Most steel heat treatments start by **austenitizing** (heating into the $\gamma$ region), though subcritical treatments (stress relief, process annealing, spheroidizing, tempering) stay below $A_1$.

![[4.4-11-heat-treatment-temperature-ranges.png|560]]
*Fig. 10. Typical temperature windows for industrial steel heat treatments plotted on the steel corner of the Fe-Fe$_3$C diagram: full annealing and hardening ($A_3 + 30$ to 50 deg C for hypoeutectoid; $A_1 + 30$ to 50 deg C for hypereutectoid), normalizing ($A_3$ or $A_{\text{cm}} + 55$ to 85 deg C), spheroidizing (just below $A_1$), and subcritical process/stress-relief annealing (540 to 650 deg C). (Callister, Transformations; ASM, Heat Treating)*

### 7.2 Annealing family

> [!info] Annealing
> **Annealing** is a heat treatment in which a metal is heated to a prescribed temperature, held (**soaked**) long enough for the desired transformation or diffusion to occur, and then **cooled slowly** (typically inside the furnace). Its general purpose is to **soften** the metal, increase ductility, improve machinability or formability, relieve internal stresses and refine or homogenize the grain structure.
>
> *(Callister, Transformations; Faires, Materials)*

| Annealing process | Temperature | Cooling | Microstructure and purpose |
|---|---|---|---|
| **Full annealing** | $A_3 + 30$ to 50 deg C (hypo); $A_1 + 30$ to 50 deg C (hyper) | **Furnace cool** | Coarse pearlite; minimum hardness, max ductility |
| **Isothermal annealing** | Austenitize as above | Cool to 600 to 650 deg C, hold, air cool | Uniform pearlite in shorter furnace time |
| **Process annealing** | Below $A_1$ (550 to 650 deg C) | Air cool | Recrystallizes cold-worked low-C steel |
| **Stress-relief** | ~540 to 650 deg C (steel); ~450 to 550 deg F (cast iron/steel)[^temp-units] | Slow cool | Removes residual stresses from welding/machining |
| **Spheroidizing** | Just below $A_1$ (~700 deg C), 15 to 25 h | Slow cool | **Spheroidite**; max **machinability** in high-C steel |
| **Homogenizing** | 1100 to 1200 deg C (below solidus) | Slow cool | Removes **coring** in castings by diffusion |
| **Patenting** | Austenitize, quench to molten lead (~500 deg C) | Air cool | Fine pearlite in wire rod before cold drawing |

*(ASM, Heat Treating; Callister, Transformations; Faires, Materials)*

**Box (pot) annealing** seals parts to limit oxidation; **bright annealing** uses a protective gas to prevent scale.

### 7.3 Normalizing

> [!info] Normalizing
> **Normalizing** heats steel **55 to 85 deg C (~100 deg F) above $A_3$ or $A_{\text{cm}}$**, holds to form uniform austenite, and **cools in still air**. Air cooling produces **finer pearlite**, higher strength and hardness, and slightly lower ductility than full annealing, and refines coarse grains from forging or welding while dissolving grain-boundary cementite networks in hypereutectoid steels. *(Callister, Transformations; Faires, Materials; ASM, Heat Treating)*

### 7.4 Hardening and quenching media

**Hardening** austenitizes steel ($A_3$ or $A_1 + 30$ to 50 deg C) and **quenches** faster than the critical cooling rate to form **martensite**. Plain carbon steels need at least **0.35 to 0.40 wt% C** to harden appreciably (SAE 1020 does not).

![[4.4-15-quench-media-and-stages.png|640]]
*Fig. 11. Left: cooling curves in still air ($H \approx 0.02$), quiet oil ($H \approx 0.3$), quiet water ($H \approx 1.0$) and quiet brine ($H \approx 2.0$). Right: the three liquid-quench stages. (Askeland, Heat Treatment; ASM, Heat Treating)*

A liquid quench has three stages: (A) **vapor blanket** (insulating gas film, slow cooling), (B) **nucleate boiling** (vapor film breaks up and rapid boiling extracts latent heat at the **maximum** rate), and (C) **liquid cooling** (slow convection below boiling). **Grossmann quench severity $H$** ranks media: **brine** ($H \approx 2.0$) > **water** ($H \approx 1.0$) > **oil** ($H \approx 0.3$) > **still air** ($H \approx 0.02$). **Slack quenching** (cooling slightly slower than $CR_M$) leaves pearlite or bainite mixed with martensite; **decarburization** is surface carbon loss in an oxidizing furnace.

> [!tip] Quick fact
> - Cold-worked **copper** is annealed by heating to cherry red and cooling in air or water (copper does not harden by quenching). **Tool steels** are hardened in water, oil or air depending on grade.

### 7.5 Tempering

**Tempering** (**drawing** or **strain drawing**) reheats quenched martensite **below $A_1$** (150 to 650 deg C) to relieve internal stresses and restore ductility and toughness as hardness drops.

![[4.4-13-hardness-carbon-and-tempering.png|640]]
*Fig. 12. Left: as-quenched martensite hardness vs. carbon content. Right: 1 h tempering curve for 0.80 wt% C steel; the shaded band marks tempered-martensite embrittlement (260 to 370 deg C). (Callister, Transformations; Askeland, Heat Treatment)*

> [!warning] Tempered-martensite embrittlement and temper embrittlement
> - **Tempered-martensite embrittlement:** occurs between **260 and 370 deg C** (500 to 700 deg F); impact toughness drops in this range, so it is avoided in practice.
> - **Temper embrittlement:** occurs in Cr-Ni/Cr-Mn alloy steels held in or cooled slowly through **375 to 575 deg C** due to impurity segregation at grain boundaries; prevented by Mo additions and rapid cooling after tempering.
> - **Snap temper:** quick ~150 to 200 deg C temper right after quenching to prevent cracking. **Double tempering** tempers any fresh martensite formed from retained austenite.
>
> *(ASM, Heat Treating; Askeland, Heat Treatment)*

### 7.6 Interrupted quenches: martempering and austempering

Conventional quenching cools the surface faster than the core and generates distortion and quench cracks. Two interrupted treatments avoid this:

![[4.4-09-martemper-austemper-paths.png|560]]
*Fig. 13. Cooling paths on a eutectoid TTT diagram for conventional quench, martempering and austempering. (Askeland, Heat Treatment; Callister, Transformations)*

| Process | Thermal path | Microstructure | Temper after? | Key advantage |
|---|---|---|---|---|
| **Martempering** | Quench just above $M_s$, equalize temperature, air cool through $M_s$ | **Martensite** | **Yes** | Surface and core transform together; minimal distortion |
| **Austempering** | Quench to bainite region (250 to 400 deg C), hold until 100 % complete | **Bainite** | **No** | High toughness at 45 to 55 HRC, low distortion |

*(Callister, Transformations; Askeland, Heat Treatment; ASM, Heat Treating)*

---

## 8. Hardenability and the Jominy end-quench test

### 8.1 Hardness vs. hardenability

Board questions frequently swap these two terms:
- **Maximum hardness** of a fully martensitic steel depends **almost exclusively on its carbon content** (rising rapidly up to ~0.6 wt% C and leveling near 65 HRC at 0.8 to 1.0 wt% C; Fig. 12, left). Alloying elements (Cr, Mo, Ni) do **not** raise the maximum martensite hardness significantly.
- **Hardenability** is the **ability of a steel to form martensite to a given depth** beneath the surface when quenched (the ease of hardening uniformly across a thick section). Hardenability depends primarily on **alloying elements** (Cr, Mo, Mn, Ni, B) and **austenite grain size** (coarser austenite grains reduce grain-boundary nucleation sites, shifting the TTT nose right and raising hardenability, though at the expense of toughness).

### 8.2 The Jominy end-quench test (ASTM A255)

The standard measure of hardenability is the **Jominy end-quench test**. A cylindrical bar (**25.4 mm / 1 in diameter, 100 mm / 4 in long**) is austenitized, placed vertically in a fixture, and quenched on its bottom face only by a **24 deg C water jet** from a **12.5 mm (0.5 in) orifice** with a **65 mm (2.5 in) free jet height**. After cooling, parallel flats are ground along the length and **Rockwell C (HRC) hardness** is measured at **1.5 mm (1/16 in) intervals** from the quenched end.

![[4.4-10-jominy-test-and-curves.png|640]]
*Fig. 14. Left: schematic Jominy end-quench fixture (25 mm diameter x 100 mm bar, 12.5 mm orifice, 24 deg C water jet at 65 mm free height). Right: typical hardenability curves for four 0.40 wt% C steels (AISI 1040, 8640, 4140, 4340), showing equal peak hardness at $x = 0$ but wide differences in depth of hardening. (Callister, Transformations)*

At the quenched end ($x = 0$), the cooling rate is ~300 deg C/s and all four 0.40 wt% C steels form 100 % martensite at ~56 to 58 HRC. Away from the quenched end, the cooling rate drops continuously: plain-carbon **1040** loses hardness rapidly within 5 mm (low hardenability), whereas **8640**, **4140**, and especially **4340** (Ni-Cr-Mo) retain high hardness deep into the bar.

> [!example] Worked Example 11. Reading a Jominy hardenability curve for section design
> **Problem.** Using the schematic Jominy curves in Fig. 14 for the four 0.40 wt% C steels (1040, 8640, 4140, 4340): (a) compare the Jominy distance at which each steel maintains at least **50 HRC**; (b) if the center of an oil-quenched shaft cools at the same rate as **20 mm** from the Jominy quenched end, what hardness does each steel achieve at the shaft center? *(board-style, Callister, Transformations)*
>
> **Basis.** Read directly from the plotted curves in Fig. 14.
>
> **(a) Maximum Jominy distance for $\ge 50$ HRC.**
>
> - **1040:** drops below 50 HRC at about **2 mm**.
> - **8640:** drops below 50 HRC at about **4 mm**.
> - **4140:** holds 50 HRC out to about **7.5 mm**.
> - **4340:** holds 50 HRC out to **40 mm**.
>
> **(b) Hardness at 20 mm from the quenched end (shaft center).**
>
> - **1040:** ~27 HRC (mostly pearlite).
> - **8640:** ~36 HRC.
> - **4140:** ~38 HRC.
> - **4340:** ~54 HRC (nearly all martensite).
>
> > [!success] Answer
> > (a) Depth to 50 HRC: 1040 (~2 mm) < 8640 (~4 mm) < 4140 (~7.5 mm) < 4340 (40 mm). (b) At 20 mm, **4340** (~54 HRC) hardens through to the shaft center, whereas **1040** (~27 HRC) transforms mostly to pearlite.

---

## 9. Surface and case hardening

Parts such as gears and shafts need a **hard, wear-resistant case** (55 to 62 HRC, ~550 to 700 HB) over a **tough core**. **Case hardening** achieves this either by diffusing carbon/nitrogen into the surface or by selectively heating and quenching the outer skin.

### 9.1 Diffusion-based case hardening

![[4.4-16-carburized-case-profile.png|540]]
*Fig. 15. Carbon profiles after carburizing 0.20 wt% C steel ($C_s = 1.0\ \text{wt\% C}$); case depth grows as $\sqrt{Dt}$ ([[Imperfections and Diffusion in Solids]]). (Callister, Diffusion; ASM, Heat Treating)*

| Process | Diffusing species | Base steel | Temperature and medium | Quench? | Case depth and hardness |
|---|---|---|---|---|---|
| **Carburizing** | Carbon | Low-C (0.10 to 0.25 % C) | **900 to 950 deg C** (1650 to 1750 deg F), carbonaceous medium | **Yes** | 0.5 to 2.0 mm; 55 to 62 HRC (550 to 700 HB) |
| **Nitriding** | Nitrogen | Alloy steel with Al, Cr, Mo, V (Nitralloy) | **500 to 550 deg C** (~950 deg F), **$\text{NH}_3$ gas**, below $A_1$ | **No** | 0.1 to 0.7 mm; 900 to 1100 HV; raises fatigue strength ($\ge 50\ \%$) |
| **Cyaniding** | C + N | Low-C steel | ~760 to 870 deg C (1550 deg F), molten **NaCN** bath | **Yes** | 0.05 to 0.25 mm; 55 to 60 HRC |
| **Carbonitriding** | C + N | Low- to medium-C | ~700 to 900 deg C, carburizing gas + $\text{NH}_3$ | **Yes** (oil) | 0.07 to 0.75 mm; 55 to 62 HRC |
| **Calorizing** | Aluminum | Steel | High temperature, Al-rich pack | No | $\text{Al}_2\text{O}_3$ oxidation barrier |

*(Faires, Materials; ASM, Heat Treating; Askeland, Heat Treatment)*

### 9.2 Selective surface heating: flame and induction hardening

When the steel already contains **0.40 to 0.60 wt% C**, only the surface is heated rapidly above $A_3$ and water-quenched; the core stays in its original annealed or normalized state. **Flame hardening** uses an oxy-fuel torch plus water spray; **induction hardening** uses a high-frequency AC coil whose eddy-current skin depth $\delta$ is:

$$\delta = \sqrt{\frac{\rho}{\pi f \mu_r \mu_0}}$$

with $\mu_0 = 4\pi \times 10^{-7}\ \text{H/m}$ and $f \propto 1/D^2$ for geometrically similar bars.

> [!example] Worked Example 12. Induction-hardening skin depth
> **Problem.** Hot nonmagnetic steel ($\rho = 1.0 \times 10^{-6}\ \Omega\cdot\text{m}$, $\mu_r = 1$) is induction-heated. Find $\delta$ at $10\ \text{kHz}$ and $1\ \text{kHz}$, and the frequency ratio to halve $\delta$. *(board-style, ASM, Heat Treating)*
>
> **Basis.** $\mu_0 = 4\pi \times 10^{-7}\ \text{H/m}$; $\delta = \sqrt{\rho / (\pi f \mu_r \mu_0)}$.
>
> **(a)** At $10\ \text{kHz}$: $\delta = \sqrt{\dfrac{1.0 \times 10^{-6}\ \Omega\cdot\text{m}}{\pi (10^4\ \text{s}^{-1})(1)(4\pi \times 10^{-7}\ \text{H/m})}} = 5.03 \times 10^{-3}\ \text{m} = 5.03\ \text{mm}$. At $1\ \text{kHz}$: $\delta = 15.9\ \text{mm}$.
>
> **(b)** $f_2/f_1 = (\delta_1/\delta_2)^2 = (1/0.5)^2 = 4$.
>
> > [!success] Answer
> > (a) $\delta = 5.03\ \text{mm}$ at 10 kHz, $15.9\ \text{mm}$ at 1 kHz. (b) **4 times** the frequency.

---

## 10. Precipitation (age) hardening and maraging

### 10.1 Conditions and three-step sequence

Nonferrous alloys such as **Duralumin** (Al-Cu) harden by **precipitation (age) hardening**, which requires a **solvus line whose solid solubility decreases with decreasing temperature** (in Al-Cu, 5.65 wt% Cu at 548 deg C dropping to ~0 wt% Cu at 25 deg C).

![[4.4-14-precipitation-hardening.png|640]]
*Fig. 16. Left: Al-rich end of Al-Cu showing solution treatment (500 to 540 deg C) and aging (130 to 190 deg C). Right: aging curves; higher temperature peaks sooner at a lower peak, then overages. (Callister, Transformations)*

1. **Solution heat treatment:** heat into the $\alpha$ field (~500 to 540 deg C) to dissolve $\theta$ ($\text{CuAl}_2$).
2. **Quenching:** cool rapidly to trap a soft, ductile **supersaturated solid solution**.
3. **Aging:** hold at room temperature (**natural aging**) or 130 to 190 deg C (**artificial aging**) to form fine coherent precipitates (**GP zones**) that block dislocations. Excessive time or temperature causes **overaging** into coarse $\text{CuAl}_2$, lowering hardness.

> [!example] Worked Example 13. Equilibrium precipitate fraction in Al-4 wt% Cu
> **Problem.** Verify the Cu content of $\text{CuAl}_2$ ($A_{\text{Cu}} = 63.546$, $A_{\text{Al}} = 26.982$) and find the equilibrium mass fraction of $\theta$ in Al-4.0 wt% Cu at 25 deg C ($C_\alpha \approx 0$). *(after Callister, Phase Diagrams)*
>
> **Step 1.** $\text{wt\% Cu in }\theta = \dfrac{63.546}{63.546 + 2(26.982)} \times 100 = 54.08\ \text{wt\% Cu}\ (\approx 54.1\ \text{wt\% Cu})$.
>
> **Step 2.** $W_\theta = \dfrac{4.0 - 0}{54.1 - 0} = 0.0739\ (7.4\ \%)$.
>
> > [!success] Answer
> > $\text{CuAl}_2$ is **54.1 wt% Cu**; Al-4 wt% Cu at 25 deg C contains **7.4 % $\theta$** by mass.

### 10.2 Maraging steels

**Maraging steels** (< 0.03 wt% C, ~18 wt% Ni plus Co, Mo, Ti, Al) air-cool from solution treatment to soft **Fe-Ni lath martensite** (~30 HRC), then age at **480 deg C for 3 to 6 h** to precipitate $\text{Ni}_3\text{Ti}$ and $\text{Ni}_3\text{Mo}$ (1400 to 2400 MPa yield strength, minimal distortion). *(Askeland, Heat Treatment; ASM, Heat Treating)*

---
## 11. Self-checks

> [!question]- 1. A slow-cooled plain carbon steel has 60 % pearlite and 40 % proeutectoid ferrite by mass. Is it hypoeutectoid or hypereutectoid, and what is its approximate carbon content?
> > [!success]- Answer
> > It is **hypoeutectoid**, because proeutectoid ferrite only forms below 0.76 wt% C. Using $C_0 = 0.022 + 0.60(0.76 - 0.022) = 0.465\ \text{wt\% C}$ (about 0.46 % C).

> [!question]- 2. Why does a hypereutectoid steel (say 1.1 wt% C) get full-annealed just above $A_1$ (about 760 deg C) rather than above $A_{\text{cm}}$ (about 860 deg C), whereas normalizing heats it above $A_{\text{cm}}$?
> > [!success]- Answer
> > Heating above $A_{\text{cm}}$ and furnace cooling would re-precipitate a continuous, brittle proeutectoid cementite network along the austenite grain boundaries. Full annealing above $A_1$ leaves spheroidized/globular carbides in austenite so slow cooling avoids a continuous brittle network. Normalizing heats above $A_{\text{cm}}$ to dissolve the old network, then cools fast enough in still air to prevent a thick network from reforming.

> [!question]- 3. Two 0.40 wt% C steels, AISI 1040 and AISI 4340, are both quenched in water to 100 % martensite at the surface. Which has the higher surface hardness, and why do their hardnesses differ at the center of a 50 mm bar?
> > [!success]- Answer
> > Both have essentially the **same** surface hardness (~56 to 58 HRC), because maximum martensite hardness depends on carbon content (0.40 wt% C), not alloying elements. At the center of a 50 mm bar, cooling is much slower: 1040 has low hardenability and transforms to soft pearlite, whereas 4340 (Ni-Cr-Mo) has a shifted CCT nose and stays martensitic.

> [!question]- 4. Why does austempering require no subsequent tempering, whereas martempering does?
> > [!success]- Answer
> > Austempering transforms austenite isothermally into **lower bainite**, which already has dispersed carbides and good toughness. Martempering cools through $M_s$ to form **untempered BCT martensite**, which is still brittle and must be tempered to restore toughness.

> [!question]- 5. A 2024 aluminum alloy (Al-Cu) is solution-treated at 500 deg C and quenched in water, then immediately tested for hardness. Why is it still soft right after quenching, and what happens if it is aged too long at 190 deg C?
> > [!success]- Answer
> > Quenching traps copper in a supersaturated solid solution without precipitates yet, so dislocations still glide easily. Holding at 190 deg C precipitates fine coherent zones that peak in hardness; holding too long causes **overaging** into coarse equilibrium $\text{CuAl}_2$ and hardness drops.

> [!question]- 6. Which case-hardening process produces the least part distortion and requires no quench among carburizing, cyaniding and nitriding?
> > [!success]- Answer
> > **Nitriding**, because it runs at 500 to 550 deg C (below $A_1$); no austenite forms.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Most board questions in this topic are **identification** (Pattern 6); the quantitative problems fall into five quick patterns (Patterns 1 to 5).

**Pattern 1. Lever rule on any two-phase field (Cu-Ni, Pb-Sn, white cast iron)**

- **Spot it:** overall composition $C_0$, temperature $T$, "mass fraction" or "amount of phase $\alpha$ and $\beta$".
- **3-Minute Steps:**
  1. Read tie-line endpoints $C_\alpha$ and $C_\beta$ at temperature $T$.
  2. Fraction of $\alpha$ uses the **opposite** arm: $W_\alpha = (C_\beta - C_0)/(C_\beta - C_\alpha)$.
  3. $W_\beta = 1 - W_\alpha$.
  4. Check: $W_\alpha C_\alpha + W_\beta C_\beta = C_0$.
- **Traps & conventions:** swapping the lever arms; confusing mass fraction with volume fraction (volume needs phase densities $\rho_\alpha, \rho_\beta$).
- **Sanity check:** the phase whose boundary is closer to $C_0$ has the larger fraction.

**Pattern 2. Steel microconstituents and carbon content from a micrograph**

- **Spot it:** plain carbon steel wt% C, "proeutectoid ferrite", "proeutectoid cementite", "pearlite", or "% pearlite given, find % C".
- **3-Minute Steps:**
  1. Anchors: $C_\alpha = 0.022$, $C_p = 0.76$ (or $0.80$ if the problem uses 0.80), $C_{\text{cem}} = 6.70$ wt% C.
  2. If $C_0 < 0.76$ (hypoeutectoid): $W_{\alpha'} = (0.76 - C_0)/(0.76 - 0.022)$ and $W_p = 1 - W_{\alpha'}$.
  3. If $C_0 > 0.76$ (hypereutectoid): $W_{\text{cem}'} = (C_0 - 0.76)/(6.70 - 0.76)$ and $W_p = 1 - W_{\text{cem}'}$.
  4. Total $\alpha$ and $\text{Fe}_3\text{C}$ always use the **full** tie line $(0.022\text{ to }6.70)$.
  5. Reverse (given $W_p$ in hypoeutectoid steel): $C_0 = 0.022 + W_p(0.76 - 0.022)$.
- **Traps & conventions:** using $6.70$ instead of $0.76$ for proeutectoid ferrite; confusing "total ferrite" with "proeutectoid ferrite".
- **Sanity check:** pearlite itself is ~89 % $\alpha$ and ~11 % $\text{Fe}_3\text{C}$; 0.40 % C steel is roughly half ferrite and half pearlite.

**Pattern 3. Nucleation ($r^*$, $\Delta G^*$) and Avrami kinetics ($y = 1 - \exp(-kt^n)$)**

- **Spot it:** "critical radius", "undercooling $\Delta T$", "fraction transformed", "half-time $t_{0.5}$".
- **3-Minute Steps:**
  1. $r^* = 2\gamma T_m / (\Delta H_f \Delta T)$ with $T_m$ and $\Delta T$ in K.
  2. Avrami: find $k = -\ln(1 - y_1)/t_1^n$; then $t_2 = [-\ln(1 - y_2)/k]^{1/n}$.
  3. Arrhenius rate: $Q = R\ln(t_{0.5,1}/t_{0.5,2})/(1/T_1 - 1/T_2)$ with $T$ in K.
- **Traps & conventions:** forgetting $T_m$ in K; using $\log_{10}$ instead of $\ln$; using $y$ instead of $1 - y$.
- **Sanity check:** $r^*$ for metals is ~1 to 3 nm; $t_{0.90}$ is roughly 1.5 to 2 times $t_{0.5}$ for $n = 2$ to $3$.

**Pattern 4. Andrews $M_s$ and induction skin depth**

- **Spot it:** "martensite start temperature" with alloy wt%, or "induction hardening frequency / depth".
- **3-Minute Steps:**
  1. $M_s = 539 - 423\,\text{C} - 30.4\,\text{Mn} - 17.7\,\text{Ni} - 12.1\,\text{Cr} - 7.5\,\text{Mo}$ (deg C).
  2. Skin depth: $\delta = \sqrt{\rho/(\pi f \mu_r \mu_0)}$, or ratio $f_2/f_1 = (\delta_1/\delta_2)^2$.
- **Traps & conventions:** using fractional wt% instead of percent in $M_s$; forgetting $\mu_0 = 4\pi \times 10^{-7}\ \text{H/m}$.
- **Sanity check:** $M_s$ for 0.40 % C steels is 300 to 350 deg C; for 0.80 % C steel it is ~200 deg C.

**Pattern 5. Recognition of phases, temperatures and processes (most common)**

| Question keyword or description | Board answer |
|---|---|
| Softest, ductile BCC iron phase; max 0.022 % C (~50 to 80 HB) | **Ferrite ($\alpha$-iron)** |
| FCC iron phase; max 2.14 % C; nonmagnetic; 912 to 1394 deg C | **Austenite ($\gamma$-iron)** |
| Hard, brittle compound $\text{Fe}_3\text{C}$ (6.70 % C; up to 1400 HB) | **Cementite** |
| Lamellar mixture of $\alpha$ + $\text{Fe}_3\text{C}$ at 0.76 % C (0.8 % C), 727 deg C | **Pearlite** |
| Eutectic mixture of $\gamma$ + $\text{Fe}_3\text{C}$ at 4.30 % C, 1147 deg C | **Ledeburite** |
| Supersaturated BCT solid solution from rapid quench; hardest constituent | **Martensite** |
| Acicular/feathery $\alpha$ + carbide formed at 250 to 500 deg C (400 to 800 deg F) | **Bainite** (by **austempering**) |
| Globular $\text{Fe}_3\text{C}$ in ferrite; improves **machinability** of high-C steel | **Spheroidite** (by **spheroidizing**) |
| Temperature where $\alpha$-iron loses ferromagnetism | **Curie temperature** (768 to 770 deg C) |
| Heat above $A_3$/$A_1$, **furnace cool** to soften and relieve stress | **Full annealing** |
| Heat ~100 deg F (55 to 85 deg C) above $A_3$/$A_{\text{cm}}$, **cool in still air** | **Normalizing** |
| Reheat quenched steel below $A_1$ (**drawing**) to reduce brittleness | **Tempering** |
| Interrupted quench: hold just above $M_s$, then air cool through $M_s$ | **Martempering** |
| Property determining **depth** of hardening (measured by **Jominy** test) | **Hardenability** (max hardness depends on **carbon content**) |
| Surface C increased at 900 to 950 deg C, then quenched | **Carburizing** |
| Surface N added in **ammonia** gas at 500 to 550 deg C (950 deg F), **no quench** | **Nitriding** |
| Surface C + N from molten NaCN salt bath / gas atmosphere | **Cyaniding** (salt) / **Carbonitriding** (gas) |
| Solution treat + quench + age (Duralumin / Al-Cu); needs falling solvus | **Precipitation (age) hardening** |

---

## Appendix A. Formula sheet

**Equilibrium and lever rule**

| Quantity | Relation | Symbols and units |
|---|---|---|
| Gibbs phase rule | $P + F = C + N$ ($N = 1$ at fixed pressure) | $P$ phases, $C$ components, $F$ degrees of freedom |
| Lever rule (mass fraction) | $W_\alpha = \dfrac{C_\beta - C_0}{C_\beta - C_\alpha}$, $W_\beta = 1 - W_\alpha$ | $C_0$ alloy wt%, $C_\alpha, C_\beta$ tie-line ends |
| Volume fraction | $V_\alpha = \dfrac{W_\alpha/\rho_\alpha}{W_\alpha/\rho_\alpha + W_\beta/\rho_\beta}$ | $\rho_\alpha, \rho_\beta$ phase densities, g/cm$^3$ |
| Phase density (from wt%) | $\rho_{\text{phase}} = \dfrac{100}{C_1/\rho_1 + C_2/\rho_2}$ | $C_1, C_2$ wt% of components in the phase |
| Proeutectoid $\alpha$ (hypoeutectoid) | $W_{\alpha'} = \dfrac{0.76 - C_0}{0.76 - 0.022}$ | $0.022 < C_0 < 0.76$ wt% C |
| Proeutectoid $\text{Fe}_3\text{C}$ (hypereutectoid) | $W_{\text{Fe}_3\text{C}'} = \dfrac{C_0 - 0.76}{6.70 - 0.76}$ | $0.76 < C_0 < 2.14$ wt% C |

**Nucleation, growth and transformations**

| Quantity | Relation | Symbols and units |
|---|---|---|
| Critical radius (homogeneous) | $r^* = \dfrac{2\gamma T_m}{\Delta H_f\,\Delta T}$ | $\gamma$ J/m$^2$, $T_m, \Delta T$ K, $\Delta H_f$ J/m$^3$, $r^*$ m |
| Nucleation barrier (homogeneous) | $\Delta G^* = \dfrac{16\pi\gamma^3 T_m^2}{3(\Delta H_f)^2(\Delta T)^2}$ | $\Delta G^*$ J |
| Heterogeneous barrier | $\Delta G^*_{\text{het}} = \Delta G^*_{\text{hom}}\,\dfrac{(2+\cos\theta)(1-\cos\theta)^2}{4}$ | $\theta$ wetting angle |
| Avrami equation | $y = 1 - \exp(-kt^n)$ | $y$ fraction transformed, $t$ s, $n$ exponent |
| Transformation rate | $r = \dfrac{1}{t_{0.5}} = A\exp\left(-\dfrac{Q}{RT}\right)$ | $t_{0.5}$ half-time (s), $Q$ J/mol, $T$ K |
| Martensite start (Andrews) | $M_s = 539 - 423\,\text{C} - 30.4\,\text{Mn} - 17.7\,\text{Ni} - 12.1\,\text{Cr} - 7.5\,\text{Mo}$ | $M_s$ deg C, compositions in wt% |
| Induction skin depth | $\delta = \sqrt{\dfrac{\rho}{\pi f \mu_r \mu_0}}$ | $\rho$ $\Omega\cdot\text{m}$, $f$ Hz, $\mu_0 = 4\pi\times 10^{-7}$ H/m |

---

## Appendix B. Board traps

1. **Swapping lever-rule arms.** The fraction of $\alpha$ is the arm on the **$\beta$ side** $(C_\beta - C_0)$ divided by the full tie line, not $(C_0 - C_\alpha)$.
2. **Proeutectoid ferrite vs. total ferrite.** Proeutectoid ferrite uses the $(0.022, 0.76)$ tie line; total ferrite uses the $(0.022, 6.70)$ tie line.
3. **Eutectoid vs. eutectic on Fe-Fe$_3$C.** **Eutectoid** is 0.76 wt% C at 727 deg C ($\gamma \to \alpha + \text{Fe}_3\text{C}$, pearlite); **eutectic** is 4.30 wt% C at 1147 deg C ($L \to \gamma + \text{Fe}_3\text{C}$, ledeburite).
4. **Hardness vs. hardenability.** Maximum martensite hardness depends on **carbon content**; **hardenability** (depth of hardening) depends on **alloying elements** and austenite grain size.
5. **Martensite is athermal and diffusionless.** Holding longer at a temperature below $M_s$ does not form more martensite; only cooling closer to $M_f$ does.
6. **Normalizing vs. full annealing.** Full annealing cools in the **furnace** (softer, coarser pearlite); normalizing cools in **still air** (finer pearlite, slightly harder and stronger, does **not** maximize ductility).
7. **Austempering vs. martempering.** Austempering forms **bainite** and needs **no tempering**; martempering forms **martensite** and **must be tempered**.
8. **Nitriding requires no quench.** Carried out at 500 to 550 deg C (below $A_1$); carburizing (900 to 950 deg C) and cyaniding require quenching.
9. **Induction hardening requires medium-C steel.** Induction and flame hardening do not add carbon; the steel must already have ~0.40 to 0.60 wt% C.
10. **Precipitation hardening condition.** The phase diagram must have a **solvus line with decreasing solubility as temperature drops** (a horizontal or rising solvus cannot precipitation-harden).
11. **Curie temperature vs. $A_1$.** Pure iron loses ferromagnetism at **768 to 770 deg C**; the eutectoid temperature $A_1$ is **727 deg C** (723 deg C in older texts).
12. **Celsius in Arrhenius and nucleation.** $T_m$, $T$ and $kT$ in nucleation and transformation rate equations must be in **kelvin**; $\Delta T$ has the same magnitude in K and deg C.

---

## Appendix C. Source index

This pack was compiled from standard materials-science and machine-design textbooks cited by chapter title. Page numbers were not checked in the cloud and none is given.

| Source | Part used | Section |
|---|---|---|
| Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, Phase Diagrams | Gibbs phase rule, Cu-Ni, Pb-Sn, lever rule, coring, Fe-Fe$_3$C, lever rule in steels and cast irons | 1 to 4 |
| Callister and Rethwisch, Phase Transformations in Metals | Nucleation, Avrami kinetics, TTT/CCT diagrams, pearlite, bainite, martensite, tempering, hardenability, precipitation hardening | 5 to 10 |
| Askeland, *The Science and Engineering of Materials*, Phase Diagrams; Heat Treatment | Solidification, Andrews $M_s$, martempering, austempering, maraging, temper embrittlement | 3 to 7, 10 |
| Smith and Hashemi, *Foundations of Materials Science and Engineering* | Equilibrium diagrams, solid-state heat treatment | 1 to 7 |
| Faires, *Design of Machine Elements*, materials chapter | Board-standard definitions of annealing, normalizing, hardening, tempering, case hardening | 4, 7, 9 |
| *ASM Handbook*, Volume 4, Heat Treating | Process temperature windows, quench stages, induction skin depth, maraging | 4, 7, 9, 10 |

[^curie-723]: Pure $\alpha$-iron loses ferromagnetism at the Curie temperature of 768 deg C (rounded to 770 deg C in some books). A few older board reviewers quote "below 723 deg C" for ferromagnetic $\alpha$-iron by conflating the Curie line ($A_2$) with the older eutectoid temperature ($A_1 = 723$ deg C). *(Callister, Phase Diagrams; Faires, Materials)*
[^pearlite-c]: Modern editions of Callister place the Fe-Fe$_3$C eutectoid at **0.76 wt% C and 727 deg C** (with $\alpha$ max 0.022 wt% C and $\gamma$ max 2.14 wt% C). Older texts and many Philippine board reviewers use **0.80 wt% C and 723 deg C** (with $\alpha$ max 0.025 wt% C and $\gamma$ max 2.0 wt% C). Numerical answers differ by less than 2 percentage points. *(Callister, Phase Diagrams; Faires, Materials)*
[^cementite-appearance]: Under optical microscopy with nital etching, ferrite is light and fine pearlite shows dark cementite lamellae; massive proeutectoid or eutectic cementite in white cast iron appears bright white. *(Callister, Phase Diagrams)*
[^temp-units]: Stress-relief temperatures in Philippine board reviewers are often quoted in degrees Fahrenheit from older cast-iron and cast-steel practice (**450 to 550 deg F**, ~230 to 290 deg C), whereas structural steel weldments are typically stress-relieved at **540 to 650 deg C** (1000 to 1200 deg F). *(Faires, Materials; ASM, Heat Treating)*
