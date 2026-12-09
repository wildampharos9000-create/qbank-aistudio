#!/usr/bin/env python3
"""Refresh the app's bundled study content from a checkout of the main qbank repository.

    python3 tools/sync_from_qbank.py /path/to/qbank

The main repository stays the source of truth for cards, notes and drills. This script
copies what the native app reads into app/src/main/assets/ and writes the small index
files the app's loaders expect:

    assets/bank/<Subject>.json + bank_index.json      question cards (copied as is)
    assets/notes/... + notes_index.json               course overviews and reading packs
    assets/drills/drill_packs.json                    lesson drills + topic drill bank

The drill file is normalised here, so the Kotlin side only parses one shape: every
numeric item has "parts", every variable is a {min,max,step,pick,exact} object, every
answer "value" is an expression string, and solving guides arrive as Markdown.

Reading packs are recognised by their front matter (`type: reading-pack`), not by a code in
the file name (the M1.2 / P3A.4 codes were dropped in the main repository on 2026-12-06). Their
reading order inside a course comes from the `needs:` links in each pack's front matter.

Figures (Images/ folders) are not copied: there are about a thousand of them and
AI Studio refuses projects with that many files. The reader shows a placeholder.
"""
import json
import os
import re
import shutil
import sys
from collections import Counter

HERE = os.path.dirname(os.path.abspath(__file__))
APP_ASSETS = os.path.join(HERE, '..', 'app', 'src', 'main', 'assets')

GROUP_OF_FOLDER = {
    'Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)': 'MESL',
    'Power and Industrial Plant Engineering (PIPE)': 'PIPE',
    'Machine Design, Materials and Shop Practice (MDSP)': 'MDSP',
    'Other Subjects': 'Other',
}
GROUP_ORDER = {'MESL': 0, 'PIPE': 1, 'MDSP': 2, 'Other': 3, '': 4}
PACK_NAME = re.compile(r'^([A-Z][0-9A-Z]*)\.(\d+)\s+(.+)\.md$')
PACK_TYPES = {'reading-pack', 'pack', 'reviewer'}
TIERS = ['easy', 'average', 'difficult', 'exam']


def read_json(path):
    with open(path, encoding='utf-8') as f:
        return json.load(f)


def write_json(path, obj, indent=None):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=indent)
        f.write('\n')


def frontmatter(text):
    """Flat key: value pairs from a YAML header (lists and nested values are skipped)."""
    text = text.lstrip('\ufeff')
    if not text.startswith('---'):
        return {}
    end = text.find('\n---', 3)
    if end < 0:
        return {}
    out = {}
    for line in text[3:end].splitlines():
        m = re.match(r'^([A-Za-z][\w-]*):\s*(.*)$', line)
        if m and m.group(2).strip():
            out[m.group(1)] = m.group(2).strip().strip('"').strip("'")
    return out


def needs_of(text):
    """Titles listed under `needs:` in the YAML header, e.g. - "[[Fluid Statics]]"."""
    text = text.lstrip('\ufeff')
    if not text.startswith('---'):
        return []
    end = text.find('\n---', 3)
    if end < 0:
        return []
    out, inside = [], False
    for line in text[3:end].splitlines():
        if re.match(r'^needs:\s*$', line):
            inside = True
            continue
        if inside:
            m = re.match(r'^\s+-\s*(.+?)\s*$', line)
            if not m:
                break
            t = m.group(1).strip('"').strip("'")
            t = re.sub(r'^\[\[|\]\]$', '', t).split('|')[0].split('#')[0].strip()
            if t:
                out.append(t)
    return out


def reading_order(titles, needs):
    """Order a course's pack titles so each pack comes after the packs it needs.

    Packs with no (known) prerequisite come first; ties keep alphabetical order, and a cycle
    never loops: whatever is left is appended alphabetically.
    """
    pending = sorted(titles, key=str.lower)
    known = set(pending)
    done, ordered = set(), []
    while pending:
        ready = [t for t in pending if all(n in done or n not in known or n == t for n in needs.get(t, []))]
        if not ready:
            ordered.extend(pending)
            break
        t = ready[0]
        ordered.append(t)
        done.add(t)
        pending.remove(t)
    return {t: i + 1 for i, t in enumerate(ordered)}


def prune(dst_dir, keep_rel, suffixes):
    """Delete files under dst_dir that the main repository no longer has (renamed or removed),
    so the app never shows a stale copy next to the new one. Empty folders go too."""
    removed = 0
    for root, _dirs, files in os.walk(dst_dir):
        for name in files:
            full = os.path.join(root, name)
            rel = os.path.relpath(full, dst_dir).replace(os.sep, '/')
            if name.endswith(suffixes) and rel not in keep_rel:
                os.remove(full)
                removed += 1
    for root, dirs, files in os.walk(dst_dir, topdown=False):
        if root != dst_dir and not os.listdir(root):
            os.rmdir(root)
    return removed


# ---------------------------------------------------------------- bank
# Board groups follow TOPIC OUTLINE.md ("> Group:" under each subject). A card's own
# "group" in the main repo is the workbook sheet it came from (MD, PIPE, MESL), which is
# not the same thing: Thermodynamics 1 cards from a MESL sheet are still PIPE, and the
# outline calls the machine design group MDSP, never MD. The app filters by "group", so
# it is rewritten here to the board group and the sheet group is kept as "sourceGroup".
def outline_groups(path):
    groups, cur = {}, None
    with open(path, encoding='utf-8') as f:
        for line in f:
            m = re.match(r'^### (.+?)\s+\(\d+\)\s*$', line)
            if m:
                cur = m.group(1).strip()
                continue
            m = re.match(r'^> Group:\s*(\w+)', line)
            if m and cur:
                groups[cur] = m.group(1)
    return groups


def board_group(card, file_subject, groups):
    g = groups.get(card.get('subjectArea') or '') or groups.get(file_subject)
    if g:
        return g
    sheet = card.get('sourceGroup') or card.get('group') or 'OTHER'
    return 'MDSP' if sheet == 'MD' else sheet


def write_cards(path, cards):
    # Same layout as the main repo: one card per line.
    with open(path, 'w', encoding='utf-8') as f:
        f.write('[\n' + ',\n'.join(json.dumps(c, ensure_ascii=False, separators=(',', ':')) for c in cards) + '\n]\n')


def regroup_bank(dst_dir, groups):
    subjects, total = [], 0
    for name in sorted(os.listdir(dst_dir)):
        if not name.endswith('.json') or name == 'bank_index.json':
            continue
        path = os.path.join(dst_dir, name)
        cards = read_json(path)
        for c in cards:
            c.setdefault('sourceGroup', c.get('group') or 'OTHER')
            c['group'] = board_group(c, name[:-5], groups)
        write_cards(path, cards)
        counts = Counter(c['group'] for c in cards)
        subjects.append({
            'file': name,
            'subject': name[:-5],
            'group': groups.get(name[:-5]) or (counts.most_common(1)[0][0] if counts else 'OTHER'),
            'count': len(cards),
        })
        total += len(cards)
    write_json(os.path.join(dst_dir, 'bank_index.json'), {'totalCards': total, 'subjects': subjects}, indent=2)
    return total, len(subjects)


def sync_bank(src):
    src_dir = os.path.join(src, 'bank')
    dst_dir = os.path.join(APP_ASSETS, 'bank')
    os.makedirs(dst_dir, exist_ok=True)
    outline = os.path.join(src, 'TOPIC OUTLINE.md')  # the filing order comes from the main repository
    if os.path.isfile(outline):
        shutil.copyfile(outline, os.path.join(APP_ASSETS, 'topic_outline.md'))
    names = [n for n in sorted(os.listdir(src_dir)) if n.endswith('.json') and n != 'bank_index.json']
    for name in names:
        shutil.copyfile(os.path.join(src_dir, name), os.path.join(dst_dir, name))
    prune(dst_dir, set(names) | {'bank_index.json'}, ('.json',))
    return regroup_bank(dst_dir, outline_groups(os.path.join(APP_ASSETS, 'topic_outline.md')))


# ---------------------------------------------------------------- notes
def note_entry(rel, text, kind):
    fm = frontmatter(text)
    parts = rel.split('/')
    top = parts[0] if len(parts) > 1 else ''
    course = parts[1] if len(parts) > 2 else ''
    group = fm.get('board-subject') or GROUP_OF_FOLDER.get(top, '')
    if group not in GROUP_ORDER:
        group = GROUP_OF_FOLDER.get(top, '')
    title = os.path.splitext(parts[-1])[0]
    lesson = 0
    m = PACK_NAME.match(parts[-1])  # old-style "M1.2 Title.md" names still carry their number
    if m:
        lesson = int(m.group(2))
    return {
        'path': rel,
        'title': title,
        'subject': course,
        'boardGroup': group,
        'semester': fm.get('semester', ''),
        'type': kind,
        'folder': '/'.join(parts[:-1]),
        '_lesson': lesson,
    }


def sync_notes(src):
    src_dir = os.path.join(src, 'notes')
    dst_dir = os.path.join(APP_ASSETS, 'notes')
    picked = []  # (relative path, kind)
    for name in sorted(os.listdir(src_dir)):
        if name.endswith('.md'):
            kind = 'scratch' if name == 'Scratchpad.md' else 'index'
            picked.append((name, kind))
    for top in sorted(os.listdir(src_dir)):
        top_dir = os.path.join(src_dir, top)
        if top not in GROUP_OF_FOLDER or not os.path.isdir(top_dir):
            continue
        for course in sorted(os.listdir(top_dir)):
            course_dir = os.path.join(top_dir, course)
            if not os.path.isdir(course_dir):
                continue
            for name in sorted(os.listdir(course_dir)):
                rel = '/'.join([top, course, name])
                if not name.endswith('.md'):
                    continue
                if name.endswith('Overview.md'):  # "Course Overview.md" or "<Course> Overview.md"
                    picked.append((rel, 'overview'))
                elif PACK_NAME.match(name):
                    picked.append((rel, 'pack'))
                else:
                    with open(os.path.join(course_dir, name), encoding='utf-8') as f:
                        if frontmatter(f.read()).get('type') in PACK_TYPES:
                            picked.append((rel, 'pack'))

    # Reading order of the packs in each course, from their `needs:` links.
    course_titles, course_needs = {}, {}
    for rel, kind in picked:
        if kind == 'pack':
            with open(os.path.join(src_dir, *rel.split('/')), encoding='utf-8') as f:
                text = f.read()
            course = rel.rsplit('/', 1)[0]
            title = os.path.splitext(rel.rsplit('/', 1)[1])[0]
            course_titles.setdefault(course, []).append(title)
            course_needs.setdefault(course, {})[title] = needs_of(text)
    order_of = {c: reading_order(t, course_needs[c]) for c, t in course_titles.items()}

    prune(dst_dir, {rel for rel, _ in picked} | {'notes_index.json'}, ('.md', '.json'))

    entries = []
    for rel, kind in picked:
        src_path = os.path.join(src_dir, *rel.split('/'))
        with open(src_path, encoding='utf-8') as f:
            text = f.read()
        dst_path = os.path.join(dst_dir, *rel.split('/'))
        os.makedirs(os.path.dirname(dst_path), exist_ok=True)
        shutil.copyfile(src_path, dst_path)  # byte copy keeps the source line endings
        entry = note_entry(rel, text, kind)
        if kind == 'pack' and not entry['_lesson']:
            entry['_lesson'] = order_of[rel.rsplit('/', 1)[0]][entry['title']]
        entries.append(entry)

    # Root pages first, then board group, course and lesson number (overview is lesson 0).
    def key(e):
        root = 0 if not e['folder'] else 1
        return (root, GROUP_ORDER.get(e['boardGroup'], 9), e['subject'].lower(),
                0 if e['type'] == 'overview' else 1, e['_lesson'], e['title'].lower())
    entries.sort(key=key)
    for e in entries:
        del e['_lesson']
    write_json(os.path.join(dst_dir, 'notes_index.json'), {'totalNotes': len(entries), 'notes': entries}, indent=2)
    return Counter(e['type'] for e in entries)


# ---------------------------------------------------------------- drills
def norm_var(spec):
    if isinstance(spec, (int, float)):
        return {'pick': [spec]}
    out = {}
    for k in ('min', 'max', 'step', 'pick', 'exact'):  # each variable is drawn on its own, order is free
        if k in spec:
            out[k] = spec[k]
    return out


def norm_answer(a):
    v = a.get('value', '')
    return {
        'label': a.get('label', ''),
        'value': v if isinstance(v, str) else repr(v),
        'unit': a.get('unit', ''),
        'dp': a.get('dp'),
        'tol': a.get('tol', 0.01),
        'int': bool(a.get('int', False)),
    }


def norm_item(raw, section='', tier='', default_hint=''):
    kind = raw.get('type') or 'numeric'
    item = {'id': raw['id'], 'type': kind, 'section': section, 'tier': tier, 'title': raw.get('title', '')}
    if kind == 'recall':
        item['stem'] = raw.get('ask', '')
        item['reveal'] = raw.get('reveal', '')
        return item
    parts = raw.get('parts')
    if not parts:
        parts = [{'ask': raw.get('ask', ''), 'hint': raw.get('hint', ''), 'work': raw.get('work', ''),
                  'answers': [raw['ans']] if 'ans' in raw else []}]
    item['stem'] = raw.get('stem', '')
    item['given'] = raw.get('given', '')
    item['vars'] = {k: norm_var(v) for k, v in (raw.get('vars') or {}).items()}
    # a list of [name, formula] pairs: order matters (later formulas use earlier ones) and
    # JSON objects do not keep key order once parsed on Android
    item['calc'] = [[k, v] for k, v in (raw.get('calc') or {}).items()]
    item['ensure'] = raw.get('ensure') or []
    item['parts'] = [{
        'ask': p.get('ask', ''),
        'hint': p.get('hint') or default_hint,
        'work': p.get('work', ''),
        'answers': [norm_answer(a) for a in p.get('answers', [])],
    } for p in parts]
    return item


def guide_markdown(guide):
    if isinstance(guide, str):
        return guide.strip()
    out = []
    for g in guide or []:
        if g.get('title'):
            out.append('## ' + g['title'])
        if g.get('spot'):
            out.append('**Spot it.** ' + g['spot'])
        steps = g.get('steps') or []
        if steps:
            out.append('**3-minute steps**')
            out.append('\n'.join('%d. %s' % (i + 1, s) for i, s in enumerate(steps)))
        if g.get('traps'):
            out.append('> **Traps and conventions.** ' + g['traps'])
        if g.get('check'):
            out.append('**Sanity check.** ' + g['check'])
    return '\n\n'.join(out)


def lesson_number(text):
    m = re.search(r'(\d+(?:\.\d+)?)', text or '')
    return float(m.group(1)) if m else 999.0


def sync_drills(src, group_of_course):
    app = os.path.join(src, 'QBank App')
    packs = []

    study = os.path.join(app, 'study')
    for course in sorted(os.listdir(study)) if os.path.isdir(study) else []:
        cdir = os.path.join(study, course)
        if not os.path.isdir(cdir):
            continue
        for name in sorted(os.listdir(cdir)):
            if not name.endswith('.drill.json'):
                continue
            d = read_json(os.path.join(cdir, name))
            items, formulas = [], []
            for sec in d.get('sections', []):
                title = sec.get('title', '')
                for raw in sec.get('items', []):
                    item = norm_item(raw, section=title)
                    items.append(item)
                    if item['type'] == 'recall' and 'formula' in title.lower():
                        formulas.append({'name': item['stem'], 'tex': item['reveal']})
            subject = d.get('subject') or course
            packs.append({
                'id': d['id'], 'kind': 'lesson', 'title': d.get('title', d['id']),
                'subject': subject, 'boardGroup': group_of_course.get(subject, ''),
                'lesson': d.get('lesson', ''), 'order': lesson_number(d.get('lesson')),
                'guide': '', 'formulas': formulas, 'items': items,
            })

    bank = os.path.join(app, 'drillbank')
    for name in sorted(os.listdir(bank)) if os.path.isdir(bank) else []:
        if not name.endswith('.json'):
            continue
        t = read_json(os.path.join(bank, name))
        fmap = {f['id']: f for f in t.get('formulas', [])}
        items = []
        for raw in t.get('items', []):
            refs = [fmap[i] for i in raw.get('f', []) if i in fmap]
            hint = '\n\n'.join('**%s**: %s' % (f['name'], ('$$%s$$' % f['tex']) if f.get('tex') else f.get('md', ''))
                               for f in refs)
            items.append(norm_item(raw, tier=raw.get('tier', 'easy'), default_hint=hint))
        items.sort(key=lambda it: TIERS.index(it['tier']) if it['tier'] in TIERS else 9)
        subject = t.get('subject', '')
        packs.append({
            'id': 'bank-' + t['id'], 'kind': 'topic', 'title': t.get('title', t['id']),
            'subject': subject, 'boardGroup': group_of_course.get(subject, ''),
            'lesson': t.get('lesson', ''), 'order': float(t.get('order', 999)),
            'guide': guide_markdown(t.get('solvingGuide')),
            'formulas': [{'name': f.get('name', ''), 'tex': ('$%s$' % f['tex']) if f.get('tex') else f.get('md', '')}
                         for f in t.get('formulas', [])],
            'items': items,
        })

    packs.sort(key=lambda p: (GROUP_ORDER.get(p['boardGroup'], 9), p['subject'], p['kind'], p['order'], p['title']))
    write_json(os.path.join(APP_ASSETS, 'drills', 'drill_packs.json'), {'packs': packs})
    return Counter(p['kind'] for p in packs), sum(len(p['items']) for p in packs)


def main():
    if sys.argv[1:] == ['--regroup']:
        # Rewrite board groups in the bundled bank only (no qbank checkout needed).
        print('Bank: %d cards in %d subject files' % regroup_bank(
            os.path.join(APP_ASSETS, 'bank'), outline_groups(os.path.join(APP_ASSETS, 'topic_outline.md'))))
        return
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    src = os.path.abspath(sys.argv[1])
    if not os.path.isdir(os.path.join(src, 'bank')):
        sys.exit('Not a qbank checkout: %s' % src)
    cards, subjects = sync_bank(src)
    print('Bank: %d cards in %d subject files' % (cards, subjects))
    kinds = sync_notes(src)
    print('Notes: %s' % dict(kinds))
    group_of_course = {}
    for top, grp in GROUP_OF_FOLDER.items():
        d = os.path.join(src, 'notes', top)
        if os.path.isdir(d):
            for course in os.listdir(d):
                group_of_course[course] = grp
    packs, items = sync_drills(src, group_of_course)
    print('Drills: %s, %d items' % (dict(packs), items))


if __name__ == '__main__':
    main()
