---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Combustion Engineering
topic: "Combustion & flue gas analysis"
subtopic:
  - "Ignition & burning"
  - "Combustion chemistry & air requirements"
  - "Excess air & losses"
  - Flue gas analysis
  - "Combustion products & pollution"
concepts:
  - Conditions for combustion; complete and incomplete combustion
  - Composition of air; molal ratio 3.76
  - Basic combustion reactions and their mass relations
  - Theoretical air for solid fuels from the ultimate analysis and from the heating value
  - Combustion equations of hydrocarbon fuels and fuel gas mixtures
  - Excess air, percent theoretical air, equivalence ratio
  - Orsat analysis of the dry flue gas
  - Actual air and excess air from the flue gas analysis
  - Mass of wet and dry flue gas
  - Dew point of the products
  - Enthalpy of formation, heat of reaction, adiabatic flame temperature
  - Burners, stokers, pulverizers, cyclone and fluidized bed furnaces
  - Emissions and their control; flue gas treatment
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 3 Fuels and Combustion: pp. 256-262"
  - "Agulan, Lesson 2.3 Draft System: slides 12-13 (flue gas treatment)"
  - "Agulan, Lesson 4.0 Diesel Power Plant Problem Solving handout: p. 5 (air-fuel ratio)"
  - "Cengel & Boles, Thermodynamics 7e, Tables A-18 to A-23, A-26, A-27"
  - "ALCO, Philippine ME board problem book, Fuels and Combustion, Nos. 9, 16 to 30, 32 (printed pp. 76 to 93)"
status: unread
board-subject: PIPE
tags:
  - Combustion-and-flue-gas-analysis
  - Ignition-and-burning
  - Combustion-chemistry-and-air-requirements
  - Excess-air-and-losses
  - Flue-gas-analysis
  - Combustion-products-and-pollution
semester: 3rd Year - 2nd Semester
needs:
  - "[[Fuels and Their Properties]]"
  - "[[Chemical Equations, Stoichiometry, Gases, and Solutions]]"
  - "[[First Law for Open Systems (Control Volumes)]]"
---

# Combustion and Flue Gas Analysis

> [!abstract] Overview
> - **Combustion:** the conditions for it, complete and incomplete combustion, and the vocabulary of ignition and burning.
> - **Air and the basic reactions:** the composition of air, and the oxygen and products of carbon, hydrogen and sulfur by mass.
> - **Solid fuels:** the theoretical air from the ultimate analysis and from the heating value; the actual air.
> - **Hydrocarbon and gaseous fuels:** balancing the combustion equation with theoretical, excess and deficient air; the equivalence ratio; the three sample problems of Capote & Mandawe.
> - **Excess air:** why it is needed, how much, and what it costs.
> - **Flue gas analysis:** the Orsat apparatus, excess air and actual air from the dry analysis, the mass of flue gas, and the fuel composition worked back from the analysis.
> - **Products and energy:** dew point, enthalpy of formation, heat of reaction and adiabatic flame temperature.
> - **Equipment and emissions:** burners, stokers, pulverizers, cyclone and fluidized bed furnaces; pollutants and their control, with the flue gas treatment train of a coal-fired plant.

**Sources.** Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 3 *Fuels and Combustion*, pp. 256 to 262 (cited as Capote & Mandawe); Engr. Anthony Vic C. Agulan, *Lesson 2.3 Draft System* (NEUST ME 414), slides 12 to 13 (cited as Agulan L2.3), and the *Lesson 4.0 Diesel Power Plant Problem Solving* handout, p. 5 (cited as Agulan L4.0 PS); enthalpies of formation and ideal-gas enthalpies from Çengel & Boles, *Thermodynamics: An Engineering Approach*, 7th ed., Tables A-18 to A-23 and A-26 (cited as Çengel Table A-xx). The fuel properties used throughout (ultimate analysis, heating value) are in [[Fuels and Their Properties]].

**How to read this pack.** Sections 1 to 3 give the chemistry every later section uses. Sections 4 and 5 are the air requirement, first for fuels known by their analysis, then for fuels known by their formula; Section 7 runs the same balances backwards, from the measured flue gas. Worked Examples 1, 5 and 6 follow one coal from its ultimate analysis to its flue gas, and connect with the boiler heat balance of [[Steam Generators (Boilers)]].

**Assumed background.** Moles and molar mass; the ideal-gas equation and Dalton's law of partial pressures; saturation pressure from the steam tables ([[Properties of Pure Compressible Substances]]); heating values ([[Fuels and Their Properties]]).

---

## 1. Combustion

> [!info] Combustion
> Synonymous with oxidation: the union of oxygen with combustible materials *(Capote & Mandawe p. 255)*. The combustible elements of practical fuels are carbon, hydrogen and sulfur ([[Fuels and Their Properties]]).
>
> Example: $\text{CH}_4 + 2\text{O}_2 \rightarrow \text{CO}_2 + 2\text{H}_2\text{O}$.

**Conditions for combustion.** A fuel burns only when three things are present together: the **fuel**, enough **oxygen**, and a temperature at or above the **ignition temperature**. Removing any one extinguishes the fire, which is the basis of fire fighting (cooling, smothering, removing the fuel).

**Conditions for good combustion: the three T's.** In a furnace the fuel and air must be brought together long enough, hot enough and well enough mixed for every particle of fuel to meet its oxygen:

| Requirement | Meaning | How the furnace provides it |
|---|---|---|
| Time | Residence time long enough for the reactions to finish | Furnace volume; gas velocity kept moderate |
| Temperature | Above the ignition temperature throughout the reaction zone | Preheated air; refractory or radiant furnace walls; flame stabilization |
| Turbulence | Intimate mixing of fuel and air | Burner swirl, high-velocity air jets, overfire air, atomization of oil, fine grinding of coal |

These are supplemented by **sufficient air**, which is the subject of Sections 4 to 6.

> [!info] Complete and incomplete combustion
> **Complete combustion:** all the carbon burns to CO₂, all the hydrogen to H₂O and all the sulfur to SO₂. **Incomplete combustion:** part of the fuel leaves unburned or partly burned, as CO, soot, unburned hydrocarbons or unburned carbon in the ash.
>
> Example: 1 kg of carbon burned to CO₂ releases about 32,800 kJ; burned only to CO it releases about 9,200 kJ, so 72 % of its heat is lost.

Incomplete combustion is caused by too little air, by poor mixing even with enough air, by a flame chilled against a cold surface, or by too short a residence time. **CO in the flue gas is the usual sign of it**, and its heat is charged to the boiler as a loss ([[Steam Generators (Boilers)]], loss $L_5$).

**Terms of ignition and burning**

| Term | Meaning |
|---|---|
| Ignition temperature (autoignition temperature) | The lowest temperature at which a fuel-air mixture ignites by itself and continues to burn without an outside flame or spark |
| Flash point, fire point | The temperatures at which the vapour of a liquid fuel flashes, or burns continuously, when a flame is applied ([[Fuels and Their Properties]], Section 4.3) |
| Flammability (explosive) limits | The lowest and highest concentrations of fuel in air that can propagate a flame: about 5 to 15 % by volume for methane, 2.1 to 9.5 % for propane, 4 to 75 % for hydrogen; outside them the mixture is too lean or too rich to burn |
| Flame speed | The velocity at which a flame front moves into the unburned mixture; a burner must match the mixture velocity to it |
| Flashback | The flame travelling back into the burner or the mixing pipe, when the mixture velocity falls below the flame speed |
| Blow-off (lift-off) | The flame leaving the burner, when the mixture velocity exceeds the flame speed |
| Spontaneous combustion | Self-heating of a material (coal in storage, oily rags) by slow oxidation until it reaches its ignition temperature |
| Dust explosion | The explosion of a cloud of fine combustible dust in air, a hazard in coal pulverizers, silos and conveyors |
| Afterburning (secondary combustion) | Burning of combustible gas or unburned carbon in the gas passes beyond the furnace, a sign of too little air or poor mixing in the furnace |
| Smoke | Visible products of incomplete combustion (soot, tar) or fine ash |

---

## 2. Air

> [!info] Composition of air
> For combustion calculations dry air is taken as oxygen and nitrogen only, the argon and other gases being counted with the nitrogen *(Capote & Mandawe p. 258)*.
>
> | | By mass (weight) | By volume (moles) |
> |---|---|---|
> | O₂ | 23 % | 21 % |
> | N₂ | 77 % | 79 % |
>
> Formula: molal ratio $\dfrac{\text{moles N}_2}{\text{moles O}_2} = \dfrac{79}{21} = 3.76$ *(Capote & Mandawe p. 259)*
>
> Units: 1 kmol of O₂ comes with 3.76 kmol of N₂, in 4.76 kmol of air; the molar mass of air is 28.97 kg/kmol.
>
> Example: 1 kg of oxygen comes with $1/0.232 = 4.31\ \text{kg}$ of air (4.35 kg with the rounded 23 %).

**The molal ratio** is the ratio by volume of nitrogen to oxygen in air, both gases being at the same temperature and pressure *(Capote & Mandawe p. 259)*. It is exact on a mole basis because, by Avogadro's law, equal volumes of gases at the same temperature and pressure contain equal numbers of moles.

**The mass fraction of oxygen.** The precise mass fraction is $\dfrac{(0.21)(32)}{(0.21)(32) + (0.79)(28.16)} = 0.232$, the nitrogen-argon mixture having an apparent molar mass of 28.16. Some references round it to 23 %, others keep 23.2 %; the choice explains the two sets of constants in the theoretical-air formula (Section 4).

**Nitrogen in combustion.** At the level of board problems nitrogen is inert: every mole that enters with the air leaves with the products, and the nitrogen of the fuel leaves as N₂. It takes no part in releasing heat, but it absorbs heat, lowers the flame temperature, and carries heat out of the stack; at flame temperatures a small part of it forms the oxides of nitrogen (Section 11).

**Moisture in the air.** Atmospheric air carries water vapour, $\omega$ kg per kg of dry air. It adds to the water in the products, carries heat to the stack ([[Steam Generators (Boilers)]], loss $L_4$) and raises the dew point, but it does not change the oxygen supplied, since the air-fuel ratio is stated for dry air.

---

## 3. The basic combustion reactions

Every combustion calculation is built from the reactions of the three combustible elements. The atomic masses used in board work are C 12, H 1, O 16, N 14, S 32.

| Reaction | Moles | Masses (kg) | Per kg of fuel element | Heat released (kJ per kg of the fuel) |
|---|---|---|---|---|
| $\text{C} + \text{O}_2 \rightarrow \text{CO}_2$ | 1 + 1 → 1 | 12 + 32 → 44 | 1 kg C + 2.667 kg O₂ → 3.667 kg CO₂ | 32,800 |
| $2\text{C} + \text{O}_2 \rightarrow 2\text{CO}$ | 2 + 1 → 2 | 24 + 32 → 56 | 1 kg C + 1.333 kg O₂ → 2.333 kg CO | 9,200 |
| $2\text{CO} + \text{O}_2 \rightarrow 2\text{CO}_2$ | 2 + 1 → 2 | 56 + 32 → 88 | 1 kg CO + 0.571 kg O₂ → 1.571 kg CO₂ | 10,100 (23,560 per kg of the carbon in it) |
| $2\text{H}_2 + \text{O}_2 \rightarrow 2\text{H}_2\text{O}$ | 2 + 1 → 2 | 4 + 32 → 36 | 1 kg H₂ + 8 kg O₂ → 9 kg H₂O | 141,800 (HHV); 120,000 (LHV) |
| $\text{S} + \text{O}_2 \rightarrow \text{SO}_2$ | 1 + 1 → 1 | 32 + 32 → 64 | 1 kg S + 1 kg O₂ → 2 kg SO₂ | about 9,300 |

*Heats from the enthalpies of formation of Çengel Table A-26 and the heating values of Table A-27; the sulfur value is the Dulong coefficient.*

Three results from this table are used repeatedly:

1. **The oxygen required** by 1 kg of fuel is $2.667\,C + 8H + S$ kg, less the oxygen already in the fuel.
2. **The products** of 1 kg of fuel are $3.667\,C$ kg of CO₂, $9H$ kg of H₂O and $2S$ kg of SO₂, plus the moisture and nitrogen of the fuel.
3. **Burning carbon only to CO wastes 72 % of its heat** (23,560 of 32,800 kJ/kg): the second step, CO to CO₂, releases more heat than the first.

---

## 4. Theoretical and actual air for solid fuels

> [!info] Theoretical air (theoretical weight of air)
> The exact amount of air, as determined from the combustion reactions, needed to burn a unit amount of fuel completely, leaving no free oxygen in the products *(Capote & Mandawe p. 256)*. It is also called the stoichiometric or chemically correct air.
>
> Formula (from the ultimate analysis): $\left(\dfrac{A}{F}\right)_t = W_{ta} = 11.5\,C + 34.5\left(H - \dfrac{O}{8}\right) + 4.3\,S\ \ \dfrac{\text{kg air}}{\text{kg fuel}}$
>
> Units: $C$, $H$, $O$, $S$ as mass fractions (kg per kg of fuel) from the ultimate analysis.
>
> Example: pure carbon needs 11.5 kg of air per kg; pure hydrogen 34.5 kg per kg.

**Where the constants come from.** The oxygen needed per kg of fuel is $2.667\,C + 8\,(H - O/8) + S$, the fuel's own oxygen being assumed combined with hydrogen, as in Dulong's formula. Dividing by the mass fraction of oxygen in air:

$$W_{ta} = \frac{2.667\,C + 8\,(H - O/8) + S}{0.232} = 11.49\,C + 34.48\left(H - \frac{O}{8}\right) + 4.31\,S$$

Capote & Mandawe round these to 11.5, 34.5 and 4.3. With the rounded 23 % oxygen the same derivation gives **11.6, 34.8 and 4.35**, the constants of the Bureau of Energy Efficiency boiler guide used in [[Steam Generators (Boilers)]], Worked Example 6; the two sets differ by less than 1 %.

**Approximate formula from the heating value.** When the ultimate analysis is not available, the theoretical air is estimated from the higher heating value *(Capote & Mandawe p. 257)*:

$$W_{ta} = \frac{Q_h\ (\text{kJ/kg})}{3117} = \frac{Q_h\ (\text{kcal/kg})}{745} = \frac{Q_h\ (\text{Btu/lb})}{1340}\ \ \frac{\text{kg air}}{\text{kg fuel}}$$

The three constants are the same quantity in three units ($3117\ \text{kJ} = 745\ \text{kcal}$; $1340\ \text{Btu/lb} \times 2.326 = 3117\ \text{kJ/kg}$). The formula works because the heat released per kilogram of oxygen consumed varies little among common fuels: from about 12.3 MJ for pure carbon to about 13.9 MJ for methane, on the higher heating value. Divided by the 4.31 kg of air that carries each kilogram of oxygen, this means **about 3.1 MJ is released for every kilogram of theoretical air**, within about 9 % for any common fuel (2.9 MJ for carbon, 3.0 for the coal of Worked Example 1, 3.2 for methane and octane).

> [!info] Actual air and excess air
> The air supplied is necessarily more than the theoretical, since no furnace mixes every particle of fuel with its oxygen *(Capote & Mandawe p. 257)*. The air supplied beyond the theoretical is the **excess air**.
>
> Formula: $\left(\dfrac{A}{F}\right)_a = W_{aa} = W_{ta}\left(1 + \dfrac{\%\,\text{excess air}}{100}\right)$; $\quad \%\,\text{excess air} = \dfrac{W_{aa} - W_{ta}}{W_{ta}} \times 100$ *(Capote & Mandawe pp. 257 to 258)*
>
> Units: kg of dry air per kg of fuel.
>
> Example: $W_{ta} = 10\ \text{kg/kg}$ with 20 % excess air gives $W_{aa} = 12\ \text{kg/kg}$; the percent theoretical air is 120 %.

The actual air-fuel ratio is also found from the dry flue gas analysis (Section 7.3). In an engine test it is found directly: the air flow is measured, $\dot m_a = PV/(RT)$, and divided by the fuel flow *(Agulan L4.0 PS, p. 5)*.

> [!example] Worked Example 1. Theoretical air for a coal
> For the coal of [[Fuels and Their Properties]], Worked Example 5 (C 76.4 %, H 4.5 %, O 2.6 %, N 1.3 %, S 1.4 %, ash 10.1 %, moisture 3.7 %; $Q_h = 31{,}199\ \text{kJ/kg}$), find the theoretical air-fuel ratio (a) from the ultimate analysis and (b) from the heating value. (c) Find the actual air-fuel ratio with 20 % excess air.
>
> **(a) From the ultimate analysis**
>
> $H - \dfrac{O}{8} = 0.045 - \dfrac{0.026}{8} = 0.04175$
>
> $W_{ta} = 11.5\,C + 34.5\left(H - \dfrac{O}{8}\right) + 4.3\,S$
>
> $W_{ta} = (11.5)(0.764) + (34.5)(0.04175) + (4.3)(0.014)$
>
> $W_{ta} = 8.786 + 1.440 + 0.060$
>
> $W_{ta} = 10.287\ \text{kg air/kg coal}$
>
> **(b) From the heating value**
>
> $W_{ta} = \dfrac{Q_h}{3117} = \dfrac{31{,}199}{3117}$
>
> $W_{ta} = 10.009\ \text{kg air/kg coal}$, 2.7 % below (a)
>
> **(c) With 20 % excess air**
>
> $W_{aa} = W_{ta}(1 + 0.20) = (10.287)(1.20)$
>
> $W_{aa} = 12.344\ \text{kg air/kg coal}$
>
> > [!success] Answer
> > (a) $W_{ta} = 10.29\ \text{kg/kg}$; (b) $10.01\ \text{kg/kg}$; (c) $W_{aa} = 12.34\ \text{kg/kg}$.
>
> Carbon accounts for 85 % of the air requirement of this coal. The heating-value formula is an estimate for when the analysis is missing; when both are given, use the analysis.

> [!example] ALCO Example A. Oxygen and air for a bituminous coal
> A bituminous coal has C 71.5 %, H 5.0 %, O 7.0 %, N 1.3 %, S 3.6 %, ash 8.2 %, moisture 3.4 %. Find (a) the theoretical air-fuel ratio, (b) the theoretical oxygen per unit of coal, and (c) the effect of the oxygen constant of the air *(ALCO, Fuels and Combustion No. 23, pp. 86 to 87, ME Board October 1986)*.
>
> **(a) Theoretical air** (analysis adds to 100.0 %)
>
> $H - \dfrac{O}{8} = 0.050 - \dfrac{0.070}{8} = 0.04125$
>
> $W_{ta} = 11.5\,C + 34.5\left(H - \dfrac{O}{8}\right) + 4.3\,S$
>
> $W_{ta} = (11.5)(0.715) + (34.5)(0.04125) + (4.3)(0.036) = 8.2225 + 1.4231 + 0.1548$
>
> $W_{ta} = 9.80\ \text{kg air/kg coal}$ (the same number in lb/lb)
>
> **(b) Theoretical oxygen.** Air is 23.2 % oxygen by mass:
>
> $W_{\text{O}_2} = 0.232\,W_{ta} = (0.232)(9.80) = 2.274\ \text{kg/kg coal}$
>
> Direct check without the air constants: $2.667\,C + 8\,(H - O/8) + S = 1.907 + 0.330 + 0.036 = 2.273\ \text{kg/kg}$.
>
> **(c) The 11.6 set.** With the constants 11.6, 34.8 and 4.35 (which assume 23 % oxygen) $W_{ta} = 9.886$, and $0.23 \times 9.886 = 2.274$, the same oxygen.
>
> > [!success] Answer
> > (a) 9.80 kg per kg; (b) 2.274 kg of oxygen per kg of coal (the book's 2.274, choice C).
>
> The oxygen is the same by both sets, and it is the **air** that moves: 9.80 against 9.89, 0.9 % apart. The oxygen is the more reliable number, because it comes straight from the elements; the air depends on the constant chosen for the oxygen in air.

The same constants appear in ALCO No. 9 (pp. 76 to 77): C 70 %, H 3 %, O 4 %, S 6 % gives $W_{ta} = 11.5(0.70) + 34.5(0.03 - 0.04/8) + 4.3(0.06) = 9.1705$, and with 25 % excess air $W_{aa} = 11.46\ \text{kg/kg}$. The printed analysis there adds to 101 % (a slip in the data); the question does not need the total.

---
## 5. Combustion of hydrocarbon and gaseous fuels

### 5.1 Balancing the combustion equation

A fuel known by its chemical formula is burned on a **mole basis**. The reaction is written with unknown coefficients and balanced element by element *(Capote & Mandawe p. 258)*:

$$\underbrace{\text{C}_n\text{H}_m}_{\text{fuel}} + \underbrace{a\,\text{O}_2 + 3.76a\,\text{N}_2}_{\text{air}} \rightarrow \underbrace{b\,\text{CO}_2 + c\,\text{H}_2\text{O} + 3.76a\,\text{N}_2}_{\text{products}}$$

where $a$, $b$ and $c$ are numbers of moles. The balances are taken in a fixed order:

1. **Carbon:** $b = n$.
2. **Hydrogen:** $2c = m$, so $c = m/2$.
3. **Oxygen:** $2a = 2b + c$, so $a = n + m/4$.
4. **Nitrogen:** $3.76a$ on both sides.

With theoretical air the general result is *(Capote & Mandawe p. 262)*:

$$\text{C}_n\text{H}_m + \left(n + \frac{m}{4}\right)\text{O}_2 + 3.76\left(n + \frac{m}{4}\right)\text{N}_2 \rightarrow n\,\text{CO}_2 + \frac{m}{2}\,\text{H}_2\text{O} + 3.76\left(n + \frac{m}{4}\right)\text{N}_2$$

The theoretical air-fuel ratio follows on a mole or a mass basis:

$$\left(\frac{A}{F}\right)_{t,\text{molal}} = 4.76\left(n + \frac{m}{4}\right)\ \frac{\text{kmol air}}{\text{kmol fuel}}, \qquad \left(\frac{A}{F}\right)_t = \frac{32a + 28(3.76a)}{12n + m}\ \frac{\text{kg air}}{\text{kg fuel}}$$

The mass form is the one used by Capote & Mandawe, with 32 for O₂ and 28 for N₂. Using the molar mass of air, $(A/F)_t = 4.76a(28.97)/(12.011n + 1.008m)$, gives results about 0.3 % higher; either is accepted, but the method should not be mixed within one problem.

**Excess air.** With a fraction $e$ of excess air, $(1 + e)$ times the theoretical air is supplied and the unused oxygen appears in the products:

$$\text{C}_n\text{H}_m + (1 + e)\,a_t\,(\text{O}_2 + 3.76\,\text{N}_2) \rightarrow n\,\text{CO}_2 + \frac{m}{2}\,\text{H}_2\text{O} + e\,a_t\,\text{O}_2 + 3.76(1 + e)\,a_t\,\text{N}_2$$

with $a_t = n + m/4$. The free oxygen is found from the oxygen balance, and equals $e\,a_t$.

**Deficient air.** With less than the theoretical air, the fuel cannot burn completely. The usual assumption is that all the hydrogen burns (it is the more reactive element) and the carbon divides between CO₂ and CO, with no free oxygen:

$$\text{C}_n\text{H}_m + x\,a_t(\text{O}_2 + 3.76\,\text{N}_2) \rightarrow b_1\,\text{CO}_2 + b_2\,\text{CO} + \frac{m}{2}\,\text{H}_2\text{O} + 3.76\,x\,a_t\,\text{N}_2, \quad x < 1$$

with $b_1 + b_2 = n$ from carbon and $2b_1 + b_2 + m/2 = 2x\,a_t$ from oxygen.

**Fuel mixtures.** A gaseous fuel given by its volumetric analysis is balanced **per mole of mixture**: each component contributes its mole fraction times its atoms (Worked Example 4).

### 5.2 Classification of combustion reactions and the equivalence ratio

*(Capote & Mandawe p. 262)*

| Reaction | Air supplied | Mixture | Products besides CO₂, H₂O and N₂ |
|---|---|---|---|
| Stoichiometric (chemically correct) | Equal to the theoretical air | Correct | None |
| With greater than theoretical air | Excess air | Fuel-lean | Free O₂ |
| With less than theoretical air | Deficient air | Fuel-rich | CO (and H₂, unburned fuel) |

> [!info] Equivalence ratio
> The ratio of the theoretical to the actual air-fuel ratio, for a given mass of air; equivalently, the actual fuel-air ratio divided by the stoichiometric fuel-air ratio *(Capote & Mandawe p. 262)*.
>
> Formula: $\phi = \dfrac{(A/F)_t}{(A/F)_a}$; $\phi = 1$ stoichiometric, $\phi < 1$ fuel-lean, $\phi > 1$ fuel-rich
>
> Units: dimensionless. Its inverse, $\lambda = 1/\phi = (A/F)_a/(A/F)_t$, is the fraction of theoretical air (the excess air ratio).
>
> Example: 20 % excess air: $\lambda = 1.20$, $\phi = 1/1.20 = 0.833$.

The terms describe different practice in different machines. Boilers and furnaces run slightly lean ($\phi$ about 0.8 to 0.95); gas turbines very lean ($\phi$ about 0.25 to 0.35, 300 to 400 % theoretical air), to hold the turbine inlet temperature down ([[Gas Turbine Power Plants]]); diesel engines lean overall; spark-ignition engines near $\phi = 1$, and slightly rich at full power.

> [!example] Worked Example 2. Octane with theoretical air (Capote & Mandawe sample problem)
> Liquid octane, $\text{C}_8\text{H}_{18}$, is burned with the ideal proportion of air. Calculate (a) the ideal air-fuel ratio by weight *(Capote & Mandawe p. 259)*, (b) the composition of the products by volume, wet and dry, and (c) the dew point of the products at 101.325 kPa.
>
> **(a) Material balance**
>
> $\text{C}_8\text{H}_{18} + a\,\text{O}_2 + 3.76a\,\text{N}_2 \rightarrow b\,\text{CO}_2 + c\,\text{H}_2\text{O} + 3.76a\,\text{N}_2$
>
> C: $1(8) = b$, so $b = 8$
>
> H: $1(18) = 2c$, so $c = 9$
>
> O: $2a = 2b + c = 16 + 9$, so $a = 12.5$
>
> N: $3.76a = (3.76)(12.5) = 47$
>
> $\text{C}_8\text{H}_{18} + 12.5\,\text{O}_2 + 47\,\text{N}_2 \rightarrow 8\,\text{CO}_2 + 9\,\text{H}_2\text{O} + 47\,\text{N}_2$
>
> $\left(\dfrac{A}{F}\right)_t = \dfrac{12.5(32) + 47(28)}{1[8(12) + 18(1)]} = \dfrac{400 + 1316}{114}$
>
> $\left(\dfrac{A}{F}\right)_t = 15.05\ \text{kg air/kg fuel}$
>
> **(b) Products**, per kmol of fuel: $8 + 9 + 47 = 64\ \text{kmol}$
>
> Wet: $y_{\text{CO}_2} = 8/64 = 12.50\ \%$; $y_{\text{H}_2\text{O}} = 9/64 = 14.06\ \%$; $y_{\text{N}_2} = 47/64 = 73.44\ \%$
>
> Dry (55 kmol): $\text{CO}_2 = 8/55 = 14.55\ \%$; $\text{N}_2 = 47/55 = 85.45\ \%$
>
> **(c) Dew point**
>
> $P_v = y_{\text{H}_2\text{O}}P = (0.14063)(101.325) = 14.25\ \text{kPa}$
>
> From Table A-5:
>
> | $P$ (kPa) | $T_{\text{sat}}$ (°C) |
> |---|---|
> | 10 | 45.81 |
> | **14.25** | **52.74** |
> | 15 | 53.97 |
>
> $f = \dfrac{14.25 - 10}{15 - 10} = 0.850$
>
> $T_{dp} = 45.81 + (0.850)(53.97 - 45.81) = 52.74\ \text{°C}$
>
> > [!success] Answer
> > (a) $(A/F)_t = 15.05\ \text{kg/kg}$; (b) wet: CO₂ 12.50 %, H₂O 14.06 %, N₂ 73.44 %; dry: CO₂ 14.55 %, N₂ 85.45 %; (c) $T_{dp} = 52.7\ \text{°C}$.
>
> With the molar mass of air, $(A/F)_t = (12.5)(4.76)(28.97)/114.23 = 15.09$. The saturation curve is not linear, and the exact dew point from the steam tables is 52.9 °C; the linear interpolation is close enough for board answers. The 14.55 % CO₂ is the highest CO₂ reading an Orsat analysis of octane products can show (Section 7.2).

> [!example] Worked Example 3. Fuel oil with 20 % excess air (Capote & Mandawe sample problem)
> A typical industrial fuel oil, $\text{C}_{16}\text{H}_{32}$, is burned with 20 % excess air. Calculate (a) the actual air-fuel ratio by weight *(Capote & Mandawe pp. 259 to 260)*, (b) the equivalence ratio, (c) the Orsat analysis of the flue gas, and (d) its dew point at 101.325 kPa.
>
> **(a) Theoretical reaction**
>
> C: $b = 16$; H: $2c = 32$, $c = 16$; O: $2a = 2(16) + 16$, $a = 24$
>
> $\text{C}_{16}\text{H}_{32} + 24\,\text{O}_2 + 90.24\,\text{N}_2 \rightarrow 16\,\text{CO}_2 + 16\,\text{H}_2\text{O} + 90.24\,\text{N}_2$
>
> **Actual reaction with 20 % excess air**
>
> $\text{C}_{16}\text{H}_{32} + 1.20(24\,\text{O}_2 + 90.24\,\text{N}_2) \rightarrow 16\,\text{CO}_2 + 16\,\text{H}_2\text{O} + d\,\text{O}_2 + 1.20(90.24)\,\text{N}_2$
>
> O: $2(1.20)(24) = 2(16) + 16 + 2d$
>
> $57.6 = 48 + 2d$, so $d = 4.8$
>
> $\text{C}_{16}\text{H}_{32} + 28.8\,\text{O}_2 + 108.29\,\text{N}_2 \rightarrow 16\,\text{CO}_2 + 16\,\text{H}_2\text{O} + 4.8\,\text{O}_2 + 108.29\,\text{N}_2$
>
> $\left(\dfrac{A}{F}\right)_a = \dfrac{28.8(32) + 108.29(28)}{16(12) + 32(1)} = \dfrac{921.6 + 3032.1}{224}$
>
> $\left(\dfrac{A}{F}\right)_a = 17.65\ \text{kg air/kg fuel}$
>
> **(b) Equivalence ratio**
>
> $\left(\dfrac{A}{F}\right)_t = \dfrac{24(32) + 90.24(28)}{224} = \dfrac{3294.7}{224} = 14.71\ \text{kg/kg}$
>
> $\phi = \dfrac{(A/F)_t}{(A/F)_a} = \dfrac{14.71}{17.65} = 0.833$
>
> **(c) Orsat (dry) analysis**: dry products $16 + 4.8 + 108.29 = 129.09\ \text{kmol}$
>
> $\text{CO}_2 = \dfrac{16}{129.09} = 12.39\ \%$; $\ \text{O}_2 = \dfrac{4.8}{129.09} = 3.72\ \%$; $\ \text{N}_2 = \dfrac{108.29}{129.09} = 83.89\ \%$
>
> **(d) Dew point**: wet products $129.09 + 16 = 145.09\ \text{kmol}$
>
> $P_v = \dfrac{16}{145.09}(101.325) = 11.17\ \text{kPa}$
>
> $f = \dfrac{11.17 - 10}{15 - 10} = 0.235$
>
> $T_{dp} = 45.81 + (0.235)(53.97 - 45.81) = 47.7\ \text{°C}$
>
> > [!success] Answer
> > (a) $(A/F)_a = 17.65\ \text{kg/kg}$; (b) $\phi = 0.833$; (c) CO₂ 12.39 %, O₂ 3.72 %, N₂ 83.89 %; (d) $T_{dp} = 47.7\ \text{°C}$.
>
> The excess air dilutes the water vapour, so the dew point falls from about 51 °C at theoretical air to 47.7 °C. The shortcut $(A/F)_a = 1.20(A/F)_t = 1.20(14.71) = 17.65$ gives the same result without writing the actual equation, but the equation is needed for the flue gas analysis.

> [!example] Worked Example 4. Natural gas with 25 % excess air (Capote & Mandawe sample problem)
> A furnace burns natural gas with the volumetric analysis: methane 85 %, ethane 12 %, propane 3 %. The gas flow is 0.50 m³/s, and 25 % excess air is required for complete combustion. Combustion air is supplied at 25 °C and 1 atm. Find (a) the molal air-fuel ratio and (b) the volume flow of the flue gas in m³/s *(Capote & Mandawe pp. 260 to 261)*. Also find (c) the air-fuel ratio by mass and (d) the dew point of the flue gas.
>
> **(a) Theoretical reaction per mole of fuel**
>
> $[0.85\,\text{CH}_4 + 0.12\,\text{C}_2\text{H}_6 + 0.03\,\text{C}_3\text{H}_8] + a\,\text{O}_2 + 3.76a\,\text{N}_2 \rightarrow b\,\text{CO}_2 + c\,\text{H}_2\text{O} + 3.76a\,\text{N}_2$
>
> C: $b = 0.85(1) + 0.12(2) + 0.03(3) = 1.18$[^ng-b]
>
> H: $2c = 0.85(4) + 0.12(6) + 0.03(8) = 4.36$, so $c = 2.18$
>
> O: $2a = 2(1.18) + 2.18 = 4.54$, so $a = 2.27$
>
> **Actual reaction with 125 % theoretical air**
>
> $[\ldots] + 1.25(2.27\,\text{O}_2 + 8.535\,\text{N}_2) \rightarrow 1.18\,\text{CO}_2 + 2.18\,\text{H}_2\text{O} + d\,\text{O}_2 + 1.25(8.535)\,\text{N}_2$
>
> O: $2(1.25)(2.27) = 2(1.18) + 2.18 + 2d$, so $d = 0.5675$
>
> $[\ldots] + 2.8375\,\text{O}_2 + 10.669\,\text{N}_2 \rightarrow 1.18\,\text{CO}_2 + 2.18\,\text{H}_2\text{O} + 0.5675\,\text{O}_2 + 10.669\,\text{N}_2$
>
> $\left(\dfrac{A}{F}\right)_{\text{molal}} = \dfrac{2.8375 + 10.669}{0.85 + 0.12 + 0.03} = 13.51\ \dfrac{\text{mol air}}{\text{mol fuel}}$
>
> **(b) Flue gas volume.** At the same temperature and pressure, moles are proportional to volumes:
>
> $\dfrac{\text{mol flue gas}}{\text{mol fuel}} = 1.18 + 2.18 + 0.5675 + 10.669 = 14.60\ \dfrac{\text{m}^3\ \text{flue gas}}{\text{m}^3\ \text{fuel}}$
>
> $Q_{\text{flue gas}} = (14.60)(0.50\ \text{m}^3/\text{s}) = 7.30\ \text{m}^3/\text{s}$[^ng-volume]
>
> **(c) Mass air-fuel ratio**
>
> $M_{\text{fuel}} = 0.85(16.043) + 0.12(30.070) + 0.03(44.097) = 18.568\ \text{kg/kmol}$
>
> $\left(\dfrac{A}{F}\right)_a = \dfrac{(13.506)(28.97)}{18.568} = 21.07\ \text{kg air/kg fuel}$
>
> **(d) Dew point**
>
> $P_v = \dfrac{2.18}{14.60}(101.325) = 15.13\ \text{kPa}$
>
> Between 15 kPa (53.97 °C) and 20 kPa (60.06 °C): $f = \dfrac{15.13 - 15}{20 - 15} = 0.027$
>
> $T_{dp} = 53.97 + (0.027)(60.06 - 53.97) = 54.1\ \text{°C}$
>
> > [!success] Answer
> > (a) 13.51 mol air/mol fuel; (b) 7.30 m³/s of flue gas at 25 °C and 1 atm (11.58 m³/s at 200 °C); (c) 21.07 kg air/kg fuel; (d) $T_{dp} = 54.1\ \text{°C}$.
>
> The heating value of this gas is worked out in [[Fuels and Their Properties]], Worked Example 8. Natural gas, with four hydrogen atoms for every carbon in methane, gives the highest water content and the highest dew point of the common fuels.

> [!tip] Quick facts (ALCO hydrocarbon and gas fuel items)
> - **Theoretical air of a pure hydrocarbon by mass.** $\text{C}_2\text{H}_6$: $3.5(32 + 3.76 \times 28)/30 = 16.02$ kg/kg, so 320.3 kg for 20 kg *(ALCO No. 27, p. 89)*; with $M_{air} = 28.97$ the figure is 16.09 and 321.8 kg. The book uses 32 and 28 for O₂ and N₂.
> - **Theoretical air by mole.** $\text{C}_{14}\text{H}_{30}$: $21.5 \times 4.76 = 102.34$ kmol air per kmol fuel; with 15 % excess, 117.69 *(No. 1, p. 72)*. By mass with 20 % excess: 14.91 with 32/28 and 14.97 with 28.97, so 17.89 or 17.97 kg/kg *(No. 16, p. 82; choice A is 17.89)*.
> - **Volume, mole and mass ratios of a gas fuel.** The fuel mixture H₂ 14 %, CH₄ 3 %, CO 27 %, O₂ 0.6 %, CO₂ 4.5 %, N₂ 50.9 %: oxygen needed $0.07 + 0.06 + 0.135 = 0.265$ kmol per kmol, less the 0.006 already in the fuel, so 0.259; air $0.259 \times 4.76 = 1.233$ kmol per kmol, which is also 1.233 m³ per m³ at the same temperature and pressure *(No. 25, p. 88)*.
> - **Oxygen to burn liquid fuel.** $\text{C}_4\text{H}_{10}$ needs $6.5 \times 32/58 = 3.586$ kg of O₂ per kg, so 3586 kg for 1000 kg (rocket: pure oxygen, no nitrogen, *No. 31, pp. 92 to 93*).

---

## 6. Excess air

**Why it is needed.** No burner or grate brings every molecule of fuel into contact with its oxygen at the right moment. Without excess air, some of the fuel would find no oxygen and leave unburned; the excess air is the price paid for imperfect mixing, and **the better the mixing, the less excess air is needed**. Gaseous fuels, which mix at the molecular level, need the least; solid fuels on a grate, the most.

**Typical excess air** in good practice (the values vary with the equipment and its condition):

| Fuel and firing method | Excess air (%) |
|---|---|
| Natural gas | 5 to 10 |
| Fuel oil, register-type burners | 10 to 20 |
| Pulverized coal | 15 to 25 |
| Fluidized bed | 15 to 25 |
| Coal on chain or travelling grate stokers | 25 to 50 |
| Coal on spreader stokers | 30 to 60 |
| Wood, bagasse | 25 to 35 |

> [!info] Percent theoretical air
> The air supplied as a percentage of the theoretical air.
>
> Formula: $\%\,\text{theoretical air} = 100 + \%\,\text{excess air} = 100\lambda$
>
> Example: 25 % excess air is 125 % theoretical air; 90 % theoretical air is 10 % deficient air.

**What too little and too much air do**

| Too little air | Too much air |
|---|---|
| CO, soot and unburned carbon: a direct loss of heat | Larger mass of flue gas carrying heat up the stack: the dry flue gas loss rises |
| Smoke | Lower flame and furnace temperatures; less heat transferred by radiation |
| Combustible gas may collect in the furnace and gas passes and ignite explosively | More fan power for both FD and ID fans |
| Reducing atmosphere lowers the ash fusion temperature: slagging and clinker | Free oxygen at high temperature favours NOx and SO₃ formation |

![[5.2-05-losses-vs-excess-air-schematic.png|600]]
*Schematic of the two losses that excess air trades against each other: the dry flue gas loss rises steadily with excess air, the incomplete-combustion loss falls steeply; their sum has a minimum at the optimum excess air, which depends on the fuel and the firing equipment.*

**The optimum.** The plant runs at the smallest excess air that still gives complete combustion. It is set by trimming the air until CO begins to appear in the flue gas and then adding a small margin, and it is held by **O₂ trim control**, which adjusts the air dampers or fan speed from a continuous oxygen analyzer in the flue. The size of the dry flue gas loss is computed in the boiler heat balance ([[Steam Generators (Boilers)]], loss $L_1$).

---
## 7. Flue gas analysis

### 7.1 The Orsat apparatus

The gaseous products of combustion are analyzed with a gas analyzer known as the **Orsat apparatus**. The products contain CO₂, SO₂, N₂, O₂, CO and water vapour; the Orsat reports the **dry** flue gas by volume *(Capote & Mandawe p. 257)*:

$$\text{CO}_2 + \text{CO} + \text{O}_2 + \text{N}_2 = 100\ \%$$

![[5.2-01-orsat-apparatus.png|650]]
*Orsat apparatus: a 100 mL measuring burette in a water jacket, a leveling bottle, and three absorption pipettes on a common manifold, each packed with glass tubes wetted by its reagent.*

**Procedure.**

1. The sampling line is purged, and 100 mL of flue gas is drawn into the burette by lowering the leveling bottle. The sample is cooled to room temperature over water, so **the water vapour condenses and the analysis is on a dry basis**.
2. The gas is passed back and forth into **pipette 1 (potassium hydroxide solution)**, which absorbs the CO₂ (and the SO₂ with it). The loss in volume, read on the burette at atmospheric pressure, is the percentage of CO₂.
3. The same gas is passed into **pipette 2 (alkaline pyrogallol)**, which absorbs O₂.
4. It is then passed into **pipette 3 (cuprous chloride solution)**, which absorbs CO.
5. The remainder is taken as **nitrogen, by difference**.

**The order of absorption is fixed.** Pyrogallol also absorbs CO₂, and cuprous chloride also absorbs O₂; each reagent must therefore come after the gases it would otherwise take up have been removed. Because the KOH takes the SO₂ along with the CO₂, **the Orsat CO₂ reading includes the SO₂**, which is why the sulfur of the fuel is added to its carbon in the carbon balance (Section 7.4).

**Modern analyzers.** Power plants now measure the flue gas continuously: zirconia probes read the O₂ in the duct, and infrared analyzers read CO₂, CO, SO₂ and NOx in a continuous emission monitoring system (CEMS). They report on a dry or a wet basis, and the basis must be checked before their readings are used in the formulas below, all of which assume a dry analysis.

### 7.2 What the analysis shows

For a given fuel, the dry flue gas composition is fixed by the excess air alone, as long as combustion is complete. With theoretical air there is no O₂ and the CO₂ is at its maximum; as the excess air rises, the added air dilutes the CO₂ and brings in O₂.

![[5.2-02-flue-gas-composition-vs-excess-air.png|650]]
*Dry flue gas composition against excess air, computed for the coal of Worked Example 1 and the natural gas of Worked Example 4, complete combustion. At 17 % excess air the coal gives 15.8 % CO₂ and 3.1 % O₂, the readings of the boiler test of Worked Example 5.*

> [!info] Maximum CO₂ (theoretical CO₂)
> The percentage of CO₂ in the dry flue gas when the fuel burns completely with exactly the theoretical air. It is a property of the fuel: about 18 to 19 % for coal, 15 to 16 % for fuel oil, 12 % for natural gas.
>
> Formula: $(\text{CO}_2)_t = \dfrac{\text{kmol C}}{\text{kmol C} + \text{kmol N}_2\ \text{with the theoretical air}} \times 100$
>
> Example: octane, $(\text{CO}_2)_t = 8/(8 + 47) = 14.55\ \%$ (Worked Example 2).

**Reading the analysis.** A high CO₂ with little O₂ means little excess air; a low CO₂ with much O₂ means too much air or air leaking into the gas passes; **CO means incomplete combustion**, whatever the O₂ reading, and is corrected by better mixing before more air.

### 7.3 Excess air and actual air from the flue gas analysis

Three relations give the air supply from a dry analysis. All assume that the nitrogen in the flue gas came from the air (the fuel nitrogen being small).

**1. From the oxygen.** For every 100 kmol of dry flue gas, the air supplied brought $\text{N}_2/0.79$ kmol of air, containing $\dfrac{21}{79}\text{N}_2 = 0.266\,\text{N}_2$ kmol of O₂ (0.264 with 20.9 % oxygen). The free oxygen that is truly excess is the measured O₂ less the half mole that each mole of CO would still need, $\text{O}_2 - \text{CO}/2$. The theoretical oxygen is the supplied oxygen less the excess, so:

$$\%\,\text{excess air} = \frac{\text{O}_2 - \text{CO}/2}{0.264\,\text{N}_2 - (\text{O}_2 - \text{CO}/2)} \times 100$$

**2. From the CO₂.** If the theoretical dry gas contains $(\text{CO}_2)_t$ percent CO₂ and the actual dry gas $(\text{CO}_2)_a$ percent, the difference is the excess air added to the dry gas; working through the dilution gives:

$$\%\,\text{excess air} = \frac{7900\,[(\text{CO}_2)_t - (\text{CO}_2)_a]}{(\text{CO}_2)_a\,[100 - (\text{CO}_2)_t]}$$

This is the relation used in the indirect boiler efficiency method of [[Steam Generators (Boilers)]], Worked Example 6. It needs $(\text{CO}_2)_t$, and so the fuel analysis.

**3. Actual air-fuel ratio, by carbon and nitrogen balances** *(Capote & Mandawe p. 257)*:

> [!info] Actual air from the Orsat analysis
> Formula: $\left(\dfrac{A}{F}\right)_a = W_{aa} = \dfrac{1}{32.72}\left(\dfrac{C \times \text{N}_2}{\text{CO}_2 + \text{CO}}\right)\ \dfrac{\text{kg air}}{\text{kg fuel}}$, with $C$ in percent by mass[^aa-units]
>
> Equivalently, with $C$ in kg per kg of fuel: $W_{aa} = 3.056\,\dfrac{C \times \text{N}_2}{\text{CO}_2 + \text{CO}}$
>
> Units: N₂, CO₂ and CO as percentages by volume from the Orsat analysis.
>
> Example: $C = 76.4\ \%$, $\text{N}_2 = 81.11$, $\text{CO}_2 + \text{CO} = 15.79$: $W_{aa} = (76.4)(81.11)/[(32.72)(15.79)] = 11.99\ \text{kg/kg}$.

**Derivation.** Every kmol of carbon burned appears as one kmol of CO₂ or CO. Per kg of fuel, the carbon is $C/12$ kmol, so the dry flue gas is $\dfrac{C/12}{(\text{CO}_2 + \text{CO})/100}$ kmol, of which the fraction $\text{N}_2/100$ is nitrogen. That nitrogen came with $1/0.79$ times as many kmol of air, of molar mass 28.97:

$$W_{aa} = \frac{C}{12}\cdot\frac{\text{N}_2}{\text{CO}_2 + \text{CO}}\cdot\frac{28.97}{0.79} = 3.056\,\frac{C\,\text{N}_2}{\text{CO}_2 + \text{CO}}$$

Strictly, $C$ is the carbon **actually burned**, the carbon of the fuel less the carbon lost in the ash pit refuse; the fuel nitrogen should be deducted from the flue gas nitrogen; and the sulfur burned appears in the CO₂ reading. The refinements are applied in [[Steam Generators (Boilers)]], Worked Example 7.

> [!example] Worked Example 5. Actual air and excess air from a boiler test
> In the boiler test of [[Steam Generators (Boilers)]], Worked Example 7, the coal of Worked Example 1 ($W_{ta} = 10.287\ \text{kg/kg}$) gave the dry flue gas analysis CO₂ 15.76 %, CO 0.03 %, O₂ 3.13 %, N₂ 81.11 %. Find (a) the actual air-fuel ratio, and the excess air (b) from the air-fuel ratios, (c) from the oxygen, and (d) from the CO₂.
>
> **(a) Actual air-fuel ratio**, with the carbon of the ultimate analysis, 76.4 %:
>
> $W_{aa} = \dfrac{1}{32.72}\left(\dfrac{C \times \text{N}_2}{\text{CO}_2 + \text{CO}}\right) = \dfrac{1}{32.72}\left(\dfrac{(76.4)(81.11)}{15.76 + 0.03}\right)$
>
> $W_{aa} = \dfrac{392.45}{32.72} = 11.994\ \text{kg air/kg coal}$
>
> With the carbon actually burned, 75.0 % (the refuse carried 1.40 % of carbon per kg of coal): $W_{aa} = (75.0)(81.11)/[(32.72)(15.79)] = 11.774\ \text{kg/kg}$
>
> **(b) From the air-fuel ratios**
>
> $\%\,\text{EA} = \dfrac{W_{aa} - W_{ta}}{W_{ta}} \times 100 = \dfrac{11.994 - 10.287}{10.287} \times 100$
>
> $\%\,\text{EA} = 16.6\ \%$
>
> **(c) From the oxygen**
>
> $\text{O}_2 - \dfrac{\text{CO}}{2} = 3.13 - 0.015 = 3.115$
>
> $0.264\,\text{N}_2 = (0.264)(81.11) = 21.413$
>
> $\%\,\text{EA} = \dfrac{3.115}{21.413 - 3.115} \times 100 = \dfrac{3.115}{18.298} \times 100$
>
> $\%\,\text{EA} = 17.0\ \%$
>
> **(d) From the CO₂.** Maximum CO₂ for this coal, per kg, with the Orsat counting SO₂ as CO₂:
>
> $n_{\text{C}} + n_{\text{S}} = \dfrac{0.764}{12} + \dfrac{0.014}{32} = 0.06367 + 0.00044 = 0.06410\ \text{kmol}$
>
> $n_{\text{O}_2,t} = \dfrac{C}{12} + \dfrac{S}{32} + \dfrac{H}{4} - \dfrac{O}{32} = 0.06367 + 0.00044 + 0.01125 - 0.00081 = 0.07454\ \text{kmol}$
>
> $n_{\text{N}_2} = 3.76\,n_{\text{O}_2,t} + \dfrac{N}{28} = (3.76)(0.07454) + \dfrac{0.013}{28} = 0.28074\ \text{kmol}$
>
> $(\text{CO}_2)_t = \dfrac{0.06410}{0.06410 + 0.28074} \times 100 = 18.59\ \%$
>
> $\%\,\text{EA} = \dfrac{7900\,(18.59 - 15.76)}{15.76\,(100 - 18.59)} = \dfrac{22{,}357}{1283.0}$
>
> $\%\,\text{EA} = 17.4\ \%$
>
> > [!success] Answer
> > (a) $W_{aa} = 11.99\ \text{kg/kg}$ (11.77 kg/kg on the carbon burned); excess air (b) 16.6 %, (c) 17.0 %, (d) 17.4 %.
>
> The three methods agree within one percentage point; the differences come from the fuel nitrogen, the sulfur and the carbon in the refuse, which each method treats differently. The oxygen method needs nothing but the flue gas analysis, which is why an O₂ analyzer is the standard instrument for combustion control.

### 7.4 Mass of flue gas

> [!info] Mass of flue gas
> The mass of gaseous products is the mass of air plus the mass of fuel *(Capote & Mandawe p. 258)*:
>
> Formula: $W_{fg} = W_a + W_f\ \ \text{kg/h}$[^wfg-ash]; per kg of fuel, wet: $w_{fg} = W_{aa} + 1 - A$
>
> Dry flue gas per kg of fuel: $W_{dg} = W_{aa} + 1 - (9H + M + A)$[^dry-gas]
>
> Units: kg per hour, or kg per kg of fuel with $H$, $M$, $A$ as mass fractions.
>
> Example: Capote & Mandawe's form is $W_{dg} = W_{aa} + 1 - (\text{SO}_2 + \text{H}_2\text{O} + \text{ash loss})$, with $\text{SO}_2 = 2\,\%S/100$, $\text{H}_2\text{O} = 9\,\%H/100$ and ash loss $= \%\text{Ash}/100$.

The dry flue gas is also found directly from the Orsat analysis by a **carbon balance**. Per 100 kmol of dry gas, the mass of gas is $44\,\text{CO}_2 + 32\,\text{O}_2 + 28(\text{N}_2 + \text{CO})$ and the carbon in it is $12(\text{CO}_2 + \text{CO})$; dividing, and multiplying by the carbon burned per kg of fuel:

$$W_{dg} = \frac{11\,\text{CO}_2 + 8\,\text{O}_2 + 7\,(\text{N}_2 + \text{CO})}{3\,(\text{CO}_2 + \text{CO})}\left(C_b + \frac{S}{2.67}\right)$$

The term $S/2.67$ converts the sulfur into the mass of carbon that would give the same number of moles ($32/12 = 2.67$), because the SO₂ is read with the CO₂. This is the form used in the boiler heat balance, where the dry flue gas loss is $W_{dg}\,c_p\,(t_g - t_a)$ ([[Steam Generators (Boilers)]], Worked Example 7).

> [!example] Worked Example 6. Mass of flue gas
> For the boiler test of Worked Example 5 ($W_{aa} = 11.994\ \text{kg/kg}$, all carbon taken as burned), with the coal analysis H 4.5 %, S 1.4 %, ash 10.1 %, moisture 3.7 % and a coal rate of 8985 kg/h, find (a) the wet flue gas per kg of coal and per hour, (b) the dry flue gas per kg of coal by the mass balance and (c) by the carbon balance, and (d) the molar mass and gas constant of the dry flue gas.
>
> **(a) Wet flue gas**
>
> $w_{fg} = W_{aa} + 1 - A = 11.994 + 1 - 0.101 = 12.893\ \text{kg/kg coal}$
>
> $\dot W_{fg} = (12.893)(8985\ \text{kg/h}) = 115{,}846\ \text{kg/h} = 32.18\ \text{kg/s}$
>
> **(b) Dry flue gas, mass balance**
>
> $9H + M + A = (9)(0.045) + 0.037 + 0.101 = 0.543$
>
> $W_{dg} = 11.994 + 1 - 0.543 = 12.451\ \text{kg/kg coal}$
>
> (Capote & Mandawe's form: $11.994 + 1 - (0.028 + 0.405 + 0.101) = 12.460\ \text{kg/kg}$)
>
> **(c) Dry flue gas, carbon balance**
>
> $\dfrac{11\,\text{CO}_2 + 8\,\text{O}_2 + 7(\text{N}_2 + \text{CO})}{3(\text{CO}_2 + \text{CO})} = \dfrac{(11)(15.76) + (8)(3.13) + (7)(81.11 + 0.03)}{(3)(15.76 + 0.03)} = \dfrac{766.38}{47.37} = 16.179$
>
> $C_b + \dfrac{S}{2.67} = 0.764 + \dfrac{0.014}{2.67} = 0.7692$
>
> $W_{dg} = (16.179)(0.7692) = 12.445\ \text{kg/kg coal}$
>
> **(d) Molar mass and gas constant**, from the volumetric analysis:
>
> | Gas | % by volume | $M$ | Product | % by mass |
> |---|---|---|---|---|
> | CO₂ | 15.76 | 44 | 693.44 | 22.62 |
> | CO | 0.03 | 28 | 0.84 | 0.03 |
> | O₂ | 3.13 | 32 | 100.16 | 3.27 |
> | N₂ | 81.11 | 28 | 2271.08 | 74.08 |
> | Total | 100.03[^orsat-sum] | | 3065.52 | 100.00 |
>
> $M_{dg} = \dfrac{3065.52}{100.03} = 30.65\ \text{kg/kmol}$
>
> $R_{dg} = \dfrac{R_u}{M_{dg}} = \dfrac{8.314}{30.65} = 0.2713\ \text{kJ/kg·K}$
>
> > [!success] Answer
> > (a) 12.89 kg/kg coal, 115,846 kg/h (32.18 kg/s); (b) 12.45 kg/kg; (c) 12.45 kg/kg; (d) $M = 30.65\ \text{kg/kmol}$, $R = 0.271\ \text{kJ/kg·K}$.
>
> The mass balance and the carbon balance agree to 0.05 %, which confirms the Orsat readings. The same test in [[Steam Generators (Boilers)]] gives 12.22 kg/kg, because there the carbon lost in the refuse is deducted. The flue gas constant, 0.271 kJ/kg·K against 0.287 for air, is the gas constant used for the chimney gas in [[Draft Systems and Chimneys]].

### 7.5 Fuel composition from the flue gas analysis

When a hydrocarbon fuel of unknown composition is burned and its dry products are analyzed, the balances run backwards. Per 100 kmol of dry products:

1. **Nitrogen** gives the air: $a = \text{N}_2/3.76$.
2. **Carbon** gives the fuel carbon: $x = \text{CO}_2 + \text{CO}$.
3. **Oxygen** gives the water formed, which the Orsat does not see: $w = 2a - (2\,\text{CO}_2 + \text{CO} + 2\,\text{O}_2)$.
4. **Hydrogen** in the fuel is $y = 2w$.

> [!example] Worked Example 7. Fuel and air from an Orsat analysis
> A liquid hydrocarbon fuel $\text{C}_x\text{H}_y$ is burned in air. The Orsat analysis of the products is CO₂ 11.85 %, CO 0.62 %, O₂ 3.24 %, N₂ 84.29 %. Find (a) the fuel's hydrogen-carbon ratio and a likely formula, (b) the percent theoretical air, (c) the air-fuel ratio by mass, and (d) the excess air by the oxygen formula.
>
> **Per 100 kmol of dry products**
>
> $\text{C}_x\text{H}_y + a(\text{O}_2 + 3.76\,\text{N}_2) \rightarrow 11.85\,\text{CO}_2 + 0.62\,\text{CO} + 3.24\,\text{O}_2 + 84.29\,\text{N}_2 + w\,\text{H}_2\text{O}$
>
> N: $3.76a = 84.29$, so $a = 22.418$
>
> C: $x = 11.85 + 0.62 = 12.47$
>
> O: $2a = 2(11.85) + 0.62 + 2(3.24) + w$
>
> $44.835 = 23.70 + 0.62 + 6.48 + w$, so $w = 14.035$
>
> H: $y = 2w = 28.07$
>
> **(a) Hydrogen-carbon ratio**
>
> $\dfrac{y}{x} = \dfrac{28.07}{12.47} = 2.251$
>
> For 8 carbon atoms: $(8)(2.251) = 18.0$ hydrogen atoms, so the fuel is octane, $\text{C}_8\text{H}_{18}$.
>
> **(b) Percent theoretical air**
>
> $a_t = x + \dfrac{y}{4} = 12.47 + \dfrac{28.07}{4} = 19.488$
>
> $\%\,\text{theoretical air} = \dfrac{a}{a_t} \times 100 = \dfrac{22.418}{19.488} \times 100 = 115.0\ \%$
>
> **(c) Air-fuel ratio**
>
> $\left(\dfrac{A}{F}\right)_a = \dfrac{32a + 28(3.76a)}{12x + y} = \dfrac{(32)(22.418) + (28)(84.29)}{(12)(12.47) + 28.07}$
>
> $\left(\dfrac{A}{F}\right)_a = \dfrac{717.4 + 2360.1}{149.64 + 28.07} = \dfrac{3077.5}{177.71} = 17.32\ \text{kg air/kg fuel}$
>
> **(d) Excess air from the oxygen**
>
> $\%\,\text{EA} = \dfrac{3.24 - 0.31}{(0.264)(84.29) - (3.24 - 0.31)} \times 100 = \dfrac{2.93}{19.32} \times 100 = 15.2\ \%$
>
> > [!success] Answer
> > (a) $y/x = 2.25$, octane $\text{C}_8\text{H}_{18}$; (b) 115.0 % theoretical air; (c) $(A/F)_a = 17.32\ \text{kg/kg}$; (d) 15.2 % excess air.
>
> Even with 15 % excess air, 5 % of the carbon ($0.62/12.47$) left as CO: excess air does not guarantee complete combustion when the mixing is poor. The check $1.15 \times 15.05 = 17.31$ agrees with (c).

> [!example] ALCO Example C. An unknown fuel from its dry gas
> An unknown fuel gives the Orsat analysis CO₂ 12.5 %, CO 0.3 %, O₂ 3.1 %, N₂ 84.1 %. Find the actual air-fuel ratio in kg of air per kg of fuel *(ALCO, Fuels and Combustion No. 30, pp. 91 to 93)*.
>
> Take 100 kmol of dry gas. The fuel is $\text{C}_a\text{H}_b$; the air brings $c$ kmol of O₂ and $3.76\,c$ of N₂.
>
> **Carbon:** $a = 12.5 + 0.3 = 12.8$
>
> **Nitrogen:** $3.76\,c = 84.1 \Rightarrow c = 22.37\ \text{kmol O}_2$
>
> **Oxygen balance** (O₂ supplied = O₂ in CO₂ + in CO + free O₂ + in H₂O, with the water not seen by the Orsat):
>
> $22.37 = 12.5 + \dfrac{0.3}{2} + 3.1 + \dfrac{n_{\text{H}_2\text{O}}}{2} \Rightarrow n_{\text{H}_2\text{O}} = 13.23\ \text{kmol}$
>
> **Hydrogen:** $b = 2\,n_{\text{H}_2\text{O}} = 26.47$, so the fuel is about $\text{C}_{12.8}\text{H}_{26.5}$, close to $\text{C}_n\text{H}_{2n}$.
>
> **Air-fuel ratio:**
>
> $\dfrac{A}{F} = \dfrac{(22.37 + 84.1)(28.97)}{(12)(12.8) + 26.47} = \dfrac{3084.5}{180.07} = 17.13\ \text{kg/kg}$
>
> **Excess air.** The fuel needs $a + b/4 = 12.8 + 6.62 = 19.42$ kmol of O₂ for complete combustion, so excess $= 22.37/19.42 - 1 = 15.2\ \%$. The oxygen formula of §7.3 gives $(3.1 - 0.15)/(0.264 \times 84.1 - 2.95) = 15.3\ \%$.
>
> > [!success] Answer
> > $A/F = 17.13\ \text{kg air/kg fuel}$ (the book's 17.13, choice A); excess air about 15.2 %.
>
> The route is: carbon from the carbon dioxide and monoxide, oxygen from the nitrogen, water from the oxygen balance. The check that the unknown fuel is a sensible hydrocarbon ($H/C = 2.07$) is the last step.

> [!warning] A data check: ALCO No. 29 does not close
> *(ALCO, Fuels and Combustion No. 29, pp. 90 to 91, ME Board.)* $\text{C}_{12}\text{H}_{26}$ gives Orsat CO₂ 12.8 %, O₂ 3.5 %, CO 0.2 %, N₂ 83.5 %; find the excess air. The book finds 20.5 kmol of O₂ per kmol of fuel, $A/F = 16.5$ against a theoretical 14.93, and **10.52 %** (choice C).
> - Unrounded, the same ratio is $20.50/18.5 - 1 = 10.8\ \%$ (A/F 16.55 against 14.94); the book rounds 16.55 to 16.5 and gets 10.52 %.
> - The oxygen formula of §7.3 on the same Orsat gives $(3.5 - 0.1)/(0.264 \times 83.5 - 3.4) = 18.2\ \%$.
> - The oxygen balance says the water formed is only 10.7 kmol per kmol of fuel, not 13 as $\text{C}_{12}\text{H}_{26}$ requires, so the analysis and the fuel formula are inconsistent. With the fuel formula **given**, the board's route (carbon balance, then nitrogen for the air, then the ratio to the theoretical air) is the expected one and the answer is 10.5 %. An Orsat problem whose fuel is **not** given (No. 30) is solved by the oxygen balance above.

> [!tip] Quick facts (ALCO flue gas items)
> - **Mass of flue gas gives the air.** For $\text{C}_{12}\text{H}_{26}$, 20 kg flue gas per kg fuel means 19 kg of air per kg of fuel (flue gas is fuel plus air). Theoretical air is 15.0 kg per kg; $19/15 - 1 = 26.7\ \%$ excess *(ALCO No. 24, p. 87)*.
> - **Wet and dry percentages.** $\text{C}_{12}\text{H}_{26}$ with 50 % excess air: products 138.59 kmol, so CO₂ is $12/138.59 = 8.66\ \%$ of the **wet** gas *(No. 28, pp. 89 to 90)*. The Orsat (dry) CO₂ would be $12/(138.59 - 13) = 9.55\ \%$. Read the question: "the product of combustion" is wet; "Orsat" and "dry exhaust" are dry.
> - **Gravimetric to volumetric.** Dry exhaust CO₂ 21.6 %, O₂ 4.2 %, N₂ 74.2 % by mass: divide by 44, 32, 28 and add 0.032721 kmol/kg, so $M = 30.56$, $R = 8.314/30.56 = 272.1\ \text{J/kg·K}$, specific gravity against air $30.56/28.97 = 1.055$, and $c_p = \sum w_i c_{p,i} = 0.237\ \text{kcal/kg·°C} = 0.992\ \text{kJ/kg·K}$ *(Nos. 20 to 22, pp. 85 to 87)*. Gas constants and specific heats combine by **mass** fraction; the partial pressure and dew point combine by **mole** fraction.
> - **Volumetric to mass.** CO₂ 12 %, O₂ 4 %, N₂ 82 %, CO 2 % by volume: masses 5.28, 1.28, 22.96 and 0.56 sum to 30.08, so CO is 1.86 % by mass (the book rounds to 1.9 %; *No. 32, p. 93*).

---

## 8. Dew point of the products

> [!info] Dew point of the products of combustion
> The saturation temperature corresponding to the partial pressure of the water vapour in the products. Cooled below it, the products begin to condense water.
>
> Formula: $P_v = y_{\text{H}_2\text{O}}\,P = \dfrac{n_{\text{H}_2\text{O}}}{n_{\text{total}}}\,P$; $\quad T_{dp} = T_{\text{sat}}(P_v)$
>
> Units: $P_v$ in kPa; $T_{dp}$ from the saturation (pressure) table.
>
> Example: octane with theoretical air at 1 atm, $T_{dp} = 52.7\ \text{°C}$ (Worked Example 2); fuel oil with 20 % excess air, 47.7 °C (Worked Example 3); natural gas with 25 % excess air, 54.1 °C (Worked Example 4).

> [!example] ALCO Example B. Dew point from three kinds of data
> Find the partial pressure of the water vapour, and the dew point, for (a) $\text{C}_{14}\text{H}_{30}$ burned with 20 % excess air at 0.31 MPa; (b) a flue gas of mass analysis N₂ 71.84 %, CO₂ 20.35 %, O₂ 3.61 %, H₂O 4.20 %, at 101.325 kPa; (c) a fuel gas of volumetric analysis CH₄ 68 % and C₂H₆ 32 % burned with 15 % excess air at 101.325 kPa *(ALCO, Fuels and Combustion Nos. 16 to 19, pp. 82 to 84)*.
>
> **(a) Fuel oil.** $\text{C}_{14}\text{H}_{30} + 21.5\,\text{O}_2 \to 14\,\text{CO}_2 + 15\,\text{H}_2\text{O}$; 20 % excess air gives
>
> $n_{\text{products}} = 14 + 15 + (1.2)(21.5)(3.76) + (0.2)(21.5) = 130.31\ \text{kmol}$
>
> $P_v = \dfrac{15}{130.31}(310) = 35.7\ \text{kPa}$, $T_{dp} = 73.1\ \text{°C}$
>
> **(b) Mass analysis with the water included.** Divide each mass percent by its molar mass:
>
> N₂ $71.84/28 = 2.5657$; CO₂ $20.35/44 = 0.4625$; O₂ $3.61/32 = 0.1128$; H₂O $4.20/18 = 0.2333$ (all in units of 0.01 kmol per 100 kg); total 3.3743
>
> $P_v = \dfrac{0.2333}{3.3743}(101.325) = 7.006\ \text{kPa}$, $T_{dp} = 39\ \text{°C}$
>
> **(c) Fuel gas.** Oxygen needed: $(0.68)(2) + (0.32)(3.5) = 2.48$ kmol per kmol of fuel; water formed: $(0.68)(2) + (0.32)(3) = 2.32$ kmol; CO₂ $(0.68) + (0.32)(2) = 1.32$ kmol.
>
> $n_{\text{products}} = 1.32 + 2.32 + (1.15)(2.48)(3.76) + (0.15)(2.48) = 14.735\ \text{kmol}$
>
> $P_v = \dfrac{2.32}{14.735}(101.325) = 15.95\ \text{kPa}$, $T_{dp} = 55.2\ \text{°C}$
>
> > [!success] Answer
> > (a) 35.7 kPa, 73.1 °C; (b) 7.006 kPa, 39 °C; (c) 15.95 kPa, 55.2 °C.
>
> The dew point rises with the hydrogen in the fuel (15 H₂O per 14 CO₂ in (a) against 0.23 mol of water per mol of dry gas in (b)) and **with the total pressure** (a). The temperatures come from the saturation pressure table, read between rows; the book gives 39 °C for (b) only.

*(ALCO No. 26, pp. 88 to 89 gives the same method for a fuel oil of C 85.3 %, H₂ 14.1 %, S 0.5 %, N₂ 0.1 % with 125 % theoretical air at 170 kPa: 66.89 kmol of products per 100 kg, $P_v = 17.92$ kPa, $T_{dp} \approx 57.7$ °C. The CO₂ and SO₂ are in the total; the N₂ of the fuel is 0.004 kmol.)*

**Acid dew point.** A small part of the SO₂ is oxidized further to SO₃, which combines with water vapour to form sulfuric acid vapour. Sulfuric acid condenses at a temperature far above the water dew point, commonly somewhere between about 110 and 150 °C depending on the SO₃ and moisture content. Metal below this temperature is attacked by the condensed acid. This is why the flue gas of coal- and oil-fired boilers leaves the air preheater at about 130 to 160 °C, and why the cold end of the air preheater and the economizer is protected ([[Steam Power Plant Layout, Circuits and Components]]). Natural gas, with no sulfur, allows lower exit temperatures, down to the point where condensing the water itself is worthwhile, as in condensing boilers that recover part of the latent heat.

---
## 9. Energy of combustion

### 9.1 Enthalpy of formation and heat of reaction

> [!info] Enthalpy of formation
> The enthalpy of a compound at the standard reference state (25 °C, 1 atm) relative to the stable elements it is formed from, which are assigned zero enthalpy at that state. It is the heat released (negative) or absorbed (positive) when one kmol of the compound is formed from its elements.
>
> Formula: $\bar h_f^\circ$ from Çengel Table A-26
>
> Units: kJ/kmol.
>
> Example: $\bar h_f^\circ = -393{,}520\ \text{kJ/kmol}$ for CO₂; forming 1 kmol of CO₂ from carbon and oxygen releases 393,520 kJ.

| Substance | $\bar h_f^\circ$ (kJ/kmol) |
|---|---|
| C(s), H₂, O₂, N₂ | 0 |
| CO | −110,530 |
| CO₂ | −393,520 |
| H₂O (vapour) | −241,820 |
| H₂O (liquid) | −285,830 |
| CH₄ | −74,850 |
| C₂H₆ | −84,680 |
| C₃H₈ | −103,850 |
| C₈H₁₈ (liquid) | −249,950 |

*Çengel Table A-26.*

For a reaction with reactants and products both at 25 °C, the **heat of reaction** (enthalpy of combustion) is:

$$\bar h_R = \sum n_p\,\bar h_{f,p}^\circ - \sum n_r\,\bar h_{f,r}^\circ$$

The heating value is the heat of reaction with its sign changed: the **HHV** when the water in the products is liquid, the **LHV** when it is vapour ([[Fuels and Their Properties]]).

When the products leave at a temperature $T$ other than 25 °C, the energy balance of a steady-flow combustion chamber is:

$$Q = \sum n_p\left(\bar h_f^\circ + \bar h - \bar h^\circ\right)_p - \sum n_r\left(\bar h_f^\circ + \bar h - \bar h^\circ\right)_r$$

where $\bar h - \bar h^\circ$ is the sensible enthalpy of each gas above 298 K, from the ideal-gas tables (Çengel Tables A-18 to A-23).

### 9.2 Adiabatic flame temperature

> [!info] Adiabatic flame temperature
> The temperature the products reach when the fuel burns completely in a combustion chamber with no heat loss and no work: all the heat of reaction goes into heating the products *(Çengel)*.
>
> Formula: $\sum n_p\left(\bar h_f^\circ + \bar h - \bar h^\circ\right)_p = \sum n_r\left(\bar h_f^\circ + \bar h - \bar h^\circ\right)_r$, solved for the product temperature by trial
>
> Units: K.
>
> Example: methane with theoretical air, 2328 K (Worked Example 8).

It is the **highest** temperature the products can reach for the given reactants. It falls with excess air, because the same heat is spread over more gas, and it rises with preheated air. The actual flame is cooler: heat is radiated to the furnace walls, and above about 2000 K part of the CO₂ and H₂O dissociates, absorbing energy; the measured peak temperature of a methane-air flame is about 2200 K.

![[5.2-03-adiabatic-flame-temperature-methane.png|650]]
*Adiabatic flame temperature of methane burned with air, both entering at 25 °C, against percent theoretical air, computed from the ideal-gas tables. A gas turbine combustor runs near 300 to 400 % theoretical air to bring the gas down to a temperature the turbine blades can withstand.*

> [!example] Worked Example 8. Heating value and adiabatic flame temperature of methane
> Methane at 25 °C is burned with theoretical air at 25 °C. (a) Find its higher and lower heating values from the enthalpies of formation. (b) Find the adiabatic flame temperature.
>
> $\text{CH}_4 + 2(\text{O}_2 + 3.76\,\text{N}_2) \rightarrow \text{CO}_2 + 2\,\text{H}_2\text{O} + 7.52\,\text{N}_2$
>
> **(a) Heating values**, per kmol of CH₄ (O₂ and N₂ have zero enthalpy of formation):
>
> Water as vapour: $\bar h_R = (-393{,}520) + 2(-241{,}820) - (-74{,}850) = -802{,}310\ \text{kJ/kmol}$
>
> $\text{LHV} = \dfrac{802{,}310}{16.043} = 50{,}010\ \text{kJ/kg}$
>
> Water as liquid: $\bar h_R = (-393{,}520) + 2(-285{,}830) - (-74{,}850) = -890{,}330\ \text{kJ/kmol}$
>
> $\text{HHV} = \dfrac{890{,}330}{16.043} = 55{,}496\ \text{kJ/kg}$
>
> **(b) Adiabatic flame temperature.** The reactants are at 25 °C, so their sensible enthalpy is zero, and the energy balance becomes:
>
> $\sum n_p(\bar h - \bar h^\circ)_p = -\bar h_R = 802{,}310\ \text{kJ}$
>
> with $\bar h^\circ$ (298 K) = 9,364 for CO₂, 9,904 for H₂O and 8,669 kJ/kmol for N₂ (Tables A-18, A-20, A-23). Trial temperatures:
>
> | $T$ (K) | CO₂: $1(\bar h - 9364)$ | H₂O: $2(\bar h - 9904)$ | N₂: $7.52(\bar h - 8669)$ | Sum (kJ) |
> |---|---|---|---|---|
> | 2300 | $119{,}035 - 9364 = 109{,}671$ | $2(98{,}199 - 9904) = 176{,}590$ | $7.52(75{,}676 - 8669) = 503{,}893$ | 790,154 |
> | 2350 | $122{,}091 - 9364 = 112{,}727$ | $2(100{,}846 - 9904) = 181{,}884$ | $7.52(77{,}496 - 8669) = 517{,}579$ | 812,190 |
>
> $f = \dfrac{802{,}310 - 790{,}154}{812{,}190 - 790{,}154} = \dfrac{12{,}156}{22{,}036} = 0.552$
>
> $T_{ad} = 2300 + (0.552)(50) = 2327.6\ \text{K}$
>
> > [!success] Answer
> > (a) HHV = 55,496 kJ/kg, LHV = 50,010 kJ/kg (Table A-27: 55,530 and 50,050); (b) $T_{ad} = 2328\ \text{K}$ (2054 °C).
>
> The nitrogen, which takes no part in the reaction, absorbs 64 % of the heat. The 290.7 kg of products per kmol of methane have an average specific heat, over 298 to 2328 K, of $802{,}310/[(290.7)(2029.6)] = 1.36\ \text{kJ/kg·K}$; a constant 1.1 kJ/kg·K, typical of flue gas near the stack, would put the flame about 480 K too hot, because the specific heats of CO₂ and H₂O rise strongly with temperature.

---

## 10. Combustion equipment

The furnace equipment is chosen for the fuel. Its task is the one set out in Section 1: to bring fuel and air together in the right proportion, at a temperature above ignition, with enough mixing and time. The steam generator parts in which it is installed are described in [[Steam Generators (Boilers)]].

### 10.1 Burners for liquid and gaseous fuels

An oil burner must **atomize** the oil into fine droplets, so that it evaporates and mixes with the air quickly; a gas burner must mix the gas with the air in a stable flame.

| Burner | Principle | Remarks |
|---|---|---|
| Pressure (mechanical) atomizing | Oil at high pressure is forced through a small swirl nozzle and leaves as a fine conical spray | Simple; limited turndown, since atomization worsens at low pressure |
| Steam or air atomizing | A jet of steam or compressed air shatters the oil into droplets | Handles heavy oils; wide turndown; the usual burner for bunker fuel in large boilers |
| Rotary cup | Oil flows onto a cup spinning at high speed and is thrown off its rim as a thin film into the primary air | Tolerant of heavy oil and dirt; used in small and medium boilers |
| Gas burner, premix | Gas and air mixed before the burner port | Short, intense flame; risk of flashback |
| Gas burner, nozzle-mix (diffusion) | Gas and air mixed at or after the burner outlet, around swirl vanes of the air register | Stable over a wide range; the common industrial and utility gas burner |

Heavy fuel oil is **preheated**, commonly to about 100 to 130 °C, to bring its viscosity down to the value the burner needs for good atomization ([[Fuels and Their Properties]], Section 4.3). The air enters through a **register** of swirl vanes that stabilizes the flame and mixes the secondary air with the spray.

### 10.2 Stokers

A stoker feeds lump coal (or biomass) onto a grate, where it burns in a fuel bed through which the air is blown.

| Stoker | Principle |
|---|---|
| Chain grate or travelling grate (overfeed) | Coal is fed from a hopper onto the front of a moving grate, burns as the grate carries it through the furnace, and the ash is dumped at the rear |
| Spreader stoker (overfeed) | A rotor throws the coal over the grate; the fines burn in suspension and the larger pieces on the grate. Responds quickly to load changes |
| Underfeed stoker | Coal is pushed up from below the fire by a ram or screw; the volatile matter rises through the burning layer and burns with little smoke |

Stokers are suited to small and medium boilers and to fuels (biomass, bagasse, lump coal) that are not worth pulverizing.

### 10.3 Pulverized coal firing

In large coal-fired units the coal is ground so fine (typically about 70 to 80 % passing a 75 μm, 200-mesh sieve) that it burns in suspension like a gas. Hot **primary air** dries the coal in the mill and carries it to the burners; **secondary air** enters around the burners through the wind box ([[Steam Power Plant Layout, Circuits and Components]]).

| Pulverizer | Principle | Speed |
|---|---|---|
| Ball (tube) mill | A rotating horizontal cylinder partly filled with steel balls, which crush and grind the coal as they tumble | Low |
| Ball-and-race, bowl-and-roller mill | Balls or rollers crush the coal against a rotating ring, race or bowl; the ground coal is lifted by the air to a classifier | Medium; the usual utility mill |
| Impact (hammer) mill | Hammers on a high-speed rotor break the coal by impact | High |

In a **direct-fired** system each mill feeds its burners directly; in a **bin (storage)** system the coal is pulverized, stored in a bin and fed to the burners separately. Pulverized firing burns any rank of coal with little excess air and responds quickly to load, at the cost of mill power, fly ash carried with the gas, and a dust explosion hazard in the mills.

### 10.4 Cyclone furnace

Crushed (not pulverized) coal is burned in a horizontal, water-cooled cylinder into which the air enters tangentially at high velocity. The intense swirl burns the coal at a very high temperature, the ash melts, and it is drained from the furnace as liquid **slag**. The cyclone furnace burns coal with low-fusing ash and needs less grinding than pulverized firing, but its high temperature produces much NOx.

### 10.5 Fluidized bed combustion

Air is blown upward through a bed of inert particles (sand, ash) and crushed **limestone** fast enough to lift and agitate the particles, so that the bed behaves like a boiling liquid. The fuel is fed into this bed and burns at about **800 to 900 °C**.

| Feature | Consequence |
|---|---|
| Low, uniform bed temperature | Ash does not melt, so fuels with low-fusing ash can be burned; little thermal NOx is formed |
| Limestone in the bed: $\text{CaCO}_3 \rightarrow \text{CaO} + \text{CO}_2$; $\ \text{CaO} + \text{SO}_2 + \tfrac{1}{2}\text{O}_2 \rightarrow \text{CaSO}_4$ | Sulfur captured in the furnace, without a separate scrubber |
| Vigorous mixing and long residence time | Burns low-grade, high-ash and high-moisture coals, biomass and wastes |
| Heat transfer tubes in contact with the bed | High heat transfer rates; compact furnace |

In a **bubbling fluidized bed** (BFB) the particles stay in the lower furnace; in a **circulating fluidized bed** (CFB) the air velocity is higher, the particles are carried up through the furnace, separated in hot cyclones and returned to the bed. Several of the newer coal-fired units in the Philippines use CFB boilers.

---

## 11. Products of combustion and pollution control

### 11.1 The pollutants

| Pollutant | Formed from | Effect | Principal controls |
|---|---|---|---|
| Carbon dioxide (CO₂) | All the carbon of the fuel | Greenhouse gas | Higher plant efficiency; fuels with more hydrogen per carbon (natural gas); carbon capture |
| Carbon monoxide (CO) | Incomplete combustion | Toxic; a heat loss | Good combustion (Section 1); O₂ trim control |
| Sulfur oxides (SO₂, SO₃) | Sulfur in the fuel | Acid rain; respiratory harm; low-temperature corrosion (acid dew point) | Low-sulfur fuel; coal washing; limestone in fluidized beds; flue gas desulfurization |
| Nitrogen oxides (NO, NO₂) | Thermal NOx (air nitrogen at high flame temperature), fuel NOx (nitrogen of the fuel), prompt NOx (hydrocarbon radicals in the flame front) | Smog; acid rain; respiratory harm | Low-NOx burners; staged combustion and overfire air; flue gas recirculation; lower excess air; selective catalytic reduction (SCR); selective non-catalytic reduction (SNCR) |
| Particulate matter | Fly ash; soot | Respiratory harm; haze | Cyclone (mechanical) collectors; electrostatic precipitators; fabric filters (baghouses); wet scrubbers |
| Unburned hydrocarbons | Incomplete combustion | Smog | Good combustion |
| Mercury and trace metals | Coal | Toxic | Captured partly in ESP and FGD; activated carbon injection |

**Thermal NOx** forms rapidly above about 1500 °C, so every measure that lowers the peak flame temperature or the oxygen available in the hottest zone reduces it: low-NOx burners delay the mixing of fuel and air, overfire air stages the combustion, and flue gas recirculation dilutes the flame. **SCR** injects ammonia into the flue gas ahead of a catalyst, which reduces NOx to nitrogen and water at about 300 to 400 °C; **SNCR** injects ammonia or urea into the furnace at about 850 to 1100 °C, without a catalyst, at lower efficiency.

**Ash.** The ash of a coal leaves the furnace in two streams: **bottom ash**, which falls to the hopper under the furnace, and **fly ash**, carried with the gas and collected in the economizer and air heater hoppers and the precipitator. Both are removed by the ash handling system ([[Steam Power Plant Layout, Circuits and Components]]); fly ash is sold as a cement and concrete additive.

In the Philippines, the emission standards for stationary sources such as power plants are set under the **Philippine Clean Air Act of 1999 (RA 8749)**, administered by the Department of Environment and Natural Resources.

### 11.2 Flue gas treatment in a coal-fired power plant

> [!quote] Agulan L2.3, slide 12
> In a typical treatment process, the flue gas, which contains substances such as coal ash (fly ash), nitrogen oxides (NOx), and sulfur oxides (SOx), is sent to an electro-static precipitator that removes ash particulates and then to a denitrification unit that removes nitrogen oxides. The high-temperature flue gas is then channeled to the air heater where heat exchange is performed with inducted fresh air so that it can be sent to the boiler. Due to this heat exchange, the heat of the flue gas can be effectively utilized. After the heat of the flue gas has been transferred to the fresh air, it is sent to the gas-gas heater where heat exchange is performed again with the flue gas sent to the chimney and then it is channeled to the desulfurization unit. Then, after the sulfur oxides have been removed by the desulfurization unit, the flue gas passes back through the same gas-gas heater to be exhausted from the chimney.

![[5.2-04-flue-gas-treatment-coal-plant.png|750]]
*Flue gas treatment process in a coal-fired power plant: boiler, electrostatic precipitator, denitrification unit, air heater (with the ventilator supplying fresh air), gas-gas heater, desulfurization unit and tall chimney. Agulan L2.3, slide 13.*[^fgt-order]

| Unit | What it does |
|---|---|
| Electrostatic precipitator (ESP) | Charges the ash particles in a high-voltage field and collects them on earthed plates, from which they are rapped into hoppers; removes more than 99 % of the fly ash |
| Denitrification unit (SCR) | Ammonia is injected and the gas passes over a catalyst, which reduces NOx to N₂ and H₂O; it needs the gas at about 300 to 400 °C, which is why it stands ahead of the air heater |
| Air heater | Transfers heat from the flue gas to the combustion air supplied by the fan ([[Steam Power Plant Layout, Circuits and Components]]) |
| Gas-gas heater (GGH) | A regenerative heat exchanger through which the gas passes twice: it cools the untreated gas before the desulfurization unit, and uses that heat to reheat the cleaned gas before the chimney |
| Desulfurization unit (FGD) | A wet limestone scrubber: the gas is sprayed with a limestone slurry, which absorbs the SO₂ and is oxidized to gypsum, $\text{CaCO}_3 + \text{SO}_2 + \tfrac{1}{2}\text{O}_2 + 2\text{H}_2\text{O} \rightarrow \text{CaSO}_4 \cdot 2\text{H}_2\text{O} + \text{CO}_2$; the gypsum is sold for wallboard and cement |
| Tall chimney | Discharges the cleaned gas high enough for the remaining pollutants to disperse ([[Draft Systems and Chimneys]]) |

**Why the gas-gas heater.** The gas leaves a wet scrubber saturated with water at about 50 °C. Discharged at that temperature it would be barely buoyant, would condense water and acid in the duct and chimney, and would form a dense visible plume that falls near the plant. Reheating it in the GGH with heat taken from the incoming gas lifts it above its dew point, restores its buoyancy, and costs no fuel; cooling the incoming gas at the same time improves the absorption of SO₂ in the scrubber.

---

## 12. Self-checks

> [!question]- 1. A flue gas analysis reads CO₂ 12.0 %, O₂ 7.0 %, CO 0 %, N₂ 81.0 %. Find the excess air. What would you suspect in a pulverized-coal boiler?
> > [!success]- Answer
> > $\%\,\text{EA} = 7.0/[(0.264)(81.0) - 7.0] \times 100 = 7.0/14.38 \times 100 = 48.7\ \%$. That is about three times the usual 15 to 25 % for pulverized coal: either the air is set too high, or air is leaking into the gas passes ahead of the sampling point (casing, air heater seals), which dilutes the gas without taking part in the combustion.

> [!question]- 2. Octane is burned with 90 % theoretical air. Assuming all the hydrogen burns, find the moles of CO₂ and CO per mole of fuel and the Orsat analysis.
> > [!success]- Answer
> > $a = 0.90(12.5) = 11.25$. C: $b_1 + b_2 = 8$; O: $2b_1 + b_2 + 9 = 22.5$, so $2b_1 + b_2 = 13.5$. Then $b_1 = 5.5$ CO₂ and $b_2 = 2.5$ CO; N₂ $= (3.76)(11.25) = 42.3$. Dry total $= 50.3$: CO₂ 10.93 %, CO 4.97 %, N₂ 84.10 %. The 2.5 kmol of CO carry $(2.5)(282{,}990) = 707{,}500\ \text{kJ}$ of unreleased heat, about 13 % of the fuel's HHV.

> [!question]- 3. Propane is burned with 30 % excess air. Find the air-fuel ratio and the CO₂ and O₂ in the dry flue gas.
> > [!success]- Answer
> > $a_t = 3 + 8/4 = 5$; supplied $6.5\ \text{O}_2 + 24.44\ \text{N}_2$; products $3\ \text{CO}_2 + 4\ \text{H}_2\text{O} + 1.5\ \text{O}_2 + 24.44\ \text{N}_2$. $(A/F) = [(6.5)(32) + (24.44)(28)]/44 = 892.3/44 = 20.28\ \text{kg/kg}$. Dry total $28.94$: CO₂ 10.37 %, O₂ 5.18 %.

> [!question]- 4. A gas turbine burns $\text{C}_{12}\text{H}_{26}$ with 400 % theoretical air. Find the equivalence ratio and the fuel-air ratio.
> > [!success]- Answer
> > $a_t = 12 + 26/4 = 18.5$; $(A/F)_t = [(18.5)(32) + (69.56)(28)]/[(12)(12) + 26] = 2539.7/170 = 14.94$. With 400 %: $(A/F)_a = 59.76$, $F/A = 0.0167$, $\phi = 1/4 = 0.25$. Compare the fuel-air ratio of 0.015 in the gas turbine problems of [[Gas Turbine Power Plants]].

> [!question]- 5. The water dew point of the flue gas of a coal-fired boiler is about 45 °C, yet the gas leaves the air preheater at about 140 °C. Why not recover more heat?
> > [!success]- Answer
> > The sulfur of the coal forms some SO₃, which makes sulfuric acid vapour with a dew point far above the water dew point, commonly about 110 to 150 °C. Cooling the gas, or the metal it touches, below that temperature condenses acid on the cold end of the air heater and in the ducts, and corrodes them. The exit temperature is a compromise between the stack loss and the acid dew point.

> [!question]- 6. In Worked Example 7 the fuel had 15 % excess air and still produced CO. What should the operator change first?
> > [!success]- Answer
> > The mixing, not the air quantity. With 3.24 % free oxygen in the gas there is oxygen enough; the CO shows that some fuel did not meet it. Atomization (oil pressure or temperature, atomizing steam), burner register settings and burner condition should be checked before more air is added, since more air would raise the dry flue gas loss without curing the cause.

> [!question]- 7. How many cubic metres of air are needed to burn 1 m³ of methane with theoretical air, both at the same temperature and pressure?
> > [!success]- Answer
> > $\text{CH}_4 + 2(\text{O}_2 + 3.76\,\text{N}_2)$: $2 \times 4.76 = 9.52\ \text{m}^3$ of air per m³ of methane. For gases, volume ratios equal mole ratios.

> [!question]- 8. Why do gas turbines burn their fuel with some 300 to 400 % theoretical air, when excess air lowers the flame temperature?
> > [!success]- Answer
> > Because a low gas temperature is exactly what the turbine needs. With theoretical air the products of methane would reach about 2330 K, far above what the blades can survive; at 400 % theoretical air the adiabatic temperature is about 950 K (Figure 5.2-03). Modern combustors burn the fuel near stoichiometric in a primary zone and dilute the gas with the rest of the air before the turbine.

---

## 13. Solving Guide

When a combustion problem lands on the board, sort it into one of four patterns before picking an equation:

1. **Solid or liquid fuel with ultimate analysis ($C, H, O, N, S$):**
   - Check whether the analysis is given on an as-received, dry, or ash-free basis; convert $C, H, O, S$ to mass fractions per kg of fuel as fired.
   - Use $W_{ta} = 11.5C + 34.5(H - O/8) + 4.3S$ for theoretical air, then $W_{aa} = W_{ta}(1 + \%\text{EA}/100)$ for actual air.
   - If only $Q_h$ is given without an ultimate analysis, estimate $W_{ta} = Q_h/3117$ (with $Q_h$ in kJ/kg).
2. **Hydrocarbon or gaseous fuel ($\text{C}_n\text{H}_m$ or gas mixture):**
   - Balance on 1 kmol of fuel: $\text{C}_n\text{H}_m + a(\text{O}_2 + 3.76\text{N}_2) \rightarrow n\text{CO}_2 + \tfrac{m}{2}\text{H}_2\text{O} + 3.76a\text{N}_2$, where $a = n + m/4$.
   - Multiply by $(1 + \%\text{EA}/100)$ if excess air is stated; convert moles to mass using $M_{\text{air}} = 28.97$ (or $32a + 28 \times 3.76a$ for air mass) and $12n + m$ for fuel mass.
   - For gaseous fuels at the same $T$ and $P$, mole ratios equal volume ratios.
3. **Orsat / dry flue gas analysis ($\text{CO}_2, \text{CO}, \text{O}_2, \text{N}_2$ in % by volume):**
   - Use $W_{aa} = 3.056\,\dfrac{C\,\text{N}_2}{\text{CO}_2 + \text{CO}}$ (with $C$ in kg/kg) for actual air, or the carbon-balance formula for dry flue gas $W_{dg}$.
   - Use the $\text{O}_2$-based excess-air formula $\dfrac{\text{O}_2 - \text{CO}/2}{0.264\text{N}_2 - (\text{O}_2 - \text{CO}/2)} \times 100\%$ whenever $\text{N}_2$ and $\text{O}_2$ are given.
   - Watch for unburned carbon in refuse: subtract refuse carbon from $C$ to get burned carbon $C_b$ before using carbon-balance formulas.
4. **Dew point or adiabatic flame temperature:**
   - For dew point, find the mole fraction of water vapor $y_{\text{H}_2\text{O}}$ in the *wet* products, multiply by total mixture pressure $P$ to get $P_v$, and read $T_{\text{sat}}(P_v)$ from the steam table.
   - For adiabatic flame temperature, equate total product enthalpy to total reactant enthalpy (including $\bar h_f^\circ$) and iterate $T_{\text{ad}}$ from gas tables.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Air composition | O₂ 23 % and N₂ 77 % by mass; 21 % and 79 % by volume; $\text{N}_2/\text{O}_2 = 3.76$ | |
| Oxygen required | $2.667C + 8(H - O/8) + S$ | kg O₂/kg fuel |
| Theoretical air, solid fuel | $W_{ta} = 11.5C + 34.5(H - O/8) + 4.3S$ | kg air/kg fuel |
| Theoretical air from HHV | $W_{ta} = Q_h/3117$ (kJ/kg) $= Q_h/745$ (kcal/kg) $= Q_h/1340$ (Btu/lb) | kg air/kg fuel |
| Actual air | $W_{aa} = W_{ta}(1 + \%\text{EA}/100)$ | kg air/kg fuel |
| Percent excess air | $\%\text{EA} = (W_{aa} - W_{ta})/W_{ta} \times 100$ | % |
| Hydrocarbon, theoretical | $\text{C}_n\text{H}_m + (n + \tfrac{m}{4})(\text{O}_2 + 3.76\text{N}_2) \rightarrow n\text{CO}_2 + \tfrac{m}{2}\text{H}_2\text{O} + 3.76(n + \tfrac{m}{4})\text{N}_2$ | kmol |
| Theoretical A/F, hydrocarbon | $\dfrac{32a + 28(3.76a)}{12n + m}$, $a = n + m/4$ | kg/kg |
| Equivalence ratio | $\phi = (A/F)_t/(A/F)_a$; $\lambda = 1/\phi$ | |
| Excess air from O₂ | $\dfrac{\text{O}_2 - \text{CO}/2}{0.264\text{N}_2 - (\text{O}_2 - \text{CO}/2)} \times 100$ | % |
| Excess air from CO₂ | $\dfrac{7900[(\text{CO}_2)_t - (\text{CO}_2)_a]}{(\text{CO}_2)_a[100 - (\text{CO}_2)_t]}$ | % |
| Actual air from Orsat | $W_{aa} = \dfrac{1}{32.72}\cdot\dfrac{C\,\text{N}_2}{\text{CO}_2 + \text{CO}}$ ($C$ in %) $= 3.056\dfrac{C\,\text{N}_2}{\text{CO}_2 + \text{CO}}$ ($C$ in kg/kg) | kg air/kg fuel |
| Mass of flue gas | $W_{fg} = W_a + W_f$; wet per kg fuel $W_{aa} + 1 - A$ | kg |
| Dry flue gas, mass balance | $W_{dg} = W_{aa} + 1 - (9H + M + A)$ | kg/kg fuel |
| Dry flue gas, carbon balance | $W_{dg} = \dfrac{11\text{CO}_2 + 8\text{O}_2 + 7(\text{N}_2 + \text{CO})}{3(\text{CO}_2 + \text{CO})}\left(C_b + \dfrac{S}{2.67}\right)$ | kg/kg fuel |
| Dew point | $P_v = y_{\text{H}_2\text{O}}P$, $T_{dp} = T_{\text{sat}}(P_v)$ | kPa, °C |
| Heat of reaction | $\bar h_R = \sum n_p\bar h_{f,p}^\circ - \sum n_r\bar h_{f,r}^\circ$ | kJ/kmol |
| Adiabatic flame temperature | $\sum n_p(\bar h_f^\circ + \bar h - \bar h^\circ)_p = \sum n_r(\bar h_f^\circ + \bar h - \bar h^\circ)_r$ | K |

Constants: C 12, H 1, O 16, N 14, S 32; $M_{\text{air}} = 28.97$; $R_u = 8.314\ \text{kJ/kmol·K}$.

---

## Appendix B. Board traps

1. **Available hydrogen is $H - O/8$** in the theoretical air formula, as in Dulong's formula.
2. **11.5, 34.5, 4.3 (Capote) and 11.6, 34.8, 4.35 (BEE)** are the same formula with 23.2 % and 23 % oxygen by mass.
3. **Balance C, then H, then O, then N.** The oxygen balance must count the oxygen in CO₂, CO, H₂O and free O₂.
4. **Excess air shows as free O₂ in the products;** deficient air as CO.
5. **Percent theoretical air = 100 + percent excess air.**
6. **Equivalence ratio is theoretical A/F over actual A/F;** below 1 is lean.
7. **Orsat analysis is dry.** The water formed must be found from the oxygen (or hydrogen) balance.
8. **Orsat CO₂ includes SO₂.**
9. **Capote's actual-air formula with 1/32.72 needs C in percent;** with C as a fraction the coefficient is 3.056.
10. **In the O₂ excess-air formula subtract half the CO from the O₂.**
11. **Molal A/F and volume ratios are equal only at the same temperature and pressure.**
12. **Dew point uses the partial pressure of the water vapour in the wet products.**
13. **Heat lost when carbon burns only to CO** is 23,560 kJ per kg of that carbon, 72 % of its heating value.
14. **Adiabatic flame temperature is a maximum;** it falls with excess air and rises with air preheat.
15. **ALCO writes theoretical air in three forms:** kg of air per kg of fuel (constants 11.5, 34.5, 4.3 and a 23.2 % oxygen), kmol of air per kmol of fuel (from the balanced equation with 3.76 N₂), and m³ per m³ for gas fuels (equal to kmol per kmol at the same temperature and pressure). Check the unit of the choices before you start.
16. **The book uses 32 and 28 for the O₂ and N₂ in the air mass;** the pack uses 28.97 for dry air. The two differ by 0.4 %, enough to separate neighbouring choices (No. 16: 17.89 against 17.97; No. 27: 320.32 against 321.76). Pick the choice that matches the book's constants if both are present.
17. **Orsat is dry; the other analyses include the water.** The dew point and the "product of combustion" percentages count the water, and the Orsat percentages leave it out.
18. **The hydrogen of the fuel hides in the water.** An Orsat problem with an unknown fuel gives the carbon from the CO₂ and CO and the hydrogen from the oxygen balance (ALCO Example C); with the fuel given, the nitrogen balance gives the air.
19. **Mass analysis to molar analysis:** divide each mass percent by its molar mass, and include the water, then use the mole fractions for the partial pressure.
20. **Mixed-fuel problems:** the oxygen **already in the fuel** is subtracted from the oxygen needed (No. 25: 0.265 - 0.006).
21. **Orsat problems with a given fuel formula can be over-determined.** If the oxygen formula and the carbon-and-nitrogen method disagree widely (No. 29), the data are inconsistent, and the answer to give is the one from the board's method.

---

## Appendix C. Source index

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 3 (pp. 256 to 262)**

| Page | Content | Placed in |
|---|---|---|
| 255 | Combustion (definition) | §1 |
| 256 | Theoretical weight of air from the ultimate analysis | §4 |
| 257 | Theoretical air from the heating value; actual weight of air from the Orsat analysis; analysis of flue gas | §4, §7.1, §7.3; footnote aa-units |
| 258 | Weight of flue gas; weight of dry flue gas; percent excess air; combustion of hydrocarbon fuels; composition of air | §2, §4, §5.1, §7.4; footnotes wfg-ash, dry-gas |
| 259 | Molal ratio; octane with theoretical air; fuel oil with excess air (statement) | §2, Worked Examples 2 and 3 |
| 260 | Fuel oil with excess air (solution); natural gas (statement) | Worked Examples 3 and 4 |
| 261 | Natural gas (solution) | Worked Example 4; footnotes ng-b, ng-volume |
| 262 | Classifications of combustion reactions; equivalence ratio | §5.1, §5.2 |

**Agulan, Lesson 2.3 Draft System (slides 12 to 13)**

| Slide | Content | Placed in |
|---|---|---|
| 12 | Flue gas treatment process in a coal-fired power plant (text) | §11.2 |
| 13 | Flue gas treatment process (figure) | §11.2; footnote fgt-order |

The other slides of Lesson 2.3 are in [[Draft Systems and Chimneys]] and [[Fans and Blowers]].

**Agulan, Lesson 4.0 Diesel Power Plant Problem Solving handout (p. 5)** — air-fuel ratio, $\dot m_a = PV/(RT)$: §4 (the rest of the page in [[Diesel Power Plants]]).

**Çengel & Boles, Tables A-5, A-18 to A-23, A-26, A-27** — saturation pressures, ideal-gas enthalpies, enthalpies of formation and heating values: §3, §8, §9, Worked Examples 2 to 4 and 8.

**ALCO, Philippine ME board problem book, Fuels and Combustion (printed pp. 72 to 93)**

| Page | Content | Placed in |
|---|---|---|
| 72 | No. 1 theoretical air by mole ($\text{C}_{14}\text{H}_{30}$) | §5 Quick facts |
| 76 to 77 | No. 9 theoretical and actual air for coal | §4 after ALCO Example A |
| 82 to 84 | Nos. 16 to 19 hydrocarbon theoretical air; dew point from fuel oil, mass analysis and fuel gas | §5 Quick facts (No. 16); §8 ALCO Example B |
| 85 to 87 | Nos. 20 to 23 dry exhaust properties; oxygen and air for coal | §4 ALCO Example A (No. 23); §7.5 Quick facts (Nos. 20 to 22) |
| 87 to 90 | Nos. 24 to 29 flue-gas air balance, gas fuel, fuel oil dew point, $\text{C}_2\text{H}_6$, wet/dry %, inconsistent Orsat | §5 and §7.5 Quick facts; §8 note (No. 26); §7.5 data check (No. 29) |
| 91 to 93 | Nos. 30 to 32 unknown fuel from Orsat; oxygen for liquid fuel; volumetric to mass | §7.5 ALCO Example C; §5 Quick facts (No. 31); §7.5 Quick facts (No. 32) |

---

[^aa-units]: Capote & Mandawe (p. 257) define $C$ in this formula as the "weight of carbon per kg of fuel from the ultimate analysis". With $C$ as a fraction (0.764) the formula gives 0.12 kg of air per kg of fuel, one hundredth of the true value. The constant $1/32.72 = 0.03056$ is $28.97/(12 \times 0.79)$ divided by 100, and requires $C$ in percent (76.4); with $C$ in kg per kg of fuel the coefficient is 3.056. Older texts write $3.04\,C\,\text{N}_2/(\text{CO}_2 + \text{CO})$, derived with the mass fraction of nitrogen in air, $28/(12 \times 0.768) = 3.04$; the two differ by 0.6 %.

[^wfg-ash]: The relation neglects the ash, which leaves the furnace as solid refuse and fly ash rather than as gas; strictly the mass of gaseous products is $W_a + W_f - W_{\text{ash}}$. For oil and gas fuels, which have practically no ash, the relation is exact.

[^dry-gas]: Capote & Mandawe (p. 258) print $W_{dg} = W_{aa} + 1 - (\text{SO}_2 + \text{H}_2\text{O} + \text{ash loss})$, with $\text{H}_2\text{O} = 9H$. The moisture of the fuel is omitted, although it leaves as vapour and is not dry gas; and the SO₂ is subtracted, although the Orsat reads it with the CO₂ as part of the dry gas. The corrected relation is $W_{dg} = W_{aa} + 1 - (9H + M + A)$, with $A$ replaced by the refuse (ash plus unburned carbon) when the refuse carries carbon. In Worked Example 6 the two forms give 12.451 and 12.460 kg/kg because $2S$ and $M$ nearly cancel for that coal; for a lignite with 30 % moisture the printed form would overstate the dry gas by about 0.3 kg per kg of fuel.

[^ng-b]: Capote & Mandawe (p. 261) print $b = 1.28$ kg mol in the material balance and then use 1.18 in the balanced equation. The carbon balance gives $0.85 + 0.24 + 0.09 = 1.18$, and the published answers (13.51 mol air per mol fuel, 14.60 mol of flue gas, 7.30 m³/s) are all computed with 1.18.

[^ng-volume]: The volume ratio of flue gas to fuel is taken equal to the mole ratio, which holds only when both are at the same temperature and pressure, here 25 °C and 1 atm with the water counted as vapour. The 7.30 m³/s is therefore a volume at 25 °C. At the stack the gas is hotter and occupies more volume, $7.30 \times 473.15/298.15 = 11.58\ \text{m}^3/\text{s}$ at 200 °C; ducts, fans and chimneys are sized with the volume at the actual temperature ([[Draft Systems and Chimneys]]).

[^fgt-order]: The slide places the electrostatic precipitator ahead of the denitrification unit and the air heater. That is the arrangement of a hot-side precipitator with a low-dust SCR, used in some plants. In most pulverized-coal units the SCR stands directly after the economizer, in the dusty gas, where the temperature suits the catalyst; the air heater follows; and the precipitator or fabric filter stands after the air heater, where the gas is cooler and smaller in volume, as described in [[Steam Power Plant Layout, Circuits and Components]]. Both arrangements keep the SCR ahead of the air heater, which is the requirement of the catalyst.

[^orsat-sum]: As reported, the analysis adds up to 100.03 %, which is within the reading accuracy of an Orsat apparatus. The molar mass is therefore found by dividing by the actual total; dividing by 100 would give 30.66 kg/kmol. The results of (a) to (c) use ratios of the readings and are unaffected.
