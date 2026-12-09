---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Computer-Aided Drafting
topic: "3D parametric & assembly modeling"
subtopic:
  - Feature-based solid modeling & design intent
  - Assembly mates, BOM & interference checks
  - Feature-based solid modeling & design intent - concepts & definitions
  - Feature-based solid modeling & design intent - calculations & applications
  - Assembly mates, BOM & interference checks - concepts & definitions
  - Assembly mates, BOM & interference checks - calculations & applications
concepts:
  - wireframe, surface, and solid modeling (CSG and B-Rep)
  - parametric constraints, sketch degrees of freedom, and design intent
  - feature tree, parent-child dependencies, and rollback bar
  - primary 3D features (extrude, revolve, sweep, loft, rib, shell, draft, hole wizard)
  - Boolean operations, patterns, mirrors, and part configurations
  - 6 degrees of freedom (3T + 3R) and assembly mates
  - bottom-up vs top-down assembly modeling and skeleton sketches
  - interference detection, clearance verification, and collision detection
  - exploded views, associative BOMs, balloons, and mass properties
  - bidirectional 3D-to-2D drawing associativity
sources:
  - "Planchard, Engineering Design with SolidWorks 2023, Ch. 1-9"
  - "Tickoo, SolidWorks 2023 for Designers, 21st ed., Ch. 1-14"
  - "Zeid, Mastering CAD/CAM, 2nd ed., Ch. 6-8 (Solid Modeling and Assemblies)"
  - "Giesecke et al., Technical Drawing with Engineering Graphics, 15th ed., Ch. 3, 14"
  - "ASME Y14.41 (Digital Product Definition Data Practices); ASME Y14.100; ISO 16792"
status: unread
board-subject: MD
tags:
  - computer-aided-drafting
  - 3d-cad
  - parametric-modeling
  - assembly-modeling
  - reading-pack
semester: 2nd Year - 1st Semester
needs:
  - "[[Projections, sections & working drawings]]"
  - "[[2D CAD fundamentals]]"
---
# 3D parametric and assembly modeling

> [!abstract] Overview
> - **Section 1** contrasts wireframe, surface, and solid model representations and derives the topological validity rules behind **Constructive Solid Geometry (CSG)** and **Boundary Representation (B-Rep)** (Worked Example 1).
> - **Section 2** extends the 2D drafting primitives from [[2D CAD fundamentals]] into parametric sketching: geometric relations, sketch **Degrees of Freedom (DOF)**, solver states, and equation-driven **design intent** (Worked Example 2).
> - **Section 3** builds the 3D part workflow around the **Feature Tree**, parent-child dependencies, primary sketch-based features (Extrude, Revolve, Sweep, Loft), applied dress-up features, patterns, and configurations (Worked Example 3).
> - **Section 4** applies 3D rigid-body kinematics ($3T + 3R = 6\text{ DOF}$) to assembly modeling, standard mates, mechanical mates, and over-constrained error diagnosis (Worked Example 4).
> - **Section 5** compares **bottom-up**, **top-down (skeleton-driven)**, and hybrid assembly architectures along with rigid versus flexible subassemblies.
> - **Section 6** covers digital verification: static interference detection, clearance verification, dynamic collision detection, and composite mass-property integration (Worked Example 5).
> - **Section 7** connects 3D assemblies to the production drawing standards in [[Projections, sections & working drawings]] via **bidirectional associativity**, exploded views, and **associative Bills of Materials (BOMs)**.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** David C. Planchard, *Engineering Design with SolidWorks 2023* (Chapters 1 to 9), cited as *(Planchard Ch. n)*; Sham Tickoo, *SolidWorks 2023 for Designers* (21st ed., Chapters 1 to 14), cited as *(Tickoo Ch. n)*; Ibrahim Zeid, *Mastering CAD/CAM* (2nd ed., Chapters 6 to 8), cited as *(Zeid Ch. n)*; Giesecke et al., *Technical Drawing with Engineering Graphics* (15th ed., Chapters 3 and 14), cited as *(Giesecke Ch. n)*; and digital product definition standards cited directly by number (ASME Y14.41, ASME Y14.100, ISO 16792).

**How to read this pack.** Sections 1, 2, 3, 4, and 6 combine CAD architecture with short geometric and kinematic worked examples (Euler-Poincare topology, sketch DOF accounting, Pappus-Guldinus revolved volumes, gear-screw mate kinematics, and composite assembly center of gravity). Sections 5 and 7 focus on assembly strategy and production documentation workflows tested directly as conceptual questions.

**Assumed background.** Multiview orthographic projection, sectional views, thread callouts, balloons, and Bills of Materials from [[Projections, sections & working drawings]]; World/User Coordinate Systems, closed polylines, object snaps, and Model Space vs. Paper Space from [[2D CAD fundamentals]]. Sheet-metal flat patterns, freeform surface modeling, GD&T frames, and neutral file exchange (`STEP`, `IGES`, `STL`) continue in [[Specialized CAD & GD&T]].

## 1. Solid modeling representations: wireframe, surface, CSG and B-Rep

In [[2D CAD fundamentals]], a mechanical bracket exists as flat lines on an $XY$ drafting plane. Even if those lines are drawn in 3D space, a collection of edges cannot tell a computer which side of a wall is solid steel and which side is empty air. Without an unambiguous mathematical distinction between interior volume and exterior space, a CAD system cannot compute part mass, run finite element stress analysis, check whether a cap screw collides with a housing rib, or generate a CNC milling toolpath. **Solid modeling** solves this by storing a complete, closed, mathematically valid volumetric description of every component. *(Zeid Ch. 6; Giesecke Ch. 3)*

### 1.1 Wireframe, surface and solid models compared

Three geometric representations appear in CAD kernels, each storing progressively richer topological information. *(Zeid Ch. 6)*

| Representation | Stored geometry | Mass properties | Ambiguity and hidden-line removal | Primary mechanical engineering use |
|---|---|---|---|---|
| **Wireframe** | 3D points (vertices) and curves (edges) only | Impossible (no enclosed volume) | Ambiguous; cannot auto-hide rear edges reliably | Legacy 2D/3D layout sketches, quick path centerlines |
| **Surface** | Bounded mathematical faces (NURBS, Bezier) with zero wall thickness | Surface area only; no volume unless stitched watertight | Unambiguous faces; open shells have no inside/outside | Aerodynamic fairings, automotive body panels, turbine blades |
| **Solid** | Watertight closed volume with explicit interior/exterior topology | Exact volume, mass, CG, and moments of inertia | Fully unambiguous; supports interference, FEA, and CAM | Machined parts, castings, structural assemblies, production prints |

> [!tip] Quick fact
> Only a **solid model** (or a completely stitched, watertight closed surface body converted to a solid) can compute exact volume, mass, center of gravity, moments of inertia, and static assembly interference. *(Zeid Ch. 6; Planchard Ch. 1)*

### 1.2 Constructive Solid Geometry (CSG) and Boolean operations

> [!info] Constructive Solid Geometry (CSG)
> **Constructive Solid Geometry (CSG)** represents a complex 3D part as a binary tree of simple solid primitives (blocks, cylinders, cones, spheres, tori) combined through regularized **Boolean set operations**.
>
> The three regularized Boolean operators are **Union** ($A \cup B$, merges two volumes into one), **Difference** ($A - B$, subtracts tool volume $B$ from base volume $A$ to cut holes or pockets), and **Intersection** ($A \cap B$, retains only the overlapping volume shared by both solids).
>
> *(Zeid Ch. 6)*

Boolean **Union** and **Intersection** are commutative ($A \cup B = B \cup A$ and $A \cap B = B \cap A$), whereas **Difference** is strictly **non-commutative** ($A - B \neq B - A$). Subtracting a cylinder from a block creates a drilled plate; subtracting the block from the cylinder leaves only the protruding ends of the cylinder. Regularization discards dangling zero-thickness faces, edges, or isolated vertices that ordinary point-set operations can leave behind when two solids touch along a single plane. *(Zeid Ch. 6)*

### 1.3 Boundary Representation (B-Rep) and the Euler-Poincare formula

> [!info] Boundary Representation (B-Rep)
> **Boundary Representation (B-Rep)** defines a 3D solid by explicitly storing its enclosing boundary as a hierarchy of topological entities (**shells**, **faces**, **loops**, **edges**, and **vertices**) linked to underlying geometric equations (planes, cylinders, NURBS surfaces, lines, and arcs).
>
> Modern parametric CAD kernels (Parasolid, ACIS, Granite) use a **hybrid B-Rep / history-tree** architecture: the user builds features in CSG-like additive and subtractive steps, while the kernel evaluates and stores the resulting solid as a B-Rep mesh of faces, edges, and vertices so every face can be clicked, dimensioned, filleted, or mated.
>
> *(Zeid Ch. 6; Tickoo Ch. 1)*

To prevent invalid "non-manifold" solids (such as three faces meeting along one edge or an open missing face), B-Rep kernels enforce the **Euler-Poincare topological validity equation** for any valid 2-manifold polyhedral solid:

$$V - E + F - R = 2(S - G)$$

where $V$ is the number of **vertices**, $E$ is the number of **edges**, $F$ is the number of **faces**, $R$ is the number of **inner loops (rings)** formed by holes or pockets opening onto existing faces, $S$ is the number of disconnected **shells** (usually $S = 1$ for a single solid body without internal cavities), and $G$ is the **genus** (the number of independent through-holes or handles passing completely through the body). For a simple closed polyhedron with no holes ($S = 1$, $G = 0$, $R = 0$), the relation reduces to the classical Euler formula $V - E + F = 2$. *(Zeid Ch. 6)*

> [!tip] Quick fact
> A **blind pocket** adds an inner loop ($R$ increases by $1$) on the entry face without piercing the far side, so the genus $G$ does **not** change. A **through-hole** pierces both entry and exit faces; this raises $G$ by $1$ and adds $2$ inner loops ($R$ increases by $2$). *(Zeid Ch. 6)*

![[cad3d-01-wireframe-csg-brep.webp|480]]
*(a) Wireframe edge ambiguity compared against watertight B-Rep topology (vertices, edges, faces, and inner loops); (b) CSG Boolean difference tree for the machined mounting block in Worked Example 1. Based on Zeid Ch. 6.*

> [!example] Worked Example 1. Euler-Poincare Validity Check and CSG Mass Calculation
> A machined AISI 1020 steel mounting block ($\rho = 7870\text{ kg/m}^3$) starts as a rectangular cuboid measuring $120\text{ mm} \times 80\text{ mm} \times 40\text{ mm}$. Two subtractive CSG operations are applied: (1) a $30\text{ mm} \times 30\text{ mm}$ square through-hole passing through the $40\text{ mm}$ thickness, and (2) a $40\text{ mm} \times 25\text{ mm}$ rectangular blind pocket cut $15\text{ mm}$ deep into the top face and isolated from both the through-hole and outer edges.
> (a) Count $V$, $E$, $F$, $R$, $S$, and $G$, and verify topological validity with the Euler-Poincare equation.
> (b) Compute the net volume ($\text{cm}^3$) and finished mass ($\text{kg}$). *(Basis: Zeid Ch. 6 solid-modeling relations; standard AISI 1020 density $\rho = 7870\text{ kg/m}^3$.)*
>
> **Step 1. Track topological entities feature by feature**
> - Base cuboid ($S = 1$, $G = 0$, $R = 0$):
> $$V_0 = 8, \quad E_0 = 12, \quad F_0 = 6$$
> - Add square through-hole ($+8$ vertices, $+12$ edges, $+4$ interior wall faces, $+2$ inner loops on top and bottom faces, $+1$ genus):
> $$V_1 = 8 + 8 = 16, \quad E_1 = 12 + 12 = 24, \quad F_1 = 6 + 4 = 10, \quad R_1 = 2, \quad G = 1$$
> - Add rectangular blind pocket on top face ($+8$ vertices, $+12$ edges, $+5$ faces consisting of $4$ walls plus $1$ floor, $+1$ inner loop on top face, $+0$ genus):
> $$V = 16 + 8 = 24, \quad E = 24 + 12 = 36, \quad F = 10 + 5 = 15, \quad R = 2 + 1 = 3, \quad S = 1, \quad G = 1$$
>
> **Step 2. Check Euler-Poincare identity**
> $$\text{LHS} = V - E + F - R = 24 - 36 + 15 - 3 = 0$$
> $$\text{RHS} = 2(S - G) = 2(1 - 1) = 0$$
> Because $\text{LHS} = \text{RHS} = 0$, the B-Rep solid is topologically valid.
>
> **Step 3. Compute CSG net volume ($V_{\text{net}} = V_A - V_B - V_C$)**
> $$V_A = (120\text{ mm})(80\text{ mm})(40\text{ mm}) = 384{,}000\text{ mm}^3$$
> $$V_B = (30\text{ mm})(30\text{ mm})(40\text{ mm}) = 36{,}000\text{ mm}^3$$
> $$V_C = (40\text{ mm})(25\text{ mm})(15\text{ mm}) = 15{,}000\text{ mm}^3$$
> $$V_{\text{net}} = 384{,}000 - 36{,}000 - 15{,}000 = 333{,}000\text{ mm}^3 = 333.0\text{ cm}^3$$
>
> **Step 4. Compute finished mass**
> $$m = \rho V_{\text{net}} = \left(7870\ \frac{\text{kg}}{\text{m}^3}\right)\left(333{,}000 \times 10^{-9}\text{ m}^3\right) = 2.6207\text{ kg}$$
>
> > [!success] Answer
> > (a) $V = 24$, $E = 36$, $F = 15$, $R = 3$, $S = 1$, $G = 1$; $V - E + F - R = 0 = 2(S - G)$ (valid B-Rep solid).
> > (b) Net volume **$333.0\text{ cm}^3$**; finished steel mass **$2.62\text{ kg}$**.

## 2. Parametric sketching, constraints and design intent

In [[2D CAD fundamentals]], drafting relies on explicit coordinates (`@110,0`) and static edits (`TRIM`, `STRETCH`): if a flange width grows from $100\text{ mm}$ to $140\text{ mm}$, the drafter manually moves the bolt holes to re-center them. **Parametric 3D CAD** reverses that workflow. You first sketch a rough, clean closed contour on a datum plane, apply **geometric relations** that lock its shape, and then apply **driving dimensions** that solve the exact coordinates automatically. When any driving parameter changes later, the entire 3D part rebuilds to preserve the engineer's functional rules. *(Planchard Ch. 2; Tickoo Ch. 2)*

### 2.1 Geometric relations and driving vs. driven dimensions

> [!info] Parametric Modeling
> **Parametric modeling** is a constraint-based design methodology in which part geometry is governed by explicit variables (**driving dimensions** and equations) and **geometric relations** (constraints). Changing a single parameter propagates automatically through the sketch, 3D features, parent assemblies, and linked 2D drawings.
>
> *(Planchard Ch. 1; Zeid Ch. 6)*

Standard 2D sketch **geometric relations** replace raw coordinate entry with explicit engineering rules:
- **Position relations:** **Coincident** (joins two points, or a point onto a line/origin), **Midpoint** (locks a point to the center of a segment), **Concentric** (shares one center point between circles or arcs), **Collinear** (forces two line segments onto the same infinite line).
- **Orientation relations:** **Horizontal**, **Vertical**, **Parallel**, **Perpendicular**, **Tangent** (smooth continuous transition between a line and arc or two arcs).
- **Size and symmetry relations:** **Equal** (forces identical lengths or radii without repeating dimensions), **Symmetric** (mirrors two entities across a construction centerline). *(Planchard Ch. 2; Tickoo Ch. 2)*

Two dimension classes exist inside every parametric sketch:
- **Driving dimension:** Controls the geometry. Double-clicking it and typing a new number reshapes the sketch immediately.
- **Driven (reference) dimension:** Reports a calculated value (displayed in parentheses or gray) without constraining the solver. It updates automatically when driving dimensions change and prevents over-defining the sketch. *(Planchard Ch. 2)*

### 2.2 Sketch degrees of freedom (DOF) and solver states

Every unconstrained 2D sketch entity carries a fixed number of **Degrees of Freedom (DOF)** equal to the independent scalar coordinates needed to fix its position and size in the sketch plane:
- **Point:** **$2\text{ DOF}$** ($x, y$).
- **Line segment:** **$4\text{ DOF}$** (endpoints $x_1, y_1$ and $x_2, y_2$).
- **Circle:** **$3\text{ DOF}$** (center $x_c, y_c$ and radius $r$).
- **Circular arc:** **$5\text{ DOF}$** (center $x_c, y_c$, radius $r$, start angle $\theta_1$, and end angle $\theta_2$).

The parametric constraint solver tracks remaining degrees of freedom and reports three states (conventionally color-coded in SolidWorks and similar modelers):
1. **Under-defined ($\text{DOF} > 0$, blue):** One or more entities can still slide, rotate, or resize when dragged. Production parts should never leave under-defined sketches in the feature tree because downstream edits can flip geometry unpredictably.
2. **Fully defined ($\text{DOF} = 0$, black):** Every vertex, curve, and radius is uniquely locked relative to the **Sketch Origin** $(0, 0)$ through non-redundant relations and driving dimensions.
3. **Over-defined / Conflicting (red or yellow):** More constraints exist than degrees of freedom (for example, dimensioning both the overall length and every individual chain segment, or adding a `Horizontal` relation to a line already constrained at $15^\circ$). The solver flags the conflict until the redundant constraint is deleted or converted to a **driven (reference)** dimension. *(Planchard Ch. 2; Tickoo Ch. 2)*

> [!tip] Quick fact
> Always anchor the base sketch to the **Sketch Origin** $(0, 0)$ (via a `Coincident` corner or `Midpoint`/symmetry about the origin). A rectangle with `Horizontal`, `Vertical`, `Width`, and `Height` constraints is still **under-defined by 2 DOF** ($T_x, T_y$) until anchored to the origin. *(Planchard Ch. 2)*

### 2.3 Design intent and equation-driven parameters

> [!info] Design Intent
> **Design intent** is the planned behavior of a parametric model when its governing dimensions are edited. Two sketches can produce identical initial geometry yet behave completely differently during a design revision depending on how constraints, symmetry, and equations were applied.
>
> *(Planchard Ch. 1; Tickoo Ch. 2)*

Consider a $100\text{ mm} \times 60\text{ mm}$ steel plate with a $\varnothing 15\text{ mm}$ hole at its geometric center $(50, 30)$. If the drafter dimensions the hole at a fixed $50\text{ mm}$ from the left edge, widening the plate to $140\text{ mm}$ leaves the hole stranded off-center at $50\text{ mm}$. If instead the drafter locks the hole center using a **midpoint construction line**, a **Symmetric** relation, or a parametric **global-variable equation** ($x_c = W/2$, $y_c = H/2$), widening the plate to $140\text{ mm}$ automatically shifts the hole to $70\text{ mm}$ with zero manual rework. *(Planchard Ch. 2)*

![[cad3d-02-sketch-dof-and-design-intent.webp|480]]
*(a) Under-defined, fully defined, and over-defined sketch solver states; (b) design-intent comparison showing fixed edge offset breaking symmetry versus an equation-driven $x_c = W/2$ relation preserving center alignment when plate width grows from $100\text{ mm}$ to $140\text{ mm}$. Based on Planchard Ch. 2.*

> [!example] Worked Example 2. 2D Sketch DOF Accounting and Equation-Driven Design Intent
> A rectangular mounting plate sketch consists of $4$ independent line segments and $1$ interior circle. The engineer applies: (i) $4$ `Coincident` relations closing the four rectangle corners; (ii) $2$ `Horizontal` relations on the top and bottom edges; (iii) $2$ `Vertical` relations on the left and right edges; (iv) $1$ `Coincident` relation anchoring the bottom-left corner to the Sketch Origin $(0,0)$; and (v) driving dimensions $W = 100\text{ mm}$ and $H = 60\text{ mm}$, plus equations $x_c = W/2$, $y_c = H/2$, and $D = 0.25 H$.
> (a) Verify mathematically that the sketch reaches $\text{DOF} = 0$ (fully defined).
> (b) Compute the updated hole center $(x_c, y_c)$ and hole diameter $D$ if a design change revises the plate to $W = 140\text{ mm}$ and $H = 80\text{ mm}$. *(Basis: Planchard Ch. 2; Zeid Ch. 6 DOF counting.)*
>
> **Step 1. Count initial unconstrained sketch DOF**
> $$\text{DOF}_{\text{init}} = 4 \times (4\text{ DOF/line}) + 1 \times (3\text{ DOF/circle}) = 16 + 3 = 19$$
>
> **Step 2. Subtract DOF removed by geometric relations**
> - $4$ corner `Coincident` relations (each locks $\Delta x = 0, \Delta y = 0$, removing $2\text{ DOF}$): $4 \times 2 = 8\text{ DOF}$
> - $2$ `Horizontal` + $2$ `Vertical` relations (each removes $1\text{ DOF}$): $2 + 2 = 4\text{ DOF}$
> - $1$ `Coincident` corner-to-origin relation (removes $2\text{ DOF}$): $2\text{ DOF}$
> $$\text{DOF}_{\text{geom}} = 8 + 4 + 2 = 14$$
> Remaining DOF before dimensions: $19 - 14 = 5$.
>
> **Step 3. Subtract DOF removed by driving dimensions and equations**
> - $W$, $H$, $x_c = W/2$, $y_c = H/2$, and $D = 0.25 H$ each supply $1$ independent scalar equation:
> $$\text{DOF}_{\text{dim}} = 5$$
> $$\text{DOF}_{\text{final}} = 19 - 14 - 5 = 0 \quad (\text{Fully defined})$$
>
> **Step 4. Evaluate parametric propagation for $W = 140\text{ mm}$, $H = 80\text{ mm}$**
> $$x_c = \frac{W}{2} = \frac{140\text{ mm}}{2} = 70.0\text{ mm}$$
> $$y_c = \frac{H}{2} = \frac{80\text{ mm}}{2} = 40.0\text{ mm}$$
> $$D = 0.25 H = 0.25(80\text{ mm}) = 20.0\text{ mm}$$
>
> > [!success] Answer
> > (a) $\text{DOF}_{\text{final}} = 19 - 14 - 5 = \mathbf{0}$ (**fully defined**).
> > (b) Updated hole center **$(70.0\text{ mm},\, 40.0\text{ mm})$** and diameter **$D = 20.0\text{ mm}$**.

## 3. Feature-based modeling, parent-child history and solid operations

A 3D parametric part is never carved out of one giant mathematical block in a single command. Instead, the engineer builds it as a chronological stack of manufacturing-like operations (**features**) recorded in a **Feature Tree** (called the FeatureManager Design Tree in SolidWorks or Browser in Inventor). Every feature remembers its sketch, its end condition, and the parent geometry it references. *(Planchard Ch. 3; Tickoo Ch. 3)*

### 3.1 Feature tree, parent-child dependencies and the rollback bar

> [!info] Parent-Child Relationship
> A **parent feature** is existing geometry (a datum plane, face, edge, or axis) referenced during the creation of a subsequent **child feature**. Deleting or suppressing a parent either breaks or automatically suppresses every dependent child below it in the Feature Tree.
>
> *(Planchard Ch. 3; Tickoo Ch. 4)*

When a CAD model rebuilds, the kernel executes the Feature Tree **strictly top to bottom**. Two modeling practices keep large parts stable during engineering revisions:
- **Reference stable datums first:** Sketch primary features on the default **Front, Top, and Right planes** (or offset reference planes derived from them) rather than on fillet-trimmed faces that disappear if a fillet radius changes.
- **Use the Rollback Bar:** Dragging the **Rollback Bar** upward in the Feature Tree temporarily freezes the solid part at an earlier historical state so you can insert a missing rib, draft, or datum plane *before* downstream fillets without rebuilding the part from scratch. *(Planchard Ch. 4; Tickoo Ch. 4)*

### 3.2 Primary sketch-based 3D features

Four core sketch-based operations generate over 90% of mechanical solid geometry, each available in additive (**Boss/Base**) and subtractive (**Cut**) forms:

1. **Extrude:** Translates a closed 2D profile linearly along a vector (usually normal to the sketch plane). Choosing the right **end condition** embeds design intent:
   - **Blind:** Fixed numerical depth $d$ (breaks if wall thickness grows past $d$).
   - **Through All:** Cuts cleanly through the entire body regardless of future thickness changes.
   - **Up to Next / Up to Surface:** Terminates cleanly against the next solid face (ideal for mounting bosses meeting a curved housing).
   - **Mid Plane:** Extrudes symmetrically by $d/2$ on both sides of the sketch plane so the primary datum plane stays centered for mirror features and assembly mates.
2. **Revolve:** Rotates a closed half-section profile around a **centerline axis** through angle $\theta \le 360^\circ$. By the **Second Theorem of Pappus-Guldinus**, the volume of a full $360^\circ$ revolved solid equals the cross-sectional area $A$ multiplied by the circular path length of its centroid ($V = 2\pi \bar{r} A$). Revolve is the standard command for stepped shafts, pulleys, flanged hubs, pistons, and O-rings. The profile must lie strictly on **one side** of the axis and never cross it.
3. **Sweep:** Moves a closed cross-sectional **profile** along a 2D or 3D **guide path** (typically normal to the profile plane). Used for bent piping, hydraulic tubing, helical springs, O-ring grooves, and cable harnesses. The path curvature radius must exceed the profile half-width ($R_{\text{path}} > r_{\text{profile}}$) to avoid self-intersecting geometry.
4. **Loft:** Blends smoothly between **two or more** distinct cross-section profiles lying on separate planes (for example, a square duct transitioning to a circular pipe nozzle, or a tapered turbine blade), optionally controlled by **guide curves** and start/end tangency constraints. *(Planchard Ch. 3, 5; Tickoo Ch. 3, 7)*

> [!tip] Quick fact
> Use **Through All** or **Up to Next** instead of **Blind** whenever a bolt hole or mounting boss must stay flush after a wall-thickness revision. Use **Mid Plane** extrusions on symmetric housings so the default datum planes remain centered for mirror features and assembly mates. *(Planchard Ch. 3)*

### 3.3 Applied features, feature ordering and configurations

**Applied (dress-up) features** modify existing 3D faces or edges directly without requiring a separate 2D profile sketch:
- **Hole Wizard:** Generates standardized ISO/ANSI counterbored, countersunk, clearance, and tapped holes with built-in cosmetic thread data that transfers automatically into 2D hole callouts ([[Projections, sections & working drawings]], Section 6.3).
- **Shell:** Hollows out a solid body to a uniform wall thickness $t$ while removing selected open faces (used for cast housings, plastic enclosures, and sheet-metal tanks).
- **Rib:** Extrudes a thin structural stiffening web from a single open sketch line automatically down to adjacent curved or flat walls without requiring a closed profile sketch.
- **Draft:** Tapers vertical faces by a **draft angle** $\alpha$ (typically $1^\circ$ to $3^\circ$ for sand castings and $0.5^\circ$ to $2^\circ$ for injection-molded parts) relative to a pull direction so the part ejects cleanly from its mold or die. For a vertical wall of height $h$, the radial taper runout is $\Delta r = h\tan\alpha$.
- **Fillet and Chamfer:** Rounds sharp internal corners to reduce stress concentration ($K_t$) or bevels external edges for fastener lead-in and bur-free handling.
- **Linear, Circular, and Mirror Patterns:** Replicate features or bodies parametrically. **Circular patterns** around a central axis require a count $n$ and equal-spacing angle $\Delta\theta = 360^\circ / n$ (matching the 2D polar array geometry in [[2D CAD fundamentals]]).
- **Configurations and Design Tables:** Store an entire family of part sizes (such as M8 through M24 hex bolts of varying lengths, or a series of flange sizes) inside **one single part file** driven by an embedded spreadsheet (**Design Table**) that controls dimensions and feature suppression states. *(Planchard Ch. 4, 6; Tickoo Ch. 5, 8)*

> [!warning] Feature Ordering Trap: Shell vs. Fillet
> Applying **Fillet before Shell** produces a constant wall thickness $t$ around both outer and inner corners (an outer fillet $R_{\text{out}}$ automatically generates a concentric inner fillet $R_{\text{in}} = R_{\text{out}} - t$, provided $R_{\text{out}} > t$). Applying **Shell before Fillet** leaves a sharp internal corner and creates an uneven, thinned wall at the rounded exterior. Similarly, **Draft** must be applied **before Fillets** so mold-release taper is not blocked by curved edges, while decorative **Fillets and Chamfers** always sit at the **bottom of the Feature Tree** so no downstream sketches depend on them. *(Planchard Ch. 4; Tickoo Ch. 5)*

![[cad3d-03-feature-tree-and-3d-operations.webp|480]]
*(a) Four primary sketch-based 3D modeling operations (Extrude, Revolve, Sweep, and Loft); (b) Feature Tree parent-child regeneration order and Rollback Bar placement showing why dress-up fillets sit at the end. Based on Planchard Ch. 3–4 and Tickoo Ch. 3–5.*

> [!example] Worked Example 3. Revolved Flanged Hub Volume, Mass and Draft Taper
> A gray cast-iron flanged shaft hub ($\rho = 7150\text{ kg/m}^3$) is modeled by revolving a closed L-shaped half-profile $360^\circ$ around the $Z$-axis:
> - Flange outer diameter $D_f = 120\text{ mm}$, flange thickness $t_f = 18\text{ mm}$.
> - Cylindrical boss outer diameter $D_b = 64\text{ mm}$, boss height above flange $h_b = 42\text{ mm}$ (total length $60\text{ mm}$).
> - Central through-bore diameter $D_{\text{bore}} = 32\text{ mm}$.
> A **Hole Wizard** + **Circular Pattern** cuts $n = 6$ through-bolt holes of diameter $d_h = 10\text{ mm}$ through the $18\text{ mm}$ flange on a $92\text{ mm}$ pitch circle.
> (a) Compute the revolved blank volume using the **Second Theorem of Pappus-Guldinus** ($V = 2\pi \bar{r} A$), then subtract the $6$ bolt holes to find net volume ($\text{cm}^3$) and mass ($\text{kg}$).
> (b) If a $2^\circ$ inward casting **draft** is applied to the $42\text{ mm}$ tall boss starting from the flange face ($D_b = 64\text{ mm}$ at the base), find the radial taper runout $\Delta r$ and the resulting outer diameter at the top of the boss. *(Basis: Planchard Ch. 3–4; Pappus-Guldinus solid revolution.)*
>
> **Step 1. Decompose the revolved half-section into two rectangles (radius measured from $Z$-axis)**
> - Flange rectangle: radial width $w_1 = (120 - 32)/2 = 44.0\text{ mm}$, height $t_f = 18.0\text{ mm}$
> $$A_1 = (44.0\text{ mm})(18.0\text{ mm}) = 792.00\text{ mm}^2, \quad r_1 = \frac{60.0 + 16.0}{2} = 38.00\text{ mm}$$
> - Boss rectangle: radial width $w_2 = (64 - 32)/2 = 16.0\text{ mm}$, height $h_b = 42.0\text{ mm}$
> $$A_2 = (16.0\text{ mm})(42.0\text{ mm}) = 672.00\text{ mm}^2, \quad r_2 = \frac{32.0 + 16.0}{2} = 24.00\text{ mm}$$
>
> **Step 2. Apply Pappus-Guldinus theorem for revolved blank volume**
> $$A_{\text{tot}} = 792.00 + 672.00 = 1464.00\text{ mm}^2$$
> $$\bar{r} = \frac{A_1 r_1 + A_2 r_2}{A_{\text{tot}}} = \frac{(792.00)(38.00) + (672.00)(24.00)}{1464.00} = \frac{30{,}096 + 16{,}128}{1464.00} = 31.5738\text{ mm}$$
> $$V_{\text{revolve}} = 2\pi \bar{r} A_{\text{tot}} = 2\pi(31.5738\text{ mm})(1464.00\text{ mm}^2) = 290{,}433.96\text{ mm}^3$$
>
> **Step 3. Subtract 6 circular-pattern bolt holes and compute mass**
> $$V_{\text{holes}} = 6 \times \frac{\pi}{4}(10.0\text{ mm})^2(18.0\text{ mm}) = 8482.30\text{ mm}^3$$
> $$V_{\text{net}} = 290{,}433.96 - 8482.30 = 281{,}951.66\text{ mm}^3 = 281.95\text{ cm}^3$$
> $$m = \rho V_{\text{net}} = \left(7150\ \frac{\text{kg}}{\text{m}^3}\right)\left(281{,}951.66 \times 10^{-9}\text{ m}^3\right) = 2.0160\text{ kg}$$
>
> **Step 4. Compute $2^\circ$ draft runout and top boss diameter**
> $$\Delta r = h_b \tan\alpha = (42.0\text{ mm})\tan(2^\circ) = 1.4667\text{ mm}$$
> $$D_{\text{boss,top}} = D_b - 2\Delta r = 64.0\text{ mm} - 2(1.4667\text{ mm}) = 61.067\text{ mm}$$
>
> > [!success] Answer
> > (a) Net volume **$281.95\text{ cm}^3$**; finished cast-iron mass **$2.02\text{ kg}$**.
> > (b) Radial draft runout **$\Delta r = 1.47\text{ mm}$**; top boss diameter **$61.07\text{ mm}$**.

## 4. Assembly degrees of freedom and kinematic mates

A real machine is never one solid casting; it is a set of individual parts that bolt together, slide along rails, or spin inside bearings. When a 3D part is inserted into an **assembly file** (`.sldasm`, `.iam`), it enters as an unconstrained rigid body floating freely in 3D space. **Assembly mates** (constraints) remove specific translational and rotational freedoms until each component sits in its exact operating position or moves strictly along its intended mechanism path. *(Planchard Ch. 7; Tickoo Ch. 10)*

### 4.1 The 6 Degrees of Freedom and grounding the base component

> [!info] Six Degrees of Freedom (6 DOF)
> Any unconstrained rigid body in 3D Cartesian space possesses exactly **6 Degrees of Freedom (6 DOF)**: **3 translations** ($T_x, T_y, T_z$) along the orthogonal coordinate axes and **3 rotations** ($R_x, R_y, R_z$) about those axes.
>
> *(Planchard Ch. 7; Zeid Ch. 7)*

The first component inserted into a new assembly (typically the stationary **base frame**, **housing**, or **bedplate**) is automatically **Fixed (Grounded)** at the assembly origin; this removes all **6 DOF** at once and locks the assembly coordinate frame. Every subsequent component enters **Floating** with 6 DOF and is positioned relative to the fixed base or previously mated parts. To reposition a fixed part later, you right-click and set it to **Float**, then constrain its primary planes directly to the Assembly Origin planes. *(Planchard Ch. 7)*

### 4.2 Standard mates and DOF removed

Each standard geometric mate removes a specific number of degrees of freedom between two planar, cylindrical, or conical faces (assuming the mate is non-redundant with earlier mates):

| Standard Mate | Typical geometry paired | DOF removed | Remaining DOF (from 6) | Practical mechanical example |
|---|---|---|---|---|
| **Coincident** (planar faces) | Plane to Plane | **3** ($T_z, R_x, R_y$) | 3 ($T_x, T_y, R_z$) | Seating a pump flange onto a machined baseplate |
| **Concentric** | Cylinder/Cone to Cylinder/Cone | **4** ($T_x, T_y, R_x, R_y$) | 2 ($T_z, R_z$) | Aligning a rotating shaft inside a bearing bore |
| **Parallel** | Plane to Plane | **2** ($R_x, R_y$) | 4 ($T_x, T_y, T_z, R_z$) | Keeping two guide rails coplanar in orientation |
| **Perpendicular** | Plane to Plane | **1** ($R_x$ or $R_y$) | 5 | Holding a bracket gusset at $90^\circ$ to a frame wall |
| **Tangent** | Cylinder/Sphere to Plane/Cylinder | **1** | 5 | Roller follower resting on a cam lobe |
| **Distance / Angle** | Plane to Plane | **3** (Distance) / **2** (Angle) | 3 / 4 | Setting a fixed $12\text{ mm}$ air gap or $30^\circ$ louver tilt |
| **Lock** | Component to Component | **6** (relative) | 0 (relative) | Temporarily welding two parts together for motion study |

> [!tip] Quick fact
> A **Concentric** mate (4 DOF removed) followed by a planar **Coincident** mate between a shaft shoulder and housing face (1 additional DOF removed: $T_z$, since $R_x$ and $R_y$ were already locked) leaves exactly **1 DOF**: pure shaft rotation $R_z$. Checking **Lock Rotation** on the concentric mate removes that last spin DOF for fasteners and dowel pins. *(Planchard Ch. 7; Tickoo Ch. 10)*

### 4.3 Advanced and mechanical mates

Standard geometric mates position static parts and simple hinges, whereas **advanced and mechanical mates** encode real machine-element kinematics directly inside the CAD assembly:
- **Width mate:** Centers a tab or block symmetrically between two parallel faces without typing a distance equation (preserves centering even when slot width changes).
- **Limit Distance / Limit Angle mate:** Restricts sliding stroke (such as a hydraulic piston moving between $0\text{ mm}$ and $150\text{ mm}$) or hinge swing between minimum and maximum stops.
- **Gear mate:** Couples two rotating axes by their pitch diameters or tooth counts ($Z_1, Z_2$) so turning Gear 1 automatically rotates Gear 2 at $\omega_2 / \omega_1 = -Z_1 / Z_2$ (negative sign for external meshing, positive for internal gears).
- **Rack-and-Pinion mate:** Couples pinion rotation $\theta$ (in revolutions) to linear rack travel $s = \pi D_p \theta$, where $D_p$ is the pinion pitch diameter.
- **Screw mate:** Couples shaft rotation $N$ (in revolutions) to axial nut translation $s = N L$, where $L = n_{\text{starts}} \times p$ is the thread **lead** (pitch $p$ times number of starts).
- **Cam-Follower mate:** Keeps a follower face continuously tangent to a closed chain of cam-profile surfaces throughout a $360^\circ$ rotation. *(Planchard Ch. 7; Tickoo Ch. 10)*

### 4.4 Over-constrained assemblies and redundant mates

Just as an over-defined 2D sketch turns red, an **over-constrained assembly** occurs when two or more mates contradict each other or attempt to lock the same degree of freedom with incompatible geometry. The classic beginner error is applying **two Concentric mates** between a bolt plate and a housing when the hole center-to-center spacing differs by even $0.05\text{ mm}$: the first concentric mate locks $T_x, T_y, R_x, R_y$, and the second tries to shift the plate laterally while the first refuses to move. Diagnose mate failures by suppressing mates one by one (or inspecting the CAD MateXpert error list) and replacing rigid duplicates with a **Concentric + Parallel** or **Slot** mate where tolerance clearance exists. *(Planchard Ch. 7; Tickoo Ch. 10)*

![[cad3d-04-assembly-dof-and-mates.webp|480]]
*(a) Six degrees of freedom ($3T + 3R$) on an unconstrained rigid body; (b) step-by-step DOF reduction from 6 DOF down to 1 operational rotation DOF using Concentric and Coincident mates. Based on Planchard Ch. 7.*

> [!example] Worked Example 4. Assembly DOF Accounting and Gear-Screw Mate Kinematics
> A compact screw-jack subassembly contains four components: (1) a stationary **Base Housing**; (2) an **Input Pinion Shaft** with $Z_1 = 18$ teeth; (3) an **Output Gear-Screw** with $Z_2 = 54$ teeth and a double-start trapezoidal thread of pitch $p = 4.0\text{ mm}$; and (4) a non-rotating **Lifting Nut** guided by a flat slot in the housing.
> The assembly mates applied are:
> - Base Housing: **Fixed (Grounded)**.
> - Input Pinion: **Concentric** to housing bore + **Coincident** shoulder to housing face.
> - Output Gear-Screw: **Concentric** to output bore + **Coincident** thrust face to housing.
> - **Gear Mate** coupling Input Pinion ($Z_1 = 18$) to Output Gear-Screw ($Z_2 = 54$).
> - Lifting Nut: **Concentric** to output screw + **Parallel** flat face to housing guide + **Screw Mate** to output screw.
> (a) Count the net independent Degrees of Freedom of the entire assembly.
> (b) Determine the linear travel of the Lifting Nut ($\text{mm}$) when the Input Pinion turns $N_1 = 12$ complete revolutions. *(Basis: Planchard Ch. 7; Tickoo Ch. 10 kinematic mate equations.)*
>
> **Step 1. Count independent DOF per component before coupling mates**
> - Base Housing (Fixed): $6 - 6 = 0\text{ DOF}$.
> - Input Pinion: $6 - 4\text{ (Concentric)} - 1\text{ (Coincident } T_z\text{)} = 1\text{ DOF}$ ($R_{z1}$).
> - Output Gear-Screw: $6 - 4\text{ (Concentric)} - 1\text{ (Coincident } T_z\text{)} = 1\text{ DOF}$ ($R_{z2}$).
> - Lifting Nut (before Screw Mate): $6 - 4\text{ (Concentric)} - 1\text{ (Parallel anti-rotation } R_{z3}\text{)} = 1\text{ DOF}$ ($T_{z3}$).
> Total uncoupled moving DOF $= 0 + 1 + 1 + 1 = 3\text{ DOF}$.
>
> **Step 2. Subtract constraints added by mechanical coupling mates**
> - **Gear Mate** enforces $R_{z2} = -(Z_1 / Z_2) R_{z1}$: removes $1\text{ DOF}$.
> - **Screw Mate** enforces $T_{z3} = L \cdot N_2$: removes $1\text{ DOF}$.
> $$\text{DOF}_{\text{assembly}} = 3 - 1 - 1 = 1\text{ DOF}$$
> Driving the single input pinion uniquely determines the motion of the entire mechanism.
>
> **Step 3. Compute output gear revolutions $N_2$**
> $$i = \frac{Z_2}{Z_1} = \frac{54}{18} = 3.00 : 1$$
> $$N_2 = N_1 \left(\frac{Z_1}{Z_2}\right) = (12\text{ rev})\left(\frac{18}{54}\right) = 4.00\text{ rev}$$
>
> **Step 4. Compute thread lead $L$ and nut linear travel $s$**
> $$L = n_{\text{starts}} \times p = (2)(4.0\text{ mm/rev}) = 8.0\text{ mm/rev}$$
> $$s = N_2 L = (4.00\text{ rev})(8.0\text{ mm/rev}) = 32.0\text{ mm}$$
>
> > [!success] Answer
> > (a) Net assembly mobility is **1 DOF** (fully constrained kinematic mechanism).
> > (b) Lifting nut linear travel is **$32.0\text{ mm}$** (at $4.00\text{ rev}$ of the output screw).

## 5. Assembly design strategies: bottom-up, top-down and subassemblies

Choosing *where* and *how* part geometry is created determines whether a 200-part machine can be revised in ten minutes or fails under a cascade of broken references. Mechanical CAD uses two complementary assembly methodologies plus a hybrid industry workflow. *(Planchard Ch. 8; Tickoo Ch. 11)*

### 5.1 Bottom-up vs. top-down (in-context) assembly modeling

> [!info] Bottom-Up vs. Top-Down Assembly Design
> In **bottom-up modeling**, every individual part is modeled independently in its own part file, saved, and then inserted into an assembly where mates position the components.
>
> In **top-down (in-context) modeling**, parts are created or edited *directly inside the assembly* by projecting geometry or linking dimensions to other components or to a central **master layout (skeleton) sketch**.
>
> *(Planchard Ch. 8; Tickoo Ch. 11)*

| Criterion | Bottom-Up Modeling | Top-Down (In-Context) Modeling |
|---|---|---|
| **Part independence** | High; every part stands alone with zero external file links | Low; parts carry **external references** (`->`) pointing to the parent assembly or skeleton |
| **Revision propagation** | Manual; changing a bolt-circle diameter requires editing both flange and cover separately | Automatic; editing the master skeleton updates every mating part in one rebuild |
| **Risk of circular references** | Zero | High if Part A references Part B while Part B references Part A (causes infinite rebuild loops) |
| **Best application** | Standard off-the-shelf hardware (bolts, bearings, valves), vendor catalogs, stable subassemblies | Custom sheet-metal enclosures, matched gearbox housings, linkages, tight-clearance brackets |

> [!tip] Quick fact
> Industrial mechanical design almost always uses a **hybrid strategy**: a top-down **master skeleton sketch** defines major center distances, shaft axes, and envelope clearances for custom fabricated parts, while bottom-up library components supply bearings, fasteners, motors, and seals. Never reference Part A to Part B and Part B back to Part A; instead, point **both** parts strictly downward to the single master skeleton. *(Planchard Ch. 8)*

### 5.2 Subassemblies, rigid vs. flexible states and large-assembly performance

Grouping related parts into modular **subassemblies** (such as a bearing cartridge, hydraulic cylinder, or belt tensioner) mirrors real shop-floor assembly stations and slashes mate-solver overhead. By default, when a subassembly is inserted into a top-level machine assembly, the CAD solver treats it as **Rigid** (locking its internal parts into one moving unit to save CPU time). If the top-level mechanism needs that subassembly to articulate (for example, a hydraulic cylinder extending as a crane boom lifts), you switch the subassembly's property to **Flexible** so its internal mates solve live inside the top-level assembly. For very large plant or vehicle assemblies (thousands of parts), CAD systems load distant components in **Lightweight** mode (display graphics only while keeping full B-Rep feature trees out of RAM until edited). *(Tickoo Ch. 11)*

![[cad3d-05-bottom-up-vs-top-down.webp|480]]
*(a) Bottom-up assembly workflow inserting independent part files into an assembly; (b) top-down master-skeleton workflow driving mating parts downward without circular references. Based on Planchard Ch. 8 and Tickoo Ch. 11.*

## 6. Digital verification: interference, clearance, collision and mass properties

Physical prototypes are expensive to machine and slow to modify. Because every part in a 3D assembly is a watertight solid with an assigned material density, the CAD kernel can run automated geometric and physical checks before a single piece of bar stock is cut. *(Planchard Ch. 7; Zeid Ch. 7)*

### 6.1 Interference detection, clearance verification and collision detection

Three distinct spatial checks catch assembly errors at different stages of design:

1. **Interference Detection (Static):** Computes the exact Boolean intersection ($A \cap B$) between every pair of solid bodies in the assembly and highlights any overlapping volume ($V_{\text{overlap}} > 0$) in red. Engineers must distinguish **unintended collisions** (a bolt shank piercing a housing wall or a misplaced retaining collar) from **intentional interference** (press-fit bronze bushings, dowel pins, rubber O-ring squeeze, or modeled fastener threads). Most CAD tools provide a toggle to treat **coincident faces** (zero-volume surface contact) as non-interfering.
2. **Clearance Verification (Static):** Measures the minimum Euclidean distance $d_{\text{min}}$ between non-touching parts and flags any pair falling below a user-specified threshold (for example, $d_{\text{min}} < 10\text{ mm}$ for wrench swing clearance, electrical air-gap compliance, or thermal expansion allowance).
3. **Collision Detection (Dynamic):** Sweeps moving components through their kinematic range of motion (while dragging a linkage or running a motion study) and halts movement the instant two solid faces make contact and catches travel-limit clashes that static snapshots miss. *(Planchard Ch. 7; Tickoo Ch. 10)*

> [!tip] Quick fact
> **Interference Detection** checks for **volume overlap** ($V_{\text{overlap}} > 0$) at one static position; **Clearance Verification** checks whether the **gap** between non-touching parts meets a minimum threshold ($d_{\text{min}} \ge d_{\text{req}}$); **Collision Detection** checks for contact **during motion**. *(Planchard Ch. 7)*

### 6.2 Mass properties, center of gravity and inertia tensors

Assigning a physical **material** (such as AISI 1045 steel, ASTM Class 30 gray cast iron, or 6061-T6 aluminum) attaches density $\rho$ to each solid body. The CAD kernel numerically integrates the B-Rep volume to report:
- **Total volume** $V = \sum V_i$ and **total mass** $m_{\text{tot}} = \sum m_i = \sum \rho_i V_i$.
- **Composite Center of Gravity (CG)** coordinates $(\bar{x}, \bar{y}, \bar{z})$ relative to the assembly origin:

$$\bar{x} = \frac{\sum m_i x_i}{\sum m_i}, \qquad \bar{y} = \frac{\sum m_i y_i}{\sum m_i}, \qquad \bar{z} = \frac{\sum m_i z_i}{\sum m_i}$$

- **Principal Moments of Inertia** ($I_{xx}, I_{yy}, I_{zz}$) and **Products of Inertia** ($I_{xy}, I_{xz}, I_{yz}$) needed for rotor balancing, lifting-lug placement, shipping weight calculation, and dynamic simulation. Note that CAD mass properties depend directly on assigning the **correct material to every component**; leaving a steel shaft at the default generic density ($1000\text{ kg/m}^3$, water) produces a nearly 8-fold mass error. *(Planchard Ch. 3, 7; Zeid Ch. 7)*

![[cad3d-06-interference-clearance-cg.webp|480]]
*(a) Cross-section comparing verified radial clearance ($c_r = 0.030\text{ mm}$) against a flagged static interference overlap ($V_{\text{overlap}} = 549.8\text{ mm}^3$); (b) composite assembly Center of Gravity diagram for the two-material housing and shaft subassembly in Worked Example 5. Based on Planchard Ch. 7.*

> [!example] Worked Example 5. Clearance Check, Interference Overlap Volume and Composite Assembly CG
> A bearing-housing subassembly lies coaxially along the $+X$-axis with datum $x = 0$ at the left end face:
> - **Part 1 (Cast-Iron Housing, $\rho_1 = 7200\text{ kg/m}^3$):** Hollow cylinder running from $x = 0$ to $x = 80\text{ mm}$, outer diameter $D_o = 110.0\text{ mm}$, bore diameter $D_b = 50.00\text{ mm}$.
> - **Part 2 (Steel Shaft, $\rho_2 = 7850\text{ kg/m}^3$):** Solid cylinder running from $x = 0$ to $x = 180\text{ mm}$, outer diameter $d_s = 49.94\text{ mm}$.
> (a) Verify the radial clearance $c_r$ between the housing bore and the shaft.
> (b) Compute the total assembly mass $m_{\text{tot}}$ ($\text{kg}$) and the composite Center of Gravity coordinate $\bar{x}$ ($\text{mm}$).
> (c) During a design check, an engineer accidentally inserts a wrong-sized retaining collar (bore diameter $d_c = 49.50\text{ mm}$, width $w_c = 16.0\text{ mm}$) concentrically onto the $49.94\text{ mm}$ shaft. Compute the exact static **interference overlap volume** ($\text{mm}^3$) reported by the CAD Interference Detection tool. *(Basis: Planchard Ch. 7; Zeid Ch. 7 mass-property integration.)*
>
> **Step 1. Verify radial and diametral clearance**
> $$c_{\text{diam}} = D_b - d_s = 50.00\text{ mm} - 49.94\text{ mm} = 0.060\text{ mm}$$
> $$c_r = \frac{c_{\text{diam}}}{2} = \frac{0.060\text{ mm}}{2} = 0.030\text{ mm} > 0 \quad (\text{Clearance fit, zero interference})$$
>
> **Step 2. Compute volume, mass, and centroid of each part**
> - Cast-iron housing ($x_1 = 80 / 2 = 40.0\text{ mm}$):
> $$V_1 = \frac{\pi}{4}\left(D_o^2 - D_b^2\right) L_1 = \frac{\pi}{4}\left(110.0^2 - 50.00^2\right)(80.0\text{ mm}) = 603{,}185.79\text{ mm}^3$$
> $$m_1 = \rho_1 V_1 = \left(7200\ \frac{\text{kg}}{\text{m}^3}\right)\left(603{,}185.79 \times 10^{-9}\text{ m}^3\right) = 4.3429\text{ kg}$$
> - Steel shaft ($x_2 = 180 / 2 = 90.0\text{ mm}$):
> $$V_2 = \frac{\pi}{4} d_s^2 L_2 = \frac{\pi}{4}(49.94\text{ mm})^2(180.0\text{ mm}) = 352{,}581.45\text{ mm}^3$$
> $$m_2 = \rho_2 V_2 = \left(7850\ \frac{\text{kg}}{\text{m}^3}\right)\left(352{,}581.45 \times 10^{-9}\text{ m}^3\right) = 2.7678\text{ kg}$$
>
> **Step 3. Compute composite assembly mass and Center of Gravity $\bar{x}$**
> $$m_{\text{tot}} = m_1 + m_2 = 4.3429 + 2.7678 = 7.1107\text{ kg}$$
> $$\bar{x} = \frac{m_1 x_1 + m_2 x_2}{m_{\text{tot}}} = \frac{(4.3429\text{ kg})(40.0\text{ mm}) + (2.7678\text{ kg})(90.0\text{ mm})}{7.1107\text{ kg}} = \frac{173.716 + 249.102}{7.1107} = 59.46\text{ mm}$$
>
> **Step 4. Compute static interference overlap volume for the undersized collar**
> The intersecting annular ring has outer diameter $d_s = 49.94\text{ mm}$, inner diameter $d_c = 49.50\text{ mm}$, and width $w_c = 16.0\text{ mm}$:
> $$V_{\text{interf}} = \frac{\pi}{4}\left(d_s^2 - d_c^2\right) w_c = \frac{\pi}{4}\left(49.94^2 - 49.50^2\right)(16.0\text{ mm}) = 549.82\text{ mm}^3$$
>
> > [!success] Answer
> > (a) Radial clearance **$c_r = 0.030\text{ mm}$** (diametral clearance $0.060\text{ mm}$).
> > (b) Total mass **$m_{\text{tot}} = 7.11\text{ kg}$**; composite CG at **$\bar{x} = 59.46\text{ mm}$** from $x = 0$.
> > (c) Static interference overlap volume **$V_{\text{interf}} = 549.8\text{ mm}^3$**.

## 7. Exploded views, associative BOMs and 3D-to-2D drawing generation

In [[Projections, sections & working drawings]], Section 8 introduced detail drawings, sectioned assembly drawings, numbered item balloons, and the Bill of Materials (BOM). In classical 2D drafting ([[2D CAD fundamentals]]), every orthographic view, section hatch, balloon number, and BOM quantity had to be drawn and maintained manually. Out-of-sync prints were therefore a constant shop-floor hazard. Modern 3D CAD links the part file, assembly file, and drawing sheet into a single database. *(Planchard Ch. 9; Giesecke Ch. 14)*

### 7.1 Bidirectional associativity

> [!info] Bidirectional Associativity
> **Bidirectional associativity** is the live database link connecting 3D part files, 3D assembly files, and 2D drawing files so that editing a driving dimension in **any** of the three files automatically updates the geometry, mates, views, mass properties, and tables in the other two.
>
> *(Planchard Ch. 1, 9; Tickoo Ch. 12)*

When you drop a 3D part or assembly onto a drawing sheet template (configured for First-Angle or Third-Angle projection per [[Projections, sections & working drawings]]), the CAD engine projects exact **Front, Top, Right, Isometric, Auxiliary, and Section views** directly from the B-Rep solid:
- **Model Items (Driving Dimensions):** Importing original sketch/feature dimensions onto the drawing allows bidirectional editing (changing a hole diameter on the drawing updates the 3D solid).
- **Reference Dimensions (Driven):** Adding a new annotation dimension directly on the drawing sheet is **unidirectional**; it updates when the 3D model changes, but editing its text does not alter the 3D part.
- **Automatic Section Conventions:** Properly configured 3D assemblies flag standard fasteners, shafts, keys, and bearings to stay **unhatched** inside section views (matching ASME Y14.3 and ISO 128 rules from [[Projections, sections & working drawings]], Section 4.3). *(Planchard Ch. 9; Giesecke Ch. 14)*

### 7.2 Exploded views and explode lines

An **Exploded View** is a saved display configuration inside the 3D assembly file that translates components apart along their assembly axes without deleting or breaking a single mate. The engineer pulls fasteners, end caps, bearings, and housings outward in reverse assembly order, adds dashed **Explode Lines (Smart Explode Lines)** tracing the insertion path of each component, and drops the exploded isometric configuration onto an assembly drawing sheet for production technicians and maintenance manuals. Toggling the configuration back to **Collapsed** returns every component instantaneously to its mated operating position. *(Planchard Ch. 8; Tickoo Ch. 11)*

### 7.3 Associative Bills of Materials (BOMs) and auto-balloons

Instead of typing a parts list by hand, a 3D drawing generates an **Associative Bill of Materials (BOM)** directly from the assembly tree and each component's **Custom Properties** (`Part Number`, `Description`, `Material`, `Vendor`, `Mass`). Adding two more M8 cap screws in the 3D assembly increments the BOM `QTY` column automatically without touching the drawing. **Auto-Balloons** attach circular item callouts to every visible part, synchronized permanently to the BOM `ITEM NO.` column. *(Planchard Ch. 9; ASME Y14.100)*

Three standard BOM rollup structures serve different departments:
1. **Top-Level Only:** Lists individual parts and **subassemblies as single line items** (for example, `Item 2: Bearing Cartridge Subassembly, QTY 1`) while internal subassembly parts stay hidden. Used on final-assembly floor sheets.
2. **Parts Only:** Flattens all subassemblies and lists **every individual part** with summed total quantities across the whole machine. Used by Purchasing and Material Control to order raw stock and hardware.
3. **Indented BOM:** Preserves the full hierarchical tree using numbered sub-items (`2`, `2.1`, `2.2`) so both subassembly groupings and individual parts stay visible. Used by engineering checkers and ERP systems. *(Planchard Ch. 9; Tickoo Ch. 12)*

> [!tip] Quick fact
> Use **Top-Level Only** for final assembly instructions, **Parts Only** for procurement/purchasing totals, and **Indented** for hierarchical engineering review. Never type manual quantity overrides into an associative BOM cell; change the component count in the 3D assembly instead so the link stays intact. *(Planchard Ch. 9)*

### 7.4 Model-Based Definition (MBD) preview

Under **ASME Y14.41** (*Digital Product Definition Data Practices*) and **ISO 16792**, modern manufacturing increasingly embeds dimensions, tolerances, surface finish callouts, and welding symbols directly onto the 3D solid model as **Product and Manufacturing Information (PMI)** to reduce or eliminate 2D paper drawings. Full geometric dimensioning and tolerancing (GD&T) feature control frames, sheet-metal flat-pattern bending, freeform surfacing, and neutral CAD file exchange (`STEP`, `IGES`, `STL`) are developed in [[Specialized CAD & GD&T]]. *(ASME Y14.41; ISO 16792)*

![[cad3d-07-associative-drawing-and-bom.webp|480]]
*(a) Bidirectional associativity loop connecting 3D part, 3D assembly, and 2D drawing files; (b) exploded assembly view with explode trail lines, auto-balloons, and comparison of Top-Level Only, Parts Only, and Indented BOM rollup structures. Based on Planchard Ch. 8–9 and ASME Y14.100.*

## 8. Self-checks

> [!question]- 1. Why can a 3D wireframe model not be used directly for mass-property calculation or assembly interference detection?
> > [!success]- Answer
> > A wireframe stores only 3D vertices and edge curves with no bounding faces and no mathematical distinction between interior solid volume and exterior empty space. Without a closed, watertight boundary (B-Rep solid or stitched solid), volume integration ($V = \iiint dV$) and Boolean intersection ($A \cap B$) are undefined.

> [!question]- 2. A rectangular plate sketch has `Horizontal` and `Vertical` relations on all four sides plus driving dimensions $W = 120\text{ mm}$ and $H = 70\text{ mm}$, yet all four lines remain blue (under-defined). How many DOF remain, and what single relation fixes them?
> > [!success]- Answer
> > Exactly **2 DOF** remain ($T_x$ and $T_y$, rigid translation in the sketch plane). Adding one **`Coincident`** relation anchoring a corner (or a centered midpoint construction line) to the **Sketch Origin** $(0, 0)$ removes both remaining translational DOF and turns the sketch black (fully defined).

> [!question]- 3. Why should decorative fillets and chamfers be placed at the bottom of the Feature Tree, and what happens if you apply a **Shell** feature *before* an external **Fillet** instead of *after*?
> > [!success]- Answer
> > Putting fillets last prevents downstream sketches and assembly mates from referencing fillet-trimmed edges that vanish during revisions. If you **Shell before Fillet**, the interior corner stays sharp while the exterior corner rounds off, creating an uneven, thinned wall at the corner; **Fillet before Shell** maintains uniform wall thickness $t$ with concentric outer and inner radii ($R_{\text{in}} = R_{\text{out}} - t$).

> [!question]- 4. A rotating shaft is inserted into a fixed gearbox housing. After applying a **Concentric** mate to the bore and a **Coincident** mate between the shaft shoulder and housing face, how many DOF remain and which motion is permitted?
> > [!success]- Answer
> > **1 DOF** remains: pure axial rotation ($R_z$) about the shaft centerline. Concentric removes 4 DOF ($T_x, T_y, R_x, R_y$), and Coincident removes 1 additional DOF ($T_z$, since $R_x$ and $R_y$ are already locked).

> [!question]- 5. Two custom mating parts (a gearbox housing and its top cover) must share an identical 8-bolt circle pattern that may resize later. Should you reference the cover to the housing and the housing back to the cover, or use a master skeleton sketch? Why?
> > [!success]- Answer
> > Use a **master skeleton (layout) sketch** in the top-level assembly and drive **both** the housing and cover downward from that single skeleton. Pointing the housing to the cover and the cover back to the housing creates a **circular external reference** that triggers infinite rebuild loops and unstable regeneration errors.

> [!question]- 6. During a static Interference Detection check on a pump assembly, the CAD software flags red overlap between a steel dowel pin and its press-fit hole, as well as between a mounting bolt shank and a flange rib. How should an engineer evaluate these two flags?
> > [!success]- Answer
> > Not every CAD interference flag is a design defect. The press-fit dowel pin represents **intentional interference** (required by the interference fit specification), whereas the bolt shank cutting through a flange rib is a **real geometric collision** that must be corrected by relocating the rib or bolt hole.

> [!question]- 7. A plant purchasing team needs a single flattened list showing the total combined count of M10 hex bolts used across all four subassemblies of a conveyor system. Which associative BOM type should be inserted on the drawing?
> > [!success]- Answer
> > **Parts Only** BOM. It flattens every subassembly hierarchy and aggregates identical part numbers into one combined quantity per line item, whereas **Top-Level Only** hides subassembly contents and **Indented** splits quantities under each parent subassembly.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Euler-Poincare Solid Topology and CSG Volume/Mass
- **Spot it:** Prompts asking for `Euler-Poincare`, `B-Rep validity`, `genus`, `inner loops`, `CSG Boolean`, or net mass of a machined block with through-holes and blind pockets.
- **3-Minute Steps:**
  1. Start from the base polyhedron ($V_0 = 8$, $E_0 = 12$, $F_0 = 6$, $S = 1$, $G = 0$, $R = 0$).
  2. For each rectangular **through-hole**, add $\Delta V = 8$, $\Delta E = 12$, $\Delta F = 4$, $\Delta R = 2$, $\Delta G = 1$. For each rectangular **blind pocket**, add $\Delta V = 8$, $\Delta E = 12$, $\Delta F = 5$, $\Delta R = 1$, $\Delta G = 0$.
  3. Verify $V - E + F - R = 2(S - G)$.
  4. Compute net CSG volume $V_{\text{net}} = V_{\text{base}} - \sum V_{\text{cuts}}$ in $\text{mm}^3$, multiply by $10^{-9}$ to convert to $\text{m}^3$, and multiply by $\rho$ ($\text{kg/m}^3$) for mass in $\text{kg}$.
- **Traps & conventions:** Blind pockets do **not** increase genus $G$; through-holes increase $G$ by $1$ and $R$ by $2$. Watch $\text{mm}^3 \to \text{m}^3$ ($10^{-9}$, not $10^{-6}$).
- **Sanity check:** A fist-sized steel block ($\approx 300\text{ cm}^3$) weighs around $2.3\text{ to }2.6\text{ kg}$ ($\rho \approx 7.85\text{ g/cm}^3$).

### Pattern 2: Sketch DOF Accounting and Revolved / Draft Geometry
- **Spot it:** Prompts counting `sketch DOF`, checking `under-defined vs. fully defined`, computing revolved part volume (`Pappus-Guldinus`), or finding `draft angle` diameter taper.
- **3-Minute Steps:**
  1. Sum initial 2D DOF: $2/\text{point}$, $4/\text{line}$, $3/\text{circle}$, $5/\text{arc}$.
  2. Subtract constraints: `Coincident` ($-2$), `Horizontal/Vertical/Parallel/Perpendicular/Tangent/Equal` ($-1$), each driving dimension or equation ($-1$). Confirm origin anchor is included.
  3. For revolved hubs, compute $V = 2\pi \bar{r} A$ or sum hollow cylinders $\sum \frac{\pi}{4}(D_o^2 - D_i^2) h$.
  4. For a draft angle $\alpha$ over vertical height $h$, compute radial runout $\Delta r = h\tan\alpha$ and total diameter change $2\Delta r$.
- **Traps & conventions:** Forgetting to multiply radial draft runout $\Delta r$ by $2$ when finding the drafted **diameter** ($D_{\text{top}} = D_{\text{base}} - 2h\tan\alpha$).
- **Sanity check:** A $2^\circ$ draft over $40\text{ to }50\text{ mm}$ height tapers each side by roughly $1.5\text{ mm}$ ($\approx 3\text{ mm}$ on diameter).

### Pattern 3: Assembly DOF and Mechanical Mate Kinematics
- **Spot it:** Prompts asking for remaining `assembly DOF`, `Fixed vs. Floating`, `Concentric + Coincident`, `Gear mate`, `Rack-and-Pinion`, or `Screw mate` travel.
- **3-Minute Steps:**
  1. Assign $0\text{ DOF}$ to the fixed base and $6\text{ DOF}$ to each floating part.
  2. Subtract non-redundant standard mate DOFs (`Concentric` $= -4$, `Coincident` plane $= -3$ on free part or $-1$ axial on concentric shaft, `Parallel` $= -2$).
  3. Subtract $1\text{ DOF}$ for each kinematic coupling (`Gear`, `Rack-and-Pinion`, `Screw` mate).
  4. Compute gear speed/turns $N_2 = N_1(Z_1 / Z_2)$ and screw travel $s = N_2 (n_{\text{starts}} \cdot p)$.
- **Traps & conventions:** Confusing **pitch** $p$ with **lead** $L = n_{\text{starts}} p$ on multi-start threads, or double-subtracting $R_x, R_y$ when a planar Coincident mate follows a Concentric mate.
- **Sanity check:** A speed-reducing gear train ($Z_2 > Z_1$) always produces fewer output turns ($N_2 < N_1$).

### Pattern 4: Clearance, Static Interference Volume and Composite Assembly CG
- **Spot it:** Prompts testing `radial clearance`, `interference overlap volume`, or `assembly Center of Gravity (CG)` for multi-material assemblies.
- **3-Minute Steps:**
  1. Radial clearance: $c_r = (D_{\text{bore}} - d_{\text{shaft}})/2$ (positive means clearance; negative means interference).
  2. Annular interference overlap volume: $V_{\text{interf}} = \frac{\pi}{4}(d_{\text{outer,overlap}}^2 - d_{\text{inner,overlap}}^2) w_{\text{overlap}}$.
  3. Compute each part mass $m_i = \rho_i V_i$ and centroid $x_i$, then take the mass-weighted average $\bar{x} = (\sum m_i x_i) / (\sum m_i)$.
- **Traps & conventions:** Averaging geometric volumes instead of **masses** when parts have different densities ($\rho_{\text{cast iron}} \neq \rho_{\text{steel}}$).
- **Sanity check:** The composite CG $\bar{x}$ must always lie strictly between the individual part centroids $x_1$ and $x_2$, pulled closer to the heavier component.

## Appendix A. Formula Sheet

| Quantity | Formula | Symbols and Units |
|---|---|---|
| **Euler-Poincare validity** | $V - E + F - R = 2(S - G)$ | $V$ vertices, $E$ edges, $F$ faces, $R$ inner loops, $S$ shells, $G$ genus (through-holes) |
| **Simple polyhedron (Euler)** | $V - E + F = 2$ | Valid when $S = 1$, $G = 0$, $R = 0$ |
| **CSG net volume** | $V_{\text{net}} = V_{\text{base}} + \sum V_{\text{add}} - \sum V_{\text{cut}}$ | $\text{mm}^3$ or $\text{m}^3$ ($1\text{ m}^3 = 10^9\text{ mm}^3$) |
| **Part mass** | $m = \rho V$ | $\rho$ density ($\text{kg/m}^3$), $V$ volume ($\text{m}^3$), $m$ mass ($\text{kg}$) |
| **Pappus-Guldinus revolve volume** | $V = 2\pi \bar{r} A$ | $\bar{r}$ centroid distance from revolution axis ($\text{mm}$), $A$ half-profile area ($\text{mm}^2$) |
| **Draft radial runout** | $\Delta r = h \tan\alpha$ | $h$ wall height ($\text{mm}$), $\alpha$ draft angle ($\text{deg}$); diameter change $= 2\Delta r$ |
| **Gear mate turn ratio** | $N_2 = N_1 \left(\dfrac{Z_1}{Z_2}\right)$ | $N_1, N_2$ revolutions, $Z_1, Z_2$ tooth counts |
| **Rack-and-pinion travel** | $s = \pi D_p N$ | $D_p$ pinion pitch diameter ($\text{mm}$), $N$ pinion revolutions |
| **Screw mate linear travel** | $s = N L = N (n_{\text{starts}} p)$ | $L$ lead ($\text{mm/rev}$), $p$ pitch ($\text{mm}$), $n_{\text{starts}}$ number of thread starts |
| **Radial clearance** | $c_r = \dfrac{D_{\text{bore}} - d_{\text{shaft}}}{2}$ | $c_r > 0$ clearance; $c_r < 0$ interference ($\text{mm}$) |
| **Annular overlap volume** | $V_{\text{interf}} = \dfrac{\pi}{4}\left(d_{\text{shaft}}^2 - d_{\text{bore}}^2\right) w$ | $d_{\text{shaft}} > d_{\text{bore}}$, axial overlap width $w$ ($\text{mm}$) |
| **Composite assembly CG** | $\bar{x} = \dfrac{\sum m_i x_i}{\sum m_i}$ | $m_i$ component mass ($\text{kg}$), $x_i$ component centroid ($\text{mm}$) |

## Appendix B. Board Traps

1. **Wireframe mass properties:** A wireframe model has no enclosed surface or volume; it cannot compute mass, center of gravity, or interference overlap.
2. **Non-commutativity of CSG Difference:** $A \cup B = B \cup A$ and $A \cap B = B \cap A$, yet $A - B \neq B - A$; reversing the order of a Boolean cut produces completely different geometry.
3. **Blind pocket vs. through-hole genus:** A blind pocket adds $1$ inner loop ($R$) and $0$ genus ($G$); a through-hole adds $2$ inner loops ($R$) and $1$ genus ($G$).
4. **Unanchored "fully dimensioned" sketches:** Dimensioning width and height of a rectangle leaves **2 translational DOF** until a corner or midpoint is constrained to the **Sketch Origin** $(0, 0)$.
5. **Revolve profile crossing the centerline:** A 2D revolve sketch must lie strictly on one side of its axis of revolution; crossing the axis creates invalid self-intersecting geometry.
6. **Shell before Fillet:** Applying Shell before external fillets leaves a sharp inner corner and thins the wall; apply **Fillet before Shell** whenever uniform wall thickness is required.
7. **Draft angle diameter factor:** Draft runout $\Delta r = h\tan\alpha$ applies to each side of a cylindrical boss, so the total diameter changes by **$2h\tan\alpha$**, not $h\tan\alpha$.
8. **Double-counting Concentric + Coincident DOF:** On a free shaft (6 DOF), Concentric removes 4 DOF ($T_x, T_y, R_x, R_y$); a subsequent planar Coincident mate removes only **1** additional DOF ($T_z$), not 3, because $R_x$ and $R_y$ are already locked.
9. **Two Concentric mates on misaligned holes:** Applying two concentric mates between rigid plates with slight hole-spacing mismatch over-constrains the assembly and triggers mate errors.
10. **Circular external references in top-down assemblies:** Referencing Part A to Part B and Part B back to Part A causes unstable rebuild loops; route both parts downward to one **master skeleton sketch**.
11. **Multi-material CG by volume instead of mass:** When parts use different materials (cast iron vs. steel or aluminum), composite CG must weight centroids by **mass** $m_i = \rho_i V_i$, never by volume alone.
12. **Manual BOM quantity overrides:** Typing a quantity manually into an associative drawing BOM breaks its link to the 3D assembly; always update part counts in the 3D assembly file.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapters / Clauses | Pack Sections |
|---|---|---|
| Zeid, *Mastering CAD/CAM* (2nd ed.); Giesecke Ch. 3 | Ch. 6 (Wireframe, surface, CSG, B-Rep, Euler-Poincare) | Section 1, Worked Example 1 |
| Planchard, *Engineering Design with SolidWorks 2023*; Tickoo Ch. 2 | Ch. 1–2 (Parametric relations, sketch DOF, design intent, equations) | Section 2, Worked Example 2 |
| Planchard Ch. 3–6; Tickoo Ch. 3–8 | Feature Tree, parent-child history, Extrude/Revolve/Sweep/Loft, Shell/Draft/Fillet, configurations | Section 3, Worked Example 3 |
| Planchard Ch. 7; Tickoo Ch. 10; Zeid Ch. 7 | 6 DOF, Fixed/Float, standard & mechanical mates, over-constrained errors | Section 4, Worked Example 4 |
| Planchard Ch. 8; Tickoo Ch. 11 | Bottom-up, top-down master skeleton, hybrid workflow, rigid vs. flexible subassemblies | Section 5 |
| Planchard Ch. 7; Tickoo Ch. 10; Zeid Ch. 7 | Interference detection, clearance verification, collision detection, composite mass/CG | Section 6, Worked Example 5 |
| Planchard Ch. 8–9; Tickoo Ch. 12; Giesecke Ch. 14; ASME Y14.41, Y14.100; ISO 16792 | Bidirectional associativity, exploded views, BOM rollup types, auto-balloons, MBD | Section 7 |

### Figure Specifications (`Images/`)

All seven figures are generated as `.webp` files in `Images/` ready to place into `Machine Design, Materials and Shop Practice (MDSP)/Computer-Aided Drafting/Images/`:

| Filename | Section | Content & Drawing Specification |
|---|---|---|
| `cad3d-01-wireframe-csg-brep.webp` | Section 1.3 | (a) Wireframe edge ambiguity vs. watertight B-Rep topology (vertices, edges, faces, inner loops); (b) CSG Boolean difference tree for Worked Example 1 |
| `cad3d-02-sketch-dof-and-design-intent.webp` | Section 2.3 | (a) Under-defined, fully defined, and over-defined sketch solver states; (b) design-intent test comparing fixed offset vs. equation $x_c = W/2$ when plate width grows from $100\text{ mm}$ to $140\text{ mm}$ |
| `cad3d-03-feature-tree-and-3d-operations.webp` | Section 3.3 | (a) Four primary sketch-based 3D operations (Extrude, Revolve, Sweep, Loft); (b) Feature Tree parent-child regeneration order and Rollback Bar placement |
| `cad3d-04-assembly-dof-and-mates.webp` | Section 4.4 | (a) Six degrees of freedom ($3T + 3R$) triad on a free rigid body; (b) step-by-step mate progression reducing a shaft from 6 DOF down to 1 operational rotation DOF |
| `cad3d-05-bottom-up-vs-top-down.webp` | Section 5.2 | (a) Bottom-up assembly workflow from independent part files; (b) top-down master-skeleton architecture driving mating parts downward without circular references |
| `cad3d-06-interference-clearance-cg.webp` | Section 6.2 | (a) Cross-section comparing radial clearance ($c_r = 0.030\text{ mm}$) vs. flagged static interference overlap ($549.8\text{ mm}^3$); (b) composite assembly CG diagram for Worked Example 5 |
| `cad3d-07-associative-drawing-and-bom.webp` | Section 7.4 | (a) Bidirectional associativity loop connecting 3D part, assembly, and 2D drawing files; (b) exploded view with explode lines, auto-balloons, and Top-Level, Parts-Only, and Indented BOM structures |
