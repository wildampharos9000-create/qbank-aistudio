#!/usr/bin/env python3
"""Lint a reviewer note (type: reviewer or formula-sheet) for John's vault and app.

usage: reviewer_lint.py NOTE.md [NOTE.md ...] [--vault DIR]

  --vault DIR   vault root; wikilinks, embeds and the named drill file are looked up there

Errors block delivery; warnings are advisory. Exit 1 on any error.
"""
import glob, os, re, sys

REQUIRED = ('type', 'area', 'subject', 'topic', 'board-subject')
TYPES = ('reviewer', 'formula-sheet')
SECTIONS = ('Terms', 'Formulas', 'Worked answers', 'Traps')
PRODUCTION = [r'\bOCR\b', r'\btokens?\b', r'\bI (decided|chose|skipped)\b', r'\bthe model\b',
              r'\bLLM\b', r'\bquestion bank\b', r'\btaxonomy\b', r'hard to read', r'illegible',
              r'\bextraction (tool|script)\b']


def frontmatter(s):
    if not s.startswith('---\n'):
        return None
    end = s.find('\n---', 4)
    if end < 0:
        return None
    fm = {}
    for line in s[4:end].split('\n'):
        m = re.match(r'^([A-Za-z][\w-]*):\s*(.*)$', line)
        if m:
            fm[m.group(1)] = m.group(2).strip().strip('"\'')
    return fm


def index(vault):
    notes, files = set(), set()
    for p in glob.glob(os.path.join(vault, '**', '*'), recursive=True):
        b = os.path.basename(p)
        files.add(b.lower())
        if b.endswith('.md'):
            notes.add(b[:-3].lower())
    return notes, files


def lint(path, notes, files):
    errs, warns = [], []
    s = open(path, encoding='utf-8').read().replace('\r\n', '\n')
    base = os.path.basename(path)
    if ':' in base:
        errs.append('colon in file name')
    fm = frontmatter(s)
    if fm is None:
        errs.append('no frontmatter (the app and Study Tracker cannot file it)')
        fm = {}
    for k in REQUIRED:
        if not fm.get(k):
            errs.append(f'frontmatter missing {k}')
    t = fm.get('type', '')
    if t and t not in TYPES:
        errs.append(f'type is "{t}"; a reviewer is type: reviewer (or formula-sheet)')
    if t == 'reviewer' and not base.endswith(' - Reviewer.md'):
        warns.append('reviewer file names end in " - Reviewer.md"')

    body = s[s.find('\n---', 4) + 4:] if fm else s
    h1 = re.findall(r'^# .+', re.sub(r'```.*?```', '', body, flags=re.S), re.M)
    if len(h1) != 1:
        errs.append(f'{len(h1)} H1 headings (expected 1)')
    if not re.search(r'^> \[!abstract\]', body, re.M):
        errs.append('no [!abstract] block saying what the lesson asks for')
    if t == 'reviewer':
        heads = [h.strip() for h in re.findall(r'^## (?:\d+\.\s*)?(.+)$', body, re.M)]
        for sec in SECTIONS:
            if not any(h.lower().startswith(sec.lower()) for h in heads):
                errs.append(f'missing section "{sec}"')

    # math
    if re.search(r'(?<!\\)\\[\(\[]', body):
        errs.append('uses \\( or \\[ math delimiters; use $...$ and $$...$$')
    if len(re.findall(r'(?<!\\)\$\$', body)) % 2:
        errs.append('odd number of $$')
    for i, l in enumerate(body.split('\n'), 1):
        t2 = re.sub(r'(?<!\\)\$\$', '', l).replace('\\$', '')
        if t2.count('$') % 2:
            errs.append(f'odd $ count: {l[:70]}')
            break
    if re.search(r'[\x08\x0c]', s):
        errs.append('control character in text (TeX written from a non-raw Python string?)')

    # links, embeds, drill
    if notes:
        for m in re.finditer(r'(?<!!)\[\[([^\]|#]+)', body):
            if m.group(1).strip().lower() not in notes:
                warns.append(f'unresolved link [[{m.group(1).strip()}]]')
        for m in re.finditer(r'!\[\[([^\]|#]+)', body):
            if m.group(1).strip().lower() not in files:
                errs.append(f'missing image {m.group(1).strip()}')
        d = fm.get('drill')
        if d and (d + '.drill.json').lower() not in files:
            errs.append(f'drill "{d}" named in frontmatter but {d}.drill.json not found in the vault or QBank App\\study')
    if t == 'reviewer' and not fm.get('drill'):
        warns.append('no drill: in frontmatter (the Review tab shows a Drill button only when one is named)')
    # figures (John, 2026-11-15): the key diagrams of the lesson belong in the reviewer
    if t == 'reviewer' and '![[' not in body and fm.get('figures', '').lower() != 'none':
        errs.append('no figures (embed the lesson\'s key diagrams; "figures: none" in the frontmatter only if the lesson has none)')
    lines = body.split('\n')
    for i, l in enumerate(lines):
        if l.startswith('![[') and not (i + 1 < len(lines) and re.match(r'^\*[^*].*\*\s*$', lines[i + 1])):
            warns.append(f'figure without an italic caption on the next line: {l[:60]}')
    if not re.search(r'\[\[[^\]]+\]\]', body):
        warns.append('no link to the full reading pack')

    for pat in PRODUCTION:
        m = re.search(pat, body, re.I)
        if m:
            warns.append(f'production phrasing? "{m.group(0)}"')
    return errs, warns, len(re.findall(r'\w+', body))


if __name__ == '__main__':
    args, vault, paths = sys.argv[1:], None, []
    while args:
        a = args.pop(0)
        if a == '--vault':
            vault = args.pop(0)
        else:
            paths.append(a)
    if not paths:
        print(__doc__)
        sys.exit(2)
    notes, files = index(vault) if vault else (set(), set())
    study = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', '..', '..', 'study')
    if vault and os.path.isdir(study):   # reviewers and drills live in QBank App\study since 2026-11-24
        n2, f2 = index(study)
        notes |= n2
        files |= f2
    bad = 0
    for p in paths:
        e, w, n = lint(p, notes, files)
        print(f'== {os.path.basename(p)}: {n} words, {len(e)} errors, {len(w)} warnings')
        for x in e:
            print('  ERROR', x)
        for x in w:
            print('  warn ', x)
        bad += len(e)
    sys.exit(1 if bad else 0)
