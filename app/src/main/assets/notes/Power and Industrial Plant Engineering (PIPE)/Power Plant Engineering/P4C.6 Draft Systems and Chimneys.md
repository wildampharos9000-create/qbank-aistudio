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
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Ch. 16 Chimney: pp. 595-596 (carried over from the superseded Chimney and Draft 1-Night pack)"
  - "Mallare, 02.5_Steam Power Plant Cont. v1.1: slides 60-73 (carried over from the superseded 3-Day pack)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 9 Gas Loop: pp. 481-484"
  - "ALCO, PIPE ALCO Book, Chimney Nos. 3 to 9 (PDF pp. 114 to 116, printed pp. 220 to 225)"
status: unread
board-subject: PIPE
tags:
  - Boilers-and-steam-generators
semester: 4th Year - 1st Semester
---

# Draft Systems and Chimneys

> [!abstract] Overview
> - **Draft:** what it is, why a boiler needs it, and what resists the flow of air and gas.
> - **Types of draft:** natural (chimney only) and mechanical (forced, induced, balanced), with the furnace pressure each produces.
> - **Chimneys and stacks:** definitions and functions.
> - **The chimney calculation chain:** air and gas densities, draft head in millimetres of water, theoretical and actual gas velocity, volume flow, height and diameter.
> - **Draft and fans together:** what heat recovery costs in natural draft, and the fan power that makes up the difference.
> - **The gas loop:** its functions, flue gas cleaning equipment, the draft nomenclature, and the gas loop formulas (friction draft loss, fan work, air horsepower, fan efficiencies, available draft per 30 m of chimney).
> - **Worked examples:** a complete chimney sizing, the handout's stack at sea level and at altitude, its forced-draft fan, and two practice problems on the gas loop formulas.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.3 Draft System* (NEUST ME 414, 28 slides) and pages 13 to 14 and problems 16 to 17 of the *Lesson 2.0 Problem Solving* handout (cited as L2.0 PS); Capote & Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 16 *Chimney*, pp. 595 to 596 (cited as Capote & Mandawe IPE); Engr. Darren Efren D.C. Mallare, *02.5 Steam Power Plant Cont. v1.1*, slides 60 to 73 (cited as Mallare Deck 2.5); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 9 *Gas Loop*, pp. 481 to 484 (cited as Capote & Mandawe). The fan slides of Lesson 2.3 are in [[P3C.2 Fans and Blowers]], and its flue gas treatment slides in [[P3B.2 Combustion and Flue Gas Analysis]].

**How to read this pack.** Sections 1 to 3 are description. Section 4 is one continuous calculation, from densities to chimney diameter, and should be read in order; the unit discussion in 4.2 is where most errors on this topic come from. Section 5 joins the chimney to the fans. Section 6 is the gas loop chapter of Capote & Mandawe: definitions first, then its formulas, in the kilogram-force units the chapter uses.

**Assumed background.** Ideal-gas density $\rho = P/(RT)$; pressure as a column of liquid, $\Delta P = \rho g h$; air-fuel ratio ([[P3B.2 Combustion and Flue Gas Analysis]]); fan power ([[P3C.2 Fans and Blowers]]).

---

## 1. Draft

> [!info] Draft (draught)
> The difference in pressure between the combustion products inside the boiler furnace and the cold air outside. For a chimney it is the difference between the pressure of the column of outside air and that of the column of hot flue gas inside the chimney, over the chimney height *(Agulan L2.3, slide 4)*. More generally, draft is the pressure difference between two points that causes air and gas to flow between them *(Agulan L2.0 PS, p. 13)*.

> [!info] Draft loss
> The pressure lost by friction between two points in the gas flow path *(Agulan L2.3, slide 4)*. The draft available must equal the sum of the draft losses along the path plus the velocity head at exit.

**Necessity of draft** *(Agulan L2.3, slide 5)*:

1. To force enough air through the combustion chamber for proper combustion of the fuel.
2. To draw the hot flue gas out of the combustion chamber.
3. To discharge the products of combustion to the atmosphere after heat has been recovered in the superheater, economizer and air heater.

![[9.6-01-draft-system-gas-path.png|550]]
*Draft system: the FD fan supplies air from the atmosphere through the air preheater to the furnace; the flue gas passes through the air preheater and ESP and is drawn by the ID fan into the chimney. Agulan L2.3, slide 6.*

**Resistances to the flow of air and flue gas** *(Agulan L2.3, slide 11)*. The draft system must overcome the resistance of:

| | |
|---|---|
| 1. Ducts | 7. Dampers |
| 2. Stacks and chimney | 8. Air preheater |
| 3. Boiler passages | 9. Economizer |
| 4. Baffles | 10. Soot and ash accumulated in the gas passages |
| 5. Fuel beds | 11. The rate of combustion required |
| 6. The type of boiler and its setting | |

The resistance grows roughly with the square of the gas velocity, so it rises steeply as the boiler is loaded; and every heat recovery surface added to the gas path adds resistance while it also cools the gas. Both effects are behind the change from natural to mechanical draft in large plants.

---

## 2. Types of draft

> [!info] Natural draft
> Draft produced by the chimney alone. The hot flue gas in the chimney is less dense than the cooler ambient air, and the difference in the weights of the two columns creates a pressure difference that moves the gas out into the atmosphere *(Agulan L2.3, slide 7; Mallare Deck 2.5, slide 61)*.

![[9.6-02-natural-draft-chimney.png|650]]
*Natural draft: atmospheric air enters at grate level, the gas passes through the boiler, economiser and air preheater, and rises in the chimney of height $H$ from the base pressure $P_1$ to the top pressure $P_2$. Mallare Deck 2.5, slide 61.*

Natural draft has its limits. It depends on the outside air temperature, the flue gas temperature and the chimney height, and it cannot be controlled readily. A modern boiler has high rates of heat transfer, deep tube banks and heat recovery equipment, and its draft losses are far larger than a chimney of reasonable height can supply; natural draft is used only for small boilers *(Agulan L2.0 PS, p. 13; Mallare Deck 2.5, slide 61)*.

> [!info] Mechanical (artificial) draft
> Draft produced by the action of steam or air jets, or of fans and blowers *(Agulan L2.3, slide 7)*. It is independent of the outside conditions and of the chimney height, and so it is more economical and easier to control for all but small boilers *(Agulan L2.0 PS, p. 13)*.

| Type | How it is produced | Furnace pressure | Notes |
|---|---|---|---|
| Forced draft | A forced draft (FD) fan at the base of the boiler pushes air through the air heater into the furnace; dampers control the air quantity | Above atmospheric *(Agulan L2.3, slide 8)* | The fan handles clean, cold air; flame and gas leak out of any opening |
| Induced draft | An induced draft (ID) fan, usually near the base of the stack, draws the gas out of the boiler; also by the stack effect of the chimney, or by a steam jet in the smoke box (locomotives) | Below atmospheric *(Agulan L2.3, slide 9)* | The fan handles hot, dusty gas, so it is larger and must resist erosion |
| Balanced draft | FD and ID fans together: the FD fan overcomes the resistance of the air path and fuel bed, the ID fan that of the gas path | Slightly below atmospheric, about $-1$ to $-5$ mm of water[^balanced] | Standard for large boilers |

*(Agulan L2.3, slides 7 to 10; Agulan L2.0 PS, pp. 13 to 14; Mallare Deck 2.5, slide 62)*

![[9.6-03-forced-draught-system.png|600]]
*Forced draught system: a blower at the base forces air under the grate. Mallare Deck 2.5, slide 62.*

![[9.6-04-induced-draught-system.png|600]]
*Induced draught system: the blower (ID fan) between the air preheater and the stack draws the gas through the boiler. Mallare Deck 2.5, slide 62.*

![[9.6-05-balanced-draught-system.png|600]]
*Balanced draught system: FD blower at the air inlet and ID blower before the stack. Mallare Deck 2.5, slide 62.*

The stack of a mechanical-draft plant still produces some natural draft, and in an induced-draft system the stack supplies the low draft needs while the fans meet the higher ones *(Agulan L2.3, slide 9)*.

> [!tip] Quick fact
> Forced draft: furnace above atmospheric. Induced: below. Balanced: slightly below, not exactly atmospheric.

---

## 3. Chimneys and stacks

> [!info] Chimney and stack
> A **chimney** is a gas passage, normally of brick or concrete, used to expel flue gas to the atmosphere and to produce natural draft. A **stack** is the name given to a chimney built of steel plate *(Agulan L2.3, slide 21; Mallare Deck 2.5, slide 63; Capote & Mandawe IPE p. 595)*. Together they are the system that conveys smoke or flue gas to an elevation above the surrounding objects *(Agulan L2.3, slide 21)*.

**Functions of the chimney** *(Agulan L2.3, slide 23; Capote & Mandawe IPE p. 595)*:

1. To dispose of the flue gases at a suitable height, so that no pollution occurs in the vicinity.
2. To produce the draft needed for the flow of the gases.

![[9.6-06-power-plant-chimneys.jpg|550]]
*Chimneys of a coal-fired power station. Agulan L2.3, slide 22.*

In a plant with fans, the first function usually decides the height: the stack is as tall as the dispersion of the flue gas requires, and whatever draft it produces reduces the work of the ID fan.

![[9.6-08-tall-chimney.jpg|300]]
*A tall power station chimney. Mallare Deck 2.5, slide 63.*

> [!tip] Quick fact
> - Chimney: brick or concrete. Stack: steel.
> - Two functions of a chimney: dispersion of the gases at height, and draft.

---

## 4. The chimney calculation

![[9.6-07-stack-pressure-columns.png|280]]
*Flue gas stack: the outside air column from $P_a$ down to $P_1$ is heavier than the hot gas column inside from $P_a$ down to $P_2$, so $P_1$ is greater than $P_2$, and air is pushed in at the base. Agulan L2.3, slide 26.*

### 4.1 Densities

> [!info] Densities of air and flue gas
> Both are found from the ideal-gas equation at the barometric pressure *(Capote & Mandawe IPE p. 595; Mallare Deck 2.5, slide 65)*.
>
> Formula: $\rho_a = \dfrac{P}{R_a T_a}$; $\quad \rho_g = \dfrac{P}{R_g T_g}$[^rg-misprint]
>
> Units: $\rho$ in kg/m³ with $P$ in kPa, $R$ in kJ/kg·K, $T$ in K.
>
> Example: when $R_g$ is not given, the flue gas constant is usually taken as that of air, $0.287\ \text{kJ/kg·K}$; a real flue gas lies between about 0.27 and 0.29 kJ/kg·K depending on its CO₂ and water content.

Both densities use the same barometric pressure, because the pressure inside the chimney differs from the atmospheric pressure by only the draft, a few hundred pascals. The densities differ through the temperatures, and through the gas constants.

> [!tip] Quick fact
> Absolute temperatures in every density, and the same barometric pressure for both.

### 4.2 Draft head

> [!info] Draft head
> The difference between the weights of a column of outside air and a column of flue gas, both of the chimney height, per unit area *(Capote & Mandawe IPE p. 596; Mallare Deck 2.5, slide 65)*.
>
> Formula: $h_w = (\rho_a - \rho_g)H$
>
> Units: with $\rho$ in kg/m³ and $H$ in m, $h_w$ is in kg/m², which is numerically the draft in **millimetres of water** ($1\ \text{kg/m}^2$ of water is a column 1 mm high). In pascals, $\Delta P = (\rho_a - \rho_g)gH = 9.81\,h_w$.
>
> Example: $\rho_a - \rho_g = 0.54\ \text{kg/m}^3$ and $H = 30\ \text{m}$ give $h_w = 16.2\ \text{mm}$ of water, or 159 Pa.

The two ways of writing the draft come from the two unit systems. In SI the pressure difference at the base is $\Delta P = (\rho_a - \rho_g)gH$ in Pa. The older gravitational system drops $g$ and gives the result in kgf/m², which equals millimetres of water. **The number $(\rho_a - \rho_g)H$ is already the draft in mm of water**; multiplying it by 9.81 gives pascals, not millimetres.

| Form | Where it appears (ALCO) | Relation to $h_w$ in mm of water |
|---|---|---|
| kPa | Chimney No. 5, No. 6, No. 8 | $\Delta P = 0.00981\,(\rho_a - \rho_g)H$ in kPa, since $1\ \text{mm of water} = 9.81\ \text{Pa} = 0.00981\ \text{kPa}$ |
| cm of water | No. 7, No. 8 | $1\ \text{cm of water} = 10\ \text{mm} = 10\ \text{kg/m}^2$ |
| kg/m² or a gauge-fluid height | No. 9 | $h_w = h\,\rho_{fluid}$, here $0.02286 \times 994.78 = 22.74\ \text{kg/m}^2$ |

When the flue gas has the same gas constant as air, $\rho = P/(RT)$ gives the theoretical draft directly from the temperatures *(Mallare Deck 2.5, slide 64)*:

$$h_w = \frac{P}{R}\left(\frac{1}{T_a} - \frac{1}{T_g}\right)H = 353\,H\left(\frac{1}{T_a} - \frac{1}{T_g}\right)\ \text{mm of water}$$

since $P/R = 101{,}325/287 = 353$ at standard pressure. Where the gas is taken as $(m+1)$ kg of products for every $m$ kg of air, a common refinement is $h_w = 353\,H\left[\dfrac{1}{T_a} - \dfrac{m+1}{m}\cdot\dfrac{1}{T_g}\right]$.

The draft is also expressed as a **column of hot gas**, the height of flue gas that the draft would support:

$$h_g = \frac{h_w}{\rho_g} = H\left(\frac{\rho_a}{\rho_g} - 1\right)\ \text{m of gas}$$

> [!tip] Quick fact
> $(\rho_a - \rho_g)H$ is already in mm of water; multiplying by 9.81 gives Pa.

> [!example] Worked Example A4. Stack height when the economizer and air heater take up the draft (ALCO, ME Board Apr. 1995)
> A steam generator with economizer and air heater has an overall draft loss of 21.78 cm of water. If the stack gases are at 177 °C, and if the atmosphere is at 101.3 kPa and 26 °C, what theoretical height of stack in meters is needed when no draft fan is used? Assume that the gas constant for the flue gases is the same as for air. *(ALCO, Chimney No. 7, p. 223)*[^c7]
>
> **Densities** ($R = 0.287$)
>
> $\rho_a = \dfrac{101.325}{(0.287)(26 + 273)} = 1.181\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.3}{(0.287)(177 + 273)} = 0.784\ \text{kg/m}^3$
>
> **Draft.** $21.78\ \text{cm} = 217.8\ \text{kg/m}^2$
>
> $H = \dfrac{217.8}{\rho_a - \rho_g} = \dfrac{217.8}{1.181 - 0.784} = 549\ \text{m}$
>
> > [!success] Answer
> > About 550 m (choice D).
>
> The answer shows why a plant with an economizer and an air heater needs a fan: a natural-draft stack alone would have to be more than 500 m high. This is the same point as Worked Example 2.

> [!example] Worked Example A5. Stack height when friction takes 15 % of the theoretical draft (ALCO, ME Board Oct. 1995)
> If the actual draft required for a furnace is 6.239 cm of water and the frictional losses in the stack are 15 % of the theoretical draft, calculate the required stack height in meters. Assume that the flue gas has an average temperature of 149 °C and a molecular weight of 30, and the air temperature is 21 °C. *(ALCO, Chimney No. 8, p. 224)*[^c8]
>
> **Theoretical draft.** Required draft = theoretical draft − friction loss $= h_w - 0.15\,h_w$
>
> $h_w = \dfrac{6.239}{0.85} = 7.340\ \text{cm of water} = 73.40\ \text{kg/m}^2 = 0.7201\ \text{kPa}$
>
> **Densities** (101.325 kPa)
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
> > About 220 m (choice C). The book's rounded densities 1.2 and 0.867 give 220 m.

> [!example] Worked Example A6. Stack height from a draft read on a gauge (ALCO, ME Board Apr. 1998)
> A steam boiler plant consumes 9000 kg of coal per hour and produces 20 kg of dry flue gases per kg of coal fired. The outside air temperature is 32 °C, the average temperature of the flue gas entering the chimney is 343 °C and the average temperature of the dry flue gas in the chimney is 260 °C. The gage fluid density is 994.78 kg/m³ and a theoretical draft of 2.286 cm of H₂O at the chimney base is needed when the barometric pressure is 760 mm Hg. Determine the height of the chimney. *(ALCO, Chimney No. 9, pp. 224 to 225)*
>
> **Draft in kg/m²**
>
> $h_w = (0.02286\ \text{m})(994.78\ \text{kg/m}^3) = 22.74\ \text{kg/m}^2$
>
> **Densities** ($P = 760\ \text{mm Hg} = 101.325\ \text{kPa}$; flue gas taken as air, $R = 0.287$; the temperature in the chimney, 260 °C, is the one that sets the gas density)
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
> > About 46 m (choice A).
>
> The coal rate, the flue gas per kg of coal and the 343 °C entering temperature are not needed for the height. They are distractors, or they would be used for a diameter.

### 4.3 Velocity, volume flow and diameter

> [!info] Theoretical and actual velocity of the flue gas
> The theoretical velocity is the velocity the gas would reach if the whole draft, as a column of gas, became kinetic energy. The actual velocity is 30 to 50 % of it, the rest of the draft being spent on the resistance of the furnace, passes, ducts and chimney *(Capote & Mandawe IPE p. 596; Mallare Deck 2.5, slide 66)*.
>
> Formula: $V_t = \sqrt{2g\left(\dfrac{h_w}{\rho_g}\right)} = \sqrt{2g\,h_g}$; $\quad V_a = (0.30\ \text{to}\ 0.50)\,V_t$
>
> Units: m/s, with $h_w/\rho_g$ in metres of gas.
>
> Example: $h_g = 26.35\ \text{m}$ of gas gives $V_t = \sqrt{2(9.81)(26.35)} = 22.74\ \text{m/s}$.

Since velocity goes as the square root of head, an actual velocity of 40 % of theoretical means that only $0.4^2 = 16\ \%$ of the draft appears as velocity head at the exit.

> [!info] Volume flow and chimney diameter
> *(Capote & Mandawe IPE p. 596; Mallare Deck 2.5, slide 66)*
>
> Formula: $Q_g = \dfrac{\dot m_g R_g T_g}{P} = \dfrac{\dot m_g}{\rho_g}$; $\quad Q_g = \dfrac{\pi D^2}{4}V_a \ \Rightarrow\ D = \sqrt{\dfrac{4Q_g}{\pi V_a}}$
>
> For a tapering chimney, use the smallest diameter, at the top.
>
> Units: $Q_g$ in m³/s, $D$ in m.
>
> Example: the mass of flue gas is the mass of air plus the mass of fuel, $\dot m_g = \dot m_f(\text{A/F} + 1)$, with ash neglected.

The diameter is always found with the **actual** velocity. The top of a tapering chimney is the narrowest section, where the velocity is highest; if it is large enough, every section below it is.

> [!example] Worked Example 1. Natural draft chimney, draft to diameter
> A boiler burns 900 kg/h of coal with an actual air-fuel ratio of 16 kg of air per kg of fuel. The flue gas leaves at 300 °C; ambient air is at 32 °C; barometric pressure is 101.325 kPa. The chimney is 30 m high and the actual gas velocity is 40 % of the theoretical. Take $R_a = R_g = 0.287\ \text{kJ/kg·K}$. Find the draft, the theoretical and actual velocities, the volume flow and the chimney diameter.
>
> **Given:** $T_g = 573.15\ \text{K}$; $T_a = 305.15\ \text{K}$; $P = 101.325\ \text{kPa}$; $H = 30\ \text{m}$; $V_a = 0.40V_t$
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(305.15)} = 1.1570\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(0.287)(573.15)} = 0.6160\ \text{kg/m}^3$
>
> **Draft**
>
> $h_w = (\rho_a - \rho_g)H = (1.1570 - 0.6160)(30)$
>
> $h_w = 16.23\ \text{mm of water}$ ($= 159.2\ \text{Pa}$)
>
> Check with the temperature form: $353(30)\left(\dfrac{1}{305.15} - \dfrac{1}{573.15}\right) = 16.23\ \text{mm}$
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
> $Q_g = \dfrac{\dot m_g R_g T_g}{P} = \dfrac{(4.25)(0.287)(573.15)}{101.325} = 6.90\ \text{m}^3/\text{s}$
>
> **Diameter**
>
> $D = \sqrt{\dfrac{4Q_g}{\pi V_a}} = \sqrt{\dfrac{4(6.90)}{\pi(9.10)}}$
>
> $D = 0.983\ \text{m}$
>
> > [!success] Answer
> > $h_w = 16.23\ \text{mm}$ of water; $V_t = 22.74\ \text{m/s}$; $V_a = 9.10\ \text{m/s}$; $Q_g = 6.90\ \text{m}^3/\text{s}$; $D = 0.983\ \text{m}$.
>
> The height needed for a specified draft follows by rearrangement, $H = h_w/(\rho_a - \rho_g)$: 25 mm of water at these temperatures needs $25/0.5410 = 46.2\ \text{m}$.

> [!example] Worked Example 2. What heat recovery costs in draft
> An economizer is added to the plant of Worked Example 1, lowering the flue gas temperature at the chimney from 300 °C to 200 °C. Find the new draft and the fraction lost.
>
> $\rho_g = \dfrac{101.325}{(0.287)(473.15)} = 0.7462\ \text{kg/m}^3$
>
> $h_w = (1.1570 - 0.7462)(30) = 12.32\ \text{mm of water}$
>
> $\dfrac{16.23 - 12.32}{16.23} = 0.241$
>
> > [!success] Answer
> > $h_w = 12.32\ \text{mm}$ of water, 24.1 % less than before.
>
> Every degree of heat recovered is a degree less of buoyancy, and the economizer also adds resistance. A plant with serious heat recovery needs a fan.

> [!tip] Quick fact
> - $h_w/\rho_g$ in the velocity formula is a column of gas, not of water.
> - Size with the actual velocity. Flue gas mass = air + fuel. A tapering chimney is sized at the top diameter.

> [!example] Worked Example A1. Chimney diameter from the mass flow of gas (ALCO)
> The actual velocity of gas entering a chimney is 8 m/s. The gas temperature is 25 °C, the pressure is 98 kPa and the gas constant is 0.287 kJ/kg·K. Determine the chimney diameter if the mass of gas is 50,000 kg/h. *(ALCO, Chimney No. 3, p. 220)*[^c3]
>
> **Volume flow** from $PV = mRT$
>
> $\dot V_g = \dfrac{\dot m_g R T_g}{P} = \dfrac{(50{,}000/3600)(0.287)(25 + 273)}{98}$
>
> $\dot V_g = 12.12\ \text{m}^3/\text{s}$
>
> **Diameter** from $\dot V_g = \dfrac{\pi D^2}{4}V$
>
> $D = \sqrt{\dfrac{4(12.12)}{\pi(8)}} = 1.389\ \text{m}$
>
> > [!success] Answer
> > 1.39 m (choice D).
>
> The velocity given is the actual velocity, so no 30 to 50 % factor is applied.

> [!example] Worked Example A2. Chimney diameter when part of the fuel leaves as ash (ALCO, ME Board Apr. 1981)
> A coal-fired steam boiler uses 3000 kg of coal per hour. The air required for combustion is 15.5 kg per kg of coal at a barometric pressure of 98.2 kPa. The flue gas has a temperature of 285 °C and an average molecular weight of 30. Assuming an ash loss of 11 % and an allowable gas velocity of 7.5 m/s, find the diameter of the chimney. *(ALCO, Chimney No. 4, pp. 220 to 221)*
>
> **Mass balance** (air in + fuel in = ash out + gas out)
>
> $\dot m_a = (15.5)(3000) = 46{,}500\ \text{kg/h}$
>
> $\dot m_g = 46{,}500 + 3000 - (0.11)(3000) = 49{,}170\ \text{kg/h}$
>
> **Gas constant and volume flow**
>
> $R = \dfrac{8.314}{30} = 0.2771\ \text{kJ/kg·K}$
>
> $\dot V_g = \dfrac{(49{,}170/3600)(0.2771)(285 + 273)}{98.2} = 21.51\ \text{m}^3/\text{s}$
>
> **Diameter**
>
> $D = \sqrt{\dfrac{4(21.51)}{\pi(7.5)}} = 1.911\ \text{m}$
>
> > [!success] Answer
> > 1.91 m. The book prints 21.498 m³/s and 1.91 m (it rounds $R$ to 0.277).
>
> This differs from the rule "gas mass = air + fuel" only by the ash that is left on the grate. The ash does not go up the chimney.

> [!example] Worked Example A3. Stack height and diameter for a given draft pressure (ALCO, ME Board Apr. 1990)
> A power plant situated at an altitude having an ambient air of 96.53 kPa and 23.88 °C. Flue gases at a rate of 5.0 kg/s enter the stack at 200 °C and leave at 160 °C. The flue gases gravimetric analysis is 18 % CO₂, 7 % O₂ and 75 % N₂. Calculate (a) the height of stack necessary for a driving pressure of 0.20 kPa, and (b) the diameter of the stack. *(ALCO, Chimney No. 5 and No. 6, pp. 221 to 223)*[^c6-velocity]
>
> **Molecular weight of the flue gas** (analysis by mass, so $1/M = \sum w_i/M_i$)
>
> $\dfrac{1}{M} = \dfrac{0.18}{44} + \dfrac{0.07}{32} + \dfrac{0.75}{28} = 0.00409 + 0.00219 + 0.02679 = 0.03306$
>
> $M = 30.25$; $\quad R_g = \dfrac{8.314}{30.25} = 0.275\ \text{kJ/kg·K}$
>
> **Densities.** The gas temperature in the stack is the mean of the entering and leaving values, $(200 + 160)/2 = 180\ ^\circ\text{C}$.
>
> $\rho_g = \dfrac{96.53}{(0.275)(180 + 273)} = 0.775\ \text{kg/m}^3$
>
> $\rho_a = \dfrac{96.53}{(0.287)(23.88 + 273)} = 1.133\ \text{kg/m}^3$
>
> **(a) Height.** Draft in kPa: $\Delta P = H(\rho_a - \rho_g)(0.00981)$
>
> $H = \dfrac{0.20}{(1.133 - 0.775)(0.00981)} = 56.95\ \text{m}$
>
> **(b) Diameter.** The draft as a column of gas:
>
> $h_g = \dfrac{0.20}{(0.775)(0.00981)} = 26.30\ \text{m of gas}$
>
> $V_t = \sqrt{2(9.81)(26.30)} = 22.72\ \text{m/s}$
>
> The book takes the actual velocity as 40 % of the theoretical: $V_a = (0.40)(22.72) = 9.09\ \text{m/s}$.
>
> $\dot V_g = \dfrac{\dot m_g}{\rho_g} = \dfrac{5.0}{0.775} = 6.452\ \text{m}^3/\text{s}$
>
> $D = \sqrt{\dfrac{4(6.452)}{\pi(9.09)}} = 0.951\ \text{m}$
>
> > [!success] Answer
> > (a) 56.95 m; (b) 0.95 m.
>
> Both densities are found at the local barometric pressure (96.53 kPa), not at 101.325 kPa; the plant is at altitude.

> [!tip] Quick fact (ALCO chimney conventions)
> - **Height from a draft:** $H = h_w/(\rho_a - \rho_g)$ with $h_w$ in kg/m² (mm of water); in kPa, $H = \Delta P/[0.00981(\rho_a - \rho_g)]$.
> - **cm of water to kg/m²:** multiply by 10. A draft in cm of water that is used with a kg/m³ density difference must be converted first.
> - **Gas temperature in the chimney** is the mean of the entering and leaving values when both are given (Nos. 5, 6: 180 °C; No. 9 uses the chimney value, 260 °C).
> - **"Gravimetric" analysis** (by mass) gives $1/M = \sum w_i/M_i$; a volumetric analysis gives $M = \sum y_i M_i$.
> - **Friction as a percentage of the theoretical draft:** the actual (required) draft is $(1 - \text{fraction})$ times the theoretical, so the theoretical is the required draft divided by 0.85 when the loss is 15 %.
> - **Mass balance for the gas:** $\dot m_g = \dot m_a + \dot m_f - \dot m_{ash}$.
> - **Convention flags:** use the stated barometric pressure (the $353H(1/T_a - 1/T_g)$ shortcut assumes 101.325 kPa and $R = 0.287$); use the flue gas $R_g$ from its analysis or molecular weight when given (0.287 only as default); take $V_a = 0.40\,V_t$ (middle of the 30 to 50 % Capote range) if a stem gives only the draft and needs $D$, and state the assumption.

---

## 5. Draft fans

> [!info] Fan power for draft
> The air power a fan delivers is the volume flow times the total pressure it develops; the power it takes is the air power divided by the fan efficiency *(Mallare Deck 2.5, slide 64)*.
>
> Formula: $P_{\text{air}} = Q\,\Delta P$; $\quad P_{\text{fan}} = \dfrac{Q\,\Delta P}{\eta_{\text{fan}}}$; with a head in mm of water, $\Delta P = \rho_w g\,h$
>
> Units: kW with $Q$ in m³/s and $\Delta P$ in kPa.
>
> Example: see Worked Examples 3 and 5. Fan types, characteristics and the fan laws are in [[P3C.2 Fans and Blowers]].

![[9.6-09-draft-fan-arrangements.png|700]]
*Fan arrangements and furnace pressure: forced draft (FD fan only), induced draft (ID fan only) and balanced draft (both fans). Drawn for this pack from the table of Section 2 (Agulan L2.3, slides 7 to 10).*

> [!tip] Quick fact
> Fan efficiencies divide by the **shaft** power, not by the static air horsepower.

> [!example] Worked Example 3. Induced draft fan to make up a draft deficit
> The plant of Worked Example 2 needs a total draft of 25 mm of water; the chimney supplies 12.32 mm. An induced draft fan supplies the rest. The gas flow is 4.25 kg/s at 200 °C and the fan efficiency is 60 %. Find the fan's air power and shaft power.
>
> **Deficit**
>
> $\Delta h_w = 25 - 12.32 = 12.68\ \text{mm of water}$
>
> $\Delta P = (12.68)(9.81) = 124.4\ \text{Pa} = 0.1244\ \text{kPa}$
>
> **Volume handled**
>
> $Q_g = \dfrac{(4.25)(0.287)(473.15)}{101.325} = 5.696\ \text{m}^3/\text{s}$
>
> **Power**
>
> $P_{\text{air}} = Q_g\,\Delta P = (5.696)(0.1244) = 0.709\ \text{kW}$
>
> $P_{\text{fan}} = \dfrac{0.709}{0.60} = 1.18\ \text{kW}$
>
> > [!success] Answer
> > The fan supplies 12.68 mm of water; air power 0.709 kW; shaft power 1.18 kW.
>
> A fan of about a kilowatt does the work of some 31 m of additional chimney (12.68 mm at 0.41 mm of water per metre of height at 200 °C). This is the economic reason for mechanical draft.

> [!example] Worked Example 4. Stack at sea level and at altitude (Sample Problem 17)
> A boiler needs a smoke stack giving 2.54 cm of water draft at sea level. The average air temperature is 15.5 °C and the barometer reads 101.325 kPa; the flue gas enters the stack at 260 °C, at 45.36 kg/s, with a density of 0.7202 kg/m³. Determine (a) the stack height and diameter, and (b) the stack height and diameter if the plant is located 5000 ft above sea level *(Agulan L2.0 PS, p. 17; Mallare Deck 2.5, slides 70 to 73)*.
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
> With a design gas velocity of 7.62 m/s (25 ft/s):[^ps17-velocity]
>
> $D_1 = \sqrt{\dfrac{4Q_1}{\pi V}} = \sqrt{\dfrac{4(62.98)}{\pi(7.62)}} = 3.24\ \text{m}$
>
> **(b) 5000 ft (1524 m).** Standard atmospheric pressure at 1524 m:
>
> $P_2 = 101.325\,(1 - 2.25577 \times 10^{-5} \times 1524)^{5.2559} = 84.31\ \text{kPa}$
>
> At the same temperatures, both densities scale with pressure, $P_2/P_1 = 0.8320$:
>
> $\rho_a - \rho_g = (0.5029)(0.8320) = 0.4184\ \text{kg/m}^3$; $\quad \rho_{g2} = (0.7202)(0.8320) = 0.5992\ \text{kg/m}^3$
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
> At altitude the thinner air gives a smaller density difference, so the stack must be taller for the same draft; and the thinner gas occupies more volume for the same mass flow, so the stack must be wider. Both effects act in the same direction.

> [!example] Worked Example 5. Forced draft fan (Sample Problem 16)
> A large forced draft fan handles air at 101.325 kPa and 40 °C under a velocity head of 12 mm and a static head of 165 mm of water gauge. The power input is 50 kW and the fan efficiency is 65 %. Local gravitational acceleration is 9.67 m/s². Find (a) the volume of air handled and (b) the final velocity, if the initial velocity is negligible *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 67 to 69)*.
>
> **Air density**
>
> $\rho = \dfrac{101.325}{(0.287)(313.15)} = 1.1274\ \text{kg/m}^3$
>
> **Total pressure developed** (static plus velocity head)
>
> $h_t = 165 + 12 = 177\ \text{mm} = 0.177\ \text{m of water}$
>
> $\Delta P_t = \rho_w g h_t = (1000)(9.67)(0.177) = 1711.6\ \text{Pa}$
>
> **(a) Volume of air**
>
> $P_{\text{air}} = \eta P_{\text{in}} = (0.65)(50\ \text{kW}) = 32.5\ \text{kW} = 32{,}500\ \text{W}$
>
> $Q = \dfrac{P_{\text{air}}}{\Delta P_t} = \dfrac{32{,}500}{1711.6}$
>
> $Q = 18.99\ \text{m}^3/\text{s}$
>
> **(b) Final velocity**, from the velocity head
>
> $\Delta P_v = (1000)(9.67)(0.012) = 116.04\ \text{Pa} = \tfrac12\rho V^2$
>
> $V = \sqrt{\dfrac{2(116.04)}{1.1274}}$
>
> $V = 14.35\ \text{m/s}$
>
> > [!success] Answer
> > (a) $Q = 18.99\ \text{m}^3/\text{s}$; (b) $V = 14.35\ \text{m/s}$.
>
> Here the heads are converted to pascals with $\rho_w g h$, so $V = \sqrt{2\Delta P/\rho}$ takes no further $g$. The local $g$ of 9.67 m/s² is a given of the problem and is used for the water columns.

### 5.1 Two results on natural draft

**Condition for maximum discharge.** Hotter gas gives more draft but is less dense, so the mass of gas a given chimney can discharge passes through a maximum. With $m$ kg of air per kg of fuel, the maximum occurs when

$$\frac{T_g}{T_a} = \frac{2(m + 1)}{m}$$

For $m = 16$, $T_g/T_a = 2.125$: with air at 305 K, gas at 648 K (375 °C), far hotter than an efficient boiler would allow. The result is of interest mainly because it shows how poor a chimney is as a means of moving gas.

**Efficiency of a chimney.** The draft of a natural-draft chimney is paid for with heat: the gas must leave hot enough to be buoyant, hotter than it would leave with mechanical draft. The efficiency of the chimney is the ratio of the energy of the draft to that extra heat:

$$\eta_{\text{ch}} = \frac{g\,h_g}{c_p\,(T_g - T_g')}$$

where $T_g'$ is the gas temperature that would be allowed with mechanical draft. In Worked Example 1, $h_g = 26.35\ \text{m}$; if the gas could otherwise leave at 150 °C instead of 300 °C, $\eta_{\text{ch}} = (9.81)(26.35)/[(1005)(150)] = 0.0017$, or 0.17 %. A fan needs a small fraction of that heat as electricity.

> [!tip] Quick fact
> Heat recovery reduces natural draft: the gas leaves cooler and meets more resistance.

---

## 6. The gas loop

> [!info] Gas loop
> The path of the air and the flue gas through a steam generating plant, from the air inlet through the fans, air heater, furnace, boiler passes, economizer and gas cleaning equipment to the chimney.
>
> **Functions of the gas loop** *(Capote & Mandawe p. 481)*:
>
> 1. To create proper conditions for combustion.
> 2. To supply the ingredients of combustion in the proper proportions.
> 3. To move the products of combustion to the atmosphere.

![[9.6-10-gas-loop-path.png|760]]
*The gas loop: air through the FD fan and the air side of the air preheater to the furnace; flue gas through the superheater and reheater, economizer, gas side of the air preheater, precipitator and ID fan to the chimney. Drawn for this pack after Capote & Mandawe p. 481 and the gas path of [[P4C.2 Steam Power Plant Layout, Circuits and Components]].*

**Types of flue gas cleaning equipment** *(Capote & Mandawe p. 481)*:

| Type | Principle | Forms |
|---|---|---|
| Gravitational separators | the particles settle out of a slowed gas stream under their own weight | settling chambers |
| Inertial separators | the gas is turned sharply; the heavier particles cannot follow and are thrown out | baffle, louvre, cyclone |
| Electrical precipitator | the particles are charged and collected on plates of opposite charge | electrostatic precipitator (ESP) |

The flue gas treatment steps of the lesson are in [[P3B.2 Combustion and Flue Gas Analysis]].

### 6.1 Draft nomenclature

*(Capote & Mandawe p. 481)*

| Term | Definition |
|---|---|
| Natural draft | a fluid pressure difference created by confining a column of heated gas, as by a chimney |
| Forced draft | a draft created by fans pushing air in |
| Induced draft | a draft due to a pressure rise from greater to lesser vacuum, created in the gas loop between the steam generator outlet and the chimney by means of a fan |
| Balanced draft | a combination of forced and induced, or of forced and natural, draft, so chosen that the gas loop pressure is nearly atmospheric at the furnace |
| Required draft | the draft pressure required to overcome the sum of the draft losses at a specified rate of flow |
| Available draft | the draft which the fans and/or chimney of the gas loop can produce at a specified rate of flow |

A gas loop works when the **available draft equals the required draft** at the design flow. Both depend on the flow: the required draft rises roughly with the square of the flow, while the available draft of a chimney falls as its own friction grows. The fans supply the difference, as in Worked Example 3.

### 6.2 Gas loop formulas

The chapter works in **kilogram-force units**: a pressure of 1 kg/m² (kgf/m²) is a column of 1 mm of water, and 1 cm of water is 10 kg/m². Work is in kg·m (kgf·m) per kg of gas, which is a head in metres of the gas; one metric horsepower is 75 kg·m/s.

> [!info] Draft loss due to friction in air ducts, gas breechings and chimneys
> Formula: $D = \dfrac{\rho}{10}\left(\dfrac{f\,V^2 H}{2g\,R}\right)$, cm of water
>
> $\rho$ = gas density, kg/m³; $V$ = gas velocity, m/s; $H$ = length of the conduit, m; $R$ = hydraulic radius (flow area over wetted perimeter; $D/4$ for a circular duct), m; $f$ = friction factor:
>
> | Surface | $f$ |
> |---|---|
> | Air against steel | 0.005 |
> | Air against masonry and concrete | 0.007 |
> | Flue gas against steel | 0.014 |
> | Flue gas against masonry and concrete | 0.014 |
>
> The bracket is the friction head in metres of the gas; times $\rho$ it is kg/m², that is mm of water; divided by 10, cm of water.
>
> *(Capote & Mandawe p. 482)*

> [!info] Fan work
> The work added to each kilogram of air or gas by the fan: its static pressure rise times its specific volume, plus its gain in kinetic energy.
>
> Formula: $W = v\,\Delta P + \dfrac{V_2^2 - V_1^2}{2g}$, kg·m per kg of air
>
> $v$ = specific volume of the air or gas, m³/kg; $\Delta P$ = static pressure increase, kg/m²; $V$ = velocity, m/s.
>
> *(Capote & Mandawe p. 482)*

> [!info] Total and static air horsepower
> Formula: $\text{HP}_t = \dfrac{Q\,\Delta P_t}{450}$; $\quad \text{HP}_s = \dfrac{Q\,\Delta P_s}{450}$
>
> $Q$ = gas flow rate, **m³/min**; $\Delta P_t$ = total draft (static plus velocity), cm of water; $\Delta P_s$ = static draft, cm of water; the result is in **metric horsepower**.[^ahp-units]
>
> *(Capote & Mandawe pp. 482 to 483)*

> [!info] Fan efficiencies
> Formula:
>
> Total fan mechanical efficiency: $e_{ft} = \dfrac{\text{total air hp}}{\text{shaft hp}}$
>
> Static fan efficiency: $e_{fs} = \dfrac{\text{static air hp}}{\text{shaft hp}}$[^fan-eff]
>
> Manometric efficiency: $e_{mn} = \dfrac{\text{draft actually produced}}{\text{theoretical draft}}$
>
> *(Capote & Mandawe p. 483)*. The same mechanical and static efficiencies, in SI units, are in [[P3C.2 Fans and Blowers]].

> [!info] Available draft per 30 m of chimney height
> Formula: $D_{30} = k\,(\rho_a - \rho_g) - 0.007578\,\rho_g\sqrt{\dfrac{V^5}{Q_g}}$, cm of water
>
> $D_{30}$ = available draft per 30 m of chimney height, cm of water; $k$ = 2.7 for brick chimneys, 2.4 for steel stacks; $\rho_a$, $\rho_g$ = densities of the air and the gas, kg/m³; $V$ = gas velocity in the chimney, m/s; $Q_g$ = gas flow, m³/s.[^d30]
>
> The first term is the draft of 30 m of chimney, $30(\rho_a - \rho_g)$ mm $= 3.0(\rho_a - \rho_g)$ cm of water, reduced to 90 % (brick) or 80 % (steel) for the cooling of the gas as it rises; a steel stack loses more heat through its thin wall. The second term is the friction loss of 30 m of round chimney, the friction formula above with $f = 0.014$ and the diameter written in terms of $Q_g$ and $V$.
>
> *(Capote & Mandawe pp. 483 to 484)*

> [!info] Pressure increment and gas velocity, incompressible flow
> Formula: $V_2^2 - V_1^2 = C^2 \times 2g\,H$
>
> $V$ = velocity, m/s; $g$ = 9.81 m/s²; $H$ = the pressure difference that accelerates the gas (upstream minus downstream pressure), expressed as a head of the gas, m; $C$ = velocity coefficient, less than 1, for the losses.[^c-coef]
>
> This is the relation behind the theoretical chimney velocity $V_t = \sqrt{2g\,h_g}$ of Section 4.3: a pressure fall of $h_g$ metres of gas produces the velocity; a pressure rise would slow the gas instead.
>
> *(Capote & Mandawe p. 484)*

> [!example] Worked Example 6. Available draft of a brick chimney per 30 m (practice problem)
> For the chimney of Worked Example 1, a brick chimney with air at 32 °C, gas at 300 °C, 101.325 kPa, gas velocity 9.10 m/s and gas flow 6.90 m³/s, find the available draft per 30 m of height by the formula of Capote & Mandawe, and compare it with the theoretical draft.
>
> **Basis.** $k = 2.7$ (brick); $R_a = R_g = 0.287$ kJ/kg·K, as in Worked Example 1.
>
> **Densities**
>
> $\rho_a = \dfrac{101.325}{(0.287)(305.15)} = 1.1570\ \text{kg/m}^3$
>
> $\rho_g = \dfrac{101.325}{(0.287)(573.15)} = 0.6160\ \text{kg/m}^3$
>
> **Draft term**
>
> $k(\rho_a - \rho_g) = (2.7)(1.1570 - 0.6160) = (2.7)(0.5410) = 1.4607\ \text{cm of water}$
>
> **Friction term**
>
> $\dfrac{V^5}{Q_g} = \dfrac{(9.10)^5}{6.90} = \dfrac{62{,}403}{6.90} = 9043.9$
>
> $0.007578\,\rho_g\sqrt{\dfrac{V^5}{Q_g}} = (0.007578)(0.6160)\sqrt{9043.9} = (0.007578)(0.6160)(95.10) = 0.4439\ \text{cm of water}$
>
> **Available draft**
>
> $D_{30} = 1.4607 - 0.4439 = 1.0168\ \text{cm of water}$
>
> **Check of the friction term with the friction formula**
>
> $R = \dfrac{D}{4} = \dfrac{0.983}{4} = 0.2458\ \text{m}$
>
> $\dfrac{\rho_g}{10}\left(\dfrac{f\,V^2 H}{2g\,R}\right) = \dfrac{0.6160}{10}\left(\dfrac{(0.014)(9.10)^2(30)}{(2)(9.81)(0.2458)}\right) = (0.06160)(7.213) = 0.4443\ \text{cm of water}$
>
> > [!success] Answer
> > $D_{30} = 1.02$ cm (10.2 mm) of water, against a theoretical draft of 16.23 mm: about 63 % of the theoretical draft is available.
>
> Of the 6.1 mm lost, the cooling allowance of the $k$ factor takes 1.6 mm and chimney friction 4.4 mm; the rest of the plant's draft losses still have to be met from what remains.

> [!example] Worked Example 7. Forced draft fan in gravitational units (practice problem)
> A forced draft fan handles 300 m³/min of air of specific volume 0.85 m³/kg, taking it from rest and raising its static pressure by 12 cm of water; the air leaves at 15 m/s. The shaft power is 12 metric hp. Find the fan work per kg, the total and static air horsepower, and the total and static fan efficiencies.
>
> **Basis.** $\Delta P = 12$ cm of water $= 120$ kg/m²; $V_1 = 0$.
>
> **Fan work**
>
> $W = v\,\Delta P + \dfrac{V_2^2 - V_1^2}{2g} = (0.85\ \text{m}^3/\text{kg})(120\ \text{kg/m}^2) + \dfrac{(15)^2 - 0}{(2)(9.81)}$
>
> $W = 102.00 + 11.468 = 113.47\ \text{kg·m/kg}$
>
> **Velocity head as draft**
>
> $\rho = \dfrac{1}{0.85} = 1.1765\ \text{kg/m}^3$
>
> $(11.468\ \text{m of air})(1.1765\ \text{kg/m}^3) = 13.492\ \text{kg/m}^2 = 1.3492\ \text{cm of water}$
>
> $\Delta P_t = 12 + 1.3492 = 13.349\ \text{cm of water}$
>
> **Air horsepower**
>
> $\text{HP}_t = \dfrac{Q\,\Delta P_t}{450} = \dfrac{(300)(13.349)}{450} = 8.899\ \text{hp}$
>
> $\text{HP}_s = \dfrac{Q\,\Delta P_s}{450} = \dfrac{(300)(12)}{450} = 8.000\ \text{hp}$
>
> **Check from the fan work**
>
> $\dot m = \dfrac{300\ \text{m}^3/\text{min}}{(0.85\ \text{m}^3/\text{kg})(60\ \text{s/min})} = 5.8824\ \text{kg/s}$
>
> $\dfrac{\dot m\,W}{75} = \dfrac{(5.8824)(113.47)}{75} = 8.899\ \text{hp}$
>
> **Efficiencies**
>
> $e_{ft} = \dfrac{8.899}{12} = 0.742$
>
> $e_{fs} = \dfrac{8.000}{12} = 0.667$
>
> > [!success] Answer
> > $W = 113.5$ kg·m/kg; $\text{HP}_t = 8.90$ metric hp (6.55 kW); $\text{HP}_s = 8.00$ metric hp; $e_{ft} = 74.2$ %; $e_{fs} = 66.7$ %.
>
> The agreement of the two routes to the total air horsepower confirms the units of the 450 constant: $Q$ in m³/min and the draft in cm of water give metric horsepower.

> [!tip] Quick fact
> - 1 kg/m² = 1 mm of water; 1 cm of water = 10 kg/m²; 1 metric hp = 75 kg·m/s.
> - $Q\Delta P/450$ takes $Q$ in m³/min and $\Delta P$ in cm of water, and gives metric hp.
> - Required draft is what the losses demand; available draft is what the fans and chimney supply.

---

## 7. Self-checks

> [!question]- 1. Why does natural draft fall on a hot day, and by roughly how much for the chimney of Worked Example 1 if the air warms from 32 °C to 40 °C?
> > [!success]- Answer
> > The warmer air is less dense, so $\rho_a - \rho_g$ shrinks. $\rho_a = 101.325/[(0.287)(313.15)] = 1.1274\ \text{kg/m}^3$, so $h_w = (1.1274 - 0.6160)(30) = 15.34\ \text{mm}$ against 16.23 mm, about 5 % less.

> [!question]- 2. A student finds $h_w = 16.23\ \text{kg/m}^2$ and "converts to millimetres of water" by multiplying by 9.81, reporting 159.2 mm. What is wrong?
> > [!success]- Answer
> > $1\ \text{kg/m}^2$ is already 1 mm of water. Multiplying by 9.81 converts to pascals: the draft is 16.23 mm of water, or 159.2 Pa.

> [!question]- 3. For a tapering chimney, why is the diameter found at the top?
> > [!success]- Answer
> > The top is the smallest section, where the velocity for a given flow is highest. Sizing it for the actual velocity ensures every section below has at least the needed area.

> [!question]- 4. A balanced-draft furnace is found above atmospheric pressure. Which fan would you check, and why does it matter?
> > [!success]- Answer
> > The balance between the FD fan pushing air in and the ID fan drawing gas out: an ID fan that is underperforming, or a blocked gas path (fouled air preheater, choked precipitator), would raise the furnace pressure. Above atmospheric pressure, flame and flue gas, including CO, escape from doors and casing leaks.

> [!question]- 5. A boiler burns 1200 kg/h of oil with 18 kg of air per kg of fuel, and the flue gas is at 250 °C. What volume flow must the chimney pass? ($R_g = 0.287\ \text{kJ/kg·K}$, 101.325 kPa.)
> > [!success]- Answer
> > $\dot m_g = 1200(19) = 22{,}800\ \text{kg/h} = 6.333\ \text{kg/s}$; $Q_g = (6.333)(0.287)(523.15)/101.325 = 9.38\ \text{m}^3/\text{s}$. Using the fuel alone (0.49 m³/s) or the air alone (8.89 m³/s) are the usual wrong answers.

> [!question]- 6. Why is the actual velocity only 30 to 50 % of the theoretical, and what fraction of the draft does that leave as exit velocity head?
> > [!success]- Answer
> > The theoretical velocity assumes the whole draft becomes kinetic energy; in reality most of it is spent on friction in the furnace, passes, ducts, bends and chimney. With velocity proportional to the square root of head, 30 to 50 % of the velocity is 9 to 25 % of the draft.

---

## Appendix A. Formula sheet

| Step | Relation | Units |
|---|---|---|
| Air density | $\rho_a = P/(R_aT_a)$ | kg/m³ |
| Gas density | $\rho_g = P/(R_gT_g)$ | kg/m³; $R_g = 0.287$ if not given |
| Draft head | $h_w = (\rho_a - \rho_g)H$ | mm of water (= kg/m²) |
| Draft in Pa | $\Delta P = (\rho_a - \rho_g)gH = 9.81\,h_w$ | Pa |
| Draft from temperatures | $h_w = 353H(1/T_a - 1/T_g)$ | mm of water |
| Gas column | $h_g = h_w/\rho_g = H(\rho_a/\rho_g - 1)$ | m of gas |
| Theoretical velocity | $V_t = \sqrt{2g\,h_w/\rho_g}$ | m/s |
| Actual velocity | $V_a = (0.30\ \text{to}\ 0.50)V_t$ | m/s |
| Gas mass | $\dot m_g = \dot m_f(\text{A/F} + 1)$ | kg/s |
| Volume flow | $Q_g = \dot m_g R_g T_g/P = \dot m_g/\rho_g$ | m³/s |
| Diameter | $D = \sqrt{4Q_g/(\pi V_a)}$ (top of a tapering chimney) | m |
| Height for a draft | $H = h_w/(\rho_a - \rho_g)$ | m |
| Fan power | $P = Q\Delta P/\eta$; $\Delta P = \rho_w g h$ | kW |
| Maximum discharge | $T_g/T_a = 2(m+1)/m$ | |
| Chimney efficiency | $g h_g/[c_p(T_g - T_g')]$ | |
| Friction draft loss | $D = (\rho/10)\,fV^2H/(2gR)$ | cm of water; $R$ = area/perimeter |
| Fan work | $W = v\Delta P + (V_2^2 - V_1^2)/2g$ | kg·m/kg; $\Delta P$ in kg/m² |
| Air horsepower | $\text{HP} = Q\,\Delta P/450$ | metric hp; $Q$ in m³/min, $\Delta P$ in cm of water |
| Fan efficiencies | air hp (total or static) / shaft hp | |
| Available draft per 30 m | $D_{30} = k(\rho_a - \rho_g) - 0.007578\,\rho_g\sqrt{V^5/Q_g}$ | cm of water; $k$ = 2.7 brick, 2.4 steel |

Unit anchors: 1 mm of water $= 1\ \text{kg/m}^2 = 9.81\ \text{Pa}$; 1 in of water $= 25.4\ \text{mm} = 249.1\ \text{Pa}$; $P/R_a = 101{,}325/287 = 353$.

---

## Appendix B. Board traps

1. **$(\rho_a - \rho_g)H$ is already in mm of water.** Multiplying by 9.81 gives Pa.
2. **Absolute temperatures** in every density.
3. **The same barometric pressure** for both densities.
4. **$h_w/\rho_g$ in the velocity formula is a column of gas,** not of water.
5. **Size with the actual velocity,** not the theoretical.
6. **Flue gas mass = air + fuel.**
7. **Tapering chimney: the top diameter.**
8. **Forced draft: furnace above atmospheric. Induced: below. Balanced: slightly below, not exactly atmospheric.**
9. **Altitude:** taller and wider stack for the same draft and mass flow.
10. **Heat recovery reduces natural draft;** the gas leaves cooler and meets more resistance.
11. **Chimney: brick or concrete. Stack: steel.**
12. **Two functions of a chimney:** dispersion of the gases at height, and draft.
13. **Gas loop units:** 1 kg/m² = 1 mm of water; 1 cm of water = 10 kg/m²; 1 metric hp = 75 kg·m/s.
14. **$Q\Delta P/450$ takes $Q$ in m³/min** and $\Delta P$ in cm of water, and gives metric hp.
15. **Fan efficiencies divide by the shaft power,** not by the static air horsepower.
16. **Required draft is what the losses demand; available draft is what the fans and chimney supply.**
17. **Local barometric pressure, not 101.325 kPa,** in both densities when the stem gives a plant at altitude (No. 5, 6: 96.53 kPa).
18. **Ash does not go up the chimney.** Subtract it from the fuel mass in the gas mass (No. 4).
19. **A draft in cm of water has to be turned into kg/m² (× 10) or kPa (× 0.0981)** before it meets a density difference.
20. **The actual velocity is part of the data or an assumption.** When the stem gives the gas velocity (No. 3, 4) use it; when it gives only the draft (No. 6) the solution takes 40 % of the theoretical velocity, which the stem does not say.
21. **Check the stem against the printed solution on gas constant and temperature:** No. 3 prints $R = 0.287$ in the stem but $0.278$ on one line of the solution; No. 7 prints the air density as 1.189 where 1.181 is correct.
22. **A natural-draft stack for a plant with an economizer and air heater is not practical** (No. 7: about 550 m); a fan makes up the difference.

---

## Appendix C. Source index

**Agulan, Lesson 2.3 Draft System (28 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; midterm topics | Not used |
| 3 | Learning objectives | Overview |
| 4 | Draft; draft loss | §1 |
| 5 to 6 | Necessity of draft; draft system figure | §1 |
| 7 | Types of draft: natural, mechanical | §2 |
| 8 to 10 | Forced, induced, balanced draft | §2; footnote balanced |
| 11 | Resistances to the flow of air and flue gas | §1 |
| 12 to 13 | Flue gas treatment process | [[P3B.2 Combustion and Flue Gas Analysis]] |
| 14 to 20 | Fans and blowers | [[P3C.2 Fans and Blowers]] |
| 21 to 23 | Chimney and stack; functions | §3 |
| 24 to 25 | Performance of fan; sample problems (title) | [[P3C.2 Fans and Blowers]] |
| 26 | Chimney or stack (pressure columns figure) | §4 |
| 27 | Sample problems (title) | Not used; problems from the L2.0 PS handout |
| 28 | Closing ("Next lesson: Variable Load Problem") | Not used |

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 13 to 14 | Draught system: natural, induced, forced, balanced | §1, §2 |
| 16, problem 16 | Forced draft fan | Worked Example 5 |
| 17, problem 17 | Stack at sea level and altitude | Worked Example 4; footnote ps17-velocity |

**Capote & Mandawe, IPE Reviewer, Chapter 16 Chimney (pp. 595 to 596)**

| Page | Content | Placed in |
|---|---|---|
| 595 | Chimney, stack, functions; densities of air and flue gas | §3, §4.1; footnote rg-misprint |
| 596 | Draft head; volume flow; theoretical and actual velocity; diameter; tapering rule | §4.2, §4.3; Worked Examples 1 to 3 |

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 9 Gas Loop (pp. 481 to 484)**

| Page | Content | Placed in |
|---|---|---|
| 481 | Functions of the gas loop; types of flue gas cleaning equipment; draft nomenclature | §6, §6.1 |
| 482 | Draft loss due to friction; fan work; total air horsepower | §6.2; footnote ahp-units; Worked Examples 6 and 7 |
| 483 | Static air horsepower; fan efficiencies; available draft per 30 m of chimney | §6.2; footnotes fan-eff, d30; Worked Examples 6 and 7 |
| 484 | Symbols of the available draft formula; pressure increment and gas velocity | §6.2; footnote c-coef |

**Mallare, 02.5 Steam Power Plant Cont. v1.1 (slides 60 to 73)**

| Slides | Content | Placed in |
|---|---|---|
| 60 | Section divider | Not used |
| 61 | Purpose of draught; natural draught | §2 |
| 62 | Mechanical draught systems | §2 |
| 63 | Draught system and chimneys | §3 |
| 64 | Theoretical natural draft; fan power | §4.2, §5 |
| 65 to 66 | Chimney formulas | §4 |
| 67 to 69 | Draft System 1 (forced draft fan) | Worked Example 5 |
| 70 to 73 | Draft System 2 (stack at altitude) | Worked Example 4 |

**ALCO, PIPE ALCO Book, Chimney (printed pp. 220 to 225)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 220 | Chimney No. 3 | §4.3 Worked Example A1 |
| 220 to 221 | No. 4 | §4.3 Worked Example A2 |
| 221 to 223 | No. 5, No. 6 | §4.3 Worked Example A3 |
| 223 | No. 7 | §4.2 Worked Example A4 |
| 224 | No. 8 | §4.2 Worked Example A5 |
| 224 to 225 | No. 9 | §4.2 Worked Example A6 |

---

[^balanced]: The lesson (slide 10) defines balanced draft as the condition "when the static pressure is equal to the atmospheric pressure." In practice the FD and ID fans are set to hold the furnace slightly below atmospheric, about 1 to 5 mm of water of suction, as Mallare Deck 2 (slide 19) and the handout (p. 14) state, so that any leakage is of air into the furnace rather than of flame and gas out of it.

[^rg-misprint]: The list of symbols under the flue gas density on page 595 of Capote & Mandawe IPE reads "$R_a$ = gas constant of flue gas." The formula above it correctly uses $R_g$; the symbol in the list is a misprint.

[^ps17-velocity]: The problem gives no gas velocity, and the diameter cannot be found without one. The source solution assumes a design velocity of 7.62 m/s (25 ft/s), which is used here. Following Capote & Mandawe's chain instead, $V_t = \sqrt{2g(h_w/\rho_g)} = \sqrt{2(9.81)(25.4/0.7202)} = 26.3$ m/s, and at 40 % of that, $V_a = 10.5$ m/s and $D_1 = 2.76$ m. A board item of this form states the velocity or the velocity fraction.

[^ahp-units]: The chapter (pp. 482 to 483) gives $Q$ as the "gas flow rate, cfm." The constant 450 belongs to $Q$ in **m³/min** with $\Delta P$ in cm of water: 1 cm of water is 10 kg/m², so the power is $(Q/60)(10\,\Delta P)$ kg·m/s, and dividing by 75 kg·m/s per metric horsepower gives $Q\,\Delta P/450$. With $Q$ in cfm and $\Delta P$ in cm of water the constant would be about 16,140 for horsepower (6356 with $\Delta P$ in inches of water). Worked Example 7 confirms the metric reading by computing the same power from the fan work.

[^fan-eff]: The chapter (p. 483) prints both efficiencies with "Static Hp" in the denominator. With that denominator the total efficiency would be the ratio of total to static air horsepower, which is greater than 1, and the static efficiency would always be exactly 1. Both are ratios of an air horsepower to the power supplied, the **shaft** (brake) horsepower, as in [[P3C.2 Fans and Blowers]]; "Static" is taken as a misprint for "Shaft".

[^d30]: The formula (p. 483) contains a symbol $d_g$ that the list of symbols does not define; the list defines $\rho_g$ instead. The friction term is the draft loss formula of p. 482 applied to 30 m of round chimney with $f = 0.014$: $(\rho_g/10)(0.014)(30)V^2/[2g(D/4)]$ with $D = \sqrt{4Q_g/(\pi V)}$ gives $0.00759\,\rho_g\sqrt{V^5/Q_g}$, which matches the printed 0.007578. So $d_g$ is the gas density $\rho_g$.

[^c-coef]: The chapter defines $H$ as "height" and $C$ as a "constant" (p. 484). In a relation between a pressure difference and a velocity, $H$ is the head of the flowing gas equivalent to the pressure difference that is turned into velocity, $(P_1 - P_2)/(\rho g)$ with $P_1$ upstream, and $C$ is the velocity (discharge) coefficient that accounts for the losses; with $C = 1$ the relation is Bernoulli's equation for a frictionless, incompressible flow.

[^c3]: The stem gives $R = 0.287$. The solution line first writes 0.278 and gets 11.74 m³/s, then the next line uses 12.12 m³/s, which is the 0.287 value, and the diameter 1.39 m follows from 12.12. With 0.278 the diameter would be 1.37 m. 1.39 m is the book's answer and matches the stem's $R$.

[^c6-velocity]: No. 5 asks the height and No. 6 the diameter, with the same stem; they are joined here as parts (a) and (b). The stem of No. 6 does not give the ratio of actual to theoretical velocity; the book takes 40 %. With 30 % the diameter would be 1.10 m and with 50 % 0.85 m. The book prints $h_w = 26.30$ m of gas and $V_t = 22.716$ m/s.

[^c7]: The book prints $\rho_a = 1.189\ \text{kg/m}^3$ and then uses 1.18 in the division, so the printed answer, 550 m, comes from 1.18. The correct $\rho_a$ is 1.181 and gives 549 m. Using the typed 1.189 would give 538 m (choice B, 535, would then be closest), so the slip does matter to the choice. The draft 21.78 cm of water is treated as 217.8 kg/m².

[^c8]: The book writes $h_w = 6.239 + 0.15\,h_w$, which solves to 7.340 cm. It converts to kPa as $(0.0734)(9.81) = 0.72$ kPa, with $\rho_a = 1.2$ and $\rho_g = 0.867$ and the stack height 220 m; unrounded densities give 219 m.
