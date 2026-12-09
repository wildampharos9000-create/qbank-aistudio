---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Casting & foundry"
subtopic:
  - "Sand casting & molds"
  - "Patterns, cores & molds"
  - "Special casting processes"
  - "Foundry practice & equipment"
  - "Gating & risering"
  - "Casting defects & practice"
concepts:
  - pouring temperature, superheat and fluidity
  - Bernoulli equation, continuity, sprue taper and pouring time
  - Chvorinov's rule and riser modulus design
  - liquid, solidification and solid contraction; pattern allowances
  - green-sand and dry-sand molding, molding sand properties and dilatometer testing
  - cores, chaplets, shell molding, vacuum molding, lost-foam, investment, plaster and ceramic molds
  - permanent-mold, slush casting, hot-chamber vs cold-chamber die casting, squeeze casting
  - true centrifugal, semi-centrifugal and centrifuging casting; G-factor
  - cupola, electric arc, induction and crucible furnaces; inoculation
  - casting defects and casting design guidelines
sources:
  - "Groover, Fundamentals of Modern Manufacturing, ch. 10-11 (cited by chapter only)"
  - "Kalpakjian & Schmid, Manufacturing Engineering and Technology, ch. 10-12 (cited by chapter only)"
  - "DeGarmo, Black & Kohser, Materials and Processes in Manufacturing, casting chapters (cited by chapter only)"
status: unread
board-subject: MD
tags:
  - manufacturing-processes
  - metal-casting
  - foundry
  - reading-pack
semester: 4th Year - 2nd Semester
needs:
  - "[[Phase Diagrams, Phase Transformations and Heat Treatment]]"
  - "[[Fluid Properties and Fundamentals]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---
# Metal Casting Processes

> [!abstract] Overview
> - **Section 1** covers melting energy, superheat, molten-metal fluidity, pure-metal versus alloy solidification, and Chvorinov's rule ($t_s = C_m (V/A)^n$), with Worked Examples 1 and 2.
> - **Section 2** lays out sand-mold anatomy, Bernoulli and continuity gating calculations, sprue taper against air aspiration, pouring time, and modulus-based riser sizing, with Worked Examples 3 and 4.
> - **Section 3** breaks down the three contraction stages, pattern types, and all five pattern allowances, with Worked Example 5 and a flagged cast-steel shrinkage split.
> - **Section 4** details green-sand and dry-sand molding, sand testing (permeability and dilatometer expansion), cores, chaplet buoyancy (Worked Example 6), and special expendable-mold processes.
> - **Section 5** compares permanent-mold processes: gravity die casting, slush casting, hot-chamber versus cold-chamber die casting, squeeze casting, and centrifugal casting (Worked Example 7).
> - **Section 6** covers melting furnaces (cupola, electric arc, induction, crucible), inoculation, inspection, casting defects, and design guidelines.
> - **Section 7 and Appendices** give seven self-checks, the three-minute Solving Guide, formula sheet (Appendix A), board traps (Appendix B), and source index (Appendix C).

**Sources.** Groover, *Fundamentals of Modern Manufacturing*, ch. 10–11 *(Groover)*; Kalpakjian & Schmid, *Manufacturing Engineering and Technology*, ch. 10–12 *(Kalpakjian & Schmid)*; DeGarmo, Black & Kohser, *Materials and Processes in Manufacturing*, ch. on casting *(DeGarmo)*. Page numbers were not checked against physical copies, so citations refer to chapters only.

**How to read this pack.** Sections 1, 2, 3, and 5 carry the quantitative problems (heat energy, Chvorinov's rule, gating hydraulics, riser sizing, pattern allowances, and centrifugal speed). Sections 4 and 6 are predominantly descriptive and feed directly into board recognition items on molding sand, furnaces, special processes, and defects.

**Assumed background.** Basic ferrous metallurgy and cast irons from [[Phase Diagrams, Phase Transformations and Heat Treatment]] and [[Engineering Materials and Corrosion]], shop layout from [[Workshop Theory and Practice Overview|Workshop Theory and Practice]], and course placement in [[Manufacturing and Industrial Processes Overview|Manufacturing and Industrial Processes]]. Readers interested in modern turbulence and oxide-film theory can also read [[Bifilm — The Central Concept]].

---

## 1. Solidification and Chvorinov's rule

> [!info] Metal casting
> **Metal casting** is a **primary forming (shaping) process** in which molten metal is poured into a mold cavity of the desired geometry and allowed to solidify. Unlike machining, casting shapes metal from the liquid state without cutting away chips.
>
> *(Groover ch. 10; Kalpakjian & Schmid ch. 10)*

Foundry operations occupy the area of a shop where metal is melted and poured into molds to form new shapes *(DeGarmo, ch. on casting)*. Casting works for both small intricate brackets and multi-ton machine frames because liquid metal flows into internal passages and undercuts that forging or machining cannot economically form. **Gray cast iron** is the most widely cast engineering alloy because its eutectic-like carbon-silicon composition gives a low melting temperature, high fluidity, minimal solidification shrinkage, good damping capacity, and low cost *(Kalpakjian & Schmid ch. 12; Groover ch. 11)*.

> [!tip] Quick fact
> - Casting is a **primary forming process** rather than a machining process.
> - **Gray cast iron** is the most widely used cast material because of its low melting temperature, high fluidity, and graphite expansion during freezing.
> - **Open molds** expose the liquid metal directly to air (simple ingots or slabs); **closed molds** contain a gating system leading into a sealed cavity.

### 1.1 Heating energy and superheat

Before pouring, the furnace must supply enough thermal energy to heat solid charge from ambient temperature $T_o$ to the melting point $T_m$, supply the latent heat of fusion $H_f$, and raise the liquid to the **pouring temperature** $T_p$ *(Groover ch. 10)*:

$$H = \rho V \left[ c_s (T_m - T_o) + H_f + c_l (T_p - T_m) \right]$$

where $\rho$ is density ($\text{kg/m}^3$), $V$ is metal volume ($\text{m}^3$), $c_s$ and $c_l$ are solid and liquid specific heats ($\text{kJ/(kg}\cdot\text{K)}$), and $H_f$ is heat of fusion ($\text{kJ/kg}$).

> [!info] Superheat
> **Superheat** is the temperature excess of the molten metal above its melting (or liquidus) temperature at the moment of pouring:
>
> Formula: $\Delta T_s = T_p - T_m$
>
> Units: ${}^\circ\text{C}$ ($\text{K}$ or ${}^\circ\text{F}$)
>
> *(Groover ch. 10)*

Higher superheat increases fluidity and delays premature freezing in thin sections. Raising $T_p$ too far causes severe problems: higher gas solubility (hydrogen porosity), greater liquid contraction, accelerated oxidation/dross formation, and mold sand penetration or erosion *(Kalpakjian & Schmid ch. 10)*.

> [!example] Worked Example 1. Melting and superheating energy for an aluminum charge
> A foundry melts $m = 12\text{ kg}$ of pure aluminum ($\rho = 2{,}700\text{ kg/m}^3$, $T_m = 660^\circ\text{C}$, $c_s = 0.90\text{ kJ/(kg}\cdot\text{K)}$, $H_f = 397\text{ kJ/kg}$, $c_l = 1.08\text{ kJ/(kg}\cdot\text{K)}$) starting from $T_o = 25^\circ\text{C}$ and pours at $T_p = 760^\circ\text{C}$. Find (a) the superheat, (b) the total heat required, and (c) the energy per unit volume in $\text{J/cm}^3$. *(Adapted from Groover ch. 10 method)*
>
> **Basis.** Constant average specific heats for solid and liquid phases; 100 % thermal transfer to the metal (furnace efficiency not applied).
>
> **Step 1. Superheat**
> $$\Delta T_s = T_p - T_m = 760^\circ\text{C} - 660^\circ\text{C} = 100^\circ\text{C}$$
>
> **Step 2. Specific heat components per kilogram**
> $$q_{\text{solid}} = c_s (T_m - T_o) = (0.90\text{ kJ/(kg}\cdot\text{K)})(660 - 25)\text{ K} = 571.50\text{ kJ/kg}$$
> $$q_{\text{latent}} = H_f = 397.00\text{ kJ/kg}$$
> $$q_{\text{liquid}} = c_l (T_p - T_m) = (1.08\text{ kJ/(kg}\cdot\text{K)})(100\text{ K}) = 108.00\text{ kJ/kg}$$
> $$q_{\text{total}} = 571.50 + 397.00 + 108.00 = 1{,}076.50\text{ kJ/kg}$$
>
> **Step 3. Total energy and energy per unit volume**
> $$H = m\,q_{\text{total}} = (12\text{ kg})(1{,}076.50\text{ kJ/kg}) = 12{,}918\text{ kJ} = 12.92\text{ MJ}$$
> $$V = \frac{m}{\rho} = \frac{12\text{ kg}}{2{,}700\text{ kg/m}^3} = 4.444 \times 10^{-3}\text{ m}^3 = 4{,}444.4\text{ cm}^3$$
> $$\frac{H}{V} = \frac{12{,}918 \times 10^3\text{ J}}{4{,}444.4\text{ cm}^3} = 2{,}906.6\text{ J/cm}^3$$
>
> > [!success] Answer
> > Superheat $= 100^\circ\text{C}$; total heat $= 12{,}918\text{ kJ}$ ($12.92\text{ MJ}$); volumetric heat $= 2{,}907\text{ J/cm}^3$.

### 1.2 Molten-metal fluidity

> [!info] Fluidity
> **Fluidity** in foundry practice is the capability of a molten metal to flow into and fill a mold cavity before solidifying. It is an empirical casting property measured by the distance traveled inside a standard **fluidity spiral mold** (distinct from the inverse of fluid viscosity).
>
> *(Kalpakjian & Schmid ch. 10; Groover ch. 10)*

Four variables govern fluidity *(Groover ch. 10; Kalpakjian & Schmid ch. 10)*:

| Variable | Effect on fluidity |
|---|---|
| **Pouring temperature and superheat** | Higher $\Delta T_s$ delays the start of solidification and increases flow length |
| **Alloy freezing range ($\Delta T_f = T_L - T_S$)** | **Pure metals and eutectic alloys** freeze at one temperature with a planar skin front so center liquid keeps flowing (**highest fluidity**); wide-freezing-range solid-solution alloys grow dendrites (**mushy zone**) that choke flow early |
| **Viscosity and surface tension** | High viscosity slows flow; thin tenacious oxide films (as on aluminum) raise effective surface tension and retard thin-section filling |
| **Mold heat transfer** | Lower mold thermal conductivity (dry sand versus bare metal die) and insulating mold coatings preserve superheat during filling |

### 1.3 Pure-metal vs. alloy solidification and Chvorinov's rule

![[d4b-2-solidification-chvorinov.png|480]]
*Cooling curves for a pure/eutectic metal versus a solid-solution alloy (a), and Chvorinov's rule solidification times across equal-volume geometries from Worked Example 2 (b).*

Pure metals solidify inward from the mold wall with a planar solid-liquid interface at constant temperature $T_m$; this leaves a thin equiaxed chill zone at the wall and coarse columnar grains pointing inward *(Groover ch. 10)*. Alloys solidify over a temperature interval between liquidus $T_L$ and solidus $T_S$: constitutional undercooling destabilizes the planar front into branching **dendrites** that trap interdendritic liquid pockets.

Total solidification time $t_s$ (from pouring until freezing completes) follows **Chvorinov's rule** *(Groover ch. 10; Kalpakjian & Schmid ch. 10)*:

$$t_s = C_m \left(\frac{V}{A}\right)^n = C_m\,M^n$$

where $V$ is casting volume ($\text{cm}^3$ or $\text{in}^3$), $A$ is heat-transfer surface area ($\text{cm}^2$ or $\text{in}^2$), $M = V/A$ is the **casting modulus** ($\text{cm}$ or $\text{in}$), $C_m$ is the **mold constant** ($\text{s/cm}^2$ or $\text{min/in}^2$), and $n$ is an exponent usually taken as **$n = 2$** (typically $1.5$ to $2.0$ experimentally).

> [!tip] Quick fact
> - **For equal volume $V$**, a **sphere** has the smallest surface area $A$, the largest modulus $M = V/A$, and the **longest solidification time**. A thin flat plate freezes fastest.
> - **Directional solidification** requires the casting modulus to increase monotonically toward the riser ($M_{\text{riser}} > M_{\text{casting}}$) so freezing proceeds from thin extremities back to the feeder.

> [!example] Worked Example 2. Chvorinov's rule mold constant and geometry comparison
> A cylindrical test casting of diameter $D = 75\text{ mm}$ and height $H = 125\text{ mm}$ solidifies in $t_s = 155\text{ s}$ in a green-sand mold. Using $n = 2$, find (a) the mold constant $C_m$, (b) the solidification time of a $200\text{ mm} \times 150\text{ mm} \times 25\text{ mm}$ rectangular plate poured in the same alloy and mold, and (c) the solidification time of a sphere with the same volume as the plate. *(Adapted from Groover ch. 10)*
>
> **Basis.** Chvorinov's exponent $n = 2$; uniform heat dissipation across all external surfaces; dimensions converted to cm.
>
> **Step 1. Test cylinder volume, area, modulus, and $C_m$**
> $$V_{\text{cyl}} = \frac{\pi D^2 H}{4} = \frac{\pi (7.5\text{ cm})^2 (12.5\text{ cm})}{4} = 552.23\text{ cm}^3$$
> $$A_{\text{cyl}} = \pi D H + 2\left(\frac{\pi D^2}{4}\right) = \pi(7.5)(12.5) + \frac{\pi(7.5)^2}{2} = 294.52 + 88.36 = 382.88\text{ cm}^2$$
> $$M_{\text{cyl}} = \frac{V_{\text{cyl}}}{A_{\text{cyl}}} = \frac{552.23\text{ cm}^3}{382.88\text{ cm}^2} = 1.4423\text{ cm}$$
> $$C_m = \frac{t_s}{M_{\text{cyl}}^2} = \frac{155\text{ s}}{(1.4423\text{ cm})^2} = 74.510\text{ s/cm}^2 \quad (1.242\text{ min/cm}^2)$$
>
> **Step 2. Rectangular plate ($20\text{ cm} \times 15\text{ cm} \times 2.5\text{ cm}$)**
> $$V_{\text{plate}} = (20)(15)(2.5) = 750.0\text{ cm}^3$$
> $$A_{\text{plate}} = 2[(20)(15) + (20)(2.5) + (15)(2.5)] = 2(300 + 50 + 37.5) = 775.0\text{ cm}^2$$
> $$M_{\text{plate}} = \frac{750.0\text{ cm}^3}{775.0\text{ cm}^2} = 0.9677\text{ cm}$$
> $$t_{s,\text{plate}} = C_m M_{\text{plate}}^2 = (74.510\text{ s/cm}^2)(0.9677\text{ cm})^2 = 69.78\text{ s} \quad (1.16\text{ min})$$
>
> **Step 3. Sphere of equal volume ($V = 750.0\text{ cm}^3$)**
> $$r = \left(\frac{3 V_{\text{plate}}}{4\pi}\right)^{1/3} = \left(\frac{3 \times 750.0}{4\pi}\right)^{1/3} = 5.636\text{ cm}$$
> $$M_{\text{sphere}} = \frac{V}{A} = \frac{(4/3)\pi r^3}{4\pi r^2} = \frac{r}{3} = \frac{5.636\text{ cm}}{3} = 1.8788\text{ cm}$$
> $$t_{s,\text{sphere}} = (74.510\text{ s/cm}^2)(1.8788\text{ cm})^2 = 263.00\text{ s} \quad (4.38\text{ min})$$
>
> > [!success] Answer
> > (a) $C_m = 74.51\text{ s/cm}^2$; (b) plate $t_s = 69.8\text{ s}$; (c) equal-volume sphere $t_s = 263.0\text{ s}$ (3.77 times longer than the plate).

---

## 2. Gating systems and riser design

### 2.1 Sand-mold anatomy and gating components

![[d4b-2-gating-riser-anatomy.png|480]]
*Cross-section of a two-part sand mold showing cope, drag, parting line, pouring cup, tapered sprue, sprue well, runner, ingate, core with chaplet, open and blind risers, and vents.*

A standard horizontal two-part sand mold splits along a **parting line** into rigid frames called flasks *(Groover ch. 11; Kalpakjian & Schmid ch. 11)*. The **cope** is the top half of the molding box (flask) and holds the pouring basin, sprue, and upper riser. The **drag** is the bottom half of the molding box and usually holds the runner, lower cavity, and core seats. An optional intermediate frame called the **cheek** sits between cope and drag in three-part molds for undercuts.

Molten metal travels from ladle to cavity through the **gating system**:

| Component | Function in the mold | Design note |
|---|---|---|
| **Pouring basin / cup** | Receives molten stream from ladle, damps turbulence, maintains head $h_1$ | Offset step or strainer core traps slag and dross |
| **Sprue (downgate)** | Vertical passage carrying liquid metal downward from pouring basin | Tapered inward toward base to avoid air aspiration |
| **Sprue well** | Enlarged pocket at sprue base that redirects vertical flow horizontally | Absorbs kinetic impact and cuts sand erosion |
| **Runner** | Horizontal distribution channel along the parting plane | Traps lighter slag against the cope top face |
| **Ingate (gate)** | Short entry passage connecting runner into the mold cavity | Sized to limit entry velocity and freeze cleanly |
| **Riser** | Reservoir of molten metal connected to thick casting sections | Feeds liquid metal during solidification shrinkage |
| **Vent** | Small pin-pierced passage from cavity top to atmosphere | Lets displaced air and mold steam escape freely |

*(Groover ch. 10–11; Kalpakjian & Schmid ch. 11)*

> [!tip] Quick fact
> - **Cope** = top half of the molding flask; **Drag** = bottom half.
> - **Sprue** = vertical passage below the pouring basin (also called downgate).
> - **Riser** = molten-metal accumulator that feeds the cavity during solidification shrinkage so the shrinkage void ends up in the riser instead of the part.

### 2.2 Fluid dynamics of gating and pouring time

Assuming steady, incompressible, frictionless flow between the free liquid surface in the pouring cup (datum $z_1 = h_t$, $v_0 \approx 0$, atmospheric pressure) and any elevation $h$ below that free surface, **Bernoulli's equation** simplifies to Torricelli's relation *(Groover ch. 10)*:

$$v = \sqrt{2 g h}$$

Because velocity increases downward ($\propto \sqrt{h}$), the **continuity equation** ($Q = A_1 v_1 = A_2 v_2$) requires the cross-sectional area of a free-falling stream to contract:

$$\frac{A_2}{A_1} = \sqrt{\frac{h_1}{h_2}} \quad \Longleftrightarrow \quad A_1 = A_2 \sqrt{\frac{h_2}{h_1}}$$

where $h_1$ is the depth of metal in the pouring cup above the sprue top, $h_2 = h_t$ is the total metallostatic head down to the sprue base, and $A_1, A_2$ are the sprue top and base areas.

If the sprue has uniform cylindrical walls ($A_1 = A_2$), the accelerating stream pulls away from the sand wall, creating sub-atmospheric pressure that sucks air and mold gases through the permeable sand (**aspiration**). Tapering the sprue to match the parabolic $A(h)$ profile keeps the channel full at atmospheric pressure and prevents entrained oxide films (*bifilms*) *(Groover ch. 10; Kalpakjian & Schmid ch. 10)*.

The narrowest cross-section in the gating system is the **choke** (area $A_c$), which sets the volumetric flow rate $Q$ and **mold filling (pouring) time** $t_f$:

$$Q = A_c v_c = A_c \sqrt{2 g h_t}, \qquad t_f = \frac{V_{\text{cavity}}}{Q}$$

Two gating ratio conventions (expressed as $\text{sprue base} : \text{runner} : \text{ingate}$ area) govern flow behavior. **Pressurized gating** (for example $1 : 0.75 : 0.5$ or $2 : 1 : 1$, with the choke at the **ingate**) keeps the entire gating system full and resists air aspiration, though it raises ingate jet velocity and turbulence in light metals. **Unpressurized gating** (for example $1 : 2 : 2$ or $1 : 4 : 4$, with the choke at the **sprue base**) expands cross-sections downstream so velocity drops below the critical entrainment threshold ($\sim 0.5\text{ m/s}$ for aluminum and $\sim 0.4\text{ m/s}$ for irons/steels) to reduce mold erosion and dross generation *(Kalpakjian & Schmid ch. 10; DeGarmo, ch. on casting)*.

> [!example] Worked Example 3. Sprue velocity, parabolic taper, pouring time, and Reynolds number
> A mold cavity of volume $V_c = 3{,}200\text{ cm}^3$ is poured through a pouring cup of metal depth $h_1 = 40\text{ mm}$ feeding a sprue $200\text{ mm}$ tall ($h_2 = h_t = 240\text{ mm}$ total head from cup surface to sprue base). The sprue base is the choke with circular area $A_2 = 3.0\text{ cm}^2$. Neglecting friction, find (a) metal velocity at the sprue top and base, (b) the minimum sprue top area $A_1$ to avoid air aspiration, (c) volumetric flow rate $Q$ and mold filling time $t_f$, and (d) the Reynolds number at the sprue base for molten aluminum ($\rho = 2{,}400\text{ kg/m}^3$, $\mu = 0.0013\text{ Pa}\cdot\text{s}$). *(Adapted from Groover ch. 10)*
>
> **Basis.** Ideal incompressible flow ($g = 9.81\text{ m/s}^2 = 981\text{ cm/s}^2$); constant head maintained in pouring cup; unpressurized system with choke at sprue base.
>
> **Step 1. Velocities at sprue top ($h_1 = 4.0\text{ cm}$) and base ($h_2 = 24.0\text{ cm}$)**
> $$v_1 = \sqrt{2 g h_1} = \sqrt{2(981\text{ cm/s}^2)(4.0\text{ cm})} = 88.59\text{ cm/s} = 0.886\text{ m/s}$$
> $$v_2 = \sqrt{2 g h_2} = \sqrt{2(981\text{ cm/s}^2)(24.0\text{ cm})} = 217.00\text{ cm/s} = 2.170\text{ m/s}$$
>
> **Step 2. Minimum sprue top area to prevent aspiration**
> $$A_1 = A_2 \sqrt{\frac{h_2}{h_1}} = (3.0\text{ cm}^2)\sqrt{\frac{24.0\text{ cm}}{4.0\text{ cm}}} = 3.0\sqrt{6} = 7.348\text{ cm}^2$$
>
> **Step 3. Flow rate and mold filling time**
> $$Q = A_2 v_2 = (3.0\text{ cm}^2)(217.00\text{ cm/s}) = 651.0\text{ cm}^3/\text{s}$$
> $$t_f = \frac{V_c}{Q} = \frac{3{,}200\text{ cm}^3}{650.99\text{ cm}^3/\text{s}} = 4.92\text{ s}$$
>
> **Step 4. Reynolds number at the sprue base**
> $$d_2 = \sqrt{\frac{4 A_2}{\pi}} = \sqrt{\frac{4(3.0 \times 10^{-4}\text{ m}^2)}{\pi}} = 0.01954\text{ m} \quad (19.54\text{ mm})$$
> $$Re = \frac{\rho v_2 d_2}{\mu} = \frac{(2{,}400\text{ kg/m}^3)(2.170\text{ m/s})(0.01954\text{ m})}{0.0013\text{ Pa}\cdot\text{s}} = 78{,}296$$
>
> > [!success] Answer
> > (a) $v_1 = 0.886\text{ m/s}$, $v_2 = 2.17\text{ m/s}$; (b) $A_1 = 7.35\text{ cm}^2$ ($2.45\times A_2$); (c) $Q = 651\text{ cm}^3/\text{s}$, $t_f = 4.92\text{ s}$; (d) $Re = 7.83 \times 10^4$ (turbulent flow in the sprue, which an unpressurized runner expansion must slow down before the ingate).

### 2.3 Riser design (modulus and feeding volume)

A riser must meet two independent conditions *(Groover ch. 10; Kalpakjian & Schmid ch. 11)*. Under the **thermal criterion (Chvorinov / Modulus method)**, the riser must stay molten longer than the casting ($t_{s,\text{riser}} > t_{s,\text{casting}}$). With $n = 2$, choosing $t_{s,r} = 1.25\,t_{s,c}$ to $1.35\,t_{s,c}$ yields $M_r = (1.12\text{ to }1.16)\,M_c$, and foundry practice often applies the conservative **modulus rule** $M_r \ge 1.20\,M_c$ ($t_{s,r} \ge 1.44\,t_{s,c}$). Under the **volume criterion**, the riser must hold enough usable liquid metal to feed total liquid plus solidification contraction ($\Delta V_{\text{shrink}} = \beta V_c$). Because only the central core of a cylindrical riser stays liquid long enough to drain into the casting, its usable feed fraction $\eta_r$ is typically **$14\text{–}20\%$** for an ordinary open sand riser (higher with exothermic sleeves).

**Open risers** cut through the top of the cope, are easy to mold, and vent air naturally, though they lose heat through the exposed top unless covered with insulating powder. **Blind risers** sit inside the mold cavity with a domed top and a permeable sand core or pencil vent at the apex to admit atmospheric pressure so a vacuum does not stall feeding *(DeGarmo, ch. on casting)*. **Side risers** attach near the ingate so the hottest incoming metal enters the riser last; **top risers** sit directly over thick hubs or bosses for strong gravity head.

For an uninsulated cylindrical riser with $H = D$ cooling on all sides (top, bottom, and cylindrical wall), the modulus simplifies to:

$$V_r = \frac{\pi D^3}{4}, \qquad A_r = \pi D^2 + 2\left(\frac{\pi D^2}{4}\right) = \frac{3\pi D^2}{2}, \qquad M_r = \frac{V_r}{A_r} = \frac{D}{6}$$

If the top face is insulated (or covered with exothermic hot-topping compound so heat leaves only through the side and base, or if $H = D$ with negligible base loss into the casting), $A_r$ drops and $M_r$ rises accordingly; always state which surface assumption applies in **Basis** before sizing $D$.

> [!example] Worked Example 4. Cylindrical riser sizing by Chvorinov's rule and feeding check
> A cast-steel bar measures $100\text{ mm} \times 100\text{ mm} \times 300\text{ mm}$ ($10\text{ cm} \times 10\text{ cm} \times 30\text{ cm}$) and has a solidification shrinkage of $\beta = 4.5\%$. Size an uninsulated cylindrical riser with $H = D$ using Chvorinov's rule ($n = 2$) so that $t_{s,\text{riser}} = 1.30\,t_{s,\text{casting}}$, compare with the $M_r = 1.20\,M_c$ rule, and verify that the riser supplies sufficient feed volume assuming $14\%$ usable feed efficiency. *(Adapted from Groover ch. 10)*
>
> **Basis.** Heat transfer occurs across all outer surfaces of both bar and riser ($M_r = D/6$ for $H = D$); same mold constant $C_m$ and Chvorinov exponent $n = 2$.
>
> **Step 1. Casting volume, surface area, and modulus**
> $$V_c = (10\text{ cm})(10\text{ cm})(30\text{ cm}) = 3{,}000\text{ cm}^3$$
> $$A_c = 2[(10)(10) + (10)(30) + (10)(30)] = 2(100 + 300 + 300) = 1{,}400\text{ cm}^2$$
> $$M_c = \frac{V_c}{A_c} = \frac{3{,}000\text{ cm}^3}{1{,}400\text{ cm}^2} = 2.1429\text{ cm}$$
>
> **Step 2. Riser diameter for $t_{s,r} = 1.30\,t_{s,c}$**
> $$\frac{t_{s,r}}{t_{s,c}} = \left(\frac{M_r}{M_c}\right)^2 = 1.30 \implies M_r = \sqrt{1.30}\,(2.1429\text{ cm}) = 2.4432\text{ cm}$$
> $$D = H = 6 M_r = 6(2.4432\text{ cm}) = 14.66\text{ cm} \quad (146.6\text{ mm})$$
> *(Using the conservative $M_r = 1.20\,M_c$ rule gives $M_r = 2.5714\text{ cm}$ and $D = H = 15.43\text{ cm}$.)*
>
> **Step 3. Feed volume check**
> $$V_r = \frac{\pi D^3}{4} = \frac{\pi (14.66\text{ cm})^3}{4} = 2{,}474.2\text{ cm}^3$$
> $$\Delta V_{\text{shrink}} = 0.045\,V_c = 0.045(3{,}000\text{ cm}^3) = 135.0\text{ cm}^3$$
> $$V_{\text{usable}} = 0.14\,V_r = 0.14(2{,}474.2\text{ cm}^3) = 346.4\text{ cm}^3 > 135.0\text{ cm}^3 \quad (\text{sufficient})$$
>
> > [!success] Answer
> > Required riser size $D = H = 14.66\text{ cm}$ ($147\text{ mm}$) for $t_{s,r} = 1.30\,t_{s,c}$ (or $15.43\text{ cm}$ under the $1.20\,M_c$ rule); usable feed volume ($346.4\text{ cm}^3$) exceeds the $135.0\text{ cm}^3$ shrinkage demand.

---

## 3. Shrinkage and pattern allowances

### 3.1 Three stages of casting contraction

![[d4b-2-shrinkage-patterns.png|480]]
*Specific volume versus temperature showing liquid contraction, solidification shrinkage, and solid contraction (a), and pattern allowances wrapped around the finished part geometry (b).*

As molten metal cools from pouring temperature $T_p$ to room temperature $T_o$, it contracts in three distinct stages *(Groover ch. 10; Kalpakjian & Schmid ch. 10)*:

| Contraction stage | Temperature range | Typical magnitude | How foundry compensates |
|---|---|---|---|
| **1. Liquid contraction** | $T_p \to T_L$ | $\sim 0.5\text{ to }2\%$ volumetric | Excess metal head in sprue and riser |
| **2. Solidification contraction** | $T_L \to T_S$ (freezing) | $\sim 2.5\text{ to }7\%$ volumetric (see note on gray CI) | **Riser** feeds liquid metal into freezing zones |
| **3. Solid thermal contraction** | $T_S \to T_o$ (solid cooling) | $\sim 1\text{ to }2.5\%$ linear ($\approx 3\text{ to }7\%$ volumetric) | **Pattern shrinkage allowance** (oversize pattern) |

**Gray cast iron exception:** while most metals (steels, aluminum, copper alloys, white cast iron) shrink sharply during solidification, **gray cast iron** undergoes a slight expansion during eutectic freezing because graphite flakes ($\rho \approx 2.25\text{ g/cm}^3$) precipitate out of denser austenite/liquid ($\rho \approx 7.0\text{ g/cm}^3$) *(Groover ch. 10)*. Consequently, gray cast iron requires little or no risering for thin sections and has the **least solid shrinkage allowance** among common cast metals.

> [!tip] Quick fact
> **Gray cast iron has the least pattern shrinkage allowance** ($\sim 8\text{ to }10\text{ mm/m}$, or $\sim 1/8\text{ in/ft}$) among common cast metals because graphite precipitation expands the metal during freezing. White cast iron, brass, and cast steel shrink much more.

### 3.2 Pattern types and pattern materials

> [!info] Pattern
> A **pattern** is a full-scale replica of the exterior geometry of the part to be cast, modified with dimensional allowances for shrinkage, machining, draft, distortion, and shake, plus **core prints** to seat internal sand cores.
>
> *(Groover ch. 11; Kalpakjian & Schmid ch. 11)*

Common pattern types used in sand molding *(Kalpakjian & Schmid ch. 11; DeGarmo, ch. on casting)*:

| Pattern type | Construction | Typical application |
|---|---|---|
| **Solid (one-piece)** | Single block with flat parting face | Low-quantity simple shapes |
| **Split (two-piece)** | Halved along parting plane with dowel pins | Contoured or cylindrical shapes in small/medium runs |
| **Match-plate** | Cope and drag halves mounted opposite on one plate with gating | High-volume automated machine molding |
| **Cope-and-drag** | Split halves on two separate plates | Large castings molded simultaneously on separate machines |
| **Sweep pattern** | Contoured blade rotated around a central spindle in sand | **Large uniform symmetrical shapes** (bells, kettles, wheels, cylinders) |
| **Skeleton and loose-piece** | Slatted frame filled with sand (skeleton) or sliding projections (loose-piece) | Huge one-off castings or external undercuts |

**Pattern materials:** softwoods and hardwoods (white pine, mahogany, teak—shaped with **saws and chisels** in wood patternmaking) serve small-to-medium runs; **metal patterns** (aluminum, brass, cast iron) cost more initially but resist moisture warping and sand abrasion, so they are used for **large-scale production** *(Groover ch. 11)*.

### 3.3 The five pattern allowances

1. **Shrinkage (contraction) allowance:** applied linearly to every pattern dimension using a shrink rule so the cooled casting matches target size.
2. **Draft (taper) allowance:** taper of **$0.5^\circ$ to $3^\circ$** ($1^\circ\text{–}2^\circ$ typical on vertical walls; steeper on deep pockets and inner walls) added so the pattern lifts cleanly out of the rammed sand without tearing mold walls *(Kalpakjian & Schmid ch. 11)*.
3. **Machining (finishing) allowance:** extra metal stock ($1.5\text{ to }12\text{ mm}$ depending on alloy, casting size, and mold surface roughness) added to faces scheduled for lathe turning, milling, or boring.
4. **Distortion (camber) allowance:** deliberate opposite curvature built into U-shaped, ribbed, or asymmetric thin plates so cooling stresses pull the casting straight.
5. **Shake (rapping) allowance:** slight negative dimensional adjustment on small-to-medium patterns because rapping the pattern laterally to loosen it enlarges the sand cavity slightly.

| Alloy | Typical linear shrinkage allowance ($\text{mm/m}$) | Typical linear shrinkage ($\text{in/ft}$) | Notes |
|---|---|---|---|
| **Gray cast iron** | $8\text{–}10$ ($\sim 1.0\%$) | $1/10\text{–}1/8$ | **Least** among common cast metals |
| **Malleable cast iron** | $10\text{–}13$ | $1/8$ | Cast white, then graphitized by annealing |
| **Aluminum alloys** | $13$ ($\sim 1.3\%$) | $5/32$ | High thermal expansion |
| **Brass / Bronze** | $15\text{–}16$ ($\sim 1.5\text{–}1.6\%$) | $3/16$ | Brasses shrink slightly more than tin bronzes |
| **Magnesium alloys** | $13\text{–}16$ | $5/32\text{–}3/16$ | |
| **Cast steel** | $16\text{–}21$ ($\sim 1.6\text{–}2.1\%$) | $3/16\text{–}1/4$ | **Conflict flagged below**[^cast-steel-shrink] |
| **White cast iron** | $21$ ($\sim 2.1\%$) | $1/4$ | No graphite expansion |

*(Groover ch. 11; Kalpakjian & Schmid ch. 11; DeGarmo, ch. on casting)*

> [!question] Theory check
> **Cast steel pattern shrinkage allowance varies across handbooks.** Starrett and several US shop references state **$1/4\text{ in/ft}$** ($20.8\text{ mm/m}$), older machinists' handbooks list **$3/16\text{ in/ft}$** ($15.6\text{ mm/m}$), and restrained/heavy steel castings drop to **$0.155\text{–}0.19\text{ in/ft}$** when cores oppose contraction. On Philippine board problems, check the casting size and options carefully before locking in $1/4$ vs. $3/16\text{ in/ft}$.[^cast-steel-shrink]

> [!example] Worked Example 5. Pattern dimensioning with machining, shrinkage, and draft allowances
> A gray cast iron flanged bushing has finished machined dimensions: outer diameter $\text{OD} = 200\text{ mm}$, cored bore $\text{ID} = 80\text{ mm}$, and height $H = 120\text{ mm}$. Machining allowance is $3.0\text{ mm}$ per machined surface (applied to OD, bore, top, and bottom faces), linear shrinkage allowance is $10\text{ mm/m}$ ($1.0\%$), and external draft is $1.5^\circ$ added radially outward toward the parting plane over the full height. Find (a) the pre-shrinkage rough casting dimensions, (b) the pattern OD, core-box bore diameter, and pattern height after shrinkage, and (c) the pattern OD at the parting plane after draft. Also compare pattern length for a $24\text{ in}$ finished cast steel bar under $1/4\text{ in/ft}$ vs. $3/16\text{ in/ft}$.
>
> **Basis.** Machining stock is added to external dimensions and subtracted from internal bore diameters before scaling by $(1 + s)$; draft adds material externally so machined wall thickness is never undercut.
>
> **Step 1. Apply $3.0\text{ mm}$ per-face machining allowance**
> $$\text{OD}_{\text{rough}} = 200\text{ mm} + 2(3.0\text{ mm}) = 206.0\text{ mm}$$
> $$\text{ID}_{\text{rough}} = 80\text{ mm} - 2(3.0\text{ mm}) = 74.0\text{ mm}$$
> $$H_{\text{rough}} = 120\text{ mm} + 2(3.0\text{ mm}) = 126.0\text{ mm}$$
>
> **Step 2. Apply $10\text{ mm/m}$ ($0.010$) linear shrinkage allowance**
> $$\text{OD}_{\text{pat,base}} = 206.0(1 + 0.010) = 208.06\text{ mm}$$
> $$\text{ID}_{\text{core}} = 74.0(1 + 0.010) = 74.74\text{ mm}$$
> $$H_{\text{pat}} = 126.0(1 + 0.010) = 127.26\text{ mm}$$
>
> **Step 3. Apply $1.5^\circ$ external draft over $H_{\text{pat}} = 127.26\text{ mm}$**
> $$\Delta\text{OD}_{\text{draft}} = 2 H_{\text{pat}} \tan(1.5^\circ) = 2(127.26\text{ mm})(0.026186) = 6.66\text{ mm}$$
> $$\text{OD}_{\text{pat,parting}} = 208.06 + 6.66 = 214.72\text{ mm}$$
>
> **Step 4. Cast steel bar ($L = 24\text{ in} = 2.0\text{ ft}$) comparison**
> $$L_{\text{Starrett}} = 24\text{ in} + (2.0\text{ ft})(1/4\text{ in/ft}) = 24.500\text{ in}$$
> $$L_{\text{handbook}} = 24\text{ in} + (2.0\text{ ft})(3/16\text{ in/ft}) = 24.375\text{ in}$$
>
> > [!success] Answer
> > Bushing pattern: base $\text{OD} = 208.06\text{ mm}$, parting-plane $\text{OD} = 214.72\text{ mm}$, core diameter $= 74.74\text{ mm}$, height $= 127.26\text{ mm}$. A $24\text{ in}$ cast steel bar uses $24.50\text{ in}$ ($1/4\text{ in/ft}$) or $24.375\text{ in}$ ($3/16\text{ in/ft}$).

---

## 4. Expendable-mold casting processes

### 4.1 Green-sand and dry-sand molding

**Green-sand casting** accounts for the majority of sand castings worldwide ("green" means the mold contains moisture at pouring rather than being oven-dried) *(Groover ch. 11)*. Standard foundry molding sand consists of four ingredients *(DeGarmo, ch. on casting)*:

| Ingredient | Proportion | Role in green sand |
|---|---|---|
| **Silica sand ($\text{SiO}_2$)** | $\sim 85\text{–}90\%$ | Refractory granular base (replaced by zircon, olivine, or chromite for steel/Ti) |
| **Bentonite clay** | $\sim 4\text{–}10\%$ | Sodium or calcium montmorillonite binder activated by water |
| **Flour / paste / sea coal** | $\sim 1\text{–}5\%$ | Organic additives (wood flour, cereal paste, coal dust) for collapsibility and cleaner peel |
| **Water** | $\sim 2\text{–}5\%$ | Hydrates clay platelets to develop green strength |

**Dry-sand molds** use organic binders (linseed oil, resin, core oil) and are oven-baked at $150\text{–}300^\circ\text{C}$ before closing; they eliminate steam defects and gain high strength for large steel and iron castings at higher cost *(Kalpakjian & Schmid ch. 11)*. **Skin-dried molds** dry only the inner cavity wall ($10\text{–}25\text{ mm}$ deep) with torches or radiant heaters. **No-bake (chemically bonded) molds** cure at room temperature via two-part furan, phenolic urethane, or sodium silicate-$\text{CO}_2$ reactions.

### 4.2 Molding sand properties and testing

Foundries test sand mixtures continuously because conflicting requirements must be balanced *(Kalpakjian & Schmid ch. 11; DeGarmo, ch. on casting)*:

| Sand property | Physical meaning | Controlling factors | Standard foundry test |
|---|---|---|---|
| **Permeability** | Ease with which steam and mold gases escape through pores | **High for coarse, rounded, uniform grains**; drops with excess fines, clay, or hard ramming | AFS Permeability meter (air flow time through standard $50.8 \times 50.8\text{ mm}$ specimen) |
| **Green strength** | Ability of moist rammed sand to hold shape during pattern draw and handling | Clay type/content, optimal water ratio, moderate ramming | Universal sand strength machine (compression/shear) |
| **Dry / hot strength** | Strength after moisture evaporates and at molten metal temperatures | Clay/resin binder and silica sinter behavior | Heated compression specimen |
| **Thermal expansion** | Volumetric expansion of silica grains when heated ($\alpha \to \beta$ quartz at $573^\circ\text{C}$) | Silica content vs. low-expansion zircon/olivine; wood flour cushion | **Dilatometer** (high-temperature sand expansion test) |
| **Refractoriness** | Resistance to melting or fusing with hot metal | High $\text{SiO}_2$ purity; low alkali/iron oxide impurities | Sintering / fusion cone test |
| **Collapsibility** | Tendency to break down as casting cools so **hot tears** do not form | Wood flour, cereal paste, resin burnout | Retained strength after heating |

> [!tip] Quick fact
> - Foundry molding sand ingredients: **silica sand, bentonite, flour/paste, and water**.
> - **Permeability** is highest for **coarse, uniform, rounded sand grains** (fines clog pores).
> - A **dilatometer** measures the **thermal expansion** of molding sand.

### 4.3 Cores and chaplet buoyancy

![[d4b-2-expendable-molds.png|480]]
*Shell molding with resin-bonded shells and shot backup (a), investment lost-wax casting tree (b), and net buoyancy force $F_b$ acting on a submerged dry-sand core supported by chaplets (c).*

**Cores** are rigid sand inserts placed inside the mold cavity to form internal holes, passages, or undercuts *(Groover ch. 11)*. Because molten metal is three to five times denser than bonded sand ($\rho_{\text{core}} \approx 1{,}500\text{–}1{,}700\text{ kg/m}^3$ vs. $\rho_{\text{iron}} \approx 7{,}000\text{ kg/m}^3$), the core experiences a strong upward **Archimedes buoyancy force**:

$$F_b = (\rho_{\text{metal}} - \rho_{\text{core}})\,g\,V_{\text{core}}$$

If **core prints** (sockets recessed into the sand mold at the core ends) cannot resist $F_b$ without deflecting the core upward, **chaplets**—small metal spacers made of the same or compatible higher-melting alloy as the casting—are placed between the mold wall and the core so they support the core and fuse into the solidified wall *(Kalpakjian & Schmid ch. 11)*.

> [!example] Worked Example 6. Net upward buoyancy force on a sand core
> A cylindrical dry-sand core ($d = 100\text{ mm}$, $L = 400\text{ mm}$, $\rho_{\text{core}} = 1{,}600\text{ kg/m}^3$) sits horizontally inside a mold poured with molten gray cast iron ($\rho_{\text{iron}} = 7{,}000\text{ kg/m}^3$). Calculate (a) the core volume, (b) the core weight, and (c) the net upward buoyancy force that the core prints and chaplets must resist. *(Adapted from Kalpakjian & Schmid ch. 11)*
>
> **Basis.** Core is completely submerged inside molten metal over the stated $400\text{ mm}$ cavity span; $g = 9.81\text{ m/s}^2$.
>
> **Step 1. Core volume**
> $$V_{\text{core}} = \frac{\pi d^2 L}{4} = \frac{\pi (0.100\text{ m})^2 (0.400\text{ m})}{4} = 3.1416 \times 10^{-3}\text{ m}^3 \quad (3{,}141.6\text{ cm}^3)$$
>
> **Step 2. Core weight**
> $$W_{\text{core}} = \rho_{\text{core}} g V_{\text{core}} = (1{,}600\text{ kg/m}^3)(9.81\text{ m/s}^2)(3.1416 \times 10^{-3}\text{ m}^3) = 49.31\text{ N}$$
>
> **Step 3. Net upward buoyancy force**
> $$F_b = (\rho_{\text{iron}} - \rho_{\text{core}})\,g\,V_{\text{core}} = (7{,}000 - 1{,}600)(9.81)(3.1416 \times 10^{-3}) = 166.42\text{ N} \quad (16.96\text{ kgf})$$
>
> > [!success] Answer
> > $V_{\text{core}} = 3{,}142\text{ cm}^3$; core weight $= 49.3\text{ N}$; net upward buoyancy force $= 166.4\text{ N}$ ($\approx 17.0\text{ kgf}$).

### 4.4 Precision and specialty expendable-mold processes

| Process | Mold material & binder | Pattern material | Key advantages | Typical metals & parts |
|---|---|---|---|---|
| **Green-sand** | Silica sand + bentonite + water | Wood, plastic, or metal (reusable) | Lowest cost, fast setup, wide size range | All ferrous/nonferrous; engine blocks, pump housings |
| **Shell molding** | Fine silica sand + thermosetting phenolic resin cured on heated pattern ($200\text{–}260^\circ\text{C}$) | Heated metal pattern (cast iron/steel) | Smooth surface ($1.2\text{–}3.8\ \mu\text{m}$), tight tolerance, high collapsibility | Camshafts, valve bodies, gear blanks |
| **Vacuum molding (V-process)** | Unbonded dry silica sand held rigid by vacuum ($-0.4\text{ to }-0.6\text{ bar}$) and plastic film | Vented pattern on vacuum box | Zero binder, zero moisture, near-100% sand reuse, zero draft | Bath tubs, machine frames, thin-wall castings |
| **Lost-foam (EPS)** | Unbonded dry sand compacted around foam pattern | Expanded polystyrene (EPS) foam (vaporized by pour) | No parting line, no draft, no separate cores, complex internal passages | Automotive cylinder heads, manifolds, pump housings |
| **Investment (lost-wax)** | Refractory ceramic slurry (zircon/silica) + stucco shell; dewaxed & fired | Injection-molded wax tree (expendable) | Highest dimensional accuracy, zero parting line, thin intricate walls | Turbine blades, aerospace brackets, surgical implants, jewelry |
| **Plaster-mold** | Gypsum ($\text{CaSO}_4 \cdot 2\text{H}_2\text{O}$) + talc/silica slurry, baked | Metal/rubber pattern | Smooth surface finish, slow cooling fills thin walls | **Low-$T_m$ nonferrous only** (Al, Mg, Zn, Cu); tire molds, impellers |
| **Ceramic-mold (Shaw)** | Refractory zircon/alumina/mullite slurry + ethyl silicate binder, fired | Reusable precision pattern | Like plaster mold but withstands ferrous pouring temperatures | Steels, stainless, tool-steel dies, pump impellers |

*(Groover ch. 11; Kalpakjian & Schmid ch. 11; DeGarmo, ch. on casting)*

> [!warning] Plaster vs. ceramic mold temperature limit
> Never specify **plaster-mold casting** for cast iron or steel: gypsum plaster decomposes chemically above $\sim 1{,}200^\circ\text{C}$ and ruins ferrous castings. High-melting alloys require **ceramic-mold** or **investment** shells.

---

## 5. Permanent-mold and centrifugal casting processes

Permanent-mold processes replace expendable sand molds with reusable machined **metal dies** (usually H13 hot-work tool steel, gray cast iron, or graphite). Faster chill against metal walls refines grain size and raises strength, while repeated die reuse cuts per-piece cost at medium-to-high production volumes *(Groover ch. 11; Kalpakjian & Schmid ch. 11)*.

![[d4b-2-permanent-centrifugal.png|480]]
*Hot-chamber versus cold-chamber high-pressure die casting schematics (a), and true centrifugal casting rotational speed $N$ versus bore diameter $D_i$ across standard $G$-factors (b).*

### 5.1 Gravity permanent-mold and slush casting

**Gravity permanent-mold casting** pours molten metal under gravity alone into clamped cast-iron or steel halves coated with refractory wash to control chill rate *(Groover ch. 11)*. When an expendable sand core sits inside a metal mold, the method is called **semi-permanent-mold casting** (used for automotive pistons and cylinder heads).

**Slush casting** pours molten low-melting alloy (**zinc, tin, or lead alloys**) into a split metal mold; once a thin solid shell freezes against the cool die wall after a predetermined dwell time, **the mold is inverted to pour out the remaining liquid core** to leave a **hollow thin-walled casting** *(Kalpakjian & Schmid ch. 11)*. Lamp bases, decorative **ornaments**, toys, and statuettes are common products.[^slush-corthias]

**Squeeze casting (liquid-metal forging)** pours a measured metal charge into an open lower die and closes a hydraulic upper punch at **$50\text{–}140\text{ MPa}$** throughout solidification to suppress gas porosity and yield near-forging properties in aluminum and magnesium suspension parts *(Groover ch. 11)*. **Semi-solid metal (SSM / thixoforming) casting** injects alloy billets heated into the mushy zone with globular primary grains; this lowers shrinkage porosity and extends die life.

> [!tip] Quick fact
> - **Slush casting:** metal is poured into a die cavity and after a set dwell time the mold is **inverted** to drain the remaining liquid to form hollow ornaments and statuettes.
> - **"Metal-mold casting"** is an older board synonym for **die casting** / permanent-mold casting.

### 5.2 High-pressure die casting (hot-chamber vs. cold-chamber)

In **high-pressure die casting**, molten metal is forced into hardened steel dies at **$7\text{ to }350\text{ MPa}$** and held under pressure until frozen *(Groover ch. 11; Kalpakjian & Schmid ch. 11)*:

| Feature | Hot-chamber die casting | Cold-chamber die casting |
|---|---|---|
| **Injection system** | Gooseneck and plunger **submerged inside** the molten holding pot | Unheated horizontal **shot sleeve** filled per cycle by ladle from separate furnace |
| **Cycle speed** | Very fast ($200\text{–}900+$ shots/h) | Slower ($50\text{–}150$ shots/h) |
| **Typical injection pressure** | $7\text{–}35\text{ MPa}$ | $14\text{–}140\text{ MPa}$ (up to $350\text{ MPa}$ for thin walls) |
| **Compatible alloys** | **Zinc, tin, lead**, and specialized magnesium | **Aluminum, magnesium, copper/brass** |
| **Why aluminum is excluded from hot-chamber** | Molten Al ($\ge 660^\circ\text{C}$) rapidly dissolves and attacks submerged steel/iron plunger & gooseneck | Separate sleeve sees brief metal contact per shot, preventing iron pick-up and plunger seizure |

> [!tip] Quick fact
> **Aluminum alloys for pressure die casting must possess considerable fluidity** (typically Al-Si alloys such as A380 or A413 near the 12.6 % Si eutectic) so thin die walls fill completely before freezing against the cold steel die.

### 5.3 Centrifugal casting methods

Centrifugal casting uses rotation of the mold to generate radial acceleration ($a_r = \omega^2 R$) that drives dense liquid metal outward against the mold wall *(Groover ch. 11; Kalpakjian & Schmid ch. 11)*:

1. **True centrifugal casting:** a cylindrical mold rotates around a **horizontal** (or steep vertical) axis while molten metal is poured inside **without a central core**. Centrifugal force pins the metal into a uniform hollow cylinder while lighter slag, oxides, and dross float inward to the bore surface, where they are machined off. Ideal for **cast iron or steel pipes subjected to high pressures**, gun barrels, cylinder liners, and bronze bushings.
2. **Semi-centrifugal casting:** a vertical-axis mold spins at lower speed ($G \approx 10\text{–}20$) with a central sprue feeding radially symmetric parts (gears, spoked wheels, pulleys) so centrifugal pressure improves rim density.
3. **Centrifuging (centrifuge casting):** multiple small asymmetric mold cavities sit around the outer perimeter of a rotating turntable, fed radially outward from a central sprue (dental crowns, jewelry, small turbine vanes).

In true horizontal centrifugal casting, rotational speed $N$ ($\text{rpm}$) is selected via the dimensionless **G-factor** ($G = F_c / W = \omega^2 R / g$), typically **$G = 60\text{ to }80$** for horizontal metal molds (avoiding "raining" of molten metal at the top of the rotation when $G < 1$, and excessive longitudinal hot tearing if $G$ is far too high) *(Groover ch. 11)*:

$$G = \frac{\omega^2 R}{g} = \frac{v^2}{g R}, \qquad N = \frac{30}{\pi} \sqrt{\frac{g G}{R}} = \frac{30}{\pi} \sqrt{\frac{2 g G}{D}}$$

where $R = D/2$ is radius (usually referenced to the inner bore $D_i$ to guarantee sufficient G-force at the free liquid surface), $N$ is in $\text{rpm}$, and $g = 9.81\text{ m/s}^2$ ($32.174\text{ ft/s}^2$).

> [!example] Worked Example 7. True centrifugal casting rotational speed and G-factor gradient
> A cast-iron pressure pipe of outside diameter $D_o = 220\text{ mm}$ and inside diameter $D_i = 180\text{ mm}$ is produced by horizontal true centrifugal casting using a design G-factor of $G = 65$ referenced to the inside bore. Find (a) the required mold rotational speed $N$ in rpm, (b) the inner-wall tangential velocity $v_i$, and (c) the actual G-factor at the outer mold wall $D_o$. *(Adapted from Groover ch. 11)*
>
> **Basis.** Steady rigid-body rotation of liquid metal at mold speed ($g = 9.81\text{ m/s}^2$); horizontal axis.
>
> **Step 1. Rotational speed $N$ at $D_i = 0.180\text{ m}$ ($R_i = 0.090\text{ m}$)**
> $$N = \frac{30}{\pi} \sqrt{\frac{2 g G}{D_i}} = \frac{30}{\pi} \sqrt{\frac{2(9.81\text{ m/s}^2)(65)}{0.180\text{ m}}} = 9.5493 \sqrt{7{,}085.0} = 803.8\text{ rpm}$$
>
> **Step 2. Angular velocity and inner tangential velocity**
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi(803.79)}{60} = 84.17\text{ rad/s}$$
> $$v_i = \omega R_i = (84.17\text{ rad/s})(0.090\text{ m}) = 7.58\text{ m/s}$$
>
> **Step 3. G-factor at the outer mold wall ($R_o = 0.110\text{ m}$)**
> $$G_o = \frac{\omega^2 R_o}{g} = \frac{(84.17\text{ rad/s})^2 (0.110\text{ m})}{9.81\text{ m/s}^2} = 79.44$$
>
> > [!success] Answer
> > (a) $N = 804\text{ rpm}$; (b) $v_i = 7.58\text{ m/s}$; (c) $G_o = 79.4$ at the outer wall.

---

## 6. Melting furnaces and casting quality

![[d4b-2-furnaces-defects.png|480]]
*Cupola furnace charge and reaction zones for gray cast iron (a), and six common casting defects showing geometry and primary cause (b).*

### 6.1 Foundry melting furnaces

| Furnace type | Heat source & charge | Primary foundry application | Key operational notes |
|---|---|---|---|
| **Cupola** | Vertical shaft burning **coke** with **limestone** flux and air blast through **tuyeres** | **Gray cast iron** (and base iron for malleable/ductile) | Continuous tapping, highest tonnage for cast iron; carbon pickup from coke bed |
| **Electric arc (EAF)** | High-current electric arc between three graphite electrodes and metal bath | **Carbon/alloy steels** and high-alloy irons | High superheat capability, refines sulfur/phosphorus under slag; large batches |
| **Induction (coreless / channel)** | Alternating electromagnetic field induces eddy currents directly inside metal | **Steels, ductile iron, copper & aluminum alloys** | Zero combustion contamination, electromagnetic stirring homogenizes alloy, rapid chemistry control |
| **Crucible** | Gas, oil, or electric resistance heating outside a SiC/graphite crucible | **Nonferrous alloys** (Al, brass, bronze, Zn) | Small-to-medium batches, flexible alloy switching |
| **Direct fuel-fired (reverberatory)** | Gas/oil flame sweeps across open hearth above molten pool | Bulk **aluminum** and **copper** melting | High thermal throughput; requires flux cover and degassing against $\text{H}_2$ pickup |

*(Groover ch. 11; Kalpakjian & Schmid ch. 12; DeGarmo, ch. on casting)*

### 6.2 Melt treatment and casting inspection

Molten metal requires melt conditioning before and during pouring *(Kalpakjian & Schmid ch. 12; DeGarmo, ch. on casting)*. **Inoculation** adds small quantities of nucleating agents (such as ferrosilicon $\text{FeSi}$ or $\text{Ca-Si}$ to molten gray cast iron just before pouring, or $\text{Ti-B}$ grain refiners to aluminum) **to modify the microstructure and mechanical properties of the cast metal**. In gray iron, inoculation eliminates hard brittle white-iron chill at thin edges and promotes uniformly distributed Type A graphite flakes.

Adding magnesium ($\text{Mg}$) or cerium ($\text{Ce}$) to low-sulfur molten iron (**nodulizing**) converts flake graphite into spheroidal nodules to produce **ductile (nodular) cast iron** *(see [[Engineering Materials and Corrosion]])*. Bubbling dry argon or nitrogen through molten aluminum strips dissolved hydrogen before pouring (**degassing**), and ceramic foam filters in the runner trap dross and oxide films. For **quality inspection**, an optical emission **spectrometer** provides the fastest complete elemental chemical analysis of steel/iron melt samples (a compositional test rather than an NDT method). Non-destructive testing (NDT) of finished castings uses **visual inspection (VT)**, **liquid penetrant (PT)** for surface cracks, **magnetic particle (MT)** for surface/near-surface flaws in ferromagnetic irons/steels, **ultrasonic (UT)**, and **radiography (RT)** for internal porosity and shrinkage voids.

> [!tip] Quick fact
> - **Inoculation** is used to **modify the microstructure and properties of a cast metal** (refining grain structure and preventing chill).
> - **Spectrometer** = fast chemical element analysis of a steel casting; **chemical analysis is NOT an NDT method** (NDT methods are VT, PT, MT, UT, RT).

### 6.3 Common casting defects

| Defect | Physical appearance | Primary cause | Corrective action |
|---|---|---|---|
| **Misrun** | Incomplete cavity filling; rounded frozen edges | Pouring $T$ too low, low fluidity, slow pour, overly thin section | Raise superheat, widen ingates, vent mold, thicken minimum wall |
| **Cold shut** | Smooth seam where two metal streams met without fusing | Low superheat or split flow path cooling before junction | Improve gating layout, increase pouring rate/temperature |
| **Cold shot** | Solidified metal pellets embedded inside casting | Splashing during turbulent pour freezes droplets before bath rises | Add pouring basin offset, taper sprue, pour smoothly |
| **Shrinkage cavity (pipe)** | Irregular jagged void or surface depression at thick sections | Solidification contraction without liquid feed from riser | Place/enlarge riser at hot spot, add chills, ensure directional solidification |
| **Microporosity** | Fine dispersed voids between dendrite arms | Wide freezing range traps isolated liquid pockets | Use alloys with narrower freezing range or steeper thermal gradient |
| **Hot tear (hot crack)** | Jagged intergranular tear forming near solidus | Mold or rigid core restrains solid contraction while metal is weak | Increase core/mold collapsibility, add fillets, avoid abrupt section changes |
| **Blowholes / pinholes** | Smooth rounded internal or subsurface gas cavities | Low sand permeability, excessive mold moisture, or dissolved gas ($\text{H}_2$) | Lower moisture, use coarser sand, add vents, degas melt |
| **Sand wash / scab** | Rough surface bump or embedded sand grains | High-velocity metal erodes weak mold wall or moisture steam lifts sand layer | Lower gate velocity, increase green strength, dry mold surface |
| **Mold / core shift** | Stepped mismatch along parting line or off-center cored hole | Loose flask alignment pins or core floating due to buoyancy | Tighten flask pins/clamps, seat core prints, add chaplets |

*(Groover ch. 10; Kalpakjian & Schmid ch. 10; DeGarmo, ch. on casting)*

### 6.4 Design guidelines for sound castings

Good casting geometry reduces hot spots, stress concentrations, and molding cost *(Kalpakjian & Schmid ch. 11; DeGarmo, ch. on casting)*:
1. Keep wall thickness uniform wherever functional loads permit and avoid isolated thick **hot spots** (T-junctions and L-junctions can be cored or staggered).
2. Use generous fillets at inside corners to eliminate sharp sand edges (which wash away) and reduce thermal stress concentration (hot tears).
3. Transition section thickness gradually ($15^\circ$ tapers or blended radii) so solidification flows smoothly toward risers.
4. Provide draft ($0.5^\circ\text{–}3^\circ$) on all faces perpendicular to the parting line and locate the parting plane along a flat, largest-cross-section contour.
5. Minimize undercuts and internal cores by redesigning external pockets so green sand pulls cleanly without loose pieces or chaplets.

---

## 7. Self-checks

> [!question]- 1. Why does a pure metal or eutectic alloy typically have higher casting fluidity than a solid-solution alloy at the same superheat?
> > [!success]- Answer
> > Pure metals and eutectic alloys freeze at a single temperature with a smooth **planar solidification front** so an unobstructed liquid core continues to flow. Solid-solution alloys freeze over a wide interval ($T_L - T_S$), growing branching **dendrites (mushy zone)** that interlock and choke off flow early.

> [!question]- 2. A cube and a thin square plate are poured from the same molten alloy in identical green-sand molds with equal total volume $V$. Which solidifies first, and why by Chvorinov's rule?
> > [!success]- Answer
> > The **thin plate** solidifies first. For equal volume $V$, the plate has a much larger surface area $A$ than the cube, giving a smaller casting modulus $M = V/A$ and a shorter solidification time $t_s = C_m (V/A)^2$.

> [!question]- 3. What happens if a vertical sprue is made cylindrical (constant cross-section) instead of tapered downward?
> > [!success]- Answer
> > Gravity accelerates the falling stream ($v = \sqrt{2gh}$), so by continuity ($A v = Q$) the liquid stream narrows below the sprue walls. The resulting low-pressure gap aspirates air and mold gases through the permeable sand into the melt and creates oxide films (*bifilms*) plus gas porosity.

> [!question]- 4. Why does gray cast iron require the smallest pattern shrinkage allowance among common cast metals?
> > [!success]- Answer
> > During eutectic solidification of gray cast iron, low-density **graphite flakes** precipitate inside the iron matrix, producing a volumetric expansion that offsets much of the metal's solidification contraction and reduces net dimensional shrinkage.

> [!question]- 5. A foundry adds extra clay and fine silica flour to green sand to boost green strength, and blowholes immediately appear in the castings. Which property dropped, and what test checks sand thermal expansion?
> > [!success]- Answer
> > **Permeability** dropped because excess clay and fines clogged the pore channels between sand grains; trapped mold steam then formed **blowholes** inside the cavity. Thermal expansion of molding sand is measured using a **dilatometer**.

> [!question]- 6. Why is aluminum die-cast in a cold-chamber machine rather than a hot-chamber machine, and what property must die-casting aluminum alloys possess?
> > [!success]- Answer
> > Molten aluminum ($\ge 660^\circ\text{C}$) rapidly dissolves and attacks the submerged steel/iron gooseneck and plunger of a hot-chamber pot, so aluminum requires a **cold-chamber** machine where metal is ladled into an unheated shot sleeve per cycle. Die-casting aluminum alloys (such as Al-Si near eutectic) must possess **considerable fluidity** to fill thin steel die walls before freezing.

> [!question]- 7. A foundry produces hollow zinc lamp bases without a sand core and high-pressure cast-iron pipes without a central core. Name each casting process.
> > [!success]- Answer
> > Hollow zinc lamp bases/ornaments without a core use **slush casting** (inverting the metal mold after a thin shell freezes). High-pressure cast-iron pipes without a core use **true horizontal centrifugal casting**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Gating velocity, sprue taper, and pouring time (Bernoulli + Continuity)**

**Spot it.** "sprue height", "pouring basin depth", "sprue area", "time to fill mold", "avoid aspiration".

**3-Minute Steps.**
1. Compute total head $h_t = h_{\text{cup}} + h_{\text{sprue}}$ down to the sprue base (or choke).
2. Velocity at depth $h$: $v = \sqrt{2 g h}$ (use $g = 9.81\text{ m/s}^2 = 981\text{ cm/s}^2$, or $32.174\text{ ft/s}^2$).
3. Continuity for taper: $A_1 = A_2 \sqrt{h_2 / h_1}$.
4. Flow rate and fill time: $Q = A_{\text{choke}} v_{\text{choke}}$, then $t_f = V_{\text{cavity}} / Q$.

**Traps and conventions.** Keep units consistent ($\text{cm}$ with $g = 981\text{ cm/s}^2$, or $\text{m}$ with $g = 9.81\text{ m/s}^2$); remember $h_t$ starts at the **top free liquid surface** in the pouring cup (rather than the top of the sprue).

**Sanity check.** $A_1$ at the sprue top is always **larger** than $A_2$ at the sprue base ($A_1 > A_2$); fill time for small/medium sand castings is a few seconds to tens of seconds.

**Pattern 2. Solidification time and riser sizing (Chvorinov's Rule)**

**Spot it.** "solidification time", "Chvorinov", "mold constant", "riser diameter", "$H = D$".

**3-Minute Steps.**
1. Compute casting volume $V_c$ and total heat-transfer area $A_c$; find $M_c = V_c / A_c$.
2. Use $t_s = C_m M^2$ ($n = 2$ unless stated otherwise) to find $C_m$ from a test casting or scale ratios directly: $t_{s,2}/t_{s,1} = (M_2/M_1)^2$.
3. For a riser with $t_{s,r} = k\,t_{s,c}$, set $M_r = \sqrt{k}\,M_c$ (or use $M_r = 1.20\,M_c$ if modulus rule is specified).
4. For an uninsulated $H = D$ cylinder ($M_r = D/6$), set $D = 6 M_r$ (if top face is insulated, $A_r = 1.25\pi D^2$ and $M_r = D/5$, so $D = 5 M_r$).

**Traps and conventions.** Verify whether the riser top/bottom faces transfer heat or are insulated/attached to the casting; check units of $C_m$ ($\text{s/cm}^2$ vs. $\text{min/in}^2$).

**Sanity check.** For equal volume, $t_{s,\text{plate}} < t_{s,\text{cube}} < t_{s,\text{cylinder}} < t_{s,\text{sphere}}$.

**Pattern 3. Pattern allowances and core buoyancy**

**Spot it.** "pattern dimension", "shrinkage allowance", "machining allowance", "draft", "buoyancy on core".

**3-Minute Steps.**
1. Add external machining stock (and **subtract** internal bore machining stock from core diameter) before shrinkage.
2. Multiply by $(1 + s)$ (where $s$ is linear shrinkage fraction, e.g., $10\text{ mm/m} = 0.010$) or add $(L_{\text{ft}}) \times (\text{in/ft})$.
3. Add external draft $2 H \tan\theta$ at the parting plane if asked.
4. Core buoyancy: $F_b = (\rho_{\text{metal}} - \rho_{\text{core}})\,g\,V_{\text{core}}$.

**Traps and conventions.** Gray cast iron has the **least** shrinkage allowance ($\sim 10\text{ mm/m}$ or $1/8\text{ in/ft}$); cast steel has a handbook split between **$1/4\text{ in/ft}$** (Starrett) and **$3/16\text{ in/ft}$** (older handbooks).

**Sanity check.** Finished machined OD < rough casting OD < pattern OD; core diameter is **smaller** than the finished bored ID so machining cleans the hole.

**Pattern 4. True centrifugal casting speed ($N$ from $G$-factor)**

**Spot it.** "centrifugal casting", "G-factor", "pipe", "rpm".

**3-Minute Steps.**
1. Identify whether $G$ is referenced to inside bore $D_i$ (conservative standard) or $D_o$.
2. Convert $D$ to meters (or feet) and apply $N = \frac{30}{\pi}\sqrt{\frac{2 g G}{D}}$.

**Traps and conventions.** Using $D_i$ in meters with $g = 9.81\text{ m/s}^2$ avoids $\text{mm}$ vs. $\text{m}$ errors by a factor of $\sqrt{1000} \approx 31.6$.

**Sanity check.** Typical horizontal pipe speeds lie between $300$ and $1{,}200\text{ rpm}$ ($G \approx 60\text{–}80$).

**Pattern 5. High-frequency recognition items (board MCQ rapid lookup)**

| Question asks | Direct board answer |
|---|---|
| Most widely used cast material; least shrinkage allowance | **Gray cast iron** |
| Primary forming process (not a machining process) | **Casting** |
| Raw ingredients of foundry molding sand | **Silica sand, bentonite, flour/paste, and water** |
| Top half vs. bottom half of molding flask | **Cope** (top); **Drag** (bottom) |
| Vertical channel below pouring basin; shrinkage feeder | **Sprue** (downgate); **Riser** |
| Property measured by a **dilatometer** | **Thermal expansion** of molding sand |
| Sand grain shape/size giving high **permeability** | **Coarse** (and rounded, uniform) grains |
| Pattern for uniform symmetrical shapes (bells, cylinders) | **Sweep pattern** |
| Pattern type for large-scale production | **Metal pattern** (or match-plate) |
| Wood patternmaking hand tools | **Saws and chisels** |
| Hollow ornaments/statuettes; die inverted after set time | **Slush casting** (or pressed/Corthias casting) |
| Other term for die casting; required Al property for die casting | **Metal-mold casting**; **considerable fluidity** |
| Pipes subjected to high pressures | **Centrifugal casting** |
| Purpose of **inoculation** in cast metal | **Modify microstructure and mechanical properties** |
| Fast elemental chemical analyzer; non-NDT test | **Spectrometer**; **chemical analysis** is not NDT |

---

## Appendix A. Formula sheet

**Melting energy and superheat**

$$H = \rho V \left[ c_s (T_m - T_o) + H_f + c_l (T_p - T_m) \right] \qquad \Delta T_s = T_p - T_m$$

Symbols: $H$ total heat ($\text{kJ}$), $\rho$ density ($\text{kg/m}^3$), $V$ volume ($\text{m}^3$), $c_s, c_l$ specific heats ($\text{kJ/(kg}\cdot\text{K)}$), $H_f$ heat of fusion ($\text{kJ/kg}$), $T_o, T_m, T_p$ ambient, melting, and pouring temperatures (${}^\circ\text{C}$ or $\text{K}$).

**Chvorinov's rule and riser modulus**

$$t_s = C_m \left(\frac{V}{A}\right)^n = C_m M^n \qquad (n \approx 2) \qquad M = \frac{V}{A}$$

$$M_{\text{sphere}} = \frac{r}{3} = \frac{D}{6} \qquad M_{\text{cube}} = \frac{s}{6} \qquad M_{\text{cyl (H=D, all faces)}} = \frac{D}{6} \qquad M_{\text{riser}} \ge 1.20\,M_{\text{casting}}$$

Symbols: $t_s$ solidification time ($\text{s}$ or $\text{min}$), $C_m$ mold constant ($\text{s/cm}^2$ or $\text{min/in}^2$), $M$ modulus ($\text{cm}$ or $\text{in}$).

**Gating hydraulics (Bernoulli + Continuity)**

$$v = \sqrt{2 g h} \qquad Q = A_1 v_1 = A_2 v_2 \qquad A_1 = A_2 \sqrt{\frac{h_2}{h_1}} \qquad t_f = \frac{V_{\text{cavity}}}{Q} \qquad Re = \frac{\rho v d}{\mu}$$

Symbols: $h$ vertical head from free surface ($\text{m}$ or $\text{cm}$), $g = 9.81\text{ m/s}^2 = 981\text{ cm/s}^2 = 32.174\text{ ft/s}^2$, $Q$ flow rate ($\text{cm}^3\text{/s}$), $t_f$ mold filling time ($\text{s}$).

**Pattern dimensions and core buoyancy**

$$L_{\text{pattern}} = L_{\text{rough}}(1 + s) \qquad \Delta\text{OD}_{\text{draft}} = 2 H \tan\theta \qquad F_b = (\rho_{\text{metal}} - \rho_{\text{core}})\,g\,V_{\text{core}}$$

Symbols: $s$ linear shrinkage allowance ($\text{mm/mm}$), $\theta$ draft angle (deg), $F_b$ net upward core buoyancy ($\text{N}$).

**True centrifugal casting**

$$G = \frac{\omega^2 R}{g} = \frac{v^2}{g R} \qquad N = \frac{30}{\pi} \sqrt{\frac{g G}{R}} = \frac{30}{\pi} \sqrt{\frac{2 g G}{D}}$$

Symbols: $G$ dimensionless centrifugal ratio (typically $60\text{–}80$ horizontal), $\omega$ angular speed ($\text{rad/s}$), $N$ speed ($\text{rpm}$), $D = 2R$ inner bore diameter ($\text{m}$ or $\text{ft}$).

---

## Appendix B. Board traps

1. **Cast steel shrinkage allowance split.** Starrett cites $1/4\text{ in/ft}$, older machinist handbooks cite $3/16\text{ in/ft}$, and restrained steel castings use $0.155\text{–}0.19\text{ in/ft}$; check which convention matches the options.[^cast-steel-shrink]
2. **Gray cast iron shrinks least, not most.** Graphite precipitation expands the solidifying eutectic, giving gray iron the smallest pattern shrinkage ($\sim 10\text{ mm/m}$), whereas white cast iron and cast steel shrink near $20\text{ mm/m}$.
3. **Core diameter shrinks in reverse during machining allowance.** Subtract machining allowance from the finished bore ID before scaling by $(1+s)$ so enough wall remains to bore out to finished size.
4. **Sprue taper is wider at the top ($A_1 > A_2$).** A downward-widening or cylindrical sprue pulls away from the falling stream and aspirates air into the melt.
5. **Metallostatic head $h_t$ starts at the pouring-cup liquid surface** rather than at the top mouth of the sprue.
6. **Chvorinov's exponent $n = 2$** is the board default; do not confuse modulus $M = V/A$ (length) with $M^2$ (area) inside the formula.
7. **Uninsulated vs. insulated riser modulus.** A $D = H$ cylinder cooling on all six/three faces has $M = D/6$; only an insulated-top cylinder (or $H = D$ neglecting base heat loss) rises toward $D/5$ or $D/4$.
8. **Aluminum is never cast in a hot-chamber die-casting machine.** Molten Al attacks the submerged steel gooseneck; use cold-chamber die casting for Al, Mg, and Cu alloys.
9. **Plaster-mold casting is strictly for low-melting nonferrous alloys.** Pouring steel or cast iron into gypsum plaster decomposes the mold.
10. **Dilatometer tests thermal expansion**; permeability, moisture, and grain fineness use separate tests.
11. **Permeability increases with coarse, rounded grains**; adding clay or fine flour lowers permeability and causes blowholes if steam cannot escape.
12. **Chemical analysis (spectrometer) is compositional testing rather than NDT.** Standard NDT methods for castings are VT, PT, MT, UT, and RT.
13. **Casting is a primary forming/shaping process** rather than a machining (material-removal) process.
14. **Hollow ornaments can cite slush casting or pressed (Corthias) casting.** Both drain or displace excess liquid metal after a solid skin freezes against the metal mold.[^slush-corthias]

---

## Appendix C. Source index

Sources are the three standard manufacturing textbooks cited by chapter only; page numbers were not checked against physical copies.

| Source | Chapters | Pack section |
|---|---|---|
| Groover, *Fundamentals of Modern Manufacturing* | ch. 10 (Fundamentals of Metal Casting) | 1, 2, 3.1, 6.3 |
| Groover, *Fundamentals of Modern Manufacturing* | ch. 11 (Metal Casting Processes) | 3.2–3.3, 4, 5, 6.1–6.4 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | ch. 10 (Fundamentals of Metal Casting) | 1, 2.2, 3.1, 6.3 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | ch. 11 (Metal-Casting Processes and Equipment) | 2.1, 2.3, 3.2–3.3, 4, 5, 6.4 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | ch. 12 (Metal Casting: Design, Materials, and Economics) | 1, 6.1–6.4 |
| DeGarmo, Black & Kohser, *Materials and Processes in Manufacturing* | Casting fundamentals, expendable-mold & multiple-use-mold chapters | 1 to 6 |

Every calculated result in Worked Examples 1 to 7 was verified in Python.

[^cast-steel-shrink]: Published patternmaking references disagree on standard cast-steel pattern shrinkage allowance: Starrett's *Book for Student Machinists* lists **$1/4\text{ in/ft}$** ($20.8\text{ mm/m}$), older machinists' handbooks list **$3/16\text{ in/ft}$** ($15.6\text{ mm/m}$), and restrained or large steel castings use size-graded allowances of **$0.25$, $0.19$, and $0.155\text{ in/ft}$** depending on casting length and core restraint.
[^slush-corthias]: Standard casting texts (*Kalpakjian & Schmid ch. 11*; *DeGarmo*) describe **slush casting** (inverting a split metal mold after shell freezing) for hollow ornaments, lamp bases, and statuettes, whereas older European/Philippine board reviewers also term hollow open-mold ornament forming **pressed (Corthias) casting** (inserting a plunger to displace excess liquid metal upward before draining).
