---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Forming, forging & other processes"
subtopic:
  - "Powder metallurgy & special"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - Mechanical surface enhancement (shot peening, abrasive blasting, barrel finishing)
  - Chemical and electrochemical cleaning (alkaline, ultrasonic, acid pickling)
  - Electroplating (Faraday's laws, current efficiency, thickness) and electroless plating
  - Anodizing of aluminum and conversion coatings (phosphating, chromating)
  - Hot-dip galvanizing, PVD vs. CVD, thermal spraying (flame, plasma, HVOF), and powder coating
  - Manufacturing automation (fixed, programmable, flexible), NC/CNC, and industrial robotics
  - Robot configurations, degrees of freedom, control resolution, accuracy, and repeatability
  - Automated material handling (AGVs, AS/RS), Group Technology, cellular manufacturing, FMS, CIM, and Industry 4.0
  - Statistical Process Control (X-bar, R, p, and c charts) and process capability (Cp, Cpk, 3.4 DPMO)
  - Lean Manufacturing (TPS, 7 wastes, Kanban, Little's Law, Kaizen, 5S, SMED, Poka-Yoke) and Six Sigma (DMAIC)
sources:
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 28, 33 to 39 (by chapter)"
  - "Kalpakjian & Schmid, Manufacturing Engineering and Technology, Ch. 33 to 36, 38, 39 (by chapter)"
  - "Montgomery, Introduction to Statistical Quality Control, Ch. 5 to 8 (by chapter)"
tags:
  - manufacturing
  - surface-engineering
  - electroplating
  - automation
  - robotics
  - group-technology
  - spc
  - process-capability
  - lean-manufacturing
  - six-sigma
needs:
  - "[[Production Systems and Process Selection]]"
  - "[[Probability & statistics]]"
---

# Surface engineering, automation, and quality systems

> [!abstract] Overview
> - **Section 1 (Surface engineering and treatments):** mechanical cleaning and compressive surface enhancement (shot peening, abrasive blasting, barrel tumbling), chemical cleaning (alkaline, ultrasonic, acid pickling), electroplating via Faraday's laws and autocatalytic electroless plating, anodizing, conversion coatings, hot-dip galvanizing, PVD vs. CVD vapor deposition, thermal spraying (flame, plasma, HVOF), and powder coating.
> - **Section 2 (Manufacturing automation and robotics):** fixed, programmable, and flexible automation; NC/CNC integration, industrial robot geometries, degrees of freedom, and positioning metrics; and automated material handling (AGVs, AS/RS), Group Technology (GT) part families, cellular manufacturing, and integrated factory systems (FMS, CIM, and Industry 4.0 digital twins).
> - **Section 3 (Statistical quality control and Lean operations):** variables ($\bar{X}$ and $R$) and attributes ($p$ and $c$) control charts, process capability ($C_p$, $C_{pk}$, and the Six Sigma $3.4\text{ DPMO}$ target), and Toyota Production System tools (seven wastes, Kanban sizing, Little's Law, Kaizen, 5S, SMED, Poka-Yoke) paired with the Six Sigma DMAIC loop.
> - **Worked examples:** five quantitative problems verified in Python covering Faraday's law electroplating mass and thickness, robot resolution and positioning error, $\bar{X}$ and $R$ control limits, $C_p$/$C_{pk}$ capability with shifted-mean scrap rate, and Kanban container count with Little's Law WIP reduction.

**Sources.** This pack synthesizes three standard references cited by chapter only: Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Ch. 28, 33–39); Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Ch. 33–36, 38–39); and Douglas C. Montgomery, *Introduction to Statistical Quality Control* (Ch. 5–8). Course sequencing and board alignment follow [[Manufacturing and Industrial Processes Overview]].

**How to read this pack.** Sections 1.1, 1.2, 1.4–1.7, 2.1, 2.3, 2.4, and 3.3 cover process classification, coating selection, factory integration, and lean terminology tested heavily in board multiple-choice items. Sections 1.3, 2.2, 3.1, and 3.2 carry the numerical models (Faraday electrolysis, robot positioning, control chart limits, capability indices, and Kanban sizing), condensed into 3-minute steps in the Solving Guide.

**Assumed background.** Production system classifications and basic $C_p/C_{pk}$ definitions from [[Production Systems and Process Selection]], CNC machining fundamentals from [[Machine Shop Theory Overview]], and corrosion mechanisms from [[Materials Science and Engineering Overview]].

> [!info] Notation used in this pack
> | Symbol | Meaning | Typical Units |
> |---|---|---|
> | $m,\ \delta$ | Deposited coating mass, coating thickness | $\text{g}$, $\mu\text{m}$ |
> | $I,\ J,\ t$ | Plating current, current density, plating time | $\text{A}$, $\text{A/dm}^2$, $\text{s}$ |
> | $M,\ n,\ F,\ \eta_c$ | Molar mass, ion valence, Faraday constant ($96{,}485$), cathode efficiency | $\text{g/mol}$, $-$, $\text{C/mol}$, $-$ |
> | $CR,\ B,\ \sigma_{\text{mech}}$ | Control resolution, encoder bit count, mechanical positioning scatter | $\text{mm}$, $\text{bits}$, $\text{mm}$ |
> | $\bar{X},\ R,\ \bar{\bar{X}},\ \bar{R}$ | Subgroup mean, subgroup range, grand average, average range | $\text{mm}$ |
> | $A_2, D_3, D_4, d_2$ | Shewhart control chart constants for subgroup size $n$ | dimensionless |
> | $p,\ c$ | Fraction nonconforming, defect count per inspection unit | dimensionless, $\text{defects/unit}$ |
> | $C_p,\ C_{pk},\ \text{DPMO}$ | Potential capability, centered capability, defects per million opportunities | dimensionless, $\text{ppm}$ |
> | $N_{\text{kan}},\ D,\ L,\ C,\ \alpha$ | Kanban containers, demand rate, replenishment lead time, tote size, safety factor | $\text{cards}$, $\text{units/day}$, $\text{days}$, $\text{units}$, $-$ |
>
> *(Groover, Ch. 28, 36; Montgomery, Ch. 6, 8)*

---

## 1. Surface engineering and treatments

Manufactured parts rarely go into service with an as-machined or as-cast surface. Surfaces carry the highest bending and torsional stresses, suffer all wear and friction, and face corrosive fluids and gases first *(Kalpakjian & Schmid, Ch. 34)*. Surface engineering modifies the outer micrometers to millimeters of a component to improve fatigue life, wear resistance, corrosion protection, electrical conductivity, or appearance while keeping the tough, low-cost bulk alloy unchanged *(Groover, Ch. 28)*.

### 1.1 Mechanical cleaning and surface enhancement

Mechanical surface processes use kinetic impact or loose-media abrasion to strip scale, burr edges, or introduce beneficial residual stresses *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*.

- **Shot peening:** Spherical cast-steel, cut-wire, glass-bead, or ceramic shot is accelerated at high velocity (by air blast or centrifugal wheel) against a metallic surface. Each impact creates a tiny plastic indentation surrounded by elastically strained bulk metal. Because the bulk resists lateral expansion of the stretched surface layer, the top $0.1\text{ to }0.5\ \text{mm}$ stays in **compressive residual stress** ($\sigma_{\text{res}} < 0$), typically peaking at $50\text{ to }60\%$ of the alloy's yield strength just below the surface *(Kalpakjian & Schmid, Ch. 34)*. In service, tensile bending or torsional stress ($\sigma_{\text{app}} > 0$) must first overcome this compressive bias before net surface tension develops, which delays fatigue crack initiation and raises fatigue strength on springs, gears, connecting rods, and welded fillets.

> [!info] Almen strip intensity and coverage
> **Almen intensity** measures the kinetic energy transferred by a shot-peening stream using a standardized spring-steel test strip (Type N for light, Type A for medium, Type C for heavy peening) clamped flat to a mounting block. After peening one side and releasing the bolts, the compressive layer bows the strip convex toward the peened face; the arc height (measured on an Almen gauge in $\text{mm}$ or $0.001\ \text{in}$) defines the peening intensity. **Coverage** is the percentage of the target area indented at least once ($100\%$ full coverage or $200\%$ double pass). *(Kalpakjian & Schmid, Ch. 34)*

![[d4b-8-shot-peening-stress.png|480]]
*Figure 1. (a) Shot peening plastic-stretch mechanism and (b) superposition of compressive residual stress with applied bending tension to lower net surface stress. Based on Kalpakjian & Schmid, Ch. 34.*

- **Abrasive blasting (sandblasting and grit blasting):** Angular abrasive particles (alumina $\text{Al}_2\text{O}_3$, silicon carbide $\text{SiC}$, chilled cast-iron grit, or silica sand) strike the work to remove rust, heat-treat scale, investment-casting shell residue, and machining burrs, leaving a matte, micro-roughened anchor profile for paint or thermal-spray adhesion *(Groover, Ch. 28)*. Because angular grit cuts and removes surface material rather than plastically dimpling it, abrasive blasting produces much shallower compressive stress than shot peening and can create stress-raising micro-notches if grit is too coarse.
- **Tumbling (barrel finishing) and vibratory finishing:** Batch parts are loaded into a rotating octagonal barrel or an oscillating tub with preformed ceramic/plastic media, water, and chemical compound *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 26, 34)*. Sliding friction between parts and media removes burrs, rounds sharp corners, strips light scale, and burnishes surfaces on fasteners, stampings, and small castings. Vibratory finishing runs faster than barrel tumbling and allows in-process inspection of parts without stopping the machine.

> [!tip] Quick fact
> **Shot peening** uses **spherical** media to induce compressive residual stress and boost **fatigue life** (for springs, gears, and shafts); **grit blasting** uses **angular** media to strip scale and roughen the surface for **coating adhesion**. *(Kalpakjian & Schmid, Ch. 34)*

### 1.2 Chemical and electrochemical cleaning

Coatings fail when oils, fingerprints, or metal oxides remain on the substrate, so chemical cleaning always precedes plating, anodizing, conversion coating, or painting *(Groover, Ch. 28)*.

| Cleaning Method | Active Chemistry / Mechanism | Target Contaminants | Key Shop Constraint |
|---|---|---|---|
| **Alkaline cleaning** | Hot ($\sim 60\text{--}95\ {}^\circ\text{C}$) $\text{NaOH}$, silicates, phosphates, and surfactants | Cutting oils, drawing compounds, greases (saponification and emulsification) | Can etch aluminum or zinc if pH is unbuffered |
| **Solvent / vapor degreasing** | Chlorinated or hydrocarbon vapors condense on cool metal, dissolving oil | Heavy shop oils, waxes, resinous residues | Strict VOC and fume-containment rules |
| **Ultrasonic cleaning** | High-frequency transducers ($20\text{--}40\ \text{kHz}$) cause micro-cavitation implosions in liquid | Polishing compounds and chips inside blind holes, threads, and passages | Requires aqueous detergent or solvent bath |
| **Acid pickling** | Aqueous $\text{HCl}$ or $\text{H}_2\text{SO}_4$ dissolves surface oxides and mill scale | Rust, weld scale, heat-treat oxide scale on steel | Causes **hydrogen embrittlement** in high-strength steels |

*(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*

> [!warning] Hydrogen embrittlement trap in pickling and plating
> When high-strength steels ($\text{UTS} > 1{,}000\ \text{MPa}$, such as spring steels and aircraft fasteners) undergo acid pickling or cathodic electroplating, nascent atomic hydrogen ($\text{H}$) diffuses into the steel lattice and causes delayed brittle fracture under sustained tensile stress. Parts must be **baked** promptly (typically $190\text{--}210\ {}^\circ\text{C}$ for $2\text{--}24\ \text{h}$) after plating to drive out dissolved hydrogen. *(Kalpakjian & Schmid, Ch. 34)*

### 1.3 Electroplating and electroless plating

**Electroplating** deposits a thin metallic film onto an electrically conductive workpiece immersed in an aqueous electrolyte containing ions of the plating metal *(Groover, Ch. 28)*. The **workpiece is connected as the cathode (negative terminal)**, and a bar of the plating metal (or an inert anode when metal ions are replenished via bath salts) is the anode (positive terminal). Under DC potential, metal cations migrate to the cathode and reduce to solid metal:

$$\text{M}^{n+} + n e^- \longrightarrow \text{M(s)}$$

**Faraday's Laws of Electrolysis** govern both the mass deposited and the average thickness *(Groover, Ch. 28)*:

1. The mass $m$ of metal deposited is directly proportional to the total electric charge $Q_{\text{elec}} = I t$ passed through the cell.
2. For a given charge, the deposited mass is proportional to the metal's equivalent weight $M/n$.

Combining both laws with cathode current efficiency $\eta_c$ (the fraction of current actually depositing metal rather than evolving $\text{H}_2$ gas) gives:

$$m = \frac{\eta_c\, I\, t\, M}{n\, F} = \eta_c\, Z\, I\, t$$

$$\delta = \frac{m}{\rho\, A} = \frac{\eta_c\, J\, t\, M}{\rho\, n\, F}$$

where $m$ is deposited mass ($\text{g}$), $\eta_c$ is cathode current efficiency ($0 < \eta_c \le 1$), $I$ is current ($\text{A}$), $t$ is time ($\text{s}$), $M$ is molar mass ($\text{g/mol}$), $n$ is ion valence (electrons transferred per ion), $F = 96{,}485\ \text{C/mol}$ is Faraday's constant, $Z = M/(nF)$ is the electrochemical equivalent ($\text{g/C}$), $\rho$ is coating density ($\text{g/cm}^3$), $A$ is plated surface area ($\text{cm}^2$), $J = I/A$ is current density (commonly reported in $\text{A/dm}^2$), and $\delta$ is average coating thickness ($\text{cm}$, converted to $\mu\text{m}$ via $1\ \text{cm} = 10^4\ \mu\text{m}$).

> [!tip] Quick fact
> Electroplating current concentrates on sharp corners and external edges ("dog-boning") and drops inside deep recesses. **Throwing power** describes a bath's ability to plate uniformly into recessed areas; **chromium baths** have poor throwing power and low cathode efficiency ($\eta_c \approx 12\text{--}20\%$), whereas **nickel** ($\sim 94\text{--}98\%$) and **acid copper** ($\sim 98\text{--}100\%$) plate at high efficiency. *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*

Common electroplated metals include **zinc** (sacrificial corrosion protection on steel hardware), **nickel** (corrosion barrier and bright undercoat), **chromium** (decorative thin flash $0.25\text{--}0.8\ \mu\text{m}$ over Ni, or **hard chrome** $25\text{--}250\ \mu\text{m}$ at $65\text{--}70\ \text{HRC}$ for hydraulic rods and dies), **copper** (printed circuit boards and strike coat), and **tin** (solderable food-can coating).

![[d4b-8-electroplating-anodizing.png|480]]
*Figure 2. Polarity and mechanism comparison across (a) electroplating, (b) anodizing of aluminum, (c) PVD, and (d) CVD. Based on Groover, Ch. 28, and Kalpakjian & Schmid, Ch. 34.*

**Electroless plating (autocatalytic plating)** reduces metal ions onto a catalyzed surface using a chemical reducing agent dissolved in the bath rather than an external DC power supply *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*. For electroless nickel, sodium hypophosphite ($\text{NaH}_2\text{PO}_2$) reduces $\text{Ni}^{2+}$ to deposit a $\text{Ni-P}$ alloy ($3\text{--}12\%\ \text{P}$). Because deposition depends only on bath contact and temperature rather than electric field lines, electroless plating gives **completely uniform coating thickness** inside deep blind holes, internal valve bores, and complex gear teeth, and can coat non-conductors (such as ABS plastics) after surface sensitization. Heat-treating electroless Ni-P at $400\ {}^\circ\text{C}$ precipitates $\text{Ni}_3\text{P}$, raising hardness from $\sim 50\ \text{HRC}$ as-plated to $\sim 65\ \text{HRC}$.

> [!example] Worked Example 1. Nickel Electroplating Mass and Thickness via Faraday's Law (Original Board-Style Problem)
> A cylindrical steel pin of diameter $D = 25\ \text{mm}$ and length $L = 80\ \text{mm}$ (with both flat ends masked so plating occurs only on the lateral cylindrical surface) is electroplated with nickel ($\text{Ni}$: molar mass $M = 58.69\ \text{g/mol}$, valence $n = 2$, density $\rho = 8.90\ \text{g/cm}^3$) in a Watts bath at steady current $I = 12.0\ \text{A}$ for $t = 35\ \text{min}$. The cathode current efficiency is $\eta_c = 94\%$.
>
> Determine: (a) the plated area $A$ in $\text{cm}^2$ and current density $J$ in $\text{A/dm}^2$, (b) the mass of nickel deposited in $\text{g}$, and (c) the average coating thickness $\delta$ in $\mu\text{m}$.
>
> **Basis.** Uniform cylindrical lateral area; Faraday's constant $F = 96{,}485\ \text{C/mol}$; Groover, Ch. 28.
>
> **Step 1. Plated Surface Area and Current Density**
> $$A = \pi D L = \pi (2.5\ \text{cm})(8.0\ \text{cm}) = 62.832\ \text{cm}^2 = 0.62832\ \text{dm}^2$$
> $$J = \frac{I}{A} = \frac{12.0\ \text{A}}{0.62832\ \text{dm}^2} = 19.10\ \text{A/dm}^2$$
>
> **Step 2. Deposited Nickel Mass via Faraday's Law**
> $$t = 35\ \text{min} \times \frac{60\ \text{s}}{1\ \text{min}} = 2{,}100\ \text{s}$$
> $$m = \frac{\eta_c\, I\, t\, M}{n\, F} = \frac{(0.94)(12.0\ \text{A})(2{,}100\ \text{s})(58.69\ \text{g/mol})}{(2)(96{,}485\ \text{C/mol})} = 7.2045\ \text{g}$$
>
> **Step 3. Average Coating Thickness**
> $$V = \frac{m}{\rho} = \frac{7.2045\ \text{g}}{8.90\ \text{g/cm}^3} = 0.80949\ \text{cm}^3$$
> $$\delta = \frac{V}{A} = \frac{0.80949\ \text{cm}^3}{62.832\ \text{cm}^2} = 0.012883\ \text{cm} \times \frac{10^4\ \mu\text{m}}{1\ \text{cm}} = 128.8\ \mu\text{m}$$
>
> > [!success] Answer
> > (a) $A = \mathbf{62.83\ \text{cm}^2}$, $J = \mathbf{19.10\ \text{A/dm}^2}$; (b) $m = \mathbf{7.20\ \text{g}}$; (c) $\delta = \mathbf{128.8\ \mu\text{m}}$ ($0.129\ \text{mm}$).

### 1.4 Anodizing and conversion coatings

Unlike electroplating, **anodizing** and **conversion coatings** do not deposit a foreign metal onto the surface; they chemically or electrochemically convert the substrate's own outer atoms into an adherent ceramic or inorganic salt film *(Groover, Ch. 28)*.

- **Anodizing (principally Aluminum):** As shown in Figure 2(b), the **aluminum workpiece is connected as the anode (+)** inside an acid electrolyte (usually sulfuric acid $\text{H}_2\text{SO}_4$, chromic acid, or oxalic acid). Oxygen liberated at the anode reacts with aluminum to grow a hard, porous, electrically insulating aluminum oxide ($\text{Al}_2\text{O}_3$) layer partly inward into the metal and partly outward *(Kalpakjian & Schmid, Ch. 34)*. Standard sulfuric anodizing (Type II, $5\text{--}25\ \mu\text{m}$) absorbs organic or metallic dyes into its hexagonal pores before hydrothermal sealing in boiling water or nickel acetate (which hydrates $\text{Al}_2\text{O}_3$ to plug the pores). **Hardcoat anodizing** (Type III, chilled bath $\sim 0\ {}^\circ\text{C}$, $25\text{--}100\ \mu\text{m}$) yields wear-resistant oxide surfaces near $60\text{--}65\ \text{HRC}$ equivalent for pneumatic cylinders and aerospace actuators.
- **Conversion coatings (non-electrolytic chemical immersion/spray):**
  - **Phosphating:** Steel or galvanized parts are immersed in dilute phosphoric acid containing zinc, iron, or manganese phosphate salts *(Groover, Ch. 28)*. Zinc/iron phosphate forms a thin micro-crystalline barrier that anchors automotive paints against under-film corrosion; **manganese phosphate** produces a thicker, oil-retaining matte layer for piston rings, gears, and camshafts during break-in.
  - **Chromating:** Immersion of aluminum, zinc, cadmium, or magnesium in chromic acid/chromate solution produces a self-healing protective film and paint primer. Environmental regulations (RoHS) have largely replaced toxic hexavalent chromium ($\text{Cr}^{6+}$) baths with trivalent chromium ($\text{Cr}^{3+}$) conversion coatings.
  - **Black oxide (bluing/blackening):** Immersion of steel in hot ($\sim 140\ {}^\circ\text{C}$) concentrated caustic oxidizing salts converts the surface into black magnetite ($\text{Fe}_3\text{O}_4$), adding zero dimensional buildup ($< 2\ \mu\text{m}$) for gages, fasteners, and firearms when sealed with oil.

### 1.5 Hot-dip galvanizing

**Hot-dipping** immerses a pickled and fluxed steel workpiece into a molten low-melting-point metal bath (zinc at $\sim 450\ {}^\circ\text{C}$ for **galvanizing**, aluminum at $\sim 660\ {}^\circ\text{C}$ for aluminizing, or tin at $\sim 250\ {}^\circ\text{C}$ for tinning) *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*. In hot-dip galvanizing, zinc diffuses into iron to build tough metallurgical $\text{Fe-Zn}$ intermetallic alloy layers capped by pure zinc ($50\text{--}150\ \mu\text{m}$ total). Because zinc sits below iron in electronegativity (anodic to steel in the galvanic series), a galvanized coating protects steel by both physical **barrier shielding** and **sacrificial cathodic protection**: even if scratched down to bare steel, the surrounding zinc corrodes preferentially instead of the iron substrate.

### 1.6 Vapor deposition: PVD vs. CVD

Thin ceramic and metallic wear coatings ($1\text{--}15\ \mu\text{m}$, such as $\text{TiN}$, $\text{TiCN}$, $\text{TiAlN}$, and $\text{Al}_2\text{O}_3$) for cutting tools, injection molds, and precision bearings are applied from the vapor phase via **PVD** or **CVD** *(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*.

| Feature | Physical Vapor Deposition (PVD) | Chemical Vapor Deposition (CVD) |
|---|---|---|
| **Deposition mechanism** | Physical vaporization (thermal/e-beam evaporation, magnetron sputtering, cathodic arc) in vacuum | Chemical reaction of volatile precursor gases (e.g., $\text{TiCl}_4 + \text{CH}_4/\text{N}_2 + \text{H}_2$) at heated surface |
| **Substrate temperature** | **$200\text{--}500\ {}^\circ\text{C}$** (low enough to coat tempered HSS without softening) | **$800\text{--}1{,}100\ {}^\circ\text{C}$** (limits substrate mostly to cemented carbides; PECVD lowers to $\sim 300\text{--}500\ {}^\circ\text{C}$) |
| **Transport geometry** | **Line-of-sight** (requires planetary part rotation; thin in deep holes) | **Non-line-of-sight / conformal** (gases coat complex bores and undercuts evenly) |
| **Typical coating thickness** | $1\text{--}5\ \mu\text{m}$ (retains sharp cutting edges, induces mild compressive stress) | $5\text{--}15\ \mu\text{m}$ (multilayer $\text{TiC}/\text{Al}_2\text{O}_3/\text{TiN}$, tensile thermal cracks possible) |
| **Signature board example** | Gold-colored $\text{TiN}$ or violet-gray $\text{TiAlN}$ on HSS end mills and drills | Thick $\text{Al}_2\text{O}_3$-capped carbide turning inserts for high-speed cast iron/steel |

*(Groover, Ch. 28; Kalpakjian & Schmid, Ch. 34)*

### 1.7 Thermal spraying and organic/powder coatings

- **Thermal spraying:** Melts or semi-melts feedstock wire or powder in a heat source and propels droplets at high speed onto a grit-blasted substrate, where they flatten into interlocking "splats" *(Kalpakjian & Schmid, Ch. 34)*. Because the bulk part stays below $\sim 150\text{--}200\ {}^\circ\text{C}$, thermal spraying avoids metallurgical dilution and distortion common to weld hardfacing. Four major variants differ by heat source and particle velocity:
  1. **Flame spraying:** Oxy-acetylene torch melts wire or powder ($v \approx 50\text{--}150\ \text{m/s}$); lowest capital cost, highest porosity ($10\text{--}15\%$), used for shaft reclamation.
  2. **Electric arc wire spraying:** Two consumable metal wires strike an arc and are atomized by compressed air; high deposition rate for zinc/aluminum corrosion coatings on bridges and tanks.
  3. **Plasma spraying:** Inert gas ($\text{Ar}/\text{H}_2$) ionized to $> 10{,}000\ \text{K}$ melts refractory ceramics (yttria-stabilized zirconia thermal barrier coatings on gas-turbine blades, $\text{Al}_2\text{O}_3$, $\text{Cr}_2\text{O}_3$).
  4. **HVOF (High-Velocity Oxy-Fuel):** Supersonic combustion jet ($> 1{,}000\ \text{m/s}$) accelerates tungsten carbide-cobalt ($\text{WC-Co}$) particles to build ultra-dense ($< 1\%$ porosity), compressive wear coatings that rival hard chrome plating on landing gear and pump plungers.
- **Organic coatings and powder coating:** Conventional liquid paints (brushing, dipping, air/airless spraying, electrostatic spray, and automotive **electrocoating/E-coat**) rely on solvents or water carriers that evaporate during drying or baking and emit Volatile Organic Compounds (VOCs) *(Groover, Ch. 28)*. **Powder coating** eliminates liquid solvents: dry polymer resin powder (epoxy, polyester, hybrid, or polyurethane, $20\text{--}80\ \mu\text{m}$ particles) is electrostatically charged ($40\text{--}100\ \text{kV}$) in a spray gun, attracted onto a grounded metal workpiece, and baked in a curing oven ($160\text{--}210\ {}^\circ\text{C}$) where particles melt, flow, and cross-link into a tough, chip-resistant film ($50\text{--}125\ \mu\text{m}$ in a single pass) with up to $95\text{--}98\%$ powder utilization when overspray is reclaimed.

---

## 2. Manufacturing automation and robotics

Automation replaces or assists human physical effort and decision-making using programmable machines, sensors, actuators, and computer control *(Groover, Ch. 38, 39)*. Selecting the right level of automation depends on annual production volume ($Q$) and product variety, which mirrors the factory layout trade-offs in [[Production Systems and Process Selection]].

### 2.1 Automation classes by volume and variety

Groover divides manufacturing automation into three distinct hardware-software architectures plotted in Figure 3(a) *(Groover, Ch. 1, 38)*:

| Automation Type | Production Volume & Variety | Hardware / Control Characteristics | Representative Systems |
|---|---|---|---|
| **Fixed (Hard) Automation** | Very high volume ($> 10{,}000\text{--}10^6/\text{yr}$), zero/low variety | Sequence fixed by mechanical cams, gears, transfer bars, dedicated fixtures; highest initial cost, lowest unit cost | Automotive engine transfer lines, automatic screw machines, bottling lines |
| **Programmable Automation** | Low-to-medium batch ($100\text{--}10{,}000/\text{yr}$), high/hard variety | Equipment controlled by coded instructions (G-code/PLC); **requires physical changeover downtime** between batches | Stand-alone CNC machining centers, industrial welding/painting robots |
| **Flexible (Soft) Automation** | Medium volume ($1{,}000\text{--}20{,}000/\text{yr}$), medium/soft variety | Computer-coordinated stations with automated tool/pallet changers; **virtually zero lost changeover time** between part styles | Flexible Manufacturing Systems (FMS), automated GT cells |

*(Groover, Ch. 1, 38)*

> [!tip] Quick fact
> The deciding distinction between **programmable** and **flexible** automation is **changeover time**: programmable automation stops production to reprogram and re-fixture each batch, whereas flexible automation switches part programs and tooling automatically on the fly for mixed-model part families. *(Groover, Ch. 38)*

![[d4b-8-automation-robots.png|480]]
*Figure 3. (a) Selection bands for fixed, programmable, and flexible automation by volume and variety, and (b) distinction between robot accuracy (systematic offset from target) and repeatability (cluster scatter). Based on Groover, Ch. 36 and Ch. 38.*

### 2.2 Numerical Control (NC/CNC) and industrial robotics

As covered in [[Machine Shop Theory Overview]], **Computer Numerical Control (CNC)** uses a dedicated microprocessor to read part programs (G-codes and M-codes), execute linear/circular interpolation, and drive closed-loop servo axes. At the factory level, **Direct/Distributed Numerical Control (DNC)** networks multiple CNC controllers to a central server that downloads programs, monitors spindle load, and logs cycle counters *(Groover, Ch. 37)*.

An **industrial robot** is a general-purpose programmable manipulator designed to move material, parts, tools, or specialized devices through variable programmed motions *(Groover, Ch. 36)*. Robot manipulators combine two fundamental joint types: **Prismatic (P)** joints (linear sliding translation) and **Revolute (R)** joints (rotary pivoting, such as twisting and revolving axes).

1. **Cartesian / Gantry (PPP):** Three orthogonal linear axes ($X, Y, Z$); rigid box-shaped work envelope; high accuracy for palletizing, pick-and-place, and CMM probing.
2. **Cylindrical (RPP):** Rotating base column plus vertical and radial linear slides; cylindrical envelope; compact footprint for machine tending.
3. **Polar / Spherical (RRP):** Rotating base, pivoting shoulder elevation, and telescoping radial boom; spherical shell envelope.
4. **Articulated / Jointed-Arm (RRR):** Waist, shoulder, and elbow revolute joints mimicking a human arm; highest reach-to-footprint ratio and obstacle-avoidance agility; standard for arc welding, spot welding, and spray painting.
5. **SCARA (RRP — Selective Compliance Assembly Robot Arm):** Two parallel vertical-axis rotary joints (shoulder + elbow) giving horizontal compliance, paired with a stiff vertical quill ($Z$-axis); engineered specifically for rapid vertical peg-in-hole electronics and light mechanical assembly *(Groover, Ch. 36; Kalpakjian & Schmid, Ch. 38)*.

> [!info] Degrees of freedom (DOF), accuracy, and repeatability
> - **Degrees of Freedom (DOF):** A full general-purpose robot has **6 DOF**: **3 arm-and-body joints** position the wrist center in 3D space ($X, Y, Z$), and **3 wrist joints** (roll, pitch, yaw) orient the end-effector.
> - **Control Resolution ($CR$):** The smallest incremental move the robot controller can command along a joint axis. For a linear axis of range $L_r$ fitted with a $B$-bit digital encoder: $CR_1 = L_r / (2^B - 1) \approx L_r / 2^B$ *(Groover, Ch. 36)*. Mechanical backlash and gear compliance add a statistical error with standard deviation $\sigma_{\text{mech}}$.
> - **Spatial Accuracy:** How close the end-effector gets to a newly commanded coordinate (never taught before): $\text{Accuracy} = \frac{1}{2} CR + 3\sigma_{\text{mech}}$ (often quoted in $\text{mm}$).
> - **Repeatability:** How tightly the end-effector returns to a previously **taught** point on repeated cycles: $\text{Repeatability} = \pm 3\sigma_{\text{mech}}$. Because teaching eliminates half the quantization offset and kinematic calibration error, **repeatability is always tighter (smaller) than accuracy** (Figure 3b). *(Groover, Ch. 36)*

> [!example] Worked Example 2. Robot Joint Resolution, Accuracy, and Repeatability (Groover Method)
> A linear prismatic axis of an assembly robot has a total travel range $L_r = 1{,}200\ \text{mm}$ driven by a servomotor with a $12\text{-bit}$ digital position encoder ($B = 12$). Mechanical lead-screw backlash and structural compliance introduce a random positioning scatter with standard deviation $\sigma_{\text{mech}} = 0.045\ \text{mm}$.
>
> Compute: (a) the number of addressable control increments, (b) the control resolution $CR_1$, (c) the spatial accuracy, and (d) the repeatability of the axis.
>
> **Basis.** Groover Ch. 36 definitions ($CR_1 = L_r / (2^B - 1)$, $\text{Accuracy} = \frac{1}{2}CR_1 + 3\sigma_{\text{mech}}$, $\text{Repeatability} = \pm 3\sigma_{\text{mech}}$).
>
> **Step 1. Control Increments and Control Resolution**
> $$N_{\text{inc}} = 2^{B} = 2^{12} = 4{,}096\ \text{points} \quad (2^B - 1 = 4{,}095\ \text{intervals})$$
> $$CR_1 = \frac{L_r}{2^B - 1} = \frac{1{,}200\ \text{mm}}{4{,}095} = 0.2930\ \text{mm}$$
> *(Using $L_r / 2^B = 1{,}200 / 4{,}096 = 0.2930\ \text{mm}$ gives the same result to four decimal places.)*
>
> **Step 2. Spatial Accuracy and Repeatability**
> $$\text{Accuracy} = \frac{1}{2} CR_1 + 3\sigma_{\text{mech}} = \frac{1}{2}(0.2930\ \text{mm}) + 3(0.045\ \text{mm}) = 0.1465 + 0.1350 = 0.2815\ \text{mm}$$
> $$\text{Repeatability} = \pm 3\sigma_{\text{mech}} = \pm 3(0.045\ \text{mm}) = \pm 0.1350\ \text{mm}$$
>
> > [!success] Answer
> > (a) $4{,}096$ addressable points ($4{,}095$ intervals); (b) $CR_1 = \mathbf{0.293\ \text{mm}}$; (c) $\text{Accuracy} = \mathbf{0.282\ \text{mm}}$ ($\pm 0.282\ \text{mm}$); (d) $\text{Repeatability} = \mathbf{\pm 0.135\ \text{mm}}$ (tighter than accuracy).

### 2.3 Automated material handling and storage (AGVs and AS/RS)

Moving and buffering materials typically accounts for $20\text{--}50\%$ of manufacturing cost while adding zero geometric value *(Groover, Ch. 35)*. Automated factories link machines with two principal hardware systems:

- **Automated Guided Vehicles (AGVs):** Battery-powered, driverless wheeled carts routed under computer traffic control *(Groover, Ch. 35; Kalpakjian & Schmid, Ch. 38)*. Guidance technologies have evolved from buried inductive guide wires and painted optical stripes to magnetic spot grids, laser triangulation, and onboard **SLAM (Simultaneous Localization and Mapping)** lidar that avoids obstacles without floor modifications. Common types include **towing vehicles** (pulling train carts), **unit-load carriers** (carrying single pallets or fixtures), and **assembly-line AGVs** (mobile workbenches stopping at stations).
- **Automated Storage and Retrieval Systems (AS/RS):** High-bay narrow-aisle storage racks served by computer-controlled **S/R (storage/retrieval) machines** translating simultaneously horizontally ($X$) and vertically ($Z$) with a shuttle fork ($Y$) *(Groover, Ch. 35)*. Variants include **unit-load AS/RS** (large pallets, $1{,}000+\ \text{kg}$), **miniload AS/RS** (totes and small bins brought to a picker), and **Vertical Lift Modules (VLMs)**. Dual-command cycles (storing one pallet and retrieving another on the same trip out and back) cut deadhead travel time by roughly $30\text{--}40\%$ compared to separate single-command cycles.

### 2.4 Group technology and computer-integrated manufacturing

1. **Group Technology (GT) and Part Families:** GT is a manufacturing philosophy that groups parts sharing similar geometry (**design attributes**, e.g., rotational shafts vs. prismatic housings) or similar processing sequences (**manufacturing attributes**) into **part families** *(Groover, Ch. 39)*. Families are formed by visual inspection, **Opitz/MICLASS classification and coding** (alphanumeric digit strings encoding shape, dimensions, material, and tolerances), or **Production Flow Analysis (PFA)**, which permutes a binary machine-part incidence matrix (e.g., via Rank Order Clustering) into block-diagonal cells as illustrated in Figure 4(a). Any entry falling outside a block represents an **exceptional operation** resolved by subcontracting, machine duplication, or redesign.
2. **Cellular Manufacturing:** Assigns each part family to a dedicated **U-shaped manufacturing cell** containing the exact mix of lathes, drills, mills, and grinders needed to complete the family *(Groover, Ch. 39; Kalpakjian & Schmid, Ch. 38)*. Grouping similar parts eliminates fixture tear-downs, shrinks travel distances from kilometers across functional departments to a few meters, and slashes WIP and lead time.

![[d4b-8-gt-fms-cim.png|480]]
*Figure 4. (a) Group Technology clustered part-machine matrix forming two cells with one exceptional operation, and (b) FMS physical workstations linked to CIM and Industry 4.0 digital-twin control. Based on Groover, Ch. 38 and Ch. 39.*

3. **Flexible Manufacturing Systems (FMS):** An FMS is a highly automated GT cell consisting of CNC machining centers and inspection stations (CMMs) linked by an automated material handling and storage system (AGVs, rail-guided carts, conveyors, AS/RS) all coordinated by a central supervisory computer (Figure 4b) *(Groover, Ch. 38)*. An FMS handles mid-volume, soft-variety part mixes simultaneously with **automatic tool changers (ATC)**, **automatic pallet changers (APC)**, and unmanned "lights-out" shifts. Groover evaluates an FMS across four flexibility tests: ability to identify different part styles, quick changeover of operating instructions, quick changeover of physical tooling/fixtures, and continuous operation without human intervention.
4. **Computer-Integrated Manufacturing (CIM):** Integrates engineering design (**CAD**), automated process planning (**CAPP**), manufacturing execution (**CAM/FMS**), and enterprise resource planning (**MRP/ERP**) around a single shared digital product database *(Groover, Ch. 38; Kalpakjian & Schmid, Ch. 39)*.
5. **Industry 4.0 (Smart Manufacturing):** Extends CIM beyond factory walls through **Cyber-Physical Systems (CPS)** and the **Industrial Internet of Things (IIoT)** *(Kalpakjian & Schmid, Ch. 39)*. Embedded vibration, thermal, and current sensors stream live machine telemetry to cloud/edge analytics for **predictive maintenance** (replacing fixed-interval scheduled maintenance) and feed a **Digital Twin**, a real-time physics-and-data virtual replica of a machine or production line that simulates bottlenecks, thermal drift, and tool wear before physical scrap occurs.

---

## 3. Statistical quality control and Lean operations

In modern manufacturing, inspection after parts are finished ("inspecting quality in") is replaced by real-time monitoring of the process ("building quality in") alongside systematic elimination of factory waste *(Montgomery, Ch. 5; Kalpakjian & Schmid, Ch. 36)*.

### 3.1 Statistical Process Control (SPC)

Every production process exhibits variation from two sources *(Montgomery, Ch. 5)*:
- **Common (chance) causes:** Inherent, small random fluctuations (bearing play, ambient temperature swings, material homogeneity) natural to a stable machine. A process operating under common causes alone is **in statistical control**.
- **Assignable (special) causes:** Large, identifiable disturbances (worn cutting edge, loose fixture, wrong raw-material lot, mis-set tool offset) that shift the mean or widen the scatter.

A **Shewhart control chart** plots a sample statistic $w$ (mean, range, fraction defective, or defect count) in time sequence against a centerline ($CL$) and three-sigma limits ($UCL, LCL$) *(Montgomery, Ch. 5, 6)*:

$$UCL = \mu_w + 3\sigma_w \qquad CL = \mu_w \qquad LCL = \mu_w - 3\sigma_w$$

For a normally distributed statistic inside $\pm 3\sigma$, the false-alarm probability of a single point falling outside limits while the process is actually in control is only $\alpha = 0.0027$ ($0.27\%$, or an Average Run Length $\text{ARL}_0 = 1/0.0027 \approx 370$ samples).

#### Variables Control Charts ($\bar{X}$ and $R$ Charts)

Used when the quality characteristic is measured on a continuous scale (diameter, hardness, weight) in rational subgroups of size $n$ (typically $n = 4\text{ or }5$; for $n > 10$, replace $R$ with sample standard deviation $s$) *(Montgomery, Ch. 6)*. Given $k$ preliminary subgroups (ideally $k \ge 20\text{--}25$ in full industrial Phase I studies):

1. Compute each subgroup mean $\bar{X}_i$ and range $R_i = X_{\max,i} - X_{\min,i}$.
2. Compute the grand average $\bar{\bar{X}} = \frac{1}{k}\sum_{i=1}^{k}\bar{X}_i$ and average range $\bar{R} = \frac{1}{k}\sum_{i=1}^{k} R_i$.
3. Compute the **$R$-chart limits first** (because $\bar{X}$ limits depend on $\bar{R}$, and an unstable dispersion invalidates the $\bar{X}$ limits):
   $$UCL_R = D_4 \bar{R} \qquad CL_R = \bar{R} \qquad LCL_R = D_3 \bar{R}$$
4. Compute the **$\bar{X}$-chart limits**:
   $$UCL_{\bar{X}} = \bar{\bar{X}} + A_2 \bar{R} \qquad CL_{\bar{X}} = \bar{\bar{X}} \qquad LCL_{\bar{X}} = \bar{\bar{X}} - A_2 \bar{R}$$
5. Estimate the instantaneous within-subgroup process standard deviation:
   $$\hat{\sigma} = \frac{\bar{R}}{d_2}$$

| Subgroup Size $n$ | $A_2$ (for $\bar{X}$) | $d_2$ (for $\hat{\sigma}$) | $D_3$ (for $LCL_R$) | $D_4$ (for $UCL_R$) |
|---|---|---|---|---|
| $2$ | $1.880$ | $1.128$ | $0$ | $3.267$ |
| $3$ | $1.023$ | $1.693$ | $0$ | $2.574$ |
| $4$ | $0.729$ | $2.059$ | $0$ | $2.282$ |
| $5$ | $0.577$ | $2.326$ | $0$ | $2.114$ |
| $6$ | $0.483$ | $2.534$ | $0$ | $2.004$ |
| $7$ | $0.419$ | $2.704$ | $0.076$ | $1.924$ |
| $8$ | $0.373$ | $2.847$ | $0.136$ | $1.864$ |
| $10$ | $0.308$ | $3.078$ | $0.223$ | $1.777$ |

*(Montgomery, Introduction to Statistical Quality Control, Appendix Table VI)*

#### Attributes Control Charts ($p$ and $c$ Charts)

Used for go/no-go attributes or defect counts where numerical dimensions are not recorded *(Montgomery, Ch. 7)*:

- **$p$-chart (fraction nonconforming / defective):** Based on the **binomial distribution** for samples of size $n$ (constant or varying) containing $d_i$ defective units ($p_i = d_i / n$):
  $$\bar{p} = \frac{\sum d_i}{\sum n_i} \qquad UCL_p = \bar{p} + 3\sqrt{\frac{\bar{p}(1 - \bar{p})}{n}} \qquad LCL_p = \max\!\left(0,\ \bar{p} - 3\sqrt{\frac{\bar{p}(1 - \bar{p})}{n}}\right)$$
- **$c$-chart (number of defects / nonconformities per constant inspection unit):** Based on the **Poisson distribution** for counting blemishes, weld pores, or surface scratches $c_i$ on an identical unit (such as one car body or $100\ \text{m}^2$ of sheet):
  $$\bar{c} = \frac{1}{k}\sum_{i=1}^{k} c_i \qquad UCL_c = \bar{c} + 3\sqrt{\bar{c}} \qquad LCL_c = \max\!\left(0,\ \bar{c} - 3\sqrt{\bar{c}}\right)$$
  *(When the inspection unit size $n_i$ varies across samples, divide defects by units $u_i = c_i / n_i$ and plot a **$u$-chart** with $UCL_u, LCL_u = \bar{u} \pm 3\sqrt{\bar{u}/n_i}$.)*

> [!tip] Quick fact
> Beyond a single point crossing $UCL$ or $LCL$, standard **Western Electric / Nelson run rules** flag an out-of-control shift if **8 (or 7) consecutive points** lie on the same side of the centerline, **6 consecutive points** steadily increase or decrease (tool wear trend), or **2 of 3 consecutive points** fall beyond $2\sigma$ on the same side. *(Montgomery, Ch. 5)*

![[d4b-8-spc-xbar-r-charts.png|480]]
*Figure 5. $\bar{X}$ and $R$ control charts plotted from Worked Example 3 ($n = 5$, $k = 10$ subgroups), which confirms statistical control across both dispersion and mean.*

> [!example] Worked Example 3. $\bar{X}$ and $R$ Control Chart Limits (Montgomery Method)
> A CNC turning center machines steel shafts measured in $k = 10$ rational subgroups of $n = 5$ parts each (values in $\text{mm}$):
>
> | Subgroup $i$ | Readings ($x_1, x_2, x_3, x_4, x_5$, $\text{mm}$) | $\bar{X}_i$ ($\text{mm}$) | $R_i$ ($\text{mm}$) |
> |---|---|---|---|
> | $1$ | $25.008, 24.996, 25.002, 25.012, 24.997$ | $25.0030$ | $0.0160$ |
> | $2$ | $24.994, 25.005, 25.010, 24.998, 25.003$ | $25.0020$ | $0.0160$ |
> | $3$ | $25.001, 25.014, 24.995, 25.006, 24.999$ | $25.0030$ | $0.0190$ |
> | $4$ | $24.992, 25.000, 25.007, 24.996, 25.005$ | $25.0000$ | $0.0150$ |
> | $5$ | $25.004, 25.011, 24.997, 25.008, 25.000$ | $25.0040$ | $0.0140$ |
> | $6$ | $24.998, 25.003, 25.009, 24.993, 25.002$ | $25.0010$ | $0.0160$ |
> | $7$ | $25.006, 24.999, 25.013, 25.001, 24.996$ | $25.0030$ | $0.0170$ |
> | $8$ | $24.995, 25.004, 25.000, 25.010, 24.996$ | $25.0010$ | $0.0150$ |
> | $9$ | $25.002, 25.009, 24.994, 25.005, 25.000$ | $25.0020$ | $0.0150$ |
> | $10$ | $25.007, 24.998, 25.011, 25.003, 24.996$ | $25.0030$ | $0.0150$ |
>
> Compute the trial $3\sigma$ control limits for the $R$ and $\bar{X}$ charts and verify whether the process is in statistical control.
>
> **Basis.** $n = 5$ constants from Montgomery Table VI: $A_2 = 0.577$, $D_3 = 0$, $D_4 = 2.114$.
>
> **Step 1. Compute Grand Mean $\bar{\bar{X}}$ and Average Range $\bar{R}$**
> $$\bar{\bar{X}} = \frac{250.0220\ \text{mm}}{10} = 25.0022\ \text{mm}$$
> $$\bar{R} = \frac{0.1580\ \text{mm}}{10} = 0.0158\ \text{mm}$$
>
> **Step 2. Compute $R$-Chart Control Limits First**
> $$UCL_R = D_4 \bar{R} = (2.114)(0.0158\ \text{mm}) = 0.0334\ \text{mm}$$
> $$CL_R = \bar{R} = 0.0158\ \text{mm} \qquad LCL_R = D_3 \bar{R} = (0)(0.0158\ \text{mm}) = 0\ \text{mm}$$
> Every subgroup range satisfies $0 \le R_i \le 0.0190 < 0.0334\ \text{mm}$, so process variability is **in control**.
>
> **Step 3. Compute $\bar{X}$-Chart Control Limits**
> $$UCL_{\bar{X}} = \bar{\bar{X}} + A_2 \bar{R} = 25.0022 + (0.577)(0.0158) = 25.0022 + 0.00912 = 25.0113\ \text{mm}$$
> $$CL_{\bar{X}} = 25.0022\ \text{mm}$$
> $$LCL_{\bar{X}} = \bar{\bar{X}} - A_2 \bar{R} = 25.0022 - 0.00912 = 24.9931\ \text{mm}$$
> All ten subgroup means lie inside $[24.9931,\ 25.0113]\ \text{mm}$ ($25.0000 \le \bar{X}_i \le 25.0040$) with random fluctuation around $CL_{\bar{X}}$ (Figure 5).
>
> > [!success] Answer
> > **$R$-chart:** $LCL_R = \mathbf{0\ \text{mm}}$, $CL_R = \mathbf{0.0158\ \text{mm}}$, $UCL_R = \mathbf{0.0334\ \text{mm}}$. **$\bar{X}$-chart:** $LCL_{\bar{X}} = \mathbf{24.9931\ \text{mm}}$, $CL_{\bar{X}} = \mathbf{25.0022\ \text{mm}}$, $UCL_{\bar{X}} = \mathbf{25.0113\ \text{mm}}$. Both charts show **in-control** operation.

### 3.2 Process capability ($C_p$ and $C_{pk}$) and Six Sigma

Control limits ($UCL/LCL$) measure **process stability** (derived from the machine's own subgroup averages $\bar{X}$), whereas engineering **specification limits** ($USL, LSL$) define customer **conformance** for individual parts *(Montgomery, Ch. 8)*. Once a process is shown to be in statistical control, its capability against tolerance is quantified by two indices:

$$C_p = \frac{USL - LSL}{6\sigma} \qquad C_{pk} = \min\!\left(\frac{USL - \mu}{3\sigma},\ \frac{\mu - LSL}{3\sigma}\right)$$

The potential capability index **$C_p$** compares the allowable tolerance width ($USL - LSL$) to the natural $6\sigma$ spread of the process ($99.73\%$ of a normal distribution). Because $C_p$ ignores centering, a process with $C_p = 2.0$ still makes $100\%$ scrap if its mean sits outside $USL$. The actual centered capability index **$C_{pk}$** measures the distance from the actual mean $\mu$ to the **nearest** specification limit in units of $3\sigma$, so $C_{pk} \le C_p$ always holds, with equality only when $\mu = (USL + LSL)/2$.

| Capability Benchmark | Process Meaning (Centered) | Normal Defect Rate (Centered) | With Motorola $\pm 1.5\sigma$ Drift |
|---|---|---|---|
| $C_{pk} < 1.00$ | Natural $6\sigma$ band wider than spec (or uncentered) | $> 2{,}700\text{ ppm}$ (unacceptable) | High scrap rate |
| $C_p = C_{pk} = 1.00$ | $3\sigma$ process ($6\sigma = USL - LSL$) | $2{,}700\text{ ppm}$ ($99.73\%$ yield) | $66{,}807\text{ DPMO}$ |
| $C_p = C_{pk} = 1.33$ | $4\sigma$ standard industrial minimum | $63.3\text{ ppm}$ ($99.9937\%$ yield) | $6{,}210\text{ DPMO}$ |
| $C_p = C_{pk} = 2.00$ | **Six Sigma** short-term ($12\sigma$ window) | $0.002\text{ ppm}$ ($2\text{ ppb}$) | **$3.4\text{ DPMO}$** ($4.5\sigma$ margin) |

*(Montgomery, Ch. 8; Kalpakjian & Schmid, Ch. 36)*

> [!info] Why Six Sigma equals $3.4\text{ DPMO}$
> A centered Six Sigma process places $USL$ and $LSL$ at $\pm 6\sigma$ from the target ($C_p = 2.00$). Over long-term production, Motorola's empirical model allows the process mean to drift by up to $\pm 1.5\sigma$ between setups. That leaves a minimum one-sided distance of $6\sigma - 1.5\sigma = 4.5\sigma$ ($C_{pk,\text{long-term}} = 1.50$). Evaluating the standard normal upper tail beyond $z = 4.5$ gives $1 - \Phi(4.5) = 3.3977 \times 10^{-6}$, or **$3.4\text{ defects per million opportunities (DPMO)}$** ($99.99966\%$ defect-free). *(Montgomery, Ch. 8)*

![[d4b-8-capability-cp-cpk.png|480]]
*Figure 6. Effect of mean centering and process spread on $C_p$, $C_{pk}$, and defect tails using the data from Worked Example 4.*

> [!example] Worked Example 4. Process Capability ($C_p, C_{pk}$) and Shifted-Mean Defect Rate (Original Board-Style Problem)
> The CNC shaft turning process from Worked Example 3 ($\bar{\bar{X}} = 25.0022\ \text{mm}$, $\bar{R} = 0.0158\ \text{mm}$, $n = 5$, $d_2 = 2.326$) must meet an engineering tolerance of $25.000 \pm 0.030\ \text{mm}$ ($LSL = 24.970\ \text{mm}$, $USL = 25.030\ \text{mm}$).
>
> Compute: (a) the estimated individual part standard deviation $\hat{\sigma}$ and baseline $C_p$ and $C_{pk}$, and (b) $C_p$, $C_{pk}$, and expected defect rate in $\text{DPMO}$ if insert wear shifts the process mean to $\mu_{\text{shift}} = 25.012\ \text{mm}$ while $\hat{\sigma}$ stays unchanged.
>
> **Basis.** Normally distributed shaft diameters; $\hat{\sigma} = \bar{R}/d_2$ from Montgomery Ch. 6 & 8.
>
> **Step 1. Estimate Standard Deviation and Baseline Capability**
> $$\hat{\sigma} = \frac{\bar{R}}{d_2} = \frac{0.0158\ \text{mm}}{2.326} = 0.006793\ \text{mm}$$
> $$C_p = \frac{USL - LSL}{6\hat{\sigma}} = \frac{25.030 - 24.970}{6(0.006793)} = \frac{0.060}{0.040757} = 1.472$$
> $$C_{pk,\text{base}} = \min\!\left(\frac{25.030 - 25.0022}{3(0.006793)},\ \frac{25.0022 - 24.970}{3(0.006793)}\right) = \min(1.364,\ 1.580) = 1.364$$
>
> **Step 2. Capability and Defect Rate After Mean Shift ($\mu_{\text{shift}} = 25.012\ \text{mm}$)**
> Since tolerance width and $\hat{\sigma}$ are unchanged, $C_p$ remains $1.472$, while $C_{pk}$ drops:
> $$C_{pk,\text{shift}} = \min\!\left(\frac{25.030 - 25.012}{3(0.006793)},\ \frac{25.012 - 24.970}{3(0.006793)}\right) = \min(0.883,\ 2.061) = 0.883$$
> Standard normal tail distances:
> $$z_{\text{upper}} = \frac{USL - \mu_{\text{shift}}}{\hat{\sigma}} = \frac{25.030 - 25.012}{0.006793} = +2.650 \qquad z_{\text{lower}} = \frac{24.970 - 25.012}{0.006793} = -6.183$$
> From the standard normal CDF, $P(Z > 2.650) = 0.004026$ and $P(Z < -6.183) \approx 3.1 \times 10^{-10}$, so the total defect fraction is $p = 0.004026 = 4{,}026\ \text{DPMO}$ (Figure 6, center panel).
>
> > [!success] Answer
> > (a) $\hat{\sigma} = \mathbf{0.00679\ \text{mm}}$, $C_p = \mathbf{1.47}$, $C_{pk} = \mathbf{1.36}$ (capable, $>1.33$); (b) after tool-wear drift, $C_p$ stays $\mathbf{1.47}$ while $C_{pk}$ falls to $\mathbf{0.88}$ ($<1.00$), which yields $\mathbf{4{,}026\ \text{DPMO}}$ ($0.40\%$ oversize scrap).

### 3.3 Lean manufacturing (TPS) and Six Sigma (DMAIC)

While SPC stabilizes and centers individual machine parameters, **Lean Manufacturing** (originating from the **Toyota Production System, TPS**) compresses lead time and lowers cost by removing non-value-adding steps across the entire value stream *(Groover, Ch. 39; Kalpakjian & Schmid, Ch. 38)*. TPS rests on two pillars: **Just-in-Time (JIT)** (producing and delivering only the exact part needed, when needed, in the exact quantity) and **Jidoka** (autonomation: building machines that detect defects automatically and stop the line immediately rather than passing bad parts downstream).

Lean classifies non-value-adding activity into the **Seven Wastes (Muda)** (plus an 8th waste, unused employee creativity), remembered by the acronym **TIMWOOD**:
1. **T**ransportation (unnecessary movement of materials between distant functional bays)
2. **I**nventory (excess raw stock, WIP buffers, and finished goods hiding defects and tieing up cash)
3. **M**otion (excess operator reaching, walking, or searching for tools)
4. **W**aiting (parts sitting in queue for machines, cranes, or approvals)
5. **O**verproduction (making parts earlier or in larger batches than downstream demand; considered the worst waste because it generates inventory, transport, and hidden defects)
6. **O**ver-processing (holding tighter tolerances or applying finishes the customer does not require)
7. **D**efects (scrap, rework, and inspection labor)

Key operational tools of Lean and Six Sigma include:

- **Kanban (Pull Control) and Little's Law:** Instead of pushing batches onto the shop floor by forecast (**push system**), a **pull system** authorizes production only when the downstream station consumes a standard container and sends back its **Kanban card** *(Groover, Ch. 39)*. The required number of Kanban cards/containers $N_{\text{kan}}$ (rounded up to the next integer) is:
  $$N_{\text{kan}} = \left\lceil \frac{D\, L\, (1 + \alpha)}{C} \right\rceil$$
  where $D$ is demand rate ($\text{units/time}$), $L$ is replenishment lead time (same time unit), $\alpha$ is a safety/policy factor ($0\text{--}0.20$), and $C$ is container capacity ($\text{units/container}$). Average steady-state WIP tracks **Little's Law** ($WIP = \lambda \cdot W = R_{\text{eff}} \cdot MLT$).
- **Kaizen:** Continuous, incremental daily improvement involving shop-floor operators and engineers.
- **5S Workplace Organization:** *Seiri* (**Sort** out unneeded items), *Seiton* (**Set in order** with shadow boards and labeled bins), *Seiso* (**Shine**/clean to expose leaks and wear), *Seiketsu* (**Standardize** rules visually), and *Shitsuke* (**Sustain** through audits).
- **SMED (Single-Minute Exchange of Die):** Shigeo Shingo's setup-reduction method targeting changeover times under $10\ \text{min}$ ("single-digit minutes") *(Groover, Ch. 39)*. Step 1 separates **internal setup** (tasks done only while the machine is stopped, such as bolting dies) from **external setup** (fetching tools, preheating molds, staging billets while the machine is still running); Step 2 converts internal tasks to external ones; Step 3 streamlines clamping (quick-release cams, standardized die shut heights) to cut internal downtime.
- **Poka-Yoke (Mistake-Proofing):** Low-cost physical devices or sensors that prevent or instantly catch human errors at the source (asymmetric locator pins that make reverse insertion impossible, photoelectric light curtains over part bins, or torque-wrench counters that lock the fixture until all 4 bolts reach spec).
- **Six Sigma (DMAIC):** A structured, data-driven methodology for reducing process variation toward $3.4\text{ DPMO}$ *(Montgomery, Ch. 8; Kalpakjian & Schmid, Ch. 36)*:
  - **D**efine (project charter, customer Critical-to-Quality metrics, process map)
  - **M**easure (data collection plan, gage repeatability and reproducibility / Gage R&R, baseline $C_{pk}$)
  - **A**nalyze (root-cause tools: fishbone/Ishikawa diagrams, Pareto charts, ANOVA, regression)
  - **I**mprove (Design of Experiments / DOE, process re-centering, Poka-Yoke, pilot run)
  - **C**ontrol (standard work, SPC charts, control plan to prevent backsliding)

*(Lean targets **flow speed and waste reduction**; Six Sigma targets **variation and defect reduction**. Combining them as **Lean Six Sigma** eliminates queue time while centering process capability.)*

> [!example] Worked Example 5. Kanban Container Sizing and Little's Law WIP Reduction via SMED (Original Board-Style Problem)
> A final-assembly line consumes stamped brackets at a steady demand rate $D = 240\ \text{units/day}$ over an $8\text{-h}$ shift ($\lambda = 30\ \text{units/h}$). Standard returnable totes hold $C = 20\ \text{units}$. Currently, press changeover takes $45\ \text{min}$, so the average replenishment lead time is $L_1 = 0.50\ \text{day}$ ($4.0\ \text{h}$) with policy safety factor $\alpha_1 = 0.15$. After applying SMED to convert die preheating and staging to external setup, changeover drops to $6\ \text{min}$, and replenishment lead time falls to $L_2 = 0.20\ \text{day}$ ($1.6\ \text{h}$) with $\alpha_2 = 0.10$.
>
> Determine: (a) the required number of Kanban containers $N_{\text{kan}}$ before and after SMED, and (b) the maximum authorized Kanban inventory and average steady-state Little's Law WIP in both cases.
>
> **Basis.** $N_{\text{kan}} = \lceil D L (1+\alpha)/C \rceil$; Little's Law $WIP_{\text{avg}} = \lambda L$; Groover, Ch. 39.
>
> **Step 1. Before SMED ($L_1 = 0.50\ \text{day} = 4.0\ \text{h}$, $\alpha_1 = 0.15$)**
> $$N_{\text{kan},1} = \left\lceil \frac{(240\ \text{units/day})(0.50\ \text{day})(1 + 0.15)}{20\ \text{units/tote}} \right\rceil = \lceil 6.900 \rceil = 7\ \text{containers}$$
> $$WIP_{\max,1} = N_{\text{kan},1}\, C = 7 \times 20 = 140\ \text{units} \qquad WIP_{\text{avg},1} = \lambda L_1 = (30\ \text{units/h})(4.0\ \text{h}) = 120.0\ \text{units}$$
>
> **Step 2. After SMED ($L_2 = 0.20\ \text{day} = 1.6\ \text{h}$, $\alpha_2 = 0.10$)**
> $$N_{\text{kan},2} = \left\lceil \frac{(240\ \text{units/day})(0.20\ \text{day})(1 + 0.10)}{20\ \text{units/tote}} \right\rceil = \lceil 2.640 \rceil = 3\ \text{containers}$$
> $$WIP_{\max,2} = N_{\text{kan},2}\, C = 3 \times 20 = 60\ \text{units} \qquad WIP_{\text{avg},2} = \lambda L_2 = (30\ \text{units/h})(1.6\ \text{h}) = 48.0\ \text{units}$$
>
> > [!success] Answer
> > (a) Kanban count drops from **7 containers** to **3 containers**; (b) maximum Kanban WIP falls from **140** to **60 units**, and average steady-state WIP falls from **120.0** to **48.0 units** (a $60\%$ WIP reduction).

---

## 4. Self-checks

> [!question]- 1. Why does shot peening raise the bending fatigue strength of a leaf spring, whereas grit blasting with angular alumina can hurt fatigue life?
> > [!success]- Answer
> > **Shot peening** uses smooth spherical media to stretch the surface plastically against an elastic core, creating a smooth dimpled surface with deep **compressive residual stress** ($\sigma_{\text{res}} < 0$) that cancels part of the applied tensile bending stress. **Grit blasting** uses sharp angular abrasive that cuts micro-notches into the surface; those sharp scratches act as stress-concentration sites ($K_t$) that accelerate fatigue crack initiation despite shallow peening effects.

> [!question]- 2. On an electrolytic coating line, how do you wire the aluminum workpiece for anodizing vs. electroplating, and why does electroless nickel outperform electroplating inside a narrow hydraulic valve bore?
> > [!success]- Answer
> > In **electroplating**, the workpiece is the **cathode (-)** so metal cations reduce onto it; in **anodizing**, the aluminum workpiece is the **anode (+)** so oxygen oxidizes the surface into porous $\text{Al}_2\text{O}_3$. Inside a narrow blind bore, electric field lines concentrate at the mouth and drop sharply inside (**Faraday cage / throwing-power loss**), so the bore stays under-plated in electroplating; **electroless plating** uses chemical reduction with no electric current and produces uniform thickness everywhere the bath wets.

> [!question]- 3. Why must a high-speed steel (HSS) twist drill normally be coated with $\text{TiN}$ by PVD rather than conventional thermal CVD?
> > [!success]- Answer
> > Conventional thermal **CVD** operates at **$800\text{--}1{,}100\ {}^\circ\text{C}$**, well above the tempering temperature of HSS ($\sim 540\text{--}560\ {}^\circ\text{C}$), which would soften and distort the drill. **PVD** deposits $\text{TiN}$ at **$200\text{--}500\ {}^\circ\text{C}$**, preserving the tempered martensitic hardness of HSS while retaining sharp cutting edges.

> [!question]- 4. A pick-and-place robot returns to a taught pallet corner within $\pm 0.04\ \text{mm}$ on every cycle, yet misses a newly calculated CAD coordinate by $0.35\ \text{mm}$. Which metric is tight and which is poor, and why?
> > [!success]- Answer
> > **Repeatability** is tight ($\pm 0.04\ \text{mm}$), while **accuracy** is poor ($0.35\ \text{mm}$). Repeatability depends only on random mechanical scatter ($\pm 3\sigma_{\text{mech}}$) around a taught joint state, whereas accuracy also includes encoder resolution ($\frac{1}{2}CR$) and systematic kinematic errors (arm deflection, link-length tolerances, thermal expansion) between the CAD world model and the physical arm.

> [!question]- 5. On an $\bar{X}$ and $R$ chart study, why must you verify that the $R$ chart is in statistical control before interpreting the $\bar{X}$ chart, and why should you never plot $USL$ and $LSL$ directly onto an $\bar{X}$ chart?
> > [!success]- Answer
> > First, the $\bar{X}$ control limits ($\bar{\bar{X}} \pm A_2 \bar{R}$) depend directly on $\bar{R}$; if the $R$ chart is out of control, process dispersion is unstable and the $\bar{X}$ limits are invalid. Second, $USL$ and $LSL$ govern **individual parts** (spread $\sigma$), whereas an $\bar{X}$ chart plots **subgroup averages** (spread $\sigma/\sqrt{n}$); plotting individual part tolerances on an $\bar{X}$ chart gives a false sense of security even when individual parts are failing tolerance.

> [!question]- 6. A press shop cuts die changeover time from $40\ \text{min}$ to $8\ \text{min}$ by pre-staging bolts and preheating the next die while the current batch runs. What Lean method is this, and how does it affect the required number of Kanban containers?
> > [!success]- Answer
> > Converting internal downtime setup tasks into external tasks done while the press runs is **SMED (Single-Minute Exchange of Die)**. Shorter changeovers permit smaller lot sizes and lower replenishment lead time $L$, which directly reduces $N_{\text{kan}} = \lceil D L (1+\alpha)/C \rceil$ and slashes WIP inventory via Little's Law.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 0. Process and terminology matching

**Spot it:** Definition stems asking for a specific coating mechanism, robot configuration, control chart type, or Japanese TPS term.

| Stem Trigger / Keyword | Direct Answer |
|---|---|
| Spherical shot impact for compressive residual stress & fatigue life; measured by Almen strip | **Shot peening** |
| Workpiece is cathode (-); metal deposited from ions; mass $\propto I t$ | **Electroplating (Faraday's law)** |
| Autocatalytic chemical reduction, no electric current, uniform inside blind holes | **Electroless plating** |
| Aluminum workpiece is **anode (+)** in acid bath; grows porous $\text{Al}_2\text{O}_3$ then sealed | **Anodizing** |
| Immersing steel in molten $\text{Zn}$ ($\sim 450\ {}^\circ\text{C}$); barrier + sacrificial cathodic protection | **Hot-dip galvanizing** |
| Vacuum line-of-sight at $200\text{--}500\ {}^\circ\text{C}$ (safe for HSS) vs. gas reaction at $800\text{--}1100\ {}^\circ\text{C}$ (carbides) | **PVD vs. CVD** |
| Supersonic oxy-fuel thermal spray ($>1{,}000\ \text{m/s}$) for dense $\text{WC-Co}$ coatings | **HVOF thermal spraying** |
| Horizontal-compliant, vertical-stiff robot (`RRP`) for peg-in-hole assembly | **SCARA robot** |
| Groups parts into families by geometry/routing to form dedicated U-shaped cells | **Group Technology (GT) / Cellular Mfg** |
| Defect fraction (binomial) vs. defect count per unit (Poisson) | **$p$-chart vs. $c$-chart** |
| Separating internal/external setup to reach $<10\ \text{min}$ changeover; physical mistake-proofing | **SMED; Poka-Yoke** |

### Pattern 1. Electroplating via Faraday's law

**Spot it:** Givens include plating metal ($M, n, \rho$), current $I$, plating time $t$, cathode efficiency $\eta_c$, and surface dimensions or area $A$.

**3-Minute Steps:**
1. Compute plated area $A$ in $\text{cm}^2$ (watch masked faces; $1\ \text{dm}^2 = 100\ \text{cm}^2$).
2. Convert time $t$ to **seconds** ($t_{[\text{s}]} = 60\, t_{[\text{min}]}$).
3. Mass: $m = \dfrac{\eta_c\, I\, t\, M}{n\, (96{,}485)}$.
4. Thickness: $\delta_{[\text{cm}]} = \dfrac{m}{\rho A}$, then multiply by $10^4$ to get $\mu\text{m}$ (or $10$ to get $\text{mm}$).

**Traps & conventions:** Leaving $t$ in minutes or hours; forgetting valence $n$ (e.g., $\text{Cu}^{2+} \implies n=2$, $\text{Ni}^{2+} \implies n=2$, $\text{Cr}^{6+} \implies n=6$ in chromic acid bath, $\text{Ag}^+ \implies n=1$); forgetting $\eta_c$.

**Sanity check:** Typical industrial electroplates are $5\text{ to }150\ \mu\text{m}$ ($0.005\text{ to }0.15\ \text{mm}$); an answer in meters or nanometers signals a unit slip.

### Pattern 2. Robot positioning resolution and repeatability

**Spot it:** Givens include joint range $L_r$, encoder bits $B$, and mechanical scatter $\sigma_{\text{mech}}$.

**3-Minute Steps:**
1. $CR_1 = L_r / (2^B - 1)$ (or $L_r / 2^B$ when $B \ge 10$).
2. $\text{Accuracy} = 0.5\, CR_1 + 3\sigma_{\text{mech}}$.
3. $\text{Repeatability} = \pm 3\sigma_{\text{mech}}$.

**Traps & conventions:** Swapping accuracy and repeatability; forgetting the $0.5$ factor on $CR_1$ or using $6\sigma$ instead of $3\sigma$ in accuracy.

**Sanity check:** Magnitude of Repeatability ($3\sigma_{\text{mech}}$) must always be **smaller** than Accuracy.

### Pattern 3. Control limits for variables and attributes charts

**Spot it:** Subgroup data or $\bar{\bar{X}}, \bar{R}$ with table constants $A_2, D_3, D_4$; or defective counts $d_i/n_i$ ($p$-chart) vs. defect counts $c_i$ ($c$-chart).

**3-Minute Steps:**
1. For $\bar{X}$ and $R$: check $R$-chart first ($LCL_R = D_3 \bar{R}$, $UCL_R = D_4 \bar{R}$), then compute $\bar{X}$ limits ($\bar{\bar{X}} \pm A_2 \bar{R}$).
2. For $p$-chart: $\bar{p} = \sum d_i / \sum n_i$; $UCL_p, LCL_p = \bar{p} \pm 3\sqrt{\bar{p}(1-\bar{p})/n}$.
3. For $c$-chart: $\bar{c} = \sum c_i / k$; $UCL_c, LCL_c = \bar{c} \pm 3\sqrt{\bar{c}}$.
4. Clamp any negative $LCL$ to **$0$**.

**Traps & conventions:** Mixing up $p$-chart (uses $\sqrt{\bar{p}(1-\bar{p})/n}$) and $c$-chart (uses $\sqrt{\bar{c}}$); forgetting that $D_3 = 0$ for $n \le 6$.

### Pattern 4. Process capability and Kanban container sizing

**Spot it:** $USL, LSL, \mu, \sigma$ (or $\bar{R}$ and $d_2$); or demand rate $D$, lead time $L$, container capacity $C$, safety factor $\alpha$.

**3-Minute Steps:**
1. If given $\bar{R}$ instead of $\sigma$, compute $\hat{\sigma} = \bar{R}/d_2$.
2. $C_p = (USL - LSL)/(6\hat{\sigma})$; $C_{pk} = \min\!\left(\frac{USL - \mu}{3\hat{\sigma}},\ \frac{\mu - LSL}{3\hat{\sigma}}\right)$.
3. Kanban containers: $N_{\text{kan}} = \lceil D L (1 + \alpha)/C \rceil$ (match time units of $D$ and $L$, and **round up**); $WIP_{\text{avg}} = \lambda L$.

**Traps & conventions:** Dividing $C_{pk}$ by $6\sigma$ instead of $3\sigma$; rounding $N_{\text{kan}}$ down instead of up; mixing $\text{units/day}$ for $D$ with hours for $L$.

**Sanity check:** Always $C_{pk} \le C_p$; if $C_{pk} < 1.00$, the process produces out-of-spec scrap even when $C_p > 1.33$.

---

## Appendix A. Formula sheet

**Electroplating (Faraday's Laws)**

$$m = \frac{\eta_c\, I\, t\, M}{n\, F} = \eta_c\, Z\, I\, t \qquad J = \frac{I}{A} \qquad \delta = \frac{m}{\rho\, A} = \frac{\eta_c\, J\, t\, M}{\rho\, n\, F}$$

$m$ mass ($\text{g}$); $\eta_c$ cathode efficiency ($0\text{--}1$); $I$ current ($\text{A}$); $t$ time ($\text{s}$); $M$ molar mass ($\text{g/mol}$); $n$ ion valence; $F = 96{,}485\ \text{C/mol}$; $\rho$ density ($\text{g/cm}^3$); $A$ area ($\text{cm}^2$); $\delta$ thickness ($\text{cm}$).

**Industrial Robotics Positioning**

$$CR_1 = \frac{L_r}{2^B - 1} \approx \frac{L_r}{2^B} \qquad \text{Accuracy} = \frac{1}{2} CR_1 + 3\sigma_{\text{mech}} \qquad \text{Repeatability} = \pm 3\sigma_{\text{mech}}$$

$L_r$ axis range ($\text{mm}$); $B$ encoder bits; $\sigma_{\text{mech}}$ mechanical scatter standard deviation ($\text{mm}$).

**Statistical Process Control (SPC) and Process Capability**

$$UCL_R = D_4 \bar{R} \qquad LCL_R = D_3 \bar{R} \qquad UCL_{\bar{X}}, LCL_{\bar{X}} = \bar{\bar{X}} \pm A_2 \bar{R} \qquad \hat{\sigma} = \frac{\bar{R}}{d_2}$$

$$UCL_p, LCL_p = \bar{p} \pm 3\sqrt{\frac{\bar{p}(1-\bar{p})}{n}} \qquad UCL_c, LCL_c = \bar{c} \pm 3\sqrt{\bar{c}}$$

$$C_p = \frac{USL - LSL}{6\sigma} \qquad C_{pk} = \min\!\left(\frac{USL - \mu}{3\sigma},\ \frac{\mu - LSL}{3\sigma}\right)$$

**Lean Operations (Kanban and Little's Law)**

$$N_{\text{kan}} = \left\lceil \frac{D\, L\, (1 + \alpha)}{C} \right\rceil \qquad WIP_{\max} = N_{\text{kan}}\, C \qquad WIP_{\text{avg}} = \lambda\, L$$

$D$ demand rate ($\text{units/day}$); $L$ replenishment lead time ($\text{days}$ or $\text{h}$); $\alpha$ safety factor; $C$ container capacity ($\text{units}$); $\lambda$ steady-state throughput ($\text{units/h}$).

---

## Appendix B. Board traps

1. **Electroplating vs. anodizing polarity:** In electroplating, the workpiece is the **cathode (-)**; in anodizing, the aluminum workpiece is the **anode (+)**. Reversing this fails both conceptual questions and bath design.
2. **Shot peening vs. grit blasting:** Shot peening uses **spherical** shot to create compressive residual stress and improve fatigue life; grit blasting uses **angular** grit to strip scale and roughen for coating adhesion.
3. **PVD vs. CVD temperature limit:** Conventional thermal CVD ($800\text{--}1{,}100\ {}^\circ\text{C}$) softens tempered HSS tools; use PVD ($200\text{--}500\ {}^\circ\text{C}$) for HSS and CVD mainly for cemented carbides.
4. **Hydrogen embrittlement after pickling/plating:** High-strength steels ($\text{UTS} > 1{,}000\ \text{MPa}$) absorb atomic hydrogen during acid pickling or cathodic electroplating and suffer delayed brittle fracture unless baked promptly at $190\text{--}210\ {}^\circ\text{C}$.
5. **Faraday time and valence slips:** Always convert plating time $t$ to **seconds** (since $1\ \text{A} = 1\ \text{C/s}$) and include ion valence $n$ and cathode efficiency $\eta_c$.
6. **Electroless vs. electroplating throwing power:** Electroplating builds thicker deposits on sharp outer corners and thins inside blind holes; electroless plating deposits **uniform thickness** on all wetted surfaces with no external current.
7. **Programmable vs. flexible automation:** Both use computer control, but programmable automation (stand-alone CNC/robots) stops for batch changeover, whereas flexible automation (FMS) runs mixed part styles with near-zero changeover downtime.
8. **Robot accuracy vs. repeatability:** Repeatability ($\pm 3\sigma_{\text{mech}}$) is always **smaller (tighter)** than spatial accuracy ($\frac{1}{2}CR + 3\sigma_{\text{mech}}$).
9. **Checking $\bar{X}$ before $R$:** Always verify the $R$ chart is in statistical control first; an out-of-control $\bar{R}$ invalidates the $\bar{X}$ limits ($\bar{\bar{X}} \pm A_2\bar{R}$).
10. **Plotting $USL/LSL$ on an $\bar{X}$ chart:** Specification limits apply to individual parts ($\sigma$), while $\bar{X}$ limits apply to subgroup means ($\sigma/\sqrt{n}$). Never compare $\bar{X}$ chart control limits directly to $USL/LSL$.
11. **$C_p$ vs. $C_{pk}$ and denominator trap:** $C_p$ uses $6\sigma$ and ignores centering; $C_{pk}$ uses $3\sigma$ to the nearest limit. Also recall Six Sigma's **$3.4\text{ DPMO}$** assumes a $\pm 1.5\sigma$ long-term mean shift ($4.5\sigma$ margin), not $6\sigma$ static tails.
12. **Rounding Kanban containers and unit mismatches:** Always round $N_{\text{kan}}$ **up** ($\lceil \cdot \rceil$) to whole containers, and verify demand rate $D$ and replenishment lead time $L$ share the same time unit (days or hours).

---

## Appendix C. Source index

No textbook PDFs for this course are stored on disk; every textbook reference below is cited by chapter only and printed page numbers were not checked.

| Source | Chapters Used | Sections Fed | Notes |
|---|---|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*** | Ch. 28 (Cleaning & Surface Treatments) | Sections 1.1–1.7, Worked Ex. 1 | Mechanical/chemical cleaning, Faraday electroplating, electroless plating, anodizing, conversion coatings, hot-dipping, PVD/CVD, powder coating |
| **Groover, *Fundamentals of Modern Manufacturing*** | Ch. 35–39 (Automation, Handling, FMS, GT, Lean) | Sections 2.1–2.4, 3.3, Worked Ex. 2, 5 | Automation classes, AGVs, AS/RS, robot resolution/accuracy/repeatability, GT/PFA, FMS, CIM, Kanban, SMED, Little's Law |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*** | Ch. 33–36, 38–39 | Sections 1.1, 1.3–1.7, 2.2, 2.4, 3.2–3.3 | Shot peening Almen intensity, hydrogen embrittlement, thermal spraying (plasma/HVOF), SCARA robotics, Industry 4.0 digital twins |
| **Montgomery, *Introduction to Statistical Quality Control*** | Ch. 5–8 | Sections 3.1–3.2, Worked Ex. 3, 4 | Common vs. assignable causes, Western Electric rules, $\bar{X}/R/p/c$ charts, Table VI constants ($A_2, d_2, D_3, D_4$), $C_p, C_{pk}$, $3.4\text{ DPMO}$ |
