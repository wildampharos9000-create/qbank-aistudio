---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Gas turbine plants"
subtopic:
  - Combined cycle power plants
  - Cogeneration
concepts:
  - Combined cycle; topping and bottoming cycles; efficiency of cycles in series
  - Thermionic-steam, thermoelectric-steam, MHD-steam and nuclear (helium)-steam plants
  - Gas turbine-steam turbine combined cycle; heat recovery steam generator
  - MHD-gas turbine plant
  - Cogeneration; topping and bottoming cogeneration; utilization factor
  - Coal-based combined cycles; PFBC and IGCC
  - Binary vapor cycle; mercury-steam cycle
  - Comparison and selection of power plants
sources:
  - "Agulan, Lesson 8.0 Combined Cycle Power Plant (56 slides)"
  - "Agulan, Lesson 8.0 Combined Cycle Power Plant Problem Solving handout (10 pages, problems 1-3)"
status: unread
board-subject: PIPE
tags:
  - Gas-turbine-plants
  - Combined-cycle
  - Cogeneration
semester: 4th Year - 1st Semester
needs:
  - "[[Gas Turbine Power Plants]]"
  - "[[Steam Power Plant Layout, Circuits and Components]]"
---

# Combined Cycle Power Plants

> [!abstract] Overview
> - **The combined cycle:** why two heat engines are put in series, the topping and bottoming cycles, and the efficiency of the pair.
> - **Topping units other than the gas turbine:** thermionic, thermoelectric, MHD and helium-reactor topping of a steam plant, and the MHD-gas turbine plant.
> - **The gas turbine-steam turbine combined cycle** with its heat recovery steam generator (HRSG); the plant layout.
> - **Cogeneration:** topping and bottoming arrangements and the utilization factor.
> - **Coal-based combined cycles:** the pressurized fluidized-bed (PFBC) and integrated gasification (IGCC) plants.
> - **The binary vapor (mercury-steam) cycle.**
> - **Advantages; comparison of steam, hydro, nuclear, diesel and gas turbine plants; plant selection.**
> - **Worked examples:** all three problems of the Lesson 8.0 handout: a gas turbine-steam turbine plant, a mercury-steam binary cycle, and a steam/R-12 cogeneration binary cycle.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 8.0 Combined Cycle Power Plant* (NEUST ME 414, 56 slides; cited as Agulan L8.0) and its *Problem Solving* handout (10 pages, problems 1 to 3; cited as Agulan L8.0 PS). The gas turbine plant itself is covered in [[Gas Turbine Power Plants]], the Brayton cycle with the air table in [[Gas Power Cycles]], and the Rankine cycle, the binary vapor cycle, cogeneration and a first combined-cycle example in [[Vapor and Combined Power Cycles#9. Beyond reheat and regeneration|Section 9]]. This pack takes the plant view and works the lesson's three problems in full.

**How to read this pack.** Sections 1 to 8 are description; the list of combined-cycle types, the topping-bottoming distinction and the comparison tables carry most of the board's theory questions. Section 9 is the calculation. Every combined-cycle problem has the same structure: analyse each cycle per kilogram of its own working fluid, then link the two through the energy balance of the heat exchanger between them, which fixes the **ratio of the two mass flows**.

**Assumed background.** The Brayton cycle with the air table (Table A-17, $h$ and $P_r$) and compressor and turbine efficiencies ([[Gas Power Cycles]]); the Rankine cycle with the steam tables ([[Vapor and Combined Power Cycles]]).


---

## 1. The combined cycle power plant

Walk into a modern combined-cycle power station and you see two separate turbine halls linked by a massive insulated steel duct. In the first hall, a gas turbine burns natural gas and exhausts flue gas at 450 to 650 °C into a **heat recovery steam generator (HRSG)** packed with finned-tube banks. That waste heat boils pressurized water for the steam turbine in the second hall; without the HRSG and steam hall, all of that 500 °C energy would leave straight up the stack.

> [!info] Combined cycle
> A **combined cycle** is an assembly of heat engines that work in tandem off the same source of heat to drive electrical generators. **The exhaust of one engine is the heat source of the next**, so more useful work is extracted from the same fuel input and the overall efficiency rises. The goal is to use heat across every available temperature level and minimize energy rejection *(Agulan L8.0 PS, p. 1)*.

**Why combine cycles.** The steam temperature of a Rankine plant is limited by its tube and blade metals to about 600 °C, while the flame in a pulverized-coal furnace is at about 1300 °C and above; the heat is transferred across a large temperature difference, which is where much of the available energy is lost. Superposing a **high-temperature plant as a topping unit** on the steam plant uses that temperature range to produce work first *(Agulan L8.0, slide 4)*.

> [!info] Topping and bottoming cycles
> In a combined plant the **topping cycle** receives the heat at the highest temperature and rejects its heat to the **bottoming cycle**, which rejects to the surroundings. In the usual combined cycle the topping cycle is the gas turbine (Brayton) cycle and the bottoming cycle the steam (Rankine) cycle *(Agulan L8.0, slide 23; Agulan L8.0 PS, p. 4)*.

![[9.12-12-gt-hrsg-st-block-diagram.webp|760]]
*Gas turbine-steam turbine combined cycle: the gas turbine (topping, Brayton) exhausts into the heat recovery steam generator, which raises steam for the steam turbine (bottoming, Rankine); each turbine drives its own generator. Drawn for this pack from Agulan L8.0, slide 23.*

**Efficiency of two cycles in series.** Let the topping cycle receive heat $Q_1$ and have efficiency $e_1$, and let all its rejected heat, $(1 - e_1)Q_1$, go to a bottoming cycle of efficiency $e_2$. The total work is

$$W = e_1 Q_1 + e_2(1 - e_1)Q_1 \quad\Rightarrow\quad e_{cc} = e_1 + e_2 - e_1 e_2$$

If only a fraction $e_{HR}$ of the rejected heat is recovered (the heat recovery effectiveness of the HRSG), $e_{cc} = e_1 + e_2\,e_{HR}(1 - e_1)$. Two modest cycles make an efficient pair: a gas turbine of 35 % and a steam cycle of 33 % give $0.35 + 0.33 - (0.35)(0.33) = 56.5\ \%$ if all the exhaust heat could be used. This is the sense of the slide's remark that, by combining two or more cycles in series, a high combined efficiency can be reached even when the individual efficiencies are low *(Agulan L8.0, slide 42)*.

> [!tip] Quick fact
> $e_{cc} = e_1 + e_2 - e_1 e_2$ when all the topping cycle's rejected heat reaches the bottoming cycle. Topping = high temperature (gas turbine, mercury, MHD); bottoming = steam.

**Types of combined cycle plant** *(Agulan L8.0, slide 4; Agulan L8.0 PS, p. 1)*

| # | Combined cycle type | Topping unit | Bottoming unit |
|---|---|---|---|
| 1 | **Thermionic-steam** | Thermionic converter | Steam (Rankine) |
| 2 | **Thermoelectric-steam** | Semiconductor Seebeck generator | Steam (Rankine) |
| 3 | **MHD-steam** | Ionized-gas MHD duct | Steam (Rankine) |
| 4 | **Nuclear-steam** | Closed helium-cooled reactor Brayton cycle | Steam (Rankine) |
| 5 | **Gas turbine-steam turbine** | Open Brayton gas turbine | Steam (Rankine) via HRSG |
| 6 | **MHD-gas turbine** | Ionized-gas MHD duct | Gas turbine (Brayton) |

The combined cycle **gas turbine** plants are further listed as the gas turbine-steam turbine plant, the MHD-gas turbine plant, and the gas turbine and combined cycle **cogeneration** plant *(Agulan L8.0, slide 20)*.

---

## 2. Steam plants with direct-conversion and nuclear topping units

### 2.1 Thermionic-steam plant

A thermionic topping unit looks like a rugged vacuum diode built inside a furnace or exhaust duct: a refractory metal plate (the emitter) faces a cooled metal plate (the collector) across a narrow vacuum gap. When the emitter is heated above 1500 °C, electrons boil off its surface, cross the gap, and flow back through an external DC load. Without continuous cooling of the collector by the bottoming steam boiler, the collector overheats and back-emission drops the output voltage.

> [!info] Thermionic generator
> A metal electrode, the **emitter**, is heated until it releases electrons from its surface (thermionic emission). The electrons cross a small **vacuum gap** to a cooled electrode, the **collector**, and return to the emitter through an external load to deliver electrical power. The thermionic generator converts heat **directly into electricity** with no moving parts *(Agulan L8.0, slide 5; Agulan L8.0 PS, p. 1)*.

In the thermionic-steam plant the collector's rejected heat raises steam for a conventional Rankine cycle. The slides also show the thermionic generator heated by the exhaust of an MHD generator (about 1900 °C), with high-temperature emitters of tungsten or rhenium *(Agulan L8.0, slides 5 to 8)*.

![[9.12-01-thermionic-steam-plant.webp|560]]
*Thermionic-steam plant: the thermionic converter (red box) takes heat $\dot Q_{in}$ from the source and rejects $\dot Q_{rej}$ to the boiler of the steam cycle. Agulan L8.0, slide 6.*

### 2.2 Thermoelectric-steam plant

A thermoelectric module is a solid-state sandwich of alternating p-type and n-type semiconductor pellets soldered between a hot ceramic plate and a cooled heat sink. Because there are no turbines, valves, or seals, it fails mainly through solder fatigue under thermal cycling or overheating of the semiconductor junctions.

> [!info] Thermoelectric generator
> A thermocouple made of **p-type and n-type semiconductor** elements. Heat is supplied at the hot junction and removed at the cold junction; the temperature difference produces a voltage, the **Seebeck effect**, the same effect that makes two dissimilar wires with junctions at different temperatures a thermocouple *(Agulan L8.0, slide 9; Agulan L8.0 PS, p. 2)*.

![[9.12-13-thermoelectric-steam-plant.webp|540]]
*Thermoelectric-steam combined cycle: heat enters the hot junction of the p-n semiconductor couple to generate DC power by the Seebeck effect, while heat rejected at the cold shoes feeds the bottoming steam generator. Drawn for this pack from Agulan L8.0, slide 9.*

For large outputs the thermoelectric elements can be built into the fuel elements of a nuclear reactor, with the reactor coolant then raising steam; the waste heat of gas turbines and diesel engines can also drive thermoelectric generation *(Agulan L8.0, slide 9)*. Thermoelectric conversion efficiencies are low (a few per cent to about 10 %), so its use is where reliability and the absence of moving parts matter more than efficiency, as in spacecraft and remote instruments.

### 2.3 MHD-steam plant

In an MHD-steam plant, combustion gas seeded with potassium or cesium carbonate is heated to about 3000 °C and blasted through a water-cooled rectangular duct surrounded by powerful electromagnets. As the electrically conducting plasma cuts the magnetic field, opposite charges deflect to electrodes on the duct walls, producing DC power with no rotating blades; once the gas cools below about 2000 °C, ionization drops sharply and the remaining heat passes into a conventional HRSG.

> [!info] MHD-steam plant
> A **magnetohydrodynamic (MHD) generator** as topping unit, with a steam plant as bottoming unit, in an open or a closed cycle *(Agulan L8.0, slide 12; Agulan L8.0 PS, p. 2)*. The MHD generator is treated in [[Non-conventional and Nuclear Power Plants]].

The ionized gas enters the MHD duct at about 3000 °C. Expanding it all the way to ambient temperature would in principle allow a very high efficiency (the Carnot efficiency between 3000 °C and ambient is about 91 %), but the electrical conductivity of the gas falls off steeply as it cools, and the MHD generator can use only the first part of the temperature fall. Its exhaust, still at about 2000 °C, raises steam for the turbine *(Agulan L8.0, slide 12)*.

![[9.12-02-mhd-steam-plant.webp|560]]
*MHD-steam plant burning coal: combustor with seed, MHD duct and magnets, HRSG and air preheater (APH), steam turbine, seed recovery and stack; inverter converts the MHD's DC to AC. Agulan L8.0, slide 13.*

> [!tip] Quick fact
> MHD and thermionic generators produce **DC** and need inverters; they have no moving parts.

### 2.4 Nuclear-steam combined plant

This plant pairs a closed high-temperature gas loop with a closed steam loop inside a containment structure. Pressurized helium circulates through the graphite-moderated core of a high-temperature gas-cooled reactor (HTGR), expands through a helium turbine, preheats itself in a recuperator, and then boils feedwater in a steam generator; shaft-seal helium leakage and high-temperature alloy creep set the practical limits.

> [!info] Nuclear (helium)-steam combined plant
> A **closed helium gas turbine cycle** heated by a **high-temperature gas-cooled reactor (HTGR)** as topping cycle, and a Rankine steam cycle as bottoming cycle. Helium is compressed, preheated in a regenerator, heated in the reactor, and expanded in the helium turbine; the exhaust passes through the regenerator and then heats the feedwater of the steam cycle, whose steam is superheated by supplementary heat *(Agulan L8.0, slides 16 to 17; Agulan L8.0 PS, pp. 3 to 4)*.

Both cycles are closed; the overall efficiency depends on those of the topping and bottoming cycles.[^htgr]

![[9.12-03-nuclear-helium-steam-plant.webp|380]]
*Nuclear-steam combined plant: helium compressor, regenerator, nuclear reactor and helium turbine (top); feed heater, boiler, steam turbine and condenser (bottom). Agulan L8.0, slide 19.*

### 2.5 MHD-gas turbine plant

Here an MHD duct sits upstream of a gas turbine rather than a steam boiler. Hot gas leaving the MHD duct at roughly 2000 °C passes through a high-temperature heat exchanger to heat compressed air before it enters the gas turbine. Both stages therefore operate as high-temperature Brayton-family toppers.

> [!info] MHD-gas turbine plant
> An MHD plant and a gas turbine plant in series: the heat rejected by the MHD plant heats the air of the gas turbine plant (in a heat exchanger, or in the combustion chamber) *(Agulan L8.0, slide 26; Agulan L8.0 PS, p. 5)*. The slides quote an overall efficiency of 70 to 72 %.[^mhd-gt]

![[9.12-05-mhd-gas-turbine-plant.webp|380]]
*Closed-cycle MHD plant combined with a closed-cycle gas turbine plant: the heat exchanger passes the MHD cycle's rejected heat to the gas turbine cycle. Agulan L8.0, slide 29.*

---

## 3. The gas turbine-steam turbine combined cycle

A commercial GT-ST plant couples a heavy-duty gas turbine (compressor, annular combustor, and turbine on a single steel shaft) to an HRSG housing stacked finned-tube economizer, evaporator, and superheater bundles, which in turn feed a steam turbine and condenser. If the stack gas cools below its acid dew point, sulfuric acid condenses and corrodes the cold-end economizer tubes; if the gas turbine ramps too fast without drum-level control, thermal shock stresses the thick-walled steam drum.

> [!info] Gas turbine-steam turbine (GT-ST) combined cycle
> A simple gas turbine plant and a steam plant **connected in series**: the topping cycle is the **Brayton cycle** and the bottoming cycle the **Rankine cycle**. The heat of the gas turbine exhaust is recovered in a **heat recovery boiler (heat recovery steam generator, HRSG)**, and the steam it raises drives the steam turbine. **Two generators** are used, one driven by the gas turbine and one by the steam turbine *(Agulan L8.0, slide 23; Agulan L8.0 PS, p. 4)*.
>
> Because the gas turbine's exhaust heat is used instead of rejected, the overall heat rejection falls and the efficiency rises; the slides give about 45 %.[^ccgt-eff]

![[9.12-04-gas-turbine-steam-turbine-plant.webp|560]]
*Gas turbine-steam turbine combined cycle: gas turbine cycle (compressor, combustion chamber, gas turbine, GT generator) above, exhaust through the heat recovery steam generator, steam turbine cycle (steam turbine, ST generator, condenser) below. Agulan L8.0, slide 22.*

The gas turbine exhaust, at roughly 450 to 650 °C, is at just the temperature at which a steam cycle wants its heat, and it still contains about 12 to 15 % oxygen, so it can also support **supplementary firing** of fuel in the HRSG when more steam is needed. Modern plants use HRSGs with two or three pressure levels so the steam can take up heat closer to the falling gas temperature.

![[9.12-10-gt-st-plant-layout.webp|560]]
*Layout of a GT-ST combined cycle plant: air compressor and gas turbine with its generator, the HRSG (high-, medium- and low-pressure steam), the steam turbine with its generator, the air-cooled condenser and the chimney. Agulan L8.0, slide 48.*

> [!tip] Quick fact
> A GT-ST plant has two generators, single-shaft units excepted.

---

## 4. Cogeneration

Walk through an industrial sugar mill, paper plant, or refinery powerhouse and you see insulated steam headers branching directly off the turbine casing or HRSG drum toward process reboilers, evaporators, and absorption chillers, with condensate return lines feeding back to a mixing tank. Generating electricity alone wastes latent condensation heat to the river or cooling tower; tapping steam at the pressure the process needs captures that latent heat before it leaves the plant.

> [!info] Cogeneration plant
> A plant that produces **both electrical energy and useful heat** from the same fuel *(Agulan L8.0, slide 30; Agulan L8.0 PS, p. 5)*. By cogeneration about **33 %** of the fuel energy is converted to electricity and **53 %** captured as useful heat; the remaining **14 %** goes as waste heat *(Agulan L8.0, slide 30)*. The steam is raised in a **heat recovery steam generator (HRSG)**. Cogeneration is used for **process heating, absorption cooling and space heating** *(Agulan L8.0 PS, p. 5)*.

![[9.12-06-cogeneration-plant-hrsg.webp|480]]
*Gas turbine cogeneration plant: compressor, combustion chamber and turbine; the exhaust (4) raises process steam in the HRSG. Agulan L8.0, slide 32.*

> [!info] Topping and bottoming cogeneration
> - **Topping cycle:** fuel is burned to raise high-temperature steam, which first generates **electricity** in a turbine; the heat rejected by the turbine is then used for the manufacturing process. Electrical energy is produced first. Because process steam is usually needed at low temperature, the **topping cycle is the commoner arrangement**.
> - **Bottoming cycle:** fuel is burned to produce steam (or heat) for the **manufacturing process** first; the heat rejected from the process is then used to generate power. Heat energy is produced first.
>
> *(Agulan L8.0, slide 46; Agulan L8.0 PS, p. 7)*[^topping-slide]

> [!info] Utilization factor
> The measure of a cogeneration plant is the fraction of the fuel energy put to use, as work or as process heat:
>
> Formula: $\varepsilon_u = \dfrac{W_{net} + Q_p}{Q_{in}}$
>
> Example: the cogeneration plant of Worked Example 3 gives $(4036.7 + 5799.2)/14{,}846.8 = 66.2\ \%$.
>
> The utilization factor counts a kilowatt of heat the same as a kilowatt of work, so it is not a thermal efficiency; see [[Vapor and Combined Power Cycles#9.2 Cogeneration|Section 9.2]].

The simultaneous production of electricity and useful heat is taken up again, with its economics, in [[Power Plant Economics]].

> [!tip] Quick fact
> - Topping cogeneration: electricity first, process heat second. Bottoming: process heat first.
> - Utilization factor is not a thermal efficiency; it counts heat and work alike.

---

## 5. Coal-based combined cycle plants

Coal cannot be burned directly in a gas turbine; its ash would erode and foul the blades. Two routes let coal feed a combined cycle *(Agulan L8.0, slide 34; Agulan L8.0 PS, p. 6)*.

> [!info] PFBC combined cycle
> The **pressurized fluidized-bed combustor (PFBC)** combines a fluidized-bed combustion boiler with a gas turbine. The gas turbine's compressor supplies the combustion air at high pressure; the combustion gas, after being cleaned in cyclones, drives the gas turbine; and steam raised simultaneously in tube bundles immersed in the bed drives the steam turbine *(Agulan L8.0, slide 36; Agulan L8.0 PS, p. 6)*. Limestone fed with the coal captures the sulfur in the bed.

![[9.12-07-pfbc-combined-cycle.webp|560]]
*PFBC combined cycle: coal and limestone to the pressurized fluidized-bed boiler, gas clean-up and gas turbine, steam turbines and condenser. Agulan L8.0, slide 38.*

> [!info] IGCC plant
> In the **integrated gasification combined cycle (IGCC)** the coal (or petroleum residue, or biomass) is converted into a **synthesis gas (syngas)** in a gasifier, which also raises steam. The hot syngas is cleaned of most of its sulfur, mercury and particulate matter, and its carbon dioxide can be captured and stored. The clean fuel gas then fires a gas turbine, and the exhaust heat raises more steam, which joins the gasifier's steam in the steam turbine *(Agulan L8.0, slide 39; Agulan L8.0 PS, p. 6)*.

![[9.12-08-igcc-plant.webp|560]]
*IGCC plant: gasifier (coal, limestone, oxygen and steam in; slag out), gas cooling, desulfurization, gas turbine, HRSG and steam turbine. Agulan L8.0, slide 41.*

> [!tip] Quick fact
> Coal in a combined cycle needs gasification (IGCC) or pressurized fluidized-bed combustion (PFBC); raw coal cannot fire a gas turbine.

---

## 6. The binary vapor cycle

A mercury-steam binary plant places a compact mercury boiler inside the furnace above the steam economizer and superheater, connected to a small mercury turbine perched directly atop a combined mercury-condenser/water-boiler shell-and-tube vessel. Liquid mercury boils at 515 °C at modest pressure, drives the mercury turbine, and condenses on the outside of water tubes to boil steam; the hardware failed commercially because mercury is toxic, expensive, and tends to de-wet steel boiler tubes unless treated.

> [!info] Binary vapor cycle
> A cycle with **two working fluids**, one for the high-temperature range and one for the low. In the **mercury-steam** cycle, mercury vapor expands in the mercury turbine and then condenses in a heat exchanger that is the **boiler of the steam cycle**, turning the feedwater into steam; the steam is superheated by the hot flue gases and expands in the steam turbine *(Agulan L8.0, slide 42; Agulan L8.0 PS, p. 7)*.

![[9.12-09-mercury-steam-binary-cycle.webp|600]]
*Mercury-steam binary cycle: flow diagram (left), with the mercury boiler in the furnace, mercury turbine, mercury condenser-steam boiler, and the steam superheater and economizer; T–s diagram (right), with $m$ kg of mercury per kilogram of steam. Agulan L8.0, slides 43 and 44.*

**Why mercury.** Water is a poor fluid at the top of the temperature range: its critical temperature is only 374 °C, and at 550 °C it needs very high pressures to receive heat at a high temperature. Mercury boils at 515 °C under only 10 bar, so the heat can be added at a high mean temperature at a modest pressure. Mercury is a poor fluid at the bottom of the range: at condenser temperatures its vapor pressure is so low that the specific volume becomes enormous. Each fluid is used where it is good; the mercury condenser at about 280 °C boils the water. Mercury is toxic and expensive and does not wet steel, which is why the few mercury-steam plants built in the first half of the twentieth century were not followed up *(Agulan L8.0, slides 42 to 47)*. The slides also show a **sodium-mercury-steam tertiary cycle**, which adds a third fluid above the mercury *(Agulan L8.0, slide 45)*.

> [!tip] Quick fact
> In the mercury-steam cycle the mercury supplies only the **latent heat** of the water; economizer and superheater heat come from the fuel.

---

## 7. Advantages of combined cycles

Because roughly two-thirds of a GT-ST plant's output comes from the gas turbine (which rejects heat directly to the atmosphere without a condenser), a combined-cycle station needs only about one-third as much condenser cooling water per megawatt as an all-steam plant of the same rating. Its aero-style gas-turbine core can also synchronize to the grid within minutes while the HRSG and steam turbine warm up behind it.

![[9.12-14-combined-cycle-efficiency-advantage.webp|560]]
*Thermal efficiency and condenser cooling-water demand: combined-cycle GT-ST plants reach 55 to 63 % LHV efficiency while cutting condenser water demand per MW by roughly two-thirds compared with conventional steam plants.*

The lesson lists eight operational and economic advantages *(Agulan L8.0, slide 50; Agulan L8.0 PS, p. 7)*:

1. **Low environmental effect:** natural-gas firing and high efficiency cut $	ext{CO}_2$, $	ext{SO}_x$, and particulate emissions per kWh.
2. **Small cooling-water requirement:** the gas turbine produces roughly two-thirds of the net power and needs no condenser.
3. **Low investment cost per kilowatt** compared with coal-fired or nuclear steam stations of equal capacity.
4. **Higher efficiency than an open-cycle gas turbine:** recovering exhaust heat in the HRSG lifts efficiency from ~35 % to 55–63 %.
5. **Less smoke than an ordinary steam plant** due to clean-burning gaseous or distillate fuels and high excess air.
6. **Simplicity of operation** with automated startup and fewer solid-fuel handling auxiliaries.
7. **High operating flexibility:** the gas turbine starts rapidly for peaking or load-following while the steam bottoming cycle follows.
8. **High ratio of power output to fuel** (low specific fuel consumption and low plant heat rate).

> [!tip] Quick fact
> In a typical GT-ST combined cycle, the gas turbine supplies roughly **two-thirds** of the net power and the steam turbine roughly **one-third**, cutting condenser cooling-water demand per MW by about two-thirds compared with a conventional steam plant.

---

## 8. Comparison and selection of power plants

The handout compares the plant types in pairs *(Agulan L8.0, slides 51 to 53; Agulan L8.0 PS, pp. 8 to 9)*. The tables are reproduced with the statements corrected where noted.

**Steam power plant versus hydroelectric power plant**

| No. | Steam power plant | Hydroelectric power plant |
|---|---|---|
| 1 | Lower initial cost | Higher initial cost |
| 2 | Located near the load centre | Far from the load centre |
| 3 | Lower transmission losses | Higher transmission losses |
| 4 | Production does not depend on nature | Depends on rainfall and river flow |
| 5 | Shorter construction time | Long construction time |
| 6 | Higher generation cost | Lower generation cost |
| 7 | More air pollution | No air pollution |
| 8 | Fuel transportation is difficult | No fuel transportation |
| 9 | Shorter plant life | Longer plant life |
| 10 | Lower overall efficiency | Higher overall efficiency |
| 11 | Not suited to peak load | Suited to peak load |

**Steam power plant versus nuclear power plant**

| No. | Steam power plant | Nuclear power plant |
|---|---|---|
| 1 | Not suitable where water and coal are not available | No such constraint on fuel supply |
| 2 | Large fuel storage space required | Little fuel storage space (spent-fuel storage is required) |
| 3 | Many workmen required | Fewer workmen |
| 4 | Lower capital cost | Higher capital cost |
| 5 | No radioactive materials | Radioactive wastes |
| 6 | Large space requirement | Smaller space requirement |
| 7 | Affected by weather (fuel supply, coal handling) | Not affected by weather |
| 8 | Requires a large quantity of cooling water | Requires as much or more cooling water per MW[^nuc-water] |
| 9 | Large quantity of fuel | Small quantity of fuel |
| 10 | Lower maintenance cost | Higher maintenance cost |
| 11 | Higher operating (fuel) cost | Lower operating cost |
| 12 | Efficiency about 33 to 45 % in modern plants | Efficiency about 32 to 36 %[^nuc-eff] |

**Diesel power plant versus gas turbine power plant**

| No. | Diesel power plant | Gas turbine power plant |
|---|---|---|
| 1 | Efficiency about 25 to 35 % (larger engines above 40 %) | Simple-cycle efficiency about 20 to 42 % |
| 2 | Needs a particular fuel quality | Can use fuels of different qualities |
| 3 | Higher work output per unit of air | Lower work output per unit of air |
| 4 | No special metals required | High temperatures require special alloys |
| 5 | Lower plant cost | Higher plant cost |
| 6 | Limited plant capacity | Larger capacities than diesel plants |
| 7 | Not suited to continuous overloads | Can carry overloads |
| 8 | Higher lubrication cost | Lower lubrication cost |
| 9 | No ash handling | No ash handling (gas and liquid fuels)[^gt-ash] |
| 10 | Shorter plant life | Longer plant life |

![[9.12-15-plant-comparison-selection.webp|560]]
*Typical overall/thermal efficiency ranges and primary dispatch duty across conventional and combined-cycle power plants.*

**Selection of a power plant.** The factors to be considered *(Agulan L8.0, slide 54; Agulan L8.0 PS, p. 9)*: the load requirement; availability of fuel and water; fuel storage facilities; transportation; availability of land; environmental conditions; efficiency; capacity; distance from the load centre; plant life; the time available for power production; cost of fuel; nature of the losses; labor requirements; and noise and vibration.

> [!tip] Quick fact
> **Load-duty rule of thumb:** steam and nuclear plants serve **base load** (high capital cost, slow startup, low fuel cost); simple gas turbines, diesels, and storage hydro serve **peak load** (fast startup); combined-cycle GT-ST plants serve **base or intermediate load** at the highest thermal efficiency (55 to 63 %).

---

## 9. Combined cycle calculations

### 9.1 The method

1. **Analyse each cycle per unit mass of its own fluid:** the gas cycle per kilogram of air, the steam cycle per kilogram of steam, the mercury cycle per kilogram of mercury.
2. **Link the cycles through the heat exchanger between them.** No work is done and, for an insulated exchanger, no heat is lost, so the heat given up by one fluid equals the heat taken up by the other:
$$\dot m_{top}\,(h_{in} - h_{out})_{top} = \dot m_{bottom}\,(h_{out} - h_{in})_{bottom}$$
This fixes the **ratio of the two mass flows**.
3. **Scale to the plant** with whatever is given: a net power, a heat input or one of the mass flows.
4. **The combined efficiency** is the total net work over the heat supplied from outside, which is the heat added to the topping cycle plus any heat added to the bottoming cycle directly (economizer, superheater, supplementary firing).

**GT-ST combined cycle** (states 1 to 5 of the air, A to D of the steam):

$$\dot m_a (h_4 - h_5) = \dot m_s (h_A - h_D), \qquad \frac{\dot m_s}{\dot m_a} = \frac{h_4 - h_5}{h_A - h_D}$$

$$\dot W_{net} = \dot m_a\left[(h_3 - h_4) - (h_2 - h_1)\right] + \dot m_s\left[(h_A - h_B) - (h_D - h_C)\right], \qquad e_{cc} = \frac{\dot W_{net}}{\dot m_a (h_3 - h_2)}$$

**Mercury-steam binary cycle** (mercury states a to d, per kilogram of steam): the mercury condensing from b to c boils the water at the steam boiler pressure,

$$m\,(h_b - h_c) = h_{fg,\text{steam}} \quad\Rightarrow\quad m = \frac{h_{fg}}{h_b - h_c}\ \text{kg Hg per kg steam}$$

and the fuel supplies the mercury boiler, the steam economizer and the steam superheater.

![[9.12-11-gt-st-combined-cycle-ts-worked-example.webp|560]]
*The gas turbine cycle 1-2-3-4-5 and the steam cycle A-B-C-D of Worked Example 1 on one T–s chart, both per kilogram of steam: the air's entropy is multiplied by the 6.47 kg of air that accompany each kilogram of steam, and shifted so that state 5 lines up with state D (the zero of entropy is arbitrary for each fluid). The steam cycle takes all its heat from the gas cooling from state 4 to state 5. Computed with CoolProp (air) and IAPWS-IF97 (steam).*

> [!tip] Quick fact
> - The HRSG energy balance fixes only the **mass-flow ratio** $\dot m_s/\dot m_a$; a separate plant rating (such as total $\dot W_{net}$ or one given flow) is required to solve for each individual flow.
> - Heat supplied is only the heat from outside (combustor or furnace); heat passed from topping to bottoming cycle is not added again.

### 9.2 Worked examples

> [!example] Worked Example 1. Gas turbine-steam turbine combined cycle (Sample Problem 1)
> A combined gas turbine-steam turbine power plant has a net power output of 45 MW. Air enters the compressor of the gas turbine at 100 kPa, 300 K and is compressed to 1200 kPa; the isentropic efficiency of the compressor is 84 %. The condition at the inlet to the gas turbine is 1200 kPa, 1400 K. The air expands through the gas turbine, which has an isentropic efficiency of 88 %, to 100 kPa. It then passes through the interconnecting heat exchanger and is finally discharged at 400 K. Steam enters the steam turbine at 8 MPa, 400 °C and expands to the condenser pressure of 8 kPa. Water enters the pump as saturated liquid at 8 kPa. The steam turbine and pump have isentropic efficiencies of 90 % and 80 %. Determine the mass flow rates of the air and the steam, each in kg/s, and the net power developed by the gas turbine and by the steam turbine, each in MW *(Agulan L8.0 PS, p. 10)*.
>
> **Basis.** Air as an ideal gas with variable specific heats (Table A-17); the fuel mass is neglected; steam from IAPWS-IF97 at the Çengel table grid; no pressure losses; the heat exchanger is insulated.
>
> **Gas cycle**
>
> **State 1.** $T_1 = 300\ \text{K}$: $h_1 = 300.19\ \text{kJ/kg}$, $P_{r1} = 1.3860$
>
> **State 2s.** $P_{r2} = r_p P_{r1} = (12)(1.3860) = 16.632$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 600 | 607.02 | 16.28 |
> | **603.5** | **610.65** | **16.632** |
> | 610 | 617.53 | 17.30 |
>
> $f = \dfrac{16.632 - 16.28}{17.30 - 16.28} = 0.3451$; $\quad h_{2s} = 607.02 + (0.3451)(10.51) = 610.65\ \text{kJ/kg}$
>
> **Compressor work**
>
> $w_C = \dfrac{h_{2s} - h_1}{e_C} = \dfrac{610.65 - 300.19}{0.84} = \dfrac{310.46}{0.84} = 369.60\ \text{kJ/kg}$; $\quad h_2 = 300.19 + 369.60 = 669.79\ \text{kJ/kg}$
>
> **State 3.** $T_3 = 1400\ \text{K}$: $h_3 = 1515.42\ \text{kJ/kg}$, $P_{r3} = 450.5$
>
> **State 4s.** $P_{r4} = \dfrac{P_{r3}}{r_p} = \dfrac{450.5}{12} = 37.542$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 750 | 767.29 | 37.35 |
> | **751.0** | **768.38** | **37.542** |
> | 760 | 778.18 | 39.27 |
>
> $f = \dfrac{37.542 - 37.35}{39.27 - 37.35} = 0.1000$; $\quad h_{4s} = 767.29 + (0.1000)(10.89) = 768.38\ \text{kJ/kg}$
>
> **Turbine work**
>
> $w_T = e_T(h_3 - h_{4s}) = (0.88)(1515.42 - 768.38) = (0.88)(747.04) = 657.40\ \text{kJ/kg}$; $\quad h_4 = 1515.42 - 657.40 = 858.02\ \text{kJ/kg}$
>
> **State 5.** $T_5 = 400\ \text{K}$: $h_5 = 400.98\ \text{kJ/kg}$
>
> $w_{net,gas} = w_T - w_C = 657.40 - 369.60 = 287.80\ \text{kJ/kg of air}$
>
> **Steam cycle**
>
> **State A (8 MPa, 400 °C).** $h_A = 3139.31\ \text{kJ/kg}$, $s_A = 6.3657\ \text{kJ/kg·K}$
>
> **State B (8 kPa).** The saturation table has rows at 7.5 and 10 kPa:
>
> | P (kPa) | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ | $v_f$ (m³/kg) |
> |---|---|---|---|---|---|
> | 7.5 | 168.76 | 2405.30 | 0.5763 | 7.6739 | 0.001008 |
> | **8** | **173.37** | **2402.65** | **0.5909** | **7.6391** | **0.001008** |
> | 10 | 191.81 | 2392.07 | 0.6492 | 7.4997 | 0.001010 |
>
> $f = \dfrac{8 - 7.5}{10 - 7.5} = 0.2$
>
> $x_{Bs} = \dfrac{s_A - s_f}{s_{fg}} = \dfrac{6.3657 - 0.5909}{7.6391} = \dfrac{5.7748}{7.6391} = 0.75595$
>
> $h_{Bs} = 173.37 + (0.75595)(2402.65) = 1989.66\ \text{kJ/kg}$
>
> $w_{ST} = e_{ST}(h_A - h_{Bs}) = (0.90)(3139.31 - 1989.66) = (0.90)(1149.65) = 1034.68\ \text{kJ/kg}$
>
> **State C** (saturated liquid, 8 kPa): $h_C = 173.37\ \text{kJ/kg}$
>
> **Pump work and state D**
>
> $w_P = \dfrac{v_f(P_D - P_C)}{e_P} = \dfrac{(0.001008)(8000 - 8)}{0.80} = \dfrac{8.056}{0.80} = 10.07\ \text{kJ/kg}$; $\quad h_D = 173.37 + 10.07 = 183.44\ \text{kJ/kg}$
>
> $w_{net,steam} = 1034.68 - 10.07 = 1024.61\ \text{kJ/kg of steam}$
>
> **Heat exchanger: ratio of mass flows**
>
> $\dfrac{\dot m_s}{\dot m_a} = \dfrac{h_4 - h_5}{h_A - h_D} = \dfrac{858.02 - 400.98}{3139.31 - 183.44} = \dfrac{457.04}{2955.87} = 0.15462$
>
> **Mass flows from the net power**
>
> $\dot W_{net} = \dot m_a\left[w_{net,gas} + \dfrac{\dot m_s}{\dot m_a}\,w_{net,steam}\right]$
>
> $45{,}000 = \dot m_a\left[287.80 + (0.15462)(1024.61)\right] = \dot m_a(287.80 + 158.426) = \dot m_a(446.226)$
>
> $\dot m_a = \dfrac{45{,}000}{446.226} = 100.846\ \text{kg/s}$; $\quad \dot m_s = (0.15462)(100.846) = 15.593\ \text{kg/s}$
>
> **Net power of each cycle**
>
> $\dot W_{gas} = (100.846)(287.80) = 29{,}023\ \text{kW}$
>
> $\dot W_{steam} = (15.593)(1024.61) = 15{,}977\ \text{kW}$
>
> > [!success] Answer
> > $\dot m_a = 100.85\ \text{kg/s}$; $\dot m_s = 15.59\ \text{kg/s}$; gas turbine net power $= 29.02$ MW; steam turbine net power $= 15.98$ MW.
>
> The heat supplied is $\dot m_a(h_3 - h_2) = (100.846)(1515.42 - 669.79) = 85{,}278$ kW, so the combined efficiency is $45{,}000/85{,}278 = 52.8\ \%$. The gas turbine alone would give $29{,}023/85{,}278 = 34.0\ \%$; the steam cycle adds 18.7 percentage points without burning any more fuel.
>
> **Cold-air standard.** If the air is instead taken with constant $c_p = 1.005$ kJ/kg·K and $k = 1.4$ (as some instructors do when the problem gives no table), $T_2 = 669.26$ K, $T_4 = 773.72$ K, and the answers become $\dot m_a = 115.84$ kg/s, $\dot m_s = 14.72$ kg/s, $W_{gas} = 29.92$ MW, $W_{steam} = 15.08$ MW, $e_{cc} = 52.9\ \%$. The air flow differs by 15 %, so state the basis on the paper. The lesson's Problem Solving handout gives no answer key for this problem.

> [!example] Worked Example 2. Mercury-steam binary cycle (Sample Problem 2)
> A mercury cycle is superposed on a steam cycle operating between the boiler outlet condition of 40 bar, 400 °C and a condenser temperature of 40 °C. The heat released by mercury condensing at 0.2 bar is used to impart the latent heat of vaporization to the water in the steam cycle. Mercury enters the mercury turbine as saturated vapor at 10 bar. Compute (a) the kg of mercury circulated per kg of water, and (b) the efficiency of the combined cycle *(Agulan L8.0 PS, p. 10)*. Mercury properties given:
>
> | P (bar) | T (°C) | $h_f$ | $h_g$ | $s_f$ | $s_g$ | $v_f$ (m³/kg) | $v_g$ (m³/kg) |
> |---|---|---|---|---|---|---|---|
> | 10.0 | 515.5 | 72.23 | 363.0 | 0.1478 | 0.5167 | $80.9\times10^{-6}$ | 0.0333 |
> | 0.2 | 277.3 | 38.35 | 336.55 | 0.0967 | 0.6385 | $77.4\times10^{-6}$ | 1.163 |
>
> **Basis.** Both turbines and pumps ideal; mercury states a (turbine inlet), b (turbine exit), c (condenser exit), d (pump exit); steam states 1 (turbine inlet), 2 (turbine exit), 3 (condenser exit), 4 (pump exit). The feedwater is heated to saturation in the economizer and the steam superheated by the flue gas; only the evaporation is done by the mercury.
>
> **Mercury cycle**
>
> $h_a = 363.0\ \text{kJ/kg}$, $s_a = 0.5167\ \text{kJ/kg·K}$
>
> $x_b = \dfrac{s_a - s_f}{s_g - s_f} = \dfrac{0.5167 - 0.0967}{0.6385 - 0.0967} = \dfrac{0.4200}{0.5418} = 0.7752$
>
> $h_b = 38.35 + (0.7752)(336.55 - 38.35) = 38.35 + (0.7752)(298.20) = 269.51\ \text{kJ/kg}$
>
> $h_c = 38.35\ \text{kJ/kg}$; $\quad w_{P,Hg} = v_f\,\Delta P = (77.4\times10^{-6})(1000 - 20) = 0.076\ \text{kJ/kg}$; $\quad h_d = 38.43\ \text{kJ/kg}$
>
> **Steam cycle**
>
> $h_1 = 3214.37\ \text{kJ/kg}$, $s_1 = 6.7712\ \text{kJ/kg·K}$ (4 MPa, 400 °C)
>
> At 40 °C ($P_{sat} = 7.384$ kPa): $h_f = 167.54$, $h_{fg} = 2406.0\ \text{kJ/kg}$, $s_f = 0.5724$, $s_{fg} = 7.6832\ \text{kJ/kg·K}$, $v_f = 0.001008\ \text{m}^3/\text{kg}$
>
> $x_2 = \dfrac{6.7712 - 0.5724}{7.6832} = \dfrac{6.1988}{7.6832} = 0.8068$
>
> $h_2 = 167.54 + (0.8068)(2406.0) = 2108.70\ \text{kJ/kg}$
>
> $w_{P,w} = v_f\,\Delta P = (0.001008)(4000 - 7.38) = 4.02\ \text{kJ/kg}$; $\quad h_4 = 167.54 + 4.02 = 171.56\ \text{kJ/kg}$
>
> At 4 MPa: $h_f = 1087.43$, $h_{fg} = 1713.47$, $h_g = 2800.90\ \text{kJ/kg}$
>
> **(a) Mercury per kilogram of water**
>
> $m = \dfrac{h_{fg,\,40\ \text{bar}}}{h_b - h_c} = \dfrac{1713.47}{269.51 - 38.35} = \dfrac{1713.47}{231.16} = 7.412\ \text{kg Hg/kg H}_2\text{O}$
>
> **(b) Combined efficiency, per kilogram of water**
>
> Heat supplied:
>
> $q_{Hg\ boiler} = m(h_a - h_d) = (7.4124)(363.0 - 38.43) = (7.4124)(324.57) = 2405.9\ \text{kJ}$
>
> $q_{econ} = h_{f,\,40\ \text{bar}} - h_4 = 1087.43 - 171.56 = 915.9\ \text{kJ}$
>
> $q_{SH} = h_1 - h_g = 3214.37 - 2800.90 = 413.5\ \text{kJ}$
>
> $q_{in} = 2405.9 + 915.9 + 413.5 = 3735.3\ \text{kJ}$
>
> Net work:
>
> $w_{T,Hg} = m(h_a - h_b) = (7.412)(363.0 - 269.51) = (7.412)(93.49) = 692.9\ \text{kJ}$
>
> $w_{T,steam} = h_1 - h_2 = 3214.37 - 2108.70 = 1105.7\ \text{kJ}$
>
> $w_{pumps} = (7.412)(0.076) + 4.02 = 4.58\ \text{kJ}$
>
> $w_{net} = 692.9 + 1105.7 - 4.58 = 1794.0\ \text{kJ}$
>
> $e_{cc} = \dfrac{w_{net}}{q_{in}} = \dfrac{1794.0}{3735.3} = 0.4803$
>
> > [!success] Answer
> > (a) $m = 7.41$ kg of mercury per kg of water; (b) $e_{cc} = 48.0\ \%$.
>
> The steam cycle alone, between the same limits, has an efficiency of $(1105.7 - 4.02)/(3214.37 - 171.56) = 36.2\ \%$, and the mercury cycle alone $(93.49 - 0.076)/(363.0 - 38.43) = 28.8\ \%$; together they reach 48.0 %. The mercury does the evaporation, the part of the steam cycle that would otherwise take in heat at only 250 °C.

> [!example] Worked Example 3. Cogeneration binary cycle with steam and R-12 (Sample Problem 3)
> In a cogeneration binary cycle, superheated steam enters the turbine with a mass flow rate of 5 kg/s at 40 bar, 440 °C and expands isentropically to 1.5 bar. Half of the flow is extracted at 1.5 bar and used for industrial process heating. The remaining steam passes through a heat exchanger that is the boiler of a refrigerant-12 cycle and the condenser of the steam cycle. The condensate leaves the heat exchanger as saturated liquid at 1 bar, where it is combined with the return flow from the industrial process at 60 °C and 1 bar, before being pumped isentropically to the steam generator. The R-12 cycle is an ideal Rankine cycle, with refrigerant entering the turbine at 16 bar, 100 °C and saturated liquid leaving the condenser at 9 bar. Determine (a) the rate of heat transfer in the steam generator, (b) the net power output of the binary cycle, (c) the rate of heat transfer to the industrial process *(Agulan L8.0 PS, p. 10)*.
>
> **Basis.** Steam from IAPWS-IF97 at the Çengel grid; the process return is compressed liquid, taken as $h_f$ at 60 °C; R-12 properties from CoolProp at the ASHRAE reference state (saturated liquid at −40 °C), with which printed R-12 tables agree to about 1 kJ/kg.[^r12]
>
> **Steam state 1 (4 MPa, 440 °C)**
>
> | T (°C) | h (kJ/kg) | s (kJ/kg·K) |
> |---|---|---|
> | 400 | 3214.37 | 6.7712 |
> | **440** | **3307.67** | **6.9049** |
> | 450 | 3330.99 | 6.9383 |
>
> $f = \dfrac{440 - 400}{450 - 400} = 0.8$; $\quad h_1 = 3214.37 + 0.8(116.62) = 3307.67\ \text{kJ/kg}$; $\quad s_1 = 6.7712 + 0.8(0.1671) = 6.9049\ \text{kJ/kg·K}$
>
> **Steam state 2 (1.5 bar, $s_2 = s_1$).** 150 kPa row: $T_{sat} = 111.35\ ^\circ$C, $h_f = 467.08$, $h_{fg} = 2226.03\ \text{kJ/kg}$, $s_f = 1.4335$, $s_{fg} = 5.7894\ \text{kJ/kg·K}$
>
> $x_2 = \dfrac{6.9049 - 1.4335}{5.7894} = \dfrac{5.4714}{5.7894} = 0.94507$
>
> $h_2 = 467.08 + (0.94507)(2226.03) = 2570.83\ \text{kJ/kg}$
>
> **Liquid states.** Condensate from the heat exchanger, saturated liquid at 1 bar: $h_3 = 417.44\ \text{kJ/kg}$. Process return at 60 °C: $h_p = 251.15\ \text{kJ/kg}$.
>
> **(c) Process heat**
>
> $\dot Q_p = \dot m_p(h_2 - h_p) = (2.5)(2570.83 - 251.15) = (2.5)(2319.68) = 5799.2\ \text{kW}$
>
> **Heat to the R-12 cycle**
>
> $\dot Q_{HX} = (2.5)(h_2 - h_3) = (2.5)(2570.83 - 417.44) = (2.5)(2153.39) = 5383.5\ \text{kW}$
>
> **Mixing and pumping**
>
> $h_{mix} = \dfrac{(2.5)(417.44) + (2.5)(251.15)}{5} = 334.30\ \text{kJ/kg}$ (about 79.8 °C, $v = 0.001029\ \text{m}^3/\text{kg}$)
>
> $w_P = v(P_4 - P_{mix}) = (0.001029)(4000 - 100) = 4.01\ \text{kJ/kg}$; $\quad h_4 = 334.30 + 4.01 = 338.31\ \text{kJ/kg}$
>
> **(a) Steam generator**
>
> $\dot Q_{SG} = \dot m(h_1 - h_4) = (5)(3307.67 - 338.31) = (5)(2969.36) = 14{,}846.8\ \text{kW}$
>
> **Steam turbine and pump**
>
> $\dot W_{T} = (5)(3307.67 - 2570.83) = (5)(736.84) = 3684.2\ \text{kW}$; $\quad \dot W_P = (5)(4.01) = 20.1\ \text{kW}$
>
> **R-12 cycle** (states R1 turbine inlet, R2 turbine exit, R3 condenser exit, R4 pump exit)
>
> $h_{R1} = 242.37\ \text{kJ/kg}$, $s_{R1} = 0.7684\ \text{kJ/kg·K}$ (16 bar, 100 °C)
>
> $h_{R2} = 230.11\ \text{kJ/kg}$ (9 bar, $s = 0.7684$; superheated vapor at 73.3 °C)
>
> $h_{R3} = 72.74\ \text{kJ/kg}$, $v_{R3} = 0.000791\ \text{m}^3/\text{kg}$ (saturated liquid, 9 bar, 37.4 °C)
>
> $w_{P,R} = v_{R3}(P_{R4} - P_{R3}) = (0.000791)(1600 - 900) = 0.554\ \text{kJ/kg}$; $\quad h_{R4} = 73.29\ \text{kJ/kg}$
>
> $\dot m_R = \dfrac{\dot Q_{HX}}{h_{R1} - h_{R4}} = \dfrac{5383.5}{242.37 - 73.29} = \dfrac{5383.5}{169.08} = 31.84\ \text{kg/s}$
>
> $\dot W_{net,R} = \dot m_R\left[(h_{R1} - h_{R2}) - (h_{R4} - h_{R3})\right] = (31.84)(12.256 - 0.554) = (31.84)(11.702) = 372.6\ \text{kW}$
>
> **(b) Net power of the binary cycle**
>
> $\dot W_{net} = 3684.2 - 20.1 + 372.6 = 4036.7\ \text{kW}$
>
> > [!success] Answer
> > (a) $\dot Q_{SG} = 14.85$ MW; (b) $\dot W_{net} = 4.04$ MW; (c) $\dot Q_p = 5.80$ MW.
>
> The utilization factor is $(4036.7 + 5799.2)/14{,}846.8 = 66.2\ \%$. The R-12 cycle operates between 100 °C and 37 °C and converts only $372.6/5383.5 = 6.9\ \%$ of the heat it receives; its value is that it turns into work some of the heat the steam cycle would otherwise reject at 100 °C.

---

## 10. Self-checks

> [!question]- 1. A gas turbine of 34 % efficiency exhausts to an HRSG that recovers 75 % of the exhaust heat, for a steam cycle of 35 %. What is the combined efficiency, and what would it be if all the exhaust heat were recovered?
> > [!success]- Answer
> > $e_{cc} = 0.34 + (0.35)(0.75)(0.66) = 0.34 + 0.173 = 51.3\ \%$. With full recovery, $0.34 + 0.35 - (0.34)(0.35) = 57.1\ \%$.

> [!question]- 2. Why is the gas turbine the topping cycle and the steam cycle the bottoming cycle, and not the other way round?
> > [!success]- Answer
> > The gas turbine receives its heat at 1300 to 1600 °C, far above any steam temperature, and rejects it at 450 to 650 °C, just the temperature range in which a steam cycle takes in heat. The steam cycle rejects heat at 30 to 50 °C, which no gas turbine could use. Each cycle works in the temperature range it suits.

> [!question]- 3. In Worked Example 1, why is the air discharged from the heat exchanger at 400 K rather than cooled to near 300 K to recover all its heat?
> > [!success]- Answer
> > The water enters the HRSG at about 183 kJ/kg (about 42 °C) but has to be heated to its boiling point at 8 MPa (295 °C) and evaporated there. The gas must stay hotter than the water at every point along the exchanger, particularly at the pinch point where evaporation begins; and cooling the gas below its acid dew point corrodes the exchanger. Those pinch-point and corrosion limits set the minimum stack temperature.

> [!question]- 4. Distinguish topping and bottoming cogeneration, and say which is commoner and why.
> > [!success]- Answer
> > Topping: fuel raises high-temperature steam that first generates electricity; the turbine's exhaust or extraction steam serves the process. Bottoming: the fuel serves a high-temperature process first (a furnace or kiln), and the waste heat of the process raises steam for power. Topping is commoner, because most process heat is needed at low temperature, below what a turbine needs at its inlet.

> [!question]- 5. What makes mercury a good fluid for the top of a binary cycle and a bad one for the bottom?
> > [!success]- Answer
> > Mercury boils at 515 °C under only 10 bar, so it takes in heat at a high temperature without high pressure; water would need very high pressures and would still be limited by its critical point, 374 °C. At condenser temperatures, mercury's vapor pressure is so low that its specific volume becomes enormous, and would require impractically large turbines and condensers, so water is used for the low-temperature range.

> [!question]- 6. What is the difference between a PFBC plant and an IGCC plant?
> > [!success]- Answer
> > The PFBC burns the coal itself, under pressure in a fluidized bed; the cleaned combustion gas drives the gas turbine and steam is raised in tubes in the bed. The IGCC first gasifies the coal into syngas and cleans it before burning it in a gas turbine combustor, while raising steam from both the gasifier and the turbine exhaust.

> [!question]- 7. In Worked Example 1, what fraction of the plant's output comes from the steam turbine, and what is the ratio of air flow to steam flow?
> > [!success]- Answer
> > $15.98/45 = 35.5\ \%$ of the output; $\dot m_a/\dot m_s = 1/0.15462 = 6.47$ kg of air per kg of steam. The steam cycle does about a third of the work of a typical combined cycle.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Series-cycle combined efficiency
**Spot it.** Given individual efficiencies $e_1$ (topping) and $e_2$ (bottoming), sometimes with a heat-recovery effectiveness $e_{HR}$; the problem asks for overall combined efficiency $e_{cc}$.

**3-Minute Steps.**
  1. If all topping exhaust heat enters the bottoming cycle, compute $e_{cc} = e_1 + e_2 - e_1 e_2$.
  2. If only a fraction $e_{HR}$ of the exhaust heat is recovered, compute $e_{cc} = e_1 + e_2\,e_{HR}(1 - e_1)$.
  3. For three cycles in series with full heat recovery, use $e_{cc} = 1 - (1 - e_1)(1 - e_2)(1 - e_3)$.
**Traps & conventions.** Never add $e_1 + e_2$ without subtracting $e_1 e_2$; that double-counts heat already converted to work in the topping unit.

**Sanity check.** $e_{cc}$ must be strictly greater than $\max(e_1, e_2)$ and strictly less than $e_1 + e_2$ (typically 48 to 63 % for GT-ST).

### Pattern 2: Coupled GT-ST plant sizing (HRSG link)
**Spot it.** Given gas-turbine pressures and temperatures ($T_1, r_p, T_3, T_5$), steam-turbine conditions ($P_A, T_A, P_C$), component efficiencies ($e_C, e_T, e_{ST}, e_P$), and total plant net power $\dot W_{net}$; the problem asks for $\dot m_a$, $\dot m_s$, $\dot W_{GT}$, $\dot W_{ST}$, or $e_{cc}$.

**3-Minute Steps.**
  1. Solve the gas cycle per kg of air ($w_C, w_T, w_{net,gas}, h_4, h_5$) using Table A-17 ($P_r$) or cold-air standard ($c_p, k$) as specified.
  2. Solve the steam cycle per kg of steam ($w_{ST}, w_P, w_{net,steam}, h_A, h_D$) using steam tables.
  3. Apply the HRSG energy balance: $\dot m_s/\dot m_a = (h_4 - h_5)/(h_A - h_D)$.
  4. Solve $\dot m_a = \dot W_{net}/[w_{net,gas} + (\dot m_s/\dot m_a)\,w_{net,steam}]$, then $\dot m_s = (\dot m_s/\dot m_a)\dot m_a$, and $e_{cc} = \dot W_{net}/[\dot m_a(h_3 - h_2)]$.
**Traps & conventions.** Compressor efficiency **divides** ideal work ($w_C = w_{Cs}/e_C$); turbine efficiency **multiplies** ideal work ($w_T = e_T w_{Ts}$). Check whether the problem specifies Table A-17 or cold-air standard ($c_p = 1.005$ kJ/kg·K, $k = 1.4$).

**Sanity check.** $\dot m_a / \dot m_s$ is typically 5 to 9 kg air per kg steam, and $\dot W_{GT}$ is roughly 60 to 70 % of total $\dot W_{net}$.

### Pattern 3: Binary vapor (mercury-steam) cycle
**Spot it.** Given mercury boiler and condenser saturation pressures and steam boiler and condenser conditions; the problem asks for kg of mercury per kg of steam ($m$) and combined efficiency.

**3-Minute Steps.**
  1. Solve mercury turbine exit $h_b$ and pump exit $h_d$ per kg of Hg.
  2. Solve steam turbine exit $h_2$ and pump exit $h_4$ per kg of $\text{H}_2\text{O}$, and read $h_f, h_{fg}, h_g$ at the steam boiler pressure.
  3. Link at the mercury condenser / steam evaporator: $m = h_{fg,\text{steam}}/(h_b - h_c)$.
  4. Sum all external heat inputs per kg of steam: $q_{in} = m(h_a - h_d) + (h_f - h_4) + (h_1 - h_g)$.
  5. Compute $w_{net} = m(h_a - h_b) + (h_1 - h_2) - w_{\text{pumps}}$ and $e_{cc} = w_{net}/q_{in}$.
**Traps & conventions.** Do **not** forget the economizer heat $(h_f - h_4)$ and superheater heat $(h_1 - h_g)$ in $q_{in}$; mercury supplies only the latent heat $h_{fg}$ of the steam.

**Sanity check.** $m$ typically lands between 6 and 12 kg Hg per kg steam.

### Pattern 4: Cogeneration & utilization factor
**Spot it.** Given boiler/turbine flow $\dot m$, extraction fraction or flow $\dot m_p$ to process heating, process return state $h_p$, and an optional bottoming cycle; the problem asks for $\dot Q_p$, $\dot W_{net}$, and utilization factor $\varepsilon_u$.

**3-Minute Steps.**
  1. Compute process heat $\dot Q_p = \dot m_p(h_{\text{ext}} - h_p)$.
  2. Mix the returning condensate streams adiabatically before the feed pump: $h_{\text{mix}} = \sum \dot m_i h_i / \sum \dot m_i$.
  3. Compute boiler heat input $\dot Q_{in} = \dot m(h_1 - h_4)$ and net power $\dot W_{net}$.
  4. Compute $\varepsilon_u = (\dot W_{net} + \dot Q_p)/\dot Q_{in}$.
**Traps & conventions.** Use the mixed enthalpy $h_{\text{mix}}$ plus pump work to find the boiler inlet $h_4$ rather than the condenser enthalpy alone.

**Sanity check.** $\varepsilon_u$ is higher than thermal efficiency alone (typically 60 to 85 %), and must stay below 100 %.

---

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Two cycles in series, all heat passed on | $e_{cc} = e_1 + e_2 - e_1 e_2$ |
| With heat recovery effectiveness $e_{HR}$ | $e_{cc} = e_1 + e_2\,e_{HR}(1 - e_1)$ |
| HRSG energy balance | $\dot m_a(h_4 - h_5) = \dot m_s(h_A - h_D)$ |
| Mass ratio | $\dot m_s/\dot m_a = (h_4 - h_5)/(h_A - h_D)$ |
| Gas cycle net work | $w_{net} = (h_3 - h_4) - (h_2 - h_1)$ per kg air |
| Compressor with efficiency | $h_2 = h_1 + (h_{2s} - h_1)/e_C$ |
| Turbine with efficiency | $h_4 = h_3 - e_T(h_3 - h_{4s})$ |
| Isentropic, variable $c_p$ | $P_{r2}/P_{r1} = P_2/P_1$ |
| Pump with efficiency | $w_P = v_f\,\Delta P/e_P$ |
| Combined efficiency | $e_{cc} = \dot W_{net}/\dot Q_{in}$ (heat from outside only) |
| Mercury per kg of steam | $m = h_{fg,steam}/(h_b - h_c)_{Hg}$ |
| Utilization factor | $\varepsilon_u = (W_{net} + Q_p)/Q_{in}$ |

### From the Lessons 7 and 8 formula sheet

Folded in from the old *Geothermal and Combined Cycle - Formula Sheet* (2026-11-25). One formula per line, `*` is multiplication, state numbers belong to their own subsection, and items marked **(related)** are not in the Lesson 7 or 8 handouts but come up in board problems. Mallare's conventions (Deck 7). Steam-table basics and device efficiencies are in Appendix A of [[Geothermal Power Plants]].

### A.1 Gas turbine (Brayton cycle)

**States**

| State | Where |
|---|---|
| 1 | Compressor inlet |
| 2 | Compressor exit (ideal 2s) |
| 3 | Gas-turbine inlet (combustor exit) |
| 4 | Gas-turbine exit (ideal 4s) |
| 5 | Gas leaving the HRSG (combined cycle only) |
| x | Air leaving the regenerator (regenerative cycle only) |

**Pressure ratio**

$r_p = P_2 / P_1$

$P_3 = P_2$ and $P_4 = P_1$ (no pressure losses)

**Air table (variable specific heats)**

$P_{r2s} = r_p * P_{r1}$

$P_{r4s} = P_{r3} / r_p$

$h_2 = h_1 + (h_{2s} - h_1) / e_C$

$h_4 = h_3 - e_T * (h_3 - h_{4s})$

$w_C = h_2 - h_1$

$w_T = h_3 - h_4$

$w_{net,gas} = w_T - w_C$

$q_{in} = h_3 - h_2$

**Cold-air standard (only when $c_p$ and $k$ are given)**

$T_{2s} = T_1 * r_p^{(k-1)/k}$

$T_{4s} = T_3 / r_p^{(k-1)/k}$

$T_2 = T_1 + (T_{2s} - T_1) / e_C$

$T_4 = T_3 - e_T * (T_3 - T_{4s})$

$w_C = c_p * (T_2 - T_1)$

$w_T = c_p * (T_3 - T_4)$

$q_{in} = c_p * (T_3 - T_2)$

**Cycle performance**

$e_{gas} = w_{net,gas} / q_{in}$

$e_{Brayton,ideal} = 1 - 1 / r_p^{(k-1)/k}$

$r_{bw} = w_C / w_T$

$W_{GT} = \dot m_a * w_{net,gas}$

$Q_{in} = \dot m_a * q_{in}$

**Fuel (related)**

$Q_{in} = \dot m_f * HV$

$\dot m_{gas} = \dot m_a + \dot m_f$

$A/F = \dot m_a / \dot m_f$

**Regenerator (related)**

$\varepsilon_{reg} = (h_x - h_2) / (h_4 - h_2)$

$q_{in} = h_3 - h_x$

**Maximum net work, cold-air ideal (related)**

$r_{p,opt} = (T_3 / T_1)^{k / [2 * (k-1)]}$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $P_1$ … $P_4$ | Pressure at gas states 1 to 4 | kPa |
| $r_p$ | Compressor pressure ratio | – |
| $P_{r1}$, $P_{r3}$, $P_{r2s}$, $P_{r4s}$ | Relative pressure of air at that state (air table, Table A-17) | – |
| $h_1$ … $h_5$, $h_{2s}$, $h_{4s}$, $h_x$ | Air enthalpy at gas states (air table) | kJ/kg |
| $T_1$ … $T_4$, $T_{2s}$, $T_{4s}$ | Absolute air temperature at gas states | K |
| $c_p$ | Specific heat of air at constant pressure | kJ/kg·K |
| $k$ | Specific heat ratio of air | – |
| $e_C$ | Compressor isentropic efficiency | – |
| $e_T$ | Gas-turbine isentropic efficiency | – |
| $w_C$ | Compressor work per kg of air | kJ/kg |
| $w_T$ | Gas-turbine work per kg of air | kJ/kg |
| $w_{net,gas}$ | Net gas-cycle work per kg of air | kJ/kg |
| $q_{in}$ | Heat added per kg of air | kJ/kg |
| $e_{gas}$ | Gas-cycle thermal efficiency | – |
| $e_{Brayton,ideal}$ | Ideal (cold-air) Brayton efficiency | – |
| $r_{bw}$ | Back work ratio | – |
| $\dot m_a$ | Air mass flow | kg/s |
| $W_{GT}$ | Net gas-turbine power | kW |
| $Q_{in}$ | Heat added in the combustor | kW |
| $\dot m_f$ | Fuel mass flow | kg/s |
| $HV$ | Heating value of the fuel | kJ/kg |
| $\dot m_{gas}$ | Mass flow of combustion gas | kg/s |
| $A/F$ | Air-fuel ratio | kg air/kg fuel |
| $\varepsilon_{reg}$ | Regenerator effectiveness | – |
| $r_{p,opt}$ | Pressure ratio for maximum net work | – |

### A.2 Steam turbine (Rankine cycle)

**States**

| State | Where |
|---|---|
| A | Steam-turbine inlet (boiler or HRSG exit) |
| B | Steam-turbine exit (ideal Bs) |
| C | Condenser exit, saturated liquid (pump inlet) |
| D | Pump exit (boiler or HRSG inlet) |

**Turbine**

$x_{Bs} = (s_A - s_{f,B}) / s_{fg,B}$

$h_{Bs} = h_{f,B} + x_{Bs} * h_{fg,B}$

$w_{ST} = e_{ST} * (h_A - h_{Bs})$

$h_B = h_A - w_{ST}$

**Pump**

$h_C = h_f$ at the condenser pressure

$w_P = v_{f,C} * (P_D - P_C) / e_P$

$h_D = h_C + w_P$

**Cycle**

$w_{net,steam} = w_{ST} - w_P$

$q_{in,steam} = h_A - h_D$

$q_{out,steam} = h_B - h_C$

$e_{steam} = w_{net,steam} / q_{in,steam}$

$W_{ST} = \dot m_s * w_{net,steam}$

**Reheat (related)**

$q_{in,steam} = (h_A - h_D) + (h_F - h_E)$

$w_{ST} = (h_A - h_E) + (h_F - h_B)$

**Open feedwater heater (related)**

$y = (h_{fw,out} - h_{fw,in}) / (h_{ext} - h_{fw,in})$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $h_A$ … $h_D$, $h_{Bs}$ | Steam enthalpy at steam states | kJ/kg |
| $s_A$ | Steam-turbine inlet entropy | kJ/kg·K |
| $h_{f,B}$, $h_{fg,B}$, $s_{f,B}$, $s_{fg,B}$ | Saturation values at the condenser pressure | kJ/kg, kJ/kg·K |
| $x_{Bs}$ | Quality at the end of isentropic expansion | – |
| $e_{ST}$ | Steam-turbine isentropic efficiency | – |
| $e_P$ | Pump isentropic efficiency | – |
| $w_{ST}$ | Steam-turbine work per kg of steam | kJ/kg |
| $w_P$ | Pump work per kg of steam | kJ/kg |
| $v_{f,C}$ | Specific volume of the condensate at the pump inlet | m³/kg |
| $P_C$, $P_D$ | Pump inlet and outlet pressures | kPa |
| $w_{net,steam}$ | Net steam-cycle work per kg of steam | kJ/kg |
| $q_{in,steam}$ | Heat added per kg of steam | kJ/kg |
| $q_{out,steam}$ | Heat rejected per kg of steam | kJ/kg |
| $e_{steam}$ | Steam-cycle thermal efficiency | – |
| $\dot m_s$ | Steam mass flow | kg/s |
| $W_{ST}$ | Net steam-cycle power | kW |
| $h_E$ | High-pressure turbine exit, reheater inlet | kJ/kg |
| $h_F$ | Reheater exit, low-pressure turbine inlet | kJ/kg |
| $y$ | Fraction of steam extracted to the feedwater heater | kg/kg steam |
| $h_{ext}$ | Enthalpy of the extracted steam | kJ/kg |
| $h_{fw,in}$, $h_{fw,out}$ | Feedwater enthalpy entering and leaving the heater | kJ/kg |

### A.3 Combined cycle: linking the two cycles

Uses the gas states of Section 6 and the steam states of Section 7.

**HRSG energy balance (the link)**

$\dot m_a * (h_4 - h_5) = \dot m_s * (h_A - h_D)$

$\dot m_s / \dot m_a = (h_4 - h_5) / (h_A - h_D)$

$\dot m_s / \dot m_a = c_p * (T_4 - T_5) / (h_A - h_D)$ (cold-air standard)

**Net power and flows**

$W_{net} = \dot m_a * w_{net,gas} + \dot m_s * w_{net,steam}$

$W_{net} = \dot m_a * [w_{net,gas} + (\dot m_s / \dot m_a) * w_{net,steam}]$

$\dot m_a = W_{net} / [w_{net,gas} + (\dot m_s / \dot m_a) * w_{net,steam}]$

**Combined efficiency** (heat from outside only)

$Q_{in} = \dot m_a * (h_3 - h_2)$

$e_{cc} = W_{net} / Q_{in}$

**Cycles in series**

$e_{cc} = e_1 + e_2 - e_1 * e_2$ (all rejected heat passed on)

$e_{cc} = e_1 + e_2 * e_{HR} * (1 - e_1)$ (only a fraction recovered)

$e_{cc} = 1 - (1 - e_1) * (1 - e_2) * (1 - e_3)$ (three cycles, all heat passed on)

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $h_4$, $h_5$ | Gas enthalpy entering and leaving the HRSG | kJ/kg |
| $T_4$, $T_5$ | Gas temperature entering and leaving the HRSG | K |
| $h_A$, $h_D$ | Steam enthalpy leaving and entering the HRSG | kJ/kg |
| $\dot m_a$, $\dot m_s$ | Air and steam mass flows | kg/s |
| $W_{net}$ | Total net power of the plant | kW |
| $Q_{in}$ | Heat added from outside (combustor) | kW |
| $e_{cc}$ | Combined-cycle efficiency | – |
| $e_1$, $e_2$, $e_3$ | Efficiencies of the first (topping), second, and third cycles | – |
| $e_{HR}$ | Fraction of the topping cycle's rejected heat that is recovered | – |

### A.4 Binary vapor (mercury-steam) cycle

**Mercury states**

| State | Where |
|---|---|
| a | Mercury-turbine inlet (saturated vapor) |
| b | Mercury-turbine exit (ideal bs) |
| c | Mercury condenser exit, saturated liquid |
| d | Mercury pump exit |

Steam states 1 to 4 of this section: 1 steam-turbine inlet, 2 steam-turbine exit, 3 condenser exit, 4 pump exit.

**Mercury cycle**

$x_{bs} = (s_a - s_{f,b}) / (s_{g,b} - s_{f,b})$

$h_{bs} = h_{f,b} + x_{bs} * (h_{g,b} - h_{f,b})$

$h_b = h_a - e_{T,Hg} * (h_a - h_{bs})$

$h_c = h_f$ at the mercury condenser pressure

$w_{P,Hg} = v_{f,c} * (P_d - P_c)$

$h_d = h_c + w_{P,Hg}$

**Link: mercury condenser = water evaporator**

$m * (h_b - h_c) = h_{fg,steam}$

$m = h_{fg,steam} / (h_b - h_c)$

**Heat supplied per kg of water**

$q_{Hg} = m * (h_a - h_d)$

$q_{econ} = h_{f,steam} - h_4$

$q_{SH} = h_1 - h_{g,steam}$

$q_{in} = q_{Hg} + q_{econ} + q_{SH}$

**Work per kg of water**

$w_{T,Hg} = m * (h_a - h_b)$

$w_{T,steam} = h_1 - h_2$

$w_{pumps} = m * w_{P,Hg} + (h_4 - h_3)$

$w_{net} = w_{T,Hg} + w_{T,steam} - w_{pumps}$

$e_{cc} = w_{net} / q_{in}$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $h_a$, $h_b$, $h_{bs}$, $h_c$, $h_d$ | Mercury enthalpy at mercury states | kJ/kg |
| $s_a$ | Mercury-turbine inlet entropy | kJ/kg·K |
| $h_{f,b}$, $h_{g,b}$, $s_{f,b}$, $s_{g,b}$ | Mercury saturation values at the condensing pressure | kJ/kg, kJ/kg·K |
| $x_{bs}$ | Mercury quality after isentropic expansion | – |
| $e_{T,Hg}$ | Mercury-turbine efficiency (1 if ideal) | – |
| $v_{f,c}$ | Specific volume of liquid mercury at the pump inlet | m³/kg |
| $P_c$, $P_d$ | Mercury pump inlet and outlet pressures | kPa |
| $w_{P,Hg}$ | Mercury pump work per kg of mercury | kJ/kg |
| $m$ | Mass of mercury circulated per kg of water | kg/kg |
| $h_{fg,steam}$, $h_{f,steam}$, $h_{g,steam}$ | Water saturation values at the steam boiler pressure | kJ/kg |
| $h_1$ … $h_4$ | Steam enthalpy at this section's steam states | kJ/kg |
| $q_{Hg}$ | Heat to the mercury boiler, per kg of water | kJ |
| $q_{econ}$ | Economizer heat (feedwater to saturated liquid), per kg of water | kJ |
| $q_{SH}$ | Superheater heat, per kg of water | kJ |
| $q_{in}$ | Total heat supplied, per kg of water | kJ |
| $w_{T,Hg}$, $w_{T,steam}$ | Mercury and steam turbine work, per kg of water | kJ |
| $w_{pumps}$ | Total pump work, per kg of water | kJ |
| $w_{net}$ | Net work, per kg of water | kJ |
| $e_{cc}$ | Combined efficiency | – |

### A.5 Cogeneration

**Process heat**

$Q_p = \dot m_p * (h_{ext} - h_{ret})$

**Mixing of return streams** (adiabatic mixing chamber)

$h_{mix} = (\dot m_1 * h_{m1} + \dot m_2 * h_{m2}) / (\dot m_1 + \dot m_2)$

**Turbine with extraction (ideal)**

$W_T = \dot m * (h_{in} - h_{ext}) + (\dot m - \dot m_p) * (h_{ext} - h_{exh})$

**Plant figures**

$Q_{in} = \dot m * (h_{in} - h_{fw})$

$\varepsilon_u = (W_{net} + Q_p) / Q_{in}$

$PHR = W_{net} / Q_p$ (power-to-heat ratio, related)

**Steam-to-refrigerant (R-12) binary link (Lesson 8, Problem 3)**

$Q_{HX} = \dot m_{HX} * (h_{ext} - h_{HX,out})$

$\dot m_R = Q_{HX} / (h_{R1} - h_{R4})$

$W_{net,R} = \dot m_R * [(h_{R1} - h_{R2}) - (h_{R4} - h_{R3})]$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $Q_p$ | Heat delivered to the process | kW |
| $\dot m_p$ | Steam flow extracted to the process | kg/s |
| $h_{ext}$ | Enthalpy of the extracted steam | kJ/kg |
| $h_{ret}$ | Enthalpy of the process return (condensate) | kJ/kg |
| $\dot m_1$, $\dot m_2$ | Mass flows of the two streams entering the mixing chamber | kg/s |
| $h_{m1}$, $h_{m2}$ | Enthalpies of those two streams | kJ/kg |
| $h_{mix}$ | Enthalpy of the mixed stream | kJ/kg |
| $\dot m$ | Total steam flow through the turbine inlet | kg/s |
| $h_{in}$ | Turbine-inlet enthalpy | kJ/kg |
| $h_{exh}$ | Turbine-exhaust enthalpy | kJ/kg |
| $h_{fw}$ | Feedwater enthalpy entering the steam generator | kJ/kg |
| $W_T$ | Turbine power | kW |
| $W_{net}$ | Net power (turbines minus pumps) | kW |
| $Q_{in}$ | Heat added in the steam generator | kW |
| $\varepsilon_u$ | Utilization factor | – |
| $PHR$ | Power-to-heat ratio | – |
| $Q_{HX}$ | Heat passed from steam to the refrigerant | kW |
| $\dot m_{HX}$ | Steam flow condensing in that heat exchanger | kg/s |
| $h_{HX,out}$ | Steam-side exit enthalpy of that heat exchanger | kJ/kg |
| $\dot m_R$ | Refrigerant mass flow | kg/s |
| $h_{R1}$ … $h_{R4}$ | Refrigerant enthalpy: turbine inlet, turbine exit, condenser exit, pump exit | kJ/kg |
| $W_{net,R}$ | Net power of the refrigerant cycle | kW |

### A.6 Plant numbers to remember

| Item | Value |
|---|---|
| Steam temperature limit (why topping cycles exist) | about 600 °C |
| Furnace temperature | about 1300 °C |
| GT-ST combined plant efficiency (lesson) | about 45 % |
| MHD-gas turbine combined plant efficiency (lesson) | 70 to 72 % |
| MHD gas inlet and exhaust | about 3000 °C in, about 2000 °C out |
| Cogeneration split | 33 % electricity, 53 % useful heat, 14 % waste |
| Water specific heat, density | 4.187 kJ/kg·°C, 1000 kg/m³ |
| Air, cold-air standard | $c_p = 1.005$ kJ/kg·K, $k = 1.4$ |

---

## Appendix B. Board traps

1. **The HRSG balance links the two cycles;** it fixes only the mass-flow ratio $\dot m_s/\dot m_a$ until a plant power or single mass flow is specified.
2. **Heat supplied is only the heat from outside,** the combustor or furnace; the heat passed from the topping to the bottoming cycle is internal and is not added again.
3. **In the mercury-steam cycle the mercury supplies only the latent heat** of the water; economizer and superheater heat come from the fuel and belong in $q_{in}$.
4. **Compressor efficiency divides the ideal work; turbine efficiency multiplies it.**
5. **Pressure ratio applies to $P_r$ upward in the compressor and downward in the turbine.**
6. **Topping cycle = high temperature (gas turbine, mercury, MHD); bottoming = steam** in the usual power plant.
7. **Topping cogeneration: electricity first, process heat second;** bottoming: process heat first.
8. **Utilization factor is not a thermal efficiency;** it counts heat and work alike.
9. **Two generators** in a GT-ST plant (single-shaft units excepted).
10. **Coal in a combined cycle needs gasification (IGCC) or pressurized fluidized-bed combustion (PFBC);** raw coal cannot fire a gas turbine.
11. **MHD and thermionic generators produce DC** and need inverters; they have no moving parts.
12. **Check the table row:** the Çengel saturation table has no 8 kPa row; interpolate between 7.5 and 10 kPa.

---

## Appendix C. Source index

**Agulan, Lesson 8.0 Combined Cycle Power Plant (56 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 | Combined cycle power plant; list of types | §1 |
| 5 to 8 | Thermionic-steam plant; MHD-thermionic-steam plant; thermionic principle | §2.1 (figure `9.12-01-thermionic-steam-plant.webp`) |
| 9 to 11 | Thermoelectric-steam plant | §2.2 (figure `9.12-13-thermoelectric-steam-plant.webp`) |
| 12 to 15 | MHD-steam plant, open and closed cycles | §2.3 (figure `9.12-02-mhd-steam-plant.webp`) |
| 16 to 19 | Nuclear-steam combined plant | §2.4 (figure `9.12-03-nuclear-helium-steam-plant.webp`); footnote htgr |
| 20 to 22 | Combined cycle gas turbine plants | §1, §3 (figure `9.12-04-gas-turbine-steam-turbine-plant.webp`) |
| 23 to 25 | Gas turbine-steam turbine plant | §3; footnote ccgt-eff |
| 26 to 29 | MHD-gas turbine plant | §2.5 (figure `9.12-05-mhd-gas-turbine-plant.webp`); footnote mhd-gt |
| 30 to 33 | Gas turbine and combined cycle cogeneration plant | §4 (figure `9.12-06-cogeneration-plant-hrsg.webp`) |
| 34 to 35 | Coal-based combined cycle plants | §5 |
| 36 to 38 | PFBC combined cycle | §5 (figure `9.12-07-pfbc-combined-cycle.webp`) |
| 39 to 41 | IGCC plant | §5 (figure `9.12-08-igcc-plant.webp`) |
| 42 to 45 | Binary vapor cycle; mercury-steam flow and T–s diagrams; sodium-mercury-steam cycle | §1, §6 (figure `9.12-09-mercury-steam-binary-cycle.webp`) |
| 46 | Topping and bottoming cycles | §4; footnote topping-slide |
| 47 | Topping and bottoming vapor cycles (figure) | §1, §6 |
| 48 to 49 | Layout of the GT-ST plant | §3 (figure `9.12-10-gt-st-plant-layout.webp`) |
| 50 | Advantages of combined cycles | §7 (figure `9.12-14-combined-cycle-efficiency-advantage.webp`) |
| 51 to 53 | Comparison of power plants | §8 (figure `9.12-15-plant-comparison-selection.webp`); footnotes nuc-water, nuc-eff, gt-ash |
| 54 | Selection of power plant | §8 |
| 55 | Sample problems (title) | Not used; the problems are those of the handout |
| 56 | Closing slide | Not used |

**Agulan, Lesson 8.0 Problem Solving handout (10 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; definition; types; thermionic-steam plant | §1, §2.1 |
| 2 | Thermoelectric-steam and MHD-steam plants | §2.2, §2.3 |
| 3 | Open-cycle MHD-steam; nuclear-steam plant | §2.3, §2.4 |
| 4 | Nuclear-steam figure; GT-ST plant | §2.4, §3 |
| 5 | GT-ST figure; MHD-GT plant; cogeneration | §2.5, §3, §4 |
| 6 | Cogeneration figure; PFBC and IGCC | §4, §5 |
| 7 | Binary vapor cycle; topping and bottoming; advantages | §4, §6, §7 |
| 8 | Comparison: steam vs hydro, steam vs nuclear | §8 |
| 9 | Comparison: diesel vs gas turbine; selection | §8 |
| 10 | Sample problems 1 to 3 | Worked Examples 1 to 3; footnote r12 |

---

[^htgr]: Slide 17 closes with "the only disadvantage is, the thermal efficiency of this cycle is less because of its high-temperature gas-cooled reactor." The high reactor outlet temperature (about 750 to 950 °C in HTGR designs) is what makes the helium topping cycle worthwhile: it raises the efficiency, to about 40 to 48 % in design studies against about 33 % for light-water reactor plants. The practical drawbacks of the scheme are the capital cost and mechanical complexity of a closed helium turbine and its reactor.

[^mhd-gt]: The 70 to 72 % quoted for the MHD-gas turbine plant (slide 26; handout p. 5) is a projection for idealized closed-cycle combinations. No MHD plant has operated commercially; the largest demonstration units (in the former Soviet Union and the United States, 1970s to 1990s) ran for limited periods, and projected efficiencies for commercial MHD-steam plants were about 50 to 60 %.

[^ccgt-eff]: The slides and handout give the efficiency of the GT-ST combined unit as "about 45 %" (slide 23; handout p. 4). That figure belongs to the early combined cycles of the 1970s and 1980s. Modern F-class and H-class combined cycle plants reach **55 to 63 %** (lower heating value basis), the highest efficiency of any thermal power plant.

[^topping-slide]: Slide 46 places the topping and bottoming definitions under the heading "Binary Vapor Cycle." As written they define **topping and bottoming cogeneration**, the order in which a cogeneration plant produces power and process heat, and they are placed here with cogeneration. In the binary vapor cycle proper, the topping cycle is the high-temperature fluid's cycle (mercury) and the bottoming cycle the steam cycle, as slide 47 shows.

[^nuc-water]: The handout's table states that a nuclear plant "does not require large quantity of water" (p. 8, item 8). A nuclear plant needs **more** cooling water per megawatt than a fossil-fuel plant: its steam conditions and efficiency are lower, so it rejects more heat per unit of output, and none of it leaves through a stack. Nuclear plants are sited on coasts, large rivers or lakes for that reason.

[^nuc-eff]: The handout gives steam plant efficiency as 20 to 30 % and nuclear plant efficiency as 30 to 32 % (p. 8, item 12). Those figures are dated for the steam plant. Modern coal-fired plants reach about 33 to 40 % (subcritical) and 40 to 47 % (supercritical and ultra-supercritical); light-water nuclear plants, limited to saturated steam of about 7 MPa, operate at about 32 to 36 %.

[^gt-ash]: The handout lists "No ash-handling problem" for the diesel plant and "It has ash handling" for the gas turbine plant (p. 9, item 9). Gas turbines burn natural gas and light liquid fuels and have **no ash-handling plant**; ash-bearing fuels are excluded precisely because ash damages the blades. Neither plant type needs ash handling, in contrast with the coal-fired steam plant.

[^r12]: R-12 (dichlorodifluoromethane) is a chlorofluorocarbon whose production was phased out under the Montreal Protocol (from 1996 in developed countries) because it depletes stratospheric ozone. The problem is a textbook exercise; a present-day low-temperature bottoming or binary cycle would use R-134a, R-245fa or a hydrocarbon such as isobutane or pentane, as in the geothermal binary plant of [[Geothermal Power Plants]].
