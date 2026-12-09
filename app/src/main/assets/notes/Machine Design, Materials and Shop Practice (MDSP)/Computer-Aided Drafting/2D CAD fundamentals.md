---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Computer-Aided Drafting
topic: "2D CAD fundamentals"
subtopic:
  - Coordinate systems, draw & modify commands
  - Layers, annotation, blocks & plotting
  - Coordinate systems, draw & modify commands - concepts & definitions
  - Coordinate systems, draw & modify commands - calculations & applications
  - Layers, annotation, blocks & plotting - concepts & definitions
  - Layers, annotation, blocks & plotting - calculations & applications
concepts:
  - World Coordinate System (WCS) and User Coordinate System (UCS)
  - absolute, relative Cartesian, and relative polar coordinates
  - object snaps (OSNAP), ortho, polar tracking, and grid/snap
  - 2D draw primitives (line, polyline, arc, circle, ellipse, spline, polygon)
  - 2D modify commands (move, copy, rotate, scale, mirror, trim, extend, fillet, chamfer, offset, array, stretch)
  - layer management (color, linetype, lineweight, ByLayer, freeze, lock)
  - hatching, text styles, dimension styles (DIMSTYLE), multileaders, and tables
  - blocks, dynamic blocks, block attributes, and external references (XREFs)
  - Model Space vs Paper Space (layouts), viewports, and viewport scale
  - annotative scaling and CTB vs STB plot style tables
sources:
  - "Bethune, Engineering Graphics with AutoCAD 2023, Ch. 1-8"
  - "Omura & Benton, Mastering AutoCAD 2021 and AutoCAD LT 2021, Ch. 1-16"
  - "Giesecke et al., Technical Drawing with Engineering Graphics, 15th ed., Ch. 2, 4, 5"
  - "ASME Y14.1, Y14.2, Y14.5, Y14.100; ISO 128, ISO 5455, ISO 5457, ISO 13567"
status: unread
board-subject: MD
tags:
  - computer-aided-drafting
  - 2d-cad
  - reading-pack
semester: 2nd Year - 1st Semester
needs:
  - "[[Engineering drawing & standards]]"
---
# 2D CAD fundamentals

> [!abstract] Overview
> - **Section 1** establishes the digital drafting plane: the World Coordinate System (WCS), User Coordinate System (UCS), coordinate entry formats, and running object snaps (Worked Example 1).
> - **Section 2** covers core 2D geometric primitives (`LINE`, `PLINE`, `POLYGON`, `CIRCLE`, `ARC`, `ELLIPSE`, `SPLINE`) and explains why closed polylines and circumscribed polygons matter in mechanical drawings (Worked Example 2).
> - **Section 3** examines 2D modify operations: rigid transformations, window vs. crossing selection, trimming, corner transitions (`FILLET`, `CHAMFER`), and rectangular, polar, and path arrays (Worked Example 3).
> - **Section 4** translates the Alphabet of Lines from [[Engineering drawing & standards]] into CAD layer architecture, `ByLayer` discipline, layer visibility states, and linetype scaling (`LTSCALE`).
> - **Section 5** details section hatching (`ANSI31` through `ANSI37`), text styles, `DIMSTYLE` geometry, multileaders, and BOM tables.
> - **Section 6** covers reusable content: static and dynamic blocks, Layer `0` inheritance, block attributes, and external references (XREFs) using Attach vs. Overlay.
> - **Section 7** explains the separation of Model Space ($1:1$ true geometry) from Paper Space (layouts and locked viewports), annotative scaling, and CTB vs. STB plot styles (Worked Example 4).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** James D. Bethune, *Engineering Graphics with AutoCAD 2023* (Chapters 1 to 8), cited as *(Bethune Ch. n)*; George Omura and Brian C. Benton, *Mastering AutoCAD 2021 and AutoCAD LT 2021* (Chapters 1 to 16), cited as *(Omura Ch. n)*; Giesecke et al., *Technical Drawing with Engineering Graphics* (15th ed., Chapters 2, 4, and 5), cited as *(Giesecke Ch. n)*; and international drafting standards cited by number (ASME Y14.1, Y14.2, Y14.5, Y14.100; ISO 128, ISO 5455, ISO 5457, ISO 13567).

**How to read this pack.** Sections 1 through 3 build geometric precision and command mechanics with three coordinate and geometry calculations. Sections 4 through 6 establish CAD drafting standards for layers, annotation, and reusable assemblies. Section 7 ties the entire workflow to plotted sheets and scale arithmetic.

**Assumed background.** ISO 216 and ANSI sheet sizes, drawing scales, the Alphabet of Lines, tangent constructions, and tolerance basics from [[Engineering drawing & standards]]. Multiview projection theory and sections continue in [[Projections, sections & working drawings]]; 3D feature-based solid modeling and assemblies continue in [[3D parametric & assembly modeling]].

## 1. Coordinate systems and precision input

On a physical drafting table, accuracy is limited by pencil lead width ($\approx 0.3\text{ mm}$), eye alignment on a scale ruler, and paper stretch from humidity. A 2D Computer-Aided Drafting (CAD) program replaces that paper sheet with an unbounded mathematical Euclidean plane stored in double-precision floating-point coordinates (roughly 15 to 17 significant decimal digits). Every line endpoint, circle center, and arc radius exists as exact numerical data in real-world units ($1:1$ full size), so a $1200\text{ mm}$ pump baseplate and a $2\text{ mm}$ keyway sit in the same database without rounding loss, and CNC machines or 3D modelers can read that geometry directly. *(Bethune Ch. 1; Giesecke Ch. 2)*

> [!tip] Quick fact
> **Golden rule of 2D CAD:** Always draw Model Space geometry at **exact $1:1$ full scale** in real-world units ($\text{mm}$ or $\text{in.}$). Scaling to fit paper happens later inside Paper Space viewports, never by shrinking the part geometry.

### 1.1 World Coordinate System and User Coordinate System

Every CAD file contains one permanent, immovable Cartesian reference frame called the **World Coordinate System (WCS)**, whose origin sits at $(0, 0, 0)$. In the default top-down 2D plan view, the $+X$ axis points right (East), the $+Y$ axis points up (North), and the $+Z$ axis points straight out of the screen toward the observer following the right-hand rule. All downstream tools (CAM toolpath generators, structural XREF alignments, and coordinate-measuring inspection programs) reference the WCS. *(Omura Ch. 2; Bethune Ch. 1)*

> [!info] World Coordinate System (WCS)
> The **World Coordinate System (WCS)** is the fixed, permanent 3D Cartesian coordinate frame embedded in a CAD file, with origin $(0,0,0)$ and orthogonal axes $+X$ right, $+Y$ up, and $+Z$ out of the drawing plane.
>
> All absolute database coordinates and external file insertions align to the WCS unless explicitly transformed.
>
> *(Omura Ch. 2; Bethune Ch. 1)*

> [!info] User Coordinate System (UCS)
> A **User Coordinate System (UCS)** is a temporary, movable local coordinate frame created by translating the origin or rotating the $X$ and $Y$ axes to align with an inclined machine face, an angled bracket edge, or a local datum hole.
>
> Rotating the UCS lets the drafter use horizontal/vertical Ortho mode and simple relative distances on slanted geometry without trigonometric conversion at every point, while the WCS stays untouched underneath.
>
> *(Omura Ch. 2; Bethune Ch. 2)*

### 1.2 Coordinate entry formats

When a draw or modify command prompts for a point, a drafter specifies exact locations through four input modes rather than eyeballing the cursor on screen. In standard AutoCAD-family conventions, angles are measured **counterclockwise (CCW) from the $+X$ axis ($0^\circ$ = East, $90^\circ$ = North, $180^\circ$ = West, $270^\circ$ = South)**, and negative angles measure clockwise. *(Bethune Ch. 2; Omura Ch. 2)*

| Input Mode | Syntax (Command Line) | Reference Origin | Geometric Meaning | Typical Mechanical Use |
|---|---|---|---|---|
| **Absolute Cartesian** | `X,Y` (e.g., `20,15`) | Current UCS/WCS origin $(0,0)$ | Exact position $(X, Y)$ from origin | Anchoring the first datum corner or origin hole |
| **Relative Cartesian** | `@dX,dY` (e.g., `@110,0`) | Previous point $(X_0, Y_0)$ | Displaces to $(X_0 + \Delta X,\, Y_0 + \Delta Y)$ | Stepping along orthogonal plate edges and slots |
| **Relative Polar** | `@L<theta` (e.g., `@50<150`) | Previous point $(X_0, Y_0)$ | Moves distance $L$ at angle $\theta$ from $+X$: $\Delta X = L\cos\theta$, $\Delta Y = L\sin\theta$ | Angled webs, inclined links, chamfered legs |
| **Direct Distance Entry (DDE)** | Point cursor + type `L` + Enter | Previous point along cursor ray | Moves distance $L$ along active Ortho or Polar Tracking angle | Fastest method for orthogonal profiles with Ortho (`F8`) on |

*(Bethune Ch. 2; Omura Ch. 2)*

> [!note] Dynamic Input (`DYNMODE`) vs. Command Line
> With Dynamic Input turned on (modern AutoCAD default), typing `110,0` in the on-screen tooltip defaults to **relative** coordinates (`@110,0`). To force an absolute coordinate while Dynamic Input is active, prefix the entry with `#` (e.g., `#20,15`). In classical command-line syntax and written drafting problems, `@` always marks relative coordinates and bare `X,Y` marks absolute coordinates. *(Omura Ch. 2)*

![[cad2d-01-coordinates-and-osnap.webp|480]]
*(a) WCS origin, rotated local UCS on edge $P_3 P_4$, and mixed coordinate path from Worked Example 1; (b) standard running Object Snap (OSNAP) markers on a machined plate. Based on Bethune Ch. 2 and Omura Ch. 3.*

> [!example] Worked Example 1. Tracing a Machined Bracket Profile by Mixed Coordinate Entry
> A drafter begins a closed 2D profile of a steel mounting bracket at absolute point $P_1 = (20, 15)\text{ mm}$ and enters the following sequential commands in millimeters:
> 1. `@110,0` to $P_2$
> 2. `@60<90` to $P_3$
> 3. `@50<150` to $P_4$
> 4. `@-40,0` to $P_5$
> 5. `C` (Close back to $P_1$)
>
> Determine (a) the exact absolute $(X, Y)$ coordinates of $P_2$ through $P_5$, (b) the relative Cartesian and relative polar closing vector from $P_5$ to $P_1$, and (c) the total perimeter and enclosed area of the bracket profile. *(Adapted from Bethune Ch. 2 coordinate-entry exercises)*
>
> **Basis:** Standard WCS with $+X$ right, $+Y$ up, CCW angles from $+X$. All dimensions in $\text{mm}$.
>
> **Step 1. Compute absolute coordinates of $P_2$ through $P_5$**
>
> $$P_2 = (20 + 110,\; 15 + 0) = (130.00,\; 15.00)\text{ mm}$$
>
> $$P_3 = \left(130.00 + 60\cos 90^\circ,\; 15.00 + 60\sin 90^\circ\right) = (130.00,\; 75.00)\text{ mm}$$
>
> $$P_4 = \left(130.00 + 50\cos 150^\circ,\; 75.00 + 50\sin 150^\circ\right)$$
>
> $$P_4 = \left(130.00 + 50(-0.866025),\; 75.00 + 50(0.5000)\right) = (86.70,\; 100.00)\text{ mm}$$
>
> $$P_5 = (86.6987 - 40.00,\; 100.00 + 0) = (46.70,\; 100.00)\text{ mm}$$
>
> **Step 2. Compute closing vector from $P_5$ to $P_1$**
>
> $$\Delta X = X_1 - X_5 = 20.0000\text{ mm} - 46.6987\text{ mm} = -26.6987\text{ mm}$$
>
> $$\Delta Y = Y_1 - Y_5 = 15.0000\text{ mm} - 100.0000\text{ mm} = -85.0000\text{ mm}$$
>
> $$L_{51} = \sqrt{(-26.6987)^2 + (-85.0000)^2} = \sqrt{712.82 + 7225.00} = 89.09\text{ mm}$$
>
> Since both $\Delta X < 0$ and $\Delta Y < 0$, the vector lies in Quadrant III ($180^\circ < \theta < 270^\circ$):
>
> $$\theta_{51} = 180^\circ + \arctan\left(\frac{85.0000}{26.6987}\right) = 180^\circ + 72.56^\circ = 252.56^\circ$$
>
> **Step 3. Compute total perimeter and area (Shoelace formula)**
>
> $$P_{\text{total}} = 110.00 + 60.00 + 50.00 + 40.00 + 89.0945 = 349.09\text{ mm}$$
>
> $$A = \frac{1}{2}\left|\sum_{i=1}^{5}(X_i Y_{i+1} - X_{i+1} Y_i)\right| = 7674.04\text{ mm}^2$$
>
> > [!success] Answer
> > (a) $P_2 = (130.00, 15.00)\text{ mm}$, $P_3 = (130.00, 75.00)\text{ mm}$, $P_4 = (86.70, 100.00)\text{ mm}$, $P_5 = (46.70, 100.00)\text{ mm}$.
> > (b) Closing vector: `@-26.70,-85.00` (relative Cartesian) or `@89.09<252.56` (relative polar).
> > (c) Perimeter $= 349.09\text{ mm}$; enclosed area $= 7674.04\text{ mm}^2$.

### 1.3 Precision drawing aids

Typing every vertex by hand is slow once initial reference lines exist. CAD systems provide geometric lock tools that force the cursor onto exact mathematical features of existing entities. *(Omura Ch. 3; Bethune Ch. 2)*

> [!info] Object Snap (OSNAP)
> **Object Snap (OSNAP)** locks the cursor onto an exact mathematical point on an existing object, such as an endpoint, midpoint, circle center, quadrant ($0^\circ, 90^\circ, 180^\circ, 270^\circ$), intersection, tangent point, or perpendicular foot.
>
> Because OSNAP computes exact analytical intersections rather than screen pixel coordinates, two snapped edges meet with zero gap ($0.000000\text{ mm}$), which is required for closed hatch boundaries, area queries, and CNC toolpaths.
>
> *(Omura Ch. 3; Bethune Ch. 2)*

The core precision aids work together during drafting:
1. **Running OSNAP (`F3`) vs. Single-Point Override (`Shift + Right-Click`):** Keep a lean running set active (Endpoint, Midpoint, Center, Intersection, Extension) and invoke Tangent, Quadrant, or Perpendicular as single-point overrides when needed. Turning on **Nearest** as a running snap is a classic drafting error because it pulls lines onto arbitrary points near a vertex instead of the exact endpoint. Those microscopic gaps break hatching and 3D extrusion.
2. **Ortho Mode (`F8`):** Restricts cursor movement strictly to $0^\circ, 90^\circ, 180^\circ,$ and $270^\circ$ along the active UCS axes.
3. **Polar Tracking (`F10`):** Displays temporary alignment dashed paths at user-selected incremental angles (commonly $15^\circ, 30^\circ, 45^\circ$, mirroring the combined drafting triangles from [[Engineering drawing & standards]]). Polar Tracking and Ortho are mutually exclusive; turning one on turns the other off.
4. **Object Snap Tracking (`OTRACK`, `F11`):** Projects temporary construction rays horizontally or vertically from hovered OSNAP points so you can locate the center of a rectangle or align a top view directly above a front view without drawing and erasing construction lines.
5. **Grid (`F7`) and Snap (`F9`):** Display a visual dot/line matrix and force cursor steps onto fixed increments (e.g., $5\text{ mm}$). Grid/Snap is useful for schematic diagrams (P&IDs, electrical circuits) but should stay off during precision mechanical part drafting so it does not fight OSNAP. *(Omura Ch. 3; Bethune Ch. 2)*

> [!tip] Quick fact
> Never leave **Nearest** active in running OSNAP on mechanical drawings. It overrides nearby Endpoint or Intersection snaps and introduces sub-millimeter gaps that prevent closed polylines from hatching or extruding.

## 2. Core 2D draw commands and geometric primitives

A raster image (PNG, JPEG) stores a grid of colored pixels that blurs when zoomed and holds no geometric meaning. A 2D CAD drawing is **vector geometry**: each object is stored as a compact mathematical primitive (endpoints, center and radius, polynomial control vertices). Choosing the right primitive controls how cleanly the drawing edits later and whether downstream 3D CAD or CAM software can use the profile without redrawing. *(Giesecke Ch. 2; Bethune Ch. 3)*

### 2.1 Lines, polylines and polygons

A **`LINE`** command creates a chain of straight segments, but every segment is an independent database entity with its own start and end points. Selecting one side of a rectangle drawn with `LINE` picks only that single edge. A **`PLINE` (2D Polyline)** joins any sequence of straight segments and circular arcs into **one continuous entity** that can carry uniform or tapered width, report exact enclosed area and perimeter in one click (`PROPERTIES` or `LIST`), offset all sides simultaneously, and serve directly as a closed CNC laser/waterjet profile or a 3D extrusion sketch in [[3D parametric & assembly modeling]]. Existing touching lines and arcs can be merged into a single polyline using `JOIN` or `PEDIT`, and a polyline can be broken back into separate lines with `EXPLODE`. *(Omura Ch. 2, 18; Bethune Ch. 3)*

> [!info] Polyline (`PLINE`)
> A **polyline** is a single connected 2D vector entity composed of straight line segments, circular arc segments, or both, stored as one object with continuous vertices and optional segment width.
>
> Closed polylines define watertight boundaries for area calculations, hatch fills, offset operations, CNC cutting paths, and 3D solid extrusion.
>
> *(Bethune Ch. 3; Omura Ch. 18)*

The **`RECTANG`** command is a shortcut that creates a closed four-vertex `PLINE` directly from opposite corner coordinates or dimensions (with optional built-in chamfer or fillet radii). The **`POLYGON`** command constructs a closed regular $n$-sided polyline ($3 \le n \le 1024$) using one of three geometric definitions:
- **Inscribed in circle (`I`):** The polygon vertices touch a reference circle of radius $R$. For a regular hexagon ($n = 6$), $2R = D$ is the **distance across corners** (the circumdiameter).
- **Circumscribed about circle (`C`):** The midpoints of the polygon flats are tangent to a reference circle of radius $r$ (the apothem). For a regular hexagon, $2r = F$ is the **distance across flats** (wrench size).
- **Edge (`E`):** Defines the polygon directly by the length and orientation of one side $s$. *(Bethune Ch. 3; Giesecke Ch. 4)*

Linking directly to the regular-hexagon geometry derived in [[Engineering drawing & standards]], the radius ratio between inscribed ($R$) and circumscribed ($r$) options for any regular $n$-gon is:

$$r = R\cos\left(\frac{180^\circ}{n}\right), \qquad s = 2R\sin\left(\frac{180^\circ}{n}\right) = 2r\tan\left(\frac{180^\circ}{n}\right)$$

For a regular hexagon ($n = 6$), $\cos 30^\circ = \sqrt{3}/2 \approx 0.8660$, so $F = 2r = \frac{\sqrt{3}}{2}D$ and $s = R = D/2$. *(Giesecke Ch. 4; Bethune Ch. 3)*

> [!tip] Quick fact
> Standard hexagonal bolt heads and nuts are specified by **distance across flats ($F$)** so a wrench fits. Draw them in CAD using **`POLYGON` -> Circumscribed about circle (`C`)** with radius $r = F/2$.

### 2.2 Circles, arcs, ellipses and splines

Mechanical parts are dominated by cylindrical bores, fillets, keyway ends, and cam contours. CAD replaces compass swing constructions from [[Engineering drawing & standards]] with exact analytical options. *(Bethune Ch. 3; Giesecke Ch. 4)*

| Primitive | Key Creation Options | Underlying Geometry / Drafting Rule |
|---|---|---|
| **`CIRCLE`** | Center-Radius (default), Center-Diameter (`D`), 2-Point (`2P`), 3-Point (`3P`), **Tan-Tan-Radius (`TTR`)**, Tan-Tan-Tan (`TTT`) | `TTR` solves the exact tangent circle to two existing lines or circles without manual offset arcs; `2P` defines a circle by opposite diameter endpoints |
| **`ARC`** | 3-Point, Start-Center-End, Start-End-Angle, Start-End-Radius, Continue | Drawn **counterclockwise** by default from Start to End; in Start-End-Radius mode, a positive radius draws the minor arc ($< 180^\circ$) and a negative radius draws the major arc ($> 180^\circ$) |
| **`ELLIPSE`** | Axis-End (major axis endpoints + half-minor axis), Center, Elliptical Arc, **`ISOCIRCLE`** | `ISOCIRCLE` (available when Isometric Snap is active) draws true isometric circles on left, top, and right isoplanes, replacing the manual four-center approximation |
| **`SPLINE`** | **Fit Points (`FIT`)** vs. **Control Vertices (`CV`)** | Stored as a **NURBS** (Non-Uniform Rational B-Spline) curve; Fit Points force the curve through given data points (cam profiles, airfoil sections), while Control Vertices shape curvature smoothly via a control polygon |

*(Bethune Ch. 3; Omura Ch. 3, 18)*

> [!warning] Do not substitute splines for circular arcs on machined parts
> A NURBS `SPLINE` has continuously varying curvature and cannot be dimensioned with a simple radius `R` or machined with a single CNC circular interpolation command (`G02`/`G03`). Use true `ARC` or `FILLET` entities for all circular blends and reserve `SPLINE` for genuine freeform surfaces, cams, or irregular break lines. *(Giesecke Ch. 4; Bethune Ch. 3)*

![[cad2d-02-primitives-and-polygons.webp|480]]
*(a) Comparison of a single closed `PLINE`, separate `LINE` segments, and a NURBS `SPLINE` with its control polygon; (b) `POLYGON` Inscribed (`I`, radius $R$ to vertex) vs. Circumscribed (`C`, radius $r$ to flat midpoint) for the M24 nut in Worked Example 2. Based on Bethune Ch. 3.*

> [!example] Worked Example 2. Hexagonal Nut Polygon Sizing and 3-Point Arc Geometry
> A drafter must draw the top view of a standard ISO M24 hexagonal nut whose wrench size (distance across flats) is $F = 36.0\text{ mm}$, along with a circular cover plate cutout having a chord length $c = 80.0\text{ mm}$ and arc radius $R_{\text{arc}} = 50.0\text{ mm}$.
> 1. State the exact `POLYGON` option and radius required to draw the M24 nut, and find the resulting across-corners diameter $D$ and side length $s$.
> 2. Calculate the dimensional error in across-flats width if the drafter mistakenly selects **Inscribed (`I`)** with radius $18.0\text{ mm}$.
> 3. Compute the sagitta (arch height $h$), included central angle $\theta$, and true arc length $L_{\text{arc}}$ of the circular cutout so the drafter can verify a 3-point `ARC` midpoint. *(Adapted from Bethune Ch. 3 & Giesecke Ch. 4)*
>
> **Basis:** Regular hexagon ($n = 6$); standard circular chord-sagitta relation.
>
> **Step 1. Correct `POLYGON` input for M24 nut**
> Use **`POLYGON` -> 6 sides -> Circumscribed about circle (`C`)** with radius:
>
> $$r = \frac{F}{2} = \frac{36.0\text{ mm}}{2} = 18.00\text{ mm}$$
>
> $$R = \frac{r}{\cos 30^\circ} = \frac{18.00\text{ mm}}{0.866025} = 20.7846\text{ mm}$$
>
> $$D = 2R = 2(20.7846\text{ mm}) = 41.57\text{ mm}, \qquad s = R = 20.78\text{ mm}$$
>
> **Step 2. Error from mistakenly choosing Inscribed (`I`) with $R_{\text{wrong}} = 18.0\text{ mm}$**
>
> $$F_{\text{wrong}} = 2 R_{\text{wrong}} \cos 30^\circ = 2(18.0\text{ mm})(0.866025) = 31.18\text{ mm}$$
>
> $$\Delta F = 36.00\text{ mm} - 31.1769\text{ mm} = 4.82\text{ mm} \quad \left(\frac{4.8231}{36.00} \times 100\% = 13.40\%\text{ undersized}\right)$$
>
> **Step 3. Circular cutout sagitta, central angle, and arc length**
> Half-chord is $c/2 = 40.0\text{ mm}$:
>
> $$h = R_{\text{arc}} - \sqrt{R_{\text{arc}}^2 - (c/2)^2} = 50.0 - \sqrt{50.0^2 - 40.0^2} = 50.0 - 30.0 = 20.00\text{ mm}$$
>
> $$\theta = 2\arcsin\left(\frac{c/2}{R_{\text{arc}}}\right) = 2\arcsin\left(\frac{40.0}{50.0}\right) = 2(53.1301^\circ) = 106.26^\circ$$
>
> $$L_{\text{arc}} = R_{\text{arc}} \cdot \theta_{\text{rad}} = (50.0\text{ mm})\left(106.2602^\circ \times \frac{\pi}{180^\circ}\right) = 92.73\text{ mm}$$
>
> > [!success] Answer
> > 1. Use **Circumscribed (`C`)** with $r = 18.00\text{ mm}$, giving $D = 41.57\text{ mm}$ and side $s = 20.78\text{ mm}$.
> > 2. Choosing Inscribed (`I`) yields $F_{\text{wrong}} = 31.18\text{ mm}$ (undersized by $4.82\text{ mm}$ or $13.40\%$).
> > 3. Cutout sagitta $h = 20.00\text{ mm}$, included angle $\theta = 106.26^\circ$, and arc length $L_{\text{arc}} = 92.73\text{ mm}$.

## 3. Modify commands and geometric transformations

Drafting a mechanical part from scratch by drawing every individual line is inefficient and error-prone. Most of 2D CAD work consists of creating basic reference geometry and then shaping it with **modify commands** that apply exact Euclidean transformations (translation, rotation, reflection, uniform scaling), topological trimming, and patterned duplication. *(Bethune Ch. 4; Omura Ch. 4)*

### 3.1 Rigid transformations and scaling

Selection behavior comes first because every modify command asks you to select objects:
- **Window selection (drag left-to-right, solid blue box):** Selects **only** objects completely enclosed inside the rectangle.
- **Crossing selection (drag right-to-left, dashed green box):** Selects every object enclosed inside **or touched/crossed** by the rectangle boundary. *(Omura Ch. 2; Bethune Ch. 4)*

The core transformation commands act relative to a user-specified **base point**:
- **`MOVE` and `COPY`:** Apply pure translation $(\Delta X, \Delta Y)$ from base point to destination point without altering size or orientation.
- **`ROTATE`:** Rotates selected geometry around a base point by a CCW angle $\theta$. Its **Reference (`R`)** option aligns an existing edge of unknown angle directly to a known target angle or edge without measuring first.
- **`MIRROR`:** Reflects geometry across a two-point mirror axis, with an option to erase or keep source objects. Setting system variable **`MIRRTEXT = 0`** keeps mirrored text and block attributes readable instead of backwards.
- **`SCALE`:** Applies uniform similarity scaling about a base point by factor $k$ ($k > 1$ enlarges, $0 < k < 1$ reduces). **Never use `SCALE` on Model Space part geometry to make it fit a paper sheet**; reserve `SCALE` for resizing imported non-standard reference scans (using the `Reference` option) or fixing unit-conversion imports (e.g., scaling an inch drawing by $25.4$ to convert it to millimeters). *(Bethune Ch. 4; Omura Ch. 4)*

> [!tip] Quick fact
> Dragging a selection box **left-to-right** creates a **Window** (blue, enclosed objects only). Dragging **right-to-left** creates a **Crossing** window (green dashed, enclosed plus any touched objects).

### 3.2 Trimming, offsetting and corner transitions

Precision detailing relies on five topology-editing commands that maintain exact tangency and zero-gap corners:
- **`TRIM` and `EXTEND`:** `TRIM` cuts entities cleanly back to a cutting edge; `EXTEND` lengthens entities until they meet a boundary edge. Holding `Shift` inside either command temporarily toggles to the other.
- **`OFFSET`:** Creates a parallel copy of a line, polyline, arc, or circle at exact perpendicular distance $d$. Offsetting a circle of radius $R$ outward gives a concentric circle of radius $R + d$; offsetting inward gives $R - d$.
- **`FILLET`:** Joins two lines, arcs, or circles with a smooth tangent circular arc of radius $R$ and automatically trims or extends both parents to the tangent points. Setting **`FILLET` radius $R = 0$** (or holding `Shift` while picking) joins two non-parallel lines into a **sharp $0$-radius corner** faster than using `TRIM` and `EXTEND`.
- **`CHAMFER`:** Bevels a corner with a straight line defined either by **Distance-Distance** ($D_1$ on first edge, $D_2$ on second edge) or **Distance-Angle** ($D_1$ on first edge, bevel angle $\theta$ from that edge, so $D_2 = D_1 \tan\theta$ on a $90^\circ$ corner).
- **`STRETCH`:** Repositions selected vertices while keeping attached edges connected so you can lengthen a shaft or widen a flange without redrawing. **`STRETCH` strictly requires a Crossing window (right-to-left)**: vertices inside the crossing box move, edges crossing the box stretch, and objects completely inside the box move rigidly without deforming. *(Bethune Ch. 4; Omura Ch. 4)*

### 3.3 Arrays (rectangular, polar and path)

Mechanical components routinely repeat holes, cooling fins, gear teeth, and fastener bolts in exact patterns. Associative **`ARRAY`** commands generate and maintain these patterns as a single editable object so changing hole count or spacing updates the entire pattern at once:
1. **Rectangular Array (`ARRAYRECT`):** Repeats objects across $m$ rows and $n$ columns at uniform spacing $\Delta X$ (between columns) and $\Delta Y$ (between rows). Negative spacing steps left or downward.
2. **Polar Array (`ARRAYPOLAR`):** Distributes $N$ items evenly around a center point $(X_c, Y_c)$ across a fill angle $\Delta\theta_{\text{fill}}$ (usually $360^\circ$). For a full circle, the angular increment is $\Delta\theta = 360^\circ / N$; for an open arc fill angle $\Delta\theta_{\text{fill}} < 360^\circ$, the spacing between $N$ items is $\Delta\theta = \Delta\theta_{\text{fill}} / (N - 1)$. Turning **Rotate Items** on rotates each copy radially (required for gear teeth or slotted holes); turning it off keeps every copy upright (required for text labels).
3. **Path Array (`ARRAYPATH`):** Distributes copies along any line, polyline, arc, or spline using either **Measure** (fixed spacing along the curve) or **Divide** (fixed total count evenly spaced). *(Bethune Ch. 4; Omura Ch. 6)*

![[cad2d-03-modify-transforms-and-arrays.webp|480]]
*(a) Window (left-to-right) vs. Crossing (right-to-left) selection showing why `STRETCH` requires a crossing box; (b) `FILLET` radius $R$ vs. `CHAMFER` $8\text{ mm} \times 30^\circ$; (c) 6-bolt flange polar array on $\varnothing 160\text{ mm}$ pitch circle from Worked Example 3. Based on Bethune Ch. 4.*

> [!example] Worked Example 3. Bolt-Circle Polar Array and Chamfer Verification
> A circular pipe flange centered at $(X_c, Y_c) = (100.0, 100.0)\text{ mm}$ has $N = 6$ equally spaced bolt holes on a pitch circle diameter $\text{PCD} = 160.0\text{ mm}$, with Hole 1 located at $\theta_1 = 30^\circ$ CCW from the $+X$ axis. Separately, a $90^\circ$ shoulder corner on the mating shaft receives an $8.0\text{ mm} \times 30^\circ$ chamfer (measured along the horizontal axis).
> 1. Compute the angular increment $\Delta\theta$, the exact $(X, Y)$ center coordinates of all 6 bolt holes, and the straight-line chord distance between adjacent bolt holes.
> 2. Compute the vertical setback distance $D_2$ and the bevel face length $L_{\text{ch}}$ of the $8.0\text{ mm} \times 30^\circ$ chamfer. *(Adapted from Bethune Ch. 4 array and chamfer problems)*
>
> **Basis:** Full-circle polar array ($\Delta\theta_{\text{fill}} = 360^\circ$), radius $R_{\text{pcd}} = \text{PCD}/2 = 80.0\text{ mm}$; right-triangle chamfer geometry.
>
> **Step 1. Angular spacing and hole coordinates**
>
> $$\Delta\theta = \frac{360^\circ}{N} = \frac{360^\circ}{6} = 60.0^\circ$$
>
> Hole angles are $\theta_k = 30^\circ + (k - 1)(60^\circ)$ for $k = 1, \dots, 6$, with $X_k = X_c + R_{\text{pcd}}\cos\theta_k$ and $Y_k = Y_c + R_{\text{pcd}}\sin\theta_k$:
>
> | Hole | Angle $\theta_k$ | $X_k = 100 + 80\cos\theta_k\text{ (mm)}$ | $Y_k = 100 + 80\sin\theta_k\text{ (mm)}$ |
> |---|---|---|---|
> | H1 | $30^\circ$ | $169.28$ | $140.00$ |
> | H2 | $90^\circ$ | $100.00$ | $180.00$ |
> | H3 | $150^\circ$ | $30.72$ | $140.00$ |
> | H4 | $210^\circ$ | $30.72$ | $60.00$ |
> | H5 | $270^\circ$ | $100.00$ | $20.00$ |
> | H6 | $330^\circ$ | $169.28$ | $60.00$ |
>
> **Step 2. Adjacent hole chord distance**
>
> $$c_{\text{adj}} = 2 R_{\text{pcd}} \sin\left(\frac{\Delta\theta}{2}\right) = 2(80.0\text{ mm})\sin 30^\circ = 80.00\text{ mm}$$
>
> **Step 3. Chamfer setback $D_2$ and bevel length $L_{\text{ch}}$**
>
> $$D_2 = D_1 \tan 30^\circ = (8.0\text{ mm})(0.57735) = 4.62\text{ mm}$$
>
> $$L_{\text{ch}} = \frac{D_1}{\cos 30^\circ} = \frac{8.0\text{ mm}}{0.866025} = 9.24\text{ mm}$$
>
> > [!success] Answer
> > 1. Angular spacing $\Delta\theta = 60.0^\circ$; hole centers as tabulated above; adjacent center-to-center chord $= 80.00\text{ mm}$.
> > 2. Chamfer vertical setback $D_2 = 4.62\text{ mm}$; bevel face length $L_{\text{ch}} = 9.24\text{ mm}$.

## 4. Layer management and drafting organization

Before CAD, complex plant and machine drawings used **overlay drafting**: drafters drew the structural frame on one transparent Mylar sheet, piping on a second sheet, and dimensions on a third, with all sheets registered on brass pins before blueprinting. **CAD layers** digitize that exact overlay stack. Separating geometry by engineering function lets you turn off dimensions when exporting a clean outline to a laser cutter, or change every hidden line's color and lineweight across a 50-part assembly with a single edit. *(Omura Ch. 5; Giesecke Ch. 2)*

### 4.1 Mapping the Alphabet of Lines to CAD layers

In [[Engineering drawing & standards]], ASME Y14.2 and ISO 128 define the two-width **Alphabet of Lines** (thick lines $\approx 0.50\text{ to }0.60\text{ mm}$, thin lines $\approx 0.25\text{ to }0.30\text{ mm}$). A disciplined mechanical CAD template translates each line type into its own dedicated layer. *(ASME Y14.2; ISO 128; Bethune Ch. 5; standards basis from Shigley Ch. 1, p. 13)*

| Layer Name (Example) | Engineering Purpose | Standard Linetype | Plotted Lineweight ($\text{mm}$) | Plot State |
|---|---|---|---|---|
| `0` | Default system layer; reserved strictly for raw geometry inside block definitions | Continuous | Default | Plot |
| `M-OBJECT` | Visible part outlines and profile edges | Continuous | $0.50\text{ to }0.60$ (Thick) | Plot |
| `M-HIDDEN` | Hidden internal edges, bores, and slots | `HIDDEN` / `DASHED` | $0.30\text{ to }0.35$ (Medium/Thin) | Plot |
| `M-CENTER` | Axes of symmetry, pitch circles, and center marks | `CENTER` | $0.25$ (Thin) | Plot |
| `M-DIMS` | Dimensions, extension lines, and text notes | Continuous | $0.25$ (Thin) | Plot |
| `M-HATCH` | Section lining patterns | Continuous | $0.18\text{ to }0.25$ (Thin) | Plot |
| `M-PHANTOM` | Alternate motion positions and adjacent parts | `PHANTOM` | $0.25$ (Thin) | Plot |
| `M-CUTTING` | Cutting-plane lines for sectional views | `PHANTOM` / `DASHDOT` | $0.60\text{ to }0.70$ (Thick) | Plot |
| `G-VPORT` | Paper Space viewport boundary frames | Continuous | Default | **No-Plot** |
| `Defpoints` | Auto-generated dimension definition points | Continuous | Default | **No-Plot** (fixed) |

*(ASME Y14.2; ISO 128; Bethune Ch. 5; Omura Ch. 5)*

> [!info] ByLayer Discipline
> **ByLayer** is a property assignment setting in which an object's color, linetype, and lineweight are controlled solely by the layer on which it resides rather than hard-coded on the individual object.
>
> Maintaining `ByLayer` across all entities ensures global plot consistency and instant batch updates; hard-coding object overrides breaks layer audits and causes hidden or dimension lines to print at the wrong thickness.
>
> *(Omura Ch. 5; Bethune Ch. 5)*

### 4.2 Layer visibility and protection states

Every layer exposes four independent state toggles in the Layer Properties Manager. Confusing **Off** with **Freeze**, or placing geometry on **`Defpoints`**, causes real production defects. *(Omura Ch. 5)*

- **On / Off:** Turning a layer Off hides its objects visually, but the CAD engine still includes them in memory calculations (`ZOOM Extents` can still be affected depending on software settings, and regeneration still scans them). You can accidentally draw on an Off layer without seeing the lines appear.
- **Freeze / Thaw:** Freezing a layer both hides its objects and **excludes them from display regeneration and selection calculations**, which speeds up large plant drawings. Inside Paper Space layouts, **Viewport Freeze (`VP Freeze`)** lets you freeze a layer in one viewport (for example, hiding dimensions in an overview viewport) while keeping it visible in another viewport on the same sheet.
- **Lock / Unlock:** A locked layer stays visible (typically faded slightly on screen) and **remains snappable with OSNAP**, but its objects cannot be accidentally moved, trimmed, or deleted. Lock background floor plans or structural grids while routing mechanical piping over them.
- **Plot / No-Plot:** Objects on a No-Plot layer stay visible on screen for editing (viewport frames, construction lines, reviewer redlines) but never appear in printed PDFs or paper plots. Never put real part geometry on `Defpoints` because `Defpoints` is permanently non-plotting and also locks itself if Layer `0` is frozen. *(Omura Ch. 5; Bethune Ch. 5)*

> [!tip] Quick fact
> Use **Lock** when you need to snap onto a reference layer without risking accidental edits. Use **VP Freeze** when a layer must appear in one layout viewport and stay hidden in another on the same sheet.

### 4.3 ISO 13567 and linetype scale

For multi-firm engineering projects, **ISO 13567** standardizes CAD layer naming into structured fields (`Agent-Element-Presentation`, such as `M-PIPE-H` for mechanical piping hidden lines) so contractors and reviewers can filter drawings across disciplines automatically. *(ISO 13567)*

Dashed and centerline linetypes (`HIDDEN`, `CENTER`, `PHANTOM`) must display crisp dash lengths matching ASME Y14.2 ($\approx 3\text{ mm}$ dashes for hidden lines on paper). Three system variables control dash sizing:
- **`LTSCALE`:** Global linetype scale multiplier (commonly set to `1.0` when using Paper Space scaling).
- **`PSLTSCALE = 1`:** Scales every viewport's linetypes automatically to Paper Space units so a $1:5$ main view and a $2:1$ detail view on the same sheet plot with identical physical dash lengths on paper.
- **`MSLTSCALE = 1`:** Scales linetypes in Model Space according to the current annotation scale so dashes look proportional while drafting. *(Omura Ch. 5, 16; Bethune Ch. 5)*

![[cad2d-04-layer-stack-and-bylayer.webp|480]]
*(a) CAD layer stack translating ASME Y14.2 / ISO 128 line types into separate registered planes; (b) contrast between `ByLayer` discipline and hard-coded object overrides. Based on Omura Ch. 5 and ASME Y14.2.*

## 5. Hatching, text, dimensions and tables

Geometry alone does not make an engineering drawing manufacturable. Section cuts require standardized material hatching, notes require legible lettering, and every functional feature requires unambiguous dimensions tied to ASME Y14.5 conventions introduced in [[Engineering drawing & standards]]. *(Bethune Ch. 6; Giesecke Ch. 5)*

### 5.1 Hatching and section patterns

The **`HATCH`** command fills a closed boundary with parallel section lines or material symbols. Two settings govern whether a hatch stays maintainable during revisions:
- **Associative hatch (always keep ON):** Links the hatch pattern dynamically to its enclosing boundary. When you `STRETCH` a plate or resize a bore, the hatch expands or contracts automatically without leaving gaps.
- **Island detection and gap tolerance:** These settings prevent hatching from flooding across internal bolt holes or text labels placed inside a cut face. Gap tolerance allows hatching across tiny unintended boundary openings, though closing the boundary properly with OSNAP is always better practice. *(Omura Ch. 7; Bethune Ch. 6)*

Standard mechanical section patterns follow ASME Y14.2 / ANSI conventions:
- **`ANSI31`:** Equally spaced $45^\circ$ diagonal lines; represents **cast iron** specifically and is the universal **general-purpose section symbol** when a single material is specified in the title block.
- **`ANSI32`:** Pairs of closely spaced $45^\circ$ lines separated by wider gaps; represents **steel**.
- **`ANSI33`:** Alternating solid and dashed $45^\circ$ lines; represents **bronze, brass, and copper alloys**.
- **`ANSI37`:** Cross-hatched $45^\circ$ grid; represents **lead, zinc, white metal, and bearing babbitt**.

When adjacent mating parts appear in an assembly section, rotate the hatch angle on the second part (e.g., $45^\circ$ on part A, $135^\circ$ on part B) or change the hatch spacing so the boundary between parts stays visually clear. Never let hatch lines run parallel or perpendicular to a major visible edge of the sectioned part. *(Giesecke Ch. 7; Bethune Ch. 6)*

### 5.2 Text styles and dimension styles

CAD supports two text entities: single-line **`TEXT`** (independent lines, useful for short labels) and multi-line **`MTEXT`** (formatted paragraphs with automatic word wrap, stacked fractions, and engineering symbols such as `%%C` for diameter $\varnothing$, `%%D` for degree $^\circ$, and `%%P` for plus-minus $\pm$). Traditional CAD templates use compiled vector **SHX fonts** (`simplex.shx`, `romans.shx`) that replicate the single-stroke Commercial Gothic lettering from [[Engineering drawing & standards]] with fast redraw speed, while modern PDF workflows also use clean sans-serif **TrueType fonts** (`Arial`, `ISOCPEUR`). *(Omura Ch. 10; Bethune Ch. 6)*

Rather than editing individual dimensions one by one, drafters lock all ASME Y14.2 / Y14.5 formatting rules into a named **`DIMSTYLE`**:

| `DIMSTYLE` Parameter | Typical Metric Paper Value | Standard Drafting Purpose |
|---|---|---|
| **Text height** | $2.5\text{ to }3.5\text{ mm}$ | Matches ISO 3098 / ASME Y14.2 legibility floor |
| **Arrowhead size** | $2.5\text{ to }3.5\text{ mm}$ ($\approx$ text height) | Closed-filled $3:1$ length-to-width arrowheads |
| **Extension line origin offset** | $1.5\text{ mm}$ | Visible gap between part edge and extension line start |
| **Extend beyond dim lines** | $2.0\text{ to }3.0\text{ mm}$ | Crisp overshoot past the dimension arrowhead |
| **Offset from dim line** | $0.75\text{ to }1.0\text{ mm}$ | Clear space between dimension text and dimension line |
| **Zero suppression** | Keep leading zero (`0.50`), suppress trailing zero (`12` not `12.00`) in metric | ASME Y14.5 rule: metric retains leading zero (`0.5`); inch suppresses leading zero (`.50`) |
| **Associativity (`DIMASSOC = 2`)** | Enabled (`2`) | Links dimension endpoints directly to model geometry so moving an edge updates the dimension value automatically |

*(ASME Y14.2; ASME Y14.5; Bethune Ch. 7; Omura Ch. 12)*

> [!tip] Quick fact
> In **ASME Y14.5**, metric dimensions smaller than 1 **include a leading zero** (`0.5`), whereas decimal-inch dimensions **omit the leading zero** (`.50`). Never override a dimension's measured value with typed fake text; fix the part geometry instead.

### 5.3 Multileaders and tables

A **Multileader (`MLEADER`)** combines an arrowhead, angled leader line, horizontal landing shoulder, and either `MTEXT` or a circular balloon block into one associative annotation. Mechanical drawings use multileaders for hole callouts (`4x Ø12 THRU`), surface-finish notes, and assembly BOM balloons. A **`TABLE`** object creates spreadsheet-style grids inside the drawing for Bills of Materials, revision histories, and hole schedules, supporting cell formulas (such as `=SUM(B2:B10)` for total fastener weight) and live links to Excel spreadsheets. *(Omura Ch. 11–12; Bethune Ch. 7)*

![[cad2d-05-dimstyle-and-hatch-anatomy.webp|480]]
*(a) Key `DIMSTYLE` geometric parameters aligned with ASME Y14.2; (b) standard ANSI section hatch patterns for cast iron/general (`ANSI31`), steel (`ANSI32`), bronze/brass (`ANSI33`), and lead/white metal (`ANSI37`). Based on ASME Y14.2 and Bethune Ch. 6–7.*

## 6. Blocks, attributes and external references (XREFs)

A piping schematic or machine assembly may contain 40 identical M12 hex bolts, 15 gate valves, and a standard title block repeated across 12 sheets. Copying loose lines 40 times bloats file size and forces 40 manual edits whenever a bolt size changes. CAD solves reuse through **blocks** (internal symbol definitions) and **external references (XREFs)** (live links to separate drawing files). *(Omura Ch. 4, 15; Bethune Ch. 8)*

### 6.1 Static blocks, insertion base points and Layer 0

A **Block** stores one master geometric definition inside the drawing's internal block table and places lightweight **block references (instances)** wherever needed. Editing the master definition in the Block Editor (`BEDIT`) updates every single instance across the drawing simultaneously. Always pick a logical **insertion base point** (for example, the center of a bolt head or the inlet flange face of a valve) rather than leaving the base point at $(0, 0)$, which throws inserted copies far off screen. *(Omura Ch. 4; Bethune Ch. 8)*

> [!info] Layer 0 Block Inheritance Rule
> Geometry drawn on **Layer `0`** with properties set to **`ByLayer`** behaves like a chameleon when saved inside a block: whenever that block is inserted onto any target layer (such as `M-OBJECT` or `M-PHANTOM`), the block inherits the target layer's color, linetype, and lineweight.
>
> Conversely, geometry drawn on a named layer (such as `M-HIDDEN`) stays permanently locked to that layer's properties regardless of which layer the block instance is placed on.
>
> *(Omura Ch. 4; Bethune Ch. 8)*

Use **`BLOCK`** to create a block stored inside the current drawing file, and **`WBLOCK` (Write Block)** to export a block or selection set as a standalone `.dwg` file for a shared company parts library. Avoid running **`EXPLODE`** on standard blocks unnecessarily, because exploding breaks the link to the master definition and destroys attribute tags. *(Omura Ch. 4)*

### 6.2 Dynamic blocks and block attributes

A **Dynamic Block** embeds geometric **parameters** (linear distance, angle, flip axis, visibility state, lookup table) paired with **actions** (stretch, rotate, flip, array) inside a single block definition. Instead of maintaining 12 separate static blocks for M6 through M24 bolts of varying lengths, one dynamic fastener block exposes grip handles and a dropdown menu to switch sizes on the fly. *(Omura Ch. 18)*

**Block Attributes (`ATTDEF`)** attach structured text metadata fields (such as `PART_NO`, `MATERIAL`, `QTY`, `DRAWN_BY`, `REV`) directly to a block. Title blocks and assembly BOM balloons rely on attributes so that the drafter fills out a clean dialog box upon insertion and can later run **`DATAEXTRACTION`** to generate a complete Bill of Materials table or CSV parts list automatically without retyping part numbers. *(Omura Ch. 13; Bethune Ch. 8)*

### 6.3 External references (XREFs)

When multiple engineers collaborate on a mechanical plant, a structural engineer maintains `Grid.dwg`, a mechanical engineer routes equipment in `Plant.dwg`, and a drafter composes printable sheets in `Sheet.dwg`. Rather than copying `Plant.dwg` into `Sheet.dwg` as a static block, the drafter links it as an **External Reference (`XREF`)**. Whenever `Plant.dwg` is saved with a pump relocation, `Sheet.dwg` updates automatically the next time it opens. *(Omura Ch. 15)*

Two XREF reference types govern how nested files behave:
- **Attachment (`Attach`):** Nested XREFs propagate forward. If `Grid.dwg` is *attached* to `Plant.dwg`, and `Plant.dwg` is attached to `Sheet.dwg`, then `Sheet.dwg` displays both `Plant.dwg` and `Grid.dwg`. Attach risks **circular reference loops** if two engineers accidentally attach each other's files.
- **Overlay:** Nested XREFs stop at one level and do **not** propagate. If `Grid.dwg` is *overlaid* in `Plant.dwg`, then `Sheet.dwg` sees only `Plant.dwg` and ignores `Grid.dwg`. Overlay is the standard choice for multi-discipline reference backgrounds because it prevents circular references.

Always store XREF links with **Relative paths** (relative to the host folder) rather than Full paths (`C:\Users\...`) so links do not break when the project folder moves to another computer. Before transmitting a final archive to a client or fabricator, either package the folder with `ETRANSMIT` or use **`BIND`** (converting XREFs into permanent internal blocks: *Bind* prefixes layer names as `Xref$0$Layer` to keep them separated, whereas *Insert* merges matching layers together). *(Omura Ch. 15)*

![[cad2d-06-blocks-and-xref-hierarchy.webp|480]]
*(a) Layer `0` chameleon property inheritance when inserting a block onto different target layers; (b) XREF Attach (propagates nested files) vs. Overlay (blocks nesting and prevents circular loops). Based on Omura Ch. 4 and Ch. 15.*

## 7. Model Space, Paper Space, scaling and plotting

Every physical drawing must eventually leave the screen as a plotted PDF or printed ISO/ANSI sheet complying with the margins, title block, and standard scales from [[Engineering drawing & standards]]. Modern 2D CAD separates **design geometry** from **sheet composition** through two distinct workspaces. *(Omura Ch. 8, 16; Bethune Ch. 5)*

### 7.1 Model Space vs. Paper Space and viewports

- **Model Space (`MODEL` tab):** An infinite 2D/3D digital workshop where all physical parts, assemblies, and plant layouts are drawn at **exact $1:1$ true scale**. Never draw a title block around Model Space geometry and shrink the part to fit inside it.
- **Paper Space (`Layout` tabs):** Represents the physical trimmed paper sheet at **exact $1:1$ paper units** (for example, an ISO A3 sheet is literally $420 \times 297\text{ mm}$ in Paper Space, with its $20\text{ mm}$ left filing margin, $10\text{ mm}$ borders, and $180\text{ mm}$ title block placed directly on the layout at $1:1$).
- **Floating Viewports (`MVIEW`):** Rectangular or polygonal windows cut through Paper Space that look down into Model Space. Each viewport carries its own independent zoom/scale factor ($\text{RF} = L_{\text{paper}} / L_{\text{model}}$, using standard ISO 5455 scales such as $1:2, 1:5, 1:10,$ or $2:1$) and its own `VP Freeze` layer states. Always set **`Display Locked = Yes`** once a viewport's scale and pan position are set so zooming with the mouse wheel does not accidentally knock the drawing off scale. Put viewport borders on a **No-Plot** layer (`G-VPORT`) so the dashed window frame never prints on the finished drawing. *(Omura Ch. 8, 16; Bethune Ch. 5)*

> [!info] Viewport Scale Factor
> The **viewport scale factor** is the exact representative fraction $\text{RF} = L_{\text{paper}} / L_{\text{model}}$ applied by a Paper Space viewport when projecting full-size Model Space geometry onto the layout sheet.
>
> Formula: $L_{\text{paper}} = L_{\text{model}} \times \text{RF}$
>
> Example: a $1200\text{ mm}$ pump skid viewed through a $1:5$ viewport ($\text{RF} = 0.20$) occupies exactly $240\text{ mm}$ on the plotted sheet, while the layout itself is always plotted at $1:1$.
>
> *(Omura Ch. 16; ISO 5455)*

### 7.2 Annotative scaling vs. manual scale-factor sizing

A fundamental problem arises when placing text and dimensions in Model Space: if a part is plotted through a $1:5$ viewport, $3.0\text{ mm}$ text drawn in Model Space shrinks to $0.6\text{ mm}$ on paper and becomes unreadable. Engineers handle annotation sizing in three ways:
1. **Paper Space dimensioning:** Place dimensions and notes directly in Paper Space at their exact final printed height ($3.0\text{ mm}$). Because associative dimensions (`DIMASSOC = 2`) read true Model Space lengths through the viewport, the printed number still shows the exact full-size part dimension.
2. **Manual Model Space scale-factor sizing (classical method):** Multiply the desired printed text height $h_{\text{paper}}$ by the inverse of the viewport scale ($1/\text{RF}$):

$$h_{\text{model}} = \frac{h_{\text{paper}}}{\text{RF}}$$

For a $1:n$ reduced view ($\text{RF} = 1/n$), $h_{\text{model}} = n \cdot h_{\text{paper}}$. For an $n:1$ enlarged detail ($\text{RF} = n$), $h_{\text{model}} = h_{\text{paper}} / n$. The weakness of manual sizing appears immediately when the same geometry is shown in two viewports at different scales (for example, $1:5$ and $2:1$): a fixed $15\text{ mm}$ Model Space note looks right at $1:5$ ($3.0\text{ mm}$ printed) but explodes to $30.0\text{ mm}$ tall inside the $2:1$ detail viewport.
3. **Annotative Scaling (`Annotative = Yes`):** Modern CAD solves multi-scale sheets by marking text, dimensions, multileaders, hatches, and symbol blocks as **Annotative**. You specify the desired **paper height** once ($3.0\text{ mm}$) and attach the supported viewport scales ($1:5$ and $2:1$) to the object; CAD automatically displays each annotation at exact $3.0\text{ mm}$ height in every matching viewport and hides it in viewports whose scale is not attached. *(Omura Ch. 10, 12, 16; Bethune Ch. 7)*

> [!tip] Quick fact
> For non-annotative Model Space text to plot at height $h_{\text{paper}}$ through a $1:n$ viewport, set its Model Space height to $h_{\text{model}} = n \cdot h_{\text{paper}}$. Always plot Paper Space layouts at **$1:1$ scale** (never "Fit to Paper", which destroys the drawing's engineering scale).

### 7.3 Plot style tables and native CAD file formats

When sending a Paper Space layout to a printer or PDF, a **Plot Style Table** translates screen properties into physical ink weight, grayscale screening, and black/color output:
- **Color-Dependent Plot Style Table (`.ctb`):** Maps each of the 255 AutoCAD Color Index (ACI) colors to a fixed plotted color (usually monochrome black) and lineweight (e.g., Red = $0.25\text{ mm}$ thin, Cyan/White = $0.50\text{ mm}$ thick). CTB is the long-standing default in Philippine and US mechanical drafting shops because color gives instant visual confirmation of plotted lineweight on screen.
- **Named Plot Style Table (`.stb`):** Assigns named plot styles (e.g., `Thick-Black`, `Thin-Black`, `Screened-50%`) to layers or objects completely independently of their on-screen color, allowing two layers to share a screen color while plotting differently, or to use arbitrary screen colors for clarity without affecting ink thickness. A drawing file uses either CTB or STB, never both simultaneously (convertible via `CONVERTPSTYLES`). *(Omura Ch. 8)*

Core 2D CAD file extensions every mechanical engineer encounters:
- **`.dwg`:** Native proprietary binary drawing database (AutoCAD and compatible 2D CAD platforms); stores full geometry, layers, blocks, layouts, and metadata.
- **`.dxf` (Drawing Exchange Format):** Open ASCII or binary vector exchange format used to transfer 2D profiles cleanly to CNC laser cutters, plasma tables, waterjets, and non-AutoCAD software.
- **`.dwt` (Drawing Template):** Preconfigured starter file holding standard ISO/ANSI layers, `DIMSTYLE`, text styles, linetypes, and Paper Space title-block layouts so every new drawing starts compliant.
- **`.bak` and autosave files:** Automatic backup (`.bak`, previous saved version) and timed autosave recovery files; renaming the backup extension to `.dwg` recovers work after a crash. *(Bethune Ch. 1; Omura Ch. 1, 8)*

![[cad2d-07-model-vs-paper-space-viewports.webp|480]]
*(a) Model Space holding the $1200 \times 720\text{ mm}$ pump skid and $45 \times 30\text{ mm}$ seal housing at exact $1:1$ scale; (b) ISO A3 Paper Space layout ($420 \times 297\text{ mm}$) displaying both objects simultaneously through locked $1:5$ and $2:1$ viewports from Worked Example 4. Based on ISO 5455, ISO 5457, and Omura Ch. 16.*

> [!example] Worked Example 4. Multi-Viewport ISO A3 Layout and Annotation Sizing
> A mechanical drafter prepares an ISO A3 landscape layout ($420 \times 297\text{ mm}$) with ISO 5457 margins ($20\text{ mm}$ left, $10\text{ mm}$ top, right, and bottom) to present two views from Model Space:
> - **Main view:** A pump skid measuring $1200 \times 720\text{ mm}$, allotted a maximum viewport footprint of $260 \times 180\text{ mm}$ on paper.
> - **Detail view:** A mechanical seal housing measuring $45 \times 30\text{ mm}$, to be enlarged at standard scale $2:1$.
>
> Determine (a) the usable ISO A3 drawing field, (b) the largest standard ISO 5455 reduced scale for the main viewport and the resulting paper footprint of both views, and (c) the required non-annotative Model Space text height in each view for $h_{\text{paper}} = 3.0\text{ mm}$ printed lettering, plus what happens if the main-view text appears inside the detail viewport. *(Based on ISO 5455, ISO 5457, and Omura Ch. 16)*
>
> **Basis:** Standard ISO 5455 scales ($1:1, 1:2, 1:5, 1:10, 2:1, 5:1$); Paper Space plotted at $1:1$.
>
> **Step 1. Usable ISO A3 drawing field**
>
> $$W_{\text{field}} = 420.0\text{ mm} - 20.0\text{ mm} - 10.0\text{ mm} = 390.0\text{ mm}$$
>
> $$H_{\text{field}} = 297.0\text{ mm} - 10.0\text{ mm} - 10.0\text{ mm} = 277.0\text{ mm}$$
>
> **Step 2. Maximum allowable main scale and standard ISO 5455 choice**
>
> $$\text{RF}_{\max,X} = \frac{260.0\text{ mm}}{1200.0\text{ mm}} = 0.2167 \quad (1:4.62)$$
>
> $$\text{RF}_{\max,Y} = \frac{180.0\text{ mm}}{720.0\text{ mm}} = 0.2500 \quad (1:4.00)$$
>
> The governing constraint is $\text{RF} \le 0.2167$ ($1:4.62$). Choosing the next standard ISO 5455 reduced scale gives **$1:5$** ($\text{RF}_1 = 0.20$).
>
> **Step 3. Paper footprints of both views**
> Main view at $1:5$:
>
> $$W_{\text{paper},1} = (1200.0\text{ mm})(0.20) = 240.0\text{ mm}, \qquad H_{\text{paper},1} = (720.0\text{ mm})(0.20) = 144.0\text{ mm}$$
>
> Detail view at $2:1$ ($\text{RF}_2 = 2.0$):
>
> $$W_{\text{paper},2} = (45.0\text{ mm})(2.0) = 90.0\text{ mm}, \qquad H_{\text{paper},2} = (30.0\text{ mm})(2.0) = 60.0\text{ mm}$$
>
> Combined width with $15\text{ mm}$ padding around views is $270 + 110 = 380\text{ mm} \le 390\text{ mm}$, fitting cleanly inside the A3 field with room below the detail view for the $180\text{ mm}$ title block.
>
> **Step 4. Model Space text heights and cross-viewport distortion**
>
> $$h_{\text{model},1} = \frac{h_{\text{paper}}}{\text{RF}_1} = \frac{3.0\text{ mm}}{1/5} = 15.0\text{ mm}$$
>
> $$h_{\text{model},2} = \frac{h_{\text{paper}}}{\text{RF}_2} = \frac{3.0\text{ mm}}{2.0} = 1.5\text{ mm}$$
>
> If the non-annotative $15.0\text{ mm}$ main-view text is visible inside the $2:1$ detail viewport, it plots at:
>
> $$h_{\text{plotted}} = h_{\text{model},1} \times \text{RF}_2 = (15.0\text{ mm})(2.0) = 30.0\text{ mm} \quad (10\times\text{ oversized})$$
>
> Using **Annotative** text set to $3.0\text{ mm}$ paper height (with scales $1:5$ and $2:1$ assigned) eliminates this distortion automatically.
>
> > [!success] Answer
> > (a) Usable A3 drawing field: $390.0 \times 277.0\text{ mm}$.
> > (b) Main viewport scale: **$1:5$** ($240.0 \times 144.0\text{ mm}$ on paper); detail view at **$2:1$** ($90.0 \times 60.0\text{ mm}$ on paper).
> > (c) Required non-annotative Model Space text heights: $15.0\text{ mm}$ for the $1:5$ view and $1.5\text{ mm}$ for the $2:1$ view. Showing the $15.0\text{ mm}$ text in the $2:1$ viewport enlarges it to $30.0\text{ mm}$ on paper ($10\times$ oversized).

## 8. Self-checks

> [!question]- 1. Why should Model Space geometry always be drawn at $1:1$ full scale instead of scaling the part down by $1:5$ to fit inside a title block?
> > [!success]- Answer
> > Drawing at $1:1$ preserves true physical dimensions for CNC/CAM export, associative dimensions, area/perimeter queries, and XREF alignment across multiple viewports of different scales. Scaling to fit paper belongs strictly to Paper Space viewports.

> [!question]- 2. A line starts at absolute point $(40, 25)\text{ mm}$ and extends by relative polar input `@80<120`. What are the exact absolute $(X, Y)$ coordinates of the endpoint?
> > [!success]- Answer
> > $X = 40 + 80\cos 120^\circ = 40 + 80(-0.5) = 0.00\text{ mm}$; $Y = 25 + 80\sin 120^\circ = 25 + 80(0.866025) = 94.28\text{ mm}$. Endpoint is $(0.00, 94.28)\text{ mm}$.

> [!question]- 3. You want to lengthen the right side of a rectangular mounting plate by $25\text{ mm}$ using `STRETCH`, but you select the right edge with a left-to-right blue Window box. What happens?
> > [!success]- Answer
> > Nothing stretches properly (only objects completely enclosed inside the blue box move rigidly as if you ran `MOVE`). `STRETCH` requires a right-to-left **Crossing** window (green dashed) so the horizontal top and bottom edges cross the selection boundary and elongate.

> [!question]- 4. A drafter draws a standard M16 bolt block on Layer `M-OBJECT` (blue, thick) and later inserts it onto Layer `M-PHANTOM` (purple, thin, phantom linetype) to show an alternate clamp position. What color and linetype does the inserted bolt display?
> > [!success]- Answer
> > It stays **blue, thick, and continuous** (locked to `M-OBJECT`). To inherit the target layer's properties on insertion, the block's source geometry must be drawn on **Layer `0`** with properties set to **`ByLayer`**.

> [!question]- 5. A pump room layout is viewed in Paper Space through a $1:20$ viewport. If non-annotative Model Space text must print at $3.5\text{ mm}$ height on paper, what height must be assigned in Model Space?
> > [!success]- Answer
> > $h_{\text{model}} = h_{\text{paper}} / \text{RF} = 3.5 / (1/20) = 3.5 \times 20 = 70.0\text{ mm}$.

> [!question]- 6. What is the difference between **Attach** and **Overlay** when inserting an XREF, and which one prevents circular reference loops?
> > [!success]- Answer
> > **Attach** propagates nested XREFs into downstream host drawings, which can create circular reference loops if two files cross-reference each other. **Overlay** displays the reference in the immediate host drawing only and ignores nested levels and prevents circular references.

> [!question]- 7. Why do dashed hidden lines sometimes plot as solid continuous lines in a Paper Space viewport even though they look dashed in Model Space?
> > [!success]- Answer
> > `PSLTSCALE` is set to `0` (so dashes are scaled by Model Space units rather than Paper Space units) or `LTSCALE` is mismatched with the viewport scale. Setting `PSLTSCALE = 1`, `MSLTSCALE = 1`, and `LTSCALE = 1` keeps dash lengths consistent across all viewport scales.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Coordinate Tracking and Regular Polygons
- **Spot it:** Prompts containing `@dX,dY`, `@L<theta`, `WCS/UCS`, `inscribed`, `circumscribed`, or `across flats`.
- **3-Minute Steps:**
  1. Resolve relative polar steps with $\Delta X = L\cos\theta$ and $\Delta Y = L\sin\theta$ ($\theta$ measured CCW from $+X$).
  2. Accumulate $X_k = X_{k-1} + \Delta X$ and $Y_k = Y_{k-1} + \Delta Y$ sequentially.
  3. For `POLYGON`, map **across flats ($F$)** to **Circumscribed (`C`)** with $r = F/2$, and **across corners ($D$)** to **Inscribed (`I`)** with $R = D/2$, linked by $r = R\cos(180^\circ/n)$.
- **Traps & conventions:** In Quadrant II/III/IV closing vectors, add $180^\circ$ or $360^\circ$ to $\arctan(\Delta Y / \Delta X)$ according to the signs of $\Delta X$ and $\Delta Y$.
- **Sanity check:** For a hexagon, $F/D$ must equal $0.8660$ ($F < D$ always).

### Pattern 2: Polar Array and Chamfer Geometry
- **Spot it:** Prompts asking for `bolt circle`, `PCD`, `polar array`, `N equally spaced holes`, or `chamfer D x angle`.
- **3-Minute Steps:**
  1. Set $R_{\text{pcd}} = \text{PCD}/2$ and $\Delta\theta = 360^\circ / N$ (or $\Delta\theta_{\text{fill}} / (N-1)$ for an open arc).
  2. Compute each center from $X_k = X_c + R_{\text{pcd}}\cos\theta_k$ and $Y_k = Y_c + R_{\text{pcd}}\sin\theta_k$.
  3. For a $90^\circ$-corner chamfer given $D_1$ and $\theta$, compute $D_2 = D_1\tan\theta$ and bevel length $L_{\text{ch}} = D_1 / \cos\theta$.
- **Traps & conventions:** Do not plug $\text{PCD}$ (diameter) where $R_{\text{pcd}}$ (radius) is required; adjacent chord length on a 6-hole bolt circle equals $R_{\text{pcd}}$, not $\text{PCD}$.
- **Sanity check:** A $45^\circ$ chamfer must give $D_2 = D_1$ and $L_{\text{ch}} = \sqrt{2}\,D_1$.

### Pattern 3: Viewport Scale and Sheet Fit
- **Spot it:** Prompts mentioning `Model Space`, `Paper Space`, `viewport scale`, `ISO A3/A4`, or `usable drawing field`.
- **3-Minute Steps:**
  1. Subtract sheet margins first (ISO 5457: $20\text{ mm}$ left, $10\text{ mm}$ top, right, bottom).
  2. Compute $\text{RF}_{\max} = \min(W_{\text{avail}}/W_{\text{model}},\; H_{\text{avail}}/H_{\text{model}})$ and round down to the nearest standard ISO 5455 scale ($1:2, 1:5, 1:10, 1:20, 1:50$).
  3. Multiply true model dimensions by $\text{RF}$ to confirm paper footprint.
- **Traps & conventions:** Always plot Paper Space layouts at **$1:1$**; never use "Fit to Paper".
- **Sanity check:** A reduced scale ($1:5$) yields a paper length smaller than the true part length; an enlarged scale ($2:1$) yields a paper length larger than the true part length.

### Pattern 4: Model Space Annotation Height and Linetype Scale
- **Spot it:** Prompts asking for `Model Space text height`, `DIMSCALE`, `annotative`, or `printed text height` through a scaled viewport.
- **3-Minute Steps:**
  1. Identify the target printed height $h_{\text{paper}}$ (typically $2.5\text{ to }3.5\text{ mm}$) and viewport $\text{RF}$.
  2. Compute $h_{\text{model}} = h_{\text{paper}} / \text{RF}$ (so $h_{\text{model}} = n \cdot h_{\text{paper}}$ for $1:n$ reduced views, or $h_{\text{paper}} / n$ for $n:1$ enlarged details).
  3. For consistent dashed lines across mixed-scale viewports, set `PSLTSCALE = 1`, `MSLTSCALE = 1`, and `LTSCALE = 1`.
- **Traps & conventions:** Do not multiply by $n$ on an enlarged ($2:1$) view; enlarged views require *smaller* non-annotative Model Space text ($h_{\text{paper}}/2$).
- **Sanity check:** Multiplying your computed $h_{\text{model}}$ back by $\text{RF}$ must recover $h_{\text{paper}}$ exactly.

## Appendix A. Formula Sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| **Relative Cartesian update** | $X_k = X_{k-1} + \Delta X,\quad Y_k = Y_{k-1} + \Delta Y$ | $\text{mm}$ or $\text{in.}$ |
| **Relative Polar to Cartesian** | $\Delta X = L\cos\theta,\quad \Delta Y = L\sin\theta$ | $L$ length ($\text{mm}$), $\theta$ CCW from $+X$ ($^\circ$) |
| **Closing vector length** | $L = \sqrt{(X_1 - X_n)^2 + (Y_1 - Y_n)^2}$ | $\text{mm}$ or $\text{in.}$ |
| **Regular $n$-gon inscribed/circumscribed** | $r = R\cos\left(\dfrac{180^\circ}{n}\right),\quad s = 2R\sin\left(\dfrac{180^\circ}{n}\right)$ | $R$ circumradius, $r$ apothem, $s$ side ($\text{mm}$) |
| **Circular arc sagitta** | $h = R - \sqrt{R^2 - (c/2)^2}$ | $h$ sagitta, $R$ radius, $c$ chord ($\text{mm}$) |
| **Polar array increment (full circle)** | $\Delta\theta = \dfrac{360^\circ}{N}$ | $N$ item count (dimensionless) |
| **Polar array increment (open arc)** | $\Delta\theta = \dfrac{\Delta\theta_{\text{fill}}}{N - 1}$ | $\Delta\theta_{\text{fill}} < 360^\circ$ ($^\circ$) |
| **Adjacent bolt-hole chord** | $c_{\text{adj}} = 2 R_{\text{pcd}}\sin\left(\dfrac{\Delta\theta}{2}\right)$ | $R_{\text{pcd}} = \text{PCD}/2$ ($\text{mm}$) |
| **Chamfer Distance-Angle ($90^\circ$ corner)** | $D_2 = D_1\tan\theta,\quad L_{\text{ch}} = \dfrac{D_1}{\cos\theta}$ | $D_1, D_2$ setbacks, $L_{\text{ch}}$ bevel ($\text{mm}$) |
| **Viewport paper length** | $L_{\text{paper}} = L_{\text{model}} \times \text{RF}$ | $\text{RF} = L_{\text{paper}} / L_{\text{model}}$ (dimensionless) |
| **Model Space text height (non-annotative)** | $h_{\text{model}} = \dfrac{h_{\text{paper}}}{\text{RF}}$ | $h_{\text{paper}}$ printed height ($\text{mm}$) |

## Appendix B. Board Traps

1. **Scaling Model Space geometry:** Never scale a part in Model Space to fit a title block; always draw at $1:1$ and scale only inside Paper Space viewports.
2. **Plotting "Fit to Paper":** Selecting "Fit to Paper" on a Paper Space layout introduces an arbitrary scale factor (e.g., $1:1.043$) that makes physical scale measurements on the printed sheet invalid. Always plot layouts at $1:1$.
3. **Inscribed vs. Circumscribed hexagon:** Bolt heads and nuts are specified **across flats ($F$)**, which requires **Circumscribed (`C`)** with radius $r = F/2$. Picking Inscribed (`I`) shrinks the nut by $13.4\%$.
4. **Nearest OSNAP left running:** Keeping `Nearest` turned on in running OSNAP pulls lines slightly off exact endpoints and leaves microscopic gaps that break hatching and 3D extrusion.
5. **Window vs. Crossing for `STRETCH`:** Dragging left-to-right (blue Window) inside `STRETCH` moves whole objects instead of stretching edges. `STRETCH` requires a right-to-left green Crossing window.
6. **Layer `0` for blocks:** Geometry inside a block definition must reside on Layer `0` with `ByLayer` properties; drawing block internals on a named layer locks their color and linetype permanently on insertion.
7. **Drawing on `Defpoints`:** `Defpoints` is an auto-generated non-plotting layer for dimension definition points. Any part geometry placed on it will vanish on printed PDFs.
8. **Hard-coded object overrides:** Changing an object's color or linetype directly in the Properties palette instead of moving it to the proper layer (`ByLayer`) breaks CTB plotting and layer management.
9. **Overriding dimension text:** Typing a fake number into a dimension to hide a modeling error leaves the underlying CAD and CNC geometry wrong. Fix the geometry and keep `DIMASSOC = 2`.
10. **Spline used for circular fillets:** NURBS splines cannot be exported as circular `G02`/`G03` CNC arcs or dimensioned with a true radius `R`. Use `ARC` or `FILLET` for circular blends.
11. **XREF Attach circular loops:** Using `Attach` instead of `Overlay` for background floor plans or grids propagates nested files and triggers circular-reference warnings in multi-discipline teams.
12. **Metric vs. inch leading zero in `DIMSTYLE`:** Under ASME Y14.5, metric dimensions keep the leading zero (`0.50`) while inch dimensions suppress it (`.50`).

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapters / Clauses | Pack Sections |
|---|---|---|
| Bethune, *Engineering Graphics with AutoCAD 2023* | Ch. 1–2 (Workspace, WCS/UCS, coordinates, OSNAP) | Section 1, Worked Example 1 |
| Bethune, *Engineering Graphics with AutoCAD 2023*; Giesecke Ch. 4 | Ch. 3 (Primitives, polylines, polygons, arcs, splines) | Section 2, Worked Example 2 |
| Bethune, *Engineering Graphics with AutoCAD 2023*; Omura Ch. 4, 6 | Ch. 4 (Selection, modify transforms, fillet/chamfer, arrays) | Section 3, Worked Example 3 |
| Omura & Benton, *Mastering AutoCAD 2021*; ASME Y14.2; ISO 128; ISO 13567 | Ch. 5 (Layers, `ByLayer`, Freeze/Lock, `LTSCALE`) | Section 4 |
| Bethune Ch. 6–7; Omura Ch. 7, 10–12; ASME Y14.2, Y14.5 | Hatching (`ANSI31`–`ANSI37`), text, `DIMSTYLE`, multileaders, tables | Section 5 |
| Omura Ch. 4, 13, 15, 18; Bethune Ch. 8 | Static/dynamic blocks, Layer `0`, attributes, XREFs | Section 6 |
| Omura Ch. 8, 16; ISO 5455, ISO 5457 | Model vs. Paper Space, viewports, annotative scaling, CTB/STB | Section 7, Worked Example 4 |

### Figure Specifications (`Images/`)

All seven figures are generated as `.webp` files in `Images/` ready to place into `Machine Design, Materials and Shop Practice (MDSP)/Computer-Aided Drafting/Images/`:

| Filename | Section | Content & Drawing Specification |
|---|---|---|
| `cad2d-01-coordinates-and-osnap.webp` | Section 1.2 | (a) WCS origin, rotated local UCS on edge $P_3 P_4$, and Worked Example 1 mixed-coordinate bracket path; (b) standard running OSNAP markers on a machined plate |
| `cad2d-02-primitives-and-polygons.webp` | Section 2.2 | (a) Single closed `PLINE` vs. separate `LINE` segments and NURBS `SPLINE` with control polygon; (b) `POLYGON` Inscribed ($R$) vs. Circumscribed ($r$) hexagon for M24 nut |
| `cad2d-03-modify-transforms-and-arrays.webp` | Section 3.3 | (a) Window (L-to-R) vs. Crossing (R-to-L) selection for `STRETCH`; (b) `FILLET` ($R$) vs. `CHAMFER` ($8\text{ mm} \times 30^\circ$); (c) Worked Example 3 6-hole bolt-circle polar array ($\text{PCD} = 160\text{ mm}$) |
| `cad2d-04-layer-stack-and-bylayer.webp` | Section 4.3 | (a) Exploded CAD layer stack mapping ASME Y14.2 / ISO 128 line types; (b) `ByLayer` discipline vs. hard-coded object overrides |
| `cad2d-05-dimstyle-and-hatch-anatomy.webp` | Section 5.3 | (a) Annotated `DIMSTYLE` geometry (origin offset, extension overshoot, arrowhead, text gap); (b) standard material hatch patterns (`ANSI31`, `ANSI32`, `ANSI33`, `ANSI37`) |
| `cad2d-06-blocks-and-xref-hierarchy.webp` | Section 6.3 | (a) Layer `0` chameleon property inheritance on target layers; (b) XREF Attach (nested propagation) vs. Overlay (safe against circular loops) |
| `cad2d-07-model-vs-paper-space-viewports.webp` | Section 7.3 | (a) Model Space ($1:1$ pump skid and seal detail); (b) ISO A3 Paper Space layout ($420 \times 297\text{ mm}$) with locked $1:5$ and $2:1$ viewports and title block |
