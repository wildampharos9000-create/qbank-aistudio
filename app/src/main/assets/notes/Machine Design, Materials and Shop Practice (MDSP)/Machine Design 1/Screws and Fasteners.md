---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Bolts, screws & power screws"
subtopic:
  - Thread terminology
  - Forms of screw threads
  - Types of screw fastenings and locking devices
  - Thread designation and standard dimensions
  - Stresses in screw fastenings
  - Preload, joint stiffness and separation
  - Cylinder covers, bolts of uniform strength and nut design
  - Bolted joints under eccentric loading
concepts:
  - major, minor and pitch diameter
  - pitch and lead
  - BSW, BA, unified and metric threads
  - bolt, screw, stud and set screw
  - jam nut, castle nut and positive locking
  - stress area and IS 4218 thread table
  - initial tension and tightening torque
  - joint constant and separation load
  - cylinder cover studs and leak-proof pitch
  - bolts of uniform strength
  - eccentrically loaded bolted joints
sources:
  - "Mallare, Lesson 05 Screws, Fasteners and Thread Mechanics v1.1, slides 1-33"
  - "Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 11 Screwed Joints, pp. 377-430"
  - "Llovido, Machine Design Reviewer (Lecture, Rev. 0), Section F Screw Fastenings, pp. 22-27"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Introduction to Machine Design]]"
  - "[[Axial Loading]]"
---
# Screws and Fasteners

> [!abstract] Overview
> - **Section 1** defines screwed joints and sets out thread anatomy (diameters, pitch, lead, hand, and starts).
> - **Section 2** compares fastening V-threads (BSW, BA, American National, Unified, Metric) against power-transmission threads (square, Acme, knuckle, buttress).
> - **Section 3** distinguishes bolts, screws, studs, and set screws (including set-screw torque and power) and explains how locking devices prevent vibration loosening.
> - **Section 4** decodes metric (M10 x 1.5 6g/6H) and unified (1/2-13 UNC 2A) thread designations.
> - **Section 5** tabulates IS 4218 coarse and fine metric dimensions and analyzes tightening, external, and combined stresses in bolts.
> - **Section 6** develops preload, the joint constant $K$, member unloading, and joint separation load.
> - **Section 7** covers cylinder cover studs and leak-proof pitch, boiler stays, bolts of uniform strength, and nut height rules (Worked Examples 6 to 8).
> - **Section 8** analyzes eccentrically loaded bolted brackets for loads parallel to the bolt axis, perpendicular to the bolt axis, on circular bases, and in the bolt plane (Worked Examples 9 to 11).
> - **Section 9** tests the topic with ten folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** Mallare, *Screws, Fasteners, and Thread Mechanics* v1.1, 33 slides, cited as *(Mallare L05, slide n)*; R. S. Khurmi and J. K. Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 11 (*Screwed Joints*, pp. 377-430), cited as *(Khurmi Ch. 11, p. n)*; and A. U. Llovido, *Machine Design Reviewer (Lecture)*, Section F (*Screw Fastenings*, pp. 22-27), cited as *(Llovido Sec. F, p. n)*. Metric bolt sizing uses Table 11.1 (IS 4218 coarse and fine series), reproduced in Section 5.1.

**How to read this pack.** Sections 1 to 4 establish thread geometry, hardware types, and designations tested directly in board MCQs. Sections 5 and 6 build the core mechanical model: every bolt calculation reduces to finding the axial or shear load on the critical bolt, dividing by the resisting area (stress area $A_s$ or core area $\frac{\pi}{4}d_c^2$), and picking the next standard bolt size up. Sections 7 and 8 apply that model to cylinder covers, shock-loaded bolts, and eccentric brackets.

**Assumed background.** Direct tensile, shear, bearing, and combined principal stresses come from [[Introduction to Machine Design]]. Axial deformation $\delta = PL/(AE)$ and stiffness-proportional load sharing in parallel members come from [[Axial Loading]]; that same compatibility relation governs preloaded bolted joints in Section 6. Flange-coupling bolt shear is detailed in [[Keys and Couplings]], and cyclic mean/alternating stress with Soderberg's criterion appears in [[Variable Stresses and Fatigue]]. Power screws, which transmit motion under continuous sliding rather than clamping static parts, follow in [[Power Screws]], and turnbuckles using this pack's thread table appear in [[Cotter and Knuckle Joints]].

## 1. Definitions and thread terminology

Picture two steel flanges bolted together on a steam pipe or a pump casing. A cylindrical steel bar with a helical ridge cut around its end passes through drilled holes in both flanges, and a threaded nut turns onto the far end until its face bears hard against the flange. Turning the nut stretches the bolt slightly like a stiff spring while squeezing the two flanges together; the resulting clamping force and friction lock the parts in place without welding, so a mechanic can later unscrew the nut and open the casing for inspection without damaging either part. If the joint is overloaded, the bolt snaps across its thinnest metal section at the bottom of the thread grooves, or the helical ridges strip off in shear.

> [!info] Screw
> A **screw** is a simple machine that converts rotational motion into linear motion by means of a continuous helical groove cut on a cylindrical surface.
>
> *(Mallare L05, slide 2; Khurmi Ch. 11, p. 377)*

> [!info] Screwed joint
> A **screwed joint** is a **temporary** fastening (chiefly a bolt and nut) in which parts are held together by the clamping force and friction generated by the threads, allowing assembly and disassembly without damage to the connected parts.
>
> Advantages: high reliability, convenient assembly and disassembly, wide adaptability, and low cost through standardization.
>
> Main disadvantage: **stress concentration at the thread roots**, which makes threaded sections vulnerable under fluctuating or shock loads.
>
> *(Mallare L05, slide 2; Khurmi Ch. 11, pp. 377-378)*

![[14.5-01-screwed-joint.webp|340]]
*A screwed joint: the bolt (1) clamps the two parts (2 and 3) by the tension in its shank. Mallare L05, slide 3.*

### 1.1 Starts and handedness

| Kind of thread | Meaning | Practical reason |
|---|---|---|
| **Single thread (single-start)** | One continuous helix; lead equals pitch ($l = p$) | Standard for fasteners because the small helix angle keeps the thread **self-locking** against backing out |
| **Double (multiple-start) thread** | Two or more parallel helices cut side by side; lead $l = \text{starts} \times p$ | Advances faster per turn for quick assembly (bottle caps, valve stems, rapid-feed screws) |
| **Right-hand thread** | Tightens **clockwise**; viewed from the side, ridges slope uphill to the right | Universal default across machines |
| **Left-hand thread** | Tightens **counter-clockwise**; ridges slope uphill to the left | Used where rotation would loosen a right-hand thread (left-side bicycle pedal, circular-saw arbor) or where opposite-hand threads draw two rods together (turnbuckles) |

*(Mallare L05, slides 2 and 3; Khurmi Ch. 11, p. 377)*

![[14.5-02-single-and-double-thread.webp|380]]
*Single thread (one helix, left) and double thread (two helices side by side, right). Mallare L05, slide 2.*

![[14.5-03-left-and-right-hand-thread.webp|360]]
*Left-hand thread slopes uphill to the left; right-hand thread slopes uphill to the right. Mallare L05, slide 3.*

### 1.2 Thread anatomy

| Term | Symbol | Meaning |
|---|---|---|
| **Major diameter** | $d$ (or $D$) | Largest diameter, measured crest to crest; the **nominal** diameter used to specify the screw |
| **Minor (core, root) diameter** | $d_c$ | Smallest diameter, measured root to root; sets the weakest cross-section |
| **Pitch (effective) diameter** | $d_p$ | Diameter of the imaginary cylinder where thread thickness equals the space between adjacent threads; the diameter at which bolt and nut flanks meet in full contact |
| **Pitch** | $p$ | Axial distance from a point on one thread to the corresponding point on the next: $p = 1 / (\text{threads per unit length})$ |
| **Lead** | $l$ | Axial distance the screw advances in one complete revolution: $l = \text{starts} \times p$ |
| **Crest** | | Top surface joining the two flanks of a thread |
| **Root** | | Bottom surface joining two adjacent flanks |
| **Flank** | | Straight or curved surface connecting the crest and root |
| **Angle of thread** | | Angle included between adjacent flanks in an axial plane |
| **Slope** | | Half the pitch of the thread ($p/2$) |
| **Depth of thread** | | Perpendicular distance between crest and root |

*(Mallare L05, slide 4; Khurmi Ch. 11, pp. 378-379; Llovido Sec. F, p. 22)*

![[14.5-04-screw-thread-terms.webp|500]]
*Terms used in screw threads: major, pitch and minor diameters, pitch, crest, root, flank, depth and angle of thread. Mallare L05, slide 4.*

**Lead and pitch are equal only for a single-start thread.** A double-start thread with pitch $p$ advances $2p$ per turn, and a triple-start thread advances $3p$ per turn.

**The weakest tensile section of a bolt lies at the minor (core) diameter.** Cutting helical grooves removes the outer ring of metal between $d$ and $d_c$, so the solid shank diameter $d$ overstates the load-carrying section. *(Mallare L05, slide 32)*

> [!tip] Quick fact
> - A screw is specified by its **major (nominal) diameter** $d$; the **pitch diameter** is also called the **effective diameter**.
> - Lead equals pitch only for a single-start thread: $l = \text{starts} \times p$.
> - The main disadvantage of screwed joints compared with welded or riveted joints is **stress concentration at the thread roots**.

## 2. Forms of screw threads

Thread cross-sections divide into two functional families. A fastening bolt needs high thread friction so vibration does not back the nut off, and it needs a wide, strong root to resist snapping in tension; a triangular V-profile delivers both because the sloped flanks wedge against the nut and amplify normal force. A power screw (such as a lathe lead screw or a screw jack) moves heavy loads continuously under rotation, so wedging friction wastes power as heat; it uses square, trapezoidal, or asymmetric flanks to trade wedging friction for efficiency. *(Mallare L05, slide 32)*

### 2.1 Fastening threads (V-threads)

| Fastening thread | Thread angle | Geometry and typical use |
|---|---|---|
| **British Standard Whitworth (BSW)** | **55°** | Symmetrical V-thread with **rounded crests and roots** (reduces stress concentration); coarse pitches for general British bolts. Fine variant (**BSF**) gives a larger root for vibration service (aero and automotive); pipe variant (**BSP**) is specified by pipe bore |
| **British Association (BA)** | **47.5°** | Fine-pitch modification of BSW with rounded crests and roots; used on small screws, watches, and precision instruments |
| **American National Standard (ANS / Sellers)** | **60°** | **Flat crests and roots** (withstands rough handling better than sharp V-threads); general US bolts and tapped holes |
| **Unified (UNS)** | **60°** | Joint UK-Canada-US interchangeable inch standard ($H = 0.86603\,p$); rounded roots on external threads improve fatigue resistance |
| **ISO Metric** | **60°** | International and Indian (IS 4218) standard ($H = 0.86603\,p$, basic depth $d_p = d - 0.6495\,p$, bolt core $d_c = d - 1.2268\,p$) |

*(Mallare L05, slides 5 and 6; Khurmi Ch. 11, pp. 379-382; Llovido Sec. F, pp. 23-24)*

![[14.5-05-bsw-and-ba-threads.webp|480]]
*British Standard Whitworth thread (55°, rounded crest and root) and British Association thread (47.5°). Mallare L05, slide 5.*

![[14.5-06-american-and-unified-threads.webp|480]]
*American National Standard thread and Unified standard thread, both 60°, $H = 0.866\,p$. Mallare L05, slide 5.*

### 2.2 Power-transmission threads

| Power thread | Thread angle | Mechanical behavior and applications |
|---|---|---|
| **Square** | **0°** (vertical flanks) | **Highest efficiency** and **zero radial (bursting) force** on the nut, but **weakest in shear at the root**, difficult to cut on a lathe, and cannot compensate for wear with a split nut. Pitch is typically twice that of a BSW thread of the same diameter; depth $h = p/2$. Used on machine-tool feed mechanisms, valve spindles, and screw jacks |
| **Acme** | **29°** (metric trapezoidal: **30°**) | Modified square thread with sloped flanks: stronger root, easier to cut, and **allows a split (half) nut** to engage and disengage smoothly. Standard for lathe lead screws, bench vices, and brass valves |
| **Knuckle** | Rounded (radius $p/4$) | Circular crests and roots resist chipping in rough, dirty service; can be cast or rolled cheaply. Found on **railway carriage couplings**, fire hydrants, glass bottle necks, and large electrical insulators |
| **Buttress** | Asymmetric (vertical load flank, 45° back flank) | Combines the low friction of a square thread with the root shear strength of a V-thread, but carries heavy thrust **in one direction only**. Used on bench-vice spindles, heavy jacks, and artillery breech blocks |

*(Mallare L05, slides 5 and 6; Khurmi Ch. 11, pp. 380-381)*

![[14.5-07-square-and-acme-threads.webp|480]]
*Square thread (depth $p/2$) and Acme thread (29°). Mallare L05, slide 5.*

![[14.5-08-knuckle-thread.webp|292]]
*Knuckle thread: rounded crests and roots of radius $p/4$. Mallare L05, slide 6.*

![[14.5-09-buttress-thread.webp|480]]
*Buttress thread: one flank square to the axis and the other at 45°, for one-way thrust. Mallare L05, slide 6.*

> [!tip] Quick fact
> - Thread angles: **BSW = 55°**, **BA = 47.5°**, **ANS / Unified / Metric = 60°**, **Acme = 29°**, **Metric trapezoidal = 30°**.
> - **Square thread:** highest efficiency, zero radial bursting force, weakest root. **Buttress thread:** heavy thrust in one direction only. **Knuckle thread:** railway carriage couplings and dirty/rough service.

## 3. Screw fastenings and locking devices

### 3.1 Common types of screw fastenings

Walk up to an engine block or a pump casing and you will see three different ways threaded hardware clamps a cover plate down. Where both sides of the flange are accessible, a **through bolt** slips through plain drilled holes and takes a nut on the back. Where the bottom casting is thick and blind, a **tap bolt** screws straight into a tapped hole in the casting. Where a cast-iron cylinder cover has to be removed repeatedly for maintenance, a **stud** stays screwed permanently into the casting and only the outer nut comes off, preventing the soft cast-iron internal threads from wearing out or stripping. *(Khurmi Ch. 11, pp. 383-384)*

| Fastening | Geometry and clamping action | Engineering reason and typical use |
|---|---|---|
| **Through bolt (bolt)** | Cylindrical shank with head at one end and nut at the other; passes through **clearance holes in both parts** | Cheap and easy to replace. Holes are **reamed** for a snug shank fit only when the bolt carries transverse shear |
| **Tap bolt (screw)** | Headed screw passing through a clearance hole in one part and **threading directly into a tapped hole** in the other; no nut | Used where the back side is inaccessible; avoided on cast-iron covers removed often because unscrewing damages the tapped hole |
| **Stud** | **Headless** round bar threaded at both ends; one end stays seated in a tapped hole, the other takes a nut | Preferred for **engine and pump cylinder covers** and valve chests; protects casting threads during repeated overhaul |
| **Cap screw** | Similar to a tap bolt, smaller sizes, finished head forms (hexagonal, fillister, round, flat, hex socket, fluted socket) | Precision machine assemblies; socket heads sit flush in counterbored recesses |
| **Machine screw** | Small fastener with slotted or cross-recessed head, usually used with a nut | Light brackets, electrical panels, covers |
| **Set screw** | Usually headless; threads through a hub or collar so its hardened point presses directly onto a shaft | Locks collars or light hubs against sliding or rotation by friction; also used with a key to prevent axial drift |

*(Mallare L05, slides 7 and 8; Khurmi Ch. 11, pp. 383-384)*

Additional specialty fasteners tested in board terminology *(Llovido Sec. F, p. 25)*:
- **Coupling bolt:** finished all over, usually coarse-threaded, fitted into reamed flange holes.
- **Carriage bolt:** round domed head with a short **square, finned, or ribbed neck** underneath that locks into wood or a square slot so the bolt cannot spin while tightening.
- **Stove bolt:** inexpensive small-size bolt with slotted head and square nut.
- **U-bolt:** U-shaped bar threaded at both ends, used to clamp leaf springs to axles or pipes to supports.
- **Plow bolt / Track bolt / Lag screw:** countersunk flush head for farm machinery (plow bolt); oval-neck bolt for railway fishplates (track bolt); heavy coarse wood screw with a square or hex head for anchoring machinery to timber bases (lag screw).

![[14.5-10-through-bolt-tap-bolt-stud.webp|480]]
*(a) Through bolt with nut, (b) tap bolt into a tapped hole, (c) stud. Mallare L05, slide 7.*

![[14.5-11-cap-screw-heads.webp|480]]
*Cap screws: (a) hexagonal head, (b) fillister, (c) round, (d) flat, (e) hexagonal socket, (f) fluted socket. Mallare L05, slide 7.*

![[14.5-12-set-screws.webp|480]]
*Set screws with different point styles. Mallare L05, slide 8.*

![[14.5-13-set-screw-on-collar.webp|440]]
*A set screw locking a collar to a shaft. Mallare L05, slide 8.*

**Empirical sizing and torque of a set screw.** For light power transmission without a key, the set-screw diameter $d$ and holding capacity depend on shaft diameter $D$ *(Khurmi Ch. 11, pp. 384-385; Llovido Sec. F, p. 27)*:

| Quantity | SI convention (Khurmi) | USCS convention (Llovido) |
|---|---|---|
| Set-screw diameter | $d = 0.125\,D + 8\ \text{mm}$ ($D$ in mm) | $d = 0.125\,D$ ($D$ in in) |
| Tangential force at shaft surface | $F = 6.6\,d^{2.3}\ \text{N}$ ($d$ in mm) | |
| Torque transmitted | $T = F\,\dfrac{D}{2}\ \text{N}\cdot\text{m}$ ($D$ in m) | $T = 1250\,D\,d^{2.3}\ \text{in}\cdot\text{lb}$ |
| Power transmitted | $P = \dfrac{2\pi N T}{60}\ \text{W}$ | $P = \dfrac{D\,n\,d^{2.3}}{50}\ \text{hp}$ ($n$ in rpm) |

> [!tip] Quick fact
> - A **bolt** uses a nut; a **screw (tap bolt)** threads into a tapped hole without a nut; a **stud** has no head and is preferred for cast-iron cylinder covers.
> - Fasteners should be located so they carry **tension or shear**, keeping bending to a minimum (use spherical seat washers or clearance recesses if surfaces are uneven). *(Khurmi Ch. 11, p. 382)*

### 3.2 Locking devices

A standard nut holds well under steady static loads because flank friction exceeds the helix angle. Under machine vibration or reversing impact loads, however, micro-slip momentarily breaks static friction on the flanks and lets the nut walk backward (precess) down the thread until clamping force disappears. Locking devices either raise friction deliberately or insert a physical metal stop (**positive locking**) that must shear before the nut can turn. *(Mallare L05, slides 9 and 10; Khurmi Ch. 11, pp. 385-386)*

| Device | Lock type | How it locks and practical notes |
|---|---|---|
| **Jam nut (lock or check nut)** | Friction | A thinner nut ($0.5d$ to $0.7d$ thick) is jammed against the main nut. Theoretically the **thin nut goes underneath** because the upper nut carries the full axial load; in shop practice the thin nut often goes on top (or two equal nuts are used) because thin spanners are uncommon |
| **Castle nut** | **Positive** | Hexagonal body with a slotted cylindrical top; a **split (cotter) pin** passes through opposite slots and a drilled hole in the bolt. Extensively used in **automotive** shock and vibration joints |
| **Sawn nut (Wiles nut)** | Friction | Slotted halfway across; tightening a small cap screw closes the slot and pinches the bolt threads |
| **Penn, ring, or grooved nut** | **Positive** | Hex upper part with a recessed cylindrical lower groove; a set screw through the counterbored adjoining part locks into the groove without bruising the thread. Used near edges such as marine connecting-rod big ends |
| **Pin locking** | **Positive** | A taper pin or cotter pin passes straight through the nut and bolt, or a split pin sits directly above the nut |
| **Plate locking (stop plate)** | **Positive** | A notched plate fixed to the machine body engages the hex flats, allowing adjustment and locking in **30°** increments |
| **Spring lock washer** | Friction (not positive) | Helical split washer whose hardened sharp edges bite into the nut and plate when flattened |

*(Mallare L05, slides 9 and 10; Khurmi Ch. 11, pp. 385-386)*

![[14.5-14-jam-nut-proportions.webp|480]]
*Jam (lock) nut arrangements: main nut and lock nut thicknesses between $0.5d$ and $d$. Mallare L05, slide 9.*

![[14.5-15-jam-nut-section.webp|420]]
*Jam nuts in section: the second nut is jammed against the first. Mallare L05, slide 9.*

![[14.5-16-castle-sawn-penn-nuts.webp|480]]
*Castle nut, sawn (Wiles) nut, and Penn (ring or grooved) nut, with proportions in terms of $d$. Mallare L05, slide 10.*

![[14.5-17-castle-nut-split-pin.webp|340]]
*Castle nut with a split pin through the slots and the bolt. Mallare L05, slide 10.*

> [!tip] Quick fact
> - **Positive locking devices** (castle nut with split pin, pin lock, locking plate, Penn/ring nut) require metal to shear before loosening; a **spring lock washer** is a friction device and is **not** a positive lock. *(Khurmi Ch. 11, p. 430)*
> - A **washer** is specified by its **hole (inside) diameter**, not its outer diameter. *(Khurmi Ch. 11, p. 430)*

## 4. Thread designation

Before ordering stock or reading a workshop drawing, an engineer has to translate a compact alphanumeric code into exact diameter, pitch, and fit. Metric and Unified codes look similar on a blueprint, yet they encode thread spacing in opposite ways: metric states the pitch directly in millimetres, whereas Unified states how many threads pack into one inch. *(Mallare L05, slides 11 to 13)*

### 4.1 Metric designation: M10 x 1.5 (or M16 x 2-6g / 6H)

| Code | Meaning |
|---|---|
| **M** | ISO Metric 60° thread |
| **10** | Nominal (major) diameter in mm |
| **1.5** | Pitch in mm per thread (omitted when coarse pitch is implied, e.g., **M16** implies coarse 2 mm pitch) |
| **6g / 6H** | Tolerance class: number = grade (smaller number = finer tolerance; IS 4218 uses 7 fine, 8 medium, 9 coarse); **lowercase letter (`g`, `d`, `h`) = external (bolt)** thread, **capital letter (`H`) = internal (nut)** thread |

*(Mallare L05, slide 13; Khurmi Ch. 11, pp. 386-387)*

![[14.5-20-metric-thread-designation.webp|400]]
*Reading a metric designation: M16 x 2-6g (external) and M16 x 2-6H (internal). Mallare L05, slide 13.*

### 4.2 Unified designation: 1/2-13 UNC 2A

| Code | Meaning |
|---|---|
| **1/2** | Nominal (major) diameter in inches |
| **13** | **Threads per inch (TPI)**, so pitch $p = 1/13\ \text{in}$ |
| **UNC** | Series: **UNC** (Unified National Coarse), **UNF** (Fine), **UNEF** (Extra Fine), or **8UN** (constant 8 TPI for large diameters) |
| **2** | Class of fit: **1** loose (quick assembly, dirty work), **2** general-purpose standard, **3** tight precision fit |
| **A** | **External** thread (**B** is internal thread) |

*(Mallare L05, slides 11 and 12)*

![[14.5-18-unf-and-unc-bolts.webp|300]]
*Same nominal diameter with fine (UNF) and coarse (UNC) pitch. Mallare L05, slide 11.*

![[14.5-19-unified-thread-designation.webp|400]]
*Reading a unified designation: 1/4-20 UNC-2A (external) and 1/4-20 UNF-3B (internal). Mallare L05, slide 12.*

> [!tip] Quick fact
> - **Metric (`M24 x 2`)** gives nominal diameter in mm and **pitch in mm**; **Unified (`1/2-13 UNC 2A`)** gives nominal diameter in inches and **threads per inch**.
> - **External vs. internal:** Unified uses **A** (external) and **B** (internal); Metric uses **lowercase** (`6g`) for external and **CAPITAL** (`6H`) for internal.

## 5. Stresses in screw fastenings

### 5.1 Tensile stress area and standard metric dimensions

When a threaded bolt is pulled in a tensile testing machine, it breaks at a load slightly higher than the core area $\frac{\pi}{4}d_c^2$ predicts because the helical thread ridge stiffens the root cross-section against necking. Experiments show the effective resisting area equals the area of a circle whose diameter is the mean of the pitch diameter $d_p$ and core diameter $d_c$.

> [!info] Stress area
> The **stress area** $A_s$ is the effective cross-sectional area used to compute the direct tensile stress in a threaded fastener.
>
> Formula: $A_s = \dfrac{\pi}{4}\left(\dfrac{d_p + d_c}{2}\right)^2$
>
> Units: $\text{mm}^2$ (or $\text{in}^2$).
>
> *(Mallare L05, slide 14; Khurmi Ch. 11, p. 389)*

**Use the tabulated stress area or core diameter from IS 4218 whenever a table is available.** Use the coarse-thread rule of thumb $d_c \approx 0.84\,d$ only when no table is provided. *(Mallare L05, slide 32; Khurmi Ch. 11, p. 388)*

**Table 5.1. Standard ISO metric thread dimensions (IS 4218, Khurmi Table 11.1)**

| Designation | Pitch $p$ (mm) | Major dia. $d$ (mm) | Pitch dia. $d_p$ (mm) | Bolt core dia. $d_c$ (mm) | Stress area $A_s$ ($\text{mm}^2$) |
|---|---:|---:|---:|---:|---:|
| **Coarse series** | | | | | |
| M4 | 0.7 | 4.000 | 3.545 | 3.141 | 8.78 |
| M5 | 0.8 | 5.000 | 4.480 | 4.019 | 14.2 |
| M6 | 1.0 | 6.000 | 5.350 | 4.773 | 20.1 |
| M8 | 1.25 | 8.000 | 7.188 | 6.466 | 36.6 |
| M10 | 1.5 | 10.000 | 9.026 | 8.160 | 58.3 |
| M12 | 1.75 | 12.000 | 10.863 | 9.858 | 84.0 |
| M14 | 2.0 | 14.000 | 12.701 | 11.546 | 115 |
| M16 | 2.0 | 16.000 | 14.701 | 13.546 | 157 |
| M18 | 2.5 | 18.000 | 16.376 | 14.933 | 192 |
| M20 | 2.5 | 20.000 | 18.376 | 16.933 | 245 |
| M22 | 2.5 | 22.000 | 20.376 | 18.933 | 303 |
| M24 | 3.0 | 24.000 | 22.051 | 20.320 | 353 |
| M27 | 3.0 | 27.000 | 25.051 | 23.320 | 459 |
| M30 | 3.5 | 30.000 | 27.727 | 25.706 | 561 |
| M33 | 3.5 | 33.000 | 30.727 | 28.706 | 694 |
| M36 | 4.0 | 36.000 | 33.402 | 31.093 | 817 |
| M39 | 4.0 | 39.000 | 36.402 | 34.093 | 976 |
| M42 | 4.5 | 42.000 | 39.077 | 36.416 | 1104 |
| M45 | 4.5 | 45.000 | 42.077 | 39.416 | 1300 |
| M48 | 5.0 | 48.000 | 44.752 | 41.795 | 1465 |
| M52 | 5.0 | 52.000 | 48.752 | 45.795 | 1755 |
| M56 | 5.5 | 56.000 | 52.428 | 49.177 | 2022 |
| M60 | 5.5 | 60.000 | 56.428 | 53.177 | 2360 |
| **Fine series (selected)** | | | | | |
| M12 x 1.25 | 1.25 | 12.000 | 11.184 | 10.466 | 92.1 |
| M16 x 1.5 | 1.5 | 16.000 | 15.026 | 14.160 | 167 |
| M20 x 1.5 | 1.5 | 20.000 | 19.026 | 18.160 | 272 |
| M24 x 2 | 2.0 | 24.000 | 22.701 | 21.546 | 384 |
| M30 x 2 | 2.0 | 30.000 | 28.701 | 27.546 | 621 |
| M36 x 3 | 3.0 | 36.000 | 34.051 | 32.319 | 865 |

*(Khurmi Ch. 11, Table 11.1, pp. 387-388; Mallare L05, slides 22, 23, 25, 27 and 31)*[^m20]

> [!tip] Quick fact
> - Always choose the **next standard size up** so the selected bolt's stress area $A_s$ (or core diameter $d_c$) is at least the required value.
> - No table given? Estimate coarse core diameter as **$d_c \approx 0.84\,d$**.
> - Notice the convention split: Mallare uses **stress area $A_s$** for tensile sizing, whereas Khurmi's worked examples often use **core area $\frac{\pi}{4}d_c^2$** (about 8 to 10% smaller and therefore slightly more conservative).

### 5.2 Initial stresses from tightening (screwing up)

Before a machine even turns on, tightening the nut with a wrench sets up five distinct stresses inside the bolt *(Mallare L05, slides 14 to 17; Khurmi Ch. 11, pp. 389-390)*:

![[14.5-21-bolt-tightening-stresses.webp|260]]
*Tightening torque produces tensile stress and torsional shear stress in the bolt; thread friction resists the torque. Mallare L05, slide 14.*

1. **Direct tensile stress** from stretching the bolt: $\sigma_t = \dfrac{P_i}{A_s}$.
2. **Torsional shear stress** from thread friction resisting the wrench: $\tau = \dfrac{16\,T}{\pi\,d_c^3}$. Repeated unscrewing and tightening scores the threads and raises $T$.
3. **Shear stress across the threads** (stripping).
4. **Crushing (bearing) stress** on the mating thread flanks and under the head and nut.
5. **Bending stress** if the bearing face under the head or nut is not perpendicular to the bolt axis.

**Empirical initial tension (Khurmi / Mallare).** Because workshop wrenching force is difficult to predict, experimental rules give the initial tension in newtons directly from nominal diameter $d$ (in mm) *(Mallare L05, slide 25; Khurmi Ch. 11, p. 389)*:

$$P_i = 2840\,d\ \text{N} \quad (\text{fluid-tight joint, } d \text{ in mm})$$

$$P_i = 1420\,d\ \text{N} \quad (\text{ordinary non-fluid-tight joint, } d \text{ in mm})$$

**Why bolts smaller than M16 are avoided in fluid-tight joints:** The tightening pull $P_i = 2840\,d$ grows linearly with $d$, while the bolt's resisting area $A_s$ shrinks as $d^2$. Consequently the tightening stress $\sigma_i = P_i / A_s \propto 1/d$ climbs sharply on small bolts, so a mechanic using a standard spanner can easily twist off bolts smaller than M16 or M18 before any service load acts. *(Khurmi Ch. 11, pp. 389, 397)*

**Tightening torque and preload.** About 90% of the wrench torque goes into overcoming friction under the nut face and between the threads; only about 10% actually stretches the bolt. The torque required to reach preload $F_i$ on a bolt of nominal diameter $D$ is *(Mallare L05, slide 14; Llovido Sec. F, p. 26)*:

$$T = K_{\text{torque}}\,F_i\,D$$

| Thread and collar condition | Empirical relation |
|---|---|
| As received, dry | $T = 0.20\,F_i\,D$ |
| Lubricated | $T = 0.15\,F_i\,D$ |

**Proof-load and USCS board conventions (Llovido / Machinery's Handbook)** *(Llovido Sec. F, pp. 25-27)*:
- Tightening stress from proof strength $\sigma_p$: $\sigma_i = 0.90\,\sigma_p$ (or $\sigma_i = 0.85\,\sigma_y$ when proof stress is unavailable), giving $F_i = \sigma_i A_s$.
- Design tensile stress (USCS, $A_s$ in $\text{in}^2$, $D$ in inches): $\sigma_d = \dfrac{\sigma_y}{6}\,A_s^{1/2}$ for $D < \tfrac{3}{4}\ \text{in}$, and $\sigma_d = 0.4\,\sigma_y$ for $D > \tfrac{3}{4}\ \text{in}$.
- Working strength of a bolt in a gasketed/packed joint (Machinery's Handbook, $D$ in inches, $\sigma_t$ in psi): $W = \sigma_t\left(0.55\,D^2 - 0.25\,D\right)\ \text{lb}$.

**Shear across the threads (thread stripping)** *(Mallare L05, slide 16; Khurmi Ch. 11, p. 390)*:

| Member | Formula | Meaning of symbols |
|---|---|---|
| External thread (screw) | $\tau_s = \dfrac{P}{\pi\,d_c\,b\,n}$ | $b$ = thread width at root, $n$ = number of engaged threads |
| Internal thread (nut) | $\tau_n = \dfrac{P}{\pi\,d\,b\,n}$ | Larger circumference ($\pi d > \pi d_c$), so for the same material the **screw thread strips before the nut thread** |

![[14.5-22-thread-shear-section.webp|480]]
*Section through engaged threads: the external thread shears at root width $w_s$, the internal thread at $w_n$. Mallare L05, slide 15.*

**Crushing of the threads** *(Mallare L05, slide 16; Khurmi Ch. 11, p. 390)*:

$$\sigma_c = \frac{P}{\pi\,(d^2 - d_c^2)\,n}$$

[^crushing-area]

**Bending from misalignment** *(Mallare L05, slide 17; Khurmi Ch. 11, p. 390)*:

$$\sigma_b = \frac{x\,E}{2\,l}$$

where $x$ is the difference in height between opposite corners of the nut or head, $E$ is Young's modulus, and $l$ is the bolt shank length.

![[14.5-25-bolt-bending-misalignment.webp|480]]
*Bolt bent by a nut or head seated on a surface not square to the bolt axis. Mallare L05, slide 17.*

**Unequal load sharing among engaged threads.** Because the bolt stretches in tension while the nut compresses, the thread pitches deform in opposite directions at the bearing face. In a standard six-thread nut, the **first engaged thread carries 34%** of the entire axial load, followed by 23%, 16%, 11%, 9%, and 7%. Simply making a nut taller does not equalize the load across the threads. *(Mallare L05, slides 15 and 32)*

![[14.5-23-nut-thread-load-distribution.webp|380]]
*Load taken by each engaged thread of a 7/8-9 Grade 8 nut: the first engaged thread carries 34% of the load. Mallare L05, slide 15.*

![[14.5-24-thread-stress-plot.webp|420]]
*Stress distribution along engaged threads: highest at the first thread near the bearing face. Mallare L05, slide 15.*

> [!tip] Quick fact
> - Fluid-tight initial tension: **$P_i = 2840\,d$** N ($d$ in mm); ordinary joint: **$P_i = 1420\,d$** N. Avoid bolts smaller than **M16** for fluid-tight joints.
> - Tightening torque: **$T = 0.20\,F_i D$** (dry) and **$T = 0.15\,F_i D$** (lubricated).
> - In a six-thread nut, the **first engaged thread carries about one-third (34%)** of the total load.

### 5.3 Stresses from external forces and combined loading

In service, an external load pulls the bolt along its axis (tension), tries to slide the clamped plates past each other (transverse shear), or applies both at once. Whenever a bolted joint must resist shear, position the unthreaded shank across the shear plane (fitted into reamed holes) or relieve the bolts with dowel/shear pins so the thread roots do not carry shear. *(Khurmi Ch. 11, p. 392)*

| Stress | Formula | Area basis |
|---|---|---|
| Direct tensile | $\sigma_t = \dfrac{P}{A_s}$ (or $\dfrac{P}{\frac{\pi}{4}d_c^2}$) | Stress area $A_s$ (or core area) |
| Direct shear | $\tau = \dfrac{P_s}{A}$ | $A = \dfrac{\pi}{4}d^2$ across unthreaded shank, or $\dfrac{\pi}{4}d_c^2$ if threads cross the shear plane |
| Combined maximum shear | $\tau_{\max} = \dfrac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2}$ | Principal stress relation ([[Introduction to Machine Design]]) |
| Combined maximum tensile | $\sigma_{t(\max)} = \dfrac{\sigma_t}{2} + \dfrac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2}$ | Principal stress relation ([[Introduction to Machine Design]]) |

*(Mallare L05, slide 18; Khurmi Ch. 11, p. 392)*

![[14.5-26-bolted-joint-in-tension.webp|400]]
*Bolted joint loaded in tension: the external force pulls the plates apart along the bolt axis. Mallare L05, slide 18.*

![[14.5-27-bolt-in-shear-test.webp|480]]
*Bolt loaded in shear between two plates. Mallare L05, slide 18.*

### 5.4 Worked examples on bolt sizing and tightening

**Standard sizing procedure** *(Mallare L05, slide 32)*: compute the required stress area $A_s = P/\sigma_t$ (or required core diameter $d_c = \sqrt{4P/(\pi\sigma_t)}$), look up Table 5.1, and select the next standard size up.

> [!example] Worked Example 1. Safe load of an M30 bolt (Mallare Problem 1 / Khurmi Example 11.1)
> Determine the safe tensile load for an M30 bolt, assuming a safe tensile stress of $42\ \text{MPa}$. *(Mallare L05, slides 22 and 23; Khurmi Ch. 11, pp. 390-391)*
>
> **Basis.** Bolt is not initially stressed; M30 coarse series from Table 5.1.
>
> **1. Stress area**
>
> $A_s = 561\ \text{mm}^2$
>
> **2. Safe tensile load**
>
> $P = \sigma_t\,A_s = (42\ \text{N/mm}^2)(561\ \text{mm}^2) = 23\,562\ \text{N}$
>
> > [!success] Answer
> > $P = 23.56\ \text{kN}$

![[14.5-30-tap-bolt.webp|300]]
*Tap bolt, as in Worked Example 2. Mallare L05, slide 24.*

> [!example] Worked Example 2. Stress from initial tightening (Mallare Problem 2 / Khurmi Example 11.2)
> Two machine parts are fastened tightly together by a $24\ \text{mm}$ tap bolt. Neglecting the load tending to separate the parts, find the stress set up in the bolt by initial tightening. *(Mallare L05, slides 24 and 25; Khurmi Ch. 11, p. 391)*
>
> **Basis.** Fluid-tight joint, so $P_i = 2840\,d$ applies; M24 coarse series from Table 5.1.
>
> **1. Initial tension**
>
> $P_i = 2840\,d = 2840(24\ \text{mm}) = 68\,160\ \text{N}$
>
> **2. Stress area (M24 coarse)**
>
> $A_s = 353\ \text{mm}^2$
>
> **3. Initial tensile stress**
>
> $\sigma_t = \dfrac{P_i}{A_s} = \dfrac{68\,160\ \text{N}}{353\ \text{mm}^2} = 193.1\ \text{MPa}$[^ex2-core]
>
> > [!success] Answer
> > $\sigma_t = 193.1\ \text{MPa}$ (using stress area $A_s$; $210.2\ \text{MPa}$ if using core area $\frac{\pi}{4}d_c^2$)

![[14.5-31-eye-bolt-proportions.webp|370]]
*Eye bolt proportions in terms of nominal diameter $d$, for Worked Example 3. Mallare L05, slide 26.*

> [!example] Worked Example 3. Eye bolt for lifting (Mallare Problem 3 / Khurmi Example 11.3)
> An eye bolt is to lift a load of $60\ \text{kN}$. Find the nominal diameter of the bolt if the tensile stress is not to exceed $100\ \text{MPa}$. Assume coarse threads. *(Mallare L05, slides 26 and 27; Khurmi Ch. 11, p. 392)*
>
> **Basis.** $P = 60\,000\ \text{N}$; coarse metric series (Table 5.1).
>
> **1. Required stress area**
>
> $A_s = \dfrac{P}{\sigma_t} = \dfrac{60\,000\ \text{N}}{100\ \text{N/mm}^2} = 600\ \text{mm}^2$
>
> **2. Standard bolt selection (Table 5.1)**
>
> M30: $A_s = 561\ \text{mm}^2 < 600\ \text{mm}^2$ (insufficient).
>
> M33: $A_s = 694\ \text{mm}^2 > 600\ \text{mm}^2$ (adequate; core-diameter check $d_c = \sqrt{4(60\,000)/(\pi \times 100)} = 27.64\ \text{mm} < 28.706\ \text{mm}$ also selects M33).
>
> > [!success] Answer
> > **M33**

![[14.5-32-flange-coupling-four-bolts.webp|380]]
*Flange coupling with four bolts on the bolt circle, for Worked Example 4. Mallare L05, slide 28.*

> [!example] Worked Example 4. Flange coupling bolts in shear (Mallare Problem 4 / Khurmi Example 11.4)
> Two shafts are connected by a flange coupling transmitting a torque of $25\ \text{N}\cdot\text{m}$. The flanges are fastened by four bolts of the same material at a radius of $30\ \text{mm}$. Find the size of the bolts if the allowable shear stress is $30\ \text{MPa}$. *(Mallare L05, slides 28 and 29; Khurmi Ch. 11, p. 393)*
>
> **Basis.** $T = 25\,000\ \text{N}\cdot\text{mm}$, $n = 4$, $R = 30\ \text{mm}$, $\tau = 30\ \text{MPa}$; shear carried equally by all four bolts.
>
> **1. Shear force on each bolt**
>
> $T = F \times R \times n$
>
> $25\,000\ \text{N}\cdot\text{mm} = F(30\ \text{mm})(4) = 120\,F$
>
> $F = \dfrac{25\,000}{120} = 208.33\ \text{N}$
>
> **2. Required diameter**
>
> $\tau = \dfrac{F}{\tfrac{\pi}{4}d^2} \implies \dfrac{\pi}{4}d^2 = \dfrac{208.33\ \text{N}}{30\ \text{N/mm}^2} = 6.944\ \text{mm}^2$
>
> $d = \sqrt{\dfrac{4(6.944\ \text{mm}^2)}{\pi}} = 2.97\ \text{mm}$
>
> From Table 5.1 (coarse series), M4 has $d_c = 3.141\ \text{mm} > 2.97\ \text{mm}$.
>
> > [!success] Answer
> > $d = 2.97\ \text{mm}$; select **M4**.

![[14.5-33-lever-safety-valve.webp|440]]
*Lever-loaded safety valve: lever, fulcrum, valve, and weight, for Worked Example 5. Mallare L05, slide 30.*

> [!example] Worked Example 5. Fulcrum of a lever safety valve (Mallare Problem 5 / Khurmi Example 11.5)
> A lever-loaded safety valve has a diameter of $100\ \text{mm}$ and a blow-off pressure of $1.6\ \text{N/mm}^2$. The fulcrum of the lever is screwed into the cast-iron body of the cover. Find the diameter of the threaded part of the fulcrum if the permissible tensile stress is $50\ \text{MPa}$ and the leverage ratio is $8$. *(Mallare L05, slides 30 and 31; Khurmi Ch. 11, pp. 393-394)*
>
> **Basis.** The lever pivots at the fulcrum at one end, the valve pushes upward near the fulcrum, and the weight hangs at the far end. The lever-arm ratio is the weight arm divided by the valve arm ($= 8$). By moment equilibrium about the fulcrum, the weight is $1/8$ of the valve force, and vertical equilibrium gives the downward fulcrum pull as $P = F - W$.
>
> **1. Upward force on the valve**
>
> $A = \dfrac{\pi}{4}(100\ \text{mm})^2 = 7854\ \text{mm}^2$
>
> $F = p\,A = (1.6\ \text{N/mm}^2)(7854\ \text{mm}^2) = 12\,566\ \text{N}$
>
> **2. Weight on the lever**
>
> $W = \dfrac{F}{8} = \dfrac{12\,566\ \text{N}}{8} = 1571\ \text{N}$
>
> **3. Tensile load on the fulcrum**
>
> $P = F - W = 12\,566 - 1571 = 10\,996\ \text{N}$
>
> **4. Required stress area and bolt selection**
>
> $A_s = \dfrac{P}{\sigma_t} = \dfrac{10\,996\ \text{N}}{50\ \text{N/mm}^2} = 219.9\ \text{mm}^2$
>
> From Table 5.1 (coarse series), M18 has $192\ \text{mm}^2$ (too small) and **M20** has $245\ \text{mm}^2 > 219.9\ \text{mm}^2$ ($d_c = 16.933\ \text{mm} > 16.73\ \text{mm}$).
>
> > [!success] Answer
> > **M20** (coarse; Khurmi selects M20 x 1.5 fine). The lecture slide's printed answer is M56, obtained by multiplying the valve force by 8.[^fulcrum]

## 6. Preload, joint stiffness and separation

When you tighten a bolt clamping two steel flanges together, the bolt elongates like a tension spring while the flanges compress like a much stiffer compression spring. When internal pressure or an external pull $P_2$ later tries to pull the flanges apart, the flanges and bolt must move together by the same small elastic displacement $\Delta\delta$ (the parallel-spring compatibility rule from [[Axial Loading]]). That displacement stretches the bolt slightly more (increasing bolt force by $\Delta P_b = k_b \Delta\delta$) while relaxing the squeeze in the flanges (reducing member compression by $\Delta P_m = k_m \Delta\delta$). Because stiff steel flanges unload far faster per millimetre than the slender bolt gains load, **most of the external pull goes into relieving flange compression rather than overloading the bolt**.

> [!info] Preload
> **Preload** ($P_1$ or $F_i$) is the initial axial tension created in a bolt when it is tightened before any external service load acts.
>
> Purpose: it keeps the clamped surfaces sealed against separation and shields the bolt from large cyclic stress swings, preventing fatigue failure.
>
> *(Mallare L05, slide 19)*

![[14.5-28-preload-spring-analogy.webp|440]]
*Spring analogy for preload: while the external load remains below the preload on a rigid frame, the bolt tension stays constant. Mallare L05, slide 19.*

### 6.1 Resultant bolt load, member load, and joint constant

Since $\Delta P_b + \Delta P_m = P_2$ and $\Delta\delta = \Delta P_b / k_b = \Delta P_m / k_m$, solving for the bolt's share gives the **joint constant** $K$ (also written $C$ in Shigley):

> [!info] Joint constant and resultant loads
> $$K = \frac{k_b}{k_b + k_m} = \frac{a}{1 + a} \qquad \left(a = \frac{k_b}{k_m} = \frac{\text{elasticity of members}}{\text{elasticity of bolt}}\right)$$
>
> **Resultant tensile load on the bolt:**
> $$P = P_1 + K\,P_2$$
>
> **Remaining clamping (compressive) force in the members:**
> $$F_m = P_1 - (1 - K)\,P_2$$
>
> where $k_b = \dfrac{A_b E_b}{L}$ is the bolt stiffness, $k_m = \dfrac{A_c E_c}{L}$ is the clamped-member stiffness, $P_1$ (or $F_i$) is the initial preload, and $P_2$ (or $F_e$) is the external separating load per bolt.
>
> *(Mallare L05, slide 20; Khurmi Ch. 11, p. 394; Llovido Sec. F, p. 26)*

![[14.5-29-joint-force-extension-diagrams.webp|380]]
*Force-extension diagrams for hard (stiff) and soft joints, showing how $K$ splits the external load between bolt tension increase and joint clamping relief. Mallare L05, slide 20.*

**Table 6.1. Typical values of joint constant $K$ (Khurmi Table 11.2)**

| Type of joint | Joint constant $K = \dfrac{a}{1 + a}$ | Mechanical effect on bolt |
|---|---|---|
| **Metal-to-metal joint with through bolts** | $0.00$ to $0.10$ | Bolt takes under 10% of $P_2$; best for fatigue life |
| **Hard copper gasket with long through bolts** | $0.25$ to $0.50$ | Moderate load transfer |
| **Soft copper gasket with long through bolts** | $0.50$ to $0.75$ | Bolt carries half to three-quarters of $P_2$ |
| **Soft packing with through bolts** | $0.75$ to $1.00$ | Gasket yields easily; bolt carries nearly all of $P_2$ |
| **Soft packing with studs** | $1.00$ | $P = P_1 + P_2$ |

*(Khurmi Ch. 11, Table 11.2, p. 395; Mallare L05, slide 21)*

### 6.2 Joint separation (zero clamping force)

The load-sharing equation $P = P_1 + K P_2$ holds **only while the clamped members remain in contact** ($F_m > 0$). Setting $F_m = 0$ gives the external load $F_o$ at which the joint opens and leaks *(Llovido Sec. F, p. 26)*:

$$F_o = \frac{P_1}{1 - K} = \left(\frac{k_b + k_m}{k_m}\right) P_1$$

Once $P_2 \ge F_o$, the members separate completely and the bolt alone carries the full external load ($P = P_2$).

> [!tip] Quick fact
> - Resultant bolt load is **$P = P_1 + K P_2$** (valid before separation), and remaining clamp force is **$F_m = P_1 - (1 - K)P_2$**.
> - **$K$ near 0** = stiff metal-to-metal joint (good for fatigue); **$K$ near 1** = soft gasket (bolt takes almost the whole external load).
> - Joint separation occurs at **$F_o = \dfrac{P_1}{1 - K} = \dfrac{k_b + k_m}{k_m} P_1$**.

## 7. Cylinder covers, bolts of uniform strength and nut design

### 7.1 Cylinder covers and boiler stays

A steam-engine or pressure-vessel cylinder cover is pushed outward by internal fluid pressure $p$ over the bore area $\frac{\pi}{4}D^2$ and held down by $n$ bolts or studs arranged evenly around a pitch circle of diameter $D_p$. Because a pressure joint must never leak, two conditions govern the design simultaneously: the studs must carry the upward pressure force safely, and they must be spaced closely enough around the gasket that the flange does not bow open between adjacent studs. *(Khurmi Ch. 11, pp. 395-398)*

![[14.5-34-cylinder-cover-and-pitch.webp|480]]
*Cylinder cover fastened with studs, showing cylinder bore $D$, wall thickness $t$, pitch circle diameter $D_p$, and cover-plate bending section. Schematic after Khurmi Ch. 11, Figs. 11.24 to 11.26, pp. 396-397.*

**Design equations for cylinder covers** *(Khurmi Ch. 11, pp. 395-398)*:

| Step | Governing relation | Practical rule |
|---|---|---|
| Total pressure force | $P = \dfrac{\pi}{4}D^2\,p$ | External separating force on all $n$ studs |
| Bolt/stud count and size | $P = n\left(\dfrac{\pi}{4}d_c^2\right)\sigma_{tb}$ | Never use bolts smaller than **M16**; round $n$ up to the **next even integer** |
| Pitch circle & cover OD | $D_p = D + 2t + 3d_1$; $D_o = D_p + 3d_1$ | $t$ = cylinder wall thickness, $d_1$ = bolt-hole diameter ($\approx d + 1\text{ to }2\ \text{mm}$) |
| Leak-proof circumferential pitch | $p_c = \dfrac{\pi D_p}{n}$ | Must lie between **$20\sqrt{d_1}$** and **$30\sqrt{d_1}$** ($d_1$ in mm) |
| Cover plate bending thickness $t_1$ | $M = 0.053\,P\,D_p$; $Z = \dfrac{1}{6}(D_o - 2d_1)t_1^2$; $\sigma_t = \dfrac{M}{Z}$ | Offset between bolt-ring centroid ($0.318 D_p$) and pressure centroid ($0.212 D_p$) bends the semi-cover |
| Cylinder flange thickness $t_2$ | $M = \dfrac{P}{n}\,e$, $e = \dfrac{D_p}{2} - \left(\dfrac{d_1}{2} + t\right)$; $w = \dfrac{2\pi(D/2 + t)}{n}$; $Z = \dfrac{1}{6}w t_2^2$ | Cantilever bending per bolt sector |

**Boiler stays.** Flat boiler end plates are tied together by threaded **direct stays** (bar stays or screwed stays) spaced on a pitch $x$ horizontally and vertically. Each stay supports a plate area $A = x^2$ against steam pressure $p$, so $P = p\,x^2 = \frac{\pi}{4}d_c^2\sigma_t$. *(Khurmi Ch. 11, pp. 402-403)*

> [!example] Worked Example 6. Steam-engine cylinder cover studs (Khurmi Example 11.6)
> A steam-engine cylinder has an effective diameter of $350\ \text{mm}$ and a maximum steam pressure of $1.25\ \text{N/mm}^2$. Calculate the number and size of studs required to fix the cylinder cover if the permissible tensile stress in the studs is $33\ \text{MPa}$. *(Khurmi Ch. 11, pp. 398-399)*
>
> **Basis.** $D = 350\ \text{mm}$, $p = 1.25\ \text{N/mm}^2$, $\sigma_{tb} = 33\ \text{MPa}$; assume wall thickness $t = 10\ \text{mm}$ and trial stud M24 ($d_c = 20.320\ \text{mm}$, hole $d_1 = 25\ \text{mm}$).
>
> **1. Upward steam force**
>
> $P = \dfrac{\pi}{4}(350\ \text{mm})^2(1.25\ \text{N/mm}^2) = 120\,264\ \text{N}$
>
> **2. Number of M24 studs**
>
> Capacity per stud: $P_s = \dfrac{\pi}{4}(20.320\ \text{mm})^2(33\ \text{N/mm}^2) = (324.29\ \text{mm}^2)(33\ \text{N/mm}^2) = 10\,702\ \text{N}$
>
> $n = \dfrac{120\,264\ \text{N}}{10\,702\ \text{N}} = 11.24 \implies$ adopt next even integer **$n = 12$**
>
> **3. Pitch circle diameter and leak-proof pitch check**
>
> $D_p = D + 2t + 3d_1 = 350 + 2(10) + 3(25) = 445\ \text{mm}$
>
> $p_c = \dfrac{\pi D_p}{n} = \dfrac{\pi(445\ \text{mm})}{12} = 116.5\ \text{mm}$
>
> Allowable range: $20\sqrt{25} = 100\ \text{mm}$ to $30\sqrt{25} = 150\ \text{mm}$. Since $100 \le 116.5 \le 150\ \text{mm}$, the spacing is leak-proof.
>
> > [!success] Answer
> > **12 studs of size M24** (spaced at $360^\circ / 12 = 30^\circ$ around $D_p = 445\ \text{mm}$).

> [!example] Worked Example 7. Preloaded cylinder head bolts with soft copper gasket (Khurmi Example 11.8)
> A steam-engine cylinder of effective diameter $300\ \text{mm}$ carries a steam pressure of $0.7\ \text{N/mm}^2$. Its cylinder head is held by $12$ bolts with a soft copper gasket ($K = 0.50$). Find the bolt size if the tensile stress must not exceed $100\ \text{MPa}$. *(Khurmi Ch. 11, p. 401)*
>
> **Basis.** Fluid-tight joint so $P_1 = 2840\,d$; $K = 0.50$ (Table 6.1); use $d_c = 0.84\,d$ to form a quadratic in $d$.
>
> **1. External steam load per bolt**
>
> $F_{\text{total}} = \dfrac{\pi}{4}(300\ \text{mm})^2(0.7\ \text{N/mm}^2) = 49\,480\ \text{N}$
>
> $P_2 = \dfrac{49\,480\ \text{N}}{12} = 4123\ \text{N}$
>
> **2. Resultant axial load per bolt**
>
> $P = P_1 + K\,P_2 = 2840\,d + 0.50(4123) = 2840\,d + 2062\ \text{N}$
>
> **3. Solve for nominal diameter $d$**
>
> $\dfrac{\pi}{4}(0.84\,d)^2(100\ \text{N/mm}^2) = 2840\,d + 2062$
>
> $55.42\,d^2 - 2840\,d - 2062 = 0 \implies d^2 - 51.25\,d - 37.21 = 0$
>
> $d = \dfrac{51.25 + \sqrt{51.25^2 + 4(37.21)}}{2} = \dfrac{51.25 + 52.68}{2} = 51.96\ \text{mm}$
>
> > [!success] Answer
> > Select **M52** ($d = 52\ \text{mm}$).

### 7.2 Bolts of uniform strength and nut height

When an axial shock hits an ordinary bolt (such as an internal-combustion engine connecting-rod bolt), elastic strain energy $U = \frac{\sigma^2}{2E}V$ concentrates in the short threaded zone because its smaller core area carries higher stress than the full-diameter shank. That tiny volume of metal absorbs most of the impact energy and fractures. Reducing the unthreaded shank area to match the thread core area makes stress uniform from head to thread, so the entire shank stretches elastically and absorbs far more shock energy (**higher resilience**). Increasing the bolt length also increases resilience. *(Khurmi Ch. 11, p. 404)*

![[14.5-35-bolts-of-uniform-strength.webp|480]]
*Bolts of uniform strength: (a) ordinary bolt, (b) shank turned down to $D_c$, (c) axial hole of diameter $D = \sqrt{D_o^2 - D_c^2}$ drilled through the head into the shank. Schematic after Khurmi Ch. 11, Fig. 11.30, p. 404.*

Two manufacturing methods produce a **bolt of uniform strength** *(Khurmi Ch. 11, p. 404)*:
1. **Turned-down shank:** machine the shank diameter down to $D_c$ (the thread core diameter).
2. **Axially drilled shank:** drill a central hole of diameter $D$ through the head down to the threads so the hollow shank area equals the core area:

$$\frac{\pi}{4}\left(D_o^2 - D^2\right) = \frac{\pi}{4}D_c^2 \implies D = \sqrt{D_o^2 - D_c^2}$$

where $D_o$ is the outer (nominal) diameter and $D_c$ is the core diameter.

**Nut height proportions.** Equating bolt tensile strength to nut thread shear strength shows that a standard mild-steel nut on a mild-steel bolt needs an effective height of **$h = d$** (or $0.8d$ to $d$). When the nut is made of a weaker material, its height must be increased so its threads do not strip first *(Khurmi Ch. 11, p. 405)*:

| Nut material (on steel bolt) | Effective nut height $h$ |
|---|---|
| Mild steel | $1.0\,d$ |
| Gun metal | $1.5\,d$ |
| Cast iron | $2.0\,d$ |
| Aluminium alloys | $2.5\,d$ |

> [!example] Worked Example 8. Axial hole for a bolt of uniform strength (Khurmi Example 11.11)
> Determine the diameter of the axial hole that must be drilled in an M48 coarse bolt to make it a bolt of uniform strength. *(Khurmi Ch. 11, pp. 404-405)*
>
> **Basis.** From Table 5.1 (M48 coarse): $D_o = 48\ \text{mm}$, $D_c = 41.795\ \text{mm}$.
>
> **1. Axial hole diameter**
>
> $D = \sqrt{D_o^2 - D_c^2} = \sqrt{(48\ \text{mm})^2 - (41.795\ \text{mm})^2} = \sqrt{2304 - 1746.82} = \sqrt{557.18} = 23.60\ \text{mm}$[^ex8-round]
>
> > [!success] Answer
> > $D = 23.60\ \text{mm}$

> [!tip] Quick fact
> - Cylinder cover bolts: always **even number $n$**, never smaller than **M16**, and leak-proof pitch $p_c = \pi D_p / n$ must lie between **$20\sqrt{d_1}$** and **$30\sqrt{d_1}$**.
> - **Bolt of uniform strength** absorbs shock by matching shank area to root area: turned shank $= D_c$, or drilled axial hole **$D = \sqrt{D_o^2 - D_c^2}$**.
> - Nut heights on steel bolts: **$1.0d$** (steel), **$1.5d$** (gun metal), **$2.0d$** (cast iron), **$2.5d$** (aluminium).

## 8. Bolted joints under eccentric loading

Wall brackets, crane columns, and cantilevered bearing housings rarely pull straight down the centerline of a bolt group. An offset load $W$ acting at distance $L$ from the mounting edge creates a **direct force** shared equally by all $n$ bolts plus a **tilting or twisting moment** that loads the farthest bolts much harder than the nearest ones. Because the flange is rigid, bolt stretch is proportional to distance $L_i$ from the tilting edge (or $l_i$ from the bolt-group centroid $G$), so the load per bolt due to the moment is $w\,L_i$ where $w$ is the load per unit distance. *(Khurmi Ch. 11, pp. 405-426)*

![[14.5-36-eccentric-bracket-parallel-perp.webp|480]]
*Rectangular bolted bracket under eccentric load: (a) load parallel to bolt axes (direct tension plus tilting tension about edge A-A), (b) load perpendicular to bolt axes (direct shear plus tilting tension about lower edge A-A). Schematic after Khurmi Ch. 11, Figs. 11.31 and 11.34, pp. 405, 409.*

### 8.1 Case 1: Eccentric load parallel to the bolt axes

Each bolt takes direct tension $W_{t1} = W/n$ plus tilting tension $W_{ti} = w\,L_i$ about the tilting edge A-A. Equating the external moment $W L$ to the resisting bolt moments $\sum w L_i^2$ gives *(Khurmi Ch. 11, pp. 405-406)*:

$$w = \frac{W\,L}{\sum L_i^2} \qquad W_{t2} = w\,L_{\max} = \frac{W\,L\,L_{\max}}{\sum L_i^2} \qquad W_t = W_{t1} + W_{t2}$$

For four bolts in two rows (two at $L_1$ and two at $L_2 > L_1$), $\sum L_i^2 = 2(L_1^2 + L_2^2)$ and the top row at $L_2$ governs.

> [!example] Worked Example 9. Eccentric load parallel to bolt axes (Khurmi Example 11.12)
> A rectangular-base bracket fastened by four bolts (two at $L_1 = 80\ \text{mm}$ and two at $L_2 = 250\ \text{mm}$ from the tilting edge) supports a load $W = 30\ \text{kN}$ parallel to the bolt axes at $L = 500\ \text{mm}$ from the tilting edge. Find the bolt size for $\sigma_t = 60\ \text{MPa}$. *(Khurmi Ch. 11, pp. 406-407)*
>
> **Basis.** $n = 4$; coarse metric series (Table 5.1).
>
> **1. Direct tensile load per bolt**
>
> $W_{t1} = \dfrac{30\ \text{kN}}{4} = 7.50\ \text{kN}$
>
> **2. Tilting load on the most heavily loaded bolts (at $L_2 = 250\ \text{mm}$)**
>
> $w = \dfrac{W\,L}{2(L_1^2 + L_2^2)} = \dfrac{(30\ \text{kN})(500\ \text{mm})}{2[(80\ \text{mm})^2 + (250\ \text{mm})^2]} = \dfrac{15\,000}{137\,800} = 0.1089\ \text{kN/mm}$
>
> $W_{t2} = w\,L_2 = (0.1089\ \text{kN/mm})(250\ \text{mm}) = 27.21\ \text{kN}$
>
> **3. Total tensile load and bolt sizing**
>
> $W_t = W_{t1} + W_{t2} = 7.50 + 27.21 = 34.71\ \text{kN} = 34\,713\ \text{N}$
>
> $d_c = \sqrt{\dfrac{4\,W_t}{\pi\,\sigma_t}} = \sqrt{\dfrac{4(34\,713\ \text{N})}{\pi(60\ \text{N/mm}^2)}} = 27.14\ \text{mm}$
>
> From Table 5.1 (coarse), M30 has $d_c = 25.706\ \text{mm}$ (too small) and **M33** has $d_c = 28.706\ \text{mm}$ ($A_s = 694\ \text{mm}^2 > 578.6\ \text{mm}^2$).
>
> > [!success] Answer
> > Select **M33**.

### 8.2 Case 2: Eccentric load perpendicular to the bolt axes

A vertical load $W$ hanging off a wall bracket at distance $L$ from the column face produces **direct shear** $W_s = W/n$ on every bolt and **tilting tension** $W_t = \frac{W L L_{\max}}{\sum L_i^2}$ about the lower edge A-A. The top bolts carry both shear and tension simultaneously, so they are sized using the **equivalent tensile load** (Rankine) or **equivalent shear load** (Tresca) *(Khurmi Ch. 11, p. 409)*:

$$W_{te} = \frac{1}{2}\left(W_t + \sqrt{W_t^2 + 4W_s^2}\right) \qquad W_{se} = \frac{1}{2}\sqrt{W_t^2 + 4W_s^2}$$

> [!example] Worked Example 10. Wall bracket with load perpendicular to bolt axes (Khurmi Example 11.14)
> A crane wall bracket carries a vertical load of $12\ \text{kN}$ at $400\ \text{mm}$ from the column face. Four bolts in two rows secure the bracket at $L_1 = 50\ \text{mm}$ and $L_2 = 375\ \text{mm}$ above the lower tilting edge. Determine the bolt size for permissible tensile stress $\sigma_t = 84\ \text{MPa}$. *(Khurmi Ch. 11, pp. 410-411)*
>
> **Basis.** $W = 12\ \text{kN}$, $n = 4$, $L = 400\ \text{mm}$; size on equivalent tensile load $W_{te}$.
>
> **1. Direct shear per bolt**
>
> $W_s = \dfrac{12\ \text{kN}}{4} = 3.00\ \text{kN}$
>
> **2. Tilting tension on top bolts ($L_2 = 375\ \text{mm}$)**
>
> $W_t = \dfrac{W\,L\,L_2}{2(L_1^2 + L_2^2)} = \dfrac{(12\ \text{kN})(400\ \text{mm})(375\ \text{mm})}{2[(50\ \text{mm})^2 + (375\ \text{mm})^2]} = \dfrac{1\,800\,000}{286\,250} = 6.29\ \text{kN}$
>
> **3. Equivalent tensile load and bolt sizing**
>
> $W_{te} = \dfrac{1}{2}\left[6.29 + \sqrt{6.29^2 + 4(3.00)^2}\right] = \dfrac{1}{2}(6.29 + 8.69) = 7.49\ \text{kN} = 7490\ \text{N}$
>
> $d_c = \sqrt{\dfrac{4(7490\ \text{N})}{\pi(84\ \text{N/mm}^2)}} = 10.66\ \text{mm}$
>
> From Table 5.1 (coarse), M12 has $d_c = 9.858\ \text{mm}$ (too small) and **M14** has $d_c = 11.546\ \text{mm}$ ($A_s = 115\ \text{mm}^2 > 89.2\ \text{mm}^2$).
>
> > [!success] Answer
> > Select **M14**.

### 8.3 Case 3: Circular base (pillar crane or flanged bearing)

For $n$ bolts spaced equally on a bolt circle of radius $r$ inside a circular flange of outer radius $R$, the sum of squared distances from any tangent tilting edge equals $\sum L_i^2 = n(R^2 + \frac{1}{2}r^2) = \frac{n}{2}(2R^2 + r^2)$. Dowel pins normally take the shear so the bolts carry tension only *(Khurmi Ch. 11, pp. 419-420)*:

![[14.5-37-circular-base-pillar-crane.webp|440]]
*Circular base of radius $R$ with $n$ bolts on pitch-circle radius $r$, tilting about tangent edge A under eccentric load $W$ at distance $L = e - R$ from the edge. Schematic after Khurmi Ch. 11, Figs. 11.40 and 11.42, pp. 419, 421.*

- **Rotating load direction** (such as a slewing pillar crane, where the load can swing directly behind a single bolt at distance $R + r$):
  $$W_t = \frac{2\,W\,L\,(R + r)}{n\,(2R^2 + r^2)}$$
- **Fixed load direction** (bolts oriented symmetrically so two top bolts share the peak load at distance $R + r\cos(180^\circ/n)$):
  $$W_t = \frac{2\,W\,L\,\left[R + r\cos\!\left(\dfrac{180^\circ}{n}\right)\right]}{n\,(2R^2 + r^2)}$$

where $L$ is the distance of the load from the **tilting edge** ($L = e - R$ when eccentricity $e$ is measured from the base center).

> [!example] Worked Example 11. Pillar crane circular foundation bolts (Khurmi Example 11.17)
> A pillar crane with a circular base of diameter $2.0\ \text{m}$ is fastened to its foundation by $8$ bolts spaced equally on a $1.6\ \text{m}$ bolt circle. The crane lifts $100\ \text{kN}$ at $5.0\ \text{m}$ from the center of the base. Find the bolt size for an allowable tensile stress of $100\ \text{MPa}$. *(Khurmi Ch. 11, pp. 420-421)*
>
> **Basis.** $R = 1.0\ \text{m}$, $r = 0.8\ \text{m}$, $n = 8$, $W = 100\,000\ \text{N}$, $e = 5.0\ \text{m}$; slewing crane uses the rotating-load formula.
>
> **1. Distance of load from tilting edge**
>
> $L = e - R = 5.0 - 1.0 = 4.0\ \text{m}$
>
> **2. Maximum tensile load on the critical bolt**
>
> $W_t = \dfrac{2\,W\,L\,(R + r)}{n\,(2R^2 + r^2)} = \dfrac{2(100\,000\ \text{N})(4.0\ \text{m})(1.0 + 0.8\ \text{m})}{8\,[2(1.0\ \text{m})^2 + (0.8\ \text{m})^2]} = \dfrac{1\,440\,000}{21.12} = 68\,182\ \text{N}$
>
> **3. Required core diameter and selection**
>
> $d_c = \sqrt{\dfrac{4(68\,182\ \text{N})}{\pi(100\ \text{N/mm}^2)}} = 29.46\ \text{mm}$
>
> From Table 5.1 (coarse), M33 has $d_c = 28.706\ \text{mm}$ (too small) and **M36** has $d_c = 31.093\ \text{mm}$ ($A_s = 817\ \text{mm}^2 > 681.8\ \text{mm}^2$).
>
> > [!success] Answer
> > Select **M36**.

### 8.4 Case 4: Eccentric load in the plane containing the bolts

When the load $W$ acts in the same plane as the bolt pattern at eccentricity $e$ from the bolt-group centroid $G$, every bolt carries a **primary shear** $W_{s1} = W/n$ (parallel to $W$) plus a **secondary (torsional) shear** $W_{s2}$ perpendicular to the radius $l_i$ from $G$ to bolt $i$ *(Khurmi Ch. 11, pp. 424-426)*:

$$W_{s1} = \frac{W}{n} \qquad W_{s2} = \frac{W\,e\,l_i}{\sum l_k^2} \qquad W_R = \sqrt{W_{s1}^2 + W_{s2}^2 + 2\,W_{s1}\,W_{s2}\cos\theta}$$

where $\theta$ is the angle between $W_{s1}$ and $W_{s2}$. The critical bolt is the one farthest from $G$ with the smallest angle $\theta$ (largest $\cos\theta$).

> [!tip] Quick fact
> - For eccentric tilting brackets, **always measure $L$ and $L_i$ from the tilting edge** (not from the bolt centroid), except when computing in-plane torsional shear (Case 4), where $e$ and $l_i$ are measured from the **bolt-group centroid $G$**.
> - On a circular pillar crane base, $L = e - R$ (subtract the flange radius $R$ from the center-to-load reach $e$).

## 9. Self-checks

> [!question]- 1. What is the difference between a bolt, a screw, and a stud, and why are studs preferred on cast-iron cylinder covers?
> > [!success]- Answer
> > A bolt passes through clearance holes in both parts and takes a nut. A screw (tap bolt) passes through one part and threads into a tapped hole in the other with no nut. A stud is headless and threaded at both ends. Studs stay permanently seated in a cast-iron cylinder block so repeated cover removals wear only the replaceable nut rather than stripping the cast-iron threads.

> [!question]- 2. Read the designations `3/4-10 UNC 2B` and `M20 x 1.5-6g`.
> > [!success]- Answer
> > `3/4-10 UNC 2B`: 3/4 in nominal diameter, 10 threads per inch, Unified National Coarse series, class 2 fit, internal thread (B). `M20 x 1.5-6g`: ISO metric 20 mm nominal diameter, 1.5 mm pitch (fine series), tolerance class 6g, external thread (lowercase g).

> [!question]- 3. A double-start thread has a pitch of 3 mm. How far does the nut move in one turn?
> > [!success]- Answer
> > Lead = starts $\times$ pitch = $2 \times 3 = 6\ \text{mm}$.

> [!question]- 4. An M20 bolt is tightened to an initial tension of 40 kN. Find the tightening torque, dry and lubricated.
> > [!success]- Answer
> > Dry: $T = 0.20\,F_i D = 0.20(40\,000)(20) = 160\,000\ \text{N}\cdot\text{mm} = 160\ \text{N}\cdot\text{m}$. Lubricated: $T = 0.15(40\,000)(20) = 120\ \text{N}\cdot\text{m}$. Applying the dry torque to a lubricated bolt overloads it by one-third.

> [!question]- 5. A bolt has a preload of 30 kN. The clamped members are three times as stiff as the bolt. An external load of 20 kN is applied. Find the resultant bolt load, remaining member clamp force, and separation load.
> > [!success]- Answer
> > $K = k_b / (k_b + k_m) = 1 / (1 + 3) = 0.25$. Resultant bolt load $P = 30 + 0.25(20) = 35\ \text{kN}$. Remaining clamp force $F_m = 30 - 0.75(20) = 15\ \text{kN}$. Separation load $F_o = 30 / (1 - 0.25) = 40\ \text{kN}$.

> [!question]- 6. Why is a metal-to-metal joint better than a soft-gasketed joint for a bolt under fluctuating load?
> > [!success]- Answer
> > Stiff metal-to-metal members give $K \le 0.10$, so the bolt feels less than 10% of the external load swing while the members absorb the rest. A soft gasket pushes $K$ toward 1, sending nearly the entire cyclic load into the bolt and causing fatigue failure.

> [!question]- 7. A bolt carries a tensile stress of 80 MPa and a shear stress of 60 MPa at the same section. Find the maximum shear and maximum tensile stresses.
> > [!success]- Answer
> > $\tau_{\max} = \tfrac{1}{2}\sqrt{80^2 + 4(60)^2} = \tfrac{1}{2}(144.22) = 72.1\ \text{MPa}$. $\sigma_{t(\max)} = 80/2 + 72.1 = 112.1\ \text{MPa}$.

> [!question]- 8. Why are bolts smaller than M16 avoided in fluid-tight joints?
> > [!success]- Answer
> > Empirical tightening tension $P_i = 2840\,d$ drops linearly with $d$, whereas stress area $A_s$ drops as $d^2$. The tightening stress $\sigma_i = P_i / A_s \propto 1/d$ rises sharply for small diameters, making small bolts easy to snap with a standard wrench.

> [!question]- 9. How does turning down the shank or drilling an axial hole make a bolt stronger under shock loading?
> > [!success]- Answer
> > Matching the shank cross-sectional area to the thread core area ($D = \sqrt{D_o^2 - D_c^2}$) equalizes tensile stress along the whole length of the bolt, spreading strain energy across the entire shank volume instead of concentrating it at the short thread roots.

> [!question]- 10. In an eccentrically loaded wall bracket with load perpendicular to the bolt axes, why do the top bolts govern?
> > [!success]- Answer
> > Every bolt carries the same direct shear $W_s = W/n$, while the clockwise turning moment about the lower edge produces tilting tension proportional to distance from that edge. The top bolts sit farthest from the lower edge, so they experience the highest tension combined with shear.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Direct tensile bolt sizing or initial tightening stress**
- **Spot it:** "safe tensile load", "eye bolt", "fluid-tight joint", "initial tightening", "find nominal diameter".
- **3-Minute Steps:** 1) For fluid-tight preload, compute $P_i = 2840\,d$ (N, $d$ in mm); for external load, compute $P$. 2) Find required $A_s = P/\sigma_t$ (or $d_c = \sqrt{4P/(\pi\sigma_t)}$). 3) Pick the **next standard size up** from Table 5.1 (or use $d_c = 0.84\,d$ if no table is given).
- **Traps & conventions:** Using nominal area $\frac{\pi}{4}d^2$ instead of $A_s$ or $\frac{\pi}{4}d_c^2$; rounding down to a bolt whose area is slightly smaller than required.
- **Sanity check:** $A_s \approx 0.58\,d^2$ to $0.65\,d^2$ for metric coarse bolts; M24 tightened fluid-tight hits $\sim 193$ to $210\ \text{MPa}$.

**Pattern 2. Preloaded joint load, clamping force, and separation**
- **Spot it:** "preload", "initial tension", "stiffness ratio", "gasket", "resultant load", "joint opens / separates".
- **3-Minute Steps:** 1) Compute $K = k_b / (k_b + k_m)$ (or take $K$ from Table 6.1). 2) Resultant bolt load $P = P_1 + K P_2$. 3) Remaining clamp $F_m = P_1 - (1 - K)P_2$; separation load $F_o = P_1 / (1 - K)$.
- **Traps & conventions:** Adding $P_1 + P_2$ directly (true only when $K = 1$); forgetting to check whether $P_2 > F_o$ (if so, $P = P_2$).
- **Sanity check:** $P$ must lie strictly between $P_1$ and $P_1 + P_2$; $F_o$ is always greater than $P_1$.

**Pattern 3. Flange coupling bolts in shear or combined tension + shear**
- **Spot it:** "flange coupling", "bolts on a bolt circle", "transmitting torque", "combined tensile and shear".
- **3-Minute Steps:** 1) Per-bolt shear force $F = T / (R\,n)$ (watch N$\cdot$m to N$\cdot$mm: multiply by $10^3$). 2) Shear diameter $d = \sqrt{4F/(\pi\tau)}$. 3) If tension also acts, combine with $\tau_{\max} = \frac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2}$ and $\sigma_{t(\max)} = \frac{\sigma_t}{2} + \tau_{\max}$.
- **Traps & conventions:** Confusing bolt circle diameter $D_b$ with radius $R = D_b / 2$; forgetting to multiply by $n$ bolts.
- **Sanity check:** $\sigma_{t(\max)} > \sigma_t$ and $\tau_{\max} > \tau$ always.

**Pattern 4. Cylinder cover studs and leak-proof pitch**
- **Spot it:** "cylinder cover", "steam pressure", "number and size of studs", "circumferential pitch", "leak-proof".
- **3-Minute Steps:** 1) Total pressure force $P = \frac{\pi}{4}D^2 p$. 2) Assume $d \ge 16\ \text{mm}$ (commonly M20 or M24), find $n = P / (\frac{\pi}{4}d_c^2 \sigma_{tb})$, and round up to the **next even integer**. 3) Compute $D_p = D + 2t + 3d_1$ and check $20\sqrt{d_1} \le \frac{\pi D_p}{n} \le 30\sqrt{d_1}$.
- **Traps & conventions:** Leaving $n$ odd; selecting a bolt below M16; forgetting the square root in $20\sqrt{d_1}$ to $30\sqrt{d_1}$.
- **Sanity check:** Typical cylinder covers use 6 to 16 even-numbered studs with $p_c$ around $100$ to $150\ \text{mm}$.

**Pattern 5. Bolt of uniform strength**
- **Spot it:** "uniform strength", "shock loading", "axial hole drilled through head", "resilience".
- **3-Minute Steps:** 1) Read $D_o$ and $D_c$ from Table 5.1 (or $D_c = 0.84\,D_o$). 2) Compute $D = \sqrt{D_o^2 - D_c^2}$.
- **Traps & conventions:** Writing $D = D_o - D_c$ instead of the root of the difference of squares.
- **Sanity check:** Because $D_c \approx 0.85\,D_o$, the drilled hole diameter lands near $0.50\,D_o$ to $0.54\,D_o$.

**Pattern 6. Eccentrically loaded bolted brackets and pillar cranes**
- **Spot it:** "bracket", "eccentric load", "tilting edge", "pillar crane", "circular base", "load in the plane of bolts".
- **3-Minute Steps:** 1) Identify the load direction relative to the bolt axes. 2) **Parallel:** $W_t = W/n + \frac{W L L_2}{\sum L_i^2}$. 3) **Perpendicular:** $W_s = W/n$, $W_t = \frac{W L L_2}{\sum L_i^2}$, then $W_{te} = \frac{1}{2}(W_t + \sqrt{W_t^2 + 4W_s^2})$. 4) **Circular base:** $L = e - R$, $W_t = \frac{2WL(R+r)}{n(2R^2+r^2)}$ (rotating) or replace $r$ with $r\cos(180^\circ/n)$ (fixed). 5) Size $d_c = \sqrt{4 W_{\text{design}}/(\pi\sigma_t)}$.
- **Traps & conventions:** Using center distance $e$ instead of edge distance $L = e - R$ on a circular base; forgetting the factor of 2 in $\sum L_i^2 = 2(L_1^2 + L_2^2)$ when there are two bolts per row.
- **Sanity check:** On a bracket, the tilting tension $W_{t2}$ is normally 2 to 5 times larger than the direct load per bolt.

## Appendix A. Formula sheet

Working units: forces in $\text{N}$, dimensions in $\text{mm}$, stresses in $\text{MPa} = \text{N/mm}^2$, torques in $\text{N}\cdot\text{mm}$ (or $\text{N}\cdot\text{m}$ with $D$ in $\text{m}$).

| Group | Quantity | Formula |
|---|---|---|
| **Geometry** | Lead | $l = \text{starts} \times p$ |
| | Stress area | $A_s = \dfrac{\pi}{4}\left(\dfrac{d_p + d_c}{2}\right)^2$; coarse estimate $d_c \approx 0.84\,d$ |
| | Thread angles | BSW $55^\circ$; BA $47.5^\circ$; ANS / Unified / Metric $60^\circ$; Acme $29^\circ$; Metric trapezoidal $30^\circ$ |
| **Tightening** | Direct tensile stress | $\sigma_t = P/A_s$ (or $P/[\frac{\pi}{4}d_c^2]$) |
| | Initial tension (empirical) | $P_i = 2840\,d$ N (fluid-tight); $1420\,d$ N (ordinary), $d$ in mm |
| | Tightening torque | $T = 0.20\,F_i D$ (dry); $T = 0.15\,F_i D$ (lubricated) |
| | Tightening torsion | $\tau = \dfrac{16\,T}{\pi\,d_c^3}$ |
| | Thread shear (screw / nut) | $\tau_s = \dfrac{P}{\pi d_c b n}$; $\tau_n = \dfrac{P}{\pi d b n}$ |
| | Thread crushing | $\sigma_c = \dfrac{P}{\pi(d^2 - d_c^2)n}$ (as printed; physical annulus uses $\frac{\pi}{4}$) |
| | Misalignment bending | $\sigma_b = \dfrac{x\,E}{2\,l}$ |
| **External & combined** | Combined max shear | $\tau_{\max} = \dfrac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2}$ |
| | Combined max tensile | $\sigma_{t(\max)} = \dfrac{\sigma_t}{2} + \dfrac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2}$ |
| | Coupling bolts in shear | $T = F \times R \times n$; $\tau = \dfrac{F}{\frac{\pi}{4}d^2}$ |
| | Set screw (SI / USCS) | $d = 0.125D + 8\ \text{mm}$, $F = 6.6 d^{2.3}\ \text{N}$; USCS $T = 1250 D d^{2.3}\ \text{in}\cdot\text{lb}$, $P = D n d^{2.3}/50\ \text{hp}$ |
| **Preload** | Joint constant | $K = \dfrac{k_b}{k_b + k_m} = \dfrac{a}{1 + a}$ |
| | Resultant bolt & member loads | $P = P_1 + K P_2$; $F_m = P_1 - (1 - K)P_2$ |
| | Joint separation load | $F_o = \dfrac{P_1}{1 - K} = \left(\dfrac{k_b + k_m}{k_m}\right)P_1$ |
| **Covers & shock** | Cylinder cover studs | $P = \dfrac{\pi}{4}D^2 p = n\dfrac{\pi}{4}d_c^2\sigma_{tb}$; $D_p = D + 2t + 3d_1$; $20\sqrt{d_1} \le \dfrac{\pi D_p}{n} \le 30\sqrt{d_1}$ |
| | Cover plate bending | $M = 0.053\,P\,D_p$; $Z = \dfrac{1}{6}(D_o - 2d_1)t_1^2$ |
| | Bolt of uniform strength | Turned shank $= D_c$; axial hole $D = \sqrt{D_o^2 - D_c^2}$ |
| | Nut height $h$ | Steel $1.0d$; gun metal $1.5d$; cast iron $2.0d$; aluminium $2.5d$ |
| **Eccentric load** | Parallel to bolt axes | $W_{t1} = \dfrac{W}{n}$; $W_{t2} = \dfrac{W L L_{\max}}{\sum L_i^2}$; $W_t = W_{t1} + W_{t2}$ |
| | Perpendicular to bolt axes | $W_s = \dfrac{W}{n}$; $W_t = \dfrac{W L L_{\max}}{\sum L_i^2}$; $W_{te} = \dfrac{1}{2}\left(W_t + \sqrt{W_t^2 + 4W_s^2}\right)$ |
| | Circular base (rotating / fixed) | $W_t = \dfrac{2WL(R+r)}{n(2R^2+r^2)}$; fixed: replace $r$ with $r\cos(180^\circ/n)$; $L = e - R$ |
| | In-plane bolt shear | $W_{s1} = \dfrac{W}{n}$; $W_{s2} = \dfrac{W e l_i}{\sum l_k^2}$; $W_R = \sqrt{W_{s1}^2 + W_{s2}^2 + 2 W_{s1} W_{s2}\cos\theta}$ |

## Appendix B. Board traps

1. **Bolt fails at the core diameter:** Tensile sizing uses stress area $A_s$ (or core area $\frac{\pi}{4}d_c^2$), never the nominal area $\frac{\pi}{4}d^2$.
2. **Stress area vs. core area convention split:** Mallare uses $A_s$ (giving $193.1\ \text{MPa}$ in Example 2), while Khurmi uses $\frac{\pi}{4}d_c^2$ (giving $210\ \text{MPa}$). Check which basis matches the problem's table or answer choices.
3. **Always round up to the next standard bolt size:** A bolt whose area is even $1\ \text{mm}^2$ below the required area is unsafe.
4. **Pitch vs. lead on multi-start threads:** $l = \text{starts} \times p$; they are equal only on single-start threads.
5. **Metric vs. Unified spacing:** Metric (`M10 x 1.5`) gives pitch in mm; Unified (`1/2-13 UNC`) gives threads per inch.
6. **External vs. internal letters:** Unified uses **A** external / **B** internal; Metric uses **lowercase** external / **CAPITAL** internal.
7. **Thread angles:** BSW is $55^\circ$, BA is $47.5^\circ$, ANS/Unified/Metric are $60^\circ$, Acme is $29^\circ$.
8. **Bolt vs. screw vs. stud:** A bolt needs a nut, a screw (tap bolt) threads into a tapped hole with no nut, and a stud has no head.
9. **Positive lock vs. friction lock:** A spring lock washer is a friction device, not a positive locking device; castle nuts, split pins, and stop plates are positive locks.
10. **Washer specification:** Specified by its **hole diameter**, not its outer diameter.
11. **Minimum bolt size for fluid-tight joints:** Never below **M16**, because $P_i = 2840\,d$ overstresses smaller shanks during wrenching.
12. **Tightening torque and lubrication:** Lubricating a bolt drops the torque factor from $0.20$ to $0.15$; applying dry torque to a lubricated bolt overloads preload by one-third.
13. **First thread load share:** In a six-thread nut, the first engaged thread carries **34%** of the load; longer nuts do not equalize it.
14. **Joint constant $K$ direction:** $K$ near $0$ is a stiff metal-to-metal joint (best for fatigue); $K$ near $1$ is a soft gasket. Resultant load is $P_1 + K P_2$ only up to separation $F_o = P_1 / (1 - K)$.
15. **Cylinder cover stud count:** Always round $n$ up to an **even** number and check circumferential pitch against $20\sqrt{d_1}$ to $30\sqrt{d_1}$.
16. **Uniform-strength hole formula:** $D = \sqrt{D_o^2 - D_c^2}$, never $D_o - D_c$.
17. **Circular base tilting lever arm:** Measure $L = e - R$ from the tilting edge of the flange, not $e$ from the base center.
18. **Lever safety valve fulcrum load:** Equilibrium gives $P = F - W = \frac{7}{8}F$ for a lever-arm ratio of 8; multiplying $F$ by 8 is a slide error (see footnote `[^fulcrum]`).

## Appendix C. Source index

### Mallare, Lesson 05 Screws, Fasteners and Thread Mechanics v1.1

| Slide | Content | Pack section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 to 3 | Basic definitions; single/double, right/left-hand threads | 1 |
| 4 | Thread terminology | 1.2 |
| 5 to 6 | Forms of screw threads | 2 |
| 7 to 8 | Types of screw fastenings | 3.1 |
| 9 to 10 | Locking devices | 3.2 |
| 11 to 13 | Thread designation and standards | 4 |
| 14 | Tightening stresses, stress area, tightening torque | 5.1, 5.2 |
| 15 | Load distribution among engaged threads | 5.2 |
| 16 | Thread shear and crushing | 5.2 |
| 17 | Bending from misalignment | 5.2 |
| 18 | Stresses from external forces | 5.3 |
| 19 | Role of preload | 6 |
| 20 to 21 | Resultant bolt load, joint constant $K$, joint stiffness | 6.1 |
| 22 to 23 | Problem 1 (M30 safe load) | 5.4 (Worked Example 1) |
| 24 to 25 | Problem 2 (M24 initial tightening stress) | 5.2, 5.4 (Worked Example 2) |
| 26 to 27 | Problem 3 (Eye bolt lifting 60 kN) | 5.4 (Worked Example 3) |
| 28 to 29 | Problem 4 (Flange coupling bolts in shear) | 5.4 (Worked Example 4) |
| 30 to 31 | Problem 5 (Lever safety valve fulcrum) | 5.4 (Worked Example 5) |
| 32 | Summary | 1, 2, 5.1, 6 |
| 33 | End slide | not used (title) |

### Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Chapter 11

| Printed page | PDF page | Book content | Pack section |
|---|---|---|---|
| 377-379 | 392-394 | Arts. 11.1 to 11.3 Introduction, advantages/disadvantages, terms | 1 |
| 379-382 | 394-397 | Arts. 11.4 to 11.5 Forms of screw threads, location of joints | 2, 3.1 |
| 383-385 | 398-400 | Art. 11.6 Common types of screw fastenings, set-screw formulas | 3.1 |
| 385-386 | 400-401 | Art. 11.7 Locking devices | 3.2 |
| 386-388 | 401-403 | Arts. 11.8 to 11.9 Designation, Table 11.1 (IS 4218) | 4.1, 5.1 |
| 389-394 | 404-409 | Arts. 11.10 to 11.12 Static, initial, external stresses; Examples 11.1 to 11.5 | 5.2 to 5.4 |
| 394-395 | 409-410 | Art. 11.13 Combined forces, Table 11.2 values of $K$ | 6.1 |
| 395-402 | 410-417 | Art. 11.14 Cylinder covers; Examples 11.6, 11.8 | 7.1 (Worked Examples 6, 7) |
| 402-405 | 417-420 | Arts. 11.15 to 11.17 Boiler stays, bolts of uniform strength (Ex. 11.11), nut height | 7.1, 7.2 (Worked Example 8) |
| 405-419 | 420-434 | Arts. 11.18 to 11.20 Eccentric load parallel & perpendicular; Examples 11.12, 11.14 | 8.1, 8.2 (Worked Examples 9, 10) |
| 419-426 | 434-441 | Arts. 11.21 to 11.22 Circular base (Ex. 11.17) and in-plane bolt shear | 8.3, 8.4 (Worked Example 11) |
| 429-430 | 444-445 | Objective Type Questions (1 to 15) | Quick facts and Appendix B |

### Llovido, Machine Design Reviewer (Lecture, Rev. 0), Section F

| PDF page | Content | Pack section |
|---|---|---|
| 22-24 | Thread definitions, thread forms, ISO basic/design profiles | 1.2, 2.1 |
| 25 | Common and specialty bolts, locking devices, USCS design stress | 3.1, 3.2, 5.2 |
| 26 | Tightening stress ($\sigma_p$, $\sigma_y$), elastic joint equations, separation load $F_o$ | 5.2, 6.1, 6.2 |
| 27 | Machinery's Handbook packed-joint working strength, USCS set-screw power/torque | 3.1, 5.2 |

### Figure manifest (`.webp` assets)

All figures are embedded in `.webp` format. Thirty-three figures already exist as `.png` crops in `Machine Design 1/Images/` for direct WebP conversion; four new schematics from Khurmi Ch. 11 are specified below for cropping/generation from `MACHINE DESIGN BOOK.pdf`.

| `.webp` filename | Section | Source PDF & page | Preparation note |
|---|---|---|---|
| `14.5-01-screwed-joint.webp` | 1 | `05_Screws&Fasteners_v1.1.pdf`, slide 3 | Convert existing `14.5-01-screwed-joint.png` to `.webp` |
| `14.5-02-single-and-double-thread.webp` | 1.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 2 | Convert existing `14.5-02-single-and-double-thread.png` to `.webp` |
| `14.5-03-left-and-right-hand-thread.webp` | 1.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 3 | Convert existing `14.5-03-left-and-right-hand-thread.png` to `.webp` |
| `14.5-04-screw-thread-terms.webp` | 1.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 4 | Convert existing `14.5-04-screw-thread-terms.png` to `.webp` |
| `14.5-05-bsw-and-ba-threads.webp` | 2.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 5 | Convert existing `14.5-05-bsw-and-ba-threads.png` to `.webp` |
| `14.5-06-american-and-unified-threads.webp` | 2.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 5 | Convert existing `14.5-06-american-and-unified-threads.png` to `.webp` |
| `14.5-07-square-and-acme-threads.webp` | 2.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 5 | Convert existing `14.5-07-square-and-acme-threads.png` to `.webp` |
| `14.5-08-knuckle-thread.webp` | 2.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 6 | Convert existing `14.5-08-knuckle-thread.png` to `.webp` |
| `14.5-09-buttress-thread.webp` | 2.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 6 | Convert existing `14.5-09-buttress-thread.png` to `.webp` |
| `14.5-10-through-bolt-tap-bolt-stud.webp` | 3.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 7 | Convert existing `14.5-10-through-bolt-tap-bolt-stud.png` to `.webp` |
| `14.5-11-cap-screw-heads.webp` | 3.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 7 | Convert existing `14.5-11-cap-screw-heads.png` to `.webp` |
| `14.5-12-set-screws.webp` | 3.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 8 | Convert existing `14.5-12-set-screws.png` to `.webp` |
| `14.5-13-set-screw-on-collar.webp` | 3.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 8 | Convert existing `14.5-13-set-screw-on-collar.png` to `.webp` |
| `14.5-14-jam-nut-proportions.webp` | 3.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 9 | Convert existing `14.5-14-jam-nut-proportions.png` to `.webp` |
| `14.5-15-jam-nut-section.webp` | 3.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 9 | Convert existing `14.5-15-jam-nut-section.png` to `.webp` |
| `14.5-16-castle-sawn-penn-nuts.webp` | 3.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 10 | Convert existing `14.5-16-castle-sawn-penn-nuts.png` to `.webp` |
| `14.5-17-castle-nut-split-pin.webp` | 3.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 10 | Convert existing `14.5-17-castle-nut-split-pin.png` to `.webp` |
| `14.5-18-unf-and-unc-bolts.webp` | 4.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 11 | Convert existing `14.5-18-unf-and-unc-bolts.png` to `.webp` |
| `14.5-19-unified-thread-designation.webp` | 4.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 12 | Convert existing `14.5-19-unified-thread-designation.png` to `.webp` |
| `14.5-20-metric-thread-designation.webp` | 4.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 13 | Convert existing `14.5-20-metric-thread-designation.png` to `.webp` |
| `14.5-21-bolt-tightening-stresses.webp` | 5.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 14 | Convert existing `14.5-21-bolt-tightening-stresses.png` to `.webp` |
| `14.5-22-thread-shear-section.webp` | 5.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 15 | Convert existing `14.5-22-thread-shear-section.png` to `.webp` |
| `14.5-23-nut-thread-load-distribution.webp` | 5.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 15 | Convert existing `14.5-23-nut-thread-load-distribution.png` to `.webp` |
| `14.5-24-thread-stress-plot.webp` | 5.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 15 | Convert existing `14.5-24-thread-stress-plot.png` to `.webp` |
| `14.5-25-bolt-bending-misalignment.webp` | 5.2 | `05_Screws&Fasteners_v1.1.pdf`, slide 17 | Convert existing `14.5-25-bolt-bending-misalignment.png` to `.webp` |
| `14.5-26-bolted-joint-in-tension.webp` | 5.3 | `05_Screws&Fasteners_v1.1.pdf`, slide 18 | Convert existing `14.5-26-bolted-joint-in-tension.png` to `.webp` |
| `14.5-27-bolt-in-shear-test.webp` | 5.3 | `05_Screws&Fasteners_v1.1.pdf`, slide 18 | Convert existing `14.5-27-bolt-in-shear-test.png` to `.webp` |
| `14.5-28-preload-spring-analogy.webp` | 6 | `05_Screws&Fasteners_v1.1.pdf`, slide 19 | Convert existing `14.5-28-preload-spring-analogy.png` to `.webp` |
| `14.5-29-joint-force-extension-diagrams.webp` | 6.1 | `05_Screws&Fasteners_v1.1.pdf`, slide 20 | Convert existing `14.5-29-joint-force-extension-diagrams.png` to `.webp` |
| `14.5-30-tap-bolt.webp` | 5.4 | `05_Screws&Fasteners_v1.1.pdf`, slide 24 | Convert existing `14.5-30-tap-bolt.png` to `.webp` |
| `14.5-31-eye-bolt-proportions.webp` | 5.4 | `05_Screws&Fasteners_v1.1.pdf`, slide 26 | Convert existing `14.5-31-eye-bolt-proportions.png` to `.webp` |
| `14.5-32-flange-coupling-four-bolts.webp` | 5.4 | `05_Screws&Fasteners_v1.1.pdf`, slide 28 | Convert existing `14.5-32-flange-coupling-four-bolts.png` to `.webp` |
| `14.5-33-lever-safety-valve.webp` | 5.4 | `05_Screws&Fasteners_v1.1.pdf`, slide 30 | Convert existing `14.5-33-lever-safety-valve.png` to `.webp` |
| `14.5-34-cylinder-cover-and-pitch.webp` | 7.1 | `MACHINE DESIGN BOOK.pdf`, PDF pp. 411-412 (printed pp. 396-397) | New crop/schematic from Khurmi Figs. 11.24 to 11.26: cylinder cover stud layout, $D$, $D_p$, $t$, and semi-cover bending |
| `14.5-35-bolts-of-uniform-strength.webp` | 7.2 | `MACHINE DESIGN BOOK.pdf`, PDF p. 419 (printed p. 404) | New crop/schematic from Khurmi Fig. 11.30: ordinary bolt, turned-down shank ($D_c$), and axially drilled shank ($D$) |
| `14.5-36-eccentric-bracket-parallel-perp.webp` | 8 | `MACHINE DESIGN BOOK.pdf`, PDF pp. 420, 424 (printed pp. 405, 409) | New composite crop/schematic from Khurmi Figs. 11.31 and 11.34: rectangular bracket with parallel vs. perpendicular eccentric load and tilting edge A-A |
| `14.5-37-circular-base-pillar-crane.webp` | 8.3 | `MACHINE DESIGN BOOK.pdf`, PDF pp. 434, 436 (printed pp. 419, 421) | New crop/schematic from Khurmi Figs. 11.40 and 11.42: circular base of radius $R$, bolt-circle radius $r$, tilting edge A, and $L = e - R$ |

[^m20]: The M20 value does not appear on the Mallare slides; it comes from IS 4218 (Khurmi Table 11.1, p. 388), where $d_p = 18.376\ \text{mm}$ and $d_c = 16.933\ \text{mm}$ give $A_s = \tfrac{\pi}{4}(17.655)^2 = 245\ \text{mm}^2$.

[^crushing-area]: The formula is reproduced as printed on slide 16 and Khurmi p. 390. The bearing area of one engaged thread is the annulus $\tfrac{\pi}{4}(d^2 - d_c^2)$, so the dimensionally consistent form is $\sigma_c = \dfrac{P}{\tfrac{\pi}{4}(d^2 - d_c^2)\,n}$, four times the printed expression. Where an exam cites the lecture formula, the printed form produces the expected key. *(Mallare L05, slide 16; Khurmi Ch. 11, p. 390)*

[^ex2-core]: Khurmi Example 11.2 (p. 391) divides $P_i = 68\,160\ \text{N}$ by the core area $\frac{\pi}{4}(20.30)^2 = 324\ \text{mm}^2$ (rounding $d_c = 20.32\ \text{mm}$ to $20.30\ \text{mm}$) to obtain $210\ \text{MPa}$, whereas Mallare divides by the tabulated stress area $A_s = 353\ \text{mm}^2$ to obtain $193.1\ \text{MPa}$. Both values are valid under their respective area conventions.

[^fulcrum]: Slide 31 writes "Leverage Ratio = F_fulcrum / F_valve = 8" and takes the fulcrum load as $8 \times 12\,566 = 100\,531\ \text{N}$. That requires an area of $2010.6\ \text{mm}^2$ and selects M56 ($2022\ \text{mm}^2$). In a lever safety valve, the lever-arm ratio relates the weight arm to the valve arm, so $W = F/8$ and equilibrium of the lever gives the fulcrum reaction as $F - W = \tfrac{7}{8}F$. Khurmi and Gupta (Example 11.5, pp. 393-394) obtain M20. If a classroom exam follows the slide directly, the expected answer is M56. *(Mallare L05, slide 31)*

[^ex8-round]: Exact evaluation gives $\sqrt{48^2 - 41.795^2} = \sqrt{557.178} = 23.605\ \text{mm}$. Khurmi Example 11.11 (p. 405) prints $23.64\ \text{mm}$ due to intermediate rounding.
