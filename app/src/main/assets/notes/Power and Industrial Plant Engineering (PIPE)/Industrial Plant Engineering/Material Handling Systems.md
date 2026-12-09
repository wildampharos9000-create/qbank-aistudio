---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Materials handling & industrial equipment"
subtopic:
  - "Conveyors & elevators"
  - "Cranes & hoists"
  - "Materials handling & industrial equipment"
concepts:
  - Belt conveyor geometry, troughing, volumetric and mass capacity (TPH), effective belt tension, wrap tension ratio, drive motor power, idlers, and take-ups
  - Screw (auger) conveyors, volumetric capacity, friction power, and Philippine OSHS guarding rules
  - Chain, flight/scraper, apron, roller, and pivoted-bucket conveyors
  - Centrifugal vs. continuous bucket elevators and roller-chain sprocket speed ratio
  - Dilute-phase vs. dense-phase pneumatic conveying
  - Overhead traveling (EOT) bridge cranes, gantry, derrick, jib, pillar, crawler cranes, monorails, and hoists
  - Crane safety, rated load markings, periodic brake inspection, ASME B30.5 hand signals, and whistle signals
  - Traction vs. drum elevators, wire ropes, minimum rope count and diameter, factor of safety vs. speed, pit buffers, platform area vs. rated load, occupancy count, and kinematics
  - Escalators, counterbalanced forklifts, and Automated Storage and Retrieval Systems (AS/RS)
sources:
  - "Labra, Industrial Plant Engineering, p. 28 (Conveyors; Cranes and Hoisting Equipment)"
  - "Machine Design with Machine Shop Practice References, p. 56 (Wire Ropes; Elevators — PSME Code)"
  - "MDSP Weekly Exam 10, Item 8; MD Problems 3, Item 41; IBONG TIRIRIT MDSP 3, p. 3"
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 7 Dictionary (p. VII-23)"
  - "Standard codes and handbooks (CEMA, ASME A17.1, ASME B30.5, PD 1096, Philippine OSHS Rule 1200) where marked"
status: unread
board-subject: PIPE
tags:
  - material-handling-systems
  - conveyors
  - cranes-and-hoists
  - elevators
  - industrial-plant-engineering
semester: 4th Year - 2nd Semester
needs:
  - "[[Work, Energy, Power, and Linear Momentum]]"
  - "[[Production Systems and Process Selection]]"
---

# Material Handling Systems

> [!abstract] Overview
> - **Section 1** covers belt conveyor hardware (idlers, pulleys, take-ups), cross-sectional load capacity (TPH), effective belt tension $T_e$, wrap friction limit $T_1/T_2 = e^{\mu\theta}$, and drive motor power (Worked Example 1).
> - **Section 2** covers screw (auger) conveyors and Philippine OSHS guarding, chain/flight/apron/roller conveyors, centrifugal vs. continuous bucket elevators with sprocket drive kinematics, and dilute- vs. dense-phase pneumatic conveying (Worked Examples 2 and 3).
> - **Section 3** classifies cranes (EOT bridge, gantry, derrick, jib, pillar, crawler), monorails, and hoists, and states rated-load, brake inspection, and hand/whistle signal rules (Worked Example 4).
> - **Section 4** covers traction vs. drum elevators, wire-rope counts and safety factors, pit buffers, PSME Code platform-area and occupancy sizing, kinematics, escalators, forklifts, and AS/RS (Worked Examples 5 and 6).
> - **Section 5** provides seven folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** Primary Philippine board-review notes come from Labra, *Industrial Plant Engineering*, p. 28 *(cited as Labra, p. 28)* and *Machine Design with Machine Shop Practice References*, p. 56 *(cited as MD Ref, p. 56)*, supplemented by Capote & Mandawe, *Industrial Plant Engineering*, Ch. 7 *(p. VII-23)*. Worked board problems come from MDSP Weekly Exam 10 Item 8, MD Problems 3 Item 41, and IBONG TIRIRIT MDSP 3 p. 3. Governing engineering formulas and statutory limits follow CEMA *Belt Conveyors for Bulk Materials*, ASME A17.1, ASME B30.5, PD 1096 (National Building Code of the Philippines), and Philippine OSHS Rule 1200 where marked.

**How to read this pack.** Sections 1 and 2 follow continuous bulk-transport hardware: a belt or screw pushes mass $\dot{m}$ at speed $v$ against friction and elevation lift $H$. Sections 3 and 4 switch to intermittent unit-load lifting: cranes, hoists, and elevators balance cable tension, acceleration $a$, and code safety factors. Every calculation step carries units on its own line.

**Assumed background.** Work, gravitational potential energy, and mechanical power ($P = Fv$) from [[Work, Energy, Power, and Linear Momentum]]; plant layout and flow patterns from [[Production Systems and Process Selection]]; belt-friction wrap theory ($T_1/T_2 = e^{\mu\theta}$) from [[Flat Belt Drives and Pulleys]]; and wire-rope and roller-chain fundamentals from [[V-belt, Rope and Chain Drives]].

---

## 1. Belt conveyors

A **belt conveyor** moves bulk solids or packages in a continuous stream along a horizontal or inclined path *(Labra, p. 28)*. Physically, an endless rubber-and-fabric belt runs over a powered **head (drive) pulley** at the discharge end and returns around a **tail pulley** at the loading hopper. Along the top carrying strand, three-roll **troughing idlers** bend the flat belt into a U-shaped trough so loose coal, ore, or grain cannot spill over the sides; flat **return idlers** support the empty lower strand on the way back.

![[ipe-mh-01-belt-conveyor-geometry.png|640]]
*Fig. 1. (a) Side elevation of an inclined belt conveyor with carrying idlers, snub pulley, and gravity take-up; (b) 3-roll troughed idler cross-section showing trough angle $\beta$ and surcharge angle $\alpha$; (c) head drive pulley wrap angle $\theta$ and belt tensions $T_1$ and $T_2$.*

> [!info] Belt conveyor
> A continuous material-handling machine consisting of an endless flexible belt supported on idlers and driven by friction at one or more pulleys. It features reasonable first cost, low power consumption per ton moved, and high capacity for coal, copra, ores, and packages *(Labra, p. 28)*.[^oars-typo]

> [!tip] Quick fact
> - **Snub pulley:** placed close behind the head drive pulley on the return side to increase the **angle of wrap** $\theta$ (typically from $180^\circ$ up to $210^\circ\text{--}220^\circ$). The larger wrap raises the friction ratio $e^{\mu\theta}$ without raising belt tension.
> - **Take-up:** an adjustable pulley assembly that maintains minimum slack-side tension $T_2$ and absorbs belt stretch. **Gravity take-ups** hold constant tension automatically on long conveyors; **screw take-ups** are manually adjusted on short conveyors.

### 1.1 Cross-sectional load area and capacity (TPH)

Material piled on a troughed belt occupies a **cross-sectional area $A$** equal to the sum of the lower trapezoid bounded by the three idler rolls ($A_2$) and the upper circular-segment **surcharge cap** ($A_1$) governed by the material's dynamic **angle of surcharge** $\alpha$ (Fig. 1b; standard CEMA geometry).

Multiplying load cross-sectional area $A$ ($\text{m}^2$) by belt linear speed $v$ ($\text{m/s}$) gives volume per second, and multiplying by $3600\ \text{s/h}$ gives volumetric capacity $Q_v$:

$$Q_v = 3600\,A\,v \quad [\text{m}^3/\text{h}]$$

Multiplying volumetric capacity by bulk density $\rho$ ($\text{kg/m}^3$) and dividing by $1000\ \text{kg/t}$ gives mass flow rate $\dot{m}$ in metric tons per hour ($\text{t/h}$):

$$\dot{m} = 3.6\,\rho\,A\,v = \frac{\rho\,Q_v}{1000} \quad [\text{t/h}]$$

Dividing mass flow rate in $\text{kg/s}$ by belt speed $v$ gives the material mass per unit length $m_{\text{mat}}$ sitting on the carrying idlers:

$$m_{\text{mat}} = \rho\,A = \frac{1000\,\dot{m}}{3600\,v} \quad [\text{kg/m}]$$

### 1.2 Effective tension and drive power

To keep the belt moving at steady speed $v$, the drive pulley must supply an **effective belt tension** $T_e$ (written $P_T$ in Labra) equal to the net pull difference between the tight side entering the head pulley ($T_1$) and the slack side leaving it ($T_2$). Labra splits total pull into three physical resistances *(Labra, p. 28)*:

$$T_e = P_T = P_1 + P_2 + P_3$$

where $P_1$ is the force to move and lift the material weight, $P_2$ is the friction force to move the conveyor parts on the loaded run, and $P_3$ is the friction force to move the conveyor parts on the empty return run *(Labra, p. 28)*. In standard CEMA/engineering form for a conveyor of horizontal length $L$, vertical lift $H$, idler rolling friction factor $f$ (typically $0.02\text{--}0.03$), and total moving belt-plus-idler mass per meter $m_{\text{parts}}$:

$$T_e = m_{\text{mat}}\,g\,H + f\,L\,g\,(m_{\text{mat}} + m_{\text{parts}}) \quad [\text{N}]$$

Here the first term ($m_{\text{mat}} g H$) is the gravity lift work per meter of belt travel (positive for uphill, negative for regenerative downhill runs), and the second term combines rolling friction of the material and moving belt/idler parts across length $L$. For the belt to drive without slipping on the head pulley, the belt tensions obey the flat-belt friction limit ([[Flat Belt Drives and Pulleys]]):

$$\frac{T_1}{T_2} \le e^{\mu\theta} \qquad (\theta \text{ in radians})$$

Since $T_e = T_1 - T_2$, substituting $T_1 = T_2\,e^{\mu\theta}$ gives the minimum slack-side tension required to prevent slip and the resulting maximum tight-side tension:

$$T_2 = \frac{T_e}{e^{\mu\theta} - 1} \qquad T_1 = T_2 + T_e = T_e\,\frac{e^{\mu\theta}}{e^{\mu\theta} - 1}$$

Finally, mechanical shaft power at the drive pulley is the effective pull times belt speed, and motor power accounts for gear reducer and drive losses ($\eta_{\text{drive}}$):

$$P_{\text{shaft}} = T_e\,v \quad [\text{W}] \qquad P_{\text{motor}} = \frac{T_e\,v}{1000\,\eta_{\text{drive}}} \quad [\text{kW}]$$

> [!example] Worked Example 1. Belt conveyor capacity, tensions, and motor power (practice problem)
> An inclined troughed belt conveyor has horizontal length $L = 120\ \text{m}$ and vertical lift $H = 12\ \text{m}$. The cross-sectional load area on the belt is $A = 0.065\ \text{m}^2$, belt speed is $v = 2.2\ \text{m/s}$, and crushed coal bulk density is $\rho = 850\ \text{kg/m}^3$. The equivalent moving mass of belt and idlers is $m_{\text{parts}} = 38\ \text{kg/m}$ and rolling friction factor is $f = 0.025$. At the lagged head drive pulley, wrap angle is $\theta = 210^\circ$, friction coefficient is $\mu = 0.35$, and drive efficiency is $\eta_{\text{drive}} = 0.85$. Find (a) volumetric and mass capacity (t/h), (b) effective belt tension $T_e$, (c) minimum tight-side and slack-side tensions $T_1$ and $T_2$, and (d) required motor power.
>
> **Basis.** Steady-state CEMA pull balance with $g = 9.81\ \text{m/s}^2$; wrap angle $\theta = 210^\circ \times \pi/180 = 3.6652\ \text{rad}$.
>
> **1. Volumetric and mass capacity**
>
> $Q_v = 3600\,A\,v = 3600\,(0.065\ \text{m}^2)(2.2\ \text{m/s}) = 514.80\ \text{m}^3/\text{h}$
>
> $\dot{m} = 3.6\,\rho\,A\,v = 3.6\,(850\ \text{kg/m}^3)(0.065\ \text{m}^2)(2.2\ \text{m/s}) = 437.58\ \text{t/h}$
>
> $m_{\text{mat}} = \rho\,A = (850\ \text{kg/m}^3)(0.065\ \text{m}^2) = 55.25\ \text{kg/m}$
>
> **2. Effective belt tension $T_e$**
>
> $P_{\text{lift}} = m_{\text{mat}}\,g\,H = (55.25\ \text{kg/m})(9.81\ \text{m/s}^2)(12\ \text{m}) = 6504.0\ \text{N}$
>
> $P_{\text{mat,fric}} = f\,L\,m_{\text{mat}}\,g = (0.025)(120\ \text{m})(55.25\ \text{kg/m})(9.81\ \text{m/s}^2) = 1626.0\ \text{N}$
>
> $P_{\text{parts}} = f\,L\,m_{\text{parts}}\,g = (0.025)(120\ \text{m})(38\ \text{kg/m})(9.81\ \text{m/s}^2) = 1118.3\ \text{N}$
>
> $T_e = 6504.0\ \text{N} + 1626.0\ \text{N} + 1118.3\ \text{N} = 9248.4\ \text{N} = 9.25\ \text{kN}$
>
> **3. Wrap ratio and belt tensions**
>
> $e^{\mu\theta} = \exp(0.35 \times 3.6652) = e^{1.2828} = 3.6068$
>
> $T_2 = \dfrac{T_e}{e^{\mu\theta} - 1} = \dfrac{9248.4\ \text{N}}{3.6068 - 1} = 3547.8\ \text{N} = 3.55\ \text{kN}$
>
> $T_1 = T_2 + T_e = 3547.8\ \text{N} + 9248.4\ \text{N} = 12{,}796.2\ \text{N} = 12.80\ \text{kN}$
>
> **4. Drive shaft and motor power**
>
> $P_{\text{shaft}} = \dfrac{T_e\,v}{1000} = \dfrac{(9248.4\ \text{N})(2.2\ \text{m/s})}{1000} = 20.35\ \text{kW}$
>
> $P_{\text{motor}} = \dfrac{P_{\text{shaft}}}{\eta_{\text{drive}}} = \dfrac{20.35\ \text{kW}}{0.85} = 23.94\ \text{kW}$
>
> > [!success] Answer
> > (a) $Q_v = 514.8\ \text{m}^3/\text{h}$, $\dot{m} = 437.6\ \text{t/h}$; (b) $T_e = 9.25\ \text{kN}$; (c) $T_2 = 3.55\ \text{kN}$, $T_1 = 12.80\ \text{kN}$; (d) $P_{\text{motor}} = 23.94\ \text{kW}$ (select a 25 or 30 kW standard motor).

---

## 2. Bulk conveyors and pneumatic transport

Not every bulk solid or discrete package rides cleanly on a rubber belt. Sticky powders, hot clinker, vertical lifts inside tight footprints, and enclosed dust-sensitive solids require screw augers, chain/apron flights, bucket elevators, or pneumatic pipelines.

![[ipe-mh-02-screw-and-bucket-elevator.png|640]]
*Fig. 2. (a) Screw (auger) conveyor cutaway showing flight diameter $D$, pipe shaft diameter $d$, pitch $p$, fill factor $\phi$, and OSHS lid; (b) vertical bucket elevator comparison between high-speed centrifugal discharge and low-speed continuous discharge.*

### 2.1 Screw (auger) conveyors and Philippine OSHS guarding

A **screw (spiral/auger) conveyor** rotates a continuous helicoid blade mounted on a central pipe shaft inside a stationary U-shaped trough *(Labra, p. 28)*. Because the stationary trough wall prevents the material from rotating freely with the blade, each turn of the screw pushes the material forward by one pitch $p$. It is enclosed and dust-tight, suited to pulverized coal, flour, cement, and grains, though abrasive materials wear the flights rapidly.

With flight outside diameter $D$, shaft pipe outside diameter $d$, screw pitch $p$, rotational speed $N$ ($\text{rpm}$), and trough cross-section fill factor $\phi$ (typically $0.15\text{--}0.45$ so material clears hanger bearings), the volumetric capacity is:

$$Q_v = 60\,\frac{\pi}{4}(D^2 - d^2)\,p\,N\,\phi \quad [\text{m}^3/\text{h}]$$

Horizontal friction resistance scales with mass flow rate $\dot{m}_{\text{kg/s}}$, conveyor length $L$, and material resistance factor $F_m$:

$$P_m = \frac{\dot{m}_{\text{kg/s}}\,g\,L\,F_m}{1000} \quad [\text{kW}]$$

> [!note] Philippine OSHS Rule 1200 guarding for screw conveyors
> Screw conveyors pose severe entanglement hazards and must be guarded to prevent personnel contact *(Labra, p. 28; Philippine OSHS Rule 1200)*:
> 1. Screw conveyors located **2,100 mm (2.1 m) or less** above the floor or other working level must be **completely covered with substantial lids**.
> 2. Screw conveyors located **600 mm or less** above the floor (or below floor level) may alternatively be guarded by **standard railing guards** or substantial covers or gratings.[^screw-guard]

### 2.2 Chain and roller conveyors

| Conveyor type | Physical construction & mechanism | Key operating trade-off & typical service |
|---|---|---|
| **Flight / scraper conveyor** | Series of metal flights attached at intervals to a chain dragging material along a trough | Low first cost, but **large energy consumption** and **considerable abrasive wear**; packages, boxes, copra *(Labra, p. 28)* |
| **Apron conveyor** | Overlapping metal or wood slats bolted to parallel roller chains forming a rigid moving pan | Handles heavy, sharp, lumpy, or hot materials (ore, castings, hot clinker) that would cut a rubber belt |
| **Roller conveyor** | Series of cylindrical rollers in a side frame (gravity-pitched or chain/belt-powered); **accordion roller conveyors** use a flexible latticed frame that extends or curves *(Capote & Mandawe, p. VII-23)* | Moves rigid flat-bottomed cartons, pallets, and crates along assembly or packing lines |
| **Pivoted bucket carrier** | Buckets suspended on pivots between two chains supported on rollers; buckets stay level until tripped | Can **both lift vertically and convey horizontally** in one closed loop; coal, copra, grains *(Labra, p. 28)* |
| **Weigh larry** | Suspended rail hopper carriage running along boiler fronts | Distributes coal from overhead bunkers while leaving the **boiler aisle free from obstruction** *(Labra, p. 28)* |

### 2.3 Bucket elevators and sprocket drive kinematics

A **bucket elevator** lifts bulk solids vertically or steeply in buckets attached to an endless belt or chain wrapping around head and boot pulleys/sprockets. Two discharge mechanisms govern operating speed (Fig. 2b):

1. **Centrifugal discharge:** spaced buckets travel at **high speed** so that, as each bucket rounds the head wheel, centrifugal force flings the material cleanly outward into the discharge chute. Used for free-flowing grains, sand, dry coal, and chemicals. The critical speed where gravity equals centrifugal acceleration at effective radius $R$ is $N_c = \frac{30}{\pi}\sqrt{g/R}$ ($\text{rpm}$).
2. **Continuous discharge:** closely spaced triangular buckets travel at **low speed**; as each bucket tips over the head wheel, its contents pour gently over the flanged back of the preceding bucket into the chute. Used for fragile, lumpy, or heavy materials that would degrade or jam under centrifugal impact.

When a roller chain and sprocket drives the head shaft, speed ratio and chain linear velocity follow standard sprocket kinematics ([[V-belt, Rope and Chain Drives]]):

$$N_1\,T_1 = N_2\,T_2 \qquad v_{\text{chain}} = \frac{p\,T_1\,N_1}{12} \quad [\text{fpm, } p\text{ in inches, } N\text{ in rpm}]$$

> [!example] Worked Example 2. Bucket elevator sprocket teeth and chain speed (Weekly Exam 10, Item 8)
> A roller chain and sprocket drives a vertical centrifugal-discharge bucket elevator. The pitch of the chain connecting the sprockets is $p = 1.75\ \text{in}$. The driving sprocket rotates at $N_1 = 120\ \text{rpm}$ and has $T_1 = 11\ \text{teeth}$, while the driven sprocket rotates at $N_2 = 38\ \text{rpm}$. Determine (a) the number of teeth on the driven sprocket and (b) the linear chain speed in $\text{fpm}$. *(MDSP Weekly Exam 10, Item 8)*
>
> **Basis.** Constant-velocity-ratio chain engagement $N_1 T_1 = N_2 T_2$; integer tooth count on the driven sprocket.
>
> **1. Driven sprocket teeth ($T_2$)**
>
> $T_2 = \dfrac{N_1\,T_1}{N_2} = \dfrac{(120\ \text{rpm})(11\ \text{teeth})}{38\ \text{rpm}} = 34.74\ \text{teeth} \approx 35\ \text{teeth}$
>
> **2. Linear chain speed ($v_{\text{chain}}$)**
>
> $v_{\text{chain}} = \dfrac{p\,T_1\,N_1}{12} = \dfrac{(1.75\ \text{in})(11)(120\ \text{rpm})}{12\ \text{in/ft}} = 192.50\ \text{fpm}$
>
> *(Note: using the pitch circle diameter $D_1 = p / \sin(\pi/T_1) = 6.212\ \text{in}$ gives $v = \pi D_1 N_1 / 12 = 195.14\ \text{fpm}$, slightly higher than the polygon chordal speed $p T_1 N_1 / 12$.)*
>
> > [!success] Answer
> > (a) $T_2 = 35\ \text{teeth}$; (b) $v_{\text{chain}} = 192.5\ \text{fpm}$ (chordal pitch speed).

> [!example] Worked Example 3. Screw conveyor capacity and material friction power (practice problem)
> A horizontal auger conveyor of length $L = 18\ \text{m}$ has flight outside diameter $D = 300\ \text{mm}$, central pipe shaft diameter $d = 75\ \text{mm}$, and pitch $p = 300\ \text{mm}$. It turns at $N = 60\ \text{rpm}$ with a trough loading factor $\phi = 0.30$ carrying grain of bulk density $\rho = 750\ \text{kg/m}^3$ and material factor $F_m = 0.8$. Find (a) the volumetric and mass capacity (t/h) and (b) the material friction power $P_m$ in $\text{kW}$.
>
> **Basis.** $D = 0.300\ \text{m}$, $d = 0.075\ \text{m}$, $p = 0.300\ \text{m}$, $g = 9.81\ \text{m/s}^2$.
>
> **1. Volumetric and mass capacity**
>
> $Q_v = 60\,\dfrac{\pi}{4}(D^2 - d^2)\,p\,N\,\phi = 60\,\dfrac{\pi}{4}\bigl((0.300\ \text{m})^2 - (0.075\ \text{m})^2\bigr)(0.300\ \text{m})(60\ \text{rpm})(0.30)$
>
> $Q_v = 60\,(0.06627\ \text{m}^2)(5.40\ \text{m/min}) = 21.47\ \text{m}^3/\text{h}$
>
> $\dot{m} = \dfrac{\rho\,Q_v}{1000} = \dfrac{(750\ \text{kg/m}^3)(21.47\ \text{m}^3/\text{h})}{1000\ \text{kg/t}} = 16.10\ \text{t/h}$
>
> **2. Material friction power**
>
> $\dot{m}_{\text{kg/s}} = \dfrac{16.10\ \text{t/h} \times 1000\ \text{kg/t}}{3600\ \text{s/h}} = 4.473\ \text{kg/s}$
>
> $P_m = \dfrac{\dot{m}_{\text{kg/s}}\,g\,L\,F_m}{1000} = \dfrac{(4.473\ \text{kg/s})(9.81\ \text{m/s}^2)(18\ \text{m})(0.8)}{1000} = 0.632\ \text{kW}$
>
> > [!success] Answer
> > (a) $Q_v = 21.47\ \text{m}^3/\text{h}$, $\dot{m} = 16.10\ \text{t/h}$; (b) $P_m = 0.632\ \text{kW}$ (plus empty screw, hanger-bearing, and drive losses).

### 2.4 Pneumatic conveying: dilute phase vs. dense phase

A **pneumatic conveyor** moves dry powders or granules through an enclosed pipe using an airstream created by a blower, compressor, or vacuum pump. Enclosed routing prevents dust escape and contamination and threads easily around building columns.

| Feature | Dilute-phase conveying | Dense-phase conveying |
|---|---|---|
| **Flow regime** | Solids fully **suspended** in turbulent air stream | Solids move in **slugs, plugs, or dunes** along pipe bottom |
| **Gas velocity** | High ($15\text{--}35\ \text{m/s}$) | Low ($2\text{--}10\ \text{m/s}$) |
| **Solids-to-air mass ratio** | Low ($< 15\ \text{kg solid/kg air}$) | High ($> 20\text{--}100\ \text{kg solid/kg air}$) |
| **Operating pressure** | Low pressure ($< 100\ \text{kPa}$) or vacuum | High pressure ($100\text{--}600\ \text{kPa}$ via pressure vessel/blow tank) |
| **Best suited for** | Non-abrasive, non-friable powders (flour, plastic pellets, fly ash over short runs) | **Fragile** (friable) or **highly abrasive** materials (sugar crystals, coffee beans, silica sand, cement) |

> [!tip] Quick fact
> Dropping gas velocity too low in a dilute-phase line causes **saltation** (solids settling out and choking the horizontal pipe). Dense phase avoids elbow erosion and particle breakage by keeping velocity low while pushing plugs with higher pressure.

---

## 3. Cranes and hoists

When loads are heavy, discrete, and irregular, such as turbine rotors, machine-tool beds, or shipping containers, a **crane** lifts the load vertically and traverses it horizontally within a bay or yard *(Labra, p. 28)*. A **hoist** performs only the vertical raising and lowering force without a guided car or platform *(Labra, p. 28)*; mounting a hoist onto an overhead **trolley** turns it into a traversing crane system.

![[ipe-mh-03-cranes-eot-jib.png|640]]
*Fig. 3. (a) Overhead traveling (EOT) bridge crane operating between parallel elevated runways; (b) jib crane with a horizontal swinging arm of fixed inclination, contrasted with a luffing boom.*

### 3.1 Crane and hoist terminology and classifications

> [!info] Key crane components *(Labra, p. 28)*
> - **Boom:** a telescopic or fixed inclined arm used to move objects; unlike a jib, a boom changes its inclination angle (luffs).
> - **Jib:** a horizontal arm supporting a trolley or fall block that **does not change its inclination** with the horizontal; also an arm extension of the head of a boom.
> - **Trolley:** a truck or carriage on which the hoisting mechanism is mounted and which travels on an overhead beam or track.
> - **Cab vs. cage:** a **cab** houses the operator, hoisting mechanism, and controlling equipment; a **cage** houses the operator and controlling equipment only.
> - **Buffer vs. bumper:** a **buffer** is a cushioning device that minimizes the shock of collision; a **bumper** stops the moving part at the limit of crane travel and prevents motion beyond a point.

| Equipment type | Structural arrangement | Operational envelope & typical service *(Labra, p. 28)* |
|---|---|---|
| **Overhead traveling (EOT) / bridge crane** | Bridge girder spanning a pair of **parallel elevated runways**; trolley travels along the bridge | Three-axis coverage strictly **limited to the rectangular area between the runways**; maintenance shops, ice plants, turbine halls |
| **Gantry crane** | Similar to an EOT bridge crane, **except** the bridge is supported on **two or more movable legs** running on ground rails | Outdoor yards, mining, piers, container terminals where overhead building runways are absent |
| **Jib crane** | **Fixed crane** with a supported vertical member from which extends a horizontal swinging arm carrying a trolley hoist | Local circular workstation coverage; construction works, maintenance shops |
| **Pillar crane** | Fixed crane whose **vertical member is held only at the base**, carrying a horizontal revolving arm and trolley | Maintenance shops, piers |
| **Derrick crane** | Hoisting mast and luffing boom without a hoistway or guided car/platform | Loading and unloading ships, heavy construction |
| **Crawler crane** | Boom-type mobile crane mounted on **endless tracks or tread belts** *(ASME B30.5)* | Unpaved construction sites and yards (whereas a **locomotive crane** runs on railway tracks) |
| **Monorail** | Single overhead I-beam track with suspended trolley hoist (manual chain block, electric chain, or wire-rope hoist) | Fixed linear or curved material path between workstations |

> [!tip] Quick fact
> - **Hoist vs. crane:** a **hoist** only raises or lowers a load vertically (no car or platform); a **crane** lifts/lowers and moves the load horizontally.
> - **Jib vs. boom:** a **jib** stays horizontal (fixed inclination) and carries a trolley or fall block; a **boom** changes its vertical angle.

### 3.2 Hoisting power calculation

Raising a load of weight $W$ through vertical lift $h$ in time $t$ at steady hoisting speed $v = h/t$ requires useful hook power:

$$P_{\text{hook}} = \frac{W\,h}{t} = W\,v$$

In English units ($W$ in $\text{lb}$, $h$ in $\text{ft}$, $t$ in $\text{s}$), divide $\text{ft}\cdot\text{lb/s}$ by $550$ to obtain horsepower ($\text{hp}$). In SI units ($m$ in $\text{kg}$, $g = 9.81\ \text{m/s}^2$, $h$ in $\text{m}$, $t$ in $\text{s}$), $P_{\text{hook}} = m g h / t$ gives watts ($\text{W}$).

> [!example] Worked Example 4. EOT crane hoisting horsepower (MD Problems 3, Items 41 and 42)
> (a) A casting weighing $300\ \text{lb}$ is lifted $10\ \text{ft}$ in $12\ \text{s}$ by an overhead crane. Find the horsepower developed. *(MD Problems 3, Item 41)*
> (b) A casting of mass $150\ \text{kg}$ is lifted $4\ \text{m}$ in $15\ \text{s}$ by a crane. Find the power developed in watts. *(MD Problems 3, Item 42)*
>
> **Basis.** Steady vertical lifting at constant velocity (acceleration work neglected); $1\ \text{hp} = 550\ \text{ft}\cdot\text{lb/s}$, $g = 9.81\ \text{m/s}^2$.
>
> **Part (a): English units**
>
> $P = \dfrac{W\,h}{t} = \dfrac{(300\ \text{lb})(10\ \text{ft})}{12\ \text{s}} = 250.0\ \text{ft}\cdot\text{lb/s}$
>
> $P = \dfrac{250.0\ \text{ft}\cdot\text{lb/s}}{550\ (\text{ft}\cdot\text{lb/s})/\text{hp}} = 0.4545\ \text{hp} \approx 0.45\ \text{hp}$
>
> **Part (b): SI units**
>
> $P = \dfrac{m\,g\,h}{t} = \dfrac{(150\ \text{kg})(9.81\ \text{m/s}^2)(4\ \text{m})}{15\ \text{s}} = 392.4\ \text{W} \approx 392\ \text{W}$
>
> > [!success] Answer
> > (a) $0.45\ \text{hp}$; (b) $392\ \text{W}$.

### 3.3 Crane safety and signaling

1. **Rated load capacity marking:** on the hoist, load block, or an equally visible space of every hoist designed to lift vertically, the **rated load capacity** must be legibly marked.
2. **Brake inspection:** under Philippine PSME Code and plant safety rules, mechanically and electrically operated crane and hoist brakes must be inspected **periodically**.
3. **Standard ASME B30.5 crane hand signals:**
   - **Stop:** extend **one arm horizontally, palm down**, and hold position rigidly (emergency stop uses both arms extended, palms down, swung back and forth horizontally).
   - **Hoist (two-hand signal):** hold **both arms horizontally at the sides, fully extended**, and move **upward and return** (the **Lower** signal moves both extended arms **downward**).
   - **One-hand hoist / lower:** forearm vertical, forefinger pointing up, move hand in small horizontal circle (hoist); arm extended downward, forefinger pointing down, move hand in small horizontal circle (lower).

> [!question] Theory check: Crane whistle signals
> Older Philippine mechanical engineering board reviewers state **five short blasts** for **"lower the boom."** Neither ASME B30.2/B30.5 nor OSHA 1926.1419 prescribes a standard whistle-blast code for boom movement (they standardize hand and voice signals); if a plant uses audible whistle signals, they must be posted locally and agreed upon before lifting. Treat "five short blasts = lower the boom" strictly as a local reviewer convention.

---

## 4. Elevators and warehouse lifting equipment

In multi-storey plants, warehouses, and commercial buildings, **elevators** move passengers or freight vertically along rigid **guide rails** inside an enclosed **hoistway**. Unlike a crane or hoist, an elevator has a guided car or platform and carries strict statutory safety codes covering wire ropes, pit buffers, platform loading, and building occupancy.

![[ipe-mh-04-traction-elevator.png|560]]
*Fig. 4. Traction elevator hoistway showing machine-room driving and deflector sheaves, minimum three suspension ropes, guided car, counterweight, and pit buffers.*

### 4.1 Traction vs. winding-drum elevators and wire ropes

A **traction elevator** passes parallel steel hoisting ropes over a grooved **driving sheave** in the machine room (often with a secondary **deflector/idler sheave**) that connects the car on one side to a **counterweight** $W_c$ on the other. Motion relies on friction between rope and sheave ($T_1 / T_2 \le e^{\mu\theta}$); if the car bottoms out, traction slips rather than winding the counterweight into the overhead beams.

A **winding-drum elevator** anchors hoisting ropes directly onto a grooved rotating drum without a counterweight traction loop and is limited to slow, low-rise freight service.

From standard wire-rope practice *(MD Ref, p. 56; [[V-belt, Rope and Chain Drives]])*:

| Wire-rope construction | Flexibility & wear profile | Primary applications *(MD Ref, p. 56)* |
|---|---|---|
| **$6 \times 7$** | Coarse wires, high abrasion resistance, stiff | Haulage, tramways, guy wires |
| **$6 \times 19$** | Balanced flexibility and wear resistance | General-purpose hoisting, cranes, standard elevators |
| **$6 \times 37$** | Fine wires, extra flexible | High-speed elevators, overhead cranes, hoists |
| **$8 \times 19$** | Eight strands, extra-flexible hoisting | Traction elevators and tight-sheave hoisting |

> [!tip] Quick fact
> - **Minimum hoisting ropes (ASME A17.1):** **3 ropes** for traction elevators; **2 ropes** for winding-drum elevators.
> - **Minimum rope diameter (ASME A17.1):** **$9.5\ \text{mm}$ ($3/8\ \text{in}$)** for both hoisting and counterweight suspension ropes.[^rope-dia]
> - **Buffer:** an energy-absorbing device (spring or oil-hydraulic) in the hoistway pit designed to stop a descending car or counterweight beyond its lowest normal limit of travel *(ASME A17.1)*.
> - **Hoistway grouping (PD 1096 / IBC):** when **4 or more elevators** serve the same portion of a building, they must be located in **not less than 2 hoistways**, with a **maximum of 4 elevators** in any single hoistway. Residential apartments or condominiums of **5 storeys or more** must keep **at least 1** passenger elevator on **24-hour constant service** *(PD 1096 IRR)*.[^storey-conflict]

**Table 1. ASME A17.1 minimum factor of safety for passenger elevator suspension wire ropes** *(ASME A17.1 Table 2.20.3)*

| Rated car speed ($\text{fpm}$) | Rated car speed ($\text{m/s}$) | Minimum factor of safety (passenger) |
|---|---|---|
| $50$ | $0.25$ | $7.60$ |
| $150$ | $0.76$ | $8.20$ |
| $350$ | $1.78$ | $9.50$ |
| $450$ | $2.29$ | $10.00$ |
| $600$ | $3.05$ | $10.60$ |
| $1000$ | $5.08$ | $11.55$ |
| $1400\text{--}1500+$ | $7.11\text{--}7.62+$ | $11.90$ |

### 4.2 Elevator kinematics and PSME Code sizing

During startup acceleration $a$ from rest to rated velocity $v$ over travel distance $S$, constant-acceleration kinematics gives:

$$v_2^2 = v_1^2 + 2\,a\,S \quad \Longrightarrow \quad a = \frac{v^2}{2\,S}$$

With upward acceleration $a$, the total tensile load $F_t$ on the suspension ropes adds inertial force and equivalent bending load $F_b$ to static car-plus-rope weight *(MD Ref, p. 56)*:

$$F_t = \left(1 + \frac{a}{g}\right)(W_L + W_r) + F_b \qquad \text{or simply } T = m\,(g + a)\text{ neglecting }W_r, F_b$$

For sizing car capacity and building elevator count, Philippine ME board exams use the **PSME Code** empirical formulas *(MD Ref, p. 56)*:

- **Maximum rated load $W$ ($\text{kg}$) from net inside platform area $A$ ($\text{m}^2$):**

$$W = 35.10\,A^2 + 326.224\,A \quad [\text{kg}], \qquad A \le 4.65\ \text{m}^2$$

$$W = 2.458\,A^2 + 611.36\,A - 621.4 \quad [\text{kg}], \qquad A > 4.65\ \text{m}^2$$

*(These metric quadratics match ASME A17.1 passenger car minimum rated load curves converted from $\text{lb}$ and $\text{ft}^2$, where $50\ \text{ft}^2 = 4.65\ \text{m}^2$.)*

- **Building occupancy and required number of elevators *(MD Ref, p. 56)*:**

$$\text{No. of persons} = \frac{A_F}{9.3} \qquad \text{No. of elevators} = \left\lceil\frac{\text{No. of persons}}{220}\right\rceil$$

where $A_F$ is the total net floor area ($\text{m}^2$) occupied above the first floor, and fractional elevator counts round up to the next whole unit.

> [!example] Worked Example 5. Elevator startup acceleration and dynamic cable tension (IBONG MDSP 3, p. 3)
> An elevator used in building construction rises $366\ \text{m}$ with an operating speed of $v = 5\ \text{m/s}$ and reaches full speed from rest in $S = 10.68\ \text{m}$. When loaded with construction materials, its total mass is $m = 2000\ \text{kg}$. Determine (a) the uniform acceleration of the elevator in $\text{m/s}^2$ and (b) the dynamic hoisting rope tension during upward acceleration (neglecting rope mass and bending). *(IBONG TIRIRIT MDSP 3, p. 3)*
>
> **Basis.** Constant upward acceleration from $v_1 = 0$ to $v_2 = 5\ \text{m/s}$ over $S = 10.68\ \text{m}$; $g = 9.81\ \text{m/s}^2$. The $366\ \text{m}$ total rise is not needed for acceleration.
>
> **1. Acceleration ($a$)**
>
> $a = \dfrac{v_2^2 - v_1^2}{2\,S} = \dfrac{(5\ \text{m/s})^2 - 0}{2\,(10.68\ \text{m})} = \dfrac{25\ \text{m}^2/\text{s}^2}{21.36\ \text{m}} = 1.1704\ \text{m/s}^2 \approx 1.17\ \text{m/s}^2$
>
> **2. Dynamic rope tension ($T$)**
>
> $T = m\,(g + a) = (2000\ \text{kg})(9.81\ \text{m/s}^2 + 1.1704\ \text{m/s}^2) = 21{,}960.8\ \text{N} = 21.96\ \text{kN}$
>
> > [!success] Answer
> > (a) $a = 1.17\ \text{m/s}^2$; (b) $T = 21.96\ \text{kN}$ (compared with $19.62\ \text{kN}$ static weight).

> [!example] Worked Example 6. Elevator platform load and building occupancy sizing (MD Ref, p. 56)
> Using the PSME Code elevator sizing equations:
> (a) Find the maximum rated load ($\text{kg}$) for net inside platform areas of $A = 4.0\ \text{m}^2$ and $A = 10.0\ \text{m}^2$.
> (b) Find the required net platform area for a maximum rated load of $W = 13{,}600\ \text{kg}$.
> (c) If $860$ persons occupy a building above the first floor, how many elevators are required?
>
> **Basis.** PSME Code platform-area piecewise formula split at $4.65\ \text{m}^2$ and occupancy rule of $220$ persons per elevator *(MD Ref, p. 56)*.
>
> **Part (a1): $A = 4.0\ \text{m}^2 \le 4.65\ \text{m}^2$**
>
> $W = 35.10\,(4.0)^2 + 326.224\,(4.0) = 561.60 + 1304.896 = 1866.50\ \text{kg}$
>
> **Part (a2): $A = 10.0\ \text{m}^2 > 4.65\ \text{m}^2$**
>
> $W = 2.458\,(10.0)^2 + 611.36\,(10.0) - 621.4 = 245.80 + 6113.60 - 621.40 = 5738.0\ \text{kg}$
>
> **Part (b): Required area for $W = 13{,}600\ \text{kg}$ ($> 2275\ \text{kg}$ at $4.65\ \text{m}^2$, so $A > 4.65\ \text{m}^2$)**
>
> $2.458\,A^2 + 611.36\,A - 621.4 = 13{,}600 \quad \Longrightarrow \quad 2.458\,A^2 + 611.36\,A - 14{,}221.4 = 0$
>
> $A = \dfrac{-611.36 + \sqrt{611.36^2 - 4(2.458)(-14{,}221.4)}}{2(2.458)} = \dfrac{-611.36 + 716.65}{4.916} = 21.418\ \text{m}^2 \approx 21.42\ \text{m}^2$
>
> **Part (c): Required elevator count for $860$ occupants**
>
> $N_{\text{elev}} = \dfrac{860}{220} = 3.91 \longrightarrow 4\ \text{elevators}$
>
> > [!success] Answer
> > (a) $1866.5\ \text{kg}$ at $4\ \text{m}^2$, $5738\ \text{kg}$ at $10\ \text{m}^2$; (b) $21.42\ \text{m}^2$; (c) $4\ \text{elevators}$.

### 4.3 Escalators and warehouse vehicles

An **escalator** is a power-driven, inclined, continuous stairway used for raising or lowering passengers. Under ASME A17.1 and elevator safety codes, the angle of inclination must **not exceed $30^\circ$** from the horizontal, and the rated speed measured along the angle of inclination must **not exceed $38\ \text{m/min}$** ($125\ \text{fpm}$).[^balustrade-width]

A **counterbalanced forklift** balances a cantilevered fork load ahead of the front drive axle against a heavy rear counterweight. Stability depends on keeping the combined center of gravity inside the **stability triangle** formed by the two front drive wheels and the pivot center of the steering rear axle; lifting higher or extending the load center beyond $600\ \text{mm}$ ($24\ \text{in}$) reduces safe rated capacity.

An **Automated Storage and Retrieval System (AS/RS)** uses computer-controlled high-bay storage racks served by rail-guided **storage/retrieval (S/R) cranes** traveling along narrow aisles between pickup-and-deposit (P&D) stations for high warehouse cube utilization.

---

## 5. Self-checks

> [!question]- 1. Why is a snub pulley placed near the head pulley of a belt conveyor, and how does it lower tight-side belt tension $T_1$?
> > [!success]- Answer
> > The snub pulley bends the return belt closer to the head pulley, increasing the angle of wrap $\theta$ from $180^\circ$ to roughly $210^\circ\text{--}220^\circ$. Since $T_1 = T_e\,e^{\mu\theta}/(e^{\mu\theta}-1)$, a larger wrap ratio $e^{\mu\theta}$ delivers the same effective pull $T_e = T_1 - T_2$ with a smaller slack-side tension $T_2$ and therefore a lower tight-side tension $T_1$.

> [!question]- 2. Compare a centrifugal-discharge bucket elevator with a continuous-discharge bucket elevator.
> > [!success]- Answer
> > A centrifugal-discharge elevator runs at high head-wheel speed with spaced buckets so centrifugal force flings bulk solids into the discharge chute. A continuous-discharge elevator runs slowly with closely spaced triangular buckets so material pours gently over the back of the preceding bucket without impact breakage.

> [!question]- 3. Under Philippine OSHS Rule 1200, how must a screw conveyor positioned 1.5 m above a walkway floor be guarded?
> > [!success]- Answer
> > Any screw conveyor located $2100\ \text{mm}$ ($2.1\ \text{m}$) or less above the floor or working level must be completely covered with substantial lids to prevent personnel contact with the rotating flights. (Standard railings are permitted only when the conveyor is $600\ \text{mm}$ or less above the floor or below floor level.)

> [!question]- 4. State the difference between (a) a jib and a boom, and (b) an EOT bridge crane and a gantry crane.
> > [!success]- Answer
> > (a) A jib is a horizontal arm supporting a trolley or fall block that does not change its inclination angle, whereas a boom is an arm that luffs (changes its angle with the horizontal). (b) An EOT bridge crane runs on parallel elevated building runways, whereas a gantry crane supports its bridge on two or more movable legs running on ground rails.

> [!question]- 5. In ASME B30.5 crane hand signals, how do you distinguish the two-hand Hoist signal from the Stop signal?
> > [!success]- Answer
> > Stop is a one-arm signal: arm extended horizontally, palm down, held rigidly. The two-hand Hoist signal holds both arms extended horizontally at the sides and moves them upward and back (the Lower signal moves them downward).

> [!question]- 6. What are the minimum wire-rope count, minimum rope diameter, and passenger safety factor at 1,500 fpm for a traction elevator under ASME A17.1?
> > [!success]- Answer
> > Minimum 3 hoisting ropes (vs. 2 for drum elevators), minimum diameter $9.5\ \text{mm}$ ($3/8\ \text{in}$) for hoisting and counterweight ropes, and minimum factor of safety $11.90$ at $1500\ \text{fpm}$.

> [!question]- 7. Why does a traction elevator avoid pulling the counterweight into the overhead machine beams if the car bottoms out on the pit buffers?
> > [!success]- Answer
> > Traction depends on friction between the ropes and driving sheave ($T_1/T_2 \le e^{\mu\theta}$). Once the car rests on the pit buffers, tight-side tension $T_1$ drops sharply, so the driving sheave loses traction and slips under the counterweight ropes instead of hoisting the counterweight upward.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Belt Conveyor Capacity and Drive Motor Power
- **Spot it:** givens include belt cross-sectional area $A$ (or width/trough load), belt speed $v$, bulk density $\rho$, length $L$, lift $H$, friction factor $f$, wrap angle $\theta$, and $\mu$.
- **3-Minute Steps:**
  1. Compute capacity: $Q_v = 3600 A v$ ($\text{m}^3/\text{h}$) and $\dot{m} = 3.6 \rho A v$ ($\text{t/h}$); material line mass $m_{\text{mat}} = \rho A$ ($\text{kg/m}$).
  2. Sum effective pull: $T_e = m_{\text{mat}} g H + f L g (m_{\text{mat}} + m_{\text{parts}})$ ($\text{N}$).
  3. Find tensions: convert $\theta$ to **radians**, compute $r = e^{\mu\theta}$, $T_2 = T_e/(r-1)$, $T_1 = T_2 + T_e$.
  4. Motor power: $P_{\text{motor}} = T_e v / (1000\,\eta_{\text{drive}})$ ($\text{kW}$).
- **Traps & conventions:** never plug $\theta$ in degrees into $e^{\mu\theta}$; distinguish metric tons ($\text{t/h} = 1000\ \text{kg/h}$) from short tons ($2000\ \text{lb/h}$).
- **Sanity check:** $T_e / \dot{m}$ is higher for steep lifts ($H > 0$); shaft power is roughly $0.00272\,\dot{m}\,H$ ($\text{kW}$) just for lifting before friction.

### Pattern 2: Bucket Elevator Roller-Chain Sprocket Teeth and Speed
- **Spot it:** "vertical centrifugal discharge bucket elevator" with chain pitch $p$, driving teeth $T_1$, and speeds $N_1$ and $N_2$.
- **3-Minute Steps:**
  1. Tooth count: $T_2 = N_1 T_1 / N_2$ and round to the nearest integer tooth.
  2. Chain speed: $v = p T_1 N_1 / 12$ ($\text{fpm}$ when $p$ is in inches and $N_1$ in rpm).
- **Traps & conventions:** chain pitch $p$ is often given as extra information when only $T_2$ is asked; do not confuse chordal speed ($p T_1 N_1 / 12$) with pitch-circle speed ($\pi D_1 N_1 / 12$).
- **Sanity check:** slower shaft ($N_2 < N_1$) always takes the larger sprocket ($T_2 > T_1$).

### Pattern 3: Crane / Hoist Lifting Power
- **Spot it:** load weight $W$ (or mass $m$), vertical lift $h$, and lift time $t$ for hook power.
- **3-Minute Steps:**
  1. English: $P_{\text{hp}} = (W\,h) / (550\,t)$.
  2. SI: $P_{\text{W}} = (m\,g\,h) / t$ with $g = 9.81\ \text{m/s}^2$.
- **Traps & conventions:** divide by $550\ \text{ft}\cdot\text{lb/s}$ per $\text{hp}$ (or $33{,}000\ \text{ft}\cdot\text{lb/min}$); if mass $m$ in $\text{kg}$ is given, multiply by $g = 9.81\ \text{m/s}^2$ before dividing by $t$.
- **Sanity check:** $300\ \text{lb}$ lifted $< 1\ \text{ft/s}$ is well under $1\ \text{hp}$.

### Pattern 4: Elevator Kinematics and Dynamic Cable Load
- **Spot it:** operating speed $v$, acceleration distance $S$, loaded mass $m$ (often with unused total building rise like $366\ \text{m}$).
- **3-Minute Steps:**
  1. Acceleration from rest: $a = v^2 / (2S)$.
  2. Dynamic cable tension accelerating upward: $T = m(g + a)$ (add rope weight $W_r$ and bending $F_b$ if wire-rope properties are given).
- **Traps & conventions:** ignore total building height when only startup distance $S$ and final speed $v$ are needed for $a$.
- **Sanity check:** normal elevator acceleration is $0.8\text{--}1.8\ \text{m/s}^2$ ($0.08g\text{--}0.18g$); values above $3\ \text{m/s}^2$ signal a unit slip.

### Pattern 5: PSME Code Elevator Platform Load and Building Occupancy
- **Spot it:** net inside platform area $A$ ($\text{m}^2$), or building occupants / floor area $A_F$ above the 1st floor.
- **3-Minute Steps:**
  1. Check threshold $A = 4.65\ \text{m}^2$: use $35.10 A^2 + 326.224 A$ for $A \le 4.65$, or $2.458 A^2 + 611.36 A - 621.4$ for $A > 4.65$.
  2. Solving for $A$ given $W$: compare $W$ against $2275\ \text{kg}$ (value at $4.65\ \text{m}^2$) to pick the right quadratic, then apply the quadratic formula.
  3. Occupancy: $\text{Persons} = A_F / 9.3$, $\text{Elevators} = \lceil \text{Persons} / 220 \rceil$.
- **Traps & conventions:** always round the elevator count **up** to the next integer; never mix up the $4.65\ \text{m}^2$ piecewise equations.
- **Sanity check:** load intensity is roughly $460\text{--}630\ \text{kg/m}^2$ across typical platform sizes.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units & notes |
|---|---|---|
| Belt volumetric capacity | $Q_v = 3600\,A\,v$ | $\text{m}^3/\text{h}$; $A$ in $\text{m}^2$, $v$ in $\text{m/s}$ |
| Belt mass capacity (TPH) | $\dot{m} = 3.6\,\rho\,A\,v = \rho Q_v / 1000$ | $\text{t/h}$; $\rho$ in $\text{kg/m}^3$ |
| Belt effective tension | $T_e = P_1 + P_2 + P_3 = m_{\text{mat}} g H + f L g (m_{\text{mat}} + m_{\text{parts}})$ | $\text{N}$; $m_{\text{mat}} = \rho A$ in $\text{kg/m}$ |
| Belt wrap tension limit | $T_1 / T_2 = e^{\mu\theta}$ | $\theta$ in $\text{rad}$ |
| Belt slack & tight tensions | $T_2 = \dfrac{T_e}{e^{\mu\theta} - 1},\quad T_1 = T_2 + T_e$ | $\text{N}$ |
| Belt drive motor power | $P_{\text{motor}} = \dfrac{T_e\,v}{1000\,\eta_{\text{drive}}}$ | $\text{kW}$ |
| Screw conveyor capacity | $Q_v = 60\,\dfrac{\pi}{4}(D^2 - d^2)\,p\,N\,\phi$ | $\text{m}^3/\text{h}$; $D, d, p$ in $\text{m}$, $N$ in $\text{rpm}$ |
| Screw material power | $P_m = \dfrac{\dot{m}_{\text{kg/s}}\,g\,L\,F_m}{1000}$ | $\text{kW}$ |
| Sprocket tooth & speed ratio | $N_1 T_1 = N_2 T_2$ | integer teeth $T$ |
| Chain linear speed | $v = \dfrac{p\,T_1\,N_1}{12}$ | $\text{fpm}$; $p$ in $\text{in}$, $N_1$ in $\text{rpm}$ |
| Crane hoisting power | $P = \dfrac{W h}{550 t}\ \text{hp} = \dfrac{m g h}{t}\ \text{W}$ | $1\ \text{hp} = 550\ \text{ft}\cdot\text{lb/s}$ |
| Elevator uniform acceleration | $a = \dfrac{v_2^2 - v_1^2}{2S}$ | $\text{m/s}^2$ |
| Wire-rope total load | $F_t = \left(1 + \dfrac{a}{g}\right)(W_L + W_r) + F_b$ | $\text{lb}$ or $\text{N}$ |
| Wire-rope breaking strength | $\text{B.S.} \approx \dfrac{D_{\text{mm}}^2}{20}$ | metric tons ($D$ in $\text{mm}$); $F_u = 76{,}000 d_r^2\ \text{lb}$ |
| Rated load ($A \le 4.65\ \text{m}^2$) | $W = 35.10\,A^2 + 326.224\,A$ | $\text{kg}$; $A$ in $\text{m}^2$ (PSME Code) |
| Rated load ($A > 4.65\ \text{m}^2$) | $W = 2.458\,A^2 + 611.36\,A - 621.4$ | $\text{kg}$; $A$ in $\text{m}^2$ (PSME Code) |
| Building occupancy & elevators | $\text{Persons} = \dfrac{A_F}{9.3},\quad N_{\text{elev}} = \left\lceil\dfrac{\text{Persons}}{220}\right\rceil$ | $A_F$ in $\text{m}^2$ above 1st floor |

---

## Appendix B. Board traps

1. **Wrap angle $\theta$ in radians:** entering $\theta = 210^\circ$ directly into $e^{\mu\theta}$ instead of $3.665\ \text{rad}$ blows up the tension ratio exponentially.
2. **Metric ton vs. short ton:** $1\ \text{metric ton (t)} = 1000\ \text{kg}$; $1\ \text{short ton} = 2000\ \text{lb} = 907.2\ \text{kg}$. Check units before converting TPH.
3. **Screw conveyor OSHS heights:** $2100\ \text{mm}$ or less above floor requires **substantial lids**; $600\ \text{mm}$ or less permits standard railings or covers/gratings.
4. **Centrifugal vs. continuous bucket discharge:** centrifugal is **high speed** with **spaced** buckets; continuous is **low speed** with **closely spaced** triangular buckets.
5. **Sprocket pitch is not needed for tooth count:** $T_2 = N_1 T_1 / N_2$ depends only on speeds and driving teeth, though pitch $p$ gives linear chain speed.
6. **Jib vs. boom:** a **jib** stays at fixed horizontal inclination; a **boom** changes its vertical angle (luffs).
7. **Buffer vs. bumper:** a **buffer** cushions/absorbs kinetic energy (elevator pit or crane end); a **bumper** is a rigid limit stop on a crane runway.
8. **Cab vs. cage:** a crane **cab** houses the hoisting mechanism as well as the operator and controls; a **cage** houses only the operator and controls.
9. **Traction vs. drum elevator minimum ropes:** **3** hoisting ropes for traction, **2** for drum-type; minimum rope diameter is **$9.5\ \text{mm}$ ($3/8\ \text{in}$)** for both hoisting and counterweight ropes.
10. **ASME A17.1 factor of safety vs. speed:** passenger elevator rope safety factor increases with rated speed ($7.60$ at $50\ \text{fpm}$, $9.50$ at $350\ \text{fpm}$, $10.00$ at $450\ \text{fpm}$, **$11.90$ at $1500\ \text{fpm}$**).
11. **PSME Code platform-area cutoff:** always test whether $A \le 4.65\ \text{m}^2$ or $A > 4.65\ \text{m}^2$ (boundary load $\approx 2275\ \text{kg}$) before picking the quadratic equation.
12. **Unused givens in elevator kinematics:** total building rise (e.g., $366\ \text{m}$) and car mass ($2000\ \text{kg}$) are not used when computing startup acceleration from $v$ and startup distance $S$.

---

## Appendix C. Source index

**Labra, Industrial Plant Engineering (p. 28)**

| Page | Content | Placed in |
|---|---|---|
| 28 | Conveyor definition; types (belt, spiral/screw, flight/scraper, pivoted bucket, larries); belt conveyor power $P_T = P_1 + P_2 + P_3$; screw conveyor guarding | §1, §1.2, §2.1, §2.2; footnotes oars-typo, screw-guard |
| 28 | Cranes and hoisting equipment terms (boom, buffer, bumper, cab, cage, jib, trolley); crane types (EOT, derrick, jib, gantry, pillar); hoists | §3.1 |

**Machine Design with Machine Shop Practice References (p. 56)**

| Page | Content | Placed in |
|---|---|---|
| 56 | Wire ropes (lay, $6\times 7$, $6\times 19$, $6\times 37$, $8\times 19$, bending load, ultimate strength, safety factors) | §4.1 |
| 56 | Elevators: PSME Code occupancy ($A_F/9.3$, persons/220), platform-area load formulas ($\le 4.65\ \text{m}^2$ and $> 4.65\ \text{m}^2$), breaking strength rule of thumb | §4.2; Worked Example 6 |

**Capote & Mandawe, Industrial Plant Engineering (Ch. 7)**

| Page | Content | Placed in |
|---|---|---|
| VII-23 | Accordion roller conveyor definition | §2.2 |

**Board problem sets & standard codes**

| Source | Content | Placed in |
|---|---|---|
| MDSP Weekly Exam 10, Item 8 | Roller-chain-driven vertical centrifugal discharge bucket elevator | §2.3; Worked Example 2 |
| MD Problems 3, Items 41 and 42 | Overhead crane lifting horsepower (English and SI) | §3.2; Worked Example 4 |
| IBONG TIRIRIT MDSP 3, p. 3 | Construction elevator acceleration and cable load | §4.2; Worked Example 5 |
| ASME A17.1 / ASME B30.5 / PD 1096 / OSHS | Safety factors, min rope counts & diameter, crane hand signals, hoistway grouping, escalator limits | §2.1, §3.3, §4.1, §4.3; footnotes rope-dia, storey-conflict, balustrade-width |

---

[^oars-typo]: Labra (p. 28) prints "coal, copra, oars, packages" for belt conveyor cargoes and "pivoted buck carriers" / "expect that the bridge" under gantry cranes; these are read as **ores**, **pivoted bucket carriers**, and **except that the bridge**.
[^screw-guard]: Labra (p. 28) lists a horizontal-bar feed guard spacing of "not more than 2,440 mm apart" alongside the $2100\ \text{mm}$ lid and $600\ \text{mm}$ railing rules. Under Philippine OSHS Rule 1200, the active statutory height thresholds for screw conveyors are **$2100\ \text{mm}$ or less** (substantial lids) and **$600\ \text{mm}$ or less** (standard railings or covers/gratings); $2440\ \text{mm}$ ($8\ \text{ft}$) reflects general overhead guarding length/clearance wording rather than bar gap spacing.
[^rope-dia]: Under ASME A17.1 (2.20.4) and California Title 8 §3042(f)(3), minimum hoisting and counterweight rope diameter is **$3/8\ \text{in}$ ($9.5\ \text{mm}$)**. Older local reviewer printings sometimes list far larger diameters ($25\text{--}60\ \text{mm}$) in multiple-choice distractors.
[^storey-conflict]: PD 1096 (National Building Code of the Philippines) IRR requires at least one passenger elevator on 24-hour constant service in residential apartments or condominiums of **5 storeys or more**. Local municipal notes vary between 5 and 6 storeys for general commercial buildings.
[^balustrade-width]: Local board reviewers quote a minimum escalator balustrade width of $560\ \text{mm}$ and a maximum of $1.20\ \text{m}$; ASME A17.1 specifies step widths of $22\text{--}40\ \text{in}$ ($560\text{--}1016\ \text{mm}$), so the $1.20\ \text{m}$ figure represents a local code/reviewer convention rather than ASME A17.1 step width.
