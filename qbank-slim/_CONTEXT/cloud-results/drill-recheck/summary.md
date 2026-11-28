# Drill Recheck Summary (2026-11-26)

Second independent check of all **219** drill problems in `QBank App/drillbank/units-*.json` and `md1-*.json` (**208 generated**, **11 fixed**), run across `page-1` through `page-4` per `BRIEF.md`.

## Overall result
- **Problems checked:** 219 (58 + 58 + 52 + 51)
- **Arithmetic & formula mismatches:** **0** — every item's 3 seeded draws matched independent first-principles Python (`page-*/calc.py`) within tolerance (default 1% relative), and every worked line matched.
- **OK:** 203
- **Problems flagged:** 16 (8 variable-range / physics / geometry guards, 8 low-variety `distinct300 < 10`)

## 8 range, physics, or geometry issues
1. `units-gc|d4` (page-1): `vars` allows `F < W*(sin(th) + mu*cos(th))`, producing negative net force and negative acceleration on an upward incline. Fix: `W` `[100, 200, step 20]`, `F` `[200, 500, step 25]`.
2. `units-machine-design|e4` (page-1): `vars` allows unrealistic bolt preload exceeding Grade 8 proof strength (up to 211 ksi at `d=0.5 in, F=30000 lbf`). Fix: `d` `[0.75, 0.875, 1.0, 1.125, 1.25, 1.5]`, `F` `[4000, 25000, step 1000]`.
3. `units-machine-design|x1` (page-2): key width `w` (up to `0.5 in`) can exceed half the shaft diameter `d` (e.g. `d = 0.612 in` with `w = 0.5 in`). Fix: add `"ensure": ["w <= d/3"]` (or `["w < 0.35*d"]`).
4. `md1-fasteners|e4` (page-3): missing joint-separation guard (Draw 0 has `P = 27.76 kN < P2 = 29 kN`). Fix: add `"ensure": ["P1 > km/(kb+km)*P2"]`.
5. `md1-fasteners|FA5` (page-3): missing joint-separation guard (Draw 0 has `P = 27.80 kN < P2 = 29 kN`). Fix: add `"ensure": ["P1 > km/(1+km)*P2"]`.
6. `md1-power-screws|x1` (page-4): when `d=30, p=10, mu=0.12`, `tan(alpha) = 0.1273 > mu` gives negative lowering torque `Tl = -3.13 N*m` (not self-locking), contradicting the hardcoded `work` text. Fix: raise `vars.d.min` from `30` to `35`.
7. `md1-springs|e6` (page-4): small `Lf` with large `d, n` gives `Ls > Lf` and `p < d` (impossible spring geometry). Fix: raise `vars.Lf.min` from `60` to `100`.
8. `md1-tolerances|d2` (page-4): smallest gap `mn = g - ts - ta - tb - tc` can be negative (down to `-0.04 mm`). Fix: change `vars.g.pick` from `[0.3, 0.4, 0.5, 0.6]` to `[0.4, 0.5, 0.6, 0.7]`.

## 8 low-variety items (`distinct300 < 10`)
- `units-dimensions|d2` (`5`): replace `vars.c` 5-item pick with `{"min": 1.1, "max": 2.8, "step": 0.05}`.
- `units-temperature|e4` (`5`): expand `k` pick list or use `{"min": 2, "max": 8, "step": 0.5}`.
- `units-temperature|e5` (`5`): expand `tk` pick list or use `{"min": 4, "max": 120, "step": 2}`.
- `units-thermal|e2` (`7`): expand `M` pick list or use `{"min": 4, "max": 64, "step": 2}`.
- `units-thermal|e5` (`5`): replace 5-item lookup index `i` with continuous `cp` and `R` ranges (with `ensure` for `cp > R/778.17` and `1.1 <= k <= 1.67`).
- `md1-fasteners|FA2` (`4`): expand `d` pick list to `[10, 12, 14, 16, 18, 20, 22, 24, 27, 30, 33, 36]`.
- `md1-keys|KE6` (`9`): use `P` `[20, 80, step 5]` and `N` `[200, 600, step 50]`.
- `md1-shafts|e6` (`6`): change `vars.k` from 6-item pick to `{"min": 0.3, "max": 0.85, "step": 0.05}`.

## Next
- Apply the 16 `drillbank/*.json` range/guard fixes if John approves, then run `test-logic.js` and `test-ui.js`.
