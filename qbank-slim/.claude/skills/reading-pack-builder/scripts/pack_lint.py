#!/usr/bin/env python3
"""Lint a reading pack (Obsidian markdown), continuous or day-partitioned.

usage: pack_lint.py PACK.md [PACK.md ...] [--vault DIR ...] [--days] [--slides SPEC,SPEC,...]

  --vault DIR   folder(s) searched for embed targets and wikilink targets (repeatable)
  --days        day mode: require '# Day N' / '## Day N' sections, each with an [!abstract] block
  --slides      coverage of the Appendix C source-index tables, one spec per table in order:
                'N' = slides 1..N, 'a-b' = pages a..b, '-' = skip that table
  --figures F   the figure list (_work/figures.md): every row marked extract or redraw must
                be embedded in one of the packs given; every skip needs a reason

A pack with no figures is an error unless its frontmatter says `figures: none`;
a numbered section without a figure, or a figure without a caption, is a warning.

Filler and self-aware wording (phrase rules reused from the declauding skill) is a warning, never an error.
Errors block delivery; warnings are advisory.
"""
import re, sys, os, glob

FRONTMATTER_KEYS = ('type:', 'area:', 'subject:', 'topic:', 'status:', 'board-subject:')
BANNED = [r'\bOCR\b', r'\btoken', r'\bI (decided|chose|skipped)\b', r'\bthe model\b', r'as an AI',
          r'\bLLM\b', r'hard to read', r'could not be read', r'illegible', r'\bextraction (tool|script)\b']
IMG_EXT = ('.png', '.jpg', '.jpeg', '.gif', '.svg', '.webp')

# Filler and self-aware wording: the phrase rules live in the declauding skill; reuse them, do not copy them.
# Warnings only (candidates). If the declauding script is missing the check is skipped, never an error.
FILLER_CATEGORIES = ('filler', 'chatbot', 'self-grading', 'throat-clearing', 'humility')   # not 'slop': it flags 'leverage', a real mechanics word
DECLAUDE_PATH = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', '..', 'declauding', 'scripts',
                             'declaude_lint.py')


def filler_rules():
    try:
        import importlib.util
        spec = importlib.util.spec_from_file_location('declaude_lint', DECLAUDE_PATH)
        mod = importlib.util.module_from_spec(spec)
        sys.modules.setdefault('declaude_lint', mod)
        spec.loader.exec_module(mod)
        return [(cat, rx, note) for cat, rx, note in mod.COMPILED if cat in FILLER_CATEGORIES]
    except Exception:
        return []


def vault_index(dirs):
    notes, imgs = set(), set()
    for d in dirs:
        for p in glob.glob(os.path.join(d, '**', '*'), recursive=True):
            b = os.path.basename(p)
            ext = os.path.splitext(b)[1].lower()
            if ext == '.md':
                notes.add(b[:-3])
            elif ext in IMG_EXT:
                imgs.add(b)
    return notes, imgs


def numbers_in(cell):
    cell = re.sub(r'\*|pp?\.\s*', '', cell)
    out = set()
    for a, b in re.findall(r'(\d+)\s*(?:to|-|–)\s*(\d+)', cell):
        out.update(range(int(a), int(b) + 1))
    cell = re.sub(r'(\d+)\s*(?:to|-|–)\s*(\d+)', '', cell)
    out.update(int(x) for x in re.findall(r'\d+', cell))
    return out


def source_tables(lines):
    try:
        start = next(i for i, l in enumerate(lines) if re.match(r'^#{1,3} Appendix C\b', l))
    except StopIteration:
        return None
    tables, cur = [], None
    for l in lines[start + 1:]:
        if re.match(r'^#{1,3} ', l) or l.startswith('[^'):
            break
        if l.startswith('|'):
            if cur is None:
                cur = []
                tables.append(cur)
            cells = [c.strip() for c in l.strip().strip('|').split('|')]
            if cells and not re.match(r'^:?-{2,}', cells[0]):
                cur.append(cells[0])
        else:
            cur = None
    return [rows[1:] for rows in tables]  # drop header row


def read_figures(path):
    """Rows of the figure list (_work/figures.md): | Slide | Title | Found | Decision | File | Reason |."""
    rows = []
    for l in open(path, encoding='utf-8'):
        c = [x.strip() for x in l.strip().strip('|').split('|')]
        if len(c) < 6 or not re.match(r'^\d', c[0]):
            continue
        f = re.sub(r'^!?\[\[|\]\]$', '', c[4]).split('|')[0].strip()
        rows.append({'slide': c[0], 'decision': c[3].lower(), 'file': f, 'reason': c[5]})
    return rows


figures, figures_embedded = None, set()


def lint(path, notes, imgs, days=False, slides=None):
    errs, warns = [], []
    base = os.path.basename(path)
    if ':' in base:
        errs.append('colon in filename (breaks on Windows)')
    s = open(path, encoding='utf-8').read()
    lines = s.split('\n')

    if not s.startswith('---\n'):
        errs.append('missing frontmatter')
    else:
        fm = s[4:s.find('\n---\n', 4)]
        for k in FRONTMATTER_KEYS:
            if k not in fm:
                errs.append(f'frontmatter missing {k}')

    in_code, h1 = False, 0
    for l in lines:
        if l.startswith('```'):
            in_code = not in_code
        elif not in_code and l.startswith('# '):
            h1 += 1
    if not days and h1 != 1:
        warns.append(f'{h1} H1 headings (expected 1)')
    if not re.search(r'^> \[!abstract\]', s, re.M):
        errs.append('no [!abstract] overview block')

    # math
    for i, l in enumerate(lines, 1):
        if re.search(r'(?<!\\left)(?<!\\right)(?<!\\big)(?<!\\Big)(?<!\\)\\[\(\[]', l) and '\\\\[' not in l:
            errs.append(f'L{i}: \\( or \\[ math delimiter'); break
    if len(re.findall(r'(?<!\\)\$\$', s)) % 2:
        errs.append('odd number of $$')
    for i, l in enumerate(lines, 1):
        t = re.sub(r'(?<!\\)\$\$', '', l).replace('\\$', '')
        if t.count('$') % 2:
            errs.append(f'L{i}: odd $ count: {l[:80]}')

    # embeds and links
    for m in re.finditer(r'!\[\[([^\]|#]+)(?:\|[^\]]*)?\]\]', s):
        t = m.group(1).strip().rstrip('\\')
        if imgs and t not in imgs:
            errs.append(f'missing image {t}')
    for m in re.finditer(r'!\[[^\]]*\]\(([^)]+)\)', s):
        warns.append(f'markdown-style image link, prefer ![[...]]: {m.group(1)}')
    for m in re.finditer(r'(?<!!)\[\[([^\]|#]+)(?:#[^\]|]*)?(?:\|[^\]]*)?\]\]', s):
        t = m.group(1).strip().rstrip('\\')
        if notes and t not in notes:
            warns.append(f'unresolved link [[{t}]]')

    # figures (John, 2026-11-15: diagrams from the lesson are required, not optional)
    embeds = re.findall(r'!\[\[([^\]|#]+)', s)
    no_figs = re.search(r'^figures:\s*none\b', s[:s.find('\n---\n', 4)] if s.startswith('---\n') else '', re.M)
    if not embeds and not no_figs:
        errs.append('no figures at all (embed the lesson diagrams; "figures: none" in the frontmatter only if the source truly has none)')
    sec_starts = [i for i, l in enumerate(lines) if re.match(r'^#{1,2} (\d+\.|Day \d+)', l)
                  and not re.search(r'Self-checks|Appendix|Solving Guide', l)]
    for k, i in enumerate(sec_starts):
        end = sec_starts[k + 1] if k + 1 < len(sec_starts) else len(lines)
        block = '\n'.join(lines[i:end])
        if '![[' not in block and not no_figs:
            warns.append(f'section without a figure: {lines[i][:60]}')
    for i, l in enumerate(lines):
        if l.startswith('![[') and not (i + 1 < len(lines) and re.match(r'^\*[^*].*\*\s*$', lines[i + 1])):
            warns.append(f'L{i + 1}: figure without an italic caption on the next line')
    if figures:
        for row in figures:
            dec, fname = row['decision'], row['file']
            if dec in ('extract', 'redraw'):
                if not fname:
                    errs.append(f'figure list, slide {row["slide"]}: {dec} but no file name')
                elif fname.lower() not in {e.strip().lower() for e in figures_embedded}:
                    errs.append(f'figure list, slide {row["slide"]}: {fname} not embedded in any pack given')
            elif dec == 'skip':
                if not row['reason']:
                    errs.append(f'figure list, slide {row["slide"]}: skipped with no reason')
            else:
                errs.append(f'figure list, slide {row["slide"]}: decision "{dec}" (use extract, redraw or skip)')

    # footnotes (corrections)
    refs = set(re.findall(r'\[\^([^\]]+)\](?!:)', s))
    defs = set(re.findall(r'^\[\^([^\]]+)\]:', s, re.M))
    for r in sorted(refs - defs):
        errs.append(f'footnote ref without definition: {r}')
    for d in sorted(defs - refs):
        warns.append(f'footnote definition never referenced: {d}')
    for i, l in enumerate(lines, 1):
        if re.match(r'^>\s*\[\^', l):
            errs.append(f'L{i}: footnote definition inside a callout')

    # callout hygiene
    for i in range(1, len(lines)):
        if re.match(r'^> \[!', lines[i]) and lines[i - 1].startswith('>') and not lines[i - 1].startswith('> >'):
            warns.append(f'L{i + 1}: callout directly under another quote block (they will merge)')

    # production phrasing
    for pat in BANNED:
        for i, l in enumerate(lines, 1):
            if re.search(pat, l, re.I):
                warns.append(f'L{i}: production phrasing? /{pat}/: {l[:70]}')

    # filler and self-aware wording (warning only; skips frontmatter and code blocks)
    rules, in_code, in_fm = filler_rules(), False, s.startswith('---\n')
    for i, l in enumerate(lines, 1):
        if in_fm:
            in_fm = i == 1 or l.strip() != '---'
            continue
        if l.startswith('```'):
            in_code = not in_code
        if in_code:
            continue
        for cat, rx, note in rules:
            m = rx.search(l)
            if m:
                warns.append(f'L{i}: filler or self-aware wording? [{cat}] {note}: {m.group(0).strip()[:50]}')

    # required parts
    if not re.search(r'^> \[!example\]', s, re.M):
        warns.append('no [!example] worked example')
    if not re.search(r'^> \[!question\]-', s, re.M):
        errs.append('no folded [!question]- self-checks')
    for tag in ('Appendix A', 'Appendix B', 'Appendix C'):
        if not re.search(rf'^#{{1,3}} {tag}\b', s, re.M):
            errs.append(f'missing {tag}')
    if not re.search(r'\b(slides?|pp?\.)\s*\d', s, re.I):
        errs.append('no slide/page citations found')

    # day mode
    if days:
        heads = [i for i, l in enumerate(lines) if re.match(r'^#{1,2} Day \d+', l)]
        if not heads:
            errs.append('--days given but no "Day N" headings')
        for k, i in enumerate(heads):
            end = heads[k + 1] if k + 1 < len(heads) else len(lines)
            block = '\n'.join(lines[i:end])
            if '[!abstract]' not in block:
                errs.append(f'{lines[i][:40]}: no [!abstract] framing block')
            if not re.search(r'\b(slides?|pp?\.)\s*\d', block, re.I):
                errs.append(f'{lines[i][:40]}: no slide/page citations')
            if '[!question]-' not in block:
                warns.append(f'{lines[i][:40]}: no self-checks')

    # source-index coverage
    if slides:
        tables = source_tables(lines)
        if tables is None:
            errs.append('--slides given but no Appendix C')
        else:
            for n, spec in enumerate(slides):
                if spec == '-':
                    continue
                if n >= len(tables):
                    errs.append(f'source index: expected table {n + 1} for {spec}, found {len(tables)} tables')
                    continue
                a, b = (1, int(spec)) if '-' not in spec else map(int, spec.split('-'))
                have = set().union(*[numbers_in(c) for c in tables[n]]) if tables[n] else set()
                miss = sorted(set(range(a, b + 1)) - have)
                if miss:
                    errs.append(f'source index table {n + 1}: not placed {miss[:15]}{" ..." if len(miss) > 15 else ""}')

    return errs, warns, len(re.findall(r'\w+', s))


if __name__ == '__main__':
    args = sys.argv[1:]
    vaults, files, days, slides = [], [], False, None
    while args:
        a = args.pop(0)
        if a == '--vault':
            vaults.append(args.pop(0))
        elif a == '--days':
            days = True
        elif a == '--slides':
            slides = args.pop(0).split(',')
        elif a == '--figures':
            figures = read_figures(args.pop(0))
        else:
            files.append(a)
    for p in files:
        figures_embedded |= set(re.findall(r'!\[\[([^\]|#]+)', open(p, encoding='utf-8').read()))
    notes, imgs = vault_index(vaults) if vaults else (set(), set())
    bad = 0
    for p in files:
        e, w, n = lint(p, notes, imgs, days, slides)
        print(f'== {os.path.basename(p)}: {n} words, {len(e)} errors, {len(w)} warnings')
        for x in e:
            print('  ERROR', x)
        for x in w[:40]:
            print('  warn ', x)
        if len(w) > 40:
            print(f'  ... {len(w) - 40} more warnings')
        bad += len(e)
    sys.exit(1 if bad else 0)
