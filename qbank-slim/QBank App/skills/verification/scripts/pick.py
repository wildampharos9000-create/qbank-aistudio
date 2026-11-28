#!/usr/bin/env python3
"""Pick the cards to verify and write them as one compact worksheet.

usage (any mix of selectors; the cards are the union, in bank order):
  python pick.py --ids "PIPE|IBONG PIPE|98" "MD|MDSP IBONG|931"
  python pick.py --ids-file list.txt        every CardID found in the file (OPEN.md, disagree.txt...)
  python pick.py --status UNCHECKED [--sheet "Refresher Set 6"] [--area "Fluid Mechanics"]
  python pick.py --audit KEY_TEXT_MISMATCH,MCQ_NO_KEY     cards the audit flags with these codes
options:
  --limit 40        cards per page (worksheet-01.txt, -02 ...); default 40
  --max 400         stop after this many cards in all
  --work <folder>   default: a new folder under Set aside\\Old work files
  --recheck         keep cards whose Basis already starts [checked]/[solved]/[settled] when
                    picked by --status/--sheet/--area (by default they are left out; --ids
                    and --audit always keep them)

Writes worksheet-NN.txt (one block per card: id, type, status, key, stem, options,
Basis, and up to three twins: cards with the same stem elsewhere in the bank, with
their keys) and snapshot.json (what each card held, so apply_verdicts.py can refuse a
card that changed meanwhile). Nothing is written to the workbook.
"""
import argparse, datetime, hashlib, json, os, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))
QBANK = os.path.dirname(APP)
BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, 'MASTER Question Bank.xlsx')
WORK_ROOT = os.path.join(os.path.dirname(QBANK), '_Archive', 'Old work files')   # moved in W3
SNAP = ['Question', 'A', 'B', 'C', 'D', 'Answer', 'Answer text', 'Status', 'Basis']
CID_RE = re.compile(r'\b(?:PIPE|MD|MESL|MATH)\|[^|\n]{1,60}\|\d+(?![\d-])')


def ids_in_text(text, cards):
    """CardIDs written in full, plus the "<Sheet> #<No.>" form OPEN.md and the logs use."""
    found = set(m.group(0).strip() for m in CID_RE.finditer(text))
    by_sheet_no = {}
    for c in cards:
        by_sheet_no[(s(c.get('Sheet')), s(c.get('No.')))] = s(c['CardID'])
    for sh in sorted({k[0] for k in by_sheet_no if k[0]}, key=len, reverse=True):
        for m in re.finditer(r'(?<![\w|])%s\s*#(\d+)(?![\d-])' % re.escape(sh), text):
            cid = by_sheet_no.get((sh, m.group(1)))
            if cid:
                found.add(cid)
    return found


def s(v):
    return '' if v is None else str(v).strip()


def short(t, n):
    t = re.sub(r'\s+', ' ', s(t))
    return t if len(t) <= n else t[:n - 3] + '...'


def stem_key(q):
    return re.sub(r'[^a-z0-9]+', '', s(q).lower())[:160]


def digest(c):
    return hashlib.md5('\x1f'.join(s(c.get(k)) for k in SNAP).encode('utf-8')).hexdigest()


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser()
    ap.add_argument('--ids', nargs='*', default=[])
    ap.add_argument('--ids-file')
    ap.add_argument('--status')
    ap.add_argument('--sheet')
    ap.add_argument('--area')
    ap.add_argument('--audit')
    ap.add_argument('--limit', type=int, default=40)
    ap.add_argument('--max', type=int, default=400)
    ap.add_argument('--work', default='')
    ap.add_argument('--recheck', action='store_true')
    a = ap.parse_args()

    import openpyxl
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    rows = wb['Questions'].iter_rows(values_only=True)
    hdr = [s(h) for h in next(rows)]
    cards = []
    for r in rows:
        c = {h: r[i] for i, h in enumerate(hdr)}
        if s(c.get('CardID')):
            cards.append(c)
    wb.close()
    by_id = {s(c['CardID']): c for c in cards}

    want = set(a.ids)
    if a.ids_file:
        want |= ids_in_text(open(a.ids_file, encoding='utf-8').read(), cards)
    if a.audit:
        sys.path.insert(0, os.path.join(APP, 'tools'))
        import qbank_audit as A
        codes = {x.strip() for x in a.audit.split(',')}
        findings, _, _ = A.audit(A.build_bank(QBANK), A.load_taxonomy(QBANK))
        want |= {cid for cid, f in findings.items() if codes & set(f['codes'])}
    unknown = sorted(x for x in want if x not in by_id)
    if a.status or a.sheet or a.area:
        for c in cards:
            if a.status and s(c.get('Status')).upper() != a.status.upper():
                continue
            if a.sheet and s(c.get('Sheet')) != a.sheet:
                continue
            if a.area and s(c.get('Subject Area')) != a.area:
                continue
            if not a.recheck and re.match(r'^\[(checked|solved|settled)', s(c.get('Basis'))):
                continue
            want.add(s(c['CardID']))
    pick = [c for c in cards if s(c['CardID']) in want][:a.max]
    if not pick:
        sys.exit('No cards picked.' + (' Not in the bank: %s' % ', '.join(unknown) if unknown else ''))

    twins = {}
    for c in cards:
        twins.setdefault(stem_key(c.get('Question')), []).append(c)

    name = a.sheet or a.status or (a.audit or 'ids')
    work = a.work or os.path.join(WORK_ROOT, 'scripts-%s-verify-%s' % (
        datetime.date.today().strftime('%Y%m%d'), re.sub(r'[^A-Za-z0-9]+', '-', name).strip('-').lower()[:30]))
    os.makedirs(work, exist_ok=True)
    snap = {}
    pages = (len(pick) + a.limit - 1) // a.limit
    for p in range(pages):
        with open(os.path.join(work, 'worksheet-%02d.txt' % (p + 1)), 'w', encoding='utf-8') as w:
            for c in pick[p * a.limit:(p + 1) * a.limit]:
                cid = s(c['CardID'])
                snap[cid] = digest(c)
                w.write('=== %s | %s | %s | key %s\n' % (cid, s(c.get('Type')) or '-', s(c.get('Status')), s(c.get('Answer')) or '-'))
                w.write('Q: %s\n' % short(c.get('Question'), 900))
                for L in 'ABCD':
                    if s(c.get(L)):
                        w.write('%s: %s\n' % (L, short(c.get(L), 160)))
                if not any(s(c.get(L)) for L in 'ABCD'):
                    w.write('answer: %s\n' % short(c.get('Answer text'), 160))
                if s(c.get('Basis')):
                    w.write('Basis: %s\n' % short(c.get('Basis'), 350))
                w.write('src: %s %s\n' % (short(c.get('Source'), 80), s(c.get('Orig Q#'))))
                n = 0
                for t in twins.get(stem_key(c.get('Question')), []):
                    if t is c or n >= 3:
                        continue
                    n += 1
                    k = s(t.get('Answer'))
                    w.write('twin %s [%s] key %s: %s\n' % (s(t['CardID']), s(t.get('Status')), k or '-',
                                                          short(t.get(k[:1]) if k[:1] in 'ABCD' and k else t.get('Answer text'), 80)))
                w.write('\n')
    json.dump({'bank_mtime': os.path.getmtime(BANK), 'cards': snap}, open(os.path.join(work, 'snapshot.json'), 'w'), indent=0)
    print('Work folder: %s' % work)
    print('%d cards on %d page(s) of up to %d.%s' % (len(pick), pages, a.limit,
          (' Not in the bank: %s' % ', '.join(unknown[:20])) if unknown else ''))


if __name__ == '__main__':
    main()
