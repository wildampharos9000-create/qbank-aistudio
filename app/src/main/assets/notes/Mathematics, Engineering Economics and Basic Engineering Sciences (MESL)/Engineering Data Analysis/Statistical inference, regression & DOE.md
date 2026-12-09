---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Engineering Data Analysis
semester: 2nd Year - 2nd Semester
topic: "Statistical inference, regression & DOE"
subtopic:
  - Confidence intervals & hypothesis testing
  - Linear regression, ANOVA & quality control (SPC)
concepts:
  - sampling distributions and Central Limit Theorem
  - Student t, chi-square and F distributions
  - point estimation, unbiasedness and standard error
  - confidence intervals for mean, proportion and variance
  - sample size determination for margin of error
  - null and alternative hypotheses, Type I and Type II errors, p-value
  - one-sample and two-sample parametric tests (z, t, paired t, F, chi-square)
  - chi-square goodness-of-fit and contingency table tests
  - nonparametric tests (sign test, Wilcoxon signed-rank, Mann-Whitney U, Kruskal-Wallis)
  - simple linear regression, ordinary least squares and coefficient of determination
  - residual diagnostics, confidence and prediction intervals
  - multiple linear regression, adjusted R-squared and multicollinearity
  - one-way and two-way ANOVA and F-ratio decomposition
  - design of experiments (randomization, replication, blocking, 2^k factorials)
  - statistical process control (X-bar, R, s, p, c charts) and process capability (Cp, Cpk)
sources:
  - "Walpole, Myers, Myers & Ye, Probability & Statistics for Engineers & Scientists, 9th ed., Ch. 8-15"
  - "Montgomery & Runger, Applied Statistics and Probability for Engineers, 7th ed., Ch. 7-16"
  - "Montgomery, Design and Analysis of Experiments, 9th ed., Ch. 1, 3, 6"
  - "CHED Memorandum Order No. 97, Series of 2017 (BSME Engineering Data Analysis syllabus)"
status: unread
board-subject: MESL
tags:
  - engineering-data-analysis
  - statistical-inference
  - regression
  - anova
  - design-of-experiments
  - quality-control
  - reading-pack
needs:
  - "[[Probability & statistics]]"
  - "[[Foundations of Integration]]"
---
# Statistical inference, regression & DOE

> [!abstract] Overview
> - **Section 1** bridges probability models to data by introducing sampling distributions, the Central Limit Theorem, the $t$, $\chi^2$, and $F$ distributions, and point-estimation criteria (Worked Example 1).
> - **Section 2** builds confidence intervals for population means, proportions, and variances (one-sample and two-sample) and derives sample size formulas for target margins of error (Worked Examples 2 and 3).
> - **Section 3** develops hypothesis testing from first principles: null and alternative hypotheses, Type I and Type II errors, power, $p$-values, and parametric $z$, $t$, paired-$t$, $\chi^2$, and $F$ tests (Worked Examples 4 and 5).
> - **Section 4** covers categorical inference via Pearson $\chi^2$ goodness-of-fit and contingency tables alongside distribution-free nonparametric tests (Worked Examples 6 and 7).
> - **Section 5** extends linear correlation to simple linear regression via ordinary least squares, slope inference, confidence vs. prediction intervals, and residual checks (Worked Example 8).
> - **Section 6** generalizes to multiple linear regression, adjusted $R^2$, global $F$ vs. partial $t$ tests, interaction and indicator terms, and multicollinearity diagnosis via VIF (Worked Example 9).
> - **Section 7** introduces one-way and two-way ANOVA, blocking, the core principles of Design of Experiments (DOE), and $2^k$ factorial analysis (Worked Examples 10 and 11).
> - **Section 8** applies inference to the factory floor through Statistical Process Control (Shewhart $\bar{X}$, $R$, $s$, $p$, and $c$ charts) and process capability indices $C_p$ and $C_{pk}$ (Worked Example 12).

**Sources.** Walpole, Myers, Myers & Ye, *Probability & Statistics for Engineers & Scientists*, 9th ed., Ch. 8 to 15 (`Walpole 9e`); Montgomery & Runger, *Applied Statistics and Probability for Engineers*, 7th ed., Ch. 7 to 16 (`Montgomery & Runger 7e`); Montgomery, *Design and Analysis of Experiments*, 9th ed., Ch. 1, 3, and 6 (`Montgomery DOE 9e`); CHED Memorandum Order No. 97, Series of 2017 (`CHED CMO 97`).

**How to read this pack.** Sections 1 to 4 cover statistical inference (estimation and hypothesis testing); read them in order because Section 3 reuses the pivot statistics from Section 1 and the interval duality from Section 2. Sections 5 to 7 build linear models (regression, ANOVA, and factorial DOE) on the same sum-of-squares decomposition. Section 8 applies sampling distributions directly to manufacturing quality control. Work through the Board-Exam Solving Guide and Self-checks after finishing Section 8.

**Assumed background.** Probability rules, discrete and continuous distributions (especially the normal curve and $Z$-score), sample variance $s^2$ with Bessel's correction ($n - 1$), and Pearson correlation $r$ from [[Probability & statistics]]; definite integrals as area under a probability density curve from [[Foundations of Integration]].

---

## 1. Sampling distributions and point estimation

In [[Probability & statistics]], you started with a known population ($\mu$, $\sigma$, or $p$) and computed the probability of observing a particular sample. Engineering work almost always runs in the opposite direction: you pull a finite sample of steel tensile bars, machined shafts, or fuel-economy runs, compute sample numbers ($\bar{x}$, $s^2$, $\hat{p}$), and infer the unknown population parameters. **Statistical inference** is the set of methods that quantifies how much uncertainty separates a sample statistic from the true population parameter.

### 1.1 Sampling distribution of the sample mean and the Central Limit Theorem

If two quality engineers independently draw $n = 25$ shafts from the same CNC lathe, they will not get the exact same sample mean $\bar{x}$. Because the sample is random, **$\bar{X}$ is itself a random variable** with its own probability distribution, called its **sampling distribution**.

> [!info] Sampling distribution and standard error
> A **sampling distribution** is the probability distribution of a sample statistic (such as $\bar{X}$, $S^2$, or $\hat{P}$) across all possible random samples of fixed size $n$ drawn from a population.
>
> The standard deviation of a statistic's sampling distribution is called its **standard error** (SE). It measures how tightly repeated sample estimates cluster around the true parameter.
>
> For the sample mean of an infinite (or large) population with mean $\mu$ and standard deviation $\sigma$:
> $$\mu_{\bar{X}} = \mu, \qquad \sigma_{\bar{X}} = \frac{\sigma}{\sqrt{n}}$$
>
> *(Walpole 9e, Ch. 8.3, pp. 231-236; Montgomery & Runger 7e, Ch. 7.2, pp. 200-204)*

Notice what the $1/\sqrt{n}$ factor does physically: cutting the standard error of a measurement in half requires **four times** as many test specimens, not twice as many. When sampling without replacement from a finite lot of size $N$ where $n/N > 0.05$, multiply $\sigma_{\bar{X}}$ by the **finite population correction (FPC)** factor $\sqrt{(N - n)/(N - 1)}$.

> [!tip] Quick fact
> **Central Limit Theorem (CLT).** Regardless of the population's shape (even skewed exponential or uniform data), the sampling distribution of $\bar{X}$ approaches a normal distribution $N(\mu, \sigma^2/n)$ as $n$ grows. The standard engineering threshold is $n \ge 30$ (or any $n$ if the underlying population is already normal). *(Walpole 9e, Theorem 8.2, p. 234)*

When the CLT holds (or when $X$ is normal), the standardized sample mean follows the standard normal distribution introduced in [[Probability & statistics]]:

$$Z = \frac{\bar{X} - \mu}{\sigma / \sqrt{n}} \sim N(0, 1)$$

Because $Z$ is continuous, any probability $P(a \le \bar{X} \le b)$ is the definite integral $\int_{z_a}^{z_b} \phi(z)\,dz$ of the standard normal density (see [[Foundations of Integration]] for definite integrals as signed area).

### 1.2 The $t$, $\chi^2$, and $F$ sampling distributions

In real tests, the population standard deviation $\sigma$ is rarely known. Replacing $\sigma$ with the sample standard deviation $S$ introduces a second source of random fluctuation: sometimes $S$ happens to underestimate $\sigma$, which inflates the ratio $(\bar{X} - \mu)/(S/\sqrt{n})$ and pushes more probability into the tails.

> [!info] Student's $t$-distribution
> If $X_1, \dots, X_n$ are drawn independently from a normal population $N(\mu, \sigma^2)$, then the statistic
> $$T = \frac{\bar{X} - \mu}{S / \sqrt{n}}$$
> follows **Student's $t$-distribution** with $\nu = n - 1$ **degrees of freedom** (df). The curve is symmetric around $0$, bell-shaped, and has heavier tails than $Z$; as $\nu \to \infty$, $t_\nu \to Z$.
>
> *(Walpole 9e, Ch. 8.5, pp. 247-252; Montgomery & Runger 7e, Ch. 7.2, pp. 204-208)*

![[eda-inf-01-sampling-and-t-distributions.webp|480]]
*(a) Central Limit Theorem convergence from a skewed exponential population to a normal sampling distribution of $\bar{X}$ as $n$ rises; (b) heavier tails of Student's $t$-distribution compared with standard normal $Z$.*

Two other sampling distributions govern variance and ratio tests when sampling from normal populations:

1. **Chi-square ($\chi^2$) distribution.** The scaled sample variance follows a right-skewed, strictly nonnegative distribution with $\nu = n - 1$ degrees of freedom:
   $$\chi^2 = \frac{(n - 1)S^2}{\sigma^2} \sim \chi^2_{n-1}$$
   Its mean is $\nu$ and its variance is $2\nu$. Because $\chi^2$ is asymmetric, upper and lower tail critical values are not negatives of each other.
2. **Fisher's $F$-distribution.** The ratio of two independent chi-square variables divided by their respective degrees of freedom gives the sampling distribution for comparing two sample variances from normal populations:
   $$F = \frac{S_1^2 / \sigma_1^2}{S_2^2 / \sigma_2^2} \sim F_{\nu_1, \nu_2}, \qquad \nu_1 = n_1 - 1,\; \nu_2 = n_2 - 1$$
   Like $\chi^2$, $F$ is nonnegative and right-skewed. Its lower-tail critical value satisfies the reciprocal identity $f_{1-\alpha,\, \nu_1, \nu_2} = 1 / f_{\alpha,\, \nu_2, \nu_1}$ (note the swapped degrees of freedom).

### 1.3 Point estimation: unbiasedness, efficiency, and MLE

A **point estimator** $\hat{\theta}$ is a rule that maps sample data to a single best guess of an unknown parameter $\theta$. Good estimators satisfy three properties *(Montgomery & Runger 7e, Ch. 7.3)*:

- **Unbiasedness:** $E[\hat{\theta}] = \theta$. On average across repeated samples, the estimator hits the target without systematic drift. Both $\bar{X}$ (for $\mu$) and $S^2 = \frac{1}{n-1}\sum (X_i - \bar{X})^2$ (for $\sigma^2$) are unbiased. Dividing by $n$ instead of $n - 1$ underestimates $\sigma^2$ by the factor $(n - 1)/n$ because the data are measured from their own sample mean $\bar{X}$ rather than the true $\mu$.
- **Efficiency (Minimum Variance):** Between two unbiased estimators, the one with smaller variance $\text{Var}(\hat{\theta})$ is more efficient. The **minimum-variance unbiased estimator (MVUE)** achieves the lowest possible variance among all unbiased estimators.
- **Consistency:** As $n \to \infty$, $\hat{\theta}$ converges in probability to $\theta$ (its bias and variance both shrink to zero).

Two systematic ways to construct point estimators are the **Method of Moments** (equate sample moments $\bar{x}, \frac{1}{n}\sum x_i^2$ to theoretical population moments $E[X], E[X^2]$ and solve for the parameters) and **Maximum Likelihood Estimation (MLE)** (choose the parameter value $\hat{\theta}$ that maximizes the joint probability or likelihood $L(\theta) = \prod_{i=1}^n f(x_i; \theta)$ of the observed sample, usually by maximizing $\ln L(\theta)$ with calculus).

> [!example] Worked Example 1. CLT probability for structural steel yield strength
> A mill produces ASTM A36 steel bars whose yield strength has population mean $\mu = 280\ \text{MPa}$ and standard deviation $\sigma = 18\ \text{MPa}$ (distribution shape unknown). An inspector tests a random sample of $n = 36$ bars. Find: (a) the probability that the sample mean $\bar{X}$ falls below $275\ \text{MPa}$, and (b) the probability that $\bar{X}$ lies between $276\ \text{MPa}$ and $284\ \text{MPa}$. *(Standard textbook CLT problem; Walpole 9e, Ch. 8.4 style)*
>
> **Basis.** Since $n = 36 \ge 30$, the Central Limit Theorem applies: $\bar{X} \approx N(\mu, \sigma^2/n)$.
>
> **Step 1. Compute the standard error of $\bar{X}$.**
> $$\sigma_{\bar{X}} = \frac{\sigma}{\sqrt{n}}$$
> $$\sigma_{\bar{X}} = \frac{18\ \text{MPa}}{\sqrt{36}} = \frac{18}{6} = 3.00\ \text{MPa}$$
>
> **Step 2. Standardize $\bar{x} = 275\ \text{MPa}$ and evaluate the left tail.**
> $$z = \frac{\bar{x} - \mu}{\sigma_{\bar{X}}}$$
> $$z = \frac{275\ \text{MPa} - 280\ \text{MPa}}{3.00\ \text{MPa}} = -1.6667$$
> $$P(\bar{X} < 275\ \text{MPa}) = P(Z < -1.6667) = 0.0478 \quad (4.78\%)$$
>
> **Step 3. Standardize the interval endpoints $276\ \text{MPa}$ and $284\ \text{MPa}$.**
> $$z_1 = \frac{276 - 280}{3.00} = -1.3333, \qquad z_2 = \frac{284 - 280}{3.00} = +1.3333$$
> $$P(276 \le \bar{X} \le 284) = \Phi(1.3333) - \Phi(-1.3333) = 0.9088 - 0.0912 = 0.8176 \quad (81.76\%)$$
>
> > [!success] Answer
> > (a) $P(\bar{X} < 275\ \text{MPa}) = \mathbf{0.0478}$ ($4.78\%$).
> > (b) $P(276 \le \bar{X} \le 284\ \text{MPa}) = \mathbf{0.8176}$ ($81.76\%$).

---

## 2. Confidence intervals and sample size determination

A point estimate such as $\bar{x} = 25.01\ \text{mm}$ tells you the center of your guess, not its precision. A **confidence interval (CI)** attaches a calibrated margin of error to the point estimate using the sampling distribution from Section 1.

### 2.1 Frequentist meaning of a confidence interval

> [!info] $100(1 - \alpha)\%$ Confidence interval
> A **$100(1 - \alpha)\%$ confidence interval** $[L, U]$ for an unknown parameter $\theta$ is computed from a random sample using a procedure that satisfies
> $$P(L \le \theta \le U) = 1 - \alpha$$
> before the sample is drawn. Once numbers are plugged in, the interval is fixed and either captures the fixed true $\theta$ or misses it. The confidence level $1 - \alpha$ is the long-run capture rate of the **procedure**, not the probability that $\theta$ moves around inside a single computed interval.
>
> *(Walpole 9e, Ch. 9.2, pp. 270-275; Montgomery & Runger 7e, Ch. 8.1, pp. 236-240)*

> [!tip] Quick fact
> **Width trade-offs.** Every symmetric CI has the form $\text{Point Estimate} \pm (\text{Critical Value}) \times (\text{SE})$. Raising the confidence level (e.g., 95% to 99%) **widens** the interval; increasing sample size $n$ **narrows** it proportional to $1/\sqrt{n}$. *(Montgomery & Runger 7e, Ch. 8.1)*

![[eda-inf-02-confidence-interval-coverage.webp|480]]
*(a) Twenty repeated 95% $t$-confidence intervals for shaft diameter: the random intervals shift from sample to sample while the true mean $\mu = 25.00\ \text{mm}$ stays fixed; (b) asymmetric $\chi^2$ critical values for a 95% variance interval with $\nu = 9$.*

### 2.2 One-sample and two-sample confidence intervals

The table below collects the standard engineering CIs *(Walpole 9e, Ch. 9.2 to 9.12; Montgomery & Runger 7e, Ch. 8 and 10)*:

| Parameter | Condition | Two-Sided $100(1-\alpha)\%$ Confidence Interval |
|---|---|---|
| Mean $\mu$ | $\sigma$ known (normal or $n \ge 30$) | $\bar{x} \pm z_{\alpha/2}\dfrac{\sigma}{\sqrt{n}}$ |
| Mean $\mu$ | $\sigma$ unknown (normal or large $n$) | $\bar{x} \pm t_{\alpha/2,\, n-1}\dfrac{s}{\sqrt{n}}$ |
| Proportion $p$ | Large $n$ ($n\hat{p} \ge 5,\; n(1-\hat{p}) \ge 5$) | $\hat{p} \pm z_{\alpha/2}\sqrt{\dfrac{\hat{p}(1-\hat{p})}{n}}$ |
| Variance $\sigma^2$ | Normal population | $\left[\dfrac{(n-1)s^2}{\chi^2_{\alpha/2,\, n-1}},\;\; \dfrac{(n-1)s^2}{\chi^2_{1-\alpha/2,\, n-1}}\right]$ |
| Diff. of means $\mu_1 - \mu_2$ | $\sigma_1 = \sigma_2$ unknown (pooled $t$) | $(\bar{x}_1 - \bar{x}_2) \pm t_{\alpha/2,\, n_1+n_2-2}\, s_p\sqrt{\dfrac{1}{n_1} + \dfrac{1}{n_2}}$ |
| Diff. of means $\mu_1 - \mu_2$ | $\sigma_1 \ne \sigma_2$ unknown (Welch $t$) | $(\bar{x}_1 - \bar{x}_2) \pm t_{\alpha/2,\, \nu}\sqrt{\dfrac{s_1^2}{n_1} + \dfrac{s_2^2}{n_2}}$ |
| Paired mean diff. $\mu_D$ | Paired differences $d_i = x_{1i} - x_{2i}$ | $\bar{d} \pm t_{\alpha/2,\, n-1}\dfrac{s_d}{\sqrt{n}}$ |
| Ratio of variances $\sigma_1^2/\sigma_2^2$ | Normal populations | $\left[\dfrac{s_1^2}{s_2^2}\dfrac{1}{f_{\alpha/2,\, \nu_1, \nu_2}},\;\; \dfrac{s_1^2}{s_2^2} f_{\alpha/2,\, \nu_2, \nu_1}\right]$ |

For the pooled $t$-interval, the **pooled variance** weights each sample variance by its degrees of freedom:

$$s_p^2 = \frac{(n_1 - 1)s_1^2 + (n_2 - 1)s_2^2}{n_1 + n_2 - 2}$$

For Welch's unequal-variance interval, the Satterthwaite degrees of freedom $\nu$ (rounded down to an integer) are:

$$\nu = \frac{\left(s_1^2/n_1 + s_2^2/n_2\right)^2}{\dfrac{(s_1^2/n_1)^2}{n_1 - 1} + \dfrac{(s_2^2/n_2)^2}{n_2 - 1}}$$

> [!warning] Asymmetric variance interval
> In the $\chi^2$ CI for $\sigma^2$, the **larger** critical value $\chi^2_{\alpha/2,\, n-1}$ goes in the denominator of the **lower** bound, and the **smaller** critical value $\chi^2_{1-\alpha/2,\, n-1}$ goes in the denominator of the **upper** bound. Swapping them produces an inverted interval ($L > U$). For a CI on $\sigma$, take the square root of both bounds.

### 2.3 Sample size determination

Before running a destructive test, engineers fix the maximum allowable **margin of error** $E$ at confidence level $1 - \alpha$ and solve for the minimum sample size $n$:

- **Estimating a mean $\mu$ (known or pilot $\sigma$):**
  $$n = \left\lceil \left(\frac{z_{\alpha/2}\,\sigma}{E}\right)^2 \right\rceil$$
- **Estimating a proportion $p$:**
  $$n = \left\lceil \frac{z_{\alpha/2}^2\,\hat{p}(1 - \hat{p})}{E^2} \right\rceil$$
  When no prior estimate $\hat{p}$ exists, substitute the worst-case value $\hat{p} = 0.5$ because $\hat{p}(1-\hat{p})$ reaches its maximum of $0.25$ at $p = 0.5$.

**Always round $n$ UP to the next integer** (ceiling function $\lceil \cdot \rceil$). Rounding down produces a margin of error strictly larger than the specified bound $E$.

> [!example] Worked Example 2. Confidence intervals for shaft diameter mean and variance
> Ten precision-ground steel shafts have measured diameters (in mm):
> `25.02, 24.98, 25.05, 24.97, 25.01, 25.04, 24.99, 25.03, 24.96, 25.05`.
> Assuming diameters are normally distributed, construct (a) a 95% confidence interval for the mean diameter $\mu$, and (b) a 95% confidence interval for the population variance $\sigma^2$ and standard deviation $\sigma$. *(Walpole 9e, Ch. 9.4 and 9.11 style)*
>
> **Basis.** Normal population, $\sigma$ unknown, $n = 10$, $\nu = n - 1 = 9$, $\alpha = 0.05$, $\alpha/2 = 0.025$.
>
> **Step 1. Compute sample mean $\bar{x}$ and sample variance $s^2$.**
> $$\bar{x} = \frac{\sum x_i}{n} = \frac{250.10\ \text{mm}}{10} = 25.0100\ \text{mm}$$
> $$\sum (x_i - \bar{x})^2 = (0.01)^2 + (-0.03)^2 + (0.04)^2 + (-0.04)^2 + (0.00)^2 + (0.03)^2 + (-0.02)^2 + (0.02)^2 + (-0.05)^2 + (0.04)^2 = 0.01000\ \text{mm}^2$$
> $$s^2 = \frac{0.01000\ \text{mm}^2}{10 - 1} = 0.001111\ \text{mm}^2, \qquad s = \sqrt{0.001111} = 0.03333\ \text{mm}$$
>
> **Step 2. Build the 95% $t$-confidence interval for $\mu$.**
> From the $t$-table at $\nu = 9$ and $\alpha/2 = 0.025$: $t_{0.025,\, 9} = 2.2622$.
> $$E = t_{0.025,\, 9}\frac{s}{\sqrt{n}} = 2.2622 \times \frac{0.03333\ \text{mm}}{\sqrt{10}} = 0.02385\ \text{mm}$$
> $$\text{CI}_\mu = 25.0100 \pm 0.02385\ \text{mm} = [24.9862,\; 25.0338]\ \text{mm}$$
>
> **Step 3. Build the 95% $\chi^2$-confidence interval for $\sigma^2$ and $\sigma$.**
> From the $\chi^2$-table at $\nu = 9$: $\chi^2_{0.025,\, 9} = 19.0228$ and $\chi^2_{0.975,\, 9} = 2.7004$.
> $$\frac{(n-1)s^2}{\chi^2_{0.025,\, 9}} = \frac{9(0.001111\ \text{mm}^2)}{19.0228} = 0.000526\ \text{mm}^2$$
> $$\frac{(n-1)s^2}{\chi^2_{0.975,\, 9}} = \frac{9(0.001111\ \text{mm}^2)}{2.7004} = 0.003703\ \text{mm}^2$$
> $$\text{CI}_\sigma = \left[\sqrt{0.000526},\; \sqrt{0.003703}\right]\ \text{mm} = [0.0229,\; 0.0609]\ \text{mm}$$
>
> > [!success] Answer
> > (a) 95% CI for $\mu$: $\mathbf{[24.9862,\; 25.0338]\ \text{mm}}$.
> > (b) 95% CI for $\sigma^2$: $\mathbf{[0.000526,\; 0.003703]\ \text{mm}^2}$; 95% CI for $\sigma$: $\mathbf{[0.0229,\; 0.0609]\ \text{mm}}$.

> [!example] Worked Example 3. Sample size for fuel economy and weld defect rate
> (a) An automotive lab wants to estimate the mean fuel consumption of a new diesel engine within $E = 0.35\ \text{L/100 km}$ at 95% confidence. Prior tests indicate $\sigma = 1.40\ \text{L/100 km}$. How many test runs are required?
> (b) A fabrication shop wants to estimate the defective weld proportion within $E = 0.03$ at 99% confidence. Find the required sample size if (i) no prior defect rate is known, and (ii) historical records show $\hat{p} = 0.08$. *(Montgomery & Runger 7e, Ch. 8.2 and 8.4 style)*
>
> **Basis.** $z_{0.025} = 1.9600$ (95% CI), $z_{0.005} = 2.5758$ (99% CI). Always round up.
>
> **Step 1. Sample size for mean fuel consumption.**
> $$n = \left(\frac{z_{0.025}\,\sigma}{E}\right)^2 = \left(\frac{1.9600 \times 1.40\ \text{L/100 km}}{0.35\ \text{L/100 km}}\right)^2 = (7.8400)^2 = 61.46 \implies n = 62\ \text{runs}$$
>
> **Step 2. Sample size for weld defect proportion (no prior estimate, $\hat{p} = 0.50$).**
> $$n = \frac{z_{0.005}^2(0.50)(0.50)}{E^2} = \frac{(2.5758)^2(0.25)}{(0.03)^2} = 1843.03 \implies n = 1844\ \text{welds}$$
>
> **Step 3. Sample size for weld defect proportion (historical $\hat{p} = 0.08$).**
> $$n = \frac{z_{0.005}^2(0.08)(0.92)}{E^2} = \frac{(2.5758)^2(0.0736)}{(0.03)^2} = 542.59 \implies n = 543\ \text{welds}$$
>
> > [!success] Answer
> > (a) $\mathbf{62}$ test runs.
> > (b) (i) $\mathbf{1844}$ welds without prior data; (ii) $\mathbf{543}$ welds using $\hat{p} = 0.08$ (a 70.6% reduction in inspection cost).

---

## 3. Hypothesis testing fundamentals and parametric tests

Confidence intervals ask what range of parameter values is compatible with the sample. **Hypothesis testing** asks a sharper yes-or-no question: does the sample provide enough evidence to reject a baseline engineering claim?

### 3.1 Structure of a statistical test, errors, and $p$-value

Every hypothesis test pits two competing claims against each other *(Walpole 9e, Ch. 10.1 to 10.3)*:

- **Null hypothesis ($H_0$):** The baseline status-quo statement, always carrying an equality sign ($=$, $\le$, or $\ge$). You assume $H_0$ is true while computing the test statistic.
- **Alternative hypothesis ($H_1$ or $H_a$):** The research or failure claim you want evidence to support. Its direction sets the tail of the test: $\ne$ (two-tailed), $>$ (right-tailed), or $<$ (left-tailed).

> [!info] Type I error ($\alpha$), Type II error ($\beta$), and Power ($1 - \beta$)
> Because decisions rely on finite samples, two distinct mistakes can happen:
>
> | Decision \ True State | $H_0$ is True | $H_0$ is False ($H_1$ True) |
> |---|---|---|
> | **Fail to reject $H_0$** | Correct decision ($1 - \alpha$) | **Type II error ($\beta$)** (missed shift / false negative) |
> | **Reject $H_0$** | **Type I error ($\alpha$)** (false alarm / false positive) | Correct decision (**Power $= 1 - \beta$**) |
>
> The **significance level** $\alpha = P(\text{Reject } H_0 \mid H_0 \text{ true})$ is chosen before collecting data (typically $0.05$ or $0.01$). The **power** $1 - \beta = P(\text{Reject } H_0 \mid H_1 \text{ true})$ measures the test's ability to detect a real shift of size $\delta = |\mu_1 - \mu_0|$. Power increases when $\delta$ is larger, $n$ is larger, $\sigma$ is smaller, or $\alpha$ is larger.
>
> *(Montgomery & Runger 7e, Ch. 9.1)*

> [!info] $p$-value
> The **$p$-value** is the probability, assuming $H_0$ is true, of obtaining a test statistic at least as extreme as the observed value in the direction of $H_1$.
>
> Decision rule: **reject $H_0$ if $p \le \alpha$**; fail to reject $H_0$ if $p > \alpha$.
>
> The $p$-value is **not** the probability that $H_0$ is true. It is the conditional probability of the observed data (or more extreme) given $H_0$.
>
> *(Walpole 9e, Ch. 10.3, pp. 327-331)*

![[eda-inf-03-hypothesis-errors-and-power.webp|480]]
*Left-tailed test for boiler tube wall thickness (Worked Example 4, Part B): lowering $\alpha$ shifts the critical cutoff $\bar{x}_c$ left, which reduces false alarms but increases the missed-detection probability $\beta$.*

> [!tip] Quick fact
> **CI-to-test duality.** A two-tailed hypothesis test of $H_0: \theta = \theta_0$ at significance level $\alpha$ rejects $H_0$ if and only if $\theta_0$ falls **outside** the two-sided $100(1 - \alpha)\%$ confidence interval for $\theta$. *(Montgomery & Runger 7e, Ch. 9.1)*

### 3.2 Standard parametric test statistics

Parametric tests assume the underlying data (or sample mean by CLT) follow a normal distribution. Choose the test statistic by matching the parameter and what is known *(Walpole 9e, Ch. 10.4 to 10.10)*:

| Test | Null Hypothesis $H_0$ | Test Statistic | Reference Distribution |
|---|---|---|---|
| One-sample $z$-test | $\mu = \mu_0$ ($\sigma$ known) | $z_0 = \dfrac{\bar{x} - \mu_0}{\sigma / \sqrt{n}}$ | $N(0, 1)$ |
| One-sample $t$-test | $\mu = \mu_0$ ($\sigma$ unknown) | $t_0 = \dfrac{\bar{x} - \mu_0}{s / \sqrt{n}}$ | $t_{n-1}$ |
| One-sample proportion $z$-test | $p = p_0$ | $z_0 = \dfrac{\hat{p} - p_0}{\sqrt{p_0(1 - p_0)/n}}$ | $N(0, 1)$ |
| One-sample variance $\chi^2$-test | $\sigma^2 = \sigma_0^2$ | $\chi^2_0 = \dfrac{(n - 1)s^2}{\sigma_0^2}$ | $\chi^2_{n-1}$ |
| Two-sample pooled $t$-test | $\mu_1 - \mu_2 = \Delta_0$ ($\sigma_1 = \sigma_2$) | $t_0 = \dfrac{(\bar{x}_1 - \bar{x}_2) - \Delta_0}{s_p\sqrt{1/n_1 + 1/n_2}}$ | $t_{n_1 + n_2 - 2}$ |
| Paired $t$-test | $\mu_D = \Delta_0$ | $t_0 = \dfrac{\bar{d} - \Delta_0}{s_d / \sqrt{n}}$ | $t_{n-1}$ |
| Two-sample $F$-test | $\sigma_1^2 = \sigma_2^2$ | $f_0 = \dfrac{s_1^2}{s_2^2}$ | $F_{n_1-1,\, n_2-1}$ |

> [!note] Statistical vs. practical significance
> With a huge sample ($n = 10{,}000$), a $0.002\ \text{mm}$ shift in shaft diameter can produce $p < 0.001$ (statistically significant) even when the tolerance is $\pm 0.050\ \text{mm}$ (practically irrelevant). Always inspect the confidence interval alongside the $p$-value to judge engineering magnitude.

> [!example] Worked Example 4. One-sample $t$-test and Type II error for boiler tube thickness
> **Part A.** Boiler superheater tubes have a nominal wall thickness of $\mu_0 = 4.50\ \text{mm}$. After two years of service, ultrasonic checks on $n = 16$ tubes yield $\bar{x} = 4.38\ \text{mm}$ and $s = 0.24\ \text{mm}$. Test at $\alpha = 0.05$ whether corrosion has reduced the mean wall thickness below $4.50\ \text{mm}$.
> **Part B.** Suppose the true population standard deviation is known to be $\sigma = 0.24\ \text{mm}$ with $n = 16$ and $\alpha = 0.05$ (left-tailed). Calculate the Type II error $\beta$ and power $1 - \beta$ if corrosion has actually reduced the mean thickness to $\mu_1 = 4.35\ \text{mm}$. *(Montgomery & Runger 7e, Ch. 9.2 and 9.3 style)*
>
> **Basis.** Left-tailed test: $H_0: \mu = 4.50\ \text{mm}$ vs. $H_1: \mu < 4.50\ \text{mm}$. Part A uses $t$ with $\nu = 15$; Part B uses $Z$ with $\sigma_{\bar{X}} = 0.24/\sqrt{16} = 0.0600\ \text{mm}$.
>
> **Step 1 (Part A). Compute $t_0$, critical value, and $p$-value.**
> $$t_0 = \frac{\bar{x} - \mu_0}{s / \sqrt{n}} = \frac{4.38\ \text{mm} - 4.50\ \text{mm}}{0.24\ \text{mm} / \sqrt{16}} = \frac{-0.12}{0.0600} = -2.0000$$
> From the $t$-table ($\nu = 15$, left-tailed $\alpha = 0.05$): $t_{\text{crit}} = -t_{0.05,\, 15} = -1.7531$.
> Exact $p$-value: $p = P(T_{15} \le -2.0000) = 0.0320$.
> Since $t_0 = -2.0000 < -1.7531$ (equivalently $p = 0.0320 < 0.05$), reject $H_0$.
>
> **Step 2 (Part B). Find the critical sample mean $\bar{x}_c$ under $H_0$.**
> $$\bar{x}_c = \mu_0 - z_{0.05}\frac{\sigma}{\sqrt{n}} = 4.50\ \text{mm} - 1.6449(0.0600\ \text{mm}) = 4.4013\ \text{mm}$$
> We fail to reject $H_0$ whenever $\bar{X} > 4.4013\ \text{mm}$.
>
> **Step 3 (Part B). Compute $\beta = P(\bar{X} > 4.4013 \mid \mu_1 = 4.35)$ and Power.**
> $$z_\beta = \frac{\bar{x}_c - \mu_1}{\sigma_{\bar{X}}} = \frac{4.4013\ \text{mm} - 4.35\ \text{mm}}{0.0600\ \text{mm}} = +0.8551$$
> $$\beta = P(Z > 0.8551) = 1 - 0.8038 = 0.1962$$
> $$\text{Power} = 1 - \beta = 1 - 0.1962 = 0.8038 \quad (80.38\%)$$
>
> > [!success] Answer
> > **Part A:** $t_0 = \mathbf{-2.0000}$ ($p = \mathbf{0.0320} < 0.05$); **reject $H_0$**. There is statistically significant evidence of wall thinning.
> > **Part B:** $\beta = \mathbf{0.1962}$ and $\text{Power} = \mathbf{0.8038}$ ($80.38\%$).

> [!example] Worked Example 5. Paired $t$-test for cutting-fluid tool life
> A machine shop compares two cutting fluids (Fluid A and Fluid B) by testing both on the same $n = 8$ carbide tool insert grades (blocking out insert-to-insert hardness variation). Tool life in minutes is recorded below. Test at $\alpha = 0.05$ whether mean tool life differs between the two fluids. *(Walpole 9e, Ch. 10.5 style)*
>
> | Insert | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
> |---|---|---|---|---|---|---|---|---|
> | Fluid A (min) | 42 | 38 | 45 | 40 | 47 | 36 | 44 | 41 |
> | Fluid B (min) | 46 | 41 | 49 | 42 | 50 | 40 | 46 | 45 |
> | $d_i = B_i - A_i$ (min) | $+4$ | $+3$ | $+4$ | $+2$ | $+3$ | $+4$ | $+2$ | $+4$ |
>
> **Basis.** Paired design; $H_0: \mu_D = 0$ vs. $H_1: \mu_D \ne 0$ (two-tailed), $\alpha = 0.05$, $\nu = n - 1 = 7$.
>
> **Step 1. Compute mean and standard deviation of differences $d_i$.**
> $$\bar{d} = \frac{4 + 3 + 4 + 2 + 3 + 4 + 2 + 4}{8} = \frac{26\ \text{min}}{8} = 3.250\ \text{min}$$
> $$s_d = \sqrt{\frac{\sum (d_i - 3.25)^2}{8 - 1}} = \sqrt{\frac{5.500\ \text{min}^2}{7}} = 0.8864\ \text{min}$$
>
> **Step 2. Compute paired $t_0$ and compare with $t_{0.025,\, 7} = 2.3646$.**
> $$t_0 = \frac{\bar{d} - 0}{s_d / \sqrt{n}} = \frac{3.250\ \text{min}}{0.8864\ \text{min} / \sqrt{8}} = \frac{3.250}{0.3134} = 10.370$$
> $$p = 2\,P(T_7 \ge 10.370) = 1.7 \times 10^{-5}$$
>
> **Sanity check (why pairing matters):** If you mistakenly ignored pairing and ran a two-sample pooled $t$-test, the large insert-to-insert spread ($36$ to $50\ \text{min}$) would inflate the denominator. The test statistic drops to $t_{\text{unpaired}} = 1.780$ ($p = 0.097$), which misses a consistent $+3.25\ \text{min}$ gain on every insert.
>
> > [!success] Answer
> > $t_0 = \mathbf{10.370} > 2.3646$ ($p = 1.7 \times 10^{-5}$); **reject $H_0$**. Fluid B significantly extends tool life by an average of $3.25\ \text{min}$.

---

## 4. Goodness-of-fit, contingency tables and nonparametric tests

Not all engineering data are continuous normal measurements. Quality inspectors count defects by shift, test whether arrival counts follow a Poisson model, or evaluate small batches of skewed failure times where the normality assumption breaks down.

### 4.1 Pearson $\chi^2$ goodness-of-fit and contingency tables

Pearson's chi-square statistic compares **observed counts** $O_i$ against **expected counts** $E_i$ calculated under $H_0$:

$$\chi^2_0 = \sum_{\text{all cells}} \frac{(O_i - E_i)^2}{E_i}$$

Because every numerator is squared, any departure from $H_0$ pushes $\chi^2_0$ upward; **all $\chi^2$ goodness-of-fit and contingency tests are strictly right-tailed**. The continuous $\chi^2$ approximation is reliable when every expected cell count satisfies $E_i \ge 5$ (if not, merge adjacent categories).

1. **Goodness-of-fit test:** Tests whether categorical data follow a specified discrete or binned continuous distribution (uniform, binomial, Poisson, normal).
   $$\nu = k - 1 - m$$
   where $k$ is the number of categories (after any merging) and $m$ is the number of population parameters estimated from the sample data (for example, $m = 1$ if $\hat{\lambda} = \bar{x}$ is estimated for a Poisson fit; $m = 2$ if $\bar{x}$ and $s$ are estimated for a normal fit).
2. **$r \times c$ Contingency table (test of independence or homogeneity):** Cross-tabulates two categorical variables across $r$ rows and $c$ columns with grand total $N$. Under $H_0$ (the two classifications are independent), the expected count in cell $(i, j)$ is:
   $$E_{ij} = \frac{(\text{Row } i \text{ total})(\text{Column } j \text{ total})}{N} = \frac{R_i C_j}{N}, \qquad \nu = (r - 1)(c - 1)$$

> [!tip] Quick fact
> **Chi-square degrees of freedom.** Goodness-of-fit: $\nu = k - 1 - m$. Contingency table: $\nu = (r - 1)(c - 1)$. Never plug percentages or proportions into $\sum (O - E)^2/E$; the formula requires raw frequency **counts**. *(Walpole 9e, Ch. 10.11 to 10.12)*

![[eda-inf-04-chi-square-gof-and-contingency.webp|480]]
*(a) Chi-square densities for $\nu = 2, 4, 8$ showing the upper-tail $\alpha = 0.05$ rejection region for $\nu = 4$ ($\chi^2_{\text{crit}} = 9.488$) and the borderline statistic $\chi^2_0 = 9.321$ from Worked Example 6; (b) observed vs. expected assembly defects across shifts.*

### 4.2 Nonparametric (distribution-free) tests

When sample sizes are small ($n < 15$ to $20$), data are strongly skewed or contain severe outliers, or measurements are **ordinal** (ranks or surface-finish ratings), $t$-tests and ANOVA lose validity. **Nonparametric tests** replace raw values with signs or ranks so they require no normality assumption *(Walpole 9e, Ch. 16; Montgomery & Runger 7e, Ch. 15)*:

| Parametric Test | Nonparametric Equivalent | What It Uses |
|---|---|---|
| One-sample $t$-test | **Sign test** / **Wilcoxon signed-rank test** | Signs ($+/-$) or signed ranks of $(x_i - \tilde{\mu}_0)$ |
| Paired $t$-test | **Wilcoxon signed-rank test** | Ranks of $|d_i|$ with original signs attached |
| Two-sample independent $t$-test | **Mann-Whitney $U$** (Wilcoxon rank-sum) | Combined ranks across both groups |
| One-way ANOVA ($k \ge 3$ groups) | **Kruskal-Wallis $H$-test** | Combined ranks across all $k$ groups ($H \approx \chi^2_{k-1}$) |

**How the Wilcoxon signed-rank test works (paired or one-sample):**
1. Compute differences $d_i$ and discard any exact zeros ($d_i = 0$). Let $n$ be the number of nonzero differences.
2. Rank the absolute values $|d_i|$ from $1$ (smallest) to $n$ (largest); assign average ranks to any ties.
3. Sum the ranks of positive differences ($W^+$) and negative differences ($W^-$). Check that $W^+ + W^- = n(n+1)/2$.
4. For a two-tailed test, use $W = \min(W^+, W^-)$ and reject $H_0$ if $W \le W_{\text{crit}}$ (note the direction: **small** $W$ means one sign dominates, so reject when $W$ is **less than or equal to** the critical value). For $n > 15$, use the normal approximation with $\mu_W = n(n+1)/4$ and $\sigma_W = \sqrt{n(n+1)(2n+1)/24}$.

> [!example] Worked Example 6. Chi-square test of independence for factory shifts vs. defect type
> A plant classifies $N = 200$ defective components by production shift and defect type. Test at $\alpha = 0.05$ whether defect type is independent of shift. *(Walpole 9e, Ch. 10.12 style)*
>
> | Shift \ Defect Type | Dimensional | Surface | Assembly | Row Total ($R_i$) |
> |---|---|---|---|---|
> | Morning | $18$ ($E=14$) | $12$ ($E=10$) | $10$ ($E=16$) | $40$ |
> | Afternoon | $22$ ($E=21$) | $18$ ($E=15$) | $20$ ($E=24$) | $60$ |
> | Night | $30$ ($E=35$) | $20$ ($E=25$) | $50$ ($E=40$) | $100$ |
> | **Column Total ($C_j$)** | **$70$** | **$50$** | **$80$** | **$N = 200$** |
>
> **Basis.** $H_0$: Defect type and shift are independent. $r = 3$, $c = 3$, $\nu = (3-1)(3-1) = 4$. All $E_{ij} \ge 10 \ge 5$.
>
> **Step 1. Verify expected counts using $E_{ij} = R_i C_j / N$.**
> $$E_{11} = \frac{40 \times 70}{200} = 14.0, \quad E_{12} = \frac{40 \times 50}{200} = 10.0, \quad E_{13} = \frac{40 \times 80}{200} = 16.0$$
> $$E_{21} = \frac{60 \times 70}{200} = 21.0, \quad E_{22} = \frac{60 \times 50}{200} = 15.0, \quad E_{23} = \frac{60 \times 80}{200} = 24.0$$
> $$E_{31} = \frac{100 \times 70}{200} = 35.0, \quad E_{32} = \frac{100 \times 50}{200} = 25.0, \quad E_{33} = \frac{100 \times 80}{200} = 40.0$$
>
> **Step 2. Sum $(O_{ij} - E_{ij})^2 / E_{ij}$ across all 9 cells.**
> $$\chi^2_0 = \frac{(18-14)^2}{14} + \frac{(12-10)^2}{10} + \frac{(10-16)^2}{16} + \frac{(22-21)^2}{21} + \frac{(18-15)^2}{15} + \frac{(20-24)^2}{24} + \frac{(30-35)^2}{35} + \frac{(20-25)^2}{25} + \frac{(50-40)^2}{40}$$
> $$\chi^2_0 = 1.1429 + 0.4000 + 2.2500 + 0.0476 + 0.6000 + 0.6667 + 0.7143 + 1.0000 + 2.5000 = 9.3214$$
>
> **Step 3. Compare with $\chi^2_{0.05,\, 4} = 9.4877$.**
> Since $\chi^2_0 = 9.3214 < 9.4877$ ($p = 0.0536 > 0.05$), fail to reject $H_0$ at $\alpha = 0.05$. Note that the result is borderline: the night-shift assembly cell alone contributes $2.50$ to $\chi^2_0$ and merits further sampling.
>
> > [!success] Answer
> > $\chi^2_0 = \mathbf{9.3214} < 9.4877$ ($p = \mathbf{0.0536}$); **fail to reject $H_0$** at $\alpha = 0.05$ (borderline result driven by night-shift assembly defects).

> [!example] Worked Example 7. Wilcoxon signed-rank test for pump vibration reduction
> Dynamic balancing is performed on $n = 8$ centrifugal pumps. Because vibration velocity data are right-skewed and $n$ is small, use the Wilcoxon signed-rank test at $\alpha = 0.05$ (one-tailed) to test whether balancing reduces median vibration ($H_1: \tilde{\mu}_{\text{before} - \text{after}} > 0$). *(Montgomery & Runger 7e, Ch. 15.3 style)*
>
> | Pump | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
> |---|---|---|---|---|---|---|---|---|
> | Before (mm/s) | 6.2 | 5.8 | 7.1 | 4.9 | 6.5 | 5.3 | 6.0 | 5.6 |
> | After (mm/s) | 4.1 | 4.4 | 4.6 | 5.1 | 4.2 | 4.8 | 4.5 | 4.3 |
> | $d_i = \text{Before} - \text{After}$ | $+2.1$ | $+1.4$ | $+2.5$ | $-0.2$ | $+2.3$ | $+0.5$ | $+1.5$ | $+1.3$ |
> | $|d_i|$ | $2.1$ | $1.4$ | $2.5$ | $0.2$ | $2.3$ | $0.5$ | $1.5$ | $1.3$ |
> | Signed Rank | $+6$ | $+4$ | $+8$ | $-1$ | $+7$ | $+2$ | $+5$ | $+3$ |
>
> **Basis.** Nonparametric paired test, $n = 8$ nonzero differences, one-tailed $\alpha = 0.05$. Critical value from Wilcoxon signed-rank table: $W_{\text{crit}} = 5$ (reject if $W^- \le 5$).
>
> **Step 1. Sum positive and negative ranks.**
> $$W^+ = 6 + 4 + 8 + 7 + 2 + 5 + 3 = 35$$
> $$W^- = 1$$
> Checksum: $W^+ + W^- = 35 + 1 = 36 = \frac{8(9)}{2}$ (exact).
>
> **Step 2. Apply the decision rule.**
> Since $W^- = 1 \le W_{\text{crit}} = 5$ (exact one-sided $p = 0.0078 < 0.05$), reject $H_0$.
>
> > [!success] Answer
> > $W^- = \mathbf{1} \le 5$ ($p = \mathbf{0.0078}$); **reject $H_0$**. Dynamic balancing significantly reduces pump vibration velocity.

---

## 5. Simple linear regression and correlation analysis

In [[Probability & statistics]], Pearson's correlation coefficient $r$ measured how tightly two variables move along a straight line and treated $x$ and $y$ symmetrically. **Simple linear regression** breaks that symmetry: you designate $x$ as the **predictor (independent) variable** (such as spindle speed) and $y$ as the **response (dependent) variable** (such as cutting-tool temperature), then fit an equation to predict $y$ from $x$ and quantify the prediction uncertainty.

### 5.1 Ordinary least squares (OLS) and variance decomposition

The statistical linear model assumes that for each fixed $x_i$:

$$Y_i = \beta_0 + \beta_1 x_i + \varepsilon_i, \qquad \varepsilon_i \stackrel{\text{i.i.d.}}{\sim} N(0, \sigma^2)$$

To estimate the unknown intercept $\beta_0$ and slope $\beta_1$ from data $(x_1, y_1), \dots, (x_n, y_n)$, **Ordinary Least Squares (OLS)** chooses $b_0$ and $b_1$ to minimize the **sum of squared vertical residuals** (errors):

$$\text{SSE} = \sum_{i=1}^n e_i^2 = \sum_{i=1}^n (y_i - \hat{y}_i)^2 = \sum_{i=1}^n (y_i - b_0 - b_1 x_i)^2$$

Setting $\partial \text{SSE}/\partial b_0 = 0$ and $\partial \text{SSE}/\partial b_1 = 0$ yields the normal equations and closed-form OLS estimators *(Walpole 9e, Ch. 11.3)*:

$$S_{xx} = \sum_{i=1}^n (x_i - \bar{x})^2 = \sum x_i^2 - \frac{(\sum x_i)^2}{n}, \qquad S_{xy} = \sum_{i=1}^n (x_i - \bar{x})(y_i - \bar{y}) = \sum x_i y_i - \frac{(\sum x_i)(\sum y_i)}{n}$$

$$b_1 = \frac{S_{xy}}{S_{xx}}, \qquad b_0 = \bar{y} - b_1 \bar{x}, \qquad \hat{y} = b_0 + b_1 x$$

Notice two geometric consequences of the normal equations: the fitted line **always passes through the centroid $(\bar{x}, \bar{y})$**, and the residuals always sum to zero ($\sum e_i = 0$).

Total variation in $y$ splits orthogonally into explained regression variation and unexplained error variation:

$$\text{SST} = \text{SSR} + \text{SSE}, \qquad \sum (y_i - \bar{y})^2 = \sum (\hat{y}_i - \bar{y})^2 + \sum (y_i - \hat{y}_i)^2$$

> [!info] Coefficient of determination ($R^2$) and standard error of estimate ($s_e$)
> The **coefficient of determination** $R^2$ is the fraction of total variance in $y$ explained by the linear regression on $x$:
> $$R^2 = \frac{\text{SSR}}{\text{SST}} = 1 - \frac{\text{SSE}}{\text{SST}}$$
> In simple linear regression (one predictor), $R^2 = r^2$, where $r$ is Pearson's correlation coefficient from [[Probability & statistics]].
>
> The **standard error of estimate** $s_e$ estimates the residual noise standard deviation $\sigma$:
> $$s_e = \sqrt{\text{MSE}} = \sqrt{\frac{\text{SSE}}{n - 2}}$$
> The denominator is $n - 2$ because two parameters ($b_0$ and $b_1$) are estimated from the data.
>
> *(Montgomery & Runger 7e, Ch. 11.2-11.4, pp. 394-409)*

### 5.2 Inference for slope, mean response, and single predictions

1. **Test and CI for the true slope $\beta_1$:** Testing $H_0: \beta_1 = 0$ checks whether $x$ has a statistically significant linear effect on $y$:
   $$\text{SE}(b_1) = \frac{s_e}{\sqrt{S_{xx}}}, \qquad t_0 = \frac{b_1 - 0}{\text{SE}(b_1)} \sim t_{n-2}$$
   The $100(1-\alpha)\%$ CI for $\beta_1$ is $b_1 \pm t_{\alpha/2,\, n-2}\,\text{SE}(b_1)$.
2. **Confidence interval for the mean response $E[Y \mid x_0]$** (average of all future runs at $x = x_0$):
   $$\hat{y}_0 \pm t_{\alpha/2,\, n-2}\, s_e\sqrt{\frac{1}{n} + \frac{(x_0 - \bar{x})^2}{S_{xx}}}$$
3. **Prediction interval for a single new observation $Y_0$** (one future run at $x = x_0$):
   $$\hat{y}_0 \pm t_{\alpha/2,\, n-2}\, s_e\sqrt{1 + \frac{1}{n} + \frac{(x_0 - \bar{x})^2}{S_{xx}}}$$

> [!tip] Quick fact
> **CI vs. PI width.** A prediction interval (PI) for a single future observation is **always wider** than a confidence interval (CI) for the mean response at the same $x_0$ because of the extra "$1 +$" under the square root (accounting for the individual run's irreducible noise $\varepsilon_0$). Both intervals are narrowest at $x_0 = \bar{x}$ and flare outward as $x_0$ moves away from $\bar{x}$. *(Walpole 9e, Ch. 11.6)*

### 5.3 Residual diagnostics and LINE assumptions

OLS inference relies on four assumptions (acronym **LINE**): **L**inearity of $E[Y|x]$, **I**ndependence of errors, **N**ormality of errors, and **E**qual error variance (homoscedasticity). Always plot residuals $e_i = y_i - \hat{y}_i$ against $\hat{y}_i$ or $x_i$:
- A **curved (U-shaped or arch) pattern** signals nonlinearity (add a quadratic term or transform $x$ or $y$).
- A **funnel or megaphone shape** signals non-constant variance (heteroscedasticity).
- **Avoid extrapolation** beyond the observed range of $x$: linear relationships often bend or saturate outside the tested domain.

![[eda-inf-05-simple-linear-regression.webp|480]]
*(a) OLS fit for cutting-tool temperature vs. spindle speed (Worked Example 8) showing the narrower 95% confidence band for mean response and wider 95% prediction band for a single run; (b) residual plot confirming random scatter around zero.*

> [!example] Worked Example 8. Simple linear regression for cutting-tool temperature
> Machining trials record cutting-tool tip temperature $y$ (${}^\circ\text{C}$) as a function of spindle speed $x$ (in hundreds of rpm) across $n = 6$ runs:
>
> | Speed $x$ ($\times 100\ \text{rpm}$) | 2 | 4 | 6 | 8 | 10 | 12 |
> |---|---|---|---|---|---|---|
> | Temperature $y$ (${}^\circ\text{C}$) | 185 | 218 | 260 | 292 | 335 | 366 |
>
> Find: (a) the OLS line $\hat{y} = b_0 + b_1 x$, $R^2$, and $s_e$; (b) test $H_0: \beta_1 = 0$ at $\alpha = 0.05$; and (c) compute the 95% CI for mean temperature and 95% PI for a single run at $900\ \text{rpm}$ ($x_0 = 9$). *(Montgomery & Runger 7e, Ch. 11.2 to 11.5 style)*
>
> **Basis.** $n = 6$, $\nu = n - 2 = 4$, $t_{0.025,\, 4} = 2.7764$.
>
> **Step 1. Compute summary totals and centered sums of squares.**
> $$\sum x_i = 42, \qquad \bar{x} = 7.00, \qquad \sum y_i = 1656, \qquad \bar{y} = 276.00\ {}^\circ\text{C}$$
> $$\sum x_i^2 = 364, \qquad \sum y_i^2 = 480{,}794, \qquad \sum x_i y_i = 12{,}880$$
> $$S_{xx} = 364 - \frac{42^2}{6} = 70.00$$
> $$S_{yy} = \text{SST} = 480{,}794 - \frac{1656^2}{6} = 23{,}738.00$$
> $$S_{xy} = 12{,}880 - \frac{(42)(1656)}{6} = 1288.00$$
>
> **Step 2. Solve for slope $b_1$, intercept $b_0$, $R^2$, and $s_e$.**
> $$b_1 = \frac{S_{xy}}{S_{xx}} = \frac{1288.00}{70.00} = 18.40\ {}^\circ\text{C per } 100\ \text{rpm}$$
> $$b_0 = \bar{y} - b_1 \bar{x} = 276.00 - 18.40(7.00) = 147.20\ {}^\circ\text{C}$$
> $$\text{SSR} = b_1 S_{xy} = (18.40)(1288.00) = 23{,}699.20, \qquad \text{SSE} = \text{SST} - \text{SSR} = 23{,}738.00 - 23{,}699.20 = 38.80$$
> $$R^2 = \frac{23{,}699.20}{23{,}738.00} = 0.9984 \quad (99.84\%)$$
> $$s_e = \sqrt{\frac{38.80}{6 - 2}} = \sqrt{9.70} = 3.1145\ {}^\circ\text{C}$$
>
> **Step 3. Test significance of the slope ($H_0: \beta_1 = 0$).**
> $$\text{SE}(b_1) = \frac{s_e}{\sqrt{S_{xx}}} = \frac{3.1145}{\sqrt{70.00}} = 0.3723\ {}^\circ\text{C per } 100\ \text{rpm}$$
> $$t_0 = \frac{18.40}{0.3723} = 49.43 \gg t_{0.025,\, 4} = 2.7764 \quad (p = 1.0 \times 10^{-6})$$
> Reject $H_0$: spindle speed strongly drives tool temperature.
>
> **Step 4. Evaluate 95% CI and 95% PI at $x_0 = 9$ ($900\ \text{rpm}$).**
> $$\hat{y}_0 = 147.20 + 18.40(9) = 312.80\ {}^\circ\text{C}$$
> $$\text{CI}_{95\%} = 312.80 \pm 2.7764(3.1145)\sqrt{\frac{1}{6} + \frac{(9 - 7)^2}{70}} = 312.80 \pm 4.09 = [308.71,\; 316.89]\ {}^\circ\text{C}$$
> $$\text{PI}_{95\%} = 312.80 \pm 2.7764(3.1145)\sqrt{1 + \frac{1}{6} + \frac{(9 - 7)^2}{70}} = 312.80 \pm 9.57 = [303.23,\; 322.37]\ {}^\circ\text{C}$$
>
> > [!success] Answer
> > (a) $\hat{y} = \mathbf{147.20 + 18.40x}$ (${}^\circ\text{C}$), $R^2 = \mathbf{0.9984}$, $s_e = \mathbf{3.11\ {}^\circ\text{C}}$.
> > (b) $t_0 = \mathbf{49.43}$ ($p = 1.0 \times 10^{-6}$); **reject $H_0$**.
> > (c) At $900\ \text{rpm}$: 95% CI for mean $= \mathbf{[308.71,\; 316.89]\ {}^\circ\text{C}}$; 95% PI for single run $= \mathbf{[303.23,\; 322.37]\ {}^\circ\text{C}}$.

---

## 6. Multiple linear regression and model selection

Real engineering responses rarely depend on one input alone. Heat-exchanger pressure drop depends on mass flow rate, fluid viscosity, and tube roughness together. **Multiple linear regression** models a response $y$ as a linear combination of $k$ predictors:

$$Y = \beta_0 + \beta_1 x_1 + \beta_2 x_2 + \dots + \beta_k x_k + \varepsilon$$

Here $\beta_j$ is a **partial regression coefficient**: the expected change in $Y$ per unit increase in $x_j$ **while holding all other predictors constant**. In matrix form $\mathbf{y} = \mathbf{X}\boldsymbol{\beta} + \boldsymbol{\varepsilon}$, the OLS estimate solves the normal equations $\hat{\boldsymbol{\beta}} = (\mathbf{X}^T \mathbf{X})^{-1}\mathbf{X}^T \mathbf{y}$.

### 6.1 Global $F$-test, partial $t$-tests, and Adjusted $R^2$

With $k$ predictors and $n$ observations, the degrees of freedom partition as $\text{df}_{\text{reg}} = k$, $\text{df}_{\text{err}} = n - k - 1$, and $\text{df}_{\text{tot}} = n - 1$ *(Montgomery & Runger 7e, Ch. 12.2)*:

- **Global $F$-test** ($H_0: \beta_1 = \beta_2 = \dots = \beta_k = 0$ vs. $H_1$: at least one $\beta_j \ne 0$):
  $$F_0 = \frac{\text{MSR}}{\text{MSE}} = \frac{\text{SSR}/k}{\text{SSE}/(n - k - 1)} \sim F_{k,\, n-k-1}$$
- **Individual partial $t$-test** ($H_0: \beta_j = 0$ given all other predictors remain in the regression equation):
  $$t_0 = \frac{b_j}{\text{SE}(b_j)} \sim t_{n - k - 1}$$

Adding any predictor (even pure random noise) can never increase $\text{SSE}$, so raw $R^2 = 1 - \text{SSE}/\text{SST}$ **never decreases** when you add variables. To compare models with different numbers of predictors $k$, use **Adjusted $R^2$**, which penalizes each extra term via the error degrees of freedom:

$$R^2_{\text{adj}} = 1 - \frac{\text{SSE}/(n - k - 1)}{\text{SST}/(n - 1)} = 1 - (1 - R^2)\frac{n - 1}{n - k - 1}$$

> [!tip] Quick fact
> **When $R^2_{\text{adj}}$ increases.** Adding a new predictor increases $R^2_{\text{adj}}$ if and only if its partial $|t_0| > 1$ (equivalently, it reduces $\text{MSE}$). Always use $R^2_{\text{adj}}$ rather than raw $R^2$ for model selection. *(Walpole 9e, Ch. 12.4)*

### 6.2 Polynomial terms, interactions, indicator variables, and multicollinearity

A "linear" regression model only needs to be linear in the **parameters $\beta_j$**, not in the physical inputs:
- **Polynomial terms** ($\beta_2 x_1^2$) capture curvature (such as pump head vs. flow rate).
- **Interaction terms** ($\beta_{12} x_1 x_2$) allow the slope of $x_1$ to depend on the level of $x_2$.
- **Indicator (dummy) variables** ($D \in \{0, 1\}$) encode categorical factors such as alloy grade or shift; a categorical variable with $m$ levels requires **$m - 1$ indicator variables** (including all $m$ creates exact collinearity with the intercept).

**Multicollinearity** occurs when two or more predictors are strongly correlated with each other (for example, engine displacement and rated horsepower). Predictions within the data range may still be accurate, but individual slope estimates $b_j$ become wildly unstable with inflated standard errors and flipped signs. Diagnose it using the **Variance Inflation Factor (VIF)**:

$$\text{VIF}_j = \frac{1}{1 - R_j^2}$$

where $R_j^2$ is the $R^2$ obtained by regressing predictor $x_j$ on all remaining predictors. Engineering rules of thumb: $\text{VIF}_j = 1$ (no collinearity), $\text{VIF}_j > 5$ (moderate concern), and **$\text{VIF}_j > 10$ (severe multicollinearity requiring variable removal or centering)**.

![[eda-inf-06-multiple-regression-diagnostics.webp|480]]
*(a) Raw $R^2$ climbs monotonically as noise predictors are added while $R^2_{\text{adj}}$ peaks at the true model ($k = 2$); (b) Variance Inflation Factor explodes once auxiliary $R_j^2$ exceeds $0.80$ ($\text{VIF}=5$) and $0.90$ ($\text{VIF}=10$).*

> [!example] Worked Example 9. Interpreting a multiple regression ANOVA table for heat-exchanger pressure drop
> A shell-and-tube heat exchanger is tested across $n = 20$ steady-state runs to model pressure drop $y$ (kPa) as a function of $k = 2$ predictors: mass flow rate $x_1$ (kg/s) and fluid viscosity $x_2$ ($\text{mPa}\cdot\text{s}$). Regression output yields $\text{SST} = 840.0$, $\text{SSR} = 768.6$, $b_1 = 12.40$ with $\text{SE}(b_1) = 1.55$, and $b_2 = 3.10$ with $\text{SE}(b_2) = 0.82$.
> Complete the regression ANOVA table, compute $R^2$, $R^2_{\text{adj}}$, and $s_e$, and test both overall model significance and individual predictors at $\alpha = 0.05$. *(Montgomery & Runger 7e, Ch. 12.2 style)*
>
> **Basis.** $n = 20$, $k = 2$, $\text{df}_{\text{reg}} = 2$, $\text{df}_{\text{err}} = 20 - 2 - 1 = 17$, $\text{df}_{\text{tot}} = 19$. Critical values at $\alpha = 0.05$: $F_{0.05,\, 2, 17} = 3.5915$, $t_{0.025,\, 17} = 2.1098$.
>
> **Step 1. Complete the ANOVA table and residual standard error $s_e$.**
> $$\text{SSE} = \text{SST} - \text{SSR} = 840.0 - 768.6 = 71.40$$
> $$\text{MSR} = \frac{768.6}{2} = 384.30, \qquad \text{MSE} = \frac{71.40}{17} = 4.2000$$
> $$F_0 = \frac{\text{MSR}}{\text{MSE}} = \frac{384.30}{4.2000} = 91.50, \qquad s_e = \sqrt{4.2000} = 2.049\ \text{kPa}$$
>
> | Source | df | SS | MS | $F_0$ | $p$-value |
> |---|---|---|---|---|---|
> | Regression | 2 | 768.60 | 384.30 | 91.50 | $7.94 \times 10^{-10}$ |
> | Residual (Error) | 17 | 71.40 | 4.20 | | |
> | **Total** | **19** | **840.00** | | | |
>
> **Step 2. Compute $R^2$ and $R^2_{\text{adj}}$.**
> $$R^2 = \frac{768.6}{840.0} = 0.9150 \quad (91.50\%)$$
> $$R^2_{\text{adj}} = 1 - \frac{71.40 / 17}{840.0 / 19} = 1 - \frac{4.2000}{44.2105} = 0.9050 \quad (90.50\%)$$
>
> **Step 3. Test individual predictors via partial $t$-statistics.**
> $$t_1 = \frac{12.40}{1.55} = 8.000 \quad (p = 3.65 \times 10^{-7}), \qquad t_2 = \frac{3.10}{0.82} = 3.780 \quad (p = 0.0015)$$
> Both $|t_1|$ and $|t_2|$ exceed $t_{0.025,\, 17} = 2.1098$.
>
> > [!success] Answer
> > Global $F_0 = \mathbf{91.50} > 3.59$ (model highly significant); $R^2 = \mathbf{91.50\%}$, $R^2_{\text{adj}} = \mathbf{90.50\%}$, $s_e = \mathbf{2.05\ \text{kPa}}$; both mass flow rate ($t_1 = \mathbf{8.00}$) and viscosity ($t_2 = \mathbf{3.78}$) are individually significant at $\alpha = 0.05$.

---

## 7. Analysis of variance (ANOVA) and design of experiments (DOE)

Suppose you want to compare the tensile strength of four aluminum heat-treatment batches ($k = 4$). Running all $\binom{4}{2} = 6$ separate two-sample $t$-tests at $\alpha = 0.05$ inflates the **familywise Type I error rate**:

$$\alpha_{\text{FW}} = 1 - (1 - \alpha)^m$$

For $k = 4$ ($m = 6$ pairs), $\alpha_{\text{FW}} = 1 - 0.95^6 = 26.5\%$; for $k = 5$ ($m = 10$ pairs), it jumps to $40.1\%$. **Analysis of Variance (ANOVA)** solves this by testing $H_0: \mu_1 = \mu_2 = \dots = \mu_k$ simultaneously in a single $F$-test.

### 7.1 One-way ANOVA and post-hoc comparisons

ANOVA compares two independent estimates of variance *(Walpole 9e, Ch. 13.3; Montgomery & Runger 7e, Ch. 13.2)*:
- **Between-treatment variation ($\text{MSTR}$):** How far the group means $\bar{y}_{i\cdot}$ spread around the grand mean $\bar{y}_{\cdot\cdot}$. If $H_0$ is false, real treatment differences inflate $\text{MSTR}$.
- **Within-treatment variation ($\text{MSE}$):** Pure replicate noise inside each group. It estimates $\sigma^2$ whether $H_0$ is true or false.

For $k$ treatments with group sizes $n_i$ and total observations $N = \sum_{i=1}^k n_i$:

$$\text{SST} = \text{SSTR} + \text{SSE}$$
$$\text{SSTR} = \sum_{i=1}^k n_i (\bar{y}_{i\cdot} - \bar{y}_{\cdot\cdot})^2, \qquad \text{SSE} = \sum_{i=1}^k \sum_{j=1}^{n_i} (y_{ij} - \bar{y}_{i\cdot})^2$$

| Source of Variation | df | Sum of Squares (SS) | Mean Square (MS) | $F$-Ratio |
|---|---|---|---|---|
| Treatments (Between) | $k - 1$ | $\text{SSTR}$ | $\text{MSTR} = \text{SSTR}/(k - 1)$ | $F_0 = \text{MSTR}/\text{MSE}$ |
| Error (Within) | $N - k$ | $\text{SSE}$ | $\text{MSE} = \text{SSE}/(N - k)$ | |
| **Total** | $N - 1$ | $\text{SST}$ | | |

All one-way ANOVA $F$-tests are **right-tailed**: reject $H_0$ when $F_0 > F_{\alpha,\, k-1,\, N-k}$. Because a significant $F_0$ only tells you that *at least one* mean differs, follow up with **Tukey's Honestly Significant Difference (HSD)** test (for balanced groups of size $n$): any pair with $|\bar{y}_{i\cdot} - \bar{y}_{j\cdot}| > \text{HSD}$ differs significantly at familywise level $\alpha$, where

$$\text{HSD} = q_{\alpha,\, k,\, N-k}\sqrt{\frac{\text{MSE}}{n}}$$

### 7.2 Core principles of Design of Experiments (DOE) and $2^k$ factorials

In engineering R&D, changing one factor at a time (OFAT) misses interactions and wastes runs. **Design of Experiments (DOE)** rests on three foundational pillars *(Montgomery DOE 9e, Ch. 1.3)*:

1. **Randomization:** Assign run order and test units randomly to average out lurking time trends (ambient temperature drift, tool wear, operator fatigue).
2. **Replication:** Run independent repeats at each factor setting so pure experimental error ($\text{MSE}$) can be estimated directly.
3. **Blocking:** Group experimental units into homogeneous blocks (same raw-material billet, same shift, or same machine) so known nuisance variability is pulled out of $\text{SSE}$ into a separate block sum of squares ($\text{SS}_{\text{Blocks}}$) so the $F$-test becomes sharper. A **Randomized Complete Block Design (RCBD)** puts every treatment once in every block; **Two-Way ANOVA** extends this to two active factors ($A$ and $B$) plus their interaction ($AB$).

> [!info] $2^k$ Factorial design
> A **$2^k$ factorial design** tests $k$ factors simultaneously, each at two coded levels, low ($-1$) and high ($+1$). One replicate requires $2^k$ treatment combinations.
>
> For a $2^2$ design with $n$ replicates per corner and treatment totals $(1), a, b, ab$ (where a lowercase letter marks each factor at its $+1$ level):
> $$\text{Contrast}_A = a + ab - (1) - b, \qquad \text{Contrast}_B = b + ab - (1) - a, \qquad \text{Contrast}_{AB} = (1) + ab - a - b$$
> $$\text{Effect} = \frac{\text{Contrast}}{n\, 2^{k-1}}, \qquad \text{SS} = \frac{(\text{Contrast})^2}{n\, 2^k}$$
>
> Each main effect and interaction has $1$ degree of freedom. On an **interaction plot**, **parallel lines mean zero interaction** ($AB = 0$); non-parallel or crossing lines mean the effect of Factor $A$ depends on the level of Factor $B$.
>
> *(Montgomery DOE 9e, Ch. 6.2, pp. 235-244; Walpole 9e, Ch. 15.2, pp. 628-634)*

When $k$ is large (e.g., 6 or 7 factors), a full $2^k$ requires 64 or 128 runs. Engineers use **fractional factorial designs ($2^{k-p}$)** to screen main effects in a fraction of the runs by deliberately **confounding (aliasing)** high-order interactions (which are usually negligible) with lower-order terms.

![[eda-inf-07-anova-and-factorial-interaction.webp|480]]
*(a) One-way ANOVA data for four aluminum heat-treatment batches (Worked Example 10): large separation between batch means relative to tight within-batch scatter yields $F_0 = 27.91$; (b) $2^2$ factorial interaction plot for CNC surface roughness (Worked Example 11) showing non-parallel slopes ($AB = -0.30\ \mu\text{m}$).*

> [!example] Worked Example 10. One-way ANOVA for four aluminum heat-treatment batches
> Four heat-treatment schedules are evaluated on 6061 aluminum alloy using $n = 4$ tensile specimens per batch ($N = 16$). Tensile strengths (MPa) are:
> - Batch 1: `310, 316, 312, 314` ($\bar{y}_1 = 313.0$)
> - Batch 2: `322, 328, 325, 321` ($\bar{y}_2 = 324.0$)
> - Batch 3: `305, 309, 304, 310` ($\bar{y}_3 = 307.0$)
> - Batch 4: `318, 320, 315, 319` ($\bar{y}_4 = 318.0$)
>
> Test at $\alpha = 0.05$ whether mean tensile strength differs across batches, and compute Tukey's HSD ($q_{0.05,\, 4, 12} = 4.20$). *(Walpole 9e, Ch. 13.3 style)*
>
> **Basis.** $k = 4$, $n = 4$, $N = 16$, $\text{df}_{\text{tr}} = 3$, $\text{df}_{\text{err}} = 12$, $F_{0.05,\, 3, 12} = 3.4903$.
>
> **Step 1. Compute grand mean and sums of squares.**
> $$\bar{y}_{\cdot\cdot} = \frac{313.0 + 324.0 + 307.0 + 318.0}{4} = 315.50\ \text{MPa}$$
> $$\text{SSTR} = 4\left[(313.0 - 315.5)^2 + (324.0 - 315.5)^2 + (307.0 - 315.5)^2 + (318.0 - 315.5)^2\right]$$
> $$\text{SSTR} = 4(6.25 + 72.25 + 72.25 + 6.25) = 4(157.00) = 628.00\ \text{MPa}^2$$
> $$\text{SSE} = (9 + 9 + 1 + 1) + (4 + 16 + 1 + 9) + (4 + 4 + 9 + 9) + (0 + 4 + 9 + 1) = 20 + 30 + 26 + 14 = 90.00\ \text{MPa}^2$$
> $$\text{SST} = 628.00 + 90.00 = 718.00\ \text{MPa}^2$$
>
> **Step 2. Build the ANOVA table and compare $F_0$ with $F_{\text{crit}}$.**
> $$\text{MSTR} = \frac{628.00}{3} = 209.33\ \text{MPa}^2, \qquad \text{MSE} = \frac{90.00}{12} = 7.50\ \text{MPa}^2$$
> $$F_0 = \frac{209.33}{7.50} = 27.91 \gg F_{0.05,\, 3, 12} = 3.4903 \quad (p = 1.1 \times 10^{-5})$$
>
> **Step 3. Compute Tukey's HSD.**
> $$\text{HSD} = 4.20\sqrt{\frac{7.50}{4}} = 4.20(1.3693) = 5.75\ \text{MPa}$$
> Comparing pairwise mean gaps against $5.75\ \text{MPa}$: Batch 2 ($324.0$) is significantly stronger than Batch 4 ($318.0$, gap $6.0$), Batch 1 ($313.0$, gap $11.0$), and Batch 3 ($307.0$, gap $17.0$). Batch 1 vs. Batch 4 (gap $5.0 < 5.75$) is not significant.
>
> > [!success] Answer
> > $F_0 = \mathbf{27.91} > 3.49$ ($p = 1.1 \times 10^{-5}$); **reject $H_0$**. Tukey $\text{HSD} = \mathbf{5.75\ \text{MPa}}$ identifies Batch 2 as significantly stronger than all other schedules.

> [!example] Worked Example 11. $2^2$ factorial analysis of CNC surface roughness
> A $2^2$ factorial experiment with $n = 2$ replicates measures turned surface roughness $R_a$ ($\mu\text{m}$) as a function of Factor $A$ (cutting speed: $-1 = 120\ \text{m/min}$, $+1 = 200\ \text{m/min}$) and Factor $B$ (feed rate: $-1 = 0.10\ \text{mm/rev}$, $+1 = 0.25\ \text{mm/rev}$):
>
> | Run | $A$ (Speed) | $B$ (Feed) | $AB$ | Replicate 1 ($\mu\text{m}$) | Replicate 2 ($\mu\text{m}$) | Total | Mean ($\mu\text{m}$) |
> |---|---|---|---|---|---|---|---|
> | $(1)$ | $-1$ | $-1$ | $+1$ | 1.8 | 2.0 | 3.8 | 1.9 |
> | $a$ | $+1$ | $-1$ | $-1$ | 1.3 | 1.5 | 2.8 | 1.4 |
> | $b$ | $-1$ | $+1$ | $-1$ | 3.2 | 3.4 | 6.6 | 3.3 |
> | $ab$ | $+1$ | $+1$ | $+1$ | 2.1 | 2.3 | 4.4 | 2.2 |
>
> Compute main effects $A$ and $B$, interaction $AB$, sums of squares, and test significance at $\alpha = 0.05$ ($F_{0.05,\, 1, 4} = 7.7086$). *(Montgomery DOE 9e, Ch. 6.2 style)*
>
> **Basis.** $k = 2$, $n = 2$, $N = n 2^k = 8$, $\text{df}_{\text{err}} = 4(n - 1) = 4$.
>
> **Step 1. Compute contrasts and effects.**
> $$\text{Contrast}_A = -3.8 + 2.8 - 6.6 + 4.4 = -3.20\ \mu\text{m} \implies A = \frac{-3.20}{2(2)} = -0.80\ \mu\text{m}$$
> $$\text{Contrast}_B = -3.8 - 2.8 + 6.6 + 4.4 = +4.40\ \mu\text{m} \implies B = \frac{+4.40}{2(2)} = +1.10\ \mu\text{m}$$
> $$\text{Contrast}_{AB} = +3.8 - 2.8 - 6.6 + 4.4 = -1.20\ \mu\text{m} \implies AB = \frac{-1.20}{2(2)} = -0.30\ \mu\text{m}$$
>
> **Step 2. Compute sums of squares and pure error $\text{MSE}$.**
> $$\text{SS}_A = \frac{(-3.20)^2}{8} = 1.2800, \qquad \text{SS}_B = \frac{(4.40)^2}{8} = 2.4200, \qquad \text{SS}_{AB} = \frac{(-1.20)^2}{8} = 0.1800$$
> Each replicate pair differs by $0.2\ \mu\text{m}$ (deviations $\pm 0.1\ \mu\text{m}$ from its cell mean), so $\text{SSE} = 8(0.1)^2 = 0.0800$ and $\text{MSE} = 0.0800 / 4 = 0.0200$.
>
> **Step 3. Compute $F$-ratios (each effect has $\text{df} = 1$, so $\text{MS} = \text{SS}$).**
> $$F_A = \frac{1.2800}{0.0200} = 64.00, \qquad F_B = \frac{2.4200}{0.0200} = 121.00, \qquad F_{AB} = \frac{0.1800}{0.0200} = 9.00$$
> All three exceed $F_{0.05,\, 1, 4} = 7.7086$. Increasing cutting speed lowers roughness more strongly at high feed ($-1.1\ \mu\text{m}$) than at low feed ($-0.5\ \mu\text{m}$), which is the physical meaning of the negative interaction $AB = -0.30\ \mu\text{m}$.
>
> > [!success] Answer
> > Effects: $A = \mathbf{-0.80\ \mu\text{m}}$, $B = \mathbf{+1.10\ \mu\text{m}}$, $AB = \mathbf{-0.30\ \mu\text{m}}$. All three are significant ($F_A = \mathbf{64.0}$, $F_B = \mathbf{121.0}$, $F_{AB} = \mathbf{9.0} > 7.71$).

---

## 8. Statistical process control (SPC) and process capability

A control chart is a real-time sequence of hypothesis tests plotted over time. Every manufacturing process exhibits two kinds of variability *(Montgomery & Runger 7e, Ch. 16.1)*:
- **Common-cause (chance) variation:** Inherent background noise from machine vibration, slight material inhomogeneity, and ambient drift. A process with only common-cause variation is **in statistical control** (stable and predictable). Adjusting machine settings in response to common-cause noise (**tampering**) increases variance.
- **Special-cause (assignable) variation:** Specific disturbances such as a chipped cutting insert, a loose fixture, or an uncalibrated gauge. Control charts exist to flag special causes rapidly so operators intervene only when a real shift occurs.

### 8.1 Shewhart control charts (variables and attributes)

Shewhart charts place control limits at $\pm 3$ standard errors around the center line ($\text{CL}$). Under normality, the probability of a single false alarm outside $\pm 3\sigma$ is $0.0027$ (an average run length of $\text{ARL}_0 = 1/0.0027 \approx 370$ subgroups).

**Variables charts (continuous dimensions, subgroup size $n$):**
For small subgroups ($n \le 10$), monitor process centering with the **$\bar{X}$ chart** and process spread with the **$R$ (range) chart** (for $n > 10$, replace $R$ with the sample standard deviation **$s$ chart**):

$$\text{UCL}_{\bar{X}} = \bar{\bar{X}} + A_2 \bar{R}, \qquad \text{CL}_{\bar{X}} = \bar{\bar{X}}, \qquad \text{LCL}_{\bar{X}} = \bar{\bar{X}} - A_2 \bar{R}$$
$$\text{UCL}_R = D_4 \bar{R}, \qquad \text{CL}_R = \bar{R}, \qquad \text{LCL}_R = D_3 \bar{R}$$

**Always verify the $R$ chart first.** Because the $\bar{X}$ chart's limits depend on $\bar{R}$, an unstable $R$ chart invalidates the $\bar{X}$ limits.

| Subgroup Size $n$ | $A_2$ | $D_3$ | $D_4$ | $d_2$ |
|---|---|---|---|---|
| 2 | 1.880 | 0 | 3.267 | 1.128 |
| 3 | 1.023 | 0 | 2.574 | 1.693 |
| 4 | 0.729 | 0 | 2.282 | 2.059 |
| 5 | 0.577 | 0 | 2.114 | 2.326 |
| 6 | 0.483 | 0 | 2.004 | 2.534 |
| 8 | 0.373 | 0.136 | 1.864 | 2.847 |
| 10 | 0.308 | 0.223 | 1.777 | 3.078 |

**Attributes charts (pass/fail or defect counts):**
- **$p$-chart** (fraction defective in sample size $n$, binomial basis): $\text{CL} = \bar{p}$, $\text{UCL/LCL} = \bar{p} \pm 3\sqrt{\bar{p}(1 - \bar{p})/n}$ (clamp LCL at $0$ if negative).
- **$c$-chart** (count of defects per single inspection unit, Poisson basis): $\text{CL} = \bar{c}$, $\text{UCL/LCL} = \bar{c} \pm 3\sqrt{\bar{c}}$ (clamp LCL at $0$ if negative).

**Standard out-of-control signals (Western Electric / Nelson rules):** (1) any single point outside $\text{UCL}$ or $\text{LCL}$; (2) 7 or 8 consecutive points on the same side of $\text{CL}$; (3) 6 consecutive points steadily increasing or decreasing; (4) 2 out of 3 consecutive points beyond $\pm 2\sigma$.

### 8.2 Process capability indices ($C_p$ and $C_{pk}$)

Statistical control means the process is **consistent**, not necessarily that parts meet blueprint tolerances ($\text{LSL}$ to $\text{USL}$). Once a process is in statistical control and approximately normal, estimate the short-term individual-part standard deviation from $\bar{R}$:

$$\hat{\sigma} = \frac{\bar{R}}{d_2}$$

> [!info] Process capability indices $C_p$ and $C_{pk}$
> **Potential capability ($C_p$)** compares the engineering tolerance width against the natural $6\hat{\sigma}$ process spread, ignoring where the process is centered:
> $$C_p = \frac{\text{USL} - \text{LSL}}{6\hat{\sigma}}$$
>
> **Actual capability ($C_{pk}$)** accounts for off-center drift by measuring the distance from $\bar{\bar{X}}$ to the **nearest** specification limit:
> $$C_{pk} = \min\!\left(\frac{\text{USL} - \bar{\bar{X}}}{3\hat{\sigma}},\;\; \frac{\bar{\bar{X}} - \text{LSL}}{3\hat{\sigma}}\right)$$
>
> Always $C_{pk} \le C_p$, with equality if and only if $\bar{\bar{X}} = (\text{USL} + \text{LSL})/2$.
>
> *(Montgomery & Runger 7e, Ch. 16.5, pp. 641-646)*

> [!tip] Quick fact
> **Capability benchmarks and control vs. spec limits.** $C_p = 1.00$ means the $6\sigma$ spread barely fills the tolerance ($\approx 2700\ \text{ppm}$ defective if centered). Industry requires **$C_{pk} \ge 1.33$** ($4\sigma$ margin, $\approx 63\ \text{ppm}$) for standard processes, **$C_{pk} \ge 1.67$** for safety-critical parts, and **$C_p = 2.0,\; C_{pk} \ge 1.5$** for Six Sigma ($3.4\ \text{DPMO}$ allowing a $1.5\sigma$ mean drift). **Never plot LSL/USL on an $\bar{X}$ chart**: spec limits apply to individual parts ($\sigma$), whereas $\bar{X}$ control limits apply to subgroup averages ($\sigma/\sqrt{n}$).

![[eda-inf-08-spc-xbar-r-and-capability.webp|480]]
*(a) Shewhart $\bar{X}$ chart ($n=5$) from Worked Example 12 flagging a special-cause excursion at subgroup 16; (b) individual shaft diameter distribution against LSL and USL showing $C_p = 1.66$ vs. off-center $C_{pk} = 1.44$.*

> [!example] Worked Example 12. $\bar{X}$ and $R$ control limits and process capability for ground shafts
> A cylindrical grinder produces shafts to specification $50.000 \pm 0.030\ \text{mm}$ ($\text{LSL} = 49.970\ \text{mm}$, $\text{USL} = 50.030\ \text{mm}$). Twenty in-control subgroups of size $n = 5$ yield $\bar{\bar{X}} = 50.004\ \text{mm}$ and $\bar{R} = 0.0140\ \text{mm}$.
> Find: (a) the $\bar{X}$ and $R$ chart control limits; (b) $\hat{\sigma}$, $C_p$, and $C_{pk}$; and (c) whether the process satisfies a customer requirement of $C_{pk} \ge 1.33$. *(Montgomery & Runger 7e, Ch. 16.2 and 16.5 style)*
>
> **Basis.** $n = 5$: $A_2 = 0.577$, $D_3 = 0$, $D_4 = 2.114$, $d_2 = 2.326$. Process is in statistical control and normal.
>
> **Step 1. Compute $\bar{X}$ and $R$ chart limits.**
> $$\text{UCL}_{\bar{X}} = 50.004 + (0.577)(0.0140) = 50.004 + 0.00808 = 50.0121\ \text{mm}$$
> $$\text{LCL}_{\bar{X}} = 50.004 - 0.00808 = 49.9959\ \text{mm}$$
> $$\text{UCL}_R = (2.114)(0.0140) = 0.0296\ \text{mm}, \qquad \text{LCL}_R = (0)(0.0140) = 0\ \text{mm}$$
>
> **Step 2. Estimate individual-part standard deviation $\hat{\sigma}$.**
> $$\hat{\sigma} = \frac{\bar{R}}{d_2} = \frac{0.0140\ \text{mm}}{2.326} = 0.006019\ \text{mm}$$
>
> **Step 3. Compute $C_p$ and $C_{pk}$.**
> $$C_p = \frac{50.030 - 49.970}{6(0.006019)} = \frac{0.060}{0.03611} = 1.661$$
> $$C_{pu} = \frac{50.030 - 50.004}{3(0.006019)} = \frac{0.026}{0.01806} = 1.440$$
> $$C_{pl} = \frac{50.004 - 49.970}{3(0.006019)} = \frac{0.034}{0.01806} = 1.883$$
> $$C_{pk} = \min(1.440,\; 1.883) = 1.440$$
>
> **Step 4. Evaluate against customer target.**
> Since $C_{pk} = 1.440 \ge 1.33$, the process is capable (expected defect rate $\approx 7.8\ \text{ppm}$). Re-centering the grinder mean from $50.004\ \text{mm}$ down to $50.000\ \text{mm}$ would raise $C_{pk}$ up to $C_p = 1.661$ without any hardware change.
>
> > [!success] Answer
> > (a) $\bar{X}$ chart: $\text{LCL} = \mathbf{49.9959}$, $\text{CL} = 50.0040$, $\text{UCL} = \mathbf{50.0121\ \text{mm}}$; $R$ chart: $\text{LCL} = \mathbf{0}$, $\text{CL} = 0.0140$, $\text{UCL} = \mathbf{0.0296\ \text{mm}}$.
> > (b) $\hat{\sigma} = \mathbf{0.00602\ \text{mm}}$, $C_p = \mathbf{1.661}$, $C_{pk} = \mathbf{1.440}$.
> > (c) **Capable** ($1.440 \ge 1.33$); re-centering to $50.000\ \text{mm}$ lifts $C_{pk}$ to $1.661$.

---

## 9. Self-checks

> [!question]- 1. A tensile test has standard error $\sigma_{\bar{X}} = 4.0\ \text{MPa}$ with $n = 25$ bars. How many total bars are needed to cut the standard error to $1.0\ \text{MPa}$?
> > [!success]- Answer
> > Since $\sigma_{\bar{X}} = \sigma/\sqrt{n}$, reducing the standard error by a factor of $4$ requires $4^2 = 16$ times as many specimens: $n_{\text{new}} = 16 \times 25 = \mathbf{400}$ bars.

> [!question]- 2. A lab reports a 95% confidence interval for mean bolt preload as $[48.2,\; 51.8]\ \text{kN}$. Is it correct to say "there is a 95% probability that the true mean $\mu$ lies between $48.2$ and $51.8\ \text{kN}$"?
> > [!success]- Answer
> > **No.** Once computed, $[48.2,\; 51.8]\ \text{kN}$ is fixed and $\mu$ is a fixed constant, so $\mu$ is either inside or outside the interval. The 95% refers to the long-run capture rate of the interval-construction procedure across repeated random samples.

> [!question]- 3. An engineer tests $H_0: \mu = 100$ vs. $H_1: \mu \ne 100$ at $\alpha = 0.05$ and gets $p = 0.032$. What happens to the decision if $\alpha$ is tightened to $0.01$? What happens to Type II error $\beta$?
> > [!success]- Answer
> > At $\alpha = 0.05$, $p = 0.032 \le 0.05$ so you **reject $H_0$**. At $\alpha = 0.01$, $p = 0.032 > 0.01$ so you **fail to reject $H_0$**. Tightening $\alpha$ for a fixed $n$ shrinks the rejection region and **increases $\beta$** (reduces power).

> [!question]- 4. A goodness-of-fit test checks whether hourly machine stoppages follow a Poisson distribution across $k = 6$ count bins, using the sample mean $\bar{x}$ to estimate $\lambda$. What are the degrees of freedom $\nu$?
> > [!success]- Answer
> > One parameter ($\lambda$) was estimated from the sample ($m = 1$), so $\nu = k - 1 - m = 6 - 1 - 1 = \mathbf{4}$.

> [!question]- 5. In simple linear regression, why is the 95% prediction interval at $x_0$ always wider than the 95% confidence interval for the mean response at the same $x_0$, even as $n \to \infty$?
> > [!success]- Answer
> > As $n \to \infty$, the CI half-width shrinks toward $0$ because the true line $\beta_0 + \beta_1 x_0$ is pinned down precisely. The PI half-width approaches $\pm z_{\alpha/2}\sigma$ because of the extra "$1 +$" term inside the radical, which accounts for the irreducible scatter $\varepsilon_0$ of a single future observation around the line.

> [!question]- 6. A multiple regression model with $n = 25$ observations and $k = 4$ predictors has $R^2 = 0.92$ and global $F_0 = 57.5$ ($p < 0.0001$), yet none of the four individual partial $t$-tests is significant at $\alpha = 0.05$. What is the most likely diagnosis?
> > [!success]- Answer
> > **Severe multicollinearity** among the predictors ($\text{VIF}_j > 10$). The predictors jointly explain $92\%$ of the variance in $y$, but because they overlap heavily, no single predictor shows unique explanatory power when the others are held fixed.

> [!question]- 7. In a $2^2$ factorial experiment, two parallel lines on the interaction plot are separated vertically by $1.5$ units. What does this imply about the interaction effect $AB$?
> > [!success]- Answer
> > **$AB \approx 0$ (no interaction).** Parallel lines mean that changing Factor $A$ from $-1$ to $+1$ shifts the response by the exact same amount regardless of whether Factor $B$ is at $-1$ or $+1$, so main effects can be interpreted directly.

> [!question]- 8. A CNC grinding process has $C_p = 1.80$ and $C_{pk} = 0.85$ while in statistical control. Is the process producing scrap, and what is the fastest engineering fix?
> > [!success]- Answer
> > **Yes, it is producing scrap** because $C_{pk} = 0.85 < 1.00$. However, $C_p = 1.80$ shows the machine's inherent spread is very tight; the fault is purely an **off-center mean**. Re-centering the tool offset toward the midpoint $(\text{USL} + \text{LSL})/2$ immediately brings $C_{pk}$ toward $1.80$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Confidence Interval & Sample Size Sizing
- **Spot it:** Keywords "95% confidence interval", "within $\pm E$", "how many samples / observations are needed", given $\bar{x}$, $s$ (or $\sigma$), $n$, or $\hat{p}$.
- **3-Minute Steps:**
  1. Check whether $\sigma$ is known ($z_{\alpha/2}$) or unknown ($t_{\alpha/2,\, n-1}$); for proportions use $z_{\alpha/2}$.
  2. For CI: compute $\text{SE}$ ($\sigma/\sqrt{n}$, $s/\sqrt{n}$, or $\sqrt{\hat{p}(1-\hat{p})/n}$), multiply by critical value, add/subtract from point estimate.
  3. For sample size: plug into $n = (z_{\alpha/2}\sigma/E)^2$ or $n = z_{\alpha/2}^2\hat{p}(1-\hat{p})/E^2$ (use $\hat{p}=0.5$ if unstated) and **round up**.
- **Traps & conventions:** Using $z$ instead of $t$ when $\sigma$ is unknown and $n < 30$; rounding $n$ down instead of up; forgetting $\alpha/2$ for two-sided CIs ($1.96$ for 95%, $2.576$ for 99%).
- **Sanity check:** A 99% CI must be wider than a 95% CI; sample size $n$ must be a positive integer strictly $\ge$ the raw decimal value.

### Pattern 2: One-Sample & Paired Hypothesis Tests
- **Spot it:** Keywords "test the claim", "significantly greater/less/different", "at $\alpha = 0.05$", "before and after on the same units".
- **3-Minute Steps:**
  1. Write $H_1$ first from the wording ($<, >, \ne$) to lock the tail(s).
  2. If data are paired, compute $d_i = x_{1i} - x_{2i}$ first and run a one-sample $t$-test on $d_i$.
  3. Compute $t_0$ or $z_0 = (\text{stat} - \text{null})/\text{SE}$, compare $|t_0|$ vs. $t_{\text{crit}}$ (or $p$ vs. $\alpha$), and state reject / fail to reject.
- **Traps & conventions:** Using $\alpha/2$ on a one-tailed test; using $\hat{p}$ instead of $p_0$ in the denominator of a one-sample proportion test $\sqrt{p_0(1-p_0)/n}$.
- **Sanity check:** If the sample mean lies on the opposite side of $\mu_0$ from a one-tailed $H_1$, $p > 0.50$ and you immediately fail to reject $H_0$.

### Pattern 3: Chi-Square Goodness-of-Fit & Contingency Tables
- **Spot it:** Observed count table, "test whether independent", "follows a uniform/Poisson distribution".
- **3-Minute Steps:**
  1. Compute expected counts $E_i$ (or $E_{ij} = R_i C_j / N$); verify $\sum E = \sum O = N$.
  2. Sum $(O - E)^2 / E$ over all cells.
  3. Compute $\nu = k - 1 - m$ (GOF) or $\nu = (r-1)(c-1)$ (contingency) and compare $\chi^2_0$ to upper-tail $\chi^2_{\alpha,\, \nu}$.
- **Traps & conventions:** Entering percentages instead of counts; forgetting to subtract $m$ estimated parameters in GOF; doing a two-tailed check on $\chi^2$ (GOF/independence are always right-tailed).
- **Sanity check:** $\chi^2_0 \ge 0$ always; if $O = E$ everywhere, $\chi^2_0 = 0$.

### Pattern 4: Simple Linear Regression (OLS, $R^2$, Prediction)
- **Spot it:** Paired $(x_i, y_i)$ table, "least-squares line", "predict $y$ at $x_0$", "fraction of variance explained".
- **3-Minute Steps:**
  1. Enter $(x_i, y_i)$ in calculator `STAT` mode (`A + Bx`) to read $b_0$, $b_1$, $r$ directly, or compute $S_{xx}$, $S_{xy}$, $b_1 = S_{xy}/S_{xx}$, $b_0 = \bar{y} - b_1 \bar{x}$.
  2. Get $R^2 = r^2$ and $\text{SSE} = S_{yy} - b_1 S_{xy}$; compute $s_e = \sqrt{\text{SSE}/(n-2)}$.
  3. Predict $\hat{y}_0 = b_0 + b_1 x_0$; attach CI ($\sqrt{1/n + \dots}$) or PI ($\sqrt{1 + 1/n + \dots}$) if requested.
- **Traps & conventions:** Swapping $x$ and $y$ (OLS is not symmetric); dividing $\text{SSE}$ by $n - 1$ instead of $n - 2$; confusing $r$ with $R^2$.
- **Sanity check:** Check that $b_0 + b_1\bar{x} = \bar{y}$ exactly, and $b_1$ has the same sign as $r$.

### Pattern 5: ANOVA Table Completion & $2^2$ Factorial Effects
- **Spot it:** Partially filled ANOVA table (`SS`, `df`, `MS`, `F`), comparing 3+ group means, or $2^2$ coded $(-1, +1)$ run table.
- **3-Minute Steps:**
  1. Fill additive identities: $\text{df}_{\text{tot}} = \text{df}_{\text{tr}} + \text{df}_{\text{err}}$ and $\text{SST} = \text{SSTR} + \text{SSE}$.
  2. Divide each $\text{SS}$ by its $\text{df}$ to get $\text{MS}$, then $F_0 = \text{MSTR}/\text{MSE}$.
  3. For $2^k$ DOE: compute $\text{Contrast}$ from sign column, then $\text{Effect} = \text{Contrast}/(n 2^{k-1})$ and $\text{SS} = \text{Contrast}^2/(n 2^k)$.
- **Traps & conventions:** Dividing $\text{SSE}$ by $N - 1$ instead of $N - k$; forgetting to multiply by replicates $n$ in the $2^k$ denominator.
- **Sanity check:** $F_0$ is always nonnegative; for $2^k$ designs, $\text{SS}_A + \text{SS}_B + \text{SS}_{AB} + \text{SSE} = \text{SST}$.

### Pattern 6: SPC Control Limits & Process Capability ($C_p$, $C_{pk}$)
- **Spot it:** Given $\bar{\bar{X}}$, $\bar{R}$, subgroup size $n$, constants $A_2, D_3, D_4, d_2$, and blueprint limits $\text{LSL}/\text{USL}$.
- **3-Minute Steps:**
  1. $\bar{X}$ limits: $\bar{\bar{X}} \pm A_2 \bar{R}$. $R$ limits: $D_3 \bar{R}$ and $D_4 \bar{R}$.
  2. Estimate individual $\hat{\sigma} = \bar{R}/d_2$.
  3. Compute $C_p = (\text{USL} - \text{LSL})/(6\hat{\sigma})$ and $C_{pk} = \min\big((\text{USL}-\bar{\bar{X}})/(3\hat{\sigma}),\; (\bar{\bar{X}}-\text{LSL})/(3\hat{\sigma})\big)$.
- **Traps & conventions:** Using $\bar{R}$ directly as $\hat{\sigma}$ without dividing by $d_2$; dividing $C_p$ by $3\hat{\sigma}$ or $C_{pk}$ by $6\hat{\sigma}$; comparing subgroup means to $\text{LSL}/\text{USL}$.
- **Sanity check:** Always $C_{pk} \le C_p$; if $\bar{\bar{X}}$ is outside $[\text{LSL}, \text{USL}]$, $C_{pk}$ turns negative.

---

## Appendix A. Formula sheet

### Sampling Distributions & Confidence Intervals

| Quantity | Formula | Notes |
|---|---|---|
| Standard Error of $\bar{X}$ | $\sigma_{\bar{X}} = \frac{\sigma}{\sqrt{n}}$ | Multiply by $\sqrt{\frac{N-n}{N-1}}$ if $n/N > 0.05$ |
| $Z$ and $t$ Pivots | $Z = \frac{\bar{X}-\mu}{\sigma/\sqrt{n}}$, $T = \frac{\bar{X}-\mu}{S/\sqrt{n}}$ | $T \sim t_{n-1}$ |
| $\chi^2$ and $F$ Pivots | $\chi^2 = \frac{(n-1)S^2}{\sigma^2}$, $F = \frac{S_1^2/\sigma_1^2}{S_2^2/\sigma_2^2}$ | $\nu = n-1$; $\nu_1=n_1-1, \nu_2=n_2-1$ |
| CI for $\mu$ ($\sigma$ known / unknown) | $\bar{x} \pm z_{\alpha/2}\frac{\sigma}{\sqrt{n}}$ / $\bar{x} \pm t_{\alpha/2,\, n-1}\frac{s}{\sqrt{n}}$ | Symmetric around $\bar{x}$ |
| CI for Proportion $p$ | $\hat{p} \pm z_{\alpha/2}\sqrt{\frac{\hat{p}(1-\hat{p})}{n}}$ | Requires $n\hat{p} \ge 5, n(1-\hat{p}) \ge 5$ |
| CI for Variance $\sigma^2$ | $\left[\frac{(n-1)s^2}{\chi^2_{\alpha/2,\, n-1}},\; \frac{(n-1)s^2}{\chi^2_{1-\alpha/2,\, n-1}}\right]$ | Asymmetric; larger $\chi^2$ in lower bound |
| Sample Size ($E$ on $\mu$ / $p$) | $n = \left\lceil\left(\frac{z_{\alpha/2}\sigma}{E}\right)^2\right\rceil$ / $n = \left\lceil\frac{z_{\alpha/2}^2\hat{p}(1-\hat{p})}{E^2}\right\rceil$ | Use $\hat{p}=0.5$ if unknown; round UP |

### Hypothesis Testing, Categorical & Nonparametric Tests

| Quantity | Formula | Notes |
|---|---|---|
| One-Sample Proportion $z$-Test | $z_0 = \frac{\hat{p} - p_0}{\sqrt{p_0(1-p_0)/n}}$ | Uses $p_0$ in denominator |
| Pooled Variance $s_p^2$ | $s_p^2 = \frac{(n_1-1)s_1^2 + (n_2-1)s_2^2}{n_1 + n_2 - 2}$ | Equal-variance two-sample $t$-test |
| Paired $t$-Statistic | $t_0 = \frac{\bar{d} - \Delta_0}{s_d/\sqrt{n}}$ | $\nu = n - 1$ pairs |
| Pearson $\chi^2$ Statistic | $\chi^2_0 = \sum \frac{(O - E)^2}{E}$ | GOF: $\nu=k-1-m$; Contingency: $\nu=(r-1)(c-1)$ |
| Contingency Expected Count | $E_{ij} = \frac{R_i C_j}{N}$ | Require $E_{ij} \ge 5$ |
| Wilcoxon Signed-Rank Checksum | $W^+ + W^- = \frac{n(n+1)}{2}$ | Reject if $W \le W_{\text{crit}}$ |

### Regression, ANOVA & Factorial DOE

| Quantity | Formula | Notes |
|---|---|---|
| OLS Slope & Intercept | $b_1 = \frac{S_{xy}}{S_{xx}}$, $b_0 = \bar{y} - b_1\bar{x}$ | Passes through $(\bar{x}, \bar{y})$ |
| Sums of Squares (Regression) | $\text{SST} = \text{SSR} + \text{SSE}$, $\text{SSR} = b_1 S_{xy}$ | $R^2 = \text{SSR}/\text{SST} = r^2$ (simple) |
| Standard Error of Estimate | $s_e = \sqrt{\frac{\text{SSE}}{n - k - 1}}$ | $k = 1$ for simple linear regression |
| Slope Test Statistic | $t_0 = \frac{b_1}{s_e/\sqrt{S_{xx}}}$ | $\nu = n - 2$ |
| CI for $E[Y\mid x_0]$ vs. PI for $Y_0$ | $\hat{y}_0 \pm t_{\alpha/2,\, n-2}s_e\sqrt{\frac{1}{n} + \frac{(x_0-\bar{x})^2}{S_{xx}}}$ (CI); add $1+$ inside radical for PI | PI always wider than CI |
| Adjusted $R^2$ & VIF | $R^2_{\text{adj}} = 1 - (1-R^2)\frac{n-1}{n-k-1}$; $\text{VIF}_j = \frac{1}{1-R_j^2}$ | $\text{VIF} > 10$ signals severe collinearity |
| One-Way ANOVA $F$-Ratio | $F_0 = \frac{\text{MSTR}}{\text{MSE}} = \frac{\text{SSTR}/(k-1)}{\text{SSE}/(N-k)}$ | Right-tailed $F_{k-1,\, N-k}$ |
| Tukey HSD | $\text{HSD} = q_{\alpha,\, k,\, N-k}\sqrt{\frac{\text{MSE}}{n}}$ | Balanced post-hoc pairwise threshold |
| $2^k$ Factorial Effect & SS | $\text{Effect} = \frac{\text{Contrast}}{n 2^{k-1}}$, $\text{SS} = \frac{\text{Contrast}^2}{n 2^k}$ | Each effect has $\text{df} = 1$ |

### Statistical Process Control (SPC) & Process Capability

| Quantity | Formula | Notes |
|---|---|---|
| $\bar{X}$ Chart Control Limits | $\text{CL} = \bar{\bar{X}}$, $\text{UCL/LCL} = \bar{\bar{X}} \pm A_2 \bar{R}$ | Check $R$ chart first |
| $R$ Chart Control Limits | $\text{CL} = \bar{R}$, $\text{UCL} = D_4 \bar{R}$, $\text{LCL} = D_3 \bar{R}$ | $D_3 = 0$ for $n \le 6$ |
| $p$-Chart & $c$-Chart Limits | $\bar{p} \pm 3\sqrt{\frac{\bar{p}(1-\bar{p})}{n}}$; $\bar{c} \pm 3\sqrt{\bar{c}}$ | Clamp LCL to $0$ if negative |
| Estimated Short-Term $\hat{\sigma}$ | $\hat{\sigma} = \frac{\bar{R}}{d_2}$ | Valid only in statistical control |
| Process Capability $C_p$ & $C_{pk}$ | $C_p = \frac{\text{USL}-\text{LSL}}{6\hat{\sigma}}$; $C_{pk} = \min\!\left(\frac{\text{USL}-\bar{\bar{X}}}{3\hat{\sigma}}, \frac{\bar{\bar{X}}-\text{LSL}}{3\hat{\sigma}}\right)$ | Target $C_{pk} \ge 1.33$ (4-sigma) |

### Compact standard normal critical values

| Confidence Level ($1-\alpha$) | Two-Tailed $z_{\alpha/2}$ | One-Tailed $z_{\alpha}$ |
|---|---|---|
| 90% ($\alpha = 0.10$) | 1.6449 | 1.2816 |
| 95% ($\alpha = 0.05$) | 1.9600 | 1.6449 |
| 99% ($\alpha = 0.01$) | 2.5758 | 2.3263 |

---

## Appendix B. Board traps

1. **Forgetting $\sqrt{n}$ in the standard error.** Computing $z = (\bar{x} - \mu)/\sigma$ instead of $(\bar{x} - \mu)/(\sigma/\sqrt{n})$ tests an individual observation rather than a sample mean.
2. **Rounding sample size $n$ down.** If the formula gives $n = 61.1$, using $n = 61$ violates the target margin of error $E$; always take the ceiling ($n = 62$).
3. **Inverting the $\chi^2$ variance CI bounds.** Putting $\chi^2_{1-\alpha/2}$ in the lower bound and $\chi^2_{\alpha/2}$ in the upper bound flips the interval because $\chi^2$ sits in the denominator.
4. **Misinterpreting the $p$-value as $P(H_0 \text{ is true})$.** The $p$-value is $P(\text{data as extreme or more} \mid H_0 \text{ true})$; failing to reject $H_0$ never "proves" $H_0$ is true.
5. **Using $\hat{p}$ instead of $p_0$ in a one-sample proportion test.** Confidence intervals use $\hat{p}(1-\hat{p})$ because $p$ is unknown; hypothesis tests assume $H_0: p = p_0$ and therefore use $p_0(1-p_0)$.
6. **Ignoring pairing on before/after or matched-unit data.** Running an independent two-sample $t$-test on paired measurements throws away blocking and drastically reduces power.
7. **Feeding percentages into Pearson's $\chi^2$ formula.** $\sum (O - E)^2/E$ scales linearly with sample size $N$; substituting percentages instead of raw counts gives a meaningless test statistic.
8. **Confusing confidence intervals and prediction intervals in regression.** A CI bounds the average response $E[Y\mid x_0]$; a PI bounds a single future measurement $Y_0$ and must include the extra "$1 +$" under the square root.
9. **Picking the equation with the highest raw $R^2$.** Raw $R^2$ rises whenever any predictor is added; compare competing multiple regression equations using $R^2_{\text{adj}}$ and residual plots.
10. **Running multiple pairwise $t$-tests instead of ANOVA.** Performing $m$ tests at $\alpha = 0.05$ inflates the familywise false-alarm rate to $1 - (1-\alpha)^m$.
11. **Plotting specification limits ($\text{LSL}, \text{USL}$) on an $\bar{X}$ control chart.** Control limits belong to subgroup averages ($\pm 3\sigma/\sqrt{n}$), while specification limits govern individual parts ($\sigma$).
12. **Computing $C_p$ or $C_{pk}$ on an out-of-control process.** Capability indices assume a stable mean and constant $\sigma$; if the $R$ or $\bar{X}$ chart is out of control, $\hat{\sigma} = \bar{R}/d_2$ is invalid.

---

## Appendix C. Source index

### Source mapping

| Source | Chapters / Sections | Where it landed |
|---|---|---|
| Walpole, Myers, Myers & Ye, *Probability & Statistics for Engineers & Scientists*, 9th ed. | Ch. 8 (Sampling distributions: CLT, $t$, $\chi^2$, $F$) | Section 1, Worked Example 1 |
| Walpole et al., 9th ed. | Ch. 9 (One- and two-sample estimation, sample size) | Section 2, Worked Examples 2 and 3 |
| Walpole et al., 9th ed. | Ch. 10 (Hypothesis testing, $\alpha/\beta$, parametric tests, $\chi^2$ GOF & contingency) | Sections 3 and 4, Worked Examples 4, 5, and 6 |
| Walpole et al., 9th ed. | Ch. 11 and 12 (Simple and multiple linear regression) | Sections 5 and 6, Worked Examples 8 and 9 |
| Walpole et al., 9th ed. | Ch. 13, 15, and 16 (ANOVA, $2^k$ factorials, nonparametric tests) | Sections 4.2 and 7, Worked Examples 7, 10, and 11 |
| Montgomery & Runger, *Applied Statistics and Probability for Engineers*, 7th ed. | Ch. 7 to 16 (Point estimation, CIs, tests, regression, ANOVA, nonparametrics, SPC & capability) | Sections 1 to 8, Worked Examples 1 to 12 |
| Montgomery, *Design and Analysis of Experiments*, 9th ed. | Ch. 1, 3, and 6 (DOE principles, one-way ANOVA, $2^k$ factorials) | Section 7, Worked Examples 10 and 11 |
| CHED CMO No. 97, Series of 2017 | BSME *Engineering Data Analysis* course syllabus | Course scope alignment across Sections 1 to 8 |

### Figure specifications (`Images/`)

| Figure | Filename (`.webp`) | Section | Description & Data Basis |
|---|---|---|---|
| Fig. 1 | `eda-inf-01-sampling-and-t-distributions.webp` | Section 1.2 | Two-panel plot: (a) CLT convergence of $\bar{X}$ from $\text{Exp}(1)$ at $n=5, 30$; (b) Student's $t$ ($\nu=2,5,30$) vs. $N(0,1)$. |
| Fig. 2 | `eda-inf-02-confidence-interval-coverage.webp` | Section 2.1 | Two-panel plot: (a) 20 repeated 95% $t$-CIs around $\mu=25.00\ \text{mm}$; (b) asymmetric $\chi^2_9$ critical values ($2.70$, $19.02$). |
| Fig. 3 | `eda-inf-03-hypothesis-errors-and-power.webp` | Section 3.1 | Overlapping $H_0$ ($\mu=4.50$) and $H_1$ ($\mu_1=4.35$) sampling distributions showing $\alpha=0.05$, $\beta=0.196$, and power $0.804$ (Worked Ex. 4B). |
| Fig. 4 | `eda-inf-04-chi-square-gof-and-contingency.webp` | Section 4.1 | Two-panel plot: (a) $\chi^2$ densities ($\nu=2,4,8$) with $\alpha=0.05$ cutoff and $\chi^2_0=9.321$; (b) observed vs. expected assembly defects by shift (Worked Ex. 6). |
| Fig. 5 | `eda-inf-05-simple-linear-regression.webp` | Section 5.3 | Two-panel plot: (a) OLS line with 95% CI and 95% PI bands; (b) residual stem plot confirming linearity (Worked Ex. 8). |
| Fig. 6 | `eda-inf-06-multiple-regression-diagnostics.webp` | Section 6.2 | Two-panel plot: (a) $R^2$ vs. $R^2_{\text{adj}}$ as noise predictors are added; (b) $\text{VIF}_j = 1/(1-R_j^2)$ curve with $\text{VIF}=5$ and $10$ thresholds. |
| Fig. 7 | `eda-inf-07-anova-and-factorial-interaction.webp` | Section 7.2 | Two-panel plot: (a) One-way ANOVA batch spread around grand mean $315.5\ \text{MPa}$ (Worked Ex. 10); (b) $2^2$ factorial interaction plot for $R_a$ (Worked Ex. 11). |
| Fig. 8 | `eda-inf-08-spc-xbar-r-and-capability.webp` | Section 8.2 | Two-panel plot: (a) Shewhart $\bar{X}$ chart ($n=5$) flagging one out-of-control signal; (b) individual diameter distribution vs. LSL/USL ($C_p=1.66, C_{pk}=1.44$, Worked Ex. 12). |
