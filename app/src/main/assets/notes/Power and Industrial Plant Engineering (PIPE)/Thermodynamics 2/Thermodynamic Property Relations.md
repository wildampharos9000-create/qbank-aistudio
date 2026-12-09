---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 2
topic: Gas power cycles
subtopic:
  - Gas Mixtures
concepts:
  - Partial derivatives, total differential, reciprocity and cyclic relations
  - Gibbs equations, Helmholtz and Gibbs functions
  - Maxwell relations
  - Clapeyron equation and Clapeyron-Clausius equation
  - General relations for du, dh and ds
  - Specific heat relations, cp - cv, volume expansivity, isothermal compressibility
  - Joule-Thomson coefficient, inversion line, inversion temperature
  - Enthalpy, internal energy and entropy departure of real gases
sources:
  - "Cengel & Boles, Thermodynamics: An Engineering Approach, 8th ed. (2015), Ch. 12 Thermodynamic Property Relations: pp. 655-680"
status: unread
board-subject: PIPE
tags:
  - property-relations
  - maxwell
  - clapeyron
  - joule-thomson
semester: 2nd Year - 2nd Semester
needs:
  - "[[Entropy]]"
  - "[[Partial Differentiation]]"
---

# Thermodynamic Property Relations

> [!abstract] Overview
> - **Section 1:** partial derivatives, the total differential, and the reciprocity and cyclic relations that every later derivation uses.
> - **Section 2:** the four Gibbs equations, the Helmholtz and Gibbs functions, and the four Maxwell relations.
> - **Section 3:** the Clapeyron equation for any phase change and its low-pressure form, the Clapeyron-Clausius equation, with vapor-pressure, boiling-point and $h_{fg}$ problems.
> - **Section 4:** general relations for $du$, $dh$, $ds$, $c_v$ and $c_p$, the Mayer relation $c_p-c_v$, and the volume expansivity and isothermal compressibility.
> - **Section 5:** the Joule-Thomson coefficient, the inversion line and the temperature change of a throttled fluid.
> - **Section 6:** the enthalpy, internal energy and entropy of real gases by departure charts (brief).
> - **Worked examples:** Cengel and Boles Examples 12-1 to 12-6, 12-9, 12-10 and 12-11, and eight board-style problems. Every number was recomputed in Python; steam, R-134a and nitrogen properties come from CoolProp (IAPWS-95 and reference equations of state) where a table value is not printed in the text.

**Sources.** Yunus A. Cengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th edition (2015), Chapter 12, *Thermodynamic Property Relations*, cited *(Cengel p. n)* with the printed page. The chapter is the teaching spine; board-style problems are built on the relations of the section they sit in and are marked as such.

**How to read this pack.** Sections 1 and 2 are derivation tools and carry little arithmetic. The board uses three results from this chapter far more than the rest: the **Clapeyron-Clausius equation** (Section 3.3), the **Joule-Thomson coefficient** and the fact that throttling is a constant-enthalpy process (Section 5), and **$c_p-c_v$** (Section 4.4). The remaining relations are the machinery that proves them. Sections 3.3, 4.4 and 5 are the ones to master first; the Maxwell relations and departure charts appear mainly as short theory questions.

**Assumed background.** Saturated-water and refrigerant tables ([[Properties of Pure Compressible Substances]]), the ideal-gas equation and compressibility factor ([[Equations of State; Ideal and Real Gases]]), throttling as a steady-flow device ([[First Law for Open Systems (Control Volumes)]]), and the $T\,ds$ relations ([[Entropy]]).

**Property basis.** Water and R-134a values are from CoolProp (IAPWS-95 for water). They agree with Cengel's Tables A-4 to A-6 to the digits printed, except where a footnote says otherwise. Temperatures in the text layer of the source lost their minus signs; the signs here were restored by recomputing each example.

---

## 1. Partial derivatives and exact differentials

The **state postulate** says that the state of a simple compressible substance is fixed by two independent intensive properties, so any property is a function of two others, $z=z(x,y)$ *(Cengel p. 656)*. Property relations are therefore statements about partial derivatives.

> [!info] Partial derivative and total differential
> The **partial derivative** $\left(\partial z/\partial x\right)_y$ is the rate of change of $z$ with $x$ while $y$ is held fixed. The **total differential** adds the two contributions:
>
> $$dz=\left(\frac{\partial z}{\partial x}\right)_y dx+\left(\frac{\partial z}{\partial y}\right)_x dy=M\,dx+N\,dy$$
>
> The symbol $\partial$ marks a change due to one variable only; $d$ marks the full change. For independent variables $(\partial x)_y=dx$, but for a dependent one $(\partial z)_y\ne dz$.
>
> *(Cengel pp. 657-658, Eqs. 12-2 to 12-4)*

Because properties are point functions, the order of differentiation is immaterial, which gives the test for an exact differential and the root of every Maxwell relation:

$$\left(\frac{\partial M}{\partial y}\right)_x=\left(\frac{\partial N}{\partial x}\right)_y \qquad \text{(Eq. 12-5)}$$

Two more rules for three variables $x,y,z$ linked by one equation *(Cengel pp. 659-660)*:

$$\text{reciprocity: }\left(\frac{\partial x}{\partial z}\right)_y=\frac{1}{(\partial z/\partial x)_y}\qquad\text{cyclic: }\left(\frac{\partial x}{\partial y}\right)_z\left(\frac{\partial y}{\partial z}\right)_x\left(\frac{\partial z}{\partial x}\right)_y=-1$$

![[2.7-01-partial-derivative-air-example.png|520]]
*Fig. 1. The pressure change of Example 1 split into a constant-temperature part and a constant-volume part. Data of Cengel Example 12-2, p. 658; the lines are $P=RT/v$ for air.*

> [!tip] Quick fact
> - A derivative can be replaced by a finite difference over a small interval, which is how property tables are used to test relations (Examples 1 and 4).
> - For $P=P(v,T)$: $dP=\left(\partial P/\partial T\right)_v dT+\left(\partial P/\partial v\right)_T dv$. For an ideal gas the two coefficients are $R/v$ and $-RT/v^2$.
> - The cyclic relation with $P,v,T$ gives $\left(\partial P/\partial T\right)_v=-\left(\partial v/\partial T\right)_P\left(\partial P/\partial v\right)_T$, used to turn $c_p-c_v$ into the form with $\beta$ and $\alpha$ (Section 4.4).

> [!example] Worked Example 1. Approximating a derivative by a difference: $c_p$ of air (Cengel Example 12-1, p. 656)
> $c_p=dh/dT$ for an ideal gas. Find $c_p$ of air at 300 K from Table A-17 enthalpies at 295 K and 305 K.
>
> **Basis:** ideal gas, so $h=h(T)$ and the derivative is an ordinary one.
>
> $c_p\approx\dfrac{h(305\ \text{K})-h(295\ \text{K})}{(305-295)\ \text{K}}=\dfrac{305.22-295.17\ \text{kJ/kg}}{10\ \text{K}}=1.005\ \text{kJ/kg}\cdot\text{K}$
>
> > [!success] Answer
> > $c_p=1.005$ kJ/kg$\cdot$K, identical to the tabulated value in Table A-2b.

> [!example] Worked Example 2. Total differential: pressure change of air (Cengel Example 12-2, p. 658)
> Air at 300 K and 0.86 m$^3$/kg changes to 302 K and 0.87 m$^3$/kg. Estimate the change in pressure with Eq. 12-3.
>
> **Basis:** ideal gas, $R=0.287$ kPa$\cdot$m$^3$/kg$\cdot$K, mean values $T=301$ K, $v=0.865$ m$^3$/kg, $dT=2$ K, $dv=0.01$ m$^3$/kg.
>
> $\left(\partial P\right)_v=\dfrac{R\,dT}{v}=\dfrac{(0.287)(2)}{0.865}=+0.664\ \text{kPa}$
>
> $\left(\partial P\right)_T=-\dfrac{RT\,dv}{v^2}=-\dfrac{(0.287)(301)(0.01)}{(0.865)^2}=-1.155\ \text{kPa}$
>
> $dP=0.664-1.155=-0.491\ \text{kPa}$
>
> Check by direct subtraction: $P_2-P_1=\dfrac{0.287(302)}{0.87}-\dfrac{0.287(300)}{0.86}=-0.491$ kPa.
>
> > [!success] Answer
> > $dP=-0.491$ kPa (a decrease), made of $+0.664$ kPa from the temperature rise and $-1.155$ kPa from the volume rise.

> [!example] Worked Example 3. Cyclic and reciprocity relations for an ideal gas (Cengel Example 12-3, p. 660)
> Verify $\left(\partial P/\partial v\right)_T\left(\partial v/\partial T\right)_P\left(\partial T/\partial P\right)_v=-1$ for $Pv=RT$.
>
> $\left(\dfrac{\partial P}{\partial v}\right)_T=-\dfrac{RT}{v^2}\qquad\left(\dfrac{\partial v}{\partial T}\right)_P=\dfrac{R}{P}\qquad\left(\dfrac{\partial T}{\partial P}\right)_v=\dfrac{v}{R}$
>
> Product: $\left(-\dfrac{RT}{v^2}\right)\left(\dfrac{R}{P}\right)\left(\dfrac{v}{R}\right)=-\dfrac{RT}{Pv}=-1$
>
> Reciprocity at constant $P$: $\left(\partial v/\partial T\right)_P=R/P$ and $1/\left(\partial T/\partial v\right)_P=1/(P/R)=R/P$.
>
> > [!success] Answer
> > Both relations hold: the product is $-1$ and the reciprocal derivative equals $R/P$.

---

## 2. Gibbs equations and the Maxwell relations

Entropy cannot be measured directly. The **Maxwell relations** convert derivatives of $s$ into derivatives of the measurable $P$, $v$ and $T$ *(Cengel p. 661)*. They come from the four **Gibbs equations**, each of the form $dz=M\,dx+N\,dy$ with an exact differential.

> [!info] Helmholtz function and Gibbs function
> The **Helmholtz function** $a=u-Ts$ and the **Gibbs function** $g=h-Ts$ are combination properties. Both are properties, so both have exact differentials.
>
> Units: kJ/kg. Cengel calls them $a$ and $g$; many texts write $f$ or $A$ for the Helmholtz function.
>
> *(Cengel p. 661, Eqs. 12-12 and 12-13)*

$$du=T\,ds-P\,dv\qquad dh=T\,ds+v\,dP\qquad da=-s\,dT-P\,dv\qquad dg=-s\,dT+v\,dP$$

Applying Eq. 12-5 to each gives the Maxwell relations *(Cengel p. 661, Eqs. 12-16 to 12-19)*:

![[2.7-02-gibbs-and-maxwell-relations.png|560]]
*Fig. 2. Each Gibbs equation (top of each box) and the Maxwell relation it yields (below). Cengel Eqs. 12-10, 12-11, 12-14, 12-15 and 12-16 to 12-19, pp. 661-662.*

> [!tip] Quick fact
> - **The last two are the useful ones.** $\left(\partial s/\partial v\right)_T=\left(\partial P/\partial T\right)_v$ and $\left(\partial s/\partial P\right)_T=-\left(\partial v/\partial T\right)_P$ replace an entropy derivative by $P$-$v$-$T$ data.
> - Maxwell relations hold for **simple compressible systems** only; other systems have their own versions.
> - $g=h-Ts$ is the quantity that is equal in two phases at equilibrium, which is why $g_f=g_g$ along the saturation line and the Clapeyron equation follows.
> - **Gibbs and Helmholtz numbers.** $g=h-Ts$ and $a=u-Ts$ with $T$ in kelvin. Saturated water at 100 deg C: liquid $h_f=419.17$, $s_f=1.3072$ gives $g_f=419.17-(373.15)(1.3072)=-68.6$ kJ/kg; vapor $h_g=2675.6$, $s_g=7.3541$ gives $g_g=2675.6-(373.15)(7.3541)=-68.6$ kJ/kg. The two are equal, as they must be at saturation.

> [!example] Worked Example 4. Testing a Maxwell relation with steam tables (Cengel Example 12-4, p. 662)
> Verify $\left(\partial s/\partial P\right)_T=-\left(\partial v/\partial T\right)_P$ for steam at 250 deg C and 300 kPa.
>
> **Basis:** replace the derivatives by differences taken from Table A-6 around the state: entropies at 200 and 400 kPa along the 250 deg C isotherm, volumes at 200 and 300 deg C along the 300 kPa isobar.
>
> $\left(\dfrac{\Delta s}{\Delta P}\right)_T=\dfrac{s_{400\,\text{kPa}}-s_{200\,\text{kPa}}}{(400-200)\ \text{kPa}}=\dfrac{7.3804-7.7100\ \text{kJ/kg}\cdot\text{K}}{200\ \text{kPa}}=-0.00165\ \text{m}^3/\text{kg}\cdot\text{K}$
>
> $-\left(\dfrac{\Delta v}{\Delta T}\right)_P=-\dfrac{v_{300^\circ\text{C}}-v_{200^\circ\text{C}}}{(300-200)\ \text{K}}=-\dfrac{0.87535-0.71643\ \text{m}^3/\text{kg}}{100\ \text{K}}=-0.00159\ \text{m}^3/\text{kg}\cdot\text{K}$
>
> The units agree because kJ = kPa$\cdot$m$^3$ and a temperature difference in deg C equals one in K.
>
> > [!success] Answer
> > $-0.00165$ against $-0.00159$ m$^3$/kg$\cdot$K, a 3.7 % difference (Cengel: "within 4 percent"). The gap comes from the wide 200-K and 200-kPa steps; the exact derivatives from IAPWS-95 are both $-0.001587$ m$^3$/kg$\cdot$K.

> [!example] Worked Example 5. Entropy and heat of compressing a liquid, from the fourth Maxwell relation (board-style problem, built on Section 2)
> Liquid water at 20 deg C is compressed isothermally and reversibly by 10 MPa. Take $v=0.001002$ m$^3$/kg and $\beta=2.07\times10^{-4}$ K$^{-1}$ as constants. Find $\Delta s$ and the heat transfer per kilogram.
>
> **Basis:** $\left(\partial s/\partial P\right)_T=-\left(\partial v/\partial T\right)_P=-v\beta$, with $\beta=\dfrac{1}{v}\left(\dfrac{\partial v}{\partial T}\right)_P$ (Section 4.4).
>
> $\Delta s=-v\beta\,\Delta P=-(0.001002\ \text{m}^3/\text{kg})(2.07\times10^{-4}\ \text{K}^{-1})(10{,}000\ \text{kPa})=-2.07\times10^{-3}\ \text{kJ/kg}\cdot\text{K}$
>
> $q=T\,\Delta s=(293.15\ \text{K})(-2.07\times10^{-3}\ \text{kJ/kg}\cdot\text{K})=-0.608\ \text{kJ/kg}$
>
> > [!success] Answer
> > $\Delta s=-0.00207$ kJ/kg$\cdot$K and $q=-0.61$ kJ/kg (heat leaves the water). IAPWS-95 gives $\Delta s=-0.00214$ kJ/kg$\cdot$K, because $\beta$ falls as the pressure rises; the constant-$\beta$ result is 3 % low in magnitude.

> [!note] What the board asks here
> The board asks the Maxwell relations as recall ("which relation follows from $dg$") and the Gibbs and Helmholtz functions as one-line numbers. A calculation almost never needs the relations themselves; it needs what they produce in Sections 3 to 5.

---
## 3. The Clapeyron equation

### 3.1 Derivation

During a phase change the pressure is the saturation pressure, a function of temperature alone, so in the third Maxwell relation $\left(\partial P/\partial T\right)_v$ becomes the total derivative $(dP/dT)_{sat}$, the **slope of the saturation curve on a $P$-$T$ diagram**. That slope is the same at every volume between saturated liquid and saturated vapor, so integrating $\left(\partial s/\partial v\right)_T=\left(\partial P/\partial T\right)_v$ across the dome gives *(Cengel p. 663)*

$$\left(\frac{dP}{dT}\right)_{sat}=\frac{s_{fg}}{v_{fg}}$$

The phase change is isothermal and isobaric, so $dh=T\,ds+v\,dP$ reduces to $h_{fg}=Ts_{fg}$. Substituting:

> [!info] Clapeyron equation
> $$\left(\frac{dP}{dT}\right)_{sat}=\frac{h_{fg}}{T\,v_{fg}}\qquad\text{general form: }\left(\frac{dP}{dT}\right)_{sat}=\frac{h_{12}}{T\,v_{12}}$$
>
> It holds for **any phase change at constant $T$ and $P$** (vaporization, melting, sublimation), where 1 and 2 are the two phases. It is exact; the only approximation in a calculation is how the slope is found. It lets $h_{fg}$ be obtained from $P$-$v$-$T$ data alone.
>
> Units: $T$ in K, $v_{fg}$ in m$^3$/kg, $h_{fg}$ in kJ/kg, slope in kPa/K (kJ = kPa$\cdot$m$^3$).
>
> *(Cengel p. 663, Eqs. 12-21 to 12-23)*

![[2.7-03-pt-diagram-clapeyron-slopes.png|600]]
*Fig. 3. The slope of each phase boundary is $h/(Tv)$ of that change. Melting of water has $v_{if}<0$, so the melting line slopes backward. Schematic after Cengel Fig. 12-8, p. 663.*

> [!tip] Quick fact
> - **Applicability.** The Clapeyron equation applies to a change of state in which two phases are in equilibrium (constant $T$ and $P$). This is the textbook statement the board repeats.
> - The sign of the slope is the sign of $v_{12}$: vaporization and sublimation always slope upward; melting slopes upward unless the liquid is denser than the solid (water, bismuth, gallium).
> - **At the critical point** $h_{fg}=0$ and $v_{fg}=0$; the saturation line ends there.

> [!example] Worked Example 6. $h_{fg}$ of R-134a from $P$-$v$-$T$ data (Cengel Example 12-5, p. 663)
> Estimate $h_{fg}$ of refrigerant-134a at 20 deg C from the Clapeyron equation and compare it with the table.
>
> **Basis:** Table A-11: $v_f=0.0008160$ and $v_g=0.036012$ m$^3$/kg at 20 deg C; $P_{sat}$ at 24 deg C and 16 deg C is 646.18 and 504.58 kPa; slope by a central difference.
>
> $v_{fg}=0.036012-0.0008160=0.035196\ \text{m}^3/\text{kg}$
>
> $\left(\dfrac{dP}{dT}\right)_{sat}\approx\dfrac{646.18-504.58\ \text{kPa}}{(24-16)\ \text{K}}=17.70\ \text{kPa/K}$
>
> $h_{fg}=Tv_{fg}\left(\dfrac{dP}{dT}\right)_{sat}=(293.15\ \text{K})(0.035196\ \text{m}^3/\text{kg})(17.70\ \text{kPa/K})=182.62\ \text{kJ/kg}$
>
> > [!success] Answer
> > $h_{fg}\approx182.6$ kJ/kg against the tabulated 182.33 kJ/kg (0.16 % high). The error is the finite-difference slope: with the exact slope, 17.674 kPa/K, CoolProp gives 182.28 kJ/kg.[^r134a-table]

> [!example] Worked Example 7. $h_{fg}$ of water at 100 deg C from the Clapeyron equation (board-style problem, built on Section 3.1)
> Estimate $h_{fg}$ of water at 100 deg C from $P_{sat}$ at 95 and 105 deg C.
>
> **Basis:** Table A-4: $P_{sat}=84.609$ kPa at 95 deg C and 120.90 kPa at 105 deg C; at 100 deg C, $v_f=0.001043$ and $v_g=1.6720$ m$^3$/kg.
>
> $v_{fg}=1.6720-0.001043=1.6710\ \text{m}^3/\text{kg}$
>
> $\left(\dfrac{dP}{dT}\right)_{sat}\approx\dfrac{120.90-84.609}{10\ \text{K}}=3.629\ \text{kPa/K}$
>
> $h_{fg}=(373.15\ \text{K})(1.6710\ \text{m}^3/\text{kg})(3.629\ \text{kPa/K})=2262.8\ \text{kJ/kg}$
>
> > [!success] Answer
> > $h_{fg}\approx2263$ kJ/kg against 2256.4 kJ/kg in the table (0.3 % high, from the slope over a 10-K span).

> [!example] Worked Example 8. Melting-point slope of ice (board-style problem, built on Section 3.1)
> Ice at 0 deg C melts with $h_{if}=333.7$ kJ/kg. The specific volumes are $v_f=0.0010002$ m$^3$/kg for water and $v_i=1/917=0.0010905$ m$^3$/kg for ice. Find the slope of the melting line and the change in melting point per atmosphere.
>
> $v_{if}=v_f-v_i=0.0010002-0.0010905=-9.03\times10^{-5}\ \text{m}^3/\text{kg}$
>
> $\dfrac{dP}{dT}=\dfrac{h_{if}}{Tv_{if}}=\dfrac{333.7\ \text{kJ/kg}}{(273.15\ \text{K})(-9.03\times10^{-5}\ \text{m}^3/\text{kg})}=-13{,}530\ \text{kPa/K}$
>
> $\dfrac{dT}{dP}=\dfrac{-1}{13{,}530}=-7.4\times10^{-5}\ \text{K/kPa}\quad\Rightarrow\quad-0.0075\ \text{K per atm}$
>
> > [!success] Answer
> > The slope is about $-13.5$ MPa/K: raising the pressure by 13.5 MPa lowers the melting point of ice by 1 K, or 0.0075 K per atmosphere. The negative sign comes entirely from $v_{if}<0$.

### 3.2 Why the equation works at low pressure

Far below the critical point two simplifications hold: $v_g\gg v_f$, so $v_{fg}\approx v_g$, and the vapor is nearly an ideal gas, $v_g=RT/P$. Then the Clapeyron equation becomes $dP/P=\dfrac{h_{fg}}{R}\dfrac{dT}{T^2}$. For a small temperature interval $h_{fg}$ is treated as constant and the equation is integrated *(Cengel p. 664)*:

> [!info] Clapeyron-Clausius equation
> $$\ln\frac{P_2}{P_1}\approx\frac{h_{fg}}{R}\left(\frac{1}{T_1}-\frac{1}{T_2}\right)_{sat}=\frac{h_{fg}}{R}\,\frac{T_2-T_1}{T_1T_2}$$
>
> It gives the variation of **saturation pressure with temperature**, so it is the tool for vapor pressure, boiling point at altitude and an $h_{fg}$ estimate from two vapor pressures. For sublimation use $h_{ig}$, the enthalpy of sublimation.
>
> $T$ in K (absolute), $R=R_u/M$ in kJ/kg$\cdot$K ($R=0.4615$ for water, 0.0815 for R-134a), $h_{fg}$ in kJ/kg, any consistent unit for $P$.
>
> *(Cengel p. 664, Eq. 12-24)*

![[2.7-04-ln-p-vs-inverse-t-water.png|520]]
*Fig. 4. For water $\ln P$ against $1/T$ is nearly a straight line of slope $-h_{fg}/R$. The dashed line uses $h_{fg}=2257$ kJ/kg at the 100 deg C point; it drifts from the IAPWS data only at the ends because $h_{fg}$ is not constant. Data: IAPWS-95 via CoolProp.*

> [!tip] Quick fact
> - The two approximations are **$v_f\approx0$** and **ideal vapor**. They fail near the critical point, where $v_{fg}\to0$.
> - **Take $h_{fg}$ at the middle of the interval** (or the average of the two ends) to cut the error; taking it at one end gives a 1 to 2 % error on a 20 K span for water.
> - The temperatures in $1/T_1-1/T_2$ must be absolute. This is the first thing a board answer key checks.
> - The Philippine board writes the same equation as "Clausius-Clapeyron" (Cengel writes Clapeyron-Clausius). Under either name it relates vapor pressure to $h_{fg}$.

### 3.3 Clapeyron-Clausius problems

> [!example] Worked Example 9. Extrapolating R-134a saturation data (Cengel Example 12-6, p. 665)
> Estimate the saturation pressure of R-134a at $-50$ deg F from the table, which starts at $-40$ deg F.
>
> **Basis:** Table A-11E at $-40$ deg F: $h_{fg}=97.104$ Btu/lbm and $P_1=7.432$ psia; $R=0.01946$ Btu/lbm$\cdot$R; $T_1=420$ R and $T_2=410$ R (Cengel's rounded absolute temperatures).
>
> $\ln\dfrac{P_2}{7.432}=\dfrac{97.104}{0.01946}\left(\dfrac{1}{420}-\dfrac{1}{410}\right)=4989.9\,(-5.807\times10^{-5})=-0.2898$
>
> $P_2=7.432\,e^{-0.2898}=5.56\ \text{psia}$
>
> > [!success] Answer
> > $P_{sat}\approx5.56$ psia at $-50$ deg F. The actual value is 5.506 psia (CoolProp: 5.501), so the equation is 1 % high; linear extrapolation of the table would be 7 % off.

> [!example] Worked Example 10. Vapor pressure of water at 80 deg C from the normal boiling point (board-style problem, built on Section 3.2)
> The vapor pressure of water is 101.42 kPa at 100 deg C and $h_{fg}=2257$ kJ/kg there. Estimate the vapor pressure at 80 deg C and compare it with the table.
>
> **Basis:** $R=8.314/18.015=0.4615$ kJ/kg$\cdot$K; $T_1=373.15$ K, $T_2=353.15$ K.
>
> $\ln\dfrac{P_2}{101.42}=\dfrac{2257}{0.4615}\left(\dfrac{1}{373.15}-\dfrac{1}{353.15}\right)=4890.5\,(-1.5177\times10^{-4})=-0.7422$
>
> $P_2=101.42\,e^{-0.7422}=101.42\,(0.4760)=48.28\ \text{kPa}$
>
> > [!success] Answer
> > $P_{sat}\approx48.3$ kPa against the table value 47.41 kPa (1.8 % high). Using the interval-average $h_{fg}=2283$ kJ/kg gives 47.87 kPa (1.0 % high).

> [!example] Worked Example 11. $h_{fg}$ from two vapor pressures (board-style problem, built on Section 3.2)
> Water has $P_{sat}=70.183$ kPa at 90 deg C and 101.42 kPa at 100 deg C. Estimate $h_{fg}$ in that range.
>
> $h_{fg}=R\,\dfrac{\ln(P_2/P_1)}{1/T_1-1/T_2}=0.4615\,\dfrac{\ln(101.42/70.183)}{1/363.15-1/373.15}=0.4615\,\dfrac{0.36816}{7.3796\times10^{-5}}=2302\ \text{kJ/kg}$
>
> > [!success] Answer
> > $h_{fg}\approx2302$ kJ/kg. The table gives 2269.5 kJ/kg at 95 deg C, so the ideal-vapor, $v_f=0$ model is 1.4 % high.

> [!example] Worked Example 12. Boiling point at reduced pressure (board-style problem, built on Section 3.2)
> At what temperature does water boil when the pressure is 70 kPa? Use $h_{fg}=2257$ kJ/kg and the 100 deg C point (101.42 kPa).
>
> $\dfrac{1}{T_2}=\dfrac{1}{T_1}-\dfrac{R}{h_{fg}}\ln\dfrac{P_2}{P_1}=\dfrac{1}{373.15}-\dfrac{0.4615}{2257}\ln\dfrac{70}{101.42}=0.0026799+0.0000758=0.0027557\ \text{K}^{-1}$
>
> $T_2=362.89\ \text{K}=89.7\ ^\circ\text{C}$
>
> > [!success] Answer
> > Water boils at about 89.7 deg C at 70 kPa; the table gives 89.93 deg C.

---

## 4. General relations for $du$, $dh$, $ds$, $c_v$ and $c_p$

### 4.1 Internal energy, enthalpy and entropy

Write $u=u(T,v)$, expand, and compare with $du=T\,ds-P\,dv$ and the third Maxwell relation. The same steps with $h=h(T,P)$ and the fourth Maxwell relation give the enthalpy *(Cengel pp. 666-668)*:

> [!info] General relations for a simple compressible substance
> $$du=c_v\,dT+\left[T\left(\frac{\partial P}{\partial T}\right)_v-P\right]dv\qquad dh=c_p\,dT+\left[v-T\left(\frac{\partial v}{\partial T}\right)_P\right]dP$$
>
> $$ds=\frac{c_v}{T}\,dT+\left(\frac{\partial P}{\partial T}\right)_v dv\qquad ds=\frac{c_p}{T}\,dT-\left(\frac{\partial v}{\partial T}\right)_P dP$$
>
> Each needs only $c_v$ or $c_p$ and the equation of state. Use whichever pair of variables the data give; $h_2-h_1=u_2-u_1+(P_2v_2-P_1v_1)$ converts between them.
>
> *(Cengel pp. 666-668, Eqs. 12-29, 12-35, 12-38, 12-40, 12-37)*

> [!tip] Quick fact
> - **Ideal gas:** $T(\partial P/\partial T)_v-P=0$ and $v-T(\partial v/\partial T)_P=0$, so $du=c_v\,dT$ and $dh=c_p\,dT$. Internal energy and enthalpy depend on temperature alone, and $c_v$ does not depend on $v$.
> - **Incompressible substance:** $v$ constant gives $du=c\,dT$ and $c_p=c_v=c$.
> - The reference state of $u$, $h$ and $s$ is arbitrary; only changes are determined.

> [!example] Worked Example 13. $u$, $h$ and $s$ changes of a van der Waals gas (Cengel Example 12-7, p. 670, with numbers added)
> Show that for a van der Waals gas $\left(\partial u/\partial v\right)_T=a/v^2$, and find $\Delta u$, $\Delta h$ and $\Delta s$ of nitrogen expanding isothermally at 300 K from 0.02 to 0.2 m$^3$/kg.
>
> **Basis:** $P=\dfrac{RT}{v-b}-\dfrac{a}{v^2}$ with, for nitrogen, $a=0.1746$ kPa$\cdot$m$^6$/kg$^2$, $b=0.00138$ m$^3$/kg, $R=0.2968$ kJ/kg$\cdot$K.
>
> $\left(\dfrac{\partial P}{\partial T}\right)_v=\dfrac{R}{v-b}\quad\Rightarrow\quad T\left(\dfrac{\partial P}{\partial T}\right)_v-P=\dfrac{RT}{v-b}-\dfrac{RT}{v-b}+\dfrac{a}{v^2}=\dfrac{a}{v^2}$
>
> $\Delta u=\displaystyle\int_{v_1}^{v_2}\dfrac{a}{v^2}\,dv=a\left(\dfrac{1}{v_1}-\dfrac{1}{v_2}\right)=0.1746\,(50-5)=7.86\ \text{kJ/kg}$
>
> Pressures: $P_1=\dfrac{0.2968(300)}{0.02-0.00138}-\dfrac{0.1746}{0.02^2}=4345.5\ \text{kPa}$ and $P_2=\dfrac{0.2968(300)}{0.2-0.00138}-\dfrac{0.1746}{0.2^2}=443.9\ \text{kPa}$
>
> $\Delta h=\Delta u+P_2v_2-P_1v_1=7.86+(443.9)(0.2)-(4345.5)(0.02)=7.86+88.78-86.91=9.73\ \text{kJ/kg}$
>
> $\Delta s=\displaystyle\int\left(\dfrac{\partial P}{\partial T}\right)_v dv=R\ln\dfrac{v_2-b}{v_1-b}=0.2968\ln\dfrac{0.19862}{0.01862}=0.7025\ \text{kJ/kg}\cdot\text{K}$
>
> > [!success] Answer
> > $\Delta u=7.86$ kJ/kg, $\Delta h=9.73$ kJ/kg, $\Delta s=0.7025$ kJ/kg$\cdot$K. An ideal gas would give $\Delta u=\Delta h=0$ and $\Delta s=R\ln10=0.6834$ kJ/kg$\cdot$K. The attraction term $a$ makes the gas absorb 7.86 kJ/kg to pull its molecules apart.

### 4.2 Specific heats and their pressure dependence

Applying the exactness test to the $ds$ relations gives *(Cengel p. 668, Eqs. 12-42 to 12-44)*

$$\left(\frac{\partial c_v}{\partial v}\right)_T=T\left(\frac{\partial^2P}{\partial T^2}\right)_v\qquad\left(\frac{\partial c_p}{\partial P}\right)_T=-T\left(\frac{\partial^2v}{\partial T^2}\right)_P$$

so $c_p$ at any pressure follows from the zero-pressure (ideal-gas) value $c_{p0}$ and $P$-$v$-$T$ data: $(c_p-c_{p0})_T=-T\int_0^P\left(\partial^2v/\partial T^2\right)_P dP$. For an ideal gas both second derivatives are zero, which proves that $c_v$ and $c_p$ are functions of temperature only *(Cengel Example 12-8, p. 670)*.

### 4.3 The difference $c_p-c_v$

Equating the two $ds$ relations and solving for $dT$, then comparing with $dT=\left(\partial T/\partial v\right)_P dv+\left(\partial T/\partial P\right)_v dP$, gives *(Cengel pp. 668-669)*:

> [!info] $c_p-c_v$ in three equivalent forms
> $$c_p-c_v=T\left(\frac{\partial v}{\partial T}\right)_P\left(\frac{\partial P}{\partial T}\right)_v=-T\left(\frac{\partial v}{\partial T}\right)_P^2\left(\frac{\partial P}{\partial v}\right)_T=\frac{vT\beta^2}{\alpha}$$
>
> with the **volume expansivity** $\beta=\dfrac{1}{v}\left(\dfrac{\partial v}{\partial T}\right)_P$ and the **isothermal compressibility** $\alpha=-\dfrac{1}{v}\left(\dfrac{\partial v}{\partial P}\right)_T$. The third form is the relation Cengel names after Mayer.
>
> Units: $\beta$ in K$^{-1}$, $\alpha$ in kPa$^{-1}$ (or Pa$^{-1}$), $v$ in m$^3$/kg, $T$ in K; with $\alpha$ in kPa$^{-1}$ the result is in kJ/kg$\cdot$K.
>
> *(Cengel pp. 668-669, Eqs. 12-45 to 12-49)*

![[2.7-05-water-expansivity-cp-cv.png|560]]
*Fig. 5. Liquid water at 101.325 kPa: $\beta$ is zero near 4 deg C, where water is densest, and $c_p-c_v$ falls to zero with it. Computed with CoolProp (IAPWS-95).*

Three consequences *(Cengel pp. 669-670)*:

1. $\alpha>0$ for every substance[^symbols] and $\beta^2\ge0$, so **$c_p\ge c_v$ always**. $\beta$ can be negative (liquid water below 4 deg C) but only its square enters.
2. $c_p-c_v\to0$ as $T\to0$ K.
3. $c_p=c_v$ for a truly incompressible substance ($\beta=\alpha=0$); for liquids and solids the difference is small and usually neglected.

> [!tip] Quick fact
> - **Ideal gas:** $\beta=1/T$ and $\alpha=1/P$, so $c_p-c_v=vT\,(1/T)^2P=Pv/T=R$. The ideal-gas Mayer relation is a special case of the general one.
> - **Liquid water at 20 deg C, 1 atm:** $c_p-c_v=0.027$ kJ/kg$\cdot$K, 0.7 % of $c_p$. At 80 deg C and 15 MPa it is 0.32 kJ/kg$\cdot$K, 7.7 % of $c_p$.[^mayer-name]
> - A **gas obeying $P(v-a)=RT$** also has $c_p-c_v=R$: $(\partial v/\partial T)_P=R/P$ and $(\partial P/\partial T)_v=R/(v-a)$, so $c_p-c_v=T\,\dfrac{R}{P}\dfrac{R}{v-a}=R$.

> [!example] Worked Example 14. The specific heat difference of an ideal gas (Cengel Example 12-9, p. 672)
> Show that $c_p-c_v=R$ for an ideal gas.
>
> $\left(\dfrac{\partial v}{\partial T}\right)_P=\dfrac{R}{P}\qquad\left(\dfrac{\partial P}{\partial v}\right)_T=-\dfrac{RT}{v^2}=-\dfrac{P}{v}$
>
> $c_p-c_v=-T\left(\dfrac{R}{P}\right)^2\left(-\dfrac{P}{v}\right)=\dfrac{TR^2}{Pv}=\dfrac{TR^2}{RT}=R$
>
> > [!success] Answer
> > $c_p-c_v=R$.

> [!example] Worked Example 15. $c_p-c_v$ of liquid water from $\beta$ and $\alpha$ (board-style problem, built on Section 4.3)
> Liquid water at 20 deg C has $v=0.001002$ m$^3$/kg, $\beta=2.07\times10^{-4}$ K$^{-1}$ and $\alpha=4.59\times10^{-10}$ Pa$^{-1}$. Find $c_p-c_v$.
>
> **Basis:** work in SI base units: $v$ in m$^3$/kg, $\alpha$ in Pa$^{-1}$, so the result is in J/kg$\cdot$K.
>
> $c_p-c_v=\dfrac{vT\beta^2}{\alpha}=\dfrac{(0.001002)(293.15)(2.07\times10^{-4})^2}{4.59\times10^{-10}}=\dfrac{(0.29374)(4.285\times10^{-8})}{4.59\times10^{-10}}=27.4\ \text{J/kg}\cdot\text{K}$
>
> > [!success] Answer
> > $c_p-c_v=0.0274$ kJ/kg$\cdot$K. The tabulated $c_p=4.184$ kJ/kg$\cdot$K, so $c_v\approx4.157$ and $k=c_p/c_v=1.007$: for a liquid the two specific heats are one number to three figures.

> [!example] Worked Example 16. $c_p-c_v$ of compressed liquid water (Cengel Problem 12-33, p. 680)
> Estimate $c_p-c_v$ for liquid water at 15 MPa and 80 deg C.
>
> **Basis:** property data from IAPWS-95 (CoolProp): $v=0.0010221$ m$^3$/kg, $\beta=6.256\times10^{-4}$ K$^{-1}$, $\alpha=4.415\times10^{-10}$ Pa$^{-1}$.
>
> $c_p-c_v=\dfrac{(0.0010221)(353.15)(6.256\times10^{-4})^2}{4.415\times10^{-10}}=\dfrac{(0.36095)(3.914\times10^{-7})}{4.415\times10^{-10}}=320\ \text{J/kg}\cdot\text{K}$
>
> > [!success] Answer
> > $c_p-c_v=0.32$ kJ/kg$\cdot$K, matching the printed answer of Problem 12-33. Here $c_p=4.165$ and $c_v=3.846$ kJ/kg$\cdot$K, so the difference is about 8 % of $c_p$: neglecting it is acceptable at low pressure but not at 15 MPa and 80 deg C.

---
## 5. The Joule-Thomson coefficient

A fluid throttled through a valve, porous plug or capillary drops in pressure at nearly **constant enthalpy** (steady flow, no work, no heat, negligible kinetic energy change). Its temperature may fall, stay the same or rise *(Cengel p. 672)*.

> [!info] Joule-Thomson coefficient
> $$\mu_{JT}=\left(\frac{\partial T}{\partial P}\right)_h$$
>
> It is the slope of a constant-enthalpy line on a $T$-$P$ diagram. During throttling $P$ falls, so:
>
> $\mu_{JT}>0$: the temperature **decreases** (cooling). $\mu_{JT}=0$: the temperature is **unchanged**. $\mu_{JT}<0$: the temperature **increases** (heating).
>
> Units: K/kPa or K/bar. A general expression follows from $dh=0$ in the $dh$ relation:
>
> $$\mu_{JT}=-\frac{1}{c_p}\left[v-T\left(\frac{\partial v}{\partial T}\right)_P\right]$$
>
> *(Cengel p. 672, Eqs. 12-51 and 12-52)*

Plotting $T_2$ against $P_2$ for a fixed inlet state and several plug sizes traces one $h=$ constant line; repeating for other inlet states builds the whole diagram (Cengel Fig. 12-12, p. 672). Some lines pass through a **point of zero slope**. The curve through those points is the **inversion line**, the temperature at such a point is the **inversion temperature**, and the intersection of the line with $P=0$ is the **maximum inversion temperature** *(Cengel p. 673)*.

![[2.7-06-joule-thomson-inversion-nitrogen.png|560]]
*Fig. 6. Constant-enthalpy lines (blue) and the inversion line (red) for nitrogen. Throttling moves a state to the left along its blue line. Left of the inversion line the slope is positive and the gas cools; right of it the gas warms. Computed with CoolProp; shape after Cengel Fig. 12-13, p. 673.*

A cooling effect by throttling is possible **only below the maximum inversion temperature**. For hydrogen Cengel gives $-68$ deg C (205 K), so hydrogen must be pre-cooled below that before throttling cools it *(Cengel p. 673)*; CoolProp puts the low-pressure inversion point at about 200 K, a small difference between sources. For nitrogen the maximum inversion temperature is near 608 K (CoolProp), above room temperature, which is why nitrogen and air cool when throttled from ambient.

> [!tip] Quick fact
> - **Adiabatic throttling is a constant-enthalpy process**, $h_1=h_2$. This is the most repeated throttling fact on the board and the basis of the throttling calorimeter.
> - **$\mu_{JT}=0$ means the temperature does not change.** For an ideal gas $h=h(T)$, so constant $h$ is constant $T$ and $\mu_{JT}=0$ everywhere.
> - **A negative $\mu_{JT}$ means the fluid temperature rises** on throttling.
> - A refrigerant that cools in the expansion valve has a **positive** $\mu_{JT}$. In a vapor-compression plant the cooling of liquid R-134a is mostly flashing, not the Joule-Thomson effect of a single phase: saturated liquid at 800 kPa (31.3 deg C) throttled to 140 kPa leaves at $-18.8$ deg C with quality 0.32 (CoolProp).
> - $\mu_{JT}$ is large for vapors near saturation (CO$_2$ about 1.08 K/bar at 300 K, 1 bar) and small for permanent gases (air 0.23, N$_2$ 0.21, H$_2$ $-0.03$ K/bar at 300 K, 1 bar; CoolProp).

> [!example] Worked Example 17. The Joule-Thomson coefficient of an ideal gas (Cengel Example 12-10, p. 673)
> Show that $\mu_{JT}=0$ for an ideal gas.
>
> $v=\dfrac{RT}{P}\ \Rightarrow\ \left(\dfrac{\partial v}{\partial T}\right)_P=\dfrac{R}{P}$
>
> $\mu_{JT}=-\dfrac{1}{c_p}\left[v-T\dfrac{R}{P}\right]=-\dfrac{1}{c_p}\,(v-v)=0$
>
> > [!success] Answer
> > $\mu_{JT}=0$. Throttling cannot change the temperature of an ideal gas; its constant-$h$ and constant-$T$ lines on a $T$-$P$ diagram coincide.

> [!example] Worked Example 18. Joule-Thomson coefficient and inversion temperature of nitrogen from the van der Waals equation (board-style problem, built on Section 5)
> Estimate $\mu_{JT}$ of nitrogen at 300 K and low pressure and its maximum inversion temperature from the van der Waals equation. Compare with real nitrogen.
>
> **Basis:** at low pressure the van der Waals gas gives $v-T\,(\partial v/\partial T)_P\approx b-\dfrac{2a}{R_uT}$ per kmol (standard result), so $\mu_{JT}\approx\dfrac{1}{c_p}\left(\dfrac{2a}{R_uT}-b\right)$. For N$_2$ in molar SI units $a=0.137$ Pa$\cdot$m$^6$/mol$^2$, $b=3.87\times10^{-5}$ m$^3$/mol, $c_p=29.1$ J/mol$\cdot$K.
>
> $\dfrac{2a}{R_uT}=\dfrac{2(0.137)}{(8.314)(300)}=1.0985\times10^{-4}\ \text{m}^3/\text{mol}$
>
> $\mu_{JT}=\dfrac{1.0985\times10^{-4}-3.87\times10^{-5}}{29.1}=2.45\times10^{-6}\ \text{K/Pa}=0.245\ \text{K/bar}$
>
> $T_{inv,max}=\dfrac{2a}{R_ub}=\dfrac{2(0.137)}{(8.314)(3.87\times10^{-5})}=852\ \text{K}$
>
> > [!success] Answer
> > $\mu_{JT}\approx0.245$ K/bar and $T_{inv,max}\approx852$ K. Real nitrogen (CoolProp) has 0.212 K/bar at 300 K and 1 bar and a maximum inversion temperature near 608 K. The van der Waals model gets the sign and the order of magnitude of $\mu_{JT}$ right (16 % high) but overstates the inversion temperature by 40 %. It explains why a gas cools below $T_{inv}$ (attraction, the $2a/R_uT$ term, wins) and warms above (molecular size, the $b$ term, wins).

> [!example] Worked Example 19. Temperature drop of nitrogen throttled from 10 MPa (board-style problem, built on Section 5)
> Nitrogen at 300 K and 10 MPa is throttled adiabatically to 0.1 MPa. Find the final temperature.
>
> **Basis:** constant enthalpy, $h_2=h_1$ at 10 MPa and 300 K; property values from CoolProp (reference equation of state for nitrogen). The pressure drop is 99 bar, so a single $\mu_{JT}$ does not apply because $\mu_{JT}$ changes from 0.137 K/bar at 10 MPa to 0.212 K/bar at 0.1 MPa.
>
> $h_1=h(300\ \text{K},10\ \text{MPa})$; find $T_2$ at 0.1 MPa with $h_2=h_1$: $T_2=281.5$ K.
>
> Check with a mean coefficient: $\Delta T\approx\bar\mu_{JT}\,\Delta P=(0.187\ \text{K/bar})(99\ \text{bar})=18.5\ \text{K}$.
>
> > [!success] Answer
> > $T_2\approx281.5$ K (a drop of 18.5 K). A board problem that gives a constant $\mu_{JT}$ intends $\Delta T=\mu_{JT}\Delta P$; with a pressure drop this large a constant coefficient is only an estimate.

---

## 6. Enthalpy, internal energy and entropy of real gases

An ideal gas has $u$, $h$, $c_v$ and $c_p$ that depend on $T$ alone. At high pressure a gas departs from this behavior, and the general relations of Section 4 are used to correct for it *(Cengel p. 674)*. Because properties are point functions, any path between two states gives the same $\Delta h$. Cengel therefore integrates along a path of two isothermal legs to a low pressure $P_0$, where the gas is ideal, and one ideal-gas leg between them:

$$h_2-h_1=(h_2-h_2^*)+(h_2^*-h_1^*)+(h_1^*-h_1)$$

The first and last terms are the **departure** of the real gas from the ideal gas at the same $T$ and $P$; the middle term uses ideal-gas tables, $\int c_{p0}\,dT$. The asterisk marks the ideal-gas state.

![[2.7-07-departure-path-real-to-ideal.png|520]]
*Fig. 7. The actual process 1 to 2 (red) replaced by two isothermal departure legs at 1 and 2 and an ideal-gas path $1^*\to2^*$ at the low-pressure limit. Schematic after Cengel Fig. 12-15, p. 674.*

Evaluating the departure with $Pv=ZRT$ and reduced coordinates $T_R=T/T_{cr}$, $P_R=P/P_{cr}$ gives two dimensionless **departure factors**, read from the generalized charts (Cengel Figs. A-29 and A-30) *(Cengel pp. 675-677)*:

> [!info] Enthalpy and entropy departure factors
> $$Z_h=\frac{(\bar h^*-\bar h)_T}{R_uT_{cr}}\qquad Z_s=\frac{(\bar s^*-\bar s)_{T,P}}{R_u}$$
>
> $Z_h$ measures how far the enthalpy of a real gas at $T,P$ lies **below** the ideal-gas value at the same $T$; $Z_s$ does the same for entropy at the same $T$ **and** $P$. Both are positive and grow as $P_R$ rises and $T_R$ falls; both are zero for an ideal gas.
>
> *(Cengel pp. 675-677, Eqs. 12-57 and 12-62)*

$$h_2-h_1=(h_2-h_1)_{ideal}-RT_{cr}\,(Z_{h2}-Z_{h1})\qquad s_2-s_1=(s_2-s_1)_{ideal}-R\,(Z_{s2}-Z_{s1})$$

$$u_2-u_1=(h_2-h_1)-R\,(Z_2T_2-Z_1T_1)$$

Use $R_u$ with molar properties ($\bar h$, $\bar s$) and $R=R_u/M$ with mass properties *(Cengel Eqs. 12-58 to 12-64)*.

![[2.7-08-departure-factors-shape.png|600]]
*Fig. 8. The shape of the two departure factors against reduced pressure for four reduced temperatures. Computed from the nitrogen equation of state in CoolProp to show the trends; readings for a problem come from Cengel Figs. A-29 and A-30.*

> [!tip] Quick fact
> - Procedure: find $T_R$ and $P_R$ at each state; read $Z$, $Z_h$, $Z_s$ from the charts; find the **ideal-gas change** from the ideal-gas tables or $c_p$; subtract the departure terms.
> - Near the critical point ($T_R\approx1$, $P_R\approx1$) the departures are large and an ideal-gas answer can be off by tens of percent. At $T_R>2$ and $P_R<1$ they are small.
> - **Isothermal real-gas compression:** the ideal-gas $\Delta h$ is zero, so the whole enthalpy change is the departure term.

> [!example] Worked Example 20. Compressing propane near its critical temperature (Cengel Example 12-11, p. 677)
> Propane is compressed isothermally in a piston-cylinder device from 200 deg F and 200 psia to 800 psia. Find the work and heat transfer per unit mass with the generalized charts.
>
> **Basis:** $T_{cr}=665.9$ R, $P_{cr}=617$ psia, $R=0.04504$ Btu/lbm$\cdot$R, $T=660$ R, quasi-equilibrium process.
>
> $T_R=\dfrac{660}{665.9}=0.991\qquad P_{R1}=\dfrac{200}{617}=0.324\qquad P_{R2}=\dfrac{800}{617}=1.297$
>
> Chart readings (Figs. A-29, A-15): $Z_{h1}=0.37$, $Z_1=0.88$; $Z_{h2}=4.2$, $Z_2=0.22$.
>
> **Boundary work** with $Z_{avg}=(0.88+0.22)/2=0.55$ and $Pv=Z_{avg}RT$:
>
> $w_{b,in}=-Z_{avg}RT\ln\dfrac{Z_2P_1}{Z_1P_2}=-(0.55)(0.04504)(660)\ln\dfrac{(0.22)(200)}{(0.88)(800)}=45.3\ \text{Btu/lbm}$
>
> **Enthalpy change** (ideal-gas part is zero, isothermal):
>
> $h_2-h_1=RT_{cr}(Z_{h1}-Z_{h2})=(0.04504)(665.9)(0.37-4.2)=-114.9\ \text{Btu/lbm}$
>
> **Internal energy change:**
>
> $u_2-u_1=(h_2-h_1)-R\,(Z_2T_2-Z_1T_1)=-114.9-(0.04504)(660)(0.22-0.88)=-95.3\ \text{Btu/lbm}$
>
> **Heat transfer** from $q_{in}+w_{b,in}=u_2-u_1$:
>
> $q_{in}=-95.3-45.3=-140.6\ \text{Btu/lbm}$
>
> > [!success] Answer
> > $w_{b,in}=45.3$ Btu/lbm; $q_{out}=140.6$ Btu/lbm. An ideal gas would give $w=RT\ln(P_2/P_1)=41.2$ Btu/lbm and $q_{out}=41.2$ Btu/lbm, so the ideal-gas model is 9 % low in work and 71 % low in heat rejection.

> [!example] Worked Example 21. Real-gas $\Delta h$, $\Delta u$ and $\Delta s$ of nitrogen by departure factors (board-style problem, built on Section 6)
> Nitrogen is compressed isothermally at 300 K from 0.1 MPa to 10 MPa. Find $\Delta h$, $\Delta u$ and $\Delta s$ per kilogram with departure factors, and check against the nitrogen equation of state.
>
> **Basis:** $T_{cr}=126.2$ K, $P_{cr}=3.39$ MPa, $R=0.2968$ kJ/kg$\cdot$K. The factors below were computed from the CoolProp nitrogen equation instead of read from the charts, so a chart reading will differ in the third figure.
>
> $T_R=\dfrac{300}{126.2}=2.377\qquad P_{R1}=\dfrac{0.1}{3.39}=0.0295\qquad P_{R2}=\dfrac{10}{3.39}=2.950$
>
> State 1: $Z_{h1}=0.0059$, $Z_{s1}=0.0028$, $Z_1=0.9998$. State 2: $Z_{h2}=0.5202$, $Z_{s2}=0.2129$, $Z_2=1.0052$.
>
> $\Delta h=0-RT_{cr}(Z_{h2}-Z_{h1})=-(0.2968)(126.2)(0.5202-0.0059)=-19.26\ \text{kJ/kg}$
>
> $\Delta u=\Delta h-RT\,(Z_2-Z_1)=-19.26-(0.2968)(300)(0.0054)=-19.74\ \text{kJ/kg}$
>
> $\Delta s=-R\ln\dfrac{P_2}{P_1}-R\,(Z_{s2}-Z_{s1})=-(0.2968)\ln100-(0.2968)(0.2101)=-1.3668-0.0624=-1.429\ \text{kJ/kg}\cdot\text{K}$
>
> > [!success] Answer
> > $\Delta h=-19.3$ kJ/kg, $\Delta u=-19.7$ kJ/kg, $\Delta s=-1.429$ kJ/kg$\cdot$K, equal to the direct equation-of-state values (CoolProp: $-19.26$, $-19.74$, $-1.429$). The ideal-gas model would give $\Delta h=\Delta u=0$ and $\Delta s=-1.367$: the real-gas correction to $\Delta s$ is 4.6 %, and the entire $\Delta h$ is departure.

---

## 7. Self-checks

> [!question]- 1. Which Maxwell relation turns $\left(\partial s/\partial P\right)_T$ into a measurable quantity, and what is the physical statement?
> > [!success]- Answer
> > $\left(\partial s/\partial P\right)_T=-\left(\partial v/\partial T\right)_P=-v\beta$, from the Gibbs function $dg=-s\,dT+v\,dP$. A substance that expands on heating ($\beta>0$) loses entropy when compressed isothermally, so it rejects heat; liquid water below 4 deg C, with $\beta<0$, gains entropy instead.

> [!question]- 2. The Clapeyron equation is exact. Why does a Clapeyron-Clausius answer still differ from the table?
> > [!success]- Answer
> > The integrated form assumes $v_f$ is negligible, the vapor is an ideal gas, and $h_{fg}$ is constant over the interval. For water between 90 and 100 deg C these assumptions give $h_{fg}=2302$ kJ/kg against 2269.5 kJ/kg, 1.4 % high. The equation fails fastest near the critical point.

> [!question]- 3. Why does the melting line of water slope backward, and what does that say about ice skating?
> > [!success]- Answer
> > $dP/dT=h_{if}/(Tv_{if})$ with $v_{if}=v_{water}-v_{ice}<0$, so the slope is negative: $-13.5$ MPa/K. More pressure lowers the melting point, but only by 0.0075 K per atmosphere, so pressure alone melts almost nothing at ordinary loads. The effect is real but small.

> [!question]- 4. A student says $c_p-c_v=R$ for water because it is "a fluid". What is wrong, and when is $c_p-c_v=R$ correct?
> > [!success]- Answer
> > $c_p-c_v=R$ holds for an **ideal gas** (and any gas with $P(v-a)=RT$). For liquid water $c_p-c_v=vT\beta^2/\alpha$, which is 0.027 kJ/kg$\cdot$K at 20 deg C, far below $R_{water}=0.4615$. It is zero at 4 deg C and rises with temperature.

> [!question]- 5. Air at 300 K, 1 bar is throttled to 0.5 bar. Does the temperature change? What if it were nitrogen at 300 K and 10 MPa throttled to 0.1 MPa?
> > [!success]- Answer
> > For an **ideal gas** the temperature would not change ($\mu_{JT}=0$). Real air has $\mu_{JT}=0.23$ K/bar at 300 K and 1 bar, so a drop of 0.5 bar cools it by about 0.1 K, negligible. High-pressure nitrogen cools by 18.5 K because $\Delta P$ is 99 bar.

> [!question]- 6. A gas has a maximum inversion temperature of 205 K. Can it be liquefied by throttling from 300 K?
> > [!success]- Answer
> > Not directly. Above the inversion temperature $\mu_{JT}<0$ and throttling warms the gas. It must first be cooled below 205 K (by a precooler or expander), after which throttling cools it further. This is why hydrogen and helium need precooling.

> [!question]- 7. What does the sign of $Z_h$ say, and why is $\Delta h$ of an isothermal real-gas compression not zero?
> > [!success]- Answer
> > $Z_h>0$ means the real gas has lower enthalpy than the ideal gas at the same $T$ (attractive forces dominate). The enthalpy of a real gas depends on $P$ as well as $T$, so an isothermal pressure change gives $\Delta h=-RT_{cr}(Z_{h2}-Z_{h1})\neq0$, as in Examples 20 and 21.

---

## Board-Exam Solving Guide (Under 3 Minutes)

This chapter is **light on the Philippine board**. Few board items draw on it, and most are one-line theory items ("which quantity is constant in a throttling process", "what is the effect of a negative Joule-Thomson coefficient", "to what change of state does the Clapeyron equation apply", "which equation connects vapor pressure and the enthalpy of vaporization"). Numerical problems here are rarer than in the cycle chapters, and when they occur they are the Clapeyron-Clausius equation, a Gibbs or Helmholtz function value, or a throttling calculation. The Maxwell relations, general $du$, $dh$, $ds$ relations and the departure charts are mainly derivation tools. Learn Patterns 1 to 4 well; read Pattern 5 once.

**Pattern 1. Vapor pressure, boiling point or $h_{fg}$ from the Clapeyron-Clausius equation**

- **Spot it:** "vapor pressure at ... given the value at ...", "boils at ... when the pressure is ...", "estimate $h_{fg}$ from the vapor pressures at two temperatures".
- **3-Minute Steps:**
  1. Convert both temperatures to **kelvin**; $R=8.314/M$ kJ/kg$\cdot$K (0.4615 for water).
  2. Write $\ln(P_2/P_1)=\dfrac{h_{fg}}{R}\left(\dfrac{1}{T_1}-\dfrac{1}{T_2}\right)$ and solve for the one unknown.
  3. Use $h_{fg}$ at the mid-interval if the problem gives it; otherwise the one given.
  4. For $T_2$: $\dfrac{1}{T_2}=\dfrac{1}{T_1}-\dfrac{R}{h_{fg}}\ln\dfrac{P_2}{P_1}$.
- **Traps and conventions:** temperatures in kelvin (a Celsius entry is the commonest error); the larger $P$ goes with the larger $T$, so $\ln(P_2/P_1)$ and $(1/T_1-1/T_2)$ have the same sign; Philippine sources say "Clausius-Clapeyron" for the same equation; use molar $h_{fg}$ with $R_u$, or mass $h_{fg}$ with $R$, never mixed.
- **Sanity check:** the result is 1 to 2 % from the table value over a 20-K span; vapor pressure of water about doubles every 15 to 20 K near 100 deg C.

**Pattern 2. Exact Clapeyron: $h_{fg}$, slope or melting-point change**

- **Spot it:** "slope of the saturation curve", "find $h_{fg}$ from $P$, $v_f$, $v_g$ and the slope", "how much does pressure change the freezing point".
- **3-Minute Steps:**
  1. $v_{12}=v_2-v_1$ for the two phases; $T$ in K.
  2. $\dfrac{dP}{dT}=\dfrac{h_{12}}{Tv_{12}}$ (any one of the three unknowns).
  3. Slope from a finite difference over a small $\Delta T$, centered on the state.
- **Traps and conventions:** the Clapeyron equation uses $v_{fg}$, not $v_g$ (that is the Clausius simplification); melting of water has $v_{if}<0$ so the slope is negative; kJ = kPa$\cdot$m$^3$ keeps units clean.
- **Sanity check:** for water at 100 deg C the slope is about 3.6 kPa/K; $h_{fg}\approx2257$ kJ/kg.

**Pattern 3. $c_p-c_v$**

- **Spot it:** "difference of the specific heats", "given $\beta$ and $\alpha$ (or $\kappa$)", "gas obeying $P(v-a)=RT$", "show $c_p-c_v=R$".
- **3-Minute Steps:**
  1. Ideal gas (or $P(v-a)=RT$): $c_p-c_v=R$ and stop.
  2. Otherwise $c_p-c_v=\dfrac{vT\beta^2}{\alpha}$ in consistent SI units ($\alpha$ in Pa$^{-1}$ gives J/kg$\cdot$K).
  3. From tables: $-T(\partial v/\partial T)_P^2(\partial P/\partial v)_T$ with finite differences.
- **Traps and conventions:** $T$ in kelvin; $\beta$ in K$^{-1}$; the Cengel symbol $\alpha$ for compressibility is often written $\kappa$ elsewhere; the "Mayer relation" is $c_p-c_v=R$ in many references and the general form in Cengel.[^mayer-name]
- **Sanity check:** $c_p\ge c_v$ always; the difference is under 1 % of $c_p$ for liquids at 1 atm and equals $R$ for gases.

**Pattern 4. Throttling and the Joule-Thomson coefficient**

- **Spot it:** "throttled", "expansion valve", "porous plug", "Joule-Thomson coefficient is zero / negative / positive", "inversion temperature".
- **3-Minute Steps:**
  1. Throttling: $h_1=h_2$. Find $T_2$ from $h_2$ and $P_2$ in the table (a steam or refrigerant problem) or use $\Delta T=\mu_{JT}\,\Delta P$ when $\mu_{JT}$ is given.
  2. Read the sign: $\mu_{JT}>0$ cooling, $=0$ no change, $<0$ heating.
  3. Ideal gas: $T_2=T_1$.
- **Traps and conventions:** $\Delta P$ is **negative** in throttling, so a positive $\mu_{JT}$ gives a **drop** in $T$; spelling varies ("Joule-Thompson"); entropy rises in throttling (irreversible) even though $h$ is constant.
- **Sanity check:** $\Delta T$ is about 0.2 to 0.3 K per bar for air and nitrogen near room temperature; ideal gas gives zero.

**Pattern 5. Gibbs, Helmholtz and Maxwell recall**

- **Spot it:** "Gibbs function", "Helmholtz function", "which Maxwell relation follows from ...".
- **3-Minute Steps:**
  1. $g=h-Ts$, $a=u-Ts$ with $T$ in kelvin and $s$ in kJ/kg$\cdot$K.
  2. $dg=-s\,dT+v\,dP$ gives $(\partial s/\partial P)_T=-(\partial v/\partial T)_P$; $da=-s\,dT-P\,dv$ gives $(\partial s/\partial v)_T=(\partial P/\partial T)_v$.
- **Traps and conventions:** the Gibbs function is **equal** in the two phases at saturation; Helmholtz is sometimes written $f$; mixing a mass-based $h$ with a molar $s$.
- **Sanity check:** $g_f=g_g$ on the saturation line (at 100 deg C both are $-68.6$ kJ/kg).

---

## Appendix A. Formula sheet

| Topic | Relation |
|---|---|
| Total differential | $dz=(\partial z/\partial x)_y\,dx+(\partial z/\partial y)_x\,dy$ |
| Exactness | $(\partial M/\partial y)_x=(\partial N/\partial x)_y$ |
| Reciprocity, cyclic | $(\partial x/\partial z)_y=1/(\partial z/\partial x)_y$; $(\partial x/\partial y)_z(\partial y/\partial z)_x(\partial z/\partial x)_y=-1$ |
| Gibbs equations | $du=T\,ds-P\,dv$; $dh=T\,ds+v\,dP$; $da=-s\,dT-P\,dv$; $dg=-s\,dT+v\,dP$ |
| Helmholtz, Gibbs | $a=u-Ts$; $g=h-Ts$ |
| Maxwell | $(\partial T/\partial v)_s=-(\partial P/\partial s)_v$; $(\partial T/\partial P)_s=(\partial v/\partial s)_P$; $(\partial s/\partial v)_T=(\partial P/\partial T)_v$; $(\partial s/\partial P)_T=-(\partial v/\partial T)_P$ |
| Clapeyron | $(dP/dT)_{sat}=h_{fg}/(Tv_{fg})=s_{fg}/v_{fg}$; general $h_{12}/(Tv_{12})$ |
| Clapeyron-Clausius | $\ln(P_2/P_1)=\dfrac{h_{fg}}{R}\left(\dfrac{1}{T_1}-\dfrac{1}{T_2}\right)$ |
| $du$, $dh$ | $du=c_v\,dT+[T(\partial P/\partial T)_v-P]\,dv$; $dh=c_p\,dT+[v-T(\partial v/\partial T)_P]\,dP$ |
| $ds$ | $ds=\dfrac{c_v}{T}dT+(\partial P/\partial T)_v\,dv=\dfrac{c_p}{T}dT-(\partial v/\partial T)_P\,dP$ |
| Specific heats vs $v$, $P$ | $(\partial c_v/\partial v)_T=T(\partial^2P/\partial T^2)_v$; $(\partial c_p/\partial P)_T=-T(\partial^2v/\partial T^2)_P$ |
| $\beta$, $\alpha$ | $\beta=\dfrac{1}{v}(\partial v/\partial T)_P$; $\alpha=-\dfrac{1}{v}(\partial v/\partial P)_T$ |
| $c_p-c_v$ | $T(\partial v/\partial T)_P(\partial P/\partial T)_v=vT\beta^2/\alpha$; ideal gas $=R$ |
| Joule-Thomson | $\mu_{JT}=(\partial T/\partial P)_h=-\dfrac{1}{c_p}[v-T(\partial v/\partial T)_P]$; throttling $h_1=h_2$ |
| Departure factors | $Z_h=(\bar h^*-\bar h)/(R_uT_{cr})$; $Z_s=(\bar s^*-\bar s)/R_u$ |
| Real-gas changes | $h_2-h_1=(h_2-h_1)_{ideal}-RT_{cr}(Z_{h2}-Z_{h1})$; $s_2-s_1=(s_2-s_1)_{ideal}-R(Z_{s2}-Z_{s1})$; $u_2-u_1=(h_2-h_1)-R(Z_2T_2-Z_1T_1)$ |

## Appendix B. Board traps

1. **Celsius in a Clausius-Clapeyron problem.** Every temperature in $1/T_1-1/T_2$ is absolute. A Celsius entry gives a nonsense $h_{fg}$.
2. **Clapeyron against Clapeyron-Clausius.** Clapeyron (exact) uses $v_{fg}$ and the true slope; the integrated Clausius form assumes $v_{fg}\approx v_g=RT/P$ and constant $h_{fg}$. Do not use the Clausius form near the critical point.
3. **Which $R$.** $R=R_u/M$ for mass-based $h_{fg}$ (kJ/kg); $R_u=8.314$ for molar $h_{fg}$ (kJ/kmol).
4. **Constant $h_{fg}$.** The answer depends on where $h_{fg}$ is read; take it at the middle of the interval. A key that used the end value can sit 1 % away from yours.
5. **Sign of the melting slope.** Water, bismuth and gallium have $v_{if}<0$ and a negative melting slope; most other substances have $v_{if}>0$.
6. **Throttling is constant enthalpy, not constant entropy.** Entropy increases. Temperature falls only if $\mu_{JT}>0$.
7. **Sign of $\mu_{JT}$ and of $\Delta P$.** Throttling lowers $P$, so $\Delta P<0$; a positive $\mu_{JT}$ gives $\Delta T<0$. A negative coefficient means the temperature rises.
8. **Ideal gas does not cool on throttling.** $\mu_{JT}=0$ because $h=h(T)$. A cooling effect needs a real gas below its inversion temperature.
9. **$c_p-c_v=R$ only for ideal gases.** For liquids it is $vT\beta^2/\alpha$, tiny at 1 atm.
10. **Name and symbol clashes.** Cengel uses $\alpha$ for isothermal compressibility and $\beta$ for expansivity; others use $\kappa$. "Mayer relation" means $c_p-c_v=R$ in many references and Eq. 12-49 in Cengel.[^mayer-name]
11. **Spelling.** "Joule-Thompson" and "Clausius-Clapeyron" appear in board items; the physics is the same.
12. **Helmholtz symbol.** Cengel's $a$ is $f$ or $A$ elsewhere; $g=h-Ts$ and $a=u-Ts$ use absolute temperature.
13. **Maxwell relations are for simple compressible systems.** Do not apply them where electric, magnetic or surface work enters.
14. **Departure charts are generalized.** They are accurate to a few percent for most gases and poor near the critical point or for polar fluids; the ideal-gas answer can be 70 % off in heat transfer (Example 20).
15. **Units.** kJ = kPa$\cdot$m$^3$; with $\alpha$ in kPa$^{-1}$ and $v$ in m$^3$/kg, $vT\beta^2/\alpha$ is in kJ/kg$\cdot$K.

## Appendix C. Source index

**Cengel and Boles, *Thermodynamics: An Engineering Approach*, 8th edition (2015)** (printed page = PDF page minus 27)

| Pages | Content | Section |
|---|---|---|
| 655 | Chapter 12 opener and objectives | not used (introduction) |
| 656-657 | Derivatives, Example 12-1 | 1, Example 1 |
| 657-659 | Partial derivatives, total differential, Example 12-2 | 1, Example 2 |
| 659-660 | Partial-derivative relations, reciprocity, cyclic, Example 12-3 | 1, Example 3 |
| 661-662 | Gibbs equations, Helmholtz and Gibbs functions, Maxwell relations, Example 12-4 | 2, Example 4 |
| 662-664 | Clapeyron equation, Example 12-5, Clapeyron-Clausius equation | 3.1, 3.2, Example 6 |
| 665 | Example 12-6, extrapolating saturation data | 3.3, Example 9 |
| 665-668 | General relations for $du$, $dh$, $ds$ | 4.1 |
| 668-670 | Specific heats, $c_p-c_v$, Mayer relation | 4.2, 4.3 |
| 670-671 | Examples 12-7 (van der Waals $\Delta u$) and 12-8 | 4.1, 4.2, Example 13 |
| 671-672 | Example 12-9, $c_p-c_v$ of an ideal gas | 4.3, Example 14 |
| 672-674 | Joule-Thomson coefficient, inversion line, Example 12-10 | 5, Example 17 |
| 674-677 | Real-gas $\Delta h$, $\Delta u$, $\Delta s$, departure charts | 6 |
| 677-678 | Example 12-11, propane compression | 6, Example 20 |
| 679 | Summary | not used (duplicates the sections) |
| 680-681 | Problems 12-1 to 12-43 | Problem 12-33 in Example 16; others not used |

Board-style examples (5, 7, 8, 10, 11, 12, 15, 18, 19, 21) are built on the relations of the sections shown. Water, R-134a and nitrogen properties not printed in the text are from CoolProp 8.1.0.

[^r134a-table]: Cengel prints a tabulated $h_{fg}=182.33$ kJ/kg for R-134a at 20 deg C. CoolProp (current R-134a reference equation) gives 182.28 kJ/kg, 0.05 kJ/kg lower; the source of that small difference was not traced. The Clapeyron estimate of 182.62 kJ/kg is 0.16 % above Cengel's table value. *(Cengel p. 664)*

[^mayer-name]: Cengel names Eq. 12-49, $c_p-c_v=vT\beta^2/\alpha$, the Mayer relation after J. R. Mayer. Many references use "Mayer's relation" for the ideal-gas special case $c_p-c_v=R$. The two agree for an ideal gas, where $vT\beta^2/\alpha=Pv/T=R$. *(Cengel p. 669)*

[^symbols]: Cengel writes $\alpha$ for isothermal compressibility; other textbooks write $\kappa$, and some use $\alpha$ for volume expansivity. Check the definition before using a symbol from a different book. *(Cengel p. 669)*
