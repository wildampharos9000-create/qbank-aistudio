---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Management
semester: 2nd Year - 2nd Semester
topic: "Management & organization"
subtopic:
  - Management Theory
  - Roles & Functions
concepts:
  - Decision-making process, programmed and non-programmed decisions, bounded rationality
  - Weighted decision matrix
  - Brainstorming, nominal group technique, Delphi
  - Decisions under certainty, risk and uncertainty
  - Maximax, maximin, Hurwicz, minimax regret, Laplace, expected value, EVPI
  - Linear programming, feasible region, corner points, shadow price
  - M/M/1 queue, utilization, Lq, L, Wq, W, Little's law
  - Simulation
  - Strategic, tactical and operational planning, vision, mission, goals, MBO, SMART goals
  - SWOT analysis, Porter's Five Forces
  - Forecasting, moving average, exponential smoothing, trend projection, MAD, MSE
sources:
  - "Robbins & Coulter, Management, chapters on decision making, foundations of planning, strategic management (chapters only)"
  - "Morse & Babcock, Managing Engineering and Technology, chapters on decision making, planning and forecasting (chapters only)"
  - "Taha, Operations Research: An Introduction, chapters on linear programming, decision analysis and queuing (chapters only)"
  - "Heizer & Render, Operations Management, chapter on forecasting and supplement on linear programming (chapters only)"
  - "Stevenson, Operations Management, chapter on forecasting (chapter only)"
status: unread
board-subject: MESL
tags:
  - decision-making
  - payoff-table
  - linear-programming
  - queuing
  - planning
  - forecasting
needs:
  - "[[Foundations of Engineering Management]]"
  - "[[Evaluating Engineering Alternatives]]"
---

# Decision Making and Planning

> [!abstract] Overview
> - **Section 1:** the decision-making process, programmed and non-programmed decisions, bounded rationality and satisficing, a weighted decision matrix, and the three group techniques (brainstorming, nominal group, Delphi).
> - **Section 2:** decisions under certainty, risk and uncertainty. One payoff table is solved by maximax, maximin, Hurwicz (with alpha), minimax regret and Laplace, then by expected value and EVPI.
> - **Section 3:** linear programming: formulation, the graphical solution with a drawn feasible region, corner points, and shadow prices.
> - **Section 4:** the M/M/1 queue (utilization, Lq, L, Wq, W) with two worked examples, and simulation in one paragraph.
> - **Section 5:** planning: strategic, tactical and operational levels, vision, mission, goals, MBO, SMART goals, SWOT and Porter's Five Forces.
> - **Section 6:** forecasting: Delphi and other qualitative methods, simple and weighted moving averages, exponential smoothing, least-squares trend projection, and the error measures MAD and MSE.
> - **Worked examples:** eleven, all with numbers computed in Python. They are built on the relations of each section (the source texts give the relations; the numbers are this pack's own).

**Sources.** The decision, planning and forecasting material follows the standard management and operations texts: Robbins and Coulter, *Management*; Morse and Babcock, *Managing Engineering and Technology*; Heizer and Render and Stevenson, *Operations Management*. Linear programming, decision analysis and queuing follow Taha, *Operations Research: An Introduction*. Citations are to chapter topic only, for example *(Taha, queuing chapter)*; the printed page numbers are not given. Appendix C lists them.

**How to read this pack.** Sections 1 and 5 are description: terms, who said what, and what the board asks as a definition. Sections 2, 3, 4 and 6 are calculation. Every calculation in them reduces to a short procedure, repeated in the Solving Guide before Appendix A. Expected value and decision trees are developed in [[Replacement, Breakeven and Risk]] and are used here without repeating the tree-folding method.

**Assumed background.** Probability and expected value ([[Replacement, Breakeven and Risk]]), simple algebra of straight lines, and the five management functions of [[Foundations of Engineering Management]]. The later packs of the course continue from here: [[Organizing, Staffing and Leading]] (the organization that carries out the plans), [[Controlling and Project Management]] (the control step that closes the planning cycle, and CPM/PERT), and [[Managing Engineering Operations and Innovation]] (inventory and capacity decisions that use the models below).

---

## 1. The decision-making process

A **decision** is a choice among two or more alternatives. Management is often described as continuous decision making, because planning, organizing, staffing, leading and controlling each consist of choices *(Robbins & Coulter, decision-making chapter)*.

### 1.1 The steps

The textbook rational model has seven steps *(Robbins & Coulter, decision-making chapter; Morse & Babcock, decision-making chapter)*.

![[16.2-01-decision-process.png|620]]
*Fig. 1. The seven steps of the rational decision process and Simon's four phases. Steps 1 to 5 are analysis; steps 6 and 7 turn the choice into results.*

1. **Identify the problem.** A problem is a gap between the existing state and the desired state. Stating the symptom as the problem ("the pump keeps failing") leads to the wrong alternatives; the problem is the cause once found.
2. **Identify the decision criteria.** What counts: cost, delay, reliability, safety, effect on staff. Criteria that all matter equally are rare, so the next step attaches a weight to each.
3. **Allocate weights to the criteria.** A weight is a number (often summing to 1.0, or 1 to 10) showing relative importance.
4. **Develop the alternatives.** List the feasible courses of action. "Do nothing" belongs in the list.
5. **Analyze the alternatives.** Rate each alternative on each criterion, using the quantitative models of Sections 2 to 4 where numbers exist.
6. **Select an alternative.** Choose the one that scores best.
7. **Implement, then evaluate the result.** Put the choice into effect, then compare the outcome with the problem of step 1. If the gap is still open, return to step 1 or step 3.

> [!info] Herbert Simon's phases
> **Herbert Simon** divided decision making into **intelligence** (finding the problem), **design** (generating alternatives), **choice** (selecting one) and, in later versions, **review**. *(Morse & Babcock, decision-making chapter; attribution from standard management texts, not checked against a primary source.)*

> [!tip] Quick fact
> - Board wording for the first step: **identify (define) the problem**. The last step: **evaluate the decision's effectiveness**.
> - "Decision criteria" are the factors that matter; "weights" say how much. Alternatives come after criteria in the textbook order.

### 1.2 Programmed and non-programmed decisions

Simon separated decisions by how well-structured the problem is *(Robbins & Coulter, decision-making chapter)*.

![[16.2-02-programmed-nonprogrammed.png|620]]
*Fig. 2. Programmed decisions apply a rule to a routine problem; non-programmed decisions are one-off and unstructured.*

> [!info] Programmed decision
> A **programmed decision** is a repetitive decision that can be handled by a routine approach: a **procedure**, a **rule** or a **policy** already covers it. The problem is well structured, the goal is clear and the information is complete.
>
> Example: reorder a stock item when the quantity on hand falls to the reorder point; approve a standard leave application.

> [!info] Non-programmed decision
> A **non-programmed decision** is a unique, non-recurring decision that needs a custom-made solution. The problem is **ill-structured**: information is ambiguous or incomplete and judgment is required.
>
> Example: build a second plant; enter a new market; reorganize after a merger.

Three related distinctions appear in the same chapters:

- **Procedure:** a series of sequential steps. **Rule:** an explicit statement that tells a manager what to do or not do, with no discretion. **Policy:** a guideline that sets the boundary of a decision and leaves some discretion.
- **Position in the hierarchy:** lower and middle managers face mostly programmed decisions, top managers mostly non-programmed ones.
- **Standing plans** (policies, rules, procedures) are the planning tool for programmed decisions, **single-use plans** (programs, projects, budgets) for non-programmed ones (Section 5.1).

> [!tip] Quick fact
> - **Programmed = routine, rule-governed, structured.** **Non-programmed = novel, unstructured, judgment.** The pair comes from Herbert Simon.
> - A decision made under **certainty** is usually programmed; under **uncertainty**, non-programmed.

### 1.3 Bounded rationality and satisficing

The rational model assumes a decision maker who knows every alternative, can rank them without error and will take the best. Simon called this **economic man**. Real managers are limited by time, information and the capacity of the mind, so they act within **bounded rationality**: they are rational, but within limits *(Robbins & Coulter, decision-making chapter)*.

> [!info] Bounded rationality and satisficing
> **Bounded rationality** is decision making that is rational but limited by an individual's ability to process information. A manager who is boundedly rational **satisfices**: the manager accepts the **first alternative that is good enough** instead of searching for the best.
>
> *(Simon; Robbins & Coulter, decision-making chapter)*

Three consequences follow, each of which the board asks as a definition:

- **Satisficing** replaces optimizing. The search stops at the first alternative that meets the criteria.
- **Escalation of commitment:** a manager keeps funding a failing choice after evidence that it is wrong, because the manager made the original decision.
- **Intuition:** an unconscious process of experience-based judgment. It is faster than analysis, and an experienced manager's intuition is usually a compressed form of earlier analysis. It supplements, and does not replace, the numerical models.

### 1.4 Weighted decision matrix

When the criteria cannot all be reduced to money, the analysis of step 5 is done in a **weighted decision matrix** (weighted scoring model). Each alternative is scored on each criterion, the score is multiplied by the weight and the products are added *(Morse & Babcock, decision-making chapter)*.

$$S_j=\sum_{i} w_i\,r_{ij}\qquad \sum_i w_i=1$$

where $w_i$ is the weight of criterion $i$ and $r_{ij}$ the rating of alternative $j$ on that criterion.

> [!example] Worked Example 1. Selecting a supplier of pump seals by weighted scoring
> Three suppliers are rated 1 (poor) to 10 (excellent) on cost, reliability, delivery and after-sales service. The weights are 0.40, 0.30, 0.20 and 0.10.
>
> | Criterion | Weight | Supplier A | Supplier B | Supplier C |
> |---|---|---|---|---|
> | Cost | 0.40 | 7 | 9 | 6 |
> | Reliability | 0.30 | 8 | 6 | 9 |
> | Delivery | 0.20 | 6 | 8 | 7 |
> | Service | 0.10 | 9 | 5 | 7 |
>
> **Basis.** Own board-style example built on the weighted-sum relation above.
>
> **Step 1. Weighted sums.**
>
> $S_A=0.40(7)+0.30(8)+0.20(6)+0.10(9)=2.8+2.4+1.2+0.9=7.3$
>
> $S_B=0.40(9)+0.30(6)+0.20(8)+0.10(5)=3.6+1.8+1.6+0.5=7.5$
>
> $S_C=0.40(6)+0.30(9)+0.20(7)+0.10(7)=2.4+2.7+1.4+0.7=7.2$
>
> **Step 2. Sensitivity to the weights.** If reliability matters most (weights 0.20, 0.50, 0.20, 0.10):
>
> $S_A=1.4+4.0+1.2+0.9=7.5$, $S_B=1.8+3.0+1.6+0.5=6.9$, $S_C=1.2+4.5+1.4+0.7=7.8$
>
> > [!success] Answer
> > Supplier **B** (7.5) with the first weights. With reliability weighted 0.50 the choice changes to Supplier **C** (7.8). The ranking depends on the weights, so the weights, and not only the scores, must be defended.

> [!tip] Quick fact
> - Weighted decision matrix: **score x weight, summed**. Weights add to 1.0 (or 100 %).
> - It turns qualitative criteria into one number but hides the **judgment in the weights**; always test a change in weights.

### 1.5 Group decision techniques

Groups bring more information and more acceptance of the result, and they take more time. They are also open to **groupthink**, in which the wish for agreement overrides realistic appraisal of alternatives *(Robbins & Coulter, decision-making chapter)*. Four techniques limit the weaknesses of an unstructured meeting.

> [!info] Brainstorming
> **Brainstorming** is an idea-generating technique in which members offer as many alternatives as possible and **criticism is not allowed** during the session. Popularized by **Alex Osborn**; its rules are no criticism, welcome unusual ideas, aim for quantity, build on others' ideas, and evaluate later.
>
> *(Robbins & Coulter, decision-making chapter; Osborn attribution from general sources, not checked.)*

> [!info] Nominal group technique (NGT)
> The **nominal group technique** restricts discussion during decision making, which is the origin of the word "nominal": the group exists in name only during the idea phase. The members meet face to face, and the steps are *(Robbins & Coulter, decision-making chapter)*:
>
> 1. Each member writes ideas **silently and independently**.
> 2. Each idea is presented in turn, **round-robin**, and recorded, with no discussion yet.
> 3. The group discusses each idea for clarity only.
> 4. Each member **ranks or votes** privately; the highest total wins.
>
> NGT is credited to **Delbecq and Van de Ven** (general sources, not checked here).

> [!info] Delphi technique
> The **Delphi technique** is a group process in which **experts who never meet** answer a series of questionnaires. A coordinator collects the answers, summarizes them and returns the summary, anonymously, for another round; rounds repeat until the answers converge. It originated at the **RAND Corporation** in the 1950s (general sources, not checked here) *(Morse & Babcock, forecasting chapter)*.

![[16.2-03-delphi-rounds.png|620]]
*Fig. 3. Delphi rounds. No expert knows who gave which answer, so rank, personality and persuasion cannot steer the result.*

| Technique | Meeting | Idea phase | Evaluation | Main advantage | Main weakness |
|---|---|---|---|---|---|
| Brainstorming | Face to face | Spoken, criticism banned | Later, separate | Many ideas, creativity | Produces ideas only; no decision |
| Nominal group | Face to face | Written silently, then listed | Private ranking, vote | Everyone contributes, no dominance | Slower; one topic at a time |
| Delphi | **None** (questionnaires) | Written, anonymous | Statistical summary | Experts at a distance, no pressure | Slow, needs a coordinator |

> [!tip] Quick fact
> - **Brainstorming: no criticism.** **NGT: silent writing, then ranking.** **Delphi: experts do not meet, anonymous rounds.**
> - Groupthink is cured by: devil's advocate, outside experts, anonymous input, or splitting the group.
> - Delphi is the qualitative forecasting method of Section 6.1 as well as a decision technique.

---

## 2. Decisions under certainty, risk and uncertainty

The quantitative models of step 5 depend on how much is known about the future. Taha and the operations texts separate three conditions *(Taha, decision analysis chapter; Robbins & Coulter, decision-making chapter)*.

| Condition | What is known | Method |
|---|---|---|
| **Certainty** | The outcome of each alternative is known | Compare the outcomes; choose the best (often an optimization such as LP, Section 3) |
| **Risk** | The outcomes are not known, but their **probabilities** are | Expected value, decision tree ([[Replacement, Breakeven and Risk]]) |
| **Uncertainty** | The outcomes are not known and **no probabilities** are available | Maximax, maximin, Hurwicz, minimax regret, Laplace |

### 2.1 The payoff table

A **payoff table** (payoff matrix) lists the alternatives (decisions the manager controls) as rows, the **states of nature** (future events the manager does not control) as columns, and the payoff for each pair in the cells.

The table used through the rest of Section 2 is a capacity decision. A manufacturer will build a Large, a Medium or a Small plant, and demand will be Strong, Moderate or Weak. The payoffs are annual profit in PHP million, so larger is better. Probabilities are not given until Worked Example 3.

| Alternative | Strong demand | Moderate demand | Weak demand |
|---|---|---|---|
| Large plant | 200 | 90 | -80 |
| Medium plant | 140 | 100 | -10 |
| Small plant | 70 | 60 | 30 |

*Payoff table of Section 2 (own board-style data built on Taha's payoff-table format).*

> [!tip] Quick fact
> - Rows are what the manager **chooses**; columns are what **nature** does. Read across a row for one alternative, down a column for one state.
> - A row that is no better than another in every column is **dominated** and is dropped before any criterion is applied.
> - For a **profit** table the rules below take the largest; for a **cost** table they take the smallest (Worked Example 4).

### 2.2 The five criteria under uncertainty

With no probabilities, the choice depends on the manager's attitude to risk. Each of the five rules below is the best choice for one attitude. The rules are in Taha's decision-analysis chapter and the operations-research texts; the names are board vocabulary.

> [!info] Maximax (optimistic)
> **Maximax:** find the best payoff of each alternative, then choose the alternative whose best is largest. The gambler's rule; it ignores the downside.
>
> $\max_j\ \big(\max_i\ a_{ij}\big)$

> [!info] Maximin (Wald, pessimistic)
> **Maximin:** find the worst payoff of each alternative, then choose the alternative whose worst is largest. The conservative rule; it protects against the worst case and ignores the upside. For a **cost** table the same attitude is **minimax**: minimize the largest cost.
>
> $\max_j\ \big(\min_i\ a_{ij}\big)$

> [!info] Hurwicz (coefficient of optimism)
> **Hurwicz:** weigh the best and worst payoffs of each alternative with a **coefficient of optimism** $\alpha$, $0\le\alpha\le1$, and choose the largest weighted value.
>
> $H_j=\alpha\,(\text{best})_j+(1-\alpha)\,(\text{worst})_j$
>
> $\alpha=1$ is maximax and $\alpha=0$ is maximin. Credited to **Leonid Hurwicz** (general sources, not checked here); some texts call $\alpha$ the "index of optimism" and write $(1-\alpha)$ as the "index of pessimism".

> [!info] Minimax regret (Savage)
> **Regret** (opportunity loss) is the payoff of the best alternative for a state of nature minus the payoff of the alternative chosen, for that state. **Minimax regret:** build the regret table column by column, take the largest regret of each alternative and choose the alternative whose largest regret is smallest.
>
> $r_{ij}=\max_k a_{kj}-a_{ij}$

> [!info] Laplace (equal likelihood)
> **Laplace** (principle of insufficient reason): with no reason to prefer one state, treat all $n$ states as equally likely ($1/n$ each), compute the average payoff of each alternative, and choose the largest average. It is expected value with equal probabilities.
>
> $L_j=\dfrac{1}{n}\sum_i a_{ij}$

> [!example] Worked Example 2. The payoff table solved by the five rules (alpha = 0.6)
> Use the Large, Medium and Small plant table above.
>
> **Basis.** Profit table; the coefficient of optimism is $\alpha=0.6$ for the Hurwicz step.
>
> **Maximax.** Best payoff of each row: Large 200, Medium 140, Small 70.
>
> The largest is 200, so **Large plant**.
>
> **Maximin.** Worst payoff of each row: Large -80, Medium -10, Small 30.
>
> The largest is 30, so **Small plant**.
>
> **Hurwicz, alpha = 0.6.**
>
> $H_{\text{Large}}=0.6(200)+0.4(-80)=120-32=88$
>
> $H_{\text{Medium}}=0.6(140)+0.4(-10)=84-4=80$
>
> $H_{\text{Small}}=0.6(70)+0.4(30)=42+12=54$
>
> The largest is 88, so **Large plant**.
>
> **Minimax regret.** Column maxima: Strong 200, Moderate 100, Weak 30. Subtract each payoff from its column maximum.
>
> | Regret table | Strong | Moderate | Weak | Largest regret |
> |---|---|---|---|---|
> | Large | 200 - 200 = 0 | 100 - 90 = 10 | 30 - (-80) = 110 | 110 |
> | Medium | 200 - 140 = 60 | 100 - 100 = 0 | 30 - (-10) = 40 | **60** |
> | Small | 200 - 70 = 130 | 100 - 60 = 40 | 30 - 30 = 0 | 130 |
>
> The smallest of the largest regrets is 60, so **Medium plant**.
>
> **Laplace.** Each state has probability 1/3.
>
> $L_{\text{Large}}=(200+90-80)/3=70.0$
>
> $L_{\text{Medium}}=(140+100-10)/3=76.7$
>
> $L_{\text{Small}}=(70+60+30)/3=53.3$
>
> The largest is 76.7, so **Medium plant**.
>
> > [!success] Answer
> > Maximax **Large**; maximin **Small**; Hurwicz (0.6) **Large**; minimax regret **Medium**; Laplace **Medium**. Different attitudes give different answers from the same table; the choice rule is part of the decision.

![[16.2-04-payoff-table.png|640]]
*Fig. 4. The payoff table with the row statistics of each criterion; the shaded cell is the winner under that rule (Hurwicz at alpha = 0.6, EV at p = 0.3, 0.5, 0.2).*

### 2.3 Hurwicz and the value of alpha

The Hurwicz value of each alternative is a straight line in $\alpha$, from its worst payoff at $\alpha=0$ to its best at $\alpha=1$. The preferred alternative changes at the $\alpha$ where two lines cross. For the table of Section 2.1:

$H_{\text{Large}}=-80+280\alpha\qquad H_{\text{Medium}}=-10+150\alpha\qquad H_{\text{Small}}=30+40\alpha$

Medium and Small cross where $-10+150\alpha=30+40\alpha$, so $\alpha=40/110=0.364$. Large and Medium cross where $-80+280\alpha=-10+150\alpha$, so $\alpha=70/130=0.538$.

![[16.2-05-hurwicz-alpha.png|560]]
*Fig. 5. Hurwicz values against alpha. Small plant is best for alpha below 0.364, Medium between 0.364 and 0.538, Large above 0.538. Computed from the payoff table of Section 2.*

At $\alpha=0.4$ the values are Large $-80+112=32$, Medium $-10+60=50$, Small $30+16=46$, so Medium plant wins. At $\alpha=0.5$, Medium also wins ($65$ against $60$ and $50$).

> [!warning] Trap
> The text **gives alpha** in most board problems. When it does not, state that $\alpha$ is the coefficient of **optimism**: $\alpha$ multiplies the **best** payoff. Applying $\alpha$ to the worst payoff reverses the answer. In a **cost** table, "best" is the lowest cost.

### 2.4 Decisions under risk: expected value and EVPI

When the probabilities of the states are known, the payoffs are weighted by them. The **expected value** (expected monetary value, EMV) of alternative $j$ is *(Taha, decision analysis chapter; the tree-folding form is in [[Replacement, Breakeven and Risk]])*:

$$EV_j=\sum_i p_i\,a_{ij}$$

> [!info] Expected value of perfect information
> **EVPI** is the most a decision maker should pay for a perfectly reliable forecast of the state of nature. With a perfect forecast the best alternative is chosen for each state, so
>
> $$EV_{\text{PI}}=\sum_i p_i\,\big(\max_j a_{ij}\big)\qquad EVPI=EV_{\text{PI}}-\max_j EV_j$$
>
> EVPI is also the **smallest expected regret** (expected opportunity loss, EOL) over the alternatives. Units: same as the payoff.

> [!example] Worked Example 3. Expected value and EVPI for the plant table
> The probabilities of Strong, Moderate and Weak demand are 0.3, 0.5 and 0.2.
>
> **Basis.** Same payoff table as Worked Example 2, profit in PHP million.
>
> **Step 1. Expected value of each alternative.**
>
> $EV_{\text{Large}}=0.3(200)+0.5(90)+0.2(-80)=60+45-16=89$
>
> $EV_{\text{Medium}}=0.3(140)+0.5(100)+0.2(-10)=42+50-2=90$
>
> $EV_{\text{Small}}=0.3(70)+0.5(60)+0.2(30)=21+30+6=57$
>
> The largest is 90, so **Medium plant**, by a margin of 1 over Large.
>
> **Step 2. Expected value with perfect information.** Under each state take the best payoff: 200, 100, 30.
>
> $EV_{\text{PI}}=0.3(200)+0.5(100)+0.2(30)=60+50+6=116$
>
> **Step 3. EVPI.**
>
> $EVPI=116-90=26$
>
> **Check by expected regret.** Using the regret table of Worked Example 2:
>
> $EOL_{\text{Medium}}=0.3(60)+0.5(0)+0.2(40)=18+0+8=26$ (Large 27, Small 59)
>
> > [!success] Answer
> > Choose **Medium plant**, $EV=\text{PHP }90$ million. EVPI = **PHP 26 million**: a forecast costing more than that is not worth buying. The smallest expected regret, 26, equals EVPI.

![[16.2-06-evpi.png|520]]
*Fig. 6. Expected values of the three plants (Worked Example 3) and the expected value with perfect information; the gap above the best alternative is EVPI.*

> [!note] Link to decision trees
> The same problem drawn as a decision tree, with the chance node folded back by expected value, gives the same 90. Trees are needed when decisions follow decisions, as in a pilot plant first and a full plant later; the folding-back procedure, the EVPI by tree and the Monte Carlo extension are in [[Replacement, Breakeven and Risk]] (Section 6).

> [!tip] Quick fact
> - **EV_PI uses the best payoff in each column**, not the best alternative's payoff.
> - **EVPI = EV_PI - best EV = minimum EOL.** It is never negative and never larger than EV_PI minus the worst alternative.
> - Maximizing expected profit is the same as minimizing expected regret.

### 2.5 A cost table

When the payoffs are **costs**, the direction of every rule reverses, because smaller is better.

> [!example] Worked Example 4. Selecting a repair method from a cost table
> Three repair methods X, Y and Z cost (PHP thousand) the following under light, normal and heavy usage of the machine.
>
> | Method | Light | Normal | Heavy |
> |---|---|---|---|
> | X | 30 | 50 | 90 |
> | Y | 40 | 45 | 60 |
> | Z | 70 | 55 | 50 |
>
> **Basis.** Own board-style example; cost table, so the optimist takes the smallest cost.
>
> **Optimist (minimin).** Smallest cost of each row: X 30, Y 40, Z 50. Smallest is 30: **X**.
>
> **Pessimist (minimax).** Largest cost of each row: X 90, Y 60, Z 70. Smallest is 60: **Y**.
>
> **Minimax regret.** Regret = cost minus the column minimum (30, 45, 50).
>
> | Regret table | Light | Normal | Heavy | Largest |
> |---|---|---|---|---|
> | X | 0 | 5 | 40 | 40 |
> | Y | 10 | 0 | 10 | **10** |
> | Z | 40 | 10 | 0 | 40 |
>
> The smallest largest regret is 10: **Y**.
>
> > [!success] Answer
> > Optimist **X**; pessimist and minimax regret **Y**. Method Y is never far from the best in any column.

---

## 3. Linear programming

**Linear programming (LP)** chooses the levels of several activities to maximize or minimize a linear objective, subject to linear limits on resources. It is the quantitative tool for decisions under **certainty** when resources are scarce: product mix, blending, assignment of machines, transportation *(Taha, linear programming chapters; Heizer & Render, linear programming supplement)*.

### 3.1 Formulation

A linear program has four parts.

> [!info] Parts of a linear program
> - **Decision variables** $x_1, x_2,\dots$: the quantities the manager controls (units of each product).
> - **Objective function:** the linear expression to be maximized (profit, contribution) or minimized (cost), $Z=c_1x_1+c_2x_2+\dots$.
> - **Constraints:** linear inequalities (or equalities) for resource limits, demand limits and requirements.
> - **Non-negativity:** $x_j\ge 0$.
>
> **Assumptions:** proportionality (each unit of $x_j$ uses the same resource and earns the same profit), additivity (totals are sums), divisibility (fractions allowed) and certainty (coefficients are known). *(Taha, linear programming chapters)*

Formulation steps: (1) define the variables with units; (2) write the objective from the unit profit or cost; (3) write one constraint per scarce resource as (use per unit) x (units) summed, not above the supply; (4) add non-negativity. Most board errors are made in step 3, in matching the coefficient to the right resource.

> [!example] Worked Example 5. Product mix of two pump models (formulation and graphical solution)
> A shop makes Model 1 ($x_1$ units, profit PHP 40 each) and Model 2 ($x_2$ units, profit PHP 30 each) per week. Machining takes 2 h per Model 1 and 1 h per Model 2, with 100 machining hours available. Assembly takes 1 h per unit of either model, with 80 hours available. Finishing is only needed for Model 1, and a limit of 40 units per week can be finished. Maximize profit.
>
> **Basis.** Own board-style example; graphical method of the next paragraphs.
>
> **Formulation.**
>
> $\text{Maximize } Z=40x_1+30x_2$
>
> $2x_1+x_2\le 100\quad$ (machining hours)
>
> $x_1+x_2\le 80\quad$ (assembly hours)
>
> $x_1\le 40\quad$ (finishing limit)
>
> $x_1,\,x_2\ge 0$
>
> **Step 1. Draw each constraint as a line and shade the allowed side.**
>
> | Constraint | Line | Intercepts |
> |---|---|---|
> | Machining | $2x_1+x_2=100$ | $(50,0)$ and $(0,100)$ |
> | Assembly | $x_1+x_2=80$ | $(80,0)$ and $(0,80)$ |
> | Finishing | $x_1=40$ | vertical line at 40 |
>
> The **feasible region** is the area that satisfies all constraints at once: the polygon $O$, $B$, $C$, $D$, $E$ in the figure.
>
> **Step 2. Find the corner points** (intersections of two boundary lines inside the region).
>
> - $O$: $(0,0)$.
> - $B$: $x_2=0$ with $x_1=40$: $(40,0)$.
> - $C$: $x_1=40$ with machining: $2(40)+x_2=100$, $x_2=20$: $(40,20)$.
> - $D$: machining with assembly. Subtract $x_1+x_2=80$ from $2x_1+x_2=100$: $x_1=20$, then $x_2=60$: $(20,60)$.
> - $E$: $x_1=0$ with assembly: $(0,80)$ (machining gives 100 at $x_1=0$, which is looser).
>
> **Step 3. Evaluate $Z$ at every corner.**
>
> | Corner | $(x_1,x_2)$ | $Z=40x_1+30x_2$ |
> |---|---|---|
> | O | (0, 0) | 0 |
> | B | (40, 0) | 1,600 |
> | C | (40, 20) | 2,200 |
> | **D** | **(20, 60)** | **2,600** |
> | E | (0, 80) | 2,400 |
>
> **Step 4. Check the constraints at D.** Machining $2(20)+60=100\le100$ (binding); assembly $20+60=80\le80$ (binding); finishing $20\le40$ (slack 20 units).
>
> > [!success] Answer
> > Make **20 units of Model 1 and 60 units of Model 2**: profit **PHP 2,600** per week. Machining and assembly are used fully; 20 units of finishing capacity are idle.

![[16.2-07-lp-feasible-region.png|600]]
*Fig. 7. Feasible region of Worked Example 5. The solid orange line is the iso-profit line $Z=2600$; it touches the region only at corner D, and the dotted line ($Z=1200$) shows the family of parallel lines moving outward.*

### 3.2 Location of the optimum

The objective $Z=c_1x_1+c_2x_2$ is a family of parallel lines, the **iso-profit lines** (or iso-cost lines). For a maximum, slide the line away from the origin until it is about to leave the feasible region; the last point touched is a corner (or a whole edge, when the line is parallel to a boundary). For a minimum, slide toward the origin. The **fundamental theorem of linear programming** states that if a finite optimum exists, one corner point attains it *(Taha, linear programming chapters)*.

> [!tip] Quick fact
> - **Optimum is at a corner point (extreme point)** of the feasible region.
> - **Binding constraint:** satisfied as an equality at the optimum (resource fully used). **Slack:** unused amount of a $\le$ resource. **Surplus:** excess over a $\ge$ requirement.
> - If the iso-profit line is **parallel to a binding edge**, every point of that edge is optimal (**alternate optima**).
> - **Infeasible:** the constraints leave no common region. **Unbounded:** the region is open and $Z$ can grow without limit (a formulation error in practice).

### 3.3 A minimization problem

> [!example] Worked Example 6. Minimum-cost mix with requirements
> Two feed materials cost PHP 5 per kg ($x$) and PHP 4 per kg ($y$). The blend must contain at least 10 kg in total ($x+y\ge10$) and at least 14 units of a binder, of which $x$ supplies 1 unit per kg and $y$ supplies 2 ($x+2y\ge14$). Find the cheapest blend.
>
> **Basis.** Own board-style example. Both constraints are of the $\ge$ type, so the region is open upward and to the right, and the minimum is found at a corner.
>
> **Formulation.** $\text{Minimize } Z=5x+4y$ subject to $x+y\ge10$, $x+2y\ge14$, $x,y\ge0$.
>
> **Corner points.**
>
> - On the $y$-axis ($x=0$): the binding constraint is $x+y=10$, so $(0,10)$. It satisfies $x+2y=20\ge14$.
> - Intersection of the two lines: subtract, $y=4$, then $x=6$: $(6,4)$.
> - On the $x$-axis ($y=0$): the binding constraint is $x+2y=14$, so $(14,0)$. It satisfies $x+y=14\ge10$.
>
> **Evaluate.**
>
> $Z(0,10)=5(0)+4(10)=40$
>
> $Z(6,4)=5(6)+4(4)=46$
>
> $Z(14,0)=5(14)+4(0)=70$
>
> > [!success] Answer
> > Use **10 kg of the PHP 4 material and none of the other**: cost **PHP 40**. The binder requirement is then $0+2(10)=20$ units, above the 14 needed.

![[16.2-08-lp-minimization.png|480]]
*Fig. 8. The region of Worked Example 6 is unbounded above and to the right; the cost rises outward, so the minimum is at a corner.*

### 3.4 Shadow price

The **shadow price** (dual price) of a binding constraint is the change in the optimal $Z$ per unit increase of its right-hand side. In Worked Example 5 the two binding constraints give

$$2y_1+y_2=40\qquad y_1+y_2=30\ \Rightarrow\ y_1=10,\ y_2=20$$

(one equation per variable, with the unit profit on the right). One extra machining hour is worth **PHP 10**, one extra assembly hour **PHP 20**. A non-binding constraint (finishing) has a shadow price of zero.

Check: with 101 machining hours, $2x_1+x_2=101$ and $x_1+x_2=80$ give $x_1=21$, $x_2=59$, and $Z=40(21)+30(59)=2{,}610$, which is 10 above 2,600. The shadow price is valid only while the same constraints stay binding (the range of feasibility).

> [!tip] Quick fact
> - **Shadow price = value of one more unit of a scarce resource.** A resource is worth buying more of only if its cost is below its shadow price.
> - Solved with more than two variables by the **simplex method** (Dantzig, 1947: from general sources, not checked here), which moves from corner to corner. The board asks the graphical method.

---

## 4. Queuing theory and simulation

A **queuing system** has customers who arrive, wait if all servers are busy, are served and leave. Customers can be people, jobs at a machine, trucks at a loading dock or calls at an exchange. The aim is to balance the cost of waiting against the cost of idle service capacity *(Taha, queuing chapter; Heizer & Render, queuing models supplement)*.

### 4.1 Elements and Kendall notation

> [!info] Terms of a queuing system
> - **Arrival rate** $\lambda$: mean number of arrivals per unit time.
> - **Service rate** $\mu$: mean number served per unit time by one busy server. Mean service time is $1/\mu$.
> - **Queue discipline:** the order of service; **first come, first served (FCFS)** unless stated.
> - **Utilization** (traffic intensity) $\rho=\lambda/\mu$ for one server: the fraction of time the server is busy.
> - **Steady state:** the long-run behavior, which exists only if $\rho<1$. At $\rho\ge1$ the queue grows without limit.

> [!info] Kendall notation
> **A/B/c** describes the arrival process (A), the service-time distribution (B) and the number of servers (c). **M** means a Markovian (memoryless) distribution: Poisson arrivals and exponential service times. So **M/M/1** is Poisson arrivals, exponential service, one server, infinite queue, FCFS. **M/M/c** has $c$ servers; **M/D/1** has constant service time; **M/G/1** has general service times.

### 4.2 The M/M/1 formulas

For $\rho=\lambda/\mu<1$ *(Taha, queuing chapter)*:

| Quantity | Symbol | Formula |
|---|---|---|
| Utilization (probability the server is busy) | $\rho$ | $\lambda/\mu$ |
| Probability the system is empty | $P_0$ | $1-\rho$ |
| Probability of $n$ in the system | $P_n$ | $(1-\rho)\rho^n$ |
| Probability of more than $k$ in the system | $P(n>k)$ | $\rho^{k+1}$ |
| Average number in the system | $L$ | $\dfrac{\rho}{1-\rho}=\dfrac{\lambda}{\mu-\lambda}$ |
| Average number in the queue | $L_q$ | $\dfrac{\rho^2}{1-\rho}=\dfrac{\lambda^2}{\mu(\mu-\lambda)}$ |
| Average time in the system (wait plus service) | $W$ | $\dfrac{1}{\mu-\lambda}$ |
| Average time in the queue | $W_q$ | $\dfrac{\lambda}{\mu(\mu-\lambda)}=\dfrac{\rho}{\mu-\lambda}$ |

**Little's law** connects them and holds for any stable queue: $L=\lambda W$ and $L_q=\lambda W_q$. Also $L-L_q=\rho$ (the mean number in service), and $W-W_q=1/\mu$ (the mean service time).

![[16.2-09-mm1-curves.png|620]]
*Fig. 9. M/M/1 averages against utilization. The curves rise slowly to $\rho\approx0.7$ and steeply after; the dot marks Worked Example 7 ($\lambda=8$, $\mu=10$ per hour, $\rho=0.8$).*

> [!tip] Quick fact
> - $\rho=\lambda/\mu$ **must be below 1**. Keep $\lambda$ and $\mu$ in the **same time unit** before dividing.
> - $L=\rho/(1-\rho)$ and $L_q=\rho L$. The difference between $L$ and $L_q$ is exactly $\rho$.
> - $W$ and $W_q$ come from Little's law: $W=L/\lambda$, $W_q=L_q/\lambda$.

> [!example] Worked Example 7. A tool crib with one attendant
> Mechanics arrive at a tool crib at an average of 8 per hour (Poisson). The attendant serves an average of 10 per hour (exponential service). Find the utilization, the probability that the crib is empty, the average numbers in the system and in the queue, the average times in the system and in the queue, and the probability that more than 3 mechanics are in the crib.
>
> **Basis.** M/M/1, FCFS, infinite queue; $\lambda=8$ per hour, $\mu=10$ per hour.
>
> **Utilization.** $\rho=\lambda/\mu=8/10=0.80$
>
> **Probability empty.** $P_0=1-\rho=0.20$
>
> **Number in system.** $L=\rho/(1-\rho)=0.80/0.20=4.0$ mechanics
>
> **Number in queue.** $L_q=\rho^2/(1-\rho)=0.64/0.20=3.2$ mechanics
>
> **Time in system.** $W=1/(\mu-\lambda)=1/(10-8)=0.50\ \text{h}=30\ \text{min}$
>
> **Time in queue.** $W_q=\lambda/[\mu(\mu-\lambda)]=8/[10(2)]=0.40\ \text{h}=24\ \text{min}$
>
> **Check by Little's law.** $\lambda W=8(0.5)=4.0=L$ and $\lambda W_q=8(0.4)=3.2=L_q$.
>
> **More than 3 in the crib.** $P(n>3)=\rho^{4}=0.80^4=0.4096$
>
> > [!success] Answer
> > $\rho=0.80$; $P_0=0.20$; $L=4.0$; $L_q=3.2$; $W=30$ min; $W_q=24$ min; $P(n>3)=0.41$. A mechanic spends 24 of the 30 minutes waiting and 6 minutes being served.

> [!example] Worked Example 8. Service rate needed for a waiting target
> With the same arrival rate of 8 per hour, management wants the average time in the system not to exceed 15 minutes. What service rate is required, and what are the other measures then?
>
> **Basis.** M/M/1; $W=1/(\mu-\lambda)$ solved for $\mu$.
>
> $W\le0.25\ \text{h}\ \Rightarrow\ \mu-\lambda\ge 1/0.25=4\ \text{per hour}$
>
> $\mu=\lambda+1/W=8+4=12\ \text{per hour}$ (the attendant must serve one mechanic every 5 minutes)
>
> At $\mu=12$: $\rho=8/12=0.667$, $L_q=\rho^2/(1-\rho)=0.444/0.333=1.33$, $W_q=\lambda/[\mu(\mu-\lambda)]=8/[12(4)]=0.1667\ \text{h}=10\ \text{min}$.
>
> > [!success] Answer
> > $\mu=12$ per hour (a 20 % faster attendant, or better tools). Utilization falls to 0.667, the queue to 1.33 mechanics and the wait in the queue to 10 min. A 20 % gain in service rate halves the time in the system, because delay depends on $\mu-\lambda$, not on $\mu$.

> [!warning] Trap
> The service rate $\mu$ is **customers served per hour**, not minutes per customer. A "service time of 6 minutes" means $\mu=10$ per hour. Quoting $W_q$ for $W$, or $L_q$ for $L$, is the most common wrong choice; read whether the question includes the customer **being served**.

### 4.3 Simulation

**Simulation** builds a computer model of a system and runs it through time with random inputs drawn from the known distributions of the real inputs, then collects statistics on the outputs. It is chosen when the system is too complex for a formula: interacting queues, breakdowns, variable routing or a service time that is not exponential. **Monte Carlo simulation** draws each uncertain input from its probability distribution many times and reports the distribution of the result (its use in cost estimates is in [[Replacement, Breakeven and Risk]]); **discrete-event simulation** advances a clock event by event for queue and plant models. Simulation does not optimize: it evaluates the alternatives that the analyst supplies, and its answers are as accurate as its input distributions and the number of runs *(Taha, simulation chapter; Morse & Babcock, decision-making chapter)*.

---

## 5. Planning

**Planning** is the management function that defines the organization's goals, establishes an overall strategy to reach them and develops plans to integrate and coordinate activities. It answers *where are we going and how will we get there*. Planning comes first because the other functions serve the plan: organizing assigns people to it, leading motivates them toward it and controlling compares results with it ([[Foundations of Engineering Management]]; [[Controlling and Project Management]]) *(Robbins & Coulter, foundations of planning chapter)*.

Four reasons are given for formal planning: it gives **direction**, it reduces **uncertainty** by forcing the manager to look ahead, it reduces **waste and overlap**, and it sets the **standards** that controlling uses.

### 5.1 Levels and types of plans

![[16.2-10-planning-hierarchy.png|600]]
*Fig. 10. Vision and mission frame the strategic goals; tactical and operational plans carry them down to departments and work crews. Horizons follow Robbins and Coulter; other texts differ (see the footnote).*

| Level | Who plans | Typical horizon | Scope and detail |
|---|---|---|---|
| **Strategic** | Top management | Long, about 3 to 5 years or more[^horizon] | Whole organization: what business, what markets, what resources; goals set; broad |
| **Tactical** | Middle management | Intermediate, about 1 to 3 years | Department or division: how each unit contributes to the strategy; allocation of resources |
| **Operational** | First-line supervisors | Short, up to 1 year (days, weeks, months) | Work unit: schedules, procedures, daily output; specific and detailed |

*(Robbins & Coulter, foundations of planning chapter; Morse & Babcock, planning chapter)*

Plans are also classified by how often they are used:

- **Single-use plans** are made for one occasion: a **program** (a set of activities for a major objective, for example a plant expansion), a **project** (a smaller, defined undertaking, usually with a due date), and a **budget** (a plan expressed in money).
- **Standing plans** are used repeatedly: **policies** (guides to discretion), **procedures** (sequences of steps) and **rules** (fixed actions). They are the planning side of programmed decisions (Section 1.2).
- **Contingency plans** are prepared for what happens if an assumption fails.

> [!tip] Quick fact
> - **Strategic: top management, long term, whole organization. Tactical: middle management, medium term, department. Operational: supervisors, short term, daily work.**
> - Operational plans are **specific** (directional plans have flexible guidelines; specific plans have clearly defined objectives).
> - Planning cascades: each level's plans must **support** the level above.

### 5.2 Vision, mission and goals

> [!info] Vision
> A **vision** is a picture of the organization's desired future: what it wants to become. It is broad, inspiring and long term. It does not state numbers.
>
>

> [!info] Mission
> A **mission** states the organization's **purpose**: why it exists, whom it serves, what products or services it offers and the boundaries of its business. A mission statement answers "what business are we in?" and sets the scope of the strategy.
>
> Example: "We maintain and repair rotating equipment for food and beverage plants, keeping downtime below agreed limits."

> [!info] Goals (objectives)
> **Goals** (objectives) are the desired outcomes for individuals, groups or the whole organization, and are the **foundation of planning**. **Stated goals** are the official ones in annual reports and public statements; **real goals** are what the actions of the organization show it pursues. Most texts use goal and objective interchangeably; a few reserve **goal** for the broad aim and **objective** for the measurable step toward it.
>
> *(Robbins & Coulter, foundations of planning chapter)*

The order of derivation is: **vision (future) then mission (purpose) then goals (measurable targets) then strategy (how) then plans (who does what, when)**. A goal is useful only if it can be checked, which leads to MBO and SMART goals.

### 5.3 Management by objectives (MBO)

**Management by objectives** is a system in which specific performance goals are set **jointly** by managers and employees, progress is reviewed, and rewards follow results. **Peter Drucker** introduced the term in *The Practice of Management* (1954) *(general sources; Robbins & Coulter, foundations of planning chapter)*.

![[16.2-11-mbo-cycle.png|500]]
*Fig. 11. The MBO cycle: organization objectives are cascaded to units and people, work proceeds against agreed action plans, and results are appraised before the next cycle.*

The usual criticisms are paperwork, a bias toward what can be measured, and failure when goals are imposed instead of agreed. Four elements define MBO: **goal specificity** (measurable), **participative decision making** (the employee helps set the goal), an **explicit time period** and **performance feedback** during and at the end of the period.

> [!tip] Quick fact
> - **MBO = Drucker, jointly set measurable goals, periodic review, reward by results.** Its key word is **participation**.
> - Goals cascade from top to bottom, **objective hierarchy** (means-ends chain): each level's goals are the means to the level above.

### 5.4 SMART goals

> [!info] SMART
> A **SMART** goal is **S**pecific, **M**easurable, **A**chievable (or assignable), **R**ealistic (or relevant) and **T**ime-bound. The acronym is credited to **George Doran** (*Management Review*, 1981) (general sources, not checked here); the letters A and R are read differently by different texts.[^smart]
>
> Weak: "Reduce downtime." SMART: "Reduce unplanned downtime of Line 3 from 9 % to 5 % of scheduled hours by 31 December, measured by the maintenance log."

> [!tip] Quick fact
> - The two letters the board cares about: **M (measurable)** and **T (time-bound)**. A goal without a number and a date is not SMART.
> - SMART goals are the unit of **MBO**: the objectives of each cycle should each pass the SMART test.

### 5.5 Strategy and SWOT analysis

**Strategic management** is the set of decisions and actions that determines the long-run performance of an organization: analyze the environment, formulate the strategy, implement it and evaluate the result. Strategy exists at three levels: **corporate** (what businesses to be in), **business** (how to compete in each business) and **functional** (how each function supports the business strategy) *(Robbins & Coulter, strategic management chapter)*.

> [!info] SWOT analysis
> **SWOT analysis** is an appraisal of the organization's **S**trengths and **W**eaknesses (**internal**, controllable, present) and the **O**pportunities and **T**hreats in its environment (**external**, uncontrollable, future or present). The goal is to match strategy to the situation.
>
> Strengths and opportunities are helpful; weaknesses and threats are harmful. The origin of SWOT is commonly attributed to Albert Humphrey of the Stanford Research Institute in the 1960s and 1970s; this is not settled in the sources used here.

![[16.2-12-swot-matrix.png|580]]
*Fig. 12. The SWOT matrix: internal factors (strengths, weaknesses) above, external factors (opportunities, threats) below.*

Crossing the four boxes gives the **TOWS** strategy options:

| | **Opportunities** | **Threats** |
|---|---|---|
| **Strengths** | **SO:** use strengths to exploit opportunities (growth) | **ST:** use strengths to counter threats (defend, diversify) |
| **Weaknesses** | **WO:** overcome weaknesses by taking opportunities (improve) | **WT:** reduce weaknesses and avoid threats (retrench, exit) |

> [!tip] Quick fact
> - **Internal = Strengths, Weaknesses. External = Opportunities, Threats.** Misplacing "a competitor's new plant" as a weakness (it is a threat) is the usual error.
> - A factor is a **strength** or **weakness** only relative to competitors.

### 5.6 Porter's Five Forces

**Michael Porter** proposed that the profit potential of an industry is set by five competitive forces *(Porter, "How Competitive Forces Shape Strategy," Harvard Business Review, 1979; reproduced in strategic-management texts)*.

![[16.2-13-porter-five-forces.png|580]]
*Fig. 13. Porter's Five Forces: four forces act on the rivalry among existing competitors at the center.*

| Force | Strong (industry less attractive) when |
|---|---|
| **Threat of new entrants** | Low capital need, no economies of scale, easy access to distribution, no brand loyalty, little regulation |
| **Bargaining power of suppliers** | Few suppliers, unique or costly-to-switch inputs, supplier could integrate forward |
| **Bargaining power of buyers** | Few, large buyers, standard products, low switching cost, buyer could integrate backward |
| **Threat of substitutes** | A different product meets the same need at a better price-performance |
| **Rivalry among existing competitors** | Many equal rivals, slow growth, high fixed cost, high exit barriers, undifferentiated product |

Porter's three **generic strategies** answer the forces: **cost leadership** (lowest cost in the industry), **differentiation** (a unique product that earns a premium) and **focus** (cost or differentiation in a narrow segment). A firm "stuck in the middle" does none well *(Porter; Robbins & Coulter, strategic management chapter)*.

> [!tip] Quick fact
> - Five forces: **new entrants, suppliers, buyers, substitutes, rivalry**. The fifth (rivalry) is the center and the outcome of the other four.
> - **Five Forces analyzes the industry; SWOT analyzes the firm.** Five Forces feeds the Opportunities and Threats of a SWOT.

---

## 6. Forecasting

A **forecast** is a statement about the future value of a variable such as demand. Planning rests on it: capacity, inventory, staffing and budgets all follow the demand forecast *(Heizer & Render, forecasting chapter; Stevenson, forecasting chapter)*. Two good habits: forecasts are **always wrong** by some amount, so report an error with the forecast; and a forecast for a **group** of items is more accurate than a forecast for one, and for a **near** period is more accurate than for a far one.

| Family | Basis | Methods | Use |
|---|---|---|---|
| **Qualitative** (judgmental) | Opinion and experience | Delphi, executive opinion, sales force composite, consumer survey, historical analogy | New products, no data, long range |
| **Quantitative, time series** | Past values of the variable | Naive, moving average, weighted moving average, exponential smoothing, trend projection, seasonal indices | Existing products, short to medium range |
| **Quantitative, causal** | Relation to other variables | Linear regression on a driver (price, advertising, housing starts), econometric models | When a driver is known and forecastable |

### 6.1 Qualitative methods

- **Delphi** (Section 1.5): anonymous rounds of expert questionnaires, summarized between rounds until the opinions converge. It is the preferred method for **long-range technology forecasts**.
- **Jury of executive opinion:** top managers meet and average their views. Quick, but the strongest voice can dominate.
- **Sales force composite:** each salesperson estimates the sales in the territory and the estimates are totaled. Close to the customer, biased by quotas.
- **Consumer survey (market research):** a sample of customers is asked about buying intent. Costly, and stated intent exceeds real purchase.
- **Historical analogy:** a new product is forecast from the sales history of a similar product.

> [!tip] Quick fact
> - **Delphi** is **qualitative**, uses experts who **do not meet**, and is used for **long-range, technological** forecasts.
> - Time-series components: **trend** (long-run rise or fall), **seasonality** (a pattern repeating within a year), **cycles** (multi-year swings) and **random variation** (irregular).

### 6.2 Moving averages

A **simple moving average** (SMA) of $N$ periods averages the last $N$ observations:

$$F_{t+1}=\frac{D_t+D_{t-1}+\dots+D_{t-N+1}}{N}$$

A **weighted moving average** (WMA) gives each observation its own weight; the weights add to 1 and the heaviest weight normally goes to the latest period:

$$F_{t+1}=\sum_{k=0}^{N-1} w_k\,D_{t-k}\qquad \sum w_k=1$$

A larger $N$ **smooths** random variation more but **reacts** to a real change more slowly. For a steady trend a simple moving average **lags** the data by $(N-1)/2$ periods, so it always under-forecasts a rising series *(Heizer & Render, forecasting chapter)*.

The series below is monthly demand (units) for one component; it is used in Worked Examples 9, 10 and 11.

| Period $t$ | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 |
|---|---|---|---|---|---|---|---|---|---|---|
| Demand $D_t$ | 120 | 127 | 131 | 129 | 138 | 142 | 141 | 150 | 155 | 153 |

*Demand series of Section 6 (own board-style data).*

> [!example] Worked Example 9. Next-period forecasts by SMA, WMA and exponential smoothing
> Forecast period 11 from the series above by (a) a 3-period moving average, (b) a 3-period weighted moving average with weights 0.5 (latest), 0.3 and 0.2, and (c) exponential smoothing with $\alpha=0.3$, started with $F_1=D_1$.
>
> **Basis.** Formulas of Sections 6.2 and 6.3; Section 6.3 gives the smoothing relation used in (c).
>
> **(a) Simple moving average, $N=3$.**
>
> $F_{11}=(D_{10}+D_9+D_8)/3=(153+155+150)/3=458/3=152.67$
>
> **(b) Weighted moving average.**
>
> $F_{11}=0.5(153)+0.3(155)+0.2(150)=76.5+46.5+30.0=153.0$
>
> **(c) Exponential smoothing, $\alpha=0.3$.** Start $F_1=120$.
>
> $F_2=0.3(120)+0.7(120)=120.0$
>
> $F_3=0.3(127)+0.7(120.0)=38.1+84.0=122.1$
>
> $F_4=0.3(131)+0.7(122.1)=39.3+85.47=124.77$
>
> Continuing to period 10 gives $F_{10}=144.46$, then
>
> $F_{11}=0.3(153)+0.7(144.46)=45.9+101.12=147.02$
>
> > [!success] Answer
> > Period 11: **SMA 152.7**, **WMA 153.0**, **ES ($\alpha=0.3$) 147.0**. The smoothing forecast is lowest because $\alpha=0.3$ keeps 70 % of the old forecast and the series is rising.

### 6.3 Exponential smoothing

**Exponential smoothing** forecasts the next period as the last forecast corrected by a fraction $\alpha$ of the last error *(Stevenson, forecasting chapter)*:

$$F_{t+1}=\alpha D_t+(1-\alpha)F_t=F_t+\alpha\,(D_t-F_t)$$

The **smoothing constant** $\alpha$ lies between 0 and 1. Expanding the recursion shows that the forecast is a weighted average of all past demands whose weights fall geometrically: the observation $k$ periods old carries the weight $\alpha(1-\alpha)^k$.

![[16.2-15-es-weights.png|520]]
*Fig. 14. Weights given to past data. With alpha = 0.6 almost all of the weight sits on the last two observations; with alpha = 0.1 the weight is spread over many periods.*

- **Large $\alpha$** (0.5 to 0.9): responds fast to change, follows noise. **Small $\alpha$** (0.05 to 0.2): smooth, slow to respond.
- $\alpha=1$ is the **naive** forecast (next period equals the last).
- An $N$-period moving average and exponential smoothing are about equally responsive when $\alpha=2/(N+1)$: $N=3$ gives $\alpha=0.5$.
- Needs only the **last forecast and the last demand**, so it suits a computer holding thousands of items.
- Like a simple moving average, it **lags a trend**: the forecast is persistently low for a rising series.[^f1]

![[16.2-14-forecast-comparison.png|580]]
*Fig. 15. The series of Section 6.2 with the 3-period moving average and exponential smoothing at alpha = 0.3 and 0.6. All three forecasts lie below a rising series; alpha = 0.6 follows it most closely.*

### 6.4 Forecast accuracy: MAD and MSE

The **forecast error** of a period is $e_t=D_t-F_t$ (actual minus forecast). Summary measures *(Heizer & Render, forecasting chapter; Stevenson, forecasting chapter)*:

$$\text{MAD}=\frac{\sum |e_t|}{n}\qquad \text{MSE}=\frac{\sum e_t^2}{n}\qquad \text{MAPE}=\frac{100}{n}\sum\frac{|e_t|}{D_t}\qquad \text{bias}=\sum e_t$$

> [!info] MAD and MSE
> **Mean absolute deviation (MAD)** is the average size of the error, in the units of demand. **Mean squared error (MSE)** is the average squared error, in units squared; squaring makes large errors count more, so MSE penalizes the occasional big miss. **MAPE** expresses the error as a percentage of demand. **Bias** (cumulative forecast error) tells whether the forecast is consistently high or low; a good forecast has errors that add to about zero. The smaller the MAD or MSE, the better the method on the data tested. Some texts divide MSE by $n-1$; a problem should say which.

> [!example] Worked Example 10. Comparing methods by MAD and MSE
> Using the same series, compare the 3-period SMA, the 3-period WMA (0.5, 0.3, 0.2), and exponential smoothing at $\alpha=0.3$ and $\alpha=0.6$ over periods 4 to 10 (the periods for which all four methods give a forecast).
>
> **Basis.** $F_1=D_1$ for smoothing; error $e_t=D_t-F_t$. The table lists forecast and error for each method.
>
> | $t$ | $D_t$ | SMA | $e$ | WMA | $e$ | ES 0.3 | $e$ | ES 0.6 | $e$ |
> |---|---|---|---|---|---|---|---|---|---|
> | 4 | 129 | 126.00 | +3.00 | 127.60 | +1.40 | 124.77 | +4.23 | 128.28 | +0.72 |
> | 5 | 138 | 129.00 | +9.00 | 129.20 | +8.80 | 126.04 | +11.96 | 128.71 | +9.29 |
> | 6 | 142 | 132.67 | +9.33 | 133.90 | +8.10 | 129.63 | +12.37 | 134.28 | +7.72 |
> | 7 | 141 | 136.33 | +4.67 | 138.20 | +2.80 | 133.34 | +7.66 | 138.91 | +2.09 |
> | 8 | 150 | 140.33 | +9.67 | 140.70 | +9.30 | 135.64 | +14.36 | 140.17 | +9.83 |
> | 9 | 155 | 144.33 | +10.67 | 145.70 | +9.30 | 139.95 | +15.05 | 146.07 | +8.93 |
> | 10 | 153 | 148.67 | +4.33 | 150.70 | +2.30 | 144.46 | +8.54 | 151.43 | +1.57 |
>
> **Step 1. MAD** (7 errors; every error is positive, so $\sum|e|=\sum e$).
>
> $\text{MAD}_{\text{SMA}}=50.67/7=7.24$, $\text{MAD}_{\text{WMA}}=42.00/7=6.00$, $\text{MAD}_{0.3}=74.18/7=10.60$, $\text{MAD}_{0.6}=40.15/7=5.74$
>
> **Step 2. MSE.**
>
> $\text{MSE}_{\text{SMA}}=424.89/7=60.7$, $\text{MSE}_{\text{WMA}}=331.12/7=47.3$, $\text{MSE}_{0.3}=878.53/7=125.5$, $\text{MSE}_{0.6}=329.67/7=47.1$
>
> > [!success] Answer
> > Ranking by MAD and by MSE agree: **ES with $\alpha=0.6$** (MAD 5.74, MSE 47.1), then the WMA (6.00, 47.3), the SMA (7.24, 60.7) and ES with $\alpha=0.3$ (10.60, 125.5). Every method has a positive bias (it under-forecasts a rising series), the smallest being 40.15 for $\alpha=0.6$. For a trending series, a larger $\alpha$ is better.

### 6.5 Trend projection by least squares

When the data rise or fall at a steady rate, a straight line $Y_t=a+bt$ fitted by **least squares** (the line that minimizes the sum of squared vertical distances) projects the trend forward. With $t=1,\dots,n$ *(Heizer & Render, forecasting chapter)*:

$$b=\frac{n\sum tD-\sum t\sum D}{n\sum t^2-\left(\sum t\right)^2}\qquad a=\bar D-b\,\bar t=\frac{\sum D-b\sum t}{n}$$

$b$ is the **slope** (change in demand per period) and $a$ is the **intercept** (the fitted value at $t=0$). The method can extrapolate beyond the data, which a moving average or smoothing cannot, but it assumes that the trend continues.

> [!example] Worked Example 11. Trend line and forecast for periods 11 and 12
> Fit a straight line to the demand series of Section 6.2 and forecast periods 11 and 12.
>
> **Basis.** $n=10$, $t=1,\dots,10$.
>
> **Step 1. Sums.**
>
> $\sum t=55$, $\sum D=1386$, $\sum tD=7937$, $\sum t^2=385$
>
> **Step 2. Slope.**
>
> $b=\dfrac{10(7937)-(55)(1386)}{10(385)-55^2}=\dfrac{79370-76230}{3850-3025}=\dfrac{3140}{825}=3.806$ units per period
>
> **Step 3. Intercept.**
>
> $a=\dfrac{1386-3.806(55)}{10}=\dfrac{1386-209.33}{10}=117.67$
>
> **Step 4. Forecasts.**
>
> $Y_t=117.67+3.806\,t$
>
> $Y_{11}=117.67+3.806(11)=159.5$
>
> $Y_{12}=117.67+3.806(12)=163.3$
>
> > [!success] Answer
> > $Y=117.67+3.806\,t$: demand rises by about **3.8 units per period**; forecast **159.5** for period 11 and **163.3** for period 12. This is above the SMA (152.7), WMA (153.0) and smoothing (147.0) forecasts of Worked Example 9, which all lag the rising series.

![[16.2-16-trend-projection.png|560]]
*Fig. 16. Least-squares trend line through the demand data; the vertical segments are the errors that least squares squares and sums. Computed from the series of Section 6.2.*

> [!note] Fit versus forecast
> The trend line's errors on the ten fitted points (MAD 2.5, MSE 7.2 over periods 4 to 10) are **in-sample** and are not comparable with the one-step-ahead errors of Worked Example 10; a fair comparison fits on past data only and tests on later data. For **seasonal** data the method is extended by a **seasonal index** for each season (the average demand of the season divided by the overall average), which multiplies the trend forecast.

> [!tip] Quick fact
> - **Moving average and exponential smoothing: no trend, lag a trend. Trend projection (least squares): handles a steady trend and extrapolates.**
> - **Delphi: qualitative. Moving average, smoothing, trend, regression: quantitative.**
> - **MAD**: mean of absolute errors (units of demand). **MSE**: mean of squared errors. The lower, the better.
> - Least-squares line passes through $(\bar t,\bar D)$.

---

## 7. Self-checks

> [!question]- 1. A plant manager must choose among three suppliers on cost, quality and delivery. Is this a programmed or non-programmed decision, and which technique helps combine the criteria?
> > [!success]- Answer
> > Non-programmed if the choice is new and the criteria conflict; a standing rule ("lowest bid among approved suppliers") would make it programmed. The weighted decision matrix combines the criteria into one score per supplier (Section 1.4). The result depends on the weights, so test a change in weights.

> [!question]- 2. A payoff table has no probabilities. The manager "does not want to regret not having chosen the best alternative for the state that occurs." Which criterion, and what is built first?
> > [!success]- Answer
> > Minimax regret. First build the regret table by subtracting each payoff from the best payoff of its column; take the largest regret of each row; choose the row with the smallest of these (Worked Example 2).

> [!question]- 3. Why does the optimum of a linear program always occur at a corner of the feasible region, and what happens if the iso-profit line is parallel to one edge?
> > [!success]- Answer
> > The objective is linear, so moving its line outward touches the region last at an extreme point. If the line is parallel to a binding edge, the whole edge is optimal (alternate optima) and both its corners give the same $Z$.

> [!question]- 4. In an M/M/1 queue, the arrival rate rises from 8 to 9 per hour with $\mu=10$. By how much does the average time in the system change?
> > [!success]- Answer
> > $W=1/(\mu-\lambda)$: from $1/2=0.5$ h (30 min) to $1/1=1.0$ h (60 min). A 12.5 % rise in arrivals doubles the time in the system because utilization moves from 0.8 to 0.9 on the steep part of the curve.

> [!question]- 5. A demand series is rising by a steady 4 units per period. Why is a 3-period moving average forecast always low, and by about how much?
> > [!success]- Answer
> > The average of the last three values is centered on period $t-1$, so it equals $D_t-4$ (one period of growth below the latest value). The true next value is $D_t+4$, so the forecast is low by about **8 units**, that is $(N-1)/2+1=2$ periods of growth. A trend model, or a heavier weight on recent data, reduces the lag.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The board asks this chapter in two ways: **who or what is it** (a definition or a name) and **compute it** (payoff table, expected value, LP, queue, forecast). Settle the definitions by the keyword; run the numbers by the steps below.

### Pattern 1. Term and "who said" recognition

**Spot it.** A short description with no numbers: "experts who never meet", "accept the first alternative that is good enough", "set jointly by manager and employee".

**3-Minute Steps.**

1. Match the keyword: **Delphi** (anonymous expert rounds), **nominal group** (silent writing, then ranking), **brainstorming** (no criticism), **bounded rationality / satisficing** (Simon), **programmed** (routine, rule), **non-programmed** (novel), **MBO** (Drucker, joint goals), **SMART** (measurable, time-bound), **SWOT** (internal S, W; external O, T), **Five Forces** (Porter; entrants, suppliers, buyers, substitutes, rivalry).
2. For levels: strategic = top, long, whole firm; tactical = middle, medium; operational = supervisors, short.
3. Eliminate choices that name a different technique by its keyword.

**Traps and conventions.** Planning horizons differ by text (the footnote). Vision is the desired **future**; mission is the **purpose**. Brainstorming is an idea-generation technique only; it does not decide.

**Sanity check.** If the answer is a person, ask whether the idea is a management-theory name (Simon, Drucker, Porter) or a technique name; do not mix them.

### Pattern 2. Payoff table under uncertainty

**Spot it.** A table of alternatives against states of nature, no probabilities, and a named criterion (optimistic, pessimistic, coefficient of optimism, regret, equal likelihood).

**3-Minute Steps.**

1. Is it profit (larger is better) or cost (smaller is better)? Flip every "max" for a cost table.
2. **Maximax:** best of each row, take the largest. **Maximin:** worst of each row, take the largest.
3. **Hurwicz:** $H=\alpha(\text{best})+(1-\alpha)(\text{worst})$ for each row; take the largest.
4. **Regret:** subtract each payoff from its column maximum (cost: payoff minus column minimum); the largest regret of each row; take the smallest.
5. **Laplace:** row average; take the largest.

**Traps and conventions.** $\alpha$ multiplies the **best** payoff. For a cost table, the optimist takes the smallest cost and the pessimist's rule is minimax. Regret is built **column by column**, not row by row.

**Sanity check.** Maximax and maximin of the same table often name different rows; Hurwicz at $\alpha=1$ equals maximax and at $\alpha=0$ equals maximin; every regret entry is zero or positive and each column has at least one zero.

### Pattern 3. Expected value, EVPI

**Spot it.** The same table with probabilities; "expected value", "perfect information", "value of a forecast".

**3-Minute Steps.**

1. $EV_j=\sum p_i a_{ij}$ for each row; choose the best.
2. $EV_{PI}=\sum p_i\,(\text{best payoff in column } i)$.
3. $EVPI=EV_{PI}-\text{best }EV$ (cost table: best EV minus $EV_{PI}$).
4. Check: EVPI equals the smallest expected regret.

**Traps and conventions.** The perfect-information payoff uses the best of **each column**, with the column's own probability. EVPI is a ceiling on what a forecast is worth; it is not the price paid.

**Sanity check.** $EV_{PI}\ge$ best EV, so EVPI $\ge0$; probabilities must add to 1.

### Pattern 4. Linear programming, graphical

**Spot it.** Two products, limited hours or material, "maximize profit" or "minimize cost".

**3-Minute Steps.**

1. Define $x_1,x_2$; write $Z$ and one constraint per resource.
2. Find the intercepts of each line; shade the allowed side; include $x\ge0$.
3. List the corner points of the feasible region (axes intercepts and the intersections of the binding lines).
4. Compute $Z$ at each corner; maximize (or minimize) the best.
5. Check the optimum in every constraint; note which are binding.

**Traps and conventions.** Matching hours per unit to the right product is the commonest error. For a minimum with $\ge$ constraints the region is open; take the smallest $Z$ at a corner. A shadow price applies only to a binding constraint.

**Sanity check.** The optimum satisfies every constraint; the iso-profit line through it touches the region at one corner only.

### Pattern 5. M/M/1 queue

**Spot it.** "Arrive at an average of ... per hour", "served at ... per hour", one server; asks utilization, average number, waiting time.

**3-Minute Steps.**

1. Put $\lambda$ and $\mu$ in the same unit (per hour). Check $\lambda<\mu$.
2. $\rho=\lambda/\mu$; $P_0=1-\rho$.
3. $L=\rho/(1-\rho)$; $L_q=\rho L$.
4. $W=L/\lambda=1/(\mu-\lambda)$; $W_q=L_q/\lambda$.
5. $P(n>k)=\rho^{k+1}$.

**Traps and conventions.** "Time in the system" is $W$, "waiting time" is usually $W_q$; read the wording. A service time of $s$ minutes gives $\mu=60/s$ per hour. Convert the answer from hours to minutes at the end.

**Sanity check.** $L>L_q$ by exactly $\rho$; $W-W_q=1/\mu$; as $\rho\to1$ all averages blow up.

### Pattern 6. Forecasting

**Spot it.** A demand series; "moving average", "exponential smoothing with alpha", "trend line", "MAD".

**3-Minute Steps.**

1. **SMA:** average the last $N$ values. **WMA:** multiply each by its weight; weights add to 1.
2. **ES:** $F_{t+1}=\alpha D_t+(1-\alpha)F_t$; the first forecast is given or equals $D_1$.
3. **Trend:** $b=(n\sum tD-\sum t\sum D)/(n\sum t^2-(\sum t)^2)$, $a=(\sum D-b\sum t)/n$, $Y=a+bt$.
4. **MAD** $=\sum|e|/n$, **MSE** $=\sum e^2/n$, where $e=D-F$.

**Traps and conventions.** Count the periods carefully: the forecast for period 4 uses periods 1 to 3. Some texts start smoothing with $F_1=D_1$, others with an average of early periods; use what the problem gives. MSE divisor is $n$ unless the text says $n-1$.

**Sanity check.** The SMA, WMA and ES forecasts for a rising series lie below the last demand; the trend forecast lies on the fitted line $Y=a+bt$ and should continue the recent slope.

---

## Appendix A. Formula sheet

**Decision criteria (profit table; for cost tables reverse max and min).**

| Rule | Formula |
|---|---|
| Weighted score | $S_j=\sum w_i r_{ij}$, $\sum w_i=1$ |
| Maximax | $\max_j(\max_i a_{ij})$ |
| Maximin | $\max_j(\min_i a_{ij})$ |
| Hurwicz | $H_j=\alpha\,a_{\max,j}+(1-\alpha)\,a_{\min,j}$ |
| Regret | $r_{ij}=\max_k a_{kj}-a_{ij}$; choose $\min_j\max_i r_{ij}$ |
| Laplace | $L_j=\frac{1}{n}\sum_i a_{ij}$ |
| Expected value | $EV_j=\sum_i p_i\,a_{ij}$ |
| EV with perfect information | $EV_{PI}=\sum_i p_i\max_j a_{ij}$ |
| EVPI | $EV_{PI}-\max_j EV_j$ = minimum expected regret |

**Linear programming.** Maximize $Z=\sum c_jx_j$ subject to $\sum a_{ij}x_j\le b_i$, $x_j\ge0$. Optimum at a corner point. Shadow price = $\Delta Z$ per unit of a binding resource.

**M/M/1 queue** ($\rho=\lambda/\mu<1$).

| Quantity | Formula |
|---|---|
| Utilization | $\rho=\lambda/\mu$ |
| $P_0$, $P_n$ | $1-\rho$, $(1-\rho)\rho^n$ |
| $P(n>k)$ | $\rho^{k+1}$ |
| $L$ | $\rho/(1-\rho)=\lambda/(\mu-\lambda)$ |
| $L_q$ | $\rho^2/(1-\rho)=\rho L$ |
| $W$ | $1/(\mu-\lambda)=L/\lambda$ |
| $W_q$ | $\lambda/[\mu(\mu-\lambda)]=L_q/\lambda$ |
| Little's law | $L=\lambda W$, $L_q=\lambda W_q$ |

**Forecasting.**

| Method | Formula |
|---|---|
| Simple moving average | $F_{t+1}=\frac{1}{N}\sum_{k=0}^{N-1}D_{t-k}$ |
| Weighted moving average | $F_{t+1}=\sum w_kD_{t-k}$, $\sum w_k=1$ |
| Exponential smoothing | $F_{t+1}=\alpha D_t+(1-\alpha)F_t$; weight on age $k$ is $\alpha(1-\alpha)^k$ |
| Equivalent $\alpha$ for $N$ periods | $\alpha=2/(N+1)$ |
| Trend (least squares) | $Y_t=a+bt$; $b=\dfrac{n\sum tD-\sum t\sum D}{n\sum t^2-(\sum t)^2}$; $a=\bar D-b\bar t$ |
| Error | $e_t=D_t-F_t$ |
| MAD, MSE, MAPE | $\sum|e|/n$, $\sum e^2/n$, $\frac{100}{n}\sum|e|/D$ |
| Tracking signal | $\sum e/\text{MAD}$ |

---

## Appendix B. Board traps

1. **Hurwicz alpha is optimism.** It multiplies the best payoff; swapping reverses the answer.
2. **Cost tables reverse every rule.** The optimist takes the smallest cost; the pessimist applies minimax; regret subtracts the column minimum.
3. **Regret is column-wise.** The row maximum of a payoff table is not used to build regret.
4. **EVPI uses the best of each column**, weighted by that column's probability, and then subtracts the best EV; it is not the difference between best and worst.
5. **Brainstorming bans criticism; nominal group technique silences discussion at first; Delphi has no meeting at all.** A question about "anonymous experts at a distance" is Delphi.
6. **Planning horizons differ by text.** Short, intermediate and long are 1, 1 to 5 and over 5 years in some books; strategic is "3 to 5 years" in others; use the definition given.
7. **Vision is the future; mission is the purpose; goals are measurable.** The three are not interchangeable.
8. **SMART letters vary.** M and T are fixed; A (achievable, assignable) and R (realistic, relevant) differ by source.
9. **Five Forces analyses an industry; SWOT analyses a firm.** A competitor's new plant is a threat.
10. **M/M/1 needs $\rho<1$ and consistent units.** Convert minutes per customer to customers per hour first; $W$ includes service, $W_q$ does not.
11. **LP optimum is at a corner**; test the corners, not the middle of an edge, and check that the corner satisfies every constraint.

---

## Appendix C. Source index

No slide deck or paged source for this lesson was available. The material follows standard texts, cited by chapter topic; the printed page numbers were not looked up.

| Source | Used for | Section |
|---|---|---|
| Robbins & Coulter, *Management*: decision-making, foundations of planning and strategic management chapters | Decision steps, programmed and non-programmed, bounded rationality, group techniques, planning levels, goals, MBO, strategy, SWOT | 1, 5 |
| Morse & Babcock, *Managing Engineering and Technology*: decision-making, planning and forecasting chapters | Engineering decisions, weighted matrix, Delphi, planning | 1, 5, 6 |
| Taha, *Operations Research*: decision analysis, linear programming and queuing chapters | Payoff criteria, EV, EVPI, LP, M/M/1 | 2, 3, 4 |
| Heizer & Render and Stevenson, *Operations Management*: forecasting chapters | Moving average, smoothing, MAD, MSE, trend projection | 6 |
| Porter (*HBR*, 1979), Drucker (1954), Doran (1981), Simon | Five Forces, MBO, SMART, bounded rationality; names and dates from general sources, not checked | 1, 5 |

All numeric examples are the pack's own and were recomputed in Python.

[^horizon]: Robbins and Coulter treat short term as up to 1 year, intermediate as 1 to 5 years and long term as over 5 years. Strategic plans are usually described as spanning 3 to 5 years or longer, so the two conventions overlap but do not coincide, and other texts draw the lines differently. Use the horizon stated in the problem.

[^smart]: Texts read the A as "achievable," "attainable" or "assignable" and the R as "realistic," "relevant" or "results-based." The letters S, M and T are the same in every version.

[^f1]: The first forecast has no earlier forecast to correct. This pack sets $F_1=D_1$. Some texts start with the average of the first few periods or a given initial forecast, which changes every later forecast slightly and the MAD of Worked Example 10; the problem should state the start.
