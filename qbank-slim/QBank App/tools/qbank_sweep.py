#!/usr/bin/env python3
"""
qbank_sweep.py - plan verification by SOURCE DOCUMENT instead of by question.

The bank records ~5,250 distinct Source strings, but they are only ~120 real
documents with a page/slide suffix. Verifying a document once clears every row
that came from it, which is far cheaper per item than random daily batches.

  --plan            rank documents by how many UNCHECKED rows a sweep would clear
  --doc "<name>"    dump every row from one document, ready to check against it
"""
import openpyxl, re, collections, argparse, os, sys, json

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
BANK = os.path.join(ROOT, 'MASTER Question Bank.xlsx')
DONE = os.path.join(os.path.dirname(ROOT), 'SOURCES', 'DONE')   # moved out of QBANK in W3

PAGE_SUFFIX = re.compile(r'\s+(?:p\.?\s?\d+|page\s*\d+|slide\s*\d+|#\d+|\d+)\s*$', re.I)

def base_doc(src):
    """'IBONG TIRIRIT (PIPE 8).pdf p10' -> 'IBONG TIRIRIT (PIPE 8).pdf'"""
    s = str(src or '').strip()
    if not s:
        return '(no source)'
    m = re.search(r'^(.*?\.(?:pdf|pptx|ppt|docx?|xlsx?))\b', s, re.I)
    if m:
        return os.path.basename(m.group(1)).strip()
    return PAGE_SUFFIX.sub('', s).strip() or '(no source)'

def on_disk():
    """Map lowercase filename -> path, for every source file we actually hold."""
    found = {}
    for dirpath, _, files in os.walk(DONE):
        for f in files:
            found.setdefault(f.lower(), os.path.join(dirpath, f))
    return found

def load():
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    ws = wb['Questions']
    rows = ws.iter_rows(min_row=1, values_only=True)
    hdr = list(next(rows))
    i = {h: n for n, h in enumerate(hdr)}
    out = []
    for r in rows:
        if not str(r[i['Question']] or '').strip():
            continue
        out.append({
            'card': r[i['CardID']], 'no': r[i['No.']],
            'q': r[i['Question']],
            'ans': r[i['Answer']], 'atxt': r[i['Answer text']],
            'src': r[i['Source']], 'origq': r[i['Orig Q#']],
            'status': r[i.get('Status', -1)] if 'Status' in i else '',
            'basis': r[i.get('Basis', -1)] if 'Basis' in i else '',
        })
    return out

def plan(rows):
    disk = on_disk()
    agg = collections.defaultdict(collections.Counter)
    for r in rows:
        agg[base_doc(r['src'])][r['status'] or 'UNSET'] += 1
    ranked = sorted(agg.items(), key=lambda kv: -kv[1]['UNCHECKED'])
    print(f'{"rows":>6} {"UNCHECKED":>10} {"UNKNOWN":>8} {"CONF":>6}  have?  document')
    print('-' * 92)
    tot = collections.Counter()
    for doc, c in ranked:
        n = sum(c.values())
        have = 'yes' if os.path.basename(doc).lower() in disk else '--'
        tot.update(c)
        if c['UNCHECKED'] or c['UNKNOWN']:
            print(f'{n:6d} {c["UNCHECKED"]:10d} {c["UNKNOWN"]:8d} {c["CONFIRMED"]:6d}  {have:5s}  {doc[:60]}')
    print('-' * 92)
    print(f'{sum(tot.values()):6d} {tot["UNCHECKED"]:10d} {tot["UNKNOWN"]:8d} {tot["CONFIRMED"]:6d}         {len(ranked)} documents')

def dump(rows, doc):
    disk = on_disk()
    sel = [r for r in rows if base_doc(r['src']).lower() == doc.lower()]
    if not sel:
        cands = sorted({base_doc(r['src']) for r in rows if doc.lower() in base_doc(r['src']).lower()})
        print('no exact match. did you mean:'); [print('  ', c) for c in cands[:20]]; return
    path = disk.get(os.path.basename(doc).lower())
    print(f'# {doc}   ({len(sel)} rows)')
    print(f'# file: {path or "NOT ON DISK"}\n')
    for r in sorted(sel, key=lambda r: str(r['src'])):
        print(f'[{r["status"]:9s}] {r["card"]}  src={r["src"]}  origQ={r["origq"]}')
        print(f'   Q: {str(r["q"])[:150]}')
        print(f'   key: {r["ans"]}  = {str(r["atxt"])[:80]}\n')

if __name__ == '__main__':
    ap = argparse.ArgumentParser()
    ap.add_argument('--plan', action='store_true')
    ap.add_argument('--doc')
    a = ap.parse_args()
    rows = load()
    if a.doc: dump(rows, a.doc)
    else: plan(rows)
