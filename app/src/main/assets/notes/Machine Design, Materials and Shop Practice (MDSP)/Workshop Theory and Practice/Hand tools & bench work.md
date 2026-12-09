---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Workshop Theory and Practice
topic: "Hand tools & bench work"
subtopic:
  - Workshop Safety & Organization
  - Layout & Bench Practice
  - Wrenches, Hammers & Holding
  - Files, Saws & Cutting Tools
  - Hand Threading & Hole Finishing
  - Sheet Metal Work & Metal Joining Foundations
  - Patternmaking, Bench Foundry, Forging & Piping Basics
concepts:
  - workshop safety, PPE, LOTO, 5S and fire classes
  - datum-based layout, surface plates, scribers and punches
  - bench vises, clamps, hammers, screwdrivers and wrenches
  - torque wrench extension adapter formula
  - hacksaw blade pitch, 3-tooth rule, tooth set and cutting time
  - file nomenclature, cut types, coarseness grades and filing methods
  - cold chisel angles and hand scrapers
  - hand taps, tap drill size formulas, dies and hand reamers
  - sheet metal gauges, seams and bend allowance
  - oxy-acetylene flames, gas consumption and oxy-fuel cutting
  - soldering, brazing and SMAW foundations
  - pattern allowances, hand forging operations and pipe threading
sources:
  - "Krar, Gill & Smid, Technology of Machine Tools, 8th ed., Sec. 3-5"
  - "Hajra Choudhury, Elements of Workshop Technology, Vol. 1, Ch. 2, 10, 14-17"
  - "Chapman, Workshop Technology, Part 1, Ch. 3-7"
  - "Llovido, Machine Design Reviewer (Lecture), Sec. V (pp. 98-99) and Sec. W / PSME Code 2008 Ch. 14 (pp. 100-104)"
  - "AERC Handouts, Day 25 (Machine Shop: Hacksaw and Oxy-Acetylene Welding, pp. 5-6)"
  - "Oberg et al., Machinery's Handbook, 31st ed. (Tap Drill Sizes, Bend Allowance, Sheet Gauges)"
status: unread
board-subject: MD
tags:
  - workshop-theory-and-practice
  - hand-tools
  - bench-work
  - reading-pack
semester: 2nd Year - 2nd Semester
needs:
  - "[[Engineering drawing & standards]]"
---
# Hand tools and bench work

> [!abstract] Overview
> - **Section 1** covers workshop safety, personal protective equipment (PPE), lockout/tagout (LOTO), 5S housekeeping, fire classes, and compressed-gas cylinder handling.
> - **Section 2** bridges engineering drawings to the bench through **datum-based layout**, surface plates, scribers, dividers, combination squares, and prick vs. center punches (Worked Example 1), with a brief map to [[Measuring tools & metrology]].
> - **Section 3** examines holding, striking, and driving tools: bench vises, clamps, hammers, screwdrivers, pliers, wrenches, and the **torque-wrench extension formula** (Worked Example 2).
> - **Section 4** covers **hacksaws** (blade pitch, the 3-tooth rule, tooth-set patterns, blade materials, and power-hacksaw cutting time in Worked Example 3).
> - **Section 5** treats **files** (anatomy, cut patterns, coarseness grades, cross-sectional shapes, filing techniques, and pinning), **cold chisels** (types and cutting-edge angles), and **hand scrapers**.
> - **Section 6** develops **hand threading and hole finishing**: three-piece hand tap sets, metric and Unified tap drill size calculations (Worked Example 4), dies, hand reamers, and screw extractors.
> - **Section 7** introduces **sheet-metal work** (gauges, seams, and bend allowance), **metal joining foundations** (soldering, brazing, oxy-acetylene welding and cutting, and SMAW), and **basic shop crafts** (patternmaking allowances, bench foundry, hand forging, and piping practice), with Worked Example 5.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Krar, Gill & Smid, *Technology of Machine Tools* (8th ed., Sections 3 to 5), cited as *(Krar Sec. n)*; Hajra Choudhury, *Elements of Workshop Technology* (Vol. 1, Chapters 2, 10, 14 to 17), cited as *(Hajra Choudhury Vol. 1, Ch. n)*; Chapman, *Workshop Technology* (Part 1, Chapters 3 to 7), cited as *(Chapman Pt. 1, Ch. n)*; Llovido, *Machine Design Reviewer (Lecture)*, Sections V and W (citing PSME Code 2008, Ch. 14), cited as *(Llovido Sec. V/W, p. n)*; AERC Handouts Day 25 (Machine Shop, pp. 5 to 6), cited as *(AERC Day 25, p. n)*; and *Machinery's Handbook* (31st ed.), cited as *(Machinery's Handbook)*.

**How to read this pack.** Sections 1, 3, 5, and the descriptive parts of Section 7 build physical intuition and board-tested tool classifications. Sections 2, 3.4, 4.3, 6.2, and 7.1 to 7.2 pair those mechanisms with direct calculations (bolt-circle chords, torque-extension settings, power-hacksaw cutting time, tap drill sizes, oxy-acetylene gas consumption, and sheet-metal bend allowance).

**Assumed background.** Drawing scales, orthographic views, datum edges, and limits/tolerances from [[Engineering drawing & standards]]. Precision metrology (Vernier calipers, micrometers, dial indicators, gauge blocks, and sine bars) continues in [[Measuring tools & metrology]]; ISO 286 limits and fits live in [[Tolerances, fits & standards]]; powered machine tools (lathe, milling, drilling, shaping, grinding) continue in [[Machine tools & operations]].

## 1. Workshop safety, organization and fire control

A machine shop concentrates rotating spindles, flying hot chips, sharp cutting edges, heavy castings, and pressurized flammable gases in one room. Before a machinist picks up a file or clamps stock into a vise, shop discipline keeps minor slips from turning into amputations, eye injuries, or cylinder explosions. Safe bench practice relies on physical barriers, verified energy isolation, and tidy workstations rather than operator reflexes. *(Krar Sec. 1; Hajra Choudhury Vol. 1, Ch. 1)*

> [!tip] Quick fact
> - **Eye protection:** Safety glasses with side shields are mandatory at all times in the workshop; face shields are added over safety glasses for grinding and chipping. *(Krar Sec. 1)*
> - **Rotating machinery rule:** Never wear gloves, loose sleeves, rings, watches, or neckties near rotating spindles, drill presses, or lathes because fabric and jewelry snag and pull hands into the machine. *(Krar Sec. 1)*
> - **Compressed-air hazard:** Never use compressed air to blow chips off clothing or skin; high-pressure air can drive metal splinters into the eyes or force air bubbles into the bloodstream (air embolism). Use a brush instead. *(Krar Sec. 1)*

### 1.1 PPE, machine guarding, LOTO and 5S

Personal protective equipment (PPE) is the last barrier between the worker and a hazard after engineering controls (guards, enclosures, ventilation) are in place. Standard bench and shop PPE includes ANSI Z87.1 safety glasses, closed-toe steel-toe leather shoes, fitted shop clothing, ear protection near chipping or grinding benches, and leather gloves strictly for handling rough sheet metal, hot forgings, or heavy bar stock away from moving spindles. *(Krar Sec. 1)*

> [!info] Lockout/Tagout (LOTO)
> **Lockout/Tagout** is the formal procedure of isolating a machine from all energy sources (electrical, pneumatic, hydraulic, gravitational, or stored spring energy), securing the disconnecting device with a personal padlock, and attaching an identification tag before maintenance or setup begins.
>
> Only the person who installed the lock may remove it, and the operator must test the start control after locking out to verify zero energy state.
>
> *(Krar Sec. 1)*

Workshop housekeeping follows the Japanese **5S methodology**, which keeps tools traceable and benches free of slippery oil films or hidden scrap:

| Step | Japanese Term | English Equivalent | Bench Application |
|---|---|---|---|
| **1S** | *Seiri* | Sort | Remove unneeded scrap, broken blades, and obsolete fixtures from the bench |
| **2S** | *Seiton* | Set in order | Assign a shadow board or tray slot for every file, wrench, and punch |
| **3S** | *Seiso* | Shine | Brush metal chips from vises and wipe oil spills after every job |
| **4S** | *Seiketsu* | Standardize | Post color-coded tool locations, inspection checklists, and PPE zones |
| **5S** | *Shitsuke* | Sustain | Audit benches routinely so discipline persists without reminders |

*(Hajra Choudhury Vol. 1, Ch. 1)*

### 1.2 Fire triangle, fire classes and compressed gas safety

Combustion requires three elements simultaneously: **fuel**, **oxygen** (oxidizer), and **heat** (ignition energy). Removing any one side of the **fire triangle** extinguishes the fire: cooling removes heat (water), smothering excludes oxygen ($\text{CO}_2$ or foam), and starving cuts off fuel (closing a cylinder valve). On the modern **fire tetrahedron**, a fourth element is the uninhibited chemical chain reaction interrupted by dry-chemical agents. *(Hajra Choudhury Vol. 1, Ch. 1)*

| Fire Class (NFPA / US & PH) | Fuel Type | Correct Extinguisher | Hazard if Wrong Agent Used |
|---|---|---|---|
| **Class A** | Ordinary combustibles (wood, paper, rags, cloth) | Water, foam, ABC dry chemical | None for water |
| **Class B** | Flammable liquids and gases (cutting oil, gasoline, acetylene) | $\text{CO}_2$, foam, dry chemical (BC/ABC) | Water spreads burning oil |
| **Class C** | Energized electrical equipment (motors, panels, welders) | $\text{CO}_2$, dry chemical (non-conductive) | Water or foam causes electrocution |
| **Class D** | Combustible metals (magnesium, titanium, aluminum chips) | Class D dry powder (graphite, NaCl-based) | Water reacts violently and explodes |
| **Class K** | Cooking oils and fats (kitchens) | Wet chemical (saponification) | Water causes boil-over |

[^fire-classes]

> [!tip] Quick fact
> - **PASS extinguisher method:** **P**ull the pin, **A**im at the base of the fire, **S**queeze the lever, **S**weep side to side. *(Krar Sec. 1)*
> - **Oxygen and oil:** Never allow oil, grease, or oily rags to contact oxygen cylinder valves, regulators, or fittings. Pure oxygen under high pressure causes hydrocarbons to ignite spontaneously and violently. *(Krar Sec. 1; Hajra Choudhury Vol. 1, Ch. 17)*
> - **Cylinder storage:** Chain all compressed-gas cylinders upright, keep protective valve caps screwed on when not in use, and store oxygen and fuel-gas cylinders separated by at least $6\text{ m}$ ($20\text{ ft}$) or a $1.5\text{ m}$ high fire-resistant barrier. *(Krar Sec. 1)*

## 2. Layout and bench practice

Before a machinist saws a blank, files a step, or drills a bolt pattern, the dimensions from the engineering drawing ([[Engineering drawing & standards]]) must be transferred physically onto the raw metal surface. That marking process is called **layout** (or **marking out**). Accurate layout turns a flat steel plate or cast housing into a visible map of centers, cut lines, and reference datums so the operator can verify progress by eye before removing metal irreversibly. *(Krar Sec. 4; Chapman Pt. 1, Ch. 3)*

> [!tip] Quick fact
> - **Layout accuracy:** Standard bench layout with a scriber and steel rule achieves roughly $\pm 0.25\text{ mm}$ ($\pm 0.010\text{ in.}$); precision layout with a Vernier height gauge on a surface plate reaches $\pm 0.025\text{ mm}$ ($\pm 0.001\text{ in.}$). *(Krar Sec. 4)*
> - **Datum rule:** Always measure all layout lines from one or two machined **datum edges** matching the drawing's baseline datums, rather than chaining measurements from line to line, so tolerances do not stack. *(Krar Sec. 4)*

### 2.1 Datum references and layout tools

A **surface plate** is a thick, rigid slab of **granite** or close-grained **cast iron** lapped to extreme flatness; it is the primary horizontal datum plane for all layout and inspection work. Modern shops prefer **black granite** over cast iron because granite does not rust, is non-magnetic, has lower thermal expansion, and when nicked by a dropped tool it chips inward rather than raising a burr that spoils flatness. *(Krar Sec. 4; Chapman Pt. 1, Ch. 3)*

To make scribed lines stand out sharply against shiny steel or gray cast iron, the surface is first degreased and coated with a thin film of **layout dye** (commonly blue **Dykem** or **Prussian blue** on machined surfaces, or **chalk / whitewash** on rough castings and hot-rolled mill scale). Because layout lines are scratched straight through the dye into the base metal, every line must be drawn in **one crisp stroke**; going over a line twice creates a double groove that blurs the true edge. *(Krar Sec. 4)*

| Layout Tool | Physical Form | Primary Function | Key Operating Rule |
|---|---|---|---|
| **Scriber** | Hardened high-carbon steel or carbide needle ($15^\circ\text{–}20^\circ$ point) | Draws fine layout lines directly on metal | Tilt slightly away from the straightedge so the point rides tight against the edge |
| **Dividers** | Two sharp, hardened legs pivoted at top with spring bow and adjusting nut | Scribes circles/arcs, steps off equal chord distances, transfers lengths | Set legs on a steel rule by resting one point in the $10\text{ mm}$ (or $1\text{ in.}$) graduation, not the worn end |
| **Trammel (Beam compass)** | Rigid beam with two sliding scriber heads | Scribes large arcs and circles beyond divider capacity | Check beam rigidity before scribing |
| **Hermaphrodite (Odd-leg / Jenny) caliper** | One bent caliper leg and one straight scriber leg | Scribes lines parallel to an edge and locates centers of round bar stock | Hold the bent heel firmly against the machined datum edge |
| **Surface gauge (Scribing block)** | Heavy machined base with rocker arm, vertical spindle, and clamped scriber | Transfers heights from a surface plate and scribes horizontal lines around a workpiece | Use the V-groove in the base when sliding along cylindrical shafts or plate edges |
| **Combination square** | Graduated steel blade with sliding **square head** ($90^\circ / 45^\circ$), **center head**, and **protractor head** | Checks $90^\circ$ and $45^\circ$, locates center of round bars, measures/lays out angles | Center head bisects a circle along two chords; intersection gives true bar center |
| **Angle plate** | Precision $90^\circ$ L-shaped cast-iron or steel block with slots | Holds workpieces perpendicular to the surface plate during layout | Clamp the part securely so it cannot shift while scribing |
| **V-block** | Machined steel or cast-iron block with a precision $90^\circ$ V-groove and U-clamp | Supports cylindrical shafts parallel to the surface plate | Use matched pairs for long shafts |

*(Krar Sec. 4; Hajra Choudhury Vol. 1, Ch. 16; Chapman Pt. 1, Ch. 3)*

![[wt-01-layout-tools-and-punches.webp|480]]
*Datum-based bench layout on a granite surface plate (a) and point-angle comparison between a prick punch and a center punch (b). (Krar Sec. 4; Chapman Pt. 1, Ch. 3.)*

### 2.2 Prick punches vs. center punches

Scribed lines in layout dye can rub off during handling, and a twist drill placed on a flat steel face will wander before biting. Bench workers solve both problems with two distinct hardened tool-steel punches whose **included point angles** are frequently tested on the board exam. *(Krar Sec. 4; Hajra Choudhury Vol. 1, Ch. 16)*

> [!info] Prick punch vs. Center punch
> A **prick punch** has a slender, sharp included point angle of **$30^\circ$ to $60^\circ$** (commonly $30^\circ$ for fine divider centers and $60^\circ$ for witness marks). It is tapped lightly along scribed lines to make permanent witness dots and to seat the sharp leg of a divider without slipping.
>
> A **center punch** has a blunter, stronger included point angle of **$90^\circ$**. It enlarges a prick-punch mark at a hole intersection into a wide conical seat that guides the chisel edge of a twist drill (standard $118^\circ$ point) straight into the center.
>
> *(Krar Sec. 4; Chapman Pt. 1, Ch. 3)*

### 2.3 Basic shop measurement bridge

At the bench, non-precision checks use a **steel rule** (graduated to $0.5\text{ mm}$ or $1/64\text{ in.}$), spring **outside and inside calipers** (transfer tools that have no scale and must be read against a steel rule), **feeler (thickness) gauges** for narrow gaps, **radius/fillet gauges** for corner radii, and **screw pitch gauges** for identifying thread pitch ($P$ or TPI). Whenever a drawing calls for tolerances tighter than $\pm 0.25\text{ mm}$, the operator moves to precision instruments (Vernier calipers, micrometers, dial indicators, gauge blocks, and sine bars), which are developed in full in [[Measuring tools & metrology]]. *(Krar Sec. 3)*

> [!example] Worked Example 1: Laying out a bolt-circle hole pattern with dividers
> A steel flange drawing specifies **6 equally spaced bolt holes** on a **$120\text{ mm}$ pitch circle diameter (PCD)**, and a second flange specifies **8 equally spaced holes** on a **$150\text{ mm}$ PCD**. Determine the divider radius setting and the direct chord setting between adjacent holes for each flange. *(Adapted from Krar Sec. 4; Chapman Pt. 1, Ch. 3)*
>
> **Basis:** Exact planar circle geometry; chord length between $n$ equally spaced points on a circle of radius $R$ is $c = 2R\sin(\pi / n)$.
>
> **Case A (6 holes on $D = 120\text{ mm}$ PCD)**
>
> Radius setting for scribing the bolt circle:
> $R_1 = \dfrac{D_1}{2} = \dfrac{120\text{ mm}}{2} = 60.0\text{ mm}$
>
> Chord distance between adjacent hole centers:
> $c_1 = 2 R_1 \sin\!\left(\dfrac{180^\circ}{n_1}\right) = 2(60.0\text{ mm})\sin\!\left(\dfrac{180^\circ}{6}\right) = 120.0\text{ mm} \times \sin(30^\circ) = 120.0 \times 0.5000 = 60.0\text{ mm}$
>
> **Case B (8 holes on $D = 150\text{ mm}$ PCD)**
>
> Radius setting:
> $R_2 = \dfrac{D_2}{2} = \dfrac{150\text{ mm}}{2} = 75.0\text{ mm}$
>
> Chord distance between adjacent hole centers:
> $c_2 = 2 R_2 \sin\!\left(\dfrac{180^\circ}{n_2}\right) = 2(75.0\text{ mm})\sin\!\left(\dfrac{180^\circ}{8}\right) = 150.0\text{ mm} \times \sin(22.5^\circ) = 150.0 \times 0.38268 = 57.40\text{ mm}$
>
> > [!success] Answer
> > - **6-hole flange ($120\text{ mm}$ PCD):** Radius $= 60.0\text{ mm}$, divider chord $= 60.0\text{ mm}$ (equals the radius for any regular hexagon).
> > - **8-hole flange ($150\text{ mm}$ PCD):** Radius $= 75.0\text{ mm}$, divider chord $= 57.40\text{ mm}$.

In practice, the machinist prick-punches the first hole on the horizontal centerline, steps the dividers three times clockwise and three times counterclockwise around the circle, and checks closure at the opposite side rather than stepping all six times in one direction (which accumulates any tiny divider error). *(Krar Sec. 4)*

## 3. Holding, striking and driving tools

Hand cutting and assembly apply substantial force to a workpiece. If the part shifts by even a millimeter while filing, sawing, or tapping, the tool binds, snaps, or ruins the surface. Bench holding tools lock the workpiece rigidly to the bench, while striking and driving tools transfer controlled impulse or torque into fasteners and forming tools. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

> [!tip] Quick fact
> - **Bench vise specification:** A bench vise is sized by the **width of its jaws** (typically $100\text{ mm}$ to $150\text{ mm}$), not its maximum jaw opening or weight. *(Hajra Choudhury Vol. 1, Ch. 16)*
> - **Bench vise height:** Mount the vise so the top of the jaws sits at the operator's **elbow height** (with fist under chin and elbow bent) to give level, fatigue-free filing strokes. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*
> - **Adjustable wrench rule:** Always pull the handle **toward the movable jaw** so the outer tip load bears on the strong fixed jaw rather than bending the worm-gear slide. *(Krar Sec. 5)*

### 3.1 Holding devices: vises and clamps

A **bench vise** (engineer's parallel-jaw vise) bolts to the edge of a heavy workbench. It consists of a **fixed jaw** cast integral with the body, a **movable jaw** driven by an Acme or square-threaded lead screw and box nut, hardened serrated steel jaw plates, and often a swivel base. Because hardened serrated jaws chew up soft metals (aluminum, brass, copper) and finished machined surfaces, the machinist slips **soft jaws** (bent sheet copper, brass, lead, or aluminum caps) over the steel jaws before clamping finished parts. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

Other bench holding tools serve specialized shapes:
- **Pipe vise (hinged or chain type):** Uses V-shaped serrated jaws that grip cylindrical pipe at four points without crushing the wall during cutting or threading.
- **Hand vise and pin vise:** Small portable vises for gripping tiny pins, drills, or thin sheet strips during filing.
- **C-clamps and parallel (toolmaker's) clamps:** Hold plates together for drilling, layout, or gluing; parallel clamps keep two flat faces strictly parallel using two opposing screws.

Never hammer directly on the vise handle to tighten it (which bends the screw and cracks the cast-iron body), and never clamp a workpiece near the outer corner of the jaws, which twists the slideway. *(Krar Sec. 5)*

### 3.2 Hammers and mallets

A **hammer** delivers concentrated impact energy through a hardened forged high-carbon steel head fitted onto a shock-absorbing hickory or fiberglass handle. Hammers are specified by the **weight of the head** (typically $200\text{ g}$ to $1{,}000\text{ g}$, or $8\text{ oz}$ to $32\text{ oz}$) and the shape of the **peen** (the end opposite the flat striking face). *(Hajra Choudhury Vol. 1, Ch. 16; Chapman Pt. 1, Ch. 3)*

- **Ball-peen hammer (machinist's hammer):** The standard bench hammer. The flat face strikes chisels and punches; the hemispherical ball peen spreads rivet heads (**peening**) and shapes concave sheet metal.
- **Cross-peen hammer:** The wedge-shaped peen runs perpendicular to the handle; used in forging and bench work to spread metal lengthwise along the axis of the blow.
- **Straight-peen hammer:** The wedge peen runs parallel to the handle; spreads metal sideways (perpendicular to the handle).
- **Soft-faced hammers and mallets:** Heads of rawhide, hard rubber, nylon, brass, copper, or lead strike finished shafts, bearings, and machined housings without denting or work-hardening the metal surface.

Always grip a hammer near the end of the handle for maximum mechanical advantage and control, check that the wedge securing the head in the eye is tight, and never strike one hardened hammer face against another (hardened faces can shatter and throw steel splinters). *(Krar Sec. 5)*

### 3.3 Screwdrivers and pliers

A **screwdriver** transmits hand torque into a screw head through a hardened blade tip. The two primary mechanical failure modes are **cam-out** (the tip rides out of the recess under torque and chews up the screw) and **tip twist** from using an undersized blade.

- **Slotted (flat-blade) screwdriver:** The blade tip must match both the **width** and **thickness** of the screw slot; a tip ground to a sharp chisel point cams out immediately. Proper slotted tips have nearly parallel sides near the end.
- **Phillips (cross-point) screwdriver:** Self-centers in a cruciform recess, sized `#0` to `#4`, designed to cam out at excessive torque on assembly lines.
- **Pozidriv and Torx (star) drivers:** Four secondary ribs on Pozidriv resist cam-out, while the six-lobed vertical wall geometry of Torx transfers high torque with almost no cam-out.
- **Offset screwdriver:** Bent at $90^\circ$ at both ends to turn screws in tight clearances where a straight handle cannot fit.

**Pliers** grip, bend, and shear wire or small parts, but they are **never** substitutes for wrenches on nuts and bolts because serrated plier jaws round off hexagonal corners. Common shop types include **slip-joint (combination) pliers**, **long-nose (needle-nose) pliers** for confined spaces, **diagonal cutting pliers (side cutters)** for wire, **circlip (retaining-ring) pliers** (internal and external), and **locking pliers (Vise-Grip)** which lock onto a workpiece like a portable toggle clamp. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

### 3.4 Wrenches and torque-extension mechanics

A **wrench (spanner)** applies pure turning moment to nuts, bolts, pipes, or machine collars. Selecting the right wrench type depends on clearance, required torque, and how many faces of the hex head the jaws engage. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*

| Wrench Type | Contact Geometry | Primary Use & Advantage | Caution |
|---|---|---|---|
| **Open-end wrench** | Contacts 2 opposite flats; jaws offset $15^\circ$ to handle | Fast turning in side-access spaces; flipping the wrench lets it operate in a $30^\circ$ arc | Least grip; slips and rounds tight or rusted nuts |
| **Box-end wrench** | Surrounds all 6 corners (6-point or 12-point ring) | High-torque tightening; 12-point needs only a $30^\circ$ swing ($60^\circ$ for 6-point) | Requires overhead clearance to drop onto the fastener |
| **Combination wrench** | One open end, one box end of the same size | Break loose or final-torque with box end, spin quickly with open end | Keep pull perpendicular to bolt axis |
| **Socket wrench** | Interchangeable 6- or 12-point sockets on a ratcheting drive ($1/4\text{ in.}$, $3/8\text{ in.}$, $1/2\text{ in.}$) | Recessed bolts and fast repetitive assembly | Never use chrome hand sockets on pneumatic impact guns (use black impact sockets) |
| **Adjustable wrench (Crescent)** | One fixed jaw + one worm-gear movable jaw | Emergency or varied-size light work | Pull toward the **movable jaw**; never use for heavy torque |
| **Allen (Hex) key** | L-shaped hexagonal steel bar | Socket-head cap screws and set screws | Seat fully to the bottom of the socket before pulling |
| **Pipe wrench (Stillson)** | Floating serrated jaws that tighten as handle is pulled | Gripping round steel/GI pipe | Never use on hex nuts, hardened shafts, or finished surfaces |
| **Hook / Pin spanner** | Single hook or pin engaging a slot or hole | Slotted locknuts, bearing collars, and lathe spindle nuts | Match hook radius to nut diameter |
| **Torque wrench** | Beam, click-type, or digital strain-gauge handle | Applies calibrated tightening torque to critical bolted joints | Pull smoothly at the center of the grip; reset click-type to lowest setting after use |

![[wt-02-holding-and-driving-tools.webp|480]]
*Proper pulling direction on an adjustable wrench (a) and lever-arm geometry for a torque wrench fitted with a straight extension adapter (b). (Krar Sec. 5.)*

When tight machine clearances prevent a socket from dropping straight onto a bolt, a technician attaches a **crowfoot or straight extension adapter** of center-to-center length $E$ onto the torque wrench's square drive. Because the torque wrench measures the bending moment inside its own beam at its drive center (at lever arm $L$ from the grip center), adding an in-line extension $E$ increases the true lever arm to the fastener to $L + E$. For a hand force $F$ applied perpendicular to the handle at the grip center:

$$T_{\text{set}} = F L, \qquad T_{\text{actual}} = F(L + E)$$

Eliminating $F$ gives the governing **torque-extension conversion formulas**:

$$T_{\text{actual}} = T_{\text{set}}\,\frac{L + E}{L}, \qquad T_{\text{set}} = T_{\text{actual}}\,\frac{L}{L + E}$$

where $T_{\text{actual}}$ is the torque delivered to the fastener ($\text{N}\cdot\text{m}$ or $\text{ft}\cdot\text{lbf}$), $T_{\text{set}}$ is the dial or beam reading on the wrench, $L$ is the effective wrench length from the square-drive center to the handle grip center, and $E$ is the in-line extension length from the square-drive center to the fastener center. If the extension is instead mounted at **$90^\circ$** to the wrench handle, the perpendicular distance from the hand force line of action to the fastener remains $L$, so $T_{\text{set}} = T_{\text{actual}}$ so the operator sets the target torque directly on the dial. *(Machinery's Handbook; Krar Sec. 5)*

> [!example] Worked Example 2: Torque wrench setting with an in-line extension adapter
> A cylinder-head stud requires a final tightening torque of $T_{\text{actual}} = 80\text{ N}\cdot\text{m}$. Because an intake manifold blocks overhead access, a mechanic fits a $50\text{ mm}$ straight crowfoot adapter in-line with a click-type torque wrench whose effective length (drive center to grip center) is $L = 300\text{ mm}$. Find (a) the required dial setting $T_{\text{set}}$ on the torque wrench, and (b) the hand force $F$ applied at the grip center. *(Krar Sec. 5)*
>
> **Basis:** In-line extension ($\phi = 0^\circ$); hand force applied perpendicular to the handle at the grip center; consistent units in $\text{m}$ and $\text{N}$.
>
> **Step 1: Required torque-wrench setting ($T_{\text{set}}$)**
>
> $$T_{\text{set}} = T_{\text{actual}}\,\frac{L}{L + E}$$
>
> $T_{\text{set}} = (80\text{ N}\cdot\text{m}) \times \dfrac{300\text{ mm}}{300\text{ mm} + 50\text{ mm}} = 80 \times \dfrac{300}{350} = 68.57\text{ N}\cdot\text{m}$
>
> **Step 2: Hand force at the grip center ($F$)**
>
> $F = \dfrac{T_{\text{set}}}{L} = \dfrac{68.5714\text{ N}\cdot\text{m}}{0.300\text{ m}} = 228.57\text{ N}$
>
> **Check:** $F(L + E) = 228.5714\text{ N} \times (0.300 + 0.050)\text{ m} = 80.00\text{ N}\cdot\text{m}$ (exact).
>
> > [!success] Answer
> > - **Required wrench dial setting:** $T_{\text{set}} = 68.6\text{ N}\cdot\text{m}$
> > - **Applied hand force:** $F = 228.6\text{ N}$

Dialing $80\text{ N}\cdot\text{m}$ directly onto the wrench with the $50\text{ mm}$ straight extension attached would actually apply $80 \times (350/300) = 93.3\text{ N}\cdot\text{m}$, over-torquing the stud by $16.7\ \%$ and risking thread stripping.

## 4. Hacksaws and hand sawing

When bar stock, tubing, or structural angle must be cut to rough length at the bench, the **hacksaw** is the primary parting tool. A hand hacksaw holds a thin, replaceable toothed steel strip in tension inside a C-shaped **frame** (either **solid** for one blade length or **adjustable** for $250\text{ mm}$ and $300\text{ mm}$ blades) using a handle and a wing-nut tensioner. The blade is always mounted with its **teeth pointing forward** (away from the handle), because hand hacksaws cut strictly on the **forward push stroke**; the operator relieves downward pressure on the return stroke so the tooth tips do not dull by dragging backward. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

> [!tip] Quick fact
> - **Hacksaw blade length:** Measured **center-to-center between the two mounting pin holes** (standard lengths: $250\text{ mm}$ / $10\text{ in.}$ and $300\text{ mm}$ / $12\text{ in.}$). *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*
> - **3-tooth rule:** At least **3 teeth** (some shop texts state 2 to 3 teeth) must be in contact with the workpiece wall at all times so teeth cannot straddle thin metal and strip off. *(Krar Sec. 5)*
> - **Hand sawing speed:** **40 to 50 strokes per minute** (up to 60 for soft metals); faster stroking overheats and softens the tooth tips. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*
> - **Never restart a new blade in an old kerf:** A worn blade cuts a narrower kerf than a fresh blade. Forcing a new blade into an old cut binds and snaps it; turn the piece over and start a fresh cut from the opposite side. *(Krar Sec. 5)*

### 4.1 Blade pitch (TPI), tooth set and materials

Blade coarseness is specified by **pitch** $p$ (distance from one tooth tip to the next, in $\text{mm}$) or **teeth per inch (TPI)**, where $\text{TPI} = 25.4 / p_{\text{mm}}$. Choosing the right pitch balances two competing needs: **chip clearance** (thick soft metals clog fine teeth) and **tooth support** (thin walls snap coarse teeth). *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*

| Pitch (TPI) | Tooth Pitch $p$ ($\text{mm}$) | Best Material & Cross-Section |
|---|---|---|
| **14 TPI** (coarse) | $1.8\text{ mm}$ | Thick soft metals: aluminum, brass, copper, mild steel $> 25\text{ mm}$ thick |
| **18 TPI** (medium) | $1.4\text{ mm}$ | General shop work: solid mild steel, tool steel, cast iron ($6\text{ mm}$ to $25\text{ mm}$) |
| **24 TPI** (medium-fine) | $1.0\text{ mm}$ | Heavy-wall tubing, pipe, angle iron, sheet metal ($3\text{ mm}$ to $6\text{ mm}$) |
| **32 TPI** (fine) | $0.8\text{ mm}$ | Thin-wall tubing, conduit, thin sheet metal ($< 3\text{ mm}$) |

*(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

> [!info] Kerf and Tooth Set
> The **kerf** is the narrow slot cut into the workpiece by a saw blade. **Tooth set** is the slight sideways bending of saw teeth to the left and right so that the kerf is wider than the thickness of the blade back, so the blade body does not rub or bind as the cut deepens.
>
> Three standard set patterns are used on hacksaw blades:
> - **Alternate set** (14–18 TPI): consecutive teeth bend left, right, left, right; used for soft metals.
> - **Raker set** (14–24 TPI): one tooth left, one right, one straight (**raker tooth**) that clears chips from the center; standard for steel and cast iron.
> - **Wavy (undulated) set** (24–32 TPI): groups of fine teeth bend smoothly in alternating waves; used on thin sheet metal and tubing where individual teeth are too small to bend singly.
>
> *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

![[wt-03-hacksaw-blade-geometry-and-set.webp|480]]
*Hacksaw 3-tooth rule comparing coarse vs. fine blade engagement on thin-wall stock (a) and top views of alternate, raker, and wavy tooth-set patterns (b). (Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16.)*

Blade construction falls into three categories:
1. **All-hard HSS blades:** Hardened through the entire width; rigid and cut straightest in hard alloy steels, but brittle if twisted.
2. **Flexible-back blades:** Only the teeth are hardened while the back remains springy; resists snapping when cutting in awkward positions or by beginners.
3. **Bi-metal blades:** A narrow strip of **high-speed steel (HSS)** tooth edge is electron-beam welded to a tough, flexible spring-steel back, which gives both long tooth life and shatter resistance. *(Krar Sec. 5)*

### 4.2 Power hacksaw cutting time

A **power hacksaw** is a reciprocating machine saw used to cut light, medium, and heavy bar sections automatically *(Llovido Sec. V, p. 99)*. Because a crank-driven power hacksaw lifts the blade on the return stroke, it makes **one cutting stroke per crank revolution**. If the saw runs at $N$ strokes per minute ($\text{rev/min}$) with an average downward feed $f$ per stroke ($\text{in./stroke}$ or $\text{mm/stroke}$), the linear cutting rate is $N f$, and the time to sever a cut of length (or depth) $L$ is:

$$t = \frac{L}{\text{Cutting rate}} = \frac{L}{N \times f}$$

where $t$ is cutting time ($\text{min}$), $L$ is the distance the blade feeds through the workpiece ($\text{in.}$ or $\text{mm}$), $N$ is the stroke rate ($\text{strokes/min}$ or $\text{rev/min}$), and $f$ is the average feed per stroke ($\text{in./stroke}$ or $\text{mm/stroke}$). *(AERC Day 25, p. 5; Llovido Sec. V, p. 99)*

> [!example] Worked Example 3: Hacksaw pitch selection and power-hacksaw cutting time
> **(a)** Select the appropriate hand hacksaw blade pitch (TPI) to cut a thin-walled steel tube with wall thickness $t = 2.5\text{ mm}$ using the 3-tooth rule.
> **(b)** How long will it take to saw a rectangular piece of aluminum plate $8\text{ in.}$ wide and $1.5\text{ in.}$ thick if the length of the cut is $8\text{ in.}$, the power hacksaw makes $120\text{ rev/min}$, and the average feed per stroke is $0.0060\text{ in.}$? *(AERC Day 25, p. 6, Problem 2)*
>
> **Basis:** (a) Minimum 3 teeth simultaneously in contact with the wall thickness; (b) 1 cutting stroke per crank revolution, feed applied across the stated $8\text{ in.}$ length of cut.
>
> **Part (a): Minimum TPI for $2.5\text{ mm}$ tube wall**
>
> Convert wall thickness to inches:
> $t = \dfrac{2.5\text{ mm}}{25.4\text{ mm/in.}} = 0.09843\text{ in.}$
>
> Minimum teeth per inch for 3 teeth on the wall:
> $\text{TPI}_{\min} = \dfrac{3}{t} = \dfrac{3}{0.09843\text{ in.}} = 30.48\text{ TPI}$
>
> The next standard blade pitch above $30.48\text{ TPI}$ is **$32\text{ TPI}$** (wavy set).
>
> **Part (b): Power-hacksaw cutting time**
>
> Cutting rate:
> $v_f = N \times f = (120\text{ strokes/min})(0.0060\text{ in./stroke}) = 0.7200\text{ in./min}$
>
> Cutting time:
> $t = \dfrac{L}{N \times f} = \dfrac{8\text{ in.}}{0.7200\text{ in./min}} = 11.11\text{ min}$
>
> > [!success] Answer
> > - **(a)** Use a **$32\text{ TPI}$** wavy-set blade.
> > - **(b)** Power-hacksaw cutting time $= \mathbf{11.11\text{ min}}$ (matches AERC Day 25 choice B).

## 5. Files, cold chisels and hand scrapers

Once a blank is sawed close to its layout lines, bench shaping removes the remaining $0.5\text{ mm}$ to $2\text{ mm}$ of excess stock to bring faces flat, edges square, and radii smooth. **Files**, **cold chisels**, and **hand scrapers** are the three hand-powered metal-removal tools that accomplish this: chisels shear off thick layers under hammer impact, files abrade fine chips across flat or curved faces, and scrapers shave micrometer-scale high spots off bearing surfaces and machine ways. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

> [!tip] Quick fact
> - **File length measurement:** Measured from the **heel to the point (tip)**; the **tang is excluded**. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*
> - **Tang heat treatment:** The file blade is hardened high-carbon steel ($\approx 60\text{–}65\text{ HRC}$), while the **tang is left soft (unhardened)** so it does not snap when driven into a wooden handle. Never use a file without a handle. *(Krar Sec. 5)*
> - **Safe edge:** One edge of a **hand file** (or pillar file) has no teeth cut on it so the machinist can file up against an adjacent finished shoulder without scratching it. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*
> - **File pinning:** Soft metal particles (especially aluminum or brass) wedged between file teeth scratch the workpiece; remove them with a **file card** (wire brush) and rub **chalk** on the file face to prevent clogging. *(Krar Sec. 5)*

### 5.1 File nomenclature, cut types, grades and shapes

A **hand file** is a bar of hardened high-carbon tool steel ($1.0\ \%$ to $1.25\ \%\text{ C}$) with rows of sharp, chisel-cut teeth across its faces. Like a hacksaw, a file cuts only on the **forward stroke**; dragging it backward under pressure breaks off the fine tooth crests. Four properties fully specify any file: **length**, **cut pattern**, **grade of coarseness**, and **cross-sectional shape**. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

**1. Cut pattern (tooth arrangement):**
- **Single-cut:** One series of parallel teeth cut at $65^\circ$ to $85^\circ$ across the face. Produces a smooth surface finish; preferred for soft metals (aluminum, brass, copper) and for **draw-filing** or lathe filing.
- **Double-cut:** Two intersecting series of teeth: the deeper **overcut** ($\approx 70^\circ$) crossed by the shallower **upcut** ($\approx 51^\circ$). Breaks chips into short diamond-shaped crumbs for faster metal removal on steel and cast iron.
- **Rasp-cut:** Individual, disconnected triangular teeth punched up by a pointed tool; used on wood, leather, lead, and soft plastics.
- **Curved-tooth (Vixen):** Deep, curved, milled teeth that shear wide curls without clogging; used on auto-body lead, aluminum, and soft alloys.

**2. Grade of coarseness** (from coarsest to finest: **Rough, Coarse, Bastard, Second-Cut, Smooth, Dead-Smooth**). Coarseness is **proportional to file length**: a $300\text{ mm}$ bastard file has noticeably coarser teeth than a $150\text{ mm}$ bastard file. In standard machine-shop bench work, **bastard** handles rough stock removal, **second-cut** handles intermediate sizing, and **smooth** produces the final finish. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*

**3. Common cross-sectional shapes:**

| File Shape | Cross-Section & Taper | Primary Bench Application |
|---|---|---|
| **Flat file** | Rectangular; tapers slightly in width and thickness toward the point; double-cut faces, single-cut edges | General-purpose flat stock removal |
| **Hand file** | Rectangular; parallel in width, tapers slightly in thickness; has **one safe edge** | Filing flat surfaces up to a $90^\circ$ internal shoulder |
| **Mill file** | Thin rectangular; single-cut; tapers in width | Sharpening saws, lathe filing, draw-filing for smooth finish |
| **Pillar file** | Narrow, thick rectangular; parallel width; two safe edges | Narrow slots and keyways |
| **Square file** | Square section; tapers toward tip; double-cut on all 4 faces | Keyways, splines, square holes, internal corners |
| **Round (Rat-tail) file** | Circular section; tapers toward tip | Enlarging round holes and filing concave fillets |
| **Half-round file** | One flat face, one convex face | Concave curves and flat surfaces with one tool |
| **Three-square (Triangular) file** | Equilateral triangle ($60^\circ$ corners); tapers toward tip | Internal angles less than $90^\circ$, V-grooves, cleaning damaged screw threads |
| **Knife file** | Wedge-shaped blade cross-section | Acute corners and narrow slots below $60^\circ$ |
| **Warding file** | Thin flat file tapering sharply in width | Locksmithing and narrow slots |

*(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

**4. Filing techniques:**
- **Cross-filing (straight filing):** Push the file diagonally across the work at roughly $30^\circ$ to $45^\circ$, alternating the angle so the file marks cross each other and reveal high spots immediately.
- **Draw-filing:** Grip a single-cut mill file with both hands at right angles to the workpiece edge and pull/push it sideways along the length of the work. This produces a fine, straight-grained finish with minimal rounding of the edges.

![[wt-04-file-nomenclature-and-chisel-angles.webp|480]]
*Anatomy of a hand file with single-cut and double-cut tooth patterns (a), and cold-chisel wedge geometry showing $\alpha + \beta + \gamma = 90^\circ$ (b). (Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16.)*

### 5.2 Cold chisels and cutting angles

A **cold chisel** is a forged octagonal bar of medium-to-high-carbon tool steel ($0.75\ \%$ to $0.90\ \%\text{ C}$) with a hardened, tempered wedge edge at one end and a chamfered, unhardened striking head at the other. It shears cold metal (chipping off rivet heads, cutting sheet, cleaning casting flash, cutting keyways) when driven by a ball-peen hammer. *(Hajra Choudhury Vol. 1, Ch. 16; Chapman Pt. 1, Ch. 3)*

Four standard cold-chisel shapes cover bench chipping:
- **Flat chisel:** Broad, slightly convex cutting edge (slight crown prevents corners from digging in); general chipping and cutting off bolt or rivet heads.
- **Cape (cross-cut) chisel:** Narrow cutting edge slightly wider than the shank behind it (for clearance); cuts narrow grooves, keyways, and slots.
- **Diamond-point chisel:** Square-section tip ground diagonally to a diamond point; squares up sharp internal corners and cuts V-grooves.
- **Round-nose (half-round) chisel:** Curved cutting edge; cuts semicircular oil grooves in bearings and corrects an off-center drill start.

> [!info] Cold chisel angles
> When a cold chisel cuts a flat workpiece surface, three angles measured at the cutting edge sum to a right angle:
>
> $$\alpha + \beta + \gamma = 90^\circ$$
>
> where $\alpha$ is the **rake angle** (between the top wedge face and the vertical normal), $\beta$ is the **point (wedge) angle** ground onto the chisel tip, and $\gamma$ is the **clearance angle** (between the bottom wedge face and the workpiece surface, typically $5^\circ$ to $10^\circ$). The **angle of inclination** $\theta$ of the chisel axis from the workpiece is $\theta = \gamma + \beta / 2$.
>
> If $\gamma$ is too small, the chisel slips across the surface without biting; if $\gamma$ is too large, the edge digs downward into the metal and stalls.
>
> *(Hajra Choudhury Vol. 1, Ch. 16; Chapman Pt. 1, Ch. 3)*

| Workpiece Material | Point (Wedge) Angle $\beta$ | Typical Inclination $\theta$ |
|---|---|---|
| **Aluminum / Lead / Soft metals** | $30^\circ\text{–}40^\circ$ | $22^\circ\text{–}28^\circ$ |
| **Copper / Brass** | $45^\circ\text{–}50^\circ$ | $30^\circ\text{–}32^\circ$ |
| **Mild steel** | $55^\circ\text{–}60^\circ$ | $34^\circ\text{–}38^\circ$ |
| **Cast iron** | $60^\circ\text{–}65^\circ$ | $37^\circ\text{–}40^\circ$ |
| **High-carbon / Alloy steel** | $65^\circ\text{–}70^\circ$ | $40^\circ\text{–}42^\circ$ |

*(Hajra Choudhury Vol. 1, Ch. 16)*

> [!warning] Mushroomed chisel head hazard
> Repeated hammer blows flatten and flare the unhardened striking head of a cold chisel or punch into a ragged **mushroomed head**. Never strike a mushroomed chisel: a glancing blow can shear off a hardened steel fragment at high speed. Grind the head back to a smooth chamfered crown on a bench grinder before use. *(Krar Sec. 1; Krar Sec. 5)*

### 5.3 Hand scrapers

When two mating flat surfaces (such as a lathe saddle and bedway, or a surface plate) or a plain babbitt journal bearing must mate with oil-retaining precision tighter than a file or mill can achieve, a machinist uses a **hand scraper**. The reference surface is coated thinly with **Prussian blue** (bearing blue) and rubbed lightly against the workpiece; blue transfer spots mark the microscopic high points, which the operator shaves off in $0.005\text{ mm}$ to $0.015\text{ mm}$ curls until uniform contact spots cover the face. Three common forms are the **flat scraper** (flat surfaces and machine ways), the **half-round scraper** (concave cylindrical bearing shells), and the **three-cornered (triangular) scraper** (deburring sharp hole edges and scraping small curved bores). *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

## 6. Hand threading and hole finishing

Fasteners and locating dowels require internal threads, external threads, and smooth, exact-diameter holes. At the bench, internal threads are cut with **taps**, external threads with **dies**, and precision holes finished with **hand reamers**. Every one of these tools has hard, brittle cutting edges that snap cleanly inside the hole if forced sideways or starved of cutting fluid. *(Krar Sec. 5; Chapman Pt. 1, Ch. 3)*

> [!tip] Quick fact
> - **Tap break-chip routine:** Turn the tap wrench **clockwise half to three-quarters of a turn** to cut, then **back off (counterclockwise) a quarter turn** to break the chip and prevent jamming. *(Krar Sec. 5)*
> - **Hand reamer rule:** **Never turn a reamer backward (counterclockwise)**, even while withdrawing it from the hole; reversing wedges chips behind the cutting lands and chips the sharp edges. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*
> - **Thread engagement standard:** Standard shop tap drill sizes target **75 % thread height**, which provides virtually full bolt tensile strength while requiring far less tapping torque than a 100 % thread. *(Machinery's Handbook; Krar Sec. 5)*

### 6.1 Hand taps, tap wrenches and dies

A **hand tap** is a hardened high-speed steel (HSS) or carbon-steel threaded cylinder with longitudinal **flutes** (usually 3 or 4) that form the cutting edges and carry chips out of the hole, topped by a **square shank** gripped by a **T-handle** or **straight-bar tap wrench**. Standard hand taps are sold in a **three-piece set** of identical pitch and major diameter, differing only in the length of the **lead chamfer** at the tip:

1. **Taper (starting) tap:** First **7 to 10 threads** are chamfered down to the tap-drill diameter. Distributes the cutting load gently over many teeth and aligns easily at the start of a hole; cuts full threads completely through a **through-hole**.
2. **Plug (second) tap:** First **3 to 5 threads** are chamfered. The general-purpose tap used after a taper tap or on its own in open through-holes.
3. **Bottoming (finishing) tap:** Only **1 to 2 threads** are chamfered. Cannot start a thread on its own; used last to carry full-depth threads right down to the bottom of a **blind hole** after the taper and plug taps have cut the upper threads. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

![[wt-05-hand-taps-and-thread-profile.webp|480]]
*Comparison of taper, plug, and bottoming hand taps by chamfer length (a) and the ISO/Unified $60^\circ$ internal thread profile showing major diameter $D$, pitch $P$, and tap-drill diameter (b). (Krar Sec. 5; Machinery's Handbook.)*

External threads on round rods or studs are cut with a **threading die** held in a **die stock**:
- **Round split (adjustable) die:** Has a radial slit and adjusting screw so the machinist can open the die slightly for a roughing pass and close it to final pitch diameter for a finishing pass.
- **Solid (hex) rethreading die:** Non-adjustable; used primarily to clean or chase bruised threads.
- **Two-piece adjustable die:** Paired half-dies mounted in a collet guide for heavy threads.

Always chamfer the end of the rod at $45^\circ$ before starting a die, keep the die square to the rod axis, use cutting oil on steel (cast iron and brass are tapped and threaded dry), and reverse a quarter turn periodically to break chips. *(Krar Sec. 5)*

### 6.2 Tap drill size (TDS) calculations

Before tapping an internal thread of nominal major diameter $D$ and pitch $P$ (or $n = 1/P$ threads per inch in the Unified system), the machinist must drill a pilot hole called the **tap drill size (TDS)**. If the hole is drilled too small, tapping torque rises sharply and snaps the tap; if too large, thread crests are shallow and the bolt strips under load.

For standard $60^\circ$ **ISO metric** and **Unified (UNC/UNF)** threads, the sharp-V theoretical thread height is $H = \frac{\sqrt{3}}{2} P \approx 0.8660\,P$. A full 100 % basic thread depth equals $\frac{3}{4} H = 0.6495\,P$ on each side, so the double thread depth is $2(0.6495\,P) = 1.2990\,P$. For a desired **percent thread engagement** $\%T$ (standard $= 75\ \%$):

$$\text{TDS} = D - \frac{\%T}{100}\,(1.2990\,P) = D - 0.01299\,(\%T)\,P \qquad (\text{metric, in mm})$$

$$\text{TDS} = D - \frac{\%T \times 1.2990}{100\,n} = D - \frac{0.01299\,(\%T)}{n} \qquad (\text{Unified inch, in in.})$$

At $\%T = 75\ \%$, the factor $0.01299 \times 75 = 0.9743$, which is close enough to $1.0$ that metric shops routinely use the quick formula $\text{TDS} \approx D - P$ (giving roughly $77\ \%$ thread engagement).[^metric-tds] *(Machinery's Handbook; Krar Sec. 5)*

> [!example] Worked Example 4: Tap drill size calculations (Metric and Unified Inch)
> Calculate the tap drill size for **(a)** an `M12 × 1.75` ISO metric thread using both the shop rule ($D - P$) and the exact $75\ \%$ thread formula, and **(b)** a `1/2-13 UNC` Unified coarse thread at $75\ \%$ thread engagement, identifying the nearest standard fractional drill size and its actual percent thread. *(Krar Sec. 5; Machinery's Handbook)*
>
> **Basis:** Standard $60^\circ$ ISO and Unified thread form; $100\ \%$ double thread depth $= 1.2990\,P$.
>
> **Part (a): `M12 × 1.75` metric thread ($D = 12.0\text{ mm}$, $P = 1.75\text{ mm}$)**
>
> Shop rule ($D - P$):
> $\text{TDS}_{\text{rule}} = 12.0\text{ mm} - 1.75\text{ mm} = 10.25\text{ mm}$
>
> Exact $75\ \%$ thread formula:
> $\text{TDS}_{75} = D - 0.01299\,(75)\,P = 12.0 - 0.97428(1.75) = 12.0 - 1.7050 = 10.295\text{ mm}$
>
> ISO 2306 standard metric tap drill for `M12 × 1.75` is **$10.2\text{ mm}$** (which gives $\%T = \frac{12.0 - 10.2}{1.2990 \times 1.75} \times 100 = 79.2\ \%$ thread engagement).
>
> **Part (b): `1/2-13 UNC` Unified thread ($D = 0.500\text{ in.}$, $n = 13\text{ TPI}$)**
>
> Exact $75\ \%$ thread formula:
> $\text{TDS}_{75} = D - \dfrac{0.75 \times 1.2990}{n} = 0.500\text{ in.} - \dfrac{0.97428}{13} = 0.500 - 0.07494 = 0.4251\text{ in.}$
>
> Nearest standard fractional drill size: **$27/64\text{ in.} = 0.4219\text{ in.}$**
>
> Actual percent thread with a $27/64\text{ in.}$ drill:
> $\%T = \dfrac{D - \text{TDS}}{1.2990 / n} \times 100 = \dfrac{0.500 - 0.421875}{0.099926} \times 100 = 78.2\ \%$
>
> > [!success] Answer
> > - **(a) `M12 × 1.75`:** $10.25\text{ mm}$ (shop rule), $10.30\text{ mm}$ (exact $75\ \%$), standard drill $= \mathbf{10.2\text{ mm}}$.
> > - **(b) `1/2-13 UNC`:** $0.4251\text{ in.}$ (exact $75\ \%$), standard fractional drill $= \mathbf{27/64\text{ in.}}$ ($78.2\ \%$ thread).

### 6.3 Hand reamers and screw extractors

A twist drill cuts slightly oversize and leaves a rough, slightly out-of-round bore. When a dowel pin or press-fit bushing requires an exact, smooth hole, the hole is first drilled **$0.1\text{ mm}$ to $0.4\text{ mm}$ ($0.005\text{ in.}$ to $0.015\text{ in.}$) undersize** and finished with a **hand reamer**. Hand reamers carry a long tapered starting lead, a square drive tang for a tap wrench, and either **straight flutes** (general work) or **left-hand spiral flutes** (which bridge keyways and oil grooves without chattering and prevent the reamer from pulling itself into the hole). **Expansion** and **adjustable hand reamers** allow slight diameter adjustments to compensate for wear or cut non-standard sizes. *(Krar Sec. 5; Hajra Choudhury Vol. 1, Ch. 16)*

When a bolt head shears off flush with a casting, a **screw extractor (EZ-Out)** removes the broken stud: the machinist center-punches the stud, drills a pilot hole down its axis, taps a **left-hand spirally fluted tapered extractor** into the hole, and turns it **counterclockwise** with a tap wrench so the left-hand flutes bite deeper and back the right-hand stud out. *(Krar Sec. 5)*

## 7. Sheet metal work, metal joining and basic shop crafts

Mechanical workshop practice extends beyond bench filing and tapping into forming thin sheet enclosures, joining plates by heat, and basic casting, forging, and piping tasks. Board questions draw heavily from oxy-acetylene welding, sheet-metal gauges, weld defects, and hand-forging terminology. *(Hajra Choudhury Vol. 1, Ch. 14–17; Llovido Sec. W, pp. 100–103)*

### 7.1 Sheet metal materials, gauges, operations and bend allowance

Thin flat stock (typically under $3\text{ mm}$ thick; thicker flat stock is called **plate**) is supplied in **galvanized iron (GI)** (mild steel hot-dip zinc-coated for rust resistance), **black iron (hot-rolled mild steel)**, **tinplate** (steel coated with pure tin), **aluminum**, **copper**, and **stainless steel**. Sheet thickness is specified by **gauge number**: **larger gauge numbers mean thinner sheets**. Two incompatible gauge systems appear in shop tables:
- **US Standard Gauge (MSG / Manufacturers' Standard Gauge):** Used for **ferrous sheets** (mild steel, galvanized iron, stainless steel). Example: 16 ga mild steel $\approx 1.52\text{ mm}$ ($0.0598\text{ in.}$); 16 ga galvanized steel $\approx 1.61\text{ mm}$ ($0.0635\text{ in.}$); 20 ga mild steel $\approx 0.91\text{ mm}$.
- **Brown & Sharpe (B&S) / American Wire Gauge (AWG):** Used for **non-ferrous sheets and wire** (aluminum, copper, brass). *(Machinery's Handbook; Hajra Choudhury Vol. 1, Ch. 15)*

> [!tip] Quick fact
> - **Aviation tin snips color code:** **Red** handles cut **left** curves (and straight), **Green** handles cut **right** curves (and straight), and **Yellow** handles cut **straight** and wide gentle curves. *(Krar Sec. 5)*
> - **Sheet-metal machines:** **Squaring shears** make straight cuts; **box-and-pan (finger) brakes** fold sharp straight bends and box sides; **slip-roll formers** roll flat sheet into cylinders and cones; **stakes** (hatchet, blowhorn, beakhorn) act as miniature anvils for hand forming. *(Hajra Choudhury Vol. 1, Ch. 15)*

Sheet edges are stiffened by **hemming** (folding the edge $180^\circ$ flat onto itself) or **wiring** (curling the edge around a reinforcing steel wire). Sheet panels are locked together without welding by mechanical **seams**: **grooved seam** (flat lock seam on ducts), **Pittsburgh lock seam** (standard HVAC rectangular ductwork corner), and **double seam** (attaching bottoms to cylindrical cans). Permanent mechanical fastening uses **solid rivets** or blind **pop rivets**. *(Hajra Choudhury Vol. 1, Ch. 15)*

When flat sheet of thickness $t$ is bent through a bend angle $\theta$ (in degrees) to an inside bend radius $R$, the outer surface stretches in tension while the inner surface compresses. Because sheet metal resists compression slightly better than tension, the unstressed **neutral axis** shifts inward from mid-thickness ($0.5\,t$) to a distance $K\,t$ from the inside surface, where the **K-factor** typically lies between $K = 0.33$ (sharp bends, $R < t$) and $K = 0.45$ (generous bends, $R > 2t$). The arc length of the neutral axis through the bend is the **bend allowance ($BA$)** required on the flat layout (connecting directly to the sheet-metal developments introduced in [[Engineering drawing & standards]]):

$$BA = \frac{\pi}{180}\,\theta\,(R + K\,t)$$

For a $90^\circ$ bend between two flanges of outside lengths $A$ and $B$, the outside **setback** is $SB = R + t$, so the total flat-pattern length is $L_{\text{flat}} = (A - SB) + (B - SB) + BA$. *(Machinery's Handbook)*

### 7.2 Metal joining foundations: soldering, brazing, oxy-acetylene and SMAW

Permanent metal joints divide into **liquid-state fusion welding** (base metals melt and coalesce) and **brazing/soldering** (base metals stay solid while a lower-melting filler metal flows into the narrow joint clearance by **capillary action**).

> [!info] Soldering vs. Brazing
> **Soldering** (soft soldering) joins metals using a non-ferrous filler alloy (traditionally tin-lead or lead-free tin-silver-copper) that melts **below $450\ ^\circ\text{C}$** (AWS A3.0; PSME Code 2008 cites $425\ ^\circ\text{C}$).[^brazing-temp]
>
> **Brazing** (hard soldering) joins metals using a non-ferrous filler alloy (copper-zinc brass, silver alloy, or copper-phosphorus) that melts **above $450\ ^\circ\text{C}$** ($425\ ^\circ\text{C}$ in PSME Code) but below the melting point of the base metals. Both require a chemical **flux** (rosin or zinc chloride for soldering; borax paste for brazing) to dissolve surface oxides and promote wetting.
>
> *(Llovido Sec. W, pp. 100–101; Hajra Choudhury Vol. 1, Ch. 17)*

**Oxy-acetylene welding and cutting** burns pure **oxygen ($\text{O}_2$)** and **acetylene ($\text{C}_2\text{H}_2$)** at a torch tip to produce the hottest common gas flame ($\approx 3{,}200\ ^\circ\text{C}$). Board exam safety and equipment rules are strictly tested:
- **Acetylene pressure limit:** Pure acetylene becomes unstable and can decompose explosively at gauge pressures above **$15\text{ psig}$ ($103\text{ kPa}$)**. Inside cylinders, acetylene is dissolved in **acetone** absorbed in a porous monolithic filler so it can be stored safely up to $\approx 250\text{ psig}$ ($1.7\text{ MPa}$).
- **Hose color and thread convention:** Oxygen hoses are **green** (or black in ISO) with **right-hand threads**; acetylene hoses are **red** with **left-hand threads and notched hex coupling nuts** to prevent accidental cross-connection between the two gases. *(Hajra Choudhury Vol. 1, Ch. 17; Krar Sec. 1)*

Adjusting the oxygen-to-acetylene ratio produces three distinct flames:
1. **Neutral flame ($1:1$ $\text{O}_2:\text{C}_2\text{H}_2$, $\approx 3{,}150\text{–}3{,}200\ ^\circ\text{C}$):** Two zones (bright rounded inner cone + pale outer envelope). Neither adds carbon nor oxidizes the weld pool; used for mild steel, stainless steel, cast iron, copper, and aluminum.
2. **Carburizing / Reducing flame (excess $\text{C}_2\text{H}_2$, $\approx 3{,}000\ ^\circ\text{C}$):** Three zones, with a luminous whitish **acetylene feather** surrounding the inner cone. Adds carbon to steel; used for hard-facing (Stellite), high-carbon steels, and some non-ferrous alloys.
3. **Oxidizing flame (excess $\text{O}_2$, $\approx 3{,}300\text{–}3{,}500\ ^\circ\text{C}$):** Short, sharply pointed pale-blue inner cone with a hissing sound. Burns and embrittles steel, but is used on **brass and bronze** (forming a thin zinc-oxide skin that suppresses zinc fuming). *(Hajra Choudhury Vol. 1, Ch. 17)*

![[wt-06-oxyacetylene-flames-and-sheet-bend.webp|480]]
*Three oxy-acetylene flame regimes and temperatures (a) and sheet-metal $90^\circ$ bend cross-section showing neutral-axis shift $Kt$ (b). (Hajra Choudhury Vol. 1, Ch. 17; Machinery's Handbook.)*

In **oxy-fuel cutting** of carbon steel, the preheat flames raise the steel spot to its **kindling (ignition) temperature ($\approx 815\text{–}870\ ^\circ\text{C}$)**, well below steel's melting point ($\approx 1{,}500\ ^\circ\text{C}$). Pressing the cutting-oxygen lever shoots a high-velocity jet of pure $\text{O}_2$ that rapidly oxidizes the iron into molten iron oxide ($\text{Fe}_3\text{O}_4$) slag and blows it out of the kerf. Standard oxy-fuel cutting **cannot cleanly cut cast iron, stainless steel, or aluminum** because their oxides melt at temperatures higher than the base metal (or high chromium and carbon block oxidation). *(Hajra Choudhury Vol. 1, Ch. 17)*

For gas welding seam calculations, total combined gas volume consumed over a seam of length $L$ is:

$$V_{\text{total}} = (V_o + V_a)\,L, \qquad t_{\text{weld}} = \frac{L}{\text{Welding rate}}$$

where $V_o$ and $V_a$ are the oxygen and acetylene consumption rates per unit seam length ($\text{ft}^3/\text{ft}$ or $\text{L/m}$). *(AERC Day 25, p. 5)*

**Shielded Metal Arc Welding (SMAW / stick welding)** strikes an electric arc ($\approx 5{,}500\ ^\circ\text{C}$) between a flux-coated consumable metal electrode and the workpiece. The flux melts to form a protective **shielding gas** and a **slag blanket** over the cooling weld bead.
- **Polarity:** **DCEP (Direct Current Electrode Positive, reverse polarity)** puts roughly $2/3$ of the heat at the electrode/arc for deeper penetration (standard for `E6010` and `E7018`); **DCEN (Direct Current Electrode Negative, straight polarity)** concentrates heat on thin sheet for shallow penetration.
- **AWS electrode classification (`E XX Y Z`):** `E` = electrode; first two (or three) digits `XX` = minimum tensile strength in **ksi** (e.g., `E7018` $\rightarrow 70\text{ ksi} = 70{,}000\text{ psi}$); third digit `Y` = welding position (`1` = all positions, `2` = flat and horizontal fillet only); fourth digit `Z` = flux coating and current type (`0` = high-cellulose sodium DCEP, `8` = low-hydrogen iron powder AC/DCEP).
- **Welding positions:** Groove welds are **1G** (flat), **2G** (horizontal), **3G** (vertical), **4G** (overhead); fillet welds are **1F–4F**.
- **Common weld defects (PSME Code 2008, Ch. 14):** **Lack of penetration** (fast travel, low current, or oversize electrode), **weld cracks** (brittle HAZ under residual stress), **pinholes** (escaping gas channels), **porosity** (trapped gas bubbles from damp electrodes or dirty metal), **slag inclusion** (trapped flux between passes), and **undercut** (grooves melted along weld toes by excessive current). *(Llovido Sec. W, p. 102)*

> [!example] Worked Example 5: Oxy-acetylene gas consumption and sheet-metal bend allowance
> **(a)** Using the oxy-acetylene welding method to weld a $3\text{ ft}$ long seam in a $3/8\text{ in.}$ thick plate at a consumption rate of $9\text{ ft}^3/\text{ft}$ of weld for oxygen and $7\text{ ft}^3/\text{ft}$ for acetylene, what is the total combined gas consumption in $\text{ft}^3$? *(AERC Day 25, p. 6, Problem 3)*
> **(b)** A $16\text{-gauge}$ mild steel sheet ($t = 1.52\text{ mm}$) is bent to a $90^\circ$ L-bracket with an inside bend radius $R = 3.0\text{ mm}$ and neutral-axis factor $K = 0.40$. Find the bend allowance $BA$ and the required flat blank length for two $50.0\text{ mm}$ outside flange legs. *(Machinery's Handbook)*
>
> **Basis:** (a) Steady gas flow along the $3\text{ ft}$ seam; (b) neutral-axis arc length $BA = \frac{\pi}{180}\theta(R + Kt)$ and $90^\circ$ outside setback $SB = R + t$.
>
> **Part (a): Total oxy-acetylene gas consumption**
>
> $$V_{\text{total}} = (V_o + V_a)\,L$$
>
> $V_{\text{total}} = (9\text{ ft}^3/\text{ft} + 7\text{ ft}^3/\text{ft}) \times 3\text{ ft} = 16\text{ ft}^3/\text{ft} \times 3\text{ ft} = 48\text{ ft}^3$
>
> **Part (b): Sheet-metal bend allowance and flat blank length**
>
> Bend allowance:
> $BA = \dfrac{\pi}{180}\,(90^\circ)\,[3.0\text{ mm} + (0.40)(1.52\text{ mm})] = \dfrac{\pi}{2}(3.0 + 0.608)\text{ mm} = 1.5708 \times 3.608 = 5.67\text{ mm}$
>
> Outside setback for a $90^\circ$ bend:
> $SB = R + t = 3.0\text{ mm} + 1.52\text{ mm} = 4.52\text{ mm}$
>
> Flat blank length:
> $L_{\text{flat}} = (50.0 - 4.52) + (50.0 - 4.52) + 5.667 = 45.48 + 45.48 + 5.667 = 96.63\text{ mm}$
>
> > [!success] Answer
> > - **(a)** Total combined gas consumption $= \mathbf{48\text{ ft}^3}$ (matches AERC Day 25 choice B).
> > - **(b)** Bend allowance $BA = \mathbf{5.67\text{ mm}}$; flat blank length $= \mathbf{96.63\text{ mm}}$.

### 7.3 Patternmaking, bench foundry, hand forging and piping basics

Four foundational shop crafts complete the workshop curriculum:

**1. Woodworking and foundry patternmaking:** A **pattern** is a wood, plastic, or metal replica of the desired casting used to pack the mold cavity in sand. Pattern types include **solid (single-piece)**, **split (two-piece)**, and **match-plate** patterns; internal cavities are formed by sand **cores** made in **core boxes**. Because molten metal contracts on cooling and patterns must withdraw cleanly without tearing sand walls, patterns are built oversized with five **pattern allowances**:
- **Shrinkage (contraction) allowance:** Compensates for solid metal contraction after solidification (measured with a **shrink rule**; e.g., $\approx 10\text{ mm/m}$ for gray cast iron, $\approx 20\text{ mm/m}$ for steel).
- **Draft (taper) allowance:** Slight taper ($1^\circ$ to $3^\circ$) on vertical faces so the pattern lifts cleanly out of the sand mold.
- **Machining (finish) allowance:** Extra stock ($2\text{ mm}$ to $6\text{ mm}$) left on faces that will be machined later.
- **Shake (rapping) allowance:** Slight **negative** allowance (reduction) to offset cavity enlargement when the pattern is rapped loose.
- **Distortion (camber) allowance:** Intentional counter-bend built into U- or V-shaped castings that warp while cooling. *(Hajra Choudhury Vol. 1, Ch. 5)*

**2. Bench foundry practice:** Green sand (silica sand + clay binder + water) is rammed around the pattern inside a two-part **flask** (upper half = **cope**, lower half = **drag**; middle section in three-part flasks = **cheek**). Molten metal enters through the **gating system** (pouring basin $\rightarrow$ vertical **sprue** $\rightarrow$ horizontal **runner** $\rightarrow$ **ingate**) while a **riser** feeds liquid metal to prevent shrinkage cavities. Cleaning fins and gates off the cooled casting is called **fettling**. *(Hajra Choudhury Vol. 1, Ch. 5)*

**3. Blacksmithing / Hand forging:** Hot steel is shaped on an **anvil** (hardened steel **face**, tapered **horn / bick** for bending rings, **step**, square **hardy hole** for bottom tools, and round **pritchel hole** for punching) using **tongs**, **fullers** (necking down), and **swages** (sizing rounds). Core hand-forging operations are **upsetting** (increasing cross-section while shortening length; also called hot heading), **drawing out** (reducing cross-section while lengthening the bar; note the trap flagged in [[Engineering drawing & standards]], Appendix B, where "drawing" means plastic forming rather than drafting), **bending**, **punching**, **drifting** (enlarging a punched hole with a tapered drift), and **forge welding**. *(Hajra Choudhury Vol. 1, Ch. 10; Llovido Sec. W, p. 101)*

**4. Piping and plumbing practice:** Steel pipe is specified by **Nominal Pipe Size (NPS)** and wall-thickness **Schedule** (e.g., Schedule 40 standard, Schedule 80 extra-strong; for NPS $\le 12$, the outside diameter is fixed and heavier schedules reduce the inside diameter). Pipes are parted with a wheel **pipe cutter**, deburred inside with a **pipe reamer**, and threaded with tapered **NPT (National Pipe Taper, $1:16$ taper, $60^\circ$ thread)** dies. Joints use **couplings**, **elbows**, **tees**, **reducers**, and **unions** (a three-piece fitting that allows disconnecting a pipe run without rotating the pipes), sealed with **PTFE (Teflon) tape** wrapped **clockwise** (in the direction of tightening) or pipe dope. *(Hajra Choudhury Vol. 1, Ch. 16)*

## 8. Self-checks

> [!question]- 1. Why is a granite surface plate preferred over a cast-iron surface plate for bench layout, and what happens to each when a heavy tool is dropped on it?
> > [!success]- Answer
> > Black granite does not rust, is non-magnetic, has lower thermal expansion, and when struck by a dropped tool it chips **inward**, so the surrounding datum plane stays flat. Cast iron raises a **burr** around a dent that spoils flatness until scraped down.

> [!question]- 2. A technician uses a $300\text{ mm}$ torque wrench with a $50\text{ mm}$ crowfoot adapter mounted at $90^\circ$ to the wrench handle (perpendicular rather than in-line) to tighten a bolt to $80\text{ N}\cdot\text{m}$. What dial setting $T_{\text{set}}$ should be used?
> > [!success]- Answer
> > $T_{\text{set}} = 80\text{ N}\cdot\text{m}$ (no correction). When the adapter sits at $90^\circ$ to the handle, the perpendicular lever arm from the hand force at the grip center to the fastener center remains $L = 300\text{ mm}$, so $T_{\text{actual}} = F L = T_{\text{set}}$.

> [!question]- 3. A hacksaw blade has 18 TPI and is used to cut $1.5\text{ mm}$ thick sheet steel. Check the 3-tooth rule and explain what physically happens.
> > [!success]- Answer
> > $1.5\text{ mm} = 0.0591\text{ in.}$, so teeth in contact $= 18 \times 0.0591 = 1.06 < 3$. Fewer than 3 teeth span the wall, so the thin sheet slips into the gullet between teeth, snags, and strips the teeth off the blade. Use a $32\text{ TPI}$ wavy-set blade (or angle the cut across the flat sheet).

> [!question]- 4. A power hacksaw makes $90\text{ strokes/min}$ with an average feed of $0.15\text{ mm/stroke}$ to sever a $150\text{ mm}$ cut. How long does the cut take?
> > [!success]- Answer
> > Cutting rate $= 90 \times 0.15 = 13.5\text{ mm/min}$; $t = 150 / 13.5 = \mathbf{11.11\text{ min}}$.

> [!question]- 5. A cold chisel ground to a $60^\circ$ point angle ($\beta = 60^\circ$) is held at an inclination angle of $\theta = 35^\circ$ from a mild steel surface. Compute its clearance angle $\gamma$ and rake angle $\alpha$.
> > [!success]- Answer
> > Clearance angle $\gamma = \theta - \beta / 2 = 35^\circ - 30^\circ = \mathbf{5^\circ}$. Rake angle $\alpha = 90^\circ - (\beta + \gamma) = 90^\circ - 65^\circ = \mathbf{25^\circ}$. Check: $25^\circ + 60^\circ + 5^\circ = 90^\circ$.

> [!question]- 6. Find the shop-rule tap drill size and the exact $75\ \%$ thread tap drill size for an `M10 × 1.5` metric thread.
> > [!success]- Answer
> > Shop rule: $\text{TDS} = D - P = 10.0 - 1.5 = \mathbf{8.50\text{ mm}}$. Exact $75\ \%$ formula: $\text{TDS} = 10.0 - 0.01299(75)(1.5) = 10.0 - 1.461 = \mathbf{8.54\text{ mm}}$ (standard ISO tap drill is $8.5\text{ mm}$).

> [!question]- 7. Why can an oxy-acetylene cutting torch slice cleanly through $50\text{ mm}$ carbon steel plate while struggling on stainless steel or cast iron?
> > [!success]- Answer
> > Oxy-fuel cutting is a rapid **oxidation** process rather than simple melting: preheat brings carbon steel to its kindling temperature ($\approx 815\text{–}870\ ^\circ\text{C}$), and the $\text{O}_2$ jet burns iron into iron oxide whose melting point is lower than the steel, so it blows away as slag. In stainless steel (chromium oxide) and cast iron (high graphite and silicon), refractory oxides melt at higher temperatures than the base metal and shield it from further oxidation.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Power Hacksaw Cutting Time
- **Spot it:** Keywords `power hacksaw`, `strokes/min` or `rev/min`, `feed per stroke`, `length of cut`, `how long`.
- **3-Minute Steps:**
  1. Confirm consistent length units for $L$ and $f$ (both $\text{in.}$ or both $\text{mm}$).
  2. Remember **1 cutting stroke per revolution** for a crank power hacksaw.
  3. Compute $t = L / (N \times f)$ in minutes.
- **Traps & conventions:** Do not multiply by 2 for the return stroke; $N$ in $\text{rev/min}$ already counts one complete cut-and-return cycle. Check whether the problem states the length of cut explicitly (in AERC Day 25, $L = 8\text{ in.}$ width rather than the $1.5\text{ in.}$ thickness).
- **Sanity check:** Typical cutting rate is $0.3\text{ to }1.0\text{ in./min}$, so typical cuts take a few minutes up to $\approx 20\text{ min}$.

### Pattern 2: Tap Drill Size (Metric & Unified)
- **Spot it:** Keywords `tap drill size`, `M12 × 1.75`, `1/2-13 UNC`, `75% thread`, `minor diameter`.
- **3-Minute Steps:**
  1. For metric (`M D × P`), compute $\text{TDS} = D - P$ first; if a specific $\%T$ is given, use $\text{TDS} = D - 0.01299\,(\%T)\,P$.
  2. For Unified inch (`D - n UNC/UNF`), convert fractional $D$ to decimal inches and compute $\text{TDS} = D - \frac{0.01299\,(\%T)}{n}$ (default $\%T = 75 \Rightarrow D - 0.9743/n$).
  3. Match to the closest standard drill diameter if choices are fractional or metric sizes.
- **Traps & conventions:** Confusing pitch $P$ ($\text{mm/thread}$) with $n$ ($\text{threads/in.}$). Remember $P = 1/n$ in inches.
- **Sanity check:** Tap drill diameter is always **smaller** than major diameter $D$ by roughly one pitch ($0.85\,P$ to $1.05\,P$).

### Pattern 3: Torque Wrench Extension & Lever Mechanics
- **Spot it:** Keywords `torque wrench`, `crowfoot`, `extension`, `adapter`, `dial setting`, `actual torque`.
- **3-Minute Steps:**
  1. Check extension angle: if $90^\circ$ to handle, $T_{\text{set}} = T_{\text{actual}}$ immediately.
  2. If straight in-line ($0^\circ$), identify wrench effective length $L$ and extension length $E$.
  3. Solve $T_{\text{set}} = T_{\text{actual}} \cdot \frac{L}{L+E}$ (dial reads **less** than actual torque).
- **Traps & conventions:** Inverting the ratio $(L+E)/L$ when solving for $T_{\text{set}}$ causes dangerous over-torquing.
- **Sanity check:** For a straight forward extension ($E > 0$), $T_{\text{set}} < T_{\text{actual}}$ always holds.

### Pattern 4: Oxy-Acetylene Gas Consumption & Sheet-Metal Bend Allowance
- **Spot it:** Keywords `oxyacetylene`, `cu. ft/ft of weld`, `combined gas consumption`, OR `bend allowance`, `K-factor`, `neutral axis`, `flat length`.
- **3-Minute Steps:**
  1. Gas consumption: add specific rates $(V_o + V_a)$ and multiply by seam length $L$.
  2. Bend allowance: convert $\theta$ to radians ($\frac{\pi}{180}\theta$) and multiply by neutral-axis radius $(R + Kt)$.
  3. For $90^\circ$ flat length, subtract $SB = R + t$ from each outside flange before adding $BA$.
- **Traps & conventions:** Forgetting to convert bend angle $\theta$ from degrees to radians, or using $R$ instead of $R + Kt$.
- **Sanity check:** For a $90^\circ$ bend, $BA \approx 1.57(R + Kt)$, and $L_{\text{flat}} < A + B$ (because bending stretches the metal around the corner).

## Appendix A. Formula Sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| **Bolt-circle chord (layout)** | $c = 2 R \sin\!\left(\dfrac{\pi}{n}\right) = D \sin\!\left(\dfrac{180^\circ}{n}\right)$ | $D = 2R$ pitch circle diameter ($\text{mm}$), $n$ holes |
| **Torque wrench (in-line extension)** | $T_{\text{actual}} = T_{\text{set}}\,\dfrac{L + E}{L}, \quad T_{\text{set}} = T_{\text{actual}}\,\dfrac{L}{L + E}$ | $T$ torque ($\text{N}\cdot\text{m}$), $L$ wrench length, $E$ extension ($\text{mm}$) |
| **Hacksaw 3-tooth rule** | $\text{TPI}_{\min} = \dfrac{3}{t_{\text{in.}}} = \dfrac{76.2}{t_{\text{mm}}}$ | $t$ workpiece wall thickness ($\text{in.}$ or $\text{mm}$) |
| **Power hacksaw cutting time** | $t = \dfrac{L}{N \times f}$ | $L$ length of cut, $N$ strokes/min, $f$ feed/stroke ($\text{min}$) |
| **Cold chisel angle relation** | $\alpha + \beta + \gamma = 90^\circ, \quad \theta = \gamma + \dfrac{\beta}{2}$ | $\alpha$ rake, $\beta$ point, $\gamma$ clearance, $\theta$ inclination ($^\circ$) |
| **Metric tap drill size (shop rule)** | $\text{TDS} \approx D - P$ | $D$ major dia., $P$ pitch ($\text{mm}$); $\approx 77\ \%$ thread |
| **Tap drill size (exact % thread)** | $\text{TDS} = D - 0.01299\,(\%T)\,P = D - \dfrac{0.01299\,(\%T)}{n}$ | $\%T$ thread engagement (std. $75$), $n$ TPI |
| **Sheet-metal bend allowance** | $BA = \dfrac{\pi}{180}\,\theta\,(R + K\,t)$ | $\theta$ bend angle ($^\circ$), $R$ inside radius, $t$ thickness, $K$ factor |
| **90° bend flat pattern length** | $L_{\text{flat}} = (A - R - t) + (B - R - t) + BA$ | $A, B$ outside flange lengths ($\text{mm}$ or $\text{in.}$) |
| **Oxy-acetylene gas consumption** | $V_{\text{total}} = (V_o + V_a)\,L$ | $V_o, V_a$ gas rate per unit length ($\text{ft}^3/\text{ft}$), $L$ seam length |

## Appendix B. Board Traps

1. **File length excludes the tang:** Nominal file length is measured from **heel to point (tip)** only. Including the tang is a common distractor.
2. **Hacksaw blade length:** Measured **center-to-center between pin holes** rather than overall tip-to-tip steel length.
3. **Prick punch vs. center punch angles:** Prick punch is **$30^\circ\text{–}60^\circ$** (layout witness marks and divider seats); center punch is **$90^\circ$** (guiding twist drills). Do not swap them.
4. **Bench vise sizing:** Sized by **jaw width** rather than maximum jaw opening or weight.
5. **Adjustable wrench pull direction:** Pull the handle **toward the movable jaw** so the tip load stays on the fixed jaw.
6. **File and hacksaw return stroke:** Both cut **only on the forward stroke**; dragging under pressure on the return stroke dulls the teeth rapidly.
7. **Hand reamer reversal:** **Never** rotate a hand reamer backward, even when pulling it out of a finished hole.
8. **Tap sequence in blind holes:** Always start with a **taper** (7–10 threads chamfered), follow with a **plug** (3–5 threads), and finish with a **bottoming** tap (1–2 threads). Never start a blind hole with a bottoming tap.
9. **Acetylene pressure and hose threads:** Never use acetylene above **$15\text{ psig}$ ($103\text{ kPa}$)**; acetylene hoses are **red** with **left-hand notched threads**, while oxygen hoses are **green** with **right-hand threads**.
10. **Oil on oxygen fittings:** Strictly forbidden; oil or grease in high-pressure pure oxygen causes spontaneous violent ignition.
11. **Sheet-metal gauge numbers:** Higher gauge number means **thinner** sheet (e.g., 20 ga is thinner than 16 ga), and US Standard Gauge applies to steel while B&S/AWG applies to non-ferrous metals.
12. **Brazing vs. soldering temperature cutoff:** AWS A3.0 uses **$450\ ^\circ\text{C}$ ($840\ ^\circ\text{F}$)**, while PSME Code 2008 / Llovido uses **$425\ ^\circ\text{C}$ ($800\ ^\circ\text{F}$)**; recognize both on board questions.
13. **Shake (rapping) pattern allowance:** The only foundry pattern allowance that is **negative** (reduces pattern size); all other allowances add stock.
14. **Nominal Pipe Size (NPS) and Schedule:** For NPS $\le 12$, increasing the schedule number (e.g., Sch 40 $\rightarrow$ Sch 80) increases wall thickness by **decreasing the inside diameter**, while the outside diameter stays constant so fittings still match.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Sections / Pages | Pack Sections |
|---|---|---|
| Krar, Gill & Smid, *Technology of Machine Tools* (8th ed.) | Sec. 1 (Safety), Sec. 3 (Measurement), Sec. 4 (Layout), Sec. 5 (Benchwork & Hand Tools) | Sections 1–6, Worked Examples 1–4 |
| Hajra Choudhury, *Elements of Workshop Technology*, Vol. 1 | Ch. 1 (Safety), Ch. 5 (Foundry/Patternmaking), Ch. 10 (Forging), Ch. 15 (Sheet Metal), Ch. 16 (Fitting/Benchwork), Ch. 17 (Welding) | Sections 1–7 |
| Chapman, *Workshop Technology*, Part 1 | Ch. 3 (Benchwork, Marking Out, Files, Chisels, Taps) | Sections 2, 3, 5, 6 |
| Llovido, *Machine Design Reviewer (Lecture)* | Sec. V (Machine Shop Practice, pp. 98–99), Sec. W / PSME Code 2008 Ch. 14 (Manufacturing Processes & Weld Defects, pp. 100–103) | Sections 4.2, 7.2, 7.3 |
| AERC Handouts, Day 25 | Machine Shop formulas and problems (pp. 5–6) | Section 4.2 (Worked Example 3b), Section 7.2 (Worked Example 5a) |
| *Machinery's Handbook* (31st ed.) | Tap drill formulas, sheet-metal gauges, bend allowance, torque adapters | Sections 3.4, 6.2, 7.1, Worked Examples 2, 4, 5b |

### Figure Specifications (`Images/`)

All six figures are generated as `.webp` files in `Images/`:

| Filename | Section | Content & Drawing Specification |
|---|---|---|
| `wt-01-layout-tools-and-punches.webp` | Section 2.1 | (a) Datum-based layout on a granite surface plate with angle plate, dyed workpiece, and surface gauge; (b) Prick punch ($30^\circ\text{–}60^\circ$) vs. center punch ($90^\circ$) point geometry |
| `wt-02-holding-and-driving-tools.webp` | Section 3.4 | (a) Adjustable wrench correct pull direction toward movable jaw; (b) Torque wrench with straight extension adapter ($L$, $E$, $F$, $T_{\text{actual}}$ vs. $T_{\text{set}}$) |
| `wt-03-hacksaw-blade-geometry-and-set.webp` | Section 4.1 | (a) Hacksaw 3-tooth rule comparing coarse vs. fine blade pitch on thin-wall stock; (b) Top views of alternate, raker, and wavy tooth-set patterns |
| `wt-04-file-nomenclature-and-chisel-angles.webp` | Section 5.1 | (a) Hand file anatomy (tang, heel, face, edge/safe edge, point, nominal length excluding tang) and single-cut vs. double-cut patterns; (b) Cold chisel angles ($\alpha + \beta + \gamma = 90^\circ$) |
| `wt-05-hand-taps-and-thread-profile.webp` | Section 6.1 | (a) Three-piece hand tap set (taper, plug, bottoming) showing chamfer lengths; (b) ISO/Unified $60^\circ$ internal thread profile with major diameter $D$, pitch $P$, and 75% tap-drill diameter |
| `wt-06-oxyacetylene-flames-and-sheet-bend.webp` | Section 7.2 | (a) Neutral, carburizing (with acetylene feather), and oxidizing oxy-acetylene flames with temperatures; (b) Sheet-metal $90^\circ$ bend cross-section showing neutral-axis offset $Kt$ and $BA$ |

[^fire-classes]: Philippine fire-safety regulations and PRC board exams follow the **US/NFPA classification** (Class A = ordinary combustibles, B = flammable liquids and gases, C = energized electrical, D = combustible metals, K = cooking oils). Note that European/ISO 3941 separates flammable liquids (Class B) from flammable gases (Class C) and treats electrical fires separately (not Class C); use the NFPA/Philippine table above for PRC board items.

[^metric-tds]: For coarse and fine ISO metric threads, the quick shop rule $\text{TDS} = D - P$ corresponds to $\frac{1}{1.2990} \times 100 = 76.98\ \%$ thread engagement, which matches standard ISO 2306 drill charts within $0.05\text{ to }0.10\text{ mm}$ across common sizes (M3 to M24).

[^brazing-temp]: Modern AWS A3.0 and ISO 857-2 define the boundary between soldering and brazing at **$450\ ^\circ\text{C}$ ($840\ ^\circ\text{F}$)**, whereas older US texts and PSME Code 2008 Ch. 14 *(Llovido Sec. W, p. 100)* cite **$425\ ^\circ\text{C}$ ($800\ ^\circ\text{F}$)**. Both values appear in Philippine ME board review questions; recognize $450\ ^\circ\text{C}$ as the current international standard and $425\ ^\circ\text{C}$ when a question cites PSME Code 2008.
