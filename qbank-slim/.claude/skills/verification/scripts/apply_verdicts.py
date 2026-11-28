#!/usr/bin/env python3
"""Write verification verdicts into MASTER Question Bank.xlsx, safely.

usage:
  python apply_verdicts.py <work folder>                       check only; prints every change
  python apply_verdicts.py <work folder> --apply --tag <name>  backup, then write

Reads <work>\\verdicts.txt (format below) and <work>\\snapshot.json (from pick.py).
Writes <work>\\changes-<time>.txt: every field changed, old -> new, per card. Read it
back before closing: it is how a reason written onto the wrong card gets caught.

verdicts.txt: one block per card, opened by "@ <CardID>":
    @ PIPE|IBONG PIPE|98
    status: CONFIRMED          CONFIRMED (default) | UNCHECKED | UNKNOWN
    key: D                     only when the key changes; "B,D" when both are right
    grade: checked; printed text corrected     default: "checked"; a stem or option change needs
                                               corrected / rewritten / restored / completed /
                                               reworded / clarified in it; or
                                               "checked; key changed X -> Y" when key changes
    basis: one or two plain sentences: the rule or computation in short, and its source
    set Question: ...          replace a field (Question, A, B, C, D, Type, Correction)
    set D: 16.79 kW
    set Answer text: 12.5 kW   Direct answer cards only (Type = "Direct answer", no options,
                               Answer letter "-" or blank): fixes the printed answer. Needs
                               "corrected" or "rewritten" in grade, e.g.
                               grade: checked; printed answer corrected
                               Such a card takes no "key:" line; Answer is left as it is.
    quarantine: <why>          move the card to the _QUARANTINE sheet instead (nothing else needed)
Lines starting with # are ignored. "basis" and "set" values run to the end of the line.

Written per card: the set fields, Answer, Answer text (rebuilt from the key's options;
for a Direct answer card only what "set Answer text" says),
Status, Basis = "[grade] basis", MY NOTES = basis without the bracket. Flag is left alone.

Refusals (nothing is written while any remain):
  * a CardID not in the bank, or not in snapshot.json (verdicts only for picked cards),
    or a card that changed since pick.py read it
  * Status not one of the three words; basis missing or under 25 characters
  * a key letter whose option is empty; text changed with no "corrected"/"rewritten" in grade
  * "set Answer text" on a card whose Type is not Direct answer; "key:" on a Direct answer card
  * UNCHECKED with a basis that says the key is wrong (that is UNKNOWN, or fix the key)
  * the workbook changed on disk while this ran, or Excel holds it open
"""
import datetime, hashlib, json, os, re, shutil, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))
QBANK = os.path.dirname(APP)
BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, 'MASTER Question Bank.xlsx')
BACKUPS = os.path.join(os.path.dirname(BANK), 'backups') if os.environ.get('QB_BANK') else os.path.join(APP, 'backups')
SNAP = ['Question', 'A', 'B', 'C', 'D', 'Answer', 'Answer text', 'Status', 'Basis']
SETTABLE = ('Question', 'A', 'B', 'C', 'D', 'Type', 'Correction', 'Answer text')
STATUSES = ('CONFIRMED', 'UNCHECKED', 'UNKNOWN')


def s(v):
    return '' if v is None else str(v).strip()


def digest(get):
    return hashlib.md5('\x1f'.join(s(get(k)) for k in SNAP).encode('utf-8')).hexdigest()


def parse(path):
    blocks, cur = [], None
    for ln, raw in enumerate(open(path, encoding='utf-8'), 1):
        line = raw.rstrip('\n')
        if not line.strip() or line.lstrip().startswith('#'):
            continue
        m = re.match(r'^@\s*(.+?)\s*$', line)
        if m:
            cur = {'id': m.group(1), 'set': {}, 'line': ln}
            blocks.append(cur)
            continue
        if cur is None:
            raise SystemExit('verdicts.txt line %d: text before the first "@ CardID"' % ln)
        m = re.match(r'^\s*set\s+(%s)\s*:\s?(.*)$' % '|'.join(SETTABLE), line)
        if m:
            cur['set'][m.group(1)] = m.group(2).strip()
            continue
        m = re.match(r'^\s*(status|key|grade|basis|quarantine)\s*:\s?(.*)$', line, re.I)
        if not m:
            raise SystemExit('verdicts.txt line %d not understood: %s' % (ln, line[:80]))
        cur[m.group(1).lower()] = m.group(2).strip()
    return blocks


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    args = sys.argv[1:]
    if not args:
        sys.exit(__doc__)
    work, go = args[0], '--apply' in args
    tag = args[args.index('--tag') + 1] if '--tag' in args else 'verify'
    blocks = parse(os.path.join(work, 'verdicts.txt'))
    snap = json.load(open(os.path.join(work, 'snapshot.json')))['cards']
    if os.path.exists(os.path.join(os.path.dirname(BANK), '~$' + os.path.basename(BANK))):
        sys.exit('The workbook is open in Excel. Close it first.')

    import openpyxl
    from openpyxl.styles import Alignment
    mtime = os.path.getmtime(BANK)
    wb = openpyxl.load_workbook(BANK)
    ws = wb['Questions']
    col = {s(c.value): c.column for c in ws[1]}
    rowof = {s(ws.cell(r, 1).value): r for r in range(2, ws.max_row + 1) if ws.cell(r, 1).value}
    WRAP = Alignment(wrap_text=True, vertical='top')

    errs, plan, seen = [], [], set()
    for b in blocks:
        cid = b['id']
        tagc = '%s (line %d)' % (cid, b['line'])
        if cid in seen:
            errs.append('%s: decided twice' % tagc); continue
        seen.add(cid)
        r = rowof.get(cid)
        if not r:
            errs.append('%s: not in the bank' % tagc); continue
        get = lambda k, r=r: ws.cell(r, col[k]).value if k in col else None
        if cid not in snap:
            errs.append('%s: not picked by pick.py (not in snapshot.json)' % tagc); continue
        if snap[cid] != digest(get):
            errs.append('%s: card changed since pick.py read it; pick it again' % tagc); continue
        if 'quarantine' in b:
            if len(b['quarantine']) < 25:
                errs.append('%s: say why it is quarantined' % tagc)
            plan.append((cid, r, None, b)); continue
        status = (b.get('status') or 'CONFIRMED').upper()
        if status not in STATUSES:
            errs.append('%s: status %r' % (tagc, status))
        basis = b.get('basis', '')
        if len(basis) < 25:
            errs.append('%s: basis missing or too short' % tagc)
        new = dict(b['set'])
        old_key = s(get('Answer')).upper()
        key = s(b.get('key') or old_key).upper().replace(' ', '')
        opts = {L: s(new.get(L, get(L))) for L in 'ABCD'}
        direct = s(get('Type')).lower() == 'direct answer'
        if 'Answer text' in new and not direct:
            errs.append('%s: "set Answer text" only works on Direct answer cards' % tagc)
        if direct and b.get('key'):
            errs.append('%s: Direct answer card takes no "key:" line; use "set Answer text"' % tagc)
        if direct:
            key = old_key
        elif key:
            if any(not opts.get(L) for L in key.split(',')):
                errs.append('%s: key %s points at an empty option' % (tagc, key))
            else:
                new['Answer'] = key
                if any(opts.values()):
                    new['Answer text'] = ' / '.join(opts[L] for L in key.split(','))
        grade = b.get('grade') or ('checked; key changed %s -> %s' % (old_key or '-', key) if key != old_key else 'checked')
        if key != old_key and 'key changed' not in grade and 'accepted' not in grade:
            errs.append('%s: key changes %s -> %s but grade does not say "key changed"' % (tagc, old_key, key))
        at_changed = 'Answer text' in b['set'] and s(b['set']['Answer text']) != s(get('Answer text'))
        if (at_changed or any(k in b['set'] for k in ('Question', 'A', 'B', 'C', 'D'))) and not re.search(r'corrected|rewritten|restored|completed|reworded|clarified', grade):
            errs.append('%s: text changed; say so in grade ("printed text corrected", "option C rewritten")' % tagc)
        if status == 'UNCHECKED' and re.search(r'\b(key|answer) is wrong\b|\bwrong key\b', basis, re.I):
            errs.append('%s: UNCHECKED but the basis says the key is wrong: fix the key, or use UNKNOWN' % tagc)
        new['Status'] = status
        new['Basis'] = '[%s] %s' % (grade, basis)
        new['MY NOTES'] = basis
        plan.append((cid, r, new, b))

    lines, nq = [], 0
    for cid, r, new, b in plan:
        if new is None:
            lines.append('== %s -> _QUARANTINE: %s' % (cid, b['quarantine']))
            continue
        lines.append('== %s' % cid)
        for k, v in new.items():
            if k not in col:
                errs.append('%s: column %r not in the workbook' % (cid, k)); continue
            o = ws.cell(r, col[k]).value
            if s(o) != s(v):
                lines.append('   %s: %r -> %r' % (k, s(o)[:90], s(v)[:90]))
    print('\n'.join(lines[:400]))
    print('\n%d verdicts: %d to write, %d to quarantine.' % (len(plan), sum(1 for p in plan if p[2]), sum(1 for p in plan if not p[2])))
    if errs:
        print('%d problems (nothing written):' % len(errs))
        for e in errs[:80]:
            print('  -', e)
        sys.exit(1)
    if not go:
        print('Check only. Run again with --apply --tag <name> to write.')
        return

    for cid, r, new, b in plan:
        if new:
            for k, v in new.items():
                ws.cell(r, col[k]).value = v if s(v) else None
                ws.cell(r, col[k]).alignment = WRAP
    qrows = sorted((r for cid, r, new, b in plan if new is None), reverse=True)
    if qrows:
        qs = wb['_QUARANTINE']
        for cid, r, new, b in sorted(((p for p in plan if p[2] is None)), key=lambda p: -p[1]):
            vals = [ws.cell(r, c).value for c in range(1, ws.max_column + 1)]
            vals[col['Answer'] - 1] = None
            vals[col['Answer text'] - 1] = None
            vals[col['Status'] - 1] = 'UNKNOWN'
            vals[col['Basis'] - 1] = '[quarantined %s] %s' % (datetime.date.today().isoformat(), b['quarantine'])
            qs.append(vals)
            ws.delete_rows(r, 1)
    if os.path.getmtime(BANK) != mtime:
        sys.exit('The workbook changed on disk while this ran (sync or another thread). Nothing written; run again.')
    stamp = datetime.datetime.now().strftime('%Y%m%d-%H%M%S')
    os.makedirs(BACKUPS, exist_ok=True)
    backup = os.path.join(BACKUPS, 'master-pre-%s-%s.xlsx' % (tag, stamp))
    shutil.copy2(BANK, backup)
    wb.save(BANK)
    with open(os.path.join(work, 'changes-%s.txt' % stamp), 'w', encoding='utf-8') as f:
        f.write('\n'.join(lines) + '\n')
    print('Written. Backup: %s' % backup)
    print('Change list: %s' % os.path.join(work, 'changes-%s.txt' % stamp))


if __name__ == '__main__':
    main()
