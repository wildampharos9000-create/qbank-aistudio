#!/usr/bin/env python3
"""
QBank honest re-flag applier (deterministic, reversible).
Reads audit-findings.json and rewrites ONLY the Flag / Topic / Subtopic columns of
the workbooks so the app's 'verified' badge stops lying. Consumes no model time.

  - EMPTY_STAMP / NO_FLAG        -> Flag prefixed 'NEEDS REVIEW' (badge was undocumented)
  - STEM_VALUE_ERR/STEM_TRUNC_HARD-> Flag prefixed 'CORRUPTED'
  - STEM_TRUNC_SOFT              -> note 'stem may be truncated'
  - MCQ_NO_KEY                   -> note 'no answer key'
  - DUP_CONFLICT                 -> note 'duplicate w/ conflicting key'
  - TOPIC_LEAK                   -> Topic/Subtopic moved to 'Unclassified (pending re-tag)',
                                    original preserved in the Flag note
Rows whose Flag already carries a REAL documented reason (key change, worked solution,
'uncertain: <why>', source-audit, etc.) are NOT downgraded -- only annotated.

Usage: python3 qbank_reflag.py "<workbook folder>" --findings audit/audit-findings.json [--dry-run]
Always back up the workbooks first.
"""
import sys, os, re, json, argparse
import openpyxl

GROUP_FILES = {"MATH":"MATH Question Bank.xlsx","MD":"MD Question Bank.xlsx","PIPE":"PIPE Question Bank.xlsx"}
UNCLASS = "Unclassified (pending re-tag)"

# A flag counts as 'documented' (has real evidence) if it contains any of these.
DOCUMENTED = re.compile(r"(->|→|key changed|corrected|solved|worked|uncertain:|"
                        r"resolved|source-audit|source audit|audited|dupe of|computed|"
                        r"recomputed|back-solv|printed solution|per source|changed [A-D] to)", re.I)

def is_documented(flag):
    if not flag: return False
    if re.match(r"^fact-?checked:?\s*$", flag, re.I): return False   # bare stamp
    return bool(DOCUMENTED.search(flag)) or len(flag) > 24  # long note = has content

def build_new_flag(old, codes, detail):
    notes = []
    prefix = None
    if "STEM_VALUE_ERR" in codes or "STEM_TRUNC_HARD" in codes:
        prefix = "CORRUPTED"
        notes.append("stem broken")
    elif "EMPTY_STAMP" in codes or "NO_FLAG" in codes:
        if not is_documented(old):
            prefix = "NEEDS REVIEW"
            notes.append("prior verification undocumented")
    if "STEM_TRUNC_SOFT" in codes:
        notes.append("stem may be truncated (starts mid-sentence) - confirm vs source")
    if "MCQ_NO_KEY" in codes:
        notes.append("no answer key recorded")
    if "DUP_CONFLICT" in codes:
        notes.append("duplicate with conflicting key (%s)" % detail.get("DUP_CONFLICT",""))
    if "OPTION_BLEED" in codes:
        notes.append("options may be mis-extracted")
    if "TOPIC_LEAK" in codes:
        notes.append(detail.get("TOPIC_LEAK","topic mismatch"))

    body = "; ".join(notes) if notes else ""
    if prefix:
        tail = (" [prev flag: %s]" % old) if (old and not re.match(r"^fact-?checked:?\s*$", old, re.I)) else ""
        return "%s (2026-07-17 audit): %s%s" % (prefix, body, tail)
    if is_documented(old):
        # keep the real evidence, just annotate
        return old + (" || AUDIT 2026-07-17: %s" % body if body else "")
    return "AUDIT 2026-07-17: %s" % (body or "flagged")

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("folder")
    ap.add_argument("--findings", default="audit/audit-findings.json")
    ap.add_argument("--dry-run", action="store_true")
    a = ap.parse_args()

    data = json.load(open(a.findings, encoding="utf-8"))["rows"]
    # index findings by (group, sheet, no)
    idx = {}
    for key, f in data.items():
        idx[(f["group"], f["sheet"], str(f["no"]))] = f

    stats = {"flag_changed":0,"topic_moved":0,"corrupted":0,"needs_review":0,"kept_documented":0}
    changelog = []

    for group, fname in GROUP_FILES.items():
        path = os.path.join(a.folder, fname)
        if not os.path.exists(path): continue
        wb = openpyxl.load_workbook(path)
        for ws in wb.worksheets:
            header = [str(c.value).strip().lower() if c.value is not None else "" for c in ws[1]]
            def ci(name):
                try: return header.index(name.lower())+1
                except ValueError: return None
            c_no, c_flag = ci("no."), ci("flag")
            c_topic, c_sub = ci("topic"), ci("subtopic")
            c_q = ci("question")
            if not c_flag or not c_q: continue
            for row in range(2, ws.max_row+1):
                q = ws.cell(row, c_q).value
                if not q or not str(q).strip(): continue
                no = ws.cell(row, c_no).value if c_no else None
                no = str(no).strip() if no is not None else ""
                f = idx.get((group, ws.title, no))
                if not f: continue
                codes = f["codes"]; detail = f.get("detail", {})
                old = str(ws.cell(row, c_flag).value or "").strip()
                new = build_new_flag(old, codes, detail)
                if new != old:
                    if not a.dry_run: ws.cell(row, c_flag).value = new
                    stats["flag_changed"] += 1
                    if new.startswith("CORRUPTED"): stats["corrupted"] += 1
                    elif new.startswith("NEEDS REVIEW"): stats["needs_review"] += 1
                    elif is_documented(old): stats["kept_documented"] += 1
                if "TOPIC_LEAK" in codes and c_topic:
                    if not a.dry_run:
                        ws.cell(row, c_topic).value = UNCLASS
                        if c_sub: ws.cell(row, c_sub).value = ""
                    stats["topic_moved"] += 1
                if len(changelog) < 15:
                    changelog.append("%s #%s: %s" % (group, no, new[:80]))
        if not a.dry_run:
            wb.save(path)
        wb.close()

    print(("DRY-RUN " if a.dry_run else "APPLIED ") + json.dumps(stats))
    print("sample:")
    for c in changelog[:12]: print("  ", c)

if __name__ == "__main__":
    main()
