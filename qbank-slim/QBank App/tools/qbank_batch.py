#!/usr/bin/env python3
"""
Select the next verification batch from MASTER Question Bank.xlsx.

Lanes:
  theory        MCQ / open items with no real computation  (default 300)
  computational MCQ / open items that need a worked solution (default 60)

Usage:
  python3 qbank_batch.py --lane theory [--size 300] [--out DIR]
  python3 qbank_batch.py --status

Writes  verification/batches/<lane>-<YYYYMMDD>.json  = the worksheet to fill in.
Never edits the workbook. Resumable: items already committed (per the ledger)
are skipped, so re-running never re-issues finished work.
"""
import os, sys, json, re, argparse, datetime
import openpyxl

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))     # QBank App/
BANK = os.path.join(os.path.dirname(ROOT), "MASTER Question Bank.xlsx")
VDIR = os.path.join(ROOT, "verification")
LEDGER = os.path.join(VDIR, "ledger.json")

def status_from_flag(f):
    f = (f or "").lower()
    if not f: return "unverified"
    for k, v in [("corrupted","corrupted"),("needs review","review"),
                 ("conflicting key","review"),("dupe","dupe"),("uncertain","uncertain")]:
        if k in f: return v
    if any(k in f for k in ["fact-check","verified","corrected","solved","answered"]):
        return "verified"
    return "other"

NUMY = re.compile(r"\d")
def lane_of(row):
    """computational = the stem carries real numeric data or the type says so."""
    q = row["question"]
    t = (row["type"] or "").lower()
    digits = len(NUMY.findall(q))
    if "problem" in t or "solving" in t: return "computational"
    if digits >= 5 and re.search(r"\b(find|determine|compute|calculate|what is the|how much|how many)\b", q, re.I):
        return "computational"
    return "theory"

def load_rows():
    wb = openpyxl.load_workbook(BANK, read_only=True, data_only=True)
    ws = wb["Questions"]
    it = ws.iter_rows(values_only=True)
    hdr = list(next(it))
    I = {h: i for i, h in enumerate(hdr)}
    def g(r, k):
        v = r[I[k]] if k in I else None
        return "" if v is None else str(v).strip()
    out = []
    for r in it:
        cid = g(r, "CardID")
        if not cid: continue
        out.append({
            "cardId": cid, "no": g(r,"No."), "question": g(r,"Question"),
            "A": g(r,"A"), "B": g(r,"B"), "C": g(r,"C"), "D": g(r,"D"),
            "answer": g(r,"Answer"), "answerText": g(r,"Answer text"),
            "type": g(r,"Type"), "subjectArea": g(r,"Subject Area"),
            "topic": g(r,"Topic"), "subtopic": g(r,"Subtopic"),
            "group": g(r,"Group"), "sheet": g(r,"Sheet"),
            "source": g(r,"Source"), "origQ": g(r,"Orig Q#"),
            "flag": g(r,"Flag"), "status": status_from_flag(g(r,"Flag")),
        })
    return out

def load_ledger():
    if os.path.exists(LEDGER):
        return json.load(open(LEDGER, encoding="utf-8"))
    return {"committed": {}, "runs": []}

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--lane", choices=["theory","computational"], default="theory")
    ap.add_argument("--size", type=int, default=None)
    ap.add_argument("--status", action="store_true")
    a = ap.parse_args()

    rows = load_rows()
    led = load_ledger()
    done = set(led["committed"])
    todo = [r for r in rows if r["status"] == "review" and r["cardId"] not in done]
    for r in todo: r["lane"] = lane_of(r)

    if a.status:
        from collections import Counter
        print(f"bank rows          : {len(rows)}")
        print(f"already committed  : {len(done)}")
        print(f"still needing work : {len(todo)}")
        print("  by lane          :", dict(Counter(r['lane'] for r in todo)))
        print("  conflict-flagged :", sum(1 for r in todo if "CONFLICTING KEY" in r["flag"]))
        if led["runs"]:
            print("\nlast runs:")
            for run in led["runs"][-5:]:
                print(f"   {run['date']}  {run['lane']:13} {run['committed']} committed, {run['queued']} queued for you")
        return

    lane = a.lane
    pool = [r for r in todo if r["lane"] == lane]
    if not pool and lane == "computational":
        # John's rule: word problems are far fewer than the MCQs. When they run
        # out, do not idle - carry straight on with theory.
        lane = "theory"
        pool = [r for r in todo if r["lane"] == lane]
        print("computational lane is empty - falling through to theory")
    a.lane = lane
    size = a.size or (300 if lane == "theory" else 60)
    # conflicts first (highest value), then stable order by sheet + number
    def sortkey(r):
        return (0 if "CONFLICTING KEY" in r["flag"] else 1, r["sheet"],
                int(r["no"]) if r["no"].isdigit() else 0)
    pool.sort(key=sortkey)
    batch = pool[:size]

    os.makedirs(os.path.join(VDIR, "batches"), exist_ok=True)
    stamp = datetime.datetime.now().strftime("%Y%m%d")
    path = os.path.join(VDIR, "batches", f"{a.lane}-{stamp}.json")
    json.dump({"lane": a.lane, "created": stamp, "size": len(batch),
               "remainingInLane": len(pool), "items": batch},
              open(path, "w", encoding="utf-8"), indent=1, ensure_ascii=False)
    print(f"lane={a.lane}  batch={len(batch)}  remaining in lane after this={max(0,len(pool)-len(batch))}")
    print("worksheet:", path)

if __name__ == "__main__":
    main()
