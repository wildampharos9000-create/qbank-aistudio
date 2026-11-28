---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Shafts & keys"
subtopic:
  - Types of keys
  - Key strength in shear and crushing
  - Splines
  - Effect of a keyway on the shaft
  - Rigid and flexible couplings
  - Muff coupling design
  - Flange coupling design
concepts:
  - sunk, saddle, Woodruff and gib-head keys
  - shear and crushing of a key
  - shaft strength factor
  - muff and clamp couplings
  - Oldham coupling and universal joint
  - bushed-pin flexible coupling
  - hub, flange and bolt design
sources:
  - "Mallare, Lesson 04 Keys and Coupling, slides 1-54"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
---
# Keys and Couplings

> [!abstract] Overview
> - **Section 1** defines keys and couplings and where each is used.
> - **Section 2** covers the types of keys and splines.
> - **Section 3** gives the two failure modes of a key, shear and crushing, their formulas, and the same for splines.
> - **Section 4** gives the loss of shaft strength caused by a keyway.
> - **Section 5** covers couplings: rigid against flexible, and the types of each.
> - **Section 6** sets out the design of the muff coupling and the flange coupling, part by part, in the order the torque passes through them.
> - **Section 7** works Examples 13.1, 13.3, 13.4, 13.6 and 13.10 and the bonus Example 13.2.

**Sources.** Mallare, *Keys and Coupling*, 54 slides, cited as *(Mallare L04, slide n)*. Example numbers (13.1 and so on) are the deck's own.

**How to read this pack.** Every calculation in this lesson is one idea used repeatedly: **torque = (allowable stress) × (resisting area) × (radius at which that area acts)**. Sections 3 and 6 apply it to the key, the muff, the hub, the flange and the bolts in turn.

**Assumed background.** The torque from power and speed, and solid and hollow shaft torsion, from [[D5A.3 Shaft Design]]. The question-bank notes are [[Shafts & keys]] and [[Couplings]].

## 1. Keys and couplings

A shaft does not work alone. The torque has to pass from the shaft into a gear or pulley, or into another shaft. *(Mallare L04, slide 2)*

- **Keys connect a shaft to the hub (boss) of a machine element.**
- **Couplings connect two shafts to each other.**

> [!info] Key
> A **key** is a temporary fastening inserted **parallel to the axis of the shaft**, between the shaft and the hub. It prevents relative rotation between the two, so that the full torque is transmitted.
>
> Material: usually mild steel drawn bar.
>
> *(Mallare L04, slide 4)*

> [!info] Keyway
> A **keyway** is the slot cut in the shaft and in the hub to receive the key. The slot in the shaft is also called the keyseat.
>
> *(Mallare L04, slides 2 and 4)*

![[14.4-01-shaft-key-keyway-names.png|480]]
*Shaft key, keyseat (in the shaft), keyway (in the hub) and bore. Slide 2.*

Keys attach gears (gearboxes), pulleys (conveyors), sprockets, flywheels (engines), impellers (centrifugal pumps), fan hubs and coupling hubs to their shafts. *(Mallare L04, slide 5)*

![[14.4-02-square-and-flat-key-on-gear-shaft.png|440]]
*Square and flat keys, and a gear keyed to its shaft. Slide 5.*

> [!info] Coupling
> A **coupling** is a mechanical device that connects two shafts together at their ends.
>
> Shafts are made in standard lengths, usually **up to 7 m**. Couplings join lengths to span longer distances, and connect a driver (motor) to a driven unit (pump, generator).
>
> *(Mallare L04, slide 6)*

![[14.4-03-types-of-couplings-chart.png|380]]
*Types of couplings: rigid, sleeve, flange, clamp, bushed, universal, gear, Oldham, jaw, bellows, diaphragm, fluid. Slide 6.*

| Purpose of a coupling | Example |
|---|---|
| Connect two shafts | Motor to pump |
| Accommodate misalignment | Motor to pump |
| Absorb vibration | Compressor drive |
| Absorb shock loads | Crushers |
| Allow axial movement | Some industrial drives |
| Reduce torsional vibration | Engine drivetrain |
| Provide overload protection | Industrial machinery |
| Disconnect shafts | Maintenance |
| Connect high-power or high-speed shafts | Turbine to generator, compressor drives |

*(Mallare L04, slide 7)*

## 2. Types of keys

### 2.1 Sunk keys

> [!info] Sunk key
> A **sunk key** sits half in the keyway of the shaft and half in the keyway of the hub.
>
> *(Mallare L04, slide 9)*

![[14.4-04-square-and-rectangular-sunk-key.png|380]]
*Square sunk key (b = h) and rectangular (flat) sunk key (b > h): half in the shaft, half in the hub. Slide 9.*

| Sunk key | Proportions | Notes |
|---|---|---|
| **Square** | $w = h = D/4$ | The standard general-purpose key |
| **Flat (rectangular)** | $w = D/4$, thickness less than the width | Used where the hub is thin; usually tapered **1 in 100** on top so that it wedges |
| **Parallel** | No taper | Used where the gear or pulley must **slide along the shaft** while turning with it |
| **Gib-head** | Tapered key with a head forged on one end | The head makes the key **easy to withdraw** for maintenance |
| **Woodruff** | Semicircular disc in a semicircular seat | **Tilts in its seat to align with the hub**, so it suits **tapered shafts** |

*(Mallare L04, slides 9 and 10)*

![[14.4-05-taper-sunk-key.png|480]]
*Taper sunk key: width w, thickness t, top tapered 1 in 100. Slide 9.*

![[14.4-06-gib-head-key.png|440]]
*Gib-head key: taper 1:100 on top, head at 38° for the drift used to withdraw it. Slide 10.*

![[14.4-07-woodruff-key.png|440]]
*Woodruff key: a semicircular disc sitting in a semicircular seat in the shaft, so it can tilt to suit a tapered hub. Slide 11.*

![[14.4-09-feather-keys.png|480]]
*Feather keys: parallel keys fixed to the shaft (a) or to the hub (b), so the hub can slide along the shaft. Slide 12.*

### 2.2 Saddle keys

> [!info] Saddle key
> A **saddle key** has a keyway **in the hub only**. Its underside is curved to sit on the plain surface of the shaft.
>
> It transmits power **entirely by friction**, so it suits only very light loads such as hand cranks and light idler pulleys.
>
> *(Mallare L04, slide 10)*

![[14.4-08-saddle-and-tangent-keys.png|480]]
*Flat and hollow saddle keys (keyway in the hub only), and tangent keys. Slide 12.*

> [!tip] Quick fact
> A saddle key has no keyway in the shaft and drives by friction.

### 2.3 Splines

> [!info] Spline
> **Splines** are several keys machined **integral with the shaft**, fitting into matching grooves in the hub. They are used when the torque is too high for a single key.
>
> They carry very high torque and allow the hub to **slide axially under load**. Application: automotive sliding-gear transmissions and drive shafts.
>
> *(Mallare L04, slide 13)*

![[14.4-10-splined-gear-shaft.png|340]]
*Splined shaft with its sliding gear, from an automotive gearbox. Slide 13.*

### 2.4 Comparison

| Key type | Load capacity | Axial sliding | Typical application |
|---|---|---|---|
| **Square or rectangular** | Medium to high | No, unless parallel | General machinery, pulleys |
| **Woodruff** | Low to medium | No | Machine tools, automotive timing |
| **Gib-head** | Medium | No | Agricultural machinery (easy removal) |
| **Spline** | Very high | Yes | Automotive transmissions |

*(Mallare L04, slide 14)*

## 3. Strength of a key

### 3.1 The two failure modes

The key is a rectangular block held between the shaft and the hub. The torque reaches it as a force $F$ acting at the surface of the shaft, at radius $D/2$:

$$F = \frac{T}{D/2} = \frac{2T}{D}$$

That force can fail the key in two ways. *(Mallare L04, slide 15)*

![[14.4-11-key-failure-photos.png|440]]
*Test pieces after failure: key shearing, shaft crushing, shaft breaking, hub crushing. Slide 15.*

| Failure | What happens | Resisting area |
|---|---|---|
| **Shear** | The key is sliced along the plane where shaft meets hub | $w \times L$ |
| **Crushing** (compression) | The side face of the key is crushed against the wall of the keyway | $\dfrac{h}{2} \times L$ |

The crushing area uses **half the key height**, because only half of the key is in the shaft and half in the hub; each half bears on one keyway wall.

### 3.2 Formulas

> [!info] Shear of a key
> $T = S_s\,w\,L\,\dfrac{D}{2}$, so $S_s = \dfrac{2T}{w\,L\,D}$
>
> *(Mallare L04, slide 16)*

> [!info] Crushing of a key
> $T = S_c\,\dfrac{h}{2}\,L\,\dfrac{D}{2}$, so $S_c = \dfrac{4T}{h\,L\,D}$
>
> *(Mallare L04, slide 16)*

![[14.4-12-key-shear-and-crushing-areas.png|450]]
*Shearing area w × L and crushing area (h/2) × L of a key, with the two stress formulas. The slide writes the crushing stress as S_s; it is the crushing stress S_c of Section 3.2. Slide 16.*

$T$ is the torque (N·mm), $D$ the shaft diameter, $L$ the key length, $w$ the key width, $h$ the key thickness, $S_s$ the shear stress and $S_c$ the crushing stress.

**For a square key the crushing stress is twice the shear stress.** Dividing the two formulas, $S_c/S_s = 2w/h$, which is 2 when $w = h$. A square key is therefore equally strong in both modes exactly when the material's allowable crushing stress is twice its allowable shear stress. *(Mallare L04, slide 16)*

**Design to the weaker mode.** Find the length needed for shear and the length needed for crushing, and use the larger.

> [!tip] Quick fact
> Shear area is $w \times L$; crushing area is $(h/2) \times L$. The force acts at the shaft radius: $F = 2T/D$.
> Find the length for shear and the length for crushing, and use the longer.

### 3.3 Splines

The load is shared by all the teeth, so the shear formula is divided by the number of splines $N_t$. *(Mallare L04, slide 17)*

$$S_s = \frac{2T}{w\,L\,D\,N_t}$$

![[14.4-13-spline-sections.png|320]]
*Spline sections with 4, 6, 10 and 16 splines: width W, depth h, minor and major diameters d and D. Slide 17.*

> [!tip] Quick fact
> Splines divide the key shear stress by the number of teeth.

## 4. Effect of a keyway on shaft strength

**Cutting a keyway removes material and leaves sharp corners.** It reduces the load capacity of the shaft by roughly 25 %. *(Mallare L04, slide 18)*

![[14.4-14-keyway-in-shaft-proportions.png|300]]
*Keyway in a shaft of diameter D: width b ≈ D/4, depth h ≈ D/8. Slide 18.*

> [!info] Shaft strength factor
> The **shaft strength factor** $e$ is the ratio of the torsional strength of the shaft with a keyway to that of the same shaft without one (H. F. Moore's formula).
>
> Formula: $e = 1 - 0.2\left(\dfrac{w}{d}\right) - 1.1\left(\dfrac{h}{d}\right)$
>
> $w$ is the width of the keyway, $d$ the shaft diameter, and $h$ the **depth of the keyway in the shaft**, which is half the key thickness: $h = t/2$.
>
> Example: for a square key with $w = d/4$ and $h = d/8$, $e = 1 - 0.2(0.25) - 1.1(0.125) = 0.8125$.
>
> *(Mallare L04, slides 18 and 26)*

The torque the keyed shaft can carry is $T = e \times \dfrac{\pi}{16}\,S_s\,d^3$.

> [!tip] Quick fact
> A keyway reduces the load capacity of the shaft by roughly 25 %. In the shaft strength factor, $h$ is the keyway depth, half the key thickness.

## 5. Couplings

### 5.1 Rigid and flexible

| | **Rigid coupling** | **Flexible coupling** |
|---|---|---|
| Alignment | Requires the two shafts to be accurately in line | Accommodates slight lateral (parallel) or angular misalignment |
| Shock | Transmits it unchanged | Can absorb shock loads |
| Risk | Misalignment produces severe bending stress in the shafts and destroys the bearings | |

*(Mallare L04, slide 28)*

![[14.4-15-rigid-vs-flexible-coupling.png|480]]
*Rigid coupling (needs precise alignment) beside a flexible one (allows misalignment). Slide 28.*

> [!tip] Quick fact
> Rigid couplings need accurate alignment and do not tolerate misalignment.

### 5.2 Rigid couplings

| Type | Construction | Notes |
|---|---|---|
| **Sleeve or muff coupling** | A hollow cylinder slipped over the two shaft ends and locked with a gib-head key | The simplest coupling |
| **Clamp or split-muff coupling** | The sleeve is split in two halves and bolted together | The heavy shafts need not be moved to fit or remove it; it also grips by friction |
| **Flange coupling** | Two flanged hubs, each keyed to its shaft, bolted face to face | Used for heavy duty, such as turbines |

*(Mallare L04, slides 29, 36 and 37)*

![[14.4-16-sleeve-muff-coupling.png|340]]
*Sleeve or muff coupling: one hollow cylinder over both shaft ends. Slide 29.*

![[14.4-17-split-muff-clamp-coupling.png|380]]
*Clamp or split-muff coupling: the sleeve in two halves, bolted together. Slide 29.*

### 5.3 Flexible couplings

| Type | Misalignment handled | How |
|---|---|---|
| **Oldham coupling** | **Lateral (parallel)** | A central disc slides between the two halves |
| **Universal (Hooke's) joint** | **Angular** | Cross-piece between two yokes; rear-wheel-drive propeller shafts |
| **Bushed-pin flexible coupling** | Slight offset, and **vibration and shock** | Looks like a flange coupling, with **rubber bushes around the pins** |

*(Mallare L04, slides 34 and 35)*

![[14.4-18-oldham-coupling.png|380]]
*Oldham coupling: the central disc slides in the slots of both halves and takes up parallel offset. Slide 34.*

![[14.4-19-universal-joint.png|370]]
*Universal (Hooke's) joint: a cross-piece between two yokes takes up angular misalignment. Slide 34.*

![[14.4-20-bushed-pin-flexible-coupling.png|480]]
*Bushed-pin flexible coupling, exploded: flanges, pins with rubber and brass bushes, keys, driving and driven shafts. Slide 35.*

| Category | Alignment requirement | Shock absorption | Example |
|---|---|---|---|
| Rigid | Perfect alignment | None | Flange coupling (turbines) |
| Flexible, lateral | Slight offset allowed | Low | Oldham coupling |
| Flexible, angular | High angle allowed | Low | Universal joint |
| Flexible, shock | Slight offset allowed | High | Bushed-pin coupling |

*(Mallare L04, slide 36)*

> [!tip] Quick fact
> Oldham: parallel offset. Universal joint: angle. Bushed-pin: shock.

### 5.4 The rigid flange coupling

**Construction:** two cast-iron flanges (hubs), each keyed to its shaft, bolted together face to face. *(Mallare L04, slide 37)*

> [!info] Protective-type flange coupling
> In a **protective-type** flange coupling the bolt heads and nuts are recessed inside a projecting rim on each flange, so that they cannot catch a worker's clothing.
>
> *(Mallare L04, slide 37)*

![[14.4-21-protective-flange-coupling-section.png|340]]
*Half section through a flange coupling: recessed bolt heads, spacer plate, large fillet radius at the hub. Slide 37.*

![[14.4-22-flange-drawing-bolt-circle.png|480]]
*Working drawing of one flange: bolt holes on the bolt circle, keyway in the bore, flange and hub thicknesses. Slide 37.*

**Ways it can fail** under a torque overload *(Mallare L04, slide 38)*:

1. **Hub torsion:** the cast-iron hub fails as a hollow shaft.
2. **Flange shear:** the flange shears off the hub around their junction.
3. **Bolt shear:** the bolts are sheared at the mating faces.

![[14.4-23-rigid-flange-coupling-parts.png|440]]
*Rigid flange coupling: left-hand and right-hand flanges, shafts, key, nuts and bolts (pins). Slide 38.*

To these are added the shaft and the key, and crushing of the bolts and key.

## 6. Coupling design

### 6.1 The order of design

A coupling is a chain. The power passes from the driving shaft through the key into the hub, across the bolts or sleeve, and into the driven shaft. **Design from the inside out**, because each part needs the dimensions of the one before it. *(Mallare L04, slide 41)*

1. **Shaft:** find $d$.
2. **Key:** find $w$, $t$ and $L$.
3. **Hub and flange, or sleeve.**
4. **Bolts** (flange coupling).

**The safe torque of the assembly is the lowest of the torque capacities of its parts.** *(Mallare L04, slide 40)*

> [!tip] Quick fact
> The safe torque of a coupling is the lowest torque capacity of its parts.
> Apply the service factor to the torque before sizing anything: $T_{max} = T_{mean} \times SF$.

### 6.2 Muff coupling

| Part | Proportion or formula |
|---|---|
| Sleeve outside diameter | $D = 2d + 13\ \text{mm}$ |
| Sleeve length | $L = 3.5\,d$ |
| Sleeve, checked as a hollow shaft | $T = \dfrac{\pi}{16}\,\tau_c\left(\dfrac{D^4 - d^4}{D}\right)$ |
| Key length in each shaft | $l = L/2$ |
| Key in shear | $T = l\,w\,\tau\,\dfrac{d}{2}$ |
| Key in crushing | $T = l\,\dfrac{t}{2}\,\sigma_c\,\dfrac{d}{2}$ |

*(Mallare L04, slides 32 and 33)*

> [!tip] Quick fact
> A muff coupling key is in two halves: each shaft has $L/2$ of key length.

### 6.3 Flange coupling

Usual proportions, with $d$ the shaft diameter *(Mallare L04, slides 39, 44 to 46)*:

| Dimension | Proportion |
|---|---|
| Hub outside diameter | $D = 2d$ |
| Hub length | $L = 1.5\,d$ |
| Bolt pitch circle diameter | $D_1 = 3d$ |
| Flange outside diameter | $D_2 = 4d$ |
| Flange thickness | $t_f = 0.5\,d$ |
| Protective rim thickness | $t_p = 0.25\,d$ |
| Number of bolts | 3 for $d$ below 40 mm |

![[14.4-24-unprotected-flange-coupling-proportions.png|500]]
*Unprotected flange coupling with its proportions: hub D = 2d, hub length L = 1.5d, bolt circle D1 = 3d, flange D2 = 4d, flange thickness tf. Slide 39.*

Strength equations, each of the form stress × area × radius:

| Part and failure | Equation |
|---|---|
| **Hub** in torsion, as a hollow shaft | $T = \dfrac{\pi}{16}\,\tau_c\left(\dfrac{D^4 - d^4}{D}\right)$ |
| **Flange** in shear at the hub | $T = \pi D\,t_f\,\tau_c \times \dfrac{D}{2} = \dfrac{\pi D^2}{2}\,\tau_c\,t_f$ |
| **Bolts** in shear | $T = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$ |
| **Bolts** in crushing | $T = n\,d_1\,t_f\,\sigma_{cb}\,\dfrac{D_1}{2}$ |
| **Key** in shear and crushing | as in Section 3 |

![[14.4-25-bolt-shear-forces-on-pitch-circle.png|340]]
*Each bolt carries a force P at the pitch circle D; the bolts are sheared across their cross-section d1. Slide 40.*

*(Mallare L04, slides 39 and 40)*

$\tau_c$ is the allowable shear stress of the cast iron, $d_1$ the bolt diameter, $n$ the number of bolts, $D_1$ the bolt pitch circle diameter, $\tau_b$ the bolt shear stress and $\sigma_{cb}$ the bolt crushing stress.

The flange equation is read as follows: the flange would shear off around a cylinder of circumference $\pi D$ and height $t_f$; that area, times the stress, is a force acting at radius $D/2$.

In reviewer notation the bolt equations are written $T = \dfrac{F_b D_{bc}}{2}$ with $F_b = S_s\,\dfrac{\pi}{4}D_b^2\,N_B$ in shear and $F_b = S_c\,t\,D_b\,N_B$ in compression. *(Mallare L04, slide 40)*

**Service factor.** When a service factor is given, the design torque is the mean torque multiplied by it: $T_{max} = T_{mean} \times SF$. *(Mallare L04, slide 43)*

> [!tip] Quick fact
> Bolts act at the pitch circle radius $D_1/2$; the flange shears at the hub radius $D/2$. Bolt crushing area is $d_1 \times t_f$ per bolt.
> The hub must be at least as long as the key.

## 7. Worked examples

> [!example] Worked Example 1. Rectangular key for a 50 mm shaft (Example 13.1)
> Design the rectangular key for a shaft of 50 mm diameter. The shearing and crushing stresses for the key material are 42 MPa and 70 MPa. *(Mallare L04, slides 19 to 22)*
>
> **Basis.** No torque is given, so the key is made strong enough to carry the full torque the shaft can transmit. The shaft is taken to be of the same material as the key, $\tau = 42\ \text{MPa}$. The cross-section comes from a standard table.
>
> **Key cross-section** for a 50 mm shaft
>
> $w = 16\ \text{mm}$, $t = 10\ \text{mm}$
>
> **Torque the shaft can transmit**
>
> $T = \dfrac{\pi}{16}\,\tau\,d^3 = \dfrac{\pi}{16}(42)(50)^3 = 1\,030\,835\ \text{N·mm}$
>
> **Length for shear**
>
> $T = l\,w\,\tau\,\dfrac{d}{2}$
>
> $1\,030\,835 = l\,(16)(42)(25) = 16\,800\,l$
>
> $l = 61.36\ \text{mm}$
>
> **Length for crushing**
>
> $T = l\,\dfrac{t}{2}\,\sigma_c\,\dfrac{d}{2}$
>
> $1\,030\,835 = l\,(5)(70)(25) = 8750\,l$
>
> $l = 117.8\ \text{mm}$
>
> > [!success] Answer
> > Crushing governs. Key: **16 mm wide, 10 mm thick, 120 mm long** (117.8 mm rounded up).

> [!example] Worked Example 2. Key for a motor shaft, and comparison with the shaft (Example 13.3)
> A 15 kW, 960 rpm motor has a mild steel shaft of 40 mm diameter with an extension of 75 mm. The permissible shear and crushing stresses for the mild steel key are 56 MPa and 112 MPa. Design the keyway in the shaft extension, and check the shear strength of the key against the normal strength of the shaft. *(Mallare L04, slides 23 to 26)*
>
> **Torque**
>
> $T = \dfrac{60P}{2\pi N} = \dfrac{60(15\,000)}{2\pi(960)} = 149.21\ \text{N·m} = 149\,208\ \text{N·mm}$
>
> **Key proportions.** The crushing stress is twice the shear stress, so a **square key** is equally strong in both modes.
>
> $w = \dfrac{d}{4} = \dfrac{40}{4} = 10\ \text{mm}$; $t = 10\ \text{mm}$
>
> Keyway depth in the shaft: $h = \dfrac{t}{2} = 5\ \text{mm}$
>
> **Torque capacity of the key in shear**, with the full extension as its length, $l = 75\ \text{mm}$
>
> $T_{key} = l\,w\,\tau\,\dfrac{d}{2} = (75)(10)(56)(20) = 840\,000\ \text{N·mm}$
>
> **Strength of the shaft with the keyway**
>
> $e = 1 - 0.2\left(\dfrac{w}{d}\right) - 1.1\left(\dfrac{h}{d}\right) = 1 - 0.2\left(\dfrac{10}{40}\right) - 1.1\left(\dfrac{5}{40}\right) = 1 - 0.05 - 0.1375 = 0.8125$
>
> $T_{shaft} = e\,\dfrac{\pi}{16}\,\tau\,d^3 = (0.8125)\dfrac{\pi}{16}(56)(40)^3 = 571\,770\ \text{N·mm}$
>
> **Comparison**
>
> $\dfrac{T_{key}}{T_{shaft}} = \dfrac{840\,000}{571\,770} = 1.47$
>
> > [!success] Answer
> > Key **10 mm × 10 mm**, keyway **5 mm deep** in the shaft, 75 mm long. The key in shear is **1.47 times** as strong as the keyed shaft.

The working torque, 149 N·m, is far below both capacities. In crushing the key carries $(75)(5)(112)(20) = 840\,000\ \text{N·mm}$, equal to its shear capacity, as expected for a square key with $\sigma_c = 2\tau$.

> [!example] Worked Example 3. Muff coupling (Example 13.4)
> Design a muff coupling to connect two steel shafts transmitting 40 kW at 350 rpm. For the shafts and key, of plain carbon steel, the allowable shear and crushing stresses are 40 MPa and 80 MPa. The muff is cast iron with an allowable shear stress of 15 MPa. *(Mallare L04, slides 30 to 33)*
>
> **Torque**
>
> $T = \dfrac{60(40\,000)}{2\pi(350)} = 1091.35\ \text{N·m} = 1\,091\,350\ \text{N·mm}$
>
> **Shaft**
>
> $d = \sqrt[3]{\dfrac{16T}{\pi\tau}} = \sqrt[3]{\dfrac{16(1\,091\,350)}{\pi(40)}} = 51.8\ \text{mm}$; adopt $d = 55\ \text{mm}$
>
> **Sleeve proportions**
>
> $D = 2d + 13 = 2(55) + 13 = 123\ \text{mm}$; adopt 125 mm
>
> $L = 3.5\,d = 3.5(55) = 192.5\ \text{mm}$; adopt 195 mm
>
> **Check of the sleeve** as a hollow shaft
>
> $\tau_c = \dfrac{16\,T\,D}{\pi(D^4 - d^4)} = \dfrac{16(1\,091\,350)(125)}{\pi(125^4 - 55^4)} = 2.96\ \text{MPa}$
>
> $2.96\ \text{MPa} < 15\ \text{MPa}$: safe.
>
> **Key.** $\sigma_c = 2\tau$, so a square key; for $d = 55\ \text{mm}$, $w = t = 18\ \text{mm}$. Length in each shaft: $l = L/2 = 97.5\ \text{mm}$.
>
> **Check of the key in shear**
>
> $\tau = \dfrac{T}{l\,w\,(d/2)} = \dfrac{1\,091\,350}{(97.5)(18)(27.5)} = 22.61\ \text{MPa}$
>
> $22.61\ \text{MPa} < 40\ \text{MPa}$: safe.
>
> **Check of the key in crushing**
>
> $\sigma_c = \dfrac{T}{l\,(t/2)\,(d/2)} = \dfrac{1\,091\,350}{(97.5)(9)(27.5)} = 45.23\ \text{MPa}$
>
> $45.23\ \text{MPa} < 80\ \text{MPa}$: safe.
>
> > [!success] Answer
> > Shaft **55 mm**; muff **125 mm** outside diameter, **195 mm** long; key **18 mm × 18 mm**, 195 mm in total (97.5 mm in each shaft).

> [!example] Worked Example 4. Protective flange coupling (Example 13.6)
> Design a cast iron protective-type flange coupling to transmit 15 kW at 900 rpm from an electric motor to a compressor. The service factor is 1.35. Permissible stresses: shear for shaft, bolt and key material 40 MPa; crushing for bolt and key 80 MPa; shear for cast iron 8 MPa. *(Mallare L04, slides 42 to 46)*
>
> **Design torque**
>
> $T_{mean} = \dfrac{60(15\,000)}{2\pi(900)} = 159.15\ \text{N·m} = 159\,155\ \text{N·mm}$
>
> $T_{max} = T_{mean} \times SF = 159\,155(1.35) = 214\,859\ \text{N·mm}$
>
> **Shaft**
>
> $d = \sqrt[3]{\dfrac{16(214\,859)}{\pi(40)}} = 30.13\ \text{mm}$; adopt $d = 35\ \text{mm}$
>
> **Hub**
>
> $D = 2d = 70\ \text{mm}$; $L = 1.5\,d = 52.5\ \text{mm}$
>
> $\tau_c = \dfrac{16\,T_{max}\,D}{\pi(D^4 - d^4)} = \dfrac{16(214\,859)(70)}{\pi(70^4 - 35^4)} = 3.40\ \text{MPa} < 8\ \text{MPa}$: safe.
>
> **Key**, standard for $d = 35\ \text{mm}$: $w = 12\ \text{mm}$, $t = 8\ \text{mm}$, $l = L = 52.5\ \text{mm}$
>
> $\tau_k = \dfrac{T_{max}}{l\,w\,(d/2)} = \dfrac{214\,859}{(52.5)(12)(17.5)} = 19.49\ \text{MPa} < 40\ \text{MPa}$: safe.
>
> $\sigma_{ck} = \dfrac{T_{max}}{l\,(t/2)\,(d/2)} = \dfrac{214\,859}{(52.5)(4)(17.5)} = 58.47\ \text{MPa} < 80\ \text{MPa}$: safe.
>
> **Flange**
>
> $t_f = 0.5\,d = 17.5\ \text{mm}$; protective rim $t_p = 0.25\,d \approx 9\ \text{mm}$; outside diameter $D_2 = 4d = 140\ \text{mm}$
>
> $\tau_c = \dfrac{2\,T_{max}}{\pi D^2\,t_f} = \dfrac{2(214\,859)}{\pi(70)^2(17.5)} = 1.60\ \text{MPa} < 8\ \text{MPa}$: safe.
>
> **Bolts**
>
> $D_1 = 3d = 105\ \text{mm}$; $n = 3$ for $d < 40\ \text{mm}$
>
> $T_{max} = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$
>
> $214\,859 = 3\left(\dfrac{\pi}{4}\right)d_1^2(40)(52.5)$, so $d_1^2 = 43.42$ and $d_1 = 6.59\ \text{mm}$; adopt **M8**
>
> $\sigma_{cb} = \dfrac{T_{max}}{n\,d_1\,t_f\,(D_1/2)} = \dfrac{214\,859}{(3)(8)(17.5)(52.5)} = 9.74\ \text{MPa} < 80\ \text{MPa}$: safe.
>
> > [!success] Answer
> > | Part | Dimensions |
> > |---|---|
> > | Shaft | 35 mm |
> > | Hub | 70 mm diameter, 52.5 mm long |
> > | Key | 12 mm × 8 mm × 52.5 mm |
> > | Flange | 17.5 mm thick, 140 mm outside diameter, 9 mm protective rim |
> > | Bolts | 3 of M8 on a 105 mm pitch circle |

![[14.4-26-flange-coupling-named-parts.png|306]]
*Flange coupling with its parts named: shaft 1, shaft 2, hubs, flanges, nuts and bolts, as designed in Worked Examples 4 and 5. Slide 52.*

> [!example] Worked Example 5. Checking an existing flange coupling (Example 13.10)
> Two 35 mm shafts are connected by a flanged coupling with 6 bolts on a 125 mm bolt circle. The shafts transmit 800 N·m at 350 rpm. Safe stresses: shaft in shear 63 MPa; bolts 56 MPa; cast iron coupling 10 MPa; key 46 MPa. Find (1) the bolt diameter, (2) the flange thickness, (3) the key dimensions, (4) the hub length, (5) the power transmitted. *(Mallare L04, slides 47 to 51)*
>
> **(5) Power**
>
> $P = \dfrac{2\pi N T}{60} = \dfrac{2\pi(350)(800)}{60} = 29\,322\ \text{W} = 29.32\ \text{kW}$
>
> **(1) Bolt diameter**, from shear
>
> $T = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$
>
> $800\,000 = 6\left(\dfrac{\pi}{4}\right)d_1^2(56)(62.5) = 16\,493\,d_1^2$
>
> $d_1^2 = 48.50$, so $d_1 = 6.96\ \text{mm}$; adopt **M8**
>
> **(2) Flange thickness**, with hub diameter $D = 2d = 70\ \text{mm}$
>
> $T = \dfrac{\pi D^2}{2}\,\tau_c\,t_f$
>
> $800\,000 = \dfrac{\pi(70)^2}{2}(10)\,t_f = 76\,969\,t_f$
>
> $t_f = 10.39\ \text{mm}$; adopt 11 mm
>
> **(3) Key**, standard for $d = 35\ \text{mm}$: $w = 12\ \text{mm}$, $t = 8\ \text{mm}$. Length from shear:
>
> $T = l\,w\,\tau_k\,\dfrac{d}{2}$
>
> $800\,000 = l\,(12)(46)(17.5) = 9660\,l$
>
> $l = 82.8\ \text{mm}$; adopt 83 mm
>
> **(4) Hub length.** The rule $L = 1.5\,d$ gives 52.5 mm, but the hub must hold the whole key, so $L = 83\ \text{mm}$.
>
> > [!success] Answer
> > (1) $d_1 = 6.96\ \text{mm}$, use M8. (2) $t_f = 10.39\ \text{mm}$, use 11 mm. (3) Key 12 mm × 8 mm × 83 mm. (4) Hub length 83 mm. (5) $P = 29.32\ \text{kW}$.[^ex1310-shaft]

> [!example] Worked Example 6. Key length by the maximum shear stress theory (Example 13.2, bonus question)
> A 45 mm shaft is made of steel with a yield strength of 400 MPa. A parallel key 14 mm wide and 9 mm thick, of steel with a yield strength of 340 MPa, is to be used. Find the length of key required if the shaft is loaded to its maximum permissible torque. Use the maximum shear stress theory and a factor of safety of 2. *(Mallare L04, slide 53)*
>
> **Basis.** By the maximum shear stress theory the yield strength in shear is half the yield strength in tension. Allowable shear stress $= \dfrac{S_y}{2 \times FS}$; allowable crushing stress $= \dfrac{S_y}{FS}$.
>
> **Allowable stresses**
>
> Shaft in shear: $\tau = \dfrac{400}{2(2)} = 100\ \text{MPa}$
>
> Key in shear: $\tau_k = \dfrac{340}{2(2)} = 85\ \text{MPa}$
>
> Key in crushing: $\sigma_{ck} = \dfrac{340}{2} = 170\ \text{MPa}$
>
> **Maximum torque of the shaft**
>
> $T = \dfrac{\pi}{16}\,\tau\,d^3 = \dfrac{\pi}{16}(100)(45)^3 = 1\,789\,235\ \text{N·mm}$
>
> **Length for shear**
>
> $l = \dfrac{T}{w\,\tau_k\,(d/2)} = \dfrac{1\,789\,235}{(14)(85)(22.5)} = 66.8\ \text{mm}$
>
> **Length for crushing**
>
> $l = \dfrac{T}{(t/2)\,\sigma_{ck}\,(d/2)} = \dfrac{1\,789\,235}{(4.5)(170)(22.5)} = 103.9\ \text{mm}$
>
> > [!success] Answer
> > Crushing governs: $l = 103.9\ \text{mm}$; use **104 mm**.

The second bonus question (Example 13.8: a flange coupling for 90 kW at 250 rpm, shaft stress 40 MPa, twist not over 1° in 20 diameters, bolt stress 30 MPa) follows the sequence of Worked Example 4 with one change: the shaft is sized for strength and for rigidity, and the larger diameter is used. Self-check 8 does that first step. *(Mallare L04, slide 53)*

> [!tip] Quick fact
> When no torque is given, the key is designed for the full torque capacity of the shaft.

## 8. Self-checks

> [!question]- 1. A 60 mm shaft transmits 1500 N·m through a key 18 mm wide, 11 mm thick and 90 mm long. Find the shear and crushing stresses in the key.
> > [!success]- Answer
> > $S_s = 2T/(wLD) = 2(1\,500\,000)/[(18)(90)(60)] = 30.9\ \text{MPa}$. $S_c = 4T/(hLD) = 4(1\,500\,000)/[(11)(90)(60)] = 101\ \text{MPa}$.

> [!question]- 2. Why is half the key thickness used in the crushing formula?
> > [!success]- Answer
> > Half of the key lies in the shaft and half in the hub. The force is passed on through the side face of each half, so the bearing area on either part is $(h/2) \times L$.

> [!question]- 3. A key material has an allowable crushing stress equal to twice its allowable shear stress. Which key cross-section is equally strong in both modes?
> > [!success]- Answer
> > A square key. $S_c/S_s = 2w/h$, which equals 2 when $w = h$.

> [!question]- 4. A shaft carries 2000 N·m through 6 splines, each 8 mm wide and 60 mm long, on a 50 mm shaft. Find the shear stress in the splines.
> > [!success]- Answer
> > $S_s = 2T/(wLDN_t) = 2(2\,000\,000)/[(8)(60)(50)(6)] = 27.8\ \text{MPa}$.

> [!question]- 5. Which coupling suits each case: (a) two shafts parallel but offset by a small amount, (b) two shafts meeting at an angle, (c) a drive with shock loading and slight misalignment?
> > [!success]- Answer
> > (a) Oldham coupling. (b) Universal (Hooke's) joint. (c) Bushed-pin flexible coupling.

> [!question]- 6. Which key transmits torque by friction alone, and which suits a tapered shaft?
> > [!success]- Answer
> > The saddle key works by friction only and is limited to light loads. The Woodruff key tilts in its seat to align with the hub and suits tapered shafts.

> [!question]- 7. A keyway 12 mm wide and 4 mm deep is cut in a 40 mm shaft. By what fraction is the torsional strength reduced?
> > [!success]- Answer
> > $e = 1 - 0.2(12/40) - 1.1(4/40) = 1 - 0.06 - 0.11 = 0.83$. The strength is reduced by 17 %.

> [!question]- 8. A shaft transmits 90 kW at 250 rpm. The allowable shear stress is 40 MPa and the twist must not exceed 1° in 20 diameters. Taking $G = 84\ \text{GPa}$, find the diameter.
> > [!success]- Answer
> > $T = 60(90\,000)/(2\pi \times 250) = 3437.7\ \text{N·m}$. Strength: $d = \sqrt[3]{16(3\,437\,700)/(\pi \times 40)} = 75.9\ \text{mm}$. Rigidity, with $L = 20d$ and $\theta = \pi/180$: $d^3 = \dfrac{32\,T(20)}{\pi G\theta} = \dfrac{32(3\,437\,700)(20)}{\pi(84\,000)(0.017\,453)}$, so $d = 78.2\ \text{mm}$. Rigidity governs; use 80 mm.

## Appendix A. Formula sheet

**Keys**

| Quantity | Formula |
|---|---|
| Force on the key | $F = 2T/D$ |
| Shear | $T = S_s\,w\,L\,(D/2)$; $S_s = 2T/(wLD)$ |
| Crushing | $T = S_c\,(h/2)\,L\,(D/2)$; $S_c = 4T/(hLD)$ |
| Splines in shear | $S_s = 2T/(wLDN_t)$ |
| Square key | $w = h = D/4$; $S_c = 2S_s$ |
| Shaft strength factor | $e = 1 - 0.2(w/d) - 1.1(h/d)$, $h$ = keyway depth $= t/2$ |
| Torque of a keyed shaft | $T = e\,(\pi/16)\,S_s\,d^3$ |

**Muff coupling**

| Quantity | Formula |
|---|---|
| Sleeve | $D = 2d + 13\ \text{mm}$; $L = 3.5d$ |
| Sleeve stress | $\tau_c = 16TD/[\pi(D^4 - d^4)]$ |
| Key length per shaft | $l = L/2$ |

**Flange coupling**

| Quantity | Formula |
|---|---|
| Proportions | $D = 2d$; $L = 1.5d$; $D_1 = 3d$; $D_2 = 4d$; $t_f = 0.5d$; $t_p = 0.25d$ |
| Hub | $T = (\pi/16)\,\tau_c\,(D^4 - d^4)/D$ |
| Flange | $T = (\pi D^2/2)\,\tau_c\,t_f$ |
| Bolts, shear | $T = n\,(\pi/4)\,d_1^2\,\tau_b\,(D_1/2)$ |
| Bolts, crushing | $T = n\,d_1\,t_f\,\sigma_{cb}\,(D_1/2)$ |
| Design torque | $T_{max} = T_{mean} \times SF$ |

## Appendix B. Board traps

1. **Shear area is $w \times L$; crushing area is $(h/2) \times L$.**
2. **The force on the key acts at the shaft radius**, $F = 2T/D$, not at the hub radius.
3. **Use the longer of the two key lengths**, shear and crushing.
4. **Torque in N·mm** with stresses in MPa.
5. **$h$ in the shaft strength factor is the keyway depth**, half the key thickness, not the full thickness.
6. **When no torque is given, the key is designed for the full torque capacity of the shaft.**
7. **A muff coupling key is in two halves:** each shaft has $L/2$ of key length.
8. **Bolts act at the pitch circle radius $D_1/2$**; the flange shears at the hub radius $D/2$.
9. **Bolt crushing area is $d_1 \times t_f$ per bolt**, the projected area.
10. **Apply the service factor to the torque before sizing anything.**
11. **The hub must be at least as long as the key.**
12. **The capacity of a coupling is that of its weakest part.**
13. **Oldham: parallel offset. Universal joint: angle. Bushed-pin: shock.**
14. **A saddle key has no keyway in the shaft and drives by friction.**
15. **Rigid couplings need accurate alignment;** they do not tolerate any.
16. **Splines divide the key shear stress by the number of teeth.**

## Appendix C. Source index

**Mallare, Lesson 04 Keys and Coupling**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Review; keys and couplings | 1 |
| 3 | Module 1 divider | not used (title) |
| 4 | Introduction to keys | 1 |
| 5 | Applications of keys | 1 |
| 6 | Couplings defined | 1 |
| 7 | Applications of couplings | 1 |
| 8 | Module 2 divider | not used (title) |
| 9 | Sunk keys | 2.1 |
| 10 to 12 | Woodruff, gib-head and saddle keys | 2.1, 2.2 |
| 13 | Splines | 2.3 |
| 14 | Comparison of key types | 2.4 |
| 15 | Mechanics of a sunk key | 3.1 |
| 16 | Key failure formulas | 3.2 |
| 17 | Spline failure formula | 3.3 |
| 18 | Effect of keyways on shaft strength | 4 |
| 19 to 22 | Example 13.1 | Worked Example 1 |
| 23 to 26 | Example 13.3 | Worked Example 2 |
| 27 | Module 3 divider | not used (title) |
| 28 | Rigid and flexible couplings | 5.1 |
| 29 | Types of rigid couplings | 5.2 |
| 30 to 33 | Example 13.4 | 6.2, Worked Example 3 |
| 34 to 35 | Types of flexible couplings | 5.3 |
| 36 | Comparison of couplings | 5.3 |
| 37 | Rigid flange coupling | 5.4 |
| 38 | Failure modes of a flange coupling | 5.4 |
| 39 to 40 | Flange coupling design equations | 6.3 |
| 41 | Design sequence | 6.1 |
| 42 to 46 | Example 13.6 | Worked Example 4 |
| 47 to 51 | Example 13.10 | Worked Example 5 |
| 52 | Summary | 6.1 |
| 53 | Bonus questions, Examples 13.2 and 13.8 | Worked Example 6, Self-check 8 |
| 54 | End slide | not used (title) |

[^ex1310-shaft]: The data of this example are not consistent for the shaft itself. A 35 mm shaft carrying 800 N·m has a shear stress of $16(800\,000)/[\pi(35)^3] = 95\ \text{MPa}$, above the 63 MPa stated as safe for the shaft material. The example does not ask for a shaft check, and the five answers do not depend on it. *(Mallare L04, slide 47)*
