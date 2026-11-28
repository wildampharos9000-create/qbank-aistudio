#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Safely check, apply, move sources, and print a log summary for a finished batch (S8).

Replaces the archived am.sh script.

Usage:
  py finish_batch.py <work-folder-or-suffix> --tag <tag> [--cards cards.json]
                     [--move <rel-paths-under-To-extract...>] [--both] [--force] [--dry-run]

Examples:
  py finish_batch.py 2026-11-23-bluebook --tag bluebook-batch33 --move "ALL REVIEWERS\\PIPE\\Bluebook Problems (1).pdf"
  py finish_batch.py "C:\\Users\\mqrkd\\Desktop\\ME REVIEW\\_Archive\\Old work files\\scripts-2026-11-24-capote-math" --tag capote-math-batch36 --both
  py finish_batch.py 2026-11-23-alco-book --cards cards3.json --tag alco-book-batch34c --both --dry-run
"""
import argparse, collections, json, os, re, shutil, subprocess, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)
QBANK = os.path.dirname(APP)
ME_REVIEW = os.path.dirname(QBANK)
SOURCES = os.path.join(ME_REVIEW, 'SOURCES')
TO_EXTRACT = os.path.join(SOURCES, 'To extract')
DONE_ROOT = os.path.join(SOURCES, 'DONE')
WORK_ROOT = os.path.join(ME_REVIEW, '_Archive', 'Old work files')
ADD_CARDS = os.path.join(APP, 'skills', 'card-builder', 'scripts', 'add_cards.py')

# Sheets added in Phase 3b (kept from am.sh + expanded for waves 2-3)
RUN_SHEET_PATTERNS = [
    r'Weekly Exam ([2-9]|10)',
    r'Refresher Set ([7-9]|1[0-2])',
    r'MDSP Screenshots',
    r'AERC Handouts[^|]*',
    r'AERC Problem Sets',
    r'PSE[^|]*',
    r'PIPE Reviewer[^|]*',
    r'PtPx[^|]*',
    r'MD-ppt[^|]*',
    r'MD1\s*Mastery[^|]*',
    r'MD Exam 1',
    r'MD Problems 2',
    r'MD Elements 0[1256789]',
    r'MD Elements 1[14]',
    r'MD Hard Terms [123]',
    r'MD Foundation 1',
    r'Bluebook',
    r'PIPE ALCO Book',
    r'Capote[^|]*',
    r'Faires[^|]*',
    r'Cengel[^|]*',
]


def resolve_work_folder(arg):
    if os.path.isdir(arg):
        return os.path.abspath(arg)
    cand = os.path.join(WORK_ROOT, arg if arg.startswith('scripts-') else ('scripts-' + arg))
    if os.path.isdir(cand):
        return os.path.abspath(cand)
    sys.exit('Work folder not found: %s (also checked %s)' % (arg, cand))


def run_add_cards(cards_path, apply=False, tag=''):
    cmd = [sys.executable, ADD_CARDS, cards_path]
    if apply:
        cmd += ['--apply', '--tag', tag]
    proc = subprocess.run(cmd, capture_output=True, text=True, encoding='utf-8', errors='replace')
    return proc.returncode, proc.stdout, proc.stderr


def count_work_files(work_dir):
    info = {}
    for key, fn in (('auto_dup', 'auto_dup.json'), ('skipped', 'skipped.json')):
        p = os.path.join(work_dir, fn)
        if os.path.isfile(p):
            try:
                d = json.load(open(p, encoding='utf-8-sig'))
                info[key] = len(d) if isinstance(d, list) else 0
            except Exception:
                pass
    dp = os.path.join(work_dir, 'disagree.txt')
    if os.path.isfile(dp):
        lines = [ln.strip() for ln in open(dp, encoding='utf-8-sig', errors='replace') if ln.strip() and not ln.lstrip().startswith('#')]
        info['disagree'] = len(lines)
    return info


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser(description='Check, apply, move sources, and print a log line for a batch.')
    ap.add_argument('work', help='work folder path, or suffix after "scripts-" under _Archive\\Old work files')
    ap.add_argument('--tag', required=True, help='short backup tag for add_cards.py --tag')
    ap.add_argument('--cards', default='cards.json', help='cards JSON filename inside work folder (default: cards.json)')
    ap.add_argument('--move', nargs='*', default=[], help='relative source paths under SOURCES\\To extract to move to DONE')
    ap.add_argument('--both', action='store_true', help='BOTH source: keep files in To extract for writers (do not move)')
    ap.add_argument('--force', action='store_true', help='apply even if WARN mentions a sheet from this run')
    ap.add_argument('--dry-run', action='store_true', help='run check only and show planned moves without writing or moving')
    ap.add_argument('--run-sheets', default='', help='extra comma-separated sheet names to guard against in WARN lines')
    a = ap.parse_args()

    work_dir = resolve_work_folder(a.work)
    cards_path = a.cards if os.path.isabs(a.cards) else os.path.join(work_dir, a.cards)
    if not os.path.isfile(cards_path):
        sys.exit('Cards file not found: %s' % cards_path)

    cards = json.load(open(cards_path, encoding='utf-8-sig'))
    if not isinstance(cards, list) or not cards:
        sys.exit('Cards file is empty: %s' % cards_path)

    # Validate move paths up front (before writing to the workbook)
    move_pairs = []
    if a.move and not a.both:
        for rel in a.move:
            rel_clean = rel.strip().lstrip('\\/')
            src = os.path.join(TO_EXTRACT, rel_clean)
            dst = os.path.join(DONE_ROOT, rel_clean)
            if not os.path.exists(src):
                sys.exit('ERROR source to move not found: %s' % src)
            if os.path.exists(dst):
                sys.exit('ERROR destination already exists in DONE: %s' % dst)
            move_pairs.append((rel_clean, src, dst))

    # Build run-sheet regex: Phase 3b sheets + sheets inside cards.json + --run-sheets
    card_sheets = sorted(set(str(c.get('Sheet') or '').strip() for c in cards if c.get('Sheet')))
    extra_sheets = [x.strip() for x in a.run_sheets.split(',') if x.strip()]
    patterns = list(RUN_SHEET_PATTERNS) + [re.escape(sh) for sh in card_sheets + extra_sheets]
    run_re = re.compile(r'\|(?:' + '|'.join(patterns) + r')\|')

    # Step 1: check-only
    rc, out, err = run_add_cards(cards_path, apply=False)
    lines = [ln for ln in out.splitlines() if ln.strip()]
    warn_lines = [ln for ln in lines if ln.startswith('WARN ')]
    err_lines = [ln for ln in lines if ln.startswith('ERROR')]
    summary_line = next((ln for ln in reversed(lines) if 'cards read,' in ln), '')

    print('Check: %s' % (summary_line or '(no summary)'))
    if rc != 0 or err_lines:
        for ln in err_lines[:40]:
            print(ln)
        if err.strip():
            print(err.strip())
        sys.exit(rc or 1)

    run_twins = [ln for ln in warn_lines if run_re.search(ln)]
    if run_twins and not a.force:
        print('TWINS FROM THIS RUN (%d warning(s) match current-run sheets; inspect and re-run with --force if different numbers):' % len(run_twins))
        for ln in run_twins[:40]:
            print('  ' + ln)
        sys.exit(2)

    if a.dry_run:
        st = collections.Counter(c.get('Status', '') for c in cards)
        print('DRY RUN OK: would add %d cards (%d CONFIRMED, %d UNCHECKED) on sheet(s) %s with tag %r.'
              % (len(cards), st.get('CONFIRMED', 0), st.get('UNCHECKED', 0), ', '.join(card_sheets), a.tag))
        if a.both:
            print('DRY RUN: BOTH source — files stay in SOURCES\\To extract.')
        elif move_pairs:
            for rel, _, dst in move_pairs:
                print('DRY RUN would move: %s -> %s' % (rel, dst))
        return

    # Step 2: apply
    rc, out, err = run_add_cards(cards_path, apply=True, tag=a.tag)
    if rc != 0:
        print(out.strip())
        if err.strip():
            print(err.strip())
        sys.exit(rc)
    wrote_line = next((ln for ln in reversed(out.splitlines()) if ln.startswith('Wrote ')), out.strip().splitlines()[-1] if out.strip() else '')
    print(wrote_line)

    # Extract backup path and bank total from add_cards output
    m_bak = re.search(r'Backup:\s*(.+)$', wrote_line)
    backup_name = os.path.basename(m_bak.group(1).strip()) if m_bak else ''
    m_bank = re.search(r'Bank now (\d+) cards', wrote_line)
    bank_now = m_bank.group(1) if m_bank else '?'
    m_rng = re.search(r'\(([^)]+)\)', wrote_line)
    id_range = m_rng.group(1) if m_rng else ''

    # Step 3: move sources (unless --both)
    moved = []
    if a.both:
        print('BOTH source: left in SOURCES\\To extract for writers.')
    elif move_pairs:
        for rel, src, dst in move_pairs:
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.move(src, dst)
            moved.append(rel)
            print('Moved to DONE: %s' % rel)

    # Step 4: print 1-line summary ready for logs/extraction.md & PHASE3B-BATCHES.md
    st = collections.Counter(c.get('Status', '') for c in cards)
    wf = count_work_files(work_dir)
    extras = []
    if 'auto_dup' in wf:
        extras.append('%d auto-dups' % wf['auto_dup'])
    if 'skipped' in wf:
        extras.append('%d skipped' % wf['skipped'])
    if wf.get('disagree'):
        extras.append('%d disagreements' % wf['disagree'])
    extra_s = ('; ' + ', '.join(extras)) if extras else ''
    move_s = 'BOTH (stays in To extract)' if a.both else (
        ('moved to DONE: ' + ', '.join(moved)) if moved else 'no source moved')

    print('')
    print('LOG LINE:')
    print('- %s: %d cards added (%d CONFIRMED, %d UNCHECKED%s) on sheet %s (%s); %s; backup `%s`; work `%s`; bank %s.' % (
        a.tag, len(cards), st.get('CONFIRMED', 0), st.get('UNCHECKED', 0), extra_s,
        ', '.join(card_sheets), id_range, move_s, backup_name, os.path.basename(work_dir), bank_now))


if __name__ == '__main__':
    main()
