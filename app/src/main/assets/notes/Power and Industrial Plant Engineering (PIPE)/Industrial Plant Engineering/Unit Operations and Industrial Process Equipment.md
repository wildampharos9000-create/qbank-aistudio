---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Materials handling & industrial equipment"
subtopic:
  - "Separation & process equipment"
concepts:
  - Size reduction; crushers (jaw, gyratory, cone, roll, impact) and grinding mills (ball, rod, VRM)
  - Comminution energy laws (Rittinger, Kick, Bond) and ball mill critical speed
  - Screening and classification (grizzlies, vibrating screens, trommels, air classifiers, hydrocyclones)
  - Solid-gas separation (settling chambers, cyclones, baghouses, electrostatic precipitators, wet scrubbers)
  - Solid-liquid separation (thickeners, clarifiers, plate-and-frame and rotary vacuum drum filters, centrifuges)
  - Liquid-liquid and vapor-liquid separation (coalescers, flash drums, Souders-Brown, demisters)
  - Liquid agitation (baffles, propellers, turbines, paddles, anchors, Reynolds and power numbers) and solid blending
  - Industrial dryers (classification, hygroscopic vs. non-hygroscopic, wet vs. dry basis, mass and psychrometric balance)
  - Evaporators, crystallizers, distillation/absorption columns, rotary and shaft kilns
  - Bulk material storage and feeding (mass-flow vs. funnel-flow silos, rotary airlocks, belt/apron/vibratory feeders)
sources:
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 6 Air Conditioning (Dryer and Hygroscopic Materials), pp. VI-8 to VI-10 (PDF pp. 153-154) and Problems 27, 28, 33, 34 (PDF pp. 163-167)"
  - "ALCO Mechanical Engineering board problems, Air Conditioning Nos. 13-15, 26-30, printed pp. 426-441 (PDF pp. 217-224)"
  - "Standard unit-operations references (McCabe, Smith & Harriott; Perry's Chemical Engineers' Handbook; Geankoplis)"
status: unread
board-subject: PIPE
tags:
  - Materials-handling-and-industrial-equipment
  - Separation-and-process-equipment
  - unit-operations
  - industrial-dryers
  - size-reduction
semester: 4th Year - 2nd Semester
needs:
  - "[[Fluid Properties and Fundamentals]]"
  - "[[Pipe Flow, Losses and Networks]]"
  - "[[Steam Power Plant Layout, Circuits and Components]]"
---

# Unit Operations and Industrial Process Equipment

> [!abstract] Overview
> - **Section 1** covers size reduction and classification: jaw, gyratory, cone, roll, and impact crushers; ball, rod, and vertical roller mills; Bond, Rittinger, and Kick comminution laws; screening and classification, plus **Worked Example 1** (Bond crushing power and ball mill critical speed).
> - **Section 2** covers mechanical and phase separation: solid-gas collectors (settling chambers, cyclones, baghouses, ESPs, wet scrubbers), solid-liquid separation (thickeners, clarifiers, filter presses, rotary vacuum drum filters, centrifuges), liquid-liquid and vapor-liquid separators (coalescers, flash drums, demisters), plus **Worked Example 2** (cyclone $d_{50}$ cut size and Stokes settling velocity).
> - **Section 3** covers mixing, agitation, and blending: baffled tank agitation with axial and radial impellers, impeller Reynolds and power numbers, solid-solid ribbon and tumbler blenders, inline static mixers, plus **Worked Example 3** (Rushton turbine shaft power).
> - **Section 4** covers thermal and mass transfer equipment: industrial dryers (Capote & Mandawe classifications, wet-basis vs. dry-basis moisture, full air and psychrometric energy balance), evaporators and crystallizers, distillation and absorption towers, kilns and furnaces, plus **Worked Examples 4, 5, 6, and 7** (copra moisture balance, isothermal steam-coil dryer fan sizing, palay heater/dryer balance, and single-effect evaporator steam economy).
> - **Section 5** covers bulk material storage and feeding: mass-flow vs. funnel-flow silos, arching and ratholing, rotary airlock valves, belt, apron, screw, and vibratory feeders, plus **Worked Example 8** (silo capacity and emptying time).
> - **Section 6** gives seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and **Appendices A to C**.

**Sources.** Dryer classifications, hygroscopic definitions, moisture balances, and past Philippine ME board dryer problems come from Capote and Mandawe, *Industrial Plant Engineering*, Chapter 6, cited as *(Capote & Mandawe, p. VI-n)*, alongside the ALCO board problem book, chapter *Air Conditioning*, cited as *(ALCO, Air Conditioning No. n, p. n)*. Comminution laws, mechanical separation, agitation, evaporation, distillation, and bulk solids theory follow standard chemical and mechanical engineering unit-operations references (McCabe, Smith & Harriott, *Unit Operations of Chemical Engineering*; *Perry's Chemical Engineers' Handbook*), cited as *(standard unit-operations theory)*.

**How to read this pack.** Sections 1, 2, 3, and 5 build the mechanical picture of solid-handling and phase-separation hardware before introducing short sizing equations (Bond power, critical speed, cyclone $d_{50}$, impeller power, and silo volume). Section 4 carries the heaviest board-exam calculation load through industrial dryer mass and psychrometric balances, where conserving bone-dry solids and dry air solves nearly every problem.

**Assumed background.** Fluid density and viscosity ([[Fluid Properties and Fundamentals]]); pipe friction and pressure drop ([[Pipe Flow, Losses and Networks]]); steam-plant heat exchangers and condensers ([[Steam Power Plant Layout, Circuits and Components]]); moist-air humidity ratio, enthalpy, and psychrometric charts ([[Psychrometrics and Air Conditioning Processes]]); heat transfer modes ([[Conduction, Convection, Radiation and Heat Exchangers]]).

---

## 1. Size reduction and classification

Solid raw materials such as limestone, coal, ore, and clinker arrive from quarries or stockpiles as coarse lumps that cannot react quickly, burn completely, or blend uniformly. Before a kiln, boiler, or dissolver can process them, the plant reduces particle size by mechanical breakage and separates the stream into controlled size fractions.

> [!tip] Quick fact
> - **Crushers** handle coarse, dry lumps (feed up to $1.5\text{ m}$ down to $5\text{--}25\text{ mm}$) mainly by **compression**; **grinding mills** handle finer feed (below $25\text{ mm}$ down to micron powders) mainly by **impact and attrition** *(standard unit-operations theory)*.
> - **Bond's law** applies to intermediate crushing and grinding ($n = 1.5$); **Kick's law** fits coarse crushing ($n = 1$); **Rittinger's law** fits fine grinding where new surface area dominates ($n = 2$) *(standard unit-operations theory)*.
> - A **ball mill** normally runs at **$65\%$ to $80\%$ of critical speed** $N_c$; running at or above $N_c$ pins the balls to the shell by centrifugal force and stops grinding *(standard unit-operations theory)*.

### 1.1 Crushers (jaw, gyratory, cone, roll, impact)

A **Blake jaw crusher** sits at the head of a quarry or cement-plant crushing circuit. Imagine two heavy steel plates forming a vertical V-shaped chute: one jaw is bolted stationary to the frame, while the swing jaw hangs from a pivot pin at the top and is driven back and forth at the bottom by an eccentric shaft, pitman rod, and toggle plates. As rock falls into the wide top opening (**gape**), each inward squeeze cracks lumps by compression; when the swing jaw retracts, smaller fragments drop downward until they pass out of the narrow bottom **set** (closed-side setting, CSS, or open-side setting, OSS). The cast-iron **toggle plate** is a mechanical fuse that buckles if uncrushable tramp iron jams between the jaws, protecting the main frame and eccentric shaft *(standard unit-operations theory)*.

> [!info] Reduction ratio
> **Reduction ratio** is the ratio of feed size to product size for a comminution stage, commonly taken as $R_r = F_{80}/P_{80}$ (80% passing sizes) or the ratio of crusher gape to discharge setting *(standard unit-operations theory)*.
>
> Primary jaw and gyratory crushers achieve $R_r \approx 4\text{ to }8$; secondary cone crushers achieve $4\text{ to }6$; hammer/impact crushers can reach $10\text{ to }40$ on softer, non-abrasive rock *(standard unit-operations theory)*.

A **gyratory crusher** works like a continuous circular jaw crusher: a central conical head mounted on a vertical shaft wobbles eccentrically inside a flared stationary bowl and crushes rock continuously around the full $360^\circ$ annulus without idle return strokes. Because it discharges continuously around the perimeter, a gyratory crusher handles much higher tonnage than a jaw crusher of the same gape. A **cone crusher** (secondary or tertiary stage) uses a flatter, wider mantle supported from below rather than suspended from a top spider, with a tight parallel throat at the exit so product size stays uniform and free of oversize slabs *(standard unit-operations theory)*.

![[ipe-unitops-01-crushers-ball-mill.png|640]]
*Fig. 1. Primary Blake jaw crusher (A), secondary/tertiary cone crusher (B), and tumbling ball mill showing cascading and cataracting zones (C).*

For friable materials such as coal, gypsum, or clay, plants use **roll crushers** (one or two toothed/smooth counter-rotating rolls that nip and split lumps with low fines generation) or **impact/hammer crushers** (high-speed rotors throwing rock against breaker plates or swinging hammers). Impact machines produce cubical particles with high reduction ratios, but hard abrasive silica ores wear their hammers rapidly, restricting impact crushers to limestone, coal, and soft minerals *(standard unit-operations theory)*.

| Crusher type | Primary breakage mode | Typical feed / product | Best suited for | Key engineering feature |
|---|---|---|---|---|
| **Blake jaw** | Compression | $300\text{--}1500\text{ mm} \to 50\text{--}250\text{ mm}$ | Hard, blocky primary rock | Top pivot gives fixed gape; toggle plate acts as safety fuse |
| **Gyratory** | Continuous compression | $300\text{--}1500\text{ mm} \to 50\text{--}250\text{ mm}$ | High-tonnage primary ore | Crushes around $360^\circ$ continuously; higher capacity than jaw |
| **Cone** | Compression + attrition | $50\text{--}250\text{ mm} \to 6\text{--}50\text{ mm}$ | Secondary/tertiary hard rock | Parallel throat gives tight top-size control; hydraulic tramp release |
| **Roll (single/double)** | Compression + shear | $25\text{--}300\text{ mm} \to 3\text{--}50\text{ mm}$ | Friable coal, phosphate, salts | Produces narrow size spread with minimal ultra-fines |
| **Impact / Hammer** | High-speed impact | $50\text{--}400\text{ mm} \to 3\text{--}25\text{ mm}$ | Low-abrasion limestone, coal | High reduction ratio ($10\text{--}40$); rapid hammer wear on silica |

### 1.2 Grinding and pulverizing mills

To turn $10\text{ mm}$ crusher product into $45\text{--}150\ \mu\text{m}$ cement raw meal, pulverized coal, or ore pulp, plants use **grinding mills**. A **tumbling ball mill** is a horizontal steel cylinder lined with abrasion-resistant plates and filled to $30\%\text{--}45\%$ of its internal volume with forged steel or ceramic balls. As the shell turns, lifters carry the ball charge up the rising wall until gravity overcomes friction and centrifugal force: balls near the top **cataract** (fly in parabolic arcs and smash particles by impact), while balls lower in the charge **cascade** (roll down over each other and grind by shear and attrition) *(standard unit-operations theory)*.

If the shell turns too fast, centrifugal force equals gravity at the top of the arc and pins the outer ball layer against the liner. That threshold is the **critical speed** $N_c$. Setting $m \omega_c^2 (R - r) = m g$ where $R = D/2$ is the inner shell radius and $r = d/2$ is the ball radius gives:

$$N_c = \frac{1}{2\pi}\sqrt{\frac{g}{R - r}} = \frac{60}{2\pi}\sqrt{\frac{2g}{D - d}} \approx \frac{42.3}{\sqrt{D - d}}\ \text{rpm}$$

where $D$ is the inside mill diameter ($\text{m}$), $d$ is the ball diameter ($\text{m}$), and $g = 9.81\text{ m/s}^2$. When $d \ll D$, this simplifies to $N_c \approx 42.3/\sqrt{D}$. Real ball mills operate at **$65\%$ to $80\%$ of $N_c$** so balls drop onto the toe of the charge rather than centrifuging *(standard unit-operations theory)*.

Other industrial grinding mills serve specialized duties:

- **Rod mills:** Use long steel rods instead of balls; rods make line contact that selectively crushes coarse particles first and limits overgrinding into slimes.
- **Hammer mills:** High-speed swinging hammers impact brittle feed against a bottom discharge grate; common for biomass, grain, and boiler coal preparation.
- **Attrition (disc / stirred) mills:** Shear slurry or soft solids between rotating and stationary grooved discs or high-speed stirred media for ultra-fine ($< 10\ \mu\text{m}$) grinding.
- **Vertical roller mills (VRM):** Heavy hydraulic rollers press down onto a rotating horizontal grinding table while upward hot gas sweeps fine powder into an integral dynamic classifier. VRMs dry and grind cement raw meal or coal simultaneously with roughly $25\%\text{--}35\%$ lower specific power than ball mills *(standard unit-operations theory)*.

### 1.3 Comminution energy laws (Rittinger, Kick, Bond)

Breaking rock creates new surface area and deforms elastic volume, and both require shaft work. Walker and Lewis expressed the differential specific energy $dE$ (energy per unit mass) to reduce particle size $dL$ by an empirical power law:

$$\frac{dE}{dL} = -K\,L^{-n}$$

Three classical laws come from choosing the exponent $n$ *(standard unit-operations theory)*:

1. **Kick's law ($n = 1$, coarse crushing):** Energy is proportional to the volume deformed for a given reduction ratio, independent of initial size:
   $$E = K_K \ln\left(\frac{F}{P}\right)$$
2. **Rittinger's law ($n = 2$, fine grinding):** Energy is proportional to the new surface area created ($1/P - 1/F$):
   $$E = K_R \left(\frac{1}{P} - \frac{1}{F}\right)$$
3. **Bond's law ($n = 1.5$, intermediate/general comminution):** Energy depends on the square root of surface-to-volume ratio ($1/\sqrt{L}$), using the **80% passing sizes** $F$ (feed) and $P$ (product) in micrometers ($\mu\text{m}$) and the **Bond Work Index** $W_i$ ($\text{kWh/metric ton}$, defined as the energy to grind from infinite size to $80\%$ passing $100\ \mu\text{m}$):
   $$E = 10\,W_i\left(\frac{1}{\sqrt{P}} - \frac{1}{\sqrt{F}}\right) \quad (\text{kWh/t, with } F, P \text{ in }\mu\text{m})$$
   Multiplying specific energy $E$ by mass feed rate $\dot{m}$ ($\text{t/h}$) gives shaft power directly in $\text{kW}$:
   $$P_{\text{cr}} = 10\,\dot{m}\,W_i\left(\frac{1}{\sqrt{P}} - \frac{1}{\sqrt{F}}\right)$$
   If $F$ and $P$ are entered in **millimeters** instead of micrometers, the constant becomes $10/\sqrt{1000} = 0.3162$:
   $$P_{\text{cr}} = 0.3162\,\dot{m}\,W_i\left(\frac{1}{\sqrt{P_{\text{mm}}}} - \frac{1}{\sqrt{F_{\text{mm}}}}\right)$$

> [!warning] Unit convention on Bond Work Index
> North American mining references sometimes list $W_i$ in $\text{kWh/short ton}$ ($2000\text{ lb} = 0.9072\text{ t}$), whereas SI plant calculations use $\text{kWh/metric ton}$ ($1000\text{ kg}$). Multiply $\text{kWh/short ton}$ by $1.1023$ to convert to $\text{kWh/metric ton}$ before using $\dot{m}$ in metric tons per hour *(standard unit-operations theory)*.

### 1.4 Screening and classification

Size separation returns oversize material back to the crusher or mill (closed-circuit grinding) so power is not wasted re-grinding finished fines. **Screening** sorts dry or coarse particles by geometric aperture, while **classification** sorts fine particles by terminal settling or aerodynamic drag velocity in fluid *(standard unit-operations theory)*.

- **Grizzlies:** Heavy parallel steel bars inclined ahead of primary crushers to scalp out fines before crushing.
- **Vibrating screens:** Eccentric-driven inclined woven-wire or perforated decks that stratify bed material and pass undersize through square openings. Screen **mesh number** equals the number of openings per linear inch (larger mesh number means finer aperture, e.g., $200\text{ mesh} \approx 75\ \mu\text{m}$).
- **Trommels:** Slowly rotating inclined cylindrical screens used for wet washing or coarse municipal/aggregate sorting; they resist blinding better than flat screens on damp sticky feed.
- **Air classifiers:** Spinning rotor cages or vane classifiers inside a rising gas stream where centrifugal throw rejects coarse particles back to the mill while drag sweeps fines to the product collector.
- **Hydrocyclones and wet classifiers:** Feed slurry enters a cone tangentially; centrifugal acceleration drives coarse, dense sand out the bottom apex (**underflow**), while fine particles leave with most of the water out the top vortex finder (**overflow**). A wet mechanical classifier that settles solids out of a carrier liquid to concentrate them is also called a **dewaterer** *(board definition)* *(standard unit-operations theory)*.

If $F$, $D$, and $B$ are the mass flow rates of feed, overflow (fines/undersize), and underflow (coarse/oversize), with $x_F$, $x_D$, and $x_B$ the mass fractions of the desired fine (or coarse) cut, the **screen effectiveness** $E$ is the product of recovery of undersize to overflow and recovery of oversize to underflow:

$$E = \frac{D\,x_D}{F\,x_F} \cdot \frac{B\,(1 - x_B)}{F\,(1 - x_F)}$$

> [!example] Worked Example 1. Bond crushing power and ball mill speed (standard textbook calculation)
> A cement plant crushes $25\text{ t/h}$ of limestone ($W_i = 12.74\text{ kWh/t}$) from an $80\%$ passing feed size of $75\text{ mm}$ to an $80\%$ passing product size of $12\text{ mm}$. Downstream, a tumbling ball mill of inside diameter $D = 2.4\text{ m}$ uses $100\text{ mm}$ ($0.10\text{ m}$) grinding balls. Find (a) the theoretical Bond crushing power in $\text{kW}$, and (b) the critical speed $N_c$ and operating speed at $75\%$ of $N_c$ in $\text{rpm}$. *(McCabe, Smith & Harriott; Perry's Handbook)*
>
> **Basis.** $1\text{ t} = 1000\text{ kg}$; $F = 75{,}000\ \mu\text{m}$, $P = 12{,}000\ \mu\text{m}$; $g = 9.81\text{ m/s}^2$.
>
> **1. Bond crushing power**
>
> $$P_{\text{cr}} = 10\,\dot{m}\,W_i\left(\frac{1}{\sqrt{P}} - \frac{1}{\sqrt{F}}\right)$$
>
> $$P_{\text{cr}} = 10\,(25\text{ t/h})(12.74\text{ kWh/t})\left(\frac{1}{\sqrt{12{,}000\ \mu\text{m}}} - \frac{1}{\sqrt{75{,}000\ \mu\text{m}}}\right)$$
>
> $$P_{\text{cr}} = 3185\,(0.0091287 - 0.0036515) = 17.45\text{ kW}$$
>
> **2. Ball mill critical speed and operating speed**
>
> $$N_c = \frac{60}{2\pi}\sqrt{\frac{2g}{D - d}}$$
>
> $$N_c = \frac{60}{2\pi}\sqrt{\frac{2(9.81\text{ m/s}^2)}{2.4\text{ m} - 0.10\text{ m}}} = 9.5493\sqrt{8.5304} = 27.89\text{ rpm}$$
>
> $$N_{\text{op}} = 0.75\,N_c = 0.75(27.89\text{ rpm}) = 20.92\text{ rpm}$$
>
> > [!success] Answer
> > **(a)** $P_{\text{cr}} = 17.45\text{ kW}$; **(b)** $N_c = 27.89\text{ rpm}$, $N_{\text{op}} = 20.92\text{ rpm}$.

---

## 2. Mechanical and phase separation

Once solids are ground, burned, or suspended in gas or liquid, the plant must recover product powders, remove fly ash before the stack, thicken slurries, or knock mist droplets out of vapor streams. Every mechanical separator exploits a physical difference between phases: **inertia/centrifugal force**, **gravity settling**, **electrostatic charge**, or **physical pore/mesh sieving** *(standard unit-operations theory)*.

> [!tip] Quick fact
> - **Gravity settling chambers** remove only coarse dust ($> 40\text{--}50\ \mu\text{m}$); **cyclones** typically cut down to $5\text{--}15\ \mu\text{m}$; **baghouses** and **ESPs** exceed **$99\%$ collection efficiency** even on submicron ($< 1\ \mu\text{m}$) fume and fly ash *(standard unit-operations theory)*.
> - **Baghouses** suffer high pressure drop ($1\text{--}2.5\text{ kPa}$) and fabric temperature limits ($\le 260^\circ\text{C}$), whereas **ESPs** run at very low pressure drop ($0.1\text{--}0.5\text{ kPa}$) and handle hot flue gas up to $400^\circ\text{C}$ *(standard unit-operations theory)*.
> - **Thickeners** maximize **underflow solids concentration**; **clarifiers** maximize **overflow liquid clarity**, though both share the same circular raked-tank geometry *(standard unit-operations theory)*.

### 2.1 Solid-gas separation

Flue gas from boilers, kilns, and dryers carries suspended particulates that damage induced-draft fans and violate clean-air limits (such as Philippine RA 8749). Five collector families cover the particle-size spectrum *(standard unit-operations theory)*:

1. **Gravity settling chambers:** A wide horizontal box slows gas velocity below $1\text{--}3\text{ m/s}$ so coarse grit settles under gravity onto hoppers. Simple and low pressure drop, but useless for particles below $\sim 40\ \mu\text{m}$.
2. **Reverse-flow cyclones:** Dust-laden gas enters tangentially near the top of a cylinder and spirals downward along the conical wall before reversing up through a central **vortex finder** pipe. Because centrifugal acceleration $V_t^2/r$ is tens to hundreds of times $g$, particles above the **Lapple $50\%$ cut diameter** $d_{50}$ (the size collected at $50\%$ efficiency) migrate to the wall and slide into the sealed dust hopper:
   $$d_{50} = \sqrt{\frac{9\,\mu_g\,W}{2\,\pi\,N_e\,V_i\,(\rho_p - \rho_g)}}$$
   where $\mu_g$ is gas viscosity ($\text{Pa}\cdot\text{s}$), $W$ is inlet duct width ($\text{m}$), $N_e$ is the effective number of outer vortex turns (typically $4\text{ to }6$), $V_i$ is inlet gas velocity ($\text{m/s}$), and $\rho_p, \rho_g$ are particle and gas densities ($\text{kg/m}^3$). Tightening $W$ (smaller cyclone diameter, or banks of small **multiclones**) reduces $d_{50}$ at the expense of higher pressure drop ($0.5\text{--}2.0\text{ kPa}$).
3. **Baghouse (fabric) filters:** Hundreds of cylindrical woven or felted fabric bags hang from a **tube sheet** inside an insulated housing. Dirty gas flows through the cloth, building a porous **dust cake** that actually does most of the submicron filtration ($> 99\%$ efficiency down to $0.1\ \mu\text{m}$). As pressure drop rises, **pulse-jet** bursts of compressed air (or reverse-air/shaker cycles) flex the bags and drop the cake into the hopper. Sized by the **air-to-cloth ratio** (superficial filtration velocity, typically $0.5\text{--}1.5\text{ m/min}$ for pulse-jet units).
4. **Electrostatic precipitators (ESPs):** High-voltage DC corona wires ($-30\text{ to }-75\text{ kV}$) hung between grounded steel collecting plates ionize the gas and negatively charge passing fly ash. Electrostatic force pulls the dust onto the plates, which are periodically struck by mechanical **rappers** so sheets of ash fall into hoppers. ESPs handle huge boiler gas flows with negligible fan power loss ($\Delta P \approx 0.1\text{--}0.5\text{ kPa}$), provided dust electrical resistivity stays in the normal operating window.
5. **Wet scrubbers (venturi, spray tower, packed bed):** Water droplets collide with dust at high relative velocity (in a venturi throat, gas accelerates to $60\text{--}120\text{ m/s}$ and atomizes injected water) while also absorbing soluble acid gases ($\text{SO}_2$, $\text{HCl}$). High collection efficiency for sticky or explosive dusts, at the cost of high fan pressure drop ($2\text{--}15\text{ kPa}$ for venturi scrubbers) and wastewater sludge treatment.

![[ipe-unitops-02-gas-solid-collectors.png|640]]
*Fig. 2. Solid-gas collectors: reverse-flow cyclone (A), pulse-jet fabric baghouse (B), and plate-wire electrostatic precipitator (C).*

### 2.2 Solid-liquid separation

Separating crystals, ore tailings, or sludge from liquid relies on gravity settling, pressure/vacuum filtration through porous cloth, or centrifugal acceleration.

> [!info] Terminal settling velocity (Stokes' law)
> For a small rigid sphere settling slowly through a stagnant Newtonian fluid in the laminar creeping-flow regime ($Re_p = \rho v_t d_p / \mu < 1$), drag $3\pi\mu d_p v_t$ balances net buoyant weight $\frac{\pi}{6}d_p^3(\rho_p - \rho)g$:
>
> $$v_t = \frac{g\,(\rho_p - \rho)\,d_p^2}{18\,\mu}$$
>
> Units: $v_t$ in $\text{m/s}$, $d_p$ in $\text{m}$, $\rho_p, \rho$ in $\text{kg/m}^3$, $\mu$ in $\text{Pa}\cdot\text{s}$. *(standard unit-operations theory)*

A **continuous gravity thickener (or clarifier)** is a wide, shallow circular tank with a central **feedwell** that dissipates inlet turbulence, a peripheral overflow weir/launder for clear liquid, and slowly rotating bottom **rake arms** that push settled sludge toward a central underflow cone. Overflow rate $Q / A_{\text{tank}}$ must stay below the settling velocity of the slowest particles to prevent solids carryover *(standard unit-operations theory)*.

When gravity settling leaves too much water in the sludge, mechanical **filtration** or **centrifugation** takes over:

- **Plate-and-frame filter press (batch, high pressure):** Alternating recessed plates and hollow frames dressed with filter cloth are clamped hydraulically. Slurry is pumped in at $5\text{--}15\text{ bar}$ until the chambers fill with firm, low-moisture cake, then the press is opened to drop the cakes. Ideal for slow-filtering compressible sludges or high-value solids.
- **Rotary vacuum drum filter (continuous):** A horizontal perforated drum wrapped in filter cloth rotates slowly ($0.1\text{--}2\text{ rpm}$) with its lower arc submerged in an agitated slurry trough. An internal **rotary vacuum valve** routes each radial sector sequentially through four zones: (1) **cake formation** under vacuum while submerged, (2) **cake washing** by overhead water sprays, (3) **dewatering** as air is pulled through the emerging cake, and (4) **discharge** by low-pressure air blowback and a **scraper knife** *(standard unit-operations theory)*.
- **Basket and decanter centrifuges:** Spinning a perforated basket (batch/peeler) or solid-bowl scroll conveyor (continuous decanter) multiplies gravity by the **relative centrifugal force (G-force)**:
  $$RCF = \frac{\omega^2 r}{g} = \frac{(2\pi N / 60)^2 r}{9.81} \approx 1.118 \times 10^{-3}\,r\,N^2\quad (\text{with } r \text{ in m, } N \text{ in rpm})$$
  Continuous **decanter centrifuges** use a differential-speed helical scroll inside a solid conical-cylindrical bowl to convey dewatered sludge out the narrow beach end while clarified centrate overflows at the wide end *(standard unit-operations theory)*.

![[ipe-unitops-03-filter-thickener.png|620]]
*Fig. 3. Solid-liquid separation: continuous gravity thickener with center feedwell and rakes (A), and rotary vacuum drum filter showing its four operating zones (B).*

### 2.3 Liquid-liquid and vapor-liquid separation

Immiscible liquids (oil and water) and two-phase vapor-liquid streams (steam-water flash drums, compressor suction scrubbers) separate by density difference aided by coalescence or impingement *(standard unit-operations theory)*:

- **Gravity coalescers and API oil-water separators:** Baffled rectangular channels or oleophilic mesh/plate packs cause fine oil droplets to coalesce into larger drops whose Stokes rise velocity increases as $d_p^2$ so oil floats to a surface skimmer.
- **Flash drums and knockout pots:** Vertical or horizontal pressure vessels where gas velocity drops enough for entrained liquid droplets to fall out before reaching the outlet nozzle. The maximum allowable superficial vapor velocity is given by the **Souders-Brown equation**:
  $$v_{\max} = K_{\text{SB}}\sqrt{\frac{\rho_L - \rho_V}{\rho_V}}$$
  where $\rho_L, \rho_V$ are liquid and vapor densities ($\text{kg/m}^3$) and $K_{\text{SB}}$ is an empirical drum factor (typically $0.06\text{--}0.11\text{ m/s}$ for vertical drums, higher with a mist eliminator).
- **Wire-mesh demisters (mist eliminators):** Knitted stainless-steel or polypropylene pads placed across the top of a flash drum, evaporator, or scrubber. Vapor zigzags through fine wires while dense mist droplets cannot turn sharply, impinge on the wires, coalesce, and drain back down.

> [!example] Worked Example 2. Cyclone cut diameter and Stokes settling velocity (standard textbook calculation)
> A Stairmand high-efficiency cyclone of body diameter $D_c = 0.80\text{ m}$ (inlet width $W = D_c/4 = 0.20\text{ m}$, effective turns $N_e = 5$) treats flue gas at $150^\circ\text{C}$ ($\mu_g = 2.38 \times 10^{-5}\text{ Pa}\cdot\text{s}$, $\rho_g = 0.835\text{ kg/m}^3$) entering at $V_i = 18\text{ m/s}$. Fly-ash particle density is $\rho_p = 2400\text{ kg/m}^3$. Find (a) the Lapple $50\%$ cut diameter $d_{50}$ in $\mu\text{m}$, and (b) the Stokes terminal settling velocity in still gas for a $25\ \mu\text{m}$ particle, and verify that $Re_p < 1$. *(Perry's Chemical Engineers' Handbook; McCabe, Smith & Harriott)*
>
> **Basis.** $\rho_p - \rho_g = 2400 - 0.835 = 2399.165\text{ kg/m}^3$; $d_p = 25 \times 10^{-6}\text{ m}$.
>
> **1. Cyclone $50\%$ cut diameter**
>
> $$d_{50} = \sqrt{\frac{9\,\mu_g\,W}{2\,\pi\,N_e\,V_i\,(\rho_p - \rho_g)}}$$
>
> $$d_{50} = \sqrt{\frac{9\,(2.38 \times 10^{-5}\text{ Pa}\cdot\text{s})(0.20\text{ m})}{2\pi\,(5)(18\text{ m/s})(2399.165\text{ kg/m}^3)}}$$
>
> $$d_{50} = \sqrt{\frac{4.284 \times 10^{-5}}{1.3567 \times 10^6}} = 5.62 \times 10^{-6}\text{ m} = 5.62\ \mu\text{m}$$
>
> **2. Stokes terminal settling velocity and Reynolds check**
>
> $$v_t = \frac{g\,(\rho_p - \rho_g)\,d_p^2}{18\,\mu_g}$$
>
> $$v_t = \frac{(9.81\text{ m/s}^2)(2399.165\text{ kg/m}^3)(25 \times 10^{-6}\text{ m})^2}{18\,(2.38 \times 10^{-5}\text{ Pa}\cdot\text{s})} = 0.0343\text{ m/s}$$
>
> $$Re_p = \frac{\rho_g\,v_t\,d_p}{\mu_g} = \frac{(0.835\text{ kg/m}^3)(0.0343\text{ m/s})(25 \times 10^{-6}\text{ m})}{2.38 \times 10^{-5}\text{ Pa}\cdot\text{s}} = 0.0301 < 1\ (\text{Stokes regime valid})$$
>
> > [!success] Answer
> > **(a)** $d_{50} = 5.62\ \mu\text{m}$; **(b)** $v_t = 0.0343\text{ m/s}$ ($Re_p = 0.0301 < 1$).

---

## 3. Mixing, agitation, and blending

Reactors, slurry tanks, and dry powder lines require controlled motion to eliminate concentration and temperature gradients. In liquid tanks, spinning an impeller without **baffles** simply spins the whole fluid batch in solid-body rotation and pulls a deep central vortex that sucks air down to the blades without top-to-bottom mixing.

> [!tip] Quick fact
> - Installing **four vertical wall baffles** (width $J = T/12$ to $T/10$) converts swirling tangential flow into vigorous **axial and radial circulation** and eliminates the central vortex *(standard unit-operations theory)*.
> - **Axial-flow impellers** (marine propellers, pitched-blade turbines) maximize bulk pumping at low shear; **radial-flow impellers** (6-blade Rushton flat-blade turbine) maximize fluid shear for gas dispersion and emulsions *(standard unit-operations theory)*.
> - In fully **turbulent baffled agitation** ($Re_i > 10^4$), the **power number** $N_P$ becomes constant, so shaft power scales as $P \propto \rho N^3 D_a^5$ *(standard unit-operations theory)*.

### 3.1 Liquid agitation and impeller power

A standard baffled mixing vessel has tank diameter $T$, liquid depth $H \approx T$, impeller diameter $D_a \approx T/3$ (for turbines/propellers), and four vertical wall baffles of width $J = T/12$ mounted perpendicular to the shell *(standard unit-operations theory)*.

- **Marine propellers ($N_P \approx 0.35$):** Three pitched blades operating at $400\text{--}1750\text{ rpm}$ pump fluid axially downward and back up the baffled walls; suited to low-viscosity blending ($< 2\text{ Pa}\cdot\text{s}$).
- **Pitched-blade turbines ($N_P \approx 1.3\text{--}1.5$, 4 or 6 blades at $45^\circ$):** Combine axial pumping with moderate shear for solid suspension and heat transfer.
- **Flat-blade Rushton turbine ($N_P \approx 5.0$, 6 vertical blades on a disc):** Throws liquid radially outward against the baffles to form upper and lower recirculation loops; high shear breaks gas bubbles or immiscible droplets.
- **Paddles, anchors, and helical ribbons:** Large-diameter slow impellers ($D_a/T \approx 0.6\text{--}0.95$) that sweep close to the vessel wall to scrape viscous pastes, polymers, or food slurries ($> 10\text{ Pa}\cdot\text{s}$) where small high-speed turbines would spin inside a stagnant cavern.

![[ipe-unitops-04-mixing-impellers.png|640]]
*Fig. 4. Liquid agitation and solid blending: baffled axial-flow propeller (A), radial-flow Rushton turbine (B), and ribbon and V-shell solid blenders (C).*

Dimensional analysis groups agitator hydrodynamics into the **impeller Reynolds number** $Re_i$ and the **power number** $N_P$:

$$Re_i = \frac{\rho\,N\,D_a^2}{\mu}, \qquad N_P = \frac{P}{\rho\,N^3\,D_a^5}$$

where $\rho$ is liquid density ($\text{kg/m}^3$), $N$ is impeller speed in **rev/s** (not rpm), $D_a$ is impeller diameter ($\text{m}$), $\mu$ is dynamic viscosity ($\text{Pa}\cdot\text{s}$), and $P$ is shaft power ($\text{W}$). At low $Re_i < 10$ (laminar), $N_P \propto 1/Re_i$ so $P \propto \mu N^2 D_a^3$. At high $Re_i > 10^4$ in a baffled tank (turbulent), $N_P$ levels off to a fixed constant per impeller geometry, giving:

$$P = N_P\,\rho\,N^3\,D_a^5$$

### 3.2 Solid-solid blending and inline static mixers

Dry powders cannot circulate by fluid turbulence, so blenders rely on **convective transport** (moving bulk pockets of powder) and **diffusive tumbling** (cascading individual grains across a sheared surface) *(standard unit-operations theory)*:

- **Ribbon blenders:** A U-shaped horizontal trough housing counter-pitched outer and inner helical steel ribbons on a central shaft. The outer ribbon conveys solids toward one end while the inner ribbon returns them to give fast convective mixing for cohesive or sticky powders and pastes.
- **V-blenders and double-cone tumblers:** Rotating twin shells or cones without internal blades repeatedly split and recombine the falling powder bed. Gentle low-shear action prevents crushing fragile granules, though free-flowing powders of mismatched size or density can segregate if over-blended.
- **Pug mills (kneaders):** Twin counter-rotating horizontal shafts fitted with angled paddles knead and convey stiff clay, wet ash, or filter cake for brickmaking and dust conditioning.
- **Inline and static mixers:** Fixed helical baffles welded inside a pipe section split, twist, and recombine flowing liquid or gas streams continuously using only pump head ($\Delta P$) with no moving parts or shaft seals.

> [!example] Worked Example 3. Agitator Reynolds number and shaft power (standard textbook calculation)
> A baffled cylindrical tank of diameter $T = 1.8\text{ m}$ holds water ($\rho = 1000\text{ kg/m}^3$, $\mu = 0.001\text{ Pa}\cdot\text{s}$) agitated by a 6-blade Rushton flat-blade turbine of diameter $D_a = 0.60\text{ m}$ at $N = 120\text{ rpm}$. Given turbulent $N_P = 5.0$, verify the flow regime and calculate the shaft power in $\text{kW}$. *(McCabe, Smith & Harriott)*
>
> **Basis.** $N = 120\text{ rpm} / 60 = 2.0\text{ rev/s}$; fully baffled tank ($J = T/12$).
>
> **1. Impeller Reynolds number**
>
> $$Re_i = \frac{\rho\,N\,D_a^2}{\mu} = \frac{(1000\text{ kg/m}^3)(2.0\text{ s}^{-1})(0.60\text{ m})^2}{0.001\text{ Pa}\cdot\text{s}} = 7.20 \times 10^5$$
>
> Since $Re_i = 7.20 \times 10^5 > 10^4$, the flow is fully turbulent and $N_P = 5.0$ holds.
>
> **2. Shaft power**
>
> $$P = N_P\,\rho\,N^3\,D_a^5 = (5.0)(1000\text{ kg/m}^3)(2.0\text{ s}^{-1})^3(0.60\text{ m})^5$$
>
> $$P = 5.0(1000)(8.0)(0.07776) = 3110.4\text{ W} = 3.11\text{ kW}$$
>
> > [!success] Answer
> > $Re_i = 7.20 \times 10^5$ (turbulent); $P = 3.11\text{ kW}$.

---

## 4. Thermal and mass transfer equipment

Drying, evaporation, distillation, and calcination consume the largest share of process steam and fuel in an industrial plant. Physically, they all move heat into a wet feed or liquid mixture to drive off volatile vapor, then manage the exiting vapor so energy is recovered wherever possible.

### 4.1 Industrial dryers: classification and moisture basis

> [!info] Dryer
> **Drying** is the removal of relatively small amounts of water or other liquid from a solid material by vaporization into a gas stream or under vacuum *(Capote & Mandawe, p. VI-8)*.

Dryers divide by operating schedule into **continuous** and **batch** dryers *(Capote & Mandawe, p. VI-8)*,[^batch-typo] and by heat-transfer contact into **direct-heat** dryers (hot gas directly touches the wet solid and carries the vapor away) and **indirect-heat** dryers (heat transfers through a metal wall, steam coil, or jacket so combustion gases never contaminate the product) *(board definition; standard unit-operations theory)*.

Capote and Mandawe classify six classic industrial dryers *(p. VI-8)*, supplemented by five common continuous/specialty designs in modern plants *(standard unit-operations theory)*:

| Dryer type | How it works physically | Typical industrial products | Source note |
|---|---|---|---|
| **Rotary dryer** | Slightly tilted rotating cylinder fitted with internal lifting flights showers solids through hot gas | Copra, sand, wood chips, fertilizer | *(Capote & Mandawe, p. VI-8)* |
| **Tower dryer** | Vertical shaft; wet feed drops from top over baffles against rising hot air | Palay (rough rice), wheat, grains | *(Capote & Mandawe, p. VI-8)* |
| **Hearth dryer** | Material rests on a stationary perforated floor while hot gases pass through | Copra, coal, enamel wares | *(Capote & Mandawe, p. VI-8)* |
| **Centrifugal dryer** | High-speed rotating basket spins free liquid off solids by centrifugal force | Fertilizer, salt, crystalline sugar | *(Capote & Mandawe, p. VI-8)* |
| **Tray dryer** | Shallow trays holding material inside a heated compartment or moving tunnel conveyor | Ipil-ipil leaves, grains, pharmaceuticals | *(Capote & Mandawe, p. VI-8)* |
| **Infrared ray dryer** | Infrared lamps radiate heat directly onto surface coatings | Painted articles such as car bodies | *(Capote & Mandawe, p. VI-8)* |
| **Spray dryer** | Atomizer sprays pumpable slurry into a hot air chamber; rapid flash drying | Milk powder, instant coffee, detergents | *(standard theory)* |
| **Fluidized-bed dryer** | Upward hot air suspends granular bed like a boiling liquid; high heat/mass transfer | Pharmaceuticals, polymers, coal fines | *(standard theory)* |
| **Flash (pneumatic) dryer** | Wet powder is entrained in high-velocity hot gas duct for $1\text{--}3\text{ s}$ residence | Starch, gypsum, sawdust | *(standard theory)* |
| **Belt / Conveyor dryer** | Perforated moving apron carries wet mat through zoned hot-air plenums | Vegetables, briquettes, pellets | *(standard theory)* |
| **Freeze dryer (lyophilizer)** | Frozen solid is held under deep vacuum so ice sublimes without melting | Vaccines, biologics, specialty foods | *(standard theory)* |

> [!tip] Quick fact
> - A **rotary dryer** is the most widely used industrial solids dryer: a slightly tilted rotating drum fitted with **lifting flights** that cascade wet feed through hot gases *(Capote & Mandawe, p. VI-8)*.
> - **Bone-dry weight ($B_{dw}$)** stays strictly constant from wet feed to dried product because only water evaporates *(Capote & Mandawe, pp. VI-9 to VI-10)*.
> - Always verify whether a given percentage is **wet-basis moisture content** or **dry-basis regain** before writing the solids balance *(Capote & Mandawe, p. VI-9)*.

Many agricultural and industrial solids (copra, palay, wood, textiles) are **hygroscopic materials**: their equilibrium moisture content varies with ambient air temperature and relative humidity *(Capote & Mandawe, p. VI-9)*. Two moisture definitions appear in board problems, and confusing them changes every answer:

> [!info] Bone-dry weight, regain (dry basis), and moisture content (wet basis)
> **Bone-dry weight ($B_{dw}$)** is the constant mass of pure dry solid remaining after all moisture is removed *(Capote & Mandawe, p. VI-9)*.
>
> **Regain ($R$, or dry-basis moisture $X_d$)** is the mass of moisture divided by the **bone-dry weight**:
> $$X_d = R = \frac{m_{\text{water}}}{B_{dw}}$$
>
> **Moisture content ($X_w$, wet basis)** is the mass of moisture divided by the **gross (total wet) weight** $m_{\text{gross}} = B_{dw} + m_{\text{water}}$:
> $$X_w = \frac{m_{\text{water}}}{m_{\text{gross}}} = \frac{m_{\text{water}}}{B_{dw} + m_{\text{water}}}$$
>
> Conversion formulas between bases:
> $$X_w = \frac{X_d}{1 + X_d}, \qquad X_d = \frac{X_w}{1 - X_w}, \qquad B_{dw} = m_{\text{gross}}(1 - X_w) = \frac{m_{\text{gross}}}{1 + X_d}$$
> *(Capote & Mandawe, p. VI-9)*

### 4.2 Dryer mass and psychrometric energy balance

Figure 5 shows the standard drying layout in Capote and Mandawe *(pp. VI-9 to VI-10)*: fresh ambient air (state $1$) passes through a steam air heater, gains sensible heat at constant humidity ratio ($W_2 = W_1$) to state $2$, then sweeps through the drying chamber to absorb moisture from the wet feed (stream $4 \to 5$) and exhausts as humid air at state $3$.

![[ipe-unitops-05-dryer-mass-balance.png|640]]
*Fig. 5. Continuous direct-heat dryer schematic (A) and psychrometric chart paths showing isothermal, adiabatic, and non-adiabatic drying (B). Redrawn after Capote & Mandawe, p. VI-9.*

Four governing balance equations anchor every dryer calculation *(Capote & Mandawe, p. VI-10)*:

1. **Bone-dry solid conservation:**
   $$B_{dw4} = B_{dw5} \implies \dot{m}_4(1 - X_{w4}) = \dot{m}_5(1 - X_{w5})$$
   (or $\dfrac{\dot{m}_4}{1 + X_{d4}} = \dfrac{\dot{m}_5}{1 + X_{d5}}$ when given on a dry basis).
2. **Moisture mass balance:** Water removed from the solids equals water gained by the **dry air** stream $\dot{m}_a$ ($\text{kg dry air/s}$ or $\text{kg da/h}$):
   $$\dot{m}_w = \dot{m}_4 - \dot{m}_5 = \dot{m}_a\,(W_3 - W_2)$$
   where humidity ratio $W$ ($\text{kg vapor/kg dry air}$) relates to vapor partial pressure $P_v$ and total barometric pressure $P_t$ by:
   $$W = 0.622\,\frac{P_v}{P_t - P_v}, \qquad P_v = \text{RH}\cdot P_{\text{sat}}(t_{db})$$
   and specific volume of moist air per kg of dry air is $v = \dfrac{R_a T}{P_t - P_v}$ with $R_a = 0.287\text{ kJ/(kg}\cdot\text{K)}$ *(Capote & Mandawe, pp. VI-2, VI-30)*.
3. **Heat supplied in the steam air heater:**
   $$\dot{Q}_h = \dot{m}_a\,(h_2 - h_1) \approx \dot{m}_a\,c_{p,m}\,(t_2 - t_1)$$
4. **Thermal efficiency of the dryer:**
   $$\eta_{\text{dryer}} = \frac{\text{Heat absorbed by materials (moisture evaporation + solid heating)}}{\text{Heat supplied in heater}}$$

Notice the three psychrometric drying paths on Fig. 5B *(Capote & Mandawe, p. VI-9)*:
- **Adiabatic dryer ($2 \to 3_{\text{ad}}$):** Ideal insulated chamber where sensible heat given up by hot air equals latent heat of evaporation; air moves up and left along a nearly constant wet-bulb / constant-enthalpy line ($h_3 \approx h_2$).
- **Isothermal dryer ($2 \to 3_{\text{iso}}$):** Internal steam coils inside the drying chamber continuously replace the latent heat of vaporization so air dry-bulb temperature stays constant while $W$ rises vertically.
- **Non-adiabatic dryer ($2 \to 3_{\text{na}}$):** Real chamber with wall heat losses drops faster in dry-bulb temperature than an adiabatic path.

> [!example] Worked Example 4. Copra drying: wet basis vs. dry basis and water removed (Capote & Mandawe Problem 34, p. VI-36; ALCO AC-26, p. 436)
> Copra enters a dryer containing $60\%$ water and $40\%$ solids (wet basis) and leaves with $5\%$ water and $95\%$ solids (wet basis). Find (a) the dry-basis moisture (regain) at inlet and exit, (b) the mass of water removed per pound of wet feed, and (c) the mass of water removed per pound of final dried product. *(Capote & Mandawe, Problem 34, pp. VI-36 to VI-37; ALCO, Air Conditioning No. 26, p. 436)*
>
> **Basis.** $1\text{ lb}$ of wet feed ($\dot{m}_4 = 1\text{ lb}$); wet-basis percentages conserved through $B_{dw}$.
>
> **1. Dry-basis moisture (regain) at inlet and exit**
>
> $$X_{d,\text{in}} = \frac{X_{w,\text{in}}}{1 - X_{w,\text{in}}} = \frac{0.60}{1 - 0.60} = 1.50\text{ lb water/lb dry solid}\ (150\%)$$
>
> $$X_{d,\text{out}} = \frac{X_{w,\text{out}}}{1 - X_{w,\text{out}}} = \frac{0.05}{1 - 0.05} = 0.0526\text{ lb water/lb dry solid}\ (5.26\%)$$
>
> **2. Dried product mass and water removed per lb of wet feed**
>
> $$B_{dw4} = B_{dw5} \implies 0.40\,(1\text{ lb}) = 0.95\,m_5$$
>
> $$m_5 = \frac{0.40}{0.95} = 0.4211\text{ lb dried product per lb wet feed}$$
>
> $$m_{w,\text{per feed}} = 1 - 0.4211 = 0.5789\text{ lb water/lb wet feed}\ (\approx 0.58\text{ lb})$$
>
> **3. Water removed per lb of final dried product**
>
> $$m_{w,\text{per product}} = \frac{m_{w,\text{per feed}}}{m_5} = \frac{0.5789\text{ lb}}{0.4211\text{ lb}} = 1.375\text{ lb water/lb dried product}$$
>
> > [!success] Answer
> > **(a)** $150\%$ inlet, $5.26\%$ exit (dry basis); **(b)** $0.58\text{ lb/lb}$ wet feed; **(c)** $1.375\text{ lb/lb}$ dried product.[^copra-phrasing]

> [!example] Worked Example 5. Isothermal steam-coil dryer fan capacity (Capote & Mandawe Problem 27, ME Board Apr. 1983)
> The temperature of the air in a dryer is maintained constant at $60^\circ\text{C}$ by steam coils within the dryer. Wet product enters at $1000\text{ kg/h}$ with an initial moisture content of $3.0\text{ kg}$ moisture per $\text{kg}$ dry solid (dry basis) and leaves at $0.10\text{ kg}$ moisture per $\text{kg}$ dry solid. Air enters with humidity ratio $W_1 = 0.016\text{ kg/kg da}$ and leaves at $100\%$ RH at $60^\circ\text{C}$. If total pressure is $101.3\text{ kPa}$, determine the forced-draft fan capacity handling entering air in $\text{m}^3\text{/min}$. *(Capote & Mandawe, Problem 27, pp. VI-29 to VI-31; ALCO, Air Conditioning No. 27, p. 437)*
>
> **Basis.** Isothermal operation ($t_1 = t_2 = 60^\circ\text{C} = 333.15\text{ K}$); $P_{\text{sat}}(60^\circ\text{C}) = 19.94\text{ kPa}$ (book steam table; IAPWS-IF97 gives $19.946\text{ kPa}$).
>
> **1. Bone-dry solids and moisture evaporated**
>
> $$B_{dw} = \frac{\dot{m}_4}{1 + X_{d4}} = \frac{1000\text{ kg/h}}{1 + 3.0} = 250\text{ kg dry solid/h}$$
>
> $$\dot{m}_w = B_{dw}\,(X_{d4} - X_{d5}) = (250\text{ kg/h})(3.0 - 0.10) = 725\text{ kg water/h}$$
>
> **2. Entering air vapor pressure and specific volume**
>
> $$W_1 = 0.622\,\frac{P_{v1}}{P_t - P_{v1}} \implies 0.016 = 0.622\,\frac{P_{v1}}{101.3\text{ kPa} - P_{v1}}$$
>
> $$P_{v1} = \frac{0.016(101.3)}{0.622 + 0.016} = 2.540\text{ kPa}$$
>
> $$v_1 = \frac{R_a\,T_1}{P_t - P_{v1}} = \frac{(0.287\text{ kJ/(kg}\cdot\text{K)})(60 + 273.15\text{ K})}{101.3\text{ kPa} - 2.540\text{ kPa}} = 0.9682\text{ m}^3\text{/kg da}$$
>
> **3. Leaving air humidity ratio (saturated at $60^\circ\text{C}$)**
>
> $$P_{v2} = \text{RH}_2\,P_{\text{sat}}(60^\circ\text{C}) = (1.0)(19.94\text{ kPa}) = 19.94\text{ kPa}$$
>
> $$W_2 = 0.622\,\frac{19.94}{101.3 - 19.94} = 0.15244\text{ kg/kg da}$$
>
> **4. Dry-air mass flow and fan volumetric capacity**
>
> $$\dot{m}_a = \frac{\dot{m}_w}{W_2 - W_1} = \frac{725\text{ kg/h}}{0.15244 - 0.016} = 5313.7\text{ kg da/h}$$
>
> $$\dot{V}_1 = \frac{\dot{m}_a\,v_1}{60} = \frac{(5313.7\text{ kg da/h})(0.9682\text{ m}^3\text{/kg da})}{60\text{ min/h}} = 85.74\text{ m}^3\text{/min}$$
>
> > [!success] Answer
> > Fan capacity $= \mathbf{85.74\text{ m}^3\text{/min}}$ (matches choice (a) $85.75\text{ m}^3\text{/min}$ in the book).[^capote-p27]

> [!example] Worked Example 6. Palay dryer with steam air heater (Capote & Mandawe Problem 33, p. VI-36; ALCO AC-29/30, ME Board Oct. 1985)
> A continuous dryer delivers $1000\text{ kg/h}$ of palay at $10\%$ moisture (wet basis) from a wet feed at $15\%$ moisture (wet basis). Ambient air at $32^\circ\text{C}$ dry bulb and $21^\circ\text{C}$ wet bulb ($W_1 = 0.0111\text{ kg/kg da}$, $h_1 = 60.5\text{ kJ/kg da}$) is heated sensibly in a steam heater to $45^\circ\text{C}$ ($h_2 = 74.0\text{ kJ/kg da}$, $v_2 = 0.915\text{ m}^3\text{/kg da}$) and leaves the dryer at $45^\circ\text{C}$ and $80\%$ RH ($W_3 = 0.0515\text{ kg/kg da}$ from the board psychrometric chart). Find (a) the heated air volumetric flow rate entering the dryer in $\text{m}^3\text{/h}$, and (b) the heat supplied by the steam air heater in $\text{kW}$. *(Capote & Mandawe, Problem 33, p. VI-36; ALCO, Air Conditioning Nos. 29-30, pp. 438-440)*
>
> **Basis.** Steady flow; dry solids conserved; chart state values as used in the Philippine board solution.[^palay-chart]
>
> **1. Wet feed flow rate and moisture removed**
>
> $$B_{dw4} = B_{dw5} \implies 0.85\,\dot{m}_4 = 0.90\,(1000\text{ kg/h})$$
>
> $$\dot{m}_4 = \frac{900}{0.85} = 1058.82\text{ kg/h}$$
>
> $$\dot{m}_w = \dot{m}_4 - \dot{m}_5 = 1058.82 - 1000 = 58.82\text{ kg/h}$$
>
> **2. Dry-air mass flow and volumetric flow entering the drying chamber**
>
> $$\dot{m}_a = \frac{\dot{m}_w}{W_3 - W_2} = \frac{58.824\text{ kg/h}}{0.0515 - 0.0111} = 1456.03\text{ kg da/h}$$
>
> $$\dot{V}_2 = \dot{m}_a\,v_2 = (1456.03\text{ kg da/h})(0.915\text{ m}^3\text{/kg da}) = 1332.27\text{ m}^3\text{/h}$$
>
> **3. Heat supplied in the steam air heater**
>
> $$\dot{Q}_h = \frac{\dot{m}_a\,(h_2 - h_1)}{3600} = \frac{(1456.03\text{ kg da/h})(74.0 - 60.5\text{ kJ/kg da})}{3600\text{ s/h}} = 5.46\text{ kW}$$
>
> > [!success] Answer
> > **(a)** $\dot{V}_2 = 1332.3\text{ m}^3\text{/h}$ (book prints $1332.25\text{ m}^3\text{/h}$); **(b)** $\dot{Q}_h = 5.46\text{ kW}$.[^palay-typo]

### 4.3 Evaporators and crystallizers

Whereas a dryer removes small amounts of moisture from a solid, an **evaporator** concentrates a liquid solution by boiling off large quantities of solvent (usually water) using condensing steam inside a tube bundle (**calandria**) to produce a thick liquor *(standard unit-operations theory)*.

- **Single-effect vs. multiple-effect evaporators:** In a single-effect unit, $1\text{ kg}$ of live steam evaporates roughly $0.9\text{--}1.0\text{ kg}$ of water, and the overhead vapor is discarded in a condenser. In a **multiple-effect evaporator** (Fig. 6B), vapor boiled off Effect 1 ($P_1, T_1$) flows into the steam chest of Effect 2, which operates under deeper vacuum ($P_2 < P_1$, so its liquor boils at $T_2 < T_1$). A $N$-effect system reuses latent heat $N$ times and raises **steam economy** $E = \sum V_i / S$ to roughly $0.8\,N\text{--}0.9\,N$ (about $1.7$ for double-effect, $2.5\text{--}2.8$ for triple-effect) *(standard unit-operations theory)*.
- **Feed arrangements:** **Forward feed** pumps dilute feed into Effect 1 and lets vacuum draw liquor forward through cooler effects without inter-effect pumps (best for heat-sensitive juices). **Backward feed** pumps cold dilute feed into the coldest effect and steps backward against pressure toward Effect 1, keeping viscous concentrated syrup hot so heat-transfer coefficients stay high.
- **Evaporator geometries:** **Short-tube calandrias (standard/vacuum pans)** are workhorses in Philippine cane-sugar boiling; **falling-film evaporators** spread thin liquid films down long vertical tubes for minimal residence time (milk, citrus, black liquor); **forced-circulation evaporators** pump slurry rapidly through an external heater to suppress tube scaling and fouling *(standard unit-operations theory)*.
- **Crystallizers:** Cooling, vacuum, or evaporative vessels (draft-tube baffle, Oslo fluidized-bed) that control supersaturation so dissolved solutes precipitate as uniform, filterable crystals rather than fine scale.

Two phenomena reduce effective heat transfer $\dot{Q} = U\,A\,\Delta T$ in evaporators: **boiling-point rise (BPR)** (dissolved salts or sugar raise the solution boiling point above pure water at the same pressure, subtracting directly from the available $\Delta T$ in every effect) and **hydrostatic head** at the bottom of deep tubes *(standard unit-operations theory)*.

![[ipe-unitops-06-distillation-evaporator.png|620]]
*Fig. 6. Continuous fractional distillation column with condenser and reboiler (A), and double-effect forward-feed evaporator reusing vapor $V_1$ (B).*

### 4.4 Mass transfer columns (distillation, absorption, stripping, extraction)

When components differ in volatility or solubility rather than solid/liquid phase, separation takes place inside vertical cylindrical **mass transfer columns** containing either **trays** (sieve, valve, or bubble-cap plates supporting cross-flowing liquid pools) or **packed beds** (random rings/saddles or structured corrugated sheets providing high surface area at low pressure drop) *(standard unit-operations theory)*:

- **Fractional distillation:** Separates miscible liquids by boiling-point difference (relative volatility $\alpha$). Feed enters near the middle; rising vapor meets descending liquid **reflux** ($R = L/D$) in the upper **rectifying section** to enrich light components overhead (**distillate** $D$), while liquid descends through the lower **stripping section** against vapor boilup from the **reboiler** to strip light ends out of the **bottoms** ($B$).
- **Gas absorption and stripping:** In **absorption**, an upward gas stream contacts a downward liquid solvent that selectively dissolves a solute (e.g., amine scrubbing $\text{CO}_2/\text{H}_2\text{S}$, packed water scrubbers for $\text{NH}_3$). **Stripping** reverses the transfer by contacting rich liquid with steam or inert gas to regenerate the solvent.
- **Liquid-liquid extraction:** Uses an immiscible second solvent in mixer-settlers or agitated columns (Karr, Scheibel, packed) when boiling points are too close or thermally fragile for distillation.

Every column has hydraulic operating limits: **flooding** occurs when upward vapor velocity is so high that liquid cannot drain down and backs up the tower; **weeping** occurs on trays when vapor velocity drops so low that liquid leaks straight through tray perforations instead of flowing across the weirs *(standard unit-operations theory)*.

### 4.5 High-temperature equipment (rotary kilns, shaft kilns, furnaces, ovens)

Chemical calcination, clinker sintering, and heat-treating require temperatures from $200^\circ\text{C}$ to $1500^\circ\text{C}$ *(standard unit-operations theory)*:

- **Rotary kilns:** Long, refractory-lined cylinders inclined $2^\circ\text{--}5^\circ$ and rotating at $1\text{--}5\text{ rpm}$. Raw feed travels slowly downhill against countercurrent burner flames ($1450^\circ\text{C}$ burning zone in Portland cement kilns to form clinker nodules from limestone and clay).
- **Vertical shaft kilns:** Packed vertical shafts where coarse limestone or ore descends slowly while fuel gases rise through the void spaces; compact footprint with high thermal efficiency for lime calcination, though limited to lump feed that will not choke gas flow.
- **Industrial furnaces and process ovens:** Refractory-lined radiant/convective chambers heated by gas, oil, or electric elements; **ovens** operate below roughly $500^\circ\text{C}$ (curing, baking, paint drying), while **furnaces** operate above $500^\circ\text{C}$ (reheating steel, glass melting, smelting, incineration).

> [!example] Worked Example 7. Single-effect evaporator mass balance and steam economy (standard textbook calculation)
> A single-effect evaporator concentrates $5000\text{ kg/h}$ of a $10\%$ salt solution (by mass) to $25\%$ solids at $100^\circ\text{C}$ ($h_{fg,\text{vap}} = 2256.4\text{ kJ/kg}$). The feed enters preheated at $100^\circ\text{C}$, and boiling-point rise is negligible. Dry saturated heating steam is supplied at $125^\circ\text{C}$ ($h_{fg,\text{steam}} = 2188.1\text{ kJ/kg}$). Calculate (a) the thick liquor flow rate $L$, (b) the water evaporation rate $V$, (c) the steam consumption $S$ in $\text{kg/h}$, and (d) the steam economy. *(McCabe, Smith & Harriott; Geankoplis)*
>
> **Basis.** Steady state; solute (salt) conserved ($F x_F = L x_L$); feed at boiling point so zero sensible preheat load.
>
> **1. Solute and total mass balance**
>
> $$F\,x_F = L\,x_L \implies (5000\text{ kg/h})(0.10) = L\,(0.25)$$
>
> $$L = \frac{500}{0.25} = 2000\text{ kg/h}$$
>
> $$V = F - L = 5000 - 2000 = 3000\text{ kg/h}$$
>
> **2. Energy balance and steam consumption**
>
> $$S\,h_{fg,\text{steam}} = V\,h_{fg,\text{vap}}$$
>
> $$S = \frac{(3000\text{ kg/h})(2256.4\text{ kJ/kg})}{2188.1\text{ kJ/kg}} = 3093.6\text{ kg/h}$$
>
> **3. Steam economy**
>
> $$E = \frac{V}{S} = \frac{3000\text{ kg/h}}{3093.6\text{ kg/h}} = 0.970\text{ kg vapor/kg steam}$$
>
> > [!success] Answer
> > **(a)** $L = 2000\text{ kg/h}$; **(b)** $V = 3000\text{ kg/h}$; **(c)** $S = 3093.6\text{ kg/h}$; **(d)** Steam economy $= 0.970$.

---

## 5. Bulk material storage and feeding

Between grinding, drying, and packaging, bulk solids wait in silos, bins, and hoppers and discharge onto downstream conveyors at controlled rates. Poor hopper geometry causes arching, ratholing, and erratic feed surges even when downstream machinery is sized properly.

> [!tip] Quick fact
> - In **mass flow**, every solid particle moves during discharge (first-in, first-out), preventing stagnant dead zones; in **funnel flow**, only a central channel drains (first-in, last-out), which causes **ratholing** and **segregation** *(standard unit-operations theory)*.
> - Unlike a liquid tank where hydrostatic head grows linearly as $\rho g h$, **Janssen's law** shows that wall friction carries part of the powder weight in tall silos, so bottom pressure approaches an asymptotic limit *(standard unit-operations theory)*.
> - A **rotary airlock valve** seals pressure differentials (such as under a cyclone or pneumatic line) while metering powder volumetrically *(standard unit-operations theory)*.

### 5.1 Silos, bins, and hoppers

A **silo** (tall, cylindrical) or **bin** (shorter, rectangular or circular) consists of a vertical storage section atop a converging **hopper**. Two flow patterns govern reliability *(standard unit-operations theory)*:

1. **Mass flow:** Achieved by steep hopper walls (small half-angle $\alpha$ from the vertical, low wall friction, and an outlet larger than the critical arching dimension). The entire cross section slides downward together so caking, spoilage, and particle-size segregation do not occur.
2. **Funnel flow:** Occurs in shallow hoppers ($\alpha$ too wide or rough walls). Solids slide through a narrow central pipe directly above the outlet while stagnant material clings to the walls. Cohesive powders form stable **ratholes** (hollow vertical pipes) or **cohesive arches** (domes bridging across the outlet) that block discharge completely.

![[ipe-unitops-07-silo-hopper-feeders.png|640]]
*Fig. 7. Bulk storage and feeding: mass-flow silo (A), funnel-flow silo with dead zones (B), and rotary airlock discharging onto a belt feeder (C).*

### 5.2 Discharge and metering feeders

To convert gravity flow from a hopper into a steady process feed rate, plants mount a feeder directly beneath the bin flange *(standard unit-operations theory)*:

- **Rotary airlock valves (star feeders):** A multi-vaned rotor turning inside a close-clearance cylindrical housing drops pockets of powder while blocking gas leakage between a cyclone/baghouse hopper and ambient air or a pressurized pneumatic conveying line.
- **Belt feeders:** Short, flat or troughed rubber belts running beneath a bin slot and adjustable gate; accurate volumetric metering for granular feeds, often paired with weigh cells for gravimetric control.
- **Apron feeders:** Overlapping heavy cast-steel pans bolted to twin chains; absorb the impact of heavy, abrasive, hot, or sharp primary quarry lumps discharged from dump hoppers onto jaw crushers.
- **Screw (auger) feeders:** Variable-pitch or tapered flights inside a trough draw powder evenly across the full length of a slotted hopper opening without flooding.
- **Vibratory feeders:** Electromagnetic or unbalanced-motor drives vibrate an inclined pan at high frequency and short stroke, hopping dry granular solids forward with low wear and instant electrical flow throttling.

> [!example] Worked Example 8. Silo capacity and discharge time (standard storage calculation)
> A cylindrical grain silo of diameter $D = 6.0\text{ m}$ and straight cylindrical wall height $H = 14.0\text{ m}$ terminates in a $60^\circ$ conical bottom hopper (wall sloped $60^\circ$ from horizontal). Bulk density of the grain is $\rho_b = 750\text{ kg/m}^3$. A rotary airlock and belt feeder discharge the grain at $120\text{ t/h}$. Find (a) the total storage volume and mass capacity in metric tons, and (b) the time required to empty a full silo. *(Standard bulk-handling calculation)*
>
> **Basis.** Cone base radius $R = D/2 = 3.0\text{ m}$; $60^\circ$ slope from horizontal gives cone vertical height $h_c = R \tan 60^\circ$ (neglecting small truncated tip volume).
>
> **1. Cone height and total silo volume**
>
> $$h_c = (3.0\text{ m})\tan 60^\circ = 5.196\text{ m}$$
>
> $$V_{\text{cyl}} = \pi R^2 H = \pi\,(3.0\text{ m})^2(14.0\text{ m}) = 395.84\text{ m}^3$$
>
> $$V_{\text{cone}} = \frac{1}{3}\pi R^2 h_c = \frac{1}{3}\pi\,(3.0\text{ m})^2(5.196\text{ m}) = 48.97\text{ m}^3$$
>
> $$V_{\text{total}} = 395.84 + 48.97 = 444.81\text{ m}^3$$
>
> **2. Mass capacity and emptying time**
>
> $$M = \frac{V_{\text{total}}\,\rho_b}{1000} = \frac{(444.81\text{ m}^3)(750\text{ kg/m}^3)}{1000\text{ kg/t}} = 333.61\text{ t}$$
>
> $$t = \frac{M}{\dot{m}} = \frac{333.61\text{ t}}{120\text{ t/h}} = 2.78\text{ h}$$
>
> > [!success] Answer
> > **(a)** $V_{\text{total}} = 444.8\text{ m}^3$, $M = 333.6\text{ t}$; **(b)** $t = 2.78\text{ h}$.

---

## 6. Self-checks

> [!question]- 1. Why does a Blake jaw crusher include a thin cast-iron toggle plate behind the swing jaw?
> > [!success]- Answer
> > The toggle plate is a mechanical safety fuse. If uncrushable tramp iron enters the crushing chamber, the toggle plate buckles or breaks first before the expensive frame and eccentric drive shaft take damage.

> [!question]- 2. What happens inside a tumbling ball mill if you increase its speed to $105\%$ of the critical speed $N_c$?
> > [!success]- Answer
> > Centrifugal force exceeds gravity at the top of the shell arc, pinning the balls and charge against the cylinder liner instead of letting them cataract and cascade. Grinding stops.

> [!question]- 3. Why can an electrostatic precipitator handle a $400^\circ\text{C}$ boiler flue gas stream with far less fan power than a baghouse?
> > [!success]- Answer
> > An ESP moves charged particles transversely across an open channel of parallel steel plates so gas pressure drop stays around $0.1\text{--}0.5\text{ kPa}$, and metal plates tolerate $400^\circ\text{C}$; fabric bags burn above $\sim 260^\circ\text{C}$ and create $1\text{--}2.5\text{ kPa}$ cake pressure drop.

> [!question]- 4. A wet material enters a dryer with $50\%$ moisture on a wet basis. What is its dry-basis moisture (regain), and why must dry-basis or bone-dry mass be tracked?
> > [!success]- Answer
> > $X_d = 0.50 / (1 - 0.50) = 1.00\text{ kg water/kg dry solid}$ ($100\%$). You cannot subtract wet-basis percentages directly because the total mass denominator shrinks as water evaporates, whereas bone-dry solid mass $B_{dw}$ stays constant.

> [!question]- 5. Why does a baffled liquid mixing tank with a Rushton turbine produce radial shear rather than a deep swirling whirlpool?
> > [!success]- Answer
> > Four vertical wall baffles disrupt solid-body tangential rotation and eliminate the central vortex, converting rotational energy into radial discharge jets and upper/lower recirculation loops.

> [!question]- 6. How does a double-effect evaporator achieve a steam economy near $1.7\text{ kg vapor/kg steam}$ instead of $< 1.0$?
> > [!success]- Answer
> > Effect 2 operates under a lower pressure (vacuum) than Effect 1, lowering its boiling temperature so the latent heat of vapor $V_1$ boiled in Effect 1 can condense in the calandria of Effect 2 and boil off a second stream $V_2$.

> [!question]- 7. Why does a mass-flow silo prevent ratholing and product spoilage better than a funnel-flow silo?
> > [!success]- Answer
> > Steep, smooth hopper walls keep the entire bulk cross section moving downward together (first-in, first-out), eliminating stagnant dead zones along the walls where funnel-flow solids cake or spoil.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Dryer material balance and moisture basis**
- **Spot it:** "wet feed", "dried product", "moisture content", "bone-dry", "regain", "copra", "palay", "cassava".
- **3-Minute Steps:**
  1. Convert any dry-basis regain $X_d$ to wet basis or compute bone-dry solid directly: $B_{dw} = \dot{m}_{\text{gross}}(1 - X_w) = \dot{m}_{\text{gross}} / (1 + X_d)$.
  2. Equate solids: $B_{dw4} = B_{dw5}$ to find the missing solid stream ($\dot{m}_4$ or $\dot{m}_5$).
  3. Water removed: $\dot{m}_w = \dot{m}_4 - \dot{m}_5$ (or $\dot{m}_w = B_{dw}(X_{d4} - X_{d5})$).
- **Traps & conventions:** Do not subtract $X_{w4} - X_{w5}$ times $\dot{m}_4$; check whether the question asks water removed per unit **wet feed** or per unit **final dried product** (ALCO AC-26 vs. Capote No. 34).
- **Sanity check:** Water removed per unit final product is always larger than water removed per unit wet feed.

**Pattern 2. Dryer air flow, fan capacity, and steam heater duty**
- **Spot it:** "humidity ratio", "relative humidity", "forced draft fan", "air supplied", "steam coils", "heater".
- **3-Minute Steps:**
  1. Find entering $W_1 = W_2$ and leaving $W_3$ from chart or $W = 0.622 P_v / (P_t - P_v)$ with $P_v = \text{RH}\cdot P_{\text{sat}}$.
  2. Dry-air mass rate: $\dot{m}_a = \dot{m}_w / (W_3 - W_2)$.
  3. Fan volumetric capacity: $\dot{V} = \dot{m}_a\,v$ using $v = R_a T / (P_t - P_v)$ at the **fan location state** (usually entering air or heated air).
  4. Heater load: $\dot{Q}_h = \dot{m}_a\,(h_2 - h_1)$.
- **Traps & conventions:** Keep $\dot{m}_w$ and $\dot{m}_a$ on the same time basis ($\text{kg/h}$ vs. $\text{kg/s}$); in $v = R_a T / (P_t - P_v)$, subtract $P_v$ from $P_t$ and use Kelvin ($t + 273.15$).
- **Sanity check:** Typical air humidity pickup $\Delta W$ in industrial dryers is $0.015\text{ to }0.15\text{ kg/kg da}$, so $\dot{m}_a$ is roughly $7\text{ to }65$ times $\dot{m}_w$.

**Pattern 3. Bond's crushing law and ball mill critical speed**
- **Spot it:** "Bond work index", "$80\%$ passing", "feed size $F$", "product size $P$", "ball mill", "critical speed".
- **3-Minute Steps:**
  1. Compute $P_{\text{cr}} = 10\,\dot{m}\,W_i\left(\frac{1}{\sqrt{P}} - \frac{1}{\sqrt{F}}\right)$ with $\dot{m}$ in $\text{t/h}$, $W_i$ in $\text{kWh/t}$, and $F, P$ in $\mu\text{m}$ (or use $0.3162$ if $F, P$ are in $\text{mm}$).
  2. For critical speed: $N_c = 42.3 / \sqrt{D - d}$ ($\text{rpm}$) with $D, d$ in meters; multiply by $0.65\text{--}0.80$ for operating speed.
- **Traps & conventions:** Convert $\text{mm}$ to $\mu\text{m}$ ($\times 1000$) when using constant $10$; check short tons vs. metric tons on $W_i$ ($1\text{ kWh/short ton} = 1.1023\text{ kWh/t}$).
- **Sanity check:** $1/\sqrt{P} > 1/\sqrt{F}$ so power is always positive; $N_c$ for a $2\text{--}4\text{ m}$ mill sits between $20\text{ and }30\text{ rpm}$.

**Pattern 4. Cyclone cut size and Stokes settling**
- **Spot it:** "cyclone", "cut diameter $d_{50}$", "effective turns", "Stokes' law", "settling velocity".
- **3-Minute Steps:**
  1. Cyclone cut size: $d_{50} = \sqrt{\frac{9\,\mu_g\,W}{2\,\pi\,N_e\,V_i\,(\rho_p - \rho_g)}}$.
  2. Still-fluid settling: $v_t = \frac{g\,(\rho_p - \rho)\,d_p^2}{18\,\mu}$; check $Re_p = \rho v_t d_p / \mu < 1$.
- **Traps & conventions:** Convert $d_p$ from $\mu\text{m}$ to $\text{m}$ ($\times 10^{-6}$) before squaring; keep $\mu$ in $\text{Pa}\cdot\text{s}$ ($\text{kg/(m}\cdot\text{s)}$).
- **Sanity check:** High-efficiency cyclones cut around $3\text{--}15\ \mu\text{m}$; laminar Stokes settling velocity of fine dust in air is only millimeters to centimeters per second.

**Pattern 5. Impeller power and evaporator steam economy**
- **Spot it:** "Rushton turbine", "power number $N_P$", "baffled tank", "evaporator", "steam economy", "solids fraction".
- **3-Minute Steps:**
  1. Agitation: convert $N$ to $\text{rev/s}$; verify $Re_i = \rho N D_a^2/\mu > 10^4$; compute $P = N_P \rho N^3 D_a^5$ ($\text{W}$).
  2. Evaporator: conserve solute $F x_F = L x_L$, find $V = F - L$, balance steam $S\,h_{fg,s} = V\,h_{fg,v}$ (adding preheat $F c_p(T_b - T_F)$ if feed enters cold), then $E = V/S$.
- **Traps & conventions:** Using $\text{rpm}$ instead of $\text{rev/s}$ in $N^3$ inflates power by $60^3 = 216{,}000\times$; single-effect economy stays near $0.85\text{--}1.0$.
- **Sanity check:** A $0.6\text{ m}$ turbine at $120\text{ rpm}$ in water uses a few kilowatts (rather than megawatts).

---

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| **Bone-dry solid mass** | $B_{dw} = m_{\text{gross}}(1 - X_w) = \dfrac{m_{\text{gross}}}{1 + X_d}$ | $X_w$ wet-basis fraction, $X_d$ dry-basis regain ($\text{kg/kg dry}$) |
| **Basis conversion** | $X_w = \dfrac{X_d}{1 + X_d}, \quad X_d = \dfrac{X_w}{1 - X_w}$ | Dimensionless mass ratios |
| **Dryer moisture balance** | $\dot{m}_w = \dot{m}_4 - \dot{m}_5 = \dot{m}_a(W_3 - W_2)$ | $\dot{m}_a$ dry air ($\text{kg/s}$ or $\text{kg/h}$), $W$ ($\text{kg/kg da}$) |
| **Humidity ratio** | $W = 0.622\,\dfrac{P_v}{P_t - P_v}, \quad P_v = \text{RH}\cdot P_{\text{sat}}$ | $P_t, P_v$ in $\text{kPa}$ |
| **Moist air specific volume** | $v = \dfrac{R_a\,T}{P_t - P_v}$ | $R_a = 0.287\text{ kJ/(kg}\cdot\text{K)}$, $T$ ($\text{K}$), $v$ ($\text{m}^3\text{/kg da}$) |
| **Dryer air heater duty** | $\dot{Q}_h = \dot{m}_a\,(h_2 - h_1)$ | $h$ enthalpy ($\text{kJ/kg da}$) |
| **Bond comminution power** | $P_{\text{cr}} = 10\,\dot{m}\,W_i\left(\dfrac{1}{\sqrt{P}} - \dfrac{1}{\sqrt{F}}\right)$ | $\dot{m}$ ($\text{t/h}$), $W_i$ ($\text{kWh/t}$), $F, P$ ($\mu\text{m}$), $P_{\text{cr}}$ ($\text{kW}$) |
| **Kick and Rittinger laws** | $E_K = K_K\ln(F/P), \quad E_R = K_R\left(\dfrac{1}{P} - \dfrac{1}{F}\right)$ | Specific energy ($\text{kWh/t}$) |
| **Ball mill critical speed** | $N_c = \dfrac{1}{2\pi}\sqrt{\dfrac{2g}{D - d}} \approx \dfrac{42.3}{\sqrt{D - d}}\ \text{rpm}$ | $D$ mill ID ($\text{m}$), $d$ ball diameter ($\text{m}$) |
| **Screen effectiveness** | $E = \dfrac{D\,x_D}{F\,x_F}\cdot\dfrac{B\,(1 - x_B)}{F\,(1 - x_F)}$ | $F, D, B$ mass rates; $x$ fine fraction |
| **Cyclone $50\%$ cut size** | $d_{50} = \sqrt{\dfrac{9\,\mu_g\,W}{2\,\pi\,N_e\,V_i\,(\rho_p - \rho_g)}}$ | $\mu_g$ ($\text{Pa}\cdot\text{s}$), $W$ ($\text{m}$), $V_i$ ($\text{m/s}$), $d_{50}$ ($\text{m}$) |
| **Stokes settling velocity** | $v_t = \dfrac{g\,(\rho_p - \rho)\,d_p^2}{18\,\mu} \quad (Re_p < 1)$ | $v_t$ ($\text{m/s}$), $d_p$ ($\text{m}$), $\mu$ ($\text{Pa}\cdot\text{s}$) |
| **Centrifuge G-force** | $RCF = \dfrac{\omega^2 r}{g} \approx 1.118 \times 10^{-3}\,r\,N^2$ | $r$ ($\text{m}$), $N$ ($\text{rpm}$) |
| **Souders-Brown flash drum** | $v_{\max} = K_{\text{SB}}\sqrt{\dfrac{\rho_L - \rho_V}{\rho_V}}$ | $v_{\max}$ ($\text{m/s}$), $\rho_L, \rho_V$ ($\text{kg/m}^3$) |
| **Impeller Reynolds & power** | $Re_i = \dfrac{\rho\,N\,D_a^2}{\mu}, \quad P = N_P\,\rho\,N^3\,D_a^5$ | $N$ in **rev/s**, $D_a$ ($\text{m}$), $P$ ($\text{W}$) |
| **Evaporator steam economy** | $F x_F = L x_L, \quad V = F - L, \quad E = \dfrac{\sum V_i}{S}$ | $F, L, V, S$ mass rates ($\text{kg/h}$) |

---

## Appendix B. Board traps

1. **Wet-basis vs. dry-basis moisture:** Always distinguish "moisture content" (fraction of gross wet mass, $X_w$) from "regain" (fraction of bone-dry mass, $X_d$). In Capote & Mandawe Problem 27, inlet is dry basis ($3\text{ kg/kg}$), whereas Problem 28 mixes dry basis inlet ($215\%$) with wet basis exit ($5\%$).
2. **Subtracting wet-basis percentages directly:** Taking $1000(0.60 - 0.05) = 550\text{ kg}$ for water removed is wrong because $60\%$ is on the wet feed basis and $5\%$ is on the smaller dried product basis. Conserve bone-dry solids $B_{dw}$ first.
3. **Feed basis vs. product basis in water removal:** Copra problems ask water removed either per pound of wet feed ($0.58\text{ lb}$, Capote No. 34) or per pound of final product ($1.375\text{ lb}$, ALCO No. 26). Read the denominator phrase carefully.
4. **Dry-air mass vs. moist-air mass in $\dot{m}_a(W_3 - W_2)$:** The factor $\dot{m}_a$ in humidity balances is **dry air** mass flow, matching specific volume $v$ per kg of dry air and enthalpy $h$ per kg of dry air.
5. **Chart readings vs. IAPWS-IF97 values:** Philippine board solutions read $W$, $h$, and $v$ from printed psychrometric charts (e.g., Capote No. 28 reads $W_2 = 0.0289$ at $310\text{ K}, 70\%\text{ RH}$ where exact $36.85^\circ\text{C}$ IAPWS gives $0.02798$). Follow chart-consistent states when verifying board choices, and compute from $W = 0.622 P_v/(P_t - P_v)$ when $P_v$ or $P_{\text{sat}}$ is given.
6. **Kelvin vs. Celsius in specific volume:** Use $T = t + 273.15$ (or $t + 273$ as in older board solutions) and subtract vapor pressure $P_v$ from $P_t$ in $v = R_a T / (P_t - P_v)$.
7. **Bond constant $10$ vs. $0.3162$:** The constant $10$ requires $F$ and $P$ in **micrometers ($\mu\text{m}$)**; entering millimeters without converting inflates power by $\sqrt{1000} = 31.62\times$.
8. **Bond Work Index ton basis:** Metric tons ($1000\text{ kg}$) vs. short tons ($2000\text{ lb}$); multiply $\text{kWh/short ton}$ by $1.1023$ before multiplying by $\dot{m}$ in $\text{t/h}$.
9. **Ball mill critical speed $D - d$ vs. $D$:** Include ball diameter $d$ in $\sqrt{D - d}$ whenever ball size is given; omit $d$ only when $d$ is unstated or negligible.
10. **Stokes' law validity:** Check $Re_p = \rho v_t d_p / \mu < 1$ after computing $v_t$; large particles or low-viscosity gases enter intermediate/Newton drag regimes where Stokes overpredicts $v_t$.
11. **Impeller speed units in $P = N_P \rho N^3 D_a^5$:** $N$ must be in **rev/s** ($\text{rpm}/60$). Plugging rpm directly into $N^3$ creates a $216{,}000\times$ error.
12. **Boiling-point rise (BPR) in evaporators:** Concentrated salt or sugar solutions boil above pure-water $T_{\text{sat}}(P)$ and reduce the available $\Delta T$ across each calandria effect.

---

## Appendix C. Source index

Capote and Mandawe, *Industrial Plant Engineering*, Chapter 6 (*Air Conditioning*, Dryer and Hygroscopic Materials). PDF page numbers refer to the scanned textbook; printed pages carry the book's `VI-n` numbering (two printed pages per PDF sheet).

| PDF page | Printed page | Book content | Pack section |
|---|---|---|---|
| 153 | VI-8 to VI-9 | Dryer definition, continuous/batch types, 6 dryer classes, hygroscopic materials, bone-dry weight, regain vs. moisture content, typical drying layout and psychrometric curves | 4.1, 4.2 |
| 154 | VI-10 | Moisture removed, bone-dry solid conservation, heater heat supplied, dryer efficiency | 4.2 |
| 163–164 | VI-29 to VI-31 | Problem 27 (ME Board Apr. 1983, isothermal steam-coil dryer fan capacity) | 4.2 (Worked Example 5) |
| 165 | VI-32 | Problem 28 (ME Board Oct. 1990, dry-basis vs. wet-basis continuous dryer air rate) | 4.2, Appendix B |
| 167 | VI-36 to VI-37 | Problem 33 (palay dryer air supply) and Problem 34 (ME Board, copra water removed) | 4.2 (Worked Examples 4, 6) |

ALCO Mechanical Engineering board problem book, *Air Conditioning* chapter (printed pages; PDF sheets 217–224).

| PDF page | Printed page | Items | Pack section |
|---|---|---|---|
| 218 | 428–429 | Air Conditioning Nos. 13–15 (cassava moisture removal, fan capacity, dryer heater duty) | 4.2 |
| 222 | 436–437 | Air Conditioning Nos. 26–27 (copra water removed per lb feed vs. product; $60^\circ\text{C}$ dryer) | 4.2 (Worked Examples 4, 5) |
| 223–224 | 438–440 | Air Conditioning Nos. 28–30 (dry-basis dryer; palay dryer heater kW and $\text{m}^3\text{/h}$) | 4.2 (Worked Example 6) |

Standard unit-operations textbook references (*McCabe, Smith & Harriott*; *Perry's Chemical Engineers' Handbook*; *Geankoplis*) supply the comminution, separation, agitation, evaporation, mass-transfer column, kiln, and bulk-storage theory and Worked Examples 1, 2, 3, 7, and 8.

[^batch-typo]: Capote & Mandawe (p. VI-8) prints "2. Ratch dryer", a typographical error for **batch dryer**.
[^copra-phrasing]: Capote & Mandawe Problem 34 (pp. VI-36 to VI-37) asks for water removed "based on each pound of original product" and computes $0.58\text{ lb}$ per pound of **wet feed**; ALCO Air Conditioning No. 26 (p. 436) separates the two questions clearly into $0.579\text{ lb/lb}$ of original feed and $1.375\text{ lb/lb}$ of final dried product.
[^capote-p27]: In Capote & Mandawe Problem 27 (pp. VI-30 to VI-31), the printed solution contains three minor typos: `0.16` instead of `0.016` in the Point 1 humidity equation (though $P_{v1} = 2.54\text{ kPa}$ is computed correctly from $0.016$), `275 kg/kg` instead of `275 kg/h` for $W_4$, and `82.75 m^3/min` instead of `85.75 m^3/min` at the bottom of the Alternate Solution (where $3(350)$ is also misprinted for $3(250)$). Rounding $W_2 = 0.1524$ and $v_1 = 0.968$ gives $85.75\text{ m}^3\text{/min}$, which matches option (a).
[^palay-chart]: On the board psychrometric chart at $45^\circ\text{C}$ and $80\%$ RH, Capote & Mandawe (p. VI-36) and ALCO (p. 440) read $W_3 = 0.0515\text{ kg/kg da}$ and $v_2 = 0.915\text{ m}^3\text{/kg da}$. Using IAPWS-IF97 ($P_{\text{sat}}(45^\circ\text{C}) = 9.594\text{ kPa}$ at $P_t = 101.325\text{ kPa}$), exact ideal-gas equations give $W_3 = 0.05098\text{ kg/kg da}$ and $v_2 = 0.9172\text{ m}^3\text{/kg da}$; this shifts $\dot{m}_a$ by about $1.3\%$.
[^palay-typo]: Capote & Mandawe Problem 33 (p. VI-36) prints `1058.83 - 1000 = 58.28` (a digit transposition for $58.82$) and then divides the unrounded $58.8235\text{ kg/h}$ by $0.0404$ to obtain $1456.015\text{ kg/h}$ and $1332.25\text{ m}^3\text{/h}$.
