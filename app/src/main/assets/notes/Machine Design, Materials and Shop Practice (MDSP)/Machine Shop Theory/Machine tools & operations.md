---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Shop Theory
semester: 3rd Year - 1st Semester
topic: "Machine tools & operations"
subtopic:
  - "Cutting tools & tool geometry"
  - "Speeds, feeds & machining time"
  - "Lathe & turning"
  - "Drilling, boring & reaming"
  - "Milling & indexing"
  - "Shaping, planing & broaching"
  - "Grinding & surface finishing"
  - "Jigs, fixtures & gear cutting"
concepts:
  - orthogonal cutting wedge, rake, lip and clearance angles, ASA single-point tool signature
  - continuous, discontinuous and built-up edge chips, tool materials and red hardness
  - Taylor tool-life equation, flank and crater wear, cutting fluids and emulsions
  - cutting speed, spindle rpm, feed rate, material removal rate, specific cutting energy and power
  - engine lathe parts, chucks, centers, mandrels, taper turning, threading and turning time
  - twist drill geometry, point angle, approach allowance, drilling, boring, reaming, counterboring, countersinking, spotfacing and tapping
  - horizontal and vertical milling, up vs. down milling, slab and face milling time, Brown & Sharpe 40:1 dividing head indexing
  - shaper quick-return mechanism, planer, slotter, progressive broaching and power sawing
  - ANSI/ISO grinding wheel marking code, glazing, loading, dressing, truing, centerless grinding, honing, lapping, polishing and buffing
  - jigs vs. fixtures, 3-2-1 locating principle, gear hobbing and shaping, CNC axes and core G/M codes
sources:
  - "Krar, Gill & Smid, Technology of Machine Tools, 8th ed., Sec. 6–15 (Cutting Tools, Lathes, Drilling, Milling, Grinding, CNC)"
  - "Groover, M. P., Fundamentals of Modern Manufacturing, Ch. 21–25 (Metal Machining, Cutting Tool Technology, Grinding)"
  - "Kalpakjian, S. & Schmid, S. R., Manufacturing Engineering and Technology, Ch. 21–26 (Machining Processes, Abrasive Operations, Machine Tools)"
  - "Oberg et al., Machinery's Handbook, 31st ed. (Speeds and Feeds, Twist Drills, Indexing, Grinding Wheels, Tapers)"
  - "Chapman, W. A. J., Workshop Technology, Part 2 & Part 3 (Machine Tools, Cutting Tools, Indexing, Jigs and Fixtures)"
  - "Machine Design with Machine Shop Practice References, Lec24 (Machine Shop Practice, p. 62)"
status: unread
board-subject: MD
tags:
  - machine-shop-theory
  - machine-tools
  - machining-operations
  - cutting-tools
  - reading-pack
needs:
  - "[[Tolerances, fits & standards]]"
  - "[[Mechanical Properties, Dislocations and Strengthening]]"
---

# Machine tools and operations

> [!abstract] Overview
> - **Section 1** develops metal-cutting mechanics, chip formation, the orthogonal wedge relation ($\alpha + \beta + \gamma = 90^\circ$), the ASA single-point tool signature, tool materials from carbon steel to CBN and diamond, Taylor's tool-life equation, and cutting fluids (Worked Example 1).
> - **Section 2** establishes cutting speed, spindle rpm (SI and US shop forms), feed rate, material removal rate (MRR), specific cutting energy, and motor power calculations (Worked Example 2).
> - **Section 3** covers engine lathe construction, workholding (chucks, centers, faceplates, mandrels, rests), lathe operations (turning, facing, grooving, knurling, threading, boring), taper turning by tailstock offset and compound rest, and turning time (Worked Example 3).
> - **Section 4** covers drilling machines, twist drill geometry ($118^\circ$ point angle, web, helix, lip clearance), standard hole-making and seat operations (boring, reaming, counterboring, countersinking, spotfacing, tapping), and through-hole drilling and tapping time (Worked Example 4).
> - **Section 5** covers milling machines, cutter types, up (conventional) versus down (climb) milling, slab and face milling approach and power, and Brown & Sharpe 40:1 dividing head indexing (Worked Example 5).
> - **Section 6** covers reciprocating machine tools (shaper, planer, slotter) with quick-return kinematics, progressive multi-tooth broaching, and power sawing (Worked Example 6).
> - **Section 7** covers grinding mechanics, cylindrical, surface, and centerless grinders, the ANSI/ISO 5-element grinding wheel marking code, wheel glazing, loading, dressing, and truing, and abrasive finishing (honing, lapping, polishing, buffing).
> - **Section 8** covers jigs versus fixtures, the 3-2-1 locating principle, conventional gear cutting (form milling, hobbing, shaping), and CNC architecture with core G-codes and M-codes.
> - **Section 9** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Machine-tool construction, workholding, and shop procedures follow Krar, Gill & Smid, *Technology of Machine Tools* (8th ed.), cited as *(Krar Sec. n)*, and W. A. J. Chapman, *Workshop Technology* (Parts 2 and 3), cited as *(Chapman Pt. n)*. Cutting mechanics, Taylor's equation, MRR, and grinding theory follow Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Ch. 21 to 25), cited as *(Groover Ch. n)*, and Serope Kalpakjian & Steven R. Schmid, *Manufacturing Engineering and Technology* (Ch. 21 to 26), cited as *(Kalpakjian & Schmid Ch. n)*. Standard speeds, feeds, drill angles, index plates, and wheel codes follow Oberg et al., *Machinery's Handbook* (31st ed.), cited as *(Machinery's Handbook)*, and *Machine Design with Machine Shop Practice References*, Lec24 (p. 62), cited as *(MDSP Ref. p. 62)*.

**How to read this pack.** Sections 1 and 2 supply the physics and arithmetic shared by every machine tool in the shop. Sections 3 through 7 walk through the five main conventional machining families (turning, hole-making, milling, reciprocating/broaching, grinding), and pair physical machine anatomy with its governing time and setup equations. Section 8 ties workholding, gear cutting, and CNC controls into the shop workflow. Worked examples use SI and US shop units side by side because Philippine ME board problems test both systems.

**Assumed background.** Dimensional limits, ISO IT grades, hole-basis fits (`H7`), screw thread classes (`2A/2B`, `6g/6H`), and surface roughness $R_a$ from [[Tolerances, fits & standards]]; plastic slip, ductility, strain hardening, hardness scales (BHN, HRC), and tempering of steels from [[Mechanical Properties, Dislocations and Strengthening]].

## 1. Cutting mechanics, tool geometry, and tool materials

Machining removes unwanted stock by forcing a hardened, wedge-shaped cutting tool into a workpiece so that metal shears off as chips along a narrow deformation zone. Every conventional machine tool in the shop (lathe, drill press, mill, shaper, planer, broach, and grinder) runs on this same physical wedge action *(Groover Ch. 21; Krar Sec. 6)*.

### 1.1 Chip formation and the orthogonal cutting wedge

Before a tool touches metal, the workpiece sits as a solid block of known ductility and hardness from [[Mechanical Properties, Dislocations and Strengthening]]. As the cutting edge advances at cutting speed $V$ with uncut chip thickness $t_0$, the metal ahead of the edge compresses and then shears plastically along a **shear plane** inclined at the shear angle $\phi$. The sheared layer slides up the **face** of the tool as a chip of thickness $t_c > t_0$, and exposes a newly generated surface behind the **flank** *(Groover Ch. 21; Kalpakjian & Schmid Ch. 21)*.

![[mto-01-cutting-tool-geometry-merchant.webp|480]]
*Orthogonal cutting zone showing the fundamental wedge angles ($\alpha + \beta + \gamma = 90^\circ$) and top view of an ASA single-point tool. Drawn from Groover Ch. 21 and MDSP Ref. p. 62.*

The three angles of the cutting wedge in a plane perpendicular to the cutting edge sum to a right angle because the rake angle is measured from the normal to the work surface while the clearance angle is measured from the work surface itself *(Chapman Pt. 2; Groover Ch. 21)*:

$$\alpha + \beta + \gamma = 90^\circ$$

where $\alpha$ is the **clearance (relief) angle** between the tool flank and the machined surface, $\beta$ is the **wedge (lip) angle** of the solid tool body between the face and the flank, and $\gamma$ is the **rake angle** between the tool face and the normal to the work surface.

> [!info] Rake angle ($\gamma$) and clearance angle ($\alpha$)
> The **rake angle** is the inclination of the tool face relative to a normal to the finished work surface; it controls chip flow, shear deformation, and cutting force. Positive rake reduces cutting force and power on ductile metals, while zero or negative rake strengthens the wedge on brittle tools or hard workpieces.
>
> The **clearance (relief) angle** is the gap angle between the tool flank and the freshly machined surface; it prevents the flank from rubbing against the work and generating friction heat.
>
> Relation: $\alpha + \beta + \gamma = 90^\circ$
>
> Units: degrees ($^\circ$)
>
> *(Chapman Pt. 2; Groover Ch. 21)*

> [!tip] Quick fact
> - **Chip thickness ratio:** $r = t_0 / t_c < 1$ because plastic shear always thickens the chip as it forms. Higher rake angle increases $\phi$ and $r$ and lowers cutting force.
> - **Free-cutting brass** is machined with **$0^\circ$ back rake** on an HSS tool so the tool does not dig or hook into the work.
> - **Harder workpieces** require **less rake** (stronger wedge $\beta$); **softer, ductile workpieces** (such as aluminum) use **larger positive rake** ($15^\circ$ to $25^\circ$) to shear cleanly.

Chip shape reflects the ductility and strain-hardening behavior established in [[Mechanical Properties, Dislocations and Strengthening]] *(Kalpakjian & Schmid Ch. 21)*:

| Chip type | Work material and conditions | Physical mechanism | Surface finish effect |
|---|---|---|---|
| **Continuous chip** | Ductile metals (mild steel, aluminum, copper) at high speed, fine feed, positive rake | Smooth plastic shear along a steady shear zone | Best surface finish; long ribbons require a chip breaker for safety |
| **Discontinuous (segmented) chip** | Brittle metals (cast iron, hard brass, cast bronze) or very low speed and heavy feed | Material fractures periodically along the shear plane before steady flow develops | Good on cast iron; poor and torn if forced on ductile steel |
| **Continuous chip with built-up edge (BUE)** | Ductile steels at low-to-medium speed with high tool-chip friction | Work-hardened metal pressure-welds onto the tool tip, grows, and periodically breaks off onto the workpiece | Rough, torn surface; eliminated by raising speed, adding coolant, or polishing the rake face |

### 1.2 Single-point tool nomenclature (ASA signature)

A single-point turning or shaping tool consists of the **shank** (clamped in the tool post), the **face** (top surface over which the chip flows), the **flank** (surface below the cutting edge), the **cutting edge** (intersection of face and flank), and the **nose** (rounded corner joining the side and end cutting edges) *(Krar Sec. 6; MDSP Ref. p. 62)*.

Under the American Standards Association (**ASA**) system, tool geometry is specified by a seven-element signature in a fixed order:

$$\text{BR} - \text{SR} - \text{ER} - \text{SRf} - \text{ECEA} - \text{SCEA} - R$$

| Position | Symbol | Full angle name | Physical function |
|---|---|---|---|
| 1 | BR | Back rake angle | Slope of face from nose to rear along shank axis; directs chip back |
| 2 | SR | Side rake angle | Slope of face across the shank width; primary control over chip curl and cutting force |
| 3 | ER | End relief (front clearance) angle | Prevents the end flank from rubbing the machined shoulder; smaller for large diameters |
| 4 | SRf | Side relief (side clearance) angle | Prevents the side flank from rubbing the feed helix; permits free feeding |
| 5 | ECEA | End cutting edge angle | Relieves the trailing edge from dragging across the finished diameter (typically $8^\circ$ to $15^\circ$) |
| 6 | SCEA | Side cutting edge angle | Spreads the chip load over a longer edge and protects the nose at entry; **Lead angle** $= 90^\circ - \text{SCEA}$ |
| 7 | $R$ | Nose radius (mm or in.) | Strengthens the tip and improves surface finish; too large a radius induces chatter |

> [!tip] Quick fact
> - **Lead angle vs. SCEA:** *Machinery's Handbook* defines the **lead angle** as the angle between the side cutting edge and a plane perpendicular to the feed direction, which equals $90^\circ - \text{SCEA}$.
> - **Relief angle for HSS on average mild steel or cast iron:** typically $5^\circ$ to $12^\circ$ ($8^\circ$ to $12^\circ$ is a standard shop range). After grinding a tool bit, hone the cutting edge with an **oilstone** to remove grinding burrs and extend edge life.

### 1.3 Cutting tool materials, tool wear, and Taylor's equation

During cutting, roughly 70% to 80% of the mechanical work converts into heat inside the shear zone and at the tool-chip interface. A cutting tool must therefore retain **red hardness** (hot hardness): the ability to stay hard at elevated cutting temperatures without losing its temper *(Groover Ch. 23; Machinery's Handbook)*.

| Tool material | Typical composition / hardness | Max operating temp. | Typical rake | Primary application |
|---|---|---|---|---|
| **High Carbon Steel (HCS)** | 0.9% to 1.4% C, 60–64 HRC | $\sim 250^\circ\text{C}$ ($480^\circ\text{F}$) | Positive | Hand tools, wood, slow-speed taps and dies; loses temper quickly in power cutting |
| **High-Speed Steel (HSS)** | T1 (18-4-1: 18% W, 4% Cr, 1% V) or M2 (Mo-type), 62–65 HRC | $\sim 600^\circ\text{C}$ ($1100^\circ\text{F}$) | Positive | Drills, taps, reamers, broaches, complex form cutters, interrupted cuts |
| **Cast Cobalt Alloys (Stellite)** | Co-Cr-W non-ferrous cast alloy | $\sim 800^\circ\text{C}$ ($1470^\circ\text{F}$) | Positive / zero | Deep, continuous roughing cuts on tough alloys |
| **Cemented Carbides** | WC + Co binder (straight grade for cast iron; TiC/TaC added for steel) | $\sim 1000^\circ\text{C}$ ($1800^\circ\text{F}$) | Negative (or small positive) | High-speed production turning and milling with indexable inserts |
| **Ceramics** | $\text{Al}_2\text{O}_3$ or $\text{Si}_3\text{N}_4$ | $\sim 1200^\circ\text{C}$ ($2200^\circ\text{F}$) | Negative | High-speed finishing of cast iron and hardened steels (brittle; no interrupted shocks) |
| **Cubic Boron Nitride (CBN)** | Second hardest synthetic material | $> 1000^\circ\text{C}$ ($1800^\circ\text{F}+$) | Negative | Hard turning of hardened steels ($> 45$ HRC) and superalloys |
| **Polycrystalline Diamond (PCD)** | Hardest known material | $\sim 700^\circ\text{C}$ (graphitizes on steel) | Positive | Non-ferrous alloys (Al, Cu), plastics, composites; **never used on ferrous steels** (chemical carbon affinity) |

> [!tip] Quick fact
> - **Why carbides and ceramics use negative rake:** These materials are very strong in compression but brittle in tension. A negative rake angle puts the cutting edge in compression and increases the wedge angle $\beta$ to prevent chipping.
> - **Main alloying element in classic T1 HSS (18-4-1):** **Tungsten (18%)**, with 4% chromium and 1% vanadium. Approximate hardness of an HSS end mill is **62 HRC**.

Tools fail by **flank wear** (abrasion on the clearance face, which degrades dimensional tolerance), **crater wear** (diffusion pit on the rake face at high speed), or **fracture/chipping**. At very low speeds, tool wear is dominated by mechanical plowing and BUE attrition; at high speeds, thermal softening dominates. Frederick Taylor established the empirical **Taylor tool-life equation** relating cutting speed $V$ and tool life $T$ (minutes to a standard wear criterion) *(Groover Ch. 23)*:

$$V T^n = C$$

where $n$ is the Taylor exponent (slope of the log-log line: $n \approx 0.08$ to $0.15$ for HSS, $0.20$ to $0.30$ for cemented carbide, $0.40$ to $0.60$ for ceramics) and $C$ is the cutting speed giving a 1-minute tool life ($T = 1\text{ min}$). Because $n$ is small, **cutting speed affects tool life far more strongly than feed or depth of cut**.

### 1.4 Cutting fluids

A cutting fluid performs two jobs: **cooling** (carrying away heat to protect tool temper and prevent thermal distortion of the workpiece) and **lubrication** (reducing friction along the tool-chip interface to suppress BUE and improve surface finish), while also flushing chips from the cut *(Krar Sec. 6; Chapman Pt. 2)*.

- **Soluble oil emulsion (water-miscible):** oil droplets suspended in water, usually mixed at **1 part soluble oil to 10 to 20 parts water** (1:20 is the standard general-purpose ratio). Used for ordinary turning, drilling, and milling on low-strength steel because water has high heat capacity while the oil prevents rust.
- **Straight cutting oils (mineral oil + lard or sulfurized/chlorinated EP additives):** high lubrication, lower cooling; used for heavy threading, tapping, gear cutting, and broaching.
- **Kerosene (or light mineral oil):** classic shop coolant for **aluminum** because it prevents soft aluminum from welding to the cutting edge.
- **Dry machining (or compressed air):** standard for **gray cast iron** (free graphite flakes provide internal solid lubrication, and wet cutting turns cast-iron dust into an abrasive paste that wears machine ways) and **free-cutting brass**.

> [!example] Worked Example 1. Wedge Angles and Taylor's Tool Life Equation
> **Problem.** (a) A single-point cutting tool has a clearance angle of $6^\circ$ and a lip (wedge) angle of $74^\circ$. Determine its rake angle. (b) In a turning test, a tool lasts $80\text{ min}$ at a cutting speed of $30\text{ m/min}$ and $8\text{ min}$ at $60\text{ m/min}$. Find the Taylor exponent $n$, the constant $C$, the cutting speed that yields a $4\text{-min}$ tool life, and the expected tool life at $45\text{ m/min}$. *(Board-style example based on Groover Ch. 23)*
>
> **Basis.** Orthogonal wedge geometry ($\alpha + \beta + \gamma = 90^\circ$) and Taylor's equation ($V T^n = C$) with constant feed and depth of cut.
>
> **Step 1. Rake angle from wedge relation**
> $$\gamma = 90^\circ - \alpha - \beta$$
> $$\gamma = 90^\circ - 6^\circ - 74^\circ = 10^\circ$$
>
> **Step 2. Taylor exponent $n$ from the two speed-life pairs**
> $$V_1 T_1^n = V_2 T_2^n \implies n = \frac{\ln(V_2 / V_1)}{\ln(T_1 / T_2)}$$
> $$n = \frac{\ln(60 / 30)}{\ln(80 / 8)} = \frac{\ln 2}{\ln 10} = \frac{0.69315}{2.30259} = 0.3010$$
>
> **Step 3. Taylor constant $C$**
> $$C = V_1 T_1^n$$
> $$C = (30\text{ m/min})(80)^{0.3010} = 30 \times 3.7400 = 112.20\text{ m/min}$$
>
> **Step 4. Cutting speed for $T_3 = 4\text{ min}$**
> $$V_3 = \frac{C}{T_3^n}$$
> $$V_3 = \frac{112.20}{4^{0.3010}} = \frac{112.20}{1.5179} = 73.92\text{ m/min}$$
>
> **Step 5. Tool life at $V_4 = 45\text{ m/min}$**
> $$T_4 = \left(\frac{C}{V_4}\right)^{1/n}$$
> $$T_4 = \left(\frac{112.20}{45}\right)^{1/0.3010} = (2.4933)^{3.3219} = 20.80\text{ min}$$
>
> > [!success] Answer
> > (a) Rake angle $\gamma = \mathbf{10^\circ}$. (b) $n = \mathbf{0.3010}$, $C = \mathbf{112.20\text{ m/min}}$, $V_3 = \mathbf{73.9\text{ m/min}}$ (for $4\text{ min}$ life), and $T_4 = \mathbf{20.8\text{ min}}$ (at $45\text{ m/min}$).

## 2. Speeds, feeds, material removal rate, and cutting power

Every rotating machining operation links surface speed at the cutting edge to spindle revolutions per minute through the circumference $\pi D$ of the rotating member (the workpiece in turning, or the cutter in drilling and milling) *(Krar Sec. 7; Groover Ch. 21; MDSP Ref. p. 62)*.

![[mto-02-taylor-tool-life-speed-rpm.webp|480]]
*Log-log Taylor tool-life curves across tool materials and required spindle rpm versus diameter for common shop cutting speeds. Drawn from Groover Ch. 23 and Machinery's Handbook.*

### 2.1 Cutting speed and spindle rpm

In **SI units**, with cutting speed $V$ in $\text{m/min}$ and diameter $D$ in $\text{mm}$:

$$V = \frac{\pi D N}{1000} \qquad \Longleftrightarrow \qquad N = \frac{1000 V}{\pi D}$$

In **US customary (shop) units**, with cutting speed $V$ in surface feet per minute ($\text{sfpm}$ or $\text{fpm}$) and diameter $D$ in inches ($\text{in.}$):

$$V = \frac{\pi D N}{12} \qquad \Longleftrightarrow \qquad N = \frac{12 V}{\pi D} \approx \frac{4 V}{D}$$

> [!note] Exact vs. shop-rule US rpm formula
> Because $12/\pi = 3.8197 \approx 4$, machinists often estimate rpm on the shop floor using $N \approx 4 V / D$. On the ME board exam, always compute the **exact** value $N = 12 V / (\pi D)$ first; use $4 V / D$ only when the problem explicitly asks for the shop-rule estimate or the choices match $4V/D$.

| Workpiece material | HSS turning speed ($\text{m/min}$) | HSS turning speed ($\text{fpm}$) | Carbide turning speed ($\text{m/min}$) |
|---|---|---|---|
| **Gray cast iron** | 15 to 25 | 50 to 80 | 60 to 120 |
| **Mild / low-carbon steel** | 25 to 35 | 80 to 115 | 100 to 180 |
| **Alloy / tool steel (annealed)** | 15 to 22 | 50 to 70 | 75 to 120 |
| **Free-cutting brass** | 60 to 90 | 200 to 300 | 180 to 300 |
| **Bronze (ordinary)** | 30 to 75 | 100 to 250 | 120 to 240 |
| **Aluminum alloys** | 90 to 150 | 300 to 500 | 250 to 600 |

*(Machinery's Handbook; Krar Sec. 7)*

> [!tip] Quick fact
> - **Modifying recommended cutting speed:** Heavy **depth of cut**, hard or abrasive scale, lack of coolant, or weak work setup require lowering $V$ below the handbook midpoint.
> - **For a fixed rpm $N$**, increasing drill or workpiece diameter $D$ **increases** cutting speed $V$ proportionally ($V \propto D$).

### 2.2 Feed rate, material removal rate (MRR), and power

**Feed** ($f$) is the tool advance per spindle revolution ($\text{mm/rev}$ or $\text{in./rev}$) in turning and drilling, per stroke ($\text{mm/stroke}$) in shaping and planing, or per tooth ($f_t$, $\text{mm/tooth}$) in milling. Multiplying by spindle speed gives the linear **feed rate** $f_m$ ($\text{mm/min}$ or $\text{in./min}$):

$$f_m = f N \quad (\text{turning, drilling}) \qquad \text{and} \qquad f_m = f_t n_t N \quad (\text{milling})$$

**Material removal rate ($\text{MRR}$)** is the volume of metal removed per unit time ($\text{mm}^3/\text{min}$ or $\text{in.}^3/\text{min}$). For straight turning at cutting speed $V$, feed $f$, and depth of cut $d$, the standard shop approximation is:

$$\text{MRR} \approx 1000\, V f d \quad (\text{mm}^3/\text{min},\ V\text{ in m/min},\ f\text{ in mm/rev},\ d\text{ in mm})$$

(The exact form uses the average diameter $D_{\text{avg}} = D - d$: $\text{MRR} = \pi D_{\text{avg}} d f N$.)

Multiplying MRR by the workpiece **specific cutting energy** $u$ (energy required to remove a unit volume, in $\text{J/mm}^3 = \text{W}\cdot\text{s/mm}^3$, or $\text{hp}\cdot\text{min/in.}^3$) gives the net cutting power $P_c$. Dividing by machine mechanical efficiency $\eta_m$ (typically 0.75 to 0.85) gives the required motor power $P_m$ *(Groover Ch. 21)*:

$$P_c = u \cdot \text{MRR} = F_c V \qquad \text{and} \qquad P_m = \frac{P_c}{\eta_m}$$

where $F_c$ is the main tangential cutting force (N) and $V$ is in $\text{m/s}$ when $P_c$ is in watts. Typical specific cutting energies: aluminum $0.7$ to $1.1\text{ J/mm}^3$, cast iron $1.1$ to $2.0\text{ J/mm}^3$, mild steel $2.0$ to $2.8\text{ J/mm}^3$, hardened alloy steel $3.0$ to $4.5\text{ J/mm}^3$ *(Kalpakjian & Schmid Ch. 21)*.

> [!example] Worked Example 2. Cutting Speed, Spindle RPM, MRR, and Motor Power
> **Problem.** (a) A mild steel bar of diameter $D = 80\text{ mm}$ is turned at a cutting speed $V = 45\text{ m/min}$, feed $f = 0.25\text{ mm/rev}$, and depth of cut $d = 3.0\text{ mm}$. The specific cutting energy is $u = 2.4\text{ J/mm}^3$ and the lathe drive efficiency is $\eta_m = 80\%$. Compute the spindle speed $N$, the material removal rate $\text{MRR}$, the cutting power $P_c$, the tangential cutting force $F_c$, and the required motor power $P_m$ in kW and hp. (b) In a US shop check, calculate the exact spindle rpm to turn a $6\text{-in.}$ cast-iron cylinder at $V = 50\text{ fpm}$. *(Board-style example based on Groover Ch. 21)*
>
> **Basis.** Standard shop MRR formula $\text{MRR} = 1000 V f d$ (exact average-diameter check noted); $1\text{ hp} = 0.7457\text{ kW}$.
>
> **Step 1. Spindle speed (SI)**
> $$N = \frac{1000 V}{\pi D} = \frac{1000(45\text{ m/min})}{\pi(80\text{ mm})} = 179.05\text{ rpm}$$
>
> **Step 2. Material removal rate**
> $$\text{MRR} = 1000 V f d = 1000(45\text{ m/min})(0.25\text{ mm/rev})(3.0\text{ mm}) = 33{,}750\text{ mm}^3/\text{min} = 562.50\text{ mm}^3/\text{s}$$
> *(Exact check using $D_{\text{avg}} = 77\text{ mm}$ gives $32{,}484\text{ mm}^3/\text{min}$, within $3.8\%$.)*
>
> **Step 3. Net cutting power and tangential cutting force**
> $$P_c = u \cdot \text{MRR} = \left(2.4\ \frac{\text{W}\cdot\text{s}}{\text{mm}^3}\right)\left(562.50\ \frac{\text{mm}^3}{\text{s}}\right) = 1350\text{ W} = 1.350\text{ kW}$$
> $$F_c = \frac{P_c}{V / 60} = \frac{1350\text{ W}}{(45 / 60)\text{ m/s}} = \frac{1350}{0.75} = 1800\text{ N}$$
>
> **Step 4. Required motor power**
> $$P_m = \frac{P_c}{\eta_m} = \frac{1.350\text{ kW}}{0.80} = 1.688\text{ kW} = \frac{1.688}{0.7457} = 2.26\text{ hp}$$
>
> **Step 5. US customary spindle speed for cast iron**
> $$N_{\text{US}} = \frac{12 V}{\pi D} = \frac{12(50\text{ fpm})}{\pi(6\text{ in.})} = 31.83\text{ rpm}$$
>
> > [!success] Answer
> > (a) $N = \mathbf{179.1\text{ rpm}}$, $\text{MRR} = \mathbf{33{,}750\text{ mm}^3/\text{min}}$, $P_c = \mathbf{1.350\text{ kW}}$, $F_c = \mathbf{1800\text{ N}}$, $P_m = \mathbf{1.69\text{ kW}\ (2.26\text{ hp})}$. (b) $N_{\text{US}} = \mathbf{31.8\text{ rpm}}$.

## 3. Lathe and turning operations

An **engine lathe** is a rigid cast-iron bed carrying a powered spindle on the left and a sliding support on the right. The workpiece rotates around its horizontal axis while a stationary single-point cutting tool, clamped on a movable carriage, feeds parallel or perpendicular to that axis to generate cylindrical, conical, flat-ended, or threaded surfaces. Without a lathe, producing concentric shafts, bores, and precision screw threads to IT7–IT8 tolerances from [[Tolerances, fits & standards]] is impractical *(Krar Sec. 10; Chapman Pt. 2)*.

![[mto-03-engine-lathe-taper-setup.webp|480]]
*Engine lathe principal assemblies and tailstock set-over geometry for external taper turning. Drawn from Krar Sec. 10 and MDSP Ref. p. 62.*

### 3.1 Engine lathe anatomy and workholding devices

A standard engine lathe consists of five main assemblies *(Krar Sec. 10)*:

1. **Bed:** heavy ribbed gray-cast-iron casting (high vibration damping) topped with precision-ground **ways** (inverted-V and flat) that align the headstock, carriage, and tailstock.
2. **Headstock:** fixed casting at the left end of the bed housing the main hollow **spindle**, drive gears, and **back gear** (engaging the back gear reduces spindle speed and multiplies torque for heavy roughing or threading).
3. **Tailstock:** movable casting at the right end of the bed; holds a **dead center** ($60^\circ$ hardened point, stationary while work rotates, requires lubrication) or **live center** (rotates on ball/roller bearings), holds drill chucks and reamers for axial hole-making, and offsets laterally for taper turning. A **pipe center** (large cone) supports open ends of pipes and hollow shells.
4. **Carriage:** rides on the bed ways to position and feed the tool. It comprises the **saddle** (H-shaped casting bridging the bed ways), the **cross-slide** (transverse feed for facing and depth of cut), the **compound rest** (swivels to any angle for short steep tapers and $29^\circ$–$30^\circ$ thread infeed), the **tool post**, and the **apron** (front panel housing feed clutches and the **half-nut** that engages the lead screw during threading).
5. **Feed rod and lead screw:** the **feed rod** drives normal longitudinal and cross power feeds; the precision **lead screw** is reserved strictly for thread cutting so its pitch accuracy is not worn down by routine turning.

**Workholding devices** match the geometry and accuracy required *(Krar Sec. 10; Chapman Pt. 2)*:

| Workholding device | Construction and gripping action | Best application |
|---|---|---|
| **3-jaw universal (self-centering) chuck** | Scroll plate moves all three jaws simultaneously | Fast gripping of round or hexagonal bar stock; lower concentricity than 4-jaw |
| **4-jaw independent chuck** | Four reversible jaws adjusted separately by individual screws | Square, irregular, or eccentric work; highest accuracy when trued with a dial indicator |
| **Collet chuck** | Split tapered sleeve (typical taper angle $15^\circ$–$30^\circ$) closed into a mating nose | Rapid, high-concentricity mass production of standard small bar sizes |
| **Faceplate** | Large slotted flat disk mounted on the spindle nose with clamps and counterweights | Asymmetric castings such as a $90^\circ$ pipe elbow flange |
| **Between centers (with lathe dog & drive plate)** | Workpiece center-drilled at both ends, driven by a bent-tail dog | Long shafts requiring high concentricity when reversed end-for-end |
| **Lathe mandrel** | Slightly tapered hardened shaft pressed into a finished bore using an arbor press | Turning an outside diameter strictly concentric with an existing internal hole (types: solid, expanding, gang, taper) |
| **Steady rest & follower rest** | 3-jaw stationary frame bolted to bed (steady) or 2-jaw frame bolted to saddle (follower) | Supporting slender shafts ($L/D > 10$) against bending and chatter |

> [!tip] Quick fact
> - **Lathe size specification:** stated by **swing over bed** (maximum diameter that clears the bed, equal to twice the center height) and **maximum distance between centers** (plus bed length).
> - **Mandrel trap:** Standard mandrel types are solid (plain), expanding, gang, and taper; **"contraction mandrel"** does not exist.
> - **Center-drilling** (combined drill and countersink) is always performed before supporting work on a $60^\circ$ dead center.

### 3.2 Standard lathe operations, taper turning, and thread cutting

- **Straight (cylindrical) turning:** tool feeds parallel to the spindle axis to reduce diameter $D_1$ to $D_2$; depth of cut is $d = (D_1 - D_2)/2$ (radial, half the diameter reduction).
- **Facing:** tool feeds radially across the end face to produce a flat surface perpendicular to the axis. The cutting edge must be set **dead on center height**; setting it above or below center leaves an uncut nub at the center.
- **Grooving / necking / undercutting:** plunging a narrow square-nose tool radially to cut a recess next to a shoulder (giving thread or grinding-wheel runout). **Parting-off** continues the groove to the center to sever the piece.
- **Chamfering:** beveling a sharp edge (usually $45^\circ$) to remove burrs and aid assembly.
- **Knurling:** pressing hardened patterned rollers against the rotating work to raise a diamond or straight grip pattern. Knurling is a **cold-forming (plastic displacement) process**, not a chip-removal operation, so it slightly increases the finished diameter *(Krar Sec. 10)*.
- **Boring:** enlarging an existing drilled or cored hole with a single-point boring bar to bring the bore concentric with the spindle axis.

**Taper turning** produces a uniform change in diameter along the axis. The **taper per unit length** (or taper per foot, $\text{TPF}$) is:

$$\text{Taper} = \frac{D - d}{l} \qquad \text{and} \qquad \tan\alpha = \frac{D - d}{2l}$$

where $D$ is the large diameter, $d$ is the small diameter, $l$ is the tapered length, and $\alpha$ is the **half-angle** of the taper. Three lathe methods generate tapers *(Krar Sec. 10; MDSP Ref. p. 62)*:

1. **Tailstock set-over (offset) method:** shifts the tailstock center sideways toward the operator by offset $S$ for long, shallow external tapers (half-angle under $\sim 8^\circ$):
   $$S = \frac{L(D - d)}{2l} = L \sin\alpha \approx \frac{L}{2}\left(\frac{D - d}{l}\right)$$
   where $L$ is the **total length of the workpiece between centers** (using the shorter tapered length $l$ gives the wrong offset).
2. **Compound rest method:** swivels the compound rest to the half-angle $\alpha$ and feeds by hand; used for short, steep tapers (both external and internal).
3. **Taper attachment:** a guide bar bolted behind the bed steers the cross-slide automatically at angle $\alpha$ while the workpiece stays aligned on centers; best for production external and internal tapers.

**Thread cutting** synchronizes spindle rotation with carriage travel via the lead screw and half-nut so the tool advances by one **lead** per spindle revolution (for a single-start thread, $\text{lead} = \text{pitch}\ p$; for a multiple-start thread with $k$ starts, $\text{lead} = k p$). A $60^\circ$ V-form tool cuts Unified and ISO Metric threads (tolerance classes `2A/2B` and `6g/6H` from [[Tolerances, fits & standards]]), with the compound rest swiveled $29^\circ$ to $29.5^\circ$ so cutting occurs mainly on one flank *(Krar Sec. 10)*.

### 3.3 Turning, facing, and boring machining time

For a continuous pass of cut length $L$ (plus any approach/overtravel allowance) at feed $f$ ($\text{mm/rev}$) and spindle speed $N$ ($\text{rpm}$), the machining time for turning or boring is *(MDSP Ref. p. 62; Groover Ch. 22)*:

$$t_m = \frac{L}{f N}$$

For **facing** a solid bar of diameter $D$ from the outer rim to the center, the radial travel is $D/2$, so $t_m = \frac{D}{2 f N}$ (at constant rpm).

> [!example] Worked Example 3. Lathe Turning Time and Tailstock Taper Offset
> **Problem.** (a) Determine the machining time in seconds to take one turning pass on a brass shaft $50\text{ mm}$ in diameter and $100\text{ mm}$ long at a cutting speed of $36\text{ m/min}$ and a feed of $0.40\text{ mm/rev}$ (neglect approach). (b) A steel bar of total length $L = 300\text{ mm}$ held between centers requires an external taper of length $l = 120\text{ mm}$ with large diameter $D = 48\text{ mm}$ and small diameter $d = 36\text{ mm}$. Compute the taper ratio, the tailstock offset $S$, and the half-angle $\alpha$. *(Board-style example based on Krar Sec. 10 and MDSP Ref. p. 62)*
>
> **Basis.** Single pass; constant rpm; exact tailstock offset formula $S = L(D-d)/(2l)$.
>
> **Step 1. Spindle speed for turning brass**
> $$N = \frac{1000 V}{\pi D} = \frac{1000(36\text{ m/min})}{\pi(50\text{ mm})} = 229.18\text{ rpm}$$
>
> **Step 2. Turning machining time**
> $$t_m = \frac{L}{f N} = \frac{100\text{ mm}}{(0.40\text{ mm/rev})(229.18\text{ rpm})} = 1.0908\text{ min} = 65.45\text{ s}$$
>
> **Step 3. Taper per unit length and ratio**
> $$\text{Taper} = \frac{D - d}{l} = \frac{48 - 36}{120} = 0.100\text{ mm/mm}\quad (1:10\text{ taper})$$
>
> **Step 4. Tailstock set-over $S$ and half-angle $\alpha$**
> $$S = \frac{L(D - d)}{2l} = \frac{(300\text{ mm})(48 - 36\text{ mm})}{2(120\text{ mm})} = 15.00\text{ mm}$$
> $$\alpha = \arctan\left(\frac{D - d}{2l}\right) = \arctan\left(\frac{12}{240}\right) = \arctan(0.05) = 2.86^\circ$$
>
> > [!success] Answer
> > (a) Turning time $t_m = \mathbf{65.5\text{ s}}$ ($1.09\text{ min}$). (b) Taper $= \mathbf{1:10}$, tailstock offset $S = \mathbf{15.0\text{ mm}}$, and half-angle $\alpha = \mathbf{2.86^\circ}$.

## 4. Drilling, boring, reaming, and tapping

A **drilling machine (drill press)** rotates a fluted cutting tool about a vertical spindle and feeds it axially into a clamped workpiece to generate cylindrical holes. Drilling is a rough-to-semifinish operation (typically IT10 to IT12 from [[Tolerances, fits & standards]]), so precision holes are subsequently bored or reamed *(Krar Sec. 9; Groover Ch. 22)*.

![[mto-04-twist-drill-geometry-operations.webp|480]]
*Twist drill point geometry with through-hole approach allowance $A$ and four standard drill-press hole profiles. Drawn from MDSP Ref. p. 62 and Krar Sec. 9.*

### 4.1 Drilling machines and twist drill geometry

Common shop drilling machines include the **sensitive drill press** (hand feed for small holes under 12 mm so the operator feels drill deflection), the **upright drill press** (power feed and geared head for medium work), the **radial drilling machine** (swiveling arm moves the spindle over large, heavy castings that cannot be repositioned easily), and **gang / multi-spindle drills** for sequential or simultaneous production holes *(Krar Sec. 9)*.

A standard **twist drill** has three main regions: **shank**, **body**, and **point** *(MDSP Ref. p. 62; Machinery's Handbook)*:

- **Shank:** **straight shank** (held in a 3-jaw drill chuck, usually $\le 13\text{ mm}$) or **Morse taper shank** (self-holding taper inserted directly into the spindle or sleeve for larger drills, driven by a flat **tang** and ejected with a tapered wedge called a **drift**).
- **Body:** contains two helical **flutes** (typical **helix angle $\approx 30^\circ$**; lower $12^\circ$–$22^\circ$ for hard cast iron or brass, higher $35^\circ$–$40^\circ$ for soft aluminum) that form the rake face, carry chips out, and admit coolant. The narrow raised strip along each flute is the **margin** (sets hole diameter and reduces wall friction), backed by **body clearance**. The central core separating the flutes is the **web**, which **thickens toward the shank** to resist torsional buckling.
- **Point:** the conical cutting end with two cutting **lips** joined by the **chisel edge** (the flat web tip, which extrudes rather than cuts). As a drill is resharpened back toward the thicker web, **web thinning (point thinning)** is performed to reduce excessive axial thrust force.

> [!tip] Quick fact
> - **Standard twist drill point angle:** **$118^\circ$** ($59^\circ$ per lip) for mild steel and cast iron. Hard steels and stainless alloys use **$135^\circ$ to $140^\circ$** (stronger lip); soft plastics and thin sheet use **$90^\circ$** (or $40^\circ$–$45^\circ$ per lip).
> - **Lip clearance angle:** $8^\circ$ to $12^\circ$ behind the cutting edge (larger for soft metals, smaller for hard metals).
> - **Drill troubleshooting:** Unequal lip lengths or lip angles cut an **oversize hole**. Excessive speed burns the **outer corners** of the lips and draws the drill's temper. Squealing indicates a dull/improperly ground drill, overheating, or lack of coolant. Always clamp the workpiece in a vise or strap clamp, never hold it by hand or with gloves.

### 4.2 Hole-finishing and threading operations

| Operation | Tool used | Primary physical purpose | Typical tolerance / note |
|---|---|---|---|
| **Center drilling** | Combined drill and countersink | Starts a rigid, accurate hole location or cuts a $60^\circ$ lathe center seat | Prevents twist drill wander |
| **Boring** | Single-point boring bar | Enlarges an existing hole AND **corrects hole axis position/concentricity** | IT7 to IT8; rigid bar needed |
| **Reaming** | Multi-flute reamer (straight or **left-hand spiral** to prevent corkscrewing into the work) | Sizes and smooths a previously drilled/bored hole to tight roundness and finish | IT6 to IT7 (`H7` hole-basis); removes $0.1$–$0.4\text{ mm}$; **never reverse a reamer** when withdrawing |
| **Counterboring** | Piloted counterbore | Cuts a flat-bottomed cylindrical recess at the top of a hole | Seats a **socket-head cap screw** or hex bolt flush |
| **Countersinking** | Conical countersink ($82^\circ$ US, $90^\circ$ metric, $60^\circ$ center) | Cuts a chamfered conical seat at the top of a hole | Seats a flat-head screw flush or deburrs hole entry |
| **Spotfacing** | Shallow counterbore / fly cutter | Squares and smooths a thin flat circular boss around a hole on a rough casting | Provides a square bearing seat for a nut or washer |
| **Tapping** | Hand or machine tap (**taper**, **plug**, **bottoming** set) | Cuts internal screw threads inside a pre-drilled tap hole | Metric 75% thread tap drill: $\text{TDS} \approx D - p$; US: $\text{TDS} \approx D - 1/\text{TPI}$ |

*(MDSP Ref. p. 62; Krar Sec. 9; Chapman Pt. 2)*

> [!tip] Quick fact
> - **Reamer vs. boring bar:** A reamer follows the existing hole axis and corrects **size, roundness, and finish**, NOT position; only **boring** corrects a misaligned hole location.
> - **Three-tap set:** **Taper tap** (8–10 chamfered threads, starts easily), **Plug tap** (3–5 chamfered threads, general through/deep holes), **Bottoming tap** (1–1.5 chamfered threads, finishes threads to the bottom of a blind hole). Taps are resharpened by grinding their **flutes** (or chamfer relief), never the outside diameter.

### 4.3 Drilling and tapping machining time

To drill completely through a plate of thickness $L$, the drill tip must travel past the bottom face by the **cone approach allowance** $A$ so the full diameter $D$ breaks through *(Groover Ch. 22; Machinery's Handbook)*:

$$A = \frac{D}{2 \tan(\theta / 2)} \qquad \text{and} \qquad t_m = \frac{L + A}{f N}$$

For the standard $\theta = 118^\circ$ point angle ($\theta/2 = 59^\circ$), $\frac{1}{2\tan 59^\circ} = 0.3004 \approx 0.30$, so $A \approx 0.30 D$. For a **blind hole** of depth $L$ measured to the full-diameter shoulder, $L$ already includes the depth of full-diameter penetration, so $t_m = L / (f N)$ (or $L + A$ if measured to the cone tip; state the basis clearly).

During **tapping**, the tap advances axially by exactly one thread **pitch** $p$ per spindle revolution ($f = p = 1/\text{TPI}$ in inches, or $p = 25.4 / \text{TPI}$ in mm), so:

$$t_{\text{tap}} = \frac{L}{p N}$$

> [!example] Worked Example 4. Through-Hole Drilling Time and Tapping Time
> **Problem.** (a) Compute the machining time in seconds to drill a $20\text{ mm}$ diameter through-hole in a steel plate $25\text{ mm}$ thick using a standard $118^\circ$ twist drill at a cutting speed of $30\text{ m/min}$ and a feed of $0.20\text{ mm/rev}$. (b) Determine the time in seconds to tap a $90\text{ mm}$ deep hole with a $1.5\text{-in.}$ diameter tap having $6\text{ threads per inch (TPI)}$ turning at $60\text{ rpm}$. *(Board-style example based on Groover Ch. 22 and Machinery's Handbook)*
>
> **Basis.** Through-hole includes cone approach $A = D / [2\tan(59^\circ)]$; tapping feed equals thread pitch $p = 25.4/\text{TPI}$ (forward cutting stroke only).
>
> **Step 1. Drill spindle speed**
> $$N = \frac{1000 V}{\pi D} = \frac{1000(30\text{ m/min})}{\pi(20\text{ mm})} = 477.46\text{ rpm}$$
>
> **Step 2. Drill point approach $A$ and effective travel $L_{\text{eff}}$**
> $$A = \frac{D}{2\tan(118^\circ / 2)} = \frac{20\text{ mm}}{2\tan 59^\circ} = \frac{10}{1.6643} = 6.01\text{ mm}$$
> $$L_{\text{eff}} = L + A = 25 + 6.01 = 31.01\text{ mm}$$
>
> **Step 3. Drilling machining time**
> $$t_m = \frac{L_{\text{eff}}}{f N} = \frac{31.01\text{ mm}}{(0.20\text{ mm/rev})(477.46\text{ rpm})} = 0.3247\text{ min} = 19.48\text{ s}$$
>
> **Step 4. Tap pitch and tapping time**
> $$p = \frac{25.4\text{ mm/in.}}{6\text{ threads/in.}} = 4.2333\text{ mm/rev}$$
> $$t_{\text{tap}} = \frac{L}{p N} = \frac{90\text{ mm}}{(4.2333\text{ mm/rev})(60\text{ rpm})} = 0.3543\text{ min} = 21.26\text{ s}$$
>
> > [!success] Answer
> > (a) Through-hole drilling time $t_m = \mathbf{19.5\text{ s}}$. (b) Tapping time $t_{\text{tap}} = \mathbf{21.3\text{ s}}$.

## 5. Milling machines, cutters, and indexing

A **milling machine** feeds a clamped workpiece slowly into a fast-rotating **multi-point cutter** whose teeth take interrupted bites of metal. Because each tooth cuts only part of every revolution and cools during the remaining arc, milling removes metal rapidly across flat planes, slots, keyways, pockets, helical flutes, and gear teeth *(Krar Sec. 11; Groover Ch. 22)*.

![[mto-05-up-vs-down-milling-indexing.webp|480]]
*Up (conventional) milling versus down (climb) milling showing chip-thickness progression and vertical cutting-force direction. Drawn from Groover Ch. 22 and Krar Sec. 11.*

### 5.1 Milling machine types, cutters, and up vs. down milling

The classic shop mill is the **column-and-knee** machine: a vertical **column** houses the drive motor and spindle, a vertical-travel **knee** supports a cross-travel **saddle** and longitudinal **table**, and on horizontal mills a top **overarm** supports the outer end of the cutter **arbor** *(Krar Sec. 11)*.

- **Plain horizontal milling machine:** horizontal spindle; table moves in $X, Y, Z$.
- **Universal horizontal milling machine:** adds a swiveling table housing (up to $\pm 45^\circ$) so helical gears, flutes, and twist drills can be milled with a dividing head.
- **Vertical milling machine:** spindle axis is vertical (perpendicular to the table), ideal for face milling, end milling, pockets, and die cavities.
- **Planer-type (bed-type) milling machine:** heavy rigid bed with multiple spindle heads built for heavy-duty production work.

**Common milling operations and cutters:**
- **Plain (slab) milling:** horizontal cylindrical cutter machines a flat surface parallel to the arbor axis.
- **Face milling:** large multi-insert cutter machines a flat surface perpendicular to the spindle axis.
- **End milling:** shank-mounted cutter cuts slots, pockets, shoulders, and contours.
- **Straddle milling:** **two side milling cutters** spaced on the same arbor machine two opposite parallel faces simultaneously (such as hex bolt flats).
- **Gang milling:** **two or more different cutters** mounted on the same arbor machine a complex multi-stepped profile in a single pass.
- **Saw (slitting) milling:** thin circular saw cutter cuts narrow slots or parts off stock.
- **Form milling:** shaped cutter mills irregular contours or gear teeth. **Form-relieved cutters** are always resharpened on the **front face of the teeth** so their profile stays unchanged.

| Feature | Up (Conventional) Milling | Down (Climb) Milling |
|---|---|---|
| **Cutter vs. table motion** | Cutter rotates **against** the direction of table feed at the cut | Cutter rotates **with** the direction of table feed at the cut |
| **Chip thickness** | Starts at **zero** and grows to maximum at exit | Starts at **maximum** at entry and tapers to zero at exit |
| **Vertical force** | **Upward** (tends to lift the workpiece out of the vise) | **Downward** (seats the workpiece firmly against the table) |
| **Tool wear & finish** | Initial rubbing burnishes and work-hardens the surface; higher chatter tendency with straight teeth | Clean shearing entry; better surface finish and longer tool life |
| **Machine requirement** | Safe on older machines with leadscrew backlash | Requires a **backlash eliminator** or CNC ballscrew so the cutter does not pull the table into the teeth |

*(Groover Ch. 22; Kalpakjian & Schmid Ch. 24)*

### 5.2 Milling feed rate, approach distance, machining time, and power

In milling, the table feed rate $f_m$ ($\text{mm/min}$) depends on the feed per tooth $f_t$ ($\text{mm/tooth}$), the number of cutter teeth $n_t$, and the cutter spindle speed $N$ ($\text{rpm}$) *(MDSP Ref. p. 62; Groover Ch. 22)*:

$$f_m = f_t n_t N$$

Before the full depth of cut is reached, the cutter must travel an **approach distance** $A$ *(Groover Ch. 22)*:
- **Plain (slab) milling** (cutter diameter $D$, depth of cut $d$): $A = \sqrt{d(D - d)}$.
- **Face milling** (cutter centered on workpiece of width $W \le D$): $A = D/2$ (for full entry) or $A = \frac{1}{2}\left(D - \sqrt{D^2 - W^2}\right)$ for minimum entry when $W < D$.

Total machining time for a workpiece of length $L$ (plus overtravel $O$, if specified) is:

$$t_m = \frac{L + A + O}{f_m}$$

Material removal rate and net cutting power are:

$$\text{MRR} = W d f_m \qquad \text{and} \qquad P_c = u \cdot \text{MRR}$$

where $W$ is the width of cut (mm), $d$ is the depth of cut (mm), and $f_m$ is in $\text{mm/min}$ (divide by 60 to convert $\text{mm}^3/\text{min}$ to $\text{mm}^3/\text{s}$ when $u$ is in $\text{J/mm}^3$).

### 5.3 Dividing head and indexing

A **universal dividing head (indexing head)** is a milling attachment that rotates a workpiece through exact angular increments to machine gear teeth, splines, flutes, or polygon flats. Inside a standard dividing head, a single-start worm drives a **40-tooth worm wheel**, giving a **40:1 reduction ratio**: 40 full turns of the index crank rotate the workpiece spindle by 1 complete revolution ($360^\circ$) *(Krar Sec. 11; Chapman Pt. 3)*.

- **Simple (plain) indexing** for $N_{\text{div}}$ equal divisions:
  $$T = \frac{40}{N_{\text{div}}} \quad (\text{crank turns per division})$$
- **Angular indexing** for an angle $\theta$ (in degrees): since 1 crank turn equals $360^\circ / 40 = 9^\circ$:
  $$T = \frac{\theta}{9^\circ} = \frac{\theta\ (\text{in minutes})}{540'}$$

Fractional turns are counted on interchangeable **Brown & Sharpe index plates**:
- **Plate 1:** 15, 16, 17, 18, 19, 20 holes
- **Plate 2:** 21, 23, 27, 29, 31, 33 holes
- **Plate 3:** 37, 39, 41, 43, 47, 49 holes

Other indexing methods include **direct indexing** (rapid plate on spindle nose with 24, 30, or 36 holes; worm disengaged), **compound indexing** (two separate crank movements on two hole circles of one plate), and **differential indexing** (change gears link the spindle back to the index plate so prime divisions like 53 or 97 can be indexed) *(Chapman Pt. 3; Machinery's Handbook)*.

> [!tip] Quick fact
> - **Standard dividing head ratio:** **40:1**, so 1 full crank turn rotates the workpiece by $9^\circ$.
> - **Board favorite:** On a standard 40:1 dividing head, **3 holes on a 27-hole circle** index $(3/27) \times 9^\circ = \mathbf{1^\circ}$!

> [!example] Worked Example 5. Milling Time, Power, and Dividing Head Indexing
> **Problem.** (a) A mild steel block $500\text{ mm}$ long and $100\text{ mm}$ wide is slab-milled in one pass at a depth of cut $d = 5\text{ mm}$ using a $120\text{ mm}$ diameter plain milling cutter with $10$ teeth. Cutting speed is $V = 30\text{ m/min}$, feed per tooth is $f_t = 0.15\text{ mm/tooth}$, specific cutting energy is $u = 2.8\text{ J/mm}^3$, and machine efficiency is $80\%$. Compute the spindle speed $N$, table feed rate $f_m$, approach distance $A$, machining time $t_m$ (neglecting overtravel), cutting power $P_c$, and motor power $P_m$. (b) On a standard 40:1 Brown & Sharpe dividing head, determine the crank turns and hole circle needed for (i) $36$ equal gear teeth and (ii) an angular spacing of $38^\circ 40'$. *(Board-style example based on Groover Ch. 22 and Krar Sec. 11)*
>
> **Basis.** Plain (slab) milling approach $A = \sqrt{d(D-d)}$; Brown & Sharpe plates 1–3.
>
> **Step 1. Cutter rpm and table feed rate**
> $$N = \frac{1000 V}{\pi D} = \frac{1000(30\text{ m/min})}{\pi(120\text{ mm})} = 79.58\text{ rpm}$$
> $$f_m = f_t n_t N = (0.15\text{ mm/tooth})(10\text{ teeth})(79.58\text{ rpm}) = 119.37\text{ mm/min}$$
>
> **Step 2. Approach distance and machining time**
> $$A = \sqrt{d(D - d)} = \sqrt{(5)(120 - 5)} = \sqrt{575} = 23.98\text{ mm}$$
> $$t_m = \frac{L + A}{f_m} = \frac{500 + 23.98}{119.37} = 4.39\text{ min}$$
>
> **Step 3. Material removal rate and power**
> $$\text{MRR} = W d f_m = (100\text{ mm})(5\text{ mm})(119.37\text{ mm/min}) = 59{,}683\text{ mm}^3/\text{min} = 994.7\text{ mm}^3/\text{s}$$
> $$P_c = u \cdot \text{MRR} = \left(2.8\ \frac{\text{W}\cdot\text{s}}{\text{mm}^3}\right)\left(994.7\ \frac{\text{mm}^3}{\text{s}}\right) = 2785\text{ W} = 2.785\text{ kW}$$
> $$P_m = \frac{P_c}{\eta_m} = \frac{2.785\text{ kW}}{0.80} = 3.482\text{ kW}$$
>
> **Step 4. Dividing head indexing**
> - For $36$ divisions:
>   $$T = \frac{40}{36} = 1\frac{4}{36} = 1\frac{1}{9} = 1\frac{2}{18}\quad (\text{1 full turn + 2 holes on 18-hole circle, Plate 1; or 3 holes on 27-hole circle, Plate 2})$$
> - For $\theta = 38^\circ 40' = 38.6667^\circ$:
>   $$T = \frac{38 + 40/60}{9} = \frac{116/3}{9} = \frac{116}{27} = 4\frac{8}{27}\quad (\text{4 full turns + 8 holes on 27-hole circle, Plate 2})$$
>
> > [!success] Answer
> > (a) $N = \mathbf{79.6\text{ rpm}}$, $f_m = \mathbf{119.4\text{ mm/min}}$, $A = \mathbf{24.0\text{ mm}}$, $t_m = \mathbf{4.39\text{ min}}$, $P_c = \mathbf{2.79\text{ kW}}$, $P_m = \mathbf{3.48\text{ kW}}$. (b) 36 teeth: **1 turn + 2 holes on 18-hole circle**; $38^\circ 40'$: **4 turns + 8 holes on 27-hole circle**.

## 6. Shaping, planing, slotting, broaching, and power sawing

When flat planes, T-slots, or internal keyways must be cut with simple single-point or linear multi-tooth tooling, shops turn to reciprocating machines and broaches *(Krar Sec. 12; Chapman Pt. 2)*.

![[mto-06-shaper-quick-return-broach.webp|480]]
*Crank-and-slotted-lever quick-return mechanism of a horizontal shaper and progressive tooth profile of a pull broach. Drawn from Chapman Pt. 2 and Groover Ch. 22.*

### 6.1 Shaper, planer, and slotter

All three reciprocating machines cut metal only on the **forward (cutting) stroke** and lift the tool clear via a hinged **clapper box** on the idle **return stroke**. Cross-feed (in $\text{mm/stroke}$) occurs **at the end of the return stroke** so the tool never drags sideways while buried in the cut *(Chapman Pt. 2; Krar Sec. 12)*.

| Machine tool | What moves during cut | What feeds | Typical size & application |
|---|---|---|---|
| **Shaper** | **Tool (ram) reciprocates** horizontally | Stationary workpiece on table indexes transversely | Small-to-medium flat horizontal, vertical, or angular surfaces (five principal parts: base, column, ram, table, tool head/slide) |
| **Planer** | **Workpiece (table) reciprocates** horizontally | Stationary tool head(s) on cross-rail feed transversely | Long, heavy castings (machine beds, large frames) too heavy for a shaper; open-side or double-housing |
| **Slotter (vertical shaper)** | **Tool (ram) reciprocates** vertically | Work table has **three feeds** (longitudinal, transverse, rotary) | Internal keyways, internal splines, vertical flat and curved slots |

To waste less time on the idle return, mechanical shapers use a **crank-and-slotted-lever** (or Whitworth) **quick-return mechanism**: the rotating bull gear drives a crankpin through a larger arc $\alpha_c$ during the forward cutting stroke and a smaller arc $\alpha_r$ during the return stroke. The **usual cutting-to-return time ratio is $3:2$** (meaning return speed $V_r = 1.5\,V_c$), and ram stroke length is proportional to crank radius *(Chapman Pt. 2)*.

For a stroke length $L_s$ (work length plus approach and overtravel, in meters), cutting speed $V_c$ ($\text{m/min}$), return speed $V_r$ ($\text{m/min}$), workpiece width $W$ ($\text{mm}$), and cross-feed $f$ ($\text{mm/stroke}$), the time per double stroke and total machining time per pass are *(MDSP Ref. p. 62; Groover Ch. 22)*:

$$t_{\text{stroke}} = \frac{L_s}{V_c} + \frac{L_s}{V_r} = \frac{L_s}{V_c}\left(1 + \frac{V_c}{V_r}\right) \qquad \text{and} \qquad t_m = \left(\frac{W}{f}\right) t_{\text{stroke}}$$

### 6.2 Broaching and power sawing

A **broach** is a long bar carrying a row of progressively taller cutting teeth divided into **roughing** (large rise per tooth), **semi-finishing**, and **finishing** (equal height for final sizing) sections. A broaching machine pulls or pushes the broach in **one single linear stroke** to finish internal keyways, splines, square/hex holes, or complex external contours to IT7–IT8 accuracy with high production speed *(Groover Ch. 22; Kalpakjian & Schmid Ch. 24)*.

**Power sawing** parts bar stock and cuts rough contours using a **power hacksaw** (reciprocating blade; releases pressure on return stroke), **horizontal/vertical bandsaw** (continuous loop blade, fastest and narrowest kerf), or **circular cold saw**. Proper tooth pitch keeps **at least 2 to 3 teeth** engaged in the work thickness at all times (coarse 4–6 TPI for thick soft stock; fine 18–32 TPI for thin tubing and sheet metal) so teeth do not straddle and strip *(Krar Sec. 8)*.

> [!example] Worked Example 6. Shaper Machining Time with Quick-Return Ratio
> **Problem.** A cast-iron block $250\text{ mm}$ long and $180\text{ mm}$ wide is machined on a horizontal shaper. Approach plus overtravel totals $50\text{ mm}$, cutting speed is $V_c = 15\text{ m/min}$, the cutting-to-return time ratio is $3:2$ ($V_r = 1.5 V_c = 22.5\text{ m/min}$), and cross-feed is $f = 0.50\text{ mm/stroke}$. Calculate the strokes per minute, the time for one pass, and the total machining time for two passes (rough and finish). *(Board-style example based on Chapman Pt. 2 and Groover Ch. 22)*
>
> **Basis.** Stroke length $L_s = 250 + 50 = 300\text{ mm} = 0.300\text{ m}$; return speed $V_r = 22.5\text{ m/min}$.
>
> **Step 1. Time per double stroke and stroke rate**
> $$t_{\text{stroke}} = \frac{L_s}{V_c} + \frac{L_s}{V_r} = \frac{0.300\text{ m}}{15\text{ m/min}} + \frac{0.300\text{ m}}{22.5\text{ m/min}} = 0.02000 + 0.01333 = 0.03333\text{ min/stroke}$$
> $$N_s = \frac{1}{t_{\text{stroke}}} = \frac{1}{0.03333} = 30.0\text{ strokes/min}$$
>
> **Step 2. Number of strokes per pass**
> $$n_{\text{strokes}} = \frac{W}{f} = \frac{180\text{ mm}}{0.50\text{ mm/stroke}} = 360\text{ strokes}$$
>
> **Step 3. Machining time for one pass and two passes**
> $$t_{1\text{ pass}} = (360\text{ strokes})(0.03333\text{ min/stroke}) = 12.00\text{ min}$$
> $$t_{2\text{ passes}} = 2 \times 12.00\text{ min} = 24.00\text{ min}$$
>
> > [!success] Answer
> > Stroke rate $N_s = \mathbf{30.0\text{ strokes/min}}$, one-pass time $= \mathbf{12.0\text{ min}}$, and two-pass time $= \mathbf{24.0\text{ min}}$.

## 7. Grinding and abrasive surface finishing

**Grinding** removes metal with a fast-rotating wheel bonded from thousands of tiny, irregular abrasive grains, each acting as a microscopic negative-rake cutting tool. Because each grain cuts an ultra-thin chip at high wheel speed ($25$ to $35\text{ m/s}$), grinding machines hardened steels ($> 55\text{ HRC}$) that conventional cutting tools cannot touch and achieves tight IT4 to IT6 tolerances ($0.0025\text{ mm}$ order of accuracy) and surface roughness $R_a = 0.2$ to $0.8\ \mu\text{m}$ from [[Tolerances, fits & standards]] *(Groover Ch. 25; Krar Sec. 13)*.

![[mto-07-grinding-wheel-marking-centerless.webp|480]]
*Standard ANSI/ISO 5-element grinding wheel marking code and centerless grinding work-support geometry. Drawn from Machinery's Handbook and Krar Sec. 13.*

### 7.1 ANSI/ISO grinding wheel marking system and wheel selection

Every standard bonded abrasive wheel carries a five-element designation (plus optional manufacturer prefix and suffix), such as **`51 A 46 L 5 V 23`** *(Machinery's Handbook; Groover Ch. 25)*:

| Position | Example | Parameter | Standard meaning and selection rule |
|---|---|---|---|
| 1 | `A` | **Abrasive type** | **`A` = Aluminum oxide ($\text{Al}_2\text{O}_3$, Aloxite):** tough, for **high-tensile steels**; **`C` = Silicon carbide (SiC):** harder and sharper, for **low-tensile cast iron, brass, aluminum, carbides**; **`D` = Diamond**; **`B` = CBN** |
| 2 | `46` | **Grain (grit) size** | Screen mesh number: **coarse** (10–24, rapid stock removal), **medium** (30–60, general grinding), **fine** (70–180, finishing), **very fine** (220–600, lapping/superfinishing) |
| 3 | `L` | **Grade (bond hardness)** | Letters **`A` (softest) to `Z` (hardest)** measuring how tightly the bond holds grains before they break free |
| 4 | `5` | **Structure (grain spacing)** | Numbers **`1` (densest) to `16` (most open)** measuring pore space for chip clearance |
| 5 | `V` | **Bond type** | **`V` = Vitrified** (clay + water fired in kiln; **most common**, rigid, porous, unaffected by coolants); **`B` = Resinoid** (high-speed snagging/cut-off); **`R` = Rubber** (wet cut-off, regulating wheels); **`E` = Shellac** (fine mirror finishes); **`S` = Silicate** (cool grinding of tools); **`M` = Metal** (diamond/CBN wheels) |

> [!important] The golden rule of grinding wheel grade
> Use a **hard-grade wheel for soft materials** and a **soft-grade wheel for hard materials**. When grinding a hard steel, abrasive grains dull rapidly; a softer bond lets dulled grains fracture away to expose fresh, sharp edges (**self-sharpening**). On a soft material, grains stay sharp longer, so a harder bond holds them without wasting the wheel.

> [!tip] Quick fact
> - **Grinding wheel size specification:** given by **outer diameter $\times$ width (thickness) $\times$ bore (arbor hole) diameter**.
> - **Glazing vs. loading:** **Glazing** is the shiny dulling of abrasive grains (caused by a wheel that is too hard, grit too fine, or speed too high). **Loading** is the clogging of wheel pores with soft, ductile metal chips (aluminum, brass).
> - **Dressing vs. truing:** **Dressing** cleans the wheel face to remove glazing and loading and restore sharp cutting grains. **Truing** restores exact concentricity and geometric profile (often done together with a diamond dresser). **Balancing** equalizes mass around the wheel to prevent vibration.
> - **Snagging:** rough hand or heavy grinding used to remove gates, fins, and sprues from rough castings.

### 7.2 Grinding machines and abrasive superfinishing

- **Surface grinder:** generates flat planes using a reciprocating or rotary magnetic chuck under a horizontal or vertical wheel spindle.
- **Cylindrical grinder (plain, internal, universal):** grinds external diameters between centers or internal bores held in a chuck; a **universal cylindrical grinder** handles external, internal, and tapered work. In **internal cylindrical grinding**, the wheel and workpiece rotate in opposite directions at the contact zone (or same rotational sense in space so surface vectors oppose and prevent climb-grabbing) *(Krar Sec. 13)*.
- **Centerless grinder:** supports cylindrical pins and shafts **without centers** on a **work-rest blade** between a fast **grinding wheel** and a slow rubber-bonded **regulating wheel** (tilted slightly to control axial **through-feed**, or straight for **in-feed/plunge** grinding of stepped parts).

**Superfinishing and micro-abrasive processes** achieve the finest tolerances (IT3 to IT5) and surface finishes ($R_a < 0.2\ \mu\text{m}$) *(Kalpakjian & Schmid Ch. 26; Chapman Pt. 3)*:

| Process | Abrasive medium | Motion and typical stock removal | Primary application |
|---|---|---|---|
| **Honing** | Bonded abrasive sticks (stones) on an expanding mandrel | Combined slow rotation + axial reciprocation; removes **$< 0.125\text{ mm}$** ($0.001$–$0.005\text{ in.}$) | Finishing **internal bores** (engine cylinders, hydraulic sleeves) to tight tolerance with oil-retaining **cross-hatch** marks |
| **Lapping** | **Loose abrasive slurry** (oil + fine grit) charged into a soft cast-iron or copper lap | Random figure-8 motion under light pressure; removes $< 0.025\text{ mm}$ | Ultra-flat gauge blocks, optical flats, mating valve seats, final size control ($R_a < 0.1\ \mu\text{m}$) |
| **Polishing** | Fine abrasive glued to a flexible leather, felt, or cloth wheel | High-speed flexible contact | Removing scratches and tool marks for smooth appearance (little dimensional control) |
| **Buffing** | Very fine compound (rouge, tripoli) on soft stitched cotton/muslin wheel | High-speed wiping | Producing a **mirror-bright lustrous finish** with virtually zero stock removal |

## 8. Jigs, fixtures, gear cutting, and CNC machining

Once a part design enters batch or mass production, manual layout and handwheel positioning become bottlenecks. Shops achieve repeatability through dedicated workholding (jigs and fixtures), specialized gear-generating machines, and computer numerical control (CNC) *(Krar Sec. 14–15; Groover Ch. 22)*.

![[mto-08-321-locating-cnc-axes.webp|480]]
*The 3-2-1 locating principle constraining all six degrees of freedom and standard right-hand CNC vertical-mill axes with G02/G03 arc directions. Drawn from Groover Ch. 22 and Krar Sec. 15.*

### 8.1 Jigs, fixtures, and the 3-2-1 locating principle

> [!info] Jig vs. Fixture
> A **jig** is a workholding device that **holds, locates, and supports** the workpiece **AND guides the cutting tool** (typically via hardened tool-steel **drill bushings**: fixed, renewable, or **slip bushings** when two or more tools such as a drill and reamer pass through the same hole).
>
> A **fixture** is a rigid workholding device that **holds and locates** the workpiece securely against cutting forces (usually on a mill, lathe, or grinder) **without guiding the cutting tool**; setting blocks are used with a feeler gauge to set cutter position. Fixture clamps are commonly made of **case-hardened mild steel**.
>
> *(Chapman Pt. 3; Krar Sec. 14)*

To locate any rigid prismatic workpiece uniquely in space without over-constraining it, tooling designers apply the **3-2-1 locating principle**, constraining all **6 degrees of freedom** (3 translations $T_x, T_y, T_z$ and 3 rotations $R_x, R_y, R_z$) *(Kalpakjian & Schmid Ch. 25)*:
1. **3 primary locating pins** on the base plane constrain 3 DOF ($T_z, R_x, R_y$).
2. **2 secondary locating pins** on a perpendicular side plane constrain 2 DOF ($T_y, R_z$).
3. **1 tertiary locating pin** on the third orthogonal plane constrains the final 1 DOF ($T_x$).
Clamps then apply holding force strictly toward the locating pins, never opposing them.

### 8.2 Gear cutting processes

Conventional gear teeth are produced by either **forming** or **generating** *(Groover Ch. 22; Kalpakjian & Schmid Ch. 24)*:
- **Form milling:** uses an involute **form-relieved cutter** on a horizontal mill with a dividing head; slow and approximate (one cutter covers a range of tooth counts), suited to repair or single-piece jobs.
- **Gear hobbing:** continuous **generating** process using a helical worm-like multi-tooth cutter (**hob**) synchronized with the rotating gear blank; the fastest, most accurate method for external spur, helical, and worm gears. Cannot cut internal gears or gears close to a shoulder.
- **Gear shaping (Fellows method):** uses a reciprocating hardened **pinion-shaped cutter** that rotates in mesh with the blank; uniquely capable of cutting **internal gears**, cluster gears, and gears adjacent to shoulders.
- **Gear finishing:** **gear shaving** (before heat treatment) and **gear grinding** (after hardening) achieve final quiet-running tooth profiles.

### 8.3 Introduction to CNC machining and G/M-code basics

**Computer Numerical Control (CNC)** replaces manual handwheels with a dedicated computer controller driving precision ballscrews along programmed toolpaths *(Krar Sec. 15; Groover Ch. 39)*.

- **Open-loop control:** uses **stepper motors** with no position feedback; simpler and lower cost, but missed steps under heavy load cause undetected position errors.
- **Closed-loop control:** uses **DC/AC servo motors** paired with optical **encoders** or linear scales that continuously compare actual position against commanded position and correct errors in real time; standard on industrial CNC mills and lathes.
- **Coordinate axes (Right-Hand Rule):** the **$Z$-axis** is always parallel to the **main spindle** ($+Z$ moves the tool away from the workpiece); on a vertical machining center, $+X$ is to the operator's right and $+Y$ is away from the operator.

| Code | Category | Function |
|---|---|---|
| `G00` | Motion | **Rapid positioning** (non-cutting traverse at maximum axis speed) |
| `G01` | Motion | **Linear interpolation** (straight-line cutting at programmed feed rate `F`) |
| `G02` / `G03` | Motion | **Circular interpolation**: `G02` clockwise (CW), `G03` counterclockwise (CCW) |
| `G20` / `G21` | Units | `G20` inch mode; `G21` metric (mm) mode |
| `G28` | Reference | Return to machine home (reference) position |
| `G90` / `G91` | Coordinates | `G90` **absolute** coordinates (from part origin); `G91` **incremental** (from current position) |
| `M03` / `M04` / `M05` | Spindle | `M03` spindle ON clockwise; `M04` spindle ON CCW; `M05` spindle STOP |
| `M06` | Tooling | Automatic **tool change** |
| `M08` / `M09` | Coolant | `M08` flood coolant ON; `M09` coolant OFF |
| `M30` | Program | End of program and rewind to start |

*(Krar Sec. 15; Machinery's Handbook)*

## 9. Self-checks

> [!question]- 1. A single-point turning tool has a clearance angle of $7^\circ$ and a lip (wedge) angle of $73^\circ$. What is its rake angle, and why would a machinist reduce that rake angle when switching from mild steel to hardened alloy steel?
> > [!success]- Answer
> > By the wedge relation $\alpha + \beta + \gamma = 90^\circ$, $\gamma = 90^\circ - 7^\circ - 73^\circ = \mathbf{10^\circ}$. Reducing the rake angle increases the wedge angle $\beta$, putting more solid tool material behind the cutting edge to resist chipping and conduct heat away when cutting harder alloys.

> [!question]- 2. In Taylor's tool-life equation $V T^n = C$ for a carbide insert with $n = 0.25$, by what factor does tool life $T$ change if the operator doubles the cutting speed $V$?
> > [!success]- Answer
> > Since $V_2 T_2^n = V_1 T_1^n$, $\frac{T_2}{T_1} = \left(\frac{V_1}{V_2}\right)^{1/n} = \left(\frac{1}{2}\right)^{1/0.25} = \left(\frac{1}{2}\right)^4 = \mathbf{\frac{1}{16}}$ ($6.25\%$ of the original tool life). Doubling speed slashes tool life sixteenfold.

> [!question]- 3. Why must a lathe operator set the cutting tool dead on center height when facing, and why is a 4-jaw independent chuck chosen over a 3-jaw universal chuck for eccentric turning?
> > [!success]- Answer
> > Setting the tool above or below center during facing leaves an uncut center nub because the cutting edge never passes through the axis of rotation. A 4-jaw independent chuck allows each jaw to be adjusted separately so an eccentric axis can be aligned with the spindle centerline, whereas a 3-jaw universal chuck forces all three jaws symmetrically around the geometric center.

> [!question]- 4. What is the drill point approach allowance $A$ for a $12\text{ mm}$ standard $118^\circ$ twist drill, and what defect occurs if the two cutting lips are ground to unequal lengths?
> > [!success]- Answer
> > $A = \frac{12}{2\tan 59^\circ} = \mathbf{3.61\text{ mm}}$ ($\approx 0.30 D$). If the two lips have unequal lengths, the chisel point shifts off the drill axis and the longer lip sweeps a larger radius and cuts an **oversize hole**.

> [!question]- 5. On a standard 40:1 dividing head, what angle of workpiece rotation is produced by moving the index crank 3 holes on a 27-hole circle, and why is down (climb) milling avoided on worn manual mills?
> > [!success]- Answer
> > One crank turn equals $9^\circ$, so $3/27$ of a turn indexes $\frac{3}{27} \times 9^\circ = \mathbf{1^\circ}$. In down (climb) milling, the cutter pulls the workpiece in the feed direction; if the table leadscrew has backlash, the table lurches forward into the cutter and causes tooth fracture and heavy gouging.

> [!question]- 6. Decode the grinding wheel marking `51 A 46 L 5 V 23` and explain whether you would switch to a harder or softer grade when changing from mild steel to hardened tool steel.
> > [!success]- Answer
> > `51` = manufacturer prefix, `A` = aluminum oxide abrasive, `46` = medium grit size, `L` = medium grade (bond hardness), `5` = dense-to-medium structure, `V` = vitrified bond, `23` = manufacturer record. Switch to a **softer grade** (lower letter, e.g., `H` or `J`) for hardened tool steel so dulled grains break away faster and self-sharpen.

> [!question]- 7. A drill press operator needs to drill and then ream 500 identical holes in cast brackets without laying out each part. Should the shop build a jig or a fixture, and what type of bushing is needed?
> > [!success]- Answer
> > Build a **drill jig** (because it must both locate/hold the bracket and **guide** the rotary tools) fitted with **slip (renewable) bushings** so the drill bushing can be swapped quickly for the larger reamer bushing through the same liner.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Cutting Speed, Spindle RPM, and Turning/Drilling Time
- **Spot it:** Given diameter $D$, cutting speed $V$ ($\text{m/min}$ or $\text{fpm}$), feed $f$, and length $L$ (or plate thickness); asks for rpm $N$, machining time $t_m$, or penetration rate.
- **3-Minute Steps:**
  1. Convert to consistent units ($D$ in mm with $V$ in $\text{m/min}$, or $D$ in in. with $V$ in $\text{fpm}$).
  2. Solve $N = \frac{1000 V}{\pi D}$ (SI) or $N = \frac{12 V}{\pi D}$ (US).
  3. For turning: $t_m = L / (f N)$. For through-hole drilling ($118^\circ$ drill): add $A = \frac{D}{2\tan 59^\circ} \approx 0.30 D$, then $t_m = (L + A)/(f N)$. For tapping: $f = p = 25.4/\text{TPI}$, then $t_{\text{tap}} = L/(p N)$.
  4. Multiply minutes by 60 if choices are in seconds.
- **Traps & conventions:** Forgetting the $1000$ in SI or $12$ in US; forgetting the drill point allowance $A$ on a through-hole; confusing depth of cut $d = (D_1 - D_2)/2$ with diameter reduction $D_1 - D_2$.
- **Sanity check:** A $20\text{ mm}$ drill at $30\text{ m/min}$ runs near $477\text{ rpm}$; larger diameter always means lower rpm for the same cutting speed.

### Pattern 2: Taylor's Tool-Life Equation ($V T^n = C$)
- **Spot it:** Two pairs of $(V_1, T_1)$ and $(V_2, T_2)$ given; asks for $n$, $C$, or a third speed/life.
- **3-Minute Steps:**
  1. Compute $n = \frac{\ln(V_2/V_1)}{\ln(T_1/T_2)}$ (note the inverted ratio $T_1/T_2$ so $n > 0$).
  2. Compute $C = V_1 T_1^n$ (check against $V_2 T_2^n$).
  3. Solve $V_3 = C / T_3^n$ or $T_3 = (C / V_3)^{1/n}$.
- **Traps & conventions:** Swapping $T_1/T_2$ gives a negative $n$; using base-10 log is fine for $n$ as long as both numerator and denominator use the same log base.
- **Sanity check:** $n$ must lie between $0.08$ and $0.60$; higher speed must always give shorter tool life.

### Pattern 3: Milling Feed Rate, Approach, Power, and Indexing
- **Spot it:** Given cutter diameter $D$, teeth $n_t$, feed per tooth $f_t$, depth $d$, width $W$, or dividing head divisions $N_{\text{div}}$ / angle $\theta$.
- **3-Minute Steps:**
  1. Find $N = 1000 V / (\pi D)$ and table feed $f_m = f_t n_t N$.
  2. Add approach: slab milling $A = \sqrt{d(D-d)}$; face milling $A = D/2$ (centered). Time $t_m = (L + A)/f_m$.
  3. Power: $\text{MRR} = W d f_m / 60$ ($\text{mm}^3/\text{s}$), $P_c = u \cdot \text{MRR} / 1000$ ($\text{kW}$), $P_m = P_c / \eta_m$.
  4. Indexing (40:1 head): $T = 40 / N_{\text{div}}$ or $T = \theta / 9^\circ$; scale the fractional remainder to a Brown & Sharpe plate circle (15–49).
- **Traps & conventions:** Using $f_t$ instead of $f_m = f_t n_t N$ in $t_m$; forgetting to divide $\text{mm}^3/\text{min}$ by 60 before multiplying by $u$ in $\text{J/mm}^3$.
- **Sanity check:** On a 40:1 head, 40 divisions = 1 full turn; 20 divisions = 2 turns; 3 holes on 27-hole circle = $1^\circ$.

### Pattern 4: Tailstock Taper Offset and Shaper/Planer Time
- **Spot it:** Tapered shaft held between centers with total length $L$ and taper length $l$; or shaper/planer with stroke length $L_s$, width $W$, cross-feed $f$, and quick-return ratio.
- **3-Minute Steps:**
  1. Taper offset: $S = \frac{L(D - d)}{2l}$ (use total length $L$, not $l$, in numerator).
  2. Shaper/planer: $t_{\text{stroke}} = \frac{L_s}{V_c} + \frac{L_s}{V_r}$, strokes $= W/f$, $t_m = (W/f)\,t_{\text{stroke}}$ (multiply by number of passes).
- **Traps & conventions:** Using $l$ instead of $L$ in tailstock offset; forgetting to add approach/overtravel to workpiece length $L_w$ to get stroke length $L_s$; inverting the 3:2 ratio ($V_r > V_c$, so return takes *less* time than cutting).
- **Sanity check:** Return time must be shorter than cutting time ($t_r = \frac{2}{3} t_c$ for a 3:2 ratio).

## Appendix A. Formula sheet

| Quantity | Formula | Units / Notes |
|---|---|---|
| Fundamental cutting wedge | $\alpha + \beta + \gamma = 90^\circ$ | $\alpha$ clearance, $\beta$ lip/wedge, $\gamma$ rake ($^\circ$) |
| Lead angle vs. SCEA | $\text{Lead} = 90^\circ - \text{SCEA}$ | ASA single-point tool ($^\circ$) |
| Chip thickness ratio | $r = t_0 / t_c$ | $r < 1$; $t_0$ uncut, $t_c$ deformed chip |
| Taylor's tool-life equation | $V T^n = C$, $\quad n = \frac{\ln(V_2/V_1)}{\ln(T_1/T_2)}$ | $V$ speed, $T$ life (min), $n \in [0.08, 0.60]$ |
| Cutting speed & rpm (SI) | $V = \frac{\pi D N}{1000}$, $\quad N = \frac{1000 V}{\pi D}$ | $V$ ($\text{m/min}$), $D$ ($\text{mm}$), $N$ ($\text{rpm}$) |
| Cutting speed & rpm (US) | $V = \frac{\pi D N}{12}$, $\quad N = \frac{12 V}{\pi D} \approx \frac{4 V}{D}$ | $V$ ($\text{fpm}$), $D$ ($\text{in.}$), $N$ ($\text{rpm}$) |
| Turning MRR (shop approx.) | $\text{MRR} \approx 1000\, V f d$ | $\text{mm}^3/\text{min}$ ($V$ m/min, $f$ mm/rev, $d$ mm) |
| Cutting & motor power | $P_c = u \cdot \text{MRR} = F_c V$, $\quad P_m = P_c / \eta_m$ | $u$ ($\text{J/mm}^3$), $\text{MRR}$ ($\text{mm}^3/\text{s}$), $P_c$ (W) |
| Turning / boring time | $t_m = \frac{L}{f N}$ | $L$ cut length, $f$ feed/rev, $N$ rpm |
| Taper & tailstock set-over | $\text{Taper} = \frac{D-d}{l}$, $\quad S = \frac{L(D-d)}{2l}$, $\quad \tan\alpha = \frac{D-d}{2l}$ | $L$ total bar length, $l$ taper length |
| Through-hole drilling time | $A = \frac{D}{2\tan(\theta/2)} \approx 0.30 D\ (118^\circ)$, $\quad t_m = \frac{L + A}{f N}$ | $L$ plate thickness, $\theta$ point angle |
| Tapping time & metric tap drill | $t_{\text{tap}} = \frac{L}{p N}$, $\quad \text{TDS} \approx D - p$ | $p = 25.4 / \text{TPI}$ (mm/rev) |
| Milling feed rate & time | $f_m = f_t n_t N$, $\quad t_m = \frac{L + A + O}{f_m}$ | Slab $A = \sqrt{d(D-d)}$; face $A = D/2$ |
| Milling MRR | $\text{MRR} = W d f_m$ | $W$ cut width, $d$ depth, $f_m$ table feed |
| Dividing head indexing (40:1) | $T = \frac{40}{N_{\text{div}}}$, $\quad T = \frac{\theta}{9^\circ}$ | Crank turns; 1 turn $= 9^\circ$ |
| Shaper / planer time | $t_{\text{stroke}} = \frac{L_s}{V_c} + \frac{L_s}{V_r}$, $\quad t_m = \left(\frac{W}{f}\right) t_{\text{stroke}}$ | $L_s$ stroke (m), $W$ width (mm), $f$ mm/stroke |

## Appendix B. Board traps

1. **Lead angle vs. side rake angle:** Lead angle lies between the side cutting edge and the plane perpendicular to feed travel ($90^\circ - \text{SCEA}$); side rake angle is a slope of the tool face.
2. **Negative rake on carbides and ceramics:** HSS uses positive rake; brittle cemented carbides and ceramics use **negative rake** to place the edge in compression.
3. **Diamond tools on steel:** Diamond (PCD) is the hardest material, yet it is **never used on ferrous steels** because carbon diffuses chemically into hot iron; use **CBN** for hardened steel.
4. **Knurling is not chip removal:** Knurling displaces metal by cold plastic forming and slightly *increases* shaft diameter.
5. **Reaming corrects size and finish, not hole location:** Only **boring** (single-point) corrects a drifted hole axis. Never turn a reamer backward when withdrawing it.
6. **Drill point angle vs. lip angle:** A standard drill has a **$118^\circ$ included point angle**, which equals **$59^\circ$ per lip** (from the drill axis). Board questions ask both forms.
7. **Through-hole drill approach $A$:** Forgetting $A \approx 0.30 D$ underestimates through-hole drilling time on thin plates by 20% to 35%.
8. **Tailstock offset uses total bar length $L$:** Even when only part of the bar ($l$) is tapered, the centers sit at the ends of the bar, so $S = \frac{L(D-d)}{2l}$ uses $L$ in the numerator.
9. **Up vs. down milling motion:** Up (conventional) milling feeds **against** cutter rotation (lifts work); down (climb) milling feeds **with** cutter rotation (pushes work down, needs zero backlash).
10. **Shaper vs. planer motion:** In a **shaper**, the **tool** reciprocates while the work is stationary; in a **planer**, the **workpiece table** reciprocates under a stationary tool.
11. **Grinding wheel grade inversion:** **Hard wheel for soft material, soft wheel for hard material** (and `A` aluminum oxide for high-tensile steel vs. `C` silicon carbide for low-tensile cast iron and carbides).
12. **Jig vs. fixture:** A **jig** holds work **and guides the tool** (with bushings); a **fixture** only holds and locates the work.
13. **Soluble oil ratio:** General machining coolant is an emulsion of **1 part soluble oil to 10–20 parts water** (1:20 standard), not 20:1 oil-to-water.
14. **Form-relieved cutters:** Always reground on the **front face of the teeth**, never on the outer periphery or flank.

## Appendix C. Source index and figure specifications

### Source Index

| Source | Chapters / Pages | Mapped Pack Sections |
|---|---|---|
| Krar, Gill & Smid, *Technology of Machine Tools* (8th ed.) | Sec. 6 (Cutting Tools), Sec. 7 (Speeds/Feeds), Sec. 8 (Sawing), Sec. 9 (Drilling), Sec. 10 (Lathes), Sec. 11 (Milling), Sec. 12 (Shaper/Planer), Sec. 13 (Grinding), Sec. 14–15 (Jigs, Fixtures, CNC) | Sections 1–8 |
| Groover, M. P., *Fundamentals of Modern Manufacturing* | Ch. 21 (Metal Machining Theory), Ch. 22 (Machining Operations), Ch. 23 (Cutting Tool Technology), Ch. 25 (Grinding), Ch. 39 (CNC) | Sections 1–8, Worked Examples 1–6 |
| Kalpakjian, S. & Schmid, S. R., *Manufacturing Engineering and Technology* | Ch. 21 (Cutting Fundamentals), Ch. 24 (Milling, Broaching, Gear Mfg.), Ch. 25 (Machine Tools & Workholding), Ch. 26 (Abrasive Processes) | Sections 1, 2, 5, 6, 7, 8 |
| Oberg et al., *Machinery's Handbook* (31st ed.) | Tool Geometry, Speeds and Feeds, Twist Drills, Indexing, Grinding Wheel Marking, Tapers, CNC G/M Codes | Sections 1–5, 7, 8, Appendix A |
| Chapman, W. A. J., *Workshop Technology* | Part 2 (Cutting Tools, Lathes, Shapers, Planers, Drills); Part 3 (Milling, Indexing, Grinding, Jigs & Fixtures) | Sections 1, 3, 4, 5, 6, 7, 8 |
| *Machine Design with Machine Shop Practice References* | Lec24: Machine Shop Practice (p. 62) | Sections 1, 2, 3, 4, 5, 6, Appendix A |

### Figure Specifications (`Images/`)

| Figure File | Section | Description |
|---|---|---|
| `mto-01-cutting-tool-geometry-merchant.webp` | Section 1.1 | Orthogonal cutting shear zone with $\alpha + \beta + \gamma = 90^\circ$ wedge angles and ASA single-point tool top view |
| `mto-02-taylor-tool-life-speed-rpm.webp` | Section 2.1 | Log-log Taylor tool-life curves (HSS, carbide, ceramic, Worked Example 1) and spindle rpm vs. diameter chart |
| `mto-03-engine-lathe-taper-setup.webp` | Section 3.1 | Engine lathe principal assemblies (headstock, chuck, carriage, tailstock) and tailstock set-over taper geometry |
| `mto-04-twist-drill-geometry-operations.webp` | Section 4.1 | Twist drill $118^\circ$ point geometry with approach $A$ and four standard hole profiles (drilling/reaming, counterboring, countersinking, spotfacing) |
| `mto-05-up-vs-down-milling-indexing.webp` | Section 5.1 | Up (conventional) vs. down (climb) milling chip-thickness progression and vertical cutting-force vectors |
| `mto-06-shaper-quick-return-broach.webp` | Section 6.1 | Crank-and-slotted-lever quick-return mechanism (3:2 ratio) and progressive multi-tooth broach profile |
| `mto-07-grinding-wheel-marking-centerless.webp` | Section 7.1 | Visual decoder of ANSI/ISO wheel code `51 A 46 L 5 V 23` and centerless grinding wheel/blade geometry |
| `mto-08-321-locating-cnc-axes.webp` | Section 8.1 | 3-2-1 locating principle (6 DOF) and CNC vertical-mill right-hand axes with G02/G03 arc directions |
