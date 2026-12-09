---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: "Renewable Energy and Energy Management"
topic: "Nuclear energy & advanced reactors"
subtopic:
  - "Nuclear Physics & Reactors"
  - "Safety, Fusion & Economics"
semester: "3rd Year - 2nd Semester"
board-subject: PIPE
status: unread
concepts:
  - Recoverable fission energy (200 MeV), fission rate per thermal watt, and U-235 burnup
  - Microscopic and macroscopic neutron cross-sections, mean free path, and neutron flux
  - Neutron moderation, lethargy, average logarithmic energy decrement, and moderating ratio
  - Four-factor and six-factor criticality formulas (k_inf and k_eff)
  - Reactivity (Delta k/k, pcm, dollars) and delayed-neutron control margin
  - One-group reactor period, doubling time, prompt criticality, and reactivity feedback coefficients
  - Xenon-135 fission-product poisoning and the post-shutdown iodine pit
  - Linear heat generation rate, PWR fuel-pin radial conduction, and centerline melting limit
  - Critical Heat Flux (CHF), Departure from Nucleate Boiling Ratio (DNBR), and cladding oxidation limit
  - Nuclear fuel cycle, uranium enrichment mass balance, burnup (GWd/tU), and waste classification
  - Reactor generations (Gen I through Gen III+), CANDU/PHWR, and integral Small Modular Reactors (SMRs)
  - Generation IV systems: VHTR, SFR, LFR, MSR, SCWR, and GFR thermodynamic tradeoffs
  - Post-SCRAM decay heat (Way-Wigner correlation), Defense-in-Depth, and passive safety
  - Engineering lessons from Three Mile Island, Chernobyl, and Fukushima Daiichi
  - Deuterium-Tritium (D-T) fusion, Lawson triple product, tokamak confinement, and lithium tritium breeding
  - Nuclear LCOE structure, Interest During Construction (IDC), and baseload capacity-factor sensitivity
  - Philippine nuclear context: BNPP, EO 164, DOE NEP-IAC, IAEA Milestones, and PEP 2023-2050 targets
sources:
  - "Lamarsh & Baratta, Introduction to Nuclear Engineering (4th ed.), Chs. 3, 5, 6, 7, 8, 11"
  - "Todreas & Kazimi, Nuclear Systems Vol. I: Thermal Hydraulic Fundamentals (2nd ed.), Chs. 2, 8, 13"
  - "El-Wakil, Powerplant Technology, Chs. 9, 10, 11"
  - "Glasstone & Sesonske, Nuclear Reactor Engineering (4th ed.), Vol. 1 & 2"
  - "IAEA, Advanced Reactors Information System (ARIS) & Milestones in the Development of a National Infrastructure for Nuclear Power (NG-G-3.1)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 13 (pp. 573-575)"
  - "DOE Philippines, Philippine Energy Plan (PEP 2023-2050) & Executive Order No. 164 (2022)"
tags:
  - nuclear-energy
  - advanced-reactors
  - smr
  - generation-iv
  - reactor-physics
  - nuclear-safety
  - nuclear-fusion
  - renewable-energy-and-energy-management
  - reading-pack
needs:
  - "[[Non-conventional and Nuclear Power Plants]]"
---

# Nuclear energy & advanced reactors

> [!abstract] Overview
> - **Section 1** establishes recoverable fission energy ($200\ \text{MeV}$), $^{235}\text{U}$ consumption rates, neutron cross-sections, flux, and neutron moderation mechanics (Worked Example 1).
> - **Section 2** builds the four-factor and six-factor neutron balance ($k_\infty$ and $k_{\text{eff}}$), reactivity units ($\text{pcm}$ and dollars), delayed-neutron reactor period, reactivity feedback coefficients, and $^{135}\text{Xe}$ poisoning (Worked Example 2).
> - **Section 3** analyzes fuel-pin radial heat transfer from $\text{UO}_2$ centerline to pressurized coolant, Critical Heat Flux and DNBR limits, uranium enrichment mass balances, burnup, and waste classes (Worked Example 3).
> - **Section 4** traces reactor evolution from conventional water-cooled plants to Generation III+, integral Small Modular Reactors (SMRs), and the six Generation IV concepts and quantifies high-temperature thermal efficiency gains (Worked Example 4).
> - **Section 5** covers post-shutdown decay heat via the Way-Wigner equation, Defense-in-Depth, passive safety, accident engineering lessons (Three Mile Island, Chernobyl, Fukushima), and D-T nuclear fusion with lithium tritium breeding (Worked Example 5).
> - **Section 6** evaluates nuclear Levelized Cost of Electricity (LCOE), Interest During Construction (IDC), baseload capacity-factor sensitivity, and the Philippine nuclear energy program under EO 164 and PEP 2023-2050 (Worked Example 6).
> - **Section 7, Solving Guide, and Appendices** provide seven folded self-checks, a 3-minute board solving guide, a consolidated formula sheet, twelve board traps, and the source index. Introductory plant layouts and basic reactor descriptions live in [[Non-conventional and Nuclear Power Plants]].

**Sources.** Reactor physics, neutron moderation, criticality, and kinetics follow John R. Lamarsh and Anthony J. Baratta, *Introduction to Nuclear Engineering* (4th ed., cited as *Lamarsh & Baratta*) and Samuel Glasstone and Alexander Sesonske, *Nuclear Reactor Engineering* (4th ed., cited as *Glasstone & Sesonske*). Core thermal-hydraulics and fuel-pin conduction follow Neil E. Todreas and Mujid S. Kazimi, *Nuclear Systems Vol. I* (2nd ed., cited as *Todreas & Kazimi*) and M. M. El-Wakil, *Powerplant Technology* (cited as *El-Wakil*). Advanced reactor classifications and national infrastructure milestones follow the *IAEA Advanced Reactors Information System (ARIS)* and *IAEA NG-G-3.1*. Philippine board survey definitions come from *Capote & Mandawe, Power Plant Engineering Reviewer* (Ch. 13, pp. 573-575), and local policy targets come from *Executive Order No. 164 (2022)* and the *DOE Philippine Energy Plan (PEP 2023-2050)*.

**How to read this pack.** Sections 1 and 2 establish how a reactor core sustains and controls a chain reaction. Section 3 translates that nuclear heat into fuel-rod temperatures, boiling margins, and fuel supply requirements. Section 4 applies those constraints to modern SMRs and Generation IV designs. Section 5 addresses post-shutdown cooling, accident physics, and fusion power. Section 6 connects plant engineering to utility economics and Philippine energy planning. Work through each numbered example right after reading its governing equations.

**Assumed background.** Plant-level components (reactor vessel, moderator, control rods, shielding, containment) and basic PWR, BWR, gas-cooled, and fast breeder layouts from [[Non-conventional and Nuclear Power Plants]]; radioactive decay kinetics, half-life, and binding energy per nucleon from [[Nuclear Chemistry and Radiochemistry]]; cylindrical conduction resistance and convective heat transfer from [[Conduction, Convection, Radiation and Heat Exchangers]]; Rankine and Brayton power cycles from [[Vapor and Combined Power Cycles]]; and discounting and LCOE fundamentals from [[Power Plant Economics]].

## 1. Fission energetics and neutron cross-sections

Inside a commercial pressurized water reactor (PWR), heat originates in cylindrical ceramic pellets of uranium dioxide ($\text{UO}_2$), each roughly $8\ \text{mm}$ wide and $10\ \text{mm}$ tall, stacked inside thin zirconium-alloy tubes submerged in pressurized water. When a slow neutron enters a $^{235}\text{U}$ nucleus inside one of those pellets, the nucleus splits into two heavy radioactive fragments, releases two or three fast neutrons, and converts a tiny fraction of nuclear mass into kinetic energy. Those fission fragments travel less than $0.01\ \text{mm}$ inside the ceramic pellet before colliding with neighboring atoms and turning their kinetic energy into heat. Without a continuous supply of neutrons at the right speed to keep triggering new fissions, the pellet cools down and power generation stops.

> [!tip] Quick fact
> One $^{235}\text{U}$ fission yields about **$200\ \text{MeV}$** ($3.204 \times 10^{-11}\ \text{J}$) of recoverable thermal energy. Producing $1\ \text{W}$ of thermal power requires **$3.12 \times 10^{10}\ \text{fissions/s}$**, and producing $1\ \text{MWd}$ of thermal energy fissions **$1.05\ \text{g}$** of $^{235}\text{U}$ (about **$1.23\ \text{g}$** total consumed when non-fission neutron capture is included) *(Lamarsh & Baratta, Ch. 3)*.

### 1.1 Recoverable fission energy and fuel consumption

Nuclear binding energy per nucleon peaks near iron ($A \approx 56$, around $8.8\ \text{MeV/nucleon}$) and drops to roughly $7.6\ \text{MeV/nucleon}$ in uranium ($A \approx 235$), as established in [[Nuclear Chemistry and Radiochemistry]]. Splitting one heavy uranium nucleus into two medium-mass fission products shifts roughly $235$ nucleons upward by about $0.85\ \text{MeV/nucleon}$, releasing approximately $200\ \text{MeV}$ of usable heat per event *(Lamarsh & Baratta, Ch. 3; El-Wakil, Ch. 9)*.

| Energy component | Typical energy per $^{235}\text{U}$ fission ($\text{MeV}$) | Where it deposits |
|---|---|---|
| Kinetic energy of fission fragments | $168$ | Locally inside the $\text{UO}_2$ fuel pellet |
| Prompt gamma rays | $7$ | Fuel, cladding, coolant, and thermal shield |
| Kinetic energy of prompt neutrons | $5$ | Moderator via elastic scattering |
| Beta decay of fission products | $8$ | Fuel pellet (continues after shutdown) |
| Gamma decay of fission products | $7$ | Fuel and core structures (continues after shutdown) |
| Capture gamma rays from non-fission absorption | $5$ | Core structures and reflector |
| **Total recoverable thermal energy ($E_f$)** | **$\approx 200$** | **Converted to reactor thermal output** |
| Antineutrinos (unrecoverable) | $\approx 12$ | Escapes the reactor and Earth without interacting |

Because $1\ \text{eV} = 1.6022 \times 10^{-19}\ \text{J}$, the recoverable energy per fission is:

$$E_f = 200\ \text{MeV} \times 1.6022 \times 10^{-13}\ \text{J/MeV} = 3.204 \times 10^{-11}\ \text{J/fission}$$

A reactor operating at thermal power $P_{\text{th}}$ (in watts) therefore sustains a total fission rate $R_{f,\text{tot}}$:

$$R_{f,\text{tot}} = \frac{P_{\text{th}}}{E_f} \approx \left(3.121 \times 10^{10}\ \frac{\text{fissions}}{\text{s}\cdot\text{W}}\right) P_{\text{th}}$$

Not every thermal neutron absorbed by $^{235}\text{U}$ causes fission. Roughly $14.5\%$ of absorptions undergo **radiative capture**, forming $^{236}\text{U}$ and emitting a gamma ray without splitting the nucleus. The capture-to-fission ratio for thermal neutrons in $^{235}\text{U}$ is $\alpha = \sigma_\gamma / \sigma_f \approx 0.169$ *(Lamarsh & Baratta, Ch. 3)*. Consequently, the total mass of $^{235}\text{U}$ destroyed per unit time exceeds the fissioned mass by the factor $(1 + \alpha)$:

$$\dot{m}_{235,\text{fiss}} = \frac{R_{f,\text{tot}}}{N_A} M_{235}, \qquad \dot{m}_{235,\text{cons}} = (1 + \alpha)\,\dot{m}_{235,\text{fiss}}$$

where $N_A = 6.022 \times 10^{23}\ \text{atoms/mol}$ and $M_{235} = 235.04\ \text{g/mol}$. Converting to megawatt-days thermal ($\text{MWd}_{\text{th}}$) gives two standard engineering rules of thumb: **$1.05\ \text{g/MWd}_{\text{th}}$ fissioned** and **$1.23\ \text{g/MWd}_{\text{th}}$ consumed**. Compared with bituminous coal ($\sim 25\ \text{MJ/kg}$, requiring roughly $3{,}450\ \text{kg}$ per $\text{MWd}_{\text{th}}$), fissile $^{235}\text{U}$ has an energy density more than two million times greater per unit mass.

### 1.2 Microscopic and macroscopic cross-sections and neutron flux

Neutrons carry no electrical charge, so they ignore atomic electron clouds and interact only when they strike a nucleus directly. Nuclear engineers quantify the probability of an interaction using an effective target area called the **microscopic cross-section**.

> [!info] Microscopic and macroscopic cross-section
> The **microscopic cross-section** ($\sigma$) is the effective nuclear target area presented by a single nucleus to an incident neutron for a specific reaction (fission $\sigma_f$, radiative capture $\sigma_\gamma$, absorption $\sigma_a = \sigma_f + \sigma_\gamma$, or scattering $\sigma_s$). Multiplying $\sigma$ by the atomic number density $N$ ($\text{atoms/cm}^3$) gives the **macroscopic cross-section** ($\Sigma$), which represents the probability of interaction per unit path length traveled by the neutron.
>
> Formula: $\Sigma = N\sigma$, with $N = \dfrac{\rho N_A}{M}$ and mean free path $\lambda = \dfrac{1}{\Sigma}$
>
> Units: $\sigma$ in barns ($1\ \text{b} = 10^{-24}\ \text{cm}^2 = 10^{-28}\ \text{m}^2$); $\Sigma$ in $\text{cm}^{-1}$ (or $\text{m}^{-1}$); $\lambda$ in $\text{cm}$ (or $\text{m}$)
>
> Example: For pure $^{235}\text{U}$ thermal fission, $\sigma_f \approx 585\ \text{b}$ and $\sigma_\gamma \approx 99\ \text{b}$ at $0.0253\ \text{eV}$ ($2{,}200\ \text{m/s}$).
>
> *(Lamarsh & Baratta, Ch. 3)*

In a reactor core containing $n$ neutrons per cubic centimeter moving at speed $v$ ($\text{cm/s}$), the product $\phi = n v$ is the **neutron flux** (units: $\text{neutrons/cm}^2\cdot\text{s}$), representing the total path length traced by all neutrons in $1\ \text{cm}^3$ during one second. Multiplying the total path length per unit volume ($\phi$) by the interaction probability per unit path length ($\Sigma$) directly yields the **volumetric reaction rate** $R$:

$$R = \Sigma \phi = N \sigma \phi \quad \left(\frac{\text{reactions}}{\text{cm}^3\cdot\text{s}}\right)$$

Integrating the fission reaction rate across the core volume $V$ and multiplying by the recoverable energy per fission $E_f$ gives the core thermal power:

$$P_{\text{th}} = E_f \Sigma_f \bar{\phi} V$$

where $\bar{\phi}$ is the core-averaged neutron flux. Commercial PWRs typically operate at thermal fluxes of $2 \times 10^{13}$ to $5 \times 10^{13}\ \text{n/cm}^2\cdot\text{s}$ *(Lamarsh & Baratta, Ch. 3; El-Wakil, Ch. 9)*.

### 1.3 Neutron energy spectrum and moderation

Prompt neutrons emerge from fission at an average kinetic energy of about **$2\ \text{MeV}$** (speed $\approx 2 \times 10^7\ \text{m/s}$). At $2\ \text{MeV}$, the fission cross-section of $^{235}\text{U}$ is only about $1.3\ \text{b}$. Once slowed to thermal equilibrium with the core moderator at room-reference energy **$0.0253\ \text{eV}$** ($2{,}200\ \text{m/s}$), $\sigma_f$ for $^{235}\text{U}$ rises to **$585\ \text{b}$** (a factor of more than $400$). By contrast, $^{238}\text{U}$ is **fertile** rather than **fissile**: it cannot fission below a threshold of roughly $1\ \text{MeV}$, and between $1\ \text{eV}$ and $10\ \text{keV}$ it exhibits sharp **resonance absorption peaks** that capture neutrons without fissioning and convert $^{238}\text{U}$ into $^{239}\text{Pu}$ *(Lamarsh & Baratta, Ch. 3; Glasstone & Sesonske, Ch. 2)*.

![[re-nuc-01-fission-cross-section-moderation.webp|560]]
*Fission cross-sections of $^{235}\text{U}$ and $^{238}\text{U}$ across thermal, epithermal/resonance, and fast neutron energies (left), and moderating ratio versus collisions required to thermalize a $2\ \text{MeV}$ neutron for common moderators (right). Data basis: Lamarsh & Baratta, Chs. 3 and 5.*

To slow fast neutrons through the $^{238}\text{U}$ resonance region quickly without absorbing them, thermal reactors use a **moderator** made of light nuclei. From elastic billiard-ball collision mechanics, a neutron loses the largest fraction of its energy when colliding with a nucleus of nearly equal mass (hydrogen, $A = 1$). The **average logarithmic energy decrement per collision**, $\xi$, depends only on the moderator mass number $A$:

$$\xi = 1 + \frac{\alpha_c \ln \alpha_c}{1 - \alpha_c}, \qquad \alpha_c = \left(\frac{A - 1}{A + 1}\right)^2$$

For $A > 10$, $\xi \approx 2 / (A + 2/3)$; for hydrogen ($A = 1$), $\xi = 1.000$. The average number of collisions to slow a neutron from $E_0 = 2\ \text{MeV}$ to thermal energy $E_{\text{th}} = 0.0253\ \text{eV}$ is $\ln(E_0/E_{\text{th}})/\xi \approx 18.2 / \xi$. Because a good moderator must both scatter neutrons effectively and absorb very few of them, engineers rank moderators by their **moderating ratio** $\text{MR} = \xi \Sigma_s / \Sigma_a$ *(Lamarsh & Baratta, Ch. 5; El-Wakil, Ch. 9)*.

| Moderator | Mass number $A$ | $\xi$ | Collisions ($2\ \text{MeV} \to 0.025\ \text{eV}$) | Moderating ratio $\text{MR}$ | Primary reactor application |
|---|---|---|---|---|---|
| Light water ($\text{H}_2\text{O}$) | $1, 16$ | $0.920$ | $\approx 18$ | $71$ | PWR, BWR, integral SMR (needs enriched U) |
| Heavy water ($\text{D}_2\text{O}$) | $2, 16$ | $0.509$ | $\approx 35$ | $5{,}670$ | CANDU / PHWR (runs on natural U) |
| Beryllium ($\text{Be}$) | $9$ | $0.209$ | $\approx 86$ | $143$ | Research reactors, reflectors |
| Graphite ($\text{C}$) | $12$ | $0.158$ | $\approx 114$ | $192$ | AGR, HTGR / VHTR, RBMK |

> [!tip] Quick fact
> Light water slows neutrons in the fewest collisions ($\sim 18$), but hydrogen absorbs enough thermal neutrons ($\text{MR} = 71$) that PWRs and BWRs require **enriched uranium ($3\%$ to $5\%$ $^{235}\text{U}$)**. Heavy water absorbs almost no neutrons ($\text{MR} = 5{,}670$), so CANDU reactors can burn **natural uranium ($0.711\%$ $^{235}\text{U}$)** *(Lamarsh & Baratta, Ch. 5)*.

> [!example] Worked Example 1. Fission rate, $^{235}\text{U}$ burnup, and thermal flux in a $1{,}000\ \text{MW}_e$ PWR
> A pressurized water reactor delivers $1{,}000\ \text{MW}_e$ at a net thermal efficiency of $33\%$. Its active core has a volume of $32\ \text{m}^3$ and a core-averaged macroscopic fission cross-section $\Sigma_f = 0.085\ \text{cm}^{-1}$. Take $E_f = 200\ \text{MeV/fission}$ and a thermal capture-to-fission ratio $\alpha = 0.169$. Determine: (a) the reactor thermal power and total fission rate, (b) the daily $^{235}\text{U}$ mass fissioned and total $^{235}\text{U}$ consumed, (c) the total $^{235}\text{U}$ consumed over an $18\text{-month}$ ($540\text{-day}$) refueling cycle at a $90\%$ capacity factor, and (d) the core-averaged thermal neutron flux $\bar{\phi}$. *(Board-format example based on Lamarsh & Baratta, Ch. 3)*
>
> **Basis.** Steady-state operation; $1\ \text{MeV} = 1.6022 \times 10^{-13}\ \text{J}$; $N_A = 6.022 \times 10^{23}\ \text{atoms/mol}$; $M_{235} = 235.04\ \text{g/mol}$; $1\ \text{m}^3 = 10^6\ \text{cm}^3$.
>
> **(a) Thermal power and total fission rate**
>
> $$P_{\text{th}} = \frac{P_e}{\eta_{\text{th}}} = \frac{1{,}000\ \text{MW}_e}{0.33} = 3{,}030.3\ \text{MW}_{\text{th}} = 3.0303 \times 10^9\ \text{W}$$
>
> $$E_f = (200\ \text{MeV})(1.6022 \times 10^{-13}\ \text{J/MeV}) = 3.2044 \times 10^{-11}\ \text{J/fission}$$
>
> $$R_{f,\text{tot}} = \frac{P_{\text{th}}}{E_f} = \frac{3.0303 \times 10^9\ \text{J/s}}{3.2044 \times 10^{-11}\ \text{J/fission}} = 9.457 \times 10^{19}\ \text{fissions/s}$$
>
> **(b) Daily $^{235}\text{U}$ fissioned and consumed**
>
> $$\dot{m}_{235,\text{fiss}} = \frac{(9.457 \times 10^{19}\ \text{s}^{-1})(86{,}400\ \text{s/day})}{6.0221 \times 10^{23}\ \text{atoms/mol}}(235.04\ \text{g/mol}) = 3{,}189\ \text{g/day} = 3.19\ \text{kg/day}$$
>
> $$\dot{m}_{235,\text{cons}} = (1 + \alpha)\,\dot{m}_{235,\text{fiss}} = (1 + 0.169)(3.189\ \text{kg/day}) = 3.73\ \text{kg/day}$$
>
> **(c) Total $^{235}\text{U}$ consumed over one 18-month refueling cycle**
>
> $$\text{EFPD} = (540\ \text{days})(0.90) = 486\ \text{effective full-power days}$$
>
> $$m_{235,\text{cycle}} = (3.728\ \text{kg/day})(486\ \text{days}) = 1{,}812\ \text{kg}$$
>
> **(d) Core-averaged thermal neutron flux**
>
> $$V = (32\ \text{m}^3)(10^6\ \text{cm}^3/\text{m}^3) = 3.2 \times 10^7\ \text{cm}^3$$
>
> $$\bar{\phi} = \frac{R_{f,\text{tot}}}{\Sigma_f V} = \frac{9.457 \times 10^{19}\ \text{s}^{-1}}{(0.085\ \text{cm}^{-1})(3.2 \times 10^7\ \text{cm}^3)} = 3.48 \times 10^{13}\ \text{n/cm}^2\cdot\text{s}$$
>
> > [!success] Answer
> > (a) $P_{\text{th}} = 3{,}030\ \text{MW}_{\text{th}}$, $R_{f,\text{tot}} = 9.46 \times 10^{19}\ \text{fissions/s}$; (b) $3.19\ \text{kg/day}$ fissioned, $3.73\ \text{kg/day}$ consumed; (c) $1{,}812\ \text{kg}$ of $^{235}\text{U}$ per cycle; (d) $\bar{\phi} = 3.48 \times 10^{13}\ \text{n/cm}^2\cdot\text{s}$.

Sanity check: $3{,}030\ \text{MW}_{\text{th}} \times 1.23\ \text{g/MWd} = 3{,}727\ \text{g/day} = 3.73\ \text{kg/day}$, which matches the Avogadro calculation. Notice that a $1{,}000\ \text{MW}_e$ coal plant burns roughly $9{,}000$ to $10{,}000$ metric tons of coal every single day, whereas this PWR consumes under $4\ \text{kg/day}$ of fissile $^{235}\text{U}$.

## 2. Neutron balance and reactor kinetics

Operating a nuclear reactor safely means balancing neutron production against neutron loss down to a few parts in $100{,}000$. Inside a PWR core, vertical clusters of silver-indium-cadmium or boron-carbide control rods slide inside guide tubes in the fuel assemblies, while dissolved boric acid in the primary water absorbs excess neutrons uniformly across the core. If neutron production exceeds loss by even $1\%$ without a brake, core power climbs exponentially; if loss exceeds production, the chain reaction dies out.

> [!tip] Quick fact
> A reactor is **subcritical** when $k_{\text{eff}} < 1$ ($\rho < 0$), **critical** (steady power) when $k_{\text{eff}} = 1$ ($\rho = 0$), and **supercritical** when $k_{\text{eff}} > 1$ ($\rho > 0$). Mechanical control of a reactor is possible only because about **$0.65\%$** of $^{235}\text{U}$ fission neutrons are **delayed** by seconds *(Lamarsh & Baratta, Ch. 7)*.

### 2.1 Four-factor and six-factor criticality formulas

Track $n_0$ thermal neutrons absorbed in the fuel during one generation. The ratio of neutrons in the next generation ($n_1$) to the current generation ($n_0$) is the **effective multiplication factor**, $k_{\text{eff}}$. In an infinitely large core with zero boundary leakage, the multiplication factor is $k_\infty$, given by the **four-factor formula**; adding finite-core leakage gives the **six-factor formula** *(Lamarsh & Baratta, Ch. 6; El-Wakil, Ch. 9)*:

$$k_\infty = \eta\,\varepsilon\,p\,f, \qquad k_{\text{eff}} = k_\infty\,P_{\text{FNL}}\,P_{\text{TNL}} = \eta\,\varepsilon\,p\,f\,P_{\text{FNL}}\,P_{\text{TNL}}$$

| Factor | Symbol | Physical definition | Typical PWR value |
|---|---|---|---|
| Reproduction factor | $\eta$ | Average fast fission neutrons produced per thermal neutron absorbed in fuel: $\eta = \nu\,\sigma_{f,\text{fuel}}/\sigma_{a,\text{fuel}}$ | $1.65\text{--}1.95$ (for $3\text{--}5\%$ LEU) |
| Fast fission factor | $\varepsilon$ | Ratio of total fission neutrons (thermal + fast $^{238}\text{U}$ fission) to thermal fission neutrons alone | $1.02\text{--}1.06$ |
| Resonance escape probability | $p$ | Fraction of fast neutrons that slow down past the $^{238}\text{U}$ resonance band without capture | $0.82\text{--}0.89$ |
| Thermal utilization factor | $f$ | Fraction of absorbed thermal neutrons that are absorbed in the fuel rather than moderator, cladding, or control rods | $0.70\text{--}0.85$ |
| Fast non-leakage probability | $P_{\text{FNL}}$ | Fraction of fast neutrons that do not escape the core boundary while slowing down | $0.95\text{--}0.98$ |
| Thermal non-leakage probability | $P_{\text{TNL}}$ | Fraction of thermal neutrons that do not escape the core boundary before absorption | $0.97\text{--}0.99$ |

A freshly fueled core is built with **excess reactivity** ($k_{\text{eff}} > 1$ before inserting control rods or soluble boron) so it can stay critical for $18$ to $24$ months as $^{235}\text{U}$ depletes and neutron-absorbing fission products accumulate.

![[re-nuc-02-neutron-lifecycle-kinetics.webp|560]]
*Six-factor neutron life cycle showing where neutrons multiply and where they are lost (left), and reactor power response after a $+50\ \text{pcm}$ reactivity insertion comparing delayed-neutron kinetics against a hypothetical prompt-only core (right). Data basis: Lamarsh & Baratta, Chs. 6 and 7.*

### 2.2 Reactivity and delayed-neutron kinetics

> [!info] Reactivity ($\rho$)
> **Reactivity** measures the fractional departure of a reactor from criticality. Because operating reactivity changes are tiny, nuclear engineers express $\rho$ in **pcm** (*per cent mille*, $1\ \text{pcm} = 10^{-5}$) or in **dollars** ($\$ = \rho / \beta_{\text{eff}}$, with $1\ \text{dollar} = 100\ \text{cents}$).
>
> Formula: $\rho = \dfrac{k_{\text{eff}} - 1}{k_{\text{eff}}}$, $\quad \rho_{\text{pcm}} = 10^5\,\rho$, $\quad \rho_{\$} = \dfrac{\rho}{\beta_{\text{eff}}}$
>
> Units: dimensionless ($\Delta k/k$), $\text{pcm}$, or dollars ($\$$)
>
> Example: For $k_{\text{eff}} = 1.0005$, $\rho = 0.000500 = +50\ \text{pcm} \approx \$0.077$ ($7.7\ \text{cents}$) in a $^{235}\text{U}$ core ($\beta_{\text{eff}} = 0.0065$).
>
> *(Lamarsh & Baratta, Ch. 7)*

More than $99\%$ of fission neutrons are **prompt neutrons**, born within $10^{-14}\ \text{s}$ of fission and living only $\ell_p \approx 10^{-4}\ \text{s}$ in a thermal reactor before causing the next fission. If all neutrons were prompt, a small $+50\ \text{pcm}$ insertion would give a reactor period $T_p = \ell_p / \rho = 10^{-4} / (5 \times 10^{-4}) = 0.20\ \text{s}$, multiplying power by $e^{5} \approx 148$ in a single second before any mechanical control rod could move.

Control is physically possible because a small fraction $\beta$ of neutrons are **delayed neutrons**, emitted seconds after fission during the beta decay of certain fission-product precursors (such as $^{87}\text{Br}$ and $^{137}\text{I}$). For thermal fission of $^{235}\text{U}$, $\beta \approx 0.0065$ ($650\ \text{pcm}$), with an average precursor decay constant $\lambda_{\text{eff}} \approx 0.08\ \text{s}^{-1}$ (mean delay $\sim 12.5\ \text{s}$). For $^{239}\text{Pu}$, $\beta \approx 0.0021$ ($210\ \text{pcm}$), which shrinks the control margin in plutonium-bearing (MOX) or fast cores *(Lamarsh & Baratta, Ch. 7)*.

As long as $\rho < \beta_{\text{eff}}$ (below **prompt criticality**, $\rho < \$1.00$), the chain reaction cannot sustain itself on prompt neutrons alone and must wait for the delayed precursors. Under the **one-group delayed-neutron approximation** for small reactivity steps ($\rho \ll \beta_{\text{eff}}$), the **stable reactor period** $T$ (time for power to change by a factor of $e = 2.718$) and **doubling time** $t_2$ are:

$$T \approx \frac{\beta_{\text{eff}} - \rho}{\lambda_{\text{eff}}\,\rho}, \qquad P(t) = P_0\,e^{t/T}, \qquad t_2 = T \ln 2 \approx 0.693\,T$$

If reactivity ever reaches or exceeds $\rho \ge \beta_{\text{eff}}$ (**prompt critical**, $\ge \$1.00$), delayed neutrons no longer govern the transient and power rises on the millisecond prompt-neutron timescale. Reactor protection systems and physical feedback mechanisms are engineered specifically to prevent prompt criticality.

### 2.3 Reactivity feedback coefficients and xenon-135 poisoning

Safe reactors rely on **negative reactivity feedback**, meaning any unintended rise in temperature or boiling automatically reduces $k_{\text{eff}}$ and pushes power back down without operator intervention *(Lamarsh & Baratta, Ch. 7; Glasstone & Sesonske, Ch. 5)*:

- **Fuel temperature (Doppler) coefficient ($\alpha_F = \partial \rho / \partial T_f < 0$):** As $\text{UO}_2$ heats up, thermal vibration of $^{238}\text{U}$ nuclei widens their resonance absorption peaks (**Doppler broadening**). More neutrons get captured in $^{238}\text{U}$. That lowers $p$ and inserts negative reactivity within milliseconds.
- **Moderator temperature coefficient ($\alpha_M = \partial \rho / \partial T_m < 0$):** As water heats up, it expands and becomes less dense. In an **under-moderated** LWR lattice, lower water density reduces neutron slowing-down and lowers both $p$ and $k_{\text{eff}}$.
- **Void coefficient ($\alpha_V = \partial \rho / \partial \alpha_{\text{void}}$):** Steam bubbles displace liquid water. In PWRs and BWRs, where water is the sole moderator, boiling removes moderation and makes $\alpha_V < 0$ (self-stabilizing). In a graphite-moderated, water-cooled reactor (such as the Soviet RBMK), graphite remains intact when water boils away, so removing water mainly removes a neutron absorber rather than the moderator. That creates a **positive void coefficient** ($\alpha_V > 0$).

A separate operational effect is **xenon-135 poisoning**. $^{135}\text{Xe}$ has the largest thermal neutron absorption cross-section of any known nuclide ($\sigma_a \approx 2.6 \times 10^6\ \text{b}$). Most $^{135}\text{Xe}$ forms from the beta decay of $^{135}\text{I}$ ($t_{1/2} = 6.57\ \text{h}$) and is destroyed during full-power operation by neutron capture ("burnout"). When a reactor shuts down or drops power abruptly, neutron burnout stops immediately while stored $^{135}\text{I}$ keeps decaying into $^{135}\text{Xe}$. Xenon concentration peaks $8$ to $11\ \text{hours}$ after shutdown, inserting up to $-3{,}000\ \text{pcm}$ of negative reactivity (the **iodine pit** or **xenon dead time**). If the core lacks enough excess reactivity to override this peak, the plant must wait $24$ to $40\ \text{hours}$ for $^{135}\text{Xe}$ ($t_{1/2} = 9.14\ \text{h}$) to decay before restarting *(Lamarsh & Baratta, Ch. 7)*.

> [!example] Worked Example 2. Six-factor criticality and delayed-neutron reactor period
> A thermal uranium reactor lattice has $\eta = 1.65$, $\varepsilon = 1.03$, $p = 0.87$, $f = 0.72$, $P_{\text{FNL}} = 0.97$, and $P_{\text{TNL}} = 0.98$. (a) Compute $k_\infty$, $k_{\text{eff}}$, and the excess reactivity in $\text{pcm}$. (b) After control rods bring the reactor to exact criticality ($k_{\text{eff}} = 1.0000$), an operator withdraws a rod bank slightly to insert $+50\ \text{pcm}$ of reactivity. Taking $\beta_{\text{eff}} = 0.0065$, $\lambda_{\text{eff}} = 0.08\ \text{s}^{-1}$, and $\ell_p = 10^{-4}\ \text{s}$, find the reactivity in dollars, the stable reactor period, the power doubling time, the power ratio $P(60\ \text{s})/P_0$, and compare with a hypothetical prompt-only period. *(Board-format example based on Lamarsh & Baratta, Chs. 6-7)*
>
> **Basis.** Six-factor neutron balance; one-group delayed-neutron approximation ($\rho \ll \beta_{\text{eff}}$).
>
> **(a) Infinite and effective multiplication factors**
>
> $$k_\infty = \eta\,\varepsilon\,p\,f = (1.65)(1.03)(0.87)(0.72) = 1.0646$$
>
> $$k_{\text{eff}} = k_\infty\,P_{\text{FNL}}\,P_{\text{TNL}} = (1.0646)(0.97)(0.98) = 1.0120$$
>
> $$\rho_{\text{init}} = \frac{k_{\text{eff}} - 1}{k_{\text{eff}}} = \frac{1.0120 - 1}{1.0120} = 0.01184 = +1{,}184\ \text{pcm}$$
>
> **(b) Reactivity in dollars, stable period, and power excursion for $+50\ \text{pcm}$**
>
> $$\rho = 50 \times 10^{-5} = 0.00050$$
>
> $$\rho_{\$} = \frac{\rho}{\beta_{\text{eff}}} = \frac{0.00050}{0.0065} = 0.0769\ \text{dollars} = 7.69\ \text{cents}$$
>
> $$T = \frac{\beta_{\text{eff}} - \rho}{\lambda_{\text{eff}}\,\rho} = \frac{0.0065 - 0.00050}{(0.08\ \text{s}^{-1})(0.00050)} = \frac{0.0060}{0.000040\ \text{s}^{-1}} = 150.0\ \text{s}$$
>
> $$t_2 = T \ln 2 = (150.0\ \text{s})(0.69315) = 104.0\ \text{s}$$
>
> $$\frac{P(60\ \text{s})}{P_0} = e^{60/150} = e^{0.40} = 1.492$$
>
> **Prompt-only comparison**
>
> $$T_p = \frac{\ell_p}{\rho} = \frac{10^{-4}\ \text{s}}{0.00050} = 0.200\ \text{s}$$
>
> > [!success] Answer
> > (a) $k_\infty = 1.0646$, $k_{\text{eff}} = 1.0120$, $\rho_{\text{init}} = +1{,}184\ \text{pcm}$; (b) $\rho = 7.69\ \text{cents}$, $T = 150\ \text{s}$, $t_2 = 104\ \text{s}$, $P(60\ \text{s})/P_0 = 1.49$ (versus $T_p = 0.20\ \text{s}$ without delayed neutrons).

## 3. Core thermal-hydraulics and nuclear fuel cycle

A nuclear reactor does not have a single fixed power ceiling imposed by neutron physics; instead, its maximum rating is set by **how fast heat can leave the ceramic fuel pellets without melting the fuel or overheating the cladding**. A commercial PWR fuel rod consists of sintered $\text{UO}_2$ pellets ($8.2\ \text{mm}$ diameter) inside a Zircaloy-4 tube ($9.5\ \text{mm}$ outer diameter, $0.57\ \text{mm}$ wall thickness) separated by a thin helium-filled radial gap ($\sim 0.08\ \text{mm}$). Helium is sealed inside the rod because it conducts heat well without reacting chemically with uranium or zirconium, and it accommodates thermal expansion and fission-gas release. Because ceramic $\text{UO}_2$ has low thermal conductivity ($k_f \approx 2.5$ to $3.5\ \text{W/m}\cdot\text{K}$), the centerline of the pellet runs more than $1{,}000{}^\circ\text{C}$ hotter than the pellet surface even during normal operation *(Todreas & Kazimi, Ch. 8)*.

> [!tip] Quick fact
> Three thermal limits govern water-cooled reactor cores: (1) **fuel centerline temperature** below $\text{UO}_2$ melting ($\sim 2{,}800{}^\circ\text{C}$ fresh, $\sim 2{,}600{}^\circ\text{C}$ irradiated), (2) **Departure from Nucleate Boiling Ratio ($\text{DNBR} \ge 1.30$)** to prevent cladding film-boiling burnout, and (3) **peak cladding temperature $\le 1{,}204{}^\circ\text{C}$ ($2{,}200{}^\circ\text{F}$)** during a LOCA to limit exothermic Zircaloy-steam oxidation *(Todreas & Kazimi, Chs. 8 and 13)*.

### 3.1 Fuel-pin radial conduction and DNBR thermal margin

In a cylindrical fuel rod of pellet radius $R_f$, inner cladding radius $R_i$, and outer cladding radius $R_o$, uniform volumetric heat generation $q'''$ ($\text{W/m}^3$) is conveniently expressed as the **linear heat generation rate** $q'$ ($\text{W/m}$ or $\text{kW/m}$) and the **cladding surface heat flux** $q''$ ($\text{W/m}^2$):

$$q' = q''' \pi R_f^2, \qquad q'' = \frac{q'}{2\pi R_o}$$

Applying steady-state cylindrical conduction (from [[Conduction, Convection, Radiation and Heat Exchangers]]) across the four radial thermal resistances in series (parabolic conduction inside the heat-generating pellet, helium gap conductance $h_g$, cylindrical conduction through the Zircaloy cladding of conductivity $k_c$, and forced convection $h_\infty$ into the bulk coolant at $T_\infty$) gives the **fuel centerline temperature** $T_{\text{CL}}$ *(Todreas & Kazimi, Ch. 8; El-Wakil, Ch. 10)*:

$$T_{\text{CL}} - T_\infty = q'\left[\frac{1}{4\pi k_f} + \frac{1}{2\pi R_f h_g} + \frac{\ln(R_o / R_i)}{2\pi k_c} + \frac{1}{2\pi R_o h_\infty}\right]$$

The first term has a useful consequence: $\Delta T_{\text{fuel}} = q' / (4\pi k_f)$ depends **only on the linear heat generation rate $q'$ and fuel conductivity $k_f$, not on the pellet radius $R_f$**. Making a fuel rod thinner does not lower $\Delta T_{\text{fuel}}$ at the same $q'$; it lowers the required $q'$ per rod by spreading the same core thermal power across more rods, while increasing total surface area for coolant heat transfer.

![[re-nuc-03-fuel-pin-thermal-profile.webp|560]]
*Computed radial temperature profile across a PWR fuel pin at $q' = 38\ \text{kW/m}$ showing the large temperature drops across the $\text{UO}_2$ pellet and helium gap (left), and the boiling curve illustrating the Critical Heat Flux (CHF) ceiling and DNBR safety margin (right). Data basis: Todreas & Kazimi, Chs. 8 and 13.*

At the cladding outer surface, heat transfers into pressurized water via single-phase convection or **subcooled nucleate boiling**, where tiny vapor bubbles detach rapidly and maintain very high heat-transfer coefficients ($h_\infty \approx 25{,}000$ to $50{,}000\ \text{W/m}^2\cdot\text{K}$). If local heat flux rises to the **Critical Heat Flux (CHF)**, bubbles coalesce into a continuous insulating vapor blanket over the cladding (**Departure from Nucleate Boiling**, DNB, in PWRs; **dryout** in BWRs). Because steam conducts heat poorly, cladding temperature spikes by hundreds of degrees within seconds and can rupture the rod. Designers therefore maintain a minimum **Departure from Nucleate Boiling Ratio (DNBR)** everywhere in the core:

$$\text{DNBR} = \frac{q''_{\text{CHF}}}{q''_{\text{actual}}} \ge 1.30$$

### 3.2 Nuclear fuel cycle and uranium enrichment

Before fuel enters a light-water reactor, uranium ore passes through the **front end** of the nuclear fuel cycle: mining and milling to yellowcake ($\text{U}_3\text{O}_8$), chemical conversion to uranium hexafluoride gas ($\text{UF}_6$), **isotopic enrichment** (using gas centrifuges to raise $^{235}\text{U}$ from its natural $0.711\%$ assay to $3\%$ to $5\%$ **low-enriched uranium (LEU)**, or $5\%$ to $19.75\%$ **HALEU** for advanced SMRs and Gen IV cores), reconversion to $\text{UO}_2$ powder, and pellet sintering and rod assembly *(Lamarsh & Baratta, Ch. 4; El-Wakil, Ch. 11)*.

For an enrichment cascade fed with natural uranium mass flow $F$ at feed assay $x_f = 0.00711$, producing enriched product $P$ at assay $x_p$ and depleted uranium tails $T$ at assay $x_t$ (typically $0.0020$ to $0.0030$), conserving total uranium mass ($F = P + T$) and $^{235}\text{U}$ mass ($F x_f = P x_p + T x_t$) yields the **feed-to-product ratio**:

$$\frac{F}{P} = \frac{x_p - x_t}{x_f - x_t}, \qquad \frac{T}{P} = \frac{F}{P} - 1$$

The separative effort required to enrich uranium is measured in **Separative Work Units (SWU)**, defined via the value function $V(x) = (2x - 1)\ln\left(\frac{x}{1 - x}\right)$ as $\text{SWU} = P\,V(x_p) + T\,V(x_t) - F\,V(x_f)$ *(Lamarsh & Baratta, Ch. 4)*.

In-core fuel utilization is measured by **burnup** $B$, the total thermal energy extracted per metric ton of initial heavy metal (uranium):

$$B = \frac{P_{\text{th}}\,\Delta t_{\text{EFPD}}}{m_{\text{U,init}}} \quad \left(\frac{\text{MWd}}{\text{tU}} \text{ or } \frac{\text{GWd}}{\text{tU}}\right)$$

Modern PWRs achieve discharge burnups of **$45$ to $55\ \text{GWd/tU}$**, whereas natural-uranium CANDU reactors reach roughly **$7$ to $8\ \text{GWd/tU}$**. After discharge, spent fuel enters the **back end** of the cycle: either a **once-through cycle** (wet cooling pools for $5+$ years, dry cask storage, and eventual deep geological disposal) or a **closed cycle** (chemical reprocessing via PUREX to recover unused uranium and bred $^{239}\text{Pu}$ for **MOX** fuel to reduce high-level waste volume and radiotoxicity lifetime). Radioactive wastes are classified into **Low-Level Waste (LLW)** (gloves, filters, tools), **Intermediate-Level Waste (ILW)** (resins, irradiated cladding), and **High-Level Waste (HLW)** (spent fuel or vitrified fission products, accounting for less than $3\%$ of waste volume but over $95\%$ of radioactivity) *(IAEA Waste Classification; Lamarsh & Baratta, Ch. 4)*.

> [!example] Worked Example 3. PWR fuel-pin centerline temperature, DNBR, and enrichment feed balance
> (a) A PWR fuel rod operates at a linear heat generation rate $q' = 38.0\ \text{kW/m}$. The $\text{UO}_2$ pellet has radius $R_f = 4.10\ \text{mm}$ and conductivity $k_f = 2.8\ \text{W/m}\cdot\text{K}$. The helium gap has conductance $h_g = 6{,}000\ \text{W/m}^2\cdot\text{K}$. The Zircaloy-4 cladding has $R_i = 4.18\ \text{mm}$, $R_o = 4.75\ \text{mm}$, and $k_c = 16.0\ \text{W/m}\cdot\text{K}$. Pressurized coolant at $T_\infty = 310{}^\circ\text{C}$ has $h_\infty = 32{,}000\ \text{W/m}^2\cdot\text{K}$ and a local Critical Heat Flux $q''_{\text{CHF}} = 2.40\ \text{MW/m}^2$. Find the cladding surface temperature, fuel centerline temperature, cladding heat flux, and DNBR.
> (b) A PWR reload batch requires $25.0\ \text{metric tons}$ of $4.5\%$ enriched uranium ($x_p = 0.045$). If the enrichment plant operates on natural uranium feed ($x_f = 0.00711$) with a tails assay $x_t = 0.0025$, compute the required natural uranium feed and depleted uranium tails produced. *(Board-format example based on Todreas & Kazimi, Ch. 8; Lamarsh & Baratta, Ch. 4)*
>
> **Basis.** Steady-state 1D radial conduction with uniform volumetric heat generation in the pellet; constant material properties.
>
> **(a) Radial temperature drops across the fuel pin**
>
> $$\Delta T_{\text{conv}} = \frac{q'}{2\pi R_o h_\infty} = \frac{38{,}000\ \text{W/m}}{2\pi(0.00475\ \text{m})(32{,}000\ \text{W/m}^2\cdot\text{K})} = 39.8{}^\circ\text{C}$$
>
> $$\Delta T_{\text{clad}} = \frac{q'\ln(R_o/R_i)}{2\pi k_c} = \frac{(38{,}000\ \text{W/m})\ln(4.75/4.18)}{2\pi(16.0\ \text{W/m}\cdot\text{K})} = 48.3{}^\circ\text{C}$$
>
> $$\Delta T_{\text{gap}} = \frac{q'}{2\pi R_f h_g} = \frac{38{,}000\ \text{W/m}}{2\pi(0.00410\ \text{m})(6{,}000\ \text{W/m}^2\cdot\text{K})} = 245.8{}^\circ\text{C}$$
>
> $$\Delta T_{\text{fuel}} = \frac{q'}{4\pi k_f} = \frac{38{,}000\ \text{W/m}}{4\pi(2.8\ \text{W/m}\cdot\text{K})} = 1{,}080.0{}^\circ\text{C}$$
>
> **Temperatures from coolant to centerline**
>
> $$T_{co} = 310.0 + 39.8 = 349.8{}^\circ\text{C}, \qquad T_{ci} = 349.8 + 48.3 = 398.1{}^\circ\text{C}$$
>
> $$T_{fo} = 398.1 + 245.8 = 644.0{}^\circ\text{C}, \qquad T_{\text{CL}} = 644.0 + 1{,}080.0 = 1{,}723.9{}^\circ\text{C}$$
>
> **Cladding surface heat flux and DNBR**
>
> $$q'' = \frac{q'}{2\pi R_o} = \frac{38{,}000\ \text{W/m}}{2\pi(0.00475\ \text{m})} = 1.273 \times 10^6\ \text{W/m}^2 = 1.273\ \text{MW/m}^2$$
>
> $$\text{DNBR} = \frac{q''_{\text{CHF}}}{q''} = \frac{2.40\ \text{MW/m}^2}{1.273\ \text{MW/m}^2} = 1.88 \quad (> 1.30\ \text{safe margin})$$
>
> **(b) Enrichment feed and tails mass balance**
>
> $$\frac{F}{P} = \frac{x_p - x_t}{x_f - x_t} = \frac{0.045 - 0.0025}{0.00711 - 0.0025} = \frac{0.0425}{0.00461} = 9.219$$
>
> $$F = (9.219)(25.0\ \text{tU}) = 230.5\ \text{t natural U}$$
>
> $$T = F - P = 230.5 - 25.0 = 205.5\ \text{t depleted U tails}$$
>
> > [!success] Answer
> > (a) $T_{co} = 349.8{}^\circ\text{C}$, $T_{\text{CL}} = 1{,}724{}^\circ\text{C}$ (well below $\text{UO}_2$ melting), $q'' = 1.273\ \text{MW/m}^2$, $\text{DNBR} = 1.88$; (b) $230.5\ \text{t}$ natural uranium feed and $205.5\ \text{t}$ depleted uranium tails.

## 4. Reactor generations and advanced designs

Conventional PWRs, BWRs, gas-cooled reactors, and fast breeders introduced in [[Non-conventional and Nuclear Power Plants]] represent **Generation II** commercial power plants built mainly between the 1970s and 1990s. Because water boils at $345{}^\circ\text{C}$ even under $15.5\ \text{MPa}$ of pressure, conventional water-cooled reactors supply saturated steam around $280{}^\circ\text{C}$ to $295{}^\circ\text{C}$, capping their Rankine-cycle efficiency near $32\%$ to $34\%$ (compared with $42\%$ to $45\%$ in supercritical coal plants). Advanced reactor engineering targets three distinct goals: eliminating large-pipe accident pathways through passive safety, shrinking unit sizes for factory modularity, and moving beyond liquid-water coolants to unlock higher outlet temperatures and closed fuel cycles *(IAEA ARIS; Glasstone & Sesonske, Ch. 13)*.

> [!tip] Quick fact
> **Generation III+** reactors add passive 72-hour decay-heat removal and 60-year design lives to evolutionary water-cooled cores. **Small Modular Reactors (SMRs)** are defined by the IAEA as units up to **$300\ \text{MW}_e$** designed for factory fabrication and modular assembly *(IAEA ARIS)*.

### 4.1 Evolution from Generation I to Generation III+ and CANDU/PHWR

Nuclear power plant designs are grouped into four historical and technological generations:

- **Generation I (1950s–1960s):** Early prototypes and proof-of-concept units (Shippingport PWR, Calder Hall Magnox, Dresden-1 BWR). Almost all are retired.
- **Generation II (1970s–1990s):** The bulk of the world's operating fleet, including loop-type PWRs, BWRs, and **CANDU (Pressurized Heavy Water Reactors, PHWRs)**. Unlike PWRs that enclose the core in a single massive pressure vessel, a CANDU uses hundreds of horizontal pressure tubes inside a low-pressure calandria tank filled with heavy water ($\text{D}_2\text{O}$). Heavy water's low neutron absorption lets CANDU burn natural uranium and refuel **online** without shutting down *(El-Wakil, Ch. 11; Capote & Mandawe, p. 574)*.
- **Generation III and III+ (2000s–present):** Evolutionary water-cooled plants (such as the Westinghouse **AP1000**, Framatome **EPR**, KEPCO **APR1400**, and **ABWR**) featuring standardized licensing, 60-year design lives, lower core-damage frequencies, severe-accident mitigation (in-vessel retention or external core catchers), and passive safety systems driven by gravity, natural convection, and compressed gas rather than AC-powered pumps *(IAEA ARIS)*.

### 4.2 Small Modular Reactors (SMRs)

In a conventional loop-type PWR, giant $0.8\ \text{m}$ diameter pipes carry hot $15.5\ \text{MPa}$ primary water from the reactor pressure vessel to external steam generators. A guillotine break in one of those pipes causes a **Large-Break Loss-of-Coolant Accident (LB-LOCA)** that requires large emergency injection pumps.

An **integral pressurized water reactor (iPWR) SMR** (such as NuScale, BWRX-300 in the boiling-water family, or SMART) eliminates external primary loops by placing the core, helical-coil steam generators, and pressurizer **inside a single taller reactor pressure vessel**. Primary water circulates upward through the core by natural buoyancy (or compact internal pumps) and downward across the steam-generator coils. Because no large primary pipes exit the vessel, a large-break LOCA is physically eliminated. The entire steel vessel sits inside a compact steel containment submerged in an underground water pool that absorbs decay heat indefinitely without AC power or operator action *(IAEA ARIS)*.

For island or fragmented grids such as Luzon, Visayas, and Mindanao, SMRs ($50$ to $300\ \text{MW}_e$ per module) avoid the single-unit contingency limit of conventional $1{,}000+\ \text{MW}_e$ plants, where tripping one large generator would drop too high a fraction of regional grid capacity.

![[re-nuc-04-gen4-smr-comparison.webp|560]]
*Integral pressurized-water SMR cutaway showing internal helical steam generators and passive pool cooling (left), and core outlet temperature versus net plant thermal efficiency across reactor generations relative to the Carnot ceiling (right). Data basis: IAEA ARIS; Todreas & Kazimi, Ch. 2.*

### 4.3 Generation IV reactor systems

The **Generation IV International Forum (GIF)** selected six next-generation reactor families designed for higher thermal efficiency, passive safety, industrial process heat, and actinide burning or fuel breeding *(IAEA ARIS; GIF Technology Roadmap)*:

| Gen IV System | Coolant | Moderator / Spectrum | Core outlet temp (${}^\circ\text{C}$) | Net $\eta_{\text{th}}$ (%) | Key engineering features |
|---|---|---|---|---|---|
| **VHTR / HTGR** (Very-High-Temperature Reactor) | Helium gas ($5\text{--}7\ \text{MPa}$) | Graphite / Thermal | $750\text{--}950$ | $45\text{--}50$ | Uses **TRISO** coated-particle fuel (retains fission products up to $1{,}600{}^\circ\text{C}$); drives direct Brayton cycle or supplies industrial heat and hydrogen production |
| **SFR** (Sodium-Cooled Fast Reactor) | Liquid sodium ($\sim 0.1\ \text{MPa}$) | None / Fast | $510\text{--}550$ | $40\text{--}42$ | High thermal conductivity, low-pressure vessel, breeds $^{239}\text{Pu}$ and burns long-lived actinides; requires an **intermediate sodium loop** to isolate radioactive primary Na from steam-generator water |
| **LFR** (Lead-Cooled Fast Reactor) | Liquid Pb or Pb-Bi ($\sim 0.1\ \text{MPa}$) | None / Fast | $480\text{--}560$ | $40\text{--}43$ | Lead does not react violently with air or water and boils at $1{,}749{}^\circ\text{C}$; corrosion of steel cladding at high temperatures is the main materials challenge |
| **MSR** (Molten Salt Reactor) | Fluoride or chloride salt ($\sim 0.1\ \text{MPa}$) | Graphite (thermal) or None (fast) | $650\text{--}750$ | $44\text{--}46$ | Fuel dissolved directly in liquid salt (or solid TRISO in salt coolant); atmospheric pressure; **freeze plug** melts passively on overheating, draining salt to a subcritical tank |
| **SCWR** (Supercritical-Water-Cooled Reactor) | Supercritical $\text{H}_2\text{O}$ ($25\ \text{MPa}$) | Water / Thermal or Fast | $500\text{--}550$ | $43\text{--}45$ | Operates above water's critical point ($22.06\ \text{MPa}$, $374{}^\circ\text{C}$): single-phase fluid eliminates boiling crisis (DNB) and steam separators |
| **GFR** (Gas-Cooled Fast Reactor) | Helium gas ($7\text{--}9\ \text{MPa}$) | None / Fast | $850$ | $45\text{--}48$ | Combines fast-spectrum closed fuel cycle with high-temperature Brayton power conversion; low thermal inertia makes decay-heat removal during depressurization challenging |

> [!tip] Quick fact
> In a **Sodium-Cooled Fast Reactor (SFR)**, an intermediate non-radioactive sodium loop sits between the primary core sodium and the steam generator so that a steam-generator tube leak (sodium-water reaction) cannot release radioactive primary sodium *(El-Wakil, Ch. 11; Capote & Mandawe, p. 574)*.

> [!example] Worked Example 4. Thermodynamic comparison of an integral SMR and a Gen IV VHTR
> Compare two $300\ \text{MW}_e$ advanced nuclear modules operating at a $90\%$ annual capacity factor: (1) an integral water-cooled SMR with net thermal efficiency $\eta_{\text{th}} = 32\%$, and (2) a helium-cooled VHTR driving a high-temperature Brayton/combined power block with $\eta_{\text{th}} = 46\%$. For both units, compute (a) the required core thermal rating $P_{\text{th}}$, (b) the waste heat rejected to the cooling sink and the required once-through cooling-water flow rate for a $10{}^\circ\text{C}$ temperature rise ($c_p = 4.187\ \text{kJ/kg}\cdot\text{K}$), and (c) the annual $^{235}\text{U}$ consumption (using $1.230\ \text{g/MWd}_{\text{th}}$) and fuel saved by the higher-temperature VHTR. *(Board-format example based on Todreas & Kazimi, Ch. 2; IAEA ARIS)*
>
> **Basis.** Steady-state energy balance; $P_{\text{th}} = P_e / \eta_{\text{th}}$; $Q_{\text{rej}} = P_{\text{th}} - P_e$; $365\ \text{days/yr}$.
>
> **(a) Core thermal rating**
>
> $$P_{\text{th,SMR}} = \frac{300\ \text{MW}_e}{0.32} = 937.5\ \text{MW}_{\text{th}}$$
>
> $$P_{\text{th,VHTR}} = \frac{300\ \text{MW}_e}{0.46} = 652.2\ \text{MW}_{\text{th}}$$
>
> **(b) Waste heat rejection and cooling-water flow**
>
> $$Q_{\text{rej,SMR}} = 937.5 - 300 = 637.5\ \text{MW}_{\text{th}}, \qquad Q_{\text{rej,VHTR}} = 652.2 - 300 = 352.2\ \text{MW}_{\text{th}}$$
>
> $$\text{Heat rejection reduction} = \frac{637.5 - 352.2}{637.5} \times 100\% = 44.8\%$$
>
> $$\dot{m}_{\text{cw,SMR}} = \frac{637{,}500\ \text{kW}}{(4.187\ \text{kJ/kg}\cdot\text{K})(10\ \text{K})} = 15{,}226\ \text{kg/s} \approx 15.23\ \text{m}^3/\text{s}$$
>
> $$\dot{m}_{\text{cw,VHTR}} = \frac{352{,}170\ \text{kW}}{(4.187\ \text{kJ/kg}\cdot\text{K})(10\ \text{K})} = 8{,}411\ \text{kg/s} \approx 8.41\ \text{m}^3/\text{s}$$
>
> **(c) Annual $^{235}\text{U}$ consumption at $90\%$ capacity factor**
>
> $$m_{235,\text{SMR}} = (937.5\ \text{MW}_{\text{th}})(365 \times 0.90\ \text{days})(0.001230\ \text{kg/MWd}) = 378.9\ \text{kg/yr}$$
>
> $$m_{235,\text{VHTR}} = (652.2\ \text{MW}_{\text{th}})(365 \times 0.90\ \text{days})(0.001230\ \text{kg/MWd}) = 263.6\ \text{kg/yr}$$
>
> $$\Delta m_{235,\text{saved}} = 378.9 - 263.6 = 115.3\ \text{kg/yr} \quad (30.4\%\ \text{less fissile fuel})$$
>
> > [!success] Answer
> > (a) $937.5\ \text{MW}_{\text{th}}$ (SMR) vs. $652.2\ \text{MW}_{\text{th}}$ (VHTR); (b) $637.5\ \text{MW}_{\text{th}}$ ($15.23\ \text{m}^3/\text{s}$) vs. $352.2\ \text{MW}_{\text{th}}$ ($8.41\ \text{m}^3/\text{s}$), a $44.8\%$ drop in cooling load; (c) $378.9\ \text{kg/yr}$ vs. $263.6\ \text{kg/yr}$ ($115.3\ \text{kg/yr}$ saved).

## 5. Reactor safety and nuclear fusion

When a reactor protection system triggers an emergency shutdown (**SCRAM**), control rods drop into the core in under two seconds and stop the fission chain reaction. Unlike a coal or gas boiler, however, a nuclear core cannot be turned completely cold immediately. The billions of radioactive fission fragments trapped inside the $\text{UO}_2$ pellets continue undergoing beta and gamma decay and release **decay heat** for days and months afterward. Removing this decay heat without interruption is the central engineering challenge of nuclear safety *(Lamarsh & Baratta, Ch. 11; Todreas & Kazimi, Ch. 2)*.

> [!tip] Quick fact
> Immediately after SCRAM, decay heat is about **$6\%$ to $7\%$** of full thermal power and falls to roughly **$1.1\%$** after $1\ \text{hour}$ and **$0.5\%$** after $24\ \text{hours}$. For a $3{,}000\ \text{MW}_{\text{th}}$ reactor, $1\%$ is still **$30\ \text{MW}$** of heat that will boil the core dry if cooling fails *(Todreas & Kazimi, Ch. 2)*.

### 5.1 Way-Wigner decay heat correlation and Defense-in-Depth

For a reactor that has operated steadily at thermal power $P_0$ for duration $t_0$ (in seconds) before shutdown at $t = 0$, the empirical **Way-Wigner formula** estimates the decay thermal power $P_d(t)$ at time $t$ (in seconds, valid roughly for $10\ \text{s} < t < 10^7\ \text{s}$) *(Lamarsh & Baratta, Ch. 3; Todreas & Kazimi, Ch. 2)*:

$$\frac{P_d(t)}{P_0} = 0.066\left[t^{-0.2} - (t + t_0)^{-0.2}\right]$$

For long operating periods ($t_0 \gg t$), the second term becomes small and decay heat drops slowly as $t^{-0.2}$.[^way-wigner-coeff]

To ensure radioactive fission products stay confined even under extreme equipment failures or external hazards, nuclear engineering applies the IAEA **Defense-in-Depth** philosophy: five independent safety levels (prevention of abnormal operation, control of deviations, engineered safety systems, severe-accident management, and off-site emergency response) backed by **three physical containment barriers**:
1. **Ceramic $\text{UO}_2$ pellet and Zircaloy cladding:** Retains solid and gaseous fission products inside the fuel rod.
2. **Reactor pressure vessel and primary coolant boundary:** Heavy steel pressure shell ($150$ to $250\ \text{mm}$ thick in PWRs).
3. **Reinforced concrete containment building:** Steel-lined, airtight structure engineered to withstand internal steam overpressure and external impact.

### 5.2 Engineering lessons from major nuclear accidents

Every major commercial reactor accident resulted from a specific physical failure mode that subsequently reshaped reactor standards *(Lamarsh & Baratta, Ch. 11; IAEA Safety Reports)*:

| Event (Year) | Reactor type | Physical root cause | Key engineering outcome |
|---|---|---|---|
| **Three Mile Island Unit 2** (1979) | Gen II PWR | Pilot-operated relief valve (PORV) stuck open, draining primary water; ambiguous instrumentation led operators to throttle off Emergency Core Cooling (ECCS), causing partial core melt | Containment held (negligible off-site dose); prompted overhaul of control-room human factors, direct valve-position indicators, and symptom-based emergency procedures |
| **Chernobyl Unit 4** (1986) | RBMK-1000 (graphite-moderated, water-cooled) | Low-power safety test in an unstable core with a **positive void coefficient**; inserting graphite-tipped control rods caused a local prompt-critical power surge, steam explosion, and graphite fire with **no pressure containment** | Reinforced the mandatory negative void/power coefficient requirement and full pressure containment across all Western and IAEA-compliant designs |
| **Fukushima Daiichi** (2011) | Gen II BWR (Mark I) | $14\ \text{m}$ tsunami flooded low-lying backup diesel generators and switchgear, causing an extended **Station Blackout (SBO)**; loss of decay-heat removal uncovered the cores, triggering exothermic Zircaloy-steam oxidation ($\text{Zr} + 2\text{H}_2\text{O} \to \text{ZrO}_2 + 2\text{H}_2$) and hydrogen explosions | Accelerated adoption of **passive 72-hour cooling** (Gen III+ / SMRs), elevated flood-proof backup power, portable FLEX pumps, and passive autocatalytic hydrogen recombiners (PARs) |

### 5.3 Nuclear fusion and tritium breeding

Whereas fission splits heavy nuclei ($A > 230$), **nuclear fusion** joins light nuclei ($A < 10$) to move upward along the binding-energy curve. The most accessible terrestrial reaction is **Deuterium-Tritium (D-T) fusion**, because it achieves the highest cross-section at the lowest plasma temperature ($10$ to $15\ \text{keV}$, or roughly $100$ to $150\ \text{million K}$) *(Lamarsh & Baratta, Ch. 3; Glasstone & Sesonske, Ch. 14)*:

$${}^2_1\text{H}\ (\text{D}) + {}^3_1\text{H}\ (\text{T}) \longrightarrow {}^4_2\text{He}\ (3.5\ \text{MeV}) + {}^1_0\text{n}\ (14.1\ \text{MeV}), \qquad Q = 17.6\ \text{MeV}$$

Because the positively charged alpha particle ($^4\text{He}$, $20\%$ of reaction energy) remains trapped by the magnetic field, it reheats the plasma. The uncharged $14.1\ \text{MeV}$ neutron ($80\%$ of reaction energy) escapes the magnetic field and deposits its heat into a surrounding **lithium breeding blanket**, which both transfers heat to a conventional steam or Brayton turbine and breeds fresh tritium ($t_{1/2} = 12.3\ \text{yr}$, which does not occur naturally in commercial quantities) via ${}^6_3\text{Li} + {}^1_0\text{n} \to {}^4_2\text{He} + {}^3_1\text{H} + 4.8\ \text{MeV}$.

> [!info] Lawson triple product and plasma gain ($Q$)
> For a D-T fusion plasma to reach **ignition** (self-heating by alpha particles without external heating power), the product of plasma ion density $n$, ion temperature $T$, and energy confinement time $\tau_E$ must satisfy the **Lawson triple product**. Commercial power plants also track the **plasma energy gain factor** $Q_{\text{plasma}} = P_{\text{fus}} / P_{\text{aux}}$ (scientific breakeven is $Q = 1$; ITER targets $Q \ge 10$; net electricity requires $Q \gtrsim 25\text{--}30$ after accounting for thermal efficiency and magnet/heating recirculating power).
>
> Formula: $n\,T\,\tau_E \ge 3 \times 10^{21}\ \text{keV}\cdot\text{s/m}^3$ (for D-T ignition near $T \approx 14\ \text{keV}$)
>
> Units: $n$ in $\text{m}^{-3}$, $T$ in $\text{keV}$, $\tau_E$ in $\text{s}$
>
> *(Lamarsh & Baratta, Ch. 3; IAEA Fusion Overview)*

Two confinement architectures dominate fusion engineering: **magnetic confinement** (toroidal **tokamaks** such as ITER and JET, and twisted-coil **stellarators** such as Wendelstein 7-X, holding low-density plasma for seconds to steady state) and **inertial confinement** (high-power lasers such as the National Ignition Facility compressing millimeter fuel capsules to extreme density for nanoseconds). Fusion reactors cannot undergo a runaway chain reaction or meltdown because any wall contact quenches the plasma immediately, and they produce no long-lived actinide waste, though $14.1\ \text{MeV}$ neutrons activate the structural first wall over time.

![[re-nuc-05-decay-heat-fusion.webp|560]]
*Computed Way-Wigner decay thermal power versus time after shutdown for a $3{,}000\ \text{MW}_{\text{th}}$ reactor after one year of full-power operation (left), and D-T tokamak fusion power plant schematic showing superconducting toroidal magnets, lithium tritium-breeding blanket, and steam cycle (right). Data basis: Lamarsh & Baratta, Ch. 3; Todreas & Kazimi, Ch. 2.*

> [!example] Worked Example 5. Way-Wigner decay heat, emergency boil-off flow, and D-T fusion fuel rate
> (a) A $3{,}000\ \text{MW}_{\text{th}}$ PWR scrams after $1\ \text{year}$ ($t_0 = 3.1536 \times 10^7\ \text{s}$) of continuous full-power operation. Using the Way-Wigner correlation, calculate the decay thermal power at $t = 1\ \text{min}$, $t = 1\ \text{h}$, and $t = 24\ \text{h}$. At $t = 1\ \text{h}$, calculate the minimum emergency makeup water flow rate (in $\text{kg/s}$ and $\text{t/h}$) required to remove decay heat by atmospheric boiling ($h_{fg} = 2{,}257\ \text{kJ/kg}$).
> (b) A D-T fusion blanket produces $1{,}000\ \text{MW}_{\text{th}}$ purely from D-T reactions ($Q = 17.6\ \text{MeV}$ per reaction). Determine the required reaction rate and daily mass consumption of deuterium ($M_D = 2.0141\ \text{g/mol}$) and tritium ($M_T = 3.0160\ \text{g/mol}$). *(Board-format example based on Lamarsh & Baratta, Ch. 3; Todreas & Kazimi, Ch. 2)*
>
> **Basis.** Way-Wigner correlation with $t$ and $t_0$ in seconds; saturated atmospheric boil-off; $1\ \text{MeV} = 1.6022 \times 10^{-13}\ \text{J}$.
>
> **(a) Way-Wigner decay heat**
>
> At $t = 60\ \text{s}$ ($1\ \text{min}$):
>
> $$\frac{P_d(60)}{P_0} = 0.066\left[(60)^{-0.2} - (60 + 3.1536 \times 10^7)^{-0.2}\right] = 0.066(0.4409 - 0.0316) = 0.02701 = 2.70\%$$
>
> $$P_d(1\ \text{min}) = (0.02701)(3{,}000\ \text{MW}_{\text{th}}) = 81.0\ \text{MW}_{\text{th}}$$
>
> At $t = 3{,}600\ \text{s}$ ($1\ \text{h}$):
>
> $$\frac{P_d(3{,}600)}{P_0} = 0.066\left[(3{,}600)^{-0.2} - (3{,}600 + 3.1536 \times 10^7)^{-0.2}\right] = 0.066(0.1944 - 0.0316) = 0.01074 = 1.07\%$$
>
> $$P_d(1\ \text{h}) = (0.01074)(3{,}000\ \text{MW}_{\text{th}}) = 32.23\ \text{MW}_{\text{th}}$$
>
> At $t = 86{,}400\ \text{s}$ ($24\ \text{h}$):
>
> $$\frac{P_d(86{,}400)}{P_0} = 0.066\left[(86{,}400)^{-0.2} - (86{,}400 + 3.1536 \times 10^7)^{-0.2}\right] = 0.066(0.1029 - 0.0316) = 0.00471 = 0.47\%$$
>
> $$P_d(24\ \text{h}) = (0.00471)(3{,}000\ \text{MW}_{\text{th}}) = 14.13\ \text{MW}_{\text{th}}$$
>
> **Emergency boil-off water rate at $t = 1\ \text{h}$**
>
> $$\dot{m}_{\text{boil}} = \frac{P_d(1\ \text{h})}{h_{fg}} = \frac{32{,}230\ \text{kW}}{2{,}257\ \text{kJ/kg}} = 14.28\ \text{kg/s} = 51.4\ \text{t/h}$$
>
> **(b) D-T fusion reaction rate and daily fuel mass**
>
> $$Q_{\text{DT}} = (17.6\ \text{MeV})(1.6022 \times 10^{-13}\ \text{J/MeV}) = 2.820 \times 10^{-12}\ \text{J/reaction}$$
>
> $$R_{\text{fus}} = \frac{1.0 \times 10^9\ \text{J/s}}{2.820 \times 10^{-12}\ \text{J/reaction}} = 3.546 \times 10^{20}\ \text{reactions/s}$$
>
> $$\dot{m}_D = \frac{(3.546 \times 10^{20}\ \text{s}^{-1})(86{,}400\ \text{s/day})}{6.0221 \times 10^{23}\ \text{mol}^{-1}}(2.0141\ \text{g/mol}) = 102.5\ \text{g/day}$$
>
> $$\dot{m}_T = \frac{(3.546 \times 10^{20}\ \text{s}^{-1})(86{,}400\ \text{s/day})}{6.0221 \times 10^{23}\ \text{mol}^{-1}}(3.0160\ \text{g/mol}) = 153.5\ \text{g/day}$$
>
> $$\dot{m}_{\text{D+T}} = 102.5 + 153.5 = 256.0\ \text{g/day}$$
>
> > [!success] Answer
> > (a) $P_d = 81.0\ \text{MW}_{\text{th}}$ ($1\ \text{min}$), $32.2\ \text{MW}_{\text{th}}$ ($1\ \text{h}$), $14.1\ \text{MW}_{\text{th}}$ ($24\ \text{h}$); boil-off flow at $1\ \text{h}$ is $14.3\ \text{kg/s}$ ($51.4\ \text{t/h}$); (b) $R_{\text{fus}} = 3.55 \times 10^{20}\ \text{s}^{-1}$ with fuel rates of $102.5\ \text{g/day}$ D and $153.5\ \text{g/day}$ T ($256\ \text{g/day}$ total).

## 6. Nuclear power economics and the Philippine nuclear context

A nuclear power plant reverses the cost profile of a natural-gas turbine. A combined-cycle gas plant is relatively inexpensive to build but expensive to fuel, so fuel accounts for over $65\%$ of its electricity cost. A nuclear station requires heavy reinforced concrete, nuclear-grade metallurgy, multi-year safety licensing, and $6$ to $10$ years of construction before earning a single peso of revenue. Once running, however, its fuel cost is only about $\$6$ to $\$9/\text{MWh}_e$, making capital charges and financing rate the dominant drivers of nuclear economics *(IAEA Nuclear Power Economics; Masters, Ch. 3)*.

> [!tip] Quick fact
> Capital cost plus **Interest During Construction (IDC)** typically represents **$65\%$ to $75\%$** of nuclear LCOE, whereas uranium fuel is under **$10\%$**. Nuclear stations must operate as high-capacity-factor **baseload** plants ($85\%$ to $93\%$) to spread fixed capital charges over maximum MWh output *(IAEA; Power Plant Economics)*.

### 6.1 Nuclear LCOE structure and baseload sensitivity

Extending the capital-recovery framework from [[Power Plant Economics]], the **Levelized Cost of Electricity (LCOE)** of a nuclear plant (in $\text{USD/MWh}$) is:

$$\text{LCOE} = \frac{(\text{CRF}\cdot C_{\text{cap}} + C_{\text{O\&M,fix}})\times 1{,}000}{8{,}760\cdot \text{CF}} + C_{\text{O\&M,var}} + C_{\text{fuel}} + C_{\text{decom}}$$

where $C_{\text{cap}}$ is the total capitalized cost per $\text{kW}_e$ (overnight construction cost multiplied by the IDC factor), $C_{\text{O\&M,fix}}$ is annual fixed O&M ($\text{USD/kW}\cdot\text{yr}$), $\text{CF}$ is the plant capacity factor, $C_{\text{O\&M,var}}$, $C_{\text{fuel}}$, and $C_{\text{decom}}$ are variable, fuel, and decommissioning-fund charges ($\text{USD/MWh}$), and the **Capital Recovery Factor (CRF)** for real discount rate $i$ over amortization life $n$ years is:

$$\text{CRF} = \frac{i(1 + i)^n}{(1 + i)^n - 1}$$

Because the first term is inversely proportional to $\text{CF}$, forcing a nuclear unit to curtail output from $90\%$ to $50\%$ nearly doubles its fixed-cost share per megawatt-hour. Likewise, raising the weighted-average cost of capital (WACC) from $5\%$ to $10\%$ raises both $\text{CRF}$ and compounding IDC during construction, adding over $\$35/\text{MWh}$ to LCOE even when reactor hardware costs stay identical.

![[re-nuc-06-nuclear-lcoe-sensitivity.webp|560]]
*Nuclear LCOE component breakdown at $\text{CF} = 90\%$ across $5\%$, $7\%$, and $10\%$ discount rates (left), and LCOE sensitivity curves versus capacity factor demonstrating the steep economic penalty of part-load operation (right). Data basis: Worked Example 6 parameters; IAEA nuclear economics methodology.*

### 6.2 Philippine nuclear policy and IAEA milestones

Nuclear power has a long and distinctive history in Philippine energy planning *(DOE Philippines PEP 2023-2050; EO 164)*:

- **Bataan Nuclear Power Plant (BNPP):** A $621\ \text{MW}_e$ Westinghouse two-loop PWR built in Morong, Bataan between 1976 and 1984. Following the 1986 political transition and the Chernobyl accident, the Philippine government mothballed BNPP before fuel was ever loaded, citing seismic proximity to Mount Natib, construction-cost disputes, and safety concerns. It has been maintained in preservation status since then.
- **Executive Order No. 164 (February 2022):** Formally adopted a national position integrating nuclear power into the Philippine energy mix to improve energy security, reduce dependence on imported coal and LNG, and cut power-sector carbon emissions. It reconstituted the **Nuclear Energy Program Inter-Agency Committee (NEP-IAC)**, led by the Department of Energy (DOE) with the DOST **Philippine Nuclear Research Institute (PNRI)** and partner agencies.
- **IAEA Milestones Approach (*IAEA NG-G-3.1*):** Guides newcomer countries through **19 infrastructure issues** across three sequential phases: **Phase 1** (considerations before a policy decision), **Phase 2** (preparatory work for contracting and construction after the decision), and **Phase 3** (activities to implement the first nuclear power plant). A core Phase 2 requirement is establishing an **independent nuclear regulatory body** separate from energy promotion (addressed by the proposed **Philippine Atomic Energy Regulatory Authority, PhilATOM**, legislation).
- **Philippine Energy Plan (PEP 2023–2050):** Targets introducing at least **$1{,}200\ \text{MW}$** of commercial nuclear capacity by **2032**, scaling to **$2{,}400\ \text{MW}$** by **2035** and **$4{,}800\ \text{MW}$** by **2050**. Both conventional Gen III+ units (for Luzon) and **Small Modular Reactors (SMRs)** (for Visayas, Mindanao, and off-grid industrial clusters) are under technical and siting evaluation.[^pep-nuclear]

> [!example] Worked Example 6. Nuclear LCOE calculation and baseload capacity-factor penalty
> A proposed $1{,}200\ \text{MW}_e$ Generation III+ nuclear unit has an overnight capital cost of $\$5{,}500/\text{kW}_e$. A 7-year construction schedule adds $22\%$ in Interest During Construction (IDC) and brings total capitalized cost to $C_{\text{cap}} = \$6{,}710/\text{kW}_e$. Take a real discount rate $i = 7\%$, an amortization period $n = 40\ \text{years}$, fixed O&M $C_{\text{O\&M,fix}} = \$120/\text{kW}\cdot\text{yr}$, variable O&M $\$2.50/\text{MWh}$, nuclear fuel $\$7.50/\text{MWh}$, and decommissioning/waste fund $\$1.50/\text{MWh}$. Calculate the LCOE (in $\text{USD/MWh}$) at (a) baseload operation ($\text{CF} = 90\%$) and (b) part-load operation ($\text{CF} = 50\%$). *(Board-format example based on Power Plant Economics and IAEA LCOE methodology)*
>
> **Basis.** Constant real USD; $8{,}760\ \text{h/yr}$; variable charges independent of $\text{CF}$.
>
> **Capital Recovery Factor ($i = 0.07$, $n = 40\ \text{yr}$)**
>
> $$\text{CRF} = \frac{0.07(1.07)^{40}}{(1.07)^{40} - 1} = \frac{0.07(14.9745)}{14.9745 - 1} = 0.07501$$
>
> **(a) Baseload LCOE at $\text{CF} = 90\%$**
>
> $$\text{LCOE}_{\text{cap}} = \frac{(0.07501)(6{,}710\ \text{USD/kW})(1{,}000\ \text{kW/MW})}{(8{,}760\ \text{h/yr})(0.90)} = 63.84\ \text{USD/MWh}$$
>
> $$\text{LCOE}_{\text{fix}} = \frac{(120\ \text{USD/kW}\cdot\text{yr})(1{,}000\ \text{kW/MW})}{(8{,}760\ \text{h/yr})(0.90)} = 15.22\ \text{USD/MWh}$$
>
> $$\text{LCOE}_{\text{var+fuel+decom}} = 2.50 + 7.50 + 1.50 = 11.50\ \text{USD/MWh}$$
>
> $$\text{LCOE}_{90\%} = 63.84 + 15.22 + 11.50 = 90.56\ \text{USD/MWh}$$
>
> **(b) Part-load LCOE at $\text{CF} = 50\%$**
>
> $$\text{LCOE}_{\text{cap}} = \frac{(0.07501)(6{,}710)(1{,}000)}{(8{,}760)(0.50)} = 114.91\ \text{USD/MWh}$$
>
> $$\text{LCOE}_{\text{fix}} = \frac{(120)(1{,}000)}{(8{,}760)(0.50)} = 27.40\ \text{USD/MWh}$$
>
> $$\text{LCOE}_{50\%} = 114.91 + 27.40 + 11.50 = 153.81\ \text{USD/MWh}$$
>
> > [!success] Answer
> > (a) $\$90.56/\text{MWh}$ at $\text{CF} = 90\%$ (capital + fixed O&M is $87.3\%$ of total cost); (b) $\$153.81/\text{MWh}$ at $\text{CF} = 50\%$ (a $69.8\%$ increase in electricity cost).

## 7. Self-checks

> [!question]- 1. Why does $1\ \text{MWd}_{\text{th}}$ of thermal output consume about $1.23\ \text{g}$ of $^{235}\text{U}$ even though only $1.05\ \text{g}$ actually fissions?
> > [!success]- Answer
> > Roughly $14.5\%$ of thermal neutrons absorbed by $^{235}\text{U}$ undergo radiative capture to $^{236}\text{U}$ instead of fission ($\alpha = \sigma_\gamma / \sigma_f \approx 0.169$). Multiplying the fissioned mass ($1.052\ \text{g/MWd}_{\text{th}}$) by $(1 + 0.169)$ gives $1.230\ \text{g/MWd}_{\text{th}}$ total $^{235}\text{U}$ destroyed.

> [!question]- 2. Light water slows fast neutrons in about 18 collisions, whereas heavy water takes 35 collisions. Why can a CANDU heavy-water reactor run on natural uranium ($0.711\%$ $^{235}\text{U}$) while a PWR cannot?
> > [!success]- Answer
> > Hydrogen in light water has a much higher thermal neutron absorption cross-section than deuterium in heavy water, giving light water a moderating ratio of only $71$ versus $5{,}670$ for heavy water. In a light-water core with natural uranium, hydrogen absorbs too many thermal neutrons (lowering $f$) and keeps $k_\infty < 1$.

> [!question]- 3. A reactor runs with $^{239}\text{Pu}$ fuel ($\beta_{\text{eff}} = 0.0021$) instead of $^{235}\text{U}$ ($\beta_{\text{eff}} = 0.0065$). How does a $+150\ \text{pcm}$ reactivity insertion affect the plutonium core compared with the uranium core?
> > [!success]- Answer
> > In $^{235}\text{U}$, $+150\ \text{pcm}$ is only $\$0.23$ ($23\ \text{cents}$), well below prompt criticality. In $^{239}\text{Pu}$, $+150\ \text{pcm}$ is $0.00150/0.0021 = \$0.71$ ($71\ \text{cents}$), much closer to prompt criticality and producing a far shorter reactor period.

> [!question]- 4. Why does cutting a $\text{UO}_2$ fuel pellet's diameter in half while keeping its linear heat generation rate $q'$ constant NOT lower the temperature difference $\Delta T_{\text{fuel}} = T_{\text{CL}} - T_{fo}$?
> > [!success]- Answer
> > For uniform volumetric heat generation in a cylinder, $\Delta T_{\text{fuel}} = q' / (4\pi k_f)$, which is independent of radius $R_f$. Halving the pellet radius at fixed $q'$ quadruples volumetric heat generation $q'''$ while halving the conduction path length so $\Delta T_{\text{fuel}}$ stays unchanged. Designers use thinner pins to lower $q'$ per rod (by using more rods) and increase total surface area.

> [!question]- 5. Why do integral SMRs (iPWRs) eliminate the Large-Break Loss-of-Coolant Accident (LB-LOCA)?
> > [!success]- Answer
> > An integral PWR places the steam generators and pressurizer inside the reactor pressure vessel itself, removing the large external hot-leg and cold-leg primary coolant pipes whose rupture causes an LB-LOCA in loop-type PWRs.

> [!question]- 6. If all control rods fully insert during a SCRAM and stop fission within 2 seconds, why did the Fukushima Daiichi reactors still suffer core melting hours later?
> > [!success]- Answer
> > Stopping fission does not stop **decay heat** from accumulated radioactive fission products inside the fuel pellets. At $1\ \text{hour}$ after shutdown, decay heat is still roughly $1\%$ of rated thermal power (tens of megawatts), which boiled away the reactor water and melted the exposed fuel once tsunami flooding knocked out backup AC power to the cooling pumps.

> [!question]- 7. Why does a D-T fusion power plant need a lithium blanket around the plasma chamber?
> > [!success]- Answer
> > Tritium ($^3\text{H}$) has a short $12.3\ \text{year}$ half-life and does not exist naturally in commercial quantities. The $14.1\ \text{MeV}$ fusion neutrons strike $^6\text{Li}$ in the blanket ($^6\text{Li} + n \to {}^4\text{He} + {}^3\text{H}$), simultaneously converting neutron kinetic energy into usable heat and breeding the tritium fuel needed to sustain the plant.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Fission power and $^{235}\text{U}$ consumption
- **Spot it:** Given electric power $P_e$, efficiency $\eta_{\text{th}}$, and asked for fission rate, daily/annual $^{235}\text{U}$ mass, or thermal neutron flux $\phi$.
- **3-Minute Steps:**
  1. Convert electric power to thermal power first: $P_{\text{th}} = P_e / \eta_{\text{th}}$ (always in watts or $\text{MW}_{\text{th}}$).
  2. Fission rate: $R_{f,\text{tot}} = P_{\text{th}}(\text{W}) \times 3.121 \times 10^{10}\ \text{fissions/s}$.
  3. Quick fuel mass check: $\dot{m}_{\text{fiss}} \approx 1.052\ \text{g/MWd}_{\text{th}} \times P_{\text{th}}(\text{MW})$; multiply by $(1 + \alpha) \approx 1.169$ ($1.230\ \text{g/MWd}_{\text{th}}$) if asked for total $^{235}\text{U}$ consumed.
  4. Flux: $\bar{\phi} = R_{f,\text{tot}} / (\Sigma_f V)$ with $V$ in $\text{cm}^3$ if $\Sigma_f$ is in $\text{cm}^{-1}$.
- **Traps & conventions:** Never plug $P_e$ directly into fission rate or burnup without dividing by $\eta_{\text{th}}$; keep $V$ in $\text{cm}^3$ ($1\ \text{m}^3 = 10^6\ \text{cm}^3$).
- **Sanity check:** A $1{,}000\ \text{MW}_e$ ($3{,}000\ \text{MW}_{\text{th}}$) PWR consumes $\sim 3.7\ \text{kg/day}$ of $^{235}\text{U}$ and runs at $\phi \sim 10^{13}\ \text{n/cm}^2\cdot\text{s}$.

### Pattern 2: Criticality ($k_{\text{eff}}$) and reactor period
- **Spot it:** Given four/six factors ($\eta, \varepsilon, p, f, P_{\text{FNL}}, P_{\text{TNL}}$) or a reactivity step in $\text{pcm}$/dollars and asked for $T$, $t_2$, or $P(t)/P_0$.
- **3-Minute Steps:**
  1. Multiply all six factors to get $k_{\text{eff}}$; compute $\rho = (k_{\text{eff}} - 1)/k_{\text{eff}}$.
  2. Convert units cleanly: $\rho = \rho_{\text{pcm}} \times 10^{-5} = \rho_{\$} \times \beta_{\text{eff}}$.
  3. For $\rho \ll \beta_{\text{eff}}$, compute $T = (\beta_{\text{eff}} - \rho) / (\lambda_{\text{eff}}\,\rho)$, then $t_2 = 0.693\,T$ and $P(t) = P_0 e^{t/T}$.
- **Traps & conventions:** Check whether the fuel is $^{235}\text{U}$ ($\beta = 0.0065$) or $^{239}\text{Pu}$ ($\beta = 0.0021$). Never confuse $1\ \text{pcm} = 10^{-5}$ with $1\ \text{ppm} = 10^{-6}$.
- **Sanity check:** A $+50\ \text{pcm}$ step in $^{235}\text{U}$ gives $T \approx 150\ \text{s}$ (on the scale of minutes).

### Pattern 3: Fuel-pin conduction and enrichment balance
- **Spot it:** Given $q'$ ($\text{kW/m}$), pellet/cladding radii, $k_f, h_g, k_c, h_\infty$, or enrichment assays $x_p, x_f, x_t$.
- **3-Minute Steps:**
  1. Convert $q'$ to $\text{W/m}$ and all radii to meters.
  2. Compute the four $\Delta T$ drops sequentially: $\frac{q'}{2\pi R_o h_\infty}$, $\frac{q'\ln(R_o/R_i)}{2\pi k_c}$, $\frac{q'}{2\pi R_f h_g}$, and $\frac{q'}{4\pi k_f}$; add them to $T_\infty$.
  3. Heat flux $q'' = q' / (2\pi R_o)$; $\text{DNBR} = q''_{\text{CHF}} / q''$.
  4. Enrichment: $F/P = (x_p - x_t) / (x_f - x_t)$; $T = F - P$.
- **Traps & conventions:** Do NOT put $R_f$ inside $\Delta T_{\text{fuel}} = q'/(4\pi k_f)$; use $R_o$ (outer cladding radius) for convective drop and $q''$, and $R_f$ for gap drop.
- **Sanity check:** $\Delta T_{\text{fuel}}$ should dominate ($\sim 800\text{--}1{,}200{}^\circ\text{C}$), $T_{\text{CL}}$ must sit below $2{,}600{}^\circ\text{C}$, and $F/P$ for $4\text{--}5\%$ LEU is roughly $8$ to $10$.

### Pattern 4: Post-SCRAM decay heat and D-T fusion fuel rate
- **Spot it:** Given $P_0$, prior run time $t_0$, shutdown time $t$, or D-T fusion thermal power $P_{\text{fus}}$.
- **3-Minute Steps:**
  1. Convert BOTH $t$ and $t_0$ to **seconds** before entering $P_d/P_0 = 0.066[t^{-0.2} - (t + t_0)^{-0.2}]$.
  2. Boil-off water rate: $\dot{m}_{\text{boil}} = P_d(\text{kW}) / h_{fg}(\text{kJ/kg})$.
  3. Fusion: $R_{\text{fus}} = P_{\text{fus}}(\text{W}) / (17.6 \times 1.6022 \times 10^{-13})$, then convert to $\text{g/day}$ using $M_D = 2.014$ and $M_T = 3.016\ \text{g/mol}$.
- **Traps & conventions:** Plugging hours or days directly into the Way-Wigner formula gives wrong powers of $10$; seconds are mandatory.
- **Sanity check:** $P_d/P_0$ is $\sim 2.7\%$ at $1\ \text{min}$, $\sim 1.1\%$ at $1\ \text{h}$, and $\sim 0.5\%$ at $24\ \text{h}$.

### Pattern 5: Nuclear LCOE and capacity-factor sensitivity
- **Spot it:** Given overnight cost, IDC factor, $i$, $n$, fixed/variable O&M, fuel cost, and $\text{CF}$.
- **3-Minute Steps:**
  1. Total capitalized cost: $C_{\text{cap}} = C_{\text{overnight}} \times (1 + \text{IDC})$.
  2. Compute $\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1}$.
  3. Annualized fixed charges per MWh: $\frac{(\text{CRF}\cdot C_{\text{cap}} + C_{\text{O\&M,fix}})\times 1{,}000}{8{,}760\cdot \text{CF}}$.
  4. Add $C_{\text{O\&M,var}} + C_{\text{fuel}} + C_{\text{decom}}$ (unchanged by $\text{CF}$).
- **Traps & conventions:** Keep $\text{kW}$ vs. $\text{MW}$ consistent (multiply $\$/\text{kW}\cdot\text{yr}$ by $1{,}000$ to get $\$/\text{MW}\cdot\text{yr}$ before dividing by $8{,}760\cdot\text{CF}$).
- **Sanity check:** Modern Gen III+ LCOE at $7\%$ WACC and $90\%$ CF lands around $\$80$ to $\$110/\text{MWh}$, with fuel + variable O&M near $\$10$ to $\$12/\text{MWh}$.

## Appendix A. Formula sheet

| Quantity / Law | Governing Equation | Key Symbols & Units |
|---|---|---|
| **Recoverable fission energy** | $E_f \approx 200\ \text{MeV} = 3.204 \times 10^{-11}\ \text{J}$ | $3.121 \times 10^{10}\ \text{fissions/s}\cdot\text{W}$ |
| **Core thermal power & fission rate** | $P_{\text{th}} = P_e / \eta_{\text{th}} = E_f \Sigma_f \bar{\phi} V$; $R_{f,\text{tot}} = P_{\text{th}}/E_f$ | $P_{\text{th}}$ ($\text{W}$), $\bar{\phi}$ ($\text{n/cm}^2\cdot\text{s}$), $V$ ($\text{cm}^3$) |
| **$^{235}\text{U}$ fissioned & consumed** | $\dot{m}_{\text{fiss}} = \frac{R_{f,\text{tot}}}{N_A}M_{235}$; $\dot{m}_{\text{cons}} = (1+\alpha)\dot{m}_{\text{fiss}}$ | $1.05\ \text{g/MWd}$ fiss., $1.23\ \text{g/MWd}$ cons. ($\alpha = 0.169$) |
| **Cross-sections & mean free path** | $\Sigma = N\sigma = \frac{\rho N_A}{M}\sigma$; $\lambda = 1/\Sigma$; $R = \Sigma\phi$ | $1\ \text{b} = 10^{-24}\ \text{cm}^2$; $\Sigma$ ($\text{cm}^{-1}$) |
| **Moderation decrement & ratio** | $\xi = 1 + \frac{\alpha_c\ln\alpha_c}{1-\alpha_c}$, $\alpha_c = \left(\frac{A-1}{A+1}\right)^2$; $\text{MR} = \frac{\xi\Sigma_s}{\Sigma_a}$ | $\xi$ (dimensionless), $\text{MR}$ (dimensionless) |
| **Four- & six-factor formulas** | $k_\infty = \eta\varepsilon p f$; $k_{\text{eff}} = k_\infty P_{\text{FNL}} P_{\text{TNL}}$ | $k_{\text{eff}} = 1$ (critical) |
| **Reactivity** | $\rho = \frac{k_{\text{eff}}-1}{k_{\text{eff}}}$; $\rho_{\text{pcm}} = 10^5\rho$; $\rho_{\$} = \rho/\beta_{\text{eff}}$ | $\beta_{\text{eff}} \approx 0.0065$ ($^{235}\text{U}$), $0.0021$ ($^{239}\text{Pu}$) |
| **Reactor period & doubling time** | $T \approx \frac{\beta_{\text{eff}}-\rho}{\lambda_{\text{eff}}\rho}$ ($\rho \ll \beta_{\text{eff}}$); $P(t) = P_0 e^{t/T}$; $t_2 = T\ln 2$ | $\lambda_{\text{eff}} \approx 0.08\ \text{s}^{-1}$, $T$ ($\text{s}$) |
| **Linear heat rate & surface flux** | $q' = q''' \pi R_f^2$; $q'' = \frac{q'}{2\pi R_o}$ | $q'$ ($\text{W/m}$), $q''$ ($\text{W/m}^2$) |
| **Fuel-pin centerline temperature** | $T_{\text{CL}} - T_\infty = q'\left[\frac{1}{4\pi k_f} + \frac{1}{2\pi R_f h_g} + \frac{\ln(R_o/R_i)}{2\pi k_c} + \frac{1}{2\pi R_o h_\infty}\right]$ | $T$ (${}^\circ\text{C}$), $k$ ($\text{W/m}\cdot\text{K}$), $h$ ($\text{W/m}^2\cdot\text{K}$) |
| **DNBR safety margin** | $\text{DNBR} = q''_{\text{CHF}} / q''_{\text{actual}} \ge 1.30$ | dimensionless |
| **Enrichment feed & tails balance** | $\frac{F}{P} = \frac{x_p - x_t}{x_f - x_t}$; $\frac{T}{P} = \frac{F}{P} - 1$ | $x_f = 0.00711$ (natural U) |
| **Fuel burnup** | $B = \frac{P_{\text{th}}\Delta t_{\text{EFPD}}}{m_{\text{U,init}}}$ | $\text{MWd/tU}$ or $\text{GWd/tU}$ |
| **Way-Wigner decay heat** | $\frac{P_d(t)}{P_0} = 0.066\left[t^{-0.2} - (t+t_0)^{-0.2}\right]$ | $t, t_0$ in **seconds** |
| **D-T fusion & Lawson criterion** | $\text{D} + \text{T} \to {}^4\text{He}\ (3.5) + n\ (14.1\ \text{MeV})$; $nT\tau_E \ge 3\times 10^{21}$ | $\text{keV}\cdot\text{s/m}^3$; $Q = 17.6\ \text{MeV}$ |
| **Nuclear LCOE & CRF** | $\text{LCOE} = \frac{(\text{CRF}\cdot C_{\text{cap}} + C_{\text{O\&M,fix}})1000}{8760\cdot \text{CF}} + C_{\text{O\&M,var}} + C_{\text{fuel}} + C_{\text{decom}}$ | $\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1}$, $\text{USD/MWh}$ |

## Appendix B. Board traps

1. **Using electrical power ($P_e$) instead of thermal power ($P_{\text{th}}$) in fission or burnup formulas.** A $1{,}000\ \text{MW}_e$ PWR generates $\sim 3{,}000\ \text{MW}_{\text{th}}$ of nuclear heat; forgetting to divide by $\eta_{\text{th}} \approx 0.33$ underestimates fuel consumption and fission rate by a factor of three.
2. **Confusing $^{235}\text{U}$ fissioned ($1.05\ \text{g/MWd}_{\text{th}}$) with $^{235}\text{U}$ consumed ($1.23\ \text{g/MWd}_{\text{th}}$).** Radiative capture to $^{236}\text{U}$ destroys an extra $16.9\%$ of $^{235}\text{U}$ without releasing fission energy.
3. **Confusing $1\ \text{pcm}$ ($10^{-5}$) with $1\ \text{ppm}$ ($10^{-6}$).** Reactivity in pcm is parts per hundred thousand ($1\ \text{pcm} = 10\ \text{ppm}$).
4. **Assuming delayed neutrons are unimportant because $\beta$ is only $0.65\%$.** Without delayed neutrons, reactor period drops from minutes to fractions of a second; $\rho \ge \beta$ is prompt criticality, not $\rho = 1$.
5. **Using the $^{235}\text{U}$ delayed fraction ($\beta = 0.0065$) for a $^{239}\text{Pu}$ core.** Plutonium has $\beta \approx 0.0021$, less than one-third the delayed-neutron margin of $^{235}\text{U}$.
6. **Putting the pellet radius $R_f$ into $\Delta T_{\text{fuel}}$.** Cylindrical volumetric heat generation gives $\Delta T_{\text{fuel}} = q' / (4\pi k_f)$, independent of $R_f$.
7. **Mixing $\text{cm}$ and $\text{m}$ in $P_{\text{th}} = E_f \Sigma_f \phi V$.** Nuclear tables almost always list $\Sigma_f$ in $\text{cm}^{-1}$ and $\phi$ in $\text{n/cm}^2\cdot\text{s}$, so $V$ must be entered in $\text{cm}^3$ ($1\ \text{m}^3 = 10^6\ \text{cm}^3$).
8. **Plugging hours or days into the Way-Wigner decay-heat formula.** The empirical coefficient $0.066$ requires both shutdown time $t$ and operating duration $t_0$ in **seconds**.
9. **Assuming SCRAM eliminates cooling requirements.** Control rods stop fission within seconds, but decay heat remains $6\text{--}7\%$ initially and $\sim 1\%$ at $1\ \text{hour}$ and requires continuous decay-heat removal.
10. **Confusing fertile $^{238}\text{U}$ with fissile $^{235}\text{U}$.** $^{238}\text{U}$ cannot sustain a thermal chain reaction (it has a $\sim 1\ \text{MeV}$ fast fission threshold), but it breeds fissile $^{239}\text{Pu}$ after neutron capture.
11. **Forgetting the intermediate sodium loop in a Sodium-Cooled Fast Reactor (SFR).** Primary sodium becomes radioactive ($^{24}\text{Na}$); a secondary non-radioactive sodium loop isolates it from the steam generator.
12. **Assuming nuclear electricity cost is insensitive to capacity factor because fuel is cheap.** Capital and fixed O&M make up $\sim 85\%$ of nuclear LCOE, so dropping $\text{CF}$ from $90\%$ to $50\%$ raises LCOE by roughly $70\%$.

## Appendix C. Source index

### Textbook and standard mapping

| Source | Chapters / Sections / Pages | Where used in this pack |
|---|---|---|
| Lamarsh & Baratta, *Introduction to Nuclear Engineering* (4th ed.) | Ch. 3 (pp. 60-110), Ch. 4 (fuel cycle), Ch. 5 (moderation), Chs. 6-7 (criticality & kinetics), Ch. 11 (safety) | Sections 1, 2, 3, 5 (fission energy, cross-sections, moderation, six-factor formula, delayed neutrons, xenon poisoning, Way-Wigner, D-T fusion) |
| Todreas & Kazimi, *Nuclear Systems Vol. I* (2nd ed.) | Ch. 2 (decay heat & cycles), Ch. 8 (fuel element heat transfer), Ch. 13 (boiling & CHF/DNBR) | Sections 3, 4, 5 (fuel-pin radial conduction, DNBR thermal margin, Way-Wigner decay heat) |
| El-Wakil, *Powerplant Technology* | Ch. 9 (reactor physics), Ch. 10 (thermal design), Ch. 11 (reactor types & fuel cycle) | Sections 1, 2, 3, 4 (PWR/BWR/CANDU/SFR hardware and thermal-hydraulics) |
| Glasstone & Sesonske, *Nuclear Reactor Engineering* (4th ed.) | Vol. 1 Chs. 2, 5; Vol. 2 Chs. 13, 14 | Sections 1, 2, 4, 5 (reactivity feedback, advanced reactors, fusion overview) |
| *IAEA ARIS* & *IAEA NG-G-3.1* | Advanced reactor database; *Milestones in the Development of a National Infrastructure for Nuclear Power* | Sections 4, 6 (Gen III+, SMR iPWR architecture, Gen IV six systems, 3-phase IAEA Milestones) |
| Capote & Mandawe, *Power Plant Engineering Reviewer* | Ch. 13, pp. 573-575 | Prerequisite bridge to [[Non-conventional and Nuclear Power Plants]] (conventional PWR, BWR, gas-cooled, fast breeder definitions) |
| *Executive Order No. 164 (2022)* & DOE *Philippine Energy Plan (PEP 2023-2050)* | National nuclear energy policy and capacity roadmap | Section 6 (BNPP background, NEP-IAC, PhilATOM regulatory framework, 2032/2035/2050 targets) |

### Figure inventory

| Figure file | Section | Description & data basis |
|---|---|---|
| `re-nuc-01-fission-cross-section-moderation.webp` | Section 1 | $^{235}\text{U}$ vs. $^{238}\text{U}$ fission cross-sections across neutron energy regions and moderator MR / collision comparison |
| `re-nuc-02-neutron-lifecycle-kinetics.webp` | Section 2 | Six-factor neutron life cycle diagram and computed $+50\ \text{pcm}$ power excursion with vs. without delayed neutrons |
| `re-nuc-03-fuel-pin-thermal-profile.webp` | Section 3 | Computed PWR fuel-pin radial temperature profile ($q' = 38\ \text{kW/m}$) and boiling curve with DNBR margin |
| `re-nuc-04-gen4-smr-comparison.webp` | Section 4 | Integral SMR (iPWR) cutaway inside containment pool and outlet temperature vs. net thermal efficiency across reactor generations |
| `re-nuc-05-decay-heat-fusion.webp` | Section 5 | Computed Way-Wigner decay heat curve ($3{,}000\ \text{MW}_{\text{th}}$ PWR) and D-T tokamak fusion power-plant schematic |
| `re-nuc-06-nuclear-lcoe-sensitivity.webp` | Section 6 | Computed nuclear LCOE breakdown ($i = 5\%, 7\%, 10\%$) and capacity-factor sensitivity curves |

[^way-wigner-coeff]: Some textbooks print the Way-Wigner prefactor as $0.0622$ (giving $P_d/P_0$ within $6\%$ of the $0.066$ form used by *Todreas & Kazimi* and *Lamarsh & Baratta*). For licensing calculations, engineers use the ANSI/ANS-5.1 multi-exponential decay-heat standard rather than the single power-law approximation.
[^pep-nuclear]: Under the DOE *Philippine Energy Plan (PEP 2023-2050)* Clean Energy Scenario, nuclear deployment is contingent on completing IAEA Phase 2 milestones, enacting an independent nuclear regulatory statute (PhilATOM), and securing competitive siting and financing.
