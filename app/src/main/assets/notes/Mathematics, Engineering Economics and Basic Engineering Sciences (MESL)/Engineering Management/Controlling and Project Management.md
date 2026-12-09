---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Management
topic: "Management & organization"
subtopic:
  - Controlling
  - Project Management (PMBOK Framework)
  - Network Scheduling
  - Project Cost & Risk Control
concepts:
  - Control process (standards, measurement, comparison, corrective action)
  - Feedforward, concurrent and feedback control
  - Budgets, flexible budgets, price and quantity variances, control charts
  - Balanced Scorecard and key performance indicators
  - Project life cycle, process groups, knowledge areas
  - Work breakdown structure, Gantt chart
  - Critical Path Method (forward and backward pass, float)
  - PERT (three-time estimate, variance, probability of completion)
  - Time-cost trade-off (crashing, cost slope, least-cost schedule)
  - Resource leveling and smoothing
  - Earned value management (PV, EV, AC, CV, SV, CPI, SPI, EAC, ETC, VAC, TCPI)
  - Project risk (matrix, expected monetary value, responses, reserves)
sources:
  - "Robbins & Coulter, Management (current edition), chapter on controlling, cited by chapter only"
  - "Morse & Babcock, Managing Engineering and Technology, chapters on project management, cited by chapter only"
  - "PMI, A Guide to the Project Management Body of Knowledge (PMBOK Guide), cited by knowledge area"
  - "Heizer & Render, Operations Management, chapter on project management, cited by chapter only"
status: unread
board-subject: MESL
tags:
  - engineering-management
  - controlling
  - project-management
  - cpm
  - pert
  - earned-value
semester: 2nd Year - 2nd Semester
needs:
  - "[[Decision Making and Planning]]"
  - "[[Organizing, Staffing and Leading]]"
---

# [[Controlling and Project Management]] Controlling and Project Management

> [!abstract] Overview
> - **Sections 1 and 2:** the control function. The four-step control process, the three timings of control (feedforward, concurrent, feedback), the Balanced Scorecard, budgets and variance analysis, and statistical control limits. Three worked examples.
> - **Section 3:** the project framework. What a project is, the life cycle and the five process groups, the work breakdown structure, and the Gantt chart.
> - **Sections 4 to 6:** network scheduling. CPM forward and backward pass, float and the critical path (Worked Example 4); PERT with three-time estimates and the probability of meeting a date (Worked Example 5); crashing and the least-cost schedule (Worked Example 6).
> - **Section 7:** resource leveling and smoothing (Worked Example 7).
> - **Section 8:** earned value management, with every index and forecast (Worked Examples 8 and 9).
> - **Section 9:** project risk, the risk matrix, expected monetary value and response strategies (Worked Example 10).
> - **Earlier and later packs:** the four management functions come from [[Foundations of Engineering Management]]; the decision tools behind plans are in [[Decision Making and Planning]]; project organization (functional, matrix, projectized) is in [[Organizing, Staffing and Leading]]; quality control and inventory are in [[Managing Engineering Operations and Innovation]].

**Sources.** The course has no assigned textbook text in this collection, so the pack is taught from standard references and cited by chapter or knowledge area only: Robbins and Coulter, *Management* (chapter on controlling); Morse and Babcock, *Managing Engineering and Technology* (the project management chapters); the PMI *PMBOK Guide* (process groups, knowledge areas, schedule, cost and risk management); Heizer and Render, *Operations Management* (project management chapter). Appendix C lists them.

**How to read this pack.** Sections 1 and 3 are descriptive and are tested by **term recognition** (which type of control, which process group, what a WBS is). Sections 2 and 4 to 9 are **calculation**: every method is worked once in full, with all numbers computed. The Solving Guide near the end turns each calculation into a calculator sequence and gives the recognition cues.

**Assumed background.** The four management functions ([[Foundations of Engineering Management]]), the probability and normal-distribution tools of [[Decision Making and Planning]], and the cost vocabulary of engineering economics: [[Time Value of Money, Interest and Cash Flow Equivalence]] and [[Evaluating Engineering Alternatives]]. Financial statements and ratios are in [[Financial Accounting and Capital Financing]].

---

## 1. The control function

### 1.1 The control process

> [!info] Controlling
> **Controlling** is the management function of monitoring actual performance, comparing it with the plan, and taking action to correct significant deviations. It is the last of the four functions (planning, organizing, leading, controlling), and it closes the loop on the first: a plan supplies the standards, and control checks that the work meets them.
>
> *(Robbins & Coulter, chapter on controlling)*

The process has four steps, drawn in Figure 1:

1. **Set standards.** A standard is a target against which performance is judged: a budget, a schedule date, a quality specification, a productivity rate. Standards come straight from the objectives of the plan.
2. **Measure actual performance.** Data come from personal observation, written reports, statistical reports, and automated instruments. What is measured matters more than how often: measuring the wrong quantity drives the wrong behavior.
3. **Compare actual with standard.** The difference is the **variance** (or deviation). Small deviations inside the **range of variation** are normal and need no action.
4. **Take corrective action** when the variance is outside the range. Two responses exist: correct the **performance** (fix the process, add resources, retrain), or revise the **standard** when it was unrealistic or the plan has changed.

![[16.4-01-control-process.png|620]]
*Figure 1. The control loop: standard, measurement, comparison, correction. Standard management teaching (Robbins and Coulter; Fayol's control function).*

> [!tip] Quick fact
> - Control **needs planning**: with no standard there is nothing to compare against. Planning and controlling are called the twin functions.
> - **Management by exception**: managers act only on deviations that exceed the allowed range, so attention goes where it is needed.

A question that asks for "the first step in the control process" has one answer, **establishing standards**.[^control-steps]

### 1.2 Standards and measurement

Standards come in four kinds, matching the four things a manager can lose control of:

| Kind of standard | Example | Typical measure |
|---|---|---|
| **Quantity** | Output per shift | units per hour |
| **Quality** | Defect rate, tolerance | percent defective, dimensional limits |
| **Cost** | Budgeted material cost per unit | PHP per unit |
| **Time** | Schedule dates, cycle time | days, hours |

*(Robbins & Coulter, chapter on controlling)*

A standard must be **specific, measurable and achievable**. The **range of variation** around it is set by the cost of being wrong: a dimension on a turbine blade allows a few hundredths of a millimeter, a delivery date for office furniture allows days.

> [!tip] Quick fact
> - Four ways to gather performance data: **personal observation**, **statistical reports**, **oral reports**, **written reports**.
> - A **variance** is favorable (F) when actual performance is better than standard and unfavorable (U) when it is worse. For costs, actual below standard is favorable; for revenue, actual above standard is favorable.

### 1.3 Feedforward, concurrent and feedback control

Control can act at three moments in the work cycle.

![[16.4-02-control-types.png|640]]
*Figure 2. Feedforward acts on inputs, concurrent control on the process, feedback on outputs. Standard management teaching (Robbins and Coulter).*

| Type | Also called | Acts | Example in engineering | Strength | Weakness |
|---|---|---|---|---|---|
| **Feedforward** | Preventive, steering | Before work begins | Incoming inspection of castings, qualified-supplier lists, pre-start checklist, design review | Prevents the problem | Needs good prediction and information |
| **Concurrent** | Real-time, screening | During the work | Supervisor on the floor, in-process gaging, safety observation, operator checks | Corrects before the output is finished | Needs an observer and fast response |
| **Feedback** | Post-action | After the work | Final inspection, monthly variance report, post-project review, customer complaints | Easy and cheap; tells how it went | The damage is already done |

*(Robbins & Coulter, chapter on controlling)*

> [!tip] Quick fact
> - **Feedforward** = before; **concurrent** = during; **feedback** = after. The most common type in organizations is **feedback**; the most desirable is **feedforward**, because it prevents the deviation.
> - **Concurrent control** is the type used when a manager walks the shop: also called direct supervision or "management by walking around".
> - A **thermostat** is a feedback control loop in engineering terms (sensing output, correcting input). In management language, the phrase "feedback control" means the correction comes after the work is done.

> [!question] Theory check
> Control-engineering textbooks (see Control Engineering in the board list) use "feedforward" for a loop that measures a disturbance and corrects before it affects the output, and "feedback" for a loop that senses the output. Management texts use the same words by time of action: before, during, after. The two meanings agree in spirit; use the management meaning in a management question.

### 1.4 Characteristics of effective control

| Characteristic | Meaning |
|---|---|
| **Accuracy** | Data are correct and complete |
| **Timeliness** | Information arrives while action is still possible |
| **Economy** | The cost of the control is less than its benefit |
| **Flexibility** | The system adapts when plans change |
| **Understandability** | Those who act on it can read it |
| **Reasonable criteria** | Standards are achievable |
| **Strategic placement** | Controls sit at critical points |
| **Emphasis on exception** | Only significant deviations are reported |
| **Multiple criteria** | More than one measure, to avoid gaming |
| **Corrective action** | The report indicates what to change |

*(Robbins & Coulter, chapter on controlling; Morse & Babcock)*

Control consumes time and money, so a control point is justified only where a deviation would cost more than checking for it. Too much control produces **dysfunctional behavior**: workers concentrate on what is measured and neglect what is not.

### 1.5 Balanced Scorecard and key performance indicators

A **key performance indicator (KPI)** is a quantified measure that tracks progress toward an objective: on-time delivery rate, scrap percentage, cost per unit, defects per million, safety incidents per million man-hours.

> [!info] Balanced Scorecard
> The **Balanced Scorecard** (Kaplan and Norton, 1992) is a performance system that measures an organization from four perspectives instead of financial results alone: **financial**, **customer**, **internal business process**, and **learning and growth**. Each perspective has objectives, KPIs, targets and initiatives linked to the strategy.
>
> The financial measures are lagging indicators (results); the other three are leading indicators (drivers of future results).
>
> *(Robbins & Coulter, chapter on controlling)*

![[16.4-04-balanced-scorecard.png|600]]
*Figure 3. The four perspectives of the Balanced Scorecard around the vision and strategy. Kaplan and Norton (1992), as taught in Robbins and Coulter.*

| Perspective | Question it answers | Sample KPIs for an engineering firm |
|---|---|---|
| Financial | How do we look to shareholders? | Return on investment, cost per unit, revenue growth |
| Customer | How do customers see us? | On-time delivery, customer satisfaction, warranty claims |
| Internal process | What must we excel at? | Cycle time, defect rate, equipment downtime |
| Learning and growth | Can we continue to improve? | Training hours, employee turnover, new patents or designs |

> [!tip] Quick fact
> Order that boards use: **financial, customer, internal process, learning and growth**. The scorecard is **balanced** because it adds non-financial measures to the financial ones.

---

## 2. Budgets and variance analysis

### 2.1 Budgets as control tools

A **budget** is a numerical plan for a period, expressed in money, hours or units. It is both a planning tool (it fixes the standard) and the commonest control tool (actual results are compared with it).

| Budget | What it fixes | Note |
|---|---|---|
| **Operating (master) budget** | Revenue, expenses, profit for the year | Built from sales forecast downward |
| **Cash budget** | Expected receipts and payments by period | Shows liquidity needs |
| **Capital budget** | Spending on long-term assets (plant, equipment) | Evaluated by the methods of [[Evaluating Engineering Alternatives]] |
| **Static (fixed) budget** | Costs for one planned activity level | Not adjusted after the period starts |
| **Flexible (variable) budget** | Costs at the activity level actually reached | Splits fixed and variable cost |
| **Zero-based budget** | Every item justified from zero each period | Not rolled forward from last year |
| **Project budget** | Cost of each work package over time | Becomes the cost baseline of earned value (Section 8) |

*(Robbins & Coulter, chapter on controlling; Morse & Babcock)*

> [!tip] Quick fact
> - A **flexible budget** is the correct yardstick for judging cost control when actual volume differs from plan.
> - A **zero-based budget** starts every item at zero and requires justification: the opposite of an incremental budget.
> - A **variance** is **actual minus standard** in cost work. A positive cost variance is unfavorable.[^variance-sign]

### 2.2 Static and flexible budgets

A static budget compared with actual cost mixes two causes: the plant made more or fewer units than planned (a **volume** effect), and it spent more or less per unit (a **spending** or efficiency effect). The flexible budget removes the volume effect by restating the budget at the actual output.

> [!example] Worked Example 1. Static against flexible budget
> A budget allows direct material of PHP 20 per unit for a planned 10,000 units, PHP 200,000 in all. The plant actually produces 11,000 units and spends PHP 232,000 on direct material. Is material cost under control?
>
> **Basis.** Direct material is a variable cost. Numbers are illustrative.
>
> **Static budget variance**
>
> $232{,}000-200{,}000=32{,}000\ \text{PHP}$ unfavorable (it looks bad)
>
> **Flexible budget at actual output**
>
> $20\ \text{PHP/unit}\times11{,}000\ \text{units}=220{,}000\ \text{PHP}$
>
> **Volume variance** (flexible minus static)
>
> $220{,}000-200{,}000=20{,}000\ \text{PHP}$ (caused by making more units, not a control failure)
>
> **Spending variance** (actual minus flexible)
>
> $232{,}000-220{,}000=12{,}000\ \text{PHP}$ unfavorable
>
> > [!success] Answer
> > Of the PHP 32,000 static variance, **PHP 20,000** is explained by the higher volume and **PHP 12,000** is a true overspend of 5.5 % against the flexible budget. Only the PHP 12,000 calls for corrective action.

![[16.4-03-flexible-budget.png|520]]
*Figure 4. Static budget, flexible budget and actual cost for Worked Example 1. Data of the example.*

### 2.3 Price and quantity variances

A flexible-budget spending variance can be split further to find the cause. For direct material, the **price variance** isolates the effect of paying a different price per unit of material, and the **quantity (usage) variance** isolates the effect of using more or less material than the standard allows.

> [!info] Price and quantity (usage) variances
> $$\text{Price variance}=(P_a-P_s)\,Q_a \qquad \text{Quantity variance}=(Q_a-Q_s)\,P_s$$
>
> $P_a,P_s$: actual and standard price per unit of material; $Q_a$: actual quantity used; $Q_s$: standard quantity allowed for the **actual output** ($Q_s$ = standard quantity per unit times units produced). Positive results are unfavorable. The two sum to the total flexible-budget spending variance.
>
> *(Robbins & Coulter, chapter on controlling; standard cost accounting practice)*

> [!example] Worked Example 2. Material price and quantity variances
> The standard for one unit of a product is 2 kg of material at PHP 45 per kg. In a month the plant makes 11,000 units, uses 22,800 kg, and pays PHP 46.50 per kg. Find the price and quantity variances.
>
> **Basis.** Standard quantity is set for actual output. Numbers are illustrative.
>
> **Standard quantity allowed**
>
> $Q_s=2\ \text{kg/unit}\times11{,}000\ \text{units}=22{,}000\ \text{kg}$
>
> **Price variance**
>
> $(46.50-45.00)\ \text{PHP/kg}\times22{,}800\ \text{kg}=34{,}200\ \text{PHP}$ U
>
> **Quantity variance**
>
> $(22{,}800-22{,}000)\ \text{kg}\times45\ \text{PHP/kg}=36{,}000\ \text{PHP}$ U
>
> **Check against total**
>
> Actual cost $22{,}800\times46.50=1{,}060{,}200$ PHP; flexible budget $22{,}000\times45=990{,}000$ PHP; difference $70{,}200$ PHP $=34{,}200+36{,}000$.
>
> > [!success] Answer
> > Price variance **PHP 34,200 U**; quantity variance **PHP 36,000 U**; total **PHP 70,200 U**. The purchasing department owns the price variance; the production department owns the usage variance.

### 2.4 Statistical control limits

Where a process produces a measurable characteristic (a shaft diameter, a fill weight), the standard is a band around the average, and the **control chart** is the instrument of feedback and concurrent control. Control limits sit at three standard deviations of the sample mean on each side of the center line; a point outside the limits, or a systematic run inside, signals an **assignable cause** that needs action. Variation inside the limits is **common cause** variation and should not be chased.

For sample means from samples of size $n$, the limits can be built from the average sample range $\bar R$ with a tabulated factor $A_2$:

$$\text{UCL}=\bar{\bar X}+A_2\bar R \qquad \text{LCL}=\bar{\bar X}-A_2\bar R$$

> [!example] Worked Example 3. Control limits for sample means
> A shaft diameter is sampled in groups of $n=5$. The grand mean of the sample means is $\bar{\bar X}=50.00$ mm and the average sample range is $\bar R=2.4$ mm. For $n=5$ the factor is $A_2=0.577$. Find the limits.
>
> **Basis.** $A_2$ is the tabulated factor for subgroup size 5 (it equals $3/(d_2\sqrt n)$ with $d_2=2.326$).
>
> **Upper control limit**
>
> $\text{UCL}=50.00+0.577\times2.4=51.385\ \text{mm}$
>
> **Lower control limit**
>
> $\text{LCL}=50.00-0.577\times2.4=48.615\ \text{mm}$
>
> > [!success] Answer
> > $\text{UCL}=51.385$ mm and $\text{LCL}=48.615$ mm. A sample mean of 51.6 mm falls outside the band and calls for investigation. The full treatment of control charts and process capability is in [[Managing Engineering Operations and Innovation]].

*(Robbins & Coulter, chapter on controlling; Heizer & Render, chapter on statistical process control)*

---
## 3. The project framework

### 3.1 What a project is

> [!info] Project
> A **project** is a temporary endeavor undertaken to create a unique product, service or result. It has a definite **beginning and end**, a **specific objective**, limited **resources**, and is **unique** (not routine). Routine, repetitive work (running a production line) is an **operation**, not a project.
>
> *(PMBOK Guide, introduction; Morse & Babcock, chapter on project management)*

A project is constrained by scope, time and cost, with quality as the result of balancing them. The **triple constraint** (scope, time, cost) means a change in one pushes at least one of the others. **Project management** is the application of knowledge, skills, tools and techniques to project activities to meet the project requirements.

> [!tip] Quick fact
> - Project: **temporary and unique**. Operation: **ongoing and repetitive**.
> - Triple constraint: **scope, time, cost**. Compressing time without cutting scope raises cost.
> - The **project manager** is responsible for the result; the **sponsor** funds it and removes obstacles; **stakeholders** are everyone affected by it.

### 3.2 Life cycle and process groups

Two ideas are often mixed up. The **project life cycle** is the sequence of **phases** a project passes through in time. The **process groups** are the five kinds of management work that appear in every phase.

![[16.4-05-life-cycle.png|620]]
*Figure 5. Typical cost and staffing curve with the falling ability to change scope; below, the five process groups against time. PMBOK Guide, project life cycle and process groups (illustrative shapes).*

The generic life cycle has four phases: **initiating** (start, feasibility, charter), **planning** (organizing and preparing), **executing** (carrying out the work) and **closing** (finish and hand over). Cost and staffing start low, peak during execution, and fall at closing. The ability of stakeholders to change scope and cost is greatest at the start and falls steadily; the cost of a change rises. This is the reason planning effort is spent early.

| Process group | Purpose | Typical outputs |
|---|---|---|
| **Initiating** | Define the project and authorize it | Project charter, stakeholder register |
| **Planning** | Establish scope, objectives, course of action | Scope statement, WBS, schedule, budget, risk plan |
| **Executing** | Complete the work in the plan | Deliverables, work performance data |
| **Monitoring and controlling** | Track, review and regulate progress; manage change | Variance reports, change requests, forecasts |
| **Closing** | Finalize all activity; formal acceptance | Final product acceptance, lessons learned, archived records |

*(PMBOK Guide, process groups)*

> [!tip] Quick fact
> - Five process groups, in this order: **initiating, planning, executing, monitoring and controlling, closing**.
> - **Monitoring and controlling** overlaps all the others and runs from start to finish: it is the control function of Sections 1 and 2 applied to a project.
> - The **project charter** formally authorizes the project and names the project manager.
> - The **scope baseline** is the approved scope statement, WBS and WBS dictionary. Together with the schedule baseline and the cost baseline it forms the **performance measurement baseline** against which variance is measured.

### 3.3 Knowledge areas

The PMBOK Guide (sixth edition) groups project management into ten knowledge areas.[^pmbok-edition]

| # | Knowledge area | Concern |
|---|---|---|
| 1 | **Integration** | Coordinate all parts; change control |
| 2 | **Scope** | Include all the work and only the work required |
| 3 | **Schedule** | Complete on time (WBS to network to critical path) |
| 4 | **Cost** | Complete within the approved budget (estimates, earned value) |
| 5 | **Quality** | Meet the requirements and standards |
| 6 | **Resource** | Team and physical resources |
| 7 | **Communications** | Information flow among stakeholders |
| 8 | **Risk** | Identify, analyze, respond to risk |
| 9 | **Procurement** | Buy goods and services from outside |
| 10 | **Stakeholder** | Identify and engage people affected |

*(PMBOK Guide, knowledge areas)*

Sections 4 to 7 of this pack cover the **schedule** area; Section 8 the **cost** area; Section 9 the **risk** area.

### 3.4 Work breakdown structure

> [!info] Work breakdown structure (WBS)
> A **work breakdown structure** is a hierarchical decomposition of the total scope of the project into smaller components, down to the **work package**: the lowest level, at which cost and duration can be estimated, assigned and controlled. It is **deliverable-oriented**: each level describes things to be produced, in nouns, not tasks to be done.
>
> The **100 % rule**: the WBS must include all the work in the project scope, and the children of any element must account for 100 % of the parent's work, and no more. A **WBS dictionary** describes each element (scope, responsible person, budget, milestones).
>
> *(PMBOK Guide, scope management; Heizer & Render, chapter on project management)*

![[16.4-06-wbs.png|640]]
*Figure 6. WBS of a pump station project to the work-package level. Drawn for this pack after the PMBOK WBS structure.*

The WBS is built before the schedule: the work packages are listed, each is broken into **activities** (the tasks that make the work happen), and the activities are sequenced into the network of Section 4. The WBS fixes **what**; the network fixes **when**. A WBS code (1.1, 1.2, 2.1, ...) is also the key that ties costs to elements, so that the project budget can be rolled up by element for earned value.

> [!tip] Quick fact
> - WBS answers **what** is to be delivered; the schedule answers **when**; the **organization breakdown structure** answers **who**.
> - A **work package** is the lowest WBS level that is managed; an **activity** belongs to the schedule, not the WBS.

### 3.5 Gantt charts and milestones

A **Gantt chart** is a horizontal bar chart: the activities are listed down the left, time runs along the bottom, and each activity is a bar from its start to its finish. Henry Gantt devised it about 1910 to 1915 (Gantt's place in the classical school is in [[Foundations of Engineering Management]]). Planned bars and actual progress are drawn together, so a glance shows what is ahead of or behind plan. A **milestone** is a zero-duration event marking the completion of a key deliverable, drawn as a diamond.

The project that carries Sections 3 to 7 is a small pump station. Its work packages are broken into the eight activities below.

| Activity | Description | Duration, days | Predecessors |
|---|---|---|---|
| A | Site survey | 3 | none |
| B | Excavate | 5 | A |
| C | Place orders | 4 | A |
| D | Pour foundation | 6 | B |
| E | Fabricate piping | 2 | C |
| F | Pump delivery | 4 | C |
| G | Erect piping | 3 | D, E |
| H | Set pumps and test | 5 | F, G |

*(Activity list drawn for this pack; the durations are illustrative.)*

![[16.4-07-gantt-float.png|640]]
*Figure 7. Gantt chart of the pump station on early start dates. Red bars are critical; hatching is total float. Data from the activity table; floats from Worked Example 4.*

> [!note] What the Gantt chart does and does not show
> It shows durations, start and finish dates, and progress, in a form that any reader can understand, which is why it is the standard report to management. By itself it shows the **dependencies** poorly, and it does not say which delay would delay the project. The network diagram of Section 4 supplies that. Most scheduling software draws the Gantt chart from the network.

### 3.6 Project organization

How a project sits in the company (functional, matrix, projectized) sets the project manager's authority; see [[Organizing, Staffing and Leading]]. The **matrix** form shares people between functional and project managers; the **projectized** form gives the project manager full authority.

---

## 4. Network scheduling: the Critical Path Method

### 4.1 Network diagrams

A **network diagram** shows the activities of a project and their dependencies. It answers four questions the Gantt chart cannot: how long the whole project takes, which activities cannot be delayed, how much the others can slip, and what depends on what.

Two drawing conventions exist.

| | **Activity on node (AON)** | **Activity on arrow (AOA)** |
|---|---|---|
| Activity is shown as | A node (box) | An arrow |
| Nodes or arrows show | Boxes joined by arrows that show precedence | Events (circles) at the start and end of each arrow |
| Dummy activities | Not needed | Needed to carry a dependency with no work |
| Used by | Most modern software; PMBOK precedence diagramming | Classical CPM and PERT texts |

*(Heizer & Render, chapter on project management; PMBOK Guide, schedule management)*

A **dummy activity** is a zero-duration, zero-cost arrow used in AOA diagrams for two purposes: to show that an event depends on another without a real task, and to give two parallel activities distinct end events so that each is identified by a unique pair of numbers. Figure 8 shows the standard case: C needs both A and B, but D needs only B.

![[16.4-09-aoa-dummy.png|560]]
*Figure 8. Activity-on-arrow diagram with a dummy activity. Standard construction (Heizer and Render).*

The precedence relations in AON diagrams (PMBOK) are four:

| Relation | Meaning | Common use |
|---|---|---|
| **Finish-to-start (FS)** | The successor starts after the predecessor finishes | The default: pour concrete, then erect |
| **Start-to-start (SS)** | The successor starts after the predecessor starts | Piping design starts once layout starts |
| **Finish-to-finish (FF)** | The successor finishes after the predecessor finishes | Testing finishes after commissioning finishes |
| **Start-to-finish (SF)** | The successor finishes after the predecessor starts | Rare: the old shift ends when the new one begins |

A **lag** delays the successor by a stated time after the relation is satisfied; a **lead** lets it start earlier. The calculations in this pack use finish-to-start only, as the board does.

### 4.2 Forward pass, backward pass, float

CPM assumes one fixed duration $d$ for each activity. For activity $i$:

> [!info] CPM times
> - **Earliest start** $\text{ES}$: the earliest time the activity can begin. For an activity with no predecessor, $\text{ES}=0$; otherwise $\text{ES}=\max(\text{EF of all predecessors})$.
> - **Earliest finish**: $\text{EF}=\text{ES}+d$.
> - The project duration is the largest EF: $T=\max(\text{EF})$.
> - **Latest finish** $\text{LF}$: the latest time the activity can finish without delaying the project. For an activity with no successor, $\text{LF}=T$; otherwise $\text{LF}=\min(\text{LS of all successors})$.
> - **Latest start**: $\text{LS}=\text{LF}-d$.
>
> The **forward pass** (left to right) gives ES and EF; the **backward pass** (right to left) gives LF and LS.
>
> *(Heizer & Render, chapter on project management; Morse & Babcock)*

> [!info] Float (slack)
> **Total float** (total slack) is the amount an activity can be delayed without delaying the project end date: $\text{TF}=\text{LS}-\text{ES}=\text{LF}-\text{EF}$.
>
> **Free float** is the amount an activity can be delayed without delaying the **earliest start of any successor**: $\text{FF}=\min(\text{ES of successors})-\text{EF}$.
>
> The **critical path** is the path of activities with **zero** total float; it is the **longest** path through the network and fixes the project duration. A project can have more than one critical path.
>
> *(PMBOK Guide, schedule management)*

### 4.3 Worked example

> [!example] Worked Example 4. CPM analysis of the pump station
> Using the activity table of Section 3.5, find the project duration, the earliest and latest times of every activity, the total and free float, and the critical path.
>
> **Basis.** Finish-to-start relations only. Times in working days from project start (time 0).
>
> **Forward pass** (ES is the largest EF among predecessors)
>
> $A$: $\text{ES}=0$, $\text{EF}=0+3=3$
>
> $B$: $\text{ES}=3$, $\text{EF}=3+5=8$. $C$: $\text{ES}=3$, $\text{EF}=3+4=7$
>
> $D$: $\text{ES}=\text{EF}_B=8$, $\text{EF}=8+6=14$
>
> $E$: $\text{ES}=\text{EF}_C=7$, $\text{EF}=7+2=9$. $F$: $\text{ES}=7$, $\text{EF}=7+4=11$
>
> $G$: $\text{ES}=\max(14,9)=14$, $\text{EF}=14+3=17$
>
> $H$: $\text{ES}=\max(11,17)=17$, $\text{EF}=17+5=22$
>
> Project duration $T=22$ days.
>
> **Backward pass** (LF is the smallest LS among successors)
>
> $H$: $\text{LF}=22$, $\text{LS}=22-5=17$
>
> $G$: $\text{LF}=\text{LS}_H=17$, $\text{LS}=17-3=14$
>
> $F$: $\text{LF}=17$, $\text{LS}=17-4=13$
>
> $E$: $\text{LF}=\text{LS}_G=14$, $\text{LS}=14-2=12$. $D$: $\text{LF}=14$, $\text{LS}=14-6=8$
>
> $C$: $\text{LF}=\min(12,13)=12$, $\text{LS}=12-4=8$
>
> $B$: $\text{LF}=\text{LS}_D=8$, $\text{LS}=8-5=3$
>
> $A$: $\text{LF}=\min(3,8)=3$, $\text{LS}=3-3=0$
>
> **Float.** $\text{TF}=\text{LS}-\text{ES}$; $\text{FF}=\min(\text{ES of successors})-\text{EF}$.
>
> | Activity | $d$ | ES | EF | LS | LF | TF | FF |
> |---|---|---|---|---|---|---|---|
> | A | 3 | 0 | 3 | 0 | 3 | 0 | 0 |
> | B | 5 | 3 | 8 | 3 | 8 | 0 | 0 |
> | C | 4 | 3 | 7 | 8 | 12 | 5 | 0 |
> | D | 6 | 8 | 14 | 8 | 14 | 0 | 0 |
> | E | 2 | 7 | 9 | 12 | 14 | 5 | 5 |
> | F | 4 | 7 | 11 | 13 | 17 | 6 | 6 |
> | G | 3 | 14 | 17 | 14 | 17 | 0 | 0 |
> | H | 5 | 17 | 22 | 17 | 22 | 0 | 0 |
>
> Free float of C: its successors E and F both start at 7 = $\text{EF}_C$, so $\text{FF}_C=7-7=0$ although $\text{TF}_C=5$. Free float of E: its only successor G starts at 14, so $\text{FF}_E=14-9=5$.
>
> > [!success] Answer
> > Project duration **22 days**. Critical path **A-B-D-G-H** ($3+5+6+3+5=22$), with zero float on every critical activity. Non-critical: C (TF 5), E (TF 5), F (TF 6). The path A-C-E-G-H takes 17 days; A-C-F-H takes 16.

![[16.4-08-cpm-network.png|660]]
*Figure 9. Activity-on-node network of Worked Example 4. Top row of each node: ES and EF; bottom row: LS and LF. Red marks the critical path. Computed for this pack.*

### 4.4 Types of float

![[16.4-10-float-types.png|620]]
*Figure 10. Total float and free float of activity C. Any delay of C pushes E and F later, because C has no free float. Data of Worked Example 4.*

Total float belongs to the **path**, not to the activity alone: if C is delayed by 3 days (inside its 5 days of total float), the float of E and F falls by 3 each, because their earliest starts move. Free float is the part of the total float that can be used without touching any successor. A third quantity, **independent float**, is the float left when predecessors finish as late as possible and successors start as early as possible: $\text{IF}=\max\bigl(0,\ \min(\text{ES of successors})-\max(\text{LF of predecessors})-d\bigr)$. The ordering is $\text{IF}\le\text{FF}\le\text{TF}$.

> [!tip] Quick fact
> - **Critical path** = longest path = zero total float; a delay of one day on it delays the project one day.
> - **Total float** = LS - ES = LF - EF. **Free float** = (smallest successor ES) - EF.
> - Forward pass uses **maximum** (wait for the slowest predecessor). Backward pass uses **minimum** (the earliest successor start dictates).

> [!question] Theory check
> **Slack and float.** In classical PERT, **slack** is defined for an **event**: $\text{slack}=T_L-T_E$ (latest allowable event time minus earliest expected time). In CPM and PMBOK, **float** is defined for an **activity**. Many texts and boards use "slack" and "float" interchangeably for the activity's total float. When a question says "slack of an activity", compute total float.

### 4.5 Using the network to manage the project

A delay on a critical activity delays the project; a delay on a non-critical activity is acceptable up to its float. Responses to a late critical activity are more resources (Section 6), overlapping activities (fast tracking) or resequencing. At each status date actual dates are entered, remaining durations re-estimated, and both passes rerun. The critical path can move, so **near-critical** paths (a few days of float) also need watching.

---

## 5. PERT: three-time estimates and probability

### 5.1 The three-time estimate

CPM assumes the time of each activity is known. In research, development and first-of-a-kind construction the time is uncertain. **PERT** (Program Evaluation and Review Technique) was developed in 1958 for the U.S. Navy's Polaris missile program; CPM was developed at about the same time (1957 to 1959) in the chemical industry. The two methods have merged in practice, but the board keeps the distinction: PERT treats time as **random** (three estimates per activity), CPM as **deterministic** (one estimate, with a time-cost relation).

> [!info] PERT time estimates
> For each activity, three durations are estimated:
>
> - **Optimistic time** $a$: the shortest time, if everything goes well (about 1 chance in 100 of being beaten).
> - **Most likely time** $m$: the mode, the time that occurs most often.
> - **Pessimistic time** $b$: the longest time, if everything that can go wrong does (about 1 chance in 100 of being exceeded).
>
> With the duration assumed to follow a **beta distribution**, the expected time and the variance are
>
> $$t_e=\frac{a+4m+b}{6}\qquad \sigma^2=\left(\frac{b-a}{6}\right)^2$$
>
> *(Heizer & Render, chapter on project management; Morse & Babcock)*

The expected time $t_e$ is a weighted mean in which the most likely time has four times the weight of each extreme. The standard deviation $\sigma=(b-a)/6$ treats the range $a$ to $b$ as six standard deviations, which is exact for a normal curve covering 99.7 % and a good approximation for the beta. If the distribution is skewed to the right ($b-m>m-a$), $t_e>m$.

![[16.4-11-pert-beta.png|520]]
*Figure 11. Beta distribution for activity D with a = 4, m = 6, b = 10 days: mode 6, mean 6.33. Computed for this pack.*

### 5.2 Project time and probability

For the project:

- The **expected project duration** $T_E$ is found by running the CPM passes with $t_e$ as the activity times; the critical path is the longest path in $t_e$.
- The **variance of the project** is the **sum of the variances of the activities on the critical path** (activity times are assumed independent): $\sigma_T^2=\sum\sigma^2_{\text{critical}}$.
- By the central limit theorem, the project duration is taken as approximately **normal** with mean $T_E$ and standard deviation $\sigma_T$.
- The probability that the project is done by the date $D$ is $P(T\le D)=\Phi(z)$ with $z=(D-T_E)/\sigma_T$.

> [!example] Worked Example 5. Expected duration and probability of meeting a date
> The pump station network of Section 3.5 is re-estimated with three times for each activity (days):
>
> | Activity | a | m | b | Predecessors |
> |---|---|---|---|---|
> | A | 2 | 3 | 4 | none |
> | B | 3 | 5 | 7 | A |
> | C | 2 | 4 | 6 | A |
> | D | 4 | 6 | 10 | B |
> | E | 1 | 2 | 3 | C |
> | F | 2 | 4 | 8 | C |
> | G | 2 | 3 | 4 | D, E |
> | H | 3 | 5 | 7 | F, G |
>
> (a) Find the expected project duration and the critical path. (b) Find the probability of finishing within 24 days. (c) Find the probability of finishing within 22 days. (d) By what day is there a 95 % chance of completion?
>
> **Basis.** Beta approximation; activity times independent; only the critical path contributes to the project variance; normal approximation for the project duration.
>
> **Expected times and variances.** $t_e=(a+4m+b)/6$; $\sigma^2=((b-a)/6)^2$.
>
> | Activity | $t_e$, days | $\sigma^2$, days$^2$ |
> |---|---|---|
> | A | $(2+12+4)/6=3.00$ | $(2/6)^2=0.111$ |
> | B | $(3+20+7)/6=5.00$ | $(4/6)^2=0.444$ |
> | C | $(2+16+6)/6=4.00$ | $(4/6)^2=0.444$ |
> | D | $(4+24+10)/6=6.33$ | $(6/6)^2=1.000$ |
> | E | $(1+8+3)/6=2.00$ | $(2/6)^2=0.111$ |
> | F | $(2+16+8)/6=4.33$ | $(6/6)^2=1.000$ |
> | G | $(2+12+4)/6=3.00$ | $(2/6)^2=0.111$ |
> | H | $(3+20+7)/6=5.00$ | $(4/6)^2=0.444$ |
>
> **(a) Critical path** (forward pass with $t_e$). Path A-B-D-G-H: $3.00+5.00+6.33+3.00+5.00=22.33$ days. Path A-C-E-G-H: $3+4+2+3+5=17.00$ days. Path A-C-F-H: $3+4+4.33+5=16.33$ days. The longest is A-B-D-G-H, so $T_E=22.33$ days.
>
> **Variance of the critical path**
>
> $\sigma_T^2=0.111+0.444+1.000+0.111+0.444=2.111\ \text{days}^2$
>
> $\sigma_T=\sqrt{2.111}=1.453\ \text{days}$
>
> **(b) Probability by day 24**
>
> $z=\dfrac{24-22.33}{1.453}=1.15$
>
> | $z$ | $\Phi(z)$ |
> |---|---|
> | 1.10 | 0.8643 |
> | **1.15** | **0.8749** |
> | 1.20 | 0.8849 |
>
> $P(T\le24)=0.875$
>
> **(c) Probability by day 22**
>
> $z=\dfrac{22-22.33}{1.453}=-0.23$, so $P(T\le22)=\Phi(-0.23)=0.409$
>
> **(d) 95 % completion date**
>
> $z_{0.95}=1.645$, so $D=22.33+1.645\times1.453=24.72$ days
>
> > [!success] Answer
> > (a) $T_E=\mathbf{22.33}$ days on critical path A-B-D-G-H. (b) **87.5 %** by day 24. (c) **40.9 %** by day 22 (a date equal to the expected time is met with a bit less than even odds, because $T_E=22.33>22$). (d) **About 24.7 days**, so quote 25 days for 95 % confidence.

![[16.4-12-pert-normal.png|560]]
*Figure 12. Normal approximation of the project duration for Worked Example 5; the shaded area is the probability of finishing by day 24. Computed for this pack.*

> [!tip] Quick fact
> - $t_e=(a+4m+b)/6$ and $\sigma=(b-a)/6$: memorize both, along with the 6.
> - The probability of finishing at the expected time $T_E$ is **50 %** ($z=0$).
> - Common $z$ values: 90 % = 1.28; 95 % = 1.645; 97.5 % = 1.96; 99 % = 2.33.
> - Add **variances** along the path, never standard deviations.

### 5.3 Limits of PERT

- The project time uses **only the critical path**. A near-critical path with a large variance can in fact be the longer one. The expected project duration from PERT is therefore **optimistic**: it is the lowest possible mean of the maximum of several random path lengths (the "merge-event bias"). The estimated probability is correspondingly a little too high.
- The three-time estimates are judgments. The formulas assume the beta shape and that $b-a$ spans six standard deviations; neither is exact.

In the example the nearest other path (17.00 days, variance 1.222) is more than 5 days shorter than the critical path, and its probability of exceeding 24 days is effectively zero, so the single-path result stands.

---
## 6. Time-cost trade-off: crashing

### 6.1 Normal and crash points

Every activity has a **normal time** with a **normal cost**, the cheapest way to do it, and a **crash time** with a **crash cost**, the shortest time that can be reached by adding crews, overtime or faster equipment. CPM assumes the relation between the two points is a straight line, so the extra cost of each day saved is constant.

> [!info] Cost slope
> The **cost slope** is the extra direct cost of shortening an activity by one time unit:
>
> $$\text{cost slope}=\frac{C_{\text{crash}}-C_{\text{normal}}}{t_{\text{normal}}-t_{\text{crash}}}$$
>
> Units: PHP per day. An activity cannot be shortened below its crash time.
>
> *(Heizer & Render, chapter on project management; Morse & Babcock)*

![[16.4-13-crash-activity.png|480]]
*Figure 13. Linear time-cost relation for one activity (activity B of Worked Example 6). Data of the example.*

Project cost has two parts. **Direct cost** (labor, materials, equipment) rises as the project is shortened. **Indirect cost** (supervision, site overhead, rent, and penalties or lost revenue for lateness) falls as it is shortened. The total has a minimum at the **optimum duration**.

> [!tip] Quick fact
> - **Crashing** adds resources to critical activities to shorten the project; it raises direct cost. **Fast tracking** overlaps activities that were sequential; it raises risk, not necessarily direct cost. Both are schedule compression (PMBOK).
> - Only **critical** activities shorten the project. Crashing a non-critical activity wastes money.
> - Crash the critical activity with the **lowest cost slope** first.
> - Stop when the next day costs more than it saves in indirect cost, or when the project cannot be shortened further.

### 6.2 Procedure

1. Compute the normal-time critical path and duration.
2. Compute the cost slope of every activity and the maximum days each can be shortened.
3. Among the critical activities that can still be shortened, shorten the one with the lowest slope by one day (or by as many days as keeps the same path critical).
4. Recompute the network. If a second path has become critical, the next step must shorten **both** paths: either one activity common to both, or one activity on each (the cost is the sum of the two slopes).
5. Repeat until the target duration is reached, or the slope exceeds the indirect cost saved per day, or no critical activity can be shortened.

> [!example] Worked Example 6. Least-cost schedule
> A project has six activities. Durations in days, direct costs in PHP thousand.
>
> | Activity | Predecessors | Normal days | Crash days | Normal cost | Crash cost | Slope, PHP thousand/day | Days available |
> |---|---|---|---|---|---|---|---|
> | A | none | 4 | 2 | 100 | 160 | 30 | 2 |
> | B | A | 6 | 4 | 200 | 320 | 60 | 2 |
> | C | A | 5 | 3 | 150 | 210 | 30 | 2 |
> | D | B | 7 | 5 | 300 | 400 | 50 | 2 |
> | E | C | 4 | 3 | 120 | 180 | 60 | 1 |
> | F | D, E | 3 | 2 | 90 | 150 | 60 | 1 |
>
> Indirect cost is PHP 40 thousand per day. Find the minimum-cost duration.
>
> **Basis.** Linear cost slopes; integer days. Slope, for example $B$: $(320-200)/(6-4)=60$.
>
> **Normal schedule.** Path A-B-D-F: $4+6+7+3=20$ days. Path A-C-E-F: $4+5+4+3=16$ days. Critical path A-B-D-F. Normal direct cost $100+200+150+300+120+90=960$.
>
> **Stepwise crashing**
>
> | Step | Action | Slope | Duration, days | Direct cost | Critical path after |
> |---|---|---|---|---|---|
> | 0 | Normal | | 20 | 960 | A-B-D-F |
> | 1-2 | Crash A by 2 d | 30 each | 18 | $960+2\times30=1020$ | A-B-D-F (18); A-C-E-F is 14 |
> | 3-4 | Crash D by 2 d | 50 each | 16 | $1020+2\times50=1120$ | A-B-D-F (16) |
> | 5 | Crash B by 1 d | 60 | 15 | 1180 | A-B-D-F (15) |
> | 6 | Crash B by 1 d (limit) | 60 | 14 | 1240 | A-B-D-F and A-C-E-F both 14 |
> | 7 | Crash F by 1 d (on both paths) | 60 | 13 | 1300 | both 13 |
>
> At step 7 the only way to reach 13 days is a common activity (F); crashing B again is not possible. Duration 13 days is the shortest possible. A search over every combination of integer crash times confirms that these are the least-cost direct costs at each duration.
>
> **Total cost.** Indirect cost $=40\,T$.
>
> | $T$, days | Direct | Indirect | Total |
> |---|---|---|---|
> | 20 | 960 | 800 | 1760 |
> | 19 | 990 | 760 | 1750 |
> | **18** | **1020** | **720** | **1740** |
> | 17 | 1070 | 680 | 1750 |
> | 16 | 1120 | 640 | 1760 |
> | 15 | 1180 | 600 | 1780 |
> | 14 | 1240 | 560 | 1800 |
> | 13 | 1300 | 520 | 1820 |
>
> > [!success] Answer
> > The least-cost schedule is **18 days**, with A crashed to 2 days and everything else at normal time, at a total cost of **PHP 1,740 thousand** (direct 1,020 plus indirect 720). The rule gives the same result: A's slope (30) is below the indirect saving of 40 per day, so it pays; D's slope (50) is above 40, so D stays at normal time. The shortest possible duration is 13 days, at PHP 1,820 thousand total.

![[16.4-14-crash-total-cost.png|600]]
*Figure 14. Direct, indirect and total cost against duration for Worked Example 6. Computed for this pack.*

---

## 7. Resource allocation: leveling and smoothing

A schedule built on early start dates often calls for uneven resource use: many workers one week, few the next. Uneven demand means hiring and releasing crews, idle time, and a peak that may exceed what is available. Two adjustments exist.

- **Resource smoothing** (also called resource leveling in many texts): shift non-critical activities **within their float** to flatten the demand curve. The project end date does not change, and the critical path does not change.
- **Resource leveling** (PMBOK sense): adjust start and finish dates to a **resource limit**, even if the critical path changes. The project end date may be **extended**.

A **resource histogram** plots the resource needed on each day. Two figures of merit are the **peak** and the **peak-to-average ratio**.[^leveling-terms]

> [!example] Worked Example 7. Smoothing the pump station crew
> The activities of Worked Example 4 need workers per day as follows: A 2, B 3, C 2, D 4, E 3, F 2, G 3, H 3. Build the histogram on early start dates and reduce the peak by moving non-critical activities within their float.
>
> **Basis.** Each activity uses its stated crew on every day it is working. Early start dates and floats from Worked Example 4.
>
> **Early-start histogram.** Add the crews of all activities working each day. Peak on day 9: D (4) + E (3) + F (2) $=9$ workers. Total labor $=91$ worker-days over 22 days, an average of $91/22=4.14$ workers, so the peak-to-average ratio is $9/4.14=2.18$.
>
> **Adjustment.** Candidates are the non-critical activities that overlap on the peak day: E (float 5) and F (float 6). Delaying F by 6 days (its total float) moves it from days 8 to 11 to days 14 to 17. The critical path is untouched.
>
> **New histogram.** Day 9: D (4) + E (3) $=7$ workers. Day 14: D (4) + F (2) $=6$; days 15 to 17: G (3) + F (2) $=5$. The new peak is 7 workers, ratio $7/4.14=1.69$.
>
> > [!success] Answer
> > Delaying F by its 6 days of float reduces the peak from **9 to 7 workers** and the peak-to-average ratio from **2.18 to 1.69**, with the project still finished in **22 days**. Total labor stays at 91 worker-days. The sum of squared daily demand falls from 449 to 417. F now has no float and has become critical in the new schedule. If only 7 workers were available, this schedule is feasible without extending the project.

![[16.4-15-resource-leveling.png|640]]
*Figure 15. Resource histograms before and after delaying F by 6 days. Computed for this pack from the data of Worked Examples 4 and 7.*

> [!tip] Quick fact
> - Smoothing and leveling work on **float**. A critical activity cannot be moved without moving the end date.
> - Moving an activity by its **total float** uses up the float of the whole path; move it by less to keep a margin.

*(PMBOK Guide, schedule and resource management; Heizer & Render, chapter on project management)*

---

## 8. Earned value management

### 8.1 The three base quantities

Comparing actual cost with budget alone misleads: a project that has spent less than planned may be behind schedule, not efficient. **Earned value management (EVM)** puts cost and schedule on the same money scale. It was developed in U.S. defense contracting in the 1960s and is the PMBOK method of cost and schedule control.

> [!info] Earned value quantities
> - **Budget at completion (BAC)**: the total planned budget of the project.
> - **Planned value (PV)** (formerly BCWS): the budgeted cost of the work **scheduled** to be done by the status date.
> - **Earned value (EV)** (formerly BCWP): the budgeted cost of the work **actually done** by the status date: $\text{EV}=\text{percent complete}\times\text{BAC}$.
> - **Actual cost (AC)** (formerly ACWP): the cost actually incurred for the work done by the status date.
>
> *(PMBOK Guide, cost management)*

### 8.2 Variances and indices

| Measure | Formula | Meaning |
|---|---|---|
| **Cost variance** CV | $\text{EV}-\text{AC}$ | Negative = over budget |
| **Schedule variance** SV | $\text{EV}-\text{PV}$ | Negative = behind schedule |
| **Cost performance index** CPI | $\text{EV}/\text{AC}$ | Value earned per peso spent; below 1 = over budget |
| **Schedule performance index** SPI | $\text{EV}/\text{PV}$ | Work done per work planned; below 1 = behind |

All four use EV as the first term. CV and SV are in money; the indices are ratios, which makes them comparable between projects. Sign convention: **negative is bad** for both variances in EVM.[^ev-sign]

![[16.4-17-evm-quadrant.png|480]]
*Figure 16. Reading the two indices together: both below 1 means over budget and behind schedule. Standard EVM interpretation (PMBOK Guide, cost management).*

### 8.3 Forecasts at completion

| Quantity | Formula | When to use |
|---|---|---|
| **Estimate at completion** EAC | $\text{BAC}/\text{CPI}$ | The cost performance seen so far continues (typical) |
| EAC | $\text{AC}+(\text{BAC}-\text{EV})$ | The variance so far was a one-off (atypical); the remaining work goes as budgeted |
| EAC | $\text{AC}+\dfrac{\text{BAC}-\text{EV}}{\text{CPI}\times\text{SPI}}$ | Both cost and schedule performance drive the rest |
| **Estimate to complete** ETC | $\text{EAC}-\text{AC}$ | Remaining cost |
| **Variance at completion** VAC | $\text{BAC}-\text{EAC}$ | Negative = forecast overrun |
| **To-complete performance index** TCPI | $\dfrac{\text{BAC}-\text{EV}}{\text{BAC}-\text{AC}}$ | CPI needed on the remaining work to finish on the BAC |
| TCPI (to EAC) | $\dfrac{\text{BAC}-\text{EV}}{\text{EAC}-\text{AC}}$ | CPI needed to finish at a revised EAC |

*(PMBOK Guide, cost management)*

The first EAC form is the default when a question does not say. It follows from assuming that every remaining peso of budgeted work will earn value at the current CPI. A TCPI above about 1.1 means the original budget is practically unreachable.

A rough **time forecast** follows the same logic: the duration estimate is $\text{planned duration}/\text{SPI}$. It is approximate because SPI in money terms loses meaning near the end of a project (earned schedule is the refinement).

### 8.4 Measuring earned value

EV needs a rule for crediting partial work:

| Rule | EV credited | Use |
|---|---|---|
| **0/100** | 0 until finished, then 100 % | Short tasks |
| **50/50** | 50 % at start, 50 % at finish | Medium tasks |
| **Percent complete** | Estimated fraction of the work done | Long, measurable tasks |
| **Weighted milestones** | Fixed share at each milestone | Long, discrete tasks |
| **Units completed** | Units done times budget per unit | Repetitive work |

> [!example] Worked Example 8. Earned value status of the pump station
> A project has BAC PHP 4,800,000 and a planned duration of 12 months. At the end of month 6 the plan called for 55 % of the work to be done. The work actually done is 48 % of the total, and PHP 2,500,000 has been spent.
>
> **Basis.** Status date month 6; percent-complete rule; PHP.
>
> **Base quantities**
>
> $\text{PV}=0.55\times4{,}800{,}000=2{,}640{,}000$ PHP
>
> $\text{EV}=0.48\times4{,}800{,}000=2{,}304{,}000$ PHP
>
> $\text{AC}=2{,}500{,}000$ PHP
>
> **Variances**
>
> $\text{CV}=2{,}304{,}000-2{,}500{,}000=-196{,}000$ PHP
>
> $\text{SV}=2{,}304{,}000-2{,}640{,}000=-336{,}000$ PHP
>
> **Indices**
>
> $\text{CPI}=\dfrac{2{,}304{,}000}{2{,}500{,}000}=0.9216$
>
> $\text{SPI}=\dfrac{2{,}304{,}000}{2{,}640{,}000}=0.8727$
>
> **Forecasts**
>
> $\text{EAC}_1=\dfrac{4{,}800{,}000}{0.9216}=5{,}208{,}333$ PHP, so $\text{ETC}=5{,}208{,}333-2{,}500{,}000=2{,}708{,}333$ PHP and $\text{VAC}=4{,}800{,}000-5{,}208{,}333=-408{,}333$ PHP
>
> $\text{EAC}_2=2{,}500{,}000+(4{,}800{,}000-2{,}304{,}000)=4{,}996{,}000$ PHP, so $\text{ETC}=2{,}496{,}000$ PHP and $\text{VAC}=-196{,}000$ PHP
>
> $\text{EAC}_3=2{,}500{,}000+\dfrac{2{,}496{,}000}{0.9216\times0.8727}=5{,}603{,}299$ PHP, so $\text{ETC}=3{,}103{,}299$ PHP and $\text{VAC}=-803{,}299$ PHP
>
> **To-complete index**
>
> $\text{TCPI}=\dfrac{4{,}800{,}000-2{,}304{,}000}{4{,}800{,}000-2{,}500{,}000}=1.085$
>
> **Time forecast**
>
> $12/0.8727=13.75$ months
>
> > [!success] Answer
> > CV $=-\text{PHP }196{,}000$ (over budget), SV $=-\text{PHP }336{,}000$ (behind schedule), CPI $=0.922$, SPI $=0.873$. If the cost trend continues, EAC is **PHP 5,208,333** (ETC PHP 2,708,333, VAC $-$PHP 408,333). To finish on the BAC the remaining work must earn 1.085 pesos of value per peso spent, against 0.922 achieved so far. The project is about 48 % complete, 55 % planned and 52.1 % of the budget spent.

![[16.4-16-evm-curves.png|620]]
*Figure 17. PV, EV and AC curves with the status-date variances for Worked Example 8. Computed for this pack (curve shapes illustrative; status-date values exact).*

> [!example] Worked Example 9. Earned value from work packages
> At the status date four work packages stand as follows (PHP). Find CV, SV, CPI, SPI and EAC (typical form) for the whole project.
>
> | Work package | Budget | Planned % | Actual % complete | AC |
> |---|---|---|---|---|
> | Foundation | 600,000 | 100 | 100 | 640,000 |
> | Structure | 1,400,000 | 100 | 80 | 1,250,000 |
> | Piping | 1,800,000 | 50 | 40 | 800,000 |
> | Electrical | 1,000,000 | 20 | 10 | 150,000 |
>
> **Basis.** $\text{PV}=\text{budget}\times\text{planned \%}$; $\text{EV}=\text{budget}\times\text{actual \%}$; BAC is the sum of budgets, 4,800,000.
>
> | Work package | PV | EV | AC | CPI | SPI |
> |---|---|---|---|---|---|
> | Foundation | 600,000 | 600,000 | 640,000 | 0.938 | 1.000 |
> | Structure | 1,400,000 | 1,120,000 | 1,250,000 | 0.896 | 0.800 |
> | Piping | 900,000 | 720,000 | 800,000 | 0.900 | 0.800 |
> | Electrical | 200,000 | 100,000 | 150,000 | 0.667 | 0.500 |
> | **Total** | **3,100,000** | **2,540,000** | **2,840,000** | **0.894** | **0.819** |
>
> **Project values**
>
> $\text{CV}=2{,}540{,}000-2{,}840{,}000=-300{,}000$ PHP; $\text{SV}=2{,}540{,}000-3{,}100{,}000=-560{,}000$ PHP
>
> $\text{CPI}=2{,}540{,}000/2{,}840{,}000=0.8944$; $\text{SPI}=2{,}540{,}000/3{,}100{,}000=0.8194$
>
> $\text{EAC}=4{,}800{,}000/0.8944=5{,}366{,}929$ PHP; $\text{VAC}=-566{,}929$ PHP; $\text{ETC}=2{,}526{,}929$ PHP
>
> > [!success] Answer
> > CV $=-$PHP 300,000; SV $=-$PHP 560,000; CPI $=0.894$; SPI $=0.819$; EAC $=$ **PHP 5,366,929**. The electrical package is the weakest (CPI 0.667, SPI 0.5), though the project totals hide it. Project indices are sums of work-package money, never averages of the package indices.

> [!tip] Quick fact
> - EVM formulas all start from **EV**: CV = EV - AC, SV = EV - PV, CPI = EV/AC, SPI = EV/PV.
> - Index **above 1 is good**; variance **above 0 is good**.
> - Default forecast: $\text{EAC}=\text{BAC}/\text{CPI}$. VAC = BAC - EAC. ETC = EAC - AC.
> - EV at 100 % complete equals BAC; at the end of a project PV also equals BAC, so SV always returns to zero even for a late project (a known weakness).

---

## 9. Project risk

### 9.1 The risk process

> [!info] Project risk
> A **risk** is an uncertain event or condition that, if it occurs, has a positive or negative effect on a project objective. Negative risks are **threats**; positive risks are **opportunities**. A risk has a **probability** and an **impact** (consequence).
>
> *(PMBOK Guide, risk management)*

Risk management has six steps: **plan** risk management; **identify** risks (checklists, brainstorming, Delphi, the experience of past projects); **qualitative analysis** (rank by probability and impact); **quantitative analysis** (assign numbers to the largest ones); **plan responses**; **monitor** risks. The record of risks is the **risk register**. Qualitative ranking uses the **probability-impact matrix**: the score is probability times impact, drawn in Figure 18.

![[16.4-18-risk-matrix.png|560]]
*Figure 18. 5 x 5 probability-impact matrix with three risks of Worked Example 10. Scales are illustrative; each organization defines its own. PMBOK Guide, risk management.*

### 9.2 Expected monetary value and responses

> [!info] Expected monetary value (EMV)
> $\text{EMV}=\text{probability}\times\text{impact}$, with impact in money (negative for a threat). The EMV of independent risks adds. The sum sets the **contingency reserve**.
>
> *(PMBOK Guide, risk management; the same expected-value rule is used in [[Decision Making and Planning]])*

> [!example] Worked Example 10. Contingency from the risk register
> Three threats are on the register: late delivery of the turbine (probability 30 %, impact PHP 400,000); poor soil (20 %, PHP 900,000); permit delay (10 %, PHP 250,000). Find each EMV and the contingency reserve.
>
> **Basis.** Risks independent; PHP.
>
> **EMV of each**
>
> $0.30\times400{,}000=120{,}000$ PHP; $0.20\times900{,}000=180{,}000$ PHP; $0.10\times250{,}000=25{,}000$ PHP
>
> **Total**
>
> $120{,}000+180{,}000+25{,}000=325{,}000$ PHP
>
> > [!success] Answer
> > Contingency reserve **PHP 325,000**. The soil risk is the largest contributor (PHP 180,000) even though it is not the most probable. The reserve is a statistical expectation: any single risk, if it occurs, costs its full impact.

| Response | For a threat | For an opportunity |
|---|---|---|
| **Avoid / Exploit** | Remove the cause or change the plan so the threat cannot occur | Make sure the opportunity happens |
| **Transfer / Share** | Shift the impact to a third party (insurance, fixed-price contract, warranty) | Partner with someone better placed to capture it |
| **Mitigate / Enhance** | Reduce probability or impact | Increase probability or impact |
| **Accept** | Do nothing, or hold a contingency reserve | Take it if it comes |

*(PMBOK Guide, risk management)*

> [!tip] Quick fact
> - Four threat responses: **avoid, transfer, mitigate, accept**. Insurance is **transfer**; a fixed-price contract transfers cost risk to the contractor.
> - **Contingency reserve** covers identified risks (the "known unknowns") and sits in the cost baseline; **management reserve** covers unforeseen work (the "unknown unknowns") and sits outside it, under management control.

---

## 10. Self-checks

> [!question]- 1. A supervisor walks the floor and stops a machinist whose tool is running out of tolerance. Which timing of control is this, and what is the weakness of the other two timings?
> > [!success]- Answer
> > **Concurrent control** (during the work). Feedforward needs prediction of problems before they exist; feedback arrives after the part is already scrap.

> [!question]- 2. A static budget shows PHP 32,000 unfavorable on direct material. Output was 10 % above plan. What further information is needed before blaming the department?
> > [!success]- Answer
> > The **flexible budget** at actual output. Only the variance against it measures spending; the rest is a volume effect (Worked Example 1: PHP 20,000 of the PHP 32,000).

> [!question]- 3. An activity has $\text{ES}=6$, $d=4$, $\text{LF}=15$. Its successors have earliest starts of 12 and 14. Find the total float and free float.
> > [!success]- Answer
> > $\text{EF}=10$; $\text{LS}=11$; $\text{TF}=11-6=5$ (or $15-10$). $\text{FF}=\min(12,14)-10=2$. Free float cannot exceed total float.

> [!question]- 4. Why does a PERT estimate that uses only the critical path overstate the probability of meeting a date?
> > [!success]- Answer
> > Other paths can also be late, and a near-critical path with a large variance may exceed the date. The project finishes when the **latest** path finishes, so the chance that all paths finish on time is lower than the critical-path chance alone (merge-event bias).

> [!question]- 5. A project is 3 days late on a critical activity with a cost slope of PHP 5,000 per day to crash and indirect cost of PHP 8,000 per day. Is crashing justified?
> > [!success]- Answer
> > Yes: each day saved costs PHP 5,000 and saves PHP 8,000, a net saving of PHP 3,000 per day, as long as the activity can be crashed and stays critical. Three days save PHP 9,000 net.

> [!question]- 6. EV is PHP 80,000, PV PHP 100,000, AC PHP 90,000. Is the project over budget, behind schedule, both, or neither?
> > [!success]- Answer
> > $\text{CV}=-10{,}000$ and $\text{SV}=-20{,}000$; CPI $=0.889$ and SPI $=0.80$. **Both**: over budget and behind schedule.

> [!question]- 7. Distinguish the WBS from the schedule, and the contingency reserve from the management reserve.
> > [!success]- Answer
> > The WBS lists **what** is to be delivered (scope); the schedule fixes **when**. Contingency covers identified risks and is in the baseline; management reserve covers unidentified risks and is outside it.

> [!question]- 8. An insurance policy is bought against a fire on site. Which risk response?
> > [!success]- Answer
> > **Transfer.** The probability and cause stay with the project; the financial consequence passes to the insurer.

---

## Board-Exam Solving Guide (Under 3 Minutes)

> [!note] What the question bank holds for this lesson
> The question bank filed under this course has no card on controlling, the PMBOK framework, CPM, PERT, crashing or earned value: the few cards tagged Network Scheduling are thermodynamics, fluid and fire-safety items filed there by mistake, and the other bank decks carry no project-scheduling calculation either. The patterns below are therefore built from the standard board treatment of the topic and the worked examples above. Expect term-recognition items (type of control, WBS, critical path, float) and short calculations (float, PERT probability, crashing, earned value).

### Pattern 1. Name the type of control or the step

**Spot it.** The stem describes **when** a check happens (before, during, after work) or names a step (set standards, measure, compare, correct).

**3-Minute Steps.**
1. Before the work starts, preventing the problem: **feedforward**. During: **concurrent**. After: **feedback**.
2. "First step" in control: **set (establish) standards**. Last: **take corrective action**.
3. Four perspectives of the scorecard: **financial, customer, internal process, learning and growth**.
4. Cost standard compared with output at the **actual** volume: **flexible budget**.

**Traps and conventions.** Some texts list three steps (measure, compare, act); count the steps the stem lists. Feedback in control engineering means sensing the output; management uses the same word for after-the-fact action.

**Sanity check.** Feedforward is the only type that prevents the deviation.

### Pattern 2. Cost variance (budget, price, quantity)

**Spot it.** Budget, actual and standard figures; "variance"; materials price per kg and kg used.

**3-Minute Steps.**
1. Variance = actual - standard (cost: positive = unfavorable).
2. Restate the budget at actual output (flexible budget). Volume variance = flexible - static; spending variance = actual - flexible.
3. Price variance = $(P_a-P_s)Q_a$. Quantity variance = $(Q_a-Q_s)P_s$, with $Q_s$ at **actual output**.
4. Check: price + quantity = actual cost - flexible budget cost.

**Traps and conventions.** Using the static budget quantity for $Q_s$; mixing the sign of favorable and unfavorable.

**Sanity check.** Worked Example 2: 34,200 + 36,000 = 70,200.

### Pattern 3. Float, critical path, project duration

**Spot it.** A table of activities, durations and predecessors; "critical path", "float", "slack", "earliest".

**3-Minute Steps.**
1. Forward pass: ES = largest predecessor EF; EF = ES + d.
2. $T$ = largest EF. Backward pass: LF = smallest successor LS; LS = LF - d.
3. TF = LS - ES. Zero-float chain = critical path.
4. FF = smallest successor ES - EF.

**Traps and conventions.** Using the sum of all durations; forgetting that two paths can be critical; confusing slack (event) with float (activity).

**Sanity check.** The critical path duration equals $T$; float never exceeds the difference between $T$ and any path length through the activity.

### Pattern 4. PERT probability

**Spot it.** Optimistic, most likely, pessimistic; "probability of completing within".

**3-Minute Steps.**
1. $t_e=(a+4m+b)/6$ and $\sigma^2=((b-a)/6)^2$ for each activity.
2. Longest path in $t_e$ = critical path; $T_E$ = its length.
3. $\sigma_T^2$ = sum of critical-path variances; take the square root last.
4. $z=(D-T_E)/\sigma_T$; read $\Phi(z)$.
5. For a target probability, $D=T_E+z\sigma_T$.

**Traps and conventions.** Adding standard deviations instead of variances; using the variance of non-critical activities; using $\sigma=(b-a)/6$ with $a$ and $b$ swapped; looking up $1-\Phi$.

**Sanity check.** $D=T_E$ gives 50 %; one standard deviation above gives 84 %; two give 97.7 %.

### Pattern 5. Crashing and least cost

**Spot it.** Normal and crash times and costs; indirect cost per day; "shortest", "least cost".

**3-Minute Steps.**
1. Slope = (crash cost - normal cost)/(normal time - crash time) for every activity.
2. Find the critical path; crash its cheapest activity within the days available.
3. Recompute; if parallel paths tie, crash a common activity or one on each path.
4. Stop when the slope is not less than the indirect cost per day.
5. Total cost = direct + indirect; the minimum row is the answer.

**Traps and conventions.** Crashing a non-critical activity; forgetting that a second path becomes critical; counting indirect cost only on the shortened days.

**Sanity check.** Each added day of crashing costs at least as much as the last (convex trade-off).

### Pattern 6. Earned value

**Spot it.** BAC, percent complete, planned percent, actual cost; "CPI", "SPI", "EAC", "VAC".

**3-Minute Steps.**
1. PV = planned % x BAC; EV = actual % x BAC; AC given.
2. CV = EV - AC; SV = EV - PV; CPI = EV/AC; SPI = EV/PV.
3. EAC = BAC/CPI unless told the variance is one-off (then AC + BAC - EV).
4. ETC = EAC - AC; VAC = BAC - EAC. TCPI = (BAC - EV)/(BAC - AC).

**Traps and conventions.** EV is **not** the money spent; using PV in the CPI; the sign convention (negative = bad in PMBOK); three forms of EAC.

**Sanity check.** CPI below 1 means EAC above BAC and VAC negative.

### Pattern 7. Recognition of project terms

**Spot it.** Definition stems: WBS, work package, milestone, dummy, crashing, fast tracking, contingency reserve, risk response.

**3-Minute Steps.** WBS = hierarchical decomposition of **deliverables**; work package = lowest WBS level; critical path = longest path, zero float; dummy = zero-duration arrow; crashing = add resources to shorten, adds cost; fast tracking = overlap activities, adds risk; contingency = for known risks; management reserve = for unknown risks; transfer = shift impact (insurance).

**Traps and conventions.** Process groups are five (not the ten knowledge areas); the WBS is not the schedule.

**Sanity check.** If the answer is a time, it comes from the network; if money, from the budget or EVM; if "who", the organization breakdown structure.

---

## Appendix A. Formula sheet

| Quantity | Relation | Symbols and units |
|---|---|---|
| Variance (cost) | $V=\text{actual}-\text{standard}$ | PHP; positive = unfavorable |
| Volume variance | $\text{flexible}-\text{static}$ | PHP |
| Spending variance | $\text{actual}-\text{flexible}$ | PHP |
| Price variance | $(P_a-P_s)Q_a$ | PHP |
| Quantity variance | $(Q_a-Q_s)P_s$ | PHP |
| Control limits (means) | $\bar{\bar X}\pm A_2\bar R$ | same units as $X$ |
| Earliest finish | $\text{EF}=\text{ES}+d$; $\text{ES}=\max\text{EF}_{\text{pred}}$ | days |
| Latest start | $\text{LS}=\text{LF}-d$; $\text{LF}=\min\text{LS}_{\text{succ}}$ | days |
| Total float | $\text{TF}=\text{LS}-\text{ES}=\text{LF}-\text{EF}$ | days |
| Free float | $\text{FF}=\min\text{ES}_{\text{succ}}-\text{EF}$ | days |
| Expected time | $t_e=(a+4m+b)/6$ | days |
| Activity variance | $\sigma^2=((b-a)/6)^2$ | days$^2$ |
| Project variance | $\sigma_T^2=\sum\sigma^2_{\text{critical}}$ | days$^2$ |
| Standard normal variable | $z=(D-T_E)/\sigma_T$ | dimensionless |
| Cost slope | $(C_{\text{crash}}-C_{\text{normal}})/(t_{\text{normal}}-t_{\text{crash}})$ | PHP/day |
| Total project cost | $C=\text{direct}+\text{indirect}$ | PHP |
| Planned, earned value | $\text{PV}=\%_{\text{plan}}\text{BAC}$; $\text{EV}=\%_{\text{actual}}\text{BAC}$ | PHP |
| Variances | $\text{CV}=\text{EV}-\text{AC}$; $\text{SV}=\text{EV}-\text{PV}$ | PHP |
| Indices | $\text{CPI}=\text{EV}/\text{AC}$; $\text{SPI}=\text{EV}/\text{PV}$ | dimensionless |
| EAC | $\text{BAC}/\text{CPI}$; $\text{AC}+\text{BAC}-\text{EV}$; $\text{AC}+(\text{BAC}-\text{EV})/(\text{CPI}\,\text{SPI})$ | PHP |
| ETC, VAC | $\text{EAC}-\text{AC}$; $\text{BAC}-\text{EAC}$ | PHP |
| TCPI | $(\text{BAC}-\text{EV})/(\text{BAC}-\text{AC})$ | dimensionless |
| EMV | $p\times\text{impact}$ | PHP |

**Counts to memorize.** Control process 4 steps; 3 timings of control; 4 scorecard perspectives; 5 process groups; 10 knowledge areas (PMBOK 6th ed.); 3 PERT times; 4 threat responses; 4 precedence relations.

---

## Appendix B. Board traps

1. **Steps in control.** Four (standards, measure, compare, correct) in most texts; three in Robbins and Coulter. The first step in the four-step list is always setting standards.[^control-steps]
2. **Feedback vs feedforward.** Time of action, not the instrument. Feedforward is before.
3. **Variance sign.** Cost variance in accounting is actual minus standard (positive is bad); in EVM it is EV minus AC (negative is bad).[^variance-sign][^ev-sign]
4. **Static against flexible budget.** The static budget includes a volume effect; judge cost control against the flexible budget.
5. **Slack and float.** Event slack in PERT; activity float in CPM. Total float is the default.
6. **Critical path.** It is the **longest** path. Do not add every duration.
7. **Free vs total float.** Free float is never larger than total float.
8. **PERT variance.** Sum variances, not standard deviations; only critical-path activities count.
9. **PERT $\sigma$.** $(b-a)/6$. Using 1/4 or 1/5 range is not the board convention.
10. **Crashing.** Only critical activities, lowest slope first; parallel paths must be shortened together.
11. **Smoothing vs leveling.** Terms are used loosely; smoothing stays inside float, PMBOK leveling can change the end date.[^leveling-terms]
12. **EAC.** Three forms; the default is BAC/CPI.
13. **EV is not cost.** EV is the budgeted value of work done; AC is what was spent.
14. **Process groups vs knowledge areas vs phases.** Five groups; ten areas; phases depend on the industry.
15. **PMBOK edition.** The sixth edition has the ten knowledge areas; later editions are organized differently.[^pmbok-edition]

---

## Appendix C. Source index

No engineering management textbook text is available in this collection; the material above is taught from standard references and cited by chapter or knowledge area. **Page numbers were not checked in the cloud**; the citations below are chapter-level only.

| Source | Used in sections |
|---|---|
| Robbins and Coulter, *Management*, chapter on controlling (control process, types, scorecard, budgets) | 1, 2 |
| Morse and Babcock, *Managing Engineering and Technology*, chapters on project management | 1.4, 2.1, 3, 4, 5, 6 |
| PMI, *PMBOK Guide* (process groups, knowledge areas, WBS, schedule, cost, risk management) | 3 to 9 |
| Heizer and Render, *Operations Management*, chapters on project management and statistical process control | 2.4, 3.4, 4, 5, 6, 7 |
| Kaplan and Norton, Balanced Scorecard (1992) | 1.5 |
| Fayol (1916) | 1.1 |

Figure basis: Figures 1 to 18 are drawn for this pack. Figures 4, 7, 9, 12, 14, 15 and 17 plot the data of Worked Examples 1 and 4 to 8; the others are schematic. Every number in the worked examples was computed in a Python script before it was written here.

[^control-steps]: Robbins and Coulter present control as three steps: measuring, comparing, taking managerial action, with setting standards treated as part of planning. Koontz and Fayol-based texts list four, starting with establishing standards. The pack uses four; a question that lists steps should be answered with its own list. *(Robbins & Coulter, chapter on controlling)*
[^variance-sign]: Cost-accounting convention: variance = actual - standard, so a positive cost variance is unfavorable. Some texts define variance as budget - actual so that positive is favorable. The pack states favorable (F) or unfavorable (U) beside every result.
[^ev-sign]: In EVM, CV = EV - AC and SV = EV - PV, so negative means over budget or behind. This is the opposite sign of the accounting variance (actual - standard) used in Section 2. State the context before reading a sign. *(PMBOK Guide, cost management)*
[^pmbok-edition]: The sixth edition (2017) has five process groups and ten knowledge areas. The seventh edition (2021) replaced them with twelve principles and eight performance domains; the board vocabulary (process groups, knowledge areas, WBS, EVM) follows the sixth-edition framework. The edition used by any particular question was not checked.
[^leveling-terms]: PMBOK separates resource leveling (may extend the end date, driven by a resource limit) from resource smoothing (stays within float). Many textbooks call both "resource leveling". Worked Example 7 is smoothing in the PMBOK sense.
