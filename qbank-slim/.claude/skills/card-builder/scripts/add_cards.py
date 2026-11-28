#!/usr/bin/env python3
"""Add new cards to MASTER Question Bank.xlsx, safely.

usage:
  python add_cards.py cards.json                 check only (nothing is written)
  python add_cards.py cards.json --apply --tag X backup, then append the cards

cards.json is a list of objects with the bank's own column names:
  Question, A, B, C, D, Answer, Answer text, Type, Subject Area, Topic, Subtopic,
  Group, Sheet, Source, Orig Q#, Status, Basis      (Correction optional)
No. and CardID are filled in here (next number on that Group|Sheet); MY NOTES is
the Basis without its [bracket]; Flag stays empty.

Checks (any ERROR stops --apply):
  - required fields present; Group is PIPE | MD | MESL; Status is CONFIRMED | UNCHECKED;
    Type is Theory | Problem solving | Direct answer
  - Basis starts with a [bracket] grade, e.g. "[checked] ...", "[solved; no key printed] ..."
  - options: none, or at least two of A-D; Answer is a letter whose option is filled
  - Subject Area / Topic / each Subtopic (up to 5, joined with "; ") are in TOPIC OUTLINE.md
  - CardIDs unique against the bank and within the file
  - near-duplicates of bank cards (same words, 90 % or more) are listed as WARN with
    their CardID; same question with the same numbers must be dropped by hand
The workbook must not be open in Excel. The write is refused if the workbook
changed on disk after it was read (another thread or the sync wrote it).
"""
import argparse, datetime, json, os, re, shutil, sys

try:
    import openpyxl
except ImportError:
    sys.exit('openpyxl is missing: pip install openpyxl')

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))      # QBank App
QBANK = os.path.dirname(APP)
BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, 'MASTER Question Bank.xlsx')   # QB_BANK: a test copy
BACKUPS = os.path.join(os.path.dirname(BANK), 'backups') if os.environ.get('QB_BANK') else os.path.join(APP, 'backups')

GROUPS = {'PIPE', 'MD', 'MESL'}
STATUSES = {'CONFIRMED', 'UNCHECKED'}
TYPES = {'Theory', 'Problem solving', 'Direct answer'}
REQUIRED = ['Question', 'Type', 'Subject Area', 'Topic', 'Group', 'Sheet', 'Source', 'Status', 'Basis']


def read_outline(folder):
    """Subject Area -> Topic -> {Subtopic: [Sub-subtopic]} (same reader as tools/classify.py)."""
    path = os.path.join(folder, 'TOPIC OUTLINE.md')
    tax, area, topic, sub = {}, None, None, None
    for line in open(path, encoding='utf-8'):
        line = re.sub(r'\s*<!--.*?-->', '', line)
        m = re.match(r'^###\s+(.+?)\s*(?:\(\d+\))?\s*$', line)
        if m:
            area = m.group(1).strip(); tax.setdefault(area, {}); topic = sub = None; continue
        m = re.match(r'^-\s+\*\*(.+?)\*\*', line)
        if m and area:
            topic = m.group(1).strip(); tax[area].setdefault(topic, {}); sub = None; continue
        m = re.match(r'^ {2,6}-\s+(.+?)\s*(?:\(\d+\))?\s*$', line)
        if m and area and topic:
            sub = m.group(1).strip()
            tax[area][topic].setdefault(sub, [])
            continue
        m = re.match(r'^ {7,}-\s+(.+?)\s*(?:\(\d+\))?\s*$', line)
        if m and area and topic and sub:
            tax[area][topic][sub].append(m.group(1).strip())
    return tax


def words(s):
    return set(re.findall(r'[a-z0-9.]+', str(s or '').lower()))


def nums(text):
    t = re.sub(r'(?<=\d)[oO]|[oO](?=\d)', '0', str(text or ''))
    out = set()
    for m in re.finditer(r'(?<![A-Za-z0-9.])(-\s*)?(\d[\d,]*\.?\d*)', t):
        sign = '-' if m.group(1) else ''
        raw = m.group(2).replace(',', '').rstrip('.')
        if not raw:
            continue
        try:
            v = float(sign + raw)
            out.add('%.6g' % (0.0 if v == 0 else v))
        except ValueError:
            pass
    return frozenset(out)


def s(v):
    return '' if v is None else str(v).strip()


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('cards')
    ap.add_argument('--apply', action='store_true')
    ap.add_argument('--tag', default='cards', help='short name used in the backup file name')
    a = ap.parse_args()

    cards = json.load(open(a.cards, encoding='utf-8-sig'))
    if os.path.exists(os.path.join(QBANK, '~$MASTER Question Bank.xlsx')):
        sys.exit('ERROR the workbook is open in Excel; close it first')
    mtime = os.path.getmtime(BANK)
    tax = read_outline(QBANK)

    wb = openpyxl.load_workbook(BANK, read_only=True)
    ws = wb['Questions']
    rows = ws.iter_rows(values_only=True)
    hdr = list(next(rows))
    ids, maxno, bank = set(), {}, []
    for r in rows:
        d = dict(zip(hdr, r))
        cid = s(d['CardID'])
        ids.add(cid)
        key = s(d['Group']) + '|' + s(d['Sheet'])
        try:
            maxno[key] = max(maxno.get(key, 0), int(float(s(d['No.']) or 0)))
        except ValueError:
            pass
        bank.append((cid, words(d['Question']), nums(d['Question'])))
    wb.close()

    errs, warns, out = [], [], []
    for i, c in enumerate(cards, 1):
        tag = f'card {i} ({s(c.get("Orig Q#")) or s(c.get("Question"))[:40]})'
        for k in REQUIRED:
            if not s(c.get(k)):
                errs.append(f'{tag}: {k} is empty')
        if s(c.get('Group')) not in GROUPS:
            errs.append(f'{tag}: Group "{s(c.get("Group"))}" not PIPE/MD/MESL')
        if s(c.get('Status')) not in STATUSES:
            errs.append(f'{tag}: Status "{s(c.get("Status"))}" not CONFIRMED/UNCHECKED')
        if s(c.get('Type')) not in TYPES:
            errs.append(f'{tag}: Type "{s(c.get("Type"))}" not Theory/Problem solving/Direct answer')
        basis = s(c.get('Basis'))
        if basis and not re.match(r'^\[[^\]]+\]\s*\S', basis):
            errs.append(f'{tag}: Basis must start with a [grade] and then the reason')
        opts = [L for L in 'ABCD' if s(c.get(L))]
        ans = s(c.get('Answer')).upper()
        if len(opts) == 1:
            errs.append(f'{tag}: only one option filled')
        if opts and ans and any(L not in opts for L in re.findall(r'[A-D]', ans)):
            errs.append(f'{tag}: Answer {ans} points at an empty option')
        if opts and not ans:
            errs.append(f'{tag}: options but no Answer letter')
        if not opts and not s(c.get('Answer text')):
            errs.append(f'{tag}: no options and no Answer text')
        area, topic = s(c.get('Subject Area')), s(c.get('Topic'))
        if area not in tax:
            errs.append(f'{tag}: Subject Area "{area}" not in TOPIC OUTLINE.md')
        elif topic not in tax[area]:
            errs.append(f'{tag}: Topic "{topic}" not under {area} in TOPIC OUTLINE.md')
        else:
            subs = [x.strip() for x in s(c.get('Subtopic')).split(';') if x.strip()]
            if len(subs) > 5:
                errs.append(f'{tag}: more than 5 subtopics')
            for sub in subs:
                if sub not in tax[area][topic]:
                    errs.append(f'{tag}: Subtopic "{sub}" not under {area} > {topic}')
            subsubs = [x.strip() for x in s(c.get('Sub-subtopic')).split(';') if x.strip()]
            if len(subsubs) > 5:
                errs.append(f'{tag}: more than 5 sub-subtopics')
            if subsubs:
                allowed_ss = set()
                for sub in subs:
                    allowed_ss.update(tax[area][topic].get(sub, []))
                for ss in subsubs:
                    if ss not in allowed_ss:
                        errs.append(f'{tag}: Sub-subtopic "{ss}" not under {area} > {topic} > {s(c.get("Subtopic"))}')
        key = s(c.get('Group')) + '|' + s(c.get('Sheet'))
        maxno[key] = maxno.get(key, 0) + 1
        no = maxno[key]
        cid = f'{key}|{no}'
        if cid in ids:
            errs.append(f'{tag}: CardID {cid} already exists')
        ids.add(cid)
        w = words(c.get('Question'))
        if len(w) >= 4:
            cn = nums(c.get('Question'))
            hits = []
            for bid, bw, bn in bank:
                if bw:
                    sim = len(w & bw) / len(w | bw)
                    if sim >= 0.9:
                        hits.append((sim, bid, cn == bn))
            if hits:
                hits.sort(key=lambda x: (-x[0], x[1]))
                top3 = ', '.join(
                    f'{bid} ({sim:.0%}, {"same nums" if same_n else "diff nums"})'
                    for sim, bid, same_n in hits[:3]
                )
                warns.append(f'{tag}: near-duplicate of {top3}; drop it if the numbers are the same')
        row = {h: c.get(h) for h in hdr}
        row.update({'CardID': cid, 'No.': str(no), 'Flag': None,
                    'MY NOTES': re.sub(r'^\[[^\]]+\]\s*', '', basis) or None})
        out.append(row)

    for w in warns:
        print('WARN ', w)
    for e in errs:
        print('ERROR', e)
    print(f'{len(cards)} cards read, {len(errs)} errors, {len(warns)} warnings; '
          f'bank has {len(bank)} cards')
    if errs:
        sys.exit(1)
    if not a.apply:
        print('Check only. Run again with --apply --tag <name> to write.')
        return

    stamp = datetime.datetime.now().strftime('%Y%m%d-%H%M%S')
    os.makedirs(BACKUPS, exist_ok=True)
    backup = os.path.join(BACKUPS, f'master-pre-{a.tag}-{stamp}.xlsx')
    shutil.copy2(BANK, backup)
    wb = openpyxl.load_workbook(BANK)
    ws = wb['Questions']
    for row in out:
        ws.append([row.get(h) for h in hdr])
    if os.path.getmtime(BANK) != mtime:
        sys.exit('ERROR the workbook changed on disk while this ran; nothing written. Run again.')
    wb.save(BANK)
    print(f'Wrote {len(out)} cards ({out[0]["CardID"]} ... {out[-1]["CardID"]}). '
          f'Bank now {len(bank) + len(out)} cards. Backup: {backup}')


if __name__ == '__main__':
    main()
