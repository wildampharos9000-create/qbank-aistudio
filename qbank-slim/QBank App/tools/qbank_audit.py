#!/usr/bin/env python3
"""
QBank deterministic audit engine  (v2, 2026-07-31 - Status/Basis model)

Scans `MASTER Question Bank.xlsx` and reports every mechanically-detectable
data-quality defect. It makes NO factual judgements and consumes NO model time.
The verification and topic-tagging skills run this FIRST so that a model only has
to adjudicate the residue.

WHAT CHANGED FROM v1 (and why)
------------------------------
v1 judged trust by substring-matching English prose in the `Flag` column. That is
the exact defect the 2026-07-28 reset removed: trust now lives in the `Status`
column (CONFIRMED / UNCHECKED / UNKNOWN) with a one-line `Basis`. v1's
EMPTY_STAMP / NO_FLAG codes are therefore gone; STATUS_* / BASIS_* replace them.
`Flag` is still read, but only as history - never as evidence.

v1 also read the three per-group workbooks, which have been frozen backups since
the Phase-2 merge. Auditing a frozen file is a gate that guards nothing, so v2
requires MASTER and fails loudly when it is missing.

New detectors, each one added because a July sweep found the defect BY HAND:
    KEY_TEXT_MISMATCH   Answer letter and Answer text disagree (card 2322)
    OPTIONS_IN_ANSWER   whole option list sitting in the answer cell (1113/1178/...)
    STEM_TAIL_IN_ANSWER stem cut, its tail stored as the answer (1128/1238/1283)
    DUP_OPTIONS         two options identical - usually a lost sign/subscript
    SOURCE_MISSING      no traceability back to a document

Usage:
    python3 qbank_audit.py "<folder holding MASTER Question Bank.xlsx>" [--out <dir>]

Outputs (in --out, default ./audit):
    audit-findings.json   per-row findings, keyed on CardID
    audit-report.md       human-readable summary + examples

KEY EVERYTHING ON CardID. `No.` and `Orig Q#` are offset from each other (row
No.573 carries Orig Q# 588), and keying verdicts on the wrong one has already
written one card's reasoning into another card's Basis.
"""
import sys, os, re, json, argparse, difflib
from collections import defaultdict, Counter

import openpyxl

MASTER = "MASTER Question Bank.xlsx"

# The 22-column MASTER header, in order. Kept here so a schema drift is obvious.
COLS = ["CardID", "No.", "Question", "A", "B", "C", "D", "Answer", "Answer text",
        "Type", "Subject Area", "Topic", "Subtopic", "Sub-subtopic", "Group", "Sheet", "Source",
        "Orig Q#", "Flag", "MY NOTES", "Status", "Basis"]

VALID_STATUS = {"CONFIRMED", "UNCHECKED", "UNKNOWN"}
SENTINEL_TOPICS = {"", "unclassified (pending re-tag)", "(untagged)", "unclassified", "none"}

# Findings are graded so the report and the linter agree on severity.
#   HARD - a CONFIRMED row carrying one of these is a broken promise; lint fails.
#   WARN - real debt, tracked, does not block.
#   INFO - counted for orientation only.
HARD_CODES = {"STEM_VALUE_ERR", "STEM_TRUNC_HARD", "MCQ_NO_KEY", "KEY_TEXT_MISMATCH",
              "STATUS_INVALID", "CONFIRMED_NO_BASIS", "CONFIRMED_NO_ANSWER",
              "DUP_CONFLICT"}
# TOPIC_LEAK is deliberately WARN, not HARD. Classification is the topic-tagging
# skill's job, and 289 CONFIRMED rows currently carry a leaked topic - failing the
# answer gate on those would make the gate unpassable and therefore ignored, which
# is how the old "everything is flagged so nothing is" state came about. A leaked
# topic mis-files a card; it does not make its answer wrong.
WARN_CODES = {"STEM_TRUNC_SOFT", "STEM_TAIL_IN_ANSWER", "OPTION_BLEED", "FEW_OPTIONS",
              "OPTIONS_IN_ANSWER", "DUP_OPTIONS", "BASIS_NO_GRADE", "TOPIC_MISSING",
              "TOPIC_PENDING", "TOPIC_LEAK", "SOURCE_MISSING"}
INFO_CODES = {"DUP", "UNKNOWN_WITH_ANSWER", "DUP_OPTIONSET_DIFFERS"}

MEANING = {
    "STEM_VALUE_ERR":      "spreadsheet error inside the stem",
    "STEM_TRUNC_HARD":     "stem almost certainly corrupted (too short)",
    "STEM_TRUNC_SOFT":     "stem starts mid-sentence - opening lost at extraction",
    "STEM_TAIL_IN_ANSWER": "stem cut and its tail stored as the answer",
    "OPTION_BLEED":        "an option cell holds 'Answer:' or the next question",
    "OPTIONS_IN_ANSWER":   "the whole option list is sitting in the answer cell",
    "MCQ_NO_KEY":          "two or more options but no key and no answer text",
    "FEW_OPTIONS":         "looks like an MCQ but has fewer than 4 options",
    "DUP_OPTIONS":         "two options identical - usually a lost sign or subscript",
    "KEY_TEXT_MISMATCH":   "Answer letter and Answer text disagree",
    "STATUS_INVALID":      "Status is not CONFIRMED / UNCHECKED / UNKNOWN",
    "CONFIRMED_NO_BASIS":  "CONFIRMED with nothing written in Basis",
    "CONFIRMED_NO_ANSWER": "CONFIRMED with no answer recorded",
    "BASIS_NO_GRADE":      "CONFIRMED but Basis names no evidence grade",
    "UNKNOWN_WITH_ANSWER": "UNKNOWN yet an answer is recorded - recoverable candidate",
    "SOURCE_MISSING":      "no Source - the row cannot be traced back",
    "TOPIC_MISSING":       "no Topic tag",
    "TOPIC_PENDING":       "Topic is a placeholder awaiting re-tag",
    "TOPIC_LEAK":          "Topic belongs to a different subject",
    "DUP_CONFLICT":        "same stem elsewhere with a genuinely different answer",
    "DUP_OPTIONSET_DIFFERS": "same stem elsewhere but a different option set - not a conflict",
    "DUP":                 "same stem elsewhere, answers agree",
}

REPORT_ORDER = ["STATUS_INVALID", "CONFIRMED_NO_BASIS", "CONFIRMED_NO_ANSWER",
                "STEM_VALUE_ERR", "STEM_TRUNC_HARD", "MCQ_NO_KEY", "KEY_TEXT_MISMATCH",
                "TOPIC_LEAK", "DUP_CONFLICT",
                "STEM_TRUNC_SOFT", "STEM_TAIL_IN_ANSWER", "OPTION_BLEED",
                "OPTIONS_IN_ANSWER", "DUP_OPTIONS", "FEW_OPTIONS", "BASIS_NO_GRADE",
                "SOURCE_MISSING", "TOPIC_MISSING", "TOPIC_PENDING",
                "UNKNOWN_WITH_ANSWER", "DUP_OPTIONSET_DIFFERS", "DUP"]

# ---------------------------------------------------------------- text helpers

# Sources arrive with typographic dashes. Folding them to ASCII BEFORE comparison
# matters: "- 33" and "33" are different options, and a normaliser that drops the
# dash reports dozens of false duplicate-option rows.
DASHES = str.maketrans({"–": "-", "—": "-", "−": "-", "‐": "-"})

def txt(s):
    """Fold a cell for comparison. Keeps digits, letters (including Greek), the
    decimal point and the sign - all three carry meaning here.

    Do NOT strip the decimal point. Doing so turns 980.66 and 9.8066 into the same
    string, and 0.88 into '0 88'. That bug has produced both false duplicates and
    hidden real disagreements in this bank before."""
    s = ("" if s is None else str(s)).translate(DASHES).lower()
    s = "".join(ch if (ch.isalnum() or ch in ".- ") else " " for ch in s)
    s = re.sub(r"\s*-\s*", "-", s)
    return re.sub(r"\s+", " ", s).strip()

def norm_stem(s):
    s = re.sub(r"\s+", " ", ("" if s is None else str(s)).strip().lower())
    return re.sub(r"[\s:;.,?]+$", "", s)

ERR_RE = re.compile(r"#(VALUE|REF|NAME|DIV/0|N/A|NULL|NUM)\b", re.I)
# A stem ending on one of these words has lost whatever came after it.
DANGLING = re.compile(r"\b(is|are|of|the|a|an|to|by|with|as|for|in|on|that|which|from)\s*$", re.I)
# Two or more option markers inside one cell.
OPTLIST_RE = re.compile(r"\b[a-d][).]\s+\S.*\b[a-d][).]\s+\S", re.I | re.S)
# An evidence grade, per the project standard: "[recomputed]", "[web-cited]", ...
GRADE_RE = re.compile(r"\[[^\]]{3,}\]")
# Bases that predate the bracketed grades but are still real evidence.
LEGACY_BASIS_RE = re.compile(r"CORROBORATED:|SOURCE-CONFIRMED:|RECOMPUTED:|CONFIRMED vs twin", re.I)

def analyse_stem(q):
    """HARD = almost certainly broken. SOFT = starts mid-sentence, a strong signal
    the extractor lost the opening ('sewage is known as:').

    Counts ALPHANUMERICS, not letters: refrigerant and alloy designations are
    digit-heavy, so a complete completion-stem like 'R-22 is' has only 3 letters
    and was being reported as hard truncation. Numeral-led ('10 to the ...') and
    fill-in ('_____ is ...') stems are complete and are not flagged."""
    q = ("" if q is None else str(q)).strip()
    if not q:
        return ["STEM_TRUNC_HARD"], "empty stem"
    if ERR_RE.search(q):
        return ["STEM_VALUE_ERR"], "spreadsheet error in stem"
    alnum = re.sub(r"[^A-Za-z0-9]", "", q)
    if len(q) < 6 or len(alnum) < 4:
        return ["STEM_TRUNC_HARD"], "len %d, %r" % (len(q), q[:14])
    first = q[0]
    if first.isascii() and first.isalpha() and first.islower():
        return ["STEM_TRUNC_SOFT"], "starts %r" % q[:24]
    return [], ""

# ---------------------------------------------------------------- loading


# ---------------------------------------------------------------- taxonomy

def load_taxonomy(folder):
    """Subject Area -> set of its legal Topics, from TOPIC OUTLINE.md.

    This is the authority for what "the right topic" means. Without it the audit can only
    guess from usage, and guessing is what made TOPIC_LEAK unusable: it compared a topic's
    majority SOURCE GROUP against the card's source group, which flags every legitimate
    cross-axis tag - a card sourced from the machine-design reviewer but taxonomically in a
    power-plant subject. That is the design, not a defect.

    Returns {} when no outline is present; the caller then falls back to the old heuristic
    and says so, rather than silently reporting nothing.
    """
    path = os.path.join(folder, "TOPIC OUTLINE.md")
    if not os.path.exists(path):
        return {}
    tax, area = {}, None
    for line in open(path, encoding="utf-8"):
        m = re.match(r"^###\s+(.+?)\s*(?:\(\d+\))?\s*$", line)
        if m:
            area = m.group(1).strip()
            tax.setdefault(area, set())
            continue
        m = re.match(r"^-\s+\*\*(.+?)\*\*", line)
        if m and area:
            tax[area].add(m.group(1).strip())
    return {a: t for a, t in tax.items() if t}


def build_bank(folder):
    """Read MASTER into row dicts. MASTER is the only source of truth; the
    per-group workbooks have been frozen backups since the Phase-2 merge and
    auditing them means auditing nothing."""
    path = os.path.join(folder, MASTER)
    if not os.path.exists(path):
        sys.exit("FAIL: %r not found under %r.\n"
                 "      This audit runs against MASTER only. The per-group MATH/MD/PIPE\n"
                 "      workbooks are frozen backups - scanning them guards nothing."
                 % (MASTER, folder))
    rows = []
    wb = openpyxl.load_workbook(path, read_only=True, data_only=True)
    for ws in wb.worksheets:
        # A sheet whose name starts with '_' is workbook-only - the quarantine sheet holds
        # cards that were deliberately taken out of the deck, so auditing them would report
        # defects that have already been accepted and recorded.
        if ws.title.startswith('_'):
            continue
        it = ws.iter_rows(values_only=True)
        try:
            header = next(it)
        except StopIteration:
            continue
        idx = {str(h).strip().lower(): i for i, h in enumerate(header) if h is not None}
        missing = [c for c in COLS if c.lower() not in idx]
        if missing:
            print("WARN sheet %r is missing columns: %s" % (ws.title, ", ".join(missing)),
                  file=sys.stderr)
        for rownum, r in enumerate(it, start=2):
            def cell(name):
                i = idx.get(name.lower())
                return "" if (i is None or i >= len(r) or r[i] is None) else str(r[i]).strip()
            q = cell("Question")
            if not q:
                continue
            rows.append({
                "cardid": cell("CardID") or "%s|%s|%s" % (cell("Group"), cell("Sheet"), cell("No.")),
                "group": cell("Group") or "?", "sheet": cell("Sheet") or ws.title,
                "row": rownum, "no": cell("No."), "q": q,
                "opts": {L: cell(L) for L in ["A", "B", "C", "D"]},
                "answer": re.sub(r"[^A-Da-d]", "", cell("Answer"))[:1].upper(),
                "answer_text": cell("Answer text"),
                "type": cell("Type"), "subject": cell("Subject Area"),
                "topic": cell("Topic"), "subtopic": cell("Subtopic"),
                "subsubtopic": cell("Sub-subtopic"),
                "source": cell("Source"), "orig": cell("Orig Q#"),
                "flag": cell("Flag"), "notes": cell("MY NOTES"),
                "status": cell("Status").upper(), "basis": cell("Basis"),
            })
    wb.close()
    return rows

# ---------------------------------------------------------------- duplicates

def _ans_text(x):
    """The answer as text. Compare TEXT, not letters: the same item appears in
    several sources with the options in a different order, so twins routinely key
    different letters while agreeing perfectly on the answer."""
    t = x["answer_text"]
    if not t and x["answer"] in ("A", "B", "C", "D"):
        t = x["opts"].get(x["answer"], "")
    return txt(t).replace("%", " percent ")

# Factors that make two answer texts the SAME answer rather than a disagreement.
# The first group is representation (percent vs decimal, a stray factor of ten).
# The rest are unit conversions this bank actually repeats - the same problem is
# printed in SI in one source and English in another.
_CONV = (0.7457, 1.05506, 1.41485, 60.0, 3.517, 4.71, 3.412, 1.8, 0.4536, 1.6093, 25.4, 6.8948)
_REPR = [1, 100, 0.01, 10, 0.1]
_FACTORS = list(_REPR)
for _c in _CONV:
    _FACTORS += [_c, 1.0 / _c]

# A conversion factor is only meaningful between answers that carry units. Applied
# to bare numbers it invents equivalences: Carnot efficiencies of 40.57% and 54.23%
# differ by 1.34, the kW-to-hp ratio, and would stop counting as a disagreement.
_NOTUNIT = {"percent", "and", "or", "the", "of", "to", "at", "a", "is", "no",
            "yes", "none", "all", "both", "x", "e", "deg"}

def _unitful(t):
    if "percent" in t:
        return False
    return any(w and w not in _NOTUNIT and not w[0].isdigit() for w in re.findall(r"[a-z]+", t))

def _same(a, b):
    if not a or not b:
        return True
    if a == b or a in b or b in a:
        return True
    if difflib.SequenceMatcher(None, a, b).ratio() >= 0.80:
        return True
    na = [float(x) for x in re.findall(r"\d+(?:\.\d+)?", a)]
    nb = [float(x) for x in re.findall(r"\d+(?:\.\d+)?", b)]
    factors = _FACTORS if (_unitful(a) and _unitful(b)) else _REPR
    for x in na:
        for y in nb:
            if not y:
                continue
            for f in factors:
                if abs(x * f - y) / max(abs(y), 1e-9) < 0.02:
                    return True
    return False

def _sets_comparable(live):
    """True when every copy could have given every other copy's answer.

    Two cards sharing a stem but printing different choices are not in conflict - a card
    cannot key an option it does not carry. Only when each copy's option set contains the
    others' answer text is a difference in key a real disagreement.
    """
    if len(live) < 2:
        return False
    for text, row in live:
        opts = [txt(v) for v in row["opts"].values() if v]
        for other_text, other in live:
            if other is row or not other_text:
                continue
            # Membership must be LITERAL. `_same` is deliberately tolerant of units and
            # scale so it can see through kW-against-hp, and that tolerance makes it say
            # a set of kilowatt options "carries" an answer in millimetres. The question
            # here is narrower and blunter: does this card actually print that option?
            if not any(txt(other_text) == o for o in opts):
                return False
    return True


# ---------------------------------------------------------------- the audit

def audit(rows, taxonomy=None):
    taxonomy = taxonomy or {}
    topic_group = defaultdict(Counter)
    for r in rows:
        t = r["topic"].lower()
        if t and t not in SENTINEL_TOPICS:
            topic_group[t][r["group"]] += 1
    topic_major = {t: c.most_common(1)[0][0] for t, c in topic_group.items()}

    findings, counts = {}, Counter()

    def add(r, code, detail=""):
        f = findings.setdefault(r["cardid"], {
            "cardid": r["cardid"], "group": r["group"], "sheet": r["sheet"],
            "no": r["no"], "row": r["row"], "status": r["status"],
            "q": r["q"][:120], "codes": [], "detail": {}})
        if code not in f["codes"]:
            f["codes"].append(code)
            counts[code] += 1
        if detail:
            f["detail"][code] = detail

    for r in rows:
        st, basis = r["status"], r["basis"]
        has_answer = bool(r["answer"] or r["answer_text"])

        # 1. trust state (replaces v1's Flag-prose checks entirely)
        if st not in VALID_STATUS:
            add(r, "STATUS_INVALID", "Status = %r" % st)
        elif st == "CONFIRMED":
            if not basis:
                add(r, "CONFIRMED_NO_BASIS")
            elif not (GRADE_RE.search(basis) or LEGACY_BASIS_RE.search(basis)):
                add(r, "BASIS_NO_GRADE", basis[:60])
            if not has_answer:
                add(r, "CONFIRMED_NO_ANSWER")
        elif st == "UNKNOWN" and has_answer:
            add(r, "UNKNOWN_WITH_ANSWER",
                "answer on file: %s" % (r["answer_text"] or r["answer"])[:40])

        # 2. stem integrity - always precedes the answer
        codes, detail = analyse_stem(r["q"])
        for c in codes:
            add(r, c, detail)
        # stem cut with its tail parked in the answer cell: no options, stem ends on
        # a dangling word, answer continues the sentence in lower case
        if (not r["opts"]["A"] and r["answer_text"] and r["answer_text"][:1].islower()
                and DANGLING.search(r["q"])):
            add(r, "STEM_TAIL_IN_ANSWER",
                "...%s | %s" % (r["q"][-28:], r["answer_text"][:28]))

        # 3. options and key
        present = [L for L in "ABCD" if r["opts"][L]]
        if len(present) >= 2 and not has_answer:
            add(r, "MCQ_NO_KEY")
        if r["opts"]["A"] and r["opts"]["B"] and len(present) < 4:
            add(r, "FEW_OPTIONS", "%d options" % len(present))
        for L in "ABCD":
            v = r["opts"][L]
            if v and (re.search(r"\banswer\s*:", v, re.I) or re.search(r"^\s*\d+[).]\s+\w", v)):
                add(r, "OPTION_BLEED", "opt %s: %s" % (L, v[:40]))
                break
        if OPTLIST_RE.search(r["answer_text"]):
            add(r, "OPTIONS_IN_ANSWER", r["answer_text"][:50])
        folded = [txt(r["opts"][L]) for L in present]
        if len(folded) >= 3 and len(set(folded)) < len(folded):
            dupes = [v for v, n in Counter(folded).items() if n > 1]
            add(r, "DUP_OPTIONS", "repeated: %s" % " | ".join(d[:24] for d in dupes))
        # the key letter and the answer text must point at the same option
        if r["answer"] in ("A", "B", "C", "D") and r["answer_text"] and r["opts"][r["answer"]]:
            a, b = txt(r["opts"][r["answer"]]), txt(r["answer_text"])
            if a and b and a != b and a not in b and b not in a:
                add(r, "KEY_TEXT_MISMATCH", "%s = %r but text = %r" % (r["answer"], a[:30], b[:30]))

        # 4. traceability and classification
        if not r["source"]:
            add(r, "SOURCE_MISSING")
        t = r["topic"].lower()
        if not r["topic"]:
            add(r, "TOPIC_MISSING")
        elif t in SENTINEL_TOPICS:
            add(r, "TOPIC_PENDING")
        elif taxonomy:
            # The real question is whether the Topic belongs to this card's SUBJECT AREA.
            # The card's source group is irrelevant: the bank is deliberately dual-axis, so a
            # card sourced from one reviewer can be taxonomically filed under another
            # discipline, and flagging that is flagging the design.
            legal = taxonomy.get(r["subject"])
            if r["subject"] and legal and r["topic"] not in legal:
                add(r, "TOPIC_LEAK",
                    "topic %r does not belong to subject area %r" % (r["topic"], r["subject"]))
            elif r["subject"] and not legal:
                add(r, "TOPIC_PENDING", "subject area %r is not in the outline" % r["subject"])
        else:
            maj = topic_major.get(t)
            if maj and maj != r["group"]:
                add(r, "TOPIC_LEAK", "tagged %r (usually %s) - no outline to check against"
                    % (r["topic"], maj))

    # 5. duplicate stems
    by_stem = defaultdict(list)
    for r in rows:
        by_stem[norm_stem(r["q"])].append(r)

    for stem, grp in by_stem.items():
        if len(grp) < 2:
            continue
        texts = [_ans_text(x) for x in grp]
        letters = {x["answer"] for x in grp if x["answer"]}
        if len(letters) == 1:
            # every copy points at the same option letter; a difference in stored
            # answer TEXT is a representation problem (Excel turning "50%" into 0.5,
            # "3:2" into 03:02:00), not a disagreement about which option is right
            conflict = False
        else:
            # a copy the bank already admits is untrustworthy cannot outvote a good
            # one - otherwise settling an item by marking the bad copy UNKNOWN would
            # leave the good copy failing the gate for ever
            # A copy the bank has already judged wrong cannot create a conflict. Two
            # markers say so: UNKNOWN status, and - since 2026-08-09 - an explicit
            # "<WARNING> - see MY NOTES" flag, which is how a known-bad card is kept in
            # the deck with its correction attached. Without the second, settling a card
            # that way would leave its correct twin failing the gate for ever.
            live = [(t, x) for t, x in zip(texts, grp)
                    if x["status"] != "UNKNOWN" and "see MY NOTES" not in (x["flag"] or "")]
            conflict = any(not _same(live[i][0], live[j][0])
                           for i in range(len(live)) for j in range(i + 1, len(live)))
            # ...and two copies that do not offer the same choices are not disagreeing
            # about the answer, they are asking from different option sets. Requiring
            # a different LETTER was reporting 25 cards as contradictions when the
            # texts agreed word for word, or when one copy simply did not print the
            # other's answer at all. A real conflict needs both copies to be ABLE to
            # give the other's answer and to decline to.
            if conflict and not _sets_comparable(live):
                conflict = False
                for r in grp:
                    add(r, "DUP_OPTIONSET_DIFFERS",
                        "same stem, different option sets - each key is judged against its own")
        seen = sorted({t for t in texts if t})
        for r in grp:
            if conflict:
                add(r, "DUP_CONFLICT", "answers seen: %s" % " | ".join(x[:38] for x in seen))
            else:
                add(r, "DUP", "%d copies" % len(grp))

    return findings, counts, topic_major

# ---------------------------------------------------------------- reporting

def write_report(out, rows, findings, counts, topic_major):
    os.makedirs(out, exist_ok=True)
    with open(os.path.join(out, "audit-findings.json"), "w", encoding="utf-8") as f:
        json.dump({"schema": "v2-status", "total_rows": len(rows),
                   "counts": dict(counts), "rows": findings},
                  f, ensure_ascii=False, indent=0)

    status = Counter(r["status"] or "(blank)" for r in rows)
    hard_rows = sum(1 for f in findings.values() if any(c in HARD_CODES for c in f["codes"]))
    # a hard finding on a CONFIRMED row is the one that actually breaks a promise
    broken = sum(1 for f in findings.values()
                 if f["status"] == "CONFIRMED" and any(c in HARD_CODES for c in f["codes"]))

    ex = defaultdict(list)
    for f in findings.values():
        for c in f["codes"]:
            if len(ex[c]) < 6:
                ex[c].append("`%s` %s" % (f["cardid"], f["q"][:66]))

    L = ["# QBank deterministic audit", "",
         "Rows scanned: **%d**" % len(rows),
         "", "| Status | Rows |", "|---|---:|"]
    for s in ["CONFIRMED", "UNCHECKED", "UNKNOWN"]:
        L.append("| %s | %d |" % (s, status.get(s, 0)))
    for s, n in status.items():
        if s not in VALID_STATUS:
            L.append("| %s (INVALID) | %d |" % (s, n))
    L += ["",
          "Rows with at least one finding: **%d**" % len(findings),
          "Rows with a hard finding: **%d**" % hard_rows,
          "CONFIRMED rows carrying a hard finding (these fail the lint): **%d**" % broken,
          ""]
    for tier, codes in (("Hard", HARD_CODES), ("Warn - tracked debt", WARN_CODES),
                        ("Informational", INFO_CODES)):
        listed = [c for c in REPORT_ORDER if c in codes and counts.get(c)]
        if not listed:
            continue
        L += ["## %s" % tier, "", "| Code | Rows | Meaning |", "|---|---:|---|"]
        for c in listed:
            L.append("| %s | %d | %s |" % (c, counts[c], MEANING[c]))
        L.append("")
    L += ["## Examples", ""]
    for c in REPORT_ORDER:
        if c in ex:
            L += ["**%s** - %s" % (c, MEANING[c])] + ["- " + e for e in ex[c]] + [""]
    with open(os.path.join(out, "audit-report.md"), "w", encoding="utf-8") as f:
        f.write("\n".join(L))

def default_folder():
    """Resolve the workbook folder without depending on the caller's cwd. This
    script may live in <repo>/QBank App/tools/ or in a skill's scripts/ folder, so
    walk up looking for MASTER. Defaulting to '.' is how the v1 linter came to scan
    zero rows and print PASS."""
    here = os.path.dirname(os.path.abspath(__file__))
    cands = [os.getcwd()]
    p = here
    for _ in range(5):
        p = os.path.dirname(p)
        cands.append(p)
    for c in cands:
        if os.path.exists(os.path.join(c, MASTER)):
            return c
    return os.getcwd()

def main():
    ap = argparse.ArgumentParser(
        description="Deterministic defect scan of MASTER Question Bank.xlsx")
    ap.add_argument("folder", nargs="?", default=None,
                    help="folder holding MASTER Question Bank.xlsx")
    ap.add_argument("--out", default=None, help="output directory (default ./audit)")
    a = ap.parse_args()
    folder = a.folder or default_folder()
    out = a.out or os.path.join(os.getcwd(), "audit")
    rows = build_bank(folder)
    if not rows:
        sys.exit("FAIL: 0 rows read from %s. An audit that scans nothing is not a pass." % MASTER)
    findings, counts, topic_major = audit(rows, load_taxonomy(folder))
    write_report(out, rows, findings, counts, topic_major)
    print("scanned %d rows; %d flagged; report -> %s" % (len(rows), len(findings), out))
    for c, n in counts.most_common():
        tier = "HARD" if c in HARD_CODES else ("warn" if c in WARN_CODES else "info")
        print("  %-4s %-20s %d" % (tier, c, n))

if __name__ == "__main__":
    main()
