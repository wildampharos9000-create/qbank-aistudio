#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Free local Phase 3c-1 bank pattern brief generator.

Scans the live cached bank (via bank_search.BankIndex.load()) for a course,
topic, and optional subtopic, and prints or writes a compact Markdown brief of:
  - Total / Confirmed / Unchecked / Problem-Solving / MCQ counts
  - Subtopic distribution
  - High-frequency unit & board-trap signals in stems
  - Deduplicated recurring Problem-Solving patterns (confirmed first)
  - Deduplicated representative MCQ themes (confirmed first)
  - Flagged / Unchecked / Corrected cards to watch for conflicts

Zero AI tokens used.

Usage:
  py topic_brief.py --list-topics "Machine Design 1"
  py topic_brief.py --subject "Machine Design 1" --topic "Shafts & keys"
  py topic_brief.py --subject "Power Plant Engineering" --topic "Diesel power plants" --out brief.md
"""
import argparse
import collections
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
if HERE not in sys.path:
    sys.path.insert(0, HERE)

import bank_search as bs  # noqa: E402

PROBLEM_TYPE_RE = re.compile(r'problem|solv|comput', re.I)

SUBJECT_ALIASES = {
    'power plant engineering': 'Power Plant Design with Renewable Energy',
    'power plant design with renewable energy': 'Power Plant Engineering',
    'physics 1': 'Physics for Engineers',
    'physics 2': 'Physics for Engineers',
    'physics for engineers 1': 'Physics for Engineers',
    'physics for engineers 2': 'Physics for Engineers',
    'advanced engineering mathematics': 'Advanced Mathematics for ME',
    'air conditioning and ventilation': 'Air-conditioning and Ventilation Systems',
    'airconditioning and ventilation system': 'Air-conditioning and Ventilation Systems',
    'materials science and engineering': 'Materials Science and Engineering for ME',
    'refrigeration system': 'Refrigeration Systems',
    'instrumentation and control': 'Control Engineering',
    'mechatronics': 'Mechatronics Engineering',
}

TRAP_SIGNALS = [
    ('Gauge vs. absolute pressure (psig/gage/vacuum/abs)', re.compile(r'\b(?:psig|gage|gauge|vacuum|psia|absolute\s+pressure|barometric)\b', re.I)),
    ('English / Imperial units (hp, bhp, Btu, ft, in, lbm, psi, gpm)', re.compile(r'\b(?:hp|bhp|ihp|fhp|btu|ft|in\.|inch|inches|lbm|lbf|psi|psia|psig|gpm|cfm|tons?\s+of\s+refrigeration)\b', re.I)),
    ('Temperature scale (deg F, deg R, deg C, K)', re.compile(r'(?:°\s*[fc]|deg\s*[fc]|\b(?:fahrenheit|rankine|kelvin|celsius)\b)', re.I)),
    ('Efficiency / COP / EER / factor', re.compile(r'\b(?:efficiency|cop|eer|coefficient\s+of\s+performance|effectiveness|factor\s+of\s+safety|safety\s+factor)\b', re.I)),
    ('Rate vs. per-unit-mass / time basis (rpm, /s, /min, /hr)', re.compile(r'(?:\brpm\b|/(?:s|sec|min|hr|h)\b|\bper\s+(?:second|minute|hour|kg|lbm)\b)', re.I)),
    ('Standard / code / rule-of-thumb mention (ASME, PSME, RA, API, ASTM)', re.compile(r'\b(?:asme|psme|ra\s*\d+|api|astm|ashrae|nfpa|osha|ansi|iso|din|sae|pns)\b', re.I)),
]


def is_problem_solving(card):
    return bool(PROBLEM_TYPE_RE.search(bs.s(card.get('Type'))))


def norm_key(text):
    return re.sub(r'[^a-z0-9]+', ' ', bs.s(text).lower()).strip()


def match_subject(cards, subject_query):
    """Return matched Subject Area name(s) and matching card list."""
    want = norm_key(subject_query)
    if not want:
        return [], list(cards)
    by_norm = collections.defaultdict(list)
    canon = {}
    for c in cards:
        sa = bs.s(c.get('Subject Area'))
        k = norm_key(sa)
        by_norm[k].append(c)
        if k and k not in canon:
            canon[k] = sa
    if want in by_norm:
        return [canon[want]], by_norm[want]
    alias = SUBJECT_ALIASES.get(want)
    if alias and norm_key(alias) in by_norm:
        ak = norm_key(alias)
        return [canon[ak]], by_norm[ak]
    # Substring fallback
    hits = [k for k in by_norm if want in k]
    if hits:
        out = []
        for k in hits:
            out.extend(by_norm[k])
        return [canon[k] for k in hits], out
    return [], []


def split_subtopics(sub_str):
    parts = [p.strip() for p in bs.s(sub_str).split(';') if p.strip()]
    return parts or ['(No subtopic)']


def filter_cards(cards, topic='', subtopic=''):
    out = cards
    if topic:
        wt = norm_key(topic)
        exact = [c for c in out if norm_key(c.get('Topic')) == wt]
        out = exact if exact else [c for c in out if wt in norm_key(c.get('Topic'))]
    if subtopic:
        ws = norm_key(subtopic)
        out = [c for c in out if any(ws == norm_key(p) or ws in norm_key(p) for p in split_subtopics(c.get('Subtopic')))]
    return out


def dedup_representative(cards, limit, sim_cutoff=0.72):
    """Pick representative cards (confirmed first), dropping near-identical stems."""
    def sort_key(c):
        st = bs.s(c.get('Status')).lower()
        prio = 0 if st == 'confirmed' else (1 if st == 'unchecked' else 2)
        return (prio, -len(bs.s(c.get('Basis'))), c.get('CardID', ''))

    picked = []
    picked_toks = []
    for c in sorted(cards, key=sort_key):
        toks = c.get('_tokens') or bs.tokens(c.get('Question', ''))
        if not toks:
            continue
        is_near = False
        for pt in picked_toks:
            union = len(toks | pt)
            if union and (len(toks & pt) / union) >= sim_cutoff:
                is_near = True
                break
        if is_near:
            continue
        picked.append(c)
        picked_toks.append(toks)
        if len(picked) >= limit:
            break
    return picked


def list_topics(cards, subject_query):
    names, sub_cards = match_subject(cards, subject_query)
    if not sub_cards:
        return f'No cards found for subject "{subject_query}".'
    by_topic = collections.defaultdict(lambda: {'ps': 0, 'mcq': 0, 'subs': collections.Counter()})
    for c in sub_cards:
        t = bs.s(c.get('Topic')) or '(No topic)'
        d = by_topic[t]
        if is_problem_solving(c):
            d['ps'] += 1
        else:
            d['mcq'] += 1
        for sp in split_subtopics(c.get('Subtopic')):
            d['subs'][sp] += 1

    lines = [
        f'# Topics in {", ".join(names)} ({len(sub_cards)} cards)',
        '',
        '| Topic | Total | Problem Solving | MCQ | Top subtopics |',
        '|---|---|---|---|---|',
    ]
    for t, d in sorted(by_topic.items(), key=lambda kv: -(kv[1]['ps'] + kv[1]['mcq'])):
        tot = d['ps'] + d['mcq']
        tops = ', '.join(f'{sp} ({cnt})' for sp, cnt in d['subs'].most_common(4))
        lines.append(f'| {t} | {tot} | {d["ps"]} | {d["mcq"]} | {tops} |')
    return '\n'.join(lines)


def build_brief(cards, subject_query='', topic='', subtopic='', max_ps=25, max_mcq=20):
    names, scoped = match_subject(cards, subject_query) if subject_query else ([], list(cards))
    scoped = filter_cards(scoped, topic=topic, subtopic=subtopic)

    title_parts = []
    if names:
        title_parts.append(', '.join(names))
    elif subject_query:
        title_parts.append(subject_query)
    if topic:
        title_parts.append(topic)
    if subtopic:
        title_parts.append(subtopic)
    heading = ' > '.join(title_parts) or 'All Bank Cards'

    if not scoped:
        return f'# Topic Brief: {heading}\n\nNo matching cards found in the bank.\n'

    ps_cards = [c for c in scoped if is_problem_solving(c)]
    mcq_cards = [c for c in scoped if not is_problem_solving(c)]
    status_counts = collections.Counter(bs.s(c.get('Status')).upper() or 'UNKNOWN' for c in scoped)

    sub_stats = collections.defaultdict(lambda: {'ps': 0, 'mcq': 0})
    for c in scoped:
        is_ps = is_problem_solving(c)
        for sp in split_subtopics(c.get('Subtopic')):
            sub_stats[sp]['ps' if is_ps else 'mcq'] += 1

    trap_counts = []
    for label, rx in TRAP_SIGNALS:
        cnt = sum(1 for c in scoped if rx.search(bs.s(c.get('Question'))))
        if cnt:
            trap_counts.append((cnt, label))
    trap_counts.sort(reverse=True)

    ps_rep = dedup_representative(ps_cards, max_ps)
    mcq_rep = dedup_representative(mcq_cards, max_mcq)

    flagged = []
    for c in scoped:
        st = bs.s(c.get('Status')).upper()
        basis = bs.s(c.get('Basis'))
        if st != 'CONFIRMED' or re.search(r'key changed|rewritten|corrected|dispute|conflict', basis, re.I):
            flagged.append(c)

    lines = [
        f'# Topic Brief: {heading}',
        '',
        '## 1. Summary Counts',
        f'- **Total cards:** {len(scoped)} ({len(ps_cards)} Problem Solving, {len(mcq_cards)} MCQ)',
        '- **Status:** ' + ', '.join(f'{k}: {v}' for k, v in sorted(status_counts.items())),
        '',
        '## 2. Subtopic Distribution',
        '| Subtopic | Total | Problem Solving | MCQ |',
        '|---|---|---|---|',
    ]
    for sp, d in sorted(sub_stats.items(), key=lambda kv: -(kv[1]['ps'] + kv[1]['mcq'])):
        lines.append(f'| {sp} | {d["ps"] + d["mcq"]} | {d["ps"]} | {d["mcq"]} |')

    lines += ['', '## 3. High-Frequency Units & Board Trap Signals']
    if trap_counts:
        for cnt, label in trap_counts:
            lines.append(f'- **{cnt} cards:** {label}')
    else:
        lines.append('- No common unit/trap keywords detected in stems.')

    lines += ['', f'## 4. Recurring Problem-Solving Patterns ({len(ps_rep)} of {len(ps_cards)} shown)']
    if ps_rep:
        by_sub = collections.defaultdict(list)
        for c in ps_rep:
            by_sub[split_subtopics(c.get('Subtopic'))[0]].append(c)
        for sp, grp in sorted(by_sub.items()):
            lines.append(f'### {sp}')
            for c in grp:
                ans = bs.short(c.get('Answer text') or c.get('Answer'), 80)
                basis = bs.short(c.get('Basis'), 140)
                lines.append(f'- `{c["CardID"]}` [{c["Status"]}] {bs.short(c["Question"], 200)} -> **Ans:** {ans}')
                if basis:
                    lines.append(f'  - *Basis:* {basis}')
    else:
        lines.append('- None in scope.')

    lines += ['', f'## 5. Representative MCQ Themes ({len(mcq_rep)} of {len(mcq_cards)} shown)']
    if mcq_rep:
        by_sub = collections.defaultdict(list)
        for c in mcq_rep:
            by_sub[split_subtopics(c.get('Subtopic'))[0]].append(c)
        for sp, grp in sorted(by_sub.items()):
            lines.append(f'### {sp}')
            for c in grp:
                ans = bs.short(c.get('Answer text') or c.get('Answer'), 80)
                lines.append(f'- `{c["CardID"]}` [{c["Status"]}] {bs.short(c["Question"], 200)} -> **Ans:** {ans}')
    else:
        lines.append('- None in scope.')

    lines += ['', f'## 6. Flagged / Unchecked / Corrected Cards ({len(flagged)} in scope, showing up to 8)']
    if flagged:
        for c in flagged[:8]:
            basis = bs.short(c.get('Basis'), 160) or '(no basis note)'
            lines.append(f'- `{c["CardID"]}` [{c["Status"]}] {bs.short(c["Question"], 120)} — {basis}')
    else:
        lines.append('- None.')

    return '\n'.join(lines) + '\n'


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser(description='Generate a free local Phase 3c-1 board pattern brief from the live bank.')
    ap.add_argument('--subject', default='', help='Course / Subject Area name')
    ap.add_argument('--topic', default='', help='Topic name filter')
    ap.add_argument('--subtopic', default='', help='Subtopic filter')
    ap.add_argument('--list-topics', default='', help='List topics & subtopics for a Subject Area and exit')
    ap.add_argument('--out', default='', help='Write Markdown brief to this file instead of stdout')
    ap.add_argument('--max-ps', type=int, default=25, help='Max representative problem-solving patterns (default 25)')
    ap.add_argument('--max-mcq', type=int, default=20, help='Max representative MCQ themes (default 20)')
    ap.add_argument('--bank', default='', help='Optional override path to workbook')
    a = ap.parse_args()

    if not a.list_topics and not a.subject and not a.topic:
        ap.print_help()
        return

    idx = bs.BankIndex.load(bank_path=a.bank or None)
    cards = list(idx.cards.values())

    if a.list_topics:
        out_text = list_topics(cards, a.list_topics)
    else:
        out_text = build_brief(
            cards,
            subject_query=a.subject,
            topic=a.topic,
            subtopic=a.subtopic,
            max_ps=max(1, a.max_ps),
            max_mcq=max(1, a.max_mcq),
        )

    if a.out:
        out_dir = os.path.dirname(os.path.abspath(a.out))
        if out_dir:
            os.makedirs(out_dir, exist_ok=True)
        with open(a.out, 'w', encoding='utf-8') as f:
            f.write(out_text)
        print(f'Wrote brief ({len(out_text.splitlines())} lines) -> {a.out}')
    else:
        print(out_text)


if __name__ == '__main__':
    main()
