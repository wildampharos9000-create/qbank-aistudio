---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Engineering Drawing
topic: "Projections, sections & working drawings"
subtopic:
  - Projection Theory
  - View Alignment & Visibility
  - Auxiliary Views
  - Descriptive Geometry
  - Intersections and Developments
  - Sectioning Fundamentals
  - Types of Sections
  - Special Conventions
  - Axonometric Projection
  - Oblique Projection
  - Perspective Projection
  - Dimensioning Rules
  - Threaded Fasteners & Symbols
  - Working Drawings
concepts:
  - orthographic projection and glass box unfolding
  - 45-degree miter line and principal view alignment
  - normal, inclined and oblique surfaces
  - primary and secondary auxiliary views
  - descriptive geometry true length, slope and bearing
  - cutting-plane intersections and sheet-metal developments
  - full, half, offset, broken-out, revolved and removed sections
  - unhatched shafts, fasteners, ribs and webs
  - isometric, dimetric, trimetric, cavalier, cabinet and perspective projections
  - chain vs baseline dimensioning and tolerance stack-up
  - ISO metric and Unified screw thread representations and callouts
  - surface texture and AWS welding symbols
  - detail drawings, assembly drawings, balloons and bill of materials
sources:
  - "Giesecke et al., Technical Drawing with Engineering Graphics, 15th ed., Ch. 6-14"
  - "French, Vierck & Foster, Engineering Drawing and Graphic Technology, 14th ed., Ch. 6-15"
  - "ASME Y14.3, Y14.5, Y14.6, B1.1, B46.1; ISO 128, ISO 129, ISO 1302, ISO 2553, ISO 5456, ISO 6410; AWS A2.4"
  - "Budynas & Nisbett, Shigley's Mechanical Engineering Design, 11th ed., Ch. 8 (Screws, Fasteners)"
status: unread
board-subject: MD
tags:
  - engineering-drawing
  - reading-pack
semester: 1st Year - 2nd Semester
needs:
  - "[[Engineering drawing & standards]]"
---
# Projections, sections and working drawings

> [!abstract] Overview
> - **Section 1** extends the first-angle and third-angle quadrants from [[Engineering drawing & standards]] into multiview projection theory, the 45-degree miter line, view selection rules, surface classification, and visibility conventions (Worked Example 1).
> - **Section 2** constructs primary and secondary auxiliary views for inclined and oblique faces, and derives true length, slope, and bearing using descriptive geometry (Worked Example 2).
> - **Section 3** covers lines of intersection between solids and sheet-metal flat-pattern developments using parallel-line, radial-line, and triangulation methods (Worked Example 3).
> - **Section 4** develops sectional views (full, half, offset, broken-out, revolved, removed, aligned) and high-yield special conventions such as unhatched webs, shafts, and fasteners.
> - **Section 5** compares axonometric (isometric, dimetric, trimetric), oblique (cavalier, cabinet), and perspective pictorials along with their exact foreshortening factors (Worked Example 4).
> - **Section 6** lays out ASME Y14.5 and ISO 129 dimensioning rules, hole callout symbols, and chain versus baseline tolerance stack-up (Worked Example 5).
> - **Section 7** covers detailed, schematic, and simplified screw thread representations, ISO metric and Unified thread callouts, surface texture symbols, and AWS welding symbol anatomy (Worked Example 6).
> - **Section 8** assembles detail drawings, sectioned assembly drawings, balloons, bills of materials, and revision control into a complete production working drawing package.
> - **Section 9** provides eight folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Giesecke et al., *Technical Drawing with Engineering Graphics* (15th ed., Chapters 6 to 14), cited as *(Giesecke Ch. n)*; French, Vierck & Foster, *Engineering Drawing and Graphic Technology* (14th ed., Chapters 6 to 15), cited as *(French Ch. n)*; Budynas & Nisbett, *Shigley's Mechanical Engineering Design* (11th ed., Chapter 8), cited as *(Shigley Ch. 8)*; and drafting standards cited directly by number (ASME Y14.3, Y14.5, Y14.6, B1.1, B46.1; ISO 128, ISO 129, ISO 1302, ISO 2553, ISO 5456, ISO 6410; AWS A2.4).

**How to read this pack.** Sections 1, 4, 6, 7, and 8 combine drafting standards with geometric rules tested directly as conceptual questions. Sections 1, 2, 3, 5, 6, and 7 also contain short trigonometric and arithmetic worked examples (foreshortened lengths, true length and grade, conical flat-pattern sector angles, pictorial scale factors, tolerance stack-up, and thread tap-drill sizes).

**Assumed background.** Sheet layouts, scales, the Alphabet of Lines, line precedence, first-angle vs. third-angle projection symbols, and basic limits and tolerances from [[Engineering drawing & standards]]. CAD layer workflows live in [[2D CAD fundamentals]]; parametric solid modeling continues in [[3D parametric & assembly modeling]]; full ISO 286 fits live in [[Tolerances and Manufacturing Allowances]]; bolt stress design lives in [[Screws and Fasteners]]; weld sizing lives in [[Welded Joints]]; and sheet-metal bend allowance physics lives in [[Sheet Metal Forming Processes]].

## 1. Multiview orthographic projection, view alignment and visibility

A milled steel bracket has height, width, and depth, yet a shop print lies flat on a workbench. In [[Engineering drawing & standards]], you saw how first-angle (ISO) and third-angle (ASME) quadrants separate the front, top, and side views without overlap. Here we construct those views accurately so every hole, chamfer, and step aligns to the millimeter across the sheet. If the top view drifts sideways from the front view by even a few millimeters, a machinist reading across views misidentifies which boss carries which drilled hole. *(Giesecke Ch. 6; ASME Y14.3)*

### 1.1 Parallel projection theory and the glass box

Projection begins with three elements: the **observer** (station point), the **object**, and the **plane of projection**. In **perspective projection**, visual rays converge to a finite eye point, so distant edges shrink with distance. In **orthographic projection**, the observer stands at infinity so all projectors are **parallel to each other** and **perpendicular ($90^\circ$) to the projection plane**. Because projectors never diverge, any edge parallel to the projection plane appears at **true length**, and any flat face parallel to the plane appears at **true size and shape**. *(French Ch. 5; ISO 5456-2)*

> [!info] Orthographic Projection
> **Orthographic projection** is a parallel projection system in which all lines of sight (projectors) strike the projection plane at $90^\circ$.
>
> Placing the part inside a six-sided transparent **glass box** and projecting perpendicularly onto its walls produces the six principal views (front, top, bottom, right side, left side, rear). Unfolding the box along hinge lines lays the views flat onto one sheet.
>
> *(ASME Y14.3; Giesecke Ch. 6)*

### 1.2 Shared dimensions and the 45-degree miter line

Every three-dimensional object has three mutually perpendicular principal dimensions: **width** (left to right), **height** (bottom to top), and **depth** (front to back). No single orthographic view can display all three at once; each principal view shows **exactly two dimensions**:
- **Front view:** width and height (depth is hidden along the line of sight).
- **Top view:** width and depth (aligned vertically with the front view; shares **width**).
- **Right-side (or left-side) view:** depth and height (aligned horizontally with the front view; shares **height**).

Because the top view and right-side view both show **depth**, every depth feature must transfer identically between them. Drafters transfer depth using a **$45^\circ$ miter line** drawn from the intersection of the extended horizontal and vertical projection boundaries between the top and side views. Horizontal projectors from the top view strike the $45^\circ$ miter line and turn vertically downward into the right-side view. This keeps exact 1:1 depth alignment without measuring twice with a scale. *(Giesecke Ch. 6; French Ch. 6)*

![[ed2-01-multiview-miter-and-surfaces.webp|480]]
*Third-angle multiview alignment showing shared principal dimensions (width, height, depth), depth transfer via the 45-degree miter line, and normal versus inclined surface projections. Based on ASME Y14.3 and Giesecke Ch. 6.*

> [!tip] Quick fact
> **Three-view alignment rule:** Front and Top views align **vertically** (same width). Front and Side views align **horizontally** (same height). Top and Side views share **depth**, transferred through a **$45^\circ$ miter line** or dividers.

### 1.3 View selection and surface classification

Most mechanical parts do not need all six views. A drawing should contain **only the minimum number of views required to define the part completely**, with no redundant views:
- **One-view drawing:** Uniform-thickness sheet parts (gaskets, shims) with thickness given in a note, or symmetrical turned shafts whose circular cross-section is designated by diameter symbols ($\varnothing$).
- **Two-view drawing:** Symmetrical cylindrical or prismatic parts (flanges, bushings, gear blanks) where the third view would repeat information already visible in the other two.
- **Three-view drawing:** Asymmetric brackets, housings, and machined blocks requiring front, top, and one side view.

Select the **front view** first by choosing the orientation that shows the **most characteristic contour** (best shape description), has the **fewest hidden lines**, places the **longest dimension horizontally** for sheet stability, and matches the part's natural operating position when practical. *(ASME Y14.3; Giesecke Ch. 6)*

Every flat face on a machined part falls into one of three geometric classes relative to the three principal projection planes:

| Surface Class | Orientation to Principal Planes | Appearance in Three Principal Views |
|---|---|---|
| **Normal surface** | Parallel to one principal plane and perpendicular to the other two | **True size and shape** in one view; **edge (line)** in the other two views |
| **Inclined surface** | Perpendicular to one principal plane and tilted to the other two | **Edge (line)** in one view; **foreshortened** (similar shape, smaller area) in the other two views |
| **Oblique surface** | Tilted to all three principal planes (not perpendicular to any) | **Foreshortened** in all three principal views; never appears as an edge or true shape in principal views |

*(Giesecke Ch. 6; French Ch. 6)*

### 1.4 Visibility rules and hidden-line junctions

When multiple edges overlap along a line of sight, apply the **precedence of lines** established in [[Engineering drawing & standards]] (visible > hidden > centerline). Beyond precedence, clean multiview reading depends on three visibility practices:
1. **Hidden-line junctions:** Dashes must **touch** at corners (forming an L or T) and where a hidden line starts from a visible outline. When a hidden line crosses a visible line or another hidden line without intersecting it physically, leave a **clear gap** where they cross.
2. **Fillet and round runouts:** A rounded edge between two surfaces creates no sharp corner, so no visible line is drawn at the theoretical intersection unless a **conventional runout** curve is needed to indicate where a rib or boss blends into a curved wall.
3. **Limiting elements:** The outermost silhouette of a cylinder or sphere projects as a solid visible line in side elevation even though no sharp corner exists on the curved surface. *(ASME Y14.2; Giesecke Ch. 6)*

> [!example] Worked Example 1. Foreshortened Projections of an Inclined Bracket Face
> **Problem.** A machined steel bracket has an inclined mounting face of true length $L = 80.0\text{ mm}$ along its slope and width $W = 50.0\text{ mm}$ (depth perpendicular to the front view). The face appears as a straight edge in the front view inclined at $\theta = 35^\circ$ from the horizontal. A circular mounting hole of diameter $d = 20.0\text{ mm}$ is drilled perpendicular to the inclined face. Compute (a) the projected length of the inclined face in the top view, (b) its projected height in the right-side view, and (c) the major and minor axes of the elliptical hole projection in the top and right-side views. *(Standard projection exercise based on Giesecke Ch. 6)*
>
> **Basis.** Orthographic projection multiplies lengths along the tilt direction by $\cos\theta$ (onto the horizontal plane) and $\sin\theta$ (onto the profile plane). Dimensions parallel to the hinge line remain true length.
>
> **Step 1. Projected face length in the top view**
> $$L_{\text{top}} = L \cos\theta$$
> $L_{\text{top}} = (80.0\text{ mm}) \cos(35^\circ) = (80.0\text{ mm})(0.81915) = 65.53\text{ mm}$
>
> **Step 2. Projected face height in the right-side view**
> $$L_{\text{side}} = L \sin\theta$$
> $L_{\text{side}} = (80.0\text{ mm}) \sin(35^\circ) = (80.0\text{ mm})(0.57358) = 45.89\text{ mm}$
>
> Check by Pythagoras: $\sqrt{(65.532\text{ mm})^2 + (45.886\text{ mm})^2} = 80.00\text{ mm}$ (verified).
>
> **Step 3. Projected ellipse axes of the $\varnothing 20.0\text{ mm}$ hole**
> Along the depth axis (parallel to both horizontal and profile projection planes), the circle is unforeshortened, so the major axis equals $d = 20.00\text{ mm}$ in both views. Along the tilted axis:
> $$b_{\text{top}} = d \cos\theta$$
> $b_{\text{top}} = (20.0\text{ mm}) \cos(35^\circ) = 16.38\text{ mm}$
> $$b_{\text{side}} = d \sin\theta$$
> $b_{\text{side}} = (20.0\text{ mm}) \sin(35^\circ) = 11.47\text{ mm}$
>
> > [!success] Answer
> > **(a)** $L_{\text{top}} = 65.53\text{ mm}$; **(b)** $L_{\text{side}} = 45.89\text{ mm}$; **(c)** Top view ellipse: $20.00\text{ mm} \times 16.38\text{ mm}$; Right-side view ellipse: $20.00\text{ mm} \times 11.47\text{ mm}$.

## 2. Auxiliary views and descriptive geometry

Worked Example 1 shows the practical problem with inclined faces: a $\varnothing 20.0\text{ mm}$ circular hole drilled into a $35^\circ$ pad projects as an ellipse in both the top and side views, and its distance from the pad edge is foreshortened. A machinist cannot lay out a circular bolt pattern or verify true hole spacing from foreshortened ellipses. **Auxiliary views** solve this by introducing an extra projection plane parallel to the inclined or oblique face so the shop sees true size, true angles, and true circles. *(Giesecke Ch. 8; French Ch. 8)*

### 2.1 Primary auxiliary views

A **primary auxiliary view** is projected directly from one of the three principal views onto an auxiliary plane perpendicular to that principal plane and **parallel to the edge view of the inclined surface**. Depending on which principal view shows the inclined face as an edge, the primary auxiliary is classified by the shared dimension transferred into it:
- **Depth auxiliary view:** Projected from the **front view** (where the face appears as an edge); **depth** distances ($d_1, d_2$) are transferred from the top or side view across the folding line.
- **Height auxiliary view:** Projected from the **top view**; **height** distances are transferred from the front or side view.
- **Width auxiliary view:** Projected from the **side view**; **width** distances are transferred from the front or top view.

To construct a primary auxiliary view cleanly:
1. Identify the principal view that shows the inclined surface as a **straight edge**.
2. Draw a **folding line** (reference plane line, e.g., `F/1`) parallel to that edge view.
3. Draw projectors from every corner of the inclined edge **perpendicular ($90^\circ$) to the folding line**.
4. Transfer the matching shared dimension (depth, height, or width) from the **adjacent-but-one view** (measured from its folding line, e.g., `H/F`) along each projector into the auxiliary view.

In industrial practice, drafters almost always draw a **partial auxiliary view** showing only the inclined feature itself (terminated with a short break line) rather than projecting the entire part, which would appear badly distorted. *(ASME Y14.3; Giesecke Ch. 8)*

> [!info] Primary vs. Secondary Auxiliary View
> A **primary auxiliary view** is projected from a principal view onto a plane perpendicular to one principal plane; it displays the **true size and shape of an inclined surface**.
>
> A **secondary (successive) auxiliary view** is projected from a primary auxiliary view onto a plane oblique to all three principal planes; it displays the **true size and shape of an oblique surface**.
>
> *(Giesecke Ch. 8; French Ch. 8)*

![[ed2-02-auxiliary-view-and-true-length.webp|480]]
*(a) Construction of a primary depth auxiliary view using folding lines H/F and F/1 to transfer depths d1 and d2 and recover a true circular bore; (b) descriptive geometry true-length, slope, and bearing construction for Worked Example 2. Based on Giesecke Ch. 8 and French Ch. 9.*

### 2.2 Secondary auxiliary views for oblique surfaces

An **oblique surface** is tilted to all three principal planes, so it never appears as an edge in the front, top, or side views. Recovering its true size and shape requires a strict two-step chain:
1. **Find a True Length (TL) line on the oblique plane.** Either locate an existing edge parallel to a principal plane, or draw a horizontal line across the face in the front view and project it to the top view (where it appears in true length).
2. **Primary auxiliary view (Edge View):** Place folding line `H/1` **perpendicular** to that TL line. Looking straight down the TL line turns the line into a **point view (PV)** and projects the entire oblique plane as an **edge view (EV)**.
3. **Secondary auxiliary view (True Size):** Place folding line `1/2` **parallel** to the edge view in view 1. Project perpendicular to `1/2` and transfer distances from the adjacent-but-one view (top view) to obtain the **true size and shape** of the oblique plane. *(French Ch. 9; Giesecke Ch. 8)*

> [!tip] Quick fact
> **Four-step descriptive geometry chain:** Any view projected **parallel** to a line gives its **True Length (TL)**. A view projected **perpendicular** to a TL line gives its **Point View (PV)**. Any plane containing a PV line appears as an **Edge View (EV)**. A view projected **parallel** to an EV shows the plane's **True Size and Shape (TS)**.

### 2.3 Descriptive geometry: true length, slope, bearing and dihedral angle

In piping, structural steel, and sheet-metal chute design, lines and planes often run diagonally in 3D space. **Descriptive geometry** solves their exact lengths and angles graphically (by auxiliary views or revolution) and analytically (by right-triangle projection):
- **Bearing (azimuth):** The compass angle of a line measured strictly in the **top (horizontal) view** from North or South toward East or West (e.g., $\text{N } 53.1^\circ \text{ E}$). Elevation never affects bearing.
- **True Length ($TL$):** For a 3D segment with plan projection length $H = \sqrt{\Delta x^2 + \Delta y^2}$ and vertical elevation difference $\Delta z$, the true length is the hypotenuse of the vertical right triangle:
  $$TL = \sqrt{H^2 + \Delta z^2} = \sqrt{\Delta x^2 + \Delta y^2 + \Delta z^2}$$
- **True Slope Angle ($\alpha$) and Percent Grade:** Measured only in an **elevation view** (an auxiliary view projected from the top view) where the line appears in true length:
  $$\tan\alpha = \frac{\Delta z}{H} \qquad \text{Percent Grade} = \frac{\Delta z}{H} \times 100\%$$
- **Dihedral angle** (true angle between two intersecting planes, such as two bent chute walls): Project a view showing the **line of intersection** between the two planes as a **point view (PV)**. Both planes appear as edges in that view, and the angle between those two edges is the true dihedral angle. *(French Ch. 9; Giesecke Ch. 8)*

> [!example] Worked Example 2. True Length, Slope Angle, Grade and Bearing of an Oblique Conduit
> **Problem.** A rigid steel conduit runs straight from point $A(0, 0, 0)$ to point $B(4.0\text{ m East}, 3.0\text{ m North}, 2.5\text{ m Up})$ inside a pump house. Using descriptive geometry relations, determine (a) its horizontal plan-view length $H$, (b) its true length $TL$, (c) its true slope angle $\alpha$ and percent grade, and (d) its compass bearing. *(Standard descriptive geometry problem based on French Ch. 9)*
>
> **Basis.** $x$ = East, $y$ = North, $z$ = vertical elevation; $H = \sqrt{\Delta x^2 + \Delta y^2}$; $TL = \sqrt{H^2 + \Delta z^2}$; $\tan\alpha = \Delta z / H$.
>
> **Step 1. Horizontal plan-view length $H$**
> $$H = \sqrt{\Delta x^2 + \Delta y^2}$$
> $H = \sqrt{(4.0\text{ m})^2 + (3.0\text{ m})^2} = \sqrt{16.0 + 9.0}\text{ m} = 5.00\text{ m}$
>
> **Step 2. True length $TL$ (auxiliary elevation parallel to plan view)**
> $$TL = \sqrt{H^2 + \Delta z^2}$$
> $TL = \sqrt{(5.00\text{ m})^2 + (2.50\text{ m})^2} = \sqrt{25.00 + 6.25}\text{ m} = \sqrt{31.25}\text{ m} = 5.59\text{ m}$
>
> **Step 3. True slope angle $\alpha$ and percent grade**
> $$\alpha = \arctan\left(\frac{\Delta z}{H}\right)$$
> $\alpha = \arctan\left(\frac{2.50\text{ m}}{5.00\text{ m}}\right) = \arctan(0.500) = 26.57^\circ$
> $$\text{Grade} = \frac{\Delta z}{H} \times 100\%$$
> $\text{Grade} = \frac{2.50\text{ m}}{5.00\text{ m}} \times 100\% = 50.0\%$
>
> **Step 4. Compass bearing (measured in the horizontal top view from North toward East)**
> $$\beta = \arctan\left(\frac{\Delta x}{\Delta y}\right)$$
> $\beta = \arctan\left(\frac{4.0\text{ m}}{3.0\text{ m}}\right) = \arctan(1.3333) = 53.13^\circ \implies \text{N } 53.13^\circ \text{ E}$
>
> > [!success] Answer
> > **(a)** $H = 5.00\text{ m}$; **(b)** $TL = 5.59\text{ m}$; **(c)** $\alpha = 26.57^\circ$ ($50.0\%$ grade); **(d)** Bearing $\text{N } 53.13^\circ \text{ E}$.

## 3. Intersections and sheet-metal developments

When a circular exhaust branch welds onto a larger cylindrical header, or when an HVAC fabricator rolls a flat galvanized steel sheet into a conical hopper reducer, the shop needs two pieces of geometry before cutting metal: the **line of intersection** where the two surfaces meet, and the **development** (flat pattern) obtained by unrolling the 3D surface onto a flat plane without stretching or tearing. Cutting a rough pattern and trimming it by trial wastes sheet stock and creates ragged weld gaps. *(Giesecke Ch. 13; French Ch. 10)*

### 3.1 Lines of intersection (cutting-plane method)

Two intersecting surfaces meet along a 3D curve (or set of straight segments for two prisms) called the **line of intersection**. To locate it across multiview projections, pass a series of imaginary **cutting planes** through both solids so that each plane cuts simple geometric profiles (straight lines or circles) on both surfaces simultaneously:
- **Prism intersecting prism:** Pass planes parallel to the edges of both prisms; each plane finds where one prism's edge pierces the face of the other (**piercing points**). Connect piercing points on the same face with straight lines.
- **Cylinder intersecting cylinder (tee or lateral branch):** Pass cutting planes parallel to the axes of both cylinders. Each plane cuts two straight **elements** (generator lines) on each cylinder; where matching elements cross in the front view is a point on the curved line of intersection. Join the points with a smooth French curve or spline, and distinguish the visible front half from the hidden back half. *(French Ch. 10; Giesecke Ch. 13)*

### 3.2 Developable vs. non-developable surfaces and layout methods

Not every 3D surface can be unrolled flat without distortion:
- **Developable surfaces (single-curved and polyhedral):** Prisms, cylinders, pyramids, cones, and convolutes. Consecutive straight-line generators lie in the same plane, so the surface unfolds flat with **zero stretching**.
- **Non-developable surfaces (double-curved and warped):** Spheres, tori, paraboloids, and helicoids. No flat sheet can fold into them without plastic stretching (as in deep drawing; see [[Sheet Metal Forming Processes]]). Sheet shops approximate them by dividing the surface into narrow flat strips called **gores** (meridian strips, like orange peels) or **zones** (horizontal frustum bands). *(Giesecke Ch. 13)*

> [!info] Sheet-Metal Development (Stretchout)
> A **development** is the complete flat-pattern layout of a 3D sheet-metal surface unfolded onto a plane at true size. The baseline along which the perimeter is laid out is called the **stretchout line**.
>
> Standard shop practice places the **seam at the shortest element** to minimize weld length and distortion, and draws the pattern **inside-up** so fold lines face the fabricator during bending.
>
> *(Giesecke Ch. 13; French Ch. 10)*

Three geometric methods handle every developable sheet-metal part:

| Development Method | Applicable Solids | Key Construction & Formulas |
|---|---|---|
| **Parallel-line development** | Right and oblique **prisms** and **cylinders** | Lay out a straight stretchout line equal to the true perimeter ($L = \pi D$ for a right cylinder), divide into equal elements (typically 12 or 24), and transfer true element heights perpendicular to the stretchout line. |
| **Radial-line development** | Right and oblique **pyramids** and **cones** (and their frustums) | Strike arcs centered at the cone apex using true **slant heights** ($s = \sqrt{r^2 + h^2}$). For a right circular cone, the sector angle is $\theta = 360^\circ (r / s)$. |
| **Triangulation** | **Transition pieces** (e.g., square-to-round or rectangular-to-round ducts) and warped approximations | Break the surface into adjacent flat triangles, find the **true length** of every side and diagonal via a true-length diagram, and lay out the triangles side by side in sequence. |

*(Giesecke Ch. 13; French Ch. 10)*

> [!tip] Quick fact
> **Sector angle of a right circular cone:** When a right circular cone of base radius $r$ and slant height $s$ unrolls flat, its base circumference $2\pi r$ becomes an arc of radius $s$, so the central angle is $\theta = 360^\circ \left(\frac{r}{s}\right) = 2\pi \left(\frac{r}{s}\right)\text{ rad}$. For a **frustum**, extend the sides to the virtual apex first so both $s_1$ and $s_2$ share the same center and the same angle $\theta$.

![[ed2-03-cone-cylinder-developments.webp|480]]
*(a) Parallel-line development of a truncated right circular cylinder showing the stretchout length L = pi D and sinusoidal cut curve with seam at the shortest element; (b) radial-line development of the conical frustum reducer in Worked Example 3. Based on Giesecke Ch. 13.*

In actual shop fabrication, the geometric flat pattern is adjusted by adding **seam and hem allowances** along joining edges and subtracting or adding **bend allowance** at sharp sheet folds (covered in [[Sheet Metal Forming Processes]]). *(Giesecke Ch. 13)*

> [!example] Worked Example 3. Flat-Pattern Development of a Conical Sheet-Metal Reducer
> **Problem.** A galvanized sheet-metal hopper reducer is a frustum of a right circular cone with base diameter $D_1 = 300\text{ mm}$, top diameter $D_2 = 150\text{ mm}$, and vertical height $h = 200\text{ mm}$. Neglecting seam allowance, compute (a) the outer and inner development radii $s_1$ and $s_2$, (b) the central sector angle $\theta$ in degrees, (c) the outer chord width needed on the flat blank, and (d) the net sheet-metal surface area $A_{\text{lat}}$. *(Standard development problem based on Giesecke Ch. 13)*
>
> **Basis.** Similar right triangles from the virtual apex give full cone height $H_{\text{full}} = h R_1 / (R_1 - R_2)$; $s = \sqrt{R^2 + H^2}$; $\theta = 360^\circ (R_1 / s_1)$; $A_{\text{lat}} = \pi (R_1 + R_2)(s_1 - s_2)$.
>
> **Step 1. Base and top radii and virtual apex heights**
> $R_1 = \frac{300\text{ mm}}{2} = 150.0\text{ mm} \qquad R_2 = \frac{150\text{ mm}}{2} = 75.0\text{ mm}$
> $$H_{\text{full}} = \frac{h R_1}{R_1 - R_2}$$
> $H_{\text{full}} = \frac{(200\text{ mm})(150.0\text{ mm})}{150.0\text{ mm} - 75.0\text{ mm}} = \frac{30{,}000}{75.0}\text{ mm} = 400.0\text{ mm}$
> $H_{\text{top}} = H_{\text{full}} - h = 400.0\text{ mm} - 200.0\text{ mm} = 200.0\text{ mm}$
>
> **Step 2. Outer and inner development slant radii ($s_1, s_2$)**
> $$s_1 = \sqrt{R_1^2 + H_{\text{full}}^2}$$
> $s_1 = \sqrt{(150.0\text{ mm})^2 + (400.0\text{ mm})^2} = \sqrt{22{,}500 + 160{,}000}\text{ mm} = \sqrt{182{,}500}\text{ mm} = 427.20\text{ mm}$
> $$s_2 = \sqrt{R_2^2 + H_{\text{top}}^2}$$
> $s_2 = \sqrt{(75.0\text{ mm})^2 + (200.0\text{ mm})^2} = \sqrt{5{,}625 + 40{,}000}\text{ mm} = \sqrt{45{,}625}\text{ mm} = 213.60\text{ mm}$
>
> Frustum slant width: $\Delta s = s_1 - s_2 = 427.20\text{ mm} - 213.60\text{ mm} = 213.60\text{ mm}$.
>
> **Step 3. Central sector angle $\theta$ and outer arc verification**
> $$\theta = 360^\circ \left(\frac{R_1}{s_1}\right)$$
> $\theta = 360^\circ \left(\frac{150.0\text{ mm}}{427.200\text{ mm}}\right) = 126.40^\circ$
>
> Verification: outer arc length $= s_1 \theta_{\text{rad}} = (427.200\text{ mm})(126.4044^\circ \times \pi / 180^\circ) = 942.48\text{ mm} = \pi (300\text{ mm})$ (exact match).
>
> **Step 4. Outer chord width and net blank area**
> $$c_{\text{outer}} = 2 s_1 \sin\left(\frac{\theta}{2}\right)$$
> $c_{\text{outer}} = 2(427.200\text{ mm}) \sin(63.202^\circ) = (854.400\text{ mm})(0.89260) = 762.64\text{ mm}$
> $$A_{\text{lat}} = \pi (R_1 + R_2)\Delta s$$
> $A_{\text{lat}} = \pi (150.0\text{ mm} + 75.0\text{ mm})(213.600\text{ mm}) = 150{,}985\text{ mm}^2 = 0.1510\text{ m}^2$
>
> > [!success] Answer
> > **(a)** $s_1 = 427.20\text{ mm}$, $s_2 = 213.60\text{ mm}$; **(b)** $\theta = 126.40^\circ$; **(c)** $c_{\text{outer}} = 762.64\text{ mm}$; **(d)** $A_{\text{lat}} = 150{,}985\text{ mm}^2$ ($0.1510\text{ m}^2$).

## 4. Sectional views and special drawing conventions

A cast-iron centrifugal pump casing or a stepped gearbox housing holds internal oil galleries, counterbored bearing seats, and threaded bosses. In an ordinary exterior multiview drawing, those hidden surfaces pile up into a dense tangle of dashed lines that cannot be dimensioned clearly. A **sectional view** slices the part open with an imaginary **cutting plane**, removes the near half, and exposes the interior walls as crisp solid visible lines. *(ASME Y14.3; Giesecke Ch. 7)*

### 4.1 Cutting-plane lines and section lining (hatching)

Two graphical elements define every section:
1. **Cutting-plane line:** A thick phantom or heavy dashed line (from the Alphabet of Lines in [[Engineering drawing & standards]]) drawn across the adjacent view to show where the imaginary cut passes. Perpendicular arrows at each end point in the **direction of sight** (looking toward the remaining half), labelled with matching capital letters (`A-A`, `B-B`) when more than one section appears or when the section is not in direct projection.[^cutting-plane-iso]
2. **Section lining (hatching):** Thin continuous lines drawn across every surface physically touched by the cutting plane (hollow bores and air cavities remain blank white).
   - **Standard angle:** **$45^\circ$** to the horizontal (or $30^\circ$ / $60^\circ$ if a $45^\circ$ hatch would run parallel or perpendicular to a main outline of the part).
   - **Spacing:** Uniformly spaced **$1.5\text{ mm}$ to $3.0\text{ mm}$** apart depending on part area (never crowding or leaving wide blank stripes).
   - **Adjacent mating parts in assemblies:** Always reverse the hatch direction ($+45^\circ$ vs. $-45^\circ$) for two touching parts, and change angle ($30^\circ$ or $60^\circ$) or spacing when three or more parts meet.
   - **Material symbols vs. general hatching:** Historic drafting tables assign distinct hatch patterns by material (evenly spaced $45^\circ$ lines for cast iron and general use; paired lines for steel; alternating solid and dashed lines for bronze/brass; solid black fill for thin gaskets and structural sheets). Modern ASME Y14.3 uses the **general cast-iron $45^\circ$ hatch** on single-part detail drawings and specifies the exact alloy in the title block. *(ASME Y14.3; ISO 128-50; Giesecke Ch. 7)*

> [!tip] Quick fact
> **Visible lines behind the cutting plane:** A sectional view shows all visible edges lying **behind** the cutting plane, not just the cut face. **Hidden lines** are normally **omitted** in sectional views because the section's whole purpose is to replace hidden lines with visible geometry (include a hidden line only if it is strictly required for clarity or dimensioning).

### 4.2 Types of sectional views

Select the section type that exposes internal geometry with the fewest cuts and cleanest layout:

| Section Type | Cutting-Plane Geometry | Where Used & Key Drawing Rule |
|---|---|---|
| **Full section** | Straight plane passing completely through the part (usually on the main centerline) | General housings, valves, and asymmetric hollow parts. Replaces an entire exterior view. |
| **Half section** | Two planes at $90^\circ$ removing **one quarter** of the part | **Symmetrical parts** (pulleys, flywheels, bushings). Shows exterior on one half and interior on the other; a **centerline** (never a solid visible line) separates the two halves, and hidden lines are omitted on the exterior half. |
| **Offset section** | Stepped cutting plane bending at $90^\circ$ to pass through staggered holes or bosses | Castings and plates with off-axis features. **Never draw a visible line at the bend** where the cutting plane changes direction. |
| **Broken-out section** | Partial local cutaway bounded by an irregular freehand **short-break line** | Exposing one localized feature (a blind keyway, tapped hole, or oil passage) without redrawing a whole view. Uses **no cutting-plane line**. |
| **Revolved section** | Plane cuts perpendicular to a bar, spoke, or arm; cross-section is rotated $90^\circ$ **in place** | Constant or gradually varying cross-sections (wheel spokes, crane hooks, structural beams). |
| **Removed section** | Same as a revolved section, but placed **elsewhere on the sheet** and labelled (`SECTION A-A`) | Used when the parent view is too crowded, when multiple cross-sections along a varying shaft are needed, or when the section is drawn at an enlarged scale. |
| **Aligned section** | Angled cutting plane that bends to pass through off-axis holes, ribs, or spokes, then **rotates** them into alignment | Circular flanges with odd numbers of holes (e.g., 3 or 5 bolt holes) or odd spokes; rotation removes foreshortened distortion and keeps visual symmetry. |

*(ASME Y14.3; Giesecke Ch. 7; French Ch. 7)*

![[ed2-04-section-types-and-conventions.webp|480]]
*Sectional view conventions: (a) half section divided by a centerline with hidden lines omitted on the exterior half; (b) offset section showing no visible line at the cutting-plane bends; (c) thin web or rib left unhatched longitudinally; (d) conventional S-breaks for solid and hollow cylindrical parts. Based on ASME Y14.3 and Giesecke Ch. 7.*

### 4.3 Special conventions: unhatched features and conventional breaks

Strict literal projection occasionally produces a misleading drawing. Standards deliberately override literal geometry in three high-yield board-exam cases:

1. **Features NEVER section-lined when cut longitudinally along their axis:**
   - **Solid shafts, axles, pins, keys, rivets, bolts, nuts, studs, washers, set screws, ball and roller bearings, and gear teeth.** Hatching a solid shaft or bolt in an assembly section wastes drafting time and hides its external profile (stepped shoulders, threads, keyways). If cut *transversely* (perpendicular to the axis), they *are* hatched normally.
   - **Thin webs, ribs, lugs, and wheel spokes** cut parallel to their flat face. Hatching a thin reinforcing rib across a bracket makes it look like a massive solid cast block instead of a thin stiffener (Figure 4c). *(ASME Y14.3; Giesecke Ch. 7)*
2. **Aligned features (foreshortening violation):** On a 3-spoke handwheel or a flange with 3 equally spaced bolt holes, literal projection places two spokes at an angle so they look shorter than the vertical spoke. Rotate the angled feature into the cutting plane so the section reads symmetrically at true radius.
3. **Conventional breaks:** Long uniform bars, shafts, and pipes are shortened to fit the drawing sheet using standard break profiles: an **S-curve break** for solid round shafts, a **double S-curve break** exposing the bore for hollow pipes/tubes (Figure 4d), a **jagged zigzag** for wood, and a freehand **short-break line** for rectangular bars. The true uncut length is always written on the dimension line. *(ASME Y14.3; French Ch. 7)*

> [!tip] Quick fact
> **Top sectioning board trap:** When a cutting plane passes lengthwise through a **shaft, bolt, nut, pin, key, rivet, gear tooth, spoke, or thin rib/web**, leave it **unhatched**. In an **offset section**, draw **no line** where the cutting plane bends at $90^\circ$.

## 5. Pictorial projections: axonometric, oblique and perspective

Multiview orthographic drawings give exact dimensions to machinists, yet an assembly technician, client, or maintenance crew often needs a single three-dimensional picture to recognize how a valve body or bracket sits in space. **Pictorial drawings** show three faces of an object in one view. Because a 3D solid is flattened onto a 2D page, every pictorial system trades true measurement on at least one axis for visual readability. *(Giesecke Ch. 10; French Ch. 11)*

### 5.1 Axonometric projection (isometric, dimetric, trimetric)

**Axonometric projection** is still an **orthographic projection** (parallel projectors striking the plane at $90^\circ$), except the object is **tilted** so all three principal axes appear in a single view. Because all three axes are inclined to the projection plane, edges along them are foreshortened:
- **Isometric projection:** All three principal axes make equal angles with the projection plane ($35^\circ 16'$, or $\arcsin(1/\sqrt{3})$), appearing **$120^\circ$ apart** on the paper (one vertical axis and two receding axes at **$30^\circ$ above the horizontal**). Every isometric edge is foreshortened by the exact geometric ratio:
  $$k_{\text{iso}} = \sqrt{\frac{2}{3}} \approx 0.8165 \quad (\approx 81.65\%)$$
- **Isometric projection vs. Isometric drawing (critical distinction):** Laying off $81.65\%$ on every edge requires a special isometric scale. To save time, engineers make an **isometric drawing** instead: they keep the exact $30^\circ / 30^\circ / 90^\circ$ axes but lay off **full $100\%$ true lengths** along all three isometric axes. The resulting isometric drawing has identical shape to a true isometric projection, only enlarged by a linear factor of:
  $$\frac{1}{k_{\text{iso}}} = \sqrt{\frac{3}{2}} \approx 1.2247 \quad (22.47\%\text{ larger})$$
- **Dimetric projection:** Two axes make equal angles with the projection plane and share the same foreshortening scale; the third axis has a different scale.
- **Trimetric projection:** All three axes make different angles with the projection plane, which produces three distinct foreshortening scales. *(Giesecke Ch. 10; ISO 5456-3)*

**Isometric construction rules:**
- **Non-isometric lines** (edges not parallel to the three principal axes, such as chamfered ramps or pyramids) are **never** measured directly along their length; construct them by plotting their endpoints using coordinate offsets along the three isometric axes (**box method**).
- **Isometric circles:** A circle lying on any isometric face projects as an **isometric ellipse** (commonly drawn with the **four-center approximation** inside an isometric rhombus). For any cylinder, the **major axis** of the ellipse always runs **perpendicular** to the cylinder centerline, and the **minor axis** runs **along** the cylinder centerline. *(Giesecke Ch. 10; French Ch. 11)*

### 5.2 Oblique projection (cavalier, cabinet, general)

In **oblique projection**, projectors are parallel to each other but strike the projection plane at an **oblique angle other than $90^\circ$**. The object is placed with its **front face parallel to the projection plane**, so the front face appears in **exact true size and shape** (circles on the front face draw as true circles with a compass, not ellipses). Receding depth edges are drawn at a convenient receding angle (typically $30^\circ$ or $45^\circ$):
- **Cavalier oblique:** Projectors strike the plane at $45^\circ$, so receding depth edges are drawn at **full scale ($1:1$)**. Because our eyes expect depth to shorten, cavalier drawings look visually stretched.
- **Cabinet oblique:** Projectors strike the plane at $\arctan(2) \approx 63.43^\circ$, so receding depth edges are drawn at **half scale ($1:2$)**. Cabinet oblique looks far more natural and is the standard choice for furniture, cabinets, and circular machine parts.
- **General oblique:** Receding scale lies between $1/2$ and $1$ (often $3/4$).

**Two rules for orienting an oblique drawing:** (1) Place the face with the most **circles, arcs, or irregular contours parallel to the front plane** so they draw true shape; (2) place the **longest dimension parallel to the front plane** to minimize receding distortion. *(Giesecke Ch. 10; French Ch. 11)*

### 5.3 Perspective projection

In **perspective projection**, visual rays converge to a finite **station point** (the observer's eye). Parallel receding lines converge to **vanishing points (VPs)** lying on the eye-level **horizon line (HL)**:
- **One-point (parallel) perspective:** Front face is parallel to the picture plane; depth lines converge to a single central vanishing point.
- **Two-point (angular) perspective:** Vertical edges remain vertical; left and right horizontal edges converge to two vanishing points ($VP_L, VP_R$) on the horizon line.
- **Three-point perspective:** Object is tilted so even vertical edges converge toward a third zenith or nadir vanishing point (used for tall buildings).

Perspective delivers the most natural photographic appearance, yet because scale shrinks continuously with distance, perspective views are **never used as dimensioned shop drawings**. *(Giesecke Ch. 10; ISO 5456-4)*

| Pictorial System | Projector Geometry | Front Face | Receding Depth Scale | Primary Engineering Use |
|---|---|---|---|---|
| **Isometric drawing** | Parallel, $90^\circ$ to plane (tilted object) | Foreshortened (circles become ellipses) | Full ($1:1$) on $30^\circ$ axes (true projection is $0.8165$) | General mechanical assemblies, piping isometrics, exploded views |
| **Cavalier oblique** | Parallel, $45^\circ$ to plane | **True size & shape** (true circles) | Full ($1:1$) along $30^\circ$ or $45^\circ$ | Quick sketching of short cylindrical parts |
| **Cabinet oblique** | Parallel, $63.43^\circ$ to plane | **True size & shape** (true circles) | **Half ($1:2$)** along $30^\circ$ or $45^\circ$ | Circular/irregular front faces with realistic depth look |
| **Perspective** | **Converging** to station point | True only in 1-point | Continuously shrinking to VPs | Architectural, product design, and presentation renderings |

*(Giesecke Ch. 10; French Ch. 11)*

![[ed2-05-pictorial-projections-comparison.webp|480]]
*Comparison of the same bored block in (a) isometric drawing (30-degree axes, isometric ellipse), (b) oblique projection showing true front circle with cabinet (1/2 depth) versus cavalier (full depth) receding edges, and (c) two-point perspective converging to vanishing points on the horizon line. Based on Giesecke Ch. 10.*

> [!example] Worked Example 4. Isometric Foreshortening vs. Oblique Receding Depth
> **Problem.** A rectangular cast block measures $W = 80.0\text{ mm}$ wide, $H = 50.0\text{ mm}$ high, and $D = 40.0\text{ mm}$ deep. Compute the drawn edge lengths for (a) a **true isometric projection**, (b) a standard **isometric drawing**, (c) a **cavalier oblique** drawing, and (d) a **cabinet oblique** drawing. *(Standard pictorial exercise based on Giesecke Ch. 10)*
>
> **Basis.** True isometric scale factor $k_{\text{iso}} = \sqrt{2/3} \approx 0.8165$; isometric drawing scale $= 1:1:1$; cavalier oblique depth scale $= 1:1$; cabinet oblique depth scale $= 1:2$.
>
> **Step 1. True isometric projection edge lengths**
> $$L_{\text{proj}} = L \sqrt{\frac{2}{3}}$$
> $W_{\text{iso}} = (80.0\text{ mm})(0.81650) = 65.32\text{ mm}$
> $H_{\text{iso}} = (50.0\text{ mm})(0.81650) = 40.82\text{ mm}$
> $D_{\text{iso}} = (40.0\text{ mm})(0.81650) = 32.66\text{ mm}$
>
> **Step 2. Standard isometric drawing edge lengths (100% along isometric axes)**
> $W = 80.00\text{ mm}$, $H = 50.00\text{ mm}$, $D = 40.00\text{ mm}$ (linearly $\sqrt{3/2} = 1.2247\times$ larger than true isometric projection).
>
> **Step 3. Cavalier and Cabinet oblique edge lengths**
> Front face ($W \times H$) is parallel to the picture plane in both oblique types: $W = 80.00\text{ mm}$, $H = 50.00\text{ mm}$.
> Cavalier depth ($1:1$): $D_{\text{cav}} = (40.0\text{ mm})(1.0) = 40.00\text{ mm}$.
> Cabinet depth ($1:2$): $D_{\text{cab}} = (40.0\text{ mm})(0.5) = 20.00\text{ mm}$.
>
> > [!success] Answer
> > **(a)** True isometric projection: $65.32 \times 40.82 \times 32.66\text{ mm}$; **(b)** Isometric drawing: $80.00 \times 50.00 \times 40.00\text{ mm}$; **(c)** Cavalier oblique: $80.00 \times 50.00 \times 40.00\text{ mm}$; **(d)** Cabinet oblique: $80.00 \times 50.00 \times 20.00\text{ mm}$.

## 6. Dimensioning rules, symbols and hole callouts

Multiviews and sections tell the machinist a part's **shape**; **dimensions** tell the machinist its **size** and **feature locations**. In [[Engineering drawing & standards]], we defined limits of size, tolerance, and allowance. Here we govern where and how dimensions are placed on the views so every feature is defined once, read cleanly, and machined without accumulating avoidable tolerance errors. *(ASME Y14.5; ISO 129; Giesecke Ch. 11)*

### 6.1 Dimension elements, spacing and reading direction

Every linear dimension consists of thin **dimension lines** capped by filled **arrowheads** (standard length-to-width ratio **$3:1$**), thin **extension lines** that stop with a **$1.5\text{ mm}$ visible gap** from the object outline and extend **$3\text{ mm}$ past** the outermost arrowhead, and **leaders** inclined at $30^\circ, 45^\circ$, or $60^\circ$ whose arrowhead touches a circular outline and points radially toward its center. *(ASME Y14.5; Giesecke Ch. 11)*

Two reading-direction conventions exist:
- **Unidirectional system (ASME Y14.5 standard):** Every dimension numeral is lettered **horizontally** so the entire drawing reads from the bottom edge of the sheet.
- **Aligned system (older US and ISO alternative):** Numerals align parallel to their dimension lines and are read from the **bottom and right-hand** edges of the sheet.[^aligned-dim]

**Spacing and placement rules (ASME Y14.5):**
1. Keep the first row of dimensions at least **$10\text{ mm}$** away from the object outline, and parallel dimension rows at least **$6\text{ mm}$** apart.
2. Place **shorter dimensions inside longer overall dimensions** so dimension lines never cross extension lines.
3. **Contour rule:** Place each dimension on the view where the feature shows its **most characteristic contour** (e.g., dimension a cylinder's diameter on the rectangular side view or with $\varnothing$, and locate hole centers on the circular view).
4. **Never dimension to hidden lines.** If an internal bore or step must be dimensioned, cut a sectional view so the feature becomes a visible line.
5. **No over-dimensioning (duplication):** Give each dimension **exactly once**. If an overall or intermediate number is repeated for convenience, enclose it in parentheses as a **reference dimension**, e.g., `(110)`, which has no inspection tolerance. *(ASME Y14.5; Giesecke Ch. 11)*

### 6.2 Chain vs. baseline dimensioning and tolerance stack-up

How you arrange a string of dimensions directly controls how manufacturing errors pile up across a part:
- **Chain (continuous) dimensioning:** Dimensions run end-to-end from feature A to B, B to C, and C to D. Each link carries its own tolerance $\pm t$, so the worst-case position error of the $n$-th feature relative to the starting edge accumulates additively:
  $$T_{\text{chain}, n} = \sum_{i=1}^{n} t_i = n t$$
- **Baseline (datum / parallel) dimensioning:** Every feature is dimensioned independently from **one common datum surface**. The tolerance of any feature from the datum remains simply $\pm t$ (zero stack-up). The spacing between any two intermediate features (say C and D) has a maximum worst-case tolerance of only two links ($\pm 2t$), regardless of how many holes lie on the bar.
- **Coordinate (tabular) dimensioning:** For plates with many CNC-drilled holes, X and Y coordinates from a datum origin are listed in a table beside the view to eliminate cluttered dimension lines. *(ASME Y14.5; Giesecke Ch. 11)*

### 6.3 Standard ASME Y14.5 / ISO 129 feature symbols

Modern drawings replace wordy shop notes (`DRILL`, `CBORE`, `CSINK`, `DIA`) with standardized geometric symbols so prints stay language-independent:

| Symbol | Meaning | Example Callout | Shop Interpretation |
|---|---|---|---|
| $\varnothing$ | Diameter (full circles, holes, cylinders) | `Ø10 THRU` | Through-hole of $10\text{ mm}$ diameter |
| $R$ | Radius (arcs $< 180^\circ$, fillets, rounds) | `R6` (or `4X R6`) | Fillet radius $6\text{ mm}$ (4 places) |
| $S\varnothing$, $SR$ | Spherical diameter / spherical radius | `SR25` | Spherical surface of radius $25\text{ mm}$ |
| $\square$ | Square cross-section | `□20` | $20\text{ mm} \times 20\text{ mm}$ square shank |
| $\sqcup$ (`CBORE`) | Counterbore or spotface | `Ø10 THRU` / `CBORE Ø18 ↓ 6` | Flat-bottomed cylindrical recess $\varnothing 18\text{ mm}$, $6\text{ mm}$ deep for socket-head cap screw |
| $\vee$ (`CSINK`) | Countersink | `Ø8 THRU` / `CSINK Ø16 × 90°` | Conical recess $\varnothing 16\text{ mm}$ top diameter at $90^\circ$ included angle for flat-head screw |
| $\downarrow$ | Depth (deep) | `Ø12 ↓ 20` | Blind hole $\varnothing 12\text{ mm}$ drilled $20\text{ mm}$ deep |
| `4X` | Repetitive feature count | `4X Ø10 THRU` | Four identical $\varnothing 10\text{ mm}$ through-holes |
| `2 × 45°` | Chamfer (width $\times$ angle) | `2 × 45°` | $45^\circ$ beveled corner removing $2\text{ mm}$ along each edge |

*(ASME Y14.5; ISO 129; Giesecke Ch. 11)*

![[ed2-06-dimensioning-rules-and-callouts.webp|480]]
*(a) Chain versus baseline dimensioning on the four-hole mounting bar of Worked Example 5 showing additive tolerance stack-up; (b) ASME Y14.5 counterbore and countersink hole callouts with minimum 10 mm and 6 mm dimension spacing rules. Based on ASME Y14.5 and Giesecke Ch. 11.*

> [!tip] Quick fact
> **Diameter ($\varnothing$) vs. Radius ($R$):** Dimension **full circles and cylinders** with **diameter ($\varnothing$)**, and dimension **arcs less than $180^\circ$ (fillets, rounds)** with **radius ($R$)**. Never put $\varnothing$ on a partial fillet arc, and never put $R$ on a drilled hole.

> [!example] Worked Example 5. Tolerance Stack-Up: Chain vs. Baseline Dimensioning
> **Problem.** A steel mounting bar has four inline holes $A, B, C,$ and $D$ located nominally at $20\text{ mm}, 50\text{ mm}, 80\text{ mm},$ and $110\text{ mm}$ from the left datum edge (nominal hole-to-hole pitch is $30\text{ mm}$). Each individual dimension on the drawing carries a bilateral tolerance of $\pm 0.15\text{ mm}$. Compare the worst-case permissible limits for (a) the distance from the datum edge to hole $D$, and (b) the spacing between holes $C$ and $D$, under **chain dimensioning** versus **baseline dimensioning**. *(Standard dimensioning exercise based on ASME Y14.5 and Giesecke Ch. 11)*
>
> **Basis.** Worst-case bilateral tolerances add across every dimension in the loop: $T_{\text{loop}} = \sum |t_i|$.
>
> **Step 1. Chain dimensioning (`20 ± 0.15`, `30 ± 0.15`, `30 ± 0.15`, `30 ± 0.15`)**
> Datum-to-$D$ spans 4 chained dimensions:
> $$L_{0D,\text{chain}} = (20 + 30 + 30 + 30)\text{ mm} \pm 4(0.15\text{ mm}) = 110.00 \pm 0.60\text{ mm}$$
> Limits: $109.40\text{ mm}$ to $110.60\text{ mm}$ (total tolerance band $= 1.20\text{ mm}$).
> Spacing $C$-to-$D$ is a single direct dimension:
> $$L_{CD,\text{chain}} = 30.00 \pm 0.15\text{ mm}$$
> Limits: $29.85\text{ mm}$ to $30.15\text{ mm}$ (total band $= 0.30\text{ mm}$).
>
> **Step 2. Baseline dimensioning (`20 ± 0.15`, `50 ± 0.15`, `80 ± 0.15`, `110 ± 0.15` from datum)**
> Datum-to-$D$ is a single direct dimension:
> $$L_{0D,\text{base}} = 110.00 \pm 0.15\text{ mm}$$
> Limits: $109.85\text{ mm}$ to $110.15\text{ mm}$ (total band $= 0.30\text{ mm}$, $4\times$ tighter than chain).
> Spacing $C$-to-$D$ is the difference of two baseline dimensions ($L_{0D} - L_{0C}$):
> $$L_{CD,\text{base}} = (110.00 - 80.00)\text{ mm} \pm (0.15\text{ mm} + 0.15\text{ mm}) = 30.00 \pm 0.30\text{ mm}$$
> Limits: $29.70\text{ mm}$ to $30.30\text{ mm}$ (total band $= 0.60\text{ mm}$).
>
> > [!success] Answer
> > **(a) Datum-to-$D$:** Chain $= 110.00 \pm 0.60\text{ mm}$ (band $1.20\text{ mm}$); Baseline $= 110.00 \pm 0.15\text{ mm}$ (band $0.30\text{ mm}$). **(b) $C$-to-$D$ spacing:** Chain $= 30.00 \pm 0.15\text{ mm}$; Baseline $= 30.00 \pm 0.30\text{ mm}$.

## 7. Threaded fasteners, welding and surface finish symbols

Drawing every helical ridge on twenty M10 cap screws around a pump flange would waste hours and still fail to tell the machinist what pitch or fit class to cut. Instead, mechanical drawings use compact graphic conventions paired with standardized callout strings for **screw threads**, **surface roughness**, and **welds**. *(ASME Y14.6; ISO 6410; ASME B46.1; AWS A2.4)*

### 7.1 Screw thread terminology and representations

A **screw thread** is a helical ridge of uniform cross-section formed on a cylinder (external thread on a bolt/shaft; internal thread in a nut/tapped hole). Key geometric terms (used again in bolt stress calculations in [[Screws and Fasteners]]) are:
- **Major diameter ($d$ or $D$):** Largest diameter of the thread (nominal size).
- **Minor (root) diameter ($d_1$ or $D_1$):** Smallest diameter of the thread (controls tensile stress area and tap-drill size).
- **Pitch diameter ($d_2$ or $D_2$):** Imaginary coaxial cylinder where thread groove width equals thread ridge width.
- **Pitch ($P$):** Axial distance from a point on one thread to the corresponding point on the next thread. For Unified inch threads, $P = 1 / N$ where $N$ is threads per inch (TPI).
- **Lead ($L$):** Axial distance a nut advances in one full revolution:
  $$L = n P$$
  where $n$ is the number of starts ($n = 1$ for standard single-start fasteners, so $L = P$; $n = 2$ for double-start power screws, so $L = 2P$).
- **Thread angle:** **$60^\circ$** included V-angle for both ISO metric and Unified inch threads (fundamental triangle height $H = \frac{\sqrt{3}}{2} P \approx 0.8660 P$). *(Shigley Ch. 8, p. 412; Giesecke Ch. 12)*

Standards (ASME Y14.6 / ISO 6410) permit three graphical ways to draw screw threads:
1. **Simplified representation (industry standard):** Parallel hidden lines (for ASME) or thin continuous lines (for ISO) offset at the minor diameter inside the major-diameter outline. In end view, ISO draws the minor diameter of an external thread (or major diameter of an internal thread) as a **thin continuous three-quarter ($270^\circ$) circle** with one open quadrant.
2. **Schematic representation:** Alternating long thin lines (crests) and short thick lines (roots) drawn perpendicular to the axis. Fast to recognize on small fasteners, never used for hidden internal threads.
3. **Detailed representation:** Actual $60^\circ$ V-profile drawn along the edges. Reserved for large threads ($\varnothing \ge 25\text{ mm}$) on presentation or catalog drawings. *(ASME Y14.6; ISO 6410; Giesecke Ch. 12)*

### 7.2 Decoding ISO metric and Unified thread callouts

Every threaded feature carries a standardized callout string (right-hand is assumed unless `LH` is written):

- **ISO Metric callout (ISO 965):** `M16 × 2 - 6g`
  - `M` = ISO metric $60^\circ$ profile.
  - `16` = nominal major diameter ($16\text{ mm}$).
  - `2` = pitch in mm ($2.0\text{ mm}$; coarse pitch is often omitted, e.g., `M16`, whereas fine pitch like `M16 × 1.5` must always be written).
  - `6g` = tolerance class (number `6` = medium tolerance grade; **lowercase** `g`/`h` = **external** thread; **uppercase** `H`/`G` = **internal** thread, e.g., `6H`).
- **Unified Inch callout (ASME B1.1):** `1/2 - 13 UNC - 2B`
  - `1/2` = nominal major diameter ($0.500\text{ in.}$).
  - `13` = threads per inch ($N = 13\text{ TPI}$, so $P = 1/13\text{ in.}$).
  - `UNC` = Unified National Coarse (`UNF` = Fine, `UNEF` = Extra Fine).
  - `2B` = fit class (`1` loose, `2` general/medium, `3` close precision; **`A` = external**, **`B` = internal**).

For shop tapping of a $75\%$ thread engagement internal hole, the standard quick **tap-drill diameter** rule is:
$$D_{\text{tap, metric}} \approx d - P \qquad D_{\text{tap, inch}} \approx d - \frac{1}{\text{TPI}}$$
*(Giesecke Ch. 12; Shigley Ch. 8)*

> [!tip] Quick fact
> **Internal vs. External thread letter codes:** In **Unified** callouts, **`A` = External** (bolt) and **`B` = Internal** (nut/bore). In **ISO Metric** callouts, **lowercase (`6g`, `6h`) = External** and **uppercase (`6H`) = Internal**.

### 7.3 Surface texture and AWS welding symbols

Two additional manufacturing symbols appear on almost every mechanical working drawing:

- **Surface texture symbol (ASME B46.1 / ISO 1302):** A $60^\circ$ checkmark pointing to the surface.
  - **Open V:** Basic symbol (surface finish may be achieved by any process).
  - **Closed triangle (horizontal bar across top of V):** **Material removal by machining is required** (turning, grinding, milling).
  - **Circle inside V:** **Material removal is prohibited** (surface must remain as-cast, as-forged, or as-rolled).
  - **Roughness number above the V:** Arithmetic average roughness **$R_a$** in micrometers ($\mu\text{m}$ in SI; $\mu\text{in}$ in US customary). Lower $R_a$ means a smoother, more expensive surface (e.g., $R_a = 3.2\ \mu\text{m}$ for general machining; $0.8\ \mu\text{m}$ for bearing journals). *(ASME B46.1; ISO 1302)*
- **Welding symbol (AWS A2.4):** Built around a horizontal **reference line**, an angled **arrow** pointing to the joint, and an optional **tail** carrying the welding process (`SMAW`, `GMAW`) or specification:
  - **Arrow side vs. Other side:** Any weld symbol (fillet triangle, V-groove, square groove) drawn **BELOW** the reference line means weld on the **ARROW SIDE** of the joint. Any symbol drawn **ABOVE** the reference line means weld on the **OTHER SIDE** of the joint. Symbols on **both** sides mean weld both sides.[^iso-weld-side]
  - **Weld-all-around:** A small **circle** centered at the bend between the arrow and reference line.
  - **Field weld:** A filled **flag** at the bend indicating the weld is made on site during erection rather than in the fabrication shop.
  - **Size and length:** Weld leg size sits to the **left** of the weld symbol; weld length (and pitch for intermittent welds) sits to the **right**. For weld throat stress design, see [[Welded Joints]]. *(AWS A2.4; Giesecke Ch. 14)*

![[ed2-07-thread-representations-and-symbols.webp|480]]
*(a) External screw thread representations (simplified with ISO three-quarter end circle, schematic, and detailed); (b) ISO metric thread callout anatomy, ASME B46.1 surface texture symbols, and AWS A2.4 welding symbol placement rules. Based on ASME Y14.6, B46.1, and AWS A2.4.*

> [!example] Worked Example 6. Decoding Metric and Unified Thread Callouts and Tap-Drill Sizes
> **Problem.** A working drawing specifies two threaded features: (a) an external bolt thread `M16 × 2 - 6g` and (b) an internal tapped hole `1/2 - 13 UNC - 2B`. For each callout, identify every code field, compute the thread pitch $P$, compute the basic ISO pitch and minor diameters for (a), and find the recommended tap-drill size for an internal hole matching each thread. *(Standard fastener exercise based on ASME B1.1, ISO 965, and Giesecke Ch. 12)*
>
> **Basis.** ISO $60^\circ$ fundamental triangle height $H = \frac{\sqrt{3}}{2} P$; basic pitch diameter $d_2 = d - \frac{3}{4} H$; basic minor diameter $d_1 = d - \frac{5}{4} H$; tap drill $D_{\text{tap}} \approx d - P$.
>
> **Step 1. Decode `M16 × 2 - 6g`**
> ISO metric $60^\circ$ thread, major diameter $d = 16.0\text{ mm}$, coarse pitch $P = 2.0\text{ mm}$, single-start right-hand ($L = P = 2.0\text{ mm}$), external tolerance class `6g` (lowercase `g` = external).
> $$H = \frac{\sqrt{3}}{2} P = (0.86603)(2.0\text{ mm}) = 1.732\text{ mm}$$
> $$d_2 = d - 0.75 H = 16.0\text{ mm} - (0.75)(1.7321\text{ mm}) = 14.70\text{ mm}$$
> $$d_1 = d - 1.25 H = 16.0\text{ mm} - (1.25)(1.7321\text{ mm}) = 13.83\text{ mm}$$
> Matching internal tap drill:
> $$D_{\text{tap, metric}} \approx d - P = 16.0\text{ mm} - 2.0\text{ mm} = 14.0\text{ mm}$$
>
> **Step 2. Decode `1/2 - 13 UNC - 2B`**
> Unified inch thread, nominal major diameter $d = 0.500\text{ in.}$, $13\text{ TPI}$, Unified National Coarse (`UNC`), Class `2` medium fit, internal thread (`B` = internal), right-hand.
> $$P = \frac{1}{\text{TPI}} = \frac{1}{13\text{ in.}^{-1}} = 0.07692\text{ in.} \quad (1.954\text{ mm})$$
> $$D_{\text{tap, inch}} \approx d - \frac{1}{\text{TPI}} = 0.500\text{ in.} - 0.07692\text{ in.} = 0.4231\text{ in.}$$
> Nearest standard fractional drill bit: $27/64\text{ in.} = 0.4219\text{ in.}$ ($10.72\text{ mm}$).
>
> > [!success] Answer
> > **(a) `M16 × 2 - 6g`:** External metric, $d = 16\text{ mm}$, $P = 2.0\text{ mm}$, $d_2 = 14.70\text{ mm}$, $d_1 = 13.83\text{ mm}$, tap drill $= 14.0\text{ mm}$. **(b) `1/2 - 13 UNC - 2B`:** Internal Unified coarse, $d = 0.500\text{ in.}$, $P = 0.07692\text{ in.}$, tap drill $= 27/64\text{ in.}$ ($0.4219\text{ in.}$).

## 8. Working drawings: detail, assembly and production packages

A single part print lets a machinist turn a shaft on a lathe, yet it never shows which bronze bushing presses into the cast-iron housing, which end cap closes the bore, or how many M8 cap screws hold the assembly together. A **working drawing package** (production drawing set) combines **detail drawings**, **assembly drawings**, a **bill of materials (BOM)**, and **revision control** so a factory can fabricate, inspect, purchase, and assemble an entire machine without guesswork. *(ASME Y14.100; Giesecke Ch. 14; French Ch. 14)*

### 8.1 Detail drawings (part drawings)

A **detail drawing** provides the complete geometric and manufacturing specification for a **single component**. Modern production practice puts **one part per drawing sheet** (each with its own unique part number and title block) so parts can be routed independently to turning, milling, casting, or external vendors. A complete detail drawing contains:
- The minimum necessary orthographic, auxiliary, and sectional views.
- Complete dimensions and tolerances (size, location, and general title-block tolerances).
- Material specification (e.g., `AISI 1045 STEEL`), heat treatment or coating notes, and surface texture symbols.
- General notes (e.g., `BREAK ALL SHARP EDGES 0.5 × 45°`, `UNLESS OTHERWISE SPECIFIED FILLETS AND ROUNDS R3`). *(Giesecke Ch. 14)*

### 8.2 Assembly drawings, balloons and bill of materials

An **assembly drawing** shows every component fitted together in its **operating position**. Its purpose is assembly sequence and functional fit rather than individual part machining, which dictates four strict conventions:
1. **Use sections freely:** Full or half sections expose internal mating interfaces, while shafts, fasteners, keys, and bearings stay **unhatched** (Section 4.3) and adjacent sectioned parts use reversed $45^\circ$ hatching.
2. **Omit detail dimensions and cluttering hidden lines:** Show only **overall envelope dimensions**, **center-to-center mounting dimensions**, and critical assembly clearances or stroke limits.
3. **Numbered balloons (item callouts):** Every unique part receives a sequential integer inside a circle (**balloon**), connected by an angled leader pointing to the part's visible surface (dot if ending inside a surface, arrowhead if ending on an edge). Balloons are arranged neatly in horizontal or vertical rows outside the views with no crossing leaders.
4. **Bill of Materials (BOM / Parts List):** Placed directly above the title block (building upward in ASME Y14.1) or on a separate sheet, listing **Item Number** (matching balloons), **Part Name / Description**, **Part or Drawing Number**, **Material**, and **Quantity (QTY)** required per assembly. Standard off-the-shelf hardware (bolts, washers, bearings, O-rings) is specified directly in the BOM and needs no detail drawing. *(ASME Y14.100; Giesecke Ch. 14)*

Specialized assembly variants include **subassembly drawings** (one modular unit of a larger machine, such as a gearbox within a crane), **exploded pictorial assemblies** (isometric views with parts pulled apart along assembly centerlines for maintenance manuals and catalogs), and **installation / outline drawings** (external envelope, anchor-bolt layout, and pipe flange connections for plant layout). *(French Ch. 14)*

![[ed2-08-working-drawing-package.webp|480]]
*Complete sectioned assembly drawing of a flanged bearing housing showing unhatched shaft and cap screws, reversed hatching on adjacent parts, numbered item balloons, overall envelope dimension, Bill of Materials, Revision Block, and Title Block. Based on ASME Y14.100 and Giesecke Ch. 14.*

### 8.3 Revision control and pre-release checking

Once a working drawing is released to manufacturing, no engineer may alter a dimension on the print without formal documentation. Every post-release change passes through an **Engineering Change Order (ECO)** and is logged in the **Revision Block** (located in the upper-right corner of the sheet; see [[Engineering drawing & standards]]) with the revision letter (`A`, `B`, `C`), sheet zone coordinate (e.g., `B3`), brief description of the change, date, and approval signature. The matching revision letter is also placed in a small triangle or circle beside the changed feature on the drawing and updated in the title block (`REV: A`). *(ASME Y14.100; Giesecke Ch. 14)*

Before releasing a drawing package, a checker verifies five essentials: (1) projection symbol and units in the title block match the views; (2) every sheet carries sheet numbering (`SHEET 1 OF 4`); (3) no over-dimensioning or missing tolerances exist; (4) every BOM item number matches its balloon and quantity; and (5) mating parts have verified clearance or interference fits without geometric collisions. Automated 3D-to-2D associative views and BOM linking in modern CAD are covered next in [[3D parametric & assembly modeling]]. *(Giesecke Ch. 14)*

## 9. Self-checks

> [!question]- 1. An inclined face is perpendicular to the frontal plane and tilted at $40^\circ$ to the horizontal plane. In which principal view does it appear as an edge, and which auxiliary view gives its true size and shape?
> > [!success]- Answer
> > It appears as an **edge in the front view** (and foreshortened in the top and right-side views). A **primary depth auxiliary view** projected perpendicular to the edge in the front view gives its true size and shape by transferring depth measurements from the top or side view.

> [!question]- 2. Why does recovering the true size and shape of an **oblique surface** require a secondary auxiliary view instead of a single primary auxiliary view?
> > [!success]- Answer
> > An oblique surface is tilted to all three principal planes, so it never appears as an edge in any principal view. A **primary auxiliary view** (projected perpendicular to a true-length line on the plane) is first needed to obtain its **edge view**; a **secondary auxiliary view** projected parallel to that edge view then yields its true size and shape.

> [!question]- 3. A right circular cylinder of diameter $D = 200\text{ mm}$ is cut obliquely at the top. What is the stretchout length of its flat development, where should the seam be placed, and what shape does the oblique cut form on the flat pattern?
> > [!success]- Answer
> > Stretchout length $L = \pi D = 200\pi \approx 628.3\text{ mm}$. Place the seam along the **shortest element** to minimize weld length. The oblique elliptical cut unrolls into a **smooth sinusoidal curve**.

> [!question]- 4. A cutting plane passes lengthwise along the centerline of a bolted flanged coupling, slicing through the cast-iron flange, a thin stiffening web, the steel shaft, a rectangular key, and four M12 bolts. Which parts are hatched in the sectional view?
> > [!success]- Answer
> > **Only the cast-iron flange body** is hatched. The thin stiffening web, solid shaft, key, and M12 bolts are all cut longitudinally along their axes and must be left **unhatched** by ASME Y14.3 / ISO 128 convention.

> [!question]- 5. In an offset section, the cutting plane makes two $90^\circ$ bends to pass through three staggered holes. Should vertical visible lines be drawn in the sectional view where the cutting plane bends?
> > [!success]- Answer
> > **No.** Bends in an offset cutting plane are purely imaginary changes of plane, not physical edges on the object, so no visible line is drawn at the bend locations.

> [!question]- 6. How does a standard **isometric drawing** differ in size from a **true isometric projection**, and why is a **cabinet oblique** preferred over a **cavalier oblique** for a deep block with a front bore?
> > [!success]- Answer
> > A true isometric projection foreshortens all three axes by $\sqrt{2/3} \approx 0.8165$, whereas an isometric drawing uses full $100\%$ lengths along the $30^\circ$ axes (making it $\sqrt{3/2} \approx 1.2247\times$ larger linearly). Cabinet oblique draws the front bore as a true circle and cuts receding depth to **half scale ($1:2$)**, avoiding the visually elongated distortion of full-scale ($1:1$) cavalier oblique.

> [!question]- 7. A thread callout reads `3/4 - 16 UNF - 3A`. Is this an internal or external thread, is it coarse or fine, and what is its pitch in inches?
> > [!success]- Answer
> > **External** (`A` = external), **Unified National Fine** (`UNF`), precision Class 3 fit, nominal diameter $0.750\text{ in.}$, and pitch $P = 1/16 = 0.0625\text{ in.}$

> [!question]- 8. On an AWS A2.4 welding symbol, a $6\text{ mm}$ fillet weld triangle sits **above** the horizontal reference line. Which side of the joint receives the weld?
> > [!success]- Answer
> > The **other side** (the side opposite the arrow tip). In AWS A2.4, symbols **below** the reference line designate the **arrow side**, and symbols **above** designate the **other side**.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Auxiliary Views, True Length and Slope
- **Spot it:** Inclined or oblique strut, pipe, or mounting face; asks for foreshortened length, true length $TL$, slope angle, percent grade, or compass bearing.
- **3-Minute Steps:**
  1. Compute horizontal plan length $H = \sqrt{\Delta x^2 + \Delta y^2}$ from the top view.
  2. Compute $TL = \sqrt{H^2 + \Delta z^2}$.
  3. Compute slope angle $\alpha = \arctan(\Delta z / H)$ and percent grade $= (\Delta z / H) \times 100\%$.
  4. For bearing, use only $\Delta x$ and $\Delta y$ in the top view: $\beta = \arctan(|\Delta x / \Delta y|)$ from North or South.
- **Traps & conventions:** Never divide $\Delta z$ by $TL$ for slope or grade (grade is rise over **horizontal run** $H$, not hypotenuse $TL$). Bearing never depends on elevation $\Delta z$.
- **Sanity check:** $TL$ must strictly exceed both $H$ and $\Delta z$; if $\Delta z = H$, slope is $45^\circ$ and grade is $100\%$.

### Pattern 2: Cone and Cylinder Sheet-Metal Developments
- **Spot it:** Sheet-metal duct, funnel, hopper, or conical frustum; asks for stretchout length, slant radius, sector angle $\theta$, or lateral blank area.
- **3-Minute Steps:**
  1. Cylinder: stretchout $L = \pi D$; place seam on shortest element.
  2. Cone frustum: find virtual apex height $H_{\text{full}} = h R_1 / (R_1 - R_2)$ and $H_{\text{top}} = H_{\text{full}} - h$.
  3. Compute $s_1 = \sqrt{R_1^2 + H_{\text{full}}^2}$ and $s_2 = \sqrt{R_2^2 + H_{\text{top}}^2}$.
  4. Sector angle $\theta = 360^\circ (R_1 / s_1)$; lateral area $A = \pi (R_1 + R_2)(s_1 - s_2)$.
- **Traps & conventions:** Do not plug diameter $D_1$ into $R_1 / s_1$ without halving it (using $D_1 / s_1$ doubles the sector angle). Use the **slant height** $s_1$ rather than the vertical height $H_{\text{full}}$.
- **Sanity check:** $\theta$ must always be strictly less than $360^\circ$ (since $R_1 < s_1$); outer arc $s_1 \theta_{\text{rad}}$ must equal $\pi D_1$.

### Pattern 3: Sectional View Rules and Unhatched Elements
- **Spot it:** Conceptual MCQ asking which part stays unhatched, which line divides a half section, or whether offset bends show visible lines.
- **3-Minute Steps:**
  1. Longitudinal cut through solid fasteners, shafts, keys, pins, bearings, gear teeth, spokes, or thin ribs/webs $\to$ **do not hatch**.
  2. Half section $\to$ **centerline** divides exterior and interior halves; omit hidden lines on exterior half.
  3. Offset section $\to$ **no line** at $90^\circ$ cutting-plane bends.
  4. Adjacent touching parts in assembly $\to$ **reverse $45^\circ$ hatch direction**.
- **Traps & conventions:** Shafts and bolts *are* hatched if cut **transversely** (cross-section), only left unhatched when cut **longitudinally**.
- **Sanity check:** Ask whether hatching the feature would make a thin rib look like a solid wall or hide a standard fastener's profile.

### Pattern 4: Pictorial Projection Identification and Scale Factors
- **Spot it:** Asks for isometric axes angles, foreshortening factor, cabinet vs. cavalier scale, or which pictorial keeps front circles true.
- **3-Minute Steps:**
  1. Isometric axes: $120^\circ$ apart ($30^\circ$ from horizontal); true projection scale $= \sqrt{2/3} \approx 0.8165$; isometric drawing $= 100\%$ ($1.2247\times$ larger).
  2. Oblique: front face is **true size** (true circles); **Cavalier** $= 1:1$ depth ($45^\circ$ projectors); **Cabinet** $= 1:2$ depth ($63.43^\circ$ projectors).
  3. Perspective: converging projectors to vanishing points on horizon line; never scaled for shop prints.
- **Traps & conventions:** Do not confuse **isometric projection** ($0.8165\times$) with **isometric drawing** ($1.00\times$). Do not confuse **cavalier** (full depth) with **cabinet** (half depth).
- **Sanity check:** Cabinet depth is always half of cavalier depth.

### Pattern 5: Thread Callouts, Tap Drill, Tolerance Stack-Up and Welding Symbols
- **Spot it:** `M16 × 2 - 6g`, `1/2 - 13 UNC - 2B`, chain vs. baseline bar tolerances, or AWS weld symbol above/below line.
- **3-Minute Steps:**
  1. Thread external vs. internal: Unified `A` = external, `B` = internal; Metric lowercase (`6g`) = external, uppercase (`6H`) = internal.
  2. Pitch and tap drill: Metric $P$ given in mm, $D_{\text{tap}} \approx d - P$; Unified $P = 1/\text{TPI}$, $D_{\text{tap}} \approx d - 1/\text{TPI}$.
  3. Stack-up: Chain $= n t$; Baseline from datum $= t$; Baseline between two features $= 2t$.
  4. AWS weld symbol: **below** reference line = **arrow side**; **above** = **other side**.
- **Traps & conventions:** In AWS A2.4, "arrow side" is **below** the line (counterintuitive if guessed from memory). For double-start threads, lead $L = 2P$, not $P$.
- **Sanity check:** Tap drill must always be slightly **smaller** than nominal major diameter $d$ (roughly $85\%$ to $90\%$ of $d$).

## Appendix A. Formula Sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| Orthographic foreshortening (inclined by $\theta$) | $L_{\text{top}} = L\cos\theta$, $L_{\text{side}} = L\sin\theta$ | $L$: true length (mm); $\theta$: tilt from horizontal |
| Descriptive geometry plan length & true length | $H = \sqrt{\Delta x^2 + \Delta y^2}$, $TL = \sqrt{H^2 + \Delta z^2}$ | $\Delta x, \Delta y, \Delta z$: coordinate differences (m or mm) |
| Slope angle & percent grade | $\tan\alpha = \Delta z / H$, $\text{Grade} = (\Delta z / H)\times 100\%$ | $\alpha$: true slope angle (deg); $H$: plan length |
| Cylinder development stretchout | $L = \pi D$ | $D$: cylinder diameter (mm) |
| Right cone frustum apex height | $H_{\text{full}} = h R_1 / (R_1 - R_2)$ | $h$: frustum height; $R_1, R_2$: base & top radii (mm) |
| Cone slant height & sector angle | $s = \sqrt{R^2 + H^2}$, $\theta = 360^\circ (R_1 / s_1)$ | $s_1$: outer slant radius (mm); $\theta$: sector angle (deg) |
| Cone frustum lateral area & outer chord | $A_{\text{lat}} = \pi (R_1 + R_2)(s_1 - s_2)$, $c = 2 s_1 \sin(\theta/2)$ | $A_{\text{lat}}$: net blank area ($\text{mm}^2$); $c$: chord (mm) |
| Isometric foreshortening & drawing ratio | $k_{\text{iso}} = \sqrt{2/3} \approx 0.8165$, $1/k_{\text{iso}} = \sqrt{3/2} \approx 1.2247$ | Dimensionless linear ratios |
| Oblique receding depth | $D_{\text{cav}} = D$, $D_{\text{cab}} = 0.5 D$ | $D$: true depth (mm) |
| Worst-case tolerance stack-up | Chain: $T_n = n t$; Baseline (datum): $t$; Baseline (A to B): $2t$ | $t$: single-dimension bilateral tolerance (mm) |
| Screw thread lead & pitch | $L = n P$; Unified $P = 1/\text{TPI}$ | $n$: number of starts; $P$: pitch (mm or in.) |
| ISO $60^\circ$ thread basic diameters | $H = \frac{\sqrt{3}}{2} P$, $d_2 = d - 0.75 H$, $d_1 = d - 1.25 H$ | $d$: major, $d_2$: pitch, $d_1$: minor diameter (mm) |
| Quick $75\%$ tap-drill size | Metric: $D_{\text{tap}} \approx d - P$; Unified: $D_{\text{tap}} \approx d - 1/\text{TPI}$ | $D_{\text{tap}}$: tap drill diameter (mm or in.) |

## Appendix B. Board Traps

1. **Inclined vs. oblique surface confusion:** An inclined surface appears as an edge in **one** principal view (needs a primary auxiliary); an oblique surface never appears as an edge in any principal view (needs a secondary auxiliary).
2. **Grade calculated over true length instead of plan length:** Percent grade is $\Delta z / H \times 100\%$, never $\Delta z / TL \times 100\%$.
3. **Forgetting to extend a cone frustum to its virtual apex:** Radial-line development arcs must swing from the full cone apex ($s_1$ and $s_2$), never from the frustum's vertical height $h$.
4. **Using diameter instead of radius in the cone sector formula:** $\theta = 360^\circ (R_1 / s_1)$, not $360^\circ (D_1 / s_1)$.
5. **Hatching longitudinal shafts, bolts, keys, or thin webs:** By ASME Y14.3 and ISO 128, these stay unhatched when cut along their axis; hatch them only in transverse cross-sections.
6. **Drawing a visible line at an offset-section bend:** Offset cutting-plane steps never produce a line in the sectional view.
7. **Dividing a half section with a solid visible line:** Always separate the exterior and sectioned halves with a **centerline**, and omit hidden lines on the exterior half.
8. **Confusing isometric projection with isometric drawing:** True isometric projection scales edges by $0.8165$; an isometric drawing uses full $1:1$ lengths on the $30^\circ$ axes ($1.2247\times$ larger).
9. **Swapping cavalier and cabinet oblique:** Cavalier uses full ($1:1$) receding depth; **cabinet** cuts receding depth in **half ($1:2$)** for visual realism.
10. **Dimensioning to hidden lines or duplicating dimensions:** Never dimension to a hidden line (cut a section instead), and mark any repeated convenience number in parentheses as a reference dimension `(110)`.
11. **Using $R$ on a full hole or $\varnothing$ on a fillet arc:** Full circles and holes take $\varnothing$; partial arcs $< 180^\circ$ take $R$.
12. **Mixing up thread internal/external letters:** Unified `A` = external, `B` = internal; ISO Metric lowercase (`6g`) = external, uppercase (`6H`) = internal.
13. **Reversing AWS A2.4 welding symbol sides:** **Below** the reference line = **arrow side**; **above** the reference line = **other side**.
14. **Putting machining detail dimensions on an assembly drawing:** Assembly drawings show envelope and mounting dimensions plus numbered balloons tied to the BOM; individual manufacturing dimensions belong strictly on detail drawings.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapters / Clauses | Pack Sections |
|---|---|---|
| Giesecke et al., *Technical Drawing with Engineering Graphics* (15th ed.) | Ch. 6–8, 10–14 | Sections 1–8, Worked Examples 1–6 |
| French, Vierck & Foster, *Engineering Drawing and Graphic Technology* (14th ed.) | Ch. 5–11, 14 | Sections 1–5, 8, Worked Examples 2–3 |
| ASME Y14.3; ISO 5456-2, ISO 128-50 | Multiviews, auxiliary views, sections, special conventions | Sections 1, 2, 4 |
| ISO 5456-3, ISO 5456-4 | Axonometric, oblique, and perspective projections | Section 5, Worked Example 4 |
| ASME Y14.5; ISO 129 | Dimensioning rules, symbols, chain vs. baseline stack-up | Section 6, Worked Example 5 |
| ASME Y14.6, B1.1, B46.1; ISO 6410, ISO 965, ISO 1302; AWS A2.4; ISO 2553 | Thread representations, callouts, surface texture, welding symbols | Section 7, Worked Example 6 |
| Budynas & Nisbett, *Shigley's Mechanical Engineering Design* (11th ed.) | Ch. 8 (Thread geometry & definitions, pp. 412–416) | Section 7 |
| ASME Y14.100 | Detail drawings, assembly drawings, BOM, revision control | Section 8 |

### Figure Specifications (`Images/`)

All eight figures are generated as `.webp` files in `Images/`:

| Filename | Section | Content & Drawing Specification |
|---|---|---|
| `ed2-01-multiview-miter-and-surfaces.webp` | Section 1.2 | Third-angle three-view alignment (Front, Top, Right-Side) with 45-degree miter-line depth transfer and normal vs. inclined surface color coding |
| `ed2-02-auxiliary-view-and-true-length.webp` | Section 2.1 | (a) Primary depth auxiliary view with folding lines H/F and F/1 transferring depths $d_1, d_2$ to recover a true circle; (b) Worked Example 2 plan bearing and true-length slope triangle |
| `ed2-03-cone-cylinder-developments.webp` | Section 3.2 | (a) Truncated right circular cylinder parallel-line development ($L = \pi D$, sinusoidal cut edge); (b) Worked Example 3 conical frustum radial-line development ($s_1 = 427.2\text{ mm}, s_2 = 213.6\text{ mm}, \theta = 126.4^\circ$) |
| `ed2-04-section-types-and-conventions.webp` | Section 4.2 | Four-panel sectional view schematic: (a) half section divided by centerline; (b) offset section with no line at bends; (c) correct unhatched rib vs. wrong hatched rib; (d) solid and hollow cylindrical S-breaks |
| `ed2-05-pictorial-projections-comparison.webp` | Section 5.3 | Side-by-side comparison of the same bored block in (a) isometric drawing ($30^\circ/30^\circ$, isometric ellipse), (b) cabinet ($1/2$ depth) vs. cavalier (full depth) oblique with true front circle, and (c) two-point perspective ($VP_L, VP_R$) |
| `ed2-06-dimensioning-rules-and-callouts.webp` | Section 6.3 | (a) Worked Example 5 chain vs. baseline tolerance stack-up on a four-hole bar; (b) ASME Y14.5 counterbore and countersink callouts with $10\text{ mm}$ and $6\text{ mm}$ spacing rules |
| `ed2-07-thread-representations-and-symbols.webp` | Section 7.3 | (a) Simplified (with ISO three-quarter end circle), schematic, and detailed external thread views; (b) `M16 × 2 - 6g` callout anatomy, ASME B46.1 surface texture symbols, and AWS A2.4 welding symbol |
| `ed2-08-working-drawing-package.webp` | Section 8.2 | Sectioned assembly drawing of a flanged bearing housing with unhatched shaft and cap screws, numbered item balloons (1–5), overall envelope dimension, Bill of Materials, Revision Block, and Title Block |

[^cutting-plane-iso]: ASME Y14.3 draws the cutting-plane line as a thick long-dash-double-short-dash (phantom) or thick evenly dashed line along its entire length, whereas ISO 128-40 draws a thin chain line with thickened ends and thickened corners at every bend. Both use perpendicular viewing arrows labelled with capital letters.

[^aligned-dim]: ASME Y14.5 specifies unidirectional dimensioning (all numbers horizontal) as the standard for mechanical engineering drawings; ISO 129 permits both aligned (read from bottom and right) and unidirectional dimensioning provided one system is used consistently on the sheet.

[^iso-weld-side]: AWS A2.4 uses a single solid horizontal reference line where **below = arrow side** and **above = other side**. ISO 2553 adds a parallel dashed identification line beside the solid reference line: symbols placed on the solid line denote the arrow side and symbols on the dashed line denote the other side (ISO 2553 System A, European practice; System B matches AWS A2.4).
