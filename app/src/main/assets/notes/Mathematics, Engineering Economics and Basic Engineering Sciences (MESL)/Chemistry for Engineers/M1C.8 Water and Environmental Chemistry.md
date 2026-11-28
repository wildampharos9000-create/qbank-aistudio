---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Solutions, acids & bases"
  - "Organic & applied chemistry"
board-subject: MESL
status: unread
sources:
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.7)"
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 11 Environmental Laws (RA 8749 context, pp. 203-219)"
tags:
  - Chemistry
  - Water-chemistry
  - Boiler-water-treatment
  - Environmental-chemistry
---

# Water and Environmental Chemistry

> [!abstract] Overview
> - **Section 1 (Water Chemistry, Hardness, and $\text{CaCO}_3$ Equivalents):** Covers physical and chemical water-quality indicators (turbidity, salinity and salimeter measurement, chloride pollution index, alkalinity, and acidity), separates temporary carbonate hardness from permanent non-carbonate hardness, and expresses ion concentrations on the $\text{mg/L as CaCO}_3$ scale (Worked Example 1).
> - **Section 2 (Industrial and Boiler Water Treatment):** Explains scale formation and heat-transfer $U$ degradation, compares lime-soda softening, sodium-zeolite ion exchange, demineralization, and reverse osmosis, contrasts raw-water aeration against boiler-feedwater deaeration ($\text{Na}_2\text{SO}_3$ and $\text{N}_2\text{H}_4$), and analyzes blowdown TDS control, foaming, priming, and caustic embrittlement (Worked Examples 2–4).
> - **Section 3 (Wastewater Quality: DO, BOD, COD, and Solids):** Develops dissolved oxygen saturation, the Streeter-Phelps oxygen sag equation, seeded and unseeded $\text{BOD}_5$ dilution, potassium dichromate COD, and biosolids and landfill leachate management (Worked Examples 5–6).
> - **Section 4 (Atmospheric, Soil, and Hazardous Waste Chemistry):** Covers dry-air composition, tropospheric photochemical smog ($\text{O}_3$ + PAN), acid rain ($\text{H}_2\text{SO}_4, \text{HNO}_3, \text{HCl}$) and $\text{SO}_2$ scrubbing, stratospheric CFC ozone depletion, greenhouse-gas $\text{CO}_2\text{e}$ accounting, the Philippine Clean Air Act (RA 8749), and hazardous waste remediation including mycotoxins and leachate containment (Worked Example 7).
> - **Section 5, Solving Guide, and Appendices:** Provides six folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), thirteen board traps (Appendix B), and source mapping (Appendix C).

**Sources.** `MESL Roadmap, Section 10.7, pp. 577–578` (curriculum spine for water chemistry, boiler water treatment, DO/BOD/COD, atmospheric chemistry, and hazardous waste treatment) and `Capote & Mandawe, Industrial Plant Engineering, pp. 203–219` (Philippine Clean Air Act, RA 8749 statutory definitions, ambient guidelines, stationary emission limits, and incineration ban).

**How to read this pack.** Sections 1 and 2 connect solution stoichiometry directly to plant hardware: read the ion-equivalent rules first, then trace how hardness, dissolved gases, and solids dictate water-treatment selection and boiler reliability. Sections 3 and 4 shift to effluent and atmospheric mass balances. Work through all seven Python-verified examples in sequence, then drill speed using the 3-Minute Solving Guide and Appendix A.

**Assumed background.** Molarity, equivalents, and reaction stoichiometry live in [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]]; acid-base equilibria, carbonate buffering, and $K_{sp}$ precipitation sit in [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]]; electrochemical pitting and corrosion mechanisms appear in [[M1C.5 Electrochemistry and Corrosion]]; flue-gas stoichiometry and boiler hardware sit in [[P3B.2 Combustion and Flue Gas Analysis]] and [[P4C.3 Steam Generators (Boilers)]].

---

## 1. Water Chemistry, Hardness, and $\text{CaCO}_3$ Equivalents

Natural surface and ground waters pick up suspended solids, dissolved minerals, and dissolved gases along their flow path. Before sizing a softener, boiler feedwater train, or wastewater plant, engineers quantify water quality using standardized physical and chemical indicators *(MESL Roadmap, Section 10.7, p. 577)*.

### 1.1 Physical and chemical water-quality indicators

> [!info] Turbidity
> **Turbidity** is the optical cloudiness of water caused by **finely divided suspended particles of clay, silt, and organic matter** that scatter light rather than settling rapidly under gravity.
>
> Turbidity measures suspended particulates, not dissolved salts; clarification, coagulation-flocculation, and media filtration remove it prior to ion exchange or reverse osmosis.
>
> Units: Nephelometric Turbidity Units ($\text{NTU}$)
>
> *(MESL Roadmap, Section 10.7, p. 577)*

> [!info] Salinity and salimeter
> **Salinity** is the total mass of dissolved inorganic salts (predominantly $\text{NaCl}$) per unit mass or volume of water. A **salimeter** (salinometer) is a hydrometer-type instrument calibrated to measure the **density (specific gravity) of salt in water**; it reads directly in percent saturation or salt concentration.
>
> Units: $\text{mg/L}$, $\text{ppm}$, parts per thousand ($\text{ppt}$ or $\text{\textperthousand}$), or ${}^\circ\text{Salometer}$ ($0\text{–}100\%$ of saturated $\text{NaCl}$ brine at $26.4\%\text{ w/w}$).
>
> *(MESL Roadmap, Section 10.7, p. 577)*

> [!tip] Quick fact
> **River Pollution Indicator:** Elevated **chloride content ($\text{Cl}^-$)** is a classic positive indicator of river pollution from domestic sewage or industrial effluent, because chloride ions are chemically conservative and do not decay biologically downstream.

Three complementary chemical parameters govern corrosion and scaling tendencies in aqueous streams *(MESL Roadmap, Section 10.7, p. 577)*:

1. **Acidity** arises from the presence of **excess hydrogen ions ($\text{H}^+$)**, uncombined mineral acids ($\text{H}_2\text{SO}_4, \text{HCl}$), or dissolved $\text{CO}_2$ forming carbonic acid ($\text{H}_2\text{CO}_3$). Acidic water ($p\text{H} < 7$) accelerates general metal dissolution in piping and heat exchangers.
2. **Alkalinity** is the acid-neutralizing capacity of water, governed primarily by bicarbonate ($\text{HCO}_3^-$), carbonate ($\text{CO}_3^{2-}$), and hydroxide ($\text{OH}^-$) ions. Phenolphthalein alkalinity ($P$, titrated to $p\text{H} \approx 8.3$) captures $\text{OH}^-$ plus half of $\text{CO}_3^{2-}$, whereas total or methyl-orange alkalinity ($M$, titrated to $p\text{H} \approx 4.5$) captures $\text{OH}^- + \text{CO}_3^{2-} + \text{HCO}_3^-$.
3. **Total Dissolved Solids (TDS)** represents the combined concentration of all dissolved inorganic salts and small organics remaining after filtration through a standard $0.45\text{ }\mu\text{m}$ or $2.0\text{ }\mu\text{m}$ glass-fiber filter and evaporation at $180\ ^\circ\text{C}$.

### 1.2 Temporary vs. permanent water hardness

> [!info] Water hardness
> **Water hardness** is the total concentration of dissolved multivalent metal cations (principally **calcium ($\text{Ca}^{2+}$) and magnesium ($\text{Mg}^{2+}$)**, with minor $\text{Fe}^{2+}, \text{Mn}^{2+}, \text{Sr}^{2+}$) that react with soap to form insoluble curds and precipitate scale on heated surfaces.
>
> Units: $\text{mg/L as CaCO}_3$ (numerically equal to $\text{ppm as CaCO}_3$ in dilute aqueous solutions where $\rho \approx 1.00\text{ kg/L}$).
>
> *(MESL Roadmap, Section 10.7, p. 577)*

Engineers split **Total Hardness (TH)** into two chemically distinct fractions according to the counter-anions available *(MESL Roadmap, Section 10.7, p. 577)*:

- **Temporary (carbonate) hardness (CH):** Hardness associated with bicarbonate and carbonate anions ($\text{Ca(HCO}_3)_2$ and $\text{Mg(HCO}_3)_2$). **Temporary hardness salts are reduced by raising the water temperature (boiling)**: heating drives out dissolved $\text{CO}_2(g)$, shifts the bicarbonate-carbonate equilibrium (cross-link [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]]), and precipitates insoluble $\text{CaCO}_3(s)$ and $\text{MgCO}_3(s)$ (or $\text{Mg(OH)}_2(s)$ on prolonged boiling):

$$\text{Ca(HCO}_3)_2(aq) \xrightarrow{\Delta} \text{CaCO}_3(s)\downarrow + \text{H}_2\text{O}(l) + \text{CO}_2(g)\uparrow$$

$$\text{Mg(HCO}_3)_2(aq) \xrightarrow{\Delta} \text{MgCO}_3(s)\downarrow + \text{H}_2\text{O}(l) + \text{CO}_2(g)\uparrow$$

- **Permanent (non-carbonate) hardness (NCH):** Hardness balanced by sulfate, chloride, and nitrate anions ($\text{CaSO}_4, \text{MgSO}_4, \text{CaCl}_2, \text{MgCl}_2$). Boiling does not decompose these anions, so **permanent hardness is not removed by heating alone**; it requires chemical precipitation (lime-soda softening) or ion exchange.

| Hardness Class | $\text{TH}$ Range ($\text{mg/L as CaCO}_3$) | Industrial / Boiler Implication |
|---|---|---|
| **Soft** | $0\text{–}60$ | Low scaling risk; preferred for cooling jackets and radiators |
| **Moderately Hard** | $60\text{–}120$ | Acceptable for some once-through cooling; requires softening for boilers |
| **Hard** | $120\text{–}180$ | Noticeable soap curd and scale on heated surfaces |
| **Very Hard** | $> 180$ | Severe tube scaling and heat-transfer loss without pretreatment |

> [!tip] Quick fact
> **Partition Rule (CH vs. NCH):** When both Total Hardness ($\text{TH}$) and Total Alkalinity ($\text{Alk}$) are expressed in $\text{mg/L as CaCO}_3$:
> - If $\text{Alk} < \text{TH}$: $\text{CH} = \text{Alk}$ and $\text{NCH} = \text{TH} - \text{Alk}$.
> - If $\text{Alk} \ge \text{TH}$: $\text{CH} = \text{TH}$ and $\text{NCH} = 0$ (the excess alkalinity is sodium/potassium alkalinity, $\text{NaHCO}_3$).

### 1.3 Expressing concentrations in $\text{mg/L as CaCO}_3$

Because $\text{CaCO}_3$ has a molar mass of $M_{\text{CaCO}_3} = 100.09\text{ g/mol}$ and a net ionic charge of $z = 2$ ($\text{Ca}^{2+}$ and $\text{CO}_3^{2-}$), its **equivalent weight** is $EW_{\text{CaCO}_3} = 100.09 / 2 = 50.045\text{ g/eq}$ (widely rounded to $50\text{ g/eq}$ in board calculations).[^caco3-rounding] Expressing every ion on the $\text{CaCO}_3$ scale converts disparate molar masses and valences into a single additive unit:

$$\text{Conc. (mg/L as CaCO}_3) = C_{\text{ion}}\text{ (mg/L)} \times \frac{EW_{\text{CaCO}_3}}{EW_{\text{ion}}} = \left(\frac{C_{\text{ion}}}{M_{\text{ion}}/z}\right) \times 50.045$$

The quotient $C_{\text{ion}} / EW_{\text{ion}}$ gives **milliequivalents per liter ($\text{meq/L}$)**, and multiplying by $50.045\text{ mg/meq}$ gives $\text{mg/L as CaCO}_3$.

| Species | Molar Mass $M$ ($\text{g/mol}$) | Valence $z$ | Equivalent Weight $EW = M/z$ ($\text{g/eq}$) | Factor to $\text{mg/L as CaCO}_3$ ($50.045 / EW$) |
|---|---|---|---|---|
| $\text{Ca}^{2+}$ | $40.078$ | $2$ | $20.039$ | $2.497$ |
| $\text{Mg}^{2+}$ | $24.305$ | $2$ | $12.152$ | $4.118$ |
| $\text{Na}^{+}$ | $22.990$ | $1$ | $22.990$ | $2.177$ |
| $\text{HCO}_3^{-}$ | $61.017$ | $1$ | $61.017$ | $0.820$ |
| $\text{CO}_3^{2-}$ | $60.009$ | $2$ | $30.005$ | $1.668$ |
| $\text{OH}^{-}$ | $17.007$ | $1$ | $17.007$ | $2.943$ |
| $\text{SO}_4^{2-}$ | $96.064$ | $2$ | $48.032$ | $1.042$ |
| $\text{Cl}^{-}$ | $35.453$ | $1$ | $35.453$ | $1.412$ |
| $\text{CO}_2$ (as $\text{H}_2\text{CO}_3$) | $44.010$ | $2$ | $22.005$ | $2.274$ |

![[chem-8-01-water-hardness-types.png|520]]
*Left: ion equivalence balance and hardness partition for Worked Example 1 ($\text{TH} = 238.9\text{ mg/L as CaCO}_3$ split at the $150.1\text{ mg/L}$ alkalinity line into temporary CH and permanent NCH). Right: USGS hardness classification showing the drop from boiling.*

> [!example] Worked Example 1. Total, Carbonate, and Non-Carbonate Hardness ($\text{mg/L as CaCO}_3$)
> *(Board-format water chemistry problem aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> A raw water analysis at $p\text{H} = 7.5$ reports the following ion concentrations: $\text{Ca}^{2+} = 64.0\text{ mg/L}$, $\text{Mg}^{2+} = 19.2\text{ mg/L}$, $\text{HCO}_3^- = 183.0\text{ mg/L}$, $\text{SO}_4^{2-} = 48.0\text{ mg/L}$, and $\text{Cl}^- = 28.4\text{ mg/L}$. Calculate (a) Total Hardness ($\text{TH}$), (b) Total Alkalinity ($\text{Alk}$), (c) Temporary/Carbonate Hardness ($\text{CH}$), and (d) Permanent/Non-Carbonate Hardness ($\text{NCH}$), all in $\text{mg/L as CaCO}_3$.
>
> **Basis:** $EW_{\text{CaCO}_3} = 100.09/2 = 50.045\text{ g/eq}$ ($\text{mg/meq}$); at $p\text{H} = 7.5$, $\text{CO}_3^{2-}$ and $\text{OH}^-$ contributions to alkalinity are negligible, so $\text{Alk} \approx [\text{HCO}_3^-]$.
>
> **Step 1. Convert hardness cations ($\text{Ca}^{2+}$ and $\text{Mg}^{2+}$) to $\text{meq/L}$ and $\text{mg/L as CaCO}_3$.**
> $$\text{Ca}^{2+}: \quad \frac{64.0\text{ mg/L}}{20.039\text{ mg/meq}} = 3.1938\text{ meq/L} \implies 3.1938\text{ meq/L} \times 50.045\frac{\text{mg CaCO}_3}{\text{meq}} = 159.83\text{ mg/L as CaCO}_3$$
> $$\text{Mg}^{2+}: \quad \frac{19.2\text{ mg/L}}{12.152\text{ mg/meq}} = 1.5799\text{ meq/L} \implies 1.5799\text{ meq/L} \times 50.045\frac{\text{mg CaCO}_3}{\text{meq}} = 79.07\text{ mg/L as CaCO}_3$$
> $$\text{TH} = 159.83\text{ mg/L} + 79.07\text{ mg/L} = 238.90\text{ mg/L as CaCO}_3$$
>
> **Step 2. Convert bicarbonate alkalinity ($\text{HCO}_3^-$) to $\text{mg/L as CaCO}_3$.**
> $$\text{Alk} = \frac{183.0\text{ mg/L}}{61.017\text{ mg/meq}} \times 50.045\frac{\text{mg CaCO}_3}{\text{meq}} = 2.9992\text{ meq/L} \times 50.045 = 150.09\text{ mg/L as CaCO}_3$$
>
> **Step 3. Partition $\text{TH}$ into Carbonate ($\text{CH}$) and Non-Carbonate ($\text{NCH}$) hardness.**
> Since $\text{Alk} = 150.09\text{ mg/L} < \text{TH} = 238.90\text{ mg/L}$:
> $$\text{CH} = \min(\text{TH}, \text{Alk}) = 150.09\text{ mg/L as CaCO}_3$$
> $$\text{NCH} = \text{TH} - \text{CH} = 238.90\text{ mg/L} - 150.09\text{ mg/L} = 88.81\text{ mg/L as CaCO}_3$$
> *(Check with board rounding $EW_{\text{CaCO}_3} = 50$, $EW_{\text{Ca}} = 20$, $EW_{\text{Mg}} = 12.15$, $EW_{\text{HCO}_3} = 61$: $\text{TH} = 239.0\text{ mg/L}$, $\text{CH} = 150.0\text{ mg/L}$, $\text{NCH} = 89.0\text{ mg/L}$—within $0.2\%$.)*
>
> **Step 4. Electroneutrality sanity check.**
> $$\text{Anions} = 2.9992\text{ (HCO}_3^-) + \frac{48.0}{48.032}\text{ (SO}_4^{2-}) + \frac{28.4}{35.453}\text{ (Cl}^-) = 4.7996\text{ meq/L}$$
> Hardness cations supply $3.1938 + 1.5799 = 4.7737\text{ meq/L}$; the small $0.0259\text{ meq/L}$ balance is trace $\text{Na}^+$ ($0.60\text{ mg/L}$).
>
> > [!success] Answer
> > (a) $\text{TH} = 238.9\text{ mg/L as CaCO}_3$ (Very Hard); (b) $\text{Alk} = 150.1\text{ mg/L as CaCO}_3$; (c) Temporary $\text{CH} = 150.1\text{ mg/L as CaCO}_3$; (d) Permanent $\text{NCH} = 88.8\text{ mg/L as CaCO}_3$.

---

## 2. Industrial and Boiler Water Treatment

Untreated hard or oxygenated water destroys heat-transfer equipment and steam generators through two opposing failures: **mineral scale deposition** (insulating the metal wall and causing tube overheating) and **electrochemical corrosion** (pitting and thinning the metal). Industrial water treatment removes hardness, dissolved solids, and corrosive gases before feedwater enters the boiler *(MESL Roadmap, Section 10.7, p. 577)*.

### 2.1 Scale formation and heat-transfer degradation

Unlike most salts, $\text{CaCO}_3$ and $\text{CaSO}_4$ exhibit **inverse solubility**: their solubility decreases as temperature increases. When hard water contacts a hot boiler tube or steam heating coil, $\text{CaCO}_3$ and $\text{CaSO}_4$ crystallize directly onto the metal surface. Because mineral scale has a very low thermal conductivity ($k_{\text{scale}} \approx 0.5\text{–}2.0\text{ W/(m}\cdot\text{K)}$ compared with $\sim 45\text{ W/(m}\cdot\text{K)}$ for carbon steel), even a thin $1\text{ mm}$ layer adds substantial fouling resistance $R_f = \delta_{\text{scale}} / k_{\text{scale}}$ in series with convective resistances:

$$\frac{1}{U_{\text{fouled}}} = \frac{1}{U_{\text{clean}}} + R_f = \frac{1}{U_{\text{clean}}} + \frac{\delta_{\text{scale}}}{k_{\text{scale}}}$$

> [!tip] Quick fact
> **Steam-Coil $U$ Selection & Soft Water Practice:**
> - When a published overall heat transfer coefficient $U$ for a steam coil in an aqueous solution spans a wide range (such as $550\text{–}1300\text{ W/(m}^2\cdot{}^\circ\text{C)}$), designers use the **lower end** whenever **scaling or fouling** of the coil is expected.
> - Steam coils heating a **corrosive solution** should enter and leave through the **top of the tank** rather than the side wall so that joints and stuffing boxes stay above the liquid level and avoid leaks.
> - **Soft water** is used in **automobile radiators** and boiler makeup to prevent carbonate/sulfate scaling inside narrow cooling passages and heat-transfer tubes.

### 2.2 External softening and demineralization processes

1. **Lime-Soda Softening ($\text{Ca(OH)}_2 + \text{Na}_2\text{CO}_3$):**
   Hydrated lime ($\text{Ca(OH)}_2$) neutralizes free $\text{CO}_2$, converts bicarbonates to insoluble $\text{CaCO}_3$, and precipitates magnesium as $\text{Mg(OH)}_2(s)$ at $p\text{H} > 10.5$. Soda ash ($\text{Na}_2\text{CO}_3$) supplies carbonate ions to precipitate **non-carbonate calcium hardness** ($\text{CaSO}_4, \text{CaCl}_2$) without adding hardness cations:

   $$\text{CO}_2 + \text{Ca(OH)}_2 \to \text{CaCO}_3(s)\downarrow + \text{H}_2\text{O}$$

   $$\text{Ca(HCO}_3)_2 + \text{Ca(OH)}_2 \to 2\text{CaCO}_3(s)\downarrow + 2\text{H}_2\text{O}$$

   $$\text{Mg(HCO}_3)_2 + 2\text{Ca(OH)}_2 \to 2\text{CaCO}_3(s)\downarrow + \text{Mg(OH)}_2(s)\downarrow + 2\text{H}_2\text{O}$$

   $$\text{MgSO}_4 + \text{Ca(OH)}_2 \to \text{Mg(OH)}_2(s)\downarrow + \text{CaSO}_4$$

   $$\text{CaSO}_4 + \text{Na}_2\text{CO}_3 \to \text{CaCO}_3(s)\downarrow + \text{Na}_2\text{SO}_4$$

   Because removing $\text{Mg}^{2+}$ non-carbonate hardness via lime generates an equivalent of $\text{CaSO}_4$, **total theoretical equivalents** required per liter are:

   $$\text{Lime (meq/L)} = [\text{CO}_2] + [\text{Alk}] + [\text{Mg}^{2+}]$$

   $$\text{Soda Ash (meq/L)} = [\text{NCH}] = \max(0,\ [\text{TH}] - [\text{Alk}])$$

   Cold lime-soda softening typically leaves $30\text{–}50\text{ mg/L as CaCO}_3$ residual hardness (hot lime-soda at $\sim 100\ ^\circ\text{C}$ reaches $\sim 15\text{–}25\text{ mg/L}$).

2. **Sodium-Zeolite Ion Exchange:**
   Hard water flows through a bed of sodium-form cation-exchange resin ($\text{Na}_2\text{Z}$), swapping $\text{Ca}^{2+}$ and $\text{Mg}^{2+}$ for soluble $\text{Na}^+$ down to $< 2\text{ mg/L as CaCO}_3$:

   $$\text{Na}_2\text{Z} + \text{Ca}^{2+} \rightleftharpoons \text{CaZ} + 2\text{Na}^+$$

   When exhausted, the bed is **regenerated** with concentrated $\text{NaCl}$ brine ($8\text{–}12\%$) to reverse the equilibrium. **Limitation:** sodium-zeolite removes hardness ($M^{2+}$), not TDS or alkalinity; dissolved $\text{NaHCO}_3$ passes into the boiler and can raise boiler alkalinity.

3. **Two-Bed Demineralization (Deionization):**
   High-pressure boilers require virtually zero TDS and zero silica ($\text{SiO}_2$). A **strong-acid cation (SAC)** resin in $\text{H}^+$ form exchanges all cations ($\text{Ca}^{2+}, \text{Mg}^{2+}, \text{Na}^+$) for $\text{H}^+$ (regenerated with $\text{H}_2\text{SO}_4$ or $\text{HCl}$); a **strong-base anion (SBA)** resin in $\text{OH}^-$ form exchanges all anions ($\text{Cl}^-, \text{SO}_4^{2-}, \text{HCO}_3^-, \text{HSiO}_3^-$) for $\text{OH}^-$ (regenerated with $\text{NaOH}$). The released $\text{H}^+$ and $\text{OH}^-$ combine into pure $\text{H}_2\text{O}$.

4. **Reverse Osmosis (RO):**
   Applying hydraulic pressure **greater than the osmotic pressure ($\Delta P > \Pi$)** across a semipermeable polyamide membrane forces water from the salty feed side to the permeate side while rejecting $95\text{–}99\%$ of dissolved ions, organics, and silica. RO is often installed ahead of a mixed-bed polisher to cut acid/caustic regenerant consumption by $> 90\%$.

### 2.3 Aeration vs. deaeration and oxygen scavenging

> [!warning] Critical Distinction: Aeration vs. Deaeration
> - **Aeration** exposes raw water to air (cascades, spray towers, packed strippers) to strip volatile **$\text{CO}_2$ and $\text{H}_2\text{S}$** and oxidize dissolved iron ($\text{Fe}^{2+} \to \text{Fe(OH)}_3\downarrow$). Because aeration **saturates water with $\text{O}_2$**, it is a raw-water pretreatment step, never final boiler feedwater conditioning.
> - **Deaeration** strips **dissolved $\text{O}_2$** (and remaining $\text{CO}_2$) from boiler feedwater before the boiler economizer. Dissolved $\text{O}_2$ and $\text{CO}_2$ make water strongly corrosive, reacting with steel to form iron oxide tubercles (**oxygen pitting**; cross-link [[M1C.5 Electrochemistry and Corrosion]]).

A **mechanical (thermal) deaerator** sprays feedwater into a steam-filled vessel at saturation temperature ($\sim 105\text{–}115\ ^\circ\text{C}$), where gas solubility drops near zero according to Henry's law and vents $\text{O}_2$ down to $\le 7\text{ }\mu\text{g/L}$ ($\text{ppb}$) (cross-link [[P4C.3 Steam Generators (Boilers)]]). Residual trace $\text{O}_2$ is eliminated with **chemical oxygen scavengers**:

- **Sodium sulfite ($\text{Na}_2\text{SO}_3$, low-to-medium pressure boilers $< 6\text{ MPa}$):**

  $$2\text{Na}_2\text{SO}_3 + \text{O}_2 \to 2\text{Na}_2\text{SO}_4$$

  Stoichiometrically requires $2(126.04)/32.00 = 7.88\text{ mg Na}_2\text{SO}_3$ per $\text{mg O}_2$ (dosed at $10\text{–}20\%$ excess); increases boiler water TDS via $\text{Na}_2\text{SO}_4$.

- **Hydrazine ($\text{N}_2\text{H}_4$, high-pressure boilers):**

  $$\text{N}_2\text{H}_4 + \text{O}_2 \to \text{N}_2(g)\uparrow + 2\text{H}_2\text{O}(l)$$

  Stoichiometrically requires $32.05/32.00 = 1.00\text{ mg N}_2\text{H}_4$ per $\text{mg O}_2$ and **adds zero dissolved solids** (and passivates steel by reducing $\text{Fe}_2\text{O}_3$ to protective $\text{Fe}_3\text{O}_4$).[^oxygen-scavengers]

### 2.4 Blowdown, foaming, priming, and caustic embrittlement

As pure steam ($S$, $C_S \approx 0$) evaporates from a boiler drum, dissolved solids carried in by feedwater ($F$, concentration $C_F$) remain behind and concentrate in the drum water ($C_B$). Discharging a controlled **blowdown** stream ($B$) holds drum TDS below the maximum allowable limit $C_B$. By steady-state water and salt mass balances ($F = S + B$ and $F C_F = B C_B$):

$$\text{COC} = \frac{C_B}{C_F} = \frac{F}{B}, \qquad \%B = \frac{B}{F} \times 100\% = \frac{C_F}{C_B} \times 100\%, \qquad B = S\left(\frac{C_F}{C_B - C_F}\right)$$

where $\text{COC}$ is the **Cycles of Concentration**. Three classic boiler-drum failures arise when internal chemistry or blowdown control fails *(MESL Roadmap, Section 10.7, p. 577)*:

| Failure Mode | Mechanism & Symptoms | Prevention |
|---|---|---|
| **Foaming** | Persistent small bubbles form a froth layer on the drum water surface due to high TDS, suspended solids, oils/grease, or excess alkalinity. | Maintain blowdown within TDS limit; remove oil from condensate return; dose antifoam agents. |
| **Priming** | Violent boiling carries slugs of liquid water (with dissolved salts) directly into the steam header and can damage superheaters and turbine blades. | Control water level, avoid sudden load surges, use steam separators/dry pipes, and prevent foaming. |
| **Caustic Embrittlement** | Concentrated $\text{NaOH}$ collects in stressed crevices (riveted seams, rolled tube ends) and triggers intergranular **stress-corrosion cracking (SCC)** of steel. | Maintain coordinated phosphate-$p\text{H}$ control (avoiding free $\text{NaOH}$), add $\text{NaNO}_3$ or maintain $\text{Na}_2\text{SO}_4/\text{NaOH}$ ratio, and use stress-relieved welded drums. |

![[chem-8-02-water-treatment-train.png|520]]
*Left: end-to-end industrial and boiler feedwater treatment train separating raw-water aeration from boiler-feed deaeration and blowdown control. Right: degradation of steam-coil overall heat transfer coefficient $U$ from $1300\text{ W/(m}^2\cdot{}^\circ\text{C)}$ toward the fouled lower end ($550\text{ W/(m}^2\cdot{}^\circ\text{C)}$) as scale thickness grows.*

> [!example] Worked Example 2. Lime-Soda Softening Stoichiometry
> *(Board-format chemical treatment example aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> An industrial plant softens $Q = 2,400\text{ m}^3/\text{day}$ of raw water containing $\text{CO}_2 = 22.0\text{ mg/L}$, $\text{Ca}^{2+} = 80.0\text{ mg/L}$, $\text{Mg}^{2+} = 24.3\text{ mg/L}$, and $\text{HCO}_3^- = 244.0\text{ mg/L}$. Using $90\%$ pure hydrated lime ($\text{Ca(OH)}_2$, $M = 74.09\text{ g/mol}$) and $98\%$ pure soda ash ($\text{Na}_2\text{CO}_3$, $M = 105.99\text{ g/mol}$), find the theoretical daily commercial mass ($\text{kg/day}$) of lime and soda ash required.
>
> **Basis:** Complete stoichiometric precipitation without excess lime; $Q = 2,400\text{ m}^3/\text{day} = 2.40 \times 10^6\text{ L/day}$; $EW_{\text{CO}_2} = 44.01/2 = 22.005\text{ mg/meq}$, $EW_{\text{Ca(OH)}_2} = 74.093/2 = 37.047\text{ mg/meq}$, $EW_{\text{Na}_2\text{CO}_3} = 105.989/2 = 52.995\text{ mg/meq}$.
>
> **Step 1. Express all reacting species in $\text{meq/L}$.**
> $$[\text{CO}_2] = \frac{22.0\text{ mg/L}}{22.005\text{ mg/meq}} = 0.9998\text{ meq/L}$$
> $$[\text{Ca}^{2+}] = \frac{80.0\text{ mg/L}}{20.039\text{ mg/meq}} = 3.9922\text{ meq/L}$$
> $$[\text{Mg}^{2+}] = \frac{24.3\text{ mg/L}}{12.152\text{ mg/meq}} = 1.9996\text{ meq/L}$$
> $$[\text{Alk}] = [\text{HCO}_3^-] = \frac{244.0\text{ mg/L}}{61.017\text{ mg/meq}} = 3.9989\text{ meq/L}$$
> Total Hardness $= 3.9922 + 1.9996 = 5.9918\text{ meq/L}$ ($299.86\text{ mg/L as CaCO}_3$).
>
> **Step 2. Compute hydrated lime ($\text{Ca(OH)}_2$) demand.**
> $$\text{Lime eq} = [\text{CO}_2] + [\text{Alk}] + [\text{Mg}^{2+}] = 0.9998 + 3.9989 + 1.9996 = 6.9982\text{ meq/L}$$
> $$\text{Pure Ca(OH)}_2 = 6.9982\text{ meq/L} \times 37.047\frac{\text{mg}}{\text{meq}} = 259.26\text{ mg/L}$$
> $$\dot{m}_{\text{lime, pure}} = \frac{(259.26\text{ mg/L})(2.40 \times 10^6\text{ L/day})}{10^6\text{ mg/kg}} = 622.23\text{ kg/day}$$
> $$\dot{m}_{\text{lime, 90\%}} = \frac{622.23\text{ kg/day}}{0.90} = 691.36\text{ kg/day}$$
>
> **Step 3. Compute soda ash ($\text{Na}_2\text{CO}_3$) demand for non-carbonate hardness.**
> $$\text{NCH} = \text{TH} - \text{Alk} = 5.9918\text{ meq/L} - 3.9989\text{ meq/L} = 1.9929\text{ meq/L}$$
> $$\text{Pure Na}_2\text{CO}_3 = 1.9929\text{ meq/L} \times 52.995\frac{\text{mg}}{\text{meq}} = 105.61\text{ mg/L}$$
> $$\dot{m}_{\text{soda, pure}} = \frac{(105.61\text{ mg/L})(2.40 \times 10^6\text{ L/day})}{10^6\text{ mg/kg}} = 253.47\text{ kg/day}$$
> $$\dot{m}_{\text{soda, 98\%}} = \frac{253.47\text{ kg/day}}{0.98} = 258.65\text{ kg/day}$$
>
> > [!success] Answer
> > Commercial hydrated lime ($90\%$ pure) required $= 691.4\text{ kg/day}$; commercial soda ash ($98\%$ pure) required $= 258.7\text{ kg/day}$.

> [!example] Worked Example 3. Sodium-Zeolite Ion-Exchange Capacity and Regeneration
> *(Board-format ion-exchange sizing example aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> A sodium-zeolite softener treats $Q = 15.0\text{ m}^3/\text{h}$ of water with $\text{TH} = 250\text{ mg/L as CaCO}_3$. The column holds $V_{\text{resin}} = 2.40\text{ m}^3$ of cation resin rated at an operating capacity of $45.0\text{ kg CaCO}_3/\text{m}^3$ resin, and regenerates at a salt dosage of $120\text{ kg NaCl}/\text{m}^3$ resin using $10\%\text{ w/w}$ brine ($\rho = 1.07\text{ kg/L}$). Find (a) total hardness removed per cycle ($\text{kg as CaCO}_3$), (b) treated water volume ($\text{m}^3$) and run time ($\text{h}$) between regenerations, and (c) $\text{NaCl}$ mass ($\text{kg}$) and $10\%$ brine volume ($\text{L}$) required per regeneration.
>
> **Basis:** $250\text{ mg/L as CaCO}_3 = 0.250\text{ kg CaCO}_3/\text{m}^3$ water; complete breakthrough occurs at rated resin capacity.
>
> **Step 1. Total hardness removal capacity per cycle.**
> $$C_{\text{cycle}} = V_{\text{resin}} \times \text{Capacity} = (2.40\text{ m}^3)\left(45.0\frac{\text{kg CaCO}_3}{\text{m}^3}\right) = 108.0\text{ kg as CaCO}_3$$
>
> **Step 2. Volume of water softened and service run time.**
> $$V_{\text{water}} = \frac{C_{\text{cycle}}}{\text{TH}} = \frac{108.0\text{ kg CaCO}_3}{0.250\text{ kg CaCO}_3/\text{m}^3} = 432.0\text{ m}^3$$
> $$t_{\text{run}} = \frac{V_{\text{water}}}{Q} = \frac{432.0\text{ m}^3}{15.0\text{ m}^3/\text{h}} = 28.8\text{ h}$$
>
> **Step 3. Regenerant $\text{NaCl}$ mass and $10\%$ brine volume.**
> $$m_{\text{NaCl}} = (2.40\text{ m}^3)\left(120\frac{\text{kg NaCl}}{\text{m}^3}\right) = 288.0\text{ kg NaCl}$$
> $$m_{\text{brine}} = \frac{288.0\text{ kg}}{0.10} = 2,880\text{ kg brine}$$
> $$V_{\text{brine}} = \frac{2,880\text{ kg}}{1.07\text{ kg/L}} = 2,691.6\text{ L} \approx 2.69\text{ m}^3$$
> *(Sanity check: Actual salt consumption is $288.0/108.0 = 2.67\text{ kg NaCl/kg CaCO}_3$, about $2.3\times$ the stoichiometric minimum $2(58.44)/100.09 = 1.17\text{ kg NaCl/kg CaCO}_3$—typical excess needed to drive regeneration equilibrium.)*
>
> > [!success] Answer
> > (a) $108.0\text{ kg as CaCO}_3$; (b) $432.0\text{ m}^3$ treated over $28.8\text{ h}$; (c) $288.0\text{ kg NaCl}$ delivered as $2,692\text{ L}$ ($2.69\text{ m}^3$) of $10\%$ brine.

> [!example] Worked Example 4. Boiler Blowdown TDS Balance and Sulfite Scavenging
> *(Board-format boiler water balance aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> A steam boiler delivers $S = 20,000\text{ kg/h}$ of dry saturated steam using feedwater with $\text{TDS}_F = 180\text{ mg/L}$. To prevent scale and foaming, boiler drum water must not exceed $\text{TDS}_B = 2,400\text{ mg/L}$. After thermal deaeration, the feedwater retains $0.050\text{ mg/L}$ of dissolved $\text{O}_2$, which is scavenged with $\text{Na}_2\text{SO}_3$ ($M = 126.04\text{ g/mol}$) at $10\%$ excess. Find (a) Cycles of Concentration ($\text{COC}$) and percent blowdown, (b) blowdown rate $B$ and feedwater rate $F$ in $\text{kg/h}$, and (c) the required $\text{Na}_2\text{SO}_3$ dosing rate in $\text{g/h}$.
>
> **Basis:** Steady-state mass balance with zero salt carryover in steam ($C_S = 0$); feedwater density $\approx 1.0\text{ kg/L}$ for ppm/mg-per-kg equivalence; $2\text{Na}_2\text{SO}_3 + \text{O}_2 \to 2\text{Na}_2\text{SO}_4$.
>
> **Step 1. Cycles of Concentration ($\text{COC}$) and percent blowdown.**
> $$\text{COC} = \frac{C_B}{C_F} = \frac{2,400\text{ mg/L}}{180\text{ mg/L}} = 13.33$$
> $$\%B = \frac{C_F}{C_B} \times 100\% = \frac{180}{2,400} \times 100\% = 7.50\%\text{ of feedwater}$$
>
> **Step 2. Blowdown rate $B$ and feedwater flow $F$.**
> $$B = S\left(\frac{C_F}{C_B - C_F}\right) = (20,000\text{ kg/h})\left(\frac{180}{2,400 - 180}\right) = (20,000)\left(\frac{180}{2,220}\right) = 1,621.6\text{ kg/h}$$
> $$F = S + B = 20,000\text{ kg/h} + 1,621.6\text{ kg/h} = 21,621.6\text{ kg/h}$$
> *(Check: $B/F = 1,621.6 / 21,621.6 = 0.0750 = 7.50\%$.)*
>
> **Step 3. Oxygen mass rate and $\text{Na}_2\text{SO}_3$ dosing rate ($10\%$ excess).**
> $$\dot{m}_{\text{O}_2} = (21,621.6\text{ kg/h})\left(0.050 \times 10^{-6}\frac{\text{kg O}_2}{\text{kg water}}\right) = 1.081 \times 10^{-3}\text{ kg/h} = 1.081\text{ g O}_2/\text{h}$$
> Stoichiometric ratio from $2\text{Na}_2\text{SO}_3 + \text{O}_2 \to 2\text{Na}_2\text{SO}_4$:
> $$\frac{2 M_{\text{Na}_2\text{SO}_3}}{M_{\text{O}_2}} = \frac{2(126.043)}{31.999} = 7.878\frac{\text{g Na}_2\text{SO}_3}{\text{g O}_2}$$
> $$\dot{m}_{\text{Na}_2\text{SO}_3,\text{ 10\% excess}} = (1.081\text{ g O}_2/\text{h})(7.878)(1.10) = 9.37\text{ g/h}\ (0.225\text{ kg/day})$$
>
> > [!success] Answer
> > (a) $\text{COC} = 13.33$, blowdown $= 7.50\%$ of feedwater; (b) $B = 1,622\text{ kg/h}$, $F = 21,622\text{ kg/h}$; (c) $\dot{m}_{\text{Na}_2\text{SO}_3} = 9.37\text{ g/h}$.

---

## 3. Wastewater Quality: DO, BOD, COD, and Solids

Industrial and municipal discharges deplete receiving-water oxygen when aerobic bacteria consume organic pollutants faster than atmospheric reaeration can replenish $\text{O}_2$. Wastewater characterization quantifies oxygen demand, oxygen balance, and solid residues *(MESL Roadmap, Section 10.7, p. 577)*.

### 3.1 Dissolved Oxygen (DO) and the Streeter-Phelps oxygen sag curve

> [!info] Dissolved Oxygen (DO) and deficit ($D$)
> **Dissolved Oxygen ($\text{DO}$)** is the concentration of molecular $\text{O}_2$ physically dissolved in water. Saturation solubility ($\text{DO}_{\text{sat}}$) decreases as temperature or salinity rises ($\text{DO}_{\text{sat}} \approx 9.09\text{ mg/L}$ at $20\ ^\circ\text{C}$ and $1\text{ atm}$, versus $7.56\text{ mg/L}$ at $30\ ^\circ\text{C}$). **Oxygen deficit** is $D = \text{DO}_{\text{sat}} - \text{DO}$.
>
> Units: $\text{mg/L}$
>
> *(MESL Roadmap, Section 10.7, p. 577)*

When wastewater mixes with a river at $t = 0$ (assuming complete instantaneous mixing):

$$\text{DO}_0 = \frac{Q_w \text{DO}_w + Q_r \text{DO}_r}{Q_w + Q_r}, \qquad \text{BOD}_{5,0} = \frac{Q_w \text{BOD}_{5,w} + Q_r \text{BOD}_{5,r}}{Q_w + Q_r}, \qquad D_0 = \text{DO}_{\text{sat}} - \text{DO}_0$$

Downstream, bacterial oxidation removes $\text{O}_2$ at a first-order **deoxygenation rate** $k_d$ while atmospheric surface transfer adds $\text{O}_2$ at a **reaeration rate** $k_r$ proportional to $D$. Integrating $dD/dt = k_d L(t) - k_r D(t)$ gives the **Streeter-Phelps oxygen sag equation** (for $k_r \ne k_d$):

$$D(t) = \frac{k_d L_0}{k_r - k_d}\left(e^{-k_d t} - e^{-k_r t}\right) + D_0 e^{-k_r t}$$

Setting $dD/dt = 0$ locates the **critical time $t_c$** where $\text{DO}(t)$ hits its minimum ($\text{DO}_{\min} = \text{DO}_{\text{sat}} - D_c$):

$$t_c = \frac{1}{k_r - k_d}\ln\!\left[\frac{k_r}{k_d}\left(1 - \frac{D_0(k_r - k_d)}{k_d L_0}\right)\right], \qquad D_c = \frac{k_d L_0}{k_r}e^{-k_d t_c}$$

and the downstream distance to the critical sag point is $x_c = v_{\text{river}} \cdot t_c$.

![[chem-8-03-do-sag-curve.png|520]]
*Streeter-Phelps oxygen sag curve for Worked Example 6: deoxygenation dominates upstream of $t_c = 2.36\text{ d}$ ($x_c = 81.4\text{ km}$) and pushes $\text{DO}_{\min} = 3.80\text{ mg/L}$ below the $5.0\text{ mg/L}$ aquatic threshold before reaeration restores the stream.*

### 3.2 Biochemical Oxygen Demand ($\text{BOD}_5$) vs. Chemical Oxygen Demand (COD)

> [!info] Biochemical Oxygen Demand ($\text{BOD}_5$)
> **$\text{BOD}_5$** is the mass of dissolved oxygen per liter consumed by aerobic microorganisms while oxidizing biodegradable organic matter over a **5-day incubation at $20\ ^\circ\text{C}$** in the dark (excluding photosynthetic $\text{O}_2$ production).
>
> Unseeded: $\text{BOD}_5 = \dfrac{\text{DO}_i - \text{DO}_f}{P}$; $\quad$ Seeded: $\text{BOD}_5 = \dfrac{(\text{DO}_i - \text{DO}_f) - (B_i - B_f)(1 - P)}{P}$
>
> where $P = V_{\text{sample}} / V_{\text{bottle}}$ ($V_{\text{bottle}} = 300\text{ mL}$ standard).
>
> *(MESL Roadmap, Section 10.7, p. 577)*

Because organic oxidation follows first-order kinetics ($\text{BOD}_t = L_0(1 - e^{-k t})$), the **ultimate carbonaceous BOD ($L_0$)** relates to $\text{BOD}_5$ via:

$$L_0 = \frac{\text{BOD}_5}{1 - e^{-5k}}$$

where $k$ is the base-$e$ deoxygenation constant ($\text{d}^{-1}$).[^bod-base]

> [!info] Chemical Oxygen Demand (COD)
> **$\text{COD}$** is the oxygen equivalent of organic matter oxidized by a strong chemical oxidant—standardly **potassium dichromate ($\text{K}_2\text{Cr}_2\text{O}_7$)** in boiling $50\%\text{ H}_2\text{SO}_4$ with $\text{Ag}_2\text{SO}_4$ catalyst over a $2\text{ h}$ reflux.
>
> Units: $\text{mg/L}$
>
> *(MESL Roadmap, Section 10.7, p. 577)*

| Parameter | Oxidant & Time | Organics Measured | Typical Ratio & Interpretation |
|---|---|---|---|
| **$\text{BOD}_5$** | Aerobic microbes, $5\text{ d}$ at $20\ ^\circ\text{C}$ | Biodegradable fraction only ($\sim 65\text{–}70\%$ of $L_0$) | Valid if $\text{DO}$ drop $\ge 2\text{ mg/L}$ and residual $\text{DO}_f \ge 1\text{ mg/L}$ |
| **$\text{COD}$** | Boiling $\text{K}_2\text{Cr}_2\text{O}_7 / \text{H}_2\text{SO}_4$, $2\text{ h}$ | Biodegradable + most non-biodegradable organics | Always **$\text{COD} \ge \text{BOD}_5$**; $\text{BOD}_5/\text{COD} \approx 0.4\text{–}0.8$ (domestic), $< 0.2$ (recalcitrant industrial) |

### 3.3 Biosolids, solids fractions, and landfill leachates

> [!info] Biosolids and landfill leachates
> - **Biosolids** are nutrient-rich **organic solid waste produced from biological wastewater treatment processes** (such as activated-sludge settling and anaerobic digestion) that has been stabilized for land application or disposal.
> - **Landfill leachates** are **highly concentrated liquid wastes produced in landfills** as rainwater percolates through decomposing refuse, extracting high $\text{BOD/COD}$ organics, ammoniacal nitrogen, chlorides, and dissolved heavy metals.
>
> *(MESL Roadmap, Section 10.7, pp. 577–578)*

In wastewater solids analysis, drying a sample at $103\text{–}105\ ^\circ\text{C}$ gives **Total Solids ($\text{TS} = \text{TSS} + \text{TDS}$)**, and igniting the residue at $550\ ^\circ\text{C}$ separates **Volatile Solids ($\text{VS}$, organic fraction oxidized to $\text{CO}_2/\text{H}_2\text{O}$)** from **Fixed Solids ($\text{FS}$, inorganic ash)**. Note also that **decaying organic matter** under anaerobic conditions releases $\text{CH}_4$, $\text{NH}_3$, $\text{H}_2\text{S}$, and $\text{CO}_2$, whereas $\text{SO}_2$ originates from sulfur-bearing fuel combustion or sulfuric acid manufacturing rather than organic decay.

> [!example] Worked Example 5. Seeded $\text{BOD}_5$ Dilution and Ultimate BOD ($L_0$)
> *(Board-format wastewater analysis example aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> A $6.0\text{ mL}$ industrial wastewater sample is placed in a standard $300\text{ mL}$ BOD bottle and diluted with aerated, seeded water. Initial $\text{DO}_i = 8.60\text{ mg/L}$; after $5\text{ days}$ at $20\ ^\circ\text{C}$, $\text{DO}_f = 3.80\text{ mg/L}$. A blank bottle containing only the seeded dilution water drops from $B_i = 8.80\text{ mg/L}$ to $B_f = 8.10\text{ mg/L}$. Determine (a) the dilution factor $P$, (b) $\text{BOD}_5$, and (c) the ultimate carbonaceous BOD ($L_0$) if the first-order base-$e$ rate constant is $k = 0.23\text{ d}^{-1}$.
>
> **Basis:** Standard $300\text{ mL}$ BOD bottle at $20\ ^\circ\text{C}$; sample depletion $\Delta\text{DO} = 4.80\text{ mg/L} \ge 2.0\text{ mg/L}$ and $\text{DO}_f = 3.80\text{ mg/L} \ge 1.0\text{ mg/L}$ (valid test).
>
> **Step 1. Compute dilution fraction $P$.**
> $$P = \frac{V_{\text{sample}}}{V_{\text{bottle}}} = \frac{6.0\text{ mL}}{300\text{ mL}} = 0.0200$$
>
> **Step 2. Compute seeded $\text{BOD}_5$.**
> $$\text{BOD}_5 = \frac{(\text{DO}_i - \text{DO}_f) - (B_i - B_f)(1 - P)}{P}$$
> $$\text{BOD}_5 = \frac{(8.60 - 3.80)\text{ mg/L} - (8.80 - 8.10)\text{ mg/L} \times (1 - 0.0200)}{0.0200}$$
> $$\text{BOD}_5 = \frac{4.80\text{ mg/L} - (0.70\text{ mg/L})(0.9800)}{0.0200} = \frac{4.114\text{ mg/L}}{0.0200} = 205.70\text{ mg/L}$$
>
> **Step 3. Convert $\text{BOD}_5$ to ultimate BOD ($L_0$).**
> $$L_0 = \frac{\text{BOD}_5}{1 - e^{-k(5\text{ d})}} = \frac{205.70\text{ mg/L}}{1 - e^{-(0.23)(5)}} = \frac{205.70\text{ mg/L}}{1 - e^{-1.15}} = \frac{205.70}{1 - 0.31664} = 301.01\text{ mg/L}$$
>
> > [!success] Answer
> > (a) $P = 0.0200$; (b) $\text{BOD}_5 = 205.7\text{ mg/L}$; (c) $L_0 = 301.0\text{ mg/L}$.

> [!example] Worked Example 6. Streeter-Phelps Critical Deficit and Minimum Downstream DO
> *(Board-format river oxygen sag example aligned to MESL Roadmap, Section 10.7, p. 577)*
>
> A wastewater treatment effluent ($Q_w = 0.30\text{ m}^3/\text{s}$, $\text{BOD}_{5,w} = 110\text{ mg/L}$, $\text{DO}_w = 2.0\text{ mg/L}$) discharges into a river ($Q_r = 2.20\text{ m}^3/\text{s}$, $\text{BOD}_{5,r} = 2.0\text{ mg/L}$, $\text{DO}_r = 8.5\text{ mg/L}$, mean velocity $v = 0.40\text{ m/s}$). At the stream temperature ($20\ ^\circ\text{C}$), $\text{DO}_{\text{sat}} = 9.09\text{ mg/L}$, $k_d = 0.25\text{ d}^{-1}$ (base $e$), and $k_r = 0.55\text{ d}^{-1}$ (base $e$). Find (a) the mixed initial $\text{DO}_0$, deficit $D_0$, and ultimate BOD $L_0$, (b) the critical time $t_c$ and downstream distance $x_c$, and (c) $D_c$ and $\text{DO}_{\min}$ (checking against a $5.0\text{ mg/L}$ minimum river standard).
>
> **Basis:** Complete instantaneous mixing at $x = 0$; $1\text{ day} = 86,400\text{ s}$; base-$e$ rate constants $k_d, k_r$.
>
> **Step 1. Compute mixed stream conditions ($Q_{\text{mix}} = 0.30 + 2.20 = 2.50\text{ m}^3/\text{s}$).**
> $$\text{DO}_0 = \frac{(0.30)(2.0) + (2.20)(8.5)}{2.50} = \frac{0.60 + 18.70}{2.50} = 7.720\text{ mg/L}$$
> $$D_0 = \text{DO}_{\text{sat}} - \text{DO}_0 = 9.09 - 7.720 = 1.370\text{ mg/L}$$
> $$\text{BOD}_{5,0} = \frac{(0.30)(110) + (2.20)(2.0)}{2.50} = \frac{33.0 + 4.40}{2.50} = 14.960\text{ mg/L}$$
> $$L_0 = \frac{\text{BOD}_{5,0}}{1 - e^{-5k_d}} = \frac{14.960\text{ mg/L}}{1 - e^{-(0.25)(5)}} = \frac{14.960}{1 - 0.28650} = 20.967\text{ mg/L}$$
>
> **Step 2. Solve for critical time $t_c$ and downstream distance $x_c$.**
> $$t_c = \frac{1}{k_r - k_d}\ln\!\left[\frac{k_r}{k_d}\left(1 - \frac{D_0(k_r - k_d)}{k_d L_0}\right)\right]$$
> $$t_c = \frac{1}{0.55 - 0.25}\ln\!\left[\frac{0.55}{0.25}\left(1 - \frac{1.370(0.30)}{(0.25)(20.967)}\right)\right] = \frac{1}{0.30}\ln\!\left[2.20(1 - 0.07841)\right]$$
> $$t_c = \frac{\ln(2.0275)}{0.30} = \frac{0.70680}{0.30} = 2.356\text{ days}$$
> $$x_c = v \cdot t_c = (0.40\text{ m/s})(2.356\text{ d})\left(\frac{86,400\text{ s}}{1\text{ d}}\right)\left(\frac{1\text{ km}}{1,000\text{ m}}\right) = 81.42\text{ km}$$
>
> **Step 3. Solve for critical deficit $D_c$ and minimum dissolved oxygen $\text{DO}_{\min}$.**
> $$D_c = \frac{k_d L_0}{k_r}e^{-k_d t_c} = \frac{(0.25)(20.967)}{0.55}e^{-(0.25)(2.356)} = (9.5305)(0.55488) = 5.288\text{ mg/L}$$
> $$\text{DO}_{\min} = \text{DO}_{\text{sat}} - D_c = 9.09\text{ mg/L} - 5.288\text{ mg/L} = 3.802\text{ mg/L}$$
> Since $3.80\text{ mg/L} < 5.0\text{ mg/L}$, the discharge **violates** the $5.0\text{ mg/L}$ aquatic standard.
>
> > [!success] Answer
> > (a) $\text{DO}_0 = 7.72\text{ mg/L}$, $D_0 = 1.37\text{ mg/L}$, $L_0 = 20.97\text{ mg/L}$; (b) $t_c = 2.36\text{ d}$ ($x_c = 81.4\text{ km}$); (c) $D_c = 5.29\text{ mg/L}$, $\text{DO}_{\min} = 3.80\text{ mg/L}$ (non-compliant).

---

## 4. Atmospheric, Soil, and Hazardous Waste Chemistry

Combustion stacks, vehicle exhaust, refrigerants, and industrial waste streams alter atmospheric and soil chemistry across distinct altitude zones. Separating tropospheric pollutants from stratospheric reactions is essential for emissions control and environmental compliance *(MESL Roadmap, Section 10.7, p. 578)*.

### 4.1 Dry air composition and atmospheric layers

| Component | Formula | Volume Fraction (Dry Air) | Molar Mass ($\text{g/mol}$) | Atmospheric Role |
|---|---|---|---|---|
| **Nitrogen** | $\text{N}_2$ | $78.08\%$ | $28.01$ | Inert diluent; forms thermal $\text{NO}_x$ above $\sim 1,500\text{ K}$ |
| **Oxygen** | $\text{O}_2$ | $20.95\%$ | $32.00$ | Oxidizer for combustion and respiration |
| **Argon** | $\text{Ar}$ | $0.93\%$ | $39.95$ | Non-reactive noble gas |
| **Carbon Dioxide** | $\text{CO}_2$ | $0.04\%$ ($\sim 420\text{ ppm}$) | $44.01$ | Baseline greenhouse gas and carbon-cycle species |

The **troposphere** ($0\text{–}12\text{ km}$) contains $\sim 80\%$ of atmospheric mass and all weather, smog, and acid-rain chemistry. Above the tropopause sits the **stratosphere** ($12\text{–}50\text{ km}$), where temperature rises with altitude because the protective **ozone layer ($\text{O}_3$)** absorbs solar UV-B and UV-C radiation *(MESL Roadmap, Section 10.7, p. 578)*.

### 4.2 Photochemical smog, acid rain, and flue-gas scrubbing

> [!info] Photochemical smog
> **Photochemical smog** consists primarily of **ground-level ozone ($\text{O}_3$) and peroxyacyl nitrates ($\text{PAN}$, $\text{RC(O)OONO}_2$)** formed when **nitrogen oxides ($\text{NO}_x$)** and volatile organic compounds (**VOCs**) react under sunlight ($h\nu$).
>
> *(MESL Roadmap, Section 10.7, p. 578)*

Photolysis of brown $\text{NO}_2$ ($\text{NO}_2 + h\nu \to \text{NO} + \text{O}\cdot$) followed by $\text{O}\cdot + \text{O}_2 + M \to \text{O}_3 + M$ builds up ground-level $\text{O}_3$; hydrocarbon radicals from VOCs convert $\text{NO}$ back to $\text{NO}_2$ and generate $\text{PAN}$ eye/lung irritants. Because $\text{NO}_x$ initiates the cycle, **nitrogen oxides ($\text{NO}_x$)** are the primary trigger of photochemical smog.

> [!info] Acid rain
> **Acid rain** ($p\text{H} < 5.0$, below unpolluted rain at $p\text{H} \approx 5.6$ from dissolved $\text{CO}_2$) consists of **weak solutions of sulfuric acid ($\text{H}_2\text{SO}_4$), hydrochloric acid ($\text{HCl}$), and nitric acid ($\text{HNO}_3$)** formed when stack $\text{SO}_x$, $\text{HCl}$, and $\text{NO}_x$ oxidize and dissolve in cloud droplets.
>
> *(MESL Roadmap, Section 10.7, p. 578)*

In coal- and heavy-oil-fired boilers (cross-link [[P3B.2 Combustion and Flue Gas Analysis]]), fuel sulfur oxidizes to $\text{SO}_2(g)$. **Wet limestone flue-gas desulfurization (FGD)** scrubs $\text{SO}_2$ from exhaust gas using a calcium carbonate slurry with forced air oxidation to produce commercial gypsum:

$$\text{SO}_2(g) + \text{CaCO}_3(s) + \frac{1}{2}\text{O}_2(g) + 2\text{H}_2\text{O}(l) \to \text{CaSO}_4\cdot 2\text{H}_2\text{O}(s) + \text{CO}_2(g)$$

> [!tip] Quick fact
> **Sulfuric Acid Plant Emissions:** Stack emissions from sulfuric acid plants contain $\text{SO}_2$, $\text{SO}_3$, and $\text{H}_2\text{SO}_4$ mist—**not** hydrogen sulfide ($\text{H}_2\text{S}$), which is a reduced sulfur compound from sour gas, geothermal steam, or anaerobic decay.

### 4.3 Stratospheric ozone depletion and greenhouse gases

Whereas tropospheric $\text{O}_3$ is a toxic smog pollutant, **stratospheric $\text{O}_3$** shields Earth from ultraviolet radiation. Chlorofluorocarbons (CFCs, such as $\text{CCl}_2\text{F}_2$ / R-12) are stable enough to diffuse into the stratosphere, where UV light breaks $\text{C–Cl}$ bonds to release chlorine radicals ($\cdot\text{Cl}$) that catalytically destroy $\text{O}_3$ *(MESL Roadmap, Section 10.7, p. 578)*:

$$\cdot\text{Cl} + \text{O}_3 \to \text{ClO}\cdot + \text{O}_2$$

$$\text{ClO}\cdot + \text{O} \to \cdot\text{Cl} + \text{O}_2$$

$$\text{Net: } \text{O}_3 + \text{O} \to 2\text{O}_2$$

Because $\cdot\text{Cl}$ is regenerated, a single chlorine atom destroys thousands of ozone molecules before termination.

Greenhouse gases (GHGs)—chiefly $\text{H}_2\text{O}$ vapor, $\text{CO}_2$, $\text{CH}_4$, $\text{N}_2\text{O}$, and fluorinated refrigerants—absorb outgoing longwave infrared radiation. An industrial plant's **carbon footprint** sums every emitted GHG weighted by its **100-year Global Warming Potential ($\text{GWP}_{100}$)** on a **carbon dioxide equivalent ($\text{CO}_2\text{e}$)** basis:

$$\text{CO}_2\text{e} = \sum_i m_i \times \text{GWP}_{100,i}$$

using IPCC AR5/AR6 typical values $\text{GWP}_{100}(\text{CO}_2) = 1$, $\text{GWP}_{100}(\text{CH}_4) \approx 28$, and $\text{GWP}_{100}(\text{N}_2\text{O}) \approx 273$ (exact values depend on the reporting inventory).

### 4.4 Philippine Clean Air Act (RA 8749) context

Republic Act No. 8749 (*Philippine Clean Air Act of 1999*, enacted June 23, 1999) governs air quality management through the Department of Environment and Natural Resources–Environmental Management Bureau (DENR-EMB) under the **"polluters must pay"** principle *(Capote & Mandawe IPE, pp. 203–219)*.[^ipe-chapter] Key engineering provisions include:

- **Criteria Ambient Air Quality Guidelines (Section 12):** Sets short- and long-term national limits for Total Suspended Particulates ($\text{TSP}$: $230\text{ }\mu\text{g/Ncm}$ $24\text{ h}$, $90\text{ }\mu\text{g/Ncm}$ $1\text{ yr}$), $\text{PM}_{10}$ ($150\text{ }\mu\text{g/Ncm}$ $24\text{ h}$, $60\text{ }\mu\text{g/Ncm}$ $1\text{ yr}$), $\text{SO}_2$ ($180\text{ }\mu\text{g/Ncm}$ $24\text{ h}$, $80\text{ }\mu\text{g/Ncm}$ $1\text{ yr}$), $\text{NO}_2$ ($150\text{ }\mu\text{g/Ncm}$ $24\text{ h}$), photochemical oxidants as $\text{O}_3$ ($140\text{ }\mu\text{g/Ncm}$ $1\text{ h}$, $60\text{ }\mu\text{g/Ncm}$ $8\text{ h}$), $\text{CO}$ ($35\text{ mg/Ncm}$ $1\text{ h}$, $10\text{ mg/Ncm}$ $8\text{ h}$), and $\text{Pb}$ *(Capote & Mandawe IPE, p. 208)*.
- **Stationary Source Limits for Steam Generators (Section 19):** Caps $\text{SO}_2$ from fuel-burning equipment at $1.5\text{ g/Ncm}$ (existing) and $0.7\text{ g/Ncm}$ (new), and $\text{NO}_x$ from fuel-burning steam generators at $1,500\text{ mg/Ncm}$ (existing), $1,000\text{ mg/Ncm}$ (new coal-fired), and $500\text{ mg/Ncm}$ (new oil-fired), alongside $500\text{ mg/Ncm}$ $\text{CO}$ and heavy-metal caps *(Capote & Mandawe IPE, pp. 210–211)*.
- **Ban on Incineration (Section 20):** Prohibits burning municipal, bio-medical, and hazardous wastes that emit poisonous and toxic fumes, directing facilities toward non-burn treatment technologies and ecological waste segregation *(Capote & Mandawe IPE, pp. 212–213)*.
- **ODS, GHGs, and POPs (Sections 29–32):** Phases out leaded gasoline and ozone-depleting substances (Montreal Protocol), assigns GHG monitoring to PAGASA/DENR under the UNFCCC, and requires national inventories of Persistent Organic Pollutants (dioxins, furans, PCBs) *(Capote & Mandawe IPE, pp. 205, 215)*.

### 4.5 Soil, hazardous waste remediation, and mycotoxins

Under RA 8749 Section 5(j) and industrial environmental engineering, **hazardous wastes** pose acute toxicity, corrosivity, reactivity/explosion risk, persistence against biodegradation, or groundwater contamination *(Capote & Mandawe IPE, p. 205; MESL Roadmap, Section 10.7, p. 578)*.

Double composite liners (HDPE geomembrane over compacted clay) isolate landfills and contaminated soil, routing **landfill leachates** to equalization, biological oxidation, and reverse-osmosis or advanced-oxidation polishing. When soil contamination cannot be isolated in place, physicochemical treatment removes or locks contaminants using soil vapor extraction for volatiles, chemical oxidation ($\text{H}_2\text{O}_2$, $\text{O}_3$, or permanganate), stabilization-solidification in Portland cement or pozzolan matrices for heavy metals, and non-burn thermal desorption compliant with RA 8749 Section 20. Aerobic bioremediation degrades petroleum hydrocarbons in situ; by contrast, inadequate moisture control in stored biomass or agricultural feed encourages fungal growth that generates **mycotoxins** (such as aflatoxins), which are **poisonous chemicals produced by molds** (fungi).

![[chem-8-04-atmospheric-chemistry-layers.png|520]]
*Left: vertical separation between tropospheric smog/acid-rain/greenhouse chemistry ($0\text{–}12\text{ km}$) and stratospheric $\text{O}_3$ UV shielding with CFC catalytic depletion ($12\text{–}50\text{ km}$). Right: dry-air volume composition and $\text{GWP}_{100}$ potency of $\text{CO}_2$, $\text{CH}_4$, and $\text{N}_2\text{O}$.*

> [!example] Worked Example 7. Wet Limestone $\text{SO}_2$ Scrubbing and Plant Carbon Footprint ($\text{CO}_2\text{e}$)
> *(Board-format emissions and GHG accounting example aligned to MESL Roadmap, Section 10.7, p. 578)*
>
> An industrial boiler burns $5,000\text{ kg/h}$ of coal containing $2.4\%$ sulfur by mass, with $95\%$ of the fuel sulfur oxidizing to $\text{SO}_2$ in the flue gas. A wet limestone FGD scrubber captures $92\%$ of incoming $\text{SO}_2$ via $\text{SO}_2 + \text{CaCO}_3 + \frac{1}{2}\text{O}_2 + 2\text{H}_2\text{O} \to \text{CaSO}_4\cdot 2\text{H}_2\text{O} + \text{CO}_2$. Alongside $12,800\text{ kg/h}$ of combustion $\text{CO}_2$ and the $\text{CO}_2$ released by the scrubber, the stack emits $1.2\text{ kg/h}$ of $\text{CH}_4$ ($\text{GWP}_{100} = 28$) and $0.18\text{ kg/h}$ of $\text{N}_2\text{O}$ ($\text{GWP}_{100} = 273$). Find (a) $\text{SO}_2$ mass flow before and after the scrubber ($\text{kg/h}$), (b) stoichiometric $\text{CaCO}_3$ consumed and gypsum ($\text{CaSO}_4\cdot 2\text{H}_2\text{O}$) formed ($\text{kg/h}$), and (c) total plant GHG footprint in $\text{kg CO}_2\text{e/h}$.
>
> **Basis:** $M_{\text{S}} = 32.065\text{ g/mol}$, $M_{\text{SO}_2} = 64.064\text{ g/mol}$, $M_{\text{CaCO}_3} = 100.087\text{ g/mol}$, $M_{\text{CaSO}_4\cdot 2\text{H}_2\text{O}} = 172.171\text{ g/mol}$, $M_{\text{CO}_2} = 44.010\text{ g/mol}$; $1:1:1:1$ molar stoichiometry in FGD.
>
> **Step 1. Compute $\text{SO}_2$ entering and leaving the scrubber.**
> $$\dot{m}_{\text{S, oxidized}} = (5,000\text{ kg coal/h})(0.024)(0.95) = 114.00\text{ kg S/h}$$
> $$\dot{n}_{\text{SO}_2,\text{ in}} = \frac{114.00\text{ kg S/h}}{32.065\text{ kg/kmol}} = 3.5553\text{ kmol SO}_2/\text{h}$$
> $$\dot{m}_{\text{SO}_2,\text{ in}} = (3.5553\text{ kmol/h})(64.064\text{ kg/kmol}) = 227.77\text{ kg SO}_2/\text{h}$$
> $$\dot{m}_{\text{SO}_2,\text{ out}} = (227.77\text{ kg/h})(1 - 0.92) = 18.22\text{ kg SO}_2/\text{h}$$
>
> **Step 2. Compute stoichiometric $\text{CaCO}_3$ consumed and gypsum formed.**
> $$\dot{n}_{\text{SO}_2,\text{ captured}} = (3.5553\text{ kmol/h})(0.92) = 3.2709\text{ kmol/h}$$
> $$\dot{m}_{\text{CaCO}_3} = (3.2709\text{ kmol/h})(100.087\text{ kg/kmol}) = 327.37\text{ kg CaCO}_3/\text{h}$$
> $$\dot{m}_{\text{gypsum}} = (3.2709\text{ kmol/h})(172.171\text{ kg/kmol}) = 563.15\text{ kg gypsum/h}$$
>
> **Step 3. Compute scrubber $\text{CO}_2$ and total $\text{CO}_2\text{e}$ footprint.**
> $$\dot{m}_{\text{CO}_2,\text{ scrubber}} = (3.2709\text{ kmol/h})(44.010\text{ kg/kmol}) = 143.95\text{ kg CO}_2/\text{h}$$
> $$\text{CO}_2\text{e}_{\text{total}} = 12,800 + 143.95 + (1.2)(28) + (0.18)(273)$$
> $$\text{CO}_2\text{e}_{\text{total}} = 12,800 + 143.95 + 33.60 + 49.14 = 13,026.7\text{ kg CO}_2\text{e/h}\ (13.03\text{ t CO}_2\text{e/h})$$
>
> > [!success] Answer
> > (a) $\text{SO}_2$ inlet $= 227.8\text{ kg/h}$, stack outlet $= 18.2\text{ kg/h}$; (b) $\text{CaCO}_3 = 327.4\text{ kg/h}$, gypsum $= 563.2\text{ kg/h}$; (c) Total footprint $= 13,027\text{ kg CO}_2\text{e/h}$ ($13.03\text{ t CO}_2\text{e/h}$).

---

## 5. Self-checks

> [!question]- 1. Boiling removes white scale inside a kettle yet leaves white rings when evaporated completely. Which hardness fraction precipitates on boiling and why?
> > [!success]- Answer
> > **Temporary (carbonate) hardness** ($\text{Ca(HCO}_3)_2, \text{Mg(HCO}_3)_2$) precipitates upon boiling because heating drives off $\text{CO}_2(g)$, shifting the equilibrium to insoluble $\text{CaCO}_3(s)$ and $\text{MgCO}_3(s)$. **Permanent (non-carbonate) hardness** ($\text{CaSO}_4, \text{CaCl}_2, \text{MgSO}_4, \text{MgCl}_2$) stays dissolved until evaporation concentrates it past saturation.

> [!question]- 2. Why is aeration used on raw well water containing $\text{CO}_2$ and $\text{H}_2\text{S}$, whereas boiler feedwater requires thermal deaeration plus $\text{Na}_2\text{SO}_3$ or $\text{N}_2\text{H}_4$?
> > [!success]- Answer
> > Aeration strips volatile $\text{CO}_2$ and $\text{H}_2\text{S}$ into air, but simultaneously saturates the water with dissolved $\text{O}_2$. Because dissolved $\text{O}_2$ causes severe boiler pitting corrosion, feedwater must instead undergo heated steam deaeration (reducing $\text{O}_2$ to $< 7\text{ ppb}$) followed by a chemical oxygen scavenger.

> [!question]- 3. A sodium-zeolite softener reduces water hardness from $300\text{ mg/L as CaCO}_3$ to $< 1\text{ mg/L}$. Does the total dissolved solids (TDS) drop to near zero?
> > [!success]- Answer
> > **No.** Sodium-zeolite ion exchange replaces each $\text{Ca}^{2+}$ ($40.08\text{ g/mol}$) or $\text{Mg}^{2+}$ ($24.31\text{ g/mol}$) with two $\text{Na}^+$ ions ($2 \times 22.99 = 45.98\text{ g/mol}$), leaving total dissolved solids roughly constant (or slightly higher in $\text{mg/L}$). Only two-bed demineralization ($\text{H-R} + \text{R-OH}$) or reverse osmosis lowers TDS.

> [!question]- 4. A factory effluent measures $\text{BOD}_5 = 120\text{ mg/L}$ and $\text{COD} = 850\text{ mg/L}$. What does the $\text{BOD}_5/\text{COD}$ ratio reveal about treatment selection?
> > [!success]- Answer
> > $\text{BOD}_5/\text{COD} = 120/850 = 0.14 < 0.2$, indicating that most organics are **non-biodegradable (recalcitrant)** or toxic to aerobic microbes. Conventional biological activated sludge alone will leave high residual COD; chemical oxidation, activated carbon adsorption, or membrane separation is needed.

> [!question]- 5. In the Streeter-Phelps model, if a river's reaeration constant $k_r$ doubles (e.g., shallow turbulent rapids) while discharge $\text{BOD}$ stays fixed, how do $D_c$ and $t_c$ change?
> > [!success]- Answer
> > Higher $k_r$ accelerates atmospheric $\text{O}_2$ replenishment, so the **critical deficit $D_c$ decreases** (higher $\text{DO}_{\min}$) and the **critical time $t_c$ becomes shorter** (the sag trough occurs closer to the outfall and recovers faster).

> [!question]- 6. Why does ozone ($\text{O}_3$) protect the biosphere at $25\text{ km}$ altitude yet count as a regulated pollutant under RA 8749 at ground level?
> > [!success]- Answer
> > In the **stratosphere** ($12\text{–}50\text{ km}$), $\text{O}_3$ absorbs harmful UV-B and UV-C radiation before it reaches the surface (where CFC-derived $\cdot\text{Cl}$ radicals destroy it). In the **troposphere** ($0\text{–}12\text{ km}$), $\text{O}_3$ formed by $\text{NO}_x + \text{VOC} + h\nu$ photochemical smog is a strong oxidant that damages lung tissue and crops, so RA 8749 caps ambient $\text{O}_3$ at $140\text{ }\mu\text{g/Ncm}$ ($1\text{ h}$) and $60\text{ }\mu\text{g/Ncm}$ ($8\text{ h}$).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Water Hardness ($\text{mg/L as CaCO}_3$) and CH / NCH Split
- **Spot it:** Ion table in $\text{mg/L}$ ($\text{Ca}^{2+}, \text{Mg}^{2+}, \text{HCO}_3^-, \text{SO}_4^{2-}, \text{Cl}^-$) asking for Total Hardness, Carbonate Hardness, or Non-Carbonate Hardness.
- **3-Minute Steps:**
  1. Divide each ion's $\text{mg/L}$ by its equivalent weight ($EW = M/z$: $\text{Ca}^{2+} \approx 20.04$, $\text{Mg}^{2+} \approx 12.15$, $\text{HCO}_3^- \approx 61.02$) to get $\text{meq/L}$, then multiply by $50.045$ (or board $50$) to convert to $\text{mg/L as CaCO}_3$.
  2. Sum $\text{Ca}^{2+} + \text{Mg}^{2+}$ for $\text{TH}$; sum $\text{HCO}_3^- + \text{CO}_3^{2-} + \text{OH}^-$ for $\text{Alk}$.
  3. Set $\text{CH} = \min(\text{TH}, \text{Alk})$ and $\text{NCH} = \max(0, \text{TH} - \text{CH})$.
- **Traps & conventions:** Do not include $\text{Na}^+$ or $\text{K}^+$ in hardness; do not multiply divalent ions by $2$ twice when using $EW = M/z$. Philippine board solutions often round $EW_{\text{CaCO}_3} = 50$ and $\text{Ca} = 40$ ($EW = 20$); check options if near a boundary.
- **Sanity check:** $\text{Ca}^{2+}$ factor is $\approx 2.50$ and $\text{Mg}^{2+}$ factor is $\approx 4.12$; $\text{CH} + \text{NCH}$ must equal $\text{TH}$ exactly.

### Pattern 2: Lime-Soda Softening and Ion-Exchange Sizing
- **Spot it:** Raw water analysis + flow rate asking for $\text{kg/day}$ of $\text{Ca(OH)}_2$ and $\text{Na}_2\text{CO}_3$ (with purity $\%$), OR resin volume + capacity ($\text{kg CaCO}_3/\text{m}^3$) + brine regeneration.
- **3-Minute Steps:**
  1. **Lime-soda:** Convert $\text{CO}_2$, $\text{Alk}$, $\text{Ca}^{2+}$, and $\text{Mg}^{2+}$ to $\text{meq/L}$. Compute $\text{meq}_{\text{lime}} = [\text{CO}_2] + [\text{Alk}] + [\text{Mg}^{2+}]$ and $\text{meq}_{\text{soda}} = \max(0, \text{TH} - \text{Alk})$. Multiply by $EW_{\text{lime}} = 37.05$ and $EW_{\text{soda}} = 53.00$, scale by $Q(\text{L/d}) \times 10^{-6}$, and divide by purity.
  2. **Ion exchange:** $C_{\text{cycle}} = V_{\text{resin}} \times \text{Cap}$; $V_{\text{water}} = C_{\text{cycle}} / \text{TH}_{\text{kg/m}^3}$; $t_{\text{run}} = V_{\text{water}} / Q$.
- **Traps & conventions:** Forgetting $\text{CO}_2$ ($EW = 22.0$) or the extra lime equivalent for $\text{Mg}^{2+}$; multiplying by purity instead of dividing by purity to get commercial chemical mass.
- **Sanity check:** Commercial chemical mass must be **larger** than pure stoichiometric mass; salt dosage in Na-zeolite is normally $2\text{–}3\times$ stoichiometric ($\sim 2.3\text{–}3.5\text{ kg NaCl/kg CaCO}_3$).

### Pattern 3: Boiler Blowdown TDS Balance and Oxygen Scavenging
- **Spot it:** Steam rate $S$, feedwater TDS $C_F$, max drum TDS $C_B$, asking for blowdown $B$, feedwater $F$, $\text{COC}$, or sulfite/hydrazine dosing.
- **3-Minute Steps:**
  1. Compute $\text{COC} = C_B / C_F$ and $\%B = (C_F / C_B) \times 100\%$.
  2. Compute $B = S \cdot C_F / (C_B - C_F)$ and $F = S + B$.
  3. For oxygen scavenging, compute $\dot{m}_{\text{O}_2} = F \cdot C_{\text{O}_2} \times 10^{-6}$, then multiply by $7.88$ ($\text{Na}_2\text{SO}_3$) or $1.00$ ($\text{N}_2\text{H}_4$) and any excess factor.
- **Traps & conventions:** Using $B = S(C_F/C_B)$ instead of $F(C_F/C_B) = S \cdot C_F / (C_B - C_F)$; forgetting the factor of $2$ in $2\text{Na}_2\text{SO}_3 + \text{O}_2 \to 2\text{Na}_2\text{SO}_4$ (giving $3.94$ instead of $7.88$).
- **Sanity check:** $F \cdot C_F$ must equal $B \cdot C_B$ identically when $C_S = 0$.

### Pattern 4: $\text{BOD}_5$ Dilution and Streeter-Phelps Critical DO
- **Spot it:** $300\text{ mL}$ BOD bottle with initial/final $\text{DO}$ (and seeded blank), OR wastewater + river mixing asking for $t_c, x_c, D_c, \text{DO}_{\min}$.
- **3-Minute Steps:**
  1. Compute $P = V_{\text{sample}} / 300$; apply $\text{BOD}_5 = [(\text{DO}_i - \text{DO}_f) - (B_i - B_f)(1 - P)] / P$ (drop blank term if unseeded). Convert to $L_0 = \text{BOD}_5 / (1 - e^{-5 k_d})$.
  2. Mix $Q_w, Q_r$ by flow-weighted averages for $\text{DO}_0$ and $\text{BOD}_{5,0}$; set $D_0 = \text{DO}_{\text{sat}} - \text{DO}_0$.
  3. Plug base-$e$ $k_d, k_r$ into $t_c$ and $D_c = (k_d L_0 / k_r) e^{-k_d t_c}$; $\text{DO}_{\min} = \text{DO}_{\text{sat}} - D_c$.
- **Traps & conventions:** Base-$10$ vs. base-$e$ rate constants ($k_e = 2.3026\,k_{10}$); plugging $\text{BOD}_5$ into Streeter-Phelps instead of ultimate BOD $L_0$; forgetting $(1 - P)$ on the seeded blank correction.
- **Sanity check:** $L_0$ is larger than $\text{BOD}_5$ (typically $1.3\text{–}1.6 \times \text{BOD}_5$); $D_c \ge D_0$ whenever $t_c > 0$; $\text{DO}_{\min} < \text{DO}_0$.

### Pattern 5: Flue-Gas $\text{SO}_2$ Scrubbing and $\text{CO}_2\text{e}$ Footprint
- **Spot it:** Coal/oil sulfur mass $\%$ and removal efficiency $\eta$ asking for $\text{SO}_2$ out, $\text{CaCO}_3$ required, gypsum produced, or $\text{CO}_2\text{e}$.
- **3-Minute Steps:**
  1. Find $\dot{m}_{\text{S}} = \dot{m}_{\text{fuel}} \cdot w_{\text{S}} \cdot f_{\text{ox}}$, then $\dot{n}_{\text{SO}_2,\text{ in}} = \dot{m}_{\text{S}} / 32.065$.
  2. Multiply $\dot{n}_{\text{SO}_2,\text{ in}}$ by $\eta$ for captured moles, then multiply by $M_{\text{CaCO}_3} = 100.09$ and $M_{\text{gypsum}} = 172.17$ (since stoichiometry is $1:1:1$).
  3. Sum $\text{CO}_2\text{e} = m_{\text{CO}_2} + 28\,m_{\text{CH}_4} + 273\,m_{\text{N}_2\text{O}}$ (or stated $\text{GWP}$).
- **Traps & conventions:** Confusing sulfur mass ($32.065$) with $\text{SO}_2$ mass ($64.064$, exactly double); omitting the $2\text{H}_2\text{O}$ waters of hydration in gypsum ($\text{CaSO}_4$ is $136.14$ vs. $\text{CaSO}_4\cdot 2\text{H}_2\text{O}$ at $172.17$).
- **Sanity check:** Mass of $\text{SO}_2$ generated is $\approx 2 \times$ mass of oxidized sulfur; gypsum mass is $\approx 2.69 \times$ captured $\text{SO}_2$ mass.

---

## Appendix A. Formula sheet

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| **Milliequivalents per liter** | $\text{meq/L} = \dfrac{C_{\text{ion}}}{EW_{\text{ion}}}$, $\quad EW = \dfrac{M}{z}$ | $C_{\text{ion}}$ ($\text{mg/L}$), $M$ ($\text{g/mol}$), $z$ (ion charge) |
| **$\text{CaCO}_3$ equivalent concentration** | $C_{\text{as CaCO}_3} = (\text{meq/L}) \times 50.045$ | $EW_{\text{CaCO}_3} = 50.045\text{ g/eq}$ (board rounding: $50$) |
| **Hardness partition** | $\text{TH} = \text{Ca}^{2+} + \text{Mg}^{2+}$, $\quad \text{CH} = \min(\text{TH}, \text{Alk})$, $\quad \text{NCH} = \text{TH} - \text{CH}$ | All terms in $\text{mg/L as CaCO}_3$ (or $\text{meq/L}$) |
| **Lime-soda stoichiometry** | $\text{Lime} = [\text{CO}_2] + [\text{Alk}] + [\text{Mg}^{2+}]$, $\quad \text{Soda} = \text{NCH}$ | Terms in $\text{meq/L}$; $EW_{\text{Ca(OH)}_2} = 37.05$, $EW_{\text{Na}_2\text{CO}_3} = 53.00$ |
| **Fouled heat-transfer $U$** | $\dfrac{1}{U_{\text{fouled}}} = \dfrac{1}{U_{\text{clean}}} + \dfrac{\delta_{\text{scale}}}{k_{\text{scale}}}$ | $U$ ($\text{W/(m}^2\cdot{}^\circ\text{C)}$), $\delta$ ($\text{m}$), $k$ ($\text{W/(m}\cdot\text{K)}$) |
| **Boiler blowdown & $\text{COC}$** | $\text{COC} = \dfrac{C_B}{C_F} = \dfrac{F}{B}$, $\quad B = S\left(\dfrac{C_F}{C_B - C_F}\right)$ | $S, B, F$ ($\text{kg/h}$); $C_F, C_B$ ($\text{mg/L}$ or $\text{ppm}$) |
| **Unseeded / seeded $\text{BOD}_5$** | $\text{BOD}_5 = \dfrac{(\text{DO}_i - \text{DO}_f) - (B_i - B_f)(1 - P)}{P}$ | $P = V_{\text{sample}}/V_{\text{bottle}}$; drop $(B_i - B_f)$ if unseeded |
| **First-order BOD exertion** | $\text{BOD}_t = L_0(1 - e^{-kt})$ | $L_0$ ($\text{mg/L}$), $k$ ($\text{d}^{-1}$, base $e$: $k_e = 2.3026\,k_{10}$) |
| **Streeter-Phelps DO deficit** | $D(t) = \dfrac{k_d L_0}{k_r - k_d}\left(e^{-k_d t} - e^{-k_r t}\right) + D_0 e^{-k_r t}$ | $D = \text{DO}_{\text{sat}} - \text{DO}$ ($\text{mg/L}$), $t$ ($\text{d}$) |
| **Critical time & deficit** | $t_c = \dfrac{1}{k_r - k_d}\ln\!\left[\dfrac{k_r}{k_d}\left(1 - \dfrac{D_0(k_r - k_d)}{k_d L_0}\right)\right]$, $\quad D_c = \dfrac{k_d L_0}{k_r}e^{-k_d t_c}$ | $x_c = v \cdot t_c$; valid for $k_r \ne k_d$ |
| **Carbon footprint ($\text{CO}_2\text{e}$)** | $\text{CO}_2\text{e} = \sum m_i \times \text{GWP}_{100,i}$ | $\text{GWP}_{100}$: $\text{CO}_2=1$, $\text{CH}_4 \approx 28$, $\text{N}_2\text{O} \approx 273$ |

---

## Appendix B. Board traps

1. **Treating $\text{Na}^+$ or $\text{K}^+$ as water hardness.** Monovalent alkali cations do not precipitate soap or form boiler scale; only multivalent cations ($\text{Ca}^{2+}, \text{Mg}^{2+}$, trace $\text{Fe}^{2+}/\text{Mn}^{2+}$) count toward $\text{TH}$.
2. **Claiming boiling removes permanent hardness.** Raising water temperature precipitates only temporary bicarbonate hardness ($\text{Ca(HCO}_3)_2, \text{Mg(HCO}_3)_2$); sulfates and chlorides remain dissolved.
3. **Confusing turbidity with dissolved solids.** Turbidity comes from suspended clay, silt, and organics; salinity and TDS measure dissolved ions.
4. **Assuming sodium-zeolite softening reduces TDS.** Zeolite exchanges $\text{Ca}^{2+}/\text{Mg}^{2+}$ for $\text{Na}^+$ so that TDS stays nearly unchanged; demineralization or RO is needed to lower TDS.
5. **Using aeration to remove dissolved $\text{O}_2$ from boiler feedwater.** Aeration removes $\text{CO}_2$ and $\text{H}_2\text{S}$ while **adding** $\text{O}_2$; boiler feedwater requires heated **deaeration** plus $\text{Na}_2\text{SO}_3$ or $\text{N}_2\text{H}_4$.
6. **Selecting the upper $U$ value for a scaled steam coil.** Fouling or scaling adds thermal resistance $R_f$ and shifts the steam-coil $U$ toward the **lower end** of the published range (e.g., $550$ in $550\text{–}1300\text{ W/(m}^2\cdot{}^\circ\text{C)}$).
7. **Routing steam coils through the bottom/side wall of a corrosive tank.** Coils in corrosive solutions should enter and exit through the **top** of the tank.
8. **Using $B = S(C_F / C_B)$ instead of $B = S \cdot C_F / (C_B - C_F)$.** The ratio $C_F / C_B$ equals $B / F$ (fraction of **feedwater**), not $B / S$ (fraction of **steam**).
9. **Forgetting the factor of $2$ in sodium sulfite oxygen scavenging.** $2\text{Na}_2\text{SO}_3 + \text{O}_2 \to 2\text{Na}_2\text{SO}_4$ requires $7.88\text{ mg Na}_2\text{SO}_3$ per $\text{mg O}_2$, not $3.94\text{ mg}$.
10. **Plugging $\text{BOD}_5$ directly into Streeter-Phelps as $L_0$.** Streeter-Phelps requires **ultimate** carbonaceous $\text{BOD}$ ($L_0 = \text{BOD}_5 / (1 - e^{-5k_d})$).
11. **Mixing base-$10$ and base-$e$ rate constants ($k_d, k_r$).** Check whether a problem specifies base $10$ or base $e$ ($k_e = 2.3026\,k_{10}$); mismatching alters $t_c$ and $L_0$ substantially.
12. **Thinking $\text{COD}$ can be smaller than $\text{BOD}_5$.** Chemical oxidation with $\text{K}_2\text{Cr}_2\text{O}_7$ oxidizes both biodegradable and recalcitrant organics, so $\text{COD} \ge \text{BOD}_5$ (except in rare interfering cases like high unoxidized ammonia/nitrite setups).
13. **Confusing $\text{H}_2\text{S}$ with $\text{SO}_2$ in emission sources.** Sulfuric acid plants emit $\text{SO}_2, \text{SO}_3$, and acid mist (not $\text{H}_2\text{S}$); anaerobic decay of organic matter produces $\text{CH}_4, \text{NH}_3, \text{H}_2\text{S}$ (not $\text{SO}_2$).
14. **Mixing up tropospheric ozone (smog) and stratospheric ozone (UV shield).** Both share the formula $\text{O}_3$: ground-level $\text{O}_3$ + $\text{PAN}$ is photochemical smog (regulated pollutant under RA 8749), whereas stratospheric $\text{O}_3$ is depleted by CFC-released $\cdot\text{Cl}$ radicals.

---

## Appendix C. Source index

| Source | Section / Page | Coverage in This Pack |
|---|---|---|
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.7, p. 577 | Water quality indicators, temporary vs. permanent hardness, $\text{CaCO}_3$ equivalents, lime-soda, ion exchange/zeolite, RO, deaeration, scale/foaming, DO, BOD, COD (Sections 1–3) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.7, p. 578 | Atmospheric composition, photochemical smog, acid rain ($\text{SO}_x, \text{NO}_x$), CFC ozone depletion, greenhouse gases and carbon footprint, hazardous waste treatment (Section 4) |
| Capote & Mandawe, *Industrial Plant Engineering* | pp. 203–219 (Ch. 8 in PDF / Ch. 11 Environmental Laws) | RA 8749 Clean Air Act policies, hazardous substance/ODS/POP definitions (p. 205), criteria ambient air quality guidelines (p. 208), stationary steam-generator $\text{SO}_2$/$\text{NO}_x$ limits (pp. 210–211), incineration ban (pp. 212–213), ODS & GHG provisions (p. 215) (Section 4.4–4.5) |

[^caco3-rounding]: Exact molar mass gives $M_{\text{CaCO}_3} = 40.078 + 12.011 + 3(15.999) = 100.086\text{ g/mol}$ ($EW = 50.043\text{–}50.045\text{ g/eq}$). Philippine board reviewers routinely round to $M_{\text{CaCO}_3} = 100\text{ g/mol}$ and $EW = 50\text{ g/eq}$ ($2.50$ for $\text{Ca}^{2+}$, $4.12$ for $\text{Mg}^{2+}$, $0.82$ for $\text{HCO}_3^-$); the difference is $< 0.1\%$.
[^oxygen-scavengers]: Hydrazine ($\text{N}_2\text{H}_4$) is a suspected carcinogen under strict industrial handling limits; modern high-pressure plants frequently substitute volatile organic oxygen scavengers such as carbohydrazide or diethylhydroxylamine (DEHA), though board exams still test the $\text{Na}_2\text{SO}_3$ vs. $\text{N}_2\text{H}_4$ distinction.
[^bod-base]: Older sanitary-engineering texts sometimes report base-$10$ rate constants ($k_{10} \approx 0.10\text{ d}^{-1}$ at $20\ ^\circ\text{C}$, which equals $k_e = 2.3026 \times 0.10 = 0.230\text{ d}^{-1}$). Always check the base of $k$ before substituting into $1 - e^{-kt}$ vs. $1 - 10^{-k_{10}t}$.
[^ipe-chapter]: In *Capote & Mandawe, Industrial Plant Engineering* (PDF pp. 203–219), the Philippine Clean Air Act (RA 8749) prints under header `Chapter 8 - The Clean Air Act` (`VIII-1` to `VIII-33`), cataloged in the course outline as Ch. 11 Environmental Laws.
