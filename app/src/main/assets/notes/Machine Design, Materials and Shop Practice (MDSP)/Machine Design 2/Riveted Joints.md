---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Welded & riveted joints"
subtopic:
  - Welded & riveted joints
concepts:
  - rivet parts and riveting methods
  - lap and butt joints
  - chain and zig-zag riveting
  - pitch, back pitch, diagonal pitch, margin
  - caulking and fullering
  - tearing, shearing and crushing resistance
  - finite-width plate joints and hole-clearance convention
  - efficiency of a riveted joint
  - boiler longitudinal and circumferential joints (I.B.R.)
  - Lozenge (diamond) joint
  - eccentrically loaded riveted joint
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design (14th ed.), Ch. 9 Riveted Joints, pp. 281-340"
  - "Llovido, Machine Design Reviewer (Lecture, Rev. 0), Sec. S Riveted Joints, pp. 1-4 (PDF pp. 81-84)"
  - "AERC Handouts MD Day 6 (AERC Day 35), Sec. V Riveted Joints, pp. 7-8"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - joints
semester: 4th Year - 2nd Semester
needs:
  - "[[Combined Loadings and Thin-Walled Pressure Vessels]]"
  - "[[Screws and Fasteners]]"
---
# Riveted Joints

> [!abstract] Overview
> - **Section 1** gives the physical anatomy of a rivet, hole preparation, hot and cold driving, rivet materials, and standard boiler head proportions.
> - **Section 2** classifies lap and butt joints, explains why offset lap pulls bend the seam, and contrasts chain with zig-zag layouts.
> - **Section 3** defines pitch, back pitch, diagonal pitch, and margin, then explains how caulking and fullering seal boiler seams against steam leaks.
> - **Section 4** translates the four physical failure modes into tearing, shearing, and crushing resistances and joint efficiency for both per-pitch seams and finite-width plates (Worked Examples 1 to 4).
> - **Section 5** applies the Indian Boiler Regulations (I.B.R.) to longitudinal butt seams and circumferential lap seams of pressure vessels (Worked Examples 5 to 10).
> - **Section 6** explains the Lozenge (diamond) structural joint and how removing only one hole at the outermost row approaches uniform plate strength.
> - **Section 7** develops direct plus torsional secondary shear in eccentrically loaded riveted brackets (Worked Examples 11 and 12).
> - **Section 8** tests reasoning with eight folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** R. S. Khurmi and J. K. Gupta, *A Textbook of Machine Design* (14th ed.), Chapter 9, cited as *(Khurmi Ch. 9, p. n)* using the book's printed page numbers; A. U. Llovido, *Machine Design Reviewer (Lecture)*, Revision 0, Section S, cited as *(Llovido Sec. S, p. n)*; and AERC *Handouts MD Day 6 (AERC Day 35)*, Section V, cited as *(AERC Day 35, p. n)*.

**How to read this pack.** Continuous seams such as boiler shells are analyzed over **one pitch length** $p$, whereas short structural straps are analyzed over the **full plate width** $L$. In either case, compute the three load capacities of the strip (plate tearing, rivet shearing, and rivet crushing). The joint fails at the smallest of those three loads, and its efficiency is that smallest load divided by the tensile capacity of the unpunched solid plate. Sections 4 and 5 carry the core boiler calculations, while Section 7 treats the eccentric bracket under combined direct shear and twisting.

**Assumed background.** Thin-walled cylindrical hoop stress $\sigma_h = pD/(2t)$, longitudinal stress $\sigma_L = pD/(4t)$, and seam efficiency come from [[Combined Loadings and Thin-Walled Pressure Vessels]] and are extended to boiler design in [[Pressure Vessels]]. The contrast between temporary threaded clamping and permanent fastening, along with centroidal eccentric-group mechanics, builds on [[Screws and Fasteners]]. Direct tensile, shear, and bearing stress definitions come from [[Introduction to Machine Design]]. The permanent-joint companion covering fusion seams is [[Welded Joints]].

## 1. Rivets and riveting

Picture two heavy steel boiler plates or bridge gussets that must stay locked together for decades under vibration, steam pressure, or heavy shear. A rivet starts as a smooth, short cylindrical pin with one preformed dome at one end. Workers heat or press the pin through aligned holes in both plates, brace the preformed head against a heavy steel dolly, and hammer or squeeze the protruding tail into a second head so the plates are permanently trapped between both heads. Once driven, the joint cannot be dismantled without chiselling or drilling off the heads.

> [!info] Rivet
> A **rivet** is a **short cylindrical bar with a head integral to it**. The cylindrical portion is the **shank** (or body), and the lower end of the shank is the **tail**, which is forged into a second head (the **point**) during driving.
>
> *(Khurmi Ch. 9, p. 281; Llovido Sec. S, p. 1)*

Rivets form **permanent fastenings** because taking the joint apart destroys the fastener. Khurmi ranks permanent fastenings in ascending order of strength as soldered, brazed, welded, and riveted joints, whereas screwed joints (covered in [[Screws and Fasteners]]), keys, cotters, pins, and splines are **temporary** fastenings *(Khurmi Ch. 9, pp. 281-282)*. Although modern boiler construction uses welding for most pressure shells, riveted joints remain standard in light-metal aircraft skins, structural repairs, and board-exam problems on pressure-vessel and bracket design *(Llovido Sec. S, p. 1; AERC Day 35, p. 7)*.

**Hole preparation and driving methods** *(Khurmi Ch. 9, pp. 282-283; AERC Day 35, p. 7)*:

- **Punched and drilled holes.** Punching is fastest and cheapest, so shops use it on thin structural plates. Pressure-vessel plates are **drilled** (or punched undersize and reamed) because punching shears and cold-works the metal rim around the hole and leaves micro-cracks that invite brittle tearing under cyclic pressure.
- **Hole clearance.** To let the cold or red-hot shank slide easily through misaligned plates, the hole is made larger than the nominal rivet shank: **1.5 mm larger** in metric structural and boiler work *(Khurmi Ch. 9, p. 283)*, or **1/16 in (1.5875 mm) larger** in English and Philippine board practice *(AERC Day 35, p. 7)*. During driving, the shank upsets radially until it fills the hole completely, so stress calculations use the **driven hole diameter** $d$.
- **Cold and hot riveting.** Cold riveting is used for structural work and steel rivets up to **12 mm** diameter because larger cold shanks require excessive forging force and work-harden before filling the hole. **Hot riveting** is used for larger rivets and leak-proof pressure joints. As a red-hot rivet cools from forging temperature, thermal contraction shortens the shank and pulls the plates tightly together. That clamping friction helps keep the seam steam-tight.

![[15.2-01-methods-of-riveting.webp|460]]
*Fig. 9.2. Riveting: (a) the die forms the tail against a backing-up bar; (b) the finished point fills the hole. (Khurmi Ch. 9, p. 282)*

> [!tip] Quick fact
> **Rivet material requirements:** Rivet metal must be tough and ductile so the tail upsets without cracking and absorbs shock without brittle shear. Common materials are low-carbon steel, nickel steel, brass, aluminium, and copper. Indian standards require at least **26% elongation**, a **180° cold bend** without cracking, and a hot head that flattens to **2.5 times the shank diameter** without cracking. *(Khurmi Ch. 9, p. 283)*

> [!tip] Quick fact
> **Hole-clearance convention (PRC board rule):** Before driving, the rivet shank diameter is **1/16 in (1.58 mm)** smaller than the rivet hole (or **1 to 1.5 mm** smaller in metric Khurmi tables). After driving, the rivet expands to fill the hole, so the effective rivet diameter equals the **hole diameter**. *(AERC Day 35, p. 7; Khurmi Ch. 9, p. 283)*

**Rivet head shapes and why each is chosen** *(Khurmi Ch. 9, p. 285)*:

- **Snap (cup) heads** are the standard choice for structural frames and machine riveting because a semicircular die shapes them quickly with uniform bearing around the hole.
- **Countersunk heads** sit flush with the plate surface, making them essential in ship hulls and aircraft skins where protruding heads would create fluid drag or obstruct sliding parts.
- **Conical (conoidal) heads** are tapered for manual hand-hammering where machine dies cannot reach.
- **Pan heads** provide the **maximum strength** because their deep, flat-topped profile resists head shear-off and prying under high steam pressure, though they are harder to form.

![[15.2-02-boiler-rivet-heads.webp|540]]
*Fig. 9.5. Rivet heads for boiler work, with proportions in terms of the shank diameter $d$. (Khurmi Ch. 9, p. 285)*

## 2. Types of riveted joints

Imagine joining two flat steel plates edge to edge. You can either slide one plate on top of the other and pin straight through the overlap, or butt their square edges together and bridge the seam with a cover plate (strap) on one or both faces. That geometric choice determines both how many shear planes cross each rivet and whether the pulling force tries to bend the seam out of line.

> [!info] Lap joint and butt joint
> In a **lap joint**, one plate **overlaps** the other and the two plates are riveted directly together.
>
> In a **butt joint**, the main plates **butt** (touch) edge to edge in the same plane, and a **cover plate (strap)** is riveted across the seam on one side (**single-strap butt joint**) or both sides (**double-strap butt joint**).
>
> *(Khurmi Ch. 9, p. 286; Llovido Sec. S, p. 1)*

Joints are further classified by the number of rivet rows and how adjacent rows align *(Khurmi Ch. 9, pp. 286-287; Llovido Sec. S, pp. 1-2)*:

- **Row count.** A joint is **single, double, triple, or quadruple riveted** according to the number of rows in a lap joint, or the number of rows **on each side of the butt seam** in a butt joint.
- **Chain riveting.** Rivets in adjacent rows sit directly opposite one another along lines perpendicular to the seam.
- **Zig-zag riveting.** Every rivet in one row sits midway between two rivets of the adjacent row. Staggering keeps the plates from splitting cleanly across a tight line of holes and allows a smaller back pitch than chain riveting for the same diagonal clearance.

![[15.2-03-lap-joints.webp|540]]
*Fig. 9.6. (a) Single riveted lap joint; (b) double riveted, chain; (c) double riveted, zig-zag. Symbols $p$, $p_b$, $p_d$, and $m$ are defined in Section 3. (Khurmi Ch. 9, p. 286)*

**Why lap joints are limited to light loads:** In a lap joint, the mid-planes of the two pulled plates are offset vertically by one plate thickness $t$. Those two equal and opposite pulls $P$ form a **bending couple** $M = P\,t$ that tries to bend the plates until the pulls line up. That bending pries the rivet heads in tension and accelerates fatigue. In a **double-strap butt joint**, the main plates lie in one plane and the load splits symmetrically across the top and bottom straps, so the bending couple cancels and every rivet works in **double shear**. Butt joints therefore carry heavy boiler and structural loads *(Khurmi Ch. 9, p. 287)*.

![[15.2-16-lap-bending-couple.webp|540]]
*Physical comparison of load paths: (a) offset pulls in a lap joint create a bending couple $M = P\,t$; (b) symmetric load transfer in a double-strap butt joint eliminates bending and puts each rivet in double shear.*

![[15.2-04-triple-lap-and-single-butt.webp|460]]
*Figs. 9.7 and 9.8. Triple riveted lap joint (chain and zig-zag) and a single riveted double strap butt joint. (Khurmi Ch. 9, p. 287)*

![[15.2-05-double-riveted-butt-joints.webp|480]]
*Figs. 9.9 and 9.10. Double riveted double strap butt joints, with equal straps (top) and with unequal straps and zig-zag riveting (bottom). (Khurmi Ch. 9, p. 288)*

In heavy boiler longitudinal seams, designers frequently use **unequal cover straps** (Fig. 9.11): the inner strap is wide enough to catch the outermost row of rivets, while the outer strap stops short of that row. Leaving out every second rivet in the outermost row increases the net plate width between outer holes where the main plate carries 100% of the pull, raising efficiency above 80%, while placing those outer-row rivets in single shear instead of double shear *(Khurmi Ch. 9, pp. 288-289)*.

![[15.2-06-triple-riveted-butt-joint.webp|440]]
*Fig. 9.11. Triple riveted double strap butt joint with unequal straps: the outer row has half as many rivets and sits in single shear, the standard boiler longitudinal seam. (Khurmi Ch. 9, p. 289)*

> [!tip] Quick fact
> **Shear planes by joint type:** Lap joints and single-strap butt joints place every rivet in **single shear** (1 shear plane). Double-strap butt joints with equal straps place every rivet in **double shear** (2 shear planes). Double-strap butt joints with **unequal straps** place the inner rows in double shear and the outermost row (passing only through the wide strap) in **single shear**. *(Khurmi Ch. 9, pp. 286-291)*

## 3. Joint geometry with caulking and fullering

Look down onto a riveted boiler seam from above. Four spacing dimensions control whether the seam stays tight without tearing like perforated paper: how far apart rivets sit along the seam, how far back the next row sits, the diagonal distance between staggered rivets, and how much metal stands between the outer holes and the raw plate edge. Even with tight spacing, tiny microscopic gaps remain between overlapping steel plates, so boiler makers mechanically forge the bevelled plate edge tightly against the lower plate to stop high-pressure steam from weeping through.

> [!info] Pitch, back pitch, diagonal pitch, and margin
> - **Pitch** ($p$): centre-to-centre distance between adjacent rivets **measured parallel to the seam** in the same row.
> - **Back pitch** ($p_b$): perpendicular distance between the centre lines of **successive rows** of rivets.
> - **Diagonal pitch** ($p_d$): centre-to-centre distance between adjacent rivets in neighbouring rows of a **zig-zag** joint.
> - **Margin** (or marginal pitch, $m$): distance from the centre of a rivet hole to the **nearest edge** of the plate.
>
> *(Khurmi Ch. 9, p. 288; Llovido Sec. S, p. 2)*

If the pitch $p$ is too small, the remaining strip of plate between holes tears too easily. If $p$ is too large, the plate edge springs open between rivets under steam pressure and leaks even after sealing. Similarly, if the margin $m$ is smaller than **$1.5d$**, the rivet pushes a wedge of metal straight out through the free edge of the plate.

> [!info] Caulking and fullering
> **Caulking** is the operation of sealing a riveted joint against fluid leakage by driving a blunt chisel-like caulking tool (about 5 mm thick, 38 mm wide, edge ground to 80°) along the plate edge, which is planed to a 75° to 80° bevel. The blows burr the bevelled edge tightly against the lower plate to form a metal-to-metal seal, and rivet heads are similarly turned down.
>
> **Fullering** uses a flat-ended tool whose thickness at the working tip equals the full thickness of the plate. Because the force presses across the entire bevel face rather than a narrow lip, fullering produces a cleaner seal with far less risk of scoring or grooving the underlying plate, so it has largely replaced caulking in boiler shops.
>
> *(Khurmi Ch. 9, pp. 289-290)*

![[15.2-07-caulking-fullering.webp|460]]
*Fig. 9.12. (a) Caulking, with the plate edge burred down at A; (b) fullering across the full plate thickness. (Khurmi Ch. 9, p. 289)*

> [!tip] Quick fact
> **Minimum geometric guardrails:** Keep margin $m = 1.5d$ to prevent edge tear-out, keep pitch $p \ge 2d$ so driving dies clear adjacent heads, and prefer **fullering** over caulking on thick boiler plates because a full-thickness tool avoids gouging the plate below. *(Khurmi Ch. 9, pp. 289-290, 297)*

## 4. Failure modes and joint efficiency

Pull a riveted strip in a tensile testing machine until it breaks. Depending on whether the plate is thin, the rivets are small, or the bearing stress is high, the joint gives way in one of four physical ways: a rivet can rip straight out through the plate edge, the plate can snap along the perforated line of holes, the rivet shanks can slice across like scissors at the interface between plates, or the hard shank can squash the hole wall into an oval until the joint goes loose. Every riveted-joint calculation is simply the math translation of those four physical failure mechanisms.

Let $d$ be the **rivet hole diameter**, $t$ the main plate thickness, $p$ the pitch, and $n$ the number of rivets per pitch length (on one side of the seam for a butt joint). The four failure modes and their resisting loads per pitch length are *(Khurmi Ch. 9, pp. 290-292; Llovido Sec. S, pp. 2-4)*:

1. **Tearing of the plate at an edge (margin failure).** The rivet pushes out the metal plug ahead of it. Setting the margin to $m = 1.5d$ prevents this mode in practice, so it is checked geometrically rather than by a separate stress formula.
2. **Tearing of the plate across a row of rivets.** Across one pitch width $p$, one hole of diameter $d$ removes metal so the net resisting cross-section is $A_t = (p - d)\,t$. The pull required to tear the plate is:

$$P_t = (p - d)\,t\,\sigma_t$$

3. **Shearing of the rivets.** Each rivet resists sliding across its circular cross-section $\frac{\pi}{4}d^2$ on one plane in a lap or single-strap butt joint (**single shear**), or on two planes in a double-strap butt joint (**double shear**). Because imperfect load sharing and slight shank bending prevent both planes from reaching peak shear simultaneously in real boilers and bridges, codes reduce the theoretical double-shear factor of $2$ to **$1.875$** under the Indian Boiler Regulations (I.B.R.) and **$1.75$** in structural steel work:

$$P_s = n\,\frac{\pi}{4}d^2\tau \;\text{(single shear)}$$

$$P_s = 2\,n\,\frac{\pi}{4}d^2\tau \;\text{(double shear, theory)} \qquad P_s = 1.875\,n\,\frac{\pi}{4}d^2\tau \;\text{(double shear, I.B.R.)}$$

4. **Crushing (bearing) of the rivet or plate.** The cylindrical shank presses against the semicircular wall of the hole and elongates the hole into an oval. Although stress varies around the arc, engineering design uses the uniform **projected area** $d\,t$ per rivet against the main plate:

$$P_c = n\,d\,t\,\sigma_c$$

![[15.2-08-tearing-failures.webp|480]]
*Figs. 9.13 and 9.14. Tearing at an edge (prevented by $m = 1.5d$) and tearing across a row of rivets through net width $p - d$. (Khurmi Ch. 9, p. 290)*

![[15.2-09-shearing-of-rivets.webp|420]]
*Figs. 9.15 and 9.16. Rivets shear on one plane in a lap or single-strap butt joint and on two planes in a double-strap butt joint. (Khurmi Ch. 9, p. 291)*

![[15.2-10-crushing-of-rivet.webp|260]]
*Fig. 9.17. Crushing (bearing) failure: the rivet presses the hole into an oval over projected area $d\,t$. (Khurmi Ch. 9, p. 292)*

### 4.1 Joint strength and finite-width plates

> [!info] Strength and efficiency of a riveted joint
> The **strength** of a riveted joint is the **least of $P_t$, $P_s$, and $P_c$**, because the joint fails as soon as its weakest mode reaches its limit.
>
> The **efficiency** $\eta$ is the ratio of the joint strength to the tensile strength of the **unpunched solid plate** of the same width ($P = p\,t\,\sigma_t$ per pitch):
>
> $$\eta = \frac{\min(P_t,\ P_s,\ P_c)}{p\,t\,\sigma_t}$$
>
> *(Khurmi Ch. 9, pp. 292-293; Llovido Sec. S, p. 4)*

When a problem specifies a **finite plate width** $L$ holding $n$ rivets in a single row (common in Philippine ME board exams and AERC handouts) instead of a repeating pitch $p$, replace $p$ by $L$ and subtract all $n$ holes across the tearing plane *(AERC Day 35, p. 7)*:

$$F_u = S_t\,t\,L, \qquad F_t = S_t\,t\,(L - nD), \qquad F_s = S_s\,n\,\frac{\pi}{4}D^2, \qquad F_b = S_b\,n\,t\,D, \qquad \eta = \frac{\min(F_t,\,F_s,\,F_b)}{F_u}$$

Here $D$ is the driven rivet hole diameter, $S_t$ is allowable tensile stress, $S_s$ is allowable shear stress, and $S_b$ is allowable bearing (crushing) stress.

> [!tip] Quick fact
> **Two critical counting rules:**
> 1. The same rivet count $n$ appears in both $P_s$ and $P_c$. Even in double shear, crushing still uses **one** projected area $d\,t$ per rivet against the main plate (not $2dt$).
> 2. Efficiency cannot exceed $(p - d)/p$ (or $(L - nD)/L$ for a finite plate), because drilling holes always reduces the solid plate cross-section. *(Khurmi Ch. 9, pp. 292-293)*

> [!example] Worked Example 1. Rupture load and working stresses (Khurmi Example 9.1)
> A double riveted lap joint joins 15 mm plates with 25 mm rivets at 75 mm pitch. Ultimate stresses are 400 MPa in tension, 320 MPa in shear, and 640 MPa in crushing. Find the minimum force per pitch that ruptures the joint, and the actual working stresses at a factor of safety of 4. *(Khurmi Ch. 9, p. 293)*
>
> **Basis.** Double riveted lap joint gives $n = 2$ rivets per pitch in single shear; rivet diameter is used directly as $d = 25\text{ mm}$.
>
> **1. Ultimate resistances per pitch**
>
> $$P_{tu} = (p - d)\,t\,\sigma_{tu} = (75 - 25)(15)(400) = 300\,000\text{ N} = 300\text{ kN}$$
>
> $$P_{su} = n\,\frac{\pi}{4}d^2\tau_u = 2 \times \frac{\pi}{4}(25)^2(320) = 314\,159\text{ N} \approx 314.2\text{ kN}$$
>
> $$P_{cu} = n\,d\,t\,\sigma_{cu} = 2(25)(15)(640) = 480\,000\text{ N} = 480\text{ kN}$$
>
> The minimum rupture load is **$300\text{ kN}$** (plate tearing governs).
>
> **2. Safe working load and actual stresses at $\text{F.S.} = 4$**
>
> $$P_{\text{safe}} = \frac{300\,000}{4} = 75\,000\text{ N}$$
>
> $$\sigma_t = \frac{P_{\text{safe}}}{(p - d)\,t} = \frac{75\,000}{(75 - 25)(15)} = \frac{75\,000}{750} = 100\text{ MPa}$$
>
> $$\tau = \frac{P_{\text{safe}}}{n\,\frac{\pi}{4}d^2} = \frac{75\,000}{2 \times \frac{\pi}{4}(25)^2} = \frac{75\,000}{981.75} = 76.4\text{ MPa}$$
>
> $$\sigma_c = \frac{P_{\text{safe}}}{n\,d\,t} = \frac{75\,000}{2(25)(15)} = \frac{75\,000}{750} = 100\text{ MPa}$$
>
> > [!success] Answer
> > Rupture load = **300 kN** per pitch (tearing); working stresses = **100 MPa** (tension), **76.4 MPa** (shear), and **100 MPa** (crushing).

> [!example] Worked Example 2. Efficiencies of single and double riveted lap joints (Khurmi Example 9.2)
> Plates of 6 mm thickness are joined with 20 mm rivets. Allowable stresses are $\sigma_t = 120\text{ MPa}$, $\tau = 90\text{ MPa}$, and $\sigma_c = 180\text{ MPa}$. Find the efficiency of (1) a single riveted lap joint with 50 mm pitch and (2) a double riveted lap joint with 65 mm pitch. *(Khurmi Ch. 9, pp. 293-295)*
>
> **Basis.** Lap joints operate in single shear; $n = 1$ for single riveted and $n = 2$ for double riveted.
>
> **1. Single riveted lap joint ($n = 1$, $p = 50\text{ mm}$)**
>
> $$P_t = (50 - 20)(6)(120) = 21\,600\text{ N}$$
>
> $$P_s = 1 \times \frac{\pi}{4}(20)^2(90) = 28\,274\text{ N}$$
>
> $$P_c = 1(20)(6)(180) = 21\,600\text{ N}$$
>
> $$P_{\text{solid}} = p\,t\,\sigma_t = (50)(6)(120) = 36\,000\text{ N}$$
>
> $$\eta_1 = \frac{21\,600}{36\,000} = 0.60 = 60.0\%$$
>
> **2. Double riveted lap joint ($n = 2$, $p = 65\text{ mm}$)**
>
> $$P_t = (65 - 20)(6)(120) = 32\,400\text{ N}$$
>
> $$P_s = 2 \times \frac{\pi}{4}(20)^2(90) = 56\,549\text{ N}$$
>
> $$P_c = 2(20)(6)(180) = 43\,200\text{ N}$$
>
> $$P_{\text{solid}} = (65)(6)(120) = 46\,800\text{ N}$$
>
> $$\eta_2 = \frac{32\,400}{46\,800} = 0.6923 = 69.2\%$$
>
> > [!success] Answer
> > Single riveted efficiency = **60.0%**; double riveted efficiency = **69.2%**.

> [!example] Worked Example 3. Double riveted double strap butt joint (Khurmi Example 9.3)
> A double riveted double cover butt joint joins 20 mm plates with 25 mm rivets at 100 mm pitch. Allowable stresses are $\sigma_t = 120\text{ MPa}$, $\tau = 100\text{ MPa}$, and $\sigma_c = 150\text{ MPa}$. Taking double shear as twice single shear, find the joint efficiency. *(Khurmi Ch. 9, p. 295)*
>
> **Basis.** Equal double straps give $n = 2$ rivets per pitch on each side of the butt seam, in double shear with factor 2.
>
> **1. Three resisting loads per pitch**
>
> $$P_t = (100 - 25)(20)(120) = 180\,000\text{ N}$$
>
> $$P_s = 2 \times 2 \times \frac{\pi}{4}(25)^2(100) = 196\,350\text{ N}$$
>
> $$P_c = 2(25)(20)(150) = 150\,000\text{ N}$$
>
> **2. Efficiency**
>
> $$P_{\text{solid}} = (100)(20)(120) = 240\,000\text{ N}$$
>
> $$\eta = \frac{150\,000}{240\,000} = 0.625 = 62.5\%$$
>
> > [!success] Answer
> > Efficiency = **62.5%**; rivet/plate crushing governs.

> [!example] Worked Example 4. Finite-width single riveted lap joint with hole clearance (AERC Day 35, p. 8)
> Consider a 304.8 mm wide section of a single riveted lap joint made with 6.35 mm plates and 6 rivets of 15.87 mm diameter. Rivet holes are 1.58 mm larger in diameter than the rivets. Design stresses are $S_s = 589\text{ kg/cm}^2$ in shear, $S_b = 1406\text{ kg/cm}^2$ in bearing, and $S_t = 703\text{ kg/cm}^2$ in tension. Calculate: (A) solid unpunched plate capacity, (B) plate tearing capacity, (C) rivet shearing capacity, (D) rivet bearing capacity, and (E) joint efficiency. *(AERC Day 35, p. 8)*
>
> **Basis.** Convert all dimensions to centimetres to match $\text{kg/cm}^2$ (kilogram-force per square centimetre): $L = 30.48\text{ cm}$, $t = 0.635\text{ cm}$. After driving, each rivet fills the hole, so $D = 15.87 + 1.58 = 17.45\text{ mm} = 1.745\text{ cm}$ for all three failure modes.
>
> **1. Unpunched solid plate capacity**
>
> $$F_u = S_t\,t\,L = (703)(0.635)(30.48) = 13\,606.4\text{ kg}$$
>
> **2. Plate tearing capacity across 6 holes**
>
> $$F_t = S_t\,t\,(L - nD) = (703)(0.635)\bigl(30.48 - 6(1.745)\bigr) = (446.405)(20.01) = 8\,932.6\text{ kg}$$
>
> **3. Rivet shearing capacity (6 rivets, single shear)**
>
> $$F_s = S_s\,n\,\frac{\pi}{4}D^2 = (589)(6)\frac{\pi}{4}(1.745)^2 = 8\,451.8\text{ kg}$$[^aerc35]
>
> **4. Rivet bearing (crushing) capacity**
>
> $$F_b = S_b\,n\,t\,D = (1406)(6)(0.635)(1.745) = 9\,347.7\text{ kg}$$
>
> **5. Joint efficiency**
>
> $$\eta = \frac{\min(F_t,\,F_s,\,F_b)}{F_u} = \frac{8\,451.8}{13\,606.4} = 0.6212 = 62.1\%$$
>
> > [!success] Answer
> > (A) $F_u = \mathbf{13\,606.4\text{ kg}}$, (B) $F_t = \mathbf{8\,932.6\text{ kg}}$, (C) $F_s = \mathbf{8\,451.8\text{ kg}}$ (governs), (D) $F_b = \mathbf{9\,347.7\text{ kg}}$, (E) $\eta = \mathbf{62.1\%}$.

![[15.2-17-finite-plate-aerc-joint.webp|520]]
*Finite-width single riveted lap joint for Worked Example 4 ($L = 304.8\text{ mm}$, $t = 6.35\text{ mm}$, $n = 6$ rivets, driven hole diameter $D = 17.45\text{ mm}$). (Based on AERC Day 35, pp. 7-8)*

## 5. Boiler joints (Indian Boiler Regulations)

A cylindrical steam boiler shell is built by rolling flat steel plates into circular rings and riveting the rings together. Each ring has a **longitudinal seam** running parallel to the cylinder axis, and adjacent rings meet at **circumferential (girth) seams** running around the circle. From [[Combined Loadings and Thin-Walled Pressure Vessels]] and [[Pressure Vessels]], internal pressure $P$ creates a hoop stress $\sigma_h = PD/(2t)$ across the longitudinal seam that is **twice** the axial stress $\sigma_L = PD/(4t)$ across the circumferential seam. Boiler makers therefore build longitudinal seams as high-efficiency **double-strap butt joints** and stagger them from ring to ring, whereas circumferential seams carry only half the stress and use simpler **lap joints** *(Khurmi Ch. 9, pp. 295-296)*.

**Standard design assumptions** *(Khurmi Ch. 9, p. 296)*: load is shared equally among all rivets; tensile stress is uniform across the net plate between holes; shear and crushing stresses are uniform over their resisting areas; rivets carry no bending; holes do not introduce stress concentration; driven rivets fill their holes completely; and friction between clamped plates is neglected as an extra safety margin.

![[15.2-11-boiler-long-and-circ-joints.webp|480]]
*Fig. 9.18. A triple riveted butt joint on the longitudinal seam meeting a double riveted zig-zag lap joint on the circumferential seam. (Khurmi Ch. 9, p. 300)*

### 5.1 Longitudinal butt joint: the I.B.R. procedure

*(Khurmi Ch. 9, pp. 296-299)*

1. **Shell thickness** from thin-shell hoop stress plus a **1 mm corrosion allowance** so rusting over service life does not thin the wall below safe limits:
   $$t = \frac{P\,D}{2\sigma_t\eta_l} + 1\text{ mm}$$
   Never take shell thickness less than **7 mm**. Estimate initial efficiency $\eta_l$ from Table 9.1; the I.B.R. caps allowable joint efficiency at **85%** for the best commercial seam and requires a factor of safety of at least **4** (Table 9.2 lists 4 to 4.75).
2. **Rivet hole diameter** by **Unwin's formula** when $t > 8\text{ mm}$:
   $$d = 6\sqrt{t}\text{ (mm)}$$
   For thin plates ($t \le 8\text{ mm}$), Unwin's rule gives an oversized rivet that crushes the plate before shearing, so instead find $d$ by equating shearing resistance to crushing resistance ($P_s = P_c$). Never allow $d < t$, or the punch risks crushing during hole making. Round $d$ up to the next standard hole diameter (Table 9.3).
3. **Pitch** by balancing plate tearing against rivet shearing ($P_t = P_s$). To preserve die clearance while keeping the caulked edge steam-tight between rivets, enforce $2d \le p \le p_{\max}$, where the I.B.R. maximum pitch is:
   $$p_{\max} = C\,t + 41.28\text{ mm}$$
   with $C$ from Table 9.5. If the balanced pitch exceeds $p_{\max}$, cut it down to $p_{\max}$.
4. **Back pitch** (row-to-row spacing):
   - Equal rivets per row: $p_b = 0.33p + 0.67d$ (zig-zag) or $p_b = 2d$ (chain).
   - Halved outer row with zig-zag inner rows: $p_b = 0.2p + 1.15d$ between the outer row and the next row, and $p_b = 0.165p + 0.67d$ between full inner rows.
5. **Strap thickness** (minimum **10 mm** in I.B.R. boiler practice; empirical factors keep the straps from tearing before the main plate):
   - Double equal straps, chain riveted: $t_1 = 0.625t$.
   - Double equal straps with alternate outer rivets omitted: $t_1 = 0.625t\,\dfrac{p - d}{p - 2d}$.
   - Double unequal straps: wide inside strap $t_1 = 0.75t$, narrow outside strap $t_2 = 0.625t$.
   - Single strap: $t_1 = 1.125t$.
6. **Margin**: $m = 1.5d$.

| Rivets per pitch length | Lap joint | Butt, single strap | Butt, double strap |
|---|---|---|---|
| 1 | 1.31 | 1.53 | 1.75 |
| 2 | 2.62 | 3.06 | 3.50 |
| 3 | 3.47 | 4.05 | 4.63 |
| 4 | 4.17 | | 5.52 |
| 5 | | | 6.00 |

*Table 9.5. Constant $C$ in the I.B.R. maximum pitch formula $p_{\max} = Ct + 41.28\text{ mm}$. (Khurmi Ch. 9, p. 298)*

| Joint | Lap, efficiency % | Double strap butt, efficiency % |
|---|---|---|
| Single riveted | 45 to 60 | 55 to 60 |
| Double riveted | 63 to 70 | 70 to 83 |
| Triple riveted | 72 to 80 | 80 to 90 |
| Quadruple riveted | | 85 to 94 |

*Table 9.1. Typical efficiencies of commercial boiler joints. (Khurmi Ch. 9, p. 296)*

> [!tip] Quick fact
> **Standard rivet-hole increments (Table 9.3):** Up to 24 mm rivet shanks, the standard hole is **1 mm larger** than the shank (13, 15, 17, 19, 21, 23, 25 mm). Above 24 mm, the hole is **1.5 mm larger** (28.5, 31.5, 34.5, 37.5 mm) and slightly larger still for the biggest rivets. A 22 mm rivet goes in a 23 mm hole. *(Khurmi Ch. 9, p. 297)*

> [!tip] Quick fact
> **I.B.R. hard limits:** Minimum boiler shell thickness = **7 mm**; corrosion allowance = **+1 mm**; maximum permitted joint efficiency = **85%**; minimum factor of safety = **4**; double-shear factor = **1.875**; minimum strap thickness = **10 mm** (though textbook exercises occasionally report unrounded $0.625t$ on thin plates). *(Khurmi Ch. 9, pp. 296-299)*

> [!example] Worked Example 5. Zig-zag lap joint for 13 mm plates (Khurmi Example 9.4)
> Design a double riveted zig-zag lap joint for 13 mm plates with $\sigma_t = 80\text{ MPa}$, $\tau = 60\text{ MPa}$, and $\sigma_c = 120\text{ MPa}$. State how the joint fails and find its efficiency. *(Khurmi Ch. 9, pp. 301-302)*
>
> **Basis.** $t = 13\text{ mm} > 8\text{ mm}$ allows Unwin's formula; double riveted lap gives $n = 2$ in single shear with $C = 2.62$ (Table 9.5).
>
> **1. Rivet hole diameter**
>
> $$d = 6\sqrt{t} = 6\sqrt{13} = 21.63\text{ mm} \;\Rightarrow\; \text{use standard hole } d = 23\text{ mm (22 mm rivet)}$$
>
> **2. Pitch**
>
> $$P_s = 2 \times \frac{\pi}{4}(23)^2(60) = 49\,857\text{ N}$$
>
> $$(p - 23)(13)(80) = 49\,857 \;\Rightarrow\; p = 70.94\text{ mm} \;\Rightarrow\; \text{take } p = 71\text{ mm}$$
>
> $$p_{\max} = 2.62(13) + 41.28 = 75.34\text{ mm} > 71\text{ mm} \;\Rightarrow\; \text{adopt } p = 71\text{ mm}$$
>
> **3. Back pitch and margin**
>
> $$p_b = 0.33(71) + 0.67(23) = 38.84\text{ mm} \;\Rightarrow\; \text{use } 40\text{ mm}$$
>
> $$m = 1.5(23) = 34.5\text{ mm} \;\Rightarrow\; \text{use } 35\text{ mm}$$
>
> **4. Failure mode and efficiency**
>
> $$P_t = (71 - 23)(13)(80) = 49\,920\text{ N}$$
>
> $$P_s = 49\,857\text{ N}$$
>
> $$P_c = 2(23)(13)(120) = 71\,760\text{ N}$$
>
> $$\eta = \frac{49\,857}{(71)(13)(80)} = \frac{49\,857}{73\,840} = 0.6752 = 67.5\%$$
>
> > [!success] Answer
> > 22 mm rivets in 23 mm holes, $p = 71\text{ mm}$, $p_b = 40\text{ mm}$, $m = 35\text{ mm}$; fails by **rivet shearing** at **67.5%** efficiency.

> [!example] Worked Example 6. Thin plates: diameter from shear = crushing (Khurmi Example 9.5)
> Design a triple riveted zig-zag lap joint for 7 mm plates with $\sigma_t = 90\text{ MPa}$, $\tau = 60\text{ MPa}$, and $\sigma_c = 120\text{ MPa}$. *(Khurmi Ch. 9, pp. 303-304)*
>
> **Basis.** Because $t = 7\text{ mm} \le 8\text{ mm}$, equate $P_s = P_c$ instead of using Unwin's formula; $n = 3$ in single shear, $C = 3.47$ (Table 9.5).
>
> **1. Rivet hole diameter**
>
> $$3 \times \frac{\pi}{4}d^2(60) = 3\,d\,(7)(120) \;\Rightarrow\; d = \frac{4(7)(120)}{\pi(60)} = 17.83\text{ mm} \;\Rightarrow\; \text{standard hole } d = 19\text{ mm (18 mm rivet)}$$
>
> **2. Pitch**
>
> $$P_s = 3 \times \frac{\pi}{4}(19)^2(60) = 51\,035\text{ N}$$
>
> $$(p - 19)(7)(90) = 51\,035 \;\Rightarrow\; p = 100.0\text{ mm}$$
>
> $$p_{\max} = 3.47(7) + 41.28 = 65.57\text{ mm} < 100.0\text{ mm} \;\Rightarrow\; \text{adopt } p = 66\text{ mm}$$
>
> **3. Back pitch**
>
> $$p_b = 0.33(66) + 0.67(19) = 34.51\text{ mm} \approx 34.5\text{ mm}$$
>
> **4. Governing failure mode**
>
> $$P_t = (66 - 19)(7)(90) = 29\,610\text{ N}, \qquad P_s = 51\,035\text{ N}, \qquad P_c = 3(19)(7)(120) = 47\,880\text{ N}$$
>
> Tearing governs because cutting the pitch down to $p_{\max}$ reduces net plate width.
>
> > [!success] Answer
> > 18 mm rivets (19 mm holes), $p = 66\text{ mm}$, $p_b = 34.5\text{ mm}$; fails by **plate tearing**.

Whenever $p_{\max}$ forces the pitch below its balanced value, tearing becomes the weakest mode and the joint drops below its balanced efficiency.

> [!example] Worked Example 7. Single riveted double strap butt joint (Khurmi Example 9.6)
> Design a single riveted double strap butt joint for 10 mm plates with $\sigma_t = 80\text{ MPa}$ and $\tau = 60\text{ MPa}$. *(Khurmi Ch. 9, pp. 304-305)*
>
> **Basis.** $t = 10\text{ mm} > 8\text{ mm}$; $n = 1$ rivet per pitch in double shear with I.B.R. factor 1.875 and $C = 1.75$ (Table 9.5).
>
> **1. Rivet hole diameter**
>
> $$d = 6\sqrt{10} = 18.97\text{ mm} \;\Rightarrow\; \text{standard hole } d = 19\text{ mm (18 mm rivet)}$$
>
> **2. Pitch**
>
> $$P_s = 1 \times 1.875 \times \frac{\pi}{4}(19)^2(60) = 31\,897\text{ N}$$
>
> $$(p - 19)(10)(80) = 31\,897 \;\Rightarrow\; p = 58.87\text{ mm}$$
>
> $$p_{\max} = 1.75(10) + 41.28 = 58.78\text{ mm} \;\Rightarrow\; \text{book adopts } p = 60\text{ mm}$$
>
> **3. Strap thickness and efficiency**
>
> $$t_1 = 0.625(10) = 6.25\text{ mm}$$
>
> $$P_t = (60 - 19)(10)(80) = 32\,800\text{ N}$$
>
> $$\eta = \frac{31\,897}{(60)(10)(80)} = \frac{31\,897}{48\,000} = 0.6645 = 66.5\%$$
>
> > [!success] Answer
> > 18 mm rivets (19 mm holes), $p = 60\text{ mm}$, straps $6.25\text{ mm}$, efficiency **66.5%**.

> [!example] Worked Example 8. Longitudinal seam of a boiler (Khurmi Example 9.7)
> Design a double riveted double strap butt joint for the longitudinal seam of a 1.5 m diameter boiler working at 0.95 MPa. Take $\eta_l = 75\%$, $\sigma_t = 90\text{ MPa}$, $\sigma_c = 140\text{ MPa}$, and $\tau = 56\text{ MPa}$. *(Khurmi Ch. 9, pp. 305-306)*
>
> **Basis.** I.B.R. shell formula with +1 mm corrosion allowance; equal double straps with $n = 2$, double shear factor 1.875, $C = 3.50$ (Table 9.5).
>
> **1. Shell thickness**
>
> $$t = \frac{P\,D}{2\sigma_t\eta_l} + 1 = \frac{(0.95)(1500)}{2(90)(0.75)} + 1 = 11.56\text{ mm} \;\Rightarrow\; \text{use } t = 12\text{ mm}$$
>
> **2. Rivet hole diameter**
>
> $$d = 6\sqrt{12} = 20.78\text{ mm} \;\Rightarrow\; \text{standard hole } d = 21\text{ mm (20 mm rivet)}$$
>
> **3. Pitch**
>
> $$P_s = 2 \times 1.875 \times \frac{\pi}{4}(21)^2(56) = 72\,736\text{ N}$$
>
> $$(p - 21)(12)(90) = 72\,736 \;\Rightarrow\; p = 88.35\text{ mm}$$
>
> $$p_{\max} = 3.50(12) + 41.28 = 83.28\text{ mm} \;\Rightarrow\; \text{use } p = 84\text{ mm}$$
>
> **4. Back pitch, straps, and margin**
>
> $$p_b = 0.33(84) + 0.67(21) = 41.79\text{ mm} \;\Rightarrow\; \text{use } 42\text{ mm}$$
>
> $$t_1 = 0.625(12) = 7.5\text{ mm}, \qquad m = 1.5(21) = 31.5\text{ mm} \;\Rightarrow\; \text{use } 32\text{ mm}$$
>
> **5. Efficiency check**
>
> $$P_t = (84 - 21)(12)(90) = 68\,040\text{ N}, \qquad P_c = 2(21)(12)(140) = 70\,560\text{ N}$$
>
> $$\eta = \frac{68\,040}{(84)(12)(90)} = 0.75 = 75.0\%$$
>
> > [!success] Answer
> > $t = 12\text{ mm}$, 20 mm rivets (21 mm holes), $p = 84\text{ mm}$, $p_b = 42\text{ mm}$, straps $7.5\text{ mm}$, $m = 32\text{ mm}$; efficiency **75.0%** which meets the design target.

> [!example] Worked Example 9. Triple riveted boiler seam with halved outer row (Khurmi Example 9.9)
> Design a triple riveted double strap unequal-width butt joint for the longitudinal seam of a 1.25 m boiler at 2.5 MPa. Ultimate stresses are 420 MPa tension, 650 MPa crushing, and 300 MPa shear; take $\eta_l = 80\%$ and $\text{F.S.} = 5$. *(Khurmi Ch. 9, pp. 308-310)*
>
> **Basis.** Unequal straps (Fig. 9.11) place 5 rivets per outer pitch $p$: 4 inner rivets in double shear (factor 1.875) and 1 outer rivet in single shear; $C = 6.00$ (Table 9.5).
>
> **1. Allowable stresses and shell thickness**
>
> $$\sigma_t = \frac{420}{5} = 84\text{ MPa}, \qquad \sigma_c = \frac{650}{5} = 130\text{ MPa}, \qquad \tau = \frac{300}{5} = 60\text{ MPa}$$
>
> $$t = \frac{(2.5)(1250)}{2(84)(0.80)} + 1 = 24.25\text{ mm} \;\Rightarrow\; \text{use } t = 25\text{ mm}$$
>
> **2. Rivet hole diameter**
>
> $$d = 6\sqrt{25} = 30.0\text{ mm} \;\Rightarrow\; \text{standard hole } d = 31.5\text{ mm (30 mm rivet)}$$
>
> **3. Pitch**
>
> $$P_s = (4 \times 1.875 + 1)\frac{\pi}{4}(31.5)^2(60) = 8.5 \times \frac{\pi}{4}(31.5)^2(60) = 397\,449\text{ N}$$
>
> $$(p - 31.5)(25)(84) = 397\,449 \;\Rightarrow\; p = 220.8\text{ mm}$$
>
> $$p_{\max} = 6.00(25) + 41.28 = 191.28\text{ mm} \;\Rightarrow\; \text{book adopts } p = 196\text{ mm (inner rows } 98\text{ mm)}$$[^pmax]
>
> **4. Row spacing, straps, and margin**
>
> $$p_{b1} = 0.2(196) + 1.15(31.5) = 75.4\text{ mm} \;\Rightarrow\; \text{use } 76\text{ mm}$$
>
> $$p_{b2} = 0.165(196) + 0.67(31.5) = 53.4\text{ mm} \;\Rightarrow\; \text{use } 54\text{ mm}$$
>
> $$t_1 = 0.75(25) = 18.75\text{ mm} \;\Rightarrow\; 20\text{ mm (wide strap)}, \qquad t_2 = 0.625(25) = 15.6\text{ mm} \;\Rightarrow\; 16\text{ mm (narrow strap)}$$
>
> $$m = 1.5(31.5) = 47.25\text{ mm} \;\Rightarrow\; \text{use } 47.5\text{ mm}$$
>
> **5. Efficiency check (including the combined second-row failure path)**
>
> $$P_t = (196 - 31.5)(25)(84) = 345\,450\text{ N}$$
>
> $$P_s = 397\,449\text{ N}, \qquad P_c = 5(31.5)(25)(130) = 511\,875\text{ N}$$
>
> $$P_{t2 + s1} = (196 - 2 \times 31.5)(25)(84) + \frac{\pi}{4}(31.5)^2(60) = 279\,300 + 46\,759 = 326\,059\text{ N}$$
>
> $$\eta = \frac{326\,059}{(196)(25)(84)} = \frac{326\,059}{411\,600} = 0.7922 = 79.2\%$$
>
> > [!success] Answer
> > $t = 25\text{ mm}$, 30 mm rivets (31.5 mm holes), $p = 196\text{ mm}$ outer (98 mm inner), straps 20 mm and 16 mm, $m = 47.5\text{ mm}$; efficiency **79.2%** (governed by second-row tearing plus outer-rivet shear).

The fourth failure path in Step 5 is easy to overlook: the plate **cannot tear across the second row unless the single outer-row rivet shears at the same time**, so that combined path has resistance equal to tearing across two holes plus one rivet in single shear.

### 5.2 Circumferential lap joint

To join one circular boiler ring to the next, steam pressure pushing on the closed boiler end produces a total axial end thrust $F_{\text{end}} = \frac{\pi}{4}D^2 P$. That axial pull tries to slide the overlapping rings apart and places all $n$ rivets around the full girth in **single shear** *(Khurmi Ch. 9, pp. 299-301)*:

1. **Thickness and rivet hole diameter:** Keep the same $t$ and $d$ determined for the longitudinal joint.
2. **Total number of rivets** by equating total rivet shear resistance to axial pressure end thrust:
   $$n\,\frac{\pi}{4}d^2\tau = \frac{\pi}{4}D^2 P \quad\Rightarrow\quad n = \left(\frac{D}{d}\right)^2\frac{P}{\tau}$$
3. **Circumferential pitch** $p_1$ from the target circumferential tearing efficiency $\eta_c = (p_1 - d)/p_1$, usually set to **50% of the longitudinal efficiency** (or 62% for intermediate shell joints).
4. **Number of rows** $= n / (\text{rivets per row})$, where rivets per row $= \pi(D + t)/p_1$ (measured along the mean circumference $D + t$).
5. **Total overlap** of the lap joint $= (\text{rows} - 1)\,p_b + 2m$ (Khurmi writes $(\text{rows} - 1)p_b + m$ for distance from the inner plate edge to the outer rivet centre plus one margin; verify whether full overlap $2m$ or edge-to-row overlap is asked).

> [!example] Worked Example 10. Circumferential joint of a boiler (Khurmi Example 9.10, second part)
> A boiler of 1.6 m inside diameter operates at 2.5 MPa with allowable rivet shear stress $\tau = 60\text{ MPa}$. From the longitudinal design, $t = 28\text{ mm}$ and $d = 34.5\text{ mm}$. Design the circumferential lap joint. *(Khurmi Ch. 9, pp. 312-313)*
>
> **Basis.** All girth-seam rivets act in single shear against the end thrust $\frac{\pi}{4}D^2 P$.
>
> **1. Total number of rivets**
>
> $$n = \left(\frac{D}{d}\right)^2\frac{P}{\tau} = \left(\frac{1600}{34.5}\right)^2\left(\frac{2.5}{60}\right) = 89.62 \;\Rightarrow\; \text{use } n = 90\text{ rivets}$$
>
> **2. Pitch for a double riveted zig-zag lap joint (45 rivets per row)**
>
> $$p_1 = \frac{\pi(D + t)}{45} = \frac{\pi(1600 + 28)}{45} = 113.66\text{ mm} \;\Rightarrow\; \text{book adopts } p_1 = 140\text{ mm}$$
>
> **3. Efficiency, back pitch, and margin**
>
> $$\eta_c = \frac{140 - 34.5}{140} = 0.7536 \approx 75.4\%$$
>
> $$p_b = 0.33(140) + 0.67(34.5) = 69.31\text{ mm} \;\Rightarrow\; \text{use } 70\text{ mm}$$
>
> $$m = 1.5(34.5) = 51.75\text{ mm} \;\Rightarrow\; \text{use } 52\text{ mm}$$
>
> > [!success] Answer
> > **90 rivets** in two zig-zag rows, $p_1 = 140\text{ mm}$, $\eta_c = \mathbf{75.4\%}$, $p_b = 70\text{ mm}$, $m = 52\text{ mm}$.

| Shell diameter (m) | Shell thickness (mm) | Recommended longitudinal joint |
|---|---|---|
| 0.6 to 1.8 | 6 to 13 | Double riveted |
| 0.9 to 2.1 | 13 to 25 | Triple riveted |
| 1.5 to 2.7 | 19 to 40 | Quadruple riveted |

*Table 9.6. Recommended longitudinal joints for pressure vessels. (Khurmi Ch. 9, p. 301)*

## 6. Structural joint of uniform strength (Lozenge joint)

Consider a flat steel tie-bar in a roof truss or bridge girder that must be spliced end to end without losing a quarter of its tensile strength to a row of rivet holes. If you drill four holes straight across the outermost row, the tie-bar immediately loses $4d$ of width right where it carries 100% of the pull. Instead, arrange the rivets in a tapered **diamond (Lozenge) pattern** starting with **one rivet** at the outermost row, two in the second row, and three in the innermost row. At the outermost row, the main plate loses only a single hole; by the time the remaining load reaches the second and third rows, the outer rivets have already transferred part of the pull into the cover straps, so the main plate can safely afford more holes without becoming weaker there.

> [!info] Lozenge joint
> A **Lozenge (diamond) joint** is a structural double-strap riveted butt joint in which the number of rivets per row **increases from the outermost row (1 rivet) toward the innermost row**, keeping the ratio of resisting net plate area to remaining load nearly constant across every row.
>
> *(Khurmi Ch. 9, pp. 313-314)*

![[15.2-12-lozenge-joint.webp|460]]
*Fig. 9.19. Lozenge (diamond) riveted double strap butt joint for structural tie-bars: rows 1, 2, and 3 carry 1, 2, and 3 rivets. (Khurmi Ch. 9, p. 314)*

**Design sequence for a structural Lozenge joint** *(Khurmi Ch. 9, pp. 314-322)*:

1. Size the rivet hole diameter by Unwin's formula $d = 6\sqrt{t}$.
2. Compute the maximum tensile pull the plate can carry at the one-rivet outer row: $P_t = (b - d)\,t\,\sigma_t$, where $b$ is the full tie-bar width.
3. Find the total number of rivets $n$ needed on each side of the butt seam from the smaller of single-rivet double shear (**factor $1.75$** in structural work to allow for eccentricity and field workmanship) and single-rivet crushing: $n = P_t / \min(P_{s1},\,P_{c1})$.
4. Check combined tearing at every inner row: to tear at row 2 (two holes), the single rivet in row 1 must also shear or crush; to tear at row 3 (three holes), all three rivets in rows 1 and 2 must also shear or crush. In Khurmi Example 9.13, a $200\text{ mm} \times 10\text{ mm}$ tie-bar with five rivets reaches **80.9%** efficiency, governed by row 2.

> [!tip] Quick fact
> **Structural double-shear factor:** In bridge and roof-truss Lozenge joints, Khurmi takes double shear as **$1.75$ times** single shear (compared with **$1.875$** for I.B.R. boilers and **$2.0$** in pure theory). *(Khurmi Ch. 9, pp. 314-315)*

## 7. Eccentrically loaded riveted joint

Picture a steel wall bracket cantilevered off a building column, carrying a hoist or crane load $P$ hanging at a horizontal distance $e$ from the centre of the rivet cluster holding the bracket to the column. Because the load does not pass through the centroid of the rivet pattern, the bracket tries to both **slide straight down** and **twist clockwise** around the rivet group. Every rivet must resist its equal share of the downward slide (primary shear) plus a twisting reaction (secondary shear) that grows larger the farther the rivet sits from the pivot point; this follows the same mechanics used for eccentrically loaded bolted brackets in [[Screws and Fasteners]].

> [!info] Eccentrically loaded riveted joint
> A riveted joint is **eccentrically loaded** when the **line of action of the external load $P$ does not pass through the centroid $G$ of the rivet group**. Replacing $P$ by an equivalent force $P$ at $G$ plus a twisting couple $P\,e$ splits the load on every rivet into **direct (primary) shear** $P_s$ and **secondary (torsional) shear** $F_i$.
>
> *(Khurmi Ch. 9, p. 322)*

Assuming the bracket plate is rigid relative to the rivets, a tiny rotation $\Delta\theta$ of the bracket about centroid $G$ displaces rivet $i$ by $l_i\,\Delta\theta$ perpendicular to its radius vector $l_i$. By elastic proportionality, the secondary shear force $F_i$ is proportional to $l_i$ (for equal-area rivets) so $F_i / l_i = F_1 / l_1 = \text{constant}$. Balancing the applied torque $P\,e$ against the sum of resisting moments $\sum F_i l_i$ produces the governing formula *(Khurmi Ch. 9, pp. 323-324)*:

1. **Locate the centroid $G$** of the $n$ equal rivets: $\bar x = \frac{1}{n}\sum x_i$, $\bar y = \frac{1}{n}\sum y_i$.
2. **Direct (primary) shear** on every rivet, acting parallel to $P$:
   $$P_s = \frac{P}{n}$$
3. **Secondary (torsional) shear** on rivet $i$, acting **perpendicular to its radius $l_i$ from $G$** in the sense that opposes the twisting moment $P\,e$:
   $$P\,e = \frac{F_1}{l_1}\left(l_1^2 + l_2^2 + l_3^2 + \cdots\right) = \frac{F_1}{l_1}\sum l_i^2 \qquad\Rightarrow\qquad F_i = \frac{P\,e\,l_i}{\sum l_i^2}$$
4. **Vector resultant** on each candidate critical rivet, where $\theta$ is the angle between $P_s$ and $F_i$:
   $$R_i = \sqrt{P_s^2 + F_i^2 + 2P_s F_i\cos\theta}$$
5. **Size the rivet** from the maximum resultant $R_{\max}$:
   $$R_{\max} = \frac{\pi}{4}d^2\tau$$

![[15.2-13-eccentric-riveted-joint.webp|440]]
*Fig. 9.23. (a) Bracket with eccentric load $P$; (b) direct shear $P_s$ and secondary shear $F$ perpendicular to each radius from $G$; (c) vector resultants $R$. (Khurmi Ch. 9, p. 323)*

> [!tip] Quick fact
> **Spotting the worst-loaded rivet in 5 seconds:** The critical rivet is always on the **load side** of the centroid where the secondary shear vector $F_i$ points most closely in the same direction as the direct shear $P_s$ (smallest angle $\theta$, largest $\cos\theta$) and has the largest radius $l_i$. Never add $P_s$ and $F_i$ as scalars unless all rivets lie on one line perpendicular to $P$. *(Khurmi Ch. 9, pp. 323-324)*

> [!example] Worked Example 11. Nine-rivet bracket (Khurmi Example 9.15)
> A bracket carries a vertical load of 45 kN at an eccentricity of 500 mm from the centre of a $3 \times 3$ rivet group, with horizontal column spacing 100 mm and vertical row spacing 120 mm (Fig. 9.27). Allowable shear stress is $\tau = 40\text{ MPa}$. Find the required rivet diameter. *(Khurmi Ch. 9, pp. 329-330)*
>
> **Basis.** Equal rivets in single shear; by symmetry, centroid $G$ lies at the centre rivet (rivet 5).
>
> **1. Direct shear on each rivet**
>
> $$P_s = \frac{P}{n} = \frac{45\,000}{9} = 5\,000\text{ N (downward)}$$
>
> **2. Radial distances from $G$**
>
> Corner rivets (1, 3, 7, 9): $l_1 = \sqrt{100^2 + 120^2} = 156.20\text{ mm}$
>
> Top and bottom middle rivets (2, 8): $l = 120\text{ mm}$; left and right middle rivets (4, 6): $l = 100\text{ mm}$; centre rivet (5): $l = 0$
>
> **3. Secondary shear on a corner rivet**
>
> $$\sum l_i^2 = 4(100^2 + 120^2) + 2(120^2) + 2(100^2) + 0 = 97\,600 + 28\,800 + 20\,000 = 146\,400\text{ mm}^2$$
>
> $$F_1 = \frac{P\,e\,l_1}{\sum l_i^2} = \frac{(45\,000)(500)(156.20)}{146\,400} = 24\,007\text{ N} \approx 24\,010\text{ N}$$[^ex915]
>
> **4. Resultant on the most heavily loaded rivets (corners 3 and 9 on the load side)**
>
> $$\cos\theta = \frac{100}{156.20} = 0.6402$$
>
> $$R = \sqrt{5\,000^2 + 24\,007^2 + 2(5\,000)(24\,007)(0.6402)} = 27\,478\text{ N} \approx 27.48\text{ kN}$$
>
> **5. Rivet hole diameter**
>
> $$27\,478 = \frac{\pi}{4}d^2(40) \;\Rightarrow\; d = \sqrt{\frac{4(27\,478)}{\pi(40)}} = 29.57\text{ mm} \approx 29.6\text{ mm}$$
>
> Adopt the next standard hole of **32 mm** (30 mm rivet).
>
> > [!success] Answer
> > Maximum resultant load = **27.5 kN** on rivets 3 and 9; required hole = **29.6 mm**, so use a **30 mm rivet in a 32 mm hole**.

![[15.2-14-bracket-example-9-15.webp|480]]
*Figs. 9.27 and 9.28. Nine-rivet bracket and its force diagram: load-side corner rivets 3 and 9 carry the largest resultant. (Khurmi Ch. 9, p. 329)*

> [!example] Worked Example 12. Load capacity of a four-rivet bracket (Khurmi Example 9.16)
> Four 20 mm rivets sit in one horizontal line at $-300$, $-100$, $+100$, and $+300\text{ mm}$ from their centroid $G$. A vertical load $P$ acts at $e = 100\text{ mm}$ to the right of $G$ (Fig. 9.29), with allowable shear stress $\tau = 100\text{ MPa}$. Find the safe load $P$. *(Khurmi Ch. 9, pp. 330-332)*
>
> **Basis.** All four rivets lie on a horizontal line perpendicular to $P$, so every secondary shear force is strictly vertical and adds algebraically to $P_s$ on the load side.
>
> **1. Direct shear**
>
> $$P_s = \frac{P}{4} = 0.25P\text{ (downward)}$$
>
> **2. Secondary shear**
>
> $$\sum l_i^2 = 2(300)^2 + 2(100)^2 = 200\,000\text{ mm}^2$$
>
> $$F_D = F_A = \frac{P(100)(300)}{200\,000} = 0.15P, \qquad F_C = F_B = \frac{P(100)(100)}{200\,000} = 0.05P$$
>
> **3. Resultant on the worst rivet (rivet D on the load side)**
>
> $$R_D = P_s + F_D = 0.25P + 0.15P = 0.40P$$
>
> **4. Safe load capacity**
>
> $$0.40P = \frac{\pi}{4}(20)^2(100) = 31\,416\text{ N} \;\Rightarrow\; P = \frac{31\,416}{0.40} = 78\,540\text{ N} = 78.5\text{ kN}$$
>
> > [!success] Answer
> > Safe load $P = \mathbf{78.5\text{ kN}}$.

![[15.2-15-bracket-example-9-16.webp|440]]
*Figs. 9.29 and 9.30. Four rivets in a horizontal line: direct shear $P_s$ and secondary shears $F_A$ to $F_D$ are all vertical. (Khurmi Ch. 9, p. 331)*

## 8. Self-checks

> [!question]- 1. Why is a boiler's longitudinal seam built as a double-strap butt joint while its circumferential seam is a lap joint?
> > [!success]- Answer
> > Internal pressure produces hoop stress $PD/(2t)$ across the longitudinal seam, which is twice the longitudinal stress $PD/(4t)$ across the circumferential seam. The longitudinal seam therefore requires a collinear, double-shear butt joint with higher efficiency, whereas the circumferential seam carries half the stress and is adequately served by a lap joint.

> [!question]- 2. Why can a riveted joint never reach 100% efficiency, regardless of how many rivets are added?
> > [!success]- Answer
> > Even if rivets never shear or crush, drilling holes removes width $d$ from every pitch $p$, so the net plate can carry at most $(p - d)/p$ of the solid plate load.

> [!question]- 3. When is Unwin's formula $d = 6\sqrt{t}$ used, and what replaces it for thin plates?
> > [!success]- Answer
> > Unwin's formula is used when plate thickness $t > 8\text{ mm}$. For thinner plates ($t \le 8\text{ mm}$), $6\sqrt{t}$ produces a rivet too large for the plate, so $d$ is found by equating shearing resistance and crushing resistance ($P_s = P_c$).

> [!question]- 4. In a double riveted zig-zag lap joint, how many rivets are counted per pitch length, and are they in single or double shear?
> > [!success]- Answer
> > Two rivets per pitch length ($n = 2$), both in single shear (lap joints have only one interface plane).

> [!question]- 5. A Philippine board problem gives 5/8 in (15.87 mm) rivets in a single-riveted lap joint and specifies holes 1/16 in (1.58 mm) larger. Which diameter enters the shearing and bearing formulas?
> > [!success]- Answer
> > The driven hole diameter $D = 15.87 + 1.58 = 17.45\text{ mm}$, because hot driving upsets the shank until it fills the hole completely.

> [!question]- 6. Why has fullering largely replaced caulking for sealing boiler seams?
> > [!success]- Answer
> > A fullering tool is as thick at its working end as the plate itself, so it compresses the full bevel face cleanly without grooving or damaging the underlying plate the way a narrow caulking tool can.

> [!question]- 7. Why does a Lozenge (diamond) joint place only one rivet in the outermost row?
> > [!success]- Answer
> > At the outermost row the main plate carries 100% of the pull, so removing only one hole maximizes the net tearing area $(b - d)t$. Inner rows can hold more holes safely because the outer rivets have already transferred part of the load to the cover straps.

> [!question]- 8. In an eccentrically loaded bracket, why is a rivet far from the centroid $G$ not automatically the critical rivet?
> > [!success]- Answer
> > The resultant depends on both the magnitude $F_i$ and the angle $\theta$ between $F_i$ and the direct shear $P_s$. A far rivet on the side opposite the load has $F_i$ opposing $P_s$ ($\cos\theta < 0$), whereas a load-side rivet has $F_i$ adding to $P_s$ ($\cos\theta > 0$).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Efficiency of a given per-pitch joint

Identify this setup when the problem gives plate thickness $t$, rivet diameter $d$, pitch $p$, and three allowable stresses ($\sigma_t$, $\tau$, $\sigma_c$) and asks for joint strength or efficiency.

1. Count rivets per pitch $n$ on one side of the seam and set shear factor $k$ (1 for lap or single-strap butt; 2 for theoretical double-strap butt; 1.875 for I.B.R.; 1.75 for structural).
2. Compute $P_t = (p - d)t\sigma_t$, $P_s = n\,k\frac{\pi}{4}d^2\tau$, and $P_c = n\,d\,t\,\sigma_c$.
3. Divide $\min(P_t, P_s, P_c)$ by solid strip strength $P = p\,t\,\sigma_t$.

Watch whether the problem specifies a hole diameter or uses the given rivet diameter directly, and remember crushing is always $n\,d\,t\,\sigma_c$ even in double shear. As a sanity check, efficiency should lie between 45% and 90% and never exceed $(p - d)/p$.

### Pattern 2. Finite-width plate joint with hole-clearance rule

Identify this setup when the problem gives a total plate width $L$ (such as 304.8 mm or 12 in), a total rivet count $n$ in one row, and a rivet diameter with a 1/16 in (1.58 mm) hole clearance.

1. Add the clearance to get driven hole diameter $D = d_{\text{rivet}} + \text{clearance}$ and convert all lengths to match the stress units (cm for $\text{kg/cm}^2$, mm for MPa, in for psi).
2. Compute $F_u = S_t t L$, $F_t = S_t t (L - nD)$, $F_s = S_s n \frac{\pi}{4} D^2$, and $F_b = S_b n t D$.
3. Efficiency is $\min(F_t, F_s, F_b) / F_u$.

Never forget to multiply $D$ by $n$ inside $(L - nD)$ when all $n$ rivets sit across the same row. Check that $L - nD > 0$ and $\eta \le (L - nD)/L$.

### Pattern 3. Pitch for a balanced joint

Identify this setup when a problem asks to find the pitch or design a lap or butt joint for given plate thickness and stresses.

1. Find $d$ (given, or $6\sqrt{t}$ for $t > 8\text{ mm}$, or from $P_s = P_c$ for $t \le 8\text{ mm}$).
2. Equate $(p - d)t\sigma_t = P_s$ and solve for $p$.
3. Check the I.B.R. ceiling $p_{\max} = Ct + 41.28\text{ mm}$ using the matching column of Table 9.5; if $p > p_{\max}$, cap $p$ at $p_{\max}$.

Verify the correct $C$ column (lap vs. single-strap butt vs. double-strap butt). Typical pitches sit between $2d$ and $4d$.

### Pattern 4. Boiler shell and longitudinal joint

Identify this setup when boiler diameter $D$, internal steam pressure $P$, and longitudinal efficiency $\eta_l$ are given.

1. Compute shell thickness $t = PD/(2\sigma_t\eta_l) + 1\text{ mm}$ and round up to a whole millimetre (at least 7 mm).
2. Find $d = 6\sqrt{t}$ and pick the next standard hole.
3. Determine pitch $p$ as in Pattern 3, then compute back pitch $p_b$, strap thickness $t_1$, and margin $m = 1.5d$.

Do not drop the +1 mm I.B.R. corrosion allowance, and for unequal-strap seams check the fourth failure path (second-row tearing plus outer-rivet single shear). Ordinary boiler shells fall below 30 mm.

### Pattern 5. Rivets in a circumferential boiler seam

Identify this setup when a problem asks for the number of rivets around a boiler girth or circumferential lap seam.

1. Compute $n = (D/d)^2 (P/\tau)$ directly from equating end thrust $\frac{\pi}{4}D^2 P$ to total single-shear resistance $n\frac{\pi}{4}d^2\tau$.
2. Round $n$ up to a convenient multiple of the number of rows.

This formula uses single shear and the full circular end area $\frac{\pi}{4}D^2$. Expect tens to around one hundred rivets on standard shells.

### Pattern 6. Eccentrically loaded riveted bracket

Identify this setup when a bracket carries a load $P$ at an offset $e$ from the centroid of a rivet group.

1. Find centroid $G$ and direct shear $P_s = P/n$.
2. Compute $\sum l_i^2$ for all rivets (a rivet at $G$ contributes $0^2 = 0$) and find secondary shear $F_{\max} = P e\,l_{\max}/\sum l_i^2$ on the load-side corner rivet.
3. Combine vectorially: $R = \sqrt{P_s^2 + F_{\max}^2 + 2P_s F_{\max}\cos\theta}$, then solve $d = \sqrt{4R/(\pi\tau)}$.

Never add $P_s$ and $F$ as scalars when they meet at an oblique angle. Confirm that $R$ falls strictly between $|F - P_s|$ and $F + P_s$.

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Tearing resistance (per pitch) | $P_t = (p - d)\,t\,\sigma_t$ | $p$ pitch, $d$ hole dia., $t$ plate thickness (mm); $\sigma_t$ (MPa); $P_t$ (N) |
| Shearing resistance (per pitch) | $P_s = n\,k\,\frac{\pi}{4}d^2\tau$ | $n$ rivets/pitch; $k = 1$ (single), $2$ (double theory), $1.875$ (I.B.R.), $1.75$ (structural) |
| Crushing resistance (per pitch) | $P_c = n\,d\,t\,\sigma_c$ | $\sigma_c$ allowable crushing/bearing stress (MPa) |
| Solid plate strength (per pitch) | $P = p\,t\,\sigma_t$ | Unpunched strip of width $p$ |
| Joint efficiency (per pitch) | $\eta = \min(P_t,\,P_s,\,P_c) / (p\,t\,\sigma_t)$ | Dimensionless or %; always $\le (p - d)/p$ |
| Finite-width plate capacities | $F_u = S_t t L$, $F_t = S_t t(L - nD)$, $F_s = S_s n\frac{\pi}{4}D^2$, $F_b = S_b n t D$ | $L$ plate width, $D$ driven hole dia. ($d_{\text{rivet}} + \text{clearance}$), $n$ rivets in row |
| Boiler shell thickness (I.B.R.) | $t = \dfrac{P\,D}{2\sigma_t\eta_l} + 1\text{ mm}$ | $P$ steam pressure (MPa), $D$ shell ID (mm), $\eta_l \le 0.85$, $t \ge 7\text{ mm}$ |
| Unwin's formula | $d = 6\sqrt{t}$ | Valid for $t > 8\text{ mm}$; $d, t$ in mm; $d \ge t$ |
| Maximum pitch (I.B.R.) | $p_{\max} = C\,t + 41.28\text{ mm}$ | $C$ from Table 9.5; minimum pitch $p \ge 2d$ |
| Back pitch | $p_b = 0.33p + 0.67d$ (zig-zag); $2d$ (chain) | Halved outer row: $0.2p + 1.15d$ (outer), $0.165p + 0.67d$ (inner) |
| Strap thickness | $t_1 = 0.625t$ (double equal); $0.625t\frac{p-d}{p-2d}$ (halved outer) | Unequal: $0.75t$ (wide), $0.625t$ (narrow); single strap: $1.125t$ |
| Margin | $m = 1.5d$ | Hole centre to nearest plate edge |
| Circumferential rivets | $n = \left(\dfrac{D}{d}\right)^2\dfrac{P}{\tau}$ | Single shear against end thrust $\frac{\pi}{4}D^2 P$ |
| Circumferential efficiency | $\eta_c = \dfrac{p_1 - d}{p_1}$ | Usually $\ge 0.50\,\eta_l$ (0.62 for intermediate joints) |
| Eccentric secondary shear | $P\,e = \dfrac{F_1}{l_1}\sum l_i^2$, $F_i = F_1\dfrac{l_i}{l_1}$ | $e$ load eccentricity from centroid $G$, $l_i$ distance from $G$ |
| Eccentric resultant load | $R = \sqrt{P_s^2 + F^2 + 2P_s F\cos\theta}$ | $P_s = P/n$, $\theta$ angle between $P_s$ and $F$ |

## Appendix B. Board traps

1. **Hole diameter vs. rivet diameter:** Khurmi's $d$ is the driven hole diameter. Many board problems give a nominal rivet diameter and state a **1/16 in (1.58 mm)** hole clearance (add it before computing $F_t$, $F_s$, and $F_b$), whereas others use the given rivet diameter directly when no clearance is stated.
2. **Per-pitch vs. finite-width tearing:** Per-pitch seams subtract one hole $(p - d)$ per pitch strip; finite-width plates of width $L$ with $n$ rivets in one row subtract all $n$ holes $(L - nD)$.
3. **Rivets per pitch count:** Single riveted has $n = 1$, double has $n = 2$, triple has $n = 3$ (or $n = 5$ in a triple-riveted unequal-strap seam with halved outer rows).
4. **Single vs. double shear:** Lap joints and single-strap butt joints are always single shear; double-strap butt joints are double shear (except outer rows outside a narrow strap).
5. **Double-shear factor conventions:** Theoretical double shear is **2**, I.B.R. boiler design uses **1.875**, structural Lozenge joints use **1.75**, and some problems explicitly specify **1.8**. Always use the factor named by the problem or governing code.
6. **Crushing area in double shear:** Bearing against the main plate is always $n\,d\,t\,\sigma_c$, never $2\,n\,d\,t\,\sigma_c$, even when the rivet is in double shear.
7. **I.B.R. maximum pitch cap:** Always check $p_{\max} = Ct + 41.28\text{ mm}$; when $p$ is cut down to $p_{\max}$ because tearing then governs.
8. **I.B.R. efficiency ceiling and corrosion allowance:** Boiler shell thickness includes $+1\text{ mm}$ for corrosion, shell thickness cannot be under 7 mm, and I.B.R. caps efficiency at 85%.
9. **Fourth failure path in halved-outer-row seams:** Check tearing across the second row (two holes) **plus** shearing of the single outer-row rivet; this combined mode often governs efficiency.
10. **Lap joint bending:** Offset pulls in a lap joint create a couple $M = P\,t$ so lap joints are limited to light loads and circumferential seams.
11. **Unwin's formula domain:** $d = 6\sqrt{t}$ applies only when $t > 8\text{ mm}$; for thinner plates, equate $P_s = P_c$.
12. **Eccentric vector addition:** Secondary shear acts perpendicular to the radius vector from centroid $G$, so add $P_s$ and $F_i$ as vectors using $\cos\theta$ rather than scalar addition.
13. **Caulking vs. fullering:** Fullering uses a tool equal to the plate thickness and has largely replaced narrow-edge caulking.
14. **Consistent stress units:** Watch for $\text{kg/cm}^2$ in older Philippine board problems (convert mm to cm before substituting) alongside SI MPa ($\text{N/mm}^2$).

## Appendix C. Source index

### Khurmi and Gupta (Ch. 9)

Printed page numbers are the book's own (PDF page is 13 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 281-283 | Secs. 9.1 to 9.5 introduction, riveting, material, qualities, manufacture; Figs. 9.1, 9.2 | 1 |
| 283-285 | Sec. 9.6 rivet heads; Figs. 9.3 to 9.5 | 1 |
| 285-289 | Secs. 9.7 to 9.9 lap and butt joints; Figs. 9.6 to 9.11 | 2 |
| 288-290 | Sec. 9.10 terms; Sec. 9.11 caulking and fullering; Fig. 9.12 | 3 |
| 290-293 | Secs. 9.12 to 9.14 failures, strength, efficiency; Figs. 9.13 to 9.17 | 4 |
| 293-295 | Examples 9.1 to 9.3 | 4 (Worked Examples 1 to 3) |
| 295-301 | Secs. 9.15 to 9.19 boiler joints, I.B.R. rules, Tables 9.1 to 9.6; Fig. 9.18 | 5 |
| 301-313 | Examples 9.4 to 9.10 | 5 (Worked Examples 5 to 10; Example 9.8 used for strap formula) |
| 313-322 | Sec. 9.20 Lozenge joint; Fig. 9.19; Table 9.7; Examples 9.11 to 9.13 | 6 (method and Example 9.13 result) |
| 322-324 | Sec. 9.21 eccentrically loaded riveted joint; Fig. 9.23 | 7 |
| 324-336 | Examples 9.14 to 9.18 | 7 (Worked Examples 11 and 12: Examples 9.15, 9.16) |
| 336-340 | Exercises, questions, objective questions | Not used (chapter-end exercises) |

### Llovido Machine Design Reviewer (Sec. S)

| Section page (PDF page) | Content | Pack section |
|---|---|---|
| p. 1 (PDF p. 81) | Rivet definition, lap vs. butt, single/double strap, single/double riveted | 1, 2 |
| p. 2 (PDF p. 82) | Chain and zig-zag riveting, pitch/back pitch/diagonal pitch/margin, edge tearing | 2, 3, 4 |
| pp. 3-4 (PDF pp. 83-84) | Tearing, single/double shearing, crushing, and efficiency equations | 4 |

### AERC Day 35 Handout (Sec. V)

| Page | Content | Pack section |
|---|---|---|
| p. 7 | Applications, 1/16 in hole-clearance rule, finite-width plate formulas ($F_u, F_t, F_s, F_b$) | 1, 4.1 |
| p. 8 | Riveted Joints Problem 1 (304.8 mm finite-width 6-rivet lap joint in $\text{kg/cm}^2$) | 4.1 (Worked Example 4) |

### Figure manifest (`Images/`)

| File | Source / basis | Section |
|---|---|---|
| `15.2-01-methods-of-riveting.webp` | Khurmi Ch. 9, Fig. 9.2, p. 282 | 1 |
| `15.2-02-boiler-rivet-heads.webp` | Khurmi Ch. 9, Fig. 9.5, p. 285 | 1 |
| `15.2-03-lap-joints.webp` | Khurmi Ch. 9, Fig. 9.6, p. 286 | 2 |
| `15.2-16-lap-bending-couple.webp` | Schematic of lap bending couple vs. collinear double-strap butt joint | 2 |
| `15.2-04-triple-lap-and-single-butt.webp` | Khurmi Ch. 9, Figs. 9.7 and 9.8, p. 287 | 2 |
| `15.2-05-double-riveted-butt-joints.webp` | Khurmi Ch. 9, Figs. 9.9 and 9.10, p. 288 | 2 |
| `15.2-06-triple-riveted-butt-joint.webp` | Khurmi Ch. 9, Fig. 9.11, p. 289 | 2 |
| `15.2-07-caulking-fullering.webp` | Khurmi Ch. 9, Fig. 9.12, p. 289 | 3 |
| `15.2-08-tearing-failures.webp` | Khurmi Ch. 9, Figs. 9.13 and 9.14, p. 290 | 4 |
| `15.2-09-shearing-of-rivets.webp` | Khurmi Ch. 9, Figs. 9.15 and 9.16, p. 291 | 4 |
| `15.2-10-crushing-of-rivet.webp` | Khurmi Ch. 9, Fig. 9.17, p. 292 | 4 |
| `15.2-17-finite-plate-aerc-joint.webp` | Schematic for AERC Day 35, pp. 7-8 finite-width 6-rivet lap joint | 4.1 |
| `15.2-11-boiler-long-and-circ-joints.webp` | Khurmi Ch. 9, Fig. 9.18, p. 300 | 5 |
| `15.2-12-lozenge-joint.webp` | Khurmi Ch. 9, Fig. 9.19, p. 314 | 6 |
| `15.2-13-eccentric-riveted-joint.webp` | Khurmi Ch. 9, Fig. 9.23, p. 323 | 7 |
| `15.2-14-bracket-example-9-15.webp` | Khurmi Ch. 9, Figs. 9.27 and 9.28, p. 329 | 7 |
| `15.2-15-bracket-example-9-16.webp` | Khurmi Ch. 9, Figs. 9.29 and 9.30, p. 331 | 7 |

[^aerc35]: The AERC Day 35 handout prints $F_s = 8580.90\text{ kg}$ and $\eta = 63.1\%$ because the solution transposed the given shear stress $589\text{ kg/cm}^2$ to $598\text{ kg/cm}^2$: $598 \times 6 \times \frac{\pi}{4}(1.745)^2 = 8580.9\text{ kg}$ and $8580.9/13606.4 = 63.1\%$. Using the stated $S_s = 589\text{ kg/cm}^2$ gives $F_s = 8451.8\text{ kg}$ and $\eta = 62.1\%$. *(AERC Day 35, p. 8)*

[^pmax]: In Example 9.9 the book calculates $p_{\max} = 191.3\text{ mm}$ and then adopts $196\text{ mm}$, which exceeds the I.B.R. limit it just computed (Example 9.10 does the same, $209.3$ to $220\text{ mm}$). Strictly the pitch should be rounded down to about $190\text{ mm}$. The rest of the example is consistent with $196\text{ mm}$, so the pack keeps the book's numbers and flags the rounding. *(Khurmi Ch. 9, p. 309)*

[^ex915]: In Example 9.15 the book evaluates $[4(156.2)^2 + 2(120)^2 + 2(100)^2]/156.2$ as $973.2$; the correct value is $937.2$. That slip gives $F_1 = 23\,120\text{ N}$, $R = 26\,600\text{ N}$, and a $27\text{ mm}$ rivet in the book. With the correct sum, $F_1 = 24\,007\text{ N}$, $R = 27\,478\text{ N}$, and $d = 29.6\text{ mm}$, so the next standard size ($30\text{ mm}$ rivet, $32\text{ mm}$ hole) is needed. *(Khurmi Ch. 9, p. 330)*
