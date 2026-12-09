---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Materials Science and Engineering
topic: "Metals, alloys & steel classification"
subtopic:
  - "Steel grades & classification"
  - "Alloying elements & effects"
  - "Cast & wrought irons"
  - "Nonferrous metals & alloys"
  - "Ceramics & refractories"
  - "Plastics & polymers"
  - "Ceramics, glass & composites"
  - "Corrosion & protection"
concepts:
  - Ironmaking, steelmaking, pig iron, wrought iron and killed versus rimmed steel
  - Plain-carbon, HSLA, tool and stainless steels; AISI/SAE numbering and carbon equivalent
  - Alloying element effects in steel and cast iron
  - Gray, ductile, white, malleable and compacted graphite cast irons
  - Aluminum series and temper codes, copper brasses and bronzes, magnesium, titanium, superalloys, refractory and noble metals
  - Ceramic crystal structures, silica networks, glass transition, tempering, refractories and abrasives
  - Polymer addition and condensation, Mn, Mw, PDI, DP, crystallinity, Tg vs Tm, viscoelasticity
  - Particle-reinforced, fiber-reinforced and structural composites; rule of mixtures
  - Electrochemical cells, standard EMF and galvanic series, Nernst equation, Faraday corrosion rate
  - Polarization, passivation, Pilling-Bedworth ratio, forms of corrosion and cathodic protection
sources:
  - "Callister and Rethwisch, Materials Science and Engineering: An Introduction, chapters 11 to 17 (cited by chapter only)"
  - "Askeland, The Science and Engineering of Materials, chapters 12 to 18 and 23 (cited by chapter only)"
  - "Smith and Hashemi, Foundations of Materials Science and Engineering, chapters 9 to 13 (cited by chapter only)"
  - "Faires, Design of Machine Elements, materials chapter and AISI/SAE tables (cited by chapter only)"
  - "ASM Handbook, Properties and Selection: Irons, Steels, and High-Performance Alloys; Nonferrous Alloys; Corrosion (cited by volume only)"
status: unread
board-subject: MD
tags:
  - materials-science
  - ferrous-alloys
  - nonferrous-alloys
  - ceramics
  - polymers
  - composites
  - corrosion
semester: 3rd Year - 2nd Semester
needs:
  - "[[Phase Diagrams, Phase Transformations and Heat Treatment]]"
  - "[[Electrochemistry and Corrosion]]"
---

# Engineering materials and corrosion

> [!abstract] Overview
> - **Sections 1–2:** ironmaking/steelmaking routes, carbon map, plain-carbon/HSLA/tool/stainless steels, AISI/SAE codes, alloying elements, carbon equivalent and cast irons.
> - **Sections 3–4:** non-ferrous alloys (Al, Cu, Mg, Ti, Ni superalloys, refractory/noble) and ceramics/glasses (silicates, $T_g$, tempering, refractories, abrasives).
> - **Sections 5–6:** polymers (addition/condensation, $M_n$, $M_w$, PDI, DP, crystallinity, $T_g$/$T_m$, viscoelasticity) and composites (classes, rule of mixtures, $l_c$).
> - **Section 7:** corrosion (electrochemical cells, Nernst, EMF vs. galvanic series, CPR, passivation, PBR, eight forms, cathodic protection).
> - **Section 8 and Appendices:** eight self-checks, three-minute Solving Guide, formula sheet (Appendix A), board traps (Appendix B) and source index (Appendix C).
> - **Worked examples:** eleven Python-verified calculations (CE, plate weights, HB-to-UTS, brass density/at%, polymer MW/crystallinity, composites, Nernst, CPR, PBR, area ratio, anode life).

**Sources.** Callister and Rethwisch, *Materials Science and Engineering: An Introduction*, ch. 11–17 *(Callister)*; Askeland, ch. 12–18, 23 *(Askeland)*; Smith and Hashemi, ch. 9–13 *(Smith)*; Faires, materials ch. *(Faires)*; and *ASM Handbook*. Page numbers were not checked in the cloud copy.

**How to read this pack.** Sections 1–4 cover classification and alloy codes for board MCQs; Sections 5–7 add quantitative models.

**Assumed background.** [[Atomic Structure, Bonding and Crystallography]], [[Imperfections and Diffusion in Solids]], [[Mechanical Properties, Dislocations and Strengthening]], [[Stress, Strain and Mechanical Properties]], [[Phase Diagrams, Phase Transformations and Heat Treatment]], and [[Chemistry for Engineers Overview|Chemistry for Engineers]].

---

## 1. Ironmaking and steelmaking

### 1.1 Iron ores and primary reduction

Commercial ferrous alloys begin with iron ore, coke and limestone ($\text{CaCO}_3$) charged into a **blast furnace** *(Faires, materials ch.; Smith ch. 9)*:

| Ore | Chemical formula | Iron content (pure) | Notes |
|---|---|---|---|
| **Magnetite** | $\text{Fe}_3\text{O}_4$ | 72.4 % Fe | Highest iron content; magnetic |
| **Hematite** | $\text{Fe}_2\text{O}_3$ | 70.0 % Fe (~50 % as mined) | Most widely mined ore; red oxide |
| **Limonite** | $2\text{Fe}_2\text{O}_3 \cdot 3\text{H}_2\text{O}$ | ~59.8 % Fe | Hydrous ferric oxide ("brown hematite") |
| **Siderite** | $\text{FeCO}_3$ | 48.3 % Fe | Iron carbonate; lowest grade |

Preheated air burns coke to $\text{CO}$, which reduces iron oxides to molten iron while limestone fluxes silica gangue into slag. The tapped product is **pig iron** with 3.5 to 4.5 wt % C, 1 to 3 % Si, Mn, P and S *(Smith ch. 9)*. Pig iron is hard and brittle, and it is the raw feed for steelmaking, cast iron and wrought iron.

> [!tip] Quick fact
> **Blast furnace output is pig iron (~3.5 to 4.5 % C).** Charge materials are **iron ore, coke and limestone**. Sulfur causes hot shortness unless tied up by manganese as $\text{MnS}$.

### 1.2 Refining routes for steel, cast iron and wrought iron

Pig iron is refined along three furnace routes *(Faires, materials ch.; Smith ch. 9)*:

![[4.5-20-ironmaking-and-steelmaking-flow.png|640]]
*Fig. 1. Primary ironmaking and refining routes from iron ore through blast-furnace pig iron to cast iron, steel and wrought iron.*

1. **Steelmaking (carbon below ~2 %):** Oxygen or iron oxide oxidizes excess C, Si and Mn from molten pig iron and scrap.
   - **Basic Oxygen Furnace (BOF):** blows high-purity oxygen through a lance onto molten pig iron and scrap; dominant primary steelmaking route.
   - **Electric Arc Furnace (EAF):** uses **graphite electrodes** to melt scrap with tight chemistry control for alloy, tool and stainless steels.
   - **Open-hearth and Bessemer:** older processes; the **Bessemer converter** blows air through a bottom wind box, while the **open-hearth** oxidizes carbon over a shallow hearth using ore and regenerative gas firing.
2. **Cast iron founding:** Pig iron is remelted with scrap and coke in a **cupola furnace** (or induction furnace) to adjust C to 2 to 4 % and Si to 1 to 3 %.
3. **Wrought iron manufacture:** Pig iron is refined in a **puddling furnace** (also spelled *paddling*) to below 0.08–0.10 % C. The product is ferrite mixed with 1 to 3 % silicate slag fibers, which roll into stringers for high ductility and shock resistance in crane hooks and chains *(Faires, materials ch.)*.

During casting, dissolved oxygen reacts with carbon to form $\text{CO}$ unless removed. **Killed steel** is strongly deoxidized with **silicon** or **aluminum** so no gas evolves and the ingot solidifies without blowholes and with uniform chemistry. **Rimmed steel** is incompletely deoxidized; $\text{CO}$ evolution leaves a clean, low-carbon outer skin for deep-drawn sheet *(ASM Handbook)*.

> [!info] Ferroalloys
> **Ferroalloys** are iron-rich master alloys used to add alloying elements or deoxidizers: **ferromanganese** (~78–82 % Mn), **ferrosilicon** (15–88 % Si), **ferrochromium** (60–72 % Cr), **ferromolybdenum** (58–64 % Mo) and **ferroaluminum**. *(ASM Handbook)*

### 1.3 Carbon boundaries across the iron-carbon map

![[4.5-01-carbon-ranges-steel-cast-iron.png|640]]
*Fig. 2. Iron-carbon alloy classification by weight percent carbon: eutectoid (0.76 wt % C), maximum austenite solubility (2.14 wt % C), eutectic (4.3 wt % C) and cementite (6.67 wt % C).*

The equilibrium $\text{Fe-Fe}_3\text{C}$ diagram places maximum carbon solubility in $\gamma$-austenite at **2.14 wt % C** (1147 deg C) and the eutectoid at **0.76 wt % C** (727 deg C) *(Callister ch. 9)*.[^steel-c-limit][^eutectoid-c] Alloys below 2.14 wt % C can be austenitized and hot-worked as **steels**; alloys above 2.14 wt % C (commercially 2.0 to 4.0 wt % C) are **cast irons**.

---

## 2. Ferrous alloys: steels and cast irons

### 2.1 Plain-carbon steels

**Plain-carbon steels** contain carbon as the principal hardening element, with manganese up to ~1.65 %, silicon up to ~0.60 % and copper up to ~0.60 % as residual or deoxidizing additions *(Callister ch. 11)*. Increasing carbon raises hardness, yield strength and tensile strength while lowering ductility, toughness and weldability.

| Class | Carbon range (wt %) | Microstructure (annealed) | Typical properties and uses |
|---|---|---|---|
| **Low-carbon (mild)** | $< 0.25$ to $0.30$ % | Mostly ferrite + small pearlite | Ductile, weldable, cold-formable; sheet, tubing, rivets, structural shapes (ASTM A36, $\sigma_y \ge 250\text{ MPa}$ or 36 ksi). Dead mild steel has $< 0.15$ % C. |
| **Medium-carbon** | $0.25$–$0.30$ to $0.60$ % | Ferrite + pearlite (heat-treatable to tempered martensite) | Higher strength and wear resistance; shafts, axles, gears, connecting rods, crankshafts (AISI 1040, 1045). |
| **High-carbon** | $0.60$ to $1.0$–$1.4$ % | Pearlite + proeutectoid cementite (above 0.76 % C) | Hard and wear-resistant, lower ductility; springs, music wire, cutting blades, chisels, dies (AISI 1080, 1095). |

> [!tip] Quick fact
> Cut-off numbers vary slightly by textbook: Callister places low/medium/high boundaries near **0.25 %** and **0.60 % C**, while Faires and older machine-design texts quote **0.30 %** and **0.45 to 0.60 % C** (and sometimes add "very high carbon" for 0.75 to 1.7 % C). Always read the AISI code's last two digits directly when a grade number is given.

### 2.2 AISI / SAE steel numbering system

The **AISI/SAE four-digit designation** (`XYZZ`, or five digits `XYZZZ` when carbon reaches 1.00 % or higher) encodes both the alloy family and the nominal carbon content *(Faires, materials ch.; Callister ch. 11)*:

![[4.5-02-aisi-sae-decoding.png|640]]
*Fig. 3. Decoding the AISI/SAE four-digit (and five-digit) designation system, with standard prefixes and suffixes.*

- **First digit (`X`):** principal alloy family.
- **Second digit (`Y`):** approximate weight percent of the primary alloying element (for plain carbon `10xx`, `Y = 0` means no deliberate alloy addition; `11xx` is resulfurized free-machining; `13xx` is ~1.75 % Mn).
- **Last two digits (`ZZ`):** nominal carbon content in **points** (hundredths of a percent, so `40` means **0.40 wt % C**, typically within a range such as 0.38 to 0.43 % for 4140 or 0.37 to 0.44 % for 1040).

| AISI/SAE series | Alloy family | Typical uses |
|---|---|---|
| **10xx** | Plain carbon | General structural, shafts, springs (1006–1095) |
| **11xx / 12xx** | Resulfurized (and rephosphorized) free-machining | Automatic screw-machine parts (e.g., AISI 1112) |
| **13xx** | Manganese (~1.75 % Mn) | High-strength forgings, bolts (e.g., 1320) |
| **23xx / 25xx** | Nickel (~3.5 % / ~5 % Ni) | Low-temperature toughness, shafting (e.g., 2317, 2340) |
| **31xx / 33xx** | Nickel-chromium | Heavy-duty gears and shafts |
| **40xx / 44xx** | Molybdenum (0.20–0.50 % Mo) | Automotive gears, springs |
| **41xx** | Chromium-molybdenum ("chromoly") | Aircraft tubing (4130), high-strength shafts and bolts (4140) |
| **43xx** | Nickel-chromium-molybdenum | Heavy-section shafts, landing gear (4340) |
| **46xx / 48xx** | Nickel-molybdenum | Carburized bearings and gears |
| **47xx** | Molybdenum-chromium-nickel | Carburized gears |
| **50xx / 51xx** | Chromium (low-Cr / ~1 % Cr) | Springs, gears, roller bearings |
| **52100** | High-carbon chromium (~1.5 % Cr, 1.00 % C) | Ball and roller bearings |
| **61xx** | Chromium-vanadium | Springs, high-fatigue shafts |
| **86xx / 87xx / 94xx** | Triple-alloy Ni-Cr-Mo (leaner than 43xx) | Carburized gears, pins, axles |
| **92xx** | Silicon-manganese (~2 % Si) | Leaf and coil springs (e.g., 9260) |

**Prefixes and suffixes:** older AISI prefixes indicate the melting furnace (`C` = basic open-hearth carbon, `E` = electric furnace alloy, `B` = acid Bessemer). Suffixes modify the grade: `H` specifies a guaranteed **hardenability band** (Jominy test), `L` indicates **lead** added for machinability (e.g., 12L14), and `B` indicates **boron** added (~0.0005–0.003 %) for hardenability. In the **Unified Numbering System (UNS)**, `G10400` corresponds to AISI 1040 and `S30200` to AISI 302 stainless steel *(Smith ch. 9)*.

### 2.3 Alloying elements and carbon equivalent

Alloying elements modify steel by solid-solution strengthening, forming alloy carbides, shifting eutectoid temperatures, and increasing **hardenability** *(Callister ch. 11; Askeland ch. 13)*.

| Element | Primary metallurgical effect | Board-tested role |
|---|---|---|
| **C** | Forms $\text{Fe}_3\text{C}$ and martensite | Primary hardness/strength controller |
| **Mn** | Deoxidizer; forms $\text{MnS}$; raises hardenability | Counteracts S hot-shortness; 12–13 % Mn gives Hadfield steel |
| **Si** | Deoxidizer; strengthens ferrite | Spring steels (92xx); transformer laminations |
| **Ni** | Austenite stabilizer; lowers DBTT | Cryogenic toughness (to $-320^\circ\text{F}$) with ductility |
| **Cr** | Carbide former; raises hardenability | Wear resistance; $\ge 10.5$–$12$ % Cr makes steel stainless |
| **Mo** | Strong carbide former; raises creep strength | Prevents **temper embrittlement**; aids red hardness |
| **W** | Very hard, stable carbides | Imparts **red hardness** in high-speed tool steels |
| **V** | Fine carbides pin grain boundaries | Grain refiner; raises endurance-to-UTS ratio |
| **Co** | Strengthens ferrite at high temperature | Boosts **red hardness**; binder in WC carbides (Stellite: Co-Cr-W) |
| **Ti, Nb** | Strong carbide formers; deoxidizers | **Stabilizers** in stainless steels (prevent weld decay) |
| **B** | Segregates to austenite boundaries | Boosts hardenability at $\le 0.003$ % |
| **S, Pb, P, Se** | Soft inclusions break chips | Improve **machinability** in free-cutting steels |
| **Cu** | Improves atmospheric corrosion resistance | Weathering steels |

To assess HAZ cracking risk during welding, engineers compute the **IIW Carbon Equivalent** *(ASM Handbook)*:

$$\text{CE}_{\text{IIW}} = \% \text{C} + \frac{\%\text{Mn}}{6} + \frac{\%\text{Cr} + \%\text{Mo} + \%\text{V}}{5} + \frac{\%\text{Ni} + \%\text{Cu}}{15}$$

Good weldability without preheat requires $\text{CE}_{\text{IIW}} \le 0.40$ %; $0.40$–$0.60$ % needs preheat and low-hydrogen electrodes; $> 0.60$ % risks cold cracking. For **cast irons**, silicon and phosphorus shift the eutectic composition downward from 4.30 wt % C *(Askeland ch. 13)*:

$$\text{CE}_{\text{cast}} = \%\text{C} + \frac{\%\text{Si} + \%\text{P}}{3}$$

> [!example] Worked Example 1. Carbon equivalent of 4140 versus 1020 steel, and cast iron eutectic shift
> (a) Compare the weldability of AISI 4140 (0.40 % C, 0.85 % Mn, 0.95 % Cr, 0.20 % Mo) and AISI 1020 (0.20 % C, 0.45 % Mn) using $\text{CE}_{\text{IIW}}$.
> (b) Find $\text{CE}_{\text{cast}}$ for a gray cast iron containing 3.40 % C, 2.00 % Si and 0.20 % P, and find the carbon content that would make this Si-P melt exactly eutectic ($\text{CE}_{\text{cast}} = 4.30$).
>
> **Basis.** IIW carbon equivalent formula for wrought steels; cast-iron CE formula with eutectic at 4.30 %.
>
> **Step 1. IIW carbon equivalent for AISI 4140.**
>
> $\text{CE}_{4140} = 0.40 + \dfrac{0.85}{6} + \dfrac{0.95 + 0.20}{5} = 0.40 + 0.1417 + 0.2300 = 0.772\ \%$
>
> **Step 2. IIW carbon equivalent for AISI 1020.**
>
> $\text{CE}_{1020} = 0.20 + \dfrac{0.45}{6} = 0.20 + 0.0750 = 0.275\ \%$
>
> **Step 3. Cast iron carbon equivalent and eutectic carbon.**
>
> $\text{CE}_{\text{cast}} = 3.40 + \dfrac{2.00 + 0.20}{3} = 3.40 + 0.7333 = 4.133\ \%$
>
> $C_{\text{eutectic}} = 4.30 - \dfrac{2.00 + 0.20}{3} = 4.30 - 0.7333 = 3.567\ \%$
>
> > [!success] Answer
> > (a) $\text{CE}_{4140} = 0.772\ \%$ (high cracking risk; requires preheat and post-weld heat treatment), whereas $\text{CE}_{1020} = 0.275\ \%$ (readily weldable). (b) $\text{CE}_{\text{cast}} = 4.13\ \%$ (slightly hypoeutectic); eutectic composition occurs at $3.57\ \%\text{ C}$.

Board exams also test quick **plate and bar weight** calculations and **Brinell hardness to tensile strength** estimates using standard steel density ($\rho_{\text{steel}} = 0.2836\text{ lb/in}^3 \approx 490\text{ lb/ft}^3 = 7850\text{ kg/m}^3$) and cast-iron density ($\rho_{\text{CI}} \approx 450\text{ lb/ft}^3$ or specific gravity $7.2$, though problems sometimes specify $640\text{ lb/ft}^3$ or similar given values) *(Faires, materials ch.)*.

> [!example] Worked Example 2. Steel plate weight and Brinell-to-UTS estimation
> (a) Find the weight of an A36 steel plate $\tfrac{3}{16}\text{ in} \times 6\text{ ft} \times 20\text{ ft}$ using $\rho = 0.2836\text{ lb/in}^3$.
> (b) Find the mass in kg of a $\tfrac{1}{2}\text{ in} \times 4\text{ ft} \times 8\text{ ft}$ steel plate.
> (c) Find the weight of a cast-iron block $14\text{ in} \times 12\text{ in} \times 18\text{ in}$ if cast iron weighs $640\text{ lb/ft}^3$, and the weight of $5\text{ in}^3$ of cast iron of specific gravity 7.2.
> (d) A steel has Brinell hardness $\text{HB} = 300$. Estimate its ultimate tensile strength in ksi and MPa.
>
> **Basis.** $1\text{ ft} = 12\text{ in}$; $1\text{ lb} = 0.45359\text{ kg}$; water density $62.4\text{ lb/ft}^3$; empirical steel correlation $\text{UTS}\,(\text{ksi}) \approx 0.50 \times \text{HB}$ and $\text{UTS}\,(\text{MPa}) \approx 3.45 \times \text{HB}$.
>
> **Step 1. Weight of $\tfrac{3}{16}\text{ in} \times 6\text{ ft} \times 20\text{ ft}$ steel plate.**
>
> $V = (0.1875\text{ in})(6 \times 12\text{ in})(20 \times 12\text{ in}) = 3240\text{ in}^3$
>
> $W = (3240\text{ in}^3)(0.2836\text{ lb/in}^3) = 918.9\text{ lb}$
>
> **Step 2. Mass of $\tfrac{1}{2}\text{ in} \times 4\text{ ft} \times 8\text{ ft}$ steel plate.**
>
> $V = (0.5\text{ in})(48\text{ in})(96\text{ in}) = 2304\text{ in}^3$
>
> $W = (2304\text{ in}^3)(0.2836\text{ lb/in}^3) = 653.4\text{ lb} \times 0.45359\text{ kg/lb} = 296.4\text{ kg}$
>
> **Step 3. Cast-iron block and specific-gravity sample.**
>
> $W_{\text{block}} = \dfrac{14 \times 12 \times 18\text{ in}^3}{1728\text{ in}^3/\text{ft}^3} \times 640\text{ lb/ft}^3 = 1.75\text{ ft}^3 \times 640\text{ lb/ft}^3 = 1120\text{ lb}$
>
> $W_{\text{sample}} = (5\text{ in}^3) \times \dfrac{7.2 \times 62.4\text{ lb/ft}^3}{1728\text{ in}^3/\text{ft}^3} = 1.30\text{ lb}$
>
> **Step 4. UTS from $\text{HB} = 300$.**
>
> $\text{UTS} \approx 0.50(300) = 150\text{ ksi} \qquad \text{UTS} \approx 3.45(300) = 1035\text{ MPa}$
>
> > [!success] Answer
> > (a) $919\text{ lb}$; (b) $653.4\text{ lb}$ ($296.4\text{ kg}$); (c) $1120\text{ lb}$ and $1.30\text{ lb}$; (d) $150\text{ ksi}$ ($1035\text{ MPa}$).

### 2.4 HSLA steels and tool steels

**High-Strength Low-Alloy (HSLA)** steels use $\le 0.05$–$0.15$ % V, Nb or Ti with $\le 0.25$ % C and controlled rolling to reach 345–550+ MPa yield strength while keeping good weldability *(Callister ch. 11)*. In Philippine practice, **PNS 49** specifies reinforcing bars (Grades 230, 280, 420), where **Temcore** (quenching and self-tempering) gives a tempered martensite rim over a ductile core.

**Tool steels** are high-carbon or high-alloy steels for cutting and forming *(ASM Handbook; Faires, materials ch.)*:

| AISI prefix | Group | Key property | Typical use |
|---|---|---|---|
| **W** | Water-hardening | Plain high-C (0.6–1.4 % C); shallow hardening | Files, chisels, taps |
| **O** | Oil-hardening | Low distortion cold-work die steel | Blanking dies, gauges |
| **A / D** | Air-hardening / High-Cr | High wear resistance (D2: 1.5 % C, 12 % Cr) | Stamping dies, shear blades |
| **S** | Shock-resisting | ~0.5 % C + Si/Cr/W for toughness | Jackhammer bits, punches |
| **H** | Hot-work | Resists thermal fatigue and softening | Forging and die-casting dies |
| **T / M** | **High-Speed Steel (HSS)** | T1 **18-4-1** (18 % W, 4 % Cr, 1 % V); M2 (Mo-base); **red hardness** to ~550–600 deg C | Drills, milling cutters, lathe tools |

### 2.5 Stainless steels

**Stainless steels** contain at least **10.5 to 12 wt % chromium** and owe their corrosion resistance to a self-healing $\text{Cr}_2\text{O}_3$ passive film *(Callister ch. 11)*:

![[4.5-03-stainless-family-map.png|540]]
*Fig. 4. Nominal chromium and nickel contents of common stainless steel grades.*

1. **Austenitic (AISI 200/300):** FCC $\gamma$-iron stabilized by **8 to 20 % Ni**; non-magnetic, ductile, work-hardened only. **Type 302/304** (UNS S30200/S30400) is **18-8 stainless** (18 % Cr, 8 % Ni); **Type 316** adds 2–3 % Mo for chloride pitting resistance. Heating between 500 and 850 deg C precipitates $\text{Cr}_{23}\text{C}_6$ at grain boundaries (**weld decay**), prevented by `304L`/`316L` ($\le 0.03$ % C) or Ti/Nb stabilization (`321`/`347`) *(Callister ch. 17)*.
2. **Ferritic (AISI 400, e.g., 409, 430, 446):** BCC, 11–27 % Cr, $< 0.12$ % C, zero Ni; magnetic and non-hardenable.
3. **Martensitic (AISI 400, e.g., 410, 420, 440C):** 11.5–18 % Cr, 0.15–1.2 % C, $\le 2.5$ % Ni; magnetic and **heat-treatable** (cutlery, valve stems).
4. **Duplex (e.g., 2205):** ~50 % ferrite + 50 % austenite; high strength and chloride SCC resistance.
5. **Precipitation-hardening (e.g., 17-4 PH):** aged to $> 1000\text{ MPa}$ yield strength.

### 2.6 Cast irons

**Cast irons** contain **2.0 to 4.0 wt % C** and **1 to 3 wt % Si** *(Callister ch. 11; Askeland ch. 13)*. Slow cooling or high Si (a **graphitizer**) precipitates **graphite** rather than $\text{Fe}_3\text{C}$:

![[4.5-04-cast-iron-microstructures.png|640]]
*Fig. 5. Graphite and carbide morphologies across the five cast iron families.*

| Cast iron | Carbon form | Production | Properties and uses |
|---|---|---|---|
| **Gray iron** | **Graphite flakes** | Slow cooling, 1–3 % Si | Low tensile (140–420 MPa, **ASTM Class 20–60**), **high compressive strength**, high **damping**; machine beds, engine blocks |
| **Ductile (nodular)** | **Graphite spheres** | **Mg or Ce** inoculation | High strength and ductility; crankshafts, gears. **ADI** is austempered for fatigue strength |
| **White iron** | **Cementite ($\text{Fe}_3\text{C}$)** | Low Si or **rapid cooling (chilling)** | Very hard, brittle, ground only; mill liners (**mottled iron** is mixed gray/white) |
| **Malleable iron** | **Temper-carbon rosettes** | Anneal **white iron** at 800–900 deg C | Good ductility and toughness; pipe fittings, hubs[^white-malleable] |
| **Compacted graphite (CGI)** | **Worm-like graphite** | Controlled Mg/Ti/Ce | Intermediate strength and conductivity; diesel blocks |

**Ni-Resist** (~14 % Ni, 1.5 % Si, 3 % C) is an austenitic cast iron for heat and corrosion service.

---

## 3. Non-ferrous alloys

Non-ferrous alloys are selected where low density, electrical/thermal conductivity, corrosion resistance or non-magnetic behavior outweighs the lower cost of steel *(Callister ch. 11; Smith ch. 10)*.

### 3.1 Aluminum and aluminum alloys

Aluminum (FCC, $\rho = 2.70\text{ g/cm}^3$, $T_m = 660^\circ\text{C}$, ore: **bauxite**) combines low weight, high conductivity and corrosion resistance from a thin $\text{Al}_2\text{O}_3$ film *(Callister ch. 11)*. Alloys are strengthened by strain hardening or **precipitation (age) hardening**:

![[4.5-06-aluminum-alloy-series.png|640]]
*Fig. 6. Aluminum Association wrought alloy series and heat-treatability, with cast designations noted.*

- **Heat-treatable wrought:** **2xxx** (Al-Cu: **2024**, *Duralumin* ~94 % Al, 4 % Cu; *Y-alloy* ~92.5 % Al, 4 % Cu, 2 % Ni, 1.5 % Mg), **6xxx** (Al-Mg-Si: **6061**), **7xxx** (Al-Zn-Mg: **7075**).
- **Non-heat-treatable wrought:** **1xxx** (pure Al), **3xxx** (Al-Mn), **4xxx** (Al-Si), **5xxx** (Al-Mg, marine).
- **Temper codes:** `F` as fabricated, `O` annealed, `H` strain-hardened, `W` solution heat-treated, `T4` solution treated + naturally aged, `T6` solution treated + artificially aged.

### 3.2 Copper alloys: brasses and bronzes

Copper (FCC, $\rho = 8.96\text{ g/cm}^3$, $T_m = 1085^\circ\text{C}$) has the second-highest electrical conductivity among metals (after silver) *(Callister ch. 11; Faires, materials ch.)*.

> [!info] Brass versus Bronze
> **Brasses** are Cu-**Zn** alloys; **bronzes** are Cu-**Sn** (or Cu-Al, Cu-Si, Cu-Be) alloys. *(Callister ch. 11)*

![[4.5-05-copper-zinc-alloy-ladder.png|540]]
*Fig. 7. Copper-zinc brasses by zinc content, with the $\alpha$-phase limit near 35 wt % Zn.*

Up to ~35 % Zn, brasses are ductile $\alpha$ (FCC) for cold working; above ~35 % Zn, $\beta$-phase appears so **Muntz metal** (60Cu-40Zn) is hot-worked:
- **Gilding metal** (80–95 Cu, 5–20 Zn): trim, coins.
- **Red brass** (85Cu-15Zn): plumbing, condenser tubes; resists dezincification.
- **Cartridge brass** (70Cu-30Zn): peak strength-ductility combination; deep drawing.
- **Yellow brass** (65Cu-35Zn): radiators, fasteners, fixtures.
- **Admiralty metal** (71Cu-28Zn-1Sn): saltwater condenser tubes.
- **Naval brass** (59Cu-40Zn-0.75Sn) and **Manganese bronze** (~60Cu-39Zn-1Mn, actually a brass): marine hardware, pump rods, valve stems.
- **Bronzes and cupronickels:** **phosphor bronze** (Cu-Sn-P), **gunmetal** (~88Cu-10Sn-2Zn), **silicon bronze** (*Everdur*), **aluminum bronze** (Cu-Al), **beryllium copper** (age-hardenable, non-sparking) and **cupronickel** (70Cu-30Ni).

> [!example] Worked Example 3. Density and atomic percent of 70-30 cartridge brass
> Cartridge brass contains 70.0 wt % Cu ($\rho_{\text{Cu}} = 8.96\text{ g/cm}^3$, $A_{\text{Cu}} = 63.55\text{ g/mol}$) and 30.0 wt % Zn ($\rho_{\text{Zn}} = 7.13\text{ g/cm}^3$, $A_{\text{Zn}} = 65.38\text{ g/mol}$). Estimate (a) the alloy density by the rule of mixtures, and (b) the atomic percent of zinc.
>
> **Basis.** $100\text{ g}$ of alloy ($70.0\text{ g Cu}$, $30.0\text{ g Zn}$).
>
> **Step 1. Alloy density.**
>
> $\rho_{\text{alloy}} = \dfrac{1}{\dfrac{w_{\text{Cu}}}{\rho_{\text{Cu}}} + \dfrac{w_{\text{Zn}}}{\rho_{\text{Zn}}}} = \dfrac{1}{\dfrac{0.70}{8.96\text{ g/cm}^3} + \dfrac{0.30}{7.13\text{ g/cm}^3}} = \dfrac{1}{0.07813 + 0.04208} = 8.32\text{ g/cm}^3$
>
> **Step 2. Atomic percent of zinc.**
>
> $n_{\text{Cu}} = \dfrac{70.0\text{ g}}{63.55\text{ g/mol}} = 1.1015\text{ mol} \qquad n_{\text{Zn}} = \dfrac{30.0\text{ g}}{65.38\text{ g/mol}} = 0.4589\text{ mol}$
>
> $\text{at}\%\text{ Zn} = \dfrac{0.4589}{1.1015 + 0.4589} \times 100 = 29.41\ \%$
>
> > [!success] Answer
> > (a) $\rho_{\text{alloy}} = 8.32\text{ g/cm}^3$ (measured value ~8.53 $\text{g/cm}^3$ due to solid-solution lattice contraction); (b) $29.41\text{ at}\%\text{ Zn}$.

### 3.3 Magnesium and titanium alloys

- **Magnesium (HCP, $\rho = 1.74\text{ g/cm}^3$, $T_m = 650^\circ\text{C}$):** **Lightest structural metal** (about two-thirds the density of aluminum). HCP structure limits room-temperature ductility, so forming is done warm; easy to machine, though fine chips are flammable (*Elektron* is a Mg-base alloy).
- **Titanium (HCP $\alpha$ below 882 deg C, BCC $\beta$ above; $\rho = 4.51\text{ g/cm}^3$, $T_m = 1668^\circ\text{C}$):** **Highest specific strength** among common structural metals, with strong corrosion resistance in chlorides from a $\text{TiO}_2$ passive film. **Ti-6Al-4V** is the primary aerospace and biomedical alloy *(Callister ch. 11)*.
- **Bearing and die-casting alloys:** **Babbitt** (white metal) is a soft Sn-Sb-Cu or Pb-Sb-Sn alloy whose hard intermetallic particles carry load while the soft matrix embeds grit. **Zamak 3** (~96 % Zn, 4 % Al) is the standard zinc die-casting alloy.

### 3.4 Nickel superalloys and refractory or noble metals

- **Nickel alloys and superalloys:** **Monel** (~67 % Ni, 30 % Cu; **K-Monel** adds ~3 % Al for age hardening) resists seawater and HF. **Inconel** (~76–80 % Ni, 14–16 % Cr, 6–8 % Fe) and **Nimonic** (~80 % Ni, 20 % Cr + Ti/Al) retain creep strength in gas turbines. **Nichrome** (~65–80 % Ni, 15–20 % Cr, balance Fe) is used for heating elements; **Hastelloy** (Ni-Mo-Cr) resists mineral acids. **Invar** (64 % Fe, 36 % Ni) has near-zero thermal expansion, and **Elinvar** has near-constant modulus *(ASM Handbook; Faires, materials ch.)*.
- **Refractory metals:** **Tungsten** (W, $T_m = 3422^\circ\text{C}$, highest melting point of all metals), **molybdenum** ($2623^\circ\text{C}$), **tantalum** ($3017^\circ\text{C}$) and **niobium** ($2468^\circ\text{C}$) are BCC metals used for filaments and rocket nozzles; they oxidize rapidly at high temperature unless coated.
- **Noble metals:** **Silver** (Ag, highest electrical and thermal conductivity), **gold** (Au, $\rho = 19.3\text{ g/cm}^3$) and **platinum** (Pt) resist oxidation and serve as contacts and catalysts.

---

## 4. Ceramics and glasses

### 4.1 Ceramic crystal structures and silicate networks

**Ceramics** are inorganic, nonmetallic compounds of metallic and nonmetallic elements held by **ionic** and/or **covalent** bonds *(Callister ch. 12)*. Simple **AX** ceramics (rock salt $\text{NaCl}$, $\text{MgO}$; cesium chloride $\text{CsCl}$; zinc blende $\text{ZnS}$, $\text{SiC}$) follow the cation-to-anion radius ratio rules covered in [[Atomic Structure, Bonding and Crystallography]].

Most commercial glasses, clays and refractories are **silicates** built from the $\text{SiO}_4^{4-}$ tetrahedron (one $\text{Si}^{4+}$ ion covalently/ionically bonded to four $\text{O}^{2-}$ corners). Sharing all four oxygen corners yields a 3D network of $\text{SiO}_2$ (silica).

![[4.5-07-silica-tetrahedron-and-glass-network.png|640]]
*Fig. 8. The $\text{SiO}_4^{4-}$ tetrahedral building block, crystalline silica with regular rings, and amorphous silica glass with a random network.*

- **Crystalline silica** (quartz, cristobalite, tridymite) has long-range periodic order. Quartz is also **piezoelectric**: mechanical stress generates an electric voltage.
- **Silica glass (fused silica)** has the same tetrahedral short-range order but lacks long-range periodicity. Adding **network modifiers** such as $\text{Na}_2\text{O}$ (soda) and $\text{CaO}$ (lime) breaks $\text{Si-O-Si}$ bridges, lowering the melting and working temperature to produce common **soda-lime glass** *(Callister ch. 12, 13)*.

### 4.2 Mechanical and thermal properties of ceramics

Because ionic/covalent bonds resist slip (dislocation motion requires breaking directional bonds or bringing like-charged ions adjacent), ceramics are **hard, stiff and brittle** at room temperature. Tensile strength is governed by surface flaws (Griffith cracks), so ceramics are tested in **three- or four-point bending** to measure **flexural strength** (modulus of rupture) rather than uniaxial tension, and they exhibit much higher **compressive strength** (~10$\times$ tensile) *(Callister ch. 12)*.

Ceramics also have low thermal conductivity and low thermal expansion compared with metals, though rapid cooling can induce **thermal shock** (surface tensile stress exceeding fracture strength). Thermal shock resistance improves with high thermal conductivity $k$, high fracture strength $\sigma_f$, low elastic modulus $E$ and low thermal expansion coefficient $\alpha$: $\text{TSR} \propto \sigma_f k / (E \alpha)$ *(Callister ch. 19)*.

### 4.3 Glass transition and thermal tempering

Unlike crystalline solids that freeze abruptly at $T_m$, an amorphous glass cools smoothly until molecular rearrangement freezes at the **glass transition temperature $T_g$**, marked by a slope change in specific volume *(Callister ch. 13)*:

![[4.5-08-specific-volume-vs-temperature.png|480]]
*Fig. 9. Specific volume versus temperature for crystalline ($T_m$), amorphous/glass ($T_g$) and semicrystalline ($T_g$ and $T_m$) solids.*

- **Glass annealing:** holding glass near $T_g$ and cooling slowly relieves internal thermal stresses.
- **Thermal tempering:** heating above $T_g$ and quenching both surfaces with air locks the surface into **residual compression** balanced by interior tension. Because cracks open only under tension, tempered glass is ~3–4$\times$ stronger in bending and shatters into small, dull cubes.
- **Laminated safety glass:** two glass sheets bonded to a polyvinyl butyral (PVB) interlayer that traps fragments upon cracking *(Callister ch. 13)*.

### 4.4 Refractories and abrasives

- **Refractories** withstand temperatures above $1500^\circ\text{C}$ without melting or reacting with furnace slags *(Callister ch. 13)*:
  - *Fireclay / high-alumina* ($\text{Al}_2\text{O}_3$-$\text{SiO}_2$): general furnace linings and crucibles.
  - *Silica* ($\text{SiO}_2$, acidic): steelmaking roofs and coke ovens.
  - *Basic* ($\text{MgO}$, magnesia-chrome, dolomite): basic oxygen steelmaking linings.
  - *Special* ($\text{ZrO}_2$, $\text{SiC}$, graphite): extreme-temperature crucibles.
- **Abrasives** wear away softer materials *(Callister ch. 13)*: natural diamond (10 Mohs, 1 carat = 200 mg) and emery/corundum ($\text{Al}_2\text{O}_3$); synthetic **alumina** ($\text{Al}_2\text{O}_3$, for steels), **silicon carbide** ($\text{SiC}$, for cast iron and ceramics), **cubic boron nitride** (CBN, for hardened steels) and synthetic diamond. Grinding wheels bond abrasive **grit** with a **vitrified** (clay/glass), resinoid or metal bond.
- **Cermets and cemented carbides:** hard ceramic particles (**tungsten carbide**, $\text{WC}$, or $\text{TiC}$) sintered in a ductile **cobalt** binder; they retain cutting ability up to ~1000 deg C *(Callister ch. 16)*.
- **Cements:** hydraulic Portland cement reacts with water (hydration) to set and harden at ambient temperature.

---

## 5. Polymers

### 5.1 Polymerization mechanisms and molecular weight

**Polymers** (*poly* = many, *meros* = part) are long-chain macromolecules built from repeating structural units (**mers**) linked by covalent bonds *(Callister ch. 14)*. Two polymerization mechanisms dominate engineering plastics:

1. **Addition (chain-growth) polymerization:** Bifunctional monomers containing a carbon-carbon double bond (e.g., ethylene $\text{C}_2\text{H}_4$) open their double bonds in rapid **initiation, propagation and termination** steps with **no byproduct** (polyethylene, polypropylene, PVC, polystyrene, PTFE).
2. **Condensation (step-growth) polymerization:** Two different bifunctional (or trifunctional) monomers react stepwise, usually **eliminating a small byproduct molecule** such as $\text{H}_2\text{O}$ or $\text{HCl}$ (nylon/polyamide, polyethylene terephthalate/polyester, phenolics, epoxies).

Because chain termination is statistical, synthetic polymers contain a distribution of chain lengths. Two averages describe molecular weight *(Callister ch. 14)*:

> [!info] Number-average and weight-average molecular weight
> $$\bar{M}_n = \sum x_i M_i \qquad \bar{M}_w = \sum w_i M_i = \frac{\sum x_i M_i^2}{\sum x_i M_i}$$
>
> where $x_i$ is the **number fraction** and $w_i = x_i M_i / \bar{M}_n$ is the **weight fraction** of chains in size interval $M_i$. The **polydispersity index (PDI)** measures breadth of the distribution ($\text{PDI} = \bar{M}_w / \bar{M}_n \ge 1$). The **degree of polymerization (DP)** is the average number of repeat units per chain:
>
> $$\text{DP}_n = \frac{\bar{M}_n}{m} \qquad \text{DP}_w = \frac{\bar{M}_w}{m}$$
>
> where $m$ is the repeat-unit (mer) molecular weight in g/mol. *(Callister ch. 14)*

> [!example] Worked Example 4. Polymer molecular weight, PDI and degree of polymerization (built on Callister ch. 14)
> A polyvinyl chloride (PVC, repeat unit $\text{C}_2\text{H}_3\text{Cl}$) sample has the number-fraction distribution below. Compute (a) $\bar{M}_n$, (b) $\bar{M}_w$ and PDI, and (c) $\text{DP}_n$ and $\text{DP}_w$. Also find the DP of polyethylene ($\text{C}_2\text{H}_4$) at $\bar{M}_n = 250{,}000\text{ g/mol}$.
>
> | $M_i$ (g/mol) | 10,000 | 20,000 | 30,000 | 40,000 | 50,000 | 60,000 |
> |---|---|---|---|---|---|---|
> | $x_i$ | 0.05 | 0.15 | 0.25 | 0.25 | 0.20 | 0.10 |
>
> **Basis.** Atomic weights $\text{C} = 12.011$, $\text{H} = 1.008$, $\text{Cl} = 35.45\text{ g/mol}$.
>
> **Step 1. Number-average molecular weight $\bar{M}_n$.**
>
> $\bar{M}_n = 0.05(10{,}000) + 0.15(20{,}000) + 0.25(30{,}000) + 0.25(40{,}000) + 0.20(50{,}000) + 0.10(60{,}000)$
>
> $\bar{M}_n = 500 + 3000 + 7500 + 10{,}000 + 10{,}000 + 6000 = 37{,}000\text{ g/mol}$
>
> **Step 2. Weight fractions $w_i = x_i M_i / \bar{M}_n$ and $\bar{M}_w$.**
>
> $w = [0.0135,\ 0.0811,\ 0.2027,\ 0.2703,\ 0.2703,\ 0.1622]$ (sum $= 1.000$)
>
> $\bar{M}_w = 0.0135(10{,}000) + 0.0811(20{,}000) + 0.2027(30{,}000) + 0.2703(40{,}000) + 0.2703(50{,}000) + 0.1622(60{,}000)$
>
> $\bar{M}_w = 41{,}892\text{ g/mol}$
>
> $\text{PDI} = \dfrac{41{,}892}{37{,}000} = 1.132$
>
> **Step 3. Degree of polymerization for PVC and PE.**
>
> $m_{\text{PVC}} = 2(12.011) + 3(1.008) + 35.45 = 62.496\text{ g/mol}$
>
> $\text{DP}_n = \dfrac{37{,}000\text{ g/mol}}{62.496\text{ g/mol}} = 592 \qquad \text{DP}_w = \dfrac{41{,}892\text{ g/mol}}{62.496\text{ g/mol}} = 670$
>
> $m_{\text{PE}} = 2(12.011) + 4(1.008) = 28.054\text{ g/mol} \qquad \text{DP}_{\text{PE}} = \dfrac{250{,}000}{28.054} = 8911$
>
> > [!success] Answer
> > $\bar{M}_n = 37{,}000\text{ g/mol}$, $\bar{M}_w = 41{,}892\text{ g/mol}$, $\text{PDI} = 1.132$, $\text{DP}_n = 592$, $\text{DP}_w = 670$; polyethylene at $250{,}000\text{ g/mol}$ has $\text{DP} = 8911$.

### 5.2 Molecular architecture and stereoregularity

Chain geometry controls packing, crystallinity and softening behavior *(Callister ch. 14)*:

![[4.5-09-polymer-chain-structures.png|640]]
*Fig. 10. Four polymer chain architectures: linear, branched, cross-linked and 3D network.*

- **Linear:** single chains held by secondary bonds (HDPE, PVC, nylon); pack tightly and crystallize readily.
- **Branched:** side branches push chains apart and lower density (LDPE).
- **Cross-linked:** covalent bridges tie adjacent chains (vulcanized rubber: 1–5 % S).
- **Network:** 3D covalent mesh (thermosets: epoxy, phenolics).

For asymmetric vinyl monomers (polypropylene), **tacticity** governs crystallinity: **isotactic** (side groups on one side) and **syndiotactic** (alternating sides) crystallize, whereas **atactic** (random) remains amorphous *(Callister ch. 14)*.

### 5.3 Crystallinity, $T_g$ versus $T_m$, and polymer classes

Polymer crystallinity is never 100 % because chain entanglements leave amorphous regions between folded-chain lamellae. Higher crystallinity increases density, stiffness, yield strength and chemical resistance *(Callister ch. 14)*. The **percent crystallinity by weight** from sample density $\rho_s$, pure crystalline density $\rho_c$ and pure amorphous density $\rho_a$ is:

$$\% \text{ crystallinity} = \frac{\rho_c(\rho_s - \rho_a)}{\rho_s(\rho_c - \rho_a)} \times 100$$

> [!example] Worked Example 5. Percent crystallinity of polyethylene from density (built on Callister ch. 14)
> For polyethylene, $\rho_c = 1.000\text{ g/cm}^3$ and $\rho_a = 0.870\text{ g/cm}^3$. Find the percent crystallinity of (a) an HDPE specimen with $\rho_s = 0.965\text{ g/cm}^3$ and (b) a medium-density specimen with $\rho_s = 0.940\text{ g/cm}^3$.
>
> **Basis.** Weight-fraction crystallinity formula.
>
> **Step 1. Sample with $\rho_s = 0.965\text{ g/cm}^3$.**
>
> $\% \text{ cryst} = \dfrac{1.000(0.965 - 0.870)}{0.965(1.000 - 0.870)} \times 100 = \dfrac{0.095}{0.12545} \times 100 = 75.7\ \%$
>
> **Step 2. Sample with $\rho_s = 0.940\text{ g/cm}^3$.**
>
> $\% \text{ cryst} = \dfrac{1.000(0.940 - 0.870)}{0.940(1.000 - 0.870)} \times 100 = \dfrac{0.070}{0.12220} \times 100 = 57.3\ \%$
>
> > [!success] Answer
> > (a) $75.7\ \%$ crystalline; (b) $57.3\ \%$ crystalline.

Polymers divide into three behavioral families *(Callister ch. 15; Askeland ch. 16)*:

| Class | Chain structure | Response to heat | Common board-tested examples and uses |
|---|---|---|---|
| **Thermoplastics** | Linear or branched; secondary interchain bonds | Soften reversibly on heating, harden on cooling; injection-molded and recyclable | **LDPE** (grocery bags, food wrap), **HDPE** (milk/detergent bottles), **PP** (housewares, labels), **PVC** (pipe, clear bottles), **PS** (Styrofoam cups, containers), **PA / Nylon** (gears, fibers), **PTFE / Teflon** (low-friction seals, non-stick) |
| **Thermosets** | Heavily cross-linked 3D covalent **network** | Cure irreversibly by heat/catalyst; **do not melt** on reheating (char instead) | **Epoxies** (composite matrices, adhesives), **Phenolics** (Bakelite electrical insulators), **Melamine**, **Unsaturated polyesters** |
| **Elastomers** | Lightly cross-linked amorphous coils above $T_g$ | Undergo large recoverable elastic strains ($> 200\ \%$ elongation) | **Natural rubber** (cis-polyisoprene from latex, vulcanized with S), **Neoprene** (polychloroprene, oil/heat-resistant), **Silicone**, **SBR** |

**Additives:** **plasticizers** are low-molecular-weight liquids added to stiff thermoplastics (such as PVC) to lower $T_g$ and increase flexibility; **stabilizers** prevent UV/thermal degradation; **fillers** (carbon black, silica, wood flour) lower cost or raise stiffness *(Callister ch. 15)*.

### 5.4 Viscoelasticity and mechanical behavior

Polymers exhibit **viscoelasticity**: their stress-strain response depends on both temperature and strain rate (combining elastic spring response with viscous dashpot flow). Below $T_g$, chain segments are frozen in a rigid **glassy** state; across $T_g$, the relaxation modulus drops by roughly three orders of magnitude into a **leathery** and then **rubbery plateau**, and above $T_m$ uncross-linked chains flow as a **viscous melt** *(Callister ch. 15)*:

![[4.5-10-polymer-modulus-vs-temperature.png|480]]
*Fig. 11. Log relaxation modulus versus temperature for amorphous, semicrystalline and lightly cross-linked polymers.*

![[4.5-11-polymer-stress-strain-types.png|480]]
*Fig. 12. Three characteristic polymer stress-strain curves: brittle (thermoset/glassy), plastic with yield, necking and cold drawing (semicrystalline thermoplastic), and elastomeric.*

> [!tip] Quick fact
> Polymers have coefficients of thermal expansion roughly **10 times higher** than metals and low thermal conductivity, so heat builds up quickly during machining. Thermoplastics are commonly shaped by **injection molding** and **extrusion**; thermosets by **compression** or **transfer molding**.

---

## 6. Composites

### 6.1 Classification of composites

A **composite** is a multiphase material engineered from two or more chemically distinct constituents (typically a continuous **matrix** surrounding a stiffer, stronger **dispersed phase**) whose combined properties outperform either constituent alone *(Callister ch. 16)*:

![[4.5-12-composite-classification.png|640]]
*Fig. 13. Classification of engineering composites into particle-reinforced, fiber-reinforced and structural families.*

1. **Particle-reinforced:**
   - *Large-particle:* particles carry a share of the load directly (e.g., **concrete** = aggregate + Portland cement; **cermets** = WC/TiC particles in Co binder).
   - *Dispersion-strengthened:* 10–100 nm oxide particles ($\text{ThO}_2$ in Ni, $\text{Al}_2\text{O}_3$ in Al) block dislocation motion.
2. **Fiber-reinforced:** high-modulus fibers (E-glass, carbon/graphite, aramid/**Kevlar**) embedded in a polymer (epoxy, polyester), metal or ceramic matrix. Continuous aligned fibers give maximum directional stiffness; discontinuous (short) fibers allow injection molding. **Whiskers** are single-crystal filaments grown from vapor with near-theoretical strength *(Callister ch. 16)*.
3. **Structural composites:**
   - *Laminates:* stacked plies of unidirectional fiber sheets oriented at alternating angles (e.g., $0^\circ / \pm 45^\circ / 90^\circ$) to reduce anisotropy.
   - *Sandwich panels:* two stiff, thin face sheets (Al or CFRP) bonded to a thick, lightweight **honeycomb** or foam core for maximum bending stiffness per unit weight.
   - *Clad metals:* two or more metal layers metallurgically bonded by rolling or explosive welding (e.g., Alclad).

### 6.2 Rule of mixtures and critical fiber length

For a continuous, unidirectional fiber composite loaded **parallel** to the fibers (**longitudinal / isostrain**, $\varepsilon_c = \varepsilon_f = \varepsilon_m$), the composite modulus $E_{cl}$ and strength/density follow the **upper-bound rule of mixtures** *(Callister ch. 16)*:

$$E_{cl} = E_m V_m + E_f V_f \qquad \rho_c = \rho_m V_m + \rho_f V_f \qquad V_m + V_f = 1$$

The load ratio carried by fibers versus matrix is:

$$\frac{F_f}{F_m} = \frac{E_f V_f}{E_m V_m} \qquad \frac{F_f}{F_c} = \frac{E_f V_f}{E_m V_m + E_f V_f}$$

When loaded **perpendicular** to the fibers (**transverse / isostress**, $\sigma_c = \sigma_f = \sigma_m$), the **lower-bound rule of mixtures** governs:

$$\frac{1}{E_{ct}} = \frac{V_m}{E_m} + \frac{V_f}{E_f}$$

![[4.5-13-rule-of-mixtures-bounds.png|480]]
*Fig. 14. Longitudinal (isostrain, upper bound) and transverse (isostress, lower bound) elastic modulus of glass-fiber-reinforced epoxy as a function of fiber volume fraction $V_f$.*

For **discontinuous fibers**, effective load transfer from matrix to fiber requires fiber length $l$ to exceed the **critical fiber length** $l_c$:

$$l_c = \frac{\sigma_f^* d}{2 \tau_c}$$

where $\sigma_f^*$ is the fiber tensile strength, $d$ is the fiber diameter and $\tau_c$ is the smaller of the fiber-matrix bond strength or the matrix shear yield strength. For randomly oriented discontinuous fibers, a modified rule of mixtures applies an **efficiency factor $K$** (typically $K = 0.2$ for 3D random or $0.375$ for 2D planar random): $E_{cd} = K E_f V_f + E_m V_m$ *(Callister ch. 16)*.

> [!example] Worked Example 6. Glass-epoxy composite modulus, load sharing and critical fiber length (built on Callister ch. 16)
> Continuous aligned E-glass fibers ($E_f = 69.0\text{ GPa}$, $\rho_f = 2.50\text{ g/cm}^3$) occupy $V_f = 0.30$ in an epoxy matrix ($E_m = 3.4\text{ GPa}$, $\rho_m = 1.20\text{ g/cm}^3$).
> (a) Compute the longitudinal modulus $E_{cl}$, transverse modulus $E_{ct}$, density $\rho_c$, fiber-to-matrix load ratio $F_f/F_m$ and fiber load fraction $F_f/F_c$.
> (b) If the fiber strength is $\sigma_f^* = 2000\text{ MPa}$, diameter $d = 0.010\text{ mm}$ and interfacial shear strength $\tau_c = 20\text{ MPa}$, find the critical fiber length $l_c$.
> (c) Estimate the modulus $E_{cd}$ if the same $V_f = 0.30$ fibers were discontinuous and 3D-randomly oriented ($K = 0.20$), and recompute $E_{cl}$ and $E_{ct}$ at $V_f = 0.40$.
>
> **Basis.** Isostrain upper bound, isostress lower bound, and discontinuous efficiency model; $V_m = 1 - 0.30 = 0.70$.
>
> **Step 1. Longitudinal and transverse moduli at $V_f = 0.30$.**
>
> $E_{cl} = (3.4\text{ GPa})(0.70) + (69.0\text{ GPa})(0.30) = 2.38 + 20.70 = 23.08\text{ GPa}$
>
> $E_{ct} = \left(\dfrac{0.70}{3.4\text{ GPa}} + \dfrac{0.30}{69.0\text{ GPa}}\right)^{-1} = (0.20588 + 0.00435)^{-1} = 4.76\text{ GPa}$
>
> **Step 2. Load sharing and composite density.**
>
> $\dfrac{F_f}{F_m} = \dfrac{69.0(0.30)}{3.4(0.70)} = \dfrac{20.70}{2.38} = 8.70 \qquad \dfrac{F_f}{F_c} = \dfrac{20.70}{23.08} = 0.897\ (89.7\ \%)$
>
> $\rho_c = (2.50\text{ g/cm}^3)(0.30) + (1.20\text{ g/cm}^3)(0.70) = 0.75 + 0.84 = 1.59\text{ g/cm}^3$
>
> **Step 3. Critical fiber length and random discontinuous modulus.**
>
> $l_c = \dfrac{(2000\text{ MPa})(0.010\text{ mm})}{2(20\text{ MPa})} = 0.50\text{ mm}$
>
> $E_{cd} = 0.20(69.0\text{ GPa})(0.30) + (3.4\text{ GPa})(0.70) = 4.14 + 2.38 = 6.52\text{ GPa}$
>
> **Step 4. Bounds at $V_f = 0.40$ ($V_m = 0.60$).**
>
> $E_{cl} = 3.4(0.60) + 69.0(0.40) = 29.64\text{ GPa} \qquad E_{ct} = \left(\dfrac{0.60}{3.4} + \dfrac{0.40}{69.0}\right)^{-1} = 5.49\text{ GPa}$
>
> > [!success] Answer
> > (a) $E_{cl} = 23.08\text{ GPa}$, $E_{ct} = 4.76\text{ GPa}$, $F_f/F_m = 8.70$ ($89.7\ \%$ of load in fibers), $\rho_c = 1.59\text{ g/cm}^3$; (b) $l_c = 0.50\text{ mm}$; (c) $E_{cd} = 6.52\text{ GPa}$; at $V_f = 0.40$, $E_{cl} = 29.64\text{ GPa}$ and $E_{ct} = 5.49\text{ GPa}$.

---

## 7. Corrosion and degradation

### 7.1 Electrochemical cells and the Nernst equation

**Corrosion** of metals is an electrochemical process requiring four elements: an **anode** (where oxidation releases electrons: $\text{M} \to \text{M}^{n+} + n e^-$), a **cathode** (where reduction consumes electrons), an **electrolyte** (ionic path) and a **metallic electrical path** (electron path) *(Callister ch. 17)*. Removing any one of the four stops corrosion.

![[4.5-14-zn-cu-galvanic-cell.png|540]]
*Fig. 15. Standard Zn-Cu electrochemical cell showing oxidation at the zinc anode, reduction at the copper cathode, external electron flow and ion transport through the salt bridge.*

At standard conditions (25 deg C, 1 M ion concentrations), the standard cell potential is:

$$E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}} \qquad \Delta G^\circ = -n F E^\circ_{\text{cell}}$$

where $n$ is electrons transferred per mole of reaction and Faraday's constant is $F = 96{,}485\text{ C/mol}$. A positive $E^\circ_{\text{cell}}$ (negative $\Delta G^\circ$) means the reaction is spontaneous. At non-standard ion concentrations at 25 deg C (298 K), the **Nernst equation** adjusts the cell potential *(Callister ch. 17)*:

$$E_{\text{cell}} = E^\circ_{\text{cell}} - \frac{0.05916}{n} \log_{10} Q \qquad Q = \frac{[\text{anode ion}]^a}{[\text{cathode ion}]^c}$$

> [!example] Worked Example 7. Standard cell potential, Gibbs energy and Nernst equation (built on Callister ch. 17)
> Consider a Zn-Cu galvanic cell ($\text{Zn} + \text{Cu}^{2+} \to \text{Zn}^{2+} + \text{Cu}$) with $E^\circ_{\text{Cu}^{2+}/\text{Cu}} = +0.340\text{ V}$ and $E^\circ_{\text{Zn}^{2+}/\text{Zn}} = -0.763\text{ V}$.
> (a) Find $E^\circ_{\text{cell}}$ and $\Delta G^\circ$.
> (b) Find $E_{\text{cell}}$ at 25 deg C when $[\text{Zn}^{2+}] = 0.10\text{ M}$ and $[\text{Cu}^{2+}] = 0.0010\text{ M}$.
> (c) What is $E^\circ_{\text{cell}}$ for an Fe-Cd couple ($E^\circ_{\text{Cd}} = -0.403\text{ V}$, $E^\circ_{\text{Fe}} = -0.440\text{ V}$), and which metal corrodes?
>
> **Basis.** $n = 2$ electrons; $F = 96{,}485\text{ C/mol}$; $25^\circ\text{C}$.
>
> **Step 1. Standard potential and $\Delta G^\circ$ for Zn-Cu.**
>
> $E^\circ_{\text{cell}} = 0.340\text{ V} - (-0.763\text{ V}) = 1.103\text{ V}$
>
> $\Delta G^\circ = -(2)(96{,}485\text{ C/mol})(1.103\text{ V}) = -212{,}846\text{ J/mol} = -212.8\text{ kJ/mol}$
>
> **Step 2. Non-standard Nernst potential.**
>
> $E_{\text{cell}} = 1.103\text{ V} - \dfrac{0.05916}{2} \log_{10}\!\left(\dfrac{0.10\text{ M}}{0.0010\text{ M}}\right) = 1.103 - 0.02958(2.000) = 1.044\text{ V}$
>
> **Step 3. Fe-Cd standard couple.**
>
> $E^\circ_{\text{cell}} = -0.403\text{ V} - (-0.440\text{ V}) = +0.037\text{ V}$
>
> Iron has the more negative potential, so **iron is the anode** and corrodes while cadmium is the cathode.
>
> > [!success] Answer
> > (a) $E^\circ_{\text{cell}} = 1.103\text{ V}$, $\Delta G^\circ = -212.8\text{ kJ/mol}$; (b) $E_{\text{cell}} = 1.044\text{ V}$; (c) Fe-Cd $E^\circ_{\text{cell}} = 0.037\text{ V}$, with iron acting as the anode.

### 7.2 Standard EMF series versus galvanic series

The **standard EMF series** ranks pure metals in 1 M solutions of their own ions at 25 deg C relative to the standard hydrogen electrode (SHE, $0.000\text{ V}$), whereas the **galvanic series** ranks actual commercial alloys in a real electrolyte such as flowing seawater *(Callister ch. 17)*:

![[4.5-15-standard-emf-series.png|480]]
*Fig. 16. Standard EMF series of common metals at 25 deg C relative to the standard hydrogen electrode.*

![[4.5-16-galvanic-series-seawater.png|480]]
*Fig. 17. Galvanic series of commercial metals and alloys in flowing seawater, showing passive stainless steels near the noble end and active stainless steels near steel.*

> [!warning] EMF series versus seawater galvanic series
> The EMF series cannot predict alloy behavior in real environments. In seawater, **passive 304 and 316 stainless steels** sit near the noble end because of their $\text{Cr}_2\text{O}_3$ film, whereas **active** (film-damaged) stainless steels drop down beside carbon steel. Always use the **galvanic series** for real alloy couples.

### 7.3 Corrosion rates and Faraday's law

Uniform corrosion is measured as **corrosion penetration rate (CPR)** in mm/yr or mils per year (mpy, $1\text{ mil} = 0.001\text{ in}$) *(Callister ch. 17)*:

$$\text{CPR} = \frac{K W}{\rho A t}$$

where $W$ is weight loss in **mg**, $\rho$ is density in $\text{g/cm}^3$, $A$ is exposed area, $t$ is exposure time in **hours**, and $K = 87.6$ (for $A$ in $\text{cm}^2$, $\text{CPR}$ in **mm/yr**) or $K = 534$ (for $A$ in $\text{in}^2$, $\text{CPR}$ in **mpy**). By Faraday's law, corrosion rate also corresponds to an anodic **corrosion current density** $i = \dot{m}_{\text{flux}} n F / M$.

> [!example] Worked Example 8. Corrosion penetration rate and Faraday current density (built on Callister ch. 17)
> A mild steel plate ($\rho = 7.87\text{ g/cm}^3$, $M = 55.85\text{ g/mol}$, $n = 2$) of area $A = 100\text{ cm}^2$ loses $W = 2500\text{ mg}$ over $t = 1000\text{ h}$. Find (a) CPR in mm/yr and mpy, and (b) the equivalent corrosion current density $i$ in $\text{A/m}^2$.
>
> **Basis.** $1\text{ in}^2 = 6.4516\text{ cm}^2$; $1\text{ yr} = 365 \times 24 \times 3600 = 3.1536\times 10^7\text{ s}$; $F = 96{,}485\text{ C/mol}$.
>
> **Step 1. CPR in mm/yr and mpy.**
>
> $\text{CPR}_{\text{mm/yr}} = \dfrac{87.6(2500\text{ mg})}{(7.87\text{ g/cm}^3)(100\text{ cm}^2)(1000\text{ h})} = 0.2783\text{ mm/yr}$
>
> $A_{\text{in}^2} = \dfrac{100\text{ cm}^2}{6.4516\text{ cm}^2/\text{in}^2} = 15.500\text{ in}^2$
>
> $\text{CPR}_{\text{mpy}} = \dfrac{534(2500\text{ mg})}{(7.87\text{ g/cm}^3)(15.500\text{ in}^2)(1000\text{ h})} = 10.94\text{ mpy}$
>
> (Quick check: $0.2783\text{ mm/yr} / 0.0254\text{ mm/mil} = 10.96\text{ mpy}$, matching within rounding of $K$.)
>
> **Step 2. Equivalent corrosion current density.**
>
> Mass flux at $0.278\text{ mm/yr}$:
>
> $\dot{m}'' = \dfrac{(0.278 \times 10^{-3}\text{ m/yr})(7870\text{ kg/m}^3)}{3.1536\times 10^7\text{ s/yr}} = 6.938\times 10^{-8}\text{ kg/(m}^2\cdot\text{s)}$
>
> $i = \dfrac{(6.938\times 10^{-8}\text{ kg/m}^2\cdot\text{s})(2)(96{,}485\text{ C/mol})}{55.85\times 10^{-3}\text{ kg/mol}} = 0.240\text{ A/m}^2$
>
> > [!success] Answer
> > (a) $\text{CPR} = 0.278\text{ mm/yr} = 10.94\text{ mpy}$; (b) $i = 0.240\text{ A/m}^2$.

### 7.4 Polarization and passivation

When current flows, electrode potentials shift from equilibrium (**polarization**) through **activation polarization** (charge-transfer rate step) or **concentration polarization** (ion diffusion limit) *(Callister ch. 17)*.

In **passivating metals** (stainless steel, Ti, Al, Cr, Ni), raising the potential past a critical value forms a thin, protective oxide film that drops corrosion current density by orders of magnitude in the **passive region**, until film breakdown occurs in the **transpassive** region:

![[4.5-18-active-passive-polarization.png|480]]
*Fig. 18. Schematic active-passive polarization curve showing active dissolution, active-passive transition, the low-rate passive plateau and transpassive breakdown.*

For high-temperature dry oxidation, whether an oxide scale protects the underlying metal is predicted by the **Pilling-Bedworth ratio (PBR)** *(Callister ch. 17)*:

$$\text{PBR} = \frac{V_{\text{oxide}}}{V_{\text{metal consumed}}} = \frac{M_{\text{ox}} \rho_m}{n M_m \rho_{\text{ox}}}$$

where $n$ is the number of metal atoms per formula unit of oxide (e.g., $n = 2$ for $\text{Al}_2\text{O}_3$, $n = 1$ for $\text{MgO}$).
- $\text{PBR} < 1$: oxide occupies less volume than the metal consumed; **porous, cracked, non-protective**.
- $1 \le \text{PBR} \le 2$: mild compressive stress keeps the film **adherent and protective**.
- $\text{PBR} > 2$: excessive compressive stress causes the scale to **buckle and spall off**.

> [!example] Worked Example 9. Pilling-Bedworth ratio for Al, Mg and Cr (built on Callister ch. 17)
> Compute the Pilling-Bedworth ratio for:
> (a) $\text{Al} \to \text{Al}_2\text{O}_3$ ($M_{\text{ox}} = 101.96$, $\rho_{\text{ox}} = 3.97$, $M_{\text{Al}} = 26.98$, $\rho_{\text{Al}} = 2.70$, $n = 2$)
> (b) $\text{Mg} \to \text{MgO}$ ($M_{\text{ox}} = 40.30$, $\rho_{\text{ox}} = 3.58$, $M_{\text{Mg}} = 24.31$, $\rho_{\text{Mg}} = 1.74$, $n = 1$)
> (c) $\text{Cr} \to \text{Cr}_2\text{O}_3$ ($M_{\text{ox}} = 151.99$, $\rho_{\text{ox}} = 5.22$, $M_{\text{Cr}} = 52.00$, $\rho_{\text{Cr}} = 7.19$, $n = 2$).
>
> **Basis.** Molar masses in g/mol and densities in $\text{g/cm}^3$.
>
> **Step 1. Aluminum.**
>
> $\text{PBR}_{\text{Al}} = \dfrac{(101.96)(2.70)}{2(26.98)(3.97)} = 1.285$ (protective)
>
> **Step 2. Magnesium.**
>
> $\text{PBR}_{\text{Mg}} = \dfrac{(40.30)(1.74)}{1(24.31)(3.58)} = 0.806$ (porous, non-protective)
>
> **Step 3. Chromium.**
>
> $\text{PBR}_{\text{Cr}} = \dfrac{(151.99)(7.19)}{2(52.00)(5.22)} = 2.013$ (borderline near 2; thin ambient $\text{Cr}_2\text{O}_3$ passive films are protective, though thick high-temperature scales can spall)
>
> > [!success] Answer
> > $\text{PBR}_{\text{Al}} = 1.29$ (protective), $\text{PBR}_{\text{Mg}} = 0.81$ (porous, non-protective), $\text{PBR}_{\text{Cr}} = 2.01$ (borderline).

### 7.5 Eight forms of corrosion

Board exams test both mechanisms and classic alloy-environment pairs across the eight standard forms of corrosion *(Callister ch. 17)*:

![[4.5-17-forms-of-corrosion.png|640]]
*Fig. 19. Schematic mechanisms of six localized and environmentally assisted corrosion forms: pitting, crevice, galvanic, intergranular, dealloying and stress-corrosion cracking.*

1. **Uniform attack:** even electrochemical thinning (rusting of unprotected steel); predictable by corrosion allowance.
2. **Galvanic corrosion:** dissimilar metals coupled in an electrolyte; the anodic metal corrodes faster when the **cathode-to-anode area ratio $A_c / A_a$ is large**.
3. **Crevice corrosion:** stagnant electrolyte under gaskets, lap joints or bolt heads becomes $\text{O}_2$-depleted and acts as a concentrated anode.
4. **Pitting:** localized penetration (chlorides on stainless steel or Al); hard to detect before perforation.
5. **Intergranular corrosion:** grain-boundary attack, such as **weld decay** of sensitized austenitic stainless steel.
6. **Selective leaching (dealloying):** preferential dissolution of one element, such as **dezincification** of brass or **graphitic corrosion** of gray iron.
7. **Erosion-corrosion and fretting:** combined fluid wear and electrochemical attack in piping bends, or **fretting corrosion** under high contact pressure with minute vibration.
8. **Stress-corrosion cracking (SCC) and hydrogen embrittlement:** combined **tensile stress** and a specific medium (**chlorides on austenitic SS**, **ammonia on brass**, **caustic on carbon steel**). **Hydrogen embrittlement** causes delayed brittle fracture in high-strength steels.

> [!example] Worked Example 10. Galvanic area-ratio effect (built on Callister ch. 17)
> Copper and steel plates are coupled in seawater. Compare the relative anodic current density on steel for (a) $A_{\text{Cu}}/A_{\text{steel}} = 10:1$ (steel rivets in copper sheet) versus (b) $A_{\text{Cu}}/A_{\text{steel}} = 1:10$ (copper rivets in steel plate).
>
> **Basis.** $I_c = i_c A_c = I_a = i_a A_a$, so $i_a = i_c (A_c / A_a)$.
>
> **Step 1. Large cathode, small anode ($10:1$).**
>
> $\dfrac{i_a}{i_c} = \dfrac{A_c}{A_a} = 10$ (rapid rivet failure).
>
> **Step 2. Small cathode, large anode ($1:10$).**
>
> $\dfrac{i_a}{i_c} = \dfrac{A_c}{A_a} = 0.1$ (attack spread thinly over the steel plate).
>
> > [!success] Answer
> > $10:1$ concentrates attack to $10\,i_c$; $1:10$ dilutes it to $0.1\,i_c$ (fasteners should be more noble than the plates).

### 7.6 Corrosion prevention and cathodic protection

Corrosion control uses five strategies *(Callister ch. 17; ASM Handbook)*:
- **Design and selection:** avoid unfavorable galvanic couples, eliminate crevices, keep fasteners noble to plates.
- **Inhibitors:** additives (chromates, nitrites, amines) that slow anodic or cathodic reactions in closed loops.
- **Coatings:** **galvanizing** (Zn by hot-dip, electroplating or **sherardizing** in Zn dust), **parkerizing** (phosphate coat on steel), **anodizing** (workpiece is the **anode** in an acid bath to thicken $\text{Al}_2\text{O}_3$ on Al/Mg), and organic paints (UV degradation causes **chalking**).
- **Cathodic protection:** forces the protected structure to act as the **cathode** using a **sacrificial anode** (**Mg** or **Zn**) or an **impressed-current DC rectifier** with an inert anode (graphite or high-Si cast iron):

![[4.5-19-cathodic-protection.png|640]]
*Fig. 20. Cathodic protection of a buried steel pipe using (left) a sacrificial Mg anode and (right) an impressed-current DC rectifier.*

> [!example] Worked Example 11. Sacrificial zinc anode life (built on Callister ch. 17)
> A buried steel pipeline is protected by a $10\text{ kg}$ sacrificial zinc anode ($M_{\text{Zn}} = 65.38\text{ g/mol}$, $n = 2$) supplying a steady protective current of $I = 0.20\text{ A}$. Compute the total charge capacity $Q$ and the service life in years at (a) $100\ \%$ anode efficiency and (b) $90\ \%$ anode efficiency.
>
> **Basis.** Faraday's law $Q = (m / M) n F$ with $F = 96{,}485\text{ C/mol}$; $1\text{ yr} = 3.1536\times 10^7\text{ s}$.
>
> **Step 1. Total charge capacity $Q$.**
>
> $Q = \dfrac{10{,}000\text{ g}}{65.38\text{ g/mol}} \times (2)(96{,}485\text{ C/mol}) = 2.9515\times 10^7\text{ C}$
>
> **Step 2. Service life at $I = 0.20\text{ A}$.**
>
> $t_{100\%} = \dfrac{2.9515\times 10^7\text{ C}}{(0.20\text{ C/s})(3.1536\times 10^7\text{ s/yr})} = 4.68\text{ yr}$
>
> $t_{90\%} = 0.90(4.68\text{ yr}) = 4.21\text{ yr}$
>
> > [!success] Answer
> > $Q = 2.95\times 10^7\text{ C}$; service life is $4.68\text{ yr}$ at $100\ \%$ efficiency or $4.21\text{ yr}$ at $90\ \%$ efficiency.

---

## 8. Self-checks

> [!question]- 1. Why does gray cast iron have much lower tensile strength than ductile cast iron of nearly the same composition?
> > [!success]- Answer
> > Gray iron contains sharp-tipped **graphite flakes** that act as internal notches under tension and cause brittle fracture at low tensile stress. Magnesium or cerium inoculation turns those flakes into **graphite spheres**, removing the sharp crack tips so the matrix can yield.

> [!question]- 2. An austenitic 304 stainless steel pipe fails by corrosion beside the weld bead while the weld metal stays intact. What happened and how is it prevented?
> > [!success]- Answer
> > This is **weld decay** (intergranular corrosion). The heat-affected zone spent time between 500 and 850 deg C, precipitating $\text{Cr}_{23}\text{C}_6$ along grain boundaries and depleting adjacent metal below ~12 % Cr. Prevent it with low-carbon **304L** ($\le 0.03\ \%\text{ C}$), Ti/Nb-stabilized grades (**321**, **347**), or post-weld solution annealing and quenching.

> [!question]- 3. Why is "manganese bronze" listed on the copper-zinc brass ladder rather than with tin bronzes?
> > [!success]- Answer
> > Manganese bronze is nominally ~60 % Cu, ~39 % Zn and ~1 % Mn, so its principal alloying element is **zinc**. That makes it a high-strength $\alpha + \beta$ **brass** rather than a copper-tin bronze.

> [!question]- 4. How does thermal tempering strengthen soda-lime glass without changing its composition?
> > [!success]- Answer
> > Heating above $T_g$ and quenching both faces with air locks the rigid surfaces into **residual compressive stress** once the hot interior cools and contracts. Applied bending tension must overcome this surface compression before surface flaws can open.

> [!question]- 5. Two polyethylene samples have the same $\bar{M}_n = 150{,}000\text{ g/mol}$, yet Sample A is stiffer and denser ($0.962\text{ g/cm}^3$) than Sample B ($0.920\text{ g/cm}^3$). Why?
> > [!success]- Answer
> > Sample A is **linear** (HDPE), so chains pack tightly with high **percent crystallinity**. Sample B is **branched** (LDPE), where side branches obstruct packing and lower both crystallinity and density.

> [!question]- 6. For glass-epoxy ($E_f = 69\text{ GPa}$, $E_m = 3.4\text{ GPa}$, $V_f = 0.30$), why is the transverse modulus ($4.76\text{ GPa}$) barely higher than pure epoxy ($3.4\text{ GPa}$)?
> > [!success]- Answer
> > Under transverse loading (**isostress**), the load passes in series through matrix and fiber, so the compliant matrix dominates $E_{ct}$. Only longitudinal (**isostrain**) loading forces fibers and matrix to stretch together so the fibers carry 89.7 % of the load.

> [!question]- 7. Why should fasteners always be more noble than the structural plates they join in seawater?
> > [!success]- Answer
> > By the **area-ratio effect**, if small fasteners are anodic to a large plate, the cathodic reduction current on the plate concentrates onto the tiny fastener area ($i_a = i_c A_c / A_a$) and causes rapid failure. Making the fasteners cathodic spreads anodic current thinly over the large plate.

> [!question]- 8. In anodizing aluminum, is the aluminum part the anode or the cathode?
> > [!success]- Answer
> > In **anodizing**, the aluminum workpiece is the **anode** in an acid bath so controlled oxidation thickens its $\text{Al}_2\text{O}_3$ film. In **electroplating** and **cathodic protection**, the workpiece is the **cathode**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. AISI/SAE code decoding and steel/cast-iron carbon ranges**

- **Spot it:** "AISI 4140", "SAE 2317", "18-8 stainless", "carbon content", "alloy family".
- **3-Minute Steps:**
  1. Read the **last two digits** (`ZZ`) as **0.ZZ wt % C** (3 digits in `52100` = `1.00 % C`).
  2. Read the **first two digits** (`XY`): `10` = plain C, `11` = free-machining S, `13` = Mn, `23` = ~3.5 % Ni, `40/44` = Mo, `41` = Cr-Mo, `43` = Ni-Cr-Mo, `51/52` = Cr, `61` = Cr-V, `86/87/94` = Ni-Cr-Mo, `92` = Si-Mn.
  3. Match carbon level: $< 0.25$–$0.30$ % low-C, $0.30$–$0.60$ % medium-C, $> 0.60$ % high-C, $2.0$–$4.0$ % cast iron.
- **Traps and conventions:** watch for decimal-versus-percent slips in older MCQ keys (e.g., `3 % Ni` in 2317, not `0.03 %`; `0.95 % C` in 1095, not `0.0095 %`).
- **Sanity check:** plain carbon steels (`10xx`) have `0` in the second digit; no steel has $> 2.14\ \%\text{ C}$.

**Pattern 2. Plate/block weight, UTS from HB, and Carbon Equivalent**

- **Spot it:** "estimated weight of plate", "HB = ...", "carbon equivalent", "weldability".
- **3-Minute Steps:**
  1. Plate weight: convert thickness, width and length to **inches**, multiply $V \times 0.2836\text{ lb/in}^3$ (for steel; or $W_{\text{CI}} = V_{\text{ft}^3} \times \text{SG} \times 62.4$). Multiply lb by $0.45359$ for kg.
  2. Brinell to UTS: $\text{UTS}\,(\text{ksi}) \approx 0.50\,\text{HB}$; $\text{UTS}\,(\text{MPa}) \approx 3.45\,\text{HB}$.
  3. $\text{CE}_{\text{IIW}} = \%\text{C} + \%\text{Mn}/6 + (\%\text{Cr}+\%\text{Mo}+\%\text{V})/5 + (\%\text{Ni}+\%\text{Cu})/15$.
- **Traps and conventions:** plate thickness is often in **inches** while width/length are in **feet**; convert feet $\times 12$ before multiplying.
- **Sanity check:** a $1\text{ ft} \times 1\text{ ft} \times 1\text{ in}$ steel plate weighs $40.83\text{ lb}$ ($\approx 40.8\text{ lb/ft}^2$ per inch of thickness).

**Pattern 3. Polymer molecular weight ($\bar{M}_n$, $\bar{M}_w$, DP) and crystallinity**

- **Spot it:** "number-average", "weight-average", "degree of polymerization", "percent crystallinity from density".
- **3-Minute Steps:**
  1. Compute $\bar{M}_n = \sum x_i M_i$, then $w_i = x_i M_i / \bar{M}_n$, then $\bar{M}_w = \sum w_i M_i$, $\text{PDI} = \bar{M}_w / \bar{M}_n$.
  2. Mer weight $m$ from atomic weights ($\text{PE} = 28.05$, $\text{PVC} = 62.50$ g/mol); $\text{DP}_n = \bar{M}_n / m$.
  3. $\% \text{ cryst} = 100\,\rho_c(\rho_s - \rho_a) / [\rho_s(\rho_c - \rho_a)]$.
- **Traps and conventions:** $\bar{M}_w \ge \bar{M}_n$ always ($\text{PDI} \ge 1$); never use $x_i$ in the $\bar{M}_w$ sum without multiplying by $M_i / \bar{M}_n$.
- **Sanity check:** $\rho_s$ must lie strictly between $\rho_a$ and $\rho_c$.

**Pattern 4. Composite rule of mixtures**

- **Spot it:** "continuous fibers", "longitudinal / transverse modulus", "load carried by fibers", "critical fiber length".
- **3-Minute Steps:**
  1. $V_m = 1 - V_f$.
  2. Longitudinal (isostrain): $E_{cl} = E_m V_m + E_f V_f$; $F_f/F_m = (E_f V_f)/(E_m V_m)$.
  3. Transverse (isostress): $E_{ct} = (V_m/E_m + V_f/E_f)^{-1}$.
  4. Critical length: $l_c = \sigma_f^* d / (2\tau_c)$.
- **Traps and conventions:** use **volume fractions** ($V_f$), not weight fractions, unless converted by densities first.
- **Sanity check:** $E_m < E_{ct} < E_{cl} < E_f$.

**Pattern 5. Electrochemistry, CPR, PBR and sacrificial anode life**

- **Spot it:** "cell potential", "Nernst", "corrosion penetration rate", "mpy", "Pilling-Bedworth", "sacrificial anode".
- **3-Minute Steps:**
  1. Cell potential: $E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$; Nernst at 25 deg C: $E = E^\circ - (0.05916/n)\log_{10}([\text{anode}]/[\text{cathode}])$.
  2. CPR: $87.6\,W/(\rho A t)$ in mm/yr ($W$ mg, $\rho$ g/cm$^3$, $A$ cm$^2$, $t$ h); $534\,W/(\rho A t)$ in mpy ($A$ in$^2$).
  3. Anode life: $Q = (m/M)nF$, then $t = (\eta Q)/I$.
  4. $\text{PBR} = (M_{\text{ox}}\rho_m)/(n M_m \rho_{\text{ox}})$.
- **Traps and conventions:** watch $W$ in **mg** (not grams) in the CPR formula, and area in $\text{cm}^2$ vs $\text{in}^2$.
- **Sanity check:** $1\text{ mm/yr} = 39.37\text{ mpy}$; protective PBR lies in $1$ to $2$.

**Pattern 6. High-frequency recognition items (no calculation)**

| Question asks | Answer |
|---|---|
| Blast furnace product; cupola product; puddling furnace product | Pig iron; cast iron; wrought iron |
| Main alloying element in HSS (18-4-1); imparts red hardness | Tungsten (with Cr, V, Co) |
| Minimum Cr in stainless steel; "18-8" stainless | 10.5 to 12 % Cr; 18 % Cr, 8 % Ni (302/304) |
| Cast iron with Mg/Ce inoculation; annealed white iron; worm-like graphite | Ductile (nodular); malleable; compacted graphite (CGI) |
| Aluminum wrought series: Cu / Mn / Si / Mg / Mg+Si / Zn | 2xxx / 3xxx / 4xxx / 5xxx / 6xxx / 7xxx |
| Brass vs bronze; Muntz metal; Admiralty metal | Cu-Zn vs Cu-Sn; 60Cu-40Zn; 71Cu-28Zn-1Sn |
| Lightest structural metal; highest specific strength; highest $T_m$ | Magnesium; titanium; tungsten |
| Best electrical conductor; piezoelectric crystal | Silver; quartz |
| Thermoplastic vs thermoset; vulcanization cross-linker | Softens reversibly vs cures irreversibly (network); sulfur |
| Galvanizing; sherardizing; parkerizing; anodizing | Zn coating; Zn dust tumbling; phosphate coat; anodic oxide on Al/Mg |

---

## Appendix A. Formula sheet

**Carbon equivalent and steel estimates**

$$\text{CE}_{\text{IIW}} = \%\text{C} + \frac{\%\text{Mn}}{6} + \frac{\%\text{Cr} + \%\text{Mo} + \%\text{V}}{5} + \frac{\%\text{Ni} + \%\text{Cu}}{15} \qquad \text{CE}_{\text{cast}} = \%\text{C} + \frac{\%\text{Si} + \%\text{P}}{3}$$

$$\rho_{\text{steel}} = 0.2836\text{ lb/in}^3 \approx 7850\text{ kg/m}^3 \qquad \text{UTS}\,(\text{ksi}) \approx 0.50\,\text{HB} \qquad \text{UTS}\,(\text{MPa}) \approx 3.45\,\text{HB}$$

**Polymers**

$$\bar{M}_n = \sum x_i M_i \qquad \bar{M}_w = \sum w_i M_i \qquad w_i = \frac{x_i M_i}{\bar{M}_n} \qquad \text{PDI} = \frac{\bar{M}_w}{\bar{M}_n} \qquad \text{DP}_n = \frac{\bar{M}_n}{m}$$

$$\%\text{ crystallinity} = \frac{\rho_c(\rho_s - \rho_a)}{\rho_s(\rho_c - \rho_a)} \times 100$$

**Composites**

$$E_{cl} = E_m V_m + E_f V_f \qquad \frac{1}{E_{ct}} = \frac{V_m}{E_m} + \frac{V_f}{E_f} \qquad \frac{F_f}{F_m} = \frac{E_f V_f}{E_m V_m} \qquad l_c = \frac{\sigma_f^* d}{2\tau_c}$$

**Corrosion and electrochemistry** ($F = 96{,}485\text{ C/mol}$, $25^\circ\text{C}$)

$$E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}} \qquad \Delta G^\circ = -n F E^\circ_{\text{cell}} \qquad E_{\text{cell}} = E^\circ_{\text{cell}} - \frac{0.05916}{n} \log_{10}\!\left(\frac{[\text{anode}]^a}{[\text{cathode}]^c}\right)$$

$$\text{CPR} = \frac{K W}{\rho A t} \quad (K = 87.6\text{ for mm/yr, } A\text{ in cm}^2;\ K = 534\text{ for mpy, } A\text{ in in}^2)$$

$$\text{PBR} = \frac{M_{\text{ox}} \rho_m}{n M_m \rho_{\text{ox}}} \qquad Q = \frac{m}{M} n F \qquad t = \frac{\eta Q}{I}$$

---

## Appendix B. Board traps

1. **Steel vs. cast-iron carbon limit.** Modern $\text{Fe-Fe}_3\text{C}$ sets the limit at **2.14 wt % C**, whereas older texts (Faires) quote **1.7 wt % C** or **2.0 wt % C**.[^steel-c-limit]
2. **AISI `ZZ` is hundredths of a percent.** `4140` has **0.40 % C**; `52100` has **1.00 % C**.
3. **Decimal vs. percent in old MCQ keys.** Some items list `0.03` instead of `3 %` (SAE 2317 Ni) or `0.0095` instead of `0.95 %` (1095 C).
4. **Manganese bronze is a brass.** Its main alloying element is ~39–40 % **zinc** rather than tin.
5. **White vs. malleable cast iron.** **White iron** is graphite-free cementite (high compressive strength, low tensile strength); **malleable iron** is annealed white iron with **temper-carbon rosettes**.[^white-malleable]
6. **Austenitic stainless steel is non-magnetic and not heat-treatable.** Only **martensitic** and **PH** stainless steels harden by heat treatment.
7. **Weld decay occurs in the HAZ**, between 500 and 850 deg C.
8. **Active vs. passive stainless steel in seawater.** Passive 304/316 is noble; in an oxygen-starved crevice it turns active beside steel.
9. **EMF series vs. galvanic series.** EMF is pure metals in 1 M solutions; galvanic series is commercial alloys in seawater.
10. **$\bar{M}_w \ge \bar{M}_n$ always** ($\text{PDI} \ge 1$).
11. **Rule of mixtures uses volume fraction $V_f$**, never weight fraction directly.
12. **CPR units.** $W$ in **mg**, $\rho$ in $\text{g/cm}^3$, $t$ in **h**; $K = 87.6$ uses $\text{cm}^2$, $K = 534$ uses $\text{in}^2$.
13. **Anodizing vs. cathodic protection.** In anodizing, the part is the **anode**; in electroplating and cathodic protection, the part is the **cathode**.

---

## Appendix C. Source index

Sources are the named standard texts, cited by chapter or volume (chapter numbers vary slightly between editions). The cloud copy did not hold the books, so **page numbers were not checked**; no page is cited.

| Source | Chapter or volume | Pack section |
|---|---|---|
| Callister and Rethwisch | ch. 9 ($\text{Fe-Fe}_3\text{C}$ landmarks) | 1.3 |
| Callister and Rethwisch | ch. 11 (steels, cast irons, nonferrous alloys) | 2, 3 |
| Callister and Rethwisch | ch. 12–13 (ceramics and glasses) | 4 |
| Callister and Rethwisch | ch. 14–15 (polymers) | 5 |
| Callister and Rethwisch | ch. 16 (composites) | 6 |
| Callister and Rethwisch | ch. 17 (corrosion and protection) | 7 |
| Askeland | ch. 12–18, 23 | 1 to 7 |
| Smith and Hashemi | ch. 9–13 | 1 to 7 |
| Faires | Materials chapter and AISI/SAE tables | 1 to 3 |
| ASM Handbook | Irons/Steels; Nonferrous Alloys; Corrosion | 2, 3, 7 |

Every calculated result in Worked Examples 1 to 11 was verified in Python.

[^steel-c-limit]: Modern $\text{Fe-Fe}_3\text{C}$ equilibrium data place maximum carbon solubility in $\gamma$-austenite at **2.14 wt % C**, whereas older machine-design textbooks (such as Faires) define steel as iron-carbon below **1.7 wt % C** (or 2.0 wt % C). Commercial steels rarely exceed ~1.4 wt % C, and commercial cast irons lie between 2.0 and 4.0 wt % C.
[^eutectoid-c]: Callister and modern ASM data give the eutectoid composition of plain-carbon steel as **0.76 wt % C** (or 0.77 %), while many board reviewers round this to **0.80 wt % C**.
[^white-malleable]: White cast iron solidifies as cementite ($\text{Fe}_3\text{C}$) with no free graphite, giving very high compressive strength, extreme hardness and very low tensile ductility. Malleable cast iron starts as a white-iron casting and is then annealed for tens of hours to decompose cementite into temper-carbon graphite rosettes.
