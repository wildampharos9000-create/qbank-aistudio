#!/usr/bin/env python3
"""
QBank verification LINTER  (v2, 2026-07-31 - Status/Basis model)

The closing gate. It re-runs the deterministic audit and asserts one invariant:

    NO ROW MAY SAY 'CONFIRMED' WHILE THE AUDIT STILL FLAGS SOMETHING HARD ABOUT IT.

CONFIRMED is the only status that makes a promise, so it is the only status that
can break one. UNCHECKED and UNKNOWN are honest admissions and are never failed -
their defects are reported as debt.

v1 read the `Flag` column and mirrored the app's old `statusFromFlag` keyword
search. Both are gone. Trust is a field now, not a sentence.

A row FAILS (exit 1) when Status is CONFIRMED and it is also:
    CONFIRMED_NO_BASIS   nothing written behind the claim
    CONFIRMED_NO_ANSWER  confirmed, but no answer recorded
    STEM_VALUE_ERR       spreadsheet error in the question
    STEM_TRUNC_HARD      the question is unreadable
    MCQ_NO_KEY           options but no key
    KEY_TEXT_MISMATCH    the letter and the answer text point at different options
    DUP_CONFLICT         a twin genuinely disagrees AND Basis names no evidence
Plus, at any status:
    STATUS_INVALID       Status is not one of the three words
    zero rows scanned    a gate that scans nothing is not a pass

A DUP_CONFLICT on a row whose Basis carries a written evidence grade is demoted to
a warning. The grade IS the written basis the check is asking for, and it usually
explains the disagreement (coarse option sets, an SI copy against an English one).
Failing those would mean an item settled by hand could never clear the gate.

Usage: python3 qbank_lint.py "<folder holding MASTER Question Bank.xlsx>"
Requires qbank_audit.py in the same directory.
"""
import sys, os, re, json

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import qbank_audit as A

FAIL_ON_CONFIRMED = [
    ("CONFIRMED_NO_BASIS",  "CONFIRMED_WITH_NO_BASIS"),
    ("CONFIRMED_NO_ANSWER", "CONFIRMED_WITH_NO_ANSWER"),
    ("STEM_VALUE_ERR",      "CONFIRMED_OVER_BROKEN_STEM"),
    ("STEM_TRUNC_HARD",     "CONFIRMED_OVER_BROKEN_STEM"),
    ("MCQ_NO_KEY",          "CONFIRMED_WITH_NO_KEY"),
    ("KEY_TEXT_MISMATCH",   "CONFIRMED_LETTER_VS_TEXT"),
]

def main():
    folder = sys.argv[1] if len(sys.argv) > 1 else A.default_folder()
    rows = A.build_bank(folder)
    if not rows:
        print("FAIL: no rows scanned under %r." % folder)
        print("      A lint run that scans nothing is not a pass.")
        sys.exit(1)

    # The taxonomy has to be passed through, or the audit falls back to guessing a topic's
    # home from usage and reports every legitimate cross-axis tag as a leak.
    findings, counts, _ = A.audit(rows, A.load_taxonomy(folder))
    by_id = {r["cardid"]: r for r in rows}

    hard, warn = [], []
    for cid, f in findings.items():
        codes = set(f["codes"])
        row = by_id.get(cid, {})
        status = f["status"]
        basis = row.get("basis", "")

        if "STATUS_INVALID" in codes:
            hard.append((cid, "STATUS_INVALID", f["detail"].get("STATUS_INVALID", "")))

        if status != "CONFIRMED":
            continue

        for code, label in FAIL_ON_CONFIRMED:
            if code in codes:
                hard.append((cid, label, f["detail"].get(code, "")))

        if "DUP_CONFLICT" in codes:
            graded = A.GRADE_RE.search(basis) or A.LEGACY_BASIS_RE.search(basis)
            entry = (cid, "CONFIRMED_BUT_TWIN_DISAGREES", f["detail"].get("DUP_CONFLICT", ""))
            (warn if graded else hard).append(entry)

        for code in ("STEM_TRUNC_SOFT", "TOPIC_LEAK", "DUP_OPTIONS", "OPTIONS_IN_ANSWER",
                     "STEM_TAIL_IN_ANSWER", "BASIS_NO_GRADE", "OPTION_BLEED", "FEW_OPTIONS"):
            if code in codes:
                warn.append((cid, code, f["detail"].get(code, "")))

    status_counts = {}
    for r in rows:
        status_counts[r["status"] or "(blank)"] = status_counts.get(r["status"] or "(blank)", 0) + 1

    print("%d rows scanned  (%s)" % (
        len(rows), ", ".join("%s %d" % (k, v) for k, v in sorted(status_counts.items()))))
    print("HARD violations: %d" % len(hard))
    print("Warnings (tracked debt): %d" % len(warn))

    if hard:
        print("\n--- HARD (fix these; the pass is not finished) ---")
        for cid, label, detail in sorted(hard):
            print("  %-46s %-30s %s" % (cid, label, detail[:70]))
    if warn:
        agg = {}
        for _, label, _ in warn:
            agg[label] = agg.get(label, 0) + 1
        print("\n--- warnings by class ---")
        for label, n in sorted(agg.items(), key=lambda kv: -kv[1]):
            print("  %-32s %d" % (label, n))

    out = os.path.join(os.getcwd(), "audit")
    os.makedirs(out, exist_ok=True)
    with open(os.path.join(out, "lint-result.json"), "w", encoding="utf-8") as fh:
        json.dump({"rows": len(rows), "status": status_counts,
                   "hard": hard, "warn": warn}, fh, ensure_ascii=False, indent=0)

    if hard:
        print("\nFAIL - %d hard violations. Fix them and run again." % len(hard))
        sys.exit(1)
    print("\nPASS - no CONFIRMED row contradicts the audit.")
    sys.exit(0)

if __name__ == "__main__":
    main()
