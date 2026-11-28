#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
apply-edits.py - merge the QBank app's exported notes/edits back into the
source workbooks, editing ONLY the target cells and leaving all other cell
values, formulas and formatting untouched (openpyxl preserves styles).

The app (Settings -> "Export my notes for the spreadsheet") writes a file like
    qbank-edits-2026-07-23.json
keyed by the stable card id  GROUP|Sheet|No.  e.g.

    { "type": "qbank-edits", "schema": 1, "exportedAt": "...",
      "edits": {
        "MD|MD Elements & MCQ|3": { "MY NOTES": "spring index = D/d" },
        "PIPE|Fluids|17": { "MY NOTES": "check units" }
      } }

Usage (from the QBank App folder, or anywhere):
    python tools/apply-edits.py "C:\\path\\to\\qbank-edits-2026-07-23.json"
        -> DRY RUN: prints exactly what would change, touches nothing.

    python tools/apply-edits.py "...qbank-edits.json" --apply
        -> backs up each workbook to  _edit-backups\<name>.<timestamp>.xlsx
           then writes the notes into the correct cells.

    python tools/apply-edits.py "...json" --books "C:\\...\\ME FILES V2" --apply
        -> point at the folder that holds the 3 workbooks (default: the
           parent of the QBank App folder).

Requires:  pip install openpyxl
"""
import sys, os, json, argparse, datetime, glob

try:
    import openpyxl
except ImportError:
    sys.exit("ERROR: openpyxl is not installed. Run:  pip install openpyxl")

GROUP_TOKENS = ["MATH", "PIPE", "MD"]  # order matters: check MD last

def group_from_filename(name):
    n = os.path.basename(name).upper()
    if "MATH" in n: return "MATH"
    if "PIPE" in n: return "PIPE"
    if "MD" in n:   return "MD"
    return None

def norm(s):
    return str(s).strip().lower() if s is not None else ""

def find_workbooks(books_dir):
    """Return {GROUP: filepath} for the .xlsx files in books_dir (ignoring
    Excel lock files ~$... and our own backups)."""
    out = {}
    for f in glob.glob(os.path.join(books_dir, "*.xlsx")):
        base = os.path.basename(f)
        if base.startswith("~$"):
            continue
        g = group_from_filename(base)
        if g and g not in out:
            out[g] = f
    return out

def header_map(ws):
    """row 1 header -> 1-based column index."""
    m = {}
    for c in range(1, ws.max_column + 1):
        h = norm(ws.cell(row=1, column=c).value)
        if h and h not in m:
            m[h] = c
    return m

def col_for(ws, hmap, header):
    """Return the 1-based column for `header`, creating it at the end if absent."""
    key = norm(header)
    if key in hmap:
        return hmap[key]
    col = ws.max_column + 1
    ws.cell(row=1, column=col).value = header
    hmap[key] = col
    return col

def no_row_index(ws, hmap):
    """Map str(No.) -> row number, using the 'No.'/'No'/'#' column."""
    ncol = hmap.get("no.") or hmap.get("no") or hmap.get("#")
    idx = {}
    if not ncol:
        return idx, ncol
    for r in range(2, ws.max_row + 1):
        v = ws.cell(row=r, column=ncol).value
        if v is None or str(v).strip() == "":
            continue
        idx[str(v).strip()] = r
    return idx, ncol

def apply_to_master(path, edits, do_apply, books_dir):
    """Master mode: rows are keyed by the frozen CardID column, so edits match
    directly regardless of which sheet/group a card originally came from."""
    import datetime, shutil
    wb = openpyxl.load_workbook(path)
    ws = wb["Questions"] if "Questions" in wb.sheetnames else wb[wb.sheetnames[0]]
    hmap = header_map(ws)
    cid_col = hmap.get("cardid")
    if not cid_col:
        sys.exit("ERROR: master workbook has no CardID column: " + path)
    idx = {}
    for r in range(2, ws.max_row + 1):
        v = ws.cell(row=r, column=cid_col).value
        if v is not None and str(v).strip():
            idx[str(v).strip()] = r
    print("Target       : " + os.path.basename(path) + "  (%d rows)" % len(idx))
    print("Mode         : " + ("APPLY (will write)" if do_apply else "DRY RUN (no changes)"))
    print("-" * 60)
    changes, skipped = [], []
    for cid, fields in edits.items():
        row = idx.get(str(cid).strip())
        if not row:
            skipped.append((cid, "CardID not found in master")); continue
        for hdr, val in fields.items():
            col = col_for(ws, hmap, hdr)
            cell = ws.cell(row=row, column=col)
            if norm(cell.value) == norm(val):
                continue
            changes.append((cid, hdr, cell.value, val))
            if do_apply:
                cell.value = val
    for (cid, hdr, old, new) in changes:
        olds = "" if old in (None, "") else str(old)[:40]
        print('  %s  %s:  "%s" -> "%s"' % (cid, hdr, olds, str(new)[:60]))
    if do_apply and changes:
        bdir = os.path.join(books_dir, "_edit-backups"); os.makedirs(bdir, exist_ok=True)
        stamp = datetime.datetime.now().strftime("%Y%m%d-%H%M%S")
        bpath = os.path.join(bdir, os.path.basename(path).replace(".xlsx", "." + stamp + ".xlsx"))
        shutil.copy2(path, bpath)
        wb.save(path)
        print("  -> %d cell(s) written (backup: %s)" % (len(changes), os.path.relpath(bpath, books_dir)))
    print("-" * 60)
    print("Total cells %s: %d" % ("written" if do_apply else "to change", len(changes)))
    if skipped:
        print("Skipped %d edit(s):" % len(skipped))
        for cid, why in skipped[:40]:
            print("  - %s  (%s)" % (cid, why))
    if not do_apply and changes:
        print("\nThis was a DRY RUN. Re-run with --apply to write the changes.")

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("edits", help="path to the qbank-edits JSON exported by the app")
    ap.add_argument("--books", help="folder holding the 3 workbooks (default: parent of QBank App)")
    ap.add_argument("--apply", action="store_true", help="actually write (otherwise dry run)")
    args = ap.parse_args()

    script_dir = os.path.dirname(os.path.abspath(__file__))
    books_dir = args.books or os.path.abspath(os.path.join(script_dir, "..", ".."))
    if not os.path.isdir(books_dir):
        sys.exit("ERROR: books folder not found: " + books_dir)

    with open(args.edits, encoding="utf-8") as fh:
        payload = json.load(fh)
    edits = payload.get("edits", payload)  # tolerate a bare {id: {...}} map
    if not isinstance(edits, dict) or not edits:
        sys.exit("ERROR: no edits found in " + args.edits)

    master_path = os.path.join(books_dir, "MASTER Question Bank.xlsx")
    if os.path.exists(master_path):
        print("Books folder : " + books_dir)
        apply_to_master(master_path, edits, args.apply, books_dir)
        return

    workbooks = find_workbooks(books_dir)
    print("Books folder : " + books_dir)
    print("Workbooks    : " + (", ".join(sorted(workbooks)) or "NONE FOUND"))
    print("Mode         : " + ("APPLY (will write)" if args.apply else "DRY RUN (no changes)"))
    print("-" * 60)

    # group edits by GROUP, then by sheet
    by_group = {}
    skipped = []
    for cid, fields in edits.items():
        parts = cid.split("|")
        if len(parts) < 3:
            skipped.append((cid, "malformed id")); continue
        g, sheet, no = parts[0], "|".join(parts[1:-1]), parts[-1]
        if no.startswith("r") and no[1:].isdigit():
            skipped.append((cid, "no stable No. (was a blank-numbered row)")); continue
        by_group.setdefault(g, {}).setdefault(sheet, {})[str(no).strip()] = fields

    total_written = 0
    stamp = datetime.datetime.now().strftime("%Y%m%d-%H%M%S")
    for g, sheets in by_group.items():
        path = workbooks.get(g)
        if not path:
            for no_map in sheets.values():
                for cid in no_map:
                    skipped.append((g + " ...", "no workbook for group " + g))
            print("[%s] no workbook found - skipped %d edit(s)" % (g, sum(len(s) for s in sheets.values())))
            continue
        wb = openpyxl.load_workbook(path)
        changes = []   # (sheet, no, col_header, old, new)
        for sheet, no_map in sheets.items():
            if sheet not in wb.sheetnames:
                for no in no_map:
                    skipped.append((g + "|" + sheet + "|" + no, "sheet not in workbook"))
                continue
            ws = wb[sheet]
            hmap = header_map(ws)
            rowidx, ncol = no_row_index(ws, hmap)
            if not ncol:
                for no in no_map:
                    skipped.append((g + "|" + sheet + "|" + no, "no 'No.' column in sheet"))
                continue
            for no, fields in no_map.items():
                row = rowidx.get(str(no).strip())
                if not row:
                    skipped.append((g + "|" + sheet + "|" + no, "No. not found in sheet"))
                    continue
                for hdr, val in fields.items():
                    col = col_for(ws, hmap, hdr)
                    cell = ws.cell(row=row, column=col)
                    old = cell.value
                    if norm(old) == norm(val):
                        continue  # unchanged
                    changes.append((sheet, no, hdr, old, val))
                    if args.apply:
                        cell.value = val
        # report
        for (sheet, no, hdr, old, new) in changes:
            olds = "" if old in (None, "") else (str(old)[:40])
            print("  [%s] %s No.%s  %s:  \"%s\" -> \"%s\"" % (g, sheet, no, hdr, olds, str(new)[:60]))
        total_written += len(changes)
        if args.apply and changes:
            bdir = os.path.join(books_dir, "_edit-backups")
            os.makedirs(bdir, exist_ok=True)
            bpath = os.path.join(bdir, os.path.basename(path).replace(".xlsx", "." + stamp + ".xlsx"))
            # backup a byte copy of the original before overwriting
            import shutil
            shutil.copy2(path, bpath)
            wb.save(path)
            print("  -> %d cell(s) written to %s (backup: %s)" % (len(changes), os.path.basename(path), os.path.relpath(bpath, books_dir)))
        elif changes:
            print("  -> %d cell(s) WOULD change in %s" % (len(changes), os.path.basename(path)))

    print("-" * 60)
    print("Total cells %s: %d" % ("written" if args.apply else "to change", total_written))
    if skipped:
        print("Skipped %d edit(s):" % len(skipped))
        for cid, why in skipped[:40]:
            print("  - %s  (%s)" % (cid, why))
        if len(skipped) > 40:
            print("  ... and %d more" % (len(skipped) - 40))
    if not args.apply and total_written:
        print("\nThis was a DRY RUN. Re-run with --apply to write the changes.")

if __name__ == "__main__":
    main()
