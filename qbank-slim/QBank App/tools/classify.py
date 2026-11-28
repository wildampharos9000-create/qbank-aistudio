#!/usr/bin/env python3
r"""QBank card classifier - free, runs on this PC, uses no AI service.

It reads MASTER Question Bank.xlsx and checks two things on every card:

  1. Card type.  "Problem solving" (the question gives values and asks for a computed
     result) or "Theory" (a term, a fact, a rule). Decided by fixed rules from the wording
     of the question and the look of the answer. The other options are never read as
     subject matter.
  2. Where the card is filed: Subject Area > Topic > Subtopic. The program learns what
     each topic's cards look like from the bank itself, hiding each card's own tag while
     it is being judged, and compares the card with its most similar cards. When both
     checks point to the same other topic, the card is listed as a suggestion. Checked by
     hand on 2026-11-12, the strongest suggestions were right about four times in five,
     which is not good enough to move cards unattended. So filing is never changed by the
     program alone: every case goes to classify\SUGGESTIONS.xlsx, where Y in the first
     column means "change it" and K means "keep it as it is, and stop asking".

Nothing is written unless --apply is given. Every change is backed up and logged, and
--undo puts the last applied run back.

    python classify.py                 analyse, write classify\SUGGESTIONS.xlsx
    python classify.py --apply         also write the sure card types, and the rows marked Y
    python classify.py --ask           analyse, then ask in the window whether to write
    python classify.py --undo          put back what the last --apply changed
"""
import argparse, collections, datetime, hashlib, json, os, re, shutil, subprocess, sys, time

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)                       # QBank App
QBANK = os.path.dirname(ROOT)                      # folder holding the workbook
MASTER = 'MASTER Question Bank.xlsx'
SHEET = 'Questions'
OUT = os.path.join(ROOT, 'classify')
T0 = time.time()


def log(msg=''):
    print(msg, flush=True)


def bar(n, total, title):
    w = 20
    done = int(w * n / max(1, total))
    log('[%s%s] Step %d of %d - %s  (%s)' % ('#' * done, '-' * (w - done), n, total, title,
                                             datetime.datetime.now().strftime('%H:%M:%S')))


def need_libs():
    try:
        import openpyxl, numpy, scipy, sklearn  # noqa
        return True
    except ImportError:
        pass
    log('Installing the libraries this needs (one time, about 100 MB): openpyxl numpy scipy scikit-learn')
    r = subprocess.run([sys.executable, '-m', 'pip', 'install', '--user', '--quiet',
                        '--disable-pip-version-check', 'openpyxl', 'numpy', 'scipy', 'scikit-learn'])
    if r.returncode != 0:
        log('Could not install them (no internet?). Run this again later.')
        return False
    import importlib, site
    importlib.invalidate_caches()
    try:
        sys.path.append(site.getusersitepackages())
        import openpyxl, numpy, scipy, sklearn  # noqa
        return True
    except ImportError:
        log('Installed. Please run this once more.')
        return False


def s(x):
    return '' if x is None else str(x).strip()


# --------------------------------------------------------------------------- card type
NUM = r'(?<![A-Za-z])[-+−]?(?:\d[\d,]*\.?\d*|\.\d+)'
num_re = re.compile(NUM)
NUMWORD = re.compile(r'\b(two|three|four|five|six|seven|eight|nine|ten|twice|thrice|half|double|triple)\b', re.I)
MATHSYM = re.compile(r'[=^√∫∑πθ∞≤≥±²³∂]'
                     r'|\b(?:sin|cos|tan|cot|sec|csc|log|ln|dy/dx|d/dx|lim)\b'
                     r'|\b[xyz]\s*[\+\-\*/\^=]|\d\s*[xyz]\b|\bf\s*\(', re.I)
COMPUTE = re.compile(r'\b(find|determine|compute|calculate|solve|evaluate|simplify|differentiate|integrate|convert'
                     r'|how (?:much|many|long|far|fast|high|old|soon|deep|tall|wide|large|heavy)'
                     r'|what (?:is|are|was|will be|would be|must be|should be) (?:the|its|his|her|their)\b'
                     r'|what (?:\w+ ){0,3}(?:is|are) (?:required|needed|necessary|developed|produced|transmitted)'
                     r'|estimate|approximate the|express)\b', re.I)
RECALL = re.compile(r'\b(is (?:called|known as|termed|referred to as|defined as)|are called|refers to|known as'
                    r'|what do you call|according to|as per|per (?:the )?(?:code|psme|asme|pme)|code (?:requires|states)'
                    r'|shall (?:be|not|have)|should not exceed|not (?:be )?(?:less|more|greater) than|is usually|are usually'
                    r'|is generally|usually|typical(?:ly)?|commonly|normally|recommended|standard|as a rule'
                    r'|range(?:s)? (?:from|of|between)|vary between|varies (?:from|between)|is about|of about|is approximately'
                    r'|minimum (?:required|allowable|permissible)|maximum (?:allowable|permissible)|how many (?:types|kinds|classes|parts|strokes|laws|elements))\b', re.I)
LABEL_BEFORE = re.compile(r'(SAE|AISI|ASTM|ASME|ANSI|R-?|No\.|#|Type|Class|Grade|Schedule|Sch\.?|Rule|Section|Article|RA|R\.A\.)\s*$', re.I)
UNITWORD = re.compile(r'^[a-zA-Z°µΩ%/\.\-²³· ]{0,14}$')


def mathy(t):
    """True when a text is a value or an expression, not words."""
    t = s(t)
    if not t:
        return False
    core = re.sub(r'^[~≈$₱]\s*|^(?:php|p|about|approx\.?|approximately)\s+(?=[\d.])', '', t, flags=re.I)
    words = re.findall(r'[A-Za-z]{4,}', core)
    digits = sum(c.isdigit() for c in core)
    if num_re.match(core):
        rest = core[num_re.match(core).end():]
        if len(words) <= 2 or digits >= 0.2 * len(core.replace(' ', '')):
            return True
        return len(rest.split()) <= 4
    if len(core) <= 60 and len(words) <= 1 and (digits or MATHSYM.search(core)):
        return True                      # y = k/x ; (5, 2) ; {-1, 0, 1} ; 3x - 2y = 12
    return False


def given_values(q):
    out = []
    for m in num_re.finditer(q):
        if LABEL_BEFORE.search(q[max(0, m.start() - 9):m.start()]):
            continue
        out.append(m.group(0))
    return out


def card_type(r):
    """-> (label, sure, reason).  label '' when the rules cannot tell."""
    q = s(r.get('Question'))
    opts = [s(r.get(k)) for k in 'ABCD']
    opts = [o for o in opts if o]
    ans = s(r.get('Answer text'))
    if not ans and s(r.get('Answer'))[:1] in ('A', 'B', 'C', 'D'):
        ans = s(r.get(s(r.get('Answer'))[0]))
    if len(q) < 8:
        return '', False, 'question text too short'
    real = [o for o in opts if not re.match(r'^(all|none|both|either|neither|any)\b|^[a-d]\s*(&|and|,|or)\s*[a-d]\b', o, re.I)]
    if real:
        n_m = sum(mathy(o) for o in real)
        value_answer = n_m >= max(1, len(real) - 1) and (n_m >= 2 or len(real) == 1)
        word_answer = n_m == 0
    else:
        value_answer = mathy(ans)
        word_answer = bool(ans) and not value_answer
    vals = given_values(q)
    ev = []
    if len(vals) >= 2: ev.append('gives %d values' % len(vals))
    if COMPUTE.search(q): ev.append('asks for a computed result')
    if MATHSYM.search(q): ev.append('has an expression')
    if len(vals) < 2 and NUMWORD.search(q): ev.append('gives quantities in words')
    if s(r.get('Group')) in ('MESL', 'MATH') and value_answer: ev.append('mathematics item')
    recall = bool(RECALL.search(q))
    if value_answer:
        if len(ev) >= 2 and not (recall and len(vals) <= 1 and not MATHSYM.search(q)):
            return 'Problem solving', len(ev) >= 3 or len(vals) >= 3, 'answer is a value; question ' + ', '.join(ev)
        if not vals and not MATHSYM.search(q) and not COMPUTE.search(q):
            return 'Theory', True, 'answer is a value to remember; the question gives nothing to compute from'
        if recall and len(vals) <= 1 and not MATHSYM.search(q):
            return 'Theory', len(vals) == 0, 'answer is a value to remember (wording of a rule or usual figure)'
        return '', False, 'answer is a value but the question gives too little to tell'
    if word_answer:
        if len(vals) >= 3 and (COMPUTE.search(q) or MATHSYM.search(q)):
            return '', False, 'worded answer but the question reads like a computation'
        return 'Theory', len(vals) <= 1 and not MATHSYM.search(q), 'answer is in words'
    return '', False, 'answers are a mix of values and words'


# --------------------------------------------------------------------------- reading
def read_bank(path):
    import openpyxl
    wb = openpyxl.load_workbook(path, read_only=True)
    ws = wb[SHEET]
    it = ws.iter_rows(values_only=True)
    hdr = [s(h) for h in next(it)]
    rows = []
    for n, v in enumerate(it, start=2):
        if not v or not s(v[0]):
            continue
        r = dict(zip(hdr, v))
        r['_row'] = n
        rows.append(r)
    wb.close()
    return hdr, rows


def read_outline(folder):
    """Subject Area -> Topic -> {Subtopic: [Sub-subtopic]} from TOPIC OUTLINE.md (may be missing)."""
    path = os.path.join(folder, 'TOPIC OUTLINE.md')
    tax, area, topic, sub = {}, None, None, None
    if not os.path.exists(path):
        return tax
    for line in open(path, encoding='utf-8'):
        line = re.sub(r'\s*<!--.*?-->', '', line)   # outline_sync marks the lines it added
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


def load_json(path, default):
    try:
        with open(path, encoding='utf-8') as f:
            return json.load(f)
    except Exception:
        return default


def save_json(path, obj):
    tmp = path + '.tmp'
    with open(tmp, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=1)
    os.replace(tmp, path)


def update_locks():
    """Cards whose filing or type John set by hand on the phone are never touched again."""
    path = os.path.join(OUT, 'locked.json')
    locks = load_json(path, {})
    pe = load_json(os.path.join(ROOT, 'sync', 'phone-edits.json'), {})
    for cid, rec in (pe.get('edits') or {}).items():
        f = (rec or {}).get('fields') or {}
        for k, col in (('subjectArea', 'Subject Area'), ('topic', 'Topic'), ('subtopic', 'Subtopic'), ('subsubtopic', 'Sub-subtopic'), ('type', 'Type')):
            if k in f:
                locks.setdefault(cid, {})[col] = (rec.get('at') or '')
    for cid, whats in load_json(os.path.join(OUT, 'keep.json'), {}).items():
        for what in whats:
            cols = {'Card type': ['Type'], 'Topic': ['Subject Area', 'Topic'], 'Subtopic': ['Subtopic']}.get(what, [])
            for c in cols:
                locks.setdefault(cid, {})[c] = 'kept (K in SUGGESTIONS.xlsx)'
    save_json(path, locks)
    return locks


# --------------------------------------------------------------------------- filing
def card_text(r):
    q = s(r.get('Question'))
    a = s(r.get('Answer text'))
    if not a and s(r.get('Answer'))[:1] in ('A', 'B', 'C', 'D'):
        a = s(r.get(s(r.get('Answer'))[0]))
    return q + ' || ' + q + ' || ' + a      # whole question twice, the right answer once, no wrong options


def vectors(texts):
    from sklearn.feature_extraction.text import TfidfVectorizer
    from scipy.sparse import hstack
    wv = TfidfVectorizer(ngram_range=(1, 2), min_df=2, sublinear_tf=True,
                         token_pattern=r"(?u)\b[a-zA-Z][a-zA-Z\-']+\b|[°%√π∫]")
    cv = TfidfVectorizer(analyzer='char_wb', ngram_range=(3, 5), min_df=3, sublinear_tf=True, max_features=150000)
    Xw = wv.fit_transform(texts)
    return Xw, hstack([Xw, cv.fit_transform(texts)]).tocsr()


def judge(X, Xw, y, weight, min_class=5, folds=5, tick=None):
    """For every card: what the other cards say its label should be, with its own label hidden.

    returns dict of arrays: pred, margin, cur_rank, knn, knn_share, knn_cur
    """
    import numpy as np
    from sklearn.svm import LinearSVC
    from sklearn.model_selection import StratifiedKFold
    n = len(y)
    y = np.array(y, dtype=object)
    cnt = collections.Counter(y)
    ok = np.array([bool(v) and cnt[v] >= min_class for v in y])
    classes = sorted(set(y[ok]))
    out = {'pred': [''] * n, 'margin': [0.0] * n, 'cur_rank': [99] * n,
           'knn': [''] * n, 'knn_share': [0.0] * n, 'knn_cur': [0.0] * n}
    if len(classes) < 2:
        return out
    ci = {c: i for i, c in enumerate(classes)}
    D = np.full((n, len(classes)), -9.0)
    idx = np.where(ok)[0]
    k = min(folds, min(cnt[c] for c in classes))
    k = max(2, k)
    rest = np.where(~ok)[0]
    for f, (tr, te) in enumerate(StratifiedKFold(k, shuffle=True, random_state=0).split(idx, y[idx])):
        m = LinearSVC(C=0.5)
        m.fit(X[idx[tr]], y[idx[tr]], sample_weight=weight[idx[tr]])
        cols = [ci[c] for c in m.classes_]
        dec = m.decision_function(X[idx[te]])
        if dec.ndim == 1:
            dec = np.column_stack([-dec, dec])
        D[np.ix_(idx[te], cols)] = dec
        if f == 0 and len(rest):
            dec = m.decision_function(X[rest])
            if dec.ndim == 1:
                dec = np.column_stack([-dec, dec])
            D[np.ix_(rest, cols)] = dec
        if tick:
            tick(f + 1, k)
    order = np.argsort(-D, axis=1)
    for i in range(n):
        out['pred'][i] = classes[order[i, 0]]
        out['margin'][i] = float(D[i, order[i, 0]] - D[i, order[i, 1]])
        if y[i] in ci:
            out['cur_rank'][i] = int(np.where(order[i] == ci[y[i]])[0][0]) + 1
    S = (Xw @ Xw.T).tocsr()
    S.setdiag(0)
    for i in range(n):
        a, b = S.indptr[i], S.indptr[i + 1]
        if a == b:
            continue
        data, ind = S.data[a:b], S.indices[a:b]
        kk = min(10, len(data))
        top = np.argpartition(-data, kk - 1)[:kk]
        v = collections.Counter()
        for j in top:
            if y[ind[j]]:
                v[y[ind[j]]] += float(data[j]) ** 2 * float(weight[ind[j]])
        tot = sum(v.values())
        if not v or tot <= 0:
            continue
        best, w = v.most_common(1)[0]
        out['knn'][i] = best
        out['knn_share'][i] = w / tot
        out['knn_cur'][i] = v.get(y[i], 0.0) / tot
    return out


SURE = dict(margin=0.8, share=0.75, cur_rank=4, cur_share=0.10)
MAYBE = dict(margin=0.3, share=0.5)


def tier(j, i, cur):
    p = j['pred'][i]
    if not p or p == cur:
        return ''
    if p != j['knn'][i]:
        return ''
    if (j['margin'][i] >= SURE['margin'] and j['knn_share'][i] >= SURE['share']
            and j['cur_rank'][i] >= SURE['cur_rank'] and j['knn_cur'][i] <= SURE['cur_share']):
        return 'sure'
    if j['margin'][i] >= MAYBE['margin'] and j['knn_share'][i] >= MAYBE['share']:
        return 'maybe'
    return ''


def analyse(rows, locks, do_filing=True):
    """-> list of proposals {cid,row,field(s),now,to,tier,reason}"""
    import numpy as np
    props = []
    # ---- type
    bar(2, 5, 'Checking the card type of every card')
    for r in rows:
        cid = s(r['CardID'])
        if 'Type' in locks.get(cid, {}):
            continue
        lab, sure, why = card_type(r)
        now = s(r.get('Type'))
        if not lab or lab == now:
            continue
        if lab == 'Theory' and now.lower().startswith('direct'):
            continue                                   # "Direct answer" is a theory card without options
        if now and not sure:
            t = 'maybe'                                # an existing type is only overruled when the rules are sure
        else:
            t = 'sure' if (sure or not now) and (lab == 'Theory' or sure) else 'maybe'
        props.append(dict(cid=cid, row=r['_row'], what='Card type', now={'Type': now}, to={'Type': lab},
                          tier=t, reason=why))
    if not do_filing:
        return props
    # ---- topic
    bar(3, 5, 'Checking the topic of every card (the slowest step, a few minutes)')
    texts = [card_text(r) for r in rows]
    Xw, X = vectors(texts)
    w = np.ones(len(rows))
    for i, r in enumerate(rows):
        if any(k in locks.get(s(r['CardID']), {}) for k in ('Subject Area', 'Topic')):
            w[i] = 3.0
    SEP = ' > '
    ytop = [s(r.get('Subject Area')) + SEP + s(r.get('Topic')) if s(r.get('Topic')) else '' for r in rows]
    j = judge(X, Xw, ytop, w, tick=lambda a, b: log('      part %d of %d done (%d s so far)' % (a, b, time.time() - T0)))
    moved = {}
    for i, r in enumerate(rows):
        cid = s(r['CardID'])
        lk = locks.get(cid, {})
        if 'Subject Area' in lk or 'Topic' in lk or 'Subtopic' in lk:
            continue
        t = tier(j, i, ytop[i])
        if not ytop[i] and j['pred'][i] and j['pred'][i] == j['knn'][i] and j['knn_share'][i] >= 0.6:
            t = 'sure' if j['margin'][i] >= SURE['margin'] else 'maybe'
        if not t:
            continue
        moved[i] = t
    # ---- subtopic, inside each topic
    bar(4, 5, 'Checking the subtopic inside each topic')
    by_top = collections.defaultdict(list)
    for i in range(len(rows)):
        by_top[ytop[i]].append(i)
    sub_guess = {}                # i -> (subtopic, tier) for cards staying in their topic
    sub_for_move = {}             # i -> subtopic in the topic it is proposed for
    incoming = collections.defaultdict(list)
    for i in moved:
        incoming[j['pred'][i]].append(i)
    for top, members in by_top.items():
        if not top:
            continue
        ysub = [s(rows[i].get('Subtopic')) for i in members]
        if ';' in ''.join(ysub):
            ysub = [v.split(';')[0].strip() for v in ysub]
        kinds = collections.Counter(v for v in ysub if v)
        extra = incoming.get(top, [])
        if len(kinds) == 1 and extra:
            only = next(iter(kinds))
            for i in extra:
                sub_for_move[i] = only
        if len(kinds) < 2:
            continue
        allidx = members + extra
        ww = np.array([3.0 if 'Subtopic' in locks.get(s(rows[i]['CardID']), {}) else 1.0 for i in allidx])
        jj = judge(X[allidx], Xw[allidx], ysub + [''] * len(extra), ww, min_class=4)
        for k_, i in enumerate(members):
            if 'Subtopic' in locks.get(s(rows[i]['CardID']), {}):
                continue
            t = tier(jj, k_, ysub[k_])
            if not ysub[k_] and jj['pred'][k_] and jj['pred'][k_] == jj['knn'][k_] and jj['knn_share'][k_] >= 0.6:
                t = 'sure' if jj['margin'][k_] >= SURE['margin'] else 'maybe'
            if t:
                sub_guess[i] = (jj['pred'][k_], t, jj['margin'][k_], jj['knn_share'][k_])
        for k_, i in enumerate(extra, start=len(members)):
            if jj['pred'][k_] and (jj['pred'][k_] == jj['knn'][k_] or jj['margin'][k_] >= 0.3):
                sub_for_move[i] = jj['pred'][k_]
            else:
                sub_for_move[i] = jj['knn'][k_] or jj['pred'][k_] or ''
    for i, t in moved.items():
        r = rows[i]
        area, topic = j['pred'][i].split(SEP, 1)
        now = {'Subject Area': s(r.get('Subject Area')), 'Topic': s(r.get('Topic')), 'Subtopic': s(r.get('Subtopic'))}
        to = {'Subject Area': area, 'Topic': topic, 'Subtopic': sub_for_move.get(i, '')}
        props.append(dict(cid=s(r['CardID']), row=r['_row'], what='Topic', now=now, to=to, tier='maybe',
                          strength='Strong' if t == 'sure' else 'Fair',
                          reason='its most similar cards are filed there (%d%% of them); present topic ranks %s'
                                 % (round(100 * j['knn_share'][i]), j['cur_rank'][i] if j['cur_rank'][i] < 99 else 'nowhere'),
                          score=round(j['margin'][i] + j['knn_share'][i], 3)))
    for i, (sub, t, mg, sh) in sub_guess.items():
        if i in moved:
            continue                                   # the topic question comes first
        r = rows[i]
        props.append(dict(cid=s(r['CardID']), row=r['_row'], what='Subtopic', now={'Subtopic': s(r.get('Subtopic'))},
                          to={'Subtopic': sub}, tier='maybe', strength='Strong' if t == 'sure' else 'Fair',
                          reason='its most similar cards in this topic are filed there (%d%% of them)' % round(100 * sh),
                          score=round(mg + sh, 3)))
    return props


# --------------------------------------------------------------------------- output
def write_suggestions(props, rows, path, marks=None):
    marks = marks or {}
    import openpyxl
    from openpyxl.styles import Alignment, Font, PatternFill
    byid = {s(r['CardID']): r for r in rows}
    wb = openpyxl.Workbook()
    ws = wb.active
    ws.title = 'To decide'
    head = ['Apply? (Y = change it, K = keep as it is for good)', 'CardID', 'What', 'Now', 'Suggested', 'How strong', 'Why', 'Question', 'Answer']

    def fmt(d):
        if 'Type' in d: return d['Type'] or '(blank)'
        if 'Topic' in d: return ' > '.join([d['Subject Area'], d['Topic'], d['Subtopic'] or '(no subtopic)'])
        return d.get('Subtopic') or '(blank)'

    def fill(ws, items, mark):
        ws.append(head)
        for c in ws[1]:
            c.font = Font(bold=True); c.fill = PatternFill('solid', fgColor='DDDDDD')
            c.alignment = Alignment(wrap_text=True, vertical='top')
        for p in items:
            r = byid[p['cid']]
            a = s(r.get('Answer text')) or s(r.get(s(r.get('Answer'))[:1] or 'A') if s(r.get('Answer'))[:1] in 'ABCD' and s(r.get('Answer')) else '')
            keepmark = marks.get((p['cid'], p['what']), ('',))[0]
            ws.append([keepmark if keepmark in ('Y', 'N') else mark, p['cid'], p['what'], fmt(p['now']), fmt(p['to']), p.get('strength', 'Sure' if p['tier'] == 'sure' else 'Fair'), p['reason'], s(r.get('Question'))[:600], a[:200]])
        for col, wd in zip('ABCDEFGHI', (16, 26, 11, 44, 44, 10, 40, 80, 30)):
            ws.column_dimensions[col].width = wd
        ws.freeze_panes = 'A2'
        ws.auto_filter.ref = ws.dimensions
        for row in ws.iter_rows(min_row=2):
            for c in row:
                c.alignment = Alignment(wrap_text=True, vertical='top')

    order = {'Topic': 0, 'Subtopic': 1, 'Card type': 2}
    maybe = sorted([p for p in props if p['tier'] == 'maybe'], key=lambda p: (order[p['what']], -p.get('score', 0)))
    sure = sorted([p for p in props if p['tier'] == 'sure'], key=lambda p: (order[p['what']], p['cid']))
    fill(ws, maybe, '')
    ws2 = wb.create_sheet('Sure card types')
    fill(ws2, sure, 'Y')
    wb.save(path)


def read_marks(path):
    """CardID+What -> 'Y' / 'K' / 'N' from a SUGGESTIONS.xlsx the user filled in."""
    import openpyxl
    marks = {}
    if not os.path.exists(path):
        return marks
    wb = openpyxl.load_workbook(path, read_only=True)
    for ws in wb.worksheets:
        for v in ws.iter_rows(min_row=2, values_only=True):
            if v and v[1]:
                marks[(s(v[1]), s(v[2]))] = (s(v[0])[:1].upper(), s(v[3]), s(v[4]))
    wb.close()
    return marks


def apply_changes(changes, bank_path):
    """changes: list of (cid, {col: new}, {col: old}).  Backs up, writes, logs. -> number written"""
    import openpyxl
    from openpyxl.styles import Alignment
    stamp = datetime.datetime.now().strftime('%Y%m%d-%H%M%S')
    bdir = os.path.join(ROOT, 'backups')
    os.makedirs(bdir, exist_ok=True)
    backup = os.path.join(bdir, 'master-pre-classify-%s.xlsx' % stamp)
    shutil.copy2(bank_path, backup)
    wb = openpyxl.load_workbook(bank_path)
    ws = wb[SHEET]
    hdr = {s(c.value): c.column for c in ws[1]}
    rowof = {}
    for row in ws.iter_rows(min_row=2, max_col=1):
        if row[0].value:
            rowof[s(row[0].value)] = row[0].row
    done, skipped = [], 0
    for cid, new, old in changes:
        rn = rowof.get(cid)
        if not rn:
            skipped += 1; continue
        if any(s(ws.cell(rn, hdr[c]).value) != s(o) for c, o in old.items()):
            skipped += 1; continue                    # the card changed since it was analysed
        for c, v in new.items():
            ws.cell(rn, hdr[c]).value = v if v else None
        done.append({'cid': cid, 'from': old, 'to': new})
    tmp = bank_path + '.classify-tmp.xlsx'
    wb.save(tmp)
    os.replace(tmp, bank_path)
    save_json(os.path.join(OUT, 'applied-%s.json' % stamp), {'at': stamp, 'backup': backup, 'changes': done})
    hist = load_json(os.path.join(OUT, 'changed-by-classifier.json'), {})
    for d in done:
        for c in d['to']:
            hist.setdefault(d['cid'], {})[c] = {'from': d['from'][c], 'to': d['to'][c], 'at': stamp}
    save_json(os.path.join(OUT, 'changed-by-classifier.json'), hist)
    return len(done), skipped, backup


def undo(bank_path):
    files = sorted(f for f in os.listdir(OUT) if f.startswith('applied-') and f.endswith('.json'))
    if not files:
        log('Nothing to put back: no applied run is on record.'); return 0
    rec = load_json(os.path.join(OUT, files[-1]), {})
    ch = [(d['cid'], d['from'], d['to']) for d in rec.get('changes', [])]
    n, sk, bk = apply_changes(ch, bank_path)
    os.replace(os.path.join(OUT, files[-1]), os.path.join(OUT, 'undone-' + files[-1]))
    newest = sorted(f for f in os.listdir(OUT) if f.startswith('applied-') and f.endswith('.json'))
    if newest:
        os.replace(os.path.join(OUT, newest[-1]), os.path.join(OUT, 'undo-record-' + newest[-1]))
    log('Put back %d cards to what they were before the run of %s. %d were left alone because they changed since.'
        % (n, rec.get('at'), sk))
    return 0


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--bank', default=os.path.join(QBANK, MASTER))
    ap.add_argument('--apply', action='store_true')
    ap.add_argument('--undo', action='store_true')
    ap.add_argument('--ask', action='store_true', help='started by hand: ask before writing')
    ap.add_argument('--type-only', action='store_true', help='check the card type only (seconds, not minutes)')
    ap.add_argument('--out', default='')
    a = ap.parse_args()
    global OUT
    if a.out:
        OUT = a.out
    os.makedirs(OUT, exist_ok=True)
    if not os.path.exists(a.bank):
        log('Cannot find the workbook: ' + a.bank); return 1
    if not need_libs():
        return 1
    if a.ask:
        log('Press Enter to check the cards.')
        log('Or type U and press Enter to put back what the last run changed.')
        try:
            if input('> ').strip().upper().startswith('U'):
                a.undo = True
        except EOFError:
            pass
    if a.undo:
        try:
            return undo(a.bank)
        except PermissionError:
            log('The workbook is open in Excel. Close it and run this again. Nothing was changed.')
            return 1
    sugg = os.path.join(OUT, 'SUGGESTIONS.xlsx')
    marks = read_marks(sugg)
    keep = load_json(os.path.join(OUT, 'keep.json'), {})
    if not isinstance(keep, dict):
        keep = {}
    for (cid, what), (m, _, _) in marks.items():
        if m == 'K' and what not in keep.setdefault(cid, []):
            keep[cid].append(what)
    keep = {k: v for k, v in keep.items() if v}
    save_json(os.path.join(OUT, 'keep.json'), keep)
    bar(1, 5, 'Reading the workbook')
    hdr, rows = read_bank(a.bank)
    log('      %d cards.' % len(rows))
    locks = update_locks()
    props = analyse(rows, locks, do_filing=not a.type_only)
    bar(5, 5, 'Writing the results')
    save_json(os.path.join(OUT, 'last-proposals.json'), props)
    cnt = collections.Counter((p['what'], p['tier']) for p in props)
    lines = []
    lines.append('Card type   sure: %5d    for you to decide: %5d' % (cnt[('Card type', 'sure')], cnt[('Card type', 'maybe')]))
    if not a.type_only:
        lines.append('Topic       suggestions for you to decide: %5d' % cnt[('Topic', 'maybe')])
        lines.append('Subtopic    suggestions for you to decide: %5d' % cnt[('Subtopic', 'maybe')])
    written = None
    n_marked = sum(1 for p in props if marks.get((p['cid'], p['what']), ('',))[0] == 'Y' and p['tier'] != 'sure')
    n_sure = sum(1 for p in props if p['tier'] == 'sure' and marks.get((p['cid'], p['what']), ('',))[0] not in ('N', 'K'))
    if a.ask and (n_sure or n_marked):
        log('')
        for ln in lines:
            log('  ' + ln)
        log('')
        log('Write into the workbook: %d sure card types, and %d rows you marked Y in SUGGESTIONS.xlsx?' % (n_sure, n_marked))
        log('A backup is made first, and this can be put back later. Type Y and press Enter to write, anything else to leave the workbook alone.')
        try:
            a.apply = input('> ').strip().upper().startswith('Y')
        except EOFError:
            a.apply = False
    if a.apply:
        def fm(d):
            return json.dumps(d, sort_keys=True, ensure_ascii=False)
        ch = []
        for p in props:
            m = marks.get((p['cid'], p['what']), ('', '', ''))[0]
            if m in ('N', 'K'):
                continue
            if p['tier'] == 'sure' or m == 'Y':
                ch.append((p['cid'], p['to'], p['now']))
        try:
            # nothing to write: leave the workbook alone and make no backup (the sync runs this often)
            written = apply_changes(ch, a.bank) if ch else None
        except PermissionError:
            log('The workbook is open in Excel. Close it and run this again. Nothing was changed.')
            return 1
        hdr, rows = read_bank(a.bank)
        applied = {c[0] for c in ch}
        props = [p for p in props if not (p['cid'] in applied and (p['tier'] == 'sure' or marks.get((p['cid'], p['what']), ('',))[0] == 'Y'))]
    try:
        if a.type_only:
            sugg = os.path.join(OUT, 'SUGGESTIONS (card type only).xlsx')
        write_suggestions(props, rows, sugg, marks)
    except PermissionError:
        log('SUGGESTIONS.xlsx is open in Excel, so it was not refreshed. Close it and run again.')
    with open(os.path.join(OUT, 'STATUS.md'), 'w', encoding='utf-8') as f:
        f.write('# Card classifier - last run %s\n\n' % datetime.datetime.now().strftime('%Y-%m-%d %H:%M'))
        f.write('%d cards read. %d are locked because their filing or type was set by hand.\n\n```\n%s\n```\n\n' % (len(rows), len(locks), '\n'.join(lines)))
        if written:
            f.write('Applied: %d cards changed, %d left alone because they had changed. Backup: %s\n' % written)
        else:
            f.write('Nothing was changed in the workbook (analysis only).\n')
    log('')
    if not a.ask or not (n_sure or n_marked):
        for ln in lines:
            log('  ' + ln)
        log('')
    if written:
        log('Changed %d cards in the workbook (%d left alone). Backup: %s' % written)
        log('To put them back: run CLASSIFY-CARDS.bat again and type U at the first question.')
        log('The phone gets the change with the next sync (within 30 minutes, or run SYNC.bat).')
    else:
        log('Nothing was changed in the workbook.')
    log('The list is in: ' + sugg)
    log('Took %d s.' % (time.time() - T0))
    return 0


if __name__ == '__main__':
    sys.exit(main())
