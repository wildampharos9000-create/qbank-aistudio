---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Machine foundations & installation"
subtopic:
  - Machine foundations
  - Foundation proportioning
  - Concrete mixes and reinforcement
  - Anchor bolts
concepts:
  - Foundation; functions of a machine foundation
  - Foundation length and upper width from the bedplate and the clearance
  - Foundation weight; 3 to 5 times the machine weight; empirical coefficient formula; weight per brake metric horsepower
  - Foundation volume; volume per kW; volume from density
  - Soil bearing capacity and factor of safety; lower width of the foundation
  - Depth of a trapezoidal foundation
  - Densities of building materials; concrete mixes per cubic meter
  - Steel bar reinforcement; anchor bolt embedment
  - Cement by volume parts of the mix
  - Installation rules asked on the board; bolt size, pipe sleeves, isolation gap, center of gravity, stack foundations
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 15 Machine Foundation (pp. 583-586)"
  - "Alcorcon Engineering Review Center, PPE Problem Set 8, problems 1, 2 and 9"
  - "PIPE question bank, topic Machine foundations & installation (40 items)"
  - "ALCO PIPE problem-and-solution book, Machine Foundation Nos. 1 to 35 (PDF pp. 117 to 122; printed pp. 226 to 237)"
  - "AERC Day Exams, Machine Foundation rebar count (#255)"
status: unread
board-subject: PIPE
tags:
  - Machine-foundations-and-installation
  - Machine-foundation
semester: 4th Year - 1st Semester
needs:
  - "[[Vibrations]]"
  - "[[Centroids, Center of Gravity, and Moments of Inertia]]"
---

# Machine Foundations

> [!abstract] Overview
> - **Foundation and its functions:** support and spread the load, absorb vibration, and keep the alignment.
> - **Plan dimensions:** length and upper width from the bedplate and the clearance; height above the floor; depth from the engine stroke.
> - **Foundation weight** by three rules: 3 to 5 times the machine weight, the empirical coefficient formula $W_f = e\,W_e\sqrt{N}$, and the weight per brake metric horsepower.
> - **Foundation volume** from the volume per kW, or from the weight and the density of the material.
> - **Lower width** from the soil bearing capacity and a factor of safety of 5, and **depth** of the trapezoidal section.
> - **Materials:** densities of building materials, concrete mixes per cubic meter, steel reinforcement, anchor bolts.
> - **Installation rules** asked on the board beyond the chapter: bolt size, pipe sleeves, isolation gap, center of gravity, stack foundations.
> - **Worked examples:** Worked Examples 1 to 5 are practice problems built on the chapter's formulas and tables, ending with a full foundation design; Worked Examples 6 to 13 are the computational foundation items from ALCO Problem Set 8 (Nos. 1, 2, 9), Bluebook (No. 13), ALCO (Nos. 30 to 34), and AERC Day Exams (#255).

**Sources.** Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 15 *Machine Foundation*, pp. 583 to 586 (cited as Capote & Mandawe). The engines whose foundations are sized here are described in [[Diesel Power Plants]] (diesel engines, brake power) and [[Steam Prime Movers (Nozzles, Turbines and Engines)]] (single- and double-acting steam engines).

The question bank holds items tagged *Machine foundations & installation*. Most are theory items answered by the chapter; the remaining installation provisions from the PSME Code are collected in Section 7.4 and cited by their item number, for example *(PIPE Bank #2115)*. The computational items are Worked Examples 6 to 13.

**How to read this pack.** Section 1 defines the foundation and its functions. Sections 2 to 6 follow the chapter's design procedure in order, one dimension or quantity per step; Figure 9.15-03 lists the steps on one page. Section 7 collects the material specifications and installation rules. Section 8 works thirteen problems. A board problem usually gives the machine data and asks for one quantity in the chain, most often the foundation weight, the volume, the lower width or the depth.

**Assumed background.** Natural frequency $\omega_n = \sqrt{k/m}$, transmissibility, and the isolation condition $r = \omega/\omega_n > \sqrt{2}$ from [[Vibrations#7. Base excitation and vibration isolation|Vibrations, Section 7]]; composite-body center of gravity $\bar{y} = \sum \tilde{y}W / \sum W$ and trapezoidal area from [[Centroids, Center of Gravity, and Moments of Inertia#2. Composite bodies and the Theorems of Pappus and Guldinus|Centroids, Center of Gravity, and Moments of Inertia, Section 2]]; weight and mass, pressure in kPa and in metric tons per m², and engine brake power from [[Diesel Power Plants]].

## 1. Foundation and its functions

Walk into a diesel or steam power plant and every heavy engine-generator set sits on its own massive block of reinforced concrete, rising at least 150 mm above the surrounding floor slab and separated from that slab by a narrow perimeter gap. The block extends well below floor grade into an excavated pit, flares wider toward its base to bear on compacted subsoil or rock, and grips the machine's steel bedplate with long anchor bolts embedded deep inside the concrete. Without this dedicated block, bolting a reciprocating engine or high-speed turbine directly to a thin building floor shakes the slab into resonance, cracks the concrete, throws the shaft coupling out of alignment, and destroys the bearings.

> [!info] Foundation
> **Foundation** is the supporting part of a structure. It is a transmission or structural connection whose design depends on the characteristics of both the structure and the soil and rock beneath *(Capote & Mandawe p. 583)*.
>
> A **machine foundation** is the concrete block that carries a machine (an engine, a pump, a generator set) and its bedplate, and transmits their weight and the machine's dynamic forces to the soil.

> [!info] Bedplate
> The steel base on which the machine and its driven unit are mounted and aligned. The bedplate sits on the top face of the foundation and is held down by anchor bolts cast into the concrete *(Capote & Mandawe p. 583, figure)*.

A machine foundation performs three structural functions *(Capote & Mandawe p. 583)*:

1. It **supports the weight** of the machine and **distributes** that weight plus its own over a safe sub-soil area so the ground does not settle unevenly.
2. It **absorbs the vibrations** produced by reciprocating or rotating unbalance before they reach the building structure. That isolation follows the inertia and transmissibility rules of [[Vibrations#7. Base excitation and vibration isolation|Vibrations, Section 7]].
3. It **maintains proper alignment** between the prime mover and the driven generator, pump, or compressor across years of thermal cycling and dynamic load.

![[9.15-01-typical-machine-foundation-layout.webp|680]]
*Typical layout of a machine foundation: side elevation with the machine $W_m$ on its bedplate and the foundation weight $W_f$ (left), and cross-section with top width $a$, bottom width $b$ and depth $h$ (right). The dimension marked "6 in. (120 mm)" is the height of the top face above the floor; 6 in is 152 mm.[^six-inch] Capote & Mandawe p. 583.*

> [!tip] Quick fact
> A machine foundation has three jobs: support and spread the load, absorb vibration, and maintain shaft alignment.

## 2. Plan dimensions

Before excavating the pit, the designer sets the top rectangle of the concrete block to frame the machine's steel bedplate. If an anchor bolt sits too close to the edge of the concrete, tightening the nut or rocking under engine torque splits the corner concrete away; leaving a uniform concrete margin around the bedplate prevents spalling and gives room for leveling wedges and grout. Raising the top surface above the finished floor also keeps washdown water and spilled oil away from the bedplate-to-concrete joint.

The top face of the foundation equals the bedplate dimensions plus a **clearance** $c$ on every side.

> [!info] Length of the foundation
> Formula: $L = L_B + 2c$
>
> $L_B$ = length of the bedplate; $c$ = clearance.
>
> Units: m (ft)
>
> *(Capote & Mandawe p. 583)*

> [!info] Upper width of the foundation
> Formula: $a = w + 2c$
>
> $w$ = width of the bedplate; $c$ = clearance.
>
> Units: m (ft)
>
> *(Capote & Mandawe p. 583)*

> [!info] Clearance
> The distance from the edge of the bedplate to the edge of the foundation. It must be **6 in (150 mm) to 12 in (300 mm)**, to secure the bolts embedded in the foundation.[^six-inch][^belts] The clearance is added on **both** ends and **both** sides, hence the $2c$ *(Capote & Mandawe p. 583)*.
>
> In multiple-choice items the keys follow the printed figures: "120 mm to 300 mm" for the clearance and "120 mm" for the height of the top face above the floor *(PIPE Bank #2113, #2116)*.

**Other proportions given by the chapter** *(Capote & Mandawe p. 583)*:

- The **top edge of the foundation** stands at least about **6 in (150 mm) above the floor** or soil level.[^six-inch]
- The **foundation depth** may be taken as **3.2 to 4.2 times the engine stroke**: the lower factor suits a well-balanced multi-cylinder engine on firm soil, while higher factors suit engines with fewer cylinders or softer ground.

![[9.15-02-foundation-geometry-and-symbols.webp|760]]
*Symbols of the design procedure. Left: side elevation, with the bedplate length $L_B$, the clearance $c$, the foundation length $L$, the depth $h$, the height of the top face above the floor and the anchor bolt embedment. Right: cross-section, a trapezoid with top width $a$ and bottom width $b$. Drawn for this pack after Capote & Mandawe pp. 583 and 586.*

> [!tip] Quick fact
> The clearance is added twice: $L = L_B + 2c$ and $a = w + 2c$, not $+c$.

## 3. Foundation weight

A reciprocating engine or unbalanced rotor pushes back and forth on its mounts every revolution. By Newton's second law, increasing the mass $m$ bolted rigidly to the machine cuts the vibration acceleration ($a = F/m$) and lowers the natural frequency $\omega_n = \sqrt{k/m}$ of the foundation-soil system so transmitted vibration stays small. The chapter gives three empirical rules for sizing that foundation mass $W_f$. A board problem names the rule, or gives the data only one of them can use.

### 3.1 Multiple of the machine weight

> [!info] Foundation weight, 3 to 5 times the machine weight
> Formula: $W_f = (3 \text{ to } 5)\,W_m$
>
> $W_m$ = weight of the machine, kg.
>
> The lower multiple suits a well-balanced machine on firm soil; the higher multiple suits a machine with large unbalanced forces or on softer ground (the same reasoning as the depth rule of Section 2).
>
> *(Capote & Mandawe p. 583)*

When the unbalanced inertia forces produced by the machine can be calculated explicitly, the board rule specifies a foundation mass equal to **10 to 20 times** those unbalanced forces *(MESL Elements #1732; ALCO No. 3)*.

### 3.2 Empirical coefficient formula

> [!info] Foundation weight, empirical coefficient formula
> Formula: $W_f = e\,W_e\sqrt{N}$
>
> $W_e$ = weight of the engine, kg; $N$ = engine speed, rpm; $e$ = empirical coefficient from the table below.[^e-product]
>
> Units: $W_f$ in the unit of $W_e$ (kg)
>
> Example: $e = 0.11$, $W_e = 3500$ kg, $N = 900$ rpm: $W_f = (0.11)(3500)(30) = 11{,}550$ kg (Worked Example 1).
>
> *(Capote & Mandawe pp. 583 to 584)*

**Values of the empirical coefficient $e$** *(Capote & Mandawe p. 584)*

| No. | Type of engine | Cylinder arrangement | No. of cylinders | $e$ |
|---|---|---|---|---|
| 1 | Single-acting | Vertical | 1 | 0.15 |
| 2 | Single-acting | Vertical | 2 | 0.14 |
| 3 | Single-acting | Vertical | 3 | 0.12 |
| 4 | Single-acting | Vertical | 4, 6 and 8 | 0.11 |
| 5 | Single-acting | Horizontal | 1 | 0.25 |
| 6 | Single-acting | Horizontal duplex | 2 | 0.24 |
| 7 | Single-acting | Horizontal twin duplex | 4 | 0.23 |
| 8 | Double-acting | Horizontal | 1 and 2 | 0.32 |
| 9 | Double-acting | Horizontal twin tandem | 4 | 0.20 |

**Reading the table.** The coefficient falls as the number of cylinders rises because the inertia forces of more cylinders partly cancel, so a multi-cylinder engine needs less mass under it per kilogram of engine. Horizontal engines carry 1.7 to 2.1 times the coefficient of vertical engines with the same number of cylinders because their reciprocating forces act horizontally across the foundation and tend to rock it. The factor $\sqrt{N}$ makes the foundation heavier for faster engines. For typical diesel speeds the formula lands near the 3-to-5 rule: $e = 0.11$ at 900 rpm gives $W_f = 3.3\,W_e$.

![[9.15-06-foundation-weight-rules.webp|640]]
*Empirical foundation weight ratio $W_f / W_e = e\sqrt{N}$ across engine speed $N$ and cylinder arrangement, overlaid on the 3-to-5 times machine weight band. Horizontal and double-acting units sit well above vertical multi-cylinder units.*

> [!tip] Quick fact
> - $W_f = e\,W_e\sqrt{N}$ **multiplies** by $\sqrt{N}$; if $e$ is not given in a board problem, take $e = 0.11$ *(PIPE Bank #2154)*.
> - Pick $e$ by both arrangement and number of cylinders: vertical 4, 6 and 8 cylinders share 0.11; horizontal engines are 1.7 to 2.1 times the vertical values.

### 3.3 Weight per brake metric horsepower

The foundation weight can also be taken from the rated power of the engine *(Capote & Mandawe p. 584)*.

**Weight of machine foundation per brake metric horsepower** *(Capote & Mandawe p. 584)*

| Prime mover | Single cylinder, kg | Multi-cylinder, kg |
|---|---|---|
| Gas engine | 1135 | 730 |
| Diesel engine | 910 | 570 |
| Steam engine | 320 | 230 |
| Steam turbine | Not to exceed the permissible deflection stated by the turbine manufacturer | |

Formula: $W_f = (\text{kg per bhp})(\text{brake metric horsepower})$. One metric horsepower is 0.7355 kW.

> [!note] The tables do not agree with each other
> The weight-per-bhp table and the volume-per-kW table of Section 4 come from different empirical sources and can give very different answers for the same engine. For a 150 metric hp (110.3 kW) multi-cylinder medium-speed diesel, the weight table gives 85,500 kg (Worked Example 2), while the volume table gives $(0.072)(110.3) = 7.94$ m³, about 19,100 kg of concrete, 4.5 times less. Use the rule the problem names, or the one its data allow.

> [!tip] Quick fact
> The per-bhp and per-kW tables give different sizes for the same engine; use the one the problem names.

## 4. Foundation volume

Once the required foundation mass $W_f$ is known, the designer converts it into a concrete volume $V_f$ to size the excavation pit and order concrete materials. When engine weight is not specified, a second empirical table gives the concrete volume directly from the engine's kW rating and speed class.

### 4.1 Volume per kW

**Volume of concrete foundation, m³ per kW of engine output** *(Capote & Mandawe p. 584)*

| Engine speed | 1 cylinder | 2 cylinders | 3 cylinders | 4 cylinders | 5 to 8 cylinders |
|---|---|---|---|---|---|
| High-speed engine | 0.152 | 0.095 | 0.076 | 0.065 | 0.057 |
| Medium-speed engine | 0.190 | 0.118 | 0.095 | 0.080 | 0.072 |
| Low-speed engine | 0.228 | 0.152 | 0.114 | 0.099 | 0.087 |

Formula: $V_f = (\text{m}^3 \text{ per kW})(\text{kW})$ *(Capote & Mandawe p. 584)*.

Slower engines and engines with fewer cylinders need more concrete per kW for the same reasons as in the table of $e$: a slow engine is physically larger and heavier per kW, and fewer cylinders leave more unbalanced force.

> [!tip] Quick fact
> In the volume-per-kW table, slower speeds and fewer cylinders require more concrete per kW.

### 4.2 Volume from weight and density

> [!info] Volume of the foundation from its weight
> Formula: $V_f = \dfrac{W_f}{\rho}$
>
> $W_f$ = weight (mass) of the foundation, kg; $\rho$ = density of the foundation material, kg/m³.
>
> Units: m³ (ft³)
>
> Example: $W_f = 35{,}419$ kg of stone concrete, $\rho = 2403$ kg/m³: $V_f = 14.74$ m³ (Worked Example 4).
>
> *(Capote & Mandawe p. 585)*

**Approximate density of building materials** *(Capote & Mandawe p. 585)*

| Material | Density, kg/m³ | Equivalent, lb/ft³ |
|---|---|---|
| Plain concrete, stone | 2323 to 2403 | 145 to 150 |
| Plain concrete, slag | 2082 | 130 |
| Plain concrete, cinder | 1602 | 100 |
| Reinforced concrete, stone | 2403 | 150 |
| Brick masonry, pressed | 2243 | 140 |
| Brick masonry, common | 1922 | 120 |
| Ashlar masonry, granite | 2643 | 165 |
| Ashlar masonry, limestone | 2563 | 160 |
| Ashlar masonry, sandstone | 2243 | 140 |
| Sand and gravel | 1602 to 1762 | 100 to 110 |
| Cinder fill | 641 to 721 | 40 to 45 |

The kg/m³ values are round figures in lb/ft³ converted with 1 lb/ft³ = 16.018 kg/m³; the last column is added here for reference. The value used for a machine foundation is usually **reinforced (stone) concrete, 2403 kg/m³** (150 lb/ft³). Board problems also use 2400 kg/m³ or 2406 kg/m³; use the value given.[^typos]

![[9.15-05-foundation-block-dimensions.webp|640]]
*The foundation block: length $L = L_B + 2c$, upper width $a = w + 2c$, lower width $b$ from the soil bearing capacity, depth $h$, and the top face at least 150 mm above the floor. Drawn for this pack after Capote & Mandawe pp. 583 to 586.*

> [!tip] Quick fact
> $V_f = W_f/\rho$ uses the foundation weight only, not $W_m + W_f$.

## 5. Lower width from the soil bearing capacity

While the top width $a$ only needs to frame the bedplate and anchor bolts, the bottom of the block must carry both the machine and the concrete block without overloading the earth underneath. Soft clay or loose sand shears and settles unevenly under excessive contact pressure. That settlement tilts the foundation and binds the engine bearings. Flaring the bottom width out to $b > a$ creates a wider footprint $bL$ on the subsoil, and a factor of safety of 5 keeps the soil pressure well below static failure under continuous vibration.

> [!info] Soil bearing capacity
> **Soil bearing capacity** $S_b$ is the pressure the soil under the foundation can carry. The **safe** bearing capacity is $S_b$ divided by a **factor of safety** of 5 *(Capote & Mandawe p. 586)*.
>
> Units: kPa (kN/m²), kg/m² or metric tons per m² (t/m²); 1 t/m² = 9.81 kPa.

> [!info] Lower width of the foundation
> The pressure on the base equals the safe bearing capacity:
>
> $\dfrac{S_b}{FS} = \dfrac{W_m + W_f}{b\,L}$
>
> Formula: $b = \dfrac{FS\,(W_m + W_f)}{S_b\,L}$
>
> $W_m$, $W_f$ = weights of the machine and the foundation; $S_b$ = soil bearing capacity; $FS$ = factor of safety (5); $L$ = length of the foundation.[^fs-symbol]
>
> **If $b < a$, take $b = a$:** the foundation is then of rectangular cross-section.
>
> Units: $b$ in m, with **consistent force units**: weights in N with $S_b$ in Pa, or weights in kg with $S_b$ in kg/m², or weights in metric tons with $S_b$ in t/m².[^weight-kg]
>
> *(Capote & Mandawe p. 586)*

The base is assumed to carry the load uniformly over the full area $bL$. The length is not changed; only the width grows from $a$ at the top to $b$ at the base, which gives the trapezoidal section of Figure 9.15-02.

![[9.15-07-soil-bearing-trapezoid.webp|720]]
*Lower width decision from soil bearing capacity: when the computed $b > a$, the block flares into a trapezoid (left); when the computed $b < a$ on strong soil, the designer sets $b = a$ to keep a rectangular section (right).*

> [!note] Bearing capacity without a factor of safety
> Board problems that give only "the bearing capacity of soil," with no factor of safety, use it directly as the allowable pressure: the keys of ALCO Problem Set 8, problems 1 and 2, apply no factor (Worked Examples 6 and 7). The required base area is then simply
>
> $A = bL = \dfrac{W_m + W_f}{S_b}$
>
> Apply the factor of 5 when the problem states it or asks for the chapter's design procedure.

> [!tip] Quick fact
> - Consistent units: kg with kg/m², N with Pa, t with t/m².
> - $b < a$ means $b = a$, a rectangular section.

## 6. Depth of the foundation

With the top width $a$, bottom width $b$, length $L$, and concrete volume $V_f$ fixed, the depth $h$ is the vertical thickness required to pack that concrete volume into the prism. A shallow slab on a wide footprint cannot hold the required mass $W_f$ and leaves too little vertical concrete for anchor bolt embedment, so the designer computes $h$ from the prism volume and checks it against both the anchor bolt length and the engine-stroke rule.

The foundation is a prism of trapezoidal cross-section, of length $L$.

> [!info] Volume and depth of the foundation
> Formula: $V_f = \left(\dfrac{a + b}{2}\right)h\,L$, so $h = \dfrac{2V_f}{(a + b)\,L}$
>
> $a$ = upper width; $b$ = lower width; $L$ = length; $V_f$ = volume of the foundation.
>
> With $b = a$ (rectangular section): $h = \dfrac{V_f}{a\,L}$.
>
> Units: m
>
> *(Capote & Mandawe p. 586)*

The depth follows from the volume fixed in Section 4. If it comes out well outside 3.2 to 4.2 times the engine stroke (Section 2), the proportions deserve a second check; the chapter gives the two rules independently and does not specify which governs.

![[9.15-03-design-sequence.webp|700]]
*The design procedure of Capote & Mandawe Chapter 15 in order. Each step uses the results of the steps above it.*

> [!tip] Quick fact
> The depth uses the average width $(a + b)/2$.

## 7. Materials and installation

Concrete cures from a liquid slurry into a rigid block that heats during hydration, shrinks slightly, and then carries cyclic tension and bolt pull-out forces over its service life. Steel reinforcing bars placed both vertically and horizontally prevent thermal cracking during curing and resist tensile stresses under rocking loads. Anchor bolts sit inside oversized pipe sleeves so the bolts can flex slightly to align with the bedplate holes before the final grout locks the machine in place, and a 25 mm perimeter gap isolates the vibrating block from the building floor.

![[9.15-08-anchor-bolt-sleeve-grout.webp|680]]
*Cross-section of an anchor bolt and perimeter installation: anchor bolt ($d \ge 12$ mm, embedment $\ge 30d$) inside a pipe sleeve ($\text{ID} \ge 3d$, length $\ge 18d$), leveling wedges and 1:1 grout under the bedplate, top face $\ge 150$ mm above the floor, and a $\ge 25$ mm perimeter isolation gap.*

### 7.1 Concrete mixes

**Data on concrete mixes to yield 1 cubic meter of concrete** *(Capote & Mandawe p. 585)*

| Mixture (cement : sand : stone) | Cement, sacks | Sand, m³ | Stone, m³ | Application | Weight, t/m³ | Safe compressive stress, t/m² |
|---|---|---|---|---|---|---|
| 1 : 2 : 3 | 9.2 | 0.51 | 0.77 | Roofs, sills, tanks, tunnels | 2.66 | 328.78 |
| 1 : 2 : 4 | 7.8 | 0.44 | 0.88 | Reinforced concrete floors, beams and columns | 2.66 | 328.10 |
| 1 : 2½ : 4 | 7.3 | 0.52 | 0.83 | Building walls | 2.66 | 273.42 |
| 1 : 3 : 5 | 6.2 | 0.52 | 0.86 | Foundations and footings | 2.66 | 218.73 |
| 1 : 2 : 4 | 8.6 | 0.49 | Cinders, 0.98 | Reinforced concrete floors | 1.99 | 153.11 |
| 1 : 2 : 4 | 8.6 | 0.49 | Slag, 0.98 | Reinforced concrete floors | 2.13 | 153.11 |

Quantities for a foundation of volume $V_f$: cement $= (\text{sacks per m}^3)V_f$, sand $= (\text{m}^3\text{ per m}^3)V_f$, stone likewise.[^mix-table]

The sand and stone columns keep the ratio of the mix: for 1 : 2 : 4, $0.44 : 0.88 = 2 : 4$. The volumes of sand and stone add to more than 1 m³ because the sand fills the voids between the stones and the cement paste fills the voids in the sand.

> [!info] Cement by volume parts of the mix
> A second method, used by board problems that give the density of cement instead of the mix table: the cement is its share of the volume parts of the mix, applied to the concrete volume.
>
> Formula: $V_{\text{cement}} = V_f\,\dfrac{c}{c + s + g}$, mass $= \rho_{\text{cement}}V_{\text{cement}}$, bags $= \dfrac{\text{mass}}{\text{mass per bag}}$
>
> $c : s : g$ = parts of cement, sand and gravel (stone); a Philippine bag of cement is 40 kg.
>
> Example: 12 m³ of 1 : 3 : 5 concrete, cement at 1500 kg/m³: $12/9 = 1.333$ m³ of cement, 2000 kg, 50 bags (Worked Example 8).
>
> This method ignores the loss of volume when the sand and cement fill the voids of the stone, so it gives less cement than the table: for the same 12 m³ the table gives $(6.2)(12) = 74.4$ sacks. Use the method the data point to: the table when no cement density is given, the parts method when it is.[^ibong98]

> [!tip] Quick fact
> Round cement up to whole sacks. For 1 : 2 : 4 concrete per cubic yard, ALCO uses 6 sacks cement, 0.44 yd³ sand, and 0.88 yd³ stone.

### 7.2 Steel reinforcement

> [!info] Weight of steel bar reinforcement
> Formula: $W_{SB} = (0.5\ \% \text{ to } 1\ \%)\,W_f$
>
> $W_{SB}$ = weight of the steel bars; $W_f$ = weight of the foundation.
>
> Example: $W_f = 35{,}419$ kg: $W_{SB} = 177$ to 354 kg (Worked Example 4).
>
> *(Capote & Mandawe p. 586)*

### 7.3 Anchor bolts and installation proportions

> [!info] Anchor bolt embedment
> The anchor bolts should be **embedded in the concrete at least 30 times the bolt diameter** *(Capote & Mandawe p. 586)*.
>
> Formula: embedment $\geq 30\,d$
>
> Example: a 25 mm bolt: at least 750 mm of embedment.

The installation details the chapter gives, together *(Capote & Mandawe pp. 583, 586)*:

| Detail | Value |
|---|---|
| Clearance, bedplate edge to foundation edge | 150 to 300 mm (6 to 12 in), each side |
| Top face of the foundation above the floor or soil | about 150 mm (6 in) minimum |
| Depth of the foundation | 3.2 to 4.2 times the engine stroke |
| Anchor bolt embedment | at least 30 bolt diameters |
| Steel reinforcement | 0.5 to 1 % of the foundation weight |
| Factor of safety on the soil bearing capacity | 5 |

> [!tip] Quick fact
> Anchor bolts: 30 diameters of embedment; sleeves 3 diameters inside, 18 diameters long; bolts at least 12 mm.

### 7.4 Installation rules asked on the board

The question bank asks a set of PSME Code machine-foundation provisions beyond Chapter 15; the item numbers are listed for each rule.

| Rule | Value in the bank key | Items |
|---|---|---|
| Foundation bolts, minimum diameter | 12 mm | PIPE Bank #2118 |
| Pipe sleeve around each foundation bolt, inside diameter | at least 3 times the anchor bolt diameter[^sleeve-key] | PIPE Bank #14, #2122 |
| Pipe sleeve, length | at least 18 times the bolt diameter | PIPE Bank #2121, #2150 |
| Isolation of the foundation from floor slabs and building footings | at least 25 mm around its perimeter, to stop the transmission of vibration | PIPE Bank #2115, #2148 |
| Center of gravity of engine, driven equipment and foundation together | below the top of the foundation, for stability | PIPE Bank #2108, #2117 |
| Steel reinforcement | placed both vertically and horizontally, to avoid thermal cracking | PIPE Bank #2120, #2149 |
| Concrete proportion for foundations (cement : sand : crushed stone) | 1 : 2 : 4[^mix-key] | PIPE Bank #2107, #3250 |
| Factor of safety of a machine foundation | 5 | PIPE Bank #2109 |
| Empirical coefficient $e$ when not given | 0.11 | PIPE Bank #2154 |

**Additional rules printed in the ALCO questions** (items already in the table above are omitted):

| Topic | Rule | ALCO No. |
|---|---|---|
| Support | Heavy machinery stands on a **solid (concrete) foundation** of enough mass and base area | 1 (C) |
| Mass | Foundation mass **3 to 5 times** the machine weight | 2 (A) |
| Unbalanced forces | If the unbalanced inertia forces can be calculated, use a mass of **10 to 20 times** the forces | 3 (C) |
| Stability | Combined center of gravity **below** the top of the foundation | 4 (B) |
| Steel | Steel bars weigh **1/2 % to 1 %** of the foundation weight | 10 (A) |
| Reinforcing | Bars both vertically and horizontally, to avoid thermal cracking | 9 (B) |
| Placing the machine | **7 days** before the machine goes on and **7 more** before it runs (general machine) | 8 (B) |
| Leveling | Drive wedges between bed and foundation, with a **spirit level** | 14 (C) |
| Grouting | Thin mix of **1 part cement to 1 part sand** under the machine bed | 15 (A) |
| Bolt length | Foundation bolt length at least **18 times** the diameter | 12 (D) |
| Steam turbine | Concrete **1 : 2 : 4**; design for the machine load **plus 25 %** for impact, condenser, floor and dead loads; maximum unit pressure of turbine and generator on the reinforced concrete **17.62 kg/cm²** | 20 (A), 21 (B), 22 (C) |
| Diesel engine | Concrete **1 : 2 : 4**, broken stone **50 mm maximum**, poured **in one pour**; tops covered and wetted twice daily until the forms come off on the **third or fourth day**; engine on after **10 days**, run after **10 more** | 23 (C), 24 (A), 25 (A), 26 (D) |
| Diesel soil pressure | Safe soil bearing pressure **4,890 kg/m²** (printed cm²) | 27 (B) |
| Stack | Guyed stacks seldom exceed **1.83 m diameter and 30.48 m (100 ft) high** | 17 (D) |

Related structural items appear in the same bank topic. For **stack foundations**, the maximum pressure on the soil equals the pressure due to the weight plus that due to the **wind moment** *(PIPE Bank #13)*. On **guyed steel stacks**, guy wires are arranged in sets of three **120°** apart in plan, and the bank key gives **60°** as the usual angle between the stack and a guy wire *(PIPE Bank #2152, #2562)*. A **cofferdam** is a temporary structure built to exclude water from the side of a foundation during its excavation and construction *(PIPE Bank #141)*, and a **frame** mounts a unit rigidly and supports its bearings *(PIPE Bank #1450)*.

Isolating the foundation with a perimeter gap, leveling and grouting the bedplate, and keeping the combined center of gravity (calculated by the composite-body sum of [[Centroids, Center of Gravity, and Moments of Inertia#2. Composite bodies and the Theorems of Pappus and Guldinus|Centroids, Center of Gravity, and Moments of Inertia, Section 2]]) below the top face all serve the functions of Section 1: keeping vibration out of the building and keeping the machine aligned.

> [!tip] Quick fact
> Isolation gap 25 mm around the foundation; center of gravity below the foundation top.

## 8. Worked examples

The chapter has no solved problems. Worked Examples 1 to 5 use its formulas and tables with data chosen for this pack. Worked Examples 6 to 13 are the computational items of the question bank, solved in full and checked against their keys.

> [!example] Worked Example 1. Foundation weight by the empirical coefficient (practice problem)
> A four-cylinder, single-acting, vertical diesel engine weighs 3500 kg and runs at 900 rpm. Find the weight of its foundation by the empirical coefficient formula, and compare it with the rule of 3 to 5 times the machine weight.
>
> **Basis.** $e$ from the table of Section 3.2, row 4 (single-acting, vertical, 4 cylinders): $e = 0.11$.
>
> **Foundation weight**
>
> $W_f = e\,W_e\sqrt{N}$
>
> $W_f = (0.11)(3500\ \text{kg})\sqrt{900} = (0.11)(3500\ \text{kg})(30)$
>
> $W_f = 11{,}550\ \text{kg}$
>
> **Rule of 3 to 5 times**
>
> $3W_m = (3)(3500\ \text{kg}) = 10{,}500\ \text{kg}$
>
> $5W_m = (5)(3500\ \text{kg}) = 17{,}500\ \text{kg}$
>
> $\dfrac{W_f}{W_e} = \dfrac{11{,}550}{3500} = 3.3$
>
> > [!success] Answer
> > $W_f = 11{,}550$ kg, 3.3 times the engine weight, within the 3-to-5 range (10,500 to 17,500 kg).
>
> A well-balanced four-cylinder vertical engine sits near the low end of the range, as Section 3.1 expects.

> [!example] Worked Example 2. Foundation from the rated power, and its concrete (practice problem)
> A multi-cylinder diesel engine is rated 150 metric horsepower (brake). Find (a) the weight of its foundation from the weight per brake metric horsepower, (b) the volume of the foundation in reinforced stone concrete, and (c) the cement, sand and stone for a 1 : 3 : 5 mix.
>
> **Basis.** 570 kg per bhp (diesel, multi-cylinder, Section 3.3); $\rho = 2403$ kg/m³ (reinforced concrete, stone, Section 4.2); 1 : 3 : 5 row of the mix table (6.2 sacks, 0.52 m³ sand, 0.86 m³ stone per m³ of concrete, Section 7.1).
>
> **(a) Foundation weight**
>
> $W_f = (570\ \text{kg/bhp})(150\ \text{bhp})$
>
> $W_f = 85{,}500\ \text{kg}$
>
> **(b) Volume**
>
> $V_f = \dfrac{W_f}{\rho} = \dfrac{85{,}500\ \text{kg}}{2403\ \text{kg/m}^3}$
>
> $V_f = 35.58\ \text{m}^3$
>
> **(c) Materials, 1 : 3 : 5**
>
> Cement: $(6.2\ \text{sacks/m}^3)(35.58\ \text{m}^3) = 220.6$, so 221 sacks
>
> Sand: $(0.52)(35.58\ \text{m}^3) = 18.50\ \text{m}^3$
>
> Stone: $(0.86)(35.58\ \text{m}^3) = 30.60\ \text{m}^3$
>
> > [!success] Answer
> > (a) $W_f = 85{,}500$ kg; (b) $V_f = 35.58$ m³; (c) 221 sacks of cement, 18.50 m³ of sand, 30.60 m³ of stone.
>
> Cement is bought in whole sacks, so the count is rounded up. The same engine sized from the volume-per-kW table gives a much smaller block (Section 3.3, note).

> [!example] Worked Example 3. Foundation volume from the engine output (practice problem)
> A three-cylinder, medium-speed engine develops 450 kW. Find the volume of its concrete foundation from the volume per kW, the weight of the foundation in reinforced stone concrete, and the range of steel reinforcement.
>
> **Basis.** 0.095 m³/kW (medium speed, 3 cylinders, Section 4.1); $\rho = 2403$ kg/m³; steel 0.5 to 1 % of $W_f$.
>
> **Volume**
>
> $V_f = (0.095\ \text{m}^3/\text{kW})(450\ \text{kW})$
>
> $V_f = 42.75\ \text{m}^3$
>
> **Weight**
>
> $W_f = \rho\,V_f = (2403\ \text{kg/m}^3)(42.75\ \text{m}^3)$
>
> $W_f = 102{,}728\ \text{kg}$
>
> **Steel reinforcement**
>
> $W_{SB,\min} = (0.005)(102{,}728\ \text{kg}) = 514\ \text{kg}$
>
> $W_{SB,\max} = (0.01)(102{,}728\ \text{kg}) = 1027\ \text{kg}$
>
> > [!success] Answer
> > $V_f = 42.75$ m³; $W_f = 102{,}728$ kg (about 103 t); steel 514 to 1027 kg.

> [!example] Worked Example 4. Complete foundation design (practice problem)
> A six-cylinder, single-acting, vertical diesel engine weighs 12,000 kg (engine and bedplate) and runs at 720 rpm. The bedplate measures 4.20 m by 1.50 m. Use a clearance of 0.30 m, a soil bearing capacity of 190 kPa with a factor of safety of 5, reinforced stone concrete of 2403 kg/m³, a 1 : 2 : 4 mix and 25 mm anchor bolts. Find the foundation weight, its dimensions $L$, $a$, $b$ and $h$, the steel reinforcement, the concrete materials and the anchor bolt embedment.
>
> **Basis.** $e = 0.11$ (single-acting, vertical, 6 cylinders); $W_m = W_e = 12{,}000$ kg; $g = 9.81$ m/s² to turn the masses into forces, since $S_b$ is in kPa; 1 : 2 : 4 row of the mix table (7.8 sacks, 0.44 m³ sand, 0.88 m³ stone).
>
> **Step 1. Foundation weight**
>
> $W_f = e\,W_e\sqrt{N}$
>
> $W_f = (0.11)(12{,}000\ \text{kg})\sqrt{720} = (0.11)(12{,}000\ \text{kg})(26.833)$
>
> $W_f = 35{,}419\ \text{kg}$
>
> Check: $W_f/W_e = 35{,}419/12{,}000 = 2.95$, just under the 3-to-5 rule; the two rules are separate approximations.
>
> **Step 2. Length and upper width**
>
> $L = L_B + 2c = 4.20\ \text{m} + (2)(0.30\ \text{m}) = 4.80\ \text{m}$
>
> $a = w + 2c = 1.50\ \text{m} + (2)(0.30\ \text{m}) = 2.10\ \text{m}$
>
> **Step 3. Lower width**
>
> Total load: $(W_m + W_f)\,g = (12{,}000 + 35{,}419\ \text{kg})(9.81\ \text{m/s}^2) = (47{,}419.3\ \text{kg})(9.81\ \text{m/s}^2) = 465{,}183\ \text{N}$
>
> $b = \dfrac{FS\,(W_m + W_f)\,g}{S_b\,L}$
>
> $b = \dfrac{(5)(465{,}183\ \text{N})}{(190{,}000\ \text{N/m}^2)(4.80\ \text{m})} = \dfrac{2{,}325{,}917\ \text{N}}{912{,}000\ \text{N/m}}$
>
> $b = 2.550\ \text{m}$
>
> $b = 2.550\ \text{m} > a = 2.10\ \text{m}$: the section is a trapezoid.
>
> **Step 4. Volume**
>
> $V_f = \dfrac{W_f}{\rho} = \dfrac{35{,}419\ \text{kg}}{2403\ \text{kg/m}^3}$
>
> $V_f = 14.740\ \text{m}^3$
>
> **Step 5. Depth**
>
> $h = \dfrac{2V_f}{(a + b)\,L}$
>
> $h = \dfrac{(2)(14.740\ \text{m}^3)}{(2.10 + 2.550\ \text{m})(4.80\ \text{m})} = \dfrac{29.479\ \text{m}^3}{22.322\ \text{m}^2}$
>
> $h = 1.321\ \text{m}$
>
> **Step 6. Steel reinforcement**
>
> $W_{SB} = (0.005 \text{ to } 0.01)(35{,}419\ \text{kg}) = 177 \text{ to } 354\ \text{kg}$
>
> **Step 7. Concrete materials, 1 : 2 : 4**
>
> Cement: $(7.8\ \text{sacks/m}^3)(14.740\ \text{m}^3) = 115.0$, so 115 sacks
>
> Sand: $(0.44)(14.740\ \text{m}^3) = 6.49\ \text{m}^3$
>
> Stone: $(0.88)(14.740\ \text{m}^3) = 12.97\ \text{m}^3$
>
> **Step 8. Anchor bolts**
>
> Embedment $\geq 30\,d = (30)(25\ \text{mm}) = 750\ \text{mm}$, which fits within $h = 1321$ mm.
>
> **Check of the base pressure**
>
> $p = \dfrac{(W_m + W_f)\,g}{b\,L} = \dfrac{465{,}183\ \text{N}}{(2.550\ \text{m})(4.80\ \text{m})} = 38{,}000\ \text{Pa} = 38\ \text{kPa} = \dfrac{190\ \text{kPa}}{5}$
>
> > [!success] Answer
> > $W_f = 35{,}419$ kg; $L = 4.80$ m, $a = 2.10$ m, $b = 2.55$ m, $h = 1.32$ m ($V_f = 14.74$ m³); steel 177 to 354 kg; 115 sacks of cement, 6.49 m³ of sand, 12.97 m³ of stone; anchor bolts embedded at least 750 mm.
>
> ![[9.15-04-worked-example-4-foundation.webp|720]]
> *The foundation of Worked Example 4 in plan (top face solid, base outline dashed) and in section.*

> [!example] Worked Example 5. Lower width less than the upper width (practice problem)
> A motor-driven pump set weighs 2000 kg and is well balanced. Its bedplate is 2.00 m by 0.80 m. Take the foundation weight as 3 times the machine weight, a clearance of 0.15 m, a soil bearing capacity of 25 t/m² with a factor of safety of 5, and concrete of 2403 kg/m³. Find the dimensions of the foundation.
>
> **Basis.** Lower end of the 3-to-5 rule for a well-balanced machine (given). Weights in metric tons with $S_b$ in t/m², so no $g$ is needed.
>
> **Foundation weight**
>
> $W_f = 3W_m = (3)(2000\ \text{kg}) = 6000\ \text{kg} = 6.0\ \text{t}$
>
> **Length and upper width**
>
> $L = 2.00\ \text{m} + (2)(0.15\ \text{m}) = 2.30\ \text{m}$
>
> $a = 0.80\ \text{m} + (2)(0.15\ \text{m}) = 1.10\ \text{m}$
>
> **Lower width**
>
> $b = \dfrac{FS\,(W_m + W_f)}{S_b\,L} = \dfrac{(5)(2.0 + 6.0\ \text{t})}{(25\ \text{t/m}^2)(2.30\ \text{m})} = \dfrac{40\ \text{t}}{57.5\ \text{t/m}}$
>
> $b = 0.696\ \text{m}$
>
> $b = 0.696\ \text{m} < a = 1.10\ \text{m}$, so take $b = a = 1.10\ \text{m}$: rectangular section.
>
> **Volume and depth**
>
> $V_f = \dfrac{W_f}{\rho} = \dfrac{6000\ \text{kg}}{2403\ \text{kg/m}^3} = 2.497\ \text{m}^3$
>
> $h = \dfrac{2V_f}{(a + b)\,L} = \dfrac{(2)(2.497\ \text{m}^3)}{(1.10 + 1.10\ \text{m})(2.30\ \text{m})} = \dfrac{4.994\ \text{m}^3}{5.06\ \text{m}^2}$
>
> $h = 0.987\ \text{m}$
>
> **Check of the base pressure**
>
> $p = \dfrac{W_m + W_f}{b\,L} = \dfrac{8.0\ \text{t}}{(1.10\ \text{m})(2.30\ \text{m})} = 3.16\ \text{t/m}^2 < \dfrac{25}{5} = 5\ \text{t/m}^2$
>
> > [!success] Answer
> > $L = 2.30$ m, $a = b = 1.10$ m (rectangular section), $h = 0.99$ m; $V_f = 2.50$ m³.
>
> With $b$ set equal to $a$, the base is wider than the soil needs, and the pressure (3.16 t/m²) is below the safe value (5 t/m²). Setting $b = a$ keeps the base at least as wide as the top face.

> [!example] Worked Example 6. Base area of a foundation (ALCO PPE Problem Set 8, No. 1)
> What is the required base area (ft²) of the foundation to support an engine with a speed of 1200 rpm and a weight of 11,000 kg? Assume a bearing capacity of soil of 48 kPa. Use $e = 0.12$ *(ALCO PS 8, No. 1; PIPE QBank, ALCO #260)*.[^alco-speed]
>
> **Basis.** No factor of safety is given, so the 48 kPa is used as the allowable pressure, as the key does (Section 5, note); $g = 9.81$ m/s²; 1 m = 3.2808 ft.
>
> **Foundation weight**
>
> $W_f = e\,W_e\sqrt{N} = (0.12)(11{,}000\ \text{kg})\sqrt{1200} = (0.12)(11{,}000\ \text{kg})(34.641)$
>
> $W_f = 45{,}726\ \text{kg}$
>
> **Total load**
>
> $(W_e + W_f)\,g = (11{,}000 + 45{,}726\ \text{kg})(9.81\ \text{m/s}^2) = (56{,}726.1\ \text{kg})(9.81\ \text{m/s}^2) = 556{,}483\ \text{N}$
>
> **Base area**
>
> $A = \dfrac{(W_e + W_f)\,g}{S_b} = \dfrac{556{,}483\ \text{N}}{48{,}000\ \text{N/m}^2} = 11.593\ \text{m}^2$
>
> $A = (11.593\ \text{m}^2)(3.2808\ \text{ft/m})^2 = 124.79\ \text{ft}^2$
>
> > [!success] Answer
> > $A = 124.8$ ft² (11.59 m²): choice C, 124.803.
>
> Choice A (11.6) is the same area in m². With the chapter's factor of safety of 5 the area would be five times larger, 624 ft², which is not among the choices.

> [!example] Worked Example 7. Engine speed from the foundation area (ALCO PPE Problem Set 8, No. 2)
> Determine the required speed of an engine whose weight and foundation area are 23,750 lb and 150 ft², respectively. Assume a soil bearing capacity of 0.45 kg/cm². Use $e = 0.11$ *(ALCO PS 8, No. 2; PIPE QBank, ALCO #261)*.
>
> **Basis.** The bearing capacity is the allowable pressure (no factor of safety given); kg as weight units on both sides, so no $g$ is needed; 1 lb = 0.45359 kg; 1 ft² = 929.03 cm².
>
> **Engine weight and base area in consistent units**
>
> $W_e = (23{,}750\ \text{lb})(0.45359\ \text{kg/lb}) = 10{,}772.8\ \text{kg}$
>
> $A = (150\ \text{ft}^2)(929.03\ \text{cm}^2/\text{ft}^2) = 139{,}354.6\ \text{cm}^2$
>
> **Total load the soil can carry**
>
> $W_e + W_f = S_b\,A = (0.45\ \text{kg/cm}^2)(139{,}354.6\ \text{cm}^2) = 62{,}709.6\ \text{kg}$
>
> **Foundation weight**
>
> $W_f = 62{,}709.6 - 10{,}772.8 = 51{,}936.7\ \text{kg}$
>
> **Speed from the empirical formula**
>
> $W_f = e\,W_e\sqrt{N}$, so $\sqrt{N} = \dfrac{W_f}{e\,W_e}$
>
> $\sqrt{N} = \dfrac{51{,}936.7\ \text{kg}}{(0.11)(10{,}772.8\ \text{kg})} = 43.828$
>
> $N = (43.828)^2 = 1920.9\ \text{rpm}$
>
> > [!success] Answer
> > $N = 1921$ rpm: choice D, 1920 rpm.
>
> The foundation area fixes the total load, the engine weight fixes $W_e$, and the remainder is the foundation weight that the empirical formula must return; the speed is what makes it do so.

> [!example] Worked Example 8. Bags of cement by volume parts (ALCO PPE Problem Set 8, No. 9)
> The volume of concrete needed for the foundation of an engine is 12 m³. The concrete mixture is 1 : 3 : 5 by volume. Calculate the number of 40 kg bags of cement needed when the density of cement is 1500 kg/m³ *(ALCO PS 8, No. 9; PIPE QBank, ALCO #268)*.
>
> **Basis.** Parts method of Section 7.1 (the density of cement is given).
>
> **Volume of cement**
>
> $V_{\text{cement}} = V_f\,\dfrac{c}{c + s + g} = (12\ \text{m}^3)\dfrac{1}{1 + 3 + 5} = \dfrac{12}{9} = 1.3333\ \text{m}^3$
>
> **Mass of cement**
>
> $m = \rho\,V_{\text{cement}} = (1500\ \text{kg/m}^3)(1.3333\ \text{m}^3) = 2000\ \text{kg}$
>
> **Bags**
>
> $\text{bags} = \dfrac{2000\ \text{kg}}{40\ \text{kg/bag}} = 50$
>
> > [!success] Answer
> > 50 bags: choice D.

> [!example] Worked Example 9. Steel bars for a rectangular foundation (Bluebook problem 13)
> A rectangular foundation cross-section has a bedplate dimension of 8 ft by 10 ft. The uniform clearance on each side is 1 ft. The height of the foundation is 4.5 ft. If the weight of the steel bar reinforcements needed is ½ % of the weight of the foundation, find the weight of the steel bars. Use a concrete density of 2400 kg/m³ *(PIPE QBank, Bluebook #13; IBONG PIPE #99)*.
>
> **Basis.** Rectangular section, so $b = a$; 1 ft = 0.3048 m.
>
> **Plan dimensions**
>
> $L = L_B + 2c = 10\ \text{ft} + (2)(1\ \text{ft}) = 12\ \text{ft}$
>
> $a = w + 2c = 8\ \text{ft} + (2)(1\ \text{ft}) = 10\ \text{ft}$
>
> **Volume**
>
> $V_f = a\,h\,L = (10\ \text{ft})(4.5\ \text{ft})(12\ \text{ft}) = 540\ \text{ft}^3$
>
> $V_f = (540\ \text{ft}^3)(0.3048\ \text{m/ft})^3 = 15.291\ \text{m}^3$
>
> **Foundation weight**
>
> $W_f = \rho\,V_f = (2400\ \text{kg/m}^3)(15.291\ \text{m}^3) = 36{,}699\ \text{kg}$
>
> **Steel bars**
>
> $W_{SB} = (0.005)(36{,}699\ \text{kg}) = 183.5\ \text{kg}$
>
> > [!success] Answer
> > $W_{SB} = 183.5$ kg: choice B, 183.47 kg.
>
> The clearance of 1 ft is applied on each side, so both plan dimensions grow by 2 ft.

> [!warning] Convention flag: the factor of safety, and a unit slip
> ALCO contradicts itself on the soil. No. 5 states that a machine foundation must have a **factor of safety of 5**, yet Nos. 30 and 34 use the stated bearing pressure directly as the allowable pressure, with no factor. Section 5 and Worked Examples 6 to 7 make the same observation for Problem Set 8. Take the factor of safety **only when the problem asks for it or for a "safe" value**.
>
> No. 27 prints the safe bearing pressure of a diesel-engine foundation as **4,890 kg/cm²**. That unit cannot be right: 4,890 kg per square metre is 47.97 kPa, the same pressure as the 47.867 kPa of No. 30. The printed "cm²" is almost certainly a misprint for "m²". *(ALCO pp. 227, 232)*

> [!example] Worked Example 10. Base area of an engine foundation (ALCO, Machine Foundations No. 30, ME Board October 1995, p. 233)
> Find the base area of the foundation for an engine running at 1200 rpm and weighing 9000 kg. The soil bearing capacity is 47.867 kPa; use $e = 0.11$.
>
> **Basis.** The empirical coefficient formula of §3.2 and, as the key does, the bearing capacity as the allowable pressure (no factor of safety). Weights in kg are converted with $0.00981$ kN/kg.
>
> **Foundation weight**
>
> $W_f = e\,W_e\sqrt{N} = (0.11)(9000)\sqrt{1200} = 34{,}295\ \text{kg}$
>
> **Base area**
>
> $A = \dfrac{(W_e + W_f)(0.00981)}{S_b} = \dfrac{(9000 + 34{,}295)(0.00981)}{47.867} = \dfrac{424.7\ \text{kN}}{47.867\ \text{kPa}} = 8.87\ \text{m}^2$
>
> > [!success] Answer
> > $A = 8.87\ \text{m}^2$: choice B. With the factor of safety of 5 the area would be 44.4 m², which is not among the choices.

> [!example] Worked Example 11. Concrete materials per cubic yard, 1 : 2 : 4 (ALCO, Machine Foundations Nos. 31, 32 and 33, pp. 233 to 235)
> **Basis.** The board takes, for each cubic yard of 1 : 2 : 4 concrete: **6 sacks of cement, 0.44 yd³ of sand and 0.88 yd³ of stone**.[^materials] 1 m³ = 1.308 yd³; 1 yd³ = 27 ft³.
>
> **No. 31.** A foundation 3 m × 4 m × 5 m. $V = 60\ \text{m}^3 = 60(3.281)^3/27 = 78.5\ \text{yd}^3$. Stone $= 0.88(78.5) = 69.1\ \text{yd}^3$.
>
> **No. 32.** A foundation 10 ft × 12 ft × 15 ft. $V = 1800\ \text{ft}^3 = 1800/27 = 66.67\ \text{yd}^3$. Cement $= 6(66.67) = 400$ sacks.
>
> **No. 33.** A trapezoidal cross-section with parallel sides 2 m and 3 m and height 1.5 m, length 4 m. $A = (2 + 3)(1.5)/2 = 3.75\ \text{m}^2$; $V = 3.75(4) = 15\ \text{m}^3 = 19.62\ \text{yd}^3$. Sand $= 0.44(19.62) = 8.63\ \text{yd}^3$.
>
> > [!success] Answer
> > No. 31: 69 yd³ of stone (choice D). No. 32: 400 sacks (choice B). No. 33: 8.63 yd³ of sand (choice D).

> [!example] Worked Example 12. Heaviest engine a foundation can carry (ALCO, Machine Foundations No. 34, p. 235)
> A foundation weighs 4 times the engine. The safe bearing pressure is 60 kPa and the base is 2 m × 4 m. Find the maximum engine weight.
>
> **Total load the soil carries**
>
> $F = S_bA = (60)(2 \times 4) = 480\ \text{kN}$
>
> **Engine weight.** $W_e + W_f = W_e + 4W_e = 5W_e = 480\ \text{kN}$, so $W_e = 96\ \text{kN}$
>
> $m_e = \dfrac{96\ \text{kN}}{9.81\ \text{m/s}^2} = 9786\ \text{kg}$
>
> > [!success] Answer
> > $m_e = 9786$ kg. The key prints 9,736.31 kg, which is choice C (9,736); 96/0.00981 is 9,786, so the key has transposed two digits.[^f34]

> [!example] Worked Example 13. Number of steel reinforcing bars (AERC Day Exams #255)
> Calculate the number of steel reinforcing bars if the weight of the foundation is 40,000 kg and the steel bar diameter is 5/8 in. Standard length of one steel bar is 20 ft and specific weight of steel is $w = 0.283\ \text{lb/in}^3$. Take the weight of steel bars as 0.5 % of the weight of the foundation.
>
> **Basis.** $W_{SB} = 0.005\,W_f$; 1 kg = 2.2046 lb; 1 ft = 12 in.
>
> **Required steel mass in pounds**
>
> $W_{SB} = (0.005)(40{,}000\ \text{kg}) = 200\ \text{kg}$
>
> $W_{SB} = (200\ \text{kg})(2.2046\ \text{lb/kg}) = 440.92\ \text{lb}$
>
> **Weight of one 20 ft bar**
>
> $V_{\text{bar}} = \dfrac{\pi}{4}d^2 L_{\text{bar}} = \dfrac{\pi}{4}(0.625\ \text{in})^2(20 \times 12\ \text{in}) = 73.631\ \text{in}^3$
>
> $W_{\text{bar}} = w\,V_{\text{bar}} = (0.283\ \text{lb/in}^3)(73.631\ \text{in}^3) = 20.838\ \text{lb}$
>
> **Number of bars**
>
> $n_{\text{bars}} = \dfrac{440.92\ \text{lb}}{20.838\ \text{lb/bar}} = 21.16 \rightarrow 22\ \text{bars}$
>
> > [!success] Answer
> > 22 steel bars (rounded up to the next whole bar; choice B).

## 9. Self-checks

> [!question]- 1. State the three functions of a machine foundation.
> > [!success]- Answer
> > To support the weight of the machine and distribute this weight and its own over a safe sub-soil area; to absorb the vibrations produced by the machine; to maintain the proper alignment of the machine *(Capote & Mandawe p. 583)*.

> [!question]- 2. A bedplate is 3.0 m by 1.2 m and the clearance is 0.25 m. Find the length and upper width of the foundation.
> > [!success]- Answer
> > $L = 3.0 + (2)(0.25) = 3.50$ m; $a = 1.2 + (2)(0.25) = 1.70$ m. The clearance is added on both ends and both sides.

> [!question]- 3. Why does the table give $e = 0.25$ for a single-cylinder horizontal engine but $e = 0.11$ for a six-cylinder vertical engine?
> > [!success]- Answer
> > The coefficient measures how much foundation mass is needed per unit of engine weight to hold down the engine's unbalanced forces. The inertia forces of several cylinders partly cancel, so a six-cylinder engine needs less. In a horizontal engine the reciprocating forces act horizontally and tend to rock the block, which needs more mass than the vertical forces of a vertical engine.

> [!question]- 4. An engine has a stroke of 250 mm. What foundation depth does the stroke rule suggest?
> > [!success]- Answer
> > $3.2 \times 0.25 = 0.80$ m to $4.2 \times 0.25 = 1.05$ m: the lower value for a well-balanced multi-cylinder engine, the higher for fewer cylinders or softer soil.

> [!question]- 5. The lower width computed from the soil bearing capacity comes out smaller than the upper width. What does the designer do, and what shape results?
> > [!success]- Answer
> > Take $b = a$. The foundation is then of rectangular cross-section, and its depth is $h = V_f/(aL)$. The base pressure is then below the safe bearing capacity.

> [!question]- 6. A foundation weighs 20,000 kg. How much steel reinforcement does it need, and how deep must a 32 mm anchor bolt be embedded?
> > [!success]- Answer
> > Steel: 0.5 to 1 % of 20,000 kg, 100 to 200 kg. Embedment: at least $30 \times 32 = 960$ mm.

> [!question]- 7. In $b = FS\,(W_m + W_f)/(S_b L)$, the weights are in kg and $S_b$ is in kPa. What must be done before substituting?
> > [!success]- Answer
> > Convert the masses to forces with $g = 9.81$ m/s² (N), and $S_b$ to Pa (N/m²). Alternatively express $S_b$ in kg/m² by dividing the Pa value by 9.81. The units must be consistent: kg over Pa makes $b$ 9.81 times too small, and kg over kPa makes it $1000/9.81 \approx 102$ times too large.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Foundation weight from engine mass and speed
**Spot it.** The problem gives engine mass $W_e$ (or $W_m$) and speed $N$ in rpm, and asks for $W_f$ or base area $A$; if $e$ is omitted, take $e = 0.11$.

**3-Minute Steps.**
1. Compute $W_f = e\,W_e\sqrt{N}$ (or $W_f = k\,W_m$ when a multiple $k \in [3, 5]$ is given).
2. Sum total mass $W_{\text{total}} = W_e + W_f$.
3. Multiply by $0.00981\,\text{kN/kg}$ if $S_b$ is in kPa, then divide by $S_b$ (or $S_b/FS$ when a factor of safety is stated).

**Traps & conventions.** Never divide by $\sqrt{N}$. Apply $FS = 5$ only when the problem asks for it or states a raw bearing capacity in a full design sequence; ALCO board problems divide directly by $S_b$.

**Sanity check.** $W_f / W_e$ sits near $3$ to $5$ for multi-cylinder vertical engines ($e = 0.11$, $N = 720$ to $1800$ rpm gives $2.95$ to $4.67$).

### Pattern 2: Plan dimensions and trapezoidal depth
**Spot it.** The problem gives bedplate dimensions $L_B \times w$, clearance $c$, and concrete density $\rho$, and asks for $L, a, b, h$, or $V_f$.

**3-Minute Steps.**
1. Add clearance on both sides: $L = L_B + 2c$ and $a = w + 2c$.
2. Find volume from weight: $V_f = W_f / \rho$ (typically $2403$ or $2400\ \text{kg/m}^3$).
3. Solve lower width $b = \dfrac{FS\,(W_m + W_f)}{S_b\,L}$ in consistent force units; if $b < a$, set $b = a$.
4. Solve depth $h = \dfrac{2V_f}{(a + b)\,L}$ (or $h = V_f / (aL)$ for a rectangle).

**Traps & conventions.** Do not drop the factor of 2 in $2c$, do not put $W_m + W_f$ into $V_f = W_f/\rho$, and never leave $b < a$.

**Sanity check.** Base pressure $p = (W_m + W_f)g / (bL)$ cannot exceed $S_b / FS$.

### Pattern 3: Concrete materials (three methods)
**Spot it.** The problem gives block dimensions or volume $V_f$ and a concrete mix (usually $1:2:4$ or $1:3:5$), and asks for sacks of cement, sand, or stone.

**3-Minute Steps.**
1. Check whether cement density $\rho_c$ (e.g., $1500\ \text{kg/m}^3$) is given. If so, use the volume-parts method: $V_c = V_f \frac{c}{c+s+g}$ and $\text{bags} = \rho_c V_c / 40$.
2. If working in cubic yards ($1\ \text{yd}^3 = 27\ \text{ft}^3$, $1\ \text{m}^3 = 1.308\ \text{yd}^3$) for $1:2:4$ concrete, multiply $\text{yd}^3$ by **6 sacks cement**, **0.44 yd³ sand**, and **0.88 yd³ stone**.
3. If working in $\text{m}^3$ without $\rho_c$, read the Chapter 15 mix table (Section 7.1): $7.8$ sacks cement per $\text{m}^3$ for $1:2:4$, or $6.2$ for $1:3:5$.

**Traps & conventions.** Keep $\text{yd}^3$ factors (6 sacks/yd³) separate from $\text{m}^3$ factors (7.8 sacks/m³). Always round cement sacks up to a whole number.

**Sanity check.** For $1:2:4$ concrete, stone volume is double the sand volume ($0.88 = 2 \times 0.44$).

### Pattern 4: Steel reinforcement weight and bar count
**Spot it.** The problem gives $W_f$ (or block dimensions and $\rho$) and asks for rebar weight $W_{SB}$ or the number of bars of diameter $d$ and length $L_{\text{bar}}$.

**3-Minute Steps.**
1. Compute $W_{SB} = (0.005 \text{ to } 0.01)\,W_f$ using the stated percentage (usually $0.5\ \%$ or $1\ \%$).
2. When bar count is asked, compute one bar's weight $W_{\text{bar}} = w_{\text{steel}}\,\frac{\pi}{4}d^2 L_{\text{bar}}$ (with $w_{\text{steel}} = 0.283\ \text{lb/in}^3$ or $\rho_{\text{steel}} = 7850\ \text{kg/m}^3$), convert $W_{SB}$ to that unit, and round $W_{SB}/W_{\text{bar}}$ up.

**Traps & conventions.** Take 0.5 % to 1 % of foundation weight $W_f$, not concrete volume. Convert a 20 ft bar length to 240 in before multiplying by $\text{lb/in}^3$.

**Sanity check.** A 5/8 in by 20 ft rebar weighs about 20.8 lb (9.45 kg).

### Pattern 5: PSME Code installation rules (theory MCQs)
**Spot it.** A theory item asks for clearances, isolation gap, bolt or sleeve sizes, curing days, grout mix, or center of gravity location.

**3-Minute Steps.** Match the keyed rule from Sections 7.3 and 7.4:
1. Isolation gap $\ge 25\ \text{mm}$; combined center of gravity **below** the top of the foundation; rebar placed vertically and horizontally to prevent **thermal cracking**.
2. Minimum bolt $d \ge 12\ \text{mm}$; embedment $\ge 30d$; sleeve $\text{ID} \ge 3d$; sleeve/bolt length $\ge 18d$.
3. General machine waits **7 + 7 days**; diesel engine waits **10 + 10 days** (forms off on day 3 or 4); grout is **1:1** cement to sand.

**Traps & conventions.** In theory MCQs on clearance and floor height, Capote & Mandawe and the bank keys print **120 mm** for 6 in (even though $6\ \text{in} = 152.4\ \text{mm}$).

## Appendix A. Formula sheet

| Quantity | Formula | Notes |
|---|---|---|
| Length | $L = L_B + 2c$ | $c$ = 150 to 300 mm (120 to 300 mm key) |
| Upper width | $a = w + 2c$ | |
| Foundation weight | $W_f = (3 \text{ to } 5)\,W_m$ | lower for well balanced |
| Foundation weight (unbalanced force) | $W_f = (10 \text{ to } 20)\,F_{\text{unbal}}$ | when unbalanced forces are known |
| Foundation weight | $W_f = e\,W_e\sqrt{N}$ | $e$ from Section 3.2 ($0.11$ default); $N$ in rpm |
| Foundation weight | $W_f = (\text{kg per bhp})(\text{bhp})$ | metric hp, 0.7355 kW |
| Volume | $V_f = (\text{m}^3\text{ per kW})(\text{kW})$ | by speed and cylinders |
| Volume | $V_f = W_f/\rho$ | reinforced concrete 2403 kg/m³ |
| Lower width | $b = \dfrac{FS\,(W_m + W_f)}{S_b\,L}$ | $FS = 5$; if $b < a$, $b = a$ |
| Depth | $h = \dfrac{2V_f}{(a + b)\,L}$ | rectangle: $h = V_f/(aL)$ |
| Depth (stroke rule) | $h = (3.2 \text{ to } 4.2)(\text{stroke})$ | |
| Steel reinforcement | $W_{SB} = (0.005 \text{ to } 0.01)\,W_f$ | |
| Concrete materials (m³) | (quantity per m³)$\times V_f$ | mix table, Section 7.1 |
| Concrete materials (1:2:4, yd³) | 6 sacks, 0.44 yd³ sand, 0.88 yd³ stone | per yd³; 1 m³ = 1.308 yd³ |
| Cement by volume parts | $\text{bags} = \rho_c V_f\,\dfrac{c}{c+s+g}\,/\,40\ \text{kg}$ | when cement density is given |
| Anchor bolt embedment | $\geq 30\,d$ | |
| Base area, no factor of safety | $A = (W_m + W_f)/S_b$ | ALCO board problems |
| Bolts, sleeves, isolation | $d \geq 12$ mm; sleeve ID $\geq 3d$, length $\geq 18d$; gap $\geq 25$ mm | bank keys |
| Top face above floor | $\geq 150$ mm (6 in) | 120 mm in theory keys |

## Appendix B. Board traps

1. **The clearance is added twice:** $L = L_B + 2c$ and $a = w + 2c$, not $+c$.
2. **$W_f = e\,W_e\sqrt{N}$ multiplies by $\sqrt{N}$.** A copy that divides by $\sqrt{N}$ gives a foundation of a fraction of a percent of the engine weight; the product gives 3 to 5 times, as the other rule expects.
3. **Pick $e$ by both arrangement and number of cylinders.** Vertical 4, 6 and 8 cylinders share 0.11; horizontal engines are 1.7 to 2.1 times the vertical values.
4. **Consistent units in the lower-width formula:** kg with kg/m², N with Pa, t with t/m². Weights in kg with $S_b$ in Pa give $b$ 9.81 times too small; kg with kPa, about 102 times too large.
5. **The factor of safety multiplies the load** (or divides $S_b$). The chapter uses 5, and a theory item keys 5; but problems that give only "the bearing capacity of soil" are keyed with no factor (Worked Examples 6 and 7).
6. **$b < a$ means $b = a$,** a rectangular section; do not keep a base narrower than the top.
7. **$V_f = W_f/\rho$ uses the foundation weight only,** not $W_m + W_f$; the machine's weight enters only the bearing calculation.
8. **The depth uses the average width** $(a + b)/2$.
9. **The per-bhp and per-kW tables give different sizes** for the same engine; use the one the problem names. Per-bhp is in brake **metric** horsepower.
10. **Round cement up** to whole sacks.
11. **6 in is 152 mm, not 120 mm,** but the multiple-choice keys print 120 mm (clearance 120 to 300 mm; top face 120 mm above the floor). Choose the printed value in a theory item.
12. **Anchor bolts: 30 diameters of embedment;** sleeves: 3 diameters inside, 18 diameters long; bolts at least 12 mm.
13. **Two cement methods:** the mix table (sacks per m³) when no cement density is given; volume parts, $c/(c+s+g)$, when it is. They give different counts: 74.4 sacks against 50 bags for the 12 m³ of Worked Example 8.
14. **Isolation gap 25 mm** around the foundation; center of gravity below the foundation top.
15. **A general machine waits 7 + 7 days and a diesel engine 10 + 10** (Nos. 8 and 26), so read which machine the question names.
16. **Steel is 1/2 % to 1 % of the foundation weight,** not of the concrete volume (see Worked Example 9).
17. **Bolt length 18 diameters (No. 12)** is printed for the bolt itself; Section 7.4 lists 18 diameters for the sleeve length (PIPE Bank #2121), so the choices decide.
18. **Weights in kg are not forces.** Multiply by 0.00981 kN/kg (or 9.81 N/kg) before dividing by a kPa value (Nos. 30 and 34).
19. **A "safe" bearing pressure already contains the factor of safety;** a bare "bearing capacity" in an ALCO calculation is used as it stands.
20. **Cubic yards against cubic meters:** the per-yard quantities 6, 0.44 and 0.88 apply only after converting the volume to yd³ (1 m³ = 1.308 yd³).
21. **Rebar count rounds up to whole bars:** when dividing $W_{SB}$ by one bar's weight, always round up (21.16 bars becomes 22 bars in Worked Example 13).

## Appendix C. Source index

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 15 Machine Foundation (pp. 583 to 586)**

| Page | Content | Placed in |
|---|---|---|
| 583 | Definition of foundation | §1 |
| 583 | Typical layout of a machine foundation (figure) | §1 (figure 9.15-01); symbols redrawn in figure 9.15-02 |
| 583 | Functions of a machine foundation | §1 |
| 583 | Item 1, length $L = L_B + 2c$; note on clearance | §2; footnotes six-inch, belts |
| 583 | Item 2, upper width $a = w + 2c$; note on height above floor | §2; footnote six-inch |
| 583 | Item 3, weight of foundation, $3$ to $5\,W_m$ or $e\,W_e\sqrt{N}$; note on depth from the stroke | §2, §3.1, §3.2; footnote e-product |
| 584 | Table of the empirical coefficient $e$ | §3.2 |
| 584 | Item 4, weight of foundation per brake metric horsepower (table) | §3.3; Worked Example 2 |
| 584 | Item 5, volume of concrete foundation per kW (table) | §4.1; Worked Example 3 |
| 585 | Item 6, volume from density, $V_f = W_f/\rho$ | §4.2 |
| 585 | Approximate density of building materials (table) | §4.2; footnote typos |
| 585 | Data on concrete mixes to yield 1 m³ of concrete (table) | §7.1; footnote mix-table; Worked Examples 2 and 4 |
| 586 | Item 7, lower width from soil bearing capacity; $b = a$ rule; factor of safety 5 | §5; footnotes fs-symbol, weight-kg; Worked Examples 4 and 5 |
| 586 | Item 8, depth $h = 2V_f/[(a + b)L]$ | §6; Worked Examples 4 and 5 |
| 586 | Item 9, steel bar reinforcement 0.5 to 1 % of $W_f$ | §7.2; Worked Examples 3 and 4 |
| 586 | Item 10, anchor bolts, 30 bolt diameters | §7.3; Worked Example 4 |

**Alcorcon Engineering Review Center, PPE Problem Set 8 and Day Exams**

| Problem | Content | Placed in |
|---|---|---|
| PS 8, No. 1 | Base area from engine weight, speed, $e$ and soil bearing capacity | Worked Example 6; footnote alco-speed |
| PS 8, No. 2 | Engine speed from weight, foundation area and soil bearing capacity | Worked Example 7 |
| PS 8, No. 9 | Bags of cement for 12 m³ of 1 : 3 : 5 concrete | Worked Example 8 |
| AERC Day Exams #255 | Number of 5/8 in × 20 ft steel bars from 0.5 % of 40,000 kg foundation | Worked Example 13 |

**PIPE question bank, topic Machine foundations & installation**

| Items | Content | Placed in |
|---|---|---|
| PIPE Bank #2109, #2111 to #2114, #2116, #2119, #2154, #2803, #3250 to #3252; IBONG #781 | Theory items answered by the chapter (factor of safety, anchor bolts, stroke rule, clearance, 3 to 5 times, height above floor, steel, $e$, mix) | §2, §3, §5, §7; Appendix B |
| PIPE Bank #14, #2115, #2118, #2121, #2122, #2148, #2150, #3253, #3254, #3257; IBONG #933 | Bolts, sleeves, isolation gap | §7.4; footnote sleeve-key |
| PIPE Bank #2108, #2117, #2120, #2149, #2107 | Center of gravity, reinforcement placement, mix proportion | §7.4; footnote mix-key |
| PIPE Bank #13, #141, #1450, #2152, #2562 | Stack foundations, cofferdam, frame, guyed stacks | §7.4 |
| ALCO #260, #261, #268; Bluebook #13; IBONG #99 | Computational items | Worked Examples 6 to 9 |
| IBONG #98 | Sacks of cement for a 12 ft by 14 ft by 15 ft foundation, 1 : 2 : 4 | Not worked; footnote ibong98 |

**ALCO PIPE problem-and-solution book, Machine Foundations (printed pp. 226 to 237)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 226 to 232 | Machine Foundations Nos. 1 to 29 | §7.4 additional rules table; Appendix B |
| 233 | No. 30 | §8 Worked Example 10 |
| 233 to 235 | Nos. 31 to 33 | §8 Worked Example 11 |
| 235 to 237 | No. 34, No. 35 | §8 Worked Example 12 (No. 34); No. 35 covered in Worked Example 9 |

**Figure inventory (WebP in `Images/`)**

| File | Placed in | Source / basis |
|---|---|---|
| `9.15-01-typical-machine-foundation-layout.webp` | §1 | Capote & Mandawe p. 583 |
| `9.15-02-foundation-geometry-and-symbols.webp` | §2 | Redrawn after Capote & Mandawe pp. 583, 586 |
| `9.15-03-design-sequence.webp` | §6 | Flowchart of Capote & Mandawe Ch. 15 steps 1 to 10 |
| `9.15-04-worked-example-4-foundation.webp` | §8 (WE 4) | Plan and section for Worked Example 4 |
| `9.15-05-foundation-block-dimensions.webp` | §4.2 | Redrawn after Capote & Mandawe pp. 583 to 586 |
| `9.15-06-foundation-weight-rules.webp` | §3.2 | Plot of $W_f/W_e = e\sqrt{N}$ vs. $3\text{–}5\,W_m$ band |
| `9.15-07-soil-bearing-trapezoid.webp` | §5 | Schematic of $b > a$ trapezoid vs. $b < a \implies b = a$ |
| `9.15-08-anchor-bolt-sleeve-grout.webp` | §7 | Cross-section of bolt, sleeve, grout, and 25 mm gap |

[^six-inch]: The chapter writes "6 in. (120 mm)" twice (p. 583): for the lower limit of the clearance and for the height of the top face above the floor, and the layout figure repeats it. Six inches is 152.4 mm; the metric equivalent in common use is 150 mm. The upper limit, "12 in. (300 mm)," is 304.8 mm and is correctly rounded. This pack uses 150 mm and 300 mm. The question bank keeps the printed figure: its keys give "120 mm to 300 mm" for the clearance and "120 mm" for the height above the floor (PIPE Bank #2113, #2116), so in a theory item the printed value is the expected answer.

[^belts]: The clearance note (p. 583) reads "to secure the belts imbedded within the foundation." Nothing on a machine foundation is a belt embedded in the concrete; the embedded items are the anchor **bolts**, and an edge distance keeps the concrete around them from splitting. "Belts" is taken as a misprint for "bolts."

[^e-product]: The reviewer prints the product, $W_f = e \times W_e \times \sqrt{N}$ (p. 583). Some copies of this chapter circulated online print $W_f = e \times W_e / \sqrt{N}$. With $e = 0.11$ and $N = 900$ rpm, the quotient gives $W_f = 0.0037\,W_e$, a foundation lighter than the engine, which contradicts the rule of 3 to 5 times the machine weight printed beside it; the product gives $3.3\,W_e$. The product is correct.

[^fs-symbol]: The chapter uses $N$ both for the engine speed (item 3) and for the factor of safety (item 7). This pack writes the factor of safety as $FS$ to keep the two apart.

[^weight-kg]: The chapter states weights in kg (masses) and does not state the unit of $S_b$. Board problems give $S_b$ in kPa, in kg/m² or in t/m²; the formula holds in any consistent set (Worked Example 4 in N and Pa, Worked Example 5 in t and t/m²).

[^typos]: Minor misprints in the chapter, corrected in the text: "Pain concrete, slag" (p. 585) is plain concrete; "empherical" and "emperical" (pp. 583 to 584) are empirical; "form the floor" (p. 583) is from the floor.

[^mix-table]: In the concrete-mix table (p. 585), "slug" in the last row is slag. The stone entries of the last two rows read "cinders, yard³ 0.98" and "slug, yard³ 0.98" while the column heading is m³; the quantity is taken here as 0.98 m³ of cinders or slag, since $0.49 : 0.98$ then keeps the 2 : 4 ratio of the mix, as the sand and stone of every other row do, while 0.98 yd³ (0.75 m³) would not. The "weight" column, 2.66 t/m³ for the stone mixes, is above the in-place density of stone concrete in the density table (2.32 to 2.40 t/m³); the table does not say what the figure includes, so for $V_f = W_f/\rho$ use the density table. "Tons" in this table are metric tons (1000 kg); the safe compressive stress of 328.78 t/m² is about 3.2 MPa.

[^sleeve-key]: Three items key the sleeve's inside diameter as at least 3 times the anchor bolt diameter (PIPE Bank #14, #2122, and #3254 by its options); one item (IBONG PIPE #933) keys "2 times the diameter of engine bolt" for the same question. The majority key, 3 times the anchor bolt diameter, is used here. Item #2121 asks for the "foundation bolt length" and keys 18 times the diameter, the figure the other items give for the sleeve length.

[^mix-key]: The bank keys 1 : 2 : 4 as the proportion foundations are built of (PIPE Bank #2107, #3250). The mix table of the chapter (p. 585) lists 1 : 2 : 4 for reinforced concrete floors, beams and columns and 1 : 3 : 5 for foundations and footings. A machine foundation is reinforced and carries dynamic loads, which is consistent with the richer 1 : 2 : 4 mix; for a theory item, 1 : 2 : 4 is the keyed answer.

[^alco-speed]: The problem sheet reads "an engine with specific speed of 1200 rpm." Specific speed is a turbomachine quantity and has no place in a foundation problem; the 1200 rpm is the engine speed $N$ of the empirical formula.

[^ibong98]: IBONG PIPE #98 asks for the sacks of cement for a 12 ft by 14 ft by 15 ft foundation of 1 : 2 : 4 concrete and keys 598. The volume is 2520 ft³ (71.36 m³). The chapter's table gives $(7.8)(71.36) = 557$ sacks, and the parts method with 40 kg bags and 1500 kg/m³ gives 382; neither matches the key, and the item does not state the method or the sack size, so it is not worked here. The key corresponds to about 8.4 sacks per m³.

[^materials]: These are standard figures for 1 : 2 : 4 concrete by dry volume. The seven parts of dry material make about 1/1.54 of their volume as compacted concrete, so one cubic yard needs $1.54/7 = 0.22\ \text{yd}^3 = 5.9\ \text{ft}^3$ of cement, which is 6 sacks at 1 ft³ per sack, $2(0.22) = 0.44\ \text{yd}^3$ of sand and $4(0.22) = 0.88\ \text{yd}^3$ of stone. *(standard textbook result)*

[^f34]: The key's last lines read "$W_e$ = 96 kN (1/0.00981) = 9,736.31 kg". The division gives 9,785.9 kg. The printed choice C, 9,736 kg, repeats the transposition, so a board key built on this page shows 9,736. The physics is 9,786 kg, a difference of 0.5 %.
