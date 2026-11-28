# Shape 2. Subject page (read only when asked for a subject-area page)

Moved out of SKILL.md 2026-11-24 (Wave B, S4). Gives the layout, coverage contract against the topic outline, word floor and lints.

One long page for a subject area or an outline branch.

```
# <Subject area>          exactly one H1
Lead: 3 to 6 paragraphs, no heading: what the subject is, where it is used,
      how it connects to its neighbours (with [[links]] to sibling pages when
      the course title is wider than the page)
## <Section>              one per outline topic, plus textbook-skeleton extras
### <Subsection>          one per outline subtopic, or a declared merge
#### <Sub-subsection>     clusters too specific for H3
## Self-checks
## Appendix A. Formula sheet / B. Board traps / C. Sources
```

- **Coverage contract**: every outline topic under the area maps to an H2,
  every subtopic to a heading or a declared merge in `map.json`
  (subtopic -> heading). Write the merges at skeleton time.
- Use a standard textbook table of contents as the skeleton and graft the
  outline's topics onto it.
- **Word floor 1,500**; plan first drafts at 1,600 or more (math-heavy pages
  count fewer words than they look). Heavy areas run 2,500 to 3,500.
- At least one `[!example]` per major section.
- Lint with `scripts/article_lint.py` (coverage, word floor, self-awareness)
  and then with `scripts/pack_lint.py`.
