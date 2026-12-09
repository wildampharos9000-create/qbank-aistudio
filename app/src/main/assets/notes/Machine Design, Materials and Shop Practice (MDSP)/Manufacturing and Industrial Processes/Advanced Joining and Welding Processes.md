---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Welding & joining processes"
subtopic:
  - "Welding & joining processes"
  - "Welding — fundamentals"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - Fusion welding, solid-state welding, brazing, and soldering classification
  - Shielded Metal Arc Welding (SMAW), AWS electrode classification, and DCEP/DCEN polarity
  - Gas Metal Arc Welding (GMAW/MIG/MAG) transfer modes and Flux-Cored Arc Welding (FCAW)
  - Gas Tungsten Arc Welding (GTAW/TIG), Submerged Arc Welding (SAW), and Plasma Arc Welding (PAW)
  - Electroslag Welding (ESW) and Thermit welding
  - Oxy-acetylene welding (OAW) flame types and oxy-fuel cutting (OFC) time and gas calculations
  - Electron Beam Welding (EBW) and Laser Beam Welding (LBW)
  - Resistance Spot (RSW), Seam (RSEW), Projection (RPW), Flash, and Upset welding
  - Solid-state welding (cold, roll, friction, friction stir, ultrasonic, diffusion, explosion)
  - Brazing versus soldering (450 C threshold), sweating, wiping, and soldering fluxes
  - Fusion zone, Heat-Affected Zone (HAZ), arc heat input, melting efficiency, and carbon equivalent
  - Residual stresses, weld defects, destructive tests, and Non-Destructive Testing (NDT)
sources:
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 29-31 (Fundamentals of Welding, Welding Processes, Brazing, Soldering, and Adhesive Bonding)"
  - "Kalpakjian and Schmid, Manufacturing Engineering and Technology, Ch. 30-32 (Fusion Welding, Solid-State Welding, Brazing, Soldering, and Weld Metallurgy)"
  - "AWS Welding Handbook (AWS A3.0 Standard Welding Terms and Definitions; Electrode Classification and NDT)"
tags:
  - manufacturing
  - welding
  - joining
  - brazing
  - soldering
  - ndt
  - metallurgy
needs:
  - "[[Phase Diagrams, Phase Transformations and Heat Treatment]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---

# Advanced joining and welding processes

> [!abstract] Overview
> - **Section 1:** classification of joining processes, SMAW electrode codes and polarity, GMAW/FCAW/GTAW/SAW/PAW arc processes, electroslag and Thermit welding, and oxy-acetylene welding and cutting calculations (Worked Examples 1 to 3).
> - **Section 2:** high-energy Electron Beam (EBW) and Laser Beam (LBW) keyhole welding, resistance welding Joule heating ($H = I^2 R t$), spot, seam, projection, flash, and upset welding, plus arc heat input and spot-weld thermal efficiency (Worked Examples 4 and 5).
> - **Section 3:** solid-state welding (cold, roll, friction, friction stir, ultrasonic, diffusion, and explosion welding), the dissimilar-metals board convention, brazing versus soldering across the $450^\circ\text{C}$ ($840^\circ\text{F}$) boundary, sweating, wiping, and flux cleanup rules.
> - **Section 4:** fusion zone and Heat-Affected Zone (HAZ) metallurgy, carbon equivalent ($CE$) and preheat assessment, residual stresses, weld defects, destructive testing, and Non-Destructive Testing (VT, PT, MT, UT, RT, ET) (Worked Example 6).
> - **Section 5 and Appendices:** seven folded self-checks, the 3-Minute Solving Guide, Formula Sheet, Board Traps, and Source Index.

**Sources.** Process physics, classifications, heat-input equations, and metallurgy follow Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Chapters 29 to 31) and Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Chapters 30 to 32), both cited by chapter. Electrode codes, flame-threshold definitions, and inspection terminology follow the *AWS Welding Handbook* and AWS A3.0. Disagreements between textbook usage and Philippine ME board conventions are flagged alongside the physics and collected in Appendix B.

**How to read this pack.** Sections 1 through 3 cover process selection, hardware differences, and the cutting-time, gas-consumption, heat-input, and resistance-heating calculations. Section 4 connects heat input to steel hardenability, cracking defects, and NDT selection. Read the worked examples with a calculator, since the board mixes SI and Imperial units inside the same problem stem.

**Assumed background.** Workshop safety, gas cylinders, and basic SMAW/OAW shop setup in [[Workshop Theory and Practice Overview|Workshop Theory and Practice]], iron-carbon phase transformations and martensite hardening in [[Phase Diagrams, Phase Transformations and Heat Treatment]], alloy designations and corrosion in [[Engineering Materials and Corrosion]], and fillet/butt weld stress sizing in [[Welded Joints]].

---

## 1. Arc welding and chemical fusion processes

### 1.1 Classification of permanent joining processes and weld joints

Engineering assemblies rely on permanent joining when casting or machining a single monolithic part is uneconomical or geometrically impossible. The American Welding Society (AWS) groups thermal and mechanical joining processes by the physical state of the faying surfaces during coalescence *(Groover, Ch. 29; AWS Welding Handbook)*:

> [!info] Fusion welding versus solid-state welding
> **Fusion welding** melts the faying surfaces of the base metals (usually with an added filler metal of matching composition) so that atoms mix in a liquid weld pool and solidify into a continuous joint. **Solid-state welding** produces coalescence at temperatures below the melting point $T_m$ of the base metals through pressure, plastic deformation, friction, or atomic diffusion without forming a liquid pool. *(Groover, Ch. 29)*

A third group, **brazing and soldering**, melts only a lower-melting filler alloy while the base metals remain solid; capillary action draws the molten filler into a tight gap *(Groover, Ch. 31)*. Adhesive bonding and mechanical fastening complete the joining family covered alongside structural [[Welded Joints]].

Five basic joint geometries appear in welding specifications: **butt**, **lap**, **T-joint**, **corner**, and **edge** joints. Groove welds (square, V, bevel, U, J) join plates edge-to-edge in butt and corner assemblies, whereas **fillet welds** deposit triangular beads along lap, T, and corner intersections *(Groover, Ch. 29; Kalpakjian & Schmid, Ch. 30)*.

> [!tip] Quick fact
> - **Coalescence** is the union of two surfaces into one continuous metallic crystal structure across the interface.
> - **Autogenous weld:** a fusion weld made without any added filler metal (common in thin-sheet GTAW, LBW, and EBW).
> - **Weldability** is the capacity of a metal or metal combination to be welded into a defect-free structure under fabrication conditions.

### 1.2 Shielded Metal Arc Welding polarity and AWS electrode codes

**Shielded Metal Arc Welding (SMAW)** strikes an electric arc between a consumable, flux-coated metal rod (stick electrode) and the grounded workpiece. Arc temperatures reach roughly $5000\text{–}6000^\circ\text{C}$, melting both the tip of the core wire and a shallow pool in the base plate *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*.

As the electrode coating burns, it performs four simultaneous functions:
1. **Gas shielding:** decomposition releases $\text{CO}_2$ and $\text{CO}$ that displace atmospheric $\text{O}_2$ and $\text{N}_2$ from the molten pool.
2. **Slag formation:** molten oxides and silicates float to the top of the weld bead, where they protect the solidifying metal from oxidation and slow its cooling rate.
3. **Arc stabilization:** ionizing compounds (such as potassium or sodium silicates) keep the arc steady, especially on alternating current (AC).
4. **Alloying and deoxidizing:** ferro-manganese, silicon, or iron powder compensates for element loss across the arc and increases deposition rate.

Power-source polarity changes where heat concentrates in the arc circuit *(Kalpakjian & Schmid, Ch. 30; AWS Welding Handbook)*:

| Polarity | Legacy Name | Electrode | Workpiece | Heat Distribution & Effect |
|---|---|---|---|---|
| **DCEP** | Direct Current Reverse Polarity (DCRP) | Positive ($+$) | Negative ($-$) | Electrons hit electrode, while heavy ions and arc energy concentrate ~2/3 heat into the work for **deep penetration**; breaks up surface oxides on Al/Mg (cathodic cleaning) |
| **DCEN** | Direct Current Straight Polarity (DCSP) | Negative ($-$) | Positive ($+$) | Electrons strike the workpiece, giving shallower weld penetration in SMAW/GMAW or faster electrode melting in SMAW; standard for **GTAW** on steel to protect the tungsten tip |
| **AC** | Alternating Current | Alternates | Alternates | Balanced heat and cleaning; prevents **arc blow** when welding magnetized steel or near corners |

> [!note] Polarity naming convention
> Older textbooks and Philippine shop reviewers often write **straight polarity** for DCEN and **reverse polarity** for DCEP. Modern AWS standards replace those terms with **DCEN** (Direct Current Electrode Negative) and **DCEP** (Direct Current Electrode Positive) so the sign on the electrode holder is unambiguous *(AWS Welding Handbook)*.

Carbon and low-alloy steel SMAW electrodes carry a four- or five-digit AWS A5.1/A5.5 designation such as **E6010** or **E7018**:
- **E** denotes an arc-welding **electrode**.
- **First two digits** (or first three in five-digit codes like E11018) give the **minimum ultimate tensile strength** of the weld deposit in $\text{ksi}$ ($60\text{ ksi} = 60,000\text{ psi}$; $70\text{ ksi} = 70,000\text{ psi}$).
- **Next-to-last digit** specifies **welding position**: `1` = all positions (flat, horizontal, vertical, overhead), `2` = flat and horizontal fillet only, `4` = flat, horizontal, overhead, and vertical-down.
- **Last digit** (and last two digits together) specifies the **flux coating chemistry, slag characteristics, and usable current/polarity**. For example, **E6010** has a high-cellulose sodium coating for deep penetration on **DCEP only** (pipe root passes), whereas **E7018** has a **low-hydrogen iron-powder potassium** coating for **AC or DCEP** on crack-sensitive structural steels *(AWS Welding Handbook)*.

> [!tip] Quick fact
> - **E6010:** $60\text{ ksi}$ UTS, all positions (`1`), high-cellulose sodium flux (`0`), **DCEP only**, deep root penetration.
> - **E7018:** $70\text{ ksi}$ UTS, all positions (`1`), **low-hydrogen** iron-powder coating (`8`), **AC or DCEP**; must be stored in a heated rod oven to prevent moisture pickup and hydrogen cracking.
> - **Arc blow** is deflection of a DC arc by asymmetric magnetic fields around the workpiece; switching to **AC** eliminates it.

![[d4b-6-arc-welding-processes.png|560]]
*Fig. 1. Process comparison of (a) SMAW, (b) GTAW, and (c) SAW, with AWS A5.1 SMAW electrode classification breakdown for E7018. Adapted from Groover, Ch. 30, and AWS Welding Handbook.*

### 1.3 Gas-shielded and high-deposition arc processes

Manual SMAW suffers from low duty cycle because welders stop every few inches to replace stub electrodes and chip off solidified slag. Industrial fabrication overcomes this limit through continuous wire-fed or non-consumable arc processes *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*:

**Gas Metal Arc Welding (GMAW, MIG/MAG)** feeds a bare solid wire continuously from a spool through a copper contact tip while shielding the arc with an externally supplied gas stream. When the shielding gas is argon or helium (for aluminum, copper, or stainless steel), shop practice calls the process **MIG**; when active gases ($\text{CO}_2$ or $\text{Ar}+\text{O}_2/\text{CO}_2$ mixtures for carbon steel) participate in arc chemistry, it is called **MAG** *(Groover, Ch. 30)*. Metal crosses the arc in four distinct transfer modes:
- **Short-circuiting (dip) transfer:** low voltage and current; wire touches the pool repeatedly ($50\text{–}200\text{ times/s}$); suitable for thin sheet and out-of-position welds, though prone to lack of fusion on thick plate.
- **Globular transfer:** medium current with $\text{CO}_2$ shielding; large droplets fall under gravity with high spatter, limited to flat/horizontal fillets.
- **Spray transfer:** high current above a transition threshold in argon-rich gas ($\ge 80\%\text{ Ar}$); fine droplets pinch off axially with minimal spatter and deep penetration, restricted to flat/horizontal positions because of the large fluid pool.
- **Pulsed-spray (GMAW-P):** alternates high peak pulses (spray detachment) with low background current (pool cooling) so spray-quality welds can run out of position on thin sections.

**Flux-Cored Arc Welding (FCAW)** uses a tubular continuous wire filled with flux, deoxidizers, and alloying powders instead of a solid wire. **Self-shielded FCAW (FCAW-S)** generates its own gas shield from core ingredients and tolerates outdoor wind on structural erection, whereas **gas-shielded FCAW (FCAW-G)** adds external $\text{CO}_2$ or $\text{Ar-CO}_2$ for higher toughness and cleaner beads *(Groover, Ch. 30)*.

**Gas Tungsten Arc Welding (GTAW, TIG)** maintains an arc between a **non-consumable tungsten electrode** and the workpiece under an inert **argon or helium** blanket (Fig. 1b). If filler metal is needed, it is fed separately into the leading edge of the puddle. **DCEN** (electrode negative) is used for steel, stainless steel, copper, and titanium because roughly two-thirds of arc heat enters the workpiece rather than overheating the tungsten tip. **AC** is required for **aluminum and magnesium** so the positive half-cycle (DCEP) blasts away refractory $\text{Al}_2\text{O}_3$ or $\text{MgO}$ surface oxides (melting point of $\text{Al}_2\text{O}_3 \approx 2050^\circ\text{C}$ vs. $660^\circ\text{C}$ for Al) while the negative half-cycle cools the tungsten. Common tungsten alloys use **cerium** (orange, EWCe-2), **lanthanum** (gold/blue, EWLa), or **thorium** (red, EWTh-2, radioactive) oxides to lower work function and ease arc starting *(Kalpakjian & Schmid, Ch. 30)*.

**Submerged Arc Welding (SAW)** buries both the arc and the continuous bare electrode wire completely beneath a thick blanket of **granular fusible flux** fed from a hopper (Fig. 1c). Because the arc is hidden, there is no UV flash, spatter, or fume plume, currents reach $400\text{–}2000\text{ A}$, and thermal efficiency reaches $90\%\text{–}99\%$. However, the large molten pool restricts SAW to **flat and horizontal** welds on thick pressure vessels, ship hulls, and structural girders *(Groover, Ch. 30)*.

**Plasma Arc Welding (PAW)** passes a GTAW-like arc through a water-cooled copper **constricting nozzle**, ionizing the orifice gas into a tight, high-velocity plasma jet at temperatures up to $20,000\text{–}30,000^\circ\text{C}$. In **keyhole mode**, the plasma jet penetrates all the way through plates up to $6\text{–}10\text{ mm}$ thick in a single pass with near-zero bevel preparation *(Kalpakjian & Schmid, Ch. 30)*.

| Process | Electrode | Shielding | Slag? | Typical Position | Primary Strength |
|---|---|---|---|---|---|
| **SMAW** | Consumable stick | Burned flux coating | Yes | All | Portable, simple, outdoor-tolerant |
| **GMAW** | Consumable solid wire | External gas ($\text{Ar}, \text{He}, \text{CO}_2$) | No | All (short-circuit/pulsed) | High speed, no slag cleanup |
| **FCAW** | Consumable flux-cored tube | Core flux (+ optional gas) | Yes | All | High deposition outdoors (FCAW-S) |
| **GTAW** | Non-consumable W | Inert gas ($\text{Ar}, \text{He}$) | No | All | Highest weld purity; thin & reactive metals |
| **SAW** | Consumable bare wire | Granular flux mound | Yes | Flat / horizontal only | Highest arc efficiency ($90\text{–}99\%$) & thick plate |
| **PAW** | Non-consumable W (constricted) | Orifice + shield inert gas | No | Flat / mechanized | Deep keyhole penetration, high stability |

### 1.4 Electroslag welding (ESW) and Thermit welding (TW)

**Electroslag Welding (ESW)** joins thick vertical plates ($25\text{ to }300+\text{ mm}$) in a single upward pass using water-cooled copper molding shoes. An electric arc strikes at the bottom of the joint only to melt a starting charge of conductive flux into a deep **molten slag bath**. Once submerged, the arc extinguishes completely and current passes through the resistive molten slag ($I^2 R$ Joule heating at $\sim 1900^\circ\text{C}$), melting the vertical plate faces and continuously fed filler wire as the shoes travel upward *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*.

**Thermit Welding (TW)** produces superheated liquid iron without electrical power via an exothermic **aluminothermic reduction** ignited inside a refractory crucible above a sand or ceramic mold surrounding the joint *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*:

$$8\text{Al} + 3\text{Fe}_3\text{O}_4 \longrightarrow 9\text{Fe} + 4\text{Al}_2\text{O}_3 + \text{heat}$$

*(For ferric oxide $\text{Fe}_2\text{O}_3$, the balanced reaction is $2\text{Al} + \text{Fe}_2\text{O}_3 \longrightarrow 2\text{Fe} + \text{Al}_2\text{O}_3 + \text{heat}$.)* Ignited at roughly $1300^\circ\text{C}$ with a magnesium fuse, the reaction reaches $\sim 2500\text{–}3000^\circ\text{C}$ in seconds; liquid steel taps from the bottom of the crucible into the joint cavity while lighter alumina slag floats to the riser. TW is used primarily for joining **continuous welded railroad rails** in the field and repairing massive steel castings or ship stern frames.

> [!tip] Quick fact
> - **ESW** is an **arc process only at startup**; steady-state melting comes from **electrical resistance of the molten slag bath**, strictly in the **vertical** position.
> - **Thermit welding** relies on exothermic reduction of iron oxide by **aluminum powder** ($\sim 2500^\circ\text{C}$) and is standard for **railroad track** butt joints.

### 1.5 Oxy-acetylene welding (OAW) and oxy-fuel cutting (OFC)

**Oxy-Acetylene Welding (OAW)** burns acetylene ($\text{C}_2\text{H}_2$) with pure oxygen ($\text{O}_2$) in two sequential combustion stages *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*:

1. **Primary combustion (inner cone, $\sim 3100\text{–}3400^\circ\text{C}$):**
   $$\text{C}_2\text{H}_2 + \text{O}_2 \longrightarrow 2\text{CO} + \text{H}_2 + \text{heat}$$
   Both carbon monoxide ($\text{CO}$) and hydrogen ($\text{H}_2$) act as reducing agents that protect the molten weld puddle from oxidation.
2. **Secondary combustion (outer envelope, $\sim 1260\text{–}2100^\circ\text{C}$):**
   $$2\text{CO} + \text{O}_2 \longrightarrow 2\text{CO}_2 \qquad \text{and} \qquad 2\text{H}_2 + \text{O}_2 \longrightarrow 2\text{H}_2\text{O}$$
   Atmospheric oxygen completes combustion in the cooler outer envelope and preheats the base metal around the puddle.

Adjusting the $\text{O}_2$-to-$\text{C}_2\text{H}_2$ volume ratio produces three distinct flames (Fig. 2):

| Flame Type | $\text{O}_2 : \text{C}_2\text{H}_2$ Ratio | Visual Appearance | Metallurgical Effect & Typical Metals |
|---|---|---|---|
| **Neutral** | $\approx 1.0\text{–}1.1 : 1$ | Two clean zones: rounded bright inner cone + outer envelope | Neither oxidizes nor adds carbon; standard for **mild steel, stainless steel, cast iron, copper** |
| **Carburizing (Reducing)** | $< 1.0 : 1$ (excess $\text{C}_2\text{H}_2$) | Three zones: inner cone + white **acetylene feather** + outer envelope | Deposits carbon into puddle; used for **high-carbon steel, hardfacing, aluminum, lead** |
| **Oxidizing** | $> 1.15 : 1$ (excess $\text{O}_2$) | Short, pointed inner cone with a harsh hissing sound | Highest peak temp ($\sim 3400^\circ\text{C}$), **decarburizes/embrittles steel**; preferred for **brass and bronze** (forms protective $\text{ZnO}$ film to stop zinc vaporization) |

![[d4b-6-oxyacetylene-flames.png|560]]
*Fig. 2. Neutral, carburizing (excess acetylene feather), and oxidizing oxy-acetylene flames with reaction zones and industrial uses. Adapted from Groover, Ch. 30, and Kalpakjian & Schmid, Ch. 30.*

**Oxy-Fuel Cutting (OFC)** uses a ring of preheat flames to heat carbon steel locally to its ignition temperature in oxygen ($\sim 870^\circ\text{C}$, bright red heat), then opens a central **high-pressure pure $\text{O}_2$ cutting jet**. The oxygen jet rapidly oxidizes solid iron to liquid iron oxide ($\text{Fe}_3\text{O}_4$, melting point below that of pure steel) and blows the molten slag out the bottom kerf *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*. Because **stainless steel** forms refractory chromium oxide ($\text{Cr}_2\text{O}_3$, $T_m > 2200^\circ\text{C}$) and **aluminum** forms $\text{Al}_2\text{O}_3$ ($T_m \approx 2050^\circ\text{C}$) and conducts heat rapidly away, standard OFC cannot cut stainless steel or aluminum cleanly without iron-powder injection or plasma-arc cutting.

> [!tip] Quick fact
> - **Acetylene cylinder safety:** acetylene is unstable above **$15\text{ psig}$ ($103\text{ kPa}$ gauge)** as a free gas, so it is stored dissolved in **acetone** inside a porous filler cylinder.
> - **Lengthwise cut:** on a rectangular plate $W \times L$, cutting **lengthwise** means cutting along the **longer** dimension $L$.
> - **Unit conversion:** $1\text{ ft} = 12\text{ in} = 30.48\text{ cm} = 304.8\text{ mm}$; $1\text{ m}^3 = 35.3147\text{ ft}^3$ ($1\text{ ft}^3 = 0.028317\text{ m}^3$).

> [!example] Worked Example 1. Oxy-acetylene cutting time (automatic and manual lengthwise cuts)
> **(a)** Calculate the average time in seconds to cut lengthwise a $5\text{ ft} \times 10\text{ ft} \times 4\text{ in}$ thick steel plate by automatic oxy-acetylene machine if the torch cuts $25.4\text{ cm}$ of length every minute.
> **(b)** Compute the manual cutting time in minutes for a steel plate $4\text{ ft} \times 8\text{ ft} \times 2.5\text{ cm}$ thick cut lengthwise at a hand cutting speed of $3.8\text{ to }4.0\text{ mm/s}$.
>
> **Basis.** "Lengthwise" selects the longer plate dimension; constant travel speed $t = L / v$; $1\text{ ft} = 30.48\text{ cm} = 304.8\text{ mm}$.
>
> **Part (a): Automatic machine cut**
> Lengthwise cut distance:
> $$L_a = (10\text{ ft})\left(\frac{30.48\text{ cm}}{1\text{ ft}}\right) = 304.80\text{ cm}$$
> Cutting time:
> $$t_a = \frac{L_a}{v_a} = \frac{304.80\text{ cm}}{25.4\text{ cm/min}} = 12.00\text{ min} = (12.00\text{ min})\left(\frac{60\text{ s}}{1\text{ min}}\right) = 720.0\text{ s}$$
>
> **Part (b): Manual hand cut (using mean speed)**
> Lengthwise cut distance:
> $$L_b = (8\text{ ft})\left(\frac{304.8\text{ mm}}{1\text{ ft}}\right) = 2,438.40\text{ mm}$$
> Mean hand cutting speed:
> $$v_{\text{avg}} = \frac{3.8 + 4.0}{2} = 3.90\text{ mm/s}$$
> Cutting time:
> $$t_b = \frac{L_b}{v_{\text{avg}}} = \frac{2,438.40\text{ mm}}{3.90\text{ mm/s}} = 625.23\text{ s} = \frac{625.23\text{ s}}{60\text{ s/min}} = 10.42\text{ min}$$
>
> > [!success] Answer
> > **(a)** $720\text{ s}$ ($12.0\text{ min}$); **(b)** $10.42\text{ min}$.

> [!example] Worked Example 2. Oxy-acetylene gas consumption in cubic feet and cubic meters
> **(a)** An oxy-acetylene weld joins a $5\text{ ft}$ long seam in a $\frac{3}{8}\text{ in}$ plate at a consumption rate of $9\text{ ft}^3/\text{ft}$ of weld for oxygen and $7\text{ ft}^3/\text{ft}$ for acetylene. Find the total combined gas consumption in $\text{ft}^3$.
> **(b)** If a $42\text{ in}$ long seam in a $0.375\text{ in}$ plate consumes $9\text{ ft}^3/\text{ft}$ of $\text{O}_2$ and $7\text{ ft}^3/\text{ft}$ of $\text{C}_2\text{H}_2$, determine the total gas volume in $\text{m}^3$.
>
> **Basis.** Total gas volume $V_{\text{tot}} = L_{\text{ft}} \cdot (\dot{v}_{\text{O}_2} + \dot{v}_{\text{C}_2\text{H}_2})$; $1\text{ ft}^3 = (0.3048\text{ m})^3 = 0.0283168\text{ m}^3$.
>
> **Part (a): $5\text{ ft}$ seam**
> $$V_{\text{O}_2} = (5\text{ ft})(9\text{ ft}^3/\text{ft}) = 45.0\text{ ft}^3$$
> $$V_{\text{C}_2\text{H}_2} = (5\text{ ft})(7\text{ ft}^3/\text{ft}) = 35.0\text{ ft}^3$$
> $$V_{\text{tot}} = 45.0\text{ ft}^3 + 35.0\text{ ft}^3 = 80.0\text{ ft}^3$$
>
> **Part (b): $42\text{ in}$ seam converted to $\text{m}^3$**
> Convert seam length to feet:
> $$L = \frac{42\text{ in}}{12\text{ in/ft}} = 3.50\text{ ft}$$
> Compute total volume in $\text{ft}^3$:
> $$V_{\text{tot}} = (3.50\text{ ft})(9 + 7\text{ ft}^3/\text{ft}) = 56.0\text{ ft}^3$$
> Convert $\text{ft}^3$ to $\text{m}^3$:
> $$V_{\text{tot}} = (56.0\text{ ft}^3)\left(0.0283168\frac{\text{m}^3}{\text{ft}^3}\right) = 1.5857\text{ m}^3 \approx 1.59\text{ m}^3$$
>
> > [!success] Answer
> > **(a)** $80\text{ ft}^3$; **(b)** $1.59\text{ m}^3$ (often rounded to $1.6\text{ m}^3$).

> [!example] Worked Example 3. Electric arc welding travel time
> **(a)** With an electric arc welding rate of $18\text{ in/min}$, how long will it take to weld a $2.5\text{ ft}$ long seam on a $\frac{1}{2}\text{ in}$ thick plate?
> **(b)** How long will it take at the same $18\text{ in/min}$ travel rate to weld a $3.0\text{ ft}$ long tank seam?
>
> **Basis.** Single-pass linear travel time $t = L / v$; $1\text{ ft} = 12\text{ in}$; plate thickness does not enter once travel speed $v$ is fixed.
>
> **Part (a): $2.5\text{ ft}$ seam**
> $$L_a = (2.5\text{ ft})(12\text{ in/ft}) = 30.0\text{ in}$$
> $$t_a = \frac{30.0\text{ in}}{18\text{ in/min}} = 1.667\text{ min}$$
>
> **Part (b): $3.0\text{ ft}$ seam**
> $$L_b = (3.0\text{ ft})(12\text{ in/ft}) = 36.0\text{ in}$$
> $$t_b = \frac{36.0\text{ in}}{18\text{ in/min}} = 2.00\text{ min}$$
>
> > [!success] Answer
> > **(a)** $1.67\text{ min}$ ($100\text{ s}$); **(b)** $2.0\text{ min}$.

---

## 2. High-energy beam and resistance welding

### 2.1 Electron Beam Welding (EBW) and Laser Beam Welding (LBW)

Conventional arc welding spreads energy over a relatively wide area ($10^2\text{–}10^3\text{ W/mm}^2$), which creates a wide fusion zone and large Heat-Affected Zone (HAZ). Focusing power densities above $10^4\text{–}10^6\text{ W/mm}^2$ vaporizes a narrow capillary cavity through the metal called a **keyhole**, producing deep, narrow, autogenous welds with depth-to-width ratios up to $20:1$ and minimal distortion (Fig. 3b) *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*.

**Electron Beam Welding (EBW)** accelerates high-velocity electrons across $25\text{–}200\text{ kV}$ and focuses them electromagnetically onto the joint. Because air molecules scatter electrons, EBW operates inside a **vacuum chamber** ($10^{-3}\text{ to }10^{-5}\text{ torr}$ for high-vacuum EBW), which also eliminates atmospheric contamination for reactive metals such as **titanium, zirconium, and refractory alloys** *(Groover, Ch. 30)*. High-velocity electron deceleration emits **X-rays**, requiring lead shielding around the chamber, and tight joint fit-up is mandatory.

**Laser Beam Welding (LBW)** focuses a coherent monochromatic beam from a $\text{CO}_2$ ($10.6\ \mu\text{m}$ wavelength), **Nd:YAG** ($1.06\ \mu\text{m}$), or **solid-state fiber/disk laser** ($1.07\ \mu\text{m}$) through lenses or mirrors. LBW requires **no vacuum chamber**, generates **no X-rays**, and fiber/Nd:YAG wavelengths transmit cleanly through **optical fibers** to robotic arms *(Kalpakjian & Schmid, Ch. 30)*. Its principal physical limitation is **high surface reflectivity** on bright **aluminum and copper**, especially at the longer $\text{CO}_2$ laser wavelength ($10.6\ \mu\text{m}$), where initial beam reflection wastes energy until a keyhole forms.

| Feature | Electron Beam Welding (EBW) | Laser Beam Welding (LBW) |
|---|---|---|
| **Heat source** | Accelerated electron stream ($25\text{–}200\text{ kV}$) | Focused coherent photon beam ($\text{CO}_2$, Nd:YAG, fiber) |
| **Atmosphere** | **Vacuum required** (high/medium vacuum) | **Air + local inert shield gas** (no vacuum) |
| **Beam delivery** | Magnetic lenses inside vacuum chamber | Mirrors or **fiber-optic cable** (Nd:YAG / fiber) |
| **Reflectivity issue** | None (electrons couple into any metal) | High reflection on polished **Al, Cu, Au** (worst for $\text{CO}_2$) |
| **Safety hazard** | **X-ray radiation** (needs lead-lined chamber) | **Eye/skin optical hazard** (Class 4 enclosure) |
| **Max single-pass depth** | Up to $50\text{–}150\text{ mm}$ in steel | Typically $1\text{–}25\text{ mm}$ |

> [!tip] Quick fact
> - **Keyhole welding** occurs in **EBW, LBW, and PAW**; it gives high depth-to-width aspect ratios and minimal thermal distortion.
> - **EBW** requires a **vacuum** and emits **X-rays**; **LBW** works in **open air** (with inert gas shielding) and suffers from **optical reflectivity** on aluminum and copper.

![[d4b-6-resistance-ebw-lbw.png|560]]
*Fig. 3. (a) Resistance spot welding electrode stack-up and electrical resistance profile peaking at the faying interface $R_f$; (b) weld cross-section comparison between conventional arc welding and high-energy keyhole (EBW/LBW) welding. Adapted from Groover, Ch. 30, and Kalpakjian & Schmid, Ch. 30.*

### 2.2 Resistance welding physics ($H = I^2 R t$)

**Resistance Welding (RW)** achieves coalescence by combining **electric current** and **mechanical clamping force** without shielding gases or filler metals. Heat is generated by **Joule heating** *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 30)*:

$$H = I^2 R t$$

where $H$ is total electrical heat generated ($\text{J}$), $I$ is RMS welding current ($\text{A}$, typically $5,000\text{–}50,000\text{ A}$ at low voltage $1\text{–}10\text{ V}$), $R$ is total circuit resistance between electrodes ($\Omega$, typically $50\text{–}300\ \mu\Omega$), and $t$ is weld current duration ($\text{s}$, typically $0.05\text{–}0.5\text{ s}$).

Total resistance $R$ consists of three resistances in series (Fig. 3a):
1. Bulk resistance of the copper-alloy electrodes and workpieces ($R_b$).
2. Contact resistance between the water-cooled electrodes and outer sheet surfaces ($R_c$).
3. **Contact resistance at the faying interface between the two sheets ($R_f$).**

Because microscopic surface asperities restrict current flow at the mating sheet interface, **$R_f$ is the largest resistance in the circuit**, so maximum heat develops right at the faying surface and forms an internal **weld nugget** while water-cooled copper electrodes keep the outer sheet faces cool. Clamping force $F$ must be tuned carefully: too little force yields high $R_f$ and violent molten metal **expulsion (spatter)**; too much force crushes asperities, drops $R_f$, and prevents nugget formation. A complete resistance spot cycle runs in four timed steps: **squeeze time** (apply $F$), **weld time** (pass $I$), **hold time** (keep $F$ while nugget solidifies under pressure), and **off time** (release electrodes) *(Groover, Ch. 30)*.

> [!tip] Quick fact
> - **Copper and silver sheets** are very difficult to resistance-weld because their electrical and thermal conductivities are nearly equal to the copper electrodes and leave little interface resistance $R_f$.
> - **Hold time** keeps clamping force on after current stops so the nugget solidifies without shrinkage porosity or expulsion cracks.

### 2.3 Resistance welding variants

- **Resistance Spot Welding (RSW):** cylindrical or truncated-cone copper electrodes pinch overlapping sheets to form discrete circular nuggets; standard in **automotive sheet-metal body assembly** ($2,000\text{–}5,000$ spots per car).
- **Resistance Seam Welding (RSEW):** rotating copper wheel electrodes replace stick electrodes. Pulsed current produces overlapping nuggets for **leak-tight seams** in fuel tanks, steel drums, and radiators, or spaced spots (roll spot welding) for structural stiffening *(Groover, Ch. 30)*.
- **Resistance Projection Welding (RPW):** small dimples or projections stamped into one part (or weld nuts/studs) concentrate both current and electrode force at exact spots, allowing **multiple welds in one press stroke** and joining thick-to-thin parts without electrode indentation *(Kalpakjian & Schmid, Ch. 30)*.
- **Flash Welding (FW) vs. Upset Welding (UW):** both join rods, tubes, or bars **butt-to-butt**. In **upset welding**, the ends are pressed tightly together first and heated strictly by interface resistance until upset. In **flash welding**, ends are brought lightly into contact so localized **flashing (arcing)** heats and cleans the faces before a rapid high-force **upset stroke** expels molten oxides and impurities outward as flash *(Groover, Ch. 30)*.

### 2.4 Arc heat input and spot-weld thermal efficiency

In fusion arc welding, gross electrical power is $P_{\text{gross}} = V I$, but radiation, convection, and spatter losses reduce the net power entering the plate by the **arc thermal efficiency** $\eta$ (typically $0.60\text{–}0.75$ for GTAW, $0.75\text{–}0.85$ for SMAW/GMAW, and $0.90\text{–}0.99$ for SAW). Dividing net power by torch travel speed $v$ gives **net heat input per unit weld length** $H_{\text{net}}$ *(Groover, Ch. 29)*:

$$H_{\text{net}} = \frac{\eta \, V \, I}{v}$$

Only a fraction of that net heat actually melts the weld bead; the rest conducts outward to create the Heat-Affected Zone. That fraction is the **melting efficiency** $\eta_m$ (typically $0.30\text{–}0.65$), which connects heat input to the weld cross-sectional area $A_w$ and the unit melting energy of the metal $u_m$ ($\sim 10\text{ J/mm}^3$ for mild steel, $\sim 2.9\text{ J/mm}^3$ for aluminum):

$$H_m = \eta_m \eta V I = u_m A_w v \qquad \implies \qquad A_w = \frac{\eta_m H_{\text{net}}}{u_m}$$

> [!note] Convention flag: Gross vs. net arc heat input
> Structural welding codes (such as AWS D1.1) often define nominal **heat input** without $\eta$ as $H_{\text{nom}} = V I / v$ ($\text{kJ/mm}$) for comparing weld procedures within one process, whereas thermal metallurgy textbooks (Groover Ch. 29) multiply by $\eta$ to get **net heat transferred** $H_{\text{net}} = \eta V I / v$ before predicting weld area $A_w$ or cooling rate. State which definition is used in every calculation *(Groover, Ch. 29; AWS Welding Handbook)*.

> [!example] Worked Example 4. Arc heat input and weld cross-sectional area (Groover Ch. 29 method)
> A GMAW operation on carbon steel runs at $V = 24\text{ V}$ and $I = 220\text{ A}$ at a travel speed of $v = 8.0\text{ mm/s}$. Take arc thermal efficiency $\eta = 0.85$, melting efficiency $\eta_m = 0.65$, and unit melting energy of carbon steel $u_m = 10.0\text{ J/mm}^3$. Determine:
> **(a)** gross arc power and nominal heat input per mm,
> **(b)** net heat input per mm transferred to the plate, and
> **(c)** expected weld-metal cross-sectional area $A_w$.
>
> **Basis.** Steady-state heat balance $H_{\text{net}} = \eta V I / v$ and $A_w = (\eta_m H_{\text{net}}) / u_m$; $1\text{ W} = 1\text{ J/s}$ *(Groover, Ch. 29)*.
>
> **Step 1. Gross arc power and nominal heat input.**
> $$P_{\text{gross}} = V I = (24\text{ V})(220\text{ A}) = 5,280\text{ W} = 5,280\text{ J/s}$$
> $$H_{\text{nom}} = \frac{P_{\text{gross}}}{v} = \frac{5,280\text{ J/s}}{8.0\text{ mm/s}} = 660.0\text{ J/mm} = 0.660\text{ kJ/mm}$$
>
> **Step 2. Net heat input transferred to the workpiece.**
> $$P_{\text{net}} = \eta P_{\text{gross}} = (0.85)(5,280\text{ J/s}) = 4,488.0\text{ J/s}$$
> $$H_{\text{net}} = \frac{P_{\text{net}}}{v} = \frac{4,488.0\text{ J/s}}{8.0\text{ mm/s}} = 561.0\text{ J/mm} = 0.561\text{ kJ/mm}$$
>
> **Step 3. Weld cross-sectional area.**
> $$P_{\text{melt}} = \eta_m P_{\text{net}} = (0.65)(4,488.0\text{ J/s}) = 2,917.2\text{ J/s}$$
> $$A_w = \frac{P_{\text{melt}}}{u_m \, v} = \frac{2,917.2\text{ J/s}}{(10.0\text{ J/mm}^3)(8.0\text{ mm/s})} = 36.47\text{ mm}^2$$
>
> > [!success] Answer
> > **(a)** $P_{\text{gross}} = 5.28\text{ kW}$, $H_{\text{nom}} = 0.660\text{ kJ/mm}$; **(b)** $H_{\text{net}} = 0.561\text{ kJ/mm}$; **(c)** $A_w = 36.5\text{ mm}^2$.

> [!example] Worked Example 5. Resistance spot welding heat generation and nugget melting share (Groover Ch. 30 method)
> A resistance spot weld joins two $1.5\text{ mm}$ low-carbon steel sheets using $I = 10,500\text{ A}$ for $t = 0.20\text{ s}$ across a total inter-electrode resistance $R = 120\ \mu\Omega$. The resulting weld nugget is approximated as a cylinder of diameter $d = 6.0\text{ mm}$ and height $h = 2.4\text{ mm}$. Taking $u_m = 10.0\text{ J/mm}^3$ for steel, find:
> **(a)** total Joule heat generated,
> **(b)** heat required to melt the nugget, and
> **(c)** percentage of generated heat lost by conduction into the surrounding sheets and water-cooled electrodes.
>
> **Basis.** $H = I^2 R t$, cylindrical nugget volume $V_n = \frac{\pi}{4} d^2 h$, and $H_{\text{melt}} = u_m V_n$ *(Groover, Ch. 30)*.
>
> **Step 1. Total Joule heat generated.**
> $$H = I^2 R t = (10,500\text{ A})^2 (120 \times 10^{-6}\ \Omega)(0.20\text{ s}) = 2,646.0\text{ J} = 2.646\text{ kJ}$$
>
> **Step 2. Volume of nugget and melting energy.**
> $$V_n = \frac{\pi}{4} d^2 h = \frac{\pi}{4} (6.0\text{ mm})^2 (2.4\text{ mm}) = 67.858\text{ mm}^3$$
> $$H_{\text{melt}} = u_m V_n = (10.0\text{ J/mm}^3)(67.858\text{ mm}^3) = 678.58\text{ J}$$
>
> **Step 3. Conductive heat loss fraction.**
> $$H_{\text{lost}} = H - H_{\text{melt}} = 2,646.0\text{ J} - 678.58\text{ J} = 1,967.42\text{ J}$$
> $$\text{Loss fraction} = \frac{1,967.42\text{ J}}{2,646.0\text{ J}} \times 100\% = 74.35\%$$
> *(Only $25.65\%$ of the electrical heat actually melts the nugget; nearly three-quarters conducts into the copper electrodes and adjacent metal.)*
>
> > [!success] Answer
> > **(a)** $2,646\text{ J}$ ($2.65\text{ kJ}$); **(b)** $678.6\text{ J}$; **(c)** $1,967\text{ J}$ lost ($74.35\%$).

---

## 3. Solid-state welding and capillary joining

### 3.1 Solid-state welding processes and joining dissimilar metals

When metals are melted together, differences in melting temperature, thermal expansion, and solubility often create brittle intermetallic compounds, solidification cracking, or gas porosity. **Solid-state welding** avoids the liquid state and presses clean metal lattices within atomic bonding distance ($<1\text{ nm}$) at temperatures below $T_m$ *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 31)*:

- **Cold Welding (CW):** joins ductile FCC metals (especially **aluminum and copper**) at room temperature solely by **severe plastic deformation** ($50\%\text{–}90\%$ local thickness reduction) after wire-brushing away surface oxides. As fresh unoxidized metal extrudes along the interface, metallic bonds lock the pieces together *(Groover, Ch. 30)*.
- **Roll Welding (ROW):** passes stacked metal strips through a rolling mill (cold or hot) to manufacture clad metals such as **copper-clad stainless cookware**, **bimetallic thermostat strips**, and **clad coinage** *(Kalpakjian & Schmid, Ch. 31)*.
- **Friction Welding (RFW, Direct-Drive and Inertia):** rotates one round part against a stationary mating part under axial pressure until friction plasticizes the interface, then stops rotation abruptly and applies a high **forging upset force** that squeezes oxides and impurities out as a peripheral flash collar *(Groover, Ch. 30)*.
- **Friction Stir Welding (FSW):** plunges a non-consumable rotating **cylindrical shoulder and profiled pin** into the seam between clamped plates (Fig. 4a) and traverses along the joint. Frictional heat from the shoulder softens the metal without melting ($T \approx 0.7\text{–}0.8\,T_m$), while the rotating pin stirs plasticized metal from the **advancing side** to the **retreating side**. FSW welds **2xxx and 7xxx aerospace aluminum alloys** that suffer severe hot cracking under fusion welding *(Kalpakjian & Schmid, Ch. 31)*.
- **Ultrasonic Welding (USW):** couples a **15 to 60 kHz** lateral vibratory shear horn to overlapping thin sheets or wires under light normal clamping force. Oscillatory shear disrupts oxide films and welds foils, battery tabs, and microelectronic wire leads with minimal heating *(Groover, Ch. 30)*.
- **Diffusion Bonding (DFW):** holds flat, super-clean mating faces under moderate pressure at **$0.5\text{–}0.8\,T_m$ (absolute)** in vacuum or inert gas for minutes to hours until **solid-state atomic diffusion** erases the boundary *(Kalpakjian & Schmid, Ch. 31)*.
- **Explosion Welding (EXW):** detonates an explosive sheet above an angled cladding plate so a high-velocity oblique collision sweeps a surface plasma jet ahead of the bond line, stripping oxides and locking the plates in a **characteristic wavy mechanical interlock** (Fig. 4b). Used to clad thick carbon steel plates with **titanium, tantalum, or stainless steel** *(Groover, Ch. 30)*.

> [!note] Convention flag: Joining dissimilar metals (Cold welding vs. Friction welding)
> Standard Philippine board-review textbooks and past MCQs ask *"The process of welding two dissimilar metals is known as..."* and key **Cold welding (CW)**, because textbook examples cover joining aluminum to copper electrical conductors without forming brittle fusion intermetallics. In modern manufacturing practice, **Friction welding (RFW)**, **Explosion welding (EXW)**, and **Ultrasonic welding (USW)** also join dissimilar metals routinely (such as aluminum-to-copper bimetallic lugs or stainless-to-carbon steel valve stems). For board MCQs citing the textbook definition without melting or heat, select **Cold welding** *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 31)*.

> [!tip] Quick fact
> - **Cold welding:** room temperature, high plastic deformation, ductile metals (Al, Cu); key board answer for joining dissimilar metals without heat.
> - **Friction stir welding (FSW):** non-consumable rotating shoulder + pin, no melting; solves hot cracking in **2xxx/7xxx aluminum**.
> - **Explosion welding (EXW):** oblique detonation produces a **wavy interface**; used for large dissimilar plate cladding.

![[d4b-6-solid-state-brazing.png|560]]
*Fig. 4. (a) Friction Stir Welding (FSW) rotating tool and stir zone; (b) Explosion Welding (EXW) oblique collision producing a wavy bond interface; (c) AWS $450^\circ\text{C}$ ($840^\circ\text{F}$) brazing-versus-soldering threshold and capillary joint clearance. Adapted from Groover, Ch. 30–31, and Kalpakjian & Schmid, Ch. 31–32.*

### 3.2 Brazing versus soldering ($450^\circ\text{C}$ / $840^\circ\text{F}$ threshold)

Both **brazing** and **soldering** join metals by melting a filler alloy whose liquidus temperature lies below the solidus temperature of the base metals, then pulling the molten filler through a narrow joint clearance ($0.025\text{–}0.20\text{ mm}$) by **capillary action** (Fig. 4c) *(Groover, Ch. 31; AWS Welding Handbook)*:

> [!info] Brazing versus soldering
> According to the American Welding Society (AWS), **brazing** (historically *hard soldering*) uses filler metals with a liquidus temperature **above $450^\circ\text{C}$ ($840^\circ\text{F}$)**, whereas **soldering** (*soft soldering*) uses filler metals with a liquidus temperature **at or below $450^\circ\text{C}$ ($840^\circ\text{F}$)**. In both processes, the **base metals never melt**. *(Groover, Ch. 31; AWS Welding Handbook)*

Because brazing operates above $450^\circ\text{C}$ with copper, brass ($\text{Cu-Zn}$), silver ($\text{Ag}$), nickel, or $\text{Al-Si}$ fillers, brazed joints carry far higher shear strength and service temperatures than soldered joints. **Braze welding** uses a similar higher-temperature filler ($\text{Cu-Zn}$) deposited directly into a beveled V-groove by an oxy-acetylene torch without relying on capillary attraction *(Groover, Ch. 31)*.

> [!tip] Quick fact
> - **Boundary temperature:** **$450^\circ\text{C}$ ($840^\circ\text{F}$)** separates **soldering** ($\le 450^\circ\text{C}$) from **brazing** ($> 450^\circ\text{C}$).
> - **Joint clearance:** capillary attraction peaks at roughly **$0.025\text{ to }0.20\text{ mm}$ ($0.001\text{–}0.008\text{ in}$)**; excessive clearance starves capillary pull and lowers joint shear strength.
> - **Base metal melting:** **none** in either brazing or soldering.

### 3.3 Soldering methods and flux chemistry

Common soldering alloys include traditional **tin-lead ($\text{Sn-Pb}$)** solders (notably the **63Sn–37Pb eutectic** melting sharply at $183^\circ\text{C}$, and $50\text{Sn-}50\text{Pb}$ or $40\text{Sn-}60\text{Pb}$ with wide pasty freezing ranges) and RoHS-compliant **lead-free $\text{Sn-Ag-Cu}$ (SAC)** solders ($\sim 217\text{–}221^\circ\text{C}$) *(Kalpakjian & Schmid, Ch. 32)*. Two specialized shop soldering operations appear regularly in Philippine MDSP exams:

> [!info] Sweating and wiping
> - **Sweating:** coating (**tinning**) two mating metal surfaces with a thin layer of solder, applying flux between them, clamping the parts tightly together, and heating until the pre-applied solder melts and unites the joint. *(Groover, Ch. 31; shop practice)*
> - **Wiping:** joining **lead pipes** (or lead cable sheaths) using a high-lead pasty wiping solder (typically $\sim 30\text{Sn-}70\text{Pb}$) poured onto the heated joint and molded smoothly around the pipe circumference with a moleskin or greased cloth pad before solidification. *(Shop practice)*

Successful soldering and brazing depend on two surface rules:
1. **Surface cleanliness:** oil, grease, paint, and thick scale prevent molten solder from **wetting** the base metal. Mechanical abrasion or solvent degreasing before fluxing is mandatory; overlooked surface contamination is the leading cause of cold or dry solder joints.
2. **Flux action:** **fluxes** dissolve thin surface oxides, prevent re-oxidation during heating, and lower surface tension so the molten filler wets and spreads into the joint *(Groover, Ch. 31)*.

Flux selection carries a critical corrosion rule:
- **Non-corrosive (rosin) fluxes:** pine-resin based; used for **electrical and electronic soldering** where residual flux cannot always be washed off and would otherwise corrode fine copper traces.
- **Corrosive (acid / inorganic) fluxes:** **zinc chloride ($\text{ZnCl}_2$)**, ammonium chloride ($\text{NH}_4\text{Cl}$), and **muriatic acid (hydrochloric acid, $\text{HCl}$)** used on galvanized iron, brass, and heavy plumbing copper. **If muriatic acid is used as a flux, the soldered area must be washed and neutralized thoroughly immediately afterward** so remaining acid does not continue eating and corroding the base metal *(Kalpakjian & Schmid, Ch. 32; shop practice)*.
- **Brazing fluxes:** **borax**, boric acid, and fluorides matched to the higher brazing temperature range ($550\text{–}1100^\circ\text{C}$).

> [!tip] Quick fact
> - **Sweating:** tinning two surfaces, fluxing, clamping, and reheating to fuse the pre-tinned solder.
> - **Wiping:** joining **lead pipes** by shaping pasty solder with a cloth pad.
> - **Muriatic acid flux trap:** always clean thoroughly after soldering so **remaining acid does not eat the metal**.

---

## 4. Welding metallurgy and non-destructive testing

### 4.1 Thermal zones in a fusion weld (FZ and HAZ)

A fusion weld creates a steep thermal gradient from the liquid pool center outward into cold base metal (Fig. 5a), dividing the cross-section into three distinct microstructural zones *(Groover, Ch. 29; Kalpakjian & Schmid, Ch. 30)*:

1. **Fusion Zone (FZ):** the region that melted completely ($T > T_m$); it consists of filler metal diluted with melted base metal. On cooling, grains grow epitaxially inward from the fusion boundary as **columnar dendrites**, which can concentrate sulfur/phosphorus impurities along the weld centerline.
2. **Partially Melted Zone (PMZ):** a thin boundary band heated between solidus and liquidus temperatures where low-melting grain-boundary films can liquefy and tear under shrinkage stress.
3. **Heat-Affected Zone (HAZ):** unmelted base metal heated high enough ($T > A_1 = 727^\circ\text{C}$ in carbon steels, or above recrystallization/aging temperatures in cold-worked or precipitation-hardened alloys) to alter microstructure and mechanical properties:
   - *Coarse-grained HAZ (CGHAZ, near $1100\text{–}1500^\circ\text{C}$):* severe austenite grain growth reduces toughness and increases hardenability, making this the **most crack-sensitive region** in structural steels.
   - *Fine-grained HAZ (FGHAZ, just above $A_3$):* normalized fine grains with good toughness.
   - *Intercritical ($A_1\text{–}A_3$) and subcritical ($< A_1$) zones:* partial austenitizing or tempering/overaging that softens cold-worked or quenched-and-tempered alloys.

> [!tip] Quick fact
> - **Narrowest HAZ:** high-energy processes (**EBW, LBW**) and low-heat-input passes produce the narrowest HAZ; slow **OAW** produces the widest HAZ.
> - **Hardening in steel HAZ:** rapid heat extraction into cold thick plate acts like a quench, converting austenite in the CGHAZ into **brittle untempered martensite** if carbon equivalent is high.

![[d4b-6-haz-metallurgy-ce.png|560]]
*Fig. 5. (a) Peak temperature profile across the Fusion Zone (FZ), Heat-Affected Zone (HAZ), and Base Metal for carbon steel; (b) weldability and preheat zones as a function of IIW Carbon Equivalent $CE$, plotting Worked Example 6 steels. Adapted from Kalpakjian & Schmid, Ch. 30, and AWS Welding Handbook.*

### 4.2 Carbon equivalent ($CE$) and weldability of steels

Steel weldability is governed primarily by its **hardenability** (how readily the HAZ transforms into hard, brittle martensite under weld cooling rates). Because alloying elements besides carbon raise hardenability, the International Institute of Welding (IIW) expresses total hardening tendency as a single **Carbon Equivalent ($CE$)** in weight percent *(Kalpakjian & Schmid, Ch. 30; AWS Welding Handbook)*:

$$CE = \%\text{C} + \frac{\%\text{Mn}}{6} + \frac{\%\text{Cr} + \%\text{Mo} + \%\text{V}}{5} + \frac{\%\text{Ni} + \%\text{Cu}}{15}$$

General fabrication thresholds for ferritic steels (Fig. 5b):
- **$CE \le 0.40\%$:** **good weldability**; low martensite risk, typically welded without preheat on thin-to-moderate sections.
- **$0.40\% < CE \le 0.60\%$:** **moderate weldability**; requires **preheating** ($100\text{–}250^\circ\text{C}$ depending on thickness) and **low-hydrogen electrodes** (E7018, GTAW, or dry GMAW) to slow cooling and avoid hydrogen cracking.
- **$CE > 0.60\%$:** **poor weldability**; high risk of brittle HAZ martensite and cold cracking; demands **high preheat** ($200\text{–}350^\circ\text{C}$), strict **interpass temperature control**, low-hydrogen consumables, and **Post-Weld Heat Treatment (PWHT)** immediately after welding *(AWS Welding Handbook)*.

> [!example] Worked Example 6. Carbon equivalent ($CE$) and preheat assessment
> Compare the weldability of two structural/machinery steels using the IIW Carbon Equivalent formula:
> - **Steel A (ASTM A36 structural steel):** $0.22\%\text{ C}$, $0.90\%\text{ Mn}$, $0.05\%\text{ Cr}$, $0.02\%\text{ Mo}$, $0.00\%\text{ V}$, $0.05\%\text{ Ni}$, $0.04\%\text{ Cu}$.
> - **Steel B (AISI 4140 alloy shaft steel):** $0.40\%\text{ C}$, $0.85\%\text{ Mn}$, $0.95\%\text{ Cr}$, $0.20\%\text{ Mo}$, $0.00\%\text{ V}$, $0.10\%\text{ Ni}$, $0.05\%\text{ Cu}$.
>
> **Basis.** IIW Carbon Equivalent $CE = \text{C} + \frac{\text{Mn}}{6} + \frac{\text{Cr}+\text{Mo}+\text{V}}{5} + \frac{\text{Ni}+\text{Cu}}{15}$ *(AWS Welding Handbook)*.
>
> **Step 1. Compute $CE$ for Steel A (ASTM A36).**
> $$CE_A = 0.22 + \frac{0.90}{6} + \frac{0.05 + 0.02 + 0.00}{5} + \frac{0.05 + 0.04}{15}$$
> $$CE_A = 0.2200 + 0.1500 + 0.0140 + 0.0060 = 0.390\%$$
> Since $0.390\% \le 0.40\%$, Steel A has **good weldability** and needs no preheat on moderate thicknesses.
>
> **Step 2. Compute $CE$ for Steel B (AISI 4140).**
> $$CE_B = 0.40 + \frac{0.85}{6} + \frac{0.95 + 0.20 + 0.00}{5} + \frac{0.10 + 0.05}{15}$$
> $$CE_B = 0.4000 + 0.1417 + 0.2300 + 0.0100 = 0.782\%$$
> Since $0.782\% > 0.60\%$, Steel B has **poor weldability** and requires **high preheat ($250\text{–}350^\circ\text{C}$)**, low-hydrogen electrodes (such as E7018/E8018 or GTAW), and **PWHT** to prevent HAZ cold cracking.
>
> > [!success] Answer
> > **Steel A (ASTM A36):** $CE = 0.390\%$ (good weldability). **Steel B (AISI 4140):** $CE = 0.782\%$ (poor weldability; requires high preheat + low-hydrogen practice + PWHT).

### 4.3 Residual stresses and weld defects

Because the hot weld bead contracts during solidification and cooling while constrained by surrounding cold base metal, the solidified weld metal develops **high longitudinal tensile residual stresses** (often approaching the base metal yield strength $\sigma_y$), balanced by compressive residual stresses farther out in the plate *(Groover, Ch. 29; Kalpakjian & Schmid, Ch. 30)*. Unconstrained plates suffer **transverse shrinkage**, **longitudinal bowing**, and **angular distortion** (especially on single-sided V-groove or fillet welds). Shop controls include tack welding, rigid jigs, **backstep welding**, **balanced double-sided (X-groove) welds**, pre-cambering, **preheating**, and **stress-relief annealing (PWHT)** below $A_1$ ($\sim 595\text{–}650^\circ\text{C}$ for carbon steels).

Every board question on weld quality asks you to match a **defect** to its **root cause** (Fig. 6a) *(Groover, Ch. 29; AWS Welding Handbook)*:

| Weld Defect | Location & Appearance | Primary Cause | Remedy |
|---|---|---|---|
| **Porosity** | Spherical gas pockets inside FZ | Trapped $\text{H}_2, \text{N}_2, \text{CO}$ from damp flux, oil, rust, or lost gas shield | Dry low-H rods in oven, clean base metal, check gas flow |
| **Slag inclusion** | Non-metallic solids trapped in FZ | Incomplete slag chipping between multi-pass SMAW/SAW/FCAW beads | Chip and wire-brush every pass; avoid steep narrow grooves |
| **Incomplete fusion (LOF)** | Unbonded interface along groove wall or between beads | Insufficient heat input ($I$ too low, $v$ too fast) or wrong torch angle | Raise current, slow travel speed, direct arc onto groove faces |
| **Incomplete penetration** | Unfused root gap at joint bottom | Root face too thick, root gap too narrow, or excessive travel speed | Increase current, open root gap, reduce root face |
| **Undercut** | Melted-out groove along weld toe | Excessive current, excessive arc length, or too-fast travel speed | Lower current/arc length, pause briefly at bead edges |
| **Hot cracking (solidification)** | Jagged crack down weld centerline | Low-melting $\text{FeS}$ / $\text{P}$ liquid films tearing during solidification | Use low-S/P fillers, higher Mn/S ratio, concave bead reduction |
| **Cold cracking (HIC)** | Delayed crack in **HAZ** or underbead (hours/days after welding) | Simultaneous **hard HAZ martensite + diffusible $\text{H}_2$ + tensile stress** | **Preheat**, bake low-H electrodes, **PWHT** to bake out $\text{H}_2$ |

> [!tip] Quick fact
> - **Cold cracking (Hydrogen-Induced Cracking)** requires three simultaneous ingredients: **susceptible martensitic microstructure + diffusible hydrogen + tensile residual stress**. Removing any one stops it.
> - **Hot cracking** happens **during solidification** in the fusion zone centerline; **cold cracking** happens **below $\sim 200^\circ\text{C}$** (often hours after cooling) mainly in the **HAZ**.

![[d4b-6-weld-defects-ndt.png|560]]
*Fig. 6. (a) Cross-section locations and causes of seven primary weld defects; (b) Non-Destructive Testing (NDT) capability and material restrictions. Adapted from Groover, Ch. 29, and AWS Welding Handbook.*

### 4.4 Destructive testing and Non-Destructive Testing (NDT)

Qualification of welding procedures (WPS/PQR) and welder performance relies on **destructive tests** on coupon plates: **transverse tensile test** (ultimate strength), **guided bend test** (face, root, and side bends checking ductility and lack of fusion), **Charpy V-notch impact test** (notch toughness), and **macro-etch cross-section** (penetration and bead profile) *(AWS Welding Handbook)*.

Production weldments are inspected without damage using six standard **Non-Destructive Testing (NDT)** methods (Fig. 6b) *(Groover, Ch. 29; Kalpakjian & Schmid, Ch. 30; AWS Welding Handbook)*:

| NDT Method | Physical Principle | Defects Detected | Material / Access Restriction |
|---|---|---|---|
| **VT (Visual Testing)** | Direct eye, borescope, weld gauges | Surface cracks, undercut, bead profile, root drop-through | **Surface only**; cheapest, always performed first |
| **PT (Liquid Penetrant)** | Capillary dye drawn into surface openings, revealed by developer | **Surface-breaking** fine cracks and surface porosity | **Non-porous materials only** (works on Al, SS, Ti, ceramics, plastics) |
| **MT (Magnetic Particle)** | Magnetic flux leakage attracts fine iron powder around flaws | **Surface and slightly subsurface** cracks ($\le 3\text{ mm}$ deep) | **Ferromagnetic metals only** (carbon/alloy steel, ferritic SS; **fails on Al, Cu, austenitic SS**) |
| **ET (Eddy Current)** | Induced AC eddy currents perturbed by discontinuities | Surface / near-surface flaws, thickness, conductivity | **Electrically conductive metals only**; shallow skin depth |
| **RT (Radiographic: X/$\gamma$-ray)** | Differential absorption projects 2D shadow onto film/detector | **Internal volumetric** flaws (**porosity, slag inclusions**); less sensitive to tight planar cracks perpendicular to beam | Radiation safety exclusion; needs **two-sided access** |
| **UT (Ultrasonic)** | High-frequency ($1\text{–}10\text{ MHz}$) sound pulses reflect off interfaces | **Internal planar** flaws (**cracks, lack of fusion**) + exact defect depth | Needs liquid **couplant** and skilled operator; coarse cast grains scatter sound |

> [!tip] Quick fact
> - **Austenitic stainless steel (304/316) and aluminum** are **non-magnetic**, so **MT cannot inspect them**; use **PT** for surface cracks.
> - **RT** excels at **volumetric voids** (porosity, slag); **UT** excels at **internal planar cracks** and gives **through-thickness depth**.

---

## 5. Self-checks

> [!question]- 1. Why does Gas Tungsten Arc Welding (GTAW) use DCEN on steel and stainless steel, yet switch to AC on aluminum and magnesium?
> > [!success]- Answer
> > On steel, **DCEN** concentrates roughly two-thirds of the arc heat into the workpiece rather than the non-consumable tungsten tip, which gives deeper penetration without melting the tungsten. On **aluminum and magnesium**, a tenacious refractory oxide ($\text{Al}_2\text{O}_3$, $T_m \approx 2050^\circ\text{C}$) sits atop base metal melting at $660^\circ\text{C}$; **AC** provides **DCEP cleaning action** on positive half-cycles to blast away the oxide film while cooling the tungsten during negative half-cycles.

> [!question]- 2. Which oxy-acetylene flame type has the highest peak temperature, and why is it avoided on structural carbon steel even though it is used on brass?
> > [!success]- Answer
> > The **oxidizing flame** (excess $\text{O}_2$, $\text{O}_2 : \text{C}_2\text{H}_2 \approx 1.2\text{–}1.5:1$) reaches the highest peak temperature ($\sim 3400^\circ\text{C}$) with a short pointed inner cone. On carbon steel, free oxygen decarburizes and oxidizes the puddle into brittle iron oxides and porosity. On **brass and bronze**, a slightly oxidizing flame forms a thin protective zinc-oxide ($\text{ZnO}$) crust over the puddle that suppresses volatile zinc fuming.

> [!question]- 3. Why can standard oxy-fuel cutting (OFC) slice rapidly through carbon steel yet fail on 304 stainless steel and aluminum?
> > [!success]- Answer
> > OFC relies on exothermic oxidation of hot iron ($\sim 870^\circ\text{C}$) into liquid iron oxide ($\text{Fe}_3\text{O}_4$) whose melting point is **lower** than that of steel so the oxygen jet blows away liquid slag. Stainless steel forms high-melting **$\text{Cr}_2\text{O}_3$** ($T_m > 2200^\circ\text{C}$), and aluminum forms **$\text{Al}_2\text{O}_3$** ($T_m \approx 2050^\circ\text{C}$) while conducting heat away too rapidly to sustain localized ignition.

> [!question]- 4. In Resistance Spot Welding (RSW), why does melting begin between the two steel sheets rather than where the copper electrodes touch the sheets?
> > [!success]- Answer
> > By Joule's law $H = I^2 R t$, the same current $I$ passes through all series resistances, so local heating is proportional to local resistance $R$. The **faying interface contact resistance $R_f$** between the two steel sheets is much higher than both bulk sheet resistance $R_b$ and the water-cooled copper-to-sheet contact resistance $R_c$, so the weld nugget melts at the sheet-to-sheet interface first.

> [!question]- 5. What single temperature threshold distinguishes brazing from soldering, and what happens if muriatic acid ($\text{HCl}$) soldering flux is left uncleaned on the joint?
> > [!success]- Answer
> > AWS defines **$450^\circ\text{C}$ ($840^\circ\text{F}$)** as the filler liquidus boundary: **soldering** uses fillers $\le 450^\circ\text{C}$ and **brazing** uses fillers $> 450^\circ\text{C}$ (with neither melting the base metal). **Muriatic acid** is a corrosive inorganic flux; if not thoroughly washed and neutralized after soldering, residual acid continues **eating and corroding the metal** around the joint.

> [!question]- 6. How do hot cracking and hydrogen-induced cold cracking differ in timing, location, and prevention?
> > [!success]- Answer
> > **Hot cracking** occurs *during solidification* along the **fusion zone centerline** when low-melting sulfur/phosphorus films tear under shrinkage strain; it is prevented by clean low-S/P consumables and proper bead shape. **Cold cracking (HIC)** occurs *after cooling below $\sim 200^\circ\text{C}$* (often hours later) in the **HAZ** when brittle martensite, diffusible hydrogen, and tensile residual stress coexist; it is prevented by **preheating**, **low-hydrogen electrodes (E7018)**, and **PWHT**.

> [!question]- 7. A pressure vessel nozzle made of 316L austenitic stainless steel must be checked for fine surface cracks and buried internal lack-of-fusion defects. Which two NDT methods should be paired, and why must MT be excluded?
> > [!success]- Answer
> > Pair **Liquid Penetrant Testing (PT)** for surface-breaking cracks with **Ultrasonic Testing (UT)** for internal planar lack-of-fusion defects (or **RT** if volumetric porosity/slag is the primary concern). **Magnetic Particle Testing (MT)** cannot be used because 316L austenitic stainless steel is **non-ferromagnetic**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Oxy-acetylene cutting time (lengthwise vs. crosswise)
**Spot it:** "plate $W \times L \times t$," "cut lengthwise," "oxy-acetylene cuts $X\text{ cm/min}$" or "hand cutting speed $v_1\text{ to }v_2\text{ mm/s}$."

**3-Minute Steps:**
1. Pick the **longer** dimension $L$ for a lengthwise cut (or shorter $W$ if "crosswise").
2. Convert $L$ into the speed's length unit ($1\text{ ft} = 12\text{ in} = 30.48\text{ cm} = 304.8\text{ mm}$).
3. If a speed range $v_1\text{ to }v_2$ is stated, take the arithmetic mean $v_{\text{avg}} = (v_1 + v_2)/2$.
4. Compute $t = L / v$, then convert to seconds ($\times 60$) or minutes ($\div 60$) as asked.

**Traps & conventions:** Plate thickness $t$ is already baked into the given cutting speed; never multiply or divide by plate thickness. Watch seconds vs. minutes in final options.

**Sanity check:** $8\text{–}10\text{ ft}$ steel cuts at typical torch speeds take roughly **$10\text{–}15\text{ min}$** ($600\text{–}900\text{ s}$).

### Pattern 2. Oxy-acetylene gas consumption
**Spot it:** "consumes $q_{\text{O}_2}\text{ ft}^3/\text{ft}$ of oxygen and $q_{\text{C}_2\text{H}_2}\text{ ft}^3/\text{ft}$ of acetylene," "seam length $L$ in ft or inches," asking for $\text{ft}^3$ or $\text{m}^3$.

**3-Minute Steps:**
1. Convert seam length $L$ to feet ($L_{\text{ft}} = L_{\text{in}} / 12$).
2. Add the two specific consumption rates and multiply by length: $V_{\text{ft}^3} = L_{\text{ft}} (q_{\text{O}_2} + q_{\text{C}_2\text{H}_2})$.
3. If the stem asks for $\text{m}^3$, multiply by $(0.3048)^3 = 0.0283168\text{ m}^3/\text{ft}^3$ (or divide by $35.3147$).

**Traps & conventions:** Forgetting to include both gases ($\text{O}_2 + \text{C}_2\text{H}_2$), or forgetting to convert seam length from inches to feet first.

**Sanity check:** $50\text{–}100\text{ ft}^3$ corresponds to $1.4\text{–}2.8\text{ m}^3$ (since $35.3\text{ ft}^3 \approx 1\text{ m}^3$).

### Pattern 3. Electric arc welding time
**Spot it:** "electric arc welding rate of $v\text{ in/min}$," "$L\text{ ft}$ long seam," "$\frac{1}{2}\text{ in}$ thick plate."

**3-Minute Steps:**
1. Convert seam length from feet to inches: $L_{\text{in}} = 12 L_{\text{ft}}$.
2. Divide by travel speed: $t_{\text{min}} = L_{\text{in}} / v_{\text{in/min}}$.

**Traps & conventions:** Ignoring the $12\text{ in/ft}$ conversion gives $t$ off by $12\times$; plate thickness is a distractor unless multiple passes are explicitly specified.

**Sanity check:** A $2.5\text{–}3\text{ ft}$ seam ($30\text{–}36\text{ in}$) at $18\text{ in/min}$ takes $1.67\text{–}2.0\text{ min}$.

### Pattern 4. Arc heat input and weld cross-sectional area
**Spot it:** Voltage $V$, current $I$, travel speed $v$, thermal efficiency $\eta$, melting efficiency $\eta_m$, or unit melting energy $u_m$.

**3-Minute Steps:**
1. Keep speed $v$ in **mm/s** (or $\text{m/s}$): $P_{\text{gross}} = V I$ ($\text{W} = \text{J/s}$).
2. Net heat input: $H_{\text{net}} = \eta V I / v$ ($\text{J/mm}$); divide by $1000$ for $\text{kJ/mm}$.
3. Weld cross-section: $A_w = (\eta_m H_{\text{net}}) / u_m$ ($\text{mm}^2$, with $u_m$ in $\text{J/mm}^3$).

**Traps & conventions:** Using $v$ in $\text{mm/min}$ instead of $\text{mm/s}$ makes $H$ off by $60\times$. Check whether the question asks for nominal ($V I / v$) or net ($\eta V I / v$) heat input.

**Sanity check:** Typical arc heat inputs lie between **$0.3\text{ and }3.0\text{ kJ/mm}$** ($300\text{–}3,000\text{ J/mm}$).

### Pattern 5. Resistance spot welding heat and melting share
**Spot it:** Current $I$ ($\text{A}$ or $\text{kA}$), resistance $R$ ($\mu\Omega$ or $\text{m}\Omega$), weld time $t$ ($\text{s}$ or cycles at $60\text{ Hz}$), nugget diameter $d$ and height $h$.

**3-Minute Steps:**
1. Convert $t$ if given in AC cycles ($t = N_{\text{cycles}} / 60\text{ s}$ at $60\text{ Hz}$) and $R$ to ohms ($1\ \mu\Omega = 10^{-6}\ \Omega$).
2. Compute total heat: $H = I^2 R t$ ($\text{J}$).
3. Nugget volume $V_n = \frac{\pi}{4} d^2 h$ ($\text{mm}^3$), melting energy $H_{\text{melt}} = u_m V_n$, heat lost $H_{\text{lost}} = H - H_{\text{melt}}$.

**Traps & conventions:** Forgetting to square $I$, misreading $\mu\Omega$ as $\text{m}\Omega$ ($1000\times$ error), or using $d^2$ instead of $\frac{\pi}{4} d^2$.

**Sanity check:** A typical steel spot weld uses $1\text{–}5\text{ kJ}$ total electrical heat, with only $15\%\text{–}35\%$ melting the nugget.

### Pattern 6. Carbon equivalent ($CE$) and weldability classification
**Spot it:** Steel wt% composition ($\text{C}, \text{Mn}, \text{Cr}, \text{Mo}, \text{V}, \text{Ni}, \text{Cu}$) asking for $CE$ or preheat requirement.

**3-Minute Steps:**
1. Plug weight percentages directly (not decimals like $0.0022$) into:
   $$CE = \text{C} + \frac{\text{Mn}}{6} + \frac{\text{Cr} + \text{Mo} + \text{V}}{5} + \frac{\text{Ni} + \text{Cu}}{15}$$
2. Classify: $CE \le 0.40\%$ good (no preheat on thin plate); $0.40\%\text{–}0.60\%$ moderate (preheat + low-H rod); $> 0.60\%$ poor (high preheat + PWHT).

**Traps & conventions:** Using $5$ vs. $6$ vs. $15$ in the wrong denominators ($\text{Mn}/6$, Cr-Mo-V$/5$, Ni-Cu$/15$).

**Sanity check:** Mild structural steels (A36, 1018) give $CE \approx 0.25\%\text{–}0.42\%$; alloy steels (4140, 4340) exceed $0.65\%$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Variables and Units |
|---|---|---|
| **Cutting / welding time** | $t = \dfrac{L}{v}$ | $L$ seam or cut length ($\text{cm}, \text{mm}, \text{in}$), $v$ travel speed |
| **Oxy-acetylene gas volume** | $V_{\text{tot}} = L_{\text{ft}} (\dot{v}_{\text{O}_2} + \dot{v}_{\text{C}_2\text{H}_2})$ | $L_{\text{ft}}$ seam length ($\text{ft}$), $\dot{v}$ consumption ($\text{ft}^3/\text{ft}$); $1\text{ ft}^3 = 0.028317\text{ m}^3$ |
| **Gross arc power** | $P_{\text{gross}} = V \cdot I$ | $V$ arc voltage ($\text{V}$), $I$ current ($\text{A}$), $P$ ($\text{W} = \text{J/s}$) |
| **Net arc heat input** | $H_{\text{net}} = \dfrac{\eta \, V \, I}{v}$ | $\eta$ arc efficiency ($0.60\text{–}0.99$), $v$ speed ($\text{mm/s}$), $H_{\text{net}}$ ($\text{J/mm}$) |
| **Nominal code heat input** | $H_{\text{nom}} = \dfrac{V \, I}{v}$ | AWS nominal procedure comparison ($\text{kJ/mm}$ when $\div 1000$) |
| **Weld bead cross-section** | $A_w = \dfrac{\eta_m \, H_{\text{net}}}{u_m} = \dfrac{\eta_m \eta V I}{u_m v}$ | $\eta_m$ melting efficiency ($0.30\text{–}0.65$), $u_m$ unit melting energy ($\text{J/mm}^3$), $A_w$ ($\text{mm}^2$) |
| **Resistance welding Joule heat** | $H = I^2 R t$ | $I$ RMS current ($\text{A}$), $R$ total resistance ($\Omega$), $t$ weld time ($\text{s}$), $H$ ($\text{J}$) |
| **Spot nugget melting energy** | $H_{\text{melt}} = u_m \left(\dfrac{\pi}{4} d^2 h\right)$ | $d, h$ nugget diameter and height ($\text{mm}$), $u_m$ ($\text{J/mm}^3$) |
| **IIW Carbon Equivalent** | $CE = \text{C} + \dfrac{\text{Mn}}{6} + \dfrac{\text{Cr}+\text{Mo}+\text{V}}{5} + \dfrac{\text{Ni}+\text{Cu}}{15}$ | Elements in wt%; $\le 0.40\%$ good, $0.40\text{–}0.60\%$ moderate, $>0.60\%$ poor |
| **AWS Brazing / Soldering split** | $T_L > 450^\circ\text{C}$ (brazing), $T_L \le 450^\circ\text{C}$ (soldering) | $T_L$ filler metal liquidus ($450^\circ\text{C} = 840^\circ\text{F}$) |

---

## Appendix B. Board traps

1. **Lengthwise cut means the longer plate side:** For a $4\text{ ft} \times 8\text{ ft}$ or $5\text{ ft} \times 10\text{ ft}$ plate cut lengthwise, use $8\text{ ft}$ or $10\text{ ft}$, never the width and never the perimeter.
2. **Plate thickness is not in cutting or welding time formulas:** Once linear travel speed ($\text{cm/min}$, $\text{mm/s}$, or $\text{in/min}$) is given, ignore plate thickness in $t = L / v$.
3. **Mixing $\text{ft}^3$ and $\text{m}^3$ in gas consumption:** Remember $1\text{ m}^3 = 35.315\text{ ft}^3$ ($1\text{ ft}^3 = 0.02832\text{ m}^3$), and sum **both** $\text{O}_2$ and $\text{C}_2\text{H}_2$ rates when asked for total combined gas.
4. **DCEP vs. DCEN polarity confusion:** **DCEP** (electrode $+$, legacy *reverse polarity*) puts ~2/3 heat into the work in SMAW for deep penetration; **DCEN** (electrode $-$, legacy *straight polarity*) puts heat into the steel work in **GTAW** while protecting the tungsten tip.
5. **GTAW polarity on aluminum vs. steel:** Steel/SS uses **DCEN**; aluminum and magnesium require **AC** for oxide-cleaning half-cycles.
6. **Cold welding vs. friction welding for dissimilar metals:** Board MCQs key **Cold welding (CW)** for joining dissimilar metals without melting, whereas industrial practice also uses **Friction welding (RFW)** and **Explosion welding (EXW)**.[^dissimilar]
7. **Brazing vs. soldering temperature threshold:** The AWS dividing line is **$450^\circ\text{C}$ ($840^\circ\text{F}$)**, and base metals **never melt** in either process.
8. **Wiping vs. sweating:** **Wiping** joins **lead pipes** with a pasty solder shaped by a cloth pad; **sweating** tins two mating surfaces, applies flux, clamps, and reheats.
9. **Muriatic acid ($\text{HCl}$) flux cleanup:** If muriatic acid is used as a soldering flux, the joint must be **cleaned and neutralized thoroughly** afterward so remaining acid does not eat the metal.
10. **Acetylene pressure limit:** Free gaseous acetylene decomposes explosively above **$15\text{ psig}$ ($103\text{ kPa}$ gauge)**, so cylinders store it dissolved in **acetone**.
11. **Oxidizing flame on steel vs. brass:** An oxidizing flame makes steel brittle, yet is used on **brass/bronze** to form a $\text{ZnO}$ barrier that stops zinc boil-off.
12. **MT on non-ferrous or austenitic stainless steel:** Magnetic Particle Testing (**MT**) works **only on ferromagnetic materials**; use **PT** for surface cracks on aluminum, copper, or 304/316 austenitic stainless steel.
13. **RT vs. UT flaw sensitivity:** **RT** detects **volumetric** voids (porosity, slag) best; **UT** detects **internal planar** defects (cracks, lack of fusion) and measures depth.
14. **Nominal vs. net heat input ($\eta$):** Code procedures compare $V I / v$, whereas metallurgical melting calculations ($A_w = \eta_m \eta V I / (u_m v)$) require $\eta$.[^heat-conv]

---

## Appendix C. Source index

No physical page numbers were verified from local PDFs on disk; all textbook and handbook citations below are by chapter and standard reference edition.

| Source | Scope Mapped to Pack |
|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 29 (Fundamentals of Welding)** | Sections 1.1, 2.4, and 4.1–4.4: joining classification, joint/weld geometry, net heat input $H_{\text{net}} = \eta V I / v$, melting efficiency, FZ/HAZ zones, residual stresses, weld defects, and NDT overview |
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 30 (Welding Processes)** | Sections 1.2–1.5, 2.1–2.3, and 3.1: SMAW, GMAW, FCAW, GTAW, SAW, PAW, ESW, Thermit, OAW/OFC, EBW/LBW, resistance welding ($H = I^2 R t$), RSW/RSEW/RPW/FW/UW, and solid-state welding |
| **Groover, *Fundamentals of Modern Manufacturing*, Ch. 31 (Brazing, Soldering, and Adhesive Bonding)** | Sections 3.2–3.3: $450^\circ\text{C}$ ($840^\circ\text{F}$) boundary, capillary clearance, braze welding, tin-lead/SAC solders, sweating, and flux functions |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*, Ch. 30–32** | Sections 1–4: arc polarity physics, tungsten additives, plasma keyhole, resistance contact profiles, FSW/EXW/DFW mechanics, wiping/acid-flux cleanup, carbon equivalent, and NDT selection |
| ***AWS Welding Handbook* / AWS A3.0 & A5.1/A5.5** | Sections 1.2, 3.2, and 4.2–4.4: DCEP/DCEN polarity terms, SMAW electrode code (`E6010`, `E7018`), $450^\circ\text{C}$ ($840^\circ\text{F}$) brazing/soldering split, IIW $CE$, and destructive/NDT methods |

[^dissimilar]: Philippine board MCQ banks (such as `MDSP IBONG #663`) cite **Cold welding** as the standard answer for joining two dissimilar metals without fusion heat (e.g., Al-to-Cu electrical joints). Modern industrial handbooks equally classify **Friction welding (RFW)**, **Explosion welding (EXW)**, and **Ultrasonic welding (USW)** as primary solid-state processes for dissimilar-metal joints. *(Groover, Ch. 30; Kalpakjian & Schmid, Ch. 31)*

[^heat-conv]: Welding procedure specifications (AWS D1.1) commonly calculate nominal arc heat input as $H = V I / v$ without arc efficiency $\eta$ for pass-to-pass comparison, whereas Groover (Ch. 29) incorporates arc thermal efficiency $\eta$ ($0.60\text{–}0.99$) to determine the net heat entering the workpiece before calculating weld bead area $A_w$ or cooling rate. *(Groover, Ch. 29; AWS Welding Handbook)*
