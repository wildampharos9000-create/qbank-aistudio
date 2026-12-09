---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Basic Occupational Safety and Health
topic: "Fire protection & industrial safety"
subtopic:
  - "Fire protection & industrial safety"
  - Fire protection
  - Industrial safety
concepts:
  - Fire tetrahedron and four extinguishing mechanisms (cooling, smothering, starvation, chain inhibition)
  - Fire classifications (Class A, B, C, D, K) and extinguishing agent compatibility
  - Combustibility, fire walls, means of egress, occupant load, commodity classes, and storage types
  - Portable fire extinguishers (NFPA 10), mounting heights, and PASS operation
  - Fixed special-hazard extinguishing systems (CO2, dry chemical, wet chemical, foam-water, halogenated, clean agent, water mist) and inspection intervals
  - Automatic sprinkler systems (wet-pipe, dry-pipe, pre-action, deluge), alarm check valve retard chambers, and 175 psi pressure zones
  - Standpipe classes (Class I, II, III; manual dry vs. manual wet) and 8-storey building limits
  - Fire alarm systems (NFPA 72), wireless protection, nuisance alarms, and impairment coordinators
  - Philippine Mechanical Engineering Code workroom standards (3,000 mm ceiling, 12 m3 or 424 ft3 per person, 1,000 mm standard railings)
  - Machine guarding within 2,100 mm, chain guards, 300 mm lubrication clearance, and boiler/refrigeration safety clearances
  - Shop safety notices, pouring Babbitt precautions, hierarchy of controls, foreman responsibility, downtime, and 4-stage air pollution alert warnings
  - Engineering factor of safety in static bending, shaft torsion, set-screw holding force, and standard industrial component values
sources:
  - "Labra, Industrial Plant Engineering Reviewer, Fire Protection System (p. 31)"
  - "PME Code PIPE Slides (Philippine Mechanical Engineering Code & Fire Code provisions, slides 3-4, 15, 17, 22-23, 29, 55-98, 111-116)"
  - "PME Code MD Slides (Philippine Mechanical Engineering Code, slides 4, 6, 13, 19, 21, 34, 59-100, 113-114, 124-133, 180-196)"
  - "Philippine Mechanical Engineering Code (PSME Code) commercial and industrial workroom and guarding provisions"
  - "Republic Act No. 9514 (Revised Fire Code of the Philippines) and NFPA 10, 11, 12, 12A, 13, 14, 17, 17A, 25, 72, 750, 2001"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 3 Fuels and Combustion (p. 255) and Ch. 18 Piping System (pp. 623-625)"
  - "Faires & Vallance, Design of Machine Elements (standard factors of safety and set-screw holding force)"
status: unread
board-subject: MESL
semester: 4th Year - 2nd Semester
needs:
  - "[[Combustion and Flue Gas Analysis]]"
  - "[[Piping Systems]]"
tags:
  - Fire-protection-and-industrial-safety
  - Fire-protection
  - Industrial-safety
  - Basic-Occupational-Safety-and-Health
---

# Fire protection & industrial safety

> [!abstract] Overview
> - **Section 1 (Fire science, classes of fire, and extinguishing mechanisms):** Extends the combustion triangle from [[Combustion and Flue Gas Analysis]] to the fire tetrahedron, defines cooling, smothering, starvation, and chain inhibition, classifies Class A through K fires, and collects Philippine Fire Code building and warehouse storage definitions.
> - **Section 2 (Portable extinguishers and fixed special-hazard systems):** Covers portable extinguisher placement (1,500 mm height) and PASS operation, plus fixed $\text{CO}_2$, dry-chemical, wet-chemical, foam-water, halogenated, clean-agent, and water-mist systems, occupancy bans, design discharge rates, and inspection intervals.
> - **Section 3 (Automatic sprinklers, standpipes, and fire alarms):** Covers wet-pipe, dry-pipe, pre-action, and deluge sprinklers, alarm check valve retard chambers, the 175 psi pressure-zone limit, RA 9514 sprinkler triggers (15 m height, 46 m travel distance, 3-storey exception), Class I to III standpipes (8-storey dry vs. wet threshold), and NFPA 72 fire alarm terminology.
> - **Section 4 (Industrial plant safety, workroom standards, and machine guarding):** Covers Philippine Mechanical Engineering Code workroom heights (3,000 mm), worker air volume ($12\text{ m}^3/\text{person}$ or $424\text{ ft}^3/\text{person}$), standard railings (1,000 mm / 42 in.), the 2,100 mm machine-guarding envelope, chain guards, 300 mm lubrication clearance, boiler room exits and clearances, and refrigeration helmet canisters.
> - **Section 5 (Shop safety practices, management, and environmental alerts):** Covers shop safety notices in markers/boards, Babbitt-pouring precautions, piping color codes ([[Piping Systems]]), the hierarchy of hazard controls, foreman responsibility, downtime, productivity, and the four-stage High Air Pollution Alert Warning System.
> - **Section 6 (Factor of safety in mechanical equipment and industrial design):** Covers stress-strength safety margins, standard board-tested factors of safety (springs, belts, flywheels, soil bearing, boilers), and worked design checks for bending bars, shafts in torsion, and set-screw holding forces.
> - **Section 7, Solving Guide, and Appendices:** Seven folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), fourteen board traps (Appendix B), and source mapping with figure inventory (Appendix C).

**Sources.** Fire protection definitions, commodity classes, and storage types come from Labra, *Industrial Plant Engineering Reviewer* (p. 31, cited as Labra). Philippine code rules, NFPA mappings, inspection intervals, workroom clearances, and guarding limits come from the *PME Code PIPE Slides* (slides 3–4, 15, 17, 22–23, 29, 55–98, 111–116), the *PME Code MD Slides* (slides 4, 6, 13, 19, 21, 34, 59–100, 113–114, 124–133, 180–196), and the Philippine Mechanical Engineering Code (PSME Code). Fire-safety statutory rules follow Republic Act No. 9514 (Revised Fire Code of the Philippines) and NFPA 10, 11, 12, 12A, 13, 14, 17, 17A, 25, 72, 750, and 2001. Combustion fundamentals and pipe color/valve conventions tie directly to Capote & Mandawe, *Power Plant Engineering Reviewer* (pp. 255, 623–625). Mechanical factor-of-safety conventions follow Faires and Vallance, *Design of Machine Elements*.

**How to read this pack.** Sections 1 to 3 treat fire prevention, extinguishing agents, and fixed fire-protection hardware. Sections 4 and 5 shift to mechanical shop safety, Philippine Mechanical Engineering Code clearances, guarding, and plant safety administration. Section 6 covers quantitative factor-of-safety calculations tested under industrial safety. Read the physical description before each table or equation, then work through Worked Examples 1 to 7 in order. For full hydraulic sizing of fire pumps (NFPA 20), fire reserve tanks (NFPA 22), and Hazen-Williams fire mains, cross-reference [[Industrial Water Supply, Fire Protection, and Wastewater]].

**Assumed background.** Oxidation chemistry, ignition temperature, flash point, fire point, flammability limits, spontaneous combustion, and dust explosions live in [[Combustion and Flue Gas Analysis]]. Pipe schedules, medium-pressure valves (862 to 1,207 kPa / 125 to 175 psi), gate/globe/check/relief valves, and piping identification color codes live in [[Piping Systems]]. Basic bending stress ($\sigma = Mc/I$) and torsional shear stress ($\tau = 16T/\pi d^3$) from mechanics of materials are used in Section 6.

---

## 1. Fire science and fire classifications

In a boiler furnace or diesel cylinder, combustion stays confined inside refractory walls or steel liners, and operators regulate fuel and air to keep heat release steady ([[Combustion and Flue Gas Analysis]]). An industrial fire breaks out when a combustible solid, vapor, or oil film meets an oxidizer and an ignition source outside that controlled enclosure. Once a flame establishes itself, radiative and convective feedback from the flame heats neighboring fuel faster than the surroundings can carry heat away, so a small spark or overheated bearing grows into a self-sustaining fire.

### 1.1 Fire tetrahedron and extinguishing mechanisms

In [[Combustion and Flue Gas Analysis]] (Section 1), three elements were shown to be necessary for combustion: **fuel**, **oxygen**, and **heat** at or above the ignition temperature. Together these form the **fire triangle**. Preventing the outbreak of fire requires keeping any one of those three elements away from the other two *(Capote & Mandawe p. 255)*.

For flaming combustion in the gas phase, modern fire science adds a fourth element: the **uninhibited chemical chain reaction** of free radicals ($\text{H}\cdot$, $\text{OH}\cdot$, $\text{O}\cdot$) that sustains flame propagation. Adding that fourth face turns the triangle into the **fire tetrahedron**. Removing any one of the four elements extinguishes the fire through a distinct physical or chemical mechanism:

| Tetrahedron Element | Extinguishing Mechanism | Physical / Chemical Action | Typical Plant Agents & Methods |
|---|---|---|---|
| **Heat** | **Cooling** | Lowers the fuel temperature below its ignition or fire point by absorbing sensible and latent heat | Water spray, water fog, water mist (NFPA 750) |
| **Oxygen** | **Smothering** | Excludes air from the fuel surface or dilutes oxygen concentration below the combustion limit (typically $< 15\%$ by volume) | Fire-fighting foam (AFFF), $\text{CO}_2$, fire blankets, steam smothering |
| **Fuel** | **Starvation** | Separates or removes burning or unburned combustible material from the fire zone, or shuts off a supply valve | Closing fuel-oil/gas shutoff valves, moving pallets away, fire breaks |
| **Chain reaction** | **Chemical inhibition** | Captures free radicals in the flame zone and interrupts the branching oxidation reaction | Dry chemical (monoammonium phosphate, $\text{NaHCO}_3$, $\text{KHCO}_3$), clean agents, halogenated agents |

> [!info] Starvation
> **Starvation** is the process of separating or removing the burning or combustible material from the neighborhood of the fire.
>
> In an industrial plant, starvation includes shutting off an emergency fuel-oil or LPG header valve, draining a leaking tank to a safe dump basin, or clearing stacked packaging away from an advancing flame front.
>
> *(Standard fire-protection definition; Labra p. 31 context)*

> [!tip] Quick fact
> **Preventing fire outbreak:** Because fire requires fuel, oxygen, and heat simultaneously, eliminating **any one** of the three prevents ignition. The primary objective of a plant fire prevention program is to **detect and eliminate every possible fire hazard** before ignition occurs.

### 1.2 Fire classifications and agent compatibility

Not every extinguishing agent works on every fuel. Applying the wrong agent can spread the fire, electrocute the operator, or trigger a steam or hydrogen explosion. Fire protection codes group fires into five classes by fuel type *(Labra p. 31; PME Code MD Slides, slides 188–191; NFPA 10)*:

| Fire Class | Fuel Type & Industrial Examples | Primary Hazard if Wrong Agent Used | Effective Agents |
|---|---|---|---|
| **Class A** | Ordinary combustible solids: wood, cloth, paper, rubber, and many plastics | Deep-seated glowing embers re-ignite if only surface-smothered | Water (best cooling), foam, ABC multipurpose dry chemical |
| **Class B** | Flammable and combustible liquids and gases: fuel oil, diesel, gasoline, solvents, paints, LPG | Water sinks beneath burning oil, boils violently, and splashes flaming liquid across the floor | **Foam (most effective for oil fires)**, $\text{CO}_2$, dry chemical (BC or ABC), clean agents |
| **Class C** | Energized electrical equipment: switchgear, transformers, motor control centers, live panels | Water and standard foam conduct electricity back to the operator | $\text{CO}_2$, clean agents, dry chemical (non-conductive); de-energizing converts the fuel to Class A or B |
| **Class D** | Combustible metals: magnesium, sodium, potassium, titanium, aluminum dust | Water reacts exothermically with burning metals, releasing explosive hydrogen gas ($\text{H}_2$) | Specialized Class D dry powder (sodium chloride, graphite, or copper-based powder) applied gently to smother |
| **Class K** | Commercial cooking oils and animal or vegetable fats (deep-fat fryers, canteen hoods) | Water flashes to steam and erupts flaming grease; ordinary dry chemical fails to cool hot oil below autoignition | **Wet-chemical** potassium-carbonate or potassium-acetate agents (saponification blanket) |

![[bosh-fire-01-tetrahedron-classes.webp|600]]
*Figure 1. (a) Fire tetrahedron showing the four elements of flaming combustion and their corresponding extinguishing mechanisms. (b) Compatibility matrix for Fire Classes A through K across common plant extinguishing agents. Drawn for this pack after Labra p. 31, PME Code MD Slides 188–191, and NFPA 10.*

> [!tip] Quick fact
> **Common board traps on fire classes and agents:**
> - **LPG and flammable gases** belong to **Class B**, never Class D (Class D is strictly combustible metals).
> - For **oil fires**, the **foam type** portable extinguisher is recommended as most effective because it forms an aqueous film that seals off flammable vapors and prevents re-ignition.
> - **Sulfur dioxide ($\text{SO}_2$)** is a toxic, corrosive gas and would **never** be found as a fire extinguisher in a boiler fireroom.

### 1.3 Fire-code and warehouse storage definitions

Fire protection engineering designs devices, systems, and processes to protect people, property, and business operations from the effects of fire *(Labra p. 31)*. Philippine board exams test the exact statutory and warehouse definitions below, which control compartmentation, exit design, and sprinkler hazard rating:

> [!info] Fire wall
> A **fire wall** is a structural wall designed to prevent the spread of fire from one side to the other, having a fire-resistance rating of **not less than 4 hours**.
>
> Unlike ordinary partition walls, a true fire wall remains standing even if the building framing on one side fails during a severe fire.
>
> *(Labra p. 31; RA 9514)*

> [!info] Non-combustible and combustible materials
> - **Non-combustibles:** Materials, commodities, packaging, or storage aids that will **not ignite, burn, or liberate flammable gases** when heated to **$745\ ^\circ\text{C}$** (printed as **$749\ ^\circ\text{C}$** in some older board items, matching $1,380\ ^\circ\text{F}$) for **5 minutes** *(Labra p. 31; ASTM E136)*.[^noncomb-temp]
> - **Combustibles:** Materials that will contribute fuel to a fire; sub-divided into **ordinary combustibles** (heats of combustion similar to wood, cloth, or paper, extinguishable by water cooling), **moderate combustibles** (contribute fuel steadily), and **extra combustibles** (highly susceptible to ignition and contribute to high fire intensity and rapid spread) *(Labra p. 31; PME Code MD Slide 195)*.

> [!info] Facility and warehouse storage definitions
> - **Fire service:** An organization charged with the mission of fire prevention and fire protection *(PME Code MD Slide 192; under RA 9514, the Bureau of Fire Protection [BFP])*.[^bfp-pnp]
> - **Means of egress:** A continuous and unobstructed route of exit from any point in a building to a public way *(Labra p. 31; RA 9514)*.
> - **Occupant load:** The maximum number of persons allowed to occupy a particular building or floor area *(Labra p. 31)*.
> - **Exposure:** The exterior presence of combustibles that, if ignited, could cause damage to the storage building or its contents *(Labra p. 31)*.
> - **Available height for storage:** The maximum height at which commodities can be stored above the floor while maintaining required clearance below structural members and sprinkler deflectors *(Labra p. 31)*.
> - **Horizontal channel:** Any uninterrupted space in excess of **$1,524\text{ mm}$ ($5\text{ ft}$ / $1.524\text{ m}$)** in length between horizontal layers of stored commodities *(Labra p. 31)*.[^horiz-channel]

Warehouse fire load depends on both what is stored (**Commodity Classes 1 to 4**) and how high it is stacked (**Storage Types 1 to 3**), because tall piles with horizontal channels allow flames to spread laterally out of reach of overhead sprinkler droplets *(Labra p. 31)*:

| Commodity Class | Composition & Packaging | Representative Examples |
|---|---|---|
| **Class 1** | Essentially non-combustible product on wood pallets, or in ordinary cartons or paper wrapping on wood pallets | Metal parts, canned foods, glass jars |
| **Class 2** | Class 1 products in slatted wooden crates, solid wooden boxes, or equivalent combustible packaging on wood pallets | Incandescent lamps, bottled beverages up to $20\%$ alcohol |
| **Class 3** | Wood, paper, natural-fiber cloth, or products on wood pallets with a limited amount of plastics | Wooden furniture with plastic drawers, paper stock |
| **Class 4** | Products containing an appreciable amount of plastics in paperboard cartons on wood pallets | Small appliances with plastic housings, electronics |

| Storage Type | Solid-Pile Height Limit | Piles with Horizontal Channels |
|---|---|---|
| **Type 1** | Over $4,550\text{ mm}$ ($15\text{ ft}$) up to $6,400\text{ mm}$ ($21\text{ ft}$) | Over $3,650\text{ mm}$ ($12\text{ ft}$) up to $6,400\text{ mm}$ ($21\text{ ft}$) |
| **Type 2** | Not over $4,500\text{ mm}$ ($15\text{ ft}$) | Not over $3,650\text{ mm}$ ($12\text{ ft}$)[^storage-type2] |
| **Type 3** | Non-combustible commodities, or only small concentrations of combustibles incapable of causing appreciable fire damage | Same non-combustible criterion |

> [!example] Worked Example 1. Warehouse Storage Classification and Fire-Mechanism Check
> *(Board-format application built on Section 1 definitions)*
> An industrial plant stores cartoned small appliances with plastic housings on wooden pallets in solid piles $5.2\text{ m}$ high inside a warehouse separated from the adjacent boiler house by a masonry barrier. (a) Identify the commodity class, storage type, and minimum fire-resistance rating of the separating fire wall. (b) If a diesel supply line ruptures in the boiler house and ignites, state the fire class, the most effective portable extinguisher type, and the extinguishing mechanism performed when the operator closes the remote fuel shutoff valve.
>
> **Basis:** Labra p. 31 commodity and storage tables; NFPA 10 fire classes.
>
> **Step 1. Classify commodity, storage type, and fire wall.**
> - Small appliances with appreciable plastic parts in paperboard cartons on wood pallets $\rightarrow$ **Commodity Class 4**.
> - Solid pile height $= 5.2\text{ m} = 5,200\text{ mm}$, which lies between $4,550\text{ mm}$ and $6,400\text{ mm}$ $\rightarrow$ **Storage Type 1**.
> - Separating fire wall minimum fire-resistance rating $\rightarrow$ **not less than 4 hours**.
>
> **Step 2. Classify the diesel spill fire and control actions.**
> - Diesel is a combustible liquid $\rightarrow$ **Class B fire**.
> - Most effective portable extinguisher for oil/liquid fires $\rightarrow$ **Foam type** (forms a vapor-sealing blanket to smother the flame and prevent re-ignition).
> - Closing the remote fuel shutoff valve removes fuel from the fire zone $\rightarrow$ **Starvation**.
>
> > [!success] Answer
> > (a) Commodity Class 4, Storage Type 1, fire wall rating $\ge 4\text{ hours}$; (b) Class B fire, foam-type portable extinguisher, and fuel removal by starvation.

---

## 2. Portable extinguishers and fixed special-hazard extinguishing systems

Fire protection works in layers. When a small incipient fire starts near a welding bench or oil pump, an employee grabs a wall-mounted **portable fire extinguisher** within seconds to stop it before flashover. When a hazard is too intense, too fast-spreading, or too valuable for manual firefighting (such as a maintenance aircraft hangar, a turbine lube-oil enclosure, a commercial deep-fryer hood, or a server room), a **fixed automatic extinguishing system** detects heat or smoke and discharges a tailored agent through permanently piped nozzles.

### 2.1 Portable fire extinguishers (NFPA 10 and RA 9514)

> [!info] Portable fire extinguisher
> A **portable fire extinguisher** is a hand-carried or wheeled device used by building occupants primarily for immediate attack on small, incipient fires *(PME Code MD Slide 196; NFPA 10)*.

To be usable during an emergency, extinguishers must be mounted in plain view along normal paths of travel near room exits (so an operator always has an escape route behind them) and away from direct fire hazards. Under the Philippine Mechanical Engineering Code and RA 9514 guidelines, portable fire extinguishers are mounted at a height of **$1,500\text{ mm}$ ($5\text{ ft}$)** above the floor to the top of the unit (with standard installations placing the handle between $1,200\text{ mm}$ and $1,500\text{ mm}$, and keeping at least $100\text{ mm}$ clearance between the cylinder bottom and the floor) *(PME Code PIPE Slide 93; PME Code MD Slide 95; NFPA 10)*.

Operators discharge a portable unit using the **PASS** sequence: **Pull** the safety pin, **Aim** the nozzle or horn at the base of the fire, **Squeeze** the operating lever steadily, and **Sweep** from side to side across the base of the flames until the fire is out.

### 2.2 Fixed automatic and special-hazard extinguishing systems

> [!info] Automatic fire extinguishing system
> An **automatic fire extinguishing system** is an approved system of devices and equipment that automatically detects a fire and discharges an approved fire-extinguishing agent onto or into the area of fire *(PME Code PIPE Slide 59; PME Code MD Slide 61)*.

Different industrial hazards demand different fixed agents. Selecting the right agent depends on electrical conductivity, residue sensitivity, human occupancy, and fuel chemistry:

> [!info] Carbon dioxide ($\text{CO}_2$) extinguishing system (NFPA 12)
> A system supplying carbon dioxide ($\text{CO}_2$) from pressurized vessels through fixed pipes and nozzles, equipped with a manual or automatic actuating mechanism *(PME Code PIPE Slide 61; PME Code MD Slide 63)*.
>
> **Critical life-safety rule:** Because extinguishing concentrations of $\text{CO}_2$ ($34\%$ or higher by volume) displace oxygen and cause rapid asphyxiation, **$\text{CO}_2$ extinguishing systems shall not be installed in areas normally occupied by persons** *(PME Code PIPE Slide 95; PME Code MD Slide 97)*.
>
> **Inspection and testing:** Operational inspection and testing every **12 months**; high-pressure $\text{CO}_2$ cylinders must be weighed and their hydrostatic test date verified every **6 months** *(PME Code PIPE Slide 81; NFPA 12)*.

> [!info] Dry chemical extinguishing system (NFPA 17)
> A fixed piped system discharging dry chemical powder (such as sodium bicarbonate, potassium bicarbonate, or monoammonium phosphate) to break the flame chain reaction.
>
> **Inspection and testing:** Must be inspected and tested for proper operation every **6 months** *(PME Code PIPE Slide 77; PME Code MD Slide 79; NFPA 17)*.

> [!info] Wet-chemical extinguishing agent (NFPA 17A)
> A solution of water and a **potassium-carbonate-based chemical**, **potassium-acetate-based chemical**, or a combination thereof, forming an extinguishing agent *(PME Code PIPE Slides 70, 89; PME Code MD Slides 72, 91)*.
>
> When sprayed onto burning Class K cooking oils, the alkaline potassium salt reacts with fatty acids (**saponification**) to form a thick, soapy foam crust that cools the oil and blocks oxygen.

> [!info] Foam extinguishing system (NFPA 11 / NFPA 16)
> A special system discharging a foam made from concentrates, either mechanically or chemically, over a hazard area to blanket flammable liquid surfaces *(PME Code PIPE Slides 64, 87; PME Code MD Slides 66, 89)*.
>
> **Code applications and rates:** Foam extinguishing systems are required in **maintenance aircraft hangars** *(PME Code PIPE Slide 78; PME Code MD Slide 80)*. An overhead closed-head foam-water sprinkler system in an aircraft servicing area requires a minimum water-solution discharge rate of **$0.16\text{ gal/min}\cdot\text{ft}^2$ ($6.52\text{ L/min}\cdot\text{m}^2$)** of floor area *(PME Code PIPE Slide 79; PME Code MD Slide 81)*.[^foam-temp]

> [!info] Halogenated systems (NFPA 12A) vs. Clean agents (NFPA 2001)
> - **Halogenated extinguishing system:** A fire-extinguishing system using one or more atoms from the halogen chemical series (**fluorine, chlorine, bromine, and iodine**), historically Halon 1301 ($\text{CF}_3\text{Br}$) *(PME Code PIPE Slides 65, 88; PME Code MD Slides 67, 90)*.
> - **Clean agent:** An **electrically non-conducting, volatile, or gaseous** fire extinguishant that **does not leave a residue upon evaporation** *(PME Code PIPE Slide 62; PME Code MD Slide 64; NFPA 2001)*.
>
> Under the Montreal Protocol and RA 9514, ozone-depleting Halon 1301 is phased out for new installations and replaced by modern clean agents (such as HFC-227ea / FM-200, FK-5-1-12 / Novec 1230, or inert gas blends like IG-541) that protect energized data centers and control rooms without harming occupants at design concentrations.

> [!info] Water mist system (NFPA 750)
> A distribution system connected to a water supply that discharges very fine water droplets (typically $< 1,000\ \mu\text{m}$ diameter) at high velocity to cool the flame rapidly and displace oxygen locally with steam while using far less water than conventional sprinklers *(PME Code PIPE Slide 58)*.

![[bosh-fire-02-extinguisher-fixed-systems.webp|600]]
*Figure 2. (a) Portable fire extinguisher parts, 1,500 mm maximum mounting height, and PASS discharge sequence. (b) Comparison of fixed special-hazard extinguishing systems, occupancy restrictions, and mandatory inspection intervals. Drawn for this pack after PME Code PIPE Slides 77–95 and NFPA 10, 12, 17, 17A, 2001.*

> [!tip] Quick fact
> **Inspection interval memory anchor:**
> - **Dry chemical system** operational inspection/test: **6 months**
> - **High-pressure $\text{CO}_2$ cylinders** weighing and hydrostatic-test verification: **6 months**
> - **$\text{CO}_2$ extinguishing system** full operational test: **12 months**

> [!example] Worked Example 2. Special-Hazard Discharge Flow Sizing (Aircraft Hangar and Pyroxylin Storage)
> *(Board-format design calculation built on PME Code PIPE Slides 76 and 79)*
> Compute the minimum required water-solution flow rate (in $\text{gpm}$ and $\text{L/min}$) for two industrial spaces:
> (a) A $5,000\text{ ft}^2$ aircraft servicing bay protected by an overhead closed-head foam-water sprinkler system (minimum rate $0.16\text{ gpm/ft}^2$), plus the total solution volume required for a $45\text{ min}$ discharge duration.
> (b) A $1,000\text{ ft}^2$ storage room for cellulose nitrate (pyroxylin) plastic articles protected by an approved automatic sprinkler system (minimum discharge rate $1.66\text{ gpm/ft}^2$, per PME Code PIPE Slide 76).
>
> **Basis:** $Q = d_{\text{min}} A$; $1\text{ US gal} = 3.78541\text{ L} = 0.00378541\text{ m}^3$.
>
> **Step 1. Aircraft servicing bay foam-water flow rate and 45-minute volume.**
> $$Q_{\text{hangar}} = (0.16\text{ gpm/ft}^2)(5,000\text{ ft}^2) = 800.0\text{ gpm}$$
> $$Q_{\text{hangar, SI}} = (800.0\text{ gpm})(3.78541\text{ L/gal}) = 3,028.3\text{ L/min}$$
> $$V_{45} = (800.0\text{ gal/min})(45\text{ min}) = 36,000\text{ US gal}$$
> $$V_{45,\text{SI}} = (36,000\text{ gal})(0.00378541\text{ m}^3/\text{gal}) = 136.27\text{ m}^3$$
>
> **Step 2. Pyroxylin (cellulose nitrate) storage sprinkler flow rate.**
> $$Q_{\text{pyrox}} = (1.66\text{ gpm/ft}^2)(1,000\text{ ft}^2) = 1,660.0\text{ gpm}$$
> $$Q_{\text{pyrox, SI}} = (1,660.0\text{ gpm})(3.78541\text{ L/gal}) = 6,283.8\text{ L/min}$$
>
> > [!success] Answer
> > (a) Aircraft hangar: $800.0\text{ gpm}$ ($3,028.3\text{ L/min}$), requiring $36,000\text{ US gal}$ ($136.27\text{ m}^3$) for $45\text{ min}$; (b) Pyroxylin storage: $1,660.0\text{ gpm}$ ($6,283.8\text{ L/min}$).

---

## 3. Automatic sprinklers and standpipe systems

An industrial building's primary water-based defense consists of overhead **automatic sprinklers** (which detect and suppress fire automatically at its point of origin) and vertical **standpipe risers** (which deliver pressurized water to hose outlets on every floor for occupant or firefighter attack). As covered in [[Piping Systems]] (Section 6), all fire-fighting piping, risers, and suppression mains are color-coded **Safety red** so plant personnel can trace and isolate them immediately.

### 3.1 NFPA standards reference map

Board questions test the exact NFPA number for each protection standard *(PME Code PIPE Slides 55–58; PME Code MD Slides 59–60)*:

| Standard | Subject Covered | Board / Modern Edition Note |
|---|---|---|
| **NFPA 10** | Portable fire extinguishers | Selection, mounting, inspection, PASS |
| **NFPA 11 / 16** | Foam and foam-water sprinkler systems | Aircraft hangars, tank farms |
| **NFPA 12** | Carbon dioxide ($\text{CO}_2$) extinguishing systems | Unoccupied spaces only; 12-mo test / 6-mo weigh |
| **NFPA 12A** | Halon 1301 fire extinguishing systems | Legacy halogenated standard (replaced by NFPA 2001) |
| **NFPA 13 / 13A** | Water-based / automatic sprinkler systems | **Board convention flag:** PME Code slides key **NFPA 13A** for water-based fire protection; modern practice uses **NFPA 13** (installation) and **NFPA 25** (inspection, testing, maintenance)[^nfpa-13a] |
| **NFPA 14** | Standpipe and hose systems | Class I, II, III standpipes |
| **NFPA 17** | Dry chemical extinguishing systems | 6-month inspection and test |
| **NFPA 17A** | Wet chemical extinguishing systems | Class K potassium carbonate/acetate systems |
| **NFPA 20 / 22** | Fire pumps / Fire water storage tanks | Detailed hydraulic sizing in [[Industrial Water Supply, Fire Protection, and Wastewater]] |
| **NFPA 72** | National Fire Alarm and Signaling Code | Fire alarm, detection, and notification systems |
| **NFPA 750** | Water mist fire protection systems | Fine-droplet water suppression |
| **NFPA 2001** | Clean agent fire extinguishing systems | Residue-free, electrically non-conductive gases |

### 3.2 Automatic sprinkler systems and the retard chamber

> [!info] Automatic sprinkler system
> An integrated system of underground and overhead piping designed in accordance with fire protection engineering standards, connected to one or more reliable water supplies. The system is usually activated by heat from a fire (melting a fusible link or rupturing a glass bulb) and discharges water over the fire area *(PME Code PIPE Slide 60; Labra p. 31)*.

Four sprinkler architectures handle different plant environments *(Labra p. 31; PME Code PIPE Slide 63; NFPA 13)*:

| System Type | Pipe Contents in Standby | Activation Sequence | Primary Use |
|---|---|---|---|
| **Wet-pipe** | Pressurized water | Heat opens individual closed sprinkler head; water discharges immediately | Standard choice in the Philippines (no freezing risk); fastest response |
| **Dry-pipe** | Pressurized air or nitrogen | Heat opens closed head; air bleeds off; dry-pipe valve trips and fills piping with water | Cold storage rooms and unheated freezers where water would freeze |
| **Pre-action** | Air (atmospheric or low pressure) | Separate smoke/heat detector opens pre-action valve first; water still waits until heat opens a closed head | Museums, data centers, and switchgear rooms sensitive to accidental pipe-break flooding |
| **Deluge** | Atmospheric air (open heads) | Separate detection system opens the deluge valve; water flows out of **all** open sprinkler heads simultaneously | High-hazard, fast-spreading fires: transformers, chemical reactors, fuel-loading racks, aircraft hangars |

**Alarm check valve and retard chamber.** On a wet-pipe riser, a spring- or gravity-loaded **alarm check valve** (a specialized check valve, building on [[Piping Systems]] Section 5) opens whenever water flows upward into the sprinkler piping, routing a small side stream to a water-motor gong and electric alarm pressure switch. Municipal water mains experience brief pressure spikes when pumps start or hydrants shut, which can momentarily lift the clapper even with no fire. To prevent false alarms, wet-pipe alarm check valves include a **retard chamber**, a small holding tank with a restricted bottom drain. A brief pressure surge drains harmlessly out the bottom orifice before the chamber can fill, whereas sustained flow from an open sprinkler head fills the chamber and triggers the alarm. The main purpose of the retard chamber is therefore to **minimize spurious (false) alarms**.

### 3.3 Pressure zones and RA 9514 / PME Code sprinkler triggers

High-rise and large-footprint buildings face two practical limits: excessive hydrostatic pressure at lower floors and long evacuation distances. Philippine code provisions establish fixed numerical thresholds tested verbatim on the board *(PME Code PIPE Slides 75, 76, 90–94; RA 9514)*:

- **Maximum sprinkler head pressure ($175\text{ psi}$):** Sprinkler systems shall be divided into vertical **pressure zones** (or fitted with listed pressure-reducing valves) so that sprinkler heads are never subjected to a working pressure **more than $175\text{ psi}$ ($1,207\text{ kPa}$)** *(PME Code PIPE Slides 75, 94)*. Note that $175\text{ psi}$ ($1,207\text{ kPa}$) is also the upper boundary of the **medium-pressure** valve and fitting class defined in [[Piping Systems]] (Section 5).
- **Business occupancy height trigger:** All business occupancy buildings **over $15\text{ m}$ high** shall be provided with an automatic sprinkler system *(PME Code PIPE Slide 92)*.
- **Flexible / open-plan exit travel trigger:** Any flexible-plan or open-plan building in which the **travel distance to exits exceeds $46\text{ m}$ ($150\text{ ft}$)** must have an approved, supervised automatic sprinkler system *(PME Code PIPE Slide 90)*.
- **Guest-suite / low-rise exterior-exit exception:** Buildings must be protected throughout by an approved supervised sprinkler system, *except* in buildings up to and including **3 storeys in height** where all guest-suite doors open directly outside at street/grade level or to an exterior exit access *(PME Code PIPE Slide 91)*.
- **Cellulose nitrate (pyroxylin) plastic structures:** All structures occupied for manufacture or storage of pyroxylin plastic articles must have an approved automatic sprinkler system discharging at least **$1.66\text{ gal/min}\cdot\text{ft}^2$** *(PME Code PIPE Slide 76)*.

### 3.4 Standpipe systems (NFPA 14 and RA 9514)

When a fire climbs above ground-ladder reach, firefighters cannot haul long hoses up stairwells without crippling friction loss. A **standpipe** is a permanent vertical pipe riser running inside fire-rated stairwells with valved hose connections on every landing *(PME Code PIPE Slides 67–69, 73–74, 83–84; NFPA 14)*:

| Standpipe Class | Hose Connection Size | Intended User | Function |
|---|---|---|---|
| **Class I** | **$2\frac{1}{2}\text{ in.}$ ($65\text{ mm}$)** | Fire department (BFP) and trained heavy-stream personnel | High-volume heavy fire streams; also required (automatic wet or manual wet) throughout **underground buildings** |
| **Class II** | **$1\frac{1}{2}\text{ in.}$ ($38\text{ mm}$)** | Building occupants or fire department during initial response | Lighter, manageable first-aid hose cabinets |
| **Class III** | **Both $1\frac{1}{2}\text{ in.}$ ($38\text{ mm}$) and $2\frac{1}{2}\text{ in.}$ ($65\text{ mm}$)** | Both building occupants and fire department | Combined protection for multi-storey buildings |

Standpipes are also classified by water-supply readiness *(PME Code PIPE Slides 73–74, 83–84; Labra p. 31)*:
- **Manual dry standpipe:** Contains no permanent water supply; relies entirely on a fire department pumper pumping water through the exterior Fire Department Connection (FDC / Siamese connection) to satisfy system demand.
- **Manual wet standpipe:** Connected to a small domestic/water supply solely to keep the piping filled with water (preventing air-fill delay), yet the permanent supply cannot deliver full fire-fighting flow; still requires a fire department pumper via the FDC to deliver system demand.
- **Storey limits (PME Code):** **Dry standpipes (Class I or III)** are limited to **8-storey buildings** (up to 8 storeys). **Wet standpipes (Class I or III)** are required for buildings of **more than 8 storeys**.

### 3.5 Fire alarm systems (NFPA 72) and system management

> [!info] Fire alarm and impairment terminology
> - **Nuisance alarm:** An alarm caused by mechanical failure, malfunction, improper installation, lack of proper maintenance, or an undetermined cause *(PME Code PIPE Slide 66; NFPA 72)*.
> - **Wireless protection system:** A system or part of a system that can transmit and receive alarm/supervisory signals without the aid of wire *(PME Code PIPE Slide 72)*.
> - **Impairment Coordinator:** The designated person responsible for maintaining a particular fire protection system and managing planned or emergency out-of-service impairments *(PME Code PIPE Slide 71; NFPA 25)*.

![[bosh-fire-03-sprinkler-standpipe-zones.webp|600]]
*Figure 3. (a) Multi-storey fire protection layout showing the 175 psi sprinkler pressure-zone limit, Class I/II/III standpipe riser, FDC, and the 8-storey dry-vs.-wet standpipe threshold. (b) Wet-pipe alarm check valve with retard chamber showing how brief supply surges drain safely to prevent spurious alarms. Drawn for this pack after PME Code PIPE Slides 67–94 and NFPA 13, 14.*

> [!example] Worked Example 3. Multi-Storey Static Pressure Check and Standpipe Selection
> *(Board-format code and hydrostatic check built on Sections 3.3–3.4)*
> An 18-storey business office building has a uniform floor-to-floor height of $3.5\text{ m}$ (total elevation rise $H = 63.0\text{ m}$ from the ground-floor pump discharge to the top-floor outlet). A Class I standpipe requires $100\text{ psi}$ residual pressure at the top outlet, and pipe friction loss at design flow is $20\text{ psi}$. Take water specific weight $\gamma_w = 9.81\text{ kN/m}^3$ and $1\text{ psi} = 6.89476\text{ kPa}$.
> (a) Determine whether automatic sprinklers and wet or dry standpipes are required under Philippine code rules.
> (b) Calculate the pump discharge pressure at the ground floor and check whether a pressure-reducing valve (PRV) or vertical pressure zone is required to protect lower-floor sprinkler heads.
>
> **Basis:** Hydrostatic head $\Delta P_{\text{static}} = \gamma_w H$; RA 9514 / PME Code thresholds ($15\text{ m}$ business sprinkler trigger, $8\text{ storeys}$ standpipe split, $175\text{ psi}$ head cap).
>
> **Step 1. Check code triggers.**
> - Building height $H = 63.0\text{ m} > 15\text{ m}$ $\rightarrow$ **automatic sprinkler system required**.
> - Storeys $= 18 > 8$ $\rightarrow$ **wet standpipe (Class I or III) required** (dry standpipe is prohibited above 8 storeys).
>
> **Step 2. Compute hydrostatic pressure and ground-floor pump pressure.**
> $$\Delta P_{\text{static}} = \gamma_w H = (9.81\text{ kN/m}^3)(63.0\text{ m}) = 618.03\text{ kPa}$$
> $$\Delta P_{\text{static, psi}} = \frac{618.03\text{ kPa}}{6.89476\text{ kPa/psi}} = 89.64\text{ psi}$$
> $$P_{\text{base}} = P_{\text{top}} + \Delta P_{\text{static}} + \Delta P_f = 100.0 + 89.64 + 20.0 = 209.64\text{ psi}$$
>
> **Step 3. Compare against the $175\text{ psi}$ sprinkler-head cap.**
> $$P_{\text{base}} = 209.64\text{ psi} > 175\text{ psi}\quad(\text{exceeds limit by } 34.64\text{ psi})$$
> Therefore, the building **must** use vertical pressure zoning or listed PRVs on lower floors so no sprinkler head experiences more than $175\text{ psi}$.
>
> > [!success] Answer
> > (a) Automatic sprinklers and a wet standpipe (Class I or III) are required; (b) $P_{\text{base}} = 209.64\text{ psi}$ ($1,445.4\text{ kPa}$), which exceeds the $175\text{ psi}$ limit, so pressure zoning or PRVs are mandatory on lower floors.

---

## 4. Workroom standards and machine guarding

Walk into a machine shop, boiler house, or manufacturing floor and the physical hazards are immediate: open belt pulleys spinning at $1,800\text{ rpm}$, chain drives pulling at waist height, elevated boiler catwalks with drop-offs, low ceilings trapping heat and fumes, and rotating shafts waiting to snag loose sleeves. The Philippine Mechanical Engineering Code (PSME Code) translates these shop-floor risks into strict dimensional minimums for room volume, guard height, railings, and equipment clearances.

### 4.1 Workroom dimensions and standard railings

| Facility Parameter | Philippine Mechanical Engineering Code Requirement | Source / Board Equivalence |
|---|---|---|
| **Workroom floor-to-ceiling height** (maintenance shop and machinery room) | **At least $3,000\text{ mm}$ ($3.0\text{ m}$)** | PME Code PIPE Slide 112; PME Code MD Slide 114 |
| **Maximum worker density (workspace air volume)** | **Not more than 1 person per $12\text{ m}^3$** | Equivalent to **$424\text{ ft}^3/\text{person}$** ($12 \times 35.3147 = 423.78\text{ ft}^3$) |
| **Standard railing height** (top surface of top rail to floor level) | **At least $1,000\text{ mm}$ ($1.0\text{ m}$)** | PME Code PIPE Slide 111; PME Code MD Slide 113 |
| **Exposed sides of building structures / roof guards** | **At least $42\text{ in.}$ ($1,067\text{ mm}$)** high; roof equipment set at least **$6\text{ ft}$ ($1.83\text{ m}$)** from roof edge (or fitted with rigid rails/parapets) | PME Code PIPE Slides 3–4; PME Code MD Slides 6, 13 |

> [!tip] Quick fact
> **Workroom numbers to memorize verbatim:**
> - Floor-to-ceiling height: **$\ge 3,000\text{ mm}$**
> - Workspace volume: **$12\text{ m}^3/\text{person}$** = **$424\text{ ft}^3/\text{person}$**
> - Standard railing height: **$\ge 1,000\text{ mm}$** (SI indoor) / **$42\text{ in.}$** (exposed building edges)

### 4.2 Machine guarding envelope ($2,100\text{ mm}$ rule)

Human reach above a shop floor extends roughly two meters. Any exposed rotating, reciprocating, or pinching power-transmission component within **$2,100\text{ mm}$ ($7\text{ ft}$)** of the floor or working level can catch clothing, hands, or hair and must be enclosed by a rigid guard *(Philippine Mechanical Engineering Code; Labra p. 28)*:

- **Components requiring guards at $\le 2,100\text{ mm}$ above floor/working level:**
  - Any exposed parts of a **flywheel** (including spoked flywheels or wheels with projections).
  - **Flat-belt and V-belt pulley drives** (crowned, flanged, or step-cone pulleys).
  - **Clutches, cut-off couplings, and clutch pulleys** having projecting parts.
  - **Chains, sprockets, and chain drives.**
  - **Friction drives.**
  - **Screw conveyors:** completely covered with substantial lids when $\le 2,100\text{ mm}$ above floor; guarded by standard railings, substantial covers, or gratings when $\le 600\text{ mm}$ above floor.
- **Bottom-of-guard clearance:** If the bottom of a guard is within **$100\text{ mm}$** of the floor or supporting structure, the bottom face of the guard need not be enclosed.
- **Lubrication while in motion:** Where machine parts must be lubricated while running, lubricating fittings/devices shall be located **at least $300\text{ mm}$** away from dangerous moving parts.
- **Emergency stopping devices:** Each process machine driven by an individual prime mover shall be equipped with an accessible emergency stopping device.

> [!info] Chain guards
> **Chain guards** are fixed-mounted or movable hood guards covering the length of run of power chains.
>
> They prevent both operator contact with moving sprockets/links and whip injury if a loaded roller chain snaps under tension.
>
> *(Philippine Mechanical Engineering Code)*

### 4.3 Boiler room and refrigeration plant safety clearances

Power boilers and industrial refrigeration plants store concentrated thermal, pressure, and toxic-gas energy. The Philippine Mechanical Engineering Code specifies dedicated safety clearances for both *(PME Code PIPE Slides 15, 17, 22–23, 29, 97–98; PME Code MD Slides 19, 21, 34, 124–133)*:

- **Boiler room exits:** At least **2 separate exit doors** so an operator is never trapped behind a steam leak or furnace flashback.
- **Non-fire-resistive building setback:** If the main building is not made of fire-resistive material, boilers shall be located outside at a distance of **not less than $3\text{ m}$** from the outside wall.
- **Boiler overhead clearances:** At least **$2,130\text{ mm}$** between the top of the boiler proper and the ceiling; at least **$915\text{ mm}$** between the highest point of any valve stem and the ceiling for a single or self-contained boiler installation.
- **Overhead boiler catwalk:** Steel catwalk or platform at least **$455\text{ mm}$** wide with standard handrails and toe boards across the tops of adjacent boilers.
- **Boiler safety valves:** Every power boiler requires at least **1 safety valve**; boilers with more than **$46.5\text{ m}^2$** heating surface (printed as $46\text{ m}^2$ on some slides) or generating capacity exceeding **$910\text{ kg/h}$** require **at least 2 safety valves**.
- **Refrigeration plant breathing apparatus:** Helmets and refrigerant gas masks are required for refrigerating plants rated above **$45\text{ kg}$** refrigerant charge (or as specified by local refrigerant class). **Canisters of helmets/respirators** must be removed immediately after use or once the seal is broken; if unused, canisters must be **renewed at least once every 2 years**.

![[bosh-fire-04-workroom-guarding-envelope.webp|600]]
*Figure 4. Cross-section of an industrial workroom illustrating Philippine Mechanical Engineering Code dimensional limits: 3,000 mm minimum ceiling height, 2,100 mm machine-guarding envelope, 300 mm remote lubrication clearance, 1,000 mm (42 in.) standard railing, 12 m3/person air volume, and boiler room clearances. Drawn for this pack after PME Code PIPE Slides 15–112 and PSME Code.*

> [!example] Worked Example 4. Workroom Occupancy Capacity and Code Compliance Audit
> *(Board-format compliance check built on Section 4.1)*
> A proposed factory maintenance shop measures $18.0\text{ m}$ long by $12.0\text{ m}$ wide with a clear floor-to-ceiling height of $3.5\text{ m}$.
> (a) Verify whether the ceiling height complies with the Philippine Mechanical Engineering Code.
> (b) Compute the maximum number of workers permitted in the shop under the $12\text{ m}^3/\text{person}$ workspace rule, and confirm the equivalent English volume requirement in $\text{ft}^3/\text{person}$.
>
> **Basis:** Min. workroom height $= 3,000\text{ mm}$ ($3.0\text{ m}$); max. density $= 1\text{ person}/12\text{ m}^3$; $1\text{ m} = 3.28084\text{ ft}$.
>
> **Step 1. Check floor-to-ceiling height.**
> $$H_{\text{ceiling}} = 3.5\text{ m} = 3,500\text{ mm} \ge 3,000\text{ mm} \quad \text{(Complies)}$$
>
> **Step 2. Compute workroom volume and maximum worker count.**
> $$V_{\text{room}} = L \times W \times H = (18.0\text{ m})(12.0\text{ m})(3.5\text{ m}) = 756.0\text{ m}^3$$
> $$N_{\max} = \frac{V_{\text{room}}}{12\text{ m}^3/\text{person}} = \frac{756.0}{12} = 63\text{ persons}$$
>
> **Step 3. Verify English unit equivalence.**
> $$V_{\text{English}} = (12\text{ m}^3)(3.28084\text{ ft/m})^3 = (12)(35.3147) = 423.78\text{ ft}^3/\text{person} \approx 424\text{ ft}^3/\text{person}$$
>
> > [!success] Answer
> > (a) Complies ($3,500\text{ mm} \ge 3,000\text{ mm}$); (b) maximum **63 persons** ($12\text{ m}^3/\text{person} \approx 424\text{ ft}^3/\text{person}$).

---

## 5. Shop safety practices and environmental alerts

Hardware guards and sprinkler risers protect a plant only when operators follow safe work procedures and supervisors enforce them every shift. In machine, blacksmith, welding, and foundry shops, high-energy operations (cutting tools, flying chips, arcs, and molten metal) require clear visual warnings, disciplined hot-work precautions, and an organizational safety culture.

### 5.1 Shop safety signage and piping identification

- **Best safety practice in an industrial plant:** Provide machines with **appropriate guards** (an engineering control that physically blocks contact even if a worker slips or gets distracted).
- **Best method of avoiding accidents:** Observe **safety precautions** related to the specific job, machine, and workpiece.
- **Mandatory shop signage:** Safety features that must be placed and maintained at **machine, blacksmith, welding, and foundry shops** are **safety notices in markers/boards** (also phrased as safety notices in markings).
- **Pouring Babbitt (bearing-metal foundry safety):** When pouring molten Babbitt metal into a bearing shell, operators must follow all of the following precautions:
  1. Wear full personal protective equipment (safety goggles or face shield, heat-resistant leather gloves, and protective apron).
  2. Thoroughly **dry and preheat** the bearing shell, mandrel, and ladle before pouring, because any trapped moisture flashes instantaneously to steam and violently ejects molten metal.
  3. Work in a **well-ventilated area** to clear lead/antimony fumes and keep flammable materials clear of the pouring bench.
- **Piping color identification (tie-back to [[Piping Systems]] Section 6):** Color-coding overhead plant piping prevents maintenance crews from cutting into live steam, flammable oil, or fire mains. The key safety colors from Capote & Mandawe (p. 625) are **Safety red** (fire-fighting detection and suppression systems), **Safety yellow** (hazardous service), **Brown** (flammable or combustible oils), **Yellow ochre** (gases and vapors), **Green** (water), and **Silver-grey** (steam).

### 5.2 Hierarchy of hazard controls and safety management

Industrial safety engineering ranks hazard controls from most reliable (removing the hazard physically) to least reliable (relying on human behavior or wearable gear):

1. **Elimination:** Physically remove the hazard (e.g., eliminate open-flame heaters in a solvent storage room).
2. **Substitution:** Replace a hazardous material or process with a safer one (e.g., replace ozone-depleting Halon 1301 with a clean agent, or substitute water-based coatings for volatile solvents).
3. **Engineering controls:** Isolate workers from the hazard using hardware (e.g., $2,100\text{ mm}$ machine guards, automatic sprinklers, local exhaust ventilation, emergency stops).
4. **Administrative controls:** Change how people work through rules, training, and warnings (e.g., safety notices in markers/boards, lockout/tagout [LOTO] procedures, hot-work permits, shift rotation).
5. **Personal Protective Equipment (PPE):** Protect the individual worker at the point of exposure (e.g., goggles, face shields, leather gloves, refrigerant masks). PPE is always the last line of defense, never a substitute for machine guards.

**Supervisory accountability and productivity.** On a factory floor, **accident prevention is the foreman's responsibility just as much as production**. Treating safety as secondary to output backfires financially as well as ethically: minor accidents, equipment breakdowns, and waiting for tools create **downtime** (unplanned lost production time). Conversely, an **outstanding safety record directly contributes to high productivity** by minimizing downtime, preventing equipment damage, and maintaining steady workforce morale.

> [!info] Downtime
> **Downtime** is the production time lost due to equipment breakdowns, waiting for tools or materials, minor accidents, and unplanned interruptions.
>
> Reducing workplace accidents and maintaining guarded, inspected machinery lowers unplanned downtime and increases overall plant availability.

### 5.3 High air pollution alert warning system

Industrial boilers, furnaces, and process plants discharge flue gases ($\text{SO}_x$, $\text{NO}_x$, $\text{CO}$, and particulates; see [[Combustion and Flue Gas Analysis]] Section 9) that can accumulate to hazardous ambient levels during atmospheric temperature inversions. Environmental safety codes define a **four-stage High Air Pollution Alert Warning System** in strict escalating order:

1. **Forecast:** Meteorological stagnation is predicted; authorities issue an early advisory and monitor ambient concentrations.
2. **Alert:** Pollutant concentrations reach the first threshold; plants initiate voluntary emission reductions and prepare abatement schedules.
3. **Warning:** Pollutant levels climb further toward hazardous health limits; mandatory curtailment of industrial boilers, incinerators, and high-emission operations takes effect.
4. **Emergency:** Ambient air poses an immediate public-health threat; mandatory shutdown of non-essential industrial operations and traffic restrictions are enforced.

![[bosh-fire-05-hierarchy-controls-alerts.webp|600]]
*Figure 5. (a) Inverted pyramid of the Hierarchy of Hazard Controls mapped to mechanical plant examples. (b) Four-stage escalation ladder of the High Air Pollution Alert Warning System (Forecast, Alert, Warning, Emergency). Drawn for this pack.*

> [!tip] Quick fact
> **Exact board sequence:** The four stages of the High Air Pollution Alert Warning System are **Forecast, Alert, Warning, Emergency**. Memorize them in order from lowest to highest severity.

---

## 6. Factor of safety in mechanical equipment and industrial design

Every mechanical component in a plant (from a crane hoist shaft and cast-iron flywheel to a boiler shell or pulley set screw) carries loads that can spike during startup, shock, or wear. If induced stress reaches the material's yield or ultimate strength, the part fractures and creates a severe shop hazard. Engineers build a deliberate quantitative margin between material strength and operating stress using the **factor of safety ($FS$ or $N$)**.

### 6.1 Defining the factor of safety

> [!info] Factor of safety ($FS$ or $N$)
> The **factor of safety** is the dimensionless ratio of a material's failure strength (yield strength $S_y$ for ductile static design, or ultimate strength $S_u$ / $S_{su}$ for brittle or code-specified design) to the maximum actual or design working stress in the component.
>
> Formula: $FS = \dfrac{S_y}{\sigma_{\max}}$ (ductile bending/axial) or $FS = \dfrac{S_{su}}{\tau_{\max}}$ (torsional shear), where $\sigma_{\max} = K_t \sigma_{\text{nom}}$ when a stress concentration factor $K_t$ is present.
>
> Units: dimensionless (always $> 1.0$ for safe operation).

Higher uncertainty in material properties, impact loading, or bursting energy demands a higher factor of safety. A brittle **cast-iron flywheel** spinning at high speed can shatter with explosive energy and therefore carries a high $FS$ of **10 to 13**, whereas a well-characterized steel **spring in light service** uses **$FS = 1.5$**.

### 6.2 Standard board-tested industrial factors of safety

| Component / Application | Standard Factor of Safety ($FS$) | Engineering Reason & Source |
|---|---|---|
| **Springs (light service)** | **$1.5$** | Controlled alloy steel wire, predictable light cyclic loads *(Faires / Vallance)* |
| **Set screws (steady loading)** | **$3$** (typical problem basis; up to $6$ for shock/eccentric loads) | Accounts for friction uncertainty at the cup-point contact *(Faires / Vallance)* |
| **Machine foundation soil bearing** | **$4$** | Protects against soil settlement and dynamic vibration amplification *(PME Code PIPE Slide 116; MD Slide 4)* |
| **Existing power boilers (minimum)** | **$4.5$** (or **$9$** for horizontal return tubular boilers with continuous lap seams $> 3,650\text{ mm}$) | Accounts for corrosion, thermal fatigue, and seam stress concentration *(PME Code MD Slide 129)* |
| **Reinstalled / secondhand boilers** | **$5$** (butt and double-strap seams) / **$6$** (lap-riveted seams) | Higher margin for aged plates and lap-joint bending *(PME Code MD Slide 130)* |
| **Leather belts (usual)** | **$10$** | Natural organic material with wide strength variability, moisture sensitivity, and lacing/joint weakness *(Faires / Vallance)* |
| **Cast-iron flywheels** | **$10\text{ to }13$** | Brittle material with internal casting stresses and high bursting energy *(Faires / Vallance)* |

![[bosh-fire-06-factor-of-safety-comparison.webp|600]]
*Figure 6. (a) Standard industrial factors of safety tested on the Philippine ME board across mechanical components and boiler/foundation codes. (b) Stress-strength safety margin for Worked Example 5 showing nominal bending stress, stress-concentrated peak stress, and steel yield strength. Drawn for this pack.*

### 6.3 Worked factor-of-safety calculations

> [!example] Worked Example 5. Factor of Safety of a Cantilever Square Steel Bar with Stress Concentration
> *(Standard ME board safety-margin problem)*
> A $1.5\text{ m}$ long, $9\text{ cm} \times 9\text{ cm}$ square steel bar is held firmly at one end (cantilever) and supports a $2,000\text{ kg}$ load at its free end. The steel has a yield strength $S_y = 500\text{ MPa}$, and the stress concentration factor at the fixed support is $K_t = 1.3$. Determine the factor of safety used in the design.
>
> **Basis:** Cantilever bending at fixed end $M = FL$; square section modulus $Z = b^3/6$; $\sigma_{\max} = K_t (M/Z)$; $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Compute end load $F$ and maximum bending moment $M$.**
> $$F = m g = (2,000\text{ kg})(9.81\text{ m/s}^2) = 19,620\text{ N}$$
> $$M = F L = (19,620\text{ N})(1.5\text{ m}) = 29,430\text{ N}\cdot\text{m}$$
>
> **Step 2. Compute section modulus $Z$ and nominal bending stress $\sigma_{\text{nom}}$.**
> $$b = 9\text{ cm} = 0.09\text{ m}$$
> $$Z = \frac{b^3}{6} = \frac{(0.09\text{ m})^3}{6} = 1.215 \times 10^{-4}\text{ m}^3$$
> $$\sigma_{\text{nom}} = \frac{M}{Z} = \frac{29,430\text{ N}\cdot\text{m}}{1.215 \times 10^{-4}\text{ m}^3} = 242.22 \times 10^6\text{ Pa} = 242.22\text{ MPa}$$
>
> **Step 3. Apply stress concentration $K_t$ and compute factor of safety $FS$.**
> $$\sigma_{\max} = K_t \sigma_{\text{nom}} = (1.3)(242.22\text{ MPa}) = 314.89\text{ MPa}$$
> $$FS = \frac{S_y}{\sigma_{\max}} = \frac{500\text{ MPa}}{314.89\text{ MPa}} = 1.588 \approx 1.59$$
>
> > [!success] Answer
> > $FS = 1.59$.

> [!example] Worked Example 6. Factor of Safety of a Solid Circular Shaft in Pure Torsion
> *(Standard ME board torsion safety problem)*
> A $2\text{ in.}$ diameter solid steel shaft has a rated ultimate strength of $50,000\text{ psi}$ and transmits a steady torque $T = 40,000\text{ in.}\cdot\text{lb}$. Find the factor of safety.[^shaft-su]
>
> **Basis:** Solid circular shaft torsional shear stress $\tau = \dfrac{16T}{\pi d^3}$; board convention treats the stated $50,000\text{ psi}$ directly as the shear strength basis $S_{su}$ (see footnote).
>
> **Step 1. Compute maximum torsional shear stress $\tau$.**
> $$\tau = \frac{16 T}{\pi d^3} = \frac{16 (40,000\text{ in.}\cdot\text{lb})}{\pi (2\text{ in.})^3} = \frac{640,000}{8\pi} = 25,464.8\text{ psi}$$
>
> **Step 2. Compute factor of safety $FS$.**
> $$FS = \frac{S_{su}}{\tau} = \frac{50,000\text{ psi}}{25,464.8\text{ psi}} = 1.964 \approx 1.96$$
> *(Note: If the shaft diameter is $1.998\text{ in.}$, $\tau = 25,541.3\text{ psi}$ and $FS = 1.958 \approx 1.95$, matching the common board choice $1.95$.)*
>
> > [!success] Answer
> > $FS \approx 1.96$ (or $1.95$ for $d = 1.998\text{ in.}$).

> [!example] Worked Example 7. Set-Screw Holding Force with Factor of Safety
> *(Standard ME board fastening safety problem)*
> (a) A set screw fastens a pulley to a $2\text{ in.}$ diameter shaft transmitting $3\text{ hp}$ at $150\text{ rpm}$. Find the required set-screw holding force $F_h$ if the factor of safety for steady loading is $FS = 3$.
> (b) An eccentric is fastened to a $3\text{ in.}$ diameter shaft by a set screw. The eccentric center is $1\frac{1}{4}\text{ in.}$ from the shaft center when a tensile rod force of $1,000\text{ lb}$ acts perpendicular to the line of centers. Find the required holding force for $FS = 6$.
>
> **Basis:** Shaft torque $T = \dfrac{63,025 P_{\text{hp}}}{N_{\text{rpm}}}$ (standard board approximation $63,000$ gives exact integer answers); tangential force at shaft surface $F_t = T / r = 2T / d$; required holding force $F_h = FS \cdot F_t$.
>
> **Step 1. Part (a): Pulley on a $2\text{ in.}$ shaft ($r = 1.0\text{ in.}$).**
> $$T = \frac{63,000 \times 3\text{ hp}}{150\text{ rpm}} = 1,260\text{ in.}\cdot\text{lb} \quad (\text{exact } 63,025 \text{ gives } 1,260.5\text{ in.}\cdot\text{lb})$$
> $$F_t = \frac{T}{r} = \frac{1,260\text{ in.}\cdot\text{lb}}{1.0\text{ in.}} = 1,260\text{ lb}$$
> $$F_h = FS \cdot F_t = (3)(1,260\text{ lb}) = 3,780\text{ lb}$$
>
> **Step 2. Part (b): Eccentric on a $3\text{ in.}$ shaft ($r = 1.5\text{ in.}$).**
> $$T = F_{\text{rod}} \cdot e = (1,000\text{ lb})(1.25\text{ in.}) = 1,250\text{ in.}\cdot\text{lb}$$
> $$F_t = \frac{T}{r} = \frac{1,250\text{ in.}\cdot\text{lb}}{1.5\text{ in.}} = 833.33\text{ lb}$$
> $$F_h = FS \cdot F_t = (6)(833.33\text{ lb}) = 5,000\text{ lb}$$
>
> > [!success] Answer
> > (a) $F_h = 3,780\text{ lb}$; (b) $F_h = 5,000\text{ lb}$.

---

## 7. Self-checks

> [!question]- 1. Why is water prohibited on Class B (flammable oil), Class C (energized electrical), and Class D (combustible metal) fires?
> > [!success]- Answer
> > On Class B oil fires, water is denser than oil, sinks underneath, flashes to steam, and splashes burning oil outward. On Class C fires, water conducts electric current back to the operator. On Class D metal fires (such as magnesium or sodium), water reacts violently with the hot metal and releases explosive hydrogen gas.

> [!question]- 2. A plant engineer proposes installing a total-flooding $\text{CO}_2$ extinguishing system inside a staffed main control room so electrical cabinets will not get wet. What code rule does this violate, and what system should be specified instead?
> > [!success]- Answer
> > Philippine code and NFPA 12 prohibit $\text{CO}_2$ extinguishing systems in areas normally occupied by persons because extinguishing concentrations ($\ge 34\%$) cause rapid asphyxiation. Specify an NFPA 2001 **clean agent** system (electrically non-conducting, gaseous, residue-free, and safe for occupied spaces at design concentration).

> [!question]- 3. How does a retard chamber on a wet-pipe sprinkler alarm check valve distinguish a brief municipal water-main pressure surge from a real fire?
> > [!success]- Answer
> > A brief pressure surge lifts the alarm clapper momentarily and sends a small volume of water into the retard chamber, which drains out through a restricted bottom orifice before filling the chamber. A real open sprinkler sustains continuous flow that fills the chamber faster than the drain can empty it, activating the water-motor gong and alarm switch. This minimizes spurious (false) alarms.

> [!question]- 4. A 10-storey commercial building has a business occupancy height of $35\text{ m}$. Are automatic sprinklers required, and can the designer specify a Class I dry standpipe?
> > [!success]- Answer
> > Automatic sprinklers are required because the business occupancy exceeds $15\text{ m}$ in height. A dry standpipe is **not** permitted because dry standpipes (Class I or III) are limited to 8-storey buildings; a 10-storey building requires a **wet standpipe** (Class I or III).

> [!question]- 5. A machine shop has a V-belt drive whose top pulley sits $1.9\text{ m}$ above the floor and whose oil cup must be topped up while running. What two Philippine Mechanical Engineering Code guarding clearances apply?
> > [!success]- Answer
> > First, because the V-belt drive lies within **$2,100\text{ mm}$ ($2.1\text{ m}$)** of the floor, it must be enclosed by a guard. Second, the lubricating device must be piped or located at least **$300\text{ mm}$** away from any dangerous moving part.

> [!question]- 6. A maintenance room is $10\text{ m} \times 8\text{ m}$ with a $2.8\text{ m}$ ceiling. Identify the code violation before even computing occupancy.
> > [!success]- Answer
> > Workrooms (maintenance shops and machinery rooms) must have a floor-to-ceiling height of **at least $3,000\text{ mm}$ ($3.0\text{ m}$)** under the Philippine Mechanical Engineering Code. A $2.8\text{ m}$ ceiling violates the minimum height requirement regardless of floor area.

> [!question]- 7. Why does a cast-iron flywheel require a factor of safety of 10 to 13 while a light-service steel spring uses 1.5?
> > [!success]- Answer
> > Cast iron is brittle (low ductility), prone to internal casting flaws and residual stresses, and stores large rotational kinetic energy whose sudden fracture would hurl heavy fragments across the shop. A light-service steel spring is made of ductile, inspected wire operating under predictable, low-consequence static or gentle loads.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Fire class, extinguishing mechanism, and agent matching
- **Spot it:** Keywords like *ordinary combustibles*, *oil fire*, *LPG*, *energized electrical*, *combustible metals*, *starvation*, *potassium carbonate*, *clean agent*, or *fireroom*.
- **3-Minute Steps:**
  1. Map fuel to class: A = wood/paper/cloth/rubber/plastics; B = flammable liquids & gases (including LPG); C = energized electrical; D = metals (Mg, Na, K, Ti); K = cooking grease.
  2. Match agent: oil fires $\rightarrow$ **Foam**; Class K $\rightarrow$ **Wet chemical** (potassium carbonate/acetate); non-conductive residue-free gas $\rightarrow$ **Clean agent**; toxic gas never used $\rightarrow$ **$\text{SO}_2$**.
  3. Match mechanism: remove fuel = **Starvation**; remove oxygen = **Smothering**; remove heat = **Cooling**; break radicals = **Chain inhibition**.
- **Traps & conventions:** Never put LPG in Class D. Never install $\text{CO}_2$ in occupied areas.
- **Sanity check:** Does the chosen agent conduct electricity (Class C) or react with hot metal (Class D)?

### Pattern 2. Philippine Fire Code & PME Code numerical triggers and inspection intervals
- **Spot it:** Questions asking for *maximum pressure*, *storey limit*, *height*, *travel distance*, *mounting height*, *months interval*, or *NFPA number*.
- **3-Minute Steps:**
  1. Recall the sprinkler/standpipe anchors: max head pressure **$175\text{ psi}$**; business sprinkler height **$> 15\text{ m}$**; open-plan exit travel **$> 46\text{ m}$**; exterior-access guest-suite exception **$\le 3\text{ storeys}$**; dry standpipe **$\le 8\text{ storeys}$**; wet standpipe **$> 8\text{ storeys}$**; underground building = **Class I** wet.
  2. Recall inspection intervals: dry chemical = **6 months**; high-pressure $\text{CO}_2$ cylinder weighing/hydro check = **6 months**; $\text{CO}_2$ system operational test = **12 months**; unused helmet canister renewal = **2 years**.
  3. Recall special discharge rates: aircraft hangar closed-head foam-water = **$0.16\text{ gpm/ft}^2$**; pyroxylin plastic = **$1.66\text{ gpm/ft}^2$**; portable extinguisher height = **$1,500\text{ mm}$**.
- **Traps & conventions:** PME slides key **NFPA 13A** for water-based fire protection and **NFPA 72** for fire alarms. Standpipe Class I = $2\frac{1}{2}\text{ in.}$ ($65\text{ mm}$), Class II = $1\frac{1}{2}\text{ in.}$ ($38\text{ mm}$), Class III = both.
- **Sanity check:** Taller than 8 storeys always requires water standing in the pipe (wet standpipe).

### Pattern 3. Workroom volume, ceiling height, and guarding clearances
- **Spot it:** *Work room*, *maintenance shop*, *standard railings*, *cubic meters per person*, *cubic feet per person*, or *guarded above floor*.
- **3-Minute Steps:**
  1. Check ceiling height $\ge 3,000\text{ mm}$ ($3.0\text{ m}$).
  2. Compute $V = L \times W \times H$ and divide by **$12\text{ m}^3/\text{person}$** (or **$424\text{ ft}^3/\text{person}$**); always round **down** to a whole person.
  3. Guarding anchors: moving drives/flywheels/conveyors within **$2,100\text{ mm}$**; lubrication points **$\ge 300\text{ mm}$** away; standard railing **$\ge 1,000\text{ mm}$** (or **$42\text{ in.}$** on exposed building sides).
- **Traps & conventions:** Do not confuse $12\text{ m}^3$ (workroom air volume per person) with $12\text{ months}$ ($\text{CO}_2$ test interval).
- **Sanity check:** $12\text{ m}^3 \times 35.315 \approx 424\text{ ft}^3$.

### Pattern 4. Factor of safety and set-screw holding force
- **Spot it:** *Factor of safety*, *stress concentration factor $K_t$*, *yield strength*, *ultimate strength*, *torque*, or *set screw holding force*.
- **3-Minute Steps:**
  1. For cantilever bending: $F = mg$, $M = FL$, $Z = b^3/6$ (square) or $bh^2/6$ (rectangle), $\sigma_{\max} = K_t (M/Z)$, $FS = S_y / \sigma_{\max}$.
  2. For solid circular shaft torsion: $\tau = \dfrac{16T}{\pi d^3}$, $FS = S_{su} / \tau$.
  3. For set screw holding force: find torque $T = \dfrac{63,000 P_{\text{hp}}}{N_{\text{rpm}}}$ (or $T = F_{\text{rod}} e$), tangential force $F_t = T / (d/2)$, then multiply by $FS$: $F_h = FS \cdot F_t$.
- **Traps & conventions:** Always divide by the **radius** $r = d/2$, not the diameter $d$, when computing tangential force $F_t = T/r$. Watch SI unit prefixes: $9\text{ cm} = 0.09\text{ m}$, $\text{MPa} = 10^6\text{ N/m}^2$.
- **Sanity check:** A safe mechanical design must give $FS > 1.0$; if your holding force is smaller than $F_t$, you divided by $FS$ instead of multiplying.

---

## Appendix A. Formula sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| **Special-hazard discharge flow** | $Q = d_{\text{min}} A$ | $d_{\text{min}}$ ($\text{gpm/ft}^2$), $A$ ($\text{ft}^2$), $Q$ ($\text{gpm}$); $1\text{ US gal} = 3.78541\text{ L}$ |
| **Fire water reserve volume** | $V = Q \cdot t$ | $Q$ ($\text{gpm}$ or $\text{m}^3/\text{min}$), $t$ ($\text{min}$) |
| **Static hydrostatic head** | $\Delta P_{\text{static}} = \gamma_w H$ | $\gamma_w = 9.81\text{ kN/m}^3$, $H$ ($\text{m}$), $\Delta P$ ($\text{kPa}$); $1\text{ psi} = 6.89476\text{ kPa}$ |
| **Pump base discharge pressure** | $P_{\text{base}} = P_{\text{top}} + \Delta P_{\text{static}} + \Delta P_f$ | Must keep sprinkler heads $\le 175\text{ psi}$ ($1,207\text{ kPa}$) |
| **Maximum workroom occupancy** | $N_{\max} = \left\lfloor \dfrac{V_{\text{room}}}{12\text{ m}^3} \right\rfloor = \left\lfloor \dfrac{V_{\text{room, ft}^3}}{424\text{ ft}^3} \right\rfloor$ | $V_{\text{room}} = LWH$ ($\text{m}^3$ or $\text{ft}^3$); floor-to-ceiling $H \ge 3,000\text{ mm}$ |
| **Factor of safety (bending with $K_t$)** | $FS = \dfrac{S_y}{K_t \sigma_{\text{nom}}}$, $\quad \sigma_{\text{nom}} = \dfrac{M}{Z}$ | $S_y$ ($\text{MPa}$ or $\text{psi}$), $M = FL$ ($\text{N}\cdot\text{m}$), $Z_{\text{sq}} = b^3/6$ ($\text{m}^3$) |
| **Factor of safety (solid shaft torsion)** | $FS = \dfrac{S_{su}}{\tau}$, $\quad \tau = \dfrac{16T}{\pi d^3}$ | $T$ ($\text{in.}\cdot\text{lb}$ or $\text{N}\cdot\text{m}$), $d$ ($\text{in.}$ or $\text{m}$) |
| **Shaft torque from horsepower** | $T = \dfrac{63,025\,P_{\text{hp}}}{N_{\text{rpm}}} \approx \dfrac{63,000\,P_{\text{hp}}}{N_{\text{rpm}}}$ | $P_{\text{hp}}$ ($\text{hp}$), $N_{\text{rpm}}$ ($\text{rpm}$), $T$ ($\text{in.}\cdot\text{lb}$) |
| **Set-screw holding force** | $F_h = FS \cdot F_t = FS \cdot \dfrac{T}{r} = FS \cdot \dfrac{2T}{d}$ | $r = d/2$ ($\text{in.}$ or $\text{m}$), $F_h$ ($\text{lb}$ or $\text{N}$) |

---

## Appendix B. Board traps

1. **LPG is Class B, not Class D:** Class D covers combustible metals (Mg, Na, K, Ti), whereas flammable liquids and gases including gasoline, oil, and LPG belong to Class B.
2. **$\text{CO}_2$ is banned in occupied spaces:** Even though $\text{CO}_2$ leaves no residue on electronics, extinguishing concentrations suffocate people. Use NFPA 2001 clean agents in staffed control rooms.
3. **Inspection interval split (6 vs. 12 months):** Dry-chemical systems are inspected/tested every **6 months**; $\text{CO}_2$ systems are operationally tested every **12 months**, while high-pressure $\text{CO}_2$ cylinders are weighed and checked for hydrostatic test dates every **6 months**.
4. **NFPA 13A vs. NFPA 13 / 25:** Philippine PME Code slides still key **NFPA 13A** for "water-based fire protection system," whereas modern NFPA editions split installation into **NFPA 13** and inspection/maintenance into **NFPA 25**.
5. **Dry vs. wet standpipe 8-storey line:** Dry standpipes (Class I or III) stop at **8 storeys**; anything **more than 8 storeys** requires a wet standpipe.
6. **Manual wet standpipe still needs a fire truck:** A manual wet standpipe keeps water in the riser only to avoid fill delay; it cannot deliver fire-fighting demand without a BFP pumper connected to the FDC.
7. **Retard chamber purpose:** It minimizes **spurious (false) alarms** caused by supply-pressure surges; it does not reduce sprinkler pressure or store fire-fighting water.
8. **Sprinkler pressure cap ($175\text{ psi}$) vs. medium-pressure valves:** Both cap at $175\text{ psi}$ ($1,207\text{ kPa}$). Exceeding $175\text{ psi}$ on lower floors of a tall building requires vertical pressure zoning or listed PRVs.
9. **Non-combustible test temperature ($745\ ^\circ\text{C}$ vs. $749\ ^\circ\text{C}$):** Labra p. 31 prints $745\ ^\circ\text{C}$ for 5 minutes while older board sheets print $749\ ^\circ\text{C}$ ($1,380\ ^\circ\text{F}$); recognize both as the same non-combustibility criterion.
10. **Horizontal channel unit misprint:** Labra p. 31 prints "$1,524\text{ m}$" instead of "$1,524\text{ mm}$" ($5\text{ ft}$ / $1.524\text{ m}$). Always read it as $1,524\text{ mm}$.
11. **Workroom density units ($12\text{ m}^3$ vs. $424\text{ ft}^3$):** Both represent the exact same Philippine Mechanical Engineering Code workspace rule ($12\text{ m}^3 \times 35.3147 = 423.8 \approx 424\text{ ft}^3/\text{person}$).
12. **Standard railing height ($1,000\text{ mm}$ vs. $42\text{ in.}$):** The PME Code asks **at least $1,000\text{ mm}$** for indoor standard railings and **at least $42\text{ in.}$ ($1,067\text{ mm}$)** for guards/rails on exposed sides of building structures.
13. **Helmet canister renewal:** Unused breathing-apparatus canisters must be renewed at least **once every 2 years**, and used or unsealed canisters must be discarded immediately.
14. **Shaft ultimate strength in torsion:** When a board problem gives a single "ultimate strength" ($50,000\text{ psi}$) for a shaft in pure torsion without a shear reduction factor, check whether $S_u / \tau$ matches the choices directly ($1.95$–$1.96$), because using $0.5\,S_u$ would yield $FS < 1.0$.

---

## Appendix C. Source index

### Source mapping

| Source | Pages / Slides | Pack Section(s) |
|---|---|---|
| Labra, *Industrial Plant Engineering Reviewer* | p. 31 (Fire Protection System) | Sections 1.2, 1.3, 3.2, 3.4 |
| Labra, *Industrial Plant Engineering Reviewer* | p. 28 (Screw conveyor guarding) | Section 4.2 |
| *PME Code PIPE Slides* | Slides 3–4 (Roof guards & exposed rails) | Section 4.1 |
| *PME Code PIPE Slides* | Slides 15, 17, 22–23, 29, 97–98 (Boiler & refrigeration safety) | Section 4.3 |
| *PME Code PIPE Slides* | Slides 55–58 (NFPA standards) | Section 3.1 |
| *PME Code PIPE Slides* | Slides 59–66, 70–72, 77–81, 87–89, 95 (Fixed systems & alarms) | Sections 2.2, 3.2, 3.5 |
| *PME Code PIPE Slides* | Slides 67–69, 73–76, 83–84, 90–94 (Standpipes & sprinkler triggers) | Sections 2.1, 3.3, 3.4 |
| *PME Code PIPE Slides* | Slides 111–112, 116 (Railings, workroom height, soil FS) | Sections 4.1, 6.2 |
| *PME Code MD Slides* | Slides 4, 6, 13, 19, 21, 34, 59–100, 113–114, 124–133, 183, 187–196 | Sections 1.2–6.2 |
| Philippine Mechanical Engineering Code (PSME Code) | Workroom density ($12\text{ m}^3$), $2,100\text{ mm}$ guarding, $300\text{ mm}$ lube clearance | Sections 4.1, 4.2 |
| Capote & Mandawe, *Power Plant Engineering Reviewer* | p. 255 (Combustion); pp. 623–625 (Valves, medium pressure, pipe color code) | Sections 1.1, 3.3, 5.1 |
| Faires & Vallance, *Design of Machine Elements* | Standard factors of safety (springs, belts, flywheels) & set-screw holding force | Sections 6.1–6.3 |

### Figure inventory

| Figure File | Section | Description |
|---|---|---|
| `bosh-fire-01-tetrahedron-classes.webp` | Section 1.2 | Fire tetrahedron with four extinguishing mechanisms and Class A–K agent compatibility matrix |
| `bosh-fire-02-extinguisher-fixed-systems.webp` | Section 2.2 | Portable extinguisher parts, 1,500 mm mounting height, PASS sequence, and fixed system inspection table |
| `bosh-fire-03-sprinkler-standpipe-zones.webp` | Section 3.5 | Multi-storey 175 psi pressure zone & 8-storey standpipe layout plus wet-pipe alarm check valve retard chamber |
| `bosh-fire-04-workroom-guarding-envelope.webp` | Section 4.3 | Workroom 3,000 mm ceiling, 2,100 mm machine-guarding envelope, 300 mm lube clearance, 1,000 mm railing, and boiler clearances |
| `bosh-fire-05-hierarchy-controls-alerts.webp` | Section 5.3 | Hierarchy of hazard controls inverted pyramid and four-stage High Air Pollution Alert Warning System |
| `bosh-fire-06-factor-of-safety-comparison.webp` | Section 6.2 | Horizontal bar chart of standard ME board factors of safety and Worked Example 5 stress-strength margin |

[^noncomb-temp]: Labra (p. 31) prints the non-combustibility test temperature as $745\ ^\circ\text{C}$ for 5 minutes, while several Philippine board review sheets print $749\ ^\circ\text{C}$ (converted from $1,380\ ^\circ\text{F}$ in ASTM E136, where $750\ ^\circ\text{C}$ is the modern SI furnace temperature). Both refer to the same non-combustibility definition.
[^bfp-pnp]: Labra (p. 31) refers to the Fire Service as an organization of the "Philippine National Police Fire Department," reflecting pre-1990 terminology. Under Republic Act No. 6975 (1990) and Republic Act No. 9514 (Revised Fire Code of the Philippines), fire protection is mandated to the **Bureau of Fire Protection (BFP)** under the DILG.
[^horiz-channel]: Labra (p. 31) prints "in excess of $1,524\text{ m}$" for a horizontal channel; this is a unit misprint for **$1,524\text{ mm}$** ($5\text{ ft}$ or $1.524\text{ m}$).
[^storage-type2]: Labra (p. 31) prints "Not under $3,650\text{ mm}$" for Type 2 storage with horizontal channels; this is a phrasing slip for **not over $3,650\text{ mm}$** ($12\text{ ft}$), directly complementing Type 1 ("Over $3,650\text{ mm}$ up to $6,400\text{ mm}$").
[^foam-temp]: PME Code PIPE Slide 80 and MD Slide 82 key "$75\ ^\circ\text{F}$" as the answer for quick-response sprinkler temperature in a wet-pipe foam-water system. Physically, $75\ ^\circ\text{F}$ ($23.9\ ^\circ\text{C}$) is normal room temperature, and NFPA 13 ordinary-temperature sprinkler heads activate at $135\ ^\circ\text{F}$ to $170\ ^\circ\text{F}$ ($57\ ^\circ\text{C}$ to $77\ ^\circ\text{C}$), with intermediate heads at $175\ ^\circ\text{F}$ ($79\ ^\circ\text{C}$). The slide's "$75\ ^\circ\text{F}$" is likely a misprint for **$75\ ^\circ\text{C}$** ($167\ ^\circ\text{F}$) or **$175\ ^\circ\text{F}$**, though the board item itself keys $75\ ^\circ\text{F}$.
[^nfpa-13a]: PME Code PIPE Slides 55–56 and MD Slide 59 key **NFPA 13A** as the standard for water-based fire protection systems (an older NFPA recommended practice for sprinkler care and maintenance, now superseded by **NFPA 25** for inspection, testing, and maintenance and **NFPA 13** for sprinkler system installation). Answer NFPA 13A when a board item explicitly presents it as the sole water-based option.
[^shaft-su]: In strict machine design, the ultimate shear strength of ductile steel is roughly $S_{su} \approx 0.5\,S_u$ to $0.75\,S_u$ (or yield shear $S_{sy} \approx 0.5\,S_y$ to $0.577\,S_y$). In this standard board item, dividing $0.5(50,000)$ by $\tau = 25,465\text{ psi}$ gives $0.98 < 1.0$, whereas dividing $50,000\text{ psi}$ directly by $\tau$ gives $1.96$ (and $1.95$ for $d = 1.998\text{ in.}$), showing that the problem uses $50,000\text{ psi}$ directly as the shear strength basis.
