---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Forming, forging & other processes"
subtopic:
  - "Sheet-metal & press work"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - Sheet versus plate thickness and press tooling
  - Simple, compound, combination and progressive dies
  - Shearing operations (blanking, piercing, notching, slitting, trimming, lancing, parting)
  - Die clearance and punch/die sizing rules
  - Cutting force, factor-of-safety exclusion and the 80*d*t shop rule
  - Punching energy, flywheel power and multi-hole stroke capacity
  - V-bending, edge bending, neutral axis shift, bend allowance and springback
  - Deep drawing ratio, Limiting Drawing Ratio (LDR), drawing and blank-holder forces
  - Deep drawing defects (wrinkling, tearing, earing, galling, stretcher strains)
  - Stretch forming, spinning, roll forming, hydroforming and high-energy-rate forming
sources:
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 20 (Sheet Metalworking)"
  - "Kalpakjian and Schmid, Manufacturing Engineering and Technology, Ch. 16 (Sheet-Metal Forming Processes)"
  - "Machinery's Handbook / Cleveland Steel Tool punching rule for mild steel (80*d*t)"
tags:
  - manufacturing
  - sheet-metal
  - press-work
  - shearing
  - bending
  - deep-drawing
needs:
  - "[[Bulk Deformation and Metal Forming]]"
---

# Sheet Metal Forming Processes

> [!abstract] Overview
> - **Section 1:** sheet-versus-plate thickness limits, formability properties, and press-die types (simple, compound, combination, progressive).
> - **Section 2:** shearing operations (blanking, piercing, notching, slitting, trimming, lancing, parting), cut-edge mechanics, die clearance, and punch-versus-die sizing rules (Worked Example 1).
> - **Section 3:** cutting force $F = S t L$, why factor of safety is excluded, the Cleveland Steel Tool $80 d t$ shop rule, multi-hole stroke capacity, punch energy, flywheel power, and energy-limited width or thickness (Worked Examples 2 to 6).
> - **Section 4:** V-bending and edge bending, neutral axis shift, bend allowance, springback recovery, and bending force (Worked Example 7).
> - **Section 5:** deep drawing mechanics, blank diameter, Drawing Ratio, Limiting Drawing Ratio ($\text{LDR}$), thickness-to-diameter check, drawing and blank-holder forces, and five common defects (Worked Example 8).
> - **Section 6:** stretch forming, conventional and shear spinning (sine law), roll forming, hydroforming, and high-energy-rate forming (explosive and electromagnetic).
> - **Section 7 and Appendices:** folded self-checks, the 3-Minute Solving Guide, Formula Sheet, Board Traps, and Source Index.

**Sources.** Theory, process classifications, and analytical relations follow Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Chapter 20, Sheet Metalworking) and Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Chapter 16, Sheet-Metal Forming Processes), both cited by chapter. The mild-steel punching shop rule ($F_{\text{tons}} \approx 80 d t$) follows Cleveland Steel Tool practice as tabulated in *Machinery's Handbook*. Convention splits between textbook equations and Philippine ME board calculation shortcuts are flagged alongside the physics and collected in Appendix B.

**How to read this pack.** Sections 1 and 6 are mostly descriptive and appear on the board as terminology, process selection, and defect-cause questions. Sections 2 through 5 combine mechanism diagrams with the press-force, energy, bend-allowance, and drawing-ratio calculations that make up roughly half of the board items in this topic.

**Assumed background.** Basic sheet-metal gauge conventions and hand/brake work in [[Workshop Theory and Practice Overview|Workshop Theory and Practice]], average shear stress and ultimate shear strength in [[Stress, Strain and Mechanical Properties]], strain hardening and anisotropy in [[Mechanical Properties, Dislocations and Strengthening]], and flywheel energy storage in [[Flywheels]].

---

## 1. Classification of sheet metal operations and press tooling

### 1.1 Sheet, plate and foil thickness conventions

Sheet metalworking covers cutting and forming processes performed on relatively thin metal stock, almost always **cold worked** at room temperature so that surface finish stays bright, dimensional tolerances hold tightly, and oxide scale does not form *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*. Stock is grouped by thickness into three shop regimes:

> [!info] Sheet, plate, and foil
> - **Foil:** flat-rolled metal thinner than about $0.15\text{ mm}$ ($0.006\text{ in}$).
> - **Sheet:** flat-rolled metal from roughly $0.4\text{ mm}$ ($\frac{1}{64}\text{ in}$) up to $6\text{ mm}$ ($\frac{1}{4}\text{ in}$), supplied as flat blanks or coiled strip.
> - **Plate:** flat stock thicker than $6\text{ mm}$ ($\frac{1}{4}\text{ in}$), which generally requires heavy hydraulic presses, hot forming, or structural shearing rather than high-speed mechanical stamping.
>
> *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*

Because sheet thickness $t$ is small compared with the surface dimensions of the part, bending and stretching stresses dominate, while through-thickness shear becomes important mainly during blanking, piercing, and sharp bending. Most sheet-metal operations fall into three mechanical groups: **shearing (cutting)** along a closed or open contour, **bending** around a straight axis, and **deep drawing** of a flat blank into a hollow cup or box *(Groover, Ch. 20)*.

> [!tip] Quick fact
> - Almost all sheet metalworking is performed **cold**; warm or hot sheet forming is reserved for very thick plate, brittle alloys (titanium, magnesium), or severe bends.
> - **High ductility**, **low yield-to-tensile ratio** ($Y / TS$), **fine grain size**, and **high strain-hardening exponent** ($n$) improve sheet formability.
> - Commercial sheet is produced by cold rolling, which creates **planar anisotropy** (different ductility along and across the rolling direction) and **normal anisotropy** (resistance to thinning).

### 1.2 Mechanical presses and die classifications

Sheet-metal cutting and forming are performed on **stamping presses** (mechanical crank/eccentric presses with a flywheel for high-speed blanking and shallow forming, or hydraulic presses for slow, constant-force deep drawing). The tooling mounted in the press consists of a **punch** (male tool attached to the moving ram), a **die** (female tool bolted to the stationary bolster), a **stripper plate** (holds the strip down so it does not lift with the returning punch), and **stops or pilots** that locate the strip between strokes *(Groover, Ch. 20)*.

| Die Type | Stations | Operations per Stroke | Strip Feed | Primary Advantage and Use |
|---|---|---|---|---|
| **Simple (single-station)** | 1 | 1 cut or 1 bend | Manual or single stop | Low tooling cost; low-to-medium production runs |
| **Compound** | 1 | 2 or more cuts simultaneously (e.g., pierce + blank) | Stationary during cut | High concentricity between hole and outer contour (washers) |
| **Combination** | 1 | Cutting + non-cutting simultaneously (e.g., blank + draw) | Stationary during stroke | Combines shearing and forming in one station |
| **Progressive** | 2 or more | 1 finished part per stroke once strip fills all stations | Advances one pitch per stroke | Highest production rate; uses pilots for registration |

![[d4b-4-die-types.png|560]]
*Fig. 1. Comparison of simple, compound, and progressive press dies. Adapted from Groover, Ch. 20, and Kalpakjian & Schmid, Ch. 16.*

> [!info] Progressive die versus compound die
> A **compound die** performs two or more cutting operations at the **same station** during a single press stroke, so the hole and outer edge share a rigid concentric tool axis. A **progressive die** spaces multiple stations along a linear strip; the coil advances one pitch between strokes, and **pilots** enter previously pierced holes to align the strip before the next cut or bend occurs. *(Groover, Ch. 20)*

> [!tip] Quick fact
> - **Compound die:** multiple cuts at **one station**; best for **concentricity** (such as flat washers).
> - **Progressive die:** multiple stations along a feeding strip; best for **mass production** of complex stamped parts.
> - **Transfer die:** individual pre-cut blanks moved between stations by mechanical fingers rather than carried by a continuous scrap strip.

---

## 2. Shearing mechanics, operations and die clearance

### 2.1 Classification of sheet-metal cutting operations

Shearing separates sheet metal by applying opposing shear forces between an upper and lower cutting edge until cracks initiate and meet through the thickness. Every board MCQ on press-work terminology distinguishes the operations by **what piece is kept** and **whether the cut contour is closed or open** *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

| Operation | Contour | Kept Product vs. Scrap | Distinguishing Feature |
|---|---|---|---|
| **Blanking** | Closed | Cut-out piece (**blank**) is kept; surrounding sheet is scrap | Outer contour of a flat part is produced in one hit |
| **Piercing (punching)** | Closed | Surrounding sheet is kept; cut-out slug is scrap | Produces holes (piercing also covers slots/louvers) |
| **Parting** | Open (double) | Sheet is divided into two or more pieces | Cuts away a strip of scrap between adjacent blanks |
| **Cutoff** | Open (single) | Separates a part along a single line from a strip | Produces no scrap strip between consecutive parts |
| **Slitting** | Open | Long straight cuts using rotary circular blades | Slits wide rolled coil into narrower strips |
| **Notching / Semi-notching** | Open (edge/interior) | Removes material from the edge (or interior) of a strip | Shapes outer tabs before bending or progressive feeding |
| **Trimming** | Closed or open | Removes excess flange/flash from a drawn or forged part | Final sizing cut on formed shells |
| **Shaving** | Closed | Smooths an already-sheared edge with tight clearance | Secondary finishing cut removing ~10% of $t$ for accuracy |
| **Lancing** | Open (partial) | Cuts and bends a tab without detaching it | Leaves the tab attached to form a louver or stop |
| **Dinking** | Closed | Hollow beveled punch against a soft block | Cuts soft sheet, rubber, leather, or gaskets |
| **Nibbling** | Overlapping series | Single small punch takes rapid overlapping bites | Cuts complex contours without a custom die |

> [!info] Blanking versus piercing
> **Blanking** cuts a closed contour where the **cut-out slug (the blank) is the desired workpiece** and the remaining skeleton strip is scrap. **Piercing** (or **punching**) cuts a closed contour where the **surrounding sheet with the hole is the desired workpiece** and the pushed-out slug is scrap. *(Groover, Ch. 20)*

> [!tip] Quick fact
> - **Parting** shears a sheet into two or more pieces (removing a scrap bridge); **cutoff** separates along one line with zero scrap between parts.
> - **Fine blanking** uses a V-shaped impingement ring, counter-pressure pad, and very tight clearance ($\approx 1\%$ of $t$) to produce a fully burnished, square edge in one stroke.
> - **Lancing** cuts a sheet partially and bends the tab out of the plane (such as cooling louvers) without detaching metal.

### 2.2 Mechanics of shearing and cut-edge zones

When a flat-faced punch presses the sheet against a stationary die opening separated by radial **clearance** $c$, deformation proceeds in four stages *(Groover, Ch. 20)*:

1. **Elastic and plastic deformation:** The punch indents the top surface of the sheet, pulling the top edge downward into a smooth rounded **rollover** (depth roughly $5\%$ to $15\%$ of $t$).
2. **Penetration (shearing):** As shear stress exceeds the shear yield strength, the punch penetrates into the metal and creates a bright, vertical **burnished zone** (typically $20\%$ to $40\%$ of $t$).
3. **Fracture:** Two cracks initiate almost simultaneously (one from the punch corner and one from the die corner) and propagate toward each other through the remaining thickness. When clearance $c$ is correct, the two crack paths meet and form an angled **fracture zone**.
4. **Burr:** Tensile tearing right at final separation leaves a sharp **burr** on the top edge of the slug and the bottom edge of the sheet hole. Excessive clearance or worn, dull tool edges exaggerate the burr and create a double-burnish "secondary shear" band.

![[d4b-4-shearing-clearance.png|560]]
*Fig. 2. (a) Die clearance $c$ and the four zones of a sheared edge; (b) punch and die sizing rules for blanking versus piercing. Adapted from Groover, Ch. 20.*

### 2.3 Die clearance and punch/die sizing rules

> [!info] Die clearance
> **Die clearance** $c$ is the radial gap on **each side** between the punch and the die opening, expressed as a fraction $a$ (clearance allowance) of the sheet thickness $t$:
>
> Formula: $c = a \cdot t$
>
> Units: $c$ and $t$ in $\text{mm}$ (or $\text{in}$); $a$ is dimensionless. Typical board/textbook ranges: $a = 0.045$ for soft aluminum ($1100\text{S}$/$5052\text{S}$), $a = 0.060$ for half-hard brass, cold-rolled steel, and soft stainless steel, and $a = 0.075$ for hard stainless steel and cold-rolled steel half-hard. Total diametral clearance is $2c$.
>
> *(Groover, Ch. 20)*

Because the metal separates along a fracture zone of width $2c$ across a diameter, the slug exits roughly matching the **die opening**, whereas the hole left behind in the sheet matches the **punch size**. Toolmakers therefore assign the nominal part dimension to the tool that defines the kept feature and apply $2c$ to the mating tool *(Groover, Ch. 20)*:

- **Blanking (desired blank diameter $= D_b$):**
  $$\text{Blanking die diameter} = D_b \qquad \text{Blanking punch diameter} = D_b - 2c$$
- **Piercing / punching (desired hole diameter $= D_h$):**
  $$\text{Piercing punch diameter} = D_h \qquad \text{Piercing die diameter} = D_h + 2c$$

To prevent slugs or blanks from jamming inside the die bore under elastic springback, the die wall has a straight **die land** at the top followed by **angular clearance** (a draft taper of $0.25^\circ$ to $1.5^\circ$ per side) so cut pieces drop freely *(Groover, Ch. 20)*.

> [!tip] Quick fact
> - **Blanking:** **Die** gets nominal $D_b$; **Punch** gets $D_b - 2c$ (clearance subtracted from punch).
> - **Piercing:** **Punch** gets nominal $D_h$; **Die** gets $D_h + 2c$ (clearance added to die).
> - **Too little clearance ($c$ too small):** cracks miss each other and produce secondary shear with high punch force. **Too much clearance ($c$ too large):** heavy rollover and large burrs.

> [!example] Worked Example 1. Punch and die dimensions for a stamped washer
> A flat washer of outside diameter $D_b = 50.0\text{ mm}$ and inside hole diameter $D_h = 22.0\text{ mm}$ is stamped from $3.0\text{ mm}$ thick cold-rolled low-carbon steel sheet ($a = 0.060$). Determine the punch and die diameters for both the blanking operation and the piercing operation.
>
> **Basis.** Radial clearance $c = a \cdot t$, diametral clearance $2c$; blanking puts nominal size on the die, while piercing puts nominal size on the punch *(Groover, Ch. 20)*.
>
> **Step 1. Compute radial and diametral clearance.**
> $$c = a \cdot t = (0.060)(3.0\text{ mm}) = 0.180\text{ mm}$$
> $$2c = 2(0.180\text{ mm}) = 0.360\text{ mm}$$
>
> **Step 2. Size the blanking tooling (slug kept at $D_b = 50.0\text{ mm}$).**
> $$\text{Blanking die diameter} = D_b = 50.000\text{ mm}$$
> $$\text{Blanking punch diameter} = D_b - 2c = 50.000\text{ mm} - 0.360\text{ mm} = 49.640\text{ mm}$$
>
> **Step 3. Size the piercing tooling (hole kept at $D_h = 22.0\text{ mm}$).**
> $$\text{Piercing punch diameter} = D_h = 22.000\text{ mm}$$
> $$\text{Piercing die diameter} = D_h + 2c = 22.000\text{ mm} + 0.360\text{ mm} = 22.360\text{ mm}$$
>
> > [!success] Answer
> > **Blanking:** die $= 50.000\text{ mm}$, punch $= 49.640\text{ mm}$. **Piercing:** punch $= 22.000\text{ mm}$, die $= 22.360\text{ mm}$.

---

## 3. Shearing force, shop rules, energy and press power

### 3.1 Cutting force and the Factor-of-Safety trap

To shear a contour of perimeter $L$ through sheet thickness $t$, the punch must push the full sheared area $A_s = t \cdot L$ to the **ultimate shear strength** $S$ (written $\tau_{\text{ult}}$ or $S_u$ in board problems) *(Groover, Ch. 20)*:

$$F = S \cdot t \cdot L = \tau_{\text{ult}} \cdot t \cdot L$$

For common cut contours:
- **Round hole or circular blank** of diameter $d$: $L = \pi d$, so $F = \tau_{\text{ult}} \cdot \pi d t$.
- **Square hole** of side $s$: $L = 4 s$, so $F = \tau_{\text{ult}} \cdot 4 s t$.
- **Rectangular slot** of sides $a \times b$: $L = 2(a + b)$, so $F = \tau_{\text{ult}} \cdot 2(a + b) t$.
- **Straight plate shearing** across width $w$: $L = w$, so $F = \tau_{\text{ult}} \cdot w \cdot t$.

When a problem supplies only ultimate **tensile** strength $TS$ and omits shear strength $S$, Groover estimates shear strength for ductile sheet metals as *(Groover, Ch. 20)*:

$$S \approx 0.7 \cdot TS \qquad \implies \qquad F \approx 0.7 \cdot TS \cdot t \cdot L$$

> [!warning] Factor of Safety is NOT applied to punching force
> Board problems frequently list a "factor of safety of 3" or "factor of safety of 4" alongside $\tau_{\text{ult}}$ when asking for the **force required to punch a hole** or the **number of holes punched in one stroke**. Do **not** divide $\tau_{\text{ult}}$ by $FS$ and do **not** multiply the punching force by $FS$ unless the question asks for the structural design load of the punch shank itself. Punching intentionally fractures the plate, so the material resists with its actual ultimate shear strength $\tau_{\text{ult}}$.

To reduce peak press tonnage on wide blanks or thick plates, toolmakers grind an inclined **shear angle (bevel)** onto the punch face or die edge so cutting progresses gradually across the perimeter rather than hitting the entire length $L$ at once. Beveling lowers peak force $F_{\max}$ significantly, though total work energy remains nearly unchanged because the punch must travel farther *(Kalpakjian & Schmid, Ch. 16)*.

![[d4b-4-shearing-force-energy.png|560]]
*Fig. 3. (a) Punch force versus normalized stroke and the Philippine board triangular work approximation $E = \frac{1}{2} F_{\max} t$; (b) peak force reduction using a beveled punch face. Adapted from Kalpakjian & Schmid, Ch. 16.*

> [!tip] Quick fact
> - **Round hole shear area:** $A_s = \pi d t$, because shear occurs around the cylindrical wall of the slug rather than across its circular face $\frac{\pi}{4} d^2$.
> - **Square hole shear area:** $A_s = 4 s t$ (not $s^2$).
> - **Shear strength fallback:** when only tensile strength $TS$ is stated, use $S \approx 0.7\,TS$ (check steel tables if specific alloy values are given).

> [!example] Worked Example 2. Round-hole punching force in SI and English units (with FS trap)
> **(a)** Find the force required to punch a $25\text{ mm}$ hole in a $20$-gage ($0.9525\text{ mm}$) steel plate if the shearing strength of the steel is $400\text{ MN/m}^2$.
> **(b)** Find the force needed to punch a $2.0\text{ in}$ diameter hole from a $0.50\text{ in}$ thick plate if the ultimate shearing stress is $200\text{ MPa}$ and a factor of safety of $4$ is stated.
>
> **Basis.** Shearing force $F = \tau_{\text{ult}} \cdot \pi d t$; $1\text{ MPa} = 1\text{ N/mm}^2 = 145.0377\text{ psi}$; factor of safety is ignored because punching fractures the sheet at $\tau_{\text{ult}}$ *(Groover, Ch. 20)*.
>
> **Part (a): SI units**
> $$F = \tau_{\text{ult}} \cdot \pi d t$$
> $$F = (400\text{ N/mm}^2)(\pi)(25\text{ mm})(0.9525\text{ mm}) = 29,923.67\text{ N} = 29.92\text{ kN}$$
>
> **Part (b): Mixed MPa and inches (FS = 4 excluded)**
> Convert ultimate shear stress to psi:
> $$\tau_{\text{ult}} = (200\text{ MPa})\left(\frac{145.0377\text{ psi}}{1\text{ MPa}}\right) = 29,007.55\text{ psi}$$
> Compute punching force directly with $\tau_{\text{ult}}$ (do not divide or multiply by $FS = 4$):
> $$F = \tau_{\text{ult}} \cdot \pi d t = (29,007.55\text{ lb/in}^2)(\pi)(2.0\text{ in})(0.50\text{ in}) = 91,130\text{ lb}$$
> *(Using the rounded board factor $1\text{ MPa} \approx 145\text{ psi}$ gives $91,106\text{ lb}$, within $0.03\%$ of rounded $91,114\text{ lb}$ values.)*
>
> > [!success] Answer
> > **(a)** $29.92\text{ kN}$; **(b)** $91,130\text{ lb}$ (approx. $91,110\text{ lb}$).

### 3.2 Board-exam shop rule for mild steel ($80 d t$)

When a Philippine ME board problem asks for the **pressure or force in tons** to punch a round hole in **steel plate** and gives **no shear strength** $\tau_{\text{ult}}$, it relies on the classic **Cleveland Steel Tool rule** quoted in *Machinery's Handbook*:

$$F_{\text{tons}} = 80 \cdot d \cdot t \qquad (d,\ t\text{ in inches; } F_{\text{tons}}\text{ in short tons of } 2,000\text{ lb})$$

Notice the physics hidden inside that constant: setting $80\,d\,t \times 2,000\text{ lb/ton} = \tau_{\text{ult}} \cdot \pi d t$ gives an implied mild-steel ultimate shear strength of:

$$\tau_{\text{ult}} = \frac{160,000}{\pi} = 50,929.6\text{ psi} \approx 50.93\text{ ksi}$$

> [!note] Convention flag: Cleveland Steel Tool $80 d t$ rule
> Use $F_{\text{tons}} = 80 d t$ **only** when the problem asks for punching force/pressure in **tons** through a **mild steel** plate (diameter $d$ and thickness $t$ in inches) and **no $\tau_{\text{ult}}$ is given**. Whenever $\tau_{\text{ult}}$ (or $S_u$) is explicitly given in the stem, always compute $F = \tau_{\text{ult}} \pi d t$ directly rather than using $80 d t$ *(Machinery's Handbook / Cleveland Steel Tool)*.

> [!example] Worked Example 3. Cleveland Steel Tool $80 d t$ shop rule (single and multi-hole)
> **(a)** What press force in tons is required to punch a $3\text{ in}$ diameter hole through a $\frac{1}{4}\text{ in}$ mild steel plate?
> **(b)** What press force in tons is required to punch $6$ holes of $2\text{ in}$ diameter through a $\frac{1}{2}\text{ in}$ steel plate at one stroke?
>
> **Basis.** No shear stress is given, so apply the Cleveland Steel Tool shop rule $F_{\text{tons}} = 80 d t$ with $d, t$ in inches *(Machinery's Handbook)*.
>
> **Part (a)**
> $$F_{\text{tons}} = 80 \cdot d \cdot t = 80(3\text{ in})(0.25\text{ in}) = 60.0\text{ tons}$$
>
> **Part (b)**
> Force per hole:
> $$F_1 = 80(2\text{ in})(0.50\text{ in}) = 80.0\text{ tons/hole}$$
> Total force for $6$ holes punched simultaneously (flat-faced punches):
> $$F_{\text{total}} = 6 \times 80.0\text{ tons} = 480.0\text{ tons}$$
>
> > [!success] Answer
> > **(a)** $60\text{ tons}$; **(b)** $480\text{ tons}$.

### 3.3 Multiple holes in one stroke (integer truncation)

When a press of rated tonnage $F_{\text{press}}$ punches multiple identical holes simultaneously in one stroke, the maximum number of holes is limited by the single-hole force $F_1$:

$$n_{\max} = \left\lfloor \frac{F_{\text{press}}}{F_1} \right\rfloor$$

Always **round down** (floor) to the nearest whole number: if $F_{\text{press}} / F_1 = 9.79$, the press can punch $9$ whole holes, never $10$.

> [!example] Worked Example 4. Maximum number of holes punched in one stroke
> How many $\frac{1}{2}\text{ in}$ diameter holes can be punched in one motion of a $\frac{1}{8}\text{ in}$ thick steel plate using a press force of $50\text{ tons}$? The ultimate shear stress of the plate is $52\text{ ksi}$ and a factor of safety of $3$ is mentioned.
>
> **Basis.** $1\text{ short ton} = 2,000\text{ lb}$; ultimate shear stress governs punching ($FS = 3$ is excluded); hole count rounds down to an integer.
>
> **Step 1. Convert available press force to pounds.**
> $$F_{\text{press}} = (50\text{ tons})\left(\frac{2,000\text{ lb}}{1\text{ ton}}\right) = 100,000\text{ lb}$$
>
> **Step 2. Compute force required per hole (ignoring $FS = 3$).**
> $$F_1 = \tau_{\text{ult}} \cdot \pi d t = (52,000\text{ lb/in}^2)(\pi)(0.50\text{ in})(0.125\text{ in}) = 10,210.18\text{ lb}$$
>
> **Step 3. Divide and round down to whole holes.**
> $$n_{\text{raw}} = \frac{100,000\text{ lb}}{10,210.18\text{ lb/hole}} = 9.794 \implies n_{\max} = 9\text{ holes}$$
>
> > [!success] Answer
> > **$9$ holes** can be punched in one stroke.

### 3.4 Punching energy and flywheel/press power

Work done during shearing is the area under the punch force-displacement curve $E = \int_0^t F(x)\,dx$. Because the actual force peaks near $0.3 t\text{–}0.4 t$ and drops rapidly once fracture propagates (Fig. 3a), two energy conventions appear in engineering practice:

1. **Philippine ME board convention (triangular force-stroke approximation):**
   $$E = \frac{1}{2} F_{\max} t$$
   With $F_{\max} = \tau_{\text{ult}} L t$, this gives:
   - Round hole: $E = \frac{1}{2} (\tau_{\text{ult}} \pi d t) t = \frac{1}{2} \tau_{\text{ult}} \pi d t^2$
   - Square hole: $E = \frac{1}{2} (\tau_{\text{ult}} \cdot 4 s t) t = 2 \tau_{\text{ult}} s t^2$
   - Straight plate shear of width $w$: $E = \frac{1}{2} (\tau_{\text{ult}} w t) t = \frac{1}{2} \tau_{\text{ult}} w t^2$
2. **Textbook penetration-factor model (Kalpakjian & Schmid, Ch. 16):**
   $$E = c_p F_{\max} t$$
   where $c_p$ is the fractional penetration factor (roughly $0.35\text{–}0.50$ for brittle/hard sheets and $0.60\text{–}0.85$ for ductile annealed sheets). Notice that $c_p = 0.50$ reduces identically to the board formula $E = \frac{1}{2} F_{\max} t$.

> [!note] Convention flag: Punching energy ($E = \frac{1}{2} F t$ vs. $c_p F t$)
> On Philippine ME board problems, unless a fractional penetration factor $c_p$ is explicitly stated, always use $E = \frac{1}{2} F_{\max} t$ (equivalently $\frac{1}{2} \tau_{\text{ult}} L t^2$). Textbook problems that specify a percent penetration before fracture use $E = c_p F_{\max} t$ *(Kalpakjian & Schmid, Ch. 16)*.

For a mechanical press or flywheel punching $n_{\text{holes}}$ holes per minute, the average power required is:

$$P = \frac{E \cdot n_{\text{holes}}}{60} \qquad (E\text{ in J},\ n_{\text{holes}}\text{ in holes/min},\ P\text{ in W})$$

If a shearing stroke takes $\Delta \tau$ seconds with total work $E = P \cdot \Delta \tau$, equating $P \cdot \Delta \tau = \frac{1}{2} \tau_{\text{ult}} L t^2$ solves directly for the maximum plate width $w$, square side $s$, or maximum thickness $t$ that a press can cut.

> [!tip] Quick fact
> - **Energy scales with $t^2$** ($E = \frac{1}{2}\tau_{\text{ult}} L t^2$): doubling plate thickness **quadruples** the energy required per hole, while force ($F = \tau_{\text{ult}} L t$) only doubles.
> - **Flywheel power** converts work per hole ($E$ in kJ) and stroke rate ($n$ in holes/min) via $P = E \cdot n / 60$ (in kW).

> [!example] Worked Example 5. Punching energy and flywheel power
> **(a)** A press punches $10\text{ holes/min}$ of $30\text{ mm}$ diameter from a $25\text{ mm}$ thick plate. If the ultimate shear stress is $400\text{ MPa}$, determine the punching force, energy per hole, and power required.
> **(b)** A flywheel press punches $15\text{ holes/min}$ of $3\text{ in}$ diameter from a steel plate $1.5\text{ in}$ thick. If the ultimate shearing stress is $250\text{ MPa}$, find the required power in $\text{kW}$.
>
> **Basis.** $F = \tau_{\text{ult}} \pi d t$; $E = \frac{1}{2} F t$; $P = E \cdot n / 60$; $1\text{ in} = 25.4\text{ mm} = 0.0254\text{ m}$.
>
> **Part (a): Pure SI**
> $$F = \tau_{\text{ult}} \pi d t = (400\text{ N/mm}^2)(\pi)(30\text{ mm})(25\text{ mm}) = 942,478\text{ N} = 942.48\text{ kN}$$
> $$E = \frac{1}{2} F t = \frac{1}{2}(942,478\text{ N})(0.025\text{ m}) = 11,781\text{ J} = 11.78\text{ kJ}$$
> $$P = \frac{E \cdot n}{60} = \frac{(11.781\text{ kJ/hole})(10\text{ holes/min})}{60\text{ s/min}} = 1.963\text{ kW}$$
>
> **Part (b): Mixed inches and MPa**
> Convert dimensions to meters:
> $$d = (3\text{ in})(0.0254\text{ m/in}) = 0.0762\text{ m}, \qquad t = (1.5\text{ in})(0.0254\text{ m/in}) = 0.0381\text{ m}$$
> Compute force, energy per hole, and power:
> $$F = (250 \times 10^6\text{ Pa})(\pi)(0.0762\text{ m})(0.0381\text{ m}) = 2,280,192\text{ N} = 2.280\text{ MN}$$
> $$E = \frac{1}{2} F t = \frac{1}{2}(2,280,192\text{ N})(0.0381\text{ m}) = 43,437.7\text{ J} = 43.44\text{ kJ}$$
> $$P = \frac{E \cdot n}{60} = \frac{(43.4377\text{ kJ})(15)}{60\text{ s}} = 10.86\text{ kW}$$
>
> > [!success] Answer
> > **(a)** $F = 942.48\text{ kN}$, $E = 11.78\text{ kJ}$, $P = 1.96\text{ kW}$; **(b)** $P = 10.86\text{ kW}$.

> [!example] Worked Example 6. Sizing a square hole, plate width, and max thickness from energy
> **(a)** The energy required to punch a square hole from a $25\text{ mm}$ thick plate is $8\text{ kJ}$. If $\tau_{\text{ult}} = 420\text{ MPa}$, determine the maximum side $s$ of the square.
> **(b)** The power required to shear a $50\text{ mm}$ thick plate in $10\text{ s}$ is $5\text{ kW}$. If $\tau_{\text{ult}} = 420\text{ MPa}$, how wide can the plate be?
> **(c)** The kinetic energy needed to punch a round hole of $25\text{ mm}$ diameter is $7\text{ kJ}$. If $\tau_{\text{ult}} = 420\text{ MPa}$, what is the maximum plate thickness $t$?
>
> **Basis.** Board energy model $E = \frac{1}{2} \tau_{\text{ult}} L t^2$ with consistent SI units ($\text{Pa}$, $\text{m}$, $\text{J}$).
>
> **Part (a): Square hole ($L = 4s$)**
> $$E = \frac{1}{2} \tau_{\text{ult}} (4 s) t^2 = 2 \tau_{\text{ult}} s t^2$$
> $$s = \frac{E}{2 \tau_{\text{ult}} t^2} = \frac{8,000\text{ J}}{2(420 \times 10^6\text{ N/m}^2)(0.025\text{ m})^2} = 0.01524\text{ m} = 15.24\text{ mm}$$
>
> **Part (b): Straight plate shear ($L = w$)**
> $$E = P \cdot \Delta\tau = (5,000\text{ W})(10\text{ s}) = 50,000\text{ J}$$
> $$E = \frac{1}{2} \tau_{\text{ult}} w t^2 \implies w = \frac{2 E}{\tau_{\text{ult}} t^2} = \frac{2(50,000\text{ J})}{(420 \times 10^6\text{ N/m}^2)(0.050\text{ m})^2} = 0.09524\text{ m} = 95.24\text{ mm}$$
>
> **Part (c): Maximum thickness for round hole ($L = \pi d$)**
> $$E = \frac{1}{2} \tau_{\text{ult}} (\pi d) t^2 \implies t = \sqrt{\frac{2 E}{\tau_{\text{ult}} \pi d}}$$
> $$t = \sqrt{\frac{2(7,000\text{ J})}{(420 \times 10^6\text{ N/m}^2)(\pi)(0.025\text{ m})}} = \sqrt{4.244 \times 10^{-4}\text{ m}^2} = 0.02060\text{ m} = 20.60\text{ mm}$$
>
> > [!success] Answer
> > **(a)** $s = 15.24\text{ mm}$; **(b)** $w = 95.24\text{ mm}$; **(c)** $t = 20.60\text{ mm}$.

---

## 4. Bending operations, bend allowance, springback and bending force

### 4.1 V-bending, edge bending and auxiliary bending operations

Bending strains sheet metal around a straight axis without intentionally changing thickness. Industrial presses use two primary die geometries *(Groover, Ch. 20)*:

- **V-bending:** The sheet is pressed between a V-shaped punch and a V-shaped die opening of span $D$. V-dies handle angles from acute to obtuse, cost less to build, and operate in three modes: **air bending** (three-point contact; easy angle adjustment), **bottoming** (sheet touches die walls to set angle), and **coining** (high pressure stamps the bend radius to eliminate springback).
- **Edge (wiping) bending:** A pressure pad (hold-down force $F_h$) clamps one end of the sheet against a die block while a wiping punch bends the cantilevered flange downward. Edge bending is faster and suits high-volume press brakes, though limited to bends $\le 90^\circ$ (unless cam-actuated dies are used) and requires a higher-cost pressure pad.

Related sheet-bending operations include **flanging** (straight, stretch, or shrink flanges along part edges), **hemming** (folding an edge $180^\circ$ onto itself to stiffen it and remove sharp burrs), **seaming** (interlocking two folded edges to join containers or ductwork), **curling** (rolling an edge into a hollow bead), and **U-bending / channel forming** (two parallel $90^\circ$ bends formed simultaneously) *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

![[d4b-4-bending-mechanics.png|560]]
*Fig. 4. (a) V-bending versus edge (wiping) bending; (b) neutral axis shift toward the inner radius and elastic springback recovery. Adapted from Groover, Ch. 20.*

### 4.2 Neutral axis shift, minimum bend radius and bend allowance

During bending, metal on the **outside** of the bend experiences tension (and slight thinning), while metal on the **inside** experiences compression. Because the sheet thins slightly and yields plastically, the unstretched **neutral axis** shifts inward from the geometric centerline ($0.5 t$) toward the inside bend radius $R$ *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

> [!info] Bend allowance
> **Bend allowance ($BA$)** is the arc length of the shifted neutral axis through the bend zone, added to the straight leg lengths to size the flat blank before bending:
>
> Formula: $BA = 2\pi \dfrac{A}{360} \left(R + K_{ba} t\right)$
>
> where $A$ is the bend angle in degrees (the included angle swept by the bent leg from the flat plane, e.g., $90^\circ$ for a right-angle bracket), $R$ is the inside bend radius ($\text{mm}$ or $\text{in}$), $t$ is sheet thickness, and $K_{ba}$ is the neutral-axis shift factor:
> - $K_{ba} = 0.33$ when $R < 2 t$ (tight bend, stronger inward shift)
> - $K_{ba} = 0.50$ when $R \ge 2 t$ (gentle bend, neutral axis near mid-thickness)
>
> *(Groover, Ch. 20)*

Two geometric checks prevent cracking and sizing mistakes:
- **Minimum bend radius ($R_{\min}$):** Bending tighter than $R_{\min}$ stretches outer fibers past tensile fracture. Standard ductility correlation uses percent reduction in area $r_{\text{RA}}$:
  $$R_{\min} \approx t \left(\frac{50}{r_{\text{RA}}} - 1\right) \quad \text{or roughly } 0.5 t\text{ to }4 t \text{ depending on alloy and temper}$$
  Bending with the bend line **perpendicular** to the sheet's rolling direction allows a tighter $R_{\min}$ than bending parallel to the grain *(Kalpakjian & Schmid, Ch. 16)*.
- **Bend angle convention:** In $BA$, $A$ is the angle through which the leg rotates from flat ($A = 180^\circ - \alpha$, where $\alpha$ is the included angle between the two legs). For a $90^\circ$ bracket, both $A$ and $\alpha$ equal $90^\circ$, avoiding ambiguity; for an acute $60^\circ$ V-shape (legs $60^\circ$ apart), the sheet bends through $A = 120^\circ$.

### 4.3 Springback and bending force

When the punch retracts, elastic stresses inside the bend zone recover partially, causing **springback**: the bent part opens slightly so the final included bend angle decreases (or the bend rotation angle $\alpha_b < \alpha'_b$ shrinks) and the final inside radius expands ($R_f > R_i$) *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

> [!info] Springback
> **Springback** is the elastic recovery of a bent sheet after forming loads are released, defined in Groover as $SB = (\alpha'_b - \alpha_b) / \alpha_b$, where $\alpha'_b$ is the loaded bend angle of the tooling and $\alpha_b$ is the final unloaded bend angle of the part ($\alpha'_b > \alpha_b$). *(Groover, Ch. 20)*

For elastic-perfectly plastic bending, Kalpakjian & Schmid express radius springback as a cubic function of yield strength $Y$, elastic modulus $E$, sheet thickness $t$, and initial tooling radius $R_i$ *(Kalpakjian & Schmid, Ch. 16)*:

$$\frac{R_i}{R_f} = 4 \left(\frac{R_i Y}{E t}\right)^3 - 3 \left(\frac{R_i Y}{E t}\right) + 1$$

High-strength, low-modulus metals (high $Y/E$, such as titanium, spring steel, and stainless steel) and large $R_i / t$ ratios exhibit severe springback. Shops compensate for springback by **overbending** (making the punch sharper than the target angle), **bottoming or coining** the bend radius to induce compressive plastic yielding through the core, or **stretch bending** (applying tension during bending to eliminate the compressive stress gradient).

The maximum **bending force** $F_b$ required at the punch is estimated from beam flexure across die span $D$ *(Groover, Ch. 20)*:

$$F_b = K_{bf} \frac{TS \cdot w \cdot t^2}{D}$$

where $TS$ is tensile strength, $w$ is bend width (along the bend axis), $t$ is sheet thickness, $D$ is die opening width (Fig. 4a), and the die factor is:
- **$K_{bf} = 1.33$** for V-bending
- **$K_{bf} = 0.33$** for edge (wiping) bending
- **$K_{bf} = 0.67$** (or twice wiping, depending on friction) for U-bending / channel forming

> [!tip] Quick fact
> - **Neutral axis shift:** $K_{ba} = 0.33$ if $R < 2t$; $K_{ba} = 0.50$ if $R \ge 2t$.
> - **Springback increases** when $Y/E$ is high (strong, lower-stiffness sheet) or when $R_i/t$ is large (gentle bend).
> - **V-bending needs $4\times$ the force** of edge bending ($K_{bf} = 1.33$ vs. $0.33$) for the same $TS, w, t, D$.

> [!example] Worked Example 7. Bend allowance, springback radius, and V-bending force
> A steel bracket of width $w = 250\text{ mm}$ and thickness $t = 3.2\text{ mm}$ is bent $A = 90^\circ$ in a V-die of opening $D = 25\text{ mm}$ using a punch radius $R_i = 4.8\text{ mm}$. Two flat straight legs of $35\text{ mm}$ and $55\text{ mm}$ extend from the tangent lines of the bend. Sheet properties: $TS = 450\text{ MPa}$, $Y = 300\text{ MPa}$, $E = 207\text{ GPa}$. Find: **(a)** the bend allowance and required blank length, **(b)** the V-bending force, and **(c)** the unloaded radius $R_f$ due to springback.
>
> **Basis.** Groover $BA$ and $F_b$ formulas; Kalpakjian & Schmid cubic springback relation.
>
> **Step 1. Select $K_{ba}$ and compute bend allowance and blank length.**
> Check radius-to-thickness ratio:
> $$\frac{R_i}{t} = \frac{4.8\text{ mm}}{3.2\text{ mm}} = 1.50 < 2.0 \implies K_{ba} = 0.33$$
> $$BA = 2\pi \frac{A}{360}(R_i + K_{ba} t) = 2\pi \left(\frac{90}{360}\right)\bigl[4.8\text{ mm} + (0.33)(3.2\text{ mm})\bigr] = 9.199\text{ mm}$$
> $$L_{\text{blank}} = L_1 + L_2 + BA = 35\text{ mm} + 55\text{ mm} + 9.199\text{ mm} = 99.20\text{ mm}$$
>
> **Step 2. Compute V-bending force ($K_{bf} = 1.33$).**
> $$F_b = K_{bf} \frac{TS \cdot w \cdot t^2}{D} = 1.33 \times \frac{(450\text{ N/mm}^2)(250\text{ mm})(3.2\text{ mm})^2}{25\text{ mm}} = 61,286\text{ N} = 61.29\text{ kN}$$
>
> **Step 3. Estimate unloaded bend radius $R_f$.**
> Compute dimensionless parameter $u = \frac{R_i Y}{E t}$:
> $$u = \frac{(4.8\text{ mm})(300\text{ MPa})}{(207,000\text{ MPa})(3.2\text{ mm})} = 0.002174$$
> $$\frac{R_i}{R_f} = 4 u^3 - 3 u + 1 = 4(0.002174)^3 - 3(0.002174) + 1 = 0.99348$$
> $$R_f = \frac{4.8\text{ mm}}{0.99348} = 4.832\text{ mm}$$
> *(Because $R_i/t$ is tight at $1.5$, springback is small: the radius expands by $0.032\text{ mm}$ and the bend opens by roughly $0.44^\circ$.)*
>
> > [!success] Answer
> > **(a)** $BA = 9.20\text{ mm}$, $L_{\text{blank}} = 99.20\text{ mm}$; **(b)** $F_b = 61.29\text{ kN}$; **(c)** $R_f = 4.832\text{ mm}$.

---

## 5. Deep drawing mechanics, limits, forces and defects

### 5.1 Cup drawing mechanics and tooling geometry

Deep drawing converts a flat circular sheet blank of diameter $D_b$ and thickness $t$ into a cylindrical cup of inside diameter $D_p$ and height $h$ by pushing a flat-nosed punch into a die cavity while a **blank holder** applies clamping force $F_h$ to the outer flange *(Groover, Ch. 20)*.

As the punch descends, drawing proceeds through five continuous actions:
1. The punch contacts the blank and forces the bottom against the punch radius $R_p$.
2. Metal bends downward over the die corner radius $R_d$.
3. As that material passes down into the vertical gap, it **straightens** into the cylindrical wall.
4. Simultaneously, the outer flange pulls radially inward; its circumference shrinks, creating severe **circumferential (hoop) compressive stress** in the flange that tries to buckle (wrinkle) the rim, resisted by blank-holder force $F_h$ and friction.
5. Radial tensile stress in the already-formed cup wall transmits the punch load up to the flange; if this axial wall tension exceeds the tensile strength near $R_p$, the cup tears open.

Proper die clearance in deep drawing is slightly **larger** than sheet thickness, typically $c \approx 1.07 t\text{ to }1.15 t$ (standard rule $c = 1.1 t$), so the wall pulls cleanly without excessive ironing friction *(Groover, Ch. 20)*.

![[d4b-4-deep-drawing.png|560]]
*Fig. 5. (a) Deep drawing tooling geometry and clearance $c \approx 1.1 t$; (b) five characteristic deep drawing defects and their root causes. Adapted from Groover, Ch. 20, and Kalpakjian & Schmid, Ch. 16.*

### 5.2 Blank size, drawing ratio, LDR and feasibility checks

Assuming constant sheet thickness and negligible volume change (surface area of the flat blank equals the surface area of the finished cup), the starting blank diameter $D_b$ for a straight-walled cylindrical cup of mean/punch diameter $d \approx D_p$ and height $h$ (when $d \ge 20 R_p$) is *(Kalpakjian & Schmid, Ch. 16)*:

$$\frac{\pi}{4} D_b^2 = \frac{\pi}{4} D_p^2 + \pi D_p h \implies D_b = \sqrt{D_p^2 + 4 D_p h}$$

Three dimensionless ratios determine whether a cup can be drawn in a single stage without wrinkling or tearing *(Groover, Ch. 20)*:

> [!info] Drawing Ratio ($DR$), Limiting Drawing Ratio ($\text{LDR}$), and Reduction ($r$)
> - **Drawing Ratio ($DR$):** $DR = \dfrac{D_b}{D_p}$. Higher $DR$ means more severe radial compression in the flange and higher wall tension.
> - **Limiting Drawing Ratio ($\text{LDR}$):** The maximum $DR$ achievable in a single drawing stage before wall tearing occurs; typically **$\text{LDR} \approx 2.0$** for ductile sheet steels (upper bound $\approx 2.1\text{–}2.2$ with high normal anisotropy $\bar{R}$ and optimal lubrication). If $DR > \text{LDR}$, the cup requires **redrawing** in multiple stages (often with **intermediate annealing** to restore ductility).
> - **Reduction ($r$):** $r = \dfrac{D_b - D_p}{D_b} = 1 - \dfrac{1}{DR}$. For $\text{LDR} = 2.0$, maximum single-stage reduction is **$r \le 0.50$ ($50\%$)**.
> - **Thickness-to-diameter ratio ($t / D_b$):** Must satisfy **$t / D_b \ge 1\%$** ($0.01$); thinner blanks lack bending stiffness in the flange and wrinkle easily unless blank-holder force is carefully controlled.
>
> *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*

### 5.3 Drawing force and blank-holder force

Maximum punch drawing force $F_{\max}$ and required blank-holder force $F_h$ come from curve-fit formulas *(Groover, Ch. 20)*:

$$F_{\max} = \pi D_p t \, (TS) \left(\frac{D_b}{D_p} - 0.7\right)$$

$$F_h = 0.015 \, Y \, \pi \left[D_b^2 - \left(D_p + 2.2 t + 2 R_d\right)^2\right]$$

where $TS$ is tensile strength, $Y$ is yield strength, and $R_d$ is the die corner radius. Notice the trade-off in $F_h$: too low an $F_h$ allows flange wrinkling, while too high an $F_h$ increases friction across the flange and causes wall tearing. As a shop sanity check, $F_h$ is commonly on the order of one-third of $F_{\max}$ *(Groover, Ch. 20)*.

> [!tip] Quick fact
> - **Single-stage limits:** $DR = D_b / D_p \le 2.0$, reduction $r \le 50\%$, and $t / D_b \ge 1\%$.
> - **Cup clearance:** $c \approx 1.1 t$ (wider than blanking clearance so the cup wall is not pinched).
> - **If $DR > 2.0$:** split into redrawing stages (for example, $35\%$ to $40\%$ reduction first, then $20\%$ to $25\%$ after annealing).

> [!example] Worked Example 8. Deep drawing blank size, feasibility checks, and forces
> A cylindrical cup of inside diameter $D_p = 75\text{ mm}$ and height $h = 40\text{ mm}$ is drawn from annealed low-carbon steel sheet of thickness $t = 2.0\text{ mm}$ ($Y = 175\text{ MPa}$, $TS = 350\text{ MPa}$). The die corner radius is $R_d = 6.0\text{ mm}$, and the punch nose radius is $R_p = 3.0\text{ mm}$ ($D_p / R_p = 25 \ge 20$). Determine: **(a)** starting blank diameter $D_b$, **(b)** Drawing Ratio $DR$, reduction $r$, and $t/D_b$ feasibility checks, **(c)** maximum drawing force $F_{\max}$, and **(d)** blank-holder force $F_h$.
>
> **Basis.** Constant-volume surface-area blank formula; Groover feasibility bounds ($\text{LDR} \approx 2.0$, $r \le 50\%$, $t/D_b \ge 1\%$) and empirical force relations.
>
> **Step 1. Compute blank diameter $D_b$.**
> $$D_b = \sqrt{D_p^2 + 4 D_p h} = \sqrt{(75\text{ mm})^2 + 4(75\text{ mm})(40\text{ mm})} = \sqrt{5,625 + 12,000} = 132.76\text{ mm}$$
>
> **Step 2. Perform feasibility checks ($DR$, $r$, $t/D_b$).**
> $$DR = \frac{D_b}{D_p} = \frac{132.76\text{ mm}}{75\text{ mm}} = 1.770 \le 2.0\ (\text{LDR}) \implies \text{single-stage draw feasible}$$
> $$r = \frac{D_b - D_p}{D_b} = \frac{132.76 - 75}{132.76} = 0.4351 = 43.51\% \le 50\%$$
> $$\frac{t}{D_b} = \frac{2.0\text{ mm}}{132.76\text{ mm}} = 0.01506 = 1.51\% \ge 1.0\% \implies \text{adequate flange stiffness}$$
>
> **Step 3. Compute maximum drawing force $F_{\max}$.**
> $$F_{\max} = \pi D_p t \, (TS) \left(\frac{D_b}{D_p} - 0.7\right)$$
> $$F_{\max} = \pi(75\text{ mm})(2.0\text{ mm})(350\text{ N/mm}^2)(1.770 - 0.7) = 176,499\text{ N} = 176.50\text{ kN}$$
>
> **Step 4. Compute blank-holder force $F_h$.**
> $$D_p + 2.2 t + 2 R_d = 75 + 2.2(2.0) + 2(6.0) = 91.40\text{ mm}$$
> $$F_h = 0.015 (175\text{ N/mm}^2)(\pi)\left[(132.76\text{ mm})^2 - (91.40\text{ mm})^2\right] = 76,455\text{ N} = 76.46\text{ kN}$$
> *(Sanity check: $F_h / F_{\max} = 76.46 / 176.50 = 43.3\%$, consistent with the one-third to one-half practical range.)*
>
> > [!success] Answer
> > **(a)** $D_b = 132.76\text{ mm}$; **(b)** $DR = 1.770$, $r = 43.51\%$, $t/D_b = 1.51\%$ (all pass single-stage limits); **(c)** $F_{\max} = 176.50\text{ kN}$; **(d)** $F_h = 76.46\text{ kN}$.

### 5.4 Defects in deep drawing

Board MCQs regularly test the cause-and-remedy pairing for five deep-drawing defects *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*:

| Defect | Appearance on Cup | Primary Cause | Remedy |
|---|---|---|---|
| **Wrinkling in flange** | Radial wave-like ridges on outer rim | Hoop compression buckles thin flange ($F_h$ too low or $t/D_b < 1\%$) | Increase $F_h$; use draw beads or thicker blank |
| **Wrinkling in wall** | Vertical buckles along cup side wall | Wrinkled flange pulled over die radius, or clearance $c$ too large | Increase $F_h$; reduce die clearance toward $1.1 t$ |
| **Tearing** | Circumferential split near punch nose/bottom | Axial wall tension exceeds strength ($DR > \text{LDR}$, $F_h$ too high, $R_d$ or $R_p$ too sharp, poor lube) | Reduce $DR$ (add redraw), lower $F_h$, enlarge $R_d$/$R_p$, lubricate die |
| **Earing** | Wavy rim with 4 (or 6) symmetrical peaks/ears | **Planar anisotropy ($\Delta R$)** from prior cold rolling of sheet | Use annealed/cross-rolled isotropic sheet; trim ears afterward |
| **Surface scratches / galling** | Vertical score marks on outer cup wall | Rough die surface, debris, or lubricant breakdown | Polish die/punch radii; apply EP drawing compound |

A sixth metallurgical defect, **stretcher strains (Lüders bands)**, appears as worm-like surface markings on low-carbon steel sheets exhibiting a sharp yield-point elongation; a light cold **temper pass (skin pass)** of $0.5\%$ to $1.5\%$ reduction before forming eliminates the yield plateau *(Kalpakjian & Schmid, Ch. 16)*.

---

## 6. Other sheet-metal forming processes

Not every sheet-metal component uses matched punch-and-die stamping. When parts are very large, axisymmetric, long in profile, or produced in small batches where rigid male-and-female dies are uneconomical, specialized processes replace standard presses *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

### 6.1 Stretch forming and roll forming

- **Stretch forming:** A rectangular sheet is gripped at opposite edges and **stretched slightly past its tensile yield point $Y$**, then wrapped over a male form block (Fig. 6a). Because the entire cross-section yields in tension rather than bending with a compressive inner face, **springback is very low** and surface contours stay smooth. Used extensively for large aircraft fuselage skins and automotive roof panels *(Groover, Ch. 20)*.
- **Roll forming (contour roll forming):** Coiled sheet strip feeds continuously through a series of matched **progressive roll stands** (Fig. 6c), each pair bending the cross-section slightly closer to the final shape. Ideal for very long, uniform profiles such as steel framing channels, guardrails, gutters, and welded pipe skelp at high production speeds *(Kalpakjian & Schmid, Ch. 16)*.

### 6.2 Spinning: conventional, shear and tube

Spinning shapes axisymmetric hollow parts by rotating a sheet blank or tube with a shaped **mandrel** on a lathe-like spindle while a rounded roller or tool forces the metal against the mandrel *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*:

- **Conventional spinning:** A flat disk is progressively laid onto a mandrel over multiple passes; **wall thickness remains nearly constant** ($t_f \approx t_0$). Best for large cones, hemispheres, cookware, and parabolic reflectors in low-to-medium quantities.
- **Shear spinning (power spinning / flow turning):** High roller pressure intentionally shears and thins the blank onto a conical mandrel in a single pass, keeping the radial position of each element fixed while reducing wall thickness according to the **sine law** (Fig. 6b):
  $$t_f = t_0 \sin \alpha$$
  where $t_0$ is initial blank thickness, $t_f$ is final wall thickness, and $\alpha$ is the cone half-angle measured from the spindle axis. Used for rocket nose cones, missile casings, and turbine hubs.
- **Tube spinning:** A thick-walled cylindrical sleeve slides over a rotating cylindrical mandrel and is thinned axially by external or internal rollers, lengthening the tube while maintaining tight concentricity and strain-hardened strength.

![[d4b-4-other-forming.png|560]]
*Fig. 6. Schematic principles of (a) stretch forming, (b) shear spinning with sine law, (c) continuous roll forming, and (d) stand-off explosive forming. Adapted from Groover, Ch. 20, and Kalpakjian & Schmid, Ch. 16.*

### 6.3 Hydroforming, ironing, embossing and high-energy-rate forming (HERF)

- **Hydroforming and rubber-pad forming (Guerin process):** Replace one rigid steel die half with a flexible polyurethane pad or pressurized hydraulic bladder/fluid chamber. In **tubular hydroforming**, a closed tube inside a split die is expanded outward by internal hydraulic pressure ($100\text{–}400\text{ MPa}$) to form complex automotive subframes and manifolds with uniform wall support.
- **Ironing, embossing, and coining:** **Ironing** pulls a drawn cup through a tight die clearance ($c < t$) to thin and equalize wall thickness while lengthening the cup (as in aluminum beverage cans). **Embossing** forms shallow raised lettering or stiffening ribs with constant sheet thickness, whereas **coining** squeezes metal in a closed die to produce sharp surface relief with intentional local thickness variation *(Groover, Ch. 20)*.
- **Explosive forming:** Uses a chemical charge detonated underwater (standoff operation, Fig. 6d) to send a high-pressure shock wave that drives a blank into a single **female die** (eliminating the male punch). Suited to massive aerospace dome bulkheads where conventional presses lack tonnage *(Kalpakjian & Schmid, Ch. 16)*.
- **Electromagnetic forming (magnetic-pulse forming):** Discharges a capacitor bank through a coil placed near an **electrically conductive** sheet or tube (aluminum, copper). Induced eddy currents react against the coil's magnetic field via **Lorentz forces**, expanding or crimping tubes onto fittings in microseconds without physical tool contact *(Groover, Ch. 20; Kalpakjian & Schmid, Ch. 16)*.

| Process | Force Medium | Key Geometric / Material Constraint | Typical Industrial Parts |
|---|---|---|---|
| **Stretch forming** | Tensile grippers + male form block | Sheet must yield in tension without necking | Aircraft skins, contoured body panels |
| **Conventional spinning** | Lathe roller + rotating mandrel | Axisymmetric parts; $t_f \approx t_0$ | Cookware, parabolic dishes, lamp reflectors |
| **Shear spinning** | Heavy power roller + cone mandrel | Sine law $t_f = t_0 \sin\alpha$ ($\alpha \ge 15^\circ\text{–}20^\circ$) | Rocket nose cones, radar dishes |
| **Roll forming** | Progressive matched roll pairs | Uniform cross-section along length | Steel C-channels, gutters, guardrails |
| **Hydroforming** | Pressurized fluid / bladder | One rigid die; uniform pressure support | Tubular frames, exhaust manifolds |
| **Explosive forming** | Underwater detonation shock wave | Large, low-volume parts; single female die | Aerospace domes, pressure heads |
| **Electromagnetic forming** | Pulsed magnetic Lorentz force | Requires high electrical conductivity ($\text{Al}, \text{Cu}$) | Tube crimping, thin sheet embossing |

> [!tip] Quick fact
> - **Conventional spinning** keeps wall thickness near $t_0$; **shear spinning** reduces thickness via the **sine law** $t_f = t_0 \sin\alpha$.
> - **Electromagnetic forming** requires high electrical conductivity ($\text{Cu}$, $\text{Al}$); it works poorly on low-conductivity stainless steels unless a conductive driver sheet is used.
> - **Stretch forming** pulls the sheet past yield $Y$ before wrapping so springback stays small.

---

## 7. Self-checks

> [!question]- 1. A $25\text{ mm}$ circular hole must be pierced through $2.5\text{ mm}$ thick sheet with clearance allowance $a = 0.06$. Which tool receives the $25.00\text{ mm}$ nominal diameter, and what is the mating tool diameter?
> > [!success]- Answer
> > Because the **hole** in the sheet is the desired feature (piercing), the **punch** gets the nominal size $25.00\text{ mm}$. Radial clearance is $c = 0.06 \times 2.5 = 0.15\text{ mm}$, so the **die opening** is $25.00 + 2(0.15) = 25.30\text{ mm}$.

> [!question]- 2. Compare the force required to punch a $40\text{ mm}$ square hole versus a $40\text{ mm}$ round hole in the same plate of thickness $t$ and shear strength $\tau_{\text{ult}}$.
> > [!success]- Answer
> > Punching force scales with cut perimeter $L$: $L_{\text{square}} = 4(40) = 160\text{ mm}$, whereas $L_{\text{round}} = \pi(40) = 125.66\text{ mm}$. Thus the square hole requires $4/\pi = 1.273$ times ($27.3\%$ more) force than the round hole.

> [!question]- 3. A board problem states: "Find the force required to punch a $2\text{ in}$ hole in a $0.5\text{ in}$ plate if $\tau_{\text{ult}} = 200\text{ MPa}$ and $FS = 4$." Why is $FS = 4$ ignored?
> > [!success]- Answer
> > Punching intentionally fractures the sheet through its full shear area, so the sheet resists at $\tau_{\text{ult}}$ rather than an allowable working stress $\tau_{\text{ult}}/FS$. Dividing by $4$ would underpredict the press force by $75\%$; multiplying by $4$ sizes a punch shank against buckling or compression instead of finding the plate shearing load.

> [!question]- 4. If plate thickness $t$ doubles while hole diameter $d$ and $\tau_{\text{ult}}$ stay constant, by what factor do (a) punching force and (b) punching energy increase?
> > [!success]- Answer
> > **(a)** Force $F = \tau_{\text{ult}} \pi d t$ scales linearly with $t$, so force **doubles** ($2\times$). **(b)** Energy $E = \frac{1}{2} F t = \frac{1}{2}\tau_{\text{ult}}\pi d t^2$ scales with $t^2$, so energy **quadruples** ($4\times$).

> [!question]- 5. Two $90^\circ$ bends are made in $3.0\text{ mm}$ steel sheet: Bend A has inside radius $R = 3.0\text{ mm}$, and Bend B has $R = 9.0\text{ mm}$. Which bend uses $K_{ba} = 0.33$ and which experiences greater springback?
> > [!success]- Answer
> > Bend A has $R/t = 1.0 < 2$, so it uses $K_{ba} = 0.33$ (stronger inward neutral-axis shift). Bend B has $R/t = 3.0 \ge 2$, so it uses $K_{ba} = 0.50$ and experiences **greater springback** because larger $R_i/t$ leaves a larger fraction of the thickness deformed only elastically.

> [!question]- 6. A cylindrical cup of $D_p = 60\text{ mm}$ and height $h = 75\text{ mm}$ is proposed for single-stage deep drawing. Check whether a single draw is feasible.
> > [!success]- Answer
> > $D_b = \sqrt{60^2 + 4(60)(75)} = \sqrt{21,600} = 146.97\text{ mm}$, which yields $DR = 146.97 / 60 = 2.45 > 2.0$ ($\text{LDR}$). Single-stage drawing will tear the cup wall; two or more drawing stages (with intermediate annealing if required) are necessary.

> [!question]- 7. A $4.0\text{ mm}$ thick aluminum blank is shear spun onto a conical mandrel with half-angle $\alpha = 30^\circ$. What is the theoretical wall thickness of the spun cone, and why would a spun cup show wavy ears if drawn instead?
> > [!success]- Answer
> > By the sine law, $t_f = t_0 \sin\alpha = 4.0\sin(30^\circ) = 2.00\text{ mm}$. Wavy ears on a deep-drawn cup are caused by **planar anisotropy ($\Delta R$)** in rolled sheet metal, which varies yield and flow behavior around the blank circumference.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Punching force (round, square or straight shear) and FS trap
**Spot it:** "force to punch," "hole diameter $d$," "square hole," "plate thickness $t$," "ultimate shear stress $\tau_{\text{ult}}$," sometimes with a decoy "factor of safety."

**3-Minute Steps:**
1. Compute sheared perimeter $L$: $\pi d$ (round), $4s$ (square), $2(a+b)$ (rectangle), or $w$ (straight shear).
2. Multiply $F = \tau_{\text{ult}} \cdot L \cdot t$. In SI, keep $\tau_{\text{ult}}$ in $\text{MPa} = \text{N/mm}^2$ and dimensions in $\text{mm}$ so $F$ lands directly in $\text{N}$ (divide by $1,000$ for $\text{kN}$).
3. In English/mixed units, convert $\text{MPa} \to \text{psi}$ via $\times 145.038$ and compute $F = \tau_{\text{ult}} L t$ in $\text{lb}$ (divide by $2,000$ for short tons).

**Traps & conventions:** Ignore any stated **factor of safety** (do not divide or multiply $\tau_{\text{ult}}$ by $FS$). Use perimeter $\pi d t$, never circle area $\frac{\pi}{4}d^2$. If only tensile strength $TS$ is given, use $\tau_{\text{ult}} \approx 0.7\,TS$.

**Sanity check:** For steel ($\tau_{\text{ult}} \approx 300\text{–}420\text{ MPa}$), a $25\text{ mm}$ hole in $1\text{ mm}$ plate takes roughly $25\text{–}33\text{ kN}$; in $25\text{ mm}$ plate it takes roughly $600\text{–}950\text{ kN}$.

### Pattern 2. Cleveland Steel Tool Shop Rule ($80 d t$)
**Spot it:** "pressure/force required to punch," "steel plate," $d$ and $t$ in inches, answers in **tons**, and **no shear stress given**.

**3-Minute Steps:**
1. Convert $d$ and $t$ to inches.
2. Compute single-hole tonnage: $F_{\text{tons}} = 80 \cdot d \cdot t$.
3. If $N$ identical holes are punched in one stroke, multiply by $N$: $F_{\text{total}} = 80 N d t$.

**Traps & conventions:** Never use $80 d t$ when $\tau_{\text{ult}}$ is given in the stem (those stems use $F = \tau_{\text{ult}}\pi d t$, which differs from $50.93\text{ ksi}$). Short ton $= 2,000\text{ lb}$.

**Sanity check:** A $1\text{ in}$ hole in $1\text{ in}$ steel plate requires $80\text{ tons}$; a $4\text{ in}$ hole in $\frac{1}{4}\text{ in}$ plate also equals $80\text{ tons}$.

### Pattern 3. Number of Holes Punched in One Stroke
**Spot it:** "how many holes can be punched in one motion/stroke," given press force (often in tons), $d$, $t$, $\tau_{\text{ult}}$, and sometimes a decoy $FS$.

**3-Minute Steps:**
1. Convert press force $F_{\text{press}}$ to $\text{lb}$ ($1\text{ ton} = 2,000\text{ lb}$) or $\text{N}$.
2. Find single-hole force $F_1 = \tau_{\text{ult}} \pi d t$ (ignoring $FS$).
3. Compute $F_{\text{press}} / F_1$ and **truncate down** to a whole integer ($\lfloor F_{\text{press}}/F_1 \rfloor$).

**Traps & conventions:** Rounding up (e.g., $9.79 \to 10$) or applying $FS$ to $F_1$ are the two main distractors.

**Sanity check:** $F_1 \cdot n_{\max} \le F_{\text{press}}$ must hold strictly.

### Pattern 4. Punching energy, flywheel power and energy-limited size
**Spot it:** "holes per minute," "power required in kW," "kinetic energy needed to punch," or "maximum width/side/thickness."

**3-Minute Steps:**
1. Energy per cut (board convention): $E = \frac{1}{2} F_{\max} t = \frac{1}{2} \tau_{\text{ult}} L t^2$ (keep $t$ in **meters** and $F$ in **Newtons** so $E$ is in **Joules**).
2. For power at $n$ holes/min: $P = E \cdot n / 60$ ($\text{W}$, or $\text{kW}$ if $E$ is in $\text{kJ}$).
3. For energy-limited geometry given $E$ (or $E = P \cdot \Delta\tau$):
   - Max square side: $s = E / (2 \tau_{\text{ult}} t^2)$
   - Max straight shear width: $w = 2E / (\tau_{\text{ult}} t^2)$
   - Max round-hole thickness: $t = \sqrt{2E / (\tau_{\text{ult}} \pi d)}$

**Traps & conventions:** Using $t$ in $\text{mm}$ without converting to $\text{m}$ makes $E$ off by $1000\times$ (gives $\text{mJ}$ instead of $\text{J}$). Check whether the problem states a textbook penetration factor $c_p$ instead of the default $\frac{1}{2}$ factor.

**Sanity check:** $E$ for $20\text{–}30\text{ mm}$ thick plate typically ranges from $5\text{ to }50\text{ kJ}$, which corresponds to press powers of $1\text{ to }15\text{ kW}$.

### Pattern 5. Die clearance, bend allowance, bending force and deep drawing
**Spot it:** "clearance," "blanking vs. piercing diameter," "bend allowance," "bending force," "blank diameter," "drawing ratio," or "LDR."

**3-Minute Steps:**
1. **Clearance:** $c = a t$. Blanking $\to \text{die} = D_b,\ \text{punch} = D_b - 2c$. Piercing $\to \text{punch} = D_h,\ \text{die} = D_h + 2c$.
2. **Bending:** Check $R < 2t$ ($K_{ba} = 0.33$) vs. $R \ge 2t$ ($K_{ba} = 0.50$), compute $BA = 2\pi \frac{A}{360}(R + K_{ba} t)$, and $F_b = K_{bf} \frac{TS \cdot w \cdot t^2}{D}$ ($1.33$ for V-die, $0.33$ for wiping).
3. **Deep drawing:** $D_b = \sqrt{D_p^2 + 4 D_p h}$, check $DR = D_b / D_p \le 2.0$ and $t / D_b \ge 1\%$, then $F_{\max} = \pi D_p t (TS)(DR - 0.7)$.

**Traps & conventions:** Swapping blanking and piercing clearance rules ($+2c$ vs. $-2c$); forgetting $2c$ (adding only $c$ across diameter); confusing V-bending ($1.33$) with wiping ($0.33$).

**Sanity check:** For $90^\circ$ bends, $BA$ is slightly larger than $\frac{\pi}{2} R$; for feasible single-stage cup drawing, $1.0 < DR \le 2.0$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Variables and Units |
|---|---|---|
| **Die clearance** | $c = a \cdot t$ | $c$ radial clearance ($\text{mm}, \text{in}$), $a$ allowance ($0.045\text{–}0.075$), $t$ thickness |
| **Blanking tooling** | $D_{\text{die}} = D_b,\quad D_{\text{punch}} = D_b - 2c$ | $D_b$ target blank size ($\text{mm}, \text{in}$) |
| **Piercing tooling** | $D_{\text{punch}} = D_h,\quad D_{\text{die}} = D_h + 2c$ | $D_h$ target hole size ($\text{mm}, \text{in}$) |
| **Cutting force** | $F = S \cdot t \cdot L = \tau_{\text{ult}} \cdot t \cdot L$ | $L = \pi d$ (round), $4s$ (square), $w$ (straight); $S \approx 0.7\,TS$ |
| **Mild steel shop rule** | $F_{\text{tons}} = 80 \cdot d \cdot t$ | $d, t$ in $\text{in}$; $F_{\text{tons}}$ in short tons ($2,000\text{ lb}$); $\tau_{\text{ult}} \approx 50.93\text{ ksi}$ |
| **Holes per stroke** | $n_{\max} = \lfloor F_{\text{press}} / F_1 \rfloor$ | Truncate down to whole integer; ignore $FS$ |
| **Punching energy** | $E = \frac{1}{2} F_{\max} t = \frac{1}{2}\tau_{\text{ult}} L t^2$ | Board triangular model ($c_p = 0.5$); textbook $E = c_p F_{\max} t$ |
| **Press / flywheel power** | $P = \dfrac{E \cdot n}{60}$ | $E$ ($\text{J}$ or $\text{kJ}$), $n$ (holes/min), $P$ ($\text{W}$ or $\text{kW}$) |
| **Bend allowance** | $BA = 2\pi \dfrac{A}{360}(R + K_{ba} t)$ | $A$ bend angle ($^\circ$), $K_{ba} = 0.33$ ($R<2t$) or $0.50$ ($R\ge 2t$) |
| **Springback radius** | $\dfrac{R_i}{R_f} = 4\left(\dfrac{R_i Y}{Et}\right)^3 - 3\left(\dfrac{R_i Y}{Et}\right) + 1$ | $R_i, R_f$ inner radii before/after release; $Y, E$ ($\text{MPa}, \text{psi}$) |
| **Bending force** | $F_b = K_{bf} \dfrac{TS \cdot w \cdot t^2}{D}$ | $K_{bf} = 1.33$ (V), $0.33$ (edge); $w$ bend width, $D$ die span |
| **Cup blank diameter** | $D_b = \sqrt{D_p^2 + 4 D_p h}$ | Cylindrical cup, $D_p \ge 20 R_p$ |
| **Drawing ratio & limits** | $DR = \dfrac{D_b}{D_p} \le 2.0,\quad r = 1 - \dfrac{1}{DR} \le 0.50$ | $\text{LDR} \approx 2.0$; $t/D_b \ge 0.01$ ($1\%$) |
| **Drawing force** | $F_{\max} = \pi D_p t \, (TS) \left(\dfrac{D_b}{D_p} - 0.7\right)$ | $D_p, t$ ($\text{mm}$), $TS$ ($\text{MPa}$), $F_{\max}$ ($\text{N}$) |
| **Blank-holder force** | $F_h = 0.015 Y \pi \left[D_b^2 - (D_p + 2.2 t + 2 R_d)^2\right]$ | $Y$ yield strength, $R_d$ die corner radius |
| **Shear spinning sine law** | $t_f = t_0 \sin\alpha$ | $t_0, t_f$ initial/final wall thickness, $\alpha$ cone half-angle |

---

## Appendix B. Board traps

1. **Applying Factor of Safety to punching force:** Stems often plant "$FS = 3$" or "$FS = 4$" beside $\tau_{\text{ult}}$. Punching must fracture the metal, so never divide or multiply $\tau_{\text{ult}}$ by $FS$.
2. **Using cross-sectional circle area ($\frac{\pi}{4}d^2$) instead of sheared perimeter area ($\pi d t$):** Shear occurs around the cylindrical wall of the slug; $\frac{\pi}{4}d^2$ is the compressive bearing area under the punch tip.
3. **Rounding up the number of holes in one stroke:** Computing $50\text{ tons} / 5.105\text{ tons} = 9.79$ gives $9$ whole holes, never $10$.
4. **Using $80 d t$ when $\tau_{\text{ult}}$ is given:** The Cleveland Steel Tool rule ($F_{\text{tons}} = 80 d t$) assumes mild steel at $\approx 50.93\text{ ksi}$. If a specific $\tau_{\text{ult}}$ (e.g., $45\text{ ksi}$ or $60\text{ ksi}$) is given, use $F = \tau_{\text{ult}} \pi d t$.
5. **Forgetting the $t$ in millimeters vs. meters trap in punching energy:** Keeping $F$ in $\text{N}$ and $t$ in $\text{mm}$ gives $E$ in $\text{mJ}$, not $\text{J}$. Always convert $t$ to $\text{m}$ before $E = \frac{1}{2} F t$.
6. **Penetration factor vs. board $\frac{1}{2}$ energy rule:** Board problems default to $E = \frac{1}{2} F_{\max} t$ (triangular diagram); textbook problems may specify $E = c_p F_{\max} t$ with $c_p = 0.35\text{–}0.85$.[^energy-conv]
7. **Swapping blanking and piercing clearance sizing:** Blanking keeps the slug, so **die $= D_b$** and **punch $= D_b - 2c$**; piercing keeps the sheet hole, so **punch $= D_h$** and **die $= D_h + 2c$**.
8. **Adding $c$ instead of $2c$ across a diameter:** $c = a t$ is the radial clearance on **one side**; diametral clearance is always $2c$.
9. **Wrong $K_{ba}$ threshold in bend allowance:** Use $K_{ba} = 0.33$ when $R < 2t$, and $K_{ba} = 0.50$ when $R \ge 2t$.
10. **Confusing $K_{bf}$ in V-bending vs. edge bending:** V-bending uses $K_{bf} = 1.33$; edge (wiping) bending uses $K_{bf} = 0.33$.
11. **Deep drawing clearance vs. shearing clearance:** Shearing uses $4.5\%\text{–}7.5\%$ of $t$ ($0.045 t\text{–}0.075 t$), whereas deep drawing uses $c \approx 1.1 t$ ($110\%$ of $t$).
12. **Diagnosing earing vs. wrinkling:** **Earing** is caused by planar anisotropy ($\Delta R$) of rolled sheet; **wrinkling** is caused by hoop compression with insufficient blank-holder force $F_h$ or $t/D_b < 1\%$.

---

## Appendix C. Source index

No physical page numbers were verified from local PDFs on disk; all textbook citations below are by chapter and standard reference edition.

| Source | Scope Mapped to Pack |
|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 20 (Sheet Metalworking)** | Sections 1 to 6: sheet vs. plate, die types, shearing operations, clearance $c = a t$, punch/die sizing, cutting force $F = S t L$ and $0.7\,TS$, bending mechanics, $BA$, springback, $F_b$, deep drawing $DR/\text{LDR}/F_{\max}/F_h$, defects, stretch/hydro/HERF forming |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*, Ch. 16 (Sheet-Metal Forming Processes)** | Sections 1 to 6: formability and anisotropy, beveled punches, $E = c_p F t$, minimum bend radius, cubic springback $R_i/R_f$, cup blank formula, Lüders bands, conventional/shear/tube spinning sine law, roll forming, explosive and electromagnetic forming |
| ***Machinery's Handbook* / Cleveland Steel Tool punching rule** | Section 3.2 and Worked Example 3: $F_{\text{tons}} = 80 d t$ mild-steel punching shop rule (implied $\tau_{\text{ult}} \approx 50.93\text{ ksi}$) |

[^energy-conv]: Groover (Ch. 20) focuses on cutting force $F = S t L$ without a single fixed penetration constant, while Kalpakjian & Schmid (Ch. 16) estimate work as $E = c_p F_{\max} t$ with $c_p$ ranging from $0.35$ to $0.85$ depending on ductility. Philippine ME board solutions standardize on the triangular force-stroke approximation $E = \frac{1}{2} F_{\max} t$ ($c_p = 0.50$). *(Kalpakjian & Schmid, Ch. 16; Groover, Ch. 20)*
