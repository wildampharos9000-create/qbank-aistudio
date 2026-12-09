---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Forming, forging & other processes"
subtopic:
  - "Rolling, extrusion & drawing"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - non-traditional machining classification by energy type
  - ultrasonic machining (USM), water jet (WJM), abrasive water jet (AWJM), and abrasive jet (AJM)
  - sinker EDM and wire-EDM, dielectric fluid, overcut, and electrode wear
  - laser beam machining (LBM), electron beam machining (EBM), and plasma arc cutting (PAC)
  - chemical milling (CHM), maskants, etchants, undercut, and etch factor
  - photochemical machining (PCM), electrochemical machining (ECM), and Faraday's laws
  - electrochemical grinding (ECG) hybrid dissolution-abrasion
  - additive manufacturing workflow (CAD, STL/3MF, slicing, supports, post-processing)
  - staircase cusp height, build anisotropy, and volumetric build rate
  - ISO/ASTM 52900 seven additive manufacturing categories
sources:
  - "Groover, M. P., Fundamentals of Modern Manufacturing, Ch. 26 (Nontraditional Machining and Thermal Cutting Processes) and Ch. 32 (Rapid Prototyping and Additive Manufacturing)"
  - "Kalpakjian, S. and Schmid, S. R., Manufacturing Engineering and Technology, Ch. 20 (Advanced Machining Processes and Nanomanufacturing) and Ch. 27 (Rapid Prototyping and Additive Manufacturing)"
  - "ISO/ASTM 52900 (Additive manufacturing — General principles — Fundamentals and vocabulary)"
tags:
  - manufacturing
  - non-traditional-machining
  - edm
  - ecm
  - additive-manufacturing
  - 3d-printing
needs:
  - "[[Production Systems and Process Selection]]"
  - "[[Machine tools & operations]]"
---

# Non-traditional machining and additive manufacturing

> [!abstract] Overview
> - **Section 1** covers non-traditional machining (NTM) selection logic: energy classification, electrical conductivity constraints, material removal rate versus surface finish, and heat-affected zones.
> - **Section 2** covers mechanical NTM: Ultrasonic Machining (USM), Water Jet Machining (WJM), Abrasive Water Jet Machining (AWJM), and Abrasive Jet Machining (AJM).
> - **Section 3** covers thermal NTM: sinker and wire Electrical Discharge Machining (EDM/WEDM), Laser Beam Machining (LBM), Electron Beam Machining (EBM), and Plasma Arc Cutting (PAC) (Worked Example 2).
> - **Section 4** covers chemical and electrochemical NTM: Chemical Milling (CHM), Photochemical Machining (PCM), Electrochemical Machining (ECM) using Faraday's laws, and Electrochemical Grinding (ECG) (Worked Examples 1 and 3).
> - **Section 5** covers additive manufacturing (AM): the CAD-to-part digital workflow, staircase geometry, anisotropy, all seven ISO/ASTM 52900 process categories, post-processing, and build-time calculations (Worked Example 4).
> - **Section 6 and Appendices** provide folded self-checks, the 3-Minute Solving Guide, Formula Sheet, Board Traps, and Source Index.

**Sources.** Process physics, classifications, and analytical relations follow Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Chapters 26 and 32) and Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Chapters 20 and 27), cited by chapter because edition pagination varies. Additive manufacturing category names and definitions follow ISO/ASTM 52900.

**How to read this pack.** Sections 1, 2, and 5.3–5.4 are descriptive and appear on the board as process-selection, mechanism, and terminology questions. Sections 3, 4, and 5.1–5.2 pair mechanism diagrams with the Faraday's-law, spark-erosion, etch-factor, staircase-cusp, and build-time calculations summarized in the Board-Exam Solving Guide.

**Assumed background.** Process selection and tolerance-cost trade-offs in [[Production Systems and Process Selection]], engineering alloy and ceramic properties in [[Engineering Materials and Corrosion]], and conventional machining mechanics in [[Machine Shop Theory Overview|Machine Shop Theory]] and [[Machine tools & operations]].

---

## 1. Non-traditional machining classification and selection

### 1.1 Why non-traditional processes replace conventional cutting

Conventional machining (turning, milling, drilling, grinding) removes material mechanically by forcing a sharp, hard wedge-shaped tool through the workpiece to induce plastic shear. That mechanism fails or becomes uneconomical when the workpiece is **too hard or brittle** (carbides, hardened tool steels above $60\ \text{HRC}$, technical ceramics), **too thin or flexible** to resist clamping and cutting forces without buckling, or requires **deep micro-holes, sharp internal corners, or burr-free pockets** that rotary cutters cannot reach *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*.

> [!info] Non-traditional machining (NTM)
> **Non-traditional machining** removes material without relying on a conventional sharp solid cutting edge inducing bulk plastic shear; instead, it applies mechanical impact/erosion, thermal melting/vaporization, chemical dissolution, or electrochemical anodic dissolution.
>
> *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*

Because most NTM processes exert negligible or zero mechanical contact force, tool hardness no longer needs to exceed workpiece hardness. A soft brass wire cuts tungsten carbide in Wire-EDM, and a copper cathode shapes hardened nickel superalloy in ECM, because removal rate depends on **melting point, thermal conductivity, electrochemical valence, or fracture toughness** rather than shear strength *(Groover, Ch. 26)*.

> [!tip] Quick fact
> - **Zero mechanical contact force** characterizes EDM, LBM, EBM, PAC, CHM, PCM, and ECM. These processes machine fragile honeycombs, thin foils, and slender walls without clamping distortion.
> - **Workpiece hardness does not restrict** EDM, ECM, USM, or AWJM; hardened tool steels ($> 60\ \text{HRC}$) cut at the same rate as annealed stock in EDM and ECM.
> - **Electrically non-conductive ceramics, glass, and composites** cannot be cut by EDM, ECM, ECG, or PAC; select USM, WJM/AWJM, AJM, LBM, or CHM instead.

### 1.2 Classification by energy form and process capability

Engineering textbooks group NTM into four energy families: **mechanical**, **thermal**, **chemical**, and **electrochemical** *(Groover, Ch. 26)*. When choosing a process for a shop problem or board MCQ, filter candidates first by **workpiece electrical conductivity**, second by whether a **heat-affected zone (HAZ)** or micro-cracked recast layer is permissible, and third by required **material removal rate (MRR)** and surface roughness $R_a$.

![[d4b-7-ntm-classification.png|560]]
*Fig. 1. (a) NTM taxonomy grouped by primary energy source and material constraints; (b) typical MRR versus surface roughness $R_a$ trade-off across NTM processes. Data ranges from Groover, Ch. 26.*

| Process | Energy Family | Conductive Workpiece Required? | Typical MRR ($\text{mm}^3/\text{min}$) | Typical $R_a$ ($\mu\text{m}$) | Thermal Damage (HAZ / Recast) | Primary Limitation |
|---|---|---|---|---|---|---|
| **USM** | Mechanical | No | $50\text{–}300$ | $0.4\text{–}1.5$ | None | Soft ductile metals absorb impact; slow tool wear |
| **WJM** | Mechanical | No | Fast linear cut | Smooth sheared edge | None | Soft non-metals only (plastics, rubber, food) |
| **AWJM** | Mechanical | No | $500\text{–}2,000$ | $1.5\text{–}6.0$ | None | Kerf taper on thick plate; garnet abrasive cost |
| **AJM** | Mechanical | No | $5\text{–}30$ | $0.2\text{–}1.2$ | None | Abrasive embeds in soft metals; stray overspray |
| **EDM / WEDM** | Thermal | **Yes** | $10\text{–}800$ | $0.4\text{–}6.0$ | **Yes** (recast + HAZ) | Slow; electrode wear (sinker); conductive only |
| **LBM** | Thermal | No | $5\text{–}100$ | $0.8\text{–}3.2$ | **Yes** (narrow HAZ) | Reflective Cu/Al; kerf taper; thin sections |
| **EBM** | Thermal | No | $1\text{–}15$ | $0.4\text{–}1.5$ | **Yes** (very thin) | **High vacuum** chamber required; X-ray hazard |
| **PAC** | Thermal | **Yes** | $10,000\text{–}100,000$ | $6.0\text{–}25$ | **Yes** (wide HAZ) | Wide kerf, bevelled edge, noisy arc/fumes |
| **CHM** | Chemical | No | $100\text{–}600$ (shallow) | $1.0\text{–}4.0$ | None | Shallow depth ($< 12\ \text{mm}$); lateral undercut |
| **PCM** | Chemical | No | Thin sheet only | $0.5\text{–}2.0$ | None | Thin stock ($\le 1.5\ \text{mm}$); chemical disposal |
| **ECM** | Electrochemical | **Yes** | $500\text{–}3,000$ | $0.2\text{–}1.2$ | None (**no HAZ**) | Conductive only; costly tooling; sludge disposal |
| **ECG** | Hybrid (ECM + Mech.) | **Yes** | $200\text{–}1,500$ | $0.2\text{–}0.8$ | None | Flat/form grinding geometry; corrosive fluid |

> [!tip] Quick fact
> - **Highest MRR among NTM:** Plasma Arc Cutting (PAC) for plate severing, followed by Electrochemical Machining (ECM) for 3D cavities.
> - **Zero tool wear:** ECM (the cathode never touches the anode and experiences no spark erosion) and Wire-EDM in practice (the wire erodes, yet fresh wire feeds continuously from a spool so dimensional wear compensation is zero).
> - **No HAZ + electrically non-conductive:** Choose mechanical (USM, AWJM, WJM, AJM) or chemical (CHM, PCM) processes.

---

## 2. Mechanical non-traditional machining

Mechanical NTM processes remove material by **kinetic impact of abrasive particles or high-velocity fluid jets** rather than a rigid cutting tooth. Because no melting or electrical discharge occurs, every mechanical NTM process produces **zero thermal damage, zero recast layer, and zero HAZ**, making them valuable for heat-sensitive alloys, laminated composites, and brittle ceramics *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*.

![[d4b-7-mechanical-ntm.png|560]]
*Fig. 2. Operating schematics of the four mechanical NTM processes: (a) Ultrasonic Machining, (b) Water Jet Machining, (c) Abrasive Water Jet Machining, and (d) Abrasive Jet Machining. Adapted from Groover, Ch. 26, and Kalpakjian & Schmid, Ch. 20.*

### 2.1 Ultrasonic machining (USM)

In **Ultrasonic Machining**, a magnetostrictive or piezoelectric transducer converts high-frequency electrical power ($\sim 20\ \text{kHz}$) into low-amplitude mechanical oscillation ($0.015\text{–}0.075\ \text{mm}$). A tapered **horn (sonotrode)** amplifies this vertical stroke and drives a shaped soft-steel or brass tool tip into a flowing water slurry containing fine hard abrasives—most commonly **boron carbide ($\text{B}_4\text{C}$)**, **silicon carbide ($\text{SiC}$)**, or **alumina ($\text{Al}_2\text{O}_3$)** *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*.

The vibrating tool never machines by direct rubbing; instead, it hammers the abrasive grains across a small gap into the workpiece surface, knocking out microscopic brittle chips while the circulating slurry carries debris away and cools the zone. USM excels on **hard, brittle, and electrically non-conductive materials** such as glass, quartz, alumina ceramics, silicon wafers, and carbides, yet fails on soft ductile metals because the grains embed or plastically dent the surface without fracturing chips.

### 2.2 Water jet machining (WJM) and abrasive water jet machining (AWJM)

**Water Jet Machining (WJM)**—also termed hydrodynamic machining—pressurizes filtered water to **$200\text{–}400\ \text{MPa}$ ($30,000\text{–}60,000\ \text{psi}$)** using an intensifier pump and forces it through a **$0.1\text{–}0.4\ \text{mm}$ sapphire or diamond orifice** to create a coherent jet traveling up to **$900\ \text{m/s}$** *(Groover, Ch. 26)*. Pure water jets slice cleanly through **soft non-metallic materials** (rubber, plastics, leather, cardboard, textiles, foam, fiberglass, and frozen food) with narrow kerf ($0.15\text{–}0.5\ \text{mm}$) and no wetting/crushing damage, yet cannot cut metals efficiently.

To cut metals, stone, glass, and thick aerospace composites, **Abrasive Water Jet Machining (AWJM)** routes the high-velocity water stream through a **mixing chamber** downstream of the jewel orifice, where Venturi suction draws **garnet** (most common), alumina, or silicon carbide grit into a wear-resistant **tungsten carbide or boron carbide focusing tube** *(Kalpakjian & Schmid, Ch. 20)*. The water accelerates the abrasive particles, which erode titanium, Inconel, stainless steel, armor plate, and carbon-fiber laminates without introducing a HAZ, warping, or work hardening. Because the jet loses energy as it penetrates deep plate, AWJM produces slight **kerf taper** (wider at top entry, narrower at bottom exit) and lag striation marks unless the head tilts dynamically to compensate.

### 2.3 Abrasive jet machining (AJM)

**Abrasive Jet Machining** uses dry compressed air, nitrogen, or $\text{CO}_2$ at modest pressures ($0.2\text{–}1.4\ \text{MPa}$) to propel **$10\text{–}50\ \mu\text{m}$** abrasive powder through a small tungsten carbide or sapphire nozzle at **$150\text{–}300\ \text{m/s}$** across a stand-off distance (SOD) of $1\text{–}10\ \text{mm}$ *(Groover, Ch. 26)*. Unlike AWJM, AJM does not cut thick plates; its dispersed conical stream is used for **deburring precision parts, frosting glass, stripping coatings, trimming electronic resistors, and cutting thin brittle wafers** without thermal shock. Like USM, AJM is unsuited to soft ductile alloys because grit embeds in the surface.

> [!tip] Quick fact
> - **USM abrasives:** $\text{B}_4\text{C}$ (fastest on carbides/ceramics), $\text{SiC}$, and $\text{Al}_2\text{O}_3$ in water slurry at $\sim 20\ \text{kHz}$.
> - **WJM vs. AWJM:** Pure WJM ($200\text{–}400\ \text{MPa}$) cuts soft non-metals; adding **garnet** downstream of the jewel orifice in a focusing tube turns it into AWJM for metals, stone, and composites.
> - **AJM carrier medium:** Dry gas ($0.2\text{–}1.4\ \text{MPa}$) + fine powder for surface etching, deburring, and thin brittle cuts.

---

## 3. Thermal non-traditional machining

Thermal NTM processes concentrate intense thermal energy onto a microscopic spot to **melt and vaporize** material locally. Because heat conducts into the surrounding substrate, every thermal NTM cut creates a thin **Heat-Affected Zone (HAZ)** and, in melt-based processes, a thin resolidified **recast (white) layer** containing tensile residual stresses and micro-cracks *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*.

![[d4b-7-thermal-ntm.png|560]]
*Fig. 3. Thermal NTM process schematics: (a) sinker EDM spark gap and recast layer, (b) Wire-EDM continuous spool feed, (c) ambient LBM versus vacuum EBM, and (d) Plasma Arc Cutting torch. Adapted from Groover, Ch. 26, and Kalpakjian & Schmid, Ch. 20.*

### 3.1 Electrical discharge machining (sinker EDM and wire-EDM)

> [!info] Electrical discharge machining (EDM)
> **EDM** removes metal via a rapid series of controlled discrete electrical sparks ($10^3\text{–}10^6\ \text{Hz}$) jumping across a narrow **$0.01\text{–}0.10\ \text{mm}$ spark gap** between a shaped tool electrode and a conductive workpiece submerged in a liquid **dielectric**. Each spark heats a microscopic spot to $8,000\text{–}12,000\ ^\circ\text{C}$, melting and vaporizing a tiny crater whose debris is flushed away when the plasma bubble collapses.
>
> *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*

Both **sinker (ram) EDM** and **Wire-EDM (WEDM)** require the workpiece to be **electrically conductive** (metals, graphite, or conductive ceramics such as $\text{SiC}$/$\text{TiB}_2$). The dielectric fluid serves four distinct functions: (1) electrically insulating the gap until breakdown voltage ($50\text{–}400\ \text{V}$) is reached, (2) confining the plasma channel to keep current density high, (3) cooling the electrode and workpiece, and (4) flushing eroded metal particles from the gap *(Kalpakjian & Schmid, Ch. 20)*.

| Feature | Sinker (Die-Sinking) EDM | Wire-EDM (WEDM) |
|---|---|---|
| **Tool electrode** | Shaped 3D block (**graphite**, Cu, Cu-W, brass) | Continuously fed wire ($d_w = 0.05\text{–}0.30\ \text{mm}$, **brass** or coated Cu) |
| **Dielectric fluid** | **Hydrocarbon oil / kerosene** | **Deionized (DI) water** (low conductivity, high cooling) |
| **Tool wear handling** | Electrode wears; requires roughing + finishing electrodes | Wire wears, **but continuous spool feed eliminates wear offset** |
| **Geometry produced** | Blind 3D cavities, forging dies, injection molds | Through-cuts, tapered profiles, extrusion dies, punches |
| **Gap & cut size** | Cavity $= \text{electrode} + 2\delta_{\text{gap}}$ (overcut) | Kerf width $w_k = d_w + 2\delta_{\text{gap}}$ |

In **sinker EDM**, the tool is normally set to **reverse polarity** (tool positive $+$, workpiece negative $-$) for long-pulse roughing with graphite to minimize electrode wear, or straight polarity (tool $-$, workpiece $+$) for fine finishing; always check the machine builder's polarity convention *(Groover, Ch. 26)*. Because the spark jumps across the radial **spark gap (overcut)** $\delta_{\text{gap}}$ on every face, the tool electrode must be made undersize by $2\delta_{\text{gap}}$ across any cavity width or diameter:

$$L_{\text{electrode}} = L_{\text{cavity}} - 2\delta_{\text{gap}}$$

For **Wire-EDM**, a single pass cuts a slot whose **kerf width** $w_k$ equals the wire diameter $d_w$ plus twice the radial spark gap:

$$w_k = d_w + 2\delta_{\text{gap}}$$

**Governing MRR and machining time equations.** Groover (Ch. 26) correlates sinker-EDM volumetric material removal rate from discharge current $I$ ($\text{A}$) and workpiece melting temperature $T_m$ ($^\circ\text{C}$ in SI, or $^\circ\text{F}$ in US customary units):[^edm-units]

$$MRR_{\text{EDM}} = \frac{664 \, I}{T_m^{1.23}} \quad \left(\text{mm}^3/\text{s},\ \text{with } T_m \text{ in } ^\circ\text{C}\right)$$

$$MRR_{\text{EDM, US}} = \frac{5.08 \, I}{T_m^{1.23}} \quad \left(\text{in}^3/\text{min},\ \text{with } T_m \text{ in } ^\circ\text{F}\right)$$

Alternatively, when pulse energy $E_p = V_d I_d t_{\text{on}}$ and pulse frequency $f_p$ (or crater volume $V_c$) are specified, $MRR = f_p V_c = \eta_{\text{EDM}} V_d I_d D_c / u_m$, where $D_c = t_{\text{on}}/(t_{\text{on}} + t_{\text{off}})$ is duty cycle and $u_m$ is specific melting/vaporization energy. Cavity machining time is $t_m = V_{\text{cavity}} / MRR$, and Wire-EDM cutting time along perimeter $L_{\text{cut}}$ in plate thickness $t$ at area cutting rate $R_A$ ($\text{mm}^2/\text{min}$) is $t_m = L_{\text{cut}} / v_f = (L_{\text{cut}} \, t) / R_A$.

> [!example] Worked Example 2. Sinker EDM and Wire-EDM Sizing and Time (Groover, Ch. 26 Formulation)
> **(a)** A blind rectangular mold cavity $40.00\text{ mm} \times 30.00\text{ mm}$ and $15.0\text{ mm}$ deep is machined by sinker EDM into hardened AISI D2 tool steel ($T_m = 1420\ ^\circ\text{C}$) at average discharge current $I = 25\ \text{A}$ and radial overcut $\delta_{\text{gap}} = 0.04\text{ mm}$. Find the required tool electrode dimensions, theoretical MRR, and machining time.
> **(b)** A $180\text{ mm}$ perimeter punch profile is cut from $30\text{ mm}$ thick steel plate by Wire-EDM using a $0.25\text{ mm}$ brass wire, radial spark gap $\delta_{\text{gap}} = 0.025\text{ mm}$, and area cutting rate $R_A = 120\ \text{mm}^2/\text{min}$. Find the kerf width and cutting time.
>
> **Basis.** Steady-state Groover SI correlation ($K = 664$ with $T_m$ in $^\circ\text{C}$); uniform radial overcut around cavity walls and wire.
>
> **Step 1. Tool electrode cross-section (sinker EDM).**
> $$L_{\text{elec}} = L_{\text{cav}} - 2\delta_{\text{gap}} = 40.00 - 2(0.04) = 39.92\text{ mm}$$
> $$W_{\text{elec}} = W_{\text{cav}} - 2\delta_{\text{gap}} = 30.00 - 2(0.04) = 29.92\text{ mm}$$
>
> **Step 2. Sinker EDM removal rate and cavity machining time.**
> $$MRR = \frac{664 \, I}{T_m^{1.23}} = \frac{664(25)}{1420^{1.23}} = \frac{16,600}{7,538.9} = 2.202\text{ mm}^3/\text{s} = 132.1\text{ mm}^3/\text{min}$$
> $$V_{\text{cav}} = (40.00\text{ mm})(30.00\text{ mm})(15.0\text{ mm}) = 18,000\text{ mm}^3$$
> $$t_m = \frac{V_{\text{cav}}}{MRR} = \frac{18,000\text{ mm}^3}{132.1\text{ mm}^3/\text{min}} = 136.3\text{ min} \approx 2.27\text{ h}$$
>
> **Step 3. Wire-EDM kerf width, linear speed, and cut time.**
> $$w_k = d_w + 2\delta_{\text{gap}} = 0.25\text{ mm} + 2(0.025\text{ mm}) = 0.300\text{ mm}$$
> $$v_f = \frac{R_A}{t} = \frac{120\text{ mm}^2/\text{min}}{30\text{ mm}} = 4.00\text{ mm/min}$$
> $$t_{\text{wire}} = \frac{L_{\text{cut}}}{v_f} = \frac{180\text{ mm}}{4.00\text{ mm/min}} = 45.0\text{ min}$$
>
> > [!success] Answer
> > **(a)** Electrode $= 39.92\text{ mm} \times 29.92\text{ mm}$, $MRR = 2.20\text{ mm}^3/\text{s}$ ($132.1\text{ mm}^3/\text{min}$), $t_m = 136.3\text{ min}$ ($2.27\text{ h}$). **(b)** Kerf width $w_k = 0.300\text{ mm}$, cutting time $t_{\text{wire}} = 45.0\text{ min}$.

### 3.2 Laser beam machining (LBM) and electron beam machining (EBM)

**Laser Beam Machining (LBM)** focuses a coherent monochromatic light beam ($\text{CO}_2$ at $10.6\ \mu\text{m}$, fiber/Nd:YAG at $1.06\ \mu\text{m}$, or UV excimer) through optical lenses onto a $0.05\text{–}0.3\ \text{mm}$ spot in **ambient air** *(Groover, Ch. 26)*. A coaxial **assist gas** clears molten droplets from the kerf: **oxygen ($\text{O}_2$)** reacts exothermically with mild steel to boost cutting speed, while inert **nitrogen ($\text{N}_2$) or argon** prevents oxidation on stainless steel and titanium. LBM cuts both metals and non-metals (wood, acrylic, ceramics, cloth), though highly reflective metals such as copper and aluminum reflect long-wavelength $\text{CO}_2$ beams and cut much better with $1.06\ \mu\text{m}$ fiber lasers.

**Electron Beam Machining (EBM)** accelerates electrons from a heated tungsten cathode through $50\text{–}150\ \text{kV}$ to $50\text{–}80\%$ of the speed of light and focuses them with electromagnetic lenses onto the workpiece. Impact converts kinetic energy directly into heat *(Kalpakjian & Schmid, Ch. 20)*. Unlike LBM, EBM **must operate inside a high-vacuum chamber ($10^{-4}\text{ to }10^{-5}\ \text{Torr}$)** so air molecules do not scatter the electron beam and destroy its energy density. The vacuum requirement limits workpiece size and adds pump-down cycle time, plus high-energy electron deceleration emits **X-rays** requiring lead shielding. In return, EBM drills **ultra-fine, high-aspect-ratio micro-holes** (down to $\sim 25\ \mu\text{m}$, depth-to-diameter $> 10:1$) in turbine cooling passages, fuel injector nozzles, and spinnerets across both metals and ceramics.

### 3.3 Plasma arc cutting (PAC)

**Plasma Arc Cutting (PAC)** forces a gas ($\text{N}_2$, $\text{O}_2$, compressed air, or $\text{Ar-H}_2$) through a narrow copper nozzle around a central tungsten or hafnium cathode, creating a constricted transferred DC arc heated to **$10,000\text{–}28,000\ ^\circ\text{C}$ ($18,000\text{–}50,000\ ^\circ\text{F}$)** *(Groover, Ch. 26)*. The ionized plasma jet melts and blows metal out of the kerf at high speed. Whereas conventional oxy-fuel cutting relies on iron oxidation and fails on stainless steel or aluminum (whose refractory oxides do not melt and flow), **PAC cuts any electrically conductive metal**—carbon steel, stainless steel, aluminum, copper, and cast iron—at thicknesses up to $150\ \text{mm}$. Its trade-offs are the widest kerf, coarsest edge bevel, and widest HAZ among thermal NTM methods.

> [!tip] Quick fact
> - **EDM conductivity rule:** Both sinker EDM and Wire-EDM require an electrically conductive workpiece; hydrocarbon oil is used in sinker EDM, and **deionized water** in Wire-EDM.
> - **LBM vs. EBM:** LBM runs in ambient air with optical lenses and assist gas; EBM requires a **$10^{-4}\text{–}10^{-5}\ \text{Torr}$ vacuum** and magnetic lenses, and generates X-rays.
> - **PAC vs. oxy-fuel:** Oxy-fuel cuts carbon/low-alloy steel only; PAC cuts **any conductive metal** (stainless steel, Al, Cu, carbon steel).

---

## 4. Chemical and electrochemical machining

Chemical and electrochemical NTM remove atoms by **chemical reaction or electrolytic dissolution** rather than mechanical shear or melting. Consequently, neither family introduces mechanical cutting forces, thermal HAZ, recast layers, or residual stresses *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*.

![[d4b-7-chemical-ecm.png|560]]
*Fig. 4. Chemical and electrochemical NTM: (a) Chemical Milling maskant, depth $d$, and lateral undercut $u$; (b) Electrochemical Machining reverse-plating cell; (c) Electrochemical Grinding hybrid wheel. Adapted from Groover, Ch. 26, and Kalpakjian & Schmid, Ch. 20.*

### 4.1 Chemical milling (CHM) and photochemical machining (PCM)

**Chemical Milling (CHM)** removes shallow layers ($d$ typically $< 12\ \text{mm}$) over large areas by immersing a selectively masked workpiece in a heated chemical etchant—commonly sodium hydroxide ($\text{NaOH}$) for aluminum, hydrochloric/nitric acids for steel, and hydrofluoric-nitric acid ($\text{HF-HNO}_3$) for titanium *(Groover, Ch. 26)*. Unetched areas are protected by **maskants** (cut-and-peel neoprene or isoprene elastomers for large aerospace wing skins, screen-printed inks, or photoresists).

Because the liquid etchant attacks exposed metal in all directions (**isotropic etching**), it cuts laterally beneath the maskant edge by an **undercut** distance $u$ while cutting downward to depth $d$. This geometry defines the **etch factor ($EF$)**:

> [!info] Etch factor ($EF$)
> The **etch factor** is the ratio of cut depth $d$ to lateral undercut $u$ beneath the maskant edge:
>
> $$EF = \frac{d}{u}$$
>
> Typical industrial values are $EF \approx 1.0\text{ to }3.0$ (purely isotropic etching gives $EF = 1.0$). *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*

To hold a final pocket width or hole diameter $L_{\text{final}}$ after etching to depth $d$ at etch rate $v_e = d/t_m$, the maskant opening must be **undersized by $2u$**:

$$L_{\text{mask}} = L_{\text{final}} - 2u = L_{\text{final}} - \frac{2d}{EF}$$

CHM is widely used for **step-milling and weight reduction of large aircraft fuselage/wing skins** and chemically tapering sheets, though thick high-strength steels and titanium risk **hydrogen embrittlement** from acid pickling.

**Photochemical Machining (PCM / Photoetching)** adapts CHM to **thin sheet and foil ($0.01\text{–}1.5\text{ mm}$)** by coating the cleaned sheet with UV-sensitive **photoresist**, exposing it through a high-resolution photographic photomask, developing away the unmasked pattern, and spraying etchant from both top and bottom *(Kalpakjian & Schmid, Ch. 20)*. Double-sided spraying yields crisp, **burr-free, zero-stress** parts such as IC lead frames, shadow masks, micro-sieves, encoder disks, and precision shims without expensive blanking dies.

> [!example] Worked Example 3. Chemical Milling Etch Time and Maskant Sizing
> A $6.0\text{ mm}$ thick 2024 aluminum aerospace skin panel requires a rectangular weight-reduction pocket measuring $80.0\text{ mm} \times 50.0\text{ mm}$ and depth $d = 3.2\text{ mm}$. Using an alkaline $\text{NaOH}$ etchant with vertical etch rate $v_e = 0.040\text{ mm/min}$ and etch factor $EF = 1.60$, calculate the etching time, lateral undercut, required maskant opening dimensions, and remaining web thickness.
>
> **Basis.** Steady etch rate $v_e$ and uniform etch factor $EF = d/u$ around the perimeter.
>
> **Step 1. Immersion etching time.**
> $$t_m = \frac{d}{v_e} = \frac{3.2\text{ mm}}{0.040\text{ mm/min}} = 80.0\text{ min}$$
>
> **Step 2. Lateral undercut beneath maskant edge.**
> $$u = \frac{d}{EF} = \frac{3.2\text{ mm}}{1.60} = 2.00\text{ mm}$$
>
> **Step 3. Maskant opening dimensions (undersized by $2u$).**
> $$L_{\text{mask}} = L_{\text{final}} - 2u = 80.0 - 2(2.00) = 76.0\text{ mm}$$
> $$W_{\text{mask}} = W_{\text{final}} - 2u = 50.0 - 2(2.00) = 46.0\text{ mm}$$
>
> **Step 4. Remaining wall thickness.**
> $$t_{\text{rem}} = t_0 - d = 6.0\text{ mm} - 3.2\text{ mm} = 2.8\text{ mm}$$
>
> > [!success] Answer
> > Etch time $t_m = 80.0\text{ min}$; undercut $u = 2.00\text{ mm}$; cut the maskant opening to $76.0\text{ mm} \times 46.0\text{ mm}$; remaining web thickness $= 2.8\text{ mm}$.

### 4.2 Electrochemical machining (ECM) and Faraday's laws

**Electrochemical Machining (ECM)** operates on **reverse electroplating** *(Groover, Ch. 26)*. The **workpiece is connected as the anode ($+$)** and the shaped conductive tool is connected as the **cathode ($-$)** across a low-voltage DC power supply ($5\text{–}25\ \text{V}$) delivering very high currents ($500\text{–}40,000\ \text{A}$). A neutral salt **electrolyte**—typically aqueous $\text{NaCl}$ or $\text{NaNO}_3$—is pumped at high pressure ($0.5\text{–}2.0\ \text{MPa}$) through the narrow interelectrode gap $h$ ($0.1\text{–}0.75\ \text{mm}$).

Under the applied electric field, metal atoms on the anodic workpiece oxidize into positive ions ($\text{M} \to \text{M}^{z+} + z e^-$) and dissolve into the flowing electrolyte, where they precipitate as insoluble **metal hydroxide sludge** ($\text{M(OH)}_z$) rather than plating onto the cathode, while hydrogen gas evolves harmlessly at the cathode. Because no sparks jump and the cathode never touches the workpiece, ECM exhibits **theoretically zero tool wear**, **zero HAZ**, **zero burrs**, and fine surface finishes ($R_a \approx 0.2\text{–}1.2\ \mu\text{m}$) independent of workpiece hardness *(Kalpakjian & Schmid, Ch. 20)*.

**Faraday's Laws of Electrolysis for ECM.** Mass dissolved $m$ is proportional to total charge $Q = I t$ and chemical equivalent weight $A_w / z$:

$$m = \frac{I \, t \, A_w}{z \, F}$$

Dividing by density $\rho$ and time $t$ (and multiplying by current efficiency $\eta_c$, typically $0.85\text{–}1.00$ when oxygen evolution or passive films consume part of the current) gives volumetric **Material Removal Rate ($MRR$)** and **specific removal rate ($C_{\text{ECM}}$)**:

$$C_{\text{ECM}} = \frac{A_w}{\rho \, z \, F}, \qquad MRR_{\text{ECM}} = \eta_c \, C_{\text{ECM}} \, I = \eta_c \frac{I \, A_w}{\rho \, z \, F}$$

where $A_w$ is atomic weight ($\text{g/mol}$), $z$ is dissolution valence (electrons lost per atom), $\rho$ is density ($\text{g/mm}^3$ or $\text{g/cm}^3$), and $F = 96,485\ \text{C/mol}$ (Faraday's constant, $\text{A}\cdot\text{s/mol}$). For an alloy containing weight fractions $w_i$ of elements with atomic weight $A_{w,i}$ and valence $z_i$, the effective specific removal rate uses the weighted equivalent *(Groover, Ch. 26)*:

$$C_{\text{ECM, alloy}} = \frac{1}{\rho_{\text{alloy}} \, F \sum_i \left(\dfrac{w_i \, z_i}{A_{w,i}}\right)}$$

By Ohm's law across frontal gap $h$, current density $J = I / A_{\text{tool}}$ depends on electrolyte conductivity $\kappa$, applied voltage $V$, and electrode overpotential $\Delta V$ (typically $1\text{–}3\ \text{V}$):

$$J = \frac{\kappa \, (V - \Delta V)}{h}, \qquad f_r = \frac{MRR_{\text{ECM}}}{A_{\text{tool}}} = \eta_c \, C_{\text{ECM}} \, J = \frac{\eta_c \, C_{\text{ECM}} \, \kappa \, (V - \Delta V)}{h}$$

where $f_r$ is the **equilibrium tool feed rate** (linear penetration speed into the workpiece). Notice that ECM automatically self-regulates the gap: if feed rate $f_r$ is too slow, $h$ widens until $J$ drops to match $f_r$; if $f_r$ exceeds the maximum dissolution speed, the cathode short-circuits against the anode.

> [!example] Worked Example 1. ECM Faraday's Law MRR, Feed Rate, and Machining Time
> A square through-hole $25.0\text{ mm} \times 25.0\text{ mm}$ is trepanned through a $20.0\text{ mm}$ thick pure **nickel** plate ($A_w = 58.69\text{ g/mol}$, valence $z = 2$, density $\rho = 8.90\text{ g/cm}^3$) using ECM. Applied voltage is $V = 12.0\text{ V}$ with total overpotential $\Delta V = 1.5\text{ V}$, electrolyte conductivity $\kappa = 0.12\ (\Omega\cdot\text{cm})^{-1}$, equilibrium frontal gap $h = 0.25\text{ mm}$, and current efficiency $\eta_c = 90\%$. Using $F = 96,485\ \text{C/mol}$, determine (a) current density and total current, (b) specific removal rate and actual MRR, and (c) equilibrium feed rate and machining time.
>
> **Basis.** Steady-state frontal gap $h$ over full square face $A_{\text{tool}} = 25.0^2 = 625\text{ mm}^2$; $\rho = 8.90\text{ g/cm}^3 = 0.00890\text{ g/mm}^3$; $\kappa = 0.12\ (\Omega\cdot\text{cm})^{-1} = 0.012\ (\Omega\cdot\text{mm})^{-1}$.
>
> **Step 1. Current density $J$ and total current $I$.**
> $$J = \frac{\kappa (V - \Delta V)}{h} = \frac{0.012\ (\Omega\cdot\text{mm})^{-1} (12.0 - 1.5)\ \text{V}}{0.25\text{ mm}} = 0.5040\text{ A/mm}^2\ (50.40\text{ A/cm}^2)$$
> $$I = J \, A_{\text{tool}} = (0.5040\text{ A/mm}^2)(625\text{ mm}^2) = 315.0\text{ A}$$
>
> **Step 2. Specific removal rate $C_{\text{ECM}}$ and actual $MRR$.**
> $$C_{\text{ECM}} = \frac{A_w}{\rho \, z \, F} = \frac{58.69\text{ g/mol}}{(0.00890\text{ g/mm}^3)(2)(96,485\text{ A}\cdot\text{s/mol})} = 0.03417\text{ mm}^3/(\text{A}\cdot\text{s})$$
> $$MRR = \eta_c \, C_{\text{ECM}} \, I = (0.90)(0.03417\text{ mm}^3/(\text{A}\cdot\text{s}))(315.0\text{ A}) = 9.688\text{ mm}^3/\text{s} = 581.3\text{ mm}^3/\text{min}$$
>
> **Step 3. Equilibrium feed rate $f_r$ and machining time $t_m$.**
> $$f_r = \frac{MRR}{A_{\text{tool}}} = \frac{9.688\text{ mm}^3/\text{s}}{625\text{ mm}^2} = 0.01550\text{ mm/s} = 0.930\text{ mm/min}$$
> $$t_m = \frac{\text{depth}}{f_r} = \frac{20.0\text{ mm}}{0.930\text{ mm/min}} = 21.5\text{ min}$$
>
> > [!success] Answer
> > **(a)** $J = 0.504\text{ A/mm}^2$, $I = 315\text{ A}$. **(b)** $C_{\text{ECM}} = 0.03417\text{ mm}^3/(\text{A}\cdot\text{s})$, $MRR = 9.69\text{ mm}^3/\text{s}$ ($581.3\text{ mm}^3/\text{min}$). **(c)** $f_r = 0.930\text{ mm/min}$, $t_m = 21.5\text{ min}$.

### 4.3 Electrochemical grinding (ECG)

**Electrochemical Grinding (ECG)** combines ECM with mechanical abrasion using a rotating **conductive metal-bonded grinding wheel** (usually diamond or $\text{Al}_2\text{O}_3$ abrasive held in a bronze or nickel matrix) connected as the cathode ($-$) against the conductive anode workpiece ($+$) *(Groover, Ch. 26; Kalpakjian & Schmid, Ch. 20)*. Protruding non-conductive abrasive grains maintain the interelectrode gap and continuously wipe away the insulating passive oxide film so anodic dissolution proceeds rapidly. Approximately **$90\%$ of material removal is electrochemical** and only **$10\%$ is mechanical grinding**. Because mechanical wheel forces are tiny, ECG produces **burr-free, stress-free, zero-burn finishes** with minimal wheel wear on cemented tungsten carbide cutting tools, delicate stainless-steel honeycomb cores, and hypodermic needles.

> [!tip] Quick fact
> - **ECM polarity:** Workpiece is **anode ($+$)**; shaped tool is **cathode ($-$)**. Remember "Anode dissolves Away."
> - **Why no plating on ECM cathode:** High electrolyte flow precipitates dissolved ions as hydroxide sludge and sweeps them out of the gap.
> - **ECG split:** Roughly **90% electrochemical dissolution** and **10% mechanical abrasion**. This split keeps wheel wear low and leaves carbides and thin-walled tubes free of burrs.

---

## 5. Additive manufacturing and ISO/ASTM 52900 categories

Conventional subtractive machining starts with a solid block and cuts waste away; **Additive Manufacturing (AM)** builds three-dimensional parts directly from digital data by **joining material layer upon layer** *(ISO/ASTM 52900; Groover, Ch. 32)*. Eliminating custom hard molds and fixture constraints unlocks internal cooling channels, topology-optimized lattices, part consolidation (combining dozens of brazed parts into one monolithic assembly), and economical batch sizes down to one unit.

### 5.1 Digital-to-part workflow and file formats

Every AM process follows the same six-stage digital chain from CAD geometry to finished component *(Groover, Ch. 32; Kalpakjian & Schmid, Ch. 27)*:

1. **3D CAD modeling:** Build a watertight (manifold) solid model.
2. **Tessellation (`STL` or `3MF` / `AMF`):** Approximate curved surfaces as a closed mesh of planar triangles. **STL (Standard Tessellation Language / Stereolithography)** stores only triangle vertex coordinates and outward normal vectors with no units, color, or material metadata; tighter **chordal tolerance** prevents faceted polygonal edges on curved cylinders. Newer XML-based formats (**3MF** and **AMF**) embed units, materials, colors, lattice definitions, and curved triangle patches.
3. **Orientation and support generation:** Orient the part to minimize build height $Z$, avoid downward overhangs steeper than roughly **$45^\circ$ from horizontal**, and align principal loads along the strong X-Y plane.
4. **Slicing and toolpath planning:** Slice the mesh horizontally at uniform **layer thickness $t_L$** ($0.02\text{–}0.30\text{ mm}$) and generate machine scan vectors or G-code perimeters and infill.
5. **Layer-by-layer fabrication:** Deposit, cure, or fuse each cross-section sequentially on the build platform.
6. **Post-processing:** Remove supports, wash/cure resin, stress-relieve and cut metal parts off the build plate, sinter or **Hot Isostatically Press (HIP)** to close pores, and finish-machine mating surfaces.

![[d4b-7-am-workflow-staircase.png|560]]
*Fig. 5. (a) Six-stage AM digital-to-part workflow; (b) geometric origin of staircase cusp height $h_{\text{cusp}} = t_L \cos\theta$ and X-Y versus Z-axis strength anisotropy. Adapted from Groover, Ch. 32, and Kalpakjian & Schmid, Ch. 27.*

### 5.2 Staircase effect and build-time equations

**Staircase effect (stepping error).** Approximating an inclined surface (sloped at angle $\theta$ measured from the horizontal X-Y plane, where $\theta = 90^\circ$ is a vertical wall) with discrete rectangular steps of height $t_L$ creates periodic surface cusps. The perpendicular **cusp height** $h_{\text{cusp}}$ and horizontal step width $s_x$ are *(Groover, Ch. 32)*:

$$h_{\text{cusp}} = t_L \cos\theta, \qquad s_x = t_L \cot\theta$$

Vertical walls ($\theta = 90^\circ$) have zero theoretical staircase cusp ($h_{\text{cusp}} = 0$), whereas nearly flat slopes ($\theta \to 0^\circ$) exhibit the worst stepping error ($h_{\text{cusp}} \to t_L$). Halving layer thickness $t_L$ cuts cusp height in half, yet doubles the number of layers $N_L$:

$$N_L = \left\lceil \frac{H}{t_L} \right\rceil$$

where $H$ is the total part build height along the Z-axis.

**Mechanical anisotropy.** Because intra-layer polymer rasters or laser melt tracks fuse continuously while inter-layer bonds form sequentially across partially cooled previous layers, **Z-axis tensile strength and elongation are typically lower than X-Y in-plane properties**. This directional strength drop is largest in Material Extrusion (FDM) and un-HIPped metal DED/PBF.

**Build rate and total build time.** Total build time equals active deposition/scanning time plus layer-change overhead (platform lowering, recoater blade pass, or non-printing travel):

$$T_{\text{build}} = \frac{V_{\text{total}}}{\dot{V}} + N_L \, t_{\text{overhead}}$$

where $V_{\text{total}} = V_{\text{part}} + V_{\text{support}}$ (scaled by infill fraction if hollow). For **Material Extrusion (FDM)** with bead width $w$, layer thickness $t_L$, and print speed $v$, $\dot{V}_{\text{MEX}} = w \, t_L \, v$. For **Powder Bed Fusion (LPBF/SLM)** with hatch spacing $h_s$, layer thickness $t_L$, laser scan speed $v_{\text{scan}}$, and laser power $P$, volumetric scan rate and **Volumetric Energy Density ($VED$)** are:

$$\dot{V}_{\text{PBF}} = h_s \, t_L \, v_{\text{scan}}, \qquad VED = \frac{P}{h_s \, t_L \, v_{\text{scan}}}$$

> [!example] Worked Example 4. AM Staircase Cusp, Volumetric Rate, and Build Time
> **(a) Material Extrusion (FDM):** A polymer bracket of height $H = 48.0\text{ mm}$, solid part volume $V_{\text{part}} = 36,000\text{ mm}^3$ ($100\%$ infill), and support volume equal to $15\%$ of part volume is printed with layer thickness $t_L = 0.20\text{ mm}$, bead width $w = 0.45\text{ mm}$, print speed $v = 50\text{ mm/s}$, and non-printing layer overhead $t_{\text{oh}} = 2.5\text{ s/layer}$. Find the layer count $N_L$, staircase cusp height on a $35^\circ$ incline (from horizontal), volumetric print rate, and total build time.
> **(b) Metal Powder Bed Fusion (LPBF):** A $40.0\text{ mm}$ tall Ti-6Al-4V bracket of volume $V = 45,000\text{ mm}^3$ is built with $P = 280\text{ W}$, $v_{\text{scan}} = 950\text{ mm/s}$, hatch spacing $h_s = 0.11\text{ mm}$, $t_L = 0.040\text{ mm}$, and recoater time $t_r = 8.0\text{ s/layer}$. Compute $\dot{V}_{\text{PBF}}$, $VED$, and total build time.
>
> **Basis.** Uniform layer thickness and constant scan/extrusion speeds; $100\%$ solid cross-sections; neglect perimeter deceleration.
>
> **Step 1. FDM layer count and staircase cusp height.**
> $$N_L = \frac{H}{t_L} = \frac{48.0\text{ mm}}{0.20\text{ mm}} = 240\text{ layers}$$
> $$h_{\text{cusp}} = t_L \cos\theta = (0.20\text{ mm})\cos 35^\circ = 0.1638\text{ mm} \approx 164\ \mu\text{m}$$
>
> **Step 2. FDM volumetric rate and total build time.**
> $$\dot{V}_{\text{MEX}} = w \, t_L \, v = (0.45\text{ mm})(0.20\text{ mm})(50\text{ mm/s}) = 4.50\text{ mm}^3/\text{s}\ (16.20\text{ cm}^3/\text{h})$$
> $$V_{\text{total}} = 36,000 + 0.15(36,000) = 41,400\text{ mm}^3$$
> $$T_{\text{build}} = \frac{41,400\text{ mm}^3}{4.50\text{ mm}^3/\text{s}} + (240\text{ layers})(2.5\text{ s/layer}) = 9,200\text{ s} + 600\text{ s} = 9,800\text{ s} = 163.3\text{ min}\ (2.72\text{ h})$$
>
> **Step 3. Metal LPBF volumetric scan rate, energy density, and build time.**
> $$N_{L,\text{LPBF}} = \frac{40.0\text{ mm}}{0.040\text{ mm}} = 1,000\text{ layers}$$
> $$\dot{V}_{\text{PBF}} = h_s \, t_L \, v_{\text{scan}} = (0.11\text{ mm})(0.040\text{ mm})(950\text{ mm/s}) = 4.18\text{ mm}^3/\text{s}\ (15.05\text{ cm}^3/\text{h})$$
> $$VED = \frac{P}{\dot{V}_{\text{PBF}}} = \frac{280\text{ W}}{4.18\text{ mm}^3/\text{s}} = 67.0\text{ J/mm}^3$$
> $$T_{\text{LPBF}} = \frac{45,000\text{ mm}^3}{4.18\text{ mm}^3/\text{s}} + (1,000)(8.0\text{ s}) = 10,766\text{ s} + 8,000\text{ s} = 18,766\text{ s} = 312.8\text{ min}\ (5.21\text{ h})$$
>
> > [!success] Answer
> > **(a) FDM:** $240\text{ layers}$, $h_{\text{cusp}} = 0.164\text{ mm}$, $\dot{V} = 4.50\text{ mm}^3/\text{s}$, $T_{\text{build}} = 2.72\text{ h}$. **(b) LPBF:** $\dot{V}_{\text{PBF}} = 4.18\text{ mm}^3/\text{s}$, $VED = 67.0\text{ J/mm}^3$, $T_{\text{LPBF}} = 5.21\text{ h}$.

### 5.3 ISO/ASTM 52900 seven additive manufacturing categories

ISO/ASTM 52900 standardizes all AM processes into **seven official categories** defined by feedstock form and bonding mechanism *(ISO/ASTM 52900; Groover, Ch. 32; Kalpakjian & Schmid, Ch. 27)*.

![[d4b-7-am-iso-categories.png|560]]
*Fig. 6. Schematics of major ISO/ASTM 52900 AM process families: (a) Vat Photopolymerization, (b) Material Extrusion, (c) Powder Bed Fusion, (d) Binder Jetting, (e) Directed Energy Deposition, and (f) Sheet Lamination (Material Jetting uses multi-nozzle UV-cured droplets). Adapted from Groover, Ch. 32, and ISO/ASTM 52900.*

| ISO/ASTM 52900 Category | Common Commercial Names | Feedstock & Energy Source | Typical Materials | Key Strengths & Limitations |
|---|---|---|---|---|
| **1. Vat Photopolymerization (VPP)** | **SLA** (laser), **DLP** (projector), **MSLA/LCD** | Liquid photopolymer in vat; UV laser or projected light | Acrylic & epoxy resins, ceramic-filled resins | Fine detail ($25\text{–}100\ \mu\text{m}$), smooth finish; brittle, needs IPA wash + UV post-cure |
| **2. Material Extrusion (MEX)** | **FDM**, **FFF**, DIW | Heated filament or paste extruded through nozzle | PLA, ABS, PETG, Nylon, PC, PEEK | Lowest cost, multi-nozzle soluble supports; lowest Z-strength, visible layer lines |
| **3. Powder Bed Fusion (PBF)** | **SLS** (polymer), **DMLS / SLM / LPBF** (laser metal), **EBM** (e-beam metal) | Powder bed spread by recoater; laser (Ar/$\text{N}_2$) or e-beam (vacuum) | PA12 Nylon, Ti-6Al-4V, 316L, AlSi10Mg, Inconel 718, CoCr | **SLS needs no supports**; metal LPBF produces $> 99\%$ dense parts but needs welded supports for thermal warping; EBM runs hot ($\sim 700\text{–}1000\ ^\circ\text{C}$) with low residual stress |
| **4. Binder Jetting (BJT)** | ColorJet, Metal/Sand Binder Jetting | Powder bed + inkjet liquid binder drops (ambient temp) | Foundry sand, gypsum, 316L SS, WC-Co, ceramics | Fast, no thermal distortion, **no supports**, full-color or sand molds; porous green metal parts shrink $15\text{–}20\%$ during furnace sintering |
| **5. Material Jetting (MJT)** | PolyJet, MultiJet Printing | Inkjet printhead jets micro-droplets + immediate UV cure | Photopolymers, casting wax | Ultra-smooth finish ($16\text{–}30\ \mu\text{m}$ layers), multi-material/Shore-hardness gradients; soft wax/gel supports, high resin cost |
| **6. Directed Energy Deposition (DED)** | **LENS**, Laser Cladding, **WAAM** (Wire-Arc) | Blown powder or wire melted on-the-fly by laser, e-beam, or arc | Stainless steel, Ti, Ni superalloys, tool steels | Multi-axis **repair of worn turbine blades/dies** and large near-net parts; rough surface requiring CNC finish machining |
| **7. Sheet Lamination (SHL)** | **LOM** (paper/polymer), **UAM** (ultrasonic metal foils) | Stacked sheets/foils bonded by adhesive or ultrasonic welding + laser/CNC cut | Paper, polymer film, Al/Cu/Ti metal foils | Low thermal distortion, embeds electronics/sensors, joins dissimilar metals (UAM); weak Z-peel in LOM, slow waste decubing |

> [!info] SLS versus SLM / DMLS / EBM inside Powder Bed Fusion
> **Selective Laser Sintering (SLS)** fuses polymer powder (commonly PA12 Nylon) where surrounding unsintered powder fully supports overhangs without dedicated support structures. **Selective Laser Melting (SLM / LPBF)** and **Direct Metal Laser Sintering (DMLS)** fully melt metal powder under argon or nitrogen and require heavy welded metal supports to conduct heat away and resist residual-stress curling. **Electron Beam Melting (EBM)** melts metal powder in a **high-vacuum chamber** with the bed preheated to $700\text{–}1000\ ^\circ\text{C}$; the hot bed lowers residual stress and lets EBM process brittle intermetallics like TiAl. *(Groover, Ch. 32; Kalpakjian & Schmid, Ch. 27)*

### 5.4 Support structures and post-processing

Support structures serve two distinct jobs depending on the process family. In **VPP (SLA)** and **MEX (FDM)**, supports mechanically hold up overhanging faces ($\theta < 45^\circ$ from horizontal), islands, and long horizontal bridges against gravity and wiper forces; FDM uses breakaway same-material grids or water/limonene-soluble **PVA/HIPS** secondary filaments. In **metal LPBF/SLM**, supports act primarily as **thermal heat sinks and mechanical tie-downs** welded to the thick build plate so steep thermal gradients do not warp the part upward into the recoater blade *(Kalpakjian & Schmid, Ch. 27)*.

Post-processing closes the gap between an "as-printed" blank and an engineering component:
1. **Cleaning and support removal:** Dissolve/break FDM supports, ultrasonically wash VPP resin in isopropyl alcohol (IPA), or depowder SLS/BJT cakes via bead blasting.
2. **Thermal/UV curing and stress relief:** UV-post-cure SLA parts to reach rated modulus; heat-treat metal LPBF builds in a furnace **while still bolted to the build plate** before cutting them off with a **Wire-EDM** or bandsaw so residual stresses do not spring the part out of tolerance.
3. **Densification (sintering, infiltration, HIP):** Furnace-debind and sinter BJT green metal parts (accounting for $15\text{–}20\%$ linear shrinkage) or apply **Hot Isostatic Pressing (HIP)**—simultaneous high argon pressure ($100\text{–}200\ \text{MPa}$) and high temperature—to close internal gas and lack-of-fusion pores in LPBF/EBM aerospace parts and raise fatigue life toward wrought alloys.
4. **Surface finishing:** CNC-machine mating bores and threads, vapor-smooth polymers, or bead-blast/electropolish rough powder-sintered skins.

> [!tip] Quick fact
> - **STL files** store only a triangle mesh (vertices + normals) with **no units, color, or material data**; **3MF** adds units, multi-material, and lattice data.
> - **Support-free AM categories:** Polymer **SLS** and **Binder Jetting (BJT)** (powder bed supports the part), plus **Sheet Lamination (SHL)** (waste sheet remains around the part until decubing).
> - **HIP (Hot Isostatic Pressing)** applies high temperature and inert gas pressure after printing to eliminate internal voids and boost metal AM fatigue strength.

---

## 6. Self-checks

> [!question]- 1. A designer needs to drill $0.15\text{ mm}$ diameter cooling holes ($3\text{ mm}$ deep, $20:1$ aspect ratio) in a sintered alumina ($\text{Al}_2\text{O}_3$) ceramic nozzle without introducing thermal cracks. Which NTM process fits best, and why do EDM and ECM fail?
> > [!success]- Answer
> > **Ultrasonic Machining (USM)** fits best because alumina is hard, brittle, and electrically **non-conductive**; USM machines brittle non-conductors with zero HAZ via $\text{B}_4\text{C}$/SiC slurry microchipping (or LBM if minor HAZ is tolerable, though EBM/LBM carry thermal cracking risk in ceramics). Both **EDM** and **ECM** require an electrically conductive workpiece and fail completely on insulating alumina.

> [!question]- 2. In a sinker EDM job, why does increasing discharge current $I$ raise MRR while degrading surface roughness $R_a$ and thickening the recast layer?
> > [!success]- Answer
> > Higher current delivers greater thermal energy per spark, melting and vaporizing a **larger crater volume** per discharge ($MRR \propto I / T_m^{1.23}$). Larger craters leave deeper surface peaks and valleys (higher $R_a$) and drive heat deeper into the substrate, which thickens the resolidified recast (white) layer and HAZ.

> [!question]- 3. Compare Wire-EDM and Electrochemical Machining (ECM) in terms of tool wear, dielectric/electrolyte medium, and surface HAZ.
> > [!success]- Answer
> > **Wire-EDM** uses **deionized water** as a dielectric, cuts by thermal sparks (leaving a thin **recast/HAZ** layer), and experiences wire erosion that does not affect accuracy because fresh brass wire feeds continuously from a spool. **ECM** uses a conductive aqueous salt **electrolyte** ($\text{NaCl}$ or $\text{NaNO}_3$), dissolves the anode electrochemically with **zero HAZ**, and experiences **zero cathode tool wear**.

> [!question]- 4. A chemical milling bath produces an etch factor $EF = 1.8$ when cutting $2.7\text{ mm}$ deep through a circular maskant opening to achieve a final hole diameter of $20.00\text{ mm}$. What diameter must be cut into the maskant?
> > [!success]- Answer
> > Lateral undercut on each side is $u = d / EF = 2.7 / 1.8 = 1.50\text{ mm}$. Because undercut enlarges the hole radially on both sides, the maskant opening diameter is $D_{\text{mask}} = 20.00 - 2(1.50) = 17.00\text{ mm}$.

> [!question]- 5. A pure copper block ($A_w = 63.55\text{ g/mol}$, $z = 2$, $\rho = 8.96\text{ g/cm}^3$) is machined by ECM at $I = 500\text{ A}$ with current efficiency $\eta_c = 95\%$. Find the volumetric MRR in $\text{mm}^3/\text{s}$ and $\text{mm}^3/\text{min}$.
> > [!success]- Answer
> > $C_{\text{ECM}} = \frac{63.55}{(0.00896)(2)(96,485)} = 0.03676\text{ mm}^3/(\text{A}\cdot\text{s})$. Actual $MRR = 0.95 \times 0.03676 \times 500 = 17.46\text{ mm}^3/\text{s} = 1,047.5\text{ mm}^3/\text{min}$.

> [!question]- 6. If you cut the layer thickness $t_L$ of an FDM print in half (from $0.20\text{ mm}$ to $0.10\text{ mm}$) while keeping bead width and print speed fixed, what happens to (a) staircase cusp height $h_{\text{cusp}}$ and (b) total layer count $N_L$?
> > [!success]- Answer
> > **(a)** Cusp height $h_{\text{cusp}} = t_L \cos\theta$ scales linearly with $t_L$, so surface stepping error **halves** ($0.5\times$). **(b)** Layer count $N_L = H / t_L$ **doubles** ($2\times$), doubling layer-change overhead and roughly doubling extrusion path length for solid parts.

> [!question]- 7. A worn aerospace superalloy turbine blade tip needs new metal built directly onto its contoured airfoil, followed by precision finishing. Which ISO/ASTM 52900 category is designed for repairing existing 3D metal parts, and why?
> > [!success]- Answer
> > **Directed Energy Deposition (DED)** (such as LENS or laser cladding) is built for part repair because its multi-axis nozzle blows powder or feeds wire directly into a melt pool on an existing 3D substrate, whereas Powder Bed Fusion (PBF) requires a flat horizontal powder bed across the entire build chamber.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. ECM Faraday's law and feed rate
**Spot it:** "electrochemical machining (ECM)," atomic weight $A_w$, valence $z$, density $\rho$, current $I$ (or voltage $V$, conductivity $\kappa$, gap $h$), Faraday constant $F = 96,485\ \text{C/mol}$.

**3-Minute Steps:**
1. Find $I$ if voltage and gap are given: $J = \kappa(V - \Delta V)/h$ (watch $\kappa$ in $\Omega^{-1}\text{cm}^{-1}$ vs. $\text{mm}^{-1}$: divide by $10$ for $\text{mm}^{-1}$), then $I = J \cdot A_{\text{tool}}$.
2. Compute specific removal rate: $C_{\text{ECM}} = A_w / (\rho \, z \, F)$. Keep $\rho$ in $\text{g/mm}^3$ ($\rho_{\text{g/cm}^3} / 1000$) so $C_{\text{ECM}}$ comes out directly in $\text{mm}^3/(\text{A}\cdot\text{s})$.
3. Compute $MRR = \eta_c \, C_{\text{ECM}} \, I$, feed rate $f_r = MRR / A_{\text{tool}}$, and machining time $t_m = \text{depth} / f_r$.

**Traps & conventions:** Mixing $\rho$ in $\text{kg/m}^3$ with $A_w$ in $\text{g/mol}$ introduces a $1,000\times$ error. Remember $F = 96,485\ \text{A}\cdot\text{s/mol}$ gives seconds; multiply by $60$ for $\text{mm}^3/\text{min}$ or $\text{mm/min}$.

**Sanity check:** For common metals (Fe, Ni, Cu), $C_{\text{ECM}} \approx 0.03\text{–}0.04\ \text{mm}^3/(\text{A}\cdot\text{s})$, and equilibrium feed rates sit near $0.5\text{–}3\ \text{mm/min}$.

### Pattern 2. EDM removal rate and Wire-EDM kerf time
**Spot it:** "EDM" or "Wire-EDM," discharge current $I$, melting temperature $T_m$, radial spark gap/overcut $\delta_{\text{gap}}$, wire diameter $d_w$, or area cutting rate $R_A$.

**3-Minute Steps:**
1. **Sinker EDM MRR:** $MRR = 664 \, I / T_m^{1.23}$ ($\text{mm}^3/\text{s}$ with $T_m$ in $^\circ\text{C}$) or $5.08 \, I / T_m^{1.23}$ ($\text{in}^3/\text{min}$ with $T_m$ in $^\circ\text{F}$), then $t_m = V_{\text{cavity}} / MRR$.
2. **Sinker electrode sizing:** $L_{\text{elec}} = L_{\text{cavity}} - 2\delta_{\text{gap}}$.
3. **Wire-EDM:** Kerf $w_k = d_w + 2\delta_{\text{gap}}$; linear speed $v_f = R_A / t_{\text{plate}}$; cut time $t_m = L_{\text{cut}} / v_f$.

**Traps & conventions:** Subtracting only $\delta_{\text{gap}}$ instead of $2\delta_{\text{gap}}$ across a width or diameter; plugging Kelvin instead of $^\circ\text{C}$ into Groover's $664 \, I / T_m^{1.23}$ formula.

**Sanity check:** Sinker EDM MRR at $20\text{–}30\ \text{A}$ on steel is typically $1\text{–}3\ \text{mm}^3/\text{s}$ ($60\text{–}180\ \text{mm}^3/\text{min}$); Wire-EDM kerf for $0.25\text{ mm}$ wire is $\sim 0.30\text{ mm}$.

### Pattern 3. Chemical milling etch factor and maskant sizing
**Spot it:** "chemical milling," "etch rate $v_e$," "etch factor $EF$," "undercut $u$," or "maskant opening."

**3-Minute Steps:**
1. Etch time: $t_m = d / v_e$.
2. Lateral undercut: $u = d / EF$.
3. Maskant opening (undersize by $2u$): $L_{\text{mask}} = L_{\text{final}} - 2u$.

**Traps & conventions:** Inverting $EF$ ($d \cdot EF$ instead of $d / EF$) or subtracting $u$ once instead of $2u$ across width/diameter.

**Sanity check:** For $EF > 1$, undercut $u$ is always **smaller** than cut depth $d$; $L_{\text{mask}}$ is always smaller than $L_{\text{final}}$.

### Pattern 4. NTM process-selection MCQ matching
**Spot it:** "which non-traditional process," paired with material type (non-conductive ceramic, hardened carbide, soft plastic, thin foil), HAZ constraint, vacuum, or dielectric fluid.

**3-Minute Steps:**
1. Check conductivity: non-conductor $\to$ cross off EDM, WEDM, ECM, ECG, PAC.
2. Check zero-HAZ requirement: no thermal damage allowed $\to$ pick USM, WJM, AWJM, AJM, CHM, PCM, or ECM/ECG.
3. Match unique process signature: vacuum $\to$ EBM; $90\%$ ECM $+ 10\%$ abrasion $\to$ ECG; zero tool wear + high-MRR 3D cavity in metal $\to$ ECM; hard brittle ceramic micro-holes $\to$ USM; soft non-metal sheets $\to$ WJM; thick Ti/steel plate zero HAZ $\to$ AWJM.

**Traps & conventions:** Confusing WJM (soft non-metals, pure water) with AWJM (metals/stone/composites, garnet abrasive), or thinking EDM cuts ceramics/glass.

**Sanity check:** Ask: "Is there a spark or beam?" If yes, there is always a HAZ; if no spark/beam, there is zero HAZ.

### Pattern 5. AM layer count and build time
**Spot it:** "additive manufacturing," "3D printing," "layer thickness $t_L$," "staircase effect," "cusp height," "ISO/ASTM 52900," or "build time."

**3-Minute Steps:**
1. Layer count: $N_L = \lceil H / t_L \rceil$.
2. Staircase cusp on slope $\theta$ from horizontal: $h_{\text{cusp}} = t_L \cos\theta$.
3. Volumetric rate: $\dot{V} = w \, t_L \, v$ (MEX) or $\dot{V} = h_s \, t_L \, v_{\text{scan}}$ (PBF), then $T_{\text{build}} = V_{\text{total}}/\dot{V} + N_L t_{\text{overhead}}$.

**Traps & conventions:** Using $\sin\theta$ when $\theta$ is measured from horizontal (if $\theta$ is measured from vertical, then $h_{\text{cusp}} = t_L \sin\alpha$, where $\alpha = 90^\circ - \theta$); forgetting recoat/travel overhead $N_L t_{\text{overhead}}$.

**Sanity check:** For $t_L = 0.20\text{ mm}$, cusp height must lie between $0$ (vertical wall) and $0.20\text{ mm}$ (flat slope).

---

## Appendix A. Formula sheet

| Quantity | Formula | Variables and Units |
|---|---|---|
| **EDM sinker MRR (SI)** | $MRR = \dfrac{664 \, I}{T_m^{1.23}}$ | $I$ ($\text{A}$), $T_m$ ($^\circ\text{C}$), $MRR$ ($\text{mm}^3/\text{s}$) |
| **EDM sinker MRR (US)** | $MRR = \dfrac{5.08 \, I}{T_m^{1.23}}$ | $I$ ($\text{A}$), $T_m$ ($^\circ\text{F}$), $MRR$ ($\text{in}^3/\text{min}$) |
| **EDM electrode sizing** | $L_{\text{elec}} = L_{\text{cavity}} - 2\delta_{\text{gap}}$ | $\delta_{\text{gap}}$ radial overcut ($\text{mm}, \text{in}$) |
| **Wire-EDM kerf & time** | $w_k = d_w + 2\delta_{\text{gap}}, \quad t_m = \dfrac{L_{\text{cut}} \, t}{R_A}$ | $d_w$ wire dia. ($\text{mm}$), $R_A$ area rate ($\text{mm}^2/\text{min}$) |
| **CHM etch factor & undercut** | $EF = \dfrac{d}{u}, \quad L_{\text{mask}} = L_{\text{final}} - 2u$ | $d$ cut depth, $u$ lateral undercut ($\text{mm}$) |
| **CHM etching time** | $t_m = \dfrac{d}{v_e}$ | $v_e$ vertical etch rate ($\text{mm/min}$) |
| **ECM Faraday mass** | $m = \dfrac{I \, t \, A_w}{z \, F}$ | $A_w$ ($\text{g/mol}$), $z$ valence, $F = 96,485\ \text{C/mol}$ |
| **ECM specific removal rate** | $C_{\text{ECM}} = \dfrac{A_w}{\rho \, z \, F}$ | $\rho$ ($\text{g/mm}^3$), $C_{\text{ECM}}$ ($\text{mm}^3/(\text{A}\cdot\text{s})$) |
| **ECM MRR & feed rate** | $MRR = \eta_c C_{\text{ECM}} I, \quad f_r = \dfrac{MRR}{A_{\text{tool}}} = \dfrac{\eta_c C_{\text{ECM}} \kappa (V - \Delta V)}{h}$ | $\eta_c$ efficiency, $\kappa$ ($\Omega^{-1}\text{mm}^{-1}$), $h$ gap ($\text{mm}$) |
| **AM layer count** | $N_L = \left\lceil \dfrac{H}{t_L} \right\rceil$ | $H$ build height ($\text{mm}$), $t_L$ layer thickness ($\text{mm}$) |
| **AM staircase cusp height** | $h_{\text{cusp}} = t_L \cos\theta$ | $\theta$ surface angle from horizontal ($^\circ$) |
| **AM volumetric rate & VED** | $\dot{V}_{\text{MEX}} = w t_L v, \quad \dot{V}_{\text{PBF}} = h_s t_L v_{\text{scan}}, \quad VED = \dfrac{P}{\dot{V}_{\text{PBF}}}$ | $w, h_s$ ($\text{mm}$), $v$ ($\text{mm/s}$), $P$ ($\text{W}$), $VED$ ($\text{J/mm}^3$) |
| **AM total build time** | $T_{\text{build}} = \dfrac{V_{\text{total}}}{\dot{V}} + N_L \, t_{\text{overhead}}$ | $V_{\text{total}}$ ($\text{mm}^3$), $t_{\text{overhead}}$ ($\text{s/layer}$) |

---

## Appendix B. Board traps

1. **Assuming EDM or ECM can machine ceramics or glass:** Both processes require an electrically conductive workpiece; use USM, AWJM, AJM, LBM, or CHM for insulators.
2. **Confusing workpiece hardness with NTM cutting difficulty:** Hardness stops conventional HSS/carbide tools, not EDM or ECM; EDM rate depends on melting point $T_m$, and ECM rate depends on $A_w / (\rho z)$.
3. **Swapping ECM anode and cathode polarity:** The workpiece is always the **anode ($+$)** so it oxidizes and dissolves; the tool is the **cathode ($-$)**.
4. **Assuming ECM causes tool wear or a HAZ:** ECM dissolves metal at room-to-warm electrolyte temperature without sparks, so it produces **zero tool wear** and **zero HAZ**.
5. **Forgetting $2\delta_{\text{gap}}$ in EDM overcut or Wire-EDM kerf:** Spark gap acts on both sides of a slot or hole, so subtract $2\delta_{\text{gap}}$ from sinker electrodes and add $2\delta_{\text{gap}}$ to wire diameter.
6. **Using sinker EDM hydrocarbon oil in Wire-EDM:** Sinker EDM normally uses hydrocarbon oil/kerosene, whereas Wire-EDM uses **deionized water**.
7. **Thinking LBM needs a vacuum or EBM runs in air:** **EBM** requires a **$10^{-4}\text{–}10^{-5}\ \text{Torr}$ vacuum** (and emits X-rays); **LBM** operates in ambient air with optical lenses.
8. **Mixing up WJM and AWJM capabilities:** Pure **WJM** cuts soft non-metals only; **AWJM** adds garnet abrasive downstream to cut metals, stone, and composites without HAZ.
9. **Using WJM/AJM on soft ductile metals:** AJM abrasive particles embed in soft metals rather than chipping them cleanly.
10. **Inverting the chemical milling etch factor ($EF = d/u$):** Higher $EF$ means **less** lateral undercut ($u = d/EF$), and maskant openings must be reduced by $2u$.
11. **Unit mismatch in ECM density and conductivity:** Convert $\rho$ from $\text{g/cm}^3$ to $\text{g/mm}^3$ ($\div 1000$) and $\kappa$ from $(\Omega\cdot\text{cm})^{-1}$ to $(\Omega\cdot\text{mm})^{-1}$ ($\div 10$) before combining with dimensions in $\text{mm}$.
12. **Assuming STL files carry CAD units or SLS requires metal-style supports:** STL stores only dimensionless triangle coordinates and normals; polymer **SLS** and **Binder Jetting** are self-supported by the surrounding powder bed, unlike SLA, FDM, and metal LPBF.

---

## Appendix C. Source index

No physical page numbers were verified from local PDFs on disk; all textbook and standard citations below map by chapter and standard clause.

| Source | Scope Mapped to Pack |
|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 26** | Sections 1 to 4: NTM classification, USM/WJM/AWJM/AJM mechanics, sinker EDM and Wire-EDM ($MRR = 664 I / T_m^{1.23}$), LBM, EBM vacuum, PAC, CHM ($EF = d/u$), PCM, ECM Faraday's laws, ECG |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*, Ch. 20** | Sections 1 to 4: NTM capability comparisons, abrasive slurry/jet details, dielectric roles, recast/HAZ metallurgy, maskants/etchants, ECG hybrid grinding |
| **Groover, Ch. 32 & Kalpakjian & Schmid, Ch. 27** | Section 5: CAD-to-STL/3MF workflow, staircase cusp geometry $h_{\text{cusp}} = t_L\cos\theta$, build anisotropy, volumetric build rate, $VED$, support structures, and post-processing (sintering, HIP, stress relief) |
| **ISO/ASTM 52900** | Section 5.3: Official seven additive manufacturing process categories (VPP, MEX, PBF, BJT, MJT, DED, SHL) and standard terminology |

[^edm-units]: Groover (Ch. 26) states the empirical EDM MRR correlation $MRR = K I / T_m^{1.23}$ with $K = 664$ (when $T_m$ is in $^\circ\text{C}$ and $MRR$ is in $\text{mm}^3/\text{s}$) and $K = 5.08$ (when $T_m$ is in $^\circ\text{F}$ and $MRR$ is in $\text{in}^3/\text{min}$). Because the Celsius-to-Fahrenheit offset ($+32$) breaks exact power-law scaling, the two forms agree within $\sim 0.2\%$ near steel melting temperatures ($1420\ ^\circ\text{C}$ gives $2.202\text{ mm}^3/\text{s}$ by SI vs. $2.199\text{ mm}^3/\text{s}$ converted from US units). *(Groover, Ch. 26)*
