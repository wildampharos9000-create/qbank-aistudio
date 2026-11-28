#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Shared live bank search with an auto-rebuilt index cache (S2 / S3).

Maintains one cache file (QBank App\\.cache\\bank_index.pkl, gitignored) rebuilt
only when MASTER Question Bank.xlsx changes (path, mtime, or size).
Replaces per-batch loadbank.py / dups.py / srch.py scripts and 17 MB bank copies.

Usage:
  py bank_search.py --query "What is the pressure 8000 ft below the ocean?"
  py bank_search.py --batch "<path to questions.json or items.json>" [--top 3]
  py bank_search.py --rebuild
  py bank_search.py --query "..." --json
"""
import argparse, collections, hashlib, json, os, pickle, re, sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)
QBANK = os.path.dirname(APP)
DEFAULT_BANK = os.path.join(QBANK, 'MASTER Question Bank.xlsx')
CACHE_DIR = os.path.join(APP, '.cache')
INDEX_VERSION = 3

STOPWORDS = frozenset({
    'a', 'an', 'and', 'are', 'as', 'at', 'be', 'been', 'being', 'by', 'calculate',
    'compute', 'determine', 'find', 'for', 'from', 'given', 'has', 'have', 'if',
    'in', 'into', 'is', 'it', 'its', 'of', 'on', 'or', 'that', 'the', 'their',
    'there', 'these', 'this', 'to', 'was', 'were', 'what', 'when', 'where',
    'which', 'who', 'will', 'with', 'would',
})

# Words whose presence in one stem and absence in the other can invert or alter
# the meaning of a question even when overall token overlap is >= 0.92.
OPPOSITE_GUARD_WORDS = frozenset({
    # Negation and truth polarity
    'not', 'no', 'non', 'never', 'neither', 'nor', 'without', 'except', 'only',
    'false', 'true', 'incorrect', 'correct', 'wrong', 'right', 'invalid', 'valid',
    'cannot', 'cant', 'doesnt', 'dont', 'isnt', 'arent', 'wont', 'unlike',
    'untrue', 'impossible', 'possible', 'unless', 'excluding', 'including',
    # Extrema, comparison, change direction
    'minimum', 'maximum', 'min', 'max', 'least', 'most', 'lowest', 'highest',
    'smallest', 'largest', 'shortest', 'longest', 'shallowest', 'deepest',
    'increase', 'increases', 'increasing', 'increased',
    'decrease', 'decreases', 'decreasing', 'decreased',
    'higher', 'lower', 'more', 'less', 'greater', 'lesser', 'smaller', 'larger',
    'faster', 'slower', 'hotter', 'colder', 'warmer', 'cooler', 'stronger', 'weaker',
    'above', 'below', 'over', 'under', 'up', 'down', 'upward', 'downward',
    'rise', 'fall', 'gain', 'loss', 'add', 'added', 'remove', 'removed',
    'reject', 'rejected', 'absorb', 'absorbed', 'supply', 'supplied',
    # Written-out numbers and fractions (e.g., half vs one-third)
    'zero', 'one', 'two', 'three', 'four', 'five', 'six', 'seven', 'eight',
    'nine', 'ten', 'half', 'third', 'fourth', 'quarter', 'fifth', 'twice',
    'thrice', 'double', 'triple', 'single', 'quadruple', 'full',
    # Spatial, orientation, sequence, order
    'before', 'after', 'first', 'second', 'third', 'fourth', 'initial', 'final',
    'inlet', 'outlet', 'input', 'output', 'suction', 'discharge', 'intake', 'exhaust',
    'enter', 'entering', 'exit', 'exiting', 'leaving',
    'inside', 'outside', 'inner', 'outer', 'internal', 'external', 'interior', 'exterior',
    'left', 'right', 'clockwise', 'counterclockwise', 'cw', 'ccw',
    'top', 'bottom', 'front', 'back', 'rear', 'forward', 'reverse', 'backward',
    'parallel', 'series', 'perpendicular', 'horizontal', 'vertical',
    'axial', 'radial', 'tangential', 'longitudinal', 'transverse', 'circumferential', 'hoop',
    'normal', 'shear', 'direct', 'indirect', 'open', 'closed',
    'fixed', 'free', 'hinged', 'pinned', 'clamped', 'simply', 'cantilever',
    'hollow', 'solid', 'thin', 'thick',
    # Engineering, thermodynamics, fluids, MD, math qualifiers
    'compression', 'compressive', 'tension', 'tensile', 'bending', 'torsion', 'torsional', 'polar',
    'positive', 'negative', 'absolute', 'gage', 'gauge', 'vacuum',
    'static', 'dynamic', 'kinetic', 'potential', 'actual', 'ideal', 'theoretical',
    'reversible', 'irreversible', 'isentropic', 'isothermal', 'adiabatic',
    'isobaric', 'isochoric', 'isometric', 'polytropic', 'constant', 'variable',
    'steady', 'unsteady', 'transient', 'laminar', 'turbulent',
    'compressible', 'incompressible', 'subsonic', 'supersonic',
    'saturated', 'superheated', 'subcooled', 'wet', 'dry', 'liquid', 'vapor', 'vapour', 'gas',
    'melting', 'boiling', 'freezing', 'condensing', 'evaporating',
    'heating', 'cooling', 'humidifying', 'dehumidifying',
    'ac', 'dc', 'alternating', 'anode', 'cathode', 'ferrous', 'nonferrous',
    'ductile', 'brittle', 'elastic', 'plastic', 'hard', 'soft',
    'annealing', 'tempering', 'hardening', 'normalizing', 'carburizing', 'quenched',
    'cold', 'hot', 'climb', 'conventional',
    'spur', 'helical', 'bevel', 'worm', 'plain', 'ball', 'roller', 'journal', 'thrust',
    'simple', 'compound', 'differential', 'square', 'acme', 'buttress', 'metric', 'coarse', 'fine',
    'effective', 'gross', 'net', 'total', 'brake', 'indicated', 'friction',
    'thermal', 'mechanical', 'volumetric', 'hydraulic', 'overall', 'specific', 'molar',
    'mass', 'volume', 'weight', 'density', 'pressure', 'temperature', 'enthalpy', 'entropy',
    'work', 'heat', 'power', 'efficiency', 'cop', 'eer',
    'diameter', 'radius', 'circumference', 'area', 'length', 'width', 'height', 'depth', 'thickness',
    'pitch', 'lead', 'module', 'addendum', 'dedendum', 'clearance', 'backlash',
    'mean', 'median', 'mode', 'variance', 'standard', 'sample', 'population',
    'nominal', 'present', 'future', 'annual', 'monthly', 'quarterly', 'semiannually', 'daily', 'continuous',
    'sine', 'cosine', 'tangent', 'sin', 'cos', 'tan', 'convex', 'concave',
})

UNIT_FAMILIES = {
    'kw': 'power_si', 'w': 'power_w', 'mw': 'power_mw', 'hp': 'power_hp', 'bhp': 'power_hp',
    'kj': 'energy_si', 'j': 'energy_j', 'mj': 'energy_mj', 'btu': 'energy_imp', 'kcal': 'energy_cal',
    'pa': 'press_pa', 'kpa': 'press_kpa', 'mpa': 'press_mpa', 'psi': 'press_psi', 'psia': 'press_psi',
    'psig': 'press_psi', 'bar': 'press_bar', 'atm': 'press_atm', 'mmhg': 'press_mmhg', 'inhg': 'press_inhg',
    'c': 'temp_c', 'degc': 'temp_c', 'f': 'temp_f', 'degf': 'temp_f', 'k': 'temp_k', 'r': 'temp_r',
    'mm': 'len_mm', 'cm': 'len_cm', 'm': 'len_m', 'km': 'len_km', 'in': 'len_in', 'ft': 'len_ft',
    'kg': 'mass_kg', 'g': 'mass_g', 'lb': 'mass_lb', 'lbm': 'mass_lb', 'tons': 'mass_ton', 'ton': 'mass_ton',
    'n': 'force_n', 'kn': 'force_kn', 'lbf': 'force_lbf',
    'rpm': 'speed_rpm', 'rad': 'angle_rad', 'deg': 'angle_deg',
}

FIGURE_RE = re.compile(r'\b(?:figure|fig\.?|diagram|shown|sketch|graph|chart\s+below|below\s+figure)\b', re.I)


def s(v):
    return '' if v is None else str(v).strip()


def short(t, n=120):
    t = re.sub(r'\s+', ' ', s(t))
    return t if len(t) <= n else t[:n - 3] + '...'


def fix_ocr(t):
    """Normalize common OCR noise and Unicode variants for matching."""
    t = s(t)
    if not t:
        return ''
    t = t.replace('\u2212', '-').replace('\u2013', '-').replace('\u2014', '-')
    t = t.replace('\u00d7', 'x').replace('\u00b2', '2').replace('\u00b3', '3')
    t = t.replace('\u00b0', ' deg ').replace('\u00ba', ' deg ')
    t = re.sub(r"['’]", '', t)  # don't -> dont so negation words stay intact
    # Letter O/o adjacent to digits -> 0
    t = re.sub(r'(?<=\d)[oO]|[oO](?=\d)', '0', t)
    # Letter l/I sandwiched between digits -> 1
    t = re.sub(r'(?<=\d)[lI](?=\d)', '1', t)
    # Normalize spaced units like "kg / m3" -> "kg/m3"
    t = re.sub(r'\s*/\s*', '/', t)
    # Separate trailing % so "20%" -> "20 percent"
    t = re.sub(r'(\d)\s*%', r'\1 percent', t)
    return t


def normalize_nums(t):
    """Extract canonical numeric values as a frozenset of strings.

    Preserves negative signs when a minus directly precedes a number (not a hyphenated word),
    so -20.5 C does not match +20.5 C.
    """
    cleaned = fix_ocr(t)
    out = set()
    # Match optional unary minus (not preceded by a letter or digit) + number
    for m in re.finditer(r'(?<![A-Za-z0-9.])(-\s*)?(\d[\d,]*\.?\d*)', cleaned):
        sign = '-' if m.group(1) else ''
        raw = m.group(2).replace(',', '').rstrip('.')
        if not raw:
            continue
        try:
            val = float(sign + raw)
            if val == 0:
                val = 0.0
            out.add('%.6g' % val)
        except ValueError:
            pass
    return frozenset(out)


def tokens(t):
    """Normalized alphanumeric token set (words + canonical numbers) for Jaccard similarity."""
    cleaned = fix_ocr(t).lower()
    raw = re.findall(r'[a-z0-9]+(?:\.[0-9]+)?', cleaned)
    out = set()
    for tok in raw:
        if re.fullmatch(r'\d+(?:\.\d+)?', tok):
            try:
                out.add('%.6g' % float(tok))
                continue
            except ValueError:
                pass
        out.add(tok)
    return frozenset(out)


def word_tokens(t):
    """Normalized non-numeric word set (keeps negation & qualifier words)."""
    cleaned = fix_ocr(t).lower()
    return frozenset(re.findall(r'[a-z][a-z0-9]*', cleaned))


def opposite_word_conflict(q1, q2):
    """Return sorted list of guard words that appear in one question and not the other."""
    diff = word_tokens(q1) ^ word_tokens(q2)
    hits = diff & OPPOSITE_GUARD_WORDS
    return sorted(hits)


def needs_figure(text, flag=False):
    return bool(flag) or bool(FIGURE_RE.search(s(text)))


def _primary_num_and_unit(ans_text):
    cleaned = fix_ocr(ans_text)
    m = re.search(r'(?<![A-Za-z0-9.])(-\s*)?(\d[\d,]*\.?\d*)(?:\s*[x*]\s*10\s*\^?\s*([+-]?\d+))?\s*([A-Za-z/%]+)?', cleaned)
    if not m:
        return None, ''
    sign = '-' if m.group(1) else ''
    raw = m.group(2).replace(',', '').rstrip('.')
    try:
        val = float(sign + raw)
        if m.group(3):
            val *= 10 ** int(m.group(3))
    except ValueError:
        return None, ''
    unit = (m.group(4) or '').lower().strip('.,;:')
    return val, unit


def answers_agree(src_ans, bank_ans, tol=0.015):
    """Return True if two answer texts agree (handles rounding and formatting; ignores option letters)."""
    a = s(src_ans)
    b = s(bank_ans)
    if not a or not b:
        return False
    # Handle multi-key bank answers like "B / D" separated by " / "
    parts_b = [p.strip() for p in b.split(' / ') if p.strip()] or [b]
    for pb in parts_b:
        if _single_answer_agrees(a, pb, tol=tol):
            return True
    return False


def _single_answer_agrees(a, b, tol=0.015):
    ta = tokens(a)
    tb = tokens(b)
    if not ta or not tb:
        return False
    if ta == tb:
        return True
    va, ua = _primary_num_and_unit(a)
    vb, ub = _primary_num_and_unit(b)
    if va is not None and vb is not None:
        # Check obvious incompatible units when both carry known unit labels
        fa = UNIT_FAMILIES.get(ua)
        fb = UNIT_FAMILIES.get(ub)
        if fa and fb and fa != fb:
            return False
        if va == 0 and vb == 0:
            return True
        denom = max(abs(va), abs(vb), 1e-12)
        if abs(va - vb) / denom <= tol:
            return True
        return False
    # Text answers: require strong token overlap and no opposite-word conflict
    if opposite_word_conflict(a, b):
        return False
    jac = len(ta & tb) / len(ta | tb)
    if jac >= 0.75:
        return True
    na = re.sub(r'[^a-z0-9]+', '', fix_ocr(a).lower())
    nb = re.sub(r'[^a-z0-9]+', '', fix_ocr(b).lower())
    if na and nb and (na == nb or (min(len(na), len(nb)) >= 6 and (na in nb or nb in na))):
        return True
    return False


def _cache_path_for(bank_path):
    absp = os.path.abspath(bank_path)
    if os.path.normcase(absp) == os.path.normcase(os.path.abspath(DEFAULT_BANK)):
        return os.path.join(CACHE_DIR, 'bank_index.pkl')
    h = hashlib.md5(os.path.normcase(absp).encode('utf-8')).hexdigest()[:10]
    return os.path.join(CACHE_DIR, f'bank_index_{h}.pkl')


class BankIndex:
    """In-memory + cached index of MASTER Question Bank.xlsx."""

    def __init__(self, bank_path, meta, cards, postings):
        self.bank_path = bank_path
        self.meta = meta
        self.cards = cards          # dict: CardID -> card dict
        self.postings = postings    # dict: token -> list[CardID]

    @classmethod
    def load(cls, bank_path=None, rebuild=False):
        bank_path = os.path.abspath(bank_path or os.environ.get('QB_BANK') or DEFAULT_BANK)
        if not os.path.exists(bank_path):
            raise FileNotFoundError(f'Bank workbook not found: {bank_path}')
        st = os.stat(bank_path)
        sig = {'path': os.path.normcase(bank_path), 'mtime_ns': st.st_mtime_ns, 'size': st.st_size, 'version': INDEX_VERSION}
        cpath = _cache_path_for(bank_path)
        if not rebuild and os.path.exists(cpath):
            try:
                with open(cpath, 'rb') as f:
                    data = pickle.load(f)
                if data.get('meta') == sig:
                    return cls(bank_path, sig, data['cards'], data['postings'])
            except Exception:
                pass
        return cls._build_and_save(bank_path, sig, cpath)

    @classmethod
    def _build_and_save(cls, bank_path, sig, cpath):
        try:
            import openpyxl
        except ImportError:
            sys.exit('openpyxl is missing: py -m pip install openpyxl')
        wb = openpyxl.load_workbook(bank_path, read_only=True, data_only=True)
        ws = wb['Questions']
        rows = ws.iter_rows(values_only=True)
        hdr = [s(h) for h in next(rows)]
        ix = {h: i for i, h in enumerate(hdr)}

        cards = {}
        raw_postings = collections.defaultdict(list)
        for r in rows:
            cid = s(r[ix['CardID']]) if 'CardID' in ix else ''
            if not cid:
                continue
            q = s(r[ix['Question']]) if 'Question' in ix else ''
            toks = tokens(q)
            wtoks = word_tokens(q)
            nset = normalize_nums(q)
            ans = s(r[ix['Answer']]) if 'Answer' in ix else ''
            ans_txt = s(r[ix['Answer text']]) if 'Answer text' in ix else ''
            opts = {L: (s(r[ix[L]]) if L in ix else '') for L in 'ABCD'}
            if not ans_txt and ans:
                ans_txt = ' / '.join(opts.get(L, '') for L in re.findall(r'[A-D]', ans.upper()) if opts.get(L))
            cards[cid] = {
                'CardID': cid,
                'Question': q,
                'A': opts['A'], 'B': opts['B'], 'C': opts['C'], 'D': opts['D'],
                'Answer': ans,
                'Answer text': ans_txt,
                'Status': s(r[ix['Status']]) if 'Status' in ix else '',
                'Type': s(r[ix['Type']]) if 'Type' in ix else '',
                'Subject Area': s(r[ix['Subject Area']]) if 'Subject Area' in ix else '',
                'Topic': s(r[ix['Topic']]) if 'Topic' in ix else '',
                'Subtopic': s(r[ix['Subtopic']]) if 'Subtopic' in ix else '',
                'Sub-subtopic': s(r[ix['Sub-subtopic']]) if 'Sub-subtopic' in ix else '',
                'Group': s(r[ix['Group']]) if 'Group' in ix else '',
                'Sheet': s(r[ix['Sheet']]) if 'Sheet' in ix else '',
                'Source': s(r[ix['Source']]) if 'Source' in ix else '',
                'Basis': s(r[ix['Basis']]) if 'Basis' in ix else '',
                '_tokens': toks,
                '_wtoks': wtoks,
                '_nums': nset,
            }
            for w in wtoks:
                if w not in STOPWORDS and len(w) >= 2:
                    raw_postings[w].append(cid)
        wb.close()

        # Drop ultra-frequent generic tokens (>5000 hits) from the inverted index
        postings = {w: cids for w, cids in raw_postings.items() if len(cids) <= 5000}
        os.makedirs(os.path.dirname(cpath), exist_ok=True)
        tmp = cpath + '.tmp'
        with open(tmp, 'wb') as f:
            pickle.dump({'meta': sig, 'cards': cards, 'postings': postings}, f, protocol=pickle.HIGHEST_PROTOCOL)
        os.replace(tmp, cpath)
        return cls(bank_path, sig, cards, postings)

    def search(self, question, top=3, min_sim=0.30):
        """Return top-N candidate bank matches for a question stem."""
        q_tok = tokens(question)
        q_wtok = word_tokens(question)
        q_nums = normalize_nums(question)
        if not q_tok:
            return []

        informative = [w for w in q_wtok if w in self.postings]
        if len(informative) >= 2:
            counts = collections.Counter()
            for w in informative:
                for cid in self.postings[w]:
                    counts[cid] += 1
            min_hits = 2 if len(informative) >= 4 else 1
            pool = [cid for cid, cnt in counts.items() if cnt >= min_hits]
        elif len(informative) == 1:
            pool = self.postings[informative[0]]
        else:
            pool = self.cards.keys()

        scored = []
        for cid in pool:
            c = self.cards[cid]
            bt = c['_tokens']
            if not bt:
                continue
            sim = len(q_tok & bt) / len(q_tok | bt)
            bw = c['_wtoks']
            wsim = (len(q_wtok & bw) / len(q_wtok | bw)) if (q_wtok and bw) else sim
            rank = max(sim, 0.95 * wsim)
            if rank < min_sim:
                continue
            b_nums = c['_nums']
            same_nums = (q_nums == b_nums)
            scored.append({
                'CardID': cid,
                'sim': round(sim, 4),
                'word_sim': round(wsim, 4),
                'rank': round(rank, 4),
                'same_nums': same_nums,
                'q_nums': sorted(q_nums),
                'bank_nums': sorted(b_nums),
                'opp_words': opposite_word_conflict(question, c['Question']),
                'Status': c['Status'],
                'Answer': c['Answer'],
                'Answer text': c['Answer text'],
                'Subject Area': c['Subject Area'],
                'Topic': c['Topic'],
                'Subtopic': c['Subtopic'],
                'Group': c['Group'],
                'Sheet': c['Sheet'],
                'Question': c['Question'],
                'Basis': c['Basis'],
            })
        scored.sort(key=lambda x: (-x['sim'], -x['word_sim'], x['CardID']))
        return scored[:top]


def format_match(m, indent='  '):
    num_tag = 'SAME NUMS' if m['same_nums'] else f"DIFF NUMS (src={m['q_nums'][:6]} vs bank={m['bank_nums'][:6]})"
    opp_tag = f" | OPP-GUARD: {', '.join(m['opp_words'])}" if m['opp_words'] else ''
    lines = [
        f"{indent}{m['CardID']} [{m['Status']}] sim={m['sim']:.2f} wsim={m['word_sim']:.2f} | {num_tag}{opp_tag}",
        f"{indent}  File: {m['Subject Area']} > {m['Topic']} | {m['Subtopic']}",
        f"{indent}  Q: {short(m['Question'], 220)}",
        f"{indent}  Ans: {m['Answer']} {short(m['Answer text'], 100)}",
    ]
    if m['Basis']:
        lines.append(f"{indent}  Basis: {short(m['Basis'], 180)}")
    return '\n'.join(lines)


def main():
    sys.stdout.reconfigure(encoding='utf-8')
    ap = argparse.ArgumentParser(description='Search the live MASTER Question Bank using a shared cached index.')
    ap.add_argument('pos_query', nargs='?', default='', help='question text to search')
    ap.add_argument('--query', '-q', default='', help='question text to search')
    ap.add_argument('--batch', '-b', default='', help='questions.json or items.json to search in batch')
    ap.add_argument('--top', type=int, default=3, help='number of top candidates per question (default 3)')
    ap.add_argument('--min-sim', type=float, default=0.30, help='minimum similarity threshold (default 0.30)')
    ap.add_argument('--rebuild', action='store_true', help='force rebuild of the cached index')
    ap.add_argument('--json', action='store_true', dest='as_json', help='output JSON')
    a = ap.parse_args()

    idx = BankIndex.load(rebuild=a.rebuild)
    query = a.query or a.pos_query

    if a.rebuild and not query and not a.batch:
        print(f'Index rebuilt: {len(idx.cards)} cards from {idx.bank_path}')
        return

    if query:
        hits = idx.search(query, top=a.top, min_sim=a.min_sim)
        if a.as_json:
            print(json.dumps(hits, ensure_ascii=False, indent=1))
            return
        print(f'Query ({len(idx.cards)} bank cards): {short(query, 180)}')
        if not hits:
            print('  (no match above %.2f)' % a.min_sim)
        for h in hits:
            print(format_match(h))
        return

    if a.batch:
        raw = json.load(open(a.batch, encoding='utf-8-sig'))
        items = raw.get('questions', []) if isinstance(raw, dict) else raw
        results = []
        for i, it in enumerate(items, 1):
            stem = s(it.get('stem') or it.get('q') or it.get('Question'))
            hits = idx.search(stem, top=a.top, min_sim=a.min_sim)
            rec = {
                'idx': i,
                'page': it.get('page', it.get('p', '')),
                'number': it.get('number', it.get('n', '')),
                'stem': stem,
                'matches': hits,
            }
            results.append(rec)
        if a.as_json:
            print(json.dumps(results, ensure_ascii=False, indent=1))
            return
        matched = sum(1 for r in results if r['matches'])
        print(f'Batch {a.batch}: {len(results)} questions checked against {len(idx.cards)} bank cards ({matched} with matches >= {a.min_sim:.2f}).')
        for r in results:
            print(f"\n[{r['idx']}] p{r['page']} #{r['number']}: {short(r['stem'], 160)}")
            if not r['matches']:
                print('  (no close match)')
            for h in r['matches']:
                print(format_match(h))
        return

    ap.print_help()


if __name__ == '__main__':
    main()
