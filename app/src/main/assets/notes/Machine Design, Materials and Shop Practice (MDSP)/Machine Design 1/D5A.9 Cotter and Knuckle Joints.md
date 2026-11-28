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
  - knuckle joint and knuckle pin
  - turnbuckle
  - modes of failure in tension, shear and crushing
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 12 Cotter and Knuckle Joints, pp. 431-466"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
  - joints
semester: 4th Year - 1st Semester
---
# Cotter and Knuckle Joints

> [!abstract] Overview
> - **Section 1** defines the cotter and the cotter joint and names the three types.
> - **Section 2** designs the socket and spigot cotter joint through its eleven modes of failure, and works Example 12.1.
> - **Section 3** covers the sleeve and cotter joint (Example 12.2).
> - **Section 4** describes the gib and cotter joint for the strap end of a connecting rod and for square rods.
> - **Section 5** designs the knuckle joint (Examples 12.7 and 12.8).
> - **Section 6** designs the turnbuckle (Example 12.9).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 12, cited as *(Khurmi Ch. 12, p. n)* with the book's printed page numbers. Example numbers are the book's own.

**How to read this pack.** Every joint in this chapter is designed the same way: list the ways the joint can break, write "load = stress × area resisting that failure" for each, and solve each equation for one dimension. The only skill is identifying the area. Sections 2 and 5 show that area in pictures, mode by mode.

**Assumed background.** Simple tension, shear and bearing (crushing) stress, and single and double shear, from [[D5A.1 Introduction to Machine Design]]. Threads and core diameter from [[D5A.5 Screws and Fasteners]]. The question-bank note is [[Bolts, screws & power screws]].

## 1. Cotters and cotter joints

> [!info] Cotter
> A **cotter** is a **flat wedge-shaped piece of rectangular cross-section whose width tapers** (on one side or both) from one end to the other, so that driving it in draws the joint tight.
>
> Taper: **1 in 48 to 1 in 24**, up to 1 in 8 if a locking device (a taper pin or set screw at the lower end) is fitted. Material: mild steel or wrought iron.
>
> *(Khurmi Ch. 12, p. 431)*

> [!info] Cotter joint
> A **cotter joint** is a **temporary fastening** that **rigidly connects two coaxial rods or bars** carrying axial tension or compression.
>
> Uses: piston rod to the crosshead of a steam engine, piston rod to a tail or pump rod, strap end of a connecting rod, foundation bolts.
>
> *(Khurmi Ch. 12, p. 431)*

**Three types** *(Khurmi Ch. 12, p. 432)*:

1. Socket and spigot cotter joint
2. Sleeve and cotter joint
3. Gib and cotter joint

> [!tip] Quick fact
> A cotter joint is a temporary joint for **axial** load; it cannot take a turning moment. A knuckle joint allows **angular movement** in one plane; a cotter joint does not.

## 2. Socket and spigot cotter joint

One rod ends in a **socket**; the end of the other rod, the **spigot**, goes into it. A rectangular slot is cut through both, and the cotter is driven through. The load can reverse, so the joint carries tension through the cotter and **compression through the collar on the spigot** bearing against the socket. *(Khurmi Ch. 12, p. 432)*

![[14.9-01-socket-and-spigot-cotter-joint.png|560]]
*Socket and spigot cotter joint, with the clearance of 2 to 3 mm that lets the cotter draw the spigot in. Khurmi Fig. 12.1, p. 432.*

**Symbols.** $P$ load; $d$ rod diameter; $d_1$ outside diameter of socket; $d_2$ spigot diameter (inside diameter of socket); $d_3$ spigot collar diameter; $t_1$ spigot collar thickness; $d_4$ socket collar diameter; $c$ socket collar thickness; $b$ mean width of cotter; $t$ thickness of cotter; $l$ length of cotter; $a$ distance from the end of the slot to the end of the rod; $\sigma_t$, $\tau$, $\sigma_c$ permissible tensile, shear and crushing stresses. *(Khurmi Ch. 12, p. 432)*

### 2.1 Modes of failure

| # | Failure | Area resisting | Equation | Gives |
|---|---|---|---|---|
| 1 | Rod in tension | $\frac{\pi}{4}d^2$ | $P = \frac{\pi}{4}d^2\sigma_t$ | $d$ |
| 2 | Spigot in tension across the slot | $\frac{\pi}{4}d_2^2 - d_2 t$ | $P = \left(\frac{\pi}{4}d_2^2 - d_2 t\right)\sigma_t$ | $d_2$ (with $t = d_2/4$) |
| 3 | Rod or cotter in crushing | $d_2 t$ | $P = d_2 t\,\sigma_c$ | check $\sigma_c$ |
| 4 | Socket in tension across the slot | $\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t$ | $P = [\ldots]\sigma_t$ | $d_1$ |
| 5 | Cotter in **double shear** | $2bt$ | $P = 2bt\,\tau$ | $b$ |
| 6 | Socket collar in crushing | $(d_4 - d_2)t$ | $P = (d_4 - d_2)t\,\sigma_c$ | $d_4$ |
| 7 | Socket end in **double shear** | $2(d_4 - d_2)c$ | $P = 2(d_4 - d_2)c\,\tau$ | $c$ |
| 8 | Rod (spigot) end in **double shear** | $2a d_2$ | $P = 2a d_2\,\tau$ | $a$ |
| 9 | Spigot collar in crushing | $\frac{\pi}{4}(d_3^2 - d_2^2)$ | $P = \frac{\pi}{4}(d_3^2 - d_2^2)\sigma_c$ | $d_3$ |
| 10 | Spigot collar in shear | $\pi d_2 t_1$ | $P = \pi d_2 t_1\,\tau$ | $t_1$ |
| 11 | Cotter in bending | see 2.2 | $\sigma_b = M/Z$ | check |

*(Khurmi Ch. 12, pp. 433-436)*

> [!note] Reading the areas
> Modes 2 and 4 subtract the **slot**: the spigot or socket is a circle (or ring) with a rectangle of width $t$ cut out of it across a diameter. Modes 5, 7 and 8 are **double shear**: the piece is cut on two planes at once, one on each side of the slot. Modes 3 and 6 are **bearing** areas: projected thickness times width of contact.

### 2.2 Bending of the cotter

The equations above assume uniform load. In practice the cotter bends. Khurmi assumes the spigot pushes uniformly over $d_2$, while the socket reacts with a load that rises linearly from zero at $d_4$ to a maximum at $d_2$. Each socket reaction $P/2$ then acts at one third of $(d_4 - d_2)/2$ from the inner edge. *(Khurmi Ch. 12, pp. 435-436)*

![[14.9-02-cotter-bending-load.png|360]]
*Load on the cotter: uniform over d2 from the spigot, triangular over each socket collar. Khurmi Fig. 12.8, p. 435.*

$$M_{\max} = \frac{P}{2}\left(\frac{d_2}{4} + \frac{d_4 - d_2}{6}\right) \qquad Z = \frac{t b^2}{6} \qquad \sigma_b = \frac{M_{\max}}{Z} = \frac{P\,(d_4 + 0.5\,d_2)}{2\,t\,b^2}$$

The last form follows from the bracket: $\tfrac{d_2}{4} + \tfrac{d_4 - d_2}{6} = \tfrac{d_2 + 2d_4}{12}$. The bending stress must stay below the allowable bending stress of the cotter. *(Khurmi Ch. 12, p. 436)*

### 2.3 Rules and empirical proportions

- Length of cotter $l = 4d$; taper not more than 1 in 24 without a locking device; **draw** of the cotter 2 to 3 mm. *(Khurmi Ch. 12, p. 436)*
- If rod and cotter are steel or wrought iron: $\tau = 0.8\,\sigma_t$ and $\sigma_c = 2\,\sigma_t$. *(Khurmi Ch. 12, p. 436)*

| Dimension | All-steel joint, in terms of rod diameter $d$ |
|---|---|
| Socket outside diameter $d_1$ | $1.75\,d$ |
| Spigot diameter $d_2$ | $1.21\,d$ |
| Spigot collar $d_3$ | $1.5\,d$ |
| Socket collar $d_4$ | $2.4\,d$ |
| $a$ and $c$ | $0.75\,d$ |
| Cotter width $b$ | $1.3\,d$ |
| Cotter thickness $t$ | $0.31\,d$ |
| Spigot collar thickness $t_1$ | $0.45\,d$ |
| $e$ | $1.2\,d$ |
| Cotter length $l$ | $4\,d$ |
| Taper | 1 in 25 |

*(Khurmi Ch. 12, p. 436)*

> [!tip] Quick fact
> Cotter thickness is taken as **$t = d_2/4$** (about $0.31\,d$). A cotter is in **double shear**: $P = 2bt\tau$.

### 2.4 Worked example

> [!example] Worked Example 1. Socket and spigot cotter joint (Khurmi Example 12.1)
> Design a cotter joint to support a load varying from 30 kN in compression to 30 kN in tension. Carbon steel; static load; $\sigma_t = \sigma_{\text{comp}} = 50$ MPa, $\tau = 35$ MPa, $\sigma_c = 90$ MPa. *(Khurmi Ch. 12, pp. 436-439)*
>
> **1. Rod diameter (mode 1)**
>
> $30\,000 = (\pi/4)\,d^2\,(50) = 39.27\,d^2$
>
> $d = 27.6$ mm; use **28 mm**
>
> **2. Spigot diameter and cotter thickness (mode 2, $t = d_2/4$)**
>
> $30\,000 = [(\pi/4)\,d_2^2 - d_2(d_2/4)](50) = 26.77\,d_2^2$
>
> $d_2 = 33.5$ mm; try 34 mm and $t = 8.5$ mm
>
> **Crushing check (mode 3)**
>
> $\sigma_c = 30\,000/(34 \times 8.5) = 103.8$ MPa > 90 MPa: not safe
>
> **Size by crushing**
>
> $30\,000 = d_2 (d_2/4)(90) = 22.5\,d_2^2$
>
> $d_2 = 36.5$ mm; use **$d_2 = 40$ mm, $t = 10$ mm**
>
> **3. Socket outside diameter (mode 4)**
>
> $30\,000 = [(\pi/4)(d_1^2 - 40^2) - (d_1 - 40)(10)](50)$
>
> $d_1^2 - 12.73\,d_1 - 1854.6 = 0$
>
> $d_1 = 49.9$ mm; use **50 mm**
>
> **4. Cotter width (mode 5)**
>
> $30\,000 = 2b(10)(35) = 700\,b$
>
> $b = 42.9$ mm; use **43 mm**
>
> **5. Socket collar diameter (mode 6)**
>
> $30\,000 = (d_4 - 40)(10)(90)$
>
> $d_4 = 73.3$ mm; use **75 mm**
>
> **6. Socket collar thickness (mode 7)**
>
> $30\,000 = 2(75 - 40)\,c\,(35) = 2450\,c$
>
> $c = 12.2$ mm; use **12 mm**
>
> **7. End distance (mode 8)**
>
> $30\,000 = 2a(40)(35) = 2800\,a$
>
> $a = 10.7$ mm; use **11 mm**
>
> **8. Spigot collar diameter (mode 9)**
>
> $d_3^2 = 4(30\,000)/(\pi \times 90) + 40^2 = 424 + 1600 = 2024$
>
> $d_3 = 45$ mm
>
> **9. Spigot collar thickness (mode 10)**
>
> $30\,000 = \pi(40)\,t_1\,(35) = 4398\,t_1$
>
> $t_1 = 6.8$ mm; use **8 mm**
>
> **10. Cotter length and $e$**
>
> $l = 4d = 112$ mm; $e = 1.2d = 33.6$, use 34 mm
>
> > [!success] Answer
> > $d = 28$, $d_2 = 40$, $t = 10$, $d_1 = 50$, $b = 43$, $d_4 = 75$, $c = 12$, $a = 11$, $d_3 = 45$, $t_1 = 8$, $l = 112$, $e = 34$ (all mm).

Step 2 is the lesson of the example: **a dimension sized by tension must still be checked in crushing**, and here crushing governs.

## 3. Sleeve and cotter joint

Two round rods are joined by a **sleeve (muff)** slipped over both ends and **two cotters**, one through each rod end. The tapered sides of the two cotters face each other, so driving them in pulls the rods together and tightens the joint. Cotter taper is usually 1 in 24. *(Khurmi Ch. 12, p. 439)*

![[14.9-03-sleeve-and-cotter-joint.png|560]]
*Sleeve and cotter joint: sleeve length 8d, two cotters, clearance 3 mm between the rod ends. Khurmi Fig. 12.9, p. 439.*

| Dimension | Proportion |
|---|---|
| Sleeve outside diameter $d_1$ | $2.5\,d$ |
| Enlarged rod end $d_2$ (= inside diameter of sleeve) | $1.25\,d$ |
| Sleeve length $L$ | $8\,d$ |
| Cotter thickness $t$ | $d_2/4$ or $0.31\,d$ |
| Cotter width $b$ | $1.25\,d$ |
| Cotter length $l$ | $4\,d$ |
| $a = c$ | $1.25\,d$ |

*(Khurmi Ch. 12, p. 439)*

The failure modes are those of Section 2 with the sleeve in place of the socket: rod in tension; rod across the slot, $P = (\frac{\pi}{4}d_2^2 - d_2 t)\sigma_t$; crushing, $P = d_2 t\sigma_c$; sleeve across the slot, $P = [\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t]\sigma_t$; cotter in double shear, $P = 2bt\tau$; rod end in double shear, $P = 2ad_2\tau$; sleeve end in double shear, $P = 2(d_1 - d_2)c\,\tau$. *(Khurmi Ch. 12, pp. 440-442)*

> [!example] Worked Example 2. Sleeve and cotter joint (Khurmi Example 12.2)
> Design a sleeve and cotter joint for a tensile load of 60 kN. All parts of the same material: $\sigma_t = 60$ MPa, $\tau = 70$ MPa, $\sigma_c = 125$ MPa. *(Khurmi Ch. 12, pp. 442-443)*
>
> **1. Rod diameter**
>
> $60\,000 = (\pi/4)\,d^2(60) = 47.12\,d^2$
>
> $d = 35.7$ mm; use **36 mm**
>
> **2. Enlarged end and cotter thickness ($t = d_2/4$)**
>
> $60\,000 = [(\pi/4) - 1/4]\,d_2^2\,(60) = 32.12\,d_2^2$
>
> $d_2 = 43.2$ mm; use **44 mm**; $t = 11$ mm
>
> **Crushing check:** $\sigma_c = 60\,000/(44 \times 11) = 124$ MPa < 125 MPa, safe.
>
> **3. Sleeve outside diameter**
>
> $60\,000/60 = 0.7854(d_1^2 - 44^2) - 11(d_1 - 44)$
>
> $d_1^2 - 14\,d_1 - 2593 = 0$
>
> $d_1 = 58.4$ mm; use **60 mm**
>
> **4. Cotter width:** $b = 60\,000/(2 \times 11 \times 70) = 38.96$; use **40 mm**
>
> **5. Distance $a$:** $a = 60\,000/(2 \times 44 \times 70) = 9.74$; use **10 mm**
>
> **6. Distance $c$:** $c = 60\,000/[2(60 - 44)(70)] = 26.8$; use **28 mm**
>
> > [!success] Answer
> > $d = 36$, $d_2 = 44$, $t = 11$, $d_1 = 60$, $b = 40$, $a = 10$, $c = 28$ (mm).

## 4. Gib and cotter joints

> [!info] Gib
> A **gib** is a piece of mild steel of **the same thickness and taper as the cotter**, placed beside it.
>
> *(Khurmi Ch. 12, p. 444)*

**Why a gib.** At the strap end (big end) of a connecting rod, a cotter driven alone rubs on the ends of the slots and **springs the two sides of the strap apart**. A gib hooks over the strap and holds its sides together. It also gives the cotter a larger bearing surface, so the cotter is less likely to slacken back, and it allows parallel holes. *(Khurmi Ch. 12, p. 444)*

![[14.9-04-gib-and-cotter-variants.png|520]]
*(a) Cotter without gib spreads the strap; (b) one gib with a cotter tapered on one side; (c) two gibs with a cotter tapered on both sides. Khurmi Fig. 12.11, p. 444.*

- One gib: the cotter is tapered on **one side**, and the gib is always on the **outside**.
- Two gibs: the cotter is tapered on **both sides**.
- A small set screw through the rod, jammed against the cotter, is sometimes added to stop loosening.

*(Khurmi Ch. 12, p. 444)*

![[14.9-05-gib-cotter-strap-end.png|520]]
*Gib and cotter joint for the strap end of a connecting rod. Khurmi Fig. 12.12, p. 444.*

**Strap end proportions.** Strap width $B_1 = d$ (the rod diameter next to the strap); cotter thickness $t = B_1/4$; gib thickness, gib head height and length all equal $t$. *(Khurmi Ch. 12, p. 445)*

**Strap in tension** (no oil hole): $P = 2B_1 t_1\sigma_t$ gives the strap thickness $t_1$ at its thinnest part. At the cotter, the thickness $t_3$ is increased so that the area through the slot is not less: $2t_3(B_1 - t) = 2t_1 B_1$. *(Khurmi Ch. 12, p. 445)* The cotter and gib together are in double shear, $P = 2Bt\tau$, which gives their total width $B$.

The same arrangement joins **square rods** (Khurmi Fig. 12.13): the strap is on one rod and the gib and cotter pass through the other.

![[14.9-06-gib-cotter-square-rods.png|500]]
*Gib and cotter joint for square rods. Khurmi Fig. 12.13, p. 447.*

## 5. Knuckle joint

> [!info] Knuckle joint
> A **knuckle joint** connects two rods under **tensile** load when a small **angular movement** between them is needed. One rod ends in an **eye**, the other in a **fork** (double eye); a **knuckle pin** passes through both and is held by a collar and taper pin or a split pin.
>
> Uses: tie rods of roof trusses, valve rods, links of suspension bridges, levers, the link of a bicycle chain, tension links of cranes.
>
> *(Khurmi Ch. 12, p. 456)*

![[14.9-07-knuckle-joint.png|520]]
*Knuckle joint, two views: single eye (rod end), double eye (fork), knuckle pin with collar and split pin. Khurmi Fig. 12.16, p. 456.*

### 5.1 Empirical proportions

| Part | Proportion (rod diameter $d$) |
|---|---|
| Knuckle pin diameter $d_1$ | $d$ |
| Outer diameter of eye $d_2$ | $2\,d$ |
| Pin head and collar diameter $d_3$ | $1.5\,d$ |
| Thickness of single eye $t$ | $1.25\,d$ |
| Thickness of each fork $t_1$ | $0.75\,d$ |
| Thickness of pin head $t_2$ | $0.5\,d$ |

*(Khurmi Ch. 12, pp. 456-457)*

> [!tip] Quick fact
> Knuckle joint: pin diameter = rod diameter; eye outer diameter = 2d; single eye 1.25d thick; each fork 0.75d.

### 5.2 Modes of failure

Assumed: no stress concentration and uniform load on every part, so the strengths are approximate. *(Khurmi Ch. 12, p. 457)*

| # | Failure | Equation |
|---|---|---|
| 1 | Solid rod in tension | $P = \frac{\pi}{4}d^2\sigma_t$ |
| 2 | Pin in **double shear** | $P = 2\cdot\frac{\pi}{4}d_1^2\,\tau$ |
| 3 | Single eye in tension | $P = (d_2 - d_1)\,t\,\sigma_t$ |
| 4 | Single eye in shear | $P = (d_2 - d_1)\,t\,\tau$ |
| 5 | Single eye in crushing | $P = d_1 t\,\sigma_c$ |
| 6 | Fork in tension | $P = (d_2 - d_1)\,2t_1\,\sigma_t$ |
| 7 | Fork in shear | $P = (d_2 - d_1)\,2t_1\,\tau$ |
| 8 | Fork in crushing | $P = d_1\,2t_1\,\sigma_c$ |

*(Khurmi Ch. 12, pp. 457-459)*

**Pin in bending.** The pin is loose in the fork to allow the angular movement, so it bends as well as shears. With the load uniform over the eye and triangular over each fork (resultant $P/2$ at $t_1/3$ from the inner face): *(Khurmi Ch. 12, p. 458)*

$$M = \frac{P}{2}\left(\frac{t_1}{3} + \frac{t}{4}\right) \qquad \sigma_b = \frac{M}{\frac{\pi}{32}d_1^3}$$

![[14.9-08-knuckle-pin-load.png|320]]
*Load on the knuckle pin: uniform P over the eye thickness t, triangular P/2 over each fork t1. Khurmi Fig. 12.17, p. 458.*

The equations show the fork could be half the eye thickness ($t_1 = t/2$). In practice **$t_1 > t/2$**, to stop the forks spreading and bending the pin further. *(Khurmi Ch. 12, p. 459)*

**Design procedure** *(Khurmi Ch. 12, pp. 459-460)*:

1. Rod diameter from tension.
2. Pin diameter from double shear; it comes out smaller than $d$, so **take $d_1 = d$**, which leaves a margin for bending.
3. Other dimensions from the empirical proportions.
4. Check every induced stress; enlarge the dimension of any part that is over-stressed.

> [!example] Worked Example 3. Knuckle joint for 150 kN (Khurmi Example 12.7)
> Design a knuckle joint to transmit 150 kN. Design stresses: 75 MPa tension, 60 MPa shear, 150 MPa compression. *(Khurmi Ch. 12, pp. 460-461)*
>
> **1. Rod diameter**
>
> $150\,000 = (\pi/4)\,d^2\,(75) = 58.9\,d^2$
>
> $d = 50.5$ mm; use **52 mm**
>
> **Proportions**
>
> $d_1 = 52$; $d_2 = 104$; $d_3 = 78$; $t = 65$; $t_1 = 39$, use 40; $t_2 = 26$ (mm)
>
> **2. Pin in double shear**
>
> $\tau = 150\,000/[2(\pi/4)(52)^2] = 150\,000/4248 = 35.3$ MPa
>
> **3, 4, 5. Single eye in tension, shear and crushing**
>
> $(d_2 - d_1)t = (104 - 52)(65) = 3380$ mm²; $d_1 t = 52 \times 65 = 3380$ mm²
>
> $\sigma_t = \tau = \sigma_c = 150\,000/3380 = 44.4$ MPa
>
> **6, 7, 8. Fork in tension, shear and crushing**
>
> $(d_2 - d_1)(2t_1) = 52 \times 80 = 4160$ mm²; $d_1(2t_1) = 4160$ mm²
>
> $\sigma_t = \tau = \sigma_c = 150\,000/4160 = 36.1$ MPa
>
> > [!success] Answer
> > Rod and pin 52 mm, eye 104 mm outer diameter and 65 mm thick, forks 40 mm thick. All induced stresses (35.3 to 44.4 MPa) are below the permissible values, so the joint is safe.

> [!question] Theory check: is the pin safe in bending?
> Khurmi's procedure does not check the pin in bending in this example. Applying his own bending relation: $M = (150\,000/2)(40/3 + 65/4) = 2.219 \times 10^6$ N·mm and $\sigma_b = 2.219 \times 10^6/[(\pi/32)(52)^3] = 160.7$ MPa, about twice the 75 MPa allowed. The triangular-load model is pessimistic for a closely fitted pin, which is why the book relies on the empirical $d_1 = d$; other texts (Bhandari, Shigley-type practice) size the pin by bending and get a larger pin. This check is outside context from the same formula, not a printed result.

> [!example] Worked Example 4. Knuckle joint for a tie rod (Khurmi Example 12.8)
> Design a knuckle joint for a tie rod to sustain a maximum pull of 70 kN. Ultimate tearing strength of the rod 420 MPa; ultimate shear strength of the pin 396 MPa (its tensile strength, 510 MPa, is not needed); factor of safety 6. *(Khurmi Ch. 12, pp. 461-462)*
>
> **Permissible stresses**
>
> $\sigma_t = 420/6 = 70$ MPa; $\tau = 396/6 = 66$ MPa
>
> **Rod**
>
> $70\,000 = (\pi/4)\,d^2\,(70) = 55.0\,d^2$
>
> $d = 35.7$ mm; use **36 mm**
>
> **Proportions**
>
> $d_1 = 36$; $d_2 = 72$; $d_3 = 54$; $t = 45$; $t_1 = 27$ (mm)
>
> **Checks**
>
> Pin, double shear: $\tau = 70\,000/[2(\pi/4)(36)^2] = 34.4$ MPa
>
> Eye, tension: $\sigma_t = 70\,000/[(72 - 36)(45)] = 43.2$ MPa
>
> Fork, tension: $\sigma_t = 70\,000/[(72 - 36)(2)(27)] = 36.0$ MPa
>
> > [!success] Answer
> > Rod and pin 36 mm; all stresses below 70 MPa and 66 MPa, so the joint is safe.

## 6. Turnbuckle (adjustable screwed joint)

A **turnbuckle** joins two round tie rods, one with a **right-hand** and one with a **left-hand** thread, screwed into a **coupler**. Turning the coupler draws both rods in (or out) at once, so the length and the tension can be adjusted. The coupler is hexagonal or rectangular in the middle for a spanner, or has a hole for a bar; the aircraft form is hollow to save weight. *(Khurmi Ch. 12, p. 463)*

![[14.9-09-turnbuckle.png|520]]
*Turnbuckle: coupler, coupler nuts, left- and right-hand threaded rods. Khurmi Fig. 12.19, p. 463.*

**Design load.** Tightening adds a torsional shear stress in the threaded rod. With the usual values $\tan\alpha = 0.03$, $\tan\phi = 0.2$ and $d_p = 1.08\,d_c$, the shear stress comes out as $\tau = \sigma_t/2$, and the maximum principal stress is *(Khurmi Ch. 12, pp. 463-464)*

$$\sigma_{t(\max)} = \frac{\sigma_t}{2} + \frac{1}{2}\sqrt{\sigma_t^2 + 4\tau^2} = 1.207\,\sigma_t$$

Allowing for a higher coefficient of friction, the threaded parts are designed for **$P_d = 1.3P$**.

| Part | Equation or proportion |
|---|---|
| Rod core diameter | $P_d = \frac{\pi}{4}d_c^2\sigma_t$; nominal $d$ from the coarse-thread table |
| Coupler nut length | $P_d = \pi d_c\,l\,\tau$; in practice $l = d$ to $1.25d$ (steel), $1.5d$ to $2d$ (cast iron) |
| Thread crushing check | $P_d = \frac{\pi}{4}(d^2 - d_c^2)\,n\,l\,\sigma_c$, $n$ threads per mm |
| Coupler nut outside diameter | $P = \frac{\pi}{4}(D^2 - d^2)\sigma_t$; in practice $1.25d$ to $1.5d$ |
| Coupler outside diameter | $P = \frac{\pi}{4}(D_2^2 - D_1^2)\sigma_t$, $D_1 = d + 6$ mm; in practice $1.5d$ to $1.7d$ |
| Coupler length between nuts | $L = 6d$ |
| Coupler thickness, nut thickness | $0.75d$, $0.5d$ |

*(Khurmi Ch. 12, pp. 464-465)*

> [!example] Worked Example 5. Turnbuckle for a roof-truss tie rod (Khurmi Example 12.9, first steps)
> The pull in the tie rod of a roof truss is 50 kN. Permissible stresses: 75 MPa tension, 37.5 MPa shear, 90 MPa crushing. *(Khurmi Ch. 12, p. 466)*
>
> **Design load**
>
> $P_d = 1.3 \times 50 = 65$ kN
>
> **Core diameter**
>
> $65\,000 = (\pi/4)\,d_c^2\,(75) = 58.9\,d_c^2$
>
> $d_c = 33.2$ mm; coarse series M39 has $d_c = 34.093$ mm, so $d = 39$ mm
>
> **Coupler nut length by shear**
>
> $l = 65\,000/(\pi \times 34.093 \times 37.5) = 16.2$ mm; the practical rule $l = d$ governs: **$l = 39$ mm**
>
> **Crushing check** (pitch 4 mm, $n = 0.25$ per mm)
>
> $\sigma_c = 65\,000/[(\pi/4)(39^2 - 34.093^2)(0.25)(39)] = 23.7$ MPa < 90 MPa
>
> > [!success] Answer
> > Rod M39; coupler nut 39 mm long; thread crushing stress 23.7 MPa, safe.

## 7. Self-checks

> [!question]- 1. In a socket and spigot joint, why does the spigot need a collar?
> > [!success]- Answer
> > The load reverses. In tension the cotter carries it; in compression the spigot would simply slide into the socket, so the collar on the spigot bears on the end of the socket and carries the thrust.

> [!question]- 2. Why is the area for "spigot in tension across the slot" $\frac{\pi}{4}d_2^2 - d_2 t$ rather than $\frac{\pi}{4}d_2^2$?
> > [!success]- Answer
> > The slot for the cotter, $t$ wide, is cut right across the spigot diameter $d_2$, removing an area $d_2 t$ from the section. That reduced section is the weakest place in the spigot.

> [!question]- 3. In Example 12.1, $d_2 = 34$ mm satisfied tension. Why was 40 mm used?
> > [!success]- Answer
> > The crushing stress on $d_2 t$ came out 103.8 MPa against 90 MPa allowed. Sizing by crushing gave 36.5 mm, rounded to 40 mm. A tension design must always be checked in crushing.

> [!question]- 4. What does a gib prevent in a strap-end joint?
> > [!success]- Answer
> > The friction of a cotter driven alone springs the two sides of the strap apart. The gib holds the strap sides together, gives a larger bearing surface and reduces slackening of the cotter.

> [!question]- 5. Why is the knuckle pin made equal to the rod diameter even though shear alone needs a smaller pin?
> > [!success]- Answer
> > The pin is a loose fit in the fork to allow rotation, so it bends as well as shears. Making $d_1 = d$ leaves a margin for the bending stress that the double-shear equation ignores.

> [!question]- 6. Why does a turnbuckle use a design load of 1.3P?
> > [!success]- Answer
> > Tightening twists the threaded rod. With typical friction the combined maximum principal stress is about 1.21 times the direct stress; 1.3 leaves room for a higher coefficient of friction.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Cotter width or thickness from shear**
- **Spot it:** "cotter", "width of cotter", "shear stress in the cotter".
- **3-Minute Steps:** 1) Double shear: $P = 2bt\tau$. 2) If $t$ is not given, $t = d_2/4$ or $0.31d$. 3) Solve.
- **Traps & conventions:** single shear ($P = bt\tau$) halves the answer; the board always intends double shear for a through cotter.
- **Sanity check:** $b$ comes out near $1.2d$ to $1.6d$.

**Pattern 2. Spigot diameter across the slot**
- **Spot it:** "weakest section", "across the slot", "spigot diameter".
- **3-Minute Steps:** 1) $P = (\frac{\pi}{4}d_2^2 - d_2 t)\sigma_t$. 2) With $t = d_2/4$: $P = 0.5354\,d_2^2\sigma_t$. 3) Check crushing $P/(d_2 t) \le \sigma_c$.
- **Traps & conventions:** forgetting to subtract the slot; forgetting the crushing check.
- **Sanity check:** $d_2 \approx 1.2d$.

**Pattern 3. Knuckle pin and eye stresses**
- **Spot it:** "knuckle joint", "pin", "fork", "eye".
- **3-Minute Steps:** 1) Rod from tension. 2) Pin double shear: $\tau = 2P/(\pi d_1^2)$. 3) Eye: $(d_2 - d_1)t$; fork: $(d_2 - d_1)2t_1$; crushing $d_1 t$ and $2 d_1 t_1$.
- **Traps & conventions:** single shear for the pin; using $d_2 t$ instead of $(d_2 - d_1)t$. Some board solutions take the eye in double shear; follow the stated method.
- **Sanity check:** fork stresses are lower than eye stresses when $2t_1 > t$.

**Pattern 4. Turnbuckle or tie-rod thread size**
- **Spot it:** "turnbuckle", "adjustable screwed joint", "tie rod".
- **3-Minute Steps:** 1) $P_d = 1.3P$. 2) $d_c = \sqrt{4P_d/(\pi\sigma_t)}$. 3) Next coarse thread up. 4) Nut length $l = P_d/(\pi d_c\tau)$, but not less than $d$.
- **Traps & conventions:** using $P$ instead of $1.3P$; using the nominal instead of the core diameter.
- **Sanity check:** $d_c/d \approx 0.85$ for coarse metric threads.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Rod in tension | $P = \frac{\pi}{4}d^2\sigma_t$ |
| Spigot across slot | $P = (\frac{\pi}{4}d_2^2 - d_2 t)\sigma_t$ |
| Crushing of rod or cotter | $P = d_2 t\sigma_c$ |
| Socket across slot | $P = [\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t]\sigma_t$ |
| Cotter in double shear | $P = 2bt\tau$ |
| Socket collar crushing | $P = (d_4 - d_2)t\sigma_c$ |
| Socket end double shear | $P = 2(d_4 - d_2)c\,\tau$ |
| Rod end double shear | $P = 2ad_2\tau$ |
| Spigot collar crushing | $P = \frac{\pi}{4}(d_3^2 - d_2^2)\sigma_c$ |
| Spigot collar shear | $P = \pi d_2 t_1\tau$ |
| Cotter bending | $\sigma_b = P(d_4 + 0.5d_2)/(2tb^2)$ |
| Sleeve across slot | $P = [\frac{\pi}{4}(d_1^2 - d_2^2) - (d_1 - d_2)t]\sigma_t$ |
| Sleeve end double shear | $P = 2(d_1 - d_2)c\,\tau$ |
| Strap in tension (gib joint) | $P = 2B_1 t_1\sigma_t$; $t_3(B_1 - t) = t_1 B_1$ |
| Knuckle pin double shear | $P = 2(\frac{\pi}{4})d_1^2\tau$ |
| Knuckle eye | $P = (d_2 - d_1)t\,\sigma_t$ (or $\tau$); $P = d_1 t\sigma_c$ |
| Knuckle fork | $P = (d_2 - d_1)2t_1\sigma_t$ (or $\tau$); $P = 2d_1 t_1\sigma_c$ |
| Knuckle pin bending | $M = \frac{P}{2}(\frac{t_1}{3} + \frac{t}{4})$; $\sigma_b = 32M/(\pi d_1^3)$ |
| Turnbuckle design load | $P_d = 1.3P$ |
| Turnbuckle rod | $P_d = \frac{\pi}{4}d_c^2\sigma_t$ |
| Coupler nut length | $P_d = \pi d_c l\tau$ |
| Socket-spigot proportions | $d_1 = 1.75d$, $d_2 = 1.21d$, $d_3 = 1.5d$, $d_4 = 2.4d$, $a = c = 0.75d$, $b = 1.3d$, $t = 0.31d$, $t_1 = 0.45d$, $l = 4d$ |
| Knuckle proportions | $d_1 = d$, $d_2 = 2d$, $d_3 = 1.5d$, $t = 1.25d$, $t_1 = 0.75d$, $t_2 = 0.5d$ |
| Steel allowables (Khurmi) | $\tau = 0.8\sigma_t$; $\sigma_c = 2\sigma_t$ |

## Appendix B. Board traps

1. **Cotter in double shear**: $2bt$, not $bt$.
2. **Slot area subtracted** from the spigot and socket sections.
3. **Crushing check** after every tension sizing; it often governs $d_2$.
4. **Cotter thickness** $t = d_2/4$, not $d/4$.
5. **Knuckle pin in double shear**: $2 \times \frac{\pi}{4}d_1^2$.
6. **Eye area** is $(d_2 - d_1)t$, the ring minus the hole, not $d_2 t$.
7. **Fork area** uses both legs: $2t_1$.
8. **Pin diameter** is set equal to the rod diameter even if shear allows smaller.
9. **Taper** 1 in 48 to 1 in 24; steeper needs a locking device.
10. **Draw** of a cotter: 2 to 3 mm.
11. **Turnbuckle**: design on $1.3P$ and on the **core** diameter.
12. **Coupler nut length**: the larger of the shear result and the practical $d$ to $1.25d$.
13. **Gib** has the same thickness and taper as the cotter; with one gib it sits on the outside.

## Appendix C. Source index

Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 12. Printed pages are the book's own; the PDF page is 20 higher.

| Printed page | Book content | Pack section |
|---|---|---|
| 431 | 12.1 Introduction: cotter, taper, uses | 1 |
| 432 | 12.2 types; 12.3 socket and spigot; Fig. 12.1; symbols | 1, 2 |
| 433-435 | 12.4 modes of failure 1 to 10; Figs. 12.2 to 12.7 | 2.1 |
| 435-436 | Cotter bending; Fig. 12.8; rules; proportions | 2.2, 2.3 |
| 436-439 | Example 12.1 | 2.4 |
| 439 | 12.5 sleeve and cotter joint; Fig. 12.9; proportions | 3 |
| 440-442 | 12.6 sleeve joint failure modes | 3 |
| 442-443 | Example 12.2 | 3 |
| 443-444 | 12.7 gib and cotter joint; Figs. 12.10, 12.11 | 4 |
| 444-446 | 12.8 strap-end design; Fig. 12.12 | 4 |
| 446-447 | Example 12.3 (connecting rod big end) | not used (same equations as Section 4) |
| 447-449 | 12.9 square rods; Fig. 12.13; Example 12.4 | 4 (figure and description) |
| 450-455 | 12.10, 12.11 piston rod to crosshead, cotter foundation bolt; Examples 12.5, 12.6 | not used (special applications of Section 2) |
| 455-456 | 12.12 knuckle joint; Fig. 12.16 | 5 |
| 456-457 | 12.13 proportions | 5.1 |
| 457-459 | 12.14 failure modes; Fig. 12.17 | 5.2 |
| 459-460 | 12.15 design procedure | 5.2 |
| 460-461 | Example 12.7 | 5.2 |
| 461-462 | Example 12.8 | 5.2 |
| 462-465 | 12.16, 12.17 turnbuckle; Figs. 12.18, 12.19 | 6 |
| 466-468 | Example 12.9 | 6 (first steps) |
| 468-470 | Exercises, questions, objective questions | not used (chapter-end questions) |
