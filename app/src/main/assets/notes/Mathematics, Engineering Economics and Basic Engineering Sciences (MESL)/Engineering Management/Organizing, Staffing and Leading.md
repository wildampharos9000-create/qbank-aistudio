---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Management
topic: "Management & organization"
subtopic:
  - Management Theory
  - Roles & Functions
concepts:
  - Organizational design: specialization, departmentalization, authority, delegation, span of control, centralization
  - Functional, divisional, matrix and projectized structures; mechanistic and organic
  - Staffing: HR planning, selection, training, appraisal, compensation, turnover, labor terms
  - Motivation theories, leadership theories, French and Raven power bases
  - Teams, Tuckman stages, conflict modes, communication
sources:
  - "Robbins & Coulter, Management (current edition), chapters on organizational structure, human resource management, motivation, leadership, and communication, cited by chapter only"
  - "Morse & Babcock, Managing Engineering and Technology, chapters on organizing and leading technical organizations, cited by chapter only"
  - "PMI, A Guide to the Project Management Body of Knowledge (PMBOK Guide), 6th edition, chapter on organizational influences, cited by chapter only"
  - "Primary works cited by author and year (Burns and Stalker 1961, Maslow 1943, Herzberg 1959, McGregor 1960, Vroom 1964, Fiedler 1967, Blake and Mouton 1964, Hersey and Blanchard 1969, Tuckman 1965, Thomas and Kilmann 1974, French and Raven 1959)"
status: unread
board-subject: MESL
tags:
  - engineering-management
  - organizing
  - staffing
  - leadership
  - motivation
  - communication
semester: 2nd Year - 2nd Semester
needs:
  - "[[Foundations of Engineering Management]]"
---

# [[Organizing, Staffing and Leading]] Organizing, Staffing and Leading

> [!abstract] Overview
> - **Sections 1 to 3:** organizational design. Work specialization, chain of command, unity of command, authority types, delegation, span of control, centralization and formalization; the structures (functional, divisional by product or geography, matrix, projectized) drawn as charts; mechanistic against organic.
> - **Section 4:** staffing a technical organization, from human resource planning to retention, with the labor-relations vocabulary the board asks.
> - **Sections 5 and 6:** motivation theories (Maslow, Alderfer, Herzberg, McGregor, Ouchi, McClelland, Vroom, Adams, Locke) and leadership theories, with the five power bases.
> - **Sections 7 to 9:** teams and Tuckman's stages, conflict handling by the Thomas-Kilmann modes, and the communication process with its barriers and networks.
> - **Worked examples:** eight short calculations (levels of management from span of control, an uneven hierarchy, Graicunas relationships, expectancy theory, headcount planning, a weighted appraisal score, compa-ratio with turnover, communication links in a team), every number checked in Python.
> - **Neighbors:** vocabulary from [[Foundations of Engineering Management]]; planning in [[Decision Making and Planning]]; projects in [[Controlling and Project Management]]; the work organized in [[Managing Engineering Operations and Innovation]].

**Sources.** The course has no assigned textbook text in this collection, so the pack is taught from standard references and cited by chapter only: Robbins and Coulter, *Management*; Morse and Babcock, *Managing Engineering and Technology*; the PMBOK Guide, 6th edition, for the organizational structures. Primary works are cited by author and year. Appendix C lists them.

**How to read this pack.** Most board items here are **recognition**: a name, a theory, a structure, a style. Sections 1 to 3 and 5 to 9 are taught for that: learn the cue word, then the name. Section 4 mixes terms with short staffing calculations. The numerical types are few and fast (levels from span, an expectancy product, turnover, a count of links); they are collected in the Solving Guide.

**Assumed background.** The four functions and the levels of management ([[Foundations of Engineering Management]]). The cost vocabulary of engineering economics ([[Time Value of Money, Interest and Cash Flow Equivalence]]). Professional and legal duties of the licensed engineer are in [[ME Laws, Ethics, Codes and Standards Overview|ME Laws, Ethics, Codes and Standards]].

---

## 1. The elements of organizational design

> [!info] Organizing
> **Organizing** is the management function that decides what tasks are to be done, who does them, how they are grouped, who reports to whom, and where decisions are made. The product is an **organizational structure**, usually drawn as an organization chart.
>
> *(Robbins & Coulter, chapter on organizational structure)*

Robbins and Coulter reduce design to six decisions, each a question and each with a named answer. The board uses the names.

| Decision | Question answered | Key terms |
|---|---|---|
| Work specialization | How far is a job divided into steps? | division of labor, job enlargement, rotation, enrichment |
| Departmentalization | On what basis are jobs grouped? | function, product, geography, process, customer |
| Chain of command | Who reports to whom? | authority, responsibility, unity of command |
| Span of control | How many subordinates can one manager direct? | tall or flat organization |
| Centralization | Where are decisions made? | centralized, decentralized, empowerment |
| Formalization | How standardized are jobs and behavior? | rules, procedures, job descriptions |

*(Robbins & Coulter, chapter on organizational structure)*

### 1.1 Work specialization

> [!info] Work specialization (division of labor)
> **Work specialization** is the degree to which a task is divided into separate jobs, each done by a different person, so that each worker repeats a small part of the whole.
>
> Adam Smith's pin factory (1776) is the standard illustration. Fayol lists **division of work** as his first principle (see [[Foundations of Engineering Management]]).
>
> *(Robbins & Coulter, chapter on organizational structure; Smith 1776)*

Specialization raises output because each worker learns one operation, loses no time changing tools or tasks, and the work can be given to the cheapest adequate skill. Past a point the economies reverse: **Boredom, fatigue, stress, poor quality and absenteeism** raise the cost faster than output rises, which is the **human diseconomy of specialization**. Management has four standard responses.

Four responses: **job enlargement** (more tasks of the same level), **job rotation** (the worker moves among jobs), **job enrichment** (planning and control duties added, Herzberg's remedy, Section 5.3) and **work teams** (a team owns a whole piece of work).

> [!tip] Quick fact
> Enlargement is **horizontal** (more tasks at the same level). Enrichment is **vertical** (more control over planning and decisions). Rotation moves the person among jobs and does not change the jobs.

### 1.2 Departmentalization

> [!info] Departmentalization
> **Departmentalization** is the grouping of jobs into units. The five common bases are **function** (engineering, production, finance), **product**, **geography** (territory or region), **process** (machining, painting, assembly) and **customer** (government, industrial, retail).
>
> *(Robbins & Coulter, chapter on organizational structure)*

Most firms mix bases: a contractor may be functional at head office and organized by project in the field.

### 1.3 Chain of command, authority and unity of command

> [!info] Authority, responsibility, accountability
> **Authority** is the right to give orders and expect them to be obeyed. **Responsibility** is the obligation to perform the assigned work. **Accountability** is the obligation to answer for the result to the person above.
>
> Fayol's principle is that **authority and responsibility should go together**: a manager held responsible for a result must hold the authority needed to achieve it.
>
> *(Robbins & Coulter, chapter on organizational structure; Fayol 1916)*

> [!info] Chain of command and unity of command
> The **chain of command** (Fayol's **scalar chain**) is the unbroken line of authority from the top of the organization to the lowest level, which says who reports to whom. **Unity of command** is the principle that each person should report to **one** superior only, so that conflicting orders are avoided.
>
> *(Robbins & Coulter, chapter on organizational structure)*

Fayol allowed a **gangplank**, a direct lateral link between peers with their superiors informed, where speed matters. **Unity of direction** is separate: one head and one plan for activities with the same objective.

### 1.4 Line, staff and functional authority

> [!info] Types of authority
> **Line authority** is the right to command subordinates and to make decisions that carry down the chain of command. **Staff authority** is the right to advise, recommend, and serve line managers; staff positions support the line and have no command over it. **Functional authority** is a limited right, given to a staff specialist, to direct the line in the specialist's own field (a safety engineer who may stop an unsafe operation; a quality manager who may reject a lot).
>
> A **line-and-staff organization** carries both. **Line departments** do the work that realizes the organization's purpose (production, engineering design in a design firm); **staff departments** supply specialist support (legal, human resources, accounting).
>
> *(Robbins & Coulter, chapter on organizational structure; Morse & Babcock, chapter on organizing)*

![[16.3-02-line-staff.png|480]]
*Figure 1. Line and staff authority. Solid lines are command; dashed lines are advice and service. Drawn from the definitions in this section.*

> [!warning] Trap
> A staff manager has line authority over **their own** subordinates (the head of the legal department commands the lawyers) and only staff authority over the rest of the organization. Whether a position is "line" or "staff" depends on its relation to the main purpose of the firm, not on its title.

### 1.5 Delegation

> [!info] Delegation
> **Delegation** is the assignment of authority and responsibility for a task to a subordinate. The delegator gives (1) the **task**, with the responsibility to perform it, (2) the **authority** needed, and (3) creates the subordinate's **accountability** for the result.
>
> The delegator is **not freed from accountability** to their own superior; **responsibility for the outcome stays with the manager** while the doing is passed down.
>
> *(Robbins & Coulter, chapter on organizational structure)*

Delegation works when the subordinate is able, the task and expected result are clear, the authority matches the task, and the manager monitors the outcome. Barriers are the manager's wish to keep control and distrust of subordinates; engineers promoted into management often keep doing the technical work (see [[Foundations of Engineering Management]], Section 9).

### 1.6 Span of control

> [!info] Span of control
> The **span of control** (span of management) is the number of subordinates a manager directly supervises. A small span makes a **tall** organization with many levels; a large span makes a **flat** organization with few.
>
> The classical writers (Fayol, Urwick) favored narrow spans, commonly quoted as about six at the top. Current practice lets spans widen with capable, trained subordinates, similar tasks, clear procedures and good information systems.
>
> *(Robbins & Coulter, chapter on organizational structure)*

> [!tip] Quick fact
> **Wider span means fewer levels, fewer managers, lower cost, faster communication up and down, but less supervision per employee.** Narrow span means tight control, more levels, higher overhead, and slower decisions.

A **wider** span is allowed by skilled subordinates, routine and similar work, clear procedures, one location and good information systems; the opposite calls for a narrow span.

**Counting levels.** In a pyramid where every manager has span $s$ and the operatives (non-managers) are at the bottom, with $L$ levels of management above them, the number of operatives is

$$N = s^{L}$$

so the number of levels of management is $L = \ln N / \ln s$, and the number of managers is the sum of a geometric series:

$$M = 1 + s + s^2 + \dots + s^{L-1} = \frac{s^{L}-1}{s-1}$$

Where $N$ is not an exact power of $s$, count level by level, rounding up each time: managers at the lowest level $= \lceil N/s \rceil$, then the same rule applied to that number, until one person remains at the top.

![[16.3-01-span-of-control.png|520]]
*Figure 2. The same 16 operatives organized with a span of 2 (four management levels, 15 managers) and a span of 4 (two levels, 5 managers). Computed from the series above.*

> [!example] Worked Example 1. Levels and managers for two spans
> A plant has 4,096 operatives. Find the levels of management and the number of managers if every manager has (a) a span of 4, (b) a span of 8.
>
> **Basis.** A perfect pyramid; every manager has exactly $s$ direct subordinates; operatives are not managers. *(Built on the span relations of Section 1.6; the 4,096 figure is chosen so both spans divide exactly.)*
>
> **(a) Span 4**
>
> $L = \ln 4096 / \ln 4 = 8.3178 / 1.3863 = 6$ levels
>
> $M = (4^{6} - 1)/(4 - 1) = 4095/3 = 1365$ managers
>
> **(b) Span 8**
>
> $L = \ln 4096 / \ln 8 = 8.3178 / 2.0794 = 4$ levels
>
> $M = (8^{4} - 1)/(8 - 1) = 4095/7 = 585$ managers
>
> > [!success] Answer
> > Span 4: 6 levels, 1,365 managers. Span 8: 4 levels, 585 managers. Doubling the span removes two levels and 780 management positions.
>
> **Sanity check.** Everyone except the top manager reports to someone: $N + M - 1 = s\,M$. For (b): $4096 + 585 - 1 = 4680 = 8 \times 585$. For (a): $4096 + 1365 - 1 = 5460 = 4 \times 1365$.

> [!example] Worked Example 2. An uneven hierarchy
> A design bureau has 250 engineers and technicians, with a span of control of 7. Find the levels of management and the number of managers.
>
> **Basis.** The numbers do not divide evenly, so each level is rounded **up**. *(Built on Section 1.6.)*
>
> **Lowest managers:** $\lceil 250/7 \rceil = \lceil 35.71 \rceil = 36$
>
> **Next level:** $\lceil 36/7 \rceil = \lceil 5.14 \rceil = 6$
>
> **Top:** $\lceil 6/7 \rceil = 1$
>
> **Total managers:** $36 + 6 + 1 = 43$ in $3$ levels. Check: $L = \lceil \ln 250/\ln 7 \rceil = \lceil 2.84 \rceil = 3$.
>
> > [!success] Answer
> > 3 levels of management, 43 managers. (Some managers then have fewer than 7 subordinates.)

**Graicunas' relationships.** V. A. Graicunas (1933) argued that the burden on a manager grows far faster than the head count, because the manager must manage not only each subordinate but every **group** of subordinates and every **cross-relationship** between them. For $n$ subordinates the number of direct single, direct group and cross relationships is

$$R = n\left(2^{\,n-1} + n - 1\right)$$

> [!example] Worked Example 3. Graicunas relationships
> A section chief has 5 subordinates. A reorganization gives the chief 8. Find the number of relationships in each case.
>
> **Basis.** Graicunas' formula as given above. *(Graicunas 1933, as quoted in management texts.)*
>
> $n = 5$: $R = 5\,(2^{4} + 5 - 1) = 5\,(16 + 4) = 100$
>
> $n = 8$: $R = 8\,(2^{7} + 8 - 1) = 8\,(128 + 7) = 1080$
>
> > [!success] Answer
> > 100 relationships at 5 subordinates; 1,080 at 8. A 60 % increase in head count raises the relationships more than tenfold, which is the classical argument for narrow spans. Short values: $n = 2$: 6, $n = 3$: 18, $n = 4$: 44, $n = 6$: 222.

> [!note] What the board tests
> The question is usually **conceptual** (wide span gives flat structure, narrow span gives tall), or the level count of Worked Example 1. Graicunas' name and the idea that relationships grow **faster than** the number of subordinates are the points to know.

### 1.7 Centralization, decentralization and formalization

> [!info] Centralization and decentralization
> **Centralization** is the degree to which decision making is concentrated at a single point, usually the top. **Decentralization** is the degree to which lower-level managers provide input to or actually make decisions. **Empowerment** gives employees, including the lowest level, the authority to make decisions about their own work.
>
> Fayol treats centralization as a matter of **degree** to be set by circumstances, never an either-or.
>
> *(Robbins & Coulter, chapter on organizational structure; Fayol 1916)*

Decentralization suits complex, uncertain conditions, capable lower managers, dispersed organizations and a need for speed; centralization suits costly or risky decisions, a need for uniform policy, small size or crisis.

> [!info] Formalization
> **Formalization** is the degree to which jobs in the organization are standardized and employee behavior is guided by rules, procedures and written job descriptions. High formalization leaves the worker little discretion over what is done, when and how.
>
> *(Robbins & Coulter, chapter on organizational structure)*

Bureaucratic, **mechanistic** organizations are high in specialization, formalization and centralization; **organic** organizations are low in all three (Section 3). Boards often ask for the relation: **high formalization means little freedom of action.**

---
## 2. Organizational structures

Each structure applies one basis of departmentalization (Section 1.2) and fixes where authority flows. Charts below are schematic; the names of the units are illustrative.

### 2.1 Functional structure

> [!info] Functional structure
> A **functional structure** groups people by **specialty**: engineering, manufacturing, quality, marketing, finance, human resources. Each department holds one kind of skill, and a manager at the top coordinates them.
>
> *(Robbins & Coulter, chapter on organizational structure; PMBOK Guide, chapter on organizational influences)*

![[16.3-03-functional.png|520]]
*Figure 3. Functional structure of an engineering and manufacturing firm. Drawn from the definition in this section.*

| Strengths | Weaknesses |
|---|---|
| Economies of scale within a function; no duplication of specialists | Slow response to change; slow coordination across departments |
| Deep technical skill; clear career path within the specialty | Departments pursue their own goals (silo effect) |
| Simple, clear lines of authority; unity of command | No single person answers for a product or project from start to finish |
| Efficient where products are few and stable | Narrow view of the whole business develops in managers |

### 2.2 Divisional structure (product and geographic)

> [!info] Divisional structure
> A **divisional structure** groups the organization into self-contained **divisions**, each organized by **product**, **geography**, or **customer**, and each holding its own mix of functions (engineering, production, sales). A divisional manager answers for the division's results. A small corporate staff keeps shared services and strategy.
>
> A **product** division carries one product line (pumps, turbines, controls). A **geographic** division carries one territory (Luzon, Visayas, Mindanao), so that service and local knowledge sit with the market.
>
> *(Robbins & Coulter, chapter on organizational structure)*

![[16.3-04-divisional.png|560]]
*Figure 4. Product divisions (left) and geographic divisions (right). Functions repeat in every division, which is the duplication cost. Drawn from the definitions in this section.*

| Strengths | Weaknesses |
|---|---|
| Focus on the product or the market; fast response | Duplication of functions and resources in each division |
| Clear accountability for results (profit centers) | Divisions compete for corporate resources and may neglect corporate goals |
| Easy to add or drop a product line or region | Loss of economies of scale and of specialist depth |

### 2.3 Project-based structures: projectized

> [!info] Projectized structure
> In a **projectized organization** people are grouped by **project**. Staff are assigned to a project team under a **project manager** who has high to almost total authority over resources and the budget. The team usually works full time on the project; when the project ends the team is released or reassigned. Engineering and construction firms and defense contractors are typical.
>
> *(PMBOK Guide, 6th edition, chapter on organizational influences)*

![[16.3-06-projectized.png|480]]
*Figure 5. Projectized structure. Each project holds its own engineering, procurement and construction people. Drawn from the PMBOK description.*

The strength is a single, fully empowered point of responsibility and a team loyal to the project. The weaknesses are the **idle or unemployed team when a project ends**, duplication of specialists on parallel projects, and loss of technical depth and a professional "home".

### 2.4 Matrix structure

> [!info] Matrix structure
> A **matrix structure** puts two lines of authority on the same person. Specialists stay in their functional departments (the rows of the chart) and are also assigned to projects or products (the columns). A member reports to a **functional manager** and to a **project (or product) manager**, so that **unity of command is deliberately given up**.
>
> Davis and Lawrence (1977) set out the form for firms that need both technical depth and strong project coordination.
>
> *(Robbins & Coulter, chapter on organizational structure; PMBOK Guide, 6th edition, chapter on organizational influences)*

![[16.3-05-matrix.png|520]]
*Figure 6. Matrix structure. Rows are functional departments, columns are projects; each team member sits at a crossing and has two bosses. Drawn from the definition in this section.*

| Strengths | Weaknesses |
|---|---|
| Resources (specialists, equipment) shared among projects, which cuts duplication | Dual authority: two bosses, confusion and conflicting orders |
| Strong project coordination with functional depth retained | Power struggles between functional and project managers |
| Flexible: staff moved among projects as the work varies | Needs good interpersonal and negotiating skills; high stress |
| Better communication across departments | Slower decisions; more meetings; higher overhead cost |
| Staff keep a professional home department and career path | Project may not get priority staff from functional managers |

> [!warning] Trap
> The matrix **breaks the unity-of-command principle**. A board item that asks which structure has "two bosses" or "dual reporting" wants matrix. The matrix is **not** the same as a projectized structure, which has one boss.

### 2.5 The spectrum from functional to projectized

The PMBOK Guide places the matrix between the functional and projectized extremes and splits it by who holds the power.

| Structure | Project manager authority | Resource availability to the project | Who controls the project budget |
|---|---|---|---|
| Functional | little or none | little or none | functional manager |
| Weak matrix | low | low | functional manager |
| Balanced matrix | low to moderate | low to moderate | mixed |
| Strong matrix | moderate to high | moderate to high | project manager |
| Projectized | high to almost total | high to almost total | project manager |

*(PMBOK Guide, 6th edition, chapter on organizational influences, table of organizational structure influences on projects)*

![[16.3-07-structure-spectrum.png|480]]
*Figure 7. The spectrum of authority. As the structure moves from functional to projectized, project-manager authority rises and functional-manager authority falls. The ordinal scale is schematic; the labels follow the PMBOK table above.*

In a **weak matrix** the project manager is more a coordinator or expediter than a manager; a **strong matrix** has full-time project managers with considerable authority. A **composite** (hybrid) mixes forms, such as a functional firm that sets up a projectized team for one large project. Moving from functional toward projectized is a move from stability and depth toward focus and speed.

> [!note] Which form fits
> Stable environment, few products, routine work: **functional**. Several product lines or dispersed markets: **divisional**. One-off large projects with a start and an end: **projectized**. Many simultaneous projects that share scarce specialists: **matrix**.

---

## 3. Mechanistic and organic organizations

> [!info] Mechanistic and organic
> Burns and Stalker (1961) studied electronics firms in Scotland and Britain and found two forms suited to two environments.
>
> A **mechanistic** organization is rigid and bureaucratic, with narrowly defined tasks, many formal rules, a clear chain of command, centralized decisions, vertical communication of orders, and a narrow span of control. It suits a **stable, predictable** environment.
>
> An **organic** organization is flexible and adaptive, with broad and shared tasks, few rules, decentralized decisions, a network of authority, lateral communication of advice, and a wide span. It suits a **dynamic, uncertain** environment.
>
> *(Burns & Stalker 1961; Robbins & Coulter, chapter on organizational structure)*

![[16.3-08-mechanistic-organic.png|520]]
*Figure 8. The two forms compared by structural dimension. Drawn from the definitions in this section.*

Mechanistic is the structural form of Weber's bureaucracy (see [[Foundations of Engineering Management]], Section 2). Neither form is better in itself: structure should fit the situation (the **contingency** idea). The usual contingency variables are **strategy** (Chandler: structure follows strategy), **size**, **technology** (Woodward: unit, mass and process production) and **environmental uncertainty**.

---

## 4. Staffing a technical organization

> [!info] Staffing
> **Staffing** is the management function of filling and keeping filled the positions in the structure: planning the need, finding, selecting, orienting, training, appraising, paying and retaining the people. It is the human resource management (HRM) process.
>
> *(Robbins & Coulter, chapter on human resource management)*

![[16.3-18-staffing-process.png|560]]
*Figure 9. The staffing process, in order, with feedback from appraisal and turnover to planning. Drawn from the process described in this section.*

### 4.1 Human resource planning

> [!info] Human resource planning
> **Human resource planning** (manpower planning) is the process by which management makes sure it has the right number and kind of people, in the right places, at the right time. It has three steps: **assess** the current human resources (a **skills inventory** and a **job analysis**), **forecast** the future demand and the future supply, and **close the gap** by hiring, training, transfer, or reduction.
>
> *(Robbins & Coulter, chapter on human resource management)*

Three terms for the inputs:

- **Job analysis:** the study of what a job involves and what a person needs to do it. It yields the **job description** (duties, conditions, responsibilities) and the **job specification** (the qualifications: education, license, skills, experience).
- **Demand forecasts** follow the strategic plan: trend extrapolation, ratio analysis (engineers per million pesos of project value), workload analysis, and judgment methods such as the Delphi technique (see [[Decision Making and Planning]]).
- **Supply forecasts** take the current staff, subtract expected losses (turnover, retirement, promotion out) and add internal sources (replacement charts, skills inventories).

> [!example] Worked Example 4. Hiring need for the coming year
> A design department has 40 engineers. Next year's workload needs 48. Past records show 10 % of the engineers leave each year (resignations and retirement), and no internal transfers in are planned. How many engineers must be hired?
>
> **Basis.** Net requirement $=$ demand $-$ expected supply, where expected supply $=$ current staff $\times (1 - \text{attrition rate})$. *(Built on the supply-and-demand steps of Section 4.1.)*
>
> **Expected supply:** $40 \times (1 - 0.10) = 36$ engineers
>
> **Net requirement:** $48 - 36 = 12$ engineers
>
> > [!success] Answer
> > 12 engineers to be hired. If hiring only covered growth (48 $-$ 40 = 8) the department would end the year 4 engineers short.

### 4.2 Recruitment

> [!info] Recruitment
> **Recruitment** is locating, identifying and attracting capable applicants. **Internal sources** (promotion, transfer, job posting) are cheaper and boost morale; **external sources** (advertisements, campus recruitment, employment agencies, professional societies, employee referrals, the internet) bring new ideas and skills. **Decruitment** is reducing the labor force: layoff, attrition, early retirement.
>
> A **realistic job preview** shows the applicant the good and the bad of the job and lowers early turnover.
>
> *(Robbins & Coulter, chapter on human resource management)*

For engineers, the posting states the required degree and **professional license**; the rules are in [[ME Laws, Ethics, Codes and Standards Overview|ME Laws, Ethics, Codes and Standards]].

### 4.3 Selection

> [!info] Selection
> **Selection** screens applicants to find the one who will perform best. The usual steps are the application form and résumé, written or performance **tests**, **interviews**, **background and reference checks**, a **medical examination**, and the job offer. A selection device is judged by its **validity** (does the score predict job performance) and its **reliability** (does it give consistent results).
>
> *(Robbins & Coulter, chapter on human resource management)*

The best predictors for technical staff are **work-sample tests** and **assessment centers**; **structured interviews** predict better than unstructured ones. Interviewer errors include the **halo effect** and similarity bias.

### 4.4 Orientation, training and development

> [!info] Orientation
> **Orientation** (onboarding) introduces a new employee to the job, the unit and the organization: policy, safety rules, the people, the culture. **Work unit orientation** covers the immediate job and group; **organization orientation** covers the firm.
>
> *(Robbins & Coulter, chapter on human resource management)*

**Training** is learning aimed at the **current job**; **development** is learning aimed at **future roles**. A training programme starts from a needs assessment at three levels: **organization** (where is training needed), **task** (what must the job holder do), and **person** (who lacks what). Common methods:

Methods are **on-the-job** (rotation, coaching, mentoring, understudy, apprenticeship) and **off-the-job** (classroom, simulators and case studies, **vestibule training** on a mock-up of the real equipment, e-learning, seminars).

Kirkpatrick (1959) gave the four levels at which training is evaluated: **reaction, learning, behavior, results**.

For engineers, development also means the **dual ladder**: a managerial track and a technical track with comparable pay and status (see [[Foundations of Engineering Management]], Section 9).

### 4.5 Performance appraisal

> [!info] Performance appraisal
> **Performance appraisal** is the evaluation of an employee's work against standards to guide pay, promotion, training, and feedback. The appraisal serves two purposes: **evaluative** (pay and promotion decisions) and **developmental** (feedback, training needs).
>
> *(Robbins & Coulter, chapter on human resource management)*

| Method | What it is |
|---|---|
| Written essay | A narrative on strengths, weaknesses and potential; depends on the writer |
| Critical incidents | The supervisor records specific effective and ineffective behaviors during the period |
| Graphic rating scale | Traits or results rated on a scale (for example 1 to 5); the most popular form |
| BARS (behaviorally anchored rating scale) | A graphic scale whose points are described by examples of actual job behavior |
| Multiperson comparison | Ranking, group order ranking, paired comparison, **forced distribution** (a fixed share of employees in each grade) |
| MBO | The employee is rated on achievement of agreed objectives (see [[Decision Making and Planning]]) |
| 360-degree feedback | Ratings from supervisor, peers, subordinates, and sometimes customers, plus a self-rating |

*(Robbins & Coulter, chapter on human resource management)*

**Appraisal errors** are the classic recognition items:

- **Halo effect:** one good trait colors all ratings (the **horn effect** is the bad-trait version). **Leniency**, **strictness**, **central tendency**, **recency** and **similar-to-me** are the other named errors.

> [!example] Worked Example 5. Weighted appraisal score
> A graphic rating form weights four criteria. An engineer is rated 1 to 5: technical work 4, quality 3, teamwork 5, safety 4. Weights are technical 35 %, quality 25 %, teamwork 20 %, safety 20 %. Find the overall score.
>
> **Basis.** Weighted sum of the ratings; the weights add to 100 %. *(Built on the graphic rating scale of Section 4.5.)*
>
> $S = 0.35(4) + 0.25(3) + 0.20(5) + 0.20(4)$
>
> $S = 1.40 + 0.75 + 1.00 + 0.80 = 3.95$
>
> > [!success] Answer
> > Overall score $3.95$ out of $5$ ($79\ \%$ of the maximum).

### 4.6 Compensation

> [!info] Compensation
> **Compensation** is all the pay and rewards an employee receives. **Direct compensation** is wages and salary, incentives, and bonuses. **Indirect compensation** (benefits) is insurance, retirement plans, paid leave, and allowances. Pay should be fair **internally** (jobs of equal worth paid equally) and **externally** (competitive with the labor market).
>
> *(Robbins & Coulter, chapter on human resource management)*

**Job evaluation** sets the relative worth of jobs. Methods: **ranking**, **classification** (grades), **point-factor** (jobs scored on compensable factors such as skill, effort, responsibility, working conditions, and the points converted to pay), and **factor comparison**. Jobs are placed in **pay grades** with a minimum, a midpoint, and a maximum; the market survey fixes the midpoint.

- **Range spread** $= (\text{max} - \text{min})/\text{min}$
- **Compa-ratio** $= \text{actual pay}/\text{midpoint}$; a value of 1.00 means the employee is paid at the midpoint.

Pay for performance includes **piece rate**, **bonuses**, profit sharing, **gainsharing** (a team shares productivity gains) and **skill-based** pay.

### 4.7 Retention and turnover

> [!info] Turnover
> **Turnover** is the rate at which employees leave the organization. The rate for a period is
>
> $$\text{turnover} = \frac{\text{number of separations}}{\text{average number of employees}} \times 100\ \%$$
>
> **Voluntary** turnover (resignation) is the manager's concern; **involuntary** turnover is dismissal and layoff. Some turnover is **functional** (poor performers leave); losing top performers is **dysfunctional** and costs recruiting, training, and lost output.
>
> *(Robbins & Coulter, chapter on human resource management)*

Retention rests on fair pay, challenging work (Herzberg's motivators), a career ladder, development, good supervision and a realistic job preview.

> [!example] Worked Example 6. Compa-ratio, range spread and turnover
> A pay grade runs from PHP 48,000 to PHP 72,000 a month, and its midpoint is the average of the two. Engineer A earns 66,000 and engineer B earns 72,000. The department started the year with 38 engineers, ended with 42, and 9 left during the year. Find the range spread, the midpoint, the compa-ratios, and the turnover.
>
> **Basis.** Definitions of Sections 4.6 and 4.7; the average headcount is the mean of the start and end counts. *(Built on those definitions.)*
>
> **Midpoint:** $(48{,}000 + 72{,}000)/2 = 60{,}000$
>
> **Range spread:** $(72{,}000 - 48{,}000)/48{,}000 = 50\ \%$
>
> **Compa-ratios:** A: $66{,}000/60{,}000 = 1.10$; B: $72{,}000/60{,}000 = 1.20$ (B is at the maximum of the range).
>
> **Average headcount:** $(38 + 42)/2 = 40$
>
> **Turnover:** $9/40 \times 100 = 22.5\ \%$
>
> > [!success] Answer
> > Midpoint 60,000; spread 50 %; compa-ratios 1.10 and 1.20; turnover 22.5 %.

### 4.8 Labor relations vocabulary

The board bank asks the vocabulary of labor relations as definitions. The Philippine statute that governs employment, the Labor Code, and the engineer's professional duties are for [[ME Laws, Ethics, Codes and Standards Overview|ME Laws, Ethics, Codes and Standards]]; this table holds the **terms**.

| Term | Meaning |
|---|---|
| Collective bargaining | Negotiation of wages, hours and conditions of employment between representatives of the workers and of management |
| Trade (craft) union | Union of workers of one trade or craft |
| Industrial union | Union of all workers in an industry regardless of skill |
| Closed shop | Only union members may be hired |
| Union shop | Workers hired may be non-union but must join the union within a set time |
| Open shop | Union membership is not a condition of employment[^open-shop] |
| Maintenance of membership | A union member promises to remain a member for the life of the agreement |
| Checkoff | The employer deducts union dues from wages and remits them to the union |
| Featherbedding | Payment for work not done, or more workers than the job needs |
| Grievance | An employee's complaint of unfair treatment; **arbitration** is the last step of the grievance procedure |
| Primary boycott | The union and members withhold patronage from the employer in the dispute |
| Call-in (reporting) pay | Pay to an employee who reports for work and is sent home without working |
| Call-back pay | Pay when an employee is called back after the regular day's work |
| Down-time pay | Pay for time lost to material shortage or machine breakdown |
| Portal-to-portal pay | Pay for time on the employer's premises before and after the work itself, including travel from the gate |
| Departmental seniority | Length of service in the department counts |
| Plant-wide seniority | Length of service in the company counts, whatever the department |
| Synthetic seniority | Credit given for service outside the company, as for military service |

*(Standard labor-relations terminology as in Philippine board reviewers; Robbins & Coulter, chapter on human resource management)*

---
## 5. Motivation

> [!info] Motivation
> **Motivation** is the set of processes that account for a person's **intensity, direction and persistence** of effort toward a goal. **Content theories** ask *what* motivates (needs and factors); **process theories** ask *how* motivation arises (expectations, comparisons, goals).
>
> *(Robbins & Coulter, chapter on motivating employees)*

The early theories (Maslow, Herzberg, McGregor) are content theories. Vroom, Adams and Locke are process theories. Figure 6 of [[Foundations of Engineering Management]] lines up Maslow, Herzberg and McGregor on one page; the detail follows here.

### 5.1 Maslow's hierarchy of needs

> [!info] Hierarchy of needs
> Abraham Maslow (1943) proposed five needs in ascending order: **physiological** (food, shelter, subsistence pay), **safety** (security, safe working conditions), **social** (belonging, friendship), **esteem** (status, recognition, self-respect), **self-actualization** (growth and achievement of potential).
>
> A need that is **satisfied no longer motivates**; a person moves up when the lower need is reasonably met. Physiological and safety needs are **lower order**, satisfied externally; social, esteem and self-actualization needs are **higher order**, satisfied internally.
>
> *(Maslow 1943; Robbins & Coulter, chapter on motivating employees)*

![[16.3-09-maslow-erg.png|480]]
*Figure 10. Maslow's five levels with Alderfer's three groups. Drawn from the definitions in this section.*

Research gives little support to the strict ordering[^maslow-evidence], but the hierarchy is the most quoted motivation model. **Alderfer's ERG theory** (1969) groups the levels as **existence** (physiological, safety), **relatedness** (social, external esteem) and **growth** (internal esteem, self-actualization), allows several needs at once, and adds **frustration-regression**: blocked growth raises the desire for relatedness.

### 5.2 McGregor's Theory X and Theory Y

> [!info] Theory X and Theory Y
> Douglas McGregor (*The Human Side of Enterprise*, 1960) described two sets of assumptions managers hold about workers.
>
> **Theory X:** people dislike work and avoid it, so they must be **coerced, controlled, directed or threatened**; they avoid responsibility and want security. Close supervision follows.
>
> **Theory Y:** work is as natural as play; people exercise **self-direction and self-control** toward goals they accept; they seek responsibility and can be creative. Participation and delegation follow.
>
> *(McGregor 1960; Robbins & Coulter, chapter on motivating employees)*

McGregor held Theory Y to be the more valid set and the basis for good management, but both are **assumptions of the manager** and not facts about workers; Theory X may suit some situations. **Theory X lines up with lower-order needs and Theory Y with higher-order needs** in the usual comparison.

> [!info] Theory Z (Ouchi)
> William Ouchi (1981) described a hybrid of Japanese and American practice, **Theory Z**: **long-term (often lifetime) employment**, slow evaluation and promotion, **broad non-specialized career paths**, **collective decision making**, collective responsibility, **implicit informal control with explicit formal measures**, and a holistic concern for the employee's family and wellbeing. It rests on trust and commitment.
>
> *(Ouchi 1981; Robbins & Coulter, chapter on motivating employees)*

### 5.3 Herzberg's two-factor theory

> [!info] Two-factor (motivation-hygiene) theory
> Frederick Herzberg (1959, *The Motivation to Work*, with Mausner and Snyderman) asked engineers and accountants to describe times they felt exceptionally good and exceptionally bad about their jobs. The answers fell into two sets.
>
> **Hygiene factors** (extrinsic: company policy and administration, supervision, working conditions, salary, interpersonal relations, status, job security) prevent **dissatisfaction** but do not produce satisfaction.
>
> **Motivators** (intrinsic: achievement, recognition, the work itself, responsibility, advancement, growth) produce **satisfaction and motivation**.
>
> The opposite of satisfaction is **no satisfaction**, not dissatisfaction; the two are on separate scales.
>
> *(Herzberg 1959; Robbins & Coulter, chapter on motivating employees)*

![[16.3-10-herzberg.png|520]]
*Figure 11. The two continua of Herzberg's theory. Drawn from the definitions in this section.*

Herzberg's practical conclusion is **job enrichment** (Section 1.1): fix hygiene factors to remove dissatisfaction, then build motivators into the job. The method (recall of incidents) has been criticized because people credit themselves for good outcomes and blame the environment for bad ones.

> [!warning] Trap
> **Salary is a hygiene factor** in Herzberg's scheme. **Recognition and advancement are motivators.** A pay rise removes a source of dissatisfaction and, by the theory, does not make the work itself more motivating.

### 5.4 McClelland's needs theory

> [!info] Three needs
> David McClelland (*The Achieving Society*, 1961) held that three needs are learned from experience: **need for achievement (nAch)**, the drive to excel and to succeed against a standard; **need for affiliation (nAff)**, the wish for close, friendly relations; **need for power (nPow)**, the wish to make others behave as they would not otherwise.
>
> > High achievers prefer **moderately difficult goals**, want **immediate feedback** and take **personal responsibility**; they are not necessarily the best managers of large groups, which suit high nPow and low nAff.
>
> *(McClelland 1961; Robbins & Coulter, chapter on motivating employees)*

### 5.5 Vroom's expectancy theory

> [!info] Expectancy theory
> Victor Vroom (*Work and Motivation*, 1964) holds that a person is motivated to act when he believes that effort will lead to a good performance, that performance will be rewarded, and that the reward is valued. Three terms:
>
> **Expectancy (E):** the belief that effort leads to performance (0 to 1).
>
> **Instrumentality (I):** the belief that performance leads to a particular outcome or reward (0 to 1).
>
> **Valence (V):** the value the person puts on the outcome (it can be negative).
>
> $$M = E \times I \times V$$
>
> Where there are several outcomes, the force is $F = E \times \sum (I_j \times V_j)$.
>
> *(Vroom 1964; Robbins & Coulter, chapter on motivating employees)*

![[16.3-11-expectancy.png|520]]
*Figure 12. The three links of the expectancy chain, each with its question. Drawn from the definitions in this section.*

The product form means **a zero in any one factor gives zero motivation**: an engineer who is sure no amount of effort will meet an impossible schedule ($E = 0$) is not motivated by a large bonus. The management levers are training and resources (raise $E$), a visible link between results and rewards (raise $I$), and rewards the person actually wants (raise $V$).

> [!example] Worked Example 7. Expectancy theory
> **(a)** An engineer rates the chance that effort will produce an acceptable report as $E = 0.8$, the chance that an acceptable report earns a bonus as $I = 0.6$, and values the bonus at $V = 0.5$ on a 0 to 1 scale. Find the motivation. What if $I$ rises to 0.9?
>
> **(b)** An engineer is choosing between two efforts. **Overtime on the turbine retrofit:** $E = 0.9$; outcomes: a bonus ($I = 0.7$, $V = 6$) and promotion credit ($I = 0.5$, $V = 4$). **A PE review course:** $E = 0.6$; outcomes: a license salary ($I = 0.9$, $V = 9$) and recognition ($I = 0.8$, $V = 5$). Valences are on a 0 to 10 scale. Which is preferred?
>
> **Basis.** $M = E \times I \times V$ for one outcome; $F = E \sum (I V)$ for several. *(Built on Section 5.5; the numbers are illustrative.)*
>
> **(a)**
>
> $M = 0.8 \times 0.6 \times 0.5 = 0.24$
>
> With $I = 0.9$: $M = 0.8 \times 0.9 \times 0.5 = 0.36$, a $50\ \%$ increase from the single change in instrumentality.
>
> **(b) Overtime**
>
> $\sum (I V) = 0.7(6) + 0.5(4) = 4.2 + 2.0 = 6.2$
>
> $F = 0.9 \times 6.2 = 5.58$
>
> **PE review course**
>
> $\sum (I V) = 0.9(9) + 0.8(5) = 8.1 + 4.0 = 12.1$
>
> $F = 0.6 \times 12.1 = 7.26$
>
> > [!success] Answer
> > (a) $M = 0.24$; with $I = 0.9$, $M = 0.36$. (b) Overtime $5.58$ against course $7.26$: the engineer is more strongly drawn to the **review course**, even though the expectancy of success is lower, because the outcomes are valued more.

### 5.6 Equity theory

> [!info] Equity theory
> J. Stacy Adams (1963) holds that employees compare the **ratio of their outcomes to their inputs** with the same ratio of a **referent** (a peer, a former job, themselves in another period).
>
> $$\frac{O_{\text{self}}}{I_{\text{self}}} \;\text{versus}\; \frac{O_{\text{other}}}{I_{\text{other}}}$$
>
> Equal ratios give a sense of equity. Unequal ratios create tension, which the person reduces by changing inputs, changing outcomes, distorting perceptions, changing the referent, or leaving. **Outcomes** are pay, recognition, and benefits; **inputs** are effort, experience, education.
>
> *(Adams 1963; Robbins & Coulter, chapter on motivating employees)*

**Underpayment** leads to less effort or quality; the theory supports **internal pay equity** (Section 4.6) and fair procedure as well as fair amounts.

### 5.7 Goal-setting and reinforcement

> [!info] Goal-setting theory
> Edwin Locke (1968): **specific and difficult goals, when accepted, with feedback, produce higher performance** than "do your best" or easy goals. Commitment to the goal and self-efficacy (belief that one can do it) raise the effect. Participation in setting goals matters most when it raises acceptance. The practice form is MBO ([[Decision Making and Planning]]).
>
> *(Locke 1968; Robbins & Coulter, chapter on motivating employees)*

> [!info] Reinforcement theory
> B. F. Skinner's theory holds that behavior is a function of its consequences. **Positive reinforcement** rewards a desired behavior; **negative reinforcement** removes an unpleasant condition when it occurs; **punishment** adds an unpleasant consequence to an undesired behavior; **extinction** withdraws reinforcement.
>
> *(Skinner; Robbins & Coulter, chapter on motivating employees)*

> [!tip] Quick fact
> **Content theories:** Maslow, Alderfer, Herzberg, McClelland, McGregor. **Process theories:** Vroom, Adams, Locke. **Reinforcement:** Skinner. Negative reinforcement removes something unpleasant to raise a behavior; it is not punishment.

---

## 6. Leadership

> [!info] Leader and leadership
> A **leader** is someone who can influence others and who has managerial authority; **leadership** is the process of influencing a group toward the achievement of goals. Kotter's distinction: management copes with **complexity** (planning, organizing, controlling) while leadership copes with **change** (direction, alignment, motivation). A manager should lead, but not every leader holds a formal management position.
>
> *(Robbins & Coulter, chapter on leadership; Kotter 1990)*

Leadership theories fall into four families, in historical order: traits, behaviors, contingency, and the newer visionary and ethical views.

### 6.1 Trait theories

Early research sought the traits that set leaders apart: drive, the desire to lead, honesty, self-confidence, intelligence, job knowledge, and later emotional intelligence (Goleman). Traits do not guarantee leadership and ignore the situation, so behavior studies replaced them in the 1940s.

### 6.2 Behavioral theories

> [!info] Lewin's three styles
> Kurt Lewin and colleagues (1939) compared three leader styles. **Autocratic:** the leader decides and dictates and centralizes authority. **Democratic:** the leader involves the group in decisions and delegates, with feedback. **Laissez-faire:** the group has complete freedom and the leader gives little direction. Democratic groups were the most satisfied and kept working when the leader left the room; autocratic groups worked hard under watch and showed more hostility. Later work found no single best style.
>
> *(Lewin, Lippitt and White 1939; Robbins & Coulter, chapter on leadership)*

> [!info] Ohio State studies
> The Ohio State studies (late 1940s) found two independent dimensions of leader behavior. **Initiating structure:** the extent to which the leader defines and structures his own role and the roles of subordinates to attain goals (task orientation). **Consideration:** the extent to which the leader has relationships of mutual trust and respect for subordinates' ideas and feelings (people orientation).
>
> A leader **high in both** generally got good results, but not always.
>
> *(Stogdill, Hemphill and colleagues; Robbins & Coulter, chapter on leadership)*

![[16.3-19-ohio-state.png|440]]
*Figure 13. The Ohio State quadrants: initiating structure against consideration. Drawn from the definitions in this section.*

> [!info] University of Michigan studies
> The Michigan studies (Likert and colleagues) found two styles on **one continuum**. The **employee-oriented** leader emphasizes interpersonal relations and accepts individual differences; the **production-oriented** leader emphasizes the technical or task aspects of the job and sees workers as a means to get work done. Employee-oriented leaders were associated with higher group productivity and satisfaction.
>
> *(Likert 1961; Robbins & Coulter, chapter on leadership)*

> [!info] Managerial (Leadership) Grid
> Robert Blake and Jane Mouton (1964) plotted **concern for production** (horizontal, 1 to 9) against **concern for people** (vertical, 1 to 9). Five styles are named.
>
> - **1,1 Impoverished (impoverished management):** minimum effort for both.
> - **1,9 Country club:** high concern for people, low for production.
> - **9,1 Authority-compliance (task management):** high concern for production, low for people.
> - **5,5 Middle of the road:** adequate performance by balancing the two.
> - **9,9 Team management:** high for both; the style recommended as best.
>
> The first number is **production**, the second is **people**.
>
> *(Blake & Mouton 1964; Robbins & Coulter, chapter on leadership)*

![[16.3-12-managerial-grid.png|440]]
*Figure 14. The Managerial Grid with its five named positions. Drawn from the definitions in this section.*

### 6.3 Contingency theories

> [!info] Fiedler's contingency model
> Fred Fiedler (1967) held that group effectiveness depends on matching the **leader's style** to the **favorableness of the situation**.
>
> **Style** is measured by the **least preferred co-worker (LPC)** questionnaire. A leader who describes the least-preferred co-worker in relatively favorable terms (**high LPC**) is **relationship-oriented**; one who describes that person harshly (**low LPC**) is **task-oriented**. Style is taken as **fixed**; the situation must be changed to fit the leader.
>
> **Situation** has three variables: **leader-member relations** (good or poor), **task structure** (structured or unstructured), and **position power** (strong or weak). Combined, they give eight situations from very favorable to very unfavorable.
>
> **Finding:** task-oriented (low-LPC) leaders do best in **very favorable** and **very unfavorable** situations; relationship-oriented (high-LPC) leaders do best in **moderately favorable** situations.
>
> *(Fiedler 1967; Robbins & Coulter, chapter on leadership)*

![[16.3-14-fiedler.png|520]]
*Figure 15. The pattern of Fiedler's results. The curves are schematic, drawn to show the crossing described above.*

> [!info] Hersey and Blanchard situational leadership
> Paul Hersey and Kenneth Blanchard (1969) hold that the right style depends on the **readiness (maturity) of the followers**, their ability and willingness to do a task. As readiness rises, the leader should lower task behavior and, after a point, relationship behavior.
>
> | Readiness | Follower state | Leader style |
> |---|---|---|
> | R1 | unable and unwilling (or insecure) | **S1 Telling** (high task, low relationship) |
> | R2 | unable but willing (confident) | **S2 Selling** (high task, high relationship) |
> | R3 | able but unwilling (insecure) | **S3 Participating** (low task, high relationship) |
> | R4 | able and willing | **S4 Delegating** (low task, low relationship) |
>
> *(Hersey & Blanchard 1969; Robbins & Coulter, chapter on leadership)*

![[16.3-13-hersey-blanchard.png|520]]
*Figure 16. Follower readiness and the matching leader style, S1 to S4. Drawn from the table above.*

> [!info] Path-goal theory
> Robert House (1971) holds that the leader's job is to give followers the information, support and resources they need and to **clear the path** to their goals, linking the followers' goals to the organization's. It rests on expectancy theory. Four leader behaviors, chosen to fit the follower (ability, locus of control) and the task (structure, group):
>
> - **Directive:** schedules, rules, specific guidance. Fits an ambiguous task.
> - **Supportive:** concern for followers' needs. Fits stressful or boring work.
> - **Participative:** consults followers. Fits followers who want involvement.
> - **Achievement-oriented:** sets challenging goals and shows confidence. Fits capable followers.
>
> A leader can use **more than one** behavior, unlike Fiedler's fixed style.
>
> *(House 1971; Robbins & Coulter, chapter on leadership)*

### 6.4 Transformational, servant and other views

> [!info] Transactional and transformational leaders
> A **transactional** leader guides followers toward goals by clarifying roles and task requirements and by **exchanging** rewards for effort (contingent reward). A **transformational** leader inspires followers to **go beyond their self-interest** for the good of the organization, and changes their values and aims. James MacGregor Burns (1978) drew the distinction; Bernard Bass extended it. Transformational leadership **builds on** transactional leadership and does not replace it.
>
> The four elements of transformational leadership: **idealized influence** (charisma, a role model), **inspirational motivation** (a compelling vision), **intellectual stimulation** (challenging old assumptions), **individualized consideration** (coaching each follower).
>
> *(Burns 1978; Bass; Robbins & Coulter, chapter on leadership)*

> [!info] Servant leadership
> Robert Greenleaf (1970) described the **servant leader**, who puts the needs of followers, and of the community, first and sees leadership as service: listening, empathy, stewardship, and the growth of people. Authority is used sparingly and the leader's test is whether those served grow, become healthier and wiser, and are more likely to become servants themselves.
>
> *(Greenleaf 1970; Robbins & Coulter, chapter on leadership)*

Other named views are charismatic, visionary, authentic and ethical leadership. With engineers who know more than the leader, the effective bases are expertise, vision and participation rather than position.

### 6.5 Bases of power

> [!info] French and Raven's five bases of power
> John French and Bertram Raven (1959) named five sources of the power to influence others.
>
> | Base | Source | Type |
> |---|---|---|
> | **Legitimate** | the position, the right to command | formal |
> | **Reward** | control over rewards | formal |
> | **Coercive** | ability to punish or threaten | formal |
> | **Expert** | special skill or knowledge | personal |
> | **Referent** | identification with and admiration of the person | personal |
>
> Raven later (1965) added **informational** power (control over information). Legitimate, reward and coercive power come from the **position**; expert and referent power come from the **person**.
>
> *(French & Raven 1959; Robbins & Coulter, chapter on leadership)*

---

## 7. Teams

> [!info] Group and team
> A **group** is two or more interacting and interdependent individuals who come together to achieve particular goals. A **work team** is a group whose members work **intensely on a specific common goal** using their positive synergy, individual and mutual accountability, and complementary skills.
>
> Common types: **functional** (one department), **cross-functional** (members from several departments, typical of design and project work), **self-managed** (no outside supervisor), **task force or project team** (temporary), and **virtual** (linked by technology).
>
> *(Robbins & Coulter, chapter on teams)*

### 7.1 Tuckman's stages of group development

> [!info] Tuckman's stages
> Bruce Tuckman (1965) described four stages that a group passes through; he added a fifth in 1977.
>
> 1. **Forming:** members are unsure of roles, purpose and the leader; politeness and dependence on the leader.
> 2. **Storming:** conflict over roles, goals, and leadership; resistance to the leader's control.
> 3. **Norming:** close relations, cohesion, agreement on norms and roles.
> 4. **Performing:** the structure is fully functional and energy goes into the task.
> 5. **Adjourning:** the group winds up (for temporary groups such as project teams); attention shifts from the task to closure.
>
> *(Tuckman 1965; Tuckman & Jensen 1977; Robbins & Coulter, chapter on teams)*

![[16.3-15-tuckman.png|520]]
*Figure 17. The stages in order, with a schematic performance curve. The dip at storming is the point of the theory; the curve itself is illustrative.*

> [!tip] Quick fact
> Conflict belongs to **storming**; cohesion and norms to **norming**. Gersick's **punctuated equilibrium** model finds temporary groups settle into a pattern, then shift at about the midpoint of the time available.

Effective teams are small (5 to 12 members; larger groups lose cohesion and show **social loafing**), have complementary skills and clear goals (Belbin named nine team roles). **Groupthink** (Janis) is the pressure for agreement that overrides a realistic appraisal of alternatives.

### 7.2 Communication links in a team

If every member is to be able to communicate directly with every other member, the number of two-way links among $n$ people is

$$C = \frac{n(n-1)}{2}$$

This grows with the **square** of the team size, which is why large teams slow down and why Brooks (1975) argued that adding people to a late software project can make it later.

> [!example] Worked Example 8. Links in a growing team
> A design team of 8 engineers is to be enlarged to 12. Find the number of communication links before and after, and the increase.
>
> **Basis.** $C = n(n-1)/2$. *(Built on Section 7.2.)*
>
> $n = 8$: $C = 8 \times 7/2 = 28$
>
> $n = 12$: $C = 12 \times 11/2 = 66$
>
> **Increase:** $66 - 28 = 38$ links, or $38/28 = 136\ \%$.
>
> > [!success] Answer
> > 28 links rise to 66: a 50 % increase in people brings a 136 % increase in links.

---

## 8. Conflict

> [!info] Conflict
> **Conflict** is perceived incompatibility of goals, interests or ideas that results in opposition. Three views: the **traditional** view (conflict is bad and avoided), the **human relations** view (conflict is natural and inevitable), the **interactionist** view (a **minimum level** of conflict is needed to keep a group viable and creative). **Functional** conflict supports the group's goals and improves performance; **dysfunctional** conflict hinders it. By content: **task**, **relationship** and **process** conflict. Relationship conflict is almost always dysfunctional; low levels of task conflict can help.
>
> *(Robbins & Coulter, chapter on teams and conflict)*

### 8.1 Thomas-Kilmann conflict modes

> [!info] Thomas-Kilmann modes
> Kenneth Thomas and Ralph Kilmann (1974) described five ways of handling conflict, from two dimensions: **assertiveness** (concern for one's own goals) and **cooperativeness** (concern for the other's goals).
>
> | Mode | Assertive | Cooperative | Result | Use when |
> |---|---|---|---|---|
> | **Competing** | high | low | win-lose | quick decisive action; unpopular but vital actions; emergencies |
> | **Collaborating** | high | high | win-win | both concerns too important to compromise; to merge insights |
> | **Compromising** | medium | medium | split the difference | equal power; temporary settlement; time pressure |
> | **Avoiding** | low | low | lose-lose | trivial issue; to cool down; the cost of confronting exceeds the gain |
> | **Accommodating** | low | high | lose-win | the issue matters more to the other; to build goodwill; to preserve harmony |
>
> *(Thomas & Kilmann 1974; Robbins & Coulter, chapter on teams and conflict)*

![[16.3-16-thomas-kilmann.png|440]]
*Figure 18. The five modes on the assertiveness and cooperativeness axes. Drawn from the table above.*

The alternative names are **forcing** (competing), **smoothing** (accommodating), **withdrawal** (avoiding) and **problem solving** (collaborating).

Techniques: **superordinate goals**, **expanding resources**, **mediation** by a neutral party, **arbitration** (binding decision), **changing the structure**, and **negotiation** (distributive bargaining divides a fixed pie; integrative bargaining seeks win-win).

---

## 9. Communication

> [!info] Communication
> **Communication** is the transfer and understanding of meaning. Its process has these elements: a **sender** (source) who has a message; **encoding** into symbols; the **message**; a **channel** (the medium); **decoding** by the receiver; the **receiver**; **feedback** to the sender to confirm understanding; and **noise**, which is any disturbance that distorts the message.
>
> *(Robbins & Coulter, chapter on communication)*

![[16.3-17-communication-process.png|560]]
*Figure 19. The communication process with noise and feedback. Drawn from the elements named in this section.*

Channels are oral, written (memos, reports, specifications, drawings) and nonverbal. Feedback shows whether the receiver's understanding matches the sender's meaning. By **media richness** (Daft and Lengel), face to face is richest and numeric reports are leanest: use rich media for ambiguous or emotional messages.

### 9.1 Barriers to effective communication

| Barrier | Description |
|---|---|
| Filtering | The sender manipulates information so that the receiver sees it more favorably (typical of upward reports) |
| Selective perception | The receiver sees and hears according to own needs, motivations, and experience |
| Information overload | More information than can be processed; messages are ignored or lost |
| Emotions | A receiver who is upset interprets the message differently |
| Language | Words, jargon and technical terms mean different things to different people |
| Defensiveness | The receiver feels threatened and reacts with attacks or silence |
| Nonverbal inconsistency | Body language contradicts the words |
| Communication apprehension | Anxiety that blocks oral or written communication |
| Status and distance | Rank, physical separation and cultural difference distort or stop the flow |

*(Robbins & Coulter, chapter on communication)*

Remedies: **use feedback**, **simplify language**, **active listening** (paraphrasing, not interrupting), **constrain emotions**, watch **nonverbal cues**. Engineers add **technical jargon** with non-technical readers and reports that bury the conclusion; write for the reader's decision, conclusion first.

### 9.2 Organizational communication

- **Formal channels** follow the chain of command: **downward** (policies, instructions, goals), **upward** (reports, suggestions, grievances), **lateral** or horizontal (coordination between peers), and **diagonal** (across both level and function).
- **Informal:** the **grapevine** carries rumor and news; it is fast and cannot be eliminated.
- **Networks** (small groups): the **chain**, the **wheel** (a leader at the hub) and the **all-channel** (everyone with everyone). The wheel is fast for simple tasks; the all-channel suits complex problems and gives the highest satisfaction.

![[16.3-20-communication-networks.png|520]]
*Figure 20. Chain, wheel and all-channel networks of five people. The link counts are 4, 4 and $n(n-1)/2 = 10$. Drawn from the definitions above.*

---
## 10. Self-checks

> [!question]- 1. A team member takes technical direction from the manager of the engineering department and schedule direction from the manager of Project B. Which structure is this, which principle does it give up, and what is its main weakness?
> > [!success]- Answer
> > A **matrix** structure. It gives up **unity of command** by design. The main weakness is dual authority: conflicting orders and power struggles between the functional and project managers. A projectized structure would have one boss.

> [!question]- 2. A firm with 1,000 operatives and a span of 10 is reorganized to a span of 5. Without computing the whole hierarchy, say what happens to the number of levels of management and to the cost of supervision, and give the number of levels in each case.
> > [!success]- Answer
> > $L = \ln 1000/\ln 10 = 3$ levels at span 10 and $\ln 1000/\ln 5 = 4.29$, so 5 levels (rounding up) at span 5. A narrower span adds levels and managers, raising supervision cost and slowing communication, in return for closer supervision.

> [!question]- 3. Why does expectancy theory predict zero motivation for a very valuable reward that the person thinks is unreachable?
> > [!success]- Answer
> > Because $M = E \times I \times V$ is a product. If the person believes effort cannot produce the performance, $E = 0$ and $M = 0$ whatever the valence. Management should raise $E$ by training, resources, and realistic targets.

> [!question]- 4. A new project team of capable engineers is arguing about who leads and what the design goals are. Name the stage, the leader style that Hersey and Blanchard would suggest for followers who are able but unsure, and the Thomas-Kilmann mode that aims at a lasting solution.
> > [!success]- Answer
> > **Storming** (Tuckman). For able but unwilling or insecure followers (R3) the style is **S3 participating** (low task, high relationship). The mode aimed at a lasting win-win solution is **collaborating** (problem solving).

> [!question]- 5. A department has 36 engineers at the start of the year and 44 at the end, and 8 leave during the year. What is the turnover, and is it by itself good or bad?
> > [!success]- Answer
> > Average headcount $= (36 + 44)/2 = 40$; turnover $= 8/40 = 20\ \%$. The rate alone does not say: it is **functional** if the leavers were poor performers and **dysfunctional** if they were the best engineers. The cost lies in recruiting, training and lost output.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Most items on this lesson are recognition: a name, a theory, a structure, a style, a stage. A few are short calculations. The bank filed under this course holds little on the organizing and leading theories themselves; its nearest content is the **labor-relations vocabulary** (collective bargaining, shop types, seniority, pay terms) and the forms of **business organization**. The patterns below follow the standard board treatment, and Pattern 10 covers the labor terms that the bank does ask.

### Pattern 1. Who said it? (name to theory)

**Spot it.** The stem gives a theory, a model or a term, and asks the author, or gives the author and asks the theory.

**3-Minute Steps.**
1. Match the cue to the name. Hierarchy of needs: **Maslow**. ERG: **Alderfer**. Hygiene and motivators: **Herzberg**. Theory X and Y: **McGregor**. Theory Z: **Ouchi**. nAch, nAff, nPow: **McClelland**. Expectancy, $E \times I \times V$: **Vroom**. Equity, inputs and outputs: **Adams**. Goal-setting: **Locke**. Reinforcement: **Skinner**. Mechanistic and organic: **Burns and Stalker**. Span and relationships: **Graicunas**. LPC: **Fiedler**. Readiness, telling or selling: **Hersey and Blanchard**. Path-goal: **House**. Managerial grid: **Blake and Mouton**. Initiating structure and consideration: **Ohio State**. Employee- and production-oriented: **Michigan**. Transformational: **Burns** (Bass). Servant: **Greenleaf**. Five bases of power: **French and Raven**. Forming and storming: **Tuckman**. Five conflict modes: **Thomas and Kilmann**. Job characteristics: **Hackman and Oldham**.
2. For autocratic, democratic and laissez-faire, the name is **Lewin**.

**Traps and conventions.** Vroom (expectancy) and the Vroom-Yetton leader-participation model are two different works. Burns and Stalker (organizations) differ from Burns (transformational leader). Herzberg's hygiene is **extrinsic**; motivators are **intrinsic**.

**Sanity check.** Process theories (Vroom, Adams, Locke) explain how; content theories (Maslow, Herzberg, McClelland) say what.

### Pattern 2. Which structure is this?

**Spot it.** A short description of reporting lines or the chart.

**3-Minute Steps.**
1. Two bosses, or "dual reporting": **matrix**.
2. Groups by specialty (engineering, production, finance): **functional**.
3. Self-contained units each with its own functions, by product or territory: **divisional** (product or geographic).
4. Team dedicated to one project, disbanded at its end, project manager with full authority: **projectized**.
5. Rigid rules, narrow tasks, centralized, stable environment: **mechanistic**; flexible, few rules, wide spans, dynamic environment: **organic**.
6. Advice with no command: **staff**; command down the chain: **line**; limited command inside one specialty: **functional authority**.

**Traps and conventions.** A matrix is **not** projectized. Decentralized is not the same as divisional.

**Sanity check.** Matrix: the member has two bosses. Functional: one boss and a specialty. Projectized: one boss and one project.

### Pattern 3. Span of control, levels, managers

**Spot it.** "Number of operatives, span of control, how many levels or managers".

**3-Minute Steps.**
1. Levels: $L = \ln N/\ln s$ (round **up** if not exact).
2. Managers: $M = (s^{L} - 1)/(s - 1)$ for an exact pyramid; otherwise divide by $s$ and round up at each level, then add the levels.
3. Check: $N + M - 1 = sM$ for an exact pyramid.
4. Graicunas: $R = n(2^{n-1} + n - 1)$.

**Traps and conventions.** Count the **managers only**, not the operatives. "Levels" may be asked with or without the operative level; read the stem. At $s = 1$ the geometric-series formula fails.

**Sanity check.** Doubling the span must remove levels (4,096 operatives: span 4 gives 6 levels, span 8 gives 4).

### Pattern 4. Expectancy (Vroom)

**Spot it.** Probabilities of effort leading to performance, performance leading to reward, and a value of reward.

**3-Minute Steps.**
1. One outcome: $M = E \times I \times V$.
2. Several outcomes: $F = E \sum (I V)$.
3. Compare options by the larger $F$.

**Traps and conventions.** $E$ and $I$ lie between 0 and 1; $V$ may be negative. Any factor of zero gives zero. Do **not** add $E + I + V$.

**Sanity check.** Result cannot exceed the largest valence.

### Pattern 5. Maslow, Herzberg, McGregor classification

**Spot it.** A workplace feature or situation, and the options are a need level, a factor type or X and Y.

**3-Minute Steps.**
1. Pay, conditions, supervision, policy, security: **hygiene** and **lower-order** needs.
2. Recognition, achievement, advancement, the work itself, growth: **motivator** and **higher-order**.
3. Controls, threats, close supervision: **Theory X**; participation, autonomy, responsibility: **Theory Y**.
4. A learned need (achievement, affiliation, power): **McClelland**.

**Traps and conventions.** Herzberg's opposite of satisfaction is **no satisfaction**. A satisfied need does not motivate (Maslow). Status is hygiene.

**Sanity check.** If the item can be removed to cause anger but adding it does not delight, it is hygiene.

### Pattern 6. Leadership style identification

**Spot it.** A leader's behavior or the follower's state and the options are style names.

**3-Minute Steps.**
1. Grid pair: **first number production, second number people**: 9,1 authority-compliance; 1,9 country club; 1,1 impoverished; 5,5 middle; 9,9 team.
2. Follower **unable and unwilling**: **telling**; **unable but willing**: **selling**; **able but unwilling**: **participating**; **able and willing**: **delegating**.
3. LPC: low-LPC leaders are task-oriented and best in the **extremes** (very favorable, very unfavorable); high-LPC is relationship-oriented and best in the middle.
4. "Beyond self-interest", vision, charisma: **transformational**; exchange of reward for effort: **transactional**; followers' growth first: **servant**.

**Traps and conventions.** Hersey and Blanchard rename the cells S1 to S4 and R1 to R4; read the stem for the readiness first. Fiedler holds the style fixed.

**Sanity check.** As followers mature, task behavior falls first.

### Pattern 7. Power, group stage, conflict mode

**Spot it.** The source of an influence, a group behavior, or a way of handling a disagreement.

**3-Minute Steps.**
1. Power: position gives **legitimate**, control of pay and promotion gives **reward**, threat gives **coercive**, knowledge gives **expert**, admiration gives **referent**.
2. Stage: confusion, politeness: **forming**; conflict: **storming**; norms and cohesion: **norming**; output: **performing**; ending: **adjourning**.
3. Mode: win-lose: **competing**; win-win: **collaborating**; split: **compromising**; avoidance: **avoiding**; yield: **accommodating**.

**Traps and conventions.** Compromise is not collaboration: neither side gets all it wants. Avoiding is the only lose-lose mode.

**Sanity check.** Count: 5 bases, 5 stages (with adjourning), 5 modes.

### Pattern 8. Staffing terms and short calculations

**Spot it.** "Job analysis", "halo", "turnover", "compa-ratio", "how many to hire".

**3-Minute Steps.**
1. Duties and conditions: **job description**; the qualifications required: **job specification**.
2. One trait colors all: **halo**; all ratings high: **leniency**; all average: **central tendency**; recent events: **recency**.
3. Hires $=$ demand $-$ current $\times (1 -$ attrition$)$.
4. Turnover $=$ separations $/$ average headcount $\times 100$.
5. Compa-ratio $=$ pay $/$ midpoint.
6. Weighted appraisal $= \sum w_i r_i$.

**Traps and conventions.** Use **average** headcount for turnover. Training is for the **current** job, development for the **future**. Enlargement is horizontal, enrichment is vertical.

**Sanity check.** Hires cannot be negative; if supply exceeds demand the answer is a reduction.

### Pattern 9. Communication links and barriers

**Spot it.** A team size, or a message that was distorted.

**3-Minute Steps.**
1. Links $= n(n-1)/2$.
2. Sender manipulates for a better impression: **filtering**; sees what he expects: **selective perception**; too much data: **overload**; jargon: **language**.
3. A check that the message was understood: **feedback**.

**Traps and conventions.** Links count **pairs**, not people.

**Sanity check.** 8 people: 28 links; 12 people: 66.

### Pattern 10. Labor-relations terms (the bank's own subject)

**Spot it.** A definition about unions, pay for unworked time, seniority or grievances.

**3-Minute Steps.**
1. Match the cue to Section 4.8: bargaining over wages is **collective bargaining**; union-only hiring is **closed shop**; pay for unworked effort is **featherbedding**; dues deducted by the employer is **checkoff**; final grievance step is **arbitration**.
2. Reported and sent home: **call-in**; recalled after the day: **call-back**; lost to shortage or breakdown: **down-time**; premises and gate travel: **portal-to-portal**.
3. Seniority by department, whole company, or outside service: **departmental, plant-wide, synthetic**.

**Traps and conventions.** Reviewer definitions of open and closed shop differ in wording from current statute; follow the reviewer wording on the board and keep the statute for [[ME Laws, Ethics, Codes and Standards Overview|ME Laws, Ethics, Codes and Standards]].[^open-shop] Forms of business (sole proprietorship, partnership, corporation) are in [[Foundations of Engineering Management]].

**Sanity check.** Call-in is **before** the work; call-back is **after** the regular day.

---

## Appendix A. Formula sheet

| Item | Relation | Notes |
|---|---|---|
| Operatives from span and levels | $N = s^{L}$ | exact pyramid |
| Levels of management | $L = \ln N/\ln s$ | round up if not exact |
| Number of managers | $M = (s^{L}-1)/(s-1)$ | $N + M - 1 = sM$ |
| Uneven hierarchy | $\lceil N/s \rceil$, then repeat to 1 | sum the levels |
| Graicunas relationships | $R = n(2^{n-1} + n - 1)$ | $n$ subordinates |
| Expectancy, one outcome | $M = E \times I \times V$ | $E, I \in [0, 1]$ |
| Expectancy, several outcomes | $F = E \sum (I_j V_j)$ | compare options |
| Equity | $O_s/I_s$ against $O_o/I_o$ | equal ratios, equity |
| Net hiring requirement | $\text{demand} - \text{current}(1 - a)$ | $a$ attrition rate |
| Weighted appraisal score | $S = \sum w_i r_i$ | $\sum w_i = 1$ |
| Midpoint, range spread | $(\max+\min)/2$; $(\max-\min)/\min$ | pay grade |
| Compa-ratio | $\text{pay}/\text{midpoint}$ | 1.00 = midpoint |
| Turnover | $\text{separations}/\text{average headcount} \times 100\ \%$ | average = mean of start and end |
| Communication links | $C = n(n-1)/2$ | pairs |

## Appendix B. Board traps

1. **Responsibility and accountability.** Authority can be delegated; **ultimate accountability stays with the manager**.
2. **Staff versus line.** Staff advise; they command only their own unit. **Functional authority** is the narrow exception.
3. **Matrix versus projectized.** Matrix has two bosses; projectized has one.
4. **Span of control.** Wide span, flat structure, fewer managers. Round levels **up**.
5. **Graicunas.** Relationships grow faster than the number of subordinates (the formula includes $2^{n-1}$).
6. **Job enlargement versus enrichment.** Enlargement is more tasks at the same level; enrichment is more control.
7. **Herzberg's salary.** Salary is **hygiene**, not a motivator. The opposite of satisfaction is no satisfaction.
8. **Maslow's satisfied need.** A satisfied need does not motivate.
9. **Vroom's product.** A zero in $E$, $I$ or $V$ gives zero motivation; the factors are multiplied, never added.
10. **Negative reinforcement versus punishment.** Negative reinforcement removes something unpleasant to **raise** a behavior.
11. **Grid order.** The first number is **production**, the second **people**: 9,1 is authority-compliance, 1,9 is country club.
12. **Fiedler.** Style is fixed; the situation must change. Task-oriented leaders win at both extremes.
13. **Compromising versus collaborating.** A split of the difference is compromise; collaboration enlarges the gain.

## Appendix C. Source index

The collection holds no engineering management textbook text; all material above is taught from standard references and cited by chapter or by year. **Page numbers were not checked in the cloud**; the citations below are chapter-level only.

| Source | Used in sections |
|---|---|
| Robbins and Coulter, *Management*, chapter on organizational structure and design | 1, 2, 3 |
| Robbins and Coulter, *Management*, chapter on human resource management | 4 |
| Robbins and Coulter, *Management*, chapter on motivating employees | 5 |
| Robbins and Coulter, *Management*, chapter on leadership | 6 |
| Robbins and Coulter, *Management*, chapters on teams and conflict, and on communication | 7, 8, 9 |
| Morse and Babcock, *Managing Engineering and Technology*, chapters on organizing and leading technical organizations | 1, 2, 4, 6 |
| PMI, *PMBOK Guide*, 6th edition, chapter on organizational influences (table of structure influences on projects) | 2.3 to 2.5 |
| Burns and Stalker (1961); Smith (1776); Fayol (1916); Graicunas (1933) | 1, 3 |
| Maslow (1943); Alderfer (1969); Herzberg (1959); McGregor (1960); Ouchi (1981); McClelland (1961); Vroom (1964); Adams (1963); Locke (1968) | 5 |
| Lewin (1939); Likert (1961); Blake and Mouton (1964); Fiedler (1967); House (1971); Hersey and Blanchard (1969); Burns (1978); Greenleaf (1970); French and Raven (1959) | 6 |
| Tuckman (1965, 1977); Thomas and Kilmann (1974); Janis; Brooks (1975) | 7, 8 |

Figure basis: Figures 1 to 20 are drawn for this pack from the definitions and numbers above; Figures 2 and 20 use the computed counts of Worked Examples 1 and 8.

[^maslow-evidence]: Maslow offered the hierarchy as a theory of personality, not as a result of workplace research, and later studies have not found five distinct needs satisfied strictly in order. The pack states it as Maslow's model. *(Robbins & Coulter, chapter on motivating employees)*
[^open-shop]: Board reviewers define an **open shop** as one with non-union employees or where the union is not recognized. Modern texts define it as a workplace where union membership is not a condition of employment (union and non-union workers may both be employed). The reviewer wording and the modern wording agree on the point that membership is not required. The statutes on union security are a matter for the Philippine Labor Code and the ME Laws pack. *(Standard labor-relations texts; Philippine board reviewers)*
