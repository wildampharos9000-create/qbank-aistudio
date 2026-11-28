---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Reactions & stoichiometry"
  - "Gases & formulas"
  - "Solutions, acids & bases"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 17 Chemistry (book pp. 482-486, 488-505)"
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.1)"
tags:
  - Chemistry
  - Stoichiometry
  - Chemical-equations
  - Gases-and-formulas
  - Solutions
---

# Chemical Equations, Stoichiometry, Gases, and Solutions

> [!abstract] Overview
> - **Section 1 (Formula Weight and the Mole Concept):** Distinguishes formula weight from molecular weight and connects mass, moles, particle counts, condensed-phase volume, and gas volume through Avogadro's number (Capote Worked Examples on water, carbon dioxide, and aluminum).
> - **Section 2 (Chemical Formulas, Balancing Equations, and Reaction Types):** Covers criss-cross formula writing, common polyatomic ions and industrial names, state symbols, equation balancing, and all five reaction classes including the metal and halogen activity series.
> - **Section 3 (Stoichiometry, Limiting Reactants, and Percent Yield):** Develops percent composition, empirical and molecular formulas, mole-to-mole and mass-to-mass calculations, limiting-reactant accounting, and theoretical versus actual yield.
> - **Section 4 (Ideal and Real Gases):** Derives the ideal gas relations, STP molar volume conventions ($1\text{ atm}$ versus $1\text{ bar}$), gas density and molar mass identification, Dalton's partial pressures, Graham's effusion law, and van der Waals real-gas deviations.
> - **Section 5 (Solutions, Concentration Units, and Colligative Properties):** Covers saturation and precipitation, mass percent, molarity (correcting Capote's printed box errors), molality, normality, mole fraction, ppm/ppb, dilution, and freezing-point depression / frigorific mixtures.
> - **Worked Examples & Solving Guide:** Includes 10 Python-verified worked examples (all 10 Capote calculations plus gas identification, solution conversion, and antifreeze colligative problems), 7 self-checks, and a under-3-minute board-exam solving guide.

**Sources.** Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Ch. 17: Chemistry, book pp. 482–486 and 488–505 (`Capote & Mandawe`); Chemistry for Engineers Curriculum Spine, Section 10.1 (`MESL Roadmap`).

**How to read this pack.** Sections 1 through 3 build the quantitative accounting of atoms and reactions from single formulas up to limiting-reactant yield. Section 4 extends mole accounting to compressible gases, and Section 5 extends it to liquid mixtures and colligative temperature shifts. Work every example line by line with units carried through before trying the self-checks in Section 6.

**Assumed background.** Atomic structure, atomic number $Z$, mass number $A$, isotopic atomic weights, periodic groupings, and ionic versus covalent bonding from [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]].

---

## 1. Formula Weight, Molecular Weight, and the Mole Concept

Chemical equations count particles—atoms, molecules, or ions—whereas laboratory balances and plant scales measure mass or volume. To translate between a balanced equation and a weighable sample, chemistry uses formula weights and the mole.

> [!info] Formula Weight vs. Molecular Weight
> **Formula weight (FW)** is the sum of the atomic weights of all atoms shown in a compound's chemical formula, expressed in atomic mass units ($\text{amu}$ or $\text{u}$). **Molecular weight (MW)** is the corresponding sum for a discrete covalent molecule such as sucrose ($\text{C}_{12}\text{H}_{22}\text{O}_{11}$), ethanol ($\text{C}_2\text{H}_5\text{OH}$), or carbon monoxide ($\text{CO}$).
>
> Ionic compounds form extended three-dimensional crystal lattices rather than isolated molecules, so "formula weight" is strictly accurate for ionic salts like $\text{NaCl}$ and $\text{Ca(NO}_3)_2$, while "molecular weight" applies only to molecular (covalent) substances. In engineering practice, formula weight and **molar mass** ($M$, in $\text{g/mol}$ or $\text{kg/kmol}$) are used across both bonding types.
>
> Formula: $M = \sum_i \nu_i A_{r,i}$
>
> Units: $\text{amu}$ per entity, numerically equal to $\text{g/mol}$ (and $\text{kg/kmol}$)
>
> *(Capote & Mandawe pp. 482–483)*

> [!tip] Quick fact
> One mole of any substance contains $6.022 \times 10^{23}$ elementary entities, and its mass in grams equals its formula weight in $\text{amu}$. *(Capote & Mandawe p. 483)*

> [!info] The Mole and Avogadro's Number
> The **mole ($\text{mol}$)** is the SI unit of amount of substance. One mole contains exactly $N_A = 6.02214076 \times 10^{23}$ elementary entities (atoms, molecules, ions, or formula units), known as **Avogadro's number** ($6.022 \times 10^{23}\text{ mol}^{-1}$ to four significant figures).[^avogadro]
>
> Formula: $n = \frac{m}{M} = \frac{N}{N_A}$
>
> Units: $n$ in $\text{mol}$ (or $\text{kmol}$); $m$ in $\text{g}$ (or $\text{kg}$); $M$ in $\text{g/mol}$ (or $\text{kg/kmol}$)
>
> Example: $1\text{ mol}$ of $\text{CO}_2$ has a mass of $44.01\text{ g}$ and contains $6.022 \times 10^{23}$ molecules.
>
> *(Capote & Mandawe p. 483; SI 2019 redefinition)*

Because $1\text{ mol}$ links directly to mass (via molar mass $M$), particle count (via $N_A$), condensed-phase volume (via density $\rho = m/V$), solution volume (via molarity), and gas volume (via the ideal gas law or STP molar volume $V_m$), **every quantitative conversion passes through moles**.

![[chem-2-01-mole-conversions.png|520]]
*The mole ($n$) acts as the central conversion hub linking mass, particle count, solid/liquid density volume, solution volume, and gas volume. (Constructed from Capote & Mandawe pp. 483–486.)*

In engineering calculations, keep track of the basis: $1\text{ mol}$ ($\text{g-mol}$) pairs with grams and $N_A = 6.022 \times 10^{23}\text{ mol}^{-1}$, whereas $1\text{ kmol}$ ($\text{kg-mol}$) pairs with kilograms ($M$ has the same numerical value in $\text{g/mol}$ and $\text{kg/kmol}$). For example, the mass of a single hydrogen atom ($M_{\text{H}} \approx 1.0\text{ g/mol}$) is $m_{\text{atom}} = \frac{1.0\text{ g/mol}}{6.022 \times 10^{23}\text{ atoms/mol}} = 1.66 \times 10^{-24}\text{ g/atom}$.

> [!example] Worked Example 1. Formula Weight of Water (Capote & Mandawe pp. 482–483)
> Calculate the formula weight of water, $\text{H}_2\text{O}$. *(Capote & Mandawe pp. 482–483)*
>
> **Basis:** Standard integer atomic weights used in Capote ($\text{H} = 1\text{ amu}$, $\text{O} = 16\text{ amu}$).
>
> **Step 1: Count atoms per formula unit and multiply by atomic weights.**
> $$\text{H}: 2 \times 1\text{ amu} = 2\text{ amu}$$
> $$\text{O}: 1 \times 16\text{ amu} = 16\text{ amu}$$
>
> **Step 2: Sum the contributions.**
> $$\text{FW}(\text{H}_2\text{O}) = 2 + 16 = 18\text{ amu}\quad (18.015\text{ g/mol using exact atomic weights})$$
>
> > [!success] Answer
> > $\text{FW}(\text{H}_2\text{O}) = \mathbf{18\text{ amu}}$

> [!example] Worked Example 2. Counting Molecules from Mass (Capote & Mandawe pp. 483–484)
> Calculate the number of molecules in $24.5\text{ g}$ of carbon dioxide, $\text{CO}_2$. *(Capote & Mandawe pp. 483–484)*
>
> **Basis:** $\text{C} = 12\text{ g/mol}$, $\text{O} = 16\text{ g/mol}$, $N_A = 6.02 \times 10^{23}\text{ mol}^{-1}$ (Capote convention).
>
> **Step 1: Compute the molar mass of $\text{CO}_2$.**
> $$M_{\text{CO}_2} = 1(12) + 2(16) = 44\text{ g/mol}$$
>
> **Step 2: Convert mass to moles, then moles to molecules.**[^co2-typo]
> $$N_{\text{CO}_2} = \left(24.5\text{ g CO}_2\right) \times \left(\frac{1\text{ mol CO}_2}{44\text{ g CO}_2}\right) \times \left(\frac{6.02 \times 10^{23}\text{ molecules CO}_2}{1\text{ mol CO}_2}\right) = 3.352 \times 10^{23}\text{ molecules}$$
>
> Using $N_A = 6.022 \times 10^{23}\text{ mol}^{-1}$ gives $3.353 \times 10^{23}$ molecules, which also rounds to $3.35 \times 10^{23}$.
>
> > [!success] Answer
> > $N_{\text{CO}_2} = \mathbf{3.35 \times 10^{23}\text{ molecules}}$

> [!example] Worked Example 3. Volume Occupied by a Given Atom Count (Capote & Mandawe pp. 484–485)
> Calculate the volume in $\text{cm}^3$ occupied by $3.5 \times 10^{26}$ atoms of aluminum if the density of $\text{Al}$ is $2.70\text{ g/cm}^3$ and its atomic weight is $27\text{ g/mol}$. *(Capote & Mandawe pp. 484–485)*
>
> **Basis:** $M_{\text{Al}} = 27\text{ g/mol}$, $\rho_{\text{Al}} = 2.70\text{ g/cm}^3$, $N_A = 6.02 \times 10^{23}\text{ atoms/mol}$.
>
> **Step 1: Convert atoms to moles.**
> $$n_{\text{Al}} = \frac{3.5 \times 10^{26}\text{ atoms Al}}{6.02 \times 10^{23}\text{ atoms/mol}} = 581.40\text{ mol Al}$$
>
> **Step 2: Convert moles to mass in grams.**[^al-gal]
> $$m_{\text{Al}} = 581.40\text{ mol Al} \times 27\text{ g/mol} = 15{,}697.7\text{ g Al}$$
>
> **Step 3: Convert mass to volume using density.**
> $$V_{\text{Al}} = \frac{15{,}697.7\text{ g}}{2.70\text{ g/cm}^3} = 5{,}814.0\text{ cm}^3 = 5.81 \times 10^3\text{ cm}^3$$
>
> Using $N_A = 6.022 \times 10^{23}\text{ mol}^{-1}$ and $M_{\text{Al}} = 26.9815\text{ g/mol}$ yields $5{,}808\text{ cm}^3$ ($5.81 \times 10^3\text{ cm}^3$).
>
> > [!success] Answer
> > $V_{\text{Al}} = \mathbf{5.81 \times 10^3\text{ cm}^3}$

---

## 2. Chemical Formulas, Balancing Equations, and Reaction Types

A **chemical equation** is a shorthand representation of a chemical reaction that uses chemical formulas to show the reactants on the left and the products on the right *(Capote & Mandawe p. 488)*.

### 2.1 Writing Ionic Formulas and Polyatomic Ions

Ionic compounds must be electrically neutral overall: the total positive charge of the cations equals the total negative charge of the anions. The **criss-cross rule** converts ion charges into subscripts directly:

1. Write the cation symbol first and the anion symbol second, each with its charge.
2. Cross the magnitude of each ion's charge to become the subscript of the partner ion.
3. Drop the signs, omit a subscript of $1$, and divide both subscripts by their greatest common divisor to reduce to the simplest empirical ratio *(Capote & Mandawe pp. 488–489)*.

When more than one polyatomic ion is needed, enclose the polyatomic ion in parentheses before writing the subscript outside; for example, calcium nitrate is $\text{Ca(NO}_3)_2$, never $\text{CaNO}_{32}$.

| Ion Name | Formula | Charge | Ion Name | Formula | Charge |
|---|---|---|---|---|---|
| Ammonium | $\text{NH}_4^+$ | $+1$ | Sulfate | $\text{SO}_4^{2-}$ | $-2$ |
| Hydroxide | $\text{OH}^-$ | $-1$ | Sulfite | $\text{SO}_3^{2-}$ | $-2$ |
| Nitrate | $\text{NO}_3^-$ | $-1$ | Carbonate | $\text{CO}_3^{2-}$ | $-2$ |
| Nitrite | $\text{NO}_2^-$ | $-1$ | Hydrogen carbonate (bicarbonate) | $\text{HCO}_3^-$ | $-1$ |
| Chlorate | $\text{ClO}_3^-$ | $-1$ | Phosphate | $\text{PO}_4^{3-}$ | $-3$ |

> [!tip] Quick fact
> Common industrial and board-exam names to memorize: **muriatic acid** = aqueous hydrochloric acid $\text{HCl}(aq)$; **dry ice** = solid carbon dioxide $\text{CO}_2(s)$; **ozone** = $\text{O}_3$ (triatomic oxygen); **dichlorodifluoromethane (R-12)** = $\text{CCl}_2\text{F}_2$; **methylene chloride (dichloromethane)** = $\text{CH}_2\text{Cl}_2$. *(MESL/PIPE Reference; Capote & Mandawe)*

> [!warning] Formula Trap: Methylene Chloride vs. Chloroform
> Methylene chloride is $\text{CH}_2\text{Cl}_2$ (two hydrogen atoms, two chlorine atoms, consistent with carbon's valence of $4$). Older board reviewers occasionally misprint it as `CH2CL3`, which violates carbon's tetravalency; chloroform is $\text{CHCl}_3$. Always check that carbon has four total single-bond equivalents.

### 2.2 State Symbols and Balancing Chemical Equations

Equations carry physical-state labels after each formula: $(g)$ or $\uparrow$ for gas, $(l)$ (often printed $(L)$ in older books) for liquid, $(s)$ or $\downarrow$ for a solid or precipitate, and $(aq)$ for an aqueous (water) solution.[^h2so4-case] A triangle $\Delta$ placed over the reaction arrow ($\xrightarrow{\Delta}$) indicates heating, and a double arrow ($\rightleftharpoons$) indicates a reversible equilibrium *(Capote & Mandawe p. 490)*.

Balancing obeys the **Law of Conservation of Mass**: every atom entering on the reactant side must appear on the product side. **Never change subscripts inside a chemical formula to balance an equation**, because doing so changes the identity of the substance. Only adjust the stoichiometric **coefficients** placed in front of each formula.

For simple equations, the **trial-and-error (inspection) method** works directly: count atoms of each element on both sides, balance metals and unique elements first, balance polyatomic ions as intact groups if they stay unchanged, balance $\text{H}$ and $\text{O}$ last, and verify that all coefficients are whole numbers with no common factor *(Capote & Mandawe p. 491)*. For complex multi-species or redox reactions, the **algebraic method** assigns unknown coefficients $a, b, c, \dots$ and solves the linear atom-balance system after setting one coefficient to $1$.

> [!example] Worked Example 4. Criss-Cross Formula Writing and Equation Balancing (Capote & Mandawe pp. 488–491)
> **(a)** Write the chemical formula for strontium fluoride.[^sr-flouride]
> **(b)** Determine the chemical formula for calcium sulfide.
> **(c)** Balance the synthesis equation $\text{Na} + \text{Cl}_2 \to \text{NaCl}$. *(Capote & Mandawe pp. 488–491)*
>
> **Basis:** Group IIA cations carry $+2$ charge ($\text{Sr}^{2+}, \text{Ca}^{2+}$); Group VIIA halide $\text{F}^-$ carries $-1$; Group VIA sulfide $\text{S}^{2-}$ carries $-2$.
>
> **Part (a): Strontium fluoride.**
> Ions: $\text{Sr}^{2+}$ and $\text{F}^-$. Criss-crossing the magnitudes ($2$ and $1$) gives subscripts $1$ on $\text{Sr}$ and $2$ on $\text{F}$:
> $$\text{Sr}^{2+} + 2\text{F}^- \longrightarrow \text{SrF}_2$$
>
> **Part (b): Calcium sulfide.**
> Ions: $\text{Ca}^{2+}$ and $\text{S}^{2-}$. Criss-crossing gives $\text{Ca}_2\text{S}_2$. Dividing both subscripts by $2$ reduces the ratio to lowest terms:
> $$\text{Ca}_2\text{S}_2 \longrightarrow \text{CaS}$$
>
> **Part (c): Balancing $\text{Na} + \text{Cl}_2 \to \text{NaCl}$.**
> Initial atom count: reactants have $1\text{ Na}, 2\text{ Cl}$; products have $1\text{ Na}, 1\text{ Cl}$. Place coefficient $2$ before $\text{NaCl}$ to balance $\text{Cl}$, then place coefficient $2$ before $\text{Na}$ to balance $\text{Na}$:
> $$2\text{Na} + \text{Cl}_2 \longrightarrow 2\text{NaCl}$$
> Final check: $2\text{ Na}$ and $2\text{ Cl}$ on both sides.
>
> > [!success] Answer
> > **(a)** $\mathbf{\text{SrF}_2}$; **(b)** $\mathbf{\text{CaS}}$; **(c)** $\mathbf{2\text{Na} + \text{Cl}_2 \to 2\text{NaCl}}$

### 2.3 Five Fundamental Reaction Types

Capote & Mandawe (pp. 492–499) classify inorganic reactions into five types:

1. **Synthesis (Direct Combination), $A + B \to AB$:** Two or more elements or compounds combine to form a single product *(Capote & Mandawe pp. 492–493)*:
   - Metal + nonmetal $\to$ binary ionic compound: $4\text{Al}(s) + 3\text{O}_2(g) \to 2\text{Al}_2\text{O}_3(s)$
   - Nonmetal + oxygen $\to$ nonmetal oxide: $2\text{C}(s) + \text{O}_2(g) \xrightarrow{\Delta} 2\text{CO}(g)$ *(incomplete combustion)*
   - Metal + oxygen $\to$ metal oxide: $2\text{Mg}(s) + \text{O}_2(g) \xrightarrow{\Delta} 2\text{MgO}(s)$
   - Nonmetal oxide (acid anhydride) + water $\to$ oxyacid: $\text{SO}_2(g) + \text{H}_2\text{O}(l) \to \text{H}_2\text{SO}_3(aq)$
   - Metal oxide (basic anhydride) + water $\to$ metal hydroxide (base): $\text{CaO}(s) + \text{H}_2\text{O}(l) \to \text{Ca(OH)}_2(aq)$
   - Metal oxide + nonmetal oxide $\to$ salt: $\text{CaO}(s) + \text{SO}_2(g) \to \text{CaSO}_3(s)$

2. **Decomposition (Analysis), $AB \to A + B$:** One compound breaks apart into two or more simpler substances, usually driven by heat ($\Delta$) or electrical energy *(Capote & Mandawe pp. 493–495)*:
   - Hydrates lose water of hydration: $\text{BaCl}_2\cdot 2\text{H}_2\text{O}(s) \xrightarrow{\Delta} \text{BaCl}_2(s) + 2\text{H}_2\text{O}(g)$
   - Chlorates yield chloride + oxygen: $2\text{KClO}_3(s) \xrightarrow{\Delta} 2\text{KCl}(s) + 3\text{O}_2(g)$
   - Certain heavy-metal oxides yield free metal + oxygen: $2\text{HgO}(s) \xrightarrow{\Delta} 2\text{Hg}(l) + \text{O}_2(g)$
   - Metal carbonates yield metal oxide + $\text{CO}_2$: $\text{CaCO}_3(s) \xrightarrow{\Delta} \text{CaO}(s) + \text{CO}_2(g)$
   - Metal bicarbonates yield oxide + water + $\text{CO}_2$: $\text{Ca(HCO}_3)_2(s) \xrightarrow{\Delta} \text{CaO}(s) + 2\text{CO}_2(g) + \text{H}_2\text{O}(g)$
   - Electrolysis splits liquid water into hydrogen and oxygen: $2\text{H}_2\text{O}(l) \to 2\text{H}_2(g) + \text{O}_2(g)$[^water-elec]

3. **Single Replacement (Single Displacement), $A + BC \to AC + B$:** A free element displaces a less reactive element from an aqueous compound. Whether a reaction proceeds is governed by the **activity series** *(Capote & Mandawe pp. 495–497)*:
   - **Metal activity series (most active to least active):**
     $$\text{Li} > \text{K} > \text{Ba} > \text{Ca} > \text{Na} > \text{Mg} > \text{Al} > \text{Zn} > \mathbf{Fe} > \text{Ni} > \text{Sn} > \text{Pb} > [\text{H}] > \text{Cu} > \text{Hg} > \text{Ag} > \text{Au}$$
     An uncombined metal displaces any metal below it from an aqueous salt, and any metal above $[\text{H}]$ displaces $\text{H}_2(g)$ from non-oxidizing acids.[^fe-omitted]
   - **Halogen activity series:** $\text{F}_2 > \text{Cl}_2 > \text{Br}_2 > \text{I}_2$. A halogen displaces any halide ion below it ($\text{Cl}_2 + 2\text{KBr} \to 2\text{KCl} + \text{Br}_2$).
   - **Capote's three test cases (pp. 496–497):**
     - $\text{Zn}(s) + \text{NiSO}_4(aq) \to \text{ZnSO}_4(aq) + \text{Ni}(s)$ ($\text{Zn} > \text{Ni}$, proceeds).
     - $\text{Fe}(s) + \text{CuSO}_4(aq) \to \text{FeSO}_4(aq) + \text{Cu}(s)$ ($\text{Fe} > \text{Cu}$, proceeds).
     - $\text{Cu}(s) + \text{FeSO}_4(aq) \to \text{no reaction}$ ($\text{Cu} < \text{Fe}$, copper cannot displace iron).

![[chem-2-02-activity-series.png|520]]
*Metal and halogen activity series showing reactivity zones, single-displacement examples, and the restored position of iron ($\text{Fe}$) between $\text{Zn}$ and $\text{Ni}$. (Redrawn from Capote & Mandawe pp. 496–497.)*

4. **Metathesis (Double Displacement), $AB + CD \to AD + CB$:** Positive and negative ions exchange partners in solution, driven forward when an insoluble precipitate $(s)$, a gas $(g)$, or molecular water $(l)$ forms *(Capote & Mandawe pp. 497–498)*:
   - Salt + base $\to$ new salt + new base: $\text{Ca(NO}_3)_2(aq) + 2\text{NaOH}(aq) \to 2\text{NaNO}_3(aq) + \text{Ca(OH)}_2(s\text{ or }aq)$
   - Salt + acid $\to$ precipitate + acid: $\text{Ba(NO}_3)_2(aq) + \text{H}_2\text{SO}_4(aq) \to \text{BaSO}_4(s) + 2\text{HNO}_3(aq)$
   - Metal carbonate + acid $\to$ salt + $\text{H}_2\text{O}$ + $\text{CO}_2$: $\text{MgCO}_3(s) + 2\text{HCl}(aq) \to \text{MgCl}_2(aq) + \text{H}_2\text{O}(l) + \text{CO}_2(g)$
   - Acid + base $\to$ salt + water: $2\text{HCl}(aq) + \text{Mg(OH)}_2(s) \to \text{MgCl}_2(aq) + 2\text{H}_2\text{O}(l)$
   - Two soluble salts $\to$ precipitate + soluble salt: $2\text{KCl}(aq) + \text{Pb(NO}_3)_2(aq) \to \text{PbCl}_2(s) + 2\text{KNO}_3(aq)$

5. **Neutralization:** An acid (or nonmetal oxide) reacts with a base (or basic metal oxide) to form a salt, and in aqueous reactions water forms as the thermodynamic driving force *(Capote & Mandawe pp. 498–499)*:
   - Acid + base $\to$ water + salt: $\text{HCl}(aq) + \text{NaOH}(aq) \to \text{H}_2\text{O}(l) + \text{NaCl}(aq)$
   - Metal oxide + acid $\to$ water + salt: $\text{CaO}(s) + 2\text{HCl}(aq) \to \text{H}_2\text{O}(l) + \text{CaCl}_2(aq)$
   - Nonmetal oxide + base $\to$ water + salt: $\text{SO}_2(g) + 2\text{NaOH}(aq) \to \text{H}_2\text{O}(l) + \text{Na}_2\text{SO}_3(aq)$
   - Basic oxide + acidic oxide $\to$ salt (no water formed): $\text{MgO}(s) + \text{SO}_3(g) \to \text{MgSO}_4(s)$
   - Ammonia + acid $\to$ ammonium salt: $\text{NH}_3(g) + \text{HCl}(g) \to \text{NH}_4\text{Cl}(s)$

> [!note] Oxidation–Reduction (Redox) Cross-Classification
> Synthesis, decomposition, and single-displacement reactions frequently involve electron transfer (**redox**), whereas metathesis and neutralization do not change oxidation states. By the standard mnemonic **OIL RIG**: **Oxidation Is Loss** of electrons (oxidation number increases; the substance oxidized is the reducing agent), and **Reduction Is Gain** of electrons (oxidation number decreases; the substance reduced is the oxidizing agent).

---

## 3. Stoichiometry, Limiting Reactants, and Percent Yield

**Stoichiometry** is the quantitative accounting of chemical formulas and balanced equations *(Capote & Mandawe p. 499)*. Every balanced equation asserts two conservation laws: atom counts of each element are conserved, and total reactant mass equals total product mass.

### 3.1 Percent Composition, Empirical Formulas, and Molecular Formulas

From a compound's formula, the **mass percent** of element $E$ is:
$$\% E = \frac{n_E M_E}{M_{\text{compound}}} \times 100\%$$
where $n_E$ is the subscript of element $E$ in the formula and $M_E$ is its atomic weight *(Capote & Mandawe p. 499)*.

Reversing this gives the formula from experimental masses or percentages:

> [!info] Empirical Formula vs. Molecular Formula
> The **empirical formula** gives the smallest whole-number mole ratio of atoms in a compound. The **molecular formula** gives the exact count of each atom in one molecule, and is an integer multiple $k$ of the empirical formula:
>
> Formula: $k = \frac{M_{\text{molecular}}}{M_{\text{empirical}}},\qquad \text{Molecular formula} = (\text{Empirical formula})_k$
>
> *(Capote & Mandawe pp. 501–503)*

To find the empirical formula from mass or percentage data: (1) assume $100\text{ g}$ if given percentages, (2) divide each element's mass by its atomic weight to obtain moles, (3) divide all mole values by the smallest mole value, and (4) multiply by $2, 3, \dots$ if needed to clear fractional ratios such as $1.5$ or $1.33$.

### 3.2 Mole-to-Mole Stoichiometry and Mass Conservation

In any balanced equation $aA + bB \to cC + dD$, the coefficients give exact **mole ratios** (not mass ratios!). To convert mass of $A$ to mass of $C$, always convert $m_A \to n_A \to n_C \to m_C$ using $\frac{c\text{ mol }C}{a\text{ mol }A}$.

For example, consider the partial oxidation of carbon monoxide to carbon dioxide, $\text{CO} + \frac{1}{2}\text{O}_2 \to \text{CO}_2$ ($M_{\text{CO}} = 28\text{ g/mol}$, $M_{\text{O}_2} = 32\text{ g/mol}$, $M_{\text{CO}_2} = 44\text{ g/mol}$). Reacting $1\text{ kg}$ of $\text{CO}$ consumes $\frac{\frac{1}{2}(32)}{28} = \frac{16}{28} = \frac{4}{7}\text{ kg}$ of $\text{O}_2$ and produces $\frac{44}{28} = \frac{11}{7}\text{ kg}$ of $\text{CO}_2$. Total reactant mass equals total product mass: $1 + \frac{4}{7} = \frac{11}{7}\text{ kg}$.

### 3.3 Limiting Reactants, Excess Reactants, and Percent Yield

When reactants are mixed in arbitrary amounts rather than exact stoichiometric ratios, one reactant runs out first and halts the reaction.

> [!info] Limiting Reactant, Theoretical Yield, and Percent Yield
> The **limiting reactant** is the reactant completely consumed first, which sets the maximum possible product formed (**theoretical yield**). The **excess reactant** remains partially unreacted. The **actual yield** is the measured amount recovered in practice (always $\le$ theoretical yield due to incomplete reaction, side reactions, or mechanical loss).
>
> Formula: $\text{Percent Yield} = \frac{\text{Actual Yield}}{\text{Theoretical Yield}} \times 100\%$
>
> *(Capote & Mandawe pp. 503–505)*[^yeild]

> [!tip] Quick fact
> To spot the limiting reactant in 10 seconds, compute $\frac{n_{\text{available}}}{\nu_{\text{coeff}}}$ for each reactant; the **smallest** quotient identifies the limiting reactant. Never compare raw masses in grams directly.

![[chem-2-03-limiting-reactant-bars.png|520]]
*Stoichiometric mole accounting for Capote's $\text{NH}_3 + \text{CuO}$ reaction (left) and comparison of theoretical versus actual copper yield (right). (Computed from Capote & Mandawe pp. 503–505.)*

> [!example] Worked Example 5. Percent Composition and Mole-to-Mole Stoichiometry (Capote & Mandawe pp. 500–501)
> **(a)** Calculate the percent composition of calcium nitrate, $\text{Ca(NO}_3)_2$ ($\text{Ca} = 40$, $\text{N} = 14$, $\text{O} = 16$).[^nitrite]
> **(b)** How many moles of $\text{NaOH}$ are necessary to produce $7.5\text{ mol}$ of $\text{Na}_2\text{SO}_4$ using $2\text{NaOH} + \text{H}_2\text{SO}_4 \to \text{Na}_2\text{SO}_4 + 2\text{H}_2\text{O}$? *(Capote & Mandawe pp. 500–501)*
>
> **Basis:** Atomic weights $\text{Ca} = 40$, $\text{N} = 14$, $\text{O} = 16\text{ g/mol}$.
>
> **Part (a): Formula weight and percent composition of $\text{Ca(NO}_3)_2$.**
> $$\text{Ca}: 1 \times 40 = 40,\qquad \text{N}: 2 \times 14 = 28,\qquad \text{O}: 6 \times 16 = 96$$
> $$\text{FW} = 40 + 28 + 96 = 164\text{ g/mol}$$
> $$\%\text{ Ca} = \frac{40}{164} \times 100\% = 24.39\%\quad (\text{Capote rounds to } 24\%)$$
> $$\%\text{ N} = \frac{28}{164} \times 100\% = 17.07\%\quad (\text{Capote rounds to } 17\%)$$
> $$\%\text{ O} = \frac{96}{164} \times 100\% = 58.54\%\quad (\text{Capote rounds to } 59\%)$$
>
> **Part (b): Moles of $\text{NaOH}$ needed.**
> From the balanced equation, $2\text{ mol NaOH}$ are required per $1\text{ mol Na}_2\text{SO}_4$:
> $$n_{\text{NaOH}} = \left(7.5\text{ mol Na}_2\text{SO}_4\right) \times \left(\frac{2\text{ mol NaOH}}{1\text{ mol Na}_2\text{SO}_4}\right) = 15.0\text{ mol NaOH}$$
>
> > [!success] Answer
> > **(a)** $\mathbf{24.39\%\text{ Ca},\ 17.07\%\text{ N},\ 58.54\%\text{ O}}$; **(b)** $\mathbf{15\text{ mol NaOH}}$

> [!example] Worked Example 6. Empirical and Molecular Formulas (Capote & Mandawe pp. 501–503)
> A compound contains $27.3\text{ g}$ of carbon, $4.55\text{ g}$ of hydrogen, and $36.4\text{ g}$ of oxygen, and its molecular weight is $90\text{ g/mol}$. Find its empirical formula and molecular formula. *(Capote & Mandawe pp. 501–503)*
>
> **Basis:** Atomic weights $\text{C} = 12.0$, $\text{H} = 1.0$, $\text{O} = 16.0\text{ g/mol}$.
>
> **Step 1: Convert each mass to moles.**[^h-typo]
> $$n_{\text{C}} = \frac{27.3\text{ g}}{12.0\text{ g/mol}} = 2.275\text{ mol C}\quad (\text{2.28 mol})$$
> $$n_{\text{H}} = \frac{4.55\text{ g}}{1.0\text{ g/mol}} = 4.550\text{ mol H}$$
> $$n_{\text{O}} = \frac{36.4\text{ g}}{16.0\text{ g/mol}} = 2.275\text{ mol O}\quad (\text{2.28 mol})$$
>
> **Step 2: Divide by the smallest mole value ($2.275\text{ mol}$).**
> $$\text{C}: \frac{2.275}{2.275} = 1,\qquad \text{H}: \frac{4.550}{2.275} = 2,\qquad \text{O}: \frac{2.275}{2.275} = 1$$
> Thus, the empirical formula is $\text{CH}_2\text{O}$.
>
> **Step 3: Find the integer multiplier $k$ from the molecular weight.**
> $$\text{FW}(\text{CH}_2\text{O}) = 1(12) + 2(1) + 1(16) = 30\text{ g/mol}$$
> $$k = \frac{90\text{ g/mol}}{30\text{ g/mol}} = 3 \implies \text{Molecular formula} = (\text{CH}_2\text{O})_3 = \text{C}_3\text{H}_6\text{O}_3$$
>
> > [!success] Answer
> > Empirical formula: $\mathbf{\text{CH}_2\text{O}}$; Molecular formula: $\mathbf{\text{C}_3\text{H}_6\text{O}_3}$ (lactic acid)

> [!example] Worked Example 7. Limiting Reactant, Excess Leftover, and Percent Yield (Capote & Mandawe pp. 503–505)
> Nitrogen gas can be prepared by passing gaseous ammonia over solid copper(II) oxide at high temperature:
> $$2\text{NH}_3(g) + 3\text{CuO}(s) \longrightarrow \text{N}_2(g) + 3\text{Cu}(s) + 3\text{H}_2\text{O}(g)$$
> A sample of $18.1\text{ g}$ of $\text{NH}_3$ is reacted with $90.4\text{ g}$ of $\text{CuO}$. **(a)** Determine the limiting reactant. **(b)** Find the mass of excess reactant remaining and the theoretical yields of $\text{Cu}$ and $\text{N}_2$. **(c)** If $65.0\text{ g}$ of solid copper is actually recovered, calculate the percent yield. *(Capote & Mandawe pp. 503–505)*
>
> **Basis:** $M_{\text{NH}_3} = 17.0\text{ g/mol}$, $M_{\text{CuO}} = 63.5 + 16.0 = 79.5\text{ g/mol}$, $M_{\text{Cu}} = 63.5\text{ g/mol}$, $M_{\text{N}_2} = 28.0\text{ g/mol}$.
>
> **Step 1: Compute available moles of each reactant.**[^cuo-17]
> $$n_{\text{NH}_3} = \frac{18.1\text{ g}}{17.0\text{ g/mol}} = 1.0647\text{ mol NH}_3\quad (\text{Capote rounds to } 1.06\text{ mol})$$
> $$n_{\text{CuO}} = \frac{90.4\text{ g}}{79.5\text{ g/mol}} = 1.1371\text{ mol CuO}\quad (\text{Capote rounds to } 1.14\text{ mol})$$
>
> **Step 2: Compare required vs. available moles (or $n/\nu$ quotients).**
> Moles of $\text{CuO}$ required to consume all $1.0647\text{ mol NH}_3$:
> $$n_{\text{CuO, req}} = 1.0647\text{ mol NH}_3 \times \frac{3\text{ mol CuO}}{2\text{ mol NH}_3} = 1.5971\text{ mol CuO}\quad (\text{Capote: } 1.59\text{ mol})$$
> Because only $1.1371\text{ mol CuO}$ is available (less than $1.5971\text{ mol}$ needed), **$\text{CuO}$ is the limiting reactant**.
>
> **Step 3: Compute excess $\text{NH}_3$ remaining and theoretical yields from limiting $\text{CuO}$.**
> $$n_{\text{NH}_3,\text{ used}} = 1.1371\text{ mol CuO} \times \frac{2\text{ mol NH}_3}{3\text{ mol CuO}} = 0.7581\text{ mol NH}_3$$
> $$m_{\text{NH}_3,\text{ excess}} = (1.0647 - 0.7581)\text{ mol} \times 17.0\text{ g/mol} = 0.3066 \times 17.0 = 5.21\text{ g NH}_3$$
> $$m_{\text{Cu, theo}} = \left(1.1371\text{ mol CuO} \times \frac{3\text{ mol Cu}}{3\text{ mol CuO}}\right) \times 63.5\text{ g/mol} = 72.21\text{ g Cu}$$
> $$m_{\text{N}_2,\text{ theo}} = \left(1.1371\text{ mol CuO} \times \frac{1\text{ mol N}_2}{3\text{ mol CuO}}\right) \times 28.0\text{ g/mol} = 10.61\text{ g N}_2$$
>
> **Step 4: Calculate percent yield of $\text{Cu}$.**
> $$\%\text{ Yield} = \frac{65.0\text{ g}}{72.21\text{ g}} \times 100\% = 90.02\%$$
>
> > [!success] Answer
> > **(a)** Limiting reactant: **$\mathbf{\text{CuO}}$**; **(b)** Excess $\text{NH}_3$: $\mathbf{5.21\text{ g}}$, Theoretical yields: $\mathbf{72.21\text{ g Cu}}$ and $\mathbf{10.61\text{ g N}_2}$; **(c)** Percent yield: $\mathbf{90.02\%}$

---

## 4. Ideal and Real Gases in Chemical Calculations

Unlike solids and liquids, gas volume responds strongly to pressure and temperature. Because gas molecules are far apart relative to their own size, their macroscopic $P$–$V$–$T$ behavior follows simple universal laws at low to moderate pressures.

### 4.1 Classical Gas Laws and the Ideal Gas Equation

- **Boyle's Law (constant $T, n$):** Pressure varies inversely with volume: $P_1 V_1 = P_2 V_2$.
- **Charles's Law (constant $P, n$):** Volume is directly proportional to absolute temperature: $\frac{V_1}{T_1} = \frac{V_2}{T_2}$.
- **Gay-Lussac's / Amontons' Law (constant $V, n$):** Pressure is directly proportional to absolute temperature: $\frac{P_1}{T_1} = \frac{P_2}{T_2}$.
- **Avogadro's Law (constant $T, P$):** Equal volumes of all ideal gases at the same temperature and pressure contain equal numbers of molecules: $\frac{V_1}{n_1} = \frac{V_2}{n_2}$.
- **Combined Gas Law (constant $n$):** $\frac{P_1 V_1}{T_1} = \frac{P_2 V_2}{T_2}$.

Combining these yields the **Ideal Gas Equation of State**:
$$PV = n R_u T \qquad \text{or on a mass basis,} \qquad PV = m R T$$
where $R_u$ is the universal gas constant and $R = R_u / M$ is the **specific gas constant** for a gas of molar mass $M$:
$$R_u = 0.08206\ \frac{\text{L}\cdot\text{atm}}{\text{mol}\cdot\text{K}} = 8.3145\ \frac{\text{J}}{\text{mol}\cdot\text{K}} = 8.3145\ \frac{\text{kPa}\cdot\text{m}^3}{\text{kmol}\cdot\text{K}} = 1.986\ \frac{\text{Btu}}{\text{lbmol}\cdot{}^\circ\text{R}}$$

> [!warning] Absolute Temperature and Absolute Pressure Rule
> Every gas law equation requires **absolute temperature** ($T_{\text{K}} = t_{{}^\circ\text{C}} + 273.15$, $T_{{}^\circ\text{R}} = t_{{}^\circ\text{F}} + 459.67$) and **absolute pressure** ($P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}}$, or $P_{\text{abs}} = P_{\text{atm}} - P_{\text{vac}}$). Substituting gauge pressure or degrees Celsius directly into $PV = n R_u T$ is one of the most frequent board-exam calculation errors.

> [!info] Standard Temperature and Pressure (STP) Molar Volume
> **Standard Temperature and Pressure (STP)** defines a reference state for gas volumes.
>
> - **Classic / Board STP:** $T = 0^\circ\text{C}\ (273.15\text{ K})$ and $P = 1\text{ atm}\ (101.325\text{ kPa} = 760\text{ mmHg})$ with an ideal-gas molar volume of $V_m = 22.414\text{ L/mol}$ ($22.4\text{ L/mol}$).
> - **Modern IUPAC STP (since 1982):** $T = 0^\circ\text{C}\ (273.15\text{ K})$ and $P = 1\text{ bar}\ (100\text{ kPa})$ with $V_m = 22.711\text{ L/mol}$.
>
> Philippine ME board problems default to $22.4\text{ L/mol}$ at $0^\circ\text{C}, 1\text{ atm}$ unless $1\text{ bar}$ is explicitly specified.
>
> *(MESL/PIPE Standard Convention; IUPAC)*

### 4.2 Gas Density, Molar Mass Identification, Mixtures, and Effusion

Substituting $n = m / M$ and $\rho = m / V$ into $PV = n R_u T$ links gas density directly to molar mass:
$$\rho = \frac{PM}{R_u T} \qquad \Longleftrightarrow \qquad M = \frac{\rho R_u T}{P} = \frac{R_u}{R_{\text{specific}}}$$

For non-reacting gas mixtures, **Dalton's Law of Partial Pressures** states that total pressure equals the sum of the partial pressures each gas would exert alone in the same volume and temperature:
$$P_{\text{total}} = \sum_i P_i, \qquad P_i = X_i P_{\text{total}}$$
When a gas is collected over water, water vapor saturates the headspace, so the dry gas pressure is $P_{\text{dry gas}} = P_{\text{total}} - P_{\text{H}_2\text{O}}(T)$.

**Graham's Law of Effusion (and Diffusion)** states that at the same temperature and pressure, the rate of effusion or diffusion of a gas is inversely proportional to the square root of its molar mass (or density):
$$\frac{r_1}{r_2} = \sqrt{\frac{M_2}{M_1}} = \sqrt{\frac{\rho_2}{\rho_1}}$$

### 4.3 Real Gas Deviations and Compressibility

Real gases deviate from $PV = n R_u T$ because real molecules occupy finite volume ($b$) and experience intermolecular attractions ($a$). The **compressibility factor** $Z = \frac{PV}{n R_u T}$ measures departure from ideality ($Z = 1$ for an ideal gas). The **van der Waals equation** corrects for both effects:
$$\left(P + \frac{a n^2}{V^2}\right)(V - nb) = n R_u T$$

At **low pressure** and **high temperature**, average intermolecular spacing is large and thermal kinetic energy dwarfs attractive forces, so real gases approach ideal behavior ($Z \to 1$). At moderate-to-high pressures, attractive forces pull molecules inward ($Z < 1$); at extreme pressures, finite molecular volume resists compression ($Z > 1$).

> [!tip] Quick fact
> **Helium ($\text{He}$)** stays closest to ideal-gas behavior ($Z \approx 1$) down to the lowest temperatures because its nonpolar $1s^2$ electron shell has the weakest intermolecular forces and lowest boiling point ($4.2\text{ K}$), making it the standard working fluid for ultra-low-temperature constant-volume gas thermometry. *(PIPE Reference)*

![[chem-2-04-ideal-gas-molar-volume.png|520]]
*Left: van der Waals compressibility factor $Z$ versus pressure showing attractive dips ($Z<1$), high-pressure volume exclusion ($Z>1$), and low-pressure ideal convergence ($Z\to 1$). Right: classic versus IUPAC STP molar volumes and key gas equations.*

> [!example] Worked Example 8. Gas Identification from Tank Conditions (Board Pattern)
> A $1.0\text{ m}^3$ rigid tank contains $2.0\text{ kg}$ of an unknown hydrocarbon gas at $200\text{ kPa}$ absolute pressure and $88^\circ\text{C}$. Identify the gas by computing its specific gas constant $R$ and molar mass $M$. *(Standard Board Pattern)*
>
> **Basis:** Ideal gas assumption; $R_u = 8.3145\text{ kJ}/(\text{kmol}\cdot\text{K})$.
>
> **Step 1: Convert temperature to absolute scale ($\text{K}$).**
> $$T = 88 + 273.15 = 361.15\text{ K}$$
>
> **Step 2: Compute the specific gas constant $R$ from $PV = mRT$.**
> $$R = \frac{PV}{mT} = \frac{(200\text{ kPa})(1.0\text{ m}^3)}{(2.0\text{ kg})(361.15\text{ K})} = 0.27689\ \frac{\text{kJ}}{\text{kg}\cdot\text{K}}$$
>
> **Step 3: Compute molar mass $M$ and match against hydrocarbon series.**
> $$M = \frac{R_u}{R} = \frac{8.3145\text{ kJ}/(\text{kmol}\cdot\text{K})}{0.27689\text{ kJ}/(\text{kg}\cdot\text{K})} = 30.03\text{ kg/kmol}$$
> Comparing alkanes ($\text{C}_n\text{H}_{2n+2}$): methane $\text{CH}_4 = 16$, ethane $\text{C}_2\text{H}_6 = 2(12) + 6(1) = 30\text{ kg/kmol}$, propane $\text{C}_3\text{H}_8 = 44$. (Using $T = 361\text{ K}$ and $R_u = 8.314$ gives $M = 30.01\text{ kg/kmol}$, identical identification.)
>
> > [!success] Answer
> > $R = \mathbf{0.2769\text{ kJ}/(\text{kg}\cdot\text{K})}$, $M = \mathbf{30.03\text{ kg/kmol}} \implies$ **Ethane ($\text{C}_2\text{H}_6$)**

---

## 5. Solutions, Concentration Units, and Colligative Properties

A **solution** is a homogeneous mixture of one or more **solutes** (the dissolved substance, usually in lesser amount) dispersed uniformly at the molecular or ionic level in a **solvent** (the dissolving medium) *(Capote & Mandawe p. 485)*.

### 5.1 Solubility Limits and Concentration Units

At a fixed temperature, a solvent holds a maximum equilibrium concentration of solute:
- **Unsaturated solution:** Contains less dissolved solute than the solubility limit; additional solute dissolves.
- **Saturated solution:** Contains the maximum equilibrium amount of dissolved solute; adding more solute causes excess solute to settle to the bottom as solid (**precipitation**).
- **Supersaturated solution:** Temporarily holds more dissolved solute than the equilibrium limit (e.g., cooled slowly without seed crystals); unstable against disturbance.

Unlike suspensions (where solid particles larger than molecules remain visibly dispersed and settle under gravity), true solutions do not settle or scatter light.

The main concentration measures used in chemical engineering and board problems are defined below:

| Measure | Symbol | Definition | Formula | Temp. Dependent? |
|---|---|---|---|---|
| **Mass percent** | $\%\text{ w/w}$ | Mass solute per 100 mass solution | $\frac{m_{\text{solute}}}{m_{\text{solution}}} \times 100\%$ | No |
| **Volume percent** | $\%\text{ v/v}$ | Volume solute per 100 vol. solution | $\frac{V_{\text{solute}}}{V_{\text{solution}}} \times 100\%$ | Yes |
| **Molarity** | $M$ | Moles solute per liter of **solution** | $M = \frac{n_{\text{solute}}}{V_{\text{solution (L)}}}$ | Yes |
| **Molality** | $m$ | Moles solute per kg of **solvent** | $m = \frac{n_{\text{solute}}}{m_{\text{solvent (kg)}}}$ | No |
| **Normality** | $N$ | Equivalents solute per liter of solution | $N = M \times (\text{eq/mol})$ | Yes |
| **Mole fraction** | $X_i$ | Moles of component $i$ over total moles | $X_i = \frac{n_i}{\sum_j n_j}$ | No |
| **Parts per million** | $\text{ppm}$ | Mass ratio $\times 10^6$ | $\frac{m_{\text{solute}}}{m_{\text{solution}}} \times 10^6 \approx \text{mg/kg}$ | No (mass basis) |
| **Parts per billion** | $\text{ppb}$ | Mass ratio $\times 10^9$ | $\frac{m_{\text{solute}}}{m_{\text{solution}}} \times 10^9 \approx \mu\text{g/kg}$ | No (mass basis) |

> [!warning] Critical Erratum in Capote & Mandawe (p. 486): Molarity Formula Boxes
> On book p. 486, Capote & Mandawe print two **incorrect boxed formulas** for Molar ($M$) Concentration: the first prints $\text{moles of solute} / \text{moles of solution}$ (which is mole fraction, not molarity), and the second prints $\text{weight of solute} / \text{molecular weight of solute}$ (which equals moles of solute and omits division by solution volume in liters).[^capote-molarity]
>
> **Use the true definition:** $M = \frac{n_{\text{solute}}}{V_{\text{solution (L)}}}$ ($\text{mol/L}$). Capote's own worked example immediately below the boxes ($3.25\text{ mol} / 0.250\text{ L} = 13\text{ M}$) applies the correct formula.

**Normality ($N$)** scales molarity by the number of reactive units ($H^+$, $\text{OH}^-$, or transferred $e^-$) per formula unit: $N = M \times z_{\text{eq}}$. For $\text{HCl}$ and $\text{NaOH}$, $z_{\text{eq}} = 1$ ($N = M$); for $\text{H}_2\text{SO}_4$ in complete neutralization, $z_{\text{eq}} = 2$ ($N = 2M$).

**Dilution:** Adding pure solvent keeps the moles of solute constant ($n_1 = n_2$), yielding:
$$M_1 V_1 = M_2 V_2 \qquad \text{and} \qquad N_1 V_1 = N_2 V_2$$
where $V_2$ is the **final total solution volume** ($V_1 + V_{\text{solvent added}}$ assuming additive volumes).

### 5.2 Colligative Properties and Frigorific Mixtures

**Colligative properties** depend on the **number of dissolved solute particles** in a given amount of solvent, not on the chemical identity of the solute. The **van 't Hoff factor ($i$)** counts dissolved particles per formula unit: $i = 1$ for non-electrolytes (sugar, ethylene glycol), $i \approx 2$ for $\text{NaCl}$ ($\text{Na}^+ + \text{Cl}^-$), and $i \approx 3$ for $\text{CaCl}_2$ ($\text{Ca}^{2+} + 2\text{Cl}^-$).

1. **Vapor-pressure lowering (Raoult's Law):** Adding a non-volatile solute lowers solvent vapor pressure: $P_{\text{soln}} = X_{\text{solvent}} P_{\text{solvent}}^\circ$.
2. **Boiling-point elevation:** $\Delta T_b = T_b - T_b^\circ = i K_b m$ (for water, $K_b = 0.512\ {}^\circ\text{C}\cdot\text{kg/mol}$).
3. **Freezing-point depression:** $\Delta T_f = T_f^\circ - T_f = i K_f m$ (for water, $K_f = 1.86\ {}^\circ\text{C}\cdot\text{kg/mol}$).
4. **Osmotic pressure:** $\Pi = i M R_u T$.

> [!tip] Quick fact
> **Antifreeze** chemicals (such as ethylene glycol in engine coolants) lower the freezing point of liquids via freezing-point depression. Laboratory **frigorific mixtures**—most commonly crushed ice mixed with $\text{NaCl}$ salt—produce sub-zero temperatures because salt depresses the ice–water equilibrium temperature down toward the eutectic point ($-21.1^\circ\text{C}$ for $\text{NaCl}$–$\text{H}_2\text{O}$). *(PIPE Reference)*

![[chem-2-05-solution-concentration-map.png|520]]
*Left: conversion pathways connecting Molarity, Molality, Mass Percent, and Mole Fraction (with the Capote p. 486 molarity erratum flagged). Right: freezing-point depression lines for non-electrolytes ($i=1$) and ideal $\text{NaCl}$ ($i=2$).*

> [!example] Worked Example 9. Concentration Calculations, Dilution, and Unit Conversion (Capote & Mandawe pp. 485–486 + Standard Practice)
> **(a)** Calculate the percent concentration of $\text{NaCl}$ in a solution containing $2.8\text{ g NaCl}$ in $75\text{ g}$ of solution *(Capote pp. 485–486)*.
> **(b)** Calculate the molarity of $3.25\text{ mol NaCl}$ in $250\text{ mL}$ of solution *(Capote p. 486)*.
> **(c)** What are the molarity and normality if $50.0\text{ mL}$ of $2.0\text{ M H}_2\text{SO}_4$ is diluted to $250.0\text{ mL}$?
> **(d)** Convert a $20.0\%\text{ w/w}$ aqueous $\text{NaCl}$ solution ($\rho = 1.148\text{ g/mL}$, $M_{\text{NaCl}} = 58.44\text{ g/mol}$, $M_{\text{H}_2\text{O}} = 18.015\text{ g/mol}$) into Molarity ($M$), Molality ($m$), and Mole Fraction ($X_{\text{NaCl}}$).
>
> **Basis:** Standard definitions; for Part (d), choose a $1000\text{ g}$ solution basis.
>
> **Part (a): Mass percent.**
> $$\%\text{ NaCl} = \frac{2.8\text{ g}}{75\text{ g}} \times 100\% = 3.73\%$$
>
> **Part (b): Molarity.**
> $$V = 250\text{ mL} = 0.250\text{ L}$$
> $$M = \frac{3.25\text{ mol}}{0.250\text{ L}} = 13.0\text{ M}$$
>
> **Part (c): Dilution and Normality of $\text{H}_2\text{SO}_4$ ($z_{\text{eq}} = 2$).**
> $$M_2 = \frac{M_1 V_1}{V_2} = \frac{(2.0\text{ M})(50.0\text{ mL})}{250.0\text{ mL}} = 0.40\text{ M}$$
> $$N_2 = M_2 \times 2 = 0.40 \times 2 = 0.80\text{ N}$$
>
> **Part (d): Conversion on a $1000\text{ g}$ solution basis.**
> In $1000\text{ g}$ solution: $m_{\text{NaCl}} = 200.0\text{ g}$ and $m_{\text{H}_2\text{O}} = 800.0\text{ g} = 0.800\text{ kg}$.
> $$V_{\text{soln}} = \frac{1000\text{ g}}{1.148\text{ g/mL}} = 871.08\text{ mL} = 0.8711\text{ L}$$
> $$n_{\text{NaCl}} = \frac{200.0\text{ g}}{58.44\text{ g/mol}} = 3.4223\text{ mol},\qquad n_{\text{H}_2\text{O}} = \frac{800.0\text{ g}}{18.015\text{ g/mol}} = 44.407\text{ mol}$$
> $$M = \frac{3.4223\text{ mol}}{0.8711\text{ L}} = 3.93\text{ M}$$
> $$m = \frac{3.4223\text{ mol}}{0.800\text{ kg water}} = 4.28\text{ m}$$
> $$X_{\text{NaCl}} = \frac{3.4223}{3.4223 + 44.407} = 0.0716$$
>
> > [!success] Answer
> > **(a)** $\mathbf{3.73\%}$; **(b)** $\mathbf{13\text{ M}}$; **(c)** $\mathbf{0.40\text{ M},\ 0.80\text{ N}}$; **(d)** $\mathbf{3.93\text{ M},\ 4.28\text{ m},\ X_{\text{NaCl}} = 0.0716}$

> [!example] Worked Example 10. Freezing-Point Depression and Boiling-Point Elevation of Coolant
> An engine coolant mixture is prepared by dissolving $150\text{ g}$ of ethylene glycol ($\text{C}_2\text{H}_6\text{O}_2$, non-electrolyte, $i = 1$, $M = 62.07\text{ g/mol}$) in $500\text{ g}$ of pure water ($K_f = 1.86\ {}^\circ\text{C}\cdot\text{kg/mol}$, $K_b = 0.512\ {}^\circ\text{C}\cdot\text{kg/mol}$). Calculate the molality, the freezing point, and the normal boiling point of the solution. *(Standard Engineering Chemistry Problem)*
>
> **Basis:** Pure water $T_f^\circ = 0.00^\circ\text{C}$, $T_b^\circ = 100.00^\circ\text{C}$ at $1\text{ atm}$; ideal dilute behavior with $i = 1$.
>
> **Step 1: Compute moles of solute and molality.**
> $$n_{\text{glycol}} = \frac{150\text{ g}}{62.07\text{ g/mol}} = 2.4167\text{ mol}$$
> $$m = \frac{2.4167\text{ mol}}{0.500\text{ kg water}} = 4.833\text{ mol/kg}$$
>
> **Step 2: Compute freezing-point depression $\Delta T_f$ and new freezing point $T_f$.**
> $$\Delta T_f = i K_f m = (1)\left(1.86\ {}^\circ\text{C}\cdot\text{kg/mol}\right)(4.833\text{ mol/kg}) = 8.99^\circ\text{C}$$
> $$T_f = 0.00^\circ\text{C} - 8.99^\circ\text{C} = -8.99^\circ\text{C}$$
>
> **Step 3: Compute boiling-point elevation $\Delta T_b$ and new boiling point $T_b$.**
> $$\Delta T_b = i K_b m = (1)\left(0.512\ {}^\circ\text{C}\cdot\text{kg/mol}\right)(4.833\text{ mol/kg}) = 2.47^\circ\text{C}$$
> $$T_b = 100.00^\circ\text{C} + 2.47^\circ\text{C} = 102.47^\circ\text{C}$$
>
> > [!success] Answer
> > $m = \mathbf{4.83\text{ mol/kg}}$, Freezing point: $\mathbf{-8.99^\circ\text{C}}$, Boiling point: $\mathbf{102.47^\circ\text{C}}$

---

## 6. Self-checks

> [!question]- 1. Why is "formula weight" strictly preferred over "molecular weight" for $\text{Ca(NO}_3)_2$ and $\text{NaCl}$, even though both have units of $\text{g/mol}$?
> > [!success]- Answer
> > Ionic solids form continuous crystal lattices of alternating cations and anions without discrete molecules, so only an empirical formula unit exists. "Molecular weight" properly describes discrete covalent molecules such as $\text{C}_{12}\text{H}_{22}\text{O}_{11}$ or $\text{CO}$.

> [!question]- 2. At the same temperature and pressure, how many times faster does $\text{H}_2$ ($M = 2\text{ g/mol}$) effuse through a pinhole compared to $\text{O}_2$ ($M = 32\text{ g/mol}$)?
> > [!success]- Answer
> > By Graham's law, $\frac{r_{\text{H}_2}}{r_{\text{O}_2}} = \sqrt{\frac{M_{\text{O}_2}}{M_{\text{H}_2}}} = \sqrt{\frac{32}{2}} = \sqrt{16} = \mathbf{4.0}$ times faster.

> [!question]- 3. Predict whether each reaction occurs: (a) $\text{Cu}(s) + \text{FeSO}_4(aq)$, (b) $\text{Fe}(s) + \text{CuSO}_4(aq)$, and (c) $\text{I}_2(s) + 2\text{KCl}(aq)$.
> > [!success]- Answer
> > **(a)** No reaction ($\text{Cu}$ lies below $\text{Fe}$ in the metal activity series). **(b)** Proceeds to $\text{FeSO}_4(aq) + \text{Cu}(s)$ ($\text{Fe}$ lies above $\text{Cu}$). **(c)** No reaction ($\text{I}_2$ lies below $\text{Cl}_2$ in the halogen activity series $\text{F}_2 > \text{Cl}_2 > \text{Br}_2 > \text{I}_2$).

> [!question]- 4. For $2\text{H}_2(g) + \text{O}_2(g) \to 2\text{H}_2\text{O}(g)$, if $3.0\text{ mol H}_2$ is mixed with $2.0\text{ mol O}_2$, which reactant is limiting and how many moles of each species remain after complete reaction?
> > [!success]- Answer
> > Comparing $n/\nu$: $\text{H}_2$ gives $3.0/2 = 1.50$, while $\text{O}_2$ gives $2.0/1 = 2.00$. Thus **$\text{H}_2$ is limiting**; it consumes $1.5\text{ mol O}_2$ and produces **$3.0\text{ mol H}_2\text{O}$** with **$0.5\text{ mol O}_2$** left in excess.

> [!question]- 5. Hydrogen gas is collected over water at $25^\circ\text{C}$ and a total barometric pressure of $755.0\text{ mmHg}$. If the vapor pressure of water at $25^\circ\text{C}$ is $23.8\text{ mmHg}$, what is the partial pressure of dry $\text{H}_2$?
> > [!success]- Answer
> > By Dalton's law, $P_{\text{dry}} = P_{\text{total}} - P_{\text{H}_2\text{O}} = 755.0 - 23.8 = \mathbf{731.2\text{ mmHg}}$.

> [!question]- 6. An aqueous $\text{NaCl}$ solution is warmed from $20^\circ\text{C}$ to $60^\circ\text{C}$ in a sealed flask with no evaporation. Do its Molarity ($M$) and Molality ($m$) increase, decrease, or stay constant?
> > [!success]- Answer
> > **Molarity ($M$) decreases** slightly because liquid water expands on warming, increasing the solution volume $V_{\text{soln}}$ in the denominator while $n_{\text{solute}}$ is unchanged. **Molality ($m$) stays constant** because both moles of solute and mass of solvent ($\text{kg}$) are independent of temperature.

> [!question]- 7. Three aqueous solutions are prepared at $0.50\text{ m}$ each: glucose ($\text{C}_6\text{H}_{12}\text{O}_6$), $\text{NaCl}$, and $\text{CaCl}_2$. Assuming ideal complete dissociation, which has the lowest freezing point and what is its value ($K_f = 1.86\ {}^\circ\text{C}\cdot\text{kg/mol}$)?
> > [!success]- Answer
> > $\text{CaCl}_2$ dissociates into $i = 3$ ions ($\text{Ca}^{2+} + 2\text{Cl}^-$), compared with $i = 2$ for $\text{NaCl}$ and $i = 1$ for glucose. Thus **$\text{CaCl}_2$** gives the lowest freezing point: $\Delta T_f = 3(1.86)(0.50) = 2.79^\circ\text{C}$, so $T_f = \mathbf{-2.79^\circ\text{C}}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Mole–Mass–Particle–Volume Chains
- **Spot it:** Given mass (g), atom/molecule count, density ($\text{g/cm}^3$), or STP gas volume (L); asked for another quantity in the chain.
- **3-Minute Steps:**
  1. Convert the given value to moles $n$ first ($n = m/M$, $n = N/N_A$, or $n = V/22.414$).
  2. Multiply or divide to reach the target quantity ($m = nM$, $N = n N_A$, $V = m/\rho$).
  3. Cancel units explicitly at every factor bracket to catch density/molar-mass inversions.
- **Traps & conventions:** Do not invert density ($\text{g/cm}^3$ divides mass to give $\text{cm}^3$). Note Capote uses $N_A = 6.02 \times 10^{23}$; modern standard is $6.022 \times 10^{23}$.
- **Sanity check:** A macroscopic gram-scale sample contains roughly $10^{22}$–$10^{24}$ molecules; $1\text{ mol}$ of solid metal occupies $\sim 5$–$20\text{ cm}^3$, whereas $1\text{ mol}$ of gas occupies $\sim 22.4\text{ L}$.

### Pattern 2: Limiting Reactant, Excess Reactant, and Percent Yield
- **Spot it:** Masses or moles of **two or more reactants** are given, asking which limits, how much product forms, or what percent yield is achieved.
- **3-Minute Steps:**
  1. Write and balance the equation; record stoichiometric coefficients $\nu_i$.
  2. Compute moles $n_i = m_i / M_i$ for each given reactant.
  3. Divide each $n_i$ by its coefficient $\nu_i$; the **smallest** $n_i/\nu_i$ is the limiting reactant.
  4. Multiply the limiting $n/\nu$ ratio by product $\nu_p$ and $M_p$ to get theoretical yield; $\% \text{Yield} = (\text{Actual}/\text{Theo}) \times 100$.
- **Traps & conventions:** Never compare reactant masses directly ($18.1\text{ g}$ vs. $90.4\text{ g}$). Theoretical yield is always the denominator in percent yield, so $\%$ yield must be $\le 100\%$.
- **Sanity check:** Total mass of products plus unreacted excess reactant must equal total initial reactant mass.

### Pattern 3: Empirical and Molecular Formulas
- **Spot it:** Given element masses (g) or mass percentages ($\%$) plus total molecular weight $M$.
- **3-Minute Steps:**
  1. If given percentages, set basis = $100\text{ g}$ so $\% \to \text{g}$.
  2. Divide each element mass by its atomic weight ($12, 1, 16, 14, \dots$) to obtain moles.
  3. Divide all mole values by the smallest mole value; multiply by $2$ or $3$ if any ratio ends near $.5$ or $.33/.67$.
  4. Compute empirical formula weight ($\text{EFW}$), divide $k = M / \text{EFW}$, and multiply all subscripts by $k$.
- **Traps & conventions:** Keep at least 3 significant figures in mole quotients so $2.275 / 2.275$ is not distorted by early rounding.
- **Sanity check:** $k$ must be very close to a positive integer ($1, 2, 3, \dots$), and $M = k \times \text{EFW}$.

### Pattern 4: Ideal Gas Law, STP Molar Volume, and Gas Identification
- **Spot it:** Given $P, V, T$ with either mass $m$, density $\rho$, or mole count $n$ (or asking to identify an unknown gas in a tank).
- **3-Minute Steps:**
  1. Convert $T$ to $\text{K}$ ($t_{{}^\circ\text{C}} + 273.15$) and $P$ to $\text{kPa}$ (or $\text{atm}$) absolute; subtract $P_{\text{H}_2\text{O}}$ if collected over water.
  2. For gas ID from $m, V, P, T$: compute $R = PV / (mT)$ in $\text{kJ}/(\text{kg}\cdot\text{K})$, then $M = 8.3145 / R$.
  3. For STP volume shortcuts: $n = V_{\text{L}} / 22.414$ (classic $1\text{ atm}, 0^\circ\text{C}$).
- **Traps & conventions:** Gauge pressure must have $P_{\text{atm}}$ added; Celsius temperatures must be converted to Kelvin; check whether STP means $1\text{ atm}$ ($22.414\text{ L/mol}$) or IUPAC $1\text{ bar}$ ($22.711\text{ L/mol}$).
- **Sanity check:** Common gases have $M$ from $2$ ($\text{H}_2$) to $44$ ($\text{CO}_2, \text{C}_3\text{H}_8$), so specific $R$ lies between $0.189$ and $4.12\text{ kJ}/(\text{kg}\cdot\text{K})$.

### Pattern 5: Solution Concentration, Dilution, and Colligative Shifts
- **Spot it:** Given solute mass/moles with solution volume or density, a dilution $V_1 \to V_2$, or freezing/boiling shifts with $K_f$ or $K_b$.
- **3-Minute Steps:**
  1. Choose the matching denominator: $M$ uses **liters of solution**, $m$ uses **kg of solvent**, $\% \text{w/w}$ uses **total solution mass**.
  2. For unit conversions from $\% \text{w/w}$ and $\rho$: assume $1000\text{ g}$ solution, split into $m_{\text{solute}}$ and $m_{\text{solvent}}$, and get $V_{\text{soln}} = 1000/\rho$.
  3. For dilution: $M_2 = M_1 V_1 / V_2$. For colligative shifts: find $m$, count ions $i$, and compute $\Delta T = i K m$.
- **Traps & conventions:** Never divide by solvent volume alone for $M$ or by solution mass for $m$. Freezing point **drops** ($T_f = T_f^\circ - \Delta T_f$), whereas boiling point **rises** ($T_b = T_b^\circ + \Delta T_b$).
- **Sanity check:** For dilute aqueous solutions ($\rho \approx 1\text{ g/mL}$), $M$ and $m$ are numerically close, with $m > M$ whenever solute adds significant volume.

---

## Appendix A. Formula sheet

| Category | Equation | Symbols & Units |
|---|---|---|
| **Moles & particles** | $n = \frac{m}{M} = \frac{N}{N_A}$ | $n$ ($\text{mol}$), $m$ ($\text{g}$), $M$ ($\text{g/mol}$), $N_A = 6.022 \times 10^{23}\text{ mol}^{-1}$ |
| **Percent composition** | $\% E = \frac{n_E M_E}{M_{\text{compound}}} \times 100\%$ | $n_E$ subscript of element $E$ |
| **Molecular formula** | $k = \frac{M_{\text{molecular}}}{M_{\text{empirical}}}$ | $k \in \{1, 2, 3, \dots\}$ |
| **Percent yield** | $\% \text{Yield} = \frac{\text{Actual Yield}}{\text{Theoretical Yield}} \times 100\%$ | Both yields in identical mass or mole units |
| **Ideal gas law (molar / mass)** | $PV = n R_u T = m R T,\quad R = \frac{R_u}{M}$ | $P$ ($\text{kPa}$ or $\text{atm}$ abs), $V$ ($\text{m}^3$ or $\text{L}$), $T$ ($\text{K}$), $R_u = 8.3145\text{ kJ}/(\text{kmol}\cdot\text{K}) = 0.08206\text{ L}\cdot\text{atm}/(\text{mol}\cdot\text{K})$ |
| **STP molar volume** | $V_m = 22.414\text{ L/mol}$ ($1\text{ atm}$); $22.711\text{ L/mol}$ ($1\text{ bar}$) | At $0^\circ\text{C} = 273.15\text{ K}$ |
| **Gas density & molar mass** | $\rho = \frac{PM}{R_u T},\qquad M = \frac{\rho R_u T}{P}$ | $\rho$ ($\text{g/L}$ or $\text{kg/m}^3$) |
| **Dalton's law & wet gas** | $P_{\text{total}} = \sum P_i,\quad P_{\text{dry}} = P_{\text{total}} - P_{\text{H}_2\text{O}}$ | $P_i = X_i P_{\text{total}}$ |
| **Graham's effusion law** | $\frac{r_1}{r_2} = \sqrt{\frac{M_2}{M_1}}$ | $r$ rate of effusion/diffusion |
| **van der Waals real gas** | $\left(P + \frac{a n^2}{V^2}\right)(V - nb) = n R_u T$ | $a$ attraction, $b$ excluded covolume; $Z = \frac{PV}{n R_u T}$ |
| **Concentration units** | $\%\text{ w/w} = \frac{m_{\text{solute}}}{m_{\text{soln}}} \times 100\%,\quad M = \frac{n_{\text{solute}}}{V_{\text{soln (L)}}}$ | $m = \frac{n_{\text{solute}}}{m_{\text{solvent (kg)}}},\quad N = M \cdot z_{\text{eq}},\quad X_i = \frac{n_i}{\sum n_j}$ |
| **Dilution** | $M_1 V_1 = M_2 V_2,\qquad N_1 V_1 = N_2 V_2$ | $V_2$ final total solution volume |
| **Colligative properties** | $\Delta T_f = i K_f m,\quad \Delta T_b = i K_b m,\quad \Pi = i M R_u T$ | Water: $K_f = 1.86$, $K_b = 0.512\ {}^\circ\text{C}\cdot\text{kg/mol}$; $i$ van 't Hoff factor |

---

## Appendix B. Board traps

1. **Capote p. 486 Molarity formula boxes:** Both printed boxes (`moles of solute / moles of solution` and `weight of solute / molecular weight of solute`) are wrong, so always compute $M = n_{\text{solute}} / V_{\text{solution (L)}}$.
2. **Molarity vs. Molality denominators:** Molarity divides by **liters of total solution** (and shifts with thermal expansion), whereas molality divides by **kilograms of pure solvent** (and is temperature-independent).
3. **Gauge vs. absolute pressure in $PV = nRT$:** Always convert gauge or vacuum pressure to absolute pressure ($P_{\text{abs}} = P_{\text{atm}} + P_{\text{gauge}}$) before computing moles, density, or molar mass.
4. **Celsius vs. Kelvin in gas ratios:** Using $T$ in $^\circ\text{C}$ inside $V_1/T_1 = V_2/T_2$ or $PV = nRT$ destroys proportionality; always add $273.15$ (or $273$ where stated).
5. **Classic vs. IUPAC STP molar volume:** $22.414\text{ L/mol}$ applies at $0^\circ\text{C}, 1\text{ atm}$ ($101.325\text{ kPa}$); $22.711\text{ L/mol}$ applies at $0^\circ\text{C}, 1\text{ bar}$ ($100\text{ kPa}$). Check which pressure the problem specifies.
6. **Omitted $\text{Fe}$ in Capote's activity series diagram (p. 496):** Capote leaves out $\text{Fe}$ between $\text{Zn}$ and $\text{Ni}$ in the bubble chart but uses $\text{Fe} > \text{Cu}$ on p. 497. The true sequence is $\text{Zn} > \text{Fe} > \text{Ni} > \text{Sn} > \text{Pb} > [\text{H}] > \text{Cu}$.
7. **Changing subscripts to balance equations:** Turning $\text{H}_2\text{O}$ into $\text{H}_2\text{O}_2$ creates hydrogen peroxide instead of balancing water. Only adjust leading coefficients.
8. **Comparing reactant masses to pick the limiting reactant:** $90.4\text{ g CuO}$ outweighs $18.1\text{ g NH}_3$, yet $\text{CuO}$ is the limiting reactant because $n_{\text{CuO}}/\nu_{\text{CuO}} = 1.14/3 = 0.38 < n_{\text{NH}_3}/\nu_{\text{NH}_3} = 1.06/2 = 0.53$.
9. **Calcium nitrate vs. "calcium nitrite" (Capote p. 500):** Nitrate is $\text{NO}_3^-$ ($\text{Ca(NO}_3)_2$, $\text{FW} = 164$), whereas nitrite is $\text{NO}_2^-$ ($\text{Ca(NO}_2)_2$, $\text{FW} = 132$). Match the suffix carefully.
10. **Methylene chloride ($\text{CH}_2\text{Cl}_2$) vs. misprinted `CH2CL3`:** Carbon is tetravalent; methylene chloride has two chlorines ($\text{CH}_2\text{Cl}_2$), chloroform has three ($\text{CHCl}_3$), and R-12 is $\text{CCl}_2\text{F}_2$.
11. **Forgetting the van 't Hoff factor $i$ in colligative problems:** Strong electrolytes dissociate ($\text{NaCl} \to i \approx 2$, $\text{CaCl}_2 \to i \approx 3$), multiplying $\Delta T_f$ and $\Delta T_b$ compared with non-electrolytes ($i = 1$).
12. **Wet gas collection over water:** Subtract the water vapor saturation pressure $P_{\text{H}_2\text{O}}(T)$ from barometric pressure before solving for the dry gas moles.

---

## Appendix C. Source index

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 17: Chemistry)

| Book Pages | Content on Page | Pack Section |
|---|---|---|
| pp. 482–483 | Formula weight vs. molecular weight; Example: FW of $\text{H}_2\text{O}$ | Section 1, Worked Example 1 |
| pp. 483–484 | Mole definition, Avogadro's number; Example: molecules in $24.5\text{ g CO}_2$ | Section 1, Worked Example 2 |
| pp. 484–485 | Example: volume of $3.5 \times 10^{26}$ Al atoms | Section 1, Worked Example 3 |
| pp. 485–486 | Solutions, percent concentration ($2.8\text{ g NaCl}$ in $75\text{ g}$); Molar concentration ($13\text{ M}$, boxed errata) | Section 5, Worked Example 9 |
| pp. 488–489 | Chemical equations definition; criss-cross examples ($\text{SrF}_2$, $\text{CaS}$) | Section 2, Worked Example 4 |
| pp. 490–491 | Terms & state symbols; trial-and-error balancing ($\text{Na} + \text{Cl}_2$) | Section 2, Worked Example 4 |
| pp. 492–495 | Five reaction types: Synthesis (6 examples), Decomposition (6 examples) | Section 2.3 |
| pp. 495–497 | Single displacement, metal & halogen activity series, $\text{Zn}/\text{NiSO}_4$, $\text{Fe}/\text{CuSO}_4$, $\text{Cu}/\text{FeSO}_4$ | Section 2.3, Fig. 2 |
| pp. 497–499 | Metathesis (5 examples) and Neutralization (5 examples) | Section 2.3 |
| pp. 499–501 | Stoichiometry: percent composition ($\text{Ca(NO}_3)_2$); mole-mole ($\text{NaOH} + \text{H}_2\text{SO}_4$) | Section 3, Worked Example 5 |
| pp. 501–503 | Empirical and molecular formulas ($\text{CH}_2\text{O}$, $\text{C}_3\text{H}_6\text{O}_3$) | Section 3, Worked Example 6 |
| pp. 503–505 | Limiting reactant ($2\text{NH}_3 + 3\text{CuO}$) and percentage yield | Section 3, Worked Example 7 |

### Curriculum Spine (`MESL Roadmap`, Section 10.1)

| Sub-item | Topics Covered | Pack Section |
|---|---|---|
| Stoichiometry & Reactions | Mole concept, molar mass, empirical/molecular formulas, balancing equations, limiting reactants, percent yield, solution concentrations ($M, m, N, X_i, \text{ppm}$) | Sections 1–3, 5 |
| Gases & Colligative Applications | Ideal gas laws, STP molar volume, gas density/molar mass, Dalton & Graham laws, van der Waals real gases, freezing-point depression / frigorific mixtures | Sections 4–5 |

---

[^avogadro]: Capote & Mandawe (p. 483) print Avogadro's number to three significant figures as $6.02 \times 10^{23}$, whereas the 2019 SI redefinition sets the exact value at $6.02214076 \times 10^{23}\text{ mol}^{-1}$ ($6.022 \times 10^{23}\text{ mol}^{-1}$ to four significant figures). *(Capote & Mandawe p. 483)*
[^co2-typo]: The intermediate line on p. 484 correctly prints $3.35 \times 10^{23}\text{ molecules of CO}_2$, while the closing summary line misprints `35 x 10^23 molecules` (dropping the leading `3.`). *(Capote & Mandawe p. 484)*
[^al-gal]: In the unit-factor line on pp. 484–485, Capote & Mandawe misprint grams of aluminum as `27 gal / mol Al` and `1 cm^3 / 2.7 gal` (unit typos for `g Al`). The numerical answer $5.81 \times 10^3\text{ cm}^3$ is unaffected. *(Capote & Mandawe pp. 484–485)*
[^sr-flouride]: Capote & Mandawe (pp. 488–489) misspell fluoride as `Flouride`; the IUPAC spelling is **fluoride**. *(Capote & Mandawe pp. 488–489)*
[^h2so4-case]: Capote & Mandawe (p. 490) print `H2So4 (aq)` with a lowercase `o`; the chemical formula for sulfuric acid is $\text{H}_2\text{SO}_4$. *(Capote & Mandawe p. 490)*
[^water-elec]: Capote & Mandawe (p. 495) print `2H2O (g)` for water electrolysis; standard electrolysis decomposes liquid water $\text{H}_2\text{O}(l)$ containing a supporting electrolyte. *(Capote & Mandawe p. 495)*
[^fe-omitted]: Capote & Mandawe omit iron ($\text{Fe}$) from the activity-series diagram on p. 496 (jumping straight from $\text{Zn}$ to $\text{Ni}$), even though Examples 2 and 3 on p. 497 explicitly test $\text{Fe}$ displacing $\text{Cu}$ and $\text{Cu}$ failing to displace $\text{Fe}$. The standard order is $\text{Zn} > \text{Fe} > \text{Ni}$. *(Capote & Mandawe pp. 496–497)*
[^yeild]: Capote & Mandawe (p. 505) misspell "Yield" as `Theoretical Yeild` inside the boxed formula. *(Capote & Mandawe p. 505)*
[^nitrite]: Capote & Mandawe (p. 500) ask for the percent composition of `calcium nitrite` in the problem statement, then solve using the formula for **calcium nitrate**, $\text{Ca(NO}_3)_2$ ($\text{FW} = 164\text{ g/mol}$), and round $24.39\%, 17.07\%, 58.54\%$ to integers $24\%, 17\%, 59\%$. Calcium nitrite is $\text{Ca(NO}_2)_2$ ($\text{FW} = 132\text{ g/mol}$). *(Capote & Mandawe p. 500)*
[^h-typo]: Capote & Mandawe (p. 502) print `4.55 g H x (1 mol H / 1.0 g H) = 4.45 mol H` (transposed digits), yet use the correct $4.55$ in the next ratio step $4.55 / 2.28 = 2\text{ H}$. *(Capote & Mandawe p. 502)*
[^cuo-17]: Capote & Mandawe (p. 504) print `17 g CuO` in the denominator of the $\text{CuO}$ mole conversion (copying the molar mass of $\text{NH}_3$ from the line above), though the printed quotient $1.14\text{ moles CuO}$ was correctly computed using $M_{\text{CuO}} = 79.5\text{ g/mol}$. *(Capote & Mandawe p. 504)*
[^capote-molarity]: Capote & Mandawe (p. 486) print two erroneous boxed formulas for Molarity: `moles of solute / moles of solution` and `weight of solute / molecular weight of solute`. Neither gives molarity ($\text{mol solute} / \text{L solution}$), and the worked example immediately beneath ($3.25\text{ mol} / 0.250\text{ L} = 13\text{ M}$) uses the true formula. *(Capote & Mandawe p. 486)*
