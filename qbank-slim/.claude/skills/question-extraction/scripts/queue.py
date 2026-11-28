#!/usr/bin/env python3
"""Make the worksheet for one source (reading program OR Gemini questions.json).

Uses the live cached bank index (QBank App\\tools\\bank_search.py) to:
  1. Pre-filter exact confirmed duplicates into auto_dup.json (excluded from worksheet.txt)
     only when ALL of these hold:
       - normalized token similarity >= 0.92 (and at least 5 tokens)
       - identical numeric values (sign-sensitive)
       - bank card is CONFIRMED
       - no opposite/polarity/qualifier word difference (opposite-word guard)
       - not figure-dependent
       - matching answer value/text (or no key printed in the source)
  2. Route same-question / conflicting-key items into disagree.txt for verification.
  3. Put genuinely new items, different-number twins (like), UNCHECKED twins, guarded items,
     and near matches into worksheet.txt + items.json for the extractor helper.

usage:
  py queue.py "REFRESHER SET 6"                        reading-program output matching text
  py queue.py --from-gemini "PIPE ALCO BOOK"           Gemini questions.json folder or file
  py queue.py --from-gemini "<path>" --pages 4-30      only pages 4 to 30
  py queue.py ... --work <folder>                      work folder (default under _Archive\\Old work files)
  py queue.py ... --no-prefilter                       put every item into worksheet.txt
  py queue.py --list                                   files with new questions (reading program)
"""
import argparse, datetime, glob, json, os, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.normpath(os.path.join(HERE, '..', '..', '..'))      # QBank App
QBANK = os.path.dirname(APP)
TOOLS = os.path.join(APP, 'tools')
if TOOLS not in sys.path:
    sys.path.insert(0, TOOLS)

import bank_search as bs

BANK = os.environ.get('QB_BANK') or os.path.join(QBANK, 'MASTER Question Bank.xlsx')
SOURCES = os.path.join(os.path.dirname(QBANK), 'SOURCES')          # moved out of QBANK in W3
READ = os.path.join(SOURCES, 'To extract', '_READ')
GEMINI_ROOT = os.path.join(READ, 'gemini')
WORK_ROOT = os.path.join(os.path.dirname(QBANK), '_Archive', 'Old work files')
IMG = ('.png', '.jpg', '.jpeg', '.webp', '.bmp')


def s(v):
    return '' if v is None else str(v).strip()


def short(t, n):
    t = re.sub(r'\s+', ' ', s(t))
    return t if len(t) <= n else t[:n - 3] + '...'


def parse_range(spec):
    if not spec:
        return None
    m = re.fullmatch(r'\s*(\d+)\s*-\s*(\d+)\s*', spec)
    if not m:
        sys.exit('--pages must look like 4-30')
    return int(m.group(1)), int(m.group(2))


def parse_gemini_choices(choices):
    """Map Gemini's list of choice strings onto A-D by slot, flagging misprinted letters."""
    out = {'A': '', 'B': '', 'C': '', 'D': ''}
    extra_warns = []
    if not isinstance(choices, list):
        return out, extra_warns
    letters = 'ABCD'
    if len(choices) > 4:
        extra_warns.append('%d choices printed (only A-D kept)' % len(choices))
    for i, raw in enumerate(choices[:4]):
        txt = s(raw)
        slot = letters[i]
        m = re.match(r'^([A-Da-d])\s*[\.\)\:\-]\s*(.*)$', txt)
        if m:
            printed_letter = m.group(1).upper()
            body = m.group(2).strip()
            if printed_letter != slot:
                extra_warns.append('choice letter misprinted (%s in slot %s)' % (printed_letter, slot))
            out[slot] = body
        else:
            out[slot] = txt
    return out, extra_warns


def normalize_gemini_key(ans, opts):
    """Turn Gemini's answer field into clean A-D letter(s) when possible."""
    raw = s(ans)
    if not raw:
        return ''
    # Direct single/multiple letter like "B", "b.", "(C)", "A, C"
    cleaned = re.sub(r'[\(\)\.\s]+', '', raw).upper()
    if re.fullmatch(r'[A-D](?:,[A-D])*', cleaned):
        return cleaned
    m = re.match(r'^([A-Da-d])[\.\)\:\-]\s+', raw)
    if m:
        return m.group(1).upper()
    # Sometimes a model returns the answer text instead of the letter: try matching options
    for L in 'ABCD':
        if opts.get(L) and bs.answers_agree(raw, opts[L]):
            return L
    return ''


def resolve_gemini_source(target):
    """Resolve a path to questions.json, a folder containing it, or a substring in _READ\\gemini."""
    if os.path.isfile(target):
        return os.path.abspath(target)
    if os.path.isdir(target):
        cand = os.path.join(target, 'questions.json')
        if os.path.isfile(cand):
            return os.path.abspath(cand)
        sys.exit('No questions.json found inside folder: %s' % target)
    if os.path.isdir(GEMINI_ROOT):
        matches = []
        for name in sorted(os.listdir(GEMINI_ROOT)):
            p = os.path.join(GEMINI_ROOT, name, 'questions.json')
            if os.path.isfile(p) and target.lower() in name.lower():
                matches.append(p)
        if len(matches) == 1:
            return matches[0]
        if len(matches) > 1:
            exact = [p for p in matches if os.path.basename(os.path.dirname(p)).lower() == target.lower()]
            if len(exact) == 1:
                return exact[0]
            sys.exit('Multiple Gemini folders match %r:\n  ' % target + '\n  '.join(matches))
    sys.exit('No Gemini questions.json found for %r' % target)


def load_gemini_items(qpath, page_range=None):
    d = json.load(open(qpath, encoding='utf-8-sig'))
    book = s(d.get('book')) or os.path.basename(os.path.dirname(qpath))
    raw_qs = d.get('questions', [])
    out = []
    for idx, q in enumerate(raw_qs, 1):
        pg = q.get('page', '')
        if page_range is not None:
            try:
                pg_int = int(pg)
            except (TypeError, ValueError):
                continue
            if not (page_range[0] <= pg_int <= page_range[1]):
                continue
        opts, cwarns = parse_gemini_choices(q.get('choices', []))
        key = normalize_gemini_key(q.get('answer', ''), opts)
        raw_ans = s(q.get('answer', ''))
        if raw_ans and not key:
            cwarns.append('non-letter answer %r' % short(raw_ans, 40))
        src_file = s(q.get('file')) or book
        num = s(q.get('number')) or str(idx)
        it = {
            'file': src_file,
            'p': pg,
            'n': num,
            'label': num,
            'q': s(q.get('stem')),
            'A': opts['A'], 'B': opts['B'], 'C': opts['C'], 'D': opts['D'],
            'key': key,
            'answer_source': s(q.get('answer_source')),
            'figure': bool(q.get('figure')),
            'ocr': True,
            '_extra_warns': cwarns,
            '_gemini_idx': idx,
        }
        out.append(it)
    return book, out


def source_answer_text(it):
    key = s(it.get('key')).upper()
    if not key:
        return ''
    parts = [s(it.get(L)) for L in re.findall(r'[A-D]', key) if s(it.get(L))]
    return ' / '.join(parts)


def warnings(it, src, bank_cards=None):
    w = list(it.get('_extra_warns') or [])
    q = s(it.get('q'))
    opts = [s(it.get(L)) for L in 'ABCD']
    if it.get('figure'):
        w.append('figure required (view page picture)')
    if it.get('_opp_warn'):
        w.append(it['_opp_warn'])
    if it.get('_unchecked_twin'):
        w.append('UNCHECKED bank twin (%s): this source may settle it' % it['_unchecked_twin'])
    if it.get('_unchecked_disagree'):
        w.append('UNCHECKED bank twin disagrees (%s)' % it['_unchecked_disagree'])
    if bank_cards is not None:
        ref = bank_cards.get(it.get('like') or '') or bank_cards.get(it.get('near') or '')
        if ref:
            mine, theirs = bs.normalize_nums(q), ref['_nums']
            if theirs and (mine == theirs or theirs <= mine):
                w.append('SAME NUMBERS as the %s card: check carefully for duplicate' % ('like' if it.get('like') else 'near'))
    if '[UNCLEAR' in q.upper() or any('[UNCLEAR' in o.upper() for o in opts):
        w.append('Gemini marked [UNCLEAR] (view page picture)')
    if re.search(r'\d[oO]|[oO]\d', q + ' '.join(opts)):
        w.append('letter o inside a number')
    if src.lower().endswith(IMG) or it.get('ocr'):
        w.append('read from a picture/scan')
    if re.search(r'[a-z]{16,}', q):
        w.append('words run together')
    if q[:1].islower() or len(q) < 25:
        w.append('stem may be cut at the start')
    filled = [o for o in opts if o]
    if filled and len(filled) < 4:
        w.append('%d options only' % len(filled))
    if len(set(o.lower() for o in filled)) < len(filled):
        w.append('two options the same (lost sign, unit or subscript?)')
    if re.search(r'\b\d{2,}\s*(?:m|cm|mm|ft|in)\b(?!\S)', q) and re.search(r'\b(?:area|volume)\b', q, re.I):
        w.append('check units (m2/m3 marks)')
    if re.search(r'\b\d{1,2}:\d{2}:\d{2}\b', q + ' '.join(opts)):
        w.append('clock time: a ratio read as a time?')
    if filled and not it.get('key'):
        w.append('no key printed')
    # Deduplicate while preserving order
    seen, out = set(), []
    for x in w:
        if x not in seen:
            seen.add(x)
            out.append(x)
    return out


def classify_item_live(it, idx, auto_threshold=0.92, prefilter=True):
    """Match one item against the live BankIndex and decide its S3 bucket.

    Returns (bucket, payload) where bucket is 'auto_dup' | 'disagree' | 'worksheet'.
    Also enriches `it` with live `like`, `near`, and `candidates` (top-3).
    """
    q = s(it.get('q'))
    q_toks = bs.tokens(q)
    hits = idx.search(q, top=3, min_sim=0.35)
    it['candidates'] = [
        {
            'CardID': h['CardID'],
            'sim': h['sim'],
            'word_sim': h['word_sim'],
            'same_nums': h['same_nums'],
            'Status': h['Status'],
            'Answer': h['Answer'],
            'Answer text': h['Answer text'],
        }
        for h in hits
    ]

    # Attach live like / near pointers (preserve best live match over stale intake match)
    if hits:
        top = hits[0]
        if top['word_sim'] >= 0.70 or top['sim'] >= 0.70:
            it['like'] = top['CardID']
            it.pop('near', None)
        elif top['rank'] >= 0.40:
            it['near'] = top['CardID']
            it.pop('like', None)
        else:
            it.pop('like', None)
            it.pop('near', None)

    if not prefilter or not hits or len(q_toks) < 5:
        return 'worksheet', None

    is_fig = bs.needs_figure(q, it.get('figure'))
    src_key = s(it.get('key')).upper()
    src_ans = source_answer_text(it)

    # Inspect all top-3 matches that meet the high-similarity + same-numbers bar
    strong = [h for h in hits if h['sim'] >= auto_threshold and h['same_nums']]
    if not strong:
        # Surface opposite-word warning if a near-identical match had same numbers
        return 'worksheet', None

    # Check opposite-word guard on the strongest match first
    best = strong[0]
    if best['opp_words']:
        it['_opp_warn'] = 'OPPOSITE-WORD GUARD (%s) vs %s (sim=%.2f): kept for manual check' % (
            ', '.join(best['opp_words'][:5]), best['CardID'], best['sim'])
        return 'worksheet', None

    if is_fig:
        # Never auto-skip figure-dependent questions
        return 'worksheet', None

    # Check against confirmed twins first (prefer CONFIRMED match if multiple twins exist)
    confirmed_twins = [h for h in strong if h['Status'].upper() == 'CONFIRMED' and not h['opp_words']]
    if confirmed_twins:
        # If any confirmed twin agrees on the answer (or source has no key), auto-skip
        for h in confirmed_twins:
            if not src_key or not src_ans:
                return 'auto_dup', {
                    'file': it['file'], 'p': it.get('p', ''), 'n': it.get('n', ''),
                    'q': q, 'key': src_key, 'src_ans': src_ans,
                    'matched_card': h['CardID'], 'sim': h['sim'],
                    'bank_status': h['Status'], 'bank_q': h['Question'],
                    'bank_ans': '%s %s' % (h['Answer'], h['Answer text']),
                    'reason': 'sim>=%.2f, same nums, no opposite words, CONFIRMED twin (no source key)' % auto_threshold,
                }
            if bs.answers_agree(src_ans, h['Answer text']):
                return 'auto_dup', {
                    'file': it['file'], 'p': it.get('p', ''), 'n': it.get('n', ''),
                    'q': q, 'key': src_key, 'src_ans': src_ans,
                    'matched_card': h['CardID'], 'sim': h['sim'],
                    'bank_status': h['Status'], 'bank_q': h['Question'],
                    'bank_ans': '%s %s' % (h['Answer'], h['Answer text']),
                    'reason': 'sim>=%.2f, same nums, no opposite words, CONFIRMED twin, answers agree' % auto_threshold,
                }
        # All confirmed twins disagree with source's printed/marked key -> route to disagree.txt
        h = confirmed_twins[0]
        return 'disagree', {
            'card': h['CardID'],
            'src': it['file'],
            'p': it.get('p', ''),
            'n': it.get('n', ''),
            'bank': '%s %s' % (h['Answer'], h['Answer text']),
            'file': '%s %s' % (src_key, src_ans),
            'sim': h['sim'],
            'q': q,
        }

    # Only UNCHECKED/UNKNOWN twins matched -> NEVER auto-skip (send to worksheet, and log disagree if conflict)
    h = strong[0]
    if src_key and src_ans and h['Answer text'] and not bs.answers_agree(src_ans, h['Answer text']):
        it['_unchecked_disagree'] = h['CardID']
        return 'worksheet', {
            'disagree': {
                'card': h['CardID'], 'src': it['file'], 'p': it.get('p', ''), 'n': it.get('n', ''),
                'bank': '%s %s' % (h['Answer'], h['Answer text']),
                'file': '%s %s' % (src_key, src_ans), 'sim': h['sim'], 'q': q,
            }
        }
    it['_unchecked_twin'] = h['CardID']
    return 'worksheet', None


def files_with_new():
    out = []
    for p in glob.glob(os.path.join(READ, 'new', '*.new.json')):
        try:
            d = json.load(open(p, encoding='utf-8'))
        except Exception:
            continue
        out.append((len(d.get('new', [])), len(d.get('bank_disagreements', [])), d.get('file', ''), p))
    return sorted(out, key=lambda x: (-x[0], x[2]))


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser()
    ap.add_argument('match', nargs='?', default='')
    ap.add_argument('--from-gemini', default='', help='Gemini questions.json file, folder, or substring under _READ\\gemini')
    ap.add_argument('--pages', default='', help='optional page range for --from-gemini, e.g. 4-30')
    ap.add_argument('--work', default='')
    ap.add_argument('--list', action='store_true')
    ap.add_argument('--force', action='store_true')
    ap.add_argument('--no-prefilter', action='store_true', help='disable S3 auto-duplicate pre-filter')
    ap.add_argument('--auto-threshold', type=float, default=0.92, help='Jaccard threshold for S3 auto-dup (default 0.92)')
    a = ap.parse_args()

    if not a.from_gemini:
        allf = files_with_new()
        if a.list or not a.match:
            tot = sum(x[0] for x in allf)
            print('%d new questions in %d files (reading program output)' % (tot, sum(1 for x in allf if x[0])))
            for n, d, f, _ in allf[:60]:
                if n or d:
                    print('%5d new  %3d disagree  %s' % (n, d, f))
            return
        pick = [x for x in allf if a.match.lower() in x[2].lower()]
        if not pick:
            sys.exit('No reading-program output matches %r. Has intake.py read it? (py queue.py --list)' % a.match)
        label_name = a.match
    else:
        qpath = resolve_gemini_source(a.from_gemini)
        pg_range = parse_range(a.pages)
        book_name, raw_items = load_gemini_items(qpath, pg_range)
        pick = None
        label_name = os.path.splitext(book_name)[0] + (('-p' + a.pages) if a.pages else '')

    work = a.work or os.path.join(WORK_ROOT, 'scripts-%s-%s' % (
        datetime.date.today().strftime('%Y%m%d'), re.sub(r'[^A-Za-z0-9]+', '-', label_name).strip('-').lower()[:30]))
    os.makedirs(work, exist_ok=True)
    if os.path.exists(os.path.join(work, 'decisions.txt')) and not a.force:
        sys.exit('%s already has decisions.txt. A new worksheet would renumber the items under them.\n'
                 'Use another --work folder, or add --force if the decisions are to be thrown away.' % work)

    idx = bs.BankIndex.load(BANK)
    bank_cards = idx.cards

    def natural(x):
        return [int(t) if t.isdigit() else t.lower() for t in re.split(r'(\d+)', x[2])]

    raw_queue, dis = [], []
    if not a.from_gemini:
        nfiles = len(pick)
        for _, _, f, p in sorted(pick, key=natural):
            d = json.load(open(p, encoding='utf-8'))
            stem = os.path.splitext(os.path.basename(f))[0]
            for it in d.get('new', []):
                it = dict(it)
                it['file'] = f
                if f.lower().endswith(IMG) and d.get('questions_found', 1) <= 1:
                    it['label'] = stem
                elif f.lower().endswith(IMG):
                    it['label'] = '%s-%s' % (stem, it.get('n', ''))
                else:
                    it['label'] = str(it.get('n', ''))
                raw_queue.append(it)
            for x in d.get('bank_disagreements', []):
                dis.append(dict(x, src=f))
    else:
        nfiles = len(set(it['file'] for it in raw_items)) or 1
        raw_queue = raw_items

    items, auto_dups = [], []
    dis_seen = set((x.get('card'), str(x.get('p', '')), str(x.get('n', ''))) for x in dis)
    k = 0
    for it in raw_queue:
        bucket, payload = classify_item_live(it, idx, auto_threshold=a.auto_threshold, prefilter=not a.no_prefilter)
        if bucket == 'auto_dup':
            auto_dups.append(payload)
            continue
        if bucket == 'disagree':
            key_sig = (payload['card'], str(payload.get('p', '')), str(payload.get('n', '')))
            if key_sig not in dis_seen:
                dis_seen.add(key_sig)
                dis.append(payload)
            continue
        if payload and 'disagree' in payload:
            dx = payload['disagree']
            key_sig = (dx['card'], str(dx.get('p', '')), str(dx.get('n', '')))
            if key_sig not in dis_seen:
                dis_seen.add(key_sig)
                dis.append(dx)
        k += 1
        it['id'] = k
        if not it.get('label'):
            it['label'] = str(it.get('n', k))
        items.append(it)

    src_desc = ('Gemini %s' % label_name) if a.from_gemini else ('%d file(s) matching %r' % (nfiles, a.match))
    with open(os.path.join(work, 'worksheet.txt'), 'w', encoding='utf-8') as w:
        w.write('# %d items to decide from %s (%d auto-skipped to auto_dup.json, %d disagreements in disagree.txt).\n'
                '# Bank index: %d live cards.\n'
                '# like = same wording, different numbers (a new card, solved the same way)\n'
                '# near = similar wording; check it is not the same question\n\n'
                % (len(items), src_desc, len(auto_dups), len(dis), len(bank_cards)))
        for it in items:
            warn = warnings(it, it['file'], bank_cards)
            w.write('=== %d  | %s p%s #%s%s\n' % (
                it['id'], os.path.basename(it['file']), it.get('p', ''), it.get('n', ''),
                ('  | ! ' + '; '.join(warn)) if warn else ''))
            w.write('Q: %s\n' % short(it.get('q'), 900))
            for L in 'ABCD':
                if s(it.get(L)):
                    w.write('%s: %s\n' % (L, short(it.get(L), 160)))
            if it.get('key'):
                asrc = (' (%s)' % it['answer_source']) if it.get('answer_source') else ''
                w.write('key: %s%s\n' % (it['key'], asrc))
            sol = s(it.get('sol'))
            if sol and not re.fullmatch(r'(?i)answer\s*:?\s*[A-D]\.?', sol):
                w.write('printed solution: %s\n' % short(sol, 400))
            # Show top-3 live bank candidates (first one labelled like/near for clarity)
            cands = it.get('candidates') or []
            if cands:
                for ci, cand in enumerate(cands):
                    c = bank_cards.get(cand['CardID'])
                    if not c:
                        continue
                    tag = 'like' if (ci == 0 and it.get('like') == cand['CardID']) else (
                        'near' if (ci == 0 and it.get('near') == cand['CardID']) else 'cand')
                    nt = 'SAME NUMS' if cand['same_nums'] else 'diff nums'
                    w.write('%s %s [%s] (sim=%.2f, %s) %s > %s | %s\n   Q: %s\n   ans: %s %s\n' % (
                        tag, cand['CardID'], s(c.get('Status')), cand['sim'], nt,
                        s(c.get('Subject Area')), s(c.get('Topic')), s(c.get('Subtopic')),
                        short(c.get('Question'), 300), s(c.get('Answer')), short(c.get('Answer text'), 80)))
            w.write('\n')

    # Strip internal underscore helper fields before saving items.json
    clean_items = [{kk: vv for kk, vv in it.items() if not kk.startswith('_')} for it in items]
    with open(os.path.join(work, 'items.json'), 'w', encoding='utf-8') as f:
        json.dump(clean_items, f, ensure_ascii=False, indent=1)
    with open(os.path.join(work, 'auto_dup.json'), 'w', encoding='utf-8') as f:
        json.dump(auto_dups, f, ensure_ascii=False, indent=1)
    with open(os.path.join(work, 'disagree.txt'), 'w', encoding='utf-8') as w:
        for x in dis:
            c = bank_cards.get(x['card'], {})
            sim_s = (' sim=%.2f' % x['sim']) if x.get('sim') else ''
            w.write('%s [%s]%s bank: %s | this file (%s p%s #%s): %s\n' % (
                x['card'], s(c.get('Status')), sim_s, short(x.get('bank'), 100), os.path.basename(x['src']),
                x.get('p', ''), x.get('n', ''), short(x.get('file'), 100)))

    nsame = sum(1 for it in items if any(x.startswith('SAME NUMBERS') for x in warnings(it, it['file'], bank_cards)))
    nopp = sum(1 for it in items if it.get('_opp_warn'))
    print('Work folder: %s' % work)
    print('%d total read -> %d to decide in worksheet.txt (%d same-num warnings, %d opposite-word guarded), '
          '%d auto-skipped (auto_dup.json), %d disagreements (disagree.txt).' % (
              len(raw_queue), len(items), nsame, nopp, len(auto_dups), len(dis)))
    if auto_dups:
        print('Sample auto-skipped (verify on first run):')
        for ad in auto_dups[:3]:
            print('  p%s #%s -> %s (sim=%.2f): %s' % (ad['p'], ad['n'], ad['matched_card'], ad['sim'], short(ad['q'], 90)))


if __name__ == '__main__':
    main()
