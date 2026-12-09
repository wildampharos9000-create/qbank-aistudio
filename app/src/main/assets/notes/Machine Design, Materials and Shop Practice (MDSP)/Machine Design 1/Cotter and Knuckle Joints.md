---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Bolts, screws & power screws"
subtopic:
  - Cotter & knuckle joints
concepts:
  - cotter, taper and draw
  - socket and spigot cotter joint
  - sleeve and cotter joint
  - gib and cotter joint
  - piston rod to crosshead and cotter foundation bolt
  - knuckle joint and knuckle pin
  - turnbuckle
  - modes of failure in tension, shear and crushing
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 12 Cotter and Knuckle Joints, pp. 431-469"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
  - joints
semester: 4th Year - 1st Semester
needs:
  - "[[Introduction to Machine Design]]"
  - "[[Transverse Shear]]"
  - "[[Screws and Fasteners]]"
---
# Cotter and Knuckle Joints

> [!abstract] Overview
> - **Section 1** defines the cotter, its self-locking taper, and the three families of cotter joints.
> - **Section 2** designs the socket and spigot cotter joint through its eleven modes of failure, works Example 12.1, and summarizes tapered crosshead and foundation-bolt cotter joints.
> - **Section 3** covers the sleeve and cotter joint and works Example 12.2.
> - **Section 4** develops the gib and cotter joint for a connecting-rod strap end (Example 12.3) and for square rods.
> - **Section 5** designs the knuckle joint through its empirical proportions, eight failure modes, and pin bending (Examples 12.7 and 12.8).
> - **Section 6** designs the turnbuckle from combined tightening stress through full coupler sizing (Example 12.9).
> - **Section 7** tests the mechanisms with eight folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 12 (*Cotter and Knuckle Joints*, pp. 431-469), cited as *(Khurmi Ch. 12, p. n)* with the book's printed page numbers. Example numbers are the book's own.

**How to read this pack.** Every joint in this chapter follows one design method: trace the axial force $P$ from one rod into the connector and out into the second rod, list every surface where a part can tear, shear, or crush, write $P = \text{stress} \times \text{resisting area}$ for each mode, and solve for one dimension at a time. The skill is picturing the exact resisting area before writing the formula. Sections 2 and 5 build that geometry mode by mode.

**Assumed background.** Direct tensile, compressive, shear, and bearing (crushing) stresses, along with single and double shear, come from [[Introduction to Machine Design]]. Shear distribution and bending stress $\sigma_b = M/Z$ come from [[Transverse Shear]] and [[Bending]]. Screw-thread geometry, core diameter $d_c$, and coarse metric thread tables come from [[Screws and Fasteners]]. The related question-bank topic is [[Bolts, screws & power screws]].

## 1. Cotters and cotter joints

Picture two heavy steel rods laid end to end in a reciprocating steam engine, such as the piston rod meeting the crosshead. You cannot weld them together because the piston has to come out during overhauls, and a threaded coupling would loosen under reversing hammer blows. Instead, you slip one rod end inside the other, cut a matching rectangular slot right through both walls, and drive a flat, gently tapered steel wedge across the slot with a hammer. That wedge locks the two rods into a rigid axial line, and a few taps on its narrow end release the joint without damaging either rod.

> [!info] Cotter
> A **cotter** is a **flat wedge-shaped piece of rectangular cross-section whose width tapers** (on one side or both) from one end to the other, so driving it into a slot draws the mating parts tight.
>
> Taper: **1 in 48 to 1 in 24** without a locking device, increased up to **1 in 8** only when a locking device (a taper pin or a set screw at the lower end) is fitted.
>
> Material: **mild steel or wrought iron**.
>
> *(Khurmi Ch. 12, p. 431)*

> [!info] Cotter joint
> A **cotter joint** is a **temporary fastening** that **rigidly connects two coaxial rods or bars** carrying axial tensile or compressive forces.
>
> Uses: piston rod to the crosshead of a reciprocating steam engine, piston rod to a tail or pump rod, strap end of a connecting rod, and foundation bolts.
>
> *(Khurmi Ch. 12, p. 431)*

![[14.9-00-cotter-taper-and-draw.webp|480]]
*Tapered rectangular cotter driven through aligned slots, showing the 1-in-24 self-locking taper and draw clearance, contrasted with a hinged knuckle joint. Schematic after Khurmi Ch. 12, pp. 431-432.*

**Why the taper and material are chosen this way:**
- **Gentle taper (1 in 48 to 1 in 24):** The taper angle stays below the angle of static friction between steel surfaces ($\tan\theta \le \mu$), making the cotter **self-locking** so machine vibration does not shake it out. A steeper taper up to 1 in 8 speeds up take-up for wear, but exceeds the friction angle and will back out unless positively locked by a set screw or taper pin.
- **Mild steel or wrought iron:** Both materials are ductile and tough. Under repeated impact or local contact pressure they yield slightly to seat evenly rather than snapping abruptly, and the inexpensive cotter wears or shears before the costly rods do.

**Three common types of cotter joints** *(Khurmi Ch. 12, p. 432)*:

1. **Socket and spigot cotter joint** (one rod enters the hollow end of the other).
2. **Sleeve and cotter joint** (both rods enter a separate outer muff with two cotters).
3. **Gib and cotter joint** (a hooked gib pairs with the cotter to hold a strap or square rod together).

> [!tip] Quick fact
> - A cotter joint carries **axial tension or compression** rigidly; it cannot transmit a twisting moment (torque).
> - Usual cotter taper: **1 in 48 to 1 in 24** (up to **1 in 8** only with a locking device).
> - Piston rod to crosshead uses a **cotter joint**; valve rod to eccentric rod uses a **knuckle joint** *(Khurmi Ch. 12, p. 469)*.

## 2. Socket and spigot cotter joint

In a socket and spigot cotter joint, one rod is forged into a hollow cylindrical cup called the **socket**, and the enlarged end of the second rod, called the **spigot**, slides snugly inside it. A rectangular slot passes straight through the socket wall, the spigot, and the opposite socket wall. Driving the tapered cotter through this slot pulls the spigot deeper into the socket until the spigot's shoulder collar seats tightly against the socket face. Because reciprocating machine loads reverse every stroke, **tension passes from the spigot through the cotter into the socket collar**, while **compression bypasses the cotter and bears directly through the spigot collar onto the socket end** *(Khurmi Ch. 12, p. 432)*.

![[14.9-01-socket-and-spigot-cotter-joint.webp|560]]
*Socket and spigot cotter joint, showing the 2 to 3 mm draw clearance on opposite slot faces that lets the cotter pull the spigot tight. Khurmi Fig. 12.1, p. 432.*

**Why the 2 to 3 mm clearance (draw) matters:** The slot in the spigot is slightly longer on the inside edge, and the slot in the socket is slightly longer on the outside edge, leaving a **2 to 3 mm gap** on the non-bearing side of each part. Without that clearance, the cotter would jam against the wrong wall of the slot before pulling the spigot collar tight against the socket.

**Symbols.** $P$ axial load; $d$ rod diameter; $d_1$ outside diameter of socket; $d_2$ spigot diameter (inside diameter of socket); $d_3$ outside diameter of spigot collar; $t_1$ thickness of spigot collar; $d_4$ socket collar diameter; $c$ thickness of socket collar; $b$ mean width of cotter; $t$ thickness of cotter; $l$ length of cotter; $a$ distance from the end of the slot to the end of the spigot; $\sigma_t$, $\tau$, $\sigma_c$ permissible tensile, shear, and crushing stresses *(Khurmi Ch. 12, p. 432)*.

### 2.1 Modes of failure

Trace a tensile pull $P$ from left to right through the assembly. First, the solid rod must hold $P$ without tearing (Mode 1). At the slot, the spigot loses a rectangular strip of metal $d_2 t$, creating its weakest tensile section (Mode 2). The spigot pushes against the side of the cotter over a flat bearing rectangle $d_2 t$ (Mode 3). The cotter transfers $P$ out to the socket collar by resisting slicing across two shear planes (Mode 5) while bending like a short beam (Mode 11). On the socket side, the socket must not tear across its slotted ring section (Mode 4), its collar must not crush where the cotter bears on both ears (Mode 6), and the ends of the socket and spigot behind the slot must not shear out as twin plugs (Modes 7 and 8). When the load reverses into compression, the annular face of the spigot collar must not crush against the socket (Mode 9) or shear off the spigot shaft (Mode 10).

![[14.9-01b-socket-spigot-failure-modes.webp|540]]
*Failure sections of a socket and spigot cotter joint: slotted spigot and socket areas, cotter double shear, socket collar crushing, and spigot collar crushing and shear. Khurmi Figs. 12.2 to 12.7, pp. 433-435.*

| # | Failure mode | Resisting area | Design equation | Primary unknown |
|---|---|---|---|---|
| 1 | Rod in tension | $\dfrac{\pi}{4}d^2$ | $P = \dfrac{\pi}{4}d^2\sigma_t$ | $d$ |
| 2 | Spigot in tension across slot | $\dfrac{\pi}{4}d_2^2 - d_2 t$ | $P = \left(\dfrac{\pi}{4}d_2^2 - d_2 t\right)\sigma_t$ | $d_2$ (with $t = d_2/4$) |
| 3 | Rod or cotter in crushing | $d_2 t$ | $P = d_2 t\,\sigma_c$ | check $\sigma_c$ (or re-size $d_2$) |
| 4 | Socket in tension across slot | $\dfrac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t$ | $P = \left[\dfrac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t\right]\sigma_t$ | $d_1$ (quadratic) |
| 5 | Cotter in **double shear** | $2bt$ | $P = 2bt\,\tau$ | $b$ |
| 6 | Socket collar in crushing | $(d_4 - d_2)t$ | $P = (d_4 - d_2)t\,\sigma_c$ | $d_4$ |
| 7 | Socket end in **double shear** | $2(d_4 - d_2)c$ | $P = 2(d_4 - d_2)c\,\tau$ | $c$ |
| 8 | Spigot (rod) end in **double shear** | $2a d_2$ | $P = 2a d_2\,\tau$ | $a$ |
| 9 | Spigot collar in crushing | $\dfrac{\pi}{4}(d_3^2 - d_2^2)$ | $P = \dfrac{\pi}{4}(d_3^2 - d_2^2)\sigma_c$ | $d_3$ |
| 10 | Spigot collar in shear | $\pi d_2 t_1$ | $P = \pi d_2 t_1\,\tau$ | $t_1$ |
| 11 | Cotter in bending | $Z = \dfrac{t b^2}{6}$ | $\sigma_b = \dfrac{M_{\max}}{Z}$ | check $\sigma_b$ |

*(Khurmi Ch. 12, pp. 433-436)*

> [!note] Reading the resisting areas
> Modes 2 and 4 subtract the **slot**: the spigot is a solid circle minus a rectangle $d_2 t$, and the socket is an annulus minus two radial wall strips of total length $(d_1 - d_2)$ and width $t$. Modes 5, 7, and 8 are **double shear** because the piece has to slice on two parallel planes at once, one on each side of the slot. Modes 3 and 6 are **projected bearing areas** (width of contact times cotter thickness $t$).

### 2.2 Bending of the cotter

The direct-stress equations treat the load as uniformly spread, but in service the cotter spans across the spigot and rests on the two ears of the socket collar like a short simply supported beam. Khurmi models the spigot force $P$ as uniformly distributed over the middle span $d_2$, while each socket collar ear reacts with a triangular load $P/2$ rising from zero at the outer collar diameter $d_4$ to a peak at the inner bore $d_2$. Each triangular reaction $P/2$ therefore acts at one-third of the collar overhang, $(d_4 - d_2)/6$, measured outward from the bore edge *(Khurmi Ch. 12, pp. 435-436)*.

![[14.9-02-cotter-bending-load.webp|360]]
*Load distribution on the cotter: uniform load $P$ over spigot diameter $d_2$ and triangular reaction $P/2$ over each socket collar ear. Khurmi Fig. 12.8, p. 435.*

Taking moments about the centreline of the cotter gives the maximum bending moment:

$$M_{\max} = \frac{P}{2}\left(\frac{d_4 - d_2}{6} + \frac{d_2}{2}\right) - \frac{P}{2}\left(\frac{d_2}{4}\right) = \frac{P}{2}\left(\frac{d_4 - d_2}{6} + \frac{d_2}{4}\right)$$

With the rectangular section modulus $Z = \dfrac{t b^2}{6}$ (depth $b$ in the plane of bending, width $t$), the bending stress simplifies cleanly because $\dfrac{d_4 - d_2}{6} + \dfrac{d_2}{4} = \dfrac{2d_4 + d_2}{12}$:

$$\sigma_b = \frac{M_{\max}}{Z} = \frac{P\,(d_4 + 0.5\,d_2)}{2\,t\,b^2}$$

The induced $\sigma_b$ must remain below the allowable bending stress of the cotter *(Khurmi Ch. 12, p. 436)*.

### 2.3 Rules and empirical proportions

- Length of cotter: $l = 4d$.
- Taper without locking device: not more than **1 in 24** (standard proportion **1 in 25**).
- Draw (clearance) of cotter: **2 to 3 mm**.
- When both rod and cotter are steel or wrought iron, Khurmi takes $\tau = 0.8\,\sigma_t$ and $\sigma_c = 2\,\sigma_t$ *(Khurmi Ch. 12, p. 436)*.

| Dimension | All-steel joint, in terms of rod diameter $d$ |
|---|---|
| Socket outside diameter $d_1$ | $1.75\,d$ |
| Spigot diameter $d_2$ | $1.21\,d$ |
| Spigot collar diameter $d_3$ | $1.5\,d$ |
| Socket collar diameter $d_4$ | $2.4\,d$ |
| End distances $a$ and $c$ | $0.75\,d$ |
| Mean cotter width $b$ | $1.3\,d$ |
| Cotter thickness $t$ | $0.31\,d$ (or $d_2/4$) |
| Spigot collar thickness $t_1$ | $0.45\,d$ |
| Length $e$ | $1.2\,d$ |
| Cotter length $l$ | $4\,d$ |
| Taper | 1 in 25 |

*(Khurmi Ch. 12, p. 436)*

> [!tip] Quick fact
> - Cotter thickness is taken as **$t = d_2/4$** (about $0.31\,d$), not $d/4$.
> - A through cotter is always in **double shear**: $P = 2bt\tau$.
> - Always check crushing ($P = d_2 t \sigma_c$) right after sizing $d_2$ in tension; crushing frequently governs.

### 2.4 Worked example

> [!example] Worked Example 1. Socket and spigot cotter joint (Khurmi Example 12.1)
> Design a cotter joint to support a load varying from $30\text{ kN}$ in compression to $30\text{ kN}$ in tension. Material: carbon steel under static load with $\sigma_t = \sigma_{\text{comp}} = 50\text{ MPa}$, $\tau = 35\text{ MPa}$, and $\sigma_c = 90\text{ MPa}$. *(Khurmi Ch. 12, pp. 436-439)*
>
> **Basis.** $P = 30\,000\text{ N}$; $1\text{ MPa} = 1\text{ N/mm}^2$; standard cotter thickness $t = d_2/4$.
>
> **1. Rod diameter (Mode 1: rod in tension)**
>
> $P = \dfrac{\pi}{4}d^2\sigma_t$
>
> $30\,000\text{ N} = \dfrac{\pi}{4}d^2(50\text{ N/mm}^2) = 39.27\,d^2$
>
> $d = \sqrt{30\,000 / 39.27} = 27.64\text{ mm}$; adopt **$d = 28\text{ mm}$**
>
> **2. Spigot diameter and cotter thickness (Mode 2: tension across slot, $t = d_2/4$)**
>
> $P = \left(\dfrac{\pi}{4}d_2^2 - d_2\cdot\dfrac{d_2}{4}\right)\sigma_t$
>
> $30\,000\text{ N} = (0.7854 - 0.25)\,d_2^2(50\text{ N/mm}^2) = 26.77\,d_2^2$
>
> $d_2 = \sqrt{30\,000 / 26.77} = 33.48\text{ mm}$; trial $d_2 = 34\text{ mm}$, $t = 34/4 = 8.5\text{ mm}$
>
> **3. Crushing check on spigot and cotter (Mode 3)**
>
> $\sigma_c = \dfrac{P}{d_2 t} = \dfrac{30\,000\text{ N}}{(34\text{ mm})(8.5\text{ mm})} = 103.8\text{ MPa} > 90\text{ MPa}$ (unsafe)
>
> **Re-size $d_2$ from crushing:**
>
> $30\,000\text{ N} = d_2\left(\dfrac{d_2}{4}\right)(90\text{ N/mm}^2) = 22.5\,d_2^2$
>
> $d_2 = \sqrt{30\,000 / 22.5} = 36.51\text{ mm}$; adopt **$d_2 = 40\text{ mm}$** and **$t = 40/4 = 10\text{ mm}$**
>
> **4. Socket outside diameter (Mode 4: socket in tension across slot)**
>
> $30\,000\text{ N} = \left[\dfrac{\pi}{4}(d_1^2 - 40^2) - (d_1 - 40)(10)\right](50\text{ N/mm}^2)$
>
> $600 = 0.7854\,d_1^2 - 1256.6 - 10\,d_1 + 400$
>
> $d_1^2 - 12.73\,d_1 - 1854.6 = 0$
>
> $d_1 = \dfrac{12.73 + \sqrt{12.73^2 + 4(1854.6)}}{2} = 49.90\text{ mm}$; adopt **$d_1 = 50\text{ mm}$**
>
> **5. Mean width of cotter (Mode 5: double shear)**
>
> $30\,000\text{ N} = 2b(10\text{ mm})(35\text{ N/mm}^2) = 700\,b$
>
> $b = 42.86\text{ mm}$; adopt **$b = 43\text{ mm}$**
>
> **6. Socket collar diameter (Mode 6: crushing)**
>
> $30\,000\text{ N} = (d_4 - 40)(10\text{ mm})(90\text{ N/mm}^2) = 900(d_4 - 40)$
>
> $d_4 = 40 + 33.33 = 73.33\text{ mm}$; adopt **$d_4 = 75\text{ mm}$**
>
> **7. Socket collar thickness (Mode 7: double shear)**
>
> $30\,000\text{ N} = 2(75 - 40)\,c\,(35\text{ N/mm}^2) = 2450\,c$
>
> $c = 12.24\text{ mm}$; Khurmi adopts **$c = 12\text{ mm}$**[^ex12-1-c]
>
> **8. End distance of spigot (Mode 8: double shear)**
>
> $30\,000\text{ N} = 2a(40\text{ mm})(35\text{ N/mm}^2) = 2800\,a$
>
> $a = 10.71\text{ mm}$; adopt **$a = 11\text{ mm}$**
>
> **9. Spigot collar diameter (Mode 9: crushing)**
>
> $30\,000\text{ N} = \dfrac{\pi}{4}(d_3^2 - 40^2)(90\text{ N/mm}^2)$
>
> $d_3^2 = \dfrac{4(30\,000)}{\pi(90)} + 1600 = 424.4 + 1600 = 2024.4$
>
> $d_3 = 44.99\text{ mm}$; adopt **$d_3 = 45\text{ mm}$**
>
> **10. Spigot collar thickness (Mode 10: shear)**
>
> $30\,000\text{ N} = \pi(40\text{ mm})\,t_1\,(35\text{ N/mm}^2) = 4398\,t_1$
>
> $t_1 = 6.82\text{ mm}$; adopt **$t_1 = 8\text{ mm}$**
>
> **11. Empirical length $l$ and collar offset $e$**
>
> $l = 4d = 4(28\text{ mm}) = 112\text{ mm}$
>
> $e = 1.2d = 1.2(28\text{ mm}) = 33.6\text{ mm}$; adopt **$e = 34\text{ mm}$**
>
> > [!success] Answer
> > $d = 28\text{ mm}$, $d_2 = 40\text{ mm}$, $t = 10\text{ mm}$, $d_1 = 50\text{ mm}$, $b = 43\text{ mm}$, $d_4 = 75\text{ mm}$, $c = 12\text{ mm}$ (exact $12.2\text{ mm}$), $a = 11\text{ mm}$, $d_3 = 45\text{ mm}$, $t_1 = 8\text{ mm}$, $l = 112\text{ mm}$, $e = 34\text{ mm}$.

Steps 2 and 3 carry the main design lesson: **a spigot sized for tension across the slot can still fail in crushing**, so the crushing check is mandatory. Note also that Khurmi omits the Mode 11 bending check here; evaluating $\sigma_b = 30\,000(75 + 20)/[2(10)(43)^2] = 77.1\text{ MPa}$ shows that bending would exceed $50\text{ MPa}$ if $b$ were not widened.

### 2.5 Special cotter applications

Two specialized cotter joints appear in Khurmi Chapter 12 and in board theory questions:

- **Piston rod to crosshead (tapered spigot):** Instead of a spigot collar, the piston rod end is tapered at **1 in 24 to 1 in 12** (typically **1 in 20**) over a tapered length $L = 2.2\,d_2$ so the taper itself resists the compressive thrust. Cotter thickness is taken as **$t = 0.3\,d_2$**. The parallel rod diameter is $d = d_2 + (L/2)\times\text{taper}$ and the small end is $d_1 = d_2 - (L/2)\times\text{taper}$ *(Khurmi Ch. 12, pp. 450-452)*.
- **Cotter foundation bolt:** Used to anchor heavy machinery to concrete foundations where a standard bolt head cannot be reached. The bolt drops from above, a cotter is driven from the side beneath a cast-iron base plate, and the top nut tightens the assembly. Bolt shank tension ($P = \frac{\pi}{4}d^2\sigma_t$), enlarged slotted end ($P = (\frac{\pi}{4}d_1^2 - d_1 t)\sigma_t$ with $t = d_1/4$), and cotter double shear ($P = 2bt\tau$) match Section 2.1, while cotter crushing against the base plate uses $P = b t\,\sigma_c$ *(Khurmi Ch. 12, pp. 453-455)*.

## 3. Sleeve and cotter joint

When two plain round rods of the same size must be joined without forging a bulky socket on one end, a separate thick cylinder called a **sleeve (or muff)** is slipped over both rod ends and pinned with **two cotters**, one through each rod. Inside the sleeve, a small gap (about 3 mm) separates the facing rod tips. The tapered faces of the two cotters point **toward each other**; driving both cotters in pulls the two rods closer together across that clearance, preloading the joint tight *(Khurmi Ch. 12, p. 439)*.

![[14.9-03-sleeve-and-cotter-joint.webp|560]]
*Sleeve and cotter joint: sleeve length 8d, two cotters with facing tapered edges, and 3 mm clearance between rod ends. Khurmi Fig. 12.9, p. 439.*

| Dimension | Proportion (in terms of rod diameter $d$) |
|---|---|
| Sleeve outside diameter $d_1$ | $2.5\,d$ |
| Enlarged rod end $d_2$ (= sleeve inside diameter) | $1.25\,d$ |
| Sleeve length $L$ | $8\,d$ |
| Cotter thickness $t$ | $d_2/4$ or $0.31\,d$ |
| Cotter width $b$ | $1.25\,d$ |
| Cotter length $l$ | $4\,d$ |
| End distances $a = c$ | $1.25\,d$ |
| Cotter taper | 1 in 24 |

*(Khurmi Ch. 12, p. 439)*

> [!tip] Quick fact
> In a sleeve and cotter joint, the empirical sleeve outside diameter is **$d_1 = 2.5\,d$**, sleeve length is **$L = 8\,d$**, and cotter length is **$l = 4\,d$**. The tapered sides of the two cotters must **face each other** *(Khurmi Ch. 12, pp. 439, 469)*.

**Failure modes.** Every equation mirrors Section 2.1 with the sleeve replacing the socket and no collar modes *(Khurmi Ch. 12, pp. 440-442)*:
1. Solid rod in tension: $P = \frac{\pi}{4}d^2\sigma_t$
2. Rod in tension across slot: $P = (\frac{\pi}{4}d_2^2 - d_2 t)\sigma_t$
3. Rod or cotter in crushing: $P = d_2 t\,\sigma_c$
4. Sleeve in tension across slot: $P = [\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t]\sigma_t$
5. Cotter in double shear: $P = 2bt\,\tau$
6. Rod end in double shear: $P = 2a d_2\,\tau$
7. Sleeve end in double shear: $P = 2(d_1 - d_2)c\,\tau$

> [!example] Worked Example 2. Sleeve and cotter joint (Khurmi Example 12.2)
> Design a sleeve and cotter joint to resist a tensile load of $60\text{ kN}$. All parts share one material with $\sigma_t = 60\text{ MPa}$, $\tau = 70\text{ MPa}$, and $\sigma_c = 125\text{ MPa}$. *(Khurmi Ch. 12, pp. 442-443)*
>
> **Basis.** $P = 60\,000\text{ N}$; $t = d_2/4$.
>
> **1. Rod diameter**
>
> $60\,000\text{ N} = \dfrac{\pi}{4}d^2(60\text{ N/mm}^2) = 47.12\,d^2$
>
> $d = \sqrt{60\,000 / 47.12} = 35.68\text{ mm}$; adopt **$d = 36\text{ mm}$**
>
> **2. Enlarged rod end and cotter thickness ($t = d_2/4$)**
>
> $60\,000\text{ N} = \left(\dfrac{\pi}{4} - \dfrac{1}{4}\right)d_2^2(60\text{ N/mm}^2) = 32.12\,d_2^2$
>
> $d_2 = \sqrt{60\,000 / 32.12} = 43.22\text{ mm}$; adopt **$d_2 = 44\text{ mm}$**, **$t = 44/4 = 11\text{ mm}$**
>
> **Crushing check:**
>
> $\sigma_c = \dfrac{60\,000\text{ N}}{(44\text{ mm})(11\text{ mm})} = 124.0\text{ MPa} < 125\text{ MPa}$ (safe)
>
> **3. Sleeve outside diameter**
>
> $\dfrac{60\,000\text{ N}}{60\text{ N/mm}^2} = 0.7854(d_1^2 - 44^2) - 11(d_1 - 44)$
>
> $1000 = 0.7854\,d_1^2 - 1520.5 - 11\,d_1 + 484$
>
> $d_1^2 - 14.01\,d_1 - 2593 = 0$
>
> $d_1 = \dfrac{14.01 + \sqrt{14.01^2 + 4(2593)}}{2} = 58.40\text{ mm}$; adopt **$d_1 = 60\text{ mm}$**
>
> **4. Cotter width (double shear)**
>
> $b = \dfrac{60\,000\text{ N}}{2(11\text{ mm})(70\text{ N/mm}^2)} = 38.96\text{ mm}$; adopt **$b = 40\text{ mm}$**
>
> **5. Rod end distance $a$ (double shear)**
>
> $a = \dfrac{60\,000\text{ N}}{2(44\text{ mm})(70\text{ N/mm}^2)} = 9.74\text{ mm}$; adopt **$a = 10\text{ mm}$**
>
> **6. Sleeve end distance $c$ (double shear)**
>
> $c = \dfrac{60\,000\text{ N}}{2(60 - 44\text{ mm})(70\text{ N/mm}^2)} = 26.79\text{ mm}$; adopt **$c = 28\text{ mm}$**
>
> > [!success] Answer
> > $d = 36\text{ mm}$, $d_2 = 44\text{ mm}$, $t = 11\text{ mm}$, $d_1 = 60\text{ mm}$, $b = 40\text{ mm}$, $a = 10\text{ mm}$, $c = 28\text{ mm}$.

## 4. Gib and cotter joints

At the big end (strap end) of a traditional steam-engine connecting rod, a U-shaped steel **strap** wraps around the split bearing brasses and overlaps the flat end of the rod. If you drive a tapered cotter alone through the strap and rod, friction between the moving cotter and the inside walls of the strap slot drags the two free legs of the U-strap outward, springing the strap open and loosening the bearing. Pairing the cotter with a hooked steel piece called a **gib** solves three problems at once: the hooked ends of the gib clamp the two strap legs together so they cannot spread, the flat sliding interface gives the cotter a larger bearing surface that resists slackening, and the matching taper on the gib allows **parallel-sided rectangular slots** to be machined in the rod and strap *(Khurmi Ch. 12, p. 444)*.

> [!info] Gib
> A **gib** is a piece of mild steel of **the same thickness and taper as the cotter**, with hooked heads at both ends, placed beside the cotter in a strap-end or square-rod joint.
>
> *(Khurmi Ch. 12, p. 444)*

![[14.9-04-gib-and-cotter-variants.webp|520]]
*(a) Cotter alone spreads the strap legs outward; (b) single gib with one-sided tapered cotter; (c) double gib with both-sides tapered cotter. Khurmi Fig. 12.11, p. 444.*

**Arrangement rules** *(Khurmi Ch. 12, pp. 444, 448)*:
- **One gib:** the cotter tapers on **one side**, the gib always sits on the **outside** (bearing against the strap), and the total width $B$ splits as **gib width $b_1 = 0.55\,B$** and **cotter width $b = 0.45\,B$**.
- **Two gibs:** the cotter tapers on **both sides**, and the total width $B$ splits as **each gib $= 0.3\,B$** and **cotter $= 0.4\,B$**.
- A small set screw through the rod, jammed against the cotter, is sometimes added to prevent loosening under vibration.

> [!tip] Quick fact
> - Gib thickness is always **equal to cotter thickness** ($t$).
> - One gib: gib width **$b_1 = 0.55\,B$**, cotter width **$b = 0.45\,B$**, gib on the **outside**.
> - Two gibs: each gib **$0.3\,B$**, cotter **$0.4\,B$** *(Khurmi Ch. 12, pp. 446, 448, 469)*.

### 4.1 Strap end of a connecting rod

![[14.9-05-gib-cotter-strap-end.webp|520]]
*Gib and cotter joint for the strap end of a connecting rod, showing strap thicknesses $t_1$, $t_3$, $t_4$ and gib-cotter width $B$. Khurmi Fig. 12.12, p. 444.*

**Proportions and equations** *(Khurmi Ch. 12, pp. 445-446)*:
- Strap width $B_1 = d$ (diameter of the adjacent round part of the connecting rod).
- Cotter thickness $t = B_1/4$; gib thickness, gib head height $t_2$, and gib head length $l_3$ all equal $t$.
- **Strap in tension at thinnest section** (two strap legs, no oil hole): $P = 2 B_1 t_1 \sigma_t$ gives $t_1$.
- **Strap thickness at the cotter slot ($t_3$):** increased so the net section across the slot equals the unslotted strap area: $2 t_3 (B_1 - t) = 2 t_1 B_1$.
- **Gib and cotter in double shear:** $P = 2 B t\,\tau$ gives the combined width $B$.
- Crown thickness $t_4 = 1.15\,t_1$ to $1.5\,t_1$; end lengths $l_1 = 2\,t_1$ and $l_2 = 2.5\,t_1$.

> [!example] Worked Example 3. Gib and cotter joint for a connecting-rod strap end (Khurmi Example 12.3)
> The big end of a connecting rod carries a maximum load of $50\text{ kN}$. The circular rod adjacent to the strap end has diameter $d = 75\text{ mm}$. Design the joint for $\sigma_t = 25\text{ MPa}$ in the strap and $\tau = 20\text{ MPa}$ in the gib and cotter. *(Khurmi Ch. 12, pp. 446-447)*
>
> **Basis.** $P = 50\,000\text{ N}$; single gib ($b_1 = 0.55\,B$, $b = 0.45\,B$); no oil hole in the strap.
>
> **1. Strap width and cotter/gib thickness**
>
> $B_1 = d = 75\text{ mm}$
>
> $t = \dfrac{B_1}{4} = \dfrac{75\text{ mm}}{4} = 18.75\text{ mm}$; adopt **$t = 20\text{ mm}$** (also gib thickness, $t_2$, and $l_3$)
>
> **2. Strap thickness at thinnest part $t_1$ (tension)**
>
> $P = 2 B_1 t_1 \sigma_t$
>
> $50\,000\text{ N} = 2(75\text{ mm})\,t_1\,(25\text{ N/mm}^2) = 3750\,t_1$
>
> $t_1 = 13.33\text{ mm}$; adopt **$t_1 = 15\text{ mm}$**
>
> **3. Strap thickness at the cotter slot $t_3$ (equal net area)**
>
> $2 t_3 (B_1 - t) = 2 t_1 B_1$
>
> $t_3 (75 - 20\text{ mm}) = (15\text{ mm})(75\text{ mm})$
>
> $t_3 = \dfrac{1125}{55} = 20.45\text{ mm}$; adopt **$t_3 = 21\text{ mm}$**
>
> **4. Total width of gib and cotter $B$ (double shear)**
>
> $P = 2 B t\,\tau$
>
> $50\,000\text{ N} = 2 B (20\text{ mm})(20\text{ N/mm}^2) = 800\,B$
>
> $B = 62.5\text{ mm}$; adopt **$B = 65\text{ mm}$**
>
> $b_1 = 0.55(65\text{ mm}) = 35.75\text{ mm}$; adopt **$b_1 = 36\text{ mm}$** (gib width)
>
> $b = 0.45(65\text{ mm}) = 29.25\text{ mm}$; adopt **$b = 30\text{ mm}$** (cotter width)
>
> **5. Remaining strap proportions**
>
> $t_4 = 1.25\,t_1 = 1.25(15\text{ mm}) = 18.75\text{ mm}$; adopt **$t_4 = 20\text{ mm}$**
>
> $l_1 = 2\,t_1 = 30\text{ mm}$; $l_2 = 2.5\,t_1 = 37.5\text{ mm}$, adopt **$l_2 = 40\text{ mm}$**
>
> > [!success] Answer
> > $B_1 = 75\text{ mm}$, $t = t_2 = l_3 = 20\text{ mm}$, $t_1 = 15\text{ mm}$, $t_3 = 21\text{ mm}$, $B = 65\text{ mm}$ ($b_1 = 36\text{ mm}$, $b = 30\text{ mm}$), $t_4 = 20\text{ mm}$, $l_1 = 30\text{ mm}$, $l_2 = 40\text{ mm}$.

### 4.2 Gib and cotter joint for square rods

The same strap-and-gib principle joins two square rods of side $x$: one rod is forged into a U-strap of width $B_1 = x$, the second rod slides inside it, and the gib and cotter pass through both *(Khurmi Ch. 12, pp. 447-449)*.

![[14.9-06-gib-cotter-square-rods.webp|500]]
*Gib and cotter joint for square rods of side $x$. Khurmi Fig. 12.13, p. 447.*

- Square rod in tension: $P = x^2 \sigma_t$; $B_1 = x$; $t = B_1/4$.
- Gib and cotter in double shear: $P = 2 B t\,\tau$.
- Strap in tension at the slot: $P = 2(x - t)t_1 \sigma_t$.
- Strap or gib in crushing: $P = 2 t_1 t\,\sigma_c$.
- Rod end in double shear: $P = 2 l_1 x\,\tau$; strap end in double shear (two legs, two planes each): $P = 4 l_2 t_1\,\tau$; $l_3 = \frac{2}{3}x$; clearance $3\text{ mm}$; cotter length $4x$.

## 5. Knuckle joint

When two tension rods must swing slightly relative to each other in one plane, such as a roof-truss tie rod, a steam-engine valve rod meeting an eccentric rod, or a link in a bicycle chain, a rigid cotter joint would bind and snap. A **knuckle joint** solves this by forging one rod end into a flat rounded ring (the **single eye**) and the other rod end into a twin-pronged **fork (double eye)** that straddles it. A cylindrical **knuckle pin** drops through the aligned holes and is retained by a collar and split pin (or taper pin), while a small stop pin or snug keeps the pin from spinning in the fork. The joint pulls cleanly in tension, and can carry compression only if external guides stop it from buckling sideways at the hinge *(Khurmi Ch. 12, pp. 455-456)*.

> [!info] Knuckle joint
> A **knuckle joint** connects two rods under **tensile** load when small **angular movement** in one plane is required. One rod ends in a **single eye**, the other in a **fork (double eye)**, and a **knuckle pin** joins them.
>
> Uses: tie rods of roof trusses, valve rod to eccentric rod, pump rods, suspension-bridge tension links, crane links, levers, and bicycle chains.
>
> Material: mild steel or wrought iron (all parts typically the same material).
>
> *(Khurmi Ch. 12, pp. 455-456)*

![[14.9-07-knuckle-joint.webp|520]]
*Knuckle joint, two views: single eye (rod end), double eye (fork), knuckle pin with collar and split pin. Khurmi Fig. 12.16, p. 456.*

### 5.1 Empirical proportions

All dimensions are anchored to the solid rod diameter $d$ *(Khurmi Ch. 12, pp. 456-457)*:

| Part | Proportion (in terms of rod diameter $d$) |
|---|---|
| Knuckle pin diameter $d_1$ | $d$ |
| Outer diameter of eye $d_2$ | $2\,d$ |
| Pin head and collar diameter $d_3$ | $1.5\,d$ |
| Thickness of single eye $t$ | $1.25\,d$ |
| Thickness of each fork leg $t_1$ | $0.75\,d$ |
| Thickness of pin head $t_2$ | $0.5\,d$ |

> [!tip] Quick fact
> Knuckle joint standard proportions: **$d_1 = d$**, **$d_2 = 2d$**, **$d_3 = 1.5d$**, **$t = 1.25d$**, **$t_1 = 0.75d$**, **$t_2 = 0.5d$**. Because $d_2 - d_1 = d$, the tension, shear, and crushing areas of the single eye all equal $d\,t$, and those of the fork all equal $2 d\,t_1$.

### 5.2 Modes of failure

The standard analysis assumes no stress concentration and uniform load distribution over each contact face *(Khurmi Ch. 12, p. 457)*. Trace the pull $P$ from the single-eye rod, into the pin, and out through the two fork legs:

| # | Failure mode | Resisting area | Design equation |
|---|---|---|---|
| 1 | Solid rod in tension | $\dfrac{\pi}{4}d^2$ | $P = \dfrac{\pi}{4}d^2\sigma_t$ |
| 2 | Knuckle pin in **double shear** | $2\cdot\dfrac{\pi}{4}d_1^2$ | $P = 2\cdot\dfrac{\pi}{4}d_1^2\,\tau$ |
| 3 | Single eye in tension (tearing) | $(d_2 - d_1)t$ | $P = (d_2 - d_1)t\,\sigma_t$ |
| 4 | Single eye in shear | $(d_2 - d_1)t$ | $P = (d_2 - d_1)t\,\tau$ |
| 5 | Single eye in crushing | $d_1 t$ | $P = d_1 t\,\sigma_c$ |
| 6 | Fork (double eye) in tension | $(d_2 - d_1)(2t_1)$ | $P = (d_2 - d_1)2t_1\,\sigma_t$ |
| 7 | Fork in shear | $(d_2 - d_1)(2t_1)$ | $P = (d_2 - d_1)2t_1\,\tau$ |
| 8 | Fork in crushing | $d_1(2t_1)$ | $P = d_1(2t_1)\,\sigma_c$ |

*(Khurmi Ch. 12, pp. 457-459)*

**Why $t_1 > t/2$ in practice:** Comparing Modes 3 to 5 with Modes 6 to 8 suggests each fork leg only needs half the single-eye thickness ($t_1 = t/2 = 0.625\,d$). In practice, **$t_1 = 0.75\,d > t/2$** to stiffen the fork legs so they do not deflect outward and amplify bending on the pin *(Khurmi Ch. 12, p. 459)*.

**Pin in bending.** Because the pin is a loose fit in the fork to permit angular rotation, it bends like a short beam in addition to shearing. Khurmi models the eye load $P$ as uniform over $t$ and each fork reaction $P/2$ as triangular over $t_1$ (centroid at $t_1/3$ from the inner fork face) *(Khurmi Ch. 12, p. 458)*:

![[14.9-08-knuckle-pin-load.webp|320]]
*Load distribution on the knuckle pin: uniform load $P$ over eye thickness $t$ and triangular reaction $P/2$ over each fork thickness $t_1$. Khurmi Fig. 12.17, p. 458.*

$$M_{\max} = \frac{P}{2}\left(\frac{t_1}{3} + \frac{t}{2}\right) - \frac{P}{2}\left(\frac{t}{4}\right) = \frac{P}{2}\left(\frac{t_1}{3} + \frac{t}{4}\right) \qquad \sigma_b = \frac{M_{\max}}{\dfrac{\pi}{32}d_1^3}$$

**Design procedure** *(Khurmi Ch. 12, pp. 459-460)*:
1. Size rod diameter $d$ from tension (Mode 1).
2. Double shear (Mode 2) gives a pin smaller than $d$, so **set $d_1 = d$** to leave a margin for pin bending.
3. Assign $d_2, d_3, t, t_1, t_2$ from the empirical proportions.
4. Check all induced stresses (Modes 2 to 8); enlarge any over-stressed dimension.

> [!example] Worked Example 4. Knuckle joint for 150 kN (Khurmi Example 12.7)
> Design a knuckle joint to transmit $150\text{ kN}$. Design stresses: $\sigma_t = 75\text{ MPa}$, $\tau = 60\text{ MPa}$, $\sigma_c = 150\text{ MPa}$. *(Khurmi Ch. 12, pp. 460-461)*
>
> **Basis.** $P = 150\,000\text{ N}$; empirical proportions from Section 5.1.
>
> **1. Rod diameter (Mode 1)**
>
> $150\,000\text{ N} = \dfrac{\pi}{4}d^2(75\text{ N/mm}^2) = 58.90\,d^2$
>
> $d = \sqrt{150\,000 / 58.90} = 50.46\text{ mm}$; adopt **$d = 52\text{ mm}$**
>
> **2. Empirical proportions**
>
> $d_1 = 52\text{ mm}$, $d_2 = 104\text{ mm}$, $d_3 = 78\text{ mm}$, $t = 65\text{ mm}$, $t_1 = 0.75(52) = 39\text{ mm}$ (adopt **$40\text{ mm}$**), $t_2 = 26\text{ mm}$
>
> **3. Pin in double shear (Mode 2)**
>
> $\tau = \dfrac{150\,000\text{ N}}{2(\pi/4)(52\text{ mm})^2} = \dfrac{150\,000}{4247.4} = 35.3\text{ MPa} < 60\text{ MPa}$
>
> **4. Single eye in tension, shear, and crushing (Modes 3, 4, 5)**
>
> $A = (104 - 52)(65) = 3380\text{ mm}^2$; $d_1 t = (52)(65) = 3380\text{ mm}^2$
>
> $\sigma_t = \tau = \sigma_c = \dfrac{150\,000\text{ N}}{3380\text{ mm}^2} = 44.4\text{ MPa}$ (all below limits)
>
> **5. Fork in tension, shear, and crushing (Modes 6, 7, 8)**
>
> $A = (104 - 52)(2 \times 40) = 4160\text{ mm}^2$; $d_1(2t_1) = (52)(80) = 4160\text{ mm}^2$
>
> $\sigma_t = \tau = \sigma_c = \dfrac{150\,000\text{ N}}{4160\text{ mm}^2} = 36.1\text{ MPa}$ (all below limits)
>
> > [!success] Answer
> > $d = d_1 = 52\text{ mm}$, $d_2 = 104\text{ mm}$, $d_3 = 78\text{ mm}$, $t = 65\text{ mm}$, $t_1 = 40\text{ mm}$, $t_2 = 26\text{ mm}$. All induced stresses ($35.3$ to $44.4\text{ MPa}$) stay well below the design limits, so the joint is safe.

> [!question] Theory check: is the pin safe in bending?
> Khurmi's worked solution omits the pin bending check. Applying his own bending equation gives $M = (150\,000/2)(40/3 + 65/4) = 2.219 \times 10^6\text{ N}\cdot\text{mm}$ and $\sigma_b = 2.219 \times 10^6 / [(\pi/32)(52)^3] = 160.7\text{ MPa}$, more than twice the $75\text{ MPa}$ tensile limit. The triangular-load model is conservative for a closely fitted pin, so Khurmi relies on the empirical rule $d_1 = d$, whereas texts such as Bhandari size $d_1$ directly from bending and obtain a larger pin. Know both conventions for board problems.

> [!example] Worked Example 5. Knuckle joint for a tie rod (Khurmi Example 12.8)
> Design a knuckle joint for a circular tie rod sustaining a maximum pull of $70\text{ kN}$. Ultimate tearing strength of the rod is $420\text{ MPa}$; ultimate tensile and shear strengths of the pin are $510\text{ MPa}$ and $396\text{ MPa}$; factor of safety is $6$. *(Khurmi Ch. 12, pp. 461-462)*
>
> **Basis.** $P = 70\,000\text{ N}$; pin ultimate tensile strength ($510\text{ MPa}$) is superfluous data when following Khurmi's direct-stress procedure.
>
> **1. Permissible stresses**
>
> $\sigma_t = \dfrac{420\text{ MPa}}{6} = 70\text{ MPa}$; $\tau = \dfrac{396\text{ MPa}}{6} = 66\text{ MPa}$
>
> **2. Rod diameter and proportions**
>
> $70\,000\text{ N} = \dfrac{\pi}{4}d^2(70\text{ N/mm}^2) = 54.98\,d^2$
>
> $d = \sqrt{70\,000 / 54.98} = 35.68\text{ mm}$; adopt **$d = 36\text{ mm}$**
>
> $d_1 = 36\text{ mm}$, $d_2 = 72\text{ mm}$, $d_3 = 54\text{ mm}$, $t = 45\text{ mm}$, $t_1 = 27\text{ mm}$
>
> **3. Stress checks**
>
> Pin double shear: $\tau = \dfrac{70\,000\text{ N}}{2(\pi/4)(36\text{ mm})^2} = 34.4\text{ MPa} < 66\text{ MPa}$
>
> Single eye tension: $\sigma_t = \dfrac{70\,000\text{ N}}{(72 - 36\text{ mm})(45\text{ mm})} = 43.2\text{ MPa} < 70\text{ MPa}$
>
> Fork tension: $\sigma_t = \dfrac{70\,000\text{ N}}{(72 - 36\text{ mm})(2 \times 27\text{ mm})} = 36.0\text{ MPa} < 70\text{ MPa}$
>
> > [!success] Answer
> > Rod and pin diameter $36\text{ mm}$; $d_2 = 72\text{ mm}$, $d_3 = 54\text{ mm}$, $t = 45\text{ mm}$, $t_1 = 27\text{ mm}$. All checked stresses lie below $70\text{ MPa}$ and $66\text{ MPa}$.

## 6. Turnbuckle (adjustable screwed joint)

Tie rods in roof trusses, guy wires, and aircraft bracing stretch over time and need their tension adjusted without unbolting either anchor end. A **turnbuckle** solves this by cutting a **right-hand thread** on one rod end, a **left-hand thread** on the other rod end, and screwing both into a central threaded **coupler**. Turning the coupler in one direction draws both rods inward at once to shorten and tighten the assembly; turning it the opposite way slacks both rods out without twisting the rods themselves. The coupler body is hexagonal or rectangular in the middle for a spanner (or drilled for a tommy bar), and aircraft turnbuckles are forged as a hollow open frame so the mechanic can see how much thread engagement remains while saving weight *(Khurmi Ch. 12, pp. 462-463)*.

![[14.9-09-turnbuckle.webp|520]]
*Hollow turnbuckle showing coupler, coupler nuts, and opposite-hand threaded rods. Khurmi Fig. 12.19, p. 463.*

**Why the design load is $1.3P$:** Turning the coupler under axial load $P$ adds torsional shear stress in the threaded rod from thread friction. Using the power-screw torque relation $T = P\tan(\alpha + \phi)(d_p/2)$ with typical values $\tan\alpha = 0.03$, $\tan\phi = 0.2$, and $d_p = 1.08\,d_c$, the torsional shear stress works out to $\tau = \sigma_t / 2$. Combining direct tension $\sigma_t$ and torsional shear $\tau$ gives the maximum principal stress *(Khurmi Ch. 12, pp. 463-464)*:

$$\sigma_{t(\max)} = \frac{\sigma_t}{2} + \frac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2} = \frac{\sigma_t}{2} + \frac{1}{2}\sqrt{\sigma_t^2 + \sigma_t^2} = 1.207\,\sigma_t$$

To leave margin for higher thread friction, all threaded sections of a turnbuckle are designed for **$P_d = 1.3\,P$**, while the unthreaded coupler body and nut outer walls carry the direct axial pull $P$ *(Khurmi Ch. 12, pp. 464-465)*.

| Component | Design equation | Empirical / practical rule |
|---|---|---|
| Rod core diameter $d_c$ | $P_d = \dfrac{\pi}{4}d_c^2\sigma_t$ | Pick nominal $d$ from coarse metric thread table ([[Screws and Fasteners]]) |
| Coupler nut length $l$ (shear) | $P_d = \pi d_c\,l\,\tau$ | Steel nut: $l = d$ to $1.25\,d$; cast iron / soft nut: $1.5\,d$ to $2\,d$ |
| Thread crushing check | $P_d = \dfrac{\pi}{4}(d^2 - d_c^2)\,n\,l\,\sigma_c$ | $n = 1/p$ threads per mm |
| Coupler nut OD $D$ | $P = \dfrac{\pi}{4}(D^2 - d^2)\sigma_t$ | Practical range: $D = 1.25\,d$ to $1.5\,d$ |
| Coupler OD $D_2$ | $P = \dfrac{\pi}{4}(D_2^2 - D_1^2)\sigma_t$ | $D_1 = d + 6\text{ mm}$; practical range $D_2 = 1.5\,d$ to $1.7\,d$ |
| Coupler length $L$ between nuts | $L = 6\,d$ | Depends on required adjustment |
| Wall thicknesses | Coupler $0.75\,d$; coupler nut $0.5\,d$ | Standard proportions |

*(Khurmi Ch. 12, pp. 464-465)*

> [!tip] Quick fact
> - A turnbuckle uses **one right-hand thread and one left-hand thread** so rotating the coupler tightens both rods at once.
> - Design the threaded rod and thread shear/crushing on **$P_d = 1.3\,P$** using the **core diameter $d_c$**; design the coupler nut OD and coupler OD on the direct axial load **$P$**.

> [!example] Worked Example 6. Turnbuckle for a roof-truss tie rod (Khurmi Example 12.9)
> The pull in the tie rod of an iron roof truss is $50\text{ kN}$. Design a suitable adjustable screwed joint (turnbuckle) for permissible stresses $\sigma_t = 75\text{ MPa}$, $\tau = 37.5\text{ MPa}$, and $\sigma_c = 90\text{ MPa}$. *(Khurmi Ch. 12, pp. 466-467)*
>
> **Basis.** $P = 50\,000\text{ N}$; $P_d = 1.3\,P$ for threaded parts; coarse metric thread table (IS 4218 / Khurmi Table 11.1).
>
> **1. Design load and tie-rod diameter**
>
> $P_d = 1.3(50\,000\text{ N}) = 65\,000\text{ N}$
>
> $65\,000\text{ N} = \dfrac{\pi}{4}d_c^2(75\text{ N/mm}^2) = 58.90\,d_c^2$
>
> $d_c = \sqrt{65\,000 / 58.90} = 33.22\text{ mm}$
>
> From the coarse metric thread table, select **M39**: nominal diameter **$d = 39\text{ mm}$**, core diameter $d_c = 34.093\text{ mm}$, pitch $p = 4\text{ mm}$.
>
> **2. Coupler nut length (thread shear and crushing check)**
>
> $65\,000\text{ N} = \pi(34.093\text{ mm})\,l\,(37.5\text{ N/mm}^2) = 4016.5\,l$[^ex12-9-typo]
>
> $l = 65\,000 / 4016.5 = 16.18\text{ mm}$
>
> The practical rule for steel nuts ($l = d$ to $1.25\,d$) governs; adopt **$l = d = 39\text{ mm}$**.
>
> Crushing check with $n = 1 / 4 = 0.25\text{ threads/mm}$:
>
> $\sigma_c = \dfrac{65\,000\text{ N}}{\dfrac{\pi}{4}(39^2 - 34.093^2)(0.25)(39)\text{ mm}^2} = \dfrac{65\,000}{2746.5} = 23.7\text{ MPa} < 90\text{ MPa}$ (safe)
>
> **3. Outside diameter of coupler nut $D$**
>
> $50\,000\text{ N} = \dfrac{\pi}{4}(D^2 - 39^2)(75\text{ N/mm}^2) = 58.90(D^2 - 1521)$
>
> $D^2 = 848.8 + 1521 = 2369.8 \implies D = 48.68\text{ mm}$
>
> Check practical minimum $1.25\,d = 1.25(39) = 48.75\text{ mm}$; adopt **$D = 50\text{ mm}$**.
>
> **4. Outside diameter of coupler $D_2$**
>
> Inside diameter $D_1 = d + 6\text{ mm} = 39 + 6 = 45\text{ mm}$
>
> $50\,000\text{ N} = \dfrac{\pi}{4}(D_2^2 - 45^2)(75\text{ N/mm}^2) = 58.90(D_2^2 - 2025)$
>
> $D_2^2 = 848.8 + 2025 = 2873.8 \implies D_2 = 53.61\text{ mm}$
>
> Practical minimum $1.5\,d = 1.5(39) = 58.5\text{ mm}$ governs; adopt **$D_2 = 60\text{ mm}$**.
>
> **5. Coupler length and wall thicknesses**
>
> $L = 6\,d = 6(39\text{ mm}) = 234\text{ mm}$
>
> Coupler thickness $= 0.75\,d = 29.25\text{ mm}$, adopt **$30\text{ mm}$**; coupler nut thickness $= 0.5\,d = 19.5\text{ mm}$, adopt **$20\text{ mm}$**.
>
> > [!success] Answer
> > Rod **M39** ($d = 39\text{ mm}$); coupler nut length $l = 39\text{ mm}$ ($\sigma_c = 23.7\text{ MPa}$, safe); coupler nut OD $D = 50\text{ mm}$; coupler ID $D_1 = 45\text{ mm}$, OD $D_2 = 60\text{ mm}$, length $L = 234\text{ mm}$; coupler thickness $30\text{ mm}$, nut thickness $20\text{ mm}$.

## 7. Self-checks

> [!question]- 1. In a socket and spigot cotter joint, what carries the compressive load and why?
> > [!success]- Answer
> > The **spigot collar** bearing against the end face of the socket carries compression. In tension the cotter pulls the spigot, but in compression the spigot would simply push further into the socket unless stopped by the collar.

> [!question]- 2. Why is the resisting area for the spigot in tension across the slot equal to $\frac{\pi}{4}d_2^2 - d_2 t$ rather than $\frac{\pi}{4}d_2^2$?
> > [!success]- Answer
> > Cutting a rectangular slot of thickness $t$ straight through the diameter $d_2$ removes a rectangular area $d_2 t$ from the circular cross-section, leaving that slotted section as the weakest tensile plane of the spigot.

> [!question]- 3. In Example 12.1, $d_2 = 34\text{ mm}$ passed the tension check. Why did the design jump to $d_2 = 40\text{ mm}$?
> > [!success]- Answer
> > The crushing stress on the bearing area $d_2 t = 34 \times 8.5 = 289\text{ mm}^2$ was $103.8\text{ MPa}$, exceeding the $90\text{ MPa}$ limit. Re-sizing from crushing gave $36.5\text{ mm}$, rounded to $40\text{ mm}$ ($t = 10\text{ mm}$).

> [!question]- 4. In a sleeve and cotter joint, which way must the tapered edges of the two cotters face?
> > [!success]- Answer
> > They must **face each other** (toward the middle of the sleeve). Driving both wedges inward then draws both rod ends toward the center across the 3 mm clearance, tightening the joint.

> [!question]- 5. What three jobs does a gib perform in a connecting-rod strap end?
> > [!success]- Answer
> > Its hooked heads stop friction from springing the two strap legs apart, it gives the cotter a larger bearing surface so the cotter resists slackening, and its matching taper lets parallel-sided slots be machined in the rod and strap.

> [!question]- 6. Why is the knuckle pin diameter set equal to the rod diameter ($d_1 = d$) even though double shear alone permits a smaller pin?
> > [!success]- Answer
> > The pin is a loose fit in the fork to allow angular swing, so it bends as well as shears. Setting $d_1 = d$ supplies an empirical strength margin for bending.

> [!question]- 7. Why is each fork leg of a knuckle joint made $0.75\,d$ thick instead of half the single-eye thickness ($0.625\,d$)?
> > [!success]- Answer
> > Making $t_1 > t/2$ stiffens the fork arms so they do not deflect outward under load, which would increase the bending moment on the pin.

> [!question]- 8. Why does turnbuckle rod sizing use $P_d = 1.3\,P$ instead of $P$, and why does it use one right-hand and one left-hand thread?
> > [!success]- Answer
> > Tightening under load adds torsional shear; combining direct tension with typical thread-friction torsion raises the maximum principal stress to about $1.21\,\sigma_t$, rounded to $1.3$ for higher friction. Opposite-hand threads let a single rotation of the coupler draw both rods inward simultaneously without twisting the rods.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Cotter width or shear stress**
- **Spot it:** "cotter", "mean width of cotter", "shear stress in cotter".
- **3-Minute Steps:** 1) Write double shear $P = 2bt\tau$. 2) If $t$ is omitted, use $t = d_2/4$ (or $0.31\,d$). 3) Solve for $b$ or $\tau$.
- **Traps & conventions:** Using single shear ($P = bt\tau$) doubles $b$ or halves capacity; a through cotter is always in double shear.
- **Sanity check:** $b$ normally lands near $1.2\,d$ to $1.6\,d$.

**Pattern 2. Spigot or sleeve diameter across the slot**
- **Spot it:** "weakest section", "across the slot", "spigot diameter", "outside diameter of sleeve/socket".
- **3-Minute Steps:** 1) Spigot: $P = (\frac{\pi}{4}d_2^2 - d_2 t)\sigma_t$; with $t = d_2/4$, $P = 0.5354\,d_2^2\sigma_t$. 2) Check crushing $\sigma_c = P/(d_2 t) \le \sigma_{c,\text{allow}}$; if over, solve $d_2 = \sqrt{4P/\sigma_c}$. 3) Socket/sleeve OD: solve quadratic $\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t = P/\sigma_t$.
- **Traps & conventions:** Forgetting to subtract the slot area; skipping the crushing check.
- **Sanity check:** $d_2 \approx 1.2\,d$; $d_1 \approx 1.75\,d$ (socket) or $2.0$ to $2.5\,d$ (sleeve).

**Pattern 3. Knuckle joint pin, eye, and fork stresses**
- **Spot it:** "knuckle joint", "knuckle pin", "single eye", "forked end".
- **3-Minute Steps:** 1) Rod $d = \sqrt{4P/(\pi\sigma_t)}$; set $d_1 = d$, $d_2 = 2d$, $t = 1.25d$, $t_1 = 0.75d$. 2) Pin double shear: $\tau = 2P/(\pi d_1^2)$. 3) Eye tension/shear: $P/[(d_2 - d_1)t]$; crushing: $P/(d_1 t)$. 4) Fork tension/shear: $P/[(d_2 - d_1)2t_1]$; crushing: $P/(2 d_1 t_1)$.
- **Traps & conventions:** Using single shear for the pin; using $d_2 t$ instead of $(d_2 - d_1)t$; forgetting the factor of 2 for the two fork legs. Note the convention split on pin bending: Khurmi uses $d_1 = d$ empirically, while Bhandari checks $\sigma_b = 32M/(\pi d_1^3)$.
- **Sanity check:** Because $2t_1 = 1.5\,d > t = 1.25\,d$, fork stresses are always lower than eye stresses.

**Pattern 4. Turnbuckle thread and coupler sizing**
- **Spot it:** "turnbuckle", "adjustable screwed joint", "tie rod", "coupler nut".
- **3-Minute Steps:** 1) $P_d = 1.3\,P$. 2) Core diameter $d_c = \sqrt{4P_d/(\pi\sigma_t)}$, then pick the next standard coarse thread. 3) Nut length $l = P_d/(\pi d_c\tau)$, taking the larger of $l$ and $d$ (steel) or $1.5\,d$ (cast iron). 4) Nut OD $D$ and coupler OD $D_2$ use direct load $P$ (not $1.3P$).
- **Traps & conventions:** Forgetting the $1.3$ factor on threaded parts; using nominal $d$ instead of core $d_c$ for root tension and shear.
- **Sanity check:** For metric coarse threads, $d_c/d \approx 0.85$.

**Pattern 5. Gib and cotter strap end**
- **Spot it:** "gib and cotter", "strap end", "connecting rod big end".
- **3-Minute Steps:** 1) $B_1 = d$ and $t = B_1/4$. 2) Strap thickness $t_1 = P/(2 B_1 \sigma_t)$. 3) Thickness at slot $t_3 = t_1 B_1 / (B_1 - t)$. 4) Combined width $B = P/(2 t \tau)$; for one gib, $b_1 = 0.55\,B$ and $b = 0.45\,B$.
- **Traps & conventions:** Forgetting the factor of 2 for the two sides of the strap in $P = 2 B_1 t_1 \sigma_t$; swapping $0.55\,B$ (gib) and $0.45\,B$ (cotter).
- **Sanity check:** $t_3$ is always larger than $t_1$ (by about $33\%$ when $t = B_1/4$).

## Appendix A. Formula sheet

Working units: forces in $\text{N}$, dimensions in $\text{mm}$, stresses in $\text{MPa} = \text{N/mm}^2$, moments in $\text{N}\cdot\text{mm}$.

| Group | Quantity / failure mode | Formula |
|---|---|---|
| **Socket & spigot** | Rod in tension | $P = \dfrac{\pi}{4}d^2\sigma_t$ |
| | Spigot across slot (tension) | $P = \left(\dfrac{\pi}{4}d_2^2 - d_2 t\right)\sigma_t$ |
| | Spigot or cotter crushing | $P = d_2 t\,\sigma_c$ |
| | Socket across slot (tension) | $P = \left[\dfrac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t\right]\sigma_t$ |
| | Cotter double shear | $P = 2bt\,\tau$ |
| | Socket collar crushing / double shear | $P = (d_4 - d_2)t\,\sigma_c$; $P = 2(d_4 - d_2)c\,\tau$ |
| | Spigot end double shear | $P = 2a d_2\,\tau$ |
| | Spigot collar crushing / shear | $P = \dfrac{\pi}{4}(d_3^2 - d_2^2)\sigma_c$; $P = \pi d_2 t_1\,\tau$ |
| | Cotter bending | $M_{\max} = \dfrac{P}{2}\left(\dfrac{d_2}{4} + \dfrac{d_4 - d_2}{6}\right)$; $\sigma_b = \dfrac{P(d_4 + 0.5\,d_2)}{2\,t\,b^2}$ |
| | All-steel empirical proportions | $d_1 = 1.75d$, $d_2 = 1.21d$, $d_3 = 1.5d$, $d_4 = 2.4d$, $a = c = 0.75d$, $b = 1.3d$, $t = 0.31d$, $t_1 = 0.45d$, $e = 1.2d$, $l = 4d$ |
| **Sleeve & cotter** | Sleeve across slot / end double shear | $P = \left[\dfrac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t\right]\sigma_t$; $P = 2(d_1 - d_2)c\,\tau$ |
| | Sleeve proportions | $d_1 = 2.5d$, $d_2 = 1.25d$, $L = 8d$, $t = d_2/4$, $b = 1.25d$, $l = 4d$, $a = c = 1.25d$ |
| **Gib & cotter** | Strap tension & slot thickness | $P = 2B_1 t_1 \sigma_t$; $t_3(B_1 - t) = t_1 B_1$; $B_1 = d$, $t = B_1/4$ |
| | Gib + cotter double shear & split | $P = 2Bt\tau$; 1 gib: $b_1 = 0.55B$, $b = 0.45B$; 2 gibs: each $0.3B$, $b = 0.4B$ |
| | Square rods (side $x$) | $P = x^2\sigma_t$; strap $P = 2(x - t)t_1\sigma_t$; crushing $P = 2t_1 t\sigma_c$; ends $P = 2l_1 x\tau$, $P = 4l_2 t_1\tau$ |
| **Knuckle joint** | Pin double shear | $P = 2\left(\dfrac{\pi}{4}d_1^2\right)\tau$ |
| | Single eye (tension, shear, crushing) | $P = (d_2 - d_1)t\,\sigma_t$; $P = (d_2 - d_1)t\,\tau$; $P = d_1 t\,\sigma_c$ |
| | Fork (tension, shear, crushing) | $P = (d_2 - d_1)2t_1\,\sigma_t$; $P = (d_2 - d_1)2t_1\,\tau$; $P = 2 d_1 t_1\,\sigma_c$ |
| | Pin bending | $M = \dfrac{P}{2}\left(\dfrac{t_1}{3} + \dfrac{t}{4}\right)$; $\sigma_b = \dfrac{32M}{\pi d_1^3}$ |
| | Empirical proportions | $d_1 = d$, $d_2 = 2d$, $d_3 = 1.5d$, $t = 1.25d$, $t_1 = 0.75d$, $t_2 = 0.5d$ |
| **Turnbuckle** | Design load & rod core | $P_d = 1.3\,P$; $P_d = \dfrac{\pi}{4}d_c^2\sigma_t$ |
| | Coupler nut shear & thread crushing | $P_d = \pi d_c l\,\tau$; $P_d = \dfrac{\pi}{4}(d^2 - d_c^2)n l\,\sigma_c$ |
| | Coupler nut OD & coupler OD | $P = \dfrac{\pi}{4}(D^2 - d^2)\sigma_t$; $P = \dfrac{\pi}{4}(D_2^2 - D_1^2)\sigma_t$ ($D_1 = d + 6\text{ mm}$) |
| **Steel ratios** | Khurmi default allowables | $\tau = 0.8\,\sigma_t$; $\sigma_c = 2\,\sigma_t$ |

## Appendix B. Board traps

1. **Cotter in double shear:** Always use $2bt$, never $bt$.
2. **Slot area subtracted:** Both spigot ($\frac{\pi}{4}d_2^2 - d_2 t$) and socket/sleeve ($\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t$) lose the slot rectangle.
3. **Mandatory crushing check:** A spigot sized for tension often fails in crushing ($P = d_2 t\sigma_c$); always check and re-size if needed.
4. **Cotter thickness basis:** $t = d_2/4$ (spigot or enlarged rod end), not $d/4$; for piston-rod-to-crosshead tapered joints, $t = 0.3\,d_2$.
5. **Taper limits:** 1 in 48 to 1 in 24 without a locking device; up to 1 in 8 only with a locking pin or set screw.
6. **Draw clearance:** 2 to 3 mm, placed on opposite sides of the spigot and socket slots so the wedge can pull the joint tight.
7. **Sleeve and cotter orientation:** The tapered edges of the two cotters must face each other toward the center of the sleeve.
8. **Gib placement and split:** Gib thickness equals cotter thickness; a single gib always sits on the outside and takes $0.55\,B$ (cotter $0.45\,B$).
9. **Knuckle pin double shear:** Area is $2 \times \frac{\pi}{4}d_1^2$, not $\frac{\pi}{4}d_1^2$.
10. **Knuckle pin diameter rule vs. bending split:** Khurmi sets $d_1 = d$ empirically and skips the bending check in worked examples, whereas Bhandari sizes $d_1$ from bending; follow the convention asked.
11. **Eye net area:** $(d_2 - d_1)t$ (outer diameter minus pin hole), never $d_2 t$.
12. **Fork double thickness:** Both fork legs carry load, so every fork area uses $2t_1$, and $t_1 = 0.75\,d > t/2$ to prevent fork spreading.
13. **Cotter vs. knuckle application trap:** Steam-engine piston rod to crosshead is a **cotter joint** (rigid axial); valve rod to eccentric rod is a **knuckle joint** (angular swing).
14. **Turnbuckle load factor:** Use $P_d = 1.3\,P$ and core diameter $d_c$ for the threaded rod and thread shear/crushing, but direct load $P$ for nut OD $D$ and coupler OD $D_2$.
15. **Coupler nut length minimum:** Always compare the thread-shear length $l$ against the practical floor ($d$ to $1.25\,d$ for steel, $1.5\,d$ to $2\,d$ for cast iron) and keep the larger.

## Appendix C. Source index

### Source page mapping

Khurmi and Gupta, *A Textbook of Machine Design* (`MACHINE DESIGN BOOK.pdf`), Chapter 12. Printed page numbers are the book's own; the PDF page number is 20 higher.

| Printed page | PDF page | Book content | Pack section |
|---|---|---|---|
| 431 | 451 | Art. 12.1 Introduction: cotter, taper, material, uses | 1 |
| 432 | 452 | Art. 12.2 Types; Art. 12.3 Socket and spigot; Fig. 12.1; symbols | 1, 2 |
| 433-435 | 453-455 | Art. 12.4 Modes of failure 1 to 10; Figs. 12.2 to 12.7 | 2.1 |
| 435-436 | 455-456 | Cotter bending; Fig. 12.8; empirical rules and proportions | 2.2, 2.3 |
| 436-439 | 456-459 | Example 12.1 (socket and spigot cotter joint) | 2.4 |
| 439 | 459 | Art. 12.5 Sleeve and cotter joint; Fig. 12.9; proportions | 3 |
| 440-442 | 460-462 | Art. 12.6 Sleeve and cotter joint failure modes | 3 |
| 442-443 | 462-463 | Example 12.2 (sleeve and cotter joint) | 3 |
| 443-444 | 463-464 | Art. 12.7 Gib and cotter joint; Figs. 12.10, 12.11 | 4 |
| 444-446 | 464-466 | Art. 12.8 Strap-end design; Fig. 12.12 | 4.1 |
| 446-447 | 466-467 | Example 12.3 (connecting rod big end) | 4.1 (Worked Example 3) |
| 447-449 | 467-469 | Art. 12.9 Square rods; Fig. 12.13; Example 12.4 | 4.2 (figure and equations) |
| 450-455 | 470-475 | Arts. 12.10, 12.11 Piston rod to crosshead, cotter foundation bolt; Figs. 12.14, 12.15; Examples 12.5, 12.6 | 2.5 (summary of equations and proportions) |
| 455-456 | 475-476 | Art. 12.12 Knuckle joint; Fig. 12.16 | 5 |
| 456-457 | 476-477 | Art. 12.13 Knuckle joint empirical proportions | 5.1 |
| 457-459 | 477-479 | Art. 12.14 Knuckle joint failure modes; Fig. 12.17 | 5.2 |
| 459-460 | 479-480 | Art. 12.15 Design procedure | 5.2 |
| 460-461 | 480-481 | Example 12.7 (150 kN knuckle joint) | 5.2 (Worked Example 4) |
| 461-462 | 481-482 | Example 12.8 (70 kN tie-rod knuckle joint) | 5.2 (Worked Example 5) |
| 462-465 | 482-485 | Arts. 12.16, 12.17 Turnbuckle; Figs. 12.18, 12.19 | 6 |
| 466-467 | 486-487 | Example 12.9 (50 kN roof-truss turnbuckle, complete) | 6 (Worked Example 6) |
| 467-469 | 487-489 | Exercises, Questions, Objective Type Questions (1-10) | Quick facts and Appendix B |

### Figure manifest (`.webp` assets)

All figures are embedded in `.webp` format. Nine figures already exist as `.png` crops in `Machine Design 1/Images/` for direct WebP conversion; two new figures are specified below for generation/cropping from `MACHINE DESIGN BOOK.pdf`.

| `.webp` filename | Section | Source PDF & page | Khurmi fig. | Preparation note |
|---|---|---|---|---|
| `14.9-00-cotter-taper-and-draw.webp` | 1 | `MACHINE DESIGN BOOK.pdf`, PDF pp. 451-452 (printed pp. 431-432) | Schematic | New schematic: side and section view of a 1-in-24 tapered cotter with 2-3 mm draw clearance vs. a hinged knuckle joint |
| `14.9-01-socket-and-spigot-cotter-joint.webp` | 2 | `MACHINE DESIGN BOOK.pdf`, PDF p. 452 (printed p. 432) | Fig. 12.1 | Convert existing `14.9-01-socket-and-spigot-cotter-joint.png` to `.webp` |
| `14.9-01b-socket-spigot-failure-modes.webp` | 2.1 | `MACHINE DESIGN BOOK.pdf`, PDF pp. 453-455 (printed pp. 433-435) | Figs. 12.2-12.7 | New composite crop/redraw: slotted spigot, slotted socket, cotter double shear, socket collar crushing, and spigot collar crushing/shear |
| `14.9-02-cotter-bending-load.webp` | 2.2 | `MACHINE DESIGN BOOK.pdf`, PDF p. 455 (printed p. 435) | Fig. 12.8 | Convert existing `14.9-02-cotter-bending-load.png` to `.webp` |
| `14.9-03-sleeve-and-cotter-joint.webp` | 3 | `MACHINE DESIGN BOOK.pdf`, PDF p. 459 (printed p. 439) | Fig. 12.9 | Convert existing `14.9-03-sleeve-and-cotter-joint.png` to `.webp` |
| `14.9-04-gib-and-cotter-variants.webp` | 4 | `MACHINE DESIGN BOOK.pdf`, PDF p. 464 (printed p. 444) | Fig. 12.11 | Convert existing `14.9-04-gib-and-cotter-variants.png` to `.webp` |
| `14.9-05-gib-cotter-strap-end.webp` | 4.1 | `MACHINE DESIGN BOOK.pdf`, PDF p. 464 (printed p. 444) | Fig. 12.12 | Convert existing `14.9-05-gib-cotter-strap-end.png` to `.webp` |
| `14.9-06-gib-cotter-square-rods.webp` | 4.2 | `MACHINE DESIGN BOOK.pdf`, PDF p. 467 (printed p. 447) | Fig. 12.13 | Convert existing `14.9-06-gib-cotter-square-rods.png` to `.webp` |
| `14.9-07-knuckle-joint.webp` | 5 | `MACHINE DESIGN BOOK.pdf`, PDF p. 476 (printed p. 456) | Fig. 12.16 | Convert existing `14.9-07-knuckle-joint.png` to `.webp` |
| `14.9-08-knuckle-pin-load.webp` | 5.2 | `MACHINE DESIGN BOOK.pdf`, PDF p. 478 (printed p. 458) | Fig. 12.17 | Convert existing `14.9-08-knuckle-pin-load.png` to `.webp` |
| `14.9-09-turnbuckle.webp` | 6 | `MACHINE DESIGN BOOK.pdf`, PDF p. 483 (printed p. 463) | Fig. 12.19 | Convert existing `14.9-09-turnbuckle.png` to `.webp` |

[^ex12-1-c]: Exact division gives $c = 30\,000 / 2450 = 12.24\text{ mm}$. Khurmi rounds down slightly to $12\text{ mm}$ ($\tau = 35.7\text{ MPa}$ vs. $35\text{ MPa}$); rounding up to $13\text{ mm}$ keeps the induced shear stress strictly below $35\text{ MPa}$. *(Khurmi Ch. 12, p. 438)*
[^ex12-9-typo]: Khurmi prints $\pi \times 34.093 \times l \times 37.5 = 4107\,l$ (a digit transposition for $4016.5\,l$), then divides $65\,000 / 4017 = 16.2\text{ mm}$ on the next line. The crushing check also rounds $2746.5$ to $2750$, giving $23.6\text{ MPa}$ against the exact $23.67\text{ MPa}$. *(Khurmi Ch. 12, p. 466)*
