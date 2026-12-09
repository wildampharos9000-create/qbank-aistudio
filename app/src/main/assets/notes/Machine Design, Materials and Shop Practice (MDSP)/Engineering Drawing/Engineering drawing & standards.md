---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Engineering Drawing
topic: "Engineering drawing & standards"
subtopic:
  - Standards & Conventions
  - Alphabet of Lines
  - Lettering & Sketching
  - Projection Systems
  - Engineering drawing concepts and definitions
  - Engineering drawing calculations and applications
concepts:
  - standard vs code
  - ISO, ASME Y14 and PNS drafting standards
  - ISO A-series and ANSI sheet sizes
  - title block, revision block and bill of materials
  - drawing scales (full, reduced, enlarged)
  - alphabet of lines and line precedence
  - single-stroke Gothic lettering and pencil grades
  - freehand technical sketching and proportioning
  - geometric constructions and tangencies
  - first-angle and third-angle projection systems
  - drawing-level limits, tolerances and allowance
sources:
  - "Giesecke et al., Technical Drawing with Engineering Graphics, 15th ed., Ch. 1-5"
  - "French, Vierck & Foster, Engineering Drawing and Graphic Technology, 14th ed., Ch. 1-5"
  - "ISO 216, ISO 128, ISO 5455, ISO 5456-2, ISO 5457, ISO 3098; ASME Y14.1, Y14.2, Y14.3, Y14.5; PNS/ISO"
  - "Budynas & Nisbett, Shigley's Mechanical Engineering Design, 11th ed., Ch. 1 (Codes and Standards)"
status: unread
board-subject: MD
tags:
  - engineering-drawing
  - reading-pack
semester: 1st Year - 2nd Semester
needs:
  - "[[Plane and Solid Geometry (Mensuration)]]"
---
# Engineering drawing and standards

> [!abstract] Overview
> - **Section 1** defines the difference between a **standard** and a **code**, and maps the drafting standards used in mechanical engineering (ISO, ASME Y14, and PNS).
> - **Section 2** derives the ISO 216 sheet-size system (A0 to A4), compares it with ANSI A to E, lays out the title block, revision block, and bill of materials, and works scale and sheet-sizing problems (Worked Examples 1 and 2).
> - **Section 3** presents the **Alphabet of Lines** (ASME Y14.2 / ISO 128), line weights and dash proportions, and the **precedence of lines** when edges coincide.
> - **Section 4** covers single-stroke Commercial Gothic lettering, graphite lead grades, drafting instruments, and freehand technical sketching.
> - **Section 5** builds geometric constructions, external and internal circle tangencies, and classical engineering curves (Worked Example 3).
> - **Section 6** contrasts **first-angle (ISO)** and **third-angle (ASME)** orthographic projection systems, their six-view layouts, and their title-block symbols.
> - **Section 7** introduces drawing-level limits, tolerances, and allowances (Worked Example 4) and points to [[Tolerances and Manufacturing Allowances]] for full ISO 286 fits.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Giesecke et al., *Technical Drawing with Engineering Graphics* (15th ed., Chapters 1 to 5), cited as *(Giesecke Ch. n)*; French, Vierck & Foster, *Engineering Drawing and Graphic Technology* (14th ed., Chapters 1 to 5), cited as *(French Ch. n)*; Budynas & Nisbett, *Shigley's Mechanical Engineering Design* (11th ed., Chapter 1), cited as *(Shigley Ch. 1)*; and international/national drafting standards cited directly by number (ISO 216, ISO 128, ISO 3098, ISO 5455, ISO 5456-2, ISO 5457; ASME Y14.1, Y14.2, Y14.3, Y14.5; PNS/ISO).

**How to read this pack.** Sections 1, 3, 4, and 6 are rule-based conventions and definitions tested directly as conceptual questions. Sections 2, 5, and 7 pair those conventions with short geometric and arithmetic calculations (scales, sheet dimensions, tangent-arc centers, and tolerance limits).

**Assumed background.** Plane triangles, circles, tangents, and basic mensuration from [[Plane and Solid Geometry (Mensuration)]]. Orthographic multiview construction, auxiliary views, sections, pictorials, and full working drawings continue in [[Projections, sections & working drawings]]; CAD layer and coordinate workflows continue in [[2D CAD fundamentals]]; full ISO 286 limits and fits live in [[Tolerances and Manufacturing Allowances]].

## 1. Standards, codes and governing bodies

![[ed-00-standards-hierarchy.webp|480]]
*Hierarchy of international (ISO), US (ASME), and Philippine (PNS/PSME) engineering drawing standards.*

A mechanical drawing is a legal and manufacturing contract. A designer in Manila sends a drawing of a pump shaft to a machine shop in Cebu or Osaka, and the machinist must turn the exact part without calling to ask what a dashed line means or whether a hole goes all the way through. Without shared rules, every shop would invent its own shorthand, and interchangeable parts would fail to assemble. Drafting standards remove that ambiguity by fixing line weights, symbols, paper formats, and projection directions before a single line is drawn. *(Giesecke Ch. 1; French Ch. 1)*

> [!tip] Quick fact
> A **standard** achieves **uniformity, efficiency, and specified quality** for parts, materials, or processes. A **code** achieves a **specified degree of safety, efficiency, and performance** for analysis, design, manufacture, and construction.

> [!info] Standard
> A **standard** is a set of specifications for parts, materials, or processes intended to achieve **uniformity, efficiency, and a specified quality**.
>
> Example: ISO 216 fixes A4 paper at $210 \times 297\text{ mm}$ so printers, folders, and drawing cabinets match across countries; ASME Y14.2 fixes line widths so every reader separates visible edges from hidden edges.
>
> *(Shigley Ch. 1, p. 13)*

> [!info] Code
> A **code** is a set of specifications for the analysis, design, manufacture, and construction of something, whose purpose is to achieve a specified degree of **safety, efficiency, and performance or quality**.
>
> Example: the ASME Boiler and Pressure Vessel Code (BPVC) and the Philippine Mechanical Engineering (PSME) Code set minimum wall thicknesses, inspection rules, and safety margins to prevent structural or pressure-vessel failure.
>
> *(Shigley Ch. 1, p. 13)*

The practical distinction matters in engineering practice and on the board exam. **A standard governs interchangeability and uniform representation; a code governs safety and design compliance**, and codes are frequently adopted into law by government bodies (such as building codes or pressure-vessel regulations). *(Shigley Ch. 1)*

### 1.1 Major drafting standards organizations

| Organization | Full Name | Primary Jurisdiction | Key Mechanical Drawing Standards |
|---|---|---|---|
| **ISO** | International Organization for Standardization | Global (metric) | ISO 128 (lines), ISO 216 (paper), ISO 3098 (lettering), ISO 5455 (scales), ISO 5456-2 (orthographic projection), ISO 5457 (sheet layout) |
| **ASME / ANSI** | American Society of Mechanical Engineers / American National Standards Institute | United States, Canada, US-aligned industry | ASME Y14.1 (inch sheets), Y14.1M (metric sheets), Y14.2 (line conventions and lettering), Y14.3 (orthographic and pictorial views), Y14.5 (dimensioning and tolerancing / GD&T), Y14.100 (engineering drawing practices) |
| **PNS / BPS** | Philippine National Standards (Bureau of Philippine Standards, DTI) | Philippines | PNS/ISO adoptions of ISO technical drawing standards for local regulatory and government filings |
| **JIS** | Japanese Industrial Standards | Japan | JIS B 0001 (mechanical engineering drawings), aligned with ISO |
| **DIN** | Deutsches Institut fur Normung | Germany / Europe | DIN 476 (origin of ISO 216 A-series paper), DIN ISO 128 |
| **BS** | British Standards (BSI) | United Kingdom | BS 8888 (technical product documentation, aligned with ISO) |

*(Giesecke Ch. 1; ASME Y14.100; ISO 128)*

> [!tip] Quick fact
> **ASME Y14.2** governs line conventions and lettering. **ASME Y14.3** governs orthographic and pictorial views. **ASME Y14.5** governs dimensioning and geometric dimensioning and tolerancing (GD&T).

## 2. Drawing sheets, layout and scales

When engineering drawings are printed, folded into binders, or archived in flat-file cabinets, arbitrary paper sizes waste stock and make reproduction chaotic. Standardized sheet sizes solve this by nesting cleanly inside one another and leaving dedicated margins for binding and indexing. *(ISO 5457; ASME Y14.1)*

### 2.1 ISO 216 A-series and ANSI sheet sizes

The **ISO 216 A-series** is built from two mathematical constraints:
1. Every sheet has the same aspect ratio $L / W = r$ so that cutting a sheet in half across its long side produces two smaller sheets with the exact same shape.
2. The base sheet **A0** has an area of exactly $1\text{ m}^2$.

If a sheet of length $L$ and width $W$ is halved along $L$, the new sheet has length $W$ and width $L/2$. Preserving similarity requires:

$$\frac{L}{W} = \frac{W}{L/2} \implies L^2 = 2W^2 \implies \frac{L}{W} = \sqrt{2} \approx 1.4142$$

Combining $L/W = \sqrt{2}$ with $L \cdot W = 1\text{ m}^2$ gives $W = 2^{-1/4}\text{ m} \approx 0.8409\text{ m}$ and $L = 2^{1/4}\text{ m} \approx 1.1892\text{ m}$, which ISO 216 rounds to the nearest millimeter as **$841 \times 1189\text{ mm}$**. Each step down (A0 to A1 to A2 to A3 to A4) halves the area and divides linear dimensions by $\sqrt{2}$. *(ISO 216; Giesecke Ch. 2)*

> [!tip] Quick fact
> **ISO A-series aspect ratio:** $L : W = \sqrt{2} : 1 \approx 1.414 : 1$. **A0 area** $= 1\text{ m}^2$ ($841 \times 1189\text{ mm}$). Each successive size halves the area: $\text{Area}(\text{A}n) = 2^{-n}\text{ m}^2$.

| ISO Size | Trimmed Dimensions ($\text{mm}$) | Exact Area ($\text{m}^2$) | Nominal Area | Typical Use |
|---|---|---|---|---|
| **A0** | $841 \times 1189$ | $0.9999$ | $1\text{ m}^2$ | Large plant layouts, full-assembly drawings |
| **A1** | $594 \times 841$ | $0.4996$ | $1/2\text{ m}^2$ | Major sub-assemblies, machine frames |
| **A2** | $420 \times 594$ | $0.2495$ | $1/4\text{ m}^2$ | Medium assemblies, multi-view parts |
| **A3** | $297 \times 420$ | $0.1247$ | $1/8\text{ m}^2$ | Standard shop detail drawings (landscape) |
| **A4** | $210 \times 297$ | $0.0624$ | $1/16\text{ m}^2$ | Small parts, bills of materials, calculation sheets |

*(ISO 216; ISO 5457)*

The **ANSI / ASME Y14.1** inch series starts from standard US letter size (**A-size**, $8.5 \times 11\text{ in.}$) and doubles the short side at each step. Because $11 / 8.5 \approx 1.294 \neq \sqrt{2}$, ANSI sheets alternate between two aspect ratios ($1.294$ and $1.545$) rather than staying geometrically similar. *(ASME Y14.1; Giesecke Ch. 2)*

| ANSI Size | Inch Dimensions ($\text{in.}$) | Metric Equivalent ($\text{mm}$) | Closest ISO Equivalent |
|---|---|---|---|
| **A** | $8.5 \times 11$ | $216 \times 279$ | A4 ($210 \times 297$) |
| **B** | $11 \times 17$ | $279 \times 432$ | A3 ($297 \times 420$) |
| **C** | $17 \times 22$ | $432 \times 559$ | A2 ($420 \times 594$) |
| **D** | $22 \times 34$ | $559 \times 864$ | A1 ($594 \times 841$) |
| **E** | $34 \times 44$ | $864 \times 1118$ | A0 ($841 \times 1189$) |

*(ASME Y14.1)*

### 2.2 Sheet layout and administrative blocks

A finished drawing sheet organizes administrative data around the perimeter so the central drawing field stays uncluttered. *(ISO 5457; ASME Y14.1; Giesecke Ch. 2)*

- **Borders and filing margin:** ISO 5457 specifies a **20 mm minimum left margin** (for hole-punching and filing) and **10 mm borders** on the top, right, and bottom for A2 to A4 sheets (20 mm on all sides is common for A0 and A1).
- **Zoning (grid reference):** Large sheets divide the border into numbered columns horizontally (right-to-left in ASME, left-to-right in ISO) and lettered rows vertically so a note or engineering change order can point directly to "Zone B3."
- **Title block:** Fixed in the **lower-right corner** (maximum width $180\text{ mm}$ in ISO 5457 so it stays visible on the front face when an A0–A3 sheet is accordion-folded to A4). It carries the part name, drawing number, company/institution, drafter/checker/approver signatures and dates, sheet number (`1 of 3`), **drawing scale**, **units** (`ALL DIMENSIONS IN MILLIMETERS`), **general tolerances**, and the **projection symbol**.
- **Revision block:** Placed in the **upper-right corner** (reading downward) to log every change after release: revision letter (`A, B, C`), zone, description of change, date, and approval signature.
- **Bill of Materials (BOM) / Parts List:** Placed on assembly drawings either **stacked directly above the title block** (item numbers reading upward so new rows can be added without erasing) or in the upper-right corner below the revision block. Columns list item/balloon number, quantity, part number, description, and material.

![[ed-01-iso-sheet-sizes-and-layout.webp|480]]
*(a) ISO 216 A-series nesting showing constant $\sqrt{2}$ aspect ratio and area halving; (b) standard ISO 5457 / ASME Y14.1 drawing sheet layout with margins, zoning, revision block, BOM, and title block. Based on ISO 216 and ISO 5457.*

### 2.3 Drawing scales

A turbine casing cannot be drawn full size on an A3 sheet, and a watch gear cannot be read at full size without a magnifier. **Drawing scale** is the linear ratio between the length drawn on the sheet and the true length of the physical object. *(ISO 5455; Giesecke Ch. 2)*

> [!info] Representative Fraction (Drawing Scale)
> The **drawing scale** (or representative fraction, $\text{RF}$) is the ratio of the linear dimension on the drawing to the corresponding actual linear dimension on the object, expressed in the same units.
>
> Formula: $\text{Scale} = \text{RF} = \dfrac{L_{\text{drawing}}}{L_{\text{actual}}}$
>
> Units: dimensionless ratio, written as $1:n$ (reduced), $1:1$ (full size), or $n:1$ (enlarged).
>
> *(ISO 5455; Giesecke Ch. 2)*

| Scale Category | Notation | Meaning | Standard ISO 5455 Ratios |
|---|---|---|---|
| **Full size** | $1:1$ | Drawing equals actual object | $1:1$ |
| **Reduced scale** | $1:n$ ($n > 1$) | Drawing is smaller than actual object | $1:2$, $1:5$, $1:10$, $1:20$, $1:50$, $1:100$, $1:200$, $1:500$, $1:1000$ |
| **Enlarged scale** | $n:1$ ($n > 1$) | Drawing is larger than actual object | $2:1$, $5:1$, $10:1$, $20:1$, $50:1$ |

*(ISO 5455)*

> [!warning] The Cardinal Rule of Scaled Dimensions
> **Regardless of the drawing scale, every numerical dimension written on the drawing must state the true full-size dimension of the finished part, never the scaled length measured on paper.** If a $100\text{ mm}$ shaft is drawn at $1:2$ scale, the line on paper is $50\text{ mm}$ long, but the dimension text reads `100`. Angular dimensions are never scaled at all: a $30^\circ$ chamfer remains $30^\circ$ at any scale.

> [!example] Worked Example 1. Verifying ISO Sheet Dimensions and Scaling Factor (ISO 216)
> **Problem.** Starting from the two ISO 216 rules for an A0 sheet ($L \cdot W = 1\text{ m}^2$ and $L/W = \sqrt{2}$), compute the exact millimeter dimensions of A0 and A4 sheets, and determine the photocopy enlargement percentage needed to scale an A4 drawing up to A3 without distortion. *(Standard exercise based on ISO 216)*
>
> **Basis.** ISO 216 geometric progression with $\text{Area}(\text{A}n) = 2^{-n}\text{ m}^2$ and constant aspect ratio $\sqrt{2}$.
>
> **Step 1. Exact dimensions of A0**
> $$L_0 \cdot W_0 = 1\text{ m}^2 \quad \text{and} \quad L_0 = \sqrt{2}\,W_0$$
> $\sqrt{2}\,W_0^2 = 1\text{ m}^2 \implies W_0 = 2^{-1/4}\text{ m} = 0.8409\text{ m} = 840.9\text{ mm} \approx 841\text{ mm}$
> $L_0 = \sqrt{2}(840.9\text{ mm}) = 1189.2\text{ mm} \approx 1189\text{ mm}$
>
> **Step 2. Exact dimensions of A4 (4 halvings from A0)**
> Each step divides linear dimensions by $\sqrt{2}$, so 4 steps divide by $(\sqrt{2})^4 = 4$:
> $W_4 = \dfrac{840.9\text{ mm}}{4} = 210.2\text{ mm} \approx 210\text{ mm}$
> $L_4 = \dfrac{1189.2\text{ mm}}{4} = 297.3\text{ mm} \approx 297\text{ mm}$
>
> **Step 3. Linear enlargement factor from A4 to A3**
> Moving one size larger multiplies every linear dimension by $\sqrt{2}$:
> $\text{Enlargement} = \sqrt{2} \times 100\% = 1.4142 \times 100\% = 141.4\%$ (standard copier setting: $141\%$).
>
> > [!success] Answer
> > **A0:** $841 \times 1189\text{ mm}$; **A4:** $210 \times 297\text{ mm}$; **A4-to-A3 enlargement:** $141.4\%$ ($141\%$).
>
> Notice that area scales by the square of the linear factor: $(\sqrt{2})^2 = 2$, so A3 has twice the area of A4 ($0.125\text{ m}^2$ vs. $0.0625\text{ m}^2$).

> [!example] Worked Example 2. Choosing a Standard Scale and Minimum ISO Sheet Size
> **Problem.** A stepped drive shaft has an actual length of $1350\text{ mm}$ and a maximum diameter of $180\text{ mm}$. It is drawn at a reduced scale of $1:5$ in landscape orientation on an ISO 5457 sheet with a $20\text{ mm}$ left filing margin and $10\text{ mm}$ margins on the top, right, and bottom. (a) Find the drawn length and diameter on paper. (b) Determine the smallest ISO A-series sheet that fits the front view inside the drawing frame. (c) What dimension should be written for the overall shaft length? *(Standard exercise based on ISO 5455 and ISO 5457)*
>
> **Basis.** $\text{RF} = 1/5$; usable sheet width $= L_{\text{sheet}} - 20\text{ mm} - 10\text{ mm}$; usable sheet height $= W_{\text{sheet}} - 10\text{ mm} - 10\text{ mm}$.
>
> **Step 1. Drawn paper dimensions at $1:5$**
> $$L_{\text{drawing}} = \text{RF} \times L_{\text{actual}}$$
> $L_{\text{drawing}} = \dfrac{1}{5} \times 1350\text{ mm} = 270.0\text{ mm}$
> $D_{\text{drawing}} = \dfrac{1}{5} \times 180\text{ mm} = 36.0\text{ mm}$
>
> **Step 2. Check smallest ISO landscape sheet**
> For **A4** ($297 \times 210\text{ mm}$ landscape):
> $\text{Usable width} = 297\text{ mm} - 20\text{ mm} - 10\text{ mm} = 267\text{ mm} < 270.0\text{ mm}$ (does not fit).
> For **A3** ($420 \times 297\text{ mm}$ landscape):
> $\text{Usable width} = 420\text{ mm} - 20\text{ mm} - 10\text{ mm} = 390\text{ mm} > 270.0\text{ mm}$ (fits with $120\text{ mm}$ margin for end view and dimension lines).
> $\text{Usable height} = 297\text{ mm} - 10\text{ mm} - 10\text{ mm} = 277\text{ mm} \gg 36.0\text{ mm}$ (fits easily above the $50\text{ mm}$ title block).
>
> **Step 3. Written dimension on the drawing**
> The dimension text always states the actual part size: **$1350$** (with `ALL DIMENSIONS IN MILLIMETERS` in the title block).
>
> > [!success] Answer
> > **(a)** $270.0\text{ mm}$ long by $36.0\text{ mm}$ diameter on paper; **(b)** **A3** ($297 \times 420\text{ mm}$); **(c)** **$1350$** (true full-size length).

## 3. Alphabet of lines and line precedence

Every line on a mechanical drawing carries a specific physical meaning through two visual attributes: **line width** (thick vs. thin) and **line pattern** (continuous, dashed, or chain). If all lines had the same thickness and pattern, a drilled block would look like an unreadable mesh of intersecting rectangles. *(ASME Y14.2; ISO 128; Giesecke Ch. 2)*

### 3.1 Two-width system and standard line types

ASME Y14.2 and ISO 128 use a **two-width system** with a **$2:1$ thickness ratio**:
- **Thick lines:** approximately $0.6\text{ mm}$ (range $0.5\text{ to }0.7\text{ mm}$). Used for visible object edges, cutting-plane lines, and short break lines so the part silhouette jumps off the page.
- **Thin lines:** approximately $0.3\text{ mm}$ (range $0.25\text{ to }0.35\text{ mm}$). Used for hidden lines, centerlines, dimension/extension lines, section hatching, phantom lines, and long break lines.

> [!tip] Quick fact
> ASME Y14.2 / ISO 128 uses a **$2:1$ line-width ratio**: thick lines $\approx 0.6\text{ mm}$ (visible, cutting-plane, short break) and thin lines $\approx 0.3\text{ mm}$ (hidden, center, dimension, extension, section, phantom, long break).

| Line Type | Weight | Pattern & Proportions | Engineering Purpose |
|---|---|---|---|
| **Visible (Object)** | Thick ($\approx 0.6\text{ mm}$) | Continuous solid | Visible outer outlines and edges of the object |
| **Hidden** | Thin ($\approx 0.3\text{ mm}$) | Short dashes ($\approx 3\text{ mm}$ dash, $1\text{ mm}$ gap) | Edges and surfaces hidden behind solid material |
| **Center** | Thin ($\approx 0.3\text{ mm}$) | Alternating long dash ($19\text{–}38\text{ mm}$) and short dash ($3\text{ mm}$), $1.5\text{ mm}$ gaps | Axes of symmetry, hole centers, bolt-circle pitch lines, paths of motion |
| **Dimension** | Thin ($\approx 0.3\text{ mm}$) | Continuous solid with arrowheads at ends | Shows extent and direction of a dimension |
| **Extension (Projection)** | Thin ($\approx 0.3\text{ mm}$) | Continuous solid; starts with $1.5\text{ mm}$ visible gap from part, extends $3\text{ mm}$ past arrowhead | Extends a feature edge out to the dimension line |
| **Leader** | Thin ($\approx 0.3\text{ mm}$) | Straight inclined line with arrowhead (to edge) or dot (inside surface) | Connects a note, hole callout, or balloon to a feature |
| **Cutting-Plane / Viewing-Plane** | Thick ($\approx 0.6\text{ mm}$) | Long dash, two short dashes (or equal heavy dashes) with $90^\circ$ arrows at ends | Locates the imaginary cut for a section view; arrows point in the **direction of sight** |
| **Section (Hatch)** | Thin ($\approx 0.3\text{ mm}$) | Parallel continuous lines (typically $45^\circ$, spaced $2\text{–}4\text{ mm}$) | Marks solid material cut by the cutting plane |
| **Phantom** | Thin ($\approx 0.3\text{ mm}$) | Long dash, two short dashes | Alternate positions of moving parts, adjacent mating parts, repeated detail |
| **Short Break** | Thick ($\approx 0.6\text{ mm}$) | Freehand irregular wavy line | Limits a short broken-out or partial view |
| **Long Break** | Thin ($\approx 0.3\text{ mm}$) | Ruled straight line with sharp zigzags | Shortens a long uniform bar, pipe, or beam to fit on the sheet |
| **Chain** | Thick ($\approx 0.6\text{ mm}$) | Alternating long and short dashes | Indicates a surface receiving special treatment (heat treatment, plating, coating) |

*(ASME Y14.2; ISO 128; Giesecke Ch. 2)*

### 3.2 Precedence of lines

In an orthographic view, a visible edge, a hidden edge, and a centerline frequently fall along the exact same line of sight. You cannot draw two patterns on top of each other cleanly, so drafting standards impose a strict priority hierarchy called the **precedence of lines**:

$$\text{Visible line} \;>\; \text{Hidden line} \;>\; \text{Centerline}$$

- **Visible over hidden and center:** The solid physical boundary closest to the observer always governs.
- **Hidden over center:** An internal void (such as a drilled hole edge) is physical geometry and takes priority over an imaginary symmetry axis; if needed, the centerline extends slightly past the feature outside the hidden line.
- **Cutting-plane line over centerline:** Where a cutting plane lies on an axis of symmetry, the thick cutting-plane line takes precedence over the thin centerline. *(Giesecke Ch. 5; ASME Y14.2)*

![[ed-02-alphabet-of-lines-and-precedence.webp|480]]
*(a) Standard Alphabet of Lines showing thick ($\approx 0.6\text{ mm}$) and thin ($\approx 0.3\text{ mm}$) weights and dash patterns; (b) precedence hierarchy for coincident lines. Based on ASME Y14.2 and ISO 128.*

> [!tip] Quick fact
> **Precedence of coincident lines:** Visible line > Hidden line > Centerline. Never draw a centerline on top of a visible or hidden edge.

## 4. Lettering, instruments and freehand sketching

A dimension that looks like `8` instead of `3` on a dim shop-floor print ruins an expensive casting. Technical lettering and line quality exist solely for **legibility, speed, and clean reproduction** (photocopying, microfilming, and scanning). *(Giesecke Ch. 3; ISO 3098)*

### 4.1 Single-stroke Commercial Gothic lettering

> [!info] Single-Stroke Commercial Gothic Lettering
> **Single-stroke Commercial Gothic** is the standard engineering lettering style: **sans-serif** characters whose stems have **uniform stroke width** equal to the width of a single pencil or pen stroke.
>
> Standard height: $3\text{ mm}$ to $3.5\text{ mm}$ ($1/8\text{ in.}$) for dimensions and notes; $5\text{ mm}$ to $7\text{ mm}$ ($3/16\text{ to }1/4\text{ in.}$) for drawing titles and section labels.
>
> *(ASME Y14.2; ISO 3098; Giesecke Ch. 3)*

Key lettering rules:
- **Uppercase by default:** ASME Y14.2 mandates **all uppercase** letters for notes and dimensions unless a unit symbol or standard abbreviation requires lowercase (such as `mm`, `kg`, `kPa`, `rpm`).
- **Vertical vs. inclined:** Either vertical ($90^\circ$) or inclined lettering is acceptable, provided one style is used consistently across the entire drawing. For inclined lettering, ISO 3098 specifies **$75^\circ$ from the horizontal** ($15^\circ$ from vertical), whereas traditional ASME / US drafting textbooks specify approximately **$68^\circ$ from the horizontal** (a $2:5$ slope).[^inclined-angle]
- **Guidelines:** Very light horizontal construction lines control uniformity: **cap line** (top of capitals), **waist line** (top of lowercase bodies, $\approx 2/3$ of cap height), **base line** (bottom of capitals), and **drop line** (bottom of lowercase descenders, $\approx 1/3$ below base line).
- **Spacing:** Space letters inside a word by **equal visual area** between adjacent characters (not equal horizontal distance: `AV` sits closer than `HI`), and leave approximately one full letter width between words. *(Giesecke Ch. 3; French Ch. 3)*

### 4.2 Graphite lead grades and drafting instruments

Drafting pencil leads are graded by clay-to-graphite ratio on a continuous spectrum from **$9\text{H}$ (hardest, lightest)** through **$\text{H}$, $\text{F}$, $\text{HB}$** to **$7\text{B}$ (softest, darkest)**. More clay makes a harder, finer point that stays sharp longer; more graphite makes a darker, softer stroke. *(Giesecke Ch. 2)*

> [!tip] Quick fact
> **Pencil grade order (hardest to softest):** $9\text{H} \to 2\text{H} \to \text{H} \to \text{F} \to \text{HB} \to \text{B} \to 7\text{B}$. **F** stands for *Fine point* (sits between H and HB). Use **4H–6H** for construction lines, **2H–3H** for thin lines, and **H–HB** for thick visible lines and lettering.

![[ed-03-gothic-lettering-and-pencil-grades.webp|480]]
*(a) Single-stroke Commercial Gothic guidelines comparing vertical ($90^\circ$) and inclined lettering; (b) graphite lead hardness scale showing standard drafting bands. Based on ISO 3098, ASME Y14.2, and Giesecke Ch. 2–3.*

Core manual drafting instruments and their geometric roles:
- **T-square / parallel straightedge:** Draws horizontal lines and provides the reference base for triangles.
- **$45^\circ$ and $30^\circ\text{–}60^\circ$ triangles:** Used singly for $30^\circ, 45^\circ, 60^\circ, 90^\circ$ lines, and **combined together to draw any multiple of $15^\circ$** ($15^\circ, 75^\circ, 105^\circ, 120^\circ, 135^\circ, 150^\circ, 165^\circ$).
- **Compass vs. dividers:** A **compass** draws circles and arcs; **dividers** transfer equal distances and step off divisions along a line or curve without marking lead.
- **Drafting scales:** Triangular **metric scales** ($1:1, 1:2, 1:5, 1:10, 1:20, 1:50, 1:100$), **civil engineer's scale** (decimal inches: 10, 20, 30, 40, 50, 60 parts per inch), and **architect's scale** (fractional inches per foot: $1/4'' = 1'$, $1/8'' = 1'$). Never use a scale as a straightedge for drawing lines, as graphite wears the graduations.
- **Irregular (French) curve:** Connects plotted points of non-circular curves (ellipses, parabolas, involutes, cam profiles) smoothly by matching at least three consecutive points per segment. *(Giesecke Ch. 2; French Ch. 2)*

### 4.3 Freehand technical sketching

Before opening CAD or laying out a formal plate, engineers communicate design concepts via **freehand technical sketches**. A good technical sketch is **not drawn to an exact ruler scale, but it must stay strictly proportional**. *(Giesecke Ch. 3)*
- **Blocking-in:** Lightly sketch the overall bounding box first, then subdivide into major rectangles, slots, and centers before darkening visible outlines.
- **Line control:** Keep your eye on the **destination endpoint**, not the pencil tip, while pulling short overlapping strokes.
- **Sketching circles:** Draw a light square whose side equals the diameter, mark the four midpoints of the sides (tangent points) and diagonals at $0.707\,r \approx 7/10$ of the half-diagonal, then connect the eight points smoothly.

## 5. Geometric constructions and tangencies

Machine components are built from straight edges, circular arcs, fillets, rounds, and mathematically defined curves such as gear involutes. Even in CAD, sketching constraints (`Tangent`, `Coincident`, `Concentric`, `Equal`) are direct digital implementations of classical Euclidean constructions. If a fillet arc is not truly tangent to the two surfaces it joins, the resulting sharp corner creates a stress riser and leaves a step in the machined toolpath. *(Giesecke Ch. 4; French Ch. 4)*

### 5.1 Basic geometric constructions

- **Bisecting a line segment $AB$:** Swing equal arcs of radius $R > AB/2$ from $A$ and $B$; the line through their two intersections is the perpendicular bisector.
- **Dividing a line $AB$ into $n$ equal parts (Thales' theorem):** Draw an auxiliary ray from $A$ at any acute angle, step off $n$ equal divisions with dividers ($1, 2, \dots, n$), connect point $n$ to $B$, and draw lines parallel to $nB$ through each division mark to intersect $AB$.
- **Regular hexagon across flats ($F$) vs. across corners ($D$):** A bolt head or nut is sized **across flats** ($F$, the wrench opening). Because a regular hexagon consists of six equilateral triangles of side $s = D/2$, the flats distance is the height of two triangles:

$$F = \frac{\sqrt{3}}{2} D \approx 0.8660\,D \qquad \Longleftrightarrow \qquad D = \frac{2}{\sqrt{3}} F \approx 1.1547\,F$$

Use a $30^\circ\text{–}60^\circ$ triangle tangent to a circle of diameter $F$ to draw a hexagon across flats, or inscribed in a circle of diameter $D$ to draw it across corners. *(Giesecke Ch. 4)*

### 5.2 Tangencies and ogee curves

Every tangency construction reduces to two geometric theorems:
1. **Line tangent to a circle:** The radius drawn to the point of tangency $T$ is **perpendicular** ($90^\circ$) to the tangent line. Therefore, the center of any arc of radius $R$ tangent to a given line lies on a line **parallel to the given line at offset distance $R$**.
2. **Circle tangent to a circle:** The point of tangency $T$ lies on the **straight line connecting the two circle centers**. The center-to-center distance $C$ is:

$$C_{\text{external}} = R_1 + R_2 \qquad \text{(circles touch externally; fillet between bosses)}$$

$$C_{\text{internal}} = |R_1 - R_2| \qquad \text{(one circle encloses the other)}$$

> [!tip] Quick fact
> **Tangent-arc center locator:** For an arc of radius $R$ tangent to a line, offset the line by $R$. For an arc of radius $R$ tangent to an existing circle of radius $R_1$, swing a construction arc of radius **$R_1 + R$** (external tangency) or **$|R - R_1|$** (internal/enclosing tangency). Always mark the exact tangent points $T_1, T_2$ along the lines of centers before darkening the arc.

An **ogee (reverse) curve** connects two parallel offset lines smoothly using two circular arcs of opposite curvature that are externally tangent to each other at an inflection point $T$. It is common in cast machine frames, S-shaped links, and piping transitions. *(Giesecke Ch. 4)*

![[ed-04-geometric-constructions-and-tangencies.webp|480]]
*(a) Construction of an external tangent fillet arc ($R = 50\text{ mm}$) joining two circular bosses ($R_1 = 30\text{ mm}$, $R_2 = 20\text{ mm}$) at $d = 120\text{ mm}$ center distance (Worked Example 3); (b) external vs. internal circle-to-circle tangency center distance rules. Based on Giesecke Ch. 4.*

> [!example] Worked Example 3. Locating a Tangent Fillet Arc Center and Tangent Points
> **Problem.** A forged machine link has two circular bosses whose centers lie on the $x$-axis at $O_1(0, 0)$ with radius $R_1 = 30\text{ mm}$ and $O_2(120, 0)$ with radius $R_2 = 20\text{ mm}$. The upper profile connects the two bosses with a concave external tangent fillet arc of radius $R = 50\text{ mm}$. (a) Find the construction-arc radii $C_1$ and $C_2$ used to locate the fillet center $O_{\text{arc}}$. (b) Compute the exact coordinates of $O_{\text{arc}}$ and the two tangent points $T_1$ and $T_2$. (c) If the lower profile instead encloses both bosses with an internal tangent arc of radius $R_{\text{enc}} = 150\text{ mm}$, find its construction radii $C_{1,\text{int}}$ and $C_{2,\text{int}}$. *(Standard geometric-construction problem based on Giesecke Ch. 4)*
>
> **Basis.** External tangency $C = R_i + R$; internal (enclosing) tangency $C = R_{\text{enc}} - R_i$; circle-circle intersection in Cartesian coordinates.
>
> **Step 1. Construction-arc radii for the external fillet ($R = 50\text{ mm}$)**
> $$C_1 = R_1 + R \qquad C_2 = R_2 + R$$
> $C_1 = 30\text{ mm} + 50\text{ mm} = 80.0\text{ mm}$
> $C_2 = 20\text{ mm} + 50\text{ mm} = 70.0\text{ mm}$
>
> **Step 2. Coordinates of fillet center $O_{\text{arc}}(x_a, y_a)$**
> The center lies at distance $C_1$ from $(0,0)$ and $C_2$ from $(d,0)$ where $d = 120\text{ mm}$:
> $$x_a = \frac{d^2 + C_1^2 - C_2^2}{2d}$$
> $x_a = \dfrac{(120\text{ mm})^2 + (80\text{ mm})^2 - (70\text{ mm})^2}{2(120\text{ mm})} = \dfrac{14400 + 6400 - 4900}{240}\text{ mm} = \dfrac{15900}{240}\text{ mm} = 66.25\text{ mm}$
> $$y_a = \sqrt{C_1^2 - x_a^2}$$
> $y_a = \sqrt{(80\text{ mm})^2 - (66.25\text{ mm})^2} = \sqrt{6400 - 4389.0625}\text{ mm} = \sqrt{2010.9375}\text{ mm} = 44.84\text{ mm}$
>
> **Step 3. Exact tangent points $T_1$ and $T_2$ along the lines of centers**
> $T_1$ lies on segment $O_1 O_{\text{arc}}$ at fraction $R_1 / C_1 = 30/80 = 0.375$ from $O_1$:
> $T_1 = \left(0.375 \times 66.25,\; 0.375 \times 44.84\right)\text{ mm} = (24.84,\; 16.82)\text{ mm}$
> $T_2$ lies on segment $O_2 O_{\text{arc}}$ at fraction $R_2 / C_2 = 20/70 = 2/7$ from $O_2$:
> $T_2 = \left(120 + \dfrac{2}{7}(66.25 - 120),\; \dfrac{2}{7}(44.84)\right)\text{ mm} = (104.64,\; 12.81)\text{ mm}$
>
> **Step 4. Construction-arc radii for the internal enclosing arc ($R_{\text{enc}} = 150\text{ mm}$)**
> $$C_{1,\text{int}} = R_{\text{enc}} - R_1 \qquad C_{2,\text{int}} = R_{\text{enc}} - R_2$$
> $C_{1,\text{int}} = 150\text{ mm} - 30\text{ mm} = 120.0\text{ mm}$
> $C_{2,\text{int}} = 150\text{ mm} - 20\text{ mm} = 130.0\text{ mm}$
>
> > [!success] Answer
> > **(a)** $C_1 = 80.0\text{ mm}$, $C_2 = 70.0\text{ mm}$; **(b)** $O_{\text{arc}} = (66.25,\; 44.84)\text{ mm}$, $T_1 = (24.84,\; 16.82)\text{ mm}$, $T_2 = (104.64,\; 12.81)\text{ mm}$; **(c)** $C_{1,\text{int}} = 120.0\text{ mm}$, $C_{2,\text{int}} = 130.0\text{ mm}$.

### 5.3 Engineering curves

| Curve | Geometric Definition | Standard Construction Method | Mechanical Engineering Application |
|---|---|---|---|
| **Ellipse** | Locus of points whose sum of distances to two foci is constant ($2a$); oblique cut of a cylinder/cone | Concentric-circle method (exact), trammel method (exact), four-center method (isometric approximation) | Isometric circles, oblique cylinder intersections, elliptical manholes |
| **Parabola** | Locus of points equidistant from a focus and a directrix; cut parallel to cone element | Parallelogram/envelope method or focus-directrix arcs | Parabolic reflectors, headlight mirrors, bending-moment diagrams |
| **Hyperbola** | Locus of points with constant difference of distances to two foci | Focus-directrix or asymptote construction | Ideal gas isotherms ($PV = C$), cooling tower shells |
| **Involute** | Path of the end of a taut string unwound from a stationary base circle (or polygon) | Step off equal arcs around base circle; draw tangents of length $s = r\theta$ | **Standard involute gear tooth profiles** (constant velocity ratio) |
| **Cycloid / Epi- & Hypocycloid** | Path of a point on a circle rolling along a straight line (cycloid), outside a circle (epicycloid), or inside a circle (hypocycloid) | Divide rolling circle into 12 parts; advance center along rolling path | Cycloidal gear teeth, watch escapements, Roots blower lobes |
| **Archimedean Spiral** | Point moving radially at constant rate while rotating at constant angular speed ($r = a\theta$) | Divide $360^\circ$ into 12 equal sectors and radial pitch into 12 equal steps | **Uniform-velocity plate cams**, scroll-compressor vanes, chuck scrolls |

*(Giesecke Ch. 4; French Ch. 4)*

## 6. First-angle and third-angle projection systems

A three-dimensional machine block has height, width, and depth, but a sheet of paper is flat. **Orthographic projection** solves this by placing the object inside an imaginary transparent box and projecting its edges perpendicularly onto the flat walls of the box, then unfolding those walls onto a single sheet. Because there are two different ways to place the object relative to the box walls, the engineering world uses two distinct projection systems: **first-angle** and **third-angle**. Reading a drawing in the wrong projection system causes a machinist to drill a hole on the left face when the designer put it on the right face. That error turns the workpiece into scrap. *(ISO 5456-2; ASME Y14.3; Giesecke Ch. 5)*

### 6.1 The four dihedral quadrants

Intersect a vertical **Frontal Plane ($V$)** and a **Horizontal Plane ($H$)** at $90^\circ$ to form four dihedral quadrants (numbered I to IV counter-clockwise when viewed from the right). To lay the views flat on paper, the horizontal plane $H$ is always rotated **$90^\circ$ clockwise** into the plane of $V$:
- **Quadrant I (First-Angle):** The top view (on $H$, behind/below) swings **down** below the front view. The two views stay cleanly separated.
- **Quadrant III (Third-Angle):** The top view (on $H$, above/in front) swings **up** above the front view. The two views stay cleanly separated.
- **Quadrants II and IV:** Rotating $H$ by $90^\circ$ clockwise causes the top view and front view to **fold directly on top of each other** so the views cannot be read separately. That geometric overlap is the sole reason engineering drawings never use second-angle or fourth-angle projection. *(French Ch. 5; Giesecke Ch. 5)*

### 6.2 First-angle (ISO) vs. third-angle (ASME) comparison

| Feature | First-Angle Projection (ISO / European) | Third-Angle Projection (ASME / US) |
|---|---|---|
| **Order from observer** | **Observer $\to$ Object $\to$ Projection Plane** (object sits *between* viewer and screen, casting a shadow onto the wall behind it) | **Observer $\to$ Projection Plane $\to$ Object** (transparent glass plane sits *between* viewer and object) |
| **Top view position** | **Below** the Front view | **Above** the Front view |
| **Bottom view position** | **Above** the Front view | **Below** the Front view |
| **Right-side view position** | To the **Left** of the Front view | To the **Right** of the Front view |
| **Left-side view position** | To the **Right** of the Front view | To the **Left** of the Front view |
| **Projection symbol (frustum of a cone)** | **Trapezoid on the left** (large end left, small end right), **concentric circles on the right** | **Concentric circles on the left**, **trapezoid on the right** (small end left, large end right) |
| **Primary regions** | Europe (ISO, DIN, BS), India, Japan (ISO-aligned), PNS/ISO | United States (ASME Y14.3), Canada, Philippines (common university and shop practice) |

*(ISO 5456-2; ASME Y14.3; Giesecke Ch. 5)*

![[ed-05-first-vs-third-angle-projection.webp|480]]
*Comparison of First-Angle (ISO) and Third-Angle (ASME) projection: observer-object-plane order, unfolded six-view placement around the Front view, and standard truncated-cone title-block symbols. Based on ISO 5456-2 and ASME Y14.3.*

> [!tip] Quick fact
> **Memory check for the projection symbol:** Look at the small end of the truncated cone. In **Third-Angle**, the small circle faces the small end of the trapezoid (circles on the **left**); you see the view on the *same* side you look from. In **First-Angle**, you look from the left and project onto the far right wall (trapezoid on the **left**, circles on the **right**).

> [!note] Philippine Practice (Convention Split)
> Philippine engineering curricula and US-aligned fabrication shops predominantly teach and draw in **third-angle projection (ASME Y14.3)**, whereas PNS/ISO standards and imported European or Asian OEM machinery drawings use **first-angle projection (ISO 5456-2)**. Never assume the system from the country of origin; **always verify the truncated-cone projection symbol in the title block first**.[^philippine-projection]

## 7. Drawing-level limits, tolerances and allowances

![[ed-06-drawing-tolerances-titleblock.webp|480]]
*Relationship between general title-block tolerances (ISO 2768), explicit feature tolerances, and resulting fit types.*

No lathe, mill, or drill produces an exact mathematical dimension like $40.000000\text{ mm}$ on every piece. If a drawing calls out a single bare number with no permitted scatter, the shop either wastes money chasing impossible precision or guesses a margin that makes mating parts seize. Every working drawing therefore pairs its nominal geometry with **limits of size** and **tolerances**, either directly beside critical dimensions or inside the title block's general tolerance table. *(ASME Y14.5; Giesecke Ch. 11; Shigley Ch. 1)*

> [!info] Limits of Size
> **Limits of size** are the **two extreme permissible sizes** of a dimension between which the actual measured size of a finished part must lie: the **upper (maximum) limit** and the **lower (minimum) limit**.
>
> Example: a hole dimensioned as $40.025 / 40.000\text{ mm}$ has an upper limit of $40.025\text{ mm}$ and a lower limit of $40.000\text{ mm}$.
>
> *(ASME Y14.5; Giesecke Ch. 11)*

> [!info] Tolerance
> **Tolerance** is the **total permissible variation** in the size of a dimension, equal to the difference between its upper and lower limits of size.
>
> Formula: $T = \text{Upper limit} - \text{Lower limit}$
>
> Units: mm (or in.); **always a positive magnitude** (unsigned).
>
> *(ASME Y14.5; Giesecke Ch. 11)*

> [!info] Allowance
> **Allowance** is the **intentional (prescribed) difference** between the maximum material conditions (MMC) of two mating parts: the **smallest hole minus the largest shaft**.
>
> Formula: $\text{Allowance} = H_{\min} - S_{\max}$
>
> A **positive allowance** guarantees minimum clearance (clearance fit); a **negative allowance** guarantees maximum interference (interference fit).
>
> *(ASME Y14.5; Giesecke Ch. 11)*

> [!tip] Quick fact
> **Tolerance vs. Allowance (top board-exam trap):** **Tolerance** belongs to a *single part* (unintentional manufacturing scatter, always positive). **Allowance** belongs to *two mating parts* (intentional design tightness or looseness, signed: $H_{\min} - S_{\max}$).

For full ISO 286 hole-basis and shaft-basis fit codes (such as `50 H7/g6`), IT grades, worst-case tolerance stack-up, and geometric dimensioning and tolerancing (GD&T) feature control frames, continue to [[Tolerances and Manufacturing Allowances]].

> [!example] Worked Example 4. Reading Limit Dimensions on a Mating Hole and Shaft
> **Problem.** An engineering drawing specifies a mating bronze bushing bore as $40.000^{+0.025}_{-0.000}\text{ mm}$ and a steel journal shaft as $39.975 / 39.950\text{ mm}$. Compute (a) the hole tolerance and shaft tolerance, (b) the allowance, (c) the maximum clearance, and (d) verify the fit using the sum-of-tolerances check. *(Standard exercise based on ASME Y14.5 and Giesecke Ch. 11)*
>
> **Basis.** $T = \text{Upper limit} - \text{Lower limit}$; $\text{Allowance} = C_{\min} = H_{\min} - S_{\max}$; $C_{\max} = H_{\max} - S_{\min}$.
>
> **Step 1. Identify limits of size**
> Hole: $H_{\max} = 40.025\text{ mm}$, $H_{\min} = 40.000\text{ mm}$.
> Shaft: $S_{\max} = 39.975\text{ mm}$, $S_{\min} = 39.950\text{ mm}$.
>
> **Step 2. Hole tolerance and shaft tolerance**
> $$T_h = H_{\max} - H_{\min} \qquad T_s = S_{\max} - S_{\min}$$
> $T_h = 40.025\text{ mm} - 40.000\text{ mm} = 0.025\text{ mm}$
> $T_s = 39.975\text{ mm} - 39.950\text{ mm} = 0.025\text{ mm}$
>
> **Step 3. Allowance (minimum clearance) and maximum clearance**
> $$\text{Allowance} = C_{\min} = H_{\min} - S_{\max}$$
> $\text{Allowance} = 40.000\text{ mm} - 39.975\text{ mm} = +0.025\text{ mm}$ (clearance fit)
> $$C_{\max} = H_{\max} - S_{\min}$$
> $C_{\max} = 40.025\text{ mm} - 39.950\text{ mm} = +0.075\text{ mm}$
>
> **Step 4. Sum-of-tolerances check**
> $$C_{\max} - C_{\min} = T_h + T_s$$
> $0.075\text{ mm} - 0.025\text{ mm} = 0.050\text{ mm} = 0.025\text{ mm} + 0.025\text{ mm}$ (verified).
>
> > [!success] Answer
> > **(a)** $T_h = 0.025\text{ mm}$, $T_s = 0.025\text{ mm}$; **(b)** $\text{Allowance} = +0.025\text{ mm}$; **(c)** $C_{\max} = 0.075\text{ mm}$; **(d)** $C_{\max} - C_{\min} = T_h + T_s = 0.050\text{ mm}$.

## 8. Self-checks

> [!question]- 1. A board question asks for "a set of specifications for parts, materials, or processes intended to achieve uniformity, efficiency, and a specified quality." Is the answer a **code** or a **standard**?
> > [!success]- Answer
> > **Standard.** A *code* covers analysis, design, manufacture, and construction with the primary purpose of achieving a specified degree of **safety**, efficiency, and performance.

> [!question]- 2. How many A4 sheets fit inside one A0 sheet, and why does halving an A0 sheet along its long side preserve the exact same shape?
> > [!success]- Answer
> > **16 A4 sheets** ($2^4 = 16$, since each step halves the area from $1\text{ m}^2$ down to $1/16\text{ m}^2$). The shape is preserved because the aspect ratio is $L/W = \sqrt{2}$, so the halved sheet has ratio $W / (L/2) = 2 / \sqrt{2} = \sqrt{2}$.

> [!question]- 3. A $240\text{ mm}$ bracket is drawn at a scale of $1:4$. How long is the line on paper, and what number is written above the dimension line?
> > [!success]- Answer
> > The line on paper is $240 / 4 = 60\text{ mm}$ long, and the number written on the drawing is still **$240$** (true full-size dimension).

> [!question]- 4. In a front orthographic view, the hidden edge of an internal slot lies directly behind a visible outer edge and directly on the part's vertical centerline. Which line is drawn?
> > [!success]- Answer
> > The **visible (object) line** is drawn. Line precedence is strictly Visible > Hidden > Centerline.

> [!question]- 5. In a title block, the projection symbol shows two concentric circles on the left and a trapezoid (narrow end facing left) on the right. Where does the **top view** sit relative to the front view?
> > [!success]- Answer
> > **Above the front view.** Concentric circles on the left is the **third-angle (ASME)** symbol, where every view sits on the same side from which the observer looks.

> [!question]- 6. Two circles of radii $R_1 = 25\text{ mm}$ and $R_2 = 15\text{ mm}$ are joined by an external tangent fillet arc of radius $R = 40\text{ mm}$. What radii do you swing from the two circle centers to locate the fillet center?
> > [!success]- Answer
> > Swing $C_1 = R_1 + R = 25 + 40 = 65\text{ mm}$ from center 1 and $C_2 = R_2 + R = 15 + 40 = 55\text{ mm}$ from center 2.

> [!question]- 7. A shaft has limits $24.980\text{ mm}$ and $24.950\text{ mm}$. What are its "limits of size" and its "tolerance"?
> > [!success]- Answer
> > **Limits of size:** $24.980\text{ mm}$ (upper) and $24.950\text{ mm}$ (lower). **Tolerance:** $24.980 - 24.950 = 0.030\text{ mm}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Drawing Scale and ISO Sheet Size
- **Spot it:** Keywords `scale 1:n`, `enlarged n:1`, `representative fraction`, `ISO A0–A4`, `photocopy enlargement`, or `minimum sheet size`.
- **3-Minute Steps:**
  1. Write $\text{RF} = L_{\text{drawing}} / L_{\text{actual}}$ (keep units identical).
  2. Multiply actual length by $\text{RF}$ to get paper length, or divide paper length by $\text{RF}$ to get actual length.
  3. For ISO paper sizing, recall A4 $= 210 \times 297\text{ mm}$ and double the short side to step up (A3 $= 297 \times 420$, A2 $= 420 \times 594$, A1 $= 594 \times 841$, A0 $= 841 \times 1189$). Subtract margins ($30\text{ mm}$ horizontal, $20\text{ mm}$ vertical) before checking fit.
- **Traps & conventions:** Never scale the numerical dimension written on the drawing, and never scale angles. Area scales by $\text{RF}^2$, not $\text{RF}$.
- **Sanity check:** A reduced scale ($1:5$) must make $L_{\text{drawing}} < L_{\text{actual}}$; an enlarged scale ($5:1$) must make $L_{\text{drawing}} > L_{\text{actual}}$.

### Pattern 2: First-Angle vs. Third-Angle Projection Identification
- **Spot it:** Keywords `first-angle`, `third-angle`, `ISO symbol`, `top view below front`, `observer between`, or `right-side view placement`.
- **3-Minute Steps:**
  1. Recall the observer order: **First-Angle** = Observer $\to$ Object $\to$ Plane (shadow on far wall); **Third-Angle** = Observer $\to$ Plane $\to$ Object (glass box in front).
  2. Map the view: in Third-Angle, Top is above and Right is on the right; in First-Angle, every view flips to the opposite side (Top below, Right on the left).
  3. Match the truncated-cone symbol: Circles on Left = Third-Angle; Trapezoid on Left = First-Angle.
- **Traps & conventions:** Second-angle and fourth-angle are never used because the top and front views overlap after rotating the horizontal plane $90^\circ$ clockwise.
- **Sanity check:** In Third-Angle, the two views of the symbol place the narrow end of the cone facing the circles.

### Pattern 3: Tangent-Arc Center Distances and Polygons
- **Spot it:** Keywords `external tangent`, `internal tangent`, `fillet radius R`, `across flats`, `across corners`.
- **3-Minute Steps:**
  1. External tangency between circles: $C = R_1 + R_2$. Internal tangency: $C = |R_1 - R_2|$.
  2. For a regular hexagon, $F = (\sqrt{3}/2)D = 0.8660\,D$.
  3. Use the law of cosines or circle-intersection formula $x = (d^2 + C_1^2 - C_2^2)/(2d)$ if coordinates are requested.
- **Traps & conventions:** Do not confuse diameter with radius when adding $R_1 + R$.
- **Sanity check:** By triangle inequality, $C_1 + C_2$ must exceed the center distance $d$ for a tangent arc to exist.

### Pattern 4: Reading limits, tolerance and allowance
- **Spot it:** Keywords `permissible variation`, `two extreme permissible sizes`, `limits`, `tolerance`, `allowance`, `clearance`, `interference`.
- **3-Minute Steps:**
  1. Extract $H_{\max}, H_{\min}$ and $S_{\max}, S_{\min}$.
  2. Tolerance of each part: $T = \text{Upper} - \text{Lower}$ (always positive).
  3. Allowance $= H_{\min} - S_{\max}$; maximum clearance $= H_{\max} - S_{\min}$.
- **Traps & conventions:** "Two extreme permissible sizes" = **limits**; "permissible variation in size" = **tolerance**; "intentional difference between mating parts" = **allowance**.
- **Sanity check:** $C_{\max} - C_{\min} = T_h + T_s$ must hold identically.

## Appendix A. Formula Sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| **ISO 216 aspect ratio** | $L / W = \sqrt{2} \approx 1.4142$ | $L$ length, $W$ width ($\text{mm}$) |
| **ISO A-series sheet area** | $A_n = 2^{-n}\text{ m}^2$ | $n = 0, 1, 2, 3, 4$ (A0 to A4) |
| **Drawing scale (RF)** | $\text{RF} = \dfrac{L_{\text{drawing}}}{L_{\text{actual}}}$ | Dimensionless ($1:n$ reduced, $n:1$ enlarged) |
| **Area scale factor** | $\dfrac{A_{\text{drawing}}}{A_{\text{actual}}} = \text{RF}^2$ | Dimensionless |
| **Regular hexagon across flats** | $F = \dfrac{\sqrt{3}}{2}D \approx 0.8660\,D$ | $F$ across flats, $D$ across corners ($\text{mm}$) |
| **External circle tangency** | $C = R_1 + R_2$ | $C$ center distance, $R_1, R_2$ radii ($\text{mm}$) |
| **Internal circle tangency** | $C = |R_1 - R_2|$ | $C$ center distance, $R_1, R_2$ radii ($\text{mm}$) |
| **Circle-intersection abscissa** | $x = \dfrac{d^2 + C_1^2 - C_2^2}{2d}$ | $d$ base center distance ($\text{mm}$) |
| **Tolerance** | $T = \text{Upper limit} - \text{Lower limit}$ | Always positive ($\text{mm}$ or $\text{in.}$) |
| **Allowance (minimum clearance)** | $\text{Allowance} = H_{\min} - S_{\max}$ | Signed ($\text{mm}$ or $\text{in.}$); $>0$ clearance, $<0$ interference |
| **Maximum clearance** | $C_{\max} = H_{\max} - S_{\min}$ | $\text{mm}$ or $\text{in.}$ |
| **Clearance-tolerance check** | $C_{\max} - C_{\min} = T_h + T_s$ | $\text{mm}$ or $\text{in.}$ |

## Appendix B. Board Traps

1. **Standard vs. Code:** A *standard* aims at **uniformity, efficiency, and specified quality** (parts, materials, processes). A *code* aims at **safety, efficiency, and performance** (analysis, design, manufacture, construction). Do not swap them.
2. **Tolerance vs. Limits vs. Allowance:** *Limits* are the two extreme sizes; *tolerance* is the positive difference between them for one part; *allowance* is the intentional difference between the MMC of two mating parts ($H_{\min} - S_{\max}$).
3. **"Drawing" in drafting vs. metalworking:** In MDSP board theory questions, **drawing out** (lengthening a bar by reducing cross-section), **cold drawing** (producing *hard drawn* wire/bar), and **spinning** (a special sheet-forming case of drawing) are **plastic metal-forming processes**, not technical drafting. Read the stem carefully before answering.
4. **Scaling written dimensions:** Drawing a part at $1:2$ or $2:1$ changes only the physical length of the line on paper; the **printed dimension number** always equals the true part size, and angles never change.
5. **ISO vs. ANSI aspect ratio:** ISO A-series sheets maintain $L/W = \sqrt{2}$ across every size; ANSI A–E sheets do **not** have a constant aspect ratio.
6. **Precedence of lines:** Visible > Hidden > Centerline. A hidden line overrides a centerline, never the reverse.
7. **Cutting-plane arrowheads:** Arrows on a cutting-plane line point in the **direction of sight** (the direction you look at the cut surface).
8. **First-angle vs. Third-angle view flip:** In First-Angle (ISO), the Top view sits **below** the Front view and the Right-side view sits on the **left**. Students trained only in ASME third-angle frequently invert these on ISO questions.
9. **Second-angle and fourth-angle quadrants:** Never used in orthographic projection because rotating the horizontal plane $90^\circ$ clockwise makes the top and front views overlap.
10. **Pencil grade `F`:** `F` stands for *Fine point* and sits between `H` and `HB` (`2H - H - F - HB - B`).
11. **Combined triangles angle step:** A $45^\circ$ triangle paired with a $30^\circ\text{–}60^\circ$ triangle produces angles in **$15^\circ$ increments**, not $10^\circ$.
12. **Extension line gap:** An extension line never touches the visible outline of the part; it leaves a small visible gap ($\approx 1.5\text{ mm}$) so the reader does not mistake it for part of the object geometry.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapters / Clauses | Pack Sections |
|---|---|---|
| Budynas & Nisbett, *Shigley's Mechanical Engineering Design* (11th ed.) | Ch. 1 (Codes and Standards, p. 13) | Section 1 |
| ISO 216, ISO 5455, ISO 5457; ASME Y14.1 | Sheet sizes, layout, scales | Section 2, Worked Examples 1–2 |
| ASME Y14.2, ISO 128 | Alphabet of lines, line widths, precedence | Section 3 |
| ISO 3098; Giesecke Ch. 2–3; French Ch. 2–3 | Single-stroke Gothic lettering, lead grades, instruments, sketching | Section 4 |
| Giesecke Ch. 4; French Ch. 4 | Geometric constructions, tangencies, engineering curves | Section 5, Worked Example 3 |
| ISO 5456-2; ASME Y14.3; Giesecke Ch. 5; French Ch. 5 | First-angle and third-angle projection systems | Section 6 |
| ASME Y14.5; Giesecke Ch. 11 | Drawing-level limits, tolerances, allowances | Section 7, Worked Example 4 |

### Figure Specifications (`Images/`)

All five figures are generated as `.webp` files ready to drop into `Machine Design, Materials and Shop Practice (MDSP)/Engineering Drawing/Images/`:

| Filename | Section | Content & Drawing Specification |
|---|---|---|
| `ed-01-iso-sheet-sizes-and-layout.webp` | Section 2.2 | Side-by-side: (a) ISO 216 A0–A4 nested rectangles ($L/W = \sqrt{2}$); (b) ISO 5457 / ASME Y14.1 sheet layout with 20 mm left filing margin, 10 mm borders, zoning, revision block, BOM, and title block |
| `ed-02-alphabet-of-lines-and-precedence.webp` | Section 3.2 | (a) Nine standard ASME Y14.2 / ISO 128 line types with thick ($\approx 0.6\text{ mm}$) and thin ($\approx 0.3\text{ mm}$) weights; (b) precedence hierarchy diagram (Visible > Hidden > Centerline) |
| `ed-03-gothic-lettering-and-pencil-grades.webp` | Section 4.2 | (a) Single-stroke Commercial Gothic guidelines (cap, waist, base, drop) for vertical ($90^\circ$) vs. inclined lettering; (b) 9H to 7B graphite hardness scale with drafting use bands |
| `ed-04-geometric-constructions-and-tangencies.webp` | Section 5.2 | (a) Worked Example 3 machine-link tangent fillet construction ($O_1(0,0), R_1=30$; $O_2(120,0), R_2=20$; $R=50$, $O_{\text{arc}}(66.25, 44.84)$, $T_1, T_2$); (b) external ($C = R_1+R_2$) vs. internal ($C = |R_1-R_2|$) tangency laws |
| `ed-05-first-vs-third-angle-projection.webp` | Section 6.2 | Side-by-side comparison of First-Angle (ISO) vs. Third-Angle (ASME) observer-object-plane order, six-view layouts around Front view, and truncated-cone projection symbols |

[^inclined-angle]: ISO 3098-2 specifies an inclination of $75^\circ$ from the horizontal ($15^\circ$ from vertical) for inclined technical lettering, whereas classic US/ASME drafting texts (Giesecke Ch. 3; French Ch. 3) teach a $2:5$ slope corresponding to $\arctan(5/2) \approx 68.2^\circ$ (rounded to $68^\circ$). Both angles appear in Philippine board review materials; recognize $68^\circ$ for ASME/US questions and $75^\circ$ for ISO questions.

[^philippine-projection]: While PNS/ISO standards adopt ISO 5456-2 (which permits both first-angle and third-angle provided the projection symbol is shown, with first-angle traditional in Europe), Philippine BSME drafting courses and many local machine shops default to ASME Y14.3 third-angle projection. Always read the title-block projection symbol before interpreting any multiview drawing.
