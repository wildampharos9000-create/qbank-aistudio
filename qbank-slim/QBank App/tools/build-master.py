#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
build-master.py  -  ONE-TIME consolidation of the three source workbooks
(MATH / MD / PIPE Question Bank.xlsx) into a single, dropdown-filterable
MASTER Question Bank.xlsx.

Why: John wanted one file he can filter in Excel by either axis -
  * taxonomy : Subject Area -> Topic -> Subtopic   (where a question belongs)
  * source   : Group -> Sheet -> Source            (where it physically came from)
and a frozen CardID so the app's spaced-repetition progress never breaks even
though the rows are flattened into one sheet.

The three originals are left untouched (back them up first). After this runs,
MASTER Question Bank.xlsx is the app's source of truth: build-data.js reads it,
and apply-edits.py writes notes back into it by CardID.

Usage:
    python tools/build-master.py                # reads ../.. and web/data/taxonomy.json
    python tools/build-master.py --src "<ME FILES V2 dir>" --out "<file.xlsx>"

Requires: pip install openpyxl
"""
import sys, os, json, argparse
try:
    import openpyxl
    from openpyxl.utils import get_column_letter
except ImportError:
    sys.exit("ERROR: openpyxl is not installed. Run:  pip install openpyxl")

WORKBOOKS = ["MATH Question Bank.xlsx", "MD Question Bank.xlsx", "PIPE Question Bank.xlsx"]

# final column order in the master
COLUMNS = ["CardID", "No.", "Question", "A", "B", "C", "D", "Answer", "Answer text",
           "Type", "Subject Area", "Topic", "Subtopic", "Sub-subtopic", "Group", "Sheet", "Source",
           "Orig Q#", "Flag", "MY NOTES"]

# per-workbook header -> our field key
HEADER = {
    "no.": "no", "no": "no", "#": "no", "question": "q",
    "a": "A", "b": "B", "c": "C", "d": "D",
    "answer": "answer", "answer text": "answerText", "type": "type",
    "flag": "flag", "my notes": "myNotes", "source": "source",
    "orig q#": "origQ", "topic": "topic", "subtopic": "subtopic",
    "sub-subtopic": "subsubtopic", "subsubtopic": "subsubtopic",
}

def group_from_filename(name):
    n = os.path.basename(name).upper()
    if "MATH" in n: return "MATH"
    if "PIPE" in n: return "PIPE"
    if "MD" in n:   return "MD"
    return "OTHER"

EXCEL_ERRORS = {"#VALUE!", "#REF!", "#N/A", "#DIV/0!", "#NAME?", "#NULL!",
                "#NUM!", "#SPILL!", "#CALC!", "#GETTING_DATA"}

def clean(v):
    if v is None: return ""
    s = str(v).strip()
    return "" if s == "None" else s

def load_area_map(taxonomy_path):
    """topic (lowercased) -> Subject Area (course name), first match wins,
    mirroring the app's store.js topicIdx behaviour."""
    amap = {}
    if not os.path.exists(taxonomy_path):
        print("WARN: taxonomy.json not found at " + taxonomy_path + " - Subject Area will be blank")
        return amap
    tx = json.load(open(taxonomy_path, encoding="utf-8"))
    for sem in tx.get("semesters", []):
        for course in sem.get("courses", []):
            for topic in course.get("topics", []):
                k = clean(topic.get("name")).lower()
                if k and k not in amap:
                    amap[k] = course.get("name", "")
    return amap

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--src", help="folder holding the 3 workbooks (default: parent of QBank App)")
    ap.add_argument("--out", help="output master path (default: <src>/MASTER Question Bank.xlsx)")
    ap.add_argument("--taxonomy", help="taxonomy.json (default: ../web/data/taxonomy.json)")
    args = ap.parse_args()

    script_dir = os.path.dirname(os.path.abspath(__file__))
    src = args.src or os.path.abspath(os.path.join(script_dir, "..", ".."))
    out = args.out or os.path.join(src, "MASTER Question Bank.xlsx")
    taxonomy_path = args.taxonomy or os.path.join(script_dir, "..", "web", "data", "taxonomy.json")

    amap = load_area_map(taxonomy_path)
    print("Subject-area map: %d topics -> areas" % len(amap))

    rows = []
    seen_ids = {}
    dup = 0
    no_area = set()
    for wbName in WORKBOOKS:
        path = os.path.join(src, wbName)
        if not os.path.exists(path):
            print("MISSING WORKBOOK: " + path); continue
        group = group_from_filename(wbName)
        wb = openpyxl.load_workbook(path, data_only=True, read_only=True)
        n = 0
        for ws in wb.worksheets:
            it = ws.iter_rows(values_only=True)
            try:
                header = next(it)
            except StopIteration:
                continue
            hmap = {}
            for idx, hcell in enumerate(header):
                key = HEADER.get(clean(hcell).lower())
                if key and key not in hmap:
                    hmap[key] = idx
            if "q" not in hmap:
                continue
            for ridx, r in enumerate(it, start=2):
                def cell(fkey):
                    i = hmap.get(fkey)
                    return clean(r[i]) if (i is not None and i < len(r)) else ""
                q = cell("q")
                if not q or q in EXCEL_ERRORS:   # #VALUE! etc. = broken stem, drop it (matches the app)
                    continue
                no = cell("no")
                cid = "%s|%s|%s" % (group, ws.title, no if no else ("r%d" % ridx))
                if cid in seen_ids:
                    dup += 1
                    cid = cid + "#%d" % (dup)  # keep unique; rare
                seen_ids[cid] = True
                topic = cell("topic")
                area = amap.get(topic.lower(), "")
                if topic and not area:
                    no_area.add(topic)
                rows.append({
                    "CardID": cid, "No.": no, "Question": q,
                    "A": cell("A"), "B": cell("B"), "C": cell("C"), "D": cell("D"),
                    "Answer": cell("answer"), "Answer text": cell("answerText"),
                    "Type": cell("type"), "Subject Area": area, "Topic": topic,
                    "Subtopic": cell("subtopic"), "Sub-subtopic": cell("subsubtopic"),
                    "Group": group, "Sheet": ws.title,
                    "Source": cell("source"), "Orig Q#": cell("origQ"),
                    "Flag": cell("flag"), "MY NOTES": cell("myNotes"),
                })
                n += 1
        wb.close()
        print("%-24s %d questions" % (wbName, n))

    print("TOTAL rows: %d  (duplicate ids repaired: %d)" % (len(rows), dup))
    tagged = sum(1 for x in rows if x["Subject Area"])
    print("Subject Area filled: %d / %d  (%d topics had no area match)" % (tagged, len(rows), len(no_area)))
    if no_area:
        print("  topics without an area (first 20): " + ", ".join(sorted(no_area)[:20]))

    # ---- write the master ----
    out_wb = openpyxl.Workbook()
    ws = out_wb.active
    ws.title = "Questions"
    ws.append(COLUMNS)
    for x in rows:
        ws.append([x[c] for c in COLUMNS])

    # header style + freeze + autofilter (dropdown filtering on every column)
    from openpyxl.styles import Font, PatternFill, Alignment
    hfill = PatternFill("solid", fgColor="1F3B57")
    hfont = Font(bold=True, color="FFFFFF")
    for ci, name in enumerate(COLUMNS, start=1):
        c = ws.cell(row=1, column=ci)
        c.fill = hfill; c.font = hfont; c.alignment = Alignment(vertical="center")
    ws.freeze_panes = "A2"
    ws.auto_filter.ref = "A1:%s%d" % (get_column_letter(len(COLUMNS)), ws.max_row)

    widths = {"CardID": 26, "No.": 6, "Question": 60, "A": 18, "B": 18, "C": 18, "D": 18,
              "Answer": 8, "Answer text": 24, "Type": 12, "Subject Area": 26, "Topic": 24,
              "Subtopic": 24, "Sub-subtopic": 28, "Group": 8, "Sheet": 22, "Source": 30, "Orig Q#": 9,
              "Flag": 40, "MY NOTES": 40}
    for ci, name in enumerate(COLUMNS, start=1):
        ws.column_dimensions[get_column_letter(ci)].width = widths.get(name, 16)

    out_wb.save(out)
    print("WROTE " + out)

if __name__ == "__main__":
    main()
