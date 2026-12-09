---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Economics
semester: 3rd Year - 1st Semester
topic: "Annuities, depreciation & valuation"
subtopic:
  - Valuation & bonds
  - Annuities
  - Alternatives & rate of return
concepts:
  - Balance sheet, accounting equation, income statement, cash flow statement
  - Liquidity, leverage, coverage, profitability and turnover ratios
  - Common and preferred stock, dividends, constant-growth and CAPM
  - Loan amortization schedules, balance after k payments, deferred amortization
  - Bond price, premium and discount, yield to maturity, bond sinking fund
  - After-tax cost of debt, WACC, MARR
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 12 Engineering Economics, bonds (book pp. 328-329; PDF pp. 175-176), contents list PDF p. 5"
  - "Blank & Tarquin, Engineering Economy, chapters on cost of capital and financing, and on loans (chapters only)"
  - "Sullivan, Wicks & Koelling, Engineering Economy, chapters on cost of capital and the capital budgeting process (chapters only)"
  - "Sta. Maria, Engineering Economy (Philippine usage; chapter-level reference)"
status: unread
board-subject: MESL
tags:
  - Engineering-economics
  - Financial-statements
  - Financial-ratios
  - Bonds
  - Loans
  - WACC
  - MARR
needs:
  - "[[Time Value of Money, Interest and Cash Flow Equivalence]]"
  - "[[Depreciation, Depletion and Taxes]]"
---

# Financial Accounting and Capital Financing

> [!abstract] Overview
> - **Section 1 (Financial statements):** the balance sheet and the accounting equation, the income statement, the cash flow statement; one company carried through the whole pack.
> - **Section 2 (Financial ratios):** current, quick, debt-to-equity, debt ratio, times interest earned, margins, ROA, ROE, inventory and receivables turnover, worked on that company.
> - **Section 3 (Equity financing):** common and preferred stock, dividends, constant-growth valuation, the CAPM return.
> - **Section 4 (Loans):** level-payment amortization schedules, balance after $k$ payments, deferred amortization, equal-principal repayment.
> - **Section 5 (Bonds):** terms, price at a given yield, premium and discount, redemption price, yield to maturity by trial and by root finding, bond sinking fund. The board asks this section most often.
> - **Section 6 (Cost of capital):** after-tax cost of debt, WACC, setting the MARR.
> - **Worked examples:** twenty-two, in pesos. The Solving Guide and Appendices A to C close the pack.

**Sources.** The paged source is Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 *Engineering Economics*, whose bond page (book pp. 328 to 329, PDF pp. 175 to 176 of the staged copy) is cited *(Capote & Mandawe p. 329)*. The reviewer gives the bond value as a present worth and nothing on financial statements, ratios, stock, loans or the cost of capital, so those sections follow standard engineering-economy texts (Blank and Tarquin; Sullivan, Wicks and Koelling; Sta. Maria) cited by chapter only. Worked examples are board-style problems built on the relations of the section they sit in. The company of Sections 1 and 2 is an invented teaching case.

**How to read this pack.** Sections 1 and 2 are definitions and arithmetic on one set of statements; read them as a vocabulary lesson, because the board asks the terms directly. Sections 3 to 5 are present-worth calculations whose notation is that of [[Time Value of Money, Interest and Cash Flow Equivalence]]: $P$, $F$, $A$, $i$, $n$ and factors written $(X/Y,i,n)$. Section 6 combines the costs of the sources of Sections 3 and 4 into one rate and links it to the decision rules of [[Evaluating Engineering Alternatives]].

**Assumed background.** Single-payment and annuity factors and the sinking fund factor ([[Time Value of Money, Interest and Cash Flow Equivalence]]); rate of return and present-worth comparison ([[Evaluating Engineering Alternatives]]); depreciation and corporate income tax ([[Depreciation, Depletion and Taxes]]); replacement and sensitivity ([[Replacement, Breakeven and Risk]]). Capital-cost use in plant studies is in [[Power Plant Economics]].

---

## 1. Financial statements

A firm reports its position and performance in three linked statements. The **balance sheet** is a snapshot at one date. The **income statement** and the **cash flow statement** describe a period, usually a year. An engineer meets them because the numbers that feed an economic study (the investment, the debt, the tax rate, the cost of money) are drawn from them *(Blank & Tarquin, financial statements and cost of capital chapters; Sullivan et al., accounting chapter)*.

### 1.1 The balance sheet and the accounting equation

> [!info] Balance sheet
> The **balance sheet** lists what the firm owns (**assets**), what it owes to outsiders (**liabilities**) and what is left for the owners (**equity**) on a stated date.
>
> Formula: $\text{assets}=\text{liabilities}+\text{owners' equity}$ (the **accounting equation**)
>
> Units: pesos.
>
> *(Blank & Tarquin, financial statements chapter)*

The equation is an identity, not a result: equity is *defined* as assets minus liabilities, so every transaction changes at least two items and the two sides stay equal. Buying a machine for cash exchanges one asset for another. Buying it on credit raises an asset and a liability together. Selling goods for more than they cost raises assets and, through profit, equity.

Assets and liabilities are listed in order of **liquidity**, the speed with which they turn into cash or fall due.

| Group | Contents | Typical items |
|---|---|---|
| Current assets | cash or convertible within a year | cash, accounts receivable, inventory, prepaid expenses |
| Fixed (non-current) assets | used over several years | plant and equipment less accumulated depreciation, land |
| Current liabilities | due within a year | accounts payable, accrued expenses, current portion of long-term debt |
| Long-term liabilities | due after a year | bank loans, bonds payable |
| Owners' equity | the residual claim | paid-in capital (common and preferred stock), retained earnings |

> [!tip] Quick fact
> - **Assets = liabilities + equity**, always.
> - **Net (book) fixed assets** = cost $-$ accumulated depreciation (see [[Depreciation, Depletion and Taxes]]).
> - **Working capital** = current assets $-$ current liabilities.
> - **Retained earnings** (end) = retained earnings (start) + net income $-$ dividends.

> [!example] Worked Example 1. The teaching company and the accounting equation
> Luzon Precision Parts Corp. (an invented firm) shows these year-end balances in P thousand: cash 900, receivables 1,600, inventory 2,000, prepaid expenses 100, fixed assets at cost 9,000 with accumulated depreciation 2,600, accounts payable 1,300, accrued expenses 300, current portion of long-term debt 400, long-term debt 4,600, common stock 2,000, retained earnings 2,400. Check the accounting equation and find the working capital.
>
> **Basis.** Own teaching case. Source: Sections 1.1 and 1.2 *(Blank & Tarquin, financial statements chapter)*.
>
> **Assets**
>
> Current assets $=900+1\,600+2\,000+100=4\,600$
>
> Net fixed assets $=9\,000-2\,600=6\,400$
>
> Total assets $=4\,600+6\,400=11\,000$
>
> **Liabilities and equity**
>
> Current liabilities $=1\,300+300+400=2\,000$
>
> Total liabilities $=2\,000+4\,600=6\,600$
>
> Equity $=2\,000+2\,400=4\,400$
>
> Liabilities plus equity $=6\,600+4\,400=11\,000$
>
> **Working capital** $=4\,600-2\,000=2\,600$
>
> > [!success] Answer
> > **Assets 11,000 = liabilities 6,600 + equity 4,400 (P thousand); working capital P2,600 thousand.**

![[15.5-01-balance-sheet.png|480]]
*Fig. 1. Balance sheet of Example 1, P thousand. The two columns have equal height by definition.*

The balance a year earlier (needed for the cash flow statement and for averages) was: cash 1,225, receivables 1,400, inventory 1,800, prepaid 100, net fixed assets 5,900; payables 1,200, accrued 300, current debt 400, long-term debt 5,000; common stock 2,000, retained earnings 1,525. Its totals are assets 10,425, liabilities 6,900 and equity 3,525.

### 1.2 The income statement

> [!info] Income statement
> The **income statement** (profit and loss statement) reports revenue earned and the expenses incurred to earn it over a period, and ends in **net income**.
>
> Formulas: $\text{gross profit}=\text{net sales}-\text{COGS}$; $\text{EBIT}=\text{gross profit}-\text{operating expenses}$; $\text{EBT}=\text{EBIT}-\text{interest}$; $\text{net income}=\text{EBT}-\text{income tax}$
>
> Units: pesos per period.
>
> *(Blank & Tarquin, financial statements chapter)*

The lines of the statement mean the following.

- **Revenue (net sales):** sales less returns and discounts.
- **Cost of goods sold (COGS):** the materials, direct labor and factory overhead of the goods *sold* in the period (goods produced but unsold are excluded).
- **Gross profit:** what remains to cover everything else.
- **Operating expenses:** selling, administration and **depreciation**.
- **EBIT** (earnings before interest and taxes), also **operating income:** profit from operations before the way the firm is financed is counted.
- **Interest expense:** the price of debt. It is deducted before tax, which is why debt is cheaper than equity after tax (Section 6.1).
- **Net income:** what belongs to the owners; paid out as **dividends** or kept as **retained earnings**.

> [!example] Worked Example 2. Income statement of the teaching company
> For the year, net sales are P12,000 thousand, COGS 7,200, selling and administrative expenses 2,100, depreciation 600, interest 400. The corporate tax rate is taken as 25 % (the regular rate for Philippine domestic corporations under the CREATE Act; the rate is outside the reviewer sources and was not checked in the cloud). Dividends paid are P400 thousand.
>
> **Basis.** Own teaching case; the year-start retained earnings are 1,525.
>
> **Gross profit** $=12\,000-7\,200=4\,800$
>
> **Operating expenses** $=2\,100+600=2\,700$
>
> **EBIT** $=4\,800-2\,700=2\,100$
>
> **EBT** $=2\,100-400=1\,700$
>
> **Tax** $=0.25(1\,700)=425$
>
> **Net income** $=1\,700-425=1\,275$
>
> **Retained earnings**: added $=1\,275-400=875$; year-end $=1\,525+875=2\,400$, which agrees with the balance sheet of Example 1.
>
> > [!success] Answer
> > **Gross profit 4,800; EBIT 2,100; net income P1,275 thousand; P875 thousand retained.**

![[15.5-02-income-statement.png|520]]
*Fig. 2. Income statement of Example 2, P thousand. Blue bars are subtotals, red bars are deductions.*

> [!note] What the board tests
> The board asks the **vocabulary** (the certificate of what a bond is, what a premium is; Section 5) far more often than it asks for a full income statement. Costing method is also asked qualitatively: a firm using full absorption costing carries more fixed cost in inventory than one using variable costing, so cost of goods sold and profit differ; and in an inflationary period a first-in first-out firm shows higher profit and higher inventory value than a last-in first-out firm *(Sullivan et al., accounting chapter)*.

### 1.3 The cash flow statement

Profit is not cash. Depreciation lowers income but no cash leaves; a sale on credit raises income before the cash arrives; inventory bought but unsold has used cash without touching income. The **cash flow statement** reconciles net income with the change in the cash balance and sorts the flows by purpose *(Blank & Tarquin, financial statements chapter)*.

> [!info] Cash flow statement
> The **cash flow statement** reports cash received and paid in three groups: **operating** (running the business), **investing** (buying and selling long-lived assets) and **financing** (raising and repaying debt and equity, paying dividends).
>
> Formula (indirect method): $\text{CFO}=\text{net income}+\text{depreciation}-\Delta(\text{receivables})-\Delta(\text{inventory})+\Delta(\text{payables})$, and $\Delta\text{cash}=\text{CFO}+\text{CFI}+\text{CFF}$
>
> Units: pesos per period.
>
> *(Blank & Tarquin, financial statements chapter)*

The **indirect method** starts from net income and corrects it: depreciation is added back; an increase in a current asset is a use of cash (subtract); an increase in a current liability is a source (add).

> [!example] Worked Example 3. Cash flow statement of the teaching company
> Use the statements of Examples 1 and 2 and the prior-year balances of Section 1.1. Prepare the cash flow statement.
>
> **Basis.** Interest and dividends: dividends are in financing, interest is already inside net income.
>
> **Operating**
>
> $\Delta\text{receivables}=1\,600-1\,400=+200$; $\Delta\text{inventory}=2\,000-1\,800=+200$; $\Delta\text{payables}=1\,300-1\,200=+100$
>
> $\text{CFO}=1\,275+600-200-200+100=1\,575$
>
> **Investing**
>
> Net fixed assets rose from 5,900 to 6,400 after 600 of depreciation, so purchases were $6\,400-5\,900+600=1\,100$
>
> $\text{CFI}=-1\,100$
>
> **Financing**
>
> Debt fell from $400+5\,000=5\,400$ to $400+4\,600=5\,000$: repayment 400. Dividends 400.
>
> $\text{CFF}=-400-400=-800$
>
> **Net change** $=1\,575-1\,100-800=-325$; cash $=1\,225-325=900$, as on the balance sheet.
>
> > [!success] Answer
> > **CFO +1,575; CFI -1,100; CFF -800; cash falls P325 thousand to P900 thousand.**

![[15.5-03-cash-flow-statement.png|520]]
*Fig. 3. Cash flow statement of Example 3, P thousand: opening cash to closing cash.*

> [!tip] Quick fact
> - **Depreciation is added back** in operating cash flow because it is a non-cash expense; it reduces tax, which is its cash effect ([[Depreciation, Depletion and Taxes]]).
> - A firm can show profit and still run out of cash when receivables and inventory grow faster than sales.

---

## 2. Financial ratios

A ratio compares two statement items so that firms of different size, or one firm in different years, can be compared. Ratios fall into five families, and a lender or an investor reads one from each *(Blank & Tarquin; Sullivan et al., accounting chapters)*.

| Family | Question | Ratios |
|---|---|---|
| Liquidity | Can the firm pay what falls due within a year? | current, quick |
| Leverage | How much of the firm is financed by debt? | debt-to-equity, debt ratio |
| Coverage | Can operations carry the interest? | times interest earned |
| Profitability | How much is earned per peso of sales, assets, equity? | gross and net margin, ROA, ROE |
| Activity | How fast do assets turn into sales and cash? | inventory and receivables turnover |

### 2.1 Definitions

> [!info] Liquidity ratios
> **Current ratio** $=\dfrac{\text{current assets}}{\text{current liabilities}}$. **Quick (acid-test) ratio** $=\dfrac{\text{cash}+\text{marketable securities}+\text{receivables}}{\text{current liabilities}}$, equivalently $\dfrac{\text{current assets}-\text{inventory}-\text{prepaid}}{\text{current liabilities}}$.
>
> Inventory is excluded from the quick ratio because it must still be sold, and then collected, before it pays a creditor.
>
> *(Blank & Tarquin; Sullivan et al., accounting chapters)*

> [!info] Leverage and coverage ratios
> **Debt-to-equity** $=\dfrac{\text{total liabilities}}{\text{owners' equity}}$. **Debt ratio** $=\dfrac{\text{total liabilities}}{\text{total assets}}$. **Times interest earned (TIE)** $=\dfrac{\text{EBIT}}{\text{interest expense}}$.
>
> The first two are linked: $D/E=\dfrac{\text{debt ratio}}{1-\text{debt ratio}}$.
>
> *(Blank & Tarquin; Sullivan et al., accounting chapters)*

> [!info] Profitability ratios
> **Gross margin** $=\dfrac{\text{gross profit}}{\text{net sales}}$. **Net margin** $=\dfrac{\text{net income}}{\text{net sales}}$. **Return on assets** $\text{ROA}=\dfrac{\text{net income}}{\text{total assets}}$. **Return on equity** $\text{ROE}=\dfrac{\text{net income}}{\text{owners' equity}}$.
>
> *(Blank & Tarquin; Sullivan et al., accounting chapters)*

> [!info] Activity (turnover) ratios
> **Inventory turnover** $=\dfrac{\text{COGS}}{\text{inventory}}$; **days in inventory** $=\dfrac{365}{\text{inventory turnover}}$. **Receivables turnover** $=\dfrac{\text{net credit sales}}{\text{receivables}}$; **average collection period** (days sales outstanding) $=\dfrac{365}{\text{receivables turnover}}$.
>
> *(Blank & Tarquin; Sullivan et al., accounting chapters)*

Two conventions need a decision in every problem. Balance-sheet items are taken at **year end** unless the stem says "average", in which case the average of opening and closing balances is used. A year is taken as 365 days unless the stem says 360.

### 2.2 The company worked through

> [!example] Worked Example 4. Ratios of the teaching company
> Compute every ratio of Section 2.1 from the statements of Examples 1 and 2 (year-end balances).
>
> **Basis.** P thousand. Current assets 4,600; current liabilities 2,000; cash 900; receivables 1,600; inventory 2,000; total liabilities 6,600; equity 4,400; total assets 11,000; sales 12,000; COGS 7,200; gross profit 4,800; EBIT 2,100; interest 400; net income 1,275.
>
> **Liquidity**
>
> Current ratio $=4\,600/2\,000=2.30$
>
> Quick ratio $=(900+1\,600)/2\,000=1.25$
>
> **Leverage and coverage**
>
> $D/E=6\,600/4\,400=1.50$
>
> Debt ratio $=6\,600/11\,000=0.60$; check: $0.60/(1-0.60)=1.50$
>
> $\text{TIE}=2\,100/400=5.25$
>
> **Profitability**
>
> Gross margin $=4\,800/12\,000=40.0\ \%$; net margin $=1\,275/12\,000=10.63\ \%$
>
> $\text{ROA}=1\,275/11\,000=11.59\ \%$; $\text{ROE}=1\,275/4\,400=28.98\ \%$
>
> **Activity**
>
> Inventory turnover $=7\,200/2\,000=3.60$; days in inventory $=365/3.60=101.4$
>
> Receivables turnover $=12\,000/1\,600=7.50$ (all sales taken as credit sales); collection period $=365/7.50=48.7$ days
>
> **With average balances** (opening balances of Section 1.1): $\text{ROA}=1\,275/10\,712.5=11.90\ \%$, $\text{ROE}=1\,275/3\,962.5=32.18\ \%$, inventory turnover $7\,200/1\,900=3.79$, receivables turnover $12\,000/1\,500=8.00$.
>
> > [!success] Answer
> > **Current 2.30; quick 1.25; D/E 1.50; debt ratio 0.60; TIE 5.25; gross margin 40.0 %; net margin 10.63 %; ROA 11.59 %; ROE 28.98 %; inventory turnover 3.60 (101 days); receivables turnover 7.50 (48.7 days).**

![[15.5-04-current-vs-quick.png|480]]
*Fig. 4. Current assets of Example 4 against current liabilities. Removing inventory and prepaid items cuts the coverage from 2.30 to 1.25.*

> [!tip] Quick fact
> - Quick $\le$ current ratio, always.
> - $\text{ROE}=\text{ROA}\times\dfrac{\text{assets}}{\text{equity}}$; here $11.59\ \%\times 2.5=28.98\ \%$.
> - A conventional rule of thumb is a current ratio near 2 and a quick ratio near 1, but acceptable levels depend on the industry.

### 2.3 Reading ratios together

A single ratio misleads; the board's questions combine them.

> [!example] Worked Example 5. A banker reads a current ratio of 2.0 and an acid-test ratio of 0.5
> A firm applying for a short-term loan has a current ratio of 2.0, an acid-test ratio of 0.5 and an accounts receivable period of 70 days. What does the banker conclude? *(board type: current and acid-test ratios with a collection period)*
>
> **Basis.** Let current liabilities be $L$. Current assets $=2.0L$; cash plus receivables $=0.5L$.
>
> **Share of current assets in inventory and prepaid items**
>
> $\dfrac{2.0L-0.5L}{2.0L}=0.75$
>
> Three-quarters of the current assets are inventory, which has not yet been sold.
>
> **Collection.** Seventy days to collect is slow against the usual 30 to 45 days of credit terms.
>
> The liquidity that the current ratio of 2.0 suggests is therefore mostly stock; the firm should reduce inventory and collect faster before the loan is judged safe.
>
> > [!success] Answer
> > **The loan is not obviously safe: inventories are 75 % of current assets and collections are slow, so the firm should both lower inventory and collect its invoices more aggressively (all of the offered actions).**

### 2.4 Leverage and return on equity

Debt raises ROE as long as the assets earn more than the debt costs after tax. The mechanism is that the lenders' share of the assets earns the same operating profit but receives only a fixed interest.

> [!example] Worked Example 6. Effect of the debt ratio on ROE
> Luzon Precision Parts has assets of P11,000 thousand earning EBIT of P2,100 thousand regardless of financing. Interest is 8 % on debt, tax 25 %. Find ROE with a debt ratio of 0 and of 0.60.
>
> **Basis.** Total assets unchanged; equity $=$ assets $-$ debt.
>
> **No debt**
>
> $\text{NI}=2\,100(0.75)=1\,575$; $\text{ROE}=1\,575/11\,000=14.32\ \%$
>
> **Debt ratio 0.60** (debt $=6\,600$, equity $=4\,400$)
>
> Interest $=0.08(6\,600)=528$; $\text{NI}=(2\,100-528)(0.75)=1\,179$
>
> $\text{ROE}=1\,179/4\,400=26.80\ \%$
>
> > [!success] Answer
> > **ROE 14.32 % without debt and 26.80 % at a debt ratio of 0.60.** The gain is paid for in risk: TIE falls from infinity to $2\,100/528=3.98$.

![[15.5-05-leverage-roe.png|480]]
*Fig. 5. ROE against the debt ratio for Example 6. The dashed line is the unlevered after-tax return on assets.*

> [!warning] Convention split: "debt-to-equity"
> Some texts use **total liabilities** over equity (1.50 here); others use only **interest-bearing debt** over equity ($5\,000/4\,400=1.14$). The board's wording decides; when it says "total debt" or "liabilities" use total liabilities.[^de-def] *(Blank & Tarquin; Sullivan et al., accounting chapters)*

---
## 3. Equity financing

**Equity** is money supplied by the owners. It has no repayment date and no fixed return; the owners receive whatever remains after creditors are paid. A firm raises equity by selling stock or by retaining earnings *(Blank & Tarquin, cost of capital chapter; Sullivan et al., capital financing chapter)*.

### 3.1 Common and preferred stock

| Feature | Common stock | Preferred stock |
|---|---|---|
| Claim on earnings | residual, no fixed amount | fixed dividend, usually stated as a percentage of par |
| Priority on dividends and in liquidation | last | ahead of common, behind creditors |
| Voting | yes | usually none |
| Dividend omitted | no obligation | often **cumulative**: unpaid dividends accumulate and are paid before common receives any |
| Risk and expected return | highest | between debt and common |

> [!info] Par value, dividend, retained earnings
> **Par (face) value** is the nominal amount printed on a share; a preferred dividend is a stated rate of par. A **dividend** is a distribution of profit to shareholders, declared by the board of directors; it is not an expense and is not tax-deductible. **Retained earnings** are profit kept in the firm, which belong to the common shareholders and have a cost, the return they expect on that money (Section 6.2).
>
> *(Blank & Tarquin, cost of capital chapter)*

The tax treatment is the central practical difference from debt: interest is deducted before tax, dividends are not.

### 3.2 Valuing stock

A share is worth the present worth of the dividends it will pay, discounted at the return $k$ that investors require for the risk.

> [!info] Preferred stock value
> A preferred share with a fixed dividend $D$ forever is a perpetuity. Formula: $P_0=\dfrac{D}{k_p}$ and equivalently $k_p=D/P_0$ (use the **net** price when issue costs apply).
>
> *(Blank & Tarquin, cost of capital chapter)*

> [!info] Constant-growth (Gordon) common stock value
> When the dividend grows at a constant rate $g$ forever and the next dividend is $D_1$: $P_0=\dfrac{D_1}{k-g}$, valid for $k>g$. The return investors require is then $k=\dfrac{D_1}{P_0}+g$: the dividend yield plus growth.
>
> Units: pesos per share.
>
> *(Blank & Tarquin, cost of capital chapter; Sullivan et al., capital financing chapter)*

This is the geometric-gradient present worth of [[Time Value of Money, Interest and Cash Flow Equivalence]] taken to an infinite life: for $k>g$ the factor $[1-((1+g)/(1+k))^n]/(k-g)$ tends to $1/(k-g)$.

> [!example] Worked Example 7. Value of preferred and of common stock
> (a) A preferred share of par P100 pays 8 % and investors require 10 %. (b) A common share will pay P4 one year from now, the dividend grows 5 % a year, and investors require 12 %. Find each price, and check (b) by valuing three dividends plus the share price at the end of year 3.
>
> **Basis.** Own board-style example on the formulas above.
>
> **(a)** $D=0.08(100)=8$; $P_0=8/0.10=80$
>
> **(b)** $P_0=4/(0.12-0.05)=57.14$
>
> **Check.** $D_2=4.20$, $D_3=4.41$, $P_3=D_4/(k-g)=4(1.05)^3/0.07=66.15$
>
> $P_0=\dfrac{4}{1.12}+\dfrac{4.20}{1.12^2}+\dfrac{4.41}{1.12^3}+\dfrac{66.15}{1.12^3}=57.14$
>
> > [!success] Answer
> > **(a) P80 per preferred share. (b) P57.14 per common share.**

![[15.5-06-stock-valuation.png|480]]
*Fig. 6. Constant-growth price against the required return for several growth rates, D1 = P4 (Example 7b marked).*

### 3.3 The required return from the capital asset pricing model

The **capital asset pricing model (CAPM)** sets the return required on a stock from its market risk: $k=r_f+\beta(r_m-r_f)$, where $r_f$ is the risk-free rate (the treasury bill rate), $\beta$ is the stock's volatility relative to the market and $r_m-r_f$ is the market risk premium *(Blank & Tarquin, cost of capital chapter)*.

> [!example] Worked Example 8. Expected return from the volatility
> The volatility of a stock is 1.5 times the market average, the risk premium for buying stocks averages 8.3 % and the treasury bill rate is 10 %. Find the expected return. *(board type: CAPM)*
>
> **Basis.** "Risk premium" means $r_m-r_f$.
>
> $k=10+1.5(8.3)=10+12.45=22.45\ \%$
>
> > [!success] Answer
> > **22.45 %**, which the printed options round to 22.50 %. With a treasury rate of 7 % the same stem gives $7+12.45=19.45\ \%$.

### 3.4 Dividend streams treated as annuities

The board's "stock certificate" problems are annuity-plus-lump-sum present worths; the word *dividend* is a fixed periodic payment.

> [!example] Worked Example 9. Value of a mining company certificate
> A certificate guarantees a dividend of P100 at the end of each year for 10 years and a final additional payment of P1,200 at the end of 10 years. Money is worth 12 % effective. What is the certificate worth now? *(board type: dividend annuity plus redemption)*
>
> **Basis.** The P1,200 is paid together with the tenth dividend.
>
> $(P/A,12\%,10)=5.650223$ and $(P/F,12\%,10)=0.321973$
>
> $P=100(5.650223)+1\,200(0.321973)=565.02+386.37=951.39$
>
> > [!success] Answer
> > **P951.39**, the printed key.

> [!note] A stem that does not match its key
> A twin of this problem states 12 dividends of P120 and a final payment at the end of **10** years. Taking it literally, $120(P/A,12\%,12)+1\,200(P/F,12\%,10)=120(6.194374)+1\,200(0.321973)=743.32+386.37=1\,129.69$, which is the printed key (P1,129.69).[^cert-stem] A reader who assumes the payment falls at year 12 would get $743.32+1\,200(0.256675)=1\,051.33$ and would match no key.

---

## 4. Debt financing: loans

**Debt** is money lent for a fixed return and a fixed repayment date. The lender has priority over owners and the interest is deductible for tax. Debt takes two principal forms: a **loan** repaid in installments (this section), and a **bond** sold to many lenders (Section 5) *(Blank & Tarquin; Sullivan et al., financing chapters)*.

### 4.1 Amortization with level payments

> [!info] Amortization
> **Amortization** is any method of repaying a debt, principal and interest included, by a series of equal payments at equal intervals. Each payment first covers the interest on the unpaid balance and the remainder reduces the principal.
>
> Formula: $A=P\,(A/P,i,n)=P\dfrac{i(1+i)^n}{(1+i)^n-1}$
>
> Interest in period $t$: $I_t=iB_{t-1}$; principal repaid: $A-I_t$; new balance: $B_t=B_{t-1}-(A-I_t)$.
>
> *(Capote & Mandawe, annuity section, book pp. 317-325; Blank & Tarquin, loans)*

> [!example] Worked Example 10. Amortization schedule
> A loan of P500,000 is repaid by five equal end-of-year payments at 10 % effective. Find the payment, build the schedule and the total interest.
>
> **Basis.** Ordinary annuity, first payment one year after the loan.
>
> $(A/P,10\%,5)=0.263797$
>
> $A=500\,000(0.263797)=131\,898.74$
>
> | Year | Interest on balance | Principal repaid | Payment | Balance after payment |
> |---|---|---|---|---|
> | 1 | 50,000.00 | 81,898.74 | 131,898.74 | 418,101.26 |
> | 2 | 41,810.13 | 90,088.61 | 131,898.74 | 328,012.65 |
> | 3 | 32,801.26 | 99,097.48 | 131,898.74 | 228,915.17 |
> | 4 | 22,891.52 | 109,007.22 | 131,898.74 | 119,907.95 |
> | 5 | 11,990.79 | 119,907.95 | 131,898.74 | 0.00 |
>
> Total interest $=5(131\,898.74)-500\,000=159\,493.70$
>
> > [!success] Answer
> > **P131,898.74 per year; total interest P159,493.70; the final balance is zero.**

![[15.5-07-loan-split.png|480]]
*Fig. 7. Interest and principal in each payment of Example 10. Interest falls as the balance falls.*

> [!tip] Quick fact
> - The payments are level; the **interest share falls and the principal share rises** each period.
> - The principal repaid in successive periods grows by the factor $(1+i)$: $81\,898.74(1.10)=90\,088.61$.
> - The last payment must clear the balance exactly; the final line of a schedule is the check.

### 4.2 Balance after $k$ payments, and interest in a payment

The balance outstanding after $k$ payments is the present worth of the payments still to come (the **prospective** method), or equivalently the loan compounded less the payments compounded (the **retrospective** method).

> [!info] Outstanding balance
> $B_k=A\,(P/A,i,n-k)=P(1+i)^k-A\,(F/A,i,k)$. Interest in payment $k+1$ is $iB_k$.
>
> *(Blank & Tarquin, loans)*

> [!example] Worked Example 11. Balance after two payments and interest in the third
> For the loan of Example 10 find the balance after the second payment and the interest included in the third payment.
>
> **Basis.** $A=131\,898.74$, $n=5$, $k=2$.
>
> **Prospective:** $(P/A,10\%,3)=2.486852$
>
> $B_2=131\,898.74(2.486852)=328\,012.65$
>
> **Retrospective:** $(F/A,10\%,2)=2.10$
>
> $B_2=500\,000(1.10)^2-131\,898.74(2.10)=605\,000-276\,987.35=328\,012.65$
>
> **Interest in payment 3** $=0.10(328\,012.65)=32\,801.26$
>
> > [!success] Answer
> > **Balance P328,012.65; interest in the third payment P32,801.26.** The two methods agree and match the schedule of Example 10.

### 4.3 Compounding periods, deferral and equal principal

When interest is compounded more often than payments are made, convert to the effective rate per payment period first ([[Time Value of Money, Interest and Cash Flow Equivalence]]).

> [!example] Worked Example 12. Nominal rate compounded semiannually
> A factory operator buys a generator set for P10,000 and pays a uniform sum at the end of each year for 5 years at 8 % compounded semiannually, the final payment cancelling principal and interest. Find the annual payment. *(board type: loan with nominal rate)*
>
> **Basis.** Annual payments, so the rate per year is the effective rate.
>
> $i_{\text{eff}}=(1+0.08/2)^2-1=0.0816$
>
> $(A/P,8.16\%,5)=0.251514$
>
> $A=10\,000(0.251514)=2\,515.14$
>
> > [!success] Answer
> > **P2,515.14.** With annual compounding at 8 % the payment would be P2,504.56.

> [!example] Worked Example 13. Deferred amortization
> A man borrows P500,000 and will repay it in 10 equal annual payments beginning **5 years after the loan was acquired**. Money is worth 10 % compounded annually. Find the payment. *(board type: deferred annuity)*
>
> **Basis.** "Beginning 5 years after" means the first payment is at the end of year 5, so the debt is compounded 4 years before the annuity starts one year later.
>
> **Debt at year 4:** $500\,000(1.10)^4=500\,000(1.4641)=732\,050$
>
> $(A/P,10\%,10)=0.162745$
>
> $A=732\,050(0.162745)=119\,137.77$
>
> > [!success] Answer
> > **P119,137.77.**

> [!example] Worked Example 14. Level payments against equal principal
> For the loan of Example 10 compare the equal-principal plan (P100,000 of principal each year plus interest on the balance) with the level-payment plan.
>
> **Basis.** 10 % on the opening balance.
>
> | Year | Opening balance | Interest | Payment (principal 100,000 + interest) |
> |---|---|---|---|
> | 1 | 500,000 | 50,000 | 150,000 |
> | 2 | 400,000 | 40,000 | 140,000 |
> | 3 | 300,000 | 30,000 | 130,000 |
> | 4 | 200,000 | 20,000 | 120,000 |
> | 5 | 100,000 | 10,000 | 110,000 |
>
> Total interest $=150\,000$, against 159,493.70 for level payments.
>
> > [!success] Answer
> > **Equal principal pays P9,493.70 less interest in total but needs a heavier first payment (P150,000 against P131,898.74).** Both plans have present worth P500,000 at 10 %.

![[15.5-08-loan-balances.png|480]]
*Fig. 8. Outstanding balances under the two plans of Examples 10 and 14, P thousand.*

> [!note] What the board tests
> The board asks the payment (an $(A/P)$ calculation, for instance P10,000 repaid over 6 years at 12 % annually is $10\,000(0.243226)=2\,432.26$), the balance after some payments, the interest in a given payment, and deferral. For a monthly loan the rate per month is the nominal rate over 12: P300,000 over 24 months at 12 % nominal gives $A=300\,000(0.047073)=14\,122.04$, of which the first month's interest is P3,000 and principal P11,122.04.

---

## 5. Bonds

### 5.1 What a bond is

> [!info] Bond
> A **bond** is a certificate of indebtedness of a corporation (or government), usually for a period of not less than 10 years, by which the issuer binds itself to pay the holder a stated sum at a stated date and interest in the meantime. It is often guaranteed by a mortgage on certain assets of the issuer.
>
> *(Capote & Mandawe p. 328; Sta. Maria, bonds)*

A bond is a loan in which the lender can sell the claim to someone else, so the price of the claim moves with the market. Eight terms carry the whole subject.

| Term | Symbol | Meaning |
|---|---|---|
| **Face (par) value** | $F$ | the borrowed principal named on the bond; the coupon is figured on it |
| **Bond rate (coupon rate)** | $r$ | interest rate stated on the bond, per interest period |
| **Coupon (dividend) payment** | $Fr$ | the periodic interest, fixed for the life of the bond |
| **Redemption (maturity) value** | $R$ | the amount repaid at maturity; equals $F$ when "redeemed at par", more when redeemed "at 110 %" |
| **Investment rate, yield** | $i$ | the return per period the buyer requires or actually earns |
| **Number of periods** | $n$ | interest periods before redemption |
| **Premium** | $P-R$ | amount by which the price exceeds the redemption value |
| **Discount** | $R-P$ | amount by which the price falls short of the redemption value |

> [!tip] Quick fact
> - The coupon is **fixed in pesos** ($Fr$); the yield moves with the market.
> - **Price below redemption value: bought at a discount; above: at a premium.** When bought at a discount, each coupon is too small to pay all the interest due on the investor's price; the shortfall is made up by the larger redemption.
> - The **flat price** is the actual purchase price on any day; the difference between the flat price and the quoted price is the **accrued interest**.
> - A **consol** is a government bond with no maturity; its value is $Fr/i$.
> - Types named by the security behind them: **mortgage**, **collateral trust** (pledged securities), **equipment obligation** or **lien** (equipment, railroad), **debenture** (no security, only the issuer's promise), **joint** (issued by two or more corporations); by form: **registered** (the owner's name recorded), **coupon** (coupons attached); **serial** bonds are redeemed in installments.

![[15.5-09-bond-cash-flows.png|520]]
*Fig. 9. Cash flows of a P1,000 bond, 10 % coupon, 8 years, redeemed at par: the investor pays the price and receives $Fr$ each year and $R$ at the end. Basis: Capote & Mandawe p. 329 (diagram of $Fr$ and $R$).*

### 5.2 Bond value (price) at a given yield

> [!info] Bond value
> The **value of a bond** is the present worth of all future amounts that are expected to be received through ownership of the bond *(Capote & Mandawe p. 328)*:
>
> $P=Fr\,(P/A,i,n)+R\,(P/F,i,n)=Fr\,\dfrac{1-(1+i)^{-n}}{i}+R(1+i)^{-n}$
>
> where $P$ is the bond value before redemption, $F$ the face value, $R$ the redemption price, $r$ the bond rate, $i$ the investment rate and $n$ the number of periods before redemption *(Capote & Mandawe p. 329)*.
>
> Units: pesos.

Two conditions must hold, and most wrong answers break one of them.

1. $r$, $i$ and $n$ refer to the **same period**. A bond that pays twice a year uses $r$ per half-year (annual coupon rate over 2), $i$ per half-year (the nominal yield over 2) and $n$ equal to twice the years.
2. $Fr$ is figured on the **face** value, never on the redemption value or the price.

> [!example] Worked Example 15. Price when redeemed at par, and at a premium redemption
> A P1,000 bond with a bond rate of 9 % payable annually is to be redeemed at P1,050 at the end of 6 years. What should the selling price be to yield 8 %? *(board type: annual coupon, redemption above par)*
>
> **Basis.** $F=1\,000$, $r=0.09$, $R=1\,050$, $i=0.08$, $n=6$.
>
> $Fr=1\,000(0.09)=90$
>
> $(P/A,8\%,6)=4.622880$ and $(P/F,8\%,6)=0.630170$
>
> $P=90(4.622880)+1\,050(0.630170)=416.06+661.68=1\,077.74$
>
> > [!success] Answer
> > **P1,077.74**, a premium over both the face and the redemption value, because the 9 % coupon is above the 8 % yield. If it were redeemed at par the price would be $416.06+630.17=1\,046.23$.

> [!example] Worked Example 16. Price of an annual-coupon bond at three yields
> Find the price of a P1,000 bond with a 10 % coupon, 8 years to redemption at par, at yields of 8 %, 10 % and 12 %.
>
> **Basis.** $Fr=100$, $n=8$.
>
> | Yield $i$ | $(P/A,i,8)$ | $(P/F,i,8)$ | $P=100(P/A)+1\,000(P/F)$ |
> |---|---|---|---|
> | 8 % | 5.746639 | 0.540269 | 574.66 + 540.27 = **1,114.93** |
> | 10 % | 5.334926 | 0.466507 | 533.49 + 466.51 = **1,000.00** |
> | 12 % | 4.967640 | 0.403883 | 496.76 + 403.88 = **900.65** |
>
> > [!success] Answer
> > **P1,114.93 at 8 % (premium), P1,000.00 at 10 % (par), P900.65 at 12 % (discount).**

![[15.5-10-price-yield.png|480]]
*Fig. 10. Price against yield for the bond of Example 16. The curve is convex and crosses face value at yield = coupon rate.*

> [!important] Why price falls when yield rises
> The coupons and redemption are fixed. A buyer who requires a higher yield must pay less today for the same stream, so price and yield move in opposite directions. The relation is not a straight line: a rise of one percentage point from 10 % lowers the price to $948.54$ (a fall of P51.46) while a fall of one point raises it to $1\,055.35$ (a gain of P55.35). Longer bonds move more.

Over time the price of a bond bought to yield a constant $i$ moves toward the redemption value, because fewer discounted periods remain.

| Years left | 8 | 6 | 4 | 2 | 1 |
|---|---|---|---|---|---|
| Price at yield 8 % (premium) | 1,114.93 | 1,092.46 | 1,066.24 | 1,035.67 | 1,018.52 |
| Price at yield 12 % (discount) | 900.65 | 917.77 | 939.25 | 966.20 | 982.14 |

![[15.5-11-pull-to-par.png|480]]
*Fig. 11. Price of the Example 16 bond as time passes, at three constant yields. Values from the table above.*

### 5.3 Semiannual coupons

Most bonds in board problems pay interest twice a year. The change is only in the period.

> [!example] Worked Example 17. Bond of P10,000 with semiannual interest
> A man wants 14 % nominal interest compounded semiannually on a bond investment. How much should he be willing to pay for a 12 %, P10,000 bond that matures in 10 years and pays interest semiannually? *(board type: semiannual coupon at a nominal yield)*
>
> **Basis.** Redeemed at par. Per half-year: $r=0.12/2=0.06$, $i=0.14/2=0.07$; $n=2(10)=20$.
>
> $Fr=10\,000(0.06)=600$
>
> $(P/A,7\%,20)=10.594014$ and $(P/F,7\%,20)=0.258419$
>
> $P=600(10.594014)+10\,000(0.258419)=6\,356.41+2\,584.19=8\,940.60$
>
> > [!success] Answer
> > **P8,940.60**, a discount, because the 14 % yield is above the 12 % coupon.

> [!example] Worked Example 18. Certificate at 6 % semiannual to earn 8 %
> A certificate of face value P100,000 bears interest of 6 % a year payable semiannually and is due in 6 years. If the buyer wants to earn 8 % (semiannually), how much must he pay? *(board type: semiannual coupon)*
>
> **Basis.** Per half-year: $Fr=100\,000(0.03)=3\,000$, $i=0.04$, $n=12$.
>
> $(P/A,4\%,12)=9.385074$ and $(P/F,4\%,12)=0.624597$
>
> $P=3\,000(9.385074)+100\,000(0.624597)=28\,155.22+62\,459.70=90\,614.93$ (to the cent, after the rounding of the factors)
>
> > [!success] Answer
> > **P90,614.93.**

> [!example] Worked Example 19. Redemption above par, bought three years ahead
> A P1,000, 6 % bond pays interest semiannually and will be redeemed at 110 % on a date exactly 3 years after it is bought. It is bought to yield 4 % (nominal, semiannually). Find the price. *(board type: redemption premium)*
>
> **Basis.** $F=1\,000$; $R=1.10(1\,000)=1\,100$; per half-year $Fr=1\,000(0.03)=30$, $i=0.02$, $n=6$.
>
> $(P/A,2\%,6)=5.601431$ and $(P/F,2\%,6)=0.887971$
>
> $P=30(5.601431)+1\,100(0.887971)=168.04+976.77=1\,144.81$
>
> > [!success] Answer
> > **P1,144.81.**

> [!example] Worked Example 20. Face value only: the "approximate" bond value
> A P1,000 face-value bond pays interest of P110 at the end of each year. It matures in 20 years. What is the bond value at 12 % compounded annually? *(board type: stated coupon in pesos)*
>
> **Basis.** The stem gives $Fr=110$ directly; redemption at par.
>
> $(P/A,12\%,20)=7.469444$ and $(P/F,12\%,20)=0.103667$
>
> $P=110(7.469444)+1\,000(0.103667)=821.64+103.67=925.31$
>
> > [!success] Answer
> > **P925.31, choose P930.** The reviewer's own options are P890, P930, P1,000 and P1,820; the stem says "approximate". With a face of P2,000 and the same P110 coupon the price is $821.64+207.33=1\,028.97$ (printed P1,029).

> [!note] Other forms of the same relation
> A bond whose face value is P40,000, bond rate 12 % and redemption P50,000 after 15 years at 10 % has $Fr=4\,800$, $(P/A,10\%,15)=7.606080$, $(P/F,10\%,15)=0.239392$ and $P=4\,800(7.606080)+50\,000(0.239392)=36\,509.18+11\,969.60=48\,478.78$. Quarterly compounding at 12 % (3 % per quarter) with a P50,000 bond at 8 % redeemed at P60,000 in 10 years gives $Fr=1\,000$, $n=40$ and $P=1\,000(23.114772)+60\,000(0.306557)=23\,114.77+18\,393.41=41\,508.18$. The coupon is on the **face**, the redemption on the **redemption value**.

### 5.4 Redemption price from the price

If the price and the yield are given, the unknown can be the redemption value.

> [!example] Worked Example 21. Redemption price of a bond sold at a premium
> A bond with par value P1,000 and bond rate 10 % payable annually sold for P1,080. If the yield is to be 12%, what must the redemption price be at the end of 8 years?
>
> **Basis.** $Fr=100$, $i=0.12$, $n=8$; solve $P=Fr(P/A)+R(P/F)$ for $R$.
>
> $(P/A,12\%,8)=4.967640$ and $(F/P,12\%,8)=2.475963$
>
> $R=\left[1\,080-100(4.967640)\right](1.12)^8=583.24(2.475963)=1\,444.07$
>
> > [!success] Answer
> > **P1,444.07.** A P1,080 price with a 10 % coupon and a 12 % yield requires a large redemption to compensate for the coupons that fall below the required return.

### 5.5 Yield to maturity

> [!info] Yield to maturity (YTM)
> The **yield to maturity** is the rate $i$ that equates the price paid with the present worth of all the bond's remaining payments, the **rate of return** of [[Evaluating Engineering Alternatives]] applied to the bond: the root of $P_0=Fr(P/A,i,n)+R(P/F,i,n)$. It is the return the buyer earns if the bond is held to maturity and the coupons are reinvested at the same rate.
>
> *(Blank & Tarquin, bond chapter; Sta. Maria, bonds)*

The equation has no closed solution in $i$. Three routes are in use; the board expects the first (trial and interpolation), and the others check it.

**Route 1. Trial and interpolation.** Pick two rates whose bond values bracket the price, then interpolate linearly between them, as for any rate of return in [[Evaluating Engineering Alternatives]].

**Route 2. Approximation formula.** For a quick first guess: $i\approx\dfrac{Fr+(R-P)/n}{(R+P)/2}$ (coupon plus the yearly share of discount or less the premium, divided by the average investment).

**Route 3. Root finding in Python.** The function $f(i)=P(i)-P_0$ falls with $i$ (Fig. 10) so it has exactly one positive root; bisection, Newton or `scipy.optimize.brentq` all converge.

> [!example] Worked Example 22. Yield of a bond that sold at a premium
> A P1,000 bond matures in 7 years with a bond rate of 8 % payable annually and is redeemed at par. If it sells at P1,050, find the yield. *(board type: yield from price)*
>
> **Basis.** $Fr=80$, $R=1\,000$, $n=7$, $P_0=1\,050$. The price is above par, so the yield is below the 8 % coupon.
>
> **Trial values** (bracketing rows; the row of the answer is bold)
>
> | $i$ | $(P/A,i,7)$ | $(P/F,i,7)$ | $P(i)=80(P/A)+1\,000(P/F)$ |
> |---|---|---|---|
> | 6 % | 5.582381 | 0.665057 | 1,111.65 |
> | **7 %** | 5.389289 | 0.622750 | 1,053.89 |
> | 8 % | 5.206370 | 0.583490 | 1,000.00 |
>
> The price 1,050 lies between 7 % and 8 %.
>
> **Interpolation** between 7 % and 8 %: $f=(1\,053.89-1\,050)/(1\,053.89-1\,000.00)=0.0722$
>
> $i=7\ \%+0.0722(1\ \%)=7.07\ \%$
>
> **Approximation formula:** $i\approx\dfrac{80+(1\,000-1\,050)/7}{(1\,000+1\,050)/2}=\dfrac{72.857}{1\,025}=7.11\ \%$
>
> **Root finding:** `ytm = brentq(lambda i: 80*(1-(1+i)**-7)/i + 1000*(1+i)**-7 - 1050, 1e-9, 5)` gives $i=0.0706997=7.070\ \%$. Newton's method from the approximation 7.62 % (the current yield) converges to the same value in three steps.
>
> > [!success] Answer
> > **7.07 %** (printed 7.07 %), below the 8 % coupon because a premium was paid.

![[15.5-12-ytm-root.png|480]]
*Fig. 12. $P(i)-1\,050$ against trial yield for Example 22. The trial values of 6 %, 7 % and 7.5 % bracket the root at 7.070 %.*

> [!warning] Current yield is not yield to maturity
> **Current yield** is $Fr/P_0=80/1\,050=7.62\ \%$. It ignores the premium that disappears at redemption. The yield to maturity (7.07 %) is lower. When the bond is bought at a discount the current yield is below the yield to maturity.

Two further stems from the same family, with the checking arithmetic. A bond pays P342 interest per year, has face value P8,000 redeemable in 10 years and is priced at P6,000: at 8 %, $342(6.710081)+8\,000(0.463193)=2\,294.85+3\,705.55=6\,000.40$, so the yield is **8 %**. A bond pays P500 interest per year, has a face value of P5,000 redeemable in 8 years and a discounted price of P3,878: at 15 %, $500(4.487321)+5\,000(0.326902)=2\,243.66+1\,634.51=3\,878.17$, so the yield is **15 %**.

> [!warning] "Rate of interest of this investment" for a bond sold at 80 %
> A P1,000,000 issue of 3.5 %, 15-year bonds sold at 80 % has price P800,000. The printed answer is **4.375 %**, which is $35\,000/800\,000$, the current yield. The true yield to maturity solves $800\,000=35\,000(P/A,i,15)+1\,000\,000(P/F,i,15)$ and is **5.49 %**. The stem does not say "to maturity", and no option offers 5.49 %, so the board's answer follows the **coupon-over-price** convention. Similarly a P1,000,000 issue of 3 %, 15-year bonds sold at 95 % is keyed 3 %, while the coupon over price is 3.16 % and the yield to maturity 3.43 %: the key is the nearest option to coupon over price.[^bond-rate-card] Use YTM where the stem says "yield", "to earn" or "return on investment" with a stated maturity and answer choices that agree.

### 5.6 Bond sinking fund

An issuer that owes $F$ at maturity can set aside a **sinking fund**: equal deposits at the end of each period, earning interest, that accumulate to exactly the sum needed on the redemption date. Compare the sinking-fund depreciation of [[Depreciation, Depletion and Taxes]]: the sinking fund factor is the same.

> [!info] Bond sinking fund
> Deposit per period $=F\,(A/F,i_s,n)$, where $i_s$ is the rate the fund earns and may differ from the bond rate. Balance after $k$ deposits $=\text{deposit}\,(F/A,i_s,k)$. The issuer's yearly outlay is the **coupon plus the deposit**.
>
> *(Capote & Mandawe p. 329; Blank & Tarquin, bonds)*

> [!example] Worked Example 23. Sinking fund to retire a bond issue
> A company issues P1,000,000 of 10 % bonds redeemable at par in 15 years and sets up a sinking fund earning 4 % to retire them. Find the yearly deposit, the yearly cost to the issuer, and the balance in the fund after 10 years.
>
> **Basis.** Deposits at the end of each year, the first at year 1.
>
> $(A/F,4\%,15)=0.049941$ and $(F/A,4\%,10)=12.006107$
>
> **Deposit** $=1\,000\,000(0.049941)=49\,941.10$
>
> **Yearly cost** $=1\,000\,000(0.10)+49\,941.10=149\,941.10$
>
> **Fund after 10 years** $=49\,941.10(12.006107)=599\,598.20$
>
> > [!success] Answer
> > **Deposit P49,941.10; yearly cost P149,941.10 (14.99 % of the issue); fund P599,598.20 after 10 years.**

![[15.5-13-bond-sinking-fund.png|520]]
*Fig. 13. Sinking fund of Example 23: the balance reaches the P1,000,000 due at year 15.*

> [!example] Worked Example 24. Fifty bonds of P1,500
> A company issued 50 bonds of P1,500 face value each, redeemable at par at the end of 15 years. To accumulate the funds required for redemption it set up a sinking fund of annual deposits, the fund earning 4 %. What was the principal in the fund at the end of the 10th year? *(board type: bond sinking fund balance)*
>
> **Basis.** $F=50(1\,500)=75\,000$.
>
> **Deposit** $=75\,000(0.049941)=3\,745.58$
>
> **Balance** $=75\,000(0.0499411)(12.006107)=44\,969.87$ (using the unrounded deposit; the rounded P3,745.58 gives P44,969.83)
>
> > [!success] Answer
> > **P44,969.87**, the printed key P44,970.

> [!note] What the board tests
> - A sinking fund to retire bonds of P150,000 in 10 years is keyed P13,084.58, which corresponds to a fund earning 3 %: $150\,000(A/F,3\%,10)=150\,000(0.087231)=13\,084.58$. The rate is given in the part of the stem that is cut off in some copies.
> - The word **amortization** names a repayment of principal and interest by equal payments; **sinking fund** names an accumulation by deposits. Do not mix the two factors.

---

## 6. Cost of capital, WACC and MARR

### 6.1 Cost of each source of capital

Money has a price whatever its source. The **cost of capital** is the return the suppliers of funds require, and a project that returns less than that destroys value *(Blank & Tarquin, cost of capital chapter; Sullivan et al., capital budgeting chapter)*.

> [!info] Cost of debt
> The **after-tax cost of debt** is the interest rate reduced by the tax saved on the interest: $k_d=i_d(1-T)$, where $i_d$ is the borrowing rate and $T$ the income-tax rate. For a bond issued at a price different from face, the pre-tax $i_d$ is the bond's yield to maturity (Section 5.5).
>
> *(Blank & Tarquin, cost of capital chapter)*

> [!info] Cost of preferred and of common equity
> **Preferred:** $k_p=D/P_{\text{net}}$, the dividend over the proceeds net of issue costs. **Common equity:** $k_e=r_f+\beta(r_m-r_f)$ (CAPM) or $k_e=D_1/P_0+g$ (constant growth). Neither is tax-deductible.
>
> *(Blank & Tarquin, cost of capital chapter)*

The equity cost is the highest because equity is last in line: it is paid only after creditors and preferred holders.

### 6.2 Weighted average cost of capital

> [!info] Weighted average cost of capital (WACC)
> $\text{WACC}=\sum_j w_jk_j=w_dk_d+w_pk_p+w_ek_e$, where the $w_j$ are the proportions of each source in the **target** (or market-value) capital structure and sum to 1.
>
> Units: percent per year.
>
> *(Blank & Tarquin, cost of capital chapter; Sullivan et al., capital budgeting chapter)*

> [!example] Worked Example 25. WACC of the teaching company
> The firm raises capital in the proportions 40 % debt, 10 % preferred and 50 % common equity. Debt costs 8 % before tax; the tax rate is 25 %. The preferred share has par P100, pays 8 % and nets P90 after issue costs. The risk-free rate is 7 %, the market premium 8.3 % and $\beta=1.1$. Find the WACC.
>
> **Basis.** Own board-style example on the relations above; target weights.
>
> **Debt:** $k_d=8(1-0.25)=6.00\ \%$
>
> **Preferred:** $k_p=8/90=8.89\ \%$
>
> **Common equity:** $k_e=7+1.1(8.3)=16.13\ \%$
>
> **WACC** $=0.40(6.00)+0.10(8.89)+0.50(16.13)=2.40+0.89+8.06=11.35\ \%$
>
> If weights are taken from market values (debt 5,000, preferred 1,000, equity 7,500, in P thousand), the weights are 37.0 %, 7.4 % and 55.6 % and WACC $=11.84\ \%$.
>
> > [!success] Answer
> > **WACC = 11.35 %** on target weights (11.84 % on the market-value weights).

![[15.5-14-wacc.png|520]]
*Fig. 14. Component costs and weighted contributions of Example 25.*

> [!tip] Quick fact
> - Debt is cheaper than equity for two reasons: lower risk to the lender and the **interest tax shield**. At $T=25\ \%$ an 8 % loan costs 6 %.
> - WACC rises if the firm adds debt past what lenders and shareholders consider safe, because both then demand more.
> - WACC is the lowest acceptable return for **an average-risk project**; it is not the MARR itself.

### 6.3 Setting the MARR

> [!info] Minimum attractive rate of return (MARR)
> The **MARR** is the lowest rate of return at which an organization will accept a project. It is the rate used to discount the cash flows in present-worth, annual-worth and incremental comparisons ([[Evaluating Engineering Alternatives]]). It is **frequently a policy decision made by an organization's management**, built from the cost of capital plus an allowance for risk and the return available on competing uses of the money.
>
> *(Blank & Tarquin, MARR discussion; Sullivan et al., capital budgeting chapter)*

The MARR rests on three considerations.

1. **Cost of capital.** The floor. A project must at least repay the suppliers of capital.
2. **Risk.** Projects riskier than the firm's average are given a premium, commonly a few percentage points, or are tested with the sensitivity and risk tools of [[Replacement, Breakeven and Risk]].
3. **Opportunity cost and capital rationing.** If the funds are limited, the MARR is the rate of the **best project that cannot be funded**, so that the funded projects all return more than the marginal rejected one.

> [!example] Worked Example 26. MARR and the investment opportunity schedule
> The company of Example 25 has a WACC of 11.35 % and adds a risk allowance of 3 percentage points, giving a MARR of 14.35 %. Six independent projects are available: A (P300 thousand, 28 %), B (500, 22 %), C (400, 18 %), D (600, 15 %), E (350, 12 %) and F (450, 9 %), where the percentages are rates of return. Which are accepted, and how much is invested?
>
> **Basis.** Own board-style example; projects accepted when rate of return $>$ MARR.
>
> **Accepted:** A, B, C and D (28, 22, 18, 15 % all above 14.35 %).
>
> **Rejected:** E (12 %), although it exceeds the WACC of 11.35 %, and F (9 %).
>
> **Investment** $=300+500+400+600=1\,800$
>
> > [!success] Answer
> > **A to D are accepted; P1,800 thousand is invested.** Project E earns more than the cost of money but less than the risk-adjusted hurdle, so it is rejected.

![[15.5-15-marr-schedule.png|480]]
*Fig. 15. Investment opportunity schedule of Example 26: projects ranked by rate of return against the cumulative investment, with the MARR and the WACC.*

> [!warning] MARR is not a law of nature
> The board's statement is that the MARR "is frequently a policy decision made by an organization's management". A numerical answer is possible only when the stem gives the cost of capital and the risk allowance, or says the MARR directly.

---

## 7. Self-checks

> [!question]- 1. A firm's balance sheet shows assets of P8 million and equity of P3 million. What are the liabilities and the debt-to-equity ratio?
> > [!success]- Answer
> > Liabilities $=8-3=5$ million (accounting equation). Debt-to-equity (total liabilities over equity) $=5/3=1.67$; the debt ratio is $5/8=0.625$.

> [!question]- 2. Why is the quick ratio never larger than the current ratio, and when are they equal?
> > [!success]- Answer
> > The quick ratio removes inventory and prepaid items from current assets and keeps the denominator, so it is smaller. They are equal only when the firm holds no inventory and no prepaid items.

> [!question]- 3. A firm shows a profit of P1 million but its cash fell. Name two causes.
> > [!success]- Answer
> > Receivables rose (sales not yet collected), inventory rose, capital equipment was purchased, debt was repaid, or dividends were paid. Depreciation, a non-cash expense, is added back, so the gap is in these items.

> [!question]- 4. Why does adding debt raise ROE, and what does it raise at the same time?
> > [!success]- Answer
> > The assets earn the same operating profit while the lenders share only the fixed interest, so the profit per peso of equity rises when the return on assets exceeds the after-tax interest rate. It also raises the interest burden and lowers times interest earned, so the firm is more exposed to a fall in sales (Example 6).

> [!question]- 5. A P1,000 bond has a 10 % coupon and 8 years to maturity. A buyer requires 9 %. Is the price above or below P1,000, and what is it?
> > [!success]- Answer
> > Above: the coupon exceeds the required yield. $P=100(5.534819)+1\,000(0.501866)=553.48+501.87=1\,055.35$.

> [!question]- 6. Why does a premium bond's price fall over time even if market yields do not change?
> > [!success]- Answer
> > The bond must be worth its redemption value on the maturity date; the extra coupons that made it a premium are paid out one by one, so the price falls toward face (Fig. 11).

> [!question]- 7. A bond sells at P1,080 and pays a 10 % coupon on P1,000. Is the yield to maturity above or below 10 %?
> > [!success]- Answer
> > Below 10 %: a premium was paid, so the buyer earns less than the coupon rate. The current yield $100/1\,080=9.26\ \%$ is above the yield to maturity.

> [!question]- 8. Why is the WACC computed with the after-tax cost of debt but the pre-tax cost of equity?
> > [!success]- Answer
> > Interest is tax-deductible, so the firm's net cost of borrowing is $i(1-T)$. Dividends are paid from after-tax profit and give no deduction, so the shareholders' required return is already the cost to the firm.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The patterns below are the recurring problem types in the Philippine board and review material on bonds, loans and valuation. Check every answer against its sanity line.

### Pattern 1. Bond price at a required yield

- **Spot it:** "how much should a man pay for a P10,000 bond", "bond value", "selling price to yield", "bond rate", "redeemable at".
- **3-Minute Steps:**
  1. Fix the period: annual coupon, or semiannual (halve $r$ and $i$, double $n$).
  2. $Fr=F\times r$ (per period, on the **face**).
  3. $R=$ redemption: face unless "redeemed at 110 %" or a peso amount is stated.
  4. $P=Fr(P/A,i,n)+R(P/F,i,n)$.
  5. Round and pick the nearest option.
- **Traps and conventions:** the nominal yield is divided by the number of coupons a year; a "dividend of P110" is the coupon in pesos; a 12 % bond with the yield "compounded quarterly" has the coupon per quarter only if the coupons are quarterly; the "approximate" stems accept the nearest option (P925.31 keyed P930).
- **Sanity check:** coupon rate above yield gives a price above redemption value; below gives a discount; equal gives par.

### Pattern 2. Redemption price or coupon from the price

- **Spot it:** "how much should the redemption price be", "sold now for P1,080".
- **3-Minute Steps:**
  1. Compute $Fr(P/A,i,n)$.
  2. Subtract from the price: $P-Fr(P/A)$.
  3. Multiply by $(F/P,i,n)$ to get $R$.
- **Traps and conventions:** the yield, not the coupon rate, is $i$.
- **Sanity check:** price above par with yield above coupon needs $R$ above face.

### Pattern 3. Yield to maturity

- **Spot it:** "determine the yield at this price", "true interest could be earned", "what rate of return".
- **3-Minute Steps:**
  1. Approximate $i_0=\dfrac{Fr+(R-P)/n}{(R+P)/2}$.
  2. Compute $P$ at two trial rates on either side of $i_0$ and interpolate.
  3. Check by recomputing the price at the answer.
  4. With Python: `brentq(lambda i: bond(F,r,i,n,R)-P0, 1e-9, 5)`.
- **Traps and conventions:** if the stem asks the "rate of interest of this investment" for a bond sold at a percentage of par with answer choices near coupon over price, the board's key is the **current yield** $Fr/P_0$ (4.375 % for 3.5 % bonds at 80 %), not the yield to maturity (5.49 %);[^bond-rate-card] semiannual yields are doubled to quote nominal.
- **Sanity check:** discount bond: yield above coupon rate; premium bond: below.

### Pattern 4. Sinking fund of a bond issue

- **Spot it:** "sinking fund", "redeem the bonds at maturity", "principal in the fund at the end of the 10th year".
- **3-Minute Steps:**
  1. Face of the issue $=$ number of bonds $\times$ par.
  2. Deposit $=F(A/F,i_s,n)$.
  3. Balance after $k$ years $=\text{deposit}(F/A,i_s,k)$.
  4. Yearly outlay $=Fr+\text{deposit}$.
- **Traps and conventions:** the fund rate $i_s$ is not the bond rate; deposits at year end, first at year 1.
- **Sanity check:** the balance after $n$ deposits equals the face.

### Pattern 5. Loan payment, balance, interest

- **Spot it:** "amortize", "uniform sum at the end of each year", "debt payable", "commence 5 years after".
- **3-Minute Steps:**
  1. Convert the nominal rate to the rate per payment period.
  2. $A=P(A/P,i,n)$; if the first payment is $d$ years after the loan, first compound the loan $d-1$ years: $P(1+i)^{d-1}$.
  3. Balance after $k$ payments $=A(P/A,i,n-k)$; interest in payment $k+1$ $=iB_k$.
- **Traps and conventions:** payments begin at year end by default; "begin after 5 years" means the first payment at year 5.
- **Sanity check:** $nA>P$ (total interest positive); the last balance is zero.

### Pattern 6. Statements and ratios

- **Spot it:** "current ratio", "acid-test", "debt-to-equity", "times interest earned", "turnover".
- **3-Minute Steps:**
  1. Write the definition from Section 2.1.
  2. Take balance-sheet items at year end unless "average" is stated.
  3. Accounting identity: $A=L+E$ closes any missing item.
- **Traps and conventions:** quick ratio excludes inventory; TIE uses EBIT, not net income; D/E definitions differ (Section 2.4).
- **Sanity check:** quick $\le$ current; $\text{ROE}=\text{ROA}\times\text{assets}/\text{equity}$.

### Pattern 7. Required return and WACC

- **Spot it:** "volatility 1.5 times the market average", "risk premium", "cost of capital", "weighted".
- **3-Minute Steps:**
  1. CAPM: $k=r_f+\beta\times\text{premium}$.
  2. After-tax debt: $i_d(1-T)$.
  3. Weight and sum.
- **Traps and conventions:** "risk premium" is $r_m-r_f$; a MARR stem without a cost of capital is a policy question and has no calculated answer.
- **Sanity check:** WACC lies between the cheapest and dearest component.

---
## Appendix A. Formula sheet

**Notation.** $P$ present sum or bond price, $F$ face value (bond) or future sum, $A$ end-of-period payment, $i$ rate per period (yield), $r$ bond (coupon) rate per period, $R$ redemption value, $n$ periods, $T$ tax rate, $k$ required return, $g$ growth rate. Factors $(X/Y,i,n)$: find $X$, given $Y$ ([[Time Value of Money, Interest and Cash Flow Equivalence]]).

**A.1 Statements**

| Relation | Formula |
|---|---|
| Accounting equation | $\text{assets}=\text{liabilities}+\text{equity}$ |
| Working capital | $\text{CA}-\text{CL}$ |
| Retained earnings | $RE_{\text{end}}=RE_{\text{start}}+NI-\text{dividends}$ |
| Gross profit, EBIT | $\text{sales}-\text{COGS}$; $\text{GP}-\text{operating expenses}$ |
| Net income | $(\text{EBIT}-\text{interest})(1-T)$ |
| Operating cash flow (indirect) | $NI+\text{depreciation}-\Delta\text{CA}_{\text{non-cash}}+\Delta\text{CL}_{\text{operating}}$ |
| Change in cash | $\text{CFO}+\text{CFI}+\text{CFF}$ |

**A.2 Ratios**

| Ratio | Formula |
|---|---|
| Current | $\text{CA}/\text{CL}$ |
| Quick | $(\text{cash}+\text{receivables})/\text{CL}$ |
| Debt-to-equity | $\text{total liabilities}/\text{equity}$ |
| Debt ratio | $\text{total liabilities}/\text{total assets}$; $D/E=\text{DR}/(1-\text{DR})$ |
| Times interest earned | $\text{EBIT}/\text{interest}$ |
| Gross margin, net margin | $\text{GP}/\text{sales}$; $NI/\text{sales}$ |
| ROA, ROE | $NI/\text{assets}$; $NI/\text{equity}$; $\text{ROE}=\text{ROA}\times\text{assets}/\text{equity}$ |
| Inventory turnover, days | $\text{COGS}/\text{inventory}$; $365/\text{turnover}$ |
| Receivables turnover, days | $\text{credit sales}/\text{receivables}$; $365/\text{turnover}$ |

**A.3 Equity**

| Relation | Formula |
|---|---|
| Preferred value, cost | $P_0=D/k_p$; $k_p=D/P_{\text{net}}$ |
| Constant-growth stock | $P_0=D_1/(k-g)$; $k=D_1/P_0+g$ |
| CAPM | $k=r_f+\beta(r_m-r_f)$ |

**A.4 Loans**

| Relation | Formula |
|---|---|
| Level payment | $A=P(A/P,i,n)$ |
| Interest in period $t$; principal | $I_t=iB_{t-1}$; $A-I_t$ |
| Balance after $k$ payments | $B_k=A(P/A,i,n-k)=P(1+i)^k-A(F/A,i,k)$ |
| Deferred start (first payment at year $d$) | $A=P(1+i)^{d-1}(A/P,i,n)$ |
| Equal-principal payment $t$ | $P/n+i\,B_{t-1}$ |
| Effective rate per payment period | $(1+r_{\text{nom}}/m)^{m/\text{pmts per yr}}-1$ |

**A.5 Bonds**

| Relation | Formula |
|---|---|
| Coupon | $Fr$ (on face) |
| Bond value | $P=Fr(P/A,i,n)+R(P/F,i,n)$ *(Capote & Mandawe p. 329)* |
| Semiannual | $r\to r/2$, $i\to i_{\text{nom}}/2$, $n\to2n$ |
| Redemption from price | $R=[P-Fr(P/A,i,n)](F/P,i,n)$ |
| Consol | $P=Fr/i$ |
| Current yield | $Fr/P$ |
| Approximate YTM | $\left[Fr+(R-P)/n\right]/\left[(R+P)/2\right]$ |
| YTM (exact) | root of $Fr(P/A,i,n)+R(P/F,i,n)-P=0$ |
| Sinking-fund deposit; balance | $F(A/F,i_s,n)$; deposit$\times(F/A,i_s,k)$ |
| Issuer's yearly outlay | $Fr+F(A/F,i_s,n)$ |

**A.6 Cost of capital**

| Relation | Formula |
|---|---|
| After-tax cost of debt | $k_d=i_d(1-T)$ |
| WACC | $\sum w_jk_j$ |
| MARR | WACC plus risk allowance, or the best rejected project (policy) |

---

## Appendix B. Board traps

1. **Coupon on the face.** $Fr$ uses face value, never the price or the redemption value.
2. **Period consistency.** Semiannual coupons need $r/2$, $i/2$ and $2n$; mixing an annual yield with half-year coupons is the commonest error.
3. **Redemption premium.** "Redeemed at 110 %" means $R=1.10F$, while the coupon stays on $F$.
4. **"Approximate" keys.** The P930 key for P925.31 is the nearest option, not a different method.
5. **Current yield against yield to maturity.** Bonds "sold at 80 %" with an "interest rate of this investment" are keyed on coupon over price in the cards checked.[^bond-rate-card]
6. **Premium and discount direction.** Price above redemption value is a premium; price below is a discount.
7. **Sinking fund against amortization.** Deposit uses $(A/F)$ at the fund rate; amortization uses $(A/P)$ at the loan rate.
8. **Deferred amortization.** "Beginning 5 years after" puts the first payment at year 5, so compound 4 years, not 5.
9. **Nominal rate and annual payments.** Convert to the effective annual rate first (Example 12).
10. **Quick ratio.** Excludes inventory and prepaid items; it is not current assets less current liabilities.
11. **TIE uses EBIT**, not net income and not EBT.
12. **Debt-to-equity** may be total liabilities or interest-bearing debt over equity.[^de-def]
13. **Risk premium** in CAPM is the market's excess over the risk-free rate, not the stock's own premium.
14. **Debt cost is after tax in WACC; equity cost is not adjusted.**
15. **MARR** is a management policy, not a computed constant.

---

## Appendix C. Source index

**Table 1. Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 (PDF pages of the staged copy; printed book page in brackets).**

| PDF page | Content | Used in |
|---|---|---|
| 175 [328] | Section XI Bonds: the value of a bond as the present worth of all future amounts received | Sections 5.1 and 5.2 |
| 176 [329] | Bond cash-flow diagram ($Fr$ and $R$), bond value formula with symbols $P$, $F$, $R$, $r$, $i$, $n$; list of basic methods for economic studies | Sections 5.2, 5.6, Appendix A.5 |
| 5 | contents list with the Bonds entry | Section 5 |
| 169 to 174 | Interest and annuities | Not reproduced here ([[Time Value of Money, Interest and Cash Flow Equivalence]]) |

**Table 2. Standard engineering-economy texts (chapter-level references; page numbers were not checked in the cloud, and chapter numbers may differ by edition).**

| Text | Chapters used | Used in |
|---|---|---|
| Blank & Tarquin, *Engineering Economy* | financial statements and ratios, cost of capital and MARR, bond and loan chapters | Sections 1 to 6 |
| Sullivan, Wicks & Koelling, *Engineering Economy* | accounting, capital financing and capital budgeting chapters | Sections 1, 2, 3, 6 |
| Sta. Maria, *Engineering Economy* | bonds and Philippine usage | Section 5 |

[^de-def]: The term "debt-to-equity" is used for total liabilities over equity in some texts and for interest-bearing debt over equity in others. The company of Example 4 gives 1.50 on the first and 1.14 on the second. No source consulted in the cloud settles the board's usage; the stem's wording ("total debt", "liabilities") decides. *(Blank & Tarquin; Sullivan et al., accounting chapters)*

[^cert-stem]: The stem of the second certificate problem reads "12 years" for the dividend annuity and "10 years" for the final payment; the printed key P1,129.69 is the literal reading, which was reproduced in Python. The twin with 10 dividends and the same final payment (Example 9) gives P951.39.

[^bond-rate-card]: In two review problems (P1,000,000 issues of 3.5 % and 3 % bonds, 15 years, sold at 80 % and 95 %) the printed keys are 4.375 % and 3 %. The first equals coupon over price ($35\,000/800\,000$); the true yields to maturity computed by root finding are 5.49 % and 3.43 %. The second key, 3 %, equals the coupon rate rather than coupon over price (3.16 %) or the yield to maturity (3.43 %), and appears to be the nearest of the offered options. The cards are not changed here. *(Sta. Maria, bonds; Blank & Tarquin, bond chapter)*
