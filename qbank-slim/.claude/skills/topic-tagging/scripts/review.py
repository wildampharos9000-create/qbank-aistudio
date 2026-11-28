#!/usr/bin/env python3
"""Write the review pages for topic tagging: compact lines Claude decides on.

Two kinds of work:

  python review.py suggestions [--work W]
      After the classifier (QBank App\\tools\\classify.py, CLASSIFY-CARDS.bat): one line
      per suggestion from classify\\last-proposals.json, with the card's question and
      answer. Pages of 150: Topic-NN.txt, Subtopic-NN.txt, Type-NN.txt.
      Decide in dec-T*.txt / dec-S*.txt / dec-Y*.txt (format in apply_tags.py).

  python review.py cards --blank | --off | --sheet "Refresher Set 6" | --ids-file F [--work W]
      Cards to file by hand: no topic (--blank), filed under a name the outline does not
      have (--off), one sheet (new cards), or a list. Pages Cards-NN.txt; decide in
      tags.txt. outline.txt holds the outline of only the subject areas involved.

  python review.py check
      Whole bank against TOPIC OUTLINE.md: how many cards are off it, listed in
      off-outline.txt in the work folder. Nothing is written to the workbook.

Area names are shortened on the pages (TD1, MD2, PPD ...; key at the top of each page).
"""
import argparse, datetime, json, os, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))
QBANK = os.path.dirname(APP)
sys.path.insert(0, os.path.join(APP, 'tools'))
import classify as C  # noqa: E402  (read_outline, s)

BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, C.MASTER)
OUTDIR = os.path.join(APP, 'classify')
WORK_ROOT = os.path.join(os.path.dirname(QBANK), '_Archive', 'Old work files')   # moved in W3
CID_RE = re.compile(r'\b(?:PIPE|MD|MESL|MATH)\|[^|\n]{1,60}\|\d+')
PAGE = 150


def abbreviations(areas):
    """Short names for subject areas: initials, plus a trailing number (Thermodynamics 1 -> T1)."""
    fixed = {'Thermodynamics 1': 'TD1', 'Thermodynamics 2': 'TD2', 'Power Plant Design with Renewable Energy': 'PPD',
             'Machine Design 1': 'MD1', 'Machine Design 2': 'MD2', 'Fluid Mechanics': 'FM', 'Fluid Machineries': 'FMach',
             'Refrigeration Systems': 'REF', 'Air-conditioning and Ventilation Systems': 'ACV',
             'Industrial Plant Engineering': 'IPE', 'Engineering Economics': 'EEcon', 'General Mathematics': 'GM',
             'Machine Shop Theory': 'MST', 'Machine Elements': 'ME', 'Heat Transfer': 'HT',
             'Physics for Engineers': 'PHYS', 'Computer-Aided Drafting': 'CAD',
             'Renewable Energy and Energy Management': 'REEM', 'Mechatronics Engineering': 'MECH'}
    ab = {}
    for a in sorted(areas):
        x = fixed.get(a) or (''.join(w[0] for w in re.findall(r'[A-Za-z]+', a) if w[0].isupper()) + ''.join(re.findall(r'\d+$', a)))
        while x in ab.values():
            x += 'x'
        ab[a] = x
    return ab


def write_ab(f, ab, used):
    f.write('# areas: ' + '; '.join('%s = %s' % (ab[a], a) for a in sorted(used)) + '\n\n')


def read_cards():
    import openpyxl
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    rows = wb[C.SHEET].iter_rows(values_only=True)
    hdr = [C.s(h) for h in next(rows)]
    out = []
    for r in rows:
        c = {h: C.s(r[i]) for i, h in enumerate(hdr)}
        if c.get('CardID'):
            out.append(c)
    wb.close()
    return out


def off_outline(c, tax):
    a, t = c['Subject Area'], c['Topic']
    if a not in tax:
        return 'area'
    if t not in tax[a]:
        return 'topic'
    subs = [x.strip() for x in c['Subtopic'].split(';') if x.strip()]
    for sub in subs:
        if sub not in tax[a][t]:
            return 'subtopic'
    subsubs = [x.strip() for x in c.get('Sub-subtopic', '').split(';') if x.strip()]
    if subsubs and subs:
        allowed = set()
        for sub in subs:
            allowed.update(tax[a][t].get(sub, []))
        for ss in subsubs:
            if ss not in allowed:
                return 'sub-subtopic'
    return ''


def short(t, n):
    t = re.sub(r'\s+', ' ', t or '')
    return t if len(t) <= n else t[:n - 3] + '...'


def answer(c):
    k = c.get('Answer', '')
    if k and all(L in 'ABCD' for L in k.split(',')):
        return ' / '.join(c.get(L, '') for L in k.split(','))
    return c.get('Answer text', '')


def workdir(a, name):
    w = a.work or os.path.join(WORK_ROOT, 'scripts-%s-tags-%s' % (datetime.date.today().strftime('%Y%m%d'), name))
    os.makedirs(w, exist_ok=True)
    return w


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser()
    ap.add_argument('mode', choices=['suggestions', 'cards', 'check'])
    ap.add_argument('--work', default='')
    ap.add_argument('--blank', action='store_true')
    ap.add_argument('--off', action='store_true')
    ap.add_argument('--sheet')
    ap.add_argument('--ids-file')
    a = ap.parse_args()
    tax = C.read_outline(QBANK)
    cards = read_cards()
    by = {c['CardID']: c for c in cards}
    ab = abbreviations(set(tax) | {c['Subject Area'] for c in cards})

    if a.mode == 'check':
        w = workdir(a, 'check')
        off = [(c, off_outline(c, tax)) for c in cards]
        off = [(c, why) for c, why in off if why]
        with open(os.path.join(w, 'off-outline.txt'), 'w', encoding='utf-8') as f:
            for c, why in off:
                f.write('%s | %s not in outline | %s > %s > %s\n' % (c['CardID'], why, c['Subject Area'], c['Topic'], c['Subtopic']))
        print('%d cards; %d off the outline (list: %s)' % (len(cards), len(off), os.path.join(w, 'off-outline.txt')))
        return

    if a.mode == 'suggestions':
        props = C.load_json(os.path.join(OUTDIR, 'last-proposals.json'), [])
        if not props:
            sys.exit('No classifier suggestions. Run CLASSIFY-CARDS.bat (or py tools\\classify.py) first.')
        w = workdir(a, 'suggestions')
        C.save_json(os.path.join(w, 'last-proposals.json'), props)
        counts = {}
        for what, pref in (('Topic', 'Topic'), ('Subtopic', 'Subtopic'), ('Card type', 'Type')):
            L = [p for p in props if p['what'] == what and p['cid'] in by]
            if what == 'Topic':
                L.sort(key=lambda p: (p['now'].get('Subject Area', ''), p['now'].get('Topic', ''), p['to'].get('Subject Area', ''), p['to'].get('Topic', '')))
            else:
                L.sort(key=lambda p: p['cid'])
            json.dump([p['cid'] for p in L], open(os.path.join(w, pref + '-order.json'), 'w'))
            counts[what] = len(L)
            for k in range(0, len(L), PAGE):
                with open(os.path.join(w, '%s-%02d.txt' % (pref, k // PAGE)), 'w', encoding='utf-8') as f:
                    if what == 'Topic':
                        write_ab(f, ab, {p['now'].get('Subject Area', '') for p in L[k:k + PAGE]} | {p['to'].get('Subject Area', '') for p in L[k:k + PAGE]} - {''})
                    for i in range(k, min(k + PAGE, len(L))):
                        p = L[i]
                        c = by[p['cid']]
                        nw, to = p['now'], p['to']
                        if what == 'Topic':
                            head = '%s>%s>%s ==> %s>%s>%s' % (ab.get(nw.get('Subject Area', ''), '?'), nw.get('Topic', ''), nw.get('Subtopic', ''),
                                                             ab.get(to.get('Subject Area', ''), '?'), to.get('Topic', ''), to.get('Subtopic', ''))
                        elif what == 'Subtopic':
                            head = '%s > %s: %s ==> %s' % (ab.get(c['Subject Area'], '?'), c['Topic'], nw.get('Subtopic', ''), to.get('Subtopic', ''))
                        else:
                            head = '%s ==> %s' % (nw.get('Type', '') or '(blank)', to.get('Type', ''))
                        f.write('%d| %s [%s]\n  Q: %s || A: %s\n' % (i, head, str(p.get('strength', p.get('tier', '')))[:1],
                                                                    short(c['Question'], 260), short(answer(c), 70)))
        print('Work folder: %s' % w)
        print('To decide: %s' % ', '.join('%d %s' % (n, k) for k, n in counts.items()))
        return

    # cards
    if a.blank:
        L, name = [c for c in cards if not c['Topic']], 'blank'
    elif a.off:
        L, name = [c for c in cards if off_outline(c, tax)], 'off'
    elif a.sheet:
        L, name = [c for c in cards if c.get('Sheet') == a.sheet], re.sub(r'[^A-Za-z0-9]+', '-', a.sheet).lower()
    elif a.ids_file:
        ids = set(m.group(0).strip() for m in CID_RE.finditer(open(a.ids_file, encoding='utf-8').read()))
        L, name = [c for c in cards if c['CardID'] in ids], 'list'
    else:
        sys.exit('cards: give --blank, --off, --sheet or --ids-file')
    if not L:
        sys.exit('No cards found.')
    w = workdir(a, name)
    areas = {c['Subject Area'] for c in L if c['Subject Area'] in tax}
    with open(os.path.join(w, 'outline.txt'), 'w', encoding='utf-8') as f:
        for ar in sorted(areas):
            f.write('### %s (%s)\n' % (ar, ab[ar]))
            for t, subs in tax[ar].items():
                f.write('- %s: %s\n' % (t, '; '.join(subs)))
            f.write('\n')
    for k in range(0, len(L), PAGE):
        with open(os.path.join(w, 'Cards-%02d.txt' % (k // PAGE)), 'w', encoding='utf-8') as f:
            write_ab(f, ab, {c['Subject Area'] for c in L[k:k + PAGE]} - {''})
            for c in L[k:k + PAGE]:
                f.write('%s | now %s > %s > %s%s\n  Q: %s || A: %s\n' % (
                    c['CardID'], ab.get(c['Subject Area'], c['Subject Area'] or '-'), c['Topic'] or '-', c['Subtopic'] or '-',
                    ('  (off: %s)' % off_outline(c, tax)) if c['Topic'] and off_outline(c, tax) else '',
                    short(c['Question'], 260), short(answer(c), 70)))
    print('Work folder: %s' % w)
    print('%d cards to file; outline of %d subject areas in outline.txt' % (len(L), len(areas)))


if __name__ == '__main__':
    main()
