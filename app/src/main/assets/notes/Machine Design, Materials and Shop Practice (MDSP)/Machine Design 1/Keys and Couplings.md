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
  - sunk, saddle, Woodruff, gib-head, round, Barth, Kennedy and rollpin keys
  - shear and crushing of a key
  - equal-strength square key length
  - shaft strength factor (H. F. Moore's formula)
  - muff, split-muff and compression couplings
  - Oldham coupling, universal joint and bushed-pin flexible coupling
  - protective flange coupling hub, flange, spigot-and-recess and bolt design
sources:
  - "Mallare, Lesson 04 Keys and Coupling, slides 1-54"
  - "Agerico U. Llovido, Machine Design Reviewer (2012), Sections C (Keys) and D (Couplings), pp. 13-19"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
  - keys
  - couplings
semester: 4th Year - 1st Semester
needs:
  - "[[Shaft Design]]"
---
# Keys and Couplings

> [!abstract] Overview
> - **Section 1** defines keys, keyways, and couplings, separates couplings from clutches, and shows where each element sits in a drive train.
> - **Section 2** covers sunk, saddle, specialty (round, Barth, Kennedy, rollpin), and feather keys, together with splines and standard metric proportions.
> - **Section 3** derives the shear and crushing failure modes of a key, the equal-strength square key length, and the shear relation for splines.
> - **Section 4** quantifies the torsional strength lost when a keyway is cut into a shaft using H. F. Moore's factor and compares it with the ASME 25 % rule.
> - **Section 5** contrasts rigid and flexible couplings and describes muff, clamp, compression, flange, Oldham, universal, and bushed-pin types.
> - **Section 6** lays out the inside-out design sequence and strength equations for muff and protective-type flange couplings.
> - **Section 7** works Examples 13.1, 13.3, 13.4, 13.6, 13.10, 13.2, and 13.8 in full, followed by folded self-checks (Section 8), the 3-Minute Solving Guide, and Appendices A to C.

**Sources.** Mallare, *Keys and Coupling*, 54 slides, cited as *(Mallare L04, slide n)*. Agerico U. Llovido, *Machine Design Reviewer* (2012), Section C (*Keys*, pp. 13 to 16) and Section D (*Couplings*, pp. 17 to 19), cited as *(Llovido Sec. C, p. n)* and *(Llovido Sec. D, p. n)*. Example numbers (13.1, 13.2, 13.3, 13.4, 13.6, 13.8, and 13.10) follow Mallare's deck and Khurmi's Chapter 13 numbering.

**How to read this pack.** Every calculation in this lesson uses one mechanical relation: **torque equals allowable stress times resisting area times the radius at which that area acts**. Sections 3 and 6 apply that relation in turn to the key, the muff or hub, the flange root, and the coupling bolts.

**Assumed background.** Power-torque conversion ($P = 2\pi NT/60$, $P_{\text{kW}} = NT/9550$, $P_{\text{hp}} = TN/63\,025$), solid and hollow shaft torsion ($S_s = 16T/(\pi d^3)$), torsional rigidity ($\theta = TL/(JG)$), and the ASME 25 % keyway stress reduction come from [[Shaft Design]]. Direct shear, bearing stress, and the maximum shear stress theory (Tresca) come from [[Introduction to Machine Design]]. Fits between hubs and shafts connect to [[Tolerances and Manufacturing Allowances]]. The related question-bank topics are [[Shafts & keys]] and [[Couplings]].

## 1. Keys and couplings

Picture an electric motor bolted to a steel skid next to a centrifugal pump, or a gearbox shaft carrying a large spur gear. The round steel shaft spins, yet a smooth cylinder sliding inside a smooth round bore transmits almost no torque on its own: the gear or impeller would simply stay still while the shaft spun inside it. To lock a rotating hub onto its shaft so they turn as one piece, machinists mill a lengthwise groove in both parts and drive a short bar of mild steel into the slot; to bridge the gap between the motor shaft end and the pump shaft end, they bolt a coupling onto both ends. *(Mallare L04, slide 2)*

- **Keys connect a shaft to the hub (boss) of a machine element.**
- **Couplings connect two shafts to each other at their ends.**

> [!info] Key
> A **key** is a temporary fastening inserted **parallel to the axis of the shaft**, between the shaft and the hub of a machine element. It prevents relative rotation between the two so that the full torque is transmitted.
>
> Material: usually mild steel drawn bar.
>
> *(Mallare L04, slide 4; Llovido Sec. C, p. 13)*

**Why keys are mild steel.** Using a softer, cheaper mild steel bar than the alloy-steel shaft or hardened gear turns the key into a **mechanical fuse**. If a conveyor jams or a crusher stalls, the inexpensive key shears first and disconnects the drive before the torque twists the shaft or cracks the gear hub.

> [!info] Keyway
> A **keyway** is the slot or recess cut in the shaft and in the hub to accommodate the key. The slot milled into the shaft is also called the **keyseat**.
>
> *(Mallare L04, slides 2 and 4; Llovido Sec. C, p. 13)*

![[14.4-01-shaft-key-keyway-names.webp|480]]
*Shaft key, keyseat (in the shaft), keyway (in the hub), and bore. Mallare L04, slide 2.*

Keys attach gears in gearboxes, pulleys on conveyors, sprockets, engine flywheels, centrifugal pump impellers, industrial fan hubs, and coupling hubs to their shafts. *(Mallare L04, slide 5)*

![[14.4-02-square-and-flat-key-on-gear-shaft.webp|440]]
*Square and flat keys, and a gear keyed to its shaft. Mallare L04, slide 5.*

> [!info] Coupling
> A **coupling** is a mechanical device that connects two shafts together at their ends to transmit torque.
>
> Commercial shafts are manufactured in standard lengths, usually **up to 7 m**. Couplings join shaft lengths to span longer distances and connect a prime mover (electric motor, engine, turbine) to a driven unit (pump, compressor, generator).
>
> *(Mallare L04, slide 6; Llovido Sec. D, p. 17)*

**Coupling versus clutch.** A **coupling** makes a **permanent or semi-permanent** connection that is unbolted only when the machine is stopped for maintenance or overhaul. A **clutch** permits rapid connection and disconnection at the will of the operator while the prime mover is running. *(Llovido Sec. D, p. 17)*

![[14.4-03-types-of-couplings-chart.webp|380]]
*Types of couplings: rigid, sleeve, flange, clamp, bushed, universal, gear, Oldham, jaw, bellows, diaphragm, and fluid. Mallare L04, slide 6.*

| Purpose of a coupling | Real-world example |
|---|---|
| Connect two shafts of separately built units | Motor to pump or generator |
| Accommodate slight shaft misalignment | Motor to pump on separate foundations |
| Absorb vibration | Compressor drive |
| Absorb shock loads | Rock crushers |
| Allow axial movement (thermal growth) | Industrial drives and steam turbines |
| Reduce or alter torsional vibration | Engine drivetrain |
| Provide overload protection | Shear-pin and fluid couplings in process machinery |
| Disconnect shafts for repair or overhaul | Scheduled machinery maintenance |
| Connect high-power or high-speed shafts | Turbine to generator, compressor drives |

*(Mallare L04, slide 7; Llovido Sec. D, p. 17)*

> [!tip] Quick fact
> Commercial shafts are stocked in standard lengths up to **7 m**; couplings join lengths or link separate units. A **coupling** is permanent or semi-permanent; a **clutch** engages and disengages at the operator's will.

## 2. Types of keys

Keys differ in how deeply they cut into the shaft, whether they wedge tight axially, and whether they let the hub slide along the shaft. Cutting a deeper slot raises torque capacity because more metal resists shear and crushing, while leaving the shaft uncut preserves shaft strength at the price of relying on friction. Selecting a key is a trade-off among torque capacity, ease of assembly and removal, axial motion, and shaft weakening.

### 2.1 Sunk keys

A sunk key is a rectangular or semicircular steel bar buried half in the shaft keyseat and half in the hub keyway. Because both the shaft and the hub have vertical walls bearing directly against the sides of the key, torque passes by positive mechanical contact rather than friction. Sunk keys are the standard choice for medium and heavy industrial drives. *(Mallare L04, slide 9)*

> [!info] Sunk key
> A **sunk key** sits half in the keyway of the shaft and half in the keyway of the hub. It transmits torque by positive shear and bearing contact.
>
> *(Mallare L04, slide 9)*

![[14.4-04-square-and-rectangular-sunk-key.webp|380]]
*Square sunk key ($b = h$) and rectangular (flat) sunk key ($b > h$): half in the shaft, half in the hub. Mallare L04, slide 9.*

| Sunk key | Proportions and geometry | Practical reason and typical use |
|---|---|---|
| **Square** | $w = t = D/4$ (equal width and thickness) | Standard general-purpose key; equally strong in shear and crushing when $S_c = 2S_s$ |
| **Flat (rectangular)** | $w = D/4$, $t < w$ (smaller dimension placed radially, often $t \approx D/6$) | Cuts a shallower slot in thin hubs or hollow shafts; usually tapered **1 in 100** on the top face so driving it wedges the hub axially |
| **Parallel (feather)** | Uniform width and thickness, **no taper** | Allows a gear or clutch hub to **slide axially along the shaft** while still transmitting torque; screwed to either the shaft or the hub |
| **Gib-head** | Square or rectangular taper key (**1 in 100** taper) with a forged head at one end | The head (chamfered at roughly 38° to 45°) lets a mechanic drive a wedge behind it to **withdraw the key from one side** when the back of the hub is blocked |
| **Woodruff** | Semicircular steel disc fitted into a semicircular milled seat in the shaft | **Pivots inside its curved seat** to match the taper angle of the hub bore, making it self-aligning on **tapered shafts** (machine tools, automotive timing) |

*(Mallare L04, slides 9 to 12; Llovido Sec. C, pp. 13 to 14)*

**Why taper keys slope 1 in 100 on the top face only.** A gentle 1:100 wedge slope sits well below the steel-on-steel friction angle, so the driven key self-locks and prevents the pulley or gear from creeping axially along the shaft without needing a separate set screw. Keeping the bottom face flat lets the shaft keyseat be milled to a uniform depth. *(Mallare L04, slide 9; Llovido Sec. C, p. 13)*

![[14.4-05-taper-sunk-key.webp|480]]
*Taper sunk key: width $w$, thickness $t$, top face tapered 1 in 100. Mallare L04, slide 9.*

![[14.4-06-gib-head-key.webp|440]]
*Gib-head key: taper 1:100 on top, head shaped for a drift or wedge used to withdraw it. Mallare L04, slide 10.*

![[14.4-07-woodruff-key.webp|440]]
*Woodruff key: a semicircular disc sitting in a semicircular seat in the shaft so it tilts to suit a tapered hub. Mallare L04, slide 11.*

![[14.4-09-feather-keys.webp|480]]
*Feather keys: parallel keys fastened to the shaft (a) or to the hub (b) so the hub can slide axially along the shaft. Mallare L04, slide 12.*

> [!tip] Quick fact
> Standard taper on taper sunk and gib-head keys is **1 in 100** on the top face. A **Woodruff key** tilts in its semicircular seat to fit tapered shafts, and a **feather key** is a parallel key that permits axial sliding.

### 2.2 Saddle keys and specialty keys

For a shaft that carries only light torque, a deep keyseat weakens the section unnecessarily. Conversely, in rock crushers or steel rolling mills, a single sunk key cannot handle reversing impact loads. Board exams test both ends of this spectrum: friction-only saddle keys, drilled pin keys, and heavy-duty tangent keys.

> [!info] Saddle key
> A **saddle key** is a tapered key with a keyway **in the hub only** and no keyseat cut in the shaft. It transmits power **entirely by friction**, so it is restricted to very light loads such as hand cranks and light idler pulleys.
>
> - **Hollow saddle key:** underside is curved with a radius slightly smaller than the shaft radius to grip the plain cylindrical shaft.
> - **Flat saddle key:** underside is flat and bears on a shallow flat milled on the shaft surface; it carries slightly more torque than a hollow saddle key without cutting a full keyseat.
>
> *(Mallare L04, slide 10; Llovido Sec. C, pp. 13 to 14)*

![[14.4-08-saddle-and-tangent-keys.webp|480]]
*Flat and hollow saddle keys (keyway in the hub only), and tangent keys. Mallare L04, slide 12.*

Additional specialty keys tested in Philippine board reviews *(Llovido Sec. C, pp. 13 to 15)*:

| Specialty key | Geometry and mounting | Load and application |
|---|---|---|
| **Round (pin) key** | Circular steel pin (parallel or tapered) fitted into a hole drilled half in the shaft and half in the hub, parallel to the axis | Light-duty drives; simple to drill after the hub is positioned on the shaft |
| **Barth key** | Square key with its **bottom two corners bevelled** | Light to moderate loads; the bevelled corners seat against the shaft slot without needing a tight side fit |
| **Kennedy (tangent) key** | A pair of tapered square keys (with or without gib heads) assembled with their **diagonals nearly circumferential**, placed **90° apart** around the shaft | Heavy-duty reversing drives (rolling mills, crushers); each key carries torque in one direction by pure compression rather than shear |
| **Rollpin (spring pin)** | Slotted tubular spring-steel pin driven **radially** through a hole drilled across both hub and shaft | Light loads and quick assembly; the hole is slightly smaller than the free pin diameter so the slit closes and grips by radial spring pressure |

![[14.4-27-specialty-keys-barth-kennedy-round.webp|520]]
*Specialty keys from board practice: (a) round pin key, (b) Barth key with bevelled bottom corners, (c) Kennedy tangent keys set 90° apart, and (d) radial slotted rollpin. Drawn from Llovido Sec. C, pp. 13 to 15.*

> [!tip] Quick fact
> A **saddle key** has no keyway in the shaft and drives by friction only. A **Barth key** has bevelled bottom corners. **Kennedy (tangent) keys** sit 90° apart with their diagonals circumferential for heavy reversing loads. A **rollpin** is driven radially.

### 2.3 Splines

When torque is too large for a single sunk key, or when a heavy gear must slide smoothly along a shaft while carrying full power, engineers replace the separate key with **splines**. Instead of cutting one deep slot and inserting a loose bar, a milling cutter or hob machines four to sixteen integral teeth directly around the shaft perimeter, and a broaching tool cuts matching internal grooves in the hub bore. *(Mallare L04, slide 13; Llovido Sec. C, p. 15)*

> [!info] Splines
> **Splines** are multiple keys machined **integral with the shaft** that engage matching broached grooves in the hub. They carry very high torque and allow the hub to **slide axially under load**.
>
> Application: automotive sliding-gear transmissions, tractor PTO shafts, and heavy drive shafts.
>
> *(Mallare L04, slide 13; Llovido Sec. C, p. 15)*

![[14.4-10-splined-gear-shaft.webp|340]]
*Splined shaft with its sliding gear from an automotive gearbox. Mallare L04, slide 13.*

### 2.4 Comparison and standard metric key proportions

| Key type | Load capacity | Axial sliding | Typical application |
|---|---|---|---|
| **Saddle (hollow or flat)** | Very light (friction only) | No | Hand cranks, light idler pulleys |
| **Square or rectangular sunk** | Medium to high | No, unless parallel | General machinery, pulleys, coupling hubs |
| **Woodruff** | Low to medium | No | Machine tools, automotive timing on tapered shafts |
| **Gib-head** | Medium | No | Agricultural machinery and drives needing one-side removal |
| **Feather (parallel)** | Medium to high | Yes | Sliding clutches and shifting gears |
| **Kennedy (tangent)** | Very high (reversing) | No | Rolling mills, rock crushers |
| **Spline** | Very high | Yes | Automotive transmissions, heavy drive shafts |

*(Mallare L04, slide 14; Llovido Sec. C, pp. 13 to 15)*

In metric practice (IS 2048 / Khurmi Table 13.1), rectangular and square sunk key cross-sections are standardized by shaft diameter $d$. The values below cover the shaft sizes used in the worked examples of Section 7 *(Mallare L04, slides 19, 23, 32, 44, 49)*:

| Shaft diameter $d$ (mm) | Standard rectangular key $w \times t$ (mm) | Square key rule $w = t \approx d/4$ (mm) |
|---|---|---|
| Above 30 to 38 | $12 \times 8$ | $10 \times 10$ |
| Above 38 to 44 | $14 \times 9$ (or $12 \times 8$) | $10 \times 10$ |
| Above 44 to 50 | $16 \times 10$ (or $14 \times 9$ at $d = 45$) | $12 \times 12$ |
| Above 50 to 58 | $18 \times 11$ | $18 \times 18$ (used in Example 13.4 at $d = 55$) |
| Above 75 to 85 | $22 \times 14$ | $20 \times 20$ (at $d = 80$) |

> [!tip] Quick fact
> When a problem specifies a square key without a table, use **$w = t = D/4$**. Typical hub lengths fall between **$1.25D$ and $2.4D$** *(Llovido Sec. C, p. 16)*.

## 3. Strength of a key

### 3.1 Physical failure modes

Picture the sunk key trapped between the rotating shaft and the resisting hub. As the shaft tries to turn inside the hub, the vertical wall of the shaft keyseat pushes sideways on the **lower half** of the key with a tangential force $F$ at the shaft surface (radius $D/2$). At the same time, the vertical wall of the hub keyway pushes back on the **upper half** of the key with an equal and opposite force $F$. Those two opposing forces act at radius $D/2$:

$$F = \frac{T}{D/2} = \frac{2T}{D}$$

Caught between these two opposing jaws, the key can fail in two ways *(Mallare L04, slide 15)*:

1. **Direct shear:** the shaft slices the lower half of the key cleanly past the upper half along the horizontal interface plane between shaft and hub. The metal resisting this cut has area $A_s = w \times L$.
2. **Crushing (bearing compression):** the side wall of the keyseat squashes the lower half of the key (or the hub wall squashes the upper half) until the key flattens and develops slop. Because only half the key height sits in the shaft and half in the hub, the bearing area on either wall is $A_c = (h/2) \times L$.

![[14.4-11-key-failure-photos.webp|440]]
*Test pieces after failure: key shearing, shaft crushing, shaft breaking, and hub crushing. Mallare L04, slide 15.*

| Failure mode | Physical action | Resisting area |
|---|---|---|
| **Shear** | Key is sliced horizontally along the shaft-hub interface | $A_s = w \times L$ |
| **Crushing (bearing)** | Side face of one half of the key is squashed against the keyway wall | $A_c = \dfrac{h}{2} \times L$ |

### 3.2 Governing formulas and equal-strength length

Multiplying each resisting area by its allowable stress gives the maximum tangential force $F$, and multiplying $F$ by the lever arm $D/2$ gives the torque capacity $T$:

> [!info] Shear of a key
> $$T = S_s \, w \, L \, \frac{D}{2} \qquad \Longrightarrow \qquad S_s = \frac{2T}{w \, L \, D}$$
>
> *(Mallare L04, slide 16; Llovido Sec. C, p. 15)*

> [!info] Crushing of a key
> $$T = S_c \, \frac{h}{2} \, L \, \frac{D}{2} \qquad \Longrightarrow \qquad S_c = \frac{4T}{h \, L \, D}$$
>
> *(Mallare L04, slide 16; Llovido Sec. C, p. 15)*[^llovido-crushing]

Here $T$ is the torque ($\text{N}\cdot\text{mm}$), $D$ (or $d$) is the shaft diameter (mm), $L$ (or $l$) is the key length (mm), $w$ is the key width (mm), $h$ (or $t$) is the full key thickness (mm), $S_s$ (or $\tau$) is the shear stress (MPa), and $S_c$ (or $\sigma_c$) is the crushing stress (MPa).

![[14.4-12-key-shear-and-crushing-areas.webp|450]]
*Shearing area $w \times L$ and crushing area $(h/2) \times L$ of a key, with the two stress formulas. The slide labels crushing stress as $S_s$; it is the crushing stress $S_c$ of Section 3.2. Mallare L04, slide 16.*

![[14.4-28-key-shear-crushing-fbd-and-moore.webp|560]]
*(a) Free-body force path on a sunk key showing why crushing uses half the key height $(h/2)L$ while shear uses full width $wL$. (b) H. F. Moore's shaft strength factor $e$ versus keyway depth ratio $h/d$.*

**Why a square key has $S_c = 2S_s$.** Dividing the crushing stress by the shear stress cancels $T$, $L$, and $D$:

$$\frac{S_c}{S_s} = \frac{4T / (hLD)}{2T / (wLD)} = \frac{2w}{h}$$

For a **square key** ($w = h$), the ratio is exactly $S_c / S_s = 2$. Because ductile steels under Tresca's criterion have an allowable compressive stress equal to twice their allowable shear stress ($\sigma_c = 2\tau$), a square key reaches its shear limit and its crushing limit at the exact same torque. When a rectangular (flat) key is used ($w > h$), $S_c / S_s = 2w/h > 2$, so **crushing governs** whenever $\sigma_{c,\text{all}} \le 2\tau_{\text{all}}$. *(Mallare L04, slide 16)*

**Design to the weaker mode.** Compute the required length $L_{\text{shear}} = \dfrac{2T}{w D S_s}$ and $L_{\text{crush}} = \dfrac{4T}{h D S_c}$, and adopt the **larger** length.

**Equal-strength square key length.** If a standard square key ($w = t = D/4$) is made of the same steel as a solid shaft of diameter $D$ (same allowable shear stress $\tau$), equating the shear torque of the key to the torsional capacity of the unkeyed shaft gives:

$$L \left(\frac{D}{4}\right) \tau \left(\frac{D}{2}\right) = \frac{\pi}{16} \tau D^3 \qquad \Longrightarrow \qquad L = \frac{\pi}{2} D \approx 1.571 D$$

If the shaft's allowable shear stress is reduced by 25 % for the keyway (ASME rule, $e = 0.75$), the required equal-strength length drops to $L = 0.75 \left(\dfrac{\pi}{2}\right) D \approx 1.178 D$.[^llovido-equal-length]

> [!tip] Quick fact
> Shear area is $w \times L$; crushing area is $(h/2) \times L$. Force acts at the shaft radius: $F = 2T/D$. For a square key ($w = h = D/4$), **$S_c = 2S_s$** and the equal-strength length for an unkeyed shaft of the same steel is **$L = (\pi/2)D \approx 1.571D$**.

### 3.3 Splines in shear

Because the torque is divided across $N_t$ integral teeth around the circumference, the shear stress formula divides by the number of splines $N_t$ *(Mallare L04, slide 17)*:

$$S_s = \frac{2T}{w \, L \, D \, N_t}$$

![[14.4-13-spline-sections.webp|320]]
*Spline sections with 4, 6, 10, and 16 splines: width $W$, depth $h$, minor and major diameters $d$ and $D$. Mallare L04, slide 17.*

> [!tip] Quick fact
> Splines share the tangential load across all $N_t$ teeth: $S_s = 2T / (w L D N_t)$.

## 4. Effect of a keyway on shaft strength

Torsional shear stress in a round shaft peaks at the outer surface, right where the machinist mills the keyseat. Cutting that slot removes the hardest-working outer fibers of the shaft and leaves sharp re-entrant bottom corners that concentrate stress. As a result, a keyed shaft carries roughly **15 % to 25 % less torque** than an unkeyed shaft of the same diameter. *(Mallare L04, slide 18)*

![[14.4-14-keyway-in-shaft-proportions.webp|300]]
*Keyway in a shaft of diameter $D$: standard proportions width $b \approx D/4$ and depth $h \approx D/8$. Mallare L04, slide 18.*

> [!info] Shaft strength factor (H. F. Moore's formula)
> The **shaft strength factor** $e$ is the ratio of the torsional strength of a shaft with a keyway to the torsional strength of the same solid shaft without a keyway.
>
> Formula:
> $$e = 1 - 0.2\left(\frac{w}{d}\right) - 1.1\left(\frac{h}{d}\right)$$
>
> Here $w$ is the keyway width, $d$ is the shaft diameter, and $h$ is the **depth of the keyway in the shaft** (half the key thickness, $h = t/2$).
>
> Example: for a standard square key with $w = d/4$ and $h = d/8$, $e = 1 - 0.2(0.25) - 1.1(0.125) = 0.8125$ (an 18.75 % loss of strength).
>
> *(Mallare L04, slides 18 and 26)*

The torque capacity of the keyed shaft is then:

$$T_{\text{keyed}} = e \left(\frac{\pi}{16}\right) S_s d^3$$

**Link to ASME shaft design.** In [[Shaft Design]], the ASME code applies a flat **25 % reduction** ($e = 0.75$) to commercial shafting allowable stress whenever a keyway is cut (dropping 56 MPa to 42 MPa). H. F. Moore's formula gives a sharper, geometry-specific value (typically $e = 0.75$ to $0.85$) when the exact keyway width $w$ and depth $h$ are known. As plotted in Figure `14.4-28(b)`, notice that keyway depth $h/d$ has a coefficient of $1.1$ (more than five times the width coefficient $0.2$), which is why shallow flat keys weaken a shaft noticeably less than deep square keys.

> [!tip] Quick fact
> In H. F. Moore's formula $e = 1 - 0.2(w/d) - 1.1(h/d)$, **$h$ is the keyway depth in the shaft** ($t/2$), never the full key thickness $t$. A keyway cuts torsional capacity by roughly 15 % to 25 %.

## 5. Couplings

### 5.1 Rigid versus flexible couplings

When an electric motor drives a pump on a factory floor, thermal expansion, foundation settling, and machining tolerances rarely leave the two shaft centerlines collinear to within hundredths of a millimeter. If you bolt two misaligned shafts together with a solid steel block, the shafts are forced to bend back and forth once every revolution, creating severe reversed bending fatigue and hammering the bearings until they fail. Choosing between a **rigid** and a **flexible** coupling depends on whether the installation can hold exact alignment and whether the load brings shock or vibration. *(Mallare L04, slide 28)*

| Property | **Rigid coupling** | **Flexible coupling** |
|---|---|---|
| Alignment | Requires the two shafts to be accurately collinear | Accommodates slight lateral (parallel), angular, or axial misalignment |
| Shock and vibration | Transmits shock unchanged | Cushions shock loads and damps torsional vibration |
| Failure risk if misaligned | Induces severe cyclic bending stress in the shafts and destroys bearings | Absorbs small offsets inside sliding discs, yokes, or rubber bushes |

*(Mallare L04, slide 28; Llovido Sec. D, p. 17)*

![[14.4-15-rigid-vs-flexible-coupling.webp|480]]
*Rigid coupling (requires precise alignment) beside a flexible coupling (accommodates misalignment). Mallare L04, slide 28.*

> [!tip] Quick fact
> Rigid couplings require accurate shaft alignment; any misalignment induces cyclic bending stress and premature bearing failure.

### 5.2 Rigid couplings

A rigid coupling locks both shaft ends into one continuous rotating bar. Three main types appear in mechanical design and board exams *(Mallare L04, slides 29, 36, and 37; Llovido Sec. D, p. 17)*:

| Rigid type | Construction | Practical advantage and typical use |
|---|---|---|
| **Sleeve (muff) coupling** | A single cast-iron hollow cylinder slipped over the two butted shaft ends and locked with a sunk gib-head key (half in each shaft) | Simplest and most compact coupling; low cost for light to medium line shafts, though shafts must be shifted axially to install or remove it |
| **Clamp (split-muff) coupling** | A sleeve split lengthwise into two semi-cylindrical halves bolted together over the shaft ends (with a key) | **Heavy shafts do not need to be moved axially** for assembly or removal; clamping friction assists the key |
| **Compression (split-cone) coupling** | Two split tapered cones drawn together inside a sleeve by bolts | Wedging action grips both shafts tightly by friction, simplifying alignment on line shafts |
| **Flange coupling** | Two separate cast-iron flanged hubs, each keyed to its shaft end, bolted face to face | Heavy-duty service (motors, compressors, turbines); handles high torque cleanly |

![[14.4-16-sleeve-muff-coupling.webp|340]]
*Sleeve (muff) coupling: a single hollow cast-iron cylinder over both shaft ends, keyed to each. Mallare L04, slide 29.*

![[14.4-17-split-muff-clamp-coupling.webp|380]]
*Clamp (split-muff) coupling: the sleeve is split in two halves and bolted together so shafts need not be shifted axially. Mallare L04, slide 29.*

### 5.3 Flexible couplings

A flexible coupling inserts a compliant or sliding element between the driving and driven halves so torque passes across while small misalignments are absorbed without bending the shafts. *(Mallare L04, slides 34 to 36; Llovido Sec. D, pp. 17 to 18)*

| Flexible type | Misalignment handled | Physical mechanism and use |
|---|---|---|
| **Oldham coupling** | **Lateral (parallel) offset** | A central floating disc with two perpendicular tongues slides inside matching slots on the two flanged hubs |
| **Universal (Hooke's) joint** | **Angular** (intersecting shafts at a small angle) | A central cross-piece (spider) pivots between two yokes; standard on rear-wheel-drive propeller shafts (note: a single joint has cyclic speed fluctuation unless paired) |
| **Bushed-pin flexible coupling** | Slight offset plus **shock and vibration** | Built like a flange coupling, except the bolts are replaced by pins wrapped in **rubber (and brass) bushes** that compress to absorb impact |
| **Other industrial types** | Slight parallel, angular, or axial | Chain couplings, flexible metallic disc couplings, gear-type couplings, and elastomer jaw couplings *(Llovido Sec. D, p. 18)* |

![[14.4-18-oldham-coupling.webp|380]]
*Oldham coupling: the central disc slides in perpendicular slots on the two halves to absorb parallel offset. Mallare L04, slide 34.*

![[14.4-19-universal-joint.webp|370]]
*Universal (Hooke's) joint: a cross-piece between two yokes accommodates angular misalignment. Mallare L04, slide 34.*

![[14.4-20-bushed-pin-flexible-coupling.webp|480]]
*Bushed-pin flexible coupling (exploded): flanges, pins with rubber and brass bushes, keys, and driving and driven shafts. Mallare L04, slide 35.*

| Category | Alignment requirement | Shock absorption | Representative example |
|---|---|---|---|
| Rigid | Perfect alignment | None | Flange coupling (turbines, heavy pumps) |
| Flexible (lateral) | Slight parallel offset allowed | Low | Oldham coupling |
| Flexible (angular) | High angle allowed | Low | Universal (Hooke's) joint |
| Flexible (shock) | Slight offset allowed | High | Bushed-pin flexible coupling |

*(Mallare L04, slide 36)*

> [!tip] Quick fact
> Match the coupling to the misalignment: **Oldham** = parallel (lateral) offset; **Universal (Hooke's) joint** = angular misalignment; **Bushed-pin** = shock and vibration with slight offset.

### 5.4 Anatomy and failure modes of a rigid flange coupling

A rigid flange coupling consists of two cast-iron flanged hubs, each keyed to its shaft end and bolted face to face. To guarantee concentric alignment during assembly, one flange face carries a machined circular projection (**spigot**) that nests into a matching **recess** on the mating flange *(Llovido Sec. D, p. 17)*. Without this spigot-and-recess register, the bolts would have to center the shafts while carrying shear.

> [!info] Protective-type flange coupling
> In a **protective-type** flange coupling, each flange carries a projecting circumferential rim ($t_p = 0.25d$) that recesses the bolt heads and nuts inside the outer diameter so that spinning fasteners cannot catch a worker's clothing.
>
> *(Mallare L04, slide 37)*

![[14.4-21-protective-flange-coupling-section.webp|340]]
*Half section through a protective-type flange coupling: recessed bolt heads, spacer/register, and fillet radius at the hub. Mallare L04, slide 37.*

![[14.4-22-flange-drawing-bolt-circle.webp|480]]
*Working drawing of one flange half: bolt holes on the pitch circle, keyway in the bore, and hub and flange thicknesses. Mallare L04, slide 37.*

When an overload torque hits a flange coupling, torque flows from the driving shaft through the key into the cast-iron hub, out across the flange root, through the bolts, and back into the driven half. The coupling can fail at five distinct links *(Mallare L04, slide 38)*:

1. **Shaft torsion:** the driving or driven steel shaft twists beyond its allowable shear stress.
2. **Key shear or crushing:** the sunk key shears along $wL$ or crushes along $(t/2)L$.
3. **Hub torsion:** the cast-iron hub fails as a brittle hollow shaft.
4. **Flange root shear:** the flat flange disc shears cleanly off the cylindrical hub around diameter $D$.
5. **Bolt shear or crushing:** the bolts shear across their shanks at the mating plane or crush against the flange holes.

![[14.4-23-rigid-flange-coupling-parts.webp|440]]
*Rigid flange coupling parts: left-hand and right-hand flanges, shafts, keys, and bolts with nuts. Mallare L04, slide 38.*

## 6. Coupling design

### 6.1 The inside-out design sequence

Because each outer part wraps around the part inside it, you always **design a coupling from the inside out** *(Mallare L04, slide 41)*:

1. Find the design torque $T_{\max} = T_{\text{mean}} \times SF$ (when a service factor $SF$ is specified) and size the **shaft** diameter $d$ for strength (and rigidity if a twist limit is given).
2. Select the standard **key** cross-section ($w, t$) for $d$, set the key length from the hub or sleeve length, and verify shear and crushing.
3. Proportion the **sleeve** (muff coupling) or **hub and flange** (flange coupling) from $d$ and check cast-iron shear stresses.
4. For a flange coupling, select the number of **bolts** $n$, solve the bolt diameter $d_1$ from bolt shear, round up to a standard metric bolt, and check bolt crushing.

**The safe torque of the complete assembly equals the smallest torque capacity among all its parts.** *(Mallare L04, slide 40)*

![[14.4-29-flange-coupling-torque-path-and-failure-planes.webp|560]]
*(a) Inside-out torque transmission path and the five failure modes of a rigid flange coupling. (b) Dimensioned cross-section of a protective-type flange coupling showing spigot-and-recess alignment, flange shear plane at $D = 2d$, and protective rim $t_p = 0.25d$.*

> [!tip] Quick fact
> Apply the service factor before sizing any part: **$T_{\max} = T_{\text{mean}} \times SF$**. The safe torque of a coupling is the **lowest** capacity among shaft, key, hub, flange, and bolts.

### 6.2 Muff (sleeve) coupling

Cast iron is brittle in tension, and pure torsion creates 45° diagonal tensile stress equal in magnitude to the shear stress. For that reason cast-iron sleeves have low allowable shear stress ($\tau_c \approx 10$ to $15\ \text{MPa}$) and thick walls ($D = 2d + 13\ \text{mm}$). The sleeve spans both shaft ends, so a full-length key of length $L$ engages each shaft over half its length ($l = L/2$). *(Mallare L04, slides 32 and 33)*

| Component or check | Proportion or governing formula |
|---|---|
| Sleeve outside diameter | $D = 2d + 13\ \text{mm}$ |
| Sleeve total length | $L = 3.5\,d$ |
| Sleeve torsional shear (hollow shaft) | $T = \dfrac{\pi}{16}\,\tau_c\left(\dfrac{D^4 - d^4}{D}\right) \;\Longrightarrow\; \tau_c = \dfrac{16\,T\,D}{\pi(D^4 - d^4)}$ |
| Key length per shaft | $l = L/2$ |
| Key in shear | $T = l\,w\,\tau\,\dfrac{d}{2}$ |
| Key in crushing | $T = l\,\dfrac{t}{2}\,\sigma_c\,\dfrac{d}{2}$ |

*(Mallare L04, slides 32 and 33)*

> [!tip] Quick fact
> A muff coupling spans two shafts: each shaft gets **$l = L/2$** of key length, never the full sleeve length $L$.

### 6.3 Rigid flange coupling

Standard empirical proportions in terms of shaft diameter $d$ *(Mallare L04, slides 39 and 44 to 46)*:

| Dimension | Standard proportion |
|---|---|
| Hub outside diameter | $D = 2d$ |
| Hub length (each half) | $L = 1.5\,d$ (must be at least the required key length $l$) |
| Bolt pitch circle diameter | $D_1 = 3d$ |
| Flange outside diameter | $D_2 = 4d$ |
| Flange thickness | $t_f = 0.5\,d$ |
| Protective rim thickness | $t_p = 0.25\,d$ |
| Number of bolts $n$ | $n = 3$ for $d \le 40\ \text{mm}$; $n = 4$ for $40 < d \le 100\ \text{mm}$; $n = 6$ for $100 < d \le 180\ \text{mm}$ |

![[14.4-24-unprotected-flange-coupling-proportions.webp|500]]
*Unprotected flange coupling with standard proportions: hub $D = 2d$, hub length $L = 1.5d$, bolt circle $D_1 = 3d$, outer diameter $D_2 = 4d$, and flange thickness $t_f$. Mallare L04, slide 39.*

Each strength check follows the same template: **torque = stress $\times$ resisting area $\times$ radius** *(Mallare L04, slides 39 and 40; Llovido Sec. D, p. 19)*:

| Part and failure mode | Resisting area and lever arm | Governing equation |
|---|---|---|
| **Hub** in torsion (hollow shaft) | Polar modulus $Z_p = \dfrac{\pi(D^4 - d^4)}{16D}$ | $T = \dfrac{\pi}{16}\,\tau_c\left(\dfrac{D^4 - d^4}{D}\right)$ |
| **Flange** in shear at hub junction | Cylindrical area $\pi D t_f$ at radius $D/2$ | $T = (\pi D t_f)\,\tau_c \left(\dfrac{D}{2}\right) = \dfrac{\pi D^2}{2}\,\tau_c\,t_f$ |
| **Bolts** in direct shear | $n$ circular shanks $n\dfrac{\pi}{4}d_1^2$ at radius $D_1/2$ | $T = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$ |
| **Bolts** in crushing (bearing) | $n$ projected areas $n(d_1 t_f)$ at radius $D_1/2$ | $T = n\,d_1\,t_f\,\sigma_{cb}\,\dfrac{D_1}{2}$ |
| **Key** in shear and crushing | $wL$ and $(t/2)L$ at radius $d/2$ | $T = l\,w\,\tau_k\,(d/2)$; $T = l\,(t/2)\,\sigma_{ck}\,(d/2)$ |

Here $\tau_c$ is the allowable shear stress of cast iron, $d_1$ is the bolt diameter, $n$ is the number of bolts, $D_1$ is the bolt pitch circle diameter, $\tau_b$ is the allowable shear stress of the bolts, and $\sigma_{cb}$ is the allowable crushing stress of the bolts.

![[14.4-25-bolt-shear-forces-on-pitch-circle.webp|340]]
*Each bolt carries a tangential force $P$ at the bolt pitch circle diameter; bolts shear across their shank diameter $d_1$. Mallare L04, slide 40.*

In Philippine board reviewer notation *(Mallare L04, slide 40; Llovido Sec. D, p. 19)*, the bolt torque is written $T = \dfrac{F_b D_{bc}}{2}$, where the total tangential bolt force is $F_b = S_s \left(\dfrac{\pi}{4} D_b^2\right) N_B$ in shear and $F_b = S_c \, t \, D_b \, N_B$ in crushing.

> [!tip] Quick fact
> Bolts act at the **pitch circle radius $D_1/2$**; the flange shears off the hub at the **hub radius $D/2$**. Bolt crushing uses the projected area **$d_1 \times t_f$** per bolt. The hub length $L$ must be at least as long as the key.

## 7. Worked examples

> [!example] Worked Example 1. Rectangular key for a 50 mm shaft (Example 13.1)
> Design the rectangular key for a shaft of 50 mm diameter. The shearing and crushing stresses for the key material are 42 MPa and 70 MPa. *(Mallare L04, slides 19 to 22)*
>
> **Basis.** No torque is given, so the key is designed to carry the full torque capacity of the solid shaft. The shaft is taken to be of the same material as the key, $\tau = 42\ \text{MPa}$. Standard rectangular key cross-section for $d = 50\ \text{mm}$: $w = 16\ \text{mm}$, $t = 10\ \text{mm}$.
>
> **Torque the shaft can transmit**
>
> $T = \dfrac{\pi}{16}\,\tau\,d^3 = \dfrac{\pi}{16}(42\ \text{MPa})(50\ \text{mm})^3 = 1\,030\,835\ \text{N}\cdot\text{mm}$
>
> **Key length required for shear**
>
> $T = l\,w\,\tau\,\dfrac{d}{2}$
>
> $1\,030\,835\ \text{N}\cdot\text{mm} = l\,(16\ \text{mm})(42\ \text{MPa})(25\ \text{mm}) = 16\,800\,l$
>
> $l = 61.36\ \text{mm}$
>
> **Key length required for crushing**
>
> $T = l\,\dfrac{t}{2}\,\sigma_c\,\dfrac{d}{2}$
>
> $1\,030\,835\ \text{N}\cdot\text{mm} = l\,(5\ \text{mm})(70\ \text{MPa})(25\ \text{mm}) = 8750\,l$
>
> $l = 117.81\ \text{mm}$
>
> > [!success] Answer
> > Crushing governs. Key: **16 mm wide, 10 mm thick, 120 mm long** (117.81 mm rounded up to a standard length).

> [!example] Worked Example 2. Key for a motor shaft and comparison with the keyed shaft (Example 13.3)
> A 15 kW, 960 rpm motor has a mild steel shaft of 40 mm diameter with an extension of 75 mm. The permissible shear and crushing stresses for the mild steel key are 56 MPa and 112 MPa. Design the keyway in the shaft extension, and check the shear strength of the key against the normal strength of the shaft. *(Mallare L04, slides 23 to 26)*
>
> **Basis.** Motor shaft and key share the same mild steel ($\tau = 56\ \text{MPa}$). Because $\sigma_c = 112\ \text{MPa} = 2\tau$, a square key ($w = t = d/4$) is equally strong in shear and crushing.
>
> **Working torque**
>
> $T = \dfrac{60P}{2\pi N} = \dfrac{60(15\,000\ \text{W})}{2\pi(960\ \text{rpm})} = 149.21\ \text{N}\cdot\text{m} = 149\,208\ \text{N}\cdot\text{mm}$
>
> **Key and keyway dimensions**
>
> $w = \dfrac{d}{4} = \dfrac{40\ \text{mm}}{4} = 10\ \text{mm}$; $t = 10\ \text{mm}$
>
> Keyway depth in the shaft: $h = \dfrac{t}{2} = 5\ \text{mm}$
>
> **Torque capacity of the key in shear** (using full shaft extension $l = 75\ \text{mm}$)
>
> $T_{\text{key}} = l\,w\,\tau\,\dfrac{d}{2} = (75\ \text{mm})(10\ \text{mm})(56\ \text{MPa})(20\ \text{mm}) = 840\,000\ \text{N}\cdot\text{mm}$
>
> **Torque capacity of the shaft with the keyway**
>
> $e = 1 - 0.2\left(\dfrac{w}{d}\right) - 1.1\left(\dfrac{h}{d}\right) = 1 - 0.2\left(\dfrac{10}{40}\right) - 1.1\left(\dfrac{5}{40}\right) = 1 - 0.05 - 0.1375 = 0.8125$
>
> $T_{\text{shaft}} = e\,\dfrac{\pi}{16}\,\tau\,d^3 = (0.8125)\dfrac{\pi}{16}(56\ \text{MPa})(40\ \text{mm})^3 = 571\,770\ \text{N}\cdot\text{mm}$
>
> **Strength ratio**
>
> $\dfrac{T_{\text{key}}}{T_{\text{shaft}}} = \dfrac{840\,000\ \text{N}\cdot\text{mm}}{571\,770\ \text{N}\cdot\text{mm}} = 1.47$
>
> > [!success] Answer
> > Key **10 mm $\times$ 10 mm**, keyway **5 mm deep** in the shaft, 75 mm long. The key in shear is **1.47 times** as strong as the keyed shaft.

The operating torque (149.2 N·m) sits well below both capacities. In crushing the key carries $(75)(5)(112)(20) = 840\,000\ \text{N}\cdot\text{mm}$, which equals its shear capacity because $w = t$ and $\sigma_c = 2\tau$.

> [!example] Worked Example 3. Muff coupling design (Example 13.4)
> Design a muff coupling to connect two steel shafts transmitting 40 kW at 350 rpm. For the shafts and key, of plain carbon steel, the allowable shear and crushing stresses are 40 MPa and 80 MPa. The muff is cast iron with an allowable shear stress of 15 MPa. *(Mallare L04, slides 30 to 33)*
>
> **Basis.** Inside-out sequence: shaft diameter first, then cast-iron sleeve proportions and hollow-shaft check, then square key ($\sigma_c = 2\tau$) with length $l = L/2$ in each shaft.
>
> **Torque**
>
> $T = \dfrac{60(40\,000\ \text{W})}{2\pi(350\ \text{rpm})} = 1091.35\ \text{N}\cdot\text{m} = 1\,091\,348\ \text{N}\cdot\text{mm}$
>
> **Shaft diameter**
>
> $d = \sqrt[3]{\dfrac{16T}{\pi\tau}} = \sqrt[3]{\dfrac{16(1\,091\,348\ \text{N}\cdot\text{mm})}{\pi(40\ \text{MPa})}} = 51.80\ \text{mm}$; adopt $d = 55\ \text{mm}$
>
> **Sleeve proportions**
>
> $D = 2d + 13 = 2(55\ \text{mm}) + 13 = 123\ \text{mm}$; adopt $D = 125\ \text{mm}$
>
> $L = 3.5\,d = 3.5(55\ \text{mm}) = 192.5\ \text{mm}$; adopt $L = 195\ \text{mm}$
>
> **Check of sleeve shear stress** (hollow shaft)
>
> $\tau_c = \dfrac{16\,T\,D}{\pi(D^4 - d^4)} = \dfrac{16(1\,091\,348\ \text{N}\cdot\text{mm})(125\ \text{mm})}{\pi(125^4 - 55^4)\ \text{mm}^4} = 2.96\ \text{MPa} < 15\ \text{MPa}$ (safe)
>
> **Key dimensions.** Because $\sigma_c = 2\tau$, use a square key; standard width for $d = 55\ \text{mm}$ is $w = t = 18\ \text{mm}$. Length in each shaft is $l = L/2 = 195/2 = 97.5\ \text{mm}$.
>
> **Check of key in shear**
>
> $\tau_k = \dfrac{T}{l\,w\,(d/2)} = \dfrac{1\,091\,348\ \text{N}\cdot\text{mm}}{(97.5\ \text{mm})(18\ \text{mm})(27.5\ \text{mm})} = 22.61\ \text{MPa} < 40\ \text{MPa}$ (safe)
>
> **Check of key in crushing**
>
> $\sigma_{ck} = \dfrac{T}{l\,(t/2)\,(d/2)} = \dfrac{1\,091\,348\ \text{N}\cdot\text{mm}}{(97.5\ \text{mm})(9\ \text{mm})(27.5\ \text{mm})} = 45.23\ \text{MPa} < 80\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > Shaft **55 mm**; muff **125 mm** outside diameter, **195 mm** long; key **18 mm $\times$ 18 mm**, 195 mm overall (97.5 mm in each shaft).

> [!example] Worked Example 4. Protective flange coupling design (Example 13.6)
> Design a cast-iron protective-type flange coupling to transmit 15 kW at 900 rpm from an electric motor to a compressor. The service factor is 1.35. Permissible stresses: shear for shaft, bolt, and key material 40 MPa; crushing for bolt and key 80 MPa; shear for cast iron 8 MPa. *(Mallare L04, slides 42 to 46)*
>
> **Basis.** Multiply mean torque by $SF = 1.35$ before sizing any part. Follow standard flange proportions from Section 6.3, with $n = 3$ bolts for $d < 40\ \text{mm}$.
>
> **Design torque**
>
> $T_{\text{mean}} = \dfrac{60(15\,000\ \text{W})}{2\pi(900\ \text{rpm})} = 159.15\ \text{N}\cdot\text{m} = 159\,155\ \text{N}\cdot\text{mm}$
>
> $T_{\max} = T_{\text{mean}} \times SF = (159\,155\ \text{N}\cdot\text{mm})(1.35) = 214\,859\ \text{N}\cdot\text{mm}$
>
> **Shaft diameter**
>
> $d = \sqrt[3]{\dfrac{16(214\,859\ \text{N}\cdot\text{mm})}{\pi(40\ \text{MPa})}} = 30.13\ \text{mm}$; adopt $d = 35\ \text{mm}$
>
> **Hub proportions and shear check**
>
> $D = 2d = 70\ \text{mm}$; $L = 1.5\,d = 52.5\ \text{mm}$
>
> $\tau_c = \dfrac{16\,T_{\max}\,D}{\pi(D^4 - d^4)} = \dfrac{16(214\,859\ \text{N}\cdot\text{mm})(70\ \text{mm})}{\pi(70^4 - 35^4)\ \text{mm}^4} = 3.40\ \text{MPa} < 8\ \text{MPa}$ (safe)
>
> **Key** (standard rectangular for $d = 35\ \text{mm}$: $w = 12\ \text{mm}$, $t = 8\ \text{mm}$, $l = L = 52.5\ \text{mm}$)
>
> $\tau_k = \dfrac{T_{\max}}{l\,w\,(d/2)} = \dfrac{214\,859\ \text{N}\cdot\text{mm}}{(52.5\ \text{mm})(12\ \text{mm})(17.5\ \text{mm})} = 19.49\ \text{MPa} < 40\ \text{MPa}$ (safe)
>
> $\sigma_{ck} = \dfrac{T_{\max}}{l\,(t/2)\,(d/2)} = \dfrac{214\,859\ \text{N}\cdot\text{mm}}{(52.5\ \text{mm})(4\ \text{mm})(17.5\ \text{mm})} = 58.47\ \text{MPa} < 80\ \text{MPa}$ (safe)
>
> **Flange proportions and shear check at hub**
>
> $t_f = 0.5\,d = 17.5\ \text{mm}$; protective rim $t_p = 0.25\,d \approx 9\ \text{mm}$; outside diameter $D_2 = 4d = 140\ \text{mm}$
>
> $\tau_c = \dfrac{2\,T_{\max}}{\pi D^2\,t_f} = \dfrac{2(214\,859\ \text{N}\cdot\text{mm})}{\pi(70\ \text{mm})^2(17.5\ \text{mm})} = 1.60\ \text{MPa} < 8\ \text{MPa}$ (safe)
>
> **Bolts** ($D_1 = 3d = 105\ \text{mm}$; $n = 3$ for $d \le 40\ \text{mm}$)
>
> $T_{\max} = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$
>
> $214\,859\ \text{N}\cdot\text{mm} = 3\left(\dfrac{\pi}{4}\right)d_1^2(40\ \text{MPa})(52.5\ \text{mm}) \;\Longrightarrow\; d_1^2 = 43.42\ \text{mm}^2 \;\Longrightarrow\; d_1 = 6.59\ \text{mm}$; adopt **M8**
>
> $\sigma_{cb} = \dfrac{T_{\max}}{n\,d_1\,t_f\,(D_1/2)} = \dfrac{214\,859\ \text{N}\cdot\text{mm}}{(3)(8\ \text{mm})(17.5\ \text{mm})(52.5\ \text{mm})} = 9.74\ \text{MPa} < 80\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > | Part | Dimensions |
> > |---|---|
> > | Shaft | 35 mm |
> > | Hub | 70 mm diameter, 52.5 mm long |
> > | Key | 12 mm $\times$ 8 mm $\times$ 52.5 mm |
> > | Flange | 17.5 mm thick, 140 mm outside diameter, 9 mm protective rim |
> > | Bolts | 3 of M8 on a 105 mm pitch circle |

![[14.4-26-flange-coupling-named-parts.webp|306]]
*Flange coupling with its parts named: shaft 1, shaft 2, hubs, flanges, and bolts with nuts, as designed in Worked Examples 4 and 5. Mallare L04, slide 52.*

> [!example] Worked Example 5. Checking an existing flange coupling (Example 13.10)
> Two 35 mm shafts are connected by a flanged coupling with 6 bolts on a 125 mm bolt circle. The shafts transmit 800 N·m at 350 rpm. Safe stresses: shaft in shear 63 MPa; bolts 56 MPa; cast-iron coupling 10 MPa; key 46 MPa. Find (1) the bolt diameter, (2) the flange thickness, (3) the key dimensions, (4) the hub length, and (5) the power transmitted. *(Mallare L04, slides 47 to 51)*
>
> **Basis.** Hub outside diameter follows $D = 2d = 70\ \text{mm}$. Standard rectangular key for $d = 35\ \text{mm}$ is $w = 12\ \text{mm}$, $t = 8\ \text{mm}$. No key crushing stress is given, so key shear sets the length.
>
> **(5) Power transmitted**
>
> $P = \dfrac{2\pi N T}{60} = \dfrac{2\pi(350\ \text{rpm})(800\ \text{N}\cdot\text{m})}{60} = 29\,322\ \text{W} = 29.32\ \text{kW}$
>
> **(1) Bolt diameter** (from shear)
>
> $T = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$
>
> $800\,000\ \text{N}\cdot\text{mm} = 6\left(\dfrac{\pi}{4}\right)d_1^2(56\ \text{MPa})(62.5\ \text{mm}) = 16\,493\,d_1^2$
>
> $d_1^2 = 48.50\ \text{mm}^2 \;\Longrightarrow\; d_1 = 6.96\ \text{mm}$; adopt **M8**
>
> **(2) Flange thickness** (with $D = 2d = 70\ \text{mm}$)
>
> $T = \dfrac{\pi D^2}{2}\,\tau_c\,t_f$
>
> $800\,000\ \text{N}\cdot\text{mm} = \dfrac{\pi(70\ \text{mm})^2}{2}(10\ \text{MPa})\,t_f = 76\,969\,t_f$
>
> $t_f = 10.39\ \text{mm}$; adopt $t_f = 11\ \text{mm}$
>
> **(3) Key dimensions** ($w = 12\ \text{mm}$, $t = 8\ \text{mm}$, length from shear)
>
> $T = l\,w\,\tau_k\,\dfrac{d}{2}$
>
> $800\,000\ \text{N}\cdot\text{mm} = l\,(12\ \text{mm})(46\ \text{MPa})(17.5\ \text{mm}) = 9660\,l$
>
> $l = 82.82\ \text{mm}$; adopt $l = 83\ \text{mm}$ (or 85 mm)
>
> **(4) Hub length.** The empirical rule $L = 1.5\,d = 52.5\ \text{mm}$ is shorter than the key; the hub must enclose the entire key, so $L = 83\ \text{mm}$.
>
> > [!success] Answer
> > (1) $d_1 = 6.96\ \text{mm}$, use **M8**. (2) $t_f = 10.39\ \text{mm}$, use **11 mm**. (3) Key **12 mm $\times$ 8 mm $\times$ 83 mm**. (4) Hub length **83 mm**. (5) $P = \mathbf{29.32\ \text{kW}}$.[^ex1310-shaft]

> [!example] Worked Example 6. Key length by maximum shear stress theory (Example 13.2, bonus question)
> A 45 mm shaft is made of steel with a yield strength of 400 MPa. A parallel key 14 mm wide and 9 mm thick, of steel with a yield strength of 340 MPa, is to be used. Find the length of key required if the shaft is loaded to its maximum permissible torque. Use the maximum shear stress theory and a factor of safety of 2. *(Mallare L04, slide 53)*
>
> **Basis.** By the maximum shear stress theory ([[Introduction to Machine Design]]), yield strength in shear is $S_{ys} = S_y / 2$. Therefore $\tau_{\text{all}} = S_y / (2 \times FS)$ and $\sigma_{c,\text{all}} = S_y / FS$.
>
> **Allowable stresses**
>
> Shaft in shear: $\tau = \dfrac{400\ \text{MPa}}{2(2)} = 100\ \text{MPa}$
>
> Key in shear: $\tau_k = \dfrac{340\ \text{MPa}}{2(2)} = 85\ \text{MPa}$
>
> Key in crushing: $\sigma_{ck} = \dfrac{340\ \text{MPa}}{2} = 170\ \text{MPa}$
>
> **Maximum torque of the shaft**
>
> $T = \dfrac{\pi}{16}\,\tau\,d^3 = \dfrac{\pi}{16}(100\ \text{MPa})(45\ \text{mm})^3 = 1\,789\,235\ \text{N}\cdot\text{mm}$
>
> **Key length for shear**
>
> $l = \dfrac{T}{w\,\tau_k\,(d/2)} = \dfrac{1\,789\,235\ \text{N}\cdot\text{mm}}{(14\ \text{mm})(85\ \text{MPa})(22.5\ \text{mm})} = 66.82\ \text{mm}$
>
> **Key length for crushing**
>
> $l = \dfrac{T}{(t/2)\,\sigma_{ck}\,(d/2)} = \dfrac{1\,789\,235\ \text{N}\cdot\text{mm}}{(4.5\ \text{mm})(170\ \text{MPa})(22.5\ \text{mm})} = 103.95\ \text{mm}$
>
> > [!success] Answer
> > Crushing governs: $l = 103.95\ \text{mm}$; adopt **$l = 104\ \text{mm}$** (or 105 mm).

> [!example] Worked Example 7. Rigidity-governed protective flange coupling (Example 13.8, bonus question)
> Design a protective-type cast-iron flange coupling to transmit 90 kW at 250 rpm. The allowable shear stress for the shaft and key is 40 MPa, the allowable crushing stress for the key and bolts is 80 MPa, the allowable shear stress for the bolts is 30 MPa, and the allowable shear stress for the cast-iron flange is 15 MPa. The angle of twist of the shaft must not exceed 1° in a length of 20 diameters, with $G = 84\ \text{GPa}$. *(Mallare L04, slide 53)*
>
> **Basis.** Size the shaft twice (for strength and for torsional rigidity) and adopt the larger diameter. Follow standard flange proportions ($D = 2d$, $L = 1.5d$, $D_1 = 3d$, $D_2 = 4d$, $t_f = 0.5d$, $t_p = 0.25d$), with $n = 4$ bolts for $40 < d \le 100\ \text{mm}$.
>
> **Torque**
>
> $T = \dfrac{60(90\,000\ \text{W})}{2\pi(250\ \text{rpm})} = 3437.75\ \text{N}\cdot\text{m} = 3\,437\,747\ \text{N}\cdot\text{mm}$
>
> **Shaft diameter from strength**
>
> $d_{\text{str}} = \sqrt[3]{\dfrac{16T}{\pi\tau_s}} = \sqrt[3]{\dfrac{16(3\,437\,747\ \text{N}\cdot\text{mm})}{\pi(40\ \text{MPa})}} = 75.93\ \text{mm}$
>
> **Shaft diameter from torsional rigidity** ($L_{\text{twist}} = 20d$, $\theta = 1^\circ = \pi/180 = 0.017\,453\ \text{rad}$)
>
> $\theta = \dfrac{T(20d)}{(\pi/32)d^4 G} \;\Longrightarrow\; d^3 = \dfrac{32(20)T}{\pi G \theta} = \dfrac{640(3\,437\,747\ \text{N}\cdot\text{mm})}{\pi(84\,000\ \text{MPa})(0.017\,453\ \text{rad})} = 477\,740\ \text{mm}^3$
>
> $d_{\text{rig}} = 78.17\ \text{mm}$ (rigidity governs); adopt **$d = 80\ \text{mm}$**
>
> **Hub and flange checks**
>
> $D = 2d = 160\ \text{mm}$; $L = 1.5d = 120\ \text{mm}$; $t_f = 0.5d = 40\ \text{mm}$; $t_p = 0.25d = 20\ \text{mm}$; $D_2 = 4d = 320\ \text{mm}$
>
> Hub shear: $\tau_c = \dfrac{16(3\,437\,747)(160)}{\pi(160^4 - 80^4)} = 4.56\ \text{MPa} < 15\ \text{MPa}$ (safe)
>
> Flange shear at hub: $\tau_c = \dfrac{2(3\,437\,747)}{\pi(160)^2(40)} = 2.14\ \text{MPa} < 15\ \text{MPa}$ (safe)
>
> **Key check.** A standard rectangular $22 \times 14 \times 120\ \text{mm}$ key gives $\sigma_{ck} = 3\,437\,747 / [(120)(7)(40)] = 102.3\ \text{MPa} > 80\ \text{MPa}$ (fails in crushing). Adopting a square key $w = t = d/4 = 20\ \text{mm}$ of length $l = L = 120\ \text{mm}$:
>
> $\tau_k = \dfrac{3\,437\,747}{(120)(20)(40)} = 35.81\ \text{MPa} < 40\ \text{MPa}$ (safe)
>
> $\sigma_{ck} = \dfrac{3\,437\,747}{(120)(10)(40)} = 71.62\ \text{MPa} < 80\ \text{MPa}$ (safe)
>
> **Bolts** ($D_1 = 3d = 240\ \text{mm}$; $n = 4$ for $40 < d \le 100\ \text{mm}$)
>
> $3\,437\,747 = 4\left(\dfrac{\pi}{4}\right)d_1^2(30)(120) \;\Longrightarrow\; d_1^2 = 303.97\ \text{mm}^2 \;\Longrightarrow\; d_1 = 17.43\ \text{mm}$; adopt **M18** (or M20)
>
> $\sigma_{cb} = \dfrac{3\,437\,747}{(4)(18)(40)(120)} = 9.95\ \text{MPa} < 80\ \text{MPa}$ (safe)
>
> > [!success] Answer
> > Rigidity sets the shaft size: **$d = 80\ \text{mm}$**. Hub **160 mm $\times$ 120 mm**; flange **40 mm thick**, **320 mm OD**, **20 mm rim**; square key **20 mm $\times$ 20 mm $\times$ 120 mm**; **4 bolts of M18** on a **240 mm** pitch circle.

> [!tip] Quick fact
> When no torque is given, design the key for the full torsional capacity of the shaft. When a twist limit of $1^\circ$ in $20d$ is given, check both strength and rigidity and adopt the larger shaft diameter before proportioning the coupling.

## 8. Self-checks

> [!question]- 1. A 60 mm shaft transmits 1500 N·m through a key 18 mm wide, 11 mm thick, and 90 mm long. Find the shear and crushing stresses in the key.
> > [!success]- Answer
> > $S_s = 2T/(wLD) = 2(1\,500\,000)/[(18)(90)(60)] = 30.9\ \text{MPa}$. $S_c = 4T/(hLD) = 4(1\,500\,000)/[(11)(90)(60)] = 101.0\ \text{MPa}$.

> [!question]- 2. Why is half the key thickness used in the crushing formula?
> > [!success]- Answer
> > Half of the sunk key sits in the shaft keyseat and half in the hub keyway. Each side wall bears only on one half of the key height, so the crushing area on either part is $(h/2) \times L$.

> [!question]- 3. A key material has an allowable crushing stress equal to twice its allowable shear stress. Which key cross-section is equally strong in both modes?
> > [!success]- Answer
> > A square key ($w = h$). Because $S_c/S_s = 2w/h$, the stress ratio equals 2 when $w = h$.

> [!question]- 4. A shaft carries 2000 N·m through 6 splines, each 8 mm wide and 60 mm long, on a 50 mm shaft. Find the shear stress in the splines.
> > [!success]- Answer
> > $S_s = 2T/(wLDN_t) = 2(2\,000\,000)/[(8)(60)(50)(6)] = 27.8\ \text{MPa}$.

> [!question]- 5. Which coupling suits each case: (a) two shafts parallel but offset by a small amount, (b) two shafts meeting at an angle, (c) a drive with shock loading and slight misalignment?
> > [!success]- Answer
> > (a) Oldham coupling. (b) Universal (Hooke's) joint. (c) Bushed-pin flexible coupling.

> [!question]- 6. Which key transmits torque by friction alone, which suits a tapered shaft, and which is placed 90° apart for heavy reversing drives?
> > [!success]- Answer
> > The saddle key works by friction alone (light loads). The Woodruff key tilts in its semicircular seat to fit tapered shafts. Kennedy (tangent) keys sit 90° apart for heavy reversing drives.

> [!question]- 7. A keyway 12 mm wide and 4 mm deep is cut in a 40 mm shaft. By what fraction is the torsional strength reduced?
> > [!success]- Answer
> > $e = 1 - 0.2(12/40) - 1.1(4/40) = 1 - 0.06 - 0.11 = 0.83$. The torsional strength is reduced by **17 %**.

> [!question]- 8. A shaft transmits 90 kW at 250 rpm. The allowable shear stress is 40 MPa and the twist must not exceed 1° in 20 diameters. Taking $G = 84\ \text{GPa}$, find the shaft diameter.
> > [!success]- Answer
> > $T = 60(90\,000)/(2\pi \times 250) = 3437.75\ \text{N}\cdot\text{m}$. Strength: $d = \sqrt[3]{16(3\,437\,747)/(\pi \times 40)} = 75.93\ \text{mm}$. Rigidity ($L = 20d$, $\theta = \pi/180$): $d^3 = 640(3\,437\,747)/[\pi(84\,000)(0.017\,453)]$, so $d = 78.17\ \text{mm}$. Rigidity governs; adopt **80 mm**.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Sunk and square key sizing (shear versus crushing)

**Spot it.** Given shaft diameter $D$, power $P$ and speed $N$ (or torque $T$, or shaft shear stress alone), key $w \times h \times L$, and allowable $S_s$ and $S_c$.
**3-Minute Steps.**
  1. Find torque: $T = 9550\,P_{\text{kW}}/N$ ($\text{N}\cdot\text{m}$) or $T = 63\,025\,P_{\text{hp}}/N$ ($\text{lb}\cdot\text{in}$). If no torque is given, set $T = (\pi/16)\tau_{\text{shaft}} D^3$. Convert $T$ to $\text{N}\cdot\text{mm}$ ($\times 10^3$).
  2. Compute tangential force $F = 2T/D$.
  3. Solve shear length $L_s = 2T/(w D S_s)$ and crushing length $L_c = 4T/(h D S_c)$. Adopt $\max(L_s, L_c)$.
**Traps & conventions.** Crushing acts on **half** the key height ($h/2$), which puts a factor of **4** in $S_c = 4T/(hLD)$ versus **2** in shear. For a square key ($w = h = D/4$), $S_c = 2S_s$. Whenever $S_{c,\text{all}} < 2S_{s,\text{all}}$, crushing controls even for a square key.
**Sanity check.** For a standard key sized to full shaft torque, $L/D$ normally lands between $1.0$ and $1.6$ (exact equal-strength square key for unkeyed shaft: $L = 1.571D$).

### Pattern 2: Keyed shaft torque capacity and splines

**Spot it.** Asks for strength reduction factor $e$, keyed shaft torque, or shear stress across $N_t$ splines.
**3-Minute Steps.**
  1. For a keyed shaft, verify keyway depth $h = t/2$ (half the key height) and compute $e = 1 - 0.2(w/d) - 1.1(h/d)$.
  2. Compute keyed shaft torque $T = e\,(\pi/16)\,S_s\,d^3$.
  3. For splines, divide the single-key shear formula by tooth count: $S_s = 2T/(w L D N_t)$.
**Traps & conventions.** Plugging full key thickness $t$ instead of keyway depth $h = t/2$ into Moore's formula underestimates $e$ badly.
**Sanity check.** $e$ almost always sits between $0.75$ and $0.85$ (15 % to 25 % loss).

### Pattern 3: Muff (sleeve) coupling design

**Spot it.** Cast-iron sleeve/muff joining two shafts; asks for sleeve $D$, $L$, cast-iron shear stress $\tau_c$, or key stresses.
**3-Minute Steps.**
  1. Compute $T$ and shaft diameter $d = \sqrt[3]{16T/(\pi\tau_s)}$; round $d$ up to standard size.
  2. Set $D = 2d + 13\ \text{mm}$ and $L = 3.5d$.
  3. Check hollow-sleeve shear $\tau_c = 16TD/[\pi(D^4 - d^4)]$.
  4. Check key shear and crushing using **$l = L/2$** per shaft.
**Traps & conventions.** Using full sleeve length $L$ instead of $L/2$ for the key cuts the calculated key stress in half.
**Sanity check.** Cast-iron sleeve stress $\tau_c$ is usually well below the 10 to 15 MPa limit (often 2 to 6 MPa) because the $2d + 13\ \text{mm}$ wall is thick.

### Pattern 4: Rigid flange coupling design and reverse check

**Spot it.** Protective or unprotected flange coupling; asks for bolt diameter $d_1$, flange thickness $t_f$, hub stress $\tau_c$, or power capacity.
**3-Minute Steps.**
  1. Multiply mean torque by service factor first: $T_{\max} = T_{\text{mean}} \times SF$. If a twist limit ($\theta \le 1^\circ$ in $20d$) is given, take $d = \max(d_{\text{str}}, d_{\text{rig}})$.
  2. Apply standard proportions if unstated: $D = 2d$, $L = 1.5d$, $D_1 = 3d$, $D_2 = 4d$, $t_f = 0.5d$, $t_p = 0.25d$.
  3. Bolt shear: $T = n(\pi/4)d_1^2\tau_b(D_1/2)$ to find $d_1$; check bolt crushing $T = n d_1 t_f \sigma_{cb}(D_1/2)$.
  4. Flange shear at hub: $T = (\pi D^2/2)\tau_c t_f$; hub torsion: $\tau_c = 16TD/[\pi(D^4 - d^4)]$.
**Traps & conventions.** Bolts sit on pitch circle radius $D_1/2$, whereas the flange shears at hub radius $D/2$. Hub length $L$ must be increased if the required key length $l$ exceeds $1.5d$.
**Sanity check.** Bolt count $n$ is 3 ($d \le 40\ \text{mm}$), 4 ($40 < d \le 100\ \text{mm}$), or 6 ($100 < d \le 180\ \text{mm}$); bolt crushing stress is typically much lower than bolt shear stress.

## Appendix A. Formula sheet

**Keys and splines**

| Quantity | Formula | Symbols and units |
|---|---|---|
| Tangential force on key | $F = \dfrac{2T}{D}$ | $F$ (N), $T$ ($\text{N}\cdot\text{mm}$), $D$ shaft dia (mm) |
| Key in shear | $T = S_s\,w\,L\,\dfrac{D}{2}$; $S_s = \dfrac{2T}{wLD}$ | $w$ width (mm), $L$ length (mm), $S_s$ (MPa) |
| Key in crushing | $T = S_c\,\dfrac{h}{2}\,L\,\dfrac{D}{2}$; $S_c = \dfrac{4T}{hLD}$ | $h$ (or $t$) full key thickness (mm), $S_c$ (MPa) |
| Square key proportions | $w = h = D/4$; $S_c = 2S_s$ | Equal strength when $S_{c,\text{all}} = 2S_{s,\text{all}}$ |
| Equal-strength square key length | $L = \dfrac{\pi}{2}D \approx 1.571D$ | Same material, unkeyed shaft ($1.178D$ at $e = 0.75$) |
| Splines in shear | $S_s = \dfrac{2T}{wLDN_t}$ | $N_t$ number of spline teeth |
| Shaft strength factor (Moore) | $e = 1 - 0.2\left(\dfrac{w}{d}\right) - 1.1\left(\dfrac{h}{d}\right)$ | $h = t/2$ = keyway depth in shaft (mm) |
| Torque of keyed shaft | $T = e\,\dfrac{\pi}{16}\,S_s\,d^3$ | $e \approx 0.75$ to $0.85$ |

**Muff (sleeve) coupling**

| Quantity | Formula | Notes |
|---|---|---|
| Sleeve proportions | $D = 2d + 13\ \text{mm}$; $L = 3.5d$ | Cast-iron sleeve |
| Sleeve shear stress | $\tau_c = \dfrac{16TD}{\pi(D^4 - d^4)}$ | Checked as hollow shaft |
| Key length per shaft | $l = L/2$ | Half the total sleeve length |

**Rigid flange coupling**

| Quantity | Formula | Notes |
|---|---|---|
| Design torque | $T_{\max} = T_{\text{mean}} \times SF$ | Apply $SF$ before sizing any part |
| Standard proportions | $D = 2d$; $L = 1.5d$; $D_1 = 3d$; $D_2 = 4d$; $t_f = 0.5d$; $t_p = 0.25d$ | $n = 3$ ($d \le 40$), $4$ ($40 < d \le 100$), $6$ ($100 < d \le 180$) |
| Hub torsion | $T = \dfrac{\pi}{16}\,\tau_c\left(\dfrac{D^4 - d^4}{D}\right)$ | Cast-iron hollow shaft |
| Flange shear at hub | $T = \dfrac{\pi D^2}{2}\,\tau_c\,t_f$ | Shear cylinder $\pi D t_f$ at radius $D/2$ |
| Bolts in shear | $T = n\,\dfrac{\pi}{4}d_1^2\,\tau_b\,\dfrac{D_1}{2}$ | Pitch circle radius $D_1/2$ |
| Bolts in crushing | $T = n\,d_1\,t_f\,\sigma_{cb}\,\dfrac{D_1}{2}$ | Projected bearing area $d_1 t_f$ per bolt |

## Appendix B. Board traps

1. **Shear area versus crushing area:** shear acts on $w \times L$, while crushing acts on half the key height, $(h/2) \times L$.
2. **Lever arm for the key:** tangential force $F = 2T/D$ acts at the shaft radius $D/2$ rather than at the hub outside radius.
3. **Governing key length:** always solve both shear length and crushing length and adopt the larger value.
4. **Consistent SI units:** convert torque to $\text{N}\cdot\text{mm}$ ($\text{N}\cdot\text{m} \times 10^3$) when stresses are in MPa ($\text{N/mm}^2$) and lengths are in mm.
5. **Keyway depth in Moore's formula:** $h$ in $e = 1 - 0.2(w/d) - 1.1(h/d)$ is the keyway depth in the shaft ($t/2$) rather than the full key thickness $t$.
6. **Unstated torque:** when no torque or power is given, design the key for the full torsional capacity of the shaft, $T = (\pi/16)\tau d^3$.
7. **Muff coupling key length:** each shaft holds half of the total sleeve length, $l = L/2$.
8. **Flange versus bolt radius:** bolts act on the bolt pitch circle radius $D_1/2$, while the flange shears off the hub at the hub radius $D/2$.
9. **Bolt crushing area:** use the projected area $d_1 \times t_f$ per bolt, multiplied by $n$ bolts.
10. **Service factor first:** multiply $T_{\text{mean}}$ by $SF$ before sizing the shaft, hub, key, flange, or bolts.
11. **Hub length floor:** if the required key length $l$ exceeds $1.5d$, increase the hub length $L$ to match $l$.
12. **Weakest-link capacity:** the safe torque of a coupling is the smallest capacity among its components.
13. **Flexible coupling matching:** Oldham handles parallel offset, Hooke's universal joint handles angular misalignment, and bushed-pin handles shock plus slight offset.
14. **Friction-only saddle keys:** a saddle key cuts no keyseat in the shaft and carries light loads by friction alone.
15. **Equal-strength key length misprint:** Llovido prints $L = 1.1571D$ for an equal-strength square key; the exact unkeyed ratio is $(\pi/2)D = 1.571D$ (or $1.178D$ with ASME's 25 % keyway reduction).

## Appendix C. Source index

**Mallare, Lesson 04 Keys and Coupling (54 slides)**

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
| 10 to 12 | Woodruff, gib-head, feather, and saddle keys | 2.1, 2.2 |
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
| 53 | Bonus questions, Examples 13.2 and 13.8 | Worked Examples 6 and 7, Self-check 8 |
| 54 | End slide | not used (title) |

**Agerico U. Llovido, Machine Design Reviewer (2012), Sections C and D (pp. 13 to 19)**

| PDF Page | Content | Section |
|---|---|---|
| 13 to 15 | Key definitions; flat, square, round, Barth, gib-head, flat/hollow saddle, Woodruff, feather, Kennedy, rollpin, splines | 1, 2.1, 2.2, 2.3 |
| 15 to 16 | Key shear and crushing equations; square key proportions; hub lengths ($1.25D$ to $2.4D$); equal-strength length | 2.4, 3.2 |
| 17 to 18 | Coupling purposes; coupling vs. clutch; flange (spigot-and-recess), compression, Oldham, universal, and other flexible couplings | 1, 5.2, 5.3, 5.4 |
| 19 | Flange coupling bolt shear and compressive stress equations | 6.3 |

**Newly generated figures (`.webp` in `Images/`)**

| File | Description | Embedded in |
|---|---|---|
| `14.4-27-specialty-keys-barth-kennedy-round.webp` | Cross-sections of round, Barth, Kennedy (90°), and radial rollpin keys (Llovido Sec. C) | Section 2.2 |
| `14.4-28-key-shear-crushing-fbd-and-moore.webp` | Sunk key force path FBD and H. F. Moore's factor $e$ versus $h/d$ plot | Section 3.2 |
| `14.4-29-flange-coupling-torque-path-and-failure-planes.webp` | Inside-out torque chain and protective flange coupling cross-section with spigot-and-recess | Section 6.1 |

[^ex1310-shaft]: The data of Example 13.10 are not consistent for the shaft itself. A 35 mm shaft carrying 800 N·m experiences a torsional shear stress of $16(800\,000)/[\pi(35)^3] = 95.0\ \text{MPa}$, above the 63 MPa stated as safe for the shaft material. The problem does not ask for a shaft check, and the five requested answers do not depend on it. *(Mallare L04, slide 47)*

[^llovido-crushing]: Llovido's reviewer prints the crushing stress formula as $\sigma_c = 2T/(tLD) = 2F/(tL)$. Substituting $F = 2T/D$ into $2F/(tL)$ gives $\sigma_c = 4T/(tLD)$, which agrees with Mallare L04 slide 16 and standard mechanics. *(Llovido Sec. C, p. 15)*

[^llovido-equal-length]: Llovido prints $L = 1.1571D$ for a square key ($w = t = D/4$, $\sigma_c = 2\tau$) of the same material as the shaft. Equating $L(D/4)\tau(D/2) = (\pi/16)\tau D^3$ yields $L = (\pi/2)D = 1.5708D$ (likely a digit transposition of $1.571D$; applying ASME's 25 % keyway reduction $e = 0.75$ gives $1.1781D$). *(Llovido Sec. C, p. 16)*
