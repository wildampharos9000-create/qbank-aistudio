---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Bearings & lubrication"
subtopic:
  - Journal bearings & hydrodynamics
  - Lubricants & lubrication
concepts:
  - radial and thrust bearings, full, partial and fitted journal bearings
  - thick film, thin film, zero film and hydrostatic bearings
  - hydrodynamic lubrication, wedge film and squeeze film
  - Reynolds conditions for a thick oil film
  - bearing materials, babbit, bronze, cast iron, non-metallic
  - viscosity, viscosity units, reyn, poise, Saybolt universal viscosity, viscosity index, flash and pour point
  - diametral clearance, clearance ratio, eccentricity, minimum film thickness
  - short, square and long bearings
  - bearing characteristic number ZN/p, bearing modulus, McKee equation, Petroff equation
  - critical pressure, Sommerfeld number (SI and dimensionless)
  - heat generated, heat dissipated, artificial cooling
  - design procedure for a journal bearing
  - solid, bushed and split bearings, bearing cap, bolts and oil grooves
  - footstep, collar and pivoted-segment thrust bearings
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 26 Sliding Contact Bearings, pp. 962-994"
  - "AERC Machine Design Day 5 Handout (AERC Day 34), Section IV Bearings, pp. 5-7"
  - "Agerico U. Llovido, Machine Design Reviewer (Lecture), Section R Bearings, pp. 76-78"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - bearings
  - lubrication
semester: 4th Year - 2nd Semester
needs:
  - "[[Fluid Properties and Fundamentals]]"
  - "[[Shaft Design]]"
---
# Sliding Contact Bearings

> [!abstract] Overview
> - **Section 1** classifies bearings by load direction and nature of contact.
> - **Section 2** sorts sliding bearings by geometry and lubricant film thickness.
> - **Section 3** explains hydrodynamic lubrication: wedge film, squeeze film and Reynolds' four conditions.
> - **Section 4** covers bearing material requirements, babbit-on-steel construction and common alloys.
> - **Section 5** covers lubricants, dynamic and kinematic viscosity, Saybolt seconds, reyn conversions and thermal points.
> - **Section 6** defines journal bearing geometry, Petroff's concentric model, $ZN/p$, the bearing modulus, McKee's equation, critical pressure and the Sommerfeld number (Examples 1 and 2).
> - **Section 7** develops the bearing heat balance, artificial cooling and the full design sequence (Examples 3 to 7).
> - **Section 8** describes solid, bushed and split housings, oil groove placement, cap thickness, deflection and bolts (Example 8).
> - **Section 9** treats footstep, collar and pivoted-segment thrust bearings (Examples 9 and 10).

**Sources.** Primary textbook spine: Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 26, cited as *(Khurmi Ch. 26, p. n)* with printed page numbers. Philippine board conventions and supplemental formulas come from Alcorcon Engineering Review Center, *Machine Design Day 5* handout *(AERC Day 34, p. n)* and Agerico U. Llovido, *Machine Design Reviewer* *(Llovido Sec. R, p. n)*.

**How to read this pack.** A journal bearing problem follows one direct chain: find the bearing pressure $p = W/(l\,d)$, compute the friction coefficient $\mu$ from McKee's equation (or $f$ from Petroff's equation in US units), find the friction heat $Q_g = \mu W V$, and compare it against natural heat dissipation $Q_d = C\,l\,d\,(t_b - t_a)$. Any excess heat $Q_g - Q_d$ must be removed by circulating oil, $m S \Delta t$. Sections 6 and 7 hold that chain. Most exam errors are unit slips, so check whether $d$ is in mm or m, whether viscosity is in kg/m·s, cP or reyns, and whether the given clearance is diametral or radial.

**Assumed background.** Newton's law of viscosity ($\tau = \mu\,du/dy$), dynamic versus kinematic viscosity and viscous shear in oil films come from [[Fluid Properties and Fundamentals]]. Khurmi writes dynamic viscosity as $Z$ so it does not clash with the friction coefficient $\mu$, whereas Faires, AERC and Llovido keep $\mu$ for viscosity and write $f$ for friction. Shaft loads, bearing reactions and standard shaft diameters come from [[Shaft Design]]. Bolt tensile sizing comes from [[Screws and Fasteners]], and friction-heat dissipation parallels [[Brakes]].

## 1. Classification of bearings

Every rotating shaft in a pump, engine, compressor or turbine must be held in position against gravity and belt or gear loads while still turning freely. A **bearing** sits in the stationary machine frame and wraps around the smooth cylindrical neck of the shaft (called the **journal**). Without a bearing and a lubricant film between the two parts, dry steel rubbing against cast iron welds at microscopic high spots, overheats within seconds and seizes the shaft.

A bearing supports a moving machine element and permits relative motion between the contact surfaces while carrying the load. Friction wastes power and causes rapid wear whenever solid surfaces touch, so a layer of fluid (the **lubricant**) is placed between them. Refined mineral oil is the usual lubricant, though vegetable oils, silicone oils and greases are also used *(Khurmi Ch. 26, p. 962)*.

> [!info] Two classifications of bearings
> **By direction of load**
> - **Radial bearing**: the load acts perpendicular to the axis of rotation of the shaft.
> - **Thrust bearing**: the load acts parallel to (along) the axis of rotation.
>
> **By nature of contact**
> - **Sliding contact (plain) bearing**: the shaft slides over a stationary bush or sleeve separated by a fluid film.
> - **Rolling contact (antifriction) bearing**: hardened steel balls or rollers sit between inner and outer races, so rolling friction replaces sliding friction.
>
> *(Khurmi Ch. 26, pp. 963-964; Llovido Sec. R, p. 76)*

![[15.10-01-radial-thrust.webp|520]]
*Fig. 26.1. Radial and thrust bearings. (Khurmi Ch. 26, p. 963)*

> [!tip] Quick fact
> Sliding contact bearings handle heavy shock loads, run with low noise at high speed and split cleanly in two halves for mounting around an engine crankshaft. Rolling contact bearings give much lower starting friction and smaller axial length (covered in [[Rolling Contact Bearings]]). *(Khurmi Ch. 26, pp. 963-964)*

## 2. Types of sliding contact bearings

In practice, sliding bearings take different shapes depending on whether the moving part travels in a straight line (like a reciprocating piston crosshead) or spins continuously (like a turbine rotor), and whether the load always points downward or rotates around the full circle. The gap between the journal and the bore is usually only a few hundredths of a millimetre, just wide enough for oil to enter and form a load-carrying film.

> [!info] Sliding bearings by shape
> - **Slipper or guide bearing**: sliding along a straight line while carrying a radial load, as in the crosshead of a steam engine.
> - **Journal or sleeve bearing**: sliding along a circle or circular arc to give lateral support to a rotating shaft.
>   - **Full journal bearing**: angle of contact is **360°**; takes radial load in any direction.
>   - **Partial journal bearing**: angle of contact is **180° or less** (**120°** is typical); gives lower viscous drag because less surface shears oil, but the load must always stay in one direction (as on railway car axles).
>   - **Fitted bearing**: a partial bearing with **no radial clearance**, so the journal and bearing diameters are equal.
>
> Full and partial bearings are called **clearance bearings** because the journal diameter is smaller than the bearing bore.
>
> *(Khurmi Ch. 26, pp. 964-965; Llovido Sec. R, p. 76)*

![[15.10-02-journal-types.webp|480]]
*Fig. 26.3. (a) Full, (b) partial and (c) fitted journal bearings. (Khurmi Ch. 26, p. 964)*

> [!info] Sliding bearings by lubricant film thickness
> 1. **Thick film bearing (hydrodynamic)**: the journal and bearing surfaces are **completely separated** by a pressurized oil film generated by shaft rotation.
> 2. **Thin film bearing (boundary lubricated)**: lubricant is present, yet surface roughness peaks still touch intermittently (common during starting, stopping or heavy overload).
> 3. **Zero film bearing**: operates with **no liquid lubricant** (dry carbon-graphite, nylon or PTFE sleeves).
> 4. **Hydrostatic (externally pressurized) bearing**: an external pump forces oil into the clearance under high pressure, so the bearing floats a steady heavy load even at **zero speed**.
>
> *(Khurmi Ch. 26, p. 965)*

> [!tip] Quick fact
> In a **hydrodynamic** bearing, film pressure comes from the **rotation** of the journal. In a **hydrostatic** bearing, film pressure comes from an **external pump**. Only a hydrostatic bearing can float a heavy rotor (such as a large steam turbine or vertical hydrogenerator) before it begins turning.

## 3. Hydrodynamic lubrication

How can a liquid oil film, thinner than a human hair, hold up a 20-tonne steam turbine rotor without getting squeezed out? Because a viscous fluid resists being forced through a narrowing gap. When a rotating journal sits slightly off-center inside its bore, its spinning surface drags oil into the converging crescent-shaped gap below it. The oil cannot escape sideways fast enough, so fluid pressure builds up inside the wedge until the upward pressure force equals the downward shaft load, and lifts the steel shaft clear of the bearing wall.

In a hydrodynamic bearing, the journal turns **eccentrically** inside the bearing bore, and load capacity arises because a **viscous fluid resists shearing and displacement** *(Khurmi Ch. 26, p. 965)*.

> [!info] Two mechanisms of hydrodynamic pressure
> 1. **Wedge film lubrication**: a viscous fluid is dragged into a **converging channel** by tangential surface motion.
> 2. **Squeeze film lubrication**: a viscous fluid resists being **squeezed out** rapidly when two surfaces approach each other under a dynamic load.
>
> *(Khurmi Ch. 26, p. 965)*

> [!info] Assumptions of classical hydrodynamic theory
> 1. The lubricant obeys **Newton's law of viscous flow** (from [[Fluid Properties and Fundamentals]]).
> 2. Pressure is constant across the film thickness.
> 3. The lubricant is **incompressible**.
> 4. Viscosity is constant throughout the film.
> 5. Flow is one-dimensional, so **side leakage is neglected**.
>
> *(Khurmi Ch. 26, p. 965)*

> [!info] Reynolds' four conditions for a thick film
> 1. A **continuous supply of oil** must be available.
> 2. There must be **relative motion** of the surfaces roughly tangential to each other.
> 3. One surface must be able to take up a **small inclination** to the other in the direction of motion (forming a converging wedge).
> 4. The line of action of the **resultant oil pressure** must coincide with the line of action of the **external load**.
>
> *(Khurmi Ch. 26, p. 966)*

### 3.1 Wedge film journal bearing

Consider a steady downward load, a fixed bearing housing and a clockwise-rotating journal. At rest, the journal rests directly on the bottom of the bore at point A (Fig. 26.4a). At startup and low speed, solid friction causes the journal to climb up the left wall to point B, where the angle AOB equals the angle of sliding friction; metal still touches metal, which is why most plain-bearing wear happens during starting and stopping. As speed increases, the journal drags enough oil under itself to form a continuous film, and the journal center shifts across to the right side so that the **minimum film thickness occurs at C** (Fig. 26.4c). Moving from D to C in the direction of rotation, the clearance narrows (**converging film**) and builds positive pressure; from C to D it widens (**diverging film**) and provides no load support *(Khurmi Ch. 26, p. 966)*.

![[15.10-03-wedge-film.webp|480]]
*Fig. 26.4. Wedge film journal bearing: (a) at rest, (b) slow speed, (c) high speed. (Khurmi Ch. 26, p. 966)*

Because oil leaks out the axial ends of a finite-length bearing, the pressure-bearing arc spans **less than 180°**, and the film pressure drops to atmospheric at both axial ends *(Khurmi Ch. 26, p. 967)*.

![[15.10-04-pressure-converging.webp|420]]
*Fig. 26.5. Variation of pressure in the converging film. (Khurmi Ch. 26, p. 966)*

### 3.2 Squeeze film journal bearing

In a wrist pin (gudgeon pin) of an internal combustion engine, the pin only oscillates through a small angle rather than spinning continuously, so a steady wedge film cannot form. Yet because the gas and inertia forces **reverse direction** every stroke, the oil trapped between the approaching surfaces takes finite time to squeeze out, creating a **squeeze film** that cushions the dynamic load without metal contact *(Khurmi Ch. 26, p. 967)*.

> [!tip] Quick fact
> **Wedge film** requires a steady load and sufficient rotational speed. **Squeeze film** requires a reversing or fluctuating load and works even under pure oscillation or zero continuous rotation.

## 4. Bearing materials

A hardened steel shaft is expensive to machine and balance, whereas a bearing liner is a replaceable sleeve. For that reason, the bearing surface is deliberately made **softer than the steel journal**: if startup friction, grit or brief oil starvation occurs, the cheap liner wears or yields instead of scoring the shaft. In an automotive or diesel engine main bearing, a wafer-thin layer of soft babbit (0.05 to 0.15 mm thick) is metallurgically bonded to a rigid steel shell. A thick casting of pure babbit would fatigue and squeeze out under firing loads; bonding a thin layer to steel pairs the soft surface properties of babbit with the compressive and fatigue strength of steel.

If a clean thick oil film never broke down, only strength and rigidity would matter. Because real bearings face startups, shaft bending, grit and hot acidic oil, eight material properties govern selection *(Khurmi Ch. 26, pp. 967-968)*.

> [!info] Required properties of a bearing material
> 1. **Compressive strength**: peak hydrodynamic film pressure is much higher than the average pressure $W/(l\,d)$, so the liner must resist crushing and extrusion.
> 2. **Fatigue strength**: resists surface cracking under fluctuating firing loads (critical in aircraft and automotive engines).
> 3. **Conformability**: yields slightly by plastic flow or creep to accommodate shaft deflection and housing misalignment.
> 4. **Embeddability**: lets hard dust and metal grit sink into the soft liner **without scoring the steel journal**.
> 5. **Bondability**: adheres tightly to a steel backing shell without peeling under cyclic shear.
> 6. **Corrosion resistance**: resists chemical attack from oxidized lubricating oil at elevated temperatures.
> 7. **Thermal conductivity**: conducts friction heat rapidly away from the oil film to the housing.
> 8. **Thermal expansion**: low expansion coefficient prevents the running clearance from closing up as the bearing warms.
>
> *(Khurmi Ch. 26, pp. 967-968)*

![[15.10-12-babbit-layers.webp|420]]
*Schematic of a thin babbit lining (0.05 to 0.15 mm) bonded to a steel backing shell. (Khurmi Ch. 26, p. 968)*

No single alloy excels in all properties, so selection balances fatigue strength against conformability and embeddability. Table 26.1 compares the five major metallic families *(Khurmi Ch. 26, p. 968)*:

| Material | Fatigue strength | Conformability | Embeddability | Anti-scoring |
|---|---|---|---|---|
| Tin base babbit | Poor | Good | Excellent | Excellent |
| Lead base babbit | Poor to fair | Good | Good | Good to excellent |
| Lead bronze | Fair | Poor | Poor | Poor |
| Aluminium | Good | Poor to fair | Poor | Good |
| Silver | Excellent | Almost none | Poor | Poor |

> [!info] Common bearing materials and pressure limits
> - **Babbit metal** (tin-base or lead-base): general-purpose liners for maximum projected pressure up to **7 to 14 N/mm²**, applied as a thin **0.05 to 0.15 mm** layer bonded to a steel shell. Typical tin-base composition: Sn 90%, Cu 4.5%, Sb 5%, Pb 0.5%. Typical lead-base composition: Pb 84%, Sn 6%, Sb 9.5%, Cu 0.5%.
> - **Gun metal** (Cu 88%, Sn 10%, Zn 2%): high-grade bushes for high speed and pressures up to **10 N/mm²**.
> - **Phosphor bronze** (Cu 80%, Sn 10%, Pb 9%, P 1%): very high load capacity, with pressures up to **14 N/mm²**.
> - **Cast iron**: paired with steel journals under reliable lubrication; limited to **3.5 N/mm²** and rubbing speeds up to **40 m/min**.
> - **Silver and silver-lead**: aircraft engine bearings where maximum **fatigue strength** governs.
> - **Carbon-graphite**: self-lubricating, chemically inert and heat resistant; used in food processing and at speeds too low to sustain an oil film.
> - **Rubber**: water-lubricated bearings with high embeddability and shock absorption; used on marine propeller stern tubes, hydraulic turbines and vertical pumps.
> - **Wood** (lignum vitae): low cost, clean and requires minimal lubrication attention.
> - **Nylon and Teflon (PTFE)**: polymeric sleeves capable of dry (zero-film) operation.
>
> *(Khurmi Ch. 26, pp. 968-970)*

> [!tip] Quick fact
> **Teflon (PTFE) vs. nylon**: dry Teflon has a friction coefficient near **0.04** (vs. **0.15** for nylon), operates up to **315 °C** (vs. **120 °C**), absorbs no moisture and is chemically inert. Nylon is stronger, harder and resists abrasive wear better. *(Khurmi Ch. 26, p. 970)*

## 5. Lubricants and their properties

The lubricant is an active structural element inside the bearing: it separates the steel shaft from the liner, carries away friction heat and protects machined surfaces from rust. Picking an oil that is too thin lets the film break down under load; picking an oil that is too thick wastes power in viscous drag and overheats the bearing.

Lubricants fall into three physical classes: **liquid** (mineral and synthetic oils, the standard choice wherever oil can be retained), **semi-liquid** (grease, used at slow speed, heavy pressure or where oil drip must be avoided) and **solid** (graphite or molybdenum disulfide, used where pressure or temperature destroys an oil film; a solid lubricant must be softer than the mating surfaces) *(Khurmi Ch. 26, p. 970)*.

### 5.1 Viscosity and unit conversions

From [[Fluid Properties and Fundamentals]], **viscosity** measures a fluid's internal resistance to shearing. Pull a flat plate of area $A$ at steady speed $V$ with force $P$ across a thin lubricant film of thickness $h$ above a stationary plate. Because the film is thin, the velocity gradient $dV/dy$ is linear and equals $V/h$. Newton's law of viscous flow translates this physical drag directly into dynamic viscosity $Z$:

$$\tau = \frac{P}{A} = Z\,\frac{dV}{dy} = Z\,\frac{V}{h} \qquad\Rightarrow\qquad Z = \frac{\tau\,h}{V}$$

*(Khurmi Ch. 26, pp. 970-971)*

![[15.10-05-viscosity-plates.webp|460]]
*Fig. 26.6. Viscosity: a moving plate over a stationary plate with a linear velocity profile in the lubricant. (Khurmi Ch. 26, p. 971)*

With $\tau$ in N/m², $h$ in m and $V$ in m/s, the SI unit is N·s/m² = Pa·s = **kg/m·s**. Khurmi uses kg/m·s in every bearing formula *(Khurmi Ch. 26, p. 971)*.

> [!info] Viscosity units and conversions
> - **SI (Khurmi)**: $1\ \text{kg/m·s} = 1\ \text{N·s/m}^2 = 1\ \text{Pa·s}$.
> - **CGS (poise)**: $1\ \text{Pa·s} = 10\ \text{poise (P)} = 1000\ \text{centipoise (cP)}$. Thus $0.017\ \text{kg/m·s} = 17\ \text{cP}$.
> - **US customary (reyn)**: $1\ \text{reyn} = 1\ \text{lbf·s/in}^2 \approx 6894.76\ \text{Pa·s} \approx 6.9 \times 10^6\ \text{cP}$ (Philippine board value: $1\ \text{reyn} = 6.9 \times 10^6\ \text{cP}$; $1\ \mu\text{reyn} = 10^{-6}\ \text{reyn} \approx 6.9\ \text{cP} = 0.0069\ \text{Pa·s}$).
> - **Kinematic viscosity**: $\nu = Z/\rho$ in m²/s. In CGS, $1\ \text{stokes (St)} = 1\ \text{cm}^2/\text{s} = 10^{-4}\ \text{m}^2/\text{s}$, and $Z_{\text{cP}} = SG \times \nu_{\text{cSt}}$.
> - **Saybolt Universal Viscosity ($S$, in seconds)**: time for a standard oil volume to flow through a calibrated capillary tube in a Saybolt viscometer at a stated temperature.
>   - SI form *(Khurmi Ch. 26, p. 971)*: $Z = SG\,\left(0.000\,22\,S - \dfrac{0.18}{S}\right)\ \text{kg/m·s}$
>   - Centipoise form *(Llovido Sec. R, p. 77)*: $Z_{\text{cP}} = SG\,\left(0.22\,S - \dfrac{180}{S}\right)\ \text{cP}$
>
> *(Khurmi Ch. 26, p. 971; AERC Day 34, p. 5; Llovido Sec. R, pp. 76-77)*

Oil **viscosity drops sharply as temperature rises**, because warmer molecules slide past each other more easily. Table 26.2 lists $Z$ in kg/m·s for standard SAE oils *(Khurmi Ch. 26, p. 972)*:

| Oil | 40 °C | 55 °C | 60 °C | 75 °C | 90 °C |
|---|---|---|---|---|---|
| SAE 10 | 0.027 | 0.017 | 0.014 | 0.009 | 0.005 |
| SAE 20 | 0.042 | 0.023 | 0.020 | 0.011 | 0.0075 |
| SAE 30 | 0.078 | 0.040 | 0.034 | 0.019 | 0.010 |
| SAE 40 | 0.12 | 0.06 | 0.046 | 0.027 | 0.013 |

### 5.2 Other lubricant properties

> [!info] Oiliness, specific gravity, viscosity index and thermal points
> - **Oiliness**: a joint property of the oil and the metal surfaces that allows an **adsorbed molecular film** to prevent metal-to-metal seizure under boundary lubrication. It has no absolute numerical scale.
> - **Density and specific gravity ($SG$)**: does not measure lubricating quality, but converts kinematic viscosity to dynamic viscosity ($Z = \rho\,\nu$). At 15.5 °C (60 °F), most mineral oils have density **860 to 950 kg/m³** (average 900 kg/m³, $SG \approx 0.90$). Temperature correction in US units: $SG_t = SG_{60} - 0.000\,35\,(t_{^\circ\text{F}} - 60)$ *(Llovido Sec. R, p. 77)*, or in Celsius: $SG_t = SG_{15.5} - 0.000\,657\,(t_{^\circ\text{C}} - 15.5)$.[^oil-density]
> - **Viscosity index (VI)**: measures how little an oil's viscosity changes with temperature. A high VI indicates an oil that thins slowly as it heats up (classical scale 0 to 100; multigrade oils exceed 100).
> - **Flash point**: lowest temperature at which oil vapor gives a **momentary flash** when a test flame is brought within 6 mm of the oil surface.
> - **Fire point**: temperature at which the oil vapor **burns continuously** once ignited.
> - **Pour point (freezing point)**: lowest temperature at which cooled oil **still flows** (or ceases to flow in Khurmi's phrasing).
>
> *(Khurmi Ch. 26, pp. 971-973; Llovido Sec. R, p. 77)*

> [!tip] Quick fact
> Three board-exam checks on oil properties: (1) temperature order for any single oil is always **pour point < flash point < fire point**; (2) $1\ \text{kg/m·s} = 1000\ \text{cP}$ and $1\ \text{reyn} = 6.9 \times 10^6\ \text{cP}$; (3) **SAE 10** is thinner than **SAE 40** at every temperature.

## 6. Journal bearing geometry and friction

Before computing friction or heat loss, you need exact labels for the tiny clearance space between the shaft and its sleeve. When a journal of diameter $d$ sits inside a slightly larger bore of diameter $D$, the total gap across a diameter is the diametral clearance $c$. Under load, the shaft center $O$ shifts away from the bore center $O'$ by an eccentricity $e$, squeezing the oil film down to its thinnest point $h_0$ along the line of centers.

### 6.1 Terms used in hydrodynamic journal bearings

Let $D$ = bearing bore diameter, $d$ = journal diameter and $l$ (or $L$) = axial bearing length *(Khurmi Ch. 26, p. 973)*.

![[15.10-06-journal-terms.webp|420]]
*Fig. 26.7. Hydrodynamic journal bearing geometry: $O$ is the journal center, $O'$ the bearing center, $e$ the eccentricity and $h_0$ the minimum film thickness. (Khurmi Ch. 26, p. 973)*

> [!info] Journal bearing geometry terms
> - **Diametral clearance**: $c = D - d$ (written $c_d$ in AERC/Llovido). Industrial practice is about **0.025 mm per cm of journal diameter** ($c/d \approx 0.0025$ rough upper rule; precision machines use 0.001 to 0.0015).
> - **Radial clearance**: $c_1 = \dfrac{D - d}{2} = R - r = \dfrac{c}{2}$ (written $c_r$ in AERC/Llovido).
> - **Diametral clearance ratio**: $\dfrac{c}{d} = \dfrac{D - d}{d}$ (equals the radial clearance ratio $c_r/r$).
> - **Eccentricity ($e$)**: radial distance between the bearing center $O'$ and the displaced journal center $O$ under load, so $e = c_1 - h_0$.
> - **Minimum oil film thickness ($h_0$)**: smallest gap between journal and bearing along the **line of centers**; assumed as $h_0 \approx c/4 = c_1/2$ when not specified.
> - **Attitude or eccentricity ratio ($\varepsilon$)**: $\varepsilon = \dfrac{e}{c_1} = \dfrac{c_1 - h_0}{c_1} = 1 - \dfrac{h_0}{c_1} = 1 - \dfrac{2h_0}{c}$.
> - **Bearing length classification**: **short bearing** when $l/d < 1$; **square bearing** when $l = d$; **long bearing** when $l/d > 1$.
>
> *(Khurmi Ch. 26, pp. 973-974; AERC Day 34, p. 5; Llovido Sec. R, pp. 77-78)*

Choosing $l/d$ trades side leakage against shaft deflection. A longer bearing loses less oil out the ends and holds higher average film pressure, but shaft bending from belt or gear loads (from [[Shaft Design]]) causes a long bearing to rub at its edges. General machinery therefore uses $l/d$ between **1 and 2**, while stiffly packed engine crankshafts often run short bearings with $l/d < 1$ *(Khurmi Ch. 26, p. 974)*.

> [!tip] Quick fact
> When $h_0 = c/4$, the eccentricity ratio is $\varepsilon = 1 - 2(c/4)/c = 0.50$. As load increases, $h_0$ shrinks and $\varepsilon$ approaches 1 (metal-to-metal contact). At zero load, the journal runs concentric ($\varepsilon = 0$, $h_0 = c_1$).

### 6.2 Petroff's equation (concentric lightly loaded limit)

Before looking at empirical friction curves, derive the simplest physical case directly from Newton's law of viscosity. Suppose a journal of radius $r$ and length $L$ turns at $n_s$ revolutions per second inside a concentric bore with uniform radial clearance $c_r$ (zero eccentricity, light load). Every point on the journal moves at surface speed $V = 2\pi r n_s$ across a film of thickness $c_r$.

![[15.10-14-petroff-concentric-model.webp|520]]
*Petroff's concentric journal bearing model linking Newton's viscous shear directly to bearing friction torque and coefficient of friction. (AERC Day 34, p. 6; Llovido Sec. R, p. 78)*

Multiplying shear stress $\tau = \mu V / c_r$ by the wetted cylindrical area $A = 2\pi r L$ gives the tangential drag force $F_f$, and multiplying by lever arm $r$ gives **Petroff's equation for frictional torque**:

$$T_f = F_f\,r = \left(\mu\,\frac{2\pi r n_s}{c_r}\right)(2\pi r L)\,r = \frac{4\pi^2 \mu\,r^3 L\,n_s}{c_r}$$

Equating $T_f$ to $f W r$ and substituting bearing pressure $p = W / (2 r L)$ gives **Petroff's coefficient of friction**:

$$f = 2\pi^2 \left(\frac{\mu\,n_s}{p}\right)\left(\frac{r}{c_r}\right) = 2\pi^2 \left(\frac{\mu\,n_s}{p}\right)\left(\frac{D}{c_d}\right)$$

where $\mu$ is dynamic viscosity (reyns in US units, Pa·s in SI), $n_s$ is speed in **revolutions per second (rps)**, $p$ is projected bearing pressure (psi or Pa), $r$ is journal radius, $L$ is bearing length and $c_r$ is radial clearance *(AERC Day 34, p. 6; Llovido Sec. R, p. 78)*.

### 6.3 Bearing characteristic number and McKee's equation

Real bearings carry load eccentrically and lose oil out the ends, so friction deviates from Petroff's straight line at low speeds or heavy loads. Dimensional analysis shows that the friction coefficient of a full journal bearing depends on three dimensionless groups *(Khurmi Ch. 26, p. 974)*:

$$\mu = \phi\left(\frac{ZN}{p},\ \frac{d}{c},\ \frac{l}{d}\right)$$

where $Z$ is dynamic viscosity in kg/m·s, $N$ is speed in r.p.m. and $p = W/(l\,d)$ is the **projected bearing pressure** in N/mm². The group $ZN/p$ is the **bearing characteristic number**.

![[15.10-07-friction-vs-zn-p.webp|440]]
*Fig. 26.8. Variation of the coefficient of friction with $ZN/p$ (Stribeck / McKee curve). (Khurmi Ch. 26, p. 975)*

Tracing Fig. 26.8 from right to left reveals why bearings are thermally self-regulating in thick-film service *(Khurmi Ch. 26, p. 975)*:

- **Region P to Q (thick-film hydrodynamic, stable)**: friction follows a straight line proportional to $ZN/p$. If oil heats up, viscosity $Z$ drops, which lowers $ZN/p$, lowers friction $\mu$, reduces heat generation and lets the oil cool back toward equilibrium.
- **Region Q to R (partial / mixed lubrication)**: the oil wedge thins enough that surface peaks begin touching intermittently.
- **Region R to S (thin-film / boundary lubrication, unstable)**: friction climbs steeply as $ZN/p$ drops. Heating thins the oil further, increasing metal contact and friction in a runaway seizure loop; here oiliness governs rather than viscosity.
- **Point A (minimum friction)**: the value of $ZN/p$ at minimum friction is the **bearing modulus $K$**.

> [!warning] Never operate at the bearing modulus K
> Operating right at $ZN/p = K$ gives minimum friction, but any slight drop in speed or surge in load pushes the bearing over the cliff into boundary seizure. Design for $ZN/p \ge 3K$ under steady loads, and $ZN/p \ge 15K$ under large load fluctuations or heavy impact. *(Khurmi Ch. 26, p. 975)*

In the stable thick-film region (line PQ), the **McKee equation** adds an empirical end-leakage correction $k$ directly onto Petroff's straight-line slope *(Khurmi Ch. 26, p. 976)*:

$$\mu = \frac{33}{10^{8}}\,\frac{ZN}{p}\,\frac{d}{c} + k$$

with $Z$ in kg/m·s, $N$ in r.p.m., $p$ in N/mm², $c$ the **diametral** clearance and $k = 0.002$ for $l/d$ between 0.75 and 2.8. Notice where the constant $33/10^8$ comes from: converting Petroff's $2\pi^2 (\mu n_s/p)(d/c)$ from rps and Pa to r.p.m. and N/mm² divides by $60 \times 10^6$, which equals $2\pi^2/(6 \times 10^7) = 32.9 \times 10^{-8} \approx 33 \times 10^{-8}$.

### 6.4 Design values and Sommerfeld number

Compare operating pressure $p$ and $ZN/p$ against Table 26.3 to keep a safe margin above film breakdown *(Khurmi Ch. 26, pp. 976-977)*:[^table263]

| Machinery | Bearing | Max $p$ (N/mm²) | $Z$ (kg/m·s) | Operating $ZN/p$ | $c/d$ | $l/d$ |
|---|---|---|---|---|---|---|
| Four-stroke gas and oil engines | Main | 5 to 8.5 | 0.02 | 2.8 | 0.001 | 0.6 to 2 |
| Reciprocating pumps, compressors | Main | 1.75 | 0.03 | 4.2 | 0.001 | 1 to 2.2 |
| Railway cars | Axle | 3.5 | 0.10 | 7 | 0.001 | 1.8 to 2 |
| Steam turbines | Main | 0.7 to 2 | 0.002 to 0.016 | 14 | 0.001 | 1 to 2 |
| Generators, motors, centrifugal pumps | Rotor | 0.7 to 1.4 | 0.025 | 28 | 0.0013 | 1 to 2 |
| Transmission shafts (heavy) | Main | 1.05 | 0.025 to 0.060 | 2.1 | 0.001 | 2 to 3 |
| Machine tools | Main | 2.1 | 0.04 | 0.14 | 0.001 | 1 to 4 |
| Rolling mills | Main | 21 | 0.05 | 1.4 | 0.0015 | 1 to 1.5 |

The pressure at which the hydrodynamic film ruptures and metal-to-metal contact starts is the **critical pressure** *(Khurmi Ch. 26, p. 977)*:

$$p_{\text{crit}} = \frac{ZN}{4.75 \times 10^{6}}\left(\frac{d}{c}\right)\left(\frac{l}{d + l}\right)\ \text{N/mm}^2$$

The **Sommerfeld number** combines the bearing characteristic number with the square of the inverse clearance ratio. Two unit conventions appear on the board exam:

1. **Khurmi SI mixed-unit form** *(Khurmi Ch. 26, p. 977)*: with $Z$ in kg/m·s, $N$ in r.p.m. and $p$ in N/mm², the design benchmark is
   $$\frac{ZN}{p}\left(\frac{d}{c}\right)^2 = 14.3 \times 10^{6}$$
2. **Dimensionless Faires / Shigley / Llovido form** *(Llovido Sec. R, p. 78)*: with consistent units ($\mu$ in reyns or Pa·s, $n_s$ in rps, $p$ in psi or Pa),
   $$S = \frac{\mu\,n_s}{p}\left(\frac{r}{c_r}\right)^2 = \frac{\mu\,n_s}{p}\left(\frac{D}{c_d}\right)^2$$
   Note that converting Khurmi's $14.3 \times 10^6$ by dividing by $60 \times 10^6$ gives $S = 0.238$, right in the middle of standard hydrodynamic chart designs.

> [!tip] Quick fact
> Keep the two unit worlds separate: **Khurmi / McKee** uses $Z$ (kg/m·s), $N$ (r.p.m.), $p$ (N/mm²), diametral $c$ and Sommerfeld $= 14.3 \times 10^6$. **Petroff / AERC / Llovido** uses $\mu$ (reyns or Pa·s), $n_s$ (rps), $p$ (psi or Pa) and radial $c_r$.

> [!example] Worked Example 1. Safe load from the Sommerfeld number (Khurmi Example 26.6)
> A journal bearing 60 mm in diameter and 90 mm long runs at 450 r.p.m. The oil has $Z = 0.06\ \text{kg/m·s}$ and the diametral clearance is 0.1 mm. Find the safe load. *(Khurmi Ch. 26, p. 984)*
>
> **Basis.** Khurmi design Sommerfeld number $= 14.3 \times 10^6$ with $Z$ in kg/m·s, $N$ in r.p.m. and $p$ in N/mm².
>
> **1. Bearing pressure from the Sommerfeld number**
>
> $$\frac{ZN}{p}\left(\frac{d}{c}\right)^2 = 14.3 \times 10^6$$
>
> $$\frac{0.06 \times 450}{p}\left(\frac{60}{0.1}\right)^2 = 14.3 \times 10^6$$
>
> $$\frac{9.72 \times 10^6}{p} = 14.3 \times 10^6 \implies p = 0.6797\ \text{N/mm}^2$$
>
> **2. Safe radial load**
>
> $$W = p\,l\,d = (0.6797\ \text{N/mm}^2)(90\ \text{mm})(60\ \text{mm}) = 3670.5\ \text{N}$$
>
> > [!success] Answer
> > Safe load $W \approx \mathbf{3670\ \text{N}}$ (the textbook rounds $p$ to 0.68 N/mm² and prints 3672 N).

> [!example] Worked Example 2. Petroff's equation in US customary units (Board-format example on AERC / Llovido relations)
> A full journal bearing has a 3.0 in. journal diameter, 4.5 in. length and 0.0015 in. radial clearance. It supports a 1200 lbf radial load at 1200 r.p.m. using an oil of viscosity $\mu = 2.5 \times 10^{-6}\ \text{reyn}$ (17.25 cP). Using Petroff's equation, find (a) the bearing pressure and dimensionless Sommerfeld number, (b) the frictional torque, (c) the coefficient of friction and (d) the friction horsepower loss. *(AERC Day 34, pp. 5-6; Llovido Sec. R, pp. 77-78)*
>
> **Basis.** Concentric Petroff model with $r = D/2 = 1.5\ \text{in.}$, $n_s = N/60 = 20\ \text{rps}$, $1\ \text{hp} = 33\,000\ \text{ft·lbf/min}$.
>
> **1. Bearing pressure and dimensionless Sommerfeld number**
>
> $$p = \frac{W}{L\,D} = \frac{1200\ \text{lbf}}{(4.5\ \text{in.})(3.0\ \text{in.})} = 88.89\ \text{psi}$$
>
> $$S = \frac{\mu\,n_s}{p}\left(\frac{r}{c_r}\right)^2 = \frac{(2.5 \times 10^{-6}\ \text{lbf·s/in}^2)(20\ \text{s}^{-1})}{88.89\ \text{lbf/in}^2}\left(\frac{1.5\ \text{in.}}{0.0015\ \text{in.}}\right)^2 = 0.5625$$
>
> **2. Frictional torque**
>
> $$T_f = \frac{4\pi^2 \mu\,r^3 L\,n_s}{c_r} = \frac{4\pi^2 (2.5 \times 10^{-6})(1.5)^3(4.5)(20)}{0.0015} = 19.99\ \text{lbf·in.}$$
>
> **3. Coefficient of friction**
>
> $$f = 2\pi^2 \left(\frac{\mu\,n_s}{p}\right)\left(\frac{r}{c_r}\right) = 2\pi^2\left(\frac{2.5 \times 10^{-6} \times 20}{88.89}\right)(1000) = 0.01110$$
>
> Check: $T_f = f W r = (0.01110)(1200)(1.5) = 19.99\ \text{lbf·in.}$
>
> **4. Friction power loss**
>
> $$\text{hp} = \frac{2\pi\,T_f\,N}{12 \times 33\,000} = \frac{2\pi(19.99\ \text{lbf·in.})(1200\ \text{rpm})}{396\,000} = 0.3805\ \text{hp}$$
>
> > [!success] Answer
> > $p = \mathbf{88.89\ \text{psi}}$, $S = \mathbf{0.5625}$, $T_f = \mathbf{19.99\ \text{lbf·in.}}$, $f = \mathbf{0.0111}$, power loss $= \mathbf{0.381\ \text{hp}}$.

## 7. Heat balance and journal bearing design procedure

Every watt of friction power sheared inside the oil film turns directly into heat. That heat must flow outward from the hot oil film ($t_0$), through the metal housing to its outer surface ($t_b$), and then into the surrounding room air ($t_a$) by convection and radiation. If friction generates heat faster than the housing can shed it, the oil temperature climbs until the viscosity drops too low and the film breaks down. At that point, the designer must either enlarge the bearing, improve airflow or pump chilled oil through the clearance to carry off the excess heat.

### 7.1 Heat generated and heat dissipated

The rate of heat generation equals the mechanical power lost to friction *(Khurmi Ch. 26, pp. 977-978)*:

$$Q_g = \mu\,W\,V\ \text{(W)} \qquad W = p\,l\,d \qquad V = \frac{\pi d N}{60}\ \ (d\ \text{in m})$$

At steady thermal equilibrium, heat leaves the housing into ambient air. Because the outer surface area of a bearing housing is roughly proportional to the bearing's projected area $A = l\,d$, Lasche's empirical relation writes the natural heat dissipation rate with $l$ and $d$ in **metres** *(Khurmi Ch. 26, p. 978)*:

$$Q_d = C\,A\,(t_b - t_a) = C\,l\,d\,(t_b - t_a)\ \text{(W)}$$

> [!info] Heat dissipation coefficient C (Lasche)
> - **Unventilated bearing** (still air): $C = \mathbf{140\ \text{to}\ 420\ \text{W/m}^2\cdot{}^\circ\text{C}}$.
> - **Well-ventilated bearing** (moving air): $C = \mathbf{490\ \text{to}\ 1400\ \text{W/m}^2\cdot{}^\circ\text{C}}$.
>
> *(Khurmi Ch. 26, p. 978)*

> [!info] Temperature rules and artificial cooling
> - The bearing housing surface temperature sits roughly **midway** between oil film temperature $t_0$ and ambient air $t_a$:
>   $$t_b - t_a = \frac{1}{2}(t_0 - t_a)$$
> - Keep the **oil film temperature $t_0 \le 60\ ^\circ\text{C}$** in general machinery so viscosity stays safe (up to **82 °C** is permitted in steam turbines).
> - When $Q_g > Q_d$, cool the bearing with water coils or circulating oil. Mass flow rate of cooling oil $m$ (kg/s) for an oil temperature rise $\Delta t$:
>   $$Q_t = m\,S\,\Delta t \qquad (S = \mathbf{1840\ \text{to}\ 2100\ \text{J/kg}\cdot{}^\circ\text{C}})$$
>
> *(Khurmi Ch. 26, pp. 978-979)*

![[15.10-13-heat-balance.webp|460]]
*Thermal path from oil film ($t_0$) through bearing housing ($t_b$) to ambient air ($t_a$), with excess heat removed by cooling oil. (Khurmi Ch. 26, p. 978)*

> [!tip] Quick fact
> In $Q_d = C\,l\,d\,(t_b - t_a)$, always convert $l$ and $d$ to **metres** and take $(t_b - t_a) = \tfrac{1}{2}(t_0 - t_a)$. Using mm² or forgetting the factor of $\tfrac{1}{2}$ is the top board-exam trap in thermal bearing problems.

### 7.2 Step-by-step design procedure

Given radial load $W$, journal diameter $d$ and rotational speed $N$ *(Khurmi Ch. 26, p. 979)*:

1. Select $l/d$ from Table 26.3 and compute bearing length $l$.
2. Compute projected pressure $p = W/(l\,d)$ and verify it stays below the limit in Table 26.3.
3. Choose an SAE oil (Table 26.2) and an operating oil film temperature $t_0$ (typically 26.5 to 60 °C; 82 °C maximum).
4. Compute $ZN/p$ at $t_0$ and confirm it exceeds $3K$ (or $15K$ for heavy impact) using Table 26.3.
5. Select clearance ratio $c/d$ from Table 26.3.
6. Compute friction coefficient $\mu$ from McKee's equation.
7. Compute heat generated $Q_g = \mu W V$.
8. Compute heat dissipated $Q_d = C\,l\,d\,(t_b - t_a)$.
9. Check thermal balance. If $Q_g > Q_d$, either adjust $t_0$ or bearing dimensions, or provide **artificial cooling** for $Q_g - Q_d$.

> [!example] Worked Example 3. Journal bearing design with cooling oil (Khurmi Example 26.1)
> Design a centrifugal pump journal bearing carrying $W = 20\,000\ \text{N}$ at $N = 900\ \text{r.p.m.}$ using SAE 10 oil ($Z = 0.017\ \text{kg/m·s}$ at $55\ ^\circ\text{C}$), ambient air $15.5\ ^\circ\text{C}$, maximum allowable pressure $1.5\ \text{N/mm}^2$ and $C = 1232\ \text{W/m}^2\cdot{}^\circ\text{C}$. Find the cooling oil required if its temperature rise is limited to $10\ ^\circ\text{C}$ ($S = 1900\ \text{J/kg}\cdot{}^\circ\text{C}$). *(Khurmi Ch. 26, pp. 979-980)*
>
> **Basis.** Take journal diameter $d = 100\ \text{mm}$, $l/d = 1.6$ and $c/d = 0.0013$ from Table 26.3 for centrifugal pumps.
>
> **1. Length and bearing pressure**
>
> $$l = 1.6 \times 100\ \text{mm} = 160\ \text{mm}$$
>
> $$p = \frac{W}{l\,d} = \frac{20\,000\ \text{N}}{(160\ \text{mm})(100\ \text{mm})} = 1.25\ \text{N/mm}^2 < 1.5\ \text{N/mm}^2\ \text{(safe)}$$
>
> **2. Hydrodynamic film check**
>
> $$\frac{ZN}{p} = \frac{(0.017)(900)}{1.25} = 12.24$$
>
> Table 26.3 gives operating $ZN/p = 28$ for pumps, so $K = 28/3 = 9.33$. Because $12.24 > 9.33$, a hydrodynamic film forms.
>
> **3. Friction coefficient** ($d/c = 1/0.0013 = 769.2$)
>
> $$\mu = \frac{33}{10^8}(12.24)(769.2) + 0.002 = 0.00311 + 0.002 = 0.00511$$
>
> **4. Heat generated**
>
> $$V = \frac{\pi(0.10\ \text{m})(900\ \text{rpm})}{60} = 4.712\ \text{m/s}$$
>
> $$Q_g = \mu W V = (0.00511)(20\,000\ \text{N})(4.712\ \text{m/s}) = 481.3\ \text{W}$$
>
> **5. Heat dissipated**
>
> $$t_b - t_a = \frac{1}{2}(55 - 15.5) = 19.75\ ^\circ\text{C}$$
>
> $$Q_d = C\,l\,d\,(t_b - t_a) = (1232)(0.16\ \text{m})(0.10\ \text{m})(19.75\ ^\circ\text{C}) = 389.3\ \text{W}$$
>
> **6. Artificial cooling oil required**
>
> $$Q_{\text{excess}} = Q_g - Q_d = 481.3 - 389.3 = 92.0\ \text{W}$$
>
> $$m = \frac{Q_{\text{excess}}}{S\,\Delta t} = \frac{92.0\ \text{J/s}}{(1900\ \text{J/kg}\cdot{}^\circ\text{C})(10\ ^\circ\text{C})} = 0.00484\ \text{kg/s} = 0.291\ \text{kg/min}$$
>
> > [!success] Answer
> > $d = \mathbf{100\ \text{mm}}$, $l = \mathbf{160\ \text{mm}}$; $Q_g = \mathbf{481.3\ \text{W}}$, $Q_d = \mathbf{389.3\ \text{W}}$; cooling oil $= \mathbf{0.291\ \text{kg/min}}$ (book rounds $\mu$ to 0.0051 and prints $Q_g = 480.7\ \text{W}$, $m = 0.288\ \text{kg/min}$).

> [!example] Worked Example 4. Artificial cooling and oil mass (Khurmi Example 26.3)
> A full journal bearing 50 mm in diameter and 100 mm long carries $p = 1.4\ \text{N/mm}^2$ at 900 r.p.m. with $d/c = 1000$, $Z = 0.011\ \text{kg/m·s}$ at $t_0 = 75\ ^\circ\text{C}$, room air $t_a = 35\ ^\circ\text{C}$, unventilated housing, oil temperature rise $10\ ^\circ\text{C}$ and $S = 1850\ \text{J/kg}\cdot{}^\circ\text{C}$. Find the artificial cooling needed and the oil circulation mass. *(Khurmi Ch. 26, pp. 981-982)*
>
> **Basis.** Unventilated housing takes midpoint $C = 280\ \text{W/m}^2\cdot{}^\circ\text{C}$.
>
> **1. Friction coefficient**
>
> $$\mu = \frac{33}{10^8}\left(\frac{0.011 \times 900}{1.4}\right)(1000) + 0.002 = 0.00233 + 0.002 = 0.00433$$
>
> **2. Heat generated**
>
> $$W = p\,l\,d = (1.4\ \text{N/mm}^2)(100\ \text{mm})(50\ \text{mm}) = 7000\ \text{N}$$
>
> $$V = \frac{\pi(0.05\ \text{m})(900\ \text{rpm})}{60} = 2.356\ \text{m/s}$$
>
> $$Q_g = (0.00433)(7000\ \text{N})(2.356\ \text{m/s}) = 71.5\ \text{W}$$
>
> **3. Heat dissipated**
>
> $$t_b - t_a = \frac{1}{2}(75 - 35) = 20\ ^\circ\text{C}$$
>
> $$Q_d = (280)(0.10\ \text{m})(0.05\ \text{m})(20\ ^\circ\text{C}) = 28.0\ \text{W}$$
>
> **4. Artificial cooling and oil flow**
>
> $$Q_{\text{cool}} = Q_g - Q_d = 71.5 - 28.0 = 43.5\ \text{W}$$
>
> Sizing oil for the full generated heat (Khurmi's convention for part 2):
>
> $$m = \frac{71.5\ \text{J/s}}{(1850\ \text{J/kg}\cdot{}^\circ\text{C})(10\ ^\circ\text{C})} = 0.00386\ \text{kg/s} = 0.232\ \text{kg/min}$$
>
> (If sized only for excess heat $43.5\ \text{W}$, $m = 0.141\ \text{kg/min}$.)
>
> > [!success] Answer
> > Artificial cooling $= \mathbf{43.5\ \text{W}}$; circulating oil $= \mathbf{0.232\ \text{kg/min}}$ (based on full $Q_g = 71.5\ \text{W}$ per textbook).

> [!example] Worked Example 5. Power wasted in friction (Khurmi Example 26.4)
> A 150 mm shaft carries 10 kN at 1500 r.p.m. in a bearing 1.5 times as long as its diameter. Diametral clearance is 0.15 mm and $Z = 0.011\ \text{kg/m·s}$. Find the power wasted in friction. *(Khurmi Ch. 26, pp. 982-983)*
>
> **Basis.** McKee equation with $k = 0.002$ ($l/d = 1.5$).
>
> **1. Length and pressure**
>
> $$l = 1.5 \times 150\ \text{mm} = 225\ \text{mm}$$
>
> $$p = \frac{10\,000\ \text{N}}{(225\ \text{mm})(150\ \text{mm})} = 0.2963\ \text{N/mm}^2$$
>
> **2. Friction coefficient** ($d/c = 150/0.15 = 1000$)
>
> $$\mu = \frac{33}{10^8}\left(\frac{0.011 \times 1500}{0.2963}\right)(1000) + 0.002 = 0.01838 + 0.002 = 0.02038$$
>
> **3. Power wasted**
>
> $$V = \frac{\pi(0.15\ \text{m})(1500\ \text{rpm})}{60} = 11.78\ \text{m/s}$$
>
> $$P = \mu W V = (0.02038)(10\,000\ \text{N})(11.78\ \text{m/s}) = 2401\ \text{W} = 2.40\ \text{kW}$$
>
> > [!success] Answer
> > Power wasted $= \mathbf{2.40\ \text{kW}}$ (the textbook rounds $\mu$ to 0.02 and prints 2.356 kW).[^ex264]

> [!example] Worked Example 6. Maximum safe speed (Khurmi Example 26.5)
> A journal bearing 80 mm long supports 2800 N on a 50 mm shaft. The **radial** clearance is 0.05 mm and $Z = 0.021\ \text{kg/m·s}$. If the bearing dissipates 80 W, find the maximum safe speed. *(Khurmi Ch. 26, pp. 983-984)*
>
> **Basis.** Thermal equilibrium $Q_g(N) = Q_d = 80\ \text{W}$; convert radial clearance to diametral clearance $c = 2c_1$.
>
> **1. Clearance and bearing pressure**
>
> $$c = 2(0.05\ \text{mm}) = 0.10\ \text{mm} \implies \frac{d}{c} = \frac{50}{0.10} = 500$$
>
> $$p = \frac{2800\ \text{N}}{(80\ \text{mm})(50\ \text{mm})} = 0.70\ \text{N/mm}^2$$
>
> **2. Friction coefficient as a function of $N$**
>
> $$\mu = \frac{33}{10^8}\left(\frac{0.021\,N}{0.70}\right)(500) + 0.002 = 4.95 \times 10^{-6}\,N + 0.002$$
>
> **3. Thermal balance quadratic**
>
> $$W V = (2800\ \text{N})\frac{\pi(0.05\ \text{m})N}{60} = 7.330\,N\ \text{W}$$
>
> $$Q_g = (4.95 \times 10^{-6}\,N + 0.002)(7.330\,N) = 80$$
>
> $$3.629 \times 10^{-5}\,N^2 + 0.01466\,N - 80 = 0$$
>
> $$N = \frac{-0.01466 + \sqrt{(0.01466)^2 + 4(3.629 \times 10^{-5})(80)}}{2(3.629 \times 10^{-5})} = 1296.5\ \text{r.p.m.}$$
>
> > [!success] Answer
> > Maximum safe speed $N \approx \mathbf{1297\ \text{r.p.m.}}$ (book prints 1295 r.p.m. from intermediate rounding).

> [!example] Worked Example 7. Philippine board-style bearing sizing problems (AERC Day 34, p. 7)
> Solve the three board-review journal bearing problems:
> (a) Two engine main bearings (each 152 mm diameter, 280 mm long) support a 4400 kg load midway between them. Find the bearing pressure in kPa.
> (b) A bearing whose shaft rotates at 500 r.p.m. has a friction loss of 15 kW under a 30 kN load with $\mu = 0.14$. Find the bearing diameter.
> (c) A bearing carries 20 kN at a unit load of 550 kPa, with diametral clearance ratio $c/d = 0.0012$ and diametral clearance $c = 0.120\ \text{mm}$. Find the journal length. *(AERC Day 34, p. 7)*
>
> **Basis.** $g = 9.81\ \text{m/s}^2$; symmetric load splits equally across two bearings; $P = \mu W V$.
>
> **1. Part (a): Engine main bearing pressure**
>
> $$W_{\text{each}} = \frac{1}{2}(4400\ \text{kg})(9.81\ \text{m/s}^2) = 21\,582\ \text{N}$$
>
> $$p = \frac{W_{\text{each}}}{l\,d} = \frac{21\,582\ \text{N}}{(0.280\ \text{m})(0.152\ \text{m})} = 507\,100\ \text{Pa} = 507.1\ \text{kPa}$$
>
> **2. Part (b): Bearing diameter from friction loss**
>
> $$P = \mu\,W\,\frac{\pi d N}{60} \implies d = \frac{60\,P}{\mu\,W\,\pi\,N}$$
>
> $$d = \frac{60(15\,000\ \text{W})}{(0.14)(30\,000\ \text{N})(\pi)(500\ \text{rpm})} = 0.13642\ \text{m} = 136.42\ \text{mm}$$
>
> **3. Part (c): Journal length from clearance ratio and unit load**
>
> $$d = \frac{c}{c/d} = \frac{0.120\ \text{mm}}{0.0012} = 100\ \text{mm}$$
>
> $$l = \frac{W}{p\,d} = \frac{20\,000\ \text{N}}{(0.550\ \text{N/mm}^2)(100\ \text{mm})} = 363.64\ \text{mm}$$
>
> > [!success] Answer
> > (a) $\mathbf{507\ \text{kPa}}$; (b) $\mathbf{136.42\ \text{mm}}$; (c) $\mathbf{363.64\ \text{mm}}$.

## 8. Bearing housings and cap design

A bearing liner needs a rigid cast-iron housing to anchor it to the machine frame and hold its bore aligned with the shaft. On light line shafts, a simple one-piece block works, because the shaft can be slid in from the end. On heavy shafts carrying gears, pulleys or crank throws, you cannot thread the shaft endwise through a solid hole, so the housing is split horizontally into a **plummer block** (pedestal bearing) with a removable top cap held down by bolts. Thin shims placed between the cap and base let mechanics tighten the clearance after years of wear without replacing the entire casting.

> [!info] Three common bearing housings
> - **Solid bearing**: a single cast-iron block with a bored shaft hole, a sole plate with two bolt holes and an oil hole on top. It offers **no wear adjustment**, and the shaft must be inserted **endwise**. Used only for light loads and moderate speeds.
> - **Bushed bearing**: a solid housing fitted with a replaceable **brass or gun-metal bush** (driving fit in the casting, running fit on the shaft). Grub screws prevent the bush from spinning in high-power service.
> - **Split bearing (plummer block)**: used for high speed and heavy loads. It consists of a cast-iron base, two-half **brasses** (gun metal or phosphor bronze) and a bolted cap. Removing thin **shims** between the cap and base takes up wear. Flanges on the brasses stop axial sliding, while **snugs** (projections) or octagonal outer seats keep the brasses from rotating inside the block.
>
> *(Khurmi Ch. 26, pp. 984-986)*

![[15.10-08-plummer-block.webp|440]]
*Fig. 26.11. Split bearing or plummer block with base, split brasses, cap and holding-down bolts. (Khurmi Ch. 26, p. 985)*

### 8.1 Bearing cap and holding-down bolts

Under downward loads, the base supports the shaft and the cap only keeps dirt out and retains the top brass. When a reversing or upward load pushes directly against the cap (as in a double-acting steam engine or a split connecting-rod big end), the cap and its bolts must carry the full load $W$. The cap is modeled as a **simply supported beam** spanning the bolt center distance $a$ with central load $W$, while the bolts carry tension sized **33% above** the nominal share $W/n$ to cover initial tightening tension (see [[Screws and Fasteners]]) and dynamic shock *(Khurmi Ch. 26, pp. 986-987)*.

![[15.10-09-bearing-cap.webp|300]]
*Fig. 26.13. Bearing cap modeled as a simply supported beam of span $a$ and thickness $t$. (Khurmi Ch. 26, p. 986)*

> [!info] Bearing cap and bolt formulas
> - Maximum bending moment: $M = \dfrac{W a}{4}$; rectangular section modulus: $Z = \dfrac{l t^2}{6}$.
> - Bending stress $\sigma_b = \dfrac{M}{Z} = \dfrac{3 W a}{2 l t^2}$, giving cap thickness:
>   $$t = \sqrt{\frac{3 W a}{2\,l\,\sigma_b}}$$
>   If an oil hole of diameter $d_o$ passes through the cap centerline, replace $l$ with $(l - d_o)$.
> - Cap stiffness (central deflection): $\delta = \dfrac{W a^3}{4 E l t^3}$, limited to about **0.025 mm** so the cap does not distort the oil film.
> - Holding-down bolts ($n$ bolts, core diameter $d_c$, allowable tensile stress $\sigma_t$):
>   $$\frac{\pi}{4}\,d_c^2\,\sigma_t = \frac{4}{3}\,\frac{W}{n}$$
>
> *(Khurmi Ch. 26, pp. 986-987)*

### 8.2 Oil grooves

Oil grooves distribute lubricant along the bearing length and act as small reservoirs during starting and slow-speed operation, when the hydrodynamic wedge is weak. **Never cut an oil groove through the high-pressure load zone**, because a groove vents the pressurized oil film to low pressure and destroys load capacity. Cut axial grooves in the **unloaded region** at right angles to the load line, keep them shallow and narrow, and **chamfer all groove and parting-line edges** so sharp corners cannot scrape oil off the journal *(Khurmi Ch. 26, p. 987)*.

![[15.10-15-oil-groove-and-tilting-pad.webp|520]]
*Left: correct axial oil groove placement with chamfered edges in the unloaded zone (Khurmi Ch. 26, p. 987). Right: pivoted-segment (tilting-pad) thrust bearing forming a converging oil wedge (Llovido Sec. R, p. 76).*

> [!tip] Quick fact
> Two high-yield plummer block rules: (1) size cap bolts for **$4W/(3n)$** (33% margin over $W/n$), and keep cap deflection **$\delta \le 0.025\ \text{mm}$**; (2) cut oil grooves only in the **unloaded zone** with chamfered edges, and omit circumferential or diagonal grooves across the load zone.

> [!example] Worked Example 8. Plummer block cap and bolts (Khurmi Example 26.7)
> A plummer block supports an 80 mm shaft with bearing length $l = 120\ \text{mm}$, four bolts (two per side) spaced $a = 150\ \text{mm}$ center-to-center and cap load $W = 16.5\ \text{kN}$. Allowable stresses are $\sigma_b = 15\ \text{MPa}$ for the cast-iron cap and $\sigma_t = 35\ \text{MPa}$ for the bolts, with $E = 110\ \text{kN/mm}^2$. Find the cap thickness, bolt core diameter and cap deflection. *(Khurmi Ch. 26, pp. 987-988)*
>
> **Basis.** Simply supported cap beam; bolt load factor $4/3$; deflection limit $0.025\ \text{mm}$.
>
> **1. Cap thickness**
>
> $$t = \sqrt{\frac{3 W a}{2\,l\,\sigma_b}} = \sqrt{\frac{3(16\,500\ \text{N})(150\ \text{mm})}{2(120\ \text{mm})(15\ \text{N/mm}^2)}} = \sqrt{2062.5} = 45.41\ \text{mm} \implies \text{use } \mathbf{46\ \text{mm}}$$
>
> **2. Bolt core diameter**
>
> $$\frac{\pi}{4}\,d_c^2\,(35\ \text{N/mm}^2) = \frac{4}{3}\left(\frac{16\,500\ \text{N}}{4}\right) = 5500\ \text{N}$$
>
> $$d_c = \sqrt{\frac{4(5500)}{\pi(35)}} = 14.14\ \text{mm}\ \text{(book prints 14.2 mm)}$$
>
> **3. Cap deflection check**
>
> $$\delta = \frac{W a^3}{4 E l t^3} = \frac{(16\,500\ \text{N})(150\ \text{mm})^3}{4(110 \times 10^3\ \text{N/mm}^2)(120\ \text{mm})(46\ \text{mm})^3} = 0.01084\ \text{mm} < 0.025\ \text{mm}\ \text{(safe)}$$
>
> > [!success] Answer
> > Cap thickness $t = \mathbf{46\ \text{mm}}$, bolt core diameter $d_c = \mathbf{14.2\ \text{mm}}$ and deflection $\delta = \mathbf{0.0108\ \text{mm}}$ (acceptable).

## 9. Thrust bearings

When a ship propeller pushes water aft, an equal forward axial thrust drives straight up the propeller shaft; similarly, the weight of a vertical hydroturbine rotor presses straight down on its bottom shaft end. A **thrust bearing** absorbs this axial load $W$ along the shaft axis without letting the shaft walk axially. Because centrifugal force throws oil outward across flat thrust faces and rubbing speed grows linearly with radius, plain thrust bearings are harder to lubricate than journal bearings and fail first by overheating and scoring at the outer rim.

The three sliding thrust-bearing designs are the **footstep (pivot) bearing** (where a vertical shaft end rests inside the housing), the **collar bearing** (where the shaft passes straight through with one or more forged collars) and the **pivoted-segment (tilting-pad / Michell / Kingsbury) bearing** (where pivoted shoes tilt slightly to generate a true converging hydrodynamic oil wedge, shown in Fig. 15.10-15b above) *(Khurmi Ch. 26, p. 988; Llovido Sec. R, p. 76)*.

### 9.1 Footstep or pivot bearing

Because rubbing velocity $v = \omega r$ is zero at the shaft centerline and largest at the outer radius $R$, the outer rim wears fastest. Counter-boring the shaft end (removing the slow, non-wearing center) or stacking a **pile of alternating steel and bronze discs** prevents seizure: if one interface sticks, the shaft continues turning on the next disc. Standard design assumes **uniform bearing pressure** $p$ over the contact face *(Khurmi Ch. 26, pp. 988-990)*.

![[15.10-10-footstep-bearing.webp|440]]
*Fig. 26.14. Footstep bearings: (a) counter-bored shaft end, (b) pile of alternating steel and bronze discs. (Khurmi Ch. 26, p. 989)*

Integrating the friction torque $dT = \mu\,(p\,2\pi\rho\,d\rho)\,\rho$ from inner radius $r$ to outer radius $R$ yields the $\frac{2}{3}$ uniform-pressure torque formula:

> [!info] Footstep bearing formulas (uniform pressure)
> - **Solid flat end** ($r = 0$): $p = \dfrac{W}{\pi R^2}$, $\quad T = \dfrac{2}{3}\,\mu W R$.
> - **Counter-bored end** (bore radius $r$): $p = \dfrac{W}{\pi(R^2 - r^2)}$, $\quad T = \dfrac{2}{3}\,\mu W\,\dfrac{R^3 - r^3}{R^2 - r^2}$.
> - **Power lost in friction**: $P = \dfrac{2\pi N T}{60}\ \text{W}$ (with $T$ in N·m).
> - **Design limits**: $\mu \approx \mathbf{0.015}$. For rubbing speeds 15 to 60 m/min, $p V \le 42$ ($p$ in N/mm², $V$ in m/min); above 60 m/min, $p \le 0.7\ \text{N/mm}^2$; intermittent service up to $10.5\ \text{N/mm}^2$; very slow speed up to $14\ \text{N/mm}^2$.
>
> *(Khurmi Ch. 26, pp. 989-990)*

> [!example] Worked Example 9. Counter-bored footstep bearing (Khurmi Example 26.8)
> A vertical shaft 150 mm in diameter rests in a footstep bearing and is counter-bored with a 50 mm central hole. Allowable uniform pressure is $p = 0.8\ \text{N/mm}^2$, speed is 100 r.p.m. and $\mu = 0.015$. Find the load supported, power lost in friction and heat generated per minute. *(Khurmi Ch. 26, pp. 991-992)*
>
> **Basis.** Uniform pressure; $R = 75\ \text{mm}$, $r = 25\ \text{mm}$.
>
> **1. Axial load supported**
>
> $$A = \pi(R^2 - r^2) = \pi(75^2 - 25^2) = 15\,708\ \text{mm}^2$$
>
> $$W = p A = (0.8\ \text{N/mm}^2)(15\,708\ \text{mm}^2) = 12\,566\ \text{N}$$
>
> **2. Frictional torque and power lost**
>
> $$T = \frac{2}{3}\,\mu W\,\frac{R^3 - r^3}{R^2 - r^2} = \frac{2}{3}(0.015)(12\,566\ \text{N})\frac{75^3 - 25^3}{75^2 - 25^2} = 10\,210\ \text{N·mm} = 10.21\ \text{N·m}$$
>
> $$P = \frac{2\pi N T}{60} = \frac{2\pi(100\ \text{rpm})(10.21\ \text{N·m})}{60} = 106.9\ \text{W} = 0.107\ \text{kW}$$
>
> **3. Heat generated**
>
> $$H = (0.1069\ \text{kJ/s})(60\ \text{s/min}) = 6.42\ \text{kJ/min}$$
>
> > [!success] Answer
> > $W = \mathbf{12.57\ \text{kN}}$ (book prints 12 568 N), $P = \mathbf{0.107\ \text{kW}}$ and heat $= \mathbf{6.42\ \text{kJ/min}}$.

### 9.2 Collar bearing

A **collar bearing** lets a horizontal or vertical shaft pass straight through while one or more integral collars press against stationary bearing rings. Splitting the thrust $W$ across $n$ collars lowers the unit pressure on each face without changing the total friction torque. Standard collar proportions: outer diameter $D = \mathbf{1.4\ \text{to}\ 1.8\,d}$, collar thickness $= \mathbf{d/6}$ and axial gap between collars $= \mathbf{d/3}$ *(Khurmi Ch. 26, p. 990)*.

![[15.10-11-collar-bearing.webp|440]]
*Fig. 26.15. Multi-collar thrust bearing on a through-shaft. (Khurmi Ch. 26, p. 991)*

> [!info] Collar bearing formulas (uniform pressure)
> - Bearing pressure across $n$ collars: $p = \dfrac{W}{n\,\pi(R^2 - r^2)}$.
> - Total frictional torque: $T = \dfrac{2}{3}\,\mu W\,\dfrac{R^3 - r^3}{R^2 - r^2}$ (independent of $n$ for a given total thrust $W$).
> - Power lost: $P = \dfrac{2\pi N T}{60}\ \text{W}$.
> - Friction coefficient: $\mu \approx \mathbf{0.03\ \text{to}\ 0.05}$.
>
> *(Khurmi Ch. 26, pp. 990-991)*

> [!tip] Quick fact
> Adding more collars reduces **bearing pressure** ($p \propto 1/n$) so the oil film survives, while leaving **frictional torque** unchanged for a given thrust $W$. Always round the required number of collars $n$ **up** to the next whole integer.

> [!example] Worked Example 10. Marine propeller shaft collar bearing (Khurmi Example 26.10)
> A 300 mm marine propeller shaft carries an axial thrust of 200 kN at 75 r.p.m. with $\mu = 0.05$ and uniform pressure $p = 0.3\ \text{N/mm}^2$. Find the number of collars, power lost in friction and heat generated per minute. *(Khurmi Ch. 26, pp. 992-993)*
>
> **Basis.** Take collar outer diameter $D = 1.4\,d = 420\ \text{mm}$, so $R = 210\ \text{mm}$ and $r = 150\ \text{mm}$.
>
> **1. Number of collars**
>
> $$p = \frac{W}{n\,\pi(R^2 - r^2)} \implies n = \frac{200\,000\ \text{N}}{(0.3\ \text{N/mm}^2)\,\pi\,(210^2 - 150^2)\ \text{mm}^2} = 9.82 \implies \text{use } \mathbf{10\ \text{collars}}$$
>
> **2. Frictional torque and power lost**
>
> $$T = \frac{2}{3}(0.05)(200\,000\ \text{N})\frac{210^3 - 150^3}{210^2 - 150^2} = 1.817 \times 10^6\ \text{N·mm} = 1817\ \text{N·m}$$
>
> $$P = \frac{2\pi(75\ \text{rpm})(1817\ \text{N·m})}{60} = 14\,270\ \text{W} = 14.27\ \text{kW}$$
>
> **3. Heat generated**
>
> $$H = (14.27\ \text{kJ/s})(60\ \text{s/min}) = 856.1\ \text{kJ/min}$$
>
> > [!success] Answer
> > $\mathbf{10\ \text{collars}}$, power lost $= \mathbf{14.27\ \text{kW}}$ and heat generated $= \mathbf{856\ \text{kJ/min}}$.

## 10. Self-checks

> [!question]- 1. What separates a hydrodynamic bearing from a hydrostatic bearing?
> > [!success]- Answer
> > In a hydrodynamic bearing, journal rotation drags oil into a converging wedge and creates its own pressure. In a hydrostatic bearing, an external pump supplies pressurized oil, so the bearing floats a load even at zero speed.

> [!question]- 2. Why does only the converging half of a journal bearing film support load?
> > [!success]- Answer
> > In the converging half, viscous oil is forced into a narrowing gap, which raises fluid pressure. In the diverging half, the gap widens, pressure falls to atmospheric or cavitates, and no upward load support is produced.

> [!question]- 3. Why is babbit applied as a thin 0.05 to 0.15 mm layer on a steel shell instead of being cast as a thick solid bush?
> > [!success]- Answer
> > Babbit has poor fatigue and compressive strength on its own, so a thick casting cracks and extrudes under firing loads. Bonding a thin babbit layer to a rigid steel shell keeps babbit's conformability and embeddability while borrowing compressive and fatigue strength from the steel.

> [!question]- 4. A journal bearing operates with $ZN/p$ below its bearing modulus $K$. What happens physically?
> > [!success]- Answer
> > The bearing enters the unstable boundary-lubrication branch: the thick oil film ruptures, metal touches metal, friction and heat surge, oil thins further, and rapid wear or seizure follows. Design for $ZN/p \ge 3K$ (or $15K$ under impact).

> [!question]- 5. A problem states the radial clearance is 0.05 mm. What value goes into McKee's equation for $c$?
> > [!success]- Answer
> > Use the diametral clearance $c = 2c_1 = 0.10\ \text{mm}$. Plugging the radial clearance into $d/c$ doubles the hydrodynamic friction term.

> [!question]- 6. Where should axial oil grooves be cut in a split journal bearing, and why must their edges be chamfered?
> > [!success]- Answer
> > Cut axial grooves only in the unloaded region at right angles to the load line, never in the high-pressure load zone (where a groove would vent pressure and break the film). Chamfered edges stop the groove wall from scraping oil off the spinning journal.

> [!question]- 7. If $Q_g > Q_d$ in a journal bearing thermal check, what are the engineering fixes?
> > [!success]- Answer
> > Either redesign (raise the operating oil temperature slightly within the 60 °C limit, use a larger bearing or improve housing ventilation) or supply artificial cooling via water coils or circulating oil sized for $Q_g - Q_d$.

> [!question]- 8. Why does adding more collars to a propeller thrust bearing leave the frictional torque unchanged?
> > [!success]- Answer
> > The uniform-pressure torque $T = \tfrac{2}{3}\mu W (R^3 - r^3)/(R^2 - r^2)$ depends on total thrust $W$ and the collar radii, not on the number of collars $n$. Extra collars spread $W$ over a larger area and reduce unit pressure $p$.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Clearance, eccentricity and film thickness**
- **Spot it:** "diametral clearance", "eccentricity ratio", "minimum film thickness", "clearance ratio".
- **3-Minute Steps:** 1) $c = D - d$ and $c_1 = c/2$. 2) $\varepsilon = e/c_1 = 1 - h_0/c_1$. 3) If $h_0$ is omitted, take $h_0 = c/4$ ($\varepsilon = 0.50$).
- **Traps & conventions:** Radial vs. diametral clearance; $l/d < 1$ is short, $= 1$ is square and $> 1$ is long.
- **Sanity check:** $0 < \varepsilon < 1$ and $c/d$ is near $0.001$ to $0.0025$.

**Pattern 2. Friction coefficient, heat generated and power lost (McKee SI)**
- **Spot it:** "coefficient of friction", "power wasted", "heat generated per minute", $Z$ in kg/m·s.
- **3-Minute Steps:** 1) $p = W/(l\,d)$ in N/mm². 2) $\mu = 33 \times 10^{-8}(ZN/p)(d/c) + 0.002$ (or use given $\mu$). 3) $V = \pi d N/60$ with $d$ in m. 4) $Q_g = \mu W V$ in W (multiply by 60 for J/min).
- **Traps & conventions:** Convert cP to kg/m·s by dividing by 1000; convert $d$ to metres only in $V$.
- **Sanity check:** Thick-film $\mu$ lies between $0.002$ and $0.02$.

**Pattern 3. Petroff's equation and US-unit Sommerfeld number (AERC / Llovido)**
- **Spot it:** "Petroff", "reyns", "microreyns", "frictional torque", inches and psi.
- **3-Minute Steps:** 1) Convert $n_s = N/60$ (rps) and $\mu$ to reyns ($1\ \text{reyn} = 6.9 \times 10^6\ \text{cP}$). 2) $T_f = 4\pi^2 \mu r^3 L n_s / c_r$. 3) $f = 2\pi^2(\mu n_s/p)(r/c_r)$. 4) $\text{hp} = 2\pi T_f N / (12 \times 33\,000)$.
- **Traps & conventions:** Petroff uses **rps** ($n_s$) and **radial** clearance ($c_r$), unlike McKee's r.p.m. and diametral $c$.
- **Sanity check:** $T_f$ must equal $f W r$.

**Pattern 4. Thermal balance and cooling oil**
- **Spot it:** "artificial cooling", "mass of oil", "heat dissipated", "ambient temperature".
- **3-Minute Steps:** 1) $t_b - t_a = (t_0 - t_a)/2$. 2) $Q_d = C\,l\,d\,(t_b - t_a)$ with $l$, $d$ in metres. 3) Excess heat $= Q_g - Q_d$. 4) $m = Q/(S\,\Delta t)$ in kg/s (multiply by 60 for kg/min).
- **Traps & conventions:** Unventilated $C = 140$ to $420$; ventilated $C = 490$ to $1400\ \text{W/m}^2\cdot{}^\circ\text{C}$. Watch whether the problem asks for oil to carry excess heat or total $Q_g$.
- **Sanity check:** $m$ is typically a few grams per second ($0.1$ to $1.0\ \text{kg/min}$).

**Pattern 5. Safe speed or safe load**
- **Spot it:** "maximum safe speed", "safe load", "Sommerfeld number $= 14.3 \times 10^6$".
- **3-Minute Steps:** 1) Safe load: solve $(ZN/p)(d/c)^2 = 14.3 \times 10^6$ for $p$ (N/mm²), then $W = p\,l\,d$. 2) Safe speed: write $\mu(N) = aN + 0.002$ and solve quadratic $Q_g(N) = Q_d$ for positive $N$.
- **Traps & conventions:** Double radial clearance before inserting $c$ into McKee or Sommerfeld.
- **Sanity check:** Verify resulting $ZN/p$ still exceeds $3K$.

**Pattern 6. Film stability check**
- **Spot it:** "bearing modulus", "will the film hold", "$ZN/p$ against Table 26.3".
- **3-Minute Steps:** 1) Find $K = (ZN/p)_{\text{table}}/3$. 2) Compare operating $ZN/p$ against $K$, $3K$ (steady) and $15K$ (impact).
- **Traps & conventions:** $ZN/p > K$ is hydrodynamic; $ZN/p < K$ ruptures the film.
- **Sanity check:** Stable operation sits strictly to the right of minimum friction point A.

**Pattern 7. Bearing cap and bolts**
- **Spot it:** "plummer block", "cap thickness", "holding-down bolts", "cap deflection".
- **3-Minute Steps:** 1) $t = \sqrt{3Wa/(2l\sigma_b)}$. 2) $d_c = \sqrt{16W/(3\pi n\sigma_t)}$. 3) $\delta = Wa^3/(4Elt^3) \le 0.025\ \text{mm}$.
- **Traps & conventions:** Bolt load is $4W/(3n)$; subtract any oil-hole diameter from $l$.
- **Sanity check:** $\delta$ should sit cleanly below $0.025\ \text{mm}$.

**Pattern 8. Footstep and collar thrust bearings**
- **Spot it:** "pivot", "footstep", "collars", "propeller shaft thrust".
- **3-Minute Steps:** 1) $W = n\,p\,\pi(R^2 - r^2)$. 2) $T = \tfrac{2}{3}\mu W(R^3 - r^3)/(R^2 - r^2)$. 3) $P = 2\pi N T/60$. 4) Heat per minute $= 60\,P$.
- **Traps & conventions:** Solid footstep uses $T = \tfrac{2}{3}\mu W R$. Convert diameters to radii first, and round $n$ **up** to an integer.
- **Sanity check:** Torque must be less than $\mu W R$.

## Appendix A. Formula sheet

| Quantity | Formula | Units / notes |
|---|---|---|
| Newton's law of viscosity | $\tau = Z\,V/h$ | $Z$ in kg/m·s = Pa·s |
| Dynamic from kinematic | $Z = \rho\,\nu$ | $\nu$ in m²/s; $Z_{\text{cP}} = SG \times \nu_{\text{cSt}}$ |
| Saybolt to dynamic (SI / cP) | $Z = SG(0.000\,22\,S - 0.18/S)$ | kg/m·s; multiply by 1000 for cP |
| Viscosity conversions | $1\ \text{Pa·s} = 10\ \text{P} = 1000\ \text{cP}$ | $1\ \text{reyn} \approx 6.9 \times 10^6\ \text{cP} \approx 6895\ \text{Pa·s}$ |
| Oil specific gravity vs. temp | $SG_t = SG_{60} - 0.000\,35(t_{^\circ\text{F}} - 60)$ | $SG_t = SG_{15.5} - 0.000\,657(t_{^\circ\text{C}} - 15.5)$ |
| Diametral / radial clearance | $c = D - d$; $c_1 = c/2$ | $c/d = c_1/r$ |
| Eccentricity ratio | $\varepsilon = e/c_1 = 1 - h_0/c_1$ | Assumed $h_0 \approx c/4$ ($\varepsilon = 0.5$) |
| Projected bearing pressure | $p = W/(l\,d)$ | N/mm² (MPa) or psi |
| Petroff frictional torque | $T_f = \dfrac{4\pi^2 \mu\,r^3 L\,n_s}{c_r}$ | $n_s$ in rps, $c_r$ radial clearance |
| Petroff friction coefficient | $f = 2\pi^2\left(\dfrac{\mu\,n_s}{p}\right)\left(\dfrac{r}{c_r}\right)$ | Consistent SI or US units |
| Bearing characteristic number | $ZN/p$ | $Z$ kg/m·s, $N$ r.p.m., $p$ N/mm² |
| Bearing modulus margin | $ZN/p \ge 3K$ (steady); $\ge 15K$ (impact) | $K = (ZN/p)_{\text{min}}$ |
| McKee friction coefficient | $\mu = \dfrac{33}{10^8}\dfrac{ZN}{p}\dfrac{d}{c} + k$ | $k = 0.002$ for $0.75 \le l/d \le 2.8$ |
| Critical pressure | $p_{\text{crit}} = \dfrac{ZN}{4.75\times10^6}\dfrac{d}{c}\dfrac{l}{d + l}$ | N/mm² |
| Sommerfeld (Khurmi / dimensionless) | $\dfrac{ZN}{p}\left(\dfrac{d}{c}\right)^2 = 14.3\times10^6$ | Dimensionless $S = \dfrac{\mu\,n_s}{p}\left(\dfrac{r}{c_r}\right)^2$ |
| Heat generated | $Q_g = \mu W V$, $V = \pi d N/60$ | W ($d$ in m) |
| Heat dissipated | $Q_d = C\,l\,d\,(t_b - t_a)$ | W ($l, d$ in m); $t_b - t_a = \tfrac{1}{2}(t_0 - t_a)$ |
| Cooling oil flow | $Q_t = m\,S\,\Delta t$ | $S = 1840$ to $2100\ \text{J/kg}\cdot{}^\circ\text{C}$ |
| Cap thickness and deflection | $t = \sqrt{\dfrac{3Wa}{2l\sigma_b}}$; $\delta = \dfrac{Wa^3}{4Elt^3}$ | Limit $\delta \le 0.025\ \text{mm}$ |
| Cap holding-down bolts | $\dfrac{\pi}{4}\,d_c^2\,\sigma_t = \dfrac{4W}{3n}$ | 33% overload margin per bolt |
| Footstep (solid) | $T = \tfrac{2}{3}\mu W R$; $p = W/(\pi R^2)$ | $\mu \approx 0.015$ |
| Counter-bored footstep / collar | $T = \tfrac{2}{3}\mu W\dfrac{R^3 - r^3}{R^2 - r^2}$; $p = \dfrac{W}{n\pi(R^2 - r^2)}$ | Collar $\mu \approx 0.03$ to $0.05$ |
| Power lost (thrust) | $P = 2\pi N T/60$ | W ($T$ in N·m) |

## Appendix B. Board traps

1. **Contact angles**: full bearing = 360°; partial bearing = 120° (typical); fitted bearing has zero clearance ($D = d$).
2. **Hydrostatic vs. hydrodynamic**: hydrostatic bearings carry load at zero speed using an external pump; hydrodynamic bearings require shaft rotation.
3. **Bearing length classes**: short $l/d < 1$, square $l = d$, long $l/d > 1$.
4. **Minimum film thickness**: $h_0$ lies on the line of centers; take $h_0 = c/4$ if unstated.
5. **Radial clearance trap**: when a problem gives radial clearance $c_1$, double it ($c = 2c_1$) before substituting into McKee's equation or Khurmi's Sommerfeld number (Example 6).
6. **Bearing modulus $K$**: minimum-friction point on the $ZN/p$ curve; always design for at least $3K$ (and $15K$ under shock or reversing loads).
7. **Thermal trap**: $t_b - t_a = \tfrac{1}{2}(t_0 - t_a)$ and $l, d$ must be in **metres** inside $Q_d = C\,l\,d\,(t_b - t_a)$. Keep oil film $t_0 \le 60\ ^\circ\text{C}$ (82 °C max for steam turbines).
8. **Viscosity conversions**: $1\ \text{kg/m·s} = 1000\ \text{cP}$; $1\ \text{reyn} \approx 6.9 \times 10^6\ \text{cP}$. Viscosity falls as temperature rises.
9. **Material pressure limits**: babbit 7 to 14 N/mm²; gun metal 10 N/mm²; phosphor bronze 14 N/mm²; cast iron 3.5 N/mm² (up to 40 m/min).
10. **Polymer sleeves**: dry Teflon $\mu \approx 0.04$ up to 315 °C; dry nylon $\mu \approx 0.15$ up to 120 °C.
11. **Oil grooves**: cut only in the unloaded zone perpendicular to the load line with chamfered edges; cutting across the high-pressure zone breaks the oil film.
12. **Thrust friction values**: footstep $\mu \approx 0.015$; collar $\mu \approx 0.03$ to $0.05$.
13. **Uniform pressure vs. mean radius**: thrust bearing board problems use the uniform-pressure $\frac{2}{3}$ formula $T = \tfrac{2}{3}\mu W (R^3 - r^3)/(R^2 - r^2)$, not the uniform-wear mean-radius approximation $T = \mu W (R+r)/2$.
14. **Petroff vs. McKee unit split**: Petroff uses rps ($n_s$) and radial clearance ($c_r$) with dimensionless $S = (\mu n_s/p)(r/c_r)^2$; McKee uses r.p.m. ($N$) and diametral clearance ($c$) with Khurmi's $14.3 \times 10^6$.

## Appendix C. Source index

### C.1 Khurmi and Gupta Ch. 26

Printed page numbers are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 962-965 | Arts. 26.1-26.3 introduction, classification, types; Figs. 26.1-26.3 | 1, 2 |
| 965-967 | Arts. 26.4-26.8 hydrodynamic theory, assumptions, Reynolds' conditions, wedge and squeeze film; Figs. 26.4-26.5 | 3 |
| 967-970 | Arts. 26.9-26.10 bearing material properties and alloys; Table 26.1 | 4 |
| 970-973 | Arts. 26.11-26.12 lubricants, viscosity, units, Table 26.2, Fig. 26.6 | 5 |
| 973-977 | Arts. 26.13-26.17 geometry terms, $ZN/p$, McKee, Table 26.3, critical pressure, Sommerfeld; Figs. 26.7-26.8 | 6 |
| 977-979 | Arts. 26.18-26.19 heat generated, heat dissipated, design procedure | 7 |
| 979-984 | Examples 26.1, 26.3-26.6 (Ex. 26.2 omitted: identical method to 26.1) | 6 (Ex. 1), 7 (Ex. 3-6) |
| 984-988 | Arts. 26.20-26.24 housings, cap, bolts, oil grooves, Example 26.7; Figs. 26.9-26.13 | 8 (Ex. 8) |
| 988-993 | Arts. 26.25-26.27 thrust, footstep and collar bearings, Examples 26.8, 26.10 (Ex. 26.9 same method as 26.10); Figs. 26.14-26.15 | 9 (Ex. 9-10) |
| 993-995 | End-of-chapter exercises and objective questions | not used |

### C.2 Supplemental Philippine board-review sources

| Source | Pages | Content integrated | Pack section |
|---|---|---|---|
| AERC Day 34 (*Machine Design Day 5*) | pp. 5-7 | Reyn/poise units, Petroff torque $T_f = 4\pi^2\mu r^3 L n_s/c_r$, bearing problems 1-3 | 5, 6 (Ex. 2), 7 (Ex. 7) |
| Llovido (*Machine Design Reviewer*, Sec. R) | pp. 76-78 | Pivoted-segment thrust bearing, Saybolt cP form, $SG_t$ formula, dimensionless Sommerfeld $S$, Petroff | 5, 6 (Ex. 2), 9 |

### C.3 Figure index (all saved as `.webp` in `Images/`)

| File | Source / basis | Pack section |
|---|---|---|
| `15.10-01-radial-thrust.webp` | Khurmi Ch. 26, Fig. 26.1, p. 963 | 1 |
| `15.10-02-journal-types.webp` | Khurmi Ch. 26, Fig. 26.3, p. 964 | 2 |
| `15.10-03-wedge-film.webp` | Khurmi Ch. 26, Fig. 26.4, p. 966 | 3 |
| `15.10-04-pressure-converging.webp` | Khurmi Ch. 26, Fig. 26.5, p. 966 | 3 |
| `15.10-12-babbit-layers.webp` | Redrawn schematic from Khurmi Ch. 26, p. 968 | 4 |
| `15.10-05-viscosity-plates.webp` | Khurmi Ch. 26, Fig. 26.6, p. 971 | 5 |
| `15.10-06-journal-terms.webp` | Khurmi Ch. 26, Fig. 26.7, p. 973 | 6 |
| `15.10-14-petroff-concentric-model.webp` | Generated schematic for Petroff model (AERC Day 34 p. 6; Llovido p. 78) | 6 |
| `15.10-07-friction-vs-zn-p.webp` | Khurmi Ch. 26, Fig. 26.8, p. 975 | 6 |
| `15.10-13-heat-balance.webp` | Redrawn thermal path schematic from Khurmi Ch. 26, p. 978 | 7 |
| `15.10-08-plummer-block.webp` | Khurmi Ch. 26, Fig. 26.11, p. 985 | 8 |
| `15.10-09-bearing-cap.webp` | Khurmi Ch. 26, Fig. 26.13, p. 986 | 8 |
| `15.10-15-oil-groove-and-tilting-pad.webp` | Generated schematic for oil grooves (Khurmi p. 987) and tilting-pad thrust (Llovido p. 76) | 8, 9 |
| `15.10-10-footstep-bearing.webp` | Khurmi Ch. 26, Fig. 26.14, p. 989 | 9 |
| `15.10-11-collar-bearing.webp` | Khurmi Ch. 26, Fig. 26.15, p. 991 | 9 |

[^oil-density]: Khurmi prints $\rho_t = \rho_{15.5} - 0.000\,657\,t$ directly beneath oil density in kg/m³ (860 to 950 kg/m³). The coefficient $0.000\,657$ per °C applies to dimensionless **specific gravity** relative to 15.5 °C (matching Llovido's $0.000\,35$ per °F $\times 1.8 = 0.000\,63$ per °C); in kg/m³ the slope is $0.657\ \text{kg/m}^3$ per °C. *(Khurmi Ch. 26, p. 972; Llovido Sec. R, p. 77)*
[^table263]: Earlier editions of this note swapped the column headers for maximum pressure $p$ and operating $ZN/p$ in Table 26.3. Values here are verified against Khurmi Table 26.3, pp. 976-977 (for example, centrifugal pumps have max $p = 0.7$ to $1.4\ \text{N/mm}^2$ and operating $ZN/p = 28$).
[^ex264]: In Example 26.4, Khurmi computes $\mu = 0.018 + 0.002 = 0.02$, but the unrounded first term is $33\times10^{-8} \times (0.011 \times 1500/0.2963) \times 1000 = 0.01838$, so $\mu = 0.02038$ and $P = 2401\ \text{W}$. *(Khurmi Ch. 26, pp. 982-983)*
