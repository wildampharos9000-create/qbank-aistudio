---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Materials handling & industrial equipment"
subtopic:
  - "Separation & process equipment"
concepts:
  - Dry-process cement kiln, suspension preheater, precalciner, clinkerization
  - Integrated iron and steelmaking (BF-BOF, DRI-EAF, continuous casting, rolling)
  - Cane sugar milling, multiple-effect evaporation, crystallization, and bagasse CHP
  - Kraft pulping, Fourdrinier papermaking, and black liquor recovery cycle
  - Rice and flour milling, edible oil extraction, pasteurization, UHT, retorting, and CIP
  - Float glass melting regenerators, annealing lehrs, ceramic shaping, and tunnel kilns
  - Crude oil distillation, FCC, reforming, cryogenic ASU, and Haber-Bosch ammonia-urea
sources:
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 6 Dryers & Hygroscopic Materials, pp. VI-8 to VI-10, VI-37"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 3 Fuels & Combustion (pp. 255-256) and Ch. 7 Steam Generator (pp. 419-424)"
  - "Labra, Power Plant Engineering (2020), Fuels & Petroleum Fractions, pp. 22-23"
  - "Standard process engineering references (Perry's Chemical Engineers' Handbook, 8th ed.; Shreve's Chemical Process Industries, 5th ed.; Hugot, Handbook of Cane Sugar Engineering, 3rd ed.; Biermann, Handbook of Pulping and Papermaking, 2nd ed.)"
status: unread
board-subject: PIPE
tags:
  - Materials-handling-and-industrial-equipment
  - Separation-and-process-equipment
  - process-industries
  - industrial-plants
semester: 4th Year - 2nd Semester
needs:
  - "[[Unit Operations and Industrial Process Equipment]]"
  - "[[Steam Power Plant Layout, Circuits and Components]]"
---

# Major Process Industries and Industrial Plants

> [!abstract] Overview
> - **Section 1 (Cement manufacturing):** quarrying and crushing, raw meal homogenization, wet vs. dry processes, suspension preheater/precalciner towers, rotary kiln clinkerization, grate cooling, gypsum addition, and finish grinding, with a raw-to-clinker mass and heat balance.
> - **Section 2 (Iron, steel, and metallurgical plants):** ore agglomeration, blast furnace ironmaking, Direct Reduced Iron (DRI), Basic Oxygen Furnace (BOF) vs. Electric Arc Furnace (EAF) steelmaking, ladle metallurgy, continuous casting, rolling mills, and copper/aluminum smelting, with an iron-burden and BOF oxygen balance.
> - **Section 3 (Sugar milling and refining):** cane preparation, tandem milling vs. diffusion, juice liming and clarification, multiple-effect evaporation, vacuum pan crystallization, centrifugation, raw sugar refining, and bagasse-fired cogeneration (CHP), with a sucrose-evaporation and bagasse steam balance.
> - **Section 4 (Pulp and paper manufacturing):** woodyard debarking/chipping, Kraft vs. sulfite vs. mechanical pulping, washing and bleaching, stock preparation, Fourdrinier and twin-wire paper machines, and the closed-loop black liquor recovery cycle, with a black liquor solids and recovery boiler steam balance.
> - **Section 5 (Food, beverage, and agro-industrial processing):** rice milling and paddy drying, flour milling and feed pelletizing, edible oil expelling, solvent extraction, and RBD refining, plus HTST/UHT pasteurization, retorting, brewing, CIP sanitation, and blast freezing, with a continuous grain-dryer moisture and air balance.
> - **Section 6 (Glass, ceramics, and refractories):** glass batching, regenerative and recuperative melting furnaces, float glass tin baths, container forming, annealing lehrs, ceramic shaping, and continuous tunnel kilns, with a regenerative furnace fuel-saving balance.
> - **Section 7 (Petrochemical and chemical process plants):** crude oil desalting, atmospheric and vacuum distillation, FCC, hydrotreating, catalytic reforming, polymerization, cryogenic air separation units (ASU), and Haber-Bosch ammonia-urea synthesis, with a crude throughput and ASU compressor power balance.
> - **Section 8, Solving Guide, and Appendices A to C:** seven folded self-checks, three-minute board solving patterns, consolidated formula sheet, board traps, and source index.

**Sources.** Philippine board dryer and hygroscopic-material relations follow Capote & Mandawe, *Industrial Plant Engineering*, Chapter 6, pp. VI-8 to VI-10 and p. VI-37. Fuel properties, specific/API gravity, and boiler performance definitions match the vault baselines in Capote & Mandawe, *Power Plant Engineering Reviewer*, pp. 255 to 256 and pp. 419 to 424, and Labra, *Power Plant Engineering*, pp. 22 to 23. Industry flowsheets, operating temperatures, and unit-process chemistry follow standard engineering references (Perry's *Chemical Engineers' Handbook*, 8th ed.; Shreve's *Chemical Process Industries*, 5th ed.; Hugot, *Handbook of Cane Sugar Engineering*, 3rd ed.; Biermann, *Handbook of Pulping and Papermaking*, 2nd ed.). Steam enthalpies in the worked examples are computed from IAPWS-IF97 (`iapws`).

**How to read this pack.** Each of the seven sections begins with a physical picture of the machinery and process train, defines the governing industrial terms, flags quick facts in scan-ready callout boxes, and finishes with a full mass or energy balance worked example. For board review, read the quick facts and worked examples first, then use the Solving Guide to tie every industry problem back to conservation of dry solids, stoichiometric oxygen/carbon balances, and boiler energy efficiency.

**Assumed background.** Size reduction, drying, evaporation, distillation, and solid-gas separation equipment ([[Unit Operations and Industrial Process Equipment]]); Rankine steam loops and cogeneration ([[Steam Power Plant Layout, Circuits and Components]], [[Steam Generators (Boilers)]]); fuel heating values and API gravity ([[Fuels and Their Properties]]); and multistage air compression ([[Air Compressors]]).

---

## 1. Cement manufacturing

A modern Portland cement plant is a continuous solids-handling and high-temperature reaction line built around a rotating steel cylinder lined with refractory brick. Crushed limestone and clay are dried, ground into a fine powder called raw meal, heated in counterflow through vertical cyclone stages, partially decomposed in a precalciner vessel, and sintered at $1{,}450\ ^\circ\text{C}$ inside a slightly inclined rotary kiln. The hot nodules of clinker drop onto a moving grate cooler, cool rapidly in ambient air that becomes preheated combustion air, and are finally ground with $3\text{--}5\ \%$ gypsum into finished gray cement.

![[ipe-plants-01-cement-dry-process.png|650]]
*Dry-process cement plant with a multi-stage cyclone suspension preheater, precalciner, rotary kiln, reciprocating grate cooler, and finish mill. Drawn after standard cement-plant flowsheets (Perry's, 8th ed., Sec. 23; Shreve's, 5th ed., Ch. 10).*

### 1.1 Raw materials, quarrying, and raw meal preparation

Portland cement requires four main oxides in tight chemical proportions: **lime ($\text{CaO}$, about $60\text{--}67\ \%$)** from limestone or chalk, **silica ($\text{SiO}_2$, $17\text{--}25\ \%$)** from clay, shale, or sand, **alumina ($\text{Al}_2\text{O}_3$, $3\text{--}8\ \%$)**, and **iron oxide ($\text{Fe}_2\text{O}_3$, $0.5\text{--}6\ \%$)** from iron ore or mill scale *(Shreve's Chemical Process Industries, 5th ed., Ch. 10)*.

1. **Quarrying and primary/secondary crushing.** Blasted quarry rock (up to $1\ \text{m}$ boulders) passes through primary **jaw or gyratory crushers** and secondary **cone or impact crushers** to reduce particle size below $20\text{--}25\ \text{mm}$.
2. **Pre-blending and raw grinding.** Crushed stone is stacked in chevron or windrow stockpiles for chemical averaging, then ground in a **vertical roller mill (VRM)** or **ball mill** to a fine powder ($85\text{--}90\ \%$ passing a $90\ \mu\text{m}$ / 170-mesh sieve). Hot preheater exhaust gas ($\sim 300\text{--}350\ ^\circ\text{C}$) sweeps through the VRM to simultaneously dry and transport the raw meal.
3. **Homogenization.** A continuous **blending silo** uses compressed-air aeration pads to fluidize and mix layers of raw meal before feeding the kiln so composition swings do not destabilize the burning zone.

> [!tip] Quick fact
> - **Raw-meal-to-clinker ratio:** Because limestone loses $\text{CO}_2$ during calcination ($\text{CaCO}_3 \to \text{CaO} + \text{CO}_2$), $1.55\text{--}1.65\ \text{kg}$ of dry raw meal is needed per $\text{kg}$ of clinker produced.
> - **Gypsum purpose:** Adding $3\text{--}5\ \%$ gypsum ($\text{CaSO}_4 \cdot 2\text{H}_2\text{O}$) during finish grinding controls flash setting by slowing the hydration of tricalcium aluminate ($\text{C}_3\text{A}$).

### 1.2 Wet process vs. dry process

Older cement plants mixed raw materials with $30\text{--}40\ \%$ water into a pumpable slurry (**wet process**) fed directly into long rotary kilns ($150\text{--}200\ \text{m}$ long). Evaporating that water inside the kiln raised specific heat consumption to $5{,}000\text{--}6{,}500\ \text{kJ/kg clinker}$. Modern plants exclusively use the **dry process** with a suspension preheater and precalciner, cutting kiln length to $50\text{--}75\ \text{m}$ and lowering specific thermal energy consumption to $2{,}900\text{--}3{,}400\ \text{kJ/kg clinker}$ *(Perry's, 8th ed., Sec. 23)*.

| Feature | Wet Process | Dry Process (Preheater + Precalciner) |
|---|---|---|
| Raw feed state | Pumpable slurry ($30\text{--}40\ \%$ water) | Dry powder ($< 1\ \%$ moisture) |
| Kiln length-to-diameter ($L/D$) | Long ($30\text{--}40:1$; up to $200\ \text{m}$) | Short ($12\text{--}16:1$; $50\text{--}75\ \text{m}$) |
| Specific thermal consumption | $5{,}000\text{--}6{,}500\ \text{kJ/kg clinker}$ | $2{,}900\text{--}3{,}400\ \text{kJ/kg clinker}$ |
| Calcination location | Inside the rotary kiln | $85\text{--}95\ \%$ completed in stationary precalciner |

### 1.3 Suspension preheater, precalciner, and rotary kiln clinkerization

> [!info] Calcination and clinkerization
> **Calcination** is the endothermic thermal decomposition of calcium carbonate at $800\text{--}900\ ^\circ\text{C}$ ($\text{CaCO}_3 + \text{heat} \to \text{CaO} + \text{CO}_2$), which accounts for most of the chemical heat demand in cement making. **Clinkerization** (sintering) occurs at $1{,}400\text{--}1{,}450\ ^\circ\text{C}$ inside the rotary kiln burning zone, where $\text{CaO}$ reacts with molten silicate-aluminate phases to form hydraulic calcium silicates (principally alite, $\text{C}_3\text{S}$, and belite, $\text{C}_2\text{S}$) *(Shreve's, 5th ed., Ch. 10)*.

The dry kiln train divides thermal work into three specialized zones:

1. **4- to 5-stage cyclone suspension preheater:** Raw meal enters the top gas duct and drops from stage to stage against rising hot gases. Solid-gas heat transfer happens while particles are suspended in the gas stream inside each cyclone, heating the meal from $60\ ^\circ\text{C}$ to roughly $800\ ^\circ\text{C}$ while cooling flue gas to $\sim 300\text{--}350\ ^\circ\text{C}$.
2. **Precalciner vessel:** Located between the lowest cyclone and the kiln inlet, the precalciner burns roughly $55\text{--}60\ \%$ of total plant fuel using hot **tertiary air** ducted from the clinker cooler. Because heat transfer in suspension is far faster than in a rotating bed, $85\text{--}95\ \%$ of $\text{CaCO}_3$ decomposes before the solid ever enters the rotary kiln.
3. **Rotary kiln:** Tilted $3\text{--}4\ \%$ downward toward the firing end and rotating at $2\text{--}5\ \text{rpm}$, the kiln receives hot calcined feed and burns the remaining $40\text{--}45\ \%$ of fuel (pulverized coal, petcoke, or alternative fuels) at the main burner. Material temperature reaches $1{,}450\ ^\circ\text{C}$ (flame gas $\sim 2{,}000\ ^\circ\text{C}$) to form the four clinker minerals: alite ($\text{C}_3\text{S}$, early strength), belite ($\text{C}_2\text{S}$, late strength), aluminate ($\text{C}_3\text{A}$, rapid heat of hydration), and ferrite ($\text{C}_4\text{AF}$, fluxing phase).

> [!tip] Quick fact
> - **Bogue mineral shorthand:** $\text{C} = \text{CaO}$, $\text{S} = \text{SiO}_2$, $\text{A} = \text{Al}_2\text{O}_3$, $\text{F} = \text{Fe}_2\text{O}_3$. Alite ($\text{C}_3\text{S} = 3\text{CaO}\cdot\text{SiO}_2$) makes up $50\text{--}65\ \%$ of clinker and controls 7-day strength.
> - **Refractory lining necessity:** Magnesia-spinel or dolomite bricks protect the burning-zone steel shell from $1{,}450\ ^\circ\text{C}$ gas and build up a protective frozen clinker coating.

### 1.4 Grate cooling, finish grinding, and packing

1. **Reciprocating grate cooler:** Clinker leaves the kiln at $\sim 1{,}350\ ^\circ\text{C}$ and falls onto perforated moving grates blown from underneath by ambient air fans. Rapid quenching freezes the reactive $\text{C}_3\text{S}$ crystal phase (slow cooling lets $\text{C}_3\text{S}$ revert to less reactive $\text{C}_2\text{S} + \text{CaO}$) and cools clinker to $\sim 100\ ^\circ\text{C}$. Heated air from the hot zone feeds the kiln burner (**secondary air**) and precalciner (**tertiary air**), while cooler-vent air may pass through a waste-heat recovery boiler or baghouse.
2. **Finish grinding and packing:** Clinker is blended with $3\text{--}5\ \%$ gypsum (and optional pozzolan, fly ash, or slag for blended cement) and ground in a **finish ball mill**, **VRM**, or **high-pressure grinding roll (HPGR)** circuit with a dynamic air separator to Blaine fineness of $3{,}000\text{--}4{,}000\ \text{cm}^2/\text{g}$. Finish milling is the largest electrical consumer in the plant ($30\text{--}45\ \text{kWh/t cement}$, out of roughly $95\text{--}115\ \text{kWh/t}$ total plant power). Cement is stored in silos and dispatched via rotary packers ($40\ \text{kg}$ bags in Philippine retail practice, or bulk pneumatic tankers).

### 1.5 Governing mass and heat balances

On a dry basis, if raw meal loses a mass fraction $\text{LOI}$ (loss on ignition, mainly $\text{CO}_2$ and chemically bound water) during calcination, mass conservation of nonvolatile oxides gives:

$$m_{\text{raw}}(1 - \text{LOI}) = m_{\text{clinker}} \implies \frac{m_{\text{raw}}}{m_{\text{clinker}}} = \frac{1}{1 - \text{LOI}}$$

where $m_{\text{raw}}$ is dry raw meal mass (kg or t) and $m_{\text{clinker}}$ is clinker mass (kg or t). Fuel firing rate follows from specific thermal energy consumption $\text{SEC}$ ($\text{kJ/kg clinker}$) and fuel lower heating value $\text{LHV}$ ($\text{kJ/kg fuel}$):

$$\dot m_{\text{fuel}} = \frac{\dot m_{\text{clinker}} \cdot \text{SEC}}{\text{LHV}}$$

> [!example] Worked Example 1. Dry-process cement kiln mass, energy, and finish-mill balance
> A dry-process rotary cement kiln with a 5-stage preheater and precalciner produces $3{,}000\ \text{t/day}$ of clinker. The dry raw meal has a loss on ignition ($\text{LOI}$, taken as carbonate $\text{CO}_2$ on a dry basis) of $35.5\ \%$. Specific thermal energy consumption of the kiln system is $3{,}150\ \text{kJ/kg clinker}$, fired with bituminous coal of $\text{LHV} = 27{,}500\ \text{kJ/kg}$. Finish grinding blends $5.0\ \%$ gypsum by mass of total cement and requires $36\ \text{kWh/t cement}$. Find: (a) the hourly dry raw meal feed rate and raw-meal-to-clinker ratio, (b) calcination $\text{CO}_2$ released per kg of clinker, (c) the coal firing rate in $\text{t/h}$ and $\text{kg coal/t clinker}$, and (d) the cement output in $\text{t/h}$ and finish-mill electrical power in $\text{MW}$. *(Standard cement plant balance.)*
>
> **Basis:** Steady continuous operation ($24\ \text{h/day}$); ash from coal neglected in the raw-to-clinker oxide balance.
>
> **(a) Clinker hourly rate and dry raw meal feed**
>
> $\dot m_{\text{clinker}} = \dfrac{3{,}000\ \text{t/day}}{24\ \text{h/day}} = 125.00\ \text{t/h}$
>
> $\dfrac{m_{\text{raw}}}{m_{\text{clinker}}} = \dfrac{1}{1 - \text{LOI}} = \dfrac{1}{1 - 0.355} = 1.5504\ \dfrac{\text{kg raw meal}}{\text{kg clinker}}$
>
> $\dot m_{\text{raw}} = (125.00\ \text{t/h})(1.5504) = 193.80\ \text{t/h}$
>
> **(b) Calcination $\text{CO}_2$ per kg of clinker**
>
> $m_{\text{CO}_2,\text{calc}} = \text{LOI} \times \dfrac{m_{\text{raw}}}{m_{\text{clinker}}} = 0.355 \times 1.5504 = 0.5504\ \dfrac{\text{kg CO}_2}{\text{kg clinker}}$
>
> **(c) Coal firing rate**
>
> $\dot Q_{\text{kiln}} = \left(\dfrac{125.00 \times 10^3\ \text{kg/h}}{3{,}600\ \text{s/h}}\right)(3{,}150\ \text{kJ/kg}) = 109{,}375\ \text{kW} = 109.38\ \text{MW}$
>
> $\dot m_{\text{coal}} = \dfrac{\dot m_{\text{clinker}} \cdot \text{SEC}}{\text{LHV}} = \dfrac{(125.00\ \text{t/h})(3{,}150\ \text{kJ/kg})}{27{,}500\ \text{kJ/kg}} = 14.318\ \text{t/h}$
>
> $\text{Specific coal rate} = \dfrac{3{,}150\ \text{kJ/kg}}{27{,}500\ \text{kJ/kg}} \times 1{,}000\ \dfrac{\text{kg}}{\text{t}} = 114.55\ \dfrac{\text{kg coal}}{\text{t clinker}}$
>
> **(d) Cement production and finish-mill power**
>
> $\dot m_{\text{cement}} = \dfrac{\dot m_{\text{clinker}}}{1 - x_{\text{gypsum}}} = \dfrac{125.00\ \text{t/h}}{1 - 0.050} = 131.58\ \text{t/h}\quad (\text{gypsum} = 6.58\ \text{t/h})$
>
> $P_{\text{mill}} = \dfrac{(131.58\ \text{t/h})(36\ \text{kWh/t})}{1{,}000\ \text{kW/MW}} = 4.737\ \text{MW}$
>
> > [!success] Answer
> > (a) $193.80\ \text{t/h}$ dry raw meal (ratio $1.5504$); (b) $0.5504\ \text{kg CO}_2/\text{kg clinker}$; (c) $14.318\ \text{t/h}$ coal ($114.55\ \text{kg/t clinker}$); (d) $131.58\ \text{t/h}$ cement and $4.737\ \text{MW}$ finish-mill power.

---

## 2. Iron, steel, and metallurgical plants

Metallurgical plants convert oxide or sulfide ores and recycled scrap into refined liquid metal and rolled shapes. In an integrated steelworks, iron ore is first reduced chemically to liquid pig iron (hot metal) inside a tall refractory-lined **blast furnace** fueled by metallurgical coke, then refined to low-carbon steel by blowing supersonic pure oxygen through a lance into a pear-shaped **Basic Oxygen Furnace (BOF)**. An alternative route reduces ore in the solid state using natural gas syngas (**Direct Reduced Iron, DRI**) and melts DRI plus steel scrap with high-current graphite electrodes inside an **Electric Arc Furnace (EAF)**.

![[ipe-plants-02-iron-steel-bof-eaf.png|650]]
*Integrated iron and steel plant showing the primary BF-BOF route, the DRI-EAF recycling route, ladle metallurgy, continuous casting, and hot/cold rolling mills.*

### 2.1 Iron ore agglomeration: sintering and pelletizing

Fine iron ore ($< 6\ \text{mm}$) would choke gas flow inside a blast furnace, so fines must be agglomerated into porous, mechanically strong feed before charging:

- **Sintering:** Iron ore fines, coke breeze ($3\text{--}5\ \%$), and limestone flux are moistened and ignited on a moving **Dwight-Lloyd traveling grate**. Downdraft air burns the coke breeze, incipiently fusing the ore particles into porous **sinter** ($5\text{--}50\ \text{mm}$).
- **Pelletizing:** Very fine ore concentrate ($< 45\ \mu\text{m}$) is rolled with bentonite binder in rotating drums/discs into $9\text{--}16\ \text{mm}$ green balls and indurated (fired at $\sim 1{,}300\ ^\circ\text{C}$) in a traveling-grate or grate-kiln furnace.

### 2.2 Blast furnace ironmaking and Direct Reduced Iron (DRI)

> [!info] Hot metal (pig iron) vs. Direct Reduced Iron (DRI)
> **Hot metal** is molten iron tapped from a blast furnace at $\sim 1{,}450\text{--}1{,}500\ ^\circ\text{C}$, saturated with carbon ($4.0\text{--}4.5\ \%\ \text{C}$) plus silicon, manganese, and phosphorus. **Direct Reduced Iron (DRI, or sponge iron)** is porous metallic iron produced by reducing solid iron ore pellets with $\text{H}_2$ and $\text{CO}$ gas at $850\text{--}950\ ^\circ\text{C}$ without melting; it contains $1.5\text{--}2.5\ \%\ \text{C}$ and retains ore gangue until melted in an EAF.

Inside the **blast furnace (BF)**, iron ore, coke, and limestone descend from the top bell/bell-less chute while preheated **hot blast** air ($\sim 1{,}100\text{--}1{,}250\ ^\circ\text{C}$ from Cowper regenerative stoves) enriched with **pulverized coal injection (PCI)** enters through water-cooled copper **tuyeres** at the hearth. Coke serves three functions that no other solid material matches simultaneously: it supplies heat, generates reducing $\text{CO}$ gas ($\text{C} + \frac{1}{2}\text{O}_2 \to \text{CO}$), and forms a strong porous grid supporting the heavy ore burden in the lower softening-melting zone. Limestone ($\text{CaCO}_3$) decomposes to $\text{CaO}$ and combines with $\text{SiO}_2$ and $\text{Al}_2\text{O}_3$ gangue to form molten **slag** ($\rho \approx 2{,}600\ \text{kg/m}^3$), which floats on denser molten iron ($\rho \approx 7{,}000\ \text{kg/m}^3$).

$$\text{Fe}_2\text{O}_3 + 3\text{CO} \longrightarrow 2\text{Fe} + 3\text{CO}_2$$

By-product **blast furnace gas (BFG)** exits the furnace top at $150\text{--}250\ ^\circ\text{C}$ carrying $20\text{--}30\ \%\ \text{CO}$ by volume ($\text{HHV} \approx 3.0\text{--}3.8\ \text{MJ/Nm}^3$) and is burned in Cowper stoves and plant power boilers *(Fuels and Their Properties)*.

> [!tip] Quick fact
> - **Typical blast furnace consumption:** Producing $1\ \text{t}$ of hot metal requires roughly $1.55\text{--}1.65\ \text{t}$ iron ore/sinter, $450\text{--}520\ \text{kg}$ coke (plus $100\text{--}180\ \text{kg}$ PCI coal), and $200\text{--}300\ \text{kg}$ limestone/flux, and leaves $\sim 280\text{--}320\ \text{kg}$ slag.
> - **DRI processes (Midrex, HYL/Energiron):** Reform natural gas ($\text{CH}_4$) to $\text{CO} + \text{H}_2$ and reduce pellets at $850\text{--}950\ ^\circ\text{C}$; Hot Briquetted Iron (HBI) is compacted DRI safe for ocean transport without pyrophoric re-oxidation.

### 2.3 BOF and EAF steelmaking, ladle metallurgy, casting, and rolling

1. **Basic Oxygen Furnace (BOF / LD converter):** Charges $75\text{--}85\ \%$ molten hot metal and $15\text{--}25\ \%$ steel scrap (as a coolant), then blows $99.5\ \%$ pure $\text{O}_2$ supersonic through a water-cooled top lance at $45\text{--}55\ \text{Nm}^3/\text{t steel}$ for $15\text{--}20\ \text{min}$. Exothermic oxidation removes $\text{C}$ (down to $0.04\text{--}0.10\ \%$), $\text{Si}$, $\text{Mn}$, and $\text{P}$ into basic $\text{CaO}$-rich slag with zero external fuel; off-gas ($\sim 85\ \%\ \text{CO}$, $\sim 8\ \text{MJ/Nm}^3$) is recovered in modern suppressed-combustion hoods.
2. **Electric Arc Furnace (EAF):** Melts up to $100\ \%$ steel scrap or DRI/HBI using three-phase AC (or DC) arcs struck between graphite electrodes and the metal bath. Oxygen lancing and carbon injection form a foamy slag that shields refractory walls from arc radiation and lowers electrical demand to $380\text{--}450\ \text{kWh/t liquid steel}$.
3. **Ladle metallurgy (secondary steelmaking):** A **Ladle Furnace (LF)** heats liquid steel by submerged arcs while argon bubbling homogenizes composition, adds ferroalloys ($\text{FeMn}$, $\text{FeSi}$, $\text{Al}$ deoxidizer), desulfurizes with $\text{CaO}$-$\text{CaF}_2$ synthetic slag, and optionally applies **RH/VD vacuum degassing** to remove dissolved $\text{H}_2$ and $\text{N}_2$.
4. **Continuous casting:** Liquid steel teems from the ladle into a refractory **tundish**, then into a water-cooled oscillating copper mold. A solid shell forms and is withdrawn through curved spray-cooling rollers to cast continuous **slabs** (for sheet/plate), **blooms** (for beams/rails), or **billets** (for rebar/wire rod), replacing older ingot casting and raising metallic yield from $\sim 85\ \%$ to $> 96\ \%$.
5. **Hot and cold rolling mills:** Cast slabs/billets are reheated to $\sim 1{,}150\text{--}1{,}250\ ^\circ\text{C}$ in walking-beam furnaces and compressed between grooved or flat rolls above the recrystallization temperature (**hot rolling**, producing coils, plates, and bars). Acid **pickling** removes surface mill scale ($\text{FeO}/\text{Fe}_3\text{O}_4$), and **cold rolling** reduces strip thickness at room temperature for tight dimensional tolerance and work-hardened strength, followed by batch or continuous **annealing** and galvanizing.

### 2.4 Non-ferrous smelting: copper and aluminum

| Metal | Ore & Concentration | Primary Extraction Route | Specific Energy & Key Equipment |
|---|---|---|---|
| **Copper ($\text{Cu}$)** | Chalcopyrite ($\text{CuFeS}_2$, $0.5\text{--}2\ \%\ \text{Cu}$) concentrated by froth flotation to $\sim 25\text{--}30\ \%\ \text{Cu}$ | **Pyrometallurgical:** Flash smelting furnace ($\text{O}_2$-enriched air) produces $\text{Cu}_2\text{S}$-$\text{FeS}$ **matte** ($60\text{--}70\ \%\ \text{Cu}$) $\to$ Peirce-Smith converter blows air to **blister copper** ($98.5\ \%\ \text{Cu}$) $\to$ anode furnace $\to$ electrolytic refining ($99.99\ \%\ \text{Cu}$ cathodes) | Exothermic sulfide oxidation supplies most smelting heat; off-gas $\text{SO}_2$ feeds a sulfuric acid ($\text{H}_2\text{SO}_4$) plant |
| **Aluminum ($\text{Al}$)** | Bauxite ($\text{Al}_2\text{O}_3\cdot x\text{H}_2\text{O}$) refined via **Bayer process** ($\text{NaOH}$ digestion + calcination) to pure alumina ($\text{Al}_2\text{O}_3$) | **Hall-Héroult electrolytic reduction:** $\text{Al}_2\text{O}_3$ dissolved in molten cryolite ($\text{Na}_3\text{AlF}_6$) at $950\text{--}970\ ^\circ\text{C}$ in carbon-lined pots with consumable carbon anodes ($2\text{Al}_2\text{O}_3 + 3\text{C} \to 4\text{Al} + 3\text{CO}_2$) | Very electricity-intensive: $13{,}000\text{--}14{,}500\ \text{kWh/t Al}$ (DC power via transformer-rectifiers) |

> [!example] Worked Example 2. Blast furnace iron burden and BOF oxygen stoichiometry
> An integrated steelworks produces $2{,}400\ \text{t/day}$ ($100\ \text{t/h}$) of blast-furnace hot metal containing $94.0\ \%\ \text{Fe}$ and $4.2\ \%\ \text{C}$ (balance $\text{Si}$, $\text{Mn}$, $\text{P}$). The iron ore burden contains $88.0\ \%\ \text{Fe}_2\text{O}_3$ (balance gangue), and $98.0\ \%$ of the iron charged reports to the hot metal. Next, the hot metal is refined in a Basic Oxygen Furnace (BOF) using $99.5\ \%$ pure $\text{O}_2$ (by volume) to reduce carbon from $4.20\ \%$ to $0.05\ \%$ and oxidize $0.80\ \%\ \text{Si}$ completely to $\text{SiO}_2$. Inside the vessel, $90\ \%$ of oxidized carbon leaves as $\text{CO}$ and $10\ \%$ leaves as $\text{CO}_2$. Using $M_{\text{Fe}} = 55.845$, $M_{\text{O}} = 16.00$, $M_{\text{C}} = 12.011$, $M_{\text{Si}} = 28.085\ \text{kg/kmol}$, and $V_m = 22.414\ \text{Nm}^3/\text{kmol}$ at STP ($0\ ^\circ\text{C},\ 101.325\ \text{kPa}$), find: (a) the required iron ore feed rate ($\text{t/h}$) and specific ore consumption ($\text{t ore/t hot metal}$), and (b) the stoichiometric $\text{O}_2$ gas volume ($\text{Nm}^3/\text{t hot metal}$) needed for C and Si oxidation. *(Standard metallurgical stoichiometry; Fe and Mn oxidation losses to slag neglected in part b.)*
>
> **Basis:** $100\ \text{t/h}$ hot metal for part (a); $1\ \text{t} = 1{,}000\ \text{kg}$ hot metal charged for part (b).
>
> **(a) Iron fraction in ore and blast furnace ore rate**
>
> $M_{\text{Fe}_2\text{O}_3} = 2(55.845) + 3(16.00) = 159.69\ \text{kg/kmol}$
>
> $w_{\text{Fe,ore}} = 0.880 \times \dfrac{2(55.845)}{159.69} = 0.880 \times 0.69945 = 0.6155\ \dfrac{\text{kg Fe}}{\text{kg ore}}\ (61.55\ \%)$
>
> $\dot m_{\text{ore}} = \dfrac{\dot m_{\text{HM}}\,w_{\text{Fe,HM}}}{\eta_{\text{Fe}}\,w_{\text{Fe,ore}}} = \dfrac{(100.0\ \text{t/h})(0.940)}{(0.980)(0.6155)} = 155.84\ \text{t/h}\quad \left(1.558\ \dfrac{\text{t ore}}{\text{t hot metal}}\right)$
>
> **(b) BOF oxygen requirement per metric ton of hot metal ($1{,}000\ \text{kg}$ basis)**
>
> $\Delta m_{\text{C}} = (0.0420 - 0.0005)(1{,}000\ \text{kg}) = 41.50\ \text{kg C oxidized}$
>
> $n_{\text{C}} = \dfrac{41.50\ \text{kg}}{12.011\ \text{kg/kmol}} = 3.4552\ \text{kmol C}$
>
> Because $\text{C} + \tfrac{1}{2}\text{O}_2 \to \text{CO}$ takes $0.5\ \text{kmol O}_2/\text{kmol C}$ and $\text{C} + \text{O}_2 \to \text{CO}_2$ takes $1.0\ \text{kmol O}_2/\text{kmol C}$:
>
> $n_{\text{O}_2,\text{C}} = (3.4552\ \text{kmol C})\,[0.90(0.5) + 0.10(1.0)] = 1.9003\ \text{kmol O}_2$
>
> $m_{\text{Si}} = (0.0080)(1{,}000\ \text{kg}) = 8.00\ \text{kg Si}; \quad \text{Si} + \text{O}_2 \to \text{SiO}_2$
>
> $n_{\text{O}_2,\text{Si}} = n_{\text{Si}} = \dfrac{8.00\ \text{kg}}{28.085\ \text{kg/kmol}} = 0.2848\ \text{kmol O}_2$
>
> $n_{\text{O}_2,\text{total}} = 1.9003 + 0.2848 = 2.1852\ \text{kmol O}_2\quad (69.93\ \text{kg O}_2/\text{t HM})$
>
> $V_{\text{O}_2,\text{STP}} = (2.1852\ \text{kmol})\left(22.414\ \dfrac{\text{Nm}^3}{\text{kmol}}\right) = 48.98\ \dfrac{\text{Nm}^3\ \text{O}_2}{\text{t HM}}$
>
> $V_{\text{gas,99.5\%}} = \dfrac{48.98}{0.995} = 49.22\ \dfrac{\text{Nm}^3}{\text{t HM}}$
>
> > [!success] Answer
> > (a) $155.84\ \text{t/h}$ iron ore ($1.558\ \text{t ore/t hot metal}$); (b) $49.22\ \text{Nm}^3/\text{t hot metal}$ of $99.5\ \%$ oxygen gas (industrial BOFs typically inject $50\text{--}55\ \text{Nm}^3/\text{t}$ once Mn, P, and Fe oxidation are included).

---

## 3. Sugar milling and refining

A cane sugar central is an integrated extraction, concentration, crystallization, and biomass cogeneration plant. Harvested sugarcane stalks are chopped by rotating knives and hammered by a heavy shredder to rupture sucrose-bearing cells, then squeezed through four to six heavy three-roller mills (or leached in a hot-water diffuser) to separate sweet juice from fibrous **bagasse**. While the juice is clarified, boiled down under vacuum in multiple-effect evaporators, and crystallized in centrifugals, the moist bagasse passes straight by conveyor to high-pressure water-tube boilers that supply both the mill's electricity and all of its process steam.

![[ipe-plants-03-cane-sugar-chp.png|650]]
*Cane sugar mill, optional raw sugar refinery, and bagasse-fired cogeneration (CHP) loop showing exhaust steam supply to the multiple-effect evaporator and vacuum pans.*

### 3.1 Cane preparation and extraction: tandem milling vs. diffusion

1. **Cane handling and preparation:** Cane delivered by truck or railcar passes through unloading cranes, cane tables, **leveler/chopper knives**, and a **heavy-duty shredder** (swinging hammers against an anvil plate) to open $> 85\text{--}90\ \%$ of plant cells.
2. **Tandem milling:** Four to six three-roller mills (top, feed, and discharge rollers with grooved cast-iron shells under hydraulic top-roll loading) squeeze juice sequentially. To wash residual sugar out of the fiber mat, **compound imbibition** sprays hot water ($65\text{--}75\ ^\circ\text{C}$) ahead of the final mill and recirculates thin last-mill juice back toward earlier mills, achieving $94\text{--}96\ \%$ sucrose extraction and leaving bagasse at $\sim 48\text{--}52\ \%$ moisture.
3. **Cane diffusion:** Instead of squeezing repeatedly, shredded cane travels slowly along a long perforated bed while hot water ($75\text{--}85\ ^\circ\text{C}$) percolates countercurrently to leach sucrose ($97\text{--}98\ \%$ extraction), followed by a single dewatering mill to bring bagasse moisture down to $\sim 50\ \%$.

### 3.2 Juice clarification, multiple-effect evaporation, and crystallization

> [!info] Degrees Brix ($^\circ\text{Brix}$) and purity
> **Degrees Brix** is the mass percentage of apparent dissolved solids (mainly sucrose plus soluble non-sugars) in an aqueous sugar solution: $14\ ^\circ\text{Brix}$ means $14\ \text{kg}$ of dissolved solids per $100\ \text{kg}$ of juice. **Apparent purity** is the ratio of sucrose (pol) to total dissolved solids ($\text{Brix}$).

1. **Liming and clarification:** Raw mixed juice (acidic, $\text{pH} \approx 5.2\text{--}5.5$) is heated and dosed with milk of lime ($\text{Ca(OH)}_2$) to $\text{pH} \approx 7.0\text{--}7.3$ to prevent acid inversion of sucrose into glucose and fructose, then heated above $100\ ^\circ\text{C}$ and flashed into a **continuous tray/clarifier** where flocculated calcium phosphate precipitates carry mud particles down as **filter cake** (washed on a rotary vacuum drum filter).
2. **Multiple-effect evaporation:** Clarified juice ($13\text{--}15\ ^\circ\text{Brix}$) must be concentrated to $62\text{--}65\ ^\circ\text{Brix}$ **syrup** without caramelizing sugar. A **quadruple- or quintuple-effect Robert (falling-film or rising-film calandria) evaporator** feeds low-pressure exhaust steam ($\sim 150\text{--}250\ \text{kPa abs}$) only to the **first effect**. Vapor boiled off the first effect heats the second effect at a lower pressure, and so on down to the final effect under deep vacuum ($\sim 15\text{--}20\ \text{kPa abs}$, where juice boils near $55\text{--}60\ ^\circ\text{C}$). Because $1\ \text{kg}$ of steam evaporates roughly $1\ \text{kg}$ of water in each effect, a 4-effect evaporator achieves a **steam economy** of $3.5\text{--}4.0\ \text{kg water evaporated per kg steam}$ *(Hugot, Handbook of Cane Sugar Engineering, 3rd ed.)*.
3. **Vacuum pan boiling and centrifugation:** Concentrated syrup is boiled further under vacuum in single-effect **vacuum pans** seeded with fine sugar crystals until supersaturated massecuite forms. Three-boiling **A, B, and C massecuite** stages maximize sucrose recovery: high-speed **basket centrifugals** spin off liquid **molasses** from raw sugar crystals ($97\text{--}99\ ^\circ\text{pol}$), leaving **final (blackstrap) molasses** ($\sim 30\text{--}35\ \%$ sucrose, unusable for further crystallization, sent to ethanol distilleries or animal feed).

### 3.3 Raw sugar refining and bagasse cogeneration (CHP)

Raw brown sugar still carries a thin coating of molasses film and color bodies. **Refining** removes them in four stages:
1. **Affination:** Raw sugar is mingled with warm heavy syrup and spun in centrifugals to strip the outer molasses film.
2. **Melting and clarification:** Affined sugar is dissolved in hot water ($\sim 65\ ^\circ\text{Brix}$ liquor) and clarified either by **phosphatation** ($\text{H}_3\text{PO}_4 + \text{Ca(OH)}_2$ with air flotation) or **carbonatation** ($\text{Ca(OH)}_2 + \text{CO}_2$ gas from boiler flue gas, filtered in leaf/press filters).
3. **Decolorization:** Clear liquor passes through **activated carbon (GAC)**, **bone char**, or **ion-exchange resin** beds to remove residual colorants.
4. **White-sugar crystallization and drying:** Boiling in white-sugar vacuum pans, centrifuging, and drying in a **fluidized-bed or rotary drum granulator/dryer** yields refined white sugar ($> 99.8\ \%$ sucrose).

**Bagasse cogeneration (CHP):** Cane yields roughly $25\text{--}30\ \%$ wet bagasse ($48\text{--}52\ \%$ moisture, $\text{HHV}_{\text{as-fired}} \approx 8{,}000\text{--}10{,}000\ \text{kJ/kg}$, burned with $25\text{--}35\ \%$ excess air) *(Fuels and Their Properties; Combustion and Flue Gas Analysis)*. Modern Philippine sugar centrals burn bagasse in **spreader-stoker traveling-grate or fluidized-bed boilers** at $4.0\text{--}6.5\ \text{MPa},\ 400\text{--}480\ ^\circ\text{C}$, expand steam through **back-pressure or extraction-condensing steam turbines** to drive mill tandems and alternators, send $150\text{--}250\ \text{kPa}$ exhaust steam to juice heaters, evaporators, and vacuum pans, and export surplus power to the grid.

> [!tip] Quick fact
> - **Solids conservation in evaporators:** Across any evaporator without crystal precipitation or entrainment loss, dissolved solids stay constant: $\dot m_{\text{juice}}\,B_{\text{in}} = \dot m_{\text{syrup}}\,B_{\text{out}}$, where $B$ is mass fraction Brix ($^\circ\text{Brix}/100$).
> - **Board-level bagasse steam rule:** At $50\ \%$ moisture ($\text{HHV} \approx 9{,}200\ \text{kJ/kg}$) and $\eta_b \approx 70\text{--}75\ \%$, $1\ \text{kg}$ of bagasse generates roughly $2.2\text{--}2.5\ \text{kg}$ of high-pressure superheated steam.

> [!example] Worked Example 3. Sugar mill evaporator and bagasse CHP steam balance
> A Philippine cane sugar central crushes $6{,}000\ \text{t cane/day}$ ($\text{tcd}$). Mixed juice extraction is $102\ \%$ on cane at $14.0\ ^\circ\text{Brix}$, and wet bagasse produced is $28.0\ \%$ on cane at $50\ \%$ moisture ($\text{HHV}_{\text{as-fired}} = 9{,}200\ \text{kJ/kg}$). Clarified juice (neglecting mud solids loss) enters a quadruple-effect evaporator at $14.0\ ^\circ\text{Brix}$ and leaves as syrup at $65.0\ ^\circ\text{Brix}$, with a steam economy of $3.6\ \text{kg water evaporated per kg exhaust steam}$. All bagasse is fired in a cogeneration boiler ($\eta_b = 72\ \%$ on HHV) generating steam at $4.2\ \text{MPa},\ 420\ ^\circ\text{C}$ ($h = 3{,}258.18\ \text{kJ/kg}$) from feedwater at $105\ ^\circ\text{C}$ ($h_f = 440.21\ \text{kJ/kg}$). Find: (a) the syrup flow rate ($\text{t/h}$) and total water evaporated ($\text{t/h}$), (b) the exhaust steam demand of the evaporator ($\text{t/h}$), and (c) the boiler high-pressure steam capacity ($\text{t/h}$), steam-to-bagasse ratio, and steam-to-cane ratio. *(IAPWS-IF97 steam properties; standard sugar-central mass/energy balance.)*
>
> **Basis:** Steady milling at $24\ \text{h/day}$; dissolved solids conserved across the evaporator.
>
> **(a) Cane, mixed juice, syrup, and water evaporated**
>
> $\dot m_{\text{cane}} = \dfrac{6{,}000\ \text{t/day}}{24\ \text{h/day}} = 250.00\ \text{t/h}$
>
> $\dot m_{\text{juice}} = 1.02\,(250.00\ \text{t/h}) = 255.00\ \text{t/h}$
>
> $\dot m_{\text{syrup}} = \dot m_{\text{juice}}\,\dfrac{B_{\text{in}}}{B_{\text{out}}} = (255.00\ \text{t/h})\left(\dfrac{0.140}{0.650}\right) = 54.92\ \text{t/h}$
>
> $\dot m_{\text{evap}} = \dot m_{\text{juice}} - \dot m_{\text{syrup}} = 255.00 - 54.92 = 200.08\ \text{t/h}$
>
> **(b) Exhaust steam required by the quadruple-effect evaporator**
>
> $\dot m_{\text{exh}} = \dfrac{\dot m_{\text{evap}}}{\text{Steam economy}} = \dfrac{200.08\ \text{t/h}}{3.6} = 55.58\ \text{t/h}$
>
> **(c) Bagasse boiler steam generation**
>
> $\dot m_{\text{bag}} = 0.280\,(250.00\ \text{t/h}) = 70.00\ \text{t/h}$
>
> $\Delta h_{\text{boiler}} = h_{\text{steam}} - h_f = 3{,}258.18 - 440.21 = 2{,}817.97\ \text{kJ/kg}$
>
> $\dot m_{\text{HP}} = \dfrac{\dot m_{\text{bag}}\,\text{HHV}\,\eta_b}{\Delta h_{\text{boiler}}} = \dfrac{(70.00\ \text{t/h})(9{,}200\ \text{kJ/kg})(0.72)}{2{,}817.97\ \text{kJ/kg}} = 164.54\ \text{t/h}$
>
> $\dfrac{\dot m_{\text{HP}}}{\dot m_{\text{bag}}} = \dfrac{164.54}{70.00} = 2.351\ \dfrac{\text{kg steam}}{\text{kg bagasse}}; \quad \dfrac{\dot m_{\text{HP}}}{\dot m_{\text{cane}}} = \dfrac{164.54}{250.00} = 0.658\ \dfrac{\text{kg steam}}{\text{kg cane}}$
>
> > [!success] Answer
> > (a) $54.92\ \text{t/h}$ syrup and $200.08\ \text{t/h}$ water evaporated; (b) $55.58\ \text{t/h}$ exhaust steam; (c) $164.54\ \text{t/h}$ HP steam ($2.351\ \text{kg/kg bagasse}$, $0.658\ \text{kg/kg cane}$), leaving generous steam capacity for mill drives, juice heaters, vacuum pans, and export power.

---

## 4. Pulp and paper manufacturing

A pulp and paper mill separates wood cellulose fibers from the natural lignin glue that holds trees rigid, cleans and refines those fibers in water suspension, drains the slurry into a continuous sheet on a moving wire screen, and presses and steam-dries the web at speeds exceeding $1{,}000\ \text{m/min}$. In the dominant **Kraft (sulfate) process**, the spent cooking liquor containing dissolved lignin and cooking salts is concentrated and burned in a specialized **recovery boiler**, turning wood waste into high-pressure plant steam while regenerating the cooking chemicals in a closed sodium-sulfur loop.

![[ipe-plants-04-kraft-pulp-recovery.png|650]]
*Kraft pulp mill, Fourdrinier paper machine, and closed-loop black liquor chemical and steam recovery cycle.*

### 4.1 Wood preparation and pulping methods (Kraft, sulfite, and mechanical)

1. **Debarking and chipping:** Logs enter **drum debarkers** (bark is burned as hog fuel in power boilers) and high-speed **disc chippers** to cut uniform $15\text{--}25\ \text{mm}$ chips so cooking liquor penetrates evenly.
2. **Chemical vs. mechanical pulping:** Wood is roughly $40\text{--}45\ \%$ cellulose, $25\text{--}30\ \%$ hemicellulose, and $20\text{--}30\ \%$ lignin. Removing lignin chemically yields strong, bright, long-fiber pulp at lower yield; grinding wood mechanically keeps nearly all wood mass at higher yield but produces weaker paper that yellows in light *(Biermann, Handbook of Pulping and Papermaking, 2nd ed.)*.

| Pulping Process | Reagents / Equipment | Oven-Dry Yield | Key Fiber Properties & Uses |
|---|---|---|---|
| **Kraft (sulfate)** | **White liquor**: $\text{NaOH} + \text{Na}_2\text{S}$ ($\text{pH} > 13$); Kamyr continuous or batch digester at $165\text{--}175\ ^\circ\text{C}$, $7\text{--}8\ \text{bar}$ | $45\text{--}52\ \%$ | Strongest chemical pulp (Kraft = strength); handles resinous softwoods (pine); bag paper, linerboard, bleached printing paper |
| **Sulfite** | Acid bisulfite ($\text{Ca(HSO}_3)_2$, $\text{Mg(HSO}_3)_2$, or $\text{NH}_4\text{HSO}_3$ + $\text{SO}_2$) at $130\text{--}150\ ^\circ\text{C}$ | $48\text{--}55\ \%$ | Bright unbleached pulp, easily bleached, weaker than Kraft; tissue, dissolving pulp |
| **Mechanical (SGW / TMP)** | Stone Groundwood (grindstone) or Thermomechanical Pulping (steam-preheated disc refiners at $120\text{--}135\ ^\circ\text{C}$) | $90\text{--}95\ \%$ | High opacity and bulk, lower tensile strength (lignin remains); newsprint, magazine base |

### 4.2 Washing, bleaching, stock preparation, and paper machines

1. **Brown-stock washing and screening:** Cooked pulp from the digester blow tank passes through multi-stage **rotary vacuum drum washers** or **diffusion washers** in countercurrent flow with hot water. Good washing recovers $> 98\ \%$ of dissolved chemicals into **weak black liquor** ($14\text{--}17\ \%$ dry solids) without over-diluting the evaporator feed.
2. **Bleaching:** Unbleached Kraft pulp is dark brown from residual oxidized lignin. Modern **Elemental Chlorine Free (ECF)** sequences use oxygen delignification ($\text{O}_2$), chlorine dioxide ($\text{ClO}_2$), alkaline extraction ($\text{NaOH}$), and hydrogen peroxide ($\text{H}_2\text{O}_2$) in stages ($D_0 - E_{\text{OP}} - D_1 - D_2$) to reach $88\text{--}90\ \%$ ISO brightness without forming dioxins.
3. **Stock preparation:** Pulp slurry is beaten in **disc or conical refiners** to fibrillate fiber walls (increasing inter-fiber hydrogen bonding), blended with fillers ($\text{CaCO}_3$, kaolin clay), sizing agents (rosin/AKD for water resistance), and retention aids, then diluted to $0.5\text{--}1.0\ \%$ consistency.
4. **Paper machine (Fourdrinier vs. twin-wire):**
   - **Headbox and forming section:** Distributes dilute stock uniformly onto a moving porous fabric (**Fourdrinier wire** drains downward via hydrofoils and vacuum suction boxes; **twin-wire gap formers** sandwich the jet between two converging wires for two-sided drainage at $1{,}200\text{--}2{,}000\ \text{m/min}$). Web solids rise from $\sim 1\ \%$ to $\sim 20\ \%$.
   - **Press section:** Felt-lined **nip rolls** squeeze water mechanically from $\sim 20\ \%$ to $\sim 45\text{--}50\ \%$ solids. Pressing is far cheaper than thermal drying.
   - **Dryer section:** The sheet snakes over $30\text{--}80$ **steam-heated cast-iron drying cylinders** (saturated steam at $2\text{--}8\ \text{bar}$) inside a heat-recovery hood that dries the web down to $5\text{--}7\ \%$ moisture.
   - **Calendering and reel:** Steel calender rolls smooth surface thickness and gloss before winding onto jumbo reels.

### 4.3 Black liquor recovery boiler and causticizing loop

> [!info] Air-dry ton ($\text{ADt}$) vs. Oven-dry ton ($\text{ODt}$)
> Pulp trade defines **1 air-dry metric ton ($\text{ADt}$)** as pulp at **$10\ \%$ moisture** ($90\ \%$ oven-dry fiber, so $1\ \text{ADt} = 0.90\ \text{ODt}$). Always check whether yield and black-liquor solids are quoted per $\text{ADt}$ or per $\text{ODt}$.

The Kraft chemical recovery cycle closes two loops simultaneously:
1. **Evaporation:** Weak black liquor ($15\ \%$ solids) is concentrated in a **6- to 7-effect falling-film evaporator** plus high-solids concentrator to **$70\text{--}80\ \%$ dry solids** so it burns autogenously without auxiliary fuel.
2. **Tomlinson recovery boiler:** Concentrated black liquor sprays onto the furnace walls and drops onto a reducing **char bed**. Organics (lignin, $\text{HHV} \approx 13{,}500\text{--}15{,}000\ \text{kJ/kg dry solids}$) burn to generate $6\text{--}10\ \text{MPa}$ superheated steam for the mill CHP turbines, while makeup saltcake ($\text{Na}_2\text{SO}_4$) is reduced on the char bed to sodium sulfide ($\text{Na}_2\text{S} + \text{Na}_2\text{CO}_3$). Molten **smelt** drains out the hearth spouts into a dissolving tank to form **green liquor**.
3. **Causticizing and lime kiln:** In the slaker/causticizer tanks, slaked lime ($\text{Ca(OH)}_2$) converts inactive sodium carbonate back into active caustic soda:

$$\text{Na}_2\text{CO}_3 + \text{Ca(OH)}_2 \longrightarrow 2\text{NaOH} + \text{CaCO}_3 \downarrow$$

Regenerated **white liquor** ($\text{NaOH} + \text{Na}_2\text{S}$) returns to the digester, while precipitated **lime mud** ($\text{CaCO}_3$) is dewatered and calcined at $1{,}000\text{--}1{,}100\ ^\circ\text{C}$ in a **rotary lime kiln** ($\text{CaCO}_3 \to \text{CaO} + \text{CO}_2$) to regenerate $\text{CaO}$ for reuse.

> [!tip] Quick fact
> - **Black liquor solids generation:** An unbleached or bleached Kraft mill produces roughly $1.4\text{--}1.7\ \text{t}$ of dry black liquor solids ($\text{BLS}$) per $\text{ADt}$ of pulp, supplying enough steam and power to make a modern Kraft pulp mill energy self-sufficient.
> - **Smelt-water explosion hazard:** Water leaking into molten $\text{Na}_2\text{S}/\text{Na}_2\text{CO}_3$ smelt inside a recovery boiler causes rapid steam-vapor explosion; emergency rapid-drain systems are mandatory safety equipment.

> [!example] Worked Example 4. Kraft black liquor evaporation and recovery boiler steam balance
> A Kraft pulp mill produces $800\ \text{ADt/day}$ of pulp ($1\ \text{ADt} = 0.90\ \text{ODt}$) at $47.0\ \%$ oven-dry wood-to-pulp yield. Weak black liquor leaves the washers at $15.0\ \%$ dry solids at a specific rate of $1{,}550\ \text{kg dry black liquor solids (BLS)/ADt}$ and is concentrated to $72.0\ \%$ dry solids before firing in a Tomlinson recovery boiler. Dry black liquor solids have $\text{HHV} = 14{,}200\ \text{kJ/kg}$, and the recovery boiler operates at $66.0\ \%$ thermal efficiency generating steam at $6.5\ \text{MPa},\ 460\ ^\circ\text{C}$ ($h = 3{,}320.12\ \text{kJ/kg}$) from feedwater at $130\ ^\circ\text{C}$ ($h_f = 546.39\ \text{kJ/kg}$). Find: (a) oven-dry wood chip demand ($\text{ODt/day}$) and dry BLS firing rate ($\text{t/h}$), (b) water evaporated in concentrating the black liquor from $15.0\ \%$ to $72.0\ \%$ solids ($\text{t/h}$), and (c) recovery boiler high-pressure steam production ($\text{t/h}$). *(IAPWS-IF97 steam properties; standard Kraft recovery balance.)*
>
> **Basis:** Steady 24 h/day operation; dry solids mass conserved across the evaporator.
>
> **(a) Oven-dry wood chip input and dry BLS rate**
>
> $\dot m_{\text{OD pulp}} = (800\ \text{ADt/day})(0.90\ \text{ODt/ADt}) = 720.0\ \text{ODt/day}$
>
> $\dot m_{\text{OD wood}} = \dfrac{720.0\ \text{ODt/day}}{0.470} = 1{,}531.91\ \text{ODt/day}$
>
> $\dot m_{\text{BLS}} = \dfrac{(800\ \text{ADt/day})(1.550\ \text{t BLS/ADt})}{24\ \text{h/day}} = 51.67\ \text{t/h}$
>
> **(b) Water evaporated in black liquor concentration**
>
> $\dot m_{\text{weak BL}} = \dfrac{51.67\ \text{t/h}}{0.150} = 344.44\ \text{t/h}$
>
> $\dot m_{\text{strong BL}} = \dfrac{51.67\ \text{t/h}}{0.720} = 71.76\ \text{t/h}$
>
> $\dot m_{\text{evap,BL}} = 344.44 - 71.76 = 272.69\ \text{t/h}$
>
> **(c) Recovery boiler steam output**
>
> $\Delta h_{\text{rec}} = 3{,}320.12 - 546.39 = 2{,}773.74\ \text{kJ/kg}$
>
> $\dot m_{\text{steam,rec}} = \dfrac{\dot m_{\text{BLS}}\,\text{HHV}_{\text{BLS}}\,\eta_{\text{rec}}}{\Delta h_{\text{rec}}} = \dfrac{(51.67\ \text{t/h})(14{,}200\ \text{kJ/kg})(0.660)}{2{,}773.74\ \text{kJ/kg}} = 174.57\ \text{t/h}$
>
> > [!success] Answer
> > (a) $1{,}531.91\ \text{ODt/day}$ wood chips and $51.67\ \text{t/h}$ dry BLS; (b) $272.69\ \text{t/h}$ water evaporated; (c) $174.57\ \text{t/h}$ high-pressure steam from the recovery boiler.

---

## 5. Food, beverage, and agro-industrial processing

Agro-industrial plants turn perishable farm crops, oilseeds, and raw milk or fruit into shelf-stable commodities using two contrasting toolkits: dry mechanical size-separation trains for grains and oilseeds, and sanitary stainless-steel heat exchangers, pressure retorts, and refrigeration tunnels for beverages and food. In Philippine board exams, agro-drying problems sit squarely inside Industrial Plant Engineering because moisture removal links psychrometric air balances directly to fan and steam-coil loads *(Capote & Mandawe, pp. VI-8 to VI-10)*.

![[ipe-plants-05-agro-food-processing.png|650]]
*Agro-industrial process trains: dry rice milling with paddy separation, combined mechanical/solvent edible oil extraction and RBD refining, and sanitary HTST/UHT dairy and thermal food processing.*

### 5.1 Grain and rice milling, flour milling, and feed pelletizing

1. **Rice milling train:** Harvested paddy (palay, $20\text{--}26\ \%\ \text{MC}_{\text{wb}}$) must first be dried in **continuous tower dryers** (vertical shaft with cascading baffles and hot air at $45\text{--}60\ ^\circ\text{C}$) or fluidized/recirculating batch dryers down to $13\text{--}14\ \%$ moisture for safe storage and minimal kernel breakage *(Capote & Mandawe, p. VI-8)*. Dried paddy then enters:
   - **Pre-cleaning:** Vibrating sieves, aspirators, and magnetic separators remove straw, stones, and tramp iron.
   - **Hulling (husking):** Twin **rubber-roll hullers** turning at differential peripheral speeds strip the silica-rich husk by shear without crushing the brown rice kernel ($\sim 20\ \%$ husk, often burned in biomass rice-husk boilers).
   - **Paddy separation:** Gravity oscillating compartment tables separate unhulled paddy (recycled back to the huller) from brown rice.
   - **Whitening and polishing:** Abrasive emery-stone cones and friction/mist polishers rub off the bran layer ($\sim 8\text{--}10\ \%$ bran, valuable for rice-bran oil or feed) to leave finished white rice.
   - **Grading and dust collection:** Indented-cylinder **length graders** separate whole head rice ($\sim 60\text{--}68\ \%$ milling recovery) from brokens; optical color sorters eject discolored grains; **cyclone separators and baghouse filters** capture explosive grain dust.
2. **Flour milling and animal feed pelletizing:** Wheat kernels are tempered with water ($15\text{--}16\ \%$ MC) to toughen bran, then sheared through **corrugated break rolls** and **smooth reduction rolls** interspersed with **plansifters** and middlings purifiers to extract endosperm flour ($\sim 72\text{--}78\ \%$ extraction). In **feed mills**, ground corn/soybean meal is conditioned with live steam ($75\text{--}85\ ^\circ\text{C}$ to gelatinize starch), extruded through radial **ring-die pellet mills**, and cooled/dried in counterflow air coolers.

### 5.2 Edible oil extraction and refining

Oilseeds (copra, soybean, palm kernel, sunflower) are processed either mechanically or by hybrid press-plus-solvent extraction:
1. **Preparation and mechanical expelling:** Seeds are cleaned, cracked, flaked to thin cells, and cooked at $90\text{--}105\ ^\circ\text{C}$ to coagulate proteins and lower oil viscosity. High-pressure **continuous screw expellers** squeeze out oil, leaving expeller cake with $6\text{--}8\ \%$ residual oil (suitable alone for high-oil seeds like copra or palm kernel).
2. **Solvent extraction:** For soybeans ($\sim 18\text{--}20\ \%$ oil) or to recover residual oil from expeller cake, **percolation extractors** wash flakes countercurrently with food-grade **hexane** ($\text{C}_6\text{H}_{14}$, b.p. $\sim 69\ ^\circ\text{C}$), which drops meal residual oil below $1\ \%$. A **desolventizer-toaster-dryer-cooler (DTDC)** strips and condenses hexane from meal, while vacuum evaporators recover hexane from the oil-solvent miscella.
3. **RBD (Refined, Bleached, Deodorized) refining:** Crude vegetable oil passes through **degumming** (water/phosphoric acid removes phospholipids), **alkali neutralization** ($\text{NaOH}$ precipitates free fatty acids as soapstock), **bleaching** (activated clay adsorbs pigments under vacuum), and **steam deodorization** ($240\text{--}260\ ^\circ\text{C}$ under $2\text{--}5\ \text{mbar}$ vacuum with stripping steam to boil off volatile odor aldehydes).

### 5.3 Beverage, dairy, thermal food processing, CIP, and freezing

> [!info] Pasteurization (HTST / UHT) vs. commercial sterilization (retorting)
> **Pasteurization** destroys vegetative pathogens and extends refrigerated shelf life without cooking the product: **HTST** holds liquid milk at $72\ ^\circ\text{C}$ for $15\ \text{s}$ in a stainless-steel plate heat exchanger (with $85\text{--}92\ \%$ internal heat regeneration between cold raw feed and hot pasteurized stream). **UHT (Ultra-High Temperature)** heats at $135\text{--}145\ ^\circ\text{C}$ for $2\text{--}5\ \text{s}$ followed by aseptic packaging for room-temperature shelf life. **Retorting** sterilizes sealed cans or pouches in pressurized batch or hydrostatic steam retorts at $121.1\ ^\circ\text{C}$ ($F_0 \ge 3\ \text{min}$) to inactivate heat-resistant *Clostridium botulinum* spores.

- **Brewing and fermentation:** Malted barley is mashed in warm water to convert starch to fermentable sugars, boiled with hops in a steam-jacketed **brew kettle**, cooled rapidly through a plate heat exchanger, and fermented in jacketed glycol-cooled cylindroconical tanks ($\text{C}_6\text{H}_{12}\text{O}_6 \to 2\text{C}_2\text{H}_5\text{OH} + 2\text{CO}_2$).
- **Clean-in-Place (CIP):** Automated sanitary loops pump hot caustic ($\text{NaOH}$ at $70\text{--}80\ ^\circ\text{C}$), acid ($\text{HNO}_3/\text{H}_3\text{PO}_4$), and sanitizing rinses at $> 1.5\ \text{m/s}$ turbulent velocity through pipes, tanks, and heat exchangers without dismantling equipment.
- **Blast freezing and cold storage:** High-velocity air ($3\text{--}6\ \text{m/s}$) at $-30$ to $-40\ ^\circ\text{C}$ inside **blast freezers** or **spiral IQF tunnels** freezes meat and seafood rapidly so small ice crystals preserve cell texture before moving to $-18$ to $-25\ ^\circ\text{C}$ ammonia-refrigerated cold rooms.

### 5.4 Drying moisture and regain relations (board standard)

Board drying problems distinguish sharply between **moisture content on a wet (gross) basis** ($\text{MC}_{\text{wb}}$) and **regain on a bone-dry basis** ($R$ or $\text{MC}_{\text{db}}$) *(Capote & Mandawe, pp. VI-9 to VI-10)*:

$$\text{MC}_{\text{wb}} = \frac{m_w}{m_{\text{gross}}} = \frac{m_w}{\text{BDW} + m_w}, \qquad R = \frac{m_w}{\text{BDW}} = \frac{\text{MC}_{\text{wb}}}{1 - \text{MC}_{\text{wb}}}$$

Across any adiabatic or heated dryer, **bone-dry solids ($\text{BDW}$)** remain strictly conserved:

$$\text{BDW} = \dot m_{\text{in}}(1 - \text{MC}_{\text{in}}) = \dot m_{\text{out}}(1 - \text{MC}_{\text{out}})$$

$$\dot m_{\text{evap}} = \dot m_{\text{in}} - \dot m_{\text{out}} = \dot m_{\text{da}}(W_3 - W_2), \qquad \dot Q_{\text{heater}} = \dot m_{\text{da}}(h_2 - h_1)$$

> [!tip] Quick fact
> - **Board-exam dryer trap:** Never subtract wet-basis percentages directly ($24\ \% - 14\ \% \ne 10\ \%$ of feed evaporated!). Always compute $\text{BDW}$ first, then divide by $(1 - \text{MC}_{\text{out}})$ to find dried product mass *(Capote & Mandawe, p. VI-37)*.
> - **Rice-husk ash composition:** Rice husk contains $15\text{--}20\ \%$ ash rich in amorphous silica ($\text{SiO}_2$), making it abrasive in conveyors and prone to slagging if grate temperatures exceed ash fusion limits.

> [!example] Worked Example 5. Continuous paddy tower dryer moisture and air balance
> A continuous tower dryer processes $2{,}500\ \text{kg/h}$ of wet paddy entering at $24.0\ \%$ moisture (wet basis) and discharges dried grain at $14.0\ \%$ moisture (wet basis). Fresh air enters the steam coil at $h_1 = 62.5\ \text{kJ/kg da}$ with $W_1 = 0.014\ \text{kg/kg da}$, leaves the coil heated to $55\ ^\circ\text{C}$ ($h_2 = 91.5\ \text{kJ/kg da},\ W_2 = 0.014\ \text{kg/kg da}$), and exits the drying tower at $W_3 = 0.025\ \text{kg/kg da}$. Find: (a) the bone-dry grain mass flow, dried paddy output ($\text{kg/h}$), and water evaporated ($\text{kg/h}$), (b) the dry-air mass flow rate ($\text{kg/s}$) and steam-coil heater duty ($\text{kW}$), and (c) the moisture regain (dry basis) at inlet and outlet. *(Modeled on Capote & Mandawe, pp. VI-9 to VI-10, VI-37.)*
>
> **Basis:** Steady continuous drying; bone-dry solids conserved.
>
> **(a) Bone-dry weight, dried product, and water evaporated**
>
> $\text{BDW} = \dot m_{\text{in}}(1 - \text{MC}_{\text{in}}) = (2{,}500\ \text{kg/h})(1 - 0.240) = 1{,}900.00\ \text{kg/h}$
>
> $\dot m_{\text{out}} = \dfrac{\text{BDW}}{1 - \text{MC}_{\text{out}}} = \dfrac{1{,}900.00\ \text{kg/h}}{1 - 0.140} = 2{,}209.30\ \text{kg/h}$
>
> $\dot m_{\text{evap}} = \dot m_{\text{in}} - \dot m_{\text{out}} = 2{,}500.00 - 2{,}209.30 = 290.70\ \text{kg/h}$
>
> **(b) Dry-air mass flow rate and heater duty**
>
> $\dot m_{\text{da}} = \dfrac{\dot m_{\text{evap}}}{W_3 - W_2} = \dfrac{290.70\ \text{kg/h}}{0.025 - 0.014\ \text{kg/kg da}} = 26{,}427.06\ \text{kg da/h} = 7.341\ \text{kg da/s}$
>
> $\dot Q_{\text{heater}} = \dot m_{\text{da}}(h_2 - h_1) = (7.341\ \text{kg/s})(91.5 - 62.5\ \text{kJ/kg}) = 212.88\ \text{kW}$
>
> **(c) Inlet and outlet regain (dry basis)**
>
> $R_{\text{in}} = \dfrac{\text{MC}_{\text{in}}}{1 - \text{MC}_{\text{in}}} = \dfrac{0.240}{0.760} = 31.58\ \%$
>
> $R_{\text{out}} = \dfrac{\text{MC}_{\text{out}}}{1 - \text{MC}_{\text{out}}} = \dfrac{0.140}{0.860} = 16.28\ \%$
>
> > [!success] Answer
> > (a) $\text{BDW} = 1{,}900.00\ \text{kg/h}$, dried paddy $= 2{,}209.30\ \text{kg/h}$, water evaporated $= 290.70\ \text{kg/h}$; (b) $7.341\ \text{kg da/s}$ and $212.88\ \text{kW}$ heater duty; (c) regain $31.58\ \%$ in and $16.28\ \%$ out.

---

## 6. Glass, ceramics, and refractories

Glass and ceramic plants transform mineral silicates into amorphous transparent sheets/bottles or crystalline fired ware at $1{,}050\text{--}1{,}600\ ^\circ\text{C}$. Because melting silica-soda-lime glass requires continuous firing near $1{,}550\ ^\circ\text{C}$, exhausting flue gas directly to atmosphere would waste over two-thirds of the fuel's energy. Large glass furnaces therefore sit atop twin chambers of stacked firebrick (**checkerwork regenerators**) that alternate every $15\text{--}20\ \text{min}$, storing exhaust heat in bricks on one side while preheating incoming combustion air above $1{,}100\ ^\circ\text{C}$ on the other.

![[ipe-plants-06-glass-ceramics-kiln.png|650]]
*Float glass melting plant with cyclic checker-brick regenerators, molten tin bath, and annealing lehr (top), and ceramic body shaping with a continuous three-zone tunnel kiln (bottom).*

### 6.1 Glass batching, regenerative vs. recuperative melting furnaces

Soda-lime-silica glass (about $72\ \%\ \text{SiO}_2$, $14\ \%\ \text{Na}_2\text{O}$, $10\ \%\ \text{CaO}$, plus $\text{MgO}/\text{Al}_2\text{O}_3$) is batched from silica sand, soda ash ($\text{Na}_2\text{CO}_3$), limestone ($\text{CaCO}_3$), and $20\text{--}40\ \%$ crushed recycled **cullet** (each $10\ \%$ cullet cuts melting energy by $\sim 2.5\text{--}3\ \%$ because cullet needs no endothermic carbonate decomposition).

- **Regenerative tank furnaces (Siemens-Martin type):** Used for continuous float and large container furnaces ($150\text{--}900\ \text{t/day}$). Exhaust gas at $1{,}400\text{--}1{,}500\ ^\circ\text{C}$ heats refractory checker bricks in one chamber while incoming combustion air passes through the opposite pre-heated chamber; reversing valves swap flow every $15\text{--}20\ \text{min}$ and preheat air to $1{,}050\text{--}1{,}250\ ^\circ\text{C}$.
- **Recuperative furnaces:** Continuous metal or ceramic **recuperators** transfer heat steadily across tube walls without reversing valves. Simpler and cheaper for smaller specialty or fiberglass tanks ($< 150\ \text{t/day}$), but lower air preheat ($650\text{--}850\ ^\circ\text{C}$) than brick regenerators.
- **Oxy-fuel melting:** Replaces air ($79\ \%\ \text{N}_2$) with pure $\text{O}_2$ from an ASU, eliminating nitrogen ballast in flue gas and cutting thermal $\text{NO}_x$ and specific fuel demand.

### 6.2 Float glass process, container forming, and annealing lehrs

1. **Float glass (Pilkington process):** Molten glass leaves the refiner at $\sim 1{,}100\ ^\circ\text{C}$ and pours continuously onto a pool of **molten tin** ($\rho_{\text{Sn}} \approx 6{,}500\ \text{kg/m}^3$ vs. $\rho_{\text{glass}} \approx 2{,}500\ \text{kg/m}^3$, melting point $232\ ^\circ\text{C}$, negligible vapor pressure). Gravity and surface tension flatten the ribbon to mirror-smooth parallelism without grinding, while a nitrogen-hydrogen ($\text{N}_2 + 5\text{--}10\ \%\ \text{H}_2$) atmosphere prevents tin oxidation. Top water-cooled edge rollers stretch or compress the ribbon to set thickness ($2\text{--}19\ \text{mm}$).
2. **Container glass (IS machine):** A refractory plunger extrudes viscous glass gobs into Individual Section (IS) molds using **blow-and-blow** (narrow-neck bottles: parison blown by air) or **press-and-blow** (wide-mouth jars and lightweight bottles: parison pressed by a metal plunger for uniform wall thickness).
3. **Annealing lehr:** Rapidly formed glass locks in steep surface-to-core thermal gradients that would shatter upon cooling. Products travel through a long heated-and-cooled tunnel (**annealing lehr**), holding briefly near the **annealing point** ($\sim 530\text{--}560\ ^\circ\text{C}$) to relax internal stresses, then cooling slowly through the strain point ($\sim 480\ ^\circ\text{C}$) down to ambient temperature.

> [!tip] Quick fact
> - **Why molten tin?** Tin melts at $232\ ^\circ\text{C}$, boils above $2{,}600\ ^\circ\text{C}$ (never boils at the $1{,}050\ ^\circ\text{C}$ glass pour), is denser than glass ($6.5\ \text{vs.}\ 2.5\ \text{g/cm}^3$), and does not chemically wet or dissolve into soda-lime glass under a reducing $\text{N}_2/\text{H}_2$ blanket.
> - **Annealing vs. tempering:** **Annealing** cools slowly through the strain range to remove stress (cuts cleanly); **tempering** reheats glass to $\sim 620\ ^\circ\text{C}$ and quenches both faces rapidly with cold air jets to lock compressive stress on the surface (4–5 times stronger, crumbles into small blunt cubes when broken).

### 6.3 Ceramic shaping, glazing, tunnel kiln firing, and refractories

| Ceramic Shaping Method | Moisture / Feed State | Typical Products | Mechanism |
|---|---|---|---|
| **Slip casting** | Aqueous clay-mineral slurry (**slip**, $25\text{--}35\ \%$ water) | Sanitaryware (toilets, sinks), hollow artware | Porous **plaster of Paris** ($\text{CaSO}_4\cdot \tfrac{1}{2}\text{H}_2\text{O}$) mold draws water by capillary suction, building a solid clay shell against the mold wall |
| **Extrusion** | Stiff plastic clay paste ($15\text{--}22\ \%$ water) | Bricks, hollow blocks, ceramic pipes, honeycomb catalysts | Auger screw forces clay continuously through a shaped die; wire cutter slices bricks |
| **Dry / isostatic pressing** | Spray-dried granules ($4\text{--}7\ \%$ water) | Floor/wall tiles, spark-plug insulators, refractory bricks | Hydraulic punches ($20\text{--}50\ \text{MPa}$) compact granules inside steel dies |

After shaping and glaze spraying (silica-flux-alumina suspension that melts into a glassy waterproof coat), green ware passes through a **waste-heat tunnel dryer** ($< 1\ \%$ residual moisture so steam does not burst ware in the kiln), then rides refractory **kiln cars** through a continuous **tunnel kiln**:
1. **Preheating zone ($200\text{--}800\ ^\circ\text{C}$):** Counterflowing flue gas drives off chemically bound clay water ($\sim 500\ ^\circ\text{C}$) and burns out organic binders.
2. **Firing / sintering zone ($1{,}050\text{--}1{,}600\ ^\circ\text{C}$):** Burners sinter particles and melt glassy **vitrification** bonds.
3. **Cooling zone:** Cold ambient air blows over exiting fired ware, cooling the product while preheating the air for the firing burners and supplying dry warm air to the tunnel dryer.

**Refractories:** High-temperature linings are classified chemically so molten slag does not corrode them: **acid refractories** (silica, fireclay $\text{Al}_2\text{O}_3$-$\text{SiO}_2$), **basic refractories** (magnesia $\text{MgO}$, dolomite $\text{CaO}\cdot\text{MgO}$ for BOF steel converters and cement kiln burning zones), and **neutral refractories** (high-alumina, chromite, silicon carbide $\text{SiC}$).

> [!example] Worked Example 6. Regenerative glass melting furnace air-preheat fuel saving
> A continuous float-glass furnace pulls $400\ \text{t/day}$ of molten glass. Melting the batch requires $1{,}850\ \text{kJ/kg glass}$ absorbed by the glass, plus $3{,}500\ \text{kW}$ of structural wall and radiation losses from the melting chamber. The furnace burns heavy fuel oil ($\text{LHV} = 41{,}000\ \text{kJ/kg}$) with $15.2\ \text{kg air/kg fuel}$ (producing $16.2\ \text{kg flue gas/kg fuel}$). Combustion products leave the melting chamber at $1{,}450\ ^\circ\text{C}$ (ambient reference $25\ ^\circ\text{C}$); take $c_{p,\text{fg}} = 1.25\ \text{kJ/kg}\cdot\text{K}$ and $c_{p,\text{air}} = 1.10\ \text{kJ/kg}\cdot\text{K}$. Compare furnace operation (a) without heat recovery (combustion air at $25\ ^\circ\text{C}$) and (b) with checker-brick regenerators preheating combustion air to $1{,}100\ ^\circ\text{C}$: find the fuel mass flow rate ($\text{kg/s}$), specific energy consumption ($\text{kJ/kg glass}$), and percentage fuel saving. *(Control-volume furnace energy balance.)*
>
> **Basis:** Steady continuous pull ($86{,}400\ \text{s/day}$); chamber energy balance around the melting space above the bath.
>
> **(a) Chamber thermal demand and unheated-air fuel rate**
>
> $\dot m_{\text{glass}} = \dfrac{400 \times 10^3\ \text{kg/day}}{86{,}400\ \text{s/day}} = 4.630\ \text{kg/s}$
>
> $\dot Q_{\text{chamber}} = (4.630\ \text{kg/s})(1{,}850\ \text{kJ/kg}) + 3{,}500\ \text{kW} = 8{,}564.8 + 3{,}500.0 = 12{,}064.8\ \text{kW}$
>
> Heat carried out of the melter by flue gas per kg of fuel:
>
> $q_{\text{fg,exit}} = m_{\text{fg}}\,c_{p,\text{fg}}\,(T_{\text{exit}} - T_{\text{amb}}) = (16.2)(1.25)(1{,}450 - 25) = 28{,}856.2\ \text{kJ/kg fuel}$
>
> Available heat inside the chamber without air preheat:
>
> $q_{\text{avail,A}} = \text{LHV} - q_{\text{fg,exit}} = 41{,}000 - 28{,}856.2 = 12{,}143.8\ \text{kJ/kg fuel}$
>
> $\dot m_{\text{fuel,A}} = \dfrac{\dot Q_{\text{chamber}}}{q_{\text{avail,A}}} = \dfrac{12{,}064.8\ \text{kW}}{12{,}143.8\ \text{kJ/kg}} = 0.9935\ \text{kg/s}$
>
> $\text{SEC}_{\text{A}} = \dfrac{(0.9935\ \text{kg/s})(41{,}000\ \text{kJ/kg})}{4.630\ \text{kg/s}} = 8{,}798\ \text{kJ/kg glass}$
>
> **(b) Regenerative air preheat to $1{,}100\ ^\circ\text{C}$**
>
> $q_{\text{preheat}} = \text{AFR}\,c_{p,\text{air}}\,(T_{\text{air,pre}} - T_{\text{amb}}) = (15.2)(1.10)(1{,}100 - 25) = 17{,}974.0\ \text{kJ/kg fuel}$
>
> $q_{\text{avail,B}} = q_{\text{avail,A}} + q_{\text{preheat}} = 12{,}143.8 + 17{,}974.0 = 30{,}117.8\ \text{kJ/kg fuel}$
>
> $\dot m_{\text{fuel,B}} = \dfrac{12{,}064.8\ \text{kW}}{30{,}117.8\ \text{kJ/kg}} = 0.4006\ \text{kg/s}$
>
> $\text{SEC}_{\text{B}} = \dfrac{(0.4006\ \text{kg/s})(41{,}000\ \text{kJ/kg})}{4.630\ \text{kg/s}} = 3{,}548\ \text{kJ/kg glass}$
>
> $\%\ \text{Fuel saving} = \dfrac{0.9935 - 0.4006}{0.9935} \times 100\ \% = 59.68\ \%$
>
> > [!success] Answer
> > (a) Without regenerator: $0.9935\ \text{kg/s}$ fuel ($\text{SEC} = 8{,}798\ \text{kJ/kg glass}$); (b) with regenerator: $0.4006\ \text{kg/s}$ fuel ($\text{SEC} = 3{,}548\ \text{kJ/kg glass}$), which cuts fuel use by $59.68\ \%$.

---

## 7. Petrochemical and chemical process plants

Petrochemical complexes and industrial gas plants convert crude oil, natural gas, and ambient air into fuels, polymers, pure gases, and fertilizers using vapor-liquid fractionation, high-temperature catalytic reactors, and deep cryogenic distillation. Every unit rests on physical phase equilibrium (boiling-point separation at atmospheric, vacuum, or sub-zero pressure) combined with controlled chemical kinetics (catalytic cracking, reforming, or high-pressure synthesis).

![[ipe-plants-07-petrochemical-asu-haber.png|650]]
*Petroleum refinery upgrading train (top), Linde double-column cryogenic air separation unit (middle), and Haber-Bosch ammonia-urea synthesis complex (bottom).*

### 7.1 Petroleum refining: desalting, fractional distillation, and upgrading

1. **Electrostatic desalting:** Raw crude carries emulsified brine ($\text{NaCl}$, $\text{MgCl}_2$, $\text{CaCl}_2$) that fouls exchangers and hydrolyzes to corrosive $\text{HCl}$ in the tower overhead. Heating crude to $120\text{--}150\ ^\circ\text{C}$, mixing $4\text{--}8\ \%$ wash water, and passing through a $15\text{--}30\ \text{kV}$ electrostatic coalescer drops salt below $3\text{--}5\ \text{ptb}$ (pounds per thousand barrels).
2. **Atmospheric distillation unit (ADU):** Desalted crude is heated to $\sim 350\text{--}370\ ^\circ\text{C}$ in a fired **pipe-still heater** and flashed into a trayed fractionating column ($1.2\text{--}2.0\ \text{bar}$) with side **steam strippers** *(Fuels and Their Properties; Labra, pp. 22–23)*:
   - **Overhead ($< 35\ ^\circ\text{C}$):** Fuel gas and LPG ($\text{C}_1\text{--}\text{C}_4$).
   - **Light/heavy naphtha ($35\text{--}180\ ^\circ\text{C}$):** Gasoline blendstock and petrochemical cracker/reformer feed.
   - **Kerosene / Jet A-1 ($180\text{--}250\ ^\circ\text{C}$):** Aviation turbine fuel and illuminating kerosene.
   - **Diesel / atmospheric gas oil ($250\text{--}360\ ^\circ\text{C}$):** Compression-ignition fuels.
   - **Atmospheric residue ($> 360\ ^\circ\text{C}$):** Bottoms fed to vacuum distillation.
3. **Vacuum distillation unit (VDU):** Heating atmospheric residue above $390\ ^\circ\text{C}$ at atmospheric pressure would thermally crack and coke the tubes. Dropping column pressure to **$3\text{--}6\ \text{kPa abs}$** via steam-jet ejectors lowers boiling temperatures so **vacuum gas oil (VGO)** distills cleanly overhead and **asphalt/vacuum residue** exits the bottom.
4. **Upgrading and petrochemicals:**
   - **Fluid Catalytic Cracking (FCC):** Breaks heavy VGO molecules over fluidized zeolite catalyst in a riser reactor ($\sim 510\text{--}540\ ^\circ\text{C}$) into high-octane gasoline, LPG olefins (propylene), and light cycle oil; spent catalyst circulates continuously to an air-blown **regenerator** ($\sim 700\ ^\circ\text{C}$) where burning off deposited coke supplies the endothermic cracking heat.
   - **Hydrotreating (HDS/HDN):** Reacts naphtha, kerosene, and diesel with $\text{H}_2$ over $\text{CoMo}/\text{NiMo}$ catalysts at $3\text{--}8\ \text{MPa}$ to remove sulfur (as $\text{H}_2\text{S} \to$ Claus sulfur unit) and nitrogen before reforming or blending ultra-low-sulfur diesel.
   - **Catalytic reforming:** Converts low-octane straight-run naphtha paraffins and naphthenes into high-octane **aromatics** (BTX: benzene, toluene, xylenes) and **by-product $\text{H}_2$** needed by hydrotreaters.
   - **Steam cracking and polymerization:** Cracks ethane, LPG, or naphtha with dilution steam at $800\text{--}850\ ^\circ\text{C}$ ($< 0.5\ \text{s}$ residence time) into **ethylene ($\text{C}_2\text{H}_4$)** and **propylene ($\text{C}_3\text{H}_6$)** monomers, then polymerizes them over Ziegler-Natta/metallocene catalysts into polyethylene (PE) and polypropylene (PP) pellets.

> [!tip] Quick fact
> - **Crude oil volumetric-to-mass conversion:** $1\ \text{barrel (bbl)} = 42\ \text{U.S. gal} = 0.158987\ \text{m}^3$. Using API gravity, $SG_{15.6} = \dfrac{141.5}{131.5 + {}^\circ\text{API}}$, so mass per day is $\dot m = (\text{bbl/day})(0.158987)(SG_{15.6})$ metric tons/day *(Fuels and Their Properties)*.
> - **Why VDU runs under vacuum:** Lowering pressure lowers vapor-pressure boiling temperatures (Clausius-Clapeyron), letting $360\text{--}550\ ^\circ\text{C}$ atmospheric-equivalent hydrocarbons vaporize below $390\ ^\circ\text{C}$ without coking.

### 7.2 Cryogenic Air Separation Units (ASU) for $\text{O}_2$, $\text{N}_2$, and $\text{Ar}$

> [!info] Linde double-column cryogenic ASU
> A **cryogenic Air Separation Unit (ASU)** separates air by fractional distillation near $-175\text{ to }-195\ ^\circ\text{C}$ exploiting the boiling-point differences at $1\ \text{atm}$: **$\text{N}_2$ boils at $-195.8\ ^\circ\text{C}$**, **$\text{Ar}$ at $-185.9\ ^\circ\text{C}$**, and **$\text{O}_2$ at $-183.0\ ^\circ\text{C}$**. A **high-pressure (HP) column** ($\sim 5.5\text{--}6.0\ \text{bar}$) and **low-pressure (LP) column** ($\sim 1.2\text{--}1.4\ \text{bar}$) are thermally linked through a common **reboiler-condenser**: condensing pure $\text{N}_2$ at $5.5\ \text{bar}$ ($\sim -178\ ^\circ\text{C}$) boils pure liquid $\text{O}_2$ at $1.3\ \text{bar}$ ($\sim -180\ ^\circ\text{C}$).

Dry ambient air ($78.08\ \%\ \text{N}_2$, $20.95\ \%\ \text{O}_2$, $0.93\ \%\ \text{Ar}$ by volume; $23.14\ \%\ \text{O}_2$ by mass) passes through four stages inside an insulated cold box:
1. **Main Air Compressor (MAC) and pre-purifier:** Multi-stage centrifugal compressor with intercoolers raises air to $5\text{--}6\ \text{bar}$; **molecular-sieve adsorbers** strip $\text{H}_2\text{O}$ and $\text{CO}_2$ completely so ice and dry ice cannot plug cryogenic passages.
2. **Main heat exchanger and turboexpander:** Returning cold $\text{N}_2$ and $\text{O}_2$ product streams cool incoming air in brazed aluminum plate-fin exchangers; a **cryogenic expansion turbine** expands part of the pressurized stream isentropically to supply the net refrigeration needed to overcome cold-box heat leak.
3. **Double distillation column and crude argon column:** The HP column produces pure gaseous/liquid $\text{N}_2$ overhead and oxygen-enriched liquid bottoms; the LP column finishes pure $\text{O}_2$ bottoms ($99.5\text{--}99.8\ \%$) and $\text{N}_2$ overhead, while a side **argon column** taps the mid-column argon-rich pocket ($\sim 10\ \%\ \text{Ar}$) to recover pure argon.

### 7.3 Haber-Bosch ammonia ($\text{NH}_3$) and urea synthesis

1. **Syngas generation and purification:** Natural gas ($\text{CH}_4$) reacts with steam in a primary **Steam Methane Reformer (SMR)** at $800\text{--}850\ ^\circ\text{C}$ ($\text{CH}_4 + \text{H}_2\text{O} \rightleftharpoons \text{CO} + 3\text{H}_2$), followed by an air-blown secondary reformer that supplies $\text{N}_2$ in a $3:1\ \text{H}_2:\text{N}_2$ molar ratio. **Water-Gas Shift (WGS)** reactors convert $\text{CO} + \text{H}_2\text{O} \to \text{CO}_2 + \text{H}_2$; amine/potassium carbonate scrubbing captures pure $\text{CO}_2$ (exported to the urea plant), and a **methanator** converts trace $\text{CO}/\text{CO}_2$ back to $\text{CH}_4$ so oxygenates do not poison the iron synthesis catalyst.
2. **Haber-Bosch synthesis loop:** Purified $3\text{H}_2 + \text{N}_2$ is compressed to $15\text{--}25\ \text{MPa}$ and reacted over promoted **magnetite ($\text{Fe}_3\text{O}_4$/$\text{Fe}$) catalyst** at $400\text{--}500\ ^\circ\text{C}$:

$$\text{N}_2 + 3\text{H}_2 \rightleftharpoons 2\text{NH}_3 \quad (\Delta H^\circ = -92.4\ \text{kJ/mol})$$

Because the reaction is exothermic and reduces mole count ($4 \to 2$), high pressure drives equilibrium forward while $400\text{--}500\ ^\circ\text{C}$ balances kinetics against equilibrium ($\sim 15\text{--}20\ \%$ per-pass conversion, with refrigeration condensing $\text{NH}_3$ and recycling unreacted gas).
3. **Urea synthesis:** Liquid $\text{NH}_3$ and recovered $\text{CO}_2$ react at $14\text{--}25\ \text{MPa}$ and $180\text{--}190\ ^\circ\text{C}$ to form ammonium carbamate, which dehydrates to urea ($\text{NH}_2\text{CONH}_2$, $46\ \%\ \text{N}$ fertilizer) and is solidified in **prilling towers** or **fluidized-bed granulators**.

> [!example] Worked Example 7. Atmospheric crude distillation mass flow and cryogenic ASU compressor power
> **(a) Crude distillation:** A refinery processes $50{,}000\ \text{bbl/day}$ of $34.0\ {}^\circ\text{API}$ crude oil (measured at $15.6\ ^\circ\text{C}$), yielding $40.0\ \%$ atmospheric residue by mass sent to the vacuum distillation unit. Find the total crude mass throughput ($\text{t/h}$) and atmospheric residue rate ($\text{t/h}$).
> **(b) Cryogenic ASU:** A steelworks ASU delivers $600\ \text{t/day}$ of gaseous oxygen at $99.5\ \%$ purity (by mass) with $95.0\ \%$ $\text{O}_2$ recovery from dry ambient air ($23.14\ \%$ $\text{O}_2$ by mass). The Main Air Compressor (MAC) takes air at $101.325\ \text{kPa}$ and $25\ ^\circ\text{C}$ ($R = 0.287\ \text{kJ/kg}\cdot\text{K}$) and compresses it to $580\ \text{kPa}$ in 3 stages with perfect intercooling back to $25\ ^\circ\text{C}$ ($n = 1.40$, overall compressor efficiency $\eta_c = 82.0\ \%$). Find the required dry-air feed rate ($\text{kg/s}$) and MAC shaft power ($\text{MW}$). *(API gravity from Fuels and Their Properties; multistage compressor work from Air Compressors.)*
>
> **Basis:** $1\ \text{bbl} = 0.158987\ \text{m}^3$; $\rho_{\text{water}} = 1{,}000\ \text{kg/m}^3$; $T_1 = 25 + 273.15 = 298.15\ \text{K}$.
>
> **(a) Crude gravity and atmospheric column throughput**
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + {}^\circ\text{API}} = \dfrac{141.5}{131.5 + 34.0} = 0.8550$
>
> $\rho_{\text{crude}} = 1{,}000\,(0.8550) = 855.0\ \text{kg/m}^3$
>
> $\dot V_{\text{crude}} = (50{,}000\ \text{bbl/day})(0.158987\ \text{m}^3/\text{bbl}) = 7{,}949.35\ \text{m}^3/\text{day}$
>
> $\dot m_{\text{crude}} = \dfrac{(7{,}949.35\ \text{m}^3/\text{day})(855.0\ \text{kg/m}^3)}{1{,}000\ \text{kg/t} \times 24\ \text{h/day}} = 283.19\ \text{t/h}\quad (6{,}796.6\ \text{t/day})$
>
> $\dot m_{\text{residue}} = 0.400\,(283.19\ \text{t/h}) = 113.28\ \text{t/h}$
>
> **(b) ASU air feed and 3-stage MAC shaft power**
>
> $\dot m_{\text{O}_2,\text{pure}} = (600\ \text{t/day})(0.995) = 597.0\ \text{t/day}$
>
> $\dot m_{\text{air}} = \dfrac{\dot m_{\text{O}_2,\text{pure}}}{\eta_{\text{rec}}\,w_{\text{O}_2,\text{air}}} = \dfrac{597.0\ \text{t/day}}{(0.950)(0.2314)} = 2{,}715.7\ \text{t/day} = 31.43\ \text{kg/s}$
>
> Using the $s$-stage compressor power equation with equal stage pressure ratios:
>
> $\dot W_{\text{ideal}} = \dfrac{s\,n\,\dot m_{\text{air}}\,R\,T_1}{n - 1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{s\,n}} - 1\right]$
>
> $\dot W_{\text{ideal}} = \dfrac{3(1.40)(31.43\ \text{kg/s})(0.287\ \text{kJ/kg}\cdot\text{K})(298.15\ \text{K})}{1.40 - 1}\left[\left(\dfrac{580}{101.325}\right)^{\frac{0.40}{3(1.40)}} - 1\right]$
>
> $\dot W_{\text{ideal}} = 28{,}240.3\left[(5.7242)^{0.095238} - 1\right] = 28{,}240.3\,(0.18077) = 5{,}104.9\ \text{kW}$
>
> $P_{\text{shaft}} = \dfrac{\dot W_{\text{ideal}}}{\eta_c} = \dfrac{5{,}104.9\ \text{kW}}{0.820 \times 1{,}000\ \text{kW/MW}} = 6.23\ \text{MW}\quad \left(249.0\ \dfrac{\text{kWh}}{\text{t O}_2}\right)$
>
> > [!success] Answer
> > (a) $283.19\ \text{t/h}$ crude oil and $113.28\ \text{t/h}$ atmospheric residue; (b) $31.43\ \text{kg/s}$ dry air feed and $6.23\ \text{MW}$ MAC shaft power.

---

## 8. Self-checks

> [!question]- 1. Why does a modern dry-process cement plant quench clinker rapidly on a grate cooler instead of cooling it slowly inside the kiln?
> > [!success]- Answer
> > Rapid air quenching from $\sim 1{,}350\ ^\circ\text{C}$ freezes the high-strength alite ($\text{C}_3\text{S}$) phase and prevents it from reverting into less reactive belite ($\text{C}_2\text{S}$) and free lime ($\text{CaO}$), while simultaneously preheating secondary air for the kiln burner and tertiary air for the precalciner.

> [!question]- 2. In steelmaking, why does a Basic Oxygen Furnace (BOF) need no external fuel while an Electric Arc Furnace (EAF) needs roughly $380\text{--}450\ \text{kWh/t}$ of electricity?
> > [!success]- Answer
> > A BOF charges molten hot metal ($\sim 1{,}350\ ^\circ\text{C}$) containing $\sim 4\ \%\ \text{C}$ and $0.5\text{--}1\ \%\ \text{Si}$; blowing pure $\text{O}_2$ oxidizes those dissolved impurities exothermically, supplying all the heat needed to melt $15\text{--}25\ \%$ coolant scrap and raise steel temperature to $\sim 1{,}650\ ^\circ\text{C}$. An EAF starts with cold solid scrap and DRI, so an electric arc must supply the latent heat of fusion and sensible heat.

> [!question]- 3. A sugar mill concentrates $100\ \text{t/h}$ of clear juice at $15\ ^\circ\text{Brix}$ to $60\ ^\circ\text{Brix}$ syrup in a 4-effect evaporator with steam economy $3.5$. How much water is evaporated, and how much exhaust steam enters the 1st effect?
> > [!success]- Answer
> > Dissolved solids stay constant: $\dot m_{\text{syrup}} = 100(0.15/0.60) = 25\ \text{t/h}$. Water evaporated $= 100 - 25 = 75\ \text{t/h}$. Exhaust steam $= 75 / 3.5 = 21.43\ \text{t/h}$.

> [!question]- 4. Why must weak black liquor in a Kraft pulp mill be concentrated from $15\ \%$ to above $70\ \%$ dry solids before spraying into the Tomlinson recovery boiler?
> > [!success]- Answer
> > At $15\ \%$ solids, the liquor is $85\ \%$ water and cannot sustain combustion; evaporating water in multi-effect evaporators down to $70\text{--}80\ \%$ solids raises net heating value so the lignin organics burn autogenously on the char bed while generating high-pressure steam and reducing $\text{Na}_2\text{SO}_4$ to $\text{Na}_2\text{S}$.

> [!question]- 5. Wet copra enters a rotary dryer at $60\ \%$ moisture (wet basis) and leaves at $5\ \%$ moisture (wet basis). Per $1\ \text{kg}$ of wet feed, how much water is removed? (Watch the wet-basis trap!)
> > [!success]- Answer
> > Bone-dry solids $= 1(1 - 0.60) = 0.40\ \text{kg}$. Dried product mass $= 0.40/(1 - 0.05) = 0.4211\ \text{kg}$. Water removed $= 1 - 0.4211 = 0.5789\ \text{kg} \approx 0.58\ \text{kg}$ per kg wet feed *(Capote & Mandawe, p. VI-37)*.

> [!question]- 6. Why does the Pilkington float glass process use molten tin under a $\text{N}_2/\text{H}_2$ blanket rather than molten lead or an open-air metal bath?
> > [!success]- Answer
> > Tin melts at $232\ ^\circ\text{C}$, has negligible vapor pressure even at the $1{,}050\ ^\circ\text{C}$ glass entry temperature (avoiding boiling or toxic fumes), is denser than glass ($6.5\ \text{vs.}\ 2.5\ \text{g/cm}^3$), and remains free of surface oxide dross under a reducing $\text{N}_2/\text{H}_2$ atmosphere.

> [!question]- 7. Why does crude oil distillation split into an atmospheric tower followed by a vacuum distillation tower instead of heating atmospheric residue higher at $1\ \text{atm}$?
> > [!success]- Answer
> > Above roughly $370\text{--}390\ ^\circ\text{C}$, heavy hydrocarbons thermally crack and lay down hard coke inside furnace tubes and trays. Reducing column pressure to $3\text{--}6\ \text{kPa abs}$ lowers the boiling points of vacuum gas oil fractions so they vaporize below the cracking threshold.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Calcination, Raw-to-Clinker, and Kiln Fuel Balances
- **Spot it:** Given clinker capacity ($\text{tpd}$ or $\text{t/h}$), raw-meal $\text{LOI}$ (%), specific heat consumption ($\text{kJ/kg clinker}$), and fuel $\text{LHV}$ ($\text{kJ/kg}$).
- **3-Minute Steps:**
  1. Convert $\text{tpd}$ to $\text{t/h}$ ($\div 24$) or $\text{kg/s}$ ($\div 86{,}400$).
  2. Compute raw meal via nonvolatile oxide conservation: $\dot m_{\text{raw}} = \dot m_{\text{clinker}}/(1 - \text{LOI})$.
  3. Compute fuel rate: $\dot m_{\text{fuel}} = \dot m_{\text{clinker}} \cdot \text{SEC}/\text{LHV}$.
  4. If gypsum fraction $x_g$ on finished cement is given, $\dot m_{\text{cement}} = \dot m_{\text{clinker}}/(1 - x_g)$.
- **Traps & conventions:** Do not multiply clinker by $(1 + \text{LOI})$; $\text{LOI}$ is defined on the **raw meal** mass, so divide by $(1 - \text{LOI})$.
- **Sanity check:** Raw-to-clinker ratio sits near $1.5\text{--}1.65$; dry-process coal rate sits near $105\text{--}125\ \text{kg/t clinker}$.

### Pattern 2: Brix, Black Liquor Solids, and Dryer Bone-Dry Conservation
- **Spot it:** Evaporation or drying problems with inlet and outlet percentages ($^\circ\text{Brix}$, $\%$ dry solids, or $\%$ moisture wet basis).
- **3-Minute Steps:**
  1. Identify the conserved stream (dissolved solids $B$ in sugar, dry BLS in pulp, bone-dry weight $\text{BDW} = 1 - \text{MC}_{\text{wb}}$ in dryers).
  2. Compute outlet mass flow: $\dot m_{\text{out}} = \dot m_{\text{in}}(x_{\text{in}}/x_{\text{out}})$ for solids fraction $x$, or $\dot m_{\text{out}} = \text{BDW}/(1 - \text{MC}_{\text{out}})$ for moisture fraction.
  3. Water evaporated: $\dot m_{\text{evap}} = \dot m_{\text{in}} - \dot m_{\text{out}}$.
  4. Link to steam or air: $\dot m_{\text{steam}} = \dot m_{\text{evap}}/\text{economy}$ (evaporators) or $\dot m_{\text{da}} = \dot m_{\text{evap}}/(W_3 - W_2)$ (dryers).
- **Traps & conventions:** Never subtract inlet and outlet percentages directly. Convert **regain** ($R$, dry basis) to wet basis via $\text{MC}_{\text{wb}} = R/(1 + R)$ before using $\text{BDW} = m(1 - \text{MC}_{\text{wb}})$.
- **Sanity check:** Evaporating from $15\ \%$ to $60\ \%$ solids removes three-quarters of the feed mass ($1/4$ remains).

### Pattern 3: Biomass / Recovery Boiler Steam Generation (CHP)
- **Spot it:** Bagasse, rice husk, or black liquor solids burned at boiler efficiency $\eta_b$ to raise superheated steam at given $P, T$ and feedwater temperature $T_f$.
- **3-Minute Steps:**
  1. Convert pulp $\text{ADt}$ to $\text{ODt}$ ($0.90\,\text{ADt}$) if yield is on wood; get fuel mass flow $\dot m_f$ directly from cane/pulp fraction.
  2. Look up steam enthalpy $h$ at $(P, T)$ and feedwater enthalpy $h_f \approx h_f(T_f)$.
  3. Compute steam flow: $\dot m_s = \dot m_f\,\text{HHV}\,\eta_b / (h - h_f)$.
- **Traps & conventions:** Verify whether $\text{HHV}$ is **as-fired** (bagasse at $50\ \%$ moisture, $\sim 8\text{--}10\ \text{MJ/kg}$) or **dry solids** (black liquor, $\sim 14\ \text{MJ/kg}$). Keep mass units consistent ($\text{t/h}$ on both sides works directly when $\text{HHV}$ and $\Delta h$ are both in $\text{kJ/kg}$).
- **Sanity check:** Bagasse produces $2.2\text{--}2.5\ \text{kg steam/kg bagasse}$; Kraft black liquor produces $3.2\text{--}3.6\ \text{kg steam/kg BLS}$.

### Pattern 4: Furnace / Metallurgical Stoichiometry and Air Preheat
- **Spot it:** BOF oxygen demand from $\Delta\text{C}$ and $\text{Si}$, iron ore burden from $\% \text{Fe}_2\text{O}_3$, or glass furnace fuel saving from air preheat.
- **3-Minute Steps:**
  1. Convert mass oxidized ($\text{kg}$) to $\text{kmol}$ using $M_{\text{C}} = 12.011$, $M_{\text{Si}} = 28.085$, $M_{\text{Fe}} = 55.845$.
  2. Match molar $\text{O}_2$ ratios ($0.5$ for $\text{CO}$, $1.0$ for $\text{CO}_2$ and $\text{SiO}_2$), then multiply $\text{kmol O}_2$ by $22.414\ \text{Nm}^3/\text{kmol}$ (STP) and divide by $\text{O}_2$ purity.
  3. For regenerative furnaces, compute available chamber heat $q_{\text{avail}} = \text{LHV} - m_{\text{fg}}c_{p,\text{fg}}(T_{\text{exit}} - T_{\text{amb}}) + \text{AFR}\,c_{p,\text{air}}(T_{\text{pre}} - T_{\text{amb}})$ and divide chamber load by $q_{\text{avail}}$.
- **Traps & conventions:** Distinguish $\text{Nm}^3$ ($0\ ^\circ\text{C}, 101.325\ \text{kPa}$, $22.414\ \text{m}^3/\text{kmol}$) from $\text{Sm}^3$ ($15\ ^\circ\text{C}$ or $25\ ^\circ\text{C}$). In ore burden, $\text{Fe}_2\text{O}_3$ is only $69.94\ \%\ \text{Fe}$ by mass.
- **Sanity check:** BOF $\text{O}_2$ demand sits near $48\text{--}55\ \text{Nm}^3/\text{t HM}$; regenerative preheat cuts high-temperature furnace fuel by $45\text{--}60\ \%$.

### Pattern 5: Crude API Mass Throughput and ASU Multistage Compressor Power
- **Spot it:** Crude rate in $\text{bbl/day}$ with ${}^\circ\text{API}$, or ASU oxygen tonnage requiring air mass flow and $s$-stage compressor shaft power.
- **3-Minute Steps:**
  1. Convert ${}^\circ\text{API} \to SG_{15.6} = 141.5/(131.5 + {}^\circ\text{API})$, then $\dot m = (\text{bbl/day})(0.158987)(SG_{15.6})/24\ \text{t/h}$.
  2. For ASU air feed: $\dot m_{\text{air}} = \dot m_{\text{O}_2,\text{pure}} / (\eta_{\text{rec}}\times 0.2314)$.
  3. Compute $s$-stage MAC power with $\dot W_{\text{ideal}} = \dfrac{s n \dot m R T_1}{n-1}\left[(P_2/P_1)^{(n-1)/(sn)} - 1\right]$, then divide by $\eta_c$.
- **Traps & conventions:** Use $0.2314$ (**mass** fraction of $\text{O}_2$ in dry air) with $\text{kg/s}$ or $\text{t/day}$, never $0.2095$ (which is **volume/mole** fraction). Always use Kelvin for $T_1$.
- **Sanity check:** An ASU consumes roughly $220\text{--}270\ \text{kWh/t gaseous O}_2$ in the main air compressor.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units & Notes |
|---|---|---|
| Raw-meal-to-clinker ratio | $\dfrac{m_{\text{raw}}}{m_{\text{clinker}}} = \dfrac{1}{1 - \text{LOI}}$ | $\text{LOI}$ as decimal fraction of dry raw meal |
| Cement output with gypsum | $\dot m_{\text{cement}} = \dfrac{\dot m_{\text{clinker}}}{1 - x_g}$ | $x_g =$ gypsum mass fraction in cement ($0.03\text{--}0.05$) |
| Kiln / furnace fuel rate | $\dot m_f = \dfrac{\dot m_{\text{prod}}\,\text{SEC}}{\text{LHV}}$ | $\text{SEC}$ in $\text{kJ/kg product}$, $\text{LHV}$ in $\text{kJ/kg fuel}$ |
| Iron fraction in pure $\text{Fe}_2\text{O}_3$ | $w_{\text{Fe}} = \dfrac{2(55.845)}{159.69} = 0.69945$ | Multiply by ore $\text{Fe}_2\text{O}_3$ purity for ore Fe fraction |
| Multiple-effect evaporator balance | $\dot m_{\text{in}} x_{\text{in}} = \dot m_{\text{out}} x_{\text{out}}$; $\dot m_{\text{steam}} = \dfrac{\dot m_{\text{in}} - \dot m_{\text{out}}}{E}$ | $x = {}^\circ\text{Brix}/100$ or solids mass fraction; $E =$ steam economy |
| Boiler / recovery steam rate | $\dot m_s = \dfrac{\dot m_f\,\text{HHV}\,\eta_b}{h_{\text{steam}} - h_f}$ | Consistent mass-rate units ($\text{kg/s}$ or $\text{t/h}$) |
| Pulp ADt / ODt conversion | $1\ \text{ADt} = 0.90\ \text{ODt}$ | Air-dry pulp defined at $10\ \%$ moisture ($90\ \%$ OD) |
| Moisture content & regain | $\text{MC}_{\text{wb}} = \dfrac{m_w}{\text{BDW}+m_w}$; $R = \dfrac{m_w}{\text{BDW}} = \dfrac{\text{MC}_{\text{wb}}}{1 - \text{MC}_{\text{wb}}}$ | $\text{BDW} = m_{\text{in}}(1-\text{MC}_{\text{in}}) = m_{\text{out}}(1-\text{MC}_{\text{out}})$ |
| Dryer air & coil heater load | $\dot m_{\text{da}} = \dfrac{\dot m_{\text{evap}}}{W_3 - W_2}$; $\dot Q_{\text{heater}} = \dot m_{\text{da}}(h_2 - h_1)$ | $W$ in $\text{kg/kg da}$; $h$ in $\text{kJ/kg da}$ |
| Available furnace heat (with air preheat) | $q_{\text{avail}} = \text{LHV} - m_{\text{fg}}c_{p,\text{fg}}(T_{\text{exit}}-T_{\text{amb}}) + \text{AFR}\,c_{p,\text{air}}(T_{\text{pre}}-T_{\text{amb}})$ | $\text{kJ/kg fuel}$; $m_{\text{fg}} = 1 + \text{AFR}$ |
| Crude API specific gravity & mass | $SG_{15.6} = \dfrac{141.5}{131.5 + {}^\circ\text{API}}$; $1\ \text{bbl} = 0.158987\ \text{m}^3$ | $\rho = 1{,}000\,SG$ in $\text{kg/m}^3$ |
| ASU dry-air feed rate | $\dot m_{\text{air}} = \dfrac{\dot m_{\text{O}_2,\text{pure}}}{\eta_{\text{rec}}\,(0.2314)}$ | Use $0.2314$ mass fraction ($\text{kg/s}$), $0.2095$ for $\text{Nm}^3/\text{s}$ |
| $s$-stage compressor ideal work | $\dot W_{\text{ideal}} = \dfrac{s n \dot m R T_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{sn}} - 1\right]$ | $T_1$ in K; shaft power $P_{\text{shaft}} = \dot W_{\text{ideal}}/\eta_c$ |

---

## Appendix B. Board traps

1. **Wet-basis moisture subtraction.** Subtracting $24\ \% - 14\ \% = 10\ \%$ directly on a grain dryer fails because the denominator changes as water leaves; always hold bone-dry weight ($\text{BDW}$) constant *(Capote & Mandawe, p. VI-37)*.
2. **Wet-basis moisture vs. dry-basis regain.** Regain divides water by bone-dry mass ($R = m_w/\text{BDW}$), so a material at $50\ \%\ \text{MC}_{\text{wb}}$ has a regain of $100\ \%$ *(Capote & Mandawe, p. VI-9)*.
3. **Brix subtraction in evaporators.** Concentrating juice from $14\ ^\circ\text{Brix}$ to $65\ ^\circ\text{Brix}$ does not remove $(65-14)\ \%$ of water; conserve dissolved solids ($\dot m_{\text{in}}B_{\text{in}} = \dot m_{\text{out}}B_{\text{out}}$).
4. **Raw-meal LOI base.** In cement balances, $\text{LOI}$ is a fraction of **raw meal**, not clinker, so $\dot m_{\text{raw}} = \dot m_{\text{clinker}}/(1 - \text{LOI})$.
5. **Gypsum addition base.** Gypsum percentage ($3\text{--}5\ \%$) is usually specified on **finished cement** mass, giving $\dot m_{\text{cement}} = \dot m_{\text{clinker}}/(1 - x_g)$, whereas adding $5\ \%$ gypsum *on clinker* would give $1.05\,\dot m_{\text{clinker}}$. Read the problem base carefully.
6. **ADt vs. ODt in pulp mills.** Air-dry pulp contains $10\ \%$ water ($1\ \text{ADt} = 0.90\ \text{ODt}$); wood chip yield is on **oven-dry** wood and pulp, whereas black liquor solids are often quoted per **ADt**.
7. **Bagasse HHV basis.** As-fired bagasse at $50\ \%$ moisture has $\text{HHV} \approx 8\text{--}10\ \text{MJ/kg}$, roughly half of bone-dry bagasse ($\sim 18\text{--}19\ \text{MJ/kg}$). Never apply a dry-basis HHV to wet bagasse mass *(Fuels and Their Properties)*.
8. **Volume vs. mass $\text{O}_2$ fraction in ASU.** Dry air is $20.95\ \%$ $\text{O}_2$ by volume/mole, but $23.14\ \%$ $\text{O}_2$ by mass because $M_{\text{O}_2} = 32 > M_{\text{N}_2} = 28$.
9. **Vacuum pan and VDU absolute vs. vacuum pressure.** A vacuum evaporator or VDU listed as $680\ \text{mmHg vacuum}$ (under $760\ \text{mmHg}$ atm) is at $80\ \text{mmHg abs} \approx 10.7\ \text{kPa abs}$, not $680\ \text{mmHg abs}$.
10. **Iron content of hematite vs. magnetite.** Hematite ($\text{Fe}_2\text{O}_3$) is $69.94\ \%\ \text{Fe}$ when pure, whereas magnetite ($\text{Fe}_3\text{O}_4$) is $72.36\ \%\ \text{Fe}$; ore purity must be multiplied by that stoichiometric iron fraction.
11. **HTST vs. retorting temperatures.** HTST pasteurization ($72\ ^\circ\text{C}$, $15\ \text{s}$) leaves heat-resistant spores viable and requires cold storage; commercial shelf-stable canning requires pressurized steam retorting ($121.1\ ^\circ\text{C}$).
12. **Normal ($\text{Nm}^3$) vs. Standard ($\text{Sm}^3$) gas volume.** European/metallurgical $\text{Nm}^3$ uses $0\ ^\circ\text{C},\ 101.325\ \text{kPa}$ ($V_m = 22.414\ \text{m}^3/\text{kmol}$); U.S./petroleum $\text{Sm}^3$ uses $15\ ^\circ\text{C}$ or $15.6\ ^\circ\text{C}$ ($V_m \approx 23.64\text{--}23.69\ \text{m}^3/\text{kmol}$).

---

## Appendix C. Source index

### Capote & Mandawe, Industrial Plant Engineering Reviewer (Ch. 6)
| Pages | Topic on page | Where placed in this pack |
|---|---|---|
| VI-8 | Dryer definition, batch vs. continuous, rotary/tower/hearth/centrifugal/tray/IR dryers | Section 5.1 (paddy tower & copra dryers) |
| VI-9 | Hygroscopic materials, bone-dry weight, regain vs. moisture content | Section 5.4 and Worked Example 5 |
| VI-10 | Dryer mass and heater energy balance ($\dot m_a(W_3-W_2)$, $\dot m_a(h_2-h_1)$) | Section 5.4, Worked Example 5, Appendix A |
| VI-37 | Past ME Board copra drying problem (60% to 5% moisture) | Section 8 Self-check 5 |

### Vault Sibling Sources & Reference Textbooks
| Source & Pages / Chapters | Topic | Where placed in this pack |
|---|---|---|
| Capote & Mandawe PPE Reviewer, pp. 255–256; Labra PPE, pp. 22–23; [[Fuels and Their Properties]] | Bagasse, rice husks, blast furnace gas, petroleum cuts, API gravity | Sections 2.2, 3.3, 5.1, 7.1, Worked Example 7 |
| Capote & Mandawe PPE Reviewer, pp. 419–424; [[Steam Generators (Boilers)]] | Boiler thermal efficiency and steam enthalpy rise | Sections 3.3, 4.3, Worked Examples 3 & 4 |
| [[Air Compressors]] (Capote & Mandawe Ch. 2, pp. II-1 to II-7) | Multistage air compressor work with perfect intercooling | Section 7.2 and Worked Example 7 |
| Perry's *Chemical Engineers' Handbook*, 8th ed., Sec. 23; Shreve's *CPI*, 5th ed., Ch. 10 | Cement rotary kiln, preheater/precalciner, clinker phases | Section 1 and Worked Example 1 |
| Shreve's *CPI*, 5th ed.; standard ferrous/non-ferrous metallurgy | Sintering, BF, DRI, BOF, EAF, continuous casting, Cu & Al smelting | Section 2 and Worked Example 2 |
| Hugot, *Handbook of Cane Sugar Engineering*, 3rd ed. | Cane milling, diffusion, Brix, 4-effect evaporation, refining, CHP | Section 3 and Worked Example 3 |
| Biermann, *Handbook of Pulping and Papermaking*, 2nd ed. | Kraft/sulfite/TMP pulping, Fourdrinier, Tomlinson recovery boiler | Section 4 and Worked Example 4 |
| Standard food, glass, ceramic, and petrochemical references | Rice/oil/dairy/CIP, float glass & tin bath, tunnel kiln, ADU/VDU/FCC/ASU/Haber-Bosch | Sections 5, 6, 7 and Worked Examples 5, 6, 7 |
