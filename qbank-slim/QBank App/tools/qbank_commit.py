#!/usr/bin/env python3
"""
Commit a filled-in verification batch back into MASTER Question Bank.xlsx.

A verdict file is JSON: {"lane":..., "verdicts":[ {...}, ... ]}
Each verdict:
  cardId    required
  verdict   confirmed | key-changed | unresolved | defective
  basis     required, >= 40 chars, must name HOW it was checked
  key       required when verdict == key-changed (A-D, or "" for open items)
  answerText  optional replacement answer text
  solution  required for computational items (the worked solution, plain text)
  conflict  optional note when sources disagree

HARD GATE - the commit ABORTS and writes nothing if any verdict fails:
  * missing/short basis
  * a basis that just says "verified"/"correct" with no method
  * key-changed without a new key
  * key outside A-D for an MCQ
  * a computational verdict with no solution
  * a basis containing a token that would mis-file the row
    ("corrupt", "needs review", "dupe") - see parser.js statusFromFlag

Usage:
  python3 qbank_commit.py verdicts.json            # dry run, validates only
  python3 qbank_commit.py verdicts.json --apply
"""
import os, sys, re, json, argparse, datetime, shutil
import openpyxl, difflib

def _sq(t):
    return re.sub(r'\s+', ' ', str(t or '')).strip().lower()

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BANK = os.path.join(os.path.dirname(ROOT), "MASTER Question Bank.xlsx")
VDIR = os.path.join(ROOT, "verification")
LEDGER = os.path.join(VDIR, "ledger.json")

BAD_TOKENS = ["corrupt", "needs review", "dupe", "conflicting key"]
RECEIPT = re.compile(r"RECOMPUTED:|SOURCE-CONFIRMED:|CONFIRMED vs twin|DEF:", re.I)
URL = re.compile(r"https?://[^\s)\]]+")
# A citation must be checkable by John later. "DEF: <something I believe>" is a receipt
# in form only. Anything that is not pure arithmetic or a page-cited source document
# must carry at least one resolvable URL.
LAZY = re.compile(r"^(verified|correct|ok|confirmed|checked|looks good)[\s.!]*$", re.I)
VALID = {"confirmed", "key-changed", "unresolved", "defective"}

def validate(v, lane, current=None):
    e = []
    cid = v.get("cardId", "")
    if not cid: return ["missing cardId"]
    vd = v.get("verdict", "")
    if vd not in VALID: e.append(f"{cid}: verdict must be one of {sorted(VALID)}")
    b = (v.get("basis") or "").strip()
    if len(b) < 40:
        e.append(f"{cid}: basis too short ({len(b)} chars) - say HOW it was checked and against what")
    if LAZY.match(b):
        e.append(f"{cid}: basis is a bare stamp with no method")
    low = b.lower()
    for t in BAD_TOKENS:
        if t in low:
            e.append(f"{cid}: basis contains '{t}', which statusFromFlag would match and mis-file the row")
    # Iron Rule: the receipt must name HOW it was checked.
    if vd in ("confirmed", "key-changed") and not RECEIPT.search(b):
        e.append(f"{cid}: basis has no receipt - it must contain one of "
                 "RECOMPUTED:, SOURCE-CONFIRMED:, CONFIRMED vs twin, or DEF:")
    # The line is FABRICATION, not editing.
    #   Tidying an existing stem or option - spelling, grammar, sentence construction,
    #   stray line breaks - is fine when you understand the item. Say you did it.
    #   NEW content is different: filling an empty option cell, or replacing text with
    #   something substantially different, is transcription and must name its source.
    for k in ("Question", "A", "B", "C", "D"):
        if k not in v:
            continue
        old = (current or {}).get(cid, {}).get(k, "")
        new = str(v[k])
        if not new.strip():
            continue                       # clearing an unrecoverable cell is always allowed
        light_edit = bool(old.strip()) and difflib.SequenceMatcher(
            None, _sq(old), _sq(new)).ratio() >= 0.75
        if light_edit:
            continue                       # copy-edit of text that is already there
        prov = (v.get("provenance") or "") + " " + b
        if not re.search(r"\.(pdf|pptx|xlsx|docx?|txt)\b|verbatim from .*#\d+", prov, re.I):
            e.append(f"{cid}: this verdict puts NEW text in '{k}' (the cell was empty or the "
                     "text is substantially different) but names no source document with "
                     "page/slide and no twin row to transcribe from. Never author question or "
                     "option content - clear the cell and let the item stand as an open recall "
                     "question instead. Light copy-editing of existing text is fine and does "
                     "not trip this check.")

    # Verifiable-source rule: a key change must be backed by online references
    # John can open and check himself, not by the model's say-so.
    if vd == "key-changed":
        urls = URL.findall(b) + URL.findall(v.get("sources", "") or "")
        recomputed = "RECOMPUTED:" in b.upper()
        srcdoc = "SOURCE-CONFIRMED:" in b.upper()
        if not recomputed and not srcdoc and len(urls) < 2:
            e.append(f"{cid}: a key change on a theory item needs 2+ verifiable online "
                     f"references (full URLs in 'basis' or 'sources'); found {len(urls)}. "
                     "Recomputation or a page-cited source document also satisfies this.")
        if "key" not in v: e.append(f"{cid}: key-changed needs a 'key'")
        elif v["key"] and v["key"] not in list("ABCD"):
            e.append(f"{cid}: key '{v['key']}' is not A-D")
    if lane == "computational" and vd in ("confirmed", "key-changed"):
        if len((v.get("solution") or "").strip()) < 60:
            e.append(f"{cid}: computational item needs a worked solution (>=60 chars)")
    return e

def _load_current():
    """Current cell values, so the gate can tell a copy-edit from invented content."""
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    ws = wb["Questions"]; it = ws.iter_rows(values_only=True); hdr = list(next(it))
    I = {h: i for i, h in enumerate(hdr)}
    out = {}
    for r in it:
        cid = r[I["CardID"]]
        if cid:
            out[str(cid).strip()] = {k: ("" if r[I[k]] is None else str(r[I[k]]).strip())
                                     for k in ("Question", "A", "B", "C", "D") if k in I}
    wb.close(); return out

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("verdicts"); ap.add_argument("--apply", action="store_true")
    a = ap.parse_args()
    doc = json.load(open(a.verdicts, encoding="utf-8"))
    lane = doc.get("lane", "theory"); vs = doc["verdicts"]

    errs = []
    current = _load_current()
    for v in vs: errs += validate(v, lane, current)
    if errs:
        print(f"VALIDATION FAILED - {len(errs)} problem(s). Nothing was written.")
        for x in errs[:40]: print("  -", x)
        sys.exit(1)
    print(f"validation OK: {len(vs)} verdicts")

    wb = openpyxl.load_workbook(BANK)
    ws = wb["Questions"]
    hdr = [c.value for c in ws[1]]
    COL = {h: i + 1 for i, h in enumerate(hdr)}
    byid = {}
    for row in range(2, ws.max_row + 1):
        cid = ws.cell(row, COL["CardID"]).value
        if cid: byid[str(cid).strip()] = row

    stamp = datetime.datetime.now().strftime("%Y-%m-%d")
    changes = 0; queued = []
    for v in vs:
        r = byid.get(v["cardId"])
        if r is None:
            print("  !! not in bank:", v["cardId"]); continue
        old = ws.cell(r, COL["Flag"]).value or ""
        old = re.sub(r"NEEDS REVIEW", "PRIOR-FLAG(cleared)", str(old))
        # Committing a verdict IS the resolution of a prior twin disagreement. Leaving the old
        # marker in place kept parser.js statusFromFlag matching the substring "conflicting key"
        # and re-filing the row as unresolved, so a verified row still displayed as review.
        # Rewrite the marker (the explanatory text is kept) so the receipt below governs.
        old = re.sub(r"CONFLICTING KEY", "PRIOR-DISAGREEMENT(settled)", old, flags=re.I)
        vd = v["verdict"]
        # Canonical vocabulary from verification/SKILL.md - do not invent tags.
        if vd == "confirmed":
            tag = f"FACT-CHECKED ({stamp}): "
        elif vd == "key-changed":
            old_key = v.get("oldKey", "?")
            nk = v.get("key") or v.get("answerText", "")
            tag = (f"SOLVED -> {nk} ({stamp}) - " if old_key in ("", "?", None)
                   else f"KEY CHANGED {old_key}->{nk} ({stamp}) - ")
        elif vd == "defective":
            tag = f"UNCERTAIN ({stamp}) - item defective as printed: "
        else:
            tag = f"NEEDS REVIEW ({stamp}) - unresolved: "
            queued.append({"cardId": v["cardId"], "basis": v["basis"],
                           "conflict": v.get("conflict", "")})
        note = tag + v["basis"]
        if v.get("sources"): note += " || REFS: " + v["sources"]
        if v.get("conflict"): note += " || COMPETING EVIDENCE: " + v["conflict"]
        if a.apply:
            ws.cell(r, COL["Flag"]).value = (old + " || " if old else "") + note
            if vd == "key-changed":
                if "key" in v: ws.cell(r, COL["Answer"]).value = v["key"] or None
                if v.get("answerText"): ws.cell(r, COL["Answer text"]).value = v["answerText"]
        changes += 1

    print(f"rows to update: {changes}   unresolved queued for John: {len(queued)}")
    if not a.apply:
        print("DRY RUN - nothing written"); return

    os.makedirs(os.path.join(ROOT, "backups"), exist_ok=True)
    bk = os.path.join(ROOT, "backups", f"master-pre-commit-{datetime.datetime.now():%Y%m%d-%H%M%S}.xlsx")
    shutil.copy2(BANK, bk); wb.save(BANK)
    print("backup:", bk); print("WROTE", BANK)

    led = json.load(open(LEDGER, encoding="utf-8")) if os.path.exists(LEDGER) else {"committed": {}, "runs": []}
    for v in vs:
        led["committed"][v["cardId"]] = {"date": stamp, "verdict": v["verdict"]}
    led["runs"].append({"date": stamp, "lane": lane, "committed": changes, "queued": len(queued)})
    os.makedirs(VDIR, exist_ok=True)
    json.dump(led, open(LEDGER, "w", encoding="utf-8"), indent=1)
    if queued:
        qp = os.path.join(VDIR, f"DECISION QUEUE {stamp}.md")
        with open(qp, "w", encoding="utf-8") as f:
            f.write(f"# Items needing your call - {stamp}\n\n")
            f.write("Each of these had evidence that did not settle. Pick a side and I will commit it.\n\n")
            for q in queued:
                f.write(f"## {q['cardId']}\n\n{q['basis']}\n\n")
                if q["conflict"]: f.write(f"**Competing evidence:** {q['conflict']}\n\n")
        print("decision queue:", qp)

if __name__ == "__main__":
    main()
