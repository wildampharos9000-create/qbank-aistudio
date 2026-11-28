#!/usr/bin/env python3
"""Deterministic linter for article-page-creator pages.

Usage: article_lint.py <page.md> <slice.json> [--map <mapping.json>] [--cite-regex <re>]

slice.json:   {"area": "...", "topics": [{"name": "...", "count": N,
               "subtopics": [{"name": "...", "count": N}, ...]}, ...]}
mapping.json: optional explicit map {"<taxonomy name>": "<heading text>"} for
              merges/renames the fuzzy matcher cannot see.
Exit 0 = all checks pass (WARNs allowed). Exit 1 = at least one FAIL.
"""
import json, re, sys, unicodedata

def norm(s):
    s = unicodedata.normalize('NFKD', s).lower()
    s = re.sub(r'[^a-z0-9 ]+', ' ', s)
    return re.sub(r'\s+', ' ', s).strip()

def tokens(s):
    STOP = {'the','and','of','a','an','in','to','for','with','on','amp'}
    return {t for t in norm(s).split() if t not in STOP}

def main():
    args = sys.argv[1:]
    if len(args) < 2:
        print(__doc__); sys.exit(2)
    page_p, slice_p = args[0], args[1]
    mapping = {}
    cite_re = r'(PIPE|MD|MATH)\s*[0-9]+\s*(No|no|#)\.?\s*[0-9]+|item\s*#\s*[0-9]+'
    if '--map' in args: mapping = json.load(open(args[args.index('--map')+1], encoding='utf-8'))
    if '--cite-regex' in args: cite_re = args[args.index('--cite-regex')+1]

    md = open(page_p, encoding='utf-8').read()
    sl = json.load(open(slice_p, encoding='utf-8'))
    fails, warns = [], []

    heads = re.findall(r'^(#{1,4})\s+(.+?)\s*$', md, re.M)
    h1 = [t for lvl, t in heads if lvl == '#']
    if len(h1) != 1: fails.append('need exactly one H1, found %d' % len(h1))
    texts = [t for _, t in heads]
    dupes = {t for t in texts if texts.count(t) > 1}
    if dupes: fails.append('duplicate headings: %s' % sorted(dupes))
    for t in texts:
        if len(t) > 70: warns.append('long heading (%d chars): %s' % (len(t), t))

    all_heads = [t for lvl, t in heads if lvl in ('##', '###', '####')]
    headtok = [(t, tokens(t)) for t in all_heads]
    def mapped(name):
        if name in mapping:
            return mapping[name] in texts or mapping[name] == 'MERGED'
        nt = tokens(name)
        if not nt: return True
        best = max((len(nt & ht) / len(nt), t) for t, ht in headtok) if headtok else (0, '')
        return best[0] >= 0.5
    for t in sl.get('topics', []):
        if not mapped(t['name']): fails.append('topic unmapped: %s' % t['name'])
        for st in t.get('subtopics', []):
            if not mapped(st['name']): fails.append('subtopic unmapped: %s' % st['name'])

    words = len(re.findall(r'\S+', md))
    if words < 1500: fails.append('page too short: %d words (< 1500)' % words)
    if not any(norm(t) == 'further study' for t in texts):
        fails.append('missing "Further study" section')
    cites = re.findall(cite_re, md)
    if cites: fails.append('question-bank citations found: %d match(es)' % len(cites))

    # RULE ZERO: the page must never be self-aware
    SELF_AWARE = [r'\bthis (page|article)\b', r'\bthis section\b',
                  r'\bthe sections? (below|above)\b', r'\bthe subsections?\b',
                  r'\blater in this (page|article)\b', r'\bas (noted|written|shown) above\b',
                  r'\bquestion bank\b', r'\btaxonomy\b',
                  r'\bcourse description\b.{0,20}:', r'\bofficial course description\b']
    for pat in SELF_AWARE:
        hits = re.findall(pat, md, re.I)
        if hits: fails.append('self-aware phrasing (%s): %d hit(s)' % (pat, len(hits)))

    # KaTeX-hostile glyphs inside math segments: middle-dot in \text{} errors,
    # peso sign has no glyph. The app's renderer normalizes both, but clean source is portable.
    for seg in re.findall(r'\$\$[\s\S]+?\$\$|\$[^$\n]+\$', md):
        if re.search(r'\\text\{[^}]*·', seg): warns.append('middle-dot inside \\text{} in math (write \\text{a}\\cdot\\text{b})')
        if '₱' in seg: warns.append('peso sign inside math (no KaTeX glyph - write PHP, keep ₱ for prose)')

    n_callouts = len(re.findall(r'^>\s*\[!\w+\]', md, re.M))
    n_display = len(re.findall(r'^\$\$', md, re.M)) // 2 + len(re.findall(r'\$\$[^$]+\$\$', md))
    n_examples = len(re.findall(r'^>\s*\[!example\]', md, re.M))
    # worked-example integrity: self-correcting narration erodes reader trust
    fumbles = re.findall(r'recompute|recheck|\bwait\b.{0,12}—|is impossible — recompute', md, re.I)
    if fumbles: warns.append('example-fumble markers found (%d) — verify arithmetic offstage, present only the clean computation' % len(fumbles))
    if n_callouts == 0: warns.append('no callouts on the page')
    if n_display == 0: warns.append('no display-math blocks on the page')
    if n_examples == 0: warns.append('no worked [!example] callouts on the page')

    # per-section word counts (H2 blocks)
    blocks = re.split(r'^##\s+', md, flags=re.M)[1:]
    for b in blocks:
        name = b.split('\n', 1)[0].strip()
        wc = len(re.findall(r'\S+', b))
        if wc < 120: warns.append('thin section (%d words): %s' % (wc, name))

    for w in warns: print('WARN  ' + w)
    for f in fails: print('FAIL  ' + f)
    print('%d headings, %d words, %d FAIL, %d WARN' % (len(heads), words, len(fails), len(warns)))
    sys.exit(1 if fails else 0)

main()
