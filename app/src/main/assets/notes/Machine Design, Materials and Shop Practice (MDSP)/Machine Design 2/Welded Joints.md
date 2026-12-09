---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Welded & riveted joints"
subtopic:
  - Welded & riveted joints
concepts:
  - welded versus riveted joints
  - fusion, thermit, gas, arc and forge welding
  - fillet (lap) and butt joints
  - weld symbols and AWS electrode codes
  - throat thickness and throat area
  - transverse and parallel fillet welds
  - circular and long fillet welds in torsion and bending
  - plane of maximum shear in fillet welds
  - butt weld strength and stress concentration in fatigue
  - axially loaded unsymmetrical sections
  - eccentrically loaded welded joints (bending and twist)
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 10 Welded Joints, pp. 341-376"
  - "Agerico U. Llovido, PME, Machine Design Reviewer (Lecture, Rev. 0, 2012), Sec. T Welded Joints, pp. 85-89"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - joints
semester: 4th Year - 2nd Semester
needs:
  - "[[Combined Loadings and Thin-Walled Pressure Vessels]]"
  - "[[Advanced Joining and Welding Processes]]"
---
# Welded Joints

> [!abstract] Overview
> - **Section 1** compares welded joints with riveted joints and summarizes the welding processes and electrode codes used in machine design.
> - **Section 2** classifies lap (fillet), butt, corner, edge, T, plug, and tack joints and explains standard welding symbols.
> - **Section 3** derives fillet-weld throat thickness ($t = 0.707s$) and sizes transverse and parallel fillets for static and fatigue loads (Khurmi Examples 10.1, 10.4, 10.5, and 10.6).
> - **Section 4** develops circular and long fillet welds under torsion and bending (Examples 10.2 and 10.3) and derives the plane of maximum shear in a T-fillet (Example 10.7).
> - **Section 5** covers butt-weld strength, minimum weld sizes, allowable stresses, and fatigue stress concentration factors.
> - **Section 6** balances parallel weld lengths on axially loaded unsymmetrical sections such as angles (Example 10.8).
> - **Section 7** treats eccentrically loaded welded joints in out-of-plane bending and in-plane twist (Examples 10.9, 10.10, 10.11, and 10.13).
> - **Section 8 and Appendices** provide seven folded self-checks, the 3-Minute Solving Guide, Formula Sheet, Board Traps, and Source Index.

**Sources.** Primary text is R.S. Khurmi and J.K. Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 10, cited as *(Khurmi Ch. 10, p. n)* with printed page numbers. Example numbers match the book. Board-review terminology, electrode codes, and alternate notation are checked against Agerico U. Llovido, PME, *Machine Design Reviewer* (2012), Section T, cited as *(Llovido Sec. T, p. n)*.

**How to read this pack.** Almost every calculation in welded-joint design rests on one geometric fact: the weakest cross-section of an equal-leg fillet weld is its $45^\circ$ **throat**, $t = 0.707s$. Every load capacity is simply allowable stress times throat area. Sections 3 and 7 carry most board problems; Section 7 is the welded counterpart of the eccentric riveted bracket in [[Riveted Joints]].

**Assumed background.** Stress superposition, principal stress, and maximum shear stress under combined bending and shear come from [[Combined Loadings and Thin-Walled Pressure Vessels]] and [[Introduction to Machine Design]]. Process physics, metallurgy, Heat-Affected Zone (HAZ) behavior, and Non-Destructive Testing (NDT) are developed in [[Advanced Joining and Welding Processes]]; this pack summarizes only the process distinctions that govern joint design and board questions, then focuses on stress sizing.

## 1. Welded joints and welding processes

Picture two heavy steel plates forming a crane runway girder or a pump skid frame. Instead of drilling rows of holes, adding cover straps, and driving hot rivets, a fabricator brings the steel edges together, melts a narrow strip of metal along the seam with an electric arc or gas flame, and lets the molten pool solidify into one continuous piece of steel. The finished weld bead locks the plates rigidly together without cutting away any net plate area, though localized melting and rapid cooling can warp thin plates, lock in residual tension, or crack brittle alloys if the procedure is poorly controlled.

> [!info] Welded joint
> A **welded joint** is a permanent joint made by fusing the edges of two parts, with or without applied pressure and filler material. Heat is supplied by burning fuel gas (gas welding) or by an electric arc (arc welding, which is faster and far more common in structural and machine fabrication).
>
> *(Khurmi Ch. 10, p. 341; Llovido Sec. T, p. 85)*

Welding serves both primary fabrication (replacing castings, forgings, bolted brackets, and riveted seams) and maintenance repair (closing cracks and rebuilding broken gear teeth or worn bearing surfaces) *(Khurmi Ch. 10, p. 341)*.

> [!tip] Quick fact
> A welded joint can reach **100% joint efficiency** because no material is punched or drilled out of the tension member. Riveted joints always lose cross-section at the rivet holes so their efficiency stays below 100%. *(Khurmi Ch. 10, p. 342)*

**Advantages over riveted joints** *(Khurmi Ch. 10, p. 342)*:
- Lighter structures because gusset plates and cover straps are eliminated.
- Joint efficiency up to 100%, with weld metal strength often matching the parent plate.
- Tension members suffer no net-area loss from drilled or punched holes.
- Smooth exterior appearance, easy field alterations, and rapid execution.
- Rigid connections that can reach tight corners and join awkward profiles such as cylindrical pipes.

**Disadvantages** *(Khurmi Ch. 10, p. 342)*:
- Uneven heating and cooling distort parts and leave **residual stresses** locked in the metal.
- If the joint cannot expand and contract freely during cooling, shrinkage cracks can form.
- Quality depends heavily on skilled welders and close supervision.
- Internal defects are harder to inspect than visible rivet heads and require NDT methods covered in [[Advanced Joining and Welding Processes]].

### 1.1 Welding processes in machine design

For full heat-input equations, polarity rules, and metallurgy, see [[Advanced Joining and Welding Processes]]. Machine-design problems group processes into two families based on whether pressure is applied *(Khurmi Ch. 10, pp. 342-344; Llovido Sec. T, pp. 85, 88-89)*:

1. **Fusion welding** uses heat alone so molten metal from the parent parts or a filler rod solidifies into the joint.
   - **Thermit welding** ignites a mixture of iron oxide and aluminium powder (thermit) and reduces the oxide to molten iron, which is poured into a mould around the joint. Because the entire joint is molten at once and cools almost uniformly, residual stresses stay small. Used for railway rails, locomotive frames, stern frames, broken gear teeth, and roll necks.
   - **Gas welding** applies an oxy-acetylene or oxy-hydrogen torch flame to melt the prepared edges while feeding a filler rod and flux to float out slag. Heat input is slower and more spread out than an arc, so gas welding suits **thin plates and sheet metal**.
   - **Electric arc welding** strikes an arc between an electrode and the base metal to melt a local pool. Arc blast pushes molten metal slightly outward and leaves a small depression called the **arc crater**. In **unshielded** arc welding (bare electrode), molten steel absorbs oxygen and nitrogen from air, which cuts strength, ductility, and corrosion resistance. **Shielded** arc welding uses a coated electrode whose burning coating wraps the arc stream in protective gas and covers the cooling bead with slag.
   - **Submerged arc welding (SAW)** blankets the arc under granular flux while feeding bare wire automatically; **atomic-hydrogen welding** uses an arc to split hydrogen molecules into atoms that recombine on the work surface to release intense heat *(Llovido Sec. T, p. 88)*.
2. **Forge welding** combines heat and mechanical pressure: parts are heated to a plastic state and hammered or pressed together. **Electric resistance welding** (spot, seam, projection, upset, and flash welding) belongs to this family because electrical resistance heats the interface while electrodes apply clamping pressure *(Khurmi Ch. 10, p. 343; Llovido Sec. T, pp. 85, 88)*.

![[15.3-01-shielded-arc-welding.webp|400]]
*Fig. 10.1. Shielded electric arc welding: the burning electrode coating produces a gas shield around the arc stream and a protective slag layer over the solidifying weld. (Khurmi Ch. 10, p. 343)*

> [!tip] Quick fact
> **AWS/ASTM steel electrode code (for example, E6010):** `E` stands for electrode, the first two (or three) digits (`60`) give the minimum tensile strength in **ksi** ($60\text{ ksi} = 60{,}000\text{ psi}$), and the last two digits specify welding position, current polarity, and flux coating type. *(Llovido Sec. T, p. 89)*

## 2. Types of welded joints and weld symbols

When two steel plates meet in a real assembly, the joint geometry dictates both how the welder reaches the seam and how load flows across the metal. Overlapping two plates and running a triangular bead in the corner requires zero edge machining and speeds up fabrication of structural brackets and lap seams. Placing plates edge to edge in one plane eliminates load eccentricity, which is essential for pressure-vessel shells and tension ties, though thick plates must be bevelled first so the arc can melt all the way to the root.

> [!info] Lap (fillet) joint and butt joint
> A **lap (fillet) joint** overlaps two plates and welds along the exposed edges with a roughly right-triangular weld cross-section. Its three main forms are **single transverse**, **double transverse**, and **parallel** fillet joints.
>
> A **butt joint** places the plates edge to edge in the same plane. Below **5 mm** thickness, square edges need no bevelling; from **5 mm to 12.5 mm** (and thicker), edges are bevelled into a **V** or **U** groove so the arc can penetrate the full depth. Standard forms are square, single-V, single-U, double-V, and double-U butt joints.
>
> *(Khurmi Ch. 10, pp. 344-345)*

A **single transverse fillet** carries an important mechanical drawback: the unwelded overlap edge is free to **buckle or warp** under tension because the load path steps from one plate plane to the other. Adding a second transverse fillet on the opposite edge (double transverse) or welding the side edges (parallel fillets) suppresses this bending *(Khurmi Ch. 10, p. 344)*.

![[15.3-02-fillet-joint-types.webp|520]]
*Fig. 10.2. Lap (fillet) joints: single transverse, double transverse, and parallel fillet configurations. (Khurmi Ch. 10, p. 344)*

![[15.3-03-butt-joint-types.webp|520]]
*Fig. 10.3. Butt joint edge preparations: square, single-V, single-U, double-V, and double-U grooves. (Khurmi Ch. 10, p. 344)*

Other standard joint geometries include **corner**, **edge**, and **T-joints** (Fig. 10.4), along with specialty shop welds *(Khurmi Ch. 10, p. 345; Llovido Sec. T, p. 88)*:
- **Plug weld:** fills a hole cut through one overlapping plate so the weld metal fuses to the plate beneath.
- **Spot weld:** a circular resistance weld formed between two copper electrodes pressing thin sheets together.
- **Intermittent weld:** short weld segments spaced along a seam where continuous sealing is unnecessary.
- **Tack weld:** light, short temporary welds placed solely to hold parts in alignment before making the main weld.

![[15.3-04-other-joint-types.webp|440]]
*Fig. 10.4. Corner, edge, and T-joints used in frames and box sections. (Khurmi Ch. 10, p. 345)*

> [!tip] Quick fact
> **Why edges are bevelled above 5 mm:** An un-bevelled square butt joint above 5 mm prevents the arc from reaching the root and leaves an unfused internal crack. Double-V and double-U grooves are used on thick plates because they cut filler-metal volume roughly in half compared with a single-V groove and balance shrinkage distortion on both faces. *(Khurmi Ch. 10, p. 344)*

### 2.1 Standard welding symbols

Engineering drawings specify welds using eight standard elements under IS 813 (and AWS A2.4): **reference line**, **arrow**, **basic weld symbol**, **dimensions and other data**, **supplementary symbols**, **finish symbols**, **tail**, and **specification or process** *(Khurmi Ch. 10, pp. 345-348)*.

The **arrow** points to the joint. Any basic weld symbol placed **below** the reference line means weld on the **arrow side**; a symbol placed **above** the reference line means weld on the **other side**; symbols on both sides mean weld both sides. A small circle at the bend of the arrow means **weld all around**; a solid black flag means **field weld** (done on site rather than in the shop). Process or electrode codes go in the **tail**, which is omitted when the drawing carries no special specification.

![[15.3-05-basic-weld-symbols.webp|480]]
*Table 10.1. Basic weld symbols for fillet, square butt, V, U, and bevel butt joints. (Khurmi Ch. 10, p. 346)*

![[15.3-06-welding-symbol-locations.webp|500]]
*Fig. 10.5. Standard locations of the elements of a welding symbol on a drawing. (Khurmi Ch. 10, p. 348)*

## 3. Strength of fillet welds

### 3.1 Throat thickness and throat area

Zoom in on a fillet weld sitting in the $90^\circ$ corner between two overlapping plates. Ideally, the weld bead forms a $45^\circ$ right isosceles triangle $ABC$ whose two equal sides along the plates are each called the **leg** or **weld size** $s$. If you pull the plates apart, the crack does not slice along the full leg $s$; it cuts across the shortest path from the corner root $B$ straight to the outer hypotenuse $AC$. That perpendicular distance $BD$ is the **throat thickness** $t$, and because it is the narrowest section of the weld, it carries the highest stress.

![[15.3-08-fillet-weld-throat.webp|380]]
*Fig. 10.7. Enlarged cross-section of a fillet weld showing leg size $s$, $45^\circ$ throat thickness $t = BD$, and outer reinforcement. (Khurmi Ch. 10, p. 349)*

By right-triangle geometry on $\triangle ABC$ *(Khurmi Ch. 10, p. 349)*:

$$t = s\sin 45^\circ = 0.707\,s$$

For a fillet bead of effective length $l$, the resisting **throat area** is:

$$A = t\,l = 0.707\,s\,l$$

Because weld metal can contain slag inclusions or gas blowholes that make it slightly weaker than rolled parent plate, fabricators deposit extra convex metal outside the hypotenuse called **reinforcement** (about 10% of plate thickness). For reinforced fillets, Khurmi notes that the throat is sometimes taken as $0.85t$, though standard design problems use the flush triangle $t = 0.707s$ unless stated otherwise *(Khurmi Ch. 10, p. 349)*.

> [!tip] Quick fact
> Always multiply leg size $s$ by $0.707$ to get throat thickness $t$. Some Philippine board reviewers (such as Llovido) write the leg as $b$ instead of $s$ so $t = b\cos 45^\circ = 0.707\,b$.[^llovido-b-notation] *(Khurmi Ch. 10, p. 349; Llovido Sec. T, p. 86)*

### 3.2 Transverse and parallel fillet welds

In standard machine-design practice, **transverse fillets** (bead axis perpendicular to the pull $P$) are designed for **tension** using allowable tensile stress $\sigma_t$, while **parallel fillets** (bead axis parallel to $P$) are designed for **shear** using allowable shear stress $\tau$ *(Khurmi Ch. 10, pp. 349-350)*. Each formula is simply allowable stress multiplied by total throat area:

| Fillet weld arrangement | Governing strength equation | Basis |
|---|---|---|
| Single transverse fillet | $P = 0.707\,s\,l\,\sigma_t$ | 1 bead in tension |
| Double transverse fillet | $P = 1.414\,s\,l\,\sigma_t$ | 2 equal beads in tension |
| Single parallel fillet | $P = 0.707\,s\,l\,\tau$ | 1 bead in shear |
| Double parallel fillet | $P = 1.414\,s\,l\,\tau$ | 2 equal beads in shear |
| Single transverse + double parallel | $P = 0.707\,s\,l_1\,\sigma_t + 1.414\,s\,l_2\,\tau$ | Combined load sharing |

**Start-and-stop allowance (12.5 mm):** When a welder strikes an arc at the start of a bead and breaks it at the end, the weld tapers and forms an arc crater that lacks full throat depth. To guarantee the full calculated throat over the working length, Khurmi's convention **adds 12.5 mm** to each calculated weld length. Conversely, for a transverse fillet running across a plate of width $b$, the effective length is taken as $l_1 = b - 12.5\text{ mm}$ *(Khurmi Ch. 10, pp. 350, 355)*.

![[15.3-07-transverse-fillet-welds.webp|500]]
*Fig. 10.6. Single and double transverse fillet welds loaded perpendicular to the weld axis. (Khurmi Ch. 10, p. 349)*

![[15.3-09-parallel-fillet-welds.webp|460]]
*Fig. 10.8. Double parallel fillet weld and combined single transverse plus double parallel fillet joint. (Khurmi Ch. 10, p. 350)*

> [!tip] Quick fact
> When a plate of thickness $t_p$ is lap-welded, the fillet leg size $s$ is normally taken equal to the plate thickness $t_p$ unless a smaller weld size is specified. Check whether a board question expects the 12.5 mm start-stop allowance (Khurmi includes it; some US-based problems omit it).

> [!example] Worked Example 1. Double parallel fillets (Khurmi Example 10.1)
> A plate 100 mm wide and 10 mm thick is welded to another plate by double parallel fillets carrying a static tensile load of 80 kN. Find the length of each weld if the permissible shear stress in the weld does not exceed 55 MPa. *(Khurmi Ch. 10, p. 350)*
>
> **Basis:** Fillet leg size $s = \text{plate thickness} = 10\text{ mm}$; double parallel fillet in shear with 12.5 mm start-stop allowance.
>
> **1. Effective length of each parallel fillet**
>
> $$P = 1.414\,s\,l\,\tau$$
>
> $$80{,}000\text{ N} = 1.414(10\text{ mm})\,l\,(55\text{ N/mm}^2) = 777.7\,l$$
>
> $$l = \frac{80{,}000}{777.7} = 102.9\text{ mm}$$
>
> **2. Total length including start-and-stop allowance**
>
> $$l_{\text{total}} = 102.9 + 12.5 = 115.4\text{ mm}$$
>
> *(Khurmi rounds $777.7$ to $778$ and $l$ to $103\text{ mm}$ to get $115.5\text{ mm}$.)*
>
> > [!success] Answer
> > $115.4\text{ mm}$ (or $115.5\text{ mm}$ per Khurmi rounding) for each parallel fillet. The 100 mm plate width is not needed.

> [!example] Worked Example 2. Static versus fatigue loading (Khurmi Example 10.4)
> A plate 100 mm wide and 12.5 mm thick is welded to another plate by two parallel fillets carrying a load of 50 kN. The maximum allowable shear stress in the weld is 56 MPa. Find the length of each weld for (a) static loading and (b) fatigue loading. *(Khurmi Ch. 10, pp. 354-355)*
>
> **Basis:** $s = 12.5\text{ mm}$; for fatigue loading, divide the static allowable stress by the parallel-fillet-end stress concentration factor $K = 2.7$ from Table 10.6 (Section 5).
>
> **1. Static loading**
>
> $$P = 1.414\,s\,l\,\tau$$
>
> $$50{,}000\text{ N} = 1.414(12.5\text{ mm})\,l\,(56\text{ N/mm}^2) = 989.8\,l$$
>
> $$l = \frac{50{,}000}{989.8} = 50.52\text{ mm}$$
>
> $$l_{\text{static}} = 50.52 + 12.5 = 63.0\text{ mm}$$
>
> **2. Fatigue loading ($K = 2.7$)**
>
> $$\tau_{\text{fat}} = \frac{56}{2.7} = 20.74\text{ MPa}$$
>
> $$50{,}000\text{ N} = 1.414(12.5\text{ mm})\,l\,(20.74\text{ N/mm}^2) = 366.6\,l$$
>
> $$l = \frac{50{,}000}{366.6} = 136.4\text{ mm}$$
>
> $$l_{\text{fatigue}} = 136.4 + 12.5 = 148.9\text{ mm}$$
>
> *(Khurmi rounds $366.6$ to $367$ to get $136.2 + 12.5 = 148.7\text{ mm}$.)*
>
> > [!success] Answer
> > $63.0\text{ mm}$ for static loading; $148.9\text{ mm}$ ($148.7\text{ mm}$ in Khurmi) for fatigue loading.

> [!example] Worked Example 3. Combined transverse and parallel fillets (Khurmi Example 10.5)
> A plate 75 mm wide and 12.5 mm thick is joined to another plate by a single transverse weld and a double parallel fillet weld. The maximum tensile and shear stresses are 70 MPa and 56 MPa. Find the length of each parallel fillet weld if the joint is designed to carry the full tensile strength of the plate under (a) static loading and (b) fatigue loading. *(Khurmi Ch. 10, pp. 355-356)*
>
> **Basis:** $s = 12.5\text{ mm}$; effective transverse weld length $l_1 = b - 12.5 = 62.5\text{ mm}$; fatigue factors $K = 1.5$ (transverse fillet toe) and $K = 2.7$ (parallel fillet end).
>
> **1. Full tensile strength of the plate**
>
> $$P = b\,t_p\,\sigma_t = (75\text{ mm})(12.5\text{ mm})(70\text{ N/mm}^2) = 65{,}625\text{ N}$$
>
> **2. Static loading**
>
> $$P_1 = 0.707\,s\,l_1\,\sigma_t = 0.707(12.5\text{ mm})(62.5\text{ mm})(70\text{ N/mm}^2) = 38{,}664\text{ N}$$
>
> $$P_2 = P - P_1 = 65{,}625 - 38{,}664 = 26{,}961\text{ N}$$
>
> $$26{,}961\text{ N} = 1.414(12.5\text{ mm})\,l_2\,(56\text{ N/mm}^2) = 989.8\,l_2$$
>
> $$l_2 = \frac{26{,}961}{989.8} = 27.24\text{ mm}$$
>
> $$l_{2,\text{static}} = 27.24 + 12.5 = 39.7\text{ mm}$$
>
> **3. Fatigue loading ($K = 1.5$ transverse, $K = 2.7$ parallel)**
>
> $$\sigma_{t,\text{fat}} = \frac{70}{1.5} = 46.67\text{ MPa}, \qquad \tau_{\text{fat}} = \frac{56}{2.7} = 20.74\text{ MPa}$$
>
> $$P_{1,\text{fat}} = 0.707(12.5)(62.5)(46.67) = 25{,}776\text{ N}$$
>
> $$P_{2,\text{fat}} = 65{,}625 - 25{,}776 = 39{,}849\text{ N}$$
>
> $$39{,}849\text{ N} = 1.414(12.5)\,l_2\,(20.74) = 366.6\,l_2 \implies l_2 = 108.7\text{ mm}$$
>
> $$l_{2,\text{fatigue}} = 108.7 + 12.5 = 121.2\text{ mm}$$
>
> > [!success] Answer
> > Each parallel fillet requires $39.7\text{ mm}$ (say $40\text{ mm}$) under static load and $121.2\text{ mm}$ (say $121\text{ mm}$) under fatigue load.

Khurmi Example 10.6 repeats this exact procedure for a $120 \times 15\text{ mm}$ plate under variable load and finds $l_1 = 107.5\text{ mm}$ transverse and about $178\text{ mm}$ for each parallel fillet *(Khurmi Ch. 10, pp. 356-357)*.

## 4. Fillet welds in torsion and bending

When a round shaft is welded perpendicularly to a steel flange plate, or when a vertical plate is welded on both sides to a column and twisted in its own plane, the fillet weld behaves like a thin-walled ring or pair of thin strips of thickness $t = 0.707s$. Instead of memorizing three unrelated equations, you simply plug the throat section properties ($J$ for torsion, $Z$ for bending) directly into $\tau = Tr/J$ and $\sigma_b = M/Z$ from [[Combined Loadings and Thin-Walled Pressure Vessels]].

### 4.1 Circular and long fillet welds

*(Khurmi Ch. 10, pp. 351-352; Llovido Sec. T, p. 88)*

1. **Circular fillet weld in torsion** (solid rod of diameter $d$ welded all around to a plate). Treating the weld throat as a thin circular ring of diameter $d$ and thickness $t = 0.707s$, its polar moment of inertia is $J = \frac{\pi t d^3}{4}$. Substituting $r = d/2$ into $\tau = Tr/J$:

$$\tau_{\max} = \frac{T(d/2)}{\pi t d^3 / 4} = \frac{2T}{\pi(0.707s)d^2} = \frac{2.83\,T}{\pi s d^2}$$

2. **Circular fillet weld in bending** (same welded shaft carrying bending moment $M$). The section modulus of the thin ring is $Z = \frac{\pi t d^2}{4}$, so $\sigma_b = M/Z$ gives:

$$\sigma_{b(\max)} = \frac{4M}{\pi(0.707s)d^2} = \frac{5.66\,M}{\pi s d^2}$$

3. **Long fillet weld in torsion** (plate of length $l$ welded along both sides to another plate and twisted about its midpoint). The two welds act like a thin rectangular beam of depth $l$ and combined thickness $2t$, giving $J = \frac{t l^3}{6}$ (or $Z = \frac{t l^2}{3}$):

$$\tau_{\max} = \frac{T(l/2)}{t l^3 / 6} = \frac{3T}{(0.707s)l^2} = \frac{4.242\,T}{s\,l^2}$$

![[15.3-10-circular-weld-torsion.webp|300]]
*Fig. 10.9. Circular fillet weld of size $s$ joining a shaft of diameter $d$ to a plate under torque $T$. (Khurmi Ch. 10, p. 351)*

![[15.3-11-circular-weld-bending.webp|260]]
*Fig. 10.10. Circular fillet weld subjected to a bending moment $M$. (Khurmi Ch. 10, p. 351)*

![[15.3-12-long-weld-torsion.webp|340]]
*Fig. 10.11. Long fillet welds on both sides of a plate twisted about the centroidal axis $Z$. (Khurmi Ch. 10, p. 352)*

> [!tip] Quick fact
> The constants **2.83**, **5.66**, and **4.242** already contain $1/0.707 = 1.4142$. Never multiply by $0.707$ a second time when using these three formulas: insert the weld **leg** $s$ directly. Note also that $5.66 = 2 \times 2.83$, matching the usual factor of 2 between $Z = \pi t d^2/4$ and $J/r = \pi t d^2/2$.

> [!example] Worked Example 4. Torque on a welded shaft (Khurmi Example 10.2)
> A 50 mm diameter solid shaft is welded to a flat plate by a 10 mm fillet weld around its circumference. Find the largest torque the welded joint can sustain if the maximum shear stress in the weld material is not to exceed 80 MPa. *(Khurmi Ch. 10, p. 352)*
>
> **Basis:** Circular fillet weld in pure torsion, $d = 50\text{ mm}$, $s = 10\text{ mm}$, $\tau_{\max} = 80\text{ MPa}$.
>
> **1. Solve for torque $T$**
>
> $$\tau_{\max} = \frac{2.83\,T}{\pi s d^2}$$
>
> $$80\text{ N/mm}^2 = \frac{2.83\,T}{\pi(10\text{ mm})(50\text{ mm})^2} = \frac{2.83\,T}{78{,}540\text{ mm}^3}$$
>
> $$T = \frac{80 \times 78{,}540}{2.83} = 2.220 \times 10^6\text{ N}\cdot\text{mm} = 2.22\text{ kN}\cdot\text{m}$$
>
> > [!success] Answer
> > $T = 2.22\text{ kN}\cdot\text{m}$.

> [!example] Worked Example 5. Long fillet weld in torsion (Khurmi Example 10.3)
> A plate 1 m long and 60 mm thick is welded to another plate at right angles to each other by 15 mm fillet welds on both sides. Find the maximum torque the joint can carry if the permissible shear stress is 80 MPa. *(Khurmi Ch. 10, pp. 352-353)*
>
> **Basis:** Long fillet welds on both sides of a plate, $l = 1000\text{ mm}$, $s = 15\text{ mm}$, $\tau_{\max} = 80\text{ MPa}$. (Plate thickness 60 mm is not used in the thin-line approximation.)
>
> **1. Solve for torque $T$**
>
> $$\tau_{\max} = \frac{4.242\,T}{s\,l^2}$$
>
> $$80\text{ N/mm}^2 = \frac{4.242\,T}{(15\text{ mm})(1000\text{ mm})^2}$$
>
> $$T = \frac{80 \times 15 \times 10^6}{4.242} = 282.9 \times 10^6\text{ N}\cdot\text{mm} = 283\text{ kN}\cdot\text{m}$$
>
> > [!success] Answer
> > $T = 283\text{ kN}\cdot\text{m}$.

### 4.2 Plane of maximum shear in a fillet weld

Why is a transverse fillet stronger in shear than a parallel fillet of the exact same leg size? Take a T-joint with equal-leg fillets on both sides and slice an arbitrary plane through the root at angle $\theta$ from the base plate. By triangle geometry, the length of that cut plane is $t(\theta) = \frac{s}{\cos\theta + \sin\theta}$, which is smallest at $\theta = 45^\circ$. Under a **parallel** load, the entire force $P$ acts as pure shear on every plane, so shear stress peaks right where the area is smallest ($\theta = 45^\circ$). Under a **transverse** load, the force $P$ splits into a normal component and a shear component $P\sin\theta$ along the plane; the product of $\sin\theta$ and $(\cos\theta + \sin\theta)$ pushes the maximum shear plane up to $\theta = 67.5^\circ$, where the peak shear stress is lower.

![[15.3-18-max-shear-plane-fillet.webp|540]]
*Schematic of a T-fillet cross-section and normalized shear stress versus throat plane angle $\theta$, showing why parallel loading peaks at $45^\circ$ while transverse loading peaks at $67.5^\circ$. Drawn from Khurmi Example 10.7, pp. 357-359.*

> [!example] Worked Example 6. Plane of maximum shear in a T-fillet (Khurmi Example 10.7)
> Two equal-leg fillet welds join a T-section. Find the plane of maximum shear stress and the limiting load $P$ when the load acts (1) parallel to the weld and (2) perpendicular (transverse) to the weld, and find the ratio of the two limiting loads. *(Khurmi Ch. 10, pp. 357-359)*
>
> **Basis:** Throat width at angle $\theta$ from the base leg is $t(\theta) = \dfrac{s}{\cos\theta + \sin\theta}$; two fillets give total area $A(\theta) = \dfrac{2sl}{\cos\theta + \sin\theta}$.
>
> **1. Load parallel to the weld**
>
> $$\tau = \frac{P}{A(\theta)} = \frac{P(\cos\theta + \sin\theta)}{2sl}$$
>
> Setting $\dfrac{d\tau}{d\theta} = 0$ gives $-\sin\theta + \cos\theta = 0 \implies \theta = 45^\circ$.
>
> $$\tau_{\max} = \frac{P(\cos 45^\circ + \sin 45^\circ)}{2sl} = \frac{1.4142\,P}{2sl} \implies P_{\text{par}} = 1.414\,s\,l\,\tau_{\max}$$
>
> **2. Load transverse to the weld**
>
> The shear component parallel to the $\theta$-plane is $P\sin\theta$, so:
>
> $$\tau = \frac{P\sin\theta(\cos\theta + \sin\theta)}{2sl}$$
>
> Setting $\dfrac{d\tau}{d\theta} = 0$ gives $\cos 2\theta + \sin 2\theta = 0 \implies \tan 2\theta = -1 \implies 2\theta = 135^\circ \implies \theta = 67.5^\circ$.
>
> $$\tau_{\max} = \frac{P\sin 67.5^\circ(\cos 67.5^\circ + \sin 67.5^\circ)}{2sl} = \frac{1.2071\,P}{2sl} \implies P_{\text{trans}} = 1.657\,s\,l\,\tau_{\max}$$
>
> **3. Ratio of parallel to transverse strength**
>
> $$\frac{P_{\text{par}}}{P_{\text{trans}}} = \frac{1.4142}{1.6569} = 0.8536 \approx 0.854$$
>
> > [!success] Answer
> > Maximum shear plane lies at $45^\circ$ for parallel load ($P = 1.414\,s\,l\,\tau_{\max}$) and at $67.5^\circ$ for transverse load ($P = 1.657\,s\,l\,\tau_{\max}$). Strength ratio is $0.854$ (Khurmi prints $0.857$).[^khurmi-ratio]

A transverse fillet is therefore about **17% stronger in shear** than a parallel fillet of the same size ($1.657 / 1.414 = 1.17$), which explains why parallel fillets govern shear failure in combined joints.

## 5. Butt welds and fatigue stress concentration

In a full-penetration butt weld, the molten weld metal fills the entire gap between two aligned plates, so the throat thickness equals the plate thickness $t$ directly (no $0.707$ factor). Because the load passes straight through without stepping from one plate plane to another, butt welds avoid the eccentric bending of lap joints and have the lowest fatigue stress concentration factor of all weld types.

### 5.1 Strength of butt joints and minimum weld sizes

For a butt weld of length $l$ loaded in tension *(Khurmi Ch. 10, p. 353; Llovido Sec. T, p. 86)*:
- **Single-V or square butt joint:** $P = t\,l\,\sigma_t$
- **Double-V butt joint:** $P = (t_1 + t_2)\,l\,\sigma_t$, where $t_1$ and $t_2$ are the upper and lower throat thicknesses.

![[15.3-13-butt-welds.webp|420]]
*Fig. 10.14. Single-V and double-V butt welds: full penetration makes the throat equal to the plate thickness. (Khurmi Ch. 10, p. 353)*

**Why thick plates require a minimum weld size:** Depositing a tiny 3 mm bead onto a 30 mm cold steel plate turns the massive plate into a heat sink that quenches the weld bead so fast that brittle martensite and hydrogen cracks form. Table 10.4 sets the minimum leg size needed to put enough heat into the joint for sound fusion.

| Plate thickness (mm) | 3-5 | 6-8 | 10-16 | 18-24 | 26-55 | Over 58 |
|---|---|---|---|---|---|---|
| Minimum weld size $s$ (mm) | 3 | 5 | 6 | 10 | 14 | 20 |

*Table 10.4. Recommended minimum fillet weld sizes by plate thickness. (Khurmi Ch. 10, p. 353)*

### 5.2 Allowable stresses and fatigue stress concentration

Standard weld design assumes two idealizations: the external load is distributed uniformly along the entire weld length, and stress is uniform across the effective throat section *(Khurmi Ch. 10, p. 353)*. Table 10.5 gives Khurmi's allowable design stresses for mild-steel electrodes on ferrous metals. Notice how **coated (shielded) electrodes** permit higher stresses than bare electrodes because shielding blocks oxygen and nitrogen embrittlement.

| Weld type | Bare electrode, steady (MPa) | Bare electrode, fatigue (MPa) | Coated electrode, steady (MPa) | Coated electrode, fatigue (MPa) |
|---|---|---|---|---|
| Fillet (all types) | 80 | 21 | 98 | 35 |
| Butt, tension | 90 | 35 | 110 | 55 |
| Butt, compression | 100 | 35 | 125 | 55 |
| Butt, shear | 55 | 21 | 70 | 35 |

*Table 10.5. Allowable stresses for welds on ferrous metals with mild-steel electrodes. (Khurmi Ch. 10, p. 354)*

Under static loading of ductile weld metal, local yielding redistributes peaks, so the stress concentration factor is taken as $K = 1.0$. Under **cyclic (fatigue) loading**, abrupt changes in cross-section at the weld toe or bead end nucleate fatigue cracks, so the allowable stress is divided by the stress concentration factor $K$ in Table 10.6 *(Khurmi Ch. 10, p. 354)*.

| Weld location | Fatigue stress concentration factor $K$ |
|---|---|
| Reinforced butt weld | 1.2 |
| Toe of transverse fillet weld | 1.5 |
| T-butt joint with sharp corner | 2.0 |
| End of parallel fillet weld | 2.7 |

*Table 10.6. Stress concentration factors for welded joints under fatigue loading; use $K = 1.0$ for static loads. (Khurmi Ch. 10, p. 354)*

![[15.3-19-stress-concentration-locations.webp|560]]
*Fatigue stress-concentration sites and factors $K$ from Table 10.6 that rise from $1.2$ at a reinforced butt toe to $2.7$ at the abrupt end of a parallel fillet bead. Drawn from Khurmi Ch. 10, p. 354.*

> [!tip] Quick fact
> Memorize the four fatigue $K$ values in ascending order: **1.2** (butt), **1.5** (transverse fillet toe), **2.0** (T-butt sharp corner), **2.7** (parallel fillet end). Under cyclic loads, divide $\sigma_t$ or $\tau$ by $K$ before solving for weld length. *(Khurmi Ch. 10, p. 354)*

## 6. Axially loaded unsymmetrical sections

Picture a structural L-angle welded to a flat gusset plate in a roof truss that carries a tension force $P$ along the angle's centroidal (gravity) axis. Because the angle's heel is much heavier than its toe, the centroid sits close to the bottom edge (distance $b$) and far from the top edge (distance $a$). If you placed equal weld lengths along the top and bottom edges, the two welds would exert unequal moments about the gravity axis and twist the joint in-plane. To eliminate twisting, you split the total required weld length $l = l_a + l_b$ in inverse proportion to the distances from the centroid *(Khurmi Ch. 10, pp. 359-360)*.

Setting moments of the two weld forces about the gravity axis to zero:

$$l_a\,a = l_b\,b \quad\text{with}\quad l_a + l_b = l$$

Solving for each length gives:

$$l_a = \frac{l\,b}{a + b}, \qquad l_b = \frac{l\,a}{a + b}$$

The weld **closer to the centroid** ($b < a$) receives the **longer** bead ($l_b > l_a$).

![[15.3-14-unsymmetrical-section.webp|420]]
*Fig. 10.20. Unsymmetrical angle section welded along top and bottom edges; weld lengths $l_a$ and $l_b$ balance moments about the centroidal axis. (Khurmi Ch. 10, p. 360)*

> [!tip] Quick fact
> Quick sanity check for angle welds: the **longer weld always goes on the heel (flange) side** closest to the centroid, and the shorter weld goes on the toe side farthest from the centroid. Never swap $a$ and $b$. *(Khurmi Ch. 10, p. 360)*

> [!example] Worked Example 7. Angle welded to a plate (Khurmi Example 10.8)
> A $200 \times 150 \times 10\text{ mm}$ angle carries a static axial load of 200 kN along its centroidal axis, with the 200 mm leg against the gusset plate. It is welded along the top and bottom edges by 10 mm single parallel fillet welds. Find the top and bottom weld lengths if the permissible shear stress is 75 MPa. *(Khurmi Ch. 10, pp. 360-361)*
>
> **Basis:** Two single parallel fillets act in shear, so total throat area is $A = 0.707\,s\,l$ (not $1.414\,s\,l$, because $l = l_a + l_b$ is the combined length of both welds).
>
> **1. Total required weld length**
>
> $$P = 0.707\,s\,l\,\tau$$
>
> $$200{,}000\text{ N} = 0.707(10\text{ mm})\,l\,(75\text{ N/mm}^2) = 530.25\,l$$
>
> $$l = \frac{200{,}000}{530.25} = 377.2\text{ mm}$$
>
> **2. Centroid distance $b$ from the bottom edge**
>
> Split the angle into the bottom horizontal flange ($150 \times 10\text{ mm}$, centroid at $y_1 = 5\text{ mm}$) and the upper vertical leg ($190 \times 10\text{ mm}$, extending from $y = 10\text{ mm}$ to $y = 200\text{ mm}$, so its centroid lies at $y_2 = 10 + 190/2 = 105\text{ mm}$):[^angle-centroid]
>
> $$b = \frac{(190 \times 10)(105) + (150 \times 10)(5)}{(190 \times 10) + (150 \times 10)} = \frac{199{,}500 + 7{,}500}{3{,}400} = 60.88\text{ mm}$$
>
> $$a = 200 - 60.88 = 139.12\text{ mm}$$
>
> **3. Top and bottom weld lengths**
>
> $$l_a = \frac{l\,b}{a + b} = \frac{377.2 \times 60.88}{200} = 114.8\text{ mm}$$
>
> $$l_b = l - l_a = 377.2 - 114.8 = 262.4\text{ mm}$$
>
> > [!success] Answer
> > Top weld length $l_a = 114.8\text{ mm}$; bottom weld length $l_b = 262.4\text{ mm}$.

## 7. Eccentrically loaded welded joints

Whenever a bracket hangs off a steel column and supports a load $P$ at an overhang distance $e$ from the weld group's centroid, the weld must resist both the direct force $P$ and the overturning moment $M = P\,e$. How you combine the two resulting stresses depends entirely on the **plane of the load** relative to the weld group *(Khurmi Ch. 10, pp. 361-365; Llovido Sec. T, pp. 87-88)*.

### 7.1 Case 1: Out-of-plane bending plus direct shear

In Case 1 (Fig. 10.22), the load $P$ pulls the bracket **out of the plane of the weld** (or bends a T-joint perpendicular to the weld plane). The weld throat experiences two stresses acting on **perpendicular planes**:
- **Direct shear stress:** $\tau = \dfrac{P}{A}$
- **Bending normal stress:** $\sigma_b = \dfrac{M}{Z} = \dfrac{P\,e}{Z}$

Because one stress is normal and the other is shear, you combine them with the principal-stress and maximum-shear-stress equations from [[Combined Loadings and Thin-Walled Pressure Vessels]]:

$$\sigma_{t(\max)} = \frac{\sigma_b}{2} + \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}, \qquad \tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$$

For two vertical fillets of length $l$ on opposite faces of a T-joint (Fig. 10.22), $A = 1.414\,s\,l$ and $Z = \dfrac{t l^2}{3} = \dfrac{s l^2}{4.242}$, so $\sigma_b = \dfrac{4.242\,P\,e}{s\,l^2}$ *(Khurmi Ch. 10, p. 361)*.

![[15.3-15-eccentric-case-1.webp|260]]
*Fig. 10.22. Case 1 eccentric loading: a T-joint loaded at overhang $e$ induces direct shear $\tau$ and bending stress $\sigma_b$ in the welds. (Khurmi Ch. 10, p. 361)*

### 7.2 Case 2: In-plane twist plus direct shear

In Case 2 (Fig. 10.23), the load $P$ lies **in the same plane as the weld group**, trying to twist the bracket about the centroid $G$ of the weld throat area; it is the welded twin of an eccentrically loaded bracket in [[Riveted Joints]]. Both stress components are **shear stresses in the weld plane**, so they combine by **vector addition** (law of cosines):
- **Primary (direct) shear:** $\tau_1 = \dfrac{P}{A}$ that acts parallel to $P$.
- **Secondary (torsional) shear:** $\tau_2 = \dfrac{P\,e\,r_2}{J}$ at the critical point farthest from $G$ (radius $r_2$) that acts perpendicular to $r_2$.
- **Resultant shear stress:**

$$\tau = \sqrt{\tau_1^2 + \tau_2^2 + 2\tau_1\tau_2\cos\theta}, \qquad \cos\theta = \frac{r_1}{r_2}$$

where $\theta$ is the angle between $\tau_1$ and $\tau_2$, and $r_1$ is the horizontal projection of $r_2$ perpendicular to the direction of $P$ (for a vertical load $P$, $\cos\theta = x/r_2$).

![[15.3-16-eccentric-case-2.webp|460]]
*Fig. 10.23. Case 2 eccentric loading: an in-plane load $P$ at eccentricity $e$ twists the weld group about its centroid $G$ so primary shear $\tau_1$ and secondary shear $\tau_2$ add as vectors. (Khurmi Ch. 10, p. 362)*

### 7.3 Polar moment of inertia and section modulus of weld groups

Table 10.7 summarizes the throat-area properties $J$ (for Case 2 twist) and $Z$ (for Case 1 bending) for the four weld groups most common on the board exam *(Khurmi Ch. 10, pp. 364-365)*. For any individual straight weld line of length $l$ offset by distance $r$ from the group centroid $G$, the parallel-axis theorem gives $J_G = t\,l\left(\frac{l^2}{12} + r^2\right)$ *(Llovido Sec. T, p. 87)*.

| Weld group geometry (throat $t = 0.707s$) | Polar moment $J$ (in-plane twist) | Section modulus $Z$ (out-of-plane bending) |
|---|---|---|
| Single straight line of length $l$ | $\dfrac{t\,l^3}{12}$ | $\dfrac{t\,l^2}{6}$ |
| Two parallel horizontal lines of length $l$, spaced $b$ apart | $\dfrac{t\,l(3b^2 + l^2)}{6}$ | $t\,b\,l$ (bending about horizontal axis) |
| Rectangle of depth $b$ (in bending plane) $\times$ width $l$, welded all around | $\dfrac{t(b + l)^3}{6}$ | $t\left(b\,l + \dfrac{b^2}{3}\right)$ |
| Circle of diameter $d$, welded all around | $\dfrac{\pi t d^3}{4}$ | $\dfrac{\pi t d^2}{4}$ |

*Table 10.7 (selected rows). Throat-area properties of standard weld groups. In the rectangular group, $b$ is the depth in the plane of bending and $l$ is the width perpendicular to it. (Khurmi Ch. 10, pp. 364-365)*

> [!tip] Quick fact
> **Case 1 vs. Case 2 decision rule:** Ask whether the moment $Pe$ **pulls the weld away from the wall** (Case 1: bending + shear, use $\tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$) or **spins the weld flat against the wall** (Case 2: two shears, use $\tau = \sqrt{\tau_1^2 + \tau_2^2 + 2\tau_1\tau_2\cos\theta}$).

> [!example] Worked Example 8. Bracket in shear and bending (Khurmi Example 10.9)
> A bracket is welded to a vertical support by two fillets each 40 mm long and carries a vertical load of 2 kN at an eccentricity of 120 mm in the plane of bending (Case 1). Find the required weld size $s$ if the maximum shear stress is limited to 25 MPa. *(Khurmi Ch. 10, pp. 365-366)*
>
> **Basis:** Case 1 (two fillets of length $l = 40\text{ mm}$), $P = 2000\text{ N}$, $e = 120\text{ mm}$, $\tau_{\max} = 25\text{ MPa}$.
>
> **1. Direct shear stress in terms of $s$**
>
> $$A = 1.414\,s\,l = 1.414\,s(40\text{ mm}) = 56.56\,s\text{ mm}^2$$
>
> $$\tau = \frac{P}{A} = \frac{2000}{56.56\,s} = \frac{35.36}{s}\text{ MPa}$$
>
> **2. Bending stress in terms of $s$**
>
> $$Z = \frac{s\,l^2}{4.242} = \frac{s(40\text{ mm})^2}{4.242} = 377.2\,s\text{ mm}^3$$
>
> $$\sigma_b = \frac{P\,e}{Z} = \frac{2000 \times 120}{377.2\,s} = \frac{636.3}{s}\text{ MPa}$$
>
> **3. Combine by maximum shear stress formula**
>
> $$\tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$$
>
> $$25 = \frac{1}{2}\sqrt{\left(\frac{636.3}{s}\right)^2 + 4\left(\frac{35.36}{s}\right)^2} = \frac{320.1}{s}$$
>
> $$s = \frac{320.1}{25} = 12.80\text{ mm}$$
>
> > [!success] Answer
> > Required weld size $s = 12.8\text{ mm}$.

> [!example] Worked Example 9. Overhung shaft welded to a plate (Khurmi Example 10.10)
> A 50 mm diameter solid shaft is welded all around to a flat plate by a 15 mm fillet weld and carries a transverse load of 10 kN at a distance of 200 mm from the plate. Find the maximum normal and shear stresses in the weld. *(Khurmi Ch. 10, pp. 366-367)*
>
> **Basis:** Case 1 circular weld group, $d = 50\text{ mm}$, $s = 15\text{ mm}$, $P = 10{,}000\text{ N}$, $e = 200\text{ mm}$.
>
> **1. Direct shear stress**
>
> $$A = 0.707\,s\,\pi d = 0.707(15\text{ mm})\pi(50\text{ mm}) = 1665.8\text{ mm}^2$$
>
> $$\tau = \frac{P}{A} = \frac{10{,}000\text{ N}}{1665.8\text{ mm}^2} = 6.00\text{ MPa}$$
>
> **2. Bending stress**
>
> $$Z = \frac{\pi t d^2}{4} = \frac{\pi(0.707)(15\text{ mm})(50\text{ mm})^2}{4} = 20{,}823\text{ mm}^3$$
>
> $$\sigma_b = \frac{P\,e}{Z} = \frac{10{,}000 \times 200\text{ N}\cdot\text{mm}}{20{,}823\text{ mm}^3} = 96.05\text{ MPa}$$
>
> **3. Maximum normal and maximum shear stresses**
>
> $$\tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2} = \frac{1}{2}\sqrt{96.05^2 + 4(6.00)^2} = 48.40\text{ MPa}$$
>
> $$\sigma_{t(\max)} = \frac{\sigma_b}{2} + \tau_{\max} = \frac{96.05}{2} + 48.40 = 96.42\text{ MPa}$$
>
> > [!success] Answer
> > Maximum normal stress $\sigma_{t(\max)} = 96.4\text{ MPa}$; maximum shear stress $\tau_{\max} = 48.4\text{ MPa}$.

> [!example] Worked Example 10. Rectangular bar welded all around (Khurmi Example 10.11)
> A rectangular steel bar 150 mm deep and 100 mm wide is welded all around to a rigid support and carries a vertical load of 25 kN at 500 mm from the support. Find the required weld size $s$ if the permissible maximum shear stress is 75 MPa. *(Khurmi Ch. 10, p. 367)*
>
> **Basis:** Case 1 rectangular weld group from Table 10.7 with depth $b = 150\text{ mm}$ (in the plane of bending) and width $l = 100\text{ mm}$.
>
> **1. Throat area and direct shear stress**
>
> $$A = 0.707\,s(2b + 2l) = 0.707\,s(2 \times 150 + 2 \times 100) = 353.5\,s\text{ mm}^2$$
>
> $$\tau = \frac{25{,}000}{353.5\,s} = \frac{70.72}{s}\text{ MPa}$$
>
> **2. Section modulus and bending stress**
>
> $$Z = 0.707\,s\left(b\,l + \frac{b^2}{3}\right) = 0.707\,s\left(150 \times 100 + \frac{150^2}{3}\right) = 15{,}907.5\,s\text{ mm}^3$$
>
> $$\sigma_b = \frac{25{,}000 \times 500}{15{,}907.5\,s} = \frac{785.8}{s}\text{ MPa}$$
>
> **3. Maximum shear stress and weld size**
>
> $$75 = \frac{1}{2}\sqrt{\left(\frac{785.8}{s}\right)^2 + 4\left(\frac{70.72}{s}\right)^2} = \frac{399.2}{s}$$
>
> $$s = \frac{399.2}{75} = 5.32\text{ mm}$$
>
> > [!success] Answer
> > Required weld size $s = 5.32\text{ mm}$ (use standard 6 mm fillet).

> [!example] Worked Example 11. Bracket in in-plane twist (Khurmi Example 10.13)
> A bracket is welded to a plate by two horizontal fillets, each 50 mm long and spaced 80 mm apart vertically. A vertical load of 15 kN acts in the plane of the welds at 125 mm from the weld centroid (Fig. 10.28). Find the required weld size $s$ if the permissible shear stress is 80 MPa. *(Khurmi Ch. 10, pp. 368-369)*
>
> **Basis:** Case 2 (in-plane twist), two parallel lines $l = 50\text{ mm}$ spaced $b = 80\text{ mm}$ apart, $P = 15{,}000\text{ N}$, $e = 125\text{ mm}$, $\tau = 80\text{ MPa}$.
>
> **1. Primary shear stress**
>
> $$A = 1.414\,s\,l = 1.414\,s(50\text{ mm}) = 70.70\,s\text{ mm}^2$$
>
> $$\tau_1 = \frac{15{,}000}{70.70\,s} = \frac{212.2}{s}\text{ MPa}$$
>
> **2. Polar moment of inertia (two parallel welds)**
>
> $$J = \frac{t\,l(3b^2 + l^2)}{6} = \frac{0.707\,s(50)[3(80)^2 + 50^2]}{6} = 127{,}849\,s\text{ mm}^4$$
>
> **3. Secondary shear at the farthest corner $A$**
>
> $$r_2 = \sqrt{\left(\frac{b}{2}\right)^2 + \left(\frac{l}{2}\right)^2} = \sqrt{40^2 + 25^2} = 47.17\text{ mm}$$
>
> $$\tau_2 = \frac{P\,e\,r_2}{J} = \frac{15{,}000 \times 125 \times 47.17}{127{,}849\,s} = \frac{691.8}{s}\text{ MPa}$$
>
> **4. Resultant shear stress and weld size**
>
> $$\cos\theta = \frac{l/2}{r_2} = \frac{25}{47.17} = 0.5300$$
>
> $$80 = \frac{1}{s}\sqrt{212.2^2 + 691.8^2 + 2(212.2)(691.8)(0.5300)} = \frac{824.1}{s}$$
>
> $$s = \frac{824.1}{80} = 10.30\text{ mm}$$
>
> > [!success] Answer
> > Required weld size $s = 10.3\text{ mm}$.

![[15.3-17-bracket-example-10-13.webp|440]]
*Figs. 10.28 and 10.29. Bracket with two horizontal fillets under in-plane eccentric load: primary shear $\tau_1$ and secondary shear $\tau_2$ at the critical corner $A$. (Khurmi Ch. 10, p. 369)*

## 8. Self-checks

> [!question]- 1. Why is the throat, rather than the leg, used to compute fillet-weld strength?
> > [!success]- Answer
> > The $45^\circ$ throat ($t = 0.707s$) is the smallest cross-section of an equal-leg fillet weld, so stress is highest along that plane.

> [!question]- 2. Which fillet welds are designed for tension and which for shear?
> > [!success]- Answer
> > Transverse fillets (perpendicular to the load) are designed for tension ($\sigma_t$); parallel fillets (along the load) are designed for shear ($\tau$).

> [!question]- 3. Why does Khurmi add 12.5 mm to every calculated fillet-weld length?
> > [!success]- Answer
> > The start and stop of a weld bead taper and form arc craters that lack full throat thickness; adding 12.5 mm restores the required effective length.

> [!question]- 4. Why can a butt-welded joint reach 100% efficiency while a riveted joint cannot?
> > [!success]- Answer
> > Fusion welding removes no parent metal from the tension plate, whereas riveting punches or drills holes that always reduce the net plate width to $p - d$.

> [!question]- 5. In an eccentric weld, when do you use $\tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$ versus vector addition $\sqrt{\tau_1^2 + \tau_2^2 + 2\tau_1\tau_2\cos\theta}$?
> > [!success]- Answer
> > Use $\frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$ in Case 1 when the load bends the weld out of plane (combining bending normal stress $\sigma_b$ with direct shear $\tau$). Use vector addition in Case 2 when the load twists the weld group in its own plane (combining two shear stresses $\tau_1$ and $\tau_2$).

> [!question]- 6. On an axially loaded L-angle welded along both edges, which edge gets the longer weld and why?
> > [!success]- Answer
> > The edge closer to the centroid (the heel/flange side) gets the longer weld ($l_b = la/(a+b)$) so that $l_a a = l_b b$ and the weld forces produce zero twisting moment about the centroidal axis.

> [!question]- 7. Why do thick plates require a minimum fillet weld size even when the load is small?
> > [!success]- Answer
> > A thick cold plate conducts heat away from a tiny weld bead too rapidly and quenches the weld metal into brittle martensite or shrinkage cracks.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Length or size of a parallel or transverse fillet
- **Spot it:** Keywords "parallel fillet", "transverse fillet", "lap weld", load $P$, plate thickness $s$, and allowable stress $\tau$ or $\sigma_t$.
- **3-Minute Steps:**
  1. Count the weld lines: single ($0.707$) or double ($1.414$).
  2. Solve $P = 1.414\,s\,l\,\tau$ (parallel) or $P = 1.414\,s\,l\,\sigma_t$ (transverse) for $l$ or $s$.
  3. Add $12.5\text{ mm}$ per bead if the problem follows Khurmi's start-stop convention.
- **Traps & conventions:** Confusing single vs. double fillet; plugging leg $s$ directly as throat $t$ without $0.707$; forgetting to divide $\tau$ by $K = 2.7$ (or $\sigma_t$ by $K = 1.5$) when the stem says "fatigue" or "variable load".
- **Sanity check:** Each parallel weld length is usually 1 to 3 times the plate width for static loads and roughly 2.5 to 3 times longer for fatigue.

### Pattern 2. Combined single transverse plus double parallel fillets
- **Spot it:** "Single transverse and double parallel", "design for full strength of plate", plate width $b$ and thickness $s$ given.
- **3-Minute Steps:**
  1. Compute full plate strength $P = b\,s\,\sigma_t$ if $P$ is not given.
  2. Find transverse weld share $P_1 = 0.707\,s\,(b - 12.5)\,\sigma_t$ (divide $\sigma_t$ by $1.5$ for fatigue).
  3. Assign remaining load $P - P_1$ to the two parallel welds: $l_2 = \dfrac{P - P_1}{1.414\,s\,\tau} + 12.5$ (divide $\tau$ by $2.7$ for fatigue).
- **Traps & conventions:** Using full width $b$ instead of $b - 12.5$ for $l_1$ in Khurmi-based problems; applying the same $K$ to both welds instead of $1.5$ (transverse) and $2.7$ (parallel).
- **Sanity check:** $P_1$ must be less than $P$ so the parallel beads carry a positive remaining load $P - P_1$.

### Pattern 3. Circular fillet weld (shaft welded to plate)
- **Spot it:** "Shaft welded all around", "annular fillet", torque $T$ or overhung load $P$ at distance $e$.
- **3-Minute Steps:**
  1. Pure torsion: $\tau = \dfrac{2.83\,T}{\pi s d^2}$.
  2. Overhung bending + shear: compute $\tau = \dfrac{P}{0.707\,s\,\pi d}$ and $\sigma_b = \dfrac{5.66\,P\,e}{\pi s d^2}$.
  3. Combine: $\tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$ and $\sigma_{t(\max)} = \frac{\sigma_b}{2} + \tau_{\max}$.
- **Traps & conventions:** Inserting $t = 0.707s$ into $2.83$ or $5.66$ (those constants already include $1/0.707$; use leg $s$ directly).
- **Sanity check:** For overhangs $e > d$, bending stress $\sigma_b$ is usually 10 to 20 times larger than direct shear $\tau$.

### Pattern 4. Unsymmetrical angle welded to a gusset plate
- **Spot it:** "Angle section", "$200 \times 150 \times 10$", "find top and bottom weld lengths".
- **3-Minute Steps:**
  1. Find total length from $P = 0.707\,s\,l\,\tau$ (single throat factor because $l = l_a + l_b$).
  2. Locate centroid distance $b$ from the bottom flange edge (remember to add the flange thickness when finding the vertical leg's centroid).
  3. Split: $l_a = l\,b/(a+b)$ and $l_b = l - l_a$.
- **Traps & conventions:** Using $1.414$ instead of $0.707$ for total length $l$; forgetting to add flange thickness to the vertical leg's midpoint.
- **Sanity check:** $l_b > l_a$ (longer weld on the heavier flange side).

### Pattern 5. Eccentric bracket (Case 1 bending vs. Case 2 twist)
- **Spot it:** "Bracket welded by two fillets", load $P$ at eccentricity $e$, find weld size $s$.
- **3-Minute Steps:**
  1. Identify Case 1 (bending out of plane) or Case 2 (twisting in plane).
  2. Keep $s$ symbolic in $A$, $Z$ or $J$, and compute stresses as $C/s$.
  3. Equate $\tau_{\max}$ (Case 1) or $\tau_{\text{res}}$ (Case 2) to $\tau_{\text{allow}}$ and solve directly for $s$.
- **Traps & conventions:** Measuring $e$ from the weld edge instead of the weld group centroid $G$; swapping depth $b$ and width $l$ in the rectangular section modulus $Z = t(bl + b^2/3)$.
- **Sanity check:** In Case 2, the resultant shear must lie between $|\tau_2 - \tau_1|$ and $\tau_1 + \tau_2$.

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Fillet throat thickness | $t = 0.707\,s$ | $s$: leg size (mm), $t$: throat (mm) |
| Single / double transverse fillet | $P = 0.707\,s\,l\,\sigma_t$ / $1.414\,s\,l\,\sigma_t$ | $l$: effective length (mm), $\sigma_t$: MPa |
| Single / double parallel fillet | $P = 0.707\,s\,l\,\tau$ / $1.414\,s\,l\,\tau$ | $\tau$: allowable shear (MPa) |
| Combined transverse + parallel | $P = 0.707\,s\,l_1\,\sigma_t + 1.414\,s\,l_2\,\tau$ | $l_1 = b - 12.5\text{ mm}$ in Khurmi |
| Butt weld (single-V / double-V) | $P = t\,l\,\sigma_t$ / $(t_1 + t_2)\,l\,\sigma_t$ | $t$: plate thickness (mm) |
| Circular fillet in torsion | $\tau_{\max} = \dfrac{2.83\,T}{\pi s d^2}$ | $T$: N·mm, $s, d$: mm |
| Circular fillet in bending | $\sigma_{b(\max)} = \dfrac{5.66\,M}{\pi s d^2}$ | $M$: N·mm, $s, d$: mm |
| Long double fillet in torsion | $\tau_{\max} = \dfrac{4.242\,T}{s\,l^2}$ | $T$: N·mm, $s, l$: mm |
| Two fillets in Case 1 bending | $\sigma_b = \dfrac{4.242\,P\,e}{s\,l^2}$ | $P$: N, $e, s, l$: mm |
| Case 1 combined stresses | $\sigma_{t(\max)} = \dfrac{\sigma_b}{2} + \dfrac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$, $\tau_{\max} = \dfrac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$ | $\sigma_b, \tau$: MPa |
| Unsymmetrical section weld split | $l_a = \dfrac{l\,b}{a + b}$, $l_b = \dfrac{l\,a}{a + b}$ | $a, b$: distances from centroid (mm) |
| Case 2 primary & secondary shear | $\tau_1 = \dfrac{P}{A}$, $\tau_2 = \dfrac{P\,e\,r_2}{J}$ | $J$: mm$^4$, $r_2$: farthest radius (mm) |
| Case 2 resultant shear | $\tau = \sqrt{\tau_1^2 + \tau_2^2 + 2\tau_1\tau_2\cos\theta}$ | $\cos\theta = r_1/r_2$ |
| Parallel / transverse shear ratio | $P_{\text{par}} / P_{\text{trans}} = 1.414 / 1.657 \approx 0.854$ | Planes at $45^\circ$ vs. $67.5^\circ$ |

## Appendix B. Board traps

1. **Leg used as throat:** Every fillet-weld area uses throat $t = 0.707s$, never leg $s$ directly.
2. **Double-counting $0.707$:** The circular and long-weld formulas ($2.83$, $5.66$, $4.242$) already absorb $0.707$; plug in leg $s$ directly.
3. **Single versus double fillet:** Double parallel or double transverse fillets carry $1.414\,s\,l\times\text{stress}$; single fillets carry $0.707\,s\,l\times\text{stress}$.
4. **Start-and-stop allowance (12.5 mm):** Khurmi adds $12.5\text{ mm}$ to every calculated fillet length and uses $l_1 = b - 12.5\text{ mm}$ for a transverse weld across width $b$.
5. **Fatigue stress concentration factors:** Under static load $K = 1$; under fatigue divide allowable stress by $1.2$ (butt), $1.5$ (transverse toe), $2.0$ (T-butt sharp corner), or $2.7$ (parallel end).
6. **Butt weld throat:** A full-penetration butt weld uses the full plate thickness $t$ as throat, with no $0.707$ factor.
7. **Edge preparation threshold:** Plates below $5\text{ mm}$ need no bevel for a square butt weld; plates from $5$ to $12.5\text{ mm}$ (and above) require V or U bevelling.
8. **Maximum shear plane angle:** $45^\circ$ for a parallel fillet load, $67.5^\circ$ for a transverse fillet load (making transverse fillets about 17% stronger in shear).
9. **Case 1 versus Case 2 eccentric welds:** Bending + shear (Case 1) uses the principal/maximum-shear square root; in-plane twist + shear (Case 2) uses vector addition (law of cosines).
10. **Eccentricity reference point:** Always measure $e$ from the **centroid $G$ of the weld group**, never from the edge of the bracket or weld.
11. **Rectangular weld group $Z$:** In $Z = t(bl + b^2/3)$, $b$ is the depth in the plane of bending (parallel to the load) and $l$ is the width perpendicular to the load.
12. **Unsymmetrical angle centroid:** When computing $b$ for an L-angle, add the bottom flange thickness to the half-height of the remaining vertical leg ($y_2 = t_f + (h - t_f)/2$).
13. **Process traps:** Thermit = iron oxide + aluminium (low residual stress); gas welding suits thin plates; unshielded arc absorbs $\text{O}_2$ and $\text{N}_2$; resistance welding (spot, seam) is a forge-type process.
14. **AWS electrode code:** In `E6010`, `60` means $60\text{ ksi}$ minimum tensile strength (not MPa).

## Appendix C. Source index

### Text sources

Khurmi and Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 10 (PDF pages are 15 higher than printed pages):

| Printed page | Book content | Pack section |
|---|---|---|
| 341-344 | Secs. 10.1 to 10.8: introduction, advantages/disadvantages, welding processes; Fig. 10.1 | 1 |
| 344-345 | Secs. 10.9 to 10.11: lap, butt, corner, edge, and T-joints; Figs. 10.2 to 10.4 | 2 |
| 345-348 | Secs. 10.12 to 10.15: IS 813 weld symbols; Tables 10.1 to 10.3; Fig. 10.5 | 2 |
| 349-350 | Secs. 10.16 to 10.17: throat, transverse and parallel fillets; Figs. 10.6 to 10.8; Example 10.1 | 3 |
| 351-353 | Sec. 10.18: circular and long fillet welds in torsion and bending; Figs. 10.9 to 10.13; Examples 10.2 and 10.3 | 4 |
| 353-354 | Secs. 10.19 to 10.21: butt welds, minimum sizes, allowable stresses, fatigue $K$; Tables 10.4 to 10.6; Fig. 10.14 | 5 |
| 354-357 | Examples 10.4 to 10.6 (static vs. fatigue fillet sizing) | 3 |
| 357-359 | Example 10.7 (plane of maximum shear in T-fillet) | 4 |
| 359-361 | Sec. 10.22: axially loaded unsymmetrical sections; Fig. 10.20; Example 10.8 | 6 |
| 361-365 | Secs. 10.23 to 10.24: eccentric loading Case 1 and Case 2; Figs. 10.22 and 10.23; Table 10.7 | 7 |
| 365-369 | Examples 10.9 to 10.13; Figs. 10.24, 10.28, and 10.29 | 7 (10.12 omitted as similar to 10.11) |
| 369-376 | Examples 10.14 onward, end-of-chapter exercises, objective questions | not used |

Agerico U. Llovido, PME, *Machine Design Reviewer* (Lecture, Rev. 0, 2012), Section T:

| PDF page | Reviewer content | Pack section |
|---|---|---|
| 85-86 | Definition, fusion/forge processes, lap/butt joints, butt and fillet strength | 1, 2, 3, 5 |
| 87-88 | Eccentric Case 1 and Case 2, annular fillet in bending, plug/spot/intermittent/tack welds, SAW and atomic-hydrogen | 1, 2, 4, 7 |
| 89 | Gas welding, AWS/ASTM steel electrode code (`E6010`) | 1 |

### Figure manifest (`.webp`)

| File | Source / origin | Section |
|---|---|---|
| `15.3-01-shielded-arc-welding.webp` | Khurmi Ch. 10, Fig. 10.1 (p. 343) | 1 |
| `15.3-02-fillet-joint-types.webp` | Khurmi Ch. 10, Fig. 10.2 (p. 344) | 2 |
| `15.3-03-butt-joint-types.webp` | Khurmi Ch. 10, Fig. 10.3 (p. 344) | 2 |
| `15.3-04-other-joint-types.webp` | Khurmi Ch. 10, Fig. 10.4 (p. 345) | 2 |
| `15.3-05-basic-weld-symbols.webp` | Khurmi Ch. 10, Table 10.1 (p. 346) | 2 |
| `15.3-06-welding-symbol-locations.webp` | Khurmi Ch. 10, Fig. 10.5 (p. 348) | 2 |
| `15.3-07-transverse-fillet-welds.webp` | Khurmi Ch. 10, Fig. 10.6 (p. 349) | 3 |
| `15.3-08-fillet-weld-throat.webp` | Khurmi Ch. 10, Fig. 10.7 (p. 349) | 3 |
| `15.3-09-parallel-fillet-welds.webp` | Khurmi Ch. 10, Fig. 10.8 (p. 350) | 3 |
| `15.3-10-circular-weld-torsion.webp` | Khurmi Ch. 10, Fig. 10.9 (p. 351) | 4 |
| `15.3-11-circular-weld-bending.webp` | Khurmi Ch. 10, Fig. 10.10 (p. 351) | 4 |
| `15.3-12-long-weld-torsion.webp` | Khurmi Ch. 10, Fig. 10.11 (p. 352) | 4 |
| `15.3-13-butt-welds.webp` | Khurmi Ch. 10, Fig. 10.14 (p. 353) | 5 |
| `15.3-14-unsymmetrical-section.webp` | Khurmi Ch. 10, Fig. 10.20 (p. 360) | 6 |
| `15.3-15-eccentric-case-1.webp` | Khurmi Ch. 10, Fig. 10.22 (p. 361) | 7 |
| `15.3-16-eccentric-case-2.webp` | Khurmi Ch. 10, Fig. 10.23 (p. 362) | 7 |
| `15.3-17-bracket-example-10-13.webp` | Khurmi Ch. 10, Figs. 10.28 and 10.29 (p. 369) | 7 |
| `15.3-18-max-shear-plane-fillet.webp` | Drawn schematic and plot after Khurmi Example 10.7 (pp. 357-359) | 4 |
| `15.3-19-stress-concentration-locations.webp` | Drawn schematic of fatigue $K$ sites after Khurmi Table 10.6 (p. 354) | 5 |

[^llovido-b-notation]: Llovido denotes the fillet leg dimension as $b$ rather than $s$ and writes $t = b\cos 45^\circ$ and $F = 2\tau L b \cos 45^\circ$. The physics and numerical values are identical to Khurmi's $t = 0.707s$. *(Llovido Sec. T, p. 86)*

[^khurmi-ratio]: Khurmi rounds the transverse limiting load coefficient $1.6569$ down to $1.65$ and then computes $1.414/1.65 = 0.857$. Using unrounded coefficients gives $\sqrt{2} / [2 / (\sin 67.5^\circ(\cos 67.5^\circ + \sin 67.5^\circ))] = 1.4142 / 1.6569 = 0.8536$. *(Khurmi Ch. 10, p. 359)*

[^angle-centroid]: In Example 10.8, Khurmi computes the $200 \times 150 \times 10\text{ mm}$ angle centroid as $b = (190 \times 10 \times 95 + 150 \times 10 \times 5) / 3400 = 55.3\text{ mm}$, using $95\text{ mm}$ instead of $10 + 95 = 105\text{ mm}$ for the centroid of the upper $190\text{ mm}$ leg above the bottom edge. That slip shifts the printed lengths to $l_a = 104.2\text{ mm}$ and $l_b = 272.8\text{ mm}$. The exact centroid is $b = 60.88\text{ mm}$ which gives $l_a = 114.8\text{ mm}$ and $l_b = 262.4\text{ mm}$. *(Khurmi Ch. 10, p. 361)*
