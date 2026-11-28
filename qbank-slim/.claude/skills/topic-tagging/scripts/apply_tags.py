#!/usr/bin/env python3
"""Apply Claude's topic-tagging decisions to MASTER Question Bank.xlsx.

usage:
  python apply_tags.py <work folder>          check only; prints counts and every problem
  python apply_tags.py <work folder> --go     write (through classify.apply_changes: backup
                                              in QBank App\\backups, undo record in
                                              classify\\applied-<time>.json) and lock the K cards

Decision files in the work folder (any that exist are read):
  dec-T*.txt   on Topic-NN.txt lines      "<i> Y"   take the suggestion
                                          "<i> K"   keep as it is (locks the card's topic)
                                          "<i> C TD1>Topic>Subtopic"   both wrong: this place
  dec-S*.txt   on Subtopic-NN.txt lines   "<i> Y" | "<i> K" | "<i> C Subtopic"
  dec-Y*.txt   on Type-NN.txt lines       "<i> Y" | "<i> K" | "<i> C Theory"
  tags.txt     hand filing (review.py cards):
               "<CardID> => TD1 > Topic > Subtopic"   (area short name or full name;
               two subtopics as "A; B", up to 5)
Lines starting with # are ignored.

Refusals (nothing is written while any remain):
  * a place not in TOPIC OUTLINE.md (area, topic under area, each subtopic under topic)
  * a card whose filing John set in the app (classify\\locked.json, a phone-edit time):
    app edits are authoritative and are never moved
  * a card that changed since the suggestion was made; decisions that do not cover
    every line of a page; a type not Theory / Problem solving / Direct answer
"""
import glob, json, os, re, shutil, sys, datetime

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))
QBANK = os.path.dirname(APP)
sys.path.insert(0, os.path.join(APP, 'tools'))
sys.path.insert(0, HERE)
import classify as C  # noqa: E402
from review import abbreviations, read_cards  # noqa: E402

BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, C.MASTER)
OUTDIR = os.path.join(APP, 'classify')
TYPES = {'Theory', 'Problem solving', 'Direct answer'}
WHAT = {'T': ('Topic', 'Topic'), 'S': ('Subtopic', 'Subtopic'), 'Y': ('Card type', 'Type')}


def read_dec(work, pref):
    dec = {}
    for fn in sorted(glob.glob(os.path.join(work, 'dec-%s*.txt' % pref))):
        for ln, line in enumerate(open(fn, encoding='utf-8'), 1):
            line = line.strip()
            if not line or line.startswith('#'):
                continue
            m = re.match(r'^(\d+)\s+([YKC])\b\s*(.*)$', line)
            if not m:
                raise SystemExit('%s line %d not understood: %s' % (os.path.basename(fn), ln, line[:60]))
            dec[int(m.group(1))] = (m.group(2), m.group(3).strip())
    return dec


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    work, go = sys.argv[1], '--go' in sys.argv
    tax = C.read_outline(QBANK)
    cards = {c['CardID']: c for c in read_cards()}
    ab = abbreviations(set(tax) | {c['Subject Area'] for c in cards.values()})
    full = {v: k for k, v in ab.items()}
    locks = C.load_json(os.path.join(OUTDIR, 'locked.json'), {})

    def phone_locked(cid, cols):
        L = locks.get(cid, {})
        return [c for c in cols if c in L and not str(L[c]).startswith('kept')]

    def place_ok(a, t, sub, subsub=''):
        if a not in tax:
            return 'area %r not in the outline' % a
        if t not in tax[a]:
            return 'topic %r not under %s' % (t, a)
        subs = [x.strip() for x in sub.split(';') if x.strip()]
        if len(subs) > 5:
            return 'more than 5 subtopics'
        for x in subs:
            if x not in tax[a][t]:
                return 'subtopic %r not under %s > %s' % (x, a, t)
        if subsub:
            sss = [x.strip() for x in subsub.split(';') if x.strip()]
            if len(sss) > 5:
                return 'more than 5 sub-subtopics'
            allowed = set()
            for x in subs:
                allowed.update(tax[a][t].get(x, []))
            for x in sss:
                if x not in allowed:
                    return 'sub-subtopic %r not under %s > %s > %s' % (x, a, t, sub)
        return ''

    props = C.load_json(os.path.join(work, 'last-proposals.json'), [])
    by = {(p['cid'], p['what']): p for p in props}
    problems, changes, keep_add = [], {}, {}
    counts = {'Y': 0, 'K': 0, 'C': 0, 'hand': 0}

    def add_change(cid, new, old, why):
        now = cards.get(cid)
        if now is None:
            problems.append('%s: %s not in the bank' % (why, cid)); return
        if any(now.get(k, '') != v for k, v in old.items()):
            problems.append('%s: %s changed since the suggestion was made' % (why, cid)); return
        lk = phone_locked(cid, list(new))
        if lk:
            problems.append('%s: %s - %s was set in the app; leave it' % (why, cid, '/'.join(lk))); return
        if all(now.get(k, '') == v for k, v in new.items()):
            return
        if cid in changes:
            changes[cid][0].update(new)
            for k, v in old.items():
                changes[cid][1].setdefault(k, v)
        else:
            changes[cid] = (dict(new), dict(old))

    topic_set = set()
    for pref in ('T', 'S', 'Y'):
        what, short = WHAT[pref]
        order_f = os.path.join(work, short + '-order.json')
        dec = read_dec(work, pref)
        if not dec:
            continue
        order = json.load(open(order_f))
        if sorted(dec) != list(range(len(order))):
            problems.append('%s: decisions cover %d of %d lines' % (short, len(dec), len(order)))
        for i, (kind, val) in sorted(dec.items()):
            if i >= len(order):
                continue
            cid = order[i]
            p = by.get((cid, what))
            why = '%s %d' % (short, i)
            if not p:
                problems.append('%s: no suggestion for %s' % (why, cid)); continue
            counts[kind] += 1
            if kind == 'K':
                keep_add.setdefault(cid, []).append(what); continue
            if what == 'Topic':
                if kind == 'Y':
                    new = {k: p['to'].get(k, '') for k in ('Subject Area', 'Topic', 'Subtopic')}
                else:
                    parts = [x.strip() for x in val.split('>')]
                    if len(parts) != 3:
                        problems.append('%s: write C AREA>Topic>Subtopic' % why); continue
                    new = {'Subject Area': full.get(parts[0], parts[0]), 'Topic': parts[1], 'Subtopic': parts[2]}
                old = {k: p['now'].get(k, '') for k in ('Subject Area', 'Topic', 'Subtopic')}
                e = place_ok(new['Subject Area'], new['Topic'], new['Subtopic'])
                if e:
                    problems.append('%s: %s' % (why, e)); continue
                topic_set.add(cid)
            elif what == 'Subtopic':
                if cid in topic_set:
                    continue                      # the topic decision already set the subtopic
                new = {'Subtopic': p['to'].get('Subtopic', '') if kind == 'Y' else val}
                old = {'Subtopic': p['now'].get('Subtopic', '')}
                c = cards.get(cid, {})
                e = place_ok(c.get('Subject Area', ''), c.get('Topic', ''), new['Subtopic'])
                if e:
                    problems.append('%s: %s' % (why, e)); continue
            else:
                new = {'Type': p['to'].get('Type', '') if kind == 'Y' else val}
                old = {'Type': p['now'].get('Type', '')}
                if new['Type'] not in TYPES:
                    problems.append('%s: type %r' % (why, new['Type'])); continue
            add_change(cid, new, old, why)

    tf = os.path.join(work, 'tags.txt')
    if os.path.exists(tf):
        for ln, line in enumerate(open(tf, encoding='utf-8'), 1):
            line = line.strip()
            if not line or line.startswith('#'):
                continue
            parts = [p.strip() for p in line.split('=>', 1)[1].split('>')] if '=>' in line else []
            if len(parts) not in (3, 4):
                problems.append('tags.txt line %d not understood' % ln); continue
            cid = line.split('=>', 1)[0].strip()
            a = full.get(parts[0], parts[0])
            t, sub = parts[1], parts[2]
            subsub = parts[3] if len(parts) == 4 else ''
            e = place_ok(a, t, sub, subsub)
            if e:
                problems.append('tags.txt line %d: %s' % (ln, e)); continue
            now = cards.get(cid)
            if not now:
                problems.append('tags.txt line %d: %s not in the bank' % (ln, cid)); continue
            counts['hand'] += 1
            new_d = {'Subject Area': a, 'Topic': t, 'Subtopic': sub}
            old_d = {k: now.get(k, '') for k in ('Subject Area', 'Topic', 'Subtopic')}
            if len(parts) == 4:
                new_d['Sub-subtopic'] = subsub
                old_d['Sub-subtopic'] = now.get('Sub-subtopic', '')
            add_change(cid, new_d, old_d, 'tags.txt line %d' % ln)

    print('Decisions: %d Y, %d K, %d C, %d filed by hand' % (counts['Y'], counts['K'], counts['C'], counts['hand']))
    print('Cards to change: %d; cards to lock (K): %d' % (len(changes), len(keep_add)))
    if problems:
        print('%d problems (nothing written):' % len(problems))
        for x in problems[:80]:
            print('  -', x)
        sys.exit(1)
    if not go:
        print('Check only. Run again with --go to write.')
        return
    if os.path.exists(os.path.join(QBANK, '~$' + C.MASTER)):
        sys.exit('The workbook is open in Excel. Close it first.')
    C.OUT = OUTDIR
    if changes:
        n, sk, bk = C.apply_changes([(cid, new, old) for cid, (new, old) in changes.items()], BANK)
        print('Written: %d, skipped (changed meanwhile): %d, backup: %s' % (n, sk, bk))
    if keep_add:
        kp = os.path.join(OUTDIR, 'keep.json')
        stamp = datetime.datetime.now().strftime('%Y%m%d-%H%M%S')
        shutil.copy2(kp, os.path.join(APP, 'backups', 'keep-pre-tags-%s.json' % stamp))
        keep = C.load_json(kp, {})
        for cid, whats in keep_add.items():
            for w in whats:
                if w not in keep.setdefault(cid, []):
                    keep[cid].append(w)
        C.save_json(kp, keep)
        print('keep.json now locks %d cards' % len(keep))


if __name__ == '__main__':
    main()
