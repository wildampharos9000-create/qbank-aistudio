#!/usr/bin/env python3
"""Write card edits made in the app back into MASTER Question Bank.xlsx.

The app never writes the workbook. It keeps edits as per-card overrides and exports them
as JSON; this reads that file and applies them, which keeps the workbook the one source of
truth and makes every edit reviewable before it lands.

    python3 apply_card_edits.py qbank-card-edits-2026-08-09.json            # dry run
    python3 apply_card_edits.py qbank-card-edits-2026-08-09.json --write    # apply

Refusals - the pass stops rather than writing something the bank cannot hold:
  * a card id that is not in the workbook
  * a field that is not editable
  * a Status that is not CONFIRMED / UNCHECKED / UNKNOWN
  * an Answer letter that is not A-D (blank is allowed: open items carry no letter)
  * an edit whose recorded "was" no longer matches the workbook - the row changed under
    the edit, and applying it blind would silently undo whatever changed it

Warnings - reported, but do not stop the pass:
  * a Topic the outline has not got yet - legitimate, but `outline_sync.py` has to register
    it or the topic check will call it a leak
  * clearing a stem, or clearing every option on a multiple-choice card
"""
import argparse
import json
import os
import re
import shutil
import sys
from datetime import datetime

import openpyxl
from openpyxl.styles import Alignment

MASTER = "MASTER Question Bank.xlsx"
SHEET = "Questions"
WRAP = Alignment(wrap_text=True, vertical="top")

# app field name -> workbook column
FIELD_COL = {
    "q": "Question", "A": "A", "B": "B", "C": "C", "D": "D",
    "answer": "Answer", "answerText": "Answer text", "type": "Type",
    "subjectArea": "Subject Area", "topic": "Topic", "subtopic": "Subtopic",
    "subsubtopic": "Sub-subtopic",
    "source": "Source", "flag": "Flag", "myNotes": "MY NOTES",
    "status": "Status", "basis": "Basis", "correction": "Correction",
}
VALID_STATUS = {"CONFIRMED", "UNCHECKED", "UNKNOWN"}
FILING_COLS = {"Subject Area", "Topic", "Subtopic", "Sub-subtopic", "Type"}


def load_taxonomy(folder):
    """Subject Area -> its legal Topics, from TOPIC OUTLINE.md. {} when absent."""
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


def cell_str(v):
    return "" if v is None else str(v)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("edits", help="the JSON exported from the app")
    ap.add_argument("--folder", default=".", help="folder holding %s" % MASTER)
    ap.add_argument("--write", action="store_true", help="actually write (default is a dry run)")
    ap.add_argument("--force", action="store_true",
                    help="apply even where the workbook no longer matches the recorded 'was'")
    a = ap.parse_args()

    xl = os.path.join(a.folder, MASTER)
    if not os.path.exists(xl):
        sys.exit("FAIL: %r not found." % xl)

    data = json.load(open(a.edits, encoding="utf-8"))
    edits = data.get("edits", data)
    if not edits:
        sys.exit("Nothing to apply: the export holds no edits.")

    tax = load_taxonomy(a.folder)
    wb = openpyxl.load_workbook(xl)
    ws = wb[SHEET]
    idx = {n: k + 1 for k, n in enumerate(c.value for c in ws[1])}
    missing_cols = [c for c in set(FIELD_COL.values()) if c not in idx]
    if missing_cols:
        sys.exit("FAIL: the workbook is missing columns: %s" % ", ".join(sorted(missing_cols)))

    rows = {ws.cell(r, idx["CardID"]).value: r for r in range(2, ws.max_row + 1)}

    # cells that tools/classify.py changed, so an edit made on the phone against the older
    # value is not mistaken for an edit on a row that someone else has since corrected
    try:
        cl_hist = json.load(open(os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),
                                              "classify", "changed-by-classifier.json"), encoding="utf-8"))
    except Exception:
        cl_hist = {}

    def by_classifier(cid, col, was, cur):
        h = (cl_hist.get(cid) or {}).get(col)
        return bool(h) and str(h.get("to") or "").strip() == cur and str(h.get("from") or "").strip() == was

    refusals, warnings, plan = [], [], []
    notes = []
    already = 0
    for cid, rec in edits.items():
        r = rows.get(cid)
        if r is None:
            refusals.append("%s: not in the workbook" % cid)
            continue
        fields = (rec or {}).get("fields") or {}
        original = (rec or {}).get("original") or {}
        for f, new in fields.items():
            col = FIELD_COL.get(f)
            if not col:
                refusals.append("%s: %r is not an editable field" % (cid, f))
                continue
            new = "" if new is None else str(new)
            if f == "status":
                new = new.strip().upper()
                if new not in VALID_STATUS:
                    refusals.append("%s: Status %r is not one of %s"
                                    % (cid, new, "/".join(sorted(VALID_STATUS))))
                    continue
            if f == "answer":
                new = new.strip().upper()
                if new and not re.fullmatch(r"[A-D]", new):
                    refusals.append("%s: Answer %r is not a letter A-D" % (cid, new))
                    continue
            cur = cell_str(ws.cell(r, idx[col]).value).strip()
            was = str(original.get(f, "")).strip()
            if cur == new.strip():
                already += 1          # written on an earlier sync; the phone keeps it until it updates
                continue
            if f in original and cur != was and by_classifier(cid, col, was, cur):
                pass      # tools/classify.py changed this cell after the phone last updated; the hand edit wins
            elif f in original and cur != was and col in FILING_COLS:
                # Where a card is filed, and its type, are set by hand on the phone and by nothing
                # else that matters more. The phone can record an older name as "was" (after a
                # tag was renamed there), and one such cell used to stop every other edit from
                # being written. The hand edit is the latest decision, so it is written.
                notes.append("%s / %s: workbook said %r, the phone expected %r; the phone's %r is written"
                             % (cid, col, cur, was, new))
                plan.append((r, cid, col, cur, new))
                continue
            elif f in original and cur != was and not a.force:
                refusals.append("%s / %s: the workbook has moved on since this edit\n"
                                "      edit was made against : %r\n"
                                "      the workbook now says : %r" % (cid, col, was, cur))
                continue
            if f == "q" and not new.strip():
                warnings.append("%s: the question text would be emptied" % cid)
            plan.append((r, cid, col, cur, new))

    # a multiple-choice card must keep at least one option
    by_card = {}
    for r, cid, col, cur, new in plan:
        by_card.setdefault(cid, {})[col] = new
    for cid, ch in by_card.items():
        if set(ch) & {"A", "B", "C", "D"}:
            r = rows[cid]
            kept = [(ch.get(L, cell_str(ws.cell(r, idx[L]).value))).strip() for L in "ABCD"]
            if not any(kept) and cell_str(ws.cell(r, idx["Answer"]).value).strip():
                warnings.append("%s: every option would be cleared while a key is still recorded" % cid)

    # topic against subject area
    for cid, ch in by_card.items():
        if "Topic" not in ch and "Subject Area" not in ch:
            continue
        r = rows[cid]
        area = ch.get("Subject Area", cell_str(ws.cell(r, idx["Subject Area"]).value)).strip()
        topic = ch.get("Topic", cell_str(ws.cell(r, idx["Topic"]).value)).strip()
        legal = tax.get(area)
        if topic and legal and topic not in legal:
            warnings.append("%s: %r is a NEW topic under %r - run outline_sync.py after "
                            "applying, or the topic check will read it as a leak"
                            % (cid, topic, area))
        if area and not legal:
            warnings.append("%s: subject area %r is not in TOPIC OUTLINE.md - cards filed "
                            "there are invisible to the topic check" % (cid, area))

    print("edits read      : %d cards" % len(edits))
    print("changes planned : %d cells" % len(plan))
    if already:
        print("already applied : %d cells (written by an earlier sync)" % already)
    for line in notes:
        print("  NOTE  " + line)
    for line in warnings:
        print("  WARN  " + line)
    for line in refusals:
        print("  REFUSE " + line)
    if refusals:
        print("\nNothing was written. Fix the refusals above, or re-export from the app.")
        sys.exit(1)
    if not plan:
        print("\nNothing to do.")
        sys.exit(3)

    if not a.write:
        for r, cid, col, cur, new in plan[:40]:
            print("  %-30s %-14s %r -> %r" % (cid, col, cur[:40], new[:40]))
        if len(plan) > 40:
            print("  ... and %d more" % (len(plan) - 40))
        print("\nDry run. Re-run with --write to apply.")
        return

    stamp = datetime.now().strftime("%Y%m%d-%H%M%S")
    bak = os.path.join(a.folder, "QBank App", "backups", "card-edits-%s" % stamp)
    os.makedirs(bak, exist_ok=True)
    shutil.copy(xl, os.path.join(bak, MASTER))

    for r, cid, col, cur, new in plan:
        c = ws.cell(r, idx[col])
        c.value = new if new != "" else None
        c.alignment = WRAP
    # save to a side file first and swap it in, so a sync stopped half-way never leaves a broken workbook
    tmp = xl + ".saving.xlsx"
    wb.save(tmp)
    os.replace(tmp, xl)
    print("\nApplied %d cells to %s. Backup: %s" % (len(plan), MASTER, bak))
    if any("NEW topic" in w for w in warnings):
        print("New topics were used. Run:  python3 outline_sync.py --write")
    print("Then the closing sequence: qbank_lint.py, build-data.js, copy bank.json, tests.")


if __name__ == "__main__":
    main()
