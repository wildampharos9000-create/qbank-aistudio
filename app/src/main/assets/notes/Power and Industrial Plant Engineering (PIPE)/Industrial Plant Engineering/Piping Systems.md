---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Steam distribution, piping & steam traps"
subtopic:
  - "Pipes & fittings"
  - "Pipe materials & joints"
  - "Pipe fittings & valves"
  - Valves
  - Steam traps
concepts:
  - Pipe and tube; nominal pipe size; mill (random) length
  - Pipe materials; black, galvanized, carbon steel, wrought iron and wrought pipe
  - Joints; bell and spigot, butt weld, socket weld, compression
  - Fittings; bull head tee, cross-over, expansion loop, header, manifold, run, saddle and screwed flanges, street elbow
  - Valves; bonnet, gate, globe, check, relief, blow-off and boiler stop-check valves; standard and medium pressure
  - Identification colors for pipes
  - Pipe wall thickness; power piping, industrial gas and air piping, refrigeration piping; coefficient y; mill tolerance
  - Design steam and water velocities; warm-up condensate load
  - Valve and steam trap items of the question bank
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 18 Piping System (pp. 623-627)"
  - "Labra, Industrial Plant Engineering Reviewer, Piping, Commercial Piping & Steam Traps (pp. 29-30)"
  - "PIPE question bank, topic Steam distribution, piping & steam traps (187 items)"
status: unread
board-subject: PIPE
tags:
  - Steam-distribution-piping-and-steam-traps
  - Pipes-and-fittings
  - Pipe-materials-and-joints
  - Valves
  - Steam-traps
semester: 4th Year - 2nd Semester
needs:
  - "[[Pipe Flow, Losses and Networks]]"
  - "[[Pressure Vessels]]"
---

# Piping Systems

> [!abstract] Overview
> - **Pipe and tube (Section 1):** nominal pipe size (NPS), fixed outside diameters, mill lengths, and runs.
> - **Pipe materials (Section 2):** carbon steel, black pipe, galvanized pipe, wrought iron, wrought pipe, cast iron, and copper/brass service limits.
> - **Joints (Section 3):** bell and spigot, butt weld, socket weld, screwed, flanged, and compression joints.
> - **Fittings and flanges (Section 4):** bull head tees, cross-overs, expansion loops, headers, manifolds, saddle and screwed flanges, and street elbows.
> - **Valves (Section 5):** gate, globe, check, relief, blow-off, and stop-check valves, the bonnet, and standard/medium pressure classes.
> - **Identification colors (Section 6):** the eleven-color plant piping code and newer PSME Code keys.
> - **Wall thickness and line sizing (Section 7):** power, industrial gas/air, and refrigeration piping formulas, coefficient $y$, $8/7$ mill tolerance, schedule selection, and design velocities.
> - **Question-bank practice (Section 8):** steam plant valves, refrigeration plant valves, and steam trap families.
> - **Worked examples and Solving Guide (Section 9 and Solving Guide):** six worked problems covering wall thickness, maximum pressure, steam line sizing, and warm-up condensate load, followed by a 3-minute solving guide and Appendices A to C.

**Sources.** Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 18 *Piping System*, pp. 623 to 627 (cited as *Capote & Mandawe*); Labra, *Industrial Plant Engineering Reviewer*, pp. 29 to 30 (cited as *Labra, p. 29* or *p. 30*). The question bank holds 187 items tagged *Steam distribution, piping & steam traps* ([[Steam distribution, piping & steam traps]]); Section 8 collects what those items ask, cited by bank item number, for example *(PIPE Bank #1022)*. ASME piping values not printed in the chapter (coefficient $y$, standard pipe schedules) come from ASME B31.1 and ASME B36.10M and are marked as such.

**How to read this pack.** Sections 1 to 6 establish the physical hardware and the 27 board definitions grouped by function, plus the pipe color code. Section 7 translates hoop stress into the three code wall-thickness formulas and line-sizing velocities. Section 8 organizes the valve and steam trap questions from the bank, and Section 9 works six numerical problems.

**Assumed background.** Friction losses, minor loss coefficients $h_L = K v^2/(2g)$, and pipe networks are covered in [[Pipe Flow, Losses and Networks]]; thin-wall hoop stress ($\sigma = PD/(2t)$), Barlow's formula, and cast-iron flanged joint proportions sit in [[Pressure Vessels]] (Sections 2 and 8); plant steam and feedwater circuits live in [[Steam Power Plant Layout, Circuits and Components]] and [[Steam Generators (Boilers)]].

## 1. Pipe and tube

Walk along a boiler-room pipe rack and you see heavy steel mains feeding steam headers alongside thin-walled copper lines running to pressure gauges and refrigeration coils. Both carry fluids under pressure, yet engineers order them by completely different sizing systems so that valves, flanges, and threading dies always mate without custom machining. If a designer mixes up pipe nominal size with tube actual outside diameter, fittings will not thread or weld onto the line.

> [!info] Pipe
> **Pipe** is a tube with a round cross-section conforming to the dimensional requirements for **nominal pipe size** *(Capote & Mandawe p. 623)*.
>
> A pipe is named by its nominal size (NPS), not by a directly measured bore or outside diameter. For each nominal size up to NPS 12, the nominal size approximates the inside bore in inches, while the **outside diameter (OD) is fixed** (for example, NPS 6 is always 168.3 mm OD for every wall thickness). Since the OD stays constant so standard flanges and threading dies fit, a higher **schedule** (Section 7.5) thickens the wall inward and reduces the inside diameter.

> [!info] Tube
> **Tube** is a hollow product of round or any other cross-section having a continuous periphery *(Capote & Mandawe p. 623)*.
>
> Every pipe is a tube; a tube is a pipe only when it is round and made to nominal pipe sizes. Tubing (copper refrigerant lines, boiler heat-transfer tubes, instrument lines) is specified by its actual outside diameter and actual wall thickness.

![[piping-01-nps-od-schedule.webp|720]]
*Fixed outside diameter across schedules for NPS 6 pipe compared with tube sizing. Drawn for this pack from ASME B36.10M dimensions and Capote & Mandawe p. 623.*

> [!info] Mill length (random length)
> **Mill length**, also known as **random length**: run-of-mill pipe is **4880 to 6000 mm** (16 to 20 ft) in length. Some pipes are made in **double lengths of 9150 to 10,675 mm** (30 to 35 ft) *(Capote & Mandawe p. 624)*.[^mill-length]

> [!info] Run
> **Run** is a length of pipe made of more than one piece of pipe; also the portion of a fitting having its ends in line or nearly so, as distinct from the branch or side opening, as of a tee *(Capote & Mandawe p. 624)*.

> [!tip] Quick fact
> - **Outside diameter is fixed** for a given NPS; rising schedule number reduces the inside diameter.
> - **Single random (mill) length:** 4880 to 6000 mm (16 to 20 ft); **double random length:** 9150 to 10,675 mm (30 to 35 ft).
> - **NPS 14 and above:** the nominal pipe size equals the actual outside diameter in inches (NPS 14 = 14.0 in. = 355.6 mm OD).

## 2. Pipe materials

A plant piping rack carries cold city water, corrosive condensate, high-temperature steam, and liquid ammonia side by side, so a single metal cannot survive every service. Carbon steel handles high steam pressure and thermal shock, zinc-coated steel resists cold-water rust, and cast iron resists underground soil corrosion but cracks under water hammer. Choosing the wrong metal causes rapid pitting, galvanic failure, or brittle rupture.

> [!info] Carbon steel pipe
> A steel pipe which owes its properties chiefly to the **carbon** which it contains *(Capote & Mandawe p. 623)*. It is low-cost, strong, and forms the backbone of power plant steam and feedwater piping *(Labra, p. 30)*.

> [!info] Black pipe
> A steel pipe that has **not been galvanized** *(Capote & Mandawe p. 623)*. The dark surface comes from iron-oxide mill scale formed during hot rolling. Black steel pipe is standard for steam, fuel oil, and compressed-air headers where zinc coating would flake off or contaminate equipment.

> [!info] Galvanized pipe
> A steel pipe **coated with zinc** to resist corrosion *(Capote & Mandawe p. 623)*. The zinc is a sacrificial barrier against rust in cold water and plant service lines, though it is avoided on high-temperature steam lines where zinc can peel into traps and valves.

> [!info] Wrought iron
> Iron refined to a plastic state in a **puddling furnace**. It is characterized by the presence of about **3 % of slag** (1 to 3 % finely divided, uniformly distributed iron silicate) irregularly mixed with pure iron, and by a very low carbon content, about **0.1 % or less** *(Capote & Mandawe p. 624; Labra, p. 30)*.[^wrought-iron]

> [!info] Wrought pipe
> Refers to both **wrought steel and wrought iron** pipe. "Wrought" in this sense means **worked**, as in the process of forming furnace-welded pipe from **skelp** (steel strip), or seamless pipe from plates or billets *(Capote & Mandawe p. 625)*.

Additional commercial piping materials listed for board review *(Labra, p. 30; [[Pressure Vessels]] Section 8.1)*:

- **Cast iron pipe:** used for underground water mains and drainage because it resists soil corrosion and abrasion, though brittle behavior limits it to low pressures (about 0.7 MPa maximum) and forbids water-hammer shock.
- **Alloy steels:** owe their high-temperature strength and creep resistance to alloying elements other than carbon (such as chromium-molybdenum steel for superheated steam above 440 °C and 4 MPa).
- **Copper and brass:** used where flexibility, ease of soldering, or corrosion resistance is needed (water lines and halocarbon refrigerant tubing), though costly and strictly banned in ammonia service because moist ammonia attacks copper alloys.

| Material | Composition / Coating | Primary Plant Service | Key Limitation |
|---|---|---|---|
| Carbon steel pipe | Steel (carbon-strengthened) | Steam, oil, gas, air | Needs corrosion allowance |
| Black pipe | Steel, ungalvanized | Steam, fuel, fire mains | Rusts in aerated cold water |
| Galvanized pipe | Steel, zinc-coated | Cold water, low-temp air | Zinc peels in hot steam |
| Wrought iron | Puddled iron; 1 to 3 % slag; $\le 0.1$ % C | Legacy steam, condensate | Replaced by mild steel |
| Wrought pipe | Worked steel or iron (skelp or pierced) | General power piping | Seamless preferred at high $P$ |
| Cast iron | High-carbon cast iron | Drainage, buried water mains | Brittle ($\le 0.7$ MPa) |
| Copper and brass | Non-ferrous Cu / Cu-Zn | Water, halocarbon refrigerants | Attacked by ammonia ($\text{NH}_3$) |

![[piping-02-pipe-materials-matrix.webp|760]]
*Industrial pipe materials, service envelopes, and key compatibility rules. Drawn for this pack from Capote & Mandawe pp. 623 to 625 and Labra p. 30.*

> [!tip] Quick fact
> - **Black pipe** is ungalvanized **steel** (distinct from cast iron or wrought iron).
> - **Wrought iron** contains **1 to 3 % slag** (iron silicate) from a **puddling furnace** and very low carbon ($\le 0.1$ %).
> - **Ammonia ($\text{NH}_3$)** systems must use **iron or steel** pipe and valves, never copper or brass *(PIPE Bank #3192)*.

## 3. Joints

Standard mill lengths run only 5 to 6 m, so every piping run needs dozens of joints to connect straight lengths, turn corners, and tie into pumps or boilers. A joint must hold internal pressure without weeping while resisting bending from thermal growth and vibration. Underground cast-iron water mains rely on packed bell-and-spigot sockets that tolerate slight ground settling, whereas high-pressure steam lines rely on full-penetration butt welds or bolted flanges.

![[10.1-02-pipe-joints.webp|760]]
*Four pipe joints in upper half-section: (a) bell and spigot, (b) butt weld, (c) socket weld, (d) screwed flange. Drawn for this pack after Capote & Mandawe pp. 623 to 624.*

> [!info] Bell and spigot joint
> The commonly used joint in **cast iron pipe**. Each piece is made with an enlarged diameter or **bell** at one end, into which the plain or **spigot** end of another piece is inserted when laying. The joint is then made tight by **cement, oakum, lead or rubber** caulked into the bell around the spigot *(Capote & Mandawe p. 623)*.

> [!info] Butt weld joint
> A welded pipe joint made with the **ends of the two pipes butting** each other, the weld being around the periphery *(Capote & Mandawe p. 623)*. Ends are usually beveled so weld metal penetrates the full wall thickness. That full-penetration weld gives maximum strength on large high-pressure steam lines.

> [!info] Socket weld
> A joint made by use of a **socket weld fitting**, which has a prepared female end or socket for insertion of the pipe to which it is welded *(Capote & Mandawe p. 624)*. The weld is a fillet weld around the outside of the pipe at the face of the socket, common on small-bore (NPS 2 and under) high-pressure lines where aligning a butt weld is awkward.

> [!info] Compression joint
> A **multi-piece joint** with cup-shaped threaded nuts which, when tightened, compress tapered sleeves (ferrules) so that they form a tight joint on the periphery of the **tubing** they connect *(Capote & Mandawe p. 623)*.

In broader industrial practice, pipe connections fall into four classes *(Labra, p. 30; [[Pressure Vessels]] Sections 8.3 and 8.4)*:

- **Packed joints:** leaded bell-and-spigot, plain-end, and sleeve couplings for low-pressure buried lines.
- **Screwed (threaded) joints:** couplings, nipples, and **unions** (three-piece fittings that allow dismantling without turning the pipe), typically used below NPS 2 to 4 (pipes under 100 mm are commonly screwed, *(MESL Elements #1653)*).
- **Flanged joints:** companion flanges (loose, screwed, shrunk, riveted, or welded to the pipe) bolted with a gasket between faces for medium/high pressures and equipment connections.
- **Welded joints:** fusion joints using gas or metal-arc welding (butt weld and socket weld) for permanent, leak-free steam mains.

> [!tip] Quick fact
> - **Bell and spigot** = **cast iron** pipe sealed with **cement, oakum, lead, or rubber**.
> - **Socket weld** uses a female socket and an external fillet weld; **butt weld** joins beveled ends edge-to-edge.
> - **Compression joints** grip smooth **tubing** via tapered sleeves compressed by threaded nuts.

## 4. Fittings and flanges

Pipes rarely run in a straight line from boiler to load: they branch to multiple machines, step around structural columns, and connect to curved boiler drums. Fittings turn flow, divide streams, and absorb thermal expansion, while flanges bolt pipe ends to valves and vessels so heavy equipment can be unbolted for overhaul. Without expansion loops or proper branch fittings, thermal growth pushes directly on pump nozzles and cracks casings.

![[10.1-03-pipe-fittings.webp|800]]
*Fittings defined in Chapter 18: (a) tee and bull head tee, (b) street elbow, (c) cross-over, (d) expansion loop, (e) header, (f) saddle flange. Drawn for this pack after Capote & Mandawe pp. 623 to 624.*

> [!info] Bull head tee
> A **tee the branch of which is larger than the run** *(Capote & Mandawe p. 623)*. Used when two smaller opposed lines merge into a larger outlet, or one large supply feeds two smaller opposing runs.

> [!info] Street elbow
> An elbow with a **male thread on one end and a female thread on the other** *(Capote & Mandawe p. 624)*. It screws directly into another female fitting without needing a short pipe nipple between them, which saves space in tight corners.

> [!info] Cross-over
> A small fitting with a **double offset**, or shaped like the letter **U with the ends turned out**. It is made only in small sizes and is used to pass the flow of one pipe past another when the pipes are in the same plane *(Capote & Mandawe p. 623)*.

> [!info] Expansion loop
> A **large-radius bend** in a pipe line to absorb the **longitudinal expansion** of the line due to heat *(Capote & Mandawe p. 623)*.
>
> A steel steam main expands roughly 1.1 to 1.3 mm per meter for every 100 °C temperature rise. When fixed between anchors, the loop's flexible legs bend slightly to absorb that growth instead of buckling the pipe or overloading boiler and turbine nozzles.

> [!info] Header
> A large pipe or drum into which **each of a group of boilers** is connected *(Capote & Mandawe p. 624)*. It collects steam at a common pressure and distributes it to branch mains.

> [!info] Manifold
> A fitting with a **number of branches in line** connecting to smaller pipes. The term is used largely interchangeably with header *(Capote & Mandawe p. 624)*.

> [!info] Saddle flange
> A flange **curved to fit a boiler or tank** and to be attached to a threaded pipe *(Capote & Mandawe p. 624)*.

> [!info] Screwed flange
> A flange **screwed on the pipe**, which it connects to the adjoining pipe *(Capote & Mandawe p. 624)*.

> [!tip] Quick fact
> - **Bull head tee:** branch diameter is **larger** than the run diameter.
> - **Street elbow:** **male thread** on one end, **female thread** on the other (saves a nipple).
> - **Cross-over:** U-shaped double offset that lets one small pipe pass over another in the **same plane**.

## 5. Valves

Every piping circuit needs mechanical gates and plugs to start flow, throttle pressure, stop backflow into idle pumps, and vent excess pressure before a vessel bursts. A valve body sits bolted or welded inline while an internal disc, wedge, or hinged flapper moves across the flow stream, guided by a stem passing through a packed **bonnet**. Picking the wrong valve body ruins equipment: throttling with a gate valve erodes the wedge seat in days, while isolating with a globe valve wastes pumping head continuously.

![[10.1-05-gate-globe-check-valves.webp|800]]
*Gate, globe, and check valves in schematic section. Drawn for this pack after Capote & Mandawe pp. 623 to 624.*

> [!info] Gate valve
> A valve employing a **gate, often wedge-shaped**, that lifts from the seat to open flow. Gate valves have **less resistance to flow than globe valves** *(Capote & Mandawe p. 624)*.
>
> Because a partly open wedge vibrates and suffers high-velocity wire-drawing erosion along its bottom edge, gate valves are operated **fully open or fully closed** for isolation, never for throttling.

> [!info] Globe valve
> A valve with a somewhat **globe-shaped body** with a manually raised or lowered **disc** which, when closed, rests on a **seat** so as to prevent the passage of a fluid *(Capote & Mandawe p. 624)*.
>
> Flow makes two sharp turns through the horizontal seat ring, creating high head loss even when wide open, but allowing smooth, stable **throttling and flow regulation** at any disc lift.

> [!info] Check valve
> A valve designed to allow a fluid to pass through **in one direction only** *(Capote & Mandawe p. 623)*. Forward fluid pressure lifts the disc or swings the flapper open; reverse flow or gravity slams it shut to protect pumps and boilers from backflow.

> [!info] Relief valve
> A valve designed to **open automatically to relieve excess pressure** *(Capote & Mandawe p. 624)*. For compressible steam or gas service, spring-loaded **safety valves** pop open rapidly at the set pressure, whereas **relief valves** open proportionally for liquids or less severe service *(Labra, p. 30)*.

> [!info] Bonnet
> The part of a valve used to **guide and support the valve stem** *(Capote & Mandawe p. 623)*. It forms the removable upper pressure boundary of the valve body and houses the stuffing box (stem packing).

> [!info] Standard pressure and Medium pressure
> - **Standard pressure:** cast-iron flanges, fittings, and valves rated up to a maximum steam working pressure of **862 kPa** (125 psi) *(Labra, p. 29)*.
> - **Medium pressure:** when applied to valves and fittings, implies suitability for a working pressure of **862 to 1207 kPa** (125 to 175 psi) *(Capote & Mandawe p. 624; Labra, p. 29)*.

Three specialized plant valves also appear in board review *(Labra, p. 30)*:

- **Blow-off valves:** fitted to the lowest point of a boiler mud drum to purge accumulated sludge and sediment, reduce dissolved solids concentration, and lower water level rapidly in emergencies.
- **Control and regulating valves:** thermostatically or mechanically actuated valves that automatically hold water level, steam pressure, or flow rate at a setpoint.
- **Boiler outlet valves (stop-check / automatic non-return):** installed on the steam outlet of boilers operating in parallel so that if one boiler's pressure drops below header pressure, the valve closes automatically and blocks backflow from the other boilers.

| Valve | Flow Path | Primary Duty | Resistance When Open |
|---|---|---|---|
| Gate | Straight through; wedge lifted clear | Isolation (fully open or closed) | Low |
| Globe | Turns up through horizontal seat | Throttling and regulation | High |
| Check | Hinged flapper or lift disc | One-way backflow prevention | Moderate |
| Plug cock | Quarter-turn bored plug | Quick shutoff | Low (less than globe) |
| Relief / Safety | Side discharge on overpressure | Overpressure protection | Closed in normal service |
| Stop-check | Guided disc with stem | Parallel boiler outlet isolation | Moderate |

> [!tip] Quick fact
> - **Gate valve:** isolate only (**fully open or fully closed**); low resistance.
> - **Globe valve:** **throttle and regulate**; high pressure drop even wide open.
> - **Medium pressure class:** **862 to 1207 kPa** (125 to 175 psi); **Standard pressure:** up to **862 kPa** (125 psi).

## 6. Identification colors for pipes

In an operating plant, dozens of insulated or painted lines run overhead in parallel racks, and opening the wrong drain or cutting into the wrong header can release live steam, acid, or flammable oil. Standardizing pipe paint or color bands lets any operator or firefighter identify line contents at a glance without tracing the pipe back to its source pump or tank.

The identification of piping by color, or by color bands at convenient locations, shall be as follows *(Capote & Mandawe p. 625; Labra, p. 29)*:[^colors]

| No. | Contents | Color |
|---|---|---|
| 1 | Water | Green |
| 2 | Steam | Silver-grey |
| 3 | Acids and alkalis | Violet |
| 4 | Air | Light blue |
| 5 | Electricity | Light orange |
| 6 | Communications | White |
| 7 | Oils, mineral, vegetable or animal; flammable or combustible | Brown |
| 8 | Gases in either gaseous or liquefied form; vapours; pneumatically conveyed fumes and materials | Yellow ochre |
| 9 | Other fluids, including drainage pipes unless the drain is to a particular service | Black |
| 10 | Fire fighting materials, including detection and suppression systems | Safety red |
| 11 | Hazardous service (generally with another identification of the contents) | Safety yellow |

![[10.1-01-pipe-identification-colors.webp|720]]
*Standard plant pipe identification color bands. Drawn from Capote & Mandawe p. 625.*

Two items in the question bank are keyed to colors outside the table above: **acetylene, orange** *(PIPE Bank #2578)*, and **ammonia, yellow**, "according to the new PSME Code" *(Ref Prob #73)*. Under the 11-color table above, both gases fall under **yellow ochre**; the bank items follow a separate edition of the code, so answer by the edition named in the stem.

> [!tip] Quick fact
> - **Water** = Green; **Steam** = Silver-grey; **Air** = Light blue; **Oil** = Brown; **Fire fighting** = Safety red.
> - **Acids/alkalis** = Violet; **Electricity** = Light orange; **Gases** = Yellow ochre (or orange/yellow in items citing a newer PSME Code).

## 7. Pipe wall thickness and line sizing

Choosing a pipe requires two linked checks: the inside diameter must be large enough to carry the required mass flow without excessive velocity or pressure drop, and the wall must be thick enough to hold internal pressure plus corrosion and threading allowances. Because pipes are ordered by nominal wall thickness while steel mills ship walls up to 12.5 % thinner than nominal, the engineer always scales the calculated minimum thickness up before picking a commercial schedule.

### 7.1 Where the thickness formula comes from

Cut a length $L$ of pipe along a diameter. The internal pressure $P$ pushes on the projected area $DL$ with force $PDL$, and the two cut walls of total area $2tL$ carry that load at hoop stress $S$:

$$2\,S\,t\,L = P\,D\,L \quad \Longrightarrow \quad t = \dfrac{P\,D}{2S}$$

This is **Barlow's formula** (also derived in [[Pressure Vessels]] Section 5.4). Code piping formulas keep this form and add two adjustments: a $2yP$ term in the denominator to account for non-uniform radial stress across a finite wall when using the **outside** diameter $D$, and an **allowance $C$** for metal lost to threading, corrosion, or mechanical handling.

![[10.1-04-hoop-stress-and-wall-thickness.webp|760]]
*Free body of half a pipe: internal pressure force $PDL$ balanced by hoop force $2StL$ in the cut walls. Drawn for this pack.*

### 7.2 Power piping

> [!info] Power piping systems
> **Power piping systems** include all steam, water and oil piping and the component parts such as the pipes, flanges, bolts, gaskets, valves and fittings for **steam generating plants, central heating plants and industrial plants** *(Capote & Mandawe p. 625)*.

> [!info] Minimum wall thickness, power piping
> Formula: $t_m = \dfrac{P\,D}{2S + 2yP} + C$[^power-formula]
>
> $t_m$ = minimum pipe wall thickness, mm; $P$ = maximum internal service pressure, kPa; $D$ = outside diameter of pipe, mm; $S$ = allowable stress in the material, kPa; $y$ = temperature-material coefficient from the table below; $C$ = allowance for threading, mechanical strength, or corrosion, mm.
>
> Units: mm, with $P$ and $S$ in the same unit
>
> *(Capote & Mandawe p. 626)*

**Values of the coefficient $y$** *(ASME B31.1, Table 104.1.2(A); not printed in the chapter)*[^y-coefficient]

| Material | 482 °C (900 °F) and below | 510 °C (950 °F) | 538 °C (1000 °F) and above |
|---|---|---|---|
| Ferritic steels | 0.4 | 0.5 | 0.7 |

| Material | 566 °C (1050 °F) and below | 593 °C (1100 °F) | 621 °C (1150 °F) and above |
|---|---|---|---|
| Austenitic steels | 0.4 | 0.5 | 0.7 |

Other ductile metals take $y = 0.4$ and cast iron takes $y = 0$ (valid for $t_m < D/6$). For carbon steel below 482 °C, $y = 0.4$ makes the denominator pressure term $2yP = 0.8P$.

> [!info] Mill tolerance and nominal wall thickness
> All pipe furnished by the mill is subject to a **12½ % variation in wall thickness**. The minimum thickness $t_m$ is therefore multiplied by **8/7** to obtain the **nominal** wall thickness *(Capote & Mandawe p. 626)*.
>
> Formula: $t = \dfrac{8}{7}\,t_m$
>
> A pipe ordered at nominal thickness $t$ may arrive as thin as $(1 - 0.125)\,t = \tfrac{7}{8}\,t$. Setting $\tfrac{7}{8}\,t = t_m$ gives $t = \tfrac{8}{7}\,t_m$.
>
> Example: $t_m = 4.516$ mm gives $t = 5.161$ mm (Worked Example 1).

### 7.3 Industrial gas and air piping

> [!info] Industrial gas and air piping systems
> These systems include the air and gas piping of **mines, power plants, industrial plants and gas manufacturing plants** *(Capote & Mandawe p. 626)*.[^gas-scope]
>
> The minimum wall thickness for the designated pressure, for temperatures **not exceeding 232 °C**, is
>
> Formula: $t_m = \dfrac{P\,D}{2S + 0.8P} + C$
>
> $P$ = maximum allowable operating pressure, kPa; $D$ = outside diameter, mm; $S$ = maximum allowable hoop stress, kPa; $C$ = corrosion allowance, mm.
>
> *(Capote & Mandawe p. 626)*

### 7.4 Refrigeration piping

> [!info] Refrigeration piping systems
> Refrigeration piping comprises **all refrigerant and brine piping**, wherever used and whether erected on the premises or factory assembled *(Capote & Mandawe p. 626)*.[^refrig-typo]
>
> Formula: $t_m = \dfrac{P\,D}{2S + 0.8P} + C$
>
> $P$ = maximum internal service pressure, kPa; $D$ = outside diameter, mm; $S$ = allowable stress in the material due to internal pressure, kPa; $C$ = allowance for threading, mechanical strength, or corrosion, mm.
>
> *(Capote & Mandawe p. 627)*

**The three formulas compared**

| System | Formula | Pressure Term | Scope / Limit |
|---|---|---|---|
| Power piping | $t_m = \dfrac{PD}{2S + 2yP} + C$ | $2yP$ ($0.8P$ when $y = 0.4$) | $y$ varies with steel and temperature |
| Industrial gas and air | $t_m = \dfrac{PD}{2S + 0.8P} + C$ | $0.8P$ | Temperatures up to 232 °C |
| Refrigeration | $t_m = \dfrac{PD}{2S + 0.8P} + C$ | $0.8P$ | Refrigerant and brine lines |

All three reduce to the same equation when $y = 0.4$. In every case, $D$ is the **outside** diameter, $C$ is added after the pressure fraction, and the sum $t_m$ is multiplied by $8/7$ before selecting a commercial schedule.

### 7.5 Choosing the pipe schedule and line diameter

To pick a commercial pipe after finding $t = \frac{8}{7} t_m$, select the lightest **schedule** whose nominal wall equals or exceeds $t$ *(ASME B36.10M; not printed in the chapter)*:

| NPS | Outside Diameter, mm | Schedule 40 Wall, mm | Schedule 80 Wall, mm |
|---|---|---|---|
| 2 | 60.3 | 3.91 | 5.54 |
| 4 | 114.3 | 6.02 | 8.56 |
| 6 | 168.3 | 7.11 | 10.97 |
| 8 | 219.1 | 8.18 | 12.70 |

The schedule number is estimated directly from working pressure and allowable stress *(Labra, p. 29)*:

$$\text{Schedule No.} \approx \dfrac{1000\,P}{S}$$

where $P$ (gauge pressure) and $S$ (working stress) are in the same unit. Because this quick estimate omits the allowance $C$ and mill tolerance, always verify with $t_m$ and $t = \frac{8}{7}t_m$.

To size the **inside diameter** $D_i$ before selecting NPS, use continuity ($\dot{V} = \dot{m} v = \frac{\pi}{4} D_i^2 V$) with typical plant design velocities *(Labra, p. 29)*:

| Fluid Service | Design Velocity Range, m/s |
|---|---|
| Water | 1.5 to 3.0 |
| High-pressure saturated steam | 25 to 50 |
| High-pressure superheated steam | 50 to 77 |
| Atmospheric exhaust steam | 40 to 60 |
| Low-pressure exhaust steam | 100 to 120 |

> [!tip] Quick fact
> - **$D$ is always the outside diameter** in all three code wall-thickness formulas.
> - **Mill tolerance = 12.5 %**, so nominal wall $t = \frac{8}{7} t_m$ (never $1.125\,t_m$), and minimum delivered wall is $\frac{7}{8} t$.
> - **Schedule estimate:** $\text{Schedule} \approx 1000\,P/S$ ($P$ and $S$ in the same unit).

## 8. Valves and steam traps in the question bank

Because Capote & Mandawe Chapter 18 defines valves only briefly, the 187-item question bank draws heavily on applied valve placement, steam trap mechanisms, and refrigeration loop controls. Board items frequently swap trap families (thermostatic vs. thermodynamic) or test which valve opens first when securing a refrigeration compressor.

### 8.1 Steam plant valves and piping practice

| Question | Keyed Answer | Bank Items |
|---|---|---|
| How are gate valves operated? | **Completely open or completely closed**, never throttled | PIPE Bank #1018 |
| Steam header valves should be | **Gate** valves | PIPE Bank #1019 |
| Resistance of an OS&Y (outside screw and yoke) gate valve when open | **No resistance** to the flow of steam | PIPE Bank #1020 |
| Valve for throttling flow | **Globe** valve | PIPE Bank #1022 |
| Valve that isolates and regulates, with high pressure drop even wide open | **Globe** valve | PIPE Bank #2980 |
| Valve that passes fluid in one direction only | **Check** valve | PIPE Bank #2602, #2948 |
| Feedwater valve that opens and closes automatically | **Check** valve | PIPE Bank #1004 |
| Resistance of a plug cock | **Less** than a globe valve | MDSP IBONG #575 |
| Valve with a fusible member that melts at a set temperature | **Fusible** valve (plug) | IBONG #685 |
| Device keeping live steam out of a pressure-gauge Bourdon tube | A **siphon** (condensate-filled loop) | PIPE Bank #968 |
| Valve fitted before the siphon so the gauge can be changed | **Gate** valve | PIPE Bank #986 |
| Pressure surge in a long pipe from sudden valve closure | **Water hammer** | PIPE Bank #2723 |
| Minor losses at fittings and valves depend on | **Kinetic energy** (velocity head), $h_L = K v^2/(2g)$ | PIPE Bank #169 |
| Mating stop valves joining or separating system sections | **Companion** valves | PIPE Bank #42 |
| Service valve for dual pressure-relief devices (one active, one isolated) | **Three-way** valve | PIPE Bank #51 |
| Fitting with two openings that turns flow 90° | **Elbow** | MDSP IBONG #574 |
| An "offset" in pipe fitting | A **bend** in the pipe | MDSP IBONG #559 |
| Tools for cutting and checking pipe threads | Cut with **pipe stock and die**; check internal with **plug gage**, external with **ring gage** | MDSP IBONG #581; MD Elements #317, #318 |
| Main purpose of a steam distribution manifold | An **extra separating function** | PIPE Bank #2781 |
| Tubing left unenclosed and exposed to crushing or puncture | **Unprotected tubing** | PIPE Bank #52 |
| Joints of refrigerant tubing | **Silver soldered** | PIPE Bank #1897 |
| Test for pipe used for coiling in sizes of 2 in. and under | **Bend** test | MD Elements #154 |
| Valve seats are usually | **Screwed in or pressed in** | MDSP IBONG #551 |

### 8.2 Refrigeration plant valves

![[piping-07-refrigeration-valves.webp|760]]
*Refrigeration plant valve locations around the vapor-compression loop. Drawn from PIPE question bank items #61, #628, #1609, #1624, #1709, #1846, and #1869.*

| Question | Keyed Answer | Bank Items |
|---|---|---|
| Other name for the liquid receiver outlet valve | **King valve** | PIPE Bank #628, #1629 |
| Location of the charging valve | Between the **king valve and expansion valve** | PIPE Bank #1624, #3195 |
| First step when securing a refrigeration system | **Close the king valve** (pump down) | PIPE Bank #1846 |
| Classification of a solenoid valve | **Magnetic stop valve**, actuated by an electromagnetic coil | PIPE Bank #2603, #3025, #1901 |
| Mounting of the solenoid coil | **Vertically above** the valve | PIPE Bank #1762, #1913 |
| What the solenoid valve controls | **Flow of refrigerant to the expansion valve** | PIPE Bank #1709, #1774 |
| What controls the solenoid valve | **Temperature of the refrigerated space** (thermostat) | PIPE Bank #1618, #1719 |
| One compressor serving several rooms: what holds each room's temperature | Its **solenoid valve** (opening starts compressor) | PIPE Bank #1894, #1912 |
| Closing the solenoid valve stops the compressor via | **Low-pressure cutout** switch | PIPE Bank #1662, #1775, #1889 |
| Location of the relief valve | **Discharge side of compressor**, between compressor and discharge stop valve (or in compressor head) | PIPE Bank #1609, #1627, #1643 |
| Valve type not used as a compressor suction or discharge valve | **Gate** (compressors use ring, plate, or diaphragm valves) | PIPE Bank #1851 |
| What stops the compressor before the relief valve opens | **High-pressure cutout** control | PIPE Bank #1692, #1858, #1902 |
| Back-pressure regulating valve | Maintains a **fixed pressure in the evaporator coils** | PIPE Bank #1869, #1895 |
| Not a location of a service valve | **Outlet of the condenser** (service valves sit at compressor suction, discharge, and receiver outlet) | PIPE Bank #61 |
| Material of valves and piping in an ammonia system | **Iron and steel** (ammonia attacks copper/brass)[^ammonia] | PIPE Bank #3192; Pinoybix REFRI #4 |

### 8.3 Steam traps

When live steam condenses inside heat exchangers or along distribution mains, liquid condensate collects at low points and drip legs. If left in the line, condensate waterlogs heat-transfer surfaces and forms high-speed liquid slugs that hammer fittings when steam pushes them forward. A steam trap solves this automatically by venting condensate and non-condensable air while holding live steam back.

> [!info] Steam trap
> An **automatic valve** that discharges **condensate and air** from steam lines and equipment while holding back live steam *(PIPE Bank #1021, #1023)*.
>
> A trap that fails closed leaves the heating unit **waterlogged** *(PIPE Bank #1034)*; a trap that fails open blows live steam to the drain. A **strainer** ahead of the trap catches scale and dirt that would jam the valve seat *(PIPE Bank #1035)*.

![[piping-06-steam-traps.webp|760]]
*The three operating families of steam traps: mechanical (density), thermostatic (temperature), and thermodynamic (velocity/flash steam). Drawn from IBONG #549, #669, #894 and Labra p. 30.*

**Families of steam traps** *(IBONG #549, #553, #669, #894; PIPE Bank #2606; Labra, p. 30)*:

| Family | Operating Principle | Common Types | Discharge Behavior |
|---|---|---|---|
| Mechanical | Density difference between condensate and steam lifts a float or bucket | Continuous float, upright bucket, inverted bucket | Condensate near steam temperature |
| Thermostatic | Temperature-sensitive element expands when surrounded by steam | **Balanced pressure**, bimetallic | Condensate below steam temperature (after subcooling) |
| Thermodynamic | Velocity and pressure dynamics of flash steam over a disc | Disc trap (and expansion/orifice traps) | Condensate near steam temperature |

Key operational facts from the bank and Labra *(p. 30)*:

- **Return vs. nonreturn traps:** a return trap sends condensate back to the boiler, whereas a nonreturn trap discharges to a drain or condensate receiver *(PIPE Bank #1025)*.
- **Air venting:** air must be removed as soon as it reaches the trap *(IBONG #565; PIPE Bank #2612)*. A **float trap with an automatic air vent** vents air better than an inverted bucket trap *(IBONG #670)*, and external air vents around thermodynamic or inverted bucket traps shorten start-up warm-up *(IBONG #905)*.
- **Selection criteria:** air venting, plant performance, flow capacity, and reliability *(IBONG #555)*.
- **Cascade heater drains:** a **steam trap** lets condensate pass to a lower-pressure heater shell *(IBONG #910)*.
- **Bank conventions:** two items key the most common trap as the **thermostatic** trap *(PIPE Bank #1026)* and state that a working trap shows a **10 to 20 °F** temperature drop between inlet and discharge *(PIPE Bank #1036)*.

> [!tip] Quick fact
> - **Mechanical** traps sense **density** (float, inverted bucket); **thermostatic** traps sense **temperature** (balanced pressure, bimetallic); **thermodynamic** traps sense **velocity/flash steam** (disc).
> - **King valve** = receiver outlet valve (**close first** when securing a refrigeration system); **charging valve** sits between the king valve and expansion valve.

## 9. Worked examples

Every numerical problem below is solved in Python using the formulas of Section 7, with units carried on every substitution line. Worked Examples 1 to 4 apply the code wall-thickness equations (Capote & Mandawe Chapter 18 states the formulas without solved examples); Worked Examples 5 and 6 solve recurring board problems on steam pipe sizing and warm-up condensate load.

![[piping-08-wall-thickness-tolerance.webp|760]]
*Relationship between pressure-carrying wall, allowance $C$, minimum wall $t_m$, and nominal ordered wall $t = \frac{8}{7} t_m$. Drawn for this pack.*

> [!example] Worked Example 1. Steam main, power piping (practice problem)
> A steam main of NPS 6 (outside diameter 168.3 mm) carries steam at a maximum service pressure of 4000 kPa and 300 °C. The pipe is carbon steel with an allowable stress of 110,000 kPa; allow 1.5 mm for corrosion. Find (a) the minimum wall thickness, (b) the nominal wall thickness, (c) the schedule, and (d) the maximum service pressure of the pipe chosen.
>
> **Basis.** Power piping formula, Section 7.2; carbon steel (ferritic) below 482 °C: $y = 0.4$; mill tolerance 12½ %.
>
> **(a) Minimum wall thickness**
>
> $t_m = \dfrac{P\,D}{2S + 2yP} + C$
>
> $t_m = \dfrac{(4000\ \text{kPa})(168.3\ \text{mm})}{(2)(110{,}000\ \text{kPa}) + (2)(0.4)(4000\ \text{kPa})} + 1.5\ \text{mm}$
>
> $t_m = \dfrac{673{,}200\ \text{kPa}\cdot\text{mm}}{223{,}200\ \text{kPa}} + 1.5\ \text{mm} = 3.016 + 1.5\ \text{mm}$
>
> $t_m = 4.516\ \text{mm}$
>
> **(b) Nominal wall thickness**
>
> $t = \dfrac{8}{7}\,t_m = \dfrac{8}{7}(4.516\ \text{mm})$
>
> $t = 5.161\ \text{mm}$
>
> **(c) Schedule**
>
> NPS 6 Schedule 40 has a wall of 7.11 mm $\geq 5.161$ mm, so Schedule 40 is the lightest adequate schedule in the table.
>
> Check by schedule number: $1000\,P/S = 1000(4000/110{,}000) = 36.4 \rightarrow$ Schedule 40.
>
> **(d) Maximum service pressure of NPS 6 Schedule 40**
>
> Minimum wall as delivered: $(0.875)(7.11\ \text{mm}) = 6.2213\ \text{mm}$
>
> Wall available for pressure: $6.2213 - 1.5 = 4.7213\ \text{mm}$
>
> Solving for $P$: $P = \dfrac{2S\,(t_m - C)}{D - 2y\,(t_m - C)}$
>
> $P = \dfrac{(2)(110{,}000\ \text{kPa})(4.7213\ \text{mm})}{168.3\ \text{mm} - (2)(0.4)(4.7213\ \text{mm})} = \dfrac{1{,}038{,}686\ \text{kPa}\cdot\text{mm}}{164.52\ \text{mm}}$
>
> $P = 6313\ \text{kPa}$
>
> > [!success] Answer
> > (a) $t_m = 4.52$ mm; (b) $t = 5.16$ mm; (c) NPS 6 Schedule 40 (7.11 mm); (d) 6313 kPa (about 6.3 MPa).
>
> With the chapter's printed denominator $2S + yP$, (a) gives 4.538 mm and (b) 5.186 mm; the schedule is unchanged. Barlow's formula alone ($PD/2S$) gives 3.060 mm before the allowance: the $2yP$ term shifts the wall by 1.4 %, whereas the corrosion allowance $C$ adds 50 %.

> [!example] Worked Example 2. Compressed-air main, threaded (practice problem)
> A compressed-air main of NPS 4 (outside diameter 114.3 mm) with threaded joints operates at a maximum allowable pressure of 1000 kPa and 60 °C. The allowable hoop stress is 60,000 kPa. The pipe thread has 8 threads per inch, of depth 2.54 mm, taken as the allowance $C$. Find the minimum and nominal wall thickness, and check Schedule 40.
>
> **Basis.** Industrial gas and air piping formula, Section 7.3 (temperature below 232 °C); $C$ = thread depth.
>
> **Minimum wall thickness**
>
> $t_m = \dfrac{P\,D}{2S + 0.8P} + C$
>
> $t_m = \dfrac{(1000\ \text{kPa})(114.3\ \text{mm})}{(2)(60{,}000\ \text{kPa}) + (0.8)(1000\ \text{kPa})} + 2.54\ \text{mm}$
>
> $t_m = \dfrac{114{,}300\ \text{kPa}\cdot\text{mm}}{120{,}800\ \text{kPa}} + 2.54\ \text{mm} = 0.946 + 2.54\ \text{mm}$
>
> $t_m = 3.486\ \text{mm}$
>
> **Nominal wall thickness**
>
> $t = \dfrac{8}{7}(3.486\ \text{mm}) = 3.984\ \text{mm}$
>
> **Schedule 40 check**
>
> NPS 4 Schedule 40 wall is 6.02 mm $\geq 3.984$ mm.
>
> > [!success] Answer
> > $t_m = 3.49$ mm; $t = 3.98$ mm; NPS 4 Schedule 40 (6.02 mm) is adequate.
>
> Here the thread allowance accounts for 73 % of $t_m$. At low pressure, the thread-cutting allowance sets the minimum wall thickness rather than internal pressure, which is why threaded steel pipe is rarely lighter than Schedule 40.

> [!example] Worked Example 3. Refrigerant line (practice problem)
> A refrigerant discharge line of NPS 2 (outside diameter 60.3 mm) has a maximum internal service pressure of 1600 kPa. The allowable stress due to internal pressure is 82,700 kPa and the allowance is 1.0 mm. Find the minimum and nominal wall thickness.
>
> **Basis.** Refrigeration piping formula, Section 7.4.
>
> **Minimum wall thickness**
>
> $t_m = \dfrac{P\,D}{2S + 0.8P} + C$
>
> $t_m = \dfrac{(1600\ \text{kPa})(60.3\ \text{mm})}{(2)(82{,}700\ \text{kPa}) + (0.8)(1600\ \text{kPa})} + 1.0\ \text{mm}$
>
> $t_m = \dfrac{96{,}480\ \text{kPa}\cdot\text{mm}}{166{,}680\ \text{kPa}} + 1.0\ \text{mm} = 0.579 + 1.0\ \text{mm}$
>
> $t_m = 1.579\ \text{mm}$
>
> **Nominal wall thickness**
>
> $t = \dfrac{8}{7}(1.579\ \text{mm}) = 1.804\ \text{mm}$
>
> > [!success] Answer
> > $t_m = 1.58$ mm; $t = 1.80$ mm. NPS 2 Schedule 40 (3.91 mm) has more than twice the required wall.

> [!example] Worked Example 4. Maximum pressure of an existing pipe (practice problem)
> An existing NPS 4 Schedule 80 carbon steel line (outside diameter 114.3 mm, nominal wall 8.56 mm) is to be reused for steam at 300 °C. The allowable stress is 110,000 kPa and the corrosion allowance 1.5 mm. Find the maximum service pressure permitted by the power piping formula.
>
> **Basis.** $y = 0.4$ (ferritic steel below 482 °C); minimum delivered wall is $7/8$ of nominal.
>
> **Minimum wall as delivered**
>
> $t_m = (0.875)(8.56\ \text{mm}) = 7.490\ \text{mm}$
>
> $t_m - C = 7.490 - 1.5 = 5.990\ \text{mm}$
>
> **Maximum pressure**
>
> $P = \dfrac{2S\,(t_m - C)}{D - 2y\,(t_m - C)}$
>
> $P = \dfrac{(2)(110{,}000\ \text{kPa})(5.990\ \text{mm})}{114.3\ \text{mm} - (2)(0.4)(5.990\ \text{mm})} = \dfrac{1{,}317{,}800\ \text{kPa}\cdot\text{mm}}{109.51\ \text{mm}}$
>
> $P = 12{,}034\ \text{kPa}$
>
> > [!success] Answer
> > $P = 12{,}034$ kPa (about 12.0 MPa).

> [!example] Worked Example 5. Steam pipe diameter from flow rate and velocity *(PIPE Bank / ALCO Refresher #92 & IBONG #437)*
> Steam at 100 psia ($v_g = 4.432\ \text{ft}^3/\text{lb}$) flows at 4800 lb/h through a header at an assumed velocity of 5280 ft/min. Determine the required inside pipe diameter in inches.
>
> **Basis.** Steady-flow continuity $\dot{V} = \dot{m} v_g = A V$; convert mass flow from lb/h to lb/min.
>
> **Volume flow rate**
>
> $\dot{m} = \dfrac{4800\ \text{lb/h}}{60\ \text{min/h}} = 80.0\ \text{lb/min}$
>
> $\dot{V} = \dot{m}\,v_g = (80.0\ \text{lb/min})(4.432\ \text{ft}^3/\text{lb}) = 354.56\ \text{ft}^3/\text{min}$
>
> **Cross-sectional area and inside diameter**
>
> $A = \dfrac{\dot{V}}{V} = \dfrac{354.56\ \text{ft}^3/\text{min}}{5280\ \text{ft/min}} = 0.06715\ \text{ft}^2$
>
> $D_i = \sqrt{\dfrac{4A}{\pi}} = \sqrt{\dfrac{4(0.06715\ \text{ft}^2)}{\pi}} = 0.2924\ \text{ft} \times 12\ \text{in./ft} = 3.509\ \text{in.}$
>
> > [!success] Answer
> > $D_i = 3.51$ in. (select **3.5 in.** exact bore, or round up to standard **4 in. NPS** depending on the exam choices).

> [!example] Worked Example 6. Warm-up condensate load *(PIPE IBONG #49)*
> Compute the condensate formed during the 10-minute warm-up of a 180 m steel pipe carrying saturated steam with $h_{fg} = 1947.6\ \text{kJ/kg}$. Initial pipe temperature is 2 °C, final temperature is 195 °C, pipe specific heat is $0.6\ \text{kJ/(kg}\cdot\text{°C)}$, and pipe linear mass is $28\ \text{kg/m}$.
>
> **Basis.** All sensible heat absorbed by the pipe metal comes from latent heat released by condensing steam: $m_{\text{cond}} h_{fg} = m_{\text{pipe}} c_p (T_f - T_i)$.
>
> **Pipe mass and warm-up heat**
>
> $m_{\text{pipe}} = (180\ \text{m})(28\ \text{kg/m}) = 5040\ \text{kg}$
>
> $Q_{\text{warm}} = m_{\text{pipe}}\,c_p\,(T_f - T_i) = (5040\ \text{kg})(0.6\ \text{kJ/(kg}\cdot\text{°C)})(195 - 2)\ \text{°C} = 583{,}632\ \text{kJ}$
>
> **Condensate formed**
>
> $m_{\text{cond}} = \dfrac{Q_{\text{warm}}}{h_{fg}} = \dfrac{583{,}632\ \text{kJ}}{1947.6\ \text{kJ/kg}} = 299.67\ \text{kg}$
>
> > [!success] Answer
> > $m_{\text{cond}} = 299.7$ kg (keyed as **299.64 kg** in the bank item due to intermediate rounding).

## 10. Self-checks

> [!question]- 1. What distinguishes a pipe from a tube?
> > [!success]- Answer
> > A pipe is a tube with a round cross-section conforming to nominal pipe size (NPS) dimensions, where outside diameter is fixed for each NPS. A tube is any hollow product of round or other cross-section with a continuous periphery, specified by actual OD and wall thickness.

> [!question]- 2. Name the fitting: (a) a tee whose branch is larger than the run; (b) an elbow with a male thread on one end and a female thread on the other; (c) a U-shaped double offset used to pass one pipe past another in the same plane.
> > [!success]- Answer
> > (a) Bull head tee; (b) street elbow; (c) cross-over.

> [!question]- 3. Why is a gate valve not used to throttle flow, and which valve is?
> > [!success]- Answer
> > A partly open gate leaves a narrow gap under its edge where high-velocity fluid erodes the gate and seat and causes vibration. Gate valves are kept fully open or fully closed for isolation; globe valves throttle because the disc can sit stably at any lift above the seat.

> [!question]- 4. A pipe is ordered with a nominal wall of 7.0 mm. What is the least wall thickness it may have as delivered, and what minimum thickness $t_m$ does that pipe satisfy?
> > [!success]- Answer
> > $(1 - 0.125)(7.0) = 6.125$ mm. The pipe satisfies any calculated $t_m$ up to 6.125 mm, since $t = \tfrac{8}{7}t_m$ gives $t_m = \tfrac{7}{8}t$.

> [!question]- 5. The power piping formula has $2yP$ in the denominator and the gas and refrigeration formulas have $0.8P$. When are they the same?
> > [!success]- Answer
> > When $y = 0.4$, which applies to ferritic (carbon) steels at 482 °C and below, austenitic steels at 566 °C and below, and other ductile metals.

> [!question]- 6. Give the pipe color for steam, water, air, oil, and fire-fighting lines.
> > [!success]- Answer
> > Steam: silver-grey; water: green; air: light blue; oil: brown; fire fighting: safety red.

> [!question]- 7. What are the three families of steam traps, and which family does a balanced-pressure trap belong to?
> > [!success]- Answer
> > Mechanical (float, inverted bucket), thermostatic (balanced pressure, bimetallic), and thermodynamic (disc). A balanced-pressure trap is thermostatic.

> [!question]- 8. In a refrigeration plant, which valve is closed first when securing the system, and what sits between it and the expansion valve?
> > [!success]- Answer
> > The king (receiver liquid outlet) valve is closed first to pump down the refrigerant into the receiver. The charging valve sits between the king valve and the expansion valve.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Minimum and nominal pipe wall thickness
Use this when the stem gives service pressure $P$, outside diameter $D$ (or NPS), allowable stress $S$, and allowance $C$, and asks for minimum wall $t_m$, nominal wall $t$, or pipe schedule.

1. Match $P$ and $S$ in identical pressure units (both kPa or both MPa).
2. Pick $y = 0.4$ for carbon/ferritic steel $\le 482\ ^\circ\text{C}$ (gives $2yP = 0.8P$, identical to gas/air and refrigeration formulas).
3. Compute $t_m = \dfrac{PD}{2S + 2yP} + C$.
4. Multiply the entire sum by $8/7$ for $12.5\%$ mill tolerance: $t = \frac{8}{7} t_m$.
5. Pick the lightest schedule with nominal wall $\ge t$ (quick check: $\text{Schedule} \approx 1000\,P/S$).

Never multiply only the fraction by $8/7$ before adding $C$, and never use $1.125\,t_m$ instead of $t_m / 0.875$. For standard steel steam/air mains, $t_m$ is typically $2$ to $12\text{ mm}$ and must satisfy $t_m < D/6$.

### Pattern 2: Maximum service pressure of an existing pipe
Use this when the stem gives NPS and schedule (or nominal wall $t$), $D$, $S$, and $C$, and asks for maximum allowable pressure $P$.

1. Derate nominal wall for mill tolerance: $t_m = 0.875\,t$.
2. Subtract corrosion/thread allowance: $t_{\text{avail}} = t_m - C$.
3. Compute $P = \dfrac{2S\,t_{\text{avail}}}{D - 2y\,t_{\text{avail}}}$.

Do not plug nominal wall $t$ directly without multiplying by $0.875$. As a quick check, re-plug $P$ into $t_m = PD/(2S + 2yP) + C$ and confirm you recover $0.875\,t$.

### Pattern 3: Steam pipe diameter from flow rate and velocity
Use this when the stem gives steam mass flow $\dot{m}$, specific volume $v$ (or pressure), and velocity $V$, and asks for pipe bore $D_i$.

1. Convert $\dot{m}$ to consistent time units (kg/s or lb/min).
2. Compute volume flow $\dot{V} = \dot{m}\,v$.
3. Find area $A = \dot{V}/V$ and bore $D_i = \sqrt{4A/\pi}$.

Watch units on $V$ (ft/min vs m/s) and convert $D_i$ from ft to inches ($\times 12$) or m to mm ($\times 1000$). High-pressure saturated steam velocities normally sit around $25$ to $50\text{ m/s}$ ($5000$ to $10{,}000\text{ ft/min}$).

### Pattern 4: Pipe warm-up condensate load
Use this when the stem gives pipe length $L$, linear weight $w$ (kg/m), specific heat $c_p$, initial and final temperatures $T_i, T_f$, and steam latent heat $h_{fg}$.

1. Compute pipe mass $m_{\text{pipe}} = w\,L$.
2. Compute warm-up heat $Q = m_{\text{pipe}}\,c_p\,(T_f - T_i)$.
3. Divide by latent heat: $m_{\text{cond}} = Q / h_{fg}$.

Watch printed units on $w$ (some bank stems misprint g/m instead of kg/m). A 150 to 180 m steel steam main warming by roughly $190\ ^\circ\text{C}$ condenses about $240$ to $300\text{ kg}$ of steam.

## Appendix A. Formula sheet

| Quantity | Formula | Notes |
|---|---|---|
| Barlow (thin wall) | $t = \dfrac{PD}{2S}$ | Hoop stress balance |
| Power piping | $t_m = \dfrac{PD}{2S + 2yP} + C$ | $y = 0.4$ for carbon steel $\le 482\ ^\circ\text{C}$ |
| Industrial gas and air piping | $t_m = \dfrac{PD}{2S + 0.8P} + C$ | Up to 232 °C |
| Refrigeration piping | $t_m = \dfrac{PD}{2S + 0.8P} + C$ | Refrigerant and brine |
| Nominal thickness | $t = \tfrac{8}{7}\,t_m$ | 12½ % mill tolerance |
| Minimum delivered wall | $t_{\min} = \tfrac{7}{8}\,t = 0.875\,t$ | |
| Maximum pressure | $P = \dfrac{2S(t_m - C)}{D - 2y(t_m - C)}$ | Inverse of power piping formula |
| Schedule number (estimate) | $\text{Schedule} \approx \dfrac{1000\,P}{S}$ | $P$ and $S$ in same unit |
| Pipe bore from flow | $D_i = \sqrt{\dfrac{4\,\dot{m}\,v}{\pi\,V}}$ | Continuity ($\dot{V} = A V$) |
| Warm-up condensate | $m_{\text{cond}} = \dfrac{w\,L\,c_p\,(T_f - T_i)}{h_{fg}}$ | Pipe metal sensible heat |
| Minor loss | $h_L = K\,\dfrac{V^2}{2g}$ | Fittings and valves |
| Standard pressure class | $\le 862$ kPa | $\le 125$ psi |
| Medium pressure class | 862 to 1207 kPa | 125 to 175 psi |
| Mill length | 4880 to 6000 mm; double 9150 to 10,675 mm | 16 to 20 ft; 30 to 35 ft |

## Appendix B. Board traps

1. **$D$ is the outside diameter** in all three wall-thickness formulas (never the inside diameter).
2. **Match units of $P$ and $S$** (both kPa or both MPa); $t_m$ comes out in the unit of $D$.
3. **Add $C$ before multiplying by $8/7$:** $t = \frac{8}{7}\left(\frac{PD}{2S + 2yP} + C\right)$.
4. **Use $8/7$ ($1.1429$), not $1.125$:** mill tolerance is 12½ % of the *nominal* wall, so $t_m = 0.875\,t$.
5. **Power piping uses $2yP$:** with $y = 0.4$ it equals $0.8P$, which matches the gas/air and refrigeration formulas.
6. **Gas and air formula limit:** stated for temperatures not exceeding 232 °C.
7. **Bull head tee:** branch is larger than the run.
8. **Street elbow vs. cross-over:** street elbow has male and female threads; cross-over is a U-shaped double offset.
9. **Black pipe is ungalvanized steel** (distinct from cast or wrought iron).
10. **Gate vs. globe valve:** gate valves isolate (fully open or closed); globe valves throttle.
11. **Pipe identification colors:** steam is silver-grey, water green, air light blue, oil brown, gases yellow ochre, fire lines safety red. Items citing a newer PSME Code key acetylene orange and ammonia yellow.
12. **Thermostatic vs. thermodynamic traps:** balanced-pressure and bimetallic traps are thermostatic (temperature); disc traps are thermodynamic (flash-steam velocity).
13. **Ammonia piping material:** use iron or steel only, never copper or brass.

## Appendix C. Source index

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 18 Piping System (pp. 623 to 627)**

| Page | Content | Placed in |
|---|---|---|
| 623 | Definitions 1 to 2: pipe, tube | §1 (`piping-01-nps-od-schedule.webp`) |
| 623 | Definitions 3, 7, 10: bell and spigot, butt weld, compression joint | §3 (`10.1-02-pipe-joints.webp`) |
| 623 | Definitions 4, 8, 13: black pipe, carbon steel pipe, galvanized pipe | §2 (`piping-02-pipe-materials-matrix.webp`) |
| 623 | Definitions 5, 9: bonnet, check valve | §5 (`10.1-05-gate-globe-check-valves.webp`) |
| 623 | Definitions 6, 11, 12: bull head tee, cross-over, expansion loop | §4 (`10.1-03-pipe-fittings.webp`) |
| 624 | Definitions 14, 15, 18, 20: gate valve, globe valve, medium pressure, relief valve | §5 (`10.1-05-gate-globe-check-valves.webp`) |
| 624 | Definitions 16, 17, 21 to 23, 25: header, manifold, run, saddle flange, screwed flange, street elbow | §1, §4 |
| 624 | Definition 19: mill length | §1; footnote mill-length |
| 624 | Definition 24: socket weld | §3 |
| 624 | Definition 26: wrought iron | §2; footnote wrought-iron |
| 625 | Definition 27: wrought pipe | §2 |
| 625 | Identification colors for pipes | §6 (`10.1-01-pipe-identification-colors.webp`); footnote colors |
| 625 | Power piping system design: scope | §7.2 |
| 626 | Thickness of pipe wall, power piping; mill tolerance 8/7 | §7.1, §7.2 (`10.1-04-hoop-stress-and-wall-thickness.webp`, `piping-08-wall-thickness-tolerance.webp`); footnotes power-formula, y-coefficient; Worked Examples 1 and 4 |
| 626 | Industrial gas and air piping: scope and thickness formula | §7.3; footnote gas-scope; Worked Example 2 |
| 626 | Refrigeration piping systems: scope | §7.4; footnote refrig-typo |
| 627 | Refrigeration piping: thickness formula | §7.4; Worked Example 3 |

**Labra, Industrial Plant Engineering Reviewer, pp. 29 to 30**

| Page | Content | Placed in |
|---|---|---|
| 29 | Standard pressure class (862 kPa), schedule number estimate, fluid flow velocities, color code | §5, §6, §7.5 |
| 30 | Commercial piping materials, pipe connections (packed, screwed, flanged, welded), special valves (blow-off, control, stop-check), steam trap types | §2, §3, §5, §8.3 |

**PIPE question bank, topic Steam distribution, piping & steam traps (187 items)**

| Subtopic | Items | Placed in |
|---|---|---|
| Pipes and fittings; pipe materials and joints | PIPE Bank #52, #169, #1414, #1897, #2578, #2723, #3063; IBONG #49, #437, #940; ALCO Refresher #92, #205; Ref Prob #41, #73; MD Elements #154, #317, #318, #1049; MESL Elements #1653; MDSP IBONG #551, #559, #574, #581 | §1 to §6, §8.1, Worked Examples 5 and 6 |
| Valves, steam plant | PIPE Bank #968, #986, #1004, #1018 to #1022, #2602, #2948, #2980; IBONG #685, #973, #1329; MDSP IBONG #575 | §5, §8.1 |
| Valves, refrigeration plant | PIPE Bank #42, #51, #61, #628, #1608, #1609, #1618 to #1629, #1643, #1662, #1692, #1709, #1719, #1762, #1774, #1775, #1846, #1851, #1858, #1869, #1889, #1894, #1895, #1901, #1902, #1912, #1913, #2603, #3025, #3192, #3195; IBONG #544, #739; Pinoybix REFRI #4 | §8.2 (`piping-07-refrigeration-valves.webp`); footnote ammonia |
| Steam traps | PIPE Bank #1021 to #1036, #2606 to #2612; IBONG #549 to #910 | §8.3 (`piping-06-steam-traps.webp`) |
| Items outside this pack's scope | Control-valve definitions, piston rings (#590 to #597), gland/mechanical seals (#1453 to #1455), throttling entropy (ALCO #129), refrigeration operating faults | Noted in scope; belong to instrumentation, steam engines, pumps, and refrigeration operation |
| Hydro turbine jet deflector | PIPE Bank #18 | [[Hydroelectric Power Plants]] |

---

[^mill-length]: The chapter gives the random length as 4880 to 6000 mm (p. 624). The figures are conversions of 16 to 20 ft; 16 ft is 4877 mm, and 20 ft is 6096 mm, so the upper limit is rounded down by about 100 mm. The double length, 9150 to 10,675 mm, is 30 to 35 ft and correctly converted.

[^wrought-iron]: The chapter (p. 624) writes "pudding furnace" and gives wrought iron "about 0.50 % carbon." The furnace is the **puddling** furnace. Wrought iron is characterized by its very low carbon content, usually less than 0.1 % ([Britannica, "Wrought iron"](https://www.britannica.com/technology/wrought-iron)); 0.5 % carbon would make a medium-carbon steel. Britannica gives the slag content as 1 to 2 %; the chapter's "about 3 %" (and Labra's 1 to 3 %) is kept here, since the board item may quote it.

[^power-formula]: The chapter prints the denominator as $2S + yP$ (p. 626). The ASME power piping code (B31.1) writes the formula as $t_m = PD/[2(SE + Py)] + A$, whose denominator for a seamless pipe ($E = 1$) is $2S + 2yP$. With $y = 0.4$ this is $2S + 0.8P$, the denominator the chapter itself prints for gas, air and refrigeration piping (pp. 626 to 627), so the factor 2 on $yP$ is taken as dropped in printing. Since $P$ is small against $S$, the difference is small: in Worked Example 1 the printed form gives $t_m = 4.538$ mm against 4.516 mm.

[^y-coefficient]: The chapter lists "Y = coefficient of values" without a table (p. 626), and "C = allowable for threading" for allowance. The values of $y$ in Section 7.2 are those of ASME B31.1 Table 104.1.2(A), valid for $t_m < D/6$. The chapter's legend also lists "t = nominal pipe wall thickness," which does not appear in the formula; it is the thickness after the 8/7 factor.

[^gas-scope]: The chapter's heading reads "Industrial gas and piping systems," and its scope "air and gas mines, power plants, industrial and gas manufacturing plants" (p. 626). The formula that follows is for air and gas lines, so the heading is read as industrial gas and **air** piping, and the scope as the air and gas piping of mines, power plants, industrial plants and gas manufacturing plants.

[^refrig-typo]: "Shall be understand to comprise" (p. 626) is read as "shall be understood to comprise."

[^colors]: Minor misprints in the color list (p. 625): "Oil-mineral vegetable or animal" is oils, mineral, vegetable or animal; "liquified from" is liquefied form; "supression" is suppression.

[^ammonia]: Two items ask the material of valves and piping in an ammonia system. PIPE Bank #3192 and Pinoybix REFRI #4 key **iron**; PIPE Bank #1608, the same question, keys **brass**. Ammonia with moisture attacks copper and copper alloys such as brass and bronze, which is why ammonia plants use steel pipe and iron or steel valves; the brass key is taken as wrong.
