---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Boilers & steam generators"
subtopic:
  - Steam generator definitions and requirements
  - PSME Code boiler definitions
  - Boiler parts, mountings and accessories
  - Classification of boilers
  - Boiler performance
  - Boiler energy balance
concepts:
  - Steam generator
  - Power boiler, low-pressure heating boiler, miniature boiler
  - Water-tube and fire-tube boilers
  - Lancashire, Cornish, locomotive, Scotch marine, Stirling boilers
  - Natural and forced circulation; La Mont, Benson, Loeffler, Velox boilers
  - Heating surface
  - Rated and developed boiler horsepower, percent rating
  - Factor of evaporation and equivalent evaporation
  - Boiler economy
  - Boiler efficiency, net efficiency, boiler and furnace efficiency, grate efficiency
  - Direct and indirect methods
  - Heat balance (energy audit)
sources:
  - "Agulan, Lesson 2.1 Steam Boiler (Steam Generator) (62 slides): slides 1-62"
  - "Agulan, Lesson 2.0 Problem Solving handout: pp. 4-6 and 8-9 (boilers), p. 14-15 (sample problems 1-4)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 7 Steam Generator: pp. 419-424"
  - "Mallare, 02_Steam Power Plant v1.1: slides 25-59 (carried over from the superseded 3-Day and 5-Day packs)"
  - "ALCO, PIPE ALCO Book, Boilers Nos. 1 to 19 (PDF pp. 65 to 70, printed pp. 123 to 134)"
  - "PIPE Reviewer, Day 7 Lesson (BOILERS): pp. 1-4"
  - "PtPx 5 (Boilers problem set): pp. 4, 7-8"
status: unread
board-subject: PIPE
tags:
  - Boilers-and-steam-generators
semester: 4th Year - 1st Semester
needs:
  - "[[Steam Power Plant Layout, Circuits and Components]]"
  - "[[Combustion and Flue Gas Analysis]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---

# Steam Generators (Boilers)

> [!abstract] Overview
> - **Boiler fundamentals and requirements:** steam uses, working principle, plus the eight design requirements of a steam generator.
> - **PSME Code definitions:** pressure and size thresholds for power and heating boilers, miniature boilers, unfired pressure vessels, and inspection terms.
> - **Parts and fittings:** pressure surfaces, furnace setting, combustion equipment, safety mountings, and efficiency accessories.
> - **Classification of boilers:** nine classification criteria and the named board types (Lancashire, Cornish, locomotive, Scotch marine, Stirling, longitudinal and cross drum, plus forced-circulation and once-through units).
> - **Boiler performance:** Capote & Mandawe's fourteen performance quantities, from heating surface and boiler horsepower to factor of evaporation, economy, and the four boiler efficiencies.
> - **Boiler energy balance and solving guide:** direct and indirect (heat-loss) methods, a complete stoker-fired heat balance, plus a 3-minute board-exam solving guide.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.1 Steam Boiler (Steam Generator)* (NEUST ME 414, 62 slides) and the boiler pages and sample problems 1 to 4 of the *Lesson 2.0 Problem Solving* handout (cited as L2.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 7, pp. 419 to 424; Engr. Darren Efren D.C. Mallare, *02 Steam Power Plant v1.1*, slides 25 to 59 (cited as Mallare Deck 2); ALCO, *PIPE ALCO Book*, Boilers Nos. 1 to 19 (cited as ALCO); *PIPE Reviewer Day 7 Lesson*, pp. 1 to 4 (cited as PIPE Day 7); *PtPx 5*, pp. 4, 7 to 8 (cited as PtPx 5).

**How to read this pack.** Sections 1 to 6 cover physical layout, PSME Code definitions, boiler hardware, and service life; the board draws many objective questions from these tables. Section 7 works through the fourteen performance quantities and rating problems. Section 8 covers the boiler energy balance, with an indirect-method audit and a complete stoker-fired heat balance. Use the Board-Exam Solving Guide before Appendix A for timed practice.

**Assumed background.** The boiler's place in the plant ([[Steam Power Plant Layout, Circuits and Components]]); steam-table lookups and interpolation ([[Properties of Pure Compressible Substances]]); heating value and the combustion of carbon and hydrogen ([[Fuels and Their Properties]], [[Combustion and Flue Gas Analysis]]).

---

## 1. The steam generator

In a steam power plant or industrial boiler room, a steam generator is a heavy steel-walled furnace lined with banks of water-filled tubes and topped by a thick cylindrical steam drum. Fuel burns inside the refractory-and-water-wall enclosure while feedwater enters at the economizer, absorbs heat across the metal walls, and leaves as pressurized saturated or superheated steam. If water circulation stalls or the water level drops below the heated tubes, the metal overheats within seconds and can rupture.

> [!info] Steam generator (steam boiler)
> An integrated assembly of several essential components whose function is to convert water into steam at a predetermined pressure and temperature *(Agulan L2.1, slide 4; Capote & Mandawe p. 419)*.
>
> The thermal energy released by the combustion of fuel is transferred to the water, which vaporizes and becomes steam at the desired temperature and pressure. Boilers are usually coal- or oil-fired *(Agulan L2.1, slide 4)*.

**Uses of steam** *(Agulan L2.1, slide 4; Agulan L2.0 PS, p. 4)*:

1. Producing mechanical work by expansion in a steam engine or steam turbine.
2. Heating residential and industrial buildings.
3. Process work in sugar mills and in the chemical and textile industries.

**Function.** A boiler produces either hot water or steam. **Hot water boilers** heat water for domestic or commercial space heating and hot water supply; **steam boilers** generate steam to drive turbines for power generation and for industrial heating *(Agulan L2.1, slide 6)*.

**Working principle.** A steam generator is a closed vessel filled with water. Fuel, usually oil, natural gas or coal, is burned in a furnace and produces hot gases. The hot gases give up their heat to the water across the metal of the tubes and shell, and the water is converted into steam, which is led to the turbines or to the process equipment *(Agulan L2.1, slide 7)*.

![[9.3-01-boiler-turbine-generator.webp|650]]
*Steam boiler, turbine and generator. Agulan L2.1, slide 8.*

> [!tip] Quick fact
> A **hot-water boiler** supplies pressurized liquid for heating without phase change; a **steam boiler** vaporizes water at controlled pressure and temperature for power turbines or industrial process heat.

## 2. Requirements of a good boiler

Every requirement in a boiler specification protects either the metal pressure boundary or the plant's fuel bill. Rapid water circulation sweeps steam bubbles off the hot tube wall before film boiling causes burnout, while keeping riveted or welded seams out of the direct flame prevents thermal-fatigue cracks. Access openings (handholes and manholes) plus soot-blower lanes let operators clear waterside scale and fireside ash before deposits insulate the tubes and drive up stack temperatures.

![[9.3-22-boiler-requirements.webp|650]]
*Eight requirements of a good steam boiler grouped by thermal, mechanical, and economic function. Based on Agulan L2.1, slide 9.*

A boiler should fulfil the following requirements *(Agulan L2.1, slide 9; Agulan L2.0 PS, p. 4)*:

| No. | Requirement | Meaning |
|---|---|---|
| 1 | Safety | Safe under all operating conditions |
| 2 | Accessibility | All parts accessible for repair and maintenance |
| 3 | Capacity | Supplies steam at the rate required, including peaks |
| 4 | Efficiency | Absorbs as much as possible of the heat released by the fuel |
| 5 | Simplicity | Simple construction and low maintenance cost |
| 6 | Low initial cost | |
| 7 | No joints exposed to flame | Riveted or welded seams in the flame zone are points of failure |
| 8 | Quick starting and loading | Raises steam quickly and follows changes in demand |

> [!tip] Quick fact
> Never expose riveted or welded shell seams directly to the furnace flame, and always keep handholes and mud drums accessible for removing hardness scale and sludge.

---

## 3. Definitions from the PSME Code

When pressurized water in a boiler flashes to steam through a rupture, the stored energy scales sharply with both pressure and vessel volume. Because of that hazard, the Philippine Mechanical Engineering Code draws hard pressure, temperature, and dimensional boundaries across the four principal boiler and vessel classes.

![[9.3-23-psme-code-boiler-classes.webp|650]]
*PSME Code pressure, temperature, and size thresholds for power, heating, miniature, and unfired pressure vessels. Based on Agulan L2.1, slides 10 to 14.*

The board asks these Code definitions nearly word for word *(Agulan L2.1, slides 10 to 14; Capote & Mandawe pp. 419 to 420)*.

**Boilers by service and pressure**

| Term | Definition |
|---|---|
| Boiler or steam generator | A closed vessel intended for use in heating water, or for the application of heat to generate steam or other vapor, to be used externally to itself |
| Power boiler | A closed vessel in which steam or other vapor (to be used externally to itself) is generated at a pressure of **more than 1.055 kg/cm² gage** by the direct application of heat |
| Low-pressure heating boiler | A boiler operated at a pressure **not exceeding 1.055 kg/cm² gage** steam, or water temperature not exceeding **121 °C** |
| Medium-pressure heating boiler | A boiler operated at a pressure not exceeding **1.035 MPa gage** (10.55 kg/cm²) steam, or water temperature not exceeding 130 °C[^medium-pressure] |
| Hot water supply boiler | A boiler furnishing hot water to be used externally to itself |
| Miniature boiler | Any boiler that does not exceed **any** of these limits: 405 mm inside diameter; 1065 mm overall length, outside to outside of heads at the center; 1.85 m² of water heating surface; 7.03 kg/cm² maximum allowable working pressure |
| Portable boiler | An internally fired boiler that is self-contained and primarily intended for temporary location, whose construction and usage are obviously portable |
| Locomotive boiler | A boiler mounted on a self-propelled track locomotive and used to furnish motive power for travel on rails. It does not include locomotive cranes, tractors or other self-propelled apparatus, nor locomotive boilers dismantled and reinstalled for stationary use *(Capote & Mandawe p. 419)* |

The pressure limits are round numbers in U.S. units: 1.055 kg/cm² is 15 psi, 7.03 kg/cm² is 100 psi, 10.55 kg/cm² is 150 psi, 121 °C is 250 °F, 405 mm is 16 in, and 1.85 m² is 20 ft². Converting 1.055 kg/cm² to SI: $1.055 \times 98.0665 = 103.5\ \text{kPa}$.

**Boilers by construction and fuel**

| Term | Definition |
|---|---|
| Fire-tube boiler | A boiler in which the heat is applied inside the tubes: the hot gases pass through the tubes, which are surrounded by water |
| Water-tube boiler | A boiler in which the heat is applied outside the tubes: the water circulates inside the tubes, and the hot gases flow around them[^water-tube-code] |
| Coal-fired boiler | A boiler that burns coal, either on a stoker or as pulverized coal; large coal-fired boilers are of the water-tube type[^coal-fired] |
| Gas-fired boiler | A boiler, fire-tube or water-tube, that burns natural gas or liquefied petroleum gas (LPG) |
| Oil-fired boiler | A heating or power boiler that burns fuel oil (Bunker C) |
| Heat-recovery steam generator | An unfired pressure vessel that raises steam with the heat of flue or exhaust gas |
| Waste-heat boiler | An unfired pressure vessel that uses the flue gas heat of a waste incinerator |
| Unfired pressure vessel | A vessel in which pressure is obtained from an external source, or from an indirect application of heat |

**Installation and inspection terms**

| Term | Definition |
|---|---|
| New installation | Any boiler or unfired pressure vessel constructed, installed, placed in operation or contracted for after the Code took effect |
| Existing installation | A boiler or unfired pressure vessel already constructed, installed or placed in operation, and subject to periodic inspection |
| Reinstalled boiler or unfired pressure vessel | One removed from its original setting and re-erected at the same location, or at another location without change of ownership |
| Second-hand boiler or unfired pressure vessel | One of which **both** the location and the ownership have changed after primary use |
| Condemned boiler or unfired pressure vessel | One that has been inspected and declared unsafe to operate or disqualified, and stamped and marked to show its rejection by the qualified inspecting authority |
| External inspection | An inspection of the external parts, accessories and components, which may be made while the boiler or vessel is in operation |
| Internal inspection | An inspection made while the boiler or vessel is shut down, with handholes, manholes and other inspection openings opened or removed so that the interior can be examined |
| Fusion welding | Welding of metals in a molten, or molten and vaporous, state, without the application of mechanical pressure or blows |
| ASME Boiler Construction Code | The boiler construction code of the American Society of Mechanical Engineers, with the amendments and interpretations approved by its Council |

> [!warning] Board traps in the definitions
> - A **power boiler** is defined solely by operating above 1.055 kg/cm² gage steam pressure, regardless of whether it drives a turbine or supplies process heat.
> - **Reinstalled** means a new location but the same owner; **second-hand** means a change of both location and owner.
> - A miniature boiler must be within **all** the limits; exceeding any one of them removes it from the class.

> [!tip] Quick fact
> - **Power boiler:** above 1.055 kg/cm² gage. **Low-pressure heating boiler:** not above 1.055 kg/cm² gage steam or 121 °C water.
> - **Reinstalled:** same owner, new location. **Second-hand:** new owner and new location.

---

## 4. Parts of a steam generator

A complete steam generator pairs a pressure-containing water-and-steam loop with an insulated furnace enclosure, fuel-burning equipment, and safety mountings bolted directly to the drum or shell. Feedwater enters through the economizer and drum, circulates through the furnace water walls and boiler tubes, and exits past the main stop valve. Safety valves, gage glasses, and fusible plugs guard against overpressure and low water.

The lesson groups the parts by function *(Agulan L2.1, slides 15 to 17; Agulan L2.0 PS, pp. 5 to 6)*; Capote & Mandawe list the same items as boilers and accessories *(pp. 420 to 421)*.

| Group | Part | Function |
|---|---|---|
| Pressure parts | Boiler heating surface | Tubes, with attached drums or shells for the storage of water and steam, through which the water receives heat |
| | Superheater surface | Additional heating surface through which the steam passes after leaving the boiler, when a final superheated state is wanted |
| | Economizer | Feedwater preheater that uses the heat of the flue gases[^economizer-def] |
| Enclosure or setting | Water walls | Water tubes lining the furnace; they protect the furnace walls from the high temperature and add heat-transfer surface for the feedwater *(Capote & Mandawe p. 421)* |
| | Furnace | Encloses the combustion equipment so that the heat released is used effectively |
| Combustion equipment | Burner | Fires liquid and gaseous fuels, and pulverized coal[^burner-stoker] |
| | Stoker | Feeds and burns solid fuel on a grate |
| Auxiliaries and accessories | Air preheater | Heat exchanger that uses the flue gas heat to preheat the combustion air |
| | Forced-draft fan | Forces air into the furnace to support combustion |
| | Induced-draft fan | Usually at the base of the chimney; draws the flue gases out of the boiler |
| | Soot blower | Removes the soot and ash deposited on the gas side of the tubes, with jets of steam or compressed air[^soot-blower] |
| | Blowdown (blow-off) valve | Valve through which the sludge and impurities that settle in the mud drum are discharged |
| | Breeching | Duct connecting the boiler to the chimney |
| | Baffles | Direct the flow of the hot gases for efficient heat transfer between the gases and the water |
| | Fusible plug | Metal plug of definite melting point; it melts and releases steam when the metal overheats, usually because the water level is too low |
| | Safety valve | Releases steam automatically when the pressure exceeds the set pressure |
| Listed in Capote & Mandawe | Feedwater heater | Preheats the feedwater with steam; the direct-contact type mixes the steam with the feedwater |
| | Feedwater pump | Delivers water into the boiler |
| | Gage glass (water column) | Shows the water level in the boiler |
| | Pressure gage | Shows the steam pressure in the boiler |
| | Temperature gage | Shows the steam temperature |

> [!note] Mountings and accessories
> Many texts divide the fittings of a boiler into two groups, and the board uses the distinction. **Mountings** are the fittings mounted on the boiler for its safe operation and control: safety valve, water level indicator (gage glass), pressure gage, fusible plug, blow-off valve, steam stop valve, feed check valve, and manholes. **Accessories** are the equipment added to raise the efficiency of the plant: economizer, superheater, air preheater, feed pump and injector. A boiler cannot be operated safely without its mountings; it can be operated, less efficiently, without its accessories.

![[9.3-02-utility-boiler-layout.webp|750]]
*Layout of a pulverized-coal utility boiler: tube mills and burners in the wind box, furnace with risers and down comers, drum, radiant and convection superheaters (RSH, CSH), reheater, economiser, air preheater, electrostatic precipitator, ID fan and stack, with ash sluiced to disposal. Agulan L2.1, slide 59.*

Reading the figure along the two streams:

- **Water and steam.** Feedwater from the HP heaters enters the **economiser**, then the **drum**. Water flows down the unheated **down comers** to the bottom headers and rises through the **risers** (the furnace water walls), where it partly boils. The steam separates in the drum internals and passes through the radiant and convection superheaters and a **desuperheater** (a water spray that trims the final temperature) to the main stop valve and the HP turbine. Steam returning from the HP turbine is heated again in the **reheater** and goes to the IP turbine. Sludge is removed from the drum by **blowdown**.
- **Air and gas.** The FD fan pushes air through the **air preheater**. Part of it (primary air) carries the coal from the tube mills to the burners; the rest (secondary air) enters around the burners through the wind box. The gas leaves the flame at about 1300 °C, is about 1150 °C at the furnace exit, falls to about 450 °C after the superheaters, reheater and economiser, and to about 160 °C after the air preheater. It then passes through the electrostatic precipitator (ESP) and the induced-draft (ID) fan to the stack. Bottom ash passes through a clinker grinder and, with the ESP ash, is sluiced away by the slurry pump.

![[9.3-03-economizer-in-boiler-flue.webp|500]]
*Economizer in the boiler flue: feedwater enters the coil at low temperature, flue gas passes over it on the way to the stack, and the heated feedwater goes to the boiler. Agulan L2.1, slide 5.*

> [!tip] Quick fact
> **Mountings** serve safety and control; **accessories** serve efficiency.

---

## 5. Classification of boilers

Boilers split along one fundamental structural choice: whether hot gas runs inside tubes submerged in a large pressurized shell (fire-tube) or water runs inside small-diameter tubes surrounded by hot gas (water-tube). Hoop stress in a large-diameter cylindrical shell limits fire-tube boilers to moderate pressures and capacities, whereas small-diameter water tubes contain high pressures with thinner walls and allow rapid natural or forced circulation.

The lesson classifies boilers by nine criteria *(Agulan L2.1, slide 18)*; the handout adds the position of the furnace and of the principal axis *(Agulan L2.0 PS, p. 5)*.

| No. | Criterion | Classes |
|---|---|---|
| 1 | Flow of water and hot gases | Water-tube; fire-tube |
| 2 | Usage (named types) | Electric; locomotive; Lancashire; Cornish; shell-and-tube (Scotch marine); multi-tube |
| 3 | Position of the boiler and of the furnace | Horizontal, vertical, inclined; longitudinal-drum, cross-drum, Stirling; internally fired, externally fired |
| 4 | Steam pressure | Low, medium, high |
| 5 | Water circulation | Natural; forced |
| 6 | Application | Stationary; mobile (marine, locomotive, portable) |
| 7 | Number of drums | Single-drum; multi-drum |
| 8 | Furnace | Single furnace; dual furnace |
| 9 | Fuel | Gaseous; liquid; solid |


### 5.1 Water-tube and fire-tube boilers

> [!info] Water-tube boiler
> A boiler in which the water circulates inside the tubes and the hot products of combustion flow over the outside of the tubes *(Agulan L2.1, slide 19; Capote & Mandawe p. 419)*.

> [!info] Fire-tube boiler
> A boiler in which the hot products of combustion pass through the tubes, which are surrounded by water *(Agulan L2.1, slide 21; Capote & Mandawe p. 419)*.

![[9.3-04-water-tube-hrsg.webp|600]]
*A water-tube boiler in the form of a heat recovery steam generator: gas from a gas turbine passes over the superheater, evaporator and economizer tube banks, with the steam drum above the evaporator. Agulan L2.1, slide 20.*

![[9.3-05-fire-tube-boiler.webp|550]]
*Fire-tube boiler: the hot gases from the fire pass through the tubes, and the steam is raised in the water surrounding them. Agulan L2.1, slide 22.*

| Feature | Fire-tube boiler | Water-tube boiler |
|---|---|---|
| Inside the tubes | Hot gases | Water and steam |
| Water content | Large | Small in proportion to output |
| Pressure and capacity | Low to medium; shell-type units reach about 17.5 kg/cm² and 25 t/h *(slide 33)* | High; about 200 bar in drum units, and supercritical in once-through units *(slide 23)* |
| Steam raising and response to load | Slow; poor circulation | Quick |
| Consequence of a failure | Severe: the large shell holds a large mass of water at saturation | Limited: a burst tube releases little water ("safety boiler") |
| Shell size for the same output | Much larger | Smaller drums and tubes |
| Initial cost | Low | High |
| Feedwater quality needed | Tolerant | Pure water essential |
| Attention and maintenance | Simple | Careful attention; higher maintenance cost |

*(Agulan L2.1, slides 19 to 24; Agulan L2.0 PS, pp. 8 to 9)*

**Advantages of water-tube boilers over fire-tube boilers** *(Agulan L2.1, slide 23; Agulan L2.0 PS, p. 8)*:

1. Steam is raised much more quickly, because the ratio of water content to steaming capacity is small; the boiler reaches steaming temperature in a short time.
2. The evaporative capacity is considerably larger, and the pressure range is high, to about 200 bar.
3. The heating surfaces are more effective, because the hot gases flow across the tubes, at right angles to the water flow.
4. The combustion efficiency is higher, because the larger combustion space allows complete combustion.
5. Thermal stresses are lower, because rapid circulation keeps the parts at a more uniform temperature.
6. The boiler can be transported and erected easily, because its parts can be separated.
7. A burst tube does limited damage; water-tube boilers are sometimes called **safety boilers**.
8. All parts are easily accessible for cleaning, inspection and repair.
9. The furnace can be altered easily to suit the fuel.

**Disadvantages** *(Agulan L2.1, slide 24; Agulan L2.0 PS, p. 9)*:

1. Less suitable for impure and sedimentary water: a small deposit of scale can overheat a tube and burst it, so pure feedwater is essential.
2. They need careful attention, and maintenance costs are higher.
3. A failure of the feedwater supply, even for a short period, can overheat the boiler.

The pressure limit of the shell boiler follows from the hoop stress in a cylinder, $\sigma = PD/(2t)$. For the same allowable stress, the wall thickness needed rises in proportion to the diameter, so a shell of 2 to 3 m diameter at high pressure would need an impractically thick wall; a tube of 50 to 75 mm diameter holds the same pressure with a wall of a few millimetres.

> [!tip] Quick fact
> Fire-tube: gases in the tubes. Water-tube: water in the tubes. Water-tube boilers are the "safety boilers".

### 5.2 Named boiler types

![[9.3-06-electric-boiler.webp|250]]
*Electric boiler. Agulan L2.1, slide 26.*

**Electric boiler** *(Agulan L2.1, slide 25)*. Steam or hot water is generated with electricity, by resistance elements or by electrodes immersed in the water, instead of by burning fuel. There is no combustion, flue or chimney. Electric boilers are used in homes and small buildings for space heating and hot water, particularly where there is no gas supply, and where the electricity comes from low-carbon sources they reduce on-site emissions.

**Burnham boilers** *(Agulan L2.1, slide 27)*. The slide lists three kinds: cast-iron or steel oil boilers, cast-iron gas boilers, and condensing gas boilers. These are residential and light-commercial heating boilers; the name is a manufacturer's brand, not a class of boiler.[^burnham]

![[9.3-07-locomotive-boiler.webp|550]]
*Locomotive boiler: firebox and grate at the rear, fire tubes through the barrel, superheater header, steam dome with regulator, and the exhaust up the chimney at the front. Agulan L2.1, slide 30.*

> [!info] Locomotive boiler
> A horizontal, multi-tubular, internally fired fire-tube boiler. The firebox, surrounded by water spaces, is at the rear; the gases pass forward through a large number of fire tubes in the cylindrical barrel to the smokebox and the short chimney at the front. The **draught is produced by the exhaust steam** of the engine cylinders, discharged through a blast pipe in the smokebox up the chimney, where it entrains the flue gases. A large grate area and heating surface give a high rate of steam generation for the size of the boiler *(Agulan L2.1, slide 29)*.[^locomotive]

![[9.3-10-cornish-boiler.webp|550]]
*Cornish boiler: long horizontal shell with one flue tube; grate at the front of the flue; stop valve, manhole and safety valve on top; side view showing the external flues. Agulan L2.1, slide 36.*

> [!info] Cornish boiler
> A horizontal, internally fired shell boiler with **one** large flue tube running through the length of the shell, with the grate at its front end. The hot gases pass along the flue tube to the back, return to the front through the side flues formed by the brick setting, and pass once more to the back along the bottom flue to the chimney. The greatest heat transfer takes place in the flue tube, then in the side flues, and least in the bottom flue. It is one of the oldest forms of high-pressure boiler *(Agulan L2.1, slide 35)*.

![[9.3-08-lancashire-boiler.webp|550]]
*Lancashire boiler, cross-section: boiler shell, flue tube, side flues and bottom flue. Agulan L2.1, slide 32.*

> [!info] Lancashire boiler
> A horizontal, internally fired shell boiler like the Cornish, but with **two** large flue tubes, each with its own grate. The hot gases pass along the two flue tubes to the back, return to the front through the bottom flue, divide, and pass along the two side flues to the back and into the main flue and chimney. The lesson gives its pressure range as about 0.7 to 2 MPa and its efficiency as 65 to 70 %, and states that about 85 % of the heat is transferred in the flue tubes and about 15 % in the external flues *(Agulan L2.1, slide 31)*.

![[9.3-09-three-pass-shell-boiler.webp|550]]
*Three-pass shell-and-tube (Scotch marine type) boiler: burner and furnace tube (first pass), rear reversal chamber, second-pass tubes, front flue box, third-pass tubes to the rear flue box. Agulan L2.1, slide 34.*

> [!info] Shell-and-tube boiler (Scotch marine type)
> A fire-tube (smoke-tube) boiler with a cylindrical shell containing a large furnace tube and banks of small fire tubes, all surrounded by water. The gases make two or three passes: through the furnace tube to a reversal chamber, then forward and back through the tube banks. Packaged shell boilers of this kind are the usual industrial boiler; the lesson gives capacities up to about 25 t/h of steam and pressures up to about 17.5 kg/cm² *(Agulan L2.1, slide 33)*.[^shell-tube]

![[9.3-11-multi-tube-boiler.webp|500]]
*Multi-tube shell boiler: furnace tube with burner flame and banks of fire tubes in the water space. Agulan L2.1, slide 38.*

**Multi-tube boilers** *(Agulan L2.1, slide 37)*. Shell boilers with many fire tubes, designed to burn a range of fuels, including municipal and agricultural wastes, biomass, fuel oil, coal and natural gas; they offer sturdy construction, corrosion resistance, and straightforward installation.

| Type | Tube type | Firing | Flue tubes or passes | Typical use |
|---|---|---|---|---|
| Cornish | Shell (flue tube) | Internal | One flue tube; gases return by external flues | Historical industrial |
| Lancashire | Shell (flue tube) | Internal | Two flue tubes; gases return by external flues | Historical industrial, sugar mills |
| Locomotive | Fire-tube | Internal | Firebox and many tubes; draught by exhaust steam | Railway locomotives |
| Scotch marine (shell-and-tube) | Fire-tube | Internal | Furnace tube plus two or three tube passes | Ships (historical), packaged industrial boilers |
| Stirling | Water-tube | External | Three banks of bent tubes, four drums | Large stationary plants |

> [!tip] Quick fact
> - Cornish: one flue tube. Lancashire: two. Both are internally fired shell boilers.
> - La Mont: forced circulation. Benson: once-through (drumless, supercritical). Loeffler: steam circulation. Velox: pressurized firing. Schmidt-Hartmann: indirect heating.

### 5.3 Boiler orientation and drum layout

**Horizontal, vertical and inclined boilers** *(Agulan L2.1, slide 39; Agulan L2.0 PS, p. 5)*. The class refers to the position of the principal axis. Most shell boilers are horizontal: their large water volume provides steady steam pressure and a long service life. Vertical boilers (a vertical shell with a firebox at the bottom) are small units for low outputs and limited floor space. Inclined boilers are water-tube boilers whose straight tubes slope upward toward the drum, which promotes circulation.

![[9.3-12-horizontal-boiler.webp|350]]
*Horizontal packaged boiler, cut away to show the furnace tube and fire tubes. Agulan L2.1, slide 40.*

**Longitudinal-drum boiler** *(Agulan L2.1, slide 41)*. The original type of water-tube boiler. A single drum, with its axis along the length of the boiler, lies above the heat source, and a bank of inclined tubes connects its two ends. Cold water flows into the lower ends of the inclined tubes, is heated, and, as its density falls on boiling, the steam-water mixture rises back to the drum, where the steam separates. The lesson gives capacities of 2250 to 3600 kg/h.

![[9.3-13-longitudinal-drum-boiler.webp|450]]
*Longitudinal-drum boiler: upper drum with steam outlet and feedwater inlet, inclined water tubes, and baffles guiding the hot gas across the tubes. Agulan L2.1, slide 42.*

**Cross-drum boiler** *(Agulan L2.1, slide 43)*. A variant in which the drum lies across the tube bank instead of along it. The temperature distribution is more uniform, and the arrangement allows a large number of tubes to be connected, but at high steam loads the upper tubes can run dry and fail. The lesson gives capacities from 700 to 240,000 kg/h.

![[9.3-14-cross-drum-boiler.webp|450]]
*Cross-drum boiler: drum set across the inclined tube bank, with steam outlet and feedwater inlet. Agulan L2.1, slide 44.*

**Stirling boiler** *(Agulan L2.1, slide 45)*. A water-tube boiler with nearly vertical, bent tubes connecting several steam drums at the top with a mud drum at the bottom. The usual arrangement has four drums, three above and one below, connected by three banks of tubes. Feedwater enters an upper drum, flows down to the mud drum, and rises through the tube banks nearest the fire as it is heated; the steam separates in the upper drums. Stirling boilers are large and are used as stationary boilers.

![[9.3-15-stirling-boiler.webp|450]]
*Stirling boiler: three upper drums with the steam take-off, feedwater inlet and mud drum below, with the waste gases leaving to the stack. Agulan L2.1, slide 46.*

> [!info] Internally and externally fired boilers
> In an **internally fired** boiler the furnace and grate are enclosed within the boiler shell (Cornish, Lancashire, locomotive, Scotch marine). In an **externally fired** boiler the furnace and grate are outside the shell, in a separate brick or water-walled setting (water-tube boilers, and the horizontal return tubular boiler) *(Agulan L2.1, slide 47; Agulan L2.0 PS, p. 5)*.

![[9.3-16-internally-vs-externally-fired.webp|500]]
*Internally fired (left) and externally fired (right) boilers. Agulan L2.1, slide 48.*

### 5.4 Steam pressure

**Low-pressure boilers** *(Agulan L2.1, slide 51)* are steam or hot-water heating boilers with a maximum steam pressure of 15 lb/in² (about 103 kPa) gage and a maximum hot-water pressure of 160 lb/in² (about 1.1 MPa) gage. These are the same limits as the PSME low-pressure heating boiler of Section 3.

**High-pressure boilers** *(Agulan L2.1, slide 49)* generate steam or hot water above the low-pressure limits, and include all power boilers. Industrial units raise steam at about 1 to 10 MPa for process work and cogeneration; utility boilers work at about 16 to 18 MPa (drum units) or above the critical pressure (once-through units), and are always of the water-tube type.[^high-pressure] The handout divides the range into low, medium and high pressure *(Agulan L2.0 PS, p. 5)*.

![[9.3-18-low-pressure-boiler.webp|350]]
*A small low-pressure boiler. Agulan L2.1, slide 52.*

### 5.5 Water circulation

> [!info] Natural circulation
> Circulation produced by the difference in density between the cooler water in the unheated down comers and the lighter steam-water mixture in the heated risers. The drums at the top (steam drum) and bottom (water or mud drum) complete the loop *(Agulan L2.1, slide 53)*.
>
> Formula: circulating head $\Delta P = (\rho_{dc} - \rho_{r})\, g\, H$
>
> Units: Pa, with densities in kg/m³, $g$ in m/s², height $H$ of the circuit in m.
>
> Example: see self-check 4.

> [!info] Forced circulation
> Circulation produced by a pump that drives the water through the water-wall tubes *(Agulan L2.1, slide 53)*.

The circulating head depends on the density difference between water and steam, and that difference shrinks as the pressure rises: at 1 MPa saturated water is about 170 times as dense as saturated steam, at 10 MPa about 12 times, at 18 MPa only about 4 times, and at the critical pressure the two are equal. Natural circulation is therefore used up to drum pressures of about 18 to 19 MPa. Above that, the water is pumped (forced circulation) or the drum is dropped altogether and the water is pumped once through the tubes (once-through boilers, the only kind possible above the critical pressure).

> [!info] Circulation ratio
> The ratio of the mass of water circulated through the risers to the mass of steam generated in the same time.
>
> Formula: $\text{CR} = \dfrac{\dot m_{\text{circulated}}}{\dot m_{\text{steam}}}$
>
> Units: dimensionless.
>
> Example: a circulation ratio of 8 means the risers leave with a dryness fraction of $1/8 = 0.125$.

The high-pressure boiler types named in board questions:

| Boiler | Circulation | Distinguishing feature |
|---|---|---|
| La Mont | Forced | A circulating pump takes water from the drum and forces it through the evaporator tubes; circulation ratio of about 8 to 10 |
| Benson | Once-through | No drum; the feed pump forces the water through the tubes, where it passes continuously through economizer, evaporator, and superheater sections, enabling supercritical operation |
| Loeffler | Forced (steam circulation) | The feedwater is evaporated in a drum by superheated steam blown into it, so no water, and none of its dissolved salts, passes through the heated tubes; a steam circulating pump returns the steam to the superheater |
| Velox | Forced | Pressurized furnace; the flue gas flows at very high velocity, giving a very high heat transfer rate; the air compressor is driven by a gas turbine running on the exhaust gas |
| Schmidt-Hartmann | Natural (two circuits) | A closed primary circuit of distilled water, heated in the furnace, evaporates the feedwater in a separate secondary drum; impure feedwater never enters the furnace tubes |

![[9.3-17-la-mont-boiler.webp|450]]
*La Mont boiler: feed pump, steam separating drum, circulating pump, distributing header, radiant evaporator, convective evaporator, superheater, economizer and air preheater. Agulan L2.1, slide 50.*

### 5.6 Application and fuel types

*(Agulan L2.1, slides 54 to 57; Agulan L2.0 PS, p. 5)*

| Criterion | Class | Description |
|---|---|---|
| Application | Stationary | Fixed boilers; the large ones in power plants work at high pressure and are always of the water-tube type |
| | Mobile | Marine, locomotive and portable boilers; also trailer-mounted package boilers that can be moved by road |
| Number of drums | Multi-drum | Water-tube boilers with two or more drums; compact, with high evaporation capacity; common in ships |
| | Single-drum | The usual utility boiler: one steam drum, designed for very high pressures, temperatures and flows |
| Furnace | Single furnace | One furnace |
| | Dual furnace | Two furnaces, as in the Lancashire boiler or large divided-furnace utility boilers |
| Fuel | Gaseous | Natural gas, LPG, refinery and blast-furnace gas |
| | Liquid | Fuel oil (Bunker C) and diesel oil[^petrol] |
| | Solid | Coal, wood and other biomass such as bagasse and rice husk |

---

## 6. Service life

Boiler retirement is governed by pressure-part integrity rather than calendar age alone. On the waterside, calcium and magnesium hardness scale insulates tube walls and causes localized overheating, while dissolved oxygen pits the economizer and drum internals. On the fireside, fly-ash erosion, slagging, and cold-end sulfur corrosion steadily thin the tube walls.

![[9.3-24-boiler-service-life-zones.webp|650]]
*Primary degradation zones that limit steam boiler service life: waterside scaling and pitting, fireside erosion and acid corrosion, and cyclic thermal fatigue.*

The lesson gives the average service life of an industrial boiler as fifteen years, extendable by timely annual maintenance *(Agulan L2.1, slide 58)*. Shell boilers are commonly kept in service 20 to 30 years or more, and utility boilers 30 to 40 years with replacement of pressure parts such as superheater and economizer tubes; a boiler is retired when repair of its pressure parts no longer pays or when it fails inspection.[^boiler-life]

> [!tip] Quick fact
> Well-maintained industrial shell boilers typically last **20 to 30 years**, and utility water-tube boilers last **30 to 40+ years** with periodic tube-section replacement; inspection of the pressure parts governs retirement.

---

## 7. Performance of steam generators

Capote & Mandawe set out the performance of a boiler as fourteen quantities *(pp. 421 to 424)*; Mallare Deck 2 presents the same list *(slides 25 to 30)*. All of them rest on one energy balance on the boiler as a control volume.

![[9.3-19-boiler-energy-boundary.webp|500]]
*The boiler as a control volume: fuel, feedwater, returning condensate and electricity (for auxiliaries) enter; steam (vapor), blowdown, flue gas and heat losses leave. Agulan L2.1, slide 60.*

**Notation.** $\dot m_s$ steam generated (kg/h); $\dot m_f$ fuel burned (kg/h); $Q_h$ higher heating value of the fuel (kJ/kg); $h_s$ enthalpy of the steam leaving; $h_f$ enthalpy of the feedwater entering (kJ/kg). For compressed-liquid feedwater, $h_f$ is taken as the saturated-liquid enthalpy at the feedwater temperature.

### 7.1 Heat supplied and boiler horsepower

> [!info] 1. Heat supplied by the fuel
> The heat that the fuel would release on complete combustion, based on its higher heating value *(Capote & Mandawe p. 421; Mallare Deck 2, slide 25)*.
>
> Formula: $Q_s = \dot m_f\, Q_h$
>
> Units: kJ/h (with $\dot m_f$ in kg/h and $Q_h$ in kJ/kg).

> [!info] 2. Boiler heating surface
> The total area through which the hot gases and the water exchange heat, measured on the side in contact with the gases *(Capote & Mandawe p. 422; Mallare Deck 2, slide 26)*.
>
> Formula (horizontal return tubular fire-tube boiler, HRT): $HS = \tfrac12 A_1 + A_2 + \tfrac23 A_3 - A_4$[^hrt-grouping]
>
> where $A_1 = \pi D L$ is the shell area; $A_2 = \pi d_i L n$ is the inside area of all the tubes; $A_3 = \pi D^2/4$ is the area of the rear head; $A_4 = \pi d_o^2 n/4$ is the area of the tube holes in the head. $D$ is the shell diameter, $L$ the tube (shell) length, $n$ the number of tubes, $d_i$ and $d_o$ the inside and outside tube diameters, $d_i = d_o - 2t$.
>
> Units: m².

The coefficients describe which parts of an HRT boiler the gases actually touch. The shell is set in brickwork with the fire beneath it, so only its **lower half** is swept by the gases. The gases return from the rear to the front **through all the tubes**, so their whole inside area counts. At the rear head the gases turn; the part of the head below the water line, about **two thirds** of it, is heating surface, and the tube holes, all of which lie in that part, are subtracted.

> [!info] 3. Rated boiler horsepower
> The manufacturer's rating of the boiler, fixed by its heating surface *(Capote & Mandawe p. 422; Mallare Deck 2, slide 26)*.
>
> Formula: $\text{Rated Bo.hp} = \dfrac{HS}{0.91}$ (water-tube); $\quad \text{Rated Bo.hp} = \dfrac{HS}{1.1}$ (fire-tube)
>
> Units: hp, with $HS$ in m².
>
> Example: the two constants are the old rating rules of 10 ft² of heating surface per boiler horsepower for water-tube boilers and 12 ft² for fire-tube boilers. 12 ft² converts to 1.1 m²; 10 ft² converts to 0.93 m², and the reviewers' 0.91 m² is slightly below the exact conversion.

> [!info] 4. Developed boiler horsepower
> The heat actually absorbed by the water and steam, expressed in boiler horsepower *(Capote & Mandawe p. 422; Mallare Deck 2, slide 27)*.
>
> Formula: $\text{Developed Bo.hp} = \dfrac{\dot m_s\,(h_s - h_f)}{35{,}322}$
>
> Units: hp, with $\dot m_s$ in kg/h and enthalpies in kJ/kg; $1\ \text{Bo.hp} = 35{,}322\ \text{kJ/h}$.
>
> Example: one boiler horsepower is the evaporation of 15.65 kg/h (34.5 lb/h) of water from and at 100 °C: $15.65 \times 2257 = 35{,}322\ \text{kJ/h}$, about 9.81 kW.

> [!info] 5. Percent rating
> The ratio of the developed to the rated boiler horsepower *(Capote & Mandawe p. 423; Mallare Deck 2, slide 27)*.
>
> Formula: $\text{Percent rating} = \dfrac{\text{Developed Bo.hp}}{\text{Rated Bo.hp}} \times 100\ \%$
>
> Example: a percent rating above 100 % means the boiler is developing more than its rated output, which is common: the rated horsepower is a conservative sizing figure, rather than an upper limit.

> [!info] 6. ASME evaporation units
> The heat output of the boiler, the rate at which heat is transferred to the water and steam *(Capote & Mandawe p. 423; Mallare Deck 2, slide 27)*.
>
> Formula: $\text{ASME evaporation units} = \dot m_s\,(h_s - h_f)$
>
> Units: kJ/h.

> [!example] Worked Example 1. Heating surface and rated horsepower of an HRT boiler
> A horizontal return tubular boiler has a shell 1.8 m in diameter and 5.5 m long, with 80 tubes of 89 mm outside diameter and 3.2 mm wall thickness. Find the heating surface and the rated boiler horsepower.
>
> **Given:** $D = 1.8\ \text{m}$, $L = 5.5\ \text{m}$, $n = 80$, $d_o = 0.089\ \text{m}$, $t = 0.0032\ \text{m}$
>
> $d_i = d_o - 2t = 0.089 - 2(0.0032) = 0.0826\ \text{m}$
>
> $A_1 = \pi D L = \pi(1.8\ \text{m})(5.5\ \text{m}) = 31.102\ \text{m}^2$
>
> $A_2 = \pi d_i L n = \pi(0.0826\ \text{m})(5.5\ \text{m})(80) = 114.178\ \text{m}^2$
>
> $A_3 = \dfrac{\pi D^2}{4} = \dfrac{\pi(1.8\ \text{m})^2}{4} = 2.5447\ \text{m}^2$
>
> $A_4 = \dfrac{\pi d_o^2 n}{4} = \dfrac{\pi(0.089\ \text{m})^2(80)}{4} = 0.4977\ \text{m}^2$
>
> $HS = \tfrac12 A_1 + A_2 + \tfrac23 A_3 - A_4$
>
> $HS = \tfrac12(31.102) + 114.178 + \tfrac23(2.5447) - 0.4977$
>
> $HS = 15.551 + 114.178 + 1.696 - 0.498$
>
> $HS = 130.93\ \text{m}^2$
>
> $\text{Rated Bo.hp} = \dfrac{HS}{1.1} = \dfrac{130.93}{1.1}$
>
> $\text{Rated Bo.hp} = 119.0\ \text{hp}$
>
> > [!success] Answer
> > $HS = 130.93\ \text{m}^2$; rated boiler horsepower $= 119.0\ \text{hp}$.
>
> The inside surface of the tubes is 87 % of the total. The shell and the head together contribute little, which is why fire-tube boilers are built with as many tubes as the shell will hold.

> [!example] Worked Example 2. Rating and equivalent evaporation (Sample Problem 1)
> A steam generator having 153.4 m² of heating surface has a steaming capacity of 6800 kg/h. Steam is generated at 1.75 MPa and 250 °C from feedwater at 138 °C. Determine (a) the manufacturer's rated boiler horsepower, (b) the operating (developed) boiler horsepower, (c) the percent rating, and (d) the equivalent evaporation *(Agulan L2.0 PS, p. 14; Mallare Deck 2, Example 1)*.
>
> **Feedwater enthalpy**, saturated liquid at 138 °C (Table A-4):
>
> | $T$ (°C) | $h_f$ (kJ/kg) |
> |---|---|
> | 135 | 567.75 |
> | **138** | **580.60** |
> | 140 | 589.16 |
>
> Interpolation factor: $f = \dfrac{138 - 135}{140 - 135} = 0.6$
>
> $h_f = 567.75 + (0.6)(589.16 - 567.75) = 580.60\ \text{kJ/kg}$
>
> **Steam enthalpy**, superheated at 250 °C (Table A-6):
>
> | $P$ (MPa) | $h$ at 250 °C (kJ/kg) |
> |---|---|
> | 1.6 | 2919.9 |
> | **1.75** | **2913.75** |
> | 1.8 | 2911.7 |
>
> Interpolation factor: $f = \dfrac{1.75 - 1.6}{1.8 - 1.6} = 0.75$
>
> $h_s = 2919.9 + (0.75)(2911.7 - 2919.9) = 2913.75\ \text{kJ/kg}$
>
> $h_s - h_f = 2913.75 - 580.60 = 2333.15\ \text{kJ/kg}$
>
> **(a) Rated boiler horsepower** (water-tube)[^ps1-type]
>
> $\text{Rated Bo.hp} = \dfrac{HS}{0.91} = \dfrac{153.4}{0.91} = 168.57\ \text{hp}$
>
> **(b) Developed boiler horsepower**
>
> $\dot m_s(h_s - h_f) = (6800\ \text{kg/h})(2333.15\ \text{kJ/kg}) = 15{,}865{,}420\ \text{kJ/h}$
>
> $\text{Developed Bo.hp} = \dfrac{15{,}865{,}420\ \text{kJ/h}}{35{,}322\ \text{kJ/h·hp}}$
>
> $\text{Developed Bo.hp} = 449.17\ \text{hp}$
>
> **(c) Percent rating**
>
> $\text{Percent rating} = \dfrac{449.165}{168.571} \times 100\ \%$
>
> $\text{Percent rating} = 266.45\ \%$
>
> **(d) Equivalent evaporation**
>
> $FE = \dfrac{h_s - h_f}{2257} = \dfrac{2333.15}{2257} = 1.03374$
>
> $\dot m_e = \dot m_s \times FE = (6800\ \text{kg/h})(1.03374)$
>
> $\dot m_e = 7029.4\ \text{kg/h}$
>
> > [!success] Answer
> > (a) 168.57 hp; (b) 449.17 hp; (c) 266.45 %; (d) 7029.4 kg/h from and at 100 °C.

> [!tip] Quick fact
> - **Rated** horsepower comes from the heating surface; **developed** horsepower from the steam produced. A percent rating over 100 % is normal.
> - Heating surface per rated horsepower: **0.91 for water-tube, 1.1 for fire-tube**.

> [!example] Worked Example A1. Steam rate from the percent rating (ALCO)
> The percent rating of a water-tube boiler is 200 %, the factor of evaporation is 1.08 and the heating surface is 256 m². Find the rate of evaporation. *(ALCO, Boilers No. 5, pp. 124 to 125)*
>
> **Rated boiler horsepower** (water-tube, 0.91 m² per boiler horsepower)
>
> $\text{Rated Bo.hp} = \dfrac{HS}{0.91} = \dfrac{256}{0.91} = 281.32\ \text{hp}$
>
> **Developed boiler horsepower** from the percent rating
>
> $\text{Percent rating} = \dfrac{\text{Developed Bo.hp}}{\text{Rated Bo.hp}} \Rightarrow \text{Developed Bo.hp} = (2.00)(281.32) = 562.64\ \text{hp}$
>
> **Steam rate.** From $\text{Developed Bo.hp} = \dfrac{\dot m_s(h_s - h_f)}{35{,}322}$ and $h_s - h_f = FE \times 2257$:
>
> $\dot m_s = \dfrac{(562.64)(35{,}322)}{(1.08)(2257)} = 8153.0\ \text{kg/h}$
>
> > [!success] Answer
> > 8153 kg/h (choice A, 8153.02).
>
> The "evaporation" asked is the actual steam rate. From and at 100 °C it would be $\dot m_s \times FE = 8805$ kg/h; the stem says "the rate of evaporation" and the choices show the actual figure.

> [!example] Worked Example A2. Heating value and developed horsepower of a saturated-steam boiler (ALCO, ME Board Apr. 1984)
> A boiler operating at 11 kg/cm² is required to generate a minimum of 50,000 kg/h of saturated steam. Feedwater enters the boiler at 80 °C. The furnace is designed to fire coal at an average rate of 4800 kg/h and the boiler efficiency is 85 %. Compute (a) the minimum heating value of the local coal and (b) the developed boiler horsepower. *(ALCO, Boilers No. 14 and No. 15, pp. 130 to 132)*[^kgcm2]
>
> **Pressure.** $P = (11)\dfrac{101.325}{1.033} = 1079\ \text{kPa} = 1.079\ \text{MPa}$ (gage ignored: the stem gives "11 kg/cm²" and the book reads the steam table at this value).
>
> **Table values printed in the book:** saturated steam at 1.0791 MPa, $h_s = h_g = 2781\ \text{kJ/kg}$; feedwater at 80 °C, $h_f = 334.91\ \text{kJ/kg}$.
>
> **(a) Heating value**
>
> $\eta_b = \dfrac{\dot m_s(h_s - h_f)}{\dot m_f Q_h} \Rightarrow Q_h = \dfrac{(50{,}000)(2781 - 334.91)}{(0.85)(4800)}$
>
> $Q_h = 29{,}977\ \text{kJ/kg}$
>
> **(b) Developed boiler horsepower**
>
> $\text{Developed Bo.hp} = \dfrac{(50{,}000)(2446.09)}{35{,}322} = 3462.6\ \text{hp}$
>
> > [!success] Answer
> > (a) 29,977 kJ/kg (choice B); (b) 3462.56 hp (choice A).

> [!tip] Quick fact (ALCO boiler rating conventions)
> - **Percent rating = developed ÷ rated.** A rating of 200 % means the boiler delivers twice its rated horsepower; the developed horsepower is rated times the percent.
> - **FE hides the steam table.** $\dot m_s(h_s - h_f) = \dot m_s \times FE \times 2257$, so a stem that gives FE needs no table.
> - **Gravitational pressure:** ALCO converts with $1\ \text{kg/cm}^2 = 101.325/1.033 = 98.09$ kPa; Appendix A uses 98.0665. The board boiler horsepower (35,322 kJ/h), heating-surface constants (0.91 and 1.1 m²) and 2257 kJ/kg latent heat match this pack; foreign texts give 33,475 Btu/h (35,318 kJ/h) and 0.93 m² (10 ft²), a 0.01 % difference in Bo.hp.

### 7.2 Evaporation and economy

> [!info] 7. Factor of evaporation
> The heat actually absorbed per kilogram of steam divided by 2257 kJ/kg, the latent heat of vaporization **from and at 100 °C** *(Capote & Mandawe p. 423; Mallare Deck 2, slide 28)*.
>
> Formula: $FE = \dfrac{h_s - h_f}{2257}$
>
> Units: dimensionless.
>
> Example: $FE = 1.0337$ in Worked Example 2; each kilogram of steam there absorbed 3.4 % more heat than evaporating one kilogram of water from and at 100 °C.

"From and at 100 °C" means feedwater supplied **at** 100 °C and evaporated **at** 100 °C (atmospheric pressure), so that each kilogram needs exactly the latent heat, 2257 kJ/kg. Boilers working at different pressures, steam temperatures and feedwater temperatures are compared on this common basis.

> [!info] 8. Equivalent evaporation
> The mass of water that the same heat would evaporate from and at 100 °C *(Capote & Mandawe p. 423; Mallare Deck 2, slide 28)*.
>
> Formula: $\dot m_e = \dot m_s \times FE = \dfrac{\dot m_s(h_s - h_f)}{2257}$
>
> Units: kg/h.

> [!info] 9. Actual specific evaporation (boiler economy)
> The mass of steam generated per unit mass of fuel burned *(Capote & Mandawe p. 423; Mallare Deck 2, slide 29)*.
>
> Formula: $\text{Boiler economy} = \dfrac{\dot m_s}{\dot m_f}$
>
> Units: kg steam per kg fuel.

> [!info] 10. Equivalent specific evaporation
> The boiler economy reduced to the from-and-at-100 °C basis *(Capote & Mandawe p. 423; Mallare Deck 2, slide 29)*.
>
> Formula: $\text{Equivalent specific evaporation} = \dfrac{\dot m_s}{\dot m_f} \times FE$
>
> Units: kg steam (from and at 100 °C) per kg fuel.

> [!example] Worked Example 3. Heat contributed by each heating surface (Sample Problem 2)
> A steam generator equipped with a superheater and an economizer receives feedwater at 141 °C. After a temperature rise to 163 °C in the economizer, the water enters the boiler and is evaporated at 4.5 MPa, 97 % dry. It then passes through the superheater and leaves at 4.4 MPa and 480 °C. What percentage of the total heat does each surface contribute? *(Agulan L2.0 PS, p. 14; Mallare Deck 2, Example 2)*
>
> **State 1, feedwater entering the economizer**, 141 °C (Table A-4):
>
> | $T$ (°C) | $h_f$ (kJ/kg) |
> |---|---|
> | 140 | 589.16 |
> | **141** | **593.46** |
> | 145 | 610.64 |
>
> $f = \dfrac{141 - 140}{145 - 140} = 0.2$; $\quad h_1 = 589.16 + (0.2)(21.48) = 593.46\ \text{kJ/kg}$
>
> **State 2, water entering the boiler**, 163 °C (Table A-4):
>
> | $T$ (°C) | $h_f$ (kJ/kg) |
> |---|---|
> | 160 | 675.47 |
> | **163** | **688.53** |
> | 165 | 697.24 |
>
> $f = \dfrac{163 - 160}{165 - 160} = 0.6$; $\quad h_2 = 675.47 + (0.6)(21.77) = 688.53\ \text{kJ/kg}$
>
> **State 3, wet steam leaving the boiler**, 4.5 MPa, $x = 0.97$ (Table A-5):
>
> | $P$ (kPa) | $h_f$ | $h_{fg}$ |
> |---|---|---|
> | 4000 | 1087.4 | 1713.5 |
> | **4500** | **1120.95** | **1676.60** |
> | 5000 | 1154.5 | 1639.7 |
>
> $f = \dfrac{4500 - 4000}{5000 - 4000} = 0.5$
>
> $h_3 = h_f + x\,h_{fg} = 1120.95 + (0.97)(1676.60)$
>
> $h_3 = 2747.25\ \text{kJ/kg}$
>
> **State 4, superheated steam**, 4.4 MPa and 480 °C (Table A-6, double interpolation):
>
> | $T$ (°C) | $h$ at 4.0 MPa | $h$ at 4.5 MPa |
> |---|---|---|
> | 450 | 3331.2 | 3324.2 |
> | **480** | **3400.08** | **3393.92** |
> | 500 | 3446.0 | 3440.4 |
>
> Temperature factor: $f_T = \dfrac{480 - 450}{500 - 450} = 0.6$
>
> Pressure factor: $f_P = \dfrac{4.4 - 4.0}{4.5 - 4.0} = 0.8$
>
> $h_4 = 3400.08 + (0.8)(3393.92 - 3400.08)$
>
> $h_4 = 3395.15\ \text{kJ/kg}$
>
> **Heat added in each surface**, per kilogram of steam
>
> $q_{\text{total}} = h_4 - h_1 = 3395.15 - 593.46 = 2801.69\ \text{kJ/kg}$
>
> $q_{\text{econ}} = h_2 - h_1 = 688.53 - 593.46 = 95.07\ \text{kJ/kg}$
>
> $q_{\text{boiler}} = h_3 - h_2 = 2747.25 - 688.53 = 2058.72\ \text{kJ/kg}$
>
> $q_{\text{SH}} = h_4 - h_3 = 3395.15 - 2747.25 = 647.90\ \text{kJ/kg}$
>
> **Percentages**
>
> $\text{Economizer} = \dfrac{95.07}{2801.69} \times 100\ \% = 3.39\ \%$
>
> $\text{Boiler} = \dfrac{2058.72}{2801.69} \times 100\ \% = 73.48\ \%$
>
> $\text{Superheater} = \dfrac{647.90}{2801.69} \times 100\ \% = 23.13\ \%$
>
> > [!success] Answer
> > Economizer 3.39 %; boiler 73.48 %; superheater 23.13 %.[^ps2-props]
>
> About three quarters of the heat goes into evaporation in the boiler proper. The economizer's share is small, but its heat is taken from flue gas that would otherwise have gone up the stack.

> [!example] Worked Example 4. Coal consumption of two boilers (Sample Problem 3)
> Two boilers are operating steadily on 91,000 kg of coal contained in a bunker. One boiler produces 1591 kg of steam per hour at a factor of evaporation of 1.2 and an efficiency of 65 %; the other produces 1364 kg/h at a factor of evaporation of 1.15 and an efficiency of 60 %. How many hours will the coal in the bunker run the boilers if its heating value is 7590 kcal/kg? *(Agulan L2.0 PS, p. 14; Mallare Deck 2, Example 3)*
>
> **Heating value**, with $1\ \text{kcal} = 4.1868\ \text{kJ}$:
>
> $Q_h = (7590\ \text{kcal/kg})(4.1868\ \text{kJ/kcal}) = 31{,}777.81\ \text{kJ/kg}$
>
> **Boiler 1.** Since $FE = (h_s - h_f)/2257$, the heat absorbed is $\dot m_s \times FE \times 2257$.
>
> $\dot m_{s1}(h_s - h_f)_1 = (1591\ \text{kg/h})(1.2)(2257\ \text{kJ/kg}) = 4{,}309{,}064.4\ \text{kJ/h}$
>
> $\dot m_{f1} = \dfrac{\dot m_{s1}(h_s - h_f)_1}{\eta_1 Q_h}$
>
> $\dot m_{f1} = \dfrac{4{,}309{,}064.4\ \text{kJ/h}}{(0.65)(31{,}777.81\ \text{kJ/kg})}$
>
> $\dot m_{f1} = 208.62\ \text{kg/h}$
>
> **Boiler 2**
>
> $\dot m_{s2}(h_s - h_f)_2 = (1364\ \text{kg/h})(1.15)(2257\ \text{kJ/kg}) = 3{,}540{,}330.2\ \text{kJ/h}$
>
> $\dot m_{f2} = \dfrac{3{,}540{,}330.2\ \text{kJ/h}}{(0.60)(31{,}777.81\ \text{kJ/kg})}$
>
> $\dot m_{f2} = 185.68\ \text{kg/h}$
>
> **Time to empty the bunker**
>
> $\dot m_{f,\text{total}} = 208.62 + 185.68 = 394.30\ \text{kg/h}$
>
> $t = \dfrac{91{,}000\ \text{kg}}{394.30\ \text{kg/h}}$
>
> $t = 230.8\ \text{h}$
>
> > [!success] Answer
> > The coal lasts about 230.8 hours (9.6 days).[^ps3-arith]
>
> A problem that gives the factor of evaporation instead of the steam and feedwater states needs no steam table: $\dot m_s \times FE \times 2257$ is the heat absorbed.

> [!tip] Quick fact
> - 2257 kJ/kg "from and at 100 °C" is the reference for FE and equivalent evaporation; $1\ \text{Bo.hp} = 35{,}322\ \text{kJ/h} = 15.65 \times 2257$.
> - Feedwater enthalpy is the saturated-liquid enthalpy at the **feedwater temperature**, not $h_f$ at the boiler pressure.

### 7.3 Boiler efficiencies

> [!info] 11. Boiler efficiency (overall thermal efficiency of the boiler)
> The measure of the ability of a boiler to transfer the heat released by the fuel to the water and steam *(Capote & Mandawe p. 424; Mallare Deck 2, slide 29)*.
>
> Formula (with reheater and blowdown): $\eta_b = \dfrac{\dot m_s(h_s - h_f) + \dot m_{rs}(h_{ro} - h_{ri}) + \dot m_{bo}(h_{bo} - h_f)}{\dot m_f\, Q_h}$
>
> Formula (no reheater, no blowdown): $\eta_b = \dfrac{\dot m_s(h_s - h_f)}{\dot m_f\, Q_h}$
>
> where $\dot m_{rs}$ is the reheated steam, entering the reheater at $h_{ri}$ and leaving at $h_{ro}$; $\dot m_{bo}$ is the water blown down, which enters as feedwater at $h_f$ and leaves as saturated liquid at boiler pressure, $h_{bo}$.
>
> Units: dimensionless (%).

> [!info] 12. Net boiler efficiency
> The boiler efficiency after deducting the energy consumed by the boiler's own accessories: fans, pulverizers, feed pumps and soot blowers *(Capote & Mandawe p. 424; Mallare Deck 2, slide 30)*.
>
> Formula: $\eta_{b,\text{net}} = \dfrac{\dot m_s(h_s - h_f) - E_{\text{acc}}}{\dot m_f\, Q_h}$
>
> Units: dimensionless, with $E_{\text{acc}}$ in the same units as the heat terms (kJ/h).

> [!info] 13. Boiler and furnace efficiency
> The efficiency based on the heat actually released in the furnace: the heating value of the combustible carried out unburned in the ash or refuse is deducted from the heat supplied *(Capote & Mandawe p. 424; Mallare Deck 2, slide 30)*.
>
> Formula: $\eta_{bf} = \dfrac{\dot m_s(h_s - h_f)}{\dot m_f\, Q_h - \dot m_{\text{ash}}\, Q_{\text{ash}}}$
>
> where $\dot m_{\text{ash}}$ is the ash or refuse removed (kg/h) and $Q_{\text{ash}}$ its heating value (kJ/kg).

> [!info] 14. Grate efficiency
> The fraction of the fuel's heating value that is released on the grate, that is, not lost as unburned carbon in the refuse *(Capote & Mandawe p. 424; Mallare Deck 2, slide 30)*.
>
> Formula: $\eta_{\text{grate}} = 1 - \dfrac{m_c\, Q_c}{Q_h}$
>
> where $m_c$ is the carbon (combustible) in the refuse per kilogram of fuel and $Q_c$ its heating value (kJ/kg).
>
> Example: see Worked Example 7, part (g).

The four efficiencies share the numerator and differ in what they charge to the boiler. The net efficiency charges it for its own auxiliary power; the boiler and furnace efficiency excuses it for fuel that never burned; the grate efficiency looks only at the combustion equipment. A problem signals which one it wants by the data it gives.

> [!example] Worked Example 5. Boiler efficiency with reheater and blowdown
> A utility boiler generates 100,000 kg/h of steam at $h_s = 3450\ \text{kJ/kg}$ from feedwater at $h_f = 1000\ \text{kJ/kg}$. It reheats 90,000 kg/h of steam from 2980 to 3540 kJ/kg, and blows down 2000 kg/h of water, which leaves as saturated liquid at $h_{bo} = 1600\ \text{kJ/kg}$. It burns 12,000 kg/h of coal of 30,000 kJ/kg. Find the boiler efficiency.
>
> **Heat absorbed**
>
> $\dot m_s(h_s - h_f) = (100{,}000)(3450 - 1000) = 245{,}000{,}000\ \text{kJ/h}$
>
> $\dot m_{rs}(h_{ro} - h_{ri}) = (90{,}000)(3540 - 2980) = 50{,}400{,}000\ \text{kJ/h}$
>
> $\dot m_{bo}(h_{bo} - h_f) = (2000)(1600 - 1000) = 1{,}200{,}000\ \text{kJ/h}$
>
> Sum $= 296{,}600{,}000\ \text{kJ/h}$
>
> **Heat supplied**
>
> $\dot m_f Q_h = (12{,}000\ \text{kg/h})(30{,}000\ \text{kJ/kg}) = 360{,}000{,}000\ \text{kJ/h}$
>
> **Efficiency**
>
> $\eta_b = \dfrac{296{,}600{,}000}{360{,}000{,}000}$
>
> $\eta_b = 0.8239$
>
> > [!success] Answer
> > $\eta_b = 82.39\ \%$
>
> Leaving out the reheater would give $245/360 = 68.1\ \%$, fourteen points too low. In a reheat boiler about one sixth of the useful heat goes into the reheater.

> [!tip] Quick fact
> Boiler efficiency is based on the **higher heating value**. Reheat and blowdown belong in the numerator when they are given.

> [!example] Worked Example A3. Net boiler efficiency with the power of the auxiliaries (ALCO)
> The ASME evaporation units of a boiler are 24,827,000 kJ/h. The boiler auxiliaries consume 1.5 MW. What is the net boiler efficiency if the heat generated by the fuel is 30,000,000 kJ/h? *(ALCO, Boilers No. 7, pp. 125 to 126)*[^b7-units]
>
> The ASME evaporation units are the heat absorbed by the water and steam, $\dot m_s(h_s - h_f)$, in kJ/h (Section 7.1, item 6). Put all three quantities in kW:
>
> $\dfrac{24{,}827{,}000}{3600} = 6896.4\ \text{kW}$; $\quad \dfrac{30{,}000{,}000}{3600} = 8333.3\ \text{kW}$
>
> $\eta_{net} = \dfrac{6896.4 - 1500}{8333.3} = 0.6476$
>
> > [!success] Answer
> > 64.76 %, the choice "64.75 %".
>
> The gross efficiency is $6896.4/8333.3 = 82.8\ \%$. The auxiliary power is subtracted from the output, as in the net boiler efficiency formula.

> [!example] Worked Example A4. Overall efficiency with blowdown (ALCO)
> A steam boiler generating 7.1 kg/s of 4.137 MPa and 426.7 °C steam is continuously blown down at 0.31 kg/s. Feedwater enters the economizer at 148.9 °C. The furnace burns 0.75 kg of coal per second of 30,470.6 kJ/kg higher heating value. Calculate the overall thermal efficiency of the steam boiler. *(ALCO, Boilers No. 16, p. 132)*
>
> **Table values printed in the book**
>
> Steam: $h_s = 3274.1\ \text{kJ/kg}$. Feedwater at 148.9 °C: $h_f = 629.87\ \text{kJ/kg}$. Blowdown (saturated liquid at the drum pressure): $h_{bo} = 1097.02\ \text{kJ/kg}$.
>
> **Flows.** Feedwater = steam + blowdown $= 7.1 + 0.31 = 7.41\ \text{kg/s}$.
>
> **Heat absorbed**
>
> $\dot m_s h_s + \dot m_{bo} h_{bo} - \dot m_{fw} h_f = 23{,}246.1 + 340.1 - 4667.3 = 18{,}918.9\ \text{kW}$
>
> $\eta_b = \dfrac{18{,}918.9}{(0.75)(30{,}470.6)} = \dfrac{18{,}918.9}{22{,}853.0} = 0.8279$
>
> > [!success] Answer
> > 82.79 % (book 82.78 %, choice C).
>
> This is the boiler efficiency formula with the blowdown term (Section 7.3), written as a plain energy balance. Dropping the blowdown flow altogether (steam only, $7.1(3274.1 - 629.87)$) gives 82.15 %.

> [!example] Worked Example A6. Coal burned from a four-hour test in English units (ALCO, ME Board Apr. 1997)
> A steam boiler on test generates 885,000 lb of steam in a 4-hour period. The average steam pressure is 400 psia and the average steam temperature 700 °F; the average feedwater temperature is 280 °F. The boiler efficiency for the period is 82.5 % and the coal has a heating value of 13,850 Btu/lb as fired. Find the average amount of coal burned in short tons per hour. *(ALCO, Boilers No. 18, p. 133)*[^b18-tables]
>
> **Table values printed in the book:** 400 psia and 700 °F, $h_2 = 1362.7\ \text{Btu/lb}$; 280 °F, $h_1 = 249.1\ \text{Btu/lb}$.
>
> $\dot m_s = \dfrac{885{,}000}{4} = 221{,}250\ \text{lb/h}$
>
> $\dot m_f = \dfrac{\dot m_s(h_2 - h_1)}{\eta_b Q_h} = \dfrac{(221{,}250)(1362.7 - 249.1)}{(0.825)(13{,}850)} = 21{,}563\ \text{lb/h}$
>
> $\dfrac{21{,}563}{2000} = 10.78\ \text{short tons/h}$
>
> > [!success] Answer
> > 10.78 short tons/h (the nearest choice is B, 10.75).

**Short checks** *(ALCO Boilers)*

| ALCO item (page) | Question in brief | Answer | Note |
|---|---|---|---|
| Boilers No. 1 (p. 123) | Water-tube boiler, 200 m² heating surface; rated horsepower | $200/0.91 = 219.78$ hp | |
| No. 2 (p. 123) | Fire-tube boiler, 500 hp; heating surface | $(500)(1.1) = 550$ m² | |
| No. 3 (pp. 123 to 124) | Water-tube, 500 m², developed 825 hp; percent rating | $825/549.45 = 150.15$ % | Rated $= 500/0.91 = 549.45$ hp |
| No. 4 (p. 124) | Factor of evaporation 1.1, steam 0.79 kg/s; developed horsepower | $(0.79)(3600)(2257)(1.1)/35{,}322 = 199.9$ hp | |
| No. 6 (p. 125) | Actual specific evaporation 10, factor of evaporation 1.05, 30,000 kJ/kg | $10(2257)(1.05)/30{,}000 = 79$ % | |
| No. 8 (p. 126) | 100,000 kg of coal, boilers burning 150 and 200 kg/h | $100{,}000/350 = 285.7$ h = 11.9 days | Rates add; the book prints "100,00/350" |
| No. 11 (pp. 128 to 129) | Two boilers on a 91,000 kg bunker | 230.8 h | Worked Example 4 above |
| No. 12 (pp. 129 to 130) | Boiler, economizer and superheater, 50 t/h, 5 MPa feed at 120 °C, 4.5 MPa and 320 °C, 30,000 kJ/kg coal, 85 % | 4.889 t/h | $h_s = 3000.6$, $h_f = 507.09$ |
| No. 13 (p. 130) | 1000 kg/h, FE 1.3, 18,400 kcal/kg, 50,000 kg coal; hours | 853.4 h | [^b13] |
| No. 17 (pp. 132 to 133) | 23.5 kg/s steam at 5 MPa and 400 °C, feed 145 °C, coal 2.75 kg/s of 25,102 kJ/kg | $23.5(3195.7 - 610.63)/(2.75 \times 25{,}102) = 88$ % | Overall: feedwater to superheated steam |
| No. 19 (p. 134) | 401,430 kg in 4 h, 2750 kPa and 370 °C, feed 138 °C, 82.5 %, 32,200 kJ/kg | 9771 kg/h of coal | $h_s = 3166.9$, $h_f = 580.54$ |

> [!example] Worked Example 8. Boiler efficiency from specific evaporation and FE (PIPE Day 7)
> The heating value of fuel supplied in a boiler is 40,000 kJ/kg. If the factor of evaporation is 1.10 and the actual specific evaporation is 10 kg steam/kg fuel, find the boiler efficiency. *(PIPE Day 7, p. 4; PtPx 5, p. 4)*
>
> **Basis.** Direct efficiency relation in terms of actual specific evaporation ($\text{ASE} = \dot m_s / \dot m_f$) and factor of evaporation ($FE = (h_s - h_f)/2257$).
>
> **Boiler efficiency**
> $\eta_b = \dfrac{\dot m_s(h_s - h_f)}{\dot m_f Q_h} = \dfrac{(\text{ASE})(FE \times 2257)}{Q_h}$
> $\eta_b = \dfrac{(10)(1.10)(2257)}{40{,}000} = 0.620675$
>
> > [!success] Answer
> > $\eta_b = 62.07\ \%$

> [!example] Worked Example 9. Water rate and developed Bo.hp of an API fuel-oil auxiliary boiler (PIPE Day 7)
> An auxiliary boiler produces steam at 0.80 MPa and 98 % dry from feedwater at 43 °C. The fuel calorific value equals that of a $25^\circ\text{API}$ fuel oil burned at 1.2 metric tons per day, at a boiler efficiency of 70 %. Using $h_f = 721\ \text{kJ/kg}$ and $h_{fg} = 2048\ \text{kJ/kg}$ at 800 kPa, find (a) the steam rate in kg/h and (b) the developed boiler horsepower. *(PIPE Day 7, p. 4; PtPx 5, p. 4)*[^day7-api]
>
> **Basis.** Cragoe higher heating value formula $Q_h = 41{,}130 + 139.6({}^\circ\text{API})\ \text{kJ/kg}$; feedwater enthalpy $h_{fw} = c_p t_{fw}$ with $c_p = 4.187\ \text{kJ/kg}\cdot\text{K}$ (steam-table $h_f(43\ ^\circ\text{C}) = 180.17\ \text{kJ/kg}$ gives the same 4-significant-figure result).
>
> **Step 1. Steam and feedwater enthalpies**
> $h_s = h_f + x\,h_{fg} = 721 + 0.98(2048) = 2728.04\ \text{kJ/kg}$
> $h_{fw} = 4.187(43) = 180.04\ \text{kJ/kg}$
>
> **Step 2. Fuel heating value and hourly fuel rate**
> $Q_h = 41{,}130 + 139.6(25) = 44{,}620\ \text{kJ/kg}$
> $\dot m_f = \dfrac{1.2\ \text{t/day} \times 1000\ \text{kg/t}}{24\ \text{h/day}} = 50.0\ \text{kg/h}$
>
> **Step 3. Steam water rate from boiler efficiency**
> $\dot m_s = \dfrac{\eta_b\,\dot m_f\,Q_h}{h_s - h_{fw}}$
> $\dot m_s = \dfrac{0.70(50.0)(44{,}620)}{2728.04 - 180.04} = 612.91\ \text{kg/h}$
>
> **Step 4. Developed boiler horsepower**
> $\text{Developed Bo.hp} = \dfrac{\dot m_s(h_s - h_{fw})}{35{,}322} = \dfrac{0.70(50.0)(44{,}620)}{35{,}322} = 44.213\ \text{hp}$
>
> > [!success] Answer
> > (a) $\dot m_s = 612.9\ \text{kg/h}$
> > (b) $\text{Developed Bo.hp} = 44.21\ \text{hp}$

> [!tip] Quick fact (ALCO boiler efficiency items)
> - **Net efficiency:** subtract the auxiliary power from the heat output, with both in kW or both in kJ/h (1 kW = 3600 kJ/h).
> - **Blowdown:** the feedwater flow is steam plus blowdown, and the blowdown carries its own enthalpy out.
> - **Steam tables:** ALCO uses Keenan-Keyes style SI values (Nos. 12 to 19) and Btu/lb tables (No. 18); the method is the same, and the last digit may differ slightly with the table in the exam.

---

## 8. The boiler energy balance

### 8.1 Energy balance and audit methods

A boiler energy audit accounts for every unit of the fuel's heat. It is the first law applied to the boiler as a control volume *(Mallare Deck 2, slide 32)*:

$$\text{Heat supplied by the fuel} = \text{Heat absorbed by the water and steam} + \text{Heat losses}$$

![[9.3-20-boiler-energy-flows.webp|500]]
*Energy flows of a boiler: fuel input (100 %), steam output, and the losses to flue gas, surface, blowdown and bottom ash. Mallare Deck 2, slide 32.*

The boiler efficiency can be found in two ways *(Mallare Deck 2, slides 33 to 35)*:

| | Direct method (input-output) | Indirect method (heat loss) |
|---|---|---|
| Measures | Steam output and fuel input | Each heat loss |
| Formula | $\eta_b = \dfrac{\dot m_s(h_s - h_f)}{\dot m_f\,\text{GCV}} \times 100$ | $\eta_b = 100 - (L_1 + L_2 + \dots + L_8)$ |
| Data needed | Steam and fuel flows, steam and feedwater states, gross calorific value | Fuel analysis, flue gas analysis and temperature, ambient conditions, ash data, casing temperature |
| Strength | Quick and simple | Shows where the heat is lost and what to correct |
| Weakness | Does not identify which heat losses are driving low efficiency | Needs many measurements; losses not measured are missed |

![[9.3-21-indirect-method-eight-losses.webp|700]]
*The eight losses of the indirect method: 1 dry flue gas, 2 hydrogen, 3 moisture in fuel, 4 moisture in air, 5 CO, 6 surface, 7 fly ash, 8 bottom ash. Mallare Deck 2, slide 35.*

> [!example] Worked Example A5. Coal and air for a stoker-fired boiler from the ultimate analysis (ALCO, ME Board Apr. 1981)
> A coal has the following ultimate analysis by weight: C = 70.5 %, H₂ = 4.5 %, O₂ = 6.0 %, N₂ = 1.0 %, S = 3.0 %, ash = 11 %, moisture = 4 %. A stoker-fired boiler of 175,000 kg/h steaming capacity uses this coal. The boiler efficiency is 70 % and the factor of evaporation is 1.10. Find (a) the volume of air in m³/h at 60 °F and 14.7 psia and (b) the metric tons of coal burned in 24 hours at rated capacity. *(ALCO, Boilers No. 9 and No. 10, pp. 126 to 128)*[^b9-excess]
>
> **Theoretical air** (kg per kg of coal)
>
> $\text{A/F}_{th} = 11.5C + 34.5\left(H - \dfrac{O}{8}\right) + 4.3S$
>
> $\text{A/F}_{th} = 11.5(0.705) + 34.5\left(0.045 - \dfrac{0.060}{8}\right) + 4.3(0.03) = 9.530$
>
> With 30 % excess air (the value the book's solution uses): $\text{A/F} = (9.530)(1.30) = 12.389\ \text{kg/kg}$.
>
> **Higher heating value (Dulong)**
>
> $Q_h = 33{,}820C + 144{,}212\left(H - \dfrac{O}{8}\right) + 9304S$
>
> $Q_h = 33{,}820(0.705) + 144{,}212(0.0375) + 9304(0.03) = 23{,}843 + 5408 + 279 = 29{,}530\ \text{kJ/kg}$[^b9-dulong]
>
> **Heat absorbed.** $h_s - h_f = FE \times 2257 = (1.10)(2257) = 2482.7\ \text{kJ/kg}$
>
> $\dot m_f = \dfrac{\dot m_s(h_s - h_f)}{\eta_b Q_h} = \dfrac{(175{,}000)(2482.7)}{(0.70)(29{,}530)} = 21{,}018\ \text{kg/h}$
>
> **(a) Air volume.** $\dot m_a = (21{,}018)(12.389) = 260{,}403\ \text{kg/h}$
>
> $V = \dfrac{\dot m_a R T}{P} = \dfrac{(260{,}403)(0.287)(15.6 + 273)}{101.325} = 212{,}867\ \text{m}^3/\text{h}$
>
> **(b) Coal in 24 h:** $\dfrac{(21{,}018)(24)}{1000} = 504.4\ \text{metric tons}$
>
> > [!success] Answer
> > (a) about 212,870 m³/h (the book prints 212,830, choice A); (b) 504.4 metric tons (choice D, 504.443).

> [!tip] Quick fact (ultimate analysis in boiler problems)
> **From the ultimate analysis:** theoretical air first, then excess air, then Dulong's heating value, then fuel from the heat balance. ALCO uses $11.5C + 34.5(H - O/8) + 4.3S$ (23.2 % O₂ by mass), while [[Combustion and Flue Gas Analysis]] also notes the 23.0 % O₂ set (11.6, 34.8, 4.35; 0.9 % higher air); use the set the problem shows.

### 8.2 The eight losses

The formulas of the indirect method, as given in the deck, are written per kilogram of fuel in **kcal**, with the gross calorific value (GCV) of the fuel in kcal/kg; each gives the loss as a percentage of the heat supplied *(Mallare Deck 2, slides 36 to 39)*.

| Loss | Formula (%) | Symbols |
|---|---|---|
| $L_1$ Dry flue gas | $\dfrac{m\, C_p\,(T_f - T_a)}{\text{GCV}} \times 100$ | $m$ = dry flue gas per kg fuel; $C_p$ = 0.23 kcal/kg·°C; $T_f$, $T_a$ = flue gas and ambient temperatures |
| $L_2$ Water from the hydrogen in the fuel | $\dfrac{9H\,[584 + C_p(T_f - T_a)]}{\text{GCV}} \times 100$ | $H$ = kg hydrogen per kg fuel; 584 kcal/kg latent heat; $C_p$ = 0.45 kcal/kg·°C (superheated steam) |
| $L_3$ Moisture in the fuel | $\dfrac{M\,[584 + C_p(T_f - T_a)]}{\text{GCV}} \times 100$ | $M$ = kg moisture per kg fuel |
| $L_4$ Moisture in the air | $\dfrac{\text{AAS} \times \omega \times C_p\,(T_f - T_a)}{\text{GCV}} \times 100$ | AAS = actual air supplied per kg fuel; $\omega$ = humidity, kg water per kg dry air |
| $L_5$ Incomplete combustion (C to CO) | $\dfrac{\%\text{CO} \times C}{\%\text{CO} + \%\text{CO}_2} \times \dfrac{5744}{\text{GCV}} \times 100$ | $C$ = kg carbon per kg fuel; 5744 kcal lost per kg carbon burned to CO[^co-constant] |
| $L_6$ Radiation and convection from the casing | Surface heat loss $\times$ area, over the heat supplied | see below |
| $L_7$ Unburned carbon in fly ash | $\dfrac{\text{fly ash per kg fuel} \times \text{GCV of fly ash}}{\text{GCV}} \times 100$ | |
| $L_8$ Unburned carbon in bottom ash | $\dfrac{\text{bottom ash per kg fuel} \times \text{GCV of bottom ash}}{\text{GCV}} \times 100$ | |

The surface loss per square metre of casing is *(Mallare Deck 2, slide 38)*:

$$q_6 = 0.548\left[\left(\frac{T_s}{55.55}\right)^4 - \left(\frac{T_a}{55.55}\right)^4\right] + 1.957\,(T_s - T_a)^{1.25}\sqrt{\frac{196.85\,V_m + 68.9}{68.9}}\quad \text{W/m}^2$$

with $T_s$ and $T_a$ the surface and ambient temperatures in K and $V_m$ the wind velocity in m/s. The first term is radiation and the second natural and forced convection. Where the casing is not measured, the deck allows 0.4 to 1 % for power station boilers and 2 to 3 % for industrial water-tube boilers, and any loss not accounted for is found by difference *(Mallare Deck 2, slide 39)*.

Several constants in these formulas carry a meaning worth knowing:

- **9** in $L_2$: burning 1 kg of hydrogen forms 9 kg of water ($2\text{H}_2 + \text{O}_2 \rightarrow 2\text{H}_2\text{O}$, 4 kg giving 36 kg). That water leaves as vapor, so its latent heat is lost; this is the difference between the higher and lower heating values ([[Fuels and Their Properties]]).
- **584 kcal/kg** is the latent heat of water near ambient temperature (about 2445 kJ/kg); do not substitute the 539 kcal/kg (2257 kJ/kg) value at 100 °C.
- **0.86** converts W to kcal/h ($1\ \text{W} = 0.86\ \text{kcal/h}$) when $L_6$ is added to the other losses.

**Acting on the audit** *(Mallare Deck 2, slide 40)*. A plant engineer runs the indirect method regularly because each loss points to a correction. A high $L_1$ calls for cleaning the economizer and air preheater surfaces or reducing excess air; a high $L_5$ calls for more combustion air or better mixing; a high $L_8$ calls for finer grinding in the pulverizers so that the coal burns completely in suspension. $L_2$ and $L_3$ are set by the fuel and cannot be corrected in the boiler.

> [!example] Worked Example 6. Boiler efficiency by the indirect method (Mallare Deck 2, Example 4)
> Find the efficiency of a coal-fired boiler from the following test data.
>
> | Parameter | Value |
> |---|---|
> | Fuel firing rate | 5599.17 kg/h |
> | Steam generation rate | 21,937.5 kg/h |
> | Steam pressure and temperature | 43 kg/cm² gage, 377 °C |
> | Feedwater temperature | 96 °C |
> | CO₂ and CO in flue gas | 14 % and 0.55 % |
> | Flue gas temperature | 190 °C |
> | Ambient temperature | 31 °C |
> | Humidity of ambient air | 0.0204 kg/kg dry air |
> | Boiler surface temperature | 70 °C |
> | Wind velocity around the boiler | 3.5 m/s |
> | Boiler surface area | 90 m² |
> | GCV of bottom ash and fly ash | 800 and 452.5 kcal/kg |
> | Ratio of bottom ash to fly ash | 90 : 10 |
> | Coal analysis (mass %) | Ash 8.63, moisture 31.6, C 41.65, H 2.0413, N 1.6, O 14.48 |
> | GCV of coal | 3501 kcal/kg |
>
> **Step 1. Theoretical air**
>
> $A_t = \dfrac{11.6\,C + 34.8\,(H - O/8) + 4.35\,S}{100}$ (with $C$, $H$, $O$, $S$ in %)
>
> $A_t = \dfrac{(11.6)(41.65) + (34.8)(2.0413 - 14.48/8) + 0}{100}$
>
> $A_t = 4.912\ \text{kg air/kg coal}$
>
> **Step 2. Theoretical CO₂** (the CO₂ content of the dry flue gas with exactly the theoretical air)
>
> $n_{N_2} = \dfrac{(4.912)(0.77)}{28} + \dfrac{0.016}{28} = 0.13565\ \text{kmol/kg coal}$
>
> $n_C = \dfrac{0.4165}{12} = 0.03471\ \text{kmol/kg coal}$
>
> $(\text{CO}_2)_t = \dfrac{n_C}{n_{N_2} + n_C} = \dfrac{0.03471}{0.13565 + 0.03471} = 20.374\ \%$
>
> **Step 3. Excess air**
>
> $\%\text{EA} = \dfrac{7900\,[(\text{CO}_2)_t - (\text{CO}_2)_a]}{(\text{CO}_2)_a\,[100 - (\text{CO}_2)_t]}$
>
> $\%\text{EA} = \dfrac{7900\,(20.374 - 14)}{14\,(100 - 20.374)}$
>
> $\%\text{EA} = 45.17\ \%$
>
> **Step 4. Actual air supplied**
>
> $\text{AAS} = (1 + \text{EA}/100)\,A_t = (1.4517)(4.912) = 7.131\ \text{kg/kg coal}$
>
> **Step 5. Dry flue gas**
>
> $m = m_{\text{CO}_2} + m_{\text{N}_2,\text{fuel}} + m_{\text{N}_2,\text{air}} + m_{\text{O}_2,\text{excess}}$
>
> $m = \dfrac{(0.4165)(44)}{12} + 0.016 + (7.131)(0.77) + (7.131 - 4.912)(0.23)$
>
> $m = 1.527 + 0.016 + 5.491 + 0.510 = 7.544\ \text{kg/kg coal}$
>
> **Step 6. The losses**
>
> $L_1 = \dfrac{(7.544)(0.23)(190 - 31)}{3501} \times 100 = 7.88\ \%$
>
> $L_2 = \dfrac{(9)(0.020413)\,[584 + (0.45)(190 - 31)]}{3501} \times 100 = 3.44\ \%$
>
> $L_3 = \dfrac{(0.316)\,[584 + (0.45)(190 - 31)]}{3501} \times 100 = 5.92\ \%$
>
> $L_4 = \dfrac{(7.131)(0.0204)(0.45)(190 - 31)}{3501} \times 100 = 0.30\ \%$
>
> $L_5 = \dfrac{(0.55)(0.4165)}{0.55 + 14} \times \dfrac{5744}{3501} \times 100 = 2.58\ \%$
>
> $L_6$, with $T_s = 343\ \text{K}$ and $T_a = 304\ \text{K}$:
>
> $q_{\text{rad}} = 0.548\left[\left(\tfrac{343}{55.55}\right)^4 - \left(\tfrac{304}{55.55}\right)^4\right] = 305.05\ \text{W/m}^2$
>
> $q_{\text{conv}} = 1.957\,(343 - 304)^{1.25}\sqrt{\tfrac{(196.85)(3.5) + 68.9}{68.9}} = 632.57\ \text{W/m}^2$
>
> $q_6 = 305.05 + 632.57 = 937.62\ \text{W/m}^2 = (937.62)(0.86) = 806.35\ \text{kcal/h·m}^2$
>
> $Q_6 = (806.35\ \text{kcal/h·m}^2)(90\ \text{m}^2) = 72{,}572\ \text{kcal/h}$
>
> $L_6 = \dfrac{72{,}572}{(3501)(5599.17)} \times 100 = 0.37\ \%$
>
> $L_7 = \dfrac{(0.10)(0.0863)(452.5)}{3501} \times 100 = 0.11\ \%$
>
> $L_8 = \dfrac{(0.90)(0.0863)(800)}{3501} \times 100 = 1.77\ \%$
>
> **Step 7. Efficiency**
>
> $\eta_b = 100 - (7.88 + 3.44 + 5.92 + 0.30 + 2.58 + 0.37 + 0.11 + 1.77)$
>
> $\eta_b = 100 - 22.37 = 77.63\ \%$
>
> **Heat balance sheet**
>
> | Item | kcal/kg coal | % |
> |---|---|---|
> | Heat supplied (GCV) | 3501.00 | 100.00 |
> | $L_1$ Dry flue gas | 275.88 | 7.88 |
> | $L_2$ Hydrogen in fuel | 120.44 | 3.44 |
> | $L_3$ Moisture in fuel | 207.15 | 5.92 |
> | $L_4$ Moisture in air | 10.41 | 0.30 |
> | $L_5$ Carbon to CO | 90.43 | 2.58 |
> | $L_6$ Radiation and convection | 12.96 | 0.37 |
> | $L_7$ Unburned in fly ash | 3.91 | 0.11 |
> | $L_8$ Unburned in bottom ash | 62.14 | 1.77 |
> | Total losses | 783.32 | 22.37 |
> | Heat to steam (by difference) | 2717.68 | 77.63 |
>
> > [!success] Answer
> > Boiler efficiency by the indirect method: $\eta_b = 77.63\ \%$.
>
> The largest loss is the dry flue gas, as in almost every boiler. The second is the moisture in this very wet coal (31.6 %), which no adjustment of the boiler can recover. The steam pressure and temperature are not needed by the indirect method.

**Checking the audit against the direct method.** The same test data allow a direct-method check. The steam is at $43 \times 98.0665 + 101.325 = 4318\ \text{kPa}$ absolute and 377 °C, for which Table A-6 (double interpolation between 4.0 and 4.5 MPa, 350 and 400 °C) gives $h_s = 3152.3\ \text{kJ/kg}$; the feedwater at 96 °C has $h_f = 402.3\ \text{kJ/kg}$. Then

$\eta_{b,\text{direct}} = \dfrac{(21{,}937.5)(3152.3 - 402.3)}{(5599.17)(3501)(4.1868)} = \dfrac{60{,}328{,}000}{82{,}073{,}000} = 73.5\ \%$

The direct method gives about 4 points less than the indirect method. The difference is heat lost in ways the eight terms do not measure, blowdown for one, together with the measurement error of both tests. When the two methods disagree by more than a point or two, the audit is incomplete, and the difference is entered in the heat balance as the unaccounted loss.

> [!tip] Quick fact
> **The dry flue gas loss is the largest loss**; the moisture losses are set by the fuel.

### 8.3 A complete heat balance on a test boiler

The handout's fourth sample problem is the classical boiler test, in which the losses are computed in kJ per kilogram of fuel from the fuel, refuse and flue gas analyses. The relations it needs are developed in [[Combustion and Flue Gas Analysis]]; they are stated here as they are used.

> [!example] Worked Example 7. Heat balance of a stoker-fired steam generator (Sample Problem 4)
> Data from a test on the stoker-fired steam generator of the federal center heating plant in Washington, D.C. *(Agulan L2.0 PS, p. 15)*:[^ps4-data]
>
> | Item | Value |
> |---|---|
> | Ultimate analysis of coal as fired (%) | C 76.4, H 4.5, O 2.6, N 1.3, S 1.4, ash 10.1, moisture 3.7 |
> | HHV of coal as fired | 31,199 kJ/kg |
> | Refuse analysis (%) | Combustible 12.2, ash 87.8 |
> | Coal rate | 8985 kg/h |
> | Dry flue gas analysis (% by volume) | CO₂ 15.76, CO 0.03, O₂ 3.13, N₂ 81.11[^orsat-sum] |
> | Flue gas temperature | 317 °C |
> | Steam | 1.38 MPa absolute, quality 99.5 %, 88,236 kg/h |
> | Feedwater temperature | 50 °C |
> | Air | 15.6 °C, relative humidity 40 % |
>
> Calculate the complete heat balance in kJ per kg of coal as fired and in percent.
>
> **Assumptions.** Barometric pressure 101.325 kPa; the combustible in the refuse is carbon; $c_p$ of dry flue gas 1.005 kJ/kg·K and of water vapor 1.88 kJ/kg·K; HHV of carbon 33,820 kJ/kg; heat lost per kg of carbon burned to CO instead of CO₂, 23,630 kJ/kg.
>
> **(a) Refuse and carbon actually burned**, by an ash balance:
>
> $R = \dfrac{\text{ash in coal}}{\text{ash fraction of refuse}} = \dfrac{0.101}{0.878} = 0.11503\ \text{kg refuse/kg coal}$
>
> $C_r = (0.122)(0.11503) = 0.01403\ \text{kg carbon in refuse/kg coal}$
>
> $C_b = C - C_r = 0.764 - 0.01403 = 0.74997\ \text{kg/kg coal}$
>
> **(b) Dry flue gas per kg coal**, by a carbon balance (the Orsat CO₂ reading includes the SO₂):
>
> $m_{dg} = \dfrac{11\,\text{CO}_2 + 8\,\text{O}_2 + 7\,(\text{N}_2 + \text{CO})}{3\,(\text{CO}_2 + \text{CO})}\left(C_b + \dfrac{S}{2.67}\right)$
>
> $m_{dg} = \dfrac{(11)(15.76) + (8)(3.13) + (7)(81.11 + 0.03)}{(3)(15.76 + 0.03)}\left(0.74997 + \dfrac{0.014}{2.67}\right)$
>
> $m_{dg} = \dfrac{766.38}{47.37}\,(0.75521)$
>
> $m_{dg} = 12.218\ \text{kg/kg coal}$
>
> **(c) Dry air supplied**, from the nitrogen in the flue gas less the nitrogen of the fuel:
>
> $n_{dg} = \dfrac{C_b/12 + S/32}{(\text{CO}_2 + \text{CO})/100} = \dfrac{0.062497 + 0.000438}{0.1579} = 0.39857\ \text{kmol/kg coal}$
>
> $n_{N_2,\text{air}} = (0.39857)(0.8111) - \dfrac{0.013}{28.013} = 0.32282\ \text{kmol/kg coal}$
>
> $m_a = \dfrac{0.32282}{0.79}\,(28.97) = 11.838\ \text{kg dry air/kg coal}$
>
> **(d) Humidity of the air**, $P_{\text{sat}}$ at 15.6 °C from Table A-4:
>
> | $T$ (°C) | $P_{\text{sat}}$ (kPa) | $h_f$ (kJ/kg) |
> |---|---|---|
> | 15 | 1.7057 | 62.98 |
> | **15.6** | **1.7817** | **65.49** |
> | 20 | 2.3392 | 83.92 |
>
> $f = \dfrac{15.6 - 15}{20 - 15} = 0.12$
>
> $P_v = \phi\,P_{\text{sat}} = (0.40)(1.7817) = 0.7127\ \text{kPa}$
>
> $\omega = \dfrac{0.622\,P_v}{P - P_v} = \dfrac{(0.622)(0.7127)}{101.325 - 0.7127} = 0.004406\ \text{kg/kg dry air}$
>
> $m_v = m_a\,\omega = (11.838)(0.004406) = 0.05216\ \text{kg/kg coal}$
>
> **(e) Heat absorbed by the steam.** Steam at 1.38 MPa, $x = 0.995$ (Table A-5):
>
> | $P$ (kPa) | $h_f$ | $h_{fg}$ |
> |---|---|---|
> | 1300 | 814.59 | 1971.9 |
> | **1380** | **826.89** | **1961.50** |
> | 1400 | 829.96 | 1958.9 |
>
> $f = \dfrac{1380 - 1300}{1400 - 1300} = 0.8$
>
> $h_s = 826.89 + (0.995)(1961.50) = 2778.58\ \text{kJ/kg}$
>
> Feedwater at 50 °C: $h_{fw} = 209.34\ \text{kJ/kg}$ (Table A-4)
>
> $\dfrac{\dot m_s}{\dot m_f} = \dfrac{88{,}236}{8985} = 9.8204\ \text{kg steam/kg coal}$
>
> $Q_1 = (9.8204)(2778.58 - 209.34) = 25{,}230.9\ \text{kJ/kg coal}$
>
> **(f) Enthalpy rise of water leaving as vapor in the flue gas.** The vapor leaves at 317 °C and a low partial pressure, where its enthalpy is independent of pressure; take it from the 10 kPa superheated table and subtract the liquid enthalpy at the air temperature:
>
> | $T$ (°C) | $h$ at 10 kPa (kJ/kg) |
> |---|---|
> | 300 | 3076.7 |
> | **317** | **3111.26** |
> | 400 | 3280.0 |
>
> $f = \dfrac{317 - 300}{400 - 300} = 0.17$
>
> $\Delta h_w = 3111.26 - 65.49 = 3045.77\ \text{kJ/kg water}$
>
> **(g) The losses**
>
> Dry flue gas: $Q_2 = m_{dg}\,c_p\,(t_g - t_a) = (12.218)(1.005)(317 - 15.6) = 3701.0\ \text{kJ/kg}$
>
> Moisture from hydrogen: $Q_3 = 9H\,\Delta h_w = (9)(0.045)(3045.77) = 1233.5\ \text{kJ/kg}$
>
> Moisture in the fuel: $Q_4 = M\,\Delta h_w = (0.037)(3045.77) = 112.7\ \text{kJ/kg}$
>
> Moisture in the air: $Q_5 = m_v\,c_{p,v}\,(t_g - t_a) = (0.05216)(1.88)(301.4) = 29.6\ \text{kJ/kg}$
>
> Carbon burned to CO: $Q_6 = C_b\,\dfrac{\text{CO}}{\text{CO}_2 + \text{CO}}\,(23{,}630) = (0.74997)\left(\dfrac{0.03}{15.79}\right)(23{,}630) = 33.7\ \text{kJ/kg}$
>
> Unburned carbon in the refuse: $Q_7 = C_r\,(33{,}820) = (0.01403)(33{,}820) = 474.6\ \text{kJ/kg}$
>
> Radiation and unaccounted, by difference:
>
> $Q_8 = 31{,}199 - (25{,}230.9 + 3701.0 + 1233.5 + 112.7 + 29.6 + 33.7 + 474.6)$
>
> $Q_8 = 31{,}199 - 30{,}816.0 = 383.0\ \text{kJ/kg}$
>
> **Heat balance**
>
> | Item | kJ/kg coal | % |
> |---|---|---|
> | Heat absorbed by the steam | 25,230.9 | 80.87 |
> | Dry flue gas | 3701.0 | 11.86 |
> | Moisture from burning hydrogen | 1233.5 | 3.95 |
> | Moisture in the fuel | 112.7 | 0.36 |
> | Moisture in the air | 29.6 | 0.09 |
> | Incomplete combustion (CO) | 33.7 | 0.11 |
> | Unburned carbon in the refuse | 474.6 | 1.52 |
> | Radiation and unaccounted | 383.0 | 1.23 |
> | **Heat supplied (HHV)** | **31,199.0** | **100.00** |
>
> Grate efficiency: $\eta_{\text{grate}} = 1 - \dfrac{C_r(33{,}820)}{Q_h} = 1 - \dfrac{474.6}{31{,}199} = 98.48\ \%$
>
> > [!success] Answer
> > Boiler efficiency 80.87 %; dry flue gas loss 11.86 %; hydrogen moisture 3.95 %; fuel moisture 0.36 %; air moisture 0.09 %; CO 0.11 %; unburned carbon 1.52 %; radiation and unaccounted 1.23 %.
>
> The radiation and unaccounted loss comes out small and positive, which is the check on the whole balance: a negative residue would mean that one of the computed items is too large.

---

## 9. Self-checks

> [!question]- 1. A boiler rated at 200 hp is found to develop 450 hp. Is the test wrong?
> > [!success]- Answer
> > No. The rated horsepower is fixed by the heating surface (0.91 or 1.1 m² per hp), an old and conservative sizing rule; the developed horsepower is the heat actually absorbed, $\dot m_s(h_s - h_f)/35{,}322$. Modern boilers commonly develop two to three times their rated horsepower, a percent rating of 200 to 300 %.

> [!question]- 2. Can the factor of evaporation be less than 1? Give an example.
> > [!success]- Answer
> > Yes, whenever $h_s - h_f < 2257\ \text{kJ/kg}$, which happens with hot feedwater and saturated or wet steam at low pressure. Feedwater at 150 °C ($h_f = 632.18\ \text{kJ/kg}$) made into saturated steam at 0.5 MPa ($h_g = 2748.1\ \text{kJ/kg}$): $FE = (2748.1 - 632.18)/2257 = 0.937$.

> [!question]- 3. A new boiler is to deliver steam at 20 MPa. Would you design it for natural circulation?
> > [!success]- Answer
> > No. At 20 MPa saturated water is only about 2.9 times as dense as saturated steam, so the density difference that drives natural circulation is small and the circulation would be weak and unstable. The boiler would use forced circulation (La Mont type) or be a once-through (Benson type) design; above 22.06 MPa only the once-through type is possible.

> [!question]- 4. In a drum boiler at 10 MPa the down comers carry saturated water (688 kg/m³) and the average density of the steam-water mixture in the 30 m high risers is 400 kg/m³. What pressure difference drives the circulation?
> > [!success]- Answer
> > $\Delta P = (\rho_{dc} - \rho_r)\,g\,H = (688 - 400)(9.81)(30) = 84{,}760\ \text{Pa} \approx 85\ \text{kPa}$. This head must overcome the friction in the down comers, risers and drum internals; as the pressure rises, $\rho_{dc} - \rho_r$ shrinks and so does the available head.

> [!question]- 5. The economizer of Worked Example 3 supplies only 3.4 % of the heat. Why install it?
> > [!success]- Answer
> > Because its heat comes from flue gas that would otherwise leave the stack. Cooling the gas raises the boiler efficiency (about 1 % for every 6 °C rise in feedwater temperature), and the economizer also reduces the thermal shock of cold feedwater entering the drum.

> [!question]- 6. Worked Example 6 gives 77.6 % by the indirect method; the direct method on the same data gives 73.5 %. Which would you report, and what does the difference tell you?
> > [!success]- Answer
> > The direct method measures the useful output and so includes every loss, measured or not; the indirect method includes only the losses it computes. The 4-point difference is loss not captured by the eight terms (blowdown, unmeasured radiation, air leakage) plus measurement error. The audit should report the difference as an unaccounted loss and look for its cause; the indirect method's value in diagnosing the individual losses remains.

> [!question]- 7. Classify each as a boiler mounting or an accessory: fusible plug, economizer, safety valve, superheater, water level gage, air preheater, blow-off valve, feed pump.
> > [!success]- Answer
> > Mountings (for safe operation and control): fusible plug, safety valve, water level gage, blow-off valve. Accessories (for efficiency and operation): economizer, superheater, air preheater, feed pump.

> [!question]- 8. A boiler has been moved to a new building by the same company. Under the PSME Code, is it a second-hand boiler?
> > [!success]- Answer
> > No. It is a reinstalled boiler because the location changed while ownership stayed with the same company. A second-hand boiler is one whose location and ownership have both changed after primary use.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Heating surface and boiler horsepower
**Spot it.** Gives tube count, length, shell diameter (HRT boiler), or heating surface area $HS$ ($\text{m}^2$) and asks for rated Bo.hp, developed Bo.hp, or percent rating.

**3-Minute Steps.**
1. If HRT geometry is given, compute $HS = \tfrac{1}{2}\pi D L + \pi d_i L n + \tfrac{2}{3}\left(\tfrac{\pi D^2}{4}\right) - n\left(\tfrac{\pi d_o^2}{4}\right)$.
2. Rated Bo.hp $= HS / 0.91$ (water-tube) or $HS / 1.1$ (fire-tube).
3. Developed Bo.hp $= \dot m_s(h_s - h_f) / 35{,}322$ with $\dot m_s$ in $\text{kg/h}$ (or $\text{Rated Bo.hp} \times \%\text{Rating}/100$).

**Traps & conventions.** Use tube **ID** for tube heating surface and tube **OD** for rear-head hole subtraction. Feedwater $h_f$ is taken at feedwater temperature rather than boiler pressure.

**Sanity check.** Modern power boilers routinely run at 150 % to 300 % rating.

### Pattern 2. Evaporation factor and boiler economy
**Spot it.** Mentions "from and at 100 °C", factor of evaporation $FE$, actual specific evaporation ($\text{ASE}$), or equivalent evaporation.

**3-Minute Steps.**
1. $FE = (h_s - h_f) / 2257$ (if $FE$ is given, $\Delta h = 2257\,FE$).
2. Equivalent evaporation $= \dot m_s \times FE$; $\text{ASE} = \dot m_s / \dot m_f$; $\text{ESE} = \text{ASE} \times FE$.
3. Shortcut efficiency: $\eta_b = \text{ASE} \times FE \times 2257 / Q_h$.

**Traps & conventions.** "Rate of evaporation" without qualification can mean $\dot m_s$ or $\dot m_s \times FE$; check units and choices.

**Sanity check.** $FE$ is usually between 0.95 and 1.25.

### Pattern 3. Direct boiler efficiency with blowdown or reheat
**Spot it.** Gives steam flow, blowdown flow, reheater steam conditions, or auxiliary power (MW or kW) alongside fuel rate and $Q_h$.

**3-Minute Steps.**
1. With blowdown: $\dot m_{fw} = \dot m_s + \dot m_{bo}$, and heat absorbed $= \dot m_s h_s + \dot m_{bo} h_{bo} - \dot m_{fw} h_f$.
2. Add $\dot m_{rs}(h_{ro} - h_{ri})$ to the numerator if a reheater is specified.
3. For net efficiency, subtract auxiliary power from the useful heat output **in matching units** ($1\ \text{MW} = 3{,}600{,}000\ \text{kJ/h}$).

**Traps & conventions.** ALCO problems use HHV ($Q_h$) as the denominator and $101.325/1.033 = 98.09\ \text{kPa}$ per $\text{kg/cm}^2$.

**Sanity check.** Gross boiler efficiency sits around 70 % to 88 %; net efficiency is lower by 2 to 8 percentage points.

### Pattern 4. Fuel consumption and combustion air volume
**Spot it.** Gives ultimate analysis ($C, H, O, S$), ${}^\circ\text{API}$ fuel oil gravity, bunker capacity, or air volume flow.

**3-Minute Steps.**
1. Coal: $Q_h = 33{,}820C + 144{,}212(H - O/8) + 9304S$ and $\text{A/F}_{th} = 11.5C + 34.5(H - O/8) + 4.3S$ (with fractions). Oil: $Q_h = 41{,}130 + 139.6({}^\circ\text{API})$.
2. $\dot m_f = \dot m_s(h_s - h_f) / (\eta_b Q_h)$, or sum $\dot m_f$ across multiple boilers sharing one bunker.
3. Air volume: $\dot V_a = \dot m_a R_a T / P$ with $R_a = 0.287\ \text{kJ/kg}\cdot\text{K}$ and $T$ in kelvin.

**Traps & conventions.** Multiply $\text{A/F}_{th}$ by $(1 + e)$ for excess air. Watch metric tons ($1000\ \text{kg}$) vs. short tons ($2000\ \text{lb}$).

**Sanity check.** Coal $Q_h$ is 22,000 to 33,000 kJ/kg; heavy fuel oil is 41,000 to 45,000 kJ/kg.

### Pattern 5. Indirect method (eight losses) and heat balance
**Spot it.** Gives Orsat dry flue gas ($\text{CO}_2, \text{CO}, \text{O}_2, \text{N}_2$), flue gas temperature, ambient humidity, or ash/refuse carbon content.

**3-Minute Steps.**
1. Compute dry flue gas per kg fuel: $m_{dfg} = \dfrac{11\,\text{CO}_2 + 8\,\text{O}_2 + 7(\text{N}_2 + \text{CO})}{3(\text{CO}_2 + \text{CO})}\left(C_b + \dfrac{S}{2.67}\right)$.
2. Compute $L_1$ (dry gas), $L_2$ ($\text{H}_2$ combustion moisture $= 9H_2$), $L_3$ (fuel moisture), $L_4$ (air moisture), $L_5$ (CO), $L_6$ (surface), and $L_7, L_8$ (fly/bottom ash unburned C).
3. $\eta_b = 100 - \sum L_i$.

**Traps & conventions.** Use $h_g - h_{f,amb} \approx 2400 + c_{p,v}(T_g - T_a)$ or exact steam-table enthalpy for moisture losses, rather than $2257\ \text{kJ/kg}$ alone.

**Sanity check.** Dry flue gas loss $L_1$ is always the largest single loss (typically 5 % to 15 %).

---

## Appendix A. Formula sheet

| No. | Quantity | Formula | Units |
|---|---|---|---|
| 1 | Heat supplied by the fuel | $Q_s = \dot m_f Q_h$ | kJ/h |
| 2 | Heating surface, HRT boiler | $HS = \tfrac12 \pi D L + \pi d_i L n + \tfrac23 \dfrac{\pi D^2}{4} - \dfrac{\pi d_o^2 n}{4}$ | m² |
| 3 | Rated boiler horsepower | $HS/0.91$ (water-tube); $HS/1.1$ (fire-tube) | hp |
| 4 | Developed boiler horsepower | $\dfrac{\dot m_s(h_s - h_f)}{35{,}322}$ | hp ($\dot m_s$ in kg/h) |
| 5 | Percent rating | $\dfrac{\text{Developed Bo.hp}}{\text{Rated Bo.hp}} \times 100$ | % |
| 6 | ASME evaporation units | $\dot m_s(h_s - h_f)$ | kJ/h |
| 7 | Factor of evaporation | $FE = \dfrac{h_s - h_f}{2257}$ | dimensionless |
| 8 | Equivalent evaporation | $\dot m_s \times FE$ | kg/h |
| 9 | Boiler economy | $\dot m_s/\dot m_f$ | kg steam/kg fuel |
| 10 | Equivalent specific evaporation | $(\dot m_s/\dot m_f) \times FE$ | kg/kg |
| 11 | Boiler efficiency | $\dfrac{\dot m_s(h_s - h_f) + \dot m_{rs}(h_{ro} - h_{ri}) + \dot m_{bo}(h_{bo} - h_f)}{\dot m_f Q_h}$ | % |
| 12 | Net boiler efficiency | $\dfrac{\dot m_s(h_s - h_f) - E_{\text{acc}}}{\dot m_f Q_h}$ | % |
| 13 | Boiler and furnace efficiency | $\dfrac{\dot m_s(h_s - h_f)}{\dot m_f Q_h - \dot m_{\text{ash}} Q_{\text{ash}}}$ | % |
| 14 | Grate efficiency | $1 - \dfrac{m_c Q_c}{Q_h}$ | % |
| | Circulating head | $\Delta P = (\rho_{dc} - \rho_r) g H$ | Pa |
| | Circulation ratio | $\dot m_{\text{circulated}}/\dot m_{\text{steam}}$ | dimensionless |
| | Indirect method | $\eta_b = 100 - \sum L_i$ | % |
| | Dry flue gas per kg fuel | $\dfrac{11\,\text{CO}_2 + 8\,\text{O}_2 + 7(\text{N}_2 + \text{CO})}{3(\text{CO}_2 + \text{CO})}\left(C_b + \dfrac{S}{2.67}\right)$ | kg/kg |
| | Theoretical air | $\dfrac{11.6\,C + 34.8(H - O/8) + 4.35\,S}{100}$ ($C$, $H$, $O$, $S$ in %) | kg/kg |
| | Excess air from CO₂ | $\dfrac{7900\,[(\text{CO}_2)_t - (\text{CO}_2)_a]}{(\text{CO}_2)_a\,[100 - (\text{CO}_2)_t]}$ | % |

Constants: $1\ \text{Bo.hp} = 35{,}322\ \text{kJ/h} = 15.65\ \text{kg/h}$ from and at 100 °C; $h_{fg}$ at 100 °C $= 2257\ \text{kJ/kg}$; $1\ \text{kcal} = 4.1868\ \text{kJ}$; $1\ \text{kgf/cm}^2 = 98.0665\ \text{kPa}$; 1 kg H₂ forms 9 kg H₂O.

---

## Appendix B. Board traps

1. **Rated versus developed horsepower.** Rated comes from the heating surface; developed from the steam produced. A percent rating over 100 % is normal.
2. **0.91 is for water-tube, 1.1 for fire-tube.** A larger area per horsepower for the fire-tube boiler, because its surface transfers heat less effectively.
3. **HRT heating surface:** half the shell, all the tube inside surface, two thirds of the rear head, less the tube holes. Tube area uses the inside diameter; tube holes use the outside diameter.
4. **2257 kJ/kg "from and at 100 °C"** is the reference for FE and equivalent evaporation, and $1\ \text{Bo.hp} = 35{,}322\ \text{kJ/h}$ is $15.65 \times 2257$.
5. **Feedwater enthalpy** is the saturated-liquid enthalpy at the feedwater temperature, not $h_f$ at the boiler pressure.
6. **Reheat and blowdown** belong in the numerator of the boiler efficiency when they are given.
7. **Boiler efficiency is based on the higher heating value** in Philippine and ASME practice.
8. **Economizer heats feedwater with flue gas;** a feedwater heater heats it with steam.
9. **Fire-tube: gases in the tubes; water-tube: water in the tubes.** Water-tube boilers are the "safety boilers".
10. **Cornish, one flue tube; Lancashire, two.** Both are internally fired shell boilers.
11. **La Mont forced circulation, Benson once-through (drumless, supercritical), Loeffler steam circulation, Velox pressurized firing, Schmidt-Hartmann indirect heating.**
12. **Power boiler:** above 1.055 kg/cm² gage. **Low-pressure heating boiler:** not above 1.055 kg/cm² gage steam or 121 °C water. **Miniature boiler:** within all four limits.
13. **Reinstalled** (same owner, new location) versus **second-hand** (new owner and new location).
14. **Mountings** (safety and control) versus **accessories** (efficiency).
15. **The dry flue gas loss is the largest loss;** moisture losses are set by the fuel.
16. **Percent rating times rated horsepower is the developed horsepower.** Rated horsepower itself comes from the heating surface, by 0.91 or 1.1.
17. **"Rate of evaporation" can mean actual steam or from and at 100 °C.** The first is $\dot m_s$, the second is $\dot m_s \times FE$.
18. **Auxiliary power in MW against heat in kJ/h.** Convert one of them; the ALCO item No. 7 mixes MW and kJ/h.
19. **Bunker problems add the burning rates of the boilers;** each boiler has its own FE and efficiency.
20. **Short ton against metric ton.** The English-unit item (No. 18) divides by 2000 lb; the metric ones by 1000 kg. The 24-hour coal answers are in "metric tons".
21. **Misprints in the stems.** No. 7 gives the fuel heat as 30,000 kJ/h (30,000,000 intended), No. 13 gives the efficiency as 5 % (65 % used) and No. 9 omits the excess air. When the choices do not match the literal reading, check the stem against the solution.
22. **Dulong's formula and the theoretical air formula use fractions, not percent,** in the form $11.5C + 34.5(H - O/8) + 4.3S$.

---

## Appendix C. Source index

**Agulan, Lesson 2.1 Steam Boiler (62 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 | Title | Not used (title slide) |
| 2 | Midterm topics | Not used (course outline) |
| 3 | Learning objectives | Overview |
| 4 to 5 | What is a steam generator; uses of steam; economizer figure | §1, §4 (figure) |
| 6 | Function of a steam generator | §1 |
| 7 to 8 | Working principle | §1 |
| 9 | Requirements | §2 |
| 10 to 14 | Definitions from the PSME Code | §3; footnotes coal-fired, medium-pressure, water-tube-code |
| 15 to 17 | Parts of the steam generator | §4; footnotes economizer-def, burner-stoker, soot-blower |
| 18 | General classification | §5 |
| 19 to 24 | Water-tube and fire-tube; advantages and disadvantages | §5.1 |
| 25 to 26 | Electric boilers | §5.2 |
| 27 to 28 | Burnham boilers | §5.2; footnote burnham |
| 29 to 30 | Locomotive boiler | §5.2; footnote locomotive |
| 31 to 32 | Lancashire boiler | §5.2 |
| 33 to 34 | Shell-and-tube boiler | §5.2; footnote shell-tube |
| 35 to 36 | Cornish boiler | §5.2 |
| 37 to 38 | Multi-tube boilers | §5.2 |
| 39 to 40 | Horizontal boiler | §5.3 |
| 41 to 42 | Longitudinal-drum boiler | §5.3 |
| 43 to 44 | Cross-drum boiler | §5.3 |
| 45 to 46 | Stirling boiler | §5.3 |
| 47 to 48 | Externally and internally fired | §5.3 |
| 49 to 50 | High-pressure boilers (La Mont figure) | §5.4, §5.5; footnote high-pressure |
| 51 to 52 | Low-pressure boilers | §5.4 |
| 53 | Forced and natural circulation | §5.5 |
| 54 | Stationary and mobile | §5.6 |
| 55 | Multi-drum and single-drum | §5.6 |
| 56 | Single and dual furnace | §5.6 |
| 57 | Fuel | §5.6; footnote petrol |
| 58 | Average life of a steam boiler | §6; footnote boiler-life |
| 59 | Typical layout of a boiler | §4 (figure and description) |
| 60 | Performance of steam generators (control volume figure) | §7 |
| 61 | Sample problems (title slide) | Not used; the problems are those of the L2.0 PS handout, §7 and §8 |
| 62 | Closing ("Next lesson: Steam Turbine & Steam Engine") | Not used (closing slide) |

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 4 (§2.4) | Steam boilers: uses, function, working principle, requirements | §1, §2 |
| 5 to 6 (to item 9) | Classification; parts of steam generator | §4, §5 |
| 8 to 9 | Advantages and disadvantages of water-tube boilers | §5.1 |
| 14, problems 1 to 3 | Rating, heating surfaces, bunker | §7, Worked Examples 2 to 4 |
| 15, problem 4 | Heat balance, Washington D.C. test | §8.3, Worked Example 7; footnote ps4-data |
| 6 to 13, 15 to 17 (other items) | Prime movers, condensers, pumps, draft | [[Steam Prime Movers (Nozzles, Turbines and Engines)]], [[Condensers, Cooling Towers and Feedwater Pumps]], [[Draft Systems and Chimneys]] |

**Capote & Mandawe, Chapter 7 Steam Generator (pp. 419 to 424)**

| Pages | Content | Placed in |
|---|---|---|
| 419 | Definition; water-tube and fire-tube; PSME definitions 1 to 6 | §1, §3, §5.1 |
| 420 | Definitions 7 to 10; boilers and accessories 1 to 10 | §3, §4 |
| 421 | Accessories 11 to 17; heat supplied by fuel | §4, §7.1 |
| 422 | Heating surface; rated and developed boiler horsepower | §7.1; footnote hrt-grouping |
| 423 | Percent rating; ASME evaporation units; FE; equivalent evaporation; economy; equivalent specific evaporation | §7.1, §7.2 |
| 424 | Boiler, net, boiler-and-furnace, and grate efficiencies | §7.3 |

**Mallare, 02 Steam Power Plant v1.1 (slides 25 to 59)**

| Slides | Content | Placed in |
|---|---|---|
| 25 | Heat supplied by fuel | §7.1 |
| 26 | Heating surface; rated boiler horsepower | §7.1 |
| 27 | Developed boiler horsepower; percent rating; ASME evaporation units | §7.1 |
| 28 | Factor of evaporation; equivalent evaporation | §7.2 |
| 29 | Boiler economy; equivalent specific evaporation; boiler efficiency | §7.2, §7.3 |
| 30 | Net, boiler-and-furnace, and grate efficiencies | §7.3 |
| 31 | Section divider | Not used |
| 32 | Energy audit: heat in = heat out + losses | §8.1 |
| 33 to 35 | Direct and indirect methods | §8.1 |
| 36 to 39 | Losses $L_1$ to $L_8$; surface loss; unaccounted loss | §8.2; footnote co-constant |
| 40 | Conclusion and plant optimization | §8.2 |
| 41 to 59 | Examples 1 to 4, statements and solutions | Worked Examples 2, 3, 4 and 6; footnotes ps1-type, ps2-props, ps3-arith |

**ALCO, PIPE ALCO Book, Boilers (printed pp. 123 to 134)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 123 to 126 | Boilers No. 1 to 8 | §7.1 Worked Example A1, §7.3 Worked Example A3, short checks |
| 126 to 128 | No. 9, No. 10 | §8.1 Worked Example A5 |
| 128 to 130 | No. 11 to 13 | §7.3 short checks |
| 130 to 132 | No. 14 to 16 | §7.1 Worked Example A2, §7.3 Worked Example A4 |
| 132 to 134 | No. 17 to 19 | §7.3 Worked Example A6, short checks |

**PIPE Reviewer Day 7 & PtPx 5**

| Pages | Content | Placed in |
|---|---|---|
| Day 7, pp. 1 to 4; PtPx 5, p. 4 | Boiler formulas; efficiency from ASE & FE; 25 °API auxiliary boiler | §7.3 Worked Examples 8 and 9; footnote day7-api |
| PtPx 5, pp. 7 to 8 | Additional rating and bunker drill stems | Drill `ppe-boilers-alco` |

---

[^medium-pressure]: The slide gives the limit as "103.5 MPa gauge," a hundred times the pressure of any heating boiler and far above any power boiler. The intended figure is almost certainly 1035 kPa (1.035 MPa), which is 10.55 kg/cm² or 150 psi.

[^water-tube-code]: The slide lists this entry as "Waste Tube Boiler – a boiler where heat is applied outside the tube." The term is water-tube boiler.

[^coal-fired]: The slide's definition ("used stoked water temperature coal or pulverized coal for water tube") is garbled. The definition given states what the entry means: coal burned on a stoker or as pulverized coal, in water-tube boilers.

[^economizer-def]: The lesson (slide 15) and the handout (p. 5) define the economizer as "a feedwater pre-heating device that utilizes steam mixed with the feedwater." That is the definition of a direct-contact feedwater heater. The economizer heats the feedwater with the flue gases, as Capote & Mandawe state (p. 420, item 7); the steam-mixing definition belongs to the feedwater heater (p. 420, item 8).

[^burner-stoker]: The lesson ties burners to fire-tube boilers and stokers to water-tube boilers. The distinction is by fuel, not by boiler type: burners fire liquid and gaseous fuels, and pulverized coal, in both fire-tube and water-tube boilers; stokers burn lump solid fuel on a grate, also in both types, although large stoker-fired units are water-tube boilers.

[^soot-blower]: The lesson says the soot blower removes "soot around steam pipes" using "extracted steam from the main steam line." The soot and ash are deposited on the outside (gas side) of the boiler, superheater and economizer tubes, and the blowing medium is steam or compressed air (Capote & Mandawe p. 421); the steam is usually taken from the boiler through a pressure-reducing valve.


[^burnham]: Burnham is a U.S. manufacturer's brand of residential and commercial heating boilers. The three kinds listed are general classes of heating boiler; a condensing boiler cools the flue gas below its dew point to recover part of the latent heat of the water vapor in it.

[^locomotive]: The slide says the locomotive boiler's "principal function is to produce high steam velocity," that "we don't have to install a chimney in it," and that it is used for "railway and seaway locomotives." Its purpose is a high rate of steam generation in a small, light boiler; it does have a chimney, a short one, because the draught comes from the exhaust-steam blast rather than from chimney height; and it is a railway boiler, ships having used Scotch marine and water-tube boilers.

[^shell-tube]: The slide describes the shell-and-tube boiler as "a long steel tube through which the hot gas and water passing." Only the hot gas passes through the tubes; the water fills the shell around them.

[^high-pressure]: The slide describes a high-pressure boiler as "a shell and tube heat exchanger." Shell (fire-tube) boilers are limited to low and medium pressures by the thickness their shells would need (Section 5.1); high-pressure boilers are water-tube boilers, like the La Mont boiler shown on the same slide.

[^petrol]: The slide gives petrol and diesel as liquid boiler fuels. Petrol (gasoline) is not used as a boiler fuel because of its volatility and fire hazard; liquid-fired boilers burn fuel oils, from diesel to Bunker C.

[^boiler-life]: The slide's figure of fifteen years is low for most boilers. A service life of 20 to 30 years is usual for well-maintained industrial boilers, and utility boilers run 30 to 40 years or more with the replacement of tube sections; what decides retirement is the condition of the pressure parts at inspection.

[^hrt-grouping]: The formula is printed without brackets in both sources and is to be read as written: half the shell, all of the tube surface, two thirds of the rear head, less the tube holes. The superseded reading packs grouped it as $\tfrac12(A_1 + A_2) + \tfrac23(A_3 - A_4)$, which halves the tube surface; for Worked Example 1 that grouping would give 74.0 m² instead of 130.9 m².

[^ps1-type]: The problem does not say whether the boiler is water-tube or fire-tube. The source solution uses the water-tube constant, 0.91. With the fire-tube constant the rated horsepower would be $153.4/1.1 = 139.45$ hp and the percent rating 322.1 %.

[^ps2-props]: The source solution approximated the liquid enthalpies as $c_pT$ ($h_1 = 590.37$, $h_2 = 682.48$ kJ/kg) and used the saturation properties at 4.0 MPa ($h_f = 1087.5$, $h_{fg} = 1712.9$ kJ/kg) for the boiler state at 4.5 MPa, and obtained 3.28 %, 73.65 % and 23.07 %. With the properties at the stated conditions the shares are 3.39 %, 73.48 % and 23.13 %.

[^ps3-arith]: The source solution uses 1 kcal = 4.184 kJ and has an arithmetic slip in the heat absorbed by boiler 1 (4,309,015.2 instead of 4,309,064.4 kJ/h); it obtains 230.64 h. The difference is under 0.1 %.

[^co-constant]: The constant 5744 kcal/kg is the value used in the Bureau of Energy Efficiency (India) boiler guide from which Example 4 is taken. From the heats of formation, the heat not released when 1 kg of carbon burns to CO instead of CO₂ is $283.0\ \text{MJ/kmol} / 12.011 = 23{,}560\ \text{kJ/kg}$, about 5630 kcal/kg (the ASME test code uses 10,160 Btu/lb, 23,630 kJ/kg). With 5630 kcal/kg, $L_5$ in Worked Example 6 is 2.53 % instead of 2.58 %.

[^ps4-data]: The handout lists nitrogen twice (N = 3.7 and N = 1.3) and no moisture. The analysis sums to 100 % only if one of the two is the moisture; since the nitrogen content of coal is normally 1 to 2 %, the solution takes N = 1.3 % and moisture M = 3.7 %. The heating value is printed "31199 kJ/kgK"; the unit is kJ/kg.

[^orsat-sum]: As reported, the dry flue gas analysis adds up to 100.03 %, which is within the reading accuracy of an Orsat apparatus. The dry-gas formula uses ratios of the readings, so the discrepancy has no effect on the result.

[^kgcm2]: 11 kg/cm² is treated as absolute pressure in both items. The book writes $P = 1079.1$ kPa where $(11)(101.325)/1.033 = 1078.97$ kPa. The steam table enthalpy $h_g = 2781$ kJ/kg is read at that pressure. Trap 12 uses "kg/cm² gage" for the boiler classes; a gage reading would need 101.3 kPa added.

[^b7-units]: The stem prints the fuel heat as "30,000 KJ/hr". The solution uses $30{,}000{,}000/3600$ kW. With 30,000 kJ/h the efficiency would exceed 600 %, so 30,000,000 kJ/h (30 GJ/h) is meant.

[^b9-excess]: The stem as printed gives no excess air. The book's solution multiplies the theoretical air by 1.3 (30 % excess air); the 212,830 m³/h answer needs it. Treat 30 % excess air as part of the item. The two items (No. 9 and No. 10) share the data: No. 9 asks the air volume and No. 10 the coal per day.

[^b9-dulong]: The book prints the heating value as 29,930 kJ/kg but its coal figure (21,018.456 kg/h) is from 29,530. With 29,930 the coal would be 20,738 kg/h and the daily coal 497.7 t. Dulong's formula gives 29,530, so the printed 29,930 is a typing slip. The book's V = 212,830 m³/h differs from 212,867 by 0.02 %, also a rounding slip; the choice follows the book.

[^b18-tables]: Values from the old (Keenan and Keyes, English units) tables: 1362.7 Btu/lb at 400 psia and 700 °F, and 249.1 Btu/lb for saturated liquid at 280 °F. The book gets 10.78 short tons/h; the nearest of its choices is 10.75.

[^b13]: The stem says the boiler efficiency is 5 %, but the solution uses 65 % ($0.65 = 1000(1.3)(2257)/[\dot m_f(18{,}400)(4.187)]$, $\dot m_f = 58.59$ kg/h, 853.4 h). The rating of 200 % and the heating surface of 0.91 m² per horsepower in the stem are not needed.

[^day7-api]: The source key prints 44.219 hp from intermediate rounding of the steam rate; exact substitution $\dot m_s(h_s - h_{fw})/35{,}322 = 0.70(50.0)(44{,}620)/35{,}322$ gives 44.213 hp (44.21 hp).
