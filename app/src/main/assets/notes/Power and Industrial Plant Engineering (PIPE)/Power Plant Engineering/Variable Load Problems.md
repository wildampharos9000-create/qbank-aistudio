---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Plant load, capacity & economics"
subtopic:
  - "Load curves & operation"
  - "Load & capacity factors"
  - "Load factors & curves"
  - "Plant capacity & economics"
  - Power economics
concepts:
  - Variable load and its effects
  - Daily, monthly and yearly load curves; load duration curve
  - Connected load, maximum demand, average load
  - Demand, load, diversity, capacity, use, utilization, operation and plant factors
  - Reserve over peak; cold, hot and spinning reserve; firm, dump and prime power
  - Types of load; typical demand and diversity factors
  - Base load and peak load; method of meeting the load
  - Selection of the number and size of units
  - Interconnected grid system
  - Cost of generation, depreciation and tariffs
sources:
  - "Agulan, Lesson 3.0 Variable Load Problems (33 slides)"
  - "Agulan, Lesson 3.0 Variable Load Problems, Problem Solving handout (7 pages, problems 1-10)"
  - "Superseded Variable Load and Diesel 1-Day Reading Pack, morning (carried over and corrected)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 17 Variable Load Problems (pp. 607-608)"
  - "ALCO, PIPE ALCO Book, Variable Load Problems Nos. 1 to 4 (PDF pp. 51 to 52, printed pp. 95 to 96)"
  - "ALCO, Handouts PPE Day 5, Variable Load (pp. 3, 5)"
  - "PIPE Reviewer, Day 7 Variable Load (pp. 30-35)"
status: unread
board-subject: PIPE
tags:
  - Plant-load-capacity-and-economics
  - Load-curves-and-operation
  - Load-and-capacity-factors
  - Load-factors-and-curves
  - Plant-capacity-and-economics
  - Power-economics
semester: 4th Year - 1st Semester
needs:
  - "[[Introduction to Power Plants]]"
---

# Variable Load Problems

> [!abstract] Overview
> - **Variable load:** why consumer demand never holds steady, what swings do to boilers and turbines, and why part-load operation raises cost.
> - **Load curves:** daily, monthly and yearly load curves, what can be read from them, and the load duration curve.
> - **Terms and factors:** connected load, maximum demand and average load, and the eight factors built from them (demand, load, diversity, capacity, use, utilization, operation and plant factors), with the identities connecting them.
> - **Demand and diversity in a distribution system:** six load classes, typical demand and diversity factors, and how station maximum demand builds up from individual consumers.
> - **Meeting the load:** base load and peak load, reserve and power terms, unit selection and plant planning, and the interconnected grid.
> - **Economics of generation:** fixed and running costs, how load factor drives unit cost per kWh, depreciation and tariffs.
> - **Worked examples and Solving Guide:** all ten problems of the Lesson 3.0 handout, five ALCO board items, two generation-cost and depreciation problems, and a 3-minute board solving guide.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 3.0 Variable Load Problems* (NEUST ME 414, 33 slides; cited as Agulan L3.0) and its *Problem Solving* handout (7 pages, problems 1 to 10; cited as Agulan L3.0 PS). Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 17 *Variable Load Problems*, pp. 607 to 608 (cited as Capote & Mandawe), gives the same eleven factors and load curves on two pages. Alcorcon Engineering Review Center, *PIPE ALCO Book*, Variable Load Problems Nos. 1 to 4, pp. 95 to 96 (cited as ALCO), and *Handouts PPE Day 5*, pp. 3 and 5 (cited as ALCO Day 5), supply the board-format factor problems.

**How to read this pack.** Sections 1 to 3 are the core of the lesson: every numerical problem is a ratio of the quantities defined in Section 3, and the worked examples there should be worked with the geometric picture of the load curve in view. Section 4 extends those quantities from one station to a whole distribution system. Sections 5 to 7 are largely descriptive and are the source of board definition questions. Section 8 covers the power-generation economics that the board groups with plant load, feeding directly into [[Power Plant Economics]].

**Assumed background.** Power and energy units (kW, MW, kWh, MWh, GWh) and the prime-mover plant types, start-up characteristics and efficiency chain of [[Introduction to Power Plants]].

---

## 1. Variable load

Inside a generating station, electrical power cannot be stored in bulk on the station busbar; whatever consumers switch on at any instant must be generated at that same instant. When factories start morning shifts or households turn on evening air conditioning and lighting, the electrical torque resisting the generator shaft rises, the turbine speed begins to droop, and the governor opens the steam or fuel valve to restore 60 Hz frequency. Because boiler firing, furnace heat transfer and thick turbine casings cannot change temperature instantaneously, large load swings force the plant to install regulating equipment and run multiple smaller units near full load instead of one large machine at poor part-load efficiency.

> [!info] Variable load
> The load on a power station varies from time to time because of the uncertain demands of the consumers; this is known as the variable load on the station *(Agulan L3.0, slide 4)*.
>
> Example: a city feeder carries its heaviest load in the early evening, when lighting, cooking and air conditioning coincide, and its lightest in the early morning hours.

A power station is designed to meet the load requirements of its consumers. The demand of one consumer at any time differs from that of another, and each consumer switches equipment on and off according to daily activity; the result is that the load on the station is never constant *(Agulan L3.0, slide 4; Agulan L3.0 PS, p. 1)*.

**Effects of variable load** *(Agulan L3.0, slide 5)*:

1. **Need for additional equipment.** When demand increases, the flow of coal, air and water to the boiler must increase with it; automatic controls, dampers, feedwater regulators and fuel-handling gear must be installed to regulate those flows and follow the load.
2. **Increase in production cost.** A generator and its prime mover operate at maximum efficiency near rated capacity, because fixed no-load losses (bearing friction, windage, iron core loss and auxiliary power) become a larger fraction of output at light load. A single large unit would run at poor efficiency during off-peak hours, so several units of different capacities are installed and started or stopped so that the running units stay near full load. Several smaller units, however, cost more per kW of installed capacity than one large unit and require more powerhouse floor area.

![[9.7-10-daily-load-curve-peak-average.webp|650]]
*A daily load curve, schematic. The highest point is the maximum demand; the area under the curve is the kWh of the day; that area over 24 h is the average load, and over the rectangle of maximum demand times 24 h, the load factor. Drawn for this pack after Agulan L3.0, slides 8 to 9.*

> [!tip] Quick fact
> - Variable load has two direct penalties: **additional regulating equipment** (to vary fuel, air and water flow) and **higher production cost per kWh** (multiple smaller units cost more per kW and take more floor area than one large unit).
> - Alternators and prime movers reach peak efficiency near **full rated load**, not at light load.

---

## 2. Load curves

In a power plant control room, recording wattmeters or SCADA logs plot the station's active power output (kW or MW) against clock time. Because power is the rate of doing work ($P = dE/dt$), multiplying power by time integrates to electrical energy ($E = \int P\,dt$), so the geometric area beneath the plotted trace directly measures the kilowatt-hours generated during that interval. Plotting the trace chronologically tells operators *when* to start and stop units; re-sorting the same hourly readings from highest to lowest tells planners *how many hours* each level of capacity is actually needed.

> [!info] Load curve
> A curve showing the variation of the load on the power station with respect to time *(Agulan L3.0, slide 6; Agulan L3.0 PS, p. 1)*; the graph of the demanded load against the time sequence *(Capote & Mandawe p. 608)*.
>
> - **Daily load curve:** the load recorded hourly over the whole day (24 hours) and plotted against time.
> - **Monthly load curve:** obtained from the daily load curves of the month, by averaging the power at each time of day over the month; generally used to fix the rates of energy.
> - **Yearly load curve:** obtained from the monthly load curves of the year; generally used to determine the annual load factor. Capote & Mandawe call it the **annual load curve**, the average of the daily load curves over a year *(Capote & Mandawe p. 608)*.
>
> Example: the daily load curve below has a maximum demand of about 6 MW at about 6 p.m.

![[9.7-01-daily-load-curve.webp|550]]
*A daily load curve: load in MW against the hour of the day, from midnight to midnight. Agulan L3.0, slide 7.*

**What the daily load curve shows** *(Agulan L3.0, slides 8 to 9)*:

1. The variation of the load on the station during the different hours of the day.
2. The **area under the curve** gives the number of units (kWh) generated in the day.
3. The **highest point** of the curve is the maximum demand on the station on that day.
4. The area under the curve divided by the number of hours (24) gives the **average load** of the day.
5. The ratio of the area under the curve to the area of the rectangle that contains it (maximum demand times 24 hours) gives the **load factor**.
6. The curve helps in selecting the size and number of generating units, which are chosen to fit the curve so that each operates at or near its point of maximum efficiency.
7. The curve helps in preparing the **operation schedule** of the station: the sequence in which, and the times for which, the units are put into operation.

> [!info] Load duration curve
> The curve obtained when the load elements of a load curve are arranged in the order of descending magnitude: the maximum load is plotted at the left and the decreasing loads to the right *(Agulan L3.0, slide 10)*. It shows the total time within the period during which the load equalled or exceeded each value *(Agulan L3.0 PS, p. 3)*.
>
> Example: in the figure below, the load is 20 MW or more for 8 hours, 15 MW or more for 12 hours, and 5 MW or more for all 24 hours.

![[9.7-02-load-curve-and-load-duration-curve.webp|600]]
*The same day shown (i) as a chronological load curve (5 MW from midnight to 4, 15 MW from 4 to 8, 20 MW from 8 to 16, 5 MW from 16 to 24) and (ii) as a load duration curve with the loads re-sorted in descending order. Agulan L3.0, slide 11.*

**Properties of the load duration curve** *(Agulan L3.0, slide 12)*:

1. It gives the data in a more presentable form: it shows at once the number of hours during which each load has prevailed.
2. **The area under the load duration curve equals the area under the load curve**, since only the order of the readings has changed; the area under the daily load duration curve is the energy generated that day.
3. It can be extended to any period. Laid out from 0 to 8760 hours, it summarizes the demand of a whole year in one curve, the **annual load duration curve**.

**Why the re-sorting matters.** The chronological curve answers *when* the load occurs; the duration curve answers *how long* each level of load lasts. A unit that is to run at full load all year must sit under the part of the annual duration curve that stays high for nearly all 8760 hours; a unit that will run only a few hundred hours a year sits at the top of it. The duration curve is therefore the curve against which base-load and peak-load units are chosen (Sections 5 and 6).

> [!tip] Quick fact
> - **Area under the load curve = Area under the load duration curve = Energy generated (kWh)** during the period.
> - **Monthly load curve** is used to fix energy rates; **yearly load curve** is used to determine the annual load factor.

---

## 3. Terms and factors

Every variable-load calculation compares four power levels on the same vertical axis (from smallest to largest for a normal plant with reserve): **average load** $\le$ **maximum demand** $\le$ **plant capacity**, alongside the consumers' **connected load** and two time bases (**hours of actual operation** $\le$ **total hours in the period**). Instead of memorizing eight separate fractions, read each factor as a ratio of two levels on that ladder: **load factor** compares average load to maximum demand, **utilization factor** compares maximum demand to plant capacity, and **capacity factor** bridges straight from average load to plant capacity (so $\text{CF} = \text{LF} \times \text{UF}$ follows immediately by cancelling maximum demand). Every formula below is a direct translation of that geometry *(Agulan L3.0, slides 13 to 15; Agulan L3.0 PS, pp. 1 to 2; Capote & Mandawe pp. 607 to 608; ALCO Day 5, p. 3)*.

![[9.7-09-load-curve-capacity-peak-average.webp|620]]
*A daily load curve with three horizontal lines: the plant capacity, the peak load and the average load. The shaded area is the energy in kWh; the gap between the capacity and peak lines is the reserve over peak; the average line is the height of a rectangle with the same area as the curve. The time ticks of the source figure are unevenly spaced; the curve covers one day, midnight to midnight. Capote & Mandawe p. 607.*

> [!info] Connected load and maximum demand
> **Connected load:** the sum of the continuous ratings of all the equipment connected to the supply system. **Maximum demand:** the greatest demand of load on the power station during a given period *(Agulan L3.0, slide 13)*.
>
> Example: a building whose motors, lights and appliances are rated at a total of 250 kW has a connected load of 250 kW; its maximum demand, measured by a demand meter, may be 140 kW.

> [!info] Demand factor
> The ratio of the maximum demand on the power station to its connected load. It is usually less than 1, since not all the connected equipment runs at full rating at the same time; it is used to determine the capacity of the plant equipment *(Agulan L3.0, slide 13)*.
>
> Formula: $\text{Demand factor} = \dfrac{\text{Maximum demand}}{\text{Connected load}}$
>
> Units: dimensionless.
>
> Example: $140/250 = 0.56$.

> [!info] Average load
> The average of the loads occurring on the station in a given period (day, month or year) *(Agulan L3.0, slide 13; Agulan L3.0 PS, p. 1)*.
>
> Formula: $\text{Average load} = \dfrac{\text{kWh generated in the period}}{\text{number of hours in the period}}$
>
> Units: kW.
>
> Example: 1200 MWh in a day is an average load of $1200/24 = 50\ \text{MW}$.

> [!info] Load factor
> The ratio of the average load to the maximum demand during a given period *(Agulan L3.0, slide 14; Agulan L3.0 PS, p. 2)*.[^lf-bound]
>
> Formula: $\text{Load factor} = \dfrac{\text{Average load}}{\text{Maximum demand}} = \dfrac{\text{kWh generated}}{\text{Maximum demand} \times \text{hours}}$
>
> Units: dimensionless; the period (daily, monthly, annual) must be stated.
>
> Example: 50 MW average on a 70 MW peak: load factor $50/70 = 0.714$.

The load factor plays the key role in the **cost per unit generated**. For the same energy, a higher load factor means a lower maximum demand, and so a smaller plant with lower fixed charges; for the same plant, it means more kWh over which to spread those charges (Section 8).

> [!info] Diversity factor
> The ratio of the sum of the individual maximum demands to the maximum demand on the power station (the maximum simultaneous demand) *(Agulan L3.0, slide 14; Agulan L3.0 PS, p. 2)*.
>
> Formula: $\text{Diversity factor} = \dfrac{\text{Sum of individual maximum demands}}{\text{Maximum simultaneous demand}}$
>
> Units: dimensionless; 1 or more.
>
> Example: four regions with peaks of 10, 5, 8 and 7 MW that together reach only 20 MW: diversity factor $30/20 = 1.5$.

The consumers of a station do not all reach their maximum demands at the same time, so the maximum demand on the station is less than the sum of the individual maxima. **The greater the diversity factor, the lower the cost of generation**, because a lower maximum demand needs less plant capacity for the same consumers.

> [!info] Plant capacity factor and plant factor
> The ratio of the actual energy produced to the maximum possible energy that could have been produced during a given period. It indicates the **reserve capacity** of the plant *(Agulan L3.0, slide 15; Agulan L3.0 PS, p. 2)*. The **plant factor**, the ratio of the average load to the rating of the equipment, is the same quantity *(Agulan L3.0 PS, p. 2)*.
>
> Formula: $\text{Capacity factor} = \dfrac{\text{Actual energy produced}}{\text{Maximum possible energy}}$; annual: $\dfrac{\text{Annual kWh}}{\text{Plant capacity (kW)} \times 8760}$; $\quad \text{Plant factor} = \dfrac{\text{Average load}}{\text{Rating of equipment}}$
>
> Units: dimensionless.
>
> Example: a 100 MW plant generating 438,000 MWh in a year: capacity factor $438{,}000/(100 \times 8760) = 0.50$.

> [!info] Plant use factor (output factor)
> The ratio of the kWh generated to the product of the plant capacity and the number of hours for which the plant was actually in operation *(Agulan L3.0, slide 15; Agulan L3.0 PS, p. 2)*.
>
> Formula: $\text{Use factor} = \dfrac{\text{Annual kWh}}{\text{Plant capacity (kW)} \times \text{hours of operation}}$
>
> Units: dimensionless.
>
> Example: the same 438,000 MWh generated in 6000 hours of operation: use factor $438{,}000/(100 \times 6000) = 0.73$.

> [!info] Utilization factor, operation factor and reserve over peak
> **Utilization factor:** the ratio of the maximum demand of the system to its rated capacity. **Operation factor:** the ratio of the duration of actual service to the total duration of the period considered. **Reserve over peak:** the plant capacity less the peak load *(Agulan L3.0 PS, p. 2)*.
>
> Formula: $\text{Utilization factor} = \dfrac{\text{Maximum demand}}{\text{Rated capacity}}$; $\quad \text{Operation factor} = \dfrac{\text{Hours of actual service}}{\text{Hours in the period}}$; $\quad \text{Reserve over peak} = \text{Plant capacity} - \text{Peak load}$
>
> Units: dimensionless; reserve in kW.
>
> Example: 15 MW peak on an 18.75 MW plant: utilization factor 0.80, reserve over peak 3.75 MW.

**Relations between the factors.** Because the factors share their numerators and denominators, a problem that gives two of them usually yields a third without further data:

| Relation | Follows from |
|---|---|
| $E = (\text{Average load})(t) = (\text{Load factor})(\text{Maximum demand})(t)$ | Definitions of average load and load factor |
| $\text{Capacity factor} = \text{Load factor} \times \text{Utilization factor}$ | $\dfrac{E}{Ct} = \dfrac{E}{MD\,t}\cdot\dfrac{MD}{C}$ |
| $\dfrac{\text{Capacity factor}}{\text{Use factor}} = \dfrac{\text{Hours of operation}}{\text{Hours in the period}} = \text{Operation factor}$ | Same energy and capacity in both |
| $\text{Plant capacity} = \dfrac{\text{Average load}}{\text{Capacity factor}}$ | Definition of capacity factor |
| $\text{Reserve over peak} = \text{Plant capacity} - \text{Maximum demand}$ | Definition |
| $\text{Maximum demand} = (\text{Demand factor})(\text{Connected load})$ | Definition of demand factor |

> [!example] Worked Example 1. Annual energy from the load factor (Sample Problem 1)
> The maximum demand on a power station is 100 MW. If the annual load factor is 40 %, calculate the total energy generated in a year *(Agulan L3.0 PS, p. 6)*.
>
> **Basis.** Non-leap year of 8760 hours.
>
> **Average load**
>
> $\text{Average load} = (\text{Load factor})(\text{Maximum demand}) = (0.40)(100\ \text{MW})$
>
> $\text{Average load} = 40\ \text{MW} = 40{,}000\ \text{kW}$
>
> **Annual energy**
>
> $E = (\text{Average load})(8760\ \text{h}) = (40{,}000\ \text{kW})(8760\ \text{h})$
>
> > [!success] Answer
> > $E = 350.4 \times 10^6\ \text{kWh}$ per year.

> [!example] Worked Example 2. Demand factor and load factor (Sample Problem 2)
> A generating station has a connected load of 43 MW and a maximum demand of 20 MW, the units generated being $61.5 \times 10^6$ kWh per annum. Calculate (a) the demand factor and (b) the load factor *(Agulan L3.0 PS, p. 6)*.
>
> **Basis.** Non-leap year of 8760 hours; convert MW to kW before combining with kWh.
>
> **(a) Demand factor**
>
> $\text{DF} = \dfrac{\text{Maximum demand}}{\text{Connected load}} = \dfrac{20\ \text{MW}}{43\ \text{MW}}$
>
> $\text{DF} = 0.465$
>
> **(b) Load factor**
>
> $\text{Average load} = \dfrac{61.5 \times 10^6\ \text{kWh}}{8760\ \text{h}} = 7020.5\ \text{kW}$
>
> $\text{LF} = \dfrac{\text{Average load}}{\text{Maximum demand}} = \dfrac{7020.5\ \text{kW}}{20{,}000\ \text{kW}}$
>
> $\text{LF} = 0.351$
>
> > [!success] Answer
> > (a) Demand factor 0.465; (b) annual load factor 0.351 (35.1 %).

> [!example] Worked Example 3. Annual load factor with a daily cycle and a maintenance outage (Sample Problem 3)
> A 100 MW power station delivers 100 MW for 2 hours, 50 MW for 6 hours, and is shut down for the rest of each day. It is also shut down for maintenance for 45 days each year. Calculate its annual load factor *(Agulan L3.0 PS, p. 6)*.
>
> **Basis.** Annual period is 365 days (8760 hours), including outage days.
>
> **Energy per operating day**
>
> $E_{\text{day}} = (100\ \text{MW})(2\ \text{h}) + (50\ \text{MW})(6\ \text{h}) = 200 + 300 = 500\ \text{MWh}$
>
> **Energy per year**
>
> $\text{Operating days} = 365 - 45 = 320\ \text{days}$
>
> $E_{\text{year}} = (500\ \text{MWh/day})(320\ \text{days}) = 160{,}000\ \text{MWh}$
>
> **Annual load factor**
>
> $\text{LF} = \dfrac{E_{\text{year}}}{(\text{Maximum demand})(8760\ \text{h})} = \dfrac{160{,}000\ \text{MWh}}{(100\ \text{MW})(8760\ \text{h})}$
>
> $\text{LF} = 0.1826$
>
> > [!success] Answer
> > Annual load factor = 18.26 %.
>
> The annual load factor is referred to the whole year of 8760 hours, including the days of shutdown; the outage lowers the load factor exactly as a period of zero load would.

> [!example] Worked Example 4. Daily load cycle (Sample Problem 6)
> A generating station has the daily load cycle *(Agulan L3.0 PS, p. 7)*:
>
> | Time (h) | 0 to 6 | 6 to 10 | 10 to 12 | 12 to 16 | 16 to 20 | 20 to 24 |
> |---|---|---|---|---|---|---|
> | Load (MW) | 40 | 50 | 60 | 50 | 70 | 40 |
>
> Draw the load curve and find (a) the maximum demand, (b) the units generated per day, (c) the average load, and (d) the load factor.
>
> **Basis.** Stepped constant load in each interval over a 24-hour day.
>
> **(a) Maximum demand**, the highest point of the curve: $70\ \text{MW}$ (16 to 20 h)
>
> **(b) Units generated**, the area under the curve:
>
> $E = (40\ \text{MW})(6\ \text{h}) + (50\ \text{MW})(4\ \text{h}) + (60\ \text{MW})(2\ \text{h}) + (50\ \text{MW})(4\ \text{h}) + (70\ \text{MW})(4\ \text{h}) + (40\ \text{MW})(4\ \text{h})$
>
> $E = 240 + 200 + 120 + 200 + 280 + 160 = 1200\ \text{MWh} = 1.2 \times 10^6\ \text{kWh}$
>
> **(c) Average load**
>
> $\text{Average load} = \dfrac{1200\ \text{MWh}}{24\ \text{h}} = 50\ \text{MW}$
>
> **(d) Load factor**
>
> $\text{LF} = \dfrac{50\ \text{MW}}{70\ \text{MW}} = 0.714$
>
> > [!success] Answer
> > (a) 70 MW; (b) $1.2 \times 10^6$ kWh; (c) 50 MW; (d) 71.4 %.
>
> ![[9.7-06-daily-load-cycle-worked-example.webp|700]]
> *The load cycle as (a) a chronological load curve and (b) a load duration curve: 70 MW for 4 h, 60 MW for 2 h, 50 MW for 8 h, 40 MW for 10 h. Both enclose 1200 MWh.*

> [!example] Worked Example 5. Hours of operation from the use and capacity factors (Sample Problem 5)
> A power plant is said to have a use factor of 48.5 % and a capacity factor of 42.4 %. How many hours did it operate during the year? *(Agulan L3.0 PS, p. 6)*
>
> **Basis.** Annual period of 8760 hours.
>
> Both factors have the annual kWh in the numerator and the plant capacity in the denominator; they differ only in the hours:
>
> $\dfrac{\text{Capacity factor}}{\text{Use factor}} = \dfrac{E/(C \times 8760)}{E/(C \times h)} = \dfrac{h}{8760}$
>
> $h = 8760\left(\dfrac{0.424}{0.485}\right)$
>
> > [!success] Answer
> > $h = 7658$ hours of operation.
>
> The use factor is always at least equal to the capacity factor, since the plant cannot operate more hours than there are in the year; the two are equal only for a plant that ran all 8760 hours.

> [!example] Worked Example 6. Reserve capacity from the load and capacity factors (Sample Problem 9)
> A power station has a maximum demand of 15,000 kW. The annual load factor is 50 % and the plant capacity factor is 40 %. Determine the reserve capacity of the plant *(Agulan L3.0 PS, p. 7)*.
>
> **Basis.** Reserve capacity equals plant capacity minus maximum demand.
>
> **Average load**
>
> $\text{Average load} = (\text{LF})(\text{MD}) = (0.50)(15{,}000\ \text{kW}) = 7500\ \text{kW}$
>
> **Plant capacity**
>
> $C = \dfrac{\text{Average load}}{\text{Capacity factor}} = \dfrac{7500\ \text{kW}}{0.40} = 18{,}750\ \text{kW}$
>
> **Reserve**
>
> $\text{Reserve} = C - \text{MD} = 18{,}750\ \text{kW} - 15{,}000\ \text{kW}$
>
> > [!success] Answer
> > Reserve capacity = 3750 kW.
>
> Check with the relation between the factors: utilization factor $= 15{,}000/18{,}750 = 0.80$, and $\text{LF} \times \text{UF} = (0.50)(0.80) = 0.40$, the capacity factor given.

> [!example] Worked Example A1. Reserve over peak from the average load and load factor (ALCO)
> A 50 MW power plant has an average load of 31,500 kW and a load factor of 70 %. Find the reserve over peak. *(ALCO, Variable Load Problems No. 1, p. 95)*
>
> **Basis.** Convert kW and MW to one common unit before subtracting.
>
> **Peak load from the load factor**
>
> $\text{Load factor} = \dfrac{\text{Average load}}{\text{Peak load}}$
>
> $\text{Peak load} = \dfrac{31{,}500\ \text{kW}}{0.70} = 45{,}000\ \text{kW} = 45\ \text{MW}$
>
> **Reserve over peak**
>
> $\text{Reserve over peak} = \text{Plant capacity} - \text{Peak load} = 50\ \text{MW} - 45\ \text{MW}$
>
> $\text{Reserve over peak} = 5\ \text{MW}$
>
> > [!success] Answer
> > 5 MW (choice C).
>
> The problem gives kW for the load and MW for the plant. Put both in one unit before subtracting.

> [!example] Worked Example A2. Average load from the daily energy (ALCO)
> The daily energy produced in a certain power plant is 480,000 kWh. What is the daily average load? *(ALCO, Variable Load Problems No. 2, p. 95)*
>
> **Basis.** Daily period is 24 hours.
>
> $\text{Average load} = \dfrac{\text{Energy produced}}{\text{Number of hours}} = \dfrac{480{,}000\ \text{kWh}}{24\ \text{h}}$
>
> $\text{Average load} = 20{,}000\ \text{kW} = 20\ \text{MW}$
>
> > [!success] Answer
> > 20 MW (choice D).
>
> "Daily" means 24 hours. "Annual" means 8760 hours (8784 in a leap year).

> [!example] Worked Example A3. Annual capacity factor (ALCO)
> The annual energy produced in a 100 MW power plant is 438,000,000 kWh. What is the annual capacity factor? *(ALCO, Variable Load Problems No. 3, p. 96)*
>
> **Basis.** Annual period of 8760 hours; convert 100 MW to 100,000 kW.
>
> $\text{Annual capacity factor} = \dfrac{\text{Annual energy produced}}{\text{Plant capacity} \times 8760} = \dfrac{438{,}000{,}000\ \text{kWh}}{(100{,}000\ \text{kW})(8760\ \text{h})}$
>
> $\text{Annual capacity factor} = 0.50 = 50\ \%$
>
> > [!success] Answer
> > 50 % (choice B).
>
> The energy is in kWh, so the capacity must be in kW (100,000), not MW. Mixing the two is the common slip.

> [!example] Worked Example A4. Hours of operation from the use factor and capacity factor (ALCO)
> A power plant has a use factor of 50 % and a capacity factor of 44 %. How many hours did it operate during the year? *(ALCO, Variable Load Problems No. 4, p. 96)*
>
> **Basis.** Annual period of 8760 hours; energy $E$ and capacity $C$ cancel out.
>
> $\text{Capacity factor} = \dfrac{E}{C(8760)} \Rightarrow E = (0.44)(8760)\,C = 3854.4\,C$
>
> $\text{Use factor} = \dfrac{E}{C\,t} \Rightarrow 0.50 = \dfrac{3854.4\,C}{C\,t}$
>
> $t = \dfrac{3854.4}{0.50} = 7708.8\ \text{h}$
>
> Shortcut: $t = 8760\,\dfrac{\text{Capacity factor}}{\text{Use factor}} = 8760\left(\dfrac{0.44}{0.50}\right) = 7708.8\ \text{h}$
>
> > [!success] Answer
> > 7708.8 h, about 7709 h (choice C).
>
> The plant operated about 321 days of the 365. The use factor is always at least the capacity factor, because it divides by fewer hours.

> [!example] Worked Example A5. Load factor from utilization factor and capacity factor (ALCO Day 5)
> A plant with an installed capacity of 30,000 kW has a utilization factor of 83 % and a capacity factor of 56 %. Find the load factor. *(ALCO Day 5, p. 5; PIPE Reviewer Day 7, p. 35)*
>
> **Basis.** Use $\text{CF} = \text{LF} \times \text{UF}$; verify with the 30,000 kW installed capacity.
>
> **Direct ratio**
>
> $\text{LF} = \dfrac{\text{Capacity factor}}{\text{Utilization factor}} = \dfrac{0.56}{0.83} = 0.6747$
>
> **Check using installed capacity**
>
> $\text{MD} = (\text{UF})(C) = (0.83)(30{,}000\ \text{kW}) = 24{,}900\ \text{kW}$
>
> $\text{Average load} = (\text{CF})(C) = (0.56)(30{,}000\ \text{kW}) = 16{,}800\ \text{kW}$
>
> $\text{LF} = \dfrac{16{,}800\ \text{kW}}{24{,}900\ \text{kW}} = 0.6747 = 67.47\ \%$
>
> > [!success] Answer
> > Load factor = 67.47 % (choice B).
>
> Notice that the 30,000 kW capacity cancels out of the ratio $\text{CF}/\text{UF}$. Because $\text{UF} \le 1$, the load factor is always at least equal to the capacity factor.

> [!tip] Quick fact
> - Demand factor $\le 1$, load factor $\le 1$, capacity factor $\le \text{LF}$, use factor $\ge \text{CF}$, diversity factor $\ge 1$. A diversity factor below 1 means the ratio was inverted.
> - An annual load factor uses 8760 hours, including shutdowns.
> - Capacity factor divides by the plant capacity; load factor divides by the maximum demand. $\text{CF} = \text{LF} \times \text{UF}$.

> [!tip] Quick fact (ALCO factor and unit checks)
> - **Peak load from the load factor:** $\text{Peak} = \text{Average}/\text{LF}$. **Reserve over peak** then follows by subtraction from the plant capacity.
> - **Hours of operation:** $t = 8760\,(\text{CF}/\text{use factor})$. It must come out below 8760 (ALCO keeps one decimal, e.g. 7708.8 h, while answer choices may round to 7709 h).
> - **One unit before dividing:** kWh with kW, MWh with MW. A factor of 1000 off is the usual wrong choice among ALCO answers.
> - **Period hours:** day 24, month (30 days) 720, year 8760, leap year 8784.

---

## 4. Demand and diversity in a distribution system

A single generating station feeds thousands of homes, shops and factories through a branched electrical tree: service drops connect individual breaker panels to a pole-mounted distribution transformer, multiple transformers hang off a primary feeder, feeders tie into a distribution substation, and substations connect back to the station busbar. Because different consumers turn equipment on at different hours, the peak current carried by each upstream component is smaller than the arithmetic sum of the peaks downstream. Engineers size transformers, cables and generating units by stepping up this tree with two ratios: the demand factor (at the consumer panel) and the diversity factor (at every upstream junction).

### 4.1 Types of load

*(Agulan L3.0, slides 18 to 19; Agulan L3.0 PS, p. 4)*

| Type of load | Consists of | Character |
|---|---|---|
| Domestic (residential) | Lights, fans, refrigerators, heaters, television, small motors for pumping water | Occurs only for some hours of the day (lighting at night, appliances for a few hours); low load factor, about 10 to 12 % |
| Commercial | Lighting for shops, fans, electric appliances in restaurants | Occurs for more hours of the day than domestic load; seasonal variation from air conditioning and space heating |
| Industrial | Load demand of industries | Magnitude depends on the type of industry: small-scale industry up to about 25 kW, medium-scale 25 to 100 kW, large-scale above 500 kW;[^industrial-size] generally not weather dependent |
| Municipal | Street lighting, water supply and drainage pumping | Street lighting is practically constant through the night; water is pumped to overhead tanks during off-peak hours, usually at night, which improves the load factor of the system |
| Irrigation | Motor-driven pumps supplying water to fields | Generally supplied for about 12 hours during the night |
| Traction | Tram cars, trolley buses, railways | Wide variation: peaks in the morning and evening travel hours |

### 4.2 Typical demand and diversity factors

**Typical demand factors** *(Agulan L3.0, slide 20; Agulan L3.0 PS, p. 4)*:

| Type of consumer | Size or class | Demand factor |
|---|---|---|
| Residence lighting | 1/4 kW | 1.00 |
| | 1/2 kW | 0.60 |
| | Over 1 kW | 0.50 |
| Commercial lighting | Restaurants | 0.70 |
| | Theatres | 0.60 |
| | Hotels | 0.50 |
| | Schools | 0.55 |
| | Small industry | 0.60 |
| | Store | 0.70 |
| General power service | 0 to 10 hp | 0.75 |
| | 10 to 20 hp | 0.65 |
| | 20 to 100 hp | 0.55 |
| | Over 100 hp | 0.50 |

**Typical diversity factors** *(Agulan L3.0, slide 20; Agulan L3.0 PS, p. 4)*:

| Between | Residential lighting | Commercial lighting | General power supply |
|---|---|---|---|
| Consumers | 3 to 4 | 1.5 | 1.5 |
| Transformers | 1.3 | 1.3 | 1.3 |
| Feeders | 1.2 | 1.2 | 1.2 |
| Substations | 1.1 | 1.1 | 1.1 |

The demand factor falls as the consumer's installation grows, since a larger installation is less likely to run all its equipment at once. The diversity factor falls toward the power station end of the system, since the variations of individual consumers average out as measurements are taken farther upstream *(Agulan L3.0, slide 23)*.

### 4.3 Building up the maximum demand

![[9.7-03-transformer-feeding-consumers.webp|260]]
*A distribution transformer on a feeder supplying three consumers a, b and c. Agulan L3.0, slide 21.*

The maximum demand of the station is built up from the consumers outward *(Agulan L3.0, slide 22)*:

1. The maximum demand of each consumer is its connected load times its demand factor.
2. The maximum demand on the distribution transformer is the sum of the maximum demands of its consumers divided by the diversity factor between consumers.
3. The maximum demand on a feeder is the sum of the maximum demands of its transformers divided by the diversity factor between transformers.
4. The same step is repeated between feeders, to obtain the substation maximum demand, and between substations, to obtain the maximum load on the power station.

$$\text{MD}_{\text{consumer}} = (\text{DF})(\text{CL}), \qquad \text{MD}_{\text{group}} = \frac{\sum \text{MD}_{\text{members}}}{\text{Diversity factor between the members}}$$

**Demand factor multiplies, diversity factor divides**, and both are applied from the consumer toward the station. In the reverse direction, from a known maximum demand back to the connected load, the operations are inverted: multiply by the diversity factor, divide by the demand factor.

Two further diversity factors are used when classes of consumers are combined:

- **Group diversity factor:** the sum of the individual maximum demands of the consumers in a class, divided by the maximum demand of the class as a group.
- **Peak diversity factor:** the maximum demand of the class, divided by the demand of the class at the time of the system peak. It is 1 for a class that peaks at the same time as the system, and more than 1 for one that peaks at another time.

> [!example] Worked Example 7. Maximum demand and connected loads of three types of load (Sample Problem 7)
> A power supply has the following loads *(Agulan L3.0 PS, p. 7)*:
>
> | Type of load | Maximum demand (kW) | Diversity of group | Demand factor |
> |---|---|---|---|
> | Domestic | 1,500 | 1.2 | 0.8 |
> | Commercial | 2,000 | 1.1 | 0.9 |
> | Industrial | 10,000 | 1.25 | 1.0 |
>
> If the overall system diversity factor is 1.35, determine (a) the maximum demand, and (b) the connected load of each type.
>
> **Basis.** Given maximum demands are group maximum demands; divide by system diversity going upstream, multiply by group diversity going downstream.
>
> **(a) Maximum demand on the supply system.** The maximum demands given are those of each type of load as a group; the system diversity factor relates their sum to the system maximum:
>
> $\sum \text{MD} = 1500\ \text{kW} + 2000\ \text{kW} + 10{,}000\ \text{kW} = 13{,}500\ \text{kW}$
>
> $\text{MD}_{\text{system}} = \dfrac{13{,}500\ \text{kW}}{1.35} = 10{,}000\ \text{kW}$
>
> **(b) Connected loads.** Within each type, the sum of the maximum demands of the individual consumers is the group maximum demand times the group diversity factor; the connected load is that sum divided by the demand factor:
>
> Domestic: $\sum \text{MD}_{\text{consumers}} = (1500\ \text{kW})(1.2) = 1800\ \text{kW}$; $\ \text{CL} = \dfrac{1800\ \text{kW}}{0.8} = 2250\ \text{kW}$
>
> Commercial: $\sum \text{MD}_{\text{consumers}} = (2000\ \text{kW})(1.1) = 2200\ \text{kW}$; $\ \text{CL} = \dfrac{2200\ \text{kW}}{0.9} = 2444\ \text{kW}$
>
> Industrial: $\sum \text{MD}_{\text{consumers}} = (10{,}000\ \text{kW})(1.25) = 12{,}500\ \text{kW}$; $\ \text{CL} = \dfrac{12{,}500\ \text{kW}}{1.0} = 12{,}500\ \text{kW}$
>
> > [!success] Answer
> > (a) Maximum demand = 10,000 kW; (b) connected loads: domestic 2250 kW, commercial 2444 kW, industrial 12,500 kW.[^ps7-reading]
>
> Going from the group to the consumers, the diversity factor multiplies: the consumers' separate maxima add up to more than the group ever draws at once.

> [!example] Worked Example 8. Maximum demand of a group of consumer classes (Sample Problem 4)
> Determine the maximum demand for the group of energy consumers shown in the table *(Agulan L3.0 PS, p. 6)*.
>
> **Method.** For each class: individual maximum demands $= \text{CL} \times \text{DF}$; class maximum demand $=$ that $\div$ group diversity factor; contribution at the time of the system peak $=$ class maximum demand $\div$ peak diversity factor. The system maximum demand is the sum of the contributions.
>
> | Class of service | Connected load (kW) | Demand factor (%) | $\text{CL} \times \text{DF}$ (kW) | Group diversity factor | Class MD (kW) | Peak diversity factor | At system peak (kW) |
> |---|---|---|---|---|---|---|---|
> | Public buildings | 100 | 35 | 35.00 | 1.6 | 21.88 | 1.00 | 21.88 |
> | Apartments | 1000 | 55 | 550.00 | 4.0 | 137.50 | 1.20 | 114.58 |
> | Hospitals | 200 | 45 | 90.00 | 1.5 | 60.00 | 1.05 | 57.14 |
> | Theaters | 150 | 60 | 90.00 | 1.6 | 56.25 | 1.00 | 56.25 |
> | Laundries | 50 | 70 | 35.00 | 1.8 | 19.44 | 1.05 | 18.52 |
> | Residences | 3000 | 40 | 1200.00 | 4.5 | 266.67 | 1.20 | 222.22 |
> | Stores | 500 | 65 | 325.00 | 1.6 | 203.13 | 1.05 | 193.45 |
> | Offices | 100 | 70 | 70.00 | 1.8 | 38.89 | 1.05 | 37.04 |
> | Street lighting | 600 | 100 | 600.00 | 1.0 | 600.00 | 1.00 | 600.00 |
> | Foundry | 3500 | 80 | 2800.00 | 1.1 | 2545.45 | 1.05 | 2424.24 |
> | Boiler factory | 4000 | 90 | 3600.00 | 1.1 | 3272.73 | 1.05 | 3116.88 |
> | Hotel | 700 | 25 | 175.00 | 1.8 | 97.22 | 1.20 | 81.02 |
> | Motor factory | 5000 | 75 | 3750.00 | 1.1 | 3409.09 | 1.05 | 3246.75 |
> | **Total** | **18,900** | | **13,320.00** | | **10,728.24** | | **10,189.97** |
>
> A sample row, residences: $(3000\ \text{kW})(0.40) = 1200\ \text{kW}$; $1200/4.5 = 266.67\ \text{kW}$; $266.67/1.20 = 222.22\ \text{kW}$.
>
> > [!success] Answer
> > Maximum demand of the group = 10,190 kW (about 10.2 MW).
>
> The overall demand factor of the group is $13{,}320/18{,}900 = 0.705$, and its overall diversity factor $13{,}320/10{,}190 = 1.31$. The three factories and the street lighting, which have low diversity, supply 92 % of the system peak.

> [!example] Worked Example 9. Station demand, annual energy and installed capacity (Sample Problem 8)
> A generating station is to supply four regions of load whose peak loads are 10 MW, 5 MW, 8 MW and 7 MW. The diversity factor at the station is 1.5 and the average annual load factor is 60 %. Calculate (a) the maximum demand on the station, (b) the annual energy supplied by the station, and (c) suggest the installed capacity and the number of units *(Agulan L3.0 PS, p. 7)*.
>
> **Basis.** Annual period of 8760 hours; installed capacity sized 15 to 20 % above maximum demand for load growth.
>
> **(a) Maximum demand**
>
> $\text{MD} = \dfrac{\sum \text{regional peaks}}{\text{Diversity factor}} = \dfrac{10 + 5 + 8 + 7\ \text{MW}}{1.5} = \dfrac{30\ \text{MW}}{1.5}$
>
> $\text{MD} = 20\ \text{MW}$
>
> **(b) Annual energy**
>
> $E = (\text{LF})(\text{MD})(8760\ \text{h}) = (0.60)(20\ \text{MW})(8760\ \text{h})$
>
> $E = 105{,}120\ \text{MWh} = 105.12 \times 10^6\ \text{kWh}$
>
> **(c) Installed capacity.** The capacity should be 15 to 20 % more than the maximum demand, for the growth of load (Section 6):
>
> $C = (1.20)(20\ \text{MW}) = 24\ \text{MW}$
>
> > [!success] Answer
> > (a) 20 MW; (b) $105.12 \times 10^6$ kWh; (c) about 24 MW installed, for example four units of 6 MW each.
>
> Part (c) has no single answer. Four equal units of 6 MW keep spare parts and operation simple, and three of them carry 18 MW while the fourth is overhauled in a season of lower demand. Units of different sizes (for example 10, 8 and 6 MW) follow the daily load curve more closely. Either choice is defensible if the total exceeds the maximum demand by the reserve margin and allows a unit to be taken out for maintenance.

> [!tip] Quick fact
> - Demand factor multiplies the connected load; diversity factor divides the sum of the maxima. Going back toward the consumers, both operations are reversed.
> - Diversity factor decreases moving upstream toward the power station (from 3 to 4 between residential consumers down to about 1.1 between substations).

---

## 5. Base load and peak load; meeting the load

Power plants built for continuous 24-hour operation look and behave very differently from plants built for two-hour evening peaks. A 300 MW coal-fired steam plant or nuclear unit has massive boiler drums, thick-walled steam headers and heavy turbine rotors that require hours to warm without thermal cracking, so it is built with high capital cost and cheap fuel to run nonstop at high load factor. A diesel engine ([[Diesel Power Plants]]) or open-cycle gas turbine ([[Gas Turbine Power Plants]]) has low capital cost, burns expensive distillate fuel, and starts from cold to full load in minutes, making it economical only for the short peaks on top of the load curve.

> [!info] Base load and peak load
> **Base load:** the unvarying load which occurs almost the whole day on the station. **Peak load:** the maximum load consumed or produced by a unit or group of units in a stated period of time; the various peak demands of load over and above the base load of the station *(Agulan L3.0, slide 24; Agulan L3.0 PS, p. 5)*.
>
> Example: in the figure below the base load is 20 MW, carried all day; the two peaks of 40 MW each add 20 MW above it for a few hours.

![[9.7-04-base-load-and-peak-load.webp|300]]
*Base load (hatched, 20 MW) and the two daily peaks above it. Agulan L3.0, slide 24.*

**Method of meeting the load** *(Agulan L3.0, slide 25)*. For overall economy, the load is met by two different types of station interconnected. The more efficient plant, with high capital cost and low running cost, supplies the base load at a high load factor; it is the **base-load station**. The less efficient plant, with low capital cost and high running cost, supplies the peaks; it is the **peak-load station**. There is no fixed rule: hydroelectric ([[Hydroelectric Power Plants]]) and steam stations are both efficient and can each serve as base-load or peak-load stations, depending on water availability.

![[9.7-05-hydro-steam-load-division.webp|600]]
*Load division on a hydro-steam system: (i) on a high-flow day the hydro plant carries the base load and the steam plant the peaks; (ii) on a low-flow day the steam plant carries the base and the hydro plant, with its limited water, is kept for the peaks. Agulan L3.0, slide 26.*

| | Base-load plants | Peak-load plants |
|---|---|---|
| Examples in the lesson | Steam (thermal), nuclear, geothermal, hydroelectric, run-of-river plants[^vre-base] | Diesel-electric, gas turbine, hydroelectric with storage, pumped storage |
| Capital cost per kW | High | Low |
| Running (fuel) cost per kWh | Low | High |
| Starting time | Long (hours for a large steam unit) | Short (minutes) |
| Load factor at which they run | High | Low |

*(Agulan L3.0, slide 17; Agulan L3.0 PS, pp. 3 and 5; Capote & Mandawe p. 608: base load, steam, hydroelectric and geothermal plants; peak load, diesel-electric and gas turbine plants)*

In the Philippine system, coal-fired, geothermal and natural-gas combined-cycle plants carry most of the base load; oil-fired diesel plants, open-cycle gas turbines, storage hydro and the Kalayaan pumped storage plant in Laguna serve the peaks.

**Reserve and power terms** *(Agulan L3.0, slides 15 to 17; Agulan L3.0 PS, p. 3)*:

| Term | Definition |
|---|---|
| Firm power | Power intended to be always available, even under emergency conditions |
| Prime power | The maximum power (chemical, mechanical or hydraulic) constantly available for transformation into electric power |
| Dump power | Hydropower in excess of the load requirements, made available by surplus water |
| Cold reserve | Reserve generating capacity available for service but not in operation |
| Hot reserve | Reserve generating capacity in operation but not in service |
| Spinning reserve | Reserve generating capacity connected to the bus and ready to take load[^spinning] |
| Reserve equipment | Installed equipment in excess of that required to carry the peak load; reserve equipment not in operation is sometimes called standby equipment |
| System reserve | The capacity, in equipment and conductors, installed on the system in excess of that required to carry the peak load |
| Spare equipment | Equipment, complete or in parts, on hand for repair or replacement |
| Run-of-river station | A hydroelectric station that uses the stream flow without storage |
| Generating station auxiliary power | The power required for the operation of the station itself (fans, pumps, mills) |
| House turbine | A turbine installed to provide a source of auxiliary power |
| Interconnected grid system | The connection of several generating stations in parallel |

**Cold, hot and spinning reserve** differ in physical readiness and response time. Cold reserve is shut down with cold boilers or stopped shafts and needs a full start-up (hours for a steam unit, minutes for a diesel or gas turbine). Hot reserve has steam up or shafts turning in operation, but its circuit breaker is open so it is not yet feeding the grid. Spinning reserve is already running, synchronized to grid frequency and connected to the bus, so its governor picks up load within seconds when another unit trips.

> [!tip] Quick fact
> - Base-load plants: high capital cost, low running cost, high load factor. Peak-load plants: low capital cost, high running cost, low load factor.
> - Cold reserve: not running. Hot reserve: running, not in service. Spinning reserve: running, synchronized and connected to the bus, ready to take load at once.

---

## 6. Selection of units and planning of the plant

Inside a powerhouse, a generating unit's efficiency peaks near 80 to 100 % of its rated load and drops steeply below half load because fixed losses (friction, windage, excitation and auxiliaries) stay nearly constant. Choosing a single giant unit to match the annual peak would leave it running inefficiently during night valleys and leave the station dark during maintenance; choosing too many tiny units drives up the purchase price per kW, piping complexity and floor space. Plant planners therefore stack a small number of stepped unit capacities to hug the plateaus of the load curve while adding a spare unit for scheduled overhauls.

**Points in the selection of units** *(Agulan L3.0, slide 27)*:

1. The number and sizes of the units should be selected so that they approximately fit the annual load curve of the station.
2. The units should preferably be of different capacities. Identical units save spare-parts cost, but they often do not fit the load curve as closely.
3. The capacity of the plant should be 15 to 20 % more than the maximum demand, to meet the future growth of load.
4. There should be a spare generating unit, so that repairs and overhauls of the working units can be carried out without interrupting supply.
5. A large number of small units, chosen to fit the load curve very closely, should be avoided, because the investment cost per kW rises as unit size falls.

**Basic parameters in planning a power plant** *(Agulan L3.0, slide 28; Agulan L3.0 PS, p. 5)*:

| Parameter | Considerations |
|---|---|
| Total power output to be installed | First demand estimated; growth of demand anticipated; reserve capacity required |
| Size of the generating units | Variation of load over 24 hours (summer, rainy season, weekday, holiday); total capacity of units connected to the grid; minimum start-up and shutdown periods of the units; maintenance programme; plant efficiency against unit size; price and space per kW against unit size |

> [!example] Worked Example 10. Selecting units for a daily load curve (Sample Problem 10)
> An electrical system experiences linear changes in load between the points of its daily load curve *(Agulan L3.0 PS, p. 7)*:
>
> | Time | 12 MN | 2 AM | 6 AM | 8 AM | 12 NN | 12:30 PM | 1:00 PM | 5:00 PM | 6:00 PM | 12 MN |
> |---|---|---|---|---|---|---|---|---|---|---|
> | Load (MW) | 20 | 10 | 10 | 50 | 50 | 40 | 50 | 50 | 70 | 20 |
>
> (a) Plot the chronological curve. (b) Select the sizes of the units giving the highest efficiency and capacity factor, from units of 10, 20, 30, 40 and 50 MW (maximum of 3 units). (c) Find the utilization factor if the reserve capacity is equal to the unit with the longest time of operation.
>
> **Basis.** Piecewise-linear load variation (trapezoidal areas); one unit of each selected size.
>
> **(a) Chronological curve and energy.** The load varies linearly between the points, so each interval is a trapezoid:
>
> | Interval | Load (MW) | Hours | Area (MWh) |
> |---|---|---|---|
> | 12 MN to 2 AM | 20 to 10 | 2 | $\tfrac{1}{2}(20 + 10)(2) = 30$ |
> | 2 AM to 6 AM | 10 | 4 | 40 |
> | 6 AM to 8 AM | 10 to 50 | 2 | 60 |
> | 8 AM to 12 NN | 50 | 4 | 200 |
> | 12 NN to 12:30 PM | 50 to 40 | 0.5 | 22.5 |
> | 12:30 PM to 1 PM | 40 to 50 | 0.5 | 22.5 |
> | 1 PM to 5 PM | 50 | 4 | 200 |
> | 5 PM to 6 PM | 50 to 70 | 1 | 60 |
> | 6 PM to 12 MN | 70 to 20 | 6 | 270 |
> | **Total** | | **24** | **905** |
>
> $\text{Average load} = \dfrac{905\ \text{MWh}}{24\ \text{h}} = 37.71\ \text{MW}$; $\quad \text{LF} = \dfrac{37.71\ \text{MW}}{70\ \text{MW}} = 53.9\ \%$
>
> ![[9.7-07-unit-selection-chronological-curve.webp|700]]
> *The daily load curve with the load divided among the selected units: a 10 MW base unit, a 40 MW unit up to the 50 MW plateaus, and a 20 MW peaking unit.*
>
> **(b) Selection of units.** The curve has three features: a minimum of 10 MW that lasts from 2 to 6 AM, two long plateaus at 50 MW (8 AM to 12 NN and 1 to 5 PM), and an evening peak of 70 MW. Units stacked to match them run at or near full load whenever they run:
>
> - Unit A, **10 MW**: the load never falls below 10 MW, so it runs all 24 hours at full load.
> - Unit B, **40 MW**: brings the capacity to 50 MW, so it carries the two plateaus at full load.
> - Unit C, **20 MW**: covers the load above 50 MW, from 5 PM to about 8:24 PM.
>
> The total, 70 MW, equals the peak, which gives the highest possible capacity factor, $905/(70 \times 24) = 53.9\ \%$. Taking one unit of each size, the loading of the units is:
>
> | Unit | Capacity (MW) | Runs when the load exceeds | Hours | Energy (MWh) | Use factor | Capacity factor |
> |---|---|---|---|---|---|---|
> | A | 10 | 0 | 24.0 | 240 | 1.000 | 1.000 |
> | B | 40 | 10 MW | 20.0 | 631 | 0.789 | 0.657 |
> | C | 20 | 50 MW | 3.4 | 34 | 0.500 | 0.071 |
> | Plant | 70 | | | 905 | | 0.539 |
>
> Unit C: the load is above 50 MW from 5:00 PM to $6 + \dfrac{70 - 50}{70 - 20}(6) = 8.4$ hours after noon, 8:24 PM; its energy is two triangles, $\tfrac{1}{2}(1)(20) + \tfrac{1}{2}(2.4)(20) = 34\ \text{MWh}$. Unit B: $905 - 240 - 34 = 631\ \text{MWh}$.
>
> Measured by the average loading of the running units, $\sum E / \sum (C \times \text{hours})$, this set gives $905/[(10)(24) + (40)(20) + (20)(3.4)] = 905/1108 = 81.7\ \%$, against 71.1 % for 10 + 20 + 40 MW stacked in that order and 66.8 % for 20 + 50 MW.
>
> **(c) Utilization factor.** The unit with the longest operation is unit A (24 h), so the reserve is a 10 MW unit:
>
> $\text{Rated capacity} = 70\ \text{MW} + 10\ \text{MW} = 80\ \text{MW}$
>
> $\text{UF} = \dfrac{\text{MD}}{\text{Rated capacity}} = \dfrac{70\ \text{MW}}{80\ \text{MW}}$
>
> > [!success] Answer
> > (a) Energy 905 MWh per day, average load 37.71 MW, load factor 53.9 %; (b) units of 10, 40 and 20 MW; (c) utilization factor = 87.5 %.
>
> If units of the same size could be chosen twice, 20 + 30 + 20 MW would load the running units slightly better (84 %). The method is what matters: match the base unit to the minimum load, the next units to the long plateaus, and leave only the short peak to a small unit.

> [!tip] Quick fact
> - Installed capacity should be **15 to 20 % above the maximum demand** for load growth, plus a **spare unit** for maintenance and overhaul.
> - Match the base unit to the minimum load, intermediate units to the long plateaus, and a small peaking unit to the short peak.

---

## 7. Interconnected grid system

Instead of each town relying on an isolated power station that must hold its own full-size standby unit, utilities tie steam, hydro, geothermal and peaking stations in parallel onto a shared high-voltage transmission grid running at one synchronous frequency (60 Hz in the Philippines). When one region hits its evening peak or loses a generator to a fault, power flows automatically across the tie lines from stations with spare margin. Pooling stations in parallel raises the system diversity factor and slashes the total reserve capacity the grid must build.

![[9.7-11-interconnected-grid-system.webp|560]]
*Interconnected grid system: base-load steam, hydro and peaking gas-turbine or diesel stations tied in parallel onto a common 60 Hz high-voltage transmission busbar, sharing spinning reserve and exchanging peak loads across regions. Drawn for this pack after Agulan L3.0, slides 29 to 31.*

The connection of several generating stations in parallel is known as an **interconnected grid system**. Its advantages *(Agulan L3.0, slides 29 to 31)*:

1. **Exchange of peak loads.** When the peak demand of one station exceeds its rated capacity, the excess can be carried by the other stations interconnected with it.
2. **Use of older plants.** Older and less efficient plants, inadequate alone, can carry short peaks when interconnected with modern plants.
3. **Economical operation.** The load is shared so that the more efficient stations run continuously at a high load factor and the less efficient ones run only during peak hours.
4. **Increased diversity factor.** The load curves of the stations differ, so the maximum demand of the combined system is less than the sum of the individual maxima; the effective capacity of the system rises.
5. **Reduced reserve capacity.** Every station alone would need its own standby unit; in parallel, the system as a whole needs much less reserve.
6. **Increased reliability of supply.** A breakdown in one station is covered by the others.

In the Philippines the transmission system of Luzon, the Visayas and Mindanao, linked by submarine cables, is operated by the National Grid Corporation of the Philippines (NGCP), and generating plants are scheduled through the Wholesale Electricity Spot Market (WESM). The reserve terms of Section 5 appear in the Philippine Grid Code as the regulating, contingency and dispatchable reserves that the system operator must hold.

> [!tip] Quick fact
> - An **interconnected grid** connects stations in **parallel**; it raises the system diversity factor, cuts required standby reserve capacity, improves reliability, and lets older plants serve short peaks.

---

## 8. Economics of power generation

Building a power plant commits the utility to paying interest, depreciation, property taxes and insurance every year whether the turbine turns or sits idle; burning fuel to generate electricity adds a second cost that scales with every kilowatt-hour produced. Dividing total annual cost by annual kilowatt-hours splits the price of electricity into a fixed component (which shrinks as annual kWh grows) and a running component (nearly constant per kWh). This cost structure explains why load factor and diversity factor govern utility profitability and tariff design; full life-cycle and time-value comparisons are developed in [[Power Plant Economics]] and [[Depreciation, Depletion and Taxes]].

### 8.1 Cost of generation

| Cost | Consists of | Depends on |
|---|---|---|
| Fixed cost (capital charges) | Interest on the capital invested, depreciation, taxes, insurance | The plant capacity (kW installed), not the energy generated |
| Semi-fixed operating cost | Salaries of the permanent staff, fixed maintenance, administration | Largely the size of the plant |
| Running (variable) cost | Fuel, variable operation and maintenance, water, lubricating oil, chemicals | The energy generated (kWh) |

The annual cost of a station is therefore of the form

$$\text{Annual cost} = a + b\,(\text{kW}) + c\,(\text{kWh})$$

and the cost of each kWh is

$$\text{Cost per kWh} = \frac{\text{Annual fixed charges}}{\text{Annual kWh}} + \text{Running cost per kWh}, \qquad \text{Annual kWh} = (\text{LF})(\text{MD})(8760)$$

The running cost is nearly constant per kWh, while the fixed charges per kWh fall as the annual energy rises, that is, as the load factor rises. **Fuel cost per kWh** is the heat rate times the price of fuel energy:

$$\text{Fuel cost per kWh} = (\text{Heat rate, kJ/kWh})(\text{Fuel price, PHP/kJ})$$

A heat rate of 10,000 kJ/kWh ([[Steam Power Plant Layout, Circuits and Components]]) with fuel at ₱350 per GJ gives $(10{,}000)(350 \times 10^{-6}) = \text{PHP}\ 3.50$ per kWh (₱3.50/kWh).

> [!example] Worked Example 11. Cost per kWh and the load factor
> A 50 MW station, with a maximum demand of 45 MW, cost ₱3.0 billion to build. Its annual fixed charges (interest, depreciation, taxes and insurance) are 12 % of the capital cost, and its running cost is ₱3.50 per kWh. Find the cost of generation per kWh at annual load factors of 40 % and 70 %.
>
> **Basis.** Annual period of 8760 hours; fixed charges depend only on capital cost.
>
> **Annual fixed charges**
>
> $F = (0.12)(3.0 \times 10^9\ \text{PHP}) = 360 \times 10^6\ \text{PHP/yr}$
>
> **At 40 % load factor**
>
> $E = (0.40)(45{,}000\ \text{kW})(8760\ \text{h}) = 157.68 \times 10^6\ \text{kWh}$
>
> $\dfrac{F}{E} = \dfrac{360 \times 10^6\ \text{PHP}}{157.68 \times 10^6\ \text{kWh}} = 2.28\ \text{PHP/kWh}$
>
> $\text{Cost} = 2.28 + 3.50 = 5.78\ \text{PHP/kWh}$
>
> **At 70 % load factor**
>
> $E = (0.70)(45{,}000\ \text{kW})(8760\ \text{h}) = 275.94 \times 10^6\ \text{kWh}$
>
> $\dfrac{F}{E} = \dfrac{360 \times 10^6\ \text{PHP}}{275.94 \times 10^6\ \text{kWh}} = 1.30\ \text{PHP/kWh}$
>
> $\text{Cost} = 1.30 + 3.50 = 4.80\ \text{PHP/kWh}$
>
> > [!success] Answer
> > ₱5.78 per kWh at 40 % load factor; ₱4.80 per kWh at 70 %.
>
> ![[9.7-08-cost-per-kwh-vs-load-factor.webp|600]]
> *Cost of generation against annual load factor for this station: the fixed charges per kWh fall as the load factor rises, and the total approaches the running cost.*
>
> Raising the load factor from 40 to 70 % lowers the cost by 17 % without any change in the plant. Utilities offer lower night rates and demand charges for this reason: both encourage consumers to fill the valleys of the load curve.

> [!tip] Quick fact
> - A **higher load factor** and a **higher diversity factor** both lower the cost of generation per kWh.
> - Fuel cost per kWh $= (\text{Heat rate, kJ/kWh}) \times (\text{Fuel price, PHP/kJ})$.

### 8.2 Depreciation

Depreciation is the decrease in the value of the plant with time, through wear, deterioration and obsolescence. It is charged each year so that the capital is recovered by the end of the useful life (see also [[Depreciation, Depletion and Taxes]]). With $P$ the first cost, $S$ the salvage value, $n$ the useful life in years and $i$ the interest rate:

| Method | Annual charge | Book value after $m$ years |
|---|---|---|
| Straight line | $D = \dfrac{P - S}{n}$ | $P - mD$ |
| Sinking fund | $q = \dfrac{(P - S)\,i}{(1 + i)^n - 1}$, deposited each year to earn interest | $P - q\,\dfrac{(1 + i)^m - 1}{i}$ |
| Diminishing value (declining balance) | A fixed percentage of the book value at the start of each year | $P(1 - r)^m$, with $r$ the annual rate |

> [!example] Worked Example 12. Straight-line and sinking fund depreciation
> A generating unit costs ₱10,000,000, has a salvage value of ₱1,000,000 and a life of 20 years. Money earns 8 % a year. Find the annual depreciation charge and the book value after 10 years by the straight-line and the sinking fund methods.
>
> **Basis.** $P = 10{,}000{,}000\ \text{PHP}$, $S = 1{,}000{,}000\ \text{PHP}$, $n = 20\ \text{yr}$, $i = 0.08$, $m = 10\ \text{yr}$.
>
> **Straight line**
>
> $D = \dfrac{P - S}{n} = \dfrac{10{,}000{,}000 - 1{,}000{,}000}{20} = 450{,}000\ \text{PHP/yr}$
>
> $\text{BV}_{10} = 10{,}000{,}000 - (10)(450{,}000) = 5{,}500{,}000\ \text{PHP}$
>
> **Sinking fund**
>
> $(1 + i)^n = (1.08)^{20} = 4.66096$
>
> $q = \dfrac{(P - S)\,i}{(1 + i)^n - 1} = \dfrac{(9{,}000{,}000)(0.08)}{4.66096 - 1} = \dfrac{720{,}000}{3.66096} = 196{,}670\ \text{PHP/yr}$
>
> $(1.08)^{10} = 2.15892$
>
> $\text{Fund after 10 years} = q\,\dfrac{(1 + i)^{10} - 1}{i} = (196{,}670)\dfrac{2.15892 - 1}{0.08} = 2{,}849{,}070\ \text{PHP}$
>
> $\text{BV}_{10} = 10{,}000{,}000 - 2{,}849{,}070 = 7{,}150{,}930\ \text{PHP}$
>
> > [!success] Answer
> > Straight line: ₱450,000 per year, book value ₱5,500,000 after 10 years. Sinking fund: ₱196,670 per year, book value ₱7,150,930 after 10 years.
>
> The sinking fund charge is lower because the deposits earn interest; the fund reaches ₱9,000,000 only at the end of the life, so the book value falls slowly at first.

### 8.3 Tariffs

A tariff is the schedule of rates at which electrical energy is sold. It must recover the fixed charges (in proportion to the demand a consumer imposes), the running charges (in proportion to the energy used), and a return on the investment.

| Tariff | Charge | Remarks |
|---|---|---|
| Simple (flat) rate | A fixed rate per kWh for all energy | Ignores the demand the consumer imposes |
| Flat rate by class | Different rates per kWh for lighting, power and other classes | |
| Block rate | A higher rate for the first block of kWh, lower rates for the following blocks | Recovers the fixed charges from the first block |
| Two-part tariff | A demand charge per kW of maximum demand (or connected load) plus an energy charge per kWh | Separates the fixed and running costs; used for large consumers |
| Three-part tariff | A fixed charge per consumer, plus a demand charge, plus an energy charge | The fixed charge covers metering and billing |
| Power factor tariff | Charges based on kVA demand, or penalties for low power factor | Encourages power factor correction |

In the Philippines the rates of distribution utilities are regulated by the Energy Regulatory Commission (ERC); large commercial and industrial customers pay a demand charge per kW in addition to the energy charges.

> [!tip] Quick fact
> - **Two-part tariff** = demand charge (per kW of MD) + energy charge (per kWh). Raising a customer's load factor at fixed energy lowers MD and cuts the monthly bill.
> - **Sinking fund depreciation** gives a lower annual deposit and a higher mid-life book value than **straight-line depreciation** because the deposits earn compound interest.

---

## 9. Self-checks

> [!question]- 1. Why is the load factor always at most 1 and the diversity factor always at least 1?
> > [!success]- Answer
> > The average of a load over a period cannot exceed its maximum, so average load over maximum demand is at most 1, and equals 1 only for a constant load. The simultaneous maximum of a group cannot exceed the sum of the members' separate maxima, so the diversity factor is at least 1, and equals 1 only when all the members peak at the same instant.

> [!question]- 2. A station of 60 MW capacity has a maximum demand of 50 MW and an annual load factor of 60 %. Find the annual energy, the capacity factor and the reserve over peak.
> > [!success]- Answer
> > $E = (0.60)(50)(8760) = 262{,}800\ \text{MWh}$. Capacity factor $= 262{,}800/(60 \times 8760) = 0.50$, or $\text{LF} \times \text{UF} = (0.60)(50/60) = 0.50$. Reserve over peak $= 60 - 50 = 10\ \text{MW}$.

> [!question]- 3. A plant operated 6000 hours in a year with a use factor of 0.80. What was its capacity factor?
> > [!success]- Answer
> > $\text{CF} = (\text{Use factor})\dfrac{\text{hours of operation}}{8760} = (0.80)\dfrac{6000}{8760} = 0.548$.

> [!question]- 4. Two hundred houses each have 1.5 kW of connected lighting, with a demand factor of 0.5. The diversity factor between consumers is 3.5, and between transformers 1.3. Five such groups, each on its own transformer, are on one feeder. Find the maximum demand on each transformer and on the feeder.
> > [!success]- Answer
> > Each house: $(1.5)(0.5) = 0.75\ \text{kW}$; each transformer: $(200)(0.75)/3.5 = 42.9\ \text{kW}$; feeder: $(5)(42.9)/1.3 = 164.8\ \text{kW}$, against a connected load of 1500 kW.

> [!question]- 5. A consumer pays a two-part tariff of ₱400 per kW of maximum demand per month plus ₱6.00 per kWh. In a 30-day month he uses 36,000 kWh with a maximum demand of 100 kW. Find his bill, the average cost per kWh and his load factor. What would the average cost be at the same energy with a load factor of 75 %?
> > [!success]- Answer
> > Bill $= (400)(100) + (6.00)(36{,}000) = 40{,}000 + 216{,}000 = 256{,}000\ \text{PHP}$ (₱256,000); average ₱7.11 per kWh. Load factor $= 36{,}000/[(100)(720)] = 50\ \%$. At 75 %: $\text{MD} = 36{,}000/[(0.75)(720)] = 66.7\ \text{kW}$; bill $= 26{,}667 + 216{,}000 = 242{,}667\ \text{PHP}$ (₱242,667), average ₱6.74 per kWh.

> [!question]- 6. Which reserve covers the sudden trip of the largest running unit, and why can cold reserve not do it?
> > [!success]- Answer
> > Spinning reserve: capacity already running, synchronized and connected, which takes up load within seconds as the frequency falls. Cold reserve must first be started, warmed and synchronized, which takes minutes for a diesel or gas turbine and hours for a steam unit; the frequency would collapse long before it could help.

> [!question]- 7. What is the load factor of a station whose load duration curve is a horizontal line? What does a load duration curve with a tall, narrow spike at the left tell the planner?
> > [!success]- Answer
> > A horizontal duration curve is a constant load: load factor 1. A tall, narrow spike at the left means a high peak lasting few hours: that part of the load should be carried by peaking plant with low capital cost (diesel, gas turbine, storage hydro), since plant built for it would run only a few hundred hours a year.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Peak load and reserve over peak from average load and load factor

- **Spot it:** Gives plant capacity (MW or kW), average load (kW or MW), and load factor (%), and asks for peak load or reserve over peak (ALCO #1, ALCO Day 5 #1).
- **3-Minute Steps:**
  1. Convert plant capacity and average load into the same power unit (both MW or both kW).
  2. Solve for peak load: $\text{MD} = \text{Average load} / \text{LF}$.
  3. Subtract from plant capacity: $\text{Reserve over peak} = \text{Capacity} - \text{MD}$.
- **Traps & conventions:** Do not multiply capacity by LF; capacity enters only at Step 3. Watch mixed units (e.g., 50 MW plant with 31,500 kW average load).
- **Sanity check:** $\text{Average load} \le \text{Peak load} \le \text{Plant capacity}$, so reserve over peak must be nonnegative.

### Pattern 2. Factor chain linking LF, CF, UF, energy and capacity

- **Spot it:** Gives any two of load factor, capacity factor, and utilization factor (or gives annual/daily energy and asks for CF, LF, or reserve capacity) (Sample Problems 1, 2, 3, 9; ALCO #2, #3, Day 5 #2).
- **3-Minute Steps:**
  1. Pick the exact period hours $t$: 24 h (day), 720 h (30-day month), 8760 h (year), or 8784 h (leap year).
  2. Use $\text{Average load} = E/t$ (keeping kWh with kW, MWh with MW).
  3. Apply $\text{CF} = \text{LF} \times \text{UF}$, $\text{LF} = \text{Avg}/\text{MD}$, $\text{CF} = \text{Avg}/C$, or $\text{UF} = \text{MD}/C$ to jump directly to the unknown.
- **Traps & conventions:** Annual load factor always uses 8760 h in the denominator, even if the plant was shut down for maintenance days. Mixing kWh with MW produces a $1000\times$ error.
- **Sanity check:** Always verify $\text{CF} \le \text{LF} \le 1$ and $\text{CF} \le \text{UF} \le 1$.

### Pattern 3. Operating hours from capacity factor and use factor

- **Spot it:** Gives plant capacity factor and use factor (output factor) with no energy or capacity numbers, and asks for operating hours in a year (Sample Problem 5; ALCO #4).
- **3-Minute Steps:**
  1. Write the ratio: $\text{CF}/\text{Use factor} = t_{\text{op}}/8760$.
  2. Multiply straight out: $t_{\text{op}} = 8760 \times (\text{CF} / \text{Use factor})$.
  3. Divide by 24 if asked for operating days.
- **Traps & conventions:** Never invert the ratio; capacity factor is always in the numerator and use factor in the denominator.
- **Sanity check:** $t_{\text{op}}$ must be $\le 8760\ \text{h}$; if your answer exceeds 8760 h, you inverted the two factors.

### Pattern 4. Daily load curve area and stepped unit selection

- **Spot it:** Gives a table of hourly loads (stepped or linear between timestamps) and asks for daily kWh, average load, load factor, or unit sizes (Sample Problems 6, 10).
- **3-Minute Steps:**
  1. Sum interval areas: rectangle $P \cdot \Delta t$ for constant steps, or trapezoid $\tfrac{1}{2}(P_1 + P_2)\,\Delta t$ for linear ramps.
  2. Read $\text{MD} = \max(P)$, compute $\text{Average load} = E / 24$, and $\text{LF} = \text{Average load} / \text{MD}$.
  3. For unit selection, size the base unit to the minimum load, intermediate units to the main plateaus, and a peaking unit to the remaining peak; add the specified reserve unit to get rated capacity for $\text{UF} = \text{MD}/C$.
- **Traps & conventions:** Check that all interval durations sum to 24 h. Re-sorting for a load duration curve does not change total area $E$.
- **Sanity check:** Average load must sit strictly between the minimum and maximum loads in the table.

### Pattern 5. Distribution system demand and diversity build-up

- **Spot it:** Gives connected loads, demand factors, and diversity factors across consumers, transformers, feeders, or regions (Sample Problems 4, 7, 8).
- **3-Minute Steps:**
  1. Moving **upstream (consumer $\to$ station)**: multiply $\text{CL} \times \text{DF}$ to get individual MD, then **divide** the sum by each diversity factor (group, peak, transformer, feeder, system).
  2. Moving **downstream (station/group $\to$ consumer)**: **multiply** by diversity factor first, then **divide** by demand factor to recover connected load.
  3. For installed capacity recommendation, add 15 to 20 % margin above station MD (plus a spare unit).
- **Traps & conventions:** Do not divide twice when the table already lists *group* maximum demands (Sample Problem 7).
- **Sanity check:** Station simultaneous MD must be smaller than the sum of individual MDs, and smaller than total connected load.

### Pattern 6. Generation cost per kWh, two-part tariff and depreciation

- **Spot it:** Gives capital cost, fixed charge rate (%), running cost per kWh, and load factor; or gives a monthly demand charge (PHP/kW) plus energy charge (PHP/kWh); or asks for straight-line vs. sinking-fund depreciation (Worked Examples 11, 12; Self-Check 5).
- **3-Minute Steps:**
  1. Compute annual energy $E = (\text{LF})(\text{MD})(8760)$ (or $720\ \text{h}$ for a 30-day month).
  2. Compute annual fixed charges $F = (\text{fixed charge rate})(\text{capital cost})$ and unit cost $= F/E + \text{running cost per kWh}$.
  3. For depreciation, compute $D = (P - S)/n$ (straight line) or $q = (P - S)\,i/[(1+i)^n - 1]$ (sinking fund), then subtract accumulated depreciation from $P$ for book value.
- **Traps & conventions:** Use MD (not installed capacity) in $E = (\text{LF})(\text{MD})(8760)$. Keep PHP/kW demand charges on the same monthly or annual basis as the kWh energy.
- **Sanity check:** Higher load factor must always yield a lower total cost per kWh (approaching the running cost as LF rises).

---

## Appendix A. Formula sheet

| Quantity | Formula | Units / Bounds |
|---|---|---|
| Demand factor (DF) | $\dfrac{\text{Maximum demand}}{\text{Connected load}}$ | $\le 1$ |
| Average load | $\dfrac{\text{kWh}}{\text{hours}}$ | kW (or MW) |
| Load factor (LF) | $\dfrac{\text{Average load}}{\text{Maximum demand}} = \dfrac{\text{kWh}}{\text{MD} \times \text{hours}}$ | $\le 1$ |
| Diversity factor (DivF) | $\dfrac{\sum \text{individual maximum demands}}{\text{Maximum simultaneous demand}}$ | $\ge 1$ |
| Capacity factor (CF, plant factor) | $\dfrac{\text{kWh}}{\text{Capacity} \times \text{hours in period}} = \dfrac{\text{Average load}}{\text{Capacity}}$ | $\le 1$ |
| Use (output) factor | $\dfrac{\text{kWh}}{\text{Capacity} \times \text{hours of operation}}$ | $\le 1$, $\ge \text{CF}$ |
| Utilization factor (UF) | $\dfrac{\text{Maximum demand}}{\text{Rated capacity}}$ | $\le 1$ |
| Operation factor (OF) | $\dfrac{\text{Hours of service}}{\text{Hours in period}}$ | $\le 1$ |
| Reserve over peak | $\text{Capacity} - \text{Peak load}$ | kW (or MW) |
| Energy generated | $E = (\text{LF})(\text{MD})(\text{hours})$ | kWh (or MWh) |
| Capacity factor from load factor | $\text{CF} = \text{LF} \times \text{UF}$ | dimensionless |
| Operating hours from CF and use factor | $t_{\text{op}} = 8760\,\dfrac{\text{CF}}{\text{Use factor}}$ | h |
| Maximum demand of a group | $\text{MD}_{\text{group}} = \dfrac{\sum (\text{CL} \times \text{DF})}{\text{Diversity factor}}$ | kW (or MW) |
| Cost per kWh | $\dfrac{\text{Annual fixed charges}}{\text{Annual kWh}} + \text{running cost per kWh}$ | PHP/kWh |
| Fuel cost per kWh | $(\text{Heat rate, kJ/kWh})(\text{Fuel price, PHP/kJ})$ | PHP/kWh |
| Straight-line depreciation | $D = \dfrac{P - S}{n}$, $\quad \text{BV}_m = P - mD$ | PHP/yr, PHP |
| Sinking fund depreciation | $q = \dfrac{(P - S)\,i}{(1 + i)^n - 1}$, $\quad \text{BV}_m = P - q\,\dfrac{(1 + i)^m - 1}{i}$ | PHP/yr, PHP |

Standard period hours: day $= 24\ \text{h}$, month (30 days) $= 720\ \text{h}$, normal year $= 8760\ \text{h}$, leap year $= 8784\ \text{h}$.

---

## Appendix B. Board traps

1. **Demand factor $\le 1$, load factor $\le 1$, diversity factor $\ge 1$.** A diversity factor below 1 means the ratio was inverted.
2. **Load factor needs the period.** An annual load factor uses 8760 hours, including shutdowns.
3. **Capacity factor divides by the capacity, load factor by the maximum demand.**
4. **Capacity factor divides by all the hours of the period; use factor divides only by the hours of operation.**
5. **$\text{CF} = \text{LF} \times \text{UF}$,** and plant capacity $= \text{average load} \div \text{capacity factor}$.
6. **Demand factor multiplies the connected load; diversity factor divides the sum of the maxima.** Going back toward the consumers, both operations are reversed.
7. **The area under the load duration curve equals the area under the load curve.**
8. **Cold reserve: not running. Hot reserve: running, not in service. Spinning reserve: running, synchronized and ready to take load.**
9. **Firm power is always available; dump power is surplus hydro; prime power is the maximum constantly available.**
10. **Base-load plants: high capital cost, low running cost, high load factor. Peak-load plants: the reverse.**
11. **Installed capacity: 15 to 20 % above the maximum demand,** plus a spare unit.
12. **Higher load factor and higher diversity factor both lower the cost per kWh.**
13. **A "load factor" problem that gives the plant capacity and the average load wants the peak first.** The peak is average over load factor; the capacity does not enter until the reserve is asked.
14. **Capacity factor and use factor of the same plant differ only by the hours.** Given any two of capacity factor, use factor and hours of operation, the third follows without the energy or the capacity.
15. **Use factor is larger than capacity factor** unless the plant ran all 8760 hours. A computed use factor below the capacity factor means the ratio was inverted.
16. **Mind kW against MW in the stem.** ALCO states one quantity in kW and the next in MW in the same problem.

---

## Appendix C. Source index

**Agulan, Lesson 3.0 Variable Load Problems (33 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; midterm topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 to 5 | Variable load; effects of variable load | §1 |
| 6 | Load curves: daily, monthly, yearly | §2 |
| 7 | Daily load curve (figure) | §2 (figure 9.7-01) |
| 8 to 9 | Importance of load curves | §2 |
| 10 | Load duration curve | §2 |
| 11 | Load curve and load duration curve (figure) | §2 (figure 9.7-02) |
| 12 | Notes on the load duration curve | §2 |
| 13 to 15 | Important terms and factors | §3, §5; footnote lf-bound |
| 16 to 17 | Reserve and power terms; base-load and peak-load plants; interconnected grid | §5; footnote spinning |
| 18 to 19 | Types of load | §4.1; footnote industrial-size |
| 20 | Typical demand and diversity factors (tables) | §4.2 |
| 21 | Distribution transformer and consumers (figure) | §4.3 (figure 9.7-03) |
| 22 to 23 | Build-up of the maximum demand; diversity factor toward the station | §4.2, §4.3 |
| 24 | Base load and peak load (figure) | §5 (figure 9.7-04) |
| 25 | Method of meeting the load | §5 |
| 26 | Load division on a hydro-steam system (figure) | §5 (figure 9.7-05) |
| 27 | Points in the selection of units | §6 |
| 28 | Notes when planning a power plant | §6 |
| 29 to 31 | Interconnected grid system | §7 (figure 9.7-11) |
| 32 | Sample problems (title) | Not used; the problems are those of the handout |
| 33 | Closing slide | Not used |

**Agulan, Lesson 3.0 Problem Solving handout (7 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; variable load; terms 1 to 5 | §1, §2, §3 |
| 2 | Terms 6 to 13 (load, diversity, capacity, use, utilization, operation and plant factors; reserve over peak) | §3 |
| 3 | Terms 14 to 29 (load duration curve; reserve and power terms) | §2, §5; footnote spinning |
| 4 | Types of loads; typical demand and diversity factors | §4.1, §4.2 |
| 5 | Base load and peak load plants; design and planning considerations | §5, §6; footnote vre-base |
| 6 | Sample problems 1 to 5 | Worked Examples 1, 2, 3, 8, 5 |
| 7 | Sample problems 6 to 10 | Worked Examples 4, 7, 9, 6, 10; footnote ps7-reading |

**Capote & Mandawe, Power Plant Engineering Reviewer, Chapter 17 Variable Load Problems (pp. 607 to 608)**

| Page | Content | Placed in |
|---|---|---|
| 607 | Daily load curve with plant capacity, peak load and average load (figure) | §3 (figure 9.7-09) |
| 607 | Factors 1 to 6: reserve over peak, average load, load factor, capacity factor, annual capacity factor, use factor | §3 |
| 608 | Factors 7 to 11: demand, diversity, utilization, operation and plant factors | §3 |
| 608 | Definitions: load curve, monthly and annual load curves, load duration curve | §2 |
| 608 | Base-load and peak-load power plants | §5 |

**ALCO, PIPE ALCO Book (printed pp. 95 to 96) & Handouts PPE Day 5 (pp. 3, 5) / PIPE Reviewer Day 7 (pp. 30 to 35)**

| Source & page | Item | Placed in |
|---|---|---|
| PIPE ALCO Book, p. 95 | Variable Load Problems No. 1, No. 2 | §3 Worked Examples A1, A2 |
| PIPE ALCO Book, p. 96 | Variable Load Problems No. 3, No. 4 | §3 Worked Examples A3, A4 |
| Handouts PPE Day 5, p. 3; Day 7, pp. 30 to 34 | Eleven variable-load factor formulas | §3, Appendix A |
| Handouts PPE Day 5, p. 5; Day 7, p. 35 | Variable Load Problem No. 2 (UF = 83 %, CF = 56 %, find LF) | §3 Worked Example A5 |

**Figure index (`.webp` assets in `Images/`)**

| Filename | Section | Source / Generation instruction |
|---|---|---|
| `9.7-10-daily-load-curve-peak-average.webp` | §1 | Convert existing `Power Plant Engineering/Images/9.7-10-daily-load-curve-peak-average.png` to `.webp` (after Agulan L3.0, slides 8 to 9) |
| `9.7-01-daily-load-curve.webp` | §2 | Convert existing `9.7-01-daily-load-curve.png` to `.webp` (Agulan L3.0, slide 7) |
| `9.7-02-load-curve-and-load-duration-curve.webp` | §2 | Convert existing `9.7-02-load-curve-and-load-duration-curve.png` to `.webp` (Agulan L3.0, slide 11) |
| `9.7-09-load-curve-capacity-peak-average.webp` | §3 | Convert existing `9.7-09-load-curve-capacity-peak-average.png` to `.webp` (Capote & Mandawe, p. 607) |
| `9.7-06-daily-load-cycle-worked-example.webp` | §3 (WE 4) | Convert existing `9.7-06-daily-load-cycle-worked-example.png` to `.webp` (Agulan L3.0 PS, p. 7, SP 6) |
| `9.7-03-transformer-feeding-consumers.webp` | §4.3 | Convert existing `9.7-03-transformer-feeding-consumers.png` to `.webp` (Agulan L3.0, slide 21) |
| `9.7-04-base-load-and-peak-load.webp` | §5 | Convert existing `9.7-04-base-load-and-peak-load.png` to `.webp` (Agulan L3.0, slide 24) |
| `9.7-05-hydro-steam-load-division.webp` | §5 | Convert existing `9.7-05-hydro-steam-load-division.png` to `.webp` (Agulan L3.0, slide 26) |
| `9.7-07-unit-selection-chronological-curve.webp` | §6 (WE 10) | Convert existing `9.7-07-unit-selection-chronological-curve.png` to `.webp` (Agulan L3.0 PS, p. 7, SP 10) |
| `9.7-11-interconnected-grid-system.webp` | §7 | New schematic (draw in matplotlib/vector, export `.webp` 560 px wide): three stations (Base-Load Steam, Hydroelectric, Peaking Gas Turbine/Diesel) tied in parallel via step-up transformers and breakers to a horizontal 60 Hz HV Transmission Grid Busbar, feeding Region A and Region B substations with bidirectional peak-exchange arrows and shared spinning-reserve callout (Agulan L3.0, slides 29 to 31) |
| `9.7-08-cost-per-kwh-vs-load-factor.webp` | §8 (WE 11) | Convert existing `9.7-08-cost-per-kwh-vs-load-factor.png` to `.webp` (Worked Example 11 data plot) |

---

[^lf-bound]: The slides state that the load factor is "always less than 1" and the diversity factor "always greater than 1." The exact bounds are: load factor at most 1, equal to 1 only for a constant load (average equal to maximum); diversity factor at least 1, equal to 1 when all the individual maximum demands occur at the same instant.

[^industrial-size]: The ranges on slide 18 leave industrial loads between 100 kW and 500 kW unassigned. The limits are indicative only; each utility sets its own customer classes by connected load or demand.

[^ps7-reading]: The earlier 1-Day reading pack divided each maximum demand by its group diversity factor, obtaining 8199 kW and connected loads of 1875, 2222 and 10,000 kW. The table gives the maximum demand of each type of load as a group, which is already reduced by the diversity within the group; the group diversity factor is needed only to go back from the group to its consumers, and there it multiplies. The station maximum demand is the sum of the group demands divided by the system diversity factor, 10,000 kW.

[^vre-base]: The handout (p. 5) lists wind and solar plants among the base-load plants, and spells run-of-river as "run-off river." Wind and solar output follows the wind and the sunshine and cannot be scheduled to a constant load; they are variable renewable energy sources, given priority dispatch whenever they generate but not counted on as base-load capacity without storage. Run-of-river hydro, with no storage, is also limited to the stream flow of the season.

[^spinning]: Slide 16 and the handout (p. 3) append to the definition of spinning reserve the sentence "The system reserve is the capacity, in equipment and conductors, installed on the system in excess of that required to carry the peak load," which is the separate definition of system reserve that follows it. Spinning reserve is only the generating capacity running, synchronized to the system and ready to take load at once.
