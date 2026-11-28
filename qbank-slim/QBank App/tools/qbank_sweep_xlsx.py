#!/usr/bin/env python3
"""
qbank_sweep_xlsx.py - run a source sweep against a SPREADSHEET source that prints
its own answer key.

Mechanical, not judgement: each bank row carries a 'row N' pointer into the source
sheet. We follow the pointer, require the STEM to match, then compare the bank's
answer TEXT against the key the document prints. Letters are never compared -
option order differs between copies.

CONFIRMED here means "the bank faithfully transcribes what this document prints".
It does not mean the document is factually correct. The Basis says so explicitly.

  --doc <source path> --name <Source-column name> --map "<bankSheet>=<srcSheet>" [...]
  --apply     write results back (default is a dry run)
"""
import openpyxl, re, argparse, collections, os, sys, unicodedata

def norm(s):
    """Aggressive text normalisation for comparison only - never written back."""
    # NB: 's or ""' would turn a numeric 0 into an empty string and manufacture
    # a false conflict on every zero-valued answer. Test against None explicitly.
    s = unicodedata.normalize('NFKD', '' if s is None else str(s))
    s = s.replace('’', "'").replace('–', '-').replace('—', '-')
    s = re.sub(r'[^a-z0-9]+', ' ', s.lower())
    return re.sub(r'\s+', ' ', s).strip()

def numeric_forms(s):
    """{'50%','0.5'} style equivalence, so formatting noise is not a conflict."""
    t = norm(s)
    out = {t}
    for m in re.findall(r'\d*\.?\d+', t):
        try:
            f = float(m)
            out.add(re.sub(re.escape(m), f'{f:g}', t))
            if f <= 1: out.add(re.sub(re.escape(m), f'{f*100:g}', t))
            if f > 1:  out.add(re.sub(re.escape(m), f'{f/100:g}', t))
        except ValueError:
            pass
    return out

def load_source(path, sheets, layout):
    """{sheetName: {rowNumber: {...}}}

    layout: either 'auto' (find columns by header name) or an explicit spec
    'q=2,opts=3:4:5:6,key=7,first=2' using 0-based column indices and the first
    data row. Explicit specs are for sources that carry no header row.
    """
    wb = openpyxl.load_workbook(path, read_only=True, data_only=True)
    out = {}
    for sh in sheets:
        rows = list(wb[sh].iter_rows(min_row=1, values_only=True))
        if layout == 'auto':
            hdr = [str(c or '').strip().lower() for c in rows[0]]
            def idx(*names):
                for n in names:
                    if n in hdr: return hdr.index(n)
                return None
            iq, ik = idx('questions', 'question'), idx('letter', 'answer')
            iopt = [idx('a'), idx('b'), idx('c'), idx('d')]
            itail, first = idx('topic'), 2
        else:
            spec = dict(kv.split('=') for kv in layout.split(','))
            iq  = int(spec['q'])
            iopt = [int(x) for x in spec['opts'].split(':')]
            ik  = int(spec['key'])
            itail, first = None, int(spec.get('first', 2))
        d = {}
        for n, r in enumerate(rows, start=1):
            if n < first: continue
            if iq is None or iq >= len(r) or not str(r[iq] or '').strip(): continue
            opts = {L: (r[o] if o is not None and o < len(r) else None)
                    for L, o in zip('ABCD', iopt)}
            key = str(r[ik] or '').strip().upper()[:1] if ik is not None and ik < len(r) else ''
            d[n] = {'q': r[iq], 'opts': opts, 'key': key,
                    'keytext': opts.get(key),
                    'tail': r[itail] if itail is not None and itail < len(r) else None}
        out[sh] = d
    return out

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--doc', required=True)
    ap.add_argument('--name', required=True)
    ap.add_argument('--map', action='append', required=True)
    ap.add_argument('--apply', action='store_true')
    ap.add_argument('--layout', default='auto',
                    help="'auto', or e.g. 'q=2,opts=3:4:5:6,key=7,first=2'")
    a = ap.parse_args()

    smap = dict(m.split('=', 1) for m in a.map)
    src = load_source(a.doc, sorted(set(smap.values())), a.layout)
    docname = os.path.basename(a.doc)

    BANK = 'MASTER Question Bank.xlsx'
    wb = openpyxl.load_workbook(BANK)
    ws = wb['Questions']
    hdr = [c.value for c in ws[1]]
    col = {h: n+1 for n, h in enumerate(hdr)}
    g = lambda r, c: ws.cell(r, col[c]).value

    tally = collections.Counter()
    conflicts, unmatched = [], []

    for r in range(2, ws.max_row + 1):
        if a.name not in str(g(r, 'Source') or ''): continue
        m = re.search(r'row\s*(\d+)', str(g(r, 'Source')))
        sheet = smap.get(str(g(r, 'Sheet') or ''))
        if not m or not sheet:
            tally['no pointer / unmapped sheet'] += 1; continue
        s = src[sheet].get(int(m.group(1)))
        if not s:
            tally['pointer misses source row'] += 1; continue

        if norm(s['q'])[:80] != norm(g(r, 'Question'))[:80]:
            tally['STEM MISMATCH - pointer not trusted'] += 1
            unmatched.append((r, g(r, 'CardID'), str(g(r, 'Question'))[:60], str(s['q'])[:60]))
            continue

        bank_txt = g(r, 'Answer text')
        cand = numeric_forms(s['keytext']) | numeric_forms(s['tail'])
        if not str(s['key']).strip():
            tally['source prints no key - left UNCHECKED'] += 1; continue

        bank_L = str(g(r, 'Answer') or '').strip().upper()[:1]
        letters_agree = bool(bank_L) and bank_L == s['key'] and \
            norm(g(r, bank_L)) and norm(g(r, bank_L)) == norm(s['opts'].get(bank_L))

        if letters_agree or (norm(bank_txt) and (numeric_forms(bank_txt) & cand)):
            if a.apply:
                ws.cell(r, col['Status'], 'CONFIRMED')
                ws.cell(r, col['Basis'],
                        f'transcription matches {docname} {sheet}!row{m.group(1)}, '
                        f'printed key {s["key"]}={str(s["keytext"])[:40]} '
                        f'(source key as printed, not independently derived)')
            tally['CONFIRMED against printed key'] += 1
        else:
            if a.apply:
                ws.cell(r, col['Status'], 'UNKNOWN')
                ws.cell(r, col['Basis'],
                        f'DISAGREES with {docname} {sheet}!row{m.group(1)}: bank says '
                        f'"{str(bank_txt)[:40]}", document prints {s["key"]}='
                        f'"{str(s["keytext"])[:40]}"')
            tally['CONFLICT with printed key'] += 1
            conflicts.append((g(r, 'CardID'), str(bank_txt)[:45], f'{s["key"]}={str(s["keytext"])[:45]}'))

    if a.apply:
        wb.save(BANK)

    print(('APPLIED' if a.apply else 'DRY RUN') + f' - sweep of {docname}\n')
    for k, v in tally.most_common(): print(f'  {v:6d}  {k}')
    if conflicts:
        print(f'\nCONFLICTS ({len(conflicts)}) - bank disagrees with the printed key:')
        for c in conflicts[:25]: print(f'  {c[0]}\n     bank: {c[1]}\n     doc:  {c[2]}')
    if unmatched:
        print(f'\nSTEM MISMATCHES ({len(unmatched)}) - left UNCHECKED, pointer unreliable:')
        for u in unmatched[:15]: print(f'  row{u[0]} {u[1]}\n     bank: {u[2]}\n     doc:  {u[3]}')

main()
