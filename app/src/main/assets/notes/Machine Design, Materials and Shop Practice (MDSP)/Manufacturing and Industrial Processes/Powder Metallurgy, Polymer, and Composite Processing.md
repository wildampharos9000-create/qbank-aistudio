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
  - Powder metallurgy (PM) sequence and powder production methods
  - Particle size, mesh/sieve number, apparent density, tap density and flowability
  - Die compaction, single-action vs. double-action density gradients and compression ratio
  - Cold and hot isostatic pressing (CIP and HIP)
  - Solid-state sintering, neck growth, shrinkage and controlled atmospheres
  - PM secondary operations (sizing, coining, impregnation, infiltration) and MIM
  - Polymer melt rheology, shear thinning, viscoelasticity and die swell
  - Single-screw extrusion zones, drag flow, back flow and die operating point
  - Reciprocating-screw injection molding cycle, clamping force, shrinkage and defects
  - Blow molding, thermoforming, compression/transfer molding, RIM, rotational molding, calendering and foaming
  - Composite open-mold, closed-mold (RTM/VARTM), filament winding, pultrusion and autoclave curing
sources:
  - "Machine Design with Machine Shop Practice References, pp. 14-19 (Powder Metallurgy, Plastics, Ceramics, Composites)"
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 13 (Shaping Processes for Plastics), Ch. 14 (Rubber Processing), Ch. 15 (Polymer Matrix Composites), Ch. 16 (Powder Metallurgy)"
  - "Kalpakjian and Schmid, Manufacturing Engineering and Technology, Ch. 17 (Powder Metallurgy), Ch. 18 (Ceramics and Glasses), Ch. 19 (Forming and Shaping Plastics and Composite Materials)"
tags:
  - manufacturing
  - powder-metallurgy
  - polymers
  - injection-molding
  - extrusion
  - composites
needs:
  - "[[Engineering Materials and Corrosion]]"
---

# Powder Metallurgy, Polymer, and Composite Processing

> [!abstract] Overview
> - **Section 1:** powder metallurgy (PM) capabilities, powder production (melt atomization, chemical reduction, electrolysis, mechanical comminution), and powder characterization (mesh size, apparent and tap density, Hausner ratio, flowability) (Worked Example 1).
> - **Section 2:** blending and mixing, die compaction mechanics (single-action versus double-action density gradients, compression ratio), CIP and HIP, solid-state sintering stages and atmospheres, secondary operations (sizing, impregnation, infiltration), and Metal Injection Molding (MIM) (Worked Example 2).
> - **Section 3:** polymer melt rheology (shear-thinning power law, viscoelasticity, die swell), single-screw extrusion zones, drag-versus-pressure throughput equations, and pipe, sheet, and blown-film dies (Worked Example 3).
> - **Section 4:** thermoplastic shaping via reciprocating-screw injection molding (cycle phases, clamping force, shot size, mold shrinkage, defects), extrusion/injection/stretch blow molding, and vacuum/pressure thermoforming (Worked Example 4).
> - **Section 5:** thermoset compression molding, transfer molding, Reaction Injection Molding (RIM), biaxial rotational molding, calendering, and polymer foaming (Worked Example 5).
> - **Section 6:** polymer-matrix composite (PMC) manufacturing across open-mold (hand lay-up, spray-up), closed-mold (compression, RTM, VARTM), filament winding, pultrusion, and prepreg autoclave curing with void control (Worked Example 6).
> - **Section 7 and Appendices:** folded self-checks, the 3-Minute Solving Guide, Formula Sheet, Board Traps, and Source Index.

**Sources.** Local board reference material comes from *Machine Design with Machine Shop Practice References* (pp. 14–19), which covers the powder metallurgy sequence, atomization, compaction pressure ranges, three-stage sintering, thermoplastic and thermoset families, plastic shaping methods, and composite families. Textbook theory, process mechanics, and quantitative models follow Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Ch. 13–16), and Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Ch. 17–19). Discrepancies between the local reference sheet and modern textbook practice are flagged beside the physics and summarized in Appendix B.

**How to read this pack.** Sections 1, 5, and 6 carry terminology and process-selection principles that appear on the board as multiple-choice questions on material-process pairing and defect diagnosis. Sections 2, 3, 4, and 6 also carry the calculation methods: compaction force and compression ratio, extruder operating throughput, injection clamping tonnage and shrinkage compensation, composite volume fraction and void content, and filament-winding angle.

**Assumed background.** Solid-state diffusion mechanisms in [[Imperfections and Diffusion in Solids]], polymer molecular structure and composite rule-of-mixtures foundations in [[Engineering Materials and Corrosion]], solidification shrinkage and mold casting alternatives in [[Metal Casting Processes]], and bulk plastic flow and extrusion mechanics in [[Bulk Deformation and Metal Forming]].

---

## 1. Powder metallurgy: powder production and characterization

### 1.1 Powder metallurgy capabilities and selection scope

Powder metallurgy (PM) forms near-net-shape metal components by pressing fine metal powders in a precision die and heating the compact below its melting point to bond the particles through solid-state diffusion *(Machine Design with Machine Shop Practice References, pp. 14–15; Groover, Ch. 16)*. Because the bulk metal never melts during processing, PM occupies a manufacturing niche that fusion casting and machining cannot match economically:

- **Controlled interconnected porosity:** self-lubricating bronze and iron sleeve bearings ("oilite" bearings) and metallic filters retain $10\%$ to $30\%$ interconnected pore volume by design *(Machine Design with Machine Shop Practice References, p. 14)*.
- **Refractory metals and cemented carbides:** tungsten ($T_m = 3422\ ^\circ\text{C}$), molybdenum, and cobalt-bonded tungsten carbide cutting tools cannot be cast cleanly in conventional molds, so they are consolidated from powder *(Machine Design with Machine Shop Practice References, p. 14; Kalpakjian & Schmid, Ch. 17)*.
- **High material utilization in mass production:** typical PM parts achieve around $97\%$ raw-material utilization with minimal finish machining, making small gears, cams, sprockets, and bushings economical above $10,000$ units per year *(Groover, Ch. 16)*.
- **Non-equilibrium alloy mixtures:** immiscible metals (such as copper-tungsten electrical contacts) or metal-ceramic mixtures can be blended uniformly in the solid powder state.

> [!tip] Quick fact
> - PM parts are sintered **below the melting point** of the base metal ($0.7\text{–}0.9\,T_m$ in Kelvin), preserving fine grain structure and tight tolerances without liquid-metal shrinkage cavities.
> - **Limitation:** PM requires expensive hardened dies, struggles with deep undercuts or cross-holes perpendicular to the pressing axis, and cannot match the impact toughness of forged steel unless hot-forged or sintered to near-full density.

### 1.2 Commercial powder production methods

Particle size, shape, surface oxide content, and internal porosity are fixed by how the powder is manufactured *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*. Four industrial routes dominate commercial production:

1. **Melt atomization (gas, water, or centrifugal):** Over $80\%$ of all commercial metal powders are produced by melt atomization *(Machine Design with Machine Shop Practice References, p. 15)*. Molten metal drains from a tundish through a melt outlet nozzle and is shattered into fine droplets by high-pressure jets of water, air, or inert gas (nitrogen or argon) meeting at an apex angle, or flung outward from a **rotating consumable electrode** inside an inert-gas or vacuum chamber *(Machine Design with Machine Shop Practice References, p. 15)*.
   - *Water atomization* cools droplets rapidly into **irregular, angular particles** that interlock well during cold pressing (high green strength) but carry slightly higher surface oxygen.
   - *Gas atomization* allows surface tension to pull droplets into **smooth spherical particles** before freezing, giving high tap density and good flowability for Hot Isostatic Pressing (HIP) and Metal Injection Molding (MIM).
2. **Chemical reduction:** Metal oxides (such as iron ore $\text{Fe}_2\text{O}_3$ or tungsten oxide $\text{WO}_3$) are reduced by carbon monoxide or hydrogen at elevated temperature without melting. The resulting "sponge iron" particles are porous and irregular, which provides good green strength at low cost *(Groover, Ch. 16)*.
3. **Electrolysis:** An electrolytic cell deposits pure metal (notably copper, iron, or nickel) onto the cathode as a brittle, dendritic spongy layer, which is stripped, washed, dried, and ground into powder. Electrolytic powders offer very high purity and good compactability *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.
4. **Mechanical comminution:** Brittle metals, intermetallics, and ferroalloys are crushed and ground in ball mills, hammer mills, or attritors. Ductile metals smear rather than fracture unless milled cryogenically or embrittled first *(Kalpakjian & Schmid, Ch. 17)*.

![[d4b-5-pm-sequence-atomization.png|540]]
*Fig. 1. Powder metallurgy processing sequence and melt atomization schematic. Adapted from Machine Design with Machine Shop Practice References, pp. 14–15, and Groover, Ch. 16.*

| Production Method | Typical Metals | Particle Shape | Key Processing Trait |
|---|---|---|---|
| **Water atomization** | Iron, low-alloy steel, stainless steel, copper | Irregular, angular | High green strength; lower cost than gas atomization |
| **Gas / centrifugal atomization** | Superalloys, Ti, Al, tool steels, MIM steels | Spherical | High tap density and flowability; low oxide if inert gas |
| **Chemical reduction** | Iron (sponge iron), tungsten, molybdenum | Spongy, irregular | High internal porosity; good cold-press interlock |
| **Electrolysis** | High-purity copper, iron, nickel | Dendritic, irregular | Highest purity and good green strength; higher cost |
| **Mechanical milling** | Brittle metals, carbides, ceramics | Flaky or angular | Severe work hardening; often annealed before pressing |

### 1.3 Powder characterization: particle size, density, and flowability

Before blending, a powder lot is tested for particle size distribution, packing density, and die-filling flow rate so every press stroke meters the exact same mass into the die cavity *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.

> [!info] Mesh number ($M$) and sieve opening ($S$)
> **Mesh number ($M$)** is the number of wire openings per linear inch of a standard woven-wire sieve screen. Because wire diameter $t_w$ occupies part of each pitch $1/M$, the clear square opening $S$ is smaller than $1/M$:
> $$S = \frac{1}{M} - t_w$$
> Higher mesh numbers correspond to **finer particles**: $100\text{ mesh} \approx 149\ \mu\text{m}$, $200\text{ mesh} \approx 74\ \mu\text{m}$, and $325\text{ mesh} \approx 44\ \mu\text{m}$ (Tyler/ASTM E11 standard). Powder passing a $325$-mesh screen is called $-325\text{ mesh}$ (sub-sieve fines). *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*

> [!info] Apparent density ($\rho_a$), tap density ($\rho_{\text{tap}}$), and Hausner ratio ($HR$)
> - **True (theoretical) density ($\rho_{\text{true}}$):** solid density of the void-free alloy (for example, $7.87\text{ g/cm}^3$ for pure iron, $8.96\text{ g/cm}^3$ for pure copper).
> - **Apparent (bulk) density ($\rho_a$):** mass per unit volume of loose, uncompacted powder poured gently into a standardized cup, including interparticle voids; typically $25\%$ to $50\%$ of $\rho_{\text{true}}$.
> - **Tap density ($\rho_{\text{tap}}$):** bulk density after mechanically tapping or vibrating the graduated container until particle rearrangement reaches a minimum volume.
> - **Hausner ratio ($HR$) and Carr compressibility index ($CI$):**
> $$HR = \frac{\rho_{\text{tap}}}{\rho_a}, \qquad CI = \left(1 - \frac{\rho_a}{\rho_{\text{tap}}}\right)\times 100\%$$
> *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*

**Flowability** is measured with a **Hall flowmeter**, a standardized $60^\circ$ brass cone funnel with a $2.54\text{ mm}$ ($0.10\text{ in}$) orifice; the flow rate is the time in seconds required for $50\text{ g}$ of powder to drain freely *(Groover, Ch. 16)*. Spherical particles and coarser cuts flow fastest ($HR < 1.25$ indicates free-flowing powder), whereas ultra-fine powders ($<10\ \mu\text{m}$) or flaky powders suffer strong interparticle friction and bridge across the funnel.

> [!tip] Quick fact
> - Over **$80\%$** of commercial metal powders are made by **melt atomization**.
> - **Smaller mesh number = larger particle** ($100\text{ mesh} \approx 150\ \mu\text{m}$ vs. $325\text{ mesh} \approx 44\ \mu\text{m}$); the notation $-100/+325\text{ mesh}$ means particles that pass through a $100$-mesh sieve and stay on a $325$-mesh sieve.
> - **Irregular particles** give **higher green strength** (mechanical interlocking) but **lower apparent density**; **spherical particles** give **higher apparent/tap density** and faster flow.

> [!example] Worked Example 1. Powder Apparent Density, Tap Density, and Flowability Check
> A $125.0\text{ g}$ sample of atomized copper powder ($\rho_{\text{true}} = 8.96\text{ g/cm}^3$) fills a graduated cylinder to $42.5\text{ cm}^3$ when poured loosely. After standardized tapping on a tap-density tester, the powder bed settles to $34.7\text{ cm}^3$. Determine: (a) apparent density and percent of theoretical density, (b) tap density, and (c) Hausner ratio and Carr compressibility index.
>
> **Basis:** Standard bulk-powder mass-volume definitions; ignore air mass in pores.
>
> **Step 1: Apparent density and relative apparent density**
> $$\rho_a = \frac{m}{V_a} = \frac{125.0\text{ g}}{42.5\text{ cm}^3} = 2.941\text{ g/cm}^3$$
> $$\text{Relative apparent density} = \frac{\rho_a}{\rho_{\text{true}}} \times 100\% = \frac{2.941\text{ g/cm}^3}{8.96\text{ g/cm}^3} \times 100\% = 32.83\%$$
>
> **Step 2: Tap density**
> $$\rho_{\text{tap}} = \frac{m}{V_{\text{tap}}} = \frac{125.0\text{ g}}{34.7\text{ cm}^3} = 3.602\text{ g/cm}^3$$
>
> **Step 3: Hausner ratio and Carr compressibility index**
> $$HR = \frac{\rho_{\text{tap}}}{\rho_a} = \frac{3.602\text{ g/cm}^3}{2.941\text{ g/cm}^3} = 1.225$$
> $$CI = \left(1 - \frac{\rho_a}{\rho_{\text{tap}}}\right)\times 100\% = \left(1 - \frac{2.941}{3.602}\right)\times 100\% = 18.35\%$$
>
> > [!success] Answer
> > **(a)** $\rho_a = 2.94\text{ g/cm}^3$ ($32.8\%$ of theoretical); **(b)** $\rho_{\text{tap}} = 3.60\text{ g/cm}^3$; **(c)** $HR = 1.225$ and $CI = 18.4\%$ (indicating fair-to-good flowability because $HR < 1.25$).

---

## 2. PM blending, compaction, sintering, secondary operations, and MIM

### 2.1 Blending, mixing, and die compaction mechanics

**Blending** combines powders of the same nominal metal having different particle sizes to boost packing density (fine particles fill interstices between coarse particles), whereas **mixing** combines different metals (for example, iron + graphite + copper) with solid lubricants and binders *(Machine Design with Machine Shop Practice References, p. 15; Groover, Ch. 16)*. Mixing must stop once uniformity is reached because over-mixing work-hardens particles, rounds off irregular corners, and lowers green strength. Common additives include:

- **Lubricants** ($0.5\%$ to $1.5\text{ wt}\%$ zinc stearate, lithium stearate, or stearic acid): cut die-wall friction during pressing and lower ejection force *(Groover, Ch. 16)*.
- **Binders:** wax or polymer additions that raise handling strength of delicate green compacts before sintering (especially in cemented carbides and MIM).

During **die compaction**, a metered volume of loose powder fills the die cavity at depth $H_0$ and is compressed at room temperature into a **green compact** of height $H_f$ and **green density** $\rho_g$ *(Machine Design with Machine Shop Practice References, p. 15)*.

> [!info] Compression ratio ($CR$) and green compact properties
> - **Green compact:** the pressed, unsintered part held together only by cold welding and mechanical interlocking of asperities; it has **green strength** sufficient for handling but remains brittle compared with the sintered part.
> - **Compression ratio ($CR$):** ratio of initial loose fill height $H_0$ to pressed green height $H_f$ for a uniform cross-section:
> $$CR = \frac{H_0}{H_f} = \frac{\rho_g}{\rho_a}$$
> Typical commercial values are $CR = 2.0\text{ to }3.0$ (up to $4.0$ for low-apparent-density sponge powders).
> - **Compaction force ($F_c$):** product of compaction pressure $p_c$ and projected punch area $A_p$ perpendicular to the pressing axis:
> $$F_c = p_c A_p$$
> *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*

Because powder does not transmit pressure hydrostatically like a liquid, friction against the rigid die wall causes axial pressure and density to decay rapidly with distance from the moving punch *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*:

- **Single-action pressing:** only the upper punch moves while the lower punch and die stay fixed. Density is highest near the top punch and lowest at the bottom corner, so part thickness-to-diameter ratio is typically limited to $H_f/D \le 1.5\text{–}2.0$.
- **Double-action pressing (or floating die):** upper and lower punches compress simultaneously from both ends. High density forms at both top and bottom faces, shifting the minimum-density **neutral zone** to the mid-plane ($z = H_f/2$) and allowing taller parts with much tighter uniformity.

Cold die compaction pressures typically run **$140\text{ to }700\text{ MPa}$ ($10\text{ to }50\text{ tons/in}^2$)** for aluminum, bronze, and iron alloys, though specialized high-density or carbide tooling can reach higher loads *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.[^pm-pressure]

### 2.2 Isostatic pressing: CIP versus HIP

When parts have high aspect ratios, undercuts, or require uniform density throughout all three axes, rigid uniaxial dies fail. **Isostatic pressing** applies fluid pressure uniformly from every direction:

- **Cold Isostatic Pressing (CIP):** powder is sealed inside a flexible elastomeric mold (rubber or polyurethane) and immersed in a hydraulic pressure chamber (oil or water at $400\text{–}1000\text{ MPa}$ at room temperature). Because no rigid die wall contacts the powder, wall friction vanishes and long tubes, spark-plug insulators, or irregular preforms achieve uniform green density, followed by conventional sintering *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.
- **Hot Isostatic Pressing (HIP):** powder (or a pre-sintered part with closed surface porosity) is sealed in an evacuated sheet-metal or glass canister and subjected simultaneously to high temperature and high inert-gas pressure (argon at $100\text{–}300\text{ MPa}$ and $1000\text{–}2000\ ^\circ\text{C}$). HIP eliminates internal pores to reach **$100\%$ theoretical density**, making it standard for aerospace superalloy turbine disks and titanium implants *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.

### 2.3 Solid-state sintering physics and furnace stages

**Sintering** heats the green compact to **$0.7\text{ to }0.9\,T_m$** (absolute melting temperature in Kelvin) in a protective atmosphere for $10\text{ minutes to several hours}$ *(Machine Design with Machine Shop Practice References, p. 15; Groover, Ch. 16)*. The thermodynamic driving force is the **reduction of total surface free energy** as high-curvature particle contacts flatten and grow into solid **necks** by surface, grain-boundary, and volume diffusion *(Kalpakjian & Schmid, Ch. 17)*.

A continuous mesh-belt or pusher sintering furnace operates in **three controlled stages** *(Machine Design with Machine Shop Practice References, p. 15)*:

1. **Burnoff / Purge stage:** slowly heats the compact ($300\text{–}600\ ^\circ\text{C}$) to combust trapped air and volatilize lubricants and binders cleanly. Heating too quickly traps gas pressure inside the compact and causes blistering or cracking.
2. **High-temperature stage:** holds at the sintering temperature ($0.7\text{–}0.9\,T_m$, for example $1120\ ^\circ\text{C}$ for iron, $820\ ^\circ\text{C}$ for bronze) in a **controlled atmosphere** (endothermic gas, dissociated ammonia, nitrogen-hydrogen, or vacuum) to prevent oxidation and reduce residual surface oxides while solid-state diffusion builds neck strength and densifies the part.
3. **Controlled cooling period:** cools the sintered part while still under the protective atmosphere to prevent both surface oxidation upon discharge into shop air and thermal-shock cracking from overly rapid cooling.

![[d4b-5-pm-compaction-sintering.png|560]]
*Fig. 2. (a) Axial green density distribution in single-action versus double-action compaction, (b) solid-state neck growth during sintering, and (c) three-stage sintering furnace thermal profile. Adapted from Machine Design with Machine Shop Practice References, p. 15, and Groover, Ch. 16.*

As atoms diffuse from grain boundaries to fill pores, particle centers move closer together, producing isotropic **linear shrinkage ($s$)** typically between $1\%$ and $4\%$ for conventional pressed-and-sintered parts (and up to $15\%\text{–}20\%$ for MIM):

$$L_s = L_g (1 - s), \qquad V_s = V_g (1 - s)^3 \approx V_g (1 - 3s)$$

Because sintering shrinkage follows $(1-s)^3$ in volume, **sintered density** exceeds green density even though mass stays nearly constant (neglecting $\sim 1\%$ lubricant loss). Note that some blended alloys (such as $\text{Cu-Sn}$ bronze) show slight swelling during transient liquid-phase formation rather than shrinkage, so tooling dimensions must be verified by trial sizing checks *(Groover, Ch. 16)*.

### 2.4 Secondary operations and Metal Injection Molding (MIM)

After sintering, optional secondary operations tailor tolerances, surface density, or lubrication *(Machine Design with Machine Shop Practice References, pp. 14–15; Groover, Ch. 16)*:

- **Sizing (repressing):** cold pressing the sintered part back into a precision die to correct sintering distortion and tighten dimensional tolerances ($\pm 0.025\text{ mm}$).
- **Coining:** repressing at higher pressure to stamp surface details and close surface pores to raise surface hardness and strength.
- **Impregnation:** forcing oil, grease, or polymer resin under vacuum or pressure into the interconnected pores of a sintered part. Oil-impregnated bronze bearings operate for years without external oiling; resin impregnation seals pores before electroplating or pressure testing *(Machine Design with Machine Shop Practice References, p. 15)*.
- **Infiltration:** placing a lower-melting metal slug (such as copper on a sintered iron skeleton) in contact during heating so capillary action draws molten copper into the pores to eliminate porosity and raise strength and thermal conductivity.
- **Steam treating (ferrous parts):** exposing sintered iron parts to superheated steam at $\sim 540\ ^\circ\text{C}$ to form a hard, corrosion-resistant $\text{Fe}_3\text{O}_4$ oxide skin on surface pores.

**Metal Injection Molding (MIM)** merges plastic injection molding with powder metallurgy for small, complex 3D metal parts (orthodontic brackets, firearm components, surgical tools) that cannot be ejected from a rigid uniaxial PM die *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*. Very fine spherical powder ($5\text{–}20\ \mu\text{m}$) is compounded with $35\text{–}45\text{ vol}\%$ thermoplastic/wax binder into a pellet feedstock, injection molded into an oversized cavity, **debound** chemically or thermally to remove the binder without slumping, and sintered to **$95\%\text{–}99\%$ theoretical density** with **$15\%\text{–}20\%$ linear shrinkage**.

> [!tip] Quick fact
> - **Double-action pressing** produces its lowest density at the **mid-height neutral zone**; **single-action pressing** produces its lowest density at the **bottom** away from the moving punch.
> - **Impregnation** fills pores with **oil or resin** (non-metallic fluid); **infiltration** fills pores with a **molten lower-melting metal** (such as Cu into Fe).
> - **MIM** uses fine spherical powders ($<20\ \mu\text{m}$) with polymer binder and shrinks **$15\%\text{–}20\%$ linearly** during sintering, versus $1\%\text{–}4\%$ for conventional press-and-sinter PM.

> [!example] Worked Example 2. PM Bushing Compaction Force, Fill Depth, and Sintering Shrinkage
> A sintered iron bushing has finished dimensions $D_{o,s} = 40.0\text{ mm}$, $D_{i,s} = 20.0\text{ mm}$, and height $H_{f,s} = 25.0\text{ mm}$. The iron powder has apparent density $\rho_a = 2.85\text{ g/cm}^3$ and is compacted at $p_c = 550\text{ MPa}$ to a target green density $\rho_g = 6.55\text{ g/cm}^3$. During sintering, isotropic linear shrinkage is $s = 2.0\%$. Neglecting lubricant weight loss, calculate: (a) required green dimensions and powder fill depth $H_0$, (b) volumetric shrinkage and final sintered density, and (c) required press compaction force in $\text{kN}$ and short tons.
>
> **Basis:** Isotropic linear shrinkage $L_s = L_g(1 - s)$ and constant solid mass during sintering.
>
> **Step 1: Green dimensions compensating for $2.0\%$ linear shrinkage**
> $$D_{o,g} = \frac{D_{o,s}}{1 - s} = \frac{40.0\text{ mm}}{1 - 0.020} = 40.816\text{ mm}$$
> $$D_{i,g} = \frac{D_{i,s}}{1 - s} = \frac{20.0\text{ mm}}{1 - 0.020} = 20.408\text{ mm}$$
> $$H_{f,g} = \frac{H_{f,s}}{1 - s} = \frac{25.0\text{ mm}}{1 - 0.020} = 25.510\text{ mm}$$
>
> **Step 2: Compression ratio and loose powder fill depth $H_0$**
> $$CR = \frac{\rho_g}{\rho_a} = \frac{6.55\text{ g/cm}^3}{2.85\text{ g/cm}^3} = 2.298$$
> $$H_0 = CR \cdot H_{f,g} = 2.298 \times 25.510\text{ mm} = 58.63\text{ mm}$$
>
> **Step 3: Green and sintered volumes, volumetric shrinkage, and sintered density**
> $$V_g = \frac{\pi}{4}\left(D_{o,g}^2 - D_{i,g}^2\right)H_{f,g} = \frac{\pi}{4}\left(40.816^2 - 20.408^2\right)(25.510)\times 10^{-3} = 25.034\text{ cm}^3$$
> $$V_s = \frac{\pi}{4}\left(40.0^2 - 20.0^2\right)(25.0)\times 10^{-3} = 23.562\text{ cm}^3$$
> $$\text{Volumetric shrinkage} = \left(1 - \frac{V_s}{V_g}\right)\times 100\% = \left(1 - \frac{23.562}{25.034}\right)\times 100\% = 5.88\%$$
> $$m = \rho_g V_g = (6.55\text{ g/cm}^3)(25.034\text{ cm}^3) = 163.97\text{ g}$$
> $$\rho_s = \frac{m}{V_s} = \frac{163.97\text{ g}}{23.562\text{ cm}^3} = 6.959\text{ g/cm}^3$$
>
> **Step 4: Projected punch area and compaction force**
> $$A_p = \frac{\pi}{4}\left(D_{o,g}^2 - D_{i,g}^2\right) = \frac{\pi}{4}\left(40.816^2 - 20.408^2\right) = 981.34\text{ mm}^2$$
> $$F_c = p_c A_p = (550\text{ N/mm}^2)(981.34\text{ mm}^2) = 539,740\text{ N} = 539.74\text{ kN}$$
> $$F_c = \frac{539,740\text{ N}}{(4.44822\text{ N/lbf})(2000\text{ lbf/ton})} = 60.67\text{ short tons}$$
>
> > [!success] Answer
> > **(a)** Green dimensions $40.82\text{ mm OD} \times 20.41\text{ mm ID} \times 25.51\text{ mm height}$, with loose fill depth $H_0 = 58.6\text{ mm}$; **(b)** volumetric shrinkage $= 5.88\%$ and sintered density $\rho_s = 6.96\text{ g/cm}^3$; **(c)** compaction force $F_c = 539.7\text{ kN}$ ($60.7\text{ short tons}$).

---

## 3. Polymer melt rheology and extrusion processing

### 3.1 Thermoplastics, thermosets, and additives

Commercial plastics divide into two thermal-processing classes *(Machine Design with Machine Shop Practice References, pp. 15–16)*:[^plastic-formula]

- **Thermoplastics** consist of linear or branched polymer chains held together by secondary van der Waals or hydrogen bonds. Heating above the glass transition temperature $T_g$ (amorphous polymers such as ABS, acrylic/PMMA, polycarbonate, polystyrene, PVC) or melting temperature $T_m$ (semicrystalline polymers such as polyethylene, nylon/polyamide, PTFE) softens the chains so they can be **melted and reshaped repeatedly** *(Machine Design with Machine Shop Practice References, pp. 15–16)*.
- **Thermosetting plastics (thermosets)** form dense covalent **cross-linked networks** during heating or catalytic mixing (epoxies, phenolics, melamines, unsaturated polyesters, silicones, urea-formaldehyde). Once cured, they **cannot be remelted**; excessive heat chars them instead *(Machine Design with Machine Shop Practice References, pp. 15–16)*.

Additives tailor molding flow and service life: **fillers** (wood flour, glass fibers, mica, silica, talc, clay) add stiffness and cut resin cost; **plasticizers** lower $T_g$ and soften rigid PVC; **lubricants** (waxes, metallic stearates) ease mold release; **dyes** provide transparent tint while **pigments** give opaque color; and **stabilizers, antioxidants, and flame retardants** protect against thermal and UV degradation *(Machine Design with Machine Shop Practice References, p. 16)*.

### 3.2 Melt rheology: shear thinning, viscoelasticity, and die swell

Unlike molten metals (which behave as low-viscosity Newtonian fluids), polymer melts are long entangled macromolecules with viscosities $10^4$ to $10^7$ times higher than water, exhibiting two non-Newtonian behaviors that govern die and mold design *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*:

> [!info] Power-law viscosity and die swell
> - **Pseudoplastic (shear-thinning) flow:** apparent viscosity $\eta_a$ drops sharply as shear rate $\dot{\gamma}$ increases because long polymer chains align along the flow direction:
> $$\tau = K \dot{\gamma}^n, \qquad \eta_a = \frac{\tau}{\dot{\gamma}} = K \dot{\gamma}^{n - 1} \qquad (0 < n < 1)$$
> where $K$ is the consistency index ($\text{Pa}\cdot\text{s}^n$) and $n$ is the flow-behavior index (typically $0.2\text{ to }0.6$ for polymer melts; $n = 1$ for Newtonian fluids).
> - **Die swell (Barus effect):** because polymer melts are **viscoelastic**, molecular chains stretched inside the narrow die channel recover elastic strain as they exit into air, expanding the extrudate diameter $D_e$ beyond the die opening $D_d$:
> $$r_s = \frac{D_e}{D_d} > 1$$
> Longer die land length $L_d$ allows stretched chains to relax inside the die and reduces die swell. Pushing shear rate above a critical limit triggers **melt fracture**, which leaves rough sharkskin or helical surface ridges. *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*

### 3.3 Single-screw extrusion zones and throughput equations

**Extrusion** continuously melts plastic pellets in a heated cylindrical barrel and pumps the pressurized melt through a shaping die to produce constant cross-section profiles such as pipes, garden hoses, sheets, and wire insulation *(Machine Design with Machine Shop Practice References, p. 17)*. A standard **single-screw extruder** divides along its barrel length ($L/D \approx 20\text{ to }30$) into three functional zones *(Groover, Ch. 13)*:

1. **Feed zone:** deep, constant flight channel conveys solid pellets forward from the hopper and preheats them.
2. **Compression (transition) zone:** channel depth $H_c$ tapers progressively shallower, compressing the pellets against the heated barrel wall, expelling trapped air back toward the hopper, and completing melting through conductive heat plus viscous shear heating.
3. **Metering zone:** shallow, constant channel depth $H_c$ homogenizes melt temperature and builds steady head pressure $p$ to drive melt through the breaker plate, screen pack, and die.

![[d4b-5-polymer-extrusion-rheology.png|540]]
*Fig. 3. (a) Single-screw extruder zones and die swell at exit; (b) extruder screw characteristic versus die characteristic curve locating the steady operating point. Adapted from Machine Design with Machine Shop Practice References, p. 17, and Groover, Ch. 13.*

Under the isothermal Newtonian metering-zone approximation, net volumetric throughput $Q_x$ equals **drag flow** ($Q_d$, viscous forward pumping from screw rotation) minus **pressure/back flow** ($Q_p$, driven backward along the helical channel by die head pressure $p$) *(Groover, Ch. 13)*:[^extruder-model]

$$Q_d = \frac{1}{2} \pi^2 D^2 N H_c \sin\theta \cos\theta$$

$$Q_p = \frac{\pi D H_c^3 \sin^2\theta}{12 \eta L_m}\, p = K_s p$$

$$Q_x = Q_d - Q_p = Q_d - K_s p$$

For a circular capillary die of diameter $d_d$ and land length $L_d$, laminar Hagen-Poiseuille flow gives the **die characteristic**:

$$Q_x = \frac{\pi d_d^4}{128 \eta L_d}\, p = K_d p$$

Equating screw output and die flow solves directly for the **operating head pressure** $p_{\text{op}}$ and **operating throughput** $Q_{\text{op}}$:

$$p_{\text{op}} = \frac{Q_d}{K_s + K_d}, \qquad Q_{\text{op}} = K_d \, p_{\text{op}} = \frac{Q_d K_d}{K_s + K_d}$$

### 3.4 Extrusion dies for pipes, sheets, and blown film

- **Pipe and tubing dies:** annular melt flows around a central **mandrel (torpedo)** supported by thin radial **spider legs**. As the split streams rejoin downstream of the legs, axial **weld lines** form unless the die maintains adequate pressure and length to heal them; downstream sizing sleeves under vacuum hold outer diameter while cooling *(Groover, Ch. 13)*.
- **Sheet and flat film dies:** a coat-hanger manifold spreads melt from a round extruder barrel across a wide, uniform adjustable slit lip ($0.4\text{–}12\text{ mm}$), followed by chilled chrome polishing rolls *(Groover, Ch. 13)*.
- **Blown film extrusion:** melt exits vertically upward through an annular die as a thin-walled tube while internal air inflates the molten bubble like a balloon to the **Blow-Up Ratio ($\text{BUR} = D_{\text{bubble}}/D_{\text{die}} \approx 1.5\text{–}3.5$)**, creating balanced **biaxial molecular orientation** before freezing at the **frost line** and collapsing through nip rolls into continuous bag film *(Machine Design with Machine Shop Practice References, p. 17; Groover, Ch. 13)*.

> [!tip] Quick fact
> - **Thermoplastics** soften on reheating and can be **remelted repeatedly**; **thermosets** cross-link irreversibly and **char** rather than melt on reheating.
> - **Die swell** occurs because viscoelastic chains elastically snap back upon exiting a die; **longer die land length** and **lower shear rate** reduce die swell.
> - **Blown film extrusion** stretches the molten tube both axially (haul-off) and hoopwise (air pressure) to produce tough **biaxially oriented** film for grocery and trash bags.

> [!example] Worked Example 3. Single-Screw Extruder Throughput and Operating Pressure
> An extruder barrel of diameter $D = 65\text{ mm}$ operates at $N = 80\text{ rpm}$. Its metering zone has channel depth $H_c = 4.2\text{ mm}$, flight helix angle $\theta = 17.7^\circ$, and metering length $L_m = 450\text{ mm}$. It pumps an HDPE melt ($\eta = 180\text{ Pa}\cdot\text{s}$, $\rho_m = 920\text{ kg/m}^3$) through a circular rod die of diameter $d_d = 6.0\text{ mm}$ and land length $L_d = 30\text{ mm}$. Using the isothermal Newtonian model, find: (a) drag flow $Q_d$, (b) screw conductance $K_s$ and die conductance $K_d$, and (c) operating head pressure $p_{\text{op}}$, volumetric throughput $Q_{\text{op}}$ ($\text{cm}^3/\text{s}$), and mass flow rate ($\text{kg/h}$).
>
> **Basis:** Isothermal Newtonian metering-zone equations and Hagen-Poiseuille circular die flow; neglect flight clearance leakage.
>
> **Step 1: Convert screw speed and compute drag flow $Q_d$**
> $$N = \frac{80\text{ rev/min}}{60\text{ s/min}} = 1.3333\text{ rev/s}$$
> $$Q_d = \frac{1}{2}\pi^2 (0.065\text{ m})^2 (1.3333\text{ s}^{-1})(0.0042\text{ m})\sin(17.7^\circ)\cos(17.7^\circ)$$
> $$Q_d = 3.3818 \times 10^{-5}\text{ m}^3/\text{s} = 33.82\text{ cm}^3/\text{s}$$
>
> **Step 2: Screw back-flow conductance $K_s$ and die conductance $K_d$**
> $$K_s = \frac{\pi (0.065\text{ m})(0.0042\text{ m})^3 \sin^2(17.7^\circ)}{12(180\text{ Pa}\cdot\text{s})(0.450\text{ m})} = 1.4388 \times 10^{-12}\ \frac{\text{m}^3}{\text{s}\cdot\text{Pa}}$$
> $$K_d = \frac{\pi (0.0060\text{ m})^4}{128(180\text{ Pa}\cdot\text{s})(0.030\text{ m})} = 5.8905 \times 10^{-12}\ \frac{\text{m}^3}{\text{s}\cdot\text{Pa}}$$
>
> **Step 3: Operating head pressure and throughput**
> $$p_{\text{op}} = \frac{Q_d}{K_s + K_d} = \frac{3.3818 \times 10^{-5}\text{ m}^3/\text{s}}{(1.4388 + 5.8905)\times 10^{-12}\ \text{m}^3/(\text{s}\cdot\text{Pa})} = 4.614 \times 10^6\text{ Pa} = 4.61\text{ MPa}$$
> $$Q_{\text{op}} = K_d \, p_{\text{op}} = (5.8905 \times 10^{-12})(4.614 \times 10^6) = 2.718 \times 10^{-5}\text{ m}^3/\text{s} = 27.18\text{ cm}^3/\text{s}$$
> $$\dot{m} = Q_{\text{op}} \rho_m (3600\text{ s/h}) = (2.718 \times 10^{-5}\text{ m}^3/\text{s})(920\text{ kg/m}^3)(3600\text{ s/h}) = 90.0\text{ kg/h}$$
>
> > [!success] Answer
> > **(a)** $Q_d = 33.82\text{ cm}^3/\text{s}$; **(b)** $K_s = 1.44 \times 10^{-12}\text{ m}^3/(\text{s}\cdot\text{Pa})$ and $K_d = 5.89 \times 10^{-12}\text{ m}^3/(\text{s}\cdot\text{Pa})$; **(c)** $p_{\text{op}} = 4.61\text{ MPa}$, $Q_{\text{op}} = 27.18\text{ cm}^3/\text{s}$, and $\dot{m} = 90.0\text{ kg/h}$ (plotted in Fig. 3b).

---

## 4. Injection molding, blow molding, and thermoforming

### 4.1 Reciprocating-screw injection molding cycle and machine units

**Injection molding** forces molten thermoplastic under high pressure into a closed, chilled split mold where the part solidifies to tight dimensional tolerances *(Machine Design with Machine Shop Practice References, p. 17)*. Every modern press pairs an **injection unit** with a **clamping unit** *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*:

- **Injection unit:** a **reciprocating screw** inside a heated barrel rotates to melt and meter a shot of plastic ahead of a **non-return check valve**, retracting as melt accumulates; it then stops rotating and **plunges forward like a hydraulic piston** to inject the shot at $70\text{–}140\text{ MPa}$ through the nozzle.
- **Clamping unit:** hydraulic cylinder or mechanical toggle linkage holds the stationary platen and moving platen tightly shut against internal cavity pressure, then opens the mold and actuates **ejector pins**.

One automated **injection molding cycle** ($10\text{–}60\text{ s}$) progresses through five steps: (1) **mold close and clamp**, (2) **injection (fill)** to ~95%–98% cavity volume, (3) **packing/holding** under sustained pressure while melt cools and shrinks until the gate freezes, (4) **cooling and screw recovery** (screw rotates backward to prepare the next shot while the molded part finishes solidifying), and (5) **mold open and part ejection**. Cooling consumes $60\%\text{–}80\%$ of total cycle time.

### 4.2 Mold design, clamping force, shrinkage, and defect diagnosis

Inside a two-plate or three-plate mold, melt travels through the **sprue** (entry bushing), **runners** (branch channels), and **gates** (thin entry restrictions that freeze quickly and allow clean degating) into the **cavities** *(Groover, Ch. 13)*.

> [!info] Injection molding clamping force and shrinkage compensation
> - **Required clamping force ($F_{\text{clamp}}$):** must exceed the separating force generated by average cavity pressure $p_{\text{cav}}$ acting over the total **projected area** $A_{\text{proj}}$ of all cavities plus runners and sprue viewed along the clamping axis (multiplied by a design safety factor, typically $1.15\text{–}1.25$):
> $$F_{\text{clamp}} = SF \cdot p_{\text{cav}} A_{\text{proj}}$$
> - **Mold shrinkage compensation ($S$):** thermoplastics contract thermally (and during crystallization for semicrystalline grades such as PE, PP, nylon) by linear shrinkage $S$ ($0.004\text{–}0.025\text{ mm/mm}$). Mold cavity dimension $L_{\text{mold}}$ is cut oversized relative to target part dimension $L_{\text{part}}$:[^mold-shrinkage]
> $$L_{\text{mold}} = \frac{L_{\text{part}}}{1 - S} \approx L_{\text{part}}(1 + S)$$
> *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*

| Molding Defect | Visual Symptom | Primary Root Cause | Corrective Action |
|---|---|---|---|
| **Short shot** | Incomplete part; cavity not fully filled | Insufficient shot volume, low injection pressure, or premature freeze-off | Raise shot size, melt/mold temp, or injection pressure/speed |
| **Flash** | Thin polymer fin extruded along parting line | Cavity pressure force exceeds clamping force, or worn mold faces | Increase clamping tonnage or reduce injection/packing pressure |
| **Sink marks & voids** | Surface depressions (or internal bubbles) in thick bosses/ribs | Inadequate packing pressure or gate freezes before thick core cools | Maintain uniform wall thickness; enlarge gate; raise hold pressure |
| **Weld (knit) lines** | Visible seam or weak line where two flow fronts meet | Cool melt fronts meet around cores/holes without sufficient pressure | Raise melt/mold temperature; relocate gate; add vent at weld line |
| **Jetting** | Worm-like squiggly fold near gate | High-speed melt shoots straight across open cavity without wall contact | Use tab/fan gate or reduce initial fill speed |
| **Burn marks** | Blackened charring at far end of fill | Trapped air compressed adiabatically (diesel effect) at blind end | Clean or enlarge mold vents; lower injection speed |

![[d4b-5-injection-blow-thermoform.png|560]]
*Fig. 4. Three major thermoplastic shaping routes: (a) reciprocating-screw injection molding, (b) extrusion blow molding, and (c) vacuum and pressure thermoforming. Adapted from Machine Design with Machine Shop Practice References, p. 17, and Groover, Ch. 13.*

### 4.3 Blow molding and thermoforming

**Blow molding** shapes jointless hollow containers (bottles, jars, fuel tanks, drums) by inflating a softened tubular preform inside a chilled split mold *(Machine Design with Machine Shop Practice References, p. 17; Groover, Ch. 13)*:

- **Extrusion blow molding (EBM):** an extruder drops a molten hollow tube (**parison**); split mold halves clamp the bottom shut, and compressed air through a **blow pin** inflates the parison against chilled walls (HDPE milk jugs, detergent bottles).
- **Injection blow molding (IBM):** a solid **preform** with finished neck threads is injection molded first, then transferred to a blow mold and inflated (high-precision pharmaceutical bottles, zero flash).
- **Injection stretch blow molding (ISBM):** an injection-molded preform (typically PET) is stretched axially by a **stretch rod** while simultaneously blown radially, creating **biaxial orientation** that boosts clarity, gas-barrier resistance, and hoop strength for carbonated beverage bottles *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*.

**Thermoforming** clamps a flat extruded thermoplastic sheet, heats it until rubbery (above $T_g$ or near $T_m$), and forces it onto a single-sided male or female mold *(Machine Design with Machine Shop Practice References, p. 17; Groover, Ch. 13)*:

- **Vacuum forming:** atmospheric air pushes the sheet into an evacuated mold ($\Delta p \le 0.1\text{ MPa}$); low tooling cost for packaging trays, refrigerator door liners, and bathtub shells.
- **Pressure forming:** positive compressed air ($0.3\text{–}0.7\text{ MPa}$) above the sheet drives sharper corner detail and faster cycle times.
- **Plug-assisted forming:** a mechanical plug pre-stretches the sheet before vacuum/air draws it into deep cavities, preventing excessive wall thinning in bottom corners *(Machine Design with Machine Shop Practice References, p. 17)*.

> [!tip] Quick fact
> - **Projected area**, not surface area or total wall area, sets **injection molding clamping force**. Include runners and sprue in $A_{\text{proj}}$.
> - **Flash** means clamping force is too low (or pressure too high); **short shot** means melt froze or ran out before filling; **sink marks** mean inadequate packing in thick sections.
> - **ISBM (stretch blow molding)** gives PET soda bottles biaxial orientation for strength and $\text{CO}_2$ retention.

> [!example] Worked Example 4. Injection Molding Clamping Force, Shot Volume, and Cavity Sizing
> A four-cavity two-plate mold produces rectangular polycarbonate brackets, each $80.0\text{ mm} \times 45.0\text{ mm} \times 3.0\text{ mm}$ thick. Average cavity pressure is $p_{\text{cav}} = 42\text{ MPa}$, and the sprue and runner system adds $15\%$ to the parts' projected area and $18\%$ to their solid volume. Using a clamping safety factor $SF = 1.25$ and linear mold shrinkage $S = 0.006$ ($0.6\%$), determine: (a) required clamping force in $\text{kN}$ and metric tonnes, (b) total shot volume in $\text{cm}^3$, and (c) mold cavity length along the $80.0\text{ mm}$ dimension.
>
> **Basis:** Projected area perpendicular to mold opening direction; exact shrinkage compensation $L_{\text{mold}} = L_{\text{part}}/(1 - S)$.
>
> **Step 1: Total projected area and clamping force**
> $$A_{\text{parts}} = 4 \times (80.0\text{ mm} \times 45.0\text{ mm}) = 14,400\text{ mm}^2$$
> $$A_{\text{proj}} = 1.15 \times 14,400\text{ mm}^2 = 16,560\text{ mm}^2$$
> $$F_{\text{min}} = p_{\text{cav}} A_{\text{proj}} = (42\text{ N/mm}^2)(16,560\text{ mm}^2) = 695,520\text{ N} = 695.52\text{ kN}$$
> $$F_{\text{clamp}} = 1.25 \times 695.52\text{ kN} = 869.40\text{ kN}$$
> $$F_{\text{tonnes}} = \frac{869,400\text{ N}}{9806.65\text{ N/tonne}} = 88.7\text{ metric tonnes}\quad (\text{select a }90\text{–}100\text{ tonne press})$$
>
> **Step 2: Total shot volume**
> $$V_{\text{parts}} = 4 \times (80.0 \times 45.0 \times 3.0\text{ mm}^3)\times 10^{-3} = 43.20\text{ cm}^3$$
> $$V_{\text{shot}} = 1.18 \times 43.20\text{ cm}^3 = 50.98\text{ cm}^3$$
>
> **Step 3: Mold cavity length**
> $$L_{\text{mold}} = \frac{L_{\text{part}}}{1 - S} = \frac{80.0\text{ mm}}{1 - 0.006} = 80.483\text{ mm}$$
> *(Note: the first-order approximation $L_{\text{part}}(1 + S) = 80.480\text{ mm}$ differs by only $0.003\text{ mm}$.)*
>
> > [!success] Answer
> > **(a)** $F_{\text{clamp}} = 869.4\text{ kN}$ ($88.7\text{ metric tonnes}$); **(b)** total shot volume $V_{\text{shot}} = 50.98\text{ cm}^3$; **(c)** mold cavity length $L_{\text{mold}} = 80.483\text{ mm}$.

---

## 5. Thermoset molding, rotational molding, calendering, and foaming

### 5.1 Compression molding, transfer molding, and RIM (thermosets)

Because thermosets undergo irreversible chemical cross-linking inside a **hot mold** ($150\text{–}190\ ^\circ\text{C}$) rather than cooling in a cold mold, sprues and runners cannot be reground and recycled like thermoplastic scrap. Three molding processes dominate thermosets *(Machine Design with Machine Shop Practice References, p. 18; Groover, Ch. 13)*:

- **Compression molding:** a pre-weighed thermoset molding compound (powder or compacted **preform**) is placed directly into a heated open mold cavity. As the upper platen closes at $10\text{–}50\text{ MPa}$, heat softens the resin and drives it to fill the cavity while cross-linking cures the part. **Flash molds** allow slight excess compound ($5\%\text{–}10\%$) to squeeze onto a flat flash land for easy venting; **positive molds** trap all material for maximum density; **semi-positive molds** combine both. Advantages are minimal flow length, low fiber breakage, and low material waste (used for dinnerware, switch housings, and electrical plates) *(Machine Design with Machine Shop Practice References, p. 18)*.
- **Transfer molding:** the thermoset charge is melted in a separate heated **transfer pot** (or plunger chamber) and forced through a sprue and runners into closed cavities. Because the mold is already shut before resin enters, transfer molding holds tighter parting-line tolerances and embeds delicate **metal pins or electrical inserts** without sweeping them out of position, at the cost of cured cull/runner scrap *(Groover, Ch. 13)*.
- **Reaction Injection Molding (RIM):** two low-viscosity liquid reactants (typically polyol + isocyanate to form **polyurethane**) are metered by high-pressure impingement into a **mixing head** and injected at low mold pressure ($<1\text{ MPa}$) where they polymerize and cross-link in situ. Low viscosity permits huge, complex auto body panels, bumpers, and skis on lightweight clamps *(Machine Design with Machine Shop Practice References, p. 18; Groover, Ch. 13)*.

![[d4b-5-thermoset-rotational-calender.png|540]]
*Fig. 5. (a) Thermoset compression molding, (b) pot transfer molding, (c) biaxial rotational molding, and (d) four-roll calendering. Adapted from Machine Design with Machine Shop Practice References, pp. 17–18, and Groover, Ch. 13.*

### 5.2 Rotational molding, calendering, and polymer foaming

- **Rotational molding (rotomolding):** a measured charge of fine polymer powder (usually polyethylene) is sealed inside a thin split metal mold and rotated **simultaneously about two perpendicular axes** inside an oven. Centrifugal force is negligible (rotation is slow, $4\text{–}20\text{ rpm}$); gravity tumbles the powder onto the hot wall where it melts layer by layer into a **jointless, low-stress hollow tank** of uniform thickness, followed by air/water spray cooling while still rotating. Because internal pressure is zero, molds are inexpensive sheet metal or cast aluminum (used for water tanks, kayaks, traffic barriers, and chemical totes) *(Groover, Ch. 13; Kalpakjian & Schmid, Ch. 19)*.
- **Calendering:** molten thermoplastic (predominantly PVC) passes through a stack of four heated, counter-rotating polished rolls (inverted-L or Z-configuration) that squeeze and meter it into wide, continuous sheet or film, or laminate it onto cloth or paper for credit cards, flooring, and coated fabrics *(Machine Design with Machine Shop Practice References, p. 17; Groover, Ch. 13)*.
- **Polymer foaming:** introduces gas bubbles via a **physical blowing agent** (dissolved $\text{N}_2$, $\text{CO}_2$, or pentane vaporizing on heating/pressure drop) or a **chemical blowing agent** (decomposing to release gas). **Closed-cell foams** (expanded polystyrene / Styrofoam, rigid polyurethane insulation) trap discrete gas pockets for buoyancy and thermal insulation; **open-cell foams** (flexible polyurethane cushions, acoustic sponges) allow air and fluid passage *(Machine Design with Machine Shop Practice References, p. 16; Groover, Ch. 13)*.

> [!tip] Quick fact
> - **Compression molding** places the charge directly in the heated cavity (lowest scrap, no runners); **transfer molding** pushes melt from a pot through runners (best for **delicate metal inserts**).
> - **Rotational molding** uses **biaxial rotation at slow speed** (gravity-driven, zero internal pressure), unlike centrifugal casting of metals which relies on high-speed centrifugal force.
> - **Calendering** is the high-speed continuous roll process used for **PVC sheet, flooring, and credit-card stock**.

> [!example] Worked Example 5. Thermoset Compression Molding Charge Mass and Press Force
> A phenolic electrical junction-box lid has a finished solid volume $V_{\text{part}} = 95.0\text{ cm}^3$ and cured density $\rho = 1.38\text{ g/cm}^3$. Using a semi-positive flash mold requiring an $8\%$ flash allowance by mass, a total projected cavity-plus-land area of $A_p = 18,000\text{ mm}^2$, and a molding pressure $p_m = 28\text{ MPa}$, calculate: (a) required preform charge mass in grams, and (b) required press clamping force in $\text{kN}$.
>
> **Basis:** Mass balance with flash allowance; uniform molding pressure over projected cavity and flash land area.
>
> **Step 1: Finished part mass and preform charge mass**
> $$m_{\text{part}} = \rho V_{\text{part}} = (1.38\text{ g/cm}^3)(95.0\text{ cm}^3) = 131.10\text{ g}$$
> $$m_{\text{charge}} = m_{\text{part}}(1 + 0.08) = (131.10\text{ g})(1.08) = 141.59\text{ g}$$
>
> **Step 2: Compression press force**
> $$F_{\text{press}} = p_m A_p = (28\text{ N/mm}^2)(18,000\text{ mm}^2) = 504,000\text{ N} = 504.0\text{ kN}$$
>
> > [!success] Answer
> > **(a)** Preform charge mass $m_{\text{charge}} = 141.6\text{ g}$; **(b)** press force $F_{\text{press}} = 504.0\text{ kN}$.

---

## 6. Composite manufacturing: open-mold, closed-mold, winding, pultrusion, and autoclave

### 6.1 Constituents, volume fractions, and void sensitivity

A **composite** combines two or more distinct materials (a structural fiber or particle reinforcement and a continuous binder matrix) that remain chemically separate to deliver higher specific strength and stiffness than either constituent alone *(Machine Design with Machine Shop Practice References, p. 19; Groover, Ch. 15)*. Advanced structural composites fall into four matrix classes: polymer-matrix (PMC), metal-matrix (MMC), ceramic-matrix (CMC), and carbon-carbon composites *(Machine Design with Machine Shop Practice References, p. 19)*. In **polymer-matrix composites (PMCs)**, continuous fibers (E-glass, S-glass, carbon/graphite, aramid/Kevlar) carry tensile load while a thermoset (epoxy, polyester, vinyl ester) or thermoplastic matrix transfers shear stress between fibers and shields them from abrasion and moisture.

> [!info] Fiber volume fraction ($V_f$), void content ($V_v$), and Rule of Mixtures
> Given fiber mass $m_f$ (density $\rho_f$), matrix mass $m_m$ (density $\rho_m$), and measured composite density $\rho_c$:
> - **Mass fractions:** $W_f = \dfrac{m_f}{m_f + m_m}$, $W_m = 1 - W_f$.
> - **Theoretical void-free composite density ($\rho_{ct}$):**
> $$\frac{1}{\rho_{ct}} = \frac{W_f}{\rho_f} + \frac{W_m}{\rho_m}$$
> - **Actual volume fractions and void volume fraction ($V_v$):**
> $$V_f = \frac{m_f / \rho_f}{(m_f + m_m)/\rho_c} = W_f \frac{\rho_c}{\rho_f}, \qquad V_m = W_m \frac{\rho_c}{\rho_m}, \qquad V_v = 1 - (V_f + V_m) = \frac{\rho_{ct} - \rho_c}{\rho_{ct}}$$
> - **Longitudinal stiffness (iso-strain Rule of Mixtures):** $E_L = E_f V_f + E_m V_m$.
> *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*

Every $1\%$ increase in **void volume fraction ($V_v$)** degrades interlaminar shear strength and compressive strength by roughly $5\%\text{–}10\%$, because voids act as stress risers inside the matrix and trigger delamination. Aerospace structures enforce $V_v < 1\%\text{–}2\%$, whereas marine hand lay-up tolerates $3\%\text{–}5\%$ voids *(Kalpakjian & Schmid, Ch. 19)*.

### 6.2 Open-mold processes: hand lay-up and spray-up

Open-mold processes cure fiberglass-polyester laminates at atmospheric pressure on a single-sided female or male mold *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*:

- **Hand lay-up (wet lay-up):** (1) apply release agent and pigmented **gel coat** for a smooth outer weather barrier, (2) lay dry woven roving or chopped-strand mat into the mold, (3) pour catalyzed resin and work it through the fibers using grooved **consolidation rollers** to expel trapped air bubbles, and (4) repeat plies to target thickness before room-temperature curing. Tooling cost is minimal (boats, architectural panels, large tanks), but fiber volume fraction stays modest ($V_f \approx 25\%\text{–}40\%$), only one side is smooth, and styrene emissions are high.
- **Spray-up:** a pneumatic **chopper gun** chops continuous glass roving into $25\text{–}50\text{ mm}$ lengths and sprays chopped fibers simultaneously with catalyzed polyester resin onto the mold, followed by manual rolling. Faster than hand lay-up for complex bathtubs and hulls, but chopped random fibers yield lower strength and even lower $V_f$ ($20\%\text{–}30\%$) *(Groover, Ch. 15)*.

### 6.3 Closed-mold processes: compression molding (SMC/BMC), RTM, and VARTM

Closed-mold processes enclose the laminate between two mold faces or under a vacuum membrane, delivering smooth surfaces on both sides, higher $V_f$, lower void content, and captured VOC emissions *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*:

- **Compression molding of SMC / BMC:** **Sheet Molding Compound (SMC)** (chopped glass fibers + thickened polyester paste in roll sheet form) or **Bulk Molding Compound (BMC)** (dough-like premix) is pressed in heated matched metal dies at $7\text{–}14\text{ MPa}$ for rapid $1\text{–}3\text{ min}$ automotive body-panel and hood cycles.
- **Resin Transfer Molding (RTM):** a dry tailored fiber preform is placed inside a rigid two-part closed mold, clamped shut, and low-viscosity thermoset resin is pumped in under positive pressure ($0.2\text{–}0.7\text{ MPa}$) until resin exits the vents. Gives two-sided dimensional control and $V_f \approx 45\%\text{–}55\%$.
- **Vacuum-Assisted RTM (VARTM / SCRIMP):** replaces the upper rigid mold half with a flexible **vacuum bag** sealed to a single-sided lower tool. Vacuum draws resin at $1\text{ atm}$ ($101\text{ kPa}$) across a high-permeability flow distribution mesh and peel ply into the dry preform, achieving **$V_f \approx 55\%\text{–}65\%$** and low voids on huge structures such as $60\text{ m}$ wind turbine blades and naval hulls without heavy presses *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*.

![[d4b-5-composite-processes.png|560]]
*Fig. 6. Composite manufacturing processes: (a) VARTM vacuum infusion, (b) filament winding kinematics, (c) continuous pultrusion, and (d) prepreg autoclave cure and void consolidation cycle. Adapted from Groover, Ch. 15, and Kalpakjian & Schmid, Ch. 19.*

### 6.4 Filament winding, pultrusion, and prepreg autoclave curing

- **Filament winding:** continuous resin-wetted fiber rovings (**wet winding**) or prepreg tows (**dry winding**) feed from a reciprocating carriage onto a rotating cylindrical or dome-ended mandrel *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*. Three standard winding patterns cover axisymmetry: **hoop (circumferential, $\alpha \approx 85^\circ\text{–}90^\circ$)** for radial burst resistance, **helical ($\alpha = 20^\circ\text{–}75^\circ$)** for combined axial and hoop loads, and **polar ($\alpha \approx 0^\circ\text{–}15^\circ$)** wrapping end-to-end over polar bosses. For a cylindrical mandrel of diameter $D$ rotating at speed $N$ ($\text{rev/s}$) and carriage axial velocity $v_{\text{carr}}$, the **winding angle $\alpha$** measured from the mandrel axis satisfies:
$$\tan\alpha = \frac{v_{\text{circ}}}{v_{\text{carr}}} = \frac{\pi D N}{v_{\text{carr}}}$$
  For thin-walled pressure vessels with $2:1$ hoop-to-axial membrane stress, netting analysis yields the classic optimum helical angle **$\alpha = \arctan(\sqrt{2}) = 54.74^\circ$** *(Kalpakjian & Schmid, Ch. 19)*.[^netting-angle]
- **Pultrusion:** pulls continuous fiber rovings and mats from creels through a resin impregnation bath, preforming dies, and a long heated steel **curing die** before caterpillar pullers draw the cured profile to a flying cutoff saw *(Groover, Ch. 15)*. Restricted to constant cross-sections (I-beams, channels, ladder rails, rebar), pultrusion achieves high axial fiber alignment and $V_f \approx 60\%\text{–}75\%$.
- **Prepreg lay-up and autoclave curing:** **prepreg** is woven fabric or unidirectional tape pre-impregnated with **B-stage** (partially cured, tacky) epoxy resin stored frozen until lay-up. Plies are stacked by hand or automated tape laying (ATL) at specified ply angles ($0^\circ, \pm 45^\circ, 90^\circ$), sealed under a vacuum bag with **release film, bleeder cloth, and breather mat**, and cured inside a pressurized **autoclave** ($0.5\text{–}0.8\text{ MPa}$ gas pressure, $120\text{–}180\ ^\circ\text{C}$). A mid-ramp temperature dwell lowers resin viscosity so vacuum extracts volatile gases while external autoclave pressure compresses any remaining bubbles to **$V_v < 1\%$** and pushes $V_f$ above $60\%$ *(Groover, Ch. 15; Kalpakjian & Schmid, Ch. 19)*.

> [!tip] Quick fact
> - **VARTM** uses **one rigid tool + flexible vacuum bag** ($\Delta p \le 1\text{ atm}$), making it ideal for huge parts like wind-turbine blades; **RTM** uses **two rigid matched molds** with positive injection pressure.
> - **Pultrusion** applies tension rather than extrusion pressure: caterpillar pullers **pull** continuous fibers through a heated curing die for constant cross-sections ($V_f \approx 60\%\text{–}75\%$).
> - **Autoclave curing** combines **vacuum inside the bag** (to draw out gases) with **external gas pressure** ($0.5\text{–}0.8\text{ MPa}$) to suppress voids below **$1\%$**.
> - Optimum filament-winding angle for a $2:1$ pressure vessel by netting analysis is **$\alpha \approx 54.7^\circ$** from the longitudinal axis.

> [!example] Worked Example 6. Composite Volume Fraction, Void Content, Rule of Mixtures, and Winding Kinematics
> A carbon-epoxy composite laminate is fabricated from $m_f = 620\text{ g}$ of carbon fiber ($\rho_f = 1.78\text{ g/cm}^3$, $E_f = 230\text{ GPa}$) and $m_m = 380\text{ g}$ of epoxy resin ($\rho_m = 1.20\text{ g/cm}^3$, $E_m = 3.5\text{ GPa}$). Archimedes testing measures the cured composite density as $\rho_c = 1.48\text{ g/cm}^3$. Separately, the same carbon tow is filament wound onto a $D = 300\text{ mm}$ cylindrical pressure-vessel mandrel rotating at $N = 45\text{ rpm}$ at a helical winding angle $\alpha = 54.7^\circ$. Calculate: (a) theoretical void-free density $\rho_{ct}$, (b) actual fiber, matrix, and void volume fractions ($V_f, V_m, V_v$), (c) longitudinal and transverse moduli ($E_L, E_T$), and (d) required carriage traverse speed $v_{\text{carr}}$ in $\text{mm/s}$.
>
> **Basis:** Standard mass-volume relations, Rule of Mixtures (iso-strain longitudinal, iso-stress transverse), and cylindrical winding kinematics.
>
> **Step 1: Mass fractions and theoretical void-free density $\rho_{ct}$**
> $$m_c = 620\text{ g} + 380\text{ g} = 1000\text{ g}, \qquad W_f = \frac{620}{1000} = 0.620, \qquad W_m = 0.380$$
> $$\frac{1}{\rho_{ct}} = \frac{W_f}{\rho_f} + \frac{W_m}{\rho_m} = \frac{0.620}{1.78\text{ g/cm}^3} + \frac{0.380}{1.20\text{ g/cm}^3} = 0.6650\text{ cm}^3/\text{g}$$
> $$\rho_{ct} = \frac{1}{0.6650\text{ cm}^3/\text{g}} = 1.504\text{ g/cm}^3$$
>
> **Step 2: Actual volume fractions and void fraction**
> $$V_f = W_f \frac{\rho_c}{\rho_f} = 0.620 \times \frac{1.48}{1.78} = 0.5155 \ (51.55\%)$$
> $$V_m = W_m \frac{\rho_c}{\rho_m} = 0.380 \times \frac{1.48}{1.20} = 0.4687 \ (46.87\%)$$
> $$V_v = 1 - (V_f + V_m) = 1 - (0.5155 + 0.4687) = 0.0158 \ (1.58\%)$$
> *(Check: $(\rho_{ct} - \rho_c)/\rho_{ct} = (1.5038 - 1.48)/1.5038 = 1.58\%$.)*
>
> **Step 3: Longitudinal and transverse elastic moduli**
> $$E_L = E_f V_f + E_m V_m = (230\text{ GPa})(0.5155) + (3.5\text{ GPa})(0.4687) = 120.2\text{ GPa}$$
> $$\frac{1}{E_T} = \frac{V_f}{E_f} + \frac{V_m}{E_m} = \frac{0.5155}{230\text{ GPa}} + \frac{0.4687}{3.5\text{ GPa}} = 0.13615\text{ GPa}^{-1} \implies E_T = 7.35\text{ GPa}$$
>
> **Step 4: Filament-winding carriage speed**
> $$v_{\text{circ}} = \frac{\pi D N}{60} = \frac{\pi (300\text{ mm})(45\text{ rev/min})}{60\text{ s/min}} = 706.86\text{ mm/s}$$
> $$v_{\text{carr}} = \frac{v_{\text{circ}}}{\tan\alpha} = \frac{706.86\text{ mm/s}}{\tan(54.7^\circ)} = 500.5\text{ mm/s}$$
>
> > [!success] Answer
> > **(a)** $\rho_{ct} = 1.504\text{ g/cm}^3$; **(b)** $V_f = 51.55\%$, $V_m = 46.87\%$, and void content $V_v = 1.58\%$; **(c)** $E_L = 120.2\text{ GPa}$ and $E_T = 7.35\text{ GPa}$; **(d)** carriage speed $v_{\text{carr}} = 500.5\text{ mm/s}$.

---

## 7. Self-checks

> [!question]- 1. A metal powder has an apparent density of $2.60\text{ g/cm}^3$ and is compacted to a green density of $6.40\text{ g/cm}^3$ at a final green height of $20.0\text{ mm}$. What is the compression ratio $CR$ and required die fill height $H_0$, and how would you avoid a soft, under-dense bottom in the compact?
> > [!success]- Answer
> > $CR = 6.40 / 2.60 = 2.462$, so $H_0 = 2.462 \times 20.0\text{ mm} = 49.23\text{ mm}$. Switch from single-action pressing to **double-action pressing** (or a floating die), which compresses from both ends and shifts the lower-density neutral zone to the mid-plane instead of the bottom corner.

> [!question]- 2. Compare PM oil impregnation, metallic infiltration, and Hot Isostatic Pressing (HIP) on porosity and mechanical behavior.
> > [!success]- Answer
> > **Oil impregnation** retains interconnected pores ($10\%\text{–}30\%$) and fills them with lubricant for self-lubricating bearings; **infiltration** fills pores with a lower-melting molten metal (such as Cu in Fe) to remove voids and raise strength and conductivity; **HIP** applies high inert-gas pressure at high temperature to eliminate internal pores and reach $100\%$ theoretical density.

> [!question]- 3. During single-screw extrusion of polyethylene, the extruded rod diameter measures $6.9\text{ mm}$ out of a $6.0\text{ mm}$ die. Name this effect, explain its physical cause, and state two ways to reduce it.
> > [!success]- Answer
> > The effect is **die swell (Barus effect)**, caused by **viscoelastic elastic recovery** of polymer chains stretched inside the die capillary. Reduce it by lengthening the **die land ($L_d$)** (giving chains time to relax inside the die) or lowering **extrusion shear rate / raising melt temperature** (shortening relaxation time).

> [!question]- 4. An injection-molded bracket exhibits thin fins along the parting line on one side and surface depressions opposite an internal stiffening rib. Diagnose both defects and give one parameter fix for each.
> > [!success]- Answer
> > Parting-line fins are **flash** (cavity separating force exceeds clamping force $\to$ increase clamping tonnage or lower injection/packing pressure). Depressions opposite a thick rib are **sink marks** (thick section shrinks after gate freeze-off $\to$ increase packing/holding pressure and time, enlarge the gate, or core out the thick rib).

> [!question]- 5. A cylindrical mandrel of diameter $D = 200\text{ mm}$ rotates at $N = 60\text{ rpm}$ while the filament-winding carriage traverses at $v_{\text{carr}} = 400\text{ mm/s}$. Calculate the helical winding angle $\alpha$ relative to the mandrel axis.
> > [!success]- Answer
> > $v_{\text{circ}} = \pi (200)(60)/60 = 628.32\text{ mm/s}$. Thus $\tan\alpha = 628.32 / 400 = 1.5708$, so $\alpha = 57.52^\circ$.

> [!question]- 6. A void-free E-glass/epoxy composite has $V_f = 0.60$, $\rho_f = 2.55\text{ g/cm}^3$, $E_f = 72\text{ GPa}$, $\rho_m = 1.20\text{ g/cm}^3$, and $E_m = 3.2\text{ GPa}$. Find the composite density $\rho_c$ and longitudinal modulus $E_L$.
> > [!success]- Answer
> > With $V_m = 1 - 0.60 = 0.40$: $\rho_c = 0.60(2.55) + 0.40(1.20) = 2.01\text{ g/cm}^3$, and $E_L = 0.60(72) + 0.40(3.2) = 44.48\text{ GPa}$.

> [!question]- 7. Why does autoclave curing of prepreg laminates use both vacuum inside the bag and positive external gas pressure outside the bag, rather than vacuum alone?
> > [!success]- Answer
> > Vacuum alone supplies at most $1\text{ atm}$ ($101\text{ kPa}$) of consolidation pressure and cannot prevent dissolved moisture or residual volatiles from expanding into bubbles at the $120\text{–}180\ ^\circ\text{C}$ cure temperature. Applying $0.5\text{–}0.8\text{ MPa}$ of external autoclave pressure keeps volatile gases compressed in solution while vacuum removes trapped air so that void content stays below $1\%$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. PM Density, Compression Ratio, Fill Depth, and Sintering Shrinkage
**Spot it:** "apparent density," "green density," "compression ratio," "fill height/depth," "compaction force," or "linear shrinkage during sintering."

**3-Minute Steps:**
1. Compute compression ratio $CR = \rho_g / \rho_a$, then powder fill depth $H_0 = CR \cdot H_{f,g}$.
2. If sintered dimensions $L_s$ and linear shrinkage $s$ are given, scale up to green dimensions first: $L_g = L_s / (1 - s)$ (and $V_s = V_g(1 - s)^3$).
3. Compaction force: $F_c = p_c A_p$ using **green projected area** $A_p$ perpendicular to the punch axis ($1\text{ MPa} \cdot \text{mm}^2 = 1\text{ N}$).

**Traps & conventions:** Using sintered area instead of green area for $A_p$ (small difference, usually $2\%\text{–}4\%$), or multiplying $L_s(1 + s)$ instead of dividing $L_s/(1 - s)$ when $s$ is large (as in MIM $15\%\text{–}20\%$). Remember $1\text{ short ton} = 2000\text{ lbf}$ ($8.896\text{ kN}$).

**Sanity check:** Typical PM $CR$ falls between $2.0$ and $3.0$; volumetric shrinkage is close to $3s$.

### Pattern 2. Polymer Single-Screw Extruder Operating Point
**Spot it:** "extruder," "barrel diameter $D$," "channel depth $H_c$," "helix angle $\theta$," "screw speed $N$," "die diameter $d_d$ and length $L_d$," "throughput $Q$," or "head pressure $p$."

**3-Minute Steps:**
1. Convert $N$ from $\text{rpm}$ to $\text{rev/s}$ ($N/60$) and all lengths to meters.
2. Compute drag flow $Q_d = \frac{1}{2}\pi^2 D^2 N H_c \sin\theta\cos\theta$, screw conductance $K_s = \frac{\pi D H_c^3 \sin^2\theta}{12 \eta L_m}$, and die conductance $K_d = \frac{\pi d_d^4}{128 \eta L_d}$.
3. Solve $p_{\text{op}} = Q_d / (K_s + K_d)$ and $Q_{\text{op}} = K_d p_{\text{op}}$; multiply by melt density $\rho_m$ for mass rate.

**Traps & conventions:** Keeping $N$ in $\text{rpm}$ instead of $\text{rev/s}$ makes $Q_d$ off by $60\times$; forgetting $H_c^3$ or $d_d^4$ exponents; omitting $\sin^2\theta$ in $K_s$.

**Sanity check:** Net throughput $Q_{\text{op}}$ must always lie strictly between $0$ and $Q_d$ (typically $50\%\text{–}85\%$ of $Q_d$).

### Pattern 3. Injection Molding Clamping Force, Shot Size, and Cavity Shrinkage
**Spot it:** "number of cavities," "projected area," "cavity pressure," "clamping tonnage," "runner percentage," or "mold shrinkage $S$."

**3-Minute Steps:**
1. Sum total projected area: $A_{\text{proj}} = n_{\text{cav}} A_{\text{part}} (1 + f_{\text{runner}})$.
2. Compute $F_{\text{clamp}} = SF \cdot p_{\text{cav}} A_{\text{proj}}$ (in $\text{N}$ if $\text{MPa}$ and $\text{mm}^2$ are used); divide by $9806.65\text{ N}$ for metric tonnes or $8896.44\text{ N}$ for US short tons.
3. For shot volume, sum $n_{\text{cav}} V_{\text{part}}(1 + f_{\text{vol}})$; for cavity dimension, $L_{\text{mold}} = L_{\text{part}}/(1 - S)$.

**Traps & conventions:** Using total 3D surface area instead of **projected area** normal to clamp motion; forgetting runner projected area; confusing metric tonne ($1000\text{ kgf} = 9.807\text{ kN}$) with US short ton ($2000\text{ lbf} = 8.896\text{ kN}$).

**Sanity check:** Typical plastic cavity pressures run $20\text{–}70\text{ MPa}$; a $4$-cavity small bracket mold needs $50\text{–}150\text{ tonnes}$.

### Pattern 4. Composite Volume Fraction, Void Content, and Rule of Mixtures
**Spot it:** "fiber weight/mass," "fiber density $\rho_f$," "matrix density $\rho_m$," "measured composite density $\rho_c$," "void content $V_v$," or "longitudinal/transverse modulus."

**3-Minute Steps:**
1. Compute mass fractions $W_f, W_m$ and theoretical density $1/\rho_{ct} = W_f/\rho_f + W_m/\rho_m$.
2. Find actual volume fractions $V_f = W_f (\rho_c/\rho_f)$ and $V_m = W_m (\rho_c/\rho_m)$.
3. Compute void fraction $V_v = 1 - V_f - V_m = (\rho_{ct} - \rho_c)/\rho_{ct}$, then $E_L = E_f V_f + E_m V_m$.

**Traps & conventions:** Substituting weight fraction $W_f$ directly into $E_L = E_f V_f + E_m V_m$ instead of volume fraction $V_f$; forgetting $V_m = 1 - V_f - V_v$ when voids exist.

**Sanity check:** Measured density $\rho_c$ must always be $\le \rho_{ct}$ (otherwise $V_v < 0$, signaling bad data or wrong constituent density); structural aerospace laminates keep $V_v < 0.02$.

### Pattern 5. Filament Winding Kinematics
**Spot it:** "mandrel diameter $D$," "mandrel rpm $N$," "carriage speed $v_{\text{carr}}$," or "helical winding angle $\alpha$."

**3-Minute Steps:**
1. Compute mandrel surface speed $v_{\text{circ}} = \pi D N / 60$ (for $N$ in $\text{rpm}$).
2. Apply $\tan\alpha = v_{\text{circ}} / v_{\text{carr}}$ (where $\alpha$ is measured from the longitudinal mandrel axis).

**Traps & conventions:** Measuring $\alpha$ from the hoop direction instead of the axial direction swaps $\tan\alpha$ and $\cot\alpha$ (hoop winding is $\alpha \to 90^\circ$ from axis).

**Sanity check:** Ideal pressure-vessel helical angle from netting analysis is $54.7^\circ$, where $v_{\text{carr}} = v_{\text{circ}}/\tan(54.7^\circ) \approx 0.708\,v_{\text{circ}}$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Variables and Units |
|---|---|---|
| **Sieve clear opening** | $S = \dfrac{1}{M} - t_w$ | $M$ mesh number ($\text{in}^{-1}$), $t_w$ wire dia ($\text{in}$) |
| **Apparent & tap density** | $\rho_a = \dfrac{m}{V_a},\quad \rho_{\text{tap}} = \dfrac{m}{V_{\text{tap}}}$ | $m$ ($\text{g}$), $V_a, V_{\text{tap}}$ ($\text{cm}^3$) |
| **Hausner ratio & Carr index** | $HR = \dfrac{\rho_{\text{tap}}}{\rho_a},\quad CI = \left(1 - \dfrac{\rho_a}{\rho_{\text{tap}}}\right)\times 100\%$ | Free-flowing powder if $HR < 1.25$ |
| **PM compression ratio** | $CR = \dfrac{H_0}{H_f} = \dfrac{\rho_g}{\rho_a}$ | $H_0$ fill depth, $H_f$ green height ($\text{mm}$) |
| **PM compaction force** | $F_c = p_c A_p$ | $p_c$ ($\text{MPa}$), $A_p$ green punch area ($\text{mm}^2$), $F_c$ ($\text{N}$) |
| **PM sintering shrinkage** | $L_s = L_g(1 - s),\quad V_s = V_g(1 - s)^3$ | $s$ linear shrinkage ($0.01\text{–}0.04$ PM; $0.15\text{–}0.20$ MIM) |
| **Power-law polymer melt** | $\tau = K\dot{\gamma}^n,\quad \eta_a = K\dot{\gamma}^{n-1}$ | $n < 1$ shear-thinning, $\dot{\gamma}$ shear rate ($\text{s}^{-1}$) |
| **Extruder drag flow** | $Q_d = \frac{1}{2}\pi^2 D^2 N H_c \sin\theta\cos\theta$ | $D, H_c$ ($\text{m}$), $N$ ($\text{rev/s}$), $\theta$ helix angle |
| **Screw & die conductances** | $K_s = \dfrac{\pi D H_c^3 \sin^2\theta}{12\eta L_m},\quad K_d = \dfrac{\pi d_d^4}{128\eta L_d}$ | $\eta$ ($\text{Pa}\cdot\text{s}$), lengths ($\text{m}$), $K$ ($\text{m}^3/(\text{s}\cdot\text{Pa})$) |
| **Extruder operating point** | $p_{\text{op}} = \dfrac{Q_d}{K_s + K_d},\quad Q_{\text{op}} = K_d p_{\text{op}}$ | $p_{\text{op}}$ ($\text{Pa}$), $Q_{\text{op}}$ ($\text{m}^3/\text{s}$) |
| **Injection clamping force** | $F_{\text{clamp}} = SF \cdot p_{\text{cav}} A_{\text{proj}}$ | $A_{\text{proj}}$ cavities + runners ($\text{mm}^2$), $p_{\text{cav}}$ ($\text{MPa}$) |
| **Polymer mold dimension** | $L_{\text{mold}} = \dfrac{L_{\text{part}}}{1 - S}$ | $S$ linear mold shrinkage ($\text{mm/mm}$) |
| **Composite void-free density** | $\dfrac{1}{\rho_{ct}} = \dfrac{W_f}{\rho_f} + \dfrac{W_m}{\rho_m}$ | $W_f, W_m$ weight fractions, $\rho$ ($\text{g/cm}^3$) |
| **Composite volume & void fraction** | $V_f = W_f \dfrac{\rho_c}{\rho_f},\quad V_v = 1 - (V_f + V_m) = \dfrac{\rho_{ct} - \rho_c}{\rho_{ct}}$ | $\rho_c$ measured composite density ($\text{g/cm}^3$) |
| **Composite Rule of Mixtures** | $E_L = E_f V_f + E_m V_m,\quad \dfrac{1}{E_T} = \dfrac{V_f}{E_f} + \dfrac{V_m}{E_m}$ | $E_L$ longitudinal, $E_T$ transverse modulus ($\text{GPa}$) |
| **Filament winding angle** | $\tan\alpha = \dfrac{\pi D N}{60\,v_{\text{carr}}}$ | $\alpha$ from mandrel axis, $D$ ($\text{mm}$), $N$ ($\text{rpm}$), $v_{\text{carr}}$ ($\text{mm/s}$) |

---

## Appendix B. Board traps

1. **Higher mesh number means finer powder, not coarser:** $325\text{ mesh}$ ($44\ \mu\text{m}$) is much finer than $100\text{ mesh}$ ($149\ \mu\text{m}$).
2. **Sintering melts nothing in single-metal PM:** Sintering occurs at $0.7\text{–}0.9\,T_m$ (solid-state diffusion); melting the bulk part would destroy the porous network and precision shape.
3. **Neutral-zone location in single-action vs. double-action pressing:** Minimum green density lies at the **bottom** in single-action pressing, but at the **mid-height** in double-action pressing.
4. **Impregnation vs. infiltration:** **Impregnation** puts oil or resin into pores (self-lubricating bearings or sealing); **infiltration** draws a molten lower-melting metal (like Cu into Fe) into pores.
5. **Compaction pressure range discrepancy:** The local reference table lists $3\text{ to }120\text{ tons/in}^2$; standard cold die compaction sits in **$10\text{ to }50\text{ tons/in}^2$ ($140\text{–}700\text{ MPa}$)** because carbide dies are required above $\sim 70\text{ tons/in}^2$.[^pm-pressure]
6. **Plastics paraffin formula and SG generalization:** The local sheet writes $C_n H_{2n+2}$ and $SG = 1.1\text{–}1.6$ for plastics broadly; unfilled polyolefins ($SG = 0.90\text{–}0.97$) float on water while PTFE reaches $2.15$.[^plastic-formula]
7. **Extruder speed units in $Q_d$:** Leaving $N$ in $\text{rpm}$ instead of $\text{rev/s}$ inflates drag flow by $60\times$.
8. **Die swell direction:** Extrudate diameter $D_e$ is **larger** than die diameter $D_d$ ($D_e/D_d > 1$) because viscoelastic chains recover elastic strain as they exit the die.
9. **Injection clamping uses projected area, not 3D surface area:** Always include runner and sprue projected areas, never side walls parallel to mold opening.
10. **Flash vs. short shot vs. sink marks:** Flash = clamping too low or pressure too high; short shot = incomplete fill; sink marks = under-packed thick walls.
11. **Weight fraction vs. volume fraction in composite $E_L$:** Always convert $W_f \to V_f = W_f(\rho_c/\rho_f)$ before applying the Rule of Mixtures.
12. **Filament-winding angle reference axis:** $\alpha$ is measured from the **longitudinal mandrel axis** ($\alpha = 54.7^\circ$ for $2:1$ pressure vessels; hoop winding is $\alpha \approx 90^\circ$).

---

## Appendix C. Source index

### Local Reference Source (`Machine Design with Machine Shop Practice References.pdf.txt`)

| Page | Topic in Source | Mapped Pack Section |
|---|---|---|
| p. 14 | Cobalt binder in carbides; PM flow diagram; porous bearing application | Sections 1.1, 2.4 |
| p. 15 | Melt atomization ($>80\%$ share, water/gas & rotating electrode); mixing/blending; green compact ($3\text{–}120\text{ tons/in}^2$); 3-stage sintering (burnoff, high-T $10\text{ min–hrs}$, cooling); secondary ops (repressing, tumbling, impregnation); thermoplastics vs. thermosets | Sections 1.2, 2.1, 2.3, 2.4, 3.1; Footnotes |
| p. 16 | Thermoplastic list (ABS, acrylics, cellulosics, PTFE, nylon, PC, PE, PS, vinyls); thermoset list (epoxies, melamines, phenolics, polyesters, silicones, urea-formaldehyde); additives (fillers, dyes, pigments, plasticizers, lubricants, stabilizers) | Sections 3.1, 5.2 |
| p. 17 | Thermoplastic processes: injection molding, extrusion, blow molding (parison, blow pin), blown film extrusion, calendering, vacuum & pressure thermoforming (plug-assisted) | Sections 3.3, 3.4, 4.1, 4.3, 5.2 |
| p. 18 | Thermoset compression molding, laminating, Reaction Injection Molding (RIM, polyurethane); elastomers; ceramics overview (not in [[Powder Metallurgy, Polymer, and Composite Processing]] scope) | Sections 5.1, 6.2 |
| p. 19 | Composites definition, 3 families (laminar, particulate, fiber-reinforced), 4 advanced composite classes (PMC, MMC, C-C, CMC) | Section 6.1 |

### Textbook References (by chapter)

| Source | Scope Mapped to Pack |
|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 13–16** | Ch. 13: polymer melt rheology, power law, die swell, single-screw extrusion ($Q_d, K_s, K_d$), blown film, injection molding, blow molding, thermoforming, compression/transfer/rotational molding, calendering, foaming; Ch. 14: elastomer processing context; Ch. 15: PMC open/closed molding (hand lay-up, spray-up, SMC, RTM, VARTM), filament winding, pultrusion, prepreg autoclave cure; Ch. 16: PM production, mesh/sieve, apparent/tap density, compaction, CIP/HIP, sintering, secondary ops, MIM |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*, Ch. 17–19** | Ch. 17: PM atomization, Hausner ratio, density gradients, sintering diffusion mechanisms, infiltration, MIM; Ch. 18: ceramic forming context; Ch. 19: polymer melt fracture, ISBM biaxial stretch blow molding, composite void degradation, netting analysis ($54.74^\circ$), autoclave dwell and consolidation |

[^pm-pressure]: *Machine Design with Machine Shop Practice References* (p. 15) lists die compaction pressures of $3\text{ to }120\text{ tons/in}^2$ ($41\text{ to }1650\text{ MPa}$). Commercial cold die compaction for aluminum, copper, bronze, and iron parts typically operates at $10\text{ to }50\text{ tons/in}^2$ ($140\text{ to }700\text{ MPa}$) because tool-steel dies yield above roughly $700\text{–}1000\text{ MPa}$; pressures approaching $120\text{ tons/in}^2$ require tungsten-carbide tooling or specialized double-press cycles *(Groover, Ch. 16; Kalpakjian & Schmid, Ch. 17)*.

[^plastic-formula]: *Machine Design with Machine Shop Practice References* (p. 15) heads the plastics section with "$C_n H_{2n+2}$ paraffin-type hydrocarbon, $SG = 1.1\text{ to }1.6$." Strictly, $C_n H_{2n+2}$ is the saturated alkane series (which high-molecular-weight linear polyethylene approaches as $(C_2H_4)_n$), whereas engineering polymers contain heteroatoms ($\text{O}, \text{N}, \text{Cl}, \text{F}, \text{Si}$) and span specific gravities from $0.90$ (polypropylene) and $0.91\text{–}0.97$ (PE) up to $2.15\text{–}2.20$ (PTFE/Teflon) and $>1.8$ for mineral-filled thermosets *(Groover, Ch. 13)*.

[^extruder-model]: The linear throughput model $Q_x = Q_d - K_s p$ assumes isothermal, Newtonian flow in a shallow rectangular unwrapped screw channel without flight-clearance leakage. Real polymer melts are shear-thinning ($n < 1$) and experience viscous dissipation heating, so the Newtonian operating point is a first-order sizing estimate *(Groover, Ch. 13)*.

[^mold-shrinkage]: Defining linear mold shrinkage as $S = (L_{\text{mold}} - L_{\text{part}})/L_{\text{mold}}$ yields the exact cavity dimension $L_{\text{mold}} = L_{\text{part}}/(1 - S)$. Many molding handbooks also use the first-order Taylor approximation $L_{\text{mold}} \approx L_{\text{part}}(1 + S)$, which agrees within $0.04\%$ for $S \le 0.02$ *(Groover, Ch. 13)*.

[^netting-angle]: From thin-walled pressure vessel membrane equilibrium, hoop stress is twice axial stress ($\sigma_\theta = 2\sigma_z$). Neglecting matrix load-sharing (netting analysis), fibers oriented at $\pm\alpha$ to the cylinder axis satisfy $\sigma_\theta / \sigma_z = \tan^2\alpha = 2$, which yields $\alpha = \arctan(\sqrt{2}) = 54.74^\circ$ *(Kalpakjian & Schmid, Ch. 19)*.
