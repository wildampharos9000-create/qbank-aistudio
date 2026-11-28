#!/usr/bin/env python3
"""Turn the decisions on a worksheet into cards for card-builder's add_cards.py.

usage:
  python to_cards.py <work folder>

Reads  items.json      (written by queue.py)
       decisions.txt   (written by Claude, format below)
Writes cards.json      the new cards, in the form add_cards.py takes
       skipped.json    duplicates and skipped items, with the reason
and refuses (exit 1) unless every item is decided exactly once.

decisions.txt
-------------
Header lines (before the first @) set defaults for every card:
    sheet: Refresher Set 6          the new sheet's name (required)
    prefix: RS6-                    Orig Q# = prefix + item number in its file (default: none)
    source: <text>                  Source for every card (default: file name, and page if > 1)
One block per item; the first line names the item number from worksheet.txt:
    @ 12 dup PIPE|ALCO PIPE Refresher|45      same question, same numbers: not added
    @ 13 skip photo cut off, no data         not added; say why
    @ 14 new
    key: B                  letter(s); "B,D" when both are right. Default: the printed key
    file: like              copy Subject Area / Topic / Subtopic / Group from the like or near
                            card (this is the default when one exists), or give the place:
    file: Thermodynamics 1 > Ideal gas processes > Isothermal process
    group: PIPE             PIPE | MD | MESL (default: from the copied card, else from the area)
    type: Problem solving   Theory | Problem solving | Direct answer
                            (default: copied card's type, else Problem solving when the stem has numbers)
    status: CONFIRMED       or UNCHECKED (default CONFIRMED)
    grade: checked          the [bracket] grade of Basis. Default: "solved; no key printed" when
                            nothing was printed, "checked; key changed X -> Y" when key differs
                            from the printed one, else "checked"
    basis: one or two plain sentences: the rule or the computation in short   (required)
    set Question: ...       replace a field as read (Question, A, B, C, D, Answer text)
    set C: 13.71
Lines starting with # are ignored. A "set" or "basis" value runs to the end of its line.
"""
import collections, json, os, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))
QBANK = os.path.dirname(APP)
BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, 'MASTER Question Bank.xlsx')
FIELDS = {'Question', 'A', 'B', 'C', 'D', 'Answer text'}


def s(v):
    return '' if v is None else str(v).strip()


def parse(path):
    head, blocks, cur = {}, [], None
    for ln, raw in enumerate(open(path, encoding='utf-8'), 1):
        line = raw.rstrip('\n')
        if not line.strip() or line.lstrip().startswith('#'):
            continue
        m = re.match(r'^@\s*(\d+)\s+(new|dup|skip)\b\s*(.*)$', line.strip(), re.I)
        if m:
            cur = {'id': int(m.group(1)), 'do': m.group(2).lower(), 'arg': m.group(3).strip(), 'set': {}, 'line': ln}
            blocks.append(cur)
            continue
        m = re.match(r'^\s*set\s+(Question|A|B|C|D|Answer text)\s*:\s?(.*)$', line)
        if m and cur:
            cur['set'][m.group(1)] = m.group(2).strip()
            continue
        m = re.match(r'^\s*([a-z]+)\s*:\s?(.*)$', line)
        if not m:
            raise SystemExit('decisions.txt line %d not understood: %s' % (ln, line[:80]))
        k, v = m.group(1).lower(), m.group(2).strip()
        (cur if cur is not None else head)[k] = v
    return head, blocks


def bank_info():
    import openpyxl
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    rows = wb['Questions'].iter_rows(values_only=True)
    hdr = [s(h) for h in next(rows)]
    ix = {h: i for i, h in enumerate(hdr)}
    cards, area_group = {}, collections.defaultdict(collections.Counter)
    for r in rows:
        cid = s(r[ix['CardID']])
        if not cid:
            continue
        c = {k: s(r[ix[k]]) for k in ('Subject Area', 'Topic', 'Subtopic', 'Group', 'Type') if k in ix}
        c['Sub-subtopic'] = s(r[ix['Sub-subtopic']]) if 'Sub-subtopic' in ix else ''
        cards[cid] = c
        area_group[c['Subject Area']][c['Group']] += 1
    wb.close()
    return cards, {a: g.most_common(1)[0][0] for a, g in area_group.items()}


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    work = sys.argv[1]
    items = {it['id']: it for it in json.load(open(os.path.join(work, 'items.json'), encoding='utf-8'))}
    head, blocks = parse(os.path.join(work, 'decisions.txt'))
    errs = []
    if not head.get('sheet'):
        errs.append('header: "sheet:" is missing')
    seen = collections.Counter(b['id'] for b in blocks)
    for i, n in seen.items():
        if n > 1:
            errs.append('item %d decided %d times' % (i, n))
        if i not in items:
            errs.append('item %d is not on the worksheet' % i)
    missing = sorted(set(items) - set(seen))
    if missing:
        errs.append('%d items not decided: %s' % (len(missing), ', '.join(map(str, missing[:40]))))
    bank, area_group = bank_info()

    cards, skipped = [], []
    for b in blocks:
        it = items.get(b['id'])
        if not it:
            continue
        tag = 'item %d' % b['id']
        if b['do'] == 'dup':
            if b['arg'] not in bank:
                errs.append('%s: dup card %r is not in the bank' % (tag, b['arg']))
            skipped.append({'id': b['id'], 'file': it['file'], 'n': it.get('n'), 'why': 'duplicate of ' + b['arg']})
            continue
        if b['do'] == 'skip':
            if not b['arg']:
                errs.append('%s: skip needs a reason' % tag)
            skipped.append({'id': b['id'], 'file': it['file'], 'n': it.get('n'), 'why': b['arg']})
            continue
        c = {'Question': s(it.get('q'))}
        for L in 'ABCD':
            c[L] = s(it.get(L)) or None
        c['Answer text'] = None
        c.update({k: (v or None) for k, v in b['set'].items()})
        printed = s(it.get('key')).upper()
        key = s(b.get('key') or printed).upper().replace(' ', '')
        c['Answer'] = key or None
        opts = [L for L in 'ABCD' if s(c.get(L))]
        if opts and key:
            if any(L not in opts for L in key.split(',')):
                errs.append('%s: key %s points at an empty option' % (tag, key))
            elif not b['set'].get('Answer text'):
                c['Answer text'] = ' / '.join(s(c[L]) for L in key.split(','))
        # filing
        f = b.get('file', 'like')
        ref = None
        subsub = ''
        if f.lower() in ('like', 'near', 'same'):
            ref = bank.get(it.get('like') or '') or bank.get(it.get('near') or '')
            if not ref:
                errs.append('%s: no like/near card to copy the filing from; give "file: Area > Topic > Subtopic > Sub-subtopic"' % tag)
                continue
            area, topic, sub, subsub = ref['Subject Area'], ref['Topic'], ref['Subtopic'], ref.get('Sub-subtopic', '')
        else:
            parts = [x.strip() for x in f.split('>')]
            if len(parts) == 3:
                area, topic, sub = parts
            elif len(parts) == 4:
                area, topic, sub, subsub = parts
            else:
                errs.append('%s: file must be "Area > Topic > Subtopic" or "Area > Topic > Subtopic > Sub-subtopic"' % tag)
                continue
        group = b.get('group') or (ref['Group'] if ref else '') or area_group.get(area, '')
        typ = b.get('type') or (ref['Type'] if ref and ref['Type'] else '') or (
            'Problem solving' if re.search(r'\d', c['Question']) else 'Theory')
        status = (b.get('status') or 'CONFIRMED').upper()
        if b.get('grade'):
            grade = b['grade']
        elif not printed and key:
            grade = 'solved; no key printed'
        elif printed and key and key != printed:
            grade = 'checked; key changed %s -> %s' % (printed, key)
        else:
            grade = 'checked'
        if b['set'] and 'corrected' not in grade and 'rewritten' not in grade:
            errs.append('%s: text was changed ("set"); say so in grade, e.g. "checked; printed text corrected"' % tag)
        if len(b.get('basis', '')) < 25:
            errs.append('%s: basis missing or too short' % tag)
        page = it.get('p')
        parts = re.split(r'[\\/]', it['file'])
        source = head.get('source') or ('\\'.join(parts[-2:]) + (' p%s' % page if page and str(page) != '1' else ''))
        c.update({'Type': typ, 'Subject Area': area, 'Topic': topic, 'Subtopic': sub or None,
                  'Sub-subtopic': subsub or None, 'Group': group,
                  'Sheet': head.get('sheet', ''), 'Source': source,
                  'Orig Q#': '%s%s' % (head.get('prefix', ''), it.get('label') or it.get('n') or b['id']),
                  'Status': status, 'Basis': '[%s] %s' % (grade, b.get('basis', ''))})
        cards.append(c)

    json.dump(cards, open(os.path.join(work, 'cards.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)
    json.dump(skipped, open(os.path.join(work, 'skipped.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)
    st = collections.Counter(c['Status'] for c in cards)
    print('%d items: %d new cards (%s), %d duplicates, %d skipped' % (
        len(items), len(cards), ', '.join('%d %s' % (v, k) for k, v in st.items()) or 'none',
        sum(1 for x in skipped if x['why'].startswith('duplicate of')),
        sum(1 for x in skipped if not x['why'].startswith('duplicate of'))))
    if errs:
        print('%d problems:' % len(errs))
        for e in errs[:80]:
            print('  -', e)
        sys.exit(1)
    print('cards.json is ready. Next (from QBank App\\skills):')
    print('  python card-builder\\scripts\\add_cards.py "%s"' % os.path.join(work, 'cards.json'))


if __name__ == '__main__':
    main()
