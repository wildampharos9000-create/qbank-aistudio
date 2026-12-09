---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Computer-Aided Drafting
topic: "Specialized CAD & GD&T"
subtopic:
  - Sheet metal, surface modeling & 2D drawing generation
  - GD&T & neutral data exchange
  - Sheet metal, surface modeling & 2D drawing generation - concepts & definitions
  - Sheet metal, surface modeling & 2D drawing generation - calculations & applications
  - GD&T & neutral data exchange - concepts & definitions
  - GD&T & neutral data exchange - calculations & applications
concepts:
  - sheet metal K-factor, neutral axis shift, bend allowance, bend deduction, and flat pattern
  - sheet metal features (base flange, edge flange, miter flange, hem, jog, louver, relief cuts)
  - parametric curves (Bezier, B-spline, NURBS) and surface continuity (G0, G1, G2, G3)
  - surface modeling operations (loft, boundary, sweep, knit, thicken) and zebra/curvature analysis
  - specialized 2D drawing generation (flat patterns, bend tables, weldments, cut lists, MBD/PMI)
  - ASME Y14.5-2018 3-2-1 datum reference frames, datum targets, and MMB/LMB datum shift
  - true position tolerance (57% circular zone gain), floating vs. fixed fastener formulas, and projected tolerance zones
  - composite position, profile of a surface, and ASME Y14.5 vs. ISO 1101 conventions
  - neutral CAD data exchange (STEP AP203/AP214/AP242, IGES, Parasolid, ACIS, DXF, STL, 3MF) and chordal error
sources:
  - "Planchard, Engineering Design with SolidWorks 2023, Ch. 9-12 (Drawings, Sheet Metal, Surfaces)"
  - "Tickoo, SolidWorks 2023 for Designers, 21st ed., Ch. 12-16 (Sheet Metal, Surfaces, Weldments, Drawings)"
  - "Zeid, Mastering CAD/CAM, 2nd ed., Ch. 4-5, 11 (Curves, Surfaces, CAD Data Exchange)"
  - "Cogorno, Geometric Dimensioning and Tolerancing for Mechanical Design, 3rd ed., Ch. 1-11"
  - "ASME Y14.5-2018 (Dimensioning and Tolerancing); ASME Y14.41 (Digital Product Definition Data Practices); AWS A2.4; ISO 1101; ISO 10303 (STEP)"
status: unread
board-subject: MD
tags:
  - computer-aided-drafting
  - sheet-metal-cad
  - surface-modeling
  - gdt
  - cad-data-exchange
  - reading-pack
semester: 2nd Year - 1st Semester
needs:
  - "[[3D parametric & assembly modeling]]"
  - "[[Tolerances, fits & standards]]"
---

# Specialized CAD and GD&T

> [!abstract] Overview
> - **Section 1** covers sheet metal CAD modeling from press-brake bending physics: neutral axis shift, K-factor, Bend Allowance ($BA$), Outside Setback ($OSSB$), Bend Deduction ($BD$), relief cuts, and developed flat-pattern length (Worked Example 1).
> - **Section 2** builds on the surface-model preview in [[3D parametric & assembly modeling]] to develop parametric curves (Bezier, B-spline, NURBS), geometric continuity ($G^0$ to $G^3$), surface creation operations, and visual inspection tools (Worked Example 2).
> - **Section 3** extends associative drawing generation into specialized fabrication prints: 1:1 flat patterns with bend tables, structural weldment cut lists, AWS A2.4 welding symbols, and Model-Based Definition (MBD) with semantic PMI.
> - **Section 4** expands the shop-floor GD&T introduction in [[Tolerances, fits & standards]] into ASME Y14.5-2018 datum mechanics: 3-2-1 Datum Reference Frames, datum targets for rough castings, and pattern-wide datum shift under MMB/LMB (Worked Example 3).
> - **Section 5** derives true position tolerancing, the 57.1% area gain over coordinate boxes, floating and fixed fastener formulas, projected tolerance zones `(P)`, composite position, profile controls, and ASME Y14.5 vs. ISO 1101 conventions (Worked Examples 4 and 5).
> - **Section 6** covers neutral CAD data exchange across vendors (`STEP AP242`, `IGES`, `Parasolid`, `DXF`, `STL`, `3MF`), direct vs. neutral translator scaling, model healing, and STL chordal tessellation error (Worked Example 6).
> - **Section 7** integrates specialized CAD modeling, GD&T allocation, and neutral file release into a single design-to-manufacturing digital thread.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** David C. Planchard, *Engineering Design with SolidWorks 2023* (Chapters 9 to 12), cited as *(Planchard Ch. n)*; Sham Tickoo, *SolidWorks 2023 for Designers* (21st ed., Chapters 12 to 16), cited as *(Tickoo Ch. n)*; Ibrahim Zeid, *Mastering CAD/CAM* (2nd ed., Chapters 4, 5, and 11), cited as *(Zeid Ch. n)*; Gene R. Cogorno, *Geometric Dimensioning and Tolerancing for Mechanical Design* (3rd ed., Chapters 1 to 11), cited as *(Cogorno Ch. n)*; and governing standards cited directly by number (ASME Y14.5-2018, ASME Y14.41, AWS A2.4, ISO 1101, ISO 10303).

**How to read this pack.** Sections 1, 2, 4, 5, and 6 pair specialized CAD and GD&T mechanics with Python-verified worked examples (sheet-metal flat-pattern length, cubic Bezier evaluation, MMB datum shift, true position inspection, floating/fixed fastener tolerance allocation, and STL chordal error). Sections 3 and 7 focus on production drawings, welding symbols, MBD, and release workflows tested as conceptual engineering items.

**Assumed background.** Solid B-Rep modeling, feature trees, 6 rigid-body Degrees of Freedom (DOF), assembly mates, associative BOMs, and bidirectional 3D-to-2D drawings from [[3D parametric & assembly modeling]]; limits of size, MMC/LMC, allowance, Rule #1 (Envelope Principle), Feature Control Frame (FCF) anatomy, the 14 geometric characteristics, and basic MMC bonus tolerance from [[Tolerances, fits & standards]].

## 1. Sheet metal CAD: neutral axis, K-factor, bend allowance and flat patterns

When a press brake bends a flat sheet of steel into an electrical enclosure, mounting bracket, or HVAC duct flange, the punch drives the sheet into a V-die. The metal on the **outside** of the bend stretches in tension, and the metal on the **inside** of the bend compresses. Because the sheet resists compression slightly more than tension as it yields plastically, the **neutral axis** (the zero-strain layer that neither stretches nor compresses) shifts inward from the mid-plane ($0.50\,T$) toward the inside bend radius. If a designer simply adds the outside leg dimensions of a bent bracket to order laser-cut flat blanks, the finished bent part comes out too long by several millimeters per bend. Dedicated sheet metal CAD modules track uniform wall thickness $T$, inside bend radius $R$, and the shifted neutral axis so the software can unfold any 3D folded part into an exact 1:1 flat pattern. *(Planchard Ch. 11, pp. 11-1 to 11-28; Tickoo Ch. 14)*

### 1.1 Neutral axis shift, K-factor, bend allowance and bend deduction

> [!info] K-Factor ($K$)
> The **K-factor** is the dimensionless ratio of the distance from the inside bend surface to the neutral axis ($t$) divided by the total sheet material thickness ($T$).
>
> For elastic bending of a wide bar the neutral axis sits at the mid-plane ($K = 0.50$), whereas plastic press-brake bending shifts it inward to typical values between $0.30$ and $0.50$ depending on material ductility, $R/T$ ratio, and forming method (air bending, bottoming, or coining).
>
> Formula: $K = \dfrac{t}{T}$
>
> Units: dimensionless (typically $0.33$ for air-bent mild steel at $R < 2T$, up to $0.50$ for large-radius bends $R \ge 4T$)
>
> *(Planchard Ch. 11; Tickoo Ch. 14)*

Once $K$ is known, the radius of the neutral axis through the bend is $R_n = R + KT$. The arc length measured along that neutral axis through a bend angle $\theta$ (in degrees) is the **Bend Allowance ($BA$)**, which equals the exact length of flat metal consumed by the curved bend zone:

$$BA = \frac{\pi}{180}\,\theta\,(R + KT)$$

where $R$ is the inside bend radius (mm or in), $T$ is the sheet thickness (mm or in), $K$ is the K-factor, and $\theta$ is the **bend angle** (the angle through which the flange is swept from flat, not the included angle inside the bracket; for a $90^{\circ}$ bend both angles equal $90^{\circ}$). *(Planchard Ch. 11; Tickoo Ch. 14)*

> [!info] Outside Setback ($OSSB$) and Bend Deduction ($BD$)
> **Outside Setback ($OSSB$)** is the distance from the **outside mold line (apex)** where the extended outer flat faces intersect back to the tangent line where the bend arc starts.
>
> **Bend Deduction ($BD$)** is the amount subtracted from the sum of the two outside leg lengths (measured to the apex) to obtain the true flat-pattern blank length.
>
> Formulas: $OSSB = (R + T)\tan\!\left(\dfrac{\theta}{2}\right)$ and $BD = 2\,OSSB - BA$
>
> Units: mm (or in)
>
> *(Planchard Ch. 11; Tickoo Ch. 14)*

For a single bend joining two outside leg lengths $L_1$ and $L_2$ (measured to the outside mold line), the developed flat blank length $L_{\text{flat}}$ can be computed by either of two algebraically identical equations:

$$L_{\text{flat}} = (L_1 - OSSB) + (L_2 - OSSB) + BA = L_1 + L_2 - BD$$

For a multi-bend part with $m$ bends and outside segment dimensions $L_1, L_2, \dots, L_{m+1}$ (measured between outside mold lines or free edges):

$$L_{\text{flat}} = \sum_{i=1}^{m+1} L_i - \sum_{j=1}^{m} BD_j$$

*(Planchard Ch. 11; Tickoo Ch. 14)*

> [!tip] Quick fact
> - For a $90^{\circ}$ bend, $\tan(90^{\circ}/2) = \tan(45^{\circ}) = 1$, so $OSSB = R + T$ directly.
> - **Bend Allowance ($BA$) is always added** to the flat straight segments (between tangent lines); **Bend Deduction ($BD$) is always subtracted** from the outside dimensions (to the apex). Mixing the two is the most common sheet-metal calculation error.
> - Typical K-factor ranges: **soft aluminum / copper** ($0.33$ to $0.40$), **mild steel** ($0.38$ to $0.44$), **stainless steel** ($0.42$ to $0.46$). Larger $R/T$ ratios push $K$ closer to $0.50$.
> *(Planchard Ch. 11; Tickoo Ch. 14)*

![[cadspec-01-sheet-metal-bend-geometry.webp|480]]
*(a) Press-brake bend cross-section showing thickness $T$, inside bend radius $R$, inward-shifted neutral axis at $t = KT$, outside mold line (apex), and outside setback $OSSB$; (b) flat-pattern length equivalence for the U-channel in Worked Example 1. Based on Planchard Ch. 11 and Tickoo Ch. 14.*

### 1.2 Sheet metal CAD features, relief cuts and springback

Prismatic extrudes cannot unfold reliably in CAD because they do not store bend radii, neutral-axis parameters, or flat-state geometry. Sheet metal CAD workbenches use specialized parametric features tied to a single global **Sheet Metal Gauge Table**:

| Feature / Parameter | Physical Function in Fabrication | CAD Modeling Rule & Shop-Floor Purpose |
|---|---|---|
| **Base Flange / Tab** | Starting flat sheet blank of constant thickness $T$ | Establishes global thickness, default inside bend radius $R$, and K-factor for all child flanges |
| **Edge Flange / Miter Flange** | Bends a new wall along one or more linear edges | Automatically trims miter corners and maintains flange position (Material Inside, Material Outside, or Bend Outside) |
| **Hem** | Folds an exposed sheet edge $180^{\circ}$ back onto itself | Removes razor-sharp sheet edges and stiffens thin enclosure lips (Closed, Open, Tear Drop, or Rolled) |
| **Jog** | Two opposing bends creating a step offset in one operation | Offsets a mounting tab to clear an adjacent bracket without cutting and welding a separate piece |
| **Bend Relief (Rectangular, Obround, Tear)** | Small cutout slotted at the ends of a partial-width bend | Prevents the metal from tearing or puckering where a bent tab meets an unbent flat wall; minimum relief width $\ge T$ and depth $\ge R + T$ |
| **Closed Corner / Corner Relief** | Controls the gap where two perpendicular flanges meet | Leaves a controlled weld gap or circular punch relief so three-way corners do not self-intersect when unfolded |
| **Forming Tools (Louvers, Lance, Emboss)** | Stamped ventilation slots or stiffening ribs | Displayed in the folded 3D state and represented by punch centerlines or simplified outlines in the 2D flat pattern |

*(Planchard Ch. 11; Tickoo Ch. 14)*

Two shop-floor constraints govern bend radius selection:
1. **Minimum Bend Radius ($R_{\min}$):** Bending a sheet tighter than its ductility allows cracks the outer tensile fibers. Ductile mild steel typically tolerates $R_{\min} \approx 0.5T$ to $1.0T$, whereas work-hardened aluminum alloys (such as 6061-T6) require $R_{\min} \approx 2T$ to $3T$.
2. **Springback:** After the press-brake punch retracts, elastic recovery causes the flange to open back slightly (typically $1^{\circ}$ to $5^{\circ}$, higher for high-strength or stainless steels). The operator compensates by **over-bending** slightly past the target angle or by **bottoming/coining** the bend line in the die. *(Tickoo Ch. 14)*

> [!example] Worked Example 1. Sheet Metal U-Channel Flat Pattern Length
> A sheet-metal U-channel bracket is formed from $T = 2.0\ \text{mm}$ thick mild steel with two $90^{\circ}$ bends, each having an inside bend radius $R = 3.0\ \text{mm}$ and $K = 0.40$. The finished outside dimensions of the U-channel are: left flange $L_1 = 40.0\ \text{mm}$, bottom web $L_w = 100.0\ \text{mm}$, and right flange $L_2 = 40.0\ \text{mm}$ (all measured to the outside mold lines).
> (a) Calculate the neutral bend radius $R_n$, Bend Allowance ($BA$), Outside Setback ($OSSB$), and Bend Deduction ($BD$) for one bend.
> (b) Compute the developed flat blank length $L_{\text{flat}}$ using the Bend Deduction method and verify it with the Bend Allowance (flat-leg) method.
>
> **Basis:** Standard press-brake bending geometry ($R_n = R + KT$, $\theta = 90^{\circ}$ per bend, uniform thickness $T = 2.0\ \text{mm}$).
>
> **Step 1. Neutral bend radius and Bend Allowance ($BA$) per bend**
> $$R_n = R + KT = 3.0\ \text{mm} + (0.40)(2.0\ \text{mm}) = 3.80\ \text{mm}$$
> $$BA = \frac{\pi}{180}\,\theta\,R_n = \frac{\pi}{180}(90^{\circ})(3.80\ \text{mm}) = 5.9690\ \text{mm}$$
>
> **Step 2. Outside Setback ($OSSB$) and Bend Deduction ($BD$) per bend**
> $$OSSB = (R + T)\tan\!\left(\frac{90^{\circ}}{2}\right) = (3.0\ \text{mm} + 2.0\ \text{mm})\tan(45^{\circ}) = 5.0000\ \text{mm}$$
> $$BD = 2\,OSSB - BA = 2(5.0000\ \text{mm}) - 5.9690\ \text{mm} = 4.0310\ \text{mm}$$
>
> **Step 3. Developed flat blank length (Bend Deduction method)**
> $$L_{\text{flat}} = L_1 + L_w + L_2 - 2\,BD = 40.0\ \text{mm} + 100.0\ \text{mm} + 40.0\ \text{mm} - 2(4.0310\ \text{mm}) = 171.938\ \text{mm}$$
>
> **Step 4. Verification by flat straight legs plus Bend Allowances**
> $$\text{Flat flange length (each)} = L_1 - OSSB = 40.0\ \text{mm} - 5.000\ \text{mm} = 35.000\ \text{mm}$$
> $$\text{Flat web length} = L_w - 2\,OSSB = 100.0\ \text{mm} - 2(5.000\ \text{mm}) = 90.000\ \text{mm}$$
> $$L_{\text{flat}} = 35.000\ \text{mm} + 90.000\ \text{mm} + 35.000\ \text{mm} + 2(5.9690\ \text{mm}) = 171.938\ \text{mm}$$
>
> > [!success] Answer
> > (a) $R_n = 3.80\ \text{mm}$, $BA = 5.97\ \text{mm}$, $OSSB = 5.00\ \text{mm}$, and $BD = 4.03\ \text{mm}$ per bend.
> > (b) Developed flat blank length $L_{\text{flat}} = 171.94\ \text{mm}$ (both methods match identically).

## 2. Freeform surface modeling: parametric curves, NURBS and continuity

In [[3D parametric & assembly modeling]], Section 1.1 contrasted zero-thickness **surface models** with watertight **solid B-Rep models**. Prismatic mechanical parts (housings, shafts, gearboxes) are built fastest with solid extrudes and revolves. In contrast, aerodynamic fan blades, centrifugal pump volutes, automotive body panels, and injection-molded power-tool grips contain compound doubly curved geometry that cannot be defined by simple lines, circular arcs, and constant-radius fillets. **Freeform surface modeling** builds zero-thickness mathematical patches one boundary at a time, checks their smoothness across seams, and then knits or thickens those patches into a manufacturable B-Rep solid. *(Zeid Ch. 4–5, pp. 151–235; Planchard Ch. 12)*

### 2.1 Parametric curves: Bezier, B-spline and NURBS

Implicit equations such as $x^2 + y^2 = R^2$ become awkward in 3D CAD because vertical tangents have infinite slope and bounded curve segments are hard to trim. CAD kernels therefore represent every curve in **parametric form** $\mathbf{P}(u) = [x(u),\ y(u),\ z(u)]^T$ for a dimensionless parameter $u \in [0, 1]$. Four curve families form the mathematical progression behind modern CAD surfacing:

1. **Cubic Hermite Curve:** Defined by two endpoints ($\mathbf{P}_0, \mathbf{P}_1$) and two endpoint tangent vectors ($\mathbf{P}'_0, \mathbf{P}'_1$). Engineers rarely edit Hermite tangent vectors directly because their magnitude is non-intuitive to drag on screen.
2. **Bezier Curve:** Replaces abstract tangent vectors with an intuitive **control polygon** of $n + 1$ control points $\mathbf{P}_0, \mathbf{P}_1, \dots, \mathbf{P}_n$ weighted by **Bernstein polynomials** $B_{i,n}(u)$:
   $$\mathbf{P}(u) = \sum_{i=0}^{n} \binom{n}{i} u^i (1 - u)^{n-i} \mathbf{P}_i, \qquad u \in [0, 1]$$
   Key geometric properties of a Bezier curve: it **interpolates its first and last control points** ($\mathbf{P}(0) = \mathbf{P}_0$, $\mathbf{P}(1) = \mathbf{P}_n$), is **tangent to the first and last polygon legs** at the endpoints ($\mathbf{P}'(0) = n(\mathbf{P}_1 - \mathbf{P}_0)$), and stays strictly inside the **convex hull** of its control points. Its main limitation is **global control**: moving a single interior control point alters the entire curve, and adding control points raises the polynomial degree $n$.
3. **B-Spline Curve:** Splits a long curve into piecewise low-degree polynomial segments (commonly cubic, degree $p = 3$) joined at **knots** (stored in a knot vector). B-splines decouple curve degree from the number of control points and provide **local control**: dragging one control point modifies only the local neighborhood of the curve.
4. **NURBS (Non-Uniform Rational B-Spline):** The universal mathematical engine inside SolidWorks, Creo, NX, CATIA, and STEP. Adding a scalar **weight** $w_i > 0$ to each control point creates a rational (fraction of polynomials) form:
   $$\mathbf{P}(u) = \frac{\sum_{i=0}^{n} N_{i,p}(u)\, w_i\, \mathbf{P}_i}{\sum_{i=0}^{n} N_{i,p}(u)\, w_i}$$
   where $N_{i,p}(u)$ are the $p$-th degree B-spline basis functions. Because it is **rational**, a single NURBS representation captures both **exact analytic conics** (circles, ellipses, parabolas, hyperbolas, cylinders) and **arbitrary freeform splines** without approximation. *(Zeid Ch. 4; Planchard Ch. 12)*

> [!info] NURBS (Non-Uniform Rational B-Spline)
> A **NURBS** curve or surface is a piecewise rational parametric representation defined by control points, scalar weights, polynomial degree, and a non-uniform knot vector.
>
> Increasing the weight $w_i$ of a control point pulls the curve locally closer to $\mathbf{P}_i$. Setting all weights equal ($w_i = 1$) reduces a NURBS curve to an ordinary non-rational B-spline.
>
> *(Zeid Ch. 4)*

> [!tip] Quick fact
> - **Bezier curves** have **global control** and degree $n = (\text{number of control points}) - 1$.
> - **B-splines** provide **local control** at fixed low degree (typically cubic, $p = 3$).
> - **NURBS** add rational weights $w_i$ so one mathematical form represents **both exact circles/conics and freeform curves**.
> *(Zeid Ch. 4)*

### 2.2 Surface continuity ($G^0$ to $G^3$), operations and visual diagnostics

When two curved surface patches meet along a shared boundary edge, the smoothness of the transition is classified by **Geometric Continuity ($G^k$)** (which depends only on visual shape and direction) or **Parametric Continuity ($C^k$)** (which requires matching exact derivative vectors, including magnitude):

| Continuity Level | Mathematical Condition at Shared Seam | Visual & Physical Appearance | Typical Mechanical Application |
|---|---|---|---|
| **$G^0$ (Positional / Contact)** | Surfaces share boundary points ($\mathbf{P}_A = \mathbf{P}_B$) | Sharp crease or edge; light reflection jumps abruptly | Prismatic box corners, intentional styling creases |
| **$G^1$ (Tangent)** | Shared boundary plus **collinear unit tangent vectors** (matching surface normals) | Smooth to the touch, but specular highlight shows a subtle kink where curvature jumps ($0 \to 1/R$) | Standard constant-radius fillets on machined housings and brackets |
| **$G^2$ (Curvature)** | Shared tangent plus **equal curvature $\kappa = 1/\rho$** on both sides of the seam | Continuous reflection with a smooth curvature comb; no visible highlight break | Automotive Class-A body panels, airfoil/impeller blends, ergonomic grips |
| **$G^3$ (Acceleration / Torsion)** | Equal rate of change of curvature ($d\kappa/ds$) across the seam | Ultra-smooth reflection under sweeping studio lights | High-end automotive fenders, precision optical reflectors |

*(Zeid Ch. 5; Planchard Ch. 12; Tickoo Ch. 15)*

Note that parametric continuity is stricter than geometric continuity: **$C^1$ implies $G^1$**, and **$C^2$ implies $G^2$**, but a $G^1$ seam can have tangent vectors pointing in the same direction with different magnitudes (so it is $G^1$ without being $C^1$).

To build and convert freeform surfaces into solid parts, CAD systems provide a standard sequence of surfacing tools:
- **Creation:** **Extruded/Revolved Surface**, **Swept Surface** (profile along a path and guide curves), **Lofted Surface** (blending cross-sections), **Boundary Surface** (two-directional curve mesh with independent $G^1$/$G^2$ end conditions, generally cleaner than Loft for four-sided patches), and **Filled Surface** (patching an $N$-sided hole).
- **Editing & Solidification:** **Trim Surface** (cutting away excess patches using intersecting surfaces or curves), **Knit Surface** (stitching adjacent trimmed edges within a tolerance into a single watertight quilt; if the knitted quilt encloses a volume completely, the "Create Solid" option converts it directly into a B-Rep solid), and **Thicken** (offsetting an open surface quilt by uniform wall thickness $t$ to form a thin-walled solid).
- **Surface Interrogation:** **Zebra Stripes** project parallel light-and-dark reflection bands onto the CAD surface: stripes that break with an offset indicate $G^0$, stripes that meet at a sharp angle indicate $G^1$, and stripes that flow smoothly across the seam indicate $G^2$. **Curvature Combs** plot normal spikes proportional to local curvature $\kappa = 1/\rho$ so inflection points and curvature jumps appear immediately. **Draft Analysis** color-codes faces by their angle relative to a mold pull direction to verify ejection clearance for casting or injection molding. *(Planchard Ch. 12; Tickoo Ch. 15)*

![[cadspec-02-nurbs-and-surface-continuity.webp|480]]
*(a) Cubic Bezier curve from Worked Example 2 showing the four-point control polygon, convex hull, endpoint tangent along $\mathbf{P}_1 - \mathbf{P}_0$, and midpoint $\mathbf{P}(0.5)$; (b) visual comparison of $G^0$, $G^1$, and $G^2$ continuity with curvature combs. Based on Zeid Ch. 4–5 and Planchard Ch. 12.*

> [!example] Worked Example 2. Cubic Bezier Curve Evaluation and Endpoint Tangency
> A symmetric aerodynamic fairing profile is defined in the $xy$-plane by a cubic Bezier curve ($n = 3$) with control points $\mathbf{P}_0 = (0,\ 0)\ \text{mm}$, $\mathbf{P}_1 = (20,\ 40)\ \text{mm}$, $\mathbf{P}_2 = (60,\ 40)\ \text{mm}$, and $\mathbf{P}_3 = (80,\ 0)\ \text{mm}$.
> (a) Evaluate the curve coordinates $\mathbf{P}(0.5)$ at the parametric midpoint $u = 0.5$.
> (b) Compute the tangent vector $\mathbf{P}'(0.5)$ and slope $dy/dx$ at $u = 0.5$.
> (c) Compute the starting tangent vector $\mathbf{P}'(0)$ and verify that the curve leaves $\mathbf{P}_0$ tangent to the control polygon leg $\mathbf{P}_0\mathbf{P}_1$.
>
> **Basis:** Cubic Bezier Bernstein basis ($n = 3$): $B_{0,3} = (1-u)^3$, $B_{1,3} = 3u(1-u)^2$, $B_{2,3} = 3u^2(1-u)$, $B_{3,3} = u^3$.
>
> **Step 1. Bernstein basis values and coordinates at $u = 0.5$**
> $$B_{0,3}(0.5) = (0.5)^3 = 0.125, \qquad B_{1,3}(0.5) = 3(0.5)(0.5)^2 = 0.375$$
> $$B_{2,3}(0.5) = 3(0.5)^2(0.5) = 0.375, \qquad B_{3,3}(0.5) = (0.5)^3 = 0.125$$
> $$x(0.5) = 0.125(0) + 0.375(20) + 0.375(60) + 0.125(80) = 0 + 7.5 + 22.5 + 10.0 = 40.0\ \text{mm}$$
> $$y(0.5) = 0.125(0) + 0.375(40) + 0.375(40) + 0.125(0) = 0 + 15.0 + 15.0 + 0 = 30.0\ \text{mm}$$
>
> **Step 2. Tangent vector $\mathbf{P}'(u)$ at $u = 0.5$**
> $$\mathbf{P}'(u) = 3(1-u)^2(\mathbf{P}_1 - \mathbf{P}_0) + 6(1-u)u(\mathbf{P}_2 - \mathbf{P}_1) + 3u^2(\mathbf{P}_3 - \mathbf{P}_2)$$
> $$\mathbf{P}_1 - \mathbf{P}_0 = (20,\ 40),\qquad \mathbf{P}_2 - \mathbf{P}_1 = (40,\ 0),\qquad \mathbf{P}_3 - \mathbf{P}_2 = (20,\ -40)$$
> $$x'(0.5) = 3(0.25)(20) + 6(0.25)(40) + 3(0.25)(20) = 15 + 60 + 15 = 90.0\ \text{mm}$$
> $$y'(0.5) = 3(0.25)(40) + 6(0.25)(0) + 3(0.25)(-40) = 30 + 0 - 30 = 0.0\ \text{mm}$$
> $$\left.\frac{dy}{dx}\right|_{u=0.5} = \frac{y'(0.5)}{x'(0.5)} = \frac{0.0}{90.0} = 0$$
>
> **Step 3. Starting tangent vector at $u = 0$**
> $$\mathbf{P}'(0) = 3(\mathbf{P}_1 - \mathbf{P}_0) = 3(20,\ 40) = (60.0,\ 120.0)\ \text{mm}$$
> $$\text{Slope at } u = 0: \quad \frac{y'(0)}{x'(0)} = \frac{120.0}{60.0} = 2.00 = \frac{40 - 0}{20 - 0} \quad (\theta_0 = \arctan(2.00) = 63.43^{\circ})$$
>
> > [!success] Answer
> > (a) $\mathbf{P}(0.5) = (40.0,\ 30.0)\ \text{mm}$ (inside the convex hull, below the $y = 40\ \text{mm}$ polygon top).
> > (b) $\mathbf{P}'(0.5) = (90.0,\ 0.0)\ \text{mm}$ with a horizontal crest ($dy/dx = 0$).
> > (c) $\mathbf{P}'(0) = (60.0,\ 120.0)\ \text{mm}$, slope $= 2.00$ ($63.43^{\circ}$) along the exact direction of control polygon leg $\mathbf{P}_0\mathbf{P}_1$.

## 3. Specialized 2D drawing generation: flat patterns, weldments and MBD

[[3D parametric & assembly modeling]], Section 7 introduced bidirectional associativity, exploded views, and standard assembly Bills of Materials (Top-Level Only, Parts Only, Indented). Specialized fabrication disciplines require three additional drawing outputs beyond standard machined-part prints: sheet metal flat-pattern drawings, structural weldment drawings with cut lists, and paperless Model-Based Definition (MBD). *(Planchard Ch. 9, 11; Tickoo Ch. 12, 16; ASME Y14.41)*

### 3.1 Sheet metal flat-pattern drawings and bend tables

A sheet metal part drawing carries **both** folded orthographic views (with finished functional dimensions and GD&T) and an unfolded **Flat Pattern** view showing the laser/turret-punch blank:
- **Bend Lines and Bend Notes:** Every bend is drawn as a dashed center-of-bend line accompanied by an associative bend note stating **bend direction** (`UP` or `DOWN` relative to the fixed face shown), **bend angle** ($\theta$), and **inside bend radius** ($R$), for example `UP 90° R3.0`.
- **Bend Table:** When a part contains many bends, cluttering the flat view with notes invites press-brake errors. The CAD system replaces text callouts with alphabetic tags (`A`, `B`, `C`) linked to a **Bend Table** listing Tag, Direction, Angle, and Inner Radius.
- **1:1 DXF Export:** To drive CNC laser, plasma, or waterjet cutters, the engineer exports the flat pattern directly at **1:1 scale** to `.dxf`, suppressing title blocks, borders, and dimensions so the CAM nesting software reads only clean closed outer/inner cut contours (and optionally puts bend lines on a separate etching layer). *(Planchard Ch. 11; Tickoo Ch. 14)*

### 3.2 Structural weldments, cut lists and AWS A2.4 welding symbols

Machine frames, skid bases, conveyor trusses, and pressure-vessel supports are modeled as **multibody weldment parts** rather than multi-file assemblies. The engineer draws a **3D wireframe skeleton sketch**, sweeps standard structural profiles (AISC/ISO channels, angles, square HSS tubing, I-beams) along the lines, applies **corner trim treatments** (miter, end butt, or coped fit), and adds gussets and end caps. *(Tickoo Ch. 16)*

Because a weldment is a single multibody part file (`.SLDPRT`), a standard assembly BOM lists it as one item. On the 2D fabrication drawing, the engineer inserts an associative **Weldment Cut List**, which groups identical structural bodies automatically and tabulates `ITEM NO.`, `QTY`, `DESCRIPTION` (profile standard), `LENGTH`, and `ANGLE 1 / ANGLE 2` (saw miter cuts) so the fabrication shop can cut raw bar stock before welding. *(Tickoo Ch. 16)*

Joints are specified using standardized **AWS A2.4** (or **ISO 2553**) welding symbols placed directly in the CAD drawing:
- **Reference Line and Arrow:** The horizontal reference line is the anchor. Under **AWS A2.4**, any weld symbol placed **below** the reference line applies to the **arrow side** of the joint; any symbol placed **above** applies to the **other side**. Symbols on both sides specify welds on both sides of the joint.
- **Size, Length, and Pitch:** The **weld size** (e.g., fillet leg size `6` in mm) sits to the **left** of the weld symbol. For intermittent welds, **length-pitch** (e.g., `50-150` meaning $50\ \text{mm}$ weld beads spaced $150\ \text{mm}$ center-to-center) sits to the **right** of the symbol.
- **Flags and Tail:** A **circle** at the bend between arrow and reference line means **weld all around** the perimeter. A darkened **flag** at that bend means **field weld** (welded on-site during installation rather than in the fabrication shop). The **tail** (omitted if unused) carries process codes (`GMAW`, `SMAW`), filler electrodes (`E7018`), or weld procedure specifications. *(AWS A2.4; Giesecke Ch. 14)*

> [!tip] Quick fact
> - Under **AWS A2.4**, **below the reference line = Arrow Side** and **above the reference line = Other Side**. (ISO 2553 adds a second dashed identification line, where the solid line is the arrow side and the dashed line is the other side.)
> - A **Weldment Cut List** is distinct from an **Assembly BOM**: a Cut List tracks individual structural-steel cut lengths and miter angles inside a multibody weldment part.
> *(AWS A2.4; Tickoo Ch. 16)*

![[cadspec-03-flat-pattern-and-weld-symbol.webp|480]]
*(a) 1:1 sheet-metal flat pattern drawing showing dashed bend lines, associative bend notes, and corner bend-relief notches; (b) AWS A2.4 welding symbol anatomy distinguishing arrow-side (below) and other-side (above) callouts, fillet leg size, intermittent length-pitch, all-around circle, field-weld flag, and tail. Based on Planchard Ch. 11 and AWS A2.4.*

### 3.3 Model-Based Definition (MBD) and semantic PMI

Under **ASME Y14.41** (*Digital Product Definition Data Practices*) and **ISO 16792**, **Model-Based Definition (MBD)** makes the annotated 3D CAD solid, rather than a 2D paper print, the legal master engineering authority. Dimensions, GD&T Feature Control Frames, datum tags, surface texture symbols, and material notes are attached directly to 3D faces as **Product and Manufacturing Information (PMI)** organized into saved **Annotation Views**. *(ASME Y14.41; ISO 16792)*

Two levels of PMI exist in practice:
1. **Graphical (Presentation) PMI:** Visually readable 3D text and symbols rendered for human machinists (for example, inside a 3D PDF), but not directly parsed by software.
2. **Semantic (Machine-Readable) PMI:** Structured metadata linked directly to B-Rep faces inside **STEP AP242** files. Downstream CMM inspection software (such as PC-DMIS) and CAM systems read semantic PMI directly to auto-generate probe paths and feature tolerances without manual re-typing and removes transcription errors. *(ASME Y14.41; ISO 10303-242)*

## 4. Advanced GD&T: datum reference frames, datum targets and datum shift

In [[Tolerances, fits & standards]], Section 7 introduced Rule #1 (Envelope Principle), Feature Control Frame syntax, the 14 geometric characteristics, and basic MMC bonus tolerance for a single hole. Designing and inspecting real multi-feature mechanical assemblies under **ASME Y14.5-2018** requires three deeper concepts: how datums lock the 6 rigid-body Degrees of Freedom, how rough castings establish datums using targets, and how datum features of size create pattern-wide **datum shift**. *(ASME Y14.5-2018, Sec. 4; Cogorno Ch. 4–5, pp. 63–104)*

### 4.1 The 3-2-1 Datum Reference Frame (DRF) and 6 DOF

A **Datum** is a theoretically exact point, axis, or plane; a **Datum Feature** is the real, imperfect physical surface on the machined part (such as a milled mounting face or reamed bore); and a **Datum Feature Simulator** is the precision inspection hardware (granite surface plate, precision gauge pin, or CMM virtual plane) that contacts the high points of the datum feature. *(ASME Y14.5-2018; Cogorno Ch. 4)*

Just as assembly mates in [[3D parametric & assembly modeling]] (Section 4.1) lock a part's $3T + 3R = 6\ \text{DOF}$, an orthogonal **3-2-1 Datum Reference Frame (DRF)** constrains all 6 rigid-body DOF in strict order of precedence (Primary $\to$ Secondary $\to$ Tertiary):

| Datum Precedence | Minimum Contact Points | DOF Constrained | Remaining Free DOF | Physical Shop-Floor Setup |
|---|---|---|---|---|
| **Primary Datum `A`** | **3 non-collinear points** | **3 DOF** ($T_z,\ R_x,\ R_y$) | 3 DOF ($T_x,\ T_y,\ R_z$) | Part rests firmly on a granite surface plate |
| **Secondary Datum `B`** | **2 points** (perpendicular to `A`) | **2 DOF** ($T_y,\ R_z$) | 1 DOF ($T_x$) | Part slides against a precision angle plate or rail |
| **Tertiary Datum `C`** | **1 point** (perpendicular to `A` and `B`) | **1 DOF** ($T_x$) | **0 DOF** (fully fixed) | Part touches a single stop pin |

*(ASME Y14.5-2018; Cogorno Ch. 4)*

> [!important] Precedence order changes the measurement
> Swapping `| A | B | C |` to `| B | A | C |` changes which surface sits flat on the granite plate (3-point contact) and which surface only touches 2 points. Always list datums in the **order the part physically mounts into its mating assembly** (the primary mounting flange is Primary Datum `A`, the locating pilot bore or edge is Secondary Datum `B`, and the anti-rotation pin or edge is Tertiary Datum `C`). *(Cogorno Ch. 4)*

### 4.2 Datum targets for castings, forgings and sheet metal

A sand-cast pump casing, forged connecting rod, or stamped sheet-metal panel has rough, warped, or irregular surfaces. Resting an entire cast face on a granite plate causes the part to rock unpredictably on random casting bumps and lose repeatability. **Datum Targets** solve this by designating exact, repeatable contact locations on the drawing:
- **Datum Target Point:** Shown as an `X` on the surface (for example, `A1`, `A2`, `A3` defining Primary Datum `A` on three cast bosses) contacted by spherical-tipped fixture pins.
- **Datum Target Line:** Shown as a phantom line (or an `X` in an end view) contacted by a cylindrical bar along a cast rib.
- **Datum Target Area:** Shown as a hatched circular or rectangular patch enclosed by a phantom outline, with its diameter or dimensions written in the top half of the datum target symbol (e.g., $\varnothing 12$ over `A1`), contacted by flat-ended fixture pads to distribute clamping load without denting soft aluminum or thin sheet metal. *(ASME Y14.5-2018; Cogorno Ch. 4)*

### 4.3 Datum feature modifiers (MMB / LMB / RMB) and datum shift

In **ASME Y14.5-2009 and Y14.5-2018**, material condition modifiers applied to a **datum feature of size** (such as `B(M)` in the datum compartment of a Feature Control Frame) are formally named **Material Boundary Modifiers** rather than Material Condition Modifiers:
- **RMB (Regardless of Material Boundary):** Default when no modifier follows the datum letter. The datum simulator expands or contracts (like a self-centering chuck or expanding mandrel) to lock tightly onto the actual datum bore or shaft, so **datum shift is zero**.
- **MMB (Maximum Material Boundary, symbol `(M)`):** The datum simulator is a **fixed-size gauge** machined to the datum feature's virtual condition (its MMB). For an internal datum bore, $\text{MMB} = \text{MMC} - t_{\text{geom}}$ (or simply $\text{MMC}$ if the datum is primary with no geometric tolerance relative to a higher datum). For an external datum shaft, $\text{MMB} = \text{MMC} + t_{\text{geom}}$.
- **LMB (Least Material Boundary, symbol `(L)`):** Used mainly to preserve minimum wall thickness around a bore or boss. *(ASME Y14.5-2018; Cogorno Ch. 5)*

When a datum bore referenced at `MMB (M)` is machined slightly larger than its MMB, clearance opens up between the fixed gauge pin and the actual mating envelope of the bore. That clearance is **Datum Shift**:

$$\text{Datum Shift (internal bore)} = \text{Actual Mating Envelope} - \text{MMB}$$

$$\text{Datum Shift (external shaft)} = \text{MMB} - \text{Actual Mating Envelope}$$

> [!warning] Bonus tolerance vs. Datum shift
> Never add datum shift directly to an individual hole's bonus tolerance as if each hole could move independently. **Bonus tolerance** (from `(M)` next to the tolerance value) expands the tolerance zone of **each individual hole** independently. **Datum shift** (from `(M)` next to a datum letter) allows the **entire pattern of holes to translate or rotate together as a single rigid group** relative to the datum, while the hole-to-hole spacing inside the pattern stays locked. *(ASME Y14.5-2018; Cogorno Ch. 5)*

![[cadspec-04-321-datum-frame-and-targets.webp|480]]
*(a) 3-2-1 Datum Reference Frame on a bracket showing the 6 rigid-body DOF constrained by Primary Datum A (3 points), Secondary Datum B (2 points), and Tertiary Datum C (1 point); (b) ASME Y14.5 datum target symbols (point, line, area) and the distinction between individual hole bonus tolerance and rigid-group MMB datum shift. Based on ASME Y14.5-2018 and Cogorno Ch. 4–5.*

> [!example] Worked Example 3. MMB Datum Shift vs. Individual Hole Bonus Tolerance
> A flange coupling rests on Primary Datum `A` (flat face) and locates on a central pilot bore (Secondary Datum `B`) sized $\varnothing 20.00^{+0.12}_{-0.00}\ \text{mm}$ with perpendicularity $\varnothing 0.04\ \text{(M)}$ to `A`. Four bolt holes ($\varnothing 8.20^{+0.10}_{-0.00}\ \text{mm}$) are positioned with the Feature Control Frame `Position | Ø0.16 (M) | A | B (M)`.
> During inspection, the central pilot bore `B` has an actual mating envelope of $20.09\ \text{mm}$, and one bolt hole measures $8.26\ \text{mm}$.
> (a) Compute the Maximum Material Boundary (MMB) of Datum `B` and the available **datum shift** for the 4-hole bolt pattern.
> (b) Compute the **bonus tolerance** and total individual positional tolerance for the $8.26\ \text{mm}$ bolt hole.
> (c) Explain physically how the two allowances behave differently during functional gauging.
>
> **Basis:** ASME Y14.5-2018 internal datum feature with perpendicularity to Primary `A` ($\text{MMB}_B = B_{\text{MMC}} - t_{\perp}$); internal bolt hole at MMC.
>
> **Step 1. Datum `B` MMB and available datum shift**
> $$B_{\text{MMC}} = 20.00\ \text{mm} \qquad (\text{smallest permissible bore})$$
> $$\text{MMB}_B = B_{\text{MMC}} - t_{\perp} = 20.00\ \text{mm} - 0.04\ \text{mm} = 19.96\ \text{mm}$$
> $$\text{Datum Shift} = \text{Actual Mating Envelope}_B - \text{MMB}_B = 20.09\ \text{mm} - 19.96\ \text{mm} = 0.13\ \text{mm}$$
>
> **Step 2. Individual bolt hole bonus tolerance and total positional tolerance**
> $$H_{\text{MMC}} = 8.20\ \text{mm}$$
> $$t_{\text{bonus}} = H_{\text{actual}} - H_{\text{MMC}} = 8.26\ \text{mm} - 8.20\ \text{mm} = 0.06\ \text{mm}$$
> $$t_{\text{total}} = t_{\text{MMC}} + t_{\text{bonus}} = 0.16\ \text{mm} + 0.06\ \text{mm} = 0.22\ \text{mm}$$
>
> **Step 3. Functional gauging interpretation**
> The $0.06\ \text{mm}$ bonus tolerance enlarges the cylindrical zone of that single $8.26\ \text{mm}$ bolt hole to $\varnothing 0.22\ \text{mm}$ independently of the other three holes. The $0.13\ \text{mm}$ datum shift represents the diametral play between the $\varnothing 19.96\ \text{mm}$ central gauge pin and the $\varnothing 20.09\ \text{mm}$ bore, permitting all four bolt holes to shift together as a rigid pattern by up to $0.13\ \text{mm}$ without changing their hole-to-hole spacing.
>
> > [!success] Answer
> > (a) $\text{MMB}_B = 19.96\ \text{mm}$; pattern-wide **datum shift** $= 0.13\ \text{mm}$.
> > (b) Individual hole **bonus tolerance** $= 0.06\ \text{mm}$; total individual position tolerance $= \varnothing 0.22\ \text{mm}$.
> > (c) Bonus tolerance applies independently to each hole; datum shift moves the entire 4-hole pattern rigidly as a unit.

## 5. Positional tolerancing, fastener formulas and profile controls

In classical coordinate drafting, a hole center is located with plus/minus dimensions such as $50.00 \pm 0.05\ \text{mm}$ in $x$ and $30.00 \pm 0.05\ \text{mm}$ in $y$. That creates a **square tolerance zone** of side $s = 0.10\ \text{mm}$. If a mating bolt sits at the corner of that square, its radial offset from the nominal center is $\frac{s}{2}\sqrt{2} = 0.0707\ \text{mm}$ (a diametral zone of $0.1414\ \text{mm}$). Because a round bolt fits equally well in every radial direction around the center, any hole axis lying within a circle of diameter $D = \sqrt{2}\,s$ will assemble cleanly. Coordinate tolerancing rejects every good part that falls in the four crescents between the square and its circumscribed circle. *(ASME Y14.5-2018, Sec. 10; Cogorno Ch. 8, pp. 153–198)*

### 5.1 True position, the 57.1% area gain and CMM evaluation

> [!info] True Position and Basic Dimensions
> **True Position** is the theoretically exact location of a feature of size established by **Basic Dimensions** (exact numbers enclosed in rectangular boxes, such as `[50.00]`, which carry no individual $\pm$ tolerance). The **Position** Feature Control Frame places a cylindrical tolerance zone of diameter $t$ centered directly on that true position.
>
> *(ASME Y14.5-2018; Cogorno Ch. 8)*

Comparing the area of the circumscribed circular zone ($D = \sqrt{2}\,s$) against the square coordinate zone ($s \times s$) gives the classic GD&T efficiency gain:

$$\frac{A_{\text{circle}}}{A_{\text{square}}} = \frac{\frac{\pi}{4}(\sqrt{2}\,s)^2}{s^2} = \frac{\pi}{2} \approx 1.5708 \implies \mathbf{+57.1\%}\text{ larger tolerance zone}$$

When a Coordinate Measuring Machine (CMM) inspects a hole and reports Cartesian coordinate deviations $\Delta x$ and $\Delta y$ from its basic true position, the radial error is $r = \sqrt{(\Delta x)^2 + (\Delta y)^2}$. Because the GD&T positional tolerance zone is specified as a **diameter** ($\varnothing$), the **actual positional deviation** is **twice** the radial distance:

$$t_{\text{actual}} = 2\sqrt{(\Delta x)^2 + (\Delta y)^2}$$

The hole passes inspection if and only if $t_{\text{actual}} \le t_{\text{allowable}}$ (where $t_{\text{allowable}} = t_{\text{MMC}} + t_{\text{bonus}}$ when the `(M)` modifier is present). *(ASME Y14.5-2018; Cogorno Ch. 8)*

> [!tip] Quick fact
> - Switching from $\pm$ square coordinate tolerancing to cylindrical GD&T **True Position** increases the acceptable manufacturing area by **57.1%** ($\pi/2 - 1$) with zero loss of assembly fit.
> - **Factor-of-2 rule:** Always multiply the radial CMM error $\sqrt{(\Delta x)^2 + (\Delta y)^2}$ by **$2$** before comparing it against a $\varnothing$ True Position callout.
> *(ASME Y14.5-2018; Cogorno Ch. 8)*

### 5.2 Floating and fixed fastener formulas and projected tolerance zone `(P)`

To guarantee 100% worst-case interchangeability of bolted assemblies without interference, GD&T uses two closed-form fastener equations derived directly from Virtual Condition ($\text{VC}_{\text{hole}} = H_{\text{MMC}} - T \ge F_{\text{MMC}}$):

1. **Floating Fastener Formula** (clearance holes in **both** mating parts, held by a through-bolt and nut):
   Because the bolt floats freely inside both clearance holes, each part receives the full diametral clearance between its smallest hole ($H_{\text{MMC}}$) and the largest fastener shank ($F_{\text{MMC}}$):
   $$T = H_{\text{MMC}} - F_{\text{MMC}}$$
   where $T$ is the cylindrical positional tolerance at MMC applied to **each** mating part.
2. **Fixed Fastener Formula** (a clearance hole in one part mates with a **tapped hole, dowel pin, or press-fit stud** fixed in the other part):
   Because the fastener is anchored in Part 2, the worst-case clearance must be **shared** between the two parts:
   $$T_1 + T_2 = H_{\text{MMC}} - F_{\text{MMC}}$$
   For an equal split, $T_1 = T_2 = \dfrac{H_{\text{MMC}} - F_{\text{MMC}}}{2}$. In shop practice, engineers often allocate **60%** of the tolerance budget to the harder-to-hold tapped hole ($T_{\text{tapped}}$) and **40%** to the drilled clearance hole ($T_{\text{clearance}}$). *(ASME Y14.5-2018; Cogorno Ch. 8)*

**Projected Tolerance Zone `(P)`:** In a fixed-fastener joint, a tapped hole can sit inside its positional tolerance within the thin base plate while tilting slightly. When a long bolt or stud threads into that tilted hole, its shank projects upward through the thick mating cover plate and swings outside the cover's clearance hole and binds during assembly. Adding the **Projected Tolerance Zone modifier `(P)`** (followed by a minimum projection height $h \ge t_{\text{cover, max}}$) shifts the cylindrical tolerance zone **outward above the tapped surface** by height $h$, forcing the stud's projected axis to stay inside the tolerance cylinder across the full thickness of the mating cover plate. *(ASME Y14.5-2018; Cogorno Ch. 8)*

![[cadspec-05-true-position-and-fastener-zones.webp|480]]
*(a) Comparison of a $\pm 0.05\ \text{mm}$ square coordinate zone against its circumscribed $\varnothing 0.141\ \text{mm}$ True Position zone (+57.1% area) and the MMC bonus zone from Worked Example 4; (b) Floating fastener vs. Fixed fastener assembly showing why a tilted stud requires a Projected Tolerance Zone `(P)` extending through the cover plate. Based on ASME Y14.5-2018 and Cogorno Ch. 8.*

### 5.3 Composite position, profile controls and ASME Y14.5 vs. ISO 1101

- **Composite Position Tolerance:** Uses a single position symbol shared across two stacked rows in one Feature Control Frame. The upper row (**Pattern-Locating Tolerance Zone Framework, PLTZF**) locates the entire hole pattern loosely relative to datums `A | B | C` (e.g., $\varnothing 0.60$). The lower row (**Feature-Relating Tolerance Zone Framework, FRTZF**) holds the hole-to-hole spacing tightly (e.g., $\varnothing 0.15$) while referencing only Primary Datum `A` for perpendicularity. This matches real assemblies where a bolt pattern must match a mating flange tightly even though the whole pattern can sit loosely on a rough casting.
- **Profile of a Surface:** Controls a 3D contoured surface (such as a turbine blade, cast housing, or NURBS fairing) within a uniform boundary offset from the exact CAD model. By default, a profile tolerance is **equally disposed bilaterally** ($\pm t/2$). Under ASME Y14.5, the **Unequally Disposed Profile modifier `(U)`** specifies how much of the total tolerance band $t$ sits **outside** the material (away from the solid): `0.6 (U) 0.2` places $0.2\ \text{mm}$ outside and $0.4\ \text{mm}$ inside; `0.6 (U) 0` is strictly unilateral inside; `0.6 (U) 0.6` is strictly unilateral outside.
- **ASME Y14.5-2018 vs. ISO 1101 / ISO 8015 (Standard Split):** Board and industry drawings often cross US, European, and Asian suppliers. Know three concrete differences:
  1. **Default Form Control (Rule #1 vs. Independency):** ASME Y14.5 defaults to **Rule #1 (Envelope Principle)**, where perfect form is required at MMC unless overridden by `INDEPENDENCY (I)`. ISO GPS (**ISO 8015**) defaults to the **Independency Principle**, where size tolerances do not control form unless the envelope modifier `(E)` is explicitly added.
  2. **2018 ASME Removals:** **ASME Y14.5-2018 removed Concentricity and Symmetry** as geometric characteristics (reducing ASME's active count from 14 to **12**) because position and runout control coaxial/centered features more reliably and cheaply on CMMs. ISO 1101 retains coaxiality and symmetry.
  3. **Unequal Profile Modifier:** ASME Y14.5 uses `(U)` (amount outside material); ISO 1101 uses `UZ` (signed offset of the zone center). *(ASME Y14.5-2018; ISO 1101; ISO 8015; Cogorno Ch. 9–11)*

> [!example] Worked Example 4. True Position CMM Inspection and 57% Zone Check
> A mounting plate contains a hole sized $\varnothing 10.00^{+0.10}_{-0.00}\ \text{mm}$ located by basic dimensions with `Position | Ø0.14 (M) | A | B | C`.
> A CMM measures one finished hole at actual diameter $10.04\ \text{mm}$ with center deviations $\Delta x = +0.06\ \text{mm}$ and $\Delta y = -0.05\ \text{mm}$.
> (a) Calculate the radial offset $r$ and the actual True Position diameter $t_{\text{actual}}$.
> (b) Determine whether the hole passes under an equivalent $\pm 0.05\ \text{mm}$ square coordinate tolerance, under GD&T at MMC (without bonus), and under GD&T with MMC bonus tolerance.
> (c) Confirm the percentage area gain of the circumscribed circle over the $\pm 0.05\ \text{mm}$ square.
>
> **Basis:** ASME Y14.5-2018 True Position ($t_{\text{actual}} = 2\sqrt{\Delta x^2 + \Delta y^2}$); internal hole at MMC ($H_{\text{MMC}} = 10.00\ \text{mm}$).
>
> **Step 1. Radial error and actual True Position deviation**
> $$r = \sqrt{(\Delta x)^2 + (\Delta y)^2} = \sqrt{(0.06\ \text{mm})^2 + (-0.05\ \text{mm})^2} = \sqrt{0.0036 + 0.0025}\ \text{mm} = 0.07810\ \text{mm}$$
> $$t_{\text{actual}} = 2r = 2(0.07810\ \text{mm}) = 0.1562\ \text{mm}$$
>
> **Step 2. Pass/fail evaluation across all three criteria**
> - **Square coordinate ($\pm 0.05\ \text{mm}$):** $|\Delta x| = 0.06\ \text{mm} > 0.05\ \text{mm} \implies$ **FAIL**.
> - **GD&T at MMC (no bonus):** $t_{\text{actual}} = 0.1562\ \text{mm} > 0.140\ \text{mm} \implies$ **FAIL** (if RFS were specified).
> - **GD&T with MMC bonus:**
> $$t_{\text{bonus}} = H_{\text{actual}} - H_{\text{MMC}} = 10.04\ \text{mm} - 10.00\ \text{mm} = 0.040\ \text{mm}$$
> $$t_{\text{allowable}} = t_{\text{MMC}} + t_{\text{bonus}} = 0.140\ \text{mm} + 0.040\ \text{mm} = 0.180\ \text{mm}$$
> Since $0.1562\ \text{mm} \le 0.180\ \text{mm} \implies$ **PASS**.
>
> **Step 3. Area gain of circumscribed circular zone over $0.10 \times 0.10\ \text{mm}$ square**
> $$D = \sqrt{2}(0.10\ \text{mm}) = 0.1414\ \text{mm}$$
> $$A_{\text{square}} = (0.10\ \text{mm})^2 = 0.01000\ \text{mm}^2, \qquad A_{\text{circle}} = \frac{\pi}{4}(0.1414\ \text{mm})^2 = 0.01571\ \text{mm}^2$$
> $$\text{Area Gain} = \frac{0.01571 - 0.01000}{0.01000} \times 100\% = 57.1\%$$
>
> > [!success] Answer
> > (a) Radial offset $r = 0.0781\ \text{mm}$; actual True Position deviation $t_{\text{actual}} = \varnothing 0.156\ \text{mm}$.
> > (b) Fails $\pm 0.05\ \text{mm}$ square and fails RFS ($\varnothing 0.140$), but **passes** with MMC bonus ($\varnothing 0.180\ \text{mm}$).
> > (c) Circumscribed circular zone gives **+57.1%** larger area.

> [!example] Worked Example 5. Floating vs. Fixed Fastener Positional Tolerance Allocation
> Two steel plates are bolted together with four M10 metric hex bolts having maximum major shank diameter $F_{\text{MMC}} = 10.00\ \text{mm}$. Clearance holes are drilled to $\varnothing 10.80^{+0.20}_{-0.10}\ \text{mm}$.
> (a) If both plates have clearance holes (**floating fastener**), find the maximum allowable positional tolerance $T$ at MMC for each plate.
> (b) If the bottom plate is **tapped** M10 $\times$ 1.5 and the top cover plate ($16\ \text{mm}$ thick) has the clearance holes (**fixed fastener**), find the positional tolerances using (i) an equal 50/50 split and (ii) a shop-preferred 60/40 split favoring the tapped hole.
> (c) State the minimum **Projected Tolerance Zone `(P)`** height required on the tapped holes.
>
> **Basis:** ASME Y14.5-2018 worst-case fastener formulas; $H_{\text{MMC}} = H_{\min} = 10.80 - 0.10 = 10.70\ \text{mm}$.
>
> **Step 1. Floating fastener positional tolerance**
> $$T_{\text{float}} = H_{\text{MMC}} - F_{\text{MMC}} = 10.70\ \text{mm} - 10.00\ \text{mm} = 0.70\ \text{mm}$$
> Check Virtual Condition of each clearance hole: $\text{VC}_{\text{hole}} = 10.70 - 0.70 = 10.00\ \text{mm} = F_{\text{MMC}}$ (zero interference).
>
> **Step 2. Fixed fastener positional tolerance (50/50 and 60/40 splits)**
> $$T_1 + T_2 = H_{\text{MMC}} - F_{\text{MMC}} = 10.70\ \text{mm} - 10.00\ \text{mm} = 0.70\ \text{mm}$$
> $$\text{Equal 50/50 split:} \quad T_1 = T_2 = \frac{0.70\ \text{mm}}{2} = 0.35\ \text{mm}$$
> $$\text{60/40 split:} \quad T_{\text{tapped}} = 0.60(0.70\ \text{mm}) = 0.42\ \text{mm}, \qquad T_{\text{clearance}} = 0.40(0.70\ \text{mm}) = 0.28\ \text{mm}$$
>
> **Step 3. Minimum Projected Tolerance Zone `(P)` height**
> The projected tolerance zone on the tapped hole must span at least the maximum thickness of the mating cover plate ($16\ \text{mm}$ plus its thickness upper tolerance if given), so specify **`(P) 16`** (or slightly rounded up, e.g., `(P) 17` if cover thickness tolerance is $\pm 0.5\ \text{mm}$).
>
> > [!success] Answer
> > (a) Floating fastener: **$\varnothing 0.70\ \text{(M)}$** on each plate.
> > (b) Fixed fastener: **$\varnothing 0.35\ \text{(M)}$** each (equal split), or **$\varnothing 0.42\ \text{(M)}$** tapped / **$\varnothing 0.28\ \text{(M)}$** clearance (60/40 split).
> > (c) Minimum projected tolerance zone height: **`(P) 16`** (matching the $16\ \text{mm}$ cover plate thickness).

## 6. Neutral CAD data exchange, translation integrity and mesh tessellation

An original equipment manufacturer (OEM) may design a pump in SolidWorks, outsource casting molds to a shop running NX, send the casing to an FEA consultant running ANSYS, and 3D-print a prototype on an SLS machine. Each CAD system stores proprietary feature trees built on its own geometric modeling kernel (**Parasolid** in SolidWorks, NX, and Solid Edge; **ACIS** in AutoCAD 3D; **Granite** in Creo; **CGM** in CATIA). Native files rarely open across competing platforms, and writing direct one-to-one translators among $N$ distinct CAD/CAM/CAE systems requires $N(N-1)$ custom translators. Introducing a single **neutral exchange format** reduces the translator count to $2N$ (one export preprocessor and one import postprocessor per system). *(Zeid Ch. 11, pp. 421–458)*

### 6.1 Neutral CAD, kernel and additive manufacturing formats compared

| Format (Extension) | Governing Standard / Kernel | Geometry Preserved | Feature Tree? | Best Engineering Use Case |
|---|---|---|---|---|
| **STEP AP203 / AP214** (`.stp`, `.step`) | ISO 10303-203 / 214 | Exact B-Rep solids, assemblies, colors/layers (AP214) | No (dumb solid) | General cross-platform 3D CAD, CAM, and FEA exchange |
| **STEP AP242** (`.stp`, `.step`) | ISO 10303-242 | Exact B-Rep solids + **semantic MBD/PMI** + kinematics + tessellation | No (optional parametric draft) | Modern paperless MBD release, aerospace/automotive digital thread |
| **IGES** (`.igs`, `.iges`) | ANSI Y14.26M (legacy, frozen 1996) | Wireframe and trimmed NURBS **surfaces only** (no solid topology) | No | Legacy surfacing transfer; often imports with gaps needing manual knitting/healing |
| **Parasolid / ACIS** (`.x_t`, `.x_b`, `.sat`) | Siemens Parasolid / Spatial ACIS | Exact native kernel B-Rep solids (zero math conversion) | No | Highest-fidelity exchange between systems sharing the **same** kernel (e.g., SolidWorks $\leftrightarrow$ NX or Mastercam) |
| **DXF / DWG** (`.dxf`, `.dwg`) | Autodesk (ASCII / Binary) | Exact 2D vector entities (lines, arcs, polylines, layers) | No | 1:1 sheet-metal flat patterns for CNC laser/waterjet cutting; 2D legacy prints |
| **STL** (`.stl`) | 3D Systems (de facto, 1987) | Faceted **triangle soup** (vertices + outward unit normals only; **no units**, no topology) | No | Basic 3D printing (FDM/SLA/SLS); curved faces become polygonal facets |
| **3MF / AMF** (`.3mf`, `.amf`) | 3MF Consortium / ISO/ASTM 52915 | Watertight indexed mesh + **embedded units**, colors, multi-material, lattice metadata | No | Modern additive manufacturing replacing legacy STL |

*(Zeid Ch. 11; ISO 10303; ASME Y14.41)*

> [!tip] Quick fact
> - Always prefer **STEP (`.step`, especially AP242)** or native **Parasolid (`.x_t`)** over **IGES (`.igs`)** for 3D solid exchange: STEP carries true watertight B-Rep topology, whereas IGES exports disconnected surfaces that frequently require repair.
> - **STL files store no unit system** (a cylinder of diameter `50` in an STL file can import as $50\ \text{mm}$ or $50\ \text{in}$ unless the slicer matches the CAD export unit). **3MF** embeds units and watertight connectivity natively.
> *(Zeid Ch. 11)*

### 6.2 Import diagnostics, healing and STL chordal tessellation error

When a neutral file crosses CAD kernels with slightly different numerical tolerances (for example, $10^{-6}\ \text{m}$ vs. $10^{-5}\ \text{m}$), imported B-Rep models can suffer from **gaps between adjacent surface edges**, **sliver faces**, **self-intersecting trim curves**, or **inverted face normals**. Running **Import Diagnostics / Geometry Healing** stitches edge gaps and restores a watertight solid before CNC toolpath generation or FEA meshing. Because neutral formats drop the parametric feature tree, minor post-import edits (changing a hole diameter or removing a logo) use **Direct Editing** tools (Move Face, Delete Face, or Feature Recognition). *(Planchard Ch. 12; Zeid Ch. 11)*

When exporting a smooth cylindrical bore or shaft of radius $R$ to an **STL** mesh for 3D printing, the CAD engine replaces every circular cross-section with an inscribed $n$-sided polygon whose chords subtend central angle $\phi = 360^{\circ}/n = 2\pi/n\ \text{rad}$. The maximum radial deviation between the true circular arc and each flat chord is the **chordal error (sagitta)** $e$:

$$e = R\!\left(1 - \cos\frac{\phi}{2}\right) \approx \frac{R\,\phi^2}{8} \qquad (\phi \text{ in radians, small-angle limit})$$

Solving for the maximum allowable angular step $\phi_{\max}$ and minimum circumferential facet count $n_{\min}$ for a specified chordal error limit $e_{\max}$:

$$\phi_{\max} = 2\arccos\!\left(1 - \frac{e_{\max}}{R}\right), \qquad n_{\min} = \left\lceil \frac{360^{\circ}}{\phi_{\max\text{ (deg)}}} \right\rceil$$

Because an inscribed polygon cuts slightly **inside** a circular bore, coarse STL export shrinks printed hole diameters by up to $2e$ even before accounting for material shrinkage! Tightening $e_{\max}$ improves dimensional roundness at the cost of quadratic growth in triangle count and file size. *(Zeid Ch. 11)*

![[cadspec-06-cad-data-exchange-and-stl-chord-error.webp|480]]
*(a) Scaling of direct pairwise translators $N(N-1)$ versus neutral-format translators $2N$ across $N$ CAD/CAM/CAE systems; (b) STL polygonal tessellation of a circular bore illustrating the chordal deviation (sagitta) $e = R(1 - \cos(\phi/2))$. Based on Zeid Ch. 11.*

> [!example] Worked Example 6. Translator Scaling and STL Chordal Error for a Bearing Bore
> (a) A manufacturing consortium operates $N = 6$ different CAD, CAM, and FEA software packages that must exchange 3D models with one another. Compare the number of translators required using direct pairwise translation versus a single neutral format (STEP AP242).
> (b) A precision bearing housing with a $\varnothing 50.0\ \text{mm}$ bore ($R = 25.0\ \text{mm}$) is exported to STL for additive prototyping. To keep the geometric chordal error below $e_{\max} = 0.02\ \text{mm}$, calculate the maximum central angle $\phi_{\max}$ per facet and the minimum number of circumferential facets $n_{\min}$. Verify the resulting actual chordal error.
>
> **Basis:** Pairwise direct translators $= N(N-1)$, neutral translators $= 2N$; STL chordal sagitta $e = R(1 - \cos(\phi/2))$.
>
> **Step 1. Direct vs. neutral translator count ($N = 6$)**
> $$\text{Direct translators} = N(N - 1) = 6(6 - 1) = 30$$
> $$\text{Neutral translators} = 2N = 2(6) = 12$$
> Adopting a neutral standard eliminates $30 - 12 = 18$ translators (a $60\%$ reduction).
>
> **Step 2. Maximum angular step $\phi_{\max}$ for $e_{\max} = 0.02\ \text{mm}$ at $R = 25.0\ \text{mm}$**
> $$\cos\!\left(\frac{\phi_{\max}}{2}\right) = 1 - \frac{e_{\max}}{R} = 1 - \frac{0.02\ \text{mm}}{25.0\ \text{mm}} = 0.999200$$
> $$\frac{\phi_{\max}}{2} = \arccos(0.999200) = 2.2920^{\circ} \implies \phi_{\max} = 4.5840^{\circ}$$
> *(Small-angle check: $\phi_{\max} \approx \sqrt{8(0.02)/25.0} = 0.08000\ \text{rad} = 4.5837^{\circ}$, matching to four significant figures.)*
>
> **Step 3. Minimum facet count $n_{\min}$ and actual chordal error**
> $$n_{\min} = \left\lceil \frac{360^{\circ}}{4.5840^{\circ}} \right\rceil = \lceil 78.53 \rceil = 79\ \text{facets}$$
> $$e_{\text{actual}} = 25.0\ \text{mm}\!\left(1 - \cos\frac{180^{\circ}}{79}\right) = 0.01977\ \text{mm} \le 0.020\ \text{mm}$$
>
> > [!success] Answer
> > (a) Direct translation requires **30 translators**; neutral STEP translation requires **12 translators**.
> > (b) $\phi_{\max} = 4.58^{\circ}$, requiring at least **$n_{\min} = 79$ circumferential facets** (yielding $e_{\text{actual}} = 0.0198\ \text{mm}$).

## 7. Integrated design-to-manufacturing workflow and digital thread

Bringing together [[2D CAD fundamentals]], [[3D parametric & assembly modeling]], [[Tolerances, fits & standards]], and the specialized modules in this pack yields a disciplined engineering release sequence:

1. **Choose the right modeling workbench for the manufacturing process:** Use prismatic B-Rep solids for machined/cast parts, dedicated **sheet metal** features (with shop-verified K-factor and minimum bend radius) for bent enclosures, **weldment** multibody profiles for structural frames, and **NURBS surfaces** (verified with Zebra Stripes and Draft Analysis) for aerodynamic or molded contours.
2. **Assign datums and GD&T from assembly function, not drafting convenience:** Build the 3-2-1 Datum Reference Frame from actual mounting surfaces (or datum targets on castings), apply **True Position at `(M)`** using the floating or fixed fastener formula, add **`(P)`** on tapped holes mating with thick covers, and avoid over-tightening non-critical surfaces (which drives machining cost up exponentially, as established in [[Tolerances, fits & standards]], Section 6.2).
3. **Release the matching digital package:** Generate associative 2D prints (or MBD 3D PDFs) with complete BOMs, bend tables, or weldment cut lists, and export **STEP AP242** (or Parasolid) for CNC/FEA, **1:1 DXF** for laser/press-brake sheet metal, and **3MF** (or fine-chord STL) for additive prototyping. *(Planchard Ch. 9–12; ASME Y14.41; Zeid Ch. 11)*

![[cadspec-07-cad-to-manufacturing-digital-thread.webp|480]]
*Integrated specialized CAD, GD&T functional tolerancing, neutral file routing, and shop-floor fabrication/inspection digital thread. Based on ASME Y14.41, ASME Y14.5-2018, and Zeid Ch. 11.*

## 8. Self-checks

> [!question]- 1. Why does the neutral axis of a press-brake sheet metal bend shift toward the inside bend radius ($K < 0.50$), and what happens to the calculated flat blank length if a designer mistakenly enters $K = 0.50$ instead of $K = 0.33$?
> > [!success]- Answer
> > During plastic bending, compressive yielding on the inside of the bend thickens and resists further compression more strongly than the stretched outer fibers resist tension and pulls the zero-strain neutral axis inward ($K < 0.50$). Entering $K = 0.50$ instead of $0.33$ overestimates $R_n = R + KT$, which **overestimates Bend Allowance ($BA$)** and makes the bent part **too long**.

> [!question]- 2. Why can a standard non-rational cubic B-spline not represent an exact circular arc, and how does NURBS solve this?
> > [!success]- Answer
> > Polynomials cannot parametrize a circle exactly ($x^2 + y^2 = R^2$ requires a rational parameterization such as $\cos\theta = \frac{1-t^2}{1+t^2}$, $\sin\theta = \frac{2t}{1+t^2}$). **NURBS** introduces scalar **rational weights** $w_i$ in the numerator and denominator, allowing exact representation of circles and all conic sections alongside freeform curves in one unified math kernel.

> [!question]- 3. On a CAD Zebra Stripes plot, reflection bands meet continuously at a seam between two surfaces, but they bend abruptly at a sharp V-shaped angle across the seam. What continuity level exists at that seam?
> > [!success]- Answer
> > **$G^1$ (Tangent) continuity.** The bands meet without an offset (so the surface normals match, ruling out $G^0$), but the sharp kink in the stripes indicates a discontinuous jump in curvature across the seam (so it fails $G^2$).

> [!question]- 4. An AWS A2.4 welding symbol shows a fillet triangle **above** the reference line with `8` on its left and `40-120` on its right, plus a darkened flag at the bend. Translate this instruction for a welder.
> > [!success]- Answer
> > Place an intermittent **$8\ \text{mm}$ fillet weld** on the **other side** of the joint (above the reference line), with **$40\ \text{mm}$ weld beads spaced $120\ \text{mm}$ center-to-center**, welded **in the field** (on-site during installation).

> [!question]- 5. A 4-hole bolt pattern has `Position | Ø0.20 (M) | A | B (M)`. Explain why datum shift from `B (M)` cannot fix a part where two of the four holes were drilled $0.25\ \text{mm}$ too close to each other (assuming all four holes are at MMC).
> > [!success]- Answer
> > **Datum shift** from `B (M)` translates or rotates the **entire 4-hole pattern together as a rigid group** relative to Datum `B`; it never changes the relative hole-to-hole distance inside the pattern. At MMC, each hole has zero bonus tolerance, so a $0.25\ \text{mm}$ spacing error exceeds the $\varnothing 0.20\ \text{mm}$ zone and the part fails regardless of how much datum shift `B (M)` provides.

> [!question]- 6. A CMM reports $\Delta x = +0.03\ \text{mm}$ and $\Delta y = +0.04\ \text{mm}$ for a hole with True Position $\varnothing 0.08\ \text{mm}$ (RFS). Does the hole pass?
> > [!success]- Answer
> > **No.** The radial error is $r = \sqrt{0.03^2 + 0.04^2} = 0.05\ \text{mm}$, so the actual diametral True Position error is $t_{\text{actual}} = 2r = 0.10\ \text{mm}$, which exceeds $\varnothing 0.08\ \text{mm}$. (Forgetting the factor of 2 would falsely pass the part.)

> [!question]- 7. A CNC machinist asks for a 3D file to program a 5-axis milling toolpath for a pump impeller. Should you send an `STL`, `IGES`, or `STEP AP242` file, and why?
> > [!success]- Answer
> > Send **STEP AP242** (or native Parasolid if both systems use Parasolid). `STL` degrades smooth aerodynamic blades into faceted triangles with no units or exact surfaces, and `IGES` drops solid B-Rep topology (risking surface gaps). `STEP AP242` transfers exact watertight B-Rep NURBS surfaces plus semantic PMI tolerances.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Sheet Metal Bend Allowance, Bend Deduction & Flat Blank Length
- **Spot it:** Sheet thickness $T$, inside bend radius $R$, K-factor $K$, bend angle $\theta$ (often $90^{\circ}$), and outside leg lengths $L_1, L_2, \dots$ asking for developed flat length.
- **3-Minute Steps:**
  1. Compute $R_n = R + KT$ and $BA = \dfrac{\pi}{180}\,\theta\,R_n$.
  2. Compute $OSSB = (R + T)\tan(\theta/2)$ (for $90^{\circ}$, $OSSB = R + T$).
  3. Compute $BD = 2\,OSSB - BA$.
  4. Sum all outside dimensions and subtract $BD$ for **each** bend: $L_{\text{flat}} = \sum L_i - \sum BD_j$.
- **Traps & conventions:** Never add $BA$ to outside leg lengths (outside legs overlap at the corner by $2\,OSSB$). Verify $\theta$ is the bend sweep angle ($180^{\circ} - \text{included angle}$).
- **Sanity check:** $L_{\text{flat}}$ is always **shorter** than the sum of outside dimensions ($\sum L_i$) and **longer** than the sum of inside straight dimensions.

### Pattern 2: Cubic Bezier Curve & Continuity Classification
- **Spot it:** Control points $\mathbf{P}_0 \dots \mathbf{P}_3$ with parameter $u \in [0, 1]$, or surface/zebra-stripe continuity questions ($G^0, G^1, G^2$).
- **3-Minute Steps:**
  1. At $u = 0.5$, memorize the symmetric cubic Bernstein weights: $(0.125,\ 0.375,\ 0.375,\ 0.125)$.
  2. Multiply each weight by its control point coordinates and sum for $x(u)$ and $y(u)$.
  3. For endpoint tangents, use $\mathbf{P}'(0) = 3(\mathbf{P}_1 - \mathbf{P}_0)$ and $\mathbf{P}'(1) = 3(\mathbf{P}_3 - \mathbf{P}_2)$.
- **Traps & conventions:** The curve passes through $\mathbf{P}_0$ and $\mathbf{P}_3$, **not** through interior control points $\mathbf{P}_1$ and $\mathbf{P}_2$.
- **Sanity check:** Every point on a Bezier curve must lie strictly inside the convex hull (bounding polygon) of its control points, and the Bernstein weights always sum to $1.0$.

### Pattern 3: GD&T True Position, Fastener Formulas & MMB Datum Shift
- **Spot it:** CMM coordinates $(\Delta x, \Delta y)$, bolt/hole sizes ($F_{\text{MMC}}, H_{\text{MMC}}$), Feature Control Frames with `(M)` on tolerance or datum, or `(P)` projected zone.
- **3-Minute Steps:**
  1. **CMM True Position:** $t_{\text{actual}} = 2\sqrt{(\Delta x)^2 + (\Delta y)^2}$. Compare against $t_{\text{MMC}} + |H_{\text{act}} - H_{\text{MMC}}|$ if `(M)` is present.
  2. **Floating fastener (clearance in both):** $T = H_{\text{MMC}} - F_{\text{MMC}}$.
  3. **Fixed fastener (tapped/stud in one):** $T_1 + T_2 = H_{\text{MMC}} - F_{\text{MMC}}$ (equal split $= \frac{1}{2}$ of floating).
  4. **Datum shift at `MMB (M)`:** $\text{MMB}_{\text{bore}} = B_{\text{MMC}} - t_{\text{geom}}$; $\text{Shift} = \text{AME} - \text{MMB}$.
- **Traps & conventions:** Forgetting the factor of **2** in $t_{\text{actual}} = 2r$; using nominal hole size instead of $H_{\text{MMC}} = H_{\min}$; confusing rigid-group datum shift with individual hole bonus tolerance.
- **Sanity check:** A fixed fastener tolerance per part is always **half** (or less, if split unequally) of the floating fastener tolerance for the same hole and bolt sizes.

### Pattern 4: Neutral CAD Translators & STL Chordal Error
- **Spot it:** $N$ CAD systems exchanging files (direct vs. neutral), or STL export of a cylinder/bore of radius $R$ with chordal deviation limit $e_{\max}$.
- **3-Minute Steps:**
  1. Direct translators $= N(N-1)$; neutral translators $= 2N$.
  2. For STL sagitta: $\phi_{\max} = 2\arccos(1 - e_{\max}/R)$ (or quick estimate $\phi_{\max} \approx \sqrt{8 e_{\max}/R}$ in radians).
  3. Minimum facets: $n_{\min} = \lceil 360^{\circ}/\phi_{\max\text{ (deg)}} \rceil$ (always round **up**).
- **Traps & conventions:** Plugging diameter $D$ instead of radius $R$ into $e = R(1 - \cos(\phi/2))$; mixing radians and degrees when dividing $360^{\circ}$ by $\phi_{\max}$.
- **Sanity check:** For $e/R \approx 0.001$, $\phi_{\max} \approx \sqrt{0.008} \approx 0.089\ \text{rad} \approx 5.1^{\circ}$ (about $70$ facets around a full circle).

## Appendix A. Formula Sheet

| Topic | Quantity / Rule | Formula | Units / Notes |
|---|---|---|---|
| **Sheet Metal** | K-factor | $K = t / T$ | Dimensionless ($0.30$–$0.50$) |
| **Sheet Metal** | Neutral bend radius | $R_n = R + KT$ | mm or in |
| **Sheet Metal** | Bend Allowance ($BA$) | $BA = \dfrac{\pi}{180}\,\theta\,(R + KT)$ | $\theta$ = bend sweep angle (deg) |
| **Sheet Metal** | Outside Setback ($OSSB$) | $OSSB = (R + T)\tan(\theta/2)$ | Equals $R + T$ for $\theta = 90^{\circ}$ |
| **Sheet Metal** | Bend Deduction ($BD$) | $BD = 2\,OSSB - BA$ | Subtract per bend from outside dims |
| **Sheet Metal** | Developed flat length | $L_{\text{flat}} = \sum L_i - \sum BD_j = \sum L_{\text{flat, straight}} + \sum BA_j$ | mm or in |
| **Surfacing** | Cubic Bezier curve | $\mathbf{P}(u) = (1-u)^3\mathbf{P}_0 + 3u(1-u)^2\mathbf{P}_1 + 3u^2(1-u)\mathbf{P}_2 + u^3\mathbf{P}_3$ | $u \in [0, 1]$ |
| **Surfacing** | NURBS curve | $\mathbf{P}(u) = \dfrac{\sum N_{i,p}(u)\,w_i\,\mathbf{P}_i}{\sum N_{i,p}(u)\,w_i}$ | $w_i > 0$ rational weights |
| **GD&T** | True Position area gain | $A_{\text{circle}} / A_{\text{square}} = \pi / 2 \approx 1.5708$ | $+57.1\%$ larger zone |
| **GD&T** | Actual True Position error | $t_{\text{actual}} = 2\sqrt{(\Delta x)^2 + (\Delta y)^2}$ | Diameter ($\varnothing$) zone |
| **GD&T** | Floating fastener formula | $T = H_{\text{MMC}} - F_{\text{MMC}}$ | Applied to each mating part at `(M)` |
| **GD&T** | Fixed fastener formula | $T_1 + T_2 = H_{\text{MMC}} - F_{\text{MMC}}$ | Equal split: $T = (H_{\text{MMC}} - F_{\text{MMC}})/2$ |
| **GD&T** | MMB datum shift (bore) | $\text{MMB} = B_{\text{MMC}} - t_{\text{geom}}$; $\text{Shift} = \text{AME} - \text{MMB}$ | Rigid pattern shift only |
| **Data Exchange** | Translator count ($N$ systems) | Direct $= N(N-1)$; Neutral $= 2N$ | Neutral wins for $N \ge 4$ |
| **Data Exchange** | STL chordal error (sagitta) | $e = R\!\left(1 - \cos\dfrac{\phi}{2}\right) \approx \dfrac{R\phi^2}{8}$ | $\phi = 2\pi/n$ rad; $n_{\min} = \lceil 360^{\circ}/\phi_{\max} \rceil$ |

## Appendix B. Board Traps

1. **Adding Bend Allowance ($BA$) to outside dimensions:** Outside leg lengths measured to the apex already double-count the bend corner. Always **subtract $BD$** from outside dimensions, or **add $BA$** only to straight flat legs ($L - OSSB$).
2. **Bend angle vs. included angle:** A flange folded to a $60^{\circ}$ included V-angle sweeps through a bend angle of $\theta = 180^{\circ} - 60^{\circ} = 120^{\circ}$. Always plug the **sweep angle $\theta$** into $BA$ and $OSSB$.
3. **Confusing Bezier global control with B-spline local control:** Moving one control point on a Bezier curve shifts the entire curve; B-splines and NURBS confine the change to a local knot span.
4. **Assuming $G^1$ tangent fillets are reflection-smooth:** A standard circular fillet meeting a flat face is $G^1$ (curvature jumps from $0$ to $1/R$) and creates a visible highlight kink. Class-A automotive surfaces require $G^2$ curvature continuity.
5. **Reversing AWS A2.4 arrow side and other side:** In AWS A2.4, symbols **below** the reference line mean the **arrow side**, and symbols **above** mean the **other side**.
6. **Treating Weldment Cut Lists as Assembly BOMs:** A structural frame modeled as a multibody weldment uses a **Cut List** (tabulating profile cut lengths and miter angles), whereas multi-part assemblies use a **BOM**.
7. **Forgetting the factor of 2 in CMM True Position:** Radial offset $r = \sqrt{\Delta x^2 + \Delta y^2}$ must be multiplied by **2** before comparing against a cylindrical $\varnothing$ positional tolerance.
8. **Adding MMB datum shift to individual hole bonus tolerance:** Bonus tolerance relaxes each hole independently; datum shift moves the **entire pattern rigidly** without relaxing hole-to-hole spacing.
9. **Using Floating Fastener formula on a tapped hole:** If one part has tapped threads or press-fit studs, you must use the **Fixed Fastener** formula ($T_1 + T_2 = H_{\text{MMC}} - F_{\text{MMC}}$) and add a **Projected Tolerance Zone `(P)`** to prevent bolt tilt interference.
10. **Assuming ASME Y14.5-2018 still has 14 symbols or matches ISO's default:** ASME Y14.5-2018 removed **Concentricity** and **Symmetry** (12 active symbols) and defaults to **Rule #1 (Envelope Principle)**, whereas ISO 8015 / ISO 1101 defaults to the **Independency Principle** unless `(E)` is specified.
11. **Exporting IGES or STL for CNC machining:** IGES drops solid B-Rep topology (causing surface gaps) and STL approximates curves with unitless triangles. Always export **STEP AP242** (or native Parasolid) for CAM and FEA.
12. **Ignoring units in STL files:** STL stores raw coordinates with no unit header, and inscribed facets shrink 3D-printed bores radially by $e = R(1 - \cos(\phi/2))$. Use **3MF** or verify millimeter export units and fine chordal tolerance.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapters / Clauses Used | Sections Mapped |
|---|---|---|
| Planchard, *Engineering Design with SolidWorks 2023* | Ch. 9 (Drawings), Ch. 11 (Sheet Metal), Ch. 12 (Surface Modeling) | Sec. 1, 2, 3, 7 |
| Tickoo, *SolidWorks 2023 for Designers* (21st ed.) | Ch. 12 (Drawings), Ch. 14 (Sheet Metal), Ch. 15 (Surfaces), Ch. 16 (Weldments) | Sec. 1, 2, 3 |
| Zeid, *Mastering CAD/CAM* (2nd ed.) | Ch. 4 (Curves), Ch. 5 (Surfaces), Ch. 11 (CAD Data Exchange) | Sec. 2, 6, 7 |
| Cogorno, *GD&T for Mechanical Design* (3rd ed.) | Ch. 4–5 (Datums, Targets, MMB), Ch. 8 (Position & Fasteners), Ch. 9–11 (Profile, Composite) | Sec. 4, 5 |
| ASME Y14.5-2018; ASME Y14.41; AWS A2.4; ISO 1101; ISO 8015; ISO 10303 (STEP) | Datum Reference Frames, MMB/LMB, Fastener & Profile rules, MBD/PMI, Weld symbols, STEP AP242 | Sec. 3, 4, 5, 6, 7 |

### Figure Specifications (`Images/`)

| File (`.webp`) | Section | Content Summary | Basis |
|---|---|---|---|
| `cadspec-01-sheet-metal-bend-geometry.webp` | Sec. 1 | Press-brake bend cross-section ($R$, $T$, $KT$, $OSSB$) and U-channel flat-pattern equivalence (Worked Example 1) | Planchard Ch. 11; Tickoo Ch. 14 |
| `cadspec-02-nurbs-and-surface-continuity.webp` | Sec. 2 | Cubic Bezier curve with control polygon and convex hull (Worked Example 2); $G^0$, $G^1$, and $G^2$ continuity with curvature combs | Zeid Ch. 4–5; Planchard Ch. 12 |
| `cadspec-03-flat-pattern-and-weld-symbol.webp` | Sec. 3 | 1:1 sheet-metal flat pattern with bend lines, bend notes, and relief notches; AWS A2.4 welding symbol anatomy | Planchard Ch. 11; AWS A2.4 |
| `cadspec-04-321-datum-frame-and-targets.webp` | Sec. 4 | 3-2-1 Datum Reference Frame locking 6 DOF on a bracket; ASME Y14.5 datum target symbols and MMB shift vs. bonus summary | ASME Y14.5-2018; Cogorno Ch. 4–5 |
| `cadspec-05-true-position-and-fastener-zones.webp` | Sec. 5 | Coordinate square vs. circumscribed $\varnothing$ True Position (+57.1% area, Worked Example 4); floating vs. fixed fastener with `(P)` zone | ASME Y14.5-2018; Cogorno Ch. 8 |
| `cadspec-06-cad-data-exchange-and-stl-chord-error.webp` | Sec. 6 | Direct $N(N-1)$ vs. neutral $2N$ translator scaling; STL polygonal tessellation showing chordal sagitta $e = R(1 - \cos(\phi/2))$ | Zeid Ch. 11 |
| `cadspec-07-cad-to-manufacturing-digital-thread.webp` | Sec. 7 | End-to-end digital thread from specialized 3D CAD to GD&T/MBD release, neutral file routing, and shop fabrication/metrology | ASME Y14.41; ASME Y14.5-2018; Zeid Ch. 11 |
