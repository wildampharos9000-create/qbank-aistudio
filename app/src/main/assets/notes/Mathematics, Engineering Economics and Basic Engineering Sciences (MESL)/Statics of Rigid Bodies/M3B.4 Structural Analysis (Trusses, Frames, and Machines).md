---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Statics: force systems & equilibrium"
subtopic: ["Equilibrium & supports"]
board-subject: MESL
status: unread
sources:
  - "Hibbeler, Engineering Mechanics: Statics, 14th ed. (2016), Ch. 6, pp. 273-341 (PDF pp. 297-366)"
  - "MESL Roadmap, §9.4 Structural Analysis"
tags:
  - statics-of-rigid-bodies
  - structural-analysis
  - trusses
  - frames-and-machines
  - reading-pack
---
# Structural Analysis of Trusses, Frames and Machines

> [!abstract] Overview
> - **Section 1** defines planar simple and compound trusses, sets out the two design assumptions that reduce every truss member to an axial two-force member, and states the determinacy conditions ($m + r = 2j$ in 2D, $m + r = 3j$ in 3D).
> - **Section 2** develops the Method of Joints and the two inspection rules for zero-force members with Worked Examples 1 to 3 (Hibbeler Examples 6.1, 6.3, and 6.4).
> - **Section 3** develops the Method of Sections for direct single-member extraction, non-parallel chords, and compound trusses with Worked Examples 4 to 6 (Hibbeler Examples 6.5, 6.6, and 6.7).
> - **Section 4** extends truss equilibrium to three-dimensional space trusses built on tetrahedral cells with Worked Example 7 (Hibbeler Example 6.8).
> - **Section 5** covers frames and machines (including compound beams) that contain multi-force members, dismembering FBDs by Newton's third law, and exploiting two-force members and frictionless pulleys in Worked Examples 8 to 10 (Hibbeler Examples 6.14, 6.16, and 6.17).
> - **Section 6** provides seven folded self-checks, followed by the 3-Minute Board-Exam Solving Guide and Appendices A–C.

**Sources.** Hibbeler, *Engineering Mechanics: Statics*, 14th ed. (2016), Chapter 6, pp. 273–341 (PDF pp. 297–366), cited as *(Hibbeler p. n)*; MESL curriculum spine, cited as *(MESL Roadmap §9.4)*.

**How to read this pack.** Sections 1 through 4 treat pin-jointed trusses whose members carry pure axial tension or compression. Section 5 shifts to frames and machines where at least one member carries three or more forces, so you must dismember the structure into separate free-body diagrams. Work every example with the free-body diagram in view before checking the algebraic steps.

**Assumed background.** Planar and 3D particle equilibrium, support reaction idealizations (pins, rollers, rockers, fixed walls), moments, and distributed-load resultants from [[Statics- force systems & equilibrium]] and [[M3B.0 Course Overview]].

---

## 1. Simple and compound trusses with static determinacy

A structural engineer cannot size a steel roof strut or bridge chord until the internal axial force in every bar is known under design loading. *(Hibbeler p. 274)*

> [!info] Truss and planar truss
> A **truss** is a rigid framework composed of slender straight members joined together at their end points. A **planar truss** lies in a single plane and supports coplanar loads, such as roof loads transferred through purlins or bridge deck loads transferred through stringers and floor beams to the side truss joints.
>
> *(Hibbeler pp. 273–274)*

When a bridge or roof truss spans a long distance, one end is supported on a pin and the opposite end on a roller or rocker. That roller allows thermal expansion and elastic deformation without inducing extra horizontal reaction forces. *(Hibbeler p. 274)*

### 1.1 Two idealizations behind truss analysis

Every standard truss calculation rests on two simplifying assumptions. *(Hibbeler p. 274)*

1. **All external loads act at the joints.** In roof and bridge trusses, purlins and floor beams meet the truss at its panel points. Member self-weight is usually neglected because axial member forces far exceed member weights; if included, half the weight of each bar is placed vertically at each of its two end pins. *(Hibbeler p. 274)*
2. **Members are connected by smooth frictionless pins.** Actual steel trusses use gusset plates with bolts or welds, or heavy single pins. Treating the joints as frictionless hinges is valid whenever the **centerlines of all meeting members are concurrent** at a single point. *(Hibbeler p. 274)*

Because loads apply only at the two ends of each straight bar and the pins transmit zero moment, **every truss member is a two-force member**. Its internal force acts strictly along the centerline of the bar and takes one of two forms. *(Hibbeler p. 275)*

> [!info] Tension ($T$) and Compression ($C$)
> **Tensile force ($T$)** elongates the member and **pulls away from the joint** on a joint free-body diagram.
>
> **Compressive force ($C$)** shortens the member and **pushes toward the joint** on a joint free-body diagram.
>
> Units: $\text{N}$, $\text{kN}$, $\text{lb}$, or $\text{kip}$.
>
> *(Hibbeler pp. 275–276)*

> [!tip] Quick fact
> Compression members in real steel and timber trusses require thicker cross-sections than tension members carrying the same force magnitude because compressive bars are governed by **buckling** (column instability). *(Hibbeler p. 275)*

### 1.2 Simple and compound trusses with static determinacy

Three bars pinned into a triangle form the smallest rigid planar truss. Adding two new bars connected to one new joint expands the triangle into a larger rigid **simple truss**, so a planar simple truss satisfies $m = 2j - 3$ when it sits on 3 external support reactions ($r = 3$). *(Hibbeler p. 275; MESL Roadmap §9.4)*

> [!info] Compound truss
> A **compound truss** is formed by connecting two or more rigid simple trusses together to span larger openings or carry specialized roof geometry. Two standard connections preserve rigidity:
> 1. Joining two simple trusses with **three non-parallel, non-concurrent links**.
> 2. Joining two simple trusses at a **common pin** plus **one additional non-concurrent link**.
>
> *(MESL Roadmap §9.4)*

![[stat-4-01.png|480]]
*Simple truss expansion from a base triangle, axial force sense on a joint, and a two-part compound truss linked by three bars. Based on Hibbeler Figs. 6–4 to 6–6 and MESL Roadmap §9.4.*

Before calculating member forces, count joints ($j$), members ($m$), and external support reactions ($r$) to verify static determinacy and geometric stability. *(Hibbeler pp. 275, 301)*

| Structure type | Determinacy condition | Under-constrained (unstable) | Statically indeterminate |
|---|---|---|---|
| **Planar truss (2D)** | $m + r = 2j$ | $m + r < 2j$ | $m + r > 2j$ |
| **Space truss (3D)** | $m + r = 3j$ | $m + r < 3j$ | $m + r > 3j$ |

> [!warning] Necessary vs. sufficient condition
> Satisfying $m + r = 2j$ is necessary for static determinacy, **not sufficient for stability**. If the external reactions are all parallel or concurrent, or if a rectangular panel lacks a diagonal brace, the truss becomes unstable even when $m + r = 2j$.

---

## 2. Method of joints and zero-force members

If an entire truss is in equilibrium, then every individual pin (joint) is also in equilibrium. Because all bars at a planar joint meet at a single pin, the joint free-body diagram forms a **coplanar, concurrent force system** governed by two scalar equations: *(Hibbeler p. 276)*

$$\sum F_x = 0, \qquad \sum F_y = 0$$

> [!info] Method of Joints
> A step-by-step truss analysis that isolates one joint at a time, starting at a pin with **at least one known force and at most two unknown member forces**, solving $\sum F_x = 0$ and $\sum F_y = 0$, and transferring each solved force to adjacent joints.
>
> *(Hibbeler pp. 276–277)*

### 2.1 Sign convention and tilted-axis shortcut

Two conventions work reliably for establishing whether an unknown bar is in tension or compression. *(Hibbeler p. 276)*

1. **Assume tension everywhere.** Draw every unknown member force **pulling away from the pin**. A positive numerical answer confirms **tension ($T$)**; a negative answer means the bar is in **compression ($C$)**. Transfer the true sense ($T$ pulling, $C$ pushing) to the next joint.
2. **Inspect first, then check signs.** On simple joints you can often spot the sense directly (for instance, a downward load requires an upward diagonal component). If a guess turns out negative, reverse its direction before moving to the next joint or carry the minus sign consistently into the remaining equilibrium equation.

> [!tip] Quick fact
> When two unknown bars at a joint are both inclined and neither lies on the global $x$ or $y$ axes, orient a local $x'$ axis **along one unknown** and sum forces along $y'$ **perpendicular to it**. That single equation isolates the second unknown without solving simultaneous equations. *(Hibbeler p. 279)*

> [!example] Worked Example 1. Two-bar joint start without solving reactions first (Hibbeler Example 6.1)
> Determine the force in each member of the right-triangle truss shown in Fig. 6–8a ($AB = 2\text{ m}$ vertical, $AC = 2\text{ m}$ horizontal, $BC$ inclined at $45^\circ$, pin at $A$, rocker at $C$, horizontal load $500\text{ N}$ to the right at $B$) and state whether each member is in tension or compression. *(Hibbeler p. 278)*
>
> **Basis.** Ideal pin-connected planar truss ($j = 3, m = 3, r = 3$; $m + r = 6 = 2j$). Joint $B$ has one known load ($500\text{ N}$) and only two unknown members ($BA$ and $BC$), so analysis starts at $B$ directly.
>
> **Step 1. Joint B equilibrium** ($F_{BC}$ assumed pushing up-left in compression, $F_{BA}$ assumed pulling down in tension)
>
> $$\sum F_x = 0: \quad 500\text{ N} - F_{BC}\sin 45^\circ = 0$$
>
> $$F_{BC} = \frac{500\text{ N}}{\sin 45^\circ} = 707.1\text{ N (C)}$$
>
> $$\sum F_y = 0: \quad F_{BC}\cos 45^\circ - F_{BA} = 0$$
>
> $$F_{BA} = (707.11\text{ N})\cos 45^\circ = 500\text{ N (T)}$$
>
> **Step 2. Joint C equilibrium** ($F_{BC} = 707.11\text{ N}$ pushes down-right on pin $C$; $F_{CA}$ pulls left; rocker reaction $C_y$ pushes up)
>
> $$\sum F_x = 0: \quad -F_{CA} + (707.11\text{ N})\cos 45^\circ = 0$$
>
> $$F_{CA} = 500\text{ N (T)}$$
>
> $$\sum F_y = 0: \quad C_y - (707.11\text{ N})\sin 45^\circ = 0$$
>
> $$C_y = 500\text{ N}$$
>
> **Step 3. Check at Joint A** (pin reactions $A_x$ left, $A_y$ down)
>
> $$\sum F_x = 0: \quad 500\text{ N} - A_x = 0 \implies A_x = 500\text{ N}$$
>
> $$\sum F_y = 0: \quad 500\text{ N} - A_y = 0 \implies A_y = 500\text{ N}$$
>
> > [!success] Answer
> > $F_{BC} = 707.1\text{ N (C)}$, $F_{BA} = 500\text{ N (T)}$, $F_{CA} = 500\text{ N (T)}$; support reactions $C_y = 500\text{ N}$ upward, $A_x = 500\text{ N}$ left, $A_y = 500\text{ N}$ downward.

> [!example] Worked Example 2. Reactions first, then 3-4-5 joint progression (Hibbeler Example 6.3)
> Determine the force in every member of the four-joint truss shown in Figure 2a: roller at $A(0,0)$, top joint $B(3,4)\text{ m}$ carrying $400\text{ N}$ downward, pin at $C(6,4)\text{ m}$, and joint $D(6,0)$ carrying $600\text{ N}$ to the right. Indicate tension or compression. *(Hibbeler pp. 280–281)*
>
> **Basis.** Every joint meets at least three unknowns before external reactions are found ($j = 4, m = 5, r = 3$). Solve global equilibrium first, then march from $A \to D \to C$. Diagonal members $AB$ and $BD$ follow a $3\text{–}4\text{–}5$ slope triangle ($\Delta x = 3\text{ m}, \Delta y = 4\text{ m}, L = 5\text{ m}$).
>
> **Step 1. Global support reactions** ($C_x$ assumed left, $C_y$ assumed down, $A_y$ upward)
>
> $$\sum F_x = 0: \quad 600\text{ N} - C_x = 0 \implies C_x = 600\text{ N (left)}$$
>
> $$\sum M_C = 0: \quad -A_y(6\text{ m}) + (400\text{ N})(3\text{ m}) + (600\text{ N})(4\text{ m}) = 0$$
>
> $$A_y = \frac{1200\text{ N}\cdot\text{m} + 2400\text{ N}\cdot\text{m}}{6\text{ m}} = 600\text{ N (upward)}$$
>
> $$\sum F_y = 0: \quad 600\text{ N} - 400\text{ N} - C_y = 0 \implies C_y = 200\text{ N (downward)}$$
>
> **Step 2. Joint A** ($F_{AB}$ assumed in compression pushing down-left; $F_{AD}$ assumed in tension pulling right)
>
> $$\sum F_y = 0: \quad 600\text{ N} - \frac{4}{5}F_{AB} = 0 \implies F_{AB} = 750\text{ N (C)}$$
>
> $$\sum F_x = 0: \quad F_{AD} - \frac{3}{5}(750\text{ N}) = 0 \implies F_{AD} = 450\text{ N (T)}$$
>
> **Step 3. Joint D** ($F_{AD} = 450\text{ N}$ pulls left; $F_{DB}$ initially assumed in compression pushing down-right; $F_{DC}$ assumed in compression pushing down)
>
> $$\sum F_x = 0: \quad -450\text{ N} + \frac{3}{5}F_{DB} + 600\text{ N} = 0 \implies F_{DB} = -250\text{ N}$$
>
> The negative sign reverses the assumed compressive arrow, so $F_{DB} = 250\text{ N (T)}$. Retaining the negative scalar in $\sum F_y = 0$ avoids redrawing:
>
> $$\sum F_y = 0: \quad -F_{DC} - \frac{4}{5}(-250\text{ N}) = 0 \implies F_{DC} = 200\text{ N (C)}$$
>
> **Step 4. Joint C** ($C_x = 600\text{ N}$ left, $C_y = 200\text{ N}$ down, $F_{DC} = 200\text{ N}$ pushing up, $F_{CB}$ assumed pushing right)
>
> $$\sum F_x = 0: \quad F_{CB} - 600\text{ N} = 0 \implies F_{CB} = 600\text{ N (C)}$$
>
> Vertical check: $\sum F_y = 200\text{ N} - 200\text{ N} = 0$.
>
> > [!success] Answer
> > $F_{AB} = 750\text{ N (C)}$, $F_{AD} = 450\text{ N (T)}$, $F_{DB} = 250\text{ N (T)}$, $F_{DC} = 200\text{ N (C)}$, $F_{CB} = 600\text{ N (C)}$.

### 2.2 Zero-force members by inspection

Identifying zero-force members before writing equilibrium equations strips down large roof and bridge trusses in seconds. Although these bars carry zero axial load under the current loading case, builders keep them in the frame to brace compression chords against buckling and to carry secondary or reversed loads during erection and wind gusts. *(Hibbeler pp. 282–283)*

> [!tip] Quick fact
> **Zero-Force Rule 1 (two-member unloaded joint):** If only **two non-collinear members** meet at a joint and **no external force or support reaction** acts on that joint, both members are zero-force members. *(Hibbeler p. 282)*

> [!tip] Quick fact
> **Zero-Force Rule 2 (three-member collinear joint):** If **three members** meet at a joint and **two are collinear**, the third member is a zero-force member provided **no external force or support reaction has a component along that third member**. The two collinear bars then carry equal axial forces. *(Hibbeler p. 283)*

![[stat-4-02.png|480]]
*Example 2 truss geometry, Joint A free-body diagram with 3-4-5 slope components, and the two zero-force joint inspection rules. Based on Hibbeler Figs. 6–10 to 6–12.*

> [!example] Worked Example 3. Identifying zero-force members in a Fink roof truss (Hibbeler Example 6.4)
> Identify all zero-force members in the Fink roof truss loaded with $2\text{ kN}$ perpendicular to the left rafter at $B$ and $5\text{ kN}$ vertically downward at apex $C$ (bottom chord $A\text{–}H\text{–}G\text{–}F\text{–}E$ horizontal; top rafters $A\text{–}B\text{–}C$ and $C\text{–}D\text{–}E$; web struts $BH, HC, GC, FC, DF$). *(Hibbeler p. 284)*
>
> **Basis.** Apply Zero-Force Rule 2 systematically at every 3-member joint along the unloaded bottom chord and the right rafter. Avoid starting at loaded or multi-unknown joints such as $C$ (five members plus $5\text{ kN}$ load).
>
> **Step 1. Joint G** (bottom chord $HG$ and $GF$ are horizontal and collinear; $GC$ is vertical; no external load at $G$)
>
> $$\sum F_y = 0: \quad F_{GC} = 0$$
>
> **Step 2. Joint D** (rafter segments $CD$ and $DE$ are collinear; $DF$ meets at an angle; no external load at $D$)
>
> Orienting $x'$ perpendicular to $CE$ along $DF$:
>
> $$\sum F_{x'} = 0: \quad F_{DF} = 0$$
>
> **Step 3. Joint F** (once $F_{DF} = 0$, only three active bars remain at $F$: collinear horizontal chords $FG$ and $FE$, plus inclined member $FC$ at angle $\theta \neq 90^\circ$ to the vertical; no external load at $F$)
>
> $$\sum F_y = 0: \quad F_{FC}\cos\theta = 0 \implies F_{FC} = 0$$
>
> **Step 4. Verify Joints B and H**
>
> At joint $B$, rafter segments $BA$ and $BC$ are collinear, **but** the $2\text{ kN}$ external load acts directly along strut $BH$, so $F_{BH} = 2\text{ kN (C)}$. At joint $H$, horizontal chords $HA$ and $HG$ are collinear, but $BH$ pushes downward at $H$, so $HC$ must supply an upward component and is **not** zero.
>
> > [!success] Answer
> > Zero-force members: **$GC$, $DF$, and $FC$**. Members $BH$ and $HC$ carry load.

---

## 3. Method of sections and compound trusses

When a problem asks for the force in only one or two interior members of a multi-panel bridge or roof truss, marching through six or eight joints wastes exam time and compounds rounding errors. The **Method of Sections** passes an imaginary cut completely across the truss to isolate a rigid multi-member segment in equilibrium. *(Hibbeler p. 291)*

> [!info] Method of Sections
> A truss-analysis method based on the fact that if an entire truss is in equilibrium, any isolated segment of it is also in equilibrium under the three coplanar rigid-body equations:
>
> $$\sum F_x = 0, \qquad \sum F_y = 0, \qquad \sum M_O = 0$$
>
> Because only three independent equations exist for a planar segment, choose a cut that crosses **at most three members with unknown forces**.
>
> *(Hibbeler pp. 291–293)*

### 3.1 Picking moment centers and sliding forces

Strategic moment-center selection turns a $3 \times 3$ system into three one-line equations: *(Hibbeler pp. 292–293)*

1. **Intersect two unknowns:** Sum moments about the point where the lines of action of two unknown cut forces cross. That point does **not** have to lie on the isolated segment—it can lie on the discarded side of the cut, or even outside the truss entirely when chords are non-parallel.
2. **Parallel chords:** If two cut members are parallel (for example, horizontal top and bottom bridge chords), sum forces perpendicular to them to solve the diagonal member directly.
3. **Slide a force along its line of action:** By the principle of transmissibility, an inclined cut member force may be slid to any joint on its line of action (such as its intersection with a chord) before resolving it into $x$ and $y$ components for a moment arm calculation. *(Hibbeler p. 295)*

### 3.2 Solving compound trusses

When two simple trusses are joined by three non-parallel, non-concurrent links (Figure 1c), every single joint on the connecting boundary meets at least three unknowns and the Method of Joints stalls. Passing a **Method of Sections cut through those three connecting links** solves all three link forces immediately, after which each simple sub-truss can be finished by the Method of Joints. *(MESL Roadmap §9.4)*

![[stat-4-03.png|480]]
*Method of Sections cut a–a isolating the left segment in Example 4 (moment centers G and C), and extending non-parallel chords GF and CD to their external intersection O in Example 5. Based on Hibbeler Figs. 6–16 and 6–17.*

> [!example] Worked Example 4. Direct single-equation extraction by Method of Sections (Hibbeler Example 6.5)
> Determine the forces in members $GE$, $GC$, and $BC$ of the truss shown in Figure 3a ($A(0,0)$ pin, $B(4,0)$, $C(8,0)$ with $1200\text{ N}$ downward load, $D(12,0)$ roller, $G(4,3)$, $E(8,3)$ with $400\text{ N}$ rightward load). *(Hibbeler p. 294)*
>
> **Basis.** Cut $a\text{-}a$ passes through the exact three target members ($GE$, $GC$, $BC$). First solve external support reactions using the entire truss so the left segment has three unknowns and zero external loads on its nodes.
>
> **Step 1. Global reactions**
>
> $$\sum F_x = 0: \quad 400\text{ N} - A_x = 0 \implies A_x = 400\text{ N (left)}$$
>
> $$\sum M_A = 0: \quad -(1200\text{ N})(8\text{ m}) - (400\text{ N})(3\text{ m}) + D_y(12\text{ m}) = 0 \implies D_y = 900\text{ N (upward)}$$
>
> $$\sum F_y = 0: \quad A_y - 1200\text{ N} + 900\text{ N} = 0 \implies A_y = 300\text{ N (upward)}$$
>
> **Step 2. Force in $BC$** (isolate left segment; sum moments about $G(4,3)$, where $F_{GE}$ and $F_{GC}$ intersect; assume $F_{BC}$ pulls right in tension)
>
> $$\sum M_G = 0: \quad -(300\text{ N})(4\text{ m}) - (400\text{ N})(3\text{ m}) + F_{BC}(3\text{ m}) = 0$$
>
> $$F_{BC} = \frac{1200\text{ N}\cdot\text{m} + 1200\text{ N}\cdot\text{m}}{3\text{ m}} = 800\text{ N (T)}$$
>
> **Step 3. Force in $GE$** (sum moments about $C(8,0)$, where $F_{GC}$ and $F_{BC}$ intersect; assume $F_{GE}$ pushes left in compression)
>
> $$\sum M_C = 0: \quad -(300\text{ N})(8\text{ m}) + F_{GE}(3\text{ m}) = 0$$
>
> $$F_{GE} = \frac{2400\text{ N}\cdot\text{m}}{3\text{ m}} = 800\text{ N (C)}$$
>
> **Step 4. Force in diagonal $GC$** ($GE$ and $BC$ are horizontal; $GC$ has $4\text{ m}$ run and $3\text{ m}$ rise, so $L = 5\text{ m}$ and vertical component ratio is $3/5$; assume $F_{GC}$ pulls down-right in tension)
>
> $$\sum F_y = 0: \quad 300\text{ N} - \frac{3}{5}F_{GC} = 0$$
>
> $$F_{GC} = \frac{5}{3}(300\text{ N}) = 500\text{ N (T)}$$
>
> > [!success] Answer
> > $F_{BC} = 800\text{ N (T)}$, $F_{GE} = 800\text{ N (C)}$, $F_{GC} = 500\text{ N (T)}$.

> [!example] Worked Example 5. Non-parallel chords and sliding transmissibility (Hibbeler Example 6.6)
> Determine the force in diagonal web member $CF$ of the roof truss shown in Figure 3b: bottom chord $A\text{–}B\text{–}C\text{–}D\text{–}E$ has four $4\text{ m}$ bays ($16\text{ m}$ span); top joints sit at $H(4,4)\text{ m}$, $G(8,6)\text{ m}$, and $F(12,4)\text{ m}$; downward loads are $5\text{ kN}$ at $C$ and $3\text{ kN}$ at $D$. *(Hibbeler p. 295)*
>
> **Basis.** Cut $a\text{-}a$ passes through $GF$, $CF$, and $CD$. Because top chord $GF$ slopes downward ($2\text{ m}$ drop per $4\text{ m}$ run) toward bottom chord $CD$, their lines of action meet outside the truss at point $O$. Taking moments about $O$ yields $F_{CF}$ in one equation.
>
> **Step 1. Right support reaction $E_y$** (global $\sum M_A = 0$)
>
> $$\sum M_A = 0: \quad -(5\text{ kN})(8\text{ m}) - (3\text{ kN})(12\text{ m}) + E_y(16\text{ m}) = 0$$
>
> $$E_y = \frac{40\text{ kN}\cdot\text{m} + 36\text{ kN}\cdot\text{m}}{16\text{ m}} = 4.75\text{ kN (upward)}$$
>
> **Step 2. Locate intersection point $O$** (distance $x$ to the right of $E$)
>
> From $F$ ($4\text{ m}$ above $D$) dropping $2\text{ m}$ over $4\text{ m}$ horizontally, the slope reaches $y = 0$ after another $8\text{ m}$ from $D$, or by similar triangles:
>
> $$\frac{4\text{ m}}{4\text{ m} + x} = \frac{6\text{ m}}{8\text{ m} + x} \implies 32 + 4x = 24 + 6x \implies x = 4\text{ m}$$
>
> Thus $O$ lies $4\text{ m}$ right of $E$, $8\text{ m}$ right of $D$, and $12\text{ m}$ right of $C$.
>
> **Step 3. Solve $F_{CF}$ by moments about $O$** (assume $F_{CF}$ pushes down-left toward $C$ in compression at $45^\circ$; slide $F_{CF}$ to $C$ so $F_{CF}\cos 45^\circ$ passes through $O$ with zero moment arm, leaving only $F_{CF}\sin 45^\circ$ at $12\text{ m}$)
>
> $$\sum M_O = 0: \quad -F_{CF}\sin 45^\circ(12\text{ m}) + (3\text{ kN})(8\text{ m}) - (4.75\text{ kN})(4\text{ m}) = 0$$
>
> $$F_{CF} = \frac{24\text{ kN}\cdot\text{m} - 19\text{ kN}\cdot\text{m}}{12\sin 45^\circ\text{ m}} = \frac{5}{8.4853} = 0.589\text{ kN (C)}$$
>
> > [!success] Answer
> > $F_{CF} = 0.589\text{ kN (C)}$.

> [!example] Worked Example 6. Combining a 4-member section cut with a joint cut (Hibbeler Example 6.7)
> Determine the force in vertical hanger $EB$ of the pitched roof truss ($30^\circ$ rafters $A\text{–}F\text{–}E$ and $E\text{–}D\text{–}C$; horizontal bottom chord $A\text{–}B\text{–}C$ with $AB = 4\text{ m}$, $BC = 4\text{ m}$; vertical loads $1000\text{ N}$ at $A$, $3000\text{ N}$ at $F$ at $x = 2\text{ m}$, $1000\text{ N}$ at $E$, $1000\text{ N}$ at $D$; vertical support reactions $A_y = 4000\text{ N}$ and $C_y = 2000\text{ N}$). *(Hibbeler p. 296)*
>
> **Basis.** Any straight section crossing vertical member $EB$ must cross four unknowns ($ED, EB, FB, AB$). However, three of those four ($EB, FB, AB$) intersect at joint $B$, so $\sum M_B = 0$ on section $a\text{-}a$ isolates $F_{ED}$. With $F_{ED}$ known, joint $E$ (section $b\text{-}b$) gives $F_{EB}$ directly.
>
> **Step 1. Solve $F_{ED}$ from section $a\text{-}a$** (isolate left half; assume $F_{ED}$ pushes toward $E$ along the $30^\circ$ right rafter in compression; slide $F_{ED}$ to $C$, $4\text{ m}$ right of $B$, where $F_{ED}\cos 30^\circ$ passes through $B$)
>
> $$\sum M_B = 0: \quad (1000\text{ N})(4\text{ m}) + (3000\text{ N})(2\text{ m}) - (4000\text{ N})(4\text{ m}) + F_{ED}\sin 30^\circ(4\text{ m}) = 0$$
>
> $$F_{ED} = \frac{16\,000\text{ N}\cdot\text{m} - 10\,000\text{ N}\cdot\text{m}}{4\sin 30^\circ\text{ m}} = 3000\text{ N (C)}$$
>
> **Step 2. Isolate joint $E$ (section $b\text{-}b$)** ($F_{ED} = 3000\text{ N}$ pushes up-left at $30^\circ$; $F_{EF}$ assumed in compression pushing up-right at $30^\circ$; $F_{EB}$ assumed pulling down in tension)
>
> $$\sum F_x = 0: \quad F_{EF}\cos 30^\circ - (3000\text{ N})\cos 30^\circ = 0 \implies F_{EF} = 3000\text{ N (C)}$$
>
> $$\sum F_y = 0: \quad 2(3000\text{ N})\sin 30^\circ - 1000\text{ N} - F_{EB} = 0$$
>
> $$F_{EB} = 3000\text{ N} - 1000\text{ N} = 2000\text{ N (T)}$$
>
> > [!success] Answer
> > $F_{EB} = 2000\text{ N (T)}$.

---

## 4. Space Trusses (3D Analysis)

Space trusses support wide-span roofs, stadium domes, industrial cranes and transmission towers in three dimensions. The basic rigid cell is a **tetrahedron** of six bars and four joints; each expansion adds **three new bars and one new joint**, giving $m = 3j - 6$ for a space truss supported by $r = 6$ external reactions ($m + r = 3j$). *(Hibbeler p. 301)*

> [!info] Space truss and ball-and-socket model
> A **space truss** is a three-dimensional pin-jointed framework whose members act as spatial two-force members under joint loads and **ball-and-socket joints**.
>
> Joint equilibrium (start at a joint with $\le 3$ unknowns): $\sum F_x = 0$, $\sum F_y = 0$, $\sum F_z = 0$.
>
> Segment equilibrium (Method of Sections): $\sum F_x = \sum F_y = \sum F_z = 0$ and $\sum M_x = \sum M_y = \sum M_z = 0$.
>
> *(Hibbeler p. 301)*

### 4.1 Unit vectors and the 3D zero-force inspection rule

Each 3D member force from joint $A$ toward joint $B$ is written using its position unit vector $\mathbf{u}_{AB} = \mathbf{r}_{AB} / r_{AB}$: *(Hibbeler p. 302)*

$$\mathbf{F}_{AB} = F_{AB}\,\mathbf{u}_{AB} = F_{AB}\left(\frac{x_B - x_A}{r_{AB}}\,\mathbf{i} + \frac{y_B - y_A}{r_{AB}}\,\mathbf{j} + \frac{z_B - z_A}{r_{AB}}\,\mathbf{k}\right)$$

> [!tip] Quick fact
> **3D Zero-Force Rule:** If all members at an unloaded, unsupported joint lie in a **single plane** except **one out-of-plane member**, summing forces perpendicular to that plane forces the out-of-plane member to carry **zero force**. *(Hibbeler p. 302)*

![[stat-4-04.png|480]]
*3D geometry and joint vector equilibrium for the space truss in Example 7. Based on Hibbeler Fig. 6–20.*

> [!example] Worked Example 7. Space truss by 3D Method of Joints (Hibbeler Example 6.8)
> Determine the forces in the members of the space truss shown in Figure 4a: $C(0,0,0)$, $D(0,2,0)$, $E(2,2,0)$, $A(0,0,2)$, and $B(0,2,2)\text{ m}$, loaded by $\mathbf{P} = \{-4\mathbf{j}\}\text{ kN}$ at $A$ and $2\text{ kN}$ downward ($-\mathbf{k}$) at $B$. *(Hibbeler p. 302)*
>
> **Basis.** Joint $A$ has one known load ($\mathbf{P} = -4\mathbf{j}\text{ kN}$) and three unknown members ($AB$, $AC$, $AE$). Solve Joint $A$ first, then move to Joint $B$.
>
> **Step 1. Joint A** (assume $F_{AB}$ pulls along $+y$, $F_{AC}$ pulls along $-z$, $F_{AE}$ pulls from $A(0,0,2)$ to $E(2,2,0)$)
>
> Position vector $\mathbf{r}_{AE} = 2\mathbf{i} + 2\mathbf{j} - 2\mathbf{k}\text{ m}$, length $r_{AE} = \sqrt{2^2 + 2^2 + (-2)^2} = \sqrt{12} = 2\sqrt{3}\text{ m}$:
>
> $$\mathbf{F}_{AE} = F_{AE}\,\frac{2\mathbf{i} + 2\mathbf{j} - 2\mathbf{k}}{2\sqrt{3}} = F_{AE}\left(\frac{1}{\sqrt{3}}\mathbf{i} + \frac{1}{\sqrt{3}}\mathbf{j} - \frac{1}{\sqrt{3}}\mathbf{k}\right) \approx F_{AE}(0.5774\,\mathbf{i} + 0.5774\,\mathbf{j} - 0.5774\,\mathbf{k})$$
>
> Applying $\sum \mathbf{F} = \mathbf{0}$:
>
> $$\sum F_x = 0: \quad 0.5774\,F_{AE} = 0 \implies F_{AE} = 0$$
>
> $$\sum F_y = 0: \quad -4\text{ kN} + F_{AB} + 0.5774(0) = 0 \implies F_{AB} = 4.00\text{ kN (T)}$$
>
> $$\sum F_z = 0: \quad -F_{AC} - 0.5774(0) = 0 \implies F_{AC} = 0$$
>
> **Step 2. Joint B** ($F_{AB} = 4.00\text{ kN}$ pulls in $-y$; $F_{BE}$ assumed pushing toward $B$ along $(-\mathbf{i} + \mathbf{k})/\sqrt{2}$ or pulling toward $E$ along $(\mathbf{i} - \mathbf{k})/\sqrt{2}$; $F_{CB}$ assumed pushing from $C(0,0,0)$ to $B(0,2,2)$ along $(\mathbf{j} + \mathbf{k})/\sqrt{2}$; $F_{BD}$ pulling down along $-\mathbf{k}$)
>
> $$\sum F_x = 0: \quad F_{BE}\left(\frac{1}{\sqrt{2}}\right) = 0 \implies F_{BE} = 0$$
>
> $$\sum F_y = 0: \quad -4\text{ kN} + F_{CB}\left(\frac{1}{\sqrt{2}}\right) = 0 \implies F_{CB} = 4\sqrt{2} = 5.66\text{ kN (C)}$$
>
> $$\sum F_z = 0: \quad -2\text{ kN} - F_{BD} + F_{CB}\left(\frac{1}{\sqrt{2}}\right) = 0$$
>
> $$-2\text{ kN} - F_{BD} + (5.657\text{ kN})\left(\frac{1}{\sqrt{2}}\right) = 0 \implies F_{BD} = -2\text{ kN} + 4\text{ kN} = 2.00\text{ kN (T)}$$
>
> *(By the 3D zero-force rule, base bars $DE$, $DC$, and $CE$ carry zero force because no horizontal load components remain at $D$ or $C$.)*[^ex68-trunc][^ex68-sign]
>
> > [!success] Answer
> > $F_{AB} = 4.00\text{ kN (T)}$, $F_{CB} = 5.66\text{ kN (C)}$, $F_{BD} = 2.00\text{ kN (T)}$; $F_{AC} = F_{AE} = F_{BE} = F_{DE} = F_{DC} = F_{CE} = 0$.

---

## 5. Frames and machines

Unlike trusses, **frames** and **machines** contain at least one **multi-force member**—a bar subjected to three or more forces, or to forces plus a couple moment. Because a multi-force member carries bending and shear in addition to axial force, its pin forces do **not** act along the bar axis and must be drawn as rectangular components ($B_x, B_y$). *(Hibbeler pp. 305–306)*

> [!info] Frame vs. Machine
> A **frame** is a stationary structure built with pin-connected multi-force members to support loads (such as a crane boom or wall bracket).
>
> A **machine** contains moving parts and is built to transmit and alter the magnitude or direction of applied forces (such as pliers, hoists, or toggle clamps).
>
> *(Hibbeler p. 305)*

### 5.1 Dismembering rules and two-force member shortcuts

Analyzing any statically determinate frame or machine follows four rules: *(Hibbeler pp. 305, 311, 314)*

1. **Try the entire structure first.** If external support reactions have at most three unknowns, solve them from the global FBD before taking anything apart. If the structure has more than three external unknowns (such as a compound beam or an A-frame with two fixed pins), you must dismember it.
2. **Apply Newton's third law at every cut pin.** Whatever $B_x, B_y$ arrows you draw on member 1, draw **equal and opposite** $B_x, B_y$ arrows on member 2. If a pin connects **three or more members** (or a pulley plus two bars), draw a separate FBD of the **pin itself**.
3. **Spot every two-force member first.** Any straight or curved bar pinned only at two points with **no intermediate loads or couples** is a two-force member. Representing it by a single unknown scalar $F_{AB}$ along the line joining its two pins eliminates three unnecessary equilibrium equations. *(Hibbeler p. 314)*
4. **Continuous frictionless cables.** A single continuous rope passing over frictionless pulleys carries **constant tension $T$** along its entire length; each pulley pin experiences the resultant of all rope segments wrapped around it.

![[stat-4-05.png|480]]
*Dismembering a two-member frame by recognizing two-force member AB (Example 9) and separating a statically indeterminate compound beam at internal pin B (Example 10). Based on Hibbeler Figs. 6–28 and 6–29.*

> [!example] Worked Example 8. Frictionless pulley machine (Hibbeler Example 6.14)
> A continuous frictionless cable passes over three pulleys ($A$ attached to a $600\text{ N}$ load, $B$ linked to $C$ by rigid bar $BC$, and $C$ anchored to the ceiling) as shown in Hibbeler Fig. 6–26a: three vertical rope segments pull up on pulley $A$, two pull down on pulley $B$ against link tension $T$, and two pull down on pulley $C$ alongside link tension $T$ against ceiling support $R$. Find the applied pull $P$, link tension $T$, and ceiling reaction $R$. *(Hibbeler p. 312)*
>
> **Basis.** Ideal frictionless pulleys give uniform tension $P$ everywhere in the continuous cable. Link $BC$ is a two-force member carrying tension $T$ (pulling up on $B$ and pulling down on $C$).
>
> **Step 1. Pulley A equilibrium** (three upward segments of tension $P$ support $600\text{ N}$)
>
> $$\sum F_y = 0: \quad 3P - 600\text{ N} = 0 \implies P = \frac{600\text{ N}}{3} = 200\text{ N}$$
>
> **Step 2. Pulley B equilibrium** (link tension $T$ pulls up; two cable segments $P$ pull down)
>
> $$\sum F_y = 0: \quad T - 2P = 0 \implies T = 2(200\text{ N}) = 400\text{ N}$$
>
> **Step 3. Pulley C equilibrium** (ceiling reaction $R$ pulls up; link tension $T$ and two cable segments $P$ pull down)
>
> $$\sum F_y = 0: \quad R - 2P - T = 0 \implies R = 2(200\text{ N}) + 400\text{ N} = 800\text{ N}$$
>
> > [!success] Answer
> > $P = 200\text{ N}$, $T = 400\text{ N}$, $R = 800\text{ N}$ (ideal mechanical advantage $= 600\text{ N} / 200\text{ N} = 3$).

> [!example] Worked Example 9. Two-force member shortcut in a frame (Hibbeler Example 6.16)
> Frame $ABC$ in Figure 5a consists of inclined strut $AB$ ($3\text{ m}$ long at $60^\circ$ to horizontal, pinned at $A$ and $B$) supporting horizontal beam $BC$ ($4\text{ m}$ long, pinned at wall $C$, and carrying $2000\text{ N}$ downward at midpoint $2\text{ m}$ from $B$ and $C$). Determine the horizontal and vertical force components exerted by pin $C$ on member $BC$. *(Hibbeler p. 314)*
>
> **Basis.** Member $AB$ is pinned only at $A$ and $B$ with no intermediate load, so it is a **two-force member** whose force $F_{AB}$ acts along the $60^\circ$ axis. Isolating multi-force member $BC$ leaves only three unknowns ($F_{AB}, C_x, C_y$).
>
> **Step 1. Moment equilibrium about $C$ on member $BC$** (assume $F_{AB}$ pushes up-right at $60^\circ$)
>
> $$\sum M_C = 0: \quad (2000\text{ N})(2\text{ m}) - (F_{AB}\sin 60^\circ)(4\text{ m}) = 0$$
>
> $$F_{AB} = \frac{4000\text{ N}\cdot\text{m}}{4\sin 60^\circ\text{ m}} = 1154.7\text{ N}$$
>
> **Step 2. Force equilibrium on member $BC$** ($C_x$ assumed left, $C_y$ assumed upward)
>
> $$\sum F_x = 0: \quad (1154.7\text{ N})\cos 60^\circ - C_x = 0 \implies C_x = 577.4\text{ N} \approx 577\text{ N}$$
>
> $$\sum F_y = 0: \quad (1154.7\text{ N})\sin 60^\circ - 2000\text{ N} + C_y = 0$$
>
> $$C_y = 2000\text{ N} - 1000\text{ N} = 1000\text{ N}$$
>
> > [!success] Answer
> > $C_x = 577\text{ N}$ (left on $BC$), $C_y = 1000\text{ N}$ (upward on $BC$).

> [!example] Worked Example 10. Compound beam dismembered at an internal hinge (Hibbeler Example 6.17)
> Compound beam $ABC$ in Figure 5b is fixed to a wall at $A$, pinned internally at $B$ ($AB = 4\text{ m}$), and supported on a roller at $C$ ($BC = 2\text{ m}$). Segment $AB$ carries a $10\text{ kN}$ load at $2\text{ m}$ from $A$ inclined along a $3\text{–}4\text{–}5$ slope (down and left); segment $BC$ carries a uniform distributed load of $4\text{ kN/m}$ over its $2\text{ m}$ length. Find all support reactions at $A$ and $C$. *(Hibbeler p. 315)*
>
> **Basis.** The assembled beam has 4 external reactions ($A_x, A_y, M_A, C_y$) against only 3 global equations, so we must dismember at internal pin $B$. Segment $BC$ has only 3 unknowns ($B_x, B_y, C_y$) and is solved first; $B_x, B_y$ then reverse onto segment $AB$. The UDL resultant on $BC$ is $(4\text{ kN/m})(2\text{ m}) = 8\text{ kN}$ acting at $1\text{ m}$ from $B$.
>
> **Step 1. Segment $BC$ equilibrium** ($B_x$ right, $B_y$ upward on $BC$; $C_y$ upward)
>
> $$\sum F_x = 0: \quad B_x = 0$$
>
> $$\sum M_B = 0: \quad -(8\text{ kN})(1\text{ m}) + C_y(2\text{ m}) = 0 \implies C_y = 4.00\text{ kN (upward)}$$
>
> $$\sum F_y = 0: \quad B_y - 8\text{ kN} + 4.00\text{ kN} = 0 \implies B_y = 4.00\text{ kN (upward on } BC\text{)}$$
>
> **Step 2. Segment $AB$ equilibrium** (by Newton's third law, pin $B$ pushes **downward** with $B_y = 4.00\text{ kN}$ on $AB$; $A_x$ right, $A_y$ upward, $M_A$ counterclockwise)
>
> $$\sum F_x = 0: \quad A_x - (10\text{ kN})\left(\frac{3}{5}\right) + 0 = 0 \implies A_x = 6.00\text{ kN (right)}$$
>
> $$\sum M_A = 0: \quad M_A - (10\text{ kN})\left(\frac{4}{5}\right)(2\text{ m}) - (4.00\text{ kN})(4\text{ m}) = 0$$
>
> $$M_A = 16.0\text{ kN}\cdot\text{m} + 16.0\text{ kN}\cdot\text{m} = 32.0\text{ kN}\cdot\text{m (CCW)}$$
>
> $$\sum F_y = 0: \quad A_y - (10\text{ kN})\left(\frac{4}{5}\right) - 4.00\text{ kN} = 0 \implies A_y = 8.00\text{ kN} + 4.00\text{ kN} = 12.0\text{ kN (upward)}$$
>
> > [!success] Answer
> > $A_x = 6.00\text{ kN}$, $A_y = 12.0\text{ kN}$, $M_A = 32.0\text{ kN}\cdot\text{m (CCW)}$, $C_y = 4.00\text{ kN}$ (with internal pin reaction $B_x = 0$, $B_y = 4.00\text{ kN}$).

---

## 6. Self-checks

> [!question]- 1. A planar truss has $j = 6$ joints, $m = 9$ members, and is supported by one pin and one roller. Is it statically determinate? What if the roller is replaced by a second pin?
> > [!success]- Answer
> > With one pin ($2$ reactions) and one roller ($1$ reaction), $r = 3$, so $m + r = 9 + 3 = 12 = 2j = 2(6)$: **statically determinate** (assuming stable triangular bracing and non-parallel/non-concurrent supports). Replacing the roller with a second pin raises $r$ to $4$, so $m + r = 13 > 12$: **statically indeterminate to the 1st degree**.

> [!question]- 2. At an unloaded joint of a planar truss, two horizontal collinear bars meet a third bar angled at $35^\circ$ from the vertical. Which member carries zero force, and what relation holds between the two horizontal bars?
> > [!success]- Answer
> > By Zero-Force Rule 2, the angled third member carries **zero force** because no external load has a component along it. The two collinear horizontal members carry **equal axial forces of the same sense** (both tension or both compression).

> [!question]- 3. A symmetric Howe bridge truss spans $16\text{ m}$ in four $4\text{ m}$ panels, stands $3\text{ m}$ tall, and carries a single $24\text{ kN}$ downward load at the bottom center joint ($x = 8\text{ m}$). Cut vertically through the second panel ($x$ between $4\text{ m}$ and $8\text{ m}$), where the diagonal runs from $(4,0)$ up-right to $(8,3)$. Find the axial force in each cut member.
> > [!success]- Answer
> > Symmetry gives reactions $R_A = R_E = 12\text{ kN}$ upward. On the left segment ($0 \le x < 8\text{ m}$):
> > - $\sum M_{(8,0)} = 0$: $-(12\text{ kN})(8\text{ m}) + F_{\text{top}}(3\text{ m}) = 0 \implies F_{\text{top}} = \mathbf{32\text{ kN (C)}}$.
> > - $\sum M_{(4,3)} = 0$: $-(12\text{ kN})(4\text{ m}) + F_{\text{bot}}(3\text{ m}) = 0 \implies F_{\text{bot}} = \mathbf{16\text{ kN (T)}}$.
> > - $\sum F_y = 0$: $12\text{ kN} - \frac{3}{5}F_{\text{diag}} = 0 \implies F_{\text{diag}} = \mathbf{20\text{ kN (C)}}$ (pushing down-left on the left segment).

> [!question]- 4. Why can a Method of Sections cut cross four members in Example 6 and still solve $F_{ED}$, whereas a standard cut is limited to three unknown members?
> > [!success]- Answer
> > A coplanar rigid-body segment provides three equilibrium equations, so solving **all** cut members requires $\le 3$ unknowns. However, if **three of the four cut members intersect at a single point** ($B$ in Example 6), summing moments about that intersection eliminates all three and solves the fourth member ($F_{ED}$) directly.

> [!question]- 5. At an unloaded ball-and-socket joint in a 3D space truss, three members lie in the $x\text{–}y$ plane and a fourth member rises at $40^\circ$ above the $x\text{–}y$ plane. What is the force in the fourth member?
> > [!success]- Answer
> > **Zero.** Summing forces along the $z$-axis perpendicular to the $x\text{–}y$ plane gives $F_4 \sin 40^\circ = 0 \implies F_4 = 0$.

> [!question]- 6. A horizontal beam $BC$ ($4\text{ m}$ long) is pinned to a wall at $C$, supports $1500\text{ N}$ downward at its midpoint ($2\text{ m}$), and is braced at $B$ by a pin-ended strut $AB$ inclined at $30^\circ$ to the horizontal. Find $F_{AB}$ and the reaction components at $C$.
> > [!success]- Answer
> > Recognizing $AB$ as a two-force member inclined at $30^\circ$:
> > - $\sum M_C = 0$: $(1500\text{ N})(2\text{ m}) - F_{AB}\sin 30^\circ(4\text{ m}) = 0 \implies F_{AB} = \mathbf{1500\text{ N}}$ (in compression).
> > - $\sum F_x = 0$: $C_x = 1500\cos 30^\circ = \mathbf{1299\text{ N}}$.
> > - $\sum F_y = 0$: $C_y = 1500 - 1500\sin 30^\circ = \mathbf{750\text{ N}}$.

> [!question]- 7. A frictionless block-and-tackle hoist supports a $1200\text{ N}$ crate using four parallel vertical rope segments attached to the lower movable pulley block. What pull $P$ holds the crate at constant speed, and why can the crate still be analyzed with static equilibrium?
> > [!success]- Answer
> > Four segments each carry $P$, so $4P = 1200\text{ N} \implies P = \mathbf{300\text{ N}}$. Constant velocity means zero acceleration ($\mathbf{a} = \mathbf{0}$), so $\sum \mathbf{F} = \mathbf{0}$ still holds.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Determinacy and zero-force triage

**Spot it.** Multiple-choice or opening truss questions asking "how many zero-force members," "is the truss determinate," or giving a large roof/bridge truss with few loads.

**3-Minute Steps.**
1. Check $m + r = 2j$ (2D) or $m + r = 3j$ (3D).
2. Scan every **unloaded, unsupported** 2-member joint $\rightarrow$ cross out both bars.
3. Scan every 3-member joint with **2 collinear bars** and no external load component along the 3rd $\rightarrow$ cross out the 3rd bar.
4. Repeat the scan because removing one zero-force bar often turns a 4-member joint into a 3-member collinear joint (as at joint $F$ in Example 3).

**Traps & conventions.** Never declare a bar zero-force just because an adjacent joint is unloaded if a **support reaction** acts at that joint, or if an external load acts along the third bar.

**Sanity check.** After deleting all zero-force bars, the remaining active skeleton must still connect every load to the supports in rigid triangles.

### Pattern 2: Single-member force in a multi-panel truss (Method of Sections)

**Spot it.** A 6-to-12-panel Pratt, Howe, Warren, or pitched roof truss asking for the force in **one or two named interior bars**.

**3-Minute Steps.**
1. Solve external support reactions first (one $\sum M$ equation about the pin gives the roller reaction directly).
2. Draw one cut passing through the target bar and at most two other unknowns, and isolate the side with fewer external forces.
3. To extract a **chord**, sum moments about the opposite joint where the other chord and diagonal cross. To extract a **diagonal** between parallel chords, use $\sum F_y = 0$ (or $\sum F_\perp = 0$). To extract a **diagonal** between non-parallel chords, extend the two chords to their intersection $O$ and run $\sum M_O = 0$ (sliding the diagonal force along its axis if needed).

**Traps & conventions.** Using a joint reaction from the *discarded* half by mistake; forgetting to convert `kN` to `N` or `ft` to `in` consistently; forgetting whether a negative sign means compression when you assumed tension.

**Sanity check.** For a simply supported truss under downward gravity loads, **top chords are normally in compression** and **bottom chords are normally in tension**.

### Pattern 3: Frames with two-force members and compound beams

**Spot it.** Pin-connected L-brackets, A-frames, cranes, or multi-span beams with an internal hinge and $>3$ external support reactions.

**3-Minute Steps.**
1. Check global reactions first; if $\le 3$ unknowns, solve them on the whole-body FBD.
2. Tag every **two-force member** (pinned at 2 points only, zero intermediate loads or moments) and replace its 2-component pin force with one scalar $F$ along the pin-to-pin line.
3. Dismember at internal pins (starting on the sub-member with $\le 3$ unknowns, e.g., segment $BC$ in a compound beam) and reverse $B_x, B_y$ on the mating member.

**Traps & conventions.** Treating a member with a load or couple applied along its span as a two-force member; failing to reverse the sign of internal pin components when moving to the adjacent piece.

**Sanity check.** Re-assemble the solved external reactions and verify global $\sum F_x = 0$, $\sum F_y = 0$, and $\sum M = 0$ across the whole structure.

### Pattern 4: Pulley machines and mechanical advantage

**Spot it.** Block-and-tackle hoists, elevator counterweights, or frame-mounted pulleys lifting a mass $m$ or weight $W$ at constant speed.

**3-Minute Steps.**
1. Convert mass $m$ in `kg` to weight $W = mg$ using $g = 9.81\text{ m/s}^2$ (or check if the problem uses `kgf`).
2. Trace each **continuous frictionless cable** and assign one constant tension $T_i$ to it.
3. Cut around the movable load block (or elevator car) and count upward rope segments supporting the load.

**Traps & conventions.** Missing one rope segment attached directly to the pulley housing vs. the ceiling; confusing ideal mechanical advantage ($\text{IMA} = W/P$) with actual mechanical advantage when efficiency or friction is specified.

**Sanity check.** Tension $T$ in a single-rope hoist lifting $W$ must satisfy $P = W / n_{\text{segments}} \le W$.

---

## Appendix A. Formula sheet

| Quantity / Rule | Relation | Meaning and units |
|---|---|---|
| Planar truss determinacy | $m + r = 2j$ | $m$ members, $r$ external reactions, $j$ joints |
| Planar simple truss count | $m = 2j - 3$ | Minimal rigid truss with $r = 3$ |
| Space truss determinacy | $m + r = 3j$ | 3D truss; minimal simple cell $m = 3j - 6$ ($r = 6$) |
| Planar Method of Joints | $\sum F_x = 0,\; \sum F_y = 0$ | Applied per pin ($\le 2$ unknowns); forces in $\text{N, kN, lb}$ |
| Planar Method of Sections | $\sum F_x = 0,\; \sum F_y = 0,\; \sum M_O = 0$ | Applied to cut segment ($\le 3$ unknowns); moments in $\text{N}\cdot\text{m}, \text{lb}\cdot\text{ft}$ |
| 3D Method of Joints | $\sum F_x = \sum F_y = \sum F_z = 0$ | Applied per ball-and-socket joint ($\le 3$ unknowns) |
| 3D unit-vector member force | $\mathbf{F}_{AB} = F_{AB}\,\dfrac{\mathbf{r}_{AB}}{r_{AB}}$ | Projects axial force along $x, y, z$ axes |
| 3D Method of Sections | $\sum \mathbf{F} = \mathbf{0},\; \sum \mathbf{M} = \mathbf{0}$ | 6 scalar equations on 3D cut segment |
| 2D frame/machine member | $\sum F_x = \sum F_y = \sum M_O = 0$ | 3 equations per dismembered multi-force body |
| Weight from mass (SI) | $W = m\,g$ | $g = 9.81\text{ m/s}^2$; $W$ in $\text{N}$ for $m$ in $\text{kg}$ |

---

## Appendix B. Board traps

1. **Pulling vs. pushing on a joint:** Tension **pulls away** from the pin on a joint FBD; compression **pushes toward** the pin. Drawing the arrow backward flips tension and compression.
2. **Neglecting support reactions before Method of Joints:** If every joint starts with $\ge 3$ unknown bars, solve global support reactions first (or pick an unloaded 2-bar corner).
3. **Zero-force misidentification at loaded or supported joints:** A 2-member joint is **not** zero-force if an external load or support reaction acts at that pin.
4. **Cutting more than three unknown members:** A planar section gives only three equilibrium equations; cut at most three unknowns unless three of the four meet at one moment center.
5. **Picking a moment center on the wrong segment is allowed:** You may sum moments about a joint on the **discarded** half of the truss (or at an external intersection $O$), as long as you use only the forces acting on your **kept** segment.
6. **Forgetting to invert reaction signs across an internal pin:** In frames and compound beams, pin forces $B_x, B_y$ on member 1 must appear **equal and opposite** on member 2.
7. **Missing a two-force member:** Treating an unloaded two-pin strut as a multi-force member doubles the algebra and creates avoidable simultaneous equations.
8. **Adding an intermediate load to a "two-force" member:** Even a single external force, weight, or couple applied between the two pins turns the bar into a **multi-force** member whose pin reactions are no longer along the bar axis.
9. **Separate FBD for a 3-part pin:** When two bars and an external load or pulley meet on the same pin (as at pin $B$ in Hibbeler Fig. 6–34), draw the pin itself so no force is dropped.
10. **Counting rope segments on the wrong pulley:** Only the vertical cable segments attached directly to the **movable block/load** enter $\sum F_y = 0$ for that block; the free pulling end anchored to the ceiling or held downward from a fixed upper sheave does not lift the load directly unless it wraps back onto the movable block.
11. **Assuming $m + r = 2j$ guarantees stability:** Parallel or concurrent support reactions or unbraced rectangular panels become unstable even when $m + r = 2j$.
12. **Mixing mass and force units:** When loads are given in $\text{kg}$ alongside forces in $\text{N}$ or $\text{kN}$, multiply mass by $g = 9.81\text{ m/s}^2$ before writing $\sum F_y = 0$.

---

## Appendix C. Source index

**Hibbeler, *Engineering Mechanics: Statics*, 14th ed. (2016), Chapter 6**

| Textbook pp. (PDF pp.) | Content | Section in this pack |
|---|---|---|
| 273 (297–298) | Chapter opener and objectives | 1 |
| 273–275 (298–300) | 6.1 Simple Trusses, roof/bridge paths, design assumptions, T/C | 1, 1.1, 1.2 |
| 276–281 (301–306) | 6.2 Method of Joints; Examples 6.1–6.3 | 2, 2.1, Examples 1–2 |
| 282–284 (307–309) | 6.3 Zero-Force Members; Example 6.4 | 2.2, Example 3 |
| 285–290 (310–315) | Problem sets for Method of Joints | not used (practice sets) |
| 291–296 (316–321) | 6.4 Method of Sections; Examples 6.5–6.7 | 3, 3.1, Examples 4–6 |
| 297–300 (322–325) | Fundamental and Practice Problems (Sections) | not used (practice sets) |
| 301–302 (326–327) | 6.5 Space Trusses; Example 6.8 | 4, 4.1, Example 7 |
| 303–304 (328–329) | Practice Problems (Space Trusses) | not used (practice sets) |
| 305–320 (330–345) | 6.6 Frames and Machines; Examples 6.9–6.22 | 5, 5.1, Examples 8–10 |
| 321–336 (346–361) | Problem sets for Frames and Machines | not used (practice sets) |
| 337–341 (362–366) | Chapter Review and Review Problems | 1–5, Solving Guide |

**MESL Roadmap**

| Reference | Content | Section in this pack |
|---|---|---|
| §9.4 Structural Analysis | Plane & space trusses, simple/compound trusses, Joints, Zero-Force, Sections, Frames & Machines | 1.2, 2, 3.2, 4, 5 |

[^ex68-trunc]: Hibbeler (p. 302) prints $F_{CB} = 5.65\text{ kN (C)}$ by truncating $4\sqrt{2} = 5.6569\text{ kN}$; standard three-significant-figure rounding gives $5.66\text{ kN (C)}$.
[^ex68-sign]: In Hibbeler Example 6.8 (p. 302), Fig. 6–20c draws $\mathbf{F}_{BD}$ downward ($-\mathbf{k}$, tension pulling away from $B$), yet the printed equation reads $-2 + F_{BD} - F_{BE}/\sqrt{2} + F_{CB}/\sqrt{2} = 0$, which would yield $F_{BD} = -2\text{ kN}$. Matching the downward arrow in Fig. 6–20c gives $-2 - F_{BD} + F_{CB}/\sqrt{2} = 0$ and matches Hibbeler's stated answer $F_{BD} = +2\text{ kN (T)}$.
