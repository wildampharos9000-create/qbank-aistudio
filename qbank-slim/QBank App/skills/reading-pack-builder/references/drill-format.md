# Lesson drill format (read when writing a `.drill.json`)

Moved here from `reviewer-builder\SKILL.md` on 2026-11-24 (Wave B, S4) so the writers read the drill format without preloading the reviewer skill. This is now the one copy. The checker script stays in `reviewer-builder\scripts\drill_check.js`.

## The lesson drill (`<id>.drill.json`)

File in `QBANK\QBank App\study\<course folder name>\` (outside the vault, since
2026-11-24), named `<id>.drill.json`; ids use a subject prefix
(`md1-keys`, `ppe-geothermal`). Never change an existing item id: John's
progress is stored by id.

```json
{
  "id": "md1-keys",
  "title": "Keys and Couplings",
  "lesson": "Lesson 04 Keys and Couplings",
  "subject": "Machine Design 1",
  "reviewer": "Keys and Couplings - Reviewer",
  "sections": [
    { "title": "Formulas from memory", "items": [ recall items ] },
    { "title": "Problems with fresh numbers", "items": [ numeric items ] },
    { "title": "Terms", "items": [ recall items ] },
    { "title": "Theory check", "items": [ recall items ] }
  ]
}
```

**Recall item**: `{ "id": "KEF1", "type": "recall", "ask": "Key length in shear", "reveal": "$T = l\\,w\\,\\tau\\,d/2$" }`.
The `ask` is a short prompt; the `reveal` is the formula or a one-sentence answer.

**Numeric item with fresh numbers** (the format the engine in
`QBank App\web\js\drill.js` reads):

```json
{
  "id": "KE2", "type": "numeric",
  "vars": { "T": { "pick": [800, 1000, 1500] }, "L": { "min": 80, "max": 120, "step": 10 } },
  "calc": { "Ss": "2*T*1000/(w*L*D)" },
  "ensure": [ "Ss < 100" ],
  "stem": "A {{D}} mm shaft transmits {{T}} N*m through a key ...",
  "parts": [ {
    "ask": "Find the shear stress in the key.",
    "hint": "$S_s = 2T/(wLD)$",
    "work": "$S_s = 2({{T}} \\times 10^3)/({{w}} \\times {{L}} \\times {{D}}) = {{Ss:1}}$ MPa",
    "answers": [ { "label": "S_s", "value": "Ss", "unit": "MPa", "dp": 1 } ]
  } ]
}
```

- `vars` are drawn fresh each time (`pick` from a list, or `min` / `max` /
  `step`); `calc` is worked out in order; `ensure` rules redraw until they
  hold. `{{name}}` or `{{name:dp}}` shows a value.
- Formula language: `+ - * / ^ ( )`, `sqrt ln log exp abs min max round(x, dp)`,
  `sin cos tan` (radians), `sind cosd tand` (degrees), `asin acos atan`, `pi`.
- **Realistic numbers only**: draw ranges that a real machine or plant has
  (shaft diameters from standard sizes, stresses within allowables, steam
  states inside the table). Use `ensure` to reject combinations that give an
  impossible answer (negative length, efficiency over 100 %).
- Every numeric item reproduces the lecture's own example when given the
  lecture's numbers: check this in Python before writing it.
- Typical size: 6 to 16 recall formulas, 5 to 8 numeric problems, 8 to 12
  terms, 6 to 10 theory checks.

