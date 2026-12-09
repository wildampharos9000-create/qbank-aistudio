---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Boilers & steam generators"
subtopic:
  - Draft (draught) systems
  - Natural and mechanical draft
  - Chimneys and stacks
  - Chimney sizing
concepts:
  - Draft and draft loss
  - Breeching and baffles
  - Natural, forced, induced and balanced draft
  - Resistances in the air and gas path
  - Chimney and stack; functions
  - Draft head in millimetres of water
  - Theoretical and actual gas velocity
  - Chimney height and diameter
  - Effect of altitude and gas temperature on draft
  - Fan power for draft
  - Condition for maximum discharge; chimney efficiency
  - Gas loop; functions; flue gas cleaning equipment
  - Required and available draft; draft loss by friction
  - Fan work; total and static air horsepower; fan efficiencies
  - Available draft per 30 m of chimney height
sources:
  - "Agulan, Lesson 2.3 Draft System (28 slides): slides 1-11, 21-23, 26-28"
  - "Agulan, Lesson 2.0 Problem Solving handout: pp. 13-14 (draught), pp. 16-17 (problems 16-17)"
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Ch. 16 Chimney: pp. 595-596"
  - "Mallare, 02.5_Steam Power Plant Cont. v1.1: slides 60-73"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 9 Gas Loop: pp. 481-484"
  - "ALCO, PIPE ALCO Book, Chimney Nos. 3 to 9 (PDF pp. 114 to 116, printed pp. 220 to 225)"
  - "Labra, Power Plant Engineering Reviewer: pp. 45, 51, 61"
  - "PIPE Reviewer, Day 7 Lesson (Boiler, Chimney, Variable Load): pp. 25-29"
status: unread
board-subject: PIPE
tags:
  - Boilers-and-steam-generators
semester: 4th Year - 1st Semester
needs:
  - "[[Combustion and Flue Gas Analysis]]"
  - "[[Fans and Blowers]]"
---

# Draft Systems and Chimneys

> [!abstract] Overview
> - **Draft and flow resistance:** what draft is inside a real boiler, how breeching and baffles guide flue gas, and what resistances oppose flow.
> - **Types of draft:** natural draft (chimney alone) and mechanical draft (forced, induced, balanced), with the furnace pressure and hardware trade-offs of each.
> - **Chimneys and stacks:** masonry versus steel plate construction, heat-retention trade-offs, and the two functions of a stack.
> - **The chimney calculation chain:** ideal-gas densities, hydrostatic draft head in mm of water, velocity coefficient $C_v$, volume flow, stack height and top diameter.
> - **Draft fans and thermal limits:** how heat recovery reduces natural draft, fan power sizing in SI units, altitude scaling, maximum discharge temperature and chimney efficiency.
> - **The gas loop:** gas-cleaning separators, draft nomenclature, friction draft loss, fan work, air horsepower in gravitational units, and available draft per 30 m of chimney.
> - **Worked examples and 3-minute guide:** thirteen Python-verified board problems (Agulan, Mallare, Capote & Mandawe, ALCO) plus a calculator-ready board-exam solving guide.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.3 Draft System* (NEUST ME 414, 28 slides) and pages 13 to 14 and problems 16 to 17 of the *Lesson 2.0 Problem Solving* handout (cited as L2.0 PS); Capote & Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 16 *Chimney*, pp. 595 to 596 (cited as Capote & Mandawe IPE); Engr. Darren Efren D.C. Mallare, *02.5 Steam Power Plant Cont. v1.1*, slides 60 to 73 (cited as Mallare Deck 2.5); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 9 *Gas Loop*, pp. 481 to 484 (cited as Capote & Mandawe); ALCO, *PIPE ALCO Book*, Chimney Nos. 3 to 9, printed pp. 220 to 225 (cited as ALCO); Labra, *Power Plant Engineering Reviewer*, pp. 45, 51 and 61 (cited as Labra); *PIPE Reviewer Day 7 Lesson*, pp. 25 to 29 (cited as PIPE Day 7). Fan construction and fan laws live in [[Fans and Blowers]], and flue gas chemistry and treatment live in [[Combustion and Flue Gas Analysis]].

**How to read this pack.** Sections 1 to 3 establish the physical layout of the furnace, ductwork and stack. Section 4 builds one continuous calculation chain from air and gas densities to chimney height and top diameter; pay close attention to the unit conversion in Section 4.2. Section 5 pairs the chimney with draft fans and quantifies altitude and temperature effects. Section 6 covers the gas loop chapter of Capote & Mandawe in its gravitational kilogram-force units.

**Assumed background.** Ideal-gas density $\rho = P/(RT)$; hydrostatic pressure $\Delta P = \rho g h$; air-fuel ratio $\text{A/F}$, flue gas mass balance, and gravimetric versus volumetric molecular weight from [[Combustion and Flue Gas Analysis]]; static head, velocity head, air power $Q\,\Delta P$, and fan efficiencies from [[Fans and Blowers]].

## 1. Draft

Inside an operating steam generator, fuel burns in a walled furnace surrounded by dense banks of steel water tubes, firebrick baffles, superheater coils, an economizer and an air preheater. Fresh combustion air will not push itself through a thick fuel bed or burner register, and hot flue gas will not wind through hundreds of metres of tubes and sheet-metal ductwork on its own. Without a continuous pressure drop pulling or pushing gas from the air intake to the chimney top, oxygen starves the flame, unburned fuel and carbon monoxide back up into the boiler house, and steam output drops.

> [!info] Draft (draught)
> **Draft** is the difference in pressure between the combustion products inside the boiler furnace and the cold air outside. For a chimney, it equals the pressure difference between a column of outside air and an equal-height column of hot flue gas inside the chimney *(Agulan L2.3, slide 4)*. More generally, draft is the pressure difference between two points that drives air and flue gas through the boiler setting *(Agulan L2.0 PS, p. 13)*.

> [!info] Draft loss
> **Draft loss** is the pressure drop consumed by fluid friction, turns and obstructions between two points in the air and gas path *(Agulan L2.3, slide 4)*. Total available draft must equal the sum of all draft losses along the path plus the exit velocity head at the chimney top.

Two structural duct components appear repeatedly in boiler gas-path problems:

> [!info] Breeching and baffles
> **Breeching** is the enclosed metal or masonry duct that connects the boiler gas outlet to the base of the chimney *(Labra, p. 45)*. **Baffles** are refractory or steel partition walls inside the boiler passes that direct the hot flue gases across the water tubes for effective heat transfer *(Labra, p. 45)*.

**Necessity of draft** *(Agulan L2.3, slide 5)*:

1. To force enough air through the fuel bed or burner register for complete combustion of the fuel.
2. To draw the hot flue gases out of the combustion chamber and across the heating surfaces.
3. To discharge the products of combustion to the atmosphere after heat recovery in the superheater, economizer and air preheater.

![[9.6-01-draft-system-gas-path.webp|550]]
*Draft system gas path: the FD fan supplies air through the air preheater to the furnace; flue gas exits through the air preheater and electrostatic precipitator and is drawn by the ID fan into the chimney. Agulan L2.3, slide 6.*

**Resistances to the flow of air and flue gas** *(Agulan L2.3, slide 11)*. The draft system must overcome eleven main resistances:

| | |
|---|---|
| 1. Ducts and breeching | 7. Control dampers |
| 2. Stacks and chimney walls | 8. Air preheater |
| 3. Boiler tube passages | 9. Economizer |
| 4. Baffles | 10. Soot and ash buildup in gas passages |
| 5. Fuel beds and grates | 11. The required firing rate (combustion rate) |
| 6. Type of boiler and its setting | |

Flow resistance grows roughly with the square of gas velocity ($\Delta P_f \propto V^2$). Doubling the steam load roughly quadruples the required draft. At the same time, every heat-recovery surface added to the back pass (economizer, air preheater) adds tube-bank friction while cooling the flue gas, which weakens buoyancy. Those two effects explain why large modern boilers rely on mechanical fans rather than a chimney alone.

> [!tip] Quick fact
> - **Breeching** connects the boiler outlet to the chimney base; **baffles** steer flue gas across the tube banks *(Labra, p. 45)*.
> - Draft loss scales approximately with the square of gas velocity, so required draft rises steeply at high boiler load.

## 2. Types of draft

A small packaged or fire-tube boiler with short gas passages can move its own flue gas using nothing more than a tall vertical chimney filled with hot, buoyant exhaust. Once a utility boiler adds deep water-tube banks, an economizer, an air preheater and a dust collector, the total resistance reaches tens of centimetres of water, far beyond what any practical masonry tower can pull. Engineers then bolt centrifugal or axial fans into the ductwork at the air intake, at the stack base, or at both ends.

> [!info] Natural draft
> **Natural draft** is draft produced by the chimney alone. Because the hot flue gas inside the chimney is less dense than the cooler ambient air outside, the heavier outside air column creates a higher hydrostatic pressure at the base and pushes air through the furnace and up the chimney *(Agulan L2.3, slide 7; Mallare Deck 2.5, slide 61)*.

![[9.6-02-natural-draft-chimney.webp|650]]
*Natural draft: atmospheric air enters at grate level, passes through the boiler, economizer and air preheater, and rises through a chimney of height $H$ from base pressure $P_1$ to exit pressure $P_2$. Mallare Deck 2.5, slide 61.*

Natural draft has strict practical limits. Its magnitude fluctuates with ambient weather, flue gas temperature and chimney height, and operators can throttle it only with dampers. Because modern utility boilers pack high heat-transfer rates and deep heat-recovery banks, natural draft is confined to small boilers *(Agulan L2.0 PS, p. 13; Mallare Deck 2.5, slide 61)*.

> [!info] Mechanical (artificial) draft
> **Mechanical draft** is draft produced by fans, blowers, or steam and air jets *(Agulan L2.3, slide 7)*. It operates independently of outside air temperature and chimney height, making it more economical and far easier to control for medium and large boilers *(Agulan L2.0 PS, p. 13)*.

| Draft type | Equipment and placement | Furnace pressure | Engineering trade-offs |
|---|---|---|---|
| **Forced draft (FD)** | FD fan at the boiler base pushes ambient air through the air preheater and into the furnace; dampers regulate airflow | Above atmospheric *(Agulan L2.3, slide 8)* | Fan handles clean, cold, dense air, so it is compact and wears slowly; however, positive furnace pressure pushes hot flame and CO outward through any inspection door or casing leak |
| **Induced draft (ID)** | ID fan near the chimney base pulls flue gas out of the boiler passes; steam jets in locomotive smokeboxes work on the same principle | Below atmospheric *(Agulan L2.3, slide 9)* | Furnace suction prevents flame blowback; however, the fan handles hot, expanded, ash-laden gas, so it requires a larger impeller, higher shaft power and abrasion-resistant blades |
| **Balanced draft** | FD fan overcomes air-duct and fuel-bed resistance; ID fan overcomes boiler-pass, economizer, air-heater, and dust-collector resistance | Slightly below atmospheric, about $-1$ to $-5\ \text{mm H}_2\text{O}$[^balanced] | Standard for large utility boilers; keeps casing leaks inward for operator safety while limiting cold-air infiltration that would chill the furnace |

*(Agulan L2.3, slides 7 to 10; Agulan L2.0 PS, pp. 13 to 14; Mallare Deck 2.5, slide 62)*

![[9.6-03-forced-draught-system.webp|600]]
*Forced draught system: a blower at the air inlet pushes ambient air under the grate. Mallare Deck 2.5, slide 62.*

![[9.6-04-induced-draught-system.webp|600]]
*Induced draught system: an ID blower placed between the air preheater and the stack draws flue gas through the boiler. Mallare Deck 2.5, slide 62.*

![[9.6-05-balanced-draught-system.webp|600]]
*Balanced draught system: an FD blower supplies air at the inlet while an ID blower draws gas before the stack. Mallare Deck 2.5, slide 62.*

Even in a mechanical-draft plant, the tall stack still generates some natural draft. In an induced-draft installation, the stack covers low-load draft requirements while the ID fan handles full-load resistance *(Agulan L2.3, slide 9)*.

> [!tip] Quick fact
> - Furnace gauge pressure by system: **forced draft** is positive (above atmospheric), **induced draft** is negative (below atmospheric), and **balanced draft** is held slightly negative at $-1$ to $-5\ \text{mm H}_2\text{O}$ so leaks draw room air inward instead of venting flame and CO.
> - An ID fan is physically larger and consumes more power than an FD fan for the same boiler because hot flue gas has a much larger specific volume than cold ambient air.

## 3. Chimneys and stacks

Walk outside any coal- or oil-fired power station and the tallest structure on the site is the tapering reinforced-concrete chimney (often 60 m to 200 m high with an internal acid-resistant brick flue liner) or a cylindrical bolted steel stack standing above a smaller industrial boiler house. These vertical shafts are exposed to high wind loads outside and hot, sulfur-bearing corrosive flue gas inside. Material choice directly affects both corrosion life and thermal draft: a thick brick or concrete wall insulates the rising gas so it stays hot and buoyant, whereas a thin unlined steel plate stack radiates heat rapidly to the outside air and loses draft faster along its height.

> [!info] Chimney and stack
> A **chimney** is a vertical gas passage constructed of **brick or concrete** to expel flue gases and produce natural draft. A **stack** is the name given to a chimney constructed of **steel plates** *(Agulan L2.3, slide 21; Mallare Deck 2.5, slide 63; Capote & Mandawe IPE, p. 595; PIPE Day 7, p. 25)*. Together, chimneys and stacks convey smoke or flue gas to an elevation above surrounding buildings and terrain *(Agulan L2.3, slide 21)*.

**Two functions of a chimney** *(Agulan L2.3, slide 23; Capote & Mandawe IPE, p. 595; PIPE Day 7, p. 26)*:

1. To dispose of the flue gases at a suitable height so ground-level air pollution does not occur in the vicinity.
2. To produce the natural draft required for the flow of air and combustion gases.

![[9.6-06-power-plant-chimneys.webp|550]]
*Chimneys of a coal-fired power station discharging flue gas well above surrounding structures. Agulan L2.3, slide 22.*

In a mechanical-draft power plant, environmental dispersion sets the minimum stack height so sulfur dioxide and particulates dilute before reaching ground level; whatever natural draft that tall column produces reduces the electrical power drawn by the ID fan.

![[9.6-08-tall-chimney.webp|300]]
*A tall reinforced-concrete power station chimney. Mallare Deck 2.5, slide 63.*

> [!tip] Quick fact
> - **Chimney** = brick or concrete construction (better heat retention, $k = 2.7$ in Capote's $D_{30}$ formula). **Stack** = steel plate construction (higher heat loss through thin walls, $k = 2.4$).
> - The two board-tested functions of a chimney are **flue gas dispersion at height** and **natural draft production**.

## 4. The chimney calculation

Before writing a single formula, picture the chimney and the outside atmosphere as two legs of a giant vertical U-tube of height $H$, both open to the same atmospheric pressure $P_{\text{top}}$ at the chimney exit. The outside leg is filled with cold, dense ambient air ($\rho_a$), so its weight produces a hydrostatic pressure $P_1 = P_{\text{top}} + \rho_a g H$ at grate level. The inside leg is filled with hot, light flue gas ($\rho_g$). That lighter column exerts a lower base pressure $P_2 = P_{\text{top}} + \rho_g g H$. Because $P_1 > P_2$, the outside atmosphere continuously pushes fresh air into the furnace base and forces hot gas up the stack. Every formula in this section is a direct translation of that hydrostatic imbalance and mass conservation.

![[9.6-07-stack-pressure-columns.webp|280]]
*Flue gas stack pressure columns: the outside air column from $P_a$ down to $P_1$ is heavier than the hot gas column inside from $P_a$ down to $P_2$, so $P_1 > P_2$ pushes air into the base. Agulan L2.3, slide 26.*

### 4.1 Densities

> [!info] Densities of air and flue gas
> Both densities come from the ideal-gas equation evaluated at the local barometric pressure and absolute temperatures *(Capote & Mandawe IPE, p. 595; Mallare Deck 2.5, slide 65)*:
>
> Formula: $\rho_a = \dfrac{P}{R_a T_a}$; $\quad \rho_g = \dfrac{P}{R_g T_g}$[^rg-misprint]
>
> Units: $\rho$ in $\text{kg/m}^3$ with $P$ in $\text{kPa}$, $R$ in $\text{kJ/(kg}\cdot\text{K)}$, and $T$ in $\text{K}$.
>
> Gas constant from molecular weight $M$: $R_g = \dfrac{8.314}{M}\ \text{kJ/(kg}\cdot\text{K)}$ (in English units, $R_g = \dfrac{1545}{M}\ \text{ft}\cdot\text{lbf/(lbm}\cdot{}^\circ\text{R)}$) *(PIPE Day 7, p. 28)*. When neither $R_g$ nor a gas analysis is given, use the air value $R_a = 0.287\ \text{kJ/(kg}\cdot\text{K)}$; actual flue gas falls near $0.27$ to $0.29\ \text{kJ/(kg}\cdot\text{K)}$ depending on $\text{CO}_2$ and $\text{H}_2\text{O}$ content.

Both densities use the same barometric pressure $P$ because the static draft inside the stack is only a few hundred pascals, well under $0.5\ \%$ of atmospheric pressure. When a problem gives both entering and leaving stack temperatures, use their arithmetic mean $T_g = (T_{g,\text{in}} + T_{g,\text{out}})/2$ *(Labra, p. 61; ALCO Nos. 5 and 6)*.

> [!tip] Quick fact
> - Always convert temperatures to **Kelvin** ($T\ (\text{K}) = t\ ({}^\circ\text{C}) + 273$ or $+273.15$) and use the **same local barometric pressure** $P$ for both $\rho_a$ and $\rho_g$.
> - Gravimetric analysis (by mass): $1/M = \sum w_i/M_i$. Volumetric analysis (by mole): $M = \sum y_i M_i$ (see [[Combustion and Flue Gas Analysis]]).

### 4.2 Draft head

> [!info] Draft head
> **Theoretical draft head** is the weight difference per unit cross-sectional area between a column of outside air and a column of hot flue gas of chimney height $H$ *(Capote & Mandawe IPE, p. 596; Mallare Deck 2.5, slide 65)*:
>
> Formula: $h_w = (\rho_a - \rho_g)H$
>
> Units: with $\rho$ in $\text{kg/m}^3$ and $H$ in $\text{m}$, $h_w$ has units of $\text{kg/m}^2$ ($\text{kgf/m}^2$), which equals the draft in **millimetres of water** because a $1\ \text{mm}$ column of water weighs $1\ \text{kgf/m}^2$. In SI pascals, $\Delta P = (\rho_a - \rho_g)gH = 9.81\,h_w$.
>
> Example: $\rho_a - \rho_g = 0.54\ \text{kg/m}^3$ and $H = 30\ \text{m}$ give $h_w = 16.2\ \text{mm H}_2\text{O}$, or $159\ \text{Pa}$.

Two unit systems appear side by side in Philippine board problems. In SI, the base pressure difference is $\Delta P = (\rho_a - \rho_g)gH$ in $\text{Pa}$ (or $0.00981(\rho_a - \rho_g)H$ in $\text{kPa}$). In the gravitational engineering system, dropping $g$ gives $\text{kgf/m}^2$, which is numerically identical to $\text{mm H}_2\text{O}$. Therefore **$(\rho_a - \rho_g)H$ is already in millimetres of water**; multiplying that product by $9.81$ converts it to pascals.

In a real stack, part of the theoretical draft $h_w$ is lost to internal chimney friction $h_f$, leaving the actual (available) draft $h_a$ for the furnace and boiler passes *(PIPE Day 7, p. 27)*:

$$h_w = h_a + h_f$$

| Draft unit in stem | Where it appears | Conversion to $h_w$ in $\text{mm H}_2\text{O}$ ($\text{kg/m}^2$) |
|---|---|---|
| $\text{kPa}$ | ALCO Chimney Nos. 5, 6, 8 | $\Delta P = 0.00981\,(\rho_a - \rho_g)H$, since $1\ \text{mm H}_2\text{O} = 0.00981\ \text{kPa}$ |
| $\text{cm H}_2\text{O}$ | ALCO Nos. 7, 8; PIPE Day 7 | $1\ \text{cm H}_2\text{O} = 10\ \text{mm H}_2\text{O} = 10\ \text{kg/m}^2$ |
| Gauge-fluid height $h$ | ALCO No. 9 | $h_w = h\,\rho_{\text{fluid}}$ (e.g., $0.02286\ \text{m} \times 994.78\ \text{kg/m}^3 = 22.74\ \text{kg/m}^2$) |

When $P = 101.325\ \text{kPa}$ and $R_g = R_a = 0.287\ \text{kJ/(kg}\cdot\text{K)}$, substituting $\rho = P/(RT)$ yields the sea-level temperature shortcut *(Mallare Deck 2.5, slide 64)*:

$$h_w = \frac{P}{R}\left(\frac{1}{T_a} - \frac{1}{T_g}\right)H = 353\,H\left(\frac{1}{T_a} - \frac{1}{T_g}\right)\ \text{mm H}_2\text{O}$$

because $101{,}325/287 = 353$. When accounting for $(m+1)\ \text{kg}$ of flue gas per $m\ \text{kg}$ of air (the fuel mass adds $1\ \text{kg}$ of gas per $m\ \text{kg}$ of air), the refined form is $h_w = 353\,H\left[\dfrac{1}{T_a} - \dfrac{m+1}{m}\cdot\dfrac{1}{T_g}\right]$.

To find gas velocity, convert the water-column draft $h_w$ into an equivalent **column of hot flue gas** $h_g$ (metres of flue gas):

$$h_g = \frac{h_w}{\rho_g} = H\left(\frac{\rho_a}{\rho_g} - 1\right)\ \text{m of gas}$$

![[draft-chimney-buoyancy-taper.webp|700]]
*Natural draft hydrostatic balance and tapering chimney geometry: the heavier outside air column ($P_1$) drives flow through the furnace and breeching against the lighter hot gas column ($P_2$), while the narrowest top diameter $D_{\text{top}}$ governs velocity sizing. Drawn for this pack.*

> [!tip] Quick fact
> - $(\rho_a - \rho_g)H$ gives $\text{mm H}_2\text{O}$ ($\text{kg/m}^2$) directly; multiplying by $9.81$ gives $\text{Pa}$ and multiplying by $0.00981$ gives $\text{kPa}$.
> - Theoretical draft splits into available draft plus friction loss: $h_w = h_a + h_f$ *(PIPE Day 7, p. 27)*. If friction is $15\ \%$ of theoretical draft, then $h_w = h_a / 0.85$.

> [!example] Worked Example A4. Stack height when the economizer and air heater take up the draft (ALCO, ME Board Apr. 1995)
> A steam generator with economizer and air heater has an overall draft loss of 21.78 cm of water. If the stack gases are at 177 °C, and if the atmosphere is at 101.3 kPa and 26 °C, what theoretical height of stack in meters is needed when no draft fan is used? Assume that the gas constant for the flue gases is the same as for air. *(ALCO, Chimney No. 7, p. 223)*[^c7]
>
> **Basis.** $R_a = R_g = 0.287\ \text{kJ/(kg}\cdot\text{K)}$; $T = t + 273$ per source convention.
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(26 + 273)} = 1.181\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.3}{(0.287)(177 + 273)} = 0.784\ \text{kg/m}^3$
>
> **Draft conversion and height.** $21.78\ \text{cm H}_2\text{O} = 217.8\ \text{kg/m}^2$
>
> $H = \dfrac{217.8}{\rho_a - \rho_g} = \dfrac{217.8}{1.181 - 0.784} = 549\ \text{m}$
>
> > [!success] Answer
> > About $550\ \text{m}$ (choice D).
>
> A natural-draft stack exceeding $500\ \text{m}$ is impractical to build. Any boiler equipped with an economizer and air preheater requires mechanical draft fans. (A board variant with $25.78\ \text{cm H}_2\text{O}$ at the same temperatures gives $H = 257.8 / (1.1805 - 0.7844) = 650.8\ \text{m}$, printed as $651.09\ \text{m}$ in *PIPE Day 7, p. 29*.)

> [!example] Worked Example A5. Stack height when friction takes 15 % of the theoretical draft (ALCO, ME Board Oct. 1995)
> If the actual draft required for a furnace is 6.239 cm of water and the frictional losses in the stack are 15 % of the theoretical draft, calculate the required stack height in meters. Assume that the flue gas has an average temperature of 149 °C and a molecular weight of 30, and the air temperature is 21 °C. *(ALCO, Chimney No. 8, p. 224)*[^c8]
>
> **Basis.** $P = 101.325\ \text{kPa}$; $h_a = h_w - 0.15\,h_w = 0.85\,h_w$.
>
> **Theoretical draft**
>
> $h_w = \dfrac{6.239}{0.85} = 7.340\ \text{cm H}_2\text{O} = 73.40\ \text{kg/m}^2 = 0.7201\ \text{kPa}$
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(21 + 273)} = 1.201\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(8.314/30)(149 + 273)} = 0.866\ \text{kg/m}^3$
>
> **Height**
>
> $H = \dfrac{73.40}{1.201 - 0.866} = 219\ \text{m}$ (in kPa: $\dfrac{0.7201}{(0.335)(0.00981)} = 219\ \text{m}$)
>
> > [!success] Answer
> > About $220\ \text{m}$ (choice C). The book's rounded densities $1.2$ and $0.867$ give $220\ \text{m}$. (A board variant with $h_a = 6.2\ \text{cm H}_2\text{O}$ and $12\ \%$ friction loss gives $h_w = 70.45\ \text{kg/m}^2$ and $H = 210.7\ \text{m}$, printed as $210.9\ \text{m}$ in *PIPE Day 7, p. 29*.)

> [!example] Worked Example A6. Stack height from a draft read on a gauge (ALCO, ME Board Apr. 1998)
> A steam boiler plant consumes 9000 kg of coal per hour and produces 20 kg of dry flue gases per kg of coal fired. The outside air temperature is 32 °C, the average temperature of the flue gas entering the chimney is 343 °C and the average temperature of the dry flue gas in the chimney is 260 °C. The gage fluid density is 994.78 kg/m³ and a theoretical draft of 2.286 cm of H₂O at the chimney base is needed when the barometric pressure is 760 mm Hg. Determine the height of the chimney. *(ALCO, Chimney No. 9, pp. 224 to 225)*
>
> **Basis.** $P = 760\ \text{mm Hg} = 101.325\ \text{kPa}$; flue gas taken as air ($R = 0.287\ \text{kJ/(kg}\cdot\text{K)}$); the average chimney temperature ($260\ ^\circ\text{C}$) sets the gas density inside the stack.
>
> **Draft in $\text{kg/m}^2$**
>
> $h_w = (0.02286\ \text{m})(994.78\ \text{kg/m}^3) = 22.74\ \text{kg/m}^2$
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(32 + 273)} = 1.157\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(0.287)(260 + 273)} = 0.662\ \text{kg/m}^3$
>
> **Height**
>
> $H = \dfrac{22.74}{1.157 - 0.662} = 45.9\ \text{m}$
>
> > [!success] Answer
> > About $46\ \text{m}$ (choice A).
>
> The coal firing rate, the flue gas ratio, and the $343\ ^\circ\text{C}$ entering temperature are unused for chimney height; they serve either as distractors or as inputs for a follow-up diameter calculation.

### 4.3 Gas velocity and chimney diameter

If every pascal of theoretical draft converted frictionlessly into kinetic energy at the stack exit, Bernoulli's equation would give the theoretical exit speed $V_t = \sqrt{2g h_g}$. In reality, most of the hydrostatic head is dissipated overcoming friction in the fuel bed, boiler passes, breeching and chimney walls, so the gas leaves at only $30\ \%$ to $50\ \%$ of $V_t$.

> [!info] Theoretical and actual velocity of the flue gas
> The **theoretical velocity** $V_t$ is the frictionless exit speed corresponding to the gas-column draft head $h_g$. The **actual velocity** $V_a$ is reduced by a velocity coefficient $C_v = 0.30$ to $0.50$ (usual board assumption $C_v = 0.40$) *(Capote & Mandawe IPE, p. 596; Mallare Deck 2.5, slide 66; Labra, p. 61; PIPE Day 7, p. 28)*:
>
> Formula: $V_t = \sqrt{2g\left(\dfrac{h_w}{\rho_g}\right)} = \sqrt{2g\,h_g}$; $\quad V_a = C_v V_t = (0.30\ \text{to}\ 0.50)\,V_t$
>
> Units: $\text{m/s}$, with $h_w/\rho_g$ in metres of flue gas.
>
> Example: $h_g = 26.35\ \text{m}$ of gas gives $V_t = \sqrt{2(9.81)(26.35)} = 22.74\ \text{m/s}$; at $C_v = 0.40$, $V_a = 9.10\ \text{m/s}$.

Because velocity varies with the square root of head, an actual velocity of $40\ \%$ of theoretical means only $0.40^2 = 16\ \%$ of the total draft leaves as exit kinetic energy; the remaining $84\ \%$ overcomes system resistance.

> [!info] Volume flow and chimney diameter
> From continuity and the ideal-gas law *(Capote & Mandawe IPE, p. 596; Mallare Deck 2.5, slide 66; PIPE Day 7, p. 28)*:
>
> Formula: $Q_g = \dfrac{\dot m_g R_g T_g}{P} = \dfrac{\dot m_g}{\rho_g}$; $\quad Q_g = \dfrac{\pi D^2}{4}V_a \ \Rightarrow\ D = \sqrt{\dfrac{4Q_g}{\pi V_a}}$
>
> Furnace mass balance: $\dot m_g = \dot m_a + \dot m_f - \dot m_{\text{ash}}$ (reduces to $\dot m_g = \dot m_f(\text{A/F} + 1)$ when ash is neglected).
>
> Units: $Q_g$ in $\text{m}^3/\text{s}$, $D$ in $\text{m}$. For a **tapering chimney**, always size the **smallest (top) diameter**.

Always size the chimney cross-section using the **actual velocity** $V_a$. In a tapering masonry chimney, the top exit has the smallest cross-sectional area and therefore the highest gas velocity; sizing the top diameter guarantees that every wider section below it carries the flow at a lower speed and lower friction loss.

> [!example] Worked Example 1. Natural draft chimney, draft to diameter
> A boiler burns 900 kg/h of coal with an actual air-fuel ratio of 16 kg of air per kg of fuel. The flue gas leaves at 300 °C; ambient air is at 32 °C; barometric pressure is 101.325 kPa. The chimney is 30 m high and the actual gas velocity is 40 % of the theoretical. Take $R_a = R_g = 0.287\ \text{kJ/(kg}\cdot\text{K)}$. Find the draft, the theoretical and actual velocities, the volume flow and the chimney diameter.
>
> **Basis.** $T_g = 573.15\ \text{K}$; $T_a = 305.15\ \text{K}$; $P = 101.325\ \text{kPa}$; $H = 30\ \text{m}$; $C_v = 0.40$; ash neglected.
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(305.15)} = 1.1570\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(0.287)(573.15)} = 0.6160\ \text{kg/m}^3$
>
> **Draft**
>
> $h_w = (\rho_a - \rho_g)H = (1.1570 - 0.6160)(30) = 16.23\ \text{mm H}_2\text{O}$ ($= 159.2\ \text{Pa}$)
>
> Check with the sea-level temperature form: $353(30)\left(\dfrac{1}{305.15} - \dfrac{1}{573.15}\right) = 16.23\ \text{mm H}_2\text{O}$
>
> **Velocities**
>
> $h_g = \dfrac{h_w}{\rho_g} = \dfrac{16.23}{0.6160} = 26.35\ \text{m of gas}$
>
> $V_t = \sqrt{2(9.81)(26.35)} = 22.74\ \text{m/s}$
>
> $V_a = (0.40)(22.74) = 9.10\ \text{m/s}$
>
> **Volume flow**
>
> $\dot m_g = \dot m_f(\text{A/F} + 1) = (900)(17) = 15{,}300\ \text{kg/h} = 4.25\ \text{kg/s}$
>
> $Q_g = \dfrac{\dot m_g R_g T_g}{P} = \dfrac{(4.25)(0.287)(573.15)}{101.325} = 6.900\ \text{m}^3/\text{s}$
>
> **Diameter**
>
> $D = \sqrt{\dfrac{4Q_g}{\pi V_a}} = \sqrt{\dfrac{4(6.900)}{\pi(9.10)}} = 0.983\ \text{m}$
>
> > [!success] Answer
> > $h_w = 16.23\ \text{mm H}_2\text{O}$; $V_t = 22.74\ \text{m/s}$; $V_a = 9.10\ \text{m/s}$; $Q_g = 6.90\ \text{m}^3/\text{s}$; $D = 0.983\ \text{m}$.
>
> Rearranging gives the height needed for any specified draft, $H = h_w/(\rho_a - \rho_g)$: achieving $25\ \text{mm H}_2\text{O}$ at these temperatures would require $25/0.5410 = 46.2\ \text{m}$.

> [!example] Worked Example 2. What heat recovery costs in draft
> An economizer is added to the plant of Worked Example 1, and it lowers the flue gas temperature at the chimney from 300 °C to 200 °C. Find the new draft and the fraction lost.
>
> **Basis.** Same $H = 30\ \text{m}$, $P = 101.325\ \text{kPa}$, and $\rho_a = 1.1570\ \text{kg/m}^3$ from Worked Example 1.
>
> **New gas density and draft**
>
> $\rho_g = \dfrac{101.325}{(0.287)(473.15)} = 0.7462\ \text{kg/m}^3$
>
> $h_w = (1.1570 - 0.7462)(30) = 12.32\ \text{mm H}_2\text{O}$
>
> **Fraction of draft lost**
>
> $\dfrac{16.23 - 12.32}{16.23} = 0.241$
>
> > [!success] Answer
> > $h_w = 12.32\ \text{mm H}_2\text{O}$, which is $24.1\ \%$ less than before.
>
> Every degree of heat recovered in an economizer reduces stack buoyancy while the tube bank simultaneously adds gas-side friction. High-efficiency boilers therefore pair heat recovery with mechanical draft fans.

> [!tip] Quick fact
> - In $V_t = \sqrt{2g(h_w/\rho_g)}$, the ratio $h_w/\rho_g$ is a **column of hot flue gas** in metres.
> - Size the chimney using the **actual velocity** $V_a = C_v V_t$ ($C_v = 0.30$ to $0.50$, default $0.40$), and size a tapering chimney at its **top diameter**.

> [!example] Worked Example A1. Chimney diameter from the mass flow of gas (ALCO)
> The actual velocity of gas entering a chimney is 8 m/s. The gas temperature is 25 °C, the pressure is 98 kPa and the gas constant is 0.287 kJ/kg·K. Determine the chimney diameter if the mass of gas is 50,000 kg/h. *(ALCO, Chimney No. 3, p. 220)*[^c3]
>
> **Basis.** Actual velocity is given directly ($V_a = 8\ \text{m/s}$), so no $C_v$ factor is applied.
>
> **Volume flow** from $PV = mRT$
>
> $\dot V_g = \dfrac{\dot m_g R T_g}{P} = \dfrac{(50{,}000/3600)(0.287)(25 + 273)}{98} = 12.12\ \text{m}^3/\text{s}$
>
> **Diameter** from $\dot V_g = \dfrac{\pi D^2}{4}V_a$
>
> $D = \sqrt{\dfrac{4(12.12)}{\pi(8)}} = 1.389\ \text{m}$
>
> > [!success] Answer
> > $1.39\ \text{m}$ (choice D).

> [!example] Worked Example A2. Chimney diameter when part of the fuel leaves as ash (ALCO, ME Board Apr. 1981)
> A coal-fired steam boiler uses 3000 kg of coal per hour. The air required for combustion is 15.5 kg per kg of coal at a barometric pressure of 98.2 kPa. The flue gas has a temperature of 285 °C and an average molecular weight of 30. Assuming an ash loss of 11 % and an allowable gas velocity of 7.5 m/s, find the diameter of the chimney. *(ALCO, Chimney No. 4, pp. 220 to 221)*
>
> **Basis.** Furnace mass balance $\dot m_a + \dot m_f = \dot m_g + \dot m_{\text{ash}}$; ash stays in the furnace hopper and does not enter the chimney.
>
> **Mass balance**
>
> $\dot m_a = (15.5)(3000) = 46{,}500\ \text{kg/h}$
>
> $\dot m_g = 46{,}500 + 3000 - (0.11)(3000) = 49{,}170\ \text{kg/h}$
>
> **Gas constant and volume flow**
>
> $R_g = \dfrac{8.314}{30} = 0.2771\ \text{kJ/(kg}\cdot\text{K)}$
>
> $\dot V_g = \dfrac{(49{,}170/3600)(0.2771)(285 + 273)}{98.2} = 21.51\ \text{m}^3/\text{s}$
>
> **Diameter**
>
> $D = \sqrt{\dfrac{4(21.51)}{\pi(7.5)}} = 1.911\ \text{m}$
>
> > [!success] Answer
> > $1.91\ \text{m}$. The book prints $21.498\ \text{m}^3/\text{s}$ and $1.91\ \text{m}$ because it rounds $R_g$ to $0.277$.

> [!example] Worked Example A3. Stack height and diameter for a given draft pressure (ALCO, ME Board Apr. 1990)
> A power plant situated at an altitude having an ambient air of 96.53 kPa and 23.88 °C. Flue gases at a rate of 5.0 kg/s enter the stack at 200 °C and leave at 160 °C. The flue gases gravimetric analysis is 18 % CO₂, 7 % O₂ and 75 % N₂. Calculate (a) the height of stack necessary for a driving pressure of 0.20 kPa, and (b) the diameter of the stack. *(ALCO, Chimney No. 5 and No. 6, pp. 221 to 223)*[^c6-velocity]
>
> **Basis.** Local barometric pressure $P = 96.53\ \text{kPa}$ for both densities; mean stack temperature $T_g = (200 + 160)/2 = 180\ ^\circ\text{C}$; gravimetric (mass) analysis uses $1/M = \sum w_i/M_i$.
>
> **Molecular weight and gas constant of the flue gas**
>
> $\dfrac{1}{M} = \dfrac{0.18}{44} + \dfrac{0.07}{32} + \dfrac{0.75}{28} = 0.00409 + 0.00219 + 0.02679 = 0.03306$
>
> $M = 30.25\ \text{kg/kmol}$; $\quad R_g = \dfrac{8.314}{30.25} = 0.275\ \text{kJ/(kg}\cdot\text{K)}$
>
> **Densities at local pressure ($96.53\ \text{kPa}$)**
>
> $\rho_g = \dfrac{96.53}{(0.275)(180 + 273)} = 0.775\ \text{kg/m}^3$
>
> $\rho_a = \dfrac{96.53}{(0.287)(23.88 + 273)} = 1.133\ \text{kg/m}^3$
>
> **(a) Stack height.** Using $\Delta P = 0.00981\,H(\rho_a - \rho_g)$ in $\text{kPa}$:
>
> $H = \dfrac{0.20}{(1.133 - 0.775)(0.00981)} = 56.95\ \text{m}$
>
> **(b) Stack diameter.** Convert driving pressure to a gas column:
>
> $h_g = \dfrac{0.20}{(0.775)(0.00981)} = 26.30\ \text{m of gas}$
>
> $V_t = \sqrt{2(9.81)(26.30)} = 22.72\ \text{m/s}$
>
> Taking the board default $C_v = 0.40$: $V_a = (0.40)(22.72) = 9.09\ \text{m/s}$.
>
> $\dot V_g = \dfrac{\dot m_g}{\rho_g} = \dfrac{5.0}{0.775} = 6.452\ \text{m}^3/\text{s}$
>
> $D = \sqrt{\dfrac{4(6.452)}{\pi(9.09)}} = 0.951\ \text{m}$
>
> > [!success] Answer
> > (a) $56.95\ \text{m}$; (b) $0.95\ \text{m}$.

> [!tip] Quick fact (ALCO chimney conventions)
> - **Height from draft:** $H = h_w/(\rho_a - \rho_g)$ with $h_w$ in $\text{kg/m}^2$ ($\text{mm H}_2\text{O}$); for $\Delta P$ in $\text{kPa}$, $H = \Delta P/[0.00981(\rho_a - \rho_g)]$.
> - **Mean gas temperature:** average the entering and leaving temperatures when both are stated (Nos. 5 and 6 use $180\ ^\circ\text{C}$; No. 9 uses the given chimney average of $260\ ^\circ\text{C}$).
> - **Convention flags:** use the stated local barometric pressure rather than $101.325\ \text{kPa}$ at altitude; compute $R_g$ from gas analysis or $M$ whenever given; assume $C_v = 0.40$ if a stem gives only draft and requires $D$, and state the assumption explicitly.

## 5. Draft fans

When a boiler's economizer, air preheater and particulate collector push required draft above what a practical chimney can supply, centrifugal or axial fans take over the pumping job. An FD fan bolts onto the cold-air intake duct ahead of the air preheater; an ID fan sits in the hot-gas breeching between the dust collector and the stack base. Even a modest $1$ to $50\ \text{kW}$ motor-driven fan replaces tens of metres of masonry chimney and gives instant damper or variable-speed flow control as steam demand swings.

> [!info] Fan power for draft
> The **air power** delivered to the air or flue gas stream equals volume flow times total pressure rise; the **shaft (brake) power** required at the fan coupling equals air power divided by total fan efficiency *(Mallare Deck 2.5, slide 64)*:
>
> Formula: $P_{\text{air}} = Q\,\Delta P_t$; $\quad P_{\text{fan}} = \dfrac{Q\,\Delta P_t}{\eta_{\text{fan}}}$; $\quad \Delta P_t = \rho_w g\,(h_s + h_v)$
>
> Units: $\text{kW}$ with $Q$ in $\text{m}^3/\text{s}$ and $\Delta P_t$ in $\text{kPa}$ (or $\text{W}$ with $\Delta P_t$ in $\text{Pa}$).
>
> Fan blade geometry, performance curves and fan affinity laws are detailed in [[Fans and Blowers]].

![[9.6-09-draft-fan-arrangements.webp|700]]
*Fan arrangements and furnace pressure profiles for forced draft (FD fan only), induced draft (ID fan only), and balanced draft (both fans). Drawn for this pack from Agulan L2.3, slides 7 to 10.*

> [!tip] Quick fact
> - Both total fan mechanical efficiency and static fan efficiency divide air power by **shaft (brake) power** at the fan input.
> - Total head developed by a fan is the sum of static head and velocity head: $h_t = h_s + h_v$.

> [!example] Worked Example 3. Induced draft fan to make up a draft deficit
> The plant of Worked Example 2 needs a total draft of 25 mm of water; the chimney supplies 12.32 mm. An induced draft fan supplies the rest. The gas flow is 4.25 kg/s at 200 °C and the fan efficiency is 60 %. Find the fan's air power and shaft power.
>
> **Basis.** $P = 101.325\ \text{kPa}$; $R_g = 0.287\ \text{kJ/(kg}\cdot\text{K)}$; $T_g = 473.15\ \text{K}$.
>
> **Draft deficit**
>
> $\Delta h_w = 25 - 12.32 = 12.68\ \text{mm H}_2\text{O}$
>
> $\Delta P = (12.68)(9.81) = 124.4\ \text{Pa} = 0.1244\ \text{kPa}$
>
> **Volume flow handled by the ID fan**
>
> $Q_g = \dfrac{\dot m_g R_g T_g}{P} = \dfrac{(4.25)(0.287)(473.15)}{101.325} = 5.696\ \text{m}^3/\text{s}$
>
> **Air power and shaft power**
>
> $P_{\text{air}} = Q_g\,\Delta P = (5.696)(0.1244) = 0.709\ \text{kW}$
>
> $P_{\text{fan}} = \dfrac{0.709}{0.60} = 1.18\ \text{kW}$
>
> > [!success] Answer
> > Deficit $= 12.68\ \text{mm H}_2\text{O}$; air power $= 0.709\ \text{kW}$; shaft power $= 1.18\ \text{kW}$.
>
> About $1.2\ \text{kW}$ of fan shaft power replaces roughly $31\ \text{m}$ of extra masonry chimney ($12.68\ \text{mm}$ at $0.41\ \text{mm/m}$ at $200\ ^\circ\text{C}$), which is the economic reason mechanical draft dominates power plants.

> [!example] Worked Example 4. Stack at sea level and at altitude (Sample Problem 17)
> A boiler needs a smoke stack giving 2.54 cm of water draft at sea level. The average air temperature is 15.5 °C and the barometer reads 101.325 kPa; the flue gas enters the stack at 260 °C, at 45.36 kg/s, with a density of 0.7202 kg/m³. Determine (a) the stack height and diameter, and (b) the stack height and diameter if the plant is located 5000 ft above sea level *(Agulan L2.0 PS, p. 17; Mallare Deck 2.5, slides 70 to 73)*.
>
> **Basis.** $h_w = 2.54\ \text{cm H}_2\text{O} = 25.4\ \text{mm H}_2\text{O}$; design gas velocity $V = 7.62\ \text{m/s}$ ($25\ \text{ft/s}$) per source solution[^ps17-velocity]; standard atmosphere pressure scaling at $5000\ \text{ft} = 1524\ \text{m}$.
>
> **(a) Sea level**
>
> $\rho_a = \dfrac{101.325}{(0.287)(288.65)} = 1.2231\ \text{kg/m}^3$
>
> $\rho_a - \rho_g = 1.2231 - 0.7202 = 0.5029\ \text{kg/m}^3$
>
> $H_1 = \dfrac{h_w}{\rho_a - \rho_g} = \dfrac{25.4\ \text{mm}}{0.5029\ \text{kg/m}^3} = 50.51\ \text{m}$
>
> $Q_1 = \dfrac{\dot m_g}{\rho_g} = \dfrac{45.36}{0.7202} = 62.98\ \text{m}^3/\text{s}$
>
> $D_1 = \sqrt{\dfrac{4Q_1}{\pi V}} = \sqrt{\dfrac{4(62.98)}{\pi(7.62)}} = 3.24\ \text{m}$
>
> **(b) At $5000\ \text{ft}$ ($1524\ \text{m}$).** Standard barometric pressure:
>
> $P_2 = 101.325\,(1 - 2.25577 \times 10^{-5} \times 1524)^{5.2559} = 84.31\ \text{kPa}$
>
> At unchanged temperatures, both densities scale linearly with pressure ($P_2/P_1 = 0.8320$):
>
> $\rho_{a2} - \rho_{g2} = (0.5029)(0.8320) = 0.4184\ \text{kg/m}^3$; $\quad \rho_{g2} = (0.7202)(0.8320) = 0.5992\ \text{kg/m}^3$
>
> $H_2 = \dfrac{25.4}{0.4184} = 60.70\ \text{m}$
>
> $Q_2 = \dfrac{45.36}{0.5992} = 75.70\ \text{m}^3/\text{s}$
>
> $D_2 = \sqrt{\dfrac{4(75.70)}{\pi(7.62)}} = 3.56\ \text{m}$
>
> > [!success] Answer
> > (a) $H = 50.5\ \text{m}$, $D = 3.24\ \text{m}$; (b) $H = 60.7\ \text{m}$, $D = 3.56\ \text{m}$.
>
> At higher altitude, thinner air reduces $(\rho_a - \rho_g)$ so the stack must be **taller** ($H \propto P_1/P_2$) for the same draft, and thinner gas occupies more volume per kilogram so the stack must also be **wider** ($D \propto \sqrt{P_1/P_2}$) for the same mass flow and velocity.

> [!example] Worked Example 5. Forced draft fan (Sample Problem 16)
> A large forced draft fan handles air at 101.325 kPa and 40 °C under a velocity head of 12 mm and a static head of 165 mm of water gauge. The power input is 50 kW and the fan efficiency is 65 %. Local gravitational acceleration is 9.67 m/s². Find (a) the volume of air handled and (b) the final velocity, if the initial velocity is negligible *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 67 to 69)*.
>
> **Basis.** Local $g = 9.67\ \text{m/s}^2$ applies to all water-column pressure conversions; $\rho_w = 1000\ \text{kg/m}^3$.
>
> **Air density**
>
> $\rho = \dfrac{101.325}{(0.287)(313.15)} = 1.1274\ \text{kg/m}^3$
>
> **Total pressure developed** (static plus velocity head)
>
> $h_t = 165 + 12 = 177\ \text{mm} = 0.177\ \text{m H}_2\text{O}$
>
> $\Delta P_t = \rho_w g h_t = (1000)(9.67)(0.177) = 1711.6\ \text{Pa}$
>
> **(a) Volume flow of air**
>
> $P_{\text{air}} = \eta_{\text{fan}} P_{\text{in}} = (0.65)(50\ \text{kW}) = 32.5\ \text{kW} = 32{,}500\ \text{W}$
>
> $Q = \dfrac{P_{\text{air}}}{\Delta P_t} = \dfrac{32{,}500}{1711.6} = 18.99\ \text{m}^3/\text{s}$
>
> **(b) Final velocity**, from the velocity head
>
> $\Delta P_v = (1000)(9.67)(0.012) = 116.04\ \text{Pa} = \tfrac{1}{2}\rho V^2$
>
> $V = \sqrt{\dfrac{2(116.04)}{1.1274}} = 14.35\ \text{m/s}$
>
> > [!success] Answer
> > (a) $Q = 18.99\ \text{m}^3/\text{s}$; (b) $V = 14.35\ \text{m/s}$.
>
> Because $\Delta P_v$ is already converted to pascals via $\rho_w g h_v$, the velocity equation $V = \sqrt{2\Delta P_v/\rho}$ does not multiply by $g$ a second time.

### 5.1 Two results on natural draft

**Condition for maximum discharge.** Raising the flue gas temperature $T_g$ increases buoyancy and exit velocity, yet it simultaneously lowers the gas density $\rho_g$. Because mass flow is the product $\dot m_g = \rho_g A V$, the mass discharge of a fixed chimney passes through a distinct peak. With $m\ \text{kg}$ of air per $\text{kg}$ of fuel, maximizing $\dot m_g$ with respect to $T_g$ gives:

$$\frac{T_g}{T_a} = \frac{2(m + 1)}{m}$$

For $m = 16$, $T_g/T_a = 2.125$: with ambient air at $305\ \text{K}$ ($32\ ^\circ\text{C}$), maximum discharge occurs at $T_g = 648\ \text{K}$ ($375\ ^\circ\text{C}$), far hotter than a modern boiler can afford to reject.

**Thermal efficiency of a chimney.** A natural-draft chimney pays for its pumping work by rejecting hot gas that could otherwise have heated feedwater or combustion air. Its thermodynamic efficiency is the ratio of the useful draft work per kilogram of gas ($g h_g$) to the extra heat rejected above the exit temperature $T_g'$ achievable with mechanical draft:

$$\eta_{\text{ch}} = \frac{g\,h_g}{c_p\,(T_g - T_g')}$$

In Worked Example 1, $h_g = 26.35\ \text{m}$. If fans allowed the gas to leave at $150\ ^\circ\text{C}$ instead of $300\ ^\circ\text{C}$, then $\eta_{\text{ch}} = (9.81)(26.35)/[(1005)(150)] = 0.0017$, or **$0.17\ \%$**. Converting fuel heat to electricity and driving a $60\ \%$-efficient ID fan is over a hundred times more thermally efficient than burning extra fuel to heat a chimney column.

![[draft-temperature-altitude-curves.webp|740]]
*Effect of flue gas temperature and altitude on natural draft: (a) theoretical draft $h_w$ for a 30 m chimney at sea level versus 1524 m (5000 ft) with the 24.1 % economizer penalty of Worked Example 2 marked; (b) normalized mass discharge peaking at $T_g/T_a = 2(m+1)/m = 2.125$ for $m = 16$. Computed in Python from ideal-gas relations.*

> [!tip] Quick fact
> - Heat recovery cuts natural draft in two ways: the cooled gas has lower buoyancy and the added heat-exchanger surfaces increase gas-path friction.
> - Maximum chimney discharge occurs at $T_g/T_a = 2(m+1)/m$ (near $375\ ^\circ\text{C}$ for $m = 16$), and natural-draft chimney efficiency is typically under $0.2\ \%$.

## 6. The gas loop

Trace a single kilogram of outdoor air through a complete steam power plant: it enters the FD fan inlet, picks up heat in the air preheater, mixes with fuel in the furnace, winds past water-wall tubes, superheater, reheater, economizer and the gas side of the air preheater, drops its fly ash in a cyclone or electrostatic precipitator, and is pulled through the breeching by the ID fan into the stack. Capote & Mandawe treat this continuous air-and-flue-gas circuit as the **gas loop**, using gravitational kilogram-force units ($\text{kgf/m}^2$ and $\text{cm H}_2\text{O}$) that appear directly in Philippine board problems.

> [!info] Gas loop
> The **gas loop** is the complete flow path of combustion air and flue gases through a steam generating plant, from the air intake through the fans, air preheater, furnace, boiler passes, economizer and gas-cleaning equipment to the chimney exit.
>
> **Functions of the gas loop** *(Capote & Mandawe, p. 481)*:
>
> 1. To create proper conditions for combustion.
> 2. To supply the ingredients of combustion (fuel and air) in the proper proportions.
> 3. To move the products of combustion safely to the atmosphere.

![[9.6-10-gas-loop-path.webp|760]]
*The gas loop: air passes through the FD fan and air side of the air preheater to the furnace; flue gas flows through the superheater, reheater, economizer, gas side of the air preheater, precipitator and ID fan to the chimney. Drawn for this pack after Capote & Mandawe p. 481 and [[Steam Power Plant Layout, Circuits and Components]].*

**Types of flue gas cleaning equipment** *(Capote & Mandawe, p. 481)*:

| Equipment type | Separation mechanism | Common plant forms |
|---|---|---|
| **Gravitational separators** | Gas slows in a wide chamber so heavy ash particles settle out under their own weight | Settling chambers |
| **Inertial separators** | Gas turns sharply; denser ash particles cannot follow the curved streamlines and are thrown outward | Baffle, louvre and cyclone separators |
| **Electrical precipitator** | High-voltage electrodes charge fine fly-ash particles and collect them on oppositely charged plates | Electrostatic precipitator (ESP) |

Detailed flue gas desulfurization and emissions control live in [[Combustion and Flue Gas Analysis]].

### 6.1 Draft nomenclature

*(Capote & Mandawe, p. 481; Labra, p. 51)*

| Term | Definition |
|---|---|
| **Natural draft** | A fluid pressure difference created by confining a column of heated gas, as in a chimney |
| **Forced draft** | A draft created by fans pushing air into the furnace |
| **Induced draft** | A draft due to a pressure rise from greater to lesser vacuum, created between the steam generator outlet and the chimney by a fan |
| **Balanced draft** | A combination of forced and induced (or forced and natural) draft chosen so gas-loop pressure is nearly atmospheric at the furnace |
| **Required draft** | The draft pressure needed to overcome the sum of all draft losses at a specified flow rate |
| **Available draft** | The draft that the fans and chimney of the gas loop can produce at a specified flow rate |

At steady operation, **available draft equals required draft** at the design flow rate. Required draft climbs roughly with the square of flow rate, whereas a chimney's available draft falls as its own wall friction grows; draft fans bridge the gap.

### 6.2 Gas loop formulas

Capote & Mandawe Chapter 9 works in **kilogram-force (gravitational) units**: $1\ \text{kgf/m}^2 = 1\ \text{mm H}_2\text{O}$, $1\ \text{cm H}_2\text{O} = 10\ \text{kgf/m}^2$, specific work is in $\text{kgf}\cdot\text{m/kg}$ (numerically metres of fluid head), and $1\ \text{metric hp} = 75\ \text{kgf}\cdot\text{m/s} = 0.7355\ \text{kW}$.

> [!info] Draft loss due to friction in air ducts, gas breechings and chimneys
> Formula: $D = \dfrac{\rho}{10}\left(\dfrac{f\,V^2 H}{2g\,R}\right)$, in $\text{cm H}_2\text{O}$
>
> where $\rho$ = gas density ($\text{kg/m}^3$), $V$ = gas velocity ($\text{m/s}$), $H$ = conduit length ($\text{m}$), $R$ = hydraulic radius = flow area / wetted perimeter ($R = D_{\text{duct}}/4$ for a circular conduit, $\text{m}$), and $f$ = friction factor:
>
> | Conduit surface | Friction factor $f$ |
> |---|---|
> | Air against steel | $0.005$ |
> | Air against masonry and concrete | $0.007$ |
> | Flue gas against steel | $0.014$ |
> | Flue gas against masonry and concrete | $0.014$ |
>
> The bracketed term is friction head in metres of gas; multiplying by $\rho$ converts it to $\text{kg/m}^2$ ($\text{mm H}_2\text{O}$), and dividing by $10$ yields $\text{cm H}_2\text{O}$.
>
> *(Capote & Mandawe, p. 482; Labra, p. 51)*

> [!info] Fan work
> The mechanical work added to each kilogram of air or gas equals its static pressure rise times specific volume plus its kinetic energy gain:
>
> Formula: $W = v\,\Delta P + \dfrac{V_2^2 - V_1^2}{2g}$, in $\text{kg}\cdot\text{m/kg of air}$
>
> where $v$ = specific volume ($\text{m}^3/\text{kg}$), $\Delta P$ = static pressure rise ($\text{kg/m}^2$), and $V$ = gas velocity ($\text{m/s}$).
>
> *(Capote & Mandawe, p. 482; Labra, p. 51)*

> [!info] Total and static air horsepower
> Formula: $\text{HP}_t = \dfrac{Q\,\Delta P_t}{450}$; $\quad \text{HP}_s = \dfrac{Q\,\Delta P_s}{450}$
>
> where $Q$ = gas flow rate in **$\text{m}^3/\text{min}$**, $\Delta P_t$ = total draft (static plus velocity) in $\text{cm H}_2\text{O}$, $\Delta P_s$ = static draft in $\text{cm H}_2\text{O}$, and the output is in **metric horsepower**.[^ahp-units]
>
> *(Capote & Mandawe, pp. 482 to 483; Labra, p. 51)*

> [!info] Fan efficiencies
> Formula:
>
> Total fan mechanical efficiency: $e_{ft} = \dfrac{\text{total air hp}}{\text{shaft hp}}$
>
> Static fan efficiency: $e_{fs} = \dfrac{\text{static air hp}}{\text{shaft hp}}$[^fan-eff]
>
> Manometric efficiency: $e_{mn} = \dfrac{\text{draft actually produced}}{\text{theoretical draft}}$
>
> *(Capote & Mandawe, p. 483; Labra, p. 51)*. The SI forms of mechanical and static fan efficiency are in [[Fans and Blowers]].

> [!info] Available draft per 30 m of chimney height
> Formula: $D_{30} = k\,(\rho_a - \rho_g) - 0.007578\,\rho_g\sqrt{\dfrac{V^5}{Q_g}}$, in $\text{cm H}_2\text{O}$
>
> where $D_{30}$ = available draft per $30\ \text{m}$ of chimney height ($\text{cm H}_2\text{O}$), $k = 2.7$ for **brick chimneys** and $k = 2.4$ for **steel stacks**, $\rho_a$ and $\rho_g$ = air and gas densities ($\text{kg/m}^3$), $V$ = gas velocity ($\text{m/s}$), and $Q_g$ = gas volume flow ($\text{m}^3/\text{s}$).[^d30]
>
> The first term is the theoretical draft of $30\ \text{m}$ of chimney, $3.0(\rho_a - \rho_g)\ \text{cm H}_2\text{O}$, discounted to $90\ \%$ for brick ($2.7$) or $80\ \%$ for steel ($2.4$) to allow for gas cooling up the shaft. The second term is the friction loss of $30\ \text{m}$ of circular chimney using $f = 0.014$ with diameter eliminated in favor of $Q_g$ and $V$.
>
> *(Capote & Mandawe, pp. 483 to 484; Labra, p. 51)*

> [!info] Pressure increment and gas velocity (incompressible flow)
> Formula: $V_2^2 - V_1^2 = C^2 \times 2g\,H$
>
> where $V$ = velocity ($\text{m/s}$), $g = 9.81\ \text{m/s}^2$, $H$ = accelerating pressure drop expressed as a head of gas ($\text{m}$), and $C$ = velocity coefficient ($C < 1$ when losses are present).[^c-coef]
>
> This is the general form behind $V_t = \sqrt{2g\,h_g}$ in Section 4.3.
>
> *(Capote & Mandawe, p. 484; Labra, p. 51)*

> [!example] Worked Example 6. Available draft of a brick chimney per 30 m (practice problem)
> For the chimney of Worked Example 1, a brick chimney with air at 32 °C, gas at 300 °C, 101.325 kPa, gas velocity 9.10 m/s and gas flow 6.90 m³/s, find the available draft per 30 m of height by the formula of Capote & Mandawe, and compare it with the theoretical draft.
>
> **Basis.** $k = 2.7$ (brick); $R_a = R_g = 0.287\ \text{kJ/(kg}\cdot\text{K)}$ as in Worked Example 1.
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(305.15)} = 1.1570\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(0.287)(573.15)} = 0.6160\ \text{kg/m}^3$
>
> **Draft term**
>
> $k(\rho_a - \rho_g) = (2.7)(1.1570 - 0.6160) = (2.7)(0.5410) = 1.4607\ \text{cm H}_2\text{O}$
>
> **Friction term**
>
> $\dfrac{V^5}{Q_g} = \dfrac{(9.10)^5}{6.90} = \dfrac{62{,}403}{6.90} = 9043.9$
>
> $0.007578\,\rho_g\sqrt{\dfrac{V^5}{Q_g}} = (0.007578)(0.6160)\sqrt{9043.9} = 0.4439\ \text{cm H}_2\text{O}$
>
> **Available draft**
>
> $D_{30} = 1.4607 - 0.4439 = 1.0168\ \text{cm H}_2\text{O}$
>
> **Cross-check of friction term using the duct friction formula** ($D = 0.983\ \text{m}$, $R = D/4 = 0.2458\ \text{m}$):
>
> $\dfrac{\rho_g}{10}\left(\dfrac{f\,V^2 H}{2g\,R}\right) = \dfrac{0.6160}{10}\left(\dfrac{(0.014)(9.10)^2(30)}{(2)(9.81)(0.2458)}\right) = (0.06160)(7.213) = 0.4443\ \text{cm H}_2\text{O}$
>
> > [!success] Answer
> > $D_{30} = 1.02\ \text{cm}$ ($10.2\ \text{mm}$) of water, against a theoretical draft of $16.23\ \text{mm}$: about $63\ \%$ of theoretical draft remains available.
>
> Of the $6.1\ \text{mm}$ lost, wall cooling (the $k = 2.7$ factor) accounts for $1.6\ \text{mm}$ and chimney friction accounts for $4.4\ \text{mm}$.

> [!example] Worked Example 7. Forced draft fan in gravitational units (practice problem)
> A forced draft fan handles 300 m³/min of air of specific volume 0.85 m³/kg, taking it from rest and raising its static pressure by 12 cm of water; the air leaves at 15 m/s. The shaft power is 12 metric hp. Find the fan work per kg, the total and static air horsepower, and the total and static fan efficiencies.
>
> **Basis.** $\Delta P_s = 12\ \text{cm H}_2\text{O} = 120\ \text{kg/m}^2$; $V_1 = 0$.
>
> **Fan work**
>
> $W = v\,\Delta P_s + \dfrac{V_2^2 - V_1^2}{2g} = (0.85\ \text{m}^3/\text{kg})(120\ \text{kg/m}^2) + \dfrac{(15)^2 - 0}{(2)(9.81)} = 102.00 + 11.468 = 113.47\ \text{kg}\cdot\text{m/kg}$
>
> **Velocity head as water draft**
>
> $\rho = \dfrac{1}{0.85} = 1.1765\ \text{kg/m}^3$
>
> $\Delta P_v = (11.468\ \text{m of air})(1.1765\ \text{kg/m}^3) = 13.492\ \text{kg/m}^2 = 1.3492\ \text{cm H}_2\text{O}$
>
> $\Delta P_t = 12 + 1.3492 = 13.349\ \text{cm H}_2\text{O}$
>
> **Air horsepower**
>
> $\text{HP}_t = \dfrac{Q\,\Delta P_t}{450} = \dfrac{(300)(13.349)}{450} = 8.899\ \text{metric hp}$
>
> $\text{HP}_s = \dfrac{Q\,\Delta P_s}{450} = \dfrac{(300)(12)}{450} = 8.000\ \text{metric hp}$
>
> **Cross-check from fan work**
>
> $\dot m = \dfrac{300\ \text{m}^3/\text{min}}{(0.85\ \text{m}^3/\text{kg})(60\ \text{s/min})} = 5.8824\ \text{kg/s}$
>
> $\dfrac{\dot m\,W}{75} = \dfrac{(5.8824)(113.47)}{75} = 8.899\ \text{metric hp}$
>
> **Fan efficiencies**
>
> $e_{ft} = \dfrac{8.899}{12} = 0.742 \quad (74.2\ \%)$
>
> $e_{fs} = \dfrac{8.000}{12} = 0.667 \quad (66.7\ \%)$
>
> > [!success] Answer
> > $W = 113.5\ \text{kg}\cdot\text{m/kg}$; $\text{HP}_t = 8.90\ \text{metric hp}$ ($6.55\ \text{kW}$); $\text{HP}_s = 8.00\ \text{metric hp}$; $e_{ft} = 74.2\ \%$; $e_{fs} = 66.7\ \%$.

> [!tip] Quick fact
> - Gravitational unit anchors: $1\ \text{kg/m}^2 = 1\ \text{mm H}_2\text{O}$, $1\ \text{cm H}_2\text{O} = 10\ \text{kg/m}^2$, and $1\ \text{metric hp} = 75\ \text{kg}\cdot\text{m/s}$.
> - In $\text{HP} = Q\,\Delta P / 450$, $Q$ must be in $\text{m}^3/\text{min}$ and $\Delta P$ in $\text{cm H}_2\text{O}$ to yield **metric hp** (ignore the printed "cfm" typo in Capote & Mandawe).
> - Required draft is what system resistances demand; available draft is what the chimney and fans supply.

## 7. Self-checks

> [!question]- 1. Why does natural draft fall on a hot day, and by roughly how much for the chimney of Worked Example 1 if outside air warms from 32 °C to 40 °C?
> > [!success]- Answer
> > Warmer outside air is less dense, so $(\rho_a - \rho_g)$ shrinks. At $40\ ^\circ\text{C}$ ($313.15\ \text{K}$), $\rho_a = 101.325/[(0.287)(313.15)] = 1.1274\ \text{kg/m}^3$. That density gives $h_w = (1.1274 - 0.6160)(30) = 15.34\ \text{mm H}_2\text{O}$ compared with $16.23\ \text{mm H}_2\text{O}$, a drop of about $5.5\ \%$.

> [!question]- 2. A student computes $h_w = 16.23\ \text{kg/m}^2$ and multiplies by $9.81$ to get $159.2\ \text{mm H}_2\text{O}$. What went wrong?
> > [!success]- Answer
> > A pressure of $1\ \text{kg/m}^2$ is already $1\ \text{mm H}_2\text{O}$. Multiplying by $9.81$ converts $\text{mm H}_2\text{O}$ into pascals, so the true draft is $16.23\ \text{mm H}_2\text{O}$ or $159.2\ \text{Pa}$.

> [!question]- 3. For a tapering chimney, why is the diameter calculated at the top?
> > [!success]- Answer
> > The top exit is the smallest cross-section and therefore carries the highest gas velocity. Sizing the top for the allowable actual velocity guarantees that every wider lower section has more than enough area.

> [!question]- 4. A balanced-draft furnace reads positive gauge pressure during operation. Which side of the draft system should you inspect, and why is this hazardous?
> > [!success]- Answer
> > Check the ID fan (underperforming or tripped) and the gas-side path for blockage such as a fouled air preheater or choked precipitator. Positive furnace pressure drives hot flame and toxic flue gases such as CO outward through inspection ports and casing leaks.

> [!question]- 5. A boiler burns 1200 kg/h of oil with 18 kg of air per kg of fuel, and the flue gas is at 250 °C ($R_g = 0.287\ \text{kJ/(kg}\cdot\text{K)}$, 101.325 kPa). What volume flow must the chimney pass?
> > [!success]- Answer
> > $\dot m_g = 1200(18 + 1) = 22{,}800\ \text{kg/h} = 6.333\ \text{kg/s}$; $Q_g = (6.333)(0.287)(523.15)/101.325 = 9.38\ \text{m}^3/\text{s}$. Using only the fuel mass ($0.49\ \text{m}^3/\text{s}$) or only the air mass ($8.89\ \text{m}^3/\text{s}$) misses the full flue gas stream.

> [!question]- 6. Why is the actual gas velocity only 30 % to 50 % of theoretical, and what fraction of total draft leaves as exit kinetic energy?
> > [!success]- Answer
> > Theoretical velocity assumes zero friction, whereas real systems lose most of the draft head across the grate, tube banks, baffles, breeching and chimney walls. Since velocity scales with the square root of head, $30\ \%$ to $50\ \%$ of theoretical velocity equals $9\ \%$ to $25\ \%$ of total draft appearing as exit velocity head.

> [!question]- 7. Why does a brick chimney ($k = 2.7$) deliver more available draft per 30 m than a steel stack ($k = 2.4$) of the same diameter and entering gas temperature?
> > [!success]- Answer
> > Thick brick masonry insulates the rising flue gas better than thin steel plate, so the gas cools less along the shaft and maintains a higher mean buoyancy ($90\ \%$ of theoretical vs. $80\ \%$ for steel) before friction is subtracted.

> [!question]- 8. A coal boiler burns 4000 kg/h of coal containing 10 % ash with an air-fuel ratio of 15. How much flue gas enters the chimney per second?
> > [!success]- Answer
> > Ash stays in the furnace hopper and does not travel up the stack: $\dot m_g = \dot m_a + \dot m_f - \dot m_{\text{ash}} = (15)(4000) + 4000 - (0.10)(4000) = 63{,}600\ \text{kg/h} = 17.67\ \text{kg/s}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Chimney height from required or theoretical draft

**Spot it.** Given ambient $T_a$, flue gas $T_g$ (or $T_{\text{in}}, T_{\text{out}}$), barometric pressure $P$, and draft in $\text{mm H}_2\text{O}$, $\text{cm H}_2\text{O}$, $\text{kPa}$, or gauge-fluid height; asks for stack height $H$.

**3-Minute Steps.**

1. Convert draft to $h_w$ in $\text{kg/m}^2$ ($\text{mm H}_2\text{O}$): multiply $\text{cm H}_2\text{O}$ by $10$; divide $\text{kPa}$ by $0.00981$; or multiply gauge height in metres by $\rho_{\text{fluid}}$.
2. If stack friction is a fraction $f$ of theoretical draft, divide required draft by $(1 - f)$ to get theoretical $h_w$.
3. Find $R_g$: use $8.314/M$ if $M$ is given, compute $1/M = \sum w_i/M_i$ for gravimetric analysis ($M = \sum y_i M_i$ for volumetric), or default to $0.287\ \text{kJ/(kg}\cdot\text{K)}$.
4. Compute $\rho_a = P/(0.287\,T_a)$ and $\rho_g = P/(R_g T_g)$ using the **same local $P$** and Kelvin temperatures (use mean $T_g$ if inlet and exit temperatures are given).
5. Solve $H = h_w / (\rho_a - \rho_g)$.

**Traps & conventions.** Never multiply $(\rho_a - \rho_g)H$ by $9.81$ when working in $\text{mm H}_2\text{O}$; always use the local barometric pressure at altitude instead of $101.325\ \text{kPa}$.

**Sanity check.** Typical natural-draft stacks are $30$ to $90\ \text{m}$ high for $15$ to $45\ \text{mm H}_2\text{O}$. A result above $200\ \text{m}$ confirms that the stem is demonstrating why a mechanical fan is needed.

### Pattern 2: Chimney diameter sizing

**Spot it.** Given $\dot m_f$ and $\text{A/F}$ (possibly with $\%$ ash) or $\dot m_g$, plus either an allowable velocity $V_a$ or a draft head $h_w$; asks for chimney diameter $D$.

**3-Minute Steps.**

1. Find gas mass flow in $\text{kg/s}$: $\dot m_g = [\dot m_f(\text{A/F} + 1 - x_{\text{ash}})] / 3600$.
2. Compute volume flow $Q_g = \dot m_g R_g T_g / P = \dot m_g / \rho_g$ in $\text{m}^3/\text{s}$.
3. Determine actual velocity $V_a$: if an allowable or actual velocity is given directly, use it; if only draft is given, compute $h_g = h_w/\rho_g$, $V_t = \sqrt{2g\,h_g}$, and $V_a = C_v V_t$ (use $C_v = 0.40$ if unstated).
4. Solve $D = \sqrt{4 Q_g / (\pi V_a)}$.

**Traps & conventions.** Do not apply $C_v$ when the stem already states the actual or allowable velocity; subtract ash from coal mass before converting to $\text{kg/s}$; remember $h_g = h_w/\rho_g$ is metres of gas.

**Sanity check.** Industrial stacks typically run $V_a \approx 6$ to $12\ \text{m/s}$ and $D \approx 0.8$ to $4.0\ \text{m}$.

### Pattern 3: Altitude correction for an existing or sea-level stack

**Spot it.** Same draft $h_w$ and mass flow $\dot m_g$ moved from sea level ($P_1$) to elevation $z$ ($P_2$).

**3-Minute Steps.**

1. Find local barometric pressure $P_2$ (from standard atmosphere $P_2 = 101.325(1 - 2.25577 \times 10^{-5} z)^{5.2559}$ or given barometer reading).
2. Scale height by $H_2 = H_1 (P_1 / P_2)$ (at constant temperatures and required draft).
3. Scale diameter by $D_2 = D_1 \sqrt{P_1 / P_2}$ (at constant mass flow, temperature and design velocity).

**Traps & conventions.** Both $H$ and $D$ **increase** with altitude; do not invert the pressure ratio.

**Sanity check.** At $1524\ \text{m}$ ($5000\ \text{ft}$), $P_2/P_1 \approx 0.832$, so $H$ grows by roughly $20\ \%$ and $D$ grows by roughly $10\ \%$.

### Pattern 4: Draft fan power and exit velocity

**Spot it.** Given fan static head $h_s$, velocity head $h_v$ (in $\text{mm}$ or $\text{cm H}_2\text{O}$), air/gas state, and efficiency $\eta_{\text{fan}}$ or shaft power.

**3-Minute Steps.**

1. **SI route:** Add heads $h_t = h_s + h_v$ (in $\text{m H}_2\text{O}$), convert via $\Delta P_t = \rho_w g h_t$ ($\text{Pa}$), and solve $P_{\text{fan}} = Q\,\Delta P_t / \eta_{\text{fan}}$. Find exit speed from $\Delta P_v = \rho_w g h_v = \tfrac{1}{2}\rho V^2$.
2. **Capote gravitational route:** Convert $\Delta P_s$ to $\text{cm H}_2\text{O}$ and $Q$ to $\text{m}^3/\text{min}$, then $\text{HP}_t = Q\,\Delta P_t / 450$ and $\text{HP}_s = Q\,\Delta P_s / 450$ in metric hp.

**Traps & conventions.** Use the local $g$ when stated (e.g., $9.67\ \text{m/s}^2$ in Sample Problem 16); never divide by static air hp when computing fan efficiencies (divide by shaft hp).

**Sanity check.** $1\ \text{metric hp} = 0.7355\ \text{kW}$; $e_{ft}$ is always slightly higher than $e_{fs}$ and both lie below $100\ \%$.

### Pattern 5: Gas-loop friction loss and available draft per 30 m

**Spot it.** Asks for duct/breeching friction loss $D$ or available draft per $30\ \text{m}$ ($D_{30}$) for a brick chimney or steel stack.

**3-Minute Steps.**

1. For a duct/breeching of length $H$: pick $f$ ($0.005$ air/steel, $0.007$ air/masonry, $0.014$ flue gas), compute hydraulic radius $R = A/P_{\text{wet}}$ ($D_{\text{duct}}/4$ for round), and evaluate $D = (\rho/10)(f V^2 H)/(2g R)$ in $\text{cm H}_2\text{O}$.
2. For $D_{30}$: pick $k = 2.7$ (brick) or $2.4$ (steel), plug $\rho_a, \rho_g$ ($\text{kg/m}^3$), $V$ ($\text{m/s}$), and $Q_g$ ($\text{m}^3/\text{s}$) into $D_{30} = k(\rho_a - \rho_g) - 0.007578\,\rho_g\sqrt{V^5/Q_g}$.

**Traps & conventions.** Both formulas output **$\text{cm H}_2\text{O}$**; multiply by $10$ to compare against theoretical draft in $\text{mm H}_2\text{O}$.

**Sanity check.** $D_{30}$ is typically $55\ \%$ to $75\ \%$ of the theoretical $30\ \text{m}$ draft $3.0(\rho_a - \rho_g)$.

## Appendix A. Formula sheet

| Quantity | Formula | Units and notes |
|---|---|---|
| Air density | $\rho_a = P/(R_a T_a)$ | $\text{kg/m}^3$; $P$ in $\text{kPa}$, $R_a = 0.287\ \text{kJ/(kg}\cdot\text{K)}$, $T_a$ in $\text{K}$ |
| Flue gas density | $\rho_g = P/(R_g T_g)$ | $\text{kg/m}^3$; $R_g = 8.314/M$ (default $0.287$ if unstated) |
| Gas constant (English) | $R_g = 1545/M$ | $\text{ft}\cdot\text{lbf/(lbm}\cdot{}^\circ\text{R)}$ |
| Theoretical draft head | $h_w = (\rho_a - \rho_g)H$ | $\text{mm H}_2\text{O}$ ($= \text{kg/m}^2$) |
| Draft split | $h_w = h_a + h_f$ | available draft + chimney friction loss |
| Draft pressure (SI) | $\Delta P = (\rho_a - \rho_g)gH = 9.81\,h_w$ | $\text{Pa}$ ($0.00981\,h_w$ in $\text{kPa}$) |
| Draft shortcut (sea level) | $h_w = 353\,H(1/T_a - 1/T_g)$ | $\text{mm H}_2\text{O}$ at $101.325\ \text{kPa}$, $R = 0.287$ |
| Gas-column draft head | $h_g = h_w/\rho_g = H(\rho_a/\rho_g - 1)$ | $\text{m}$ of hot flue gas |
| Theoretical gas velocity | $V_t = \sqrt{2g\,h_w/\rho_g} = \sqrt{2g\,h_g}$ | $\text{m/s}$ |
| Actual gas velocity | $V_a = C_v V_t = (0.30\ \text{to}\ 0.50)\,V_t$ | $\text{m/s}$; usual default $C_v = 0.40$ |
| Flue gas mass flow | $\dot m_g = \dot m_a + \dot m_f - \dot m_{\text{ash}}$ | $\text{kg/s}$; $\dot m_f(\text{A/F} + 1)$ when ash neglected |
| Flue gas volume flow | $Q_g = \dot m_g R_g T_g/P = \dot m_g/\rho_g$ | $\text{m}^3/\text{s}$ |
| Chimney diameter | $D = \sqrt{4Q_g/(\pi V_a)}$ | $\text{m}$; top diameter for a tapering chimney |
| Chimney height | $H = h_w/(\rho_a - \rho_g)$ | $\text{m}$ |
| Fan power (SI) | $P_{\text{fan}} = Q\,\Delta P_t/\eta_{\text{fan}}$; $\Delta P_t = \rho_w g(h_s + h_v)$ | $\text{kW}$ with $Q$ in $\text{m}^3/\text{s}$, $\Delta P_t$ in $\text{kPa}$ |
| Maximum discharge condition | $T_g/T_a = 2(m + 1)/m$ | $m$ = $\text{kg}$ air per $\text{kg}$ fuel |
| Chimney thermal efficiency | $\eta_{\text{ch}} = g h_g/[c_p(T_g - T_g')]$ | dimensionless (typically $< 0.2\ \%$) |
| Friction draft loss | $D = (\rho/10)\,f V^2 H/(2g R)$ | $\text{cm H}_2\text{O}$; $R = A/P_{\text{wet}}$ ($D_{\text{duct}}/4$ round) |
| Fan work (gravitational) | $W = v\,\Delta P_s + (V_2^2 - V_1^2)/(2g)$ | $\text{kg}\cdot\text{m/kg}$; $\Delta P_s$ in $\text{kg/m}^2$ |
| Air horsepower (metric) | $\text{HP} = Q\,\Delta P/450$ | metric hp; $Q$ in $\text{m}^3/\text{min}$, $\Delta P$ in $\text{cm H}_2\text{O}$ |
| Fan efficiencies | $e_{ft} = \text{HP}_t/\text{SHP}$; $e_{fs} = \text{HP}_s/\text{SHP}$ | $e_{mn} = \text{actual draft} / \text{theoretical draft}$ |
| Available draft per 30 m | $D_{30} = k(\rho_a - \rho_g) - 0.007578\,\rho_g\sqrt{V^5/Q_g}$ | $\text{cm H}_2\text{O}$; $k = 2.7$ brick, $2.4$ steel |

Unit anchors: $1\ \text{mm H}_2\text{O} = 1\ \text{kg/m}^2 = 9.81\ \text{Pa}$; $1\ \text{cm H}_2\text{O} = 10\ \text{kg/m}^2 = 0.0981\ \text{kPa}$; $1\ \text{in H}_2\text{O} = 25.4\ \text{mm H}_2\text{O} = 249.1\ \text{Pa}$; $1\ \text{metric hp} = 75\ \text{kg}\cdot\text{m/s} = 0.7355\ \text{kW}$; $P/R_a = 101{,}325/287 = 353$.

## Appendix B. Board traps

1. **Draft unit slip:** $(\rho_a - \rho_g)H$ is already in $\text{mm H}_2\text{O}$ ($\text{kg/m}^2$), whereas multiplying by $9.81$ gives pascals.
2. **Temperature scale:** Always convert both $T_a$ and $T_g$ to Kelvin before computing gas densities.
3. **Barometric pressure at altitude:** Use the stated local barometric pressure (for example, $96.53\ \text{kPa}$ in ALCO Nos. 5 and 6) for both $\rho_a$ and $\rho_g$ instead of defaulting to $101.325\ \text{kPa}$.
4. **Gas column versus water column:** The head $h_w/\rho_g$ inside $V_t = \sqrt{2g(h_w/\rho_g)}$ is a column of hot flue gas in metres.
5. **Actual versus theoretical velocity:** Always size chimney diameter with $V_a = C_v V_t$ ($C_v = 0.30$ to $0.50$, default $0.40$); when a stem already states an allowable or actual velocity (ALCO Nos. 3 and 4), use it directly without applying $C_v$ again.
6. **Flue gas mass balance:** Total flue gas mass equals air plus fuel minus ash ($\dot m_g = \dot m_a + \dot m_f - \dot m_{\text{ash}}$); ash remains in the furnace and never enters the chimney (ALCO No. 4).
7. **Tapering chimney sizing:** Always solve for the smallest diameter at the top exit, where velocity is highest.
8. **Furnace gauge pressure:** Forced draft runs above atmospheric, induced draft runs below atmospheric, and balanced draft holds the furnace slightly below atmospheric ($-1$ to $-5\ \text{mm H}_2\text{O}$).
9. **Altitude effect:** Moving a plant to higher elevation makes the stack both taller ($H \propto P_1/P_2$) and wider ($D \propto \sqrt{P_1/P_2}$) for the same draft and mass flow.
10. **Heat-recovery penalty:** Adding an economizer or air preheater cools the flue gas (lowering buoyancy) and adds gas-side resistance. Mechanical fans become necessary because a natural stack would need about $550\ \text{m}$ (ALCO No. 7).
11. **Chimney versus stack terminology:** Brick or concrete structures are chimneys ($k = 2.7$), whereas steel plate structures are stacks ($k = 2.4$); their two functions are gas dispersion at height and natural draft production.
12. **Centimetres of water conversion:** Convert $\text{cm H}_2\text{O}$ to $\text{kg/m}^2$ ($\times 10$) or $\text{kPa}$ ($\times 0.0981$) before dividing by $(\rho_a - \rho_g)$.
13. **Capote air horsepower typo:** $\text{HP} = Q\,\Delta P/450$ requires $Q$ in $\text{m}^3/\text{min}$ and $\Delta P$ in $\text{cm H}_2\text{O}$ to give metric hp (not cfm as misprinted in Capote & Mandawe).
14. **Fan efficiency denominator:** Both total and static fan efficiencies divide air horsepower by **shaft horsepower** (not static horsepower as misprinted on p. 483 of Capote & Mandawe).
15. **Mean gas temperature:** When both entering and leaving stack temperatures are given (ALCO Nos. 5 and 6), average them to find $\rho_g$; when an average chimney temperature is explicitly stated alongside entering temperature (ALCO No. 9), use the average chimney temperature.
16. **Gravimetric versus volumetric analysis:** Mass fractions give $1/M = \sum w_i/M_i$ (ALCO No. 5), whereas mole/volume fractions give $M = \sum y_i M_i$.
17. **Friction as a percentage of theoretical draft:** If stack friction takes $15\ \%$ of theoretical draft, then $h_w = h_a / 0.85$ (never $1.15\,h_a$).
18. **Printed solution slips in ALCO:** ALCO No. 3 prints $R = 0.287$ in the stem but types $0.278$ on one line before reverting to the $0.287$ volume flow; ALCO No. 7 prints $\rho_a = 1.189$ where $1.181$ is correct.

## Appendix C. Source index

**Agulan, Lesson 2.3 Draft System (28 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; midterm topics | Not used |
| 3 | Learning objectives | Overview |
| 4 | Draft; draft loss | §1 |
| 5 to 6 | Necessity of draft; draft system figure | §1 (`9.6-01-draft-system-gas-path.webp`) |
| 7 | Types of draft: natural, mechanical | §2 |
| 8 to 10 | Forced, induced, balanced draft | §2; footnote `balanced` |
| 11 | Resistances to the flow of air and flue gas | §1 |
| 12 to 13 | Flue gas treatment process | [[Combustion and Flue Gas Analysis]] |
| 14 to 20 | Fans and blowers | [[Fans and Blowers]] |
| 21 to 23 | Chimney and stack; functions | §3 (`9.6-06-power-plant-chimneys.webp`) |
| 24 to 25 | Performance of fan; sample problems (title) | [[Fans and Blowers]] |
| 26 | Chimney or stack (pressure columns figure) | §4 (`9.6-07-stack-pressure-columns.webp`) |
| 27 | Sample problems (title) | Not used; problems from L2.0 PS handout |
| 28 | Closing slide | Not used |

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 13 to 14 | Draught system: natural, induced, forced, balanced | §1, §2 |
| 16, problem 16 | Forced draft fan | §5 Worked Example 5 |
| 17, problem 17 | Stack at sea level and altitude | §5 Worked Example 4; footnote `ps17-velocity` |

**Capote & Mandawe, IPE Reviewer, Chapter 16 Chimney (pp. 595 to 596)**

| Page | Content | Placed in |
|---|---|---|
| 595 | Chimney, stack, functions; densities of air and flue gas | §3, §4.1; footnote `rg-misprint` |
| 596 | Draft head; volume flow; theoretical and actual velocity; diameter; tapering rule | §4.2, §4.3; Worked Examples 1 to 3 |

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 9 Gas Loop (pp. 481 to 484)**

| Page | Content | Placed in |
|---|---|---|
| 481 | Functions of the gas loop; flue gas cleaning equipment; draft nomenclature | §6, §6.1 (`9.6-10-gas-loop-path.webp`) |
| 482 | Friction draft loss; fan work; total air horsepower | §6.2; footnote `ahp-units`; Worked Examples 6 and 7 |
| 483 | Static air horsepower; fan efficiencies; available draft per 30 m | §6.2; footnotes `fan-eff`, `d30`; Worked Examples 6 and 7 |
| 484 | Symbols of available draft formula; pressure increment and gas velocity | §6.2; footnote `c-coef` |

**Mallare, 02.5 Steam Power Plant Cont. v1.1 (slides 60 to 73)**

| Slides | Content | Placed in |
|---|---|---|
| 60 | Section divider | Not used |
| 61 | Purpose of draught; natural draught | §2 (`9.6-02-natural-draft-chimney.webp`) |
| 62 | Mechanical draught systems | §2 (`9.6-03`, `9.6-04`, `9.6-05` `.webp`) |
| 63 | Draught system and chimneys | §3 (`9.6-08-tall-chimney.webp`) |
| 64 | Theoretical natural draft; fan power | §4.2, §5 |
| 65 to 66 | Chimney formulas | §4 |
| 67 to 69 | Draft System 1 (forced draft fan) | §5 Worked Example 5 |
| 70 to 73 | Draft System 2 (stack at altitude) | §5 Worked Example 4 |

**ALCO, PIPE ALCO Book, Chimney (printed pp. 220 to 225)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 220 | Chimney No. 3 | §4.3 Worked Example A1; footnote `c3` |
| 220 to 221 | Chimney No. 4 | §4.3 Worked Example A2 |
| 221 to 223 | Chimney Nos. 5 and 6 | §4.3 Worked Example A3; footnote `c6-velocity` |
| 223 | Chimney No. 7 | §4.2 Worked Example A4; footnote `c7` |
| 224 | Chimney No. 8 | §4.2 Worked Example A5; footnote `c8` |
| 224 to 225 | Chimney No. 9 | §4.2 Worked Example A6 |

**Labra, Power Plant Engineering Reviewer (pp. 45, 51, 61) & PIPE Reviewer Day 7 Lesson (pp. 25 to 29)**

| Source & page | Content | Placed in |
|---|---|---|
| Labra, p. 45 | Breeching and baffles definitions; FD and ID fan roles | §1 |
| Labra, p. 51 | Gas loop draft nomenclature and Capote formula summary | §6.1, §6.2 |
| Labra, p. 61 | Chimney summary, mean temperature, velocity coefficient $C_v = 0.30$ to $0.50$ ($0.40$ default) | §4.1, §4.3 |
| PIPE Day 7, pp. 25 to 28 | Chimney/stack definitions, $h_w = h_a + h_f$, English $R = 1545/M$, furnace mass balance | §3, §4.1, §4.2, §4.3 |
| PIPE Day 7, p. 29 | Two chimney height board variants (25.78 cm H₂O; 6.2 cm H₂O with 12 % friction) | §4.2 Worked Examples A4 and A5 notes |

**Figures embedded (`.webp` in `Images/`)**

| File | Section | Origin |
|---|---|---|
| `9.6-01-draft-system-gas-path.webp` | §1 | Agulan L2.3, slide 6 (converted to WebP) |
| `9.6-02-natural-draft-chimney.webp` | §2 | Mallare Deck 2.5, slide 61 (converted to WebP) |
| `9.6-03-forced-draught-system.webp` | §2 | Mallare Deck 2.5, slide 62 (converted to WebP) |
| `9.6-04-induced-draught-system.webp` | §2 | Mallare Deck 2.5, slide 62 (converted to WebP) |
| `9.6-05-balanced-draught-system.webp` | §2 | Mallare Deck 2.5, slide 62 (converted to WebP) |
| `9.6-06-power-plant-chimneys.webp` | §3 | Agulan L2.3, slide 22 (converted to WebP) |
| `9.6-08-tall-chimney.webp` | §3 | Mallare Deck 2.5, slide 63 (converted to WebP) |
| `9.6-07-stack-pressure-columns.webp` | §4 | Agulan L2.3, slide 26 (converted to WebP) |
| `draft-chimney-buoyancy-taper.webp` | §4.2 | Drawn for this pack (hydrostatic balance and $D_{\text{top}}$ geometry) |
| `9.6-09-draft-fan-arrangements.webp` | §5 | Drawn from Agulan L2.3, slides 7 to 10 (converted to WebP) |
| `draft-temperature-altitude-curves.webp` | §5.1 | Plotted in Python from ideal-gas draft and discharge equations |
| `9.6-10-gas-loop-path.webp` | §6 | Drawn from Capote & Mandawe p. 481 (converted to WebP) |

[^balanced]: The lesson (slide 10) defines balanced draft as the condition "when the static pressure is equal to the atmospheric pressure." In practice the FD and ID fans are set to hold the furnace slightly below atmospheric, about 1 to 5 mm of water of suction, as Mallare Deck 2 (slide 19) and the handout (p. 14) state, so that any leakage is of air into the furnace rather than of flame and gas out of it.

[^rg-misprint]: The list of symbols under the flue gas density on page 595 of Capote & Mandawe IPE reads "$R_a$ = gas constant of flue gas." The formula above it correctly uses $R_g$; the symbol in the list is a misprint.

[^ps17-velocity]: The problem gives no gas velocity, and the diameter cannot be found without one. The source solution assumes a design velocity of 7.62 m/s (25 ft/s), which is used here. Following Capote & Mandawe's chain instead, $V_t = \sqrt{2g(h_w/\rho_g)} = \sqrt{2(9.81)(25.4/0.7202)} = 26.3$ m/s, and at 40 % of that, $V_a = 10.5$ m/s and $D_1 = 2.76$ m. A board item of this form states the velocity or the velocity fraction.

[^ahp-units]: The chapter (pp. 482 to 483) gives $Q$ as the "gas flow rate, cfm." The constant 450 belongs to $Q$ in **m³/min** with $\Delta P$ in cm of water: 1 cm of water is 10 kg/m², so the power is $(Q/60)(10\,\Delta P)$ kg·m/s, and dividing by 75 kg·m/s per metric horsepower gives $Q\,\Delta P/450$. With $Q$ in cfm and $\Delta P$ in cm of water the constant would be about 16,140 for horsepower (6356 with $\Delta P$ in inches of water). Worked Example 7 confirms the metric reading by computing the same power from the fan work.

[^fan-eff]: The chapter (p. 483) prints both efficiencies with "Static Hp" in the denominator. With that denominator the total efficiency would be the ratio of total to static air horsepower, which is greater than 1, and the static efficiency would always be exactly 1. Both are ratios of an air horsepower to the power supplied, the **shaft** (brake) horsepower, as in [[Fans and Blowers]]; "Static" is taken as a misprint for "Shaft".

[^d30]: The formula (p. 483) contains a symbol $d_g$ that the list of symbols does not define; the list defines $\rho_g$ instead. The friction term is the draft loss formula of p. 482 applied to 30 m of round chimney with $f = 0.014$: $(\rho_g/10)(0.014)(30)V^2/[2g(D/4)]$ with $D = \sqrt{4Q_g/(\pi V)}$ gives $0.00759\,\rho_g\sqrt{V^5/Q_g}$, which matches the printed 0.007578. So $d_g$ is the gas density $\rho_g$.

[^c-coef]: The chapter defines $H$ as "height" and $C$ as a "constant" (p. 484). In a relation between a pressure difference and a velocity, $H$ is the head of the flowing gas equivalent to the pressure difference that is turned into velocity, $(P_1 - P_2)/(\rho g)$ with $P_1$ upstream, and $C$ is the velocity (discharge) coefficient that accounts for the losses; with $C = 1$ the relation is Bernoulli's equation for a frictionless, incompressible flow.

[^c3]: The stem gives $R = 0.287$. The solution line first writes 0.278 and gets 11.74 m³/s, then the next line uses 12.12 m³/s, which is the 0.287 value, and the diameter 1.39 m follows from 12.12. With 0.278 the diameter would be 1.37 m. 1.39 m is the book's answer and matches the stem's $R$.

[^c6-velocity]: No. 5 asks the height and No. 6 the diameter, with the same stem; they are joined here as parts (a) and (b). The stem of No. 6 does not give the ratio of actual to theoretical velocity; the book takes 40 %. With 30 % the diameter would be 1.10 m and with 50 % 0.85 m. The book prints $h_w = 26.30$ m of gas and $V_t = 22.716$ m/s.

[^c7]: The book prints $\rho_a = 1.189\ \text{kg/m}^3$ and then uses 1.18 in the division, so the printed answer, 550 m, comes from 1.18. The correct $\rho_a$ is 1.181 and gives 549 m. Using the typed 1.189 would give 538 m (choice B, 535, would then be closest), so the slip does matter to the choice. The draft 21.78 cm of water is treated as 217.8 kg/m².

[^c8]: The book writes $h_w = 6.239 + 0.15\,h_w$, which solves to 7.340 cm. It converts to kPa as $(0.0734)(9.81) = 0.72$ kPa, with $\rho_a = 1.2$ and $\rho_g = 0.867$ and the stack height 220 m; unrounded densities give 219 m.
