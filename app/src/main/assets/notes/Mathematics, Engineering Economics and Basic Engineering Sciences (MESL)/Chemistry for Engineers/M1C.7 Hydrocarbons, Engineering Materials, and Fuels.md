---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Organic & applied chemistry"
  - "Gases & formulas"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 17 Chemistry (book pp. 506-508: Hydrocarbon Series)"
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.6)"
tags:
  - Chemistry
  - Organic-chemistry
  - Hydrocarbons
  - Polymers
  - Fuels
---

# Hydrocarbons, Engineering Materials, and Fuels

> [!abstract] Overview
> - **Section 1** covers carbon tetravalence, thermal stability of organics, the four hydrocarbon series from Capote & Mandawe (pp. 506–508) alongside naphthenes and diolefins, the carbon-count physical state rule, halogenated hydrocarbons, common oxygen/nitrogen functional groups, structural isomerism, and Worked Example 1.
> - **Section 2** connects organic chemistry to fossil fuels, coal weatherability, biomass, stoichiometric and excess-air hydrocarbon combustion, Orsat dry flue-gas analysis, Higher versus Lower Heating Value, octane/cetane ratings, and Worked Examples 2–5, with cross-links to [[P3B.1 Fuels and Their Properties]] and [[P3B.2 Combustion and Flue Gas Analysis]].
> - **Section 3** develops addition (chain-growth) and condensation (step-growth) polymerization, degree of polymerization, thermoplastics versus thermosets, sulfur vulcanization of rubber, and Worked Example 6.
> - **Section 4** covers extractive metallurgy (smelting, refining, alloying), Portland cement hydration chemistry, intrinsic versus $n$-type and $p$-type semiconductors, carbon nanomaterials, and Worked Example 7.
> - **Section 5** provides six folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Chapter 17: Chemistry (book pp. 506–508: *The Hydrocarbon Series*); Chemistry for Engineers Curriculum Spine (MESL Roadmap Section 10.6). Fuel properties and plant-scale flue-gas calculations continue in [[P3B.1 Fuels and Their Properties]] and [[P3B.2 Combustion and Flue Gas Analysis]].

**How to read this pack.** Sections 1, 3, and 4 combine classification tables with concise formula calculations, while Section 2 contains the heaviest stoichiometry and energy accounting. Work through Examples 1–7 step by step before testing yourself on the folded self-checks in Section 5, and drill the five quick patterns in the 3-Minute Solving Guide.

**Assumed background.** Covalent bonding, hybridization, and isomerism from [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]], and mole balances, balanced chemical equations, and the ideal-gas law from [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]].

---

## 1. Hydrocarbons and Organic Functional Groups

Organic chemistry studies carbon-containing compounds, excluding simple inorganic carbon species such as carbonates ($\text{CO}_3^{2-}$), cyanides ($\text{CN}^-$), and carbon oxides ($\text{CO}$, $\text{CO}_2$). Carbon forms four covalent bonds (**tetravalence**) and links readily to other carbon atoms in chains, branched networks, and rings. These bonding patterns produce millions of distinct organic structures *(Curriculum Spine 10.6)*.

> [!tip] Quick fact
> Organic matter is **generally unstable at very high temperatures**: unlike refractory inorganic ceramics and ionic salts, organic compounds decompose, char (pyrolyze), or oxidize when heated strongly. *(Curriculum Spine 10.6)*

### 1.1 The Four Hydrocarbon Series (Plus Naphthenes and Diolefins)

> [!info] Hydrocarbon
> A **hydrocarbon** is an organic compound composed exclusively of carbon and hydrogen atoms.
>
> *(Capote & Mandawe p. 506)*

Capote & Mandawe (pp. 506–508) classify hydrocarbons into four principal homologous series, each governed by a general molecular formula relating carbon count $n$ to hydrogen count[^genera-typo]. Engineering fuel classification also distinguishes **cycloalkanes (naphthenes)**, which share the $\text{C}_n\text{H}_{2n}$ formula of alkenes, and **diolefins (alkadienes)**, which share the $\text{C}_n\text{H}_{2n-2}$ formula of alkynes *(Capote & Mandawe pp. 506–508; Curriculum Spine 10.6)*.

![[chem-7-01-hydrocarbon-families.png|520]]
*The four hydrocarbon families with their general formulas, hybridization motifs, and atmospheric physical state bands by carbon count, compiled from Capote & Mandawe (pp. 506–508) and engineering fuel classifications.*

| Series / Family | Capote Synonym | General Formula | Carbon Bonding | Representative Compounds (Capote pp. 507–508 & Engineering Fuels) |
|---|---|---|---|---|
| **Alkanes** | Methane series / **Paraffins** | $\text{C}_n\text{H}_{2n+2}$ ($n \ge 1$) | Single $\text{C—C}$ ($sp^3$), saturated | Methane ($\text{CH}_4$), Ethane ($\text{C}_2\text{H}_6$), Propane ($\text{C}_3\text{H}_8$), Butane ($\text{C}_4\text{H}_{10}$), Pentane ($\text{C}_5\text{H}_{12}$), Hexane ($\text{C}_6\text{H}_{14}$), Heptane ($\text{C}_7\text{H}_{16}$), Octane ($\text{C}_8\text{H}_{18}$), Nonane ($\text{C}_9\text{H}_{20}$), Decane ($\text{C}_{10}\text{H}_{22}$), Pentadecane ($\text{C}_{15}\text{H}_{32}$) |
| **Alkenes** | Ethylene series / **Olefins** | $\text{C}_n\text{H}_{2n}$ ($n \ge 2$) | One $\text{C=C}$ double bond ($sp^2$), unsaturated | Ethene / ethylene ($\text{C}_2\text{H}_4$)[^enthene-typo], Propene ($\text{C}_3\text{H}_6$), Butene ($\text{C}_4\text{H}_8$), Pentene ($\text{C}_5\text{H}_{10}$), Hexene ($\text{C}_6\text{H}_{12}$) |
| **Cycloalkanes** | **Naphthenes** | $\text{C}_n\text{H}_{2n}$ ($n \ge 3$) | Single $\text{C—C}$ bonds in a closed ring, saturated | Cyclopropane ($\text{C}_3\text{H}_6$), Cyclopentane ($\text{C}_5\text{H}_{10}$), Cyclohexane ($\text{C}_6\text{H}_{12}$) |
| **Alkynes** | Acetylene series | $\text{C}_n\text{H}_{2n-2}$ ($n \ge 2$) | One $\text{C}\equiv\text{C}$ triple bond ($sp$), unsaturated | Ethyne / acetylene ($\text{C}_2\text{H}_2$)[^enthyne-typo], Propyne ($\text{C}_3\text{H}_4$), Butyne ($\text{C}_4\text{H}_6$), Pentyne ($\text{C}_5\text{H}_8$) |
| **Diolefins** | Alkadienes | $\text{C}_n\text{H}_{2n-2}$ ($n \ge 3$) | Two $\text{C=C}$ double bonds, unsaturated | 1,3-Butadiene ($\text{C}_4\text{H}_6$), Isoprene ($\text{C}_5\text{H}_8$) |
| **Aromatics** | Benzene series | $\text{C}_n\text{H}_{2n-6}$ ($n \ge 6$)[^aromatic-scope] | Planar conjugated 6-carbon ring | Benzene ($\text{C}_6\text{H}_6$), Toluene ($\text{C}_7\text{H}_8$), Xylenes & Ethylbenzene ($\text{C}_8\text{H}_{10}$) |

*(Capote & Mandawe pp. 506–508; Curriculum Spine 10.6)*

> [!tip] Quick fact
> **Saturated** hydrocarbons (paraffins/alkanes and naphthenes/cycloalkanes) contain only single carbon–carbon bonds and hold the maximum hydrogen count for their skeleton. **Unsaturated** hydrocarbons (olefins/alkenes, alkynes, diolefins) contain double or triple carbon–carbon bonds and undergo addition reactions much more readily than paraffins. *(Curriculum Spine 10.6)*

### 1.2 Carbon-count physical state rule

Because hydrocarbons are nonpolar molecules governed by London dispersion forces, molecular mass and chain length dictate boiling point and ambient state. At ordinary atmospheric conditions ($1\text{ atm}$, $\sim 20\text{–}25\ ^\circ\text{C}$) *(Curriculum Spine 10.6; [[P3B.1 Fuels and Their Properties]])*:

- **$\text{C}_1$ to $\text{C}_4$ molecules:** **Gases** (methane, ethane, propane, butane).
- **$\text{C}_5$ to $\text{C}_{15}$ molecules:** **Volatile light oils** (gasoline $\text{C}_5$–$\text{C}_{12}$, kerosene and jet fuel $\text{C}_{10}$–$\text{C}_{15}$).
- **$\text{C}_{16}$ to $\text{C}_{26}$ molecules:** **Heavy oils** (diesel gas oils, heavy fuel oils, lubricating base oils).
- **Above $\text{C}_{26}$:** **Semi-solids and solids** (paraffin wax, greases, asphaltic residuum).

### 1.3 Halogenated hydrocarbons and common functional groups

Replacing one or more hydrogen atoms on a hydrocarbon skeleton with a halogen ($\text{F, Cl, Br, I}$) or a heteroatom group ($\text{O, N, S}$) defines an organic **functional group**, which determines chemical reactivity and physical properties *(Curriculum Spine 10.6)*:

- **Halogenated hydrocarbons (halocarbons / refrigerants):**
  - **Methylene chloride (dichloromethane):** $\text{CH}_2\text{Cl}_2$, an industrial solvent and paint stripper. Carbon is tetravalent ($2\text{ H} + 2\text{ Cl} = 4$ bonds)[^ch2cl3-trap].
  - **R-12 (dichlorodifluoromethane):** $\text{CCl}_2\text{F}_2$, a legacy chlorofluorocarbon (CFC) refrigerant phased out under the Montreal Protocol because photolytic chlorine radicals destroy stratospheric ozone ($\text{O}_3$).
- **Oxygen-containing and nitrogen-containing functional groups:**

| Functional Group | General Structure | Characteristic Suffix / Link | Engineering Example & Formula |
|---|---|---|---|
| **Alcohol** | $\text{R—OH}$ | Hydroxyl group ($-\text{OH}$) | Ethanol ($\text{C}_2\text{H}_5\text{OH}$, molecular formula $\text{C}_2\text{H}_6\text{O}$); fuel blend & solvent |
| **Ether** | $\text{R—O—R}'$ | Oxygen bridge between two carbons | Dimethyl ether ($\text{CH}_3\text{OCH}_3$, isomer of ethanol) |
| **Aldehyde** | $\text{R—CHO}$ | Terminal carbonyl ($\text{C=O}$) with $\text{H}$ | Formaldehyde ($\text{HCHO}$); phenolic resin precursor |
| **Ketone** | $\text{R—CO—R}'$ | Internal carbonyl between two carbons | Acetone ($\text{CH}_3\text{COCH}_3$); industrial solvent |
| **Carboxylic acid** | $\text{R—COOH}$ | Carboxyl group (weak organic acid) | Acetic acid ($\text{CH}_3\text{COOH}$); adipic acid (Nylon 6,6 monomer) |
| **Ester** | $\text{R—COO—R}'$ | Condensation of acid + alcohol | Polyethylene terephthalate (PET) ester linkages |
| **Amine** | $\text{R—NH}_2$ | Organic derivative of $\text{NH}_3$ (weak base) | Hexamethylenediamine; $\text{CO}_2$-capture amine scrubbers |
| **Amide / Urea** | $\text{R—CONH}_2$ | Carbonyl bonded to nitrogen | **Urea (carbamide)**, $(\text{NH}_2)_2\text{CO}$: water-soluble compound made from $\text{NH}_3$ and $\text{CO}_2$, used in fertilizers and diesel SCR ($\text{NO}_x$ control) |

*(Curriculum Spine 10.6)*

### 1.4 Structural Isomerism

> [!info] Structural (Constitutional) Isomers
> **Structural isomers** are compounds with the **same molecular formula** but **different atom-to-atom connectivity**, and they exhibit distinct physical and chemical properties.
>
> *(Curriculum Spine 10.6; [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]])*

Two engineering cases illustrate why connectivity matters:
1. **Chain branching ($\text{C}_4\text{H}_{10}$):** $n$-Butane (straight chain, $\text{CH}_3\text{CH}_2\text{CH}_2\text{CH}_3$, boiling point $-0.5\ ^\circ\text{C}$) versus isobutane (methylpropane, $\text{CH(CH}_3)_3$, boiling point $-11.7\ ^\circ\text{C}$). Branching reduces surface contact and weakens London dispersion forces. That reduced contact lowers the boiling point and raises octane rating in spark-ignition fuels.
2. **Functional-group isomerism ($\text{C}_2\text{H}_6\text{O}$):** Ethanol ($\text{C}_2\text{H}_5\text{OH}$, boiling point $78.4\ ^\circ\text{C}$, forms hydrogen bonds via $-\text{OH}$) versus dimethyl ether ($\text{CH}_3\text{OCH}_3$, boiling point $-24.8\ ^\circ\text{C}$, lacks an $\text{O—H}$ bond).

> [!example] Worked Example 1. Hydrocarbon Formula Identification, Molar Mass, and Gas-Law Tank Analysis
> *(Board-format synthesis on Capote pp. 506–508 & Curriculum Spine 10.6)*
>
> **(a)** Classify **heptane**, **hexene**, **propyne**, and **toluene** by hydrocarbon family, write each chemical formula, and compute each molar mass using IUPAC atomic weights ($\text{C} = 12.011$, $\text{H} = 1.008\text{ g/mol}$).
> **(b)** A $2.00\text{ kg}$ sample of an unknown alkane gas is confined in a rigid $1.00\text{ m}^3$ tank at $200.0\text{ kPa}$ absolute and $88.0\ ^\circ\text{C}$. Identify the gas.
>
> **Basis:** Ideal gas behavior ($R_u = 8.3145\text{ kJ/(kmol}\cdot\text{K)}$); Capote & Mandawe general formulas (pp. 506–508).
>
> **Step 1 (Part a — Match suffix/name to general formula):**
> - **Heptane** (`-ane`, alkane, $n = 7$): $\text{C}_7\text{H}_{2(7)+2} = \mathbf{\text{C}_7\text{H}_{16}}$
> - **Hexene** (`-ene`, alkene, $n = 6$): $\text{C}_6\text{H}_{2(6)} = \mathbf{\text{C}_6\text{H}_{12}}$
> - **Propyne** (`-yne`, alkyne, $n = 3$): $\text{C}_3\text{H}_{2(3)-2} = \mathbf{\text{C}_3\text{H}_4}$
> - **Toluene** (methylbenzene, aromatic, $n = 7$): $\text{C}_7\text{H}_{2(7)-6} = \mathbf{\text{C}_7\text{H}_8}$
>
> **Step 2 (Part a — Compute molar masses):**
> $$M_{\text{C}_7\text{H}_{16}} = 7(12.011\text{ g/mol}) + 16(1.008\text{ g/mol}) = 84.077 + 16.128 = 100.205\text{ g/mol}\ (\approx 100\text{ g/mol})$$
> $$M_{\text{C}_6\text{H}_{12}} = 6(12.011\text{ g/mol}) + 12(1.008\text{ g/mol}) = 72.066 + 12.096 = 84.162\text{ g/mol}\ (\approx 84\text{ g/mol})$$
> $$M_{\text{C}_3\text{H}_4} = 3(12.011\text{ g/mol}) + 4(1.008\text{ g/mol}) = 36.033 + 4.032 = 40.065\text{ g/mol}\ (\approx 40\text{ g/mol})$$
> $$M_{\text{C}_7\text{H}_8} = 7(12.011\text{ g/mol}) + 8(1.008\text{ g/mol}) = 84.077 + 8.064 = 92.141\text{ g/mol}\ (\approx 92\text{ g/mol})$$
>
> **Step 3 (Part b — Convert temperature to Kelvin and find specific gas constant $R$):**
> $$T = 88.0\ ^\circ\text{C} + 273.15 = 361.15\text{ K}$$
> $$R = \frac{P V}{m T} = \frac{(200.0\text{ kPa})(1.00\text{ m}^3)}{(2.00\text{ kg})(361.15\text{ K})} = 0.27689\ \text{kJ/(kg}\cdot\text{K)}$$
>
> **Step 4 (Part b — Solve for molar mass $M$ and match alkane):**
> $$M = \frac{R_u}{R} = \frac{8.3145\ \text{kJ/(kmol}\cdot\text{K)}}{0.27689\ \text{kJ/(kg}\cdot\text{K)}} = 30.03\text{ kg/kmol}$$
> Check alkane mass $12.011n + 1.008(2n+2) = 14.027n + 2.016 = 30.03 \implies n \approx 2.00$, giving **ethane ($\text{C}_2\text{H}_6$, $M = 30.07\text{ kg/kmol}$)**.
>
> > [!success] Answer
> > **(a)** Heptane $\text{C}_7\text{H}_{16}$ ($100.21\text{ g/mol}$); Hexene $\text{C}_6\text{H}_{12}$ ($84.16\text{ g/mol}$); Propyne $\text{C}_3\text{H}_4$ ($40.07\text{ g/mol}$); Toluene $\text{C}_7\text{H}_8$ ($92.14\text{ g/mol}$).
> > **(b)** $M = 30.03\text{ kg/kmol} \implies$ **Ethane ($\text{C}_2\text{H}_6$)**.

---

## 2. Fuels and Combustion Chemistry

> [!info] Fuel and Combustion
> A **fuel** is a substance with sufficient carbon and/or hydrogen (and minor sulfur) to undergo exothermic oxidation and release useful quantities of heat. **Combustion** is rapid oxidation of those combustible elements with oxygen, accompanied by flame and high-temperature energy release.
>
> *(Curriculum Spine 10.6; [[P3B.1 Fuels and Their Properties]])*

In any practical fuel, **carbon ($\text{C}$), hydrogen ($\text{H}$), and sulfur ($\text{S}$)** are the only heat-releasing elements. **Oxygen ($\text{O}$)** present inside a fuel is already bound in oxidized groups and is **non-combustible**; nitrogen ($\text{N}$), moisture, and ash are inert diluents that lower heating value *(Curriculum Spine 10.6; [[P3B.1 Fuels and Their Properties]])*.

### 2.1 Fossil fuels, coal weatherability, and biofuels

- **Coal (solid fossil fuel):** Formed by coalification of plant matter under pressure and heat, ranked from lowest to highest fixed-carbon content and heating value as **peat $\to$ lignite $\to$ sub-bituminous $\to$ bituminous $\to$ anthracite**. An important handling metric for stockpiled coal is **weatherability**: the ability of coal to withstand exposure to wind, rain, sun, and freeze-thaw cycles without excessive crumbling (slacking) into fines.
- **Petroleum refining (liquid fossil fuel):** Crude oil is separated in a fractional distillation tower by boiling-point range: refinery gases ($\text{C}_1$–$\text{C}_4$), light naphtha/gasoline ($\text{C}_5$–$\text{C}_{12}$), kerosene/jet fuel ($\text{C}_{10}$–$\text{C}_{15}$), diesel/light fuel oil ($\text{C}_{14}$–$\text{C}_{20}$), heavy fuel oil and lubricating base stocks ($\text{C}_{20}$–$\text{C}_{40}$), and asphalt residuum ($>\text{C}_{40}$).
- **Natural gas (gaseous fossil fuel):** Predominantly **methane ($\text{CH}_4$, typically $80\text{–}95\%$ by volume)** with smaller fractions of ethane, propane, butane, $\text{N}_2$, and $\text{CO}_2$. Liquefied petroleum gas (LPG) consists mainly of propane ($\text{C}_3\text{H}_8$) and butane ($\text{C}_4\text{H}_{10}$) stored under moderate pressure.
- **Biomass and biofuels:** **Biomass** is organic matter produced by plants on land or in water through photosynthesis (wood, bagasse, rice husks, algae). Biochemical or thermochemical upgrading yields **bioethanol** ($\text{C}_2\text{H}_5\text{OH}$ by sugar fermentation), **biodiesel** (fatty acid methyl esters, FAME, by transesterification of vegetable oils or tallow), and **biogas** ($\text{CH}_4 + \text{CO}_2$ by anaerobic digestion).

### 2.2 Stoichiometric combustion, excess air, and Orsat dry analysis

![[chem-7-02-combustion-orsat-flow.png|520]]
*Combustion mass balance for hydrocarbon $\text{C}_x\text{H}_y$ with atmospheric air ($\text{O}_2 + 3.76\text{ N}_2$), Orsat dry-basis gas analysis, and the latent-heat split between HHV and LHV.*

Standard combustion calculations model dry air as $21\%\ \text{O}_2$ and $79\%\ \text{N}_2$ by volume (mole basis), giving $79/21 \approx 3.76\text{ kmol }\text{N}_2$ per $\text{kmol }\text{O}_2$, or $4.76\text{ kmol}$ of dry air per $\text{kmol }\text{O}_2$, with apparent molar mass $M_{\text{air}} = 28.97\text{ kg/kmol}$ *(Curriculum Spine 10.6; [[P3B.2 Combustion and Flue Gas Analysis]])*.

For complete stoichiometric (theoretical) combustion of a hydrocarbon $\text{C}_x\text{H}_y$, the balanced chemical equation per $\text{kmol}$ of fuel is:

$$\text{C}_x\text{H}_y + \left(x + \frac{y}{4}\right)(\text{O}_2 + 3.76\text{ N}_2) \longrightarrow x\,\text{CO}_2 + \frac{y}{2}\,\text{H}_2\text{O} + 3.76\left(x + \frac{y}{4}\right)\text{N}_2$$

Let $a_{\text{th}} = x + y/4$ be the stoichiometric moles of $\text{O}_2$ per mole of fuel. The **stoichiometric air-fuel ratio ($\text{AF}_{\text{th}}$)** on mole and mass bases is:

$$\text{AF}_{\text{mol, th}} = 4.76\,a_{\text{th}}\ \left[\frac{\text{kmol air}}{\text{kmol fuel}}\right], \qquad \text{AF}_{\text{mass, th}} = \frac{4.76\,a_{\text{th}}\,M_{\text{air}}}{M_{\text{fuel}}}\ \left[\frac{\text{kg air}}{\text{kg fuel}}\right]$$

Real boilers and engines supply **excess air** to ensure complete mixing and prevent unburned $\text{CO}$ or soot. If actual air supplied is $(1 + \text{EA})$ times theoretical air (where $\text{EA} = \%\text{excess air}/100$), then $a_{\text{act}} = (1 + \text{EA})\,a_{\text{th}}$, and the unreacted excess oxygen ($\text{EA}\cdot a_{\text{th}}$) passes into the flue gas. Notice the terminology convention: **$120\%$ theoretical air** equals **$20\%$ excess air**.

> [!info] Orsat Flue-Gas Analysis
> An **Orsat apparatus** measures the volumetric (mole) percentages of $\text{CO}_2$, $\text{O}_2$, and $\text{CO}$ in a cooled flue-gas sample by selective chemical absorption, with $\text{N}_2$ determined by difference ($100\% - \%\text{CO}_2 - \%\text{O}_2 - \%\text{CO}$). Because the sample sits over water at ambient temperature, water vapor has condensed out, so Orsat readings are strictly on a **dry-gas basis**.
>
> *(Curriculum Spine 10.6; [[P3B.2 Combustion and Flue Gas Analysis]])*

### 2.3 Higher vs. Lower Heating Value, Octane Number, and Cetane Number

- **Higher Heating Value (HHV, gross):** Heat released when a unit mass (or mole) of fuel burns completely at standard reference temperature ($25\ ^\circ\text{C}$) and all $\text{H}_2\text{O}$ in the products is **condensed to liquid** ($\text{H}_2\text{O}(l)$).
- **Lower Heating Value (LHV, net):** Heat released when all $\text{H}_2\text{O}$ in the products remains **vapor** ($\text{H}_2\text{O}(g)$), which matches practical boiler stacks and engine exhausts. They differ by the latent heat of vaporization of the water formed:

$$\text{LHV} = \text{HHV} - \left(\frac{m_{\text{H}_2\text{O}}}{m_{\text{fuel}}}\right) h_{fg}, \qquad \frac{m_{\text{H}_2\text{O}}}{m_{\text{fuel}}} = \frac{(y/2)\,M_{\text{H}_2\text{O}}}{M_{\text{fuel}}} \approx 9\,w_{\text{H}}$$

where $h_{fg}(25\ ^\circ\text{C}) \approx 2442\text{ kJ/kg H}_2\text{O}$ and $w_{\text{H}}$ is the mass fraction of hydrogen in the fuel.

- **Octane number (spark-ignition / Otto engines):** Measures a gasoline's resistance to premature autoignition (**engine knock**). Scale anchors: $n$-heptane ($\text{C}_7\text{H}_{16}$) $= 0$; isooctane ($2,2,4$-trimethylpentane, $\text{C}_8\text{H}_{18}$) $= 100$. Higher octane allows higher compression ratios without knocking.
- **Cetane number (compression-ignition / Diesel engines):** Measures a diesel fuel's **ignition quality** (shortness of ignition delay upon injection into hot compressed air). Scale anchors: $n$-hexadecane / cetane ($\text{C}_{16}\text{H}_{34}$) $= 100$; $\alpha$-methylnaphthalene ($0$, modern scale uses heptamethylnonane $= 15$). High-octane fuels resist autoignition and therefore have **low** cetane numbers, and vice versa *(Curriculum Spine 10.6; [[P3B.1 Fuels and Their Properties]])*.

> [!example] Worked Example 2. Stoichiometric Air-Fuel Ratio of Liquid Octane ($\text{C}_8\text{H}_{18}$)
> *(Board-format calculation, Curriculum Spine 10.6)*
>
> Determine the balanced stoichiometric combustion equation for $1\text{ kmol}$ of octane ($\text{C}_8\text{H}_{18}$) with dry air ($\text{O}_2 + 3.76\text{ N}_2$), and compute the theoretical air-fuel ratio on both a mole basis and a mass basis.
>
> **Basis:** Complete combustion with dry air ($M_{\text{air}} = 28.97\text{ kg/kmol}$); IUPAC molar masses $\text{C} = 12.011$, $\text{H} = 1.008\text{ kg/kmol}$.
>
> **Step 1 (Balance $\text{C}$, $\text{H}$, and $\text{O}_2$):**
> Here $x = 8$ and $y = 18$:
> $$a_{\text{th}} = x + \frac{y}{4} = 8 + \frac{18}{4} = 12.5\text{ kmol O}_2/\text{kmol fuel}$$
> $$n_{\text{N}_2} = 3.76(12.5) = 47.0\text{ kmol N}_2/\text{kmol fuel}$$
> $$\text{C}_8\text{H}_{18} + 12.5(\text{O}_2 + 3.76\text{ N}_2) \longrightarrow 8\,\text{CO}_2 + 9\,\text{H}_2\text{O} + 47.0\,\text{N}_2$$
>
> **Step 2 (Mole-basis air-fuel ratio):**
> $$\text{AF}_{\text{mol, th}} = 12.5(1 + 3.76) = 12.5 \times 4.76 = 59.5\ \text{kmol air/kmol fuel}$$
>
> **Step 3 (Mass-basis air-fuel ratio):**
> $$M_{\text{C}_8\text{H}_{18}} = 8(12.011\text{ kg/kmol}) + 18(1.008\text{ kg/kmol}) = 114.232\text{ kg/kmol}$$
> $$m_{\text{air}} = (59.5\text{ kmol air})(28.97\text{ kg/kmol}) = 1723.72\text{ kg air}$$
> $$\text{AF}_{\text{mass, th}} = \frac{1723.72\text{ kg air}}{114.232\text{ kg fuel}} = 15.09\ \text{kg air/kg fuel}$$
> *(Using integer board masses $\text{C}=12, \text{H}=1 \implies M = 114\text{ kg/kmol}$, giving $1723.72/114 = 15.12\text{ kg/kg}$.)*
>
> > [!success] Answer
> > $\text{AF}_{\text{mol, th}} = \mathbf{59.5\text{ kmol air/kmol }\text{C}_8\text{H}_{18}}$; $\text{AF}_{\text{mass, th}} = \mathbf{15.09\text{ kg air/kg }\text{C}_8\text{H}_{18}}$ ($\approx 15.1$).

> [!example] Worked Example 3. Methane ($\text{CH}_4$) Combustion with 20% Excess Air
> *(Board-format calculation, Curriculum Spine 10.6)*
>
> Methane ($\text{CH}_4$) is burned completely with $20\%$ excess dry air ($120\%$ theoretical air). Write the balanced reaction per $\text{kmol}$ of $\text{CH}_4$, find the actual air-fuel ratio on a mass basis, and determine the dry-basis Orsat composition ($\%\text{CO}_2, \%\text{O}_2, \%\text{N}_2$).
>
> **Basis:** $1\text{ kmol }\text{CH}_4$ ($M = 16.043\text{ kg/kmol}$); dry air ($\text{O}_2 + 3.76\text{ N}_2$, $M_{\text{air}} = 28.97\text{ kg/kmol}$).
>
> **Step 1 (Theoretical and actual air moles):**
> $$a_{\text{th}} = 1 + \frac{4}{4} = 2.00\text{ kmol O}_2$$
> $$a_{\text{act}} = 1.20(2.00) = 2.40\text{ kmol O}_2$$
> $$n_{\text{N}_2} = 3.76(2.40) = 9.024\text{ kmol N}_2, \qquad n_{\text{air, act}} = 4.76(2.40) = 11.424\text{ kmol air}$$
>
> **Step 2 (Balanced equation and actual mass $\text{AF}$):**
> $$\text{CH}_4 + 2.40(\text{O}_2 + 3.76\text{ N}_2) \longrightarrow 1.00\,\text{CO}_2 + 2.00\,\text{H}_2\text{O} + 0.40\,\text{O}_2 + 9.024\,\text{N}_2$$
> $$\text{AF}_{\text{mass, act}} = \frac{(11.424\text{ kmol air})(28.97\text{ kg/kmol})}{16.043\text{ kg CH}_4} = \frac{330.95\text{ kg air}}{16.043\text{ kg CH}_4} = 20.63\ \text{kg air/kg CH}_4$$
>
> **Step 3 (Dry product moles and Orsat volume percentages):**
> Excluding the $2.00\text{ kmol}$ of condensed $\text{H}_2\text{O}$:
> $$n_{\text{dry}} = 1.00 + 0.40 + 9.024 = 10.424\text{ kmol dry gas}$$
> $$\%\text{CO}_2 = \frac{1.00}{10.424} \times 100\% = 9.59\%, \quad \%\text{O}_2 = \frac{0.40}{10.424} \times 100\% = 3.84\%, \quad \%\text{N}_2 = \frac{9.024}{10.424} \times 100\% = 86.57\%$$
>
> > [!success] Answer
> > $\text{AF}_{\text{mass, act}} = \mathbf{20.63\text{ kg air/kg CH}_4}$; dry Orsat analysis: **$\mathbf{9.59\%\ \text{CO}_2}$, $\mathbf{3.84\%\ \text{O}_2}$, $\mathbf{86.57\%\ \text{N}_2}$**.

> [!example] Worked Example 4. Converting Higher Heating Value (HHV) to Lower Heating Value (LHV) for Propane
> *(Board-format calculation using Cengel Table A-27 property data)*
>
> At $25\ ^\circ\text{C}$, the Higher Heating Value of gaseous propane ($\text{C}_3\text{H}_8$) is $\text{HHV} = 50,350\text{ kJ/kg}$, and the latent heat of vaporization of water at $25\ ^\circ\text{C}$ is $h_{fg} = 2442\text{ kJ/kg}$. Calculate the Lower Heating Value ($\text{LHV}$) in $\text{kJ/kg}$ and $\text{kJ/kmol}$.
>
> **Basis:** Complete combustion $\text{C}_3\text{H}_8 + 5\text{ O}_2 \to 3\text{ CO}_2 + 4\text{ H}_2\text{O}$; $M_{\text{C}_3\text{H}_8} = 44.097\text{ kg/kmol}$, $M_{\text{H}_2\text{O}} = 18.015\text{ kg/kmol}$.
>
> **Step 1 (Mass of $\text{H}_2\text{O}$ formed per kg of propane):**
> $$\frac{m_{\text{H}_2\text{O}}}{m_{\text{fuel}}} = \frac{(4\text{ kmol H}_2\text{O})(18.015\text{ kg/kmol})}{(1\text{ kmol C}_3\text{H}_8)(44.097\text{ kg/kmol})} = 1.6341\ \frac{\text{kg H}_2\text{O}}{\text{kg fuel}}$$
>
> **Step 2 (Subtract latent heat of condensation):**
> $$\text{LHV} = \text{HHV} - \left(\frac{m_{\text{H}_2\text{O}}}{m_{\text{fuel}}}\right) h_{fg} = 50,350\text{ kJ/kg} - (1.6341\text{ kg H}_2\text{O/kg fuel})(2442\text{ kJ/kg H}_2\text{O})$$
> $$\text{LHV} = 50,350 - 3,990.5 = 46,359.5\text{ kJ/kg}\ (\approx 46,360\text{ kJ/kg})$$
>
> **Step 3 (Convert to molar basis):**
> $$\overline{\text{LHV}} = (46,359.5\text{ kJ/kg})(44.097\text{ kg/kmol}) = 2,044,313\text{ kJ/kmol}\ (\approx 2.044 \times 10^6\text{ kJ/kmol})$$
>
> > [!success] Answer
> > $\text{LHV} = \mathbf{46,360\text{ kJ/kg}}$ ($\mathbf{2.044 \times 10^6\text{ kJ/kmol}}$).

> [!example] Worked Example 5. Orsat Dry Flue-Gas Back-Calculation for a Hydrocarbon Fuel
> *(Board-format calculation, Curriculum Spine 10.6 & [[P3B.2 Combustion and Flue Gas Analysis]])*
>
> An Orsat dry-basis volumetric analysis of flue gas from burning an unknown liquid hydrocarbon ($\text{C}_x\text{H}_y$) gives $11.5\%\ \text{CO}_2$, $0.5\%\ \text{CO}$, $4.2\%\ \text{O}_2$, and $83.8\%\ \text{N}_2$. Determine **(a)** the fuel's atomic $\text{H/C}$ ratio and mass percentages of $\text{C}$ and $\text{H}$, **(b)** the actual air-fuel ratio on a mass basis, and **(c)** the percent excess air.
>
> **Basis:** $100\text{ kmol}$ of dry flue gas (all nitrogen enters from air; no fuel-bound $\text{O}$ or $\text{N}$).
>
> **Step 1 (Carbon balance to find moles of carbon $x$):**
> $$\text{C}_x\text{H}_y + a(\text{O}_2 + 3.76\text{ N}_2) \longrightarrow 11.5\,\text{CO}_2 + 0.5\,\text{CO} + 4.2\,\text{O}_2 + 83.8\,\text{N}_2 + b\,\text{H}_2\text{O}$$
> $$x = 11.5 + 0.5 = 12.0\text{ kmol C}$$
>
> **Step 2 (Nitrogen balance to find $\text{O}_2$ supplied by air):**
> $$3.76\,a = 83.8 \implies a = \frac{83.8}{3.76} = 22.287\text{ kmol O}_2$$
>
> **Step 3 (Oxygen balance to find water $b$ and fuel hydrogen $y$):**
> $$\text{O}_2\text{ accounted in dry gas} = 11.5 + \frac{1}{2}(0.5) + 4.2 = 15.95\text{ kmol O}_2$$
> $$\frac{b}{2} = a - 15.95 = 22.287 - 15.95 = 6.337\text{ kmol O}_2 \implies b = 12.674\text{ kmol H}_2\text{O}$$
> $$y = 2b = 2(12.674) = 25.349\text{ kmol H}$$
>
> **Step 4 (Part a — Atomic $\text{H/C}$ ratio and mass composition):**
> $$\frac{y}{x} = \frac{25.349}{12.0} = 2.11\quad (\text{fuel formula } \sim \text{CH}_{2.11})$$
> $$m_{\text{C}} = (12.0\text{ kmol})(12.011\text{ kg/kmol}) = 144.13\text{ kg}, \quad m_{\text{H}} = (25.349\text{ kmol})(1.008\text{ kg/kmol}) = 25.55\text{ kg}$$
> $$m_{\text{fuel}} = 144.13 + 25.55 = 169.68\text{ kg} \implies w_{\text{C}} = \frac{144.13}{169.68} = 84.94\%, \quad w_{\text{H}} = 15.06\%$$
>
> **Step 5 (Parts b & c — Actual air-fuel ratio and percent excess air):**
> $$m_{\text{air, act}} = (22.287 \times 4.76\text{ kmol})(28.97\text{ kg/kmol}) = 3073.34\text{ kg}$$
> $$\text{AF}_{\text{act}} = \frac{3073.34\text{ kg air}}{169.68\text{ kg fuel}} = 18.11\ \text{kg air/kg fuel}$$
> $$a_{\text{th}} = x + \frac{y}{4} = 12.0 + \frac{25.349}{4} = 18.337\text{ kmol O}_2$$
> $$\%\text{Excess Air} = \frac{a - a_{\text{th}}}{a_{\text{th}}} \times 100\% = \frac{22.287 - 18.337}{18.337} \times 100\% = 21.54\%$$
>
> > [!success] Answer
> > **(a)** $\text{H/C} = \mathbf{2.11}$ ($\mathbf{84.94\%\ \text{C}}$, $\mathbf{15.06\%\ \text{H}}$ by mass); **(b)** $\text{AF}_{\text{act}} = \mathbf{18.11\text{ kg air/kg fuel}}$; **(c)** Excess air $= \mathbf{21.54\%}$.

---

## 3. Polymers and Polymerization Chemistry

> [!info] Polymer, Monomer, and Degree of Polymerization ($DP$)
> A **polymer** is a macromolecule built from many covalently linked small repeating structural units (**mers**), formed from reactive small molecules called **monomers**. The **degree of polymerization ($DP$)** is the average number of repeat units per polymer chain:
>
> $$DP = \frac{\overline{M}_n}{M_0}$$
>
> where $\overline{M}_n$ is the number-average polymer molecular weight ($\text{g/mol}$) and $M_0$ is the molar mass of one repeat unit ($\text{g/mol}$). *(Curriculum Spine 10.6)*

![[chem-7-03-addition-vs-condensation-polymers.png|520]]
*Addition (chain-growth) versus condensation (step-growth) polymerization mechanisms, alongside thermoplastic, thermoset, and vulcanized elastomer chain architectures.*

### 3.1 Addition (Chain-Growth) vs. Condensation (Step-Growth) Polymerization

| Feature | Addition (Chain-Growth) Polymerization | Condensation (Step-Growth) Polymerization |
|---|---|---|
| **Monomer requirement** | Unsaturated carbon–carbon bond ($\text{C=C}$ vinyl monomer) | Two or more reactive functional groups ($-\text{OH}, -\text{COOH}, -\text{NH}_2$) |
| **Small-molecule byproduct** | **None** ($100\%$ atom economy; repeat unit formula equals monomer formula) | **Eliminates a small molecule** (typically $\text{H}_2\text{O}$, $\text{HCl}$, or $\text{CH}_3\text{OH}$) per linkage |
| **Growth mechanism** | Rapid chain propagation from an active radical, cation, or catalyst site | Stepwise coupling of any two functional ends; high $DP$ requires near-$100\%$ conversion |
| **Engineering examples** | **PE** (polyethylene, $-[\text{CH}_2\text{CH}_2]-$), **PP** (polypropylene), **PVC** (polyvinyl chloride, $-[\text{CH}_2\text{CHCl}]-$), **PS** (polystyrene), **PTFE** (Teflon, $-[\text{CF}_2\text{CF}_2]-$) | **Nylon 6,6** (polyamide from hexamethylenediamine + adipic acid, releases $\text{H}_2\text{O}$), **PET** (polyester), **Bakelite** (phenol-formaldehyde resin, releases $\text{H}_2\text{O}$) |

*(Curriculum Spine 10.6)*

### 3.2 Thermoplastics, thermosets, elastomers, and vulcanization

Polymer mechanical and thermal behavior depends on how individual macromolecular chains interact *(Curriculum Spine 10.6)*:

- **Thermoplastics:** Linear or lightly branched chains held together by secondary intermolecular forces (van der Waals or hydrogen bonds). Heating overcomes secondary bonds so the polymer softens and melts reversibly for remolding (PE, PP, PVC, PS, PET, Nylon).
- **Thermosets:** Heavily cross-linked 3D covalent networks cured by heat or chemical hardeners. Because covalent cross-links cannot melt without breaking primary bonds, thermosets remain rigid until they char or decompose (epoxy, Bakelite phenolic, melamine, unsaturated polyesters).
- **Elastomers and vulcanization:** Loosely coiled amorphous polymers with **sparse covalent cross-links** that allow large reversible elastic strains ($>100\%$) without permanent viscous flow. In **vulcanization of rubber** (discovered by Charles Goodyear), natural polyisoprene or synthetic diene rubber is heated with sulfur ($\text{S}$), forming disulfide/polysulfide ($-\text{S}_x-$) bridges across residual $\text{C=C}$ sites between adjacent chains. Increasing sulfur cross-link density raises stiffness and hardness while lowering elongation (soft rubber uses $\sim 1\text{–}3\%$ sulfur; hard ebonite uses $>30\%$ sulfur).

> [!example] Worked Example 6. Degree of Polymerization and Polymer Composition
> *(Board-format calculation, Curriculum Spine 10.6)*
>
> **(a)** High-density polyethylene (HDPE, repeat unit $-\text{CH}_2\text{CH}_2-$) has a number-average molecular weight $\overline{M}_n = 140,270\text{ g/mol}$. Find its degree of polymerization ($DP$).
> **(b)** Polyvinyl chloride (PVC, repeat unit $-\text{CH}_2\text{CHCl}-$) has $DP = 1,200$. Compute its number-average molecular weight and the mass percentage of chlorine in PVC.
>
> **Basis:** IUPAC atomic masses $\text{C} = 12.011$, $\text{H} = 1.008$, $\text{Cl} = 35.453\text{ g/mol}$; addition polymers (no lost byproduct).
>
> **Step 1 (Part a — HDPE repeat-unit molar mass and $DP$):**
> $$M_{0,\text{PE}} = 2(12.011\text{ g/mol}) + 4(1.008\text{ g/mol}) = 28.054\text{ g/mol}$$
> $$DP = \frac{\overline{M}_n}{M_{0,\text{PE}}} = \frac{140,270\text{ g/mol}}{28.054\text{ g/mol}} = 5,000\text{ repeat units}$$
>
> **Step 2 (Part b — PVC repeat-unit molar mass, $\overline{M}_n$, and $\% \text{Cl}$):**
> $$M_{0,\text{PVC}} = 2(12.011\text{ g/mol}) + 3(1.008\text{ g/mol}) + 35.453\text{ g/mol} = 62.499\text{ g/mol}$$
> $$\overline{M}_n = DP \times M_{0,\text{PVC}} = (1,200)(62.499\text{ g/mol}) = 74,998.8\text{ g/mol}\ (\approx 75.0\text{ kg/mol})$$
> $$\%\text{Cl} = \frac{35.453\text{ g/mol}}{62.499\text{ g/mol}} \times 100\% = 56.73\%$$
>
> > [!success] Answer
> > **(a)** $DP = \mathbf{5,000}$; **(b)** $\overline{M}_n = \mathbf{75,000\text{ g/mol}}$ ($75.0\text{ kg/mol}$), Chlorine content $= \mathbf{56.73\%}$.

---

## 4. Metallurgy, Cement Hydration, Semiconductors, and Nanomaterials

### 4.1 Extractive metallurgy basics

Most engineering metals occur in Earth's crust as chemically stable oxide, sulfide, or carbonate ores rather than free native metals. Extracting pure engineering alloys proceeds through three chemical stages *(Curriculum Spine 10.6)*:

1. **Ore concentration (beneficiation):** Physical separation of valuable ore minerals from worthless rock (**gangue**) via crushing, magnetic separation, or froth flotation (sulfide ores).
2. **Reduction / Smelting:** Chemical reduction of metal ions to metallic state at high temperature using carbon ($\text{C}$ / $\text{CO}$), hydrogen, or electrolysis. In an iron **blast furnace**, coke burns to $\text{CO}$, which reduces hematite ($\text{Fe}_2\text{O}_3 + 3\text{CO} \to 2\text{Fe} + 3\text{CO}_2$), while limestone flux ($\text{CaCO}_3 \to \text{CaO} + \text{CO}_2$) reacts with silica gangue to form molten calcium silicate **slag** ($\text{CaSiO}_3$). Sulfide ores (e.g., $\text{Cu}_2\text{S}, \text{ZnS}$) are first **roasted** in air ($2\text{ZnS} + 3\text{O}_2 \to 2\text{ZnO} + 2\text{SO}_2$) before reduction. Electropositive metals ($\text{Al}$ from $\text{Al}_2\text{O}_3$ in molten cryolite; $\text{Na}$ from molten $\text{NaCl}$) require electrolytic reduction because carbon cannot reduce them economically.
3. **Refining and alloying:** Removing excess carbon and impurities (e.g., basic oxygen steelmaking blows $\text{O}_2$ into pig iron to oxidize $\text{C, Si, Mn, P}$; electrorefining purifies copper to $>99.95\%$) and dissolving controlled alloying elements ($\text{C, Cr, Ni, Mo}$ in steels; $\text{Zn}$ in brass; $\text{Sn}$ in bronze) to tailor strength, hardness, and corrosion resistance.

### 4.2 Portland cement hydration chemistry

> [!info] Cement Hydration
> **Hydration** is the exothermic chemical reaction that occurs when water is added to Portland cement, converting anhydrous calcium silicates and aluminates into a hardened mineral binder of calcium silicate hydrate (**C-S-H gel**) and calcium hydroxide ($\text{Ca(OH)}_2$).
>
> *(Curriculum Spine 10.6)*

![[chem-7-04-cement-hydration-semiconductor.png|520]]
*Left (A): Exothermic heat-evolution stages during Portland cement hydration. Right (B): Substitutional doping of crystalline silicon with Group V donor phosphorus ($n$-type) versus Group III acceptor boron ($p$-type).*

Portland cement clinker contains four major mineral phases (written in cement-chemist shorthand where $\text{C}=\text{CaO}$, $\text{S}=\text{SiO}_2$, $\text{A}=\text{Al}_2\text{O}_3$, $\text{F}=\text{Fe}_2\text{O}_3$, $\text{H}=\text{H}_2\text{O}$) *(Curriculum Spine 10.6)*:

- **Tricalcium silicate ($\text{C}_3\text{S} = 3\text{CaO}\cdot\text{SiO}_2$, alite, $\sim 50\text{–}65\%$):** Hydrates rapidly and controls early strength (1–28 days):
  $$2\text{Ca}_3\text{SiO}_5 + 6\text{H}_2\text{O} \longrightarrow 3\text{CaO}\cdot 2\text{SiO}_2\cdot 3\text{H}_2\text{O}\ (\text{C-S-H gel}) + 3\text{Ca(OH)}_2 + \text{heat}$$
- **Dicalcium silicate ($\text{C}_2\text{S} = 2\text{CaO}\cdot\text{SiO}_2$, belite, $\sim 15\text{–}25\%$):** Hydrates slowly with low heat evolution and governs long-term strength gain beyond 28 days.
- **Tricalcium aluminate ($\text{C}_3\text{A} = 3\text{CaO}\cdot\text{Al}_2\text{O}_3$, $\sim 5\text{–}10\%$):** Reacts rapidly and exothermically; interground **gypsum ($\text{CaSO}_4\cdot 2\text{H}_2\text{O}$)** forms needle-like **ettringite** on $\text{C}_3\text{A}$ surfaces so the paste avoids instant **flash set**.
- **Tetracalcium aluminoferrite ($\text{C}_4\text{AF}$, $\sim 5\text{–}12\%$):** Lowers clinkering kiln temperature and imparts cement's gray color.

> [!tip] Quick fact
> Cement hardening is **hydration**, not simple drying: concrete continues to gain strength only while moisture remains available for reaction (curing), and mass concrete structures require thermal control because hydration is **exothermic**. *(Curriculum Spine 10.6)*

### 4.3 Intrinsic vs. Extrinsic Semiconductors (Doping)

Elemental **silicon ($\text{Si}$)** and **germanium ($\text{Ge}$)** sit in Group IVA (Group 14) with four valence electrons ($sp^3$ tetrahedral diamond-cubic lattice) and moderate band gaps ($E_g \approx 1.12\text{ eV}$ for $\text{Si}$, $0.67\text{ eV}$ for $\text{Ge}$ at $300\text{ K}$) *(Curriculum Spine 10.6)*:

- **Intrinsic semiconductor:** Ultra-pure $\text{Si}$ or $\text{Ge}$ where thermal excitation promotes equal numbers of electrons into the conduction band and **holes ($h^+$)** into the valence band ($n = p = n_i$).
- **$n$-Type extrinsic semiconductor:** Doped with trace parts-per-million amounts of a **Group VA (pentavalent) donor** ($\text{P, As, Sb}$, $5$ valence $e^-$). Four valence electrons complete covalent bonds with adjacent $\text{Si}$ atoms; the fifth electron sits in a donor state just below the conduction band and ionizes easily, so **electrons ($e^-$)** become the majority carriers.
- **$p$-Type extrinsic semiconductor:** Doped with a **Group IIIA (trivalent) acceptor** ($\text{B, Ga, In}$, $3$ valence $e^-$). One covalent bond lacks an electron and creates a mobile **electron hole ($h^+$)** just above the valence band, so **holes** become the majority carriers.

### 4.4 Engineered carbon nanomaterials

Carbon's ability to adopt $sp^2$ trigonal planar bonding alongside $sp^3$ tetrahedral bonding produces nanoscale allotropes with exceptional mechanical and electrical properties *(Curriculum Spine 10.6)*:

- **Graphene:** A single-atom-thick 2D honeycomb sheet of $sp^2$-hybridized carbon atoms. Each $\text{C}$ atom forms three strong $\sigma$ bonds ($120^\circ$) and contributes one delocalized $\pi$ electron, yielding tensile strength near $130\text{ GPa}$, high thermal conductivity, and ultra-high electron mobility.
- **Carbon nanotubes (CNTs):** Hollow cylindrical tubes formed by rolling one graphene sheet (**single-walled, SWCNT**) or concentric sheets (**multi-walled, MWCNT**). Depending on roll-up vector (**chirality**: armchair, zigzag, or chiral), SWCNTs behave as either metallic conductors or semiconductors.
- **Fullerenes ($\text{C}_{60}$, buckminsterfullerene):** Zero-dimensional hollow soccer-ball cages of 60 carbon atoms arranged in 12 pentagons and 20 hexagons, used as electron acceptors and nanoscale additives.

> [!example] Worked Example 7. Silicon Donor Doping Concentration and Cement Hydration Water Ratio
> *(Board-format calculation, Curriculum Spine 10.6)*
>
> **(a)** A silicon wafer ($N_{\text{Si}} = 5.00 \times 10^{22}\text{ atoms/cm}^3$) is doped with phosphorus ($\text{P}$) to a donor concentration of $N_d = 1.00 \times 10^{17}\text{ atoms/cm}^3$. Compute the dopant-to-silicon atomic ratio in parts per million ($\text{ppm}$) and identify the semiconductor type and majority charge carrier.
> **(b)** Using $2\text{Ca}_3\text{SiO}_5 + 6\text{H}_2\text{O} \to \text{Ca}_3\text{Si}_2\text{O}_7\cdot 3\text{H}_2\text{O} + 3\text{Ca(OH)}_2$, compute the stoichiometric water-to-cement mass ratio ($w/c$) required strictly to hydrate $100.0\text{ g}$ of pure $\text{C}_3\text{S}$ ($M = 228.31\text{ g/mol}$).
>
> **Basis:** $M_{\text{H}_2\text{O}} = 18.015\text{ g/mol}$; complete stoichiometric hydration of $\text{C}_3\text{S}$.
>
> **Step 1 (Part a — Dopant atomic fraction in $\text{ppm}$):**
> $$\text{Fraction} = \frac{N_d}{N_{\text{Si}}} = \frac{1.00 \times 10^{17}\text{ atoms/cm}^3}{5.00 \times 10^{22}\text{ atoms/cm}^3} = 2.00 \times 10^{-6}\quad (\text{1 P atom per 500,000 Si atoms})$$
> $$\text{ppm} = (2.00 \times 10^{-6}) \times 10^6 = 2.00\text{ ppm}$$
> Phosphorus is Group V ($5$ valence $e^-$), so the silicon is **$n$-type** with **electrons ($e^-$)** as majority carriers.
>
> **Step 2 (Part b — Moles and mass of $\text{H}_2\text{O}$ per $100.0\text{ g }\text{C}_3\text{S}$):**
> $$n_{\text{C}_3\text{S}} = \frac{100.0\text{ g}}{228.314\text{ g/mol}} = 0.4380\text{ mol C}_3\text{S}$$
> From the balanced equation, $6\text{ mol H}_2\text{O}$ react per $2\text{ mol C}_3\text{S}$ ($3:1$ molar ratio):
> $$n_{\text{H}_2\text{O}} = 3 \times 0.4380\text{ mol} = 1.3140\text{ mol H}_2\text{O}$$
> $$m_{\text{H}_2\text{O}} = (1.3140\text{ mol})(18.015\text{ g/mol}) = 23.67\text{ g H}_2\text{O}$$
> $$\frac{w}{c} = \frac{23.67\text{ g}}{100.0\text{ g}} = 0.237$$
> *(Practical concrete mixes use $w/c = 0.40\text{–}0.50$ so paste remains workable and pore water sustains curing.)*
>
> > [!success] Answer
> > **(a)** $\mathbf{2.00\text{ ppm}}$ ($\text{1 P per 500,000 Si}$), **$n$-type**, majority carrier **electrons ($e^-$)**; **(b)** $\mathbf{23.67\text{ g H}_2\text{O}}$ per $100.0\text{ g }\text{C}_3\text{S}$ ($\mathbf{w/c = 0.237}$).

---

## 5. Self-checks

> [!question]- 1. Why is the statement *"Organic matter is generally stable at very high temperatures"* false, and how does carbon count govern the ambient physical state of alkanes?
> > [!success]- Answer
> > **False.** Organic compounds have covalent carbon frameworks with much lower decomposition temperatures than refractory ionic ceramics or metals, so they pyrolyze, char, or oxidize when heated strongly. At atmospheric conditions, $\text{C}_1$–$\text{C}_4$ hydrocarbons are **gases**, $\text{C}_5$–$\text{C}_{15}$ are **volatile light oils**, $\text{C}_{16}$–$\text{C}_{26}$ are **heavy oils**, and $>\text{C}_{26}$ are **solids** (waxes/asphalt).

> [!question]- 2. Both cyclohexane and 1-hexene have molecular formula $\text{C}_6\text{H}_{12}$ ($\text{C}_n\text{H}_{2n}$). Which family does each belong to, and how do their carbon–carbon bonds differ?
> > [!success]- Answer
> > **1-Hexene** is an **alkene (olefin)** containing one reactive $\text{C=C}$ double bond ($sp^2$, unsaturated), whereas **cyclohexane** is a **cycloalkane (naphthene)** consisting of a six-carbon closed ring of saturated single $\text{C—C}$ bonds ($sp^3$).

> [!question]- 3. Why is the printed formula $\text{CH}_2\text{Cl}_3$ chemically impossible for methylene chloride, and what is the correct formula?
> > [!success]- Answer
> > Carbon is **tetravalent** ($4$ bonds total). $\text{CH}_2\text{Cl}_3$ would require $2 + 3 = 5$ monovalent bonds on one carbon atom. Methylene chloride (dichloromethane) has two hydrogens and two chlorines: **$\text{CH}_2\text{Cl}_2$**.

> [!question]- 4. A boiler burns natural gas at $20\%$ excess air. Why is the measured Higher Heating Value ($\text{HHV}$) larger than the Lower Heating Value ($\text{LHV}$), and why does the Orsat analyzer never report $\% \text{H}_2\text{O}$?
> > [!success]- Answer
> > $\text{HHV}$ assumes combustion water condenses to liquid ($\text{H}_2\text{O}(l)$), adding the latent heat of vaporization ($h_{fg} \approx 2442\text{ kJ/kg H}_2\text{O}$) to $\text{LHV}$, where water leaves as vapor. An **Orsat apparatus** cools the sample over water to room temperature, condensing out moisture and reporting gas percentages on a **dry-gas basis** ($\text{CO}_2, \text{O}_2, \text{CO}, \text{N}_2$).

> [!question]- 5. Why can a thermoplastic bottle (such as HDPE or PET) be melted and remolded repeatedly, whereas a Bakelite handle or vulcanized tire cannot?
> > [!success]- Answer
> > Thermoplastics consist of uncross-linked linear or branched chains held together by weak secondary van der Waals or hydrogen bonds, which loosen reversibly upon heating. Thermosets (Bakelite) and vulcanized elastomers have **covalent cross-links** (dense 3D network in Bakelite; $-\text{S}_x-$ sulfur bridges in vulcanized rubber) joining chains into one macromolecule, so heating causes charring/degradation before flow.

> [!question]- 6. Which element should be added to pure silicon to form a $p$-type semiconductor: arsenic ($\text{As}$) or boron ($\text{B}$)? Explain in terms of valence electrons and majority carriers.
> > [!success]- Answer
> > **Boron ($\text{B}$, Group IIIA, $3$ valence $e^-$).** Replacing a $4$-valence $\text{Si}$ atom leaves one incomplete covalent bond (an **electron hole, $h^+$**), so positively charged holes become the majority carrier. Arsenic ($\text{As}$, Group VA, $5$ valence $e^-$) donates an extra conduction electron and creates an **$n$-type** semiconductor.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Hydrocarbon Family, Formula, and Ambient State Identification
- **Spot it:** Names an organic compound (hexane, hexene, propyne, toluene, methylene chloride, R-12, ethanol, urea) or gives carbon count ($n$).
- **3-Minute Steps:**
  1. Match suffix/series to formula: `-ane` / paraffin $\to \text{C}_n\text{H}_{2n+2}$; `-ene` / olefin or `cyclo-` / naphthene $\to \text{C}_n\text{H}_{2n}$; `-yne` / diolefin $\to \text{C}_n\text{H}_{2n-2}$; aromatic benzene series $\to \text{C}_n\text{H}_{2n-6}$ ($n \ge 6$).
  2. Check physical state by carbon count: $\text{C}_1$–$\text{C}_4$ gas, $\text{C}_5$–$\text{C}_{15}$ volatile light oil, $\text{C}_{16}$–$\text{C}_{26}$ heavy oil.
  3. For ideal-gas identification: find $R = PV/(mT)$ with $T\text{ in K}$, then $M = R_u / R$ and match $12n + (2n+2) \approx M$.
- **Traps & conventions:** Reject $\text{CH}_2\text{Cl}_3$ (carbon cannot form 5 bonds; methylene chloride is $\text{CH}_2\text{Cl}_2$). Remember cycloalkanes share $\text{C}_n\text{H}_{2n}$ with alkenes, and diolefins share $\text{C}_n\text{H}_{2n-2}$ with alkynes.
- **Sanity check:** Every valid neutral hydrocarbon $\text{C}_x\text{H}_y$ has an **even** hydrogen count $y$ and $y \le 2x + 2$.

### Pattern 2: Stoichiometric & Excess-Air Hydrocarbon Combustion
- **Spot it:** Gives $\text{C}_x\text{H}_y$ and asks for balanced equation, theoretical/actual air-fuel ratio ($\text{AF}$), or dry product percentages with $\% \text{EA}$.
- **3-Minute Steps:**
  1. Compute $a_{\text{th}} = x + y/4$ and $a_{\text{act}} = (1 + \text{EA})\,a_{\text{th}}$.
  2. Multiply by $4.76$ for total air moles; multiply by $M_{\text{air}} = 28.97\text{ kg/kmol}$ for air mass; divide by $M_{\text{fuel}}$ for $\text{AF}_{\text{mass}}$.
  3. Excess $\text{O}_2$ in products is $\text{EA}\cdot a_{\text{th}}$; omit $\text{H}_2\text{O}$ moles when computing Orsat dry percentages.
- **Traps & conventions:** $120\%$ theoretical air $= 20\%$ excess air (never multiply by $1 + 1.20 = 2.20$). Dry air is $\text{O}_2 + 3.76\text{ N}_2$ ($4.76\text{ kmol air/kmol }\text{O}_2$).
- **Sanity check:** Hydrocarbon $\text{AF}_{\text{th, mass}}$ always sits near **$14.5\text{–}17.2\text{ kg air/kg fuel}$** ($\sim 15.1$ for gasoline/octane, $\sim 17.2$ for methane).

### Pattern 3: HHV versus LHV Conversion
- **Spot it:** Gives $\text{HHV}$ (or $\text{LHV}$), fuel formula or hydrogen mass fraction $w_{\text{H}}$, and $h_{fg}$ of water ($\approx 2442\text{ kJ/kg}$ at $25\ ^\circ\text{C}$).
- **3-Minute Steps:**
  1. Compute water formed per kg fuel: $m_{\text{H}_2\text{O}}/m_{\text{fuel}} = [(y/2) \times 18.015]/M_{\text{fuel}}$ (or $9\,w_{\text{H}}$).
  2. Apply $\text{LHV} = \text{HHV} - (m_{\text{H}_2\text{O}}/m_{\text{fuel}})h_{fg}$.
- **Traps & conventions:** $\text{HHV}$ is always **larger** than $\text{LHV}$ (liquid $\text{H}_2\text{O}$ recovers latent heat). Do not forget to convert $\text{kJ/kmol}$ to $\text{kJ/kg}$ before using $h_{fg}$ in $\text{kJ/kg}$.
- **Sanity check:** For common liquid hydrocarbons ($w_{\text{H}} \approx 0.14\text{–}0.16$), $\text{HHV} - \text{LHV} \approx 3,000\text{–}4,000\text{ kJ/kg}$ ($\sim 6\text{–}8\%$ of $\text{HHV}$).

### Pattern 4: Orsat Dry Flue-Gas Back-Calculation
- **Spot it:** Gives dry volume percentages ($\text{CO}_2, \text{CO}, \text{O}_2, \text{N}_2$) and asks for fuel $\text{H/C}$ ratio, $\text{AF}_{\text{act}}$, or $\% \text{EA}$.
- **3-Minute Steps:**
  1. Take $100\text{ kmol}$ dry flue gas as basis: $x = \%\text{CO}_2 + \%\text{CO}$.
  2. Find air oxygen supplied: $a = \%\text{N}_2 / 3.76$.
  3. Find unaccounted oxygen forming water: $b/2 = a - (\%\text{CO}_2 + 0.5\,\%\text{CO} + \%\text{O}_2)$, then $y = 2b$.
  4. Compute $m_{\text{fuel}} = 12.011x + 1.008y$, $\text{AF}_{\text{act}} = (4.76\,a \times 28.97)/m_{\text{fuel}}$, and $\% \text{EA} = 100(a - a_{\text{th}})/a_{\text{th}}$.
- **Traps & conventions:** Carbon monoxide ($\text{CO}$) carries only $0.5\text{ mol O}_2$ per mole of $\text{CO}$, not $1.0$. Neglecting $0.5$ corrupts the hydrogen balance.
- **Sanity check:** Liquid petroleum hydrocarbons give $\text{H/C}$ atomic ratios between **$1.5$ and $2.2$** ($\sim 85\%\text{ C}, 15\%\text{ H}$).

### Pattern 5: Degree of Polymerization ($DP$) & Engineering Materials Classification
- **Spot it:** Gives polymer molecular weight $\overline{M}_n$ and monomer/repeat-unit name, or asks for doping type ($n$ vs. $p$) or cement hydration phase.
- **3-Minute Steps:**
  1. For addition polymers, sum atoms in the vinyl monomer to get $M_0$, then $DP = \overline{M}_n / M_0$.
  2. For condensation polymers, subtract the eliminated small molecule ($\text{H}_2\text{O} = 18.015\text{ g/mol}$) when forming the repeat unit from two monomers.
  3. Group V ($\text{P, As, Sb}$) in $\text{Si}$ $\to n$-type ($e^-$ majority); Group III ($\text{B, Ga, In}$) $\to p$-type ($h^+$ majority).
- **Traps & conventions:** Never divide by a condensation monomer's uncondensed mass; use the **repeat-unit** molar mass $M_0$ inside the polymer chain.
- **Sanity check:** Commercial thermoplastics typically have $DP$ in the hundreds to thousands ($10^2\text{–}10^4$).

---

## Appendix A. Formula sheet

| Quantity / Law | Formula | Symbols & Units |
|---|---|---|
| **Alkanes (paraffins)** | $\text{C}_n\text{H}_{2n+2}$ | $n \ge 1$ (saturated single bonds) |
| **Alkenes / Cycloalkanes** | $\text{C}_n\text{H}_{2n}$ | $n \ge 2$ (1 $\text{C=C}$) / $n \ge 3$ (saturated ring) |
| **Alkynes / Diolefins** | $\text{C}_n\text{H}_{2n-2}$ | $n \ge 2$ (1 $\text{C}\equiv\text{C}$) / $n \ge 3$ (2 $\text{C=C}$) |
| **Aromatics (monocyclic)** | $\text{C}_n\text{H}_{2n-6}$ | $n \ge 6$ (benzene $\text{C}_6\text{H}_6$, toluene $\text{C}_7\text{H}_8$) |
| **Stoichiometric $\text{O}_2$** | $a_{\text{th}} = x + \dfrac{y}{4}$ | $\text{kmol O}_2/\text{kmol C}_x\text{H}_y$ |
| **Theoretical air-fuel ratio** | $\text{AF}_{\text{mol, th}} = 4.76\,a_{\text{th}},\quad \text{AF}_{\text{mass, th}} = \dfrac{4.76\,a_{\text{th}}\,M_{\text{air}}}{M_{\text{fuel}}}$ | $M_{\text{air}} = 28.97\text{ kg/kmol}$ |
| **Excess air fraction** | $\text{EA} = \dfrac{a_{\text{act}} - a_{\text{th}}}{a_{\text{th}}} = \dfrac{\%\text{Theoretical Air}}{100} - 1$ | Dimensionless |
| **Orsat oxygen & water balance** | $a = \dfrac{\%\text{N}_2}{3.76},\quad \dfrac{b}{2} = a - \left(\%\text{CO}_2 + \dfrac{1}{2}\%\text{CO} + \%\text{O}_2\right)$ | Basis: $100\text{ kmol}$ dry flue gas |
| **HHV vs. LHV** | $\text{LHV} = \text{HHV} - \left(\dfrac{m_{\text{H}_2\text{O}}}{m_{\text{fuel}}}\right) h_{fg} \approx \text{HHV} - 9\,w_{\text{H}}\,h_{fg}$ | $\text{kJ/kg}$; $h_{fg}(25\ ^\circ\text{C}) \approx 2442\text{ kJ/kg}$ |
| **Degree of polymerization** | $DP = \dfrac{\overline{M}_n}{M_0}$ | $\overline{M}_n, M_0$ in $\text{g/mol}$ |

---

## Appendix B. Board traps

1. **Organic thermal stability trap:** Organic substances are **not** stable at very high temperatures; they pyrolyze, char, or oxidize far below the melting points of refractory ceramics and metals.
2. **Capote typos (`Genera Formula`, `Enthene`, `Enthyne`):** Capote & Mandawe (pp. 506–508) print `Genera Formula` three times, `Enthene` for **Ethene** ($\text{C}_2\text{H}_4$), and `Enthyne` for **Ethyne** ($\text{C}_2\text{H}_2$).
3. **Aromatic general formula scope:** $\text{C}_n\text{H}_{2n-6}$ holds for **monocyclic** alkylbenzenes ($n \ge 6$: benzene, toluene, xylenes, ethylbenzene), not polycyclic aromatics like naphthalene ($\text{C}_{10}\text{H}_8$).
4. **Shared general formulas:** Both **alkenes** (olefins) and **cycloalkanes** (naphthenes) follow $\text{C}_n\text{H}_{2n}$; both **alkynes** and **diolefins** follow $\text{C}_n\text{H}_{2n-2}$.
5. **Carbon-count state cutoffs:** At atmospheric conditions, $\text{C}_1$–$\text{C}_4$ are **gases**, $\text{C}_5$–$\text{C}_{15}$ are **volatile light oils**, and $\text{C}_{16}$–$\text{C}_{26}$ are **heavy oils** (do not confuse gasoline $\text{C}_5$–$\text{C}_{12}$ with the full $\text{C}_5$–$\text{C}_{15}$ volatile light oil bracket).
6. **Methylene chloride valence trap:** Methylene chloride (dichloromethane) is **$\text{CH}_2\text{Cl}_2$**, never $\text{CH}_2\text{Cl}_3$ (which would force five bonds onto tetravalent carbon).
7. **Non-combustible element in fuels:** **Oxygen ($\text{O}$)** inside a fuel is non-combustible (already oxidized); only $\text{C}$, $\text{H}$, and $\text{S}$ release combustion heat.
8. **Coal weatherability:** **Weatherability** measures resistance to crumbling or slacking under outdoor environmental exposure, distinct from ash fusion temperature or grindability.
9. **Excess air vs. theoretical air:** $120\%$ theoretical air means **$20\%$ excess air** ($\text{EA} = 0.20$), not $120\%$ excess air.
10. **Orsat dry-gas basis:** An Orsat analyzer condenses out $\text{H}_2\text{O}$ and reports **dry** mole percentages; always restore $b\text{ kmol H}_2\text{O}$ via the oxygen balance before computing fuel $\text{H/C}$ ratio or wet flue-gas mass.
11. **HHV vs. LHV phase:** $\text{HHV}$ corresponds to **liquid** water in products ($\text{H}_2\text{O}(l)$, larger value); $\text{LHV}$ corresponds to **vapor** water ($\text{H}_2\text{O}(g)$, smaller value).
12. **Octane vs. cetane opposition:** Octane measures resistance to autoignition (SI engines); cetane measures readiness to autoignite (CI diesel engines). High-octane gasoline has a low cetane number.
13. **Thermosets vs. vulcanized elastomers:** Both contain covalent cross-links and cannot be remelted, but **thermosets** (Bakelite, epoxy) have dense rigid networks whereas **vulcanized elastomers** have sparse sulfur ($-\text{S}_x-$) cross-links preserving elastic stretch.
14. **Group V vs. Group III doping:** Group V ($\text{P, As, Sb}$) gives **$n$-type** (electron majority); Group III ($\text{B, Ga, In}$) gives **$p$-type** (hole majority).
15. **Cement hydration vs. drying:** Concrete strengthens by exothermic **hydration** (chemical reaction forming C-S-H gel and $\text{Ca(OH)}_2$) rather than simple water evaporation.

---

## Appendix C. Source index

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences*, Ch. 17: Chemistry

| Book Pages | Content on Pages | Pack Section |
|---|---|---|
| p. 506 | Definition of hydrocarbons; Series 1: Alkanes (paraffins) $\text{C}_n\text{H}_{2n+2}$ | Section 1.1, Fig. 1 |
| p. 507 | Alkane examples ($\text{CH}_4$–$\text{C}_{10}\text{H}_{22}$, $\text{C}_{15}\text{H}_{32}$); Series 2: Alkenes ($\text{C}_n\text{H}_{2n}$); Series 3: Alkynes ($\text{C}_n\text{H}_{2n-2}$) | Section 1.1, Ex. 1 |
| p. 508 | Series 4: Aromatic hydrocarbons ($\text{C}_n\text{H}_{2n-6}$: benzene, toluene, xylenes/ethylbenzene); Transition metals A–E *(covered in Pack 1)* | Section 1.1, Ex. 1 |

### Chemistry for Engineers Curriculum Spine (MESL Roadmap Section 10.6)

| Roadmap Item | Topics Covered | Pack Section |
|---|---|---|
| 10.6 (Part 1) | Organic chemistry foundations, hydrocarbon series, carbon-count states, halocarbons, O/N functional groups, isomerism | Section 1.1–1.4, Ex. 1 |
| 10.6 (Part 2) | Fossil fuels, coal weatherability, biofuels, combustion stoichiometry, excess air, Orsat analysis, HHV/LHV, octane/cetane | Section 2.1–2.3, Ex. 2–5 |
| 10.6 (Part 3) | Addition vs. condensation polymerization, degree of polymerization, thermoplastics, thermosets, vulcanization | Section 3.1–3.2, Ex. 6 |
| 10.6 (Part 4) | Extractive metallurgy (smelting, refining, alloying), Portland cement hydration, $n$/$p$-type semiconductors, CNTs/graphene/fullerenes | Section 4.1–4.4, Ex. 7 |

[^genera-typo]: Capote & Mandawe (pp. 506, 507, 508) repeatedly print `Genera Formula` as a typographical slip for **General Formula**.
[^enthene-typo]: Capote & Mandawe (p. 507) print `Enthene, C2H4`, a typographical error for **Ethene** (common name: ethylene).
[^enthyne-typo]: Capote & Mandawe (p. 507) print `Enthyne, C2H2`, a typographical error for **Ethyne** (common name: acetylene).
[^aromatic-scope]: The general formula $\text{C}_n\text{H}_{2n-6}$ given by Capote & Mandawe (p. 508) applies strictly to **monocyclic alkylbenzenes** ($n \ge 6$, such as benzene $\text{C}_6\text{H}_6$, toluene $\text{C}_7\text{H}_8$, and xylenes/ethylbenzene $\text{C}_8\text{H}_{10}$). Polycyclic aromatic hydrocarbons such as naphthalene ($\text{C}_{10}\text{H}_8$) have lower $\text{H/C}$ ratios.
[^ch2cl3-trap]: Watch for typographical errors in older review handouts that write `CH2CL3` for methylene chloride; because carbon is tetravalent ($4$ bonds), $\text{CH}_2\text{Cl}_3$ is chemically impossible. The correct formula for methylene chloride (dichloromethane) is $\text{CH}_2\text{Cl}_2$.
