#!/usr/bin/env python3
"""Work record for the QBANK project, written at the end of every sync.

Writes, in QBANK\\_CONTEXT:
  STATE.md                  what things are like right now (rewritten every run)
  logs\\auto-changes.md      one dated entry per run in which something changed:
                            app or tool files added / changed / removed, bank count,
                            app version on GitHub (appended, never rewritten)
  .state\\snapshot.json      what the last run saw (used to find the changes)

Free: no AI service, no network. Never fails the sync (always exits 0).
Run by hand:  py tools\\context.py
"""
import hashlib, json, os, re, sys, time, traceback
from datetime import datetime

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))   # QBank App
BANK = os.path.dirname(ROOT)                                           # QBANK
CTX = os.path.join(BANK, '_CONTEXT')
STATE_DIR = os.path.join(CTX, '.state')
LOGS = os.path.join(CTX, 'logs')
VAULT = os.path.join(os.path.dirname(BANK), 'READINGS')
STUDY = os.path.join(ROOT, 'study')   # reviewers and drills, outside the vault since 2026-11-24
WORKBOOK = os.path.join(BANK, 'MASTER Question Bank.xlsx')

# files whose fingerprints are tracked (relative to QBank App)
TRACK_DIRS = [('web/js', None), ('web/css', None), ('web/lib', None), ('tools', ('.py', '.js', '.ps1')),
              ('android-src', None)]
TRACK_FILES = ['web/index.html', 'intake-config.json', 'update-config.json', 'package.json']
SKIP_PARTS = {'__pycache__', 'node_modules'}


def now():
    return datetime.now().strftime('%Y-%m-%d %H:%M')


def md5(path):
    h = hashlib.md5()
    with open(path, 'rb') as f:
        for chunk in iter(lambda: f.read(1 << 20), b''):
            h.update(chunk)
    return h.hexdigest()


def fmt_time(ts):
    return datetime.fromtimestamp(ts).strftime('%Y-%m-%d %H:%M')


def read_text(path, limit=None):
    try:
        with open(path, 'r', encoding='utf-8', errors='replace') as f:
            return f.read() if limit is None else f.read(limit)
    except OSError:
        return None


# ---------------------------------------------------------------- collectors

def fingerprints():
    out = {}
    for d, exts in TRACK_DIRS:
        base = os.path.join(ROOT, d)
        if not os.path.isdir(base):
            continue
        for dp, dns, fns in os.walk(base):
            dns[:] = [x for x in dns if x not in SKIP_PARTS]
            for fn in fns:
                if fn.endswith('.bak') or (exts and not fn.endswith(exts)):
                    continue
                p = os.path.join(dp, fn)
                rel = os.path.relpath(p, ROOT).replace('\\', '/')
                out[rel] = p
    for rel in TRACK_FILES:
        p = os.path.join(ROOT, rel)
        if os.path.isfile(p):
            out[rel] = p
    for fn in os.listdir(ROOT):
        if fn.lower().endswith('.bat'):
            out[fn] = os.path.join(ROOT, fn)
    res = {}
    for rel, p in sorted(out.items()):
        try:
            st = os.stat(p)
            res[rel] = {'md5': md5(p), 'mtime': st.st_mtime, 'size': st.st_size}
        except OSError:
            pass
    return res


def bank_summary(prev):
    """Counts from the workbook; re-read only when the workbook changed."""
    if not os.path.isfile(WORKBOOK):
        return None
    mt = os.path.getmtime(WORKBOOK)
    if prev and prev.get('mtime') == mt:
        return prev
    try:
        import openpyxl
    except ImportError:
        return {'mtime': mt, 'error': 'openpyxl not installed'}
    try:
        wb = openpyxl.load_workbook(WORKBOOK, read_only=True, data_only=True)
        ws = wb['Questions']
        rows = ws.iter_rows(values_only=True)
        head = [str(h or '').strip() for h in next(rows)]
        ix = {h: i for i, h in enumerate(head)}
        total, by_group, by_status, by_type, sheets = 0, {}, {}, {}, set()
        for r in rows:
            cid = r[ix['CardID']] if 'CardID' in ix else None
            if not cid:
                continue
            total += 1
            g = str(r[ix['Group']] or '?') if 'Group' in ix else str(cid).split('|')[0]
            by_group[g] = by_group.get(g, 0) + 1
            if 'Status' in ix:
                s = str(r[ix['Status']] or '(blank)')
                by_status[s] = by_status.get(s, 0) + 1
            if 'Type' in ix:
                t = str(r[ix['Type']] or '(blank)')
                by_type[t] = by_type.get(t, 0) + 1
            if 'Sheet' in ix:
                sheets.add((g, str(r[ix['Sheet']] or '')))
        quarantine = None
        if '_QUARANTINE' in wb.sheetnames:
            quarantine = max(0, (wb['_QUARANTINE'].max_row or 1) - 1)
        wb.close()
        return {'mtime': mt, 'total': total, 'groups': by_group, 'status': by_status,
                'types': by_type, 'sheets': len(sheets), 'quarantine': quarantine}
    except Exception as e:  # workbook open in Excel, damaged, ...
        return {'mtime': mt, 'error': str(e)[:200]}


def app_version():
    m = os.path.join(ROOT, 'web', 'manifest.json')
    try:
        with open(m, encoding='utf-8') as f:
            j = json.load(f)
        return {'version': j.get('version'), 'built': j.get('built'), 'notes': j.get('notes'),
                'minShell': j.get('minShell'), 'files': len(j.get('files') or {})}
    except Exception:
        return None


def last_sync():
    t = read_text(os.path.join(ROOT, 'sync', 'last-sync.log'))
    if not t:
        return None
    fin = re.findall(r'Sync finished (OK|WITH PROBLEMS) at ([0-9-]+ [0-9:]+)', t)
    refused = len(re.findall(r'refused', t, re.I))
    return {'result': fin[-1][0] if fin else 'unfinished or running',
            'at': fin[-1][1] if fin else fmt_time(os.path.getmtime(os.path.join(ROOT, 'sync', 'last-sync.log'))),
            'refused_mentions': refused}


def phone_edits():
    p = os.path.join(ROOT, 'sync', 'phone-edits.json')
    try:
        with open(p, encoding='utf-8') as f:
            j = json.load(f)
        n = None
        if isinstance(j, dict):
            for k in ('edits', 'cards', 'changes'):
                if isinstance(j.get(k), (list, dict)):
                    n = len(j[k]); break
        elif isinstance(j, list):
            n = len(j)
        return {'at': fmt_time(os.path.getmtime(p)), 'count': n,
                'tagChanges': len(j.get('tagChanges') or []) if isinstance(j, dict) else None}
    except Exception:
        return None


def first_lines(path, pattern=None, n=1):
    t = read_text(path, 20000)
    if not t:
        return None
    lines = [l.strip() for l in t.splitlines() if l.strip() and not l.startswith('#')]
    if pattern:
        lines = [l for l in lines if re.search(pattern, l)]
    return lines[:n] or None


def reading_program():
    p = os.path.join(os.path.dirname(BANK), 'SOURCES', 'To extract', '_READ', 'STATUS.md')
    if not os.path.isfile(p):
        return None
    t = read_text(p, 4000) or ''
    upd = re.search(r'Updated ([0-9-]+ [0-9:]+)', t)
    q = re.search(r'Questions found: (\d+)\. Already in the bank: (\d+)\. New, waiting to be checked: (\d+)', t)
    return {'updated': upd.group(1) if upd else fmt_time(os.path.getmtime(p)),
            'found': q and int(q.group(1)), 'in_bank': q and int(q.group(2)), 'new': q and int(q.group(3))}


def classifier():
    p = os.path.join(ROOT, 'classify', 'STATUS.md')
    t = read_text(p)
    if not t:
        return None
    head = re.search(r'last run ([0-9-]+ [0-9:]+)', t)
    applied = re.search(r'Applied: ([^\n]+?)(?: Backup:|$)', t)
    return {'last_run': head.group(1) if head else fmt_time(os.path.getmtime(p)),
            'applied': applied.group(1).strip() if applied else None}


def latest_backup():
    d = os.path.join(ROOT, 'backups')
    try:
        fs = [f for f in os.listdir(d) if f.lower().endswith('.xlsx')]
    except OSError:
        return None
    if not fs:
        return None
    fs.sort(key=lambda f: os.path.getmtime(os.path.join(d, f)))
    return {'name': fs[-1], 'count': len(fs)}


def vault_counts():
    if not os.path.isdir(VAULT):
        return None
    packs = reviewers = drills = 0
    for dp, dns, fns in [w for top in (VAULT, STUDY) for w in os.walk(top)]:
        dns[:] = [x for x in dns if not x.startswith('.')]
        for fn in fns:
            if fn.endswith('.drill.json'):
                drills += 1
            elif fn.endswith('.md'):
                head = read_text(os.path.join(dp, fn), 600) or ''
                if not head.startswith('---'):
                    continue
                if re.search(r'^type:\s*reading-pack', head, re.M):
                    packs += 1
                elif re.search(r'^type:\s*reviewer', head, re.M):
                    reviewers += 1
    return {'reading_packs': packs, 'reviewers': reviewers, 'drills': drills}


# ---------------------------------------------------------------- writers

def diff(prev, cur):
    """Plain-language list of what changed since the last run."""
    out = []
    pf, cf = (prev or {}).get('files') or {}, cur['files']
    added = sorted(set(cf) - set(pf))
    removed = sorted(set(pf) - set(cf))
    changed = sorted(k for k in set(cf) & set(pf) if cf[k]['md5'] != pf[k]['md5'])
    if prev and pf:
        for k in added:
            out.append('- added `%s` (md5 %s)' % (k, cf[k]['md5']))
        for k in changed:
            out.append('- changed `%s` (md5 %s, was %s; file time %s)' % (
                k, cf[k]['md5'], pf[k]['md5'][:8], fmt_time(cf[k]['mtime'])))
        for k in removed:
            out.append('- removed `%s`' % k)
    pb, cb = (prev or {}).get('bank') or {}, cur.get('bank') or {}
    if pb.get('total') is not None and cb.get('total') is not None and pb['total'] != cb['total']:
        d = cb['total'] - pb['total']
        out.append('- bank: %d cards (%+d)' % (cb['total'], d))
        for g in sorted(set(pb.get('groups', {})) | set(cb.get('groups', {}))):
            a, b = pb.get('groups', {}).get(g, 0), cb.get('groups', {}).get(g, 0)
            if a != b:
                out.append('  - %s: %d -> %d' % (g, a, b))
    pa, ca = (prev or {}).get('app') or {}, cur.get('app') or {}
    if ca.get('version') and pa.get('version') and ca['version'] != pa['version']:
        out.append('- app published as version %s (was %s); note: %s' % (ca['version'], pa['version'], ca.get('notes')))
    pv, cv = (prev or {}).get('vault') or {}, cur.get('vault') or {}
    for k, name in (('reading_packs', 'reading packs'), ('reviewers', 'reviewers'), ('drills', 'drills')):
        if pv.get(k) is not None and cv.get(k) is not None and pv[k] != cv[k]:
            out.append('- vault %s: %d -> %d' % (name, pv[k], cv[k]))
    return out


def write_state(cur, changes):
    L = ['# STATE (written by tools\\context.py at %s; do not edit, it is rewritten every sync)' % now(), '']
    b = cur.get('bank')
    L.append('## Question bank (MASTER Question Bank.xlsx)')
    if not b:
        L.append('- workbook not found')
    elif b.get('error'):
        L.append('- could not read the workbook: %s' % b['error'])
    else:
        L.append('- **%d cards** in %d sheets; workbook saved %s' % (b['total'], b['sheets'], fmt_time(b['mtime'])))
        L.append('- by group: ' + ', '.join('%s %d' % kv for kv in sorted(b['groups'].items())))
        L.append('- by status: ' + ', '.join('%s %d' % kv for kv in sorted(b['status'].items(), key=lambda x: -x[1])))
        L.append('- by type: ' + ', '.join('%s %d' % kv for kv in sorted(b['types'].items(), key=lambda x: -x[1])))
        if b.get('quarantine') is not None:
            L.append('- _QUARANTINE sheet: %d rows' % b['quarantine'])
    bk = cur.get('backup')
    if bk:
        L.append('- newest backup: `backups\\%s` (%d backups kept)' % (bk['name'], bk['count']))
    L.append('')
    L.append('## App')
    a = cur.get('app')
    if a:
        L.append('- web/manifest.json version **%s** (built %s, minShell %s, %d files); note: %s' % (
            a['version'], a['built'], a['minShell'], a['files'], a['notes']))
        L.append('  (a direct publish from a chat puts a newer version on GitHub than this until the PC publishes again)')
    s = cur.get('sync')
    if s:
        L.append('- last background sync: %s at %s' % (s['result'], s['at']))
    p = cur.get('phone')
    if p:
        L.append('- phone-edits.json from %s: %s edits, %s tag changes' % (p['at'], p['count'], p['tagChanges']))
    L.append('')
    L.append('## Tools on the PC')
    r = cur.get('reading')
    if r:
        L.append('- reading program (To extract\\_READ\\STATUS.md, %s): %s questions found, %s already in the bank, %s new' % (
            r['updated'], r['found'], r['in_bank'], r['new']))
    c = cur.get('classifier')
    if c:
        L.append('- card classifier last run %s; %s' % (c['last_run'], c['applied'] or 'nothing applied'))
    v = cur.get('vault')
    if v:
        L.append('- study vault: %d reading packs, %d reviewers, %d drills' % (v['reading_packs'], v['reviewers'], v['drills']))
    L.append('')
    L.append('## Changes seen at this run')
    L.extend(changes or ['- none since the previous run'])
    L.append('')
    L.append('## File fingerprints (QBank App)')
    L.append('| File | md5 | Modified |')
    L.append('|---|---|---|')
    for k, f in cur['files'].items():
        L.append('| %s | %s | %s |' % (k, f['md5'], fmt_time(f['mtime'])))
    L.append('')
    with open(os.path.join(CTX, 'STATE.md'), 'w', encoding='utf-8', newline='\n') as f:
        f.write('\n'.join(L))


def append_log(changes, first):
    path = os.path.join(LOGS, 'auto-changes.md')
    new = not os.path.isfile(path)
    with open(path, 'a', encoding='utf-8', newline='\n') as f:
        if new:
            f.write('# Changes noticed by tools\\context.py\n\n'
                    'One entry per sync in which an app or tool file, the bank count, the app version '
                    'or the vault changed. Written by the script; newest at the bottom. The *why* of each '
                    'change is in the hand-written logs next to this file.\n')
        if first:
            f.write('\n## %s\n- first run: fingerprints recorded as the starting point\n' % now())
        elif changes:
            f.write('\n## %s\n%s\n' % (now(), '\n'.join(changes)))


def main():
    os.makedirs(STATE_DIR, exist_ok=True)
    os.makedirs(LOGS, exist_ok=True)
    snap_path = os.path.join(STATE_DIR, 'snapshot.json')
    prev = None
    if os.path.isfile(snap_path):
        try:
            with open(snap_path, encoding='utf-8') as f:
                prev = json.load(f)
        except Exception:
            prev = None
    t0 = time.time()
    cur = {'at': now(), 'files': fingerprints(), 'bank': bank_summary((prev or {}).get('bank')),
           'app': app_version(), 'sync': last_sync(), 'phone': phone_edits(), 'reading': reading_program(),
           'classifier': classifier(), 'backup': latest_backup(), 'vault': vault_counts()}
    changes = diff(prev, cur)
    write_state(cur, changes)
    append_log(changes, first=prev is None)
    tmp = snap_path + '.tmp'
    with open(tmp, 'w', encoding='utf-8') as f:
        json.dump(cur, f)
    os.replace(tmp, snap_path)
    print('Work record updated (_CONTEXT\\STATE.md): %d changes noticed, %.0f s.' % (len(changes), time.time() - t0))


if __name__ == '__main__':
    try:
        main()
    except Exception:
        print('The work record could not be updated (the sync is not affected):')
        traceback.print_exc()
    sys.exit(0)
