---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Combustion Engineering
topic: "Fuels & their properties"
subtopic:
  - "Fuel classification & types"
  - Fuel types
  - "Coal & solid fuels"
  - "Gravity, density & API/Baume"
  - "Fuel oil tests & properties"
  - Gaseous fuels
  - Heating value
concepts:
  - Fuel and combustion
  - Classification of fuels by state and by origin
  - Coal rank and coal properties
  - Proximate and ultimate analyses; bases of reporting
  - Petroleum, hydrocarbon families and refinery products
  - Specific gravity, API and Baume gravity; temperature correction
  - Fuel oil tests (flash, fire, pour and cloud points; viscosity; cetane and octane numbers)
  - Gaseous fuels and their specific gravity
  - Higher and lower heating values; calorimetry
  - Dulong, ASME and Bureau of Standards formulas
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 3 Fuels and Combustion: pp. 255-256"
  - "Agulan, Lesson 4.0 Diesel Power Plant Problem Solving handout: pp. 4-5 (heating value of fuel oil)"
  - "Agulan, Lesson 1.0 Introduction to Power Plant: slide 7 (fuels as an energy source)"
  - "Cengel & Boles, Thermodynamics 7e, Tables A-26 and A-27 (heating values of pure substances)"
  - "ALCO, Philippine ME board problem book, Fuels and Combustion, Nos. 1 to 8, 10 to 15 (printed pp. 72 to 82)"
status: unread
board-subject: PIPE
tags:
  - Fuels-and-their-properties
  - Fuel-classification-and-types
  - Fuel-types
  - Coal-and-solid-fuels
  - Gravity-density-and-API-Baume
  - Fuel-oil-tests-and-properties
  - Gaseous-fuels
  - Heating-value
semester: 3rd Year - 2nd Semester
needs:
  - "[[Hydrocarbons, Engineering Materials, and Fuels]]"
  - "[[Thermodynamic Properties and Processes of Gases and Vapors]]"
---

# Fuels and Their Properties

> [!abstract] Overview
> - **Fuel and combustion:** the definitions, and the combustible elements that release the heat.
> - **Classification of fuels:** by physical state (solid, liquid, gaseous, nuclear) and by origin (primary and secondary), with the merits of each state.
> - **Solid fuels:** coal formation and rank, the ASTM classification, the properties that matter in a boiler plant, and the proximate and ultimate analyses on their different bases.
> - **Liquid fuels:** petroleum and its products, the hydrocarbon families, specific, API and Baumé gravity with the temperature correction, and the standard fuel oil tests.
> - **Gaseous fuels:** natural gas, LPG and the manufactured gases, and the specific gravity of a gas.
> - **Heating value:** higher and lower heating values, calorimetry, and the Dulong, ASME, Bureau of Standards and hydrocarbon formulas.
> - **Worked examples:** basis conversion of a coal analysis, heating value of a coal from its ultimate analysis, a fuel oil from its API gravity, a bomb calorimeter test, and the heating value of a natural gas.

**Sources.** Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 3 *Fuels and Combustion*, pp. 255 to 256 (cited as Capote & Mandawe); Engr. Anthony Vic C. Agulan, *Lesson 4.0 Diesel Power Plant Problem Solving* handout, pp. 4 to 5 (cited as Agulan L4.0 PS), and *Lesson 1.0 Introduction to Power Plant*, slide 7 (cited as Agulan L1.0); heating values of pure substances from Çengel & Boles, *Thermodynamics: An Engineering Approach*, 7th ed., Tables A-26 and A-27 (cited as Çengel Table A-27). Combustion stoichiometry and the analysis of flue gas, which use the fuel properties developed here, are in [[Combustion and Flue Gas Analysis]].

**How to read this pack.** Sections 1 to 5 are description and vocabulary; the board draws a large share of its fuel questions from the definitions and tables in them, so they deserve slow reading. Section 6 is the calculation part of the topic: heating values and the formulas used to estimate them. The gravity relations of Section 4.2 are needed again in Section 6.4 and in the diesel plant problems of [[Diesel Power Plants]].

**Assumed background.** Atomic and molar masses (C 12, H 1, O 16, N 14, S 32); the ideal-gas equation; the latent heat of water from the steam tables ([[Properties of Pure Compressible Substances]]).

---

## 1. Fuel and combustion

> [!info] Fuel
> Any substance, natural or artificial, which upon combustion releases heat energy *(Capote & Mandawe p. 255)*.
>
> Example: coal, wood, fuel oil, natural gas and LPG are fuels; the heat they release comes from the chemical energy stored in their bonds.

> [!info] Combustion
> Synonymous with oxidation: the union of oxygen with combustible materials *(Capote & Mandawe p. 255)*. In engineering use the word means rapid oxidation, fast enough to produce a flame and a large release of heat.
>
> Example: $\text{C} + \text{O}_2 \rightarrow \text{CO}_2$ releases about 32.8 MJ per kg of carbon.

**The combustible elements.** Practical fuels release their heat from three elements only: **carbon, hydrogen and sulfur**. Everything else in a fuel is either inert (nitrogen, ash, moisture) or already oxidized (the oxygen in the fuel, which is taken to be combined with part of the hydrogen). Sulfur is a combustible element, but it contributes little heat and forms sulfur dioxide, which is corrosive and a pollutant; for that reason it is a property to be kept low rather than a source of energy.

**Why the properties matter.** The plant engineer buys a fuel by its heating value, stores and handles it according to its physical properties (moisture, grindability, viscosity, flash point), burns it according to its composition (air requirement, volatile matter, ash behaviour), and answers for its emissions according to its sulfur and nitrogen content. Each of the properties in this pack answers one of those needs.

---

## 2. Classification of fuels

### 2.1 By physical state

Fuels are classified first by their state at ordinary temperature *(Capote & Mandawe p. 255; Agulan L1.0, slide 7)*:

| Class                  | Examples                                                                                                                  |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| Solid fuels            | Coal, coke, wood, charcoal, bagasse, coconut shells, rice husks and briquetted fuels                                      |
| Liquid fuels           | Crude petroleum and its distillates (gasoline, kerosene, diesel, bunker and other fuel oils), and alcohol                 |
| Gaseous fuels          | Natural gas, artificial (manufactured) gas, blast furnace gas, liquefied petroleum gas (LPG), methane, acetylene, propane |
| Atomic (nuclear) fuels | Natural uranium, thorium, and artificially produced fuels such as plutonium[^atomic]                                      |

### 2.2 By origin

A second classification separates the fuels found in nature from those manufactured from them:

| State | Primary (natural) fuels | Secondary (prepared or manufactured) fuels |
|---|---|---|
| Solid | Wood, peat, lignite, coal | Coke, charcoal, briquettes, pulverized coal, refuse-derived fuel |
| Liquid | Crude petroleum | Gasoline, kerosene, diesel fuel, fuel oils, alcohols, biodiesel |
| Gaseous | Natural gas | LPG, producer gas, water gas, coal gas, blast furnace gas, biogas, hydrogen |

The fuels are also grouped as **fossil fuels** (coal, petroleum and natural gas, formed over geological time from plant and animal matter), **biomass fuels** (wood, bagasse, rice husks, coconut shells, biogas, alcohols and biodiesel, which are renewable because they are regrown), and **nuclear fuels**.

### 2.3 Merits of each state

| | Solid fuels | Liquid fuels | Gaseous fuels |
|---|---|---|---|
| Heating value per kg | Lowest; diluted by moisture and ash | High (about 42 to 46 MJ/kg for petroleum oils) | Highest per kg for natural gas; low per m³ for the manufactured gases |
| Storage and handling | Bulky; open yards and bunkers; conveyors; losses by weathering and risk of spontaneous combustion | Tanks; transferred by pumping; little loss in storage | Pipelines or pressure vessels; large volume per unit of energy unless liquefied |
| Excess air needed | Largest | Moderate | Smallest |
| Control of combustion | Slow to respond | Good | Best; can be turned on and off at once |
| Ash and refuse | Ash must be removed and disposed of | Practically none | None |
| Cleanliness and emissions | Smoke, ash, SO₂ | Some SO₂ from heavy oils | Cleanest |
| Hazards | Dust explosions in mills; spontaneous heating | Fire hazard in storage | Leakage and explosion hazard |
| Cost per unit of energy | Usually lowest | Higher | Depends on local supply |

**Liquid fuels over solid fuels.** The advantages usually listed are: higher heating value per unit mass; less storage space for the same energy; no ash to handle; transfer by pumping; better control of combustion, with less excess air and a higher efficiency; fewer operators; and freedom from weathering losses and spontaneous combustion in storage. The disadvantages are a higher cost per unit of energy in many markets, a greater fire hazard in storage, and a dependence on imported supply.

---

## 3. Solid fuels

### 3.1 Coal formation and rank

Coal is formed from the remains of plants that accumulated in swamps, were buried under sediment and were altered over millions of years by heat and pressure. This process, **coalification**, drives off moisture, oxygen and volatile matter and leaves a material progressively richer in carbon. The degree to which a coal has progressed along the series is its **rank**:

$$\text{peat} \rightarrow \text{lignite} \rightarrow \text{sub-bituminous coal} \rightarrow \text{bituminous coal} \rightarrow \text{anthracite}$$

| Trend with increasing rank | Peat, lignite (low rank) | Bituminous, anthracite (high rank) |
|---|---|---|
| Fixed carbon | Low | High |
| Moisture | High (lignite may hold 30 to 45 % as mined) | Low |
| Volatile matter | High; ignites easily, burns with a long flame | Low (anthracite); hard to ignite, short smokeless flame |
| Oxygen content | High | Low |
| Heating value | Low | High (highest in the bituminous and semi-anthracite ranks) |
| Colour and lustre | Brown, dull, woody texture | Black, bright, glassy (anthracite) |

**Coal rank by the ASTM classification** (ASTM D388). The high ranks are divided by their fixed carbon on a dry, mineral-matter-free basis; the lower ranks by their gross calorific value on a moist, mineral-matter-free basis.

| Class | Group | Fixed carbon, dmmf (%) | Gross calorific value, moist mmf |
|---|---|---|---|
| Anthracitic | Meta-anthracite | 98 or more | |
| | Anthracite | 92 to 98 | |
| | Semi-anthracite | 86 to 92 | |
| Bituminous | Low-volatile bituminous | 78 to 86 | |
| | Medium-volatile bituminous | 69 to 78 | |
| | High-volatile A bituminous | below 69 | 14,000 Btu/lb (32.6 MJ/kg) or more |
| | High-volatile B bituminous | | 13,000 to 14,000 Btu/lb (30.2 to 32.6 MJ/kg) |
| | High-volatile C bituminous | | 11,500 to 13,000 Btu/lb (26.7 to 30.2 MJ/kg); 10,500 to 11,500 if agglomerating |
| Sub-bituminous | Sub-bituminous A | | 10,500 to 11,500 Btu/lb (24.4 to 26.7 MJ/kg) |
| | Sub-bituminous B | | 9,500 to 10,500 Btu/lb (22.1 to 24.4 MJ/kg) |
| | Sub-bituminous C | | 8,300 to 9,500 Btu/lb (19.3 to 22.1 MJ/kg) |
| Lignitic | Lignite A | | 6,300 to 8,300 Btu/lb (14.7 to 19.3 MJ/kg) |
| | Lignite B | | below 6,300 Btu/lb (14.7 MJ/kg) |

Most coal mined in the Philippines, including the coal of Semirara Island, is sub-bituminous; the large coal-fired plants burn it alone or blended with imported sub-bituminous and bituminous coal.

![[9.2-09-coal-storage-yard.jpg|450]]
*A coal storage yard with reclaiming equipment. Coal in open storage is exposed to weathering and to self-heating (Section 3.2); the plant layout is in [[Steam Power Plant Layout, Circuits and Components]].*

### 3.2 Properties of coal

| Property | Meaning | Why it matters |
|---|---|---|
| Caking | The tendency of a coal to soften and fuse into a mass when heated | Strongly caking coals form a crust on a stoker grate and obstruct the air flow |
| Coking | The property of a caking coal to form a hard, porous coke when heated out of contact with air | Coking coals are used to make metallurgical coke |
| Free swelling index | A measure of the swelling of a coal sample heated in a crucible | An indication of caking behaviour |
| Grindability | The ease with which a coal can be pulverized, expressed by the Hardgrove grindability index (HGI); the higher the index, the easier the grinding | Decides the capacity and power of the pulverizers |
| Ash fusion temperatures | The temperatures at which a cone of ash deforms, softens, becomes hemispherical and becomes fluid when heated | Low-fusing ash forms clinker on grates and slag on furnace walls and tubes |
| Weathering (slacking) | The breaking up of coal on exposure to air and moisture | Produces fines and loss of heating value in storage |
| Friability | The tendency of coal to break into smaller pieces in handling | Produces fines and dust |
| Sulfur content | Sulfur present as pyrite, in organic compounds and as sulfates | Forms SO₂ on burning; causes corrosion at low temperature and air pollution |
| Spontaneous combustion | The self-heating of coal in storage by slow oxidation, which may reach the ignition temperature | Coal piles are compacted, kept low and rotated to prevent it |

### 3.3 Proximate and ultimate analyses

> [!info] Proximate analysis
> An analysis of the composition of a fuel which gives, on a mass basis, the relative amounts of **moisture, volatile matter, fixed carbon and ash** *(Capote & Mandawe p. 255)*.
>
> Formula: $M + VM + FC + A = 100\ \%$
>
> Units: percent by mass.
>
> Example: a bituminous coal as received: $M = 8.0$, $VM = 32.5$, $FC = 48.3$, $A = 11.2$ (total 100 %).

The proximate analysis is a set of standard laboratory tests (ASTM D3172 to D3175):

| Component | How it is determined |
|---|---|
| Moisture | Loss in mass of a sample heated to about 105 to 110 °C |
| Volatile matter | Further loss in mass when the dried sample is heated to about 950 °C in a covered crucible, out of contact with air, for 7 minutes |
| Ash | Residue left after the sample is burned completely in air (about 700 to 750 °C) |
| Fixed carbon | By difference: $FC = 100 - (M + VM + A)$ |

The proximate analysis is quick and needs only a balance and a furnace, so it is the analysis used to buy coal and to judge how it will burn. The volatile matter burns as a gas above the fuel bed or in the flame; the fixed carbon burns as a solid on the grate or as a glowing particle. The ratio of the two is the **fuel ratio**, $FC/VM$, which rises with rank.

> [!info] Ultimate analysis
> An analysis of the composition of a fuel which gives, on a mass basis, the relative amounts of **carbon, hydrogen, oxygen, nitrogen, sulfur, ash and moisture** *(Capote & Mandawe p. 255)*.
>
> Formula: $C + H + O + N + S + A + M = 100\ \%$
>
> Units: percent by mass.
>
> Example: the coal of [[Steam Generators (Boilers)]], Worked Example 7, as fired: C 76.4, H 4.5, O 2.6, N 1.3, S 1.4, ash 10.1, moisture 3.7.

The ultimate analysis needs a chemical laboratory (ASTM D3176), but it is the analysis from which the air required for combustion, the products of combustion and the heating value are calculated ([[Combustion and Flue Gas Analysis]]). The hydrogen and oxygen of the moisture are usually reported with the moisture, not with H and O; when they are included in H and O instead, the analysis is said to be on a basis "including moisture", and the two forms must not be mixed.

**Bases of reporting.** An analysis refers to the coal in a stated condition:

| Basis | Coal in the condition | Components included |
|---|---|---|
| As received (as fired) | As delivered to the plant, or as fed to the boiler | All, including the total moisture |
| Air-dried | After drying in air at room conditions | All, with the remaining (inherent) moisture |
| Dry | After all moisture is removed | All except moisture |
| Dry, ash-free (daf) | Without moisture and ash | Volatile matter and fixed carbon (C, H, O, N, S) |
| Dry, mineral-matter-free (dmmf) | As daf, but with the original mineral matter removed rather than the ash left after burning | Used in the ASTM rank classification |

To change a component from the as-received basis to the dry or dry, ash-free basis, divide by the fraction that remains:

$$x_{\text{dry}} = \frac{x_{\text{ar}}}{1 - M}, \qquad x_{\text{daf}} = \frac{x_{\text{ar}}}{1 - M - A}$$

with $M$ and $A$ as mass fractions on the as-received basis. The same factors convert the heating value.

> [!example] Worked Example 1. Changing the basis of a coal analysis
> A bituminous coal has the proximate analysis, as received: moisture 8.0 %, volatile matter 32.5 %, fixed carbon 48.3 %, ash 11.2 %. Its higher heating value as received is 26,000 kJ/kg. Find (a) the proximate analysis on the dry basis and on the dry, ash-free basis, (b) the fuel ratio, and (c) the heating value on the dry and dry, ash-free bases.
>
> **Given:** $M = 0.080$; $A = 0.112$; $Q_{h,\text{ar}} = 26{,}000\ \text{kJ/kg}$
>
> **(a) Dry basis**, dividing by $1 - M$:
>
> $1 - M = 1 - 0.080 = 0.920$
>
> $VM_{\text{dry}} = \dfrac{32.5}{0.920} = 35.33\ \%$
>
> $FC_{\text{dry}} = \dfrac{48.3}{0.920} = 52.50\ \%$
>
> $A_{\text{dry}} = \dfrac{11.2}{0.920} = 12.17\ \%$
>
> Check: $35.33 + 52.50 + 12.17 = 100.00\ \%$
>
> **Dry, ash-free basis**, dividing by $1 - M - A$:
>
> $1 - M - A = 1 - 0.080 - 0.112 = 0.808$
>
> $VM_{\text{daf}} = \dfrac{32.5}{0.808} = 40.22\ \%$
>
> $FC_{\text{daf}} = \dfrac{48.3}{0.808} = 59.78\ \%$
>
> **(b) Fuel ratio**, the same on any basis:
>
> $\dfrac{FC}{VM} = \dfrac{48.3}{32.5} = 1.49$
>
> **(c) Heating value**
>
> $Q_{h,\text{dry}} = \dfrac{26{,}000}{0.920} = 28{,}261\ \text{kJ/kg}$
>
> $Q_{h,\text{daf}} = \dfrac{26{,}000}{0.808} = 32{,}178\ \text{kJ/kg}$
>
> > [!success] Answer
> > (a) Dry: VM 35.33 %, FC 52.50 %, ash 12.17 %; daf: VM 40.22 %, FC 59.78 %. (b) Fuel ratio 1.49. (c) $Q_h = 28{,}261\ \text{kJ/kg}$ dry and $32{,}178\ \text{kJ/kg}$ daf.
>
> The daf heating value describes the coal substance itself and changes little from one shipment of the same seam to another; the as-received value, which is the one the boiler actually receives, changes with every change in moisture and ash.

### 3.4 Other solid fuels

| Fuel | Description | Approximate higher heating value |
|---|---|---|
| Coke | The residue of coking coal heated out of contact with air; nearly pure carbon and ash | 28 to 31 MJ/kg |
| Charcoal | The residue of wood heated out of contact with air | 28 to 33 MJ/kg |
| Wood | Cellulose and lignin; about 50 % C, 6 % H, 43 % O on a dry basis | 18 to 20 MJ/kg dry; much less when green |
| Bagasse | The fibrous residue of sugarcane after the juice is extracted; burned in sugar mill boilers with about 50 % moisture | about 8 to 10 MJ/kg as fired |
| Rice husks | Burned in rice mill and biomass power plant boilers; high in ash (silica) | about 13 to 16 MJ/kg |
| Coconut shells | Dense and low in ash; also converted to charcoal | about 18 to 20 MJ/kg |
| Briquettes | Fines of coal, charcoal or biomass compressed into blocks, with or without a binder | depends on the material |
| Refuse-derived fuel (RDF) | The combustible fraction of municipal solid waste, shredded and dried | about 12 to 18 MJ/kg |

The values in the last column vary widely with moisture and ash and are given only to show the order of magnitude. **For any biomass fuel the moisture is the property that decides the heating value**: the water adds mass without adding heat, and it must be evaporated in the furnace.

---
## 4. Liquid fuels

### 4.1 Petroleum and its products

Crude petroleum is a mixture of hydrocarbons with small amounts of sulfur, nitrogen and oxygen compounds. By mass it is about 83 to 87 % carbon and 11 to 14 % hydrogen, with sulfur from a fraction of a percent to several percent. Its properties depend on the proportions of the hydrocarbon families it contains.

**Hydrocarbon families.** A hydrocarbon has the general formula $\text{C}_n\text{H}_m$, with $m$ fixed by the family *(Capote & Mandawe p. 258)*:

| Family | General formula | Structure | Examples | Behaviour as a fuel |
|---|---|---|---|---|
| Paraffins (alkanes) | $\text{C}_n\text{H}_{2n+2}$ | Chain, saturated (single bonds) | Methane, propane, n-octane, n-cetane ($\text{C}_{16}\text{H}_{34}$) | Stable. Straight-chain paraffins ignite readily under compression (high cetane, low octane); branched iso-paraffins such as isooctane resist knock (high octane) |
| Olefins (alkenes) | $\text{C}_n\text{H}_{2n}$ | Chain, one double bond (unsaturated) | Ethylene, propylene | Formed by cracking; tend to form gum in storage |
| Diolefins | $\text{C}_n\text{H}_{2n-2}$ | Chain, two double bonds | Butadiene | Unstable; strong gum formers |
| Naphthenes (cycloparaffins) | $\text{C}_n\text{H}_{2n}$ | Ring, saturated | Cyclopentane, cyclohexane | Stable; properties between paraffins and aromatics |
| Aromatics | $\text{C}_n\text{H}_{2n-6}$ | Benzene ring | Benzene, toluene | High octane, low cetane; burn with a smoky flame |
| Acetylenes (alkynes) | $\text{C}_n\text{H}_{2n-2}$ | Chain, triple bond | Acetylene ($\text{C}_2\text{H}_2$) | Very high flame temperature with oxygen |

Olefins and naphthenes share the formula $\text{C}_n\text{H}_{2n}$; they are told apart by their structure (chain with a double bond, or saturated ring), which is why the formula alone does not identify the family.

**Refining.** Crude oil is separated in a fractionating (distillation) column into fractions by boiling range. The heaviest fractions are converted into lighter, more valuable ones by cracking (breaking large molecules by heat, with or without a catalyst), and the quality of gasoline is raised by reforming, alkylation and isomerization.

![[5.1-01-crude-oil-fractional-distillation.png|600]]
*Fractional distillation of crude oil: the crude is heated in a furnace and flashed into the column; the vapours rise and condense on trays at falling temperatures, and each fraction is drawn off at its level. The boiling ranges are approximate and vary with the crude and the refinery.*

| Product | Use in power and industrial plants |
|---|---|
| LPG (propane, butane) | Industrial heating, kitchens, standby fuel |
| Gasoline | Spark-ignition engines |
| Kerosene | Lamps, heaters, jet fuel (aviation turbine fuel) |
| Diesel fuel (gas oil, distillate fuel oil) | High-speed and medium-speed diesel engines, gas turbines, boiler ignition |
| Residual fuel oil (bunker fuel, heavy fuel oil) | Boilers, medium-speed and slow-speed diesel engines of power barges and ships; must be heated for pumping and atomizing |

**Fuel oil grades.** ASTM D396 numbers the burner fuel oils from light to heavy: **No. 1** (a kerosene-type distillate), **No. 2** (a distillate similar to diesel fuel), **No. 4** (a light residual or a blend), **No. 5** (light and heavy residual), and **No. 6** (the heavy residual known as **Bunker C**, which must be preheated before it can be pumped and atomized).

### 4.2 Specific gravity, API gravity and Baumé gravity

> [!info] Specific gravity
> The ratio of the density of a substance to the density of a reference substance: water for liquids and solids, air for gases, both at the same temperature *(Capote & Mandawe p. 255)*.
>
> Formula: $SG_{\text{fluid}} = \dfrac{\rho_{\text{fluid}}}{\rho_{\text{water}}}$; $\quad SG_{\text{gas}} = \dfrac{\rho_{\text{gas}}}{\rho_{\text{air}}}$
>
> Units: dimensionless. Board problems take $\rho_{\text{water}} = 1000\ \text{kg/m}^3$, so $\rho = 1000\,SG$ in kg/m³.
>
> Example: a fuel oil of $SG = 0.887$ has a density of $887\ \text{kg/m}^3$; one litre has a mass of 0.887 kg.

The petroleum industry reports gravity on two arbitrary scales, both defined from the specific gravity at the standard temperature of 15.6 °C (60 °F):

> [!info] API gravity and Baumé gravity
> Scales of specific gravity used for petroleum products. On both scales a lighter oil has a higher reading *(Capote & Mandawe p. 255)*.
>
> Formula: $°\text{API} = \dfrac{141.5}{SG_{15.6}} - 131.5$; $\quad °\text{Baumé} = \dfrac{140}{SG_{15.6}} - 130$
>
> Inverted: $SG_{15.6} = \dfrac{141.5}{131.5 + °\text{API}}$; $\quad SG_{15.6} = \dfrac{140}{130 + °\text{Baumé}}$
>
> Units: degrees API (°API) and degrees Baumé (°Bé).
>
> Example: water ($SG = 1$) is 10 °API and 10 °Bé; a diesel fuel of $SG = 0.85$ is 35.0 °API.

The Baumé formula above is the one for **liquids lighter than water**. A separate Baumé scale is used for liquids heavier than water (acids and brines): $°\text{Bé} = 145 - \dfrac{145}{SG}$. Fuel problems always use the light-liquid scale.

> [!info] Specific gravity at a temperature $t$
> Oil expands when heated, so its specific gravity falls with temperature. The specific gravity at 15.6 °C is corrected to the actual temperature by a correction factor *(Capote & Mandawe pp. 255 to 256; Agulan L4.0 PS, p. 4)*.
>
> Formula: $SG_t = SG_{15.6}\,(CF)$, with $CF = 1 - 0.00072\,(t - 15.6)$ for $t$ in °C, or $CF = 1 - 0.0004\,(t - 60)$ for $t$ in °F[^sg-cf]
>
> Units: $SG_t$ dimensionless.
>
> Example: $SG_{15.6} = 0.90$ at 50 °C: $CF = 1 - 0.00072(34.4) = 0.9752$, $SG_{50} = 0.878$.

**Where the correction is used.** Fuel is metered by volume (litres from a tank gauge or a flowmeter) at the temperature in the tank or the line, but it is burned by mass. The volume must be converted with the density **at the metering temperature**, and the API gravity used in the heating value formulas is always the one at 15.6 °C.

> [!example] Worked Example 2. Density and mass flow of a fuel oil
> A diesel power plant burns a fuel oil of 28 °API. The fuel meter reads 1500 L/h at a fuel temperature of 32 °C. Find (a) the specific gravity at 15.6 °C, (b) the specific gravity and density at 32 °C, and (c) the mass flow of fuel.
>
> **(a) Specific gravity at 15.6 °C**
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + °\text{API}} = \dfrac{141.5}{131.5 + 28}$
>
> $SG_{15.6} = 0.8871$
>
> **(b) At 32 °C**
>
> $CF = 1 - 0.00072\,(t - 15.6) = 1 - 0.00072\,(32 - 15.6)$
>
> $CF = 0.98819$
>
> $SG_{32} = (0.8871)(0.98819) = 0.8767$
>
> $\rho_{32} = 1000\,SG_{32} = 876.7\ \text{kg/m}^3$
>
> **(c) Mass flow**
>
> $\dot m_f = \rho_{32}\dot V = (876.7\ \text{kg/m}^3)(1.500\ \text{m}^3/\text{h})$
>
> $\dot m_f = 1315.0\ \text{kg/h}$
>
> > [!success] Answer
> > (a) $SG_{15.6} = 0.8871$; (b) $SG_{32} = 0.8767$, $\rho = 876.7\ \text{kg/m}^3$; (c) $\dot m_f = 1315.0\ \text{kg/h}$.
>
> Using the density at 15.6 °C (887.1 kg/m³) would overstate the fuel by 1.2 %, and with it the heat input and the fuel cost charged to the plant. The heating value of this oil is found in Worked Example 6.

> [!example] ALCO Example A. A diesel electric plant in Isabela (30 °API fuel bought at 60 °F)
> In 24 hours a plant burns 250 US gallons of fuel at 80 °F and produces 2700 kWh. The 30 °API fuel is bought at 3.00 pesos per litre measured at 60 °F. Find (a) the cost of fuel per kWh and (b) the overall thermal efficiency *(ALCO, Fuels and Combustion Nos. 12 and 13, pp. 78 to 80)*.
>
> **Given:** 1 US gal = 3.785 L; 80 °F = 26.67 °C; 60 °F = 15.6 °C; $CF = 1 - 0.0007\,(t - 15.6)$ as in the book.
>
> **(a) Cost per kWh.** The price is for litres at 60 °F, so the volume burned is first brought back to 60 °F.
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + 30} = 0.8762$
>
> $SG_{26.67} = 0.8762\,[1 - 0.0007\,(26.67 - 15.6)] = 0.8694$
>
> $\dot V_{26.67} = \dfrac{(250)(3.785)}{24} = 39.43\ \text{L/h}$
>
> $\dot V_{15.6} = 39.43\,\dfrac{0.8694}{0.8762} = 39.12\ \text{L/h}$
>
> $P = \dfrac{2700}{24} = 112.5\ \text{kW}$
>
> $\text{Cost} = \dfrac{(39.12)(3.00)}{112.5} = 1.043\ \text{pesos/kWh}$
>
> **(b) Overall efficiency** (ASME heating value, $Q_h$ on the HHV)
>
> $Q_h = 41{,}130 + 139.6\,(30) = 45{,}318\ \text{kJ/kg}$
>
> $\dot m_f = (39.43\ \text{L/h})(0.8694\ \text{kg/L}) = 34.28\ \text{kg/h} = 0.009522\ \text{kg/s}$
>
> $\eta_o = \dfrac{P}{\dot m_f Q_h} = \dfrac{112.5}{(0.009522)(45{,}318)} = 0.2607$
>
> > [!success] Answer
> > (a) 1.043 pesos per kWh; (b) $\eta_o = 26.1\ \%$ (the book prints 26.08 %).
>
> Costing the 80 °F volume instead would give 1.051 pesos per kWh, 0.8 % too high. The efficiency needs the **mass**, so there the volume at the burning temperature is used with the density at that temperature; the price needs the volume at the **purchase** temperature. The book's own answer to a sister item (Fuels and Combustion No. 14, 680 L of 28 °API oil at 26.6 °C, 1980 kWh in 24 h) is 26.47 %; with the density kept unrounded the result is 26.44 %[^rounding].

> [!example] ALCO Example B. Day tank of a 650 Bhp diesel engine at 45 °C
> A 650 Bhp diesel engine burns 28 °API fuel at 0.65 lb per Bhp-hr, at an ambient temperature of 45 °C. Fuel costs 7.95 pesos per litre. Find (a) the volume of a cubical day tank for 24 hours of continuous running, in cm³, and (b) the fuel cost per day *(ALCO, Fuels and Combustion Nos. 10 and 11, pp. 77 to 78, ME Board April 1991)*.
>
> **Mass flow**
>
> $\dot m_f = (0.65)(650) = 422.5\ \text{lb/h} = 191.6\ \text{kg/h}$
>
> **Density at 45 °C**
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + 28} = 0.8871$
>
> $SG_{45} = 0.8871\,[1 - 0.0007\,(45 - 15.6)] = 0.8689$
>
> **(a) Tank volume**
>
> $\dot V = \dfrac{191.6}{0.8689} = 220.5\ \text{L/h}$
>
> $V = (220.5)(24) = 5291.9\ \text{L} = 5.2919\ \text{m}^3 = 5{,}291{,}880\ \text{cm}^3$
>
> The cube edge is $(5.2919)^{1/3} = 1.743\ \text{m}$ (174.3 cm).
>
> **(b) Cost per day**
>
> $\text{Cost} = (5291.9\ \text{L})(7.95) = 42{,}070\ \text{pesos}$
>
> > [!success] Answer
> > (a) $5.29 \times 10^{6}\ \text{cm}^3$ (a cube 1.74 m on a side); (b) 42,070 pesos per day.
>
> The book charges the litres at 45 °C. If the fuel is bought at 15.6 °C the same mass is 5183 L and 41,208 pesos per day, 2 % less. A problem that says "bought at" a temperature is asking for this correction (Example A); one that does not is asking only for the tank volume at the ambient temperature.

> [!example] Worked Example 3. Baumé and API gravity
> A fuel oil is 32 °Bé. Find its specific gravity and its API gravity.
>
> $SG_{15.6} = \dfrac{140}{130 + °\text{Bé}} = \dfrac{140}{130 + 32}$
>
> $SG_{15.6} = 0.8642$
>
> $°\text{API} = \dfrac{141.5}{SG_{15.6}} - 131.5 = \dfrac{141.5}{0.8642} - 131.5$
>
> $°\text{API} = 32.24$
>
> > [!success] Answer
> > $SG = 0.8642$; 32.24 °API.
>
> The two scales nearly coincide for light oils: both give 10 for water, and at 32 °Bé the API reading is only 0.24 higher. They separate as the oil gets lighter.

> [!tip] Quick facts (ALCO volume, density and tank items)
> - **Volume at a temperature other than 15.6 °C.** A volume bought at 15.5 °C or 60 °F is the one to price; one burned at 30 °C is the one to turn into mass. 945 L/day at 30 °C of 30 °API oil is 935.5 L at 15.6 °C, 4677 pesos at 5.00 per L *(ALCO, Fuels and Combustion No. 6, p. 75)*.
> - **Tank problems:** a 3 m by 2 m cylinder (9.425 m³) of 27 °API oil at 60 kg/h lasts 5.84 days *(No. 7, pp. 75 to 76)*; a day tank for 28 °API oil at 200 kg/h is 5.41 m³ *(No. 8, p. 76)*, using 887 kg/m³ at 15.6 °C.
> - **Mass of fuel from litres per day.** 650 L per day at 26 °C of 28 °API oil is 23.85 kg/h with the exact density; the book's 23.83 kg/h uses $SG = 0.88$ rounded to two places *(No. 1, p. 72)*.

### 4.3 Fuel oil tests and properties

| Property or test | Definition | Significance |
|---|---|---|
| Specific gravity, API gravity | Section 4.2 | Converts volume to mass; correlates with heating value and hydrogen content |
| Flash point | The lowest temperature at which the oil gives off enough vapour to ignite momentarily (flash) when a small flame is applied; measured in a closed cup (Pensky-Martens) or open cup (Cleveland) | The index of fire hazard in storage and handling; specifications set a minimum |
| Fire point | The lowest temperature at which the vapour, once ignited, continues to burn for at least 5 seconds; a few degrees to some tens of degrees above the flash point | Fire hazard |
| Pour point | The lowest temperature at which the oil will still flow when cooled under standard conditions | The lowest temperature at which the oil can be pumped without heating |
| Cloud point | The temperature at which wax crystals first appear as a haze when the oil is cooled | Wax clogs filters and fine passages in diesel fuel systems |
| Viscosity | The resistance of the oil to flow; kinematic viscosity in centistokes, or the time for a standard volume to flow through an orifice: Saybolt Universal seconds (SUS) for light oils, Saybolt Furol seconds (SFS) for heavy oils, Redwood seconds and Engler degrees in other countries | Decides pumping power and the quality of atomization; heavy oils are preheated to bring the viscosity down for the burner or the injector |
| Carbon residue | The carbon left when the oil is evaporated and pyrolyzed under standard conditions (Conradson or Ramsbottom test) | Tendency to form carbon deposits on burner tips, injector nozzles and piston rings |
| Ash | The incombustible residue after burning | Abrasion and deposits; vanadium and sodium in the ash of heavy oils corrode hot surfaces |
| Sulfur | Sulfur content by mass | SO₂ emissions and low-temperature corrosion |
| Water and sediment | Water and solids separated by centrifuging | Cause flame instability, corrosion and wear |
| Heating value | Section 6 | Energy per unit mass |
| Cetane number | The percentage by volume of normal cetane ($\text{C}_{16}\text{H}_{34}$, rated 100) in a blend with alpha-methylnaphthalene (rated 0) that has the same ignition delay as the fuel in a standard test engine | Ignition quality of diesel fuel; a high cetane number means a short ignition delay and smooth running |
| Octane number | The percentage by volume of isooctane (2,2,4-trimethylpentane, rated 100) in a blend with normal heptane (rated 0) that has the same knock resistance as the fuel in a standard test engine | Anti-knock quality of gasoline; a high octane number permits a higher compression ratio |
| Aniline point | The lowest temperature at which equal volumes of aniline and the oil are completely miscible | A high aniline point indicates a paraffinic oil with good ignition quality |
| Diesel index | $\text{DI} = \dfrac{(°\text{API})(\text{aniline point in °F})}{100}$ | A measure of ignition quality obtained without an engine test |
| Volatility (distillation range, vapour pressure) | The temperatures at which fixed fractions of the fuel evaporate, and the Reid vapour pressure | Starting, vapour lock and evaporation losses in gasoline |

**Cetane and octane are opposite qualities.** A diesel engine needs a fuel that ignites by itself soon after injection into hot compressed air, which is what the straight-chain paraffins do. A gasoline engine needs a fuel that does not ignite by itself ahead of the flame front, which is what branched paraffins and aromatics do. A good diesel fuel is therefore a poor gasoline, and the reverse ([[Diesel Power Plants]]).

### 4.4 Alcohols and biofuels

| Fuel | Formula | HHV (Çengel Table A-27) | Remarks |
|---|---|---|---|
| Methanol | $\text{CH}_3\text{OH}$ | 22,660 kJ/kg | Made from natural gas, coal or biomass; toxic |
| Ethanol | $\text{C}_2\text{H}_5\text{OH}$ | 29,670 kJ/kg | Made by fermentation of sugar (cane, molasses); blended with gasoline |
| Biodiesel | Methyl esters of vegetable oils | about 37 to 40 MJ/kg | Coconut methyl ester (CME) is blended with Philippine diesel fuel under the Biofuels Act of 2006 (RA 9367) |

The alcohols contain oxygen in the molecule, which is why their heating values are well below those of hydrocarbons: part of the fuel is already oxidized. Their high octane numbers make them good gasoline blending components.

---

## 5. Gaseous fuels

| Gas | How it is obtained | Main components (approximate, by volume) | Approximate HHV |
|---|---|---|---|
| Natural gas | From underground reservoirs, alone or with petroleum | Methane 70 to 95 %, with ethane, propane, CO₂ and N₂ | 37 to 42 MJ/m³ |
| LPG | From natural gas processing and refining; stored as a liquid under moderate pressure | Propane and butane | about 50 MJ/kg; 90 to 120 MJ/m³ of vapour |
| Producer gas | Air (with some steam) blown through a deep bed of hot coal, coke or biomass | CO 20 to 30 %, H₂ 10 to 15 %, N₂ about 50 % | 4 to 6 MJ/m³ |
| Water gas (blue gas) | Steam blown through incandescent coke: $\text{C} + \text{H}_2\text{O} \rightarrow \text{CO} + \text{H}_2$ | CO about 40 %, H₂ about 50 % | 10 to 12 MJ/m³ |
| Coal gas (town gas) | Carbonization of coal out of contact with air | H₂ about 50 %, CH₄ about 30 % | 18 to 22 MJ/m³ |
| Blast furnace gas | By-product of the iron blast furnace | CO 20 to 28 %, N₂ 55 to 60 % | 3 to 4 MJ/m³ |
| Biogas | Anaerobic digestion of animal manure, sewage sludge and food waste | CH₄ 50 to 70 %, CO₂ 30 to 50 % | 20 to 25 MJ/m³ |
| Hydrogen | Reforming of natural gas; electrolysis of water | H₂ | 141.8 MJ/kg; about 12 MJ/m³ |
| Acetylene | Calcium carbide and water | $\text{C}_2\text{H}_2$ | 50 MJ/kg; flame above 3000 °C with oxygen |

The volumetric heating values depend on the reference state of the cubic metre (Section 6.5). Natural gas for the Philippine combined-cycle plants in Batangas comes by pipeline from the Malampaya field off Palawan, supplemented by imported liquefied natural gas (LNG), which is natural gas cooled to about −160 °C and shipped as a liquid.

**Specific gravity of a gas.** At the same temperature and pressure, the ratio of densities equals the ratio of molar masses:

$$SG_{\text{gas}} = \frac{\rho_{\text{gas}}}{\rho_{\text{air}}} = \frac{M_{\text{gas}}}{28.97}$$

| Gas | Molar mass (kg/kmol) | $SG$ relative to air |
|---|---|---|
| Methane | 16.04 | 0.55 |
| Natural gas (85 % CH₄, 12 % C₂H₆, 3 % C₃H₈) | 18.57 | 0.64 |
| Propane | 44.10 | 1.52 |
| Butane | 58.12 | 2.01 |

**The safety consequence.** Natural gas is lighter than air and rises and disperses from a leak; LPG is one and a half to two times heavier than air and collects in low places (pits, basements, bilges), where it can reach an explosive concentration. LPG rooms and ships' bilges are ventilated from floor level for that reason.

---
## 6. Heating value

### 6.1 Higher and lower heating values

> [!info] Heating value (calorific value)
> The heat released by the complete combustion of a unit mass (or unit volume, for gases) of fuel, when the products are cooled to the initial temperature of the reactants, usually 25 °C *(Capote & Mandawe p. 256)*.
>
> - **Higher heating value** (HHV, gross calorific value, $Q_h$): the heating value obtained when the water in the products of combustion is in the **liquid** state.
> - **Lower heating value** (LHV, net calorific value, $Q_L$): the heating value obtained when the water in the products of combustion is in the **vapour** state.
>
> Formula: $Q_L = Q_h - m_w h_{fg}$, with $m_w$ the mass of water in the products per kg of fuel and $h_{fg} = 2442\ \text{kJ/kg}$ at 25 °C
>
> Units: kJ/kg of fuel (kJ/m³ for gases).
>
> Example: methane, $Q_h = 55{,}530\ \text{kJ/kg}$ and $Q_L = 50{,}050\ \text{kJ/kg}$ (Çengel Table A-27); the difference is the latent heat of the 2.25 kg of water formed per kg of methane.

**Where the water comes from.** The water in the products has two sources: the **hydrogen of the fuel**, which forms 9 kg of water per kg of hydrogen ($2\text{H}_2 + \text{O}_2 \rightarrow 2\text{H}_2\text{O}$: 4 kg of H₂ give 36 kg of H₂O), and the **moisture of the fuel**, which is evaporated in the furnace. Per kg of fuel:

$$m_w = 9H + M, \qquad Q_L = Q_h - 2442\,(9H + M)\ \text{kJ/kg}$$

with $H$ and $M$ as mass fractions from the ultimate analysis. The value 2442 kJ/kg is $h_{fg}$ of water at 25 °C (Table A-4: 2441.7 kJ/kg), the reference temperature of heating values; Agulan L4.0 PS (p. 5) prints it as 2442.3 kJ/kg.

**Which one to use.** In a steam boiler plant and in board problems the heat supplied by the fuel is charged at the **higher** heating value, $Q = \dot m_f Q_h$, unless the problem states otherwise: the water leaves the stack as vapour, but the latent heat it carries is counted as a boiler loss, not subtracted from the fuel ([[Steam Generators (Boilers)]], loss $L_2$). Engine and gas turbine manufacturers commonly quote efficiencies and heat rates on the lower heating value, because the water in their exhaust can never be condensed usefully. An efficiency must always be read together with the heating value it is based on; the same plant has a higher efficiency on the LHV basis.

### 6.2 Measurement: calorimeters

**Bomb calorimeter** (solid and liquid fuels). A weighed sample, about one gram, is placed in a crucible inside a thick steel vessel (the bomb), which is filled with oxygen at about 25 to 30 atm and immersed in a known mass of water in an insulated bucket. The sample is ignited electrically through a fuse wire. The heat released raises the temperature of the water and the apparatus; the combustion is at constant volume, and the products cool to near room temperature, so the water formed condenses and the bomb gives the **higher heating value**.

![[5.1-03-bomb-calorimeter.png|480]]
*Oxygen bomb calorimeter: the sample burns in oxygen inside the bomb, and the heat is taken up by the stirred water in the bucket, whose temperature rise is read on the thermometer.*

$$Q_h = \frac{(m_w + E)\,c_w\,\Delta T}{m_{\text{sample}}}$$

where $E$ is the **water equivalent** of the calorimeter: the mass of water that would absorb the same heat as the bucket, bomb, stirrer and thermometer for the same temperature rise. Precise tests also correct for the heat of the fuse wire, for the acids formed from the sulfur and nitrogen, and for the heat exchanged with the jacket during the test.

**Gas calorimeter** (Junkers or Boys type). A continuous, metered flow of gas is burned at constant pressure inside a heat exchanger through which cooling water flows at a measured rate. The heat given to the water per unit volume of gas is the higher heating value; the water condensed from the products is collected and measured, and subtracting its latent heat gives the lower heating value:

$$Q_h = \frac{m_w c_w (t_2 - t_1)}{V_{\text{gas}}}, \qquad Q_L = Q_h - \frac{m_{\text{cond}}\,h_{fg}}{V_{\text{gas}}}$$

> [!example] Worked Example 4. Bomb calorimeter test
> A 1.05 g sample of coal is burned in a bomb calorimeter. The bucket holds 2.0 kg of water and the water equivalent of the apparatus is 0.45 kg. The temperature of the water rises by 3.12 °C. Take $c_w = 4.187\ \text{kJ/kg·K}$ and neglect the corrections. Find the higher heating value of the coal.
>
> **Heat absorbed**
>
> $Q = (m_w + E)\,c_w\,\Delta T = (2.0 + 0.45\ \text{kg})(4.187\ \text{kJ/kg·K})(3.12\ \text{K})$
>
> $Q = 32.005\ \text{kJ}$
>
> **Heating value**
>
> $Q_h = \dfrac{Q}{m_{\text{sample}}} = \dfrac{32.005\ \text{kJ}}{0.00105\ \text{kg}}$
>
> $Q_h = 30{,}481\ \text{kJ/kg}$
>
> > [!success] Answer
> > $Q_h = 30{,}481\ \text{kJ/kg}$ (about 7280 kcal/kg).
>
> Leaving out the water equivalent would give 24,880 kJ/kg, 18 % low; the apparatus absorbs almost a fifth of the heat.

### 6.3 Heating value of solid fuels: Dulong's formula

When only the ultimate analysis is known, the higher heating value of a coal is estimated by adding the heating values of its combustible elements *(Capote & Mandawe p. 256)*:

> [!info] Dulong's formula
> Formula: $Q_h = 33{,}820\,C + 144{,}212\left(H - \dfrac{O}{8}\right) + 9{,}304\,S\ \ \text{kJ/kg}$
>
> Units: $C$, $H$, $O$, $S$ as mass fractions (kg per kg of fuel) from the ultimate analysis; $Q_h$ in kJ/kg.
>
> Example: pure carbon gives 33,820 kJ/kg; 1 kg of coal with 0.70 C, 0.05 H, 0.08 O and 0.01 S gives $23{,}674 + 5{,}769 + 93 = 29{,}536\ \text{kJ/kg}$.

**What the terms mean.** The three coefficients are the heating values of carbon, hydrogen and sulfur (14,544, 62,028 and 4,050 Btu/lb in the original form). The oxygen of the fuel is assumed to be already combined with hydrogen as water, in the mass ratio of water, 8 kg of oxygen to 1 kg of hydrogen, so that only $H - O/8$, the **available hydrogen**, can still burn. The formula ignores the energy of the chemical bonds between the elements, and so it is an estimate: it is usually within a few percent of the calorimeter value for bituminous coals and less reliable for fuels high in oxygen (lignite, wood). The carbon coefficient, 33,820 kJ/kg, is higher than the 32,800 kJ/kg of pure graphite in Çengel Table A-27; the Dulong value was fitted to the carbon of coal.

> [!example] Worked Example 5. Heating value of a coal from its ultimate analysis
> The coal of [[Steam Generators (Boilers)]], Worked Example 7, has the ultimate analysis as fired: C 76.4 %, H 4.5 %, O 2.6 %, N 1.3 %, S 1.4 %, ash 10.1 %, moisture 3.7 %. Its heating value measured in a calorimeter is 31,199 kJ/kg. Find (a) the higher heating value by Dulong's formula and its error, and (b) the lower heating value.
>
> **Given:** $C = 0.764$; $H = 0.045$; $O = 0.026$; $S = 0.014$; $M = 0.037$
>
> **(a) Dulong's formula**
>
> $H - \dfrac{O}{8} = 0.045 - \dfrac{0.026}{8} = 0.04175$
>
> $Q_h = 33{,}820\,C + 144{,}212\left(H - \dfrac{O}{8}\right) + 9{,}304\,S$
>
> $Q_h = (33{,}820)(0.764) + (144{,}212)(0.04175) + (9{,}304)(0.014)$
>
> $Q_h = 25{,}838.5 + 6{,}020.9 + 130.3$
>
> $Q_h = 31{,}989.6\ \text{kJ/kg}$
>
> $\text{Error} = \dfrac{31{,}989.6 - 31{,}199}{31{,}199} = +2.53\ \%$
>
> **(b) Lower heating value**
>
> $m_w = 9H + M = (9)(0.045) + 0.037 = 0.442\ \text{kg/kg fuel}$
>
> $Q_L = Q_h - 2442\,m_w$
>
> From the measured HHV: $Q_L = 31{,}199 - (2442)(0.442) = 31{,}199 - 1079.4$
>
> $Q_L = 30{,}119.6\ \text{kJ/kg}$
>
> From the Dulong HHV: $Q_L = 31{,}989.6 - 1079.4 = 30{,}910.2\ \text{kJ/kg}$
>
> > [!success] Answer
> > (a) $Q_h = 31{,}990\ \text{kJ/kg}$ by Dulong, 2.5 % above the measured 31,199 kJ/kg. (b) $Q_L = 30{,}120\ \text{kJ/kg}$ from the measured HHV (30,910 kJ/kg from the Dulong estimate).
>
> Carbon supplies 81 % of the heat of this coal and hydrogen 19 %; sulfur adds less than half a percent. When a problem gives the measured heating value, use it: Dulong's formula is for the case where only the analysis is known.

### 6.4 Heating value of liquid fuels

The heating value of a petroleum oil correlates with its gravity: a light oil (high API gravity) has more hydrogen per kilogram, and hydrogen releases more than four times as much heat per kilogram as carbon. Two correlations are in use *(Capote & Mandawe p. 256; Agulan L4.0 PS, p. 4)*:

> [!info] ASME and Bureau of Standards formulas for petroleum products
> Formula: ASME: $Q_h = 41{,}130 + 139.6\,(°\text{API})\ \ \text{kJ/kg}$
>
> Bureau of Standards: $Q_h = 51{,}716 - 8{,}793.8\,(SG)^2\ \ \text{kJ/kg}$[^bos-sign][^bos-const]
>
> Units: °API and $SG$ at 15.6 °C; $Q_h$ in kJ/kg.
>
> Example: 30 °API ($SG = 0.8762$): ASME 45,318 kJ/kg; Bureau of Standards 44,965 kJ/kg.

> [!info] Hydrogen content and lower heating value of fuel oil
> The hydrogen content of a petroleum oil is estimated from its specific gravity, and the lower heating value follows from the water it forms *(Capote & Mandawe p. 256; Agulan L4.0 PS, p. 5)*.
>
> Formula: $H = 26 - 15\,SG\ \ (\%)$; $\quad Q_L = Q_h - 9\,\dfrac{H}{100}\,(2442)\ \ \text{kJ/kg}$[^lhv-solid]
>
> Units: $H$ in percent by mass; $Q$ in kJ/kg.
>
> Example: $SG = 0.85$: $H = 13.25\ \%$; the latent heat of the water formed is $(9)(0.1325)(2442) = 2912\ \text{kJ/kg}$.

![[5.1-02-heating-value-vs-api-gravity.png|650]]
*Higher heating value of petroleum oils by the ASME and Bureau of Standards formulas, and the lower heating value, against API gravity (top axis: specific gravity at 15.6 °C). The two HHV correlations cross near 23 °API and agree within about 1 % from 10 to about 32 °API; for lighter oils the ASME value is the higher, by 2 % at 40 °API.*

For a pure hydrocarbon of known formula $\text{C}_n\text{H}_m$ the handout gives a mass-weighted form *(Agulan L4.0 PS, p. 4)*:

$$Q_h = 13{,}500\,C + 60{,}890\,H\ \ \text{Btu/lb}, \qquad C = \frac{12n}{12n + m}, \quad H = \frac{m}{12n + m}$$

The hydrogen coefficient, 60,890 Btu/lb (141,630 kJ/kg), is the heating value of hydrogen; the carbon coefficient, 13,500 Btu/lb (31,400 kJ/kg), is lower than that of free carbon because part of the energy is needed to break the carbon-hydrogen bonds.

> [!example] Worked Example 6. Heating value of a fuel oil from its API gravity
> The 28 °API fuel oil of Worked Example 2 ($SG_{15.6} = 0.8871$) is burned at 1315.0 kg/h. Find (a) the higher heating value by the ASME and the Bureau of Standards formulas, (b) the hydrogen content and the lower heating value, and (c) the heat supplied by the fuel.
>
> **(a) Higher heating value**
>
> ASME: $Q_h = 41{,}130 + 139.6\,(°\text{API}) = 41{,}130 + (139.6)(28)$
>
> $Q_h = 45{,}038.8\ \text{kJ/kg}$
>
> Bureau of Standards: $Q_h = 51{,}716 - 8{,}793.8\,(SG)^2 = 51{,}716 - (8{,}793.8)(0.88715)^2$
>
> $Q_h = 51{,}716 - 6{,}921.0 = 44{,}795.0\ \text{kJ/kg}$
>
> The two differ by 0.54 %.
>
> **(b) Hydrogen and lower heating value**
>
> $H = 26 - 15\,SG = 26 - (15)(0.88715) = 12.693\ \%$
>
> $m_w = 9H = (9)(0.12693) = 1.1424\ \text{kg/kg fuel}$
>
> $Q_L = Q_h - 2442\,m_w = 45{,}038.8 - (2442)(1.1424)$
>
> $Q_L = 45{,}038.8 - 2{,}789.7 = 42{,}249.1\ \text{kJ/kg}$
>
> **(c) Heat supplied** (on the HHV, ASME)
>
> $Q_A = \dfrac{\dot m_f Q_h}{3600} = \dfrac{(1315.0\ \text{kg/h})(45{,}038.8\ \text{kJ/kg})}{3600\ \text{s/h}}$
>
> $Q_A = 16{,}452\ \text{kW}$
>
> > [!success] Answer
> > (a) $Q_h = 45{,}039\ \text{kJ/kg}$ (ASME), $44{,}795\ \text{kJ/kg}$ (Bureau of Standards); (b) $H = 12.69\ \%$, $Q_L = 42{,}249\ \text{kJ/kg}$; (c) $Q_A = 16{,}452\ \text{kW}$.
>
> When a problem gives the API gravity, use the ASME formula; when it gives the specific gravity, use the Bureau of Standards formula. Either way the gravity is the one at 15.6 °C, not the one at the metering temperature.

> [!example] ALCO Example C. Fuel tank feeding a boiler
> A horizontal cylindrical tank 45 ft long and 5.5 ft in diameter holds 34 °API fuel oil. The boiler makes 2000 lb/h of dry saturated steam at 200 psia from feedwater at 230 °F, at 75 % efficiency. For how many days does a full tank last *(ALCO, Fuels and Combustion No. 15, pp. 81 to 82, ME Board October 1991)*?
>
> **Steam enthalpies** (the book's tables): $h_g$ at 1.380 MPa = 2789.6 kJ/kg; $h_f$ at 110 °C (230 °F) = 461.3 kJ/kg
>
> $\dot m_s = \dfrac{2000}{2.205} = 907.0\ \text{kg/h}$
>
> $Q_h = 41{,}130 + 139.6\,(34) = 45{,}876\ \text{kJ/kg}$
>
> $\eta_b = \dfrac{\dot m_s (h_s - h_f)}{\dot m_f Q_h}\ \Rightarrow\ \dot m_f = \dfrac{(907.0)(2789.6 - 461.3)}{(0.75)(45{,}876)} = 61.38\ \text{kg/h}$
>
> **Tank**
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + 34} = 0.8550$
>
> $V = \dfrac{\pi}{4}\left(\dfrac{5.5}{3.281}\right)^2\left(\dfrac{45}{3.281}\right) = 30.27\ \text{m}^3$
>
> $m = (30.27)(855) = 25{,}880\ \text{kg}$
>
> $\text{Days} = \dfrac{25{,}880}{(61.38)(24)} = 17.57$
>
> > [!success] Answer
> > 17.6 days (the book prints 17.58; choice B, 17.58).
>
> The book's 30.297 m³ is a small arithmetic slip (the same inputs give 30.27 m³), which moves the answer by 0.1 %. Two simplifications are built into the question: the tank is taken as a plain cylinder with no end domes, and it is taken as full to the top, so a real tank would last somewhat less. The density used is at 15.6 °C; it would be 1 % lower at a warm tank temperature, a bigger effect than the slip.

> [!example] Worked Example 7. Heating value of octane from its formula
> Estimate the higher and lower heating values of octane, $\text{C}_8\text{H}_{18}$, with the hydrocarbon formula, and compare them with Çengel Table A-27 (liquid octane: HHV 47,890 kJ/kg, LHV 44,430 kJ/kg).
>
> **Mass fractions**
>
> $C = \dfrac{12n}{12n + m} = \dfrac{(12)(8)}{(12)(8) + 18} = \dfrac{96}{114} = 0.8421$
>
> $H = \dfrac{m}{12n + m} = \dfrac{18}{114} = 0.1579$
>
> **Higher heating value**
>
> $Q_h = 13{,}500\,C + 60{,}890\,H = (13{,}500)(0.8421) + (60{,}890)(0.1579)$
>
> $Q_h = 11{,}368.4 + 9{,}614.2 = 20{,}982.6\ \text{Btu/lb}$
>
> $Q_h = (20{,}982.6)(2.326) = 48{,}805.6\ \text{kJ/kg}$
>
> **Lower heating value**
>
> $Q_L = Q_h - 9H(2442) = 48{,}805.6 - (9)(0.1579)(2442)$
>
> $Q_L = 48{,}805.6 - 3{,}470.2 = 45{,}335.4\ \text{kJ/kg}$
>
> > [!success] Answer
> > $Q_h = 48{,}806\ \text{kJ/kg}$ (1.9 % above the table), $Q_L = 45{,}335\ \text{kJ/kg}$ (2.0 % above the table).
>
> The latent heat term is the same whichever HHV is used, so the table's own difference, $47{,}890 - 44{,}430 = 3460\ \text{kJ/kg}$, checks the 3470 kJ/kg computed from $9H$.

> [!tip] Quick facts (ALCO heating-value items)
> - **Only the ASME formula appears.** All the ALCO fuel problems with an API gravity use $Q_h = 41{,}130 + 139.6\,(°\text{API})$ and charge the heat at the HHV; none uses the Bureau of Standards formula or the LHV *(Nos. 3, 5, 13 to 15)*.
> - **Going backwards.** From $Q_h = 45{,}038.8$ kJ/kg, $°\text{API} = (45{,}038.8 - 41{,}130)/139.6 = 28.0$, so $SG_{15.6} = 0.8871$ and at 30 °C $SG = 0.8782$ *(No. 5, p. 74)*.
> - **Dulong with ultimate analysis in percent.** C 69 %, H 2.5 %, O 3.5 %, S 7 % (the rest N, moisture, ash): $Q_h = 33{,}820(0.69) + 144{,}212(0.025 - 0.035/8) + 9304(0.07) = 26{,}961\ \text{kJ/kg}$ *(No. 4, p. 74)*.

### 6.5 Heating values of pure substances and gas mixtures

| Fuel (phase) | Formula | Molar mass (kg/kmol) | HHV (kJ/kg) | LHV (kJ/kg) |
|---|---|---|---|---|
| Carbon (s) | C | 12.011 | 32,800 | 32,800 |
| Hydrogen (g) | H₂ | 2.016 | 141,800 | 120,000 |
| Carbon monoxide (g) | CO | 28.013 | 10,100 | 10,100 |
| Methane (g) | CH₄ | 16.043 | 55,530 | 50,050 |
| Ethane (g) | C₂H₆ | 30.070 | 51,900 | 47,520 |
| Propane (ℓ) | C₃H₈ | 44.097 | 50,330 | 46,340 |
| Butane (ℓ) | C₄H₁₀ | 58.123 | 49,150 | 45,370 |
| Octane (ℓ) | C₈H₁₈ | 114.231 | 47,890 | 44,430 |
| Methanol (ℓ) | CH₃OH | 32.042 | 22,660 | 19,920 |
| Ethanol (ℓ) | C₂H₅OH | 46.069 | 29,670 | 26,810 |
| Gasoline (ℓ) | C$_n$H$_{1.87n}$ | 100 to 110 | 47,300 | 44,000 |
| Light diesel (ℓ) | C$_n$H$_{1.8n}$ | about 170 | 46,100 | 43,200 |
| Heavy diesel (ℓ) | C$_n$H$_{1.7n}$ | about 200 | 45,500 | 42,800 |
| Natural gas (g) | C$_n$H$_{3.8n}$N$_{0.1n}$ | about 18 | 50,000 | 45,000 |

*Values at 25 °C, from Çengel Table A-27. Carbon and carbon monoxide form no water, so their HHV and LHV are equal. Sulfur: 9,304 kJ/kg (Dulong coefficient).*

**Heating value of a gas mixture.** For a gas, the heating value is additive on a molar basis. The heating value per kmol of each component is its value per kg times its molar mass; the mixture value is the mole-fraction-weighted sum:

$$\bar Q_{\text{mix}} = \sum y_i M_i Q_i\ \ \text{kJ/kmol}, \qquad Q_{\text{mix}} = \frac{\bar Q_{\text{mix}}}{M_{\text{mix}}}\ \ \text{kJ/kg}, \qquad Q_{\text{mix}} = \frac{\bar Q_{\text{mix}}}{\bar v}\ \ \text{kJ/m}^3$$

where $\bar v = R_u T/P$ is the molar volume at the reference state of the cubic metre: 22.41 m³/kmol at 0 °C and 1 atm (the "normal" cubic metre), 23.64 m³/kmol at 15 °C, and 24.46 m³/kmol at 25 °C. **A heating value per cubic metre means nothing until the reference state is stated.**

> [!example] Worked Example 8. Heating value of a natural gas
> The natural gas of Capote & Mandawe's furnace problem ([[Combustion and Flue Gas Analysis]], Worked Example 4) has the volumetric analysis: methane 85 %, ethane 12 %, propane 3 %. Using Çengel Table A-27, find the higher and lower heating values per kg and per m³ at 25 °C and 1 atm, and the specific gravity of the gas.
>
> **Molar mass of the mixture**
>
> $M_{\text{mix}} = \sum y_i M_i = (0.85)(16.043) + (0.12)(30.070) + (0.03)(44.097)$
>
> $M_{\text{mix}} = 13.637 + 3.608 + 1.323 = 18.568\ \text{kg/kmol}$
>
> **Higher heating value per kmol of mixture**
>
> | Component | $y_i$ | $M_i Q_{h,i}$ (kJ/kmol) | $y_i M_i Q_{h,i}$ (kJ/kmol mix) | $y_i M_i Q_{L,i}$ (kJ/kmol mix) |
> |---|---|---|---|---|
> | CH₄ | 0.85 | (16.043)(55,530) = 890,868 | 757,238 | 682,509 |
> | C₂H₆ | 0.12 | (30.070)(51,900) = 1,560,633 | 187,276 | 171,471 |
> | C₃H₈ | 0.03 | (44.097)(50,330) = 2,219,402 | 66,582 | 61,304 |
> | Sum | 1.00 | | 1,011,096 | 915,284 |
>
> **Per kg**
>
> $Q_h = \dfrac{1{,}011{,}096}{18.568} = 54{,}454\ \text{kJ/kg}$; $\quad Q_L = \dfrac{915{,}284}{18.568} = 49{,}294\ \text{kJ/kg}$
>
> **Per m³ at 25 °C and 1 atm**
>
> $\bar v = \dfrac{R_u T}{P} = \dfrac{(8.314)(298.15)}{101.325} = 24.464\ \text{m}^3/\text{kmol}$
>
> $Q_h = \dfrac{1{,}011{,}096}{24.464} = 41{,}330\ \text{kJ/m}^3$; $\quad Q_L = \dfrac{915{,}284}{24.464} = 37{,}413\ \text{kJ/m}^3$
>
> **Specific gravity**
>
> $SG = \dfrac{M_{\text{mix}}}{28.97} = \dfrac{18.568}{28.97} = 0.641$
>
> > [!success] Answer
> > $Q_h = 54{,}454\ \text{kJ/kg}$ = 41.33 MJ/m³; $Q_L = 49{,}294\ \text{kJ/kg}$ = 37.41 MJ/m³ (at 25 °C, 1 atm); $SG = 0.641$.
>
> The heavier components carry more heat per cubic metre: the 15 % of ethane and propane supply 25 % of the heating value of this gas.

### 6.6 Units of heating value

| From | To | Multiply by |
|---|---|---|
| Btu/lb | kJ/kg | 2.326[^btu-conv] |
| Btu/lb | kcal/kg | 0.5556 |
| kcal/kg | kJ/kg | 4.1868 (4.184 with the thermochemical calorie) |
| Btu/ft³ | kJ/m³ | 37.26 |
| MMBtu (10⁶ Btu) | GJ | 1.0551 |
| therm (10⁵ Btu) | MJ | 105.51 |

---

## 7. Self-checks

> [!question]- 1. A sub-bituminous coal has, as received, 20 % moisture, 8 % ash and $Q_h = 23{,}000\ \text{kJ/kg}$. In storage it dries to 12 % moisture. Find its heating value on the daf basis and its new as-received heating value.
> > [!success]- Answer
> > $Q_{h,\text{daf}} = 23{,}000/(1 - 0.20 - 0.08) = 31{,}944\ \text{kJ/kg}$. The ash stays with the dry coal: dry-basis ash $= 0.08/0.80 = 10\ \%$, so after drying $A = (0.10)(0.88) = 8.8\ \%$ and the daf fraction is $1 - 0.12 - 0.088 = 0.792$. New $Q_h = (31{,}944)(0.792) = 25{,}300\ \text{kJ/kg}$. The ash percentage rises when the coal dries; holding it at 8 % is the trap.

> [!question]- 2. A heavy fuel oil of 12 °API and a diesel fuel of 36 °API are compared. Which has the higher heating value per kg, and which per litre?
> > [!success]- Answer
> > ASME: $Q_h = 41{,}130 + 139.6(12) = 42{,}805\ \text{kJ/kg}$ and $41{,}130 + 139.6(36) = 46{,}156\ \text{kJ/kg}$. $SG = 141.5/143.5 = 0.9861$ and $141.5/167.5 = 0.8448$. Per litre: $(42{,}805)(0.9861) = 42{,}210\ \text{kJ/L}$ and $(46{,}156)(0.8448) = 38{,}993\ \text{kJ/L}$. The diesel fuel is higher per kg, the heavy oil per litre; fuel bought by the litre and burned by the kilogram must be compared on the same basis.

> [!question]- 3. In a gas calorimeter test, 0.008 m³ of gas heats 4.5 kg of cooling water by 16.0 °C, and 6.5 g of condensate is collected. Find the higher and lower heating values.
> > [!success]- Answer
> > $Q_h = (4.5)(4.187)(16.0)/0.008 = 37{,}683\ \text{kJ/m}^3$. Latent heat of condensate $= (0.0065)(2442)/0.008 = 1984\ \text{kJ/m}^3$. $Q_L = 37{,}683 - 1984 = 35{,}699\ \text{kJ/m}^3$.

> [!question]- 4. Why is the difference between HHV and LHV about 10 % for methane but only about 3.5 % for the coal of Worked Example 5?
> > [!success]- Answer
> > The difference is the latent heat of the water in the products, and the water comes mostly from hydrogen. Methane is 25 % hydrogen by mass: $(9)(0.25)(2442) = 5494\ \text{kJ/kg}$, about 10 % of 55,530. The coal has 4.5 % hydrogen and 3.7 % moisture: $(2442)(0.442) = 1079\ \text{kJ/kg}$, 3.5 % of 31,199. Gaseous and light liquid fuels, rich in hydrogen, show the largest gap.

> [!question]- 5. A diesel fuel has 35 °API and an aniline point of 160 °F. Find its diesel index. Would a fuel rich in aromatics have a higher or lower index?
> > [!success]- Answer
> > $\text{DI} = (35)(160)/100 = 56$. Aromatics dissolve readily in aniline, which lowers the aniline point, and they are dense, which lowers the API gravity; both lower the diesel index, in agreement with the poor ignition quality (low cetane number) of aromatic fuels.

> [!question]- 6. Why does the Dulong formula subtract $O/8$ from the hydrogen, and not, for example, subtract oxygen from the carbon?
> > [!success]- Answer
> > The formula assumes that the oxygen in the fuel is already combined with hydrogen as water (or as hydroxyl groups that behave the same way on burning). Water contains 8 kg of oxygen per kg of hydrogen, so each kg of fuel oxygen accounts for 1/8 kg of hydrogen that can no longer burn. The assumption is a convention; it works well for coals, whose oxygen is largely in hydroxyl groups, and is one reason the formula is less accurate for high-oxygen fuels.

---

## 8. Solving Guide

Sort fuel-property problems into one of four patterns before calculating:

1. **Basis conversion (as-received, dry, dry ash-free):**
   - Check which basis is given and which basis the question asks for.
   - Divide every other constituent by $(1 - M)$ to move from as-received to dry, or by $(1 - M - A)$ to move to dry ash-free (where $M$ and $A$ are mass fractions).
2. **Liquid fuel gravity and temperature correction:**
   - Convert between $°\text{API}$ (or $°\text{Bé}$) and $SG_{15.6}$ first using $°\text{API} = \dfrac{141.5}{SG_{15.6}} - 131.5$.
   - Use $SG_{15.6}$ in the ASME or Bureau of Standards heating-value formulas; apply $SG_t = SG_{15.6}[1 - 0.00072(t - 15.6)]$ only when converting a measured tank volume at temperature $t$ into mass.
3. **Heating value (HHV and LHV):**
   - From ultimate analysis of coal: use Dulong's formula $Q_h = 33{,}820C + 144{,}212(H - O/8) + 9{,}304S$ (kJ/kg).
   - From petroleum gravity: use ASME $Q_h = 41{,}130 + 139.6(°\text{API})$ or Bureau of Standards $Q_h = 51{,}716 - 8{,}793.8(SG)^2$.
   - To get lower heating value, subtract the latent heat of the water formed and moisture present: $Q_L = Q_h - 2442(9H + M)$ (kJ/kg).
4. **Calorimeters and gas mixtures:**
   - Bomb calorimeter gives constant-volume HHV from $(m_w + E)c_w\Delta T/m_{\text{sample}}$; remember to include the water equivalent $E$ of the calorimeter.
   - Gas mixtures: sum molar heating values $\bar Q = \sum y_i M_i Q_i$ (kJ/kmol), then divide by $\bar v = R_u T / P$ to get $\text{kJ/m}^3$ at the given $T$ and $P$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Proximate analysis | $M + VM + FC + A = 100\ \%$ | % by mass |
| Ultimate analysis | $C + H + O + N + S + A + M = 100\ \%$ | % by mass |
| Dry basis | $x_{\text{dry}} = x_{\text{ar}}/(1 - M)$ | |
| Dry, ash-free basis | $x_{\text{daf}} = x_{\text{ar}}/(1 - M - A)$ | |
| Fuel ratio | $FC/VM$ | dimensionless |
| Specific gravity | $SG = \rho/\rho_{\text{water}}$ (liquid); $SG = \rho/\rho_{\text{air}} = M/28.97$ (gas) | dimensionless |
| API gravity | $°\text{API} = \dfrac{141.5}{SG_{15.6}} - 131.5$ | °API |
| Baumé gravity (lighter than water) | $°\text{Bé} = \dfrac{140}{SG_{15.6}} - 130$ | °Bé |
| Specific gravity at $t$ | $SG_t = SG_{15.6}[1 - 0.00072(t - 15.6)]$, $t$ in °C | dimensionless |
| Lower heating value | $Q_L = Q_h - 2442(9H + M)$ | kJ/kg |
| Dulong | $Q_h = 33{,}820C + 144{,}212(H - O/8) + 9{,}304S$ | kJ/kg |
| ASME (petroleum) | $Q_h = 41{,}130 + 139.6(°\text{API})$ | kJ/kg |
| Bureau of Standards | $Q_h = 51{,}716 - 8{,}793.8(SG)^2$ | kJ/kg |
| Hydrogen in fuel oil | $H = 26 - 15\,SG$ | % |
| Hydrocarbon $\text{C}_n\text{H}_m$ | $Q_h = 13{,}500C + 60{,}890H$, $C = \dfrac{12n}{12n+m}$, $H = \dfrac{m}{12n+m}$ | Btu/lb |
| Bomb calorimeter | $Q_h = (m_w + E)c_w\Delta T/m_{\text{sample}}$ | kJ/kg |
| Gas calorimeter | $Q_h = m_w c_w(t_2 - t_1)/V_{\text{gas}}$ | kJ/m³ |
| Gas mixture | $\bar Q = \sum y_i M_i Q_i$; per m³: $\bar Q/\bar v$, $\bar v = R_uT/P$ | kJ/kmol, kJ/m³ |

Constants: $h_{fg}$ at 25 °C = 2442 kJ/kg; $\rho_{\text{water}} = 1000\ \text{kg/m}^3$; $M_{\text{air}} = 28.97\ \text{kg/kmol}$; 1 Btu/lb = 2.326 kJ/kg; 1 kcal = 4.1868 kJ.

---

## Appendix B. Board traps

1. **API and Baumé gravities are defined at 15.6 °C.** Use $SG_{15.6}$ in the heating value formulas and $SG_t$ only to convert a volume measured at $t$ into mass.
2. **A higher API gravity is a lighter oil** with more hydrogen and a higher heating value per kg.
3. **ASME formula takes °API; Bureau of Standards takes SG.** The Bureau of Standards formula has a minus sign.
4. **LHV subtracts the water from hydrogen and from moisture,** $9H + M$, at 2442 kJ/kg; the hydrogen correlation $H = 26 - 15\,SG$ is for fuel oils only.
5. **$H$, $C$, $O$, $S$ in Dulong's formula are fractions,** not percentages; with percentages the result is 100 times too large.
6. **Available hydrogen is $H - O/8$.**
7. **Heat supplied is charged at the HHV** unless the problem states LHV.
8. **Changing the basis changes every percentage,** including ash when the moisture changes; the fuel ratio does not change.
9. **Proximate analysis: M, VM, FC, ash. Ultimate analysis: C, H, O, N, S, ash, moisture.** Fixed carbon is found by difference.
10. **Rank:** peat, lignite, sub-bituminous, bituminous, anthracite; carbon and heating value rise, moisture, volatile matter and oxygen fall.
11. **Flash point < fire point;** pour point is where the oil stops flowing, cloud point where wax first appears.
12. **Cetane number for diesel (n-cetane = 100, alpha-methylnaphthalene = 0); octane number for gasoline (isooctane = 100, n-heptane = 0).**
13. **A gas heating value per m³ needs its reference temperature and pressure.**
14. **1 Btu/lb = 2.326 kJ/kg,** not 2.236.
15. **ALCO uses 0.0007 per °C in the temperature correction,** $SG_t = SG_{15.6}[1 - 0.0007(t - 15.6)]$, and takes 60 °F as 15.6 °C. The pack uses 0.00072 (Capote & Mandawe), which is 0.0004 per °F. The two differ by about 0.03 % in specific gravity at 30 °C, so any of the printed answers still matches within 0.1 %.
16. **Match the temperature to the job:** purchase price, **purchase** temperature; mass for heat input or efficiency, **burning** temperature; tank size, **tank** temperature.
17. **API gravity and the ASME formula are always at 15.6 °C (60 °F).** Do not use $SG_t$ in $141.5/(131.5 + °\text{API})$.
18. **The book rounds the density to 3 decimals early** (0.869, 0.88, 0.887), which moves answers by up to 0.1 % to 0.2 %. Choose the nearest option; do not chase the fourth digit.
19. **Units:** 1 US gal = 3.785 L; 1 lb = 0.4536 kg (the book also uses 1/2.205); 1 psia = 6.895 kPa; 230 °F = 110 °C.

---

## Appendix C. Source index

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 3 (pp. 255 to 256)**

| Page | Content | Placed in |
|---|---|---|
| 255 | Fuel; combustion; classification of fuels; proximate and ultimate analyses; specific gravity; API and Baumé gravity; specific gravity at temperature | §1, §2.1, §3.3, §4.2; footnote atomic |
| 256 | Correction factor; HHV and LHV; Dulong, ASME and Bureau of Standards formulas; lower heating value; unit conversion | §4.2, §6.1, §6.3, §6.4, §6.6; footnotes sg-cf, lhv-solid, bos-const, btu-conv |
| 257 to 262 | Combustion of solid, hydrocarbon and gaseous fuels; flue gas analysis | [[Combustion and Flue Gas Analysis]] |

**Agulan, Lesson 4.0 Diesel Power Plant Problem Solving handout (pp. 4 to 5)**

| Page | Content | Placed in |
|---|---|---|
| 4 | Energy chargeable; ASME formula; API gravity; specific gravity at temperature; Bureau of Standards formula; hydrocarbon formula | §4.2, §6.4; footnotes sg-cf, bos-sign |
| 5 | Net calorific value; $h_{fg}$ at 25 °C; hydrogen in fuel oil | §6.1, §6.4 |
| 4 to 5 (remainder) | Applications and performance of the diesel plant; air-fuel ratio; displacement; mean effective pressure; power | [[Diesel Power Plants]] |

**Agulan, Lesson 1.0 Introduction to Power Plant (slide 7)** — solid, liquid and gaseous fuels as energy sources: §2.1 (the rest of the slide in [[Introduction to Power Plants]]).

**Çengel & Boles, Tables A-26 and A-27** — heating values and molar masses: §4.4, §6.5, Worked Examples 7 and 8.

**ALCO, Philippine ME board problem book, Fuels and Combustion (printed pp. 72 to 82)**

| Page | Content | Placed in |
|---|---|---|
| 72 | No. 1 mass of fuel from L/day | §4.2 Quick facts |
| 73 to 74 | No. 3 and No. 4 Dulong and ASME HHV; No. 5 API backwards from $Q_h$ | §6.4 Quick facts |
| 75 to 76 | No. 6 volume at 30 °C vs 15.6 °C; Nos. 7 and 8 day tank and cylinder tank | §4.2 Quick facts |
| 77 to 78 | Nos. 10 and 11 day tank and fuel cost of a 650 Bhp engine | §4.2 ALCO Example B |
| 78 to 80 | Nos. 12 and 13 cost per kWh and efficiency; No. 14 efficiency rounding | §4.2 ALCO Example A; footnote rounding |
| 81 to 82 | No. 15 fuel storage tank feeding a boiler | §6.4 ALCO Example C |

---

[^atomic]: Nuclear fuels release their energy by fission of the atomic nucleus, not by combustion, so they fall outside the definition of fuel as given ("upon combustion"). They are listed with the fuels because they are the energy source of nuclear power plants ([[Introduction to Power Plants]]); the rest of this pack concerns chemical fuels only.

[^sg-cf]: Agulan L4.0 PS (p. 4) prints the coefficient as 0.0007. Capote & Mandawe's 0.00072 per °C is the same correction as their 0.0004 per °F ($0.0004 \times 1.8 = 0.00072$) and is the value used here. At ordinary fuel temperatures the two give specific gravities that differ by less than 0.05 %.

[^bos-sign]: Agulan L4.0 PS (p. 4) prints the Bureau of Standards formula as $Q_h = 51{,}716 + 8793.8(SG)^2$. The sign of the second term is minus, as in Capote & Mandawe (p. 256): a heavier oil (higher $SG$) has less hydrogen and a lower heating value. With the plus sign an oil of $SG = 0.887$ would give 58,637 kJ/kg, more than methane.

[^bos-const]: The correlation is usually quoted in English units as $Q_h = 22{,}320 - 3{,}780\,d^2$ Btu/lb, with $d$ the specific gravity at 60 °F, which converts to $51{,}916 - 8{,}792\,d^2$ kJ/kg. The constant 51,716 printed by Capote & Mandawe and in the handout is 200 kJ/kg (about 0.45 %) lower and appears to be a transcription of 51,916. Board problems are generally solved with the printed 51,716, which the pack keeps; the difference is smaller than the scatter of the correlation itself.

[^lhv-solid]: Capote & Mandawe (p. 256) head this formula "Lower Heating Value of Solid Fuels" and give $H_2 = 26 - 15\,SG$ with it. That hydrogen correlation applies to petroleum oils, whose hydrogen content falls as their specific gravity rises; Agulan L4.0 PS (p. 5) uses it for fuel oil. For a solid fuel the hydrogen is taken from the ultimate analysis, and the moisture of the fuel is added to the water formed: $Q_L = Q_h - 2442\,(9H + M)$ (Section 6.1, Worked Example 5).

[^btu-conv]: Capote & Mandawe (p. 256) print 1 Btu/lb = 2.236 kJ/kg. The correct factor is 2.326 kJ/kg (1.055056 kJ per Btu divided by 0.453592 kg per lb). Their kcal equivalent, 0.5556 kcal/kg, is correct.

[^rounding]: The book rounds the density to 0.88 kg/L, which gives 24.933 kg/h and 26.47 %. With $SG_{26.6} = 0.8871[1 - 0.0007(26.6 - 15.6)] = 0.8803$ the mass is 24.94 kg/h and the efficiency 26.44 %. Both match choice A.
